# Ders 7 Çalışma Özeti

## Genel Konular

- Önceki dersin tekrarı: öz-denetimli (self-supervised) temsil öğrenme
  - Etiketsiz veriden kendi ürettiğimiz bahane görevlerle (rotation, inpainting, parçaları yeniden sıralama, renklendirme, maskelenmiş bölgeyi yeniden oluşturma) bir kodlayıcı (encoder) eğitilir; öğrenilen temsil daha sonra sınıflandırıcı/regresör gibi başka görevlerde kullanılır.
  - Karşıtlık temelli (contrastive) öğrenme: aynı görüntünün iki farklı rastgele artırılmış görünümü pozitif çifttir, diğer görüntüler negatiftir. SimCLR çok büyük batch ister, çünkü negatif sayısı batch boyutuna bağlıdır.
  - MoCo: negatifleri bir kuyrukta (queue) tutar; gradyan yalnız sorgu (query) kodlayıcısından akar, anahtar (key) kodlayıcısı momentumla yavaşça güncellenir: $\theta_k \leftarrow m\theta_k + (1-m)\theta_q$ (ekrandan, 00:05:00).
  - CPC zaman bilgisinden yararlanır; DINO negatif örnek kullanmadan öğretmen-öğrenci yapısıyla öğrenir; DINOv2 bunun ölçeklenmiş hâlidir.
- Denetimli, denetimsiz ve üretken öğrenme
  - Denetimli öğrenme $(x, y)$ çiftlerinden $x \to y$ fonksiyonunu öğrenir: sınıflandırma, görüntü altyazılama, nesne tespiti, anlamsal bölütleme.
  - Denetimsiz öğrenme yalnız $x$ ile çalışır: kümeleme (K-means), boyut indirgeme (PCA), yoğunluk kestirimi (density estimation).
- Ayırt edici, üretken ve koşullu üretken modeller (ekrandan, 00:20:00)
  - Ayırt edici model $p(y \mid x)$, üretken model $p(x)$, koşullu üretken model $p(x \mid y)$ öğrenir.
  - Olasılık yoğunluğu normalizedir ($\int p(x)\,dx = 1$); bu yüzden olasılık kütlesi için rekabet vardır. Ayırt edici modelde rekabet bir görüntünün etiketleri arasında, üretken modelde tüm olası görüntüler arasındadır.
  - Bayes kuralı üç modeli bağlar: $p(x \mid y) = \dfrac{p(y \mid x)\,p(x)}{p(y)}$.
- Üretken modellerin taksonomisi (ekrandan, 00:30:00)
  - Açık yoğunluk (explicit density): $p(x)$ hesaplanabilir. Alt dallar: izlenebilir yoğunluk (tractable; otoregresif modeller) ve yaklaşık yoğunluk (approximate; VAE).
  - Örtük yoğunluk (implicit density): $p(x)$ hesaplanamaz ama örnek çekilebilir. Doğrudan örnekleme (GAN) ve dolaylı/yinelemeli örnekleme (difüzyon).
- Otoregresif modeller
  - En büyük olabilirlik kestirimi: $W^* = \arg\max_W \prod_i p(x^{(i)})$, log ile toplama çevrilir (ekrandan, 00:35:00).
  - Zincir kuralı: $p(x) = \prod_{t=1}^{T} p(x_t \mid x_1, \dots, x_{t-1})$ (ekrandan, 00:40:00). RNN gizli durumla, Transformer maskeli öz-dikkatle uygulanır.
  - Görüntüde alt pikseller sırayla, her adımda 0-255 arası 256 sınıftan biri seçilerek üretilir; milyonlarca adım gerektiği için pahalıdır, çözüm görüntüyü parçalara (patch) bölmektir.
- Varyasyonel otokodlayıcılar (VAE)
  - Veri gözlenemeyen bir gizli değişken $z$'den üretilir; önsel (prior) $p(z)$ genelde birim Gauss'tur.
  - $p_\theta(x) = \int p_\theta(x \mid z)\,p(z)\,dz$ hesaplanamaz; Bayes ile yazılan biçimdeki $p_\theta(z \mid x)$ da hesaplanamaz. Bu yüzden ikinci bir ağ $q_\phi(z \mid x)$ (kodlayıcı) eklenir.
  - Kod çözücü $p_\theta(x \mid z) = N(\mu_{x|z}, \sigma^2)$, kodlayıcı $q_\phi(z \mid x) = N(\mu_{z|x}, \Sigma_{z|x})$ verir; kovaryans köşegen varsayılır (ekrandan, 00:55:00).
  - ELBO: $\log p_\theta(x) \ge E_{z\sim q_\phi(z|x)}[\log p_\theta(x \mid z)] - D_{KL}(q_\phi(z \mid x), p(z))$ (ekrandan, 01:10:00).
  - Yeniden parametrelendirme hilesiyle örnekleme yapılıp geri yayılım sürdürülür. Gizli uzayda boyutları değiştirerek üretilen görüntü kontrol edilebilir (disentangling, ekrandan, 01:15:00).
- Üretici çekişmeli ağlar (GAN)
  - $z \sim p(z)$ üretici $G$'den geçer; ayırt edici $D$ gerçek/sahte ayrımı yapar (ekrandan, 01:40:00).
  - Minimax amaç: $\min_G \max_D \big(E_{x\sim p_{data}}[\log D(x)] + E_{z\sim p(z)}[\log(1 - D(G(z)))]\big)$; en iyi ayırt edici $D_G^*(x) = \dfrac{p_{data}(x)}{p_{data}(x) + p_G(x)}$, dış amaç $p_G = p_{data}$ iken en küçük olur (ekrandan, 01:45:00).
  - Eğitimin başında $G$'nin gradyanı kaybolur; $G$'nin amacı değiştirilerek güçlü gradyan sağlanır. DCGAN, StyleGAN (haritalama ağı, katmanlara gürültü enjeksiyonu, pürüzsüz gizli uzay).
- Difüzyon modelleri
  - Veri giderek artan gürültüyle bozulur; ağ her adımda gürültünün küçük bir kısmını temizlemeyi öğrenir; örnekleme yinelemelidir.
  - Rectified flow: $x_t = (1-t)x + tz$, $v = z - x$, ağ $f_\theta(x_t, t)$ ile $v$'yi tahmin eder, kayıp ortalama kare hatasıdır (ekrandan, 01:55:00). Örnekleme: $T$ adım (çoğunlukla 50), $x \leftarrow x - v_t/T$ (ekrandan, 02:00:00).
  - Koşullu rectified flow ve sınıflandırıcısız rehberlik (CFG): eğitimde koşul %50 olasılıkla silinir; örneklemede $v^{cfg} = (1+w)v^{y} - w\,v^{\varnothing}$.
  - Gürültü takvimleri (logit-normal, kaydırılmış), gizli difüzyon modelleri (LDM), Diffusion Transformer (DiT), metinden görüntü ve metinden video, difüzyon damıtma (distillation), genelleştirilmiş difüzyon ve üç matematiksel bakış (gizli değişken, skor fonksiyonu, stokastik diferansiyel denklem).

## Hocanın Özellikle Vurguladığı Kısımlar

- $p(x \mid y)$'nin okunuşu ve anlamı
  - "Y koşulu altında X'in olasılığı" ya da "Y'ye göre X" diye okunmalıdır: etiket bilindiğinde (örneğin "köpek") resim uzayındaki her resmin olasılığını verir. 24×24, 256 gri seviyeli resimlerde bile uzay $256^{576}$ resim içerir.
- En büyük olabilirlik ve log hilesi
  - $x^{(i)}$'ler bağımsız varsayıldığından birleşik olasılık çarpımdır; log alınca çarpım toplama döner, türev almak kolaylaşır ve en iyi $W$ değişmez.
  - Pratikte çok sayıda olasılığın çarpımı hızla sıfıra yaklaşır (sayısal taşma); log toplama çevirerek bunu da önler.
- VAE matematiksel olarak en ağır konudur
  - Ders slaytlarında VAE yarım saatte anlatılıyor; ayrıntılı bir anlatım için ayrı bir üretken modeller dersinde çok daha fazla zaman ayrıldığını belirtti.
- Gizli uzay $z$'nin değeri
  - $z$ görüntüyü etkileyen ama doğrudan görülemeyen etkenleri (yaş, kilo, ifade gibi, adı bile olmayan binlerce etken) kodlar. $z$ üzerinde yön bularak yüz yaşlandırma/gençleştirme ya da "gülen - nötr + başka bir nötr yüz" gibi aritmetik işlemler yapılabilir.
- Difüzyon modelleri GAN'ları yakaladı
  - GAN'lar uzun süre üretken modelin ilk akla gelen örneğiydi; mod çökmesi ve zor eğitim gibi sorunları var, şu sıralar difüzyon modelleri öne çıkıyor.

## Kısa Tekrar Notları

- Ayırt edici: $p(y|x)$; üretken: $p(x)$; koşullu üretken: $p(x|y)$.
- Üretken model anlamsız girdiye düşük olasılık vererek onu reddedebilir; ayırt edici model her girdiye bir etiket dağılımı vermek zorundadır.
- Açık yoğunluk: otoregresif (tam), VAE (yaklaşık, alt sınır). Örtük yoğunluk: GAN (doğrudan), difüzyon (yinelemeli).
- Otoregresif: zincir kuralı + en büyük olabilirlik; yavaş üretim.
- VAE: kodlayıcı $q_\phi(z|x)$ + kod çözücü $p_\theta(x|z)$; ELBO = yeniden yapılandırma terimi - KL(önsel) terimi; iki terim gizli uzaydan farklı şeyler ister.
- Sabit varyanslı Gauss log-olabilirliğini büyütmek, ortalama ile $x$ arasındaki L2 uzaklığını küçültmeye denktir.
- GAN: minimax oyun, alternatif güncelleme ($D$ gradyan yönünde, $G$ ters yönde); yorumlanabilir kayıp eğrisi yok.
- Rectified flow: $x_t=(1-t)x+tz$, hedef $v=z-x$, MSE; örnekleme $t:1\to0$, $x \leftarrow x - v/T$.
- CFG: $v^{cfg}=(1+w)v^y-w v^{\varnothing}$; $w=0$ yalın koşullu model; örnekleme maliyeti iki katı.
- LDM: önce kodlayıcı/kod çözücü (VAE + GAN ayırt edicisi), sonra donmuş kodlayıcının gizli uzayında difüzyon.
- Video difüzyonunda token sayısı (yaklaşık 76-80 bin) görüntüye (1024) göre çok fazladır; maliyet buradan gelir.

## Detaylı Açıklamalar

- Bu oturum öğrenci sunumlarıyla yürütüldü ve Stanford CS231n dersinin "Generative Models" başlıklı 13. ve 14. ders slaytları kullanıldı (ekrandan, 00:20:00 ve 01:40:00). İlk bölüm üretken modellere giriş ve otoregresif modelleri, ikinci bölüm VAE'yi, aradan sonraki bölümler GAN'ları ve difüzyon modellerini kapsadı.
- Üretken modellerde temel fark rekabetin nerede olduğudur. Ayırt edici bir model bir görüntü için "kedi" ve "köpek" etiketlerine olasılık dağıtır; anlamsız, renkli gürültü bir görüntü verilse bile bir etiket dağılımı üretmek zorundadır. Üretken model ise tüm olası görüntüler arasında olasılık kütlesini paylaştırır; bir görüntünün olasılığı arttığında diğerlerininki azalır. Bu yüzden model "üç bacaklı köpek" ile "üç kollu maymun" arasında hangisinin daha olası olduğunu bilmek zorundadır; bu da üretken modellemeyi zorlaştırır. Koşullu üretken modelde her etiket tüm görüntüler üzerinde ayrı bir rekabet başlatır.
- Belirsizlik üretken modellere neden ihtiyaç duyduğumuzu açıklar: bir girdiye birden çok geçerli çıktı varsa (dil modelinde sonraki kelime, metinden görüntü, görüntüden video) tek bir çıktı değil, bir dağılım öğrenmek gerekir.
- Otoregresif modeller $p(x) = f(x, W)$ biçiminde açık bir fonksiyon yazar ve veri kümesinin olasılığını büyüten $W$'yu arar. Log alındığında amaç $\sum_i \log f(x^{(i)}, W)$ olur ve gradyan yöntemleriyle optimize edilir. Görüntüde pikseller soldan sağa, yukarıdan aşağı sıralanır. Yüksek çözünürlüklü bir görüntü için yaklaşık 3 milyon alt pikselin tek tek tahmini gerekir; bu yüzden görüntü parçalara bölünür.
- VAE'de amaç hem gizli öznitelikleri öğrenmek hem de yeni veri üretmektir. $\log p_\theta(x)$ Bayes kuralıyla yazılır, pay ve payda $q_\phi(z|x)$ ile çarpılır ve üç terime ayrılır: yeniden yapılandırma terimi, $D_{KL}(q_\phi(z|x), p(z))$ ve $D_{KL}(q_\phi(z|x), p_\theta(z|x))$. Son terim hesaplanamaz ama KL ıraksaması her zaman sıfır ya da pozitif olduğundan atılır ve log-olabilirliğe bir alt sınır (ELBO) elde edilir. Eğitimde kodlayıcı ortalama ve köşegen kovaryans verir, KL terimi bu dağılımı birim Gauss'a iter, yeniden parametrelendirme ile $z$ örneklenir ve kod çözücüden geçirilir. Yeniden yapılandırma terimi $\sigma \to 0$ ve her $x$ için farklı bir $\mu$ ister; önsel terimi ise tüm $\sigma$'ların 1 olmasını ister; bu iki kayıp birbirine karşı "savaşır".
- GAN'da iki ağ birlikte eğitilir. $D(x)$, $x$'in gerçek olma olasılığıdır. $D$ gerçek veride $D(x)=1$, sahte veride $D(G(z))=0$ ister; $G$ ise $D(G(z))=1$ olmasını ister. Eğitimin başında $G$ kötü olduğu için $\log(1 - D(G(z)))$ eğrisinin gradyanı sıfıra yakındır; amaç değiştirilerek bu kaybolan gradyan sorunu giderilir. Teorik sonuç ($p_G = p_{data}$) sabit kapasiteli ağlarla ve sonlu veriyle garanti değildir.
- Difüzyon modellerinde gürültü dağılımı veriyle aynı şekle sahip olmalıdır. Rectified flow'da her eğitim adımında $z$, $x$ ve $t \sim U[0,1]$ çekilir; ağ, $x$'ten $z$'ye giden hız vektörünü tahmin eder. Örneklemede tamamen gürültü olan bir örnekten başlanır ve $t$ birden sıfıra indirilerek tahmin edilen hız boyunca küçük adımlar atılır; bu adımlar gradyan inişine benzer. CFG modeli koşula daha çok uymaya zorlar. Koşulsuz eğitimde $t$'nin uniform seçimi orta gürültü seviyelerine yeterli ağırlık vermediği için logit-normal gibi takvimler kullanılır; yüksek çözünürlükte komşu pikseller daha ilişkili olduğundan kaydırılmış takvimler gerekir.
- Gizli difüzyon (LDM) bugün en yaygın biçimdir: $H \times W \times 3$ görüntü kodlayıcıyla $H/D \times W/D \times C$ boyutlu gizli tensöre indirilir, difüzyon bu gizli uzayda eğitilir, sonunda kod çözücü görüntüyü üretir (ekrandan, 02:10:00). Metinden görüntüde önceden eğitilmiş ve dondurulmuş bir metin kodlayıcının (T5, CLIP) gömmeleri, gürültülü gizli tensör ve zaman adımı bir Diffusion Transformer'a verilir (ekrandan, 02:15:00).
- Genelleştirilmiş difüzyonda $x_t = a(t)x + b(t)z$, hedef $y_{gt} = c(t)x + d(t)z$ yazılır; rectified flow $a=1-t$, $b=t$, $c=-1$, $d=1$ seçimine karşılık gelir (ekrandan, 02:20:00). Aynı algoritmalar gizli değişken modeli, skor fonksiyonu ($\nabla_x \log p(x)$) ve stokastik diferansiyel denklem bakışlarıyla da yorumlanabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
