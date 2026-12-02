# Ders 1 Genişletilmiş Notu: Veri Madenciliğine Giriş: Tanım, Süreç ve Veri Madenciliği Görevleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

<!-- BELİRSİZ: Ders İngilizce anlatıldı. Altyazının önemli bir kısmı Whisper tarafından anlamsız Türkçe tekrarlara ("bu konuda", "bir örneğin" vb.) dönüşmüş; bu kısımlar nota alınmadı. Not, altyazının okunabilen İngilizce kısımlarına ve slayt karelerine dayanır. -->

## İçindekiler

- 1. Dersin Kapsamı ve Kaynaklar
- 2. Neden Veri Madenciliği?
- 3. Veri Madenciliği Nedir?
- 4. Veri Madenciliği Süreci: Sorudan Bilgiye
- 5. Veri Madenciliği Olmayan İşler ve Disiplinler Arası Yapı
- 6. Veri Madenciliği Görevleri
- 7. Sınıflandırma
- 8. Kümeleme
- 9. Birliktelik Kuralı Keşfi
- 10. Sıralı Örüntü Keşfi
- 11. Regresyon
- 12. Anomali ve Sapma Tespiti
- 13. Karmaşık Ağlar
- 14. Ders Sonundaki Sorular
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Kapsamı ve Kaynaklar

Ders İngilizce anlatıldı; hoca soruların Türkçe de sorulabileceğini ve gerektiğinde iki dilde açıklama yapacağını söyledi. Dersin amacı, veri madenciliğinin temellerini ve temel veri madenciliği yöntemlerini öğretmektir. Dönem boyunca işlenecek konular şöyle sıralandı:

- Veri madenciliği kavramları ve veri ön işleme (data preprocessing)
- Veriyi keşfetme (exploration) ve veri görselleştirme yolları
- İstatistiksel sınıflandırma yöntemleri: Naive Bayes, karar ağaçları ve karar kuralları (decision trees and decision rules)
- Kümeleme ve benzerlik ölçüleri (ekrandan, 00:15:00), hiyerarşik kümeleme
- Sınıflandırma yöntemlerinin değerlendirilmesi (evaluation of classification methods)
- Birliktelik kuralı madenciliği (association rule mining)
- Yapay sinir ağları (artificial neural networks)

Kaynak olarak üç kitap anıldı: Han ve Kamber'in "Data Mining: Concepts and Techniques" kitabı, "Data Mining: Concepts, Models, Methods, and Algorithms" kitabı ve hocanın özellikle önerdiği Tan, Steinbach ve Kumar'ın veri madenciliği kitabı.

> **Ders sonrası not:** Altyazıda ilk kitabın yazarları "Hahn, Kember, and Kaufman" diye geçiyor. "Data Mining: Concepts and Techniques" kitabının yazarları büyük olasılıkla Jiawei Han, Micheline Kamber ve Jian Pei'dir; "Concepts, Models, Methods, and Algorithms" kitabı ise büyük olasılıkla Mehmed Kantardzic'e aittir. Altyazıdaki "Kaufman" adı büyük olasılıkla bu ikinci yazarın bozulmuş hâlidir.

## 2. Neden Veri Madenciliği?

### 2.1 Madencilik bir benzetmedir

Hoca derse "Veri madenciliği nedir, ilk etapta neyi kazıyoruz?" sorusuyla başladı. Buradaki "madencilik" bir benzetmedir: altın ya da gümüş çıkarır gibi fiziksel bir şey yapılmaz, verinin içinden değerli bilgi çıkarılır.

### 2.2 Ticari bakış açısı

Slayttaki "Why Mine Data? Commercial Viewpoint" başlığında şu maddeler vardı (ekrandan, 00:20:00):

- Çok miktarda veri toplanıyor ve depolanıyor (warehoused):
  - Web verisi, e-ticaret
  - Mağaza ve market alışverişleri
  - Banka ve kredi kartı işlemleri
- Bilgisayarlar ucuzladı ve güçlendi.
- Rekabet baskısı güçlü: avantaj sağlamak için daha iyi, kişiselleştirilmiş hizmet sunmak (örneğin müşteri ilişkileri yönetiminde).

Hoca bunu günlük hayattan örneklerle açtı. Bir e-ticaret sitesinde gezinmek, krediye başvurmak ya da ödeme yapmak için bankaya gitmek, hatta marketten domates almak bile veri üretir. Tek tek bakıldığında bu ham veri noktaları anlamlı değildir ya da karar vermek için kullanışlı değildir. Örneğin "Ahmet bugün saat 9.30'da marketten iki kilo domates aldı ve 20 lira ödedi" kaydı tek başına bir şey söylemez. Ama milyonlarca insanın alışverişi bir araya geldiğinde akıllı kararlar verilebilir: müşterilerin ürünü her zaman bulabilmesi için stok nasıl tutulmalı, beş gün içinde kaç domates satılacak ve tedarik zincirinde zamanında gelmesi için ne zaman sipariş verilmeli? Bu kararların hepsi karar verme mekanizmalarına ya da karar destek sistemlerine ihtiyaç duyar.

Piyasada çok sayıda rakip vardır ve hepsi daha çok müşteri kazanmaya, kârını artırmaya çalışır. Konu her zaman kâr ya da müşteri olmak zorunda da değildir; bir devlet kurumu da veriye dayalı kararlar almak ister. <!-- BELİRSİZ: Devlet örneğinin devamı altyazıda bozuk. --> Hocaya göre bütün bu kararlar bir tür veri madenciliği gerektirir ve üniversiteden e-ticaret sitesine, bankadan büyük teknoloji şirketlerine kadar her sektör, veriden yararlanmak için veri madenciliği ve makine öğrenmesi yöntemlerini kullanır. Bu iki terim zaman zaman birbirinin yerine kullanılır.

### 2.3 Bilimsel bakış açısı ve veri büyümesi

Bilimsel tarafta teleskoplar ve sensörler sürekli veri üretir. Veri sürekli artmaktadır ve veri depolarında üstel bir artış vardır; hocanın ifadesiyle her yıl ikiye katlanmaktan fazla büyür. İnsanlar bu veriyi elle inceleyemez. Bu yüzden veri madenciliği teknikleriyle birlikte hesaplama kaynakları da önemlidir; özellikle terabayt ya da petabayt düzeyindeki büyük veri için Amazon Web Services, Microsoft Azure ve Google App Engine gibi bulut sağlayıcıları kullanılır.

## 3. Veri Madenciliği Nedir?

### 3.1 Tanımlar

Slayttaki "What is Data Mining?" başlığı altında iki tanım vardı (ekrandan, 00:25:00):

- Veriden örtük (implicit), önceden bilinmeyen ve potansiyel olarak yararlı bilginin önemsiz olmayan (non-trivial) biçimde çıkarılması.
- Anlamlı örüntüler (meaningful patterns) bulmak için büyük miktarda verinin otomatik ya da yarı otomatik yollarla keşfi ve analizi.

### 3.2 Bilgi keşfi süreci şeması

Aynı slaytta veriden bilgiye giden süreç bir merdiven şemasıyla gösterildi (ekrandan, 00:25:00 ve 00:30:00):

```text
Data
  --(Selection)--> Target Data
  --(Preprocessing)--> Preprocessed Data
  --(Transformation)--> Transformed Data
  --(Data Mining)--> Patterns
  --(Interpretation/Evaluation)--> Knowledge
```

### 3.3 Veri analizi ile veri madenciliği

Bir öğrencinin sorusu üzerine hoca, veri analizi ile veri madenciliğinin aynı şey olmadığını açıkladı.

**Soru:** Veri analizi ile veri madenciliği aynı şey mi? <!-- BELİRSİZ: Soru metni altyazıda yok; hocanın cevabından çıkarıldı. -->
**Cevap:** Aynı şey değildir. Her analiz veri madenciliği içermez, ama veri madenciliği kesinlikle veri analizini içerir. Veri analizi istatistiksel analizi de kapsayabilir. SQL gibi araçlarla veri çekmek de veri analizi sayılabilir, ama veri madenciliği değildir. Veri madenciliği için akıllı yöntemler, örüntüler ya da algoritmalar uygulamak gerekir.

> **Hocanın vurgusu:** Veri analizi her zaman veri madenciliği değildir; veri madenciliği için akıllı yöntem ve algoritma uygulanmalıdır.

Hoca ayrıca veri bilimi (data science) ile veri madenciliğinin çoğu zaman birbirinin yerine kullanıldığını belirtti. Önceleri her şeye veri madenciliği denirken sonra veri bilimi, bazıları da makine öğrenmesi demeye başlamıştır; ama hangi adla anılırsa anılsın süreç büyük ölçüde aynıdır ve hepsi veri güdümlüdür (data driven).

## 4. Veri Madenciliği Süreci: Sorudan Bilgiye

Veri madenciliğinin ilk adımı bir iş sorusu ya da alanla ilgili bir sorudur. Örneğin bir şirket hangi müşterilerin dolandırıcılık yaptığını, hangilerinin normal işlem yaptığını bilmek isteyebilir.

Hoca kredi örneğiyle süreci anlattı. Bir banka, tanımadığı bir kişinin krediyi geri ödeyip ödemeyeceğini bilmek ister. Bu kişiyi tanımaz, ama demografik bilgilerini öğrenebilir: yaşı, kimliği, nereli olduğu, nerede çalıştığı, ne kadar kazandığı, evli olup olmadığı, çocuğu ya da evi olup olmadığı gibi. Ayrıca daha önce kredi almış mevcut müşterileri hakkında da bilgisi vardır ve onların krediyi ödeyip ödemediğini bilir, çünkü bunlar zaten kendi müşterileridir.

Ancak verinin kendisi yeterli değildir. Elde tonlarca farklı veri kaynağı olabilir, ama "bu kişi krediyi öder mi?" sorusunu cevaplamak için verinin bir alt kümesi gerekir: kişinin geliri, evi, evin kira mı kendi mülkü mü olduğu, bir işi ya da arabası olup olmadığı gibi. Buna seçim (selection) denir.

Bazı veri noktaları, aslında matematiksel formülasyon olan algoritmalar tarafından doğrudan kullanılamaz. Bu yüzden ön işleme (preprocessing) yapılır; gerekirse veri dönüştürme (transformation) de uygulanır. Bütün bunlardan sonra karar vermeye hazır olunur, ama bu karar için bir algoritma uygulamak ve hangi algoritmanın kullanılacağına karar vermek gerekir. <!-- BELİRSİZ: Algoritma seçimiyle ilgili devam eden kısım altyazıda bozuk. -->

## 5. Veri Madenciliği Olmayan İşler ve Disiplinler Arası Yapı

### 5.1 Veri madenciliği olmayan işler

Operasyonel işler veri madenciliği değildir. Bir rehberde birinin telefon numarasını aramak ya da örneğin Ahmet'in telefon numarasını, nerede olduğunu, ev adresini sorgulamak veri madenciliği değildir. Arama motorunda bir bilgiyi aramak (hocanın örneğinde Amazon Nehri ile ilgili bir bilgi) da veri madenciliği sayılmaz. <!-- BELİRSİZ: Bu bölümün devamı altyazıda Whisper tekrarlarıyla bozulmuş. -->

### 5.2 Disiplinler arası bir alan

Veri madenciliği kendi başına bağımsız bir alan değildir; istatistik ve matematik dahil bilgisayar biliminin birçok alanından teknik ve yöntem ödünç alan disiplinler arası bir alandır. Yapay zekâ, sözü edilen araç ve algoritmaların hemen hepsini kapsayabilir. Yapay zekâ altında makine öğrenmesi, derin öğrenme ve istatistiksel yöntemler vardır; veri madenciliği bu alt alanlarla büyük ölçüde örtüşür.

## 6. Veri Madenciliği Görevleri

### 6.1 Tahmin ve tanımlama yöntemleri

Veri madenciliği görevleri genellikle iki geniş gruba ayrılır. Slayttaki tanımlar (ekrandan, 00:35:00; slayttaki kaynak: Fayyad vd., "Advances in Knowledge Discovery and Data Mining", 1996):

- **Prediction Methods (tahmin yöntemleri):** Bazı değişkenleri kullanarak diğer değişkenlerin bilinmeyen ya da gelecekteki değerlerini tahmin eder.
- **Description Methods (tanımlama yöntemleri):** Veriyi açıklayan, insanın yorumlayabileceği örüntüler bulur.

Tahmin yöntemleri geçmişte toplanan veriyi kullanarak gelecekteki sonuçlar hakkında tahmin yapar; bu tahmin regresyon da olabilir sınıflandırma da. Hoca tahmin yöntemlerine gözetimli öğrenme (supervised learning) de dendiğini, çünkü geçmiş verinin bir modeli "gözetmek" için kullanıldığını ve bu modelin gelecekte tahmin yaptığını anlattı.

### 6.2 Görev listesi

Görevler beş altı alt gruba ayrılır (ekrandan, 00:40:00):

| Görev | Tür (slayttaki) |
|---|---|
| Classification | Predictive |
| Clustering | Descriptive |
| Association Rule Discovery | Descriptive |
| Sequential Pattern Discovery | Descriptive |
| Regression | Predictive |
| Deviation Detection | Predictive |

İlk geçişte hoca her görevi kısaca tanımladı:

- **Sınıflandırma** tahmin edici bir görevdir: gelecekteki veriler için bir sınıf ya da etiket tahmin eden bir model gözetimli olarak eğitilir.
- **Kümeleme** tanımlayıcıdır: benzer noktalar aynı kümede toplanacak şekilde veri kümelenir ve kümeler veriyi daha iyi tanımlar.
- **Birliktelik kuralı madenciliği** (kural keşfi) de tanımlayıcıdır; hangi veri noktalarının birlikte görüldüğü bulunur.
- **Sıralı örüntü keşfi** sıralı veri türlerine odaklanır. Sıralı veri birçok biçimde olabilir, örneğin zaman serileri. Bugün dünden sonra gelir; bu noktaların yeri değiştirilemez, belirli bir sırası vardır ve dizi bir bütün olarak kullanılır. Doğada bu tür sıralı örüntüler çoktur ve sıraya özel dikkat gerektirir. Kümeleme ve birliktelik kurallarında olduğu gibi burada da örüntüler tanımlayıcı biçimde bulunur.
- **Regresyon** tahmin edici bir görevdir.
- **Anomali tespiti** ile sapma tespiti (deviation detection) aynı şeydir. Anomali tespiti hem gözetimli hem gözetimsiz ele alınabilir; bu yüzden doğrudan sınıflandırma sayılmaz.

> **Ders sonrası not:** Slaytta Deviation Detection "[Predictive]" diye etiketlenmiş; hoca ise bu görevin hem gözetimli hem gözetimsiz yapılabildiğini söyledi. Gözetimsiz hâli tanımlayıcı nitelik taşır.

### 6.3 Sınıflandırma ile regresyon farkı

Hoca iki tahmin görevini karşılaştırdı. Tahmin edilen şey sonsuz sayıda değer alabilen bir sayıysa bu regresyondur. Tahmin sınırlı sayıda etiketten biriyse bu sınıflandırmadır. Örneğin 0 ile 1 arasında bir sayı tahmin ediliyorsa sonsuz sayıda olası değer vardır, bu yüzden bu bir regresyon görevidir.

> **Hocanın vurgusu:** Sınıflandırma ile regresyon arasındaki temel fark şudur: sınıflandırmada tahmin edilen etiketler sonlu bir kümeden gelir; regresyonda sonsuz sayıda seçenek vardır.

## 7. Sınıflandırma

### 7.1 Tanım

Aradan sonra hoca görevleri tek tek ayrıntılandırdı ve en sık kullanılan görevlerden biri olan sınıflandırmayla başladı. Slayttaki tanım (ekrandan, 01:00:00):

- Bir kayıt koleksiyonu (eğitim kümesi, training set) verilir. Her kayıt bir öznitelik (attribute) kümesi içerir; özniteliklerden biri sınıftır (class).
- Sınıf özniteliği için, diğer özniteliklerin değerlerinin bir fonksiyonu olarak bir model bulunur.
- Amaç: daha önce görülmemiş (previously unseen) kayıtlara mümkün olduğunca doğru bir sınıf atamak.
  - Modelin doğruluğunu belirlemek için bir test kümesi (test set) kullanılır. Genellikle verilen veri kümesi eğitim ve test kümelerine ayrılır; eğitim kümesi modeli kurmak, test kümesi modeli doğrulamak için kullanılır.

Hoca yöntemi şöyle özetledi: zaman içinde toplanmış geçmiş bir veri kümesi ve tahmin edilmek istenen bir sınıf vardır. Bu sınıf ikili (binary) olabilir ya da çok sınıflı olabilir; yani yalnız evet/hayır olmak zorunda değildir. Sınıf özniteliği bağımlı özniteliktir ve sınıf olmayan özniteliklere göre tahmin edilir. Kurulan model yeterince doğruysa kullanılır; değilse atılır ve yeni bir modelle baştan başlanır.

### 7.2 Uygulama: doğrudan pazarlama

Şirketler ve kurumlar, belirli bir cep telefonunu alıp almayacağınızı ya da size gönderdikleri kupon e-postasını açıp tıklayıp tıklamayacağınızı, teklifi kabul edip ürünü (telefon, ayakkabı vb.) satın alıp almayacağınızı bilmek ister. Bu bir sınıflandırma görevidir. <!-- BELİRSİZ: Bu uygulamanın slayttaki ayrıntıları altyazıda bozuk ve karesi yok. -->

### 7.3 Uygulama: dolandırıcılık tespiti

Bir kredi kartı işleminin dolandırıcılık olup olmadığını tahmin etmek de sınıflandırma açısından ele alınabilir, çünkü şirketin elinde daha önceki dolandırıcılık örnekleri vardır.

Bu uygulamada dikkat edilmesi gereken bir nokta vardır: kullanılacak veri kümesi dengesizdir (imbalanced). Dolandırıcılık vakalarının oranı normal işlemlere göre çok daha düşüktür; insanların büyük çoğunluğu kartını normal işlemler için kullanır.

> **Hocanın vurgusu:** Sınıflandırma görevlerinde dengesizlik (imbalance) problemleri olabilir; dolandırıcılık verisi bunun tipik örneğidir.

### 7.4 Uygulama: müşteri kaybı (churn)

Slayttaki "Classification: Application 3" (ekrandan, 01:05:00; slayttaki kaynak: Berry ve Linoff, "Data Mining Techniques", 1997):

- **Customer Attrition/Churn**
  - Amaç: bir müşterinin bir rakibe kaybedilip kaybedilmeyeceğini tahmin etmek.
  - Yaklaşım:
    - Geçmiş ve mevcut her müşteriyle yapılan işlemlerin ayrıntılı kaydını kullanarak öznitelikler bulmak (müşterinin ne sıklıkla aradığı, nereyi aradığı, günün hangi saatinde en çok aradığı, mali durumu, medeni durumu vb.).
    - Müşterileri sadık (loyal) ya da sadık olmayan (disloyal) diye etiketlemek.
    - Sadakat için bir model bulmak.

Hoca bunu öğrencilerin de yaşamış olabileceği bir durumla açıkladı: sözleşmeniz bitmeden önce şirketler genellikle sözleşmeyi uzatmanız için sizinle iletişime geçer. Televizyon, mobil hat ya da dijital yayın abonelikleri buna örnektir. Churn tahmininde amaç hizmeti bırakma olasılığı yüksek olanları önceden bulup elde tutmaktır, çünkü mevcut müşterilerle hizmete devam etmek yeni müşteri bulmaktan çok daha kolaydır.

### 7.5 Uygulama: gökyüzü taraması

Gökyüzü tarama görüntülerinde (sky survey images) görüntü bölütleri kullanılarak öznitelikler oluşturulur ve bu özniteliklere göre nesnenin yıldız mı, galaksi mi, bulutsu mu ya da başka bir uzay yapısı mı olduğuna karar verilir. Benzer bir bilimsel örnekte bir yıldızın ya da galaksinin oluşum evresi belirlenir: erken evre (yeni oluşuyor), orta evre (gelişmiş) ya da geç evre (dağılıyor olabilir). Bunların hepsi sınıflandırma görevidir.

### 7.6 Ortak yöntem

Bütün bu örneklerde yöntem aynıdır. Geçmiş veri toplanır ve sınıf genellikle elle etiketlenir, çünkü alanı bilmek gerekir. Modeller alanı kendi kendine öğrenemez; bu yüzden etiketlerin elle girildiği gözetimli yöntemler kullanılır. Etiketlerle veri madenciliği modelleri geliştirilir ve bu modeller geçmiş veriyi kullanarak gelecekteki durumları tahmin eder.

## 8. Kümeleme

### 8.1 Tanım

Kümelemede etiketleme süreci yoktur. Yalnız veri ve benzerlik için tanımlanmış bir ölçü kümesi vardır. Slayttaki tanım (ekrandan, 01:10:00):

- Her biri bir öznitelik kümesine sahip veri noktaları ve aralarında bir benzerlik ölçüsü verildiğinde, şu özellikte kümeler bulunur:
  - Bir kümedeki veri noktaları birbirine daha benzerdir.
  - Ayrı kümelerdeki veri noktaları birbirine daha az benzerdir.
- Benzerlik ölçüleri (Similarity Measures):
  - Öznitelikler sürekliyse Öklid uzaklığı (Euclidean distance).
  - Probleme özgü diğer ölçüler.

Hoca, kümelemenin küme içindeki öğeler arasındaki uzaklığı en aza indirmeye, kümeler arasındaki uzaklığı ise en çoğa çıkarmaya yardım eden bir ölçü bulmaya çalıştığını vurguladı: kümeler arası uzaklık büyük, küme içi uzaklık küçük olmalıdır.

### 8.2 Uygulama: pazar bölümleme

Nesneleri müşteriler gibi düşünebiliriz. Bir kurum hangi müşteri gruplarına hizmet verdiğini bilmek ister: bazıları daha çok harcama yapma eğiliminde olan "premium" müşterilerdir, bazıları daha ekonomik davranır. Hangi müşterilerin belirli bir ürünü alma olasılığının daha yüksek olduğu bilinirse ürün o hedef bölüme sunulabilir. Bu yüzden bölümleme (segmentation) karar vermek için kritiktir.

### 8.3 Uygulama: doküman kümeleme

Sık kullanılan bir başka örnek doküman kümelemedir. Bir haber sitesinde her gün çok sayıda haber yayımlanır; bunların ekonomi, siyaset ya da spor gibi hangi kategoriye ait olduğu, makaleler arasındaki benzerliğe göre gruplanarak bulunur.

### 8.4 Uygulama: hisse senetleri

Bazı hisse senetleri benzer davranır; bu, sektörlerinden ya da hisseyi alan yatırımcılardan kaynaklanabilir. Birlikte yükselip düşen ya da sabit kalan hisseler bir benzerlik ölçüsü ve kümeleme algoritmalarıyla aynı grupta toplanabilir.

## 9. Birliktelik Kuralı Keşfi

### 9.1 Tanım ve örnek

Birliktelik kuralı keşfi (rule mining), birlikte görülen ürünleri ya da öğeleri bulur. Slayttaki tanım ve örnek (ekrandan, 01:15:00):

- Her biri belirli bir koleksiyondan bazı öğeler içeren bir kayıt kümesi verildiğinde, bir öğenin varlığını diğer öğelerin varlığına göre tahmin edecek bağımlılık kuralları (dependency rules) üretilir.

| TID | Items |
|---|---|
| 1 | Bread, Coke, Milk |
| 2 | Beer, Bread |
| 3 | Beer, Coke, Diaper, Milk |
| 4 | Beer, Bread, Diaper, Milk |
| 5 | Coke, Diaper, Milk |

Bulunan kurallar (Rules Discovered):

- {Milk} → {Coke}
- {Diaper, Milk} → {Beer}

Bu derste kuralların destek ve güven değerleri hesaplanmadı; bu ölçüler dönemin ilerleyen konusudur. Hesap, Örnek Sorular bölümünde "derste verilmedi" diye verilmiştir.

### 9.2 Uygulamalar

Birliktelik kuralları perakendeye özgü değildir, her alanda kullanılabilir; örneğin bir kredi kartı ile belirli bir yatırım ürününün birlikte alınması. <!-- BELİRSİZ: Bu bölümün başındaki örnek altyazıda bozuk. --> Hoca raf yönetiminin (shelf management) çok önemli olduğunu ve bu kuralları kullandığını hatırlattı. Bir başka yararlı uygulama envanter yönetimidir: hangi ürünlerin ya da parçaların birlikte satıldığı bilinirse bunlar birlikte tedarik edilebilir.

## 10. Sıralı Örüntü Keşfi

Sıralı örüntü keşfi, belirli olayların sırasına dayalı kurallar türetir. Örneğin A ve B görülür ve bunu C izlerse, ardından D ve E'nin de geleceği bilinir.

Sıralı örüntüler İngilizce, Türkçe gibi doğal dillere de uygulanabilir: belirli bir ifadeden sonra hangi harflerin geleceği tahmin edilebilir. Birliktelik kurallarındaki gibi öğelere de uygulanabilir: hocanın örneğinde "Introduction to Visual C" kitabını alan ve ardından "C++ Primer" alanların "Perl for Dummies" alma olasılığı daha yüksektir. Bu bir tahmin görevi olarak da kullanılabilir. Başka bir örnek bir alarm zinciridir: invertör problemi, aşırı hat akımı ve doğrultucu alarmı birlikte görülürse ardından yangın alarmı gelir, çünkü bu durum yangını başlatır.

## 11. Regresyon

Regresyon gözetimli bir tekniktir. Slayttaki tanım (ekrandan, 01:20:00):

- Doğrusal ya da doğrusal olmayan bir bağımlılık modeli varsayarak, sürekli değerli bir değişkenin değerini diğer değişkenlerin değerlerine göre tahmin etmek.
- İstatistik ve sinir ağları alanlarında çok çalışılmıştır.
- Örnekler:
  - Reklam harcamasına göre yeni bir ürünün satış miktarını tahmin etmek.
  - Rüzgâr hızını sıcaklık, nem, hava basıncı vb. değişkenlerin fonksiyonu olarak tahmin etmek.
  - Borsa endekslerinin zaman serisi tahmini.

Hoca regresyon ile sınıflandırma arasındaki tek farkın, regresyonda tahmin sonucu olarak seçilebilecek sonsuz sayıda seçenek, sınıflandırmada ise sonlu bir etiket kümesi olması olduğunu bir kez daha tekrarladı.

## 12. Anomali ve Sapma Tespiti

Anomali tespiti hem gözetimli hem gözetimsiz yapılabilir. Gözetimli örnekte, sınıflandırma kısmında anlatıldığı gibi, dolandırıcılık olan ve olmayan önceki örnekler bilinir; bir model eğitilir ve gelecekteki işlemin dolandırıcılık olup olmadığı tahmin edilir.

Diğer yaklaşımda etiketler bilinmediği için kararlar gözetimsiz olarak türetilir. Bu durumda beklenen normal davranışa göre sapma ya da anomali aranır: normal davranış üzerinden bir model eğitilir ve model, normal diye tanımlanan kayıtlara göre olağan dışı davranışı tespit eder. Ağa sızma (network intrusion) buna örnektir: sistemi ele geçirmeye çalışan birinin yaptığı işlemler büyük olasılıkla normal kullanıcıların davranışından farklıdır. Kayıtlar (log) incelenir ve normal davranıştan sapan bir durum olursa olası sızmaları tespit etmek için alarm üretilir. Toplanan sensör verilerinde beklenmedik bir davranışın ortaya çıkması da aynı biçimde gözetimsiz olarak yakalanabilir.

## 13. Karmaşık Ağlar

### 13.1 Çizge verisi

Şimdiye kadar anlatılan uygulamalar dışında başka bir veri biçimi daha vardır: ağlar ya da çizgeler (graph). Özellikle sosyal ağlarda (arkadaşlıklar, takip edilen hesaplar, profesyonel ağlar) bu yapılar sürekli karşımıza çıkar. Çizge verisi ağaç yapısında değildir, iki yönlüdür; herhangi bir düğüm herhangi bir düğüme bağlanabilen karmaşık bir yapıdır ve işlenmesi zordur. Hocaya göre bu verilere de veri madenciliği uygulanabilir: milyarlarca düğüm içeren karmaşık ağlarda bile örüntüler vardır; bunları yakalamak önemsiz değildir ve çok zor olabilir.

### 13.2 Küçük dünya

Slayttaki tanım (ekrandan, 01:25:00): "Complex networks are large networks where local behavior generates non-trivial global features." Yani karmaşık ağlar, yerel davranışın önemsiz olmayan küresel özellikler ürettiği büyük ağlardır. Slaytta A düğümünden B düğümüne altı adımda ulaşılan bir ağ çizimi ile Kevin Bacon ve Stanley Milgram'ın (1933-1984, "The man who shocked the world") fotoğrafları vardı.

İlginç bulgu şudur: dünyadaki hemen herkese ulaşılabilir. Örneğin bir öğrenci ile ünlü bir devlet adamı arasında üç dört derecelik bağlantı olabilir. Milgram, ortalama olarak gezegendeki herhangi bir kişiye ulaşmak için yalnız altı derecelik ayrım (six degrees of separation) gerektiğini söylemiştir. Bu, milyarlarca insan içeren bir ağın bile çok bağlantılı olduğunu gösterir; çünkü bazı insanların çok, bazılarının az bağlantısı vardır.

> **Ders sonrası not:** Altyazıda ad "Stan Mikram" diye geçiyor; slayttaki doğru ad Stanley Milgram'dır (ekrandan, 01:25:00).

Hoca öğrencilere slayttaki adamın kim olduğunu sordu (aşağıda Örnek Sorular'da). Bu kişi Kevin Bacon'dır. İlginç olan, bu oyuncunun Brad Pitt ya da Jim Carrey kadar ünlü olmamasına rağmen Hollywood'da hepsinin toplamından daha çok bağlantısı olmasıdır. Profesyonel ağlarda da iki bağlantı uzaklıktaki birine, aradaki bağlantılar üzerinden ulaşılabilir.

### 13.3 Ortaya çıkma (emergence)

Slayttaki maddeler (ekrandan, 01:30:00):

- Toplu bir sistem, parçalarının toplamına eşdeğer değildir. "İnsanların eylemleri, niyetlerinin parçası olmayan sonuçlara katkıda bulunabilir." (Adam Smith, "The Wealth of Nations", 1776)
- Yerel kurallar ortaya çıkan (emergent) küresel davranış üretebilir. Örneğin arz ile talep arasındaki küresel eşleşme.
- Sistemlerde yerel açıklamadan kaçan, ortaya çıkan davranışlar vardır. "More is different" (Phillip Anderson, "More is Different", Science 177:393-396, 1972).

Hoca bunu tedarik zinciriyle açıkladı: farklı tedarikçiler ve onların kullandığı başka tedarikçiler bir araya gelerek ürünü oluşturur. Tek tek her parçanın bir değeri vardır, ama hepsi bir araya geldiğinde sistem bir bütün olarak düzgün çalışır ve çok daha anlamlı hâle gelir. Benzer biçimde 2008'de büyük bir Amerikan finans kurumunun (Lehman Brothers) çöküşünün finans sisteminde domino etkisi yarattığı örneği verildi. <!-- BELİRSİZ: Finans krizi örneğinin ayrıntıları altyazıda bozuk. -->

### 13.4 Ağ örnekleri ve biyolojik ağlar

Ağlarda her bireyin başka bireylerle bağlantıları vardır, ama bazı düğümler diğerlerinden daha önemli ya da diğerleri üzerinde daha etkilidir. Hoca kutsal kitaptaki kişilerin bağlantılarını gösteren bir ağ örneği gösterdi: bazı kişiler çok sık geçer ve daha etkilidir. İlginç olan, bu insan ağının sağ taraftaki protein ağına çok benzemesidir; enzimler ve proteinler de benzer yapılar oluşturur. Karmaşık bilgisayar ağları ve internetin kendisi de benzer yapıya sahiptir.

Slayttaki "Cellular systems and biological networks" maddeleri (ekrandan, 01:35:00):

- Hücresel sistemler çok dinamiktir ve çevresel uyaranlara duyarlıdır.
- Biyolojik ağlar:
  - Düzenleyici ağlar (regulatory networks)
  - Metabolik ağlar (metabolic networks)
  - Protein-protein etkileşim ağları (protein-protein interaction networks)
- Mevcut çalışmalar biyolojik ağın topolojik özelliklerine odaklanır; bu, karmaşık ağ çalışmalarındaki ilerlemeyle paralel gider.

Hoca ilaç-ilaç etkileşimlerini de bu listeye ekledi. Bu dinamik ilişkileri ve etkileşimleri bilmek önemlidir, çünkü belirli bir hastalığın tedavisinde hangi proteinlerin rol oynayabileceği ya da hangi ilacın kullanılabileceği bu yolla keşfedilebilir.

### 13.5 Kuvvet yasası

Karmaşık ağlarda kuvvet yasası (power law) geçerlidir. İnternette çok sayıda web sitesinin çok az bağlantısı (gelen linki) varken, çok az sayıda web sayfasının çok sayıda bağlantısı vardır. Sosyal medyada da milyonlarca takipçisi olan çok az sayıda etkili kişi, buna karşılık yalnız birkaç takipçisi (örneğin 100 kadar) olan milyonlarca kişi vardır. Slaytta (slayt listesinde "Complex Networks (Power-law)") bu dağılım grafiklerle gösterildi. <!-- BELİRSİZ: Hocanın log ölçekli grafik üzerindeki açıklaması altyazıda bozuk; slaytın kendisi okunabilir karede yok. -->

Veri madenciliği bu ağlarda daha çok bağlantılı ya da etkili düğümleri bulmak ister; bunlar proteinler, etkileyiciler (influencer) ya da web siteleri olabilir. Slayt listesinde ayrıca "Complex Networks – Clustering" başlığı görünüyordu; hoca bunların da ağlarda veri madenciliğinin bir parçası olduğunu söyledi (ekrandan, 01:40:00).

### 13.6 Ağ motifleri

Dersin son slaytı (ekrandan, 01:40:00):

- Ağ motifleri (Network Motifs, Uri Alon)
  - Diğerlerinden daha sık görülen alt çizge örüntüleri var mı?
- 3 düğümlü 13 olası yönlü bağlı çizge (slaytta 1'den 13'e numaralanmış çizimler).
- Bu alt çizgelerden herhangi biri karmaşık bir ağ için özel bir anlam taşıyor mu?

> **Ek bilgi (derste anlatılmadı):** Üç düğümlü yönlü bir çizgede düğümler etiketsiz sayıldığında, birbirine eşbiçimli (isomorphic) olmayan ve zayıf bağlı 13 farklı çizge vardır. Ağ motifi analizi, bu alt çizgelerin gerçek bir ağda rastgele ağlara göre beklenenden anlamlı ölçüde daha sık görülüp görülmediğini inceler; sık görülen motifler (örneğin ileri beslemeli döngü) ağın işleviyle ilişkilendirilir.

## 14. Ders Sonundaki Sorular

**Soru:** Karmaşık ağlar konusu derste ayrıntılı işlenecek mi?
**Cevap:** Hayır. İşlenecek çok konu olduğu için bu konuya ayrıntılı girilmeyecek; hoca konuyu yalnız böyle bir alanın var olduğunu göstermek için tanıttı. Bu konu genellikle yüksek lisans ya da doktora düzeyindeki ileri derslerde ele alınır; bitirme projesi ya da yüksek lisans tezi konusu da olabilir.

**Soru:** Projede Python mı kullanılacak?
**Cevap:** Proje için Python önerilir, ama tek seçenek değildir. Scala, R ya da Java tercih edilirse onlar da kullanılabilir.

> **Ders sonrası not:** Altyazıda dil adı "Kala" diye geçiyor; büyük olasılıkla Scala kastedilmiştir.

**Soru:** Sıralı örüntüler ve zaman serileri işlenecek mi? <!-- BELİRSİZ: Sorunun tam metni altyazıda yok. -->
**Cevap:** Anomali tespitine değinilecek, ama sıralı örüntülere ya da zaman serilerine bu derste büyük olasılıkla zaman kalmayacak.

## Örnek Sorular

**1. (ekrandan, 00:35:00 - 00:40:00)** Veri madenciliği görevlerini tahmin edici (predictive) ve tanımlayıcı (descriptive) olarak sınıflandırın.

> **Çözüm (derste verildi, slayttan):** Tahmin edici: sınıflandırma, regresyon, sapma tespiti. Tanımlayıcı: kümeleme, birliktelik kuralı keşfi, sıralı örüntü keşfi. Hoca sapma (anomali) tespitinin hem gözetimli hem gözetimsiz yapılabileceğini ekledi.

**2. (derste sözlü, 00:39:42 - 00:40:06)** Sınıflandırma ile regresyon arasındaki temel fark nedir?

> **Çözüm (derste verildi):** Sınıflandırmada tahmin edilen etiketler sonlu bir kümeden gelir. Regresyonda tahmin sonsuz sayıda değer alabilir; örneğin 0 ile 1 arasında bir sayı tahmin etmek regresyondur.

**3. (ekrandan, 01:15:00)** Aşağıdaki işlem tablosundan {Milk} → {Coke} ve {Diaper, Milk} → {Beer} kuralları bulunmuştur.

| TID | Items |
|---|---|
| 1 | Bread, Coke, Milk |
| 2 | Beer, Bread |
| 3 | Beer, Coke, Diaper, Milk |
| 4 | Beer, Bread, Diaper, Milk |
| 5 | Coke, Diaper, Milk |

Bu kuralların destek (support) ve güven (confidence) değerleri nedir?

> **Çözüm (derste verilmedi):** Destek $s(X \rightarrow Y) = \dfrac{\sigma(X \cup Y)}{N}$, güven $c(X \rightarrow Y) = \dfrac{\sigma(X \cup Y)}{\sigma(X)}$ ile hesaplanır; burada $N = 5$.
>
> - {Milk} → {Coke}: Milk 1, 3, 4, 5 numaralı işlemlerde var, $\sigma(\{Milk\}) = 4$. Milk ve Coke birlikte 1, 3, 5 numaralı işlemlerde var, $\sigma = 3$. Destek $3/5 = 0{,}6$, güven $3/4 = 0{,}75$.
> - {Diaper, Milk} → {Beer}: Diaper ve Milk birlikte 3, 4, 5 numaralı işlemlerde var, $\sigma = 3$. Üçü birlikte 3 ve 4 numaralı işlemlerde var, $\sigma = 2$. Destek $2/5 = 0{,}4$, güven $2/3 \approx 0{,}67$.
>
> Değerler python ile kontrol edildi.

**4. (derste sözlü, 01:26:32 - 01:27:33)** Slayttaki adam kim ve karmaşık ağlar açısından neden ilginç?

> **Çözüm (derste verildi):** Bu kişi oyuncu Kevin Bacon'dır. Brad Pitt ya da Jim Carrey kadar ünlü olmamasına rağmen Hollywood'da hepsinin toplamından daha çok bağlantısı vardır; küçük dünya ve altı derecelik ayrım fikrinin bilinen bir örneğidir.

**5. (ekrandan, 01:40:00)** Ağ motifleri: diğerlerinden daha sık görülen alt çizge örüntüleri var mı? 3 düğümlü 13 olası yönlü bağlı çizgeden herhangi biri karmaşık bir ağ için özel bir anlam taşıyor mu?

> **Çözüm (derste verilmedi):** Derste soru yalnız düşündürmek için soruldu ve cevaplanmadı. Genel yaklaşım, gerçek ağdaki her motifin sayısını aynı derece dağılımına sahip rastgele ağlardaki sayıyla karşılaştırmaktır; anlamlı ölçüde sık görülen alt çizgeler ağ motifi kabul edilir ve ağın işleviyle (örneğin gen düzenleme ağlarında ileri beslemeli döngü) ilişkilendirilir.

## Dersin Toparlaması

Bu ilk derste veri madenciliğinin ne olduğu, neden gerektiği ve hangi görevlerden oluştuğu genel hatlarıyla anlatıldı. Veri madenciliği, büyük miktardaki veriden örtük, önceden bilinmeyen ve yararlı bilginin önemsiz olmayan biçimde çıkarılmasıdır; bir iş sorusuyla başlar ve seçim, ön işleme, dönüştürme, madencilik ve yorumlama adımlarıyla bilgiye ulaşır. Görevler tahmin edici (sınıflandırma, regresyon, sapma tespiti) ve tanımlayıcı (kümeleme, birliktelik kuralları, sıralı örüntüler) olarak ikiye ayrılır. Her görev için müşteri kaybı, dolandırıcılık, pazar bölümleme, doküman kümeleme ve market sepeti gibi uygulamalar verildi. Son olarak karmaşık ağlar, küçük dünya, ortaya çıkma, kuvvet yasası ve ağ motifleri tanıtıldı.

Hoca sonraki derslerde bugün anılan konuların daha ayrıntılı ele alınacağını ve sınıflandırma, kümeleme ve birliktelik kuralı madenciliği gibi görevlerin her biri için belirli algoritmaların işleneceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
