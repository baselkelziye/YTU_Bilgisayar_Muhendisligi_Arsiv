# Ders 1 Çalışma Özeti: Mobil Bilgi İşleme Genel Bakış

## Genel Konular

- Dersin yaklaşımı ve mobil uygulama geliştirmenin farkı
  - Mobil programlama yalnız Java ya da Android demek değildir; farklı programlama dilleri, farklı işletim sistemleri ve farklı geliştirme yaklaşımları vardır. Ders önce mobil teknolojilerin temelini, sonra programlamayı anlatır.
  - Ders bir dil ya da işletim sistemi öğretmekten çok kavramı anlatır: mobil uygulama geliştirirken dikkate alınacak ölçütler, gerçek hayatta geçilen adımlar ve web ya da masaüstü uygulamasından farkı.
  - Akıllı telefondaki kısıtlar (işlemci, bellek, pil kapasitesi) göz önünde tutularak uygulama tasarlanır. En belirleyici kısıt pil kapasitesidir.
  - Güncel bilgi için en güvenilir kaynak developer.android.com'dur; Android Studio sürümü ve API level konusunda ortak bir seviye belirlenir, çünkü API level'a göre bazı metotlar eskir ya da farklı sorunlar çıkar.
  - Hazır kod kullanılabilir, ama kodun ne yaptığı anlaşılmalı, doğru çalıştığı doğrulanmalı ve güncel yapı tercih edilmelidir (örneğin ListView yerine RecyclerView).
  - İyi bir mobil uygulama yalnız işlevsel değil, görsel olarak da kullanıcıyı ikna eden bir uygulamadır.

- Kablosuz iletişim ve hücresel ağ nesilleri
  - Mobil teknolojileri mümkün kılan kablosuz iletişimdir (mobilite kavramı). Ev içi telefonlar, menzili artan telsiz telefonlar ve sonra GSM ağları geldi.
  - 1G analog haberleşmedir; 2G ile sayısal haberleşme ve sayısal paket taşınımı başlar, SMS gelir; ardından GPRS, 3G (UMTS), LTE, 4.5G ve 5G.
  - 5G'de gecikmenin 1 ms düzeyine inmesi beklenir; bu, otonom araçlar ve araçlar arası haberleşme (vehicle-to-vehicle, VANET) için kritiktir.
  - Hareket eden cihaz baz istasyonu değiştirir; hücrelerin örtüşmediği kör noktalarda (blind spot) bağlantı kesilebilir.

- Kablosuz haberleşme yöntemleri
  - Wi-Fi (IEEE 802.11 ailesi: a/b/g/n; araçlar arası haberleşme için 802.11p), Bluetooth, Bluetooth Low Energy (daha düşük enerjiyle veri aktarımı), NFC (Near Field Communication), GSM ağı (ses ve veri), GPS, kızılötesi (infrared), ultrasonik sensörler.
  - TCP/IP kablosuz haberleşmeye özgü bir protokol değildir: TCP el sıkışmalı, UDP teslimat garantisi olmayan iki temel protokoldür.
  - GPS (Global Positioning System) konumu en az üç uydudan gelen bilgiyle (triangülasyon) bulur. En büyük dezavantajı batarya tüketimidir; bu yüzden telefonlar özellikle şehir içinde baz istasyonu ve Wi-Fi erişim noktası bilgisini de kullanır.
  - Radyo dalgalarıyla taşımada CDMA ve TDMA gibi çoklu erişim yöntemleri kullanılır.

- Mobil cihazların gelişimi ve sensörler
  - Bir akıllı telefon 50'nin üzerinde cihazın (fotoğraf makinesi, harita, oyun konsolu, radyo, çalar saat, adım sayar vb.) yerini tutar.
  - Bilgisayar hesaplama işleri için, telefon ise sensörleri sayesinde insanla etkileşim için öne çıkar: insan odaklı (human oriented) yapı.
  - Sensörler önce askeri uygulamalarda (sensör ağları), sonra çevresel uygulamalarda (tarım, hayvan izleme) kullanıldı; 2010'larda akıllı telefonlarla insana ulaştı ve Nesnelerin İnterneti (IoT) kavramını tetikledi.
  - Belirli bir işi yapan elektronik cihazlara gömülü sistem denir; bilgisayar ve telefon ise genel amaçlıdır.
  - İnsanın beş duyusundan görme, duyma ve dokunma elektronik cihazlarda vardır; koku ve tat üzerinde çalışılmaktadır. Hız, yükseklik, basınç gibi ölçümlerde cihazlar insandan çok daha doğrudur.
  - Uyku analizi gibi uygulamalar nabız, kol hareketi ve ses kaydıyla kişiyi izler; bu, veri gizliliği sorusunu da gündeme getirir.

- Bulut bilişim ve ilgili alanlar
  - Aynı verinin farklı cihazlarda ayrı ayrı saklanması sorununu bulut teknolojisi çözer; bulut mobil teknolojiyi tamamlar.
  - Bulut hizmet modelleri: SaaS (yazılımı kurmadan kullanma), PaaS (platform kiralama), IaaS (altyapı kiralama). Sanallaştırma ile tek donanımda birden fazla sunucu kurgulanır; yük dengeleme kaynakları verimli kullandırır.
  - Mobil teknolojiler yapay zekâdan ayrı düşünülemez: telefonlar etkinlik tanıma (yürüme, otobüse binme), enerji, adım, nabız ve oksijen seviyesi takibi yapar.

- Ubiquitous (pervasive) computing ve ilgili araştırma alanları
  - Hesaplamanın her yerde ve her an görünür kılındığı yazılım mühendisliği ve bilgisayar bilimi kavramıdır; masaüstü hesaplamanın aksine her cihazda ve her konumda gerçekleşir (ekrandan, 01:55:00).
  - Kullanıcıyı konumdan, cihazdan, zamandan ve biçimden bağımsız kılar; en iyi örneği akıllı telefondur.
  - Dokunduğu alanlar: dağıtık programlama (örneğin deprem anında telefonların Bluetooth ile birbiri üzerinden mesaj aktarması, overlay networking), mobil hesaplama, konum hesaplama, mobil ağlar, bağlam farkında hesaplama (context-aware computing), sensör ağları, insan-bilgisayar etkileşimi.
  - Bağlam (context), bir varlığın o andaki durumunu ifade eden her türlü bilgidir; cihazdan beklenen bağlamı anlamasıdır (toplantıda sessize alma, eve yaklaşırken kombiyi yakma).
  - İnsan-bilgisayar etkileşimi: delikli kartlardan klavyeye, fareye, joystick'e, dokunmatik ekrana (dirençli ve kapasitif) ve sesli komuta (speech-to-text, text-to-speech) uzanan girdi yolları; cihazın bilgiyi titreşim, ışık, ton ve veri görselleştirmeyle sunması.

- Çevresel zekâ (ambient intelligence)
  - Hesaplamada, insanların varlığına duyarlı (sensitive) ve tepki veren (responsive) elektronik ortamlar (ekrandan, 02:10:00).
  - Yalnız izleyen sistem yetmez; aktüatör (actuator) ile tepki vermek gerekir: oda termostatının kombiyi kapatması gibi.
  - Sensör ağları uygulamaya özgü (application specific), IoT uygulamaları insan odaklıdır.

- Telefon ve mobil cihaz sınıflandırması
  - Çevirmeli, tuşlu, telsiz (cordless) telefonlar sabit hat (landline) üzerinden çalışır; sonra mobil telefonlar gelir.
  - Mobil telefon ikiye ayrılır: feature phone (arama ve mesaj odaklı, sensörü yok denecek kadar az) ve smartphone (dokunmatik ekran, sensörler, binlerce uygulama, kendini yönetebilme). KaiOS, feature phone'ları internete bağlayan bir işletim sistemidir (ekrandan, 02:25:00).
  - Mobil cihazlar: mobil telefonlar, tabletler, akıllı saatler, giyilebilir cihazlar, dronlar, araçlar; akıllı TV bu ailenin "kuzeni" sayılır, dizüstü bilgisayar daha çok bilgisayar sınıfındadır (ekrandan, 02:35:00).
  - Takvim gibi veri kaynakları mantıksal (sanal) sensördür.
  - Dronların sensör ağlarından farkı üç boyutta hareket edip üç boyutta kontrol edilmeleridir; sensör ağları genelde düzlemde varsayılır ve ad hoc, komşu üzerinden atlamalı (hop) haberleşir.
  - Dijital unutma (digital forgetting): cihazlarda biriken gereksiz verinin temizlenmesi ihtiyacı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Pil kapasitesi mobil dünyanın en büyük kısıtıdır
  - "Bütün hikâye pil kapasitesini iyi kullanmakla alakalı." Piller bir ay dayansaydı bu kadar optimizasyona gerek kalmazdı. GPS yerine baz istasyonu ve Wi-Fi ile konum hesaplamanın sebebi de budur.
- Mobil uygulama, web ve masaüstü uygulamasıyla aynı bakış açısıyla tasarlanmaz
  - Kısıtlar farklıdır; farklı geliştirme yaklaşımları ileride karşılaştırmalı incelenecektir.
- Terminolojiyi bilmek gerekir
  - Bluetooth ile Bluetooth Low Energy farkı, baz istasyonu ile Wi-Fi erişim noktası farkı gibi kavramlardan haberdar olmak gerekir; yalnız programlama değil, mobil teknolojileri kullanmayı da bilmek gerekir.
- 5G'nin 1 ms gecikmesi otonom araçlar için kritiktir
  - Yüksek gecikmede verilen karar kazaya yol açabilir.
- Derin öğrenme ve makine öğrenmesi
  - Ses tanımadaki büyük başarının arkasında yapay zekâ, derin öğrenme, büyük veri ve donanım gücü vardır; her bilgisayar mühendisinin bu konuda bilgi birikimi olmalıdır. Yine de her problem yapay sinir ağıyla daha iyi çözülmez.
- Veri görselleştirme
  - Sonuçları doğru grafik türü ve renklerle sunmak, başarılı sonuçların karşı tarafa ulaşması için önemlidir.

## Kısa Tekrar Notları

- Mobiliteyi sağlayan kablosuz iletişimdir; 1G analog, 2G sayısal ve SMS, sonra GPRS, 3G/UMTS, LTE, 4.5G, 5G.
- 5G hedefi yaklaşık 1 ms gecikme; otonom araçlar ve V2V haberleşme için kritik.
- Kablosuz yöntemler: Wi-Fi (802.11), Bluetooth, BLE, NFC, GSM, GPS, kızılötesi, ultrason.
- TCP bağlantılı ve güvenilir, UDP teslim garantisiz; ikisi de kablosuza özgü değildir.
- GPS: en az 3 uydu, triangülasyon; en büyük sorunu pil tüketimi; telefonlar baz istasyonu ve Wi-Fi ile konumu destekler.
- Sensörlerin gelişimi: askeri → çevresel → insan (akıllı telefon, 2010'lar) → IoT.
- Gömülü sistem: belirli bir işi yapan elektronik cihaz.
- Bulut: SaaS, PaaS, IaaS; sanallaştırma ve yük dengeleme.
- Ubiquitous/pervasive computing: her yerde, her cihazda, her an hesaplama; konum, cihaz, zaman ve biçimden bağımsızlık.
- Context: varlığın o anki durumu; context-aware uygulama bu duruma göre davranır.
- Ambient intelligence: insanların varlığına duyarlı (sensitive) ve tepki veren (responsive) ortamlar; aktüatör gerekir.
- Feature phone ve smartphone; KaiOS; mantıksal sensör (takvim).
- Mobil cihazlar: telefon, tablet, akıllı saat, giyilebilir, dron, araç; akıllı TV yakın akraba.
- Dron ve sualtı sensör ağları üç boyutlu düşünülmek zorundadır.
- Dijital unutma: gereksiz verinin cihazlardan temizlenmesi.

## Detaylı Açıklamalar

- Hücresel ağ nesilleri ve mobilite
  - Mobil teknolojinin özü, hareket eden cihazların işlerini kablosuz olarak yapabilmesidir. İlk nesil (1G) radyo sinyalleriyle analog haberleşme yapar: telefondaki sayısal sinyal analoga çevrilip taşınır, karşı tarafta yeniden sayısala çevrilir. 2G ile haberleşme sayısallaşır, sayısal paketler taşınır ve SMS doğar. Ardından GPRS paket verisi, 3G (UMTS), LTE ve 4.5G gelir. 1G ve 2G ağırlıkla ses taşırken veri taşımanın artmasıyla WhatsApp ve Telegram gibi anlık mesajlaşma uygulamaları mümkün olmuştur. IoT cihazlarının birçoğu da operatör SIM kartlarıyla GSM ağı üzerinden haberleşir.
  - Hareketli bir cihaz baz istasyonu değiştirdikçe paket kaybı artabilir; hücrelerin kesişmediği kör noktalarda bağlantı kopar. Bu sorunlar bugün azalmıştır ama tamamen bitmemiştir.

- Konum belirleme
  - GPS uydulardan alınan bilgilerle konumu hesaplar; en az üç kaynaktan gelen bilginin birleşimi (triangülasyon) kullanılır. Doğruluk şehir içinde yüksek, şehir dışında daha düşüktür, çünkü şehir içinde konum yalnız uydu ile değil, yeri sabit ve bilinen baz istasyonları ve Wi-Fi erişim noktalarıyla da belirlenir. GPS'in en büyük dezavantajı pil tüketimidir; bu yüzden telefonlar küçük hareketleri baz istasyonu ve Wi-Fi bilgisiyle, büyük hareketleri GPS ile izleyerek pili korur. GPS genel bir ad gibi kullanılsa da ABD'nin sistemidir; Rusya GLONASS'ı kullanır.

- Sensörlerden IoT'ye
  - Sensörler ilk olarak askeri alanda kullanıldı: kamp alanlarının etrafına yerleştirilen sensörler, denizaltı ve uçak sensörleri. Sonra tarım (toprak nemi belli seviyeye inince damlama sulama) ve hayvan izleme (göç yolları, kamera tuzakları) gibi çevresel uygulamalara yayıldı. Sensör düğümlerinin bir taşın arkasına düşüp görememesi gibi sorunlar düğümlere hareket kabiliyeti kazandırma ihtiyacını doğurdu.
  - 2010'larda akıllı telefonlarla sensörler insana ulaştı ve bu da IoT kavramını tetikledi: her cihazı ayrıca üretmek yerine mevcut eşyalara elektronik aksam koyarak onları akıllı hale getirmek. Bulaşık ve çamaşır makinesi gibi belirli bir işi yapan cihazlar gömülü sistemdir.
  - İnsan beş duyusuyla çevreyle iletişim kurar ve genel karar vermede robotlardan çok güçlüdür; ama hız, yükseklik ya da basınç gibi ölçümlerde cihazlar çok daha doğrudur. Gözü kapalı biri bulunduğu yüksekliği tahmin edemez, uçak ise bunu kesin bilmek zorundadır.

- Bulut bilişim
  - Bir kişinin bilgisayarı, telefonu ve tableti olduğunda aynı veri farklı yerlerde saklanır. Bulut her yerden, her cihazdan, her an erişimi sağlar. Bulut yalnız veri saklamaz; hesaplama, veritabanı ve hazır makine öğrenmesi modelleri gibi hizmetler de sunar. SaaS'ta Word ya da Excel'i kurmadan buluttan kullanırsınız; PaaS'ta bir platform ya da makine kiralarsınız; IaaS'ta bir şirket kendi altyapısını başka bir şirkete kullandırır. Eskiden web sunucusu ve veritabanı sunucusu ayrı makinelerdeydi; bugün sanallaştırma ile tek donanımda birden fazla sunucu kurgulanır. Hocanın aktardığı bir strateji, kaynakların dünyanın uyanık olan bölgelerine kaydırılmasıdır (yük dengeleme).

- Ubiquitous computing ve bağlam
  - Ubiquitous (pervasive) computing, hesaplamanın her yerde ve her an görünür hale getirildiği bir kavramdır ve masaüstü hesaplamanın aksine herhangi bir cihazda, herhangi bir konumda gerçekleşir (ekrandan, 01:55:00). Dağıtık programlama, mobil hesaplama, konum hesaplama, mobil ağlar, bağlam farkında hesaplama, sensör ağları ve insan-bilgisayar etkileşimi bu alanın dokunduğu araştırma konularıdır.
  - Dağıtık programlamaya örnek: büyük bir depremde baz istasyonları kilitlendiğinde telefonların Bluetooth gibi protokollerle birbirine mesaj aktararak bilgiyi uzak noktalara taşıması (overlay networking). Sensör ağlarında düğümlerin merkezi yapıdan bağımsız haberleşmesi de böyledir.
  - Bağlam farkında uygulama, kişinin durumunu anlar: toplantıdaysa telefonu sessize alır, eve yaklaşıyorsa evdeki cihazları devreye sokar. Takvim gibi kaynaklar mantıksal sensör görevi görür; işletim sistemleri takvimdeki toplantıya göre öneri gösterebilir.

- Telefon türleri ve mobil cihazlar
  - Feature phone'un temel görevi arama ve mesajlaşmadır; sensörü yok denecek kadar azdır, en iyi ihtimalle takvim ve e-posta vardır, anlık mesajlaşma normalde yoktur. KaiOS, bu sınıftaki tuşlu ya da küçük ekranlı telefonları internete bağlayıp WhatsApp gibi uygulamalar sunan bir işletim sistemidir ve özellikle Afrika ve Asya'da yaygınlaşmıştır. Akıllı telefonu akıllı yapan, sensörleri sayesinde çevresiyle etkileşimi, bilgi alıp verebilmesi ve bu bilgiyle karar verebilmesidir.
  - Mobil cihaz ailesi telefonlar, tabletler, akıllı saatler, giyilebilir cihazlar, dronlar (İHA/SİHA dahil) ve araçlardan oluşur. Giyilebilirler içinde en başarılısı saattir; Google Glass bir dönem heyecan yaratmış ama proje sonlanmıştır. Akıllı TV hareketli değildir ama mobil uygulama geliştirme yaklaşımlarıyla uygulama geliştirildiği ve mobil haberleşme kullandığı için ailenin uzak akrabası sayılır. IoT cihazlarının bir kısmı (buzdolabı, kombi) taşınmaz, bir kısmı (akıllı kalem) taşınabilirdir.
  - Dronların sensör ağlarından en büyük farkı üç boyutlu hareket ve kontrol gerekliliğidir. Sensör ağları arazide üç boyutta olsa da genelde düzlemde varsayılarak planlanır; sualtı sensör ağları ise derinlik nedeniyle üç boyutlu düşünülmek zorundadır.
  - Her cihaz veri ürettiği için verinin işlenmesi, saklanması ve gereksiz kısmından kurtulunması gerekir; dijital unutma kavramı bu ihtiyacı anlatır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
