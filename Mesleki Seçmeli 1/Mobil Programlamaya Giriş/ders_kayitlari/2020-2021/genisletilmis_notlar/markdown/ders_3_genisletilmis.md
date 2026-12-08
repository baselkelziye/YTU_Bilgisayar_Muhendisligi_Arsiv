# Ders 3 Genişletilmiş Notu: Mobil Uygulama Geliştirme Teknikleri, Programlama Dilleri ve Android Mimarisi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Geliştirme ortamı hazırlığı
- 2. Mobil uygulama geliştirme teknikleri
- 3. Tekniklerin karşılaştırılması
- 4. Bir cross-platform framework'ün gereksinimleri
- 5. Cross-platform uygulama geliştirmenin genel mimarisi
- 6. Mobil programlama dilleri
- 7. Mobil uygulama kategorileri
- 8. Android işletim sisteminin mimarisi
- Örnek Sorular
- Dersin Toparlaması

## 1. Geliştirme ortamı hazırlığı

Hoca, kodlama kısmına yakında geçileceği için Android Studio'nun en son sürümünün IDE (integrated development environment) olarak kurulmasını istedi. Hedef API olarak Android 8.0 önerildi; daha yeni sürümlerin kullanılmasında sorun yoktur. Hoca, Android 8.0'ın API düzeyinin "27 civarında" olduğunu söyledi.

> **Ders sonrası not:** Hoca Android 8.0 için API düzeyini "27 civarı" dedi; doğrusu büyük olasılıkla Android 8.0 (Oreo) için API 26, Android 8.1 için API 27'dir.

## 2. Mobil uygulama geliştirme teknikleri

Önceki derste mobil işletim sistemleri, iOS ile Android'in karşılaştırılması ve piyasadan çekilmiş ya da hâlâ var olan işletim sistemleri konuşulmuştu. Bu ders, yarım kalan geliştirme teknikleri konusuyla başladı. Tahtadaki liste şöyledir (ekrandan, 00:05:00):

- Native Development
- Cross-Platform Tools Development
- Hybrid App Development
- Mobile Web Development
- Progressive Web App Development

Literatürde genelde üç temel yaklaşım geçer: native, hybrid ve mobil web. Hoca bunlara cross-platform ve progressive web app'i ayrı başlık olarak ekliyor.

### 2.1 Native geliştirme

Native geliştirme, platformun sahibi kurumun (Google ve Apple) kendi SDK'sı (software development kit) ile geliştirilen bütün yazılımları kapsar. Kullanıcı deneyimi (UX) ve kullanıcı arayüzü (UI) açısından en yüksek memnuniyeti veren yöntemdir. İşletim sisteminin ve telefonun yeteneklerini en iyi kullanmanın yolu da budur. Sakıncası, her platform için ayrı geliştirme yapılmasıdır.

- iOS tarafında Swift ve Objective-C kullanılır.
- Android tarafında Kotlin, Java, C ve C++ kullanılır.

Android'de SDK'ya ek olarak NDK (Native Development Kit) vardır. NDK daha alt seviyede program geliştirmeyi, kütüphane oluşturmayı ve C ile yazmayı kolaylaştırır; özellikle gömülü sistem tarafında katkı sağlar. Hoca bunun "native development" kavramından ayrı, Google'ın SDK'nın yanına sunduğu ek bir geliştirme ortamı olduğunu vurguladı.

### 2.2 Cross-platform geliştirme

Hoca sınıfa bilinen cross-platform araçlarını sordu. Sayılanlar: Flutter, Xamarin, Ionic, React Native; hoca bunlara PhoneGap, Titanium ve Appcelerator'ı ekledi. Son dönemin parlayan yıldızları React Native ve Flutter'dır.

Cross-platform araçları iki kümeye ayrılır:

- **Web teknolojilerini kullananlar:** Web'de kullanılan dillerle geliştirme yapılır. React Native tarafında JavaScript, HTML ve CSS kullanılır. Yazılan kod telefona bir paket olarak yüklenir ve WebKit üzerinden çalıştırılır. Mobil webden farkı, bir container'ın olmasıdır: container yazılımı paketler ve markete sanki native bir uygulamaymış gibi yüklenmesini sağlar. Cross-platform ile hybrid uygulama bu noktada birbirine geçer; ikisi ayrı yöntemlerdir, ama bazı cross-platform araçları hybrid uygulama geliştirmeyi sağlar.
- **Web teknolojilerini kullanmayanlar:** Flutter Dart diliyle öne çıkar ve son dönemde React Native'in önemli rakibi olmuştur. Xamarin'de C# kullanılır. Hoca'ya göre Xamarin daha çok Windows tarafı için ortaya atılmış bir framework'tü; Windows'un mobilden geri çekilmesiyle iOS ve Android'e uygulama geliştirmeye yöneldi.

> **Ders sonrası not:** Xamarin büyük olasılıkla baştan beri iOS ve Android'i hedefleyen (Mono tabanlı) bir araçtı; Microsoft onu sonradan satın almıştır. "Önce Windows için çıktı" ifadesi tam doğru değildir.

Cross-platform "write once, run anywhere" mantığıyla çalışır: aynı kod parçasıyla birden fazla platform için kod üretir. Kodun hem Android'e hem iOS'a çevrilmesi arka planda çok iyi bir kütüphane ve yazılım altyapısı ister. Bugün React Native de Flutter da UI bileşenlerini neredeyse native gibi üretebildiklerini söylüyor. Bu değerlidir, çünkü eskiden cross-platform'un en büyük sorunlarından biri ürettiği bileşenlerin göze hitap etmemesi ve gerçek native'den belli olacak kadar ayrışmasıydı. Bugün birçok noktada native görselliği yakalanabiliyor.

**Dezavantajlar.** Framework bir native özelliği o platform için sağlamadıysa o özellik kullanılamaz; özellikle donanım kullanımında eksiklik olabilir. Hoca bunu derleyiciye benzetiyor: kod makine diline çevrilirken araya bir derleyici (ya da yorumlayıcı) girer. Derleyici ne kadar iyi olursa olsun belirli sözdizimleri için kalıp kod parçaları üretir; doğrudan alt seviye dilde yazılsaydı daha performanslı bir uygulama çıkardı. Cross-platform'da da aynı mantık vardır: üretilen kod native'e göre hız olarak bir tık geridedir, kod daha uzundur ve enerji tüketimi daha fazla olabilir.

Ama seçilen uygulamada bu fark kullanıcıya yansımıyorsa, örneğin biri 10 milisaniyede, diğeri 15 milisaniyede sonuç üretiyorsa, cross-platform süre, bellek, kaynak ve enerji açısından tatmin edici olduğu için native'e ayrıca yatırım yapmaya gerek yoktur.

### 2.3 Hybrid uygulama geliştirme

Hybrid uygulamalar da bazı cross-platform araçlarıyla üretilir ve WebKit üzerinde çalışır. Bu yüzden web ortamının, özellikle güvenlik açısından, zayıf noktalarına tabidir. Native'de güvenlik SDK ile büyük ölçüde garanti altındadır. Tarayıcıda çalışan mobil web uygulamaları ve WebKit üzerinde çalışan hybrid uygulamalar ise saldırıya her zaman bir tık daha açıktır.

### 2.4 Mobil web geliştirme

Mobil web geliştirmenin bildiğimiz web uygulaması geliştirmeden farkı yoktur; eskiden bilgisayar için geliştiriliyordu. Hoca, "mobil" kelimesinin yerine konabilecek popüler kelimeyi sordu; bir öğrencinin cevabı **responsive** oldu. Responsive tasarım, sayfanın hangi cihazda açıldıysa görsel olarak o cihazın formuna girmesidir. Eskiden web sayfaları telefonda, tablette farklı görünür; kiminde çok büyük, kiminde çok küçük kalırdı. Responsive tasarım ve HTML5 ile yazılan uygulama her türlü cihazdan erişilebilir hâle gelir.

Native'e göre avantajları: uygulama indirmek gerekmez, yer kaplamaz, kurulum yoktur ve kurulum sırasında arka planda kişisel bilgiye erişim söz konusu olmaz. Hoca örnek olarak ticaret uygulamalarını verdi: aslında ayrı bir uygulamaya ihtiyaç yoktur, ama pazarlama ve prestij gereği birçok firma native ya da en azından cross-platform bir uygulamayı markette bulundurmak ister.

**Dezavantaj.** Hoca önce sınıfa sordu. Bir öğrenci hem mobil hem bilgisayar için arayüz ayarlama sorununu söyledi; hoca bunun tam da responsive tasarımla çözülen sorun olduğunu belirtti. Bir başka öğrenci güvenliği söyledi; hoca bunun da bir seçenek olduğunu, mobil web uygulamalarında tarayıcının güvenliğine mahkûm olunduğunu ekledi, ama daha basit bir şeyi kastediyordu. Doğru cevap: **internet bağlantısı olmadan mobil web uygulaması çalışmaz.** Telefondaki uygulamalar internet olmadan da çalışabilir, mobil webde ise bağlantı olmadan hiçbir iş yapılamaz.

### 2.5 Progressive Web App

Bir öğrenci PWA'ların internet bağlantısı olmadan da çalışabildiğini hatırladığını söyledi. Hoca, PWA'nın mobil web geliştirmeden çok büyük bir farkı olmadığını, bugün web teknolojileriyle geliştirilen uygulamalara verilen bir isim olarak da karşımıza çıktığını anlattı: mobil uygulamalardan farklı olarak HTML, CSS ve JavaScript ile geliştirilen ve tarayıcıdan kullanılan uygulamalar. Bu yüzden mobil web ve PWA birbirinin yerine kullanılabilecek şekilde anılır.

"Progressive" kelimesinin neyi ilerlettiği sorusuna hoca şöyle cevap verdi: önce web geliştirme vardı, sonra mobil web ile responsive tasarım geldi. PWA ise bütün tarayıcılarla uyumlu çalışan, her tarayıcıda aynı görüntüyü ve aynı tepkiyi veren uygulama geliştirmektir. Yalnız responsive tasarımda Firefox, Safari, Chrome ya da Internet Explorer'da farklı tepkiler alınabiliyordu. PWA'nın temel hedefi bu farkları en aza indirmek ve belli standartlara uyan web uygulamaları oluşturmaktır.

> **Ek bilgi (derste anlatılmadı):** PWA'lar büyük olasılıkla genelde service worker denen arka plan betikleriyle önbellek tutar; öğrencinin söylediği çevrimdışı çalışabilme yeteneği büyük olasılıkla bu mekanizmadan gelir. Ana ekrana eklenebilme ve bildirim gönderebilme de PWA'yı sıradan mobil web sitesinden ayıran özelliklerdir.

### 2.6 Unity cross-platform sayılır mı?

**Soru:** Unity cross-platform'a girer mi? **Cevap:** Unity özellikle oyun geliştirmede kullanılır ve mobil marketin önemli bir yüzdesi oyunlardan oluşur. Unity ile geliştirilen kod her iki platforma da üretilebildiği için cross-platform olarak adlandırılabilir. Ona hybrid, mobil web ya da native denemez; bu yüzden cross-platform'a yakın durur. Oyun geliştirmede kod dönüşümünü sağlayan önemli bir platformdur.

## 3. Tekniklerin karşılaştırılması

Hoca önce karşılaştırmanın hangi kriterlerle yapılacağını sordu. Öğrencilerden hız, erişim, hangi platformlarda çalıştığı, güvenlik ve optimizasyon (native'in daha iyi optimize edilebilmesi) geldi. Hoca markete dağıtım süresi, geliştirme maliyeti ve kullanıcı deneyiminin kalitesini ekledi. Hybrid ayrı sütun olarak alınmadı, çünkü hybrid uygulamalar cross-platform araçlarıyla geliştirilir.

Tahtadaki tablo (ekrandan, 00:35:00, 00:45:00 ve 01:00:00 karelerinden birleştirildi):

| Karar kriteri | Native App | Mobile Web App | Cross-platform |
|---|---|---|---|
| Quality of UX | Excellent | Very Good | Very Good (Not as good as native apps) |
| Quality of Apps | High | Medium | Medium to Low |
| Potential Users | Limited to a particular mobile platform | Maximum, including smartphones, tablets, and feature phones | Large as it reaches to users of different platforms |
| App Development Cost | High | Low | Medium to Low |
| Security of Apps | Excellent | Depends on browser security | Not good (Better than 5 years ago) |
| Supportability | Complex | Simple | Medium to Complex |
| Ease of Updating | Complex | Simple | Medium to Complex |
| Time-to-Market | High | Medium | Short |

<!-- BELİRSİZ: Time-to-Market satırının değerleri karelerde görünmüyor; altyazıdan (00:59:42-01:01:35) kuruldu. Hoca öğrencinin "native high, cross-platform medium, mobil web short" önerisinde yerlerin değişeceğini söyleyip "burada medium, burada short" dedi ve gerekçe olarak cross-platform'un kullanıcıya daha hızlı ulaştığını anlattı. -->

### 3.1 Quality of UX

Native en üst düzeydedir (Excellent). Mobil web, responsive ve progressive tasarımdan sonra oldukça tatmin edici bir düzeydedir. Cross-platform için hoca yıllardır "not as good as native apps" ifadesini kullandığını, bunun hâlâ doğru olduğunu, ama bazı araçlarla artık çok tatmin edici kullanıcı deneyimi elde edilebildiği için "very good" yazdığını söyledi. Kullanıcı deneyimi, kaydırmanın kesintisiz olmasından görsellere ve kullanıcının alışkanlıklarına kadar birçok kriteri içerir.

### 3.2 Quality of Apps

**Soru:** Uygulama kalitesinin kullanıcı deneyiminden farkı nedir? **Cevap (öğrenci):** Örneğin uygulama çalışırken ne kadar şarj tükettiği. Hoca bunu doğruladı: kullanıcı da bataryayı önemser, ama UX daha çok kullanım deneyimini anlatır. Uygulama kalitesi kaynak kullanımını ve uygulamanın arka plandaki donanım yeteneklerini ne kadar kullandığını ifade eder.

Değerler: native High, mobil web Medium, cross-platform Medium to Low. **Soru:** Cross-platform neden ne yalnız medium ne yalnız low? **Cevap:** Bir öğrenci bazı platformlarda medium, bazılarında low olduğunu söyledi; hoca bunu doğruladı. Cross-platform araçları çok çeşitlidir. React Native ve Flutter birkaç yıl önce yeni yeni kullanılmaya başlamıştı; beş yıl önce isimleri pek anılmıyordu. PhoneGap gibi bazı araçlar ise 8-9 yıldır vardır ama geliştirdikleri uygulamanın kalitesini bir noktaya kadar taşıyabilir. Bu araçların kullanıcıları daha çok "uygulama geliştirebiliyor muyum" sorusuyla ilgilenir, performansı çok önemsemeyebilir. Bu yüzden geniş bir aralıktan söz edilir ve hangi aracın seçileceği iyi belirlenmelidir.

### 3.3 Potential Users

Native'de geliştirilen platforma bağlısınız: Android için geliştiriyorsanız potansiyel kullanıcılarınız o platformdakilerdir. Mobil web herkese ulaşmak demektir: akıllı telefonlar, tabletler, PC'ler ve feature phone'lar. Hoca önceki derste konuşulan feature phone'ları ve KaiOS'u hatırlattı: web üzerinde bir uygulamanız varsa kullanıcının akıllı telefonu olması gerekmez. Cross-platform da oldukça geniştir; eskiden Windows ve BlackBerry'yi kapsaması önemliydi, bugün iki platform kaldığı için çok büyük bir kullanıcı potansiyeline ulaşılır.

### 3.4 App Development Cost

Native'de doğal olarak yüksek, mobil webde oldukça düşüktür. Cross-platform'da bir tık daha yüksektir: CSS ve JavaScript gibi web teknolojileri kullanılıyorsa düşük maliyetle yapılabilir; ama Xamarin gibi C# ya da Flutter gibi Dart kullanan araçlarda bu yapıyı bilen birini çalıştırmak gerekir, bu da daha yüksek maliyet demektir.

### 3.5 Security of Apps

Native tartışmasız mükemmel düzeydedir. Mobil web doğrudan tarayıcı güvenliğine bağlıdır; uygulamanın güvenliği kullanılan tarayıcınınkiyle sınırlıdır. Cross-platform için "Not good" yazıldı, yanına parantezle "beş yıl öncesine göre daha iyi" notu eklendi; çünkü son yıllarda geliştirilen araçlar bu konuya çok önem veriyor.

### 3.6 Supportability

Native'de karmaşık, mobil webde basittir; bir ihtiyaç olduğunda hızlıca destek verilip düzeltme yapılır. Bakım (maintenance) olarak da düşünülebilir. Cross-platform'da "medium to complex"tir, çünkü değişiklik yapabilmek için aracın ayrıntılarına hâkim olmak gerekir.

**Soru:** Supportability ile tam olarak ne kastediliyor? **Cevap:** Bir uygulamanın zaman içinde Android ya da iOS sürümleri değiştikçe güncellenmesi ve yeni kütüphanelerle uyumlu hâle getirilmesi, yeni güvenlik özelliklerinin entegre edilmesi ya da örneğin izinlerin manifestte değil çalışma anında (runtime) alınması gerektiğinde buna uyulması gibi uzun vadeli değişimlere ayak uydurulması.

### 3.7 Ease of Updating

Burada yeni bir sürüm hazırlamaktan söz ediliyor. Native'de paketin yeniden oluşturulması gerekir; süreç daha meşakkatlidir (Complex). Mobil webde sayfada yapılan değişiklik başka hiçbir iş gerektirmeden bütün cihazlara otomatik yansır (Simple). Cross-platform'da araca bağlı olarak değişir (Medium to Complex).

### 3.8 Time-to-Market

Hoca sınıfa "high, medium, short" değerlerini nereye yerleştireceklerini sordu. Bir öğrenci native high, cross-platform medium, mobil web short dedi. Hoca bunun genelde böyle söylendiğini, ama yerlerin değişeceğini belirtti. Yanıltıcı olan ifadedir: burada uygulamanın markete yüklenme süreci değil, **kullanıcılara ulaşma süresi** kastediliyor.

Bir öğrencinin açıklaması (hoca doğruladı): cross-platform'da uygulama kısa sürede geliştirilip birçok platformda aynı anda yayınlanabilir; mobil webde ise çok sayıda kullanıcıyı aynı anda haberdar etmek pek mümkün değildir. Hoca şöyle tamamladı: cross-platform'da uygulama hem hızlı geliştirilir hem de doğrudan markete konur; kaç market varsa o kadar noktadan erişilir ve uygulama derli toplu bir dünyanın içinde yer alır. Doğru anahtar kelimelerle tanıtılırsa erişim çok hızlıdır, uygulama benzerlerinin hemen arkasında görüntülenir. Milyonlarca web sayfasının olduğu bir dünyada ise bir sayfanın fark edilmesi için bir market noktası yoktur; reklam ya da arama motoru optimizasyonu (SEO) ile öne çıkmak zaman alır.

### 3.9 Kurumlar mobil için hangi yolu seçiyor?

**Soru:** Siteler mobil ve web için ayrı geliştirmeyi mi tercih ediyor, yoksa native mi yaygın? **Cevap:** Son dönemde birçok kuruluş prestij ya da işlemleri hızlandırmak için mobil uygulamasını native ya da en azından cross-platform ile geliştiriyor. Bankacılık uygulamalarında telefonda birkaç tıkla yapılan iş, büyük ekranlar için tasarlanmış web sayfasında daha fazla kaydırma ve hareket gerektiriyor. Güvenlik de bir etken: tarayıcının sağladığı güvenlikle yetinmeyip native'in daha güvenli yapısını kullanmak için e-ticaret firmaları da native tarafa kayıyor. Tamamen sanal hizmet verenler çoğu zaman uygulama yazdırmayıp mobil site tasarlatmayı tercih edebiliyor; yani kimi native uygulamayı, kimi mobil webi seçiyor.

## 4. Bir cross-platform framework'ün gereksinimleri

Hoca bir soru ortaya attı: bugün piyasaya React Native'in ve Flutter'ın rakibi olacak bir cross-platform framework çıkaracak olsanız tasarım kriterleriniz, gereksinimleriniz neler olurdu? Tahtadaki liste (ekrandan, 01:20:00):

- Mobile programming language
- Multiple mobile platform support
- Rich user interface
- Security
- Power consumption
- Accessing built-in features
- Back-end communication

Sözlü olarak listeye open source da eklendi (01:20:20).

### 4.1 Programlama dili, çoklu platform desteği ve zengin arayüz

İlk öneri programlamasının kolay olmasıydı: seçilecek programlama dili kolay kodlanabilir olmalıdır. İkinci öneri "responsive" idi; hoca bunun tam istenen anlamı vermediğini söyleyip "multiple mobile platform support" diye düzeltti: framework o anda yaygın olan mobil platformları desteklemeli, bugün iOS ve Android, yarın yeni bir platform gelirse onu da desteklemelidir. Üçüncü öneri arayüzün kolay ve güzel hazırlanabilmesiydi; hoca bunu "rich user interface" diye yazdı ve olmazsa olmazlardan saydı.

### 4.2 Güvenlik ve güç tüketimi

Framework'ün ürettiği, dönüştürdüğü kodlar güvenlik açığına neden olmamalıdır. Üretilen kodun telefonda çalışırken tükettiği enerji de çok önemlidir.

### 4.3 Yerleşik özelliklere erişim

Bir öğrenci Android'e yeni gelen karanlık modun (night/dark mode) desteklenmesini örnek verdi. Hoca bunu genelleştirdi: sensör verisine ulaşmaktan kamerayı kullanmaya kadar native'de yapılabilen bütün düşük seviye işler ve işletim sistemi düzeyinde SDK ile gelen özellikler desteklenmelidir. Bu yüzden cross-platform araçları sürekli güncellenmelidir.

Bir başka öğrenci donanıma yakın bir örnek verdi: telefonların kameraları çok farklı olabildiği için bazı uygulamalar fotoğrafı doğrudan kameradan almak yerine kamera ekranının görüntüsünü yakalıyordu; bazı sosyal medya uygulamalarının yalnız bir marka telefonda iyi fotoğraf çektiği tartışmalarının nedeni, geliştiricilerin yaygın donanıma göre geliştirme yapmasıydı. Hoca bunu "donanım farklılıklarının gözetilmesi" olarak "accessing built-in features" altına bir alt başlık olarak koydu. Cross-platform'da donanım yeteneklerini kullanabileceğiniz bir yazılım dönüşümüne muhtaçsınız; karşı taraf ne kadar iyi yazılım geliştirirse geliştirsin, donanımın yeteneklerinden yararlanılmazsa üretilen yazılım güdük kalır. Hoca yine iyi derleyiciyle kötü derleyici arasındaki fark benzetmesini kullandı: donanım desteği ne kadar fazlaysa platform o kadar tercih edilir.

### 4.4 Front-end ve back-end

**Soru:** Back-end ile front-end arasındaki fark nedir? **Cevap (öğrenci):** Front-end kullanıcının uygulamayla yüz yüze geldiği kısım, back-end arkada çalışan "beyin", motor. Öğrenci front-end'i ekranda görülen şey ve bir butona tıklanınca olan şey diye açtı. Hoca şöyle toparladı: front-end geliştirici yalnız tasarımla değil, kullanıcının isteklerini ve kullanıcıya gidecek mesajları kontrol eden, ön plandaki verinin alınması ve gösterilmesiyle ilgilenen kişidir. Back-end geliştirici ise verileri arka planda işleyen kodu yazan ve sunucu bağlantısı varsa onu düzenleyen kişidir. Bir öğrenci, program global çalışacaksa sunucu tarafının da gereksinimlerin içinde olduğunu ekledi; hoca doğruladı.

### 4.5 Back-end iletişimi ve veri yönetimi

Telefonda toplanan veri bazen telefonda işlenir, bazen arka plandaki sunucuya, veritabanına gönderilir. Bazı veriler çok büyüktür; sonradan kullanılmayacaksa toplu göndermek tercih edilmez, en iyisi veriyi işleyip aktarmaktır. Ayrıca kesintiler olur: veri gönderilirken şarj bitebilir ya da bağlantı kopabilir. Çözüm, veriyi önce telefonda depolayıp sunucuya aktarmayı doğru organize etmektir: kesinti olursa aktarılmayan veri telefonda kalır, sorun giderilince aktarım kaldığı yerden devam eder.

Uygulamalar veriyi hemen göndermez, farklı zamanlar seçer. **Soru:** Uygulamalar ne tür zamanlarda veri aktarmayı tercih eder? **Cevap:** Bir öğrenci bir mesajlaşma uygulamasının yedeği gece yaptığını, bir başkası telefonun şarja takıldığı anı söyledi. Hoca bunların işletim sistemlerinin sunduğu temel özellikler olduğunu, ama önemli olanın geliştiricinin bunları kullanması olduğunu belirtti. Uygulama çok büyük veri gönderecekse verinin gerçek zamanlı gitmesinin kritik olup olmadığı analiz edilmeli; gün sonunda mı, üç gün sonra mı gönderilebileceğine karar verilmelidir. Buna göre Wi-Fi ya da baz istasyonu üzerinden gönderme kullanıcıya seçenek olarak sunulabilir. Telefonda veri saklama yöntemleri (veritabanı, dosya sistemi, dahili ve harici bellek) ileriki haftalarda işlenecek.

Bir öğrenci internet kopmasının iki tarafı da ilgilendirdiğini, e-ticaret sitelerinde sepete eklenen ürünün bağlantı kopsa ya da telefon yeniden başlatılsa bile sepette durduğunu, yani verinin türüne göre iki tarafta da saklanabildiğini söyledi. Hoca bunu müşteri memnuniyetine bağladı: on ürün koyduğunuz sepet bir kopmadan sonra yeniden önünüze çıkıyorsa bu ciddi bir mutluluk kaynağıdır, çünkü her şeyi yeniden toplamak zaman alır. Uygulamalar yapılan işi belli oranda saklayabilmelidir; ne kadar saklanacağı uygulamaya ve telefonun yeteneklerine göre analiz edilir.

Çok sayıda görsel içeren uygulamalarda görsellerin telefona yüklenme yöntemleri önemlidir. Örneğin bin kişilik bir listenin tamamı bir anda yüklenmez; eskiden ListView ile yapılan bu iş RecyclerView ile, kullanıcı gezdikçe ilgili kısımların bilgisinin parça parça çekilmesiyle yapılır. Sunucu tarafının da buna uygun olması kritik bir tasarım ayrıntısıdır. Bütün bu veri saklama yöntemlerinin ve kütüphanelerinin cross-platform aracında da sunulmuş olması gerekir.

### 4.6 Açık kaynak

Hoca listeye open source'u ekledi: açık kaynak olmak topluluk desteği demektir ve framework'ün zenginleşmesini sağlar. Belli bir noktadan sonra bu ürünler Linux'ta olduğu gibi belirli kişilerce alınıp farklı sürümleri yaratılabilir.

## 5. Cross-platform uygulama geliştirmenin genel mimarisi

Hoca web teknolojileriyle geliştirme yapılan bir cross-platform aracın genel mimarisini çizdi (ekrandan, 01:25:00). Katmanlar yukarıdan aşağıya:

```text
Applications developed using web technologies
Cross Platform Framework
  [Plug-ins] [JavaScript API] [UI Components]
Operating Systems
  [Android API] [iOS API] ...
Hardware Abstraction Layer
Hardware
```

Bu yapıda API'ler çok önemli yer tutar; framework'ün zenginliği geliştirilen API'ler üzerinden ortaya konur. Ek olarak UI bileşenleri vardır. Framework katmanı (tahtada taranmış olan kısım) aracın kalbidir ve alt planda Android API'leri ve iOS API'leriyle ilişki kurar. Alttaki yeni Android ya da iOS API'lerinden ne kadar fazlası desteklenir ve yazılan kod bunlara dönüştürülebilirse araç o oranda güçlenir.

Ama araya konan bu katman kodun büyümesine ve uygulamanın belli oranda daha fazla enerji tüketmesine neden olabilir. Bu kısım ne kadar iyi düzenlenirse uygulama o kadar iyi olur. Her iki platform (ve diğerleri) için kod yazmak gerektiğinden, hangi tarafa öncelik verildiyse o tarafta daha optimize kod üretme şansı olur.

## 6. Mobil programlama dilleri

Hoca mobil uygulama geliştirmek için kullanılabilecek dilleri sordu. Öğrencilerden C, C#, C++, Objective-C, Kotlin, Java, Swift gibi cevaplar geldi.

### 6.1 JavaScript

**Soru:** Bunlar arasında mobil uygulama geliştirmede bir numara hangisidir? **Cevap:** Tartışmasız JavaScript. Bugün cross-platform araçlarının en çok tercih ettiği dildir; mobil webde de kullanılır.

**Soru:** JavaScript için framework'ler var mı, framework neden önemli? Bir öğrenci Node.js'i örnek verdi. Bir başka öğrenci framework'ün belli bir standarda uymak için kullanıldığını söyledi; hoca doğruladı: framework'ler hem güvenlik düzeyi açısından hazır yapılar sağlar hem de yapılacak işleri hazır yapı olarak sunar. Böylece daha az kod yazılır ve uygulama güvenlik açısından standartlara daha uygun olur.

> **Ders sonrası not:** Derste Node.js bir JavaScript framework'ü örneği olarak geçti; Node.js büyük olasılıkla daha doğru biçimde JavaScript'i sunucu tarafında çalıştıran bir çalışma ortamıdır (runtime). React, Angular, Vue ya da Express gibi araçlar framework/kütüphane örnekleridir.

**JavaScript'in artıları ve eksileri** (öğrencilerden toplandı, hoca tamamladı):

- Artılar: hızlı geliştirme ve kolay düzenleme; rahat öğrenilir; çok yaygın olduğu için her ihtiyaca uygun framework bulunabilir.
- Eksiler: script dili olduğu için belli bir performans eksikliği vardır; üçüncü parti yazılımlarla manipüle edilebilir (güvenlik sorunu); istemci tarafında tarayıcının desteğine bağlı olduğu için tarayıcıya göre farklı deneyimler yaşatabilir ("Chrome'da şöyle oldu, Firefox'ta böyle oldu"); farklı cihazlarda tutarsızlık olabilir.

### 6.2 Java

Bir öğrenci Java'nın bytecode kullandığı için C'ye göre biraz düşük, JavaScript gibi dillere göre daha yüksek performanslı olduğunu ve sanal makine sayesinde birçok platformda çalışabildiğini söyledi. Hoca şöyle toparladı: Java'nın temel özelliği taşınabilir ve platformdan bağımsız olmasıdır; kendi sanal makinesini kullanır. Bu dil hem derleyiciye hem yorumlayıcıya sahiptir, yani hem derlenen hem yorumlanan bir dildir: önce derlenip bytecode oluşturulur, sonra bytecode yorumlanarak sanal makinede çalışır.

Java, Google'ın Android için belirlediği ve uzun yıllardır kullanılan dildir; bu derste de kullanılacak. Artı ve eksiyi bir arada barındıran bir özelliği garbage collector'dır: bellekte boşta nesne bırakmaz, bu iyidir; ama arka planda sürekli kontrol eden bir yapı olduğu için Java'yı yavaşlatır ve kaynak tüketimini artırır. Hoca'ya göre Java'nın en büyük maliyeti kaynak tüketimidir.

### 6.3 Kotlin

Java'nın hantal yapısı nedeniyle Google yeni bir dili öne çıkardı: 3-4 yıldır kullanımda olan Kotlin. Daha basit bir sözdizimi vardır, daha az kod yazarak uygulama geliştirilir ve Java'nın bazı eksiklerini giderir. Bir iki yıl önce bu kadar net değildi, ama artık Android tarafında Kotlin'in tercih edilmesi gerektiği birçok kaynakta görülebilir. Kotlin'in de bir öğrenme süreci vardır: hocanın benzetmesiyle Java biraz daha C'ye, Kotlin biraz daha TypeScript'e benzer.

> **Hocanın vurgusu:** Bugün Android tarafında yeni bir uygulama geliştirirken yavaş yavaş Kotlin'i tercih etmek gerekiyor.

### 6.4 C/C++ ve C#

C++ öğrenmesi zor, daha düşük seviyeli bir dildir; ama performansının yüksek olduğu net olarak söylenebilir. Android'de C ya da C++ ile bir iş kütüphane hâline getirilip Java ya da Kotlin'den çağrılabilir; bu önemli bir imkândır. C# daha çok Xamarin'de kullanılır; Windows mobil dünyada artık bulunmadığı için çok sık kullanılan bir dil olmaktan çıkmıştır.

### 6.5 Python

**Soru:** Python daha çok hangi uygulamalar için kritiktir? Bir öğrenci Python'da mobil için de kullanılabilen Kivy adlı bir cross-platform framework olduğunu, bir başka öğrenci daha çok makine öğrenmesinde kullanıldığını söyledi. Hoca: Python veri işleme için çok zengin kütüphane sunan, web uygulaması geliştirmede de sık kullanılan bir dildir. Yorumlayıcı yapıdadır, alt tabanı C'dir. Mobil uygulama geliştirmede çok performanslı olmadığı için şu an yoğun kullanılmıyor.

Dersin ilerleyen kısmında hoca Python'a geri döndü. **Soru:** Python çok yeni bir dil değil, 1990'larda ortaya çıktı; bugün neden bu kadar yaygın? **Cevap:** Bir öğrenci kütüphane sayısını söyledi; hoca genişletti: veri işlemeye yönelik çok sayıda hazır kütüphane (pandas, scikit-learn gibi), veri biliminin yaygınlaşması, veriyi ele alış ve saklayış biçimi, kolay kodlanması, C'nin karmaşık yapısından ve Java'nın hantallığından kurtulmuş olması bu dilin önünü açtı. Bugün makine öğrenmesi, derin öğrenme ve veri işleme denince ilk akla gelen dildir; iki satır kodla çok iş yapılabilir. Hoca'ya göre Python'ın mobil programlama için şu an bir geleceği görünmüyor, ama web, masaüstü ve veri bilimi tarafında yoğun kullanılıyor.

### 6.6 Swift ve Objective-C

**Soru:** Swift, Objective-C'den farklı olarak ne sunuyor? Bir öğrenci daha kolay sözdizimini söyledi. Hoca: iOS tarafındaki en büyük sorun Objective-C'nin kolay öğrenilmemesi, bu yüzden daha uzun kod yazılması ve geliştirme-dağıtım sürecinin uzamasıydı. Apple bu sorunu gidermek için Swift'i ortaya attı ve JavaScript'in kolay kodlanabilirliğine benzer bir mantık kurmaya çalıştı. Bugün iOS'ta uygulama geliştirmek eskiye göre daha kolaydır. Swift, Objective-C'nin yetersiz kaldığı noktaları ve bazı hatalarını ortadan kaldırdı, özellikle güvenlik tarafında önemli katkı sağladı. Bugün birçok geliştirici Objective-C yerine Swift'i tercih ediyor; Objective-C ile hâlâ geliştirme yapılabilir, ama iOS'un bazı yeni özelliklerini sağlamadığı için onu bilenler de yavaş yavaş Swift'e kayıyor.

**Soru:** iOS'ta geliştirme ortamı nedir? **Cevap:** Xcode. Bunun için macOS işletim sistemli bir Mac gerekir. iOS'ta geliştirme için hem telefona hem geliştirme ortamına ihtiyaç olduğundan ciddi bir maddi yatırım gerekir.

### 6.7 HTML5

Mobil web için çok kritik bir teknoloji HTML5'tir. **Soru:** HTML5, eski HTML'e göre ne yenilikler getiriyor? Bir öğrenci HTML5 ile animasyona, videoya kadar varan yetenekleri örnek verdi (eskiden video ya da GIF ile yapılan şeyler). **Soru:** HTML5 hangi teknolojinin yerini almaya çalışıyor? **Cevap:** Adobe Flash Player. Flash'ın birçok yerde desteğinin çekilmesi ve hantal yapısı nedeniyle yeni bir alternatif gerekiyordu; HTML5 bu boşluğu doldurdu.

Bir öğrenci HTML5'te görsel düzenlemelerin CSS'e bırakıldığını, bir başkası reklamlarda kullanılan oynanabilir reklamların (playable ads) HTML5 ile geliştirildiğini söyledi. Hoca HTML5 ile gelen başka başlıkları saydı: WebSocket, konum bilgisini kullanmayı sağlayan geolocation, WebRTC, Web Messaging, Web Storage, Web SQL Database ve ses-video desteği. Daha önce HTML yalnız bir işaretleme dili olarak sayfanın görüntülenmesine yardım ediyordu; HTML5 medya ve iletişim yeteneklerini üzerine alıp standartlaştırarak sunuyor. Hoca'ya göre önümüzdeki dönemde daha yaygın kullanılacak.

> **Ek bilgi (derste anlatılmadı):** Web SQL Database belirtimi büyük olasılıkla W3C tarafından terk edilmiştir ve tarayıcılardan kaldırılmaktadır; tarayıcıda yapılandırılmış veri saklamak için bugün IndexedDB kullanılır.

### 6.8 Diğer diller

Dart'ın Flutter tarafından kullanıldığı ve C#'ın Xamarin'in dili olduğu hatırlatıldı. Hoca Ruby ve Rust gibi dillerin kendi ekosistemlerini yaratıp ileride Python'ın yakaladığı çıkışı yakalayıp yakalayamayacaklarının görüleceğini, Go (Golang) dilinin de bulunduğunu söyledi.

## 7. Mobil uygulama kategorileri

Hoca Android mimarisine geçmeden önce mobil uygulama kategorilerini ve neden önemli olduklarını sordu. Öğrencilerden gelen ve hocanın eklediği kategoriler:

- Oyunlar
- Sosyal medya
- Finansal uygulamalar (bankacılık ve türevleri bu başlık altında)
- Productivity ve business uygulamaları
- Kişisel uygulamalar, eğitim, sağlık
- Donanımı kullanan uygulamalar (sensör verisiyle su terazisi, pusula)
- Akıllı ev yönetimi (smart home, smart transportation başlıkları altında)
- Food and drink, shopping, entertainment, haberler, navigasyon, spor, hava durumu

Oyun kategorisinin altı için öğrencilerden artırılmış gerçeklik oyunları (Pokémon Go gibi), hyper casual oyunlar, online ve offline oyunlar, multiplayer oyunlar geldi. Hoca, iyi bir ontoloji kurulursa en tepede online-offline ayrımının yapılmasının önemli olduğunu, online oyunların son yıllarda büyük artış gösterdiğini, çünkü herkesin birbiriyle yarışmak istediğini söyledi. iOS ve Google'ın marketlerinde kategorilerin farklı olduğu görülür.

### 7.1 Kategoriyi bilmek neden önemli?

Öğrencilerden gelen cevaplar: kategoriye göre geliştirmeyi kolaylaştıran araçlar seçilebilir (oyun için Unity gibi bir oyun motoru); her sektörün kendine özgü ihtiyaçları vardır ve diğer uygulamaların kullanıcı deneyiminde tecrübe ettikleri şeylerden ilham alınabilir; bir oyundan beklenenle bir sosyal medya uygulamasından beklenen farklıdır; kullanılacak teknolojileri araştırırken hangi kategoride neye ihtiyaç olduğu bilinmelidir.

Hoca iki noktada topladı:

- **Fizibilite:** Hangi kategoride geliştiriliyorsa o kategorinin temel ihtiyaçları ve olması gereken özellikler, o kategorideki uygulamalar incelenerek belirlenir.
- **Yayınlama ve hedef kitle:** Uygulama marketi seçilen kategori altında yayınlanır, yani hedef kitleye karar verilir. Hocanın hatırladığına göre Android bir kategori seçtirir; iOS ise bir birincil ve bir ikincil (secondary) kategori seçtirir. Doğru kategori kullanıcıların kategori içinde ararken uygulamayı bulmasını kolaylaştırır. Bazen stratejik olarak uygulamayı foto-video yerine entertainment kategorisine koymak farklı kitlelere ulaştırır.

### 7.2 Bölgesel farklar

Dünyanın farklı bölgelerinde farklı uygulamalar popülerdir ya da dünya çapında kullanılan bazı uygulamalar bazı yerlerde kullanılmaz. Hocanın örneği Çin'dir: arama motorundan anlık mesajlaşmaya kadar kendi uygulamalarını kullanmak bir devlet politikasıdır. Bir mesajlaşma uygulamasının sözleşme değişikliği tartışmasından sonra kullanıcıların bir anda Signal ve Telegram gibi alternatiflere yönelmesi de, uygulama tercihlerinin politikalarla şekillenebileceğini gösteriyor. Bu yüzden bir oyun ya da uygulama geliştirirken Uzak Doğu, Güney Amerika ya da Meksika gibi hangi bölgenin hedeflendiği önemlidir: her toplumun kendi karakteri ve tercih ettiği kategoriler vardır; bazen ekranlar oranın şartlarına göre tasarlanmalıdır. Dünya çapında bir uygulamada dil de ayarlanmalıdır; Android bunun için gerekli imkânı sağlar, geliştiricinin yalnız ilgili çevirileri yapması gerekir.

### 7.3 Hangi alanlarda fırsat var?

Hoca, bugün uygulama geliştirecek olsalar hangi türün artık eskimiş, hangisinin iş yapar olduğunu sordu. Öğrencilerden gelen fikirler:

- Pandemiyle herkes alışverişi internetten yapmaya başladı; küçük esnafın ve bakkalların online dünyaya geçişini sağlayacak, onların ekonomisine uygun uygulamalar. Hoca doğruladı; bu alanda uygulamalar var, ama daha özel uygulamalar geliştirilebilir.
- Sosyal medyaya girmek zor, çünkü dev firmalar çok büyük bütçelerle çalışıyor; oyuna girmek daha kolay, çünkü kullanıcıya bir şey satın aldırmadan reklamla para kazanılabiliyor. Hoca iki tespiti de güzel buldu: sosyal medyada önce metin, sonra fotoğraf, sonra video paylaşımı geldi, kısa videolar (TikTok gibi) çıktı; bundan sonra neyin paylaşılacağı merak konusu. Multimedya içerik çok büyüdüğü için bu içeriğin yönetimiyle ilgili bir şeyler yapılabilir.
- Sanal gerçeklik ve artırılmış gerçeklik: e-ticaretin artmasıyla mağazada ürün denemek mümkün olmuyor; bir e-ticaret firmasının denemesinde görüntü işlemeyle odadaki yüzey belirlenip ürün kameraya uzaklığa göre gerçek ölçüsünde yerleştiriliyor. Hoca, pandemi nedeniyle ürünü yerinde görmek zor olduğu ve bazı kişiler ürünü kendi ortamında görmeden karar veremediği için artırılmış gerçekliğin "yakışır mı, nasıl durur" yaklaşımıyla yaygınlaştığını söyledi.
- Bir öğrenci, kişisel verisini bir sosyal medya şirketine ancak karşılığında ödeme yapılırsa gönderen bir girişim fikrini anlattı. Hoca, veri paylaşımıyla ilgili yeni düzenlemeler nedeniyle verinin ileride büyük olasılıkla ticaretinin de yapılacağını söyledi.

Hoca kazanma modellerine de değindi: bugün dünyada ürün satmaktan çok abonelik (subscription) modeli işliyor; buna reklam gelirleri ekleniyor. Oyun dünyasında oyun ne kadar çok kişiye ulaşıyorsa o kadar çok reklam geliri elde ediliyor; reklam aracılığını Google yapıyor, reklamı diğer firmalar veriyor.

### 7.4 Veri seti kaynakları

Hoca araştırmalarda veri ihtiyacı için Google'ın bir hizmetinden söz etti. Öğrenciler Google Analytics ve Kaggle'ı söyledi. Hoca Google'ın veri seti arama hizmetini tanıttı: Google Scholar'da makale, bildiri, patent ve kitap arandığı gibi burada da anahtar kelimelerle (örneğin COVID-19 ya da kanserli hücre görüntüleri) veri seti aranabilir. Kaggle da bu alanın öncülerinden biridir. Veri toplamak kolay olmadığı için bu kaynaklar faydalıdır.

> **Ders sonrası not:** Hoca adresi "datasearch.research.google.com" diye söyledi; Google'ın veri seti arama hizmetinin adresi büyük olasılıkla `datasetsearch.research.google.com`'dur (Google Dataset Search).

### 7.5 Mobil teknolojilere bakış

Hoca ilk üç haftalık genel bakışı şöyle bağladı: bugün mobil uygulama on yıl önceki bakış açısıyla geliştirilemez. Sensörler kullanılmalı; insan hayatına daha doğrudan dokunan, konum tabanlı ve medikal sistemlerle entegre olabilen uygulamalar geliştirilmeli. Fark bu doğrultuda yaratılabilir. Oyun sektörü ise ayrı bir alandır.

## 8. Android işletim sisteminin mimarisi

Hoca Android mimarisinin kaç katmandan oluştuğunu sordu ve katmanları kabaca anlattı: en altta bir çekirdek katmanı; çekirdekle bağlantıyı sağlayan ve donanıma erişimi kolaylaştıran bir donanım soyutlama katmanı; native C ve C++ kütüphanelerinin ve kodları çalıştıran Android Runtime'ın (eski adıyla Dalvik Virtual Machine) bulunduğu katman; Content Provider, Activity, Location, Telephony gibi manager'lar üzerinden hizmet sunan framework katmanı; en üstte standart bir Android telefonla gelen sistem uygulamalarının katmanı. Sonra bu yapıyı tahtaya çizdi (ekrandan, 02:30:00):

```text
System Apps
  [Dialer] [Email] [Calendar] [Camera] [...]
Java API Framework
  [Content Provider] [View System]
  Manager: [Activity] [Location] [Package]
           [Notification] [Telephony] [Window]
Native C/C++ Libraries                 | Android Runtime
  Webkit  OpenMAX AL  Libc             |   Android Runtime (ART)
  Media Framework  OpenGL ES  ...      |   Core Libraries
Hardware Abstraction Layer (HAL)
  Audio  Bluetooth  Camera  Sensors  ...
Linux Kernel
  Drivers
  Power Management
```

### 8.1 System Apps

En üst katmanda dialer, e-posta, takvim, kamera gibi sistem uygulamaları bulunur. Bunlar mimarinin en üst seviyede doğrudan sunduğu yazılımlardır.

### 8.2 Java API Framework

Hemen altında bu derste asıl kullanılacak API framework katmanı vardır. Önümüzdeki haftalarda ayrıntısı görülecek yapılar bu katman sayesinde kullanılır. Başta Activity olmak üzere Location, Package, Notification, Telephony ve Window manager'ları sayılabilir; tahtada ayrıca Content Provider ve View System yer alıyor. Manager'lar uygulamaya o konuyla ilgili bütün metotları ve öznitelikleri sağlar.

**Soru:** Bazı üreticiler dışında neredeyse bütün telefonlarda bulunan Google servisleri hangi katmanda yer alır? **Cevap:** Bir framework yapısı olduğu için Java API framework'ün bulunduğu katmanda konumlanır. Biri telefonun yerel yeteneklerine erişmek için, diğeri çevrimiçi yeteneklere erişmek için kullanılan, aynı seviyede iki yapı olarak düşünülebilir.

**Soru:** Sisteme daha çok müdahale etmeyi sağlayan ve root yetkisi gerektiren harici framework'ler (Xposed gibi) de bu katmanda mı olur? **Cevap:** Hoca bu framework'ü bilmediğini, adının sohbetten gönderilmesini istediğini ve inceleyip fikrini sonra belirteceğini söyledi.

### 8.3 Native C/C++ kütüphaneleri ve Android Runtime

Bu katmanda daha düşük seviyede kodlama yapılabilen native C/C++ kütüphaneleri vardır. Başında WebKit gelir: hybrid uygulamaların çalışmasını sağlayan kütüphanedir. Grafik işlemleri için kütüphaneler (OpenGL ES), C kodlarını çalıştırmak için kütüphaneler (Libc), kamera ve video gibi işlemler için Media Framework ve OpenMAX AL burada sıralanır.

Aynı seviyede ayrı bir blok olarak Android Runtime çizilir. Altında iki kısım vardır: yine Android Runtime (ART) diye adlandırılan çalışma ortamı ve uygulamanın çalışması için gereken temel kütüphaneler (Core Libraries). Android Runtime eskiden Dalvik Virtual Machine idi; Dalvik, Java Virtual Machine'in sadeleştirilmiş bir versiyonuydu. Belli bir sürümden beri bunun yerine Android Runtime kullanılıyor; daha da sadeleştirilerek performansı artıran bir yapı tasarlandı.

> **Ek bilgi (derste anlatılmadı):** ART büyük olasılıkla Android 4.4'te deneysel olarak geldi ve Android 5.0 (Lollipop) ile Dalvik'in yerini tamamen aldı. Dalvik, Java bytecode'u yerine kendi DEX biçimindeki kodu çalıştıran, kayıt (register) tabanlı bir sanal makineydi.

### 8.4 Hardware Abstraction Layer ve Linux Kernel

Hardware Abstraction Layer (HAL), ses, Bluetooth, kamera ve sensörler gibi donanıma erişilmesi gereken yapılara erişim imkânı sağlar. Onun altında Linux çekirdeği ve içindeki sürücüler (driver) vardır: USB, Wi-Fi gibi donanıma erişimi sağlayan sürücüler. En alt katmanda ayrıca kritik bir parça olarak güç yönetimi (power management) yer alır. Bu mimarinin ayrıntısına Android'in geliştirici sitesinden (developer.android.com) ulaşılabilir.

### 8.5 AOT ve JIT derleme

Hoca Android Runtime yapısında kullanılan iki kavramı, Ahead-of-Time (AOT) ve Just-in-Time (JIT) derlemeyi sordu.

> **Hocanın vurgusu:** AOT ve JIT çok önemlidir; iki farklı yaklaşımı temsil eder.

Ders bitiminde bir öğrencinin isteği üzerine hoca kısa bilgi verdi: Android ilk başta JIT derleme kullanıyordu; bu, uygulama her kullanılacağı zaman açılırken derlenmesi demekti ve performansı düşürüyordu. AOT daha sonra geldi: uygulama indirildiğinde derlenip kullanıma hazır hâle getirilir, böylece anında, performans kaybı olmadan çalışır. Sakıncası, derlenmiş kodun çok yer kaplamasıdır. Bugün ikisinin ortası bir çözüm kullanılıyor.

> **Ek bilgi (derste anlatılmadı):** Dalvik büyük olasılıkla başlangıçta yorumlayıcıyla çalışıyordu, JIT Android 2.2 ile eklendi. ART (Android 5.0) uygulamaları yükleme anında AOT ile derledi; Android 7.0'dan beri JIT ile çalışmaya başlayıp sık kullanılan kodu sonradan profil tabanlı AOT ile derleyen karma bir yöntem kullanılıyor. Derste geçen "ortası bir çözüm" büyük olasılıkla budur.

**Soru:** Android'deki "Dalvik cache" yapısı bununla mı ilgili? Android ilk kurulurken ya da uygulama yüklenirken bir önbellek oluşturuluyor. **Cevap:** Evet, doğru. Hoca şöyle bağladı: uygulamaların boyutları büyüdü; APK kullanılırken farklı diller ve farklı telefon boyutları için bütün bilgiler aynı APK'nın içinde saklanıyordu ve bu boyutu çok büyütüyordu. İlk aşamada uygulama yüklenirken derlenip çalışmaya hazır tutuldu ki performans sorunu olmasın. Sonra paket yapısı da değişti: Android App Bundle ile telefona yalnız o telefonun tipine uygun dosyalar aktarılıyor. Böylece örneğin 50 MB yerine 10 MB telefon için yeterliyse yalnız o dosyalar aktarılıyor ve ciddi bir kazanç sağlanıyor. Ayrıntılar sonraki derste verilecek.

> **Ders sonrası not:** Hoca App Bundle için "ciddi derecede bir performans kazancı" dedi; buradaki kazanç büyük olasılıkla daha çok indirme ve depolama boyutundadır, çalışma hızında değil.

## Örnek Sorular

1. (derste sözlü, 00:16:39) Mobil web geliştirmenin en büyük dezavantajı nedir?

   > **Cevap (derste verildi):** İnternet bağlantısı olmadan çalışmaz. Telefona kurulu uygulamalar bağlantısız çalışabilir, mobil webde ise bağlantı olmadan hiçbir iş yapılamaz. Ayrıca güvenlik tarayıcının güvenliğiyle sınırlıdır.

2. (derste sözlü, 00:21:44) "Progressive web app" adındaki "progressive" neyi ilerletiyor; PWA'yı mobil webden ayıran nedir?

   > **Cevap (derste verildi):** Web geliştirmeden mobil webe geçişte responsive tasarım geldi. PWA bir adım daha ileri giderek bütün tarayıcılarda aynı görüntüyü ve aynı tepkiyi veren, standartlara uygun uygulama geliştirmeyi hedefler.

3. (derste sözlü, 00:31:02) Karşılaştırma tablosunda "Quality of Apps" ile "Quality of UX" arasındaki fark nedir? Cross-platform için neden "Medium to Low" yazılmıştır?

   > **Cevap (derste verildi):** UX kullanım deneyimidir; uygulama kalitesi batarya tüketimi, kaynak kullanımı ve donanım yeteneklerini kullanma düzeyidir. Cross-platform araçları çok çeşitli olduğu için kalite araca göre medium ile low arasında değişir.

4. (derste sözlü, 00:59:42) Time-to-Market satırına native, mobil web ve cross-platform için "high, medium, short" değerlerini yerleştirin.

   > **Cevap (derste verildi):** Native high, mobil web medium, cross-platform short. Time-to-market, markete yükleme süresi değil kullanıcıya ulaşma süresidir; cross-platform uygulama hem hızlı geliştirilir hem markette hemen bulunur, bir web sayfasının fark edilmesi ise zaman alır. <!-- BELİRSİZ: değerler karelerde görünmüyor, altyazıdan kuruldu. -->

5. (derste sözlü, 01:03:08) React Native ve Flutter'a rakip bir cross-platform framework tasarlasaydınız gereksinimleriniz neler olurdu?

   > **Cevap (derste verildi):** Kolay bir mobil programlama dili, çoklu mobil platform desteği, zengin kullanıcı arayüzü, güvenlik, düşük güç tüketimi, yerleşik özelliklere (sensör, kamera, donanım farkları) erişim, back-end iletişimi ve açık kaynak olması.

6. (derste sözlü, 01:15:03) Uygulama kullanıcıdan topladığı veriyi sunucuya gönderirken şarj biterse ya da bağlantı koparsa ne yapılmalı; uygulamalar veriyi hangi zamanlarda göndermeyi tercih eder?

   > **Cevap (derste verildi):** Veri önce telefonda saklanmalı, kesintiden sonra aktarım kaldığı yerden sürmelidir. Gönderim için gece ya da telefonun şarja takılı olduğu zamanlar seçilebilir; gerçek zamanlı gönderimin gerekip gerekmediğine göre Wi-Fi ya da mobil şebeke seçeneği sunulabilir.

7. (derste sözlü, 01:28:09) JavaScript'in mobil geliştirmedeki artıları ve eksileri nelerdir?

   > **Cevap (derste verildi):** Artılar: hızlı geliştirme, kolay öğrenme, her ihtiyaca uygun framework. Eksiler: script dili olduğu için performans eksikliği, üçüncü parti yazılımlarla manipüle edilebilmesi, tarayıcıya ve cihaza göre farklı davranabilmesi.

8. (derste sözlü, 01:52:32) HTML5 hangi teknolojinin yerini almaya çalışıyor ve hangi yetenekleri standartlaştırıyor?

   > **Cevap (derste verildi):** Adobe Flash Player'ın yerini aldı. Video, ses, animasyon, WebSocket, geolocation, WebRTC, Web Messaging, Web Storage ve Web SQL Database gibi medya ve iletişim yeteneklerini standartlaştırdı.

9. (derste sözlü, 02:03:16) Mobil uygulama kategorilerini bilmek uygulama geliştirirken neden önemlidir?

   > **Cevap (derste verildi):** Kategorinin temel ihtiyaçları ve olması gereken özellikler o kategorideki uygulamalar incelenerek belirlenir (fizibilite). Uygulama markete bir kategori altında konur ve bu hedef kitleyi belirler; Android tek, iOS birincil ve ikincil kategori seçtirir.

10. (derste sözlü, 02:18:19) Android işletim sistemi mimarisi kaç katmandan oluşur? Katmanları sırayla yazın.

    > **Cevap (derste verildi):** Yukarıdan aşağı System Apps; Java API Framework; Native C/C++ Libraries ile aynı seviyede Android Runtime (ART ve Core Libraries); Hardware Abstraction Layer; Linux Kernel (sürücüler ve güç yönetimi).

11. (derste sözlü, 02:27:58) Ahead-of-Time ve Just-in-Time derleme nedir?

    > **Cevap (derste verildi):** JIT'te uygulama her açılışta derlenir ve bu performansı düşürür. AOT'ta uygulama yüklenirken derlenip hazır tutulur; hızlı açılır ama derlenmiş kod daha çok yer kaplar. Bugün ikisinin ortası bir yöntem kullanılır.

## Dersin Toparlaması

Bu derste mobil uygulama geliştirmenin beş tekniği (native, cross-platform, hybrid, mobil web ve progressive web app) yeniden ele alındı ve native, mobil web ve cross-platform sekiz kriterle karşılaştırıldı: kullanıcı deneyimi, uygulama kalitesi, potansiyel kullanıcı, maliyet, güvenlik, supportability, güncelleme kolaylığı ve time-to-market. Ardından iyi bir cross-platform framework'ün gereksinimleri çıkarıldı ve web teknolojisine dayalı bir cross-platform aracın katmanlı mimarisi çizildi. Bu bölümde veri yönetimi, kesintiye dayanıklı aktarım ve front-end ile back-end ayrımı da konuşuldu.

Dersin ikinci yarısında mobil programlama dilleri (JavaScript, Java, Kotlin, C/C++, C#, Python, Swift, HTML5), mobil uygulama kategorileri ve bu kategorilerin fizibilite ile market stratejisindeki rolü işlendi. Ders, Android işletim sistemi mimarisinin beş katmanının çizilmesi ve AOT-JIT derleme kavramlarına giriş ile bitti. Sonraki derste Android'in temel bileşenleri (Activity, Content Provider, Broadcast Receiver, Service) ve Android Studio ortamı ele alınacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
