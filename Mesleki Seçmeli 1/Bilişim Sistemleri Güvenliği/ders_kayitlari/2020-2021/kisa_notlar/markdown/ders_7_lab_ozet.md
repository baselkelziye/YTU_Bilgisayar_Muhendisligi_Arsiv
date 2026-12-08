# Ders 7 Lab Çalışma Özeti: SQL Injection (Low Seviye) ve DVWA Ortamı

## Genel Konular

- DVWA uygulama ortamı
  - DVWA (Damn Vulnerable Web Application), PHP ve MySQL ile yazılmış, bilerek zafiyetli bırakılmış bir web uygulamasıdır. Sunucu tarafında PHP betikleri, veritabanı tarafında MySQL vardır.
  - Uygulamada SQL injection dışında brute force, command injection, XSS ve CSRF gibi saldırı türleri için de formlar bulunur.
  - Her saldırı türü için güvenlik seviyesi (Low, Medium, High, Impossible) "DVWA Security" sayfasından seçilir. Low en basit saldırılarla aşılabilen, korumasız seviyedir.
- DVWA kurulumu (Ubuntu 18.04 üzerinde)
  - Önce paket listesi güncellenir, sonra tek komutla Apache 2 web sunucusu, MySQL sunucusu, PHP modülü, PHP-MySQL bağlayıcısı, Apache için PHP kütüphaneleri ve git kurulur.
  - Slayttaki 2. adım (ekrandan, 00:15:00):
    - DVWA GitHub'dan `git clone --recursive https://github.com/ethicalhack3r/DVWA.git` ile indirilir, varsayılan `/var/www/html/index.html` silinir, DVWA dosyaları `/var/www/html/` altına kopyalanır.
    - `config/config.inc.php.dist` dosyası `config/config.inc.php` adıyla kopyalanır.
    - Genel kullanım için gerekli izinler verilir: `hackable/uploads/` ve `config` klasörlerine 757, `phpids_log.txt` dosyasına 646.
    - `/etc/php/7.2/apache2/php.ini` içinde `allow_url_include` ayarı Off'tan On'a çevrilir.
    - Ayarların etkin olması için `sudo systemctl restart apache2` ile web sunucusu yeniden başlatılır.
  - MySQL kullanıcısına gerekli yetkiler verilir; sonra "Setup / Reset DB" sayfasındaki "Create / Reset Database" düğmesi örnek veriyi yükler.
- SQL injection kavramı
  - Enjeksiyon saldırıları, kullanıcıdan gelen verinin kontrol edilmeden komutlarda ya da veritabanı sorgularında kullanılmasıyla oluşur (ekrandan, 00:20:00).
  - SQL injection, hedef web sitesinin veritabanında yetki olmaksızın SQL sorgusu çalıştırmayı sağlar. Bu da saldırganın sistemle ve kullanıcılarla ilgili pek çok veriye ulaşması demektir.
  - Açığın kaynağı, sunucu tarafı kodu yazan geliştiricinin girdiyi denetlememesidir.
- Low seviye SQL injection uygulaması
  - Form, girilen kullanıcı numarasına (User ID) göre kullanıcının adını ve soyadını gösterir.
  - Tek tırnak girildiğinde MySQL sözdizimi hatası döner; bu, girdinin denetlenmeden veritabanına gittiğini gösterir.
  - `#` ile sorgunun geri kalanı yorum satırına çevrilir; `or '0' = '0'` ile her zaman doğru koşul eklenir; `UNION SELECT` ile ikinci bir sorgunun sonucu sayfaya taşınır.
  - Bu yolla veritabanı sürümü ve işletim sistemi, tablo adları, `users` tablosunun kolonları ve son olarak kullanıcı kimlikleri ile şifre özetleri (hash) elde edilir.
- Savunmaya giriş
  - Medium seviyede serbest metin kutusu yerine açılır liste kullanılır ve tırnaklar kaçış karakteriyle etkisizleştirilir; ancak bu da aşılabilir.
  - High seviyede kimlik ayrı bir açılır pencereden girilir.
  - Impossible seviyede PDO ile parametreli sorgu, `LIMIT 1` ve anti-CSRF token kullanılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- İstemciden gelen her istek sunucu tarafında denetlenmelidir
  - Hiçbir girdi doğrudan veritabanına gönderilmemelidir. Bu, oturumun "ilk dersi" olarak vurgulandı.
  - Veritabanı, gelen sorgunun meşru mu yoksa saldırı mı olduğunu ayırt edemez; savunma web sunucusu tarafında yapılmalıdır.
- Hata mesajı bilgi sızdırır
  - Sayfada web sunucusunun değil SQL'in hatasının görünmesi, girdinin denetlenmeden MySQL'e gittiğinin kanıtıdır. Saldırı stratejisi bu bulgu üzerine kurulur.
- Önce keşif, sonra saldırı
  - Hedef sistem (işletim sistemi, veritabanı türü ve sürümü) hakkında ne kadar çok bilgi toplanırsa saldırı o kadar etkili olur.
- UNION ile kolon sayısı eşit olmalı
  - Asıl sorgu iki kolon döndürdüğü için UNION'dan sonraki sorgu da iki kolon döndürmelidir; daha fazla bilgi `concat` ile tek kolonda birleştirilir.
- Şifreler hash'li saklansa da kırılabilir
  - Kısa şifrelerin hash'leri kaba kuvvet araçlarıyla çözülebilir; uzun şifrelerde gereken işlemci gücü ve zaman çok artar.
- Yazılım mimarisinin bir ayağı güvenliktir
  - Katmanlı mimariler (MVC, MVVM), gevşek bağlılık ve yüksek uyum yalnız verimlilik için değil, güvenli kod için de vardır.

## Kısa Tekrar Notları

- DVWA: PHP + MySQL ile yazılmış, eğitim amaçlı zafiyetli web uygulaması; seviyeler Low, Medium, High, Impossible.
- Low seviye kodda `$id` doğrudan `'$id'` biçiminde sorguya eklenir.
- Tek tırnak → SQL sözdizimi hatası → girdi denetlenmiyor.
- `#` (MySQL'de satır sonuna kadar yorum) → sorgunun kalan kısmı (kapanış tırnağı ve `;`) devre dışı.
- `1' or '0' = '0'#` → tablodaki bütün kullanıcılar listelenir.
- `UNION SELECT` → başka tablolardan veri çekmek için; kolon sayısı asıl sorguyla aynı olmalı.
- `information_schema` → veritabanlarının, tabloların ve kolonların bilgisini tutan sistem şeması.
- `concat(...)` → birden fazla kolonu tek kolonda birleştirerek kolon sınırını aşar.
- Impossible seviye: PDO, parametreli sorgu, `LIMIT 1`, token.

## Detaylı Açıklamalar

- **Low seviye kaynak kodu.** DVWA'nın "View Source" düğmesi her sayfanın PHP kodunu gösterir (ekrandan, 00:25:00). Low seviyede kod, istekte `Submit` olup olmadığına bakar, `$id = $_REQUEST['id'];` ile girdiyi alır ve `"SELECT first_name, last_name FROM users WHERE user_id = '$id';"` sorgusunu `mysqli_query` ile çalıştırır. Sonuç satırları `mysqli_fetch_assoc` ile alınıp ID, ad ve soyad olarak ekrana yazdırılır. Kod çalışır, ama `$id` hiç denetlenmediği için ciddi bir açık vardır: kullanıcının yazdığı tırnak, sorgudaki tırnakla birleşir ve sorgunun yapısı değişir.
- **Yorum satırı ile sorguyu düzeltmek.** `1'#` girildiğinde kullanıcının tırnağı kimlik değerini kapatır; `#` sonrası (koddaki kapanış tırnağı ve noktalı virgül) yorum olur. Sorgu hatasız çalışır. Bu tek başına veri sızdırmaz, ama artık sorguya istenen her şeyin eklenebileceğini gösterir.
- **Her zaman doğru koşul.** `1' or '0' = '0'#` girildiğinde `WHERE` koşulu her satır için doğru olur ve tablodaki beş kullanıcının tümü listelenir (ekrandan, 00:30:00). Ancak hâlâ aynı tablodayız; başka tablolara ulaşmak için UNION gerekir.
- **Keşif sorguları.** UNION ile ikinci bir `SELECT` eklenerek önce veritabanı sürümü sorgulandı; sonuçtan MySQL kullanıldığı ve sunucuda Ubuntu 18 olduğu anlaşıldı. <!-- BELİRSİZ: sürüm sorgusunun tam metni ekranda görünmedi; altyazıda yalnız "select database versiyonu" geçiyor. --> Sonra `1' and '0' = '0' union select null, table_name from information_schema.tables where table_schema='dvwa'#` ile `dvwa` veritabanındaki `guestbook` ve `users` tabloları bulundu (ekrandan, 00:35:00). İlk kolona `null` yazılır, çünkü o kolon kullanılmayacaktır. Ardından `information_schema` üzerinden `table_name = 'users'` koşuluyla `users` tablosunun kolonları listelendi.
- **Veri çekme.** Kolon adları bilindikten sonra UNION ile `users` tablosundan kullanıcı kimlikleri ve şifre alanları çekildi. Şifreler uzun karakter dizileri olarak göründü; bunlar şifrelerin kendisi değil hash değerleridir. Kısa şifreler kaba kuvvet ile kırılabilir.
- **Kolon sayısı ve concat.** Asıl sorgu iki kolon döndürdüğü için UNION sonrası sorgu da iki kolon döndürmek zorundadır; aksi halde sonuç alınamaz. Daha fazla alanı göstermek için `concat` ile birkaç kolon, aralarına ayraç konarak tek kolonda birleştirildi; ikinci kolon olarak şifre alanı verildi. <!-- BELİRSİZ: concat sorgusunun tam metni ve ayraç değeri ekranda görünmedi; altyazıda "0x0" ile başlayan bir ayraçtan söz ediliyor. -->
- **Savunma neden sunucu tarafında?** Veritabanı, kendisine gelen sorgunun geliştiricinin niyeti mi yoksa saldırı mı olduğunu bilemez. Bu yüzden girdinin denetimi web sunucusu tarafında yapılmalıdır. Serbest metin yerine açılır liste (Medium) bir miktar koruma sağlar ama yeterli değildir. Impossible seviyede kod PDO ile parametreli sorgu kurar, sonucu `LIMIT 1` ile tek satırla sınırlar ve bir anti-CSRF token kullanır (ekrandan, 00:50:00, güvenlik seviyesi "impossible").

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
