# Ders 7 Genişletilmiş Notu: Web Uygulaması Saldırıları: Cookie Hırsızlığı, CSRF, SQL Enjeksiyonu ve XSS

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki dersin tekrarı: SOP, CORS ve cookie kapsamı
- 2. Cookie saldırıları ve oturum ele geçirme
- 3. Cross-Site Request Forgery (CSRF)
- 4. CSRF'ye karşı savunmalar
- 5. Kimlik doğrulanmış oturumun ötesi: ev yönlendiricisi örneği
- 6. Komut enjeksiyonu
- 7. SQL enjeksiyonu
- 8. Cross-Site Scripting (XSS)
- 9. Content Security Policy ve Subresource Integrity
- Örnek Sorular
- Dersin Toparlaması

## 1. Önceki dersin tekrarı: SOP, CORS ve cookie kapsamı

Önceki derste web üzerinden gelen saldırılar incelenmeye başlanmıştı: önce web'in yapısına bakılmış, bu yapının işletim sistemleriyle benzerliği ortaya konmuş, saldırı modeli ve güvenlik tehdidi modeli tanımlanmıştı. Bu ders doğrudan saldırılara odaklanır. Başlamadan önce hoca, önceki dersin temel konusu olan Same Origin Policy'yi (SOP) kısaca tekrar etti.

### 1.1 Same Origin Policy ve origin kavramı

Tarayıcı bir kaynağı (resim, betik, belge) başka bir origin'den alıp kullanabilir ve gösterebilir. Ancak o kaynağın içeriğine bakılıp bakılamayacağı SOP üzerinden denetlenir. Örneğin bir resim ekranda görüntülenebilir, ama bu, resmin piksellerine doğrudan erişilebileceği anlamına gelmez. JavaScript sayfa yüklenirken dinamik olarak istek de yapabildiği için bu isteklerin de SOP kapsamında denetlenmesi gerekir.

Hoca origin kavramını işletim sistemi güvenliğine bağladı: işletim sisteminde prosesler farklı kullanıcılar olarak çalıştırılır ve bir kullanıcı başka bir kullanıcının prosesine müdahale edemez, belleğini okuyamaz. Web'de bu ayrımı origin sağlar.

### 1.2 CORS ve pre-flight

Bazı durumlarda farklı origin'ler arasında erişime izin vermek gerekir. Cross-Origin Resource Sharing (CORS) ile sunucu, gönderdiği içeriğin hangi origin'ler tarafından incelenip işlenebileceğini `Access-Control-Allow-Origin` yönergesiyle bildirir. Ancak istek doğrudan gönderilir ve yanıt sonra reddedilirse istek sunucuda zaten işlenmiş olabilir. Bunu önlemek için tarayıcı, uçuş öncesi kontrol anlamına gelen pre-flight denetimini yapar: HTTP `OPTIONS` isteğiyle sunucunun izin verip vermediğini önceden sorar. Böylece içerik gerçekten aktarılmadan okunup okunamayacağı öğrenilir.

Slayta göre CORS pre-flight kontrolünü, isteğin JavaScript olmadan yapılamayacağı durumlarda uygular. `app.bank.com`'daki sayfanın `api.bank.com/account`'a yaptığı basit bir `GET` isteği, DOM'a `<img href="api.bank.com/account"></img>` eklemekle eşdeğerdir (ekrandan, 00:10:00).

### 1.3 Cookie'lerde domain ve path

Cookie tarafında SOP biraz farklı işler ve domain ile path üzerine kuruludur. Hoca önceki dersteki örneği tekrarladı:

- Cookie `stanford.edu`'dan geldi, domain boş, path `/classes`. Domain boşsa cookie yalnız onu gönderen sunucuya geri gönderilir. `/classes` ve onun altındaki `/classes/cs155` yollarına gönderilir, çünkü path bunları kapsar. Daha üst seviyedeki kök yola gönderilmez. Domain boş olduğu için `www.stanford.edu`'ya da gönderilmez.
- Cookie'nin domain'i `stanford.edu`, path'i `/` olarak geldi. Bu neredeyse her şeyi kapsar: hem host tutar hem path kapsar. `cs155.stanford.edu` da `stanford.edu`'nun alt alan adı olduğu için kapsama girer.
- Bir alt alan adı kendisi ve üst alan adı için cookie ayarlayabilir, ama kardeş bir alt alan adı için ayarlayamaz.
- Path `/` verilirse sitenin tamamı, `/login` verilirse yalnız `login` ve altı kapsanır.

## 2. Cookie saldırıları ve oturum ele geçirme

### 2.1 Cookie saldırısı

Slayttaki senaryoda CS155 dersi, kullanıcıların `cs155.stanford.edu`'da giriş yapıp ödev teslim etmesine izin vermektedir (ekrandan, 00:15:00):

```text
Tarayıcı                                             Sunucu
POST /login HTTP/1.1   cookies: []   (kullanıcı adı + şifre)  -> cs155.stanford.edu
<- HTTP/1.0 200 OK     cookies: session=abc                    (cs155.stanford.edu)
   Tarayıcıdaki cookie: (cs155.stanford.edu) session=abc

GET /memes HTTP/1.1    cookies: []                             -> dabo.stanford.edu
<- HTTP/1.0 200 OK     cookies: session=def; Domain=stanford.edu
   Tarayıcıdaki cookie'ler: (cs155.stanford.edu) session=abc
                            stanford.edu         session=def

POST /submit HTTP/1.1  cookies: ?                              -> cs155.stanford.edu
```

Kullanıcı önce `cs155.stanford.edu`'ya giriş yapar ve `session=abc` cookie'sini alır. Sonra başka bir alt alan adına, `dabo.stanford.edu`'ya istek gönderir. Bu sunucu `Domain=stanford.edu` ile `session=def` cookie'si döndürür; alt alan adı üst alan adı için cookie ayarlayabildiği için bu geçerlidir. Artık kullanıcının tarayıcısında, kendisine gelmemesi gereken bir cookie vardır. `cs155.stanford.edu`'ya `POST /submit` gönderirken iki cookie de domain ve path kuralına uyar. Bize ait olmayan cookie kullanılırsa kullanıcı kendisi olarak değil, o cookie'nin sahibi olarak giriş yapmış gibi görünür. Bu da cookie tabanlı bir saldırıdır.

### 2.2 JavaScript ile cookie'ye erişim

Cookie tarayıcının kendi özel veri deposunda saklansa da JavaScript ile erişilebilir. JavaScript cookie'yi okuduktan sonra onu her yere aktarabilir; saldırgan da bu yolla cookie'yi kendine aktarabilir. Buna cookie hırsızlığı (cookie theft) denir. Hoca, politikaların koruma amaçlı olduğunu, ama bazen birbiriyle çakıştığını ve bu çakışmalarda erişilmemesi gereken cookie'lere erişildiğini söyledi.

Önceki dersin örneği: betik bir iframe oluşturur, iframe'e aynı sitedeki başka bir path'i yükler ve `document.body.appendChild` ile sayfaya ekler. Sonra iframe'in içinden o path'in cookie'sini okuyabilir. Bunun nedeni, Document Object Model'de (DOM), yani sayfanın tarayıcıdaki yerel görünümünde, SOP'un path bilgisini dikkate almamasıdır.

### 2.3 Üçüncü taraf betikler

Hoca şu örneği verdi: bir bankasınız ve trafiğinizi ölçmek için Google Analytics'in JavaScript'ini sayfanıza ekliyorsunuz. Bu betik çalışırken banka origin'iyle çalışır; slaytta yazdığı gibi JavaScript her zaman pencerenin (window) yetkileriyle çalışır, pencerenin yetkisi de origin'idir. Böyle bir yere kötü niyetli bir JavaScript yüklenirse, bir resim kaynağı (image source) üretip saldırganın sitesine HTTP isteği gönderebilir ve isteğin adresine `cookie=` ardından `document.cookie` değerini ekleyebilir. Betik başka bir siteden yüklenmiş olsa da pencerenin origin yetkileriyle çalıştığı için cookie'lere erişim hakkı vardır.

### 2.4 HttpOnly ve Secure

Cookie hırsızlığını önlemek için `HttpOnly` cookie'ler kullanılır. Bunlar yalnız HTTP aktarımında alınıp verilir; JavaScript API'si üzerinden, yani `document.cookie` ile erişilemez.

Ancak ağı dinleyen bir saldırgan da olabilir (ekrandan, 00:20:00). Slayttaki saldırgan trafiği gözleyebilir, değiştirebilir ya da düşürebilir. Saldırgan, kullanıcının `bank.com` ile haberleştiğini ve `bank.com`'un cookie gönderdiğini fark ederse kullanıcıyı `http://bank.com`'a yeniden bağlanmaya zorlar. Tarayıcı `bank.com`'a bağlandığını düşünürken aslında saldırganın ağ üzerinden denetlediği bir bağlantı kurulur ve HTTP isteğinin içinde açığa çıkmaması gereken `authID` cookie'si de gider. Böylece `HttpOnly` etkisiz kalır. Saldırgan bunu yalnız şifresiz HTTP için yapabilir; sertifikalar elinde olmadığı için HTTPS'te yapamaz.

Bunun önüne geçmek için `Secure` cookie kullanılır: bu cookie yalnız arada HTTPS bağlantısı varsa gönderilir.

> **Ders sonrası not:** Hoca bir cümlede "HTTPS bağlantısı varsa sen bu cookie'yi gönderme" dedi. Doğrusu "HTTPS bağlantısı yoksa gönderme"dir; hoca hemen önce de cookie'nin yalnız HTTPS bağlantısı varsa gönderileceğini söylemişti.

### 2.5 Session hijacking

Dersin başlarında kontrol akışını ele geçirme (control hijacking) görülmüştü: bir sunucunun ya da uç kullanıcının işletim sistemi, örneğin buffer overflow ile ele geçiriliyor, bota dönüştürülüp saldırganın amaçları için kullanılıyordu. Web'de cookie'lerin ele geçirilip kötü niyetle kullanılmasına da session hijacking denir, bu tür saldırılara session hijacking saldırıları denir. Ağı dinleyerek de kötü niyetli JavaScript çalıştırarak da yapılsa adı aynıdır. Dersin geri kalanı bu saldırıları adım adım ele alır.

## 3. Cross-Site Request Forgery (CSRF)

### 3.1 Tanım

Bir web uygulaması ve bu uygulamanın güvendiği bir kullanıcı vardır. Kullanıcı daha önce giriş yapmış, kimliği doğrulanmış (authentication) ve uygulama ona bir cookie göndermiştir. Sonraki isteklerde bu cookie'nin gönderilmesi yeterlidir. CSRF'de saldırgan, kullanıcının farkında olmadığı ve aslında yapmak istemediği isteklerin bu cookie ile birlikte uygulamaya gönderilmesini sağlar. Slayttaki tanıma göre kullanıcı, bir web sitesine niyet etmediği ve çoğu zaman farkına bile varmadığı bir istek göndermeye kandırılır. İstek cookie ile birlikte geldiği için uygulama onu geçerli sayar ve gerçekleştirir.

### 3.2 Yan etki (side effect)

Tehlike, isteğin uygulamada bir durum değişikliğine yol açmasıyla ortaya çıkar: para transferi, harcama, satın alma ya da yapılandırma değişikliği. Bunların hepsine yan etki (side effect) denir. Okuma yönündeki bir işlem sistemi değiştirmez; değer okunur, sistem öncesinde de sonrasında da aynıdır. Silme, ekleme ya da güncelleme ise sistemi değiştirir; işlem bittiğinde sistem öncekinden farklı bir durumda olabilir.

Slayttaki örnekte `attacker.com`'daki betik `$.ajax({url: "api.bank.com/account", ...})` ile `GET /account`, `$.post({url: "api.bank.com/account", ...})` ile `POST /transfer` isteği gönderir; tarayıcı iki isteğe de banka cookie'lerini ekler. Slaytın sonucu şudur: cookie tabanlı kimlik doğrulama, yan etkisi olan istekler için yeterli değildir (ekrandan, 00:25:00).

> **Hocanın vurgusu:** Yan etkili bir işlem varsa tek başına cookie tabanlı kimlik doğrulama yeterli değildir, çünkü cookie çalınabilir. Hoca bunu "çok çok önemli" diye vurguladı.

### 3.3 Neden cookie tek başına yetmez?

Hoca bunu "en kritik noktalardan biri" diyerek bir kez daha açıkladı. Web durumsuz (stateless) bir protokoldür, ama oturum (session) oluşturmak isteriz: sunucu bizi daha önce doğruladıysa sonraki isteklerimiz bu doğrulamaya dayansın ve her istekte yeniden kimlik doğrulamayla uğraşmayalım. Bu süreklilik için cookie kullanılır. Ancak cookie, domain ve path tutuyorsa her istekte gönderilir; kullanıcının o an kimlik doğrulaması yapıp yapmadığına bakılmaz.

Örneğin giriş yapıldı, sunucu cookie döndürdü ve kullanıcı uygulamadan çıktı. Üç, beş, on gün sonra geri döndüğünde cookie hâlâ geçerliyse kullanıcı adı ve şifre sorulmadan kaldığı yerden devam eder. Oysa arada bir şeyler değişmiş olabilir; o cookie'yi gönderen kişi kullanıcı olmayabilir. Bu yüzden bir isteğin gerçekten beklenen kişiden gelip gelmediğini anlamak için cookie'nin yanında başka mekanizmalar gerekir.

## 4. CSRF'ye karşı savunmalar

Dört mekanizma vardır: Referer doğrulama, gizli token doğrulama, özel HTTP başlığı ve SameSite cookie.

> **Hocanın vurgusu:** Bu mekanizmalar birbirini tamamlar ve birlikte kullanılmaları her zaman daha iyidir. Hocanın deyişiyle "hattı müdafaa değil, sathı müdafaa"; birini kullanıp rahat etmek yetmez.

### 4.1 Referer doğrulama

`Referer` istek başlığı, şu an istenen sayfaya hangi sayfadaki linkten gelindiğini içerir; böylece sunucu ziyaretçinin nereden geldiğini anlar (ekrandan, 00:30:00). Örneğin Google'da arama yapıp sonuçtaki bir linke tıklarsanız, o siteye giden isteğin başlığında `Referer` olarak Google görünür. Tarayıcının adres çubuğuna adresi kendiniz yazıp Enter'a basarsanız bir sunucudan yönlendirilmediğiniz için `Referer` boş gönderilir.

Slayttaki üç durum:

| Referer | Hedef | Sonuç |
|---|---|---|
| `https://bank.com` | `https://bank.com` | Kabul: uygulama kullanıcıya bir form göndermiş, kullanıcı doldurup geri yollamıştır |
| `https://attacker.com` | `https://bank.com` | Ret |
| (boş) | `https://bank.com` | Belirsiz |

Demek ki Referer doğrulama, başlık boş gelmediği sürece korur. Başlık boş geldiğinde bunun iyi mi kötü mü olduğuna karar vermek gerekir; bunun için gizli token'dan yararlanılır.

### 4.2 Gizli token doğrulama

Gizli token, sunucu ile sunucunun tarayıcıya gönderdiği form arasında, formun işlenmesi sırasında yalnız sunucunun bildiği özel bir değerdir. HTML formlarında `type="hidden"` alanlar vardır: ekranda görünmezler, ama formla birlikte tarayıcıya gelir ve formla birlikte sunucuya geri giderler. Bu alana sunucunun ürettiği bir token konur (ekrandan, 00:35:00):

```html
<form action="https://bank.com/transfer" method="post">
  <input type="hidden" name="csrf_token" value="434ec7e838ec3167ef5">
  <input type="text" name="to">
  <button type="submit">Transfer!</button>
</form>
```

Saldırgan bu değeri elde edemediği sürece, gönderdiği istekte `Referer` alanını `bank.com` gösterecek şekilde ayarlamayı başarsa bile sunucu kendi yerleştirdiği token'ı denetler ve isteğin kendisinden mi yoksa bir saldırıdan mı kaynaklandığını anlar.

Kritik nokta, token'ın statik olmamasıdır. Token statikse saldırgan, kurbana yaptığı saldırıdan bağımsız olarak bankaya ayrıca (out of band) bir girişimde bulunup o sayfanın token'ının adını (`name`) ve değerini (`value`) öğrenir ve sonraki saldırılarında kullanır. Bu yüzden token oturuma özgü (session-specific) olmalıdır: kullanıcı sayfadan ayrılıp günler sonra döndüğünde token yeniden üretilmelidir. Slayttaki sonuç: statik token yanlıştır, çünkü saldırgan transfer sayfasını kendisi yükleyebilir; oturuma özgü token sayfanın parçası olarak gönderilmelidir, çünkü SOP saldırganın içeriği okumasını engeller.

Hoca bunu yığın kanaryasına (stack canary) benzetti: kanarya değeri statik olmamalı, her proses başlatılırken yeniden üretilmelidir; yoksa kanarya değeri çıkarılabilir (canary extraction). Burada da statik token'ın dışarıdan, çevrim dışı olarak öğrenilmesi bir çeşit çıkarma işlemidir. Token kriptografik olarak üretilmiş uzun bir değer olduğu için tahmin edilmesi zaten hesaplama açısından zordur; yeniden üretme, saldırganın değeri bulma ihtimalini de ortadan kaldırır.

### 4.3 Özel HTTP başlığı

CORS'ta sunucu, içeriği hangi origin'lerin okuyabileceğini bildiriyor ve tarayıcı gerçek `GET` ya da `POST`'u buna göre yapıyordu. Basit `GET` ve `POST` isteklerinde pre-flight yapılmıyordu; istek belirli bir karmaşıklığın üzerindeyse yapılıyordu. Bu istekler yalnız tıklamayla ya da form göndermeyle değil, çalışan JavaScript'in `XMLHttpRequest` ile ürettiği isteklerle de oluşur.

Hile şudur: uygulama, `XMLHttpRequest` ile birlikte sunucuya standart olmayan, uygulamaya özgü bir başlık ekler (ör. `X-Requested-By` ya da `X-Requested-With`). Yalnız başlığın adı değil, gizli token mantığına uygun dinamik bir değer de konur. Standart gereği bir `XMLHttpRequest`'te normal başlıklar dışında özel bir başlık kullanılırsa tarayıcı otomatik olarak pre-flight kontrolü yapar; sunucu buna izin verebilir ya da vermeyebilir. Ayrıca özel başlıklar normal `GET` ve `POST`'larda değil, `XMLHttpRequest`'te kullanılır; saldırgan da saldırısını kullanıcının tarayıcısında JavaScript ile, yani `XMLHttpRequest` ile yapacaktır. Saldırgan bu başlıkların dinamik içeriğini bilemediği için sunucu başlık içeriğine bakarak `Access-Control-Allow-Origin` onayı verir ya da reddeder. Böylece önceki derste görülen pre-flight mantığı CSRF'ye karşı kullanılmış olur.

### 4.4 SameSite cookie

Cookie'nin yanına, yalnız HTTPS üzerinden gönderilsin diye `Secure` yazıldığı gibi `SameSite` de yazılabilir. Slayttaki tanıma göre bu, tarayıcının cookie'yi siteler arası (cross-site) isteklerle birlikte göndermesini engelleyen bir cookie seçeneğidir (ekrandan, 00:40:00). Bunu yine tarayıcı denetler; sunucu bu bayrağı gönderse de tarayıcı buna göre davranmazsa anlamı olmaz.

- **Strict mod:** cookie hiçbir cross-site gezinme bağlamında, normal bir linke tıklanınca bile gönderilmez. Hoca, cookie'nin gönderilmesinin ilk kez domain ve path eşleşmesi dışında bir anahtarla denetlendiğine dikkat çekti. Örnek: bir GitHub projesine dahil olduğunuza dair e-posta gelir ve e-postadaki proje linkine tıklarsınız. Cookie strict modda olduğu için tarayıcı onu GitHub'a göndermez; projeye erişmek için kullanıcı adı ve şifreyle yeniden kimlik doğrulamanız gerekir.
- **Lax mod:** "lax", "relax" gibi daha serbest anlamındadır. Link ile gidildiğinde cookie gönderilir ve kullanıcı kendini doğrudan GitHub'daki projenin içinde bulur. Ama betik üzerinden, ör. `XMLHttpRequest` ile yapılan isteklerde cookie gönderilmez. Böylece cookie normal tıklamayla gidildiğinde işe yarar; tarayıcıya yüklenen kötü niyetli bir JavaScript, kullanıcının cookie'sinin gönderileceğini bilerek onun kimliğiyle işlem yapmayı planladıysa bunun önüne geçilir. Slayt Lax modu, oturum cookie'sinin normal link ile gidişte gönderildiği, CSRF'ye açık istek yöntemlerinde (ör. POST) engellendiği mod olarak tanımlar.

> **Ek bilgi (derste anlatılmadı):** Lax modda cookie büyük olasılıkla yalnız üst düzey gezinmelerde (adres çubuğundaki sayfanın değiştiği durumlar) ve `GET` gibi güvenli yöntemlerle gönderilir. Başka bir sitenin sayfasındaki resim, iframe, `fetch` ya da `XMLHttpRequest` gibi alt isteklerde ve siteler arası `POST` formlarında gönderilmez. Hocanın "betik üzerinden gönderilmez" açıklaması ile slaytın "POST'ta engellenir" ifadesi bu kuralın iki yüzüdür.

## 5. Kimlik doğrulanmış oturumun ötesi: ev yönlendiricisi örneği

Hoca, yan etkinin illa para harcamak, para transfer etmek ya da satın alma olmadığını, yapılandırma değişikliğinin de yan etki olduğunu vurguladı ve şu örneği verdi (ekrandan, 00:45:00).

Evlerde internete bağlanmayı sağlayan bir yönlendirici (ör. ADSL router) vardır ve bu cihazlar bir web arayüzünden yapılandırılır; `admin` gibi bir kullanıcıyla giriş yapılır. Bu arayüz çoğu zaman yalnız ev ağının içinden erişilebildiği için üreticinin verdiği sıradan varsayılan şifre değiştirilmez; hoca bir internet servis sağlayıcısının yönlendiricilerindeki varsayılan kullanıcı adı ve şifre çiftini örnek verdi. Kullanıcı "zaten içeriden erişiliyor, internetten bu arayüze erişme ihtimali yok" diye düşünür. Yönlendirici cookie de bırakmaz; güvenlik gereği her seferinde kimlik doğrulama ister.

Ancak kullanıcı internette gezinirken tarayıcısına kötü niyetli bir JavaScript parçası yüklenir. Tarayıcı ev ağının içindedir. Betik yerel yönlendiriciye içeriden HTTP istekleri gönderir, varsayılan kullanıcı adı ve şifreyle giriş yapar ve yönlendiricideki DNS sunucusu adresini değiştirir. Amaç, kullanıcının bütün addan adrese dönüşümlerini denetim altına almaktır. Saldırgan bazı sayfaların kopyalarını kendi sunucularında barındırıyorsa, kullanıcı tarayıcıya bu sayfaların adını yazdığında dönen adres gerçek sunucunun değil, saldırganın yönlendirmek istediği sunucunun adresi olur. Yönlendiricinin arayüzüne dışarıdan erişim tamamen kapalı olduğu hâlde, dışarıdan yüklenen betik tarayıcıda çalışırken `XMLHttpRequest`'lerle yönlendiriciyi yapılandırmış olur.

Slayta göre önceki saldırılar giriş yapmış kullanıcının cookie'lerini kötüye kullanıyordu; her saldırı kimliği doğrulanmış kullanıcıyı hedeflemez. Sonuç: bir siteye giriş yapmak da yan etkisi olan bir istektir. Hocanın açıklamasıyla yönlendiricide önceden kimse oturum açmamışken bir anda her şeyi yapabilen bir admin oturumu oluşmuştur.

## 6. Komut enjeksiyonu

### 6.1 SQL enjeksiyonuna giriş

Sıradaki başlık SQL enjeksiyonudur. Hoca, gösterdiği 2003 ve 2017 listelerinde injection'ın en başta olduğunu, bunun hâlâ ciddi bir sorun olduğunu söyledi. Bu kadar bilinen bir açıktan dolayı kötü duruma düşmemek için SQL enjeksiyonunu anlamak ve ortadan kaldırmak gerekir; hocaya göre çözümü aslında çok basittir, yeter ki metodolojik yaklaşılsın. SQL enjeksiyonu yalnız veritabanından bir tabloyu sorgulayıp sonuç döndürmekle sınırlı değildir; çok daha kötüsü yapılabilir. SQL enjeksiyonunda komut enjeksiyonu da kullanıldığı için önce o ele alınır.

<!-- BELİRSİZ: Listelerin hangi kuruluşa ait olduğu altyazıda söylenmedi ve slaytın karesi yok; büyük olasılıkla OWASP Top 10 listeleridir. -->

### 6.2 Örnek program

Komut enjeksiyonunun amacı, var olan bir komutu saldırganın istediği başka bir komutu çalıştırmak için kullanmaktır. Örnek program `head100`, verilen bir dosyanın ilk 100 satırını ekrana yazar. Unix'teki `head` komutunda `-n 100`, "number of lines" yani ilk 100 satır demektir. Program komutu dinamik olarak kurar: önce `head -n 100 ` metnini kopyalar, ardından kullanıcının verdiği dosya adını ekler (concatenate) ve `system` ile çalıştırır (ekrandan, 00:50:00):

```c
int main(int argc, char **argv) {
    char *cmd = malloc(strlen(argv[1]) + 100);
    strcpy(cmd, "head -n 100 ");
    strcat(cmd, argv[1]);
    system(cmd);
}
```

`argv[0]` çalıştırılan programın adı (`head100`), `argv[1]` birinci parametre, `argv[2]` ikinci parametredir; `argc` verilen argüman sayısıdır. `system` bir sistem çağrısı yaparak komutu, komut satırına yazıp Enter'a basılmış gibi çalıştırır. `head100 myfile.txt` denince `head -n 100 myfile.txt` çalışır.

Slaytta program `./head10` diye yazılmıştır; hoca bunun `head100` olması gerektiğini, bir sıfırın unutulduğunu söyledi.

### 6.3 Saldırı

Kabukta (ve SQL dahil pek çok ortamda) birden fazla komut tek satırda noktalı virgülle ayrılarak sırayla çalıştırılır. Saldırgan dosya adı yerine şunu verir:

```text
./head10 "myfile.txt; rm -rf /home"
-> system("head -n 100 myfile.txt; rm -rf /home");
```

`rm -rf /home`, `/home` dizininin altındaki her şeyi siler: `-r` özyinelemeli (recursive) siler, `-f` zorla (force) siler; `-f` olmadan komut "emin misiniz?" diye sorabilir. Fonksiyona aktarılan satırda önce `head`, ardından `rm` çalışır. Bu tipik bir komut (shell, command line) enjeksiyonudur.

Bu kod ajan tarafından gerekli başlık dosyaları (`stdio.h`, `stdlib.h`, `string.h`) eklenerek `gcc -Wall` ile uyarısız derlendi; zararsız `"myfile.txt; echo ENJEKTE_EDILDI"` girdisiyle çalıştırıldığında dosyanın satırlarından sonra ikinci komutun da çalıştığı görüldü.

### 6.4 Çözüm: sanitization

Burada yapılan en büyük hata, kullanıcıdan gelen girdinin hiç değiştirilmeden kullanılmasıdır. Gelen parametre denetlenmeli ve temizlenmelidir. Buna sanitization denir. Hoca kelimeyi belediyenin temizlik hizmetlerine (kanalizasyon, çöp toplama) benzetti: kirli girdilerin uzaklaştırılması.

## 7. SQL enjeksiyonu

### 7.1 Giriş formu ve sorgu

Basit bir giriş formunda `login` ve `password` alanları vardır. Sunucu tarafındaki kod, `POST` ile gelen bu değerleri SQL sorgusuna yerleştirir:

```text
SELECT id FROM users WHERE uid = '$u' AND pwd = '$p'
```

Sorgunun sonuç kümesi `$db->executeQuery($sql)` ile alınır. Bu kullanıcı adı ve şifreyle bir kayıt varsa sonuç kümesinde bir satır döner, sayısı sıfırdan büyük olur ve kullanıcı giriş yapmış sayılır. Hocaya göre SQL enjeksiyonu yaygınlaşana kadar sayısız web sayfasında kullanıcılar neredeyse istisnasız böyle bir yapıdan geçerek doğrulanıyordu.

### 7.2 Adım adım saldırılar

- **Düzgün girdi:** Kullanıcı adı ve şifre `123` girilir, sorgu çalışır, giriş başarılı olur.
- **Yanlışlıkla tırnak:** Kullanıcı şifreyi `123'` diye, sonuna tek tırnak ekleyerek yazar. İki tek tırnak yan yana gelir, açılanı ve kapananı eşleşmez ve SQL sözdizimi hatası oluşur. Sayfa hata verir ama kötü bir şey olmaz.
- **Şifresiz giriş:** Kullanıcı adının ardından `'--` yazılır. SQL'de boşluksuz yan yana iki tire açıklama satırı başlatır ve SQL ondan sonrasına bakmaz. Hoca, açıklamanın bazı dillerde `#`, bazılarında `//`, bazılarında `;` ile yazıldığını, SQL'de ise iki tire seçildiğini hatırlattı. Kullanıcı adından sonraki tırnak, kullanıcı adının önündeki tırnağı kapatır; geri kalan `AND pwd = ...` kısmı açıklama olur. Sorgu `WHERE uid = '<kullanıcı adı>'` hâline gelir. Şifre alanına sözdizimi hatası oluşturmayacak herhangi bir şey yazmak yeter; kullanıcı adını bilen biri şifreyi bilmeden girer.
- **Kullanıcı adı da gerekmez:** Kullanıcı adı alanına `' or 1=1 --` yazılır (ekrandan, 00:55:00):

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

Koşul "uid boş ya da 1, 1'e eşit" olur. `1=1` her zaman doğrudur ve `or` ile bağlı koşullardan biri doğruysa ifade doğrudur. Geri kalanı `--` ile devre dışı kalır. Kullanıcı adına da şifreye de gerek kalmadan sisteme girilir. (Slaytta şifre değişkeni bir satırda `$pp`, sorguda `$p` diye yazılmıştır; anlatımda ikisi aynı değişkendir.)

- **Tablo silme:** Kullanıcı adı alanına `'; DROP TABLE users --` yazılır. Birinci sorgu `WHERE uid = ''` olur ve boş kullanıcı adlı kimse seçilemez, ama noktalı virgülden sonra gelen ikinci komut çalışır ve `users` tablosu silinir. Hoca bunun bir giriş formundan yapıldığına dikkat çekti.
- **İşletim sistemi komutu:** Microsoft SQL Server, SQL üzerinden `SELECT`, `INSERT`, `UPDATE` gibi bir sorgu gönderip herhangi bir sistem komutunu çalıştırmaya izin veren `xp_cmdshell`'i sunar. Bu, bir Windows komut kabuğu açar, verilen komut metnini çalıştırır ve istenirse çıktıyı bir SQL tablosu gibi satır satır döndürür. Saldırgan tırnağı kapatıp noktalı virgülden sonra `exec xp_cmdshell` ile `net user` komutunu çalıştırır. Windows'ta `net` komutu ağ yönetiminin bir parçasıdır; Windows kullanıcıları aynı zamanda ağ kullanıcıları olduğu için yeni kullanıcı bununla eklenebilir. Örnekte sisteme şifresi `123` olan yeni bir kullanıcı eklenir. MS SQL Server sistem hesabı (local system account) yetkisiyle çalıştığı için eklenen kullanıcı da bu seviyede olur.

<!-- BELİRSİZ: xp_cmdshell örneğinin slayttaki tam metni karede yok; altyazıda "net user add usr psvd 123" gibi bozuk geçiyor. -->

> **Ek bilgi (derste anlatılmadı):** Windows'ta yeni kullanıcı ekleme komutunun standart yazımı büyük olasılıkla `net user <kullanıcı adı> <şifre> /add` biçimindedir. `xp_cmdshell` yeni SQL Server sürümlerinde varsayılan olarak kapalı gelir ve yönetici tarafından açılması gerekir.

### 7.3 Çözüm: parametreli SQL ve ORM

> **Hocanın vurgusu:** SQL enjeksiyonunun tek bir kuralı vardır: kullanıcıdan gelen girdiye güvenilmez. SQL sorguları web uygulamasında parça parça birleştirilerek kurulmaz; hoca bunu "felaket bir şey" diye niteledi.

Yapılması gereken iki şeyden biridir: hazır (prepared) parametreli SQL kullanmak ya da SQL tablolarını nesnelere eşleyen ORM (object-relational mapper) yapısından yararlanmak. ORM de arka planda parametreli SQL kullanır, yani aralarında fark yoktur. Parametreli SQL'de sorgu ve argümanlar sunucuya ayrı gönderilir (ekrandan, 01:00:00):

```python
sql = "INSERT INTO users(name, email) VALUES(?,?)"
cursor.execute(sql, ['Ad Soyad', 'ad@ornek.edu'])

sql = "SELECT * FROM users WHERE email = ?"
cursor.execute(sql, ['ad@ornek.edu'])
```

(Slayttaki örnek ad ve e-posta değerleri burada genel değerlerle değiştirildi.)

SQL hazır bekler; uygulama `cursor.execute` ile sorguyu ve parametreleri verir. Değerler sunucuya komuttan ayrı gider ve kütüphanenin kaçış (escape) yapmasına gerek kalmaz.

- **Birinci fayda:** güvenilmeyen veriyi uygulamanın temizlemesi gerekmez; veritabanı tarafı parametrelerin doğruluğunu merkezi olarak denetler.
- **İkinci fayda:** parametreli sorgular daha hızlıdır. Giriş ya da fiyat gösterme gibi sorgular sürekli çalışır; sunucu sorgu planını önbelleğe aldığı için bu SQL'i nasıl çalıştıracağını bilir. Hocaya göre arada ciddi bir hız farkı vardır.

ORM'de bir sınıf (ör. `id`, `name`, `email` alanlarıyla) tanımlanır; ORM sorguyu bu sınıf üzerinden alır, arka planda parametreli SQL ile çalıştırır ve sonucu döndürür. Hocaya göre SQL enjeksiyonuyla başka türlü baş etmek mümkün değildir.

## 8. Cross-Site Scripting (XSS)

### 8.1 Tanım ve CSRF'den farkı

Hoca, CSRF ile XSS'in adlarında "cross" geçtiği için benzer göründüğünü ama farklı şeyler olduğunu belirtti. Komut ya da SQL enjeksiyonunda enjekte edilen kod sunucuda çalışır. XSS'te ise gönderilen kötü niyetli kod tarayıcıda çalışır. Slayttaki tanıma göre saldırı, uygulama güvenilmeyen veriyi uygun doğrulama ya da temizleme yapmadan bir web tarayıcısına gönderdiğinde gerçekleşir.

> **Ek bilgi (derste anlatılmadı):** Kısaltma "CSS" yerine "XSS" olarak kullanılır, çünkü CSS Cascading Style Sheets için kullanılır. Hoca da bunu kısaca belirtti.

### 8.2 Arama sayfası örneği

Google'daki standart arama alanı örnek alınır: `google.com/search?q=...`. Arama `GET` ile gelir, çünkü sorgu adresin yanında görünür. Arka tarafın PHP ile yazıldığı varsayılır; kod `GET` değişkenlerinden `q`'yu alır ve kullanıcıya "Results for ..." diye geri yazar. Kullanıcı `q=apple` girerse sayfada "Results for apple" görünür.

<!-- BELİRSİZ: Bu slaytın karesi yok; PHP satırı altyazıda "echo $getq" diye geçiyor, büyük olasılıkla echo $_GET["q"] biçimindedir. -->

Kullanıcı bu alana `<script>alert("hello")</script>` girerse tarayıcıya "Results for" ve ardından bu betik döner. JavaScript'in kötü yanlarından biri, sayfanın her yeri dinamik olabileceği için `script` etiketinin sayfanın her yerinde kullanılabilmesidir. Tarayıcı `script`'i gördüğü anda onu ekranda gösterilecek bir metin olarak değil, JavaScript olarak yorumlar ve "hello" yazan bir uyarı penceresi açılır. Girdi denetlenmeden, içeriğine bakılmadan kullanıcıya geri döndürülmüştür; girdi bir betikle de, adres çubuğundan doğrudan da gönderilmiş olabilir.

Betiğin içine `window.open` ile saldırganın adresine `cookie=` ve `document.cookie` eklenirse kullanıcının yerel cookie'leri saldırgana aktarılır; bu, derste daha önce görülen cookie hırsızlığıdır.

### 8.3 Reflected ve stored XSS

Slayta göre XSS açığı, saldırganın bir web uygulamasının ürettiği sayfalara betik kodu enjekte edebildiği durumdur ve iki türü vardır (ekrandan, 01:05:00):

- **Reflected XSS:** saldırı betiği, kurbanın sitesinden gelen bir sayfanın parçası olarak kullanıcıya geri yansıtılır. Uygulama gelen girdiyi işler, ama temizliğine bakmadan geri gönderir. Yukarıdaki arama örneği budur.
- **Stored XSS:** saldırgan kötü niyetli kodu web uygulamasının yönettiği bir kaynakta, ör. veritabanında saklar. Uygulama sayfayı dinamik oluştururken veritabanındaki bu alanı sayfaya koyar ve tarayıcıya gönderir.

### 8.4 Örnekler

- **PayPal:** PayPal kullanıcılarına "hesap bilgilerinizde sorun var, sizin olduğunuzdan emin olmamız gerekiyor" diye e-posta gönderilir. Gönderilen sayfa gerçek, meşru PayPal sitesidir. Ancak araya konan kod ziyaretçileri başka bir sayfaya yönlendirir ve şifrenin ya da kredi kartı bilgisinin yeniden girilmesini ister. Bu bir oltalama (phishing) saldırısıdır ve pek çok kullanıcının hassas ödeme bilgisi çalınmıştır.
- **Forumlar:** Stored XSS'in sevilen hedefleri bülten panoları ve forumlardır (ör. phpBB). Örneğin forum yazılımında SQL enjeksiyonuna açık bir taraf varsa saldırgan veritabanına girer, sayfanın dinamik oluşturulmasında kullanılan alanlardan birini betik içerecek şekilde günceller. Artık sayfayı açan herkes, web sunucusunun oluşturup gönderdiği kötü hâliyle karşılaşır.
- **Samy solucanı:** Stored XSS'in en önemli örneklerinden biridir. MySpace'te yaklaşık 20 saatte 1 milyon kullanıcıya yayılmıştır. Herkesin profil sayfasında "but most of all, Samy is my hero" yazısını gösterir ve saldırgana arkadaşlık isteği gönderir; hocanın deyişiyle saldırgan 20 saatte 1 milyon arkadaş edinmiştir. MySpace gönderilerdeki HTML alanlarında `script`, `body`, `onclick`, `href`, `javascript` gibi akla gelebilecek her şeyi filtrelediğini düşünüyordu, ancak CSS (Cascading Style Sheets) alanlarında bunu yapmayı unutmuştu ve JavaScript bu alana yerleştirildi.

### 8.5 Filtreleme çok zordur

XSS'e karşı en temel önlem kötü niyetli etiketleri filtrelemektir. Bütün başlıklar, cookie'ler, sorgu dizeleri (query string) ve form alanları temizlikten geçirilmelidir. Ancak bir girdinin saldırı olup olmadığını analiz etmek çok zordur. Slayttaki maddeler (ekrandan, 01:10:00):

- JavaScript'i çağırmanın ve içeriği kaçışlamanın çok sayıda yolu vardır.
- URI şeması: `<img src="javascript:alert(document.cookie);">`
- `on{event}` olay işleyicileri: `onSubmit`, `onError`, `onSyncRestored`, ... (yaklaşık 105 tane).
- Samy solucanı: CSS.
- İçeriği kodlamanın çok fazla yolu vardır. Google'ın XSS filtresini atlatan girdi:

```text
<IMG SRC=&#0000106&#0000097&#0000118&#0000097&#0000115&#0000099&#0000114
&#0000105&#0000112&#0000116&#0000058&#0000097&#0000108&#0000101&#0000114
&#0000116&#0000040&#0000039&#0000088&#0000083&#0000083&#0000039&#0000041>
```

Bu, yukarıdaki `img src="javascript:..."` satırının kodlanmış hâlidir ve fark edilene kadar Google'ın XSS filtresinden geçiyordu. Ajan dizeyi python ile çözdü: her `&#0000NNN` bir karakterdir ve sonuç `javascript:alert('XSS')` olur (ör. `106 → j`, `97 → a`, `58 → :`).

> **Ders sonrası not:** Hoca bu gösterimi "RGB renklerini kodlar gibi oktal form" diye anlattı. Doğrusu, bunlar ondalık (decimal) HTML karakter referanslarıdır: `&#0000106` ondalık 106, yani `j` karakteridir. Oktal okunsaydı aynı karakterleri vermezdi.

Olay işleyiciler (`onSubmit`, `onError`, pencere açma ve kapama olayları vb.) yüzden fazladır ve kod bunların herhangi birine, ayrıca CSS'teki her türlü alt alana gömülebilir. Bu yüzden filtrelemeyi kendimiz yazmamalıyız.

> **Hocanın vurgusu:** Filtreleme yaptığını söyleyen platformlara (ör. bir yayın ve blog platformu olan WordPress) da gözü kapalı güvenilmemelidir. Uç kullanıcı bunu yapamaz, ama bilgisayar mühendisi olarak bir web çatısı "ben bunu yapıyorum" diyorsa ona şüpheyle yaklaşıp uç durumları test etmeli, gerekirse nasıl yaptığını görmek için kaynak koduna bakmalısınız.

Hoca örnek olarak WordPress 5.1'de 26 Mart 2019'da ortaya çıkan bir stored XSS açığını gösterdi.

## 9. Content Security Policy ve Subresource Integrity

### 9.1 Hangi JavaScript'e güvenilecek?

Sorunun özü JavaScript çalıştırmadadır. JavaScript, `div` gibi etiketlerin ya da CSS'in içine satır içi (inline) gömülerek çalıştırılabileceği gibi açıkça dosya olarak da eklenebilir. O zaman hangi JavaScript'e güvenileceği sorusu doğar. Örneğin bir bankacılık uygulamasında güzel ekranlar için Bootstrap gibi bir kütüphane kullanmak istersiniz ve onun JavaScript'ini başka bir sunucudan alırsınız; o sunucu ele geçirilirse ne olur?

### 9.2 Content Security Policy (CSP)

CSP burada devreye girer. Hocanın anlattığı iki politika:

- `default-src 'self'`: sayfanın kaynakları yalnız sayfayı barındıran sunucudan alınabilir. Satır içi betikler çalıştırılmaz, satır içi stiller işlenmez; hepsinin ayrı dosya olarak eklenmiş olması gerekir. Arama örneğindeki gibi sayfanın ortasında birden `script` ile başlayan bir içerik varsa tarayıcı onu çalıştırmaz.
- İkinci politika: ilk kural öncekiyle aynıdır; resimler her yerden alınabilir; betikler yalnız jQuery'nin CDN'inden alınabilir; satır içi betik ve stiller yine çalıştırılmaz.

<!-- BELİRSİZ: CSP slaytlarının karesi yok; yönergelerin tam yazımı (ör. img-src *, script-src ile verilen alan adı) ekrandan doğrulanamadı. Altyazıda alan adı "cdn cquery.com" diye geçiyor. -->

### 9.3 Subresource Integrity (SRI)

Betik dışarıdan (ör. `code.jquery.com`'dan) kaynak olarak eklendiğinde, birisi o sunucuya saldırıp betiği değiştirirse ne olur? Hoca bunun gerçekleştiğini, 2013'te Bootstrap'in ele geçirildiğini anlattı: Hocanın aktarımına göre projeden ayrılan bir mühendisin hesabı zamanında kapatılmamış, saldırganlar bu hesabı ele geçirip Bootstrap JavaScript'ini XSS'e yol açacak şekilde değiştirmiştir.

<!-- BELİRSİZ: Olayın yılı ve ayrıntıları altyazıdan doğrulanamadı; slayt karesi yok. -->

Hocaya göre bunun tek çözümü Subresource Integrity'dir (altyazıda "SAP Resource Integrity" diye bozulmuş). Alt kaynak (subresource), sayfanın dışarıdan yüklediği bir JavaScript kütüphanesi gibi bir kaynaktır. Bunun bütünlüğü bir özet (hash) değeriyle belirtilir (ekrandan, 01:15:00):

```html
<script
  src="https://code.jquery.com/jquery-3.4.0.min.js"
  integrity="sha256-BJeo0qm959uMBGb65z40ejJYGSgR1fNKwOg="
/>
```

Özet değeri, sayfayı barındıran sunucudan gelen `integrity` alanındadır; betik ise `code.jquery.com`'dan gelir. Tarayıcı `code.jquery.com`'dan gelen `jquery-3.4.0.min.js` dosyasının güvenli özetini hesaplar ve `integrity` alanındaki değerle karşılaştırır. İkisi eşitse dosya bozulmamıştır ve sunucunun kullanılmasını öngördüğü betiktir. Kriptografik özet fonksiyonları tek bir bit değişse bile sonucu değiştiren yöntemlere dayandığı için bu denetime güvenilebilir.

> **Ek bilgi (derste anlatılmadı):** `integrity` değeri, özet algoritmasının adı (`sha256`, `sha384` ya da `sha512`) ve ardından özetin base64 kodlamasıdır. Özet eşleşmezse tarayıcı betiği hiç çalıştırmaz.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00; derste sözlü, 00:14:47): Kullanıcı `cs155.stanford.edu`'dan `session=abc`, `dabo.stanford.edu`'dan `session=def; Domain=stanford.edu` cookie'lerini almıştır. `cs155.stanford.edu`'ya `POST /submit` gönderirken hangi cookie'ler gönderilir ve sorun nedir?

> **Çözüm (derste verilen):** İki cookie de domain ve path kuralına uyduğu için ikisi de gönderilebilir. `session=def` kullanıcıya ait değildir; kullanılırsa kullanıcı kendisi olarak değil, o oturumun sahibi olarak giriş yapmış gibi görünür. Bu bir cookie tabanlı saldırıdır.

**Soru 2** (ekrandan, 00:30:00; derste sözlü, 00:31:01): `bank.com`'a gelen bir isteğin `Referer` başlığı boşsa bu istek kabul edilmeli mi?

> **Çözüm (derste verilen):** Boş `Referer`, kullanıcının adresi adres çubuğuna kendisi yazmasıyla da oluşur; bu yüzden yalnız Referer'e bakarak iyi mi kötü mü olduğuna karar verilemez. Karar için gizli token doğrulamasından yararlanılır.

**Soru 3** (ekrandan, 00:35:00): Kullanıcının erişebildiği ama saldırganın erişemediği bir CSRF token'ı nasıl üretilir?

> **Çözüm (derste verilen):** Formda statik token kullanmak yanlıştır, çünkü saldırgan transfer sayfasını kendisi ayrıca (out of band) yükleyip token'ın adını ve değerini öğrenebilir. Oturuma özgü token sayfanın parçası olarak gönderilmelidir; saldırgan SOP yüzünden sayfanın içeriğini okuyamaz. Token sayfa her yeniden yüklendiğinde yeniden üretilmelidir.

**Soru 4** (ekrandan, 00:55:00; derste sözlü, 00:54:56): Giriş sorgusu `SELECT id FROM users WHERE uid = '$u' AND pwd = '$p'` olan bir sistemde, kullanıcının kim olduğunu bilmeden giriş yapmak için kullanıcı adı alanına ne yazılır?

> **Çözüm (derste verilen):** `' or 1=1 --` yazılır. Sorgu `SELECT id FROM users WHERE uid = '' or 1=1 -- AND pwd...` olur. `1=1` her zaman doğru olduğu için koşul her satır için doğrudur, `--` şifre kısmını açıklamaya çevirir; sonuç kümesi boş olmaz ve giriş başarılı sayılır.

## Dersin Toparlaması

Ders, önceki derste kurulan SOP, CORS ve cookie kapsamı bilgisinin üzerine web uygulamalarına yönelik başlıca saldırıları yerleştirdi. Cookie'ler web'in durumsuz yapısında oturum sürekliliğini sağlar, ama JavaScript ile çalınabilir ya da ağda açığa çıkabilir; `HttpOnly` ve `Secure` bayrakları bu riskleri azaltır. Cookie'nin ele geçirilip kötüye kullanılması session hijacking'dir ve CSRF bunun en tipik biçimidir: kullanıcının haberi olmadan, onun cookie'siyle yan etkili istekler gönderilir. Bu yüzden cookie tek başına kimlik doğrulama için yeterli değildir ve Referer doğrulama, oturuma özgü gizli token, özel HTTP başlığı ve SameSite cookie birlikte kullanılmalıdır. Ev yönlendiricisi örneği, cookie olmadan da bir girişin yan etki olabileceğini gösterdi.

Dersin ikinci yarısı enjeksiyon saldırılarına ayrıldı. Komut ve SQL enjeksiyonunda kullanıcı girdisi denetlenmeden bir komuta ya da sorguya eklendiği için saldırganın kodu sunucuda çalışır; SQL'de çözüm parametreli sorgu ya da ORM'dir. XSS'te ise girdi denetlenmeden tarayıcıya geri döner ve saldırganın kodu tarayıcıda çalışır. Filtreleme çok zor olduğu için CSP ile hangi kaynakların yüklenebileceği sınırlanır ve SRI ile dışarıdan yüklenen betiklerin bütünlüğü özet değeriyle doğrulanır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
