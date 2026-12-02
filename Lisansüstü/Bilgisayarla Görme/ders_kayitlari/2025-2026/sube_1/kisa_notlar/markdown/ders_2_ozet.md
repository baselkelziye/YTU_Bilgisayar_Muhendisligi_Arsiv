# Ders 2 Çalışma Özeti

## Genel Konular

- Doğrusal sınıflayıcıdan sinir ağına geçiş (ekrandan, 00:15:00)
  - Önceki derslerdeki doğrusal skor fonksiyonu $f = Wx$ idi. İki katmanlı sinir ağında iki sınıflayıcı art arda konur ve araya doğrusal olmayan bir fonksiyon girer: $f = W_2 \max(0, W_1 x)$.
  - Boyutlar: $x \in \mathbb{R}^{D}$, $W_1 \in \mathbb{R}^{H \times D}$, $W_2 \in \mathbb{R}^{C \times H}$. Uygulamada her katmana öğrenilebilir bir bias (sapma) terimi de eklenir.
  - Üç katmanlı ağda aynı fikir sürer: çıktı yine doğrusal olmayan bir fonksiyondan geçirilip bir matrisle daha çarpılır; daha karmaşık problemler çözülebilir.
- Neden doğrusal olmayan fonksiyon?
  - Doğrusal sınıflayıcı, doğrusal ayrılamayan veride (örneğin iç içe halka biçimindeki kırmızı ve mavi noktalar) başarısızdır. Uygun bir dönüşümle (Öklid koordinatlarından kutupsal koordinatlara geçiş) problem doğrusal ayrılabilir hale gelir.
  - Aktivasyon fonksiyonu kullanılmazsa kaç katman konursa konsun matris çarpımları yine tek bir matrise indirgenir; ağ yine doğrusal bir sınıflayıcı olur.
- Katmanların boyutlandırılması (ekrandan, 00:20:00)
  - Örnek: $32\times32\times3$ resim için 3072 boyutlu giriş, 100 boyutlu gizli katman $h$, 10 sınıflı çıktı $s$. Buna göre $W_1$ $100\times3072$, $W_2$ $10\times100$ boyutludur.
  - Aradaki 100 bir hiperparametredir; kesin formülü yoktur, deneme yanılmayla bulunur.
- Aktivasyon fonksiyonları
  - ReLU: $\max(0, x)$. Günümüzde varsayılan tercihtir; doğrudan ReLU ile başlanabilir.
  - ReLU türevleri: Leaky ReLU, ELU, GELU, SiLU.
  - Sigmoid ve tanh tarihsel olarak ilk kullanılanlardır; deneylerde daha zayıf sonuç verdiği görüldüğünden artık az kullanılır.
- Ağ mimarisi terimleri (ekrandan, 00:25:00)
  - Giriş katmanı (input layer), gizli katman(lar) (hidden layer), çıkış katmanı (output layer).
  - Giriş katmanı genelde sayılmaz: bir gizli katmanlı ağ "2-layer" ya da "1-hidden-layer", iki gizli katmanlı ağ "3-layer" ya da "2-hidden-layer" ağ diye anılır.
  - Tam bağlantılı (fully connected) katman: her giriş bileşeni her çıkış bileşeninin hesabına katılır.
- Ağ büyüklüğü ve düzenlileştirme
  - Daha çok nöron (gizli vektördeki bileşen sayısı) ve katman, daha büyük kapasite ve daha karmaşık karar sınırları demektir.
  - Tavsiye: ağı küçük seçerek basitlik aramak yerine düzenlileştirme (regularization) terimini güçlü kullanmak.
- Biyolojik esin (ekrandan, 00:35:00)
  - Fikir beyindeki nöronlardan gelir, ama biyolojik nöronların bağlantıları karmaşıktır. Yapay ağlar hesaplama verimliliği için düzenli katmanlar halinde kurulur. Ders biyolojiye değil matematiğe (matris çarpımı, karar sınırları, optimizasyon) dayanır.
- Kayıp fonksiyonu ve gradyan problemi (ekrandan, 00:40:00)
  - Skor: $s = W_2 \max(0, W_1 x)$; menteşe kaybı (hinge loss): $L_i = \sum_{j \ne y_i} \max(0, s_j - s_{y_i} + 1)$; düzenlileştirme $R(W) = \sum_k W_k^2$.
  - Toplam kayıp: $L = \frac{1}{N}\sum_{i=1}^{N} L_i + \lambda R(W_1) + \lambda R(W_2)$ (veri kaybı + düzenlileştirme).
  - $\partial L/\partial W_1$ ve $\partial L/\partial W_2$ hesaplanabilirse gradyan inişiyle $W_1$, $W_2$ öğrenilir. Çok katmanlı ağlarda bu türevleri analitik olarak elle bulmak çok zordur; çözüm hesaplama grafı üzerinde geri yayılımdır (backpropagation).
- Geri yayılım: basit örnek (ekrandan, 00:45:00 ve 00:50:00)
  - $f(x,y,z) = (x+y)z$, $q = x+y$, $f = qz$; $x=-2$, $y=5$, $z=-4$.
  - İleri geçiş: $q = 3$, $f = -12$.
  - Yerel türevler: $\partial q/\partial x = \partial q/\partial y = 1$; $\partial f/\partial q = z$, $\partial f/\partial z = q$.
  - Geri geçiş: $\partial f/\partial f = 1$, $\partial f/\partial z = 3$, $\partial f/\partial q = -4$, zincir kuralıyla $\partial f/\partial y = \partial f/\partial q \cdot \partial q/\partial y = -4$, aynı şekilde $\partial f/\partial x = -4$.
  - Terimler: yukarıdan gelen türev "upstream gradient", düğümün kendi türevi "local gradient", aşağıya giden sonuç "downstream gradient" (bir sonraki düğüm için upstream olur).
- Gradyan akışındaki kalıplar (ekrandan, 00:55:00)
  - Toplama kapısı (add gate): gradyan dağıtıcı; upstream gradyanı iki girişe aynen dağıtır.
  - Çarpma kapısı (mul gate): "swap multiplier"; her girişe upstream gradyan çarpı diğer girişin değeri gider.
  - Kopyalama kapısı (copy gate): gradyan toplayıcı; kollardan gelen gradyanlar toplanır.
  - Maksimum kapısı (max gate): gradyan yönlendirici; gradyan yalnız büyük olan girişe gider, diğerine 0 gider.
- Modüler uygulama
  - Her düğüm (işlem) bir `forward` ve bir `backward` metodu olan bir sınıf olarak yazılır; düğümler birleştirilerek büyük sistemler kurulur. PyTorch bu yapıdadır (hız için altyapıda C++).
  - Sigmoid gibi bilinen fonksiyonlar, ara düğümleri yerine analitik türeviyle tek bir düğüm olarak konabilir.
- Vektör ve matrislerle geri yayılım (ekrandan, 01:00:00, 01:20:00, 01:25:00, 01:30:00, 01:35:00)
  - Skalerden skalere: sıradan türev. Vektörden skalere: gradyan ($\in \mathbb{R}^N$). Vektörden vektöre: Jacobian ($\in \mathbb{R}^{N\times M}$).
  - Kayıp $L$ her zaman skalerdir; bu yüzden upstream ve downstream gradyanlar ilgili değişkenin boyutundadır, yerel gradyanlar ise Jacobian matrisleridir.
  - ReLU için Jacobian köşegendir (köşegen dışı hep 0); Jacobian açıkça kurulmaz, bileşen bileşen çarpım (örtük çarpım, implicit multiplication) yapılır.
  - Matris çarpımı $y = xw$ için: $\partial L/\partial x = (\partial L/\partial y)\, w^T$, $\partial L/\partial w = x^T (\partial L/\partial y)$.
- Evrişimli sinir ağlarına (CNN) giriş (ekrandan, 02:00:00)
  - Tam bağlantılı katmanda resim tek vektöre açılır (3072) ve bir ağırlık matrisiyle çarpılır.
  - Evrişim (konvolüsyon) katmanında filtre (örneğin $5\times5\times3$) resim ($32\times32\times3$) üzerinde kaydırılır; her konumda karşılık gelen bileşenler çarpılıp toplanır. Sonuç bir aktivasyon haritasıdır ($28\times28\times1$).
  - 6 filtre 6 aktivasyon haritası verir; her filtrenin bir bias değeri vardır (6 boyutlu bias vektörü).
  - Toplu (batch) giriş $2\times3\times32\times32$ (N, $C_{in}$, H, W), filtreler $6\times3\times5\times5$ ($C_{out}$, $C_{in}$, $K_h$, $K_w$), çıktı $2\times6\times28\times28$: dört boyutlu tensörler.
  - CNN, evrişim katmanları ve aralarındaki ReLU gibi aktivasyonların art arda dizilmesiyle kurulur.
- Evrişim filtreleri ne öğrenir? (ekrandan, 02:05:00)
  - Evrişimli ağın öğrendiği parametreler filtre ağırlıkları ve bias değerleridir.
  - İlk katman filtreleri kenar, nokta ve Gabor filtresine benzeyen alt seviye öznitelik çıkarıcılara dönüşür; derin katmanlarda daha karmaşık yapılar (örneğin gözler) yakalanır.
- Uzamsal boyutlar, dolgu, algı alanı, adım (ekrandan, 02:10:00)
  - $7\times7$ giriş, $3\times3$ filtre: $5\times5$ çıktı. Kenarlarda filtre ortalanamadığı için çıktı küçülür; dolgu (padding) ile boyut korunabilir.
  - Algı alanı (receptive field): $K$ çekirdek boyutunda çıktıdaki her eleman girişte $K\times K$'lık bir alana bağlıdır. Katmanlar art arda konunca algı alanı geriye doğru büyür.
  - Büyük resimlerde her çıktının bütün girişi görmesi için katman sayısı artmalıdır; çözümlerden biri adımlı (strided) evrişimdir (stride 2).
- Parametre ve işlem sayısı örneği (ekrandan, 02:15:00)
  - Giriş $3\times32\times32$, 10 adet $5\times5$ filtre, adım 1, dolgu 2.
  - Çıktı: $10\times32\times32$ (10.240 eleman). Filtre başına parametre $3\cdot5\cdot5+1 = 76$; toplam $10\cdot76 = 760$.
  - Çarpma-toplama sayısı: her çıktı elemanı $3\cdot5\cdot5 = 75$ çarpma ister; $10.240 \cdot 75 = 768.000$ (bias ihmal).
- PyTorch evrişim katmanı (ekrandan, 02:20:00)
  - `torch.nn.Conv2d(in_channels, out_channels, kernel_size, stride=1, padding=0, dilation=1, groups=1, bias=True, padding_mode='zeros', device=None, dtype=None)`.
  - Evrişim 1B ve 3B olarak da tanımlanabilir.
- Havuzlama (pooling) katmanları (ekrandan, 02:25:00)
  - Boyut indirgemenin bir başka yolu; $2\times2$ çekirdek ve adım 2 ile örtüşmeyen pencerelerde en büyük değer alınır (max pooling). Ortalama havuzlama (average pooling) da tanımlanır.
  - Küçük uzamsal kaymalara karşı değişmezlik (invariance) sağlar, öğrenilecek parametre içermez.
  - Öteleme eşdeğişkenliği (translation equivariance): önce evrişim/havuzlama sonra öteleme ile önce öteleme sonra evrişim/havuzlama aynı sonucu verir; öznitelikler konumdan bağımsız olur.

## Hocanın Özellikle Vurguladığı Kısımlar

- Doğrusal olmayan aktivasyonun gerekliliği
  - Aktivasyon olmadan çok katmanlı ağ, matris çarpımlarının çarpımı olduğu için yine doğrusal bir sınıflayıcıdır; yeni bir güç katmaz.
- Bias terimi
  - Formüllerde kalabalık olmasın diye çoğu zaman yazılmaz ama her zaman vardır; $b$ vektörü, eklendiği katmanın çıktısıyla aynı sayıda bileşene sahiptir.
- Matris boyutlarının uyumu
  - Katmanları kurarken her matrisin bir boyutu girişe, diğeri çıkışa uymalıdır; aksi halde ağ kurulamaz.
- Gradyan akışı
  - Gradyanların nasıl aktığı (patlayan ya da sönen gradyanlar, bir kolda akıp diğerinde akmaması) sinir ağı tasarımının temelidir; birçok mimari gradyan akışını düzenlemeye çalışır.
- Jacobian'ı açıkça kurmamak
  - Büyük ağlarda Jacobian'lar çok yer kaplar (slayttaki örnekte tek bir matris çarpımı için 256 GB). Jacobian kurulmadan, elemanların nasıl oluştuğu düşünülerek örtük hesap yapılmalıdır.
- CNN ne öğrenir?
  - Hocanın vurgusu: evrişimli ağ filtre ve bias değerlerini öğrenir; bu soru kafa karıştırabilir.
- Parametre ve işlem sayısı hesabı
  - Verilen giriş, filtre sayısı/boyutu, adım ve dolgu için çıktı boyutu, öğrenilen parametre sayısı ve çarpma-toplama sayısı hesaplanabilmelidir. Parametre çok oldukça ağ güçlenir ama eğitimi yavaşlar ve daha çok veri ister.

## Kısa Tekrar Notları

- 2 katmanlı ağ: $f = W_2\max(0, W_1x)$; $W_1 \in \mathbb{R}^{H\times D}$, $W_2 \in \mathbb{R}^{C\times H}$.
- Gizli katman boyutu hiperparametredir.
- ReLU varsayılan; sigmoid ve tanh artık az kullanılır.
- "N-layer" sayımına giriş katmanı katılmaz.
- Küçük ağ yerine güçlü düzenlileştirme.
- Toplam kayıp = ortalama veri kaybı + $\lambda R(W_1) + \lambda R(W_2)$.
- Geri yayılım: downstream = upstream × local (zincir kuralı).
- $(x+y)z$ örneği, $x=-2,y=5,z=-4$: $f=-12$; $\partial f/\partial x = \partial f/\partial y = -4$, $\partial f/\partial z = 3$.
- Kapılar: add dağıtır, mul yer değiştirip çarpar, copy toplar, max yönlendirir.
- Vektör girişte türev gradyan, vektör çıkışta Jacobian.
- ReLU Jacobian'ı köşegendir; örtük çarpım kullan.
- $y = xw$: $\partial L/\partial x = (\partial L/\partial y) w^T$, $\partial L/\partial w = x^T(\partial L/\partial y)$.
- Evrişim: $32\times32\times3$ giriş, $5\times5\times3$ filtre, dolgusuz, adım 1: $28\times28\times1$.
- 10 adet $5\times5$ filtre, 3 kanal: 760 parametre; dolgu 2 ile çıktı $10\times32\times32$, 768.000 çarpma-toplama.
- Max pooling: $2\times2$, adım 2, parametresiz, küçük kaymalara değişmez.

## Detaylı Açıklamalar

- Sinir ağı, önceki derste görülen doğrusal sınıflayıcının art arda konmuş halidir. Giriş $x$ önce $W_1$ ile çarpılır, sonuç ReLU gibi doğrusal olmayan bir fonksiyondan geçirilir ve bu çıktı bir sonraki katman için yeni giriş olur, $W_2$ ile çarpılarak sınıf skorları elde edilir. Doğrusal olmayan fonksiyon olmasaydı $W_2 W_1$ tek bir matris olurdu; bu yüzden aktivasyon ağın ifade gücünün kaynağıdır. Doğrusal ayrılamayan iki sınıflı bir veride uygun bir dönüşümün (Öklid'den kutupsal koordinatlara) veriyi doğrusal ayrılabilir hale getirmesi bu fikrin sezgisidir; ağ bu dönüşümü kendisi öğrenir.
- Katmanların boyutları birbirine uymalıdır. 3072 boyutlu giriş, 100 nöronlu gizli katman ve 10 sınıf için $W_1$ 100 satır ve 3072 sütun, $W_2$ 10 satır ve 100 sütun içerir. Gizli katman boyutu ve katman sayısı hiperparametredir; daha büyük ağ daha karmaşık sınırlar çizebilir. Occam'ın usturası ilkesiyle basit modeller tercih edilse de, sinir ağlarında basitlik ağı küçültmekle değil düzenlileştirme terimini güçlü tutmakla sağlanır; günümüz ağları çok büyük olduğu için bu daha da önemlidir.
- Eğitim, önceki derste görülen optimizasyon (gradyan inişi ve türevleri) ile yapılır; amaç doğru $W$'ları bulmaktır. Gradyanları elle türetmek çok katmanlı ağlarda pratik değildir. Geri yayılımda fonksiyon bir hesaplama grafı olarak yazılır; her düğümün yerel türevi basittir. Önce ileri geçişle bütün ara değerler hesaplanır, sonra çıkıştan başlayarak her düğümde upstream gradyan yerel gradyanla çarpılır ve downstream gradyan bulunur. Hesaplanan ara türevler saklanıp yeniden kullanıldığı için yöntem hızlıdır.
- Bir numpy örneğinde (ekrandan, 00:30:00) iki katmanlı ağın eğitimi yaklaşık 20 satırda yazılmıştır: ağ tanımı, ileri geçiş (sigmoid gizli katman ve kare hata kaybı), analitik gradyanlar ve ağırlık güncellemesi. Gradyan satırları geri yayılımın elle yazılmış halidir; son iki satır gradyan inişi adımıdır.
- Vektör ve matrislerde de kayıp skaler kaldığı için her değişkenin gradyanı o değişkenle aynı boyuttadır. Yerel türevler Jacobian matrisleridir, ancak bunlar çok büyüktür ve çoğu sıfırdır. ReLU'da Jacobian köşegendir; çarpım, upstream gradyanın pozitif girişlere karşılık gelen bileşenlerini seçmekten ibarettir. Matris çarpımında da Jacobian kurulmadan, her $x_{n,d}$ elemanının yalnız $y$'nin $n$. satırını etkilediği gözlemiyle $\partial L/\partial x = (\partial L/\partial y)\,w^T$ ve $\partial L/\partial w = x^T(\partial L/\partial y)$ formülleri elde edilir.
- Evrişimli ağlar resimler için tasarlanmıştır. Önceden de resimden küçük yamalar (patch) alıp öznitelik çıkaran ve yamaların konumlarını modelleyen yaklaşımlar vardı; CNN'ler bu fikri sinir ağı altyapısına taşıdı. 2020'ye kadar CNN'ler hemen her görevde en iyi sonuçları verdi; 2021'den itibaren Transformer'lar öne çıktı. Evrişim katmanında öğrenilen şey filtrelerdir; ilk katman filtrelerinin Sobel benzeri kenar bulucular ve Gabor filtreleri gibi klasik özniteliklere benzediği görülmüştür. Havuzlama katmanları boyutu küçültür, parametre eklemez ve küçük kaymalara dayanıklılık verir.

<!-- BELİRSİZ: Algı alanı için slaytta verilen formül altyazıda okunmadı ve incelenen karelerde görünmedi. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
