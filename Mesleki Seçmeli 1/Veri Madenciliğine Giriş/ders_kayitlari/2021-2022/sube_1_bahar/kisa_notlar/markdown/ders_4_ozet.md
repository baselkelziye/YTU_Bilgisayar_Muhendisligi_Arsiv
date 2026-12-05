# Ders 4 Çalışma Özeti

## Genel Konular

- Önceki dersin kısa tekrarı: Naive Bayes
  - Naive Bayes, Bayes teoremine, yani koşullu olasılığa dayanır. Bütün özniteliklerin (attribute) birbirinden bağımsız olduğu varsayılır.
  - Her özniteliğin ilgili sınıf içindeki koşullu olasılığı hesaplanır; bağımsızlık varsayımı nedeniyle bu olasılıklar çarpılır ve sınıf kararı bu çarpıma göre verilir.
- Destek Vektör Makineleri (Support Vector Machine, SVM): temel fikir
  - İki boyutlu bir düzlem bir doğruyla, üç boyutlu bir uzay bir düzlemle ikiye bölünür; genel adı hiperdüzlemdir (hyperplane). SVM, iki sınıfı ayıran bir doğrusal ayırıcı (hiperdüzlem) arar.
  - Slaytta düzlem, noktalar kümesi olarak $\mathbf{p} = \mathbf{a} + s\mathbf{u} + t\mathbf{v}$, $(s,t) \in \mathbb{R}$ biçiminde verilir; $\mathbf{a}$ orijinden düzlemdeki herhangi bir noktaya giden vektör, $\mathbf{u}$ ve $\mathbf{v}$ düzlemdeki paralel olmayan iki doğrudur. Alternatif gösterim $(\mathbf{p}-\mathbf{a})\cdot\mathbf{n} = 0 \Leftrightarrow \mathbf{p}\cdot\mathbf{n} = \mathbf{a}\cdot\mathbf{n}$'dir; $\mathbf{n}$ normal vektördür ve yalnız bu vektör çarpımını bulmak yeterlidir (ekrandan, 00:05:00).
  - Model öğrenildikten sonra eğitim noktalarına artık gerek kalmaz: yeni bir $x$ noktasının sınıfı, doğrunun hangi tarafında kaldığına bakılarak bulunur. Öğrenilen modelin kendisi bu doğrudur (ekrandan, 00:10:00). Bu yüzden canlı sistemde sınıflandırma çok hızlıdır.
  - Sorun: iki sınıfın arasından sonsuz sayıda doğru geçebilir. Slayt: "Training verileri doğrusal olarak ayrılabilirse, perceptronun belirli doğrusal ayırıcıları bulması garanti edilir. Peki hangisi en optimum?" (ekrandan, 00:25:00).
- Doğru seçimi için tartışılan yaklaşımlar
  - Sınıf merkezlerinin (ortalama) ya da medyanlarının ortasından geçirmek: aykırı değerler (outlier) ve sınıfların dağılım şekli doğruyu kaydırır, bazı noktalar yanlış sınıflanır.
  - Sınıf içi varyansı hesaba katmak: varyansı büyük olan sınıf doğruyu kendine çeker, yine yanlılık riski vardır.
  - Asıl fikir: doğrunun konumunu doğruya yakın noktalar belirler, uzak noktaların etkisi yoktur. Sınıfların birbirine yaklaştığı kenardaki bu uç noktalara destek vektörleri (support vectors) denir.
- Maksimum marjin (en geniş ayırma)
  - Destek vektörlerinden geçen iki paralel sınır arasındaki mesafe (marjin) en büyük yapılır; ayırıcı bu iki sınırın tam ortasından geçer. Bu koşulu sağlayan tek bir doğru vardır.
  - Doğru bir sınıfa yakın olsaydı, test anında o sınıfın ortaya yakın örnekleri yanlış sınıflanırdı; iki tarafa da en uzak olan doğru hatayı en aza indirir.
  - Destek vektörleri, doğrunun oluşturduğu bir vektör değil, bu uç noktaların kendisidir (nokta da bir vektördür).
  - SVM'in üç anahtar fikri: optimizasyonla hatayı en aza indiren bir hiperdüzlem bulmak, marjini en geniş yapmak, kernel yöntemi.
- Esnek marjin (soft margin) SVM (ekrandan, 00:30:00)
  - Sınıflar tam doğrusal ayrılamıyorsa bazı noktaların karşı tarafa geçmesine izin verilir. Bu hata payları gevşek değişkenlerdir (slack variables, $\xi_j$).
  - Slayttaki problem: $\min_{\mathbf{w},b,\xi} \sum_j \xi_j$, koşul $(\mathbf{w}\cdot\mathbf{x}_j + b)\,y_j \geq 1 - \xi_j$, $\forall j$, $\xi_j \geq 0$. Sınırlar $\mathbf{w}\cdot\mathbf{x}+b = +1$, $0$ ve $-1$ doğrularıdır.
  - Slayttaki not: "Yeniden bir doğrusal programlama problemi var ve en verimli çözüm bulunabilir." Her veri noktası için marjin değeri $\geq 1$ ise önemli değildir, $< 1$ ise doğrusal ceza uygulanır.
- Kernel yöntemi (ekrandan, 00:35:00)
  - Ortada bir sınıf, çevresinde halka biçiminde başka bir sınıf olan veri hiçbir doğruyla ayrılamaz; esnek marjin de bunu kurtarmaz. Slayt: "Veri doğrusal olarak ayrılmazsa kernel numarası kullanılıp çözüm bulunabilir" (quadratic kernel, orijinal x-uzayında doğrusal olmayan ayırıcı).
  - Çözüm fikri: veriyi bir üst boyuta taşıyıp orada bir düzlemle kesmek. Kernel, boyutu gerçekten artırmadan ve o maliyeti ödemeden boyut artırılmış gibi bir etki üretir.
  - Gauss (RBF) kernel: içteki sınıfın merkezine bir referans noktası (landmark, $l$) seçilir; her $v$ noktası $K = \dfrac{1}{e^{\|v-l\|^2/(2\sigma^2)}} = \exp\!\left(-\dfrac{\|v-l\|^2}{2\sigma^2}\right)$ ile dönüştürülür (ekrandan, 00:40:00).
  - Landmark'a çok yakın noktada $\|v-l\| \approx 0$ olur ve $K \approx 1/e^0 = 1$ çıkar; uzak noktalarda paydanın üssü büyür ve $K$ hızla 0'a gider. İçteki sınıf 1 civarına, dıştaki sınıf 0 civarına düşer ve aradan yatay bir doğruyla (düzlemle) ayrılabilir.
  - Birden çok öbek varsa birden çok landmark kullanılır: $K = K_1 + K_2$. İkinci öbekteki bir $u$ noktası için $K_1 \approx 1/e^{250} \approx 0$, $K_2 \approx 1$, toplam $\approx 1$ olur (ekrandan, 00:50:00). Yani kernel bileşenleri toplandığında da aynı ayrım elde edilir.
- Sık kullanılan kerneller (ekrandan, 00:45:00)
  - $d$ dereceli polinom: $K(\mathbf{u},\mathbf{v}) = (\mathbf{u}\cdot\mathbf{v})^d$; $d$'ye kadar dereceli polinom: $K(\mathbf{u},\mathbf{v}) = (\mathbf{u}\cdot\mathbf{v}+1)^d$.
  - Gauss kernel: $K(\vec u,\vec v) = \exp\!\left(-\dfrac{\|\vec u-\vec v\|_2^2}{2\sigma^2}\right)$; paydaki terim Öklid uzaklığının karesidir.
  - Sigmoid: $K(\mathbf{u},\mathbf{v}) = \tanh(\eta\,\mathbf{u}\cdot\mathbf{v} + \nu)$. Slayt: "Radial basis ve daha birçok kernel çeşidi mevcut. Aktif araştırma alanı."
  - Kernel verinin dağılım şekline göre seçilir; yüksek boyutta şekil çizilemediği için seçenekler denenir. Kernel tipi ve sayısı hiperparametredir.
- SVM'in düzenlileştirme (regularization) hiperparametreleri: $C$ (cost) ve $\gamma$ (gamma)
  - $C$ yanlış sınıflandırmanın ceza parametresidir ve bütün kernellerde kullanılır. $C$ büyükse eğitimdeki hata pahalıdır; model ayırıcıya en yakın uç noktaları seçer ve marjin daralır. $C$ küçükse hataya göz yumulur, marjin genişler.
  - $\gamma$ yalnız RBF (Gauss) kernel için geçerli bir sabit katsayıdır; Gauss eğrisinin sivri mi yassı mı olacağını belirler. $\gamma$ çok büyükse etki alanı yalnız destek vektörlerini kapsar ve aşırı öğrenme (overfitting) riski doğar; çok küçükse etki alanı bütün veriye yayılır ve model karmaşıklığı yakalayamaz.
  - İkisi de grid search ya da random search ile farklı kombinasyonlar denenerek seçilir.
- Hiperparametre ayarı için eğitim, doğrulama, test ayrımı (ekrandan, 01:05:00)
  - Örnek bölme: verinin %60'ı eğitim, %20'si doğrulama (validation), %20'si test. Eğitim kısmında k-katlı çapraz doğrulama yapılabilir.
  - Örnek denemeler: $C$ için 0.1, 1, 10, 100 gibi değerler, $\gamma$ için 0.1, 1, 10 gibi değerler ve kernel tipi. En iyi kombinasyon doğrulama kümesiyle seçilir, sonra modelin gerçek başarısı hiç görülmemiş test kümesinde ölçülür.
  - Hiperparametreler test kümesine bakarak ayarlanırsa test verisi eğitime sızar; buna veri sızıntısı (data leakage) denir ve ölçülen başarı gerçekçi olmaz.
- Çok sınıflı SVM: bire karşı hepsi (one vs all) (ekrandan, 01:00:00)
  - Slayttaki üç sınıflandırıcı: "$-$ vs $\{o,+\}$, ağırlıklar $w_-$", "$+$ vs $\{o,-\}$, ağırlıklar $w_+$", "$o$ vs $\{+,-\}$, ağırlıklar $w_o$".
  - Kategori tahmini: $\hat y \leftarrow \arg\max_k \; w_k\cdot x + b_k$.
  - İki sınıfta tek doğru yeter; üç ve daha fazla sınıfta her sınıf için bir doğru çizilir, sınıf bu doğruların birlikte değerlendirilmesiyle bulunur.
- SVM'in değerlendirmesi
  - Genel problemlerde başarılıdır, karmaşık problemleri çözebilir; büyük derin öğrenme kapasitesi yoksa iyi bir seçenektir. Eğitilmiş modelin uygulanması hızlıdır.
  - Eğitimi Naive Bayes ve karar ağacına göre yavaştır, satır sayısı ve boyut arttıkça zorlanır; yapay sinir ağlarına göre eğitimi daha kısadır.
  - Yorumlanabilirliği düşüktür; yapay sinir ağları gibi bir kara kutu sayılır.
- Yapay sinir ağları (Artificial Neural Network, ANN) ve türleri (ekrandan, 01:25:00)
  - Yapay sinir ağları ile derin öğrenme aynı temel yapıyı kullanır. Az gizli katmanlı ve öznitelikleri kullanıcının seçtiği yapı çok katmanlı algılayıcıdır (Multi Layer Perceptron, MLP); öznitelikleri kendisi çıkaran, çok katmanlı yapıya derin öğrenme denir.
  - Slayttaki üç tür: Multi Layer Perceptron, Recurrent Neural Network, Convolutional Neural Network. Hangisinin kullanılacağını verinin tipi belirler.
  - MLP: öznitelikleri birbirinden bağımsız varsayılan yapısal (tablo biçimli, sayısal) veriler için.
  - RNN: sıralı veriler için (hisse fiyatı gibi zaman serileri, metin). Bir noktanın değeri öncekilere bağlıdır; "data love" ile kelimelerin yeri değişince anlam değişir (ekrandan, 01:35:00). RNN önceki noktaların etkisini hafızada tutar. Mesafe uzadıkça baştaki etkinin kaybolmasına kaybolan gradyan problemi (vanishing gradient) denir; çözüm olarak LSTM ve GRU, ayrıca iki yönlü (bi-directional) sürümleri kullanılır.
  - CNN: görüntü verileri için. Görüntü piksel değerlerinden oluşur; konvolüsyon çerçeveleri (filtre) ile özellik çıkarılır (feature extraction), boyut küçültülür, sonuç düzleştirilip (flatten) MLP'ye verilir. Tahtadaki 2x2 çerçeve örneğinde 0.3, 0.5, 0.3 ve 0.7 değerlerinden en büyüğü (0.7) tek değere indirilir (ekrandan, 01:45:00).
  - Ders sonrası not: hoca bu en büyük değeri alma işlemini konvolüsyon çerçevesi olarak anlattı ve "dörde dört" dedi; tahtadaki çerçeve 2x2'dir (dört değer) ve en büyük değeri seçme işlemi CNN'de büyük olasılıkla max pooling adını alır. Konvolüsyon ise filtre ağırlıklarıyla çarpıp toplama işlemidir.
- Yapay nöron (perceptron) (ekrandan, 01:50:00)
  - Bir nöron girdileri ($x_1, \dots, x_n$) ağırlıklarla ($w_1, \dots, w_n$) çarpıp toplar, bias ekler ve sonucu bir aktivasyon fonksiyonundan geçirir: $f(w_1x_1 + w_2x_2 + \dots + w_nx_n + \text{bias})$.
  - Aktivasyon sigmoid ise tek nöron lojistik regresyon olur: $\sigma(z) = \dfrac{1}{1+e^{-z}}$, $z = \mathbf{w}^T\mathbf{x}$. Çıktı 0 ile 1 arasındadır; 0.5'in üstü 1, altı 0 sınıfı sayılır (tahtada örnek çıktı 0.59).
  - Model, öğrenilen ağırlık değerlerinin kendisidir.
  - Çok nöronlu ağda girdi katmanı (input layer), gizli katmanlar (hidden layer) ve çıktı katmanı (output layer) vardır (ekrandan, 01:55:00).
- Slayttaki ANN örneği (ekrandan, 02:15:00)
  - Üç ikili girdi, ağırlıkları 0.3, eşik $t = 0.4$: $Y = I(0.3X_1 + 0.3X_2 + 0.3X_3 - 0.4 > 0)$, $I(z)$ koşul doğruysa 1, değilse 0. Tablodaki 8 satırın hepsi bu formülle doğru çıkar (python ile kontrol edildi): en az iki girdi 1 ise $Y = 1$.
- Öğrenme: ileri besleme, hata ve geri yayılım (backpropagation)
  - İleri beslemede (feed-forward) girdiler ağırlıklarla çarpılıp katman katman çıktıya taşınır ve tahmin üretilir. Başta ağırlıklar rastgele (ya da hepsi 1) atanır.
  - Gerçek değer ile tahmin arasındaki fark hatadır. Toplam maliyet: $\text{toplam cost} = \dfrac{1}{2}\sum_{i=1}^{n}(y_i - y_i')^2$ (ekrandan, 02:05:00).
  - Geri yayılım, zincir kuralıyla türev alarak ağırlıkları hatayı azaltacak yönde günceller. Güncelleme adımının büyüklüğünü öğrenme oranı (learning rate, örnek 0.01) belirler: $w_{t+1} = w_t \mp \text{learning rate}$ (tahtadaki gösterim).
  - Bias sabit bir değerdir; güncellenen onun katsayısıdır. Bias, aktivasyon fonksiyonunu sağa sola kaydırır; doğrusal regresyondaki $y = mx + b$ ifadesinde $b$ olmasa bütün doğrular orijinden geçmek zorunda kalırdı.
- Gradyan inişi (gradient descent) türleri
  - Gradyan inişi eğimi ölçer ve eğimin azaldığı yönde ilerler; minimuma ulaşınca durulur. Yerel minimuma takılma riski vardır.
  - Batch gradient descent: her güncellemede bütün eğitim verisinin ortalama gradyanını kullanır. Kayıp düzgün azalır ama büyük veride çok yavaştır.
  - Stochastic gradient descent: her güncellemede rastgele seçilen tek bir kaydı kullanır. Kayıp dalgalanır, ama rastgelelik global minimuma yaklaşma şansını artırır.
  - Mini-batch: 30-60 gibi küçük gruplar kullanır; iki yaklaşımın avantajlarını birleştirir ve paralelleştirilebildiği için GPU'da hızlı eğitilir. Büyük verilerde genelde tercih edilen budur.
- Aktivasyon ve kayıp fonksiyonları
  - Sigmoid (0 ile 1 arası), tanh ($-1$ ile 1 arası, daha keskin geçiş), ReLU ($\max(0, z)$), Leaky ReLU (negatif kısımda küçük bir eğim), ayrıca ELU ve Maxout. En iyisi veriye göre değişir; ReLU birçok problemde öne çıkar.
  - Kayıp fonksiyonu olarak genelde ortalama karesel hata (MSE) ya da cross-entropy kullanılır; tek şart türevlenebilir olmasıdır.
  - Slayttaki eğitim amacı: $J(\theta) = \arg\min_\theta \dfrac{1}{T}\sum_t l(f(\mathbf{x}^{(t)};\theta), y^{(t)}) + \lambda\Omega(\theta)$, $\theta = W_1, W_2, \dots, W_n$; ilk terim kayıp fonksiyonu, ikincisi düzenleyicidir (regularizer) (ekrandan, 02:25:00).
  - Dropout: aşırı öğrenmeyi önlemek için rastgele seçilen bazı nöronların devre dışı bırakılmasıdır.
- Yapay sinir ağlarının zayıf ve güçlü yanları (ekrandan, 02:35:00)
  - Zayıflıkları: uzun eğitim süresi; ağ topolojisi gibi deneysel belirlenen çok sayıda parametre; kötü yorumlanabilirlik; çok veri ihtiyacı.
  - Güçlü yanları: gürültüye (noise) toleransı yüksek; görülmemiş kalıpları sınıflandırabilir; sürekli değerli girdi ve çıktılar için uygun; çok çeşitli gerçek dünya verilerinde başarılı; algoritmaları doğası gereği paraleldir; kural çıkarma teknikleri geliştirilmektedir.
- Derin öğrenme mi, klasik makine öğrenmesi mi?
  - Problem basitse lojistik regresyon, SVM, karar ağacı, random forest ya da Naive Bayes gibi daha basit modeller yeter; hem ucuz hem yorumlanabilirdir.
  - Problem çok karmaşıksa (görüntü, doğal dil, zaman serisi) derin öğrenme öne çıkar. Önce basit modellerle başlanmalı, yetmezse karmaşık modellere geçilmelidir.

## Hocanın Özellikle Vurguladığı Kısımlar

- SVM'de öğrenilen modelin kendisi ayırıcı doğrudur
  - Eğitim bittikten sonra yeni noktayı sınıflamak için eğitim verisine gerek kalmaz; bu yüzden uygulama anında çok hızlıdır.
- Doğrunun konumunu yalnız destek vektörleri belirler
  - Sınıfın içindeki ya da uzaktaki noktaların ayırıcıya etkisi yoktur. Ayırıcı iki sınıfa da en uzak olacak şekilde, marjini en büyük yapacak biçimde seçilir.
- Kernel, maliyet üretmeden boyut artırmış gibi bir etki yapar
  - Gauss kernel ile landmark'a yakın noktalar 1'e, uzak noktalar 0'a yakınsar ve doğrusal olmayan veri doğrusal ayrılabilir hale gelir.
- $C$ ile $\gamma$ arasındaki fark
  - $\gamma$ yalnız RBF kernel için geçerlidir ve Gauss eğrisinin sivriliğini belirler; $C$ bütün kernellerde kullanılan yanlış sınıflandırma cezasıdır.
- Hiperparametre ayarı doğrulama kümesiyle yapılmalıdır
  - Test kümesiyle ayar yapmak veri sızıntısıdır; veri eğitim, doğrulama ve test olarak üçe bölünmelidir.
- Veri tipine göre ağ türü seçilir
  - Sıralı verilerde (zaman serisi, metin) standart MLP kullanılmaz, RNN/LSTM/GRU kullanılır; görüntüde CNN kullanılır.
- Derin öğrenme her şeyi çözmez
  - Önce basit, iyi bilinen modellerle başlanmalıdır. Derin öğrenmenin eğitim maliyeti (süre, GPU, elektrik) yüksektir ve gereksiz karmaşık model aşırı öğrenmeye yol açabilir.

## Kısa Tekrar Notları

- SVM: iki sınıf arasındaki marjini en büyük yapan hiperdüzlem; destek vektörleri sınıfların kenarındaki uç noktalardır.
- Sonsuz sayıda ayırıcı doğru vardır; maksimum marjin koşulu tek bir doğru seçer.
- Soft margin: gevşek değişkenler $\xi_j$ ile bazı hatalara izin verilir; $(\mathbf{w}\cdot\mathbf{x}_j+b)y_j \geq 1-\xi_j$, $\xi_j \geq 0$.
- Kernel: doğrusal ayrılamayan veriyi üst boyuttaymış gibi ayrılabilir yapar. Gauss: $\exp(-\|u-v\|^2/(2\sigma^2))$; polinom: $(u\cdot v)^d$, $(u\cdot v+1)^d$; sigmoid: $\tanh(\eta\,u\cdot v+\nu)$.
- Gauss kernelde uzaklık 0 ise değer 1, uzaklık büyüdükçe değer hızla 0'a gider. Birden çok landmark varsa bileşenler toplanır.
- $C$ büyük: dar marjin, eğitim hatasına az tolerans. $\gamma$ büyük (RBF): dar etki alanı, aşırı öğrenme riski.
- Veri bölme örneği: %60 eğitim, %20 doğrulama, %20 test. Test verisiyle ayar yapmak veri sızıntısıdır.
- Çok sınıflı SVM: bire karşı hepsi; $\hat y = \arg\max_k w_k\cdot x + b_k$.
- Yapay sinir ağı türleri: MLP (yapısal veri), RNN/LSTM/GRU (sıralı veri), CNN (görüntü).
- Nöron: $f(\sum_i w_ix_i + \text{bias})$; sigmoid aktivasyonlu tek nöron lojistik regresyondur.
- Toplam maliyet $\frac{1}{2}\sum(y_i - y_i')^2$; geri yayılım zincir kuralıyla ağırlıkları günceller; öğrenme oranı adım büyüklüğüdür.
- Batch: bütün veri, düzgün ama yavaş. Stochastic: tek kayıt, dalgalı. Mini-batch: küçük gruplar, pratikte tercih edilir.
- Aktivasyonlar: sigmoid, tanh, ReLU, Leaky ReLU, ELU, Maxout. Kayıp: MSE, cross-entropy.
- Yapay sinir ağları güçlü ama çok veri ister, yavaş eğitilir ve yorumlanması zordur.

## Detaylı Açıklamalar

- **SVM'in sezgisi.** İki boyutlu bir düzlemde artı ve eksi sınıfları ayırmak için bir doğru yeterlidir. Model bu doğruyu bir kez öğrendikten sonra yeni gelen bir $x$ noktasının sınıfını bulmak için yalnız doğruya bakılır: nokta doğrunun bir tarafındaysa artı, öbür tarafındaysa eksi sınıfındadır. Sorun, iki grubun arasından sonsuz sayıda doğrunun geçebilmesidir. Derste önce öğrencilerle birlikte farklı çözümler tartışıldı: sınıf ortalamalarının ya da medyanlarının ortasından geçmek aykırı değerler ve sınıfların dağılım şekli yüzünden doğruyu kaydırır; sınıf içi varyansı hesaba katmak da varyansı büyük sınıfın doğruyu kendine çekmesine yol açar. Sonunda şu fikre varıldı: doğrunun nereden geçeceğini sınıfların birbirine en çok yaklaştığı yerdeki noktalar belirler, sınıfın içindeki uzak noktaların hiçbir etkisi yoktur. Bu uç noktalar destek vektörleridir. SVM, iki taraftaki destek vektörlerinden geçen paralel sınırlar arasındaki mesafeyi en büyük yapar ve ayırıcıyı bu sınırların tam ortasına koyar. Ayırıcı bir sınıfa daha yakın olsaydı, test anında o sınıfın ortaya yakın örnekleri karşı sınıfa atanırdı; iki tarafa da en uzak olan doğru bu hatayı en aza indirir.

- **Soft margin.** Gerçek verilerde bazı artılar eksilerin arasına, bazı eksiler artıların arasına karışabilir. Bu durumda tam bir doğrusal ayırma yoktur. Soft margin SVM, gevşek değişkenler ($\xi_j$) ile belli miktarda hataya izin verir ve toplam hatayı ($\sum_j \xi_j$) en aza indirir. Slayttaki koşul $(\mathbf{w}\cdot\mathbf{x}_j + b)\,y_j \geq 1 - \xi_j$ ve $\xi_j \geq 0$'dır: marjin değeri 1'den büyük ya da eşit olan noktalar önemli değildir, 1'den küçük olanlara doğrusal ceza uygulanır. Bu bir doğrusal programlama problemidir ve verimli çözülebilir (ekrandan, 00:30:00).

- **Kernel ve Gauss örneği.** Ortada kırmızı noktalar, çevresinde halka biçiminde mavi noktalar olan bir veri hiçbir doğruyla ayrılamaz; esnek marjin de bu durumu kurtarmaz. Bir öğrencinin önerdiği gibi boyut artırılıp üç boyutta bir düzlemle kesmek mümkündür, ama boyut artırmak hesaplama maliyeti getirir. Kernel yöntemi bunu maliyetsiz yapar. Kırmızıların merkezine bir landmark ($l$) konur ve her nokta $K = 1/e^{\|v-l\|^2/(2\sigma^2)}$ ile dönüştürülür (ekrandan, 00:40:00). Landmark'a çok yakın bir noktada fark sıfıra yaklaşır, $K = 1/e^0 = 1$ olur. Hoca uzak bir nokta için uzaklığı 5 birim aldı: $5^2$ büyük, standart sapma küçük olduğundan payda $e^{20}$ gibi büyük bir sayı olur ve $K$ sıfıra yaklaşır. Sonuçta kırmızılar 1 civarına, maviler 0 civarına düşer; bir öğrencinin dediği gibi veri Gauss eğrisi üzerine eşlenmiş olur ve aradan yatay bir doğruyla kesilebilir. Verilerde iki ayrı kırmızı öbek varsa iki landmark ($l_1$, $l_2$) kullanılır ve kernel $K_1 + K_2$ olur. İkinci öbekteki bir nokta için $K_1 \approx 1/e^{250} \approx 0$, $K_2 \approx 1$ ve toplam $\approx 1$ çıkar (ekrandan, 00:50:00); yani bileşenler toplandığında yine aynı ayrım elde edilir.

- **$C$ ve $\gamma$.** $C$ (cost), yanlış sınıflandırmanın cezasıdır. $C$ büyük seçilirse eğitimde hata yapmak pahalı olur; model ayırıcıya en yakın uç noktaları seçer ve aradaki boşluk daralır. $C$ küçük seçilirse hataya biraz göz yumulur ve boşluk genişler. $\gamma$ ise yalnız RBF kernelde, Gauss fonksiyonunun içine eklenen sabit bir katsayıdır; bir öğrencinin sorusu üzerine Gauss dağılımının üst kısmının sivri mi yassı mı olacağını belirlediği söylendi. $\gamma$ çok büyükse etki alanı yalnız destek vektörlerini kapsar, çok küçükse bütün veri kümesine yayılır. İki parametre farklı kombinasyonlarla denenerek aşırı öğrenme önlenir.

- **Eğitim, doğrulama ve test.** Hiperparametre ayarında veri üçe bölünür (ekrandan, 01:05:00). Örnekte %20 test olarak ayrılır, kalan verinin bir bölümü (%20) doğrulama için kullanılır ve eğitim için %60 kalır. Eğitim kısmında k-katlı çapraz doğrulama yapılabilir. $C$, $\gamma$ ve kernel tipinin farklı değerleri denenir, en iyisi doğrulama kümesiyle seçilir, sonra modelin hiç görmediği test kümesiyle gerçek başarı ölçülür. Hiperparametreler doğrudan test kümesine bakılarak ayarlanırsa test verisi eğitime sızmış olur (data leakage) ve ölçülen başarı gerçekçi olmaz.

- **Yapay sinir ağında öğrenme.** Bir nöron $f(w_1x_1 + \dots + w_nx_n + \text{bias})$ hesaplar (ekrandan, 01:50:00). Başta ağırlıklar bilinmediği için rastgele atanır. İleri beslemede bir eğitim satırının girdileri katman katman çarpılıp çıktıya taşınır; örneğin gerçek değer 1 iken tahmin 0.1 çıkarsa aradaki fark hatadır. Bütün satırların hatası toplam maliyette birleşir: $\frac{1}{2}\sum_{i=1}^n (y_i - y_i')^2$ (ekrandan, 02:05:00). Amaç bu maliyeti en küçük yapan $w_{ij}$ ağırlıklarını bulmaktır. Bütün kombinasyonları denemek imkansız olduğu için gradyan inişi kullanılır: eğim ölçülür, hatanın azaldığı yönde öğrenme oranı kadar adım atılır. Geri yayılım bu türevleri zincir kuralıyla çıktıdan girdiye doğru hesaplar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
