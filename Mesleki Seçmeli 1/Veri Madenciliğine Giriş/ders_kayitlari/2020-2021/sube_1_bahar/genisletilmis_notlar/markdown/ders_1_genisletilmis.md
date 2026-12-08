# Ders 1 Genişletilmiş Notu: Veri Madenciliğine Giriş ve Veri Madenciliği Stratejileri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin konu akışı
- 2. Neden veri madenciliği?
- 3. Veri madenciliğinin tanımı ve farklı adları
- 4. Uygulama alanları
- 5. Veri madenciliği stratejileri
- 6. Eğiticili öğrenme ve karar ağacı örneği
- 7. Eğiticisiz kümeleme
- 8. Sınıflama, kestirim ve öngörü
- 9. Market sepeti analizi ve ilginç ilişki
- 10. Üretim kuralları: kural doğruluğu ve kural kapsamı
- 11. Bilgi keşfi süreci
- 12. Roller ve ilişkili disiplinler
- Örnek Sorular

## 1. Dersin konu akışı

Ders, dönem boyunca işlenecek konuların sırasıyla başlar. İlk konu veri madenciliğine giriştir: tanım, uygulama alanları ve veri madenciliği stratejileri. Hoca bu stratejilerin, sonraki bütün konuların yerleştirileceği temel kavramlar olduğunu söyler.

Ardından veri hazırlama teknikleri gelir. Sınıflama ya da kümeleme algoritmalarını uygulamadan önce veri analiz edilmeli ve düzenlenmelidir. Bu aşamada veri içindeki gürültü (noise) diye adlandırılan değerler, aykırı ya da uç değerler (outlier) bulunup temizlenir, eksik veriler (missing value) tamamlanır. Sayısal veriler de veri normalizasyonu (data normalization) ile belli bir aralığa çekilir.

Ön işlemden sonra veri indirgeme (data reduction) konusu gelir. Veri indirgeme çoğunlukla öznitelik sayısını azaltmak demektir ve iki yolla yapılır: öznitelik seçme (feature selection) ve öznitelik dönüştürme (feature transformation).

Sınıflama yöntemlerinde önce karar ağaçlarıyla sınıflandırmanın nasıl çalıştığı ve matematiği kağıt üzerinde, sonra uygulaması görülecektir. İkinci sınıflayıcı Naive Bayes'tir. Naive Bayes istatistiksel bir yöntemdir: Bayes teoremine dayanır ve her bir sınıfın olma olasılığını hesaplar. Temel sınıflayıcılardan (base classifier) biridir. Sonra sınıflayıcıların başarısının ve performansının hangi metriklerle ölçüleceği konuşulacaktır.

Kümeleme (clustering) tarafında iki yöntem işlenecektir: K-means ve hiyerarşik kümeleme. Son olarak market sepeti analizinde kullanılan birliktelik kuralları (association rules) ve öneri sistemleri (recommendation systems) gelir. Bu iki konu e-ticaret sitelerinde satış stratejisi için kullanılan, çok popüler tekniklerdir.

Hoca kaynak olarak dört kitap gösterir (ekrandan, 00:25:00): ana kaynak olarak Mehmed Kantardzic'in *Data Mining: Concepts, Models, Methods and Algorithms* kitabı, ikinci olarak J. Han ve M. Kamber'in *Data Mining* kitabı, daha basit bir kaynak olarak Roiger ve Geatz'in *Data Mining: A Tutorial-Based Primer* kitabı ve son olarak Tan, Steinbach ve Kumar'ın *Introduction to Data Mining* kitabı. Hoca ilk kitabın eski olmasına rağmen konuyu örnekleriyle çok iyi anlattığını, Han kitabının daha çok iş dünyası bakış açısıyla yazıldığını, Tan ve Steinbach kitabını da tavsiye ettiğini söyler.

## 2. Neden veri madenciliği?

İnternetin yaygınlaşmasıyla pek çok alanda çok büyük miktarda veri toplanmaktadır: ziyaret edilen web sitelerinin kayıtları, devlet uygulamaları, coğrafi bilgi sistemleri, meteoroloji ölçümleri ve bunlar gibi binlerce uygulama. Bu verinin miktarı her geçen gün artar; terabaytlardan petabaytlara varan bir büyüklükten söz edilir (ekrandan, 00:30:00).

Slayttaki "bol verinin başlıca kaynakları" üç gruptur:

- İş dünyası: Web, e-ticaret, bankacılık işlemleri (transactions), borsadaki alım-satımlar ve hisse senedi fiyat değişimleri.
- Bilim: uzaktan algılama (remote sensing), biyoinformatik, bilimsel simülasyon.
- Toplum ve herkes: haber sitelerinde okunan haberler, sosyal medyada paylaşılan fotoğraflar ve bunlara atılan beğeniler.

Bu veri depolanır, ama kullanılmıyorsa hiçbir anlamı yoktur. Amaç, verinin içinden faydalı bilgiyi çıkarmaktır; buna bilgi keşfi (knowledge discovery) denir ve veri madenciliği sayesinde yapılır. Slayttaki cümle durumu özetler: "We are drowning in data, but starving for knowledge!" Yani büyük bir veri yığınının içinde boğuluyoruz ama bu yığından bilgi çıkarma konusunda açlık çekiyoruz. Veriden işe yarar bilgi üretilebilirse hem kurum daha fazla kâr edebilir hem de veri boş yere saklanmamış olur.

Veri madenciliği, veritabanı sistemlerindeki gelişmelerle ilişkilidir. 1980'lerde veritabanı yönetim sistemlerinin kullanılmaya başlanmasıyla veri anlamlı ve yapısal bir biçimde saklanabilir hale gelmiştir. Bu yapısal saklama, veri madenciliği için faydalı bir zemin oluşturur.

## 3. Veri madenciliğinin tanımı ve farklı adları

Slayttaki tanım şöyledir: veri madenciliği, büyük miktarda veriden ilginç örüntülerin ya da bilginin çıkarılmasıdır (extraction of interesting patterns or knowledge from huge amount of data). Burada "ilginç" sözcüğü önemlidir: herkesin aklına gelebilecek sıradan bir bilgi değil, verinin içinde gizlenmiş bir bilgi kastedilir. "Madencilik" benzetmesi de buradan gelir; değerli bilgi, büyük bir yığının içinden çıkarılır.

Literatürde veri madenciliği farklı adlarla da anılır:

- Knowledge Discovery in Databases (KDD): veritabanında tutulan veriden bilginin çıkarılması.
- Data Archaeology (veri arkeolojisi): hocanın en çok ilgisini çeken ad; daha eskiden kullanılmıştır.
- Information Harvesting (bilgi hasadı): "mining" yerine "harvesting" sözcüğü kullanılmıştır.
- Business Intelligence (iş zekası): işletmecilerin kullandığı ad.

İşletmeciler genellikle algoritmaların içine girmeden hazır araçları kendi verilerine uygular. Hoca burada bir ayrım yapar: arkada çalışan matematiği ve algoritmayı bilen kişi, hangi yöntemin nerede işe yarayacağını önceden kestirebilir ve bu onu bir adım öne taşır.

> **Hocanın vurgusu:** Algoritmaları ve arkadaki matematiği bilmek, özellikle bir bilgisayar mühendisi için önemlidir.

## 4. Uygulama alanları

Slayttaki potansiyel uygulama alanları "veri analizi ve karar desteği" başlığı altında üç grupta toplanır (ekrandan, 00:40:00).

### 4.1 Pazar analizi ve yönetimi

Sektörde en çok ihtiyaç duyulan alandır. Slaytta hedef pazarlama, müşteri ilişkileri yönetimi (CRM), market sepeti analizi, çapraz satış ve pazar segmentasyonu sayılır. Hoca özellikle müşteri segmentasyonunu açıklar: mevcut müşterilerin demografik bilgileri ve satın alma davranışları kullanılarak müşteriler gruplanabilir. Bu bilgi müşteri ilişkileri açısından çok faydalıdır.

### 4.2 Risk analizi ve yönetimi

Slaytta tahmin (forecasting), müşteriyi elde tutma, sigorta poliçelendirmesinin iyileştirilmesi, kalite kontrol ve rekabet analizi sayılır. Hoca örnek olarak sigorta sektöründe müşterinin riskinin hesaplanmasını ve tahmin edilmesini verir.

### 4.3 Sahtecilik tespiti ve olağan dışı örüntüler

Sahtecilik tespiti (fraud detection), kredi kartı kullanımında ya da sağlık alanında sahte işlemlerin bulunmasıdır ve daha çok aykırı değer analizine dayanır. Her müşterinin belli bir davranış ve satın alma karakteristiği vardır; bunun dışında kalan bir davranış sahte işlem işareti olabilir.

Hoca kredi kartından örnek verir. Bir müşteri ayda ortalama birkaç bin liralık harcamayı aya yayar: bir gün birkaç yüz lira, öbür gün birkaç yüz lira. Bu müşteri o tutarın tamamını bir seferde harcamaz. Kart limiti kadarlık bir harcamanın bir günde yapılması şüphelidir; bu yüzden bir günde ne kadarlık ürün alındığı önemli bir ölçüttür. Alışverişin nerede yapıldığına da bakılır: müşteri hep yaşadığı şehirde alışveriş yapıyorsa şehir dışında ya da yurt dışında yapılan bir harcamanın gerçekten aynı müşteriye ait olup olmadığı kontrol edilmelidir. Bankalarda bu tür kural tabanlı (rule based) sistemler vardır.

Bunun ötesinde, bütün sahte işlemler mercek altına alınıp incelenir ve sahte işlem yapanların belli davranışlar sergilediği görülür. Hocanın aktardığı araştırmaya göre kopyalanan kart önce bir akaryakıt istasyonunda denenir; bu, kartın kullanılıp kullanılamadığının kontrolüdür. Hemen arkasından büyük tutarlı bir alışveriş yapılır (örneğin mücevher ya da elektronik eşya). Sahte işlem verisinden üretilen karar ağacı şu kuralı verir: büyük tutarlı bir alışverişten hemen önceki alışveriş akaryakıt istasyonundaysa işlem şüphelidir ve incelemeye alınır. Hoca, bu kuralın kimse tarafından elle yazılmadığını, veriden üretildiğini vurgular.

Slayttaki ayrıntılarda sahtecilik tespitinin kredi kartıyla sınırlı olmadığı görülür: oto sigortası ve kara para aklama (money laundering) için para transferlerinin takibi de veri madenciliği algoritmalarıyla yapılır.

### 4.4 Diğer uygulamalar

Metin madenciliği (haber grupları, e-posta, belgeler) ve Web madenciliği, akan veri madenciliği (stream data mining), biyoinformatik ve biyolojik veri analizi. Hoca, doğal dil işlemede (Natural Language Processing) de veri madenciliği algoritmalarının yaygın kullanıldığını ekler.

## 5. Veri madenciliği stratejileri

> **Hocanın vurgusu:** Bu stratejiler not alınmalıdır. Dönem boyunca defalarca karşınıza gelecek; her anlatılan konunun bir kavram ağacında hangi başlık altında olduğunu gösterecek.

Veri madenciliği stratejileri üçe ayrılır:

- Eğiticili öğrenme (supervised learning). Kendi içinde üçe ayrılır:
  - Sınıflama (classification): derste en çok üzerinde durulacak konu, yaklaşık üç hafta.
  - Kestirim (estimation): daha çok regresyon yöntemleri kullanılır, derste fazla işlenmeyecek.
  - Öngörü (prediction).
- Eğiticisiz kümeleme (unsupervised clustering).
- Market sepeti analizi (market basket analysis).

## 6. Eğiticili öğrenme ve karar ağacı örneği

### 6.1 Tanım

Slaytta eğiticili öğrenme iki maddeyle tanımlanır ve hoca her sözcüğün önemli olduğunu söyler (ekrandan, 00:45:00):

1. Build a learner model using data instances of known origin: kökeni bilinen veri örnekleriyle öğrenen bir model kur.
2. Use the model to determine the outcome of new instances of unknown origin: modeli, kökeni bilinmeyen yeni örneklerin sonucunu belirlemek için kullan.

"Kökeni bilinen" (known origin), her örneğin hangi sınıfa ait olduğunun bir alan uzmanı (domain expert) tarafından etiketlenmiş olması demektir. Birinci adımda bu etiketli veriyle, veriden öğrenebilen bir model kurulur. İkinci adımda sınıf etiketi bilinmeyen örneklerin (sample) hangi sınıfa ait olduğuna bu modelle karar verilir.

### 6.2 Hastalık teşhisi örneği

Hoca soyut tanımı bir örnekle somutlaştırır. Veri setindeki her satır bir örnektir (sample). Elde 10 hastaya ait bir eğitim verisi vardır (training data for disease diagnosis). Hastalar kulak burun boğaz bölümüne gitmiş, doktor her birine beş soru sormuştur:

- Sore throat: boğazda yanma var mı?
- Fever: ateş var mı?
- Swollen glands: boğazdaki bezlerde şişme var mı?
- Congestion: burun tıkanıklığı var mı?
- Headache: baş ağrısı var mı?

Alan uzmanı, yani kulak burun boğaz hekimi, bu cevaplara bakarak her hastaya üç teşhisten birini koymuştur: strep throat (boğaz enfeksiyonu), allergy (alerji) ya da cold (soğuk algınlığı). Teşhis sütunu sınıf etiketidir (class label). Bu veri seti eğitim verisidir (training data set). Yöntemin "eğiticili" olmasının sebebi, elde bu şekilde etiketli bir verinin olmasıdır.

<!-- BELİRSİZ: Eğitim tablosundaki 10 hastanın cevapları ve teşhisleri karelerde görünmüyor; yalnız sütun adları ve sınıflar altyazıdan alındı. -->

### 6.3 Karar ağacı modeli

Bu 10 örnekten bir karar ağacı (decision tree) algoritmasıyla bir model kurulur. Modelin nasıl kurulduğu sonraki haftalarda görülecektir; burada amaç bir modelin neye benzediğini ve nasıl kullanıldığını göstermektir. Ekrandaki ağaç şöyledir (ekrandan, 00:50:00):

```text
Swollen Glands?
  Yes -> Diagnosis = Strep Throat
  No  -> Fever?
           Yes -> Diagnosis = Cold
           No  -> Diagnosis = Allergy
```

Slayttaki tanıma göre karar ağacı, ara (terminal olmayan) düğümlerin bir ya da daha fazla öznitelik üzerindeki testleri, yaprak düğümlerin ise kararları gösterdiği bir ağaç yapısıdır.

Algoritma, teşhiste en etkili sorunun boğaz bezlerindeki şişme olduğunu söyler. Cevap evetse teşhis boğaz enfeksiyonudur. Hayırsa ikinci olarak ateşe bakılır: ateş varsa soğuk algınlığı, yoksa alerji. Beş soru sorulmuş olmasına rağmen, eldeki 10 örneğe göre yalnız ikisinin sonuca etkisi vardır.

Her sütundaki soru bir özniteliktir (feature). Karar ağacı, sınıf etiketli veri üzerinden en ayırt edici, en seçici özniteliği bulur.

### 6.4 Modelin test edilmesi

Model, kurulduğu 10 örnekle test edilirse hepsinde doğru çalıştığı görülür. Asıl amaç ise modeli daha önce hiç görmediği örneklerle denemektir. 11, 12 ve 13 numaralı hastaların sorulara verdiği cevaplar bilinir ama teşhisleri bilinmez:

- 11 numaralı hasta: boğaz bezleri şiş (yes). Teşhis: boğaz enfeksiyonu.
- 12 numaralı hasta: boğaz bezleri şiş değil (no), ateş var (yes). Teşhis: soğuk algınlığı.
- 13 numaralı hasta: boğaz bezleri şiş değil (no), ateş yok (no). Teşhis: alerji.

> **Ders sonrası not:** Hoca modeli tekrar özetlerken bir yerde "bezler şişmişse soğuk algınlığı" dedi; ağaçta ve hemen ardından çözdüğü örnekte doğrusu, bezler şişse teşhisin boğaz enfeksiyonu olmasıdır.

Hoca örnekteki 10 hastanın yalnız gösterim için seçildiğini, gerçek bir model için ideal örnek sayısının çok daha fazla olması gerektiğini belirtir. Özetle eğiticili öğrenme için önce bir alan uzmanının etiketlediği eğitim verisi gerekir; bu veriden en ayırt edici öznitelikler bulunarak model kurulur ve model test verisiyle sınanır.

## 7. Eğiticisiz kümeleme

### 7.1 Tanım ve etiketli veri sorunu

Kümelemede de bir model kurulur, ama kullanılan veride önceden tanımlı sınıflar (predefined classes) yoktur. Eğiticili ve eğiticisiz öğrenmenin farkı budur: eğiticisizde bir alan uzmanı veriyi etiketlemekle uğraşmaz. Örneğin hastaların sorulara verdiği cevaplar elde vardır ama teşhis sütunu yoktur.

Bir alan uzmanına veriyi etiketletmek çok maliyetlidir. Hoca tıbbi görüntülerden örnek verir: MR ve tomografi görüntüleri üzerinde eğiticili öğrenme yapabilmek için hastalıklı bölgelerin bir radyoloji uzmanı tarafından işaretlenmiş olması gerekir. Uzman her MR kesitinde birden fazla bölgeyi tek tek elle işaretler; bu bir kesit için yaklaşık birkaç dakika sürer. Yüksek kaliteli bir MR cihazında bir sekans yaklaşık 140 kesitten oluştuğu için tek bir hastanın işaretlenmesi bile çok uzun sürer. Bu yüzden etiketli veri bulmak her zaman mümkün değildir. Etiketsiz veriyle kümeleme işlemleri yapılabilir.

### 7.2 Yatırımcı veri seti örneği

Slayttaki "Acme Investors" tablosunda yatırım hesabı açan müşterilere ait şu sütunlar vardır (ekrandan, 01:15:00):

| Customer ID | Account Type | Margin Account | Transaction Method | Trades/Month | Sex | Age | Favorite Recreation | Annual Income |
|---|---|---|---|---|---|---|---|---|
| 1005 | Joint | No | Online | 12.5 | F | 30-39 | Tennis | 40-59K |
| 1013 | Custodial | No | Broker | 0.5 | F | 50-59 | Skiing | 80-99K |
| 1245 | Joint | No | Online | 3.6 | M | 20-29 | Golf | 20-39K |
| 2110 | Individual | Yes | Broker | 22.3 | M | 30-39 | Fishing | 40-59K |
| 1001 | Individual | Yes | Online | 5.0 | M | 40-49 | Golf | 60-79K |

İşlem yöntemi (transaction method), müşterinin alım-satımı internet üzerinden kendisinin mi (online) yoksa telefonla bir aracı kurum uzmanı üzerinden mi (broker) yaptığını gösterir. Diğer sütunlar hesap türü, marjin hesabı olup olmadığı, aylık işlem sayısı, cinsiyet, yaş, ilgi alanı ve yıllık gelir aralığıdır.

Bu veriyle müşteri segmentasyonu (customer segmentation) yapılabilir: veri örneğin üç kümeye ayrılır ve her kümede kendi içinde benzer özelliklere sahip müşteriler toplanır. Sonra bu kümelere "gold", "platinum" gibi etiketler verilebilir.

### 7.3 Aynı veri setinin eğiticili kullanımı

Aynı yatırımcı veri seti eğiticili öğrenme için de kullanılabilir. Bunun için bir öznitelik çıktı değişkeni (output variable), geri kalan bütün öznitelikler girdi değişkeni (input variable) olarak seçilir. Örneğin işlem yöntemi çıktı seçilirse; hesap türü, cinsiyet, yaş, yıllık gelir gibi girdilere bakılarak hangi tür müşterilerin online, hangilerinin broker ile işlem yaptığı tahmin edilmeye çalışılır. Böylece online yatırımcıların genel profili bulunabilir. Bu durumda alan uzmanına gerek yoktur; mevcut verideki bir öznitelik çıktı kabul edilir.

## 8. Sınıflama, kestirim ve öngörü

Eğiticili öğrenmenin üç alt başlığı arasındaki farklar ayrı ayrı slaytlarla verilir.

### 8.1 Sınıflama

Slaytta sınıflama için dört madde vardır (ekrandan, 01:20:00):

- Learning is supervised: öğrenme eğiticilidir, yani önce etiketli bir eğitim verisi gerekir.
- The dependent variable is categorical: bağımlı değişken kategoriktir. Bağımlı değişken, tahmin edilmeye çalışılan çıktı değişkenidir, yani sınıftır. Hastalık teşhisi örneğinde çıktı teşhisti ve üç kategorik değeri vardı (boğaz enfeksiyonu, soğuk algınlığı, alerji); bu yüzden o örnek bir sınıflamadır.
- Well-defined classes: sınıflar iyi tanımlı olmalıdır. Eğitim verisinde üç sınıf varsa test verisinde dördüncü bir sınıf çıkamaz. Bütün sınıflar baştan bilinmeli ve her sınıf için model kurmaya yetecek sayıda örnek bulunmalıdır.
- Current rather than future behavior: tahmin geleceğe değil, mevcut duruma yöneliktir. Hastanın mevcut şikayetlerine bakılarak mevcut durumuyla ilgili teşhis konur.

### 8.2 Kestirim

Kestirimde fark, bağımlı değişkenin sayısal olmasıdır. Tahmin edilen çıktı sayısal ise yöntem kestirim başlığına girer ve regresyon yöntemleri kullanılır. Kestirim de sınıflama gibi geleceği değil, mevcut durumu tahmin eder.

### 8.3 Öngörü

Öngörü de eğiticili öğrenmedir, ama slayttaki ifadeyle vurgu mevcut sonuçlar yerine geleceği tahmin etmektedir; çıktı özniteliği kategorik de sayısal da olabilir (ekrandan, 01:25:00).

Hoca hava durumunu örnek verir. Meteoroloji birkaç gün sonrasının havasını bile söyleyebilir; bu bir öngörüdür. Bugün cumaysa ve pazar günü öğlen en yüksek sıcaklığın kaç derece olacağı soruluyorsa çıktı sayısaldır ve geleceğe yönelik bir tahmin yapılır. Pazar günü havanın bulutlu mu, yağmurlu mu, güneşli mi olacağı soruluyorsa çıktı kategoriktir; bu da geleceğe yönelik olduğu için yine öngörüdür.

Öğrencilerin verdiği öngörü örnekleri: borsa ve hisse senedi fiyatları, Borsa İstanbul BIST 100 endeksi, seçim sonuçları, maç sonuçları ve günlük vaka sayısı. Hoca vaka sayısı örneğinde birçok parametre olduğunu, örneğin kısıtlamaların gevşetilmesinin etkisinin öncesi ve sonrası karşılaştırılarak görülebileceğini ekler.

## 9. Market sepeti analizi ve ilginç ilişki

### 9.1 Tanım

Üçüncü strateji market sepeti analizidir. Slayttaki iki madde şöyledir (ekrandan, 01:30:00): perakende ürünler arasında ilginç ilişkiler bul (find interesting relationships among retail products) ve birliktelik kuralı algoritmalarını kullan (uses association rule algorithms). Müşterilerin satın aldığı ürünler arasında ilişki kurularak birlikte sık satın alınan ürünler bulunur; hangi ürünün hangi ürünle birlikte satıldığı birliktelik kurallarıyla ortaya çıkarılır.

Bilinen örnek bebek bezi ve biradır. Bira ile çerez ya da simit ile içecek gibi birlikte satılan ürün ikilileri herkesin aklına gelir. Ama ABD'de cuma akşamı iş çıkışı markete giden evli, orta yaşlı erkeklerin birlikte en sık aldığı ikili ürünün bebek bezi ve bira olduğu bulunmuştur. Bu, kimsenin aklına gelmeyecek, ilginç bir ilişkidir.

### 9.2 Bir market zinciri verisiyle yapılan çalışma

Hoca, bir market zincirinin bir mağazasından alınan sepet verisiyle yapılmış bir analizi örnek olarak anlatır. Analiz için müşterilerin kim olduğu değil, yalnız sepetler ve sepetlerdeki ürünler gerekir. Bu örnekten iki ders çıkar.

Birincisi, veri bulmak ve veriyi kullanılabilir hale getirmek zordur. Kurumlar özellikle satış verisini, belki rakiplerinin eline geçer kaygısıyla, çok gizli tutar; bu örnekte izinlerin tamamlanması aylar sürmüştür. Gelen veride ürün kodlarında hiyerarşik bir yapı da yoktur. Örneğin "çay" için bir kod varsa, bunun altında çay çeşitleri (toz çay, demlik poşet, bardak poşet), onların altında marka ve paket kırılımları olmalıdır. Bu hiyerarşi bulunmadığı için önce adında "çay" geçen bütün ürünler bulunup elle gruplanmak zorunda kalınmıştır. Ham veriyle uğraşmak çok zordur; veri önce anlamlı hale getirilmelidir.

İkincisi, ilginç ilişki kavramıdır. Hoca öğrencilere en sık birlikte satılan ikili ürünü tahmin etmelerini sorar (bkz. Örnek Sorular). Analizde birinci sırada peynir ve ekmek, ikinci sırada zeytin ve ekmek çıkmıştır; yani temel ihtiyaç ürünleri. Bu sonuç sıradandır; satış ekibine sorulsa da en çok satılan ürünleri sayabilirler. İlginç ilişkileri görmek için ekmek, su, peynir, zeytin gibi temel ürünlerin listeden çıkarılması, ondan sonra ikili ve üçlü ürün gruplarına bakılması gerekir.

> **Hocanın vurgusu:** Market sepeti analizinde amaç sıradan değil ilginç ilişkileri (interesting relationship) bulmaktır; bunun için temel ürünler dışarıda bırakılmalıdır.

## 10. Üretim kuralları: kural doğruluğu ve kural kapsamı

### 10.1 Kredi kartı promosyonu veri seti

Bu veri setinde kredi kartı kullanıcılarına üç promosyon sunulmuştur: dergi (magazine), saat (watch) ve hayat sigortası (life insurance). Ayrıca kullanıcının yıllık gelir aralığı, kredi kartı sigortası yaptırıp yaptırmadığı (kart bilgilerinin çalınması gibi olaylara karşı koruma), cinsiyeti ve yaşı bilinmektedir. Amaç hayat sigortası promosyonuna kimlerin evet diyeceğini bulmaktır; bu yüzden hayat sigortası promosyonu çıktı değişkeni, diğerleri girdi değişkenidir. Hoca istenirse başka bir sütunun, örneğin kredi kartı sigortasının da çıktı seçilebileceğini belirtir. Tablo şöyledir (ekrandan, 01:35:00):

| No | Income Range | Magazine Promotion | Watch Promotion | Life Insurance Promotion | Credit Card Insurance | Sex | Age |
|---|---|---|---|---|---|---|---|
| 1 | 40-50K | Yes | No | No | No | Male | 45 |
| 2 | 30-40K | Yes | Yes | Yes | No | Female | 40 |
| 3 | 40-50K | No | No | No | Yes | Male | 42 |
| 4 | 30-40K | Yes | Yes | Yes | Yes | Male | 43 |
| 5 | 50-60K | Yes | No | Yes | No | Female | 38 |
| 6 | 20-30K | No | No | No | No | Female | 55 |
| 7 | 30-40K | Yes | No | Yes | Yes | Male | 35 |
| 8 | 20-30K | No | Yes | No | No | Male | 27 |
| 9 | 30-40K | Yes | No | No | No | Male | 43 |
| 10 | 30-40K | Yes | Yes | Yes | No | Female | 41 |
| 11 | 40-50K | No | Yes | Yes | No | Female | 43 |
| 12 | 20-30K | No | Yes | Yes | No | Male | 29 |
| 13 | 50-60K | Yes | Yes | Yes | No | Female | 39 |
| 14 | 40-50K | No | Yes | No | No | Male | 55 |
| 15 | 20-30K | No | No | Yes | Yes | Female | 19 |

(Satır numaraları anlatım kolaylığı için eklendi; slaytta yoktur.)

Kurallar EĞER-İSE (IF-THEN) biçimindedir ve karar ağacıyla üretilir. Bir kural, ağacın kökünden bir yaprağına giden yoldaki bütün test düğümlerinin birleşimidir ve yapraktaki kararı verir.

### 10.2 Kural 1: hayat sigortasına evet diyenler

Kural (ekrandan, 01:45:00):

$$\text{IF } Sex = Female \;\&\; 19 \le Age \le 43 \text{ THEN } Life\ Insurance\ Promotion = Yes$$

Kuralın iki ölçütü vardır: kural doğruluğu (rule accuracy) ve kural kapsamı (rule coverage). Hesap eğitim verisi üzerinde yapılır.

- Hayat sigortası promosyonuna evet diyenler: 2, 4, 5, 7, 10, 11, 12, 13, 15 numaralı satırlar, toplam 9 kişi. Hayır diyenler 6 kişi.
- Kadın kart kullanıcıları: 2, 5, 6, 10, 11, 13, 15 numaralı satırlar, toplam 7 kişi.
- Bunlardan yaşı 19 ile 43 arasında olanlar (sınırlar dahil): 40, 38, 41, 43, 39 ve 19 yaşındakiler, toplam 6 kişi. 55 yaşındaki kadın kuralın koşulunu sağlamaz. 43 ve 19 sınır değerleri dahildir.
- Bu 6 kişinin 6'sı da hayat sigortasına evet demiştir.

Kural doğruluğu, koşulu sağlayanların içinde kuralın söylediği sınıfta olanların oranıdır:

$$\text{Rule accuracy} = \frac{6}{6} = \%100$$

Kural kapsamı, hedef sınıftaki örneklerin ne kadarının kuralla tarif edildiğidir. Evet diyen 9 kişiden yalnız 6'sı bu kuralla bulunabilmiştir:

$$\text{Rule coverage} = \frac{6}{9} = \frac{2}{3} \approx \%66{,}67$$

Slayttaki tanımlara göre kural doğruluğu sınıflar arası bir ölçüdür (between-class measure): kuralı sağlayan örnekler içinde hem evet hem hayır sınıfından örnekler çıkabilir ve kural bu iki sınıf arasında karşılaştırma yapar. Kural kapsamı ise sınıf içi bir ölçüdür (within-class measure): yalnız evet sınıfının içine bakılır ve bu sınıftaki 9 örneğin kaçının tarif edildiği sayılır.

**Soru:** Kural zaten tabloya bakılarak yazıldığına göre kural doğruluğu nasıl %100'den az olabilir? **Cevap:** Karar ağacı her zaman eğitim verisini %100 sağlamaz. Örneğin ağaç iki seviyeli kurulur ve sınıflama için iki test düğümü yetmezse, üçüncü bir test düğümü konmadığında kurallar eğitim verisinde bile %100 doğru olmayabilir. Model üretme teknikleri henüz görülmediği için bu konu karar ağaçları işlenince daha iyi anlaşılacaktır.

**Soru:** Daha başarılı bir sonuç için doğruluk ile kapsam dengelenmek zorunda mı? Örneğin üst yaş sınırı 43 yerine 60 seçilseydi doğruluk düşer ama kapsam yükselir miydi; bu durumda nasıl bir yol izlenir? **Cevap:** Kural gelişigüzel yazılmamıştır. Hastalık teşhisi örneğinde karar ağacı önce boğaz bezlerinin, sonra ateşin sorulacağını söylemişti. Benzer şekilde karar ağacı bir dizi test düğümü üretir ve her test düğümünde hangi aralıkların kullanılacağını da kendisi belirler. Yaş gibi sayısal bir öznitelikte kırılma noktalarını karar ağacı bulur. Bu, karar ağacı algoritması görüldüğünde daha net anlaşılacaktır.

### 10.3 Kural 2: hayat sigortasına hayır diyenler

İkinci kural bu kez hayır sınıfını tarif eder:

$$\text{IF } Sex = Male \;\&\; Income\ Range = 40\text{-}50K \text{ THEN } Life\ Insurance\ Promotion = No$$

- Hayat sigortasına hayır diyenler: 1, 3, 6, 8, 9, 14 numaralı satırlar, toplam 6 kişi.
- Erkek kart kullanıcıları: 8 kişi.
- Bunlardan gelir aralığı 40-50K olanlar: 1, 3 ve 14 numaralı satırlar, toplam 3 kişi. 11 numaralı satırın geliri de 40-50K'dır ama bu kullanıcı kadındır, koşulu sağlamaz.
- Bu 3 kişinin 3'ü de hayır demiştir.

$$\text{Rule accuracy} = \frac{3}{3} = \%100, \qquad \text{Rule coverage} = \frac{3}{6} = \%50$$

Kapsam %50'dir, çünkü hayır diyen 6 kişiden yalnız 3'ü bu kuralla tespit edilebilmiştir. Böylece üretim kurallarının hem doğruluğu hem de kapsamı ölçülmüş olur.

## 11. Bilgi keşfi süreci

Veriden bilgi çıkarmak birçok işlem adımından oluşur. Slayttaki süreç sırasıyla şöyledir:

1. Veri birleştirme (data integration): farklı veritabanlarında, belki farklı tarihlerde tutulmuş güncel ve eski veriler birleştirilip bir bütün oluşturulur.
2. Veri temizleme (data cleaning): gürültü, yani aykırı değerler (outlier) bulunup temizlenir. Veride ölçüm yapılmamış boş gözler (missing value) olabilir. Eksik gözlerin miktarına bakılarak, veri çoksa eksik örnekler silinebilir ya da ortalama, medyan gibi değerlerle doldurma (imputation) teknikleri kullanılabilir. Normalizasyon da bu aşamadadır.
3. Veri ambarı (data warehouse): temizlenmiş, birleştirilmiş veri bir veri küpünde toplanır; bu küp zamana bağlı bir boyutu da gösteriyor olabilir.
4. Seçme (selection): veri indirgemenin gerekli bir adımıdır. Gereksiz öznitelikler atılır, anlamlı ve ayırt edici öznitelikler seçilir. Sonuçta bir öncekinden daha küçük, göreve uygun veri (task-relevant data) oluşur.
5. Veri madenciliği: elde etiketli veri varsa eğiticili öğrenme, etiketsiz veri varsa eğiticisiz kümeleme yöntemleri uygulanır.
6. Değerlendirme: elde edilen bilginin yeterli olup olmadığı ve daha iyi bir model kurulup kurulamayacağı tartışılır.

Slayttaki şemada aşağıya doğru bir geri dönüş oku vardır. Sonuç yeterli başarıya ulaşmadıysa sürecin herhangi bir aşamasına geri dönülür: en baştan, veri birleştirme ve temizlemeden başlanabilir; seçme aşamasında kullanılan yöntem değiştirilebilir; farklı veri madenciliği algoritmaları denenip performansları karşılaştırılabilir. Birden fazla model kurularak en iyi sonucu veren çözüm aranır.

> **Hocanın vurgusu:** Slayta göre veri temizleme ve ön işleme tüm emeğin yaklaşık %60'ını alabilir (data cleaning and preprocessing may take 60% of the effort). Veri madenciliğinin en keyifli kısmı sınıflama yöntemlerini denemek gibi görünse de en sancılı ve en çok zaman alan dönem veriyi hazırlama dönemidir.

## 12. Roller ve ilişkili disiplinler

### 12.1 Sürecin sorumluları

Slayttaki piramidin içinde kullanılan çözümler, sağ tarafında da her aşamanın kimin görevi olduğu yazılıdır:

- Veritabanı yöneticisi (DBA): veriyi veritabanı yönetim sisteminde tutar ve veriden sorumludur. Öznitelik çıkarma (feature extraction) için talep edilen veriyi sağlar.
- Veri analisti (data analyst): veriyi tanıma ve analiz etme aşaması olan veri keşfinde (data exploration) ve veri madenciliği algoritmalarının veriye uygulanmasında görev alır.
- İş analisti (business analyst): elde edilen sonucun anlamlı ve kurum için yeterli olup olmadığına karar verir.
- Son kullanıcı (end user): nihai sonuç ona sunulur.

### 12.2 İlişkili disiplinler

Veri madenciliği birden fazla disiplinle ilişkilidir:

- Veritabanı teknolojileri: verinin kaynağıdır.
- İstatistik: hocaya göre bir veri madencisinin iyi istatistik bilmesi gerekir.
- Örüntü tanıma (pattern recognition) ve makine öğrenmesi algoritmaları.
- Algoritma bilgisi: bu algoritmaları kodlayabilmek için gereklidir.
- Görselleştirme (visualization): sonuçları göstermek için kullanılır. Kümelemede ya da sınıflamada veriyi görselleştirme teknikleri ve veri analizinde kutu grafiği (boxplot) gibi araçlar bu gruptadır.

Sonraki derste veri ön işleme konusuna girilecektir: veri analizi, normalizasyon işlemleri, eksik değerlerin giderilmesi ve haftanın en önemli konularından biri olan aykırı değer analizi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:53:00): Karar ağacı modeline göre aşağıdaki test hastalarının teşhisi nedir? 11 numaralı hastada boğaz bezleri şiş; 12 numaralı hastada bezler şiş değil, ateş var; 13 numaralı hastada bezler şiş değil, ateş yok.

> **Çözüm:** Önce boğaz bezlerine bakılır. 11: bezler şiş, teşhis boğaz enfeksiyonu (strep throat). 12: bezler şiş değil, ateşe bakılır; ateş var, teşhis soğuk algınlığı (cold). 13: bezler şiş değil, ateş yok, teşhis alerji (allergy).

**Soru 2** (derste sözlü, 01:22:06): Kestirime (estimation) ve öngörüye (prediction) örnek verebilir misiniz?

> **Çözüm:** Hoca öngörü için hava durumunu örnek verdi: pazar günü öğlen sıcaklığın kaç derece olacağı (sayısal çıktı) ya da havanın bulutlu, yağmurlu, güneşli olacağı (kategorik çıktı). Öğrencilerin verdiği öngörü örnekleri: borsa ve hisse senedi, BIST 100 endeksi, seçim tahminleri, maç sonuçları, günlük vaka sayısı. Derste kestirim için ayrıca bir örnek verilmedi.

**Soru 3** (derste sözlü, 01:30:51): Bir market sepeti analizinde birlikte en sık satılan ikili ürün ne çıkmış olabilir?

> **Çözüm:** Öğrenciler sigara-çay, sigara-çakmak, çekirdek-kola, bebek bezi-ıslak mendil, tahin-pekmez gibi tahminler verdi. Analizde birinci sırada peynir-ekmek, ikinci sırada zeytin-ekmek çıktı. Bunlar temel ürünler olduğu için ilginç ilişkiler aranırken listeden çıkarılmaları gerekir.

**Soru 4** (ekrandan, 01:45:00): Kredi kartı promosyonu veri setinde "IF Sex = Female & 19 <= Age <= 43 THEN Life Insurance Promotion = Yes" kuralının doğruluğunu ve kapsamını hesaplayın.

> **Çözüm:** Kuralı sağlayan 6 kişinin 6'sı evet demiştir: doğruluk $6/6 = \%100$. Evet diyen 9 kişiden 6'sı kuralla tarif edilir: kapsam $6/9 \approx \%66{,}67$.

**Soru 5** (derste sözlü, 01:46:17): "IF Sex = Male & Income Range = 40-50K THEN Life Insurance Promotion = No" kuralının doğruluğunu ve kapsamını hesaplayın.

> **Çözüm:** 40-50K gelirli 3 erkeğin 3'ü de hayır demiştir: doğruluk $3/3 = \%100$. Hayır diyen 6 kişiden 3'ü kuralla tarif edilir: kapsam $3/6 = \%50$.

## Dersin Toparlaması

Bu derste veri madenciliğinin neden gerektiği, büyük veriden gizli ve ilginç bilgi çıkarma olarak tanımı, KDD ve iş zekası gibi diğer adları ve pazar analizi, risk yönetimi, sahtecilik tespiti gibi uygulama alanları görüldü. Dönemin iskeletini oluşturan üç strateji tanıtıldı: eğiticili öğrenme (sınıflama, kestirim, öngörü), eğiticisiz kümeleme ve market sepeti analizi. Eğiticili öğrenme hastalık teşhisi karar ağacıyla, kümeleme yatırımcı veri setiyle, market sepeti analizi ise ilginç ilişki kavramıyla örneklendi.

Kredi kartı promosyonu veri setinde karar ağacından gelen üretim kurallarının doğruluğu (sınıflar arası ölçü) ve kapsamı (sınıf içi ölçü) hesaplandı. Son olarak verinin birleştirilmesinden değerlendirmeye uzanan, geri dönüşlü bilgi keşfi süreci ve bu süreçteki roller anlatıldı. Sürecin en çok emek isteyen kısmı olan veri ön işleme, bir sonraki dersin konusudur.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
