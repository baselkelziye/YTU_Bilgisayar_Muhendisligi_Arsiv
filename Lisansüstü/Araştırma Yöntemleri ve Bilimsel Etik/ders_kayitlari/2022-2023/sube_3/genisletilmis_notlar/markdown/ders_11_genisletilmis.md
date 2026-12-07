# Ders 11 Genişletilmiş Notu: Girişim Projesi Sunumları ve Proje Önerisinde Teknik Netlik

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Yapısı
- 2. Sunum 1: Dijital Kasiyer
- 3. Hocanın Geri Bildirimi: Proje Önerisi Sunumunda Jürinin Beklediği
- 4. Sunum 2: Tasarım Terminolojisi İçin Çizgi Roman ve İnteraktif Görsel Roman
- 5. Sunum 3: Algoritmik Merkeziyetsiz Finans Protokolü
- 6. Örnek Sorular
- 7. Dersin Toparlaması

## 1. Oturumun Yapısı

Bu ders, dönemin son sunum oturumuydu; yeni bir konu anlatılmadı. Gruplar, önceki haftalarda TÜBİTAK teknogirişim (1512) başvuru formu mantığıyla hazırladıkları proje önerilerini Zoom üzerinden ekran paylaşarak sundu. Bu oturumda üç sunum yapıldı: görüntü tanımayla çalışan bir ödeme otomatı (dijital kasiyer), iletişim tasarımı terminolojisini öğreten bir çizgi roman ve interaktif görsel roman, ve algoritmik faiz modeline dayanan bir merkeziyetsiz finans (DeFi) protokolü.

Sunumlar benzer bir iskeleti izledi: sektör ve ihtiyaç, ürün ve hizmetler, kullanılacak yöntemler ve teknolojiler, iş-zaman planı, başarı kriterleri, rakip analizi ve mali tablo. Her sunumdan sonra dinleyicilerden ve hocadan sorular geldi. Dersin akademik açıdan en öğretici kısmı, hocanın ilk sunumdan sonra bir proje önerisinin jüri karşısında nasıl sunulması gerektiğine dair verdiği ayrıntılı geri bildirimdir (Bölüm 3).

## 2. Sunum 1: Dijital Kasiyer

### 2.1 Sektör ve ihtiyaç

Projenin hedef kitlesi self-servis hizmet veren restoranlardır (sıraya girilip yemeğin tepsiye alındığı, sonda kasada ödendiği işletmeler). Sunucu, bu niş için ayrı bir sektör verisi bulamadığını, mevcut verilerin genelde bütün ev dışı tüketim sektörünü (büyük otel restoranları, turizm işletmeleri vb.) kapsadığını belirtti. Bu nedenle ticaret bakanlığı sektör raporu, DergiPark'taki bir makale ve İstanbul gastronomi ekonomisi üzerine bir rapor kaynak olarak gösterildi (ekrandan, 00:20:00).

Sunulan genel veriler şunlardı: sektörün 2020'deki büyüklüğü yaklaşık 125 milyar TL; 2021'de pandemiyle ciddi bir düşüş; restoranların yeniden açılmasıyla yaklaşık 1 milyon kişilik tahmini istihdam; gastronomi harcamalarının en çok yapıldığı il İstanbul; restoran harcamalarının kişi başı gelire oranı yaklaşık %6. <!-- BELİRSİZ: 2021 için verilen "yaklaşık 58 milyar TL" değerinin sektörün yeni büyüklüğü mü yoksa düşüş miktarı mı olduğu altyazıdan net değil. --> Sunucuya göre bu, insanların bu alanda zaten düzenli para harcadığını ve ürünün hayata kolay girebileceğini gösterir.

### 2.2 Projenin işletmeye katkısı

Karşılaştırma slaytı (ekrandan, 00:10:00) iki sütundan oluşur:

| Dijital kasiyer | İnsan kasiyer |
|---|---|
| Personel maliyetlerini düşürür | Güvenilir personel bulmakta zorluk |
| Dijital ödeme sistemleriyle entegre çalışır | Sahte para durumlarındaki maliyet |
| Müşteri deneyimini artırır | Yoğun saatlerde yanlış hesap |

Self-servis restoranlarda ödemelerin büyük kısmı nakit olduğundan kasadaki kişinin güvenilirliği kritiktir; o kişi hastalanınca ya da gelmeyince yerine kimin geçeceği de sorun olur. Proje nakdi tamamen kaldırır: ödeme kredi kartı ya da dijital yemek kartı uygulamalarıyla alınır. Böylece sahte para riski de ortadan kalkar. Sunucuya göre daha büyük kazanım, satışların raporlanabilir hale gelmesidir: hangi gün, hangi tepside ne satıldığı görülerek müşteri alışkanlıkları analiz edilebilir.

Şirket açısından ise başarılı bir yapay zekâ uygulaması sektörde bilinirlik ve saygınlık getirir, danışmanlık faaliyetlerinin önünü açar; elde edilen bilgi birikimi (know-how) ve veri seti başka projelerde kullanılabilir.

### 2.3 Teknolojiler

Proje iki ayaktan oluşur: istemci (otomat) ve online satış platformu.

- İstemci tarafı: makine öğrenmesi algoritmaları; platformla iletişim için asenkron mesaj kuyrukları (RabbitMQ ya da Kafka, seçim sonra yapılacak); cihazda çalışan ve veriyi asenkron aktaran bir veritabanı; tak-çıkar biçimde kolay donanım entegrasyonu (geliştirici kart üzerinde); istemci yazılımında nesne yönelimli programlama.
- Platform tarafı: depolama ve veritabanının bulutta tutulması (Azure ve Amazon fiyatlarının benzer olduğu, ilk yıl paylaşımlı kullanım için aylık yaklaşık 60 dolar); Angular ya da React ile bileşen tabanlı ön yüz; ASP.NET Core ile platformdan bağımsız yayın.

### 2.4 İki ürün ve otomatın çalışma akışı

Slayta göre (ekrandan, 00:15:00) ürün iki parçadır:

- **Otomat:** temelde monitör, kamera, sabit disk, fiziksel kart okuyucu ve geliştirici karttan oluşur. İçindeki yazılım hem çevrimdışı hem çevrimiçi çalışabilir.
- **Online satış platformu:** müşterilerin (restoranların) kullanacağı otomasyon sistemidir. Restoran kendi menüsünü oluşturur, ürün bilgilerini günceller. Otomatlarda oluşan öğrenilmiş bilgi bu platforma bağlı bulut depolamada yedeklenir; otomatlar platforma asenkron bağlıdır. Platform ayrıca POS entegrasyonunda aracı olur: restoranın ticari bilgileri POS entegratörüne iletilir, banka işlemleri entegratör üzerinden yürür.

Otomatın akışı slaytta basamaklar halinde verilir:

1. Kameradan tepsinin algılanması
2. Kameradan tepsinin fotoğrafının çekilmesi
3. Çekilen fotoğraftaki ürünlerin makine öğrenmesi yöntemiyle tanınması
4. Tanınan ürünlerin fiyat bilgileriyle birlikte monitörde gösterilmesi
5. Kullanıcının ödeme yöntemini seçerek ödemeyi tamamlaması
6. Yapılan satışın kaydedilmesi

Satış kaydedildikten sonra internet bağlantısı varsa veri mesaj kuyruğu üzerinden hemen sisteme alınır; yoksa cihaz çevrimdışı modda çalışmaya devam eder. Sunucu, birkaç yıl sonra bir restoranda satılan ürünlerin doğrulanmış modellerini ve bunların hangi görüntülerle doğrulandığını içeren büyük bir veri setine sahip olunacağını, bunun da ticari değer taşıdığını belirtti.

### 2.5 İş-zaman planı

Plan şu adımları içerir: işletmenin kuruluşu ve ofis gereksinimleri; verilerin toplanması ve ayrıştırılması; veri modelinin ve algoritmaların geliştirilmesi (bir veri bilimci ve Python bilen, tercihen istatistik kökenli bir çalışanla); platform ve istemci yazılımının standart yazılım yaşam döngüsü aşamalarıyla geliştirilmesi; prototip için cihaz tasarımı araştırması ve bir üreticiden numune alınması; stres, yük ve performans testleri; dış bir güvenlik firmasından KVKK uyumluluğu ve projenin baştan sona test edilmesi hizmeti; ilk müşteriyle dağıtımın planlanması. Satışın ilk aşamada yalnız kendi web sitesinden yapılması, dijital reklam için ajanslarla çalışılması düşünülür. İleride raporlamaya ek olarak stok yönetimi ve akıllı stok tahmini modellerinin eklenmesi planlanır.

### 2.6 Soru-cevap

**Soru:** Genelde önce sipariş verip ödüyoruz, ürün sonra geliyor. Tepsi görüntüsünden tanıma açık büfe sistemleri için mi geçerli? **Cevap:** Evet, self-servis restoranlar için. Müşteri sıraya girer, istediği yemekler kaplara konup tepsiye verilir, müşteri tepsiyle ilerler. Kasiyerin yerinde bir kamera ve monitör vardır. Sistem tepsiyi ve içindeki yemekleri (örneğin pilav, kuru fasulye) tanır, monitörde güncel fiyatlarıyla listeler. Müşteri ödeme yöntemini seçer; kredi kartını cihazdaki okuyucuya okutur ya da dijital yemek kartının QR kodunu kameraya gösterir.

**Soru (sohbetten):** Hesabı ödemeden gitmeye çalışanlara karşı nasıl önlem alınacak? **Cevap:** Sunucu bunu henüz düşünmediklerini söyledi. Hoca bunun temelde bir turnike problemi olduğunu, müşterinin bir turnikeden geçerek yemeğini alması gerektiğini belirtti; turnikeyi aşılamaz hale getirmenin de başka sorunları vardır. Sunucu, ödeme alındıktan sonra kapının kısa bir süre (örneğin 15 saniye) açık kaldığı, bu sürede çıkılmazsa yeniden ödeme gerektiren bir turnike senaryosunun en mantıklısı olduğunu söyledi.

Hoca ayrıca daha önceki soru-cevap haftasında aynı proje için tanımanın RFID etiketleriyle yapılmasının daha iyi olup olmayacağını konuştuklarını hatırlattı.

## 3. Hocanın Geri Bildirimi: Proje Önerisi Sunumunda Jürinin Beklediği

Hoca, ilk sunumun görsel tasarımını o ana kadar izlediği sunumların çoğundan daha özenli bulduğunu söyledi; ancak içeriğin anlatım biçimiyle ilgili ciddi eksiklikler gördü.

### 3.1 Muğlak ifadeler yerine somut teknik bilgi

"Cihazdaki algoritmalarla bunu çözeceğiz" ya da "zaten şu teknolojilerle bu iş rahatça yapılıyor" gibi havada kalan ifadeler bir proje önerisinde yeterli değildir. Bir programa başvurup sunum aşamasına gelindiğinde jüri daha spesifik ve net bilgiler bekler:

- Hangi algoritma kullanılacak ve problem bu algoritmayla nasıl çözülecek?
- Beklenen başarı oranı ne? Örneğin kuru fasulyeyi benzer yemeklerden ne kadar hatayla ayırt etmek bekleniyor?
- Aynı gün hangi yemekler birlikte sunulursa bunların ne kadarı ayırt edilebilecek?

> **Hocanın vurgusu:** Böyle bir proje önerdiğinizde size doğrudan "hangi algoritma, hangi başarı oranı, başarı kriterin ne" diye sorulacaktır; sunum bu soruların cevabını önceden vermeli, jürinin kafasını rahatlatmalıdır.

### 3.2 Başarı kriteri ve literatürdeki benzer çalışmalar

Hoca, tabaktaki yemeği görüntüden tanımaya çalışan birilerinin mutlaka daha önce görüntü işleme ya da derin öğrenme ile bir şeyler denediğini söyledi; tıpta çok özel problemler üzerine bile bu kadar çalışma yapılırken bu konuda da çalışma vardır. Bu çalışmalar, örneğin "nohutla kuru fasulyeyi %70 oranında ayırabiliyorum, barbunya da gelirse başarı şuna düşüyor" gibi sonuçlar raporlar. Sunumda bu literatürdeki başarı oranları, projenin neyi başarı sayacağı, hangi durumda "tamam" hangi durumda "olmadı" deneceği yani tam başarı kriteri yer almalıdır. Hocanın verdiği %70 değeri bir örnekti, gerçek bir çalışmanın sonucu olarak verilmedi.

Sunucu, benzer bir sistemin Japonya'da bir üniversite kampüsünde uygulandığını, test aşamasında cihazın başında doğru okuyup okumadığını izleyen bir görevli bulunduğunu, kullanılacak modeller (örneğin regresyon modelleri) gibi daha teknik bilgileri koyabileceğini ama bunun sunumu uzatacağını söyledi.

### 3.3 Sunum süresinin yönetimi ve blok diyagram

Hoca bu gerekçeyi kabul etmedi: sunum süresini yönetmek sunucunun sorumluluğudur. Bazı kısımlar atılıp ya da daha hızlı geçilip teknik içeriğe yer açılmalıdır.

> **Hocanın vurgusu:** "Projeyi mümkün kılan teknolojiler" türünden genel bir slayt yerine, sistemin bileşenlerini gösteren basit bir blok diyagram ve her bileşenin üzerinde hangi problemin neyle çözüleceğini anlatan kısa anahtar kelimeler, tek slaytta çok daha fazlasını anlatır.

Hocanın vardığı sonuç: sunum şekil olarak güzeldir, ama teknik tarafının doldurulması gerekir.

## 4. Sunum 2: Tasarım Terminolojisi İçin Çizgi Roman ve İnteraktif Görsel Roman

### 4.1 Amaç ve gerekçe

Projenin amacı, iletişim tasarımı öğrencileri ve profesyonelleri için özel amaçlı İngilizce (ESP, English for Specific Purposes) kapsamında tasarım terminolojisini öğreten, ders kitabı dışında basılı ve interaktif bir yardımcı kaynak geliştirmektir. Sunucuya göre bu alanda ulusal kaynak oldukça yetersizdir, ithal kitaplar pahalıdır; genel İngilizce kaynakları çok olsa da tasarım terminolojisine odaklı kaynak azdır. Teknolojik alandaki girişim çabalarının eğitim kaynakları için de yapılması gerektiği savunulur.

### 4.2 Çıktılar ve tasarım araçları

Proje çıktıları basılı çizgi roman, interaktif görsel roman ve ek kaynakların bulunduğu bir web sayfasıdır. "Tasarım ve İçerik" slaytı (ekrandan, 00:35:00) şu başlıkları içerir:

- **Tasarım konsepti:** çizgi roman ve interaktif görsel kitap tasarım sürecinde Scott McCloud'un "Understanding Comics" (1993) kitabından esinlenilir.
- **Karakter tasarımı:** Comicgen V1. Sunucuya göre açık kaynaklı, iki boyutlu bir karakter tasarım aracıdır; karakterlere komut verilip sahneler oluşturulabilir ve çıktılar doğrudan gömülebilir.
- **HTML5:** EaselJS ile web sayfalarında kullanım.
- **Görsel roman motoru:** slaytta "PEN'RY" yazar, sunucu motoru Python üzerinden komut dosyalarıyla çalışan, mobil uyumlu etkileşimli hikâyeler üretmeye yarayan bir motor olarak tanıttı ve adını bir yerde "Renfai" diye söyledi; bu tanım Ren'Py görsel roman motoruna uyar. Sunucuya göre bu motorla 1500'den fazla görsel roman ve oyun geliştirilmiştir.
- **İletişim tasarımı terminolojisi** ve **iletişim tasarımı ek kaynakları** (okuma parçaları, dil odaklı çalışmalar).

### 4.3 Şirket, pazarlama ve başarı kriterleri

Şirket anonim şirket olarak, sanal ofiste ve tek çalışanla kurulacak; basım dış bir yayınevinde yapılacaktır. Henüz doğrudan rakip olmadığı, fiyat politikasının ve web sayfasındaki materyallerin sürekli güncellenmesinin rekabet stratejisi olacağı belirtildi.

Pazarlamada 2022 itibarıyla Türkiye'deki 54 görsel iletişim tasarımı bölümüne (sunucuya göre bunların 34'ü iletişim tasarımı eğitimi veriyor) basılı numune gönderilmesi, ayrıca kaynağın derslere nasıl entegre edileceğini gösteren örnek bir izlence (syllabus) hazırlanıp öğretim üyeleriyle paylaşılması planlanır. Sunucuya göre Türkiye'de bu alanda profesyonel bir ESP kitabını ders kaynağı olarak kullanan tek bir üniversite tespit edilmiştir; diğerlerinde dersler internetten derlenmiş materyallerle yürütülmektedir.

Başarı kriterleri: kaynağın bu bölümlerden en az birinde kullanılması, minimum satış sayısına ulaşılması, yurt dışında ilk satışın yapılması, web sayfası ürünlerinin ilk yıl sonunda hedefe ulaşması; uzun vadede yurt dışı satışların süreklilik kazanması, küresel kullanım ve iletişim tasarımının alt alanlarına (oyun tasarımı, veri görselleştirme, sinema-televizyon, yeni medya) yönelik kaynak üretimi.

### 4.4 Proje süreci ve mali tablo

Süreç slaytına göre (ekrandan, 00:40:00) 2023 yılı işletmenin kuruluşu, gereksinim analizi ve tasarımla; 2024 yılı basılı çizgi romanın, interaktif görsel romanın ve internet sitesinin oluşturulması ile son testlerle geçecektir. İki ayak birbirine bağlıdır: basılı romanın içeriği daha kapsamlı olacak, interaktif roman onun küçük bir parçası gibi olacaktır.

Mali tablo: teçhizat, yazılım ve yayın alımları 32 bin TL; danışmanlık hizmetleri yaklaşık 68 bin TL; 16 aylık personel gideri 240 bin TL; malzeme ve seyahat gideri öngörülmemiştir. Kitabın 120 TL'ye satılması düşünülür; anlaşılan yayınevinde kargo, depolama ve dağıtım dahil birim maliyet 43,80 TL'dir. Satışın yalnız %50'si yazar telifi olarak alınacaktır. Yurt dışı satışlarında kargo ve vergiler girişime aittir. <!-- BELİRSİZ: yurt dışı satış fiyatı için söylenen "15 ile 19" değerinin para birimi altyazıdan anlaşılmıyor. --> Satışın 160 adetle başlayıp en az 340 adete çıkması ve üçüncü yılın sonunda başa baş noktasına gelinmesi hedeflenir.

### 4.5 Rakip ürünler

Mevcut sanat ve tasarım ESP kaynakları çoğunlukla üniversitelerin kendi öğrencileriyle PDF olarak paylaştığı materyallerdir. Profesyonel olarak basılıp dağıtılan tek kitabın maliyeti yaklaşık 70 dolardır. Benzer içerikteki kitaplardan tasarım terminolojisi kitabı belirli bir İngilizce düzeyi gerektirir; çizgi roman anlatımıyla öğreten "Making Comics" ise projenin almak istediği formattır. Bu kitapların hiçbiri interaktif bir platformda ek kaynak sunmaz.

## 5. Sunum 3: Algoritmik Merkeziyetsiz Finans Protokolü

### 5.1 Merkeziyetsiz finans nedir?

Geleneksel finansta (günümüz bankacılığında) arada bir aracı kurum vardır; bu bir banka ya da yatırım şirketi olabilir. Mevduat, kredi ya da yatırım işlemlerinde para bu kuruma emanet edilir ve işlemler onun üzerinden yürür. Merkeziyetsiz finansta (DeFi) ise arada aracı kurum yoktur; sistem yalnız akıllı sözleşmeler üzerinden işler. Bu platformlar açık kaynak olduğu için herkes sözleşme kodunu, arayüzü ve altyapıyı inceleyebilir; şeffaflık bu yapının ortak özelliğidir.

### 5.2 Ürün ve hizmetler

Slayttaki altı başlık (ekrandan, 00:50:00):

- **Merkeziyetsiz borç verme:** kullanıcılar kripto paralarını borç alanlara ödünç verip faiz kazanabilir. Bu, bankaya mevduat yatırma ve kredi çekmenin aracısız karşılığıdır. Ödünç verilen varlık herhangi bir kripto para olabilir (Bitcoin, Ethereum, Avalanche, Polygon vb.).
- **Staking:** kullanıcılar yönetişim kararlarına katılmak ve ek ödül kazanmak için tokenlarını platformda belli bir süre kilitler. Yönetim yeni bir değişiklik önerdiğinde staking yapan kullanıcılar evet/hayır oyuyla platformun gelişimine yön verir.
- **Risk yönetimi araçları:** kullanıcıların maruz kaldıkları riski değerlendirip borç verme ve alma kararlarını bilinçli vermeleri için analitik araçlar.
- **Çapraz zincir desteği:** birlikte çalışabilirlik ve erişilebilirlik için birden fazla blok zincir ağının desteklenmesi.
- **Kullanıcı dostu arayüz:** önceki birçok DeFi platformunun arayüzü kullanıcı dostu olmadığı için basit, yönlendirici bir arayüz hedeflenir.
- **Güvenlik ve şeffaflık:** varlıkların güvenliği için blok zincir teknolojisi; ayrıca üçüncü parti güvenlik firmalarınca denetim (audit).

Projeyi rakiplerinden ayıran temel özellik, tasarlanan matematiksel bir algoritmayla belirlenen rekabetçi (düşük) faiz oranları ve kullanıcılara verilecek token teşviğidir. Yapı olarak piyasadaki popüler DeFi platformu AAVE'ye benzer şekilde tasarlanmıştır.

### 5.3 Teknolojik altyapı ve yöntemler

Sunuma göre DeFi piyasasında kilitli toplam değer yaklaşık 50 milyar dolardır; bu, geleneksel bankacılık sektörüne oranla çok küçüktür, bu yüzden piyasanın büyüyeceği varsayılır. <!-- BELİRSİZ: oran olarak söylenen "0.66" değerinin yüzde mi olduğu altyazıdan net değil. --> Ethereum, Avalanche, Solana gibi birden fazla zincir desteklenecek; akıllı sözleşmeler Solidity ile yazılacaktır.

Yöntemler slaytı (ekrandan, 00:55:00):

1. Çevik geliştirme (Agile) metodolojisi: hızla değişen pazar koşullarına uyum ve kullanıcı geri bildirimine dayalı geliştirme.
2. Akıllı sözleşme geliştirme: belirli şartlar yerine getirilince kendiliğinden çalışan sözleşmeler. Örnek: bir kullanıcıya konan bir kısıtlamanın, kullanıcı belli miktarda kripto para yatırınca kalkması.
3. Zincirler arası iletişim: farklı blok zincirler arasında veri ve varlık aktarımı (örneğin Ethereum ağındaki bir varlığın başka bir ağa aktarılması).
4. Sürüm kontrolü: yazılım geliştirme sürecinin geçmişinin izlenmesi ve değişikliklerin yönetilmesi.
5. Otomatik testler.
6. Sürekli entegrasyon ve dağıtım (CI/CD): değişikliklerin düzenli test edilip yeni sürümlerin kullanıcılara sunulması.
7. Bağımsız güvenlik denetimleri: üçüncü parti yazılım güvenliği firmalarıyla güvenlik açıklarının önlenmesi.

### 5.4 İş planı ve hedefler

Proje beş aşamada ilerler: (1) tasarım ve planlama (kimlerle çalışılacağı, kısa-orta-uzun vadeli adımlar); (2) çekirdek bileşen geliştirme (ön yüz ve arka uç, asıl yazılım kısmı); (3) prototip geliştirme ve piyasaya çıkmadan önce alfa ve beta testleri; (4) üçüncü parti firmayla güvenlik denetimi ve uyumluluk; (5) lansman ve pazarlama. Sunucu pazarlamayı son adıma koyma gerekçesini, ne kadar iyi olursa olsun pazarlanmayan bir ürünün kimseye ulaşamayacağı diye açıkladı.

Hedefler: kısa vadede (0-6 ay) platformun temel bileşenlerinin ve gerekli akıllı sözleşmelerin geliştirilmesi; orta vadede yeni blok zincir ağlarının (örneğin yeni çıkan zincirlerin) eklenmesi; uzun vadede (18 ay ve sonrası) hizmetlerin sürekli geliştirilerek DeFi sektöründe lider konuma ulaşılması.

### 5.5 Rakip analizi

Rakip analizi tablosu (ekrandan, 01:00:00) şöyledir ("O" var, "X" yok):

| Ölçüt | Projemiz | AAVE | MakerDAO | Compound |
|---|---|---|---|---|
| Düşük faiz oranları | O | X | X | X |
| Yenilikçi algoritma | O | X | O | X |
| Zincirler arası uyum | O | O | X | X |
| Kullanıcı dostu UI | O | X | X | O |
| Hızlı işlem süresi | O | O | X | X |

Sunucu, rakiplerin çoğu bir-üç blok zinciri desteklerken projenin beş zincirle başlayacağını, işlemlerin dakikalar değil saniyeler içinde tamamlanmasının kullanıcı için önemli olduğunu vurguladı.

### 5.6 Soru-cevap

**Soru:** Yazılımı siz mi geliştireceksiniz, hangi dilde? **Cevap:** Üç taraf vardır: ön yüz, arka uç ve akıllı sözleşmeler. Akıllı sözleşme tarafında fazla seçenek yoktur, Solidity kullanılacaktır. Ön yüzde JavaScript ve React kütüphanesi kullanılacaktır. Arka uçta MS SQL Server ya da Oracle gibi seçenekler vardır; hangisinin daha verimli olacağına henüz karar verilmemiştir.

> **Ders sonrası not:** Sunumda Solidity "geçtiğimiz yıllarda çıkan" ve bir "program modeli" olarak anıldı. Solidity, Ethereum ve uyumlu zincirlerde akıllı sözleşme yazmak için kullanılan bir programlama dilidir ve büyük olasılıkla 2014-2015 civarında ortaya çıkmıştır.

## 6. Örnek Sorular

**Soru 1** (derste sözlü, 00:22:47): Görüntüden yemek tanıyan bir ödeme otomatı öneriyorsunuz. Hangi algoritmayı kullanacaksınız, beklenen başarı oranı nedir ve projenin başarı kriteri nedir? Aynı gün benzer yemekler (örneğin kuru fasulye, nohut, barbunya) sunulursa bunları ne kadar hatayla ayırt edebilmeyi bekliyorsunuz?

> **Çözüm (derste verilmedi):** Cevap, hocanın geri bildirimine göre şu öğeleri içermelidir: (1) kullanılacak somut model ya da yöntem (örneğin hangi görüntü sınıflandırma/nesne tespiti yaklaşımı); (2) literatürde tabak/yemek tanıma üzerine yapılmış çalışmaların raporladığı başarı oranları; (3) projenin kendi ölçülebilir başarı kriteri (örneğin belirli bir menü kümesinde hedeflenen doğruluk ve kabul edilebilir hata oranı) ve bu kritere ulaşılamazsa ne olacağı; (4) birbirine benzeyen yemeklerin aynı gün sunulması gibi zor durumlar için beklenen performans. Bu öğeler genel bir teknoloji listesi yerine bileşen blok diyagramı üzerinde gösterilebilir.

**Soru 2** (derste sözlü, 00:18:53): Genelde önce sipariş verip ödeme yapıyoruz. Tepsi görüntüsünden tanıma hangi tür restoranlar için geçerli ve nasıl işliyor?

Cevap derste verildi: self-servis restoranlar için. Yemekler tepsiye konduktan sonra kasiyerin yerindeki kamera tepsiyi ve yemekleri tanır, monitörde fiyatlı liste gösterilir, müşteri kartla ya da dijital yemek kartının QR koduyla öder (bkz. Bölüm 2.6).

**Soru 3** (derste sohbetten, 00:27:10): Hesabı ödemeden gitmeye çalışanlara karşı nasıl önlem alınacak?

Cevap derste verildi: bu temelde bir turnike problemidir; ödeme alındıktan sonra kısa süre açılan bir turnike/kapı senaryosu önerildi (bkz. Bölüm 2.6).

**Soru 4** (derste sözlü, 01:01:24): DeFi platformunun yazılımı hangi dillerle geliştirilecek?

Cevap derste verildi: akıllı sözleşmeler Solidity, ön yüz JavaScript/React, arka uç veritabanı için MS SQL Server ya da Oracle (karar verilmemiş).

## 7. Dersin Toparlaması

Bu son sunum oturumunda üç farklı alandan girişim projesi dinlendi: görüntü tanımayla nakitsiz ödeme alan bir self-servis otomatı, tasarım terminolojisini çizgi roman ve görsel roman diliyle öğreten bir eğitim kaynağı, ve algoritmik faiz modeline dayanan çok zincirli bir DeFi protokolü. Üç sunum da sektör-ihtiyaç, ürün, yöntem, iş-zaman planı, başarı kriteri, rakip analizi ve mali tablo iskeletini izledi.

Dersin asıl dersi hocanın geri bildirimidir: bir proje önerisi sunumunda jüri, genel teknoloji adları yerine somut yöntem, ölçülebilir başarı kriteri ve literatürdeki benzer çalışmalarla karşılaştırma görmek ister. Sunum süresi kısıtlıysa bu, teknik içeriği atlamanın gerekçesi değil, daha az önemli kısımları kısaltmanın gerekçesidir; bileşenleri ve her bileşenin hangi problemi nasıl çözeceğini gösteren basit bir blok diyagram bu iş için en verimli araçtır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
