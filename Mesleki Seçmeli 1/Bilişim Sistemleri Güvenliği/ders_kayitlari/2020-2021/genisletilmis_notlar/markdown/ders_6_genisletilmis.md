# Ders 6 Genişletilmiş Notu: Web Güvenlik Modeli: HTTP, Çerezler ve Aynı Köken Politikası (SOP)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. İşletim sistemi güvenliğinden web güvenliğine
- 2. Web güvenliğinin hedefleri ve saldırı modelleri
- 3. HTTP protokolü: tarihçe, URL, istek ve yanıt
- 4. HTTP metotları
- 5. Sayfanın yüklenmesi, dış kaynaklar ve çerçeveler
- 6. JavaScript ve Belge Nesne Modeli (DOM)
- 7. HTTP/2
- 8. Çerezler ve oturum yönetimi
- 9. Aynı Köken Politikası (SOP)
- 10. SOP'yi gevşetmek: document.domain
- 11. JavaScript istekleri ve CORS
- 12. Çerezlerin kapsamı ve güvenlik bayrakları
- Örnek Sorular
- Dersin Toparlaması

## 1. İşletim sistemi güvenliğinden web güvenliğine

Önceki haftalarda işletim sistemi tarafındaki güvenlik modeli Unix/Linux ve Windows özelinde incelenmişti. Bu incelemede en az yetki ilkesi (Principle of Least Privilege), yetki ayrımı (Privilege Separation), izolasyon (Isolation) ve bölmeleme (Compartmentalization) kavramları, erişim kontrolü ve bilet/jeton/yetenek (ticket, token, capability) modeli ele alınmıştı. Bu derste aynı bakış açısı web güvenlik modeline uygulanır.

Bunun nedeni, tarayıcının bugün neredeyse standart kullanıcı arayüzü hâline gelmesidir. Uygulamaların kullanıcıyla etkileşimi büyük çoğunlukla tarayıcı üzerinden kurulur. Öte yandan birden çok kullanıcıya aynı anda hizmet vermesi gereken uygulamalar web servisi olarak gerçekleştirilip web sunucularında yayınlanır. Bu yüzden hem istemci (tarayıcı) hem sunucu tarafının güvenlik ayrıntıları bilinmelidir. Ders boyunca web modelinin kavramları işletim sisteminde öğrenilen kavramlarla eşleştirilir ve aralarındaki benzerlikler gösterilir.

Yalnız tarayıcıdan erişilen web siteleri değil, web protokolleri üzerine kurulu uygulamalar da bu konunun kapsamındadır. Hoca, dersin yapıldığı görüntülü konferans uygulamasının da web protokolünü kullandığını örnek verdi; bu tür uygulamaların güvenliği de aynı hedef ve ilkelere bağlıdır.

## 2. Web güvenliğinin hedefleri ve saldırı modelleri

### 2.1 Hedefler

Tarayıcıyla bugün çoğunlukla aynı anda birden fazla siteye erişilir. Tek siteye ya da birçok siteye erişilsin, şu kuralların sağlandığından emin olunmalıdır:

- Erişilen site kullanıcıdan bilgi çalmamalıdır.
- Kullanıcının cihazına (telefon, tablet ya da masaüstü) zararlı program yüklememelidir.
- Mahremiyeti zedeleyecek biçimde kamera, mikrofon gibi donanımlara erişmemelidir.
- Aynı tarayıcıda açık olan siteler birbirinin çalışmasını etkilememeli, birbirinden hassas veri almamalı ve kurallarla belirlenmiş senaryolar dışında birbirine veri göndermemelidir.

### 2.2 Dört saldırı modeli

Slaytta dört saldırı modeli dört kutu hâlinde gösterildi (ekrandan, 00:15:00):

- **Kötü niyetli web sitesi (Malicious Website):** Kullanıcı bilerek ya da sosyal mühendislik gibi bir yolla doğrudan saldırganın sitesine gider. Siteye bağlandıktan sonra kötü bir yer olduğu fark edilse bile tarayıcıdaki önlemler sayesinde bu sitenin diğer sekmelerdeki sitelere erişmesi ve onları etkilemesi engellenmelidir. Çerezler, kimlik doğrulama ve yetkilendirme jetonları gibi hassas bilgiler korunmalıdır. Site yerel dosyalara erişmemeli, onları şifrelememeli ya da başka yere aktarmamalıdır. Tarayıcı üzerinden yerel ağda hangi portların açık olduğunu tarayan bir port taraması yapması da engellenmelidir.
- **Kötü niyetli dış kaynak (Malicious External Resource):** Kullanıcı düzgün bir yere eriştiğini düşünür, ama saldırgan bu yerin denetimini ele geçirmiştir. Oraya kullanıcıyı kötü niyetli sitelere yönlendiren bağlantılar koymuş olabilir ya da içerikte doğrudan zararlı yazılım (malware) bulunabilir. Hoca örnek olarak bir kullanıcı forumunda bir soruna cevap ararken görülen bir bağlantıyı, kod parçasını, çalıştırılabilir dosyayı ya da betiği verdi. Güvenlik modeli bu dolaylı erişime karşı da koruma sağlamalıdır.
- **Ağ saldırganı (Network Attacker):** Saldırgan tamamen düzgün bir sunucu ile tamamen düzgün bir tarayıcı arasındaki trafiği dinleyebilir, kopyasını alabilir ya da değiştirebilir. Örneğin bir yönlendiriciyi ele geçirmiş olabilir ya da DNS zehirlemesi (DNS poisoning) yaparak DNS sorgularının sonucunda kullanıcının yanlış sitelere gitmesine yol açabilir.
- **Kötü amaçlı yazılım saldırganı (Malware Attacker):** Bütün önlemlere rağmen zararlı bir kod parçası tarayıcıya ulaşmış, önceki haftalarda görülen en az yetki, yetki ayrımı, sandbox ve izolasyon katmanlarını aşıp çalışmaya başlamıştır.

Bu dört modelin temelini oluşturan bilgiler görüldükten sonra, işletim sisteminde sandbox, izolasyon, sistem çağrılarının incelenip engellenmesi ve hücre yapısı nasıl kurulduysa web tarafında da benzer ilkeler uygulanacaktır. Bunun için önce HTTP protokolüne bakılır.

## 3. HTTP protokolü: tarihçe, URL, istek ve yanıt

### 3.1 Tarihçe ve durumsuzluk

HTTP çok eski ve ASCII üzerine kurulu bir protokoldür; bugün genişletilmiş ASCII ve Unicode'u da destekler. 1989'da CERN araştırma merkezinde, yapılan fizik çalışmalarının aynı alandaki araştırmacılara çok daha hızlı duyurulup paylaşılabilmesi için oluşturuldu. O dönemde yaygın olan FTP ve Gopher protokollerinin eksiklerini ve sıkıntılarını gidermek amaçlanıyordu.

Özgün protokol durumsuzdur (stateless). Alıcı ve verici aldıkları ve verdikleri mesajlar arasında ilişki kurmaz. Her şey bir istek (request) ve onun karşılığındaki bir yanıttan (response) oluşur; bu çiftler birbirleriyle eşleştirilmez. Sonradan protokole yapılan eklemelerle bu durum farklılaştırılmıştır (bkz. Bölüm 8).

### 3.2 URL'nin parçaları

HTTP ile erişilebilecek her kaynak için slaytta renkli parçalarla gösterilen bir URL vardır:

- **Şema (scheme):** Hangi yöntemle erişileceğini söyler. HTTP, bu URL yapısının uygulamalarından biridir.
- **Alan adı (domain):** Nereye erişileceğini söyler.
- **Port:** Erişilen makinede hangi süreçle konuşulacağını söyler.
- **Yol (path), sorgu dizgisi (query string) ve parça kimliği (fragment ID):** O sürece neye erişileceği bilgisinin nasıl verileceğini anlatır.

Hoca bunu uzaktaki bir makinede bir dosyayı adıyla açmaya benzetti. Ancak bu sıradan bir statik dosya değildir; parametrelerle "şu şekilde açılsın" ya da "içeriği bana şöyle dönüştürülerek gelsin" denebilen bir yapıdır.

> **Ders sonrası not:** Hoca URL'nin açılımını "Uniform Resource Location" diye söyledi; doğrusu büyük olasılıkla "Uniform Resource Locator" (Tekdüzen Kaynak Konum Belirleyicisi).

### 3.3 HTTP isteğinin anatomisi

İstek düz metin olarak gider ve üç parçadan oluşur (ekrandan, 00:20:00):

```text
GET /index.html HTTP/1.1                                   <- metot, yol, sürüm
Accept: image/gif, image/x-bitmap, image/jpeg, */*         <- başlıklar
Accept-Language: en
Connection: Keep-Alive
User-Agent: Mozilla/1.22 (compatible; MSIE 2.0; Windows 95)
Host: www.example.com
Referer: http://www.google.com?q=dingbats
                                                           <- gövde (boş)
```

İlk satırda metot (`GET`), istenen yol (`/index.html`) ve hangi kurallara uygun istendiği, yani protokol sürümü (`HTTP/1.1`) bulunur. Ardından başlıklar gelir:

- `Accept`: İstemcinin kabul edebileceği türler. Resim kategorisinde yalnız gif, x-bitmap ve jpeg kabul edilir; diğer kategorilerde her şey (`*/*`) kabul edilir. Örneğin png biçiminde bir resim varsa gönderilmemesi istenmiş olur. Hoca burada özelden genele giden bir filtreleme mantığı olduğunu vurguladı.
- `Accept-Language: en`: İngilizce içerik kabul edileceğini söyler. Bu başlıklar çok kısıtlayıcı değildir: sunucuda yalnız Almanca içerik varsa sunucu hizmeti geri çevirebileceği gibi elindekini de döndürebilir.
- `Connection: Keep-Alive`: Bağlantının tek bir istek-yanıttan sonra kapatılmamasını, açık tutulmasını sunucudan ister.
- `User-Agent`: İstemci kendini tanıtır; buradaki istemci Windows 95 üzerinde çalışan Internet Explorer 2.0'dır ve Mozilla 1.22 ile uyumlu olduğunu söyler.
- `Host`: İsteğin yapıldığı yer (`www.example.com`).
- `Referer`: İstemciyi buraya kimin yönlendirdiği; burada bir arama motorunda yapılan aramanın sonucu.

En altta isteğin gövdesi (body), yani yükü (payload) vardır. GET metodunda gövde her zaman boştur.

### 3.4 HTTP yanıtı

Sunucunun yanıtı önce bir durum (status) içerir; örnekte `200 OK`, yani "isteğini kabul ettim". Durum kodları 100, 200, 300, 400 ve 500 olmak üzere sınıflara ayrılır. 200'ler başarılıdır, 300'ler yönlendirmedir, 400 ve 500'ler hatadır. Yanıt ayrıca ne zaman verildiğini, sunucunun ne olduğunu ve ne gönderildiğini söyler: ana kategori `text`, alt kategori `html` (Hypertext Markup Language) ve 2543 baytlık içerik. Gövde `<html>` ile başlayıp `</html>` ile biten HTML'dir.

> **Ders sonrası not:** Hoca 300'lü kodları "kaynak bulunamadı, başka yere yönlendiriyorum" diye açıkladı. 3xx kodlarının anlamı büyük olasılıkla yönlendirmedir (ör. kaynağın başka bir adrese taşınması); "kaynak bulunamadı" 4xx sınıfındaki 404 kodudur.

## 4. HTTP metotları

Slayttaki metot listesi (ekrandan, 00:25:00):

- **GET:** Belirtilen URL'deki kaynağı alır (mesaj gövdesi kabul etmez).
- **POST:** URL'de yükle (payload) yeni bir kaynak oluşturur.
- **PUT:** Hedef kaynağı istekteki yükle değiştirir (üzerine yazar).
- **PATCH:** Kaynağın bir kısmını günceller.
- **DELETE:** Belirtilen URL'yi siler.

GET, sunucuda var olan bir şeyi olduğu gibi almak için kullanılır. Hoca bunu bir dosyayı açıp okumaya benzetti: dosya okurken "şu veriyi de yanında kullan" diye bir şey göndermenin anlamı yoktur; GET okumaya karşılık geldiği için gövdesi boştur. POST ise "bu kaynağı oluşturup bana gönderebilir misin" demektir. Oluşturulacak içeriği şekillendirmek için parametre aktarılabilir. Bunun yararı, sunucu tarafında ek bir eylem tetiklenebilmesidir: parametreler işlenir, ona göre dinamik içerik oluşturulur ve geri döndürülür.

PUT, örneğin sunucudaki bir dosyayı yenisiyle değiştirmek ya da dosya yüklemek (upload) için kullanılabilecek metotlardan biridir; aynı iş POST ile de yapılabilir. PATCH karşı taraftaki kaynağın belirli bir kısmını değiştirir, DELETE kaynağı siler.

Bu tanımlardan çıkan sonuç şudur: GET sunucunun durumunda değişiklik yapmamalı, buna sebep olmamalıdır. Ancak sunucu gerçekleştirmesinden ötürü bazen böyle durumlarla karşılaşılır. Modern tarayıcılar PUT, PATCH ve DELETE metotlarını destekler, ama özellikle sunucuda değişiklik yapan isteklerin büyük çoğunluğu POST ile yapılır. Normalde bu tür istekler duruma göre PUT, PATCH ya da DELETE ile yapılmalıdır; hepsinde parametre aktarılabildiği için POST ile de yapılabilir.

> **Hocanın vurgusu:** Parametre aktarılan durumlarda hiçbir zaman GET kullanılmamalıdır. Sunucu tarafında değişiklik yapılacaksa mutlaka POST kullanılmalıdır; böylece sunucuda ek bir süreç gelen parametreleri denetleyip içeriği dinamik olarak oluşturabilir.

## 5. Sayfanın yüklenmesi, dış kaynaklar ve çerçeveler

### 5.1 Bir sayfaya ilk erişim

Bir siteye ilk erişildiğinde olan şey basittir. Örnekte bir üniversite sitesine `GET /index.html` isteği gönderilir. `index.html` kabul edilmiş standart adlardan biridir; adres yalnız `/` ile bitse bile tarayıcı bunu kendiliğinden ekleyip gönderir. Yanıt olarak HTML gelir, tarayıcı bunu ayrıştırır (parse) ve içeriğine göre ek istekler oluşturur. HTML'de `img` etiketiyle bir `usr.jpg` isteniyorsa bu da bir GET ile alınır ve karşılığında resim gelir.

### 5.2 Dış kaynaklar

Gelen HTML'de bağlı olunan sunucu dışındaki sunuculara referans varsa o istekler de yapılır. Slayttaki iki satır şöyledir (ekrandan, 00:30:00):

```html
<img src="/imc/user.jpg"></img>
<img src="https://bank.com/img/usr.jpg"></img>
```

Slaytın başlığı "External Resources" ve metni, resim gibi kaynakların nereden yükleneceğine bir kısıt olmadığını, başka bir alan adındaki resmi sayfaya eklemeyi engelleyen bir şey olmadığını söyler. Hoca özellikle `img` etiketinin altını çizdi: HTML içinde herhangi bir web sunucusundaki, herhangi bir alan adındaki resme erişmeyi engelleyen bir şey yoktur; standart böyledir. Örnekte sayfa kendi sitesinden bir resim alırken hemen altında `bank.com`'daki bir resmi de ister. O sitede resim varsa ve erişime açıksa sayfanın ilgili alanında gömülü olarak görüntülenir.

### 5.3 Pencere, frame ve iframe

Hoca bu derste "window" teriminin işletim sistemi olan Windows ile karıştırılmamasını istedi; burada kastedilen tarayıcının ana penceresi ya da sekmesidir.

İsteklerle bir ya da birçok siteden gelen kaynaklar tek bir pencereye yüklenebildiği gibi frame ve iframe yapılarının içine de yüklenebilir:

- **Frame:** Katı (rigid), boyutları değişmeyen ve görünür bir bölümdür.
- **Iframe (inline frame):** Sayfaya gömülü, görünür alan üzerinde hareket ettirilebilen, bazen görünmez bile yapılabilen bir çerçevedir ve herhangi bir yerde olabilir.

Çerçeveler iç içe geçebilir. Örnekte `a.com`, `b.com`'u ve `c.com`'u birer çerçeve olarak yükler; `c.com` da kendi içinde `d.com`'u yükler. Böylece `a.com` bir noktadan sonra sayfasına neyin yüklendiğinin denetimini kaybeder: `c.com`'u yüklediğini bilir, ama `c.com`'un `d.com`'u yükleyeceğini bilmek zorunda değildir ve bunu izleyecek mekanizması yoktur.

## 6. JavaScript ve Belge Nesne Modeli (DOM)

### 6.1 Statik içerikten betiğe

Klasik HTML özgün hâliyle statik olarak oluşturulur. Daha sonra sunucuda bir süreç çalıştırılıp çıktısı doğrudan tarayıcıya gönderilerek dinamik HTML üretildi; buna Common Gateway Interface (CGI) denir. Her iki durumda da tarayıcı içeriği yalnız ekranda görüntülüyordu. Ardından tarayıcılara sunucudan gelen JavaScript betiklerini yorumlama ve çalıştırma özelliği geldi.

Slayttaki örnek (ekrandan, 00:35:00):

```html
<button onclick="alert("The date is" + Date())">
  Click me to display Date and Time.
</button>
```

Bir HTML düğmesi tanımlanır; etiketinde "Click me to display Date and Time." yazar. Düğmeye basıldığında bir JavaScript `alert` çalışır ve tarih gösterilir. Bu kod dünyanın farklı yerlerinde çalıştırılırsa her yerde farklı sonuç verir, çünkü `Date` fonksiyonu sunucuda değil, yerelde tarayıcıda çalışır ve o yerin saat dilimine göre yerel saati gösterir.

> **Ders sonrası not:** Slayttaki `onclick` değeri, dış tırnak ile içteki `"The date is"` dizgisinin tırnakları aynı türden yazıldığı için olduğu gibi kullanılırsa büyük olasılıkla geçerli HTML olmaz; çalışan biçimde içteki tırnaklar tek tırnak olmalıdır: `onclick="alert('The date is ' + Date())"`.

Slayta göre JavaScript ek web istekleri yapabilir, sayfayı değiştirebilir, tarayıcı verisini ve yerel donanımı (kamera, mikrofon, disk) okuyabilir; bugün son derece güçlüdür. Bu gücü yüzünden, daha önce öğrenilen biçimde belirli kurallarla kısıtlanmış ve nasıl etkileşeceği tarif edilmiş bir izolasyon yapısı içinde çalıştırılmazsa çok ciddi güvenlik açıkları ve ardından saldırılar ortaya çıkabilir.

### 6.2 DOM

Tarayıcıda ekrana yansıtılan ve üzerinde işlem yapılan nesneye belge nesnesi (document object), bu nesnenin yapısına Belge Nesne Modeli (Document Object Model, DOM) denir. En tepede `document`, onun içinde `html`, onun içinde `head` ve `body` ve onların alt parçaları bulunur.

Belgeyi üç şey belirler: sunucudan gelen statik içerik, sunucuda dinamik oluşturulup gönderilen içerik ya da yerelde tarayıcıda çalışan JavaScript. Slayttaki örnekte bir betik, kimliği `demo` olan bir paragrafın içine tarihi yerleştirir.

### 6.3 Tarayıcı bir çalışma ortamıdır

Her tarayıcı penceresi ya da sekmesi (önceki haftadan hatırlanacağı gibi sekmeler birbirinden bağımsız ve izoledir) kök noktadan HTML'i yükler ve ayrıştırır. Resim, CSS, JavaScript ya da iframe varsa onlara erişir; JavaScript'leri çalıştırır, betiklerin içinde web istekleri varsa onları gerçekleştirir. Ayrıca kullanıcıdan gelen tuşa basma, fareyle bir alanın üzerine gelme, düğmeye basma, sayfa yüklenmeden önce ya da sonra ya da ayarlanmış bir zaman aşımı sonunda yapılacak işler gibi akla gelebilecek her türlü çalışmayı yürütür. Sonuçta günümüz tarayıcısı bir çalışma ortamı (runtime environment) sunar ve bu ortamın bir numaralı, etkin olarak çalışan aktörü JavaScript'tir.

> **Ders sonrası not:** Hoca CSS'i "Cascaded Style Sheet" diye söyledi; doğru adı büyük olasılıkla "Cascading Style Sheets"tir.

## 7. HTTP/2

Slayttaki bilgiler (ekrandan, 00:40:00): HTTP'nin büyük revizyonu 2015'te yayımlandı, Google'ın SPDY protokolüne dayanır, uygulamaların yapısında büyük değişiklik gerektirmez; büyük değişiklikler çoğunlukla başarımla ilgilidir:

- Birden çok nesne için isteklerin ardışık gönderilmesi (pipelining).
- Birden çok isteğin tek TCP bağlantısı üzerinde çoğullanması (multiplexing).
- Başlık sıkıştırma (header compression).
- Sunucu itmesi (server push).

Hoca, Google'ın zaman içinde HTTP/1.0 ve 1.1 protokollerindeki eksikleri (ör. istemcilerin 1.1, sunucuların 1.0 çalışması gibi uyumsuzlukları) ortaya koyarak mevcut istemci-sunucu uygulamalarını değiştirmeden iletişimi hızlandırmanın yolları üzerinde çalıştığını, bunun 2015'te internet topluluğu tarafından HTTP/2 olarak kabul edildiğini anlattı.

<!-- BELİRSİZ: HTTP/1.0-1.1 istemci/sunucu uyumsuzluğuna dair cümle altyazıda bozuk ("eşitildiği bir protokolünde 1-1, 1-0"), tam ifade çıkarılamadı. -->

En temel fark şudur: klasik HTTP'de bir istek yapılır, sonucu beklenir; istek-yanıtlar sıralı (sequential) gerçekleşir. HTTP/2 aynı anda birden fazla istek yapılmasına izin verir ve özellikle aynı sunucuya yapılıyorsa bunu tek bir bağlantı üzerinden yürütür; her istek için sunucuya ek bağlantı açmaya gerek kalmaz. Hoca bunun önemini şöyle açıkladı: bir sayfada 100 parça varsa ve her biri için sunucuya ayrı bağlantı açılırsa, aynı anda yüzlerce kişi geldiğinde sunucunun aynı anda desteklediği TCP bağlantı sayısı sınırı aşılır ve sistem tıkanır.

Başlıkların ve HTML'in tamamen metin olduğu bilinir. HTML tarafında içeriği sıkıştırarak göndermek daha önce de uygulanıyordu; HTTP/2 başlıkların da sıkıştırılmasına izin verir. Metin tabanlı olduğu için başlık sıkıştırmaya çok uygundur ve önemli kazanç sağlar.

Diğer büyük değişiklik sunucu itmesidir. HTTP/2'ye kadar sunucunun kendisine istek gelmeden istemciye yanıt göndermesi mümkün değildi, çünkü protokol istek-yanıt üzerine kuruluydu. HTTP/2 ile uzun süre açık tutulan TCP bağlantısı üzerinden sunucu, istemciden bir şey gelmese bile içerik gönderebilir.

## 8. Çerezler ve oturum yönetimi

### 8.1 Durumsuz protokolde oturum

HTTP durumsuzdur. Ancak HTTP üzerinde kullanıcıların yerelde çalışıyormuş gibi çalışmasına izin veren uygulamalar yazmak için HTTP'yi bir biçimde durumlu (stateful) hâle getirmek, yani bir oturum (session) mantığı kurmak gerekir. Oturumların sağlanmasında öne çıkan araç çerezlerdir (cookie).

Slayttaki tanım (ekrandan, 00:45:00): HTTP çerezi, sunucunun web tarayıcısına gönderdiği küçük bir veri parçasıdır; tarayıcı bunu saklayıp o siteye yapılan sonraki isteklerde geri gönderebilir ("may", yani zorunlu değil). Çerez sunucu için anlam taşır ve sunucu onu o istemci, daha doğrusu o istek için özel olarak üretir. İstemci çerezi sunucuya geri gönderirse sunucu bunu kendi veri yapılarında arar, bulur ve "bu istek bana daha önce şu istemciden geldi" diyerek kaldığı yerden devam eder. Böylece birbirinden bağımsız istekler çerezle birbirine bağlanır, isteklerin sürekliliği sağlanır ve bir oturum kurulmuş olur.

Çerezi oluşturan ve istemciye gönderen sunucudur. İstemci sunucunun çerez göndermesi için bir şey yapamaz; sunucudaki uygulama öyle yapılandırıldıysa bağlanan tarayıcılara çerez gönderir. Tarayıcıda da bir denetim mekanizması vardır: gelen çerezleri saklayıp saklamayacağı ve sakladıklarını isteklerde gönderip göndermeyeceği ayarlanır. Hocaya göre bu ayar ya hep ya hiç biçimindedir; gönderiyorsa gönderir, bazılarına gönderip bazılarına göndermemek gibi çalışmaz.

Çerezlerin kullanım alanları:

- **Oturum yönetimi:** Giriş bilgisinin saklanması, alışveriş sepeti, oyundaki skorlar ya da başka herhangi bir oturum durumu.
- **Kişiselleştirme:** Sayfanın kişinin ihtiyaçlarına göre farklı renk ve yazı tipiyle görünmesi gibi kullanıcı tercihleri ve temalar.
- **İzleme (tracking):** Özellikle ticari açıdan kullanıcıların izlenmesi, davranışlarının kaydedilip analiz edilmesi ve bunlara uygun reklam üretilmesi.

### 8.2 Çerezin başlıkta taşınması

Sunucu çerez göndermeye karar verdiğinde bunu yanıtın başlığına `Set-Cookie: <çerezin adı>=<çerezin değeri>` biçiminde koyar. Örnekte bir izleme kimliği (tracking ID) ve bir kullanıcı kimliği (user ID) olmak üzere iki çerez vardır. İçerik uzunluğu önceki örnekteki gibi yine 2543 bayttır, çünkü çerez gövdede değil başlıkta alınıp verilir.

Sonrasında tarayıcı aynı sunucuya (başka bir sunucuya değil) başka bir istek gönderirken o sunucudan gelmiş bütün çerezleri, burada hem izleme kimliğini hem kullanıcı kimliğini, geri gönderir. Seçerek değil, kritere uyan ne kadar çerez varsa hepsini göndermesi gerekir.

### 8.3 Giriş oturumu örneği

Slayttaki akış (ekrandan, 00:50:00):

```text
İstemci -> Sunucu : GET /loginform HTTP/1.1        cookies: []
Sunucu -> İstemci : HTTP/1.0 200 OK                cookies: []
                    <html><form>...</form></html>
İstemci -> Sunucu : POST /login HTTP/1.1           cookies: []
                    username: <kullanıcı adı>
                    password: <parola>
Sunucu -> İstemci : HTTP/1.0 200 OK                cookies: [session: e82a7b92]
                    <html><h1>Login Success</h1></html>
İstemci -> Sunucu : GET /account HTTP/1.1          cookies: [session: e82a7b92]
İstemci -> Sunucu : GET /img/user.jpg HTTP/1.1     cookies: [session: e82a7b92]
```

Adım adım:

1. Tarayıcıda çerez alanı boştur; giriş formu istenir ve gelir.
2. Kullanıcı adı ve parola POST ile gönderilir; çerez alanı hâlâ boştur.
3. Sunucu kimliği doğrular ve dikkat edilirse bir çerez gönderir: adı `session`, değeri `e82a7b92`.
4. Tarayıcı bu çerezi saklar. Bundan sonra `GET /account` ve `GET /img/user.jpg` isteklerinde `session` çerezi kendiliğinden gönderilir.

Hesap sayfası ya da kullanıcı resmi sunucu tarafında kimlik doğrulama gerektiren alanlarsa yeniden kimlik doğrulamaya gerek yoktur, çünkü doğrulama başarıyla yapılmış ve karşılığında bu çerez oluşturulup yalnız bu istemciye verilmiştir. Sunucunun mantığı şudur: bu çerez yalnız bir istemciye verildi, başkasının eline geçmesi mümkün değil; öyleyse bu çerezi gönderen, başarılı biçimde kimliği doğrulanmış o kullanıcıdır.

Buradan şu sonuç çıkar: kimlik doğrulamayla ilgili çerezler bir biçimde ele geçirilirse, başka biri kullanıcı adını ve parolayı bilmese bile (bunlara ihtiyacı yoktur) kimlik doğrulama ya da yetkilendirme sonrasında verilmiş geçerli çerezi kullanarak o kullanıcıymış gibi davranabilir ve sunucuda onun adına işler yapabilir.

> **Hocanın vurgusu:** Çerezlerin gönderilmesi onaylandıysa çerezler her zaman gönderilir, sonucu iyi de olsa kötü de olsa. Ele geçirilmiş doğru bir çerezi gönderen kişi, sunucu çerezi onayladığı için çerezin sahibi gibi davranabilir.

### 8.4 Büyük sitelerde dış kaynak ve çerez sayısı

Hoca büyük bir gazetenin web sitesi üzerinde yapılmış bir analizi gösterdi: yüzlerce kaynak, çok sayıda farklı API'den ve alan adından, birkaç farklı ülkeden sayfaya ekleniyordu (iframe'ler dahil). Büyük bir haber kanalının sitesinde de yüzlerce farklı yerden yükleme vardı. Dersin başında konuşulduğu gibi bu siteler yükledikleri kaynakların hepsini bilemez: C, D'yi; D, E'yi yükler ve yükleme ağaç biçiminde dağılır. Gazete sitesinin ziyaretçiye gönderdiği çerez sayısı da onlarcadır; bu, siteye her istekte bu çerezlerin hepsinin geri gönderilmesi demektir. Çerezler başlıkta gittiği için HTTP/2'deki başlık sıkıştırmanın önemi burada anlaşılır. Öte yandan çerezlerin tarayıcı tarafından denetimli biçimde gönderilmesinin ne kadar önemli olduğu da görülür. Ekranda üçüncü taraf reklamlar, bir analitik servisinin parçası, sitenin kendi aldığı çerçeve içindeki reklam, jQuery kütüphanesi ve başlığı değiştiren yerel betik gibi parçalar işaretlenmişti.

<!-- BELİRSİZ: Bu slaytın karesi yok. Altyazıdaki sayılar: gazete sitesinde 540 kaynak, 270 API, 8 ülke, 51 çerez; haber kanalı sitesinde 361 kaynak. "58A'a dağılmışlar" kısmı anlaşılamadı (büyük olasılıkla alan adı sayısı). -->

## 9. Aynı Köken Politikası (SOP)

### 9.1 Web'de "kullanıcı" kimdir?

Giriş bölümünden sonra web uygulamalarında tarayıcı tarafı güvenliğinin temelini oluşturan kavrama geçildi: Aynı Köken Politikası (Same Origin Policy, SOP), yani aynı kaynak kuralı (ekrandan, 00:55:00).

İşletim sisteminde bir süreci çalıştırmak için bir kullanıcı gerekir ve sürecin yetkileri bu kullanıcının işletim sistemi düzeyindeki yetkileriyle belirlenir. Tarayıcıda JavaScript çalışırken ve onun yaptığı istekler gerçekleştirilirken de benzer bir yetkilendirme ve yetki kısıtlama mekanizması uygulanmalıdır. Ancak tarayıcıya yüklenen sitenin içeriğini gönderen sunucu ne hocayı ne öğrencileri tanır. Kişinin kendi bilgisayarında hangi kullanıcı adıyla oturum açtığının, yerelde süreç çalıştırırken anlamı olsa da web erişimlerinde karşı taraftaki sunucu açısından hiçbir önemi yoktur. Öyleyse buna uygun bir erişim kontrolü ve yetkilendirme tasarlanmalıdır.

Hoca burada bir ayrımın altını çizdi: web uygulamasına kullanıcı adı ve parola gönderilerek yapılan uygulama düzeyindeki kimlik doğrulama ve yetkilendirmeden söz edilmiyor. Söz konusu olan, tarayıcının yaptığı isteklerin gerçekleştirilmesinde ya da geri çevrilmesinde uygulanan güvenlik kurallarında kullanılan kimliktir. Bu kimlik origin'dir: içerik hangi sunucudan, hangi alan adından geldi? İçeriği gönderen alan adı o içeriğin sahibi olur ve içerik çalışırken onu çalıştıran kullanıcı o alan adı olarak düşünülür.

### 9.2 Unix modeliyle eşleme

Unix güvenlik modelinde özneler (subject) kullanıcılar ve süreçler, nesneler (object) dosyalar ve dizinler, erişim işlemleri okuma, yazma ve çalıştırmaydı. Web'e çevrildiğinde:

| Unix modeli | Web modeli |
|---|---|
| Özne: kullanıcılar ve süreçler | Özne: origin (şema + alan adı + port, ör. `http://google.com`) |
| Nesne: dosyalar, dizinler | Nesne: DOM ve onun depolaması |
| Erişim: okuma, yazma, çalıştırma | Erişim: DOM'a tablo, başlık eklemek ya da değiştirmek; donanım erişimine izin verilip verilmemesi |

### 9.3 SOP'nin amacı

SOP'nin amacı farklı kaynaklardan gelen içerikleri birbirinden izole etmektir. `a.com`'dan gelen içerik ile `b.com`'dan gelen içerik birbirinden izole edilmelidir, çünkü biri `a.com` kullanıcısı, diğeri `b.com` kullanıcısı olarak çalışır. Bu iki şey sağlar:

- **Gizlilik:** `evil.com`'dan gönderilmiş bir betik `bank.ch`'den bir şey okuyamaz.
- **Bütünlük:** `evil.com` aynı tarayıcıda başka bir sekmede açık olan `bank.ch`'in içeriğini değiştiremez.

### 9.4 Pencereler ve çerçeveler

Slayttaki kural (ekrandan, 01:00:00): her pencerenin ve çerçevenin bir origin'i vardır; origin'ler başka origin'lerin nesnelerine erişemez. Hoca bunun kesin bir kural olduğunu söyledi.

Bir sekmede `bank.com`, diğerinde `attacker.com` çalışıyorsa (tersi de geçerlidir, ama saldırgan üzerinden düşünmek daha kolay):

- `attacker.com`, `bank.com` sekmesinin içeriğini okuyamaz, değiştiremez.
- `attacker.com`, `bank.com`'un tarayıcıya gönderdiği çerezlere erişemez.
- `attacker.com`, başka bir sekmede `bank.com`'un açık olduğunu bile fark edemez.

Bu kural sekme, pencere ya da aynı pencere içindeki çerçeve (iframe dahil) düzeyinde aynıdır.

Ancak iki sekme de aynı yerdense, örneğin ikisi de `bank.com` ise, aynı origin'den geldikleri için birbirlerinin her şeyini okuyup yazabilir, çerezlerine erişebilirler. Slayttaki ifadeyle: 1. sekme `bank.com`'a giriş yaparsa 2. sekmenin istekleri de 1. sekmenin aldığı çerezleri `bank.com`'a gönderir; iki sekme aynı origin'i paylaşır ve birbirinin çerezlerine erişir. Ayrıca JavaScript kapsamında tanımlı BroadcastChannel API'siyle yayıncı-abone (publisher-subscriber) biçiminde haberleşebilirler: bir taraf bir kanal oluşturur, diğer taraf bu kanala abone olur. SOP açısından sorun yoksa pencereler (sekmeler), iframe'ler ve web işçileri (web worker) arasında bu haberleşme yapılabilir.

Bir başka örnekte `attacker.com` sayfasında iki çerçeve yükler ve ikisinin de kaynağı `bank.com`'dur. Bunu yükleyebilir, çünkü çerçeveyi başlatmak serbesttir ve çerçevenin kaynağı `bank.com` olur. Ancak yüklemeyi kendisi başlatmış olsa bile gelen içeriği okuyamaz, çerçevelerin içeriğine ve `bank.com`'dan gelen çerezlere erişemez, yüklemenin nasıl sonuçlandığını ya da sonuçlanıp sonuçlanmadığını denetleyemez.

Aralarında ebeveyn-çocuk ilişkisi olan farklı origin'li pencere ya da çerçeveler, kurallar çerçevesinde ve iki taraf da istekliyse (birbirleriyle haberleşmek için gerekli kodu içeriyorlarsa) mesaj alışverişi yapabilir: bir pencere diğerine `postMessage` ile mesaj gönderir, diğeri gelecek mesajları dinlemek için bir dinleyici (listener) devreye sokar.

### 9.5 SOP ve HTTP yanıtları

Bir sayfa başka bir alan adındaki resme kısıtsız referans verebilir; resim herkese açıksa ve kimlik doğrulama gerektirmiyorsa sayfada görüntülenir. Slayttaki örnekte (ekrandan, 01:05:00) `attacker.com` sayfasında şu satır vardır:

```html
<img src="https://bank.com/img/usr.jpg"></img>
```

Tarayıcı `bank.com`'a `GET /img/usr.jpg` isteğini (slaytta çerezlerle birlikte) gönderir ve resim gelir. Slaytın metni: SOP, `attacker.com` üzerindeki JavaScript'in HTTP yanıtlarını (ör. resmin piksellerini) doğrudan incelemesini engeller; isteğin yapılmasını engellemez. Kısıt ve izolasyon buradadır: resim ekranda görüntülenir, ama saldırganın göndereceği JavaScript onun içeriğini elde edemez.

Kaynak türlerine göre durum:

- **Resimler:** Görüntülenir; boyutu ve düzgün yüklenip yüklenmediği denetlenebilir, ama içeriği incelenemez.
- **CSS ve yazı tipleri:** Yüklenip ekranı güzelleştirmek için kullanılabilir.
- **Çerçeveler:** Başlatılabilir ("şuradan yükle" denebilir), ama yüklenip yüklenmediği bilinemez. Bu da güvenlik için oluşturulan izolasyonun, SOP mekanizmasının bir parçasıdır.
- **Betikler:** Başka origin'lerden yüklenebilir; içerikleri görülemez, ama içlerindeki fonksiyonlar çağrılabilir.

> **Hocanın vurgusu:** Betikler, nereden yüklendiklerinden bağımsız olarak kendilerini yükleyen origin olarak çalışır. Kritik nokta budur.

Örnekte `bank.com` iki betik yükler. Birincisi `/` ile başlayan yoluyla kendi sunucusundandır; başına `https://bank.com` gelir ve `bank.com` origin'iyle çalışır, sorun yoktur. İkincisi bir jQuery sunucusundan gelir, ama yine `bank.com` origin'iyle çalışır. jQuery tarafında kötü niyetli bir betik varsa ve sayfaya bu biçimde yüklenirse, `bank.com` origin'iyle çalıştığı için normalde erişmemesi gereken çerezlere, kimlik doğrulama ve yetkilendirme bilgilerine, banka hesabına erişip bunları başka yere aktarabilir. Hoca bu ikinci örneğin kesinlikle yapılmaması gerektiğini söyledi.

## 10. SOP'yi gevşetmek: document.domain

Bazı durumlarda bu katı kural sistemi çalışamaz hâle getirir ve gevşetilmek istenir. Örnekte bir sosyal ağ şirketinin bütün içeriği kendi içerik dağıtım ağında (CDN), `cdn.facebook.com`'dadır ve bunu farklı uygulamalarında kullanmak ister. `facebook.com` gönderdiği HTML ile bir çerçeve açar ve çerçevenin içeriğini `cdn.facebook.com`'dan alır. İkisi aynı alan adının parçalarıdır (biri üst alan adı, diğeri alt alan adı), ama SOP yüzünden birbirlerine bilgi aktaramaz, erişemez, konuşamazlar. Bu örnek için bu durum yanlıştır ve çözülmelidir.

Çözüm alan adı gevşetmedir (domain relaxation). Belgenin alan adı üst alan adı olarak işaretlenir. Slayttaki çerçeve kodu (ekrandan, 01:10:00):

```html
<!-- facebook.com penceresi içindeki çerçeve: cdn.facebook.com -->
<script>
  document.domain = facebook.com
</script>
```

Kurallar:

- `a.domain.com`'dan yüklenenler kendilerini `domain.com`'a dönüştürebilir.
- `a.domain.com` kendini `.com`'a, `a.domain.co.uk` kendini `.co.uk`'ya dönüştüremez; arada koskocaman bir parça atlanmış olur ve orada sayısız farklı site olabilir.

Çerçevedeki betik `document.domain = facebook.com` dediğinde üst alan adını ayarlamış olur; ikisi aynı yerden geldiği için bu yapılabilir. Artık bu çerçevede çalışan betik ve çerçeveden yapılan istekler `facebook.com`'dan yapılıyormuş gibi olur; dıştaki pencere ile içindeki çerçeve aynı origin'den çalışır.

> **Ek bilgi (derste anlatılmadı):** Slayttaki `document.domain = facebook.com` satırı JavaScript'te büyük olasılıkla dizgi olarak, yani `document.domain = "facebook.com"` biçiminde yazılmalıdır. Ayrıca `document.domain` ayarlama özelliği güvenlik sorunları nedeniyle büyük olasılıkla günümüz tarayıcılarında kullanımdan kaldırılma sürecindedir.

### 10.1 Tek taraflı ayarlamanın tehlikesi

Şimdi şu duruma bakılır: `cs155.stanford.edu` sayfası bir `stanford.edu` çerçevesi açar. Çerçeve doğal olarak alan adını `stanford.edu` olarak ayarlar. Bu, bir yetki yükseltmesi gibidir: dıştaki pencere `cs155.stanford.edu` origin'inden çalışırken birden içerdiği çerçeve sayesinde `stanford.edu` origin'inden çalışmaya başlar. O zaman `cs155` sitesinin gönderdiği bir JavaScript, tarayıcının sahibi olan kullanıcının `cs155`'teki değil `stanford.edu`'daki giriş bilgilerini çalabilir hâle gelir, çünkü yetki düzeyi yükselmiştir. Buna izin verilmemelidir.

Çözüm, iki tarafın da `document.domain` değerini aynı değere ayarlayabiliyor olmasıdır:

- Yüklenen `stanford.edu` çerçevesi kendini `stanford.edu` yapabilir mi? Evet.
- `cs155.stanford.edu` penceresi `document.domain`'ini `stanford.edu` yapabilir mi? Hoca burada "hayır" dedi.
- `facebook.com` alan adını `facebook.com` yapabilir mi? Evet. `cdn.facebook.com` kendini `facebook.com` yapabilir mi? Evet, çünkü `facebook.com` tarafından çerçeve olarak yüklenmiştir. Öyleyse bu ikisi haberleşebilir.

Yani bir pencere ve içine yüklenmiş bir çerçeve birbirleriyle haberleşmek istiyorsa origin'lerini aynı değere ayarlayabiliyor olmaları gerekir; bunun dışındaki durumlarda ayarlayamamaları gerekir.

> **Ders sonrası not:** Hoca `cs155.stanford.edu`'nun `document.domain`'ini `stanford.edu` yapamayacağını söyledi. Yukarıdaki kurala göre (`a.domain.com` kendini `domain.com` yapabilir) bir alt alan adı kendini bir üst alan adına ayarlayabilir; bu yüzden büyük olasılıkla doğrusu şudur: `cs155.stanford.edu` de `stanford.edu` değerini ayarlayabilir ve iki taraf açıkça aynı değeri ayarladığında haberleşebilirler. Koruma, iki tarafın da bu değeri açıkça ayarlamasının zorunlu olmasından gelir; yalnız birinin ayarlaması yetmez.

## 11. JavaScript istekleri ve CORS

### 11.1 XMLHttpRequest ve SOP

JavaScript çalışırken HTTP isteği yapabilir; bu ya standart JavaScript kütüphanesiyle ya da jQuery ile olur. Örnekte bir makale sayfası (`article example`) yüklenir. Sunucunun adı verilmediği için istek bağlı olunan sunucudan, yani aynı origin'den yapılır ve sorun yoktur. Ama saldırgan bunu yapamamalıdır: aynı jQuery çağrısıyla `bank.com`'dan hesap bilgisini yüklemeye çalışan bir isteğin gerçekleştirilememesi, buna izin verilmemesi gerekir.

Slayttaki kurallar (ekrandan, 01:15:00):

- Hedef origin izin vermedikçe farklı bir origin'e istek yapılamaz (genellikle; istisnalar sonra).
- Yanıtlar yalnız aynı origin'den geliyorsa ya da hedef origin verilerinin okunmasına izin verdiyse okunabilir.
- XMLHttpRequest istekleri (hem gönderen hem alan tarafı) Cross-Origin Resource Sharing (CORS) ile denetlenir.

### 11.2 Kararı kim verir, kim uygular?

JavaScript'ten yapılan HTTP isteklerinin gerçekleşip gerçekleşmeyeceğine sunucu karar verir. Sunucuya bir istek gelir ve sunucu "buna erişebilirsin ya da erişemezsin" der; teknik olarak buna kimlerin erişebileceğini söyler. Tarayıcı da bu bilgiye göre erişime izin verir ya da vermez. Yani kuralı sunucu gönderir, ama referans monitörü tarayıcıdadır; kuralı uygulayan tarayıcıdır.

> **Hocanın vurgusu:** Referans monitörü tarayıcıda olduğu için tarayıcının bütünlüğü bir kez daha ön plana çıkar.

İstekte bulunulup bulunulamaması ile istek sonucunda gelen içeriğin okunup okunamaması ayrı şeylerdir; ikisini de sunucu belirler. Sunucunun bu konuda gönderdiği başlık `Access-Control-Allow-Origin`'dir. Hoca adındaki "access control" kelimesine dikkat çekti: referans monitörü ve erişim kontrolü konusuna yine gelinmiştir.

### 11.3 Ön uçuş denetimi (pre-flight)

Başarım açısından uzun sürecek karmaşık işlemlerden önce erişim izni olup olmadığını denetlemekte fayda vardır. Aksi hâlde sunucuya bir sürü iş yaptırılır, sonra gelen başlık "buna erişemezsin" der. Hoca bunun çok iyi bir hizmet aksatma (denial of service, DoS) saldırı noktası olduğunu anlattı: saldırgan yetkisiz olduğunu ve yanıtı kullanamayacağını bilir, ama isteğinin sunucuyu yoracak bir işleme yol açtığını da bilir ve bunu sürekli gönderir. Sunucu bu iş yüzünden çok işlemci ve bellek harcar; saldırganın içeriği kullanmasına bile gerek yoktur.

Standart tarayıcılar bunu önlemek için ön uçuş denetimi (pre-flight check) yapar. Örnek: `app.c.com`'da çalışan bir uygulamanın JavaScript üzerinden bir JSON verisi alması gerekir (slaytta kısa olsun diye şirket adı `c` ile gösterilmiş). Sayfadan bir POST isteği çıkar; tarayıcı bunu önce bir `OPTIONS` isteğine dönüştürür. `OPTIONS`, sunucunun neleri destekleyip neleri desteklemediğini görmek için kullanılan HTTP metotlarından biridir ve sunucuya hiçbir iş yaptırmaz. Olası durumlar:

- Sunucu "buraya `http://app.c.com` erişebilir" der; tarayıcı erişim kontrolünü yapar ve asıl POST isteğini gönderir.
- Sunucu `Access-Control-Allow-Origin: *` (joker) der; herkes erişebilir, tarayıcı isteği gönderir.
- Sunucu "buna yalnız `www.c.com` erişebilir" der; `www.c.com`, `app.c.com`'a eşit değildir, tarayıcı hata döndürür.

Bu denetimin her istekte yapılmasının anlamı yoktur; sunucuyu yoracak istekleri engellemek için yapılır. GET'te ön uçuş yoktur: GET gövde ve parametre göndermez, kendiliğinden gider; ya alınabilir ya alınamaz, dönen neyse odur.

### 11.4 Okuyamamak saldırının olmadığı anlamına gelmez

Slayttaki örnek ("!reading != !attack", ekrandan, 01:20:00):

```javascript
// Origin: attacker.com
$.ajax({url: "bank.com/t",
  success: function(r){
    $("#div1").html(r);
  }
});
```

Akış: `attacker.com` sayfası (`GET /x` ile yüklenmiş) tarayıcıda bu kodu çalıştırır. Tarayıcı bankaya şu isteği gönderir:

```text
http://bank.com/transfer?fromAccount=X&toAccount=Y&amount=1000
```

Bankanın yanıtında `Access-Control-Allow-Origin: https://bank.com` başlığı vardır. Origin `attacker.com` olduğu için tarayıcı saldırganın betiğine `ERROR` döndürür. Hoca bankanın GET'e karşı koruma olarak yalnız `bank.com`'un işleyebileceğini söylediğini ve saldırganın isteğinin geri çevrildiğini anlattı.

> **Ders sonrası not:** Slaytın başlığı ("okumamak, saldırmamak değildir") büyük olasılıkla şunu anlatıyor: tarayıcı yalnız yanıtın saldırgan betiğe verilmesini engeller; ön uçuşsuz giden bu GET isteği bankaya ulaşmıştır ve banka GET ile durum değiştiriyorsa para transferi gerçekleşmiş olabilir. Bu, Bölüm 4'teki "durum değiştiren işlerde GET kullanma" kuralının güvenlik gerekçesidir.

## 12. Çerezlerin kapsamı ve güvenlik bayrakları

### 12.1 Hangi isteğe hangi çerez gider?

Hoca önce origin'in şema, alan adı ve porttan oluştuğunu hatırlattı; çerezlerde ise kapsamı domain ve path belirler. Önemli bir ayrım: burada sunucunun çerez göndermesinden değil, tarayıcının bir sunucuya erişirken çerez göndermesinden söz edilir. Çerezin sunucuya gönderilmesi ya da o sunucudan gelen bir JavaScript koduyla okunabilmesi güvenlik açığı oluşturabilir.

Tarayıcıda şu üç çerez olsun (değerlerin önemi yok):

| Çerez | domain | path |
|---|---|---|
| cookie1 | `login.site.com` | `/` |
| cookie2 | `site.com` | `/` |
| cookie3 | `site.com` | `/my/home` |

Kural: çerezin domain'i istek host'unun soneki (suffix) olmalı, path'i de istek yolunun öneki olmalıdır.

- **`checkout.site.com`:** cookie1'in domain'i tutmaz, gitmez. cookie2'de `site.com` host'un sonekidir, path `/` her yolu kapsar; gider. cookie3'te domain tutar ama path tutmaz (`/my/home` istenen `/` yolunu kapsamaz); gitmez. Sonuç: yalnız cookie2.
- **`login.site.com`:** cookie1 doğrudan tutar; cookie2 `site.com` ve `/` nedeniyle tutar; cookie3 domain tuttuğu hâlde path tutmadığı için gitmez. Sonuç: cookie1 ve cookie2.
- **`login.site.com/my/home`:** cookie1 domain ve `/` nedeniyle, cookie2 `site.com` ve `/` nedeniyle, cookie3 `site.com` soneki ve `/my/home` birebir eşleştiği için gider. Sonuç: üçü de.
- **`site.com/account`:** cookie1'in domain'i tutmaz; cookie2 tutar; cookie3'ün domain'i tutar ama path tutmaz. Sonuç: yalnız cookie2.

Sonuçlar bu sonek/önek kuralıyla python'da kontrol edildi ve hocanın sonuçlarıyla aynı çıktı.

<!-- BELİRSİZ: Bu tablonun slayt karesi yok; çerez ve adres değerleri altyazıdan kuruldu. -->

> **Ders sonrası not:** `site.com/account` örneğinde hoca cookie1 için "suffix tuttu ama path tutmadı" dedi. Büyük olasılıkla gerekçe farklıdır: cookie1'in domain'i `login.site.com`'dur ve `site.com` bunun soneki değil, tersidir; cookie1 domain eşleşmediği için gönderilmez. Sonuç (gönderilmez) aynıdır.

### 12.2 Sunucu çerezin kapsamını nasıl ayarlar?

Bu kez soru tersidir: sunucu çerez gönderirken kapsamı ne olarak ayarlayabilir? Slayttaki kural (ekrandan, 01:25:00): web siteleri kapsamı alan adının herhangi bir önekine (yani bir üst alan adına) ve yolun herhangi bir önekine ayarlayabilir.

- `cs155.stanford.edu`, `cs155.stanford.edu` için çerez ayarlayabilir.
- `cs155.stanford.edu`, `stanford.edu` için çerez ayarlayabilir.
- `stanford.edu`, `cs155.stanford.edu` için çerez ayarlayamaz (orası daha aşağıda, daha özel).
- `website.com/`, `website.com/` için çerez ayarlayabilir.
- `website.com/login`, `website.com/` için çerez ayarlayabilir.
- `website.com`, `website.com/login` için çerez ayarlayamaz.

Yani alt alan adları üst alan adları için çerez ayarlayabilir, tersi olmaz. Hoca ayrıca `edu` düzeyine çıkılamayacağını da belirtti.

Bir çerezin domain'i yoksa, yani yalnız path verildiyse, o çerez yalnız onu gönderen sunucuya geri gönderilir. Örnek: `site.com`'dan gelen cookie1'in domain'i `site.com`, path'i `/` ise `subdomain.site.com`'a erişirken de gönderilebilir, çünkü sonek ve önek kuralları tutar. Ama `site.com`'dan gelen cookie1'in domain'i boş, path'i `/` ise yalnız `site.com`'a erişirken gönderilebilir. Sunucu böylece çerezi özel olarak kısıtlayabilir.

### 12.3 Çerez kuralları ile SOP'nin çakışması

Kurallar çok net olsa da bazı durumlarda çakışma ve açık oluşur. Örnek: aynı alan adındaki iki kişisel sayfa olsun, `cs.stanford.edu/kullaniciA` ve `cs.stanford.edu/kullaniciB`. Yol kuralına göre A'nın sayfası B'nin çerezlerini, B'ninki A'nınkileri göremez. Ancak A şunu yapar: bir iframe oluşturur, kaynağını `cs.stanford.edu/kullaniciB` verir ve bu iframe'i belgeye ekler. Kendisi A olduğu hâlde, eklediği iframe aynı origin'den (`cs.stanford.edu`) olduğu için bu iframe üzerinden B'nin çerezlerini okuyabilir. Sorun burada, yol tabanlı çerez kapsamı ile origin tabanlı SOP'nin çakışmasındadır.

Aynı durum şöyle de ortaya çıkar: bir banka sitesinde bir analitik servisinin JavaScript'i çalıştırılıyor olsun. Bu betik, bankanın işi hızlandırmak için kullanıcıya gönderdiği kimlik doğrulama çerezine erişebilir mi? Evet, önceki senaryodan hiçbir farkı yoktur (betik bankanın origin'iyle çalışır).

### 12.4 HttpOnly çerez

Çözüm HttpOnly çerezdir: "bu çereze JavaScript'ten erişilemez; bu çerez yalnız HTTP istekleriyle taşınabilir." Çerezin özelliği HttpOnly yapılırsa çerez yalnız HTTP trafiğinde, başlıkta taşınır.

> **Hocanın vurgusu:** HttpOnly çereze JavaScript erişemez; bu çok önemlidir.

### 12.5 HTTP çerezlerinin sorunu ve Secure çerez

Senaryo (ekrandan, 01:30:00): kullanıcı bankaya HTTPS bağlantısıyla bağlanır. Banka çalışanları bütün güvenlik önlemlerini bilen "paranoyak" kişilerdir ve çerezleri HttpOnly olarak ayarlamıştır. Oturum tamamlanır, banka bir sonraki sefer hızlı bağlanmayı ya da bir transfer gibi bir eylemi sağlayacak bir çerez gönderir; slaytta `domain: bank.com`, `name: authID`, `value: auth`. Tarayıcıda güvenli biçimde durur.

Bu noktada ağ saldırganı (trafiği izleyebilen, değiştirebilen, düşürebilen) devreye girer. Saldırgan, örneğin DNS zehirlemesiyle, kullanıcıyı `bank.com`'a bağlandığına inandırır. Tarayıcı `bank.com`'a bağlandığını düşündüğü için çerezleri gönderir. Çerezler HTTP üzerinden, yani başlıkta gider; HttpOnly çerez de HTTP ile aktarılır ve saldırgan çerez değerlerini elde eder. Sonra bunları bankaya göndererek kullanıcıymış gibi işlem yapabilir.

Saldırgan bankanın sertifikalarını bilemeyeceği, kopyalayıp kullanamayacağı için kullanıcıyı HTTPS'e değil, HTTP'ye yönlendirmek zorundadır. Ama kullanıcı bağlantıya tıkladığı anda, bağlantı HTTP olsa bile iş işten geçmiştir: tarayıcı `bank.com`'u görür, oraya HTTP isteği yapar ve `bank.com`'dan gelmiş bütün çerezleri gönderir.

Bunu önlemenin yolu Secure çerezdir. Çerezin özelliği Secure olarak tanımlanırsa çerez yalnız HTTPS protokolüyle gönderilip alınabilir. Banka çerezlerini gönderirken Secure olarak ayarlarsa bu senaryo gerçekleşemez, çünkü saldırgan bankanın anahtarlarını ve sertifika değerlerini bilmediği için kullanıcı geçerli bir HTTPS isteği başlatamaz; saldırgan kullanıcıyı en fazla HTTP'ye yönlendirebilir ve Secure çerez HTTP'de gönderilmez. Hoca bu tür saldırıların gerçekten yaşandığını, bu önlemlerin her birinin yaşanan saldırıların analizleri sonucunda ortaya çıktığını söyledi.

> **Hocanın vurgusu:** Çerezler Secure değilse saldırganın eline geçer. Halka açık kablosuz ağlar (public hotspot) ve bir dönemin yaygın internet kafeleri gibi yerler ağ saldırganı senaryosunun kolay olduğu ortamlardır. "Kimsenin bilmediği bir yerden bağlanıyorum, bir şey olmaz" diye düşünülürken pek çok değerli bilgi saldırganların eline geçebilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:35:18): Bir HTML düğmesinin `onclick` olayında `alert("The date is" + Date())` çalıştırılıyor. Buradaki `Date` fonksiyonu nerede çalışır ve kod dünyanın farklı yerlerinde aynı sonucu verir mi?

> **Cevap (derste verildi):** `Date` sunucuda değil, yerelde tarayıcıda çalışır. Her yerde o yerin saat dilimine göre yerel saat gösterileceği için farklı yerlerde farklı sonuç çıkar.

**Soru 2** (derste sözlü, 01:22:10): Tarayıcıda şu çerezler var: cookie1 (domain `login.site.com`, path `/`), cookie2 (domain `site.com`, path `/`), cookie3 (domain `site.com`, path `/my/home`). Tarayıcı `checkout.site.com`, `login.site.com`, `login.site.com/my/home` ve `site.com/account` adreslerine erişirken hangi çerezleri gönderir?

> **Cevap (derste verildi, python ile doğrulandı):** `checkout.site.com`: cookie2. `login.site.com`: cookie1, cookie2. `login.site.com/my/home`: cookie1, cookie2, cookie3. `site.com/account`: cookie2. (Ayrıntılı gerekçe Bölüm 12.1'de.)

**Soru 3** (ekrandan, 01:25:00): Aşağıdaki çerez ayarlamalarından hangileri mümkündür?

- `cs155.stanford.edu`, `cs155.stanford.edu` için çerez ayarlar.
- `cs155.stanford.edu`, `stanford.edu` için çerez ayarlar.
- `stanford.edu`, `cs155.stanford.edu` için çerez ayarlar.
- `website.com/`, `website.com/` için çerez ayarlar.
- `website.com/login`, `website.com/` için çerez ayarlar.
- `website.com`, `website.com/login` için çerez ayarlar.

> **Cevap (slaytta verildi):** Birinci, ikinci, dördüncü ve beşinci mümkündür; üçüncü ve altıncı mümkün değildir. Site kapsamı yalnız kendi alan adının bir üst alan adına ve kendi yolunun bir önekine ayarlayabilir, daha özel bir alt alana ya da alt yola ayarlayamaz.

**Soru 4** (derste sözlü, 01:18:51): `app.c.com`'daki bir uygulamanın POST isteği için tarayıcı ön uçuş (`OPTIONS`) gönderiyor; sunucu yanıtında yalnız `www.c.com`'un erişebileceğini söylüyor. `www.c.com`, `app.c.com`'a eşit midir; tarayıcı ne yapar?

> **Cevap (derste verildi):** Hayır, eşit değildir. Tarayıcı asıl POST isteğini göndermez ve uygulamaya hata döndürür. Sunucu `http://app.c.com` ya da `*` deseydi istek gönderilirdi.

**Soru 5** (derste sözlü, 01:28:37): Bir bankanın sayfasına bir analitik servisinin JavaScript'i konmuştur. Bu betik, bankanın kullanıcıya gönderdiği kimlik doğrulama çerezine erişebilir mi? Nasıl önlenir?

> **Cevap (derste verildi):** Evet, erişebilir; betik onu yükleyen bankanın origin'iyle çalışır. Önlem, çerezi HttpOnly yapmaktır; böylece çerez JavaScript'ten okunamaz, yalnız HTTP başlığında taşınır.

**Soru 6** (derste sözlü, 01:11:48): `cs155.stanford.edu` sayfası içine `stanford.edu`'dan bir çerçeve yüklüyor. Çerçeve kendi `document.domain`'ini `stanford.edu` yapabilir mi? Dıştaki pencere ile çerçeve hangi koşulda haberleşebilir?

> **Cevap (derste verildi):** Çerçeve `stanford.edu` değerini ayarlayabilir. Haberleşme ancak iki taraf da `document.domain`'i aynı değere ayarlayabiliyorsa mümkündür; yalnız bir tarafın ayarlaması, dıştaki ders sitesine üst alan adının yetkisini verip giriş bilgilerinin çalınmasına yol açacağı için kabul edilmez. (Hocanın dıştaki pencerenin bu değeri ayarlayamayacağı yönündeki sözü için Bölüm 10.1'deki ders sonrası nota bakın.)

## Dersin Toparlaması

Bu derste işletim sistemi güvenlik modelinde öğrenilen kavramlar web dünyasına taşındı. Önce web güvenliğinin hedefleri ve dört saldırı modeli (kötü niyetli site, kötü niyetli dış kaynak, ağ saldırganı, kötü amaçlı yazılım saldırganı) belirlendi. Ardından temel altyapı olarak HTTP incelendi: metin tabanlı ve durumsuz yapısı, URL'nin parçaları, istek ve yanıtın anatomisi, metotlar ve özellikle GET'in sunucu durumunu değiştirmemesi gerektiği. Sayfanın yüklenmesi, dış kaynaklar, çerçeveler, JavaScript ve DOM ile tarayıcının bir çalışma ortamına dönüştüğü görüldü; HTTP/2'nin başarım odaklı yenilikleri özetlendi. Çerezlerle durumsuz protokolde nasıl oturum kurulduğu ve çerezin ele geçirilmesinin neden parolanın ele geçirilmesi kadar tehlikeli olduğu anlatıldı.

Dersin merkezinde Aynı Köken Politikası vardı: web'de işletim sistemindeki kullanıcının karşılığı origin'dir (şema + alan adı + port), özneler origin'ler, nesneler DOM ve depolamadır. SOP farklı origin'leri birbirinden izole eder; isteği değil yanıtın okunmasını engeller ve betikler onları yükleyen sayfanın origin'iyle çalışır. `document.domain` ile gevşetme, sunucunun kuralı verip tarayıcının uyguladığı CORS ve ön uçuş denetimi, çerezlerin domain/path kapsamı ile HttpOnly ve Secure bayrakları bu modelin parçalarıdır. Hoca, işletim sistemi ve web modellerinde birbirine denk düşen erişim kontrolü, referans monitörü, özne ve nesne kavramlarının birlikte görülmesinin sonraki projelerde tasarım yaklaşımını değiştireceğini söyleyerek dersi bitirdi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
