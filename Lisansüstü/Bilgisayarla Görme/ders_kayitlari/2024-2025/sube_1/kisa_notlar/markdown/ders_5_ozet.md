# Ders 5 Çalışma Özeti

## Genel Konular

- Yapay sinir ağlarında eğitim döngüsü
  - Etiketli verinin bir grubu (batch) modele verilir, model tahmin (prediction) üretir. Tahmin ile gerçek etiket (target) arasındaki farktan bir hata (loss) hesaplanır.
  - Hata geri yayılım (backpropagation) ile ağa geri gönderilir ve ağırlıklar güncellenir. Döngü, en iyi modele ulaşılana kadar tekrarlanır.
  - Bu bir optimizasyon problemidir: amaç fonksiyonu (objective) tanımlanmışsa maksimize, maliyet (cost) fonksiyonu tanımlanmışsa minimize edilir. Hata söz konusu olduğunda hata minimize edilir.
  - Türev tabanlı yöntemler yerel minimumlara takılabilir; bu yüzden farklı başlangıç koşullarıyla birden çok kez çalıştırılarak küresel minimuma ulaşılmaya çalışılır.
- Doğrusal sınıflandırıcı ve skor fonksiyonu: $f(x, W) = Wx$ (ekrandan, 00:25:00)
  - CIFAR-10 görüntüsü $32 \times 32 \times 3$ boyutludur. Düzleştirilince (flatten) $32 \cdot 32 \cdot 3 = 3072$ elemanlı bir sütun vektörü $x$ elde edilir.
  - $W$ ağırlık matrisinin satır sayısı sınıf sayısı (CIFAR-10 için 10), sütun sayısı $x$'in uzunluğudur (3072). Yani $W$ $10 \times 3072$, sonuç $Wx$ ise $10 \times 1$ boyutlu skor vektörüdür.
  - $W$'nin içindeki değerler modelin öğreneceği parametrelerdir. En büyük skoru veren sınıf, tahmin edilen sınıftır.
  - Gösterim: büyük ve kalın harf matrisi, küçük harf vektörü gösterir.
- Küçük sayısal örnek: 4 pikselli görüntü, 3 sınıf (ekrandan, 00:30:00)
  - $W$ $3 \times 4$, $x = (56, 231, 24, 2)^T$, sapma $b = (1.1, 3.2, -1.2)^T$. Skor $f(x_i; W, b) = Wx_i + b$.
  - Slaytta skorlar: cat $-96.8$, dog $437.9$, ship $61.95$. Görüntü kedi olduğu halde en büyük skor dog sınıfında, cat skoru en küçük: başlangıç ağırlıkları kötü, kayıp büyük.
- Kayıp fonksiyonu: çok sınıflı SVM (hinge) kaybı (ekrandan, 01:00:00)
  - $L_i = \sum_{j \neq y_i} \max(0,\; s_j - s_{y_i} + 1)$; $s = f(x_i, W)$, $y_i$ gerçek sınıf etiketi.
  - Gerçek sınıfın satırı toplamaya katılmaz; diğer her sınıfın skoru gerçek sınıfın skoruyla karşılaştırılır.
  - Toplam (ortalama) kayıp: $L = \frac{1}{N}\sum_{i=1}^{N} L_i$.
  - NumPy ile vektörel hesap: skorlar $W \cdot x$, `margins = max(0, scores - scores[y] + 1)`, gerçek sınıfın marjı 0 yapılır, marjlar toplanır.
- Optimizasyon (ekrandan, 01:10:00)
  - Stokastik gradyan iniş (SGD): gradyanlar mini-batch'lerden hesaplandığı için gürültülüdür. $\nabla_W L(W) = \frac{1}{N}\sum_i \nabla_W L_i(x_i, y_i, W)$.
  - Momentumlu SGD: sabit adım yerine momentum eklenerek daha hızlı yakınsama sağlanır.
  - Adaptive Gradient (AdaGrad) ve bugün çok kullanılan Adam (Adaptive Moment Estimation).
- Eğitim hatasının ötesi: aşırı öğrenme (overfitting) (ekrandan, 01:15:00)
  - Eğitim kaybı düşerken eğitim doğruluğu artar (grafikte yaklaşık 0.7'nin üstüne), ama doğrulama (validation) doğruluğu düşük kalır; aradaki boşluk (gap) açılır.
  - Sebep: eğitim verisinin az ya da gürültülü olması; model genelleme yapamıyor.
  - Çözüm yolları: düzenlileştirme terimi, dropout, veri artırma.
- Düzenlileştirme (regularization) (ekrandan, 01:20:00)
  - Kayba $\lambda R(W)$ terimi eklenir.
  - L2: $R(W) = \sum_k \sum_l W_{k,l}^2$ (weight decay); L1: $R(W) = \sum_k \sum_l |W_{k,l}|$; Elastic net (L1+L2): $R(W) = \sum_k \sum_l \beta W_{k,l}^2 + |W_{k,l}|$.
- Dropout (ekrandan, 01:25:00 ve 01:30:00)
  - Eğitimde her katmandaki nöronların bir kısmı rastgele sıfırlanır (2014'te önerildi). Örneğin %50 ile 4 nöronlu katmanda rastgele 2 nöron kapatılır.
  - Kodda her gizli katman çıktısı için `np.random.rand(*H.shape) < p` ile bir maske üretilir ve çıktı bu maskeyle çarpılır.
  - Anlamsal yorum: her nöron kulak, kuyruk, kürk gibi bir parçayı tanımaya odaklanabilir; dropout ağın tek bir özelliğe bel bağlamasını engeller. Ayrıca parametre paylaşan büyük bir model topluluğunu (ensemble) eğitmek gibi düşünülebilir: her ikili maske bir modeldir.
  - Test zamanında maske kullanılmaz, bütün nöronlar aktiftir; aktivasyonlar $p$ ile ölçeklenir.
- Veri artırma (data augmentation) (ekrandan, 01:50:00)
  - Yatay çevirme (aynalama), rastgele kırpma ve ölçekleme, renk ve parlaklık oynamaları, öteleme, döndürme, germe, kaydırma (shearing), lens bozulması.
- Transfer öğrenme (ekrandan, 01:55:00)
  - ImageNet (1000 sınıf) ile eğitilmiş bir CNN alınır. Veri azsa ve sınıf sayısı $C$ ise bütün katmanlar dondurulur, yalnız son tam bağlantılı katman (FC-C) yeniden başlatılıp eğitilir.
  - Veri daha çoksa yalnız evrişim katmanları dondurulur, tam bağlantılı katmanlar eğitilir.
- AlexNet'te boyut ve parametre hesabı (ekrandan, 02:00:00)
  - Çıkış boyutu: $(N - F)/S + 1$. Giriş $227 \times 227 \times 3$, 96 adet $11 \times 11$ filtre, adım 4: $(227-11)/4 + 1 = 55$, çıkış $55 \times 55 \times 96$.
  - Parametre: $11 \cdot 11 \cdot 3 \cdot 96 = 34\,848 \approx 35$ bin, artı 96 sapma.
  - Sonraki katmanda $5 \times 5$ filtrelerin derinliği önceki çıkışın derinliği kadar olur: $5 \times 5 \times 96$.
- Bilgisayarla görmede görevler (ekrandan, 02:15:00)
  - Görüntü sınıflandırma, anlamsal bölütleme (semantic segmentation), sınıflandırma + konumlandırma (localization), nesne tespiti (object detection), örnek bölütleme (instance segmentation).
- Anlamsal bölütleme yöntemleri (ekrandan, 02:20:00 ve 02:25:00)
  - Kayan pencere (sliding window): örtüşen yamalarda aynı hesap tekrar yapılır, çok verimsiz.
  - Tam evrişimli ağ (fully convolutional): çıkış $H \times W \times C$ skor hacmidir; her pikselde en yüksek skorlu sınıf seçilir.
  - Ağ içinde aşağı örnekleme (pooling, adımlı evrişim) ve yukarı örnekleme: en yakın komşu, "bed of nails", max unpooling, transpoz evrişim.
- Sınıflandırma + konumlandırma ve nesne tespiti (ekrandan, 02:30:00 ve 02:35:00)
  - Çok görevli kayıp: sınıf skorları için softmax kaybı, kutu koordinatları $(x, y, w, h)$ için L2 kaybı; ikisi toplanır.
  - R-CNN: önce aday bölgeler (RoI, yaklaşık 2000) önerilir, her bölge ayrı ayrı ConvNet'ten geçirilir; yavaş. Faster R-CNN önce evrişim, sonra bölge önerisi yapar, çok daha hızlıdır.
  - YOLO (You Only Look Once): bölge önerisi olmadan tek aşamalı tespit.

## Hocanın Özellikle Vurguladığı Kısımlar

- Çıkış boyutu ve parametre sayısı hesabı
  - Evrişim katmanlarının çıkış boyutunun ve parametre sayısının elle hesaplanabilmesi gerektiği vurgulandı. Çıkış boyutu formülünde "+1" bölmeden sonra eklenir, paydaya değil.
  - Giriş katmanında filtre derinliği renk kanalı sayısıdır (3); sonraki katmanlarda önceki çıkışın derinliğidir.
- Filtre sayısı kadar sapma (bias) da parametre olarak eklenir.
- Hinge kaybında gerçek sınıfın satırı atlanır
  - $j \neq y_i$ koşuluna dikkat edilmeli; doğru sınıflandırılan örneğin kaybı 0 çıkmalıdır.
- Slayttaki hesap hatası
  - Kurbağa örneğinde slayt "+1" terimini eklememiş: doğru sonuç $6.3 + 6.6 = 12.9$ olmalıdır.
- Dropout test zamanında farklı uygulanır
  - Test zamanında maske yoktur, bütün nöronlar aktiftir; yalnız ölçekleme yapılır.
- Klasik işlemler de önemli
  - Konvolüsyon, yoğunluk dönüşümü, histogram eşitleme ve morfolojik işlemlerin küçük görüntüler üzerinde kağıt üzerinde hesaplanması önceki derslerde çalışıldı.

## Kısa Tekrar Notları

- Eğitim döngüsü: batch → tahmin → kayıp → geri yayılım → ağırlık güncelleme.
- $f(x, W) = Wx + b$; $W$ boyutu (sınıf sayısı) × (girdi uzunluğu).
- SVM kaybı: $L_i = \sum_{j \neq y_i}\max(0, s_j - s_{y_i} + 1)$; $L = \frac{1}{N}\sum_i L_i$.
- Örnek kayıplar: kedi 2.9, araba 0, kurbağa 12.9 (slaytta yanlışlıkla 10.9).
- SGD gürültülüdür; momentum, AdaGrad, Adam yakınsamayı hızlandırır.
- Eğitim ve doğrulama doğruluğu arasındaki açık boşluk aşırı öğrenme işaretidir.
- Aşırı öğrenmeye karşı: $\lambda R(W)$ (L2, L1, elastic net), dropout, veri artırma.
- Dropout: eğitimde rastgele maske, testte maskesiz ve $p$ ile ölçekli.
- Transfer öğrenme: az veride yalnız son FC katmanı, daha çok veride bütün FC katmanları eğitilir.
- Evrişim çıkışı: $(N - F)/S + 1$; AlexNet ilk katman $55 \times 55 \times 96$, $34\,848$ ağırlık + 96 sapma.
- Görevler: sınıflandırma, anlamsal bölütleme, sınıflandırma + konumlandırma, nesne tespiti, örnek bölütleme.
- Yukarı örnekleme: en yakın komşu, bed of nails, max unpooling (konum bilgisi saklanır), transpoz evrişim.
- R-CNN (iki aşamalı, yavaş) → Faster R-CNN (önce evrişim) → YOLO (tek aşamalı).
- Korelasyon ile konvolüsyon farkı: konvolüsyonda maske iki eksende çevrilir (flip), sonrası aynıdır.

## Detaylı Açıklamalar

- **Skor fonksiyonu ve küçük örnek.** Doğrusal sınıflandırıcı, düzleştirilmiş görüntü vektörünü ağırlık matrisiyle çarpar ve sapma ekler. 4 pikselli örnekte $W = \begin{bmatrix}0.2 & -0.5 & 0.1 & 2.0\\ 1.5 & 1.3 & 2.1 & 0.0\\ 0 & 0.25 & 0.2 & -0.3\end{bmatrix}$, $x = (56, 231, 24, 2)^T$, $b = (1.1, 3.2, -1.2)^T$ verilir (ekrandan, 00:30:00). Cat skoru $0.2\cdot56 - 0.5\cdot231 + 0.1\cdot24 + 2\cdot2 + 1.1 = -96.8$, dog skoru $437.9$ çıkar. Görüntü kedi olduğu halde en düşük skor cat sınıfındadır; bu, başlangıç ağırlıklarının kötü olduğunu ve kaybın büyük olacağını gösterir.
  - Ders sonrası not: Slaytta ship skoru $61.95$ yazıyor; verilen değerlerle hesap $0 + 0.25\cdot231 + 0.2\cdot24 - 0.3\cdot2 - 1.2 = 60.75$ eder (python ile doğrulandı). Bu slayt hatası derste konuşulmadı.
- **CIFAR-10 skor tablosu.** Üç görüntü (kedi, araba, kurbağa) için 10 sınıfın skoru tabloda verilir (ekrandan, 00:35:00). Kedi görüntüsünde cat skoru 2.9 iken en büyük skor dog sınıfında (8.02); araba görüntüsünde automobile skoru 6.04 en büyüktür ve doğru sınıflandırılmıştır; kurbağa görüntüsünde frog skoru $-4.34$ iken en büyük skor truck sınıfındadır (6.14). Amaç gerçek sınıfın skorunu en büyük yapacak $W$'yi bulmaktır.
- **SVM kaybının adım adım hesabı** (ekrandan, 01:00:00 ve 01:05:00). Üç sınıflı küçük tabloda skorlar: kedi görüntüsü (cat 3.2, car 5.1, frog $-1.7$), araba görüntüsü (1.3, 4.9, 2.0), kurbağa görüntüsü (2.2, 2.5, $-3.1$).
  - Kedi: $\max(0, 5.1 - 3.2 + 1) + \max(0, -1.7 - 3.2 + 1) = \max(0, 2.9) + \max(0, -3.9) = 2.9 + 0 = 2.9$.
  - Araba: $\max(0, 1.3 - 4.9 + 1) + \max(0, 2.0 - 4.9 + 1) = \max(0, -2.6) + \max(0, -1.9) = 0$. Doğru sınıflandırılan örneğin kaybı 0'dır.
  - Kurbağa: $\max(0, 2.2 - (-3.1) + 1) + \max(0, 2.5 - (-3.1) + 1) = 6.3 + 6.6 = 12.9$. Hoca, slaytın "+1" terimini unutarak $5.3 + 5.6 = 10.9$ yazdığını belirtti.
  - Ders sonrası not: Hoca ortalama kaybı slayttaki değerlerle $(2.9 + 0 + 10.9)/3 = 4.6$ olarak verdi. Düzeltilmiş kurbağa kaybıyla doğrusu $(2.9 + 0 + 12.9)/3 \approx 5.27$ olur (python ile doğrulandı). Araba örneğinde hoca $1.3 - 4.9 + 1$ için "2.6" dedi; işaretiyle sonuç $-2.6$'dır ve maksimum 0 olur.
- **Optimizasyon.** Ortalama kayıp $L(W) = \frac{1}{N}\sum_{i=1}^{N} L_i(x_i, y_i, W)$, gradyanı da her örneğin gradyanının ortalamasıdır (ekrandan, 01:10:00). SGD gradyanları mini-batch'lerden hesapladığı için minimuma doğru gürültülü, zikzaklı bir yol izler. Momentum eklemek, fark büyükken büyük, küçülünce küçük adımlarla daha hızlı yakınsamayı sağlar. AdaGrad ve Adam benzer mantıkla adım boyunu uyarlar. Eğitim kaybı adım sayısıyla (grafikte 20 000 adıma kadar) sıfıra yaklaşır ama tam sıfır olmaz; çok uzun eğitmek aşırı öğrenme riskini artırır, bu yüzden uygun bir ara noktadaki parametreler alınabilir.
- **Aşırı öğrenmeyle mücadele.** Eğitim doğruluğu artarken doğrulama doğruluğu yerinde sayıyorsa model genelleme yapamıyordur (ekrandan, 01:15:00). İlk çare kayba $\lambda R(W)$ eklemektir; L2'de ağırlıkların kareleri toplanır (ekrandan, 01:20:00). İkinci çare dropout'tur: kodda `U1 = np.random.rand(*H1.shape) < p` ile maske üretilir ve `H1 *= U1` ile uygulanır; aynı şey ikinci gizli katmana da yapılır, çıktı katmanında maske yoktur (ekrandan, 01:25:00). Test zamanında `H1 = np.maximum(0, np.dot(W1, X) + b1) * p` gibi yalnız ölçekleme yapılır; amaç her nöronun test çıkışının eğitimdeki beklenen çıkışına eşit olmasıdır (ekrandan, 01:30:00). Üçüncü çare veri artırmadır.
  - Ders sonrası not: Slayttaki kodda `p` "bir birimi aktif tutma olasılığı" olarak tanımlıdır ve `rand < p` koşulu sağlanan (p'den küçük) değerler 1, yani korunan nöronlar olur. Hoca p'den küçük değerlerin 0 yapıldığını söyledi; $p = 0.5$ için oran değişmez ama tanım tersidir.
- **Transfer öğrenme** (ekrandan, 01:55:00). ImageNet ile eğitilmiş VGG benzeri ağda (Conv-64'ten Conv-512'ye, ardından FC-4096, FC-4096, FC-1000) az veri varsa bütün katmanlar dondurulur ve son katman FC-C olarak yeniden başlatılıp eğitilir. Daha büyük veri setinde üç FC katmanı birlikte eğitilir; slaytta ince ayarda öğrenme oranının özgün değerin 1/10'u ile başlatılması önerilir. Bir öğrencinin "kaç katmanı eğiteceğimize neye göre karar veririz" sorusuna hoca, bunun veri miktarına göre deneyerek seçildiğini söyledi.
- **AlexNet** (ekrandan, 02:00:00). Slayttaki akış: $227\times227\times3$ → conv $11\times11$, $s=4$, $P=0$ → $55\times55\times96$ → max pool $3\times3$, $s=2$ → $27\times27\times96$ → conv $5\times5$, $s=1$, $P=2$ → $27\times27\times256$ → max pool → $13\times13\times256$ → conv $3\times3$ ($P=1$) → $13\times13\times384$ → conv → $13\times13\times384$ → conv → $13\times13\times256$ → max pool → $6\times6\times256$. Padding 2 ile $5\times5$ evrişimde giriş ve çıkış boyutu aynı (27) kalır.
- **Anlamsal bölütleme ve yukarı örnekleme.** Kayan pencerede örtüşen yamalarda aynı pikseller için evrişim tekrar hesaplanır. Tam evrişimli ağ bütün görüntüyü işler; içeride aşağı örnekleme (pooling, adımlı evrişim) ve yukarı örnekleme yapılır (ekrandan, 02:20:00). En yakın komşu yukarı örneklemede her değer $2\times2$'lik bloğa kopyalanır; bed of nails'te değer bloğun sol üst köşesine yazılır, kalanlar 0 olur. Max unpooling'de max pooling sırasında en büyük değerin konumu saklanır ve yukarı örneklemede değer o konuma yazılır; bu yüzden daralan ve genişleyen kısımlar arasında bilgi aktarılır (ekrandan, 02:25:00). Adımlı evrişimin karşılığı transpoz evrişimdir.
- **Tespit.** Sınıflandırma + konumlandırmada 4096 boyutlu öznitelik vektöründen iki tam bağlantılı kol çıkar: 1000 sınıf skoru (softmax kaybı) ve 4 kutu koordinatı (L2 kaybı); toplam çok görevli kayıp minimize edilir (ekrandan, 02:30:00). Çok nesneli görüntüde her nesne ayrı kutuyla bulunmalıdır; kaçırılan ya da fazladan bulunan nesneler cezalandırılır. R-CNN'de yaklaşık 2000 aday bölge önerilir, her biri ConvNet'ten geçirilir, SVM ile sınıflandırılır ve kutu regresyonu yapılır (ekrandan, 02:35:00). Faster R-CNN'de test süresi R-CNN'in 49 biriminden 0.2'ye iner. YOLO bölge önerisi olmadan tek aşamada çalışır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
