# Ders 14 Genişletilmiş Notu: Öneri Sistemleri, İçerik Tabanlı Öneri ve İşbirlikçi Filtreleme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Market sepeti analizinden kişiselleştirilmiş öneriye
- 2. Kıtlıktan bolluğa: raf alanı ve uzun kuyruk
- 3. Öneri türleri
- 4. Biçimsel model ve fayda matrisi
- 5. Temel problemler: puan toplama, ekstrapolasyon, soğuk başlangıç
- 6. İçerik tabanlı öneri sistemleri
- 7. İşbirlikçi filtreleme
- Örnek Sorular
- Dersin Toparlaması

## 1. Market sepeti analizinden kişiselleştirilmiş öneriye

Bu ders, bir önceki derste işlenen birliktelik kuralları ve market sepeti analizinin devamıdır. Market sepeti analizi, çok satılan ürünler üzerinden **bütün müşteriler için ortak** bir örüntü bulmayı hedefliyordu. Bu dersin konusu olan **öneri sistemleri** (recommendation / recommender systems) ise daha çok **kişiselleştirilmiş** öneri sistemleri olarak düşünülebilir: kullanıcının geçmişinden ve önceki deneyimlerinden yararlanarak o kullanıcıya özel bir öneri yapılır.

Dersin akışı üç adımdır: önce sistemlere genel bir bakış, sonra ilk model olarak **içerik tabanlı** (content-based) sistemler, ardından ikinci model olarak **işbirlikçi filtreleme** (collaborative filtering) ve bunların genel değerlendirmesi. Kullanılan slaytlar, Stanford Üniversitesi'ndeki bir dersin slaytlarıdır; ekranda üç ayrı PDF olarak açılır: genel bakış, içerik tabanlı ve işbirlikçi filtreleme (ekrandan, 00:15:00).

Öneri, çevrim içi ya da fiziksel mağazada satılan ürünler için yapılabilir. Bu bir market verisi, Netflix gibi bir sitede izlenen filmler ya da bir radyo kanalında dinlenen müzikler olabilir. Sistem, benzer ürünler için kullanıcıya öneride bulunur; bu da kullanıcının kafasındaki belirsizliği azaltır ve ürüne daha hızlı ulaşmasını sağlar. Slaytta verilen örnekler Amazon.com, Pandora, Netflix, MovieLens gibi film platformları ve Google News gibi haber kanallarıdır.

## 2. Kıtlıktan bolluğa: raf alanı ve uzun kuyruk

### 2.1 Fiziksel mağaza ile web karşılaştırması

"From Scarcity to Abundance" slaytı (ekrandan, 00:15:00) iki noktayı vurgular:

- Raf alanı (shelf space), geleneksel perakendeciler için kıt bir kaynaktır. Aynı durum TV kanalları ve sinemalar için de geçerlidir.
- Web, ürünlerle ilgili bilginin neredeyse sıfır maliyetle (near-zero-cost) yayılmasını sağlar. Bu, kıtlıktan bolluğa geçişi ve "uzun kuyruk" (long tail) olgusunu doğurur.

Fiziksel mağazada sergilenebilecek ürün sayısı mağazanın metrekaresiyle sınırlıdır. Alışveriş merkezlerinde kiralar da yüksektir. Ürünleri bir web sitesi üzerinden tanıtıp satmak çok daha ekonomiktir ve raf sınırını ortadan kaldırır.

### 2.2 Uzun kuyruk grafiği

"The Long Tail" slaytındaki grafikte (ekrandan, 00:20:00) x ekseni **popülerliğe göre sıralanmış ürünler** (items ranked by popularity), y ekseni **haftalık satın alma sayısıdır** (number of purchases / week). Popüler ürünler solda, az popüler olanlar sağdadır. Soldaki ürünlerin satışları çok yüksektir; sağa doğru gittikçe satışlar azalır ve eğri uzun bir kuyruk gibi yatayda uzanır. Slaytta bu ürünlerin kitap, müzik, video ya da haber makalesi olabileceği yazılıdır.

Fiziksel mağaza sahipleri, raf kısıtı yüzünden akla gelebilecek bütün ürünleri mağazaya koyamaz; çok satan ürünleri getirip oradan kazanç sağlamayı düşünür. Grafikte bir dikey çizgi çekilirse:

- Çizginin solundaki ürünler hem perakendede (fiziksel mağazada) hem çevrim içi satılabilir ("Retail and Online").
- Çizginin sağındaki, kuyrukta kalan ürünler yalnız çevrim içi satılabilir ("Items available only online").

Burada ilginç bir değerlendirme yapılır: eğri o kadar uzun kuyrukludur ki kuyruğun altında kalan **toplam alan**, soldaki popüler bölgenin alanı kadar, hatta belki daha fazladır. Bu, çevrim içi satışın ürün zenginliği ve kazanç açısından ne kadar önemli olduğunu gösterir.

### 2.3 Bolluğun sorunu: daha iyi filtrelere ihtiyaç

Bu kadar çok ürün çeşidinin olduğu bir ortamda müşteri neye bakacağını şaşırır; girdiği ürün onun hiç ilgisini çekmeyen bir ürün olabilir. Hocanın benzetmesiyle müşteri koca bir havuzda, bir okyanusta kaybolabilir. Müşteriye önerilerle yardımcı olmak, onun daha çabuk uyum sağlamasını ve aradığını bulmasını sağlar. Slayttaki ifade "More choice necessitates better filters" yani daha çok seçenek daha iyi filtreler gerektirir; bu filtreler **öneri motorlarıdır** (recommendation engines).

### 2.4 Bir örnek: "Touching the Void"

Hoca, dağcılıkla ilgili bir kitabın hikâyesini anlatır. "Touching the Void" yayımlandığı dönemde bir-iki bin kadar satar, sonra unutulur. Yıllar sonra bir çevrim içi kitap sitesinde yine dağcılıkla ilgili yeni bir kitap, "Into Thin Air", piyasaya çıkar. Site, yeni kitabı benzer konudaki eski kitapla ilişkilendirip birlikte önerir ve yıllarca satılmayan "Touching the Void" bir dönem en çok satanlar listesine girer. Ders şu sonuca bağlanır: öneri sistemleri insanları iyi yönlendirirse güzel sonuçlar elde edilir.

> **Ders sonrası not:** Hoca iki kitap arasındaki süreyi "on beş yirmi sene" ve "on beş yıl" diye anar. "Touching the Void" büyük olasılıkla 1988'de, "Into Thin Air" 1997'de yayımlanmıştır; aradaki süre büyük olasılıkla yaklaşık on yıldır.

## 3. Öneri türleri

"Types of Recommendations" başlığında üç tür sayılır:

- **Editoryal ve elle seçilmiş (editorial and hand curated):** Mağaza yetkilileri en çok satan ürünleri bulur, favori listeleri (list of favorites) ya da temel ürün listeleri (list of essential items) oluşturur. Mağaza ya da pazarlama müdürünün kendi deneyimine ve ürünlerin ne kadar sattığına dayanan, eskiden çok kullanılan bir modeldir.
- **Basit toplamalar (simple aggregates):** "En popüler 10 ürün" (top 10), "en çok tercih edilenler", "son yüklenenler" (recent uploads) gibi başlıklar.
- **Kişiye özgü (tailored to individual users):** Amazon, Netflix ve Pandora gibi, üyelik gerektiren ve üyelerin izlediği filmler, dinlediği müzikler, aldığı kitaplar üzerinden üretilen kişiselleştirilmiş öneriler. Hoca bunu "terzi işi" diye nitelendirir. Dersin konusu bu türdür.

## 4. Biçimsel model ve fayda matrisi

### 4.1 Biçimsel model

Bu sistemleri tarif etmek için önce bir biçimsel model kurulur (ekrandan, 00:25:00):

- $C$: müşteriler kümesi (set of customers)
- $S$: ürünler kümesi (set of items)
- Fayda fonksiyonu (utility function): $u: C \times S \rightarrow R$
  - $R$: puanlar kümesi (set of ratings)
  - $R$ tam sıralı (totally ordered) bir kümedir.
  - Örneğin 0-5 yıldız ya da $[0,1]$ aralığında bir gerçel sayı.

Bu fonksiyon bir **puan matrisi** olarak düşünülür: satırları $C$ (müşteriler: $C_1, C_2, C_3, \dots$), sütunları $S$ (ürünler: $S_1, S_2, \dots, S_n$) olan bir matris. $r_{11}$ birinci müşterinin birinci ürüne, $r_{12}$ birinci müşterinin ikinci ürüne verdiği puandır.

### 4.2 Seyreklik

Bu matrisin önemli bir özelliği **seyrek** (sparse) olmasıdır. Her kullanıcı bütün ürünlerle etkileşimde olamaz; yalnız belli sayıda ürüne temas etmiş, onları incelemiştir. Bu yüzden matrisin büyük kısmı boştur.

Puanlar, e-ticaret sitelerinde görüldüğü gibi 5'e kadar yıldızla verilebilir, bazen buçuklu puanlar da olur. Uygulamada bunlar çoğunlukla **0-1 arasına normalize edilerek** kullanılır.

### 4.3 Fayda matrisi örneği

Slayttaki örnekte dört kullanıcı (Alice, Bob, Carol, David) ve sütunlarda filmler vardır. 0-5 arası puanlar 0-1 aralığına ölçeklenmiştir: Alice "Avatar" filmine 5 tam puan vermiştir, bu normalize edilince 1 olur; "Matrix" filmine 1 yıldız vermiştir, bu da 0.2'ye karşılık gelir. Alice yalnız iki filmi izleyip puanlamış, diğer ikisini izlememiştir. <!-- BELİRSİZ: Örnek fayda matrisinin bütün değerleri incelenen karelerde görünmüyor; yalnız altyazıda anılan iki değer aktarıldı. -->

Netflix'te milyonlarca film ve çok büyük sayıda kullanıcı olduğu düşünülürse matris çok büyüktür ve gerçekte matris olarak tutulmaz. Genelde şu biçimde satır satır saklanır: "$C_1$ kullanıcısı $S_1$ ürününe 0.5 vermiş", "$C_1$ kullanıcısı $S_3$ ürününe 0.2 vermiş". Bazı sistemler puanın hangi tarihte verildiğini gösteren bir **zaman damgasını** da tutar. Yine de kavramsal olarak bu veri bir matris gibi hayal edilir.

## 5. Temel problemler: puan toplama, ekstrapolasyon, soğuk başlangıç

### 5.1 Üç temel problem

"Key Problems" slaytı (ekrandan, 00:30:00) üç problem sayar:

1. **Bilinen puanları toplamak** (gathering "known" ratings for matrix): fayda matrisindeki veri nasıl toplanacak?
2. **Bilinmeyen puanları bilinenlerden tahmin etmek** (extrapolate unknown ratings from the known ones): kullanıcının puan vermediği ürünlerin puanları tahmin edilir. Hoca bunun bir interpolasyon değil **ekstrapolasyon** olduğunu vurgular. Slayta göre asıl ilgilenilen, yüksek olan bilinmeyen puanlardır: kullanıcının neyi sevmediği değil, neyi seveceği bilinmek istenir.
3. **Ekstrapolasyon yöntemlerini değerlendirmek** (evaluating extrapolation methods): öneri yöntemlerinin başarısı nasıl ölçülür?

Hoca, kullanım alanlarının çok geniş olduğunu söyler; örneğin kullanıcıların önceki konum bildirimlerine (check-in) bakarak bir sonra gidecekleri yeri tahmin etmekte de bu yöntemler kullanılır.

### 5.2 Puanların toplanması

"Gathering Ratings" slaytında (ekrandan, 00:35:00) iki yol vardır:

- **Açık yöntem (explicit):** Kullanıcıdan incelediği ürüne puan vermesi istenir (ask people to rate items). Ölçeklenmez; kullanıcıların yalnız küçük bir kısmı puan ve yorum bırakır.
- **Örtük yöntem (implicit):** Puanlar kullanıcı davranışından öğrenilir (learn ratings from user actions). Örneğin satın alma yüksek bir puan anlamına gelir. Slaytta "düşük puanlar ne olacak?" sorusu da açık bırakılır.

Hoca açık yöntemin zayıflığını sınıfa bir yoklamayla gösterir: aldıkları ürünlere puan verenlerin el kaldırmasını ister ve yalnız iki-üç kişi el kaldırır. Hocanın yorumu, insanların genelde yalnız kötü deneyim yaşadıklarında puan verdiği, oysa memnun kalınmayan ürünleri bildirmenin diğer alıcılara katkı sağlayacağıdır.

Örtük yöntemde kullanıcının ürünle etkileşimine bakılır:

- Ürünü incelemek için yeni bir sayfada açmışsa bu, ürünle ilgilendiğinin bir işaretidir.
- Sepete eklemesi ek bir beğeni puanı olabilir.
- Satın alma aşamasına kadar gittiyse ürünü beğendiği söylenebilir.
- Sepete ekleyip sonra silmek gibi davranışlar da vardır.

Bu davranışlardan yola çıkarak 0 ile 5 arasında bir puan üretilebilir. Hoca iki uygulama örneği verir:

- Alışveriş merkezine gelen müşteriler Wi-Fi sinyalleri üzerinden belli bir doğrulukla izlenir; hangi mağazada ne kadar kaldıkları ya da hangi mağazanın önünde daha uzun bekledikleri bulunur. Bu süre, kullanıcının o mağazaya olan ilgisini gösteren bir puana dönüştürülür.
- Bir gözlük satış sitesinde ürünler tek tek incelenebilir, hatta gözlük sanal olarak yüze giydirilip denenebilir. Kullanıcı bir gözlüğü yüzünde görmek istiyorsa o ürünü gerçekten beğenmiş demektir; o ürünü alan diğer müşteriler üzerinden bu kişiye yeni ürün önerilebilir.

**Soru:** Alışveriş merkezindeki izleme neden kamerayla değil de Wi-Fi ile yapılmış? **Cevap:** Kamerayla yapılan çalışmalar da vardır, ama bütün alışveriş merkezini gezen müşterilerin hangi mağazada ne kadar kaldığını kameradan çıkarmak çok daha zor bir problemdir. Aynı kişinin bütün kameralarda takip edilmesini, yani **kişiyi yeniden tanıma** (person re-identification) problemini çözmek gerekir. Wi-Fi ayrı bir çözüm olarak sunulur.

**Soru:** Wi-Fi'a bağlanan kişi sayısı az olmaz mı? **Cevap:** Mobil veri kotası bol olan yerlerde insanlar Wi-Fi'a daha az bağlanır; ama birçok ülkede insanlar ücretsiz Wi-Fi bulduğu yerde hemen bağlanmayı tercih eder, bu yüzden yöntem o ortamlarda işe yarar.

### 5.3 Ekstrapolasyon ve soğuk başlangıç

"Extrapolating Utilities" slaytı (ekrandan, 00:40:00): temel sorun $U$ matrisinin seyrek olmasıdır; çoğu kişi çoğu ürüne puan vermemiştir. Amaç, kullanıcının verdiği puanlardan yararlanarak yüksek puan verdiği ürünler üzerinden ona yeni ürünler önermektir.

Bu sistemlerde **soğuk başlangıç** (cold start) problemi vardır:

- **Yeni ürünlerin puanı yoktur** (new items have no ratings): sisteme yeni eklenmiş bir ürün "soğuk ürün"dür.
- **Yeni kullanıcıların geçmişi yoktur** (new users have no history): sisteme yeni katılmış, hiçbir ürünle etkileşimi ve puanı olmayan kullanıcı "soğuk kullanıcı"dır. Bu bilgiler olmadan ona öneri yapılamaz; kullanıcının biraz geçmişinin oluşması, ürünleri yavaş yavaş incelemesi kişiselleştirilmiş öneriyi mümkün kılar.

Öneri sistemlerine üç yaklaşım vardır:

1. İçerik tabanlı (content-based)
2. İşbirlikçi (collaborative)
3. Gizli faktör tabanlı (latent factor based)

Bu derste ilk ikisi işlenir.

## 6. İçerik tabanlı öneri sistemleri

### 6.1 Ana fikir

Slayttaki ana fikir şudur: $x$ müşterisine, **$x$'in daha önce yüksek puan verdiği ürünlere benzeyen** ürünleri önermek (recommend items to customer $x$ similar to previous items rated highly by $x$).

Hoca önce kullanıcının demografik özelliklerinin (cinsiyet, yaş aralığı, medeni durum gibi) de kullanılabileceğini söyler, sonra bunu düzeltir: içerik tabanlı öneride hep kişinin **kendi** verisinden yararlanılır; **diğer kullanıcılarla karşılaştırma kesinlikle yoktur**. Kullanıcının kendi incelediği ürünlere benzeyen başka ürünler önerilir.

Slayttaki örnekler:

- Filmler: izlenen filmlerle aynı aktörlerin, yönetmenlerin ya da türün filmlerini önermek.
- Web siteleri, bloglar, haberler: benzer içerikli makaleleri önermek.
- İnsanlar: çok sayıda ortak arkadaşı olan kişileri önermek.

### 6.2 Eylem planı

"Plan of Action" slaytındaki diyagram (ekrandan, 00:45:00) şu döngüyü gösterir:

```text
Kullanıcı --(beğenir / likes)--> beğendiği ürünler (kırmızı daire, kırmızı üçgen)
   ^                                   |
   |                           (kurar / build)
   |                                   v
   |                     Ürün profilleri: "Red, Circles, Triangles"
   |                                   |
(önerir / recommend)          (eşleştirir / match)
   |                                   v
   +---------- aday ürünler (kırmızı altıgen, yeşil daire, mavi kare, yeşil kare)
```

Kullanıcının beğendiği ürünlerden **ürün profilleri** (item profiles) çıkarılır: bu örnekte kullanıcı kırmızıyı, daireleri ve üçgenleri seviyor. Bu profillerden yola çıkarak aday ürünler içinde bunlara benzerlik gösterenler, yani kırmızı olanlar ya da daire veya üçgen biçimli olanlar kullanıcıya önerilir.

### 6.3 Ürün profilleri

Her ürün için bir profil oluşturulur; profil, özelliklerden oluşan bir vektördür.

- Film: senaryo yazarı, adı, aktörleri, yönetmeni gibi parametreler bilinir; bu parametreler üzerinden benzer filmler bulunur.
- Görüntü ve video: meta veriler ve etiketler (tag) kullanılır.
- İnsanlar: arkadaş listeleri kullanılır.
- Metin: metin madenciliğinde her metin için bir öz nitelik kümesi oluşturulur. Öz nitelikler metinde geçen kelimelerdir, ama bu kelimelerle ilgili bir istatistik çıkarılması gerekir. Örnek olarak **TF-IDF** (term frequency - inverse document frequency) değeri hesaplanabilir ve bunun üzerinden iki haber metni arasındaki benzerlik bulunabilir. Haberler zaten siyaset, spor, magazin gibi başlıklar altında toplanır; bu başlıkların içindeki makaleleri gruplamak ya da benzerlerini bulmak için de bu özellikler kullanılır. Bir başka yöntem, kelimeden vektöre dönüşüm yapan **word2vec** ile öz nitelik çıkarmaktır.

Hoca TF-IDF'in ayrıntısına girmez; yalnız bir terim sıklığının, kelimenin belgede kaç kez geçtiği ve belgede en sık tekrarlanan kelimenin sıklığı üzerinden hesaplandığını söyler ve doğal dil işlemeyle ilgilenenlere bu konuları önerir.

> **Ek bilgi (derste anlatılmadı):** Stanford dersindeki tanımda terim sıklığı büyük olasılıkla $TF_{ij} = f_{ij} / \max_k f_{kj}$ biçimindedir: $i$ teriminin $j$ belgesindeki sayısı, o belgedeki en sık terimin sayısına bölünür. Ters belge sıklığı $IDF_i = \log(N / n_i)$ olup $N$ toplam belge sayısı, $n_i$ $i$ terimini içeren belge sayısıdır. Bir terimin puanı $TF_{ij} \times IDF_i$'dir; hem belgede sık geçen hem de genel olarak nadir olan kelimeler yüksek puan alır.

### 6.4 Kullanıcı profili ve tahmin

Kullanıcı, profilleri bilinen $i_1, \dots, i_n$ ürünlerine puan vermiştir. Kullanıcı profili en basit biçimde **puanlanan ürün profillerinin ortalamasıdır** (average of rated item profiles). Daha iyi bir yol, ağırlıkları **kullanıcının ortalama puanını çıkararak normalize etmektir** (normalize weights using average rating of user). Slayta göre daha gelişmiş toplama yöntemleri de mümkündür (ekrandan, 00:50:00). Son adımda kullanıcının profili ile sistemdeki ürünlerin profilleri arasında bir benzerlik ölçülür.

### 6.5 Örnek 1: Boolean fayda matrisi

Slayttaki ilk örnek (ekrandan, 00:50:00):

- Ürünler filmdir ve tek özellik "Aktör"dür.
- Ürün profili, her aktör için 0 ya da 1 değeri taşıyan bir vektördür.
- $x$ kullanıcısı 5 film izlemiştir: 2 filmde A aktörü, 3 filmde B aktörü oynar.
- Kullanıcı profili, ürün profillerinin ortalamasıdır.

Çözüm adım adım:

- A özelliğinin ağırlığı: 5 filmden 2'sinde A oynadığı için $2/5 = 0.4$.
- B özelliğinin ağırlığı: 5 filmden 3'ünde B oynadığı için $3/5 = 0.6$.
- Listedeki diğer aktörler (C, D, ...) hiç izlenmediği için ağırlıkları 0'dır.

Böylece $C_1$ kullanıcısı için aktörler üzerinden bir puan vektörü üretilmiş olur: A için 0.4, B için 0.6.

### 6.6 Örnek 2: Yıldız puanları

Aynı örnek, bu kez 1-5 yıldız puanlarıyla (ekrandan, 00:55:00):

- A aktörünün filmlerine verilen puanlar: 3 ve 5.
- B aktörünün filmlerine verilen puanlar: 1, 2 ve 4.

Yararlı adım, puanları **kullanıcının ortalama puanını çıkararak normalize etmektir**:

- Kullanıcının ortalaması: toplam $3+5+1+2+4 = 15$ puan, 5 film; $15/5 = 3$.
- A'nın normalize puanları: $3-3 = 0$ ve $5-3 = +2$. Profil ağırlığı $(0+2)/2 = 1$.
- B'nin normalize puanları: $1-3 = -2$, $2-3 = -1$, $4-3 = +1$. Profil ağırlığı $(-2-1+1)/3 = -2/3$.

Bu sistemde 0 nötr, negatif değerler beğenmeme, pozitif değerler beğenme anlamına gelir. Boolean örnekte B'nin ağırlığı A'dan büyüktü, çünkü kullanıcı B'nin daha çok filmini izlemişti; puanlar hesaba katılınca kullanıcının aslında A'yı sevdiği, B'yi ise pek sevmediği ortaya çıkar. Yıldız puanları bu yüzden daha iyi bir göstergedir.

### 6.7 Tahmin yapmak: kosinüs benzerliği

Tahmin için kullanıcı profili $x$ ile ürün profili $i$ arasında bir benzerlik hesaplanır. Her ikisi de aynı özelliklere sahip vektörlerdir ve **kosinüs benzerliği**, bu iki vektör arasındaki $\theta$ açısının kosinüsüdür:

$$\cos\theta = \frac{x \cdot i}{\lVert x \rVert \, \lVert i \rVert}$$

Açının yorumu:

- $\theta = 0^\circ$: iki vektör aynı yönde ve doğrultudadır, $\cos 0^\circ = 1$; en benzer vektörlerdir.
- $\theta = 90^\circ$: vektörler birbirine diktir, $\cos 90^\circ = 0$; benzerlik 0 gibi düşünülür.
- $\theta = 180^\circ$: vektörler tam zıt yönlerdedir, $\cos 180^\circ = -1$; biri sağa giderken öbürü sola gider.

Hoca, kosinüs benzerliğinin daha önce konuşulan Hamming uzaklığı ya da basit eşleşme katsayısı (simple matching coefficient) gibi bir benzerlik ölçüsü olarak kullanılabileceğini hatırlatır.

### 6.8 Artılar ve eksiler

Artılar:

- **Başka kullanıcıların verisine gerek yoktur** (no need for data on other users). Bir kullanıcının verisini başka bir amaçla kullanmak onun izni olmadan yapılamayabilir; yalnız kişinin kendi verisiyle çalışmak bu yüzden bir avantajdır.
- Kullanıcıya kendine özgü zevkine (unique tastes) göre öneri yapılır; hocanın deyişiyle "kendi ağız tadına" uygun, sevdiği şeyler önerilir.

Eksiler ("Cons: Content-based Approach" slaytı, ekrandan, 01:00:00):

- Uygun özellikleri bulmak zordur; örneğin görüntü, film ve müzik için.
- **Aşırı uzmanlaşma (overspecialization):** Sistem kullanıcının içerik profili dışında hiçbir şey önermez (never recommends items outside user's content profile). İnsanların birden çok ilgi alanı olabilir; başka kullanıcıların kalite yargılarından yararlanılamaz.
- Yeni kullanıcılar için soğuk başlangıç problemi.

> **Hocanın vurgusu:** İçerik tabanlı yaklaşımın en önemli eksiği yeniliğe kapalı olmasıdır. Kullanıcıya hep kendi profiline benzeyen şeyler önerilir; farklı bir şey önerilse belki hoşuna gidecek ve yeni bir açılım yapacaktır, ama sistem buna imkân vermez.

Bu eksik, ikinci öneri yaklaşımı olan işbirlikçi filtrelemeye geçişin gerekçesidir.

## 7. İşbirlikçi filtreleme

### 7.1 Ana fikir

İşbirlikçi filtreleme (collaborative filtering) slaytında (ekrandan, 01:15:00) şu adımlar vardır:

- $x$ kullanıcısı ele alınır; onun önceki tercihleri (preferences) bilinir.
- Veri tabanında başka birçok kullanıcı vardır. Bunlar arasında **puanları $x$'in puanlarına benzeyen** bir $N$ kullanıcı kümesi aranır ve bulunur.
- $x$'in puanları, $N$ kümesindeki kullanıcıların puanlarına dayanarak tahmin edilir.

Böylece $x$'in daha önce hiç temas etmediği ama benzer kullanıcıların beğendiği ürünler $x$'e önerilir. Diyagramda $x$ ile $N$ kümesinin tercihleri arasında "benzer" (similar) oku, $N$'den ürünlere "tercih" (prefer) oku, ürünlerden $x$'e "öneri" (recommendation) oku ve veri tabanından $N$'ye "arama" (search) oku vardır.

### 7.2 Örnek: benzer kullanıcılar

"Similar Users" slaytındaki tablo (ekrandan, 01:20:00) bir film kiralama sisteminde dört müşterinin (A, B, C, D) Harry Potter 1-3 (HP1, HP2, HP3), Twilight (TW) ve Star Wars 1-3 (SW1, SW2, SW3) filmlerine verdiği 1-5 arası puanları gösterir. Boş gözler, kullanıcının o filmi izlemediği anlamına gelir.

| | HP1 | HP2 | HP3 | TW | SW1 | SW2 | SW3 |
|---|---|---|---|---|---|---|---|
| A | 4 | | | 5 | 1 | | |
| B | 5 | 5 | 4 | | | | |
| C | | | | 2 | 4 | 5 | |
| D | | 3 | | | | | 3 |

A kullanıcısı üç film izlemiştir: HP1'e 4, Twilight'a 5, SW1'e 1 puan vermiştir; böylece neyi beğenip neyi beğenmediğini belirtmiştir. B, Harry Potter serisinin tamamını izlemiş ve hepsine yüksek puan vermiştir.

Hoca sınıfa sorar: A, B'ye mi daha çok benzer, C'ye mi?

**Soru:** C olabilir mi? A ile C'nin iki ortak filmi var, B ile yalnız bir. **Cevap:** Bu bakış açısında puanların miktarı hiç göz önüne alınmamış olur. A ile C'nin ortak filmlerine bakılırsa A Twilight'a 5, C 2; A SW1'e 1, C 4 vermiştir. Puanlar zıt yöndedir. A ile B'nin ise bir ortak filmi olmasına rağmen puanları aynı doğrultudadır (4 ve 5). Bu yüzden A'nın B'ye benzerliğinin daha büyük çıkması beklenir: $sim(A,B) > sim(A,C)$.

Kullanıcılar $x$ ve $y$, puan vektörleri $r_x$ ve $r_y$ ile gösterilir. Bu sezgiyi yakalayan bir $sim(x,y)$ benzerlik ölçüsü aranır. En ilkelinden başlayarak üç ölçü aşama aşama denenir.

### 7.3 Seçenek 1: Jaccard benzerliği

Jaccard benzerliği, iki kullanıcının **ortak puan verdiği ürün sayısının**, iki kullanıcının **toplamda puan verdiği ürün sayısına** oranıdır:

$$sim(A,B) = \frac{|r_A \cap r_B|}{|r_A \cup r_B|}$$

- A ile B: ortak film HP1 (1 film); toplamda izlenen filmler HP1, HP2, HP3, TW, SW1 (5 film). $sim(A,B) = 1/5 = 0.2$.
- A ile C: ortak filmler TW ve SW1 (2 film); toplamda TW, SW1, HP1, SW2 (4 film). $sim(A,C) = 2/4 = 0.5$.

Jaccard'a göre A, C'ye daha benzer görünür; bu yanlış bir sonuçtur. Sebebi puanların hiç dikkate alınmamasıdır. Bu kadar zengin bir verinin avantajını kullanmamak yazık olur. Tabloda puanlar yerine yalnız 0/1 değerleri, yani "izledi / izlemedi" bilgisi olsaydı Jaccard benzerliği kullanılabilirdi; ama puan varsa puanlar hesaba katılmalıdır.

### 7.4 Seçenek 2: Kosinüs benzerliği

Kosinüs benzerliğinde, boş gözler 0 kabul edilerek iki puan vektörü arasındaki açının kosinüsü alınır: $sim(A,B) = \cos(r_A, r_B)$ (ekrandan, 01:25:00). Hoca hesabı ekranda adım adım yazar:

- Pay, karşılıklı gözlerin çarpımlarının toplamıdır (iç çarpım): $4 \cdot 5 + 0 \cdot 5 + 0 \cdot 4 + 5 \cdot 0 + 1 \cdot 0 + 0 + 0 = 20$.
- Payda, iki vektörün büyüklüklerinin çarpımıdır: $\lVert r_A \rVert = \sqrt{16+25+1} = \sqrt{42}$, $\lVert r_B \rVert = \sqrt{25+25+16} = \sqrt{66}$.
- $sim(A,B) = \dfrac{20}{\sqrt{42}\,\sqrt{66}} \approx 0.38$.

Aynı yolla A ile C için: pay $5 \cdot 2 + 1 \cdot 4 = 14$, $\lVert r_C \rVert = \sqrt{4+16+25} = \sqrt{45}$ (ara adım eklendi); $sim(A,C) = \dfrac{14}{\sqrt{42}\,\sqrt{45}} \approx 0.32$.

Kosinüs benzerliği A'nın B'ye daha çok benzediğini söyler, ama fark belirgin değildir. Daha iyi bir ölçü bu farkı daha açık ortaya koymalıdır. Yöntemin sorunu, **eksik puanları olumsuz puan gibi işlemesidir** (treats missing ratings as negative): boş gözler 0 alındığı için negatif bir etki yaratır. Veri çok seyrek olduğu için bu etki büyüktür.

> **Ders sonrası not:** Karede slaytın alt maddesi "sim(A,B) < sim(A,C), but not by much" diye okunuyor. Hesaplanan değerlere göre ($0.38 > 0.32$) ve hocanın anlatımına göre doğrusu $sim(A,B) > sim(A,C)$'dir, ama fark küçüktür.

### 7.5 Seçenek 3: Merkezlenmiş kosinüs benzerliği (Pearson korelasyonu)

Bu yöntemde her satırın (kullanıcının) ortalaması hesaplanır, bu ortalama o satırdaki bütün puanlardan çıkarılır ve sonra kosinüs benzerliği hesaplanır. Boş gözler 0 olarak kalır.

A satırı için adım adım:

- Puanlar 4, 5, 1; toplam 10, ortalama $10/3$.
- HP1: $4 - 10/3 = 12/3 - 10/3 = 2/3$.
- TW: $5 - 10/3 = 15/3 - 10/3 = 5/3$.
- SW1: $1 - 10/3 = -7/3$.

Normalizasyondan sonra 0 nötr hâle gelir; 1 puan $-7/3$ olur ve kullanıcının beğenmediği daha belirgin biçimde ortaya çıkar. Ekrandaki merkezlenmiş tablo (ekrandan, 01:35:00):

| | HP1 | HP2 | HP3 | TW | SW1 | SW2 | SW3 |
|---|---|---|---|---|---|---|---|
| A | 2/3 | | | 5/3 | -7/3 | | |
| B | 1/3 | 1/3 | -2/3 | | | | |
| C | | | | -5/3 | 1/3 | 4/3 | |
| D | | 0 | | | | | 0 |

Bu tablo üzerinden kosinüs yeniden hesaplanınca:

- $sim(A,B) = \cos(r_A, r_B) = 0.09$
- $sim(A,C) = -0.56$

Artık $sim(A,B) > sim(A,C)$'dir ve aradaki fark açılmıştır. A ile C arasındaki negatif benzerlik, iki kullanıcının zevklerinin ters yönde olduğunu gösterir. Slayta göre bu ölçü sezgiyi daha iyi yakalar: eksik puanlar "ortalama" gibi işlenir ve hep düşük puan veren "zor" kullanıcılarla hep yüksek puan veren "kolay" kullanıcılar arasındaki fark giderilir. Bu yüzden daha çok tercih edilir. Literatürdeki adı **Pearson korelasyonudur**.

> **Ek bilgi (derste anlatılmadı):** Pearson korelasyonu genellikle yalnız iki kullanıcının ortak puanladığı ürünler üzerinden, $sim(x,y) = \dfrac{\sum_{s}(r_{xs}-\bar r_x)(r_{ys}-\bar r_y)}{\sqrt{\sum_s (r_{xs}-\bar r_x)^2}\sqrt{\sum_s (r_{ys}-\bar r_y)^2}}$ biçiminde yazılır. Derste kullanılan merkezlenmiş kosinüs ise paydada her kullanıcının bütün puanlarını kullanır; iki tanım büyük olasılıkla bu ayrıntıda farklılaşır ama aynı fikre dayanır.

### 7.6 Puan tahmini

Benzer kullanıcılar bulunduktan sonra amaç, A kullanıcısının izlemediği, puanını bilmediğimiz filmlere, izleseydi kaç puan vereceğini tahmin etmektir. Örneğin A, HP2'yi izleseydi kaç puan verirdi? Bunun için **tahmini puan** (estimated rating) hesaplanır ve $r$'nin üzerine şapka konarak $\hat r_{xi}$ diye gösterilir: $x$ kullanıcısının $i$ ürünü için tahmini puanı.

"Rating Predictions" slaytı (ekrandan, 01:30:00):

- $r_x$, $x$ kullanıcısının puan vektörüdür.
- $N$, $x$'e en benzer olan ve **$i$ ürününe de puan vermiş** $k$ kullanıcının kümesidir.
- Seçenek 1, basit ortalama: $\hat r_{xi} = \dfrac{1}{k}\sum_{y \in N} r_{yi}$
- Seçenek 2, benzerlik ağırlıklı ortalama: $\hat r_{xi} = \dfrac{\sum_{y \in N} s_{xy}\, r_{yi}}{\sum_{y \in N} s_{xy}}$, burada $s_{xy} = sim(x,y)$.

Birinci seçenekte en benzer $k$ kullanıcının $i$ ürününe verdiği puanların ortalaması alınır. Hoca bunun yetmediğini söyler: puanları yalnız toplayıp ortalamak yerine, her $y$ kullanıcısının puanı onun $x$'e olan benzerliğiyle ağırlıklandırılabilir. İkinci seçenek budur. Hesaba yalnız $i$ ürününe gerçekten puan vermiş kullanıcılar katılır; $i$ gözü boş olan kullanıcı işleme alınmaz.

Bu çözüm **kullanıcı-kullanıcı işbirlikçi filtrelemedir** (user-user collaborative filtering): kullanıcılar arası benzerlikten yola çıkılarak aktif (test) kullanıcının izlemediği filmlere izleseydi kaç puan vereceği, benzer kullanıcıların puanlarından tahmin edilir. Tahmini puanı yüksek olan ürünler kullanıcının önüne öneri olarak çıkarılır.

### 7.7 Ürün-ürün işbirlikçi filtreleme

İkinci alternatif, birçok kaynakta **ürün tabanlı** (item-based) da denen **ürün-ürün işbirlikçi filtrelemedir** (item-item collaborative filtering). Kullanıcı-kullanıcı benzerliği yerine ürün-ürün benzerliği aranır: bütün ürünlerin birbirine olan benzerlikleri, kullanıcıların verdiği puanlar üzerinden hesaplanır. Bir ürüne benzeyen ürünler belirlendikten sonra puan tahmini, kullanıcı tabanlı yöntemin tersi bir yapıyla, yani kullanıcının benzer ürünlere verdiği puanlardan yapılır.

Slayttaki örnek tabloda satırlar filmler, sütunlar kullanıcılardır; matris ters çevrilmiştir. Renkli gözler 1-5 arası puanları, boş gözler bilinmeyen puanları gösterir. Hoca bu matris üzerinde alıştırma önerir (Örnek Sorular bölümüne bakın). Kullanıcı-kullanıcı benzerliği hesaplanırsa, örneğin 12 kullanıcı varsa, $12 \times 12$ boyutunda simetrik bir benzerlik matrisi elde edilir; köşegendeki değerler 1'dir. Hoca yöntemin basit olduğunu ama çok kullanıldığını söyler.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:18:00; tablo ekrandan, 01:20:00): Bölüm 7.2'deki tabloya göre A kullanıcısı B'ye mi, C'ye mi daha çok benzer? Jaccard, kosinüs ve merkezlenmiş kosinüs benzerliğiyle hesaplayın.

> **Çözüm (derste verildi):**
>
> - Jaccard: $sim(A,B) = 1/5 = 0.2$, $sim(A,C) = 2/4 = 0.5$. Puanları yok saydığı için yanlış olarak A'yı C'ye daha benzer gösterir.
> - Kosinüs: $sim(A,B) = 20 / (\sqrt{42}\sqrt{66}) \approx 0.38$, $sim(A,C) = 14/(\sqrt{42}\sqrt{45}) \approx 0.32$. A, B'ye daha benzer ama fark küçük.
> - Merkezlenmiş kosinüs (Pearson): $sim(A,B) = 0.09$, $sim(A,C) = -0.56$. A açıkça B'ye daha benzer; C ile zevkleri ters yöndedir.

**Soru 2** (ekrandan, 00:55:00): Bir kullanıcı A aktörünün filmlerine 3 ve 5, B aktörünün filmlerine 1, 2 ve 4 puan vermiştir. Puanları kullanıcı ortalamasını çıkararak normalize edin ve A ile B için profil ağırlıklarını bulun.

> **Çözüm (derste verildi):** Ortalama $15/5 = 3$. A: normalize puanlar $0, +2$; ağırlık $(0+2)/2 = 1$. B: normalize puanlar $-2, -1, +1$; ağırlık $-2/3$.

**Soru 3** (ekrandan, 00:50:00): Ürünler film, tek özellik aktördür. Kullanıcı 5 film izlemiştir; 2'sinde A, 3'ünde B oynar. Kullanıcı profili ürün profillerinin ortalaması olarak alınırsa A ve B özelliklerinin ağırlıkları nedir?

> **Çözüm (derste verildi):** A için $2/5 = 0.4$, B için $3/5 = 0.6$; diğer aktörler için 0.

**Soru 4** (derste sözlü, 01:37:00): Slayttaki film-kullanıcı matrisini kullanarak 10 ve 11 numaralı kullanıcılar arasında, ayrıca 3 ve 4 numaralı ürünler arasında merkezlenmiş kosinüs benzerliğini hesaplayın. Ardından 5 numaralı kullanıcının 1 numaralı ürüne vereceği puanı ürün-ürün işbirlikçi filtrelemeyle tahmin edin.

<!-- BELİRSİZ: Alıştırma matrisinin değerleri incelenen karelerde görünmüyor ve altyazıda okunmuyor; bu yüzden çözüm verilemedi. Çözüm derste verilmedi, slaytın devamına bırakıldı. -->

## Dersin Toparlaması

Bu derste market sepeti analizinden kişiselleştirilmiş öneri sistemlerine geçildi. Çevrim içi satışın raf sınırını kaldırması ve uzun kuyruk olgusu, çok sayıda seçenek arasında kullanıcıyı yönlendirecek öneri motorlarını gerekli kıldı. Sistemler, müşteri ve ürün kümeleri üzerinde tanımlı bir fayda fonksiyonuyla, yani çok seyrek bir fayda matrisiyle modellendi. Temel problemler puanların açık ya da örtük yöntemle toplanması, bilinmeyen puanların tahmini ve yöntemlerin değerlendirilmesidir; soğuk başlangıç hem yeni ürün hem yeni kullanıcı için ayrı bir zorluktur.

İki yaklaşım işlendi. İçerik tabanlı öneri, kullanıcının yüksek puan verdiği ürünlerin profillerinden bir kullanıcı profili kurar ve kosinüs benzerliğiyle benzer ürünleri önerir; başka kullanıcı verisi gerektirmez ama aşırı uzmanlaşma yüzünden yeniliğe kapalıdır. İşbirlikçi filtreleme ise benzer kullanıcıları (ya da benzer ürünleri) bulur ve puanları onların puanlarından, basit ya da benzerlik ağırlıklı ortalamayla tahmin eder. Benzerlik ölçüleri arasında Jaccard puanları yok saydığı, düz kosinüs boş gözleri olumsuz puan gibi işlediği için yetersiz kalır; satır ortalamasını çıkaran merkezlenmiş kosinüs (Pearson korelasyonu) sezgiyi en iyi yakalayan ölçüdür. Genel bakışta adı geçen üçüncü yaklaşım, gizli faktör tabanlı yöntemler, bu derste işlenmedi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
