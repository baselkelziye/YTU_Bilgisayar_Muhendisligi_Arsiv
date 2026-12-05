# Ders 12 Genişletilmiş Notu: Öğrenci Proje Önerisi Sunumları: Monoküler 3B Konum Tahmini ve İHA Tabanlı Kargo Teslimatı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Yapısı
- 2. Birinci Proje: Hareketli Kurulumla Monoküler Görüntü Dizilerinden 3B Konum Tahmini
- 3. Birinci Projeye Yöneltilen Sorular
- 4. İkinci Proje: İHA Tabanlı Kargo Teslimat Sistemi
- 5. İş-Zaman Çizelgesi ve Paralel İş Paketleri
- 6. Proje Önerisi Yazımı İçin Çıkan Dersler
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun Yapısı

Bu ders, çevrim içi (Zoom) bir oturumdur ve öğrenci gruplarının dönem boyunca hazırladıkları araştırma projelerini sunduğu haftalardan biridir. Projeler TÜBİTAK proje önerisi biçiminde hazırlanmıştır; slaytlarda TÜBİTAK başvuru formundaki tablolar (iş-zaman çizelgesi, risk yönetimi tablosu, araştırma olanakları tablosu, öngörülen etkiler tablosu) doğrudan kullanılır. Bu oturumda iki grup sunum yapar. Hoca sunumların arasında ve sonunda soru sorarak yöntem, fizibilite ve proje planlaması üzerine geri bildirim verir.

Her iki sunum da bir proje önerisinin standart akışını izler:

- Giriş ve problem tanımı
- Literatür taraması ve özgün değer
- Amaç ve hedefler
- Yöntem
- Proje yönetimi: iş paketleri, iş-zaman çizelgesi, risk yönetimi, araştırma olanakları
- Yaygın etki: çıktılar, yayılım ve öngörülen etkiler

Bu not sunumların teknik içeriğini genel ifadelerle aktarır; asıl ders açısından önemli olan kısım, hocanın proje önerisinin nasıl kurgulanması gerektiğine dair yönelttiği sorulardır (Bölüm 3, 5 ve 6).

## 2. Birinci Proje: Hareketli Kurulumla Monoküler Görüntü Dizilerinden 3B Konum Tahmini

### 2.1 Problem ve kapsam

Projenin başlığı "Hareketli Bir Kurulum ile Monoküler Görüntü Dizilerinden Nesnelerin 3B Konum Tahmini"dir (ekrandan, 00:05:00). "Hareketli kurulum" ile kastedilen otonom bir araçtır: kamerası olan bir otomobil olabilir, ama asıl hedef kamerası olan bir drone'dur. "Görüntü dizisi" ise kameranın çektiği video ya da saniyede birden çok fotoğraftır. Sistem bu ardışık görüntülerden çevresindeki belirli bir nesnenin (insan, araç ya da başka bir cisim) konumunu tahmin edecektir. Drone üzerinde bir GPS alıcısı bulunur; böylece drone kendi konumunu bilir ve havadayken çevresindeki nesnelerin konumunu bildirebilir.

### 2.2 Özgün değer

Grup, projenin özgün yanlarını üç noktada toplar:

- **Tek kamera:** Bu tür bir görev için normalde birden fazla sensör gerekir. Grup, konumu tam ölçmek yerine tahmin ederek daha düşük maliyetle (hem parasal hem enerji açısından) en yüksek verimi almayı hedefler.
- **Sekans tabanlı yapay zekâ:** Model tek bir görüntüyü işleyip sonuç vermez; birçok ardışık görüntüdeki bilgiyi birbiriyle karşılaştırarak bir sonuca varır.
- **Yenilikçi bir karşılaştırma (benchmark) yöntemi:** Trigonometrik yollarla nesne konumunu bulan bir "manuel konum tahmini algoritması" geliştirilecek ve yapay zekâ modelinin sonuçları bununla karşılaştırılacaktır.

### 2.3 Amaç ve hedefler

Slayttaki amaçlar şunlardır (ekrandan, 00:10:00):

- Sekans tabanlı derin öğrenme modeli kullanılarak, sürekli veri akışı ile güvenilir bir konum belirleme altyapısı oluşturulması.
- Geliştirilen sistemin performansının doğruluk, hız ve maliyet parametreleri açısından mevcut teknolojilerle karşılaştırılması ve sistemin farklı çevresel koşullarda test edilerek diğer araçlarda da uygulanabilirliğinin değerlendirilmesi.
- Otonom sistemler için düşük maliyetli, yüksek doğruluklu ve sürdürülebilir bir çözüm geliştirilerek hem akademik hem de endüstriyel alanlarda kullanılabilirliğinin sağlanması.

Sunucu, maliyet ve enerji tasarrufunun ne kadar kazanç getirdiğinin test edileceğini, sonuçlar beklendiği gibi çıkarsa endüstriyel uygulamaların da değerlendirileceğini belirtir.

### 2.4 Yöntem

Yöntem dört ana başlıktan oluşur:

- Veri setinin oluşturulması
- Sekans tabanlı model mimarisinin kurgulanması
- Modelin eğitilmesi ve parametre optimizasyonu
- Manuel konum tahmin algoritmasının geliştirilmesi

#### Veri seti senaryoları

Veri seti için zorluğu giderek artan üç senaryo tasarlanmıştır. Modelin mimarisi gereği kamera her senaryoda hareketlidir:

- **Senaryo 1:** Hareketli kamera ile yerde hareketsiz duran bir cismin konum tahmini. Bu en kolay problemdir ve modelin temel başarısını görmek için kullanılır.
- **Senaryo 2:** Hareketli kamera ile yerde hareket eden bir cisim. Problem karmaşıklaşır ama cisim yerde olduğu için görece kolaydır.
- **Senaryo 3:** Hareketli kamera ile havada hareket eden bir cisim (örneğin başka bir drone). Asıl hedeflenen problem budur; kamera havada ya da yerde olabilir.

#### Model mimarisinin kurgusu

Grup, literatürde benzer problemler üzerinde çalışmalar bulunduğunu ama tam olarak aynı problemi çözen bir mimari olmadığını söyler. Bu yüzden üç araştırma sorusu tanımlar:

- Farklı problemler için kullanılan mimariler denenerek hangisinin bu probleme daha uygun olduğu belirlenecek.
- Görüntüler ardışık verildiği için zamansal özellikler öne çıkar; bu özellikleri vurgulayan hangi eklentilerin mimariye eklenebileceği araştırılacak ve test edilecek.
- Takip algoritmasının çıktısının sekans modeline hangi biçimde verilmesi gerektiği araştırılacak.

#### Eğitim hattı

Kullanılacak ana hat slaytta şöyle çizilmiştir (ekrandan, 00:15:00):

```text
görüntü --> [Tespit modeli] --> [Takip modeli] --(ID, bounding box)--> [Sekans tabanlı model] --> konum
                                                                              ^
                                                       GPS, açılar, görüntü --+
                                     (konum çıktısından sekans modeline "Eğitim" geri bildirimi)
```

Tespit modeli ve takip modeli hazır seçilecek ve bunlara müdahale edilmeyecektir; görüntüden her nesne için bir kimlik (ID) ve sınırlayıcı kutu (bounding box) bilgisi üretirler. Bu bilgi, GPS bilgisi, açı bilgileri ve görüntünün kendisiyle birlikte denenecek sekans tabanlı modellere verilir. Bu modelden beklenen çıktı nesnenin konumudur. Eğitilen tek parça sekans tabanlı modeldir; optimizasyon konusu da takip modelinin çıktısının bu modele hangi biçimde verileceğidir.

#### Manuel konum tahmini algoritması

Karşılaştırma ölçütü olacak algoritma, küçük zaman farkıyla alınan görüntü karelerini (yaklaşık 3-5 kare öncesi ve sonrası) birlikte inceler. Her görüntüdeki tespitten üç boyutlu uzayda silindir biçiminde bir uzay kesiti oluşturulur; bu kesitlerin ortak kesişim bölgesi nesnenin tahmini konum bölgesidir. Sunucu ayrıca sabit kamerayla bir nesnenin yörüngesini tahmin edip gerçek yörüngeyle karşılaştıran ve başarılı sonuç alan başka bir çalışmadan görüntü gösterir; kendi hedeflerinin aynı başarıyı hareketli kamerayla elde etmek olduğunu söyler.

> **Ek bilgi (derste anlatılmadı):** Tek kameradan derinlik doğrudan ölçülemez; bir piksel, uzayda kameradan çıkan bir ışına karşılık gelir. Kamera hareket ettiğinde farklı konumlardan çıkan ışınların (ya da tespit kutusunun oluşturduğu konilerin) kesişimi nesnenin konumunu verir. Bu, büyük olasılıkla grubun "silindir kesitlerinin kesişimi" fikrinin dayandığı üçgenleme (triangulation) ilkesidir.

### 2.5 Proje yönetimi

Proje 24 ay olarak planlanmış ve dört iş paketine bölünmüştür:

- **İP1 Veri toplama ve hazırlama (10 ay):** Belirlenen senaryolara uygun videolar toplanır, GPS verileriyle eşleştirilir, kalite ve tutarlılık kontrolleri yapılır. Başarı ölçütü yaklaşık 200 video toplamaktır; paketin çıktısı etiketlenmiş bir veri setidir. <!-- BELİRSİZ: altyazıda bu paketin "proje başarısındaki önemi" yüzdesi ve videoların uzunluk birimi bozuk geçiyor ("125", "altı paradan"); ilgili slayt karesi yok. -->
- **İP2 Manuel konum algoritmasının geliştirilmesi (4 ay):** Algoritma geliştirilip test edilir; ara çıktı performans değerlendirmesidir.
- **İP3 Sekans tabanlı modelin geliştirilmesi:** Projenin kalan süresi boyunca sürer.
- **İP4 Manuel algoritma ile sekans tabanlı modelin karşılaştırılması:** İP3 ile eş zamanlı yürür, çünkü ikisi birbirine bağlıdır. Başarı ölçütü sekans tabanlı modelin manuel algoritmadan daha düşük hata oranı vermesidir; bu sağlanana kadar İP3'teki model iyileştirilir.

Araştırmacı sayısı az olduğu için iş bölümü yerine bütün araştırmacıların her pakette çalışacağı bir plan yapılmıştır.

Risk yönetimi tablosu (ekrandan, 00:20:00):

| İP No | Risk(ler)in tanımı | Alınacak tedbir(ler) (B planı) |
|---|---|---|
| İP3 | Model eğitimi sırasında hesaplama kaynaklarının yetersiz kalması | Bulut tabanlı GPU kaynaklarının kullanılması |
| İP4 | Sekans tabanlı modelin manuel algoritmaya göre daha düşük performans göstermesi | Model mimarisinin yeniden tasarımı ve model eğitimi için farklı veri setleri kullanılması |

Kuruluşta bulunan araştırma olanakları tablosu (ekrandan, 00:20:00):

| Altyapı / ekipman | Projede kullanım amacı |
|---|---|
| Veri etiketleme yazılımı | Toplanan görüntülerin etiketlenmesi |
| Bilgisayar laboratuvarı | Algoritma geliştirme, model eğitimi |
| GPS donanımları | Koordinat verilerini sağlar |
| GPU | Derin öğrenme modelinin eğitimi ve testi |

### 2.6 Yaygın etki

Grup proje çıktıları olarak makale yayınlamayı, kaynak kodlarını ve toplanan veri setini açık kaynak olarak paylaşmayı, projede çalışacak kişilere deneyim kazandırarak yeni araştırmacılar yetiştirmeyi sayar. Yayılım için web sayfası, sosyal medya ve yatırımcılarla toplantılar düşünülür. Öngörülen etkiler; düşük maliyetli konum tahmininin otonom araçların yaygınlaşmasını kolaylaştırması, yerli üretimin desteklenmesi ve savunma alanında otonom hava araçlarının maliyetinin düşmesiyle dışa bağımlılığın azalmasıdır (ekrandan, 00:25:00).

## 3. Birinci Projeye Yöneltilen Sorular

Hoca risk tablosu anlatılırken sunumu durdurur ve iki soru sorar.

**Soru:** Bulut tabanlı GPU kullanımı için bir fizibilite düşündünüz mü? **Cevap:** Grup düşünmediğini söyler.

Bu soru, risk tablosundaki B planlarının da kendi içinde gerçekçi olması gerektiğini gösterir: bulut GPU'nun bir maliyeti vardır ve bu maliyetin bütçede ve planda karşılığı düşünülmelidir.

**Soru:** "Model mimarisinin yeniden tasarımı" denmiş; sekans tabanlı model işe yaramazsa alternatif modeli raporda yazdınız mı? **Cevap:** Grup her zaman sekans tabanlı bir yaklaşım düşündüklerini, "yeniden tasarım" ile mimarinin ayrıntılarını, yani mevcut mimarideki evrişim katmanları ve diğer işlemleri değiştirmeyi kastettiklerini söyler. Hoca bunu kabul eder.

Sunum bittikten sonra hoca yöntemle ilgili sorulara devam eder.

**Soru:** Bahsedilen ağın yapısını gösteren daha ayrıntılı bir görsel var mı? **Cevap:** Sunumda yoktur; hoca bunun yöntem bölümünde olması gerektiğini belirtir.

**Soru:** Bu mimarinin normal bir evrişimli sinir ağı mimarisinden farkı ne, neden onu değil de bunu kullanıyorsunuz; ayrıca neden diğer yöntemler değil? **Cevap:** Grup, video karelerindeki küçük farkları işleyip anlamlı bilgi çıkarabilen model türünün sekans tabanlı modeller olduğunu, konum tahmini alanında ise zamansal bilgiye çok önem verilmediğini ve çoğunlukla tek görüntü üzerinden tahmin yapıldığını söyler. Hem zaman hem görüntü bilgisinin olduğu bir veri setiyle çalışacakları için bu modelin daha uygun olduğunu savunur.

**Soru:** Başka modelleri araştırdınız mı, neden kullanmadınız? Örneğin transformer'lar da zaman bilgisini kullanır. **Cevap:** Grup, transformer tabanlı benzer çalışmaların genellikle sabit kamerayla nesnenin 3B sınırlayıcı kutusunu çizdiğini; kendi problemlerinde ise kameranın hareketli olduğunu ve 3B kutu yerine tek bir nokta (konum) tahmin etmeye çalıştıklarını söyler.

> **Hocanın vurgusu:** Yöntem bölümünde yalnız ne yapılacağı değil, neden bu yöntemin seçildiği ve diğer yöntemlerin neden seçilmediği de gerekçelendirilmelidir.

## 4. İkinci Proje: İHA Tabanlı Kargo Teslimat Sistemi

### 4.1 Problem

Karayolu kargo taşımacılığının yaygınlaşmasıyla ortaya çıkan problemler slaytta dört başlıkta verilir (ekrandan, 00:30:00):

| Başlık | Açıklama |
|---|---|
| Büyüyen pazar | E-ticaret sektöründeki artan kullanıcı sayısı |
| Hızlı teslimat | Uzun teslimat süreleri |
| Temassız teslimat | Salgın döneminden sonra ortaya çıkan teslimat talebi |
| Bölgelere erişim problemleri | Lojistik problemleri olan bölgeler |

Grup, İHA teknolojisinin bu problemleri azaltabileceğini savunur. İHA'lar ilk olarak askeri amaçla geliştirilmiş, 2000'li yılların başından itibaren ticaret ve lojistikte kullanılmaya başlanmıştır.

### 4.2 Literatür taraması ve SWOT analizi

Literatür taramasında çeşitli ticari drone teslimat girişimleri (havadan sağlık ve lojistik teslimatı yapan şirketler, patentli drone teslimat istasyonu geliştiren bir girişim, büyük kargo ve e-ticaret şirketlerinin drone teslimat denemeleri) ile İHA'ların kargo taşımacılığındaki verimini, maliyetini, çevresel etkisini ve mevzuatını inceleyen akademik çalışmalar ele alınır. Amaç, mevcut çalışmaların eksiklerini ve geliştirmeye açık yanlarını bulmaktır.

Ardından konunun bütün yönlerini görmek için bir SWOT analizi yapılır (ekrandan, 00:35:00):

| Güçlü yönler (S) | Zayıf yönler (W) | Fırsatlar (O) | Tehditler (T) |
|---|---|---|---|
| Hız ve verimlilik | Güvenlik sorunları | E-ticaretin hızla büyümesi | Güvenlik açıkları ve siber saldırılara karşı savunmasızlık |
| Çevre dostu | Pil ömrü kısıtları | Çevre dostu teslimatlara artan ilgi | Artan ilginin rekabete yol açabilmesi |
| Düşük işletme maliyetleri | Düşük manevra kabiliyeti | | Maliyet artışları |
| Ulaşılması zor bölgelere erişim | Tehlikeyi algılama kabiliyeti | | |
| Görüntü izleme ve aktarma | | | |

Zayıf yönler ve tehditler sunumun sonundaki risk yönetimi tablosuyla ilişkilendirilir; yani SWOT analizi risk yönetiminin girdisi olarak kullanılır.

### 4.3 Özgün değer ve amaç

Literatür ve SWOT sonuçlarına göre grup, mevcut çalışmaların en büyük eksiğinin sürdürülebilirlik ve ekonomik işletilebilirlik olduğunu belirler. Özgün değer olarak sürdürülebilir operasyon kabiliyeti, yerli bir lojistik alternatifi ve "son mil" teslimatına yönelik kentsel bölgelere uygun güvenli bir tasarım hedeflenir.

Projenin amacı; tam otonom uçuşa sahip, görüntü işleme tabanlı hassas iniş yapabilen, kargo istasyonu ve kullanıcıyla güvenli veri alışverişinde bulunabilen, düşük ağırlık taşıma kapasiteli ve optimum güç tüketimine sahip bir insansız hava aracı geliştirmektir.

### 4.4 Teknik gereksinimler

Literatürdeki teslimat dronlarının çoğu sabit kanatlıdır. Grup ise sokak aralarında da kullanılabilecek, kentsel son mil teslimatına uygun döner kanatlı, dört rotorlu bir araç tasarlamayı seçer. Gereksinimler:

- Potansiyel olarak 20 m/s uçuş hızı
- En çok 2000 g taşıma kapasitesi
- 25 dakika uçuş süresi; istasyonda batarya değişimi ve şarj olanağı olduğu varsayılır. Döner kanatlıların güç tüketimindeki zayıflığı rota planlamayla telafi edilmeye çalışılır.
- Sokak ve caddelerde insanların kolayca erişebileceği kargo dolapları (istasyonlar)
- Kargonun izlenebilmesi ve telemetri aktarımı için internet bağlantısı

### 4.5 Mekanik, elektronik ve yazılım tasarımı

Tasarım üç parçada ele alınır:

- **Mekanik:** Prototipe hızlı ulaşmak için hazır bir çözüme gidilir; yaygın bir ticari drone şasesi (F450 sınıfı) gövde olarak kullanılır. Mekanik tasarım proje kapsamı dışında tutulur.
- **Elektronik:** Piyasadaki hazır uçuş kontrolcüleri farklı drone tiplerine uygun genel amaçlı tasarlandığı için boyut ve maliyet açısından fazladır; bu yüzden yalnız gerekli sensör ve bileşenleri içeren, STM32F407 mikrodenetleyicili özel bir kontrol kartı tasarlanır. Güç sistemi motorlar ve motor sürücülerinden oluşur. Görüntü işleme ve internet bağlantısı için Raspberry Pi 4 tek kartlı bilgisayar eklenir (ekrandan, 00:40:00); Raspberry Pi bir SIM kartlı LTE modülüyle sürekli internete bağlanır, kamera modülüyle otonom inişte görüntü alır ve kontrol kartıyla UART üzerinden haberleşir.
- **Yazılım:** Gömülü uçuş kontrol yazılımından beklentiler; aracı belirli bir konum ve yükseklikte sabitleyebilmesi, baştan sona otonom uçuş, internet üzerinden sürekli veri alışverişi, telemetri aktarımı ve uçuş verilerini kart üzerindeki flash belleğe kaydetmektir. Kontrol algoritması kaskat PID kontrolcülerden oluşur. Sensör füzyonu için genişletilmiş Kalman filtresi (EKF) kullanılır; grup bunun dinamik sistemlerde bilinmeyen değişkenlerin farklı sensörlerden yararlanılarak tahmin edilmesinde kullanıldığını ve drone kontrolcülerinde yaygın olduğunu belirtir. Geliştirme C diliyle STM32CubeIDE ortamında yapılır; farklı görevlerin birlikte çalışıp doğru yönetilmesi için açık kaynaklı FreeRTOS gerçek zamanlı işletim sistemi kullanılır. Kullanıcı, araç ve (kapsam dışındaki) yer istasyonu ortak bir veri tabanı üzerinden güvenli biçimde haberleşir.

### 4.6 Rota planlama: ARE yaklaşımı

Şehir içinde çalışıldığı için rota planlama can ve mal güvenliği açısından kritiktir; ayrıca kısıtlı batarya ömrü verimli kullanılmalıdır. En bilinen rota planlama algoritmaları A* ve Dijkstra'dır: graf tabanlıdırlar ve başlangıç ile bitiş noktası belli haritalarda çalışırlar. Ancak statiktirler; rotayı anlık güncelleyemez ve tehlikelerden kaçamazlar. Bu yüzden grup "Adaptive and Random Exploration (ARE)" yaklaşımını seçer.

Grubun anlatımına göre ARE, Rapidly-exploring Random Trees (RRT) ve Monte Carlo yöntemlerinin karışımı olan hibrit bir yöntemdir. Hem kendisi öğrenir hem de rastgele arama yaparak yerel minimumlara saplanmayı, yani drone'un bir çıkmazda kalmasını önler. Slayttaki şema ve açıklamalar şöyledir (ekrandan, 00:45:00):

```text
                [Arrangement]
                      |
          +-----------+-----------+
          v                       v
 [Trap-escape Module]     [Learning Module]
          \                     /  ^
           v                   v  /
             [Action Module] ----+
                      |
               (Environments) --> Arrangement'a geri döner
```

- **Action (eylem) modülü:** Diğer iki modülden talimat alır ve hava aracının eylemleri gerçekleştirmesini sağlar.
- **Learning (öğrenme) modülü:** Hava aracının durumlarına ve eylemlerine ait geçmiş verilere göre eylem seçme stratejisini günceller.
- **Trap-escape (tuzaktan kaçış) modülü:** Hava aracının tehlikeli durumdan kaçarak güvenli bir yola geçmesi için çeşitli algoritmaları çalıştırır.
- **Arrangement (düzenleme) mekanizması:** Riskleri değerlendirip hangi modülün etkinleştirileceğine karar verir.

Döngü şöyle işler: ortamdan drone'a anlık konum bilgisi gelir ve drone mevcut duruma göre harekete geçer. Bir tehlike ya da tuzak varsa tuzaktan kaçış stratejisi çalışır ve engelden kaçılır. Tehlike yoksa bölge güvenli kabul edilir ve öğrenme modülü sinir ağını günceller. Grup burada takviyeli öğrenme kullanıldığını ve Q değerlerinin duruma göre güncellendiğini söyler. Ardından eylem modülüne geçilir, yeni duruma ilerlenir ve döngü sürer.

> **Ek bilgi (derste anlatılmadı):** Q-öğrenmede Q(s, a) değeri, s durumunda a eylemini seçmenin beklenen toplam ödülünü gösterir. Ajan ödül aldıkça bu değerleri günceller ve zamanla her durumda en yüksek Q değerli eylemi seçmeyi öğrenir. Q tablosu yerine bir sinir ağı kullanılırsa buna derin Q-öğrenme denir.

### 4.7 Hassas otonom iniş

GPS tabanlı inişte sapma büyüyebilir; şehir içinde GPS sinyalleri binalardan yansıyabilir ve sinyal karıştırma (jamming) görülebilir. Bu yüzden GPS'e ek olarak kamera destekli bir otonom iniş yöntemi kullanılır.

İniş üç tür kontrolle yapılır:

- **Pozisyon kontrolü:** İniş noktası tespit edildikten sonra noktanın tam üstüne gelene kadar uygulanır.
- **Hız kontrolü:** Noktanın üstüne gelindiğinde, helikopterlerdeki "hover" gibi sabit durabilmek için uygulanır; irtifa ayarlamasında da kullanılır.
- **İrtifa kontrolü:** Noktanın tam üstünde durulduğunda alçalarak inişi sağlar.

İniş noktası bir ArUco işaretçisiyle belirtilir. Sunumda bu işaretçinin 5x5 bitlik, yani toplam 25 bitlik bir kimlik barındırdığı söylenir. Akış şöyledir:

```text
1. Hedef noktaya GPS ile otonom uçuş
2. Hedefe yaklaşınca kamera ile ArUco işaretçisini arama
3. İşaretçi bulununca drone ile işaretçi arasındaki bağıl konumun hesaplanması
4. Bağıl konumun dünya eksenine çevrilip pozisyon kontrolcülerine verilmesi
5. İşaretçinin tam üstüne gelme (hover)
6. Yavaş yavaş alçalarak inişin tamamlanması
```

<!-- BELİRSİZ: Bağıl konumun dünya eksenine çevrilmesindeki işlem altyazıda "X ve Y eksenlerine olan uzaklığı Y ve X ile çarparak" diye bozuk geçiyor; ilgili slayt karesi yok. -->

> **Ek bilgi (derste anlatılmadı):** ArUco, OpenCV'de bulunan kare biçimli ikili (siyah-beyaz) bir işaretçi sistemidir. Kamera kalibre edilmişse tek bir işaretçinin görüntüsünden kameraya göre konumu ve yönelimi hesaplanabilir. 5x5 sözlüğünde işaretçinin iç kısmı 5x5 bitlik bir ızgaradır.

### 4.8 Risk yönetimi, araştırma olanakları ve etkiler

Risk yönetimi tablosu, SWOT analizindeki zayıf yön ve tehditlere karşılık tedbirleri içerir:

| Risk | Tedbir |
|---|---|
| Elektronik donanım arızaları | Ayrıntılı simülasyon ve stres testleri |
| Pil sorunları | Pil durumu ve performansının sürekli izlenmesi |
| Bağlantı sorunları | Acil durumlarda kullanılacak algoritmalar geliştirilmesi |
| Görüntü işlemenin çevresel faktörlerden (ör. sis) etkilenmesi | Yüksek çözünürlüklü kamera ve montaj sistemi |
| Engel tespiti ve rota planlama sorunları | Gerçek zamanlı harita güncellemesi |
| Çevresel faktörler | Simülasyon testleriyle algoritmaların sınanması |

Kuruluştaki olanaklar olarak ölçüm cihazları (multimetre vb., elektronik testleri için), prototipleme aletleri (elektronik bağlantılar) ve mekanik aletler (montaj) sayılır.

Öngörülen etkiler tablosu (ekrandan, 00:55:00) üç grupta verilir; hepsinin oluşması "proje sonrası" olarak öngörülür:

- **Toplumsal/kültürel etki:** yaşam kalitesine katkı (hızlı teslimat, trafik sıkışıklığından etkilenmeme), sürdürülebilir çevre ve enerjiye katkı (elektrikle çalışan İHA'larla karbon salımının ve trafik yoğunluğunun azalması), refah ve eğitim seviyesine katkı (zor erişilen bölgelerdeki öğrencilere materyal ulaştırma), sosyal sorunlara çözüm (doğal afet bölgelerine malzeme ulaştırma, uluslararası ticaretin hızlanması).
- **Ekonomik etki:** potansiyel sektörel uygulama alanları (e-ticaret başta olmak üzere sanayi, savunma, güvenlik, tarım, sağlık), istihdam katkısı, rekabetçilik.
- **Ulusal güvenlik etkisi:** enerji güvenliği, sınır güvenliği, gıda güvenliği, ekonomik güvenlik.

## 5. İş-Zaman Çizelgesi ve Paralel İş Paketleri

İkinci grubun iş-zaman çizelgesi 36 aylıktır ve beş iş paketinden oluşur; her paketin proje başarısındaki önemi %20 olarak verilmiştir (ekrandan, 00:50:00):

| İP | İş paketi | Aylar |
|---|---|---|
| 1 | İHA güç ve kontrol donanımlarının tasarımı | 1-5 |
| 2 | Tam otonom uçuş gerçekleştirebilen uçuş kontrol yazılımı geliştirilmesi | 6-11 |
| 3 | Rota planlama algoritması tasarımı | 12-17 |
| 4 | Hassas iniş algoritması tasarımı | 18-22 |
| 5 | Üretim ve saha testleri | 23-36 |

Toplam süre $5 + 6 + 6 + 5 + 14 = 36$ aydır ve paketler arasında hiçbir örtüşme yoktur: biri bitmeden öbürü başlamaz.

Hoca bu tabloda sunumu durdurur.

**Soru:** Bu iş-zaman çizelgesinde hiçbir iş parçacığı paralel yürütülemiyor mu? İlla peş peşe, uç uca mı olmak zorunda? **Cevap:** Grup, çizelgeyi bu şekilde düzenlediklerini ama paketlerin paralel de yürütülebileceğini kabul eder.

Hoca açıklamasını şöyle sürdürür: Bir işi beş parçaya böldüğünüzde bu beş parçanın uç uca gelmesi zorunlu değildir ve bu iyi bir zaman fizibilitesi değildir. Gerçek uygulamada iş paketleri alt modüllere (1.1, 1.2, 2.1 gibi) bölünür; bunların bir kısmı paralel yürütülebilir. "Biri bitecek, öbürü başlayacak" biçimindeki bir çizelge zamanı kötü kullanır. Örneğin hassas iniş algoritmasının tasarımı ile rota planlama algoritmasının tasarımı birlikte yürütülebilir; bu da verilen sürenin daha iyi kullanılmasını sağlar.

> **Hocanın vurgusu:** İş-zaman çizelgesi hazırlanırken birbirine bağımlı olmayan iş paketleri paralel planlanmalıdır. Gantt diyagramı konusunun araştırılması önerildi.

> **Ek bilgi (derste anlatılmadı):** Gantt diyagramında her iş, başlangıç ve bitiş zamanı arasında uzanan bir çubukla gösterilir. İşler arasındaki bağımlılıklar (bir işin başlaması için öbürünün bitmesi gerekip gerekmediği) belirlendiğinde, birbirine bağlı olmayan işler aynı zaman aralığına yerleştirilerek toplam süre kısaltılabilir. Projenin toplam süresini belirleyen bağımlı işler zincirine kritik yol denir.

Bu eleştiri birinci projeyle karşılaştırıldığında da anlamlıdır: birinci grup, iki iş paketini (model geliştirme ve karşılaştırma) birbirine bağlı oldukları için bilinçli olarak eş zamanlı planlamıştı.

## 6. Proje Önerisi Yazımı İçin Çıkan Dersler

Hocanın sorularından ve sunumların yapısından, bir proje önerisi hazırlarken dikkat edilmesi gereken noktalar şöyle toplanabilir:

- **Yöntemin gerekçesi:** Önerilen yöntemin ne olduğu kadar, mevcut yöntemlerden (örneğin klasik evrişimli ağlar, transformer tabanlı modeller) farkı ve neden tercih edildiği yöntem bölümünde açıkça yazılmalıdır.
- **Mimarinin görselleştirilmesi:** Önerilen ağın ya da sistemin yapısı ayrıntılı bir şekille rapora konmalıdır.
- **B planlarının fizibilitesi:** Risk tablosundaki her tedbir uygulanabilir olmalı; maliyet gerektiren tedbirlerin (ör. bulut GPU) maliyeti düşünülmelidir.
- **Alternatifin tanımlanması:** "Yeniden tasarım" gibi genel ifadeler yerine neyin değiştirileceği belirtilmelidir.
- **Zaman planı:** Bağımsız iş paketleri paralel yürütülmeli, çizelge zamanı verimli kullanmalıdır.
- **SWOT ve risk ilişkisi:** İkinci grubun yaptığı gibi SWOT analizindeki zayıf yönler ve tehditler risk yönetimi tablosuna bağlanabilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:20:07): Risk yönetimi tablosunda "hesaplama kaynakları yetersiz kalırsa bulut tabanlı GPU kullanılacak" tedbiri için fizibilite düşünüldü mü?

> **Cevap (derste verilen):** Grup düşünmediğini söyledi. B planının da maliyeti ve uygulanabilirliği değerlendirilmelidir.

**Soru 2** (derste sözlü, 00:20:22): Sekans tabanlı model başarısız olursa kullanılacak alternatif model raporda yazılı mı?

> **Cevap (derste verilen):** Grup, sekans tabanlı yaklaşımı koruyup mimarinin ayrıntılarını (evrişim katmanları ve diğer işlemler) değiştirmeyi kastettiğini açıkladı.

**Soru 3** (derste sözlü, 00:26:18): Önerilen mimarinin normal bir evrişimli sinir ağı mimarisinden farkı nedir; neden diğer yöntemler değil de bu yöntem seçildi?

> **Cevap (derste verilen):** Sekans tabanlı modeller ardışık video karelerindeki küçük farkları işleyip zamansal bilgi çıkarabilir; konum tahmini alanında genelde tek görüntü kullanıldığı için zamansal bilginin katkısı araştırılmak istenmiştir. Hoca bu gerekçenin yöntem bölümünde yer alması gerektiğini belirtti.

**Soru 4** (derste sözlü, 00:28:10): Başka modeller (örneğin zamansal bilgiyi kullanan transformer'lar) araştırıldı mı, neden kullanılmadı?

> **Cevap (derste verilen):** Grup, transformer tabanlı çalışmaların genelde sabit kamerayla 3B sınırlayıcı kutu çizdiğini, kendi problemlerinin hareketli kamerayla tek bir nokta konumu tahmin etmek olduğunu söyledi.

**Soru 5** (derste sözlü ve ekrandan, 00:49:58): Ekrandaki 36 aylık iş-zaman çizelgesinde beş iş paketi (donanım tasarımı 1-5. ay, uçuş kontrol yazılımı 6-11. ay, rota planlama 12-17. ay, hassas iniş 18-22. ay, üretim ve saha testleri 23-36. ay) uç uca dizilmiştir. Hiçbir iş paketi paralel yürütülemez mi?

> **Cevap (derste verilen):** Yürütülebilir. Uç uca dizilmiş bir çizelge zamanı kötü kullanır; örneğin rota planlama ve hassas iniş algoritmalarının tasarımı birlikte yürütülebilir. Gantt diyagramı mantığıyla bağımsız işler aynı zaman aralığına yerleştirilmelidir.

## Dersin Toparlaması

Bu derste iki öğrenci grubu TÜBİTAK proje önerisi biçiminde hazırladıkları projeleri sundu. Birinci proje, hareketli bir drone üzerindeki tek kameradan alınan görüntü dizileriyle nesnelerin 3B konumunu tahmin etmeyi; hazır tespit ve takip modellerinin çıktısını GPS ve açı bilgileriyle birlikte sekans tabanlı bir derin öğrenme modeline vermeyi ve sonucu trigonometrik bir manuel algoritmayla karşılaştırmayı önerdi. İkinci proje, kentsel son mil teslimatı için özel kontrol kartlı, ARE yaklaşımıyla rota planlayan ve ArUco işaretçisiyle hassas iniş yapan dört rotorlu bir kargo İHA'sı önerdi.

Dersin asıl kazanımı hocanın geri bildirimleridir: yöntem bölümü seçilen yaklaşımı alternatiflerine karşı gerekçelendirmeli ve mimariyi ayrıntılı göstermeli; risk tablosundaki B planlarının fizibilitesi düşünülmeli; iş-zaman çizelgesinde bağımsız iş paketleri paralel planlanarak süre verimli kullanılmalıdır. Sunumlar sonraki haftada diğer gruplarla sürecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
