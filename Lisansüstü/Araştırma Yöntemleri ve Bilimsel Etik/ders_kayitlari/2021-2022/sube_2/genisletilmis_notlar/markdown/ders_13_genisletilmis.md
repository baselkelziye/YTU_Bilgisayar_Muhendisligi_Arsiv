# Ders 13 Genişletilmiş Notu: Öğrenci Girişim Projesi Sunumları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi
- 2. Sunum 1: Dijital sanat eğitimi ve eser satışı uygulaması
- 3. Sunum 2: Teknelerde solar panel ile yeşil enerji
- 4. Sunum 3: Doğa tatili rezervasyon uygulaması
- 5. Sunum 4: Ziyaretçi yönetim sistemi
- 6. Sunum 5: Akıllı trafik ışıkları
- Dersin Toparlaması

## 1. Dersin biçimi

Bu kayıt bir Zoom oturumudur ve tamamı öğrenci sunumlarına ayrılmıştır; hoca konu anlatmaz. Dönem boyunca işlenen proje önerisi ve iş planı hazırlama konularının uygulaması olarak her grup, bir TÜBİTAK girişimcilik destek programına başvuru yapıyormuş gibi hazırladığı iş planını sunar. Gruplardan birinin kapak slaytında "Teknogirişim Sermaye Desteği Programı - İş Planı Sunu" başlığı yer alır (ekrandan, 00:15:00). Hoca grupları sırayla çağırır, her sunumdan sonra sınıfa soru olup olmadığını sorar; bu derste hiçbir sunuma soru gelmez.

Sunumların hepsi aşağı yukarı aynı iskeleti izler. Bu iskelet, bir destek başvurusunda beklenen bölümlerin kendisidir:

- İş fikri ve çözülen sorun
- Yöntem ve kullanılacak teknolojiler
- İş-zaman grafiği (iş paketleri ve süreleri)
- Ekip ve roller
- Rakiplerle karşılaştırma
- Pazarlama planı ve gelir modeli
- Maliyet ve finansman yapısı

Aşağıda sunumlar derste yapıldığı sırayla verilmiştir.

## 2. Sunum 1: Dijital sanat eğitimi ve eser satışı uygulaması

### 2.1 Fikir ve hedef

İlk grup, Teknogirişim Sermaye Desteği programı kapsamında hazırladığı bir dijital sanat projesini sunar. Çıkış noktası, insanların yapmak istedikleri etkinlikler (burada resim) için uygun zaman ve ortamı bulmakta zorlanmasıdır. Önerilen mobil uygulamada sanatseverler bir eğitmen rehberliğinde istedikleri resim tekniğini öğrenebilecek, eğitimler video olarak kaydedilip uygulama üzerinden izlenebilecek, ortaya çıkan eserler ise dijital ortama aktarılarak satışa sunulabilecektir. Satışın açık artırma biçiminde yapılması kullanıcının isteğine bırakılır.

Slayttaki hedef maddeleri şunlardır (ekrandan, 00:05:00):

- Eğitmenler eşliğinde resim sanatını öğrenme, sonrasında uygulama ve uygulama sonucu ortaya çıkan eserlerin satışının sağlanması.
- Uygulamayı indiren ve üye olan herkesin hem elindeki eserlerini hem de katıldığı eğitim sonrası ortaya çıkardığı eserleri satabilmesi.
- Eğitim sınıflarına katılmak isteyen kullanıcıların belirlenen eğitim ücretini ödedikten sonra eğitimi alabilmesi.

Grup, sanatseverlerin ortak bir platformda buluşmasının hem etkileşimi artıracağını hem de kullanıcıların kendi gelişimlerini izleyebildikleri için motive edici olacağını savunur. Uygulama bir ürün olduğu için sürdürülebilir olacağı da belirtilir.

### 2.2 Değerlendirme ve orijinallik kontrolü

Resim sanatında çok sayıda uzmanlık dalı vardır ve her bireyin tekniği farklıdır; bu yüzden eserleri uzman olmayanların değerlendirmesi zordur. Sisteme yüklenen eserler uzman eğitmenlerce değerlendirilecek, gerekirse karşılaştırma yapılacaktır. Dijital ortamda üretilmiş görseller için ayrıca orijinallik kontrolü yapılacaktır. Ön prototipte bu kontrol, yüklenen görselin piksellerinin, renk uyumlarının ve geçişlerinin incelenmesiyle yapılacaktır. Grup, bu iş için yapay zekâ ve makine öğrenmesi teknolojilerinden yararlanmayı düşünür.

### 2.3 İşleyiş

Kullanıcı önce bir resim kategorisi seçer, sonra o kategorinin eğitim videolarını sırayla izler. Videolar arasında bir hiyerarşi vardır: tekniği adım adım öğrenmek gerekir. Eğitim tamamlanınca tekniği uygulama aşamasına geçilir; eser ortaya çıkınca kullanıcı dilerse satışa sunar. Simülasyon olarak önce giriş seviyesi teknik bilgileri içeren videolar eklenecek, ticari prototipte videoların seviyesi giderek yükselecektir. Eğitim videolarına erişim kademelidir: kullanıcı her eğitimin sonunda bir kademe ilerler.

### 2.4 Teknolojiler ve ekip

Uygulama hem Android hem iOS platformunda yayınlanacaktır. Görsellerin katmanlar halinde düzenlenmesi için Adobe Photoshop gibi bir program kullanılacaktır. Fiziksel ortamda üretilecek eserler için tuval, yağlı boya, eskiz defteri ve karakalem gibi malzemeler; eğitim videoları için kamera, mikrofon, tripod, ışık ve video düzenleme programı gerekir. iOS uygulaması Xcode ortamında SwiftUI ile, Android uygulaması Android Studio'da Kotlin ile geliştirilecektir. Veriler SQL tabanlı bir çözümde ya da Realm, UserDefaults gibi yerel depolama araçlarında tutulabilir. <!-- BELİRSİZ: Altyazıda "kod dindiliyle" ve "Ryan" geçiyor; Kotlin ve Realm olarak yorumlandı. -->

Ekipte ressam rolündeki eğitmenler, iki mobil geliştirici, bir UI/UX tasarımcısı ve grafik tasarım uzmanları yer alır. Videoları eğitmenler çekecek, düzenleme ve sisteme yükleme grup tarafından yapılacaktır. Ek ihtiyaçlar bilgisayar, Adobe yazılımları, Google Play ve App Store geliştirici hesaplarıdır.

### 2.5 İş-zaman grafiği

Grafik 4 aylıktır (ekrandan, 00:10:00):

| Proje adımı | Başlama | Bitiş | Ay |
|---|---|---|---|
| Eğitim videolarının hazırlanmaya başlanması, uygulama ve web sitesi hazırlığı | 1.05.2022 | 30.05.2022 | Mayıs |
| Eğitim videosu hazırlıklarının devam etmesi, uygulama ve web sitesi analiz adımının bitirilmesi | 1.06.2022 | 30.07.2022 | Haziran, Temmuz |
| Sanat uzmanları ve yazılımcıların ortak çalışmasıyla uygulama ve testler | 1.08.2022 | 31.08.2022 | Ağustos |

### 2.6 Rakipler, pazarlama ve sonuç

Pazarlamada sosyal medyada yaş ve ilgi gruplarına göre hedeflenmiş reklamlarla kullanıcıya ulaşılacak ve deneme eğitimi modeli benimsenecektir: potansiyel kullanıcı deneme süresince belirli videolara ve simülasyonlara erişip bilgi sahibi olacak, indirimlerle ücretli üyeliğe teşvik edilecektir. Uygulamanın kendisi ücretsiz indirilecek, eğitimler ücretli olacaktır. Grup, bunun fiziksel bir kursa göre daha düşük maliyetli olduğunu belirtir.

Rakip olarak Coursera ve Udemy alınır. Bu platformlarda da eğitim videoları vardır, ama yüklenen eserlerin yapay zekâ ile doğrulanması ve orijinallik kontrolü yoktur; grup farkını burada görür. Sonuç bölümünde uygulamanın teknolojiyi hobiyle birleştirdiği, mekândan bağımsız öğrenme sağladığı ve uzman eğitmen onayının hem kullanıcının hem eğitmenin motivasyonunu artırdığı vurgulanır.

## 3. Sunum 2: Teknelerde solar panel ile yeşil enerji

### 3.1 Fikir

İkinci grubun iş fikri "Denizde Yeşil Enerji"dir (ekrandan, 00:15:00). Teknelerde enerji ihtiyacı için kullanılan jeneratörlerin yerine solar panel montajı önerilir. Grubun saydığı avantajlar maliyet tasarrufu, konfor, bakım gerektirmemesi, sessiz çalışması ve doğaya daha az zarar vermesidir.

Süreç şöyledir: teknenin ihtiyaç duyduğu elektrik enerjisi hesaplanır, uygun solar panel seçilir, panelin ağırlığına ve ebatlarına göre bir taşıyıcı iskelet (rollbar) tasarlanır, üretilir ve müşteriye sunulur. Sistem için 205, 330 ya da 450 W'lık solar panel, solar kablo, MPPT regülatör, su geçirmez konnektör, sigorta ve rollbar gerekir.

### 3.2 Yenilik: önceden üretilmiş rollbar

Bugünkü uygulamada tekne sahibi üreticiyle görüşür, üretici gelip enerjiyi hesaplar, bir rollbar çizip müşteriye sunar, anlaşılırsa üretime geçilir. Bu süreç uzundur. Grubun önerisi, rollbarların 205, 330 ve 450 W'lık panellere göre A, B ve C olmak üzere üç tip halinde önceden üretilmesi ve bir kurulum kılavuzuyla müşteriye kargolanmasıdır. Montajı müşteri kendisi yapar; böylece tekne sahibi en fazla bir hafta içinde solar panel kullanmaya başlar. Sistem motor yat, gezi teknesi, katamaran, yat, gulet, balıkçı teknesi ve yelkenli gibi pek çok tekne türüne uyarlanabilir.

Müşterinin hangi tipi kullanacağını belirlemek için bir aşama çizelgesi vardır. Önce teknenin enerji ihtiyacı belirlenir: hangi cihazlar var (buzdolabı, çamaşır makinesi vb.) ve hangi periyotta çalışıyor. Sonra teknede hangi akünün olduğu öğrenilir. Bunlara göre panel, panele göre rollbar grubu belirlenir ve tüm malzeme müşteriye doğrudan sevk edilir.

### 3.3 Jeneratörle karşılaştırma

Jeneratörün 6 aylık, 1 yıllık ve 2 yıllık bakım ihtiyaçları vardır ve bu bakımlar maliyetlidir. Jeneratör 7 metre çevresinde yaklaşık 54 dB gürültü yapar ve tekne içinde yer kaplar. Grup, 3,5 kW'lık bir jeneratörü referans alarak yaptığı hesapta solar panel sisteminin jeneratöre göre yaklaşık 6 kat daha düşük maliyetli olduğunu söyler.

### 3.4 Enerji ihtiyacının hesabı

Müşterinin elektrik ihtiyacına uygun üretimi hesaplamak için slayttaki örnek yöntem kullanılır (ekrandan, 00:20:00):

$$E = A \cdot r \cdot H \cdot PR$$

- $E$: üretilen enerji (kWh)
- $A$: toplam solar panel alanı (m²)
- $r$: panel verimi (%)
- $H$: eğimli panellere düşen yıllık ortalama güneş ışınımı (gölgelenme dahil değil)
- $PR$: performans oranı, kayıplar için katsayı (0,5 ile 0,9 arası, varsayılan değer 0,75)

Slayta göre paneller, satış yapılacak bölgelerin güneş potansiyeline göre seçilecektir (üç farklı enerji grubunda ve şehirlerde aylara göre 1 kW üzerinden güneş ışınlarının düşme miktarı); hesap sonucunda aylara göre toplam elektrik üretimi bulunur. Teknelerde kullanılan panel türü kristal silisyumdur (crystalline silicon), panel açısı ise optimize eğimdir (optimize slope).

> **Ek bilgi (derste anlatılmadı):** Bu formül güneş enerjisi hesaplayıcılarında yaygın kullanılan basitleştirilmiş bir modeldir. $H$ yıllık değer alınırsa $E$ yıllık üretimi verir; aylık üretim için o ayın ışınım değeri kullanılır. $PR$ katsayısı evirici, kablo, sıcaklık ve kirlenme gibi kayıpları tek bir çarpanda toplar.

### 3.5 Rollbar tasarımı ve üretim

Enerji hesabından sonra rollbar tasarımı için bir mukavemet hesabı yapılır. Gereken mukavemet, sistemin kullanılacağı bölgeye göre değişir: çok rüzgârlı mı, çok güneşli mi? Tasarım bitince teknik resim çizilir ve üretim dışarıya fason olarak yaptırılır.

### 3.6 Pazarlama, üretim ve maliyet planı

Grubun ikinci üyesi pazarlama, üretim ve maliyet planını anlatır. Şirketin ilk iki ayı piyasa araştırması ve satın almaya, sonraki iki ayı rollbar tasarımına ve montaja ayrılacaktır. Ürün yüksek maliyetli olduğu için ilk etapta üç tipten birer adet yaptırılacak, sonra siparişe göre üretim yapılacaktır. Ürünün pazara yaz aylarında girmesi, 18 ay içinde yaklaşık 15 adet satılması hedeflenir. Maliyet ürünün boyutuna göre değişir; grup düşük maliyetli tipin daha çok satacağını öngörür. Grup mekanik konularda deneyimli bir ustayla çalışacak, fason üretimin ayrıntılarında ve montaj kitapçığının hazırlanmasında ondan teknik destek alacaktır.

Maliyet kalemleri: personel, malzeme, teçhizat, hizmet ve genel gider; dönemsel tahmini maliyet toplamı 339.780 TL olarak verilir. Teçhizat ve yazılım giderinde ofis malzemeleri ve çizim yazılımı üyeliği, danışmanlık hizmetinde fason üretim, montaj kataloğu basımı ve internet sitesi kurulumu, malzeme giderinde hedeflenen 15 adetlik satışa göre toplam malzeme yer alır. Ofiste fazla stok tutulmayacağı için küçük bir ofis yeterli görülür; ofiste usta dahil 3 kişi çalışacak, su, elektrik ve haberleşme giderleri benzer ofislerden alınan bilgiyle tahmin edilmiştir.

Finansman özeti:

- Başlangıç yatırımı: 250.460 TL
- Şirket kurulumu için toplam ihtiyaç: 586.330 TL
- Destek programının verebileceği en yüksek tutar: 336.330 TL
- Kalan 250.000 TL: birikim ve kredi

<!-- BELİRSİZ: İşletme sermayesi altyazıda "252.344.000 TL" diye geçiyor; bu bir Whisper bozmasıdır. 586.330 − 250.460 = 335.870 TL olurdu; doğru değer kareden doğrulanamadı. -->

Grup, pazara yeni girildiği ve kuruluş maliyetleri olduğu için ilk iki yıl kâr edilemeyeceğini, üçüncü yıl kâra geçileceğini öngörür.

## 4. Sunum 3: Doğa tatili rezervasyon uygulaması

### 4.1 Fikir

Üçüncü grubun projesi "Tatilim Doğada" adlı bir mobil uygulamadır. Grup, pandemi döneminde insanların kalabalık yerler yerine doğa tatillerine yöneldiğini ve ekonomik gelişmelerin de bu eğilimi desteklediğini gözlemleyerek yola çıkar. Amaç, tatil yapmak isteyen müşterilere rezervasyon öncesinde, sırasında ve konaklama süresince güvenli ve beklentilerin üstünde hizmet vermektir.

Grubun çıkış noktası güvenli rezervasyondur. Rezervasyon yapan kişinin aklındaki sorular şunlardır: kart bilgilerim korunur mu, rezervasyon tarihlerim değişebilir mi, promosyon ve yan haklarım neler, ekstra ücret ödemek zorunda kalır mıyım, iptal hakkım var mı, aracı kurum güvenilir mi, sunulan hizmeti sorunsuz alabilecek miyim? Uygulama bu soru işaretlerini gidermeyi hedefler.

Benzer site ve uygulamalardan farkı, müşteriyi yalnız kaldığı yere bağlı bırakmamasıdır. Çevredeki turistik yerlere geziler düzenlenir; uygulamadaki harita üzerinde yakın gezilecek yerler görünür, bunlara tıklanınca transfer saatleri ve müsaitlik görülür ve seçim yapılınca transfer hizmeti verilir. Havalimanı transferi de sunulan hizmetler arasındadır.

### 4.2 Süreç, şirket yapısı ve teknoloji

Proje yaklaşık 9 ay sürecektir: kurulum ve analiz yaklaşık 3 ay, kalan süre geliştirme, test ve canlıya geçiş. İş, konaklama ve transfer işlemlerinin yürütüleceği bir mobil uygulama üzerinden yapılacağı için yüzde elli paylı iki ortaklı bir anonim şirket kurulacaktır; ortaklardan biri başvuru sahibi ve tek yetkili olacaktır.

Kullanılacak teknolojiler (ekrandan, 00:30:00):

- Flutter: mobil uygulama; Android ve iOS için tek kod tabanıyla (cross-platform) geliştirme imkânı verdiği için seçilmiştir.
- React.js: web uygulamasının ön yüzü.
- Oracle: verilerin saklanacağı veritabanı.
- Spring Boot: arka uç servisleri; hem mobil uygulamaya hem React.js ön yüzüne servisler üzerinden veri döner.

### 4.3 Maliyet ve pazarlama

İlk çeyrekte yalnız kodlama ve geliştirme yapılacağı için maliyet daha düşüktür (yazılımcı maliyeti için 60.000 TL); sonraki dönemde operasyonel maliyetler ile bakım-onarım arttığı için 120.000 TL'ye çıkar. Diğer kalemler: geliştirme ortamı ve veritabanı lisansları, bilgisayarlar (30.000 TL) ve ek yazılım desteği için 10.000 TL, donanım bakım payı, ofis malzemeleri ve genel giderler kapsamında hosting ve sunucu kiralama. Toplamlar birinci çeyrek 124.250 TL, ikinci çeyrek 157.250 TL, genel toplam 281.500 TL'dir.

Pazarlamadaki ana mesaj, uygulamanın doğal güzellikleri tanıtıp unutulmaz bir tatil deneyimi sunması, yüzlerce lokasyondaki konaklama noktalarını uygun fiyatlı seçeneklerle sunmasıdır.

## 5. Sunum 4: Ziyaretçi yönetim sistemi

### 5.1 Sorun

Dördüncü grubun projesi bir ziyaretçi yönetim sistemidir. Grup bir problemden yola çıkar: plaza, fabrika gibi çok sayıda insanın çalıştığı yerlerde bir ziyaretçinin bir şirkete kabul edilmesi uzun bir zincirle olur. Slayttaki akış (ekrandan, 00:35:00) dört aktör ve altı adımdan oluşur:

1. Ziyaretçi resepsiyona gelir ve hangi şirkete geldiğini söyler.
2. Resepsiyon görevlisi ziyaret edilecek şirketin sekreterini arar.
3. Sekreter ziyaret edilecek çalışanla görüşür.
4. Çalışan ziyaretçiyi doğrular ve sekretere bildirir.
5. Sekreter resepsiyona onayı iletir.
6. Resepsiyon ziyaretçinin bilgilerini alır, ziyaretçi kartını verir ve yönlendirir.

Grubun saydığı sorunlar şunlardır: zaman kaybı, aradaki hiyerarşinin yarattığı verimsizlik, dikkat dağınıklığı (resepsiyondaki görevli aynı anda birden fazla kişiyle uğraşabilir), yoğun saatlerde birikme ve yatırımcı gibi önemli ziyaretçilerde şirket için prestij kaybı. Günde onlarca ziyaretçi gelen büyük plazalarda kayıp büyür. Grup, günümüz teknolojisiyle bu kadar hantal bir işleyişin uygun olmadığını savunur.

### 5.2 Çözümün bileşenleri

Önerilen sistemin üç tarafı vardır:

- Ziyaretçi/resepsiyon tarafı: resepsiyonda bir tablet ve üzerinde çalışan mobil uygulama, yanında ziyaretçi giriş kartı yazdıran bir yazıcı.
- Çalışan tarafı: şirket çalışanlarının kullanacağı iOS ve Android uygulamaları.
- Şirket yönetim paneli: raporlama ve ziyaret takibi.

### 5.3 Ziyaretçi tarafının işleyişi

Ziyaretçi binaya girince tablette, daha önce kaydı yoksa kayıt oluşturur. Ziyaret etmek istediği şirketi seçer, o şirketin personelini görebilir; tanıdığı biri varsa sekreterle uğraşmadan doğrudan o kişiyi seçip bildirim gönderir ve onay bekler. Onay, yönetim paneli üzerinden sekreter ya da insan kaynaklarından gelebilir; doğrudan bir çalışan seçildiyse çalışanın telefonuna bildirim, e-posta, SMS ya da tercihine göre arama gider ve çalışan kendi uygulamasından onay verir. Onay gelince yazıcıdan giriş kartı basılır ve ziyaret gerçekleşir.

Slayttaki ziyaretçi kaydı akışı üç ekrandan oluşur: bilgi girişi, gizlilik sözleşmesinin imzalanması ve fotoğraflı ziyaretçi kartı (ekrandan, 00:40:00). Ziyaretçi tarafının fonksiyonları:

- Ziyaretçi kaydı
- Daha önce hesabı olan ziyaretçinin bilgilerinin otomatik doldurulması (bir yerde kaydolan kişi başka bir firmada yeniden kaydolmaz)
- Ziyaretçiye gizlilik sözleşmesi imzalatma
- Ziyaretçi kartı yazdırma
- Ziyaret edilecek kişiye bildirim gönderme ve onay
- Ziyaretçinin kendi fotoğrafını çekebilmesi
- Ziyaretçi ön kaydı

Gizlilik sözleşmesi seçeneğinin gerekçesi şudur: bazı şirketlerde içeride görüntülenmesi istenmeyen cihazlar, belgeler ya da projeye ait görseller bulunur. Şirket, ziyaretçiye fotoğraf ya da video çekmeyeceğine dair bir sözleşme imzalatabilir.

### 5.4 Çalışan tarafı ve yönetim paneli

Çalışan uygulamasında ziyaretçi ön kaydı yapılabilir ve ziyaretçiye davetiye gönderilebilir; ziyaretçi binaya gelince yeniden seçim yapmadan davetiyesiyle işlemini hızla tamamlar. Çalışan kendi ziyaretçilerini görüntüleyip yönetebilir, profil bilgilerini değiştirebilir. Tüm şirket çalışanları sistemde bulunacağı için iş arkadaşlarının iletişim bilgilerine erişim, sistemi bir tür şirket içi iletişim rehberine de dönüştürür. Ziyaretçi gelince çalışan bildirim alır; bildirim türünü (SMS, push bildirim, web push, Slack, arama) kendisi seçer (ekrandan, 00:45:00). Grup, şirket içi haberleşmede yaygın kullanılan Slack ile entegrasyon yapmayı planlar.

Yönetim paneli tamamen şirkete özeldir: hangi saatte kimin geldiği ve kimle görüştüğü raporlanır, gerektiğinde güvenlik amaçlı sorgulama yapılır. Panel fonksiyonları çalışan ekleme ve silme, istatistikleri görüntüleme, raporlama, ziyaretçileri ve davetleri görüntüleme ve ziyaretçi ön kaydıdır.

### 5.5 Avantajlar, gelir modeli ve finansman

Grubun saydığı avantajlar: aradaki hiyerarşiyi kaldırıp süreci hızlandırması, ziyaretçi takviminin yönetilebilmesi, her an ne olduğunun izlenebilmesi, raporlama ihtiyacını karşılaması ve ziyaretçi memnuniyetiyle şirkete prestij katması.

Gelir modeli üç paketlidir:

| Paket | Ücret | Özellikler |
|---|---|---|
| Basit | Ücretsiz | En fazla 20 çalışan, yalnız e-posta bildirimi, sınırsız tablet ve ziyaretçi |
| Standart | Aylık ücretli (dolar bazında) | Gizlilik sözleşmesi, kart yazdırma, e-posta/push/SMS/arama bildirimi, sınırsız çalışan, standart destek |
| Premium | Ücretli | Şirkete özel ek özellikler, ayrıntılı raporlama, premium destek |

<!-- BELİRSİZ: Standart paketin aylık ücreti altyazıda anlaşılmıyor ("yetişmeş dolar"). -->

Başlangıç yatırımı ve işletme sermayesi toplam 476.338 TL olarak belirlenmiştir; 200.000 TL hibe, 50.000 TL öz kaynak ve 250.000 TL kredi planlanır. İş-zaman grafiğinde işletmenin kuruluşu 1 ay, gereksinim ve kurulum analizi 1 ay, arka uç 3 ay, mobil uygulamalar ve yönetim paneli sitesi 5 ay, son aşama 3 ay olarak söylenir ve projenin toplam 15 ayda bitmesi hedeflenir.

> **Ders sonrası not:** Söylenen kaynakların toplamı 200.000 + 50.000 + 250.000 = 500.000 TL'dir ve belirtilen 476.338 TL'lik ihtiyacı aşar; fark büyük olasılıkla yedek pay ya da yuvarlamadır. Söylenen sürelerin toplamı 13 aydır; 15 aya tamamlayan aşama altyazıda büyük olasılıkla kesilmiştir.

### 5.6 Hedef kitle ve rakipler

Hedef kitle plazalar, rezidanslar, çok çalışanlı şirketler, sanayi kompleksleri, iş merkezleri, fuarlar, seminerler ve toplu konutlar gibi yoğun ziyaretçi alan yerlerdir. Mevcut benzer sistemler daha çok resepsiyon görevlisinin kullandığı, pahalı ve hantal sistemlerdir ve çalışanın telefonuna bildirim göndermez (ekrandan, 00:50:00). Grubun sistemi telefon, e-posta ve web üzerinden bildirim gönderir, düşük maliyetli ve kullanıcı dostudur, Slack gibi kurumsal araçlarla entegre olur ve profil sayesinde tek tuşla kayıt sağlar. Grup, Türkiye'de benzeri olmayan bu sistemin yurt dışında Envoy adlı bir örneğinin bulunduğunu ve bu şirketin 15 milyon dolar yatırım aldığını, kendi sistemlerinin yaklaşık yarı fiyatına sunulacağını belirtir.

## 6. Sunum 5: Akıllı trafik ışıkları

### 6.1 Sorun

Son grubun projesi akıllı trafik ışıklarıdır. Mevcut trafik ışıkları süreye dayalı (grubun ifadesiyle "analog") bir sistemdir: belirli sürelerle yön değiştirir ve yerinde bir denetim yapmaz. Bu yüzden karşı taraf tıkalı olsa bile kendisine yeşil yanan sürücüler kavşağa girer, kavşak ortasında araçlar yığılır, kargaşa çıkar ve yerinde müdahale gerekir. Slaytta bir grup üyesinin İstanbul'da yoğun bir kavşakta çektiği iki fotoğraf gösterilir (ekrandan, 00:55:00): kendisine yeşil yandığı için ilerleyen bir otobüs kavşakta kalmış, yayalara da yeşil yandığı için yayalar ve araçlar birbirine girmiştir. Grup, sinyalizasyon anlık müdahale etmeden döngüsünü sürdürdüğü için bu durumun büyük meydanlarla sınırlı olmadığını, karşıya geçmeye çalışan kişi engelliyse durumun daha da ağırlaştığını vurgular.

### 6.2 Çözüm

Proje, gerçek zamanlı nesne algılamayla trafik sinyalizasyonunu akıllı hale getirmeyi amaçlar. Kavşak anlık izlenir; karşı yol doluysa sinyalizasyona müdahale edilerek araçların kavşağa girmesine izin verilmez. Grup bunu, kavşakta trafik polisi varken yaptığı işin otomatik ve anlık yapılması olarak tanımlar; böylece sürücünün inisiyatifine bırakılan karar ortadan kalkar.

Kamera için iki yol vardır. Mevcut kavşak kameralarının açısı uygunsa geliştirilen yazılım bu kameralara entegre edilir. Değilse İstanbul'un 39 ilçesine ikişer adet olmak üzere toplam 78 yeni kamera alınır. Piyasada nesne algılama yazılımı gömülü kameralar da vardır (örneğin fabrikalarda kamyon giriş-çıkışını denetlemek için); ya böyle hazır bir kamera alınır ya da sıradan bir kameranın görüntüsü yazılımla işlenir.

### 6.3 YOLO algoritması

Nesne algılama için YOLO (You Only Look Once) seçilmiştir. Sunumdaki açıklamaya göre diğer nesne algılama algoritmalarında gerçek zamanlılık sorun olabilir, çünkü bu yöntemlerde görüntü önce işlenir, ardından sınıflandırma için ayrı bir makine öğrenmesi aşamasına girer; yani iki aşamalı çalışırlar. YOLO'da ise görüntünün işlenmesi ve sınıflandırma tek seferde, tek girişli ve tek çıkışlı bir modelle yapılır. Arada bir aşamanın çıktısının diğerine girdiği bir ara adım olmadığı için algılama anlık yapılabilir.

Slayttaki maddeler (ekrandan, 01:00:00):

- YOLO, görüntüde tespit ettiği nesnelerin çevresini bir sınırlayıcı kutuyla (bounding box) çevreler.
- Görüntü ızgaralara bölünür; her ızgara kendi içinde nesne olup olmadığını ve nesne varsa merkez noktasının kendi alanına düşüp düşmediğini kontrol eder.
- Nesnenin merkez noktasına sahip olduğuna karar veren ızgara, o nesnenin sınıfını, yüksekliğini ve genişliğini bulup çevresine sınırlayıcı kutu çizer.

Aynı slayttaki iki grafik, MS COCO veri setinde nesne algılama başarımını (AP ve AP50) Tesla V100 üzerindeki FPS'e karşı gösterir. Gerçek zamanlı bölgede (30 FPS ve üstü) YOLOv4 eğrisi, YOLOv3, EfficientDet, ASFF ve ATSS gibi yöntemlerin üstündedir. Grup, YOLO'nun son zamanlarda nesne algılamada çok kullanıldığını, sürüm 2'den sonra çıkan sürüm 3 ve 4'ün bu alanda çok başarılı olduğunu söyler. Sunumda YOLO'nun bir film sahnesine uygulandığı birkaç saniyelik tanıtım videosu da gösterilir; hızlandırılmış görüntüde bile araçlardan cep telefonu gibi küçük nesnelere kadar algılama yapıldığı belirtilir.

> **Ek bilgi (derste anlatılmadı):** İki aşamalı algılayıcılar (ör. R-CNN ailesi) önce nesne olabilecek aday bölgeleri önerir, sonra her bölgeyi sınıflandırır. YOLO gibi tek aşamalı algılayıcılar, ızgara hücreleri için kutu koordinatlarını, nesnelik skorunu ve sınıf olasılıklarını tek bir ileri geçişte tahmin eder; bu da hızı artırır.

### 6.4 Uygulama ve denetim planı

İkinci grup üyesi iş akışını anlatır. Proje süresi 1 yıldır: 3 ay tedarik, 4 ay yazılım, 3 ay uygulama ve 2 ay denetim. Tedarik aşamasında pazar analizi ve uygulama performans analizi yapılır. Yazılım aşamasında geliştirme ortamları hazırlanır, gereksinimler belirlenir, bu sürenin ortasında ara prototipler ve testler yapılır. Yazılımı grup kendisi geliştireceği için uygulama aşamasında belediyeden destek personeli istenmez; son aşama olan denetimde belediye personeliyle birlikte çalışılır.

Hedef, ilk yılın sonunda İstanbul'un 39 ilçesinde belediyeyle birlikte belirlenecek toplam 78 noktada sistemi kurmak, ikinci yılın sonunda bunu iki katına, 156 noktaya çıkarmaktır. Sistemin üç ana bileşeni basit bir IP kamera, bir muhafaza kutusu ve programlama için bir Raspberry Pi'dir.

Denetimde önce belediye ekipleriyle kavşaklar analiz edilerek yol haritası belirlenir. Kurulan kameraların görüntüleri, belediyenin yol kameralarının izlenebildiği trafik yoğunluk haritası sistemine aktarılacak, testler grup ve belediye personeli tarafından birlikte yapılacaktır. Trafiğin yoğun olduğu iş çıkış saatleri, hafta sonları ve miting ya da konferans gibi etkinliklerde ek personel talep edilecektir.

Birim maliyetler: orta düzey HD bir IP kamera 27 dolar, muhafaza kutusu 10 dolar, Raspberry Pi'nin son sürümü 35 dolar; sistem başına toplam 72 dolar (ara adım eklendi). İlk yıl sonunda 78 sistemle 156.000 TL ciro hedeflenir; bu, sistem başına 156.000 / 78 = 2.000 TL demektir (ara adım eklendi). Grup, ayrıntılı bütçe tablosunu sunuma eklemediğini belirtir.

## Dersin Toparlaması

Bu ders, dönem boyunca işlenen proje önerisi ve iş planı hazırlama konularının uygulamasıdır. Beş grup, bir girişimcilik destek başvurusunun bölümlerini kendi iş fikirleri üzerinden sundu: sanat eğitimi ve eser satışı uygulaması, teknelerde solar panel sistemi, doğa tatili rezervasyon uygulaması, ziyaretçi yönetim sistemi ve YOLO tabanlı akıllı trafik ışıkları. Her sunumda bir sorunun tanımlanması, çözümün teknoloji ve yöntemle somutlaştırılması, iş-zaman grafiğiyle planlanması, rakiplerden farkın gösterilmesi ve maliyetin finansman kaynaklarıyla eşleştirilmesi görülür.

Sunumlar, iyi bir başvuruda dikkat edilmesi gereken noktaları da gösterir: kullanılan formüllerin ve yöntemlerin (enerji hesabı, nesne algılama algoritması) açıkça verilmesi, sayıların kendi içinde tutarlı olması (toplam ihtiyaç ile kaynakların, iş paketi süreleri ile toplam sürenin uyuşması) ve rakip analizinde farkın somut bir özelliğe dayandırılması.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
