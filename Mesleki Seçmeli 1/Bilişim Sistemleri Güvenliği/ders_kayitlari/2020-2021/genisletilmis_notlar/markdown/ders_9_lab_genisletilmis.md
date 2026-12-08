# Ders 9 Lab Genişletilmiş Notu: SQL Injection (Orta Seviye), Burp Suite ve John the Ripper ile Şifre Kırma

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Low seviyenin tekrarı ve oturumun hedefi
- 2. Medium seviyedeki savunma: açılır liste, POST ve escape
- 3. İstemci-sunucu-veritabanı mimarisi ve proxy'nin yeri
- 4. Burp Suite ile istek yakalama ve değiştirme
- 5. Proxy üzerinden medium seviye SQL injection
- 6. Şifre hash'leri ve şifre kırma yöntemleri
- 7. John the Ripper ile Linux şifre hash'i kırma
- 8. Paketlerin kontrolü: proxy, Wireshark ve OSI katmanları
- 9. High ve impossible seviyeleri, PDO ve CSRF token'ları
- Örnek Sorular

## 1. Low seviyenin tekrarı ve oturumun hedefi

Oturumun sunumu "SQL Injection (Mid) & John The Ripper" başlığını taşır (ekrandan, 00:05:00). Bir önceki uygulamada DVWA (Damn Vulnerable Web Application) üzerindeki SQL Injection sayfasında güvenlik seviyesi low iken saldırılar yapılmıştı. Bu seviyede sayfada bir metin kutusu vardı. Kullanıcı buraya bir değer yazıp Submit'e bastığında değer PHP betiğine istek (request) olarak düşüyor, betik `id` parametresini ayrıştırıp hiçbir kontrol yapmadan olduğu gibi SQL sorgusunun içine yazıyordu. Bu yüzden metin kutusuna SQL sözdizimini bozacak kasıtlı girdiler yazılarak veritabanındaki bütün tablolara, bütün kayıtlara erişilebiliyordu.

Bu saldırının etkisi yalnız uygulama tablolarıyla sınırlı değildir. Veritabanında sisteme ait bilgiler de tutulur; örneğin kullanıcı şifreleri hash'lenmiş olsalar da genellikle veritabanında saklanır. Bu nedenle SQL injection, admin yetkisiyle sisteme girmek gibi çok kapsamlı saldırılara kapı açabilir.

Bu oturumun iki hedefi vardır: SQL injection'ın orta (medium) seviyesinin hangi araçlarla ve neden bu araçlarla aşıldığını göstermek, ardından veritabanından elde edilen hash'lenmiş şifrelerin nasıl kırılabileceğini anlatıp bir örnek üzerinde çalıştırmak.

Low seviyede metin kutusuna tek tırnak eklenerek gönderilen istekte form GET ile gittiği için parametre adres çubuğunda görünür: `localhost/vulnerabilities/sqli/?id=1'&Submit=Submit#`. Sayfa MySQL'in sözdizimi hatasını doğrudan gösterir: "You have an error in your SQL syntax; check the manual that corresponds to your MySQL server version for the right syntax to use near ''1''' at line 1" (ekrandan, 00:10:00).

## 2. Medium seviyedeki savunma: açılır liste, POST ve escape

### 2.1 GET ve POST

HTTP'de mesaj göndermenin birkaç yöntemi vardır, ama en yaygın kullanılanlar GET ve POST'tur. GET'te parametreler URL üzerinden taşınır. Low seviyedeki istekte `?` işaretine kadar olan kısım URL'in kendisidir, sonrası argümanlardır: `id=1` ve formun gönderme düğmesinden gelen `Submit=Submit`. Bu yüzden low seviyede kullanıcı ekranda hiçbir şeye tıklamadan adres çubuğundaki `id` değerini 2, 3, 4 diye değiştirip istek gönderebilir.

POST'ta ise parametreler isteğin gövdesinde (body) gider ve URL'de görünmez. Kullanıcı adres çubuğundan parametreyi değiştiremediği için bu küçük de olsa bir seviye koruma sağlar.

> **Ders sonrası not:** Hoca bir yerde GET parametrelerinin "header'a" gönderildiğini söyledi; hemen ardından gösterdiği gibi GET parametreleri isteğin ilk satırındaki URL'in sorgu kısmında (query string) taşınır, ayrı bir başlık alanında değil.

### 2.2 Medium seviyede yapılan değişiklikler

Medium seviyede hem istemci hem sunucu tarafında değişiklik yapılmıştır:

- İstemci tarafında metin kutusu bir seçme aracına, yani açılır listeye (combo box ya da drop-down list) dönüşmüştür. Kullanıcı artık istediği metni yazamaz.
- İstemci tarafında istek GET yerine POST ile gönderilir; adres çubuğundan da değer değiştirilemez.
- Sunucu tarafında, sorgu çalıştırılmadan önce gelen değer bir escape fonksiyonundan geçirilir ve bazı karakterler değiştirilir.

Uygulama bu önlemlerle savunma yaptığını zanneder, ama bu geçerli bir savunma değildir: istek tarayıcıdan çıktıktan sonra bir proxy sunucuyla değiştirilebilir.

> **Ek bilgi (derste anlatılmadı):** DVWA'nın medium seviyesinde kullanılan escape fonksiyonu büyük olasılıkla `mysqli_real_escape_string`'dir. Bu fonksiyon tırnak gibi özel karakterlerin önüne kaçış karakteri ekler. Ancak `id` sorguda tırnak içinde değil, sayı olarak kullanıldığı için `1 and 0=0 union ...` gibi tırnak içermeyen bir girdi bu fonksiyondan hiç etkilenmez. Bu, escape işleminin tek başına neden yeterli olmadığını da açıklar.

## 3. İstemci-sunucu-veritabanı mimarisi ve proxy'nin yeri

Proxy'nin neden her şeyi değiştirdiğini anlatmak için tahtaya basit bir şema çizildi (ekrandan, 00:15:00):

```text
[Web istemcisi]  --GET / POST-->  [Web sunucusu]  ---->  [Veritabanı (MySQL)]
 (saldırgan /     <---- yanıt ---  (PHP kodu)     <----
  kullanıcı)
```

Web istemcisi saldırganın ya da kullanıcının kendisidir. İstekler GET ya da POST ile web sunucusuna gider; web sunucusu sorguyu veritabanına iletir, veritabanından aldığı sonucu istemciye döndürür.

Şemadaki istemci kısmı tamamen saldırganın kontrolündedir. Saldırgan kendi alanında olduğu için araya bir proxy koyup istekleri, daha bilgisayarından çıkmadan değiştirebilir. Bunu proxy'lerle ya da ağ kartıyla haberleşen daha gelişmiş üçüncü parti paket yönetim yazılımlarıyla yapabilir. Dolayısıyla sunucuya gönderilen mesajın tamamı saldırgan tarafından belirlenebilir.

Bu yüzden bir önceki uygulamada söylenen ilke tekrar edildi: sunucu tarafında kontrol yapılmadığı sürece SQL injection engellenemez. Web sunucusundaki PHP kodu ve web sunucusu ile veritabanı arasında uygulanan düzgün protokoller ve prosedürler SQL injection'ı engelleyebilir.

> **Hocanın vurgusu:** İstemci tarafında yapılan önlemler de bir seviye savunma sağlar, ama istemcide yapılan her şeyin aşılabilir olduğunu unutmayın; çünkü istemci tamamen saldırganın kontrolündedir.

## 4. Burp Suite ile istek yakalama ve değiştirme

### 4.1 Burp Suite nedir?

Siber güvenlikle uğraşan profesyoneller sıklıkla bir proxy aracına ihtiyaç duyar ve Burp Suite bunun için çok yaygın kullanılan bir araçtır. Tarayıcı bu proxy'ye bağlandığında, kendi bilgisayardan çıkan bütün istekler yakalanabilir (intercept), okunabilir ve değiştirilebilir.

Burp Suite'in bir panosu (dashboard) vardır. Burada uygulamanın neyi ne kadar kullandığı, kaç sitenin geldiği gibi istatistikler ve cross-site scripting, DOM tabanlı açıklar, SQL injection gibi konularda uyarılar görülür.

### 4.2 Tarayıcının proxy ayarı

Burp Suite kurulu olsa bile tarayıcı istekleri hâlâ doğrudan sunucuya gönderir. Proxy'nin devreye girmesi için tarayıcıda ayar yapmak gerekir. Bu soru sınıfa da soruldu (bkz. Örnek Sorular).

Firefox'ta ağ ayarlarına (Connection Settings) girilir. Varsayılan "No proxy" seçeneği istekleri doğrudan sunucuya gönderir. Bunun yerine şu ayar yapılır (ekrandan, 00:20:00):

- "Manual proxy configuration" seçilir.
- HTTP Proxy: `127.0.0.1`, Port: `8080`.
- "Also use this proxy for FTP and HTTPS" işaretlenir; HTTPS ve FTP proxy alanları da aynı adres ve portu alır.

Bu ayar, tarayıcıdan çıkan bütün isteklerin önce yerel makinede 8080 portunda çalışan proxy'ye, yani Burp Suite'e gideceğini söyler. OK'a basıldıktan sonra tarayıcının gönderdiği bütün istekler Burp Suite tarafından yakalanabilir. Ayar her tarayıcıda farklı bir menüde olabilir.

### 4.3 İlk deneme: kullanıcı numarasını değiştirmek

Burp'te Proxy sekmesinde intercept açılır ve medium seviyedeki formdan istek gönderilir. Yakalanan istekte şunlar görülür:

- İsteğin POST olduğu (istemci tarafında da POST ile gönderiliyor).
- Başlıktaki meta bilgiler: isteğin hangi tarayıcıdan, hangi user agent üzerinden gönderildiği, tarayıcının hangi sistemde çalıştığı.
- Gövde: `id=1&Submit=Submit`.

İstek GET olsaydı parametreler istek satırında görünecekti; burada gövdede durdukları için URL'de hiçbir şey görünmez, ama proxy ile gövde okunabilir. Açılır listeden 1 seçilerek gönderilen istekte gövdedeki değer 3 yapılıp paket serbest bırakıldığında (forward), sayfa 3 numaralı kullanıcıyı gösterdi. Yani istek proxy ile manipüle edildi. Oturumun geri kalanındaki bütün saldırılar bu fikrin üzerine kurulur.

## 5. Proxy üzerinden medium seviye SQL injection

### 5.1 Sözdizimi hatasıyla zafiyeti doğrulama

İlk adım low seviyedekiyle aynıdır: intercept açıkken istek gönderilir ve gövdedeki `id` değerinin yerine tırnak ve `#` yazılır. MySQL'den "SQL sözdiziminde hata var" mesajı döner. Bu, girdinin web sunucusunda kontrol edilmeden MySQL'e kadar ulaştığını gösterir; yani sunucu tarafında bu saldırıya karşı bir savunma yoktur.

Uygulama sırasında intercept'in açık olmaması ya da başka paketlerin araya girmesi gibi küçük aksaklıklar oldu; doğru sıra şudur: önce intercept açılır, sonra Submit'e basılır, yakalanan paketin gövdesi değiştirilir, sonra forward edilir.

### 5.2 Tablo adlarını çekmek

Gövdeye önceki uygulamada kullanılan tablo adı sorgusu yazıldığında injection çalıştı ve veritabanındaki bütün tablo adları sayfaya döndü. Sayfada her satırda gönderilen girdi ve döndürülen tablo adı görünür (ekrandan, 00:25:00):

```sql
1 and 0=0 union select null,table_name from information_schema.tables
```

Dönen sonuçlarda "Surname" alanında `plugin`, `proc`, `procs_priv`, `servers`, `slow_log`, `tables_priv`, `time_zone` gibi MySQL sistem tablolarının adları listelenir (ekrandan, 00:25:00). Girdide tırnak olmadığına dikkat edin: `id` sorguda sayı olarak kullanıldığından sorguyu kapatmak için tırnağa gerek yoktur.

### 5.3 Kullanıcı kimlikleri ve şifre hash'lerini çekmek

Aynı yolla gövdeye kullanıcı adlarını ve şifrelerini döndüren girdi yazıldığında `users` tablosundaki bütün kayıtlar geldi (ekrandan, 00:40:00):

```sql
1 and 0 = 0 union select user_id, password from users
```

Sonuçta ilk satır normal sorgunun sonucudur (admin kullanıcısı), sonraki satırlarda "First name" alanında 1-5 arası kullanıcı kimlikleri, "Surname" alanında 32 karakterlik onaltılık şifre hash'leri görünür (ekrandan, 00:40:00). Açılır listeye dönüştürmek ve POST kullanmak bu saldırıya karşı hiçbir işe yaramadı; proxy ile çok basit bir şekilde aşıldı. Sayfanın altında güvenlik seviyesinin "medium" olduğu görülür.

> **Ek bilgi (derste anlatılmadı):** `UNION` ile iki `SELECT` sonucunu birleştirmek için kolon sayılarının eşit olması gerekir; DVWA'daki asıl sorgu iki kolon (ad, soyad) döndürdüğü için enjekte edilen sorgular da iki kolon seçer (`null,table_name` ve `user_id, password`). Ekranda görülen 32 onaltılık karakterlik hash'ler büyük olasılıkla MD5 hash'leridir.

## 6. Şifre hash'leri ve şifre kırma yöntemleri

### 6.1 Neden hash?

Çekilen şifre alanları karmakarışık görünür, ama kullanıcılar bunları tek tek girmez. Aslında bunlar kısa şifrelerdir; örneğin `1234` gibi bir şifre bir hash fonksiyonundan geçirilerek benzersiz bir değer üretilir ve veritabanında bu değer saklanır. Kullanıcı sisteme giriş yaptığında şifrelerin veritabanında açık biçimde görünmesi böylece engellenir. Bu bir seviye savunmadır ama tam bir savunma değildir; hash'leri kırmak için şifre kırma yöntemleri vardır.

### 6.2 Üç temel yöntem

Şifre kırma (password cracking) yöntemleri sunumda üç başlık altında toplanır (ekrandan, 00:30:00, slayt önizlemesi):

- **Brute force attack (kaba kuvvet):** Tamamen bilgisayarın işlemci gücüne dayanarak deneme yanılma ile ilerler. Her şifreyi kırabilir, ama çok fazla zaman alır.
- **Dictionary attack (sözlük saldırısı):** Önceden tanımlanmış temel şifrelerin hash kodları bir listede tutulur. Elinizdeki hash'in hangi şifreye ait olduğu bu listede aranır; bildiğimiz bir aramadır. `password123` gibi çok yaygın kullanılan şifreleri kırmakta sık kullanılır.
- **Rainbow table:** Belirli şifreleme yöntemleri için, örneğin beş karaktere kadar alınabilecek bütün kombinasyonların hash'lerinin tutulduğu bir arama tablosudur. Hash tabloda aranarak hangi şifreye denk geldiği bulunur.

Rainbow table'ın sınırı uzunluktur. Hocanın "tamamen sallıyorum" diyerek verdiği örnekte beş karakter için yüz bin kombinasyon varsa, altı karakter için bu sayı bir kez daha karakter sayısıyla çarpılır; yani kombinasyon sayısı karakter sayısıyla üstel olarak artar. Bu yüzden rainbow table'lar genelde kısa şifreler için ve belirli yöntemler için kullanışlıdır.

> **Hocanın vurgusu:** Buradaki bütün mesele zaman ve işlemci gücüdür. Bütün şifreler kırılabilir, ama her biri için gereken bir zaman vardır.

### 6.3 Şifre kırma araçları

Farklı yaklaşımlarla çalışan birçok hazır şifre kırma aracı vardır ve bunların çoğu Kali Linux kurulduğunda hazır gelir. Sunumdaki araç listesinin başında John the Ripper (JtR) ve alt maddelerinde brute force ve dictionary attack bulunur; listede HashCat, Cain and Abel, Hydra ve RainbowCrack gibi başka araçlar da sayılır (ekrandan, 00:30:00, slayt önizlemesi). <!-- BELİRSİZ: Araç listesi yalnız küçük slayt önizlemesinden okundu; listenin son birkaç maddesi okunamadı ve derste sözlü sayılmadı. --> Oturumda John the Ripper kullanıldı.

## 7. John the Ripper ile Linux şifre hash'i kırma

### 7.1 /etc/shadow dosyası

Demo Ubuntu üzerinde yapıldı; John the Ripper Ubuntu'ya basitçe kurulup çalışmaya hazır hâle getirildi. Kırılacak hash Linux'un `/etc/shadow` dosyasındadır. Bu dosyada sistemdeki servislerin ve kullanıcıların kullanıcı adları ve hash'lenmiş şifreleri bulunur. Ekranı kilitlerken üç karakterlik bir şifre girildiği hâlde dosyadaki şifre alanı çok daha uzundur, çünkü hash'lenmiş hâli tutulur. Dosyada `syslog`, `messagebus`, `avahi`, `gdm` gibi servis hesapları ve kullanıcı hesapları vardır; servis hesaplarının şifre alanında `*`, `mysql` hesabında `!` bulunur, yani bu hesapların kullanılabilir bir şifresi yoktur (ekrandan, 00:30:00).

Sunumdaki komutlar (ekrandan, 00:30:00):

```bash
cd ~
sudo cp /etc/shadow ~/shadowtext
cat shadowtext
```

Dosya ev dizinine kopyalanıp içeriği yazdırılır. Kopyaya okuma hakkı verildiği için sonraki adımlarda `sudo` gerekmez.

> **Ders sonrası not:** Hoca alanları "kullanıcı adı, şifresi, id'si, grupları ve hakları" diye saydı; bunlar daha çok `/etc/passwd` dosyasının alanlarıdır. `/etc/shadow` satırında büyük olasılıkla şu alanlar `:` ile ayrılır: kullanıcı adı, şifre hash'i, son şifre değişikliği tarihi (1 Ocak 1970'ten beri gün), en az ve en çok şifre geçerlilik süresi, uyarı süresi ve diğer hesap süresi alanları.

### 7.2 Kırma ve sonucu görme

Sunumdaki adımlar (ekrandan, 00:30:00, slayt önizlemesi): hash'lenmiş şifrenin olduğu kullanıcıyı bulmak, `john` komutu ile shadowtext dosyasındaki hash'lenmiş şifreleri kırmak ve `--show` parametresi ile kırılan şifreyi görmek.

```bash
john shadowtext          # dosyadaki hash'leri kırmaya çalışır
john --show shadowtext   # kırılan şifreleri gösterir
```

Brute force kullanımında fazla parametreye gerek yoktur. John dosyadaki satırları inceler, `:` ayırıcısından sonra gelen alanı şifre alanı olarak tanır (farklı ayırıcılar John'un argümanlarıyla seçilebilir) ve hash'i kırmaya çalışır. Kırılacak satırın şifre alanı `$1$` ile başlıyordu (ekrandan, 00:30:00); John bir şifre bulduğunu ve hash'in MD5 ile şifrelendiğini bildirdi. Kıracak başka hash kalmadığı için işlem kendiliğinden bitti. `--show` ile bakıldığında aynı satırın hash'lenmiş hâlinin yerine kırılmış şifre yazdırıldı; şifre kısa bir sayı dizisiydi.

> **Ek bilgi (derste anlatılmadı):** Linux'ta `$1$` öneki MD5 tabanlı crypt biçimini, `$5$` SHA-256 ve `$6$` SHA-512 tabanlı biçimleri gösterir; iki `$` arasındaki ikinci parça tuzdur (salt). Tuz, aynı şifrenin farklı kullanıcılarda farklı hash üretmesini sağlar ve hazır rainbow table'ları işe yaramaz hâle getirir.

### 7.3 Süre ve GPU

İşlem çok hızlı bitti, çünkü şifre bilerek kısa seçilmişti. Brute force karakter sayısına bağlı olarak tek tek dener; şifre ne kadar uzunsa deneme o kadar uzun sürer. John ve benzeri araçların hepsi aynı durumdan muzdariptir: ciddi işlemci gücü gerekir.

Saldırganın işini kolaylaştıran çözüm GPU kullanmaktır. GPU'ların yüksek aritmetik işlem gücü, Bitcoin madenciliğinde hash çözmek için kullanılan mantıkla hash kırmada da kullanılabilir. Güçlü bir GPU ya da GPU mimarisine sahip başka bir işlemci varsa John ve diğer araçlara bir argümanla aygıt (device) tanımlanarak kullanılabilir. Hocanın ifadesiyle böylece 3-4 günde kırılacak bir şifre 2-3 saat içinde kırılabilir. DVWA'daki şifreler 5-6 haneli olduğu için onların kırılması biraz daha uzun sürer; aynı uygulama kurularak bu hash'ler denenebilir.

> **Hocanın vurgusu:** SQL injection ile veritabanından şifre hash'leri alınır, John the Ripper ile kırılır. İkisi birlikte kullanıldığında yalnız veritabanına değil, sisteme admin olarak da girilebilir.

## 8. Paketlerin kontrolü: proxy, Wireshark ve OSI katmanları

Sohbetten gelen bir soru üzerine (bkz. Örnek Sorular) proxy'nin yalnız elle yazılan adresleri değil, tarayıcıdan çıkan bütün istekleri yakaladığı gösterildi: başka bir siteye gidildiğinde de istek önce proxy'ye düşer, sonra dışarı çıkar. Ardından bu fikir OSI katmanlarıyla genelleştirildi. Yeni bir tahta sayfasında istemci ve web sunucusu makineleri ve aralarındaki katmanlar çizildi.

İstemci kendi makinesinde yukarıdan aşağıya bütün katmanları kontrol edebilir:

- Uygulama katmanında HTTP protokolünü,
- TCP ve IP paketlerini,
- Ağ katmanını,
- Veri bağı katmanındaki aygıtı.

Bu istemcinin kendi alanıdır; buradan web sunucusuna gidecek her şey, her türlü saldırı ve istek belirlenebilir. İsteğin bir siteden ya da başka bir siteye gönderiliyor olması fark etmez. Önemli olan, sunucu tarafında gelebilecek istekleri değerlendirip savunma yapmaktır.

Sohbette OWASP ZAP gibi başka proxy araçları da önerildi; hoca bunların da kullanılabileceğini söyledi ve Wireshark ile de paketlerin TCP seviyesine kadar kontrol edilebildiğini belirtti.

> **Ders sonrası not:** Hoca OSI katmanlarını tahtada "uygulama, oturum, sunum, ağ, taşıma, veri bağı, fiziksel" sırasıyla saydı. Doğru sıra yukarıdan aşağıya uygulama, sunum, oturum, taşıma, ağ, veri bağı, fiziksel katmandır.

> **Ders sonrası not:** Hoca Wireshark'ı bir an kendi kullandığı proxy olarak andı ve onunla da paketlerin değiştirilebileceğini ima etti. Wireshark büyük olasılıkla burada yalnız paket yakalama ve inceleme aracı olarak düşünülmelidir; trafiği izler ama Burp Suite ya da ZAP gibi araya girip isteği değiştirmez. İstek değiştirmek için oturumda Burp Suite kullanıldı.

## 9. High ve impossible seviyeleri, PDO ve CSRF token'ları

### 9.1 High seviye

High seviye oturumda ayrıntılı işlenmedi; çok bir şey değişmez ve yine Burp Suite üzerinden aşılabilir. Bir öğrencinin isteği üzerine girdi alma biçimi gösterildi: "buraya tıklayın" bağlantısına basınca bir açılır pencere (pop-up) açılır, değer burada girilir. Bu pek kullanıcı dostu değildir. Uygulama bir oturum (session) oluşturur ve parametreyi bu oturum üzerinden taşıyarak sorgunun içine yerleştirir. Değerin oturum üzerinden gönderilmesi dışında ekstra bir önlem yoktur; bu da istemci tarafında, görsel arayüzde yapılmış bir değişikliktir ve çözüm değildir.

### 9.2 Impossible seviye ve PDO

Impossible seviyede oturum kaldırılmıştır; geliştiriciler ne kadar gereksiz olduğunu anlamıştır. İstek yine bilinen GET ile gelir (ekrandan, 00:45:00: impossible seviyede User ID metin kutusu). Bu sefer değişiklik web sunucusunda yapılır: veritabanı nesneleri web sunucusuna taşınır, eşlenir (map) ve sorgunun kontrolü orada sağlanır; kontrol geçtikten sonra veritabanına gidilir. Bu en net çözümdür. PHP'de bunun karşılığı PDO'dur (hoca emin olmadığını da belirterek PDO'yu andı).

Benzer veri nesne modelleri modern mimarilerde de görülür; örneğin MVVM'deki view model'ler ya da veritabanı modelleri. Burada yalnız veritabanının modelleri değil, istemci tarafında tasarlanan şeylerin nesneleri de web sunucusunda bulunabilir. Bu kısım modülerlik ve dependency injection sağlamak için yapılmış bir yaklaşımdır, siber güvenlikle ilgisi yoktur. Buna karşılık veritabanı nesnelerinin web sunucusunda gösterilmesi SQL injection'a karşı en iyi önlemi sağlamak için yapılır.

Bir öğrencinin sorusu üzerine bu eşlemenin ne sağladığı açıklandı (bkz. Örnek Sorular). Low seviyeye dönülüp hatalı bir girdi verildiğinde ekrana doğrudan genel bir MySQL hatası düştüğü gösterildi: sunucu sorgunun çalışıp çalışmayacağını hiç kontrol etmiyor, girdiyi veritabanına paslıyor ve hatayı veritabanından alıyor. Bu, web sunucusunda kontrol yapılmadığını gösteren kötü bir işarettir.

Java ve .NET gibi ortamlarda bu yapılar artık hazır paketler hâlinde gelir ve geliştirici çoğu zaman onları görmez bile; yalnız değiştirmek istediği kısımları değiştirir. Yine de böyle bir yapının varlığından haberdar olmak ve karşılaşıldığında ne işe yaradığını anlamak gerekir. PHP için MySQL PDO'ya bakılması önerildi.

> **Ek bilgi (derste anlatılmadı):** PDO'nun SQL injection'a karşı asıl gücü hazırlanmış ifadelerden (prepared statement) gelir. Sorgu `SELECT ... WHERE user_id = :id` gibi bir yer tutucuyla önceden hazırlanır, kullanıcı girdisi ayrı bir parametre olarak bağlanır; böylece girdi hiçbir zaman SQL kodu olarak yorumlanmaz. DVWA'nın impossible seviyesi büyük olasılıkla ayrıca girdinin sayı olup olmadığını da denetler.

### 9.3 Anti-CSRF token'ları

Impossible seviyenin kaynak kodundaki token kontrolleri SQL injection ile ilgili değildir. Bunlar anti-CSRF (cross-site request forgery) token'larıdır: sayfaya her girişte yeni bir değer üretilir, böylece sahte istek (forgery) yapılması önlenir. Farklı framework'lerde farklı adlarla geçer; örneğin ASP.NET MVC'de request forgery token olarak görülür, DVWA'da session token denmiştir. Amaç her durumda bir CSRF token'ı oluşturmaktır. Web ya da mobil uygulama geliştirirken bu token'lar ve veri nesne modelleriyle büyük olasılıkla karşılaşılır; ne işe yaradıklarını bilmek, "bu neden var" sorusunun cevabını verir.

### 9.4 Genel değerlendirme

SQL injection aslında biraz MySQL bilgisi ile istemci-sunucu-veritabanı mimarisini bilmeye dayanır. Proxy ile isteğin nasıl değiştirileceğini, GET isteğinin ne olduğunu, HTTP protokolünün hangi seviyede çalıştığını ve isteklerin nasıl gönderildiğini bilen biri için bu saldırı oldukça kolaydır. Bunları otomatik yapan hazır araçlar da vardır; sızma testi (pen test) yapanlar her seferinde girdileri elle yazmaz, önceden hazırladıkları araçları çalıştırır. Siber güvenliği merak edenlere Kali Linux'u kurup forumları takip etmeleri önerildi.

Sonraki uygulamalarda XSS (cross-site scripting) ve cross-site request forgery saldırılarının işleneceği söylendi: istemcilerdeki token'ları çalarak hangi bilgilere ulaşılabileceği, bunların nasıl manipüle edileceği ya da sistemin nasıl çökertilebileceği.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:18:25): Burp Suite kurulu ve çalışıyor. Tarayıcıdan bir bağlantıya gidildiğinde proxy kendiliğinden devreye girer mi? Proxy'nin aktif olması için ne yapmak gerekir?

> **Cevap (derste verildi):** Girmez. Tarayıcı varsayılan olarak istekleri doğrudan sunucuya gönderir ("No proxy"). Tarayıcının ağ ayarlarında manuel proxy seçilip HTTP proxy olarak `127.0.0.1`, port olarak `8080` (Burp Suite'in dinlediği adres) girilmelidir; HTTPS için de aynı proxy kullanılmalıdır (ekrandan, 00:20:00).

**Soru 2** (derste sözlü, 00:34:46): Burp Suite'te hedef sitenin adresini nereye yazıyoruz?

> **Cevap (derste verildi):** Adres yazılmaz. Tarayıcı proxy'ye bağlandıktan sonra tarayıcıdan çıkan bütün istekler, hangi siteye giderse gitsin, önce Burp Suite'e düşer, sonra dışarı çıkar. Bu yüzden başka bir siteye gidildiğinde de istek intercept ekranında görünür.

**Soru 3** (derste sözlü, 00:39:00): High seviyede SQL injection nasıl gerçekleşiyor, savunma nasıl kırılıyor?

> **Cevap (derste verildi):** High seviye de yine Burp Suite ile aşılır. Bu seviyede değer bir açılır pencereden alınıp oturum (session) üzerinden sorguya taşınır; bu istemci tarafında bir değişikliktir ve ek bir sunucu tarafı kontrol getirmez. Asıl çözüm impossible seviyedeki gibi sunucu tarafında PDO ile kontrol yapmaktır.

**Soru 4** (derste sözlü, 00:44:55): Veritabanı nesne modeli her SQL sorgusunu başka bir şeye mi çeviriyor, sorguyu bir şekilde ayırıyor mu?

> **Cevap (derste verildi):** Veritabanındaki her tabloyu bir sınıf, her kolonu da o sınıfın bir özelliği gibi düşünün; ikisi birbirine eşlenir. Bu iki şey sağlar: web sunucusu ile veritabanı birbirini tanır (bir tarafta yapılan değişiklik diğer tarafa da yansıtılmak zorunda kalır) ve web sunucusu veritabanında ne olduğunu bilir. Böylece istek doğrudan veritabanına paslanmak yerine web sunucusunda incelenir: böyle bir tablo var mı, böyle bir kolon var mı, bu sorgu çalışır mı, hata döner mi? Bu kontrol savunma sağlar.

## Dersin Toparlaması

Bu uygulamada DVWA'nın medium seviyesindeki SQL injection savunmasının neden yetersiz olduğu gösterildi. Açılır liste ve POST yöntemi istemci tarafında, escape fonksiyonu sunucu tarafında bir önlem gibi görünse de saldırgan kendi bilgisayarındaki her şeyi kontrol ettiği için Burp Suite gibi bir proxy ile isteğin gövdesine doğrudan SQL girdisi yazıp low seviyedeki bütün saldırıları tekrarlayabilir. Tablo adları `information_schema.tables` üzerinden, kullanıcı kimlikleri ve şifre hash'leri `users` tablosundan çekildi.

İkinci bölümde hash'lenmiş şifrelerin nasıl kırılabileceği işlendi: brute force, dictionary attack ve rainbow table yöntemleri karşılaştırıldı, John the Ripper ile Linux'un `/etc/shadow` dosyasındaki MD5 tabanlı bir hash kırıldı. Bütün şifrelerin kırılabileceği, meselenin zaman ve işlem gücü olduğu ve GPU'nun bu süreyi kısalttığı vurgulandı. Son olarak gerçek çözümün sunucu tarafında, veritabanı nesnelerini sunucuya eşleyip sorguyu orada denetleyen PDO gibi yapılarla sağlandığı gösterildi. Sonraki uygulamalarda XSS ve CSRF saldırılarına geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
