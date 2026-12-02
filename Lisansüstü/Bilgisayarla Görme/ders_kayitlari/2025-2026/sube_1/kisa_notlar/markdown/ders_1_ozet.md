# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin kaynağı
  - Ders, Stanford Üniversitesi'nin CS231n "Deep Learning for Computer Vision" dersinin (Spring 2025) slaytları ve notları üzerinden işlenir (ekrandan, 00:10:00). Sitedeki "Schedule" bölümünde slaytlar, "Useful Notes" bölümünde ayrıntılı yazılar vardır; dersin eski videoları YouTube'da bulunur.
  - Bu kayıtta Lecture 2 (Image Classification with Linear Classifiers) ve Lecture 3 (Regularization and Optimization) işlendi.
- Görüntü sınıflandırma problemi
  - Amaç: bir görüntü ve olası etiketler kümesi (kedi, köpek, kamyon, uçak gibi) verildiğinde görüntüye bu etiketlerden birini atamak.
  - Zorluk: bilgisayar görüntüyü yalnız bir sayı matrisi olarak görür. Kamera açısı, aydınlatma, arka planla karışma, örtülme (occlusion), deformasyon, sınıf içi çeşitlilik ve bağlam (context) piksel değerlerini büyük ölçüde değiştirir.
  - Kenar ve köşe bulmaya dayalı elle yazılmış (hardcoded) kurallar başarılı olmamıştır. Bunun yerine veri güdümlü (data-driven) yaklaşım kullanılır: görüntü ve etiketlerden oluşan bir veri seti toplanır, sınıflayıcı makine öğrenmesiyle eğitilir, yeni görüntülerde test edilir.
- En yakın komşu (Nearest Neighbor) ve K-en yakın komşu (K-NN)
  - Eğitimde tüm veriyi ezberler; tahminde test görüntüsüne en yakın eğitim görüntüsünün etiketini döndürür.
  - L1 (Manhattan) uzaklığı: $d_1(I_1,I_2)=\sum_p |I_1^p - I_2^p|$; L2 (Öklid) uzaklığı: $d_2(I_1,I_2)=\sqrt{\sum_p (I_1^p - I_2^p)^2}$ (ekrandan, 00:30:00).
  - $N$ örnekle eğitim $O(1)$, tahmin $O(N)$'dir. İstenen bunun tersidir: eğitim yavaş olabilir, tahmin hızlı olmalıdır (ekrandan, 00:25:00).
  - K-NN'de $K$ en yakın komşunun çoğunluk oyu (majority vote) alınır.
  - Uzaklık ölçüsü karar sınırlarını etkiler: L1'de sınırlar yalnız yatay, dikey ya da 45 derecelik çapraz parçalardan oluşur; L2'de farklı açılar mümkündür.
- Hiperparametre seçimi ve veri bölme
  - $K$ ve uzaklık ölçüsü hiperparametredir; en iyisi probleme ve veriye bağlıdır, deneyerek bulunur.
  - Eğitim verisinde en iyi sonucu veren seçim kötüdür ($K=1$ eğitim verisinde hep mükemmeldir). Test verisinde seçmek de kötüdür (yeni veride başarı bilinemez). Doğrusu veriyi eğitim, doğrulama (validation) ve test olarak üçe bölmek; hiperparametreyi doğrulama setinde seçip en sonda test setinde bir kez değerlendirmektir (ekrandan, 00:35:00).
  - Çapraz doğrulama (k-fold cross validation): veri katlara bölünür, her seferinde bir kat doğrulama, diğerleri eğitim olur; sonuçlar ortalanır. Küçük veri setlerinde kullanılır, derin öğrenmede maliyet nedeniyle pek kullanılmaz.
  - CIFAR-10: 10 sınıf, 50.000 eğitim ve 10.000 test görüntüsü. Bu veri setinde $K$ için çapraz doğrulama yapıldığında $K\approx 7$ civarı iyi sonuç vermiştir.
  - Ham piksel uzaklığı algıyı yansıtmaz: bir piksel kaydırılmış, renk tonu eklenmiş ya da bazı bölgeleri kapatılmış görüntüler orijinale aynı L2 uzaklığında olabilir.
- Doğrusal (linear) sınıflayıcı
  - $f(x,W)=Wx+b$. $32\times32\times3$ görüntü $3072\times1$ vektöre düzleştirilir; 10 sınıf için $W$ $10\times3072$, $b$ ve çıktı $10\times1$ olur (ekrandan, 00:45:00).
  - Bias olmadan tüm karar sınırları orijinden geçer; bias sınırın orijin dışına kaymasını sağlar.
  - Cebirsel bakış: $W$'nin her satırı bir sınıfın şablonudur; o satır görüntü vektörüyle çarpılıp sınıfın biası eklenerek sınıf skoru bulunur.
  - Görsel bakış: CIFAR-10'da öğrenilen $W$ satırları görüntü olarak çizildiğinde sınıfın ortalama görünümüne benzer (araba silueti, iki başlı at) (ekrandan, 00:50:00).
  - Geometrik bakış: her sınıf için $W$ satırı ve bias uzayı ikiye bölen bir hiperdüzlem tanımlar. Halka biçimli ya da çok modlu dağılımlar tek doğrusal sınırla ayrılamaz.
- Kayıp fonksiyonu ve softmax sınıflayıcı
  - En iyi $W$'yi bulmak için skorların ne kadar kötü olduğunu ölçen bir kayıp (loss) tanımlanır ve en aza indirilir. Veri setinin kaybı: $L=\frac{1}{N}\sum_i L_i(f(x_i,W),y_i)$.
  - Softmax (multinomial lojistik regresyon): $P(Y=k\mid X=x_i)=\dfrac{e^{s_k}}{\sum_j e^{s_j}}$. Skorlar (logit) önce üstel fonksiyonla pozitif yapılır, sonra toplamlarına bölünerek olasılığa çevrilir (ekrandan, 01:00:00).
  - Kayıp: $L_i=-\log P(Y=y_i\mid X=x_i)$ (çapraz entropi kaybı). Doğru etiket one-hot vektördür; tahmin edilen dağılım ile doğru dağılım çapraz entropiyle karşılaştırılır: $H(P,Q)=H(p)+D_{KL}(P\Vert Q)$ (ekrandan, 01:10:00).
  - Kedi örneği (ekrandan, 01:05:00): skorlar kedi 3.2, araba 5.1, kurbağa -1.7; üsteller 24.5, 164.0, 0.18; olasılıklar 0.13, 0.87, 0.00; $L_i=-\log(0.13)=2.04$.
  - SVM kaybı slaytlarda okuma ödevi olarak bırakılmıştır (ekrandan, 01:15:00).
- Düzenlileştirme (regularization)
  - $L(W)=\frac{1}{N}\sum_{i=1}^{N}L_i(f(x_i,W),y_i)+\lambda R(W)$; ilk terim veri kaybı, ikincisi modelin eğitim verisinde "fazla iyi" olmasını engeller. $\lambda$ düzenlileştirme gücüdür ve bir hiperparametredir (ekrandan, 02:10:00).
  - L2: $R(W)=\sum_k\sum_l W_{k,l}^2$; L1: $R(W)=\sum_k\sum_l |W_{k,l}|$; Elastic net (L1+L2): $R(W)=\sum_k\sum_l \beta W_{k,l}^2+|W_{k,l}|$.
  - Gerekçe: Occam'ın usturası, yani birden fazla hipotez varsa en basitini seçmek. Eğitim verisi gürültülüdür (ölçüm hatası, sayısallaştırma, nicemleme, JPEG sıkıştırma); her noktaya uyan karmaşık model iyi genelleyemez.
- Optimizasyon
  - Rastgele arama (random search) kötü bir stratejidir: hocanın aktardığına göre yaklaşık %16 doğruluk verirken en iyi yöntemler (SOTA) %100'e yaklaşır. <!-- BELİRSİZ: SOTA değeri altyazıda "%99.97" olarak geçiyor, slayt karesi yok; kesin değer doğrulanamadı. -->
  - Eğimi izleme: tek boyutta türev $\frac{df(x)}{dx}=\lim_{h\to0}\frac{f(x+h)-f(x)}{h}$; çok boyutta gradyan kısmi türevlerin vektörüdür. Herhangi bir yöndeki eğim, yön vektörünün gradyanla iç çarpımıdır; en dik iniş yönü negatif gradyandır (ekrandan, 02:20:00).
  - Sayısal gradyan yavaş ve yaklaşıktır; analitik gradyan ($\nabla_W L$) hızlı ve kesindir. Pratikte analitik gradyan kullanılır, sayısal gradyan kodu doğrulamak için (gradient check) kullanılır.
  - Gradyan inişi: `weights += - step_size * weights_grad` (ekrandan, 02:25:00).
  - Stokastik gradyan inişi (SGD): her adımda tüm veri yerine rastgele seçilmiş bir mini-batch (32, 64, 128 gibi) üzerinden kayıp ve gradyan hesaplanır.
  - SGD'nin sorunları: kötü koşullanma (kayıp bir yönde hızlı, diğerinde yavaş değişirse dik yönde zikzak/jitter, sığ yönde yavaş ilerleme) (ekrandan, 02:30:00); yerel minimum ve eyer noktaları (gradyan sıfır, yüksek boyutta eyer noktaları çok yaygın); mini-batch gradyanlarının gürültülü olması.
  - SGD + Momentum: $v_{t+1}=\rho v_t+\nabla f(x_t)$, $x_{t+1}=x_t-\alpha v_{t+1}$ ya da eşdeğer biçimi $v_{t+1}=\rho v_t-\alpha\nabla f(x_t)$, $x_{t+1}=x_t+v_{t+1}$ (ekrandan, 02:40:00).
  - RMSProp: gradyan karelerinin üstel hareketli ortalaması tutulur ve her parametrenin adımı bu ortalamanın kareköküne bölünerek ölçeklenir; dik yönler yavaşlar, düz yönler hızlanır.
  - Adam: momentum (birinci moment) + RMSProp (ikinci moment) + bias düzeltmesi. $\beta_1=0.9$, $\beta_2=0.999$, öğrenme oranı $10^{-3}$ ya da $5\cdot10^{-4}$ birçok model için iyi bir başlangıçtır (ekrandan, 02:45:00). Güncel bir sürümü AdamW'dir.
  - Öğrenme oranı ve takvimi: çok yüksek oran kaybı patlatır, yüksek oran erken durağanlaşır, düşük oran çok yavaş ilerler. Adım azaltma (ResNet: her 30 epoch'ta 0.1 ile çarp), kosinüs, doğrusal ve ters karekök azaltma ile doğrusal ısınma (linear warmup) kullanılır (ekrandan, 02:50:00).
  - İkinci derece optimizasyon: ikinci derece Taylor açılımı $J(\theta)\approx J(\theta_0)+(\theta-\theta_0)^\top\nabla_\theta J(\theta_0)+\tfrac12(\theta-\theta_0)^\top H(\theta-\theta_0)$; Newton güncellemesi $\theta^*=\theta_0-H^{-1}\nabla_\theta J(\theta_0)$ (ekrandan, 02:55:00). Hessian $H$ çok büyük boyutta saklanamaz ve tersi pahalıdır.
- Çalışma ortamı
  - Ödev defterleri (`.ipynb`) Jupyter ile yerelde ya da Google Colab'de açılır. Yerelde bir sanal ortam (virtual environment) kurulup `pip` ile JupyterLab yüklenebilir ve `jupyter lab` ile başlatılır. Makine öğrenmesi paketleri için Conda daha iyi yönetim sunar, ama yavaştır; Pixi bunun alternatifi olarak çıkmıştır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Veri güdümlü yaklaşım
  - Elle yazılmış kurallar yerine veri toplayıp makineye öğretmek, bugün başarılı olan yoldur.
- Test zamanında hız
  - Üretim sistemlerinde bir görüntü gelince hemen cevap verilmesi gerekir; bu yüzden en yakın komşunun $O(N)$ tahmin süresi sorundur. Eğitim önceden, yavaş yapılabilir.
- Test setine en sonda bir kez bakılır
  - Hiperparametreler doğrulama setiyle seçilir; test seti yalnız son raporlama içindir.
- Softmax'teki seçimler rastgele değildir
  - Üstel fonksiyon monoton, türevi kolay ve sıralamayı bozmaz; $-\log$ ise KL ıraksamasından ve çapraz entropiden gelir. Parçalar "Lego gibi" birbirine uyacak şekilde seçilmiştir.
- Kağıt kalemle analiz soruları
  - Softmax kaybının en küçük ve en büyük değeri, başlangıçta skorlar yaklaşık eşitken kaybın ne olacağı gibi sorular kağıt kalemle düşünülmelidir; hoca sınavda bu tarz sorular sorduğunu söyledi.
- Gradyan inişinin önemi
  - Son derece basit bir algoritmadır, ama sinir ağı eğitiminde kullanılan bütün yöntemler onun "cilalanmış" sürümleridir.
- Pratik öneri
  - Başlangıç için Adam ya da AdamW; bazen SGD + momentum daha iyi olabilir. İkinci derece yöntemler ancak problem küçükse ya da hesaplama gücü çok fazlaysa denenebilir.

## Kısa Tekrar Notları

- Görüntü sınıflandırma: görüntü → etiket; görüntü bilgisayar için yalnız bir sayı matrisidir.
- K-NN: eğitim $O(1)$, tahmin $O(N)$; L1 ve L2 uzaklığı; $K$ ve uzaklık ölçüsü hiperparametredir.
- Eğitim / doğrulama / test bölmesi; küçük veride k-katlı çapraz doğrulama.
- Doğrusal sınıflayıcı: $f(x,W)=Wx+b$; CIFAR-10'da $W$: $10\times3072$, $b$: $10\times1$.
- Üç yorum: cebirsel (satır başına şablon), görsel (sınıf şablon görüntüsü), geometrik (hiperdüzlem).
- Softmax: $P(k)=e^{s_k}/\sum_j e^{s_j}$; kayıp $L_i=-\log P(y_i)$; kedi örneğinde $L_i=2.04$.
- Toplam kayıp = veri kaybı + $\lambda R(W)$; L2, L1, elastic net.
- Negatif gradyan en dik iniş yönüdür; analitik gradyan kullan, sayısal gradyanla kontrol et.
- SGD: mini-batch ile gradyan tahmini; sorunlar: kötü koşullanma, yerel minimum/eyer noktası, gürültü.
- Momentum, RMSProp, Adam (momentum + RMSProp + bias düzeltmesi), AdamW.
- Öğrenme oranı takvimleri: adım, kosinüs, doğrusal, ters karekök, doğrusal ısınma.
- Newton yöntemi $\theta^*=\theta_0-H^{-1}\nabla J$; derin öğrenmede Hessian çok büyük olduğu için pratik değildir.

## Detaylı Açıklamalar

- **Neden görüntü sınıflandırma zordur?** İnsan için kedi görmek kolaydır, ama bilgisayar yalnızca $32\times32\times3$ gibi bir sayı dizisi görür. Aynı kediye başka açıdan bakmak ya da ışığı değiştirmek bütün piksel değerlerini değiştirir. Nesne arka plana karışabilir, bir kısmı başka bir nesnenin arkasında kalabilir, şekli değişebilir; aynı sınıfın örnekleri birbirine hiç benzemeyebilir. Bazen nesnenin kendisi yetmez, çevresindeki bağlamın da kullanılması gerekir. Bu yüzden kural yazmak yerine örneklerden öğrenen veri güdümlü yöntemler kullanılır.

- **En yakın komşu sınıflayıcı.** `train` fonksiyonu yalnız `self.Xtr = X`, `self.ytr = y` atamasını yapar; `predict` ise her test satırı için `np.sum(np.abs(self.Xtr - X[i,:]), axis=1)` ile L1 uzaklıklarını hesaplayıp `np.argmin` ile en yakın eğitim örneğinin etiketini döndürür (ekrandan, 00:25:00). Hoca, görüntülerin bir dizinde durmasının "eğitimi yapmış olmak" demek olduğunu söyledi. Yaklaşık en yakın komşu algoritmaları bu aramayı çok hızlandırır; bugün büyük dil modellerinde vektör benzerliği aramasında da benzer yöntemler kullanılır. Ancak K-NN ham piksellerle görüntü sınıflandırmada pek kullanılmaz: piksel uzaklığı algısal benzerliği yansıtmaz.

- **L1 ve L2 uzaklığı örneği (ekrandan, 00:30:00).** $O(0,0)$, $A(1,0)$, $B(0.5,0.5)$ için $d_1(O,A)=|0-1|+|0-0|=1$, $d_1(O,B)=0.5+0.5=1$. L2'de $B(1/\sqrt2,1/\sqrt2)$ için $d_2(O,B)=\sqrt{1/2+1/2}=1=d_2(O,A)$. L1'de orijine eşit uzaklıktaki noktalar bir eşkenar dörtgen (kare), L2'de bir çember oluşturur. Bu yüzden L1 koordinat eksenlerine bağlıdır.

- **Doğrusal sınıflayıcının sayısal örneği (ekrandan, 00:50:00).** 4 pikselli giriş görüntüsü $x=[56,231,24,2]^\top$ ve 3 sınıf (kedi, köpek, gemi) için:
  - Kedi satırı $[0.2,-0.5,0.1,2.0]$, $b=1.1$: $11.2-115.5+2.4+4.0+1.1=-96.8$.
  - Köpek satırı $[1.5,1.3,2.1,0.0]$, $b=3.2$: $84+300.3+50.4+0+3.2=437.9$.
  - Gemi satırı $[0,0.25,0.2,-0.3]$, $b=-1.2$: $0+57.75+4.8-0.6-1.2=60.75$. Slaytta 61.95 yazıyor; python ile yapılan kontrolde doğru değer 60.75 çıktı (slayttaki değer büyük olasılıkla biasın eklenmemiş hâlidir).

- **Softmax ve çapraz entropi.** Skorlar ham haliyle olasılık değildir. Önce üstel fonksiyonla pozitif yapılır: $e^{3.2}=24.5$, $e^{5.1}=164.0$, $e^{-1.7}=0.18$. Toplama bölünerek normalleştirilir: $0.13$, $0.87$, $0.00$. Doğru sınıf kedi olduğu için kayıp $-\log 0.13 = 2.04$ olur (doğal logaritma; python ile doğrulandı). Doğru dağılım one-hot vektör $[1,0,0]$ olarak yazılır; iki olasılık dağılımı Kullback-Leibler ıraksaması ya da çapraz entropiyle karşılaştırılır. One-hot hedefte çapraz entropi doğrudan $-\log$ (doğru sınıf olasılığı) değerine indirgenir. Bu kaybın en aza indirilmesi en çok olabilirlik kestirimine (maximum likelihood estimation) karşılık gelir.

- **Düzenlileştirme ve sezgisi.** Slayttaki örnekte iki eğri vardır: $f_1$ eğitim noktalarının hepsinden geçen karmaşık bir eğri, $f_2$ ise düz bir doğrudur. Düz doğru verinin genel eğilimine daha iyi uyar ve yeni verilerde daha iyi genelleme yapar. Düzenlileştirme terimi ağırlıkları küçültmeye zorlayarak daha basit modelleri tercih ettirir. L2 düzenlileştirmesi ağırlıkların birkaç bileşende yoğunlaşması yerine yayılmasını teşvik eder (bkz. genişletilmiş notta $w_1$, $w_2$ örneği). Hoca düzenlileştirmenin ders boyunca farklı biçimlerde yeniden karşımıza çıkacağını söyledi.

- **Optimizasyonun dağ benzetmesi.** Gözleri bağlı biri dağın tepesinden en alçak noktaya inmek ister. Rastgele aramada bu kişinin elinde onu rastgele noktalara ışınlayan bir makine vardır, her noktada yüksekliği ölçer; büyük arama uzayında bu yöntem çok kötüdür. Eğimi izlemede ise kişi ayağıyla çevresini yoklar ve yokuş aşağı yöne adım atar; bu yinelemeli optimizasyondur ve gradyan inişinin temelidir.

- **SGD'nin sorunları ve çözümler.** Eş yükselti çizgileri uzun elips biçimindeyse negatif gradyan hedefi değil, çizgilere dik yönü gösterir; algoritma vadinin bir yamacından ötekine zikzak çizerek ilerler. Yerel minimumda ve eyer noktasında gradyan sıfırdır, ilerleme durur. Momentum, parçacığa bir hız kazandırır: küçük tümsekleri ve eyer noktalarını bu hızla aşar; zikzak yapan yöndeki hız bileşenleri birbirini sönümlerken asıl ilerleme yönündeki bileşen birikir. RMSProp her parametre için ayrı bir etkin öğrenme oranı kullanır. Adam ikisini bias düzeltmesiyle birleştirir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
