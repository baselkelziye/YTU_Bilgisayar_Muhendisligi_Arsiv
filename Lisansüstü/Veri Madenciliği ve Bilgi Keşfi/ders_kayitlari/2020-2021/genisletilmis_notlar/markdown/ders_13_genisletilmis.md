# Ders 13 Genişletilmiş Notu: Öğrenci Proje Sunumları II: Veri Madenciliği Uygulamaları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun yapısı
- 2. Ayrık dizilerde anomali tespiti
- 3. Belirsiz sensör verisinde yörünge madenciliği
- 4. K-means için entropi tabanlı başlangıç ve en uygun küme sayısı
- 5. Derin öğrenmeyle nesne tespiti
- 6. Havadan alınan radyo işaretlerinin derin öğrenmeyle sınıflandırılması
- 7. IoT sistemlerinde aykırı veri tespiti: özyinelemeli PCA
- 8. Kronik böbrek hastalığı aşamalarının tahmini
- 9. Suç tespiti ve suçlu kimliği belirleme
- Örnek Sorular

## 1. Oturumun Yapısı

Bu ders, dönem sonundaki proje sunumu haftalarının ikincisidir. Her öğrenci veri madenciliğiyle ilgili bir makaleyi yaklaşık 15 dakikada tanıttı; bazıları makaledeki yöntemi açık bir veri kümesinde kendisi de denedi. Oturumda sekiz sunum yapıldı. Hoca her sunumdan sonra veri kümesinin erişilebilirliği, karşılaştırmanın adil olup olmadığı ve değerlendirme düzeni üzerine sorular sordu ve öneriler verdi.

Sunumların konuları, dönem boyunca görülen konuların uygulamalarıdır: aykırı değer ve anomali tespiti (ayrık diziler, IoT sensörleri), birliktelik kurallarına benzeyen sık örüntü madenciliği (yörüngeler), kümeleme (K-means başlangıcı, suç verisi), boyut indirgeme (PCA), sınıflandırma (SVM, sinir ağları, kNN) ve derin öğrenme (nesne tespiti, radyo işareti sınıflandırma).

## 2. Ayrık Dizilerde Anomali Tespiti

### 2.1 Dizi türleri

Diziler iki gruba ayrılır (ekrandan, 00:05:00):

- **Sürekli dizi (ayrık zamanlı):** Zamana bağlıdır, veri zamanda periyodik örneklenir. Zaman serisi olarak da bilinir. Örnek: bir ürünün aylık satış miktarı.
- **Ayrık dizi:** Elemanlar sıralıdır ama zamanda periyodik olmak zorunda değildir. Örnek: bir yazıdaki kelimeler. Sıralı oldukları sürece zamana bağlı diziler de bu kapsamda incelenebilir.

Anomaliyi anlamak için verilen örnekte bir kullanıcının bir web sitesine ya da uygulamaya bağlanıp sırayla yaptığı işlemler gösterildi. İlk dört satır normal kullanıcı davranışıdır; son satırda kullanıcı sürekli giriş ekranına gidip şifre denemektedir. Tespit edilmek istenen budur: bir dizinin bütün olarak ya da bir parçasıyla olağandışı olması.

### 2.2 Uygulama alanları

- **İşletim sistemi çağrıları ve kullanıcı komutları:** uygulama yükleme, dosya silme gibi komutlar; bunları bilgisayara bulaşmaya çalışan bir virüs ya da uzaktan bağlanan kötü niyetli biri gönderiyor olabilir.
- **DNA dizileri:** bir virüsün gen diziliminin önceki hâline göre değişip değişmediğine (mutasyon) bakılabilir. Kanser gibi DNA bozulmasından kaynaklanan hastalıklarda hücrelerdeki DNA'nın anormal olup olmadığı incelenebilir.
- **Operasyonel sistemlerde sensörler:** uçak, uzay aracı ve giderek akıllanan araçlarda arıza ya da kaza tespiti.
- **Çevrim içi bankacılık:** müşterinin son davranışlarında düzensizlik; örneğin hep tek tek ürün alan birinin toplu alışverişe başlaması.
- **Web sitelerinde tıklama dizileri:** kullanıcının normal davranıştan sapması.

### 2.3 Üç yaklaşım

1. **Diziye dayalı:** dizi bütün olarak ele alınır ve bir dizi kümesiyle karşılaştırılır.
2. **Bitişik alt diziye dayalı:** dizinin bir parçası dizinin geri kalanıyla karşılaştırılır.
3. **Kalıp (örüntü) frekansına dayalı:** dizi üzerinde bir sorgu yapılır, sorgu sonucuna göre anomali skoru verilir.

### 2.4 Diziye dayalı tespit ve nLCS

Bu yaklaşımda test dizileri bir dizi veritabanıyla karşılaştırılarak anormal diziler bulunur (ekrandan, 00:10:00). Yarı gözetimli ya da gözetimsiz yapılabilir; yaygın yöntemler kNN, kümeleme ve nLCS'dir. Sunumda daha az bilinen nLCS anlatıldı.

nLCS, normalleştirilmiş en uzun ortak alt dizi (longest common subsequence) benzerliğidir. İki dizi $S_i$ ve $S_j$ için önce en uzun ortak alt dizinin uzunluğu bulunur, sonra iki dizinin uzunluklarının çarpımının kareköküne bölünür:

$$nLCS(S_i, S_j) = \frac{|LCS(S_i, S_j)|}{\sqrt{|S_i|\,|S_j|}}$$

İki dizi tamamen aynıysa sonuç 1 olur; değer 0'a yaklaştıkça diziler birbirinden farklılaşır. Sınıflandırmada test dizisinin normal dizilere mi anormal dizilere mi daha çok benzediğine bakılır ve hangisine daha yakınsa o sınıfa atanır.

> **Ek bilgi (derste anlatılmadı):** Alt dizi (subsequence) elemanların sırasını koruyan ama bitişik olmak zorunda olmayan bir seçimdir; bu yüzden iki dizi arasına başka elemanlar girse de ortak sıra yakalanır. LCS uzunluğu dinamik programlamayla $O(|S_i||S_j|)$ sürede bulunur.

### 2.5 Bitişik alt diziye dayalı tespit ve CDM

Burada dizi kendisiyle karşılaştırıldığı için dizinin uzun olması gerekir. Uzun süreli faaliyetler için uygundur: örneğin bir kullanıcının bin işleminden 3-4 tanesi kredi kartı sahtekârlığına işaret edebilir.

Örnek teknik CDM'dir (ekrandan, 00:15:00):

$$CDM(w_i, t') = \frac{C(w_i, t')}{C(w_i) + C(t')}$$

Burada $C$ herhangi bir sıkıştırma algoritmasını temsil eder. Önce algoritma dizinin tamamına uygulanır (pay), sonra seçilen alt dizi $w_i$'ye ve dizinin geri kalanı $t'$'ye ayrı ayrı uygulanıp toplanır (payda).

**Sayısal örnek (ekrandan, 00:15:00).** Anlaşılır olsun diye sıkıştırma algoritması yerine ortalama alındı.

- Verilen: $A = [1,2,1,2,\dots,10,11,10,11]$, uzunluk $L = 1000$. İlk 996 elemanın ortalaması 1,5, son 4 elemanın ($10, 11, 10, 11$) ortalaması 10,5 kabul edildi.
- Bütün dizinin ortalaması: $(996 \cdot 1{,}5 + 4 \cdot 10{,}5)/1000 = (1494 + 42)/1000 = 1{,}536$ (ara adım eklendi).
- Normal bir parça $X = [1,2,1,2]$: parçanın ortalaması 1,5; geri kalanın ortalaması yaklaşık 1,536. Sonuç $1{,}536/(1{,}5 + 1{,}536) \approx 0{,}506$.
- Anormal parça $Y = [10,11,10,11]$: parçanın ortalaması 10,5; geri kalanın ortalaması 1,5. Sonuç $1{,}536/(10{,}5 + 1{,}5) = 0{,}128$.

Parça dizinin geri kalanına tamamen uyumluysa sonuç $\bar{x}/(\bar{x} + \bar{x}) = 1/2$ çıkar. $X$ için değer 0,5'e çok yakındır, yani parça diziyle uyumludur. $Y$ için değer 0'a çok yakın çıktığından bu parça anormal kabul edilebilir. Hangi değerden sonra anormal sayılacağı bir eşikle (offset) belirlenir ve başarı için denenerek seçilmelidir.

> **Ders sonrası not:** Slaytta $X$ için sonuç 0,505 yazıyor; $1{,}536/3{,}036 = 0{,}50593$ olduğundan yuvarlanmış değer 0,506'dır. Sonuç yorumu değişmez.

### 2.6 Kalıp frekansına dayalı tespit

Diziye bir sorgu (kalıp) uygulanır ve sonuca göre anomali skoru çıkarılır. Adımlar:

1. Öğrenme aşamasında elimizdeki örnek kümesinin her dizisinde kalıbın kaç kez geçtiği bulunur, dizi uzunluğuna bölünür; bu frekanslar toplanıp dizi sayısına bölünerek ortalama kalıp frekansı elde edilir.
2. Test dizisinde kalıbın kaç kez geçtiği bulunup dizinin uzunluğuna bölünür.
3. Test frekansı ile ortalama frekansın farkının mutlak değeri alınır.
4. Değer 0'a yakınsa dizi genel ortalamayla uyumludur; belirlenen eşiği aşıyorsa dizi anormal sayılır.

<!-- BELİRSİZ: Bu bölümün formülleri slaytta gösterildi ama o anın karesi yok; adımlar altyazıdan kuruldu. -->

**Soru:** Çalışmayla ilgili bir veri kümesi bulunup uygulama yapıldı mı, kullanılabilecek açık veri var mı? **Cevap:** Açık veri kümeleri var, ancak henüz uygulama yapılmadı. Hoca, çalışma geliştirilirse ilginç bir sonuç çıkabileceğini söyledi.

## 3. Belirsiz Sensör Verisinde Yörünge Madenciliği

### 3.1 Problem

Akıllı şehirler ve IoT cihazları günlük hayatın parçası oldu; bu cihazlardan gelen verinin madenciliği onları etkin kullanmanın yoludur. Bu makale, IoT'den gelen mobil konum verisinde yörünge (trajectory) madenciliğinin nasıl yapılacağını ele alır.

Literatürdeki çalışmalarda her bir sensörün verisi deterministtir, ama bir örnekleme anında bütün sensörlerden gelen veri belirsizdir. Örneğin bir kişinin bir yerde bulunduğunu beş sensör algılarken biri algılamayabilir. Önceki çalışmalar bu belirsiz veriden güven aralıklarıyla yine deterministik yörüngeler çıkarmaya çalışmıştır. Bu makalenin yeniliği, yörüngeleri olasılıksal olarak çıkarmasıdır. İlginç yörüngeler bulunurken dinamik programlama kullanılır.

### 3.2 Yöntem

Yöntem iki aşamalıdır: önce olasılıksal olaylar çıkarılır, sonra yörünge madenciliği yapılır. Yörünge madenciliği problemi, bir veritabanındaki en ilginç belirsiz yörüngelerin bulunmasıdır (ekrandan, 00:25:00). IoT'den gelen hatalı veriler önce temizlenir. Sonra olaylar arasında dört örüntü aranır:

1. **Birliktelik örüntüsü:** hangi nesneler birlikte hareket ediyor.
2. **Ortak yol örüntüsü:** en çok kullanılan yörüngeler.
3. **Grup örüntüsü:** grup hareketlerinin eğilimleri.
4. **Rutin örüntü:** rutin hareketler; örneğin hafta içi evden işe, işten eve gidip gelme.

Salgın döneminde kullanılan temas takip uygulaması, konum verisinde yörünge madenciliğinin güncel bir örneği olarak verildi.

### 3.3 Belirsiz dünya modeli

Bir gözlem bir demetle gösterilir: örneğin $t_1$ anında $S_2$ kaynağı $L_3$ konumunda 0,7 olasılıkla gözlem yapmıştır. Önce her yörüngenin kendi olayları çıkarılır ve o yörünge içinde olabilecek bütün dünyalar bulunur. Diğer çalışmalardan farkı, olayın gerçekleşmeme olasılığının da hesaba katılmasıdır: örneğin $U$ olayının $T_1$ yörüngesinde gerçekleşme olasılığı 0,4 ise 0,6 olasılıkla gerçekleşmez; ikisi de dikkate alınır. Bütün yörüngeler birleştirilince belirsiz modelde olabilecek bütün dünyalar ortaya çıkar. Bunlardan belirli bir destek eşiğinin üstünde olan, yüksek olasılıkla en sık görülen yörüngeler "ilginç yörünge"dir.

### 3.4 Dinamik programlama ile hesaplama

Olay sayısı arttıkça modeldeki toplam yörünge sayısı üstel olarak artar. Bu yüzden hesap dinamik programlamayla yapılır: önce bütün olayların olasılıkları bulunur, sonra olası olay dizileri oluşturulur ve destek eşiğinin altında kalanlar elenir. Bu "kırpa kırpa" ilerleme, hesaplanacak yörünge kalmayana kadar sürer. Örneğin on olaydan oluşan bir yörüngede sekizinci olaya gelindiğinde aday kalmamışsa algoritma onuncu olaya kadar devam etmez; devam ederse olabilecek bütün yörüngeler bulunmuş olur.

### 3.5 Apriori ile karşılaştırma

Algoritmayı anlaşılır kılmak için Apriori hatırlatıldı (ekrandan, 00:30:00). Yedi alışveriş fişi ve 0,3 destek eşiği vardır.

| Ürün | Frekans | Destek |
|---|---|---|
| Ekmek | 6 | 0,857143 |
| Süt | 6 | 0,857143 |
| Bira | 4 | 0,571429 |
| Bebek bezi | 6 | 0,857143 |
| Kola | 3 | 0,428571 |

| Ürün çifti | Frekans | Destek |
|---|---|---|
| Ekmek, Süt | 5 | 0,714286 |
| Ekmek, Bira | 3 | 0,428571 |
| Ekmek, B.Bezi | 5 | 0,714286 |
| Ekmek, Kola | 2 | 0,285714 |
| Süt, Bira | 3 | 0,428571 |
| Süt, B.Bezi | 5 | 0,714286 |
| Süt, Kola | 3 | 0,428571 |
| Bira, B.Bezi | 4 | 0,571429 |
| Bira, Kola | 1 | 0,142857 |
| B.Bezi, Kola | 3 | 0,428571 |

Destek, frekansın fiş sayısına (7) bölümüdür; örneğin $6/7 = 0{,}857143$. Tekli ürünlerin hepsi eşiği geçer. Çiftlerde (Ekmek, Kola) ve (Bira, Kola) 0,3'ün altında kaldığı için elenir. İşlem, eşiği geçen aday kalmayana kadar daha büyük kümelerle sürer.

Önemli fark şudur: alışveriş örneğinde ürünler birbirine bağımlıdır, bu yüzden çiftin frekansı fişlerden doğrudan sayılır (ekmek ve sütün birlikte geçtiği 5 fiş). Konum yörüngesinde ise olaylar bağımsız kabul edildiği için olasılıklar çarpılarak ilerlenir.

> **Ek bilgi (derste anlatılmadı):** Apriori'nin budama ilkesi, sık olmayan bir kümenin hiçbir üst kümesinin sık olamayacağıdır. Bu yüzden elenen (Ekmek, Kola) ve (Bira, Kola) çiftlerini içeren üçlüler aday olarak bile üretilmez.

### 3.6 Deney ve sonuçlar

Yirmi gönüllüden toplanan veri çoğaltılmış, rastgele seçimlerle 50 kaynak oluşturulmuştur. Konumlar RFID (radio frequency identification) kartlarıyla 3 saniyede bir, sabah 9'dan öğlen 13'e kadar, ara ve öğle molası içerecek biçimde toplanmıştır. Makalede eğitim ve test oranı belirtilmemiştir. Testte recall'un en büyüklenmesi hedeflenmiş, precision'dan ödün verilmiştir: eşik 0,05 iken yaklaşık %90 recall ve %60 precision elde edilmiştir.

Grafiklerde eşik, kaynak sayısı ve yörünge uzunluğu değiştirilmiştir. Eşik yükseltilip kaynak azaltıldıkça bulunan yörünge sayısı ve çalışma süresi azalır; kaynak sayısı ve yörünge uzunluğu arttıkça çalışma süresi ve bulunan yörünge sayısı artar.

Makalenin vardığı sonuçlar: GPS, RFID, telefon sensörleri, kızılötesi ve ultrasonik sistemler büyük miktarda konum verisi üretir; dinamik programlama pahalı olduğu için gelecekte yaklaşık (approximation) yöntemler kullanılmalıdır; ilginç yörüngeler bulunduktan sonra daha karmaşık yörüngeler böl-ve-yönet yaklaşımıyla hesaplanabilir.

Makalenin veri kümesi paylaşılmadığı için uygulama yapılamadı.

## 4. K-means için Entropi Tabanlı Başlangıç ve En Uygun Küme Sayısı

### 4.1 Kümeleme ve K-means

Veri kümeleme, verileri uzaklık ve benzerlik ölçütlerine göre alt gruplara ayıran gözetimsiz bir öğrenme yöntemidir. Amaç küme içi benzerliğin yüksek, kümeler arası benzerliğin düşük olmasıdır.

> **Ders sonrası not:** Sunumda bir yerde "kümeler arası benzerliğin çok, küme içi benzerliğin az olması" dendi; doğrusu tersidir: küme içi benzerlik yüksek, kümeler arası benzerlik düşük olmalıdır.

Kümeleme algoritmaları hiyerarşik (yığmalı ve bölücü) ve hiyerarşik olmayan (ızgara tabanlı, bölümleme, yoğunluk tabanlı ve diğerleri) olarak ayrılır. Hiyerarşik olmayan yöntemler küme sayısı gibi ön bilgiye ihtiyaç duyar ve bir amaç fonksiyonunu optimize ederek veriyi ayrık alt kümelere böler. Bölümleme tabanlı yöntemler kesin (hard; her eleman tek bir kümeye ait, örneğin K-means) ve bulanık (fuzzy; örneğin fuzzy C-means) olarak ikiye ayrılır.

K-means adımları:

1. Küme sayısı kullanıcı tarafından verilir.
2. Rastgele küme merkezleri oluşturulur.
3. Her veri en yakın merkeze atanır.
4. Merkezler yeniden hesaplanır.
5. Merkezler değişmeyene kadar 3. ve 4. adımlar tekrarlanır.

K-means'in iki zayıflığı vardır: küme sayısının önceden verilmesi gerekir (gerçek dünyada çoğu zaman bilinmez) ve başarı rastgele seçilen başlangıç merkezlerine bağlıdır. Merkezler birbirine çok yakın ya da çok uzak düşebilir; bu da iterasyon sayısını ve yakınsama hızını kötü etkiler. Makale bu iki soruna çözüm önerir: en uygun küme sayısını bulan bir algoritma ve Shannon entropisine dayalı bir başlangıç yöntemi.

### 4.2 Literatürdeki başlangıç yöntemleri

Literatürde gürültülü veride ağırlıklandırılmış kümeleme, Voronoi diyagramları, uzaklık ölçütlerine dayalı istatistiksel yöntemler, PSO gibi sezgisel optimizasyon algoritmaları, sıralı ağırlıklı ortalama skoru, min-max normalizasyonundan sonra ortalamaya en yakın noktaların seçilmesi ve yapay zekâ teknikleri başlangıç noktası seçimi için kullanılmıştır. Sezgisel yöntemler merkezleri rastgele değil optimize ederek seçtiği için iyi sonuç verebilir. Uzaklık ölçütünün (örneğin öklid yerine Manhattan) seçimi de veri yapısına göre başarımı değiştirebilir.

En uygun küme sayısını bulmak için bilgi kriterleri, hız-bozulma (rate distortion) teorisi, Gauss karışım modelinde kullanılan istatistikler ve iç ve dış küme geçerlik indeksleri kullanılmıştır.

### 4.3 En uygun küme sayısı algoritması

Algoritma 1 (ekrandan, 00:45:00):

- **Girdi:** görüntü veri kümesi. **Çıktı:** en uygun küme sayısı $K_{optimal}$.
- Adım 1: $K = 2$'den başlayarak her küme sayısı için PC, CE, SC ve S indekslerini ($X_{PC}, X_{CE}, X_S, X_{SC}$) hesapla.
- Adım 2: $K = 2, 3, \dots, c$ için $\max(X_{PC})$, $\min(X_{CE})$, $\min(X_S)$ ve $\min(X_{SC})$ koşullarını sağlayan K değerlerini bul.
- Adım 3: Her K için kaç indeksin o K'yi seçtiğini say: $ncv_2, ncv_3, \dots, ncv_K$.
- Adım 4: $K_{optimal}$, en çok indeksin seçtiği K'dir: $K_{optimal} = \max(ncv_2, ncv_3, \dots, ncv_K)$.
- Adım 5: Dur.

PC (partition coefficient) için büyük değer, CE (classification entropy) için küçük değer iyidir. Bir küme için hesaplamanın anlamı olmadığından K ikiden başlar; genelde 10'a kadar denemek makuldür. Örneğin 3 küme indekslerin çoğunda en iyi sonucu veriyorsa en uygun küme sayısı 3 olur. Böylece birden fazla indeksin oyu birleştirilmiş olur. Algoritma K-means'ten önce çalışır; çıktısı K-means'e girdi olarak verilir.

### 4.4 Entropi tabanlı başlangıç algoritması

Kümeleme algoritmasının yakınsama hızı üç şeye bağlıdır: doğru küme sayısı, başlangıç noktalarının seçimi ve amaç fonksiyonu (uzaklık ölçütü). Makale ilk ikisini iyileştirmeyi hedefler.

Başlangıç yöntemi Shannon entropisine dayalı bir amaç fonksiyonunu en büyükler. Görüntü verisi kullanıldığı için $N_A$, $N_B$, $N_C$ gibi değerler RGB yoğunluk değerleri, $N$ örnek sayısı olarak düşünülebilir; amaç fonksiyonu yoğunlukların logaritmalarıyla çarpımlarından oluşur. Üç boyutlu (RGB) ve iki boyutlu veri için ayrı biçimleri vardır. <!-- BELİRSİZ: Entropi amaç fonksiyonunun tam formülü slaytta gösterildi ama o anın karesi yok. -->

Yöntemin bir eşik değeri (TH) vardır. TH çok küçük seçilirse başlangıç noktaları birbirine çok yakın olur ve yakınsama maliyeti artar; çok büyük seçilirse noktalar veri kümesine uygun dağılmaz. Makalede TH deneyle belirlenmiştir.

Algoritmanın adımları (sözde koddan anlatıldığı kadarıyla):

1. Girdi: küme sayısı ve veri kümesi. Çıktı: başlangıç küme merkezleri.
2. $n_{seed} = 0$ ile başla.
3. Her veri noktası için entropi hesapla.
4. Entropileri azalan sırada bir $L$ listesine koy.
5. Listenin başındaki noktayı başlangıç noktası olarak al, $n_{seed}$'i bir artır.
6. $n_{seed}$ küme sayısına eşitse dur.
7. Değilse sıradaki adayın seçilmiş noktalara uzaklığını hesapla ve TH'den küçük olup olmadığını kontrol et; koşula göre adımları 6. adımdan sonrası için tekrarla.

Bu algoritma küme sayısını ve veri kümesini alarak K-means için en uygun başlangıç noktalarını belirler (ekrandan, 00:50:00).

### 4.5 Sonuçlar ve değerlendirme

Algoritma gerçek ve sentetik veri kümeleriyle test edilmiş, literatürdeki sekiz başlangıç yöntemiyle karşılaştırılmıştır (ekrandan, 00:50:00). Başlangıç süresinde daha hızlı yöntemler de vardır, ama önerilen yöntem birçok yöntemden hızlıdır. Veri kümesi 3, 4 ve 5'te genel olarak daha iyi, 1 ve 2'de belirgin bir üstünlük yoktur. Bütün veri kümelerinde en uygun küme sayısı 3 bulunmuştur. İterasyon sayısı diğer yöntemlere göre açıkça daha azdır; hesaplama süresinde en büyük fark veri kümesi 5'te görülür.

Makalenin özetlediği sonuçlar (ekrandan, 00:55:00):

- K-means'in yakınsaması küme sayısına, başlangıç noktalarının seçimine ve iki merkez arasındaki uzaklık için eşik değerine bağlıdır.
- İlk iki seçim doğru yapılırsa yakınsama daha hızlı olur.
- Seçilen başlangıç noktaları kümelerin merkezlerine çok yakın olduğu için iterasyon sayısı oldukça azdır.
- Her kümenin bir merkezi olduğu varsayılmış ve küme sayısının önceden bilinmesinin zor olduğu problemi çözülmeye çalışılmıştır.

Makale, gelecek çalışma olarak TH'nin deneyle değil otomatik seçilmesini önermektedir. Sunumu yapan öğrenci iki eleştiri getirdi: bütün veri kümelerinde küme sayısının 3 çıkması yöntemin küme sayısı bulma yeteneğini iyi sınamıyor (farklı sayıda kümeye ayrılan veri kümeleri beklenirdi); ayrıca değerlendirme yalnız süre ve iterasyon sayısıyla yapılmış, kümelerin etiketlerle ne kadar doğru ayrıldığı gösterilmemiş.

**Soru (hoca):** Entropi tabanlı ön işlemin süresi hesaplama süresine katılıyor mu? **Cevap:** Makalede ayrıntı verilmemiş; öğrencinin yorumu, algoritmanın bir bütün olduğu (küme sayısını bulup başlangıç merkezlerini belirleyip K-means'i çalıştırdığı) ve sürenin baştan sona ölçüldüğüdür. Hoca, adil bir karşılaştırma için öyle olması gerektiğini belirtti.

> **Hocanın vurgusu:** Makaledeki yöntemi geliştirmeye çalışmadan önce var olanı uygulayıp söylendiği gibi çalışıp çalışmadığını görmek gerekir. Uygulama sırasında görülen boşluklar, "böyle yapsam daha iyi olur" denecek noktaları ortaya çıkarır.

## 5. Derin Öğrenmeyle Nesne Tespiti

### 5.1 Üç kategori

Sunulan makale 2018'de yayımlanmış bir derleme makalesidir ve o tarihe kadarki derin öğrenme tabanlı nesne tespiti yöntemlerini üç kategoride ele alır:

- **Nesnellik tespiti (objectness detection, OD):** kategoriden bağımsız olarak bir görüntüde nesne olma ihtimali olan bütün bölgeleri bulur. Asıl zorluk aynı nesneyi farklı açılardan ve koşullardan tanıyabilmektir.
- **Belirgin nesne tespiti (salient object detection, SOD):** insan algısına benzer; görüntüde ilk göze çarpan nesneyi (örneğin bir zebra) bir belirginlik haritasıyla bulur.
- **Kategoriye özgü nesne tespiti (category-specific object detection, COD):** nesneyi bulur, konumlar ve sınıfını verir; çok sınıflı sınıflandırma içerir.

Örnek bir trafik görüntüsünde OD nesne olabilecek bütün bölgeleri, SOD göze çarpan araba, pano, motosiklet ve trafik işaretlerini, COD ise bulunan nesnelerin sınıflarını verir.

### 5.2 CNN'in temelleri

Nesne tespitinde 2014'ten itibaren CNN'lerin kullanılmasıyla köklü değişimler oldu. Bölge tabanlı CNN, nesne olabilecek bölgeleri çıkarıp bir CNN sınıflandırıcısından geçirerek çok sınıflı sınıflandırma yapar. CNN fikri 1980'de ortaya atılmış ve 1989'da geliştirilmiştir; canlıların görsel algısından esinlenir ve çok boyutlu dizileri işlemek için tasarlanmıştır. Dört temel fikre dayanır: yerel bağlantılar, paylaşılan ağırlıklar, havuzlama ve çok katman.

- **Evrişim katmanları:** öznitelik çıkarımı yapar. İlk katmanlar kenar, köşe, çizgi gibi alt düzey özellikleri; derin katmanlar şekil ve nesne gibi üst düzey özellikleri öğrenir. Çekirdek (kernel, filtre) ile evrişim yapılır, sonra aktivasyon uygulanır.
- **Havuzlama (pooling):** evrişim katmanları arasında boyut azaltma için kullanılır; en yaygınları max pooling ve average pooling'dir.
- **Tam bağlı katmanlar:** son katmanlardır, önceki katmanlardan gelen bilgiyi özetler; aşırı öğrenmeye karşı dropout bu kısımda kullanılabilir.

### 5.3 Mimariler

- **AlexNet (2012):** ImageNet yarışmasını kazandı; 5 evrişim ve 3 tam bağlı katmandan oluşur. Dropout kullanılarak aşırı öğrenme azaltıldı; bir dönüm noktası sayılır.
- **VGGNet (2014):** ImageNet'te sınıflandırma ve konumlandırmada öne çıktı. En bilinenleri VGG16 ve VGG19'dur; VGG16 daha basit olduğu için daha yaygındır. VGG16'da 13 evrişim, 5 havuzlama ve 3 tam bağlı katman vardır.
- **GoogLeNet:** ikinci bir dönüm noktası. Inception katmanlarında aynı katmanda farklı boyutlu filtreler kullanılarak daha fazla alandan bilgi alınır (ekrandan, 01:20:00). Parametre sayısı az olduğu için daha derin yapıya ulaşır ve aşırı öğrenmeye dirençlidir. 22 katmanlı bu yapıda 50'den fazla evrişim katmanı vardır ve AlexNet'ten 12 kat daha az parametreye (yaklaşık 5M) sahiptir.
- **ResNet (2015):** ImageNet ve COCO yarışmalarını kazandı; insan düzeyi kabul edilen yaklaşık %5 hata oranının altına indi. Derin ağlarda geri yayılım sırasında ilk katmanlara doğru türevler giderek küçülür (kaybolan gradyan). ResNet'te girdi $x$, iki evrişim katmanından sonra çıktıya eklenir; böylece bilgi katmanlar boyunca korunur ve çok daha derin ağlar eğitilebilir.

> **Ders sonrası not:** Sunumda GoogLeNet için "52 evrişim katmanı" dendi; slaytta "50'den fazla" yazıyor. Not slayttaki ifadeyi kullanır.

### 5.4 Kategorilere göre yöntemler

**OD yöntemleri:**

- **Bölge birleştirme (region merging):** nesne olabilecek bölgeler (süperpikseller) belirlenir, komşu bölgeler benzerliklerine göre tek bir bölge kalana kadar birleştirilir.
- **Pencere skorlama (window scoring):** aday pencereler renk kontrastı, kenar yoğunluğu, konum ve büyüklük gibi skorlara göre değerlendirilir ve tek bir sınırlayıcı kutuya dönüştürülür.
- **Kutu regresyonu:** konumlandırma bir regresyon problemi olarak ele alınır; öznitelik haritalarından regresyon fonksiyonuyla öğrenilir.

**SOD yöntemleri:**

- **Aşağıdan yukarı (bottom-up):** görüntü global bir kontrast düzlemine oturtulur; ön plandaki nesnelerin farklı renk kontrastı sayesinde belirginlik haritası oluşur. Gözetimsiz bir yaklaşımdır.
- **Yukarıdan aşağı (top-down):** aynı kategorideki etiketli görüntülerden yola çıkarak nesne bulunur. Gözetimli bir yaklaşımdır.

**COD yöntemleri** (ekrandan, 01:25:00):

- **Nesne önerisi tabanlı (object proposal-based):** önce bölge önerisi yöntemleriyle nesne içerebilecek sınırlayıcı kutular üretilir, sonra bu bölgeler CNN sınıflandırıcısına gönderilir; sınıflandırıcı bölgenin arka plan mı yoksa belirli bir nesne mi olduğuna karar verir. En bilineni R-CNN'dir.
- **Regresyon tabanlı (regression-based):** sınırlayıcı kutular ve ilişkili sınıf olasılıkları bir regresyon problemi olarak hesaplanır. Sıralı aşamalar yerine bütün aşamalar tek bir ağda toplanır; yapı daha basittir ve gerçek zamanlı çalışabilir. En bilinenleri YOLO (You Only Look Once) ve SSD'dir (Single-Shot MultiBox Detector).

### 5.5 Veri kümeleri ve metrikler

OD için PASCAL VOC 2007 (20 kategori, yaklaşık 5 bin görüntü) ve Microsoft COCO kullanılmıştır. Ölçüt IoU'dur (intersection over union, Jaccard indeksi): gerçek kutu (ground truth) ile tahmin kutusu arasındaki örtüşme oranı.

$$IoU = \frac{|B_{gt} \cap B_{p}|}{|B_{gt} \cup B_{p}|}$$

SOD için belirginlik tespiti amacıyla hazırlanmış veri kümeleri (ECSSD, PASCAL-S, HKU-IS gibi) kullanılmış; metrikler precision-recall eğrisi, bunların harmonik ortalaması F-ölçüsü ve MAE'dir (ortalama mutlak hata). MAE burada konumlandırılan bölgelerin hatasını ölçmek için kullanılır.

COD için aynı veri kümeleri ve AP (ortalama kesinlik) ile mAP (sınıflar üzerinden AP'nin ortalaması) kullanılmıştır. IoU eşiğini aşan kutular doğru pozitif, altında kalanlar yanlış pozitif sayılır.

### 5.6 Deneysel karşılaştırma

- **OD:** PASCAL üzerinde derin öğrenme kullanan yöntemler, en iyi klasik yönteme göre en az %5, en fazla %13 daha yüksek sonuç verdi. ResNet tabanlı yöntemler VGG tabanlı DeepMask ve DeepMaskZoom'dan daha iyi sonuç verdi.
- **SOD:** Yedi model beş veri kümesinde F-ölçüsü (yüksek olan iyi) ve MAE (düşük olan iyi) ile karşılaştırıldı (ekrandan, 01:30:00). Seçilmiş değerler:

| Model | ECSSD $F_\beta$ | ECSSD MAE | HKU-IS $F_\beta$ | HKU-IS MAE | Süre (s) |
|---|---|---|---|---|---|
| DHS | 0,8645 | 0,0588 | 0,8539 | 0,0519 | 0,04 |
| RFCN | 0,8560 | 0,0952 | 0,8573 | 0,0786 | 4,6 |
| ELD | 0,8136 | 0,0783 | 0,7781 | 0,0713 | 0,5 |
| DCL | 0,8620 | 0,0679 | 0,8748 | 0,0481 | 1,5 |
| MCDL | 0,7957 | 0,1002 | 0,7569 | 0,1020 | 2,38 |
| MDF | 0,7937 | 0,1050 | 0,7835 | 0,1292 | 8,00 |
| LEGS | 0,7828 | 0,1180 | 0,7278 | 0,1191 | 2,00 |

En iyi SOD modeli DHSNet'tir (Deep Hierarchical Saliency Network). LEGS, MDF, MCDL ve ELD daha fazla hesaplama maliyetine sahiptir: bölgeleri yerel ve birbirinden bağımsız tahmin edip sonra birleştirdikleri için zaman kaybederler. DHS, RFCN ve DCL tam evrişimli ağ (FCN) yapısı sayesinde tahmini bütün görüntü için tek seferde yapar ve hızlı çalışır.

- **COD:** Regresyon tabanlı yöntemler nesne önerisi tabanlı yöntemlerden daha iyi sonuç verdi; SSD ve YOLOv2 öne çıktı ve YOLO çok daha hızlıdır.

### 5.7 Derin öğrenmenin avantajları

- Daha güçlü öznitelik çıkarımı; klasik yöntemlere göre belirgin biçimde daha yüksek kesinlik.
- Uçtan uca öğrenme: baştan sona tek bir ağ.
- Çok aşamalı ve çok görevli hedefler: aynı anda birden fazla hedef için eğitim.
- Büyük ölçekli öğrenme: büyük veriden daha fazla bilgi çıkarımı.
- Bilgi aktarımı (transfer learning): bir modelde öğrenilmiş parametrelerin benzer başka bir modelde kullanılması.

Sunumun sonunda önceden eğitilmiş ağırlıklarla YOLOv3'ün web kamerasından gelen görüntüde nesne tespiti kısaca gösterildi.

**Soru:** Gösterilen nesneler ne türdendi? **Cevap:** COCO veri kümesindeki 80 kategoriden nesneler; örneğin cep telefonu, araba, bardak, top, uçak, klavye.

## 6. Havadan Alınan Radyo İşaretlerinin Derin Öğrenmeyle Sınıflandırılması

### 6.1 Problem ve veri

Makale, haberleşme sistemlerindeki radyo işaretlerini (modülasyon türlerini) derin öğrenmeyle sınıflandırır. Karşılaştırılan yöntemler: VGG tabanlı CNN, ResNet ve yazarların önerdiği, yüksek dereceli momentler ve gradyan artırmalı ağaç sınıflandırıcısı kullanan temel (baseline) yöntem. Sayısal ve analog modülasyonlar birlikte kullanılmıştır.

İki veri kümesi vardır:

- **Sentetik veri:** literatürde genelde yalnız AWGN (toplamsal beyaz Gauss gürültüsü) kanal modeli kullanılır. Bu makale pratiğe yaklaşmak için kanal bozulmalarını da modellemiştir: yerel osilatör kaynaklı frekans kayması, sembol zamanlama (örnekleme) kayması, çok yollu yayılımdan kaynaklı sönümleme (Rayleigh) ve alıcıda termal gürültü.
- **Havadan alınan veri:** iki USRP B210 cihazı (biri verici, biri alıcı) ve bir ana bilgisayarla laboratuvarda kısa aralıklarla gönderilen işaretler kaydedilmiştir (ekrandan, 01:50:00).

Kanal bozulmalarının etkisi takımyıldız (constellation) diyagramında görülür: QPSK işaretinin noktaları frekans kayması ve sembol zamanlama hatası nedeniyle halka (simit) biçimine dönüşür. Alıcıda ön ek (preamble) ve otokorelasyon ile faz ve zamanlama kestirimi, kanal denkleştirme gibi yöntemlerle işaret geri kazanılır. Doğru sınıflandırma için bu etkilerin hesaba katılması gerekir.

### 6.2 Temel yöntem

Modülasyon sınıflandırmada geleneksel olarak işaretin yüksek dereceli istatistikleri ve döngüsel durağan (cyclostationary) momentleri kullanılır. Yazarlar bunlara dayanan bir öznitelik çıkarımı ve gradyan artırmalı ağaç sınıflandırıcısı önermiştir. $1024 \times 2$ boyutlu karmaşık kısa işaret patlamaları daha küçük boyutlu bir öznitelik uzayına dönüştürülür. Boyut indirgeme karmaşıklığı düşürür ama başarımda bir ödünleşime (trade-off) yol açar.

### 6.3 Derin öğrenme yaklaşımı

Yapay sinir ağları, girdi ile çıktı arasında ağırlıklandırılmış doğrusal olmayan fonksiyonlar oluşturan katmanlı yapılardır; her bağlantı girdinin önemini belirten bir ağırlıkla ilişkilidir (ekrandan, 01:45:00). Etiketli sınıf $y$ ile tahmin $\hat{y}$ arasındaki hata için kategorik çapraz entropi kullanılır:

$$\Delta(y, \hat{y}) = -\frac{1}{N}\sum_{i=0}^{N}\left[y_i \log(\hat{y}_i) + (1 - y_i)\log(1 - \hat{y}_i)\right]$$

Kaybın geri yayılımı, ağın $f(x, \theta)$ katman ağırlıkları $\theta$ yakınsayana kadar sürer (bu çalışmada Adam kullanılmıştır):

$$\theta_{n+1} = \theta_n - \eta \frac{\partial \Delta(y, f(x, \theta_n))}{\partial \theta_n}$$

> **Ek bilgi (derste anlatılmadı):** Slayttaki biçim aslında iki sınıflı (ikili) çapraz entropidir. Çok sınıflı kategorik çapraz entropi genelde $-\frac{1}{N}\sum_i \sum_c y_{i,c}\log \hat{y}_{i,c}$ biçiminde yazılır; softmax çıkışıyla birlikte kullanılır.

**ResNet:** girdiden çıktıya giden dönüşüm $H(x)$ yerine $F(x) = H(x) - x$ öğrenilir ve çıkışa $F(x) + x$ verilir; girdi atlama bağlantısıyla doğrudan iletilir. Böylece daha derin ağlarda öğrenme güçlenir.

**Mimariler:** VGG tabanlı CNN'de girdi $2 \times 1024$'tür; evrişim ve max pooling katmanlarından sonra SELU aktivasyonlu tam bağlı katmanlar ve softmax çıkışı gelir. ResNet modelinde 6 artık yığın (residual stack) ve SELU aktivasyonu kullanılmıştır.

### 6.4 Sentetik veri üretimi

Analog işaret (örneğin ses) bir analog modülatörden, sayısal semboller bir sayısal modülatörden geçirilip işaret biçimlendirme (signal shaping) yapılır; $\alpha$ katsayısı spektrum verimliliğini belirler. Ara değerleme (interpolation) sırasında $\Delta f_s$ ile sembol zamanlama kayması modellenir. Temel bant işaret yerel osilatörle çarpılarak ara frekansa çıkarılır, kanal yanıtıyla evrişime sokulur (Rayleigh sönümleme) ve son olarak AWGN eklenir.

### 6.5 Sonuçlar

- **Normal (kolay) senaryo:** düşük modülasyon dereceli 11 modülasyon. Düşük SNR'de VGG ve ResNet birbirine çok yakındır; temel yöntem hem düşük hem yüksek SNR'de onlara yaklaşamaz (boyut indirgediği için), ama daha az işlem gerektirir.
- **Zor senaryo:** daha yüksek dereceli, daha çok modülasyon ve yaklaşık 240 bin örnek. ResNet 2 ile 6 dB arasında üstünlük sağlamıştır.
- **Kanal bozulmaları altında:** yalnız AWGN modeline kıyasla bozulmaların modellenmesi, 0 dB'den yüksek SNR'lerde sınıflandırma başarımını etkiler; yerel osilatör saat sapmasının artışı da ResNet için incelenmiştir.
- **Modülasyon derecesi:** derece arttıkça başarım düşer, çünkü semboller birbirine yaklaşır; BPSK gibi düşük dereceli modülasyonlar daha iyi sınıflandırılır. Analog modülasyonlarda (AM, FM) FM daha kolay sınıflandırılır.
- **Karmaşıklık matrisleri:** yüksek SNR'de (örneğin 18 dB) başarım çok yüksektir; sentetik ve havadan alınan veri karşılaştırılmıştır.

Makalenin sonucu, iki senaryoda da ResNet'in en iyi sonucu verdiğidir. Sunumun sonunda aynı veri kümesinde tam bağlı bir sinir ağıyla yapılan denemeler anlatıldı: ham veri ve ön işlenmiş veri denendi, gizli katmanlar arasına batch normalization eklemek daha iyi sonuç verdi, ama ResNet'in başarımına yaklaşılamadı.

## 7. IoT Sistemlerinde Aykırı Veri Tespiti: Özyinelemeli PCA

### 7.1 Motivasyon

IoT, nesnelerin internet üzerinden birbirine bağlanıp iletişim kurduğu bir teknolojidir; akıllı şehirler ve akıllı evlerle yaygınlaşmaktadır. Tek bir sensör düğümü bile çok sayıda veri üretir ve bu veride çok sayıda aykırı değer olur. Özellikle endüstriyel IoT'de aykırı değerler sistemi güvensiz durumlara yönlendirebilir. Makale, özyinelemeli temel bileşen analizine dayanan ve küme tabanlı çalışan bir veri analizi çerçevesi önerir.

### 7.2 Var olan yöntemler

Var olan yöntemler (ekrandan, 02:00:00):

- **Çoğunluk oylaması (DFD):** sensör düğümleri arasındaki uzaklığa dayalı korelasyonla bir tespit ölçütü kurulur; DFD komşu düğümler arasındaki öklid uzaklığını kullanır. Komşular arası korelasyona dayandığı için ağ seyrek olduğunda verimsizdir.
- **Sınıflandırıcılar (SVM):** veriyi iki gruba ayırır; örneğin bir küre parçasının yarıçapı eğitilir, içinde kalan veriler normal, dışında kalanlar aykırı sayılır. Hesaplama karmaşıklığı yüksek olduğu için işlem gücü kısıtlı sensör düğümlerinde verimsizdir.
- **PCA:** önerilen yönteme en yakın olanıdır.

### 7.3 PCA ile aykırı değer tespiti

Amaç, $X$ veri matrisini $P$ öznitelik (yük) matrisiyle daha düşük boyutlu $Y$ uzayına izdüşürmektir. $X$'in kovaryans matrisi hesaplanır, özdeğer-özvektör ayrışımı yapılır, en büyük özdeğerlere karşılık gelen özvektörler temel bileşen olarak seçilir. Veriden temel bileşenlerle açıklanan kısım çıkarılınca bir artık (kalıntı) vektör $e$ kalır. Bu vektörün normunun karesi SPE skorudur (squared prediction error). SPE belirlenen eşik aralığının içindeyse veri normal, dışındaysa aykırıdır.

> **Ek bilgi (derste anlatılmadı):** Seçilen temel bileşenlerin oluşturduğu matris $P$ ise yeniden kurulan veri $\hat{x} = P P^{T} x$, artık $e = x - \hat{x}$ ve $SPE = \|e\|^2$ olur. Normal veri büyük ölçüde temel bileşen uzayında kaldığı için SPE küçük çıkar.

### 7.4 Önerilen çerçeve: küme ağacı topolojisi

Önerilen yöntem özyinelemeli PCA kullanır, çünkü IoT sistemlerinin dinamik koşullarında sabit bir PCA yetmeyebilir. Ağ bir küme ağacıdır:

- Kökte IoT veri merkezi vardır; son işlemler burada yapılır.
- Altında küme başları (cluster head) ve her küme başına bağlı sensör düğümleri bulunur.
- Sensör düğümleri Bluetooth, ZigBee gibi protokollerle yalnız veri örnekler; işlem yükü bindirilmez.
- Verinin toplanması ve aykırı değer tespiti küme başında yapılır; bulunan aykırı değerler ve toplanan veri IoT veri merkezine gönderilir.

Bir sensör düğümünün birden fazla fiziksel değişkeni ölçtüğü varsayılır; $M$ fiziksel değişken sayısı ve $N$ örnek sayısı olmak üzere veri matrisi $M \times N$ biçimindedir.

### 7.5 Algoritma

Küme başındaki analiz iki aşamalıdır:

1. **Başlatma aşaması:** $X$ veri matrisi ortalaması çıkarılıp standart sapmaya bölünerek normalleştirilir, SPE skorları hesaplanır.
2. **Özyineleme aşaması** (ekrandan, 02:05:00): ortalama ve varyans unutma faktörü $\beta = 1/t$ ile güncellenir:

$$\mu_i(t) = (1 - \beta)\,\mu_i(t-1) + \beta\, x_i(t)$$

$$\sigma_i^2(t) = (1 - \beta)\,\sigma_i^2(t-1) + \beta\,(x_i(t) - \mu_i(t))^2$$

Aykırı değer tespiti için $\xi_\alpha = 3$ alınır ve SPE skoru şu aralıkla karşılaştırılır:

$$[\mu_{SPE} - \xi_\alpha \cdot \sigma_{SPE},\; \mu_{SPE} + \xi_\alpha \cdot \sigma_{SPE}]$$

Aralığın içindeki veri normal, dışındaki aykırıdır. Aykırı değer bulunmazsa yeni veriler gelir (veri akışı süreklidir), özvektör matrisi, özdeğerler ve standart sapmalar güncellenir ve algoritma başa döner. Aykırı değer bulunursa ikinci algoritma çağrılır.

**İkinci algoritma (aykırılığın kaynağını bulma):** veri matrisinde aykırı değer bulunmuştur ama hangi sensör düğümünden geldiği bilinmez. Her sensör düğümü için ayrı SPE skoru hesaplanır ve önceden bulunan SPE skoruna bölünerek bir oran elde edilir. Oran $\xi$ değerinden büyükse o düğüm aykırı değer üretiyor kabul edilir. Düğümün kimliği $i$ ve zaman $t$ kaydedilip ileriki analizler için IoT veri merkezine gönderilir.

### 7.6 Performans

Tek değişkenli tespitte önce yalnız rastgele oluşan aykırı değerler, sonra sürekli ve rastgele aykırı değerlerin karışımı tespit edilmeye çalışılmıştır; NDBC TAO ve Intel laboratuvar veri tabanları kullanılmıştır. DFD dışındaki bütün yöntemlerin doğru pozitif oranı 1'dir (DFD seyrek ağda verimsizdir). Doğru pozitif oranı yüksek yöntemler arasında en düşük yanlış pozitif oranı önerilen yönteme aittir. Bir sensörün sürekli aykırı değer üretmesi pil bitmesi ya da güç sorunu gibi bir arızaya işaret edebilir; kablosuz protokoller nedeniyle ara sıra rastgele aykırı değer görülmesi ise olağandır.

Çok değişkenli tespitte geleneksel yöntem (CR-PCA) ile önerilen yöntem (PR-PCA) farklı küme sayılarıyla (5, 9, 13) karşılaştırılmıştır (ekrandan, 02:10:00). Grafiklerde önerilen yöntemin doğru pozitif oranı küme sayısından bağımsız olarak yaklaşık 0,93-0,97 iken geleneksel yöntemde yaklaşık 0,74'tür. Yanlış pozitif oranı küme sayısı 13 iken en yüksek (yaklaşık 0,09-0,12), 5 iken en düşüktür (yaklaşık 0,02). Az küme seçildiğinde kümeye düşen sensör sayısı artar, sensörler arası korelasyon daha güçlü kullanılır ve yanlış pozitif oranı düşer.

Eşik karşılaştırmasında (gelenekselde $\delta$, önerilende $\sigma$ tabanlı eşik) önerilen yöntemin doğru pozitif oranı daha yüksek, geleneksel yöntemin yanlış pozitif oranı daha düşüktür. Yazarlar geleneksel yöntemin hesaplama karmaşıklığının yüksek olması nedeniyle önerilen yöntemi daha verimli bulmuştur; sunumu yapan öğrenci bu sonucun tartışmaya açık olduğunu belirtti.

Son olarak veri merkezinde toplanan verinin geri kazanım doğruluğu ölçülmüştür: $X$, $P$ ile $Y$'ye izdüşürüldüğü gibi, $Y$'den yine $P$ kullanılarak $X$ geri kurulmaya çalışılır. Küme sayısı arttıkça işlemler küme başlarında yapıldığı için enerji tüketimi artar.

**Soru:** Kullanılabilecek açık bir veri var mıydı? **Cevap:** Makalenin verisi paylaşılmamış; eş zamanlı IoT verisi gerektiği için uygulama yapılamadı.

## 8. Kronik Böbrek Hastalığı Aşamalarının Tahmini

### 8.1 Benzer çalışmalar

- SVM ile diyabet ve diyabet öncesi hastaların sınıflandırılması: iki sınıflandırma şeması kurulmuş; birincisinde sekiz öznitelikle (yaş, ırk, aile öyküsü, ağırlık, boy, bel çevresi, vücut kitle indeksi, hipertansiyon) en iyi sonuç alınmış, ikincisine cinsiyet ve fiziksel aktivite eklenmiş. Doğruluk birinci şemada %83,5, ikincide %73,2.
- MR görüntülerinde SVM ile Alzheimer sınıflandırması: %94,5 başarım.
- Kalp hastalığı tahmini için olasılıksal sinir ağı, karar ağacı ve naive Bayes: 576 hasta kaydı, 13 öznitelik; karar ağacı %83,57, naive Bayes %83,26, PNN %92,10 ile en iyisi.

### 8.2 Hastalık ve eGFR

Kronik böbrek hastalığı (KBH) giderek büyüyen küresel bir sağlık sorunudur; düşük gelirli ülkelerde diyaliz ve nakil masrafı nedeniyle tedavi edilemeyen böbrek yetmezliğinden her yıl bir milyondan fazla insan ölmektedir. Aşamalar glomerüler filtrasyon hızı (eGFR) formülüyle belirlenir (ekrandan, 02:35:00):

$$eGFR = 186 \times \left(\frac{\text{Kreatinin}}{88{,}4}\right)^{-1{,}154} \times (\text{Yaş})^{-0{,}203} \times (0{,}742 \text{ kadınsa}) \times (1{,}210 \text{ siyahsa})$$

| Aşama | eGFR |
|---|---|
| 1 | 90 ve üstü |
| 2 | 60-89 |
| 3A | 45-59 |
| 3B | 30-44 |
| 4 | 15-29 |
| 5 | 15'in altı |

Sözlü anlatımda 3. aşama tek aralık (30-59) olarak söylendi; slaytta 3A ve 3B olarak ikiye ayrılmıştır.

### 8.3 Veri ve yöntemler

Makalenin veri kümesi 361 KBH hastasından oluşur ve etiketsizdir; hastalar önce eGFR formülüyle aşamalara etiketlenmiş, sonra her aşama için tahmin yapılmıştır. Değişkenler arasında yaş, kan basıncı, albümin, şeker, kırmızı kan hücreleri, potasyum, sodyum ve cinsiyet vardır. <!-- BELİRSİZ: Değişken sayısı altyazıda "20 değişken, 11'i sayısal, 14'ü kategorik" olarak geçiyor; sayılar birbiriyle tutarsız ve o anın karesi yok. --> Eksik veriler medyanla doldurulmuştur. Analizler ticari bir tahmine dayalı modelleme yazılımında, k-katlı çapraz doğrulamayla yapılmıştır.

Karşılaştırılan yöntemler:

- **Olasılıksal sinir ağı (PNN):** giriş, örnekleme (desen) ve toplama katmanları ile çıkış katmanından oluşur; sınıflandırmada Bayes teoremini kullanır. Giriş katmanı değerleri doğrudan örnekleme katmanına aktarır; örnekleme katmanı girdinin eğitim örneklerine uzaklığını hesaplar ve olasılık yoğunluk fonksiyonunu kurar; toplama katmanı her sınıf için yoğunluk değerini hesaplar; çıkış katmanı en yüksek değere göre sınıf verir.
- **Çok katmanlı algılayıcı (MLP):** en az üç katman (giriş, ara, çıkış); ara katman ve nöron sayısı probleme göre seçilir. XOR problemini çözmek için geliştirilmiştir. İleri hesaplamada çıktı bulunur ve beklenen çıktıyla karşılaştırılarak hata hesaplanır; geri hesaplamada hata katmanlara yayılarak ağırlıklar güncellenir.
- **Destek vektör makinesi (SVM):** iki sınıfı ayıran hiperdüzlemlerden, farklı sınıfların destek vektörleri arasındaki uzaklığı en büyükleyeni seçer; böylece yeni örneklere karşı daha dayanıklıdır.
- **Radyal tabanlı fonksiyon ağı (RBF):** giriş, ara ve çıkış katmanları vardır. Giriş katmanından ara katmana giden ağırlıkların hepsi 1'dir ve eğitimde güncellenmez; ara katmandaki değerler RBF ile işlenip ağırlıklarla çarpılarak çıkışa aktarılır. Güncellenecek parametre az olduğu için eğitim hızlıdır.

Değerlendirme ölçütleri duyarlılık, özgüllük, doğruluk ve yürütme süresidir.

### 8.4 Sonuçlar

PNN bütün aşamalarda en iyi başarımı verdi; aşama 1 ve 4'te doğruluk %99,7'ye ulaştı. RBF de iyi sonuç verdi ama süresi uzundur. MLP en hızlıdır ama başarımı en düşüklerdendir (yaklaşık %51). Sonuçlar (ekrandan, 02:45:00):

- En önemli öznitelikler: serum kreatinin (%100), kan üre (%38,5), albümin (%22), yaş (%20), hemoglobin (%10), hipertansiyon (%9).
- PNN, KBH aşamalarını sınıflandırmada %96,7 ile en yüksek genel doğruluğu verdi.
- MLP en az 3 saniye, PNN 12 saniye yürütme süresi gerektirdi.
- Makale, PNN'in teşhis ve tedavi hatalarını azaltmak için hekimlerce kullanılabilecek en iyi algoritma olduğunu öne sürer.

### 8.5 Kendi uygulama

Açık kaynaklı bir veri kümesi kullanıldı: 400 örnek, 2 sınıf (KBH olan 250, olmayan 150 hasta), 14 sayısal ve 10 kategorik değişken. eGFR ile aşama etiketi üretmek için cinsiyet bilgisi gerekiyordu; veri kümesinde cinsiyet olmadığı için iki sınıflı sınıflandırmayla yetinildi.

Ön işleme: anlamsız (yanlış girilmiş ya da okuma hatasından kaynaklı) değerler temizlendi, bilgi taşımayan kimlik sütunu çıkarıldı, kategorik değişkenlere sayısal değer atandı, örnek sayısı az olduğu için eksik değerler bir tahmin yöntemiyle dolduruldu ve veriler standartlaştırıldı. Öznitelik seçimi için ki-kare testi, karar ağacı, rastgele orman ve PCA kullanıldı ve her biri için ayrı bir veri kümesi oluşturuldu.

Sınıflandırıcılar naive Bayes, karar ağacı, rastgele orman, SVM ve kNN'dir; ölçütler kesinlik, duyarlılık, F-skor ve doğruluktur. Veri %70 eğitim, %15 doğrulama, %15 test olarak ayrıldı; her öznitelik seçme yöntemi için ayrı eğitim, doğrulama ve test kümeleri oluşturuldu ve parametreler doğrulama kümesiyle seçildi (ekrandan, 02:50:00):

- Karar ağacında `min_samples_split` (bir iç düğümün bölünebilmesi için gereken en az örnek sayısı) ayarlandı.
- SVM'de C parametresi ayarlandı: C büyüdükçe hiperdüzlem ile sınır arasındaki marj daralır, küçüldükçe genişler.
- kNN'de komşu sayısı K denenerek seçildi.

Sonuçlarda en iyi başarım, öznitelik seçiminde ki-kare ya da rastgele orman, sınıflandırıcı olarak rastgele orman kullanıldığında ve öznitelik seçimi rastgele orman, sınıflandırıcı SVM olduğunda elde edildi. Skorlar %100'e dayanmıştı.

> **Hocanın vurgusu:** Skorlar %100'e yaklaştığında test için %15 ayırmak farkı görmeyi zorlaştırır; test oranı örneğin %20'ye ya da daha fazlasına çıkarılırsa yöntemler arasındaki fark daha iyi görülebilir.

## 9. Suç Tespiti ve Suçlu Kimliği Belirleme

### 9.1 Sistemin yapısı

Makale, haber kaynaklarından derlenen verilerle suç tespiti ve suçlu kimliği belirleme (CDCI) üzerinedir. Kurumlar bu aramaları elle yaptığı ve analist sayısı az olduğu için böyle bir sisteme ihtiyaç duyulmuştur. Sistemin genel yapısı (ekrandan, 02:55:00):

```text
Kaynaklar (NCRB, CPJ, diğer kaynaklar)
  -> Veri çıkarma (DE) -> Ham veri
  -> Veri ön işleme: temizleme, bütünleştirme, indirgeme
  -> CDCI veritabanı
       -> CDCI sınıflandırma (KNN) -> veritabanı filtreleme -> suçlu kimliği belirleme
       -> CDCI kümeleme (k-means) -> suç kümeleri -> harita API'siyle görselleştirme
       -> WEKA -> suç analizi -> karşılaştırma ve doğrulama
```

Veri 2000-2012 yılları arasındaki haberlerden çıkarılmış, ön işlemeyle 5038 örneğe indirilmiştir (makale ön işleme adımlarını ayrıntılı vermez). Veri kümesinde 35 öznitelik vardır; makalenin kendi veritabanı olduğu için erişilemez.

**Soru (hoca):** Veri kümesinde ne tür nitelikler var? **Cevap:** Suç tarihi, suç türü, suç yılı, suç nedeni, şüpheli ve mağdurla ilgili bilgiler (yaş, cinsiyet, köken, yüz özellikleri, silah türü, uyruk gibi) ve suç yeri. Kümeleme için yalnız yıl, konum ve o yıldaki suç sayısı kullanılır; kimlik belirleme ise yaş ve cinsiyet gibi bilgiler ister. Bu yüzden başka bir açık suç veri kümesinde yalnız kümeleme kısmı denenebildi.

### 9.2 k-means ile suç kümeleme

Dört durum tanımlanmıştır:

- **Durum 1:** konum ve suç türü önemli değildir; bütün ülkedeki suç sayıları kümelenir.
- **Durum 2:** bir konumdaki suç sayıları kümelenir; suç türü önemli değildir.
- **Durum 3:** bir konumdaki belirli türdeki suçların sayısı kümelenir.
- **Durum 4:** bunların genel birleşimi.

Durum 1 örneğinde her yılın suçları bir nokta (yıl, suç sayısı) olarak alınır ve harflerle adlandırılır (2000 için A, 2001 için B, ...). $K = 2$ ile iki grup (G1, G2) oluşturulur (ekrandan, 03:00:00):

- Başlangıç merkezleri: $C_1 = (2002{,}0;\ 233{,}0)$, $C_2 = (2009{,}0;\ 376{,}0)$.
- Her noktanın merkezlere uzaklığı hesaplanıp en yakın merkeze atanır; ilk atamada A, B, C, D, E, H ve I birinci gruba düşer.
- Merkezler yeniden hesaplanır: birinci iterasyonun sonunda $C_1 = (2004{,}17;\ 246{,}16)$, $C_2 = (2007{,}57;\ 508{,}71)$.
- İkinci iterasyonda A, B, C, D, E, H, I, J birinci grupta, F, K, L, M ikinci grupta yer alır.
- Gruplar değişmeyene kadar iterasyon sürer.

<!-- BELİRSİZ: İlk atamadaki grup üyeleri altyazıdan alındı; noktaların tam değerleri karede okunamadığı için atamalar ve yeni merkezler python ile doğrulanamadı. -->

Durum 2'de aynı adımlar bir konum için yapılır. Kümeler harita üzerinde enlem-boylamla gösterilir; suç sayısı 0-50 arası mavi, 50-100 arası sarı, 100'den fazla kırmızı renkle işaretlenir.

### 9.3 kNN ile kimlik belirleme

Bir kullanıcı arayüzünde 35 öznitelikten kolaylık için 6 tanesi girilir, diğerleri boş bırakılır. kNN bu altı özelliğe göre benzer suçları bulur ve kimlik belirleme yapar. Sonuçlar WEKA ile doğrulanmış; doğruluk yaklaşık %93 ile %93,99 arasında bulunmuştur.

Hoca, bu tür bir çalışmanın hangi bölgede hangi suçun daha ağırlıklı işlendiğini bulup önlem almak amacıyla yapılmasının daha anlamlı olabileceğini söyledi. Öğrenci de örneğin suçlunun mesleği ile suç türü arasında ilişki aranabileceğini ekledi. Hoca, hazır suç veri kümelerinin bulunduğunu ve konunun ileride çalışılabilecek bir alan olduğunu belirtti.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Uzunluğu 1000 olan bir dizide ilk 996 elemanın ortalaması 1,5, son dört elemanın ($[10,11,10,11]$) ortalaması 10,5'tir. Sıkıştırma fonksiyonu yerine ortalama kullanarak $CDM(w_i, t') = C(w_i, t') / (C(w_i) + C(t'))$ ölçüsünü normal parça $X = [1,2,1,2]$ ve anormal parça $Y = [10,11,10,11]$ için hesaplayın.

> **Çözüm (derste verilen):** Dizinin ortalaması $(996 \cdot 1{,}5 + 4 \cdot 10{,}5)/1000 = 1{,}536$. $X$ için $1{,}536/(1{,}5 + 1{,}536) \approx 0{,}506$ (slaytta 0,505), $Y$ için $1{,}536/(10{,}5 + 1{,}5) = 0{,}128$. Uyumlu bir parçada değer yaklaşık 0,5 olur; $Y$'nin değeri 0'a yakın olduğundan $Y$ anormaldir.

**Soru 2** (derste sözlü, 00:12:07): nLCS'deki LCS neyin kısaltmasıdır?

> **Çözüm (derste verilen):** Longest common subsequence, yani iki dizinin en uzun ortak alt dizisi.

**Soru 3** (ekrandan, 00:30:00): Yedi alışveriş fişinde ekmek, süt ve bebek bezi 6'şar, bira 4, kola 3 fişte geçiyor; çiftlerin frekansları tabloda verilmiştir (Bölüm 3.5). Destek eşiği 0,3 ise hangi çiftler elenir?

> **Çözüm (derste verilen):** Destek = frekans / 7. Tekli ürünlerin hepsi eşiği geçer (en küçüğü kola, $3/7 \approx 0{,}429$). Çiftlerde (Ekmek, Kola) $2/7 \approx 0{,}286$ ve (Bira, Kola) $1/7 \approx 0{,}143$ eşiğin altında kaldığı için elenir.

**Soru 4** (derste sözlü, 00:52:31): Entropi tabanlı başlangıç yönteminin ön işlem süresi, karşılaştırmadaki hesaplama sürelerine katılmalı mıdır?

> **Çözüm (derste verilen):** Evet. Adil bir karşılaştırma için küme sayısının bulunması, başlangıç merkezlerinin seçilmesi ve K-means'in çalışması bir bütün olarak ölçülmelidir; yalnız bir parçayı ölçmek yanıltıcı olur. Makale bu konuda ayrıntı vermemiştir.

**Soru 5** (derste sözlü, 02:56:13): Suç tespiti makalesindeki veri kümesinde ne tür nitelikler vardır ve kümeleme için hangileri kullanılır?

> **Çözüm (derste verilen):** Suç tarihi, türü, yılı, nedeni, suç yeri ile şüpheli ve mağdura ait yaş, cinsiyet, köken, yüz özelliği, silah türü, uyruk gibi bilgiler. Kümeleme için yalnız yıl, konum ve o yıldaki suç sayısı kullanılır.

## Dersin Toparlaması

Bu oturumda sekiz makale sunumuyla dönem boyunca görülen yöntemlerin uygulamaları incelendi. Anomali ve aykırı değer tespiti iki farklı veri türünde ele alındı: ayrık dizilerde benzerlik (nLCS), sıkıştırma (CDM) ve kalıp frekansı ölçüleri, IoT sensör verisinde ise özyinelemeli PCA ve SPE skoru. Belirsiz yörünge madenciliği, Apriori'deki destek eşiğiyle budama fikrinin olasılıksal olaylara taşınmış hâli olarak görüldü. K-means'in küme sayısı ve başlangıç merkezi sorunlarına geçerlik indeksleriyle oylama ve entropi tabanlı başlangıç önerildi; suç verisinde k-means ve kNN'nin birlikte kullanımı gösterildi. Derin öğrenme tarafında nesne tespitindeki CNN mimarileri (AlexNet, VGG, GoogLeNet, ResNet) ve tek aşamalı-iki aşamalı tespit ayrımı ile radyo işareti sınıflandırmada ResNet'in üstünlüğü ele alındı; sağlık verisinde ise PNN, RBF, SVM ve MLP karşılaştırıldı.

Sunumlardaki tartışmaların ortak dersi değerlendirme düzeniydi: karşılaştırmaların bütün işlem süresini kapsaması, yalnız süre ve iterasyonla değil doğru kümeleme ya da sınıflandırma başarısıyla değerlendirme yapılması, skorlar tavana dayandığında test kümesinin büyütülmesi ve bir yöntemi geliştirmeden önce olduğu gibi uygulayıp sınamak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
