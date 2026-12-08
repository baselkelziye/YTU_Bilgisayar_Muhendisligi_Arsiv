# Ders 9 Lab Çalışma Özeti: SQL Injection (Orta Seviye), Burp Suite ve John the Ripper ile Şifre Kırma

## Genel Konular

- Low seviyedeki SQL injection'ın kısa tekrarı
  - DVWA uygulamasının SQL Injection sayfasında low seviyede bir metin kutusuna girilen `id` değeri, PHP betiğinde hiçbir kontrol yapılmadan doğrudan SQL sorgusunun içine yazılıyordu.
  - Bu yüzden kasıtlı girdilerle sorgunun sözdizimi bozulabiliyor, veritabanındaki bütün tablolar ve kayıtlar çekilebiliyordu.
  - Veritabanında yalnız uygulama verisi değil, sisteme ait bilgiler (ör. hash'lenmiş kullanıcı şifreleri) de tutulduğu için SQL injection admin yetkisiyle sisteme girmeye kadar varabilir.
- Medium seviyedeki savunma
  - İstemci tarafında: metin kutusu bir açılır listeye (combo box / drop-down list) dönüştürülmüş, istek GET yerine POST ile gönderiliyor.
  - Sunucu tarafında: gelen değer bir escape fonksiyonundan geçiriliyor, bazı karakterler değiştiriliyor, sonra sorgu çalıştırılıyor.
  - Bu savunma geçerli değildir, çünkü saldırgan isteği tarayıcıdan çıktıktan sonra bir proxy ile değiştirebilir.
- HTTP GET ve POST
  - GET'te parametreler URL üzerinden taşınır: `localhost/vulnerabilities/sqli/?id=1&Submit=Submit#` (ekrandan, 00:10:00). `?` işaretine kadar olan kısım URL'in kendisi, sonrası argümanlardır.
  - POST'ta parametreler isteğin gövdesinde (body) gider, URL'de görünmez. Kullanıcı adres çubuğundan `id` değerini değiştiremez; bu küçük bir koruma sağlar ama gerçek bir savunma değildir.
- İstemci, web sunucusu ve veritabanı mimarisi
  - Web istemcisi (saldırgan) GET/POST ile web sunucusuna istek gönderir; web sunucusu sorguyu veritabanına (MySQL) iletir ve sonucu istemciye döndürür.
  - İstemci tarafı tamamen saldırganın kontrolündedir. Asıl savunma web sunucusu ile veritabanı arasında yapılmalıdır.
- Burp Suite ile istek yakalama ve değiştirme
  - Burp Suite, siber güvenlik çalışanlarının sık kullandığı bir proxy aracıdır: istekleri yakalar (intercept), okur ve değiştirir.
  - Firefox'ta manuel proxy ayarı: HTTP Proxy `127.0.0.1`, Port `8080`, "Also use this proxy for FTP and HTTPS" işaretli (ekrandan, 00:20:00).
  - Intercept açıkken POST isteğinin başlık bilgileri (tarayıcı, user agent, işletim sistemi) ve gövdesi (`id=1&Submit=Submit`) görülür; `id` değeri değiştirilip paket serbest bırakılır (forward).
- Proxy üzerinden medium seviye saldırı
  - Önce tırnak ve `#` ile sorgu bozulur; MySQL'den sözdizimi hatası dönmesi, girdinin web sunucusunda kontrol edilmeden veritabanına ulaştığını gösterir.
  - Tablo adlarını çeken sorgu (ekrandan, 00:25:00): `1 and 0=0 union select null,table_name from information_schema.tables`
  - Kullanıcı kimlikleri ve şifre hash'lerini çeken sorgu (ekrandan, 00:40:00): `1 and 0 = 0 union select user_id, password from users`
- Şifre hash'leri ve şifre kırma yöntemleri
  - Şifreler veritabanında açık değil, bir hash fonksiyonundan geçirilmiş hâlde tutulur. Bu bir seviye savunmadır, tam çözüm değildir.
  - Brute force: bütün olasılıkları işlemci gücüyle tek tek dener; her şifreyi kırabilir ama çok zaman alır.
  - Dictionary attack: sık kullanılan, önceden tanımlı şifrelerin hash'leri üzerinden arama yapar.
  - Rainbow table: belirli bir uzunluğa kadar bütün karakter kombinasyonlarının hash'lerini tutan bir arama tablosudur; uzunluk arttıkça boyut üstel büyüdüğü için kısa şifrelerde işe yarar.
- John the Ripper ile Linux şifre hash'i kırma
  - `/etc/shadow` dosyası kullanıcıların ve servislerin hash'lenmiş şifrelerini tutar; alanlar `:` ile ayrılır.
  - Adımlar (ekrandan, 00:30:00): `cd ~`, `sudo cp /etc/shadow ~/shadowtext`, `cat shadowtext`; sonra `john shadowtext` ile kırma, `--show` parametresiyle kırılan şifreyi görme.
  - Hash `$1$` önekiyle başlıyordu; John bunu MD5 ile şifrelenmiş olarak tanıdı ve kısa demo şifresini hemen kırdı.
- High ve impossible seviyeleri
  - High seviyede değer bir açılır pencereden (pop-up) alınıp oturumda (session) taşınıyor; bu da istemci tarafında bir değişikliktir.
  - Impossible seviyede veritabanı nesneleri web sunucusuna taşınıyor (PDO) ve sorgu orada kontrol ediliyor; ayrıca anti-CSRF token kullanılıyor.

## Hocanın Özellikle Vurguladığı Kısımlar

- İstemci tarafında yapılan her şey aşılabilir
  - Saldırgan kendi bilgisayarından çıkan bütün paketleri (HTTP'den TCP/IP'ye, veri bağı katmanına kadar) kontrol edebilir. Açılır liste ve POST gibi önlemler bir seviye koruma sağlar ama sunucu tarafında kontrol yapılmadıkça SQL injection engellenemez.
- Medium seviyedeki "savunma" yanıltıcıdır
  - Uygulama savunma yaptığını zanneder; Burp Suite ile paket içine doğrudan aynı SQL injection yazılarak low seviyedeki bütün saldırılar tekrarlanır.
- Bütün şifreler kırılabilir; mesele zaman ve işlem gücüdür
  - Brute force süresi şifre uzunluğuyla hızla artar. GPU kullanmak hash kırma süresini ciddi biçimde kısaltır (Bitcoin madenciliğindeki mantığa benzer).
- SQL injection ile şifre kırmanın birleşimi
  - SQL injection ile veritabanından şifre hash'leri alınır, John the Ripper ile kırılır; böylece yalnız veritabanına değil sisteme admin olarak da girilebilir.
- Doğru çözüm sunucu tarafında yapısal kontroldür
  - Veritabanı tabloları sınıflara, kolonlar sınıf özelliklerine eşlenir (PDO, veri nesne modelleri). Web sunucusu sorgunun çalışıp çalışmayacağını veritabanına göndermeden önce denetleyebilir.
- Hata mesajının ekrana düşmesi kötü bir işarettir
  - Low seviyede MySQL hatasının doğrudan ekranda görünmesi, web sunucusunda hiçbir kontrol yapılmadığını gösterir.

## Kısa Tekrar Notları

- Medium seviye: combo box + POST (istemci) ve escape fonksiyonu (sunucu).
- GET parametreleri URL'de, POST parametreleri gövdede gider.
- Burp Suite: tarayıcı proxy'si `127.0.0.1:8080`; intercept, değiştir, forward.
- İstemci tarafı saldırganın alanıdır; savunma web sunucusu ile veritabanı arasında yapılır.
- `information_schema.tables` tablo adlarını, `users` tablosu kullanıcı kimlikleri ve şifre hash'lerini verir.
- Şifre kırma yöntemleri: brute force, dictionary attack, rainbow table.
- `/etc/shadow` hash'lenmiş şifreleri tutar; `$1$` MD5 tabanlı hash'i gösterir.
- John the Ripper: `john <dosya>` kırar, `john --show <dosya>` sonucu gösterir.
- GPU, hash kırmayı büyük ölçüde hızlandırır.
- Impossible seviye: PDO ile sunucu tarafı kontrol ve anti-CSRF token.

## Detaylı Açıklamalar

- **Medium seviyede ne değişti?** Low seviyede kullanıcı metin kutusuna istediği her şeyi yazabiliyor ve form GET ile gönderildiği için `id` değerini adres çubuğundan da değiştirebiliyordu. Medium seviyede metin kutusu yerine yalnız hazır kullanıcı numaralarının seçilebildiği bir açılır liste var ve form POST ile gönderiliyor. Sunucu tarafında ise gelen değer bir escape fonksiyonundan geçirilip bazı karakterler değiştiriliyor. Ekrandan seçim yapmak zorunda kalan bir kullanıcı için bu bir engel gibi görünür, ama isteği tarayıcı dışında değiştirebilen bir saldırgan için değildir.
- **Proxy neden her şeyi değiştirir?** Tahtaya çizilen şemada üç kutu vardır: web istemcisi, web sunucusu ve veritabanı. İstemci kutusu saldırganın kendi alanıdır; araya bir proxy konarak istek daha bilgisayardan çıkmadan değiştirilebilir. OSI katmanları açısından da istemci makinesinde uygulama katmanındaki HTTP isteğinden TCP/IP paketlerine ve ağ aygıtına kadar her şey saldırganın kontrolündedir. Bu yüzden asıl önlem, isteği karşılayan web sunucusundaki PHP kodu ve veritabanı ile arasındaki prosedürlerdir.
- **Burp Suite ile uygulama:** Firefox'un bağlantı ayarlarında "No proxy" yerine manuel proxy seçilip HTTP proxy olarak `127.0.0.1` ve port `8080` girilir; bu, Burp Suite'in yerel makinede dinlediği adrestir. Ardından Burp'te intercept açılır ve formdan istek gönderilir. Yakalanan POST isteğinde başlık bilgileri ve gövdede `id=1&Submit=Submit` görülür. Gövdedeki `1`, `3` yapılıp paket serbest bırakıldığında sayfa 3 numaralı kullanıcıyı gösterir. Aynı yolla gövdeye SQL injection girdisi yazılır: önce tırnak ve `#` ile MySQL sözdizimi hatası alınır, sonra `information_schema.tables` üzerinden bütün tablo adları, `users` tablosundan da kullanıcı kimlikleri ve şifre hash'leri çekilir.
- **Hash'lenmiş şifreler ve kırma yöntemleri:** Çekilen şifre alanları karmaşık görünen hash değerleridir; aslında kullanıcıların kısa şifrelerinin bir hash fonksiyonundan geçirilmiş hâlidir. Brute force yöntemi bütün kombinasyonları dener ve her şifreyi kırabilir ama süre uzunlukla birlikte çok artar. Dictionary attack, sık kullanılan şifrelerin hash'lerini içeren bir listede arama yapar. Rainbow table belirli bir uzunluğa kadar bütün kombinasyonların hash'lerini tutar; her ek karakter kombinasyon sayısını karakter kümesi boyutu kadar katladığı için uzun şifrelerde pratik değildir.
- **John the Ripper uygulaması:** Demo Ubuntu üzerinde yapıldı (Kali Linux'ta araç hazır gelir). `/etc/shadow` dosyası ev dizinine kopyalanıp içeriği yazdırıldı; dosyada servis hesapları ve kullanıcılar `:` ile ayrılmış alanlarla listelenir. Kırılacak satırın şifre alanı `$1$` ile başlıyordu. `john shadowtext` komutu dosyadaki şifre alanlarını bularak kırmaya başladı, hash türünü MD5 olarak tanıdı ve şifreyi buldu; `--show` parametresi kırılan şifreyi ilgili satırın yanında gösterdi. Şifre çok kısa seçildiği için işlem anında bitti; uzun şifrelerde günler sürebilir. GPU'nun aritmetik gücü John gibi araçlara bir aygıt (device) argümanıyla verilerek süre kısaltılabilir.
- **Impossible seviyede doğru çözüm:** Impossible seviyede istek yeniden GET ile gelir ama değişiklik web sunucusundadır: veritabanı nesneleri sunucuya eşlenir (PHP'de PDO) ve sorgu veritabanına gitmeden önce sunucuda denetlenir. Tablolar sınıflara, kolonlar özelliklere karşılık gelir; böylece sunucu veritabanında ne olduğunu bilir ve geçersiz bir sorguyu veritabanına iletmez. Kaynak koddaki token kontrolleri SQL injection ile ilgili değildir; her sayfa isteğinde yeni üretilen anti-CSRF (cross-site request forgery) token'larıdır ve farklı framework'lerde (ör. ASP.NET MVC'de request forgery token) başka adlarla geçer.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
