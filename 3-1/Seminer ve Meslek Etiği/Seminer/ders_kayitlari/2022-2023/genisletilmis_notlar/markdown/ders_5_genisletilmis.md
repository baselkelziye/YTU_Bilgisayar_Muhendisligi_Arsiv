# Ders 5 Genişletilmiş Notu: Öğrenci Sunumları: GPS, Dopamin Detoksu ve Oryantiring

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin İşleyişi
- 2. Sunum: Küresel Konumlama Sistemi (GPS)
- 3. Sunum: Dopamin ve Dopamin Detoksu
- 4. Sunum: Oryantiring
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin İşleyişi

Bu ders, öğrenci sunumlarının başladığı haftadır. Sunumlar gönüllülük esasına göre yapıldı: hazır olan öğrenciler sohbet kutusuna yazdı ve sırayla sundu. Toplam üç sunum yapıldı. Sunumların hepsini öğrenciler kendi ekranlarını paylaşarak anlattı. Hoca, olası bilgisayar sorunlarına karşı sunumları ayrıca indirdiğini ve gerekirse kendisinin açıp öğrencinin yönlendirmesiyle ilerletebileceğini, ama en iyisinin sunanın kendi ekranından anlatması olduğunu söyledi.

Her sunumun ardından soru-cevap bölümü yapıldı. Hoca önce dinleyicileri soru sormaya çağırdı; soru gelmeyince kendisi konuyu genişleten sorular sordu ve kısa bilgiler ekledi. Hoca bunu bir "sohbet" olarak nitelendirdi: amaç sunanı zorlamak değil, konu üzerine birlikte düşünmektir.

## 2. Sunum: Küresel Konumlama Sistemi (GPS)

İlk sunum küresel konumlama sistemini, yaygın adıyla GPS'i ele aldı. Sunum dört başlıktan oluştu: GPS nedir, tarihçesi, nasıl çalışır ve kullanım alanları.

### 2.1 GPS Nedir?

GPS bir uydu sistemidir. Bu sistem sayesinde her türlü hava koşulunda ve dünyanın her yerinde konum bulunabilir. Alıcı bir sunucuya bağlanmaz; yalnız uzaydan gelen yayını alır. Bu nedenle kullanıcı sayısının artması sistemi çökertmez; sunumdaki ifadeyle kuramsal olarak sınırsız sayıda kişi sistemi kullanabilir.

Sistem yüksek duyarlılıkla ve kesintisiz olarak konum, hız ve zaman bilgisi verir. Uydular çok yüksekte bulunduğu için geniş bir görüş alanına sahiptir. GPS, ABD Savunma Bakanlığı tarafından geliştirilmiştir ve uydular dünyaya sürekli bilgi gönderir.

Sunumda sistemin 24 uyduyla çalışacak biçimde tasarlandığı, bunların 18'inin aktif, 6'sının yedek olduğu söylendi. Uydular güneş enerjisiyle çalışır; güneş tutulması gibi durumlarda yedek bataryalarıyla çalışmayı sürdürür. Dünyanın çevresini bir günde iki kez dolaşacak hızla dönerler ve dünyanın neresinde olunursa olunsun yeterli sayıda uydunun görülebileceği biçimde yerleştirilmişlerdir.

> **Ders sonrası not:** Sunumda "24 uydunun 18'i aktif, 6'sı yedek" dendi. GPS büyük olasılıkla en az 24 uydunun aynı anda çalışması üzerine tasarlanmıştır ve bugün yörüngede 30'u aşkın çalışır durumda uydu bulunur; 18 aktif uydu bilgisi büyük olasılıkla yanlıştır.

### 2.2 Tarihçe

Pek çok teknolojide olduğu gibi GPS de önce askeri amaçlarla geliştirildi, sonra sivil kullanıma açıldı. Çalışma mantığı İkinci Dünya Savaşı yıllarında kullanılan bir radyo seyrüsefer sistemine benzer. O sistemde bir uçak ya da gemideki alıcı, birbirinden yüzlerce kilometre uzaktaki bir ya da daha fazla radyo istasyonu çiftinin yayınladığı sinyalleri alır ve iki istasyondan gelen sinyaller arasındaki gecikmeyi karşılaştırarak konumunu hesaplar.

İlk GPS uydusu 1978'de fırlatıldı. Sistem 1980'lerde sivil kullanıma açıldı.

> **Ders sonrası not:** Sunumda bu eski sistemin adı "Lorenz sistemi" olarak geçiyor. Anlatılan yöntem (istasyon çiftlerinden gelen sinyallerin zaman farkını ölçmek) büyük olasılıkla LORAN (Long Range Navigation) sistemidir; "Lorenz" adı başka bir savaş dönemi radyo seyrüsefer sistemine aittir.

### 2.3 GPS Nasıl Çalışır?

GPS uydularının hepsinde çok hassas atom saatleri vardır ve uydular bu saat bilgisini dünyaya kesintisiz olarak gönderir. Konumu hesaplamak için en az dört uydudan gelen saat bilgisine ihtiyaç vardır. Alıcı, dört uydudan gelen hassas saat bilgilerini ve bunların mutlak zamana göre sapmalarını birbiriyle karşılaştırarak konumunu bulur.

Sunumda "neden en az dört uydu?" sorusu bir şekille açıklandı (ekrandan, 00:10:00). Şeklin sol yarısında her uydunun çevresinde bir daire, dünyanın çevresinde mavi bir daire vardır; sağ yarısında ise dört uydudan kullanıcıya doğru çizilmiş "Distance" (uzaklık) okları ve altta "GPS Receiver" (GPS alıcısı) yazısı vardır. Adımlar şöyledir:

- Tek uydu (Sat 1): yalnız bir zaman bilgisi verir; buradan konum hakkında bir sonuca varılamaz.
- İki uydu (Sat 1, Sat 2): iki dairenin kesiştiği kırmızı bölge, konumu belli bir bölgeyle sınırlar.
- Üç uydu (Sat 3 eklenince): diğer iki uydunun bilgisiyle karşılaştırılarak konum iki noktaya kadar daraltılır.
- Dört uydu (Sat 4 eklenince): dört uydunun zaman bilgisi karşılaştırılarak tek nokta konum bulunur.

> **Ek bilgi (derste anlatılmadı):** Geometride üç uzaklık ölçümü üç boyutlu konumu belirlemeye çoğu zaman yeter. Dördüncü uydunun asıl gerekçesi alıcının saatidir: telefon gibi alıcılarda atom saati yoktur, bu yüzden alıcının saat hatası da bilinmeyen olarak çözülür. Üç konum koordinatı ile saat hatası birlikte dört bilinmeyen eder ve dört denklem, yani dört uydu gerekir.

### 2.4 Kullanım Alanları

Sunumda şu kullanım alanları sayıldı:

- Deniz ve hava araçlarında rota belirleme.
- Arama-kurtarma çalışmalarında zorlu koşullarda konum tespiti.
- Askeri uygulamalar: güdümlü füzeler, insansız hava araçları, belirlenen bir hedefe yönelik silahlar, dağlık arazide konum belirleme.
- Görüşün sınırlı olduğu hava koşullarında uçakların iniş ve kalkışı; uçaklarda otopilot sistemleri.
- Telefon uygulamaları: harita uygulamalarında konum bulma, sosyal medyada konum paylaşma.

### 2.5 Soru-Cevap

Dinleyicilerden soru gelmeyince hoca sorular sordu. İlk olarak "neden dört uydu" sorusunu soracağını, ama bunun sunumda zaten açıklandığını belirtti.

**Soru:** GPS teknolojisi ne kadar güvenilir? Sinyal bozma ya da yanlış yönlendirme gibi saldırılara karşı ne kadar açık, bu konuda neler yapılıyor? **Cevap:** Sunan öğrenci bu konuyu araştırmadığını, ama sistemin bu tür müdahalelere açık olduğunu ve özellikle savaş durumunda böyle saldırıların yapılabileceğini düşündüğünü söyledi. Hoca bunun ilginç bir araştırma konusu olduğunu belirtti.

**Soru:** GPS ABD kökenlidir. Başka ülkelerin alternatif sistemleri var mı? **Cevap:** Öğrenci bu konuya bakmadığını söyledi. Hoca alternatifler olduğunu anlattı: Avrupa Birliği'nin ve Rusya'nın kendi sistemleri var, Çin de bir sistem kuruyor.

> **Ders sonrası not:** Hoca Çin'in sistemi için "yapıyor muydu, yapacak mıydı" diyerek emin olmadığını belirtti. Bu sistemler büyük olasılıkla Galileo (Avrupa Birliği), GLONASS (Rusya) ve BeiDou'dur (Çin); BeiDou büyük olasılıkla 2020'de küresel hizmete geçmiştir.

**Soru:** GPS'in sivil ve askeri kullanımı arasında hassasiyet bakımından fark var mı? **Cevap:** Öğrenci her iki kullanımda da sapmanın büyük olmadığını, en fazla 10 metre civarında olduğunu, ama askeri sistemlerin büyük olasılıkla daha gelişmiş olduğunu söyledi. Hoca bunu doğruladı: askeri GPS alıcıları ek bir kod kullanır; buna M-code (military code) denir. Uydular herkese genel yayın yapsa da M-code kullanan askeri alıcılar sivil alıcılara göre daha yüksek hassasiyet sağlar. Hoca yine de sivil alıcıların, özellikle sporcular için üretilen daha hassas cihazların, pek çok iş için yeterince hassas olduğunu ekledi.

**Soru:** Bir akıllı telefon belirli bir yaşa geldikten sonra konum bulamamaya başlıyor; daha önce çalışan GPS alıcısı neden çalışmaz hale gelir? **Cevap:** Öğrenci bunun donanımsal bir yıpranma ya da bir satış stratejisi olabileceğini söyledi. Hoca, satış stratejisi olarak ürün ömrünü bilerek kısaltmanın Türkçede "planlı eskitme" diye adlandırıldığını hatırlattı ve bunun da bir olasılık olduğunu belirtti.

> **Ek bilgi (derste anlatılmadı):** Planlı eskitmenin İngilizce karşılığı "planned obsolescence"tır. Bir ürünün kullanım ömrünün, kullanıcıyı yeni ürün almaya yöneltmek amacıyla tasarım aşamasında bilerek sınırlandırılması anlamına gelir.

## 3. Sunum: Dopamin ve Dopamin Detoksu

İkinci sunum dopamin detoksu üzerineydi. Sunan öğrenci önce dopaminin ne olduğunu anlattı.

### 3.1 Dopamin Nedir?

Dopamin, genel olarak bilinenin aksine bir mutluluk hormonu değildir. Daha çok bizi ödül aramaya, haz alacağımız ve mutlu olabileceğimiz eylemlere motive eden ve güdüleyen bir nörotransmiterdir. Su içmek gibi en basit eylemde bile beyin dopamine ihtiyaç duyar; bunun sonucunda su içmeye güdüleniriz.

Aynı eylemin verdiği dopamin koşula göre değişir. Normal bir günde su içildiğinde salgılanan dopamin ile uzun süre susuz kalınan bir günün sonunda su içildiğinde salgılanan dopamin farklıdır. Video oyunları ve sosyal medya gibi içerikler su içmekten çok daha fazla dopamin salgılatabilir.

### 3.2 Dopamin Değerleri Tablosu

Sunumda farklı etkinliklerin "dopamin birimi" cinsinden karşılaştırıldığı bir tablo gösterildi (ekrandan, 00:20:00):

| Etkinlik | Dopamin (birim) |
|---|---|
| Arkadaşlarla eğlenmek | 120 |
| Hoşlanılan kişiden mesaj almak | 122 |
| Sevilen yemeği yemek | 130 |
| Alkol içmek | 150 |
| Video oyunları | 175 |

Sunumdaki yoruma göre daha faydalı diyebileceğimiz etkinliklerde beyin, daha zararlı ve bağımlılığa yatkın etkinliklere göre daha az dopamin salgılar. Video oyunları ve sosyal medya gibi etkinliklerde salgılanan aşırı yüksek dopamin beynin yapısını bir ölçüde bozar.

> **Ders sonrası not:** Tablodaki "dopamin birimi" değerleri büyük olasılıkla popüler bir infografikten alınmıştır; bilimsel bir ölçü birimi değildir. Sıralamayı göstermek için yorumlanmalıdır.

### 3.3 Tolerans ve Bağımlılık

Beyin kendi sağlığını korumak için bu yüksek uyarıma karşı dopamin reseptörlerini azaltır ya da dopamin salgısını düşürür. Bu yüzden aynı hazzı alabilmek için ya dozu artırma gereği duyulur ya da etkinliğe ayrılan süre uzatılır.

Sunumdaki örnek sigaradır: başlangıçta bir sigara kişiye "10 dopamin" veriyorsa, zamanla aynı sigara daha az dopamin vermeye başlar. Kişi aynı hazzı almak için iki, üç sigara içmeye başlar. Sunumda çoğu bağımlılığın temelinin bu mekanizma olduğu söylendi. Ekrandaki şekilde dopamin reseptörlerinin azalması ve salgının düşmesi gösterildi.

### 3.4 Dopamin Detoksu

Çözüm olarak Silikon Vadisi'nde yaygınlaşmış "dopamin detoksu" akımı anlatıldı. Sunumda bu akım bir doktorun adıyla anıldı.

> **Ders sonrası not:** Altyazıda adı "Dr. Cameron Shannon" diye geçiyor. Silikon Vadisi'nde "dopamin orucu" akımını yaygınlaştıran kişi büyük olasılıkla psikolog Dr. Cameron Sepah'tır.

Dopamin detoksu, yüksek dopamin veren eylemlerin sınırlandırıldığı, hatta tamamen bırakıldığı ve daha az dopamin veren günlük sorumlulukların yapıldığı bir süreçtir. Süreç oldukça zorlayıcı olabildiği için kademeli uygulanması önerildi. Örneğin sosyal medya bağımlılığı olan biri önce günde 2-4 saatlik bir aralıkta sosyal medyayı tamamen bırakabilir ya da haftada bir gün seçip o gün hiç kullanmayabilir. Böylece alışkanlık yavaş yavaş azaltılır, beyin reseptörlerinin iyileşmesi ve dopamin salgısının normale dönmesi hedeflenir.

Neden yapılmalı sorusuna şu yanıt verildi: dopamin reseptörleri "hasar görmüş" kişilerde odaklanma güçlüğü, yapılan işlerden haz alamama, hatta depresyon gibi belirtiler görülebilir. Bu kişiler başarıya götürecek işleri yapmakta da zorlanır. Detoks daha fazla odaklanmayı sağlar.

Sunumda sürecin kolay olmadığı da vurgulandı: kişi çok sıkılabilir ve bir bağımlılığı bırakırken yaşanan yoksunluk krizlerine benzer krizler yaşayabilir. Uzun vadeye odaklanıp kolay dopamin kaynaklarını sınırlandırmanın, disiplinle kontrol altında tutmanın daha tatmin edici bir yaşam sağlayabileceği söylendi.

### 3.5 Sunum Becerisi Üzerine

Sunan öğrenci sonunda biraz heyecanlı olduğunu söyleyince hoca bir gözlem paylaştı. Çevrim içi sunumda konuşmacının heyecanlı olup olmadığı zor anlaşılır. Yüz yüze sunumda biraz daha anlaşılabilir, ama onu da herkes fark etmez: ancak konuşmacıyı çok iyi tanıyan arkadaşları ya da çok sayıda konuşmacı dinlemiş deneyimli dinleyiciler fark edebilir. Hoca bunu heyecanı azaltacak bir motivasyon olarak söylediğini ve endişelenecek bir şey olmadığını belirtti.

> **Hocanın vurgusu:** Bir alışkanlığı bırakmayı anlatırken "bunu neden yapmalısınız" sorusunun yanıtını vermek önemlidir. Bağımlılıktan vazgeçmek kolay değildir; nedenini görmek dinleyiciyi ikna etmeye yardımcı olur.

Hoca ayrıca sunumda her dopamin kaynağına tek tek değinilmemesini, sürenin doğru kullanılması gereğiyle açıkladı.

### 3.6 Soru-Cevap

**Soru:** Sosyal medya şirketleri, kendilerine olan bağımlılığımızı artırmak için bir şeyler yapıyor mu? **Cevap:** Öğrenci, bu şirketlerin nöroloji uzmanlarıyla çalışarak kullanıcıların platformda daha fazla vakit geçirmesi için büyük yatırımlar yaptığını söyledi. Sosyal medya ve oyunlar sürekli yüksek dopamin salgılatacak biçimde tasarlanır. Örneğin beğeni tuşu gibi basit bir eylemin salgılattığı dopamin miktarı diğer etkinliklere göre yüksektir; kullanıcı da daha fazla dopamin almak için platformda daha uzun süre kalmak ister. Hoca, bu tür tasarım yöntemlerini daha sonra kamuoyuyla paylaşan eski sosyal medya şirketi çalışanlarının haberlere konu olduğunu ekledi.

## 4. Sunum: Oryantiring

Üçüncü sunum oryantiring sporunu tanıttı.

### 4.1 Oryantiring Nedir?

Oryantiring harita ve pusula yardımıyla yapılan bir spordur. Arazi orman ya da şehir içi olabilir. Yarışmacı haritaya bakarak yolunu ve hedeflerini bulur; amaç parkuru en kısa sürede tamamlamaktır ve sıralama buna göre yapılır.

Hedefler haritada verilen sırayla bulunmalıdır. Başlangıç noktası haritada üçgenle gösterilir; son hedeften sonra bitişe gelinir. Hedefler arasındaki rotayı her yarışmacı kendisi belirler.

Eskiden her hedefte bir zımba bulunurdu; yarışmacı kartına hedefin zımbasını basar, kontrol noktasında zımba şekillerine bakılarak hedeflerin doğru sırayla bulunup bulunmadığı denetlenirdi. Bugün elektronik bir sistem kullanılır; bu sistemle hem hedeflerin sırası hem de süre denetlenir.

Yarışmacılar yaşa (örneğin 20, 21 yaş grupları) ve başarıya (A, B gibi) göre kategorilere ayrılır. Normalde yarışmacılar birbirini izlemesin diye aralıklı çıkış yapılır; aynı anda çıkan yarışmacılar farklı kategorilerdedir.

Sunumdaki "Oryantiring için ne gerekir?" slaytında şunlar sayıldı (ekrandan, 00:35:00): harita ve pusula, tabanı dişli spor ayakkabı, ter tutmayan giysi, muhakeme yeteneği ve düşünme.

### 4.2 Tarihçe

Oryantiringin tarihi 19. yüzyılda İsveç'e dayanır (ekrandan, 00:30:00). Sözcük ilk kez 1886 yılında İsveç'te Karlberg Askeri Akademisi'nde, bilinmeyen bir araziyi harita ve pusula yardımıyla geçmek anlamında kullanıldı. İlk resmi etkinlik 1918'de İsveç'te Ernst Killander tarafından düzenlendi. Uluslararası Oryantiring Federasyonu (IOF) 1961 yılında kuruldu ve spor daha sonra pek çok ülkeye yayıldı. Türkiye'de spor 2002 yılında önce dağcılık gibi federasyonların altında başladı; Türkiye Oryantiring Federasyonu 2006 yılında kuruldu.

### 4.3 Oryantiring Haritası

Sunumda İstanbul'da bir mesire yerinde yapılmış, yeni başlayanlara yönelik bir antrenmanın haritası gösterildi (ekrandan, 00:30:00). Haritadaki bilgiler şunlardır:

- Ölçek 1:5000; harita altındaki çubuk ölçeğe göre 1 cm = 50 metre.
- Eş yükselti (kontur) aralığı 5 m.
- Parkur kutusu: "Yeni" kategorisi, parkur uzunluğu 1,8 km, tırmanış 70 m, 7 hedef; son hedeften bitişe 160 m.
- Hedefler haritada mor dairelerle ve numaralarla gösterilir, hedefler birbirine çizgiyle bağlanır; başlangıç üçgen, bitiş çift dairedir.
- Haritanın sol kenarında lejant (semboller listesi) bulunur.

Rotayı yarışmacı kendisi seçer: sunan öğrencinin anlatımına göre yoldan, orman içinden ya da patikadan gidilebileceğini söyledi. Lejanttaki semboller yarışmacının nerede olduğunu anlamasını ve geçilmesi zor yerlerden (örneğin sık çalılıklardan) kaçınmasını sağlar. Sunumda örnek olarak açık ve koşulabilir arazi, çukur ve kayalık sembollerinden söz edildi.

<!-- BELİRSİZ: Lejanttaki renk ve sembollerin anlamları altyazıda bozuk geçiyor ("sarı ... açık alan koşulabilir arazi ve çukur demek, siyah, kayalıklar, üçgen demek"); karede lejant okunamayacak kadar küçük. -->

### 4.4 Oryantiring Disiplinleri ve Türleri

Uluslararası Oryantiring Federasyonu'nun kabul ettiği dört disiplin vardır (ekrandan, 00:35:00):

- Koşarak oryantiring: en yaygın olanıdır, koşarak yapılır.
- Patika oryantiringi: özellikle engellilere yöneliktir; hız unsuru ortadan kaldırılmıştır, harita okuma ve muhakemeye dayanır.
- Dağ bisikletiyle oryantiring: koşarak oryantiringe benzer, ama bisikletle yapıldığı için mesafeler daha uzundur.
- Kayaklı oryantiring: kuzey disiplini olarak kayakla yapılır.

Bunların dışında pek çok tür vardır:

- Skor oryantiring: bütün hedefler haritadadır, yarışmacı en çok puanı toplamaya çalışır. Uzaktaki hedef daha çok puan getirir, ama belirli bir süre içinde geri dönülmesi gerekir.
- Bayrak oryantiringi: takımla yapılır. Takımın ilk üyesi parkurunu tamamlayıp gelince sıradaki üye parkura çıkar; toplam süre hesaplanır.
- Gece oryantiringi: karanlıkta fenerle yapılır, biraz da eğlence amaçlıdır.
- Eleme (knockout) sistemi: yarışmacılar tur tur elenir; örneğin ilk altıya girenler devam eder, sonra ilk üç, böylece finale kadar ilerlenir.

### 4.5 Elektronik Zaman Ölçümü ve Yarış Türleri

Elektronik sistemde yarışmacı parmağına bir çip takar. Her hedefin başında bir okuyucu bulunur; yarışmacı hedefe gelince çipi okuyucuya okutur. Yarış sonunda toplam süreyi ve ara süreleri gösteren bir döküm alınır.

Sunumda federasyonun yarış takvimi de gösterildi. Takvimde yarışlar mesafe türüne göre ayrılır:

- Sürat: daha çok hıza dayanır, şehir içinde yapılır.
- Orta ve uzun: ormanda yapılır; zorluk mesafeye ya da tırmanışa göre değişir.
- Özel yarışlar: örneğin bina içinde yapılan "indoor" yarışlarda yarışmacı katlar ve odalar arasında hedef arar.

### 4.6 Soru-Cevap

**Soru:** Yeni başlayacak olanlara ne önerirsiniz? **Cevap:** Sunan öğrenci, orman denince insanların başta biraz çekindiğini, ama sporun çok eğlenceli olduğunu ve kaybolma gibi bir sorun yaşanmadığını söyledi. Harita okuyup "neredeyim" sorusunu çözmek keyif verir.

**Soru:** Harita okumak zor mu, yeterli düzeye gelmek ne kadar zaman alır? **Cevap:** Kolay olmadığı söylendi. Yeni başlayanlara daha kolay haritalar verilir, bu yüzden başta büyük sıkıntı çekilmez; yine de bir hedefi aramak uzun sürebilir ve insanın kafası karışabilir. Harita okuma alışkanlıkla ve zamanla gelişir.

## Örnek Sorular

Bu dersteki soruların hepsi sunumlardan sonra sözlü olarak soruldu.

**Soru 1** (derste sözlü, 00:09:53): GPS ile konum belirlemek için neden en az dört uydu gerekir?

> **Cevap (derste verildi):** Tek uydu yalnız zaman bilgisi verir. İki uydunun bilgisi konumu bir bölgeyle sınırlar. Üç uydu bu bölgeyi iki noktaya indirir. Dördüncü uydunun zaman bilgisiyle tek nokta belirlenir (ekrandan, 00:10:00). Ek bilgi bloğunda belirtildiği gibi, dördüncü uydu alıcının saat hatasını da çözmeye yarar.

**Soru 2** (derste sözlü, 00:13:08): GPS sinyal bozma ve yanlış yönlendirme saldırılarına karşı ne kadar açıktır?

> **Cevap (derste verildi):** Uydu yayını herkese açık olduğu için sistem bu tür müdahalelere açıktır; özellikle savaş durumlarında bu tür saldırılar yapılabilir. Hoca, askeri alıcıların şifreli ek kod (M-code) kullandığını anlattı.

**Soru 3** (derste sözlü, 00:13:34): GPS'in başka ülkelerdeki alternatifleri var mıdır?

> **Cevap (derste verildi):** Vardır. Hoca Avrupa Birliği'nin, Rusya'nın ve Çin'in kendi sistemlerinden söz etti (büyük olasılıkla Galileo, GLONASS ve BeiDou).

**Soru 4** (derste sözlü, 00:14:20): GPS'in sivil ve askeri kullanımı arasında hassasiyet farkı var mıdır?

> **Cevap (derste verildi):** Vardır. Askeri alıcılar M-code (military code) adı verilen ek kodu kullanır ve sivil alıcılardan daha yüksek hassasiyet sağlar. Yine de sivil alıcılar da pek çok iş için yeterince hassastır.

**Soru 5** (derste sözlü, 00:16:20): Belirli bir yaşa gelen akıllı telefonların GPS alıcısının konum bulamaz hale gelmesi neyle açıklanabilir? Ürün ömrünü satış stratejisi olarak bilerek kısaltmaya ne ad verilir?

> **Cevap (derste verildi):** Donanımsal yıpranma ya da satış stratejisi olabilir. Satış stratejisi olarak ürün ömrünün bilerek kısaltılmasına "planlı eskitme" denir.

**Soru 6** (derste sözlü, 00:25:47): Sosyal medya şirketleri kullanıcıların bağımlılığını artırmak için bilinçli tasarım yapar mı?

> **Cevap (derste verildi):** Sunuma göre bu şirketler nöroloji uzmanlarıyla çalışarak platformları sürekli yüksek dopamin salgılatacak biçimde tasarlar; beğeni tuşu gibi küçük eylemler bile yüksek dopamin salgılatır ve kullanıcıyı platformda daha uzun süre tutar.

**Soru 7** (derste sözlü, 00:33:54): Oryantiringde harita okumak zor mudur, yeni başlayanlar nasıl ilerler?

> **Cevap (derste verildi):** Kolay değildir, ama yeni başlayanlara daha kolay haritalar verilir; beceri alışkanlıkla ve zamanla gelişir.

## Dersin Toparlaması

Bu derste gönüllü öğrencilerin yaptığı üç sunum dinlendi. GPS sunumunda uydu tabanlı konum belirlemenin zaman ölçümüne dayandığı, konum için en az dört uydu gerektiği, sistemin tarihçesi ve kullanım alanları anlatıldı; soru-cevapta sistemin güvenliği, ABD dışındaki alternatif sistemler, askeri ve sivil hassasiyet farkı ve planlı eskitme kavramı tartışıldı. Dopamin sunumunda dopaminin mutluluk değil güdülenme ile ilgili bir nörotransmiter olduğu, tolerans mekanizmasının bağımlılığın temelini oluşturduğu ve dopamin detoksunun kademeli uygulanabileceği anlatıldı. Oryantiring sunumunda sporun kuralları, tarihçesi, harita okuma, elektronik zaman ölçümü ve farklı disiplinleri tanıtıldı.

Hoca sunumlar arasında sunum becerilerine dair gözlemler paylaştı: çevrim içi ortamda heyecanın dinleyiciye pek yansımadığını, dinleyiciyi ikna etmek için "neden" sorusunun yanıtını vermenin önemli olduğunu ve sürenin doğru kullanılması gerektiğini vurguladı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
