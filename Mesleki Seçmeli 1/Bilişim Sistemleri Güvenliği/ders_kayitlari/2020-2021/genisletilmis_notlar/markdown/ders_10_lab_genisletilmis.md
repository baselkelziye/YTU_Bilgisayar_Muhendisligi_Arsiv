# Ders 10 Lab Genişletilmiş Notu: XSS ve CSRF Saldırıları (DVWA Uygulaması)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Uygulama Ortamı ve DVWA Güvenlik Seviyeleri
- 2. Cross-Site Scripting (XSS) Nedir?
- 3. XSS Türleri: Stored, Reflected, DOM
- 4. Stored XSS Uygulaması
- 5. Reflected XSS Uygulaması
- 6. DOM Tabanlı XSS
- 7. Cross-Site Request Forgery (CSRF)
- 8. CSRF Low: GET ile Şifre Değiştirme ve Tuzak Bağlantı
- 9. CSRF Medium: Referer Kontrolü
- 10. CSRF High: Gizli Token ve XSS ile Aşılması
- 11. DOM XSS'in Tekrarı ve Genel Değerlendirme
- Örnek Sorular
- Dersin Toparlaması

## 1. Uygulama Ortamı ve DVWA Güvenlik Seviyeleri

Bu uygulama oturumunda Cross-Site Scripting (XSS) ve Cross-Site Request Forgery (CSRF) saldırıları anlatıldı ve önceki uygulamalarda kullanılan aynı platform, DVWA (Damn Vulnerable Web Application), üzerinde gösterildi. DVWA bir sanal makinede `localhost` üzerinde çalışıyordu; sanal makine olduğu için sayfalar zaman zaman yavaş yüklendi. Anlatım bir slayt sunumuyla birlikte ilerledi ve isteklerin incelenmesi için önceki uygulamada tanıtılan Burp Suite proxy aracı yeniden kullanıldı.

DVWA'nın "DVWA Security" sayfasında her açık için dört güvenlik seviyesi tanımlıdır (ekrandan, 00:20:00):

- **Low:** Tamamen savunmasızdır, hiçbir güvenlik önlemi yoktur. Kötü kodlama pratiklerinin nasıl açık doğurduğunu göstermek ve temel saldırı tekniklerini öğretmek içindir.
- **Medium:** Geliştiricinin uygulamayı korumaya çalışıp başaramadığı kötü güvenlik pratiklerini örnekler.
- **High:** Medium'un uzantısıdır; daha zor ya da farklı kötü pratiklerin karışımıdır. CTF (Capture The Flag) yarışmalarındaki gibi, açık aynı ölçüde istismar edilemeyebilir.
- **Impossible:** Bütün açıklara karşı güvenli olması beklenen seviyedir; savunmasız kodu güvenli kaynak kodla karşılaştırmak için kullanılır.

Uygulamada seviyenin her denemeden önce doğru ayarlandığından emin olmak gerekir. Derste bir ara seviye high'a geçirilmeden deneme yapıldı ve sonuç beklenenden farklı çıktı; bu da seviyenin kontrol edilmesinin önemini gösterdi. Seviye değişikliğinin nerede saklandığı da aşağıda stored XSS ile ortaya çıktı: DVWA seviyeyi bir çerezde (`security`) tutar.

## 2. Cross-Site Scripting (XSS) Nedir?

XSS tamamen istemci (client) tarafında etkisini gösteren bir saldırı türüdür. Saldırgan, kurbanın tarayıcısında kendi JavaScript kodunu çalıştırtmayı başarır. Böylece istemci tarafında tutulan pek çok bilgiye erişebilir: kullanıcının oturum bilgileri ve çerezleri. Bunlar genelde token'lardan, bazen kullanıcı adı ve şifre gibi bilgilerden oluşur, yani önemli bilgilerdir. XSS ayrıca kullanıcıyı kandırıp farklı sayfalara yönlendirmeye ve orada başka saldırılar yapmaya da imkân verir.

Slayttaki özet şöyledir (ekrandan, 00:10:00). XSS ile saldırgan:

- JavaScript kodu çalıştırabilir.
- Kullanıcının oturum (session) ve çerez (cookie) bilgilerini çalabilir.
- Kullanıcıyı başka bir sayfaya yönlendirip, yönlendirdiği sayfada daha fazla saldırı gerçekleştirebilir.

## 3. XSS Türleri: Stored, Reflected, DOM

XSS'in türleri yapılış biçimine göre ayrılır.

**Stored (kalıcı) XSS:** Adından da anlaşılacağı gibi, saldırı için hazırlanan script veritabanına gönderilir. Bunun için saldırgan, saldırdığı sistemin istemci tarafında normal bir kullanıcı gibi bir girdi girer (örneğin bir forum mesajı). Bu girdi MySQL ya da başka bir veritabanında saklanır. Daha sonra bu içerik, sitenin bütün kullanıcılarının görebildiği bir sayfada görüntülendiğinde veritabanından gelen mesaj HTML olarak render edilir. Tarayıcı render ederken mesajın içine gömülmüş script de çalışır. Script, istemci tarafındaki değişkenlere ve verilere erişip onları açığa çıkarır (expose eder). Kısacası stored XSS, XSS'in veritabanına kaydedilen biçimidir.

**Reflected (yansıyan) XSS:** Girdi veritabanına ya da kalıcı bir yere gitmez. Saldırı da etkisi de istemci tarafındadır. Gönderilen değer sunucu tarafından aynı sayfada geri yazılır, yani "yansır", ve script tekrar çalışır. Bu saldırı genelde URL'ler ve form alanları üzerinden yapılır: GET istekleri URL üzerinden gider, form alanları da zaten istemci tarafındadır.

**DOM tabanlı XSS:** DOM (Document Object Model), HTML dosyalarının nesne modelidir. XML ve HTML ağaç biçiminde, yapılandırılmış veri tutan dosyalardır. HTML elemanları, öznitelikleri ve özniteliklerin alabileceği değer tipleri bu ağaç modeli üzerinde tanımlanır ve tarayıcı bu modeli okuyup işler. Tarayıcının okuduğu DOM nesnelerinin içine de script gömülebildiği için XSS DOM üzerinden de yapılabilir.

## 4. Stored XSS Uygulaması

### 4.1 Low seviye

DVWA'nın "Vulnerability: Stored Cross Site Scripting (XSS)" sayfasında bir forum ya da ziyaretçi defteri gibi davranan bir form vardır: bir ad alanı (Name) ve bir mesaj alanı. Önce normal bir ad ve mesaj gönderildi. Mesaj POST isteğiyle sunucuya gider, gerekli ayrıştırma yapılır, veritabanına eklenir (insert), ardından bütün kayıtlar seçilip (select) sayfaya yerleştirilir. Sayfa yenilendiğinde aynı mesajlar yeniden görünür, çünkü veritabanında saklanırlar.

Tarayıcının denetçisi (inspect) ile bakıldığında mesajların `guestbook_comments` sınıflı bir `div` içinde, ad ve mesaj arasına satır sonu (`<br>`) konarak yazıldığı görüldü. Mesaj bir script olarak yazılırsa tarayıcı onu da çalıştıracaktır; low seviyede buna karşı hiçbir kontrol yoktur.

Mesaj alanına şu biçimde bir girdi yazıldı:

```html
<script>alert("...")</script>
```

`alert`, tarayıcının tanıdığı bir JavaScript fonksiyonudur. Mesaj alanında bir karakter sınırı olduğu için uzun bir metin yazılamadı. "Sign Guestbook" ile gönderildiğinde mesaj veritabanına yerleşti, sayfa yenilendi ve yenilenirken script çalışıp uyarı penceresini açtı. Sayfa her yenilendiğinde, yeni mesaj girilmese bile, uyarı tekrar çıkar. Üstelik bu yalnız saldırganı değil, bu sayfayı görüntüleyen herkesi etkiler. Stored türünün en büyük özelliği budur: veritabanında saklandığı için diğer kullanıcıları da etkiler. Denemeler birbirine karışmasın diye her seviyeden önce "Setup / Reset DB" ile veritabanı sıfırlandı.

### 4.2 Medium seviye

Kaynak koda bakıldığında, butona basıldığında gelen mesaj ve ad alanları işlenirken `<script>` etiketinin `str_replace` ile silindiği görüldü. Gerçekten de script etiketli bir mesaj gönderildiğinde etiketler otomatik olarak kaldırıldı. Koda daha dikkatli bakılınca mesaj alanının ayrıca işlendiği, ad alanında ise yalnız `<script>` kelimesinin silindiği anlaşıldı; saldırı bu yüzden ad alanı üzerinden yapıldı.

Script etiketini silmek tek başına koruma sağlamaz. Etiket iç içe yazılırsa (nested script), filtre içteki `<script>` kelimesini sildiğinde geriye geçerli bir `<script>` etiketi kalır. Tarayıcı bu etiketi görünce içindeki `alert` kısmından itibaren kodu çalıştırır ve sunucu tarafındaki kontrol atlatılmış olur. <!-- BELİRSİZ: Ad alanına yazılan girdinin tam metni karelerde görünmüyor; altyazıdaki anlatım ("ilk dört karakterin önemi yok") iç içe yazımı tarif ediyor ama birebir metin çıkarılamadı. -->

> **Ek bilgi (derste anlatılmadı):** `str_replace` yalnız tam olarak eşleşen küçük harfli `<script>` dizgesini siler. Bu yüzden `<scr<script>ipt>` gibi iç içe bir yazım filtreden geçince `<script>` haline gelir; `<SCRIPT>` gibi farklı büyük-küçük harf yazımı da bu filtreyi atlatır.

Ad alanının bir karakter sınırı vardı. Bu sınır tarayıcıdan, HTML elemanının özniteliği değiştirilerek kolayca artırıldı (örneğin 100'e çıkarıldı). İstemci tarafındaki her şeyin kontrolü kullanıcıdadır; HTML tarafında konan basit bir kısıtlama saldırganı hiçbir şekilde engellemez.

Ad alanına yazılan script `alert(document.cookie)` çalıştırdı ve ekranda sayfanın çerezleri görüntülendi (ekrandan, 00:25:00): `PHPSESSID=...; security=medium`. `PHPSESSID`, giriş yapıldığında oluşan PHP oturum kimliğidir. `security` çerezinden de DVWA'da seçilen güvenlik seviyesinin çerezde saklandığı anlaşıldı.

### 4.3 High seviye

High seviyede mesaj alanı yine HTML'den kaçırılır (escape). Ad alanında bu kez basit bir silme değil, regex ile bir değiştirme yapılır. Ancak bu da engel olmaz, çünkü JavaScript yalnız `<script>` etiketiyle çalıştırılmaz. HTML elemanlarının olayları (event) da JavaScript çalıştırır.

> **Ek bilgi (derste anlatılmadı):** DVWA'nın high seviyesindeki stored ve reflected XSS kodu büyük olasılıkla `/<(.*)s(.*)c(.*)r(.*)i(.*)p(.*)t/i` benzeri bir düzenli ifadeyle "script" harflerini arar. Bu ifade `script` kelimesini içermeyen bir yükü yakalamaz.

Saldırı yine ad alanından yapıldı ve önce alanın sınırı tarayıcıdan büyütüldü (100, hatta 1000 karakter). Ad alanına bir resim (`img`) elemanı yazıldı. Resmin kaynağının (`src`) önemi yoktur; amaç ekranda resim göstermek değil, bir eleman oluşturmaktır. Hatta resmin bulunamaması istenir, çünkü resim yüklenemezse `onerror` olayı tetiklenir. `onerror` bir JavaScript olayıdır, yani aslında bir fonksiyondur; resim bulunamadığında içine yazılan kod çalışır. Buraya `alert(document.cookie)` yazıldı. Girdinin genel biçimi şöyledir (ara adım eklendi, birebir metin ekranda görünmüyor):

```html
<img src="var-olmayan-kaynak" onerror="alert(document.cookie)">
```

İlk denemede seviye aslında high'a geçirilmemişti; seviye değiştirilip veritabanı sıfırlandıktan sonra tekrar denendi. Tarayıcı resmi koymaya çalıştı, bulamadı, `onerror` olayına düştü ve JavaScript fonksiyonu çalışarak çerezleri ekrana yazdırdı; bu kez `security=high` görüldü. Bu yöntemle başka kullanıcıların oturum kimlikleri de sayfada açığa çıkarılabilir; stored türünün tehlikesi buradadır.

> **Hocanın vurgusu:** Script çalıştırmak için illa `<script>` etiketine ihtiyaç yoktur. Medium ve high seviyelerde her zaman çalışan çözüm, bir eleman oluşturup yüklenemediğinde tetiklenen hata olayına bir JavaScript fonksiyonu vermektir.

## 5. Reflected XSS Uygulaması

Reflected XSS'in saldırı biçimleri stored ile aynı olduğu için yalnız low seviye ayrıntılı gösterildi.

**Low:** Kaynak koda bakıldığında PHP'nin girilen değeri yalnızca `echo` ile ekrana geri yazdığı görüldü. Hiçbir kontrol olmadığı için forma bir script yazıldığında doğrudan çalıştı. Burada veritabanına hiçbir kayıt yapılmaz. (İlk denemede seviye hâlâ high'da kaldığı için script çalışmadı; seviye düzeltilince çalıştı.)

**Medium:** Slaytta gösterilen kaynak kod şöyledir (ekrandan, 00:30:00), `vulnerabilities/xss_r/source/medium.php`:

```php
<?php

header ("X-XSS-Protection: 0");

// Is there any input?
if( array_key_exists( "name", $_GET ) && $_GET[ 'name' ] != NULL ) {
    // Get input
    $name = str_replace( '<script>', '', $_GET[ 'name' ] );

    // Feedback for end user
    echo "<pre>Hello ${name}</pre>";
}

?>
```

Kod, stored'daki gibi `<script>` etiketini siler. Bunun üstesinden gelmenin iki yolu vardır: script etiketinin içine bir script daha yazarak (iç içe script) ya da hiç uğraşmadan yanlış, var olmayan bir kaynağa işaret eden bir resim elemanı oluşturup `onerror` fonksiyonu yazarak.

**High:** Buradaki kontrol de stored'dakiyle aynıdır ve aşma yolu da aynıdır: resim elemanına `onerror` vermek.

Stored ile reflected arasındaki en büyük fark şudur: stored saldırılar veritabanına kaydedilir; reflected saldırılar ise genelde "echo" yapan sunucularda, kullanıcının yazdığının ona geri gönderilmesiyle çalışır. Stored'da kendi hesabınızla veritabanına kaydettiğiniz şeyi başkaları da gördüğü için, saldırının sonucu başka kullanıcıların tarayıcısında da ortaya çıkar ve onların bilgileri açığa çıkabilir.

## 6. DOM Tabanlı XSS

Sayfalar yüklenirken DOM elemanları çalışır ve tarayıcı DOM elemanlarıyla yönetilir; sayfanın yüklenmesi ya da kapanması gibi olaylar DOM üzerinden kontrol edilir. Benzer şekilde URL'ler kullanılarak, URL üzerinden DOM elemanları çalıştırılıp script çalıştırılabilir.

DVWA'nın DOM XSS sayfasında bir dil seçme kutusu vardır ve seçilen dil URL'de `?default=English` biçiminde taşınır (ekrandan, 00:55:00). Slayttaki URL aynen tarayıcıya yazıldığında saldırının low ve medium seviyelerde çalıştığı görülür. Ayrıntılı gösterim dersin sonuna bırakıldı (bkz. Bölüm 11).

DOM XSS çok sık yapılan bir saldırı değildir, çünkü DOM tamamen kullanıcının kendi tarafında çalışır ve büyük bir fayda sağlamaz. Yine de DOM üzerinden tarayıcıya beklenmedik davranışlar yaptırılabileceğini göstermek için anlatıldı.

## 7. Cross-Site Request Forgery (CSRF)

CSRF tek başına çalışan bir saldırı türü değildir; genelde XSS ya da phishing ile birlikte kullanılır. Adından da anlaşılacağı gibi Cross-Site Request Forgery, yani siteler arası istek sahteciliğidir: bir site üzerinden başka bir sitenin çerezlerini ya da kimlik bilgilerini kullanarak o site adına istek yaptırmaktır. XSS gibi istemci tarafında çalışır.

Slayttaki tanım şöyledir (ekrandan, 00:35:00):

- CSRF, isminden de anlaşılacağı gibi, siteler arasında isteklerin kaynağına bakılmaksızın gönderilebilmesinden kaynaklanır.
- CSRF ile kullanıcı hesaplarına erişilebilir.

## 8. CSRF Low: GET ile Şifre Değiştirme ve Tuzak Bağlantı

### 8.1 Şifre değiştirme formu

DVWA'nın CSRF sayfasında o anda giriş yapmış admin kullanıcısının şifresini değiştiren bir form vardır: yeni şifre ve yeni şifrenin onayı. Önce iki alana farklı değerler girildi ve "Change" denildi; şifreler eşleşmediği için "Passwords did not match" benzeri bir mesaj alındı. Sonra iki alana aynı değer (`123`) girildi ve şifre değişti.

Adres çubuğuna bakıldığında gönderilen değerlerin açıkça URL'de göründüğü fark edildi: `password_new=123&password_conf=123&Change=Change`. Değerlerin URL üzerinden gitmesi isteğin GET ile yapıldığını gösterir. Bu durumda şifre alanının ekranda maskelenmesinin hiçbir anlamı kalmaz; bu oldukça yanlış bir yaklaşımdır ama saldırı için işe yarar. Sunucudaki script çok basittir: şifreleri değişkenlere alır, eşleşiyorlarsa veritabanını günceller ve "şifre değişti" der, eşleşmiyorsa "şifreler eşleşmedi" mesajı verir.

### 8.2 Saldırı fikri

İstek URL üzerinden gittiği için, URL'deki değerler örneğin `12345` yapılıp sayfa bu adresle açıldığında, forma hiçbir şey girmeden şifre değişir. Başka bir kişi, kendi seçtiği şifreyi içeren bu URL'i kurbana çalıştırtabilirse kurbanın şifresi değişir. Kurban yanlışlıkla bir yere tıklar ve tıkladığı şey girdiği sitelerden birinde şifresini değiştirir.

Bunun için saldırganın kurbanı kandırması, tıklatması gerekir. Bunun birçok yolu vardır: örneğin "piyango kazandınız" diyen bir e-posta gelir, bağlantıya tıklanır ve bir sosyal medya hesabının şifresi çalınmış ya da değiştirilmiş olur. Büyük sosyal medya siteleri artık bu kadar basit saldırılara açık değildir, ama eskiden bu saldırılar yapıldı; bu tür saldırılar zaten böyle ortaya çıktı. Kullanıcıyı oltaya getirmek ya da spam reklamlarla bir şeye tıklatmak bu saldırının parçasıdır. Görüldüğü gibi CSRF, kurbana tıklatmak için başka saldırılara ihtiyaç duyar.

### 8.3 Tuzak sayfa

Önceden hazırlanmış çok basit bir HTML dosyası açıldı (ekrandan, 00:40:00 ve 01:00:00). Sayfanın başlığı "Bu bir tuzak !", gövdesinde ise tek bir bağlantı vardır:

```html
<html>
  <head>
    <title>Bu bir tuzak !</title>
  </head>
  <body>
    <a href="http://localhost/vulnerabilities/csrf/?password_new=123&password_conf=123&Change=Change">YOU WON THE LOTTERY!</a>
  </body>
</html>
```

Bağlantı üzerinde "YOU WON THE LOTTERY!" yazar, ama denetçide bakıldığında aslında bilinen bir sitenin şifre değiştirme adresine, GET ile giden şifre parametreleriyle gittiği görülür. Bu bağlantı bir PDF'in ya da herhangi bir belgenin içine de saklanabilirdi. Bağlantıya tıklandığında tarayıcı şifre değiştirme sayfasına yönlendi ve şifre değişti. Slayttaki açıklama: "Kullanıcı farkında olmadan bağlantıya gittikten sonra, saldırgan kullanıcının şifresini, kendi istediği şifreyle değiştiriyor." (ekrandan, 01:00:00)

Saldırı daha da gizlenebilir. Örneğin "Password Changed" mesajının gösterildiği alanın XSS'e açık olduğunu düşünelim. Saldırgan buraya, sayfa yüklendiğinde (bir DOM olayıyla) sayfayı kapatan bir JavaScript koyabilir. Kullanıcı tıkladığı anda hem şifresi değişir hem de sayfayı bile görmediği için bunun farkında olmaz.

## 9. CSRF Medium: Referer Kontrolü

Low seviyede bağlantı saldırganın kendi sayfasından tıklandı ve istek sunucuya gidip şifreyi değiştirdi. Sunucu isteğin nereden geldiğini kontrol etseydi ne olurdu? Medium seviye tam olarak bunu yapar. İstek yine GET ile gelir, ama bir kontrol eklenmiştir: isteğe eşlik eden HTTP Referer başlığı (isteğin hangi sayfadan geldiği) ile sunucunun adı karşılaştırılır. Eşleşiyorsa şifre değiştirme bloğuna geçilir, yani izin verilir; eşleşmiyorsa istek reddedilir.

Bunu görmek için tarayıcının ağ ayarlarından Burp Suite'e giden proxy etkinleştirildi ve Burp Suite'te "Intercept" açıldı. Önce DVWA sayfasının kendisinden şifre değiştirildi. Yakalanan istekte `Host: localhost`, çerezler ve bir `Referer` başlığı görüldü. Referer, isteğin yapıldığı sayfayı gösterir ve burada DVWA'nın kendi adresiydi. Sunucu bu başlığa bakarak isteğin mevcut domainden mi yoksa başka bir domainden mi geldiğini kontrol eder. Bu sürümdeki scriptte çerezler kontrol edilmez.

Sonra tuzak sayfadaki bağlantıya tıklandı ve istek yine yakalandı (ekrandan, 00:45:00):

```text
GET /vulnerabilities/csrf/?password_new=123&password_conf=123&Change=Change HTTP/1.1
Host: localhost
User-Agent: Mozilla/5.0 (X11; Ubuntu; Linux x86_64; rv:82.0) Gecko/20100101 Firefox/82.0
Accept: text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8
Accept-Language: en-US,en;q=0.5
Accept-Encoding: gzip, deflate
Connection: close
Cookie: PHPSESSID=...; security=medium
Upgrade-Insecure-Requests: 1
```

İstek aynı adrese giden bir GET isteğidir ve oturum çerezi de gönderilmiştir, ama `Referer` başlığı yoktur, çünkü istek artık DVWA sitesinden gelmiyor. Medium seviyedeki savunma tam olarak bu işe yarar: istek düşürüldü ve sayfada "istek doğru görünmüyor" anlamındaki mesaj çıktı.

> **Ek bilgi (derste anlatılmadı):** DVWA'nın medium CSRF kodu büyük olasılıkla Referer başlığının içinde sunucu adının (`SERVER_NAME`) geçip geçmediğine bakar. Bu tür bir "içeriyor mu" kontrolü, saldırgan kendi sayfasının adresine hedef sunucunun adını koyarsa atlatılabilir; bu yüzden Referer kontrolü tek başına güçlü bir savunma sayılmaz.

## 10. CSRF High: Gizli Token ve XSS ile Aşılması

### 10.1 Token kontrolü

High seviyede bir savunma katmanı daha vardır. İstek yine GET ile gider, ama bir token kontrolü eklenmiştir. Bu token oturuma bağlı bir değerdir ve formun içinde saklanır. Kodda `user_token` adlı gelen değer, oturumdaki token ile karşılaştırılır. Kontrolden geçerse ve şifreler eşleşirse veritabanı güncellenir; geçmezse işlem yapılmaz. Önceki savunmada yalnız isteğin kaynağına bakılırken, bu kez kaynağın içine saklanmış gizli bir token'ın varlığı aranır; bu daha yüksek bir korumadır. İşlem bittikten sonra yeni bir token üretilir: aynı token tekrar kullanılmaz, her seferinde rastgele yeni bir değer üretilerek koruma bir seviye artırılır. Bu, güncel bir savunma yöntemidir ve sık karşılaşılır.

Denetçide formun yapısı şöyle görüldü (ekrandan, 00:50:00):

```html
<form action="#" method="GET">
  New password:<br>
  <input type="password" autocomplete="off" name="password_new"><br>
  Confirm new password:<br>
  <input type="password" autocomplete="off" name="password_conf"><br><br>
  <input type="submit" value="Change" name="Change">
  <input type="hidden" name="user_token" value="...">
</form>
```

Ekranda şifre, onay ve gönder butonu görünür; `type="submit"` olan butona basıldığında formun içindeki bütün değişkenler `method="GET"` ile sunucuya gönderilir. Bunların içinde bir de gizli (`hidden`) eleman vardır. Bu değeri yalnızca sayfayı kendi tarayıcısında açan kullanıcı görebilir; başka kullanıcılar göremez.

### 10.2 Token nasıl ele geçirilir?

Saldırgan kendine saldırmayacağına göre başka birinin tarayıcısındaki gizli değeri öğrenmesi gerekir. Bu soru derste katılımcılara soruldu (bkz. Örnek Sorular). Ortadaki adam (man in the middle) ve ARP spoofing önerildi; bunlar yapılabilir ama saldırganın kurbanla aynı ağda olmasını gerektirir. Uzaktaki bir saldırgan için daha basit bir yol sitenin başka açıklarını kullanmaktır, örneğin XSS.

Derste stored XSS ile oturum kimliği zaten ekrana yazdırılmıştı ve o sayfaya giren herkes onu görebilirdi. Senaryo şöyledir: saldırgan X kullanıcısı, mesaj alanına çerezleri ve token'ı okuyan bir stored XSS gömer; bu veritabanında saklanır. Kurban bir gün o sayfaya girer, script çalışır ve saldırgan o sayfada çalışan çerezlere, token'lara erişip bunları bir yere kaydedebilir. JavaScript çalıştırabildiği sürece başkasının bilgilerini okuyabilir. Dinamik JavaScript fonksiyonları yazılabildiği ve elemanlara olay eklenebildiği için XSS'in çok fazla biçimi vardır; bunlardan iyi sakınılmazsa yalnız istemci tarafındaki bilgiler değil, CSRF'e imkân veren token'lar da kaybedilir.

Token phishing ya da XSS ile çalındıktan sonra high seviyedeki CSRF de gerçekleştirilebilir; işlem diğer seviyelerle aynıdır. Token ya saldırı sayfasındaki forma bir eleman olarak eklenip gönderilir ya da Burp Suite proxy'sinde isteğin ilgili alanları elle değiştirilip token yerleştirilerek istek iletilir (forward). Hangisinin kullanılacağı tercihe kalmıştır.

> **Hocanın vurgusu:** Token'larınızı başka kullanıcılara kaptırmamanız gerekir. Bunun için XSS'lere ve phishing'e dikkat etmelisiniz; high seviyedeki temel saldırı stratejisi XSS ile token'ı ele geçirip öyle saldırmaktır.

## 11. DOM XSS'in Tekrarı ve Genel Değerlendirme

Soru-cevap kısmında DOM XSS istek üzerine yeniden ve biraz daha ayrıntılı gösterildi. DOM XSS sayfasında bir açılır kutu (combo box) vardır. Seçim değiştirildikçe URL'deki `default` parametresi değişir (örneğin `default=French`, `default=English`); bu, sayfanın dilini değiştiren bir parametre gibi düşünülebilir. Bu parametre DOM nesnesine gider. Seçenek (`option`) elemanının değeri denetçide değiştirilip seçilirse yazılan değer URL'e gelir; ancak sayfa yeniden render edildiği için doğrudan bu yolla çalışmadı. Yapılması gereken, `default=` kısmından sonra URL kodlanmış bir script yazmaktır. Sayfa açıldığında DOM bu değeri yükler yüklemez script çalışır. Medium ve high seviyelerde de yapılan hemen hemen aynıdır; burada yapılabilecek fazla bir şey yoktur.

> **Ders sonrası not:** Anlatımda `%3e` hem küçüktür hem büyüktür işaretinin kodlanmış hali gibi söylendi; doğrusu `<` için `%3C`, `>` için `%3E`'dir. Kodlanmış bir yük örneği: `?default=English%3Cscript%3Ealert(1)%3C/script%3E` (büyük olasılıkla slayttaki biçime yakın; slaydın kendisi karelerde görünmüyor).

Bu açığın yalnız seçim kutusunda gösterildiği de belirtildi. Combo box ile drop-down list arasındaki farka da kısaca değinildi: anlatıma göre combo box'a elle değer yazılabilir, drop-down list'te ise yalnız seçim yapılabilir.

**Genel değerlendirme:** En önemli kısım stored XSS'tir, çünkü herkesi etkileyebilir. Reflected XSS daha çok sitelerin işleyişini bozmakla ilgilidir. CSRF de çok tehlikelidir: token'lar ve istekler sayesinde kullanıcının şifresi değiştirilir ve kullanıcı eski şifresini bilmediği için sisteme bir daha giremez. Basit, bir dönem çok sık yapılmış ve insanlara çok şey kaybettirmiş bir saldırıdır; sosyal medyanın ilk yıllarında "şifresi çalındı" diye duyulan olayların bir kısmı bu tür saldırılardı. Kullanıcılara farkında olmadan paylaşımlar yaptırılabiliyordu.

Bu saldırıları denemek için DVWA'yı kurup üzerinde oynamak önerildi. Gereken şey biraz HTML ve JavaScript bilgisidir: Ajax nedir, JavaScript fonksiyonları nasıl çalışır, HTML elemanları nasıl çalıştırılır gibi temel bilgilerle, site izin verdiği sürece bu tür saldırılar rahatça yapılabilir.

## Örnek Sorular

**1. (derste sözlü, 00:36:20)** Şifre değiştirme formundaki değerlerin URL üzerinden gitmesi isteğin hangi yöntemle gönderildiğini gösterir?

> **Çözüm:** GET. GET isteğinde parametreler URL'de taşınır, bu yüzden `password_new` ve `password_conf` değerleri adres çubuğunda açıkça görünür. Bu da URL'in bir bağlantıya konup kurbana tıklatılmasıyla CSRF yapılmasına imkân verir.

**2. (derste sözlü, 00:33:27)** XSS için kesin bir çözüm yok mu?

> **Çözüm:** Derste verilen cevap: XSS için çözüm vardır; yalnız DOM tabanlı XSS için tam bir çözüm yoktur, çünkü DOM sunucuya gitmez ve tarayıcıyla ilgilidir. DOM ve reflected XSS'in etkisi genelde saldırıyı yapanın kendi tarayıcısıyla sınırlıdır. Stored XSS ise başka kullanıcılar sayfayı açtığında ya da yenilediğinde onların tarayıcısında çalıştığı için çok tehlikelidir.

> **Ek bilgi (derste anlatılmadı):** Stored ve reflected XSS'e karşı temel çözüm, kullanıcı girdisini sayfaya yazmadan önce bağlama uygun biçimde kodlamaktır (örneğin PHP'de `htmlspecialchars`); DVWA'nın impossible seviyesi de bu yaklaşımı kullanır.

**3. (derste sözlü, 00:49:12)** CSRF high seviyede şifre değiştirme formunda gizli (`hidden`) bir `user_token` alanı vardır ve bu değeri yalnız sayfayı kendi tarayıcısında açan kullanıcı görebilir. Başka bir saldırgan bu değeri nasıl öğrenebilir? Bir senaryo kurun.

> **Çözüm:** Sohbetten gelen cevaplar ortadaki adam (man in the middle) ve ARP spoofing oldu; bunlar mümkündür ama saldırganın kurbanla aynı ağda olmasını gerektirir. Uzaktaki bir saldırgan için derste verilen senaryo stored XSS'tir: saldırgan, sitenin mesaj alanına çerezleri ve token'ı okuyan bir script gömer; script veritabanında saklanır. Kurban o sayfayı açtığında script onun tarayıcısında çalışır ve saldırgan bu bilgileri okuyup bir yere kaydedebilir. Token ele geçirildikten sonra CSRF isteği bu token eklenerek, low seviyedeki gibi gönderilir.

## Dersin Toparlaması

Bu uygulamada iki istemci tarafı web saldırısı DVWA üzerinde seviye seviye incelendi. XSS'te kullanıcının girdisi sayfaya kod olarak yazıldığında tarayıcıda JavaScript çalıştırılabildiği, `alert(document.cookie)` ile oturum kimliğinin bile ekrana getirilebildiği görüldü. `<script>` kelimesini silen ya da regex ile arayan filtrelerin iç içe yazım ve özellikle `onerror` olaylı bir resim elemanıyla aşıldığı, istemci tarafındaki karakter sınırlarının da savunma sayılamayacağı gösterildi. Stored XSS veritabanında kalıcı olduğu ve herkesi etkilediği için en tehlikeli tür olarak öne çıktı; reflected ve DOM türlerinin etkisi daha çok saldırganın kendi tarayıcısıyla sınırlı kaldı.

CSRF'te ise GET ile şifre değiştiren bir formun tuzak bir bağlantıyla nasıl istismar edildiği, medium seviyedeki Referer kontrolünün başka siteden gelen isteği nasıl reddettiği ve high seviyedeki her istekte yenilenen gizli token'ın neden daha güçlü bir savunma olduğu görüldü. İki konu sonunda birleşti: token'ı koruyan şey, sitede XSS açığı bulunmamasıdır; XSS ile token çalınırsa CSRF savunması da aşılır. Sonraki uygulamada ARP spoofing ya da ARP zehirlemesinin anlatılabileceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
