# Ders 9 Çalışma Özeti

<!-- BELİRSİZ: Ders hibrit yapıldı ve büyük ölçüde İngilizce anlatıldı; altyazının Türkçe kısımlarının çoğu anlamsız Whisper tekrarlarından oluşuyor. Bu boşluklar slayt ve çizim karelerinden tamamlandı; karelerde de görünmeyen ayrıntılar yazılmadı. -->

## Genel Konular

- Doğrusal ayrılabilirlik ve ayırıcı (separator) fikri
  - İki sınıflı bir veri (örnekte "fraud" ve "no fraud") bir doğruyla tam ayrılabiliyorsa, yeni bir test noktasının sınıfı yalnız doğrunun hangi tarafında kaldığına bakılarak bulunur; model bu doğrunun kendisidir (ekrandan, 00:05:00).
  - Ayırıcının biçimi boyuta bağlıdır: 1 boyutlu veride bir nokta, 2 boyutta bir doğru, 3 boyutta bir düzlem, daha yüksek boyutta bir hiperdüzlem gerekir.
  - Ayrılabilir veride sonsuz sayıda ayırıcı doğru çizilebilir. Hangisinin en iyi olduğunu seçmek bir optimizasyon problemidir; ilk akla gelen hata ölçüsü $\sum_{i=1}^{n}(y_i' - y_i)^2$ toplamını küçültmektir (ekrandan, 00:15:00).
- Destek vektörleri
  - Sınıfların merkezlerini (centroid) bulup ortadan bir doğru geçirmek genel bir çözüm değildir; sınıfların biçimi düzensizse merkez noktalar yanıltıcı olur.
  - Doğrunun konumunu belirleyen, karşı sınıfa en yakın olan sınır (marjinal) noktalardır. Bunlara destek vektörleri (support vectors) denir; her nokta bir vektör olduğu için bu adı alırlar. Uzaktaki noktaların doğrunun yerine etkisi yoktur (ekrandan, 00:25:00).
  - Algoritma adını bu destek vektörlerine dayanan ayırıcıdan alır: Destek Vektör Makinesi (SVM). Amaç en geniş marjı (iki sınıf arasındaki boşluğu) veren ayırıcıyı bulmaktır.
- SVM'in tarihçesi ve üç büyük fikri (ekrandan, 00:30:00)
  - SVM, V. Vapnik tarafından 1990'larda geliştirildi; yapay zekâ algoritmaları arasında görece genç bir yöntemdir. Derin öğrenmenin yükselişine kadar en başarılı algoritmalardan biri sayıldı; görüntü verisinde ve el yazısı tanımada sinir ağlarıyla karşılaştırılabilir sonuç verdi.
  - Slayttaki üç fikir: (1) optimizasyonla daha az hataya açık bir çözüm (hiperdüzlem) bulmak, (2) en geniş marjı seçerek genelleme yeteneğini artırmak, (3) çekirdek (kernel) yöntemiyle vektör uzayını genişletip daha çok özellik katmak.
- Yumuşak marjlı (soft margin) SVM (ekrandan, 00:35:00)
  - Veri neredeyse doğrusal ayrılabilir ama birkaç nokta karşı tarafta kalıyorsa, bu az sayıdaki hataya izin veren gevşek değişkenler (slack variables) $\xi_j$ kullanılır.
  - Slayttaki kısıt: $(\mathbf{w}\cdot\mathbf{x}_j + b)\,y_j \ge 1 - \xi_j,\ \forall j,\ \xi_j \ge 0$; amaç $\sum_j \xi_j$ cezasını küçültmektir. Marj değeri 1 veya daha büyük olan noktalar cezasızdır; 1'den küçük olanlara doğrusal ceza uygulanır.
  - Karşı tarafa geçen nokta çoksa algoritma iyi çalışmaz; yöntem yalnız az sayıda hatalı örnek için uygundur.
- Çekirdekler (kernels) ve doğrusal olmayan veri
  - İç içe halka biçimli veri (içte bir sınıf, dışta diğer sınıf) hiçbir doğruyla ayrılamaz. 3 boyuta çıkmak tek başına garanti değildir; veriye uygun bir matematiksel dönüşüm gerekir. Bu dönüşüme çekirdek fonksiyonu denir (ekrandan, 00:40:00).
  - Slayttaki örnek dönüşüm: $\Phi:\begin{pmatrix}x_1\\x_2\end{pmatrix} \to \begin{pmatrix}x_1^2\\x_2^2\\\sqrt{2}x_1x_2\end{pmatrix}$, $\mathbb{R}^2 \to \mathbb{R}^3$. Dönüşmüş veri 3 boyutta bir düzlemle doğrusal olarak ayrılabilir.
  - Gauss (RBF) çekirdeği tahtada bir işaret noktası (landmark) $l$ ile yazıldı: $K = \dfrac{1}{e^{\lVert v - l\rVert^2 / 2\sigma^2}}$ (ekrandan, 01:10:00). Nokta işaret noktasıyla aynıysa uzaklık 0, çıktı $1/e^0 = 1$ olur; uzak bir noktada üs büyür, çıktı 0'a yaklaşır. Böylece işaret noktasına yakın sınıf 1 düzeyine, uzak sınıf 0 düzeyine taşınır ve ayrılabilir hale gelir.
  - Birden çok küme varsa birden çok işaret noktası ve çekirdek kullanılır: $K = k_1 + k_2$. Bir noktası hangi işaret noktasına yakınsa o terim 1'e yaklaşır, toplam yine yaklaşık 1 olur; iki işaret noktasından da uzak noktalar 0 düzeyinde kalır (ekrandan, 01:20:00).
- Yaygın çekirdekler (ekrandan, 01:15:00)
  - $d$ boyutlu polinom: $K(u,v) = (u\cdot v)^d$; $d$'ye kadar polinomlar: $K(u,v) = (u\cdot v + 1)^d$.
  - Gauss çekirdeği: $K(\vec u,\vec v) = \exp\left(-\dfrac{\lVert \vec u - \vec v\rVert_2^2}{2\sigma^2}\right)$; paydaki terim Öklid uzaklığının karesidir. Diğer adı radyal tabanlı (RBF) çekirdektir; yuvarlak kümeler için uygundur.
  - Sigmoid: $K(u,v) = \tanh(\eta\, u\cdot v + \nu)$.
  - Kendi çekirdeğini tasarlamak da mümkündür; farklı çekirdekler denenip veriye en iyi uyan seçilir.
- Düzenlileştirme parametreleri: C ve gamma
  - C, yanlış sınıflanan noktaların ne kadar cezalandırılacağını belirler. Çok büyük C her hatayı düzeltmeye çalışır ve aşırı uyuma (overfitting) yol açar; çok küçük C çok fazla hataya izin verir. Ara bir değer, genellenebilir ve doğru bir model sağlar.
  - Gamma yalnız RBF (Gauss) çekirdeğine özgüdür ve destek vektörlerinin etki yarıçapının tersi gibi düşünülebilir (ekrandan, 01:25:00). Gamma çok büyükse her destek vektörünün etki alanı yalnız kendisini kapsar ve C ile bile aşırı uyum önlenemez; gamma çok küçükse model verinin biçimini yakalayamayacak kadar sınırlı kalır.
- Çok sınıflı SVM: bire karşı hepsi (one-versus-all)
  - Üç sınıf tek bir doğruyla ayrılamaz. Her sınıf için "bu sınıf ve diğerleri" ayrımını yapan ayrı bir sınıflandırıcı eğitilir; üç sınıflandırıcı birlikte kullanılarak noktanın düştüğü bölge bulunur.
- SVM özeti (ekrandan, 01:30:00)
  - İyi doğruluk ve hızlı tahmin; karar aşamasında yalnız destek vektörleri kullanıldığı için az bellek.
  - Belirgin ayrım marjı olan ve yüksek boyutlu verilerde iyi çalışır.
  - Büyük veri kümelerinde eğitim süresi uzundur; çakışan sınıflarda kötü çalışır ve çekirdek seçimine duyarlıdır.
- Yapay sinir ağlarının türleri (ekrandan, 01:35:00)
  - Çok katmanlı algılayıcı (MLP): genel amaçlı temel sinir ağı.
  - Özyinelemeli sinir ağı (RNN): sıralı veri içindir. Sıralı veride noktalar birbirine bağımlıdır; "I love data mining" cümlesindeki kelimelerin yeri değişince ("data love mining I") anlam bozulur. Zaman serileri (hisse fiyatı) ve DNA dizileri de sıralı veridir; MLP bu bağımlılığı varsaymaz.
  - Evrişimli sinir ağı (CNN): görüntü işleme içindir. Örneğin 64x64 piksellik bir el yazısı görüntüsünde "3" ile "8"in ayırt edilmesi, piksellerin uzaysal konum bilgisine dayanır (ekrandan, 01:40:00).
- Algılayıcı (perceptron) ve lojistik regresyon (ekrandan, 01:45:00 ve 01:50:00)
  - Her nöron girdilerin ağırlıklı toplamını alır, bir aktivasyon fonksiyonundan geçirir ve tek bir sayı üretip sonraki nörona aktarır. Girdiler: $x_0 \dots x_n$, ağırlıklar $w_i$, yanlılık (bias) $b$.
  - Tek bir nöron lojistik regresyonla aynıdır: $h_{w,b}(x) = f(w^T x + b)$, $f(z) = \dfrac{1}{1+e^{-z}}$ (sigmoid). Sigmoid çıktısı 0 ile 1 arasındadır.
  - Tahtadaki örnek: kişinin dolandırıcılık yapıp yapmayacağı yaş, medeni durum, eğitim yılı ve maaş gibi özniteliklerle tahmin edilir; her özniteliğin ağırlığı etkisini gösterir. Çıktı 0.5'ten büyükse "fraud", küçükse "no fraud" denir.
  - Öğrenme: etiketli eğitim verisinde ağırlıklar, toplam hatayı (maliyet fonksiyonunu) en küçük yapacak şekilde ayarlanır.
- Çok katmanlı algılayıcı ve derin öğrenme (ekrandan, 02:00:00 ve 02:05:00)
  - Girdi katmanı, gizli katmanlar ve çıktı katmanı vardır; nöronlar sonraki katmandaki nöronlara bağlıdır.
  - Slayttaki formüller: gizli katman ön aktivasyonu $a(x) = b^{(1)} + W^{(1)}x$, gizli katman aktivasyonu $h(x) = g(a(x))$, çıktı $o(x) = o\left(b^{(2)} + w^{(2)T}h^{(1)}x\right)$.
  - Derin öğrenme, çok sayıda gizli katmanın kullanılmasıdır. Problem karmaşıksa (örnekte farklı tipteki konutların fiyatı, görüntü işleme) çok parametre gerekir; basit problemlerde birkaç katman yeterlidir.
- Eğitim: ileri geçiş, maliyet ve geri yayılım (ekrandan, 02:15:00)
  - İleri geçiş: girdiler ağırlıklarla çarpılır, aktivasyondan geçer, sonuç sonraki katmana aktarılır; çıktı bir tahmindir.
  - Örnek: gerçek değer 1, tahmin 0.73 ise o örneğin hatası $1 - 0.73 = 0.27$'dir. Maliyet bütün örneklerin hatalarından kurulur: $\sum_i (y_i - y_i')^2$; slaytta tek örnek için $C = \frac{1}{2}(\hat y - y)^2$.
  - Geri yayılım (backpropagation): hata çıktıdan girdiye doğru geri taşınır ve ağırlıklar öğrenme oranı (learning rate) kadar küçük adımlarla değiştirilir; maliyet artık azalmayınca durulur. Zincir kuralına dayanır.
- Gradyan inişi ve stokastik gradyan inişi (ekrandan, 02:20:00)
  - Ağırlık kombinasyonlarını kaba kuvvetle denemek imkânsızdır (sonsuz kombinasyon). Gradyan inişi türevi kullanarak maliyetin en hızlı azaldığı yöne ilerler.
  - Güncelleme kuralı: $\theta := \theta - \eta \dfrac{\partial J(\theta)}{\partial \theta}$; mini yığın (batch) için $\dfrac{\partial J(\theta)}{\partial \theta} = \dfrac{1}{B}\sum_i \dfrac{\partial J_i(\theta)}{\partial \theta}$.
  - Yerel minimuma takılma sorunu vardır. Stokastik gradyan inişi ağırlıkları rastgele başlatır; farklı noktalardan başlama şansı global minimuma ulaşmayı daha olası kılar. Mini yığınlar GPU'da paralel hesaplamaya izin verir.
- Aktivasyon fonksiyonları
  - Sigmoid (0 ile 1 arası), tanh (−1 ile +1 arası) ve ReLU (0 ile $x$ arası, yani negatifte 0, pozitifte $x$).
- Sinir ağlarının güçlü ve zayıf yanları
  - Zayıf: uzun eğitim süresi; katman ve nöron sayısı gibi hiperparametrelerin deneysel belirlenmesi; yorumlanabilirliğin düşük olması (kara kutu).
  - Güçlü: gürültüye dayanıklılık, görülmemiş örüntüleri sınıflama, sürekli girdi/çıktılara uygunluk, gerçek dünya verisinde başarı, doğal paralellik (GPU), gizli katmanlardan kural çıkarma yöntemleri.
  - Eğitim pahalı ve enerji tüketen bir süreçtir, ama eğitilmiş modelle tahmin çok hızlıdır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Ayırıcının yerini bütün noktalar değil, destek vektörleri belirler
  - Karşı sınıfa yakın noktalar hataya en açık olanlardır; doğrunun konumu bunlara göre belirlenir, uzak noktaların etkisi yoktur.
- SVM'in kendisi doğrusal bir ayırıcı bulur
  - Doğrusal olmayan veride ayırıcıyı eğri yapmak yerine veri çekirdekle başka bir uzaya taşınır; orada yine doğrusal ayırıcı kullanılır.
- C ve gamma dengesi
  - Çok büyük C ve çok büyük gamma aşırı uyuma, çok küçük değerler yetersiz modele yol açar; ortadaki değerler aranmalıdır.
- Derin öğrenme her zaman gerekli değildir
  - Problem karmaşık, gürültü az ve veri büyükse derin öğrenme iyi bir seçimdir. Veri küçükse ya da karmaşık değilse karar ağacı, lojistik regresyon gibi basit ve açıklanabilir modeller çoğu zaman aynı ya da daha iyi sonuç verir. Önce basit algoritmalar denenmeli, yetmezse karmaşık olanlara geçilmelidir.

## Kısa Tekrar Notları

- Ayırıcı: 1B'de nokta, 2B'de doğru, 3B'de düzlem, daha yüksek boyutta hiperdüzlem.
- Destek vektörleri: karşı sınıfa en yakın noktalar; SVM en geniş marjı arar.
- SVM: Vapnik, 1990'lar.
- Yumuşak marj: $(\mathbf{w}\cdot\mathbf{x}_j + b)y_j \ge 1 - \xi_j$, $\xi_j \ge 0$.
- Çekirdek: doğrusal olmayan veriyi başka uzaya taşıyan dönüşüm; polinom, Gauss/RBF, sigmoid.
- RBF: $\exp(-\lVert u - v\rVert^2 / 2\sigma^2)$; aynı noktada 1, uzakta 0'a yakın.
- C: hata cezası; gamma: RBF'ye özgü, etki yarıçapının tersi.
- Çok sınıf: bire karşı hepsi, sınıf sayısı kadar sınıflandırıcı.
- Sinir ağı türleri: MLP (genel), RNN (sıralı veri), CNN (görüntü).
- Tek nöron = lojistik regresyon; sigmoid $1/(1+e^{-z})$.
- Eğitim: ileri geçiş, maliyet, geri yayılım (zincir kuralı), gradyan inişi $\theta := \theta - \eta\,\partial J/\partial\theta$.
- SGD: rastgele başlatma ve mini yığınlar; yerel minimum riskini azaltır, GPU'da paralel çalışır.
- Aktivasyonlar: sigmoid (0,1), tanh (−1,1), ReLU $\max(0, x)$.

## Detaylı Açıklamalar

- SVM'in temel sorusu, iki sınıfı ayırabilen sonsuz sayıdaki doğrudan hangisinin seçileceğidir. Derste önce sınıf merkezlerinin ortasından doğru geçirme fikri tartışıldı ve düzensiz biçimli sınıflarda merkezlerin yanıltıcı olduğu gösterildi. Daha sonra bir öğrencinin önerisiyle sınır noktalarının daha önemli olduğu sonucuna varıldı: karşı sınıfa yakın noktalar belirsizliğin ve hataların kaynağıdır, bu yüzden ayırıcı bu noktalara göre konumlanmalıdır. Doğru kırmızı sınıfa çok yaklaştırılırsa kırmızı tarafa düşen yeni noktalar mavi sanılır, maviye yaklaştırılırsa tersi olur; en geniş marj iki tarafa da eşit pay bırakır.
- Gerçek veriler her zaman temiz değildir. Birkaç nokta yanlış tarafta kalıyorsa normal (sert marjlı) SVM çözüm bulamaz; yumuşak marjlı SVM her nokta için bir gevşek değişken $\xi_j$ tanımlar ve bu sapmaların toplamını cezalandırır. Marj değeri en az 1 olan noktalar cezasızdır, diğerleri sapma miktarıyla doğrusal olarak cezalandırılır.
- Halka biçimli veride çekirdek fikri tahtada adım adım anlatıldı. Halkanın merkezine bir işaret noktası $l$ konur. Gauss çekirdeği $K = 1/e^{\lVert v - l\rVert^2/2\sigma^2}$, işaret noktasına yakın noktalar için 1'e, uzak noktalar için 0'a yakın değer üretir. Böylece içteki sınıf 1 düzeyine, dıştaki sınıf 0 düzeyine yerleşir ve aradan geçen bir doğru iki sınıfı ayırır. Veri gerçekten başka bir boyuta taşınmasa da sonuç, verinin daha yüksek boyuta yansıtılmış gibi görünmesidir. İki ayrı küme varsa iki işaret noktası ve iki çekirdeğin toplamı kullanılır.
- SVM'in iki önemli hiperparametresi vardır. C hata cezasıdır: büyüdükçe model her hatayı düzeltmek için karmaşık bir sınır çizer ve aşırı uyuma gider; küçüldükçe çok fazla hatayı kabul eder. Gamma RBF çekirdeğindeki etki yarıçapını belirler; büyük gamma her destek vektörünün yalnız kendine yakın bölgeyi etkilemesine ve aşırı uyuma, küçük gamma ise fazla basit bir modele yol açar.
- Sinir ağları bölümünde önce dersin şimdiye kadarki algoritmaları (en yakın komşu, karar ağaçları, Naive Bayes, SVM) hatırlatıldı, sonra üç ağ türü tanıtıldı. Tek nöronun lojistik regresyonla aynı olduğu, dolandırıcılık tahmini örneğiyle gösterildi: öznitelikler ağırlıklarla çarpılıp toplanır, $z = \sum_{i=1}^{n} A_i w_i$, sigmoid fonksiyonu bu değeri 0 ile 1 arasına sıkıştırır, 0.5 eşiğiyle sınıf kararı verilir.
- Eğitim, maliyet fonksiyonunun en küçüklenmesidir. İleri geçişte tahminler bulunur, gerçek değerlerle karşılaştırılıp hata hesaplanır (örnekte gerçek 1, tahmin 0.73, hata 0.27), sonra geri yayılımla hatalar zincir kuralı yardımıyla çıktı katmanından girdi katmanına doğru geri taşınır ve ağırlıklar öğrenme oranıyla küçük adımlarla güncellenir. Gradyan inişi yerel minimuma takılabilir; stokastik gradyan inişi rastgele başlatma ve mini yığınlarla bu riski azaltır. Küçük bir ağda bile parametre sayısı çok büyük olduğu için eğitim GPU gerektirebilir ve çok enerji harcar, ama eğitilmiş modelle tahmin çok hızlıdır.
- Ders sonrası not: Hoca sigmoidi önce sözlü olarak "1 bölü e üzeri z" diye söyledi; slayttaki doğru biçim $f(z) = 1/(1+e^{-z})$'dir. Slaytta yumuşak marj problemi için "linear programming" yazıyor; standart yumuşak marjlı SVM amaç fonksiyonunda $\lVert w\rVert^2$ terimi de bulunduğu için büyük olasılıkla ikinci dereceden (quadratic) programlama problemidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
