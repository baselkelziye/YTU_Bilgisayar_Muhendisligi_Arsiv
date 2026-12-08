# Ders 6 Çalışma Özeti: Web Güvenlik Modeli: HTTP, Çerezler ve Aynı Köken Politikası (SOP)

## Genel Konular

- İşletim sistemi güvenliğinden web güvenliğine geçiş
  - Önceki haftalarda görülen en az yetki ilkesi, yetki ayrımı, izolasyon, bölmeleme ve erişim kontrolü kavramları bu derste web dünyasına uyarlanır.
  - Tarayıcı bugün neredeyse standart kullanıcı arayüzüdür; çok kullanıcılı uygulamalar da web servisi olarak sunucularda yayınlanır. Bu yüzden hem istemci (tarayıcı) hem sunucu tarafı güvenlik açısından incelenmelidir.
  - Web protokolleri üzerine kurulu uygulamalar da (ör. görüntülü konferans uygulamaları) aynı ilkelerden etkilenir.
- Web güvenliğinin hedefleri
  - Erişilen site kullanıcıdan bilgi çalmamalı, cihaza zararlı program yüklememeli, kamera ve mikrofon gibi donanımlara izinsiz erişmemeli.
  - Aynı tarayıcıda açık olan siteler birbirinin çalışmasını etkilememeli, birbirinden hassas veri almamalı, kurallar dışında birbirine veri göndermemeli.
- Saldırı modelleri (ekrandan, 00:15:00)
  - Kötü niyetli web sitesi (Malicious Website): kullanıcı bilerek ya da sosyal mühendislikle doğrudan saldırganın sitesine gider.
  - Kötü niyetli dış kaynak (Malicious External Resource): düzgün sitenin kontrolü ele geçirilmiş ya da sitede (ör. bir forumda) zararlı bağlantı, betik veya çalıştırılabilir dosya bulunur.
  - Ağ saldırganı (Network Attacker): tarayıcı ile sunucu arasındaki trafiği dinler, kopyalar, değiştirir; ör. yönlendiriciyi ele geçirir ya da DNS zehirlemesi yapar.
  - Kötü amaçlı yazılım saldırganı (Malware Attacker): bütün önlemlere rağmen zararlı kod tarayıcıya ulaşıp sandbox ve izolasyonu aşarak çalışmaya başlar.
- HTTP protokolü
  - 1989'da CERN'de fizik çalışmalarının araştırmacılarla hızlı paylaşılması için tasarlandı; o dönemin FTP ve Gopher protokollerinin eksiklerini gidermeyi amaçladı.
  - ASCII metin tabanlıdır ve özgün hâliyle durumsuzdur (stateless): her şey bir istek ve ona karşılık gelen bir yanıttan oluşur, istek-yanıt çiftleri birbiriyle ilişkilendirilmez.
  - URL bileşenleri: şema (scheme), alan adı (domain), port, yol (path), sorgu dizgisi (query string) ve parça kimliği (fragment ID).
- HTTP isteğinin ve yanıtının yapısı (ekrandan, 00:20:00)
  - İstek: ilk satırda metot, yol ve sürüm (`GET /index.html HTTP/1.1`); ardından başlıklar (`Accept`, `Accept-Language`, `Connection: Keep-Alive`, `User-Agent`, `Host`, `Referer`); en altta gövde (GET için boş).
  - Yanıt: durum kodu (ör. `200 OK`), tarih, sunucu, içerik türü (`text/html`), içerik uzunluğu ve gövdede HTML.
  - Durum kodu sınıfları: 1xx, 2xx (başarılı), 3xx (yönlendirme), 4xx ve 5xx (hatalar).
- HTTP metotları (ekrandan, 00:25:00)
  - GET kaynağı olduğu gibi alır, gövde kabul etmez; POST yük (payload) ile yeni kaynak oluşturur; PUT hedef kaynağı yükle değiştirir; PATCH kaynağın bir kısmını günceller; DELETE kaynağı siler.
- Sayfanın yüklenmesi, dış kaynaklar ve çerçeveler
  - Tarayıcı önce `GET /index.html` yapar, gelen HTML'i ayrıştırır ve içindeki resim, CSS, betik, iframe gibi her kaynak için ek istekler üretir.
  - Resimler gibi kaynakların hangi alan adından yükleneceğine bir kısıt yoktur (ekrandan, 00:30:00).
  - Frame katı ve sabit boyutlu görünür bir bölgedir; iframe (inline frame) sayfa içinde gömülü, taşınabilir, hatta görünmez yapılabilen çerçevedir. Çerçeveler iç içe yüklenebildiği için ana site neyin yüklendiğinin denetimini kaybedebilir.
- Statik içerikten JavaScript'e
  - Önce statik HTML, sonra sunucuda süreç çalıştırıp çıktısını gönderen CGI (Common Gateway Interface) ile dinamik içerik geldi; tarayıcı yalnız görüntülüyordu.
  - Ardından tarayıcılar sunucudan gelen JavaScript betiklerini yorumlayıp çalıştırmaya başladı (ekrandan, 00:35:00). JavaScript ek HTTP istekleri yapabilir, sayfayı değiştirebilir, tarayıcı verisini ve yerel donanımı okuyabilir.
  - Belge Nesne Modeli (DOM): sayfa, en tepede `document`, altında `html`, onun altında `head` ve `body` olan bir ağaçtır. DOM'u statik içerik, sunucuda dinamik üretilen içerik ya da tarayıcıda çalışan JavaScript şekillendirir.
  - Günümüz tarayıcısı bir çalışma ortamı (runtime environment) sunar; bu ortamın en etkin aktörü JavaScript'tir.
- HTTP/2 (ekrandan, 00:40:00)
  - 2015'te yayımlandı, Google'ın SPDY protokolüne dayanır, uygulamaların yapısını değiştirmez; değişiklikler çoğunlukla başarımla ilgilidir.
  - Birden çok nesne için istekleri ardışık beklemeden gönderme (pipelining), tek TCP bağlantısı üzerinde çoğullama (multiplexing), başlık sıkıştırma ve sunucu itmesi (server push).
- Çerezler (cookies) ve oturum
  - HTTP'yi durumlu (stateful) hâle getirmek, yani oturum (session) kurmak için çerez kullanılır.
  - Çerez, sunucunun tarayıcıya gönderdiği küçük veri parçasıdır; tarayıcı bunu saklayıp aynı siteye sonraki isteklerde geri gönderebilir (ekrandan, 00:45:00).
  - Kullanım amaçları: oturum yönetimi (giriş, alışveriş sepeti, oyun skoru), kişiselleştirme (tercihler, tema) ve izleme (kullanıcı davranışının kaydı, reklam).
  - Çerez başlıkta taşınır (`Set-Cookie: ad=değer`), gövdede değil; bu yüzden içerik uzunluğu değişmez.
  - Giriş oturumu örneği (ekrandan, 00:50:00): giriş formu alınır, kullanıcı adı ve parola POST ile gönderilir, sunucu `session` adlı çerezi döndürür, sonraki her istekte bu çerez kendiliğinden gönderilir.
- Aynı Köken Politikası (Same Origin Policy, SOP)
  - Web'de işletim sistemindeki "kullanıcı" kimliğinin karşılığı origin'dir: şema + alan adı + port. İçeriği gönderen alan adı o içeriğin "sahibi" ve çalışırken "kullanıcısı" sayılır.
  - Unix modeliyle eşleme: özneler (subject) origin'ler, nesneler (object) DOM ve depolama, erişim işlemleri DOM'u okuma/değiştirme ve donanıma erişimdir.
  - Amaç: farklı origin'lerden gelen içerikleri birbirinden izole etmek (gizlilik ve bütünlük).
  - Her pencere (window) ve çerçevenin bir origin'i vardır; bir origin başka origin'in nesnelerine erişemez (ekrandan, 01:00:00).
  - Aynı origin'den gelen sekmeler birbirinin içeriğine ve çerezlerine erişebilir, BroadcastChannel API ile yayıncı-abone biçiminde haberleşebilir.
  - Farklı origin'li ebeveyn-çocuk pencere/çerçeveler yalnız iki taraf istekliyse `postMessage` ve dinleyici ile mesajlaşabilir.
- SOP'nin HTTP yanıtlarına uygulanması
  - Sayfa başka origin'e istek yapabilir; SOP isteği engellemez, yanıtın JavaScript ile incelenmesini engeller (ekrandan, 01:05:00).
  - Resim: görüntülenir, boyutu ve yüklenip yüklenmediği öğrenilebilir, pikselleri okunamaz. CSS ve fontlar yüklenip kullanılabilir. Çerçevenin yüklenip yüklenmediği bilinemez.
  - Betikler başka origin'den yüklenebilir, içerikleri görülmez ama fonksiyonları çağrılabilir. Kritik nokta: betik, nereden geldiğinden bağımsız olarak onu yükleyen sayfanın origin'iyle çalışır.
- Alan adı gevşetme (domain relaxation)
  - `document.domain` bir üst alan adına ayarlanarak alt alan adlarıyla haberleşme sağlanır (ekrandan, 01:10:00): `cdn.facebook.com` çerçevesi `document.domain = facebook.com` yapar.
  - `a.domain.com` kendini `domain.com` yapabilir; `.com` ya da `.co.uk` gibi bir üst düzeye çıkamaz.
  - Haberleşme için iki tarafın da `document.domain` değerini aynı değere ayarlaması gerekir; yoksa bir alt alan adı (ör. ders sitesi) üst alan adının yetkisiyle çalışarak yetki yükseltmesi yapabilir.
- XMLHttpRequest ve CORS (ekrandan, 01:15:00)
  - Hedef origin izin vermedikçe farklı origin'e istek yapılamaz; yanıt yalnız aynı origin'denyse ya da hedef izin verdiyse okunabilir.
  - Kararı sunucu `Access-Control-Allow-Origin` başlığıyla verir; kuralı uygulayan referans monitörü tarayıcıdır.
  - Ön uçuş denetimi (pre-flight): tarayıcı pahalı bir isteği göndermeden önce `OPTIONS` ile izin sorar; izin varsa (belirli origin ya da `*`) asıl isteği gönderir, yoksa hata döndürür. Bu, yetkisiz isteklerle sunucuyu yorma (DoS) riskini azaltır.
  - Okuyamamak saldırı olmadığı anlamına gelmez (ekrandan, 01:20:00): basit GET istekleri ön uçuşsuz gider.
- Çerezlerin kapsamı ve güvenlik bayrakları
  - Çerez kapsamı domain ve path ile belirlenir; tarayıcı bir isteğe, domain'i istek host'unun soneki ve path'i istek yolunun öneki olan bütün çerezleri ekler.
  - Site kapsamı kendi alan adının bir üst alan adına ve yolunun bir önekine ayarlayabilir, daha özel bir alt alana ayarlayamaz (ekrandan, 01:25:00).
  - Domain verilmemiş çerez yalnız onu gönderen sunucuya geri gönderilir.
  - HttpOnly: çerez JavaScript'ten okunamaz, yalnız HTTP başlığında taşınır.
  - Secure: çerez yalnız HTTPS üzerinden gönderilir; ağ saldırganının kullanıcıyı HTTP'ye yönlendirip çerezi ele geçirmesini önler (ekrandan, 01:30:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Parametre aktarılan ya da sunucu durumunu değiştiren isteklerde asla GET kullanılmamalı
  - GET okuma işlemine karşılık gelir, sunucuda durum değişikliği yapmamalıdır. Durum değiştiren işler POST (ya da uygun olan PUT/PATCH/DELETE) ile yapılmalıdır.
- Çerez ele geçirilirse kullanıcı adı ve parola gerekmez
  - Kimlik doğrulama sonrası verilen geçerli bir çerezi elinde tutan kişi sunucuya o kullanıcıymış gibi görünür.
  - Çerezler gönderimine izin verildiyse kritere uyan bütün çerezler her zaman gönderilir, seçerek gönderilmez.
- Betikler yükleyen sayfanın origin'iyle çalışır
  - Başka bir kaynaktan (ör. bir kütüphane sunucusundan) yüklenen betik kötü niyetliyse, bankanın origin'iyle çalışıp çerezlere ve hesap bilgilerine erişebilir.
  - Aynı sorun bankanın sayfasına konan analitik betikler için de geçerlidir; çözüm HttpOnly çerezlerdir.
- SOP istek yapmayı değil yanıtın okunmasını engeller
  - İstek sunucuya ulaşır; tarayıcı yalnız yanıtın betiğe verilmesini engeller.
- CORS kuralını sunucu verir, tarayıcı uygular
  - Referans monitörü tarayıcıda olduğu için tarayıcının bütünlüğü kritik önem taşır.
- Açık ağlarda dikkat
  - Halka açık kablosuz ağlar ve internet kafeler gibi ortamlar ağ saldırganı senaryosu için uygundur; Secure olmayan çerezler buralarda kolayca ele geçirilir.

## Kısa Tekrar Notları

- Dört saldırı modeli: kötü niyetli site, kötü niyetli dış kaynak, ağ saldırganı, kötü amaçlı yazılım saldırganı.
- HTTP metin tabanlı ve durumsuzdur; oturum çerezlerle kurulur.
- İstek = metot + yol + sürüm, başlıklar, gövde (GET'te boş).
- GET okur, POST oluşturur, PUT değiştirir, PATCH kısmen günceller, DELETE siler.
- HTTP/2: pipelining, tek TCP bağlantısında çoğullama, başlık sıkıştırma, sunucu itmesi.
- Origin = şema + alan adı + port; web'de "kullanıcı" kimliği origin'dir.
- SOP: farklı origin'ler birbirinin DOM'una ve çerezlerine erişemez; istek yapılabilir, yanıt okunamaz.
- Başka origin'den yüklenen betik, yükleyen sayfanın origin'iyle çalışır.
- `document.domain` yalnız bir üst alan adına gevşetilebilir; iki taraf da aynı değeri ayarlamalıdır.
- CORS: `Access-Control-Allow-Origin` başlığı, `OPTIONS` ile ön uçuş denetimi.
- Çerez gönderimi: domain soneki ve path öneki eşleşmesi.
- HttpOnly: JavaScript okuyamaz. Secure: yalnız HTTPS.

## Detaylı Açıklamalar

- **Web güvenliği neden işletim sistemi güvenliğinin devamıdır?** İşletim sisteminde bir süreç, onu çalıştıran kullanıcının yetkileriyle çalışır. Tarayıcıda ise sitelerin içeriğini gönderen sunucular yerel kullanıcıyı tanımaz; yerelde hangi hesapla oturum açıldığının web erişiminde anlamı yoktur. Bu yüzden web'de erişim kontrolü için başka bir kimlik gerekir: origin. Bir içeriği gönderen alan adı o içeriğin sahibidir ve içerik çalışırken bu alan adı "kullanıcı" gibi düşünülür. Bu, uygulama düzeyindeki kullanıcı adı-parola doğrulamasıyla karıştırılmamalıdır; burada söz konusu olan, tarayıcının isteklerini kabul ya da reddederken kullandığı güvenlik kimliğidir.
- **HTTP isteği örneği (ekrandan, 00:20:00).** Slayttaki istek şöyledir:

  ```text
  GET /index.html HTTP/1.1
  Accept: image/gif, image/x-bitmap, image/jpeg, */*
  Accept-Language: en
  Connection: Keep-Alive
  User-Agent: Mozilla/1.22 (compatible; MSIE 2.0; Windows 95)
  Host: www.example.com
  Referer: http://www.google.com?q=dingbats
  ```

  `Accept` başlığında özelden genele bir filtre vardır: resim olarak yalnız gif, x-bitmap ve jpeg; diğer türlerde her şey kabul edilir. `Accept-Language` gibi başlıklar katı değildir; sunucu elindeki başka dildeki içeriği de döndürebilir. `Connection: Keep-Alive` bağlantının açık tutulmasını ister. `Referer` istemciyi bu sayfaya kimin yönlendirdiğini (burada bir arama sonucunu) gösterir. GET isteğinin gövdesi boştur.
- **Çerezle oturum.** Sunucu yanıt başlığına `Set-Cookie` ile çerezler koyar (ör. bir izleme kimliği ve bir kullanıcı kimliği). Tarayıcı aynı sunucuya sonraki isteklerinde o sunucudan aldığı ve kritere uyan bütün çerezleri geri gönderir. Giriş örneğinde (ekrandan, 00:50:00) önce çerezsiz `GET /loginform` yapılır, sonra kullanıcı adı ve parola ile `POST /login` gönderilir; sunucu `session: e82a7b92` çerezini döndürür. Bundan sonra `GET /account` ve `GET /img/user.jpg` istekleri bu çerezi kendiliğinden taşır, yeniden kimlik doğrulama gerekmez. Bu kolaylık aynı zamanda risktir: çerezi ele geçiren kişi parolayı bilmeden kullanıcı adına işlem yapabilir.
- **Büyük haber sitelerinde çerez ve kaynak sayısı.** Bir haber sitesinde yüzlerce dış kaynağın (API, reklam, analitik, kütüphane, yerel betik) birçok alan adından ve ülkeden yüklendiği, ziyaretçiye onlarca çerez gönderildiği gösterildi. Bu sayılar sitenin neyi yüklediğini tam bilemeyeceğini ve çerezlerin her istekte başlıkta gittiği için başlık sıkıştırmanın önemini gösterir. <!-- BELİRSİZ: Slayttaki sayılar (yaklaşık 540 kaynak, 270 API, 8 ülke, 51 çerez; diğer sitede 361 kaynak) altyazıdan alındı, kare yok. -->
- **SOP örnekleri.** `attacker.com` bir sekmede, `bank.com` başka bir sekmede açıksa `attacker.com` banka sekmesinin içeriğini okuyamaz, değiştiremez, bankanın çerezlerine erişemez, hatta o sekmenin açık olduğunu bile anlayamaz. `attacker.com` kendi sayfasında `bank.com`'dan iki çerçeve yükleyebilir, çünkü çerçeveyi başlatmak serbesttir; ama çerçevelerin içeriğini, çerezlerini ve yüklemenin sonucunu göremez. `attacker.com` sayfasına `<img src="https://bank.com/img/usr.jpg">` konursa istek bankaya çerezlerle birlikte gider ve resim ekranda görünür, fakat JavaScript resmin piksellerini okuyamaz (ekrandan, 01:05:00).
- **Betik yükleme tehlikesi.** `bank.com` kendi sunucusundan betik yüklediğinde sorun yoktur. Betiği dış bir kütüphane sunucusundan yüklerse bu betik `bank.com` origin'iyle çalışır; kütüphanede kötü niyetli kod varsa bankanın çerezlerine ve hesap bilgilerine erişip başka yere aktarabilir.
- **Alan adı gevşetme ve yetki yükseltme.** `facebook.com` sayfası `cdn.facebook.com`'dan bir çerçeve yükler. SOP'ye göre bu ikisi farklı origin'dir ve haberleşemez. Çerçevedeki betik `document.domain = facebook.com` yazınca (ekrandan, 01:10:00) iki taraf aynı origin'den çalışır. Ancak yalnız bir tarafın ayarlaması tehlikelidir: bir ders sitesi alt alan adı (ör. `cs155.stanford.edu`) bir üniversite çerçevesi açıp onun alan adına geçerse, ders sitesinin betiği üniversite ana alanındaki giriş bilgilerini çalabilir. Bu yüzden haberleşme ancak iki taraf da `document.domain` değerini aynı değere ayarlayabiliyorsa mümkün olur.
- **CORS ve ön uçuş.** `app.c.com` üzerindeki uygulama JavaScript ile POST yapmak istediğinde tarayıcı önce `OPTIONS` isteği gönderir. Sunucu `Access-Control-Allow-Origin: http://app.c.com` ya da `*` derse tarayıcı asıl POST'u gönderir; yalnız `www.c.com` derse tarayıcı hata döndürür. Bu denetim sunucuya pahalı bir iş yaptırmadan yapılır. Ekrandaki örnekte (ekrandan, 01:20:00) `attacker.com` origin'li sayfadaki `$.ajax` çağrısı `http://bank.com/transfer?fromAccount=X&toAccount=Y&amount=1000` adresine GET yapar; banka yanıtında `Access-Control-Allow-Origin: https://bank.com` başlığı olduğu için tarayıcı saldırgan betiğe hata döndürür.
  - Ders sonrası not: Hoca saldırganın isteğinin "geri çevrildiğini" söyledi. Slaytın başlığı ("!reading != !attack") büyük olasılıkla şunu anlatıyor: basit bir GET ön uçuşsuz gider, banka isteği işleyebilir; tarayıcı yalnız yanıtın okunmasını engeller. Bu yüzden durum değiştiren işlemler GET ile yapılmamalıdır.
- **Çerez gönderim tablosu.** Üç çerez vardır: cookie1 (domain `login.site.com`, path `/`), cookie2 (domain `site.com`, path `/`), cookie3 (domain `site.com`, path `/my/home`). `checkout.site.com` için yalnız cookie2; `login.site.com` için cookie1 ve cookie2; `login.site.com/my/home` için üçü; `site.com/account` için yalnız cookie2 gönderilir. Sonuçlar alan adı soneki ve yol öneki kuralıyla python'da kontrol edildi. <!-- BELİRSİZ: Tablo değerleri altyazıdan alındı; bu slaytın karesi yok. -->
- **Yol kapsamının zayıflığı.** `cs.stanford.edu/kullaniciA` çerezleri yol kuralına göre `cs.stanford.edu/kullaniciB` sayfasına gönderilmez. Ancak kullanıcı A'nın sayfası, kaynağı kullanıcı B'nin sayfası olan bir iframe oluşturup belgeye eklerse, aynı origin'den olduğu için bu iframe üzerinden B'nin çerezlerini okuyabilir. Aynı şekilde bankanın sayfasına konan bir analitik betiği bankanın kimlik doğrulama çerezine erişebilir. Çözüm HttpOnly çerezdir.
- **Secure bayrağı.** Banka çerezleri HttpOnly olsa bile, ağ saldırganı DNS zehirlemesiyle kullanıcıyı `http://bank.com`'a yönlendirirse tarayıcı bankanın bütün çerezlerini düz HTTP isteğine ekler ve saldırgan bunları alır. Saldırgan bankanın sertifika anahtarlarını bilmediği için kullanıcıyı geçerli bir HTTPS bağlantısına değil ancak HTTP'ye yönlendirebilir. Çerez Secure olarak ayarlanırsa yalnız HTTPS üzerinden gönderilir ve bu senaryo gerçekleşemez.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
