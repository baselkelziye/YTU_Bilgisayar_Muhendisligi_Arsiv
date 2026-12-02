# Ders 9 Genişletilmiş Notu: Destek Vektör Makineleri ve Yapay Sinir Ağları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın. Ders hibrit yapıldı (sınıf + Zoom) ve büyük ölçüde İngilizce anlatıldı. Altyazının Türkçe kısımları çoğu yerde anlamsız Whisper tekrarlarından oluşuyor; bu boşluklar slayt ve çizim karelerinden tamamlandı. Karelerde de görünmeyen ayrıntılar BELİRSİZ olarak işaretlendi.

## İçindekiler

- 1. Doğrusal Ayrılabilirlik
- 2. En İyi Ayırıcıyı Seçme Problemi
- 3. Destek Vektörleri ve SVM
- 4. Yumuşak Marjlı SVM
- 5. Doğrusal Olmayan Veri ve Çekirdekler
- 6. Gauss (RBF) Çekirdeği ile Dönüşüm
- 7. Yaygın Çekirdekler
- 8. Düzenlileştirme: C ve Gamma
- 9. Çok Sınıflı SVM
- 10. SVM Özeti
- 11. Yapay Sinir Ağlarına Giriş ve Ağ Türleri
- 12. Nöron, Algılayıcı ve Lojistik Regresyon
- 13. Çok Katmanlı Algılayıcı ve Derin Öğrenme
- 14. Eğitim: İleri Geçiş, Maliyet ve Geri Yayılım
- 15. Gradyan İnişi ve Stokastik Gradyan İnişi
- 16. Aktivasyon Fonksiyonları
- 17. Sinir Ağlarının Güçlü ve Zayıf Yanları

## 1. Doğrusal Ayrılabilirlik

Ders, önceki derste işlenen Naive Bayes ve Bayesçi yöntemlerden sonra sınıflandırma konusunun devamı olarak açıldı. Bu dersin ilk yeni algoritması destek vektör makineleridir (Support Vector Machines, SVM). Hoca SVM'in yalnız sınıflandırmada değil regresyon görevlerinde de kullanılabildiğini belirtti.

Temel fikir tahtada bir örnekle anlatıldı (ekrandan, 00:05:00). İki boyutlu bir düzlemde bir grup kırmızı nokta "fraud" (dolandırıcılık), bir grup siyah nokta "no fraud" olarak etiketlenmiştir. Sınıfı bilinmeyen yeni bir test noktası geldiğinde bu noktanın hangi sınıfa ait olduğuna hızlıca karar vermek istenir.

İki sınıfı tam olarak ayıran bir doğru bulunabildiğini düşünelim. Bu durumda veri noktalarının hepsi unutulabilir; yalnız doğruya bakmak yeterlidir. Test noktası doğrunun bir tarafındaysa "fraud", öbür tarafındaysa "no fraud" denir. Yani doğrunun kendisi sınıflandırıcıdır, model bu doğrudur.

Ayırıcının biçimi verinin boyutuna bağlıdır:

- 1 boyutlu veride tek bir nokta yeter; noktanın sağı bir sınıf, solu diğer sınıftır.
- 2 boyutlu veride bir doğru gerekir.
- 3 boyutlu veride bir düzlem gerekir.
- Daha yüksek boyutlarda da doğrusal bir ayırıcı (hiperdüzlem) bulunabilir; yalnız görselleştirmek zordur.

## 2. En İyi Ayırıcıyı Seçme Problemi

Hoca daha sonra iki sınıfın birbirine yakın durduğu bir durum çizdi ve sordu: bu sınıfları ayıran bir doğru bulunabilir mi? Doğrular farklı yerlerden çizilebilir, hatta sınıfların içinden geçebilir; ama bir ayırıcı bulmak, iyi bir sınıflandırıcı bulmak anlamına gelmez. Asıl soru, ayırıcının sınıflandırıcı olarak yeterince iyi olup olmadığıdır.

İkinci sorun, kaç farklı doğrunun çizilebileceğidir. Cevap sonsuzdur. O halde bunlardan hangisinin en iyi olduğuna karar vermek gerekir ve bu bir optimizasyon problemidir. Hoca ilk akla gelen hata ölçüsünü tahtaya yazdı (ekrandan, 00:15:00):

$$\min \sum_{i=1}^{n} (y_i' - y_i)^2$$

Burada $y_i'$ tahminler, $y_i$ gerçek değerlerdir.

<!-- BELİRSİZ: 00:12:29-00:14:09 arasında altyazı anlamsız tekrarlardan oluşuyor; bu aralıkta tahtada çizilen ek doğrular dışında söylenenler çıkarılamadı. -->

Hoca öğrencilere sezgilerini sordu: hangi doğru seçilmeli, ne tür bir eşik kullanılmalı? Bir öğrenci her sınıfın merkez noktasını (centroid) bulup iki merkez arasındaki uzaklığın ortasından doğru geçirmeyi önerdi. Hoca bunun bu örnekte işe yarayabileceğini ama genel bir çözüm olmadığını gösterdi: sınıflar düzensiz, içbükey biçimliyse merkez nokta sınıfın gerçek sınırından uzakta bir yere düşebilir ve ortalama uzaklıktan geçen doğru yanlış yerde kalır.

## 3. Destek Vektörleri ve SVM

Başka bir öğrenci sınır (marjinal) noktaların daha önemli olduğunu söyledi; hoca bunun iyi bir nokta olduğunu belirtti. Bu fikrin anlamı, bütün noktaların doğrunun konumuna eşit katkı yapmamasıdır. Sınıfın gerisinde, karşı sınıftan uzakta duran noktaların doğrunun yerine pek etkisi yoktur. Karşı sınıfa en yakın noktalar ise belirsizliğin ve olası hataların kaynağıdır; doğrunun konumunu bunlar belirlemelidir.

Bu sınır noktalarına destek vektörleri (support vectors) denir; her veri noktası bir vektör olduğu için bu adı alırlar (ekrandan, 00:25:00). Destek vektörlerinden uzaktaki noktaların doğrunun konumuna etkisi yoktur. Algoritma, destek vektörlerine dayanan bu doğrusal ayırıcıdan adını alır: destek vektör makinesi. Hoca "makine" sözcüğünün burada yalnızca sınıfları ayıran bu doğruyu ifade ettiğini söyledi. Aranan ayırıcı, iki sınıf arasındaki marjı en büyük yapan ayırıcıdır.

Hoca doğrunun neden iki sınıfın tam ortasında olması gerektiğini de anlattı. Doğru kırmızı sınıfa çok yaklaştırılırsa, kırmızı bölgeye düşen ama doğrunun mavi tarafında kalan yeni noktalar mavi olarak sınıflanır. Doğru maviye yaklaştırılırsa bütün maviler doğru sınıflanır ama bu kez kırmızı tarafta benzer hatalar oluşur.

<!-- BELİRSİZ: 00:24:28-00:29:16 arasında altyazının büyük kısmı anlamsız tekrar; doğrunun iki yöne kaydırılması örneği dışında söylenenler çıkarılamadı. -->

SVM'in tarihçesi slaytta özetlendi (ekrandan, 00:30:00). SVM'ler V. Vapnik tarafından 1990'larda geliştirildi ve en geniş doğrusal ayrımı sağlayacak doğruyu belirler. Hoca, diğer yapay zekâ algoritmalarının çoğu 1950'ler-1970'lerde ortaya çıktığı için SVM'in en genç algoritmalardan biri olduğunu; derin öğrenmenin son yıllardaki başarısına kadar en başarılı algoritmalardan biri sayıldığını söyledi. Slayttaki diğer maddeler:

- Aykırı değerlere dayanıklıdır (outlier resistant).
- Hem teoride hem pratikte iyi çalışan bir yöntemdir.
- Görüntü verisindeki başarısıyla ünlenmiştir; el yazısı tanımada sinir ağlarıyla karşılaştırılabilir sonuçlar verir.

Sonraki slayt SVM'in üç büyük fikrini sıralar:

- Optimizasyon kullanarak daha az hataya açık bir çözüm (örneğin bir hiperdüzlem) bulmak.
- En geniş marjı belirleyerek genelleme yeteneğini artırmak.
- Çekirdek (kernel) yöntemiyle vektör uzayını genişletip birçok özelliği içine almak.

## 4. Yumuşak Marjlı SVM

Gerçek veriler her zaman temiz ve kolay ayrılabilir değildir. Hoca, sınıfların büyük ölçüde ayrıldığı ama birkaç kırmızı noktanın siyah tarafta, birkaç siyah noktanın kırmızı tarafta kaldığı bir veri gösterdi. Normalde bu veride doğrusal ayırıcı kullanılamaz, çünkü SVM verinin doğrusal olarak ayrılmasını bekler.

Bunun için bir ipucu verildi: hatalı örnekler çoksa algoritma iyi çalışmaz; ama az sayıdaysa bu hatalarla yaşanabilir. SVM'in bu duruma uygun sürümüne yumuşak marj (soft margin) denir. Burada belli bir eşiğe kadar bazı noktaların karşı tarafa geçmesine izin verilir. Bu izni sağlayan değişkenlere gevşek değişkenler (slack variables) denir.

Slayttaki formül (ekrandan, 00:35:00):

$$\text{minimize}_{\mathbf{w},b,\xi} \ \sum_j \xi_j \quad \text{kısıt:} \quad (\mathbf{w}\cdot\mathbf{x}_j + b)\,y_j \ge 1 - \xi_j,\quad \forall j,\ \xi_j \ge 0$$

Slayttaki çizimde ayırıcı $\mathbf{w}\cdot\mathbf{x} + b = 0$, marj sınırları $\mathbf{w}\cdot\mathbf{x} + b = +1$ ve $\mathbf{w}\cdot\mathbf{x} + b = -1$ doğrularıdır; marjın içine ya da karşı tarafa geçen noktaların sapmaları $\xi_1, \xi_2, \xi_3, \xi_4$ olarak gösterilmiştir. Her veri noktası için kural şudur:

- Marj değeri 1 veya daha büyükse ceza yoktur.
- Marj değeri 1'den küçükse doğrusal ceza uygulanır.

<!-- BELİRSİZ: Slayttaki amaç fonksiyonunun bir kısmı kalemle üzerine yazılmış; karede yalnız "minimize" ve kırmızıyla eklenmiş $\sum_j \xi_j$ okunuyor. -->

> **Ders sonrası not:** Slaytta bu problem için "Again there is a linear programming problem" yazıyor. Standart yumuşak marjlı SVM'de amaç fonksiyonu $\lVert \mathbf{w}\rVert^2$ terimini de içerdiği için bu problem büyük olasılıkla ikinci dereceden (quadratic) programlama problemidir.

> **Ek bilgi (derste anlatılmadı):** Yumuşak marjlı SVM'in yaygın biçimi $\min \frac{1}{2}\lVert \mathbf{w}\rVert^2 + C\sum_j \xi_j$ şeklindedir. İlk terim marjı genişletir (marj genişliği $2/\lVert \mathbf{w}\rVert$'dir), ikinci terim sapmaları cezalandırır. Bölüm 8'de anlatılan C parametresi bu iki hedef arasındaki dengeyi kurar.

## 5. Doğrusal Olmayan Veri ve Çekirdekler

Ardından hoca doğrusal ayrılamayan bir örnek gösterdi: içte bir sınıf, çevresinde halka biçiminde diğer sınıf. Bir öğrenci veriyi 3 boyuta taşıyıp bir hiperdüzlemle ayırmayı önerdi. Hoca 3 boyuta çıkmanın tek başına doğrusal ayrılabilirliği garanti etmediğini, başka bir şey de yapmak gerektiğini söyledi. Başka bir öğrenci düz bir doğru kullanmak zorunda olmadığımızı söyledi. Hoca bir polinom ya da küre gibi bir şekil kullanılabilseydi bu örnekte işe yarayacağını, ama SVM'in doğrusal bir ayırıcı bulmak zorunda olduğunu hatırlattı. Çözüm çekirdeklerdir (kernels).

Slaytta bu fikir şöyle verilir (ekrandan, 00:40:00): veri doğrusal olarak ayrılamıyorsa çekirdek hilesi (kernel trick) ile bir çözüm bulunabilir. Örnekte ikinci dereceden (quadratic) bir çekirdek, orijinal $x$ uzayında doğrusal olmayan bir ayırıcıya karşılık gelir. Sonraki slaytta veri çekirdekle daha yüksek boyuta taşınır:

$$\Phi : \begin{pmatrix} x_1 \\ x_2 \end{pmatrix} \to \begin{pmatrix} x_1^2 \\ x_2^2 \\ \sqrt{2}\,x_1 x_2 \end{pmatrix}, \qquad \mathbb{R}^2 \to \mathbb{R}^3$$

Dönüşümden sonra veri 3 boyutta bir düzlemle doğrusal olarak ayrılabilir; bu yüzden problem yine doğrusal sınıflandırma ile çözülebilir.

> **Ek bilgi (derste anlatılmadı):** Bu dönüşümde iki vektörün iç çarpımı $\Phi(x)\cdot\Phi(z) = (x\cdot z)^2$ olur. Yani dönüşümü açıkça hesaplamadan, orijinal uzaydaki iç çarpımın karesini almak aynı sonucu verir. "Çekirdek hilesi" adı buradan gelir ve Bölüm 7'deki $(u\cdot v)^d$ çekirdeğinin $d = 2$ durumudur.

## 6. Gauss (RBF) Çekirdeği ile Dönüşüm

Aradan sonra hoca konuyu sınıftaki tahtada sürdürdü (ekrandan, 01:05:00 ve 01:10:00). Ortada yeşil noktalardan oluşan bir sınıf, çevresinde mavi noktalar vardır. Hiçbir doğru bu iki sınıfı başarıyla ayıramaz, çünkü veri doğrusal değildir. Yapılacak şey bir çekirdek tipi seçmektir. Çekirdekler, verinin başka bir biçimde temsil edilmesi için uygulanan matematiksel denklemler ya da dönüşümlerdir. Tahtada bu $d' = K(\text{veri noktaları})$ diye gösterildi.

Halkanın merkezine bir işaret noktası (landmark) $l$ konur. Her nokta ya da vektör $v$ için Gauss çekirdeği uygulanır. Tahtaya yazılan biçim:

$$K = \frac{1}{e^{\lVert v - l \rVert^2 / 2\sigma^2}}$$

Bu ifade $\exp\left(-\lVert v - l\rVert^2 / 2\sigma^2\right)$ ile aynıdır.

Fonksiyonun davranışı iki uç durumla açıklandı:

- $v$ işaret noktasıyla aynıysa aralarındaki uzaklık 0'dır. Üs 0 olur ve $K = 1/e^0 = 1/1 = 1$ çıkar. Yani işaret noktasının tam üzerindeki ya da çok yakınındaki noktalar 1 değerine taşınır.
- $v$ işaret noktasından uzaksa üs büyük bir sayı olur. Hoca uzaklığın 5 olduğu bir örnek verdi: karesi 25'tir ve $e^{25}$ çok büyük bir sayıdır, bu yüzden $1/e^{25}$ neredeyse 0'dır (ara adım: $e^{-25} \approx 1.4 \times 10^{-11}$, python ile kontrol edildi).

<!-- BELİRSİZ: 01:09:14-01:09:42 arasındaki sayısal örnekte $2\sigma^2$'nin hangi değerle alındığı altyazıdan çıkmıyor; üssün 25 olduğu söyleniyor. -->

Sonuçta tahtadaki ikinci eksen takımında 0 ve 1 düzeyleri çizildi: işaret noktasına yakın yeşil noktalar 1 düzeyine, uzak mavi noktalar 0 düzeyine yerleşir. Artık bu iki düzey arasından geçen bir doğru iki sınıfı kolayca ayırır: doğrunun üstündekiler yeşil, altındakiler mavidir. Hoca bunun, veriyi gerçekten başka bir boyuta taşımasak da daha yüksek boyuta yansıtmışız gibi bir biçim ortaya çıkardığını söyledi.

Daha sonra slayttaki görsel gösterildi: dönüşümden sonra mavi noktalar kenarlarda, kırmızı çekirdek noktaları bir tarafta toplanır ve bir düzlem iki grubu ayırır. Düşük boyutta doğrusal ayrılamayan veri, yüksek boyutta ayrılabilir hale gelir.

### 6.1 Birden Çok Küme: Birden Çok İşaret Noktası

Hoca sonra Microsoft Whiteboard'a dönüp iki ayrı kümenin olduğu bir veri çizdi (ekrandan, 01:20:00). Kırmızı noktalar iki ayrı küme oluşturur, siyah noktalar çevrededir; küme sayısı ikiden fazla da olabilir. Bu durumda yine çekirdek fikri kullanılır, ama birden çok çekirdek ve birden çok işaret noktasıyla: birinci kümenin merkezinde $l_1$, ikinci kümenin merkezinde $l_2$ vardır ve iki çekirdek tanımlanır:

$$k_1 = \frac{1}{e^{\lVert v - l_1\rVert^2 / 2\sigma^2}}, \qquad k_2 = \frac{1}{e^{\lVert v - l_2\rVert^2 / 2\sigma^2}}, \qquad K = k_1 + k_2$$

<!-- BELİRSİZ: Tahtada ve konuşmada $k_1$ ile $k_2$'nin işaret noktası indisleri yer yer karışık yazılmış/söylenmiş; burada her çekirdek kendi işaret noktasıyla yazıldı. -->

Örnekte nokta $l_2$'ye yakındır. $k_2$ teriminde uzaklık 0'a yakın olduğu için $k_2 \approx 1/e^0 = 1$ olur. $k_1$ teriminde ise uzaklık büyüktür; tahtada üs 50 gibi büyük bir değer olarak yazıldı ve $1/e^{50} \approx 0$ bulundu (ara adım: $e^{-50} \approx 1.9 \times 10^{-22}$, python ile kontrol edildi). Toplam çekirdek çıktısı yaklaşık 1 olur.

Sonuç olarak yalnız kırmızı noktalar, hangi işaret noktasına yakın olurlarsa olsunlar, 1 düzeyine yerleşir. Siyah noktalar iki işaret noktasından da uzak olduğu için, nerede bulunduklarından bağımsız olarak 0 düzeyinde kalır.

## 7. Yaygın Çekirdekler

Hoca farklı veri biçimleri için farklı çekirdeklerin uygun olduğunu söyledi ve slayttaki listeyi açıkladı (ekrandan, 01:15:00):

- $d$ boyutlu polinomlar: $K(u, v) = (u \cdot v)^d$
- $d$'ye kadar polinomlar: $K(u, v) = (u \cdot v + 1)^d$
- Gauss çekirdeği: $K(\vec u, \vec v) = \exp\left(-\dfrac{\lVert \vec u - \vec v\rVert_2^2}{2\sigma^2}\right)$; slaytta paydaki terim için "Öklid uzaklığı" notu düşülmüştür.
- Sigmoid: $K(u, v) = \tanh(\eta\, u \cdot v + \nu)$
- Radyal tabanlı ve daha birçok çekirdek türü vardır; aktif bir araştırma alanıdır.

Polinom biçimli verilerde belli bir dereceye kadar polinom çekirdekleri kullanılır. Yuvarlak, Gauss biçimli kümelerde Gauss çekirdeği daha anlamlıdır; bu çekirdeğin diğer adı radyal tabanlı fonksiyon (RBF) çekirdeğidir. Veri sigmoid biçimine benziyorsa sigmoid çekirdeği kullanılabilir. Hoca, veriye göre kendi çekirdeğinizi de üretebileceğinizi, farklı çekirdekleri deneyip en iyi çalışanı seçmeniz gerektiğini söyledi. Sonraki slaytta doğrusal, polinom ve RBF çekirdeklerinin ürettiği karar sınırları ve destek vektörleri görsel olarak karşılaştırılır.

## 8. Düzenlileştirme: C ve Gamma

<!-- BELİRSİZ: 01:22:01-01:22:48 arasında C parametresinin tanıtıldığı slayt karelerde görünmüyor; anlatım altyazıdan kuruldu. -->

İlk parametre maliyet (cost) parametresi C'dir. C, algoritmanın yanlış sınıflanan noktaları ne kadar cezalandıracağını belirler. C büyükse algoritma bu yanlış noktaları sınıflandırma çizgisinin doğru tarafına almak için çok uğraşır ve karmaşık bir sınır çizer. Bu yüzden çok büyük C aşırı uyuma (overfitting) yol açar.

Belli bir maliyete izin vermek iyidir, çünkü bir miktar düzenlileştirme (regularization) de isteriz: bazı noktalar hatalı kalsa da çizgi düzgündür, hatalara esneklik tanınırken aşırı uyum önlenir. Test verisinde de bu bölgelere düşen noktalar olabilir. Öte yandan çok küçük C de iyi değildir; bu durumda model çizginin yanlış tarafında çok sayıda hatalı noktayı kabul eder. Aranan, genellenebilir ve doğru ama aşırı uyum yapmayan ara bir değerdir.

İkinci parametre gammadır ve yalnız RBF (Gauss) çekirdeğine özgüdür. Gamma, çekirdek fonksiyonundaki üssü çarpan bir parametre olarak tahtada gösterildi. Slayttaki açıklama (ekrandan, 01:25:00):

- RBF çekirdeğinin gamma parametresi, model tarafından destek vektörü olarak seçilen örneklerin etki yarıçapının tersi olarak görülebilir.
- Modelin davranışı gamma parametresine çok duyarlıdır.
- Gamma çok büyükse destek vektörlerinin etki alanı yalnız destek vektörünün kendisini kapsar ve C ile hiçbir düzenleme aşırı uyumu önleyemez.
- Gamma çok küçükse model çok sınırlı kalır ve verinin karmaşıklığını ya da "biçimini" yakalayamaz; seçilen her destek vektörünün etki alanı bütün eğitim kümesini kapsar.

<!-- BELİRSİZ: 01:25:47-01:27:30 arasında gammanın büyük ve küçük değerleri için tahtada çizilen örneğin anlatımı altyazıda anlamsız tekrarlardan oluşuyor. -->

> **Ek bilgi (derste anlatılmadı):** Kütüphanelerde RBF çekirdeği genellikle $K(u,v) = \exp(-\gamma \lVert u - v\rVert^2)$ biçiminde yazılır. Bu yazımda $\gamma = 1/(2\sigma^2)$'dir; yani büyük gamma küçük $\sigma$ (dar etki alanı), küçük gamma büyük $\sigma$ (geniş etki alanı) demektir.

## 9. Çok Sınıflı SVM

Şimdiye kadar yalnız iki sınıf ele alındı. İkiden fazla sınıf varsa SVM kullanılabilir mi? Cevap evettir; farklı yaklaşımlar vardır ama en basiti bire karşı hepsi (one-versus-all) sınıflandırıcısıdır.

Slayttaki örnekte üç sınıf vardır: eksiler, artılar ve daireler (ekrandan, 01:25:00, sonraki slayt önizlemesi). Bu üç sınıf tek bir doğruyla ayrılamaz; en az üç sınıflandırıcı gerekir. Bir doğru eksileri diğer her şeyden, bir doğru daireleri diğer her şeyden, bir doğru da artıları diğer her şeyden ayırır. Sonunda üç sınıflandırıcı birlikte kullanılarak bir noktanın hangi bölgeye düştüğü belirlenir; örneğin nokta dairelerin bölgesine düşüyorsa "daire" denir. Yani SVM'i çok sınıfa genişletmek için yalnız daha fazla sınıflandırıcı eğitmek gerekir.

## 10. SVM Özeti

Slayttaki özet (ekrandan, 01:30:00):

- SVM iyi doğruluk sunar ve Naive Bayes algoritmasından daha hızlı tahmin yapar.
- Karar aşamasında daha az eğitim noktası (yalnız destek vektörleri) kullandığı için daha az bellek kullanır.
- Belirgin bir ayrım marjı olan ve yüksek boyutlu uzaylarda iyi çalışır.
- Uzun eğitim süresi nedeniyle büyük veri kümelerine pek uygun olmayabilir; Naive Bayes'e göre eğitimi daha uzun sürer.
- Çakışan sınıflarda kötü çalışır ve kullanılan çekirdek türüne duyarlıdır.

## 11. Yapay Sinir Ağlarına Giriş ve Ağ Türleri

Sorular alındıktan sonra derste yeni bir algoritmaya, yapay sinir ağlarına geçildi. Sinir ağları da hem regresyon hem sınıflandırma için kullanılır. Hoca önce derste şimdiye kadar işlenen algoritmaları hatırlattı: en yakın komşu algoritmaları, karar ağacı tabanlı algoritmalar, Naive Bayes ve destek vektör makineleri.

Slaytta üç temel sinir ağı türü verilir (ekrandan, 01:35:00):

- Çok katmanlı algılayıcı (Multi Layer Perceptron, MLP): klasik, sade, genel amaçlı sinir ağı.
- Özyinelemeli sinir ağı (Recurrent Neural Network, RNN): sıralı veri için.
- Evrişimli sinir ağı (Convolutional Neural Network, CNN): görüntü işleme için.

### 11.1 Sıralı Veri ve RNN

Sıralı veride veri noktaları arasında bağımlılık vardır; bu yüzden noktalar eğitimde birbirinden bağımsız ele alınamaz. Doğal dil verisi bunun tipik örneğidir. Hoca "I love data mining" cümlesini yazdı ve aynı kelimelerin yerlerini değiştirdi: "data love mining I". Kelimeler aynıdır, ama anlam aynı değildir; kelimelerin konumu değişince veri başka bir şeye dönüşür.

Zaman serileri de böyledir. Örneğin bir şirketin hisse fiyatı inip çıkan bir eğridir; bugünden yarının fiyatını tahmin etmek için önceki değerlerin sırası önemlidir. DNA verisi de sıralıdır; elemanların yeri değiştirilemez. MLP veri noktaları arasında bağımlılık varsaymadığı için bu verilere doğrudan uygulanamaz. RNN'ler sıralı veride çalışmak için tasarlanmış özel bir sinir ağı biçimidir.

### 11.2 Görüntüler ve CNN

CNN'ler daha karmaşık ve özel bir sinir ağı türüdür; tipik olarak görüntü işlemede kullanılır. Hoca slaydın üzerine 64x64 piksellik bir görüntü çizdi ve içine el yazısıyla bir "3" yazdı (ekrandan, 01:40:00). Algoritma bunun 3 mü yoksa 8 mi olduğunu nasıl öğrenir? CNN her pikseli ele alır ve piksellerin konumuyla ilgili uzaysal bilgiyi kullanır: bir rakamın belli bölgelerinde belli biçimlerin bulunması beklenir. Aynı rakam çok farklı biçimlerde yazılabildiği halde (3 birçok şekilde yazılabilir) CNN bu uzaysal örüntüleri öğrenir.

<!-- BELİRSİZ: 01:39:23-01:41:43 arasında CNN'in pikselleri nasıl işlediğine dair anlatımın büyük kısmı altyazıda anlamsız tekrarlardan oluşuyor. -->

Özetle MLP genel amaçlı, RNN sıralı veri için, CNN görüntü işleme içindir. Slayttaki uygulama listesi: görüntü işleme, doğal dil işleme, zaman serisi tahmini ve binlerce farklı uygulama.

## 12. Nöron, Algılayıcı ve Lojistik Regresyon

Yapay sinir ağları fikrini gerçek beyinlerden alır; insan beyninde de nöronlar ve bağlantıları vardır. Hoca biyolojiye girmeyeceklerini belirtti. Yapay sinir ağında her nöron tek bir sayı tutar ve bir fonksiyon uygular. Nöron birden çok girdiyi alır, bunları tek bir değere dönüştürür ve bu değeri sonraki nörona aktarır. Sonunda son sınıflandırma ya da regresyonun yapıldığı çıktıya ulaşılır. Kısacası birden çok girdi vardır, her girdinin farklı bir ağırlığı vardır ve sonunda çıktıyı belirlemek için bir fonksiyon uygulanır.

Slayttaki algılayıcı (perceptron) çizimi (ekrandan, 01:45:00): girdiler $x_0, x_1, x_2, \dots, x_n$, ağırlıklar $w_0, w_1, w_2, \dots, w_n$, değeri 1 olan bir yanlılık (bias) girdisi ve ağırlığı $b$; bunlar bir toplam ($\Sigma$) düğümünde birleşir ve doğrusal olmayan bir fonksiyondan (non-linearity) geçer. Sonraki slayttaki ileri geçiş formülleri:

$$a(x) = b + \sum_i w_i x_i = b + \mathbf{w}^T\mathbf{x}, \qquad h(x) = g(a(x)) = g\left(b + \sum_i w_i x_i\right)$$

Burada $\mathbf{w}$ ağırlıklar (parametreler), $b$ yanlılık terimi, $g(\cdot)$ aktivasyon fonksiyonudur.

### 12.1 Tek Nöron = Lojistik Regresyon

Hoca tek bir nöronun lojistik regresyonla tamamen aynı olduğunu vurguladı. Tahtadaki örnekte $A_1, A_2, A_3, \dots, A_n$ girdileri bir nörona bağlanır ve nöron bir kişinin dolandırıcılık yapıp yapmayacağına dair tek bir cevap üretir. Girdiler kişinin özellikleridir: yaş (örnekte 40), medeni durum (1), eğitim yılı (9) ve maaş (10.000). Her girdinin bir ağırlığı vardır ($W_1, W_2, \dots, W_n$); ağırlık o özelliğin sonuca etkisini belirler. Örneğin maaşın etkisi büyükse ağırlığı da büyük olur.

<!-- BELİRSİZ: Tahtada girdiler ve ağırlıkların harfleri sözlü anlatımda karışık söylendi (girdiler için önce W, sonra A kullanıldı); ağırlık örneği olarak "1.9" geçiyor ama hangi özelliğe ait olduğu altyazıdan çıkmıyor. -->

Nöronun bir $f$ fonksiyonu vardır; buna aktivasyon fonksiyonu denir. Aktivasyon fonksiyonu verinin nöronu "ateşleyip" büyük ya da küçük bir sayı üretip üretmeyeceğini belirler. Lojistik regresyonda bu fonksiyon sigmoid fonksiyonudur. Slayttaki formüller (ekrandan, 01:50:00):

$$h_{w,b}(x) = f(w^T x + b), \qquad f(z) = \frac{1}{1 + e^{-z}}$$

Burada $z$ girdilerin ağırlıklı doğrusal birleşimidir:

$$z = \sum_{i=1}^{n} A_i w_i = A_1 w_1 + A_2 w_2 + \dots + A_n w_n$$

> **Ders sonrası not:** Hoca sigmoidi önce sözlü olarak "1 bölü e üzeri z" diye söyleyip hemen düzeltti; doğru biçim slayttaki $f(z) = 1/(1 + e^{-z})$'dir.

Sigmoid her zaman 0 ile 1 arasında bir değer üretir; grafiği $z$ büyüdükçe 1'e, küçüldükçe 0'a yaklaşan S biçimli bir eğridir ve $z = 0$ noktasında 0.5 değerini alır. Sınıflandırmada kullanımı basittir: kişi dolandırıcıysa algoritma 1'e yakın bir değer (örneğin 0.9) üretmelidir, değilse 0'a yakın bir değer. 0.5'ten büyük değerler "fraud", küçük değerler "no fraud" olarak sınıflanır.

<!-- BELİRSİZ: 01:52:13'te "no fraud" için verilen örnek değer altyazıda "25" olarak geçiyor; büyük olasılıkla 0.25 kastedildi. -->

Algoritma hangi kişilerin dolandırıcılık yapacağını nereden öğrenir? Elimizde $A_1, \dots, A_n$ değerleri ve gerçek sonucu $Y$ (0 ya da 1) bilinen eğitim verisi vardır. Ağırlıklar, algoritmanın toplam hatası (maliyet fonksiyonu) en küçük olacak şekilde ayarlanır. Bu da bir en küçükleme problemidir.

## 13. Çok Katmanlı Algılayıcı ve Derin Öğrenme

Sinir ağı, lojistik regresyonun genelleştirilmiş ya da genişletilmiş sürümüdür. Tek nöron yerine bir ağ vardır: girdiler birçok nörona, nöronlar da sonraki katmandaki nöronlara bağlıdır. Tahtadaki çizimde (ekrandan, 02:00:00) solda girdi katmanı (input), sağda çıktı katmanı (output), aradaki bütün katmanlar gizli katmanlardır (hidden layers).

Slayttaki MLP formülleri (ekrandan, 02:05:00):

- Gizli katman ön aktivasyonu: $a(x) = b^{(1)} + W^{(1)}x$, yani $a(x)_i = b_i^{(1)} + \sum_j W_{i,j}^{(1)} x_j$
- Gizli katman aktivasyonu: $h(x) = g(a(x))$
- Çıktı katmanı aktivasyonu: $o(x) = o\left(b^{(2)} + w^{(2)T} h^{(1)} x\right)$

Derin öğrenme, algoritmada çok sayıda gizli katman bulunmasıdır. Problem çok karmaşıksa çok parametreye, yani çok sayıda nörona ya da katmana ihtiyaç duyulur. Hoca bunu konut fiyatı örneğiyle açıkladı. Bütün konutların fiyatını belirleyen tek bir model geliştirmek istiyorsunuz. Binanın yaşı iyi bir parametre olabilir (yeni bina daha pahalı olabilir), konum gibi başka bilgiler de vardır. Ama konut tipleri çok farklıdır: bir gecekondunun girdileri ağdaki belli nöronları güçlü şekilde etkinleştirir, yüksek katlı bir konutun girdileri başka nöronları. Veri karmaşık ve çeşitliyse sığ ya da küçük modeller bütün bu çeşitliliği yakalayamayabilir; bu durumda derin öğrenmeye ihtiyaç duyulur. Görüntü işleme gibi problemler de çok karmaşıktır. Diğer durumlarda birkaç katman yeterli olabilir, hatta sinir ağına hiç gerek olmayabilir.

Tek nöron lojistik regresyona benzer ve sonuç üretir, ama ağ bir kara kutu gibidir: girdi değerleri, her özelliğin ağırlığı ve aktivasyon fonksiyonu vardır; ağırlıklar en iyi değerler bulunana kadar artırılır ya da azaltılır ve sonunda çıktının 1 mi 0 mı olduğu belirlenir. Çıktı bir olasılık olarak da yorumlanabilir; örnekte yüzde 69 başarısız olma, yüzde 31 başarılı olma olasılığı gibi.

## 14. Eğitim: İleri Geçiş, Maliyet ve Geri Yayılım

Bilgi bir nörondan başka bir katmandaki nörona nasıl aktarılır? İleri geçişte (forward pass) girdiler ağırlıklarıyla çarpılır, aktivasyon fonksiyonu sonucu belirler (örnekte 0.96) ve sonraki nöron bu değeri girdi olarak alır. Her çıktı bir tahmindir.

Sonra tahmin gerçek değerle karşılaştırılır. Hocanın örneği:

- Verilen: gerçek değer $y = 1$, modelin tahmini $y' = 0.73$.
- İşlem: bu örneğin hatası $e_i = y - y' = 1 - 0.73$.
- Sonuç: $e_i = 0.27$ (python ile kontrol edildi).

Bu işlem bütün veri noktaları için yapılır ($e_1, e_2, e_3, e_4, \dots$) ve tek bir hata değil, eğitim verisindeki toplam hata en küçüklenmeye çalışılır. Maliyet fonksiyonu tahtada şöyle yazıldı:

$$\text{Cost} = \sum_{i=1}^{n} (y_i - y_i')^2$$

Slayttaki geri yayılım şemasında (ekrandan, 02:15:00) girdiler $X_1, \dots, X_m$, ağırlıklar $W_1, \dots, W_m$, nöron $\phi\left(\sum_{i=1}^{m} w_i x_i\right)$, çıktı $\hat y$ ve gerçek değer $y$ vardır; tek örnek için maliyet $C = \frac{1}{2}(\hat y - y)^2$ olarak verilir. Hocanın örneğinde bu değer $\frac{1}{2}(0.73 - 1)^2 \approx 0.036$ olur (ara adım eklendi, python ile kontrol edildi).

Geri yayılımda (backpropagation) ters yöne gidilir. İlk ağırlık takımıyla belli bir hata üretilmiştir. Öğrenme aşamasında her ağırlık öğrenme oranı (learning rate) adlı parametreye bağlı olarak biraz artırılır ya da azaltılır; örneğin $w_1$ öğrenme oranı kadar azaltılır, $w_2$ öğrenme oranı kadar artırılır. İkinci geçişte hata yeniden hesaplanır. Bu, maliyet artık azalmayana kadar sürer; maliyetin iyileşmediği noktadaki ağırlıklar son modeldir.

Sonraki slaytta eğitim bir optimizasyon problemi olarak yazılır: $J(\theta) = \arg\min_\theta \frac{1}{T}\sum_t l\left(f(x^{(t)}; \theta), y^{(t)}\right) + \lambda\Omega(\theta)$; burada $\theta = W_1, W_2, \dots, W_n$, ilk terim kayıp fonksiyonu, ikinci terim düzenleyicidir (regularizer). Sınıflandırmada amaç sınıflandırma hatasını en küçük yapmaktır.

## 15. Gradyan İnişi ve Stokastik Gradyan İnişi

Bu en küçük durumun bulunduğundan nasıl emin olunur? Ağırlıkları artırıp azaltarak kaç farklı kombinasyon denenebilir? Kaba kuvvetle bütün kombinasyonları denemek imkânsızdır, çünkü sonsuz sayıda kombinasyon vardır. Daha akıllı bir yöntem gerekir: gradyan inişi (gradient descent).

Hoca bir hata eğrisi üzerinde, belli bir yönde ilerledikçe hatanın azaldığını, fazla ilerlenirse yeniden büyüdüğünü gösterdi; amaç durulacak noktayı en iyi şekilde bulmaktır.

<!-- BELİRSİZ: 02:10:43-02:11:11 arasında eğri üzerinde verilen sayısal değerler (altyazıda "2.0", "4.0", "41") anlamlı bir örnek olarak çıkarılamadı. -->

Gradyan inişi, türevi bir optimizasyon aracı olarak uygular ve zincir kuralını kullanır; geri yayılım budur. Toplam maliyet bulunduktan sonra, onu küçültmek için asıl ağırlıklara doğru geri gidilir ve ağırlıklar biraz değiştirilir. Hata önce bir önceki katmanın ağırlıklarına, sonra onun da öncesindeki katmana yayılır; çıktı katmanından girdi katmanına kadar bütün değerler en iyi değer bulunana kadar güncellenir. Gradyan, maliyetin en hızlı arttığı yönü verir; gradyan inişi bunun tersi yönde ilerler. Hoca doğrusal cebir ayrıntısına girmeyeceklerini, işin özünün bu vektörün türevini bulmak olduğunu söyledi.

Gradyan inişinin bir sorunu yerel minimumlardır. Algoritma bir yerel minimuma takılırsa yine iyi çalışabilir ama en iyi sonuç değildir; global minimum başka bir yerde olabilir. Bazı problemlerde global minimuma ulaşılamasa da iyi bir sonuç elde edilebilir.

Gradyan inişini iyileştirmek için genellikle stokastik gradyan inişi (SGD) kullanılır. SGD başlangıca rastlantısallık katar: ağırlıklar rastgele başlatıldığında herhangi bir noktadan başlanabildiği için yerel minimum yerine global minimuma yakınsamak daha olasıdır. Slayttaki algoritma (ekrandan, 02:20:00):

- $\theta$ rastgele başlatılır.
- $N$ dönem (epoch) boyunca, her eğitim yığını $\{(x_0, y_0), \dots, (x_B, y_B)\}$ için:
  - Kayıp gradyanı hesaplanır: $\dfrac{\partial J(\theta)}{\partial \theta} = \dfrac{1}{B}\sum_{i}^{B} \dfrac{\partial J_i(\theta)}{\partial \theta}$
  - $\theta$ güncelleme kuralıyla güncellenir: $\theta := \theta - \eta \dfrac{\partial J(\theta)}{\partial \theta}$

Slayttaki avantajlar: gradyanın daha doğru tahmini (daha düzgün yakınsama, daha büyük öğrenme oranlarına izin verme) ve mini yığınlarla hızlı eğitim (hesaplama paralelleştirilebilir, GPU'larda belirgin hız artışı sağlanır).

Sorun, küçük bir ağda bile çok sayıda parametre olmasıdır. Hoca 6 katmanlı ve her katmanında 16 nöron bulunan bir ağ örneği verdi; slaytta da kalemle "16x6" yazdı. Bu kadar parametreyi eğitmek çok zaman alır; bu yüzden genellikle GPU kullanılır. GPU'lar modelleri normal CPU'lardan çok daha hızlı eğitir, ama çok enerji tüketir ve eğitim pahalı olabilir. Model bir kez eğitildikten sonra elde yalnız ağırlıklar kalır; herhangi bir test girdisini bu ağırlıklarla çarpıp çıktı üretmek çok hızlıdır. Yani tahmin hızlı, eğitim pahalıdır.

<!-- BELİRSİZ: 02:18:46'da parametre sayısı hesabı "16 times 6 plus ..." diye başlıyor, devamı altyazıda yok; sonuç yazılmadı. -->

## 16. Aktivasyon Fonksiyonları

Hoca farklı aktivasyon fonksiyonlarını sıraladı:

- Sigmoid: örnek olarak gösterilen fonksiyondur; çıktısı 0 ile 1 arasındadır.
- tanh: çıktısı −1 ile +1 arasındadır.
- ReLU: yaygın kullanılan bir fonksiyondur; değeri 0 ile $x$ arasındadır, yani negatif girdide 0, pozitif girdide $x$'in kendisidir: $\text{ReLU}(x) = \max(0, x)$.

Çok katmanlı algılayıcı girdileri alır, gizli katmanlardan geçirir ve çıktı katmanında sonuç üretir; çok sayıda gizli katman olduğunda buna derin öğrenme denir.

## 17. Sinir Ağlarının Güçlü ve Zayıf Yanları

Slayttaki özet (ekrandan, 02:20:00, sonraki slayt önizlemesi):

- Zayıf yanlar:
  - Uzun eğitim süresi.
  - Ağın yapısı (topolojisi) gibi parametrelerin en iyi değerlerinin deneysel olarak belirlenmesi gerekir; katman sayısı, nöron sayısı gibi hiperparametreler için standart bir yol yoktur, farklı veri kümelerinde denenir.
  - Yorumlanabilirliğin düşük olması: öğrenilen ağırlıkların ve gizli birimlerin sembolik anlamını yorumlamak zordur. Model sonuç verir ama neden o sonucu verdiğini açıklamak güçtür.
- Güçlü yanlar:
  - Gürültülü veriye yüksek dayanıklılık.
  - Eğitim kümesinde görülmemiş örüntüleri sınıflandırabilme.
  - Sürekli değişkenli girdi ve çıktılara uygunluk.
  - Çok çeşitli gerçek dünya verilerinde başarı; büyük modellerle özellikle doğruluk çok iyidir.
  - Algoritmaların doğal olarak paralel olması; GPU'larla CPU'ya göre hızlı eğitim.
  - Son yıllarda sinir ağlarından, özellikle çıktı katmanından önceki gizli katmanlardan kural çıkarma teknikleri geliştirilmiştir. Gizli katmanlar da bir anlam taşır; bütün özellikleri çıkarmak kolay olmasa da bir şeyler söylerler.

### 17.1 Derin Öğrenme Ne Zaman Kullanılmalı?

> **Hocanın vurgusu:** Kesin bir kural yoktur. Problem çok karmaşıksa, gürültü azsa ve büyük veri varsa derin öğrenme iyi bir fikirdir, çünkü diğer algoritmalar o düzeyde doğruluğa ulaşamayabilir. Veri büyük değilse ya da büyük olsa bile karmaşık değilse derin öğrenmeye gerek yoktur. Çoğu zaman basit algoritmalar derin öğrenme kadar, bazen daha iyi çalışır; üstelik karar ağaçları ve lojistik regresyon gibi açıklanabilir modeller daha kısa eğitim süresiyle iyi sonuç verebilir. Önce basit algoritmalar denenmeli; yeterli olmazsa daha karmaşık algoritmalara geçilmelidir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:07:52): 1 boyutlu veride sınıfları ayırmak için bir nokta, 2 boyutlu veride bir doğru yeterlidir. 3 boyutlu uzayda nasıl bir doğrusal ayırıcı gerekir?

> **Cevap (derste verildi):** İki boyutlu bir düzlem. Daha yüksek boyutlarda da doğrusal bir ayırıcı (hiperdüzlem) kullanılır.

**Soru 2** (derste sözlü, 00:10:56): Doğrusal ayrılabilir bir veriyi ayırmak için kaç farklı doğru çizilebilir? Bunlardan hangisinin en iyi olduğu nasıl bilinir?

> **Cevap (derste verildi):** Sonsuz sayıda doğru çizilebilir. En iyisini seçmek bir optimizasyon problemidir; SVM, karşı sınıfa en yakın noktalara (destek vektörlerine) dayanarak marjı en geniş yapan doğruyu seçer.

**Soru 3** (derste sözlü, 00:17:07-00:20:41): Her sınıfın merkez noktası bulunup iki merkezin ortasından ayırıcı doğru geçirilse genel olarak iyi bir çözüm olur mu?

> **Cevap (derste verildi):** Hayır. Sınıflar düzensiz ya da içbükey biçimliyse merkez nokta sınıfın sınırından uzakta kalabilir ve ortadan geçen doğru yanlış yere düşer. Doğrunun yerini belirlemesi gereken, karşı sınıfa yakın sınır noktalarıdır.

**Soru 4** (derste sözlü, 00:35:53-00:39:34): İç içe halka biçimindeki iki sınıf doğrusal olarak ayrılabilir mi? Veriyi 3 boyuta taşımak tek başına yeterli midir?

> **Cevap (derste verildi):** Orijinal uzayda doğrusal olarak ayrılamaz. 3 boyuta çıkmak tek başına doğrusal ayrılabilirliği garanti etmez; veriye uygun bir çekirdek dönüşümü (örneğin Gauss çekirdeği) uygulanmalıdır. Dönüşümden sonra iç sınıf 1, dış sınıf 0 düzeyine yerleşir ve doğrusal bir ayırıcı kullanılabilir.

**Soru 5** (derste sözlü, 01:09:03): Gauss çekirdeğinde nokta ile işaret noktası arasındaki uzaklık 0 ve 5 olduğunda çekirdek çıktısı yaklaşık kaçtır?

> **Cevap (derste verildi):** Uzaklık 0 iken $K = 1/e^0 = 1$. Uzaklık 5 iken üs $5^2 = 25$ olur; $1/e^{25} \approx 1.4 \times 10^{-11}$, yani neredeyse 0 (sayısal değer python ile kontrol edildi).

**Soru 6** (derste sözlü, 01:28:16): Üç sınıflı bir veri tek bir doğruyla ayrılabilir mi? SVM çok sınıflı probleme nasıl uygulanır?

> **Cevap (derste verildi):** Tek bir doğru yetmez; en az üç sınıflandırıcı gerekir. Bire karşı hepsi yönteminde her sınıf için "bu sınıf ve diğerleri" ayrımını yapan bir sınıflandırıcı eğitilir ve sonuçlar birlikte kullanılır.

**Soru 7** (derste sözlü, 01:35:00): "I love data mining" ve "data love mining I" cümleleri aynı kelimelerden oluşur. Aynı anlamı taşırlar mı? Bu, hangi tür sinir ağının gerekliliğini gösterir?

> **Cevap (derste verildi):** Hayır; kelimelerin konumu değişince anlam değişir. Bu, veri noktaları arasında bağımlılık olan sıralı veridir ve bağımlılığı varsaymayan MLP yerine RNN gerekir.

**Soru 8** (derste sözlü, 01:39:04): 64x64 piksellik bir el yazısı görüntüsünde algoritma rakamın 3 mü 8 mi olduğunu nasıl öğrenir?

> **Cevap (derste verildi):** CNN pikselleri ve aralarındaki uzaysal konum bilgisini kullanarak rakama özgü biçimleri öğrenir; aynı rakam farklı biçimlerde yazılsa da bu örüntüleri tanır.

**Soru 9** (derste sözlü, 02:02:59): Gerçek değeri 1 olan bir örnek için model 0.73 tahmin ediyor. Bu örneğin hatası nedir?

> **Cevap (derste verildi):** $1 - 0.73 = 0.27$. Eğitimde bütün örneklerin hataları birlikte (toplam maliyet) en küçüklenir.

**Soru 10** (derste sözlü, 02:09:44): Ağırlıkların bütün artırma/azaltma kombinasyonları kaba kuvvetle denenerek en küçük maliyet bulunabilir mi?

> **Cevap (derste verildi):** Hayır, sonsuz sayıda kombinasyon vardır. Bunun yerine türev bilgisini kullanan gradyan inişi (ve yerel minimum riskini azaltan stokastik gradyan inişi) kullanılır.

## Dersin Toparlaması

Bu derste sınıflandırma algoritmalarına iki yeni yöntem eklendi. Destek vektör makineleri, sınıfları en geniş marjla ayıran doğrusal ayırıcıyı arar ve bu ayırıcının konumunu yalnız karşı sınıfa en yakın noktalar, yani destek vektörleri belirler. Az sayıda hatalı nokta için yumuşak marj ve gevşek değişkenler, doğrusal ayrılamayan veriler için ise çekirdekler kullanılır. Gauss (RBF) çekirdeği işaret noktalarına yakın noktaları 1, uzak noktaları 0 düzeyine taşıyarak veriyi doğrusal ayrılabilir hale getirir. C ve gamma parametreleri aşırı uyum ile yetersiz model arasındaki dengeyi kurar; çok sınıflı problemler bire karşı hepsi yöntemiyle çözülür.

Dersin ikinci yarısında yapay sinir ağları tanıtıldı: MLP, RNN ve CNN türleri, tek nöronun lojistik regresyonla eşdeğerliği, çok katmanlı ağlar ve derin öğrenme, ileri geçiş, maliyet fonksiyonu, geri yayılım, gradyan inişi ve stokastik gradyan inişi. Sinir ağları yüksek doğruluk ve gürültüye dayanıklılık sunar, ama eğitimleri uzun ve pahalı, yorumlanmaları zordur; bu yüzden önce basit ve açıklanabilir modellerin denenmesi önerildi. Bir sonraki derste kümeleme algoritmalarına geçileceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
