# Ders 7 Lab Genişletilmiş Notu: SQL Injection (Low Seviye) ve DVWA Ortamı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Amacı ve Yeri
- 2. DVWA: Zafiyetli Web Uygulaması
- 3. DVWA Kurulumu
- 4. Güvenlik Seviyeleri ve SQL Injection Formu
- 5. SQL Injection Nedir?
- 6. Açığın Keşfi: Tek Tırnak ve Hata Mesajı
- 7. Low Seviye Kaynak Kodunun İncelenmesi
- 8. Yorum Satırı ve Her Zaman Doğru Koşul
- 9. UNION ile Keşif: Sürüm, Tablolar, Kolonlar
- 10. Kullanıcı Bilgilerinin ve Şifre Özetlerinin Çekilmesi
- 11. Kolon Sayısı Kuralı ve concat
- 12. Savunma: Sunucu Tarafı Denetim ve Üst Seviyeler
- 13. Güvenlik ve Yazılım Mimarisi
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun Amacı ve Yeri

Bu uygulama oturumunun konusu SQL injection'dır. Bir önceki uygulamada buffer overflow gösterilmişti; SQL injection ise bir web arayüzü üzerinden gerçekleştirilen bir saldırı türüdür. SQL injection ile çok daha karmaşık saldırılar yapılabildiği için konu aşama aşama ele alındı: önce saldırının yapılacağı ortamın nasıl kurulduğu, sonra en düşük (Low) güvenlik seviyesindeki saldırılar ve bunlara karşı alınabilecek önlemler. Medium ve High seviyeleri sonraki uygulamaya bırakıldı.

Sunumun kapağı "SQL Injection (Low)" başlığını taşıyordu (ekrandan, 00:10:00). Uygulama, Ubuntu çalışan bir sanal makinede `localhost` üzerinden yapıldı; sanal makine olduğu için sayfalar zaman zaman yavaş yüklendi.

## 2. DVWA: Zafiyetli Web Uygulaması

Kullanılan uygulamanın adı DVWA'dır (Damn Vulnerable Web Application). PHP ve MySQL ile yazılmış bir web uygulamasıdır: web sunucusu tarafında PHP betikleri, veritabanı tarafında MySQL vardır. Uygulamanın üzerinde çeşitli formlar bulunur ve bu formlara seviye seviye güvenlik önlemleri uygulanmıştır. Amaç bu seviyeleri sırayla aşmaktır.

DVWA'nın menüsünde SQL injection dışında Brute Force, Command Injection, CSRF, File Inclusion, File Upload, Insecure CAPTCHA, SQL Injection (Blind), Weak Session IDs, XSS (DOM, Reflected, Stored), CSP Bypass ve JavaScript başlıkları da vardır (ekrandan, 00:30:00). XSS (Cross-Site Scripting) ve CSRF (Cross-Site Request Forgery) konularının da aynı uygulama üzerinden anlatılacağı belirtildi; bu yüzden ortamın nasıl kurulduğu sunumun ilk kısmına alındı.

## 3. DVWA Kurulumu

Kurulum Ubuntu 18.04 üzerinde test edilerek gösterildi; farklı bir işletim sistemi de kullanılabilir.

**1. adım: paketler.** Önce `sudo apt` ile paket listesi güncellenir ki kütüphanelerin son sürümleri indirilebilsin. Ardından tek satırlık bir komutla Apache 2 web sunucusu, MySQL veritabanı sunucusu, PHP modülü, PHP'nin MySQL bağlayıcısı, PHP'nin Apache 2 ile ilgili diğer kütüphaneleri ve son olarak git kurulur. <!-- BELİRSİZ: 1. adımın komut satırı ekranda görülen karelerde yok; paket adları yalnız altyazıdan anlatım olarak alındı. -->

**2. adım: uygulamanın yerleştirilmesi ve ayarlar.** Slayttaki komutlar şöyledir (ekrandan, 00:15:00):

```text
1. DVWA'nın indirilmesi, varsayılan web uygulamasının silinmesi ve yerine DVWA'nın konulması
   cd ~
   git clone --recursive https://github.com/ethicalhack3r/DVWA.git
   sudo rm /var/www/html/index.html
   sudo cp -r ~/DVWA/* /var/www/html/
   cd /var/www/html

2. PHP config dosyasının oluşturulması
   sudo cp config/config.inc.php.dist config/config.inc.php

3. DVWA içinde genel kullanım için (yalnız SQL injection için değil) gerekli izinler
   sudo chmod 757 /var/www/html/hackable/uploads/
   sudo chmod 646 /var/www/html/external/phpids/0.6/lib/IDS/tmp/phpids_log.txt
   sudo chmod 757 /var/www/html/config

4. DVWA için PHP yapılandırması (allow_url_include ayarının off > on yapılması)
   sudo nano /etc/php/7.2/apache2/php.ini
   ; Whether to allow include/require to open URLs (like http:// or ftp://) as files.
   allow_url_include = Off   ->  On

5. Ayarların etkin olması için web sunucusunun (apache2) yeniden başlatılması
   sudo systemctl restart apache2
```

İzinler konusunda, uğraşmak istemeyenlerin hepsine 777 verebileceği ama derste yalnız gerekli izinlerin verildiği söylendi.

**Veritabanı yetkileri.** Kurulumdan sonra açılan ilk sayfada yapılandırmanın son durumunu gösteren bir panel vardır. "Create / Reset Database" ilk denendiğinde MySQL yapılandırmasının eksik olduğu görülür. Bunun için MySQL kullanıcısına sunumdaki komutlarla gerekli yetkiler verilir. Burada önemli bir uyarı yapıldı: bu komutlar MySQL'den çıkmadan, arka arkaya ve tek seferde çalıştırılmalıdır. Yetkiler yenilendikten (flush privileges) sonra MySQL'den çıkılırsa bir daha girilemeyebilir; bu durumda ya MySQL'in yapılandırma dosyalarıyla uğraşmak ya da baştan kurmak gerekir. <!-- BELİRSİZ: yetki komutlarının metni ekranda görülen karelerde yok. -->

Ardından "Create / Reset Database" düğmesine basıldığında saldırılar için gereken örnek veriler sisteme yüklenir ve "Setup successful" mesajı görünür. Oturumun sonunda, bu adımlar sırasıyla uygulanırsa ortamın büyük ölçüde hazır olacağı, en fazla tarayıcıda (Mozilla Firefox) bir iki ayar ve MySQL yetkileriyle ilgili küçük bir düzeltme gerekebileceği eklendi.

## 4. Güvenlik Seviyeleri ve SQL Injection Formu

"DVWA Security" sayfasında bütün saldırı türleri için güvenlik seviyesi seçilir. Low seçildiğinde SQL injection, XSS ya da brute force için yalnız düşük seviye saldırılar denenir; Medium ve High seçildiğinde o seviyelerin korumaları devreye girer. Medium daha karmaşık, High daha da karmaşık saldırılar gerektirir; Low'da ise çok basit saldırılarla sistem çökertilebilir. Bunlar aslında sistemin güvenlik bariyerlerinin seviyeleridir. Derste Low seçilip "Submit" edildi.

SQL Injection sayfasında çok basit bir form vardır: "User ID" kutusuna 1 yazılınca 1 numaralı kullanıcının (admin) adı ve soyadı, 2 yazılınca 2 numaralı kullanıcınınki gösterilir.

Formun arkasındaki veritabanı MySQL komut satırından incelendi. `SHOW DATABASES;` ile veritabanları listelendi. `information_schema`, bütün veritabanlarının şemalarını (tablolarını ve kolonlarını) tutan, MySQL ile varsayılan olarak gelen bir bilgi şemasıdır. `mysql` ve diğerleri MySQL'in kendi yapılandırma parametrelerini tutan varsayılan şemalardır. Uygulamanın veritabanı `dvwa`'dır. Bu veritabanına geçilip `SHOW TABLES;` çalıştırıldığında iki tablo görüldü: `guestbook` ve `users` (ekrandan, 00:35:00). `users` tablosunda beş kullanıcı vardır; ilki admin'dir.

## 5. SQL Injection Nedir?

Slayttaki tanımlar şöyledir (ekrandan, 00:20:00):

- Enjeksiyon saldırıları, kullanıcılardan gelen verilerin kontrol edilmeden komutlarda veya veritabanı sorgularında kullanılmasıyla meydana gelir.
- SQL injection saldırıları, hedef web sitesinin kullandığı veritabanında yetki olmaksızın SQL sorguları çalıştırılmasını sağlar.
- Veritabanı üzerinde SQL sorgularının yetkisiz kişilerce çalıştırılabilmesi, saldırganın sistemle ya da sistemi kullanan kullanıcıyla ilgili birçok veriye ulaşabileceği anlamına gelir.

Anlatımda bu şöyle açıldı: saldırgan aslında verinin içine komut gizler. Bu komutlar web sunucusu ya da veritabanı tarafında tamamen yetkisiz biçimde çalıştırılır. Normal kullanımda meşru olmayan sorgu ya da istekler gerçekleştirilebildiği için bu tür saldırılara "enjeksiyon" denir. Derste yapılacak bütün saldırılar, veritabanına denetlenmeden giden sorgulardır; bunlar biraz SQL bilgisi ve birkaç hileyle yapılabilir. Bu saldırıların mümkün olmasının nedeni, web sunucusu kodunu yazan geliştiricinin hatalı geliştirmesidir; düzgün yazılmış bir kodda bunları yapmak pek mümkün değildir.

## 6. Açığın Keşfi: Tek Tırnak ve Hata Mesajı

Saldırının ilk adımı, uygulamanın nelere izin verdiğini kurcalamaktır. SQL'de tırnak içine yazılan değer, metin (varchar) türündeki bir kolon için verilen değerdir. Formdaki değer doğrudan sorguya konuyorsa, tırnak içinde gönderildiği tahmin edilebilir. O halde kutuya bir tırnak eklemek hata üretmelidir.

Gerçekten de tırnak girildiğinde bir hata alındı. Bu hata web sunucusunun değil SQL'in sözdizimi hatasıdır ve hata mesajında üç tırnak görünür. Buradan şu sonuç çıkar: kullanıcının yazdığı tırnak hiç denetlenmeden MySQL'e gönderilmiştir. Yani web sunucusunda gerekli kontrol yapılmamıştır.

> **Hocanın vurgusu:** İstemci (tarayıcı) tarafından gelen her istek mutlaka web sunucusunda denetlenmelidir; hiçbir şey doğrudan veritabanına gönderilmemelidir. Bu, oturumun "ders 1"i olarak vurgulandı.

Bu noktada meslek hayatına bir bağlantı kuruldu. Mobil cihazların artması ve web uygulamalarının her platformda çalışabilmesi nedeniyle yıllardır web ve mobil uygulamaların kullanımı masaüstü uygulamalara göre artıyor. Mezunların büyük bölümü hem ön yüzde hem sunucu tarafında kod yazacak; yazdıkları her kodun sunucu tarafında denetlenmesi gerektiği bu örnekte açıkça görülüyor. CSRF'ye karşı sayfalarda görülen anti-forgery token'lar ve SQL injection'a karşı isteklerin sunucuya ulaşmadan önce denetlenmesi gibi uygulamaların nedeni de budur. Saldırı stratejisi bu bulgu üzerine kurulacaktır.

## 7. Low Seviye Kaynak Kodunun İncelenmesi

DVWA'da her sayfanın altında "View Source" düğmesi vardır. Gerçek bir sistemde kullanıcı kodu görmemelidir; burada test ortamında hem kullanıcı hem geliştirici olunduğu için kod görülebilir. `vulnerabilities/sqli/source/low.php` dosyası şöyledir (ekrandan, 00:25:00):

```php
<?php

if( isset( $_REQUEST[ 'Submit' ] ) ) {
    // Get input
    $id = $_REQUEST[ 'id' ];

    // Check database
    $query  = "SELECT first_name, last_name FROM users WHERE user_id = '$id';";
    $result = mysqli_query($GLOBALS["___mysqli_ston"],  $query ) or die( '<pre>' . ((is_object($GLOBALS["___mysqli_ston"]) ... /* satır ekranda kesik */

    // Get results
    while( $row = mysqli_fetch_assoc( $result ) ) {
        // Get values
        $first = $row["first_name"];
        $last  = $row["last_name"];

        // Feedback for end user
        echo "<pre>ID: {$id}<br />First name: {$first}<br />Surname: {$last}</pre>";
    }

    mysqli_close($GLOBALS["___mysqli_ston"]);
}

?>
```

Kodun yaptığı iş: istekte `Submit` var mı diye bakar, `id` parametresindeki değeri `$id` değişkenine atar ve bu değeri sorgudaki `'$id'` alanına koyar. Kullanıcının yazdığı tırnak tam buraya gelir ve koddaki ikinci tırnakla birleşince hata oluşur, çünkü sorgu doğrudan veritabanına gider. Sorgu `mysqli_query` ile çalıştırılır, sonuç satırları `mysqli_fetch_assoc` ile alınır ve `echo` ile formun altına yazdırılır.

Kod çok basittir ve "çalışıyor" denebilir. Ama Low seviyede bile çok ciddi bir açık vardır: `id` parametresinin taşıdığı değer hiç denetlenmeden MySQL'de çalıştırılmaktadır.

## 8. Yorum Satırı ve Her Zaman Doğru Koşul

Tırnak girildikçe sorgu hata verecektir. Bunu aşmak için MySQL'de satırın geri kalanını yorum yapan karakter kullanılır. Derste sorulan bu sorunun cevabı `#` (diyez) idi. Kutuya `1'#` girildiğinde komut hatasız çalıştı. Nedeni şudur: `$id`'den sonra koddaki kapanış tırnağı ve noktalı virgül artık yorum olmuştur; veritabanına giden kısım yalnız `... WHERE user_id = '1'` olur.

> **Ders sonrası not:** Derste "tire tire" (`--`) aranan cevap olarak kabul edilmedi. MySQL'de `#` satır sonuna kadar yorumdur; `-- ` (iki tireden sonra bir boşluk) da büyük olasılıkla aynı işi görür. Derste `#` kullanıldı.

Bu adım henüz veri sızdırmaz, ama sorguya istenen her şeyin eklenebileceğini gösterir. Ardından `OR` ile ikinci bir koşul eklendi. Kutuya şu girildi (ekrandan, 00:30:00):

```sql
1' or '0' = '0'#
```

Oluşan sorgu `SELECT first_name, last_name FROM users WHERE user_id = '1' or '0' = '0'` biçimindedir. `'0' = '0'` her satır için doğrudur, dolayısıyla `WHERE` koşulu bütün satırlarda sağlanır ve tablodaki beş kullanıcının hepsi listelenir: ekranda admin/admin, Gordon/Brown, Hack/Me, Pablo/Picasso ve Bob/Smith görünür (DVWA'nın varsayılan örnek kullanıcıları). Ancak hâlâ aynı tablodayız; başka tablolara çıkmak gerekir. Web sunucusunda hiçbir denetim olmadığını bildiğimiz için, sistemde tanımlı veritabanı kullanıcısının yetkileri dahilindeki her SQL komutu çalıştırılabilir.

**Soru:** Kimlikler sayısal (tırnaksız) olsaydı bu kodlar çalışır mıydı? **Cevap:** Evet, sayısal olsaydı değer tırnaksız gideceği için eklenen kodlar doğrudan çalışırdı; tırnağın sorunu olmazdı. Tırnaklı durumda ise saldırı, başa bir tırnak eklenerek yapılır.

## 9. UNION ile Keşif: Sürüm, Tablolar, Kolonlar

Sonraki soru, iki `SELECT` komutunun tek seferde çalıştırılması için hangi SQL komutunun kullanıldığıydı. Cevap `UNION`'dır (`OR` değil). `UNION` ile asıl sorgunun arkasına yeni bir `SELECT` yazılabilir ve sonucu sayfada görünür.

### 9.1 Veritabanı ve işletim sistemi sürümü

İlk olarak web sunucusunun ve veritabanının hangi sistemde çalıştığı, hangi veritabanının ve hangi sürümün kullanıldığı öğrenildi. Bunun için tırnak, `and` ile bir koşul, `UNION` ile sürümü döndüren bir `SELECT` ve sonda `#` yazıldı. Sonuçta MySQL kullanıldığı ve sistemde Ubuntu 18 kurulu olduğu görüldü. <!-- BELİRSİZ: sürüm sorgusunun tam metni ve çıktısı ekranda görülen karelerde yok. --> Sürüm sorgusu MySQL'e özgüdür; örneğin Oracle'da farklı yazılır. Veritabanı türünün nasıl bilineceği sorusuna verilen cevap şuydu: yaygın veritabanı sayısı az olduğu için sürümü öğrenen 3-5 komut sırayla denenir ve hangi veritabanında olunduğu hemen anlaşılır.

> **Ders sonrası not:** Derste "birçok SQL veritabanının MySQL'den, geri kalanların Oracle ve Microsoft'tan türediği" söylendi. Bu genelleme büyük olasılıkla doğru değildir: örneğin MariaDB MySQL'den türemiştir, ama PostgreSQL ve SQLite bağımsız projelerdir. Asıl nokta (birkaç sürüm komutunu deneyerek veritabanı türünü bulmak) geçerlidir.

> **Hocanın vurgusu:** Saldırılacak sistem hakkında ne kadar çok bilgi varsa saldırı o kadar etkili olur. Önce keşif (discovery), sonra saldırı.

### 9.2 Tablo adları

Tablolar `SHOW TABLES` ile görülebiliyordu; aynı bilgi `SELECT` ile `information_schema` üzerinden de alınabilir. `information_schema`, veritabanındaki diğer veritabanları ve tablolar hakkında bilgi tutar. Kutuya şu girildi (ekrandan, 00:35:00):

```sql
1' and '0' = '0' union select null, table_name from information_schema.tables where table_schema='dvwa'#
```

İlk kolona `null` yazılır, çünkü o kolondaki değere ihtiyaç yoktur; ikinci kolon tablo adını döndürür. Sonuçta ilk satır asıl sorgudan gelen 1 numaralı kullanıcıdır; diğer iki satır UNION'dan gelen `guestbook` ve `users` tablolarıdır. Bu sonuç, MySQL komut satırındaki `SHOW TABLES` çıktısıyla birebir aynıdır.

### 9.3 Kolon adları

Tablo bilinse de hangi kolonların çekileceğini bilmek gerekir; yüzlerce kolonu olan bir tabloda kolon adlarını bilmek yalnız gereken bilgiye ulaşmayı sağlar. Bunun için yine her zaman doğru koşul yazıldı, `UNION` ile ikinci sorguda ilk kolona `null`, ikinci kolona kolon adı istendi; kaynak yine `information_schema`, koşul `table_name = 'users'` idi ve sonda `#` vardı. Sonuçta `users` tablosunun kolonları listelendi. <!-- BELİRSİZ: kolon sorgusunun tam metni ekranda görülen karelerde yok; altyazıda "information schema ... where table name eşittir users" geçiyor, büyük olasılıkla information_schema.columns kullanıldı. -->

## 10. Kullanıcı Bilgilerinin ve Şifre Özetlerinin Çekilmesi

Tablo ve kolonlar bilindiğine göre veriler doğrudan çekilebilir. Diğer kolonlar da vardı ama kullanıcının kimliği ve şifresinin önemli olduğu varsayıldı. Her zaman doğru koşuldan sonra `UNION` ile `users` tablosundan kullanıcı kimliği (`user_id`) ve şifre (`password`) kolonları seçildi, sonda `#` ile kalan sorgu yorum yapıldı. Sonuçta admin dahil bütün kullanıcıların kimlikleri ve şifreleri alındı.

Şifreler çok uzun karakter dizileri olarak göründü; bu, şifrelerin hash'lendiğini gösterir. Kullanıcı kısa bir şifre girse bile veritabanına yazılırken hash'lenir ve 30-40 karakterlik bir dizi oluşur; bu bir seviye koruma sağlar. Ancak hash'leri kıran araçlar vardır; bunlar Kali'de hazır gelir, Ubuntu'da da paket yöneticisiyle kurulabilir. Bu araçlarla kaba kuvvet (brute force) saldırısı yapılıp hash'ler çözülebilir. Bu, belli bir karakter sayısına kadar mümkündür; daha uzun şifrelerde ciddi işlemci gücü ve zaman gerekir. Kısa şifreler ise çözülebilir.

> **Ek bilgi (derste anlatılmadı):** MySQL komut satırında görülen şifre değerleri 32 onaltılık karakterden oluşuyordu (ekrandan, 00:35:00); bu uzunluk MD5 özetiyle uyumludur. MD5 tuzsuz (salt kullanılmadan) saklandığında aynı şifre her kullanıcıda aynı özeti verir ve hazır tablolarla hızlı kırılabilir. Bu yüzden günümüzde bcrypt, scrypt ya da Argon2 gibi yavaş ve tuzlu yöntemler önerilir.

Bu bölüme kadar yapılan iş özetlendi: SQL injection ile veritabanına girilip sistem hakkında bilgi toplandı, tablo ve kolon adları öğrenildi ve gereken veriyi çeken sorgu, hiçbir izin ya da hak olmamasına rağmen, yalnız sunucu tarafı kodu yazan kişinin eksik ve hatalı kodundan faydalanılarak çalıştırıldı.

## 11. Kolon Sayısı Kuralı ve concat

Son olarak bir ek teknik gösterildi. Kaynak koda tekrar bakıldığında asıl sorgunun iki kolon (`first_name`, `last_name`) döndürdüğü görülür. `UNION` kullanıldığında UNION'dan sonraki sorgu da aynı sayıda, yani iki kolon döndürmelidir; iki kolonla başlayan bir sonuç iki kolonla devam etmelidir, aksi halde sonuç alınamaz. Bu yüzden derste yazılan bütün ikinci sorgular iki kolon döndürüyordu (gerekmeyen kolona `null` yazılarak).

Daha fazla kolon göstermek için SQL'de `concat` hilesi kullanılır: birden fazla kolon, aralarına bir ayraç konarak tek kolonda birleştirilir. Derste kullanıcı adı ile kimlik `concat` ile birleştirilip ilk kolon yapıldı, ikinci kolon olarak şifre verildi; böylece kolon sayısı yine ikiye eşit kaldı. `concat` olmadan üç alanı aynı anda göstermek mümkün olmazdı. Sorgu çalıştırıldığında her kayıt için birleştirilmiş alan "First name" satırında, şifre "Surname" satırında göründü. Ayracın beklendiği gibi işlemediği, onaltılık bir değerle (`0x...`) uğraşılırsa düzgün birleştirileceği söylendi. <!-- BELİRSİZ: concat sorgusunun tam metni, birleştirilen kolonlar ve ayraç değeri ekranda görülen karelerde yok. -->

## 12. Savunma: Sunucu Tarafı Denetim ve Üst Seviyeler

### 12.1 Neden veritabanında değil, sunucuda?

**Soru:** Veritabanı erişimindeki denetimi kodda yapmak yerine başka bir yöntem var mı; örneğin veritabanına doğrudan değil, arada başka bir yere erişip oradan veritabanına gitmek gibi? **Cevap:** İstemci zaten veritabanına doğrudan erişmez; önce web sunucusuna gider. Ekrandaki form web sunucusu tarafıdır; sorgu buraya gelir ve buradan veritabanına gönderilir. Veritabanı, gelen sorgunun kullanıcının hakkı olan meşru bir sorgu mu, geliştiricinin gerçekten bu amaçla yazdığı bir sorgu mu, yoksa bir saldırı mı olduğunu ayırt edemez. Bu yüzden savunma genelde veritabanına müdahale ederek değil, web sunucusu tarafında yapılır. Buradaki asıl sorun, geliştiricinin yazdığı kodun nelere yol açabileceğini bilmemesi ve yetkilendirme sorunudur.

Derste ilk savunma olarak şu öneri tartışıldı: kutuya serbest metin girilebildiği için tırnak gibi karakterler de girilebiliyor. Veritabanında zaten beş kullanıcı olduğuna göre, serbest kutu yerine kullanıcı numaralarını gösteren bir açılır liste (dropdown, combobox) kullanılsa ne olurdu? Medium seviyesinde tam olarak bu yapılmıştır: açılır listede tırnak yazılamaz. Bu bir seviye koruma sağlar ama yeterli değildir. Medium'un kaynak kodunda ayrıca tırnakların kaçış karakteriyle etkisizleştirildiği (escape) görülür; bu bile aşılabilir. Bunun ayrıntısı sonraki uygulamaya bırakıldı.

### 12.2 High ve Impossible seviyeleri

High seviyesinde kimlik, sayfadaki kutudan değil ayrı bir açılır pencereden girilir; sırf SQL injection yapılmasın diye bu yol seçilmiştir. Impossible seviyesi ise gerçekten aşılamayan son seviyedir; formda böyle hareketler yoktur.

**Soru:** Impossible seviyesinde ne yapılmış? **Cevap:** Ayrıntısı sonraki uygulamaya bırakıldı, ama kaynak koda hızlıca bakıldı. Kod bir anti-CSRF token kullanıyor (bu SQL injection'la doğrudan ilgili değil). Sunucu tarafında bir veritabanı nesnesi oluşturuluyor, kimlik bir parametre olarak veriliyor, sorgu `LIMIT 1` ile en fazla bir satır döndürecek biçimde sınırlanıyor ve parametreler PDO aracılığıyla bağlanıp (bind) sorgu yürütülüyor (execute), sonra sonuç alınıyor (fetch). Yani birçok koruma bir arada. Impossible seviyesinde sayfa normal çalışır: 3 girildiğinde yalnız 3 numaralı kullanıcı (Hack/Me) gösterilir ve adres satırında bir `user_token` parametresi görünür (ekrandan, 00:50:00).

> **Ders sonrası not:** Derste PDO "SQL injection'ı engelleyen bir araç" ve "bir veri nesne modeli, MVC'deki model gibi" diye anlatıldı. PDO (PHP Data Objects), PHP'nin veritabanı erişim katmanıdır; SQL injection'a karşı korumayı asıl sağlayan, PDO ile kurulan parametreli sorgulardır (prepared statements): sorgu yapısı ve kullanıcı verisi ayrı gönderildiği için veri hiçbir zaman komut olarak yorumlanmaz. Bu büyük olasılıkla anlatılmak istenenle aynıdır.

### 12.3 Geliştiricinin sorumluluğu

**Soru:** Bunu engellemek oldukça kolay görünüyor; sistemi tasarlayan kişinin bu açığı bırakması için kötü bir geliştirici olması mı gerekir? **Cevap:** Kişi çok başarılı bir geliştirici olabilir, ama güvenlik açısından da iyi olması gerekir. PHP'de bu çok basit görünse de Java ya da .NET gibi derlenerek çalışan platformlarda yazılan web sayfalarının önüne ve arkasına SQL injection'ı engelleyen kütüphaneler ve ek kodlar yerleştirilir; böylece geliştirici bu yükümlülüğün büyük kısmından kurtulur. Günümüzde web uygulaması yazanların çoğu bu savunmaları kendisi geliştirmek zorunda değildir, çünkü kullandıkları yazılım geliştirme platformu bunu sağlar. Ama bu da bir yere kadardır; daha karmaşık durumlarda yük yine geliştiriciye biner ve yaptığı şeyin farkında olması gerekir. Aksi halde, görüldüğü gibi tek bir tırnakla yapılabilecekler sınırsızdır: veritabanındaki her sorgu çalıştırılabilir, şifreler doğrudan görünmese bile hash'leri alınabilir ve bunlar da kırılabilir.

> **Ders sonrası not:** Korumayı sağlayan, dilin derlenmesi değil, kullanılan çerçevenin ya da veri erişim kütüphanesinin (ORM, parametreli sorgu API'leri) varsayılan olarak girdiyi sorgudan ayırmasıdır. Bu çerçeveler de ham SQL metni birleştirilerek kullanılırsa büyük olasılıkla aynı açık oluşur.

## 13. Güvenlik ve Yazılım Mimarisi

Oturum, güvenliğin yazılım mimarisiyle ilişkisine değinilerek kapandı. MVC ya da MVVM gibi mimarilerin, yazılım mühendisliğinde görülen yüksek uyum (cohesion), ayrıştırma (decoupling) ve gevşek bağlılık (loose coupling) ilkelerinin tek amacı modüler ve verimli kod yazmak değildir; bunlar aynı zamanda güvenli kod yazmak içindir. Web uygulaması tarafında denetlenmesi gereken işler orada denetlenmezse ve veritabanına sıçrarsa, bu oturumda görülen ve her şeyi yapabilen saldırılarla karşılaşılır. Bu yüzden yazılım mimarilerinin çıkış noktasının bir ayağının da bilgi sistemleri güvenliği olduğu vurgulandı.

## Örnek Sorular

**1.** (derste sözlü, 00:27:15) MySQL'de satırın geri kalanını yorum satırına çeviren karakter hangisidir?

> **Cevap (derste verildi):** `#` (diyez). Low seviyede `1'#` girildiğinde koddaki kapanış tırnağı ve noktalı virgül yorum olur ve sorgu hatasız çalışır.

**2.** (derste sözlü, 00:29:08) İki `SELECT` sorgusunu tek seferde çalıştırıp sonuçlarını birleştirmek için hangi SQL komutu kullanılır?

> **Cevap (derste verildi):** `UNION`. UNION'dan sonraki sorgu, asıl sorguyla aynı sayıda kolon döndürmelidir (bu derste iki kolon).

**3.** (ekrandan, 00:30:00) Low seviyedeki `SELECT first_name, last_name FROM users WHERE user_id = '$id';` sorgusuna `1' or '0' = '0'#` girildiğinde ne olur?

> **Cevap (derste verildi):** Sorgu `... WHERE user_id = '1' or '0' = '0'` olur; `#` kalan tırnağı ve noktalı virgülü yorum yapar. Koşul her satırda doğru olduğu için `users` tablosundaki beş kullanıcının hepsi listelenir.

**4.** (ekrandan, 00:35:00) `dvwa` veritabanındaki tabloların adlarını SQL injection ile nasıl öğrenirsiniz?

> **Cevap (derste verildi):** `1' and '0' = '0' union select null, table_name from information_schema.tables where table_schema='dvwa'#`. İlk kolon `null`, ikinci kolon tablo adıdır; sonuçta `guestbook` ve `users` görünür.

**5.** (derste sözlü, 00:45:12) Serbest metin kutusu yerine, veritabanındaki beş kullanıcının numaralarını gösteren bir açılır liste kullanılsaydı SQL injection önlenir miydi?

> **Cevap (derste verildi):** Bir seviye koruma sağlar (tırnak yazılamaz), ama yeterli değildir; Medium seviyesi bu yaklaşımı kullanır ve aşılabilir. Savunmanın asıl yeri web sunucusu tarafındaki girdi denetimidir.

## Dersin Toparlaması

Bu uygulamada DVWA üzerinde Low seviye SQL injection baştan sona gösterildi. Önce ortamın Ubuntu 18.04 üzerinde nasıl kurulduğu ve güvenlik seviyelerinin nasıl seçildiği anlatıldı. Ardından tek bir tırnakla SQL sözdizimi hatası alınarak girdinin denetlenmediği keşfedildi, kaynak kodda `$id`'nin doğrudan sorguya eklendiği görüldü. `#` ile sorgunun geri kalanı yorum yapıldı, `or '0' = '0'` ile bütün satırlar listelendi, `UNION SELECT` ve `information_schema` ile önce sistem bilgisi, sonra tablo ve kolon adları, en sonunda kullanıcı kimlikleri ve şifre özetleri çekildi. UNION'da kolon sayısının eşit olması gerektiği ve fazla alanların `concat` ile tek kolonda birleştirilebileceği gösterildi.

Savunma tarafında, veritabanının saldırıyı meşru sorgudan ayıramayacağı için denetimin web sunucusunda yapılması gerektiği vurgulandı. Açılır liste ve kaçış karakteri (Medium), ayrı giriş penceresi (High) ve PDO ile parametreli sorgu (Impossible) kısaca tanıtıldı. Medium ve High seviyelerinin nasıl aşıldığı ve Impossible seviyesinin ayrıntıları sonraki uygulamada ele alınacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
