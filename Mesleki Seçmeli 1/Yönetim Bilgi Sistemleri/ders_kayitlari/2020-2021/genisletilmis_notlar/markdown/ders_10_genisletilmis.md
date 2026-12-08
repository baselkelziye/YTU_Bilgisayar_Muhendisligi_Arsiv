# Ders 10 Genişletilmiş Notu: Karar Destek Sistemleri, Üst Yönetim Destek Sistemleri ve Kurumun Bilgi Sistemleriyle Yeniden Tasarımı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin çerçevesi: dijital firmada karar vermenin iyileştirilmesi
- 2. Karar destek sistemlerinin tanımı ve özellikleri
- 3. DSS türleri ve veri madenciliği işlemleri
- 4. DSS'nin yapısı ve bileşenleri
- 5. DSS uygulama örnekleri
- 6. Veri görselleştirme ve coğrafi bilgi sistemleri
- 7. Grup karar destek sistemleri (GDSS)
- 8. Üst yönetim destek sistemleri (ESS/EIS)
- 9. Kurumun bilgi sistemleriyle yeniden tasarımı
- 10. Süreç iyileştirme: BPM, TQM ve Six Sigma
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin çerçevesi: dijital firmada karar vermenin iyileştirilmesi

Dersin ilk bölümü, ders kitabının "Chapter 12 Enhancing Management Decision Making for the Digital Firm" bölümüne dayanır (ekrandan, 00:15:00). Konu, yazılım sistemleriyle yönetilen bir firmada (dijital firmada) yönetimin karar verme işinin nasıl iyileştirileceği ve bunun için bilgi sistemleri altyapısının hangi özelliklere sahip olması gerektiğidir. Hoca konuyu dört soru etrafında kurdu:

- Bilgi sistemleri yöneticilerin daha iyi karar vermesine nasıl yardım eder? Özellikle günlük işlerin dışında, bir değişim yaşandığında verilen kararlarda nasıl destek olur?
- Grup halinde karar vermede bilgi sistemleri nasıl daha etkin kullanılır? Bu, karar destek sistemlerinin "grup karar destek sistemleri" alt başlığıdır.
- Üst yönetimdeki karar verme işi için özel karar sistemleri nasıl kurulur ve nasıl desteklenir?
- Yönetimin hangi durumlarda daha zengin bir karar desteğine ihtiyacı vardır? Hoca burada üst yönetim bilgi sistemlerini (executive information systems) örnek verdi: üst yönetimin bilgi gereksinimleri için karar destek yapısının zenginleştirilmesi ve karar süreçlerinin yönetimi ile raporlanması için daha iyi sistemler kurulması gerekir.

Hoca, karar destek sistemlerinin daha önce sistem analizi dersinde bir bilgi sistemi türü olarak görüldüğünü hatırlattı ve bu derste özelliklerinin daha ayrıntılı ele alınacağını söyledi.

## 2. Karar destek sistemlerinin tanımı ve özellikleri

### 2.1 Tanım

Slaytta karar destek sistemi (Decision-Support System, DSS) üç maddeyle tanımlanır (ekrandan, 00:15:00):

- Kurumun yönetim düzeyinde çalışan bir bilgisayar sistemidir.
- Veriyi, analitik araçları ve modelleri birleştirir.
- Yarı yapılandırılmış ve yapılandırılmamış karar vermeyi destekler.

Hoca bunu şöyle açtı: DSS, kurumun orta kademe yönetiminden başlayarak orta ve üst yönetimdeki karar süreçlerine yardım eden sistemdir. İçinde o konuyla ilgili günlük uygulamalardan saklanan ve arşivlenen veri, analitik yazılım araçları ve karar modelleri birlikte çalışır.

### 2.2 Yapılandırılmamış ve yarı yapılandırılmış kararlar

Hoca bu iki kavramın anlamını özellikle açıkladı:

- **Yapılandırılmamış (unstructured) karar:** Yazılım hazırlanırken önceden tanımlanmamış sorgulardır. Özellikle üst yönetim bilgi sistemi düzeyinde, sistemin üst yöneticinin anlık sorusuna cevap verebilmesi gerekir. Yazılım tasarlanırken belirtilmemiş, o an akla gelen sorgulara hizmet verebilmek yapılandırılmamış kararı desteklemektir.
- **Yarı yapılandırılmış (semi-structured) karar:** Sistemin hemen hemen önceden tanımlanmış sorgulara cevap vermesidir.

### 2.3 Yönetim bilgi sistemi ile DSS arasındaki fark

Hoca iki sistem türünü karşılaştırdı:

- **Yönetim bilgi sistemi (MIS):** Verinin normal akışına dayanan raporlar hazırlar ve kurumun genel kontrolüne yardım eder. Bütün kurum için uygulanan bir yapıdır.
- **Karar destek sistemi (DSS):** Yarı belirlenmiş sorgulara, üst yönetim bilgi sistemi çerçevesindeyse rastgele sorgulara cevap verir. Daha esnektir, hızlı cevap verir, modellere dayanır ve sonuçları grafikle gösterir. Bütün kuruma değil, belli problemlere cevap verecek şekilde kurulur.

Hoca ayrıca yönetim bilgi sisteminin içinde de karar destek yapıları bulunabileceğini, ama tek bir karar için kurulan DSS'nin ayrı bir bilgi sistemi olarak da görüldüğünü belirtti.

## 3. DSS türleri ve veri madenciliği işlemleri

### 3.1 Model güdümlü DSS

Slayta göre model güdümlü DSS (model-driven DSS) çoğunlukla tek başına (stand-alone) çalışır ve bir model kullanarak "what-if" ve benzeri analizler yapar (ekrandan, 00:20:00). Hoca bunu "senaryo bazlı çalışan karar destek sistemi" diye özetledi: bir model kurulur, sistemdeki sorgular bu model çerçevesinde analiz edilir ve sonuçlar yorumlanır. İki tür senaryo vardır:

- **What-if analizi:** "Şunu yaparsak sonuç ne olur?" sorusu.
- **Hedef arama (goal-seeking):** Sonuçtan başa doğru gidilir: "Şu sonucu almak için ne yapmamız gerekir?"

<!-- BELİRSİZ: Altyazıda 00:26:30 civarında iki senaryo türü karışık söylenmiş ("what if senaryosu sonuçtan başa giderek"); burada hocanın sonraki anlatımına (00:31:13 ve 00:35:01) göre ikincisi goal-seeking olarak yazıldı. -->

### 3.2 Veri güdümlü DSS

Veri güdümlü DSS (data-driven DSS), önceden hazırlanmış büyük veri tabanlarından yararlı bilgiyi çıkarmak, analiz etmek ve kullanıcıya sunmak için kurulur. Bu noktada veri madenciliğinden (data mining) yararlanılır. Veri madenciliği büyük veri tabanlarındaki örüntüleri ve ilişkileri bulmaya yarar: davranışlardan yola çıkarak kurallar ortaya çıkarılır, bu kurallar yürütülerek gizli bir ilişki ya da bilgi bulunur.

### 3.3 Veri madenciliği işlemleri

Hoca DSS içinde yapılan veri madenciliği işlemlerini sıraladı ve bunların hem araştırmalarda hem yazılım mühendisliği uygulamalarında, işletmelerdeki birçok uygulamada kullanıldığını söyledi:

- **Association (bağlılık/ilişki):** Bir olaya hangi durumların bağlı olduğunu, farklı olaylar arasındaki bağlılığı tanımlar. İşletmelerde "association rule" denen kurallar geliştirilir.
- **Sequence (sıralama):** Olayların zamana bağlı olarak hangi sırada gerçekleştiğini bulur.
- **Classification (sınıflandırma):** Bir grubu tanımlamak için o gruba ait parçaların özelliklerini tanımlar; veriyi gruplara ayırır ve bir grubun elemanı olmanın kurallarını çıkarır.
- **Clustering (kümeleme):** Sınıflandırmaya benzer, ama tanımlı bir grubu tanımaz; grup tanımlanmadan önce veri içindeki farklı grupları keşfeder.

## 4. DSS'nin yapısı ve bileşenleri

### 4.1 Genel yapı

Slayttaki "Overview of a decision-support system (DSS)" şeması (ekrandan, 00:30:00, Figure 12-2) şu akışı gösterir:

```text
TPS ──────────┐
              ├──> DSS Database
External Data ┘         │
                        v
        DSS Software System
        (Models, OLAP Tools, Datamining Tools)
                        │
                        v
                 User Interface
                        │
                        v
                      User
```

Hoca şemayı şöyle anlattı: Bir DSS veri tabanı olmalıdır. Bu veri tabanı işlem işleme sisteminden (TPS) beslenebilir, dış ortamdaki veriyi de kullanabilir, dışarıdan veri girişi de yapılabilir. Kullanıcı bir arayüz (ekran, grafik arayüz) üzerinden soru sorar. Hoca şemada yalnız aşağı doğru oklar olsa da kullanıcının sorusunun sisteme giden yönünün de düşünülmesi gerektiğini belirtti. Altta DSS yazılım sistemi çalışır: modeller, OLAP araçları, veri madenciliği araçları; bunlardan biri ya da hepsi olabilir. Kullanıcı sorgu gönderdiğinde bu yazılım DSS veri tabanından veriyi alır ve cevabı üretir. DSS veri tabanı da günlük işlerin yürütüldüğü işlemsel bilgi sistemlerinden aktarılan veriyle hazırlanır.

### 4.2 Modeller

Hoca DSS yazılımındaki modellerin neler olabileceğini sıraladı: what-if ve goal-seeking gibi senaryo yapıları, simülasyonlar, istatistiksel fonksiyonlar ve finansal fonksiyonlar.

### 4.3 OLAP araçları ve OLAP küpü

OLAP (online analytical processing), anında analitik işlem yapmak demektir. Bu yapı genellikle ikiden fazla boyut üzerinde sorgulama yapılan bir küp biçiminde tanımlanır; bu yüzden "OLAP küpü" de denir. Hocanın örneği: bir ürünün satışlarını incelemek için bir eksende satış bölgesi, bir eksende ürünün renk skalası, bir eksende beden skalası bulunur. Böylece "hangi ürünün, hangi bedeninden, hangi renginden, hangi bölgede ne kadar satıldı" gibi sorgulara hazır bir veri elde edilir. OLAP küpü, hızlı sorgulamaya hazır hale getirilmiş veridir.

### 4.4 DSS bileşenleri

Slaytta DSS bileşenleri tanımlanır (ekrandan, 00:35:00):

- **DSS veri tabanı:** Kurumdaki uygulamalardan gelen tarihsel ya da anlık verinin, DSS'nin cevaplayacağı sorulara göre toplanmış halidir. Hoca boyut yelpazesinin çok geniş olduğunu vurguladı: bir PC'deki Excel tablosu da, çok büyük bir veri ambarı (data warehouse) da, günümüzde daha çok konuşulan büyük veri (big data) da olabilir.
- **Model:** Bir olgunun bileşenlerini ya da ilişkilerini gösteren soyut temsil (slayt: "Abstract representation illustrating components or relationships of a phenomenon"). Hoca modeli olaylar arasındaki ilişkileri ya da olayın elemanlarını gösteren, özetleyen yapı olarak tanımladı.
- **Duyarlılık analizi (sensitivity analysis):** Bir ya da daha fazla faktördeki değişikliğin sonuçlar üzerindeki etkisini belirlemek için "what-if" sorularını tekrar tekrar soran modeller. Buna hedeften geriye giden goal-seeking (hedef arama) analizleri de eklenir: "Şu hedef için ne olmalıdır?"

Hoca duyarlılık analizine bir satış fiyatı örneği gösterdi: satış fiyatı, her birimin değişen maliyeti ve toplam maliyet değiştikçe sonucun nasıl değiştiğini inceleyen bir tablo.

<!-- BELİRSİZ: Duyarlılık analizi tablosu 00:36:00 civarında ekranda gösterildi, ama bu ana ait kare yok; tablodaki değerler ve sütunlar aktarılamadı. -->

> **Ek bilgi (derste anlatılmadı):** Ders kitabındaki duyarlılık analizi tablosu büyük olasılıkla bir başabaş (break-even) hesabıdır: birim satış fiyatı ve birim değişken maliyet değiştirildiğinde, sabit maliyeti karşılamak için kaç birim satılması gerektiği gösterilir. Bu, what-if analizinin en yaygın elektronik tablo örneğidir.

## 5. DSS uygulama örnekleri

### 5.1 Havayolu kargo gelir optimizasyonu

Slaytta "Cargo revenue optimization of Continental Airlines" şeması gösterildi (ekrandan, 00:25:00, Figure 12-1). Şemadaki numaralı elemanlar ve akışlar:

1. Kargo rezervasyon acentesi (Cargo Booking Agent), kargo rezervasyon sistemine istek (Request) gönderir; sistemden onay ya da red (Confirm/Reject) döner.
2. Kargo rezervasyon sistemi (Cargo Reservation System), kargo büyüklüğü ve fiyat verisini (Cargo Size, Rate Data) veri tabanına gönderir.
3. Gelir yönetim sistemi (CargoProf Revenue Management System), veri tabanını kullanır ve rezervasyon sistemine kapasite ve en düşük fiyat (Availability/Minimum Price) bilgisini verir.
4. Yolcu rezervasyon sistemi (Passenger Reservation System), yolcu rezervasyon acentesinden gelen bilgilerle yolcu tahmin verisini (Passenger Forecast Data) üretir.
5. Uçuş planı sunucusu (Flight Schedule Server), bu tahmine dayanarak kargo kapasitesi tahminini (Cargo Availability Forecast) veri tabanına aktarır.

Hoca bunu şöyle özetledi: Kargo işlemleriyle ilgili büyük bir veri tabanı vardır; rezervasyon sisteminden alınan bilgilerle, uçuş listesi bilgileriyle ve yolcuların bilet alma bilgileriyle beslenir. Böylece kargo birimi bir soru sorduğunda optimize edilmiş bir cevap verilir. Bu sistem aslında bir yönetim bilgi sistemi bütünü içinde çalışan bir karar destek yapısıdır.

### 5.2 Diğer DSS örnekleri

Slayttaki "Examples of Decision-Support Systems" listesi (ekrandan, 00:40:00) ve hocanın anlatımı:

- **Bankacılık:** müşteri profillerinin çıkarılması, sınıflandırma ya da grup özelliklerinin belirlenmesi.
- **Sigortacılık:** sahtekârlık (fraud) tespiti ve müşteri satın alma davranışı üzerine çalışma. Hoca sahtekârlık tespitinin bankacılık ve sigortacılıkta çok kullanılan bir DSS örneği olduğunu söyledi.
- **Perakende:** bir markette ya da firmada promosyon seçimi.
- **Demiryolu (Southern Railway):** tren sevk ve rota kararları. Hoca bunun bütün ulaşım işlerinde, örneğin gemi taşımacılığında güzergâh kararı olarak önemli olduğunu ekledi.
- **Petrol ve gaz (Texas Oil and Gas Corporation):** potansiyel sondaj alanlarının değerlendirilmesi ve tahmini.
- **Giyim perakendesi (The Gap):** stoklama ve mağazacılık kararları. Hoca burada ayrımı vurguladı: stok işinin yürütülmesi rutin bir işlemdir ve TPS ya da MIS içinde yapılır; envanterde hangi stokların tutulacağına karar vermek ise bir DSS uygulamasıdır.
- **Havayolları:** uçuş listelerinin oluşturulması ve yolcu talep tahmini; hangi hatta ne kadar yolcu olacağı ve uçuşların hangi sıklıkta konulacağı.
- **Savunma:** savunma anlaşmalarının analizi.

### 5.3 Simülasyonun rolü

Hoca havayolu örneğinden bir ilke çıkardı: "Önce dört saatte bir uçuş koyalım, ne olacağına bakalım, sonra değiştirelim" gibi bir deneme gerçek hayatta uygulanamaz. Gerçek sistem üzerinde deneme yapmak pahalı ya da riskli olduğunda, cevap bir simülasyon içinde aranır ve karar mekanizması DSS çerçevesinde kurulur.

### 5.4 Fiyatlandırma kararları için DSS

Slayttaki "DSS for Pricing Decisions" maddeleri (ekrandan, 00:45:00):

- Yazılım, benzer ürünlerin birkaç yıllık satış verisini analiz ederek her ürün için bir "mevsimsel talep eğrisi" (seasonal demand curve) tahmin eder ve farklı fiyatlarda her hafta kaç birim satılacağını öngörür.
- Yazılım satış geçmişini kullanarak müşteri talebinin fiyat değişikliklerine ne kadar duyarlı olacağını tahmin eder.

Hocanın örneği bir mağazada bu sezonun giyim ürünlerinin fiyatına karar verilmesidir. Önceki yıllarda hangi fiyattan ne kadar satıldığına ve talep eğrisinin nasıl oluştuğuna bakılarak fiyat belirlenir. Farklı fiyat değişikliklerine göre müşteri talebinin nasıl değişeceği bir duyarlılık analiziyle incelenir.

### 5.5 Tedarik zinciri yönetiminde DSS

Hoca derste daha önce görülen tedarik zinciri yönetimini (supply chain management) hatırlattı: hammaddenin farklı seviyedeki tedarikçilerden alınması, üretimde kullanılması ve dağıtım üzerinden müşteriye ulaşması. Bu akışta DSS şu kararlara yardım eder:

- Envanterdeki stok seviyelerinin modellenmesi.
- Üretim planlaması: hangi üründen, hangi renkte, hangi bedende ne kadar üretileceği; iş listesi kararları.
- Taşıma ve dağıtım: üretimden sonra dağıtım firması, toptancı ve müşteri zincirinde ulaşımın nasıl daha kârlı sağlanacağı.
- Firmaların envanter devir hızı, toplam tedarik zinciri maliyeti ve ürünü piyasaya çıkarma süresi gibi ölçütlerde yeni performans hedefleri koyması.

Hoca öğrencilerin çevrelerindeki firmalardan yeni DSS örnekleri geliştirebileceğini söyledi.

### 5.6 Müşteri analizi ve segmentasyonu için DSS

Slayttaki şema (ekrandan, 01:10:00, Figure 12-4) bir müşteri veri ambarını merkeze alır. Veri ambarında şu veriler bulunur: eski sistem verisi (legacy data), web sitesi işlem verisi, çağrı merkezi verisi, üçüncü taraf verisi ve ERP verisi. Hoca legacy veriyi büyük kurumdaki temel uygulamalardan, örneğin müşteri bilgi sisteminden gelen veri olarak açıkladı.

Şemanın solunda dört soru, sağında her soruya karşılık gelen analiz vardır:

| Soru | Analiz |
|---|---|
| 1. En sık alışveriş yapan müşterilerimiz kim? | İstatistiksel analizle en sık alışveriş yapanların ilk %25'ini belirle. |
| 2. Satış noktalarımıza yakın mı oturuyorlar? | Konum ile satış sıklığı arasında korelasyon kur. |
| 3. Bu müşterileri nasıl yeniden segmentlere ayırabiliriz? | Yeni müşteri segmentlerini doğrula: mağaza yakınında oturmayan sık müşteriler; mağaza yakınında oturan sık müşteriler; mağaza yakınında oturan seyrek müşteriler. |
| 4. Bu segmentlere nasıl daha iyi ulaşabiliriz? | Her müşteri segmenti için veri tabanını ayrıntılı bilgi almak üzere sorgula. |

Hoca korelasyon adımını "daha yakında oturanlar daha mı çok alışveriş yapıyor?" sorusu olarak açıkladı. Segmentasyon, veriyi gruplara ayırma işlemidir; sonra her grup için ayrı sorgulama yapılarak o müşterilerin durumu incelenir.

### 5.7 Müşteri ilişkileri yönetiminde DSS

Hoca müşteri ilişkileri yönetiminin (CRM) DSS ve veri madenciliğinin en çok örneği bulunan alanlardan biri olduğunu söyledi: satış verileri ve müşteri özellikleri üzerinde çalışılır. CRM için DSS'de tahmine dayalı analiz (predictive analysis) yapılır: tarihsel veri kullanılır, gelecekteki koşullar hakkında varsayımlar yapılır ve veri madenciliği teknikleriyle olayların sonuçları tahmin edilir.

## 6. Veri görselleştirme ve coğrafi bilgi sistemleri

Slayttaki tanımlar (ekrandan, 01:15:00):

- **Veri görselleştirme (data visualization):** Büyük miktardaki verideki örüntü ve ilişkileri, veriyi grafik biçimde sunarak kullanıcının görmesine yardım eden teknoloji. Hoca analizlerden çıkan sonuçların grafikle gösterilebildiğini vurguladı.
- **Coğrafi bilgi sistemi (Geographic Information System, GIS):** Planlama ve karar vermeyi geliştirmek için sayısallaştırılmış haritalar kullanarak veriyi analiz eden ve gösteren yazılımlı sistem.

Hocanın GIS örnekleri: harita üzerinden hasta yoğunluğunun gösterildiği uygulamalar ve en çok kullanılan yön bulma ile araç yönlendirme sistemleri. Hoca ayrıca var olan ya da potansiyel müşterinin karar verme sürecini desteklemek için web tabanlı müşteri karar destek sistemleri kurulabileceğini söyledi.

## 7. Grup karar destek sistemleri (GDSS)

### 7.1 Tanım

GDSS, yapılandırılmamış problemlerde karar oluştururken bir grup karar vericinin birlikte çalışmasını kolaylaştıran etkileşimli, bilgisayar tabanlı bir sistemdir. Hoca nedenini şöyle açıkladı: kararı her zaman tek kişi vermez. Modellerden ve büyük veriden yararlanan bir DSS'ye bazen bir kişi soru sorup cevap almaz; birbirinden uzakta da olabilen bir grup birlikte karar verir. Bu durum için kurulan sisteme grup karar destek sistemi denir.

### 7.2 GDSS bileşenleri

Slayttaki üç ana bileşen (ekrandan, 01:20:00):

- **Donanım:** konferans ortamı ve elektronik donanım. Hoca farklı karar vericileri elektronik olarak bir araya getirecek bir yapı gerektiğini söyledi.
- **Yazılım araçları:** fikirleri düzenleme, bilgi toplama, sıralama ve öncelik belirleme araçları.
- **İnsanlar:** katılımcılar, eğitimli bir kolaylaştırıcı (facilitator) ve donanımla yazılımı destekleyen personel. Hoca katılımcıların da bu olanaklar hakkında eğitilmiş olması gerektiğini ekledi.

Sonraki slaytlarda (01:20:00 karesinde slayt listesinde görünen) yazılım araçları ayrıntılı sıralanır: elektronik anketler, elektronik beyin fırtınası araçları, fikir düzenleyiciler, anket araçları, oylama ya da öncelik belirleme araçları, paydaş tanımlama ve analiz araçları, politika oluşturma araçları ve grup sözlükleri. Hoca bu araçları tek tek açıkladı:

- Elektronik anket düzenleyebilme ve anketleri basitçe değerlendirme araçları.
- Beyin fırtınasını destekleyen yazılım altyapısı ve fikirlerin yönetimi için araçlar.
- Karar vermede öncelikler varsa bunları baştan belirlemeyi sağlayan araçlar.
- Gruptaki her paydaşın tanımlanıp analiz edilebilmesi.
- Kuralların belirlendiği ve yerleştirildiği araçlar.
- Grup sözlüğü: o çalışmayla ilgili ortak bir sözlük oluşturulması.

Hoca bu maddelerin bir kısmının birbirine çok yakın olduğunu, aynı şeyi başka biçimde söyler gibi göründüğünü de belirtti.

### 7.3 Bir GDSS toplantısı

Slayt listesinde görünen "Overview of a GDSS Meeting" maddelerine (ekrandan, 01:20:00) ve hocanın anlatımına göre: her katılımcının bir iş istasyonu ya da katılım sağlayacağı bir donanımı olur; iş istasyonları ağa ve kolaylaştırıcının konsoluna bağlıdır; katılımcıların gruba gönderdiği veriler toplanır ve bir dosya sunucusunda saklanır; kolaylaştırıcı ekran görüntülerini projeksiyon ekranına yansıtır. Hoca ayrıca grup karar sürecini grafikle gösterecek araçların da gerektiğini söyledi.

### 7.4 Grup sistem araçları

Slayttaki "Group system tools" şeması (ekrandan, 01:25:00, Figure 12-5) şu yapıdadır:

```text
Session Manager ──> Session Planning <──> Group Interaction
                         │                 ├─ Idea Generation    <── Brainstorming, Topic Commenter, Group Outliner
                         │                 ├─ Idea Organization  <── Idea Organizer, Issue Analyzer, Group Writer
                         │                 ├─ Prioritizing       <── Vote Selection, Alternative Eval., Questionnaire, Group Matrix
                         │                 └─ Policy Development <── Policy Formation, Stakeholder ID.
                         │                          │
                         └────────> Organizational Memory <──┘
                                          ^
                                          │
        Enterprise Analyzer, Graphical Browser, Group Dictionary, Brief Case,
        Access to information, Personal productivity
```

Hocanın anlatımıyla akış şöyledir:

- Bir oturum yöneticisi (session manager) oturumu planlar; grup etkileşimli olarak çalışır.
- **Fikir üretme:** beyin fırtınasıyla fikir üretilir ve konu hakkında bir çerçeve çizilir.
- **Fikir düzenleme:** fikri oluşturmak için olaylar analiz edilir ve grup fikirleri yazıya geçirir.
- **Önceliklendirme:** seçim yapılır, alternatifler değerlendirilir, anketler uygulanır ve fikirleri önceliklendirmek için grup tarafından bir matris oluşturulur.
- **Politika geliştirme:** bu fikirler hakkında bir kural ya da politika ortaya konur.
- **Kurumsal hafıza:** fikirler ve kararlar kurumsal hafızaya yerleştirilir; oturum planlanırken de kurumsal hafızadan bilgi alınır ve oturum planı oraya aktarılır.
- Kurumsal hafızaya kurum analizi, grafik gösterim, grup sözlüğü, özet dosya (brief case), bilgiye erişim ve kişisel verimlilik araçlarından da bilgi akar.

### 7.5 GDSS grup kararını nasıl iyileştirir?

Slayt listesindeki "How GDSS Can Enhance Group Decision Making" maddeleri (ekrandan, 01:25:00 ve 01:30:00) ve hocanın anlatımı:

- Katılımcı sayısı artarken verimlilik de artabilir.
- Daha işbirlikçi bir ortam yaratılır.
- Yazılım araçları fikirleri düzenleme, değerlendirme ve toplantı sonuçlarını saklamada yapılandırılmış yöntemler izler.
- Üretilen fikir sayısı artar; böylece karar zenginleşir.
- Daha katılımcı ve demokratik bir karar verme ortamına götürebilir.
- **Kurumsal hafıza:** kurum geçmişinden öğrenilenlerin karar verme ve başka amaçlar için kullanılmak üzere saklanması (ekrandan, 01:30:00).

Hoca kurumsal hafızayı açtı: Kurumda daha önce gerçekleşmiş işlemler arşivde bulunur ve karar vermede kullanılabilir. Bu arşiv verisinin öğrenmeye imkân verecek biçimde saklanması kurumsal hafızadır.

### 7.6 DSS ile ESS arasındaki geçiş

Hoca karar türü ile sistem türünü ilişkilendirdi: kararlar yarı yapılandırılmış olduğunda DSS kullanılır. Yapılandırılmamış, anlık kararlarda ise üst yönetim bilgi sistemi (EIS) ile DSS arasında zaman zaman geçişler olabilir. Üst yönetim sistemlerinde asıl hedef, üst yönetime bilgi sağlamaktır.

> **Hocanın vurgusu:** Executive support system (ESS) ile executive information system (EIS) aynı anlamda kullanılır. Kurumlarda bilgi sistemi yapısı olarak ESS adı görülür, sistem analizi kitabında ise EIS geçer. Üst yönetim bilgi sistemi ya da üst yönetim destek sistemi; iki şekilde de ifade edilebilir.

## 8. Üst yönetim destek sistemleri (ESS/EIS)

### 8.1 Özellikler

Slayt listesinde görünen ESS tanım maddeleri (ekrandan, 01:35:00) ve hocanın anlatımı:

- Üst yönetimin bilgi gereksinimlerine odaklanır.
- İç ve dış kaynaklardan gelen veriyi birleştirir. Hoca yalnız iç kaynakların değil dış kaynakların da kullanıldığını vurguladı.
- Değişen bir problem dizisine odaklanabilen ve uygulanabilen genelleştirilmiş bir hesaplama ve iletişim ortamı yaratır. Hoca bunu, veriye her an ve kolay ulaşılabilen, kullanıcının veriye hızlı erişeceği bir ortam olarak açıkladı.

ESS'nin yaptıkları (ekrandan, 01:35:00):

- Kurumsal performansı izler.
- Rakiplerin faaliyetlerini izler.
- Sorunları fark eder.
- Fırsatları belirler.
- Eğilimleri tahmin eder.

Hoca, ESS'nin daha önce de işlendiğini, ama burada karar mekanizması açısından DSS ile farkını görmek için tekrar ele alındığını söyledi.

### 8.2 ESS'nin kurumdaki rolü

Slayttaki maddeler (ekrandan, 01:35:00 karesinin slayt listesinde ve 01:40:00) ve hocanın açıklaması:

- Bütün kurumdan veriyi bir araya getirir.
- Yöneticilerin veriyi seçmesine, erişmesine ve kendine göre düzenlemesine izin verir.
- Yöneticinin ve astlarının aynı veriye aynı şekilde bakabilmesini sağlar. Hoca bunu "aynı veriye farklı bakış açılarıyla, herhangi bir boyutta bakılabilmesi" olarak anlattı.

Hoca bunun anlamını şöyle özetledi: Bütün organizasyon hakkında birleşik veri bulunduran, kurumla ve dış ortamla ilgili büyük veriyi hazır tutan bir sistem, yöneticilerin bu veriyi kolayca seçmesine, erişmesine ve kendine özel biçimde birleştirmesine hizmet eder.

### 8.3 Drill down

Slayttaki tanım: "Özet veriden giderek daha alt ayrıntı düzeylerine inebilme yeteneği" (ekrandan, 01:40:00). Hoca Türkçe karşılık olarak "veri sondajı" dedi ve şu örneği verdi:

1. Yöneticiye bu yılın sonbahar dönemindeki toplam satış verisi sunulur.
2. OLAP küpleriyle bir kademe ayrıntıya inilerek sonbaharın üç ayındaki satışlar bölgelere göre görülür.
3. Daha az satış olan bölgede, üç ay içinden satışın en az olduğu ayın satışları ayrıntılı incelenir.
4. O bölgedeki şehirlere inilir: hangi şehirde daha az satış olduğu ve oradaki satışlar görülür.

Böylece kademe kademe özet veriden ayrıntılı veriye ulaşılır.

### 8.4 ESS geliştirme ve faydaları

Hoca ESS kurulurken kullanımın kolaylaştırılması gerektiğini, ortamı izleyerek iç ve dış kaynaklardan bilgi alabilme özelliğinin eklenmesi gerektiğini söyledi. Faydaları:

- Olası eğilimlerin analizine ve karşılaştırmalara daha hızlı ulaşılır.
- Daha fazla veri daha açık ve anlaşılır hale gelir; örneğin drill down veriyi kademe kademe netleştirir.
- Karar verme hızlanır; sorgulara hızlı cevap verildiği için geleceğe dair tahminler de hızlanır.
- Yönetim performansı gelişir; yöneticinin kontrol yeteneği artar ve aktiviteler daha iyi izlenir.
- Pazar koşullarındaki değişimler daha iyi fark edilir, iş gücü daha iyi izlenir ve geri besleme (feedback) daha görünür olur.
- Firmanın performansını analiz etmek için var olan ölçümlere müşteri, iç süreçler ve büyüme gibi ek işletme perspektiflerinden ölçümler eklenebilir.

> **Ek bilgi (derste anlatılmadı):** Finansal ölçütlere müşteri, iç iş süreçleri ve öğrenme/büyüme perspektiflerini ekleyen yaklaşım büyük olasılıkla "dengeli puan kartı" (balanced scorecard) modelidir; ders kitabının bu bölümü bu modele dayanır.

### 8.5 Kurum çapında raporlama: stratejik performans yönetim araçları

Slayttaki örnekler (ekrandan, 01:45:00):

- SAP: web tabanlı mySAP.com, Management Cockpit.
- PeopleSoft: web tabanlı Enterprise Performance Management (EPM).

Hoca bu araçların kurumsal sistemlerde stratejik performans yönetimi için kullanıldığını söyledi ve sektörde başka örneklerin araştırılmasını istedi (bkz. Örnek Sorular).

## 9. Kurumun bilgi sistemleriyle yeniden tasarımı

### 9.1 Bölümün amacı

Dersin ikinci bölümü "Chapter 13 Redesigning the Organization with Information Systems" üzerineydi (ekrandan, 02:10:00). Hoca bağlantıyı şöyle kurdu: önceki bölümde karar destek sistemleri ve üst yönetim bilgi/destek sistemleri görüldü; bu sistemlerden kurumdaki bilgi sistemlerini yeniden düzenlerken de yararlanılır. Bu bölümün soruları:

- Kurumda yeniden tasarım (reengineering) ve yeniden organizasyon çalışmaları yapılırken bilgi sistemleri nasıl daha etkin kullanılır, işletme stratejisi nasıl oluşturulur?
- Şirket yeni bir yapılanmaya geçtiğinde bilgi sistemlerinin buna katkısı nedir, bilgi sistemleri bu yeniden organizasyonun içine nasıl yerleştirilir? Bilgi sistemlerinin kendisinde de yeniden yapılanma gerekir; işletme planlarına bilgi sistemi stratejisi de eklenmelidir.
- Yeni bir bilgi sistemi oluşturmanın adımları ve alternatif yöntemleri nelerdir? Hoca birçok firmanın uygulamalarının elektronik sistemlere ve web sistemlerine dönüştüğünü, bu dönüşümün özellikle on yıl kadar önce yoğun yaşandığını hatırlattı.
- Sistem geliştirmenin temel riskleri nelerdir? Hoca riskin belirsizlikten doğduğunu, bunun yazılım mühendisliğinde de konuşulduğunu söyledi.
- Yeni sistemlerin ve iş süreçlerinin stratejik etkisi ne zaman en büyük olur?

### 9.2 Bilgi sistemi planı

Slayt listesinde görünen tanıma (ekrandan, 02:10:00) göre bilgi sistemi planı, sistem geliştirmenin yönünü gösteren bir yol haritasıdır: gerekçe, mevcut durum, yönetim stratejisi, gerçekleştirme planı ve bütçe. Hoca bu yol haritasının gerçek duruma, yönetim stratejisine, gerçekleştirme planlarına ve bütçeye uygun olması gerektiğini vurguladı.

### 9.3 Kurumsal analiz (iş sistemleri planlaması)

Slayttaki tanım (ekrandan, 02:10:00): kurumsal analiz (enterprise analysis, business systems planning), kurum çapındaki bilgi gereksinimlerinin analizidir ve temel varlıkları ve nitelikleri belirler. Hoca, öğrencilerin ileride bir kurumda yazılım sorumlusu olarak bilgi sistemlerinin yapılanmasını planlamak ve karar vermek zorunda kalabileceklerini söyledi. Bunun için hem bilgi sistemlerinin birbiriyle uyumlu çalışması konusunda bilgi, hem de kurumun işleyişini tanımak gerekir.

### 9.4 Kritik başarı faktörleri (CSF)

Slayt listesindeki tanım (ekrandan, 02:35:00): kritik başarı faktörleri; sektör, firma, yönetici ve daha geniş çevre tarafından şekillenen, az sayıda ve kolayca tanımlanabilen işlemsel hedeflerdir; kurumun bilgi gereksinimlerini belirlemek için kullanılır. Hoca bu hedeflerin sayısal olarak ifade edilebilmesinin önemini vurguladı.

Slayttaki "Using CSFs to develop systems" şeması (ekrandan, 02:35:00, Figure 13-2):

```text
Manager A CSFs   Manager B CSFs   Manager C CSFs   Manager D CSFs
        └───────────────┴────────┬───────┴────────────────┘
                                 v
                 Aggregate + analyze individual CSFs
                                 v
                 Develop agreement on company CSFs
                                 v
                        Define company CSFs
                    ┌────────────┴────────────┐
                    v                         v
          Define DSS and databases   Use CSFs to develop
                                     information systems priorities
```

Hocanın anlatımıyla: Kurumdaki her yönetici kendi kritik başarı faktörlerini belirler. Bunlar birleştirilir ve her biri analiz edilir. Kurumun ortak CSF'leri üzerinde uzlaşılır ve kesin tanımları yapılır. Bu CSF'ler DSS ve veri tabanlarının tanımında kullanılır; bilgi sistemlerinin geliştirilmesinde önceliklendirme yapılırken de kullanılır. Böylece yeni bir sistem kurulurken hangi seçimin hangi başarı faktörüne hizmet ettiği bellidir. Bu değer bir kişiden değil, birçok yöneticinin tek tek verdiği CSF'lerin birleştirilmesinden çıkar.

### 9.5 Kurumsal değişimin yelpazesi

Slaytlardaki "The Spectrum of Organizational Change" maddeleri (ekrandan, 02:15:00, önceki slayt listede görünür):

- **Otomasyon (automation):** performansı hızlandırma.
- **Prosedürlerin rasyonelleştirilmesi (rationalization of procedures):** işletme prosedürlerinin sadeleştirilmesi.
- **İş süreçlerinin yeniden tasarımı (business process reengineering):** iş süreçlerinin kökten yeniden tasarlanması.
- **Paradigma kayması (paradigm shift):** kökten yeniden kavramsallaştırma.

Hoca bunları şöyle açtı: Otomasyonda iş süreçleri aynı kalır, yalnız belli bilgi sistemleriyle daha iyi çalışır hale getirilir; otomasyonlar birbiriyle ilişkilendirildikçe bütün kurumu etkileyebilir. Yeniden tasarımda kurumdaki yapılanma ve iş süreçleri değişir; yönetim kademeleri ve departmanların işleyişi yeniden yapılandırılabilir. Paradigma kaymasında ise kurumun hedefleri ve doğruları değişir; bu en radikal değişimdir.

> **Hocanın vurgusu:** Risk otomasyonda en azdır; rasyonelleştirmede, yeniden tasarımda daha fazladır, paradigma kaymasında en fazladır. Ama doğru değişiklikler yapılmışsa geri dönüşler, yani ödüller de aynı sırayla artar. Bu kararları verenler arasında yazılım ve bilgi sistemi sorumluları da yer alır.

<!-- BELİRSİZ: Hoca risk/getiri ilişkisini bir şekille ("Organizational change carries risks and rewards") anlattı; bu şeklin karesi yok, yalnız slayt listesinde küçük görünüyor. Sıralama altyazıdan alındı. -->

### 9.6 İş akışı yönetimi

Slayttaki tanım (ekrandan, 02:20:00): iş akışı yönetimi (workflow management), belgelerin bir yerden diğerine kolay ve verimli taşınabilmesi için iş prosedürlerinin sadeleştirilmesi sürecidir. Hoca iş akışı yönetimini, bir işin gerçekleşmesi için uygulanan adımlar dizisinin yönetimi olarak açıkladı ve yeniden tasarım çalışmalarında önemli yer tuttuğunu söyledi. Eski yıllarda bunun karşılığı evrak takibi yazılımlarıydı; bugünkü iş akışı yönetimi yalnız evrakın bir yerden bir yere gitmesini değil, bütün iş adımlarının yürütülmesini kapsar. Hoca bunu, 25-30 yıl önceki evrak takibinin iş akışı yönetimi olarak yenilenmesi diye nitelendirdi.

### 9.7 Etkili yeniden tasarımın adımları

Slayttaki maddeler (ekrandan, 02:25:00) ve hocanın açıklaması:

- Üst yönetim geniş bir stratejik vizyon geliştirmelidir.
- Yönetim mevcut süreçlerin performansını anlamalı ve temel çizgi (baseline) olarak ölçmelidir.
- Bilgi teknolojisinin süreç tasarımını en başından etkilemesine izin verilmelidir.
- BT altyapısı iş süreci değişikliklerini destekleyebilmelidir.

Hoca bunlar sağlanırsa etkili bir yeniden tasarım çalışması kurulabileceğini söyledi.

### 9.8 Örnek: ABD'de konut kredisi sürecinin yeniden tasarımı

Hoca ders kitabındaki "Redesigning mortgage processing in the United States" örneğini gösterdi (02:22:00 civarı). Yeniden tasarımdan önce süreç, masadan masaya kâğıt aktarılan, çok sayıda sıralı adımdan oluşan bir evrak takibi biçimindeydi ve daha uzundu. Yeniden tasarımdan sonra süreç, ekip yaklaşımı ve bilgi sistemlerinin daha iyi kullanımıyla yeniden kurulmuş ve bir veri akış diyagramıyla gösterilmişti.

<!-- BELİRSİZ: Konut kredisi şemasının (Figure 13-4) karesi yok; adımlar ve kutu adları aktarılamadı. -->

> **Ek bilgi (derste anlatılmadı):** Ders kitabındaki bu örnekte büyük olasılıkla eski süreçte başvuru, kredi kontrolü, değerleme, kredi onayı ve kapanış gibi adımlar ayrı masalarda sırayla yürütülürken, yeni süreçte bu işler ortak bir veri tabanına erişen ekipler ve iş istasyonları tarafından paralel yürütülür; böylece onay süresi kısalır.

## 10. Süreç iyileştirme: BPM, TQM ve Six Sigma

Hoca iş süreci yönetimi, toplam kalite yönetimi ve Six Sigma'nın işletmelerdeki süreç iyileştirme yaklaşımları olduğunu söyledi.

### 10.1 İş süreci yönetimi (BPM)

Slayt listesindeki tanım (ekrandan, 02:30:00): BPM, kurumların iş dünyasının birçok alanında aynı anda gereken artımlı süreç değişikliklerini yönetmesini sağlar. Kurumun çok sayıda iç iş sürecini ve diğer şirketlerle paylaştığı süreçleri iyileştirme ihtiyacına yönelik bir metodoloji sunar. Hoca bunu "değişiklik gerektiğinde bunu küçük artımlarla, süreçlerle yönetme işi" olarak açıkladı; metodoloji kurumun ihtiyaçlarını dikkate alır ve değişiklikler buna göre yapılır.

### 10.2 Toplam kalite yönetimi (TQM)

Slayttaki tanım (ekrandan, 02:30:00): TQM, kalite kontrolünü kurumdaki herkesin paylaştığı bir sorumluluk yapan kavramdır. Hoca birçok şirketin TQM'e göre yönetildiğini, yazılımdaki kalite kontrolü ve ürün kontrolünün birleşerek kurumdaki tüm çalışanların ve tüm alanların kaliteden sorumlu olduğunu söyledi. Bazı yazılım kalite kitaplarında toplam kalite yönetimi altında yazılım kalite kontrolü bölümleri bulunur.

### 10.3 Six Sigma

Slayttaki tanım (ekrandan, 02:30:00): Six Sigma, milyon fırsatta 3,4 hatayı temsil eden belirli bir kalite ölçüsüdür. Hoca bunu kaliteyi göstermek ve belirlemek için kullanılan bir ölçüm biçimi olarak tanıttı.

### 10.4 Bilgi sistemlerinin TQM'e katkısı

Hocanın saydığı katkılar:

- Ürünü ya da üretim sürecini basitleştirmek.
- Kıyaslama (benchmark) sistemleri kurmak.
- Müşteri taleplerini ürün ve hizmetleri geliştirmede rehber olarak kullanmak.
- Döngü süresini kısaltmak.
- Tasarımın kalitesini ve hassasiyetini artırmak.
- Üretimin daha hatasız olmasını sağlamak.

Bilgi sistemlerinin kullanımıyla toplam kalite daha kolay gerçekleştirilebilir hale gelir.

## Örnek Sorular

**Soru 1** (ekrandan, 01:10:00): Bir perakende firmasının müşteri veri ambarında eski sistem verisi, web sitesi işlem verisi, çağrı merkezi verisi, üçüncü taraf verisi ve ERP verisi bulunmaktadır. Bir DSS bu veri ambarı üzerinde şu dört soruya hangi analizlerle cevap verir?

1. En sık alışveriş yapan müşterilerimiz kim?
2. Satış noktalarımıza yakın mı oturuyorlar?
3. Bu müşterileri nasıl yeniden segmentlere ayırabiliriz?
4. Bu segmentlere nasıl daha iyi ulaşabiliriz?

> **Çözüm (derste verildi):**
> 1. İstatistiksel analizle en sık alışveriş yapanların ilk %25'i belirlenir.
> 2. Konum ile satış sıklığı arasında korelasyon kurulur ("yakında oturanlar daha mı sık alışveriş yapıyor?").
> 3. Yeni segmentler doğrulanır: mağaza yakınında oturmayan sık müşteriler, mağaza yakınında oturan sık müşteriler, mağaza yakınında oturan seyrek müşteriler.
> 4. Her segment için veri tabanı ayrıntılı bilgi almak üzere ayrı ayrı sorgulanır.

**Soru 2** (derste sözlü, 01:44:48): Kurumsal sistemler için stratejik performans yönetim aracı olarak SAP'nin bir ürünü slaytta gösterildi. Sektörde bu amaçla çalışan başka bir yazılım ürünü var mıdır? Hangi araçtır, hangi firma üretir, ne yapar? Örnek veriniz.

> **Çözüm (derste verilmedi):** Aynı slaytta ikinci örnek olarak PeopleSoft'un web tabanlı Enterprise Performance Management (EPM) ürünü yer alır (ekrandan, 01:45:00). Bu tür araçlar kurum çapındaki işlem verisini toplayıp yöneticilere performans göstergeleri, karşılaştırmalı raporlar ve drill down imkânı sunar; hedeflerle gerçekleşen değerleri karşılaştırarak stratejinin izlenmesini sağlar. Güncel bir ürün seçilirken üretici firma, sunduğu gösterge panoları, veri kaynaklarıyla bütünleşme ve tahmin özellikleri anlatılmalıdır.

**Soru 3** (derste sözlü, 02:24:12): ABD'deki konut kredisi sürecinin yeniden tasarımı örneğine benzer biçimde, üniversitede elektronik belge yönetim sistemine geçilmeden önceki evrak/iş akışı ile bu sisteme geçildikten sonraki iş akışını karşılaştırınız. Öğrenci işleri ya da genel evrak akışı gibi iyi bilinen bir süreç seçilebilir.

<!-- BELİRSİZ: Altyazıda sistemin adı "EBSS" geçiyor; büyük olasılıkla üniversitenin elektronik belge yönetim sistemi (EBYS) kastediliyor. -->

> **Çözüm (derste verilmedi):** Karşılaştırma iki iş akışı şemasıyla kurulabilir. Önceki durumda bir dilekçe kâğıt olarak hazırlanır, imza için birimden birime elden taşınır, her masada kayıt defterine işlenir ve süreç sıralı ilerler; belgenin nerede beklediği izlenemez. Elektronik sistemde belge sisteme bir kez girilir, onay adımları iş akışı kurallarıyla otomatik yönlendirilir, ilgili kişiler aynı belgeye aynı anda erişir, her adımın durumu ve süresi izlenebilir ve arşivleme otomatik olur. Bu fark, dersteki kâğıt aktarımlı sıralı süreçten ekip ve bilgi sistemi destekli sürece geçişin bir örneğidir.

## Dersin Toparlaması

Ders iki ana bölümden oluştu. İlk bölümde karar destek sistemleri ele alındı: DSS'nin orta ve üst yönetimde veriyi, analitik araçları ve modelleri birleştirerek yarı yapılandırılmış ve yapılandırılmamış kararları desteklediği, MIS'ten esnekliği, modele dayanması ve probleme özel olmasıyla ayrıldığı görüldü. Model güdümlü DSS'de what-if ve goal-seeking senaryoları, veri güdümlü DSS'de association, sequence, classification ve clustering gibi veri madenciliği işlemleri kullanılır. DSS'nin TPS ve dış veriden beslenen veri tabanı, modeller, OLAP ve veri madenciliği araçlarından oluşan yazılımı ve kullanıcı arayüzü incelendi; kargo optimizasyonu, fiyatlandırma, tedarik zinciri ve müşteri segmentasyonu gibi örneklerle somutlaştırıldı. Ardından grup kararları için GDSS'nin donanım, yazılım ve insan bileşenleri, grup sistem araçları ve kurumsal hafıza; üst yönetim için ESS'nin iç ve dış veriyi birleştirmesi, performansı izlemesi ve drill down yeteneği anlatıldı.

İkinci bölümde kurumun bilgi sistemleriyle yeniden tasarımına geçildi. Bilgi sistemi planının bir yol haritası olduğu, kurum çapındaki bilgi gereksinimlerinin kurumsal analiz ve kritik başarı faktörleriyle belirlendiği görüldü. Otomasyondan paradigma kaymasına uzanan değişim yelpazesinde risk ve getirinin birlikte arttığı, iş akışı yönetiminin ve etkili yeniden tasarım adımlarının önemi konut kredisi örneğiyle gösterildi. Son olarak süreç iyileştirme yaklaşımları olarak BPM, TQM ve Six Sigma ile bilgi sistemlerinin toplam kalite yönetimine katkıları ele alındı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
