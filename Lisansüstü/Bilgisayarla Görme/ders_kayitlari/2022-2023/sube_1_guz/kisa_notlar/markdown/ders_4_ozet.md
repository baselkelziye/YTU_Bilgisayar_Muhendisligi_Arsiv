# Ders 4 Çalışma Özeti

## Genel Konular

- Dersin çerçevesi
  - Ders, sinir ağlarının eğitimiyle ilgili ayrıntıları ele alır. Slaytlarda eğitim üç başlığa ayrılır: (1) tek seferlik kurulum (aktivasyon fonksiyonları, veri ön işleme, ağırlık başlatma, düzenlileştirme), (2) eğitim dinamikleri (öğrenme oranı planları, büyük yığınla eğitim, hiperparametre optimizasyonu), (3) eğitim sonrası (model toplulukları, transfer öğrenme). Bu derste yalnız birinci başlık işlenir (ekrandan, 00:10:00).
- Yapay nöron ve aktivasyon fonksiyonu
  - Bir nörona diğer nöronlardan ya da doğrudan girişten gelen değerler ağırlıklarla çarpılır, toplanır, bias eklenir ve toplam doğrusal olmayan bir fonksiyondan geçirilir. Bu fonksiyona aktivasyon fonksiyonu denir.
  - Literatürdeki başlıca aktivasyonlar: sigmoid, tanh, ReLU, Leaky ReLU, ELU, SELU, GELU.
- Sigmoid: $\sigma(x)=1/(1+e^{-x})$ (ekrandan, 00:15:00)
  - Değerleri $(0,1)$ aralığına sıkıştırır. Biyolojik nöronun ateşleme oranına (firing rate) benzediği için popüler olmuştur.
  - Sorun 1: doygun bölgelerde ($x=\pm10$ gibi) türev sıfıra yakındır. Geri yayılımda aşağı giden gradyan "yukarıdan gelen gradyan × yerel gradyan" olduğu için sıfıra yakın olur; gradyan ölür, alt katmanlar eğitilemez.
  - Sorun 2: çıktı sıfır merkezli değildir. Bir nöronun girişleri hep pozitifse, o katmandaki tüm $w_{i,j}$ gradyanları yukarıdan gelen gradyan $\partial L/\partial h_i^{(\ell)}$ ile aynı işaretlidir. Güncellemeler yalnız bazı yönlere gidebilir ve optimuma "zigzag" çizerek ilerlenir (ekrandan, 00:20:00). Mini-batch kullanımı ve batch normalization bu etkiyi azaltır.
  - Sorun 3: üstel fonksiyonun hesabı biraz pahalıdır; ama GPU'da asıl darboğaz bellek erişimi olduğu için pratikte önemsizdir.
- Tanh (ekrandan, 00:25:00)
  - Değerleri $[-1,1]$ aralığına sıkıştırır, sıfır merkezlidir; ama doygunlukta yine gradyanı öldürür.
- ReLU: $f(x)=\max(0,x)$ (ekrandan, 00:30:00)
  - Pozitif bölgede doymaz, hesabı çok ucuzdur (negatifleri sıfırlamak yeter), pratikte sigmoid/tanh'tan çok daha hızlı yakınsar.
  - Türevi $x>0$ için 1, $x<0$ için 0'dır. Negatif bölgede gradyan sıfır olduğu için bazı nöronlar hiç güncellenmeyebilir ("ölü ReLU"). Önlem olarak ReLU nöronları küçük pozitif bias ile başlatılabilir.
  - $x=0$'da türev tanımsızdır; pratikte bir değer (ör. 0) atanır.
- Leaky ReLU ve PReLU (ekrandan, 00:35:00)
  - Leaky ReLU: $f(x)=\max(\alpha x,x)$, $\alpha$ hiperparametredir, sıklıkla $\alpha=0.1$. Doymaz, hesabı ucuzdur, hızlı yakınsar ve "ölmez".
  - Parametrik ReLU (PReLU): aynı formül, ama $\alpha$ geri yayılımla öğrenilir.
- ELU, SELU, GELU
  - ELU: ReLU'ya benzer, negatif bölgede üstel bir eğriyle doyar; çıktılar ortalamada sıfıra daha yakındır, negatif doygunluk bölgesi gürültüye karşı dayanıklılık sağlar, her yerde türevlenebilir; üstel hesap biraz pahalıdır.
  - SELU: ELU'nun ölçeklenmiş hali; $\lambda$ ve $\alpha$ parametreleri için özel değerler seçilince derin ağlar batch normalization olmadan eğitilebilir ("Self-Normalizing" ağlar).
  - GELU: girişi rastgele 0 ya da 1 ile çarpma fikrine dayanır; büyük değerlerin 1 ile, küçük değerlerin 0 ile çarpılma olasılığı daha yüksektir (veriye bağlı dropout). Rastgeleliğin beklenen değeri alınır: $X\sim N(0,1)$ için $\mathrm{gelu}(x)=xP(X\le x)=\frac{x}{2}\left(1+\mathrm{erf}(x/\sqrt{2})\right)\approx x\,\sigma(1.702x)$ (ekrandan, 00:40:00). Transformer'larda (BERT, GPT, ViT) yaygındır.
- Aktivasyonların karşılaştırılması (ekrandan, 00:45:00)
  - CIFAR-10'da ResNet, Wide ResNet ve DenseNet üzerinde sekiz aktivasyon karşılaştırılmış; açık bir kazanan yoktur (doğruluklar yaklaşık %93-95.6 arasında).
- Veri ön işleme
  - Veri $N\times D$ matrisidir: her satır bir gözlem, her sütun bir boyut. Her sütunun ortalaması çıkarılır (sıfır merkezli veri), istersen standart sapmaya bölünür (normalize veri).
  - Sıfır ortalamalı veri istenir, çünkü girişler hep pozitifse ağırlık gradyanları hep aynı işaretli olur (ekrandan, 00:50:00).
  - PCA ile veri ilişkisizleştirilebilir (decorrelation), beyazlatma (whitening) ile kovaryans matrisi birim matrise çevrilir. Derin öğrenmede görüntüler için yaygın değildir.
  - Normalizasyon yapılmamışsa sınıflayıcı ağırlıklarındaki küçük değişiklikler kaybı çok değiştirir; normalize veride kayıp ağırlıklara daha az duyarlı, optimizasyon daha kolaydır.
  - Görüntüler için (ekrandan, 00:55:00): ortalama görüntüyü çıkarma (AlexNet; ortalama görüntü $[32,32,3]$ dizisi), kanal başına ortalamayı çıkarma (VGGNet; 3 sayı), kanal başına ortalamayı çıkarıp standart sapmaya bölme (ResNet). Aynı ön işleme test zamanında da uygulanmalıdır.
- Ağırlık başlatma
  - Tüm ağırlık ve bias'lar sıfır olursa tüm çıktılar ve gradyanlar aynı olur; simetri kırılmaz.
  - Küçük rastgele sayılar: `W = 0.01 * np.random.randn(Din, Dout)`. Küçük ağlarda çalışır, derin ağlarda sorun çıkarır.
  - Aktivasyon istatistikleri deneyi (ekrandan, 01:15:00 ve 01:20:00): gizli boyutu 4096 olan 6 katmanlı tanh ağında std=0.01 ile katman çıktılarının standart sapması 0.49, 0.29, 0.18, 0.11, 0.07, 0.05 diye azalır. Derin katmanlarda tüm aktivasyonlar sıfıra gider, gradyanlar da sıfır olur, öğrenme olmaz. std=0.05 ile aktivasyonlar doygunluğa kayar, yine öğrenme olmaz.
  - Xavier başlatma: $\mathrm{std}=1/\sqrt{D_{in}}$; tüm katmanlarda aktivasyonlar iyi ölçeklenir (std 0.63'ten 0.30'a) (ekrandan, 01:25:00). Konvolüsyonda $D_{in}=K^2\cdot C_{in}$ (ör. $5\times5$ çekirdek, RGB: $3\cdot5\cdot5=75$). Amaç giriş ve çıkış varyanslarının eşit olmasıdır.
  - Kaiming/MSRA başlatma: ReLU sıfır merkezli olmadığı için düzeltme: $\mathrm{std}=\sqrt{2/D_{in}}$ (ekrandan, 01:30:00).
  - Artık (residual) ağlarda çıkışa giriş de eklendiği için her blokta varyans büyür. Çözüm: bloktaki ilk konvolüsyonu MSRA ile, ikinciyi sıfırla başlatmak; böylece blok girişi ve çıkışı aynı varyansta kalır.
- Aşırı öğrenme ve düzenlileştirme
  - Veri eğitim, doğrulama (validation) ve test kümelerine ayrılır. Doğrulama kümesi hiperparametre seçiminde ve aşırı öğrenmeyi izlemede kullanılır: eğitim doğruluğu artarken doğrulama doğruluğu geride kalıyor ve aradaki fark açılıyorsa model ezberliyordur (ekrandan, 01:35:00).
  - Kayba düzenlileştirme terimi eklenir: $L=\text{veri kaybı}+\lambda R(W)$. L2: $\sum W^2$ (weight decay), L1: $\sum|W|$, Elastic net: L1 ile L2'nin ağırlıklı toplamı.
- Dropout (ekrandan, 01:45:00 ve 01:55:00)
  - Her ileri geçişte bazı nöronların çıkışı rastgele sıfırlanır; $p=0.5$ yaygındır. Kodda maske `U1 = np.random.rand(*H1.shape) < p` ile oluşturulup `H1 *= U1` ile uygulanır (döngü yerine maskeyle vektörel programlama).
  - Yorumlar: ağı yedekli (redundant) temsil öğrenmeye zorlar, özelliklerin birlikte uyumunu (co-adaptation) engeller; ağırlıkları paylaşan çok büyük bir model topluluğu (ensemble) eğitmek gibidir.
  - Test zamanında tüm nöronlar aktiftir; her nöronun test çıktısı eğitimdeki beklenen çıktıya eşit olmalıdır. İki girişli nöronda dört dropout durumunun ortalaması $\frac{1}{2}(w_1x+w_2y)$ çıkar; bu yüzden test zamanında aktivasyonlar $p$ ile çarpılır.
  - Inverted dropout: ölçekleme eğitim zamanında yapılır (maske $p$'ye bölünür), test kodu değişmez; daha yaygındır.
  - AlexNet ve VGG'de parametrelerin çoğu tam bağlantılı katmanlardadır ve dropout orada uygulanır. GoogLeNet ve ResNet global ortalama havuzlama kullanır, dropout kullanmaz (ekrandan, 02:00:00).
  - Genel düzenlileştirme kalıbı: eğitimde rastgelelik ekle, testte bu rastgeleliğin ortalamasını al. Batch normalization da bu kalıba uyar.
- Veri artırma (data augmentation)
  - Etiket korunarak görüntüye dönüşümler uygulanır: yatay çevirme, rastgele kırpma ve ölçekleme, renk bozma (parlaklık, kontrast).
  - ResNet eğitimi: kısa kenar $L\in[256,480]$ olacak şekilde yeniden boyutlandırma, rastgele $224\times224$ parça; testte 5 ölçek, her ölçekte 10 kırpma (4 köşe + merkez, artı yatay çevrilmişleri) ve sonuçların ortalaması.
  - RandAugment: dönüşüm listesinden $N$ tanesi rastgele seçilir ve $M$ büyüklüğüyle sırayla uygulanır (ekrandan, 02:20:00).
  - Veri artırma, modele istenen değişmezlikleri (invariance) öğretir: "girişteki hangi değişiklikler çıktıyı değiştirmemeli?" sorusunun cevabı artırma olarak eklenir.
- Diğer düzenlileştirme yöntemleri
  - DropConnect: nöronlar yerine rastgele ağırlıklar sıfırlanır (ağırlık matrisiyle aynı boyutta 0/1 maske).
  - Fractional Max Pooling: havuzlama bölgelerinin boyutu rastgele ve tam sayı olmayan bir küçültme oranıyla seçilir.
  - Stochastic Depth: eğitimde ResNet'in bazı artık blokları atlanır, testte tüm ağ kullanılır; yeni mimarilerde yaygınlaşmıştır.
  - Cutout: görüntünün rastgele bölgeleri sıfırlanır.
  - Mixup: iki görüntü rastgele oranla harmanlanır, hedef etiket de aynı oranla verilir (ör. %40 kedi, %60 köpek); oran Beta dağılımından gelir.
  - CutMix: bir görüntünün rastgele bir parçası diğerinin parçasıyla değiştirilir, etiket piksel oranına göre verilir (ör. kedi 0.6, köpek 0.4) (ekrandan, 02:35:00).
  - Label smoothing: $K$ sınıf ve $\epsilon\in(0,1)$ için doğru sınıfa $1-\frac{K-1}{K}\epsilon$, diğer sınıflara $\epsilon/K$ hedef olasılık verilir; kayıp tahmin ile hedef dağılım arasındaki çapraz entropidir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Pratik tavsiye: aktivasyon olarak ReLU kullanın; sigmoid ve tanh artık pek kullanılmaz. Çok küçük bir iyileştirme bile önemliyse diğer türevler denenebilir; yeni mimariler GELU kullanır ama kazanç küçüktür.
- Derin ağlarda kötü başlatma ile tüm aktivasyonların sıfıra gitmesi ve öğrenmenin durması önemli bir noktadır ("bunu not alın"). Yeni bir mimari tasarlarken başlatma, giriş ve çıkış varyansını sabit tutacak şekilde seçilmelidir.
- Ağırlık başlatma hâlâ aktif bir araştırma alanıdır; lisansüstü öğrenciler için tez konusu ya da konunun bir parçası olabilir.
- Döngü yerine maskeyle vektörel işlem (dropout maskesi örneği) iyi bir Python programlama tarzıdır.
- Ön işlemede eğitimde ne yapıldıysa (ör. ortalama görüntüyü çıkarma) test zamanında da aynısı yapılmalıdır.
- Düzenlileştirme özeti (derste, 02:38:14 civarı): büyük tam bağlantılı katman varsa dropout kullanın; veri artırma her zaman iyi fikirdir; CNN'lerde batch normalization kullanın (ViT'lerde değil); performansı biraz daha artırmak için cutout, mixup, CutMix, stochastic depth, label smoothing denenebilir. Batch normalization ve L2 weight decay standarttır.

## Kısa Tekrar Notları

- Sigmoid: doygunlukta gradyan ölür, sıfır merkezli değil, $e^x$ pahalı. Tanh: sıfır merkezli ama doygunlukta gradyan ölür.
- ReLU: $\max(0,x)$, hızlı, doymaz ($x>0$), sıfır merkezli değil, negatifte gradyan 0.
- Leaky ReLU: $\max(0.1x,x)$; PReLU: $\alpha$ öğrenilir. GELU $\approx x\sigma(1.702x)$.
- Girişler hep pozitifse ağırlık gradyanları hep aynı işaretli olur: zigzag güncelleme. Çözüm: sıfır ortalamalı veri.
- Görüntü ön işleme: ortalama görüntü (AlexNet), kanal ortalaması (VGG), kanal ortalaması + std (ResNet).
- Sıfır başlatma simetriyi kırmaz. std=0.01 derin ağda aktivasyonları sıfıra götürür.
- Xavier: $\mathrm{std}=1/\sqrt{D_{in}}$; Kaiming (ReLU): $\mathrm{std}=\sqrt{2/D_{in}}$; konvolüsyonda $D_{in}=K^2C_{in}$.
- Residual blok: ilk konvolüsyon MSRA, son konvolüsyon sıfır.
- Düzenlileştirme: L2 (weight decay), L1, elastic net, dropout, batch norm, veri artırma, DropConnect, fractional max pooling, stochastic depth, cutout, mixup, CutMix, label smoothing.
- Dropout testte: aktivasyonlar $p$ ile çarpılır; inverted dropout'ta eğitimde $p$'ye bölünür.

## Detaylı Açıklamalar

- **Sigmoid neden gradyanı öldürür?** Geri yayılımda bir sigmoid kapısından aşağı giden gradyan $\frac{\partial L}{\partial x}=\frac{\partial \sigma}{\partial x}\frac{\partial L}{\partial \sigma}$ ile hesaplanır (ekrandan, 00:15:00). $x=-10$ ya da $x=10$ iken eğri neredeyse düzdür, yerel türev sıfıra yakındır; çarpım da sıfıra yakın olur ve bu nöronun altındaki tüm katmanlara giden gradyanlar küçülür. Gradyanın büyüklüğü optimizasyonda ne kadar adım atılacağını belirlediği için ağırlıklar neredeyse değişmez. $x=0$ civarında eğri yaklaşık doğrusaldır ve gradyan akar.
- **Sıfır merkezli olmamanın etkisi.** $h_i^{(\ell)}=\sum_j w_{i,j}^{(\ell)}\sigma(h_j^{(\ell-1)})+b_i^{(\ell)}$ ifadesinde $\sigma(\cdot)$ hep pozitifse, $\partial L/\partial w_{i,j}=\sigma(h_j^{(\ell-1)})\cdot\partial L/\partial h_i^{(\ell)}$ olur ve tüm $w_{i,j}$ gradyanlarının işareti yukarıdan gelen tek bir gradyanın işaretine bağlanır (ekrandan, 00:20:00). İki boyutta düşünülürse güncellemeler yalnız "hepsi pozitif" ya da "hepsi negatif" çeyreğe gidebilir; optimum başka bir yöndeyse iki ileri bir geri gibi zigzag çizilir. Tek örnekle eğitimde bu belirgindir; mini-batch'te gradyanlar ortalandığı için etki azalır.
- **Leaky ReLU grafiği.** Grafikte $x=-10$ için $y=-1$ görünür; yani negatif bölgede eğim $\alpha=0.1$ pozitif bir sayıdır ve negatif girişler küçültülerek yine negatif değerlere eşlenir (ekrandan, 00:35:00).
- **Aktivasyon istatistikleri deneyi.** Slayttaki kod (ekrandan, 01:15:00):

  ```python
  dims = [4096] * 7      # 6 katmanlı, gizli boyutu 4096 olan ağ
  hs = []
  x = np.random.randn(16, dims[0])
  for Din, Dout in zip(dims[:-1], dims[1:]):
      W = 0.01 * np.random.randn(Din, Dout)
      x = np.tanh(x.dot(W))
      hs.append(x)
  ```

  `zip(dims[:-1], dims[1:])` ardışık katman boyutlarını $(D_{in},D_{out})$ çiftleri olarak verir. Girişte her satır bir gözlem olduğu için $Wx$ yerine `x.dot(W)` yazılır. std=0.01 ile katman çıktılarının standart sapması katman katman 0.49'dan 0.05'e düşer (ekrandan, 01:20:00); `W` satırı `np.random.randn(Din, Dout) / np.sqrt(Din)` olunca (Xavier) 0.63'ten 0.30'a iner ve dağılımlar sağlıklı kalır (ekrandan, 01:25:00). ReLU ile (`np.maximum(0, x.dot(W))`) Kaiming düzeltmesinde tüm katmanlarda std yaklaşık 0.81-0.83'tür (ekrandan, 01:30:00).
- **Xavier'in kaynağı.** $y=\sum_{i=1}^{D_{in}} x_i w_i$ için $x_i$ ve $w_i$ bağımsız ve sıfır ortalamalıysa $\mathrm{Var}(y)=D_{in}\,\mathrm{Var}(x)\,\mathrm{Var}(w)$ olur. $\mathrm{Var}(y)=\mathrm{Var}(x)$ istenirse $\mathrm{Var}(w)=1/D_{in}$, yani $\mathrm{std}=1/\sqrt{D_{in}}$ bulunur.
  - Ders sonrası not: Hoca türetmede $D_{in}$'in karesinin çıkması gerektiğini düşündü; doğrusu, $D_{in}$ burada sabit bir çarpan değil, toplanan terim sayısıdır. Varyanslar toplanır ve sonuç $D_{in}\mathrm{Var}(x)\mathrm{Var}(w)$ olur; slayttaki $1/\sqrt{D_{in}}$ doğrudur.
- **Dropout beklenen değeri.** $p=0.5$ ve iki girişli bir nöron ($w_1x+w_2y$) için dört durumun her biri 1/4 olasılıklıdır: ikisi de açık, yalnız biri açık (iki durum), ikisi de kapalı. Ortalama $\frac14(w_1x+w_2y)+\frac14 w_1x+\frac14 w_2y+0=\frac12(w_1x+w_2y)$ çıkar. Test zamanında bütün nöronlar açık olduğu için çıktı $p$ ile çarpılır (ekrandan, 01:55:00); inverted dropout'ta aynı ölçekleme eğitimde maskeyi $p$'ye bölerek yapılır.
  - Ders sonrası not: Slayttaki kodda $p$ "bir birimi aktif tutma olasılığı" olarak tanımlıdır (ekrandan, 01:45:00); hoca yer yer "dışta kalma olasılığı" dedi. $p=0.5$ iken iki tanım aynı sonucu verir.
- **Label smoothing sayısal örneği.** $K=10$, $\epsilon=0.1$ için doğru sınıfın hedefi $1-\frac{9}{10}\cdot0.1=0.91$, diğer dokuz sınıfınki $0.1/10=0.01$'dir; toplam 1'dir (ara adım eklendi, python ile doğrulandı).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
