# Ders 10 Lab Çalışma Özeti: XSS ve CSRF Saldırıları (DVWA Uygulaması)

## Genel Konular

- Cross-Site Scripting (XSS)
  - Tamamen istemci (browser) tarafında etkisini gösteren bir saldırı türüdür. Saldırgan sayfaya JavaScript kodu çalıştırtır.
  - Slayttaki özet (ekrandan, 00:10:00): XSS ile saldırgan JavaScript kodu çalıştırabilir, kullanıcının oturum (session) ve çerez (cookie) bilgilerini çalabilir, kullanıcıyı başka bir sayfaya yönlendirip orada daha fazla saldırı yapabilir.
  - Üç türü vardır: Stored, Reflected ve DOM tabanlı XSS.
- Stored (kalıcı) XSS
  - Saldırganın bir form alanına (örneğin ziyaretçi defteri mesajı) gömdüğü script veritabanına kaydedilir.
  - Sayfa her açıldığında kayıt veritabanından okunur, HTML olarak render edilir ve script çalışır.
  - Sayfayı görüntüleyen bütün kullanıcıları etkiler; bu yüzden en tehlikeli türdür.
- Reflected (yansıyan) XSS
  - Girdi veritabanına gitmez; sunucu kullanıcının gönderdiğini aynen geri yazar (echo). Script aynı yanıtta "yansıyarak" çalışır.
  - Genelde URL parametreleri (GET) ve form alanları üzerinden yapılır.
- DOM tabanlı XSS
  - DOM (Document Object Model), HTML/XML belgesinin tarayıcıdaki ağaç biçimli nesne modelidir.
  - URL'deki bir parametre doğrudan DOM'a yazılıyorsa, URL'e gömülen script sayfa yüklenince çalışır. İstek sunucuya gitmeden tarayıcıda gerçekleşir.
- Cross-Site Request Forgery (CSRF)
  - Slayttaki tanım (ekrandan, 00:35:00): siteler arasında isteklerin kaynağına bakılmaksızın gönderilebilmesinden kaynaklanır; CSRF ile kullanıcı hesaplarına erişilebilir.
  - Kullanıcının oturumu açıkken, saldırganın hazırladığı bir isteği kullanıcının tarayıcısına gönderttirmektir. Tek başına değil, phishing veya XSS gibi kullanıcıyı tıklatan yöntemlerle birlikte kullanılır.
- DVWA güvenlik seviyeleri (ekrandan, 00:20:00)
  - Low: hiçbir güvenlik önlemi yoktur.
  - Medium: geliştiricinin güvenlik sağlamaya çalışıp başaramadığı kötü pratik örnekleridir.
  - High: daha zor ya da farklı kötü pratiklerin karışımıdır; CTF yarışmalarındaki gibi.
  - Impossible: bütün açıklara karşı güvenli olması beklenen sürümdür; güvenli kaynak kodla karşılaştırma için kullanılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- JavaScript çalıştırmak için `<script>` etiketi şart değildir
  - Bir HTML elemanının olay özniteliği (ör. bir resmin `onerror` olayı) da JavaScript çalıştırır. Bu yüzden yalnız `<script>` kelimesini silen ya da regex ile arayan filtreler aşılabilir.
  - Var olmayan bir kaynağa işaret eden resim elemanı yüklenemez, `onerror` tetiklenir ve verilen kod çalışır. Medium ve high seviyelerde "her zaman çalışan" çözüm budur.
- İstemci tarafındaki kısıtlar savunma değildir
  - Form alanındaki `maxlength` gibi HTML kısıtları tarayıcının denetçisinden (inspect) değiştirilebilir; kontrol tamamen kullanıcıdadır.
- Stored XSS en tehlikeli türdür
  - Veritabanına kaydedildiği için sayfayı açan herkesin tarayıcısında çalışır ve başka kullanıcıların oturum bilgisi açığa çıkabilir.
  - DOM ve Reflected XSS'in etkisi çoğunlukla saldırıyı yapanın kendi tarayıcısıyla sınırlıdır.
- Hassas işlemi GET ile yapmak yanlıştır
  - DVWA'nın şifre değiştirme formu parametreleri URL'de gönderir. Şifre alanının ekranda maskelenmesinin bu durumda bir anlamı yoktur ve URL kolayca CSRF bağlantısına dönüştürülür.
- CSRF'e karşı güncel savunma oturuma bağlı gizli token'dır
  - Token'ı korumak için XSS ve phishing'e karşı dikkatli olmak gerekir; token XSS ile çalınırsa high seviye de aşılır.

## Kısa Tekrar Notları

- XSS istemci tarafında çalışır; çerez ve session bilgisi çalınabilir.
- Stored: veritabanına kaydedilir, herkesi etkiler. Reflected: sunucu girdiyi geri yazar. DOM: tarayıcıda DOM üzerinden, URL ile.
- Low: filtre yok. Medium: `<script>` kelimesi `str_replace` ile silinir. High: regex ile aranır.
- `<script>` silme filtresi iç içe yazımla aşılabilir; her iki filtre de `onerror` olaylı resim elemanıyla aşılır.
- `alert(document.cookie)` sayfanın çerezlerini (PHPSESSID ve DVWA'nın `security` seviyesi çerezi) gösterir.
- CSRF Low: GET ile şifre değiştiren URL bir bağlantıya gizlenir ("YOU WON THE LOTTERY!").
- CSRF Medium: sunucu HTTP Referer başlığının kendi sunucusuyla eşleşip eşleşmediğine bakar; başka sayfadan gelen istekte Referer yoktur ve istek reddedilir.
- CSRF High: formda gizli (`hidden`) bir `user_token` alanı vardır; sunucu bunu oturumdaki token ile karşılaştırır ve her istekten sonra yeni token üretir.
- High seviye CSRF, token'ın XSS (örneğin stored XSS) ile çalınmasıyla aşılabilir; token forma eklenir ya da Burp Suite ile isteğe elle konur.

## Detaylı Açıklamalar

- **Stored XSS uygulaması:** DVWA'nın ziyaretçi defteri sayfasında ad ve mesaj alanları POST ile gönderilir, sunucuda işlenip veritabanına eklenir, ardından bütün kayıtlar okunup sayfadaki bir `div` içine yazılır. Low seviyede mesaj alanına `<script>alert(...)</script>` yazıldığında kayıt veritabanına girer ve sayfa her yenilendiğinde uyarı penceresi açılır. Medium seviyede mesaj alanı HTML'den kaçırılır (escape), ad alanında ise yalnız `<script>` etiketi silinir. Ad alanının karakter sınırı tarayıcı denetçisinden artırılıp iç içe yazılmış bir script girildiğinde filtre aşılır ve `alert(document.cookie)` ekrana PHPSESSID ile `security=medium` çerezini getirir (ekrandan, 00:25:00). Buradan DVWA'nın güvenlik seviyesini çerezde tuttuğu da görülür. High seviyede ad alanı regex ile taranır; bu kez var olmayan bir kaynağa işaret eden bir resim elemanının `onerror` olayına `alert(document.cookie)` verilerek kod çalıştırılır. <!-- BELİRSİZ: medium ve high için yazılan girdilerin tam metni karelerde görünmüyor; altyazıdan kuruldu. -->
- **Reflected XSS uygulaması:** Low seviyede PHP kodu girilen adı hiçbir kontrol yapmadan `echo` ile geri yazar, bu yüzden script doğrudan çalışır. Medium seviyenin kaynak kodu slaytta gösterildi (ekrandan, 00:30:00): `header("X-XSS-Protection: 0")` ile tarayıcının XSS korumasını kapatır, `str_replace('<script>', '', $_GET['name'])` ile yalnız küçük harfli `<script>` etiketini siler ve `<pre>Hello ${name}</pre>` biçiminde yazar. Aşma yöntemleri stored XSS ile aynıdır: iç içe script ya da `onerror` olaylı resim elemanı.
- **DOM XSS uygulaması:** DVWA'nın dil seçme sayfası seçilen dili URL'de `?default=English` parametresiyle taşır ve bu değer sayfa yüklenirken DOM'a yazılır (ekrandan, 00:55:00). `default=` değerinin yerine URL kodlanmış bir script yazıldığında DOM bunu yükler yüklemez çalıştırır. Anlatıma göre medium ve high seviyelerde de yöntem hemen hemen aynıdır.
  - Ders sonrası not: Anlatımda `%3e` hem küçüktür hem büyüktür işaretinin kodu gibi söylendi; doğrusu `<` için `%3C`, `>` için `%3E`'dir.
- **CSRF Low:** Saldırgan, "Bu bir tuzak !" başlıklı bir HTML sayfasına "YOU WON THE LOTTERY!" yazılı bir bağlantı koyar. Bağlantının hedefi `http://localhost/vulnerabilities/csrf/?password_new=123&password_conf=123&Change=Change` adresidir (ekrandan, 01:00:00). Oturumu açık kullanıcı bağlantıya tıkladığında şifresi saldırganın seçtiği değerle değişir. Bağlantı bir e-postaya, PDF'e ya da başka bir belgeye de gizlenebilir; sayfaya açılır açılmaz kendini kapatan küçük bir script eklenirse kullanıcı fark etmez bile.
- **CSRF Medium:** Sunucu isteğin `HTTP_REFERER` başlığına bakar ve sunucu adıyla eşleşiyorsa şifre değişikliğine izin verir. Burp Suite proxy'siyle yakalanan isteklerde DVWA sayfasından gelen istekte Referer başlığı bulunur; tuzak sayfasından gelen istekte ise yoktur (ekrandan, 00:45:00) ve sunucu "istek doğru görünmüyor" mesajıyla reddeder.
- **CSRF High:** Form yine GET ile gönderilir ama içinde `user_token` adlı gizli bir alan vardır (ekrandan, 00:50:00). Sunucu bu değeri oturumdaki token ile karşılaştırır, işlemden sonra yeni rastgele bir token üretir. Saldırgan bu değeri kurbanın tarayıcısından elde etmelidir: derste örnek olarak stored XSS ile kurbanın sayfasında `document.cookie`/token bilgisini açığa çıkarmak verildi. Token ele geçirilince saldırı low seviyedekiyle aynıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
