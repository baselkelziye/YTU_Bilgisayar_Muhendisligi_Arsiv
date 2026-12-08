# Ders 7 Çalışma Özeti: Web Uygulaması Saldırıları: Cookie Hırsızlığı, CSRF, SQL Enjeksiyonu ve XSS

## Genel Konular

- Önceki dersin tekrarı: Same Origin Policy (SOP), CORS ve cookie kapsamı
  - Tarayıcı bir kaynağı başka bir origin'den alıp gösterebilir, ama içeriğine erişilip erişilemeyeceğine SOP karar verir. Örneğin bir resim ekranda görünür, ama piksellerine doğrudan erişilemez.
  - Origin kavramı, işletim sistemi güvenliğindeki "her proses kendi kullanıcısıyla çalışır, başkasının belleğini okuyamaz" ilkesinin web karşılığıdır.
  - CORS'ta sunucu `Access-Control-Allow-Origin` ile içeriğini hangi origin'lerin okuyabileceğini bildirir. Tarayıcı, JavaScript olmadan yapılamayacak istekleri göndermeden önce HTTP `OPTIONS` ile bir pre-flight kontrolü yapar (ekrandan, 00:10:00).
  - Cookie'lerde SOP, domain ve path eşleşmesine dayanır. Domain boş bırakılırsa cookie yalnız onu gönderen host'a geri gider; path, gönderileceği alt yolları belirler.
- Cookie tabanlı saldırılar ve oturum ele geçirme (session hijacking)
  - Cookie saldırısı: bir alt alan adı (`dabo.stanford.edu`) üst alan adı (`stanford.edu`) için cookie ayarlayabildiğinden, kullanıcının tarayıcısına başka bir oturumun cookie'si (`session=def`) yerleşir. Kullanıcı `cs155.stanford.edu`'ya istek gönderirken hangi cookie'nin gideceği belirsizleşir ve kullanıcı başka biri olarak görünebilir (ekrandan, 00:15:00).
  - JavaScript `document.cookie` ile cookie'yi okuyup başka bir sunucuya gönderebilir. Siteye eklenen üçüncü taraf bir JavaScript (ör. analiz betiği) sayfanın origin yetkileriyle çalışır; bu yüzden kötü niyetliyse cookie'yi saldırganın sitesine aktarabilir. Buna cookie hırsızlığı (cookie theft) denir.
  - `HttpOnly` cookie: yalnız HTTP aktarımında kullanılır, `document.cookie` ile JavaScript'ten okunamaz.
  - Ağdaki saldırgan kullanıcıyı şifresiz `http://bank.com`'a yönlendirirse cookie açık metin olarak gider; `HttpOnly` bunu engellemez. `Secure` cookie yalnız HTTPS bağlantısında gönderilir (ekrandan, 00:20:00).
  - Cookie'nin ele geçirilip kötüye kullanılmasına session hijacking denir. Bu, dersin başındaki kontrol akışını ele geçirme (control hijacking) saldırılarının web karşılığıdır; ağ dinlemeyle de kötü niyetli JavaScript ile de olabilir.
- Cross-Site Request Forgery (CSRF)
  - Kullanıcı daha önce kimliğini doğrulamış ve cookie almıştır. Saldırgan, kullanıcının farkında olmadığı ve istemediği bir isteğin bu cookie ile birlikte web uygulamasına gitmesini sağlar. Uygulama isteği meşru kullanıcıdan gelmiş sayar.
  - Tehlike, istek bir yan etki (side effect) doğuruyorsa ortaya çıkar: para transferi, harcama, satın alma, yapılandırma değişikliği. Okuma işlemi sistemi değiştirmez; ekleme, silme, güncelleme değiştirir.
  - Slayttaki kural: cookie tabanlı kimlik doğrulama, yan etkisi olan istekler için tek başına yeterli değildir (ekrandan, 00:25:00).
- CSRF'ye karşı dört savunma (birlikte kullanılmalı)
  - Referer doğrulama (Referer Validation): `Referer` başlığı isteğin hangi sayfadan geldiğini söyler. `bank.com`'dan `bank.com`'a gelen istek kabul edilir, `attacker.com`'dan gelen reddedilir; başlık boşsa (adres çubuğuna yazılmış) karar verilemez (ekrandan, 00:30:00).
  - Gizli token doğrulama (Secret Token Validation): sunucu forma gizli (`type="hidden"`) bir `csrf_token` alanı koyar ve dönen istekte bu değeri denetler. Token statik olmamalı, oturuma özgü (session-specific) üretilmelidir (ekrandan, 00:35:00).
  - Özel HTTP başlığı (Custom HTTP Header): `XMLHttpRequest`'e standart dışı bir başlık (ör. `X-Requested-With`) ve değeri eklenir. Standart dışı başlık tarayıcıyı otomatik pre-flight kontrolüne zorlar; sunucu izin vermezse istek gitmez.
  - SameSite cookie: cookie'nin siteler arası (cross-site) isteklerde gönderilmesini sınırlar. Strict modda cookie hiçbir cross-site bağlamda, normal bir linke tıklanınca bile gönderilmez. Lax modda normal link ile gidişte gönderilir, CSRF'ye açık istek türlerinde (ör. POST) engellenir (ekrandan, 00:40:00).
- Kimlik doğrulanmış oturumun ötesi: ev yönlendiricisi örneği
  - Kötü niyetli bir JavaScript, tarayıcı ev ağının içinde olduğu için yerel yönlendiriciye varsayılan kullanıcı adı ve şifreyle giriş yapıp DNS ayarlarını değiştirebilir. Böylece kullanıcının bütün ad çözümlemesi saldırganın denetimine geçer.
  - Slayttaki sonuç: bir siteye giriş yapmak da yan etkisi olan bir istektir (ekrandan, 00:45:00).
- Komut enjeksiyonu (command injection)
  - Kullanıcı girdisi hiç denetlenmeden bir komut satırına eklenirse saldırgan `;` ile ikinci bir komut çalıştırabilir. Örnek: `head -n 100` komutuna dosya adı yerine `myfile.txt; rm -rf /home` verilir (ekrandan, 00:50:00).
  - Çözüm: girdinin denetlenmesi ve temizlenmesi (sanitization).
- SQL enjeksiyonu (SQL injection)
  - Hocanın gösterdiği 2003 ve 2017 güvenlik açığı listelerinde injection en üst sırada yer alır. <!-- BELİRSİZ: listelerin kaynağı söylenmedi, büyük olasılıkla OWASP Top 10. -->
  - Girişte kullanılan sorgu: `SELECT id FROM users WHERE uid = '$u' AND pwd = '$p'`. Sonuç kümesinde satır varsa giriş başarılı sayılır.
  - Tek tırnak sorgunun sözdizimini bozar. Kullanıcı adının ardından gelen `'` ve `--` (SQL açıklama satırı) şifre kontrolünü devre dışı bırakır. `' or 1=1 --` girdisiyle kullanıcı adı bile gerekmez (ekrandan, 00:55:00).
  - `'; DROP TABLE users --` ile giriş formundan tablo silinebilir. MS SQL Server'daki `xp_cmdshell` ile işletim sistemi komutu çalıştırılıp, sunucunun yüksek yetkisiyle yeni bir Windows kullanıcısı eklenebilir.
  - Çözüm: SQL sorgusunu kullanıcı girdisini birleştirerek elle kurmamak. Ya parametreli (prepared) SQL ya da arka planda parametreli SQL kullanan ORM kullanılır (ekrandan, 01:00:00).
- Cross-Site Scripting (XSS)
  - Komut ve SQL enjeksiyonunda enjekte edilen kod sunucuda, XSS'te ise tarayıcıda çalışır. Uygulama güvenilmeyen veriyi denetlemeden tarayıcıya geri gönderir.
  - Örnek: arama sonucu sayfası `q` parametresini olduğu gibi yazar; `q=<script>alert("hello")</script>` girilirse tarayıcı betiği çalıştırır. Betiğin yerine `document.cookie`'yi saldırgana gönderen kod konursa cookie çalınır.
  - İki tür: yansıtılan (reflected) XSS, betik kurbanın sitesinden gelen sayfanın parçası olarak kullanıcıya geri yansır; saklanan (stored) XSS, betik uygulamanın yönettiği bir kaynakta, ör. veritabanında saklanır (ekrandan, 01:05:00).
  - Örnekler: PayPal kullanıcılarını sahte sayfaya yönlendiren reflected XSS; forum yazılımlarında stored XSS; MySpace'te CSS içine gömülü JavaScript ile yayılan Samy solucanı; WordPress 5.1'deki stored XSS.
  - Filtreleme çok zordur: JavaScript'i çağırmanın ve içeriği kodlamanın çok yolu vardır (URI şeması, yüze yakın `on{event}` olay işleyicisi, CSS, karakter kodlaması) (ekrandan, 01:10:00).
- Content Security Policy (CSP) ve Subresource Integrity (SRI)
  - CSP, sayfanın kaynaklarının nereden yüklenebileceğini sunucu tarafından tanımlar. `default-src 'self'` ile kaynaklar yalnız sayfayı sunan sunucudan alınır; satır içi (inline) betik ve stiller çalışmaz.
  - SRI, dışarıdan yüklenen bir dosyanın beklenen özet (hash) değerini `integrity` alanında verir. Tarayıcı dosyanın özetini hesaplar ve eşleşmezse dosyayı kullanmaz (ekrandan, 01:15:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Cookie'ler kimlik doğrulama için tek başlarına yeterli değildir
  - Hoca bunu "çok çok önemli" ve "en kritik noktalardan biri" diye vurguladı. Web durumsuz (stateless) bir protokoldür; oturum sürekliliği cookie ile sağlanır. Cookie, domain ve path tutuyorsa her istekte, kullanıcı yeniden kimlik doğrulamasa bile gönderilir. Bu yüzden yan etkili işlemler cookie'nin yanında başka mekanizmalarla korunmalıdır.
- Savunmaları birlikte kullanmak (derinlemesine savunma)
  - Hoca "hattı müdafaa değil, sathı müdafaa" diyerek dört CSRF savunmasının birbirini tamamladığını, birini kullanıp rahat etmenin yeterli olmadığını söyledi.
- Gizli token statik olmamalı
  - Statik token'ı saldırgan sayfayı kendisi ayrıca (out of band) yükleyerek öğrenir ve sonraki saldırılarda kullanır. Hoca bunu yığın kanaryasının (stack canary) her proses başlangıcında yeniden üretilmesi gereğine benzetti.
- Yan etki yalnız para işlemi değildir
  - Yapılandırma değişikliği ve hatta bir siteye giriş yapmak da yan etkidir. Ev yönlendiricisi örneği bunu göstermek için verildi.
- SQL enjeksiyonunun tek kuralı: kullanıcı girdisine güvenme
  - Web uygulamasında SQL sorgusu parça parça birleştirilerek kurulmaz. Parametreli SQL ya da ORM kullanılır; başka türlü SQL enjeksiyonuyla baş etmenin yolu yoktur.
- Filtreleme yapan araçlara körü körüne güvenmemek
  - XSS filtrelemesi yaptığını söyleyen web çatıları ve yayın platformları (ör. WordPress) da açık verebilir. Hoca, bilgisayar mühendisi olarak bu platformların uç durumlarını test etmenin, gerekirse kaynak kodlarını incelemenin gerektiğini söyledi.

## Kısa Tekrar Notları

- SOP: içerik okunmasını origin'e göre sınırlar; cookie'de domain ve path eşleşmesine dayanır.
- Cookie hırsızlığı: `document.cookie` ile okunup saldırgana gönderilir. Önlem: `HttpOnly`.
- Ağ saldırganı ve şifresiz HTTP: önlem `Secure` cookie.
- Session hijacking: cookie'nin ele geçirilip kötüye kullanılması.
- CSRF: kullanıcının cookie'siyle, onun haberi olmadan yan etkili istek gönderilmesi.
- CSRF savunmaları: Referer doğrulama, oturuma özgü gizli token, özel HTTP başlığı (pre-flight'ı zorlar), SameSite cookie (Strict ve Lax).
- Referer boşsa karar verilemez; bu durum gizli token ile çözülür.
- Bir siteye giriş yapmak da yan etkidir (yönlendirici DNS örneği).
- Komut enjeksiyonu: `;` ile ikinci komut. Önlem: girdi temizleme (sanitization).
- SQL enjeksiyonu: `'` ile tırnağı kapat, `--` ile kalanını açıklamaya çevir; `' or 1=1 --` her koşulu doğru yapar.
- SQL enjeksiyonu çözümü: parametreli SQL ya da ORM. Parametreli sorgu ayrıca daha hızlıdır.
- XSS: enjekte edilen kod tarayıcıda çalışır. Türleri: reflected ve stored.
- XSS filtrelemesi çok zordur; CSP ile kaynaklar ve inline betikler kısıtlanır.
- SRI: dış betiğin özet değeri `integrity` ile doğrulanır.

## Detaylı Açıklamalar

- Cookie saldırısı ve hırsızlığı
  - Slayttaki senaryoda kullanıcı `cs155.stanford.edu`'ya `POST /login` ile giriş yapar ve `session=abc` cookie'sini alır. Sonra `dabo.stanford.edu`'ya bir `GET /memes` isteği gönderir; bu sunucu `session=def; Domain=stanford.edu` cookie'si döndürür. Alt alan adı üst alan adı için cookie ayarlayabildiğinden bu cookie de `cs155.stanford.edu`'ya giden isteklere uyar. Kullanıcı `POST /submit` gönderirken tarayıcıda iki cookie vardır ve kullanıcı kendisi yerine başka bir oturumun sahibi olarak görünebilir (ekrandan, 00:15:00).
  - DOM'da SOP path bilgisini dikkate almaz. Bu yüzden bir iframe oluşturup başka bir path'teki sayfayı açan betik, o iframe üzerinden cookie'yi okuyabilir.
  - Bir bankanın sitesine eklenen üçüncü taraf betik, pencerenin (window) origin'iyle, yani banka yetkisiyle çalışır. Kötü niyetli bir betik `document.cookie` değerini bir resim isteğinin (image source) adresine ekleyerek saldırganın sunucusuna gönderebilir.
  - `HttpOnly` bu okumayı engeller, ama ağdaki saldırgan kullanıcıyı `http://bank.com`'a gitmeye zorlarsa cookie şifresiz istekte açığa çıkar. Saldırgan sertifikaya sahip olmadığı için bunu HTTPS'te yapamaz. `Secure` bayrağı cookie'nin yalnız HTTPS'te gönderilmesini sağlar.
- Ders sonrası not: Hoca `Secure` cookie'yi anlatırken bir yerde "HTTPS bağlantısı varsa sen bu cookie'yi gönderme" dedi. Doğrusu, HTTPS bağlantısı yoksa gönderilmez; hoca da hemen önce aynı anlamı "sadece HTTPS bağlantısı varsa gönderilecek" diye söylemişti.
- CSRF ve yan etki
  - Slaytta `attacker.com`'daki betik `$.ajax` ile `api.bank.com/account` adresine `GET`, `$.post` ile `POST /transfer` isteği gönderir; tarayıcı cookie'leri iki isteğe de ekler (ekrandan, 00:25:00). SOP yanıtın okunmasını engelleyebilir, ama transfer isteği sunucuda zaten işlenmiş olur.
  - Cookie günlerce geçerli kalabilir. Kullanıcı on gün sonra siteye dönse de kullanıcı adı ve şifre sorulmadan kaldığı yerden devam eder; bu arada cookie'yi gönderen kişi kullanıcı olmayabilir.
- CSRF savunmalarının ayrıntısı
  - Referer: Google arama sonucundan bir siteye gidilirse istek başlığında `Referer` olarak Google görünür. Adres çubuğuna doğrudan yazılırsa `Referer` boş gelir. Boş `Referer` hem meşru hem saldırı olabileceği için yalnız Referer'e bakarak karar verilemez.
  - Gizli token: Slayttaki form şöyledir (ekrandan, 00:35:00):

    ```html
    <form action="https://bank.com/transfer" method="post">
      <input type="hidden" name="csrf_token" value="434ec7e838ec3167ef5">
      <input type="text" name="to">
      <button type="submit">Transfer!</button>
    </form>
    ```

    Slayttaki soru "kullanıcının erişebildiği ama saldırganın erişemediği bir token nasıl üretilir?" sorusudur. Formda statik token kullanmak yanlıştır, çünkü saldırgan transfer sayfasını kendisi ayrıca yükleyip token'ın adını ve değerini öğrenir. Doğrusu oturuma özgü token'ı sayfanın parçası olarak göndermektir; saldırgan bu sayfanın içeriğini SOP yüzünden okuyamaz. Token kriptografik olarak üretilmiş uzun bir değer olduğu için tahmin edilmesi de hesaplama açısından zordur.
  - Özel başlık: Basit `GET` ve `POST` isteklerinde pre-flight yapılmaz. Saldırgan saldırıyı tarayıcıda JavaScript'le, yani `XMLHttpRequest` ile yapacaktır. Uygulama kendi isteklerine standart dışı bir başlık ve dinamik bir değer eklerse bu başlık tarayıcıyı pre-flight kontrolüne zorlar; sunucu `Access-Control-Allow-Origin` ile izin verip vermemeye karar verir.
  - SameSite: Strict modda e-postadaki bir GitHub proje linkine tıklayan, oturumu açık kullanıcının cookie'si GitHub'a gönderilmez ve kullanıcı yeniden kimlik doğrulamak zorunda kalır. Lax modda link ile gidildiğinde cookie gönderilir, ama betikle yapılan isteklerde gönderilmez. Böylece tarayıcıya yüklenen kötü niyetli bir JavaScript kullanıcının oturumuyla işlem yapamaz.
- Yönlendirici örneği
  - Ev yönlendiricilerinin web arayüzü yalnız ev ağından erişilebildiği için kullanıcılar üreticinin varsayılan kullanıcı adı ve şifresini çoğu zaman değiştirmez. Ama tarayıcı ev ağının içindedir. Dışarıdan yüklenen bir betik, `XMLHttpRequest` ile yerel yönlendiriciye varsayılan bilgilerle giriş yapıp DNS sunucusu adresini değiştirebilir. Bundan sonra kullanıcının yazdığı adlar saldırganın istediği adreslere, ör. kopyalanmış sahte sayfalara çözümlenir. Burada cookie yoktur; saldırı kimlik doğrulanmış bir oturumu kötüye kullanmaz.
- Komut enjeksiyonu kodu (ekrandan, 00:50:00)

  ```c
  int main(int argc, char **argv) {
      char *cmd = malloc(strlen(argv[1]) + 100);
      strcpy(cmd, "head -n 100 ");
      strcat(cmd, argv[1]);
      system(cmd);
  }
  ```

  - `argv[0]` programın adı, `argv[1]` ilk parametredir. Program `head -n 100` ile verilen dosyanın ilk 100 satırını yazar. Girdi `"myfile.txt; rm -rf /home"` olursa `system("head -n 100 myfile.txt; rm -rf /home")` çağrılır; kabukta `;` komutları ayırdığı için önce `head`, sonra `rm -rf /home` çalışır.
  - Slaytta program adı `./head10` diye yazılmıştır; hoca bunun `head100` olması gerektiğini, bir sıfırın unutulduğunu söyledi.
  - Bu kod ajan tarafından gerekli başlık dosyaları (`stdio.h`, `stdlib.h`, `string.h`) eklenerek `gcc -Wall` ile derlendi. `"myfile.txt; echo ENJEKTE_EDILDI"` girdisiyle çalıştırıldığında dosyanın satırlarından sonra ikinci komutun da çalıştığı görüldü.
- SQL enjeksiyonu ayrıntısı
  - Slayttaki kod (ekrandan, 00:55:00):

    ```php
    $u = $_POST['login'];    // 'or 1=1 --
    $pp = $_POST['password']; // 123

    $sql = "SELECT id FROM users WHERE uid = '$u' AND pwd = '$p'";
    //      "SELECT id FROM users WHERE uid = ''or 1=1 -- AND pwd..."
    $rs = $db->executeQuery($sql);
    //      (No Error)
    if $rs.count > 0 {
        // Success!
    }
    ```

    Slaytta şifre değişkeni bir satırda `$pp`, sorguda `$p` diye yazılmıştır; anlatımda ikisi aynı değişkendir.
  - Kullanıcı adının ardından `'--` yazılırsa sorgu `WHERE uid = '<kullanıcı adı>'` olur; `AND pwd` kısmı açıklamaya dönüşür. Şifre alanına sözdizimini bozmayan herhangi bir şey yazmak yeter. `' or 1=1 --` ile koşul her satır için doğrudur ve kullanıcı adı da gerekmez.
  - SQL'de art arda iki tire açıklama başlatır; başka dillerde bu iş `#`, `//` ya da `;` ile yapılır.
  - Parametreli SQL'de sorgu ve argümanlar sunucuya ayrı gönderilir (ekrandan, 01:00:00):

    ```python
    sql = "INSERT INTO users(name, email) VALUES(?,?)"
    cursor.execute(sql, ['Ad Soyad', 'ad@ornek.edu'])

    sql = "SELECT * FROM users WHERE email = ?"
    cursor.execute(sql, ['ad@ornek.edu'])
    ```

    (Slayttaki örnek ad ve e-posta değerleri burada genel değerlerle değiştirildi.) Birinci fayda: güvenilmeyen veriyi kaçışlamak (escape) gerekmez, sunucu bunu arka planda yapar. İkinci fayda: sunucu sorgu planını önbelleğe aldığı için parametreli sorgular daha hızlıdır.
- XSS ayrıntısı
  - Reflected XSS'te girdi sunucuya gelir ve denetlenmeden sayfaya yansıtılır. Stored XSS'te betik veritabanına yazılır ve sayfa dinamik oluşturulurken o alana konduğu için sayfayı açan herkese gider.
  - Samy solucanı MySpace'te yaklaşık 20 saatte 1 milyon kullanıcıya yayıldı; her profile "but most of all, Samy is my hero" yazısını ekledi ve saldırgana arkadaşlık isteği gönderdi. MySpace `script`, `body`, `onclick`, `href` gibi pek çok şeyi filtrelediği hâlde CSS içindeki alanları filtrelemeyi unutmuştu.
  - Slayttaki kodlanmış girdi (ekrandan, 01:10:00) Google'ın XSS filtresini atlatmıştır:

    ```text
    <IMG SRC=&#0000106&#0000097&#0000118&#0000097&#0000115&#0000099&#0000114
    &#0000105&#0000112&#0000116&#0000058&#0000097&#0000108&#0000101&#0000114
    &#0000116&#0000040&#0000039&#0000088&#0000083&#0000083&#0000039&#0000041>
    ```

    Ajan bunu python ile çözdü: sonuç `javascript:alert('XSS')` olur.
  - Ders sonrası not: Hoca bu gösterimi "oktal form" diye anlattı. Doğrusu, bunlar ondalık (decimal) HTML karakter referanslarıdır; ör. `&#0000106` ondalık 106, yani `j` karakteridir.
  - SRI örneği (ekrandan, 01:15:00):

    ```html
    <script
      src="https://code.jquery.com/jquery-3.4.0.min.js"
      integrity="sha256-BJeo0qm959uMBGb65z40ejJYGSgR1fNKwOg="
    />
    ```

    Tarayıcı indirdiği dosyanın güvenli özetini hesaplar ve `integrity` değeriyle karşılaştırır. Kriptografik özet tek bir bit değişse bile değiştiği için dosya değiştirilmişse fark edilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
