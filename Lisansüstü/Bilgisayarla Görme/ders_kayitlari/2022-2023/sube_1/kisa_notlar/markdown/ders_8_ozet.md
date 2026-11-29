# Ders 8 Çalışma Özeti

## Genel Konular

- Ağın eğitimi (training) döngüsü (ekrandan, 00:10:00)
  - Dört adım: etiketli verinin küçük bir alt kümesi (batch) alınır; ağdan ileri geçirilip tahmin üretilir; hata geriye yayılır (backpropagation); ağırlıklar güncellenir. Bu döngü belirli sayıda tekrarlanır.
  - Etiketli veri sınıflandırma için sınıf etiketi, tespit (detection) için sınırlayıcı kutular (bounding box) ve etiketleri olabilir.
  - Amaç bir maliyet (cost/objective) fonksiyonunu optimize etmektir: hata fonksiyonu minimize, amaç fonksiyonu maksimize edilir. Derste hep hata üzerinden gidilir.
  - Hata sinyali tahmin ile hedef değer arasındaki farktır. Gradyanın bir kesri çıkarılarak maliyet fonksiyonunun (yerel) minimumuna doğru ilerlenir.
- Doğrusal skor fonksiyonu $f(x_i; W, b) = Wx_i + b$
  - $32\times32\times3$ CIFAR-10 görüntüsü düzleştirilince $x$ vektörü $3072\times1$ olur. 10 sınıf olduğu için $W$ $10\times3072$, skor vektörü $10\times1$ olur.
  - $W$'nin satır sayısı sınıf sayısıdır, sütun sayısı $x$'in boyutudur. $b$ de sınıf sayısı kadar satırlı bir vektördür.
  - Küçük örnek (ekrandan, 00:15:00): 4 pikselli görüntü $x = [56, 231, 24, 2]^T$, 3 sınıf (cat, dog, ship), $W$ $3\times4$, $b = [1{,}1;\ 3{,}2;\ -1{,}2]^T$. Skorlar: cat $-96{,}8$, dog $437{,}9$, ship $61{,}95$ (slayttaki değer). Görüntü kedi olduğu hâlde en büyük skor dog, en küçük skor cat çıkar; $W$ güncellenmelidir.
- Kayıp (loss) fonksiyonu ve SVM (hinge) kaybı (ekrandan, 00:20:00 ve 00:25:00)
  - Kayıp fonksiyonu, eğitim verisi üzerindeki skorlardan ne kadar "memnuniyetsiz" olduğumuzu ölçer. Sonra bu kaybı minimize eden parametreler aranır (optimizasyon).
  - Örnek $(x_i, y_i)$ için skor vektörü $s = f(x_i, W)$; SVM kaybı: $L_i = \sum_{j \neq y_i} \max(0,\ s_j - s_{y_i} + 1)$.
  - Doğru sınıf dışındaki her sınıfın skoru ile doğru sınıfın skoru arasındaki farka 1 eklenir, 0 ile karşılaştırılıp büyük olan alınır ve toplanır.
  - Tüm eğitim verisinin kaybı örnek kayıplarının ortalamasıdır: $L = \frac{1}{N}\sum_{i=1}^{N} L_i$.
  - Python ile vektörel uygulama: skorlar `W.dot(x)` ile hesaplanır, bütün sınıflar için `max(0, s - s[y] + 1)` alınır, doğru sınıfın gözü sıfırlanır, sonra toplanır.
- Optimizasyon
  - $L(W)$, $W$'ye bağlıdır; $W$'ye göre türev (gradyan) alınır ve stokastik gradyan inişi (SGD) ile kayıp minimize edilir.
  - SGD'ye momentum eklenmesi, Adagrad ve son zamanlarda yaygın Adam (Adaptive Moment Estimation) gibi iyileştirmeler slaytta Python kodlarıyla özetlendi; hoca okunmasını istedi.
- Eğitim hatasının ötesi: eğitim ve doğrulama arasındaki açıklık (ekrandan, 00:35:00)
  - Eğitim kaybı epoch arttıkça düşer, eğitim doğruluğu artar; ama doğrulama doğruluğu çok az artar.
  - Aradaki açıklığın büyümesi aşırı öğrenmeye (overfitting) işaret edebilir. Amaç yeni veri üzerindeki hatayı azaltmak, açıklığı kapatmaktır. Bunun için eğitim verisini artırmak ve düzenlileştirme (regularization) yöntemleri kullanılır.
- Düzenlileştirme terimi
  - Kayıp fonksiyonuna bir terim eklenir: $L(W) = \frac{1}{N}\sum_i \sum_{j\neq y_i}\max(0, s_j - s_{y_i} + 1) + \lambda R(W)$.
  - L2: ağırlıkların karelerinin toplamı; L1: ağırlıkların mutlak değerlerinin toplamı; Elastic net: ikisi birlikte, L2 teriminin başında bir $\beta$ katsayısıyla.
  - Hoca bunu L1 ve L2 uzaklıklarına benzetti: Öklid uzaklığında kare alma, diğerinde mutlak değer toplama vardır.
  <!-- BELİRSİZ: Düzenlileştirme slaytının karesi yok; formüller altyazıdaki anlatımdan ve CS231n'deki standart gösterimden kuruldu. -->
- Dropout (ekrandan, 00:40:00 ve 01:00:00)
  - Her ileri geçişte bazı nöronlar rastgele sıfırlanır. Atılma olasılığı bir hiperparametredir; 0,5 yaygındır.
  - Kodda `p` bir birimi aktif tutma olasılığıdır; maske `np.random.rand(*H1.shape) < p` ile üretilir ve aktivasyonla çarpılır (`H1 *= U1`). Maske ReLU'dan sonra uygulanır.
  - Sezgi: her düğüm görüntünün bir özelliğini öğrenir (kulak, kuyruk, kürk gibi); bazılarını kapatmak ağı tek bir özelliğe bağımlı olmaktan kurtarır.
  - Test sırasında bütün nöronlar aktiftir; aktivasyonlar `p` ile ölçeklenir, böylece her nöronun test çıktısı eğitimdeki beklenen çıktıya eşit olur (ekrandan, 01:05:00). Özet: eğitimde ileri geçişte at, testte ölçekle (ekrandan, 01:10:00).
- Veri artırma (data augmentation)
  - Derin öğrenme çok örnek ister; etiketli veri dönüşümlerle çoğaltılır.
  - Yöntemler: yatay çevirme (ayna), rastgele kırpma ve ölçekleme, renk oynamaları, öteleme, döndürme, ölçekleme, germe, kesme (shearing), lens bozulması, görüntüye gürültü eklenmesi. Dönüşümler dersin ilk haftalarındaki afin dönüşümlerle ilişkilendirildi.
- CNN ile transfer öğrenme (ekrandan, 01:15:00)
  - Az veri varken ImageNet üzerinde önceden eğitilmiş bir model kullanılır.
  - Küçük veri seti (C sınıf): yalnız son katman (FC-1000 yerine FC-C) yeniden başlatılıp eğitilir, diğer katmanlar dondurulur.
  - Daha büyük veri seti: tam bağlı katmanların bulunduğu üst bölüm de yeni veriyle eğitilir, öznitelik çıkaran konvolüsyon katmanları dondurulur.
- AlexNet boyut hesapları tekrarı (ekrandan, 01:20:00)
  - $227\times227\times3 \xrightarrow{\text{conv } 11\times11,\ s=4,\ P=0} 55\times55\times96 \xrightarrow{\text{max pool } 3\times3,\ s=2} 27\times27\times96 \xrightarrow{\text{conv } 5\times5,\ S=1,\ P=2} 27\times27\times256 \xrightarrow{\text{max pool } 3\times3,\ s=2} 13\times13\times256$
  - Sonra üç adet $3\times3$, $S=1$, $P=1$ konvolüsyon ($13\times13\times384$, $13\times13\times384$, $13\times13\times256$) ve $3\times3$, $s=2$ max pool ile $6\times6\times256$.

## Hocanın Özellikle Vurguladığı Kısımlar

- SVM kaybında doğru sınıf toplama girmez ve her terimde $+1$ marjı vardır; maksimum seçme işlemine dikkat edilmelidir.
  - Doğru sınıf en büyük skoru marjla birlikte aldıysa kayıp sıfır çıkar (araba örneği).
- Slayttaki kurbağa örneğinde işlem hatası
  - Hoca öğrencilerden kontrol etmelerini istedi ve iki terimde de $+1$'in unutulduğunu, sonucun 12,9 olması gerektiğini söyledi (slaytta 10,9).
- Kodları incelemek faydalıdır
  - Hoca SVM kaybının ve dropout'un vektörel Python uygulamalarını pratik ve optimum kod örneği olarak beğendiğini, incelenmesi gerektiğini söyledi.
- Dropout yalnız eğitimde uygulanır
  - Testte bütün düğümler kullanılır, yalnız ölçekleme yapılır. Amaç eğitimde ezberlemenin önüne geçmektir.
- Konvolüsyon boyut hesapları "gözü kapalı" yapılabilmeli
  - Giriş ve filtreden çıktı boyutu, istenen çıktı için filtre boyutu, bir katmandaki eğitilebilir parametre sayısı, büyük filtre ($7\times7$, $11\times11$) ile art arda küçük ($3\times3$) filtrelerin farkı, bir filtrenin basit bir görüntüye uygulanması ve softmax çıkışının sayısal hesabı tekrar edilmelidir.

## Kısa Tekrar Notları

- Eğitim döngüsü: batch al, ileri geçir, hatayı geri yay, ağırlıkları güncelle.
- $f(x; W, b) = Wx + b$; $W$: (sınıf sayısı) $\times$ (giriş boyutu). CIFAR-10: $W$ $10\times3072$.
- SVM kaybı: $L_i = \sum_{j\neq y_i}\max(0, s_j - s_{y_i} + 1)$; toplam kayıp ortalamadır.
- Örnek kayıplar: kedi 2,9; araba 0; kurbağa 12,9 (slaytta hatalı 10,9). Doğru ortalama $\approx 5{,}27$ (slaytta 4,6).
- Optimizasyon: gradyan, SGD, momentum, Adagrad, Adam.
- Eğitim-doğrulama açıklığı aşırı öğrenme belirtisi olabilir.
- Düzenlileştirme: L2 (kare), L1 (mutlak değer), Elastic net (ikisi birlikte).
- Dropout: eğitimde rastgele nöron sıfırla ($p=0{,}5$ yaygın), testte bütün nöronlar aktif, aktivasyonları $p$ ile ölçekle.
- Veri artırma: çevirme, kırpma, ölçekleme, renk, afin dönüşümler, lens bozulması, gürültü.
- Transfer öğrenme: küçük veri, yalnız son katmanı eğit; daha büyük veri, tam bağlı katmanları da eğit; konvolüsyon katmanlarını dondur.

## Detaylı Açıklamalar

- Bir sinir ağının eğitimi, etiketli bir veri alt kümesiyle (batch) başlar. Başlangıçta rastgele verilen ağırlık matrisi $W$ ile giriş vektörü çarpılarak bir tahmin üretilir, tahmin gerçek etiketle karşılaştırılıp hata hesaplanır, hata geriye yayılarak $W$'ye göre türev alınır ve ağırlıklar hatayı azaltacak yönde güncellenir. Bu işlem belirli sayıda tekrarlandığında model az hata yapan bir hâle gelir. Slaytta yüzey üzerinde SGD, Momentum, NAG, Adagrad, Adadelta ve RMSprop yöntemlerinin izlediği yollar da gösterildi (ekrandan, 00:10:00).
- Doğrusal sınıflandırıcıda giriş görüntüsü tek bir sütuna "gerilir" (stretch pixels into single column). Slayttaki küçük örnekte (ekrandan, 00:15:00) $W$ satırları $[0{,}2;\ -0{,}5;\ 0{,}1;\ 2{,}0]$, $[1{,}5;\ 1{,}3;\ 2{,}1;\ 0{,}0]$, $[0;\ 0{,}25;\ 0{,}2;\ -0{,}3]$ ve $x = [56, 231, 24, 2]^T$'dir. Cat skoru $0{,}2\cdot56 - 0{,}5\cdot231 + 0{,}1\cdot24 + 2{,}0\cdot2 + 1{,}1 = -96{,}8$, dog skoru $1{,}5\cdot56 + 1{,}3\cdot231 + 2{,}1\cdot24 + 0 + 3{,}2 = 437{,}9$ çıkar (python ile doğrulandı). Doğru sınıf kedi olduğu hâlde en büyük skor dog sınıfındadır; bu, $W$'nin henüz iyi olmadığını gösterir.
  - Ders sonrası not: Slayttaki ship skoru 61,95 yazıyor; $0\cdot56 + 0{,}25\cdot231 + 0{,}2\cdot24 - 0{,}3\cdot2 - 1{,}2 = 60{,}75$ (python ile kontrol edildi). Bu fark derste konuşulmadı; büyük olasılıkla kaynak slayttaki bir yazım hatasıdır.
- 10 sınıflı CIFAR-10 skor tablosunda (ekrandan, 00:20:00) kedi görüntüsü için doğru sınıf skoru 2,9 iken en büyük skor dog'dadır (8,02); araba görüntüsünde en büyük skor automobile'dadır (6,04), yani doğru sonuç bulunmuştur; kurbağa görüntüsünde doğru sınıf skoru $-4{,}34$ iken en büyük skor truck'tadır (6,14). Üç örnekten yalnız biri doğru sınıflandırılmıştır. Bu durum bir kayıp fonksiyonuyla sayısallaştırılır.
- SVM kaybı, doğru sınıf skorunun diğer her sınıfın skorundan en az 1 marjla büyük olmasını ister. Üç örnekli, üç sınıflı tabloda (ekrandan, 00:25:00) kedi için: $\max(0, 5{,}1 - 3{,}2 + 1) + \max(0, -1{,}7 - 3{,}2 + 1) = \max(0, 2{,}9) + \max(0, -3{,}9) = 2{,}9 + 0 = 2{,}9$. Araba için doğru sınıf skoru 4,9 diğerlerinden marjla büyük olduğundan kayıp 0'dır. Kurbağa için slayt $5{,}3 + 5{,}6 = 10{,}9$ veriyor (ekrandan, 00:30:00).
  - Ders sonrası not: Hoca derste slayttaki bu hesabı fark etti ve $+1$'lerin unutulduğunu, sonucun 12,9 olması gerektiğini söyledi. Doğru hesap: $\max(0, 2{,}2 + 3{,}1 + 1) + \max(0, 2{,}5 + 3{,}1 + 1) = 6{,}3 + 6{,}6 = 12{,}9$ (python ile doğrulandı). Buna göre ortalama kayıp $(2{,}9 + 0 + 12{,}9)/3 \approx 5{,}27$ olur; slayttaki 4,6 hatalı 10,9 değerinden gelir.
- Ortalama kayıp $L(W)$ elde edildikten sonra $W$'ye göre türevi alınır ve stokastik gradyan inişiyle en uygun $W$ aranır. Eğitim kaybı grafiğinde kayıp epoch ile düşerken, doğruluk grafiğinde eğitim doğruluğu yaklaşık 0,75'e çıkıp doğrulama doğruluğu 0,5 ile 0,55 arasında kalır (ekrandan, 00:35:00). Daha iyi optimizasyon algoritmaları eğitim kaybını azaltır, ama asıl önemli olan yeni veri üzerindeki hatadır; bu açıklığı kapatmak için düzenlileştirme, dropout ve veri artırma kullanılır.
- Dropout kodunda (ekrandan, 01:00:00) üç katmanlı ağın ileri geçişi şöyledir: `H1 = np.maximum(0, np.dot(W1, X) + b1)`, ardından `U1 = np.random.rand(*H1.shape) < p` ile maske üretilip `H1 *= U1` yapılır; ikinci katmanda aynısı `U2` ile tekrarlanır ve çıktı `out = np.dot(W3, H2) + b3` olur. Test fonksiyonunda (`predict`) maskeler yoktur, `H1` ve `H2` yalnız `* p` ile ölçeklenir (ekrandan, 01:05:00). Hoca maskenin ReLU'dan sonra uygulanmasını ilginç bulduğunu söyledi.
- Transfer öğrenme slaytındaki model (ekrandan, 01:15:00): Image, iki Conv-64, MaxPool, iki Conv-128, MaxPool, iki Conv-256, MaxPool, iki Conv-512, MaxPool, iki Conv-512, MaxPool, FC-4096, FC-4096, FC-1000. ImageNet 1000 sınıf içerdiği için son katman 1000 çıkışlıdır; C sınıflı küçük bir veri setinde son katman FC-C olarak yeniden başlatılıp eğitilir, geri kalanı dondurulur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
