# Ders 9 Çalışma Özeti

## Genel Konular

- Kümelemeye (clustering) giriş
  - Kümeleme eğiticisiz (unsupervised) bir öğrenme modelidir; veride sınıf etiketi yoktur. Örnekler (sample) arasındaki benzerlik ya da mesafe hesaplanarak veri gruplara ayrılır ve bir küme yapısı oluşturulur.
  - Kullanım alanları: metin madenciliği (text mining), gelen postaların gruplanması, müşterilerin alışveriş örüntülerinin çıkarılması (müşteri segmentasyonu), görüntü işlemede bölgelerin bulunması.
- Kümeleme türleri (ekrandan, 00:35:00)
  - Hiyerarşik algoritmalar: önceden kurulmuş kümeleri kullanarak ardışık kümeler bulur.
    - Agglomerative ("bottom-up"): her eleman ayrı bir küme olarak başlar, kümeler birleştirilerek büyür.
    - Divisive ("top-down"): bütün küme ile başlanır, giderek daha küçük kümelere bölünür.
  - Bölümlemeli (partitional) kümeleme: bütün kümeleri bir seferde belirler. K-means ve türevleri, fuzzy c-means, QT kümeleme, Self-Organizing Feature Maps (SOFM).
  - K-means öğrenildikten sonra fuzzy c-means, EM (expectation maximization) ve SOFM kolayca anlaşılır; bunlar K-means'ten türetilmiş ya da onun mantığını geliştiren yöntemlerdir.
- Mesafe ölçüleri (distance measures)
  - Öklid mesafesi (L2 normu): $d(x,y) = \sqrt{\sum_{i=1}^{p} |x_i - y_i|^2}$; $p$ boyutlu uzayda öz nitelik farklarının kareleri toplamının karekökü.
  - Manhattan mesafesi (L1 normu): $d(x,y) = \sum_{i=1}^{p} |x_i - y_i|$.
  - Maksimum normu (ekrandan, 00:40:00): $d(x,y) = \max_{1 \le i \le p} |x_i - y_i|$.
  - Mahalanobis mesafesi: değişkenlerdeki farklı ölçekleri ve korelasyonları düzeltir; öz nitelikler normalize edilmemişse daha doğru sonuç verir.
  - İç çarpım uzayı (inner product space): yüksek boyutlu veride iki vektör arasındaki açı mesafe ölçüsü olarak kullanılabilir.
  - Hamming mesafesi: bir elemanı diğerine çevirmek için gereken en az yer değiştirme sayısı; kategorik öz nitelikler için kullanılan bir benzerlik ölçüsüdür.
- K-means kümeleme
  - $n$ örnek, $K < n$ olacak şekilde $K$ adet birbiriyle kesişmeyen (disjoint) alt kümeye ayrılır. $K$ pozitif bir tam sayıdır (ekrandan, 00:45:00).
  - Amaç, her örneğin kendi küme merkezine uzaklığının kareleri toplamını en küçük yapmaktır: $J = \sum_{j=1}^{K} \sum_{n \in S_j} \lVert x_n - \mu_j \rVert^2$.
  - K-means katı atama (hard assignment) yapar: bir örnek bir kümenin elemanıdır ya da değildir.
- K-means algoritmasının adımları
  - Adım 1: $K$ dışarıdan verilir.
  - Adım 2: $K$ başlangıç küme merkezi (centroid) seçilir: rastgele, verideki ilk $K$ örnek ya da uzayda birbirinden en uzak $K$ nokta.
  - Adım 3 (ekrandan, 00:50:00): her örneğin her küme merkezine uzaklığı hesaplanır; örnek en yakın merkezin kümesine atanır; merkezler yeni elemanlarla yeniden hesaplanır.
  - Adım 4: durma koşuluna kadar Adım 3 tekrarlanır. Durma koşulu: hiçbir örneğin kümesinin değişmemesi, belirli bir iterasyon sayısı ya da $J$'nin belirli bir değere inmesi.
- Yedi örnekli iki boyutlu K-means örneği (ekrandan, 01:00:00 ve 00:55:00)
  - Veri: 1 (1.0, 1.0), 2 (1.5, 2.0), 3 (3.0, 4.0), 4 (5.0, 7.0), 5 (3.5, 5.0), 6 (4.5, 5.0), 7 (3.5, 4.5). $K=2$, başlangıç merkezleri 1. ve 4. örnekler: $m_1 = (1.0, 1.0)$, $m_2 = (5.0, 7.0)$.
  - İlk atamada kümeler {1, 2, 3} ve {4, 5, 6, 7}. 3. örnek iki merkeze de eşit uzaklıkta (3.61); ilk karşılaştırmaya göre 1. kümeye yazılmıştır.
  - Yeni merkezler: $m_1 = (1.83, 2.33)$, $m_2 = (4.12, 5.38)$.
  - İkinci iterasyonda 3. örnek 2. kümeye geçer; son kümeler {1, 2} ve {3, 4, 5, 6, 7}.
- EM (Expectation Maximization) ile kümeleme
  - Yumuşak atama (soft assignment): her örnek her kümeye belli bir olasılıkla aittir. Her kümenin normal (Gauss) dağılım gösterdiği varsayılır; bu yüzden yöntem Gauss karışım modeli (Gaussian mixture model) olarak da anılır.
  - Bayes teoremi (ekrandan, 01:20:00): $P(C_i \mid x_j) = \dfrac{P(x_j \mid C_i)\,P(C_i)}{\sum_{a=1}^{k} P(x_j \mid C_a)\,P(C_a)}$; sonsal olasılık = olabilirlik × önsel olasılık / normalizasyon terimi.
  - Üç adım (ekrandan, 01:25:00): ilklendirme (initialization), beklenti (expectation), maksimizasyon (maximization).
  - İlklendirme: her küme için $\mu_i$ ve $\sigma_i^2$ rastgele seçilir, $P(C_i) = 1/k$ alınır.
  - Beklenti adımı: her $x_j$ için $P(x_j \mid C_i) = f(x_j \mid \mu_i, \sigma_i^2) = \dfrac{1}{\sqrt{2\pi}\,\sigma_i} e^{-\frac{(x_j-\mu_i)^2}{2\sigma_i^2}}$ ve bundan Bayes ile $P(C_i \mid x_j)$ hesaplanır.
  - Maksimizasyon adımı (ekrandan, 01:35:00): ağırlık $w_i(x_j) = P(C_i \mid x_j)$; yeni ortalama, yeni varyans ve yeni küme olasılığı bu ağırlıklarla hesaplanır (formüller Detaylı Açıklamalar'da).
  - K-means, EM'in özel bir durumudur (ekrandan, 01:45:00): $P(x_j \mid C_i)$, en yakın merkez için 1, diğerleri için 0 alınırsa K-means elde edilir.
  - $d$ boyutta ortalama $d$ boyutlu bir ortalama vektörü, varyans $d \times d$ kovaryans matrisi olur ve çok boyutlu Gauss dağılımı kullanılır.
- Uygulama alanları
  - Renk kümeleme: 24 bitlik RGB görüntüdeki (yaklaşık 16 milyon renk) renkleri, görüntüye özgü olarak 256, 128 ya da 16 renge indirmek için üç boyutlu renk uzayında K-means, fuzzy c-means ve SOFM kullanılabilir; EM de bir seçenektir.
  - Müşteri segmentasyonu.
  - Aykırı değer (outlier) analizi: küme merkezleri bulunduktan sonra merkezlere çok uzak örnekler aykırı değer olarak işaretlenebilir; K-means ya da EM kullanılabilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- $K$ değerinin seçimi
  - $K$'yı baştan bilmek çoğu problemde zordur. Farklı $K$ değerleri için $J$ hesaplanıp grafiği çizilir; grafikteki kırılma noktası (elbow) uygun $K$'yı gösterir.
- Eşit uzaklıktaki örnek
  - İki merkeze eşit uzaklıktaki bir örnek herhangi birine atanabilir; sonraki iterasyonlar gerekirse bunu kendiliğinden düzeltir. Algoritmada ilk karşılaştırmanın sonucu kullanılabilir.
- Gözle kümeleme yalnız iki boyutta mümkündür
  - İki boyutta kümeler gözle seçilebilir, ama çok boyutlu uzayda bu imkânsızdır; bu yüzden algoritma gerekir.
- EM'de ağırlıklı ortalama mantığı
  - K-means'te yeni merkez yalnız o kümenin elemanlarının ortalamasıdır. EM'de ise bütün örnekler, o kümeye ait olma olasılıklarıyla ağırlıklandırılarak ortalamaya katılır. Hoca bu mantığın çok önemli olduğunu ve "lütfen dikkat" diyerek vurguladı.
  - Bir örnek bir kümeye %90, diğerine %10 olasılıkla aitse, birinci kümenin merkezini %90, ikincisini %10 oranında etkiler. EM'de "en yüksek olasılıklı kümeye aittir" diye bir karar verilmez.
- Naive Bayes ile fark
  - EM'de örnek bütün öz nitelikleriyle bir bütün olarak alınır; Naive Bayes'teki öz niteliklerin bağımsızlığı varsayımına gerek yoktur.
- Çok boyutlu Gauss formülüne dikkat
  - Tek boyuttaki $\sqrt{2\pi\sigma^2}$ yerine $(2\pi)^{d/2} |\Sigma_i|^{1/2}$ gelir, üsteki ifade de kovaryans matrisinin tersiyle yazılır.
- Kodlayarak öğrenmek
  - EM'in tek boyutlu hâlini Python'da kendiniz yazarsanız yöntemi baştan sona anlarsınız. Hazır kütüphane kullanmak kişiyi yalnız kullanıcı yapar; yöntemleri geliştirmek isteyen onları önce iyi anlamalıdır.
  - Standart sapmayı $n-1$'e bölerek hesaplamak gerekir; bazı hazır fonksiyonlar varsayılan olarak $n$'e böler.

## Kısa Tekrar Notları

- Kümeleme eğiticisizdir; etiket yoktur, benzerlik/mesafe ile gruplanır.
- Hiyerarşik (agglomerative / divisive) ve bölümlemeli (K-means, fuzzy c-means, QT, SOFM) türleri vardır.
- Mesafe ölçüleri: Öklid (L2), Manhattan (L1), maksimum normu, Mahalanobis, iç çarpım (açı), Hamming.
- K-means amacı: $J = \sum_j \sum_{n \in S_j} \lVert x_n - \mu_j \rVert^2$ en küçük olsun.
- K-means: K seç → merkez seç → en yakın merkeze ata → merkezleri güncelle → durma koşuluna kadar tekrarla.
- $K$ seçimi için $J$-$K$ grafiğinde dirsek (elbow) noktası aranır.
- Yedi örnekli örnekte sonuç: {1, 2} ve {3, 4, 5, 6, 7}.
- K-means katı (hard), EM yumuşak (soft) atama yapar.
- EM: ilklendirme ($\mu_i$, $\sigma_i^2$ rastgele, $P(C_i)=1/k$) → beklenti (olabilirlik + Bayes ile $w_i(x_j)$) → maksimizasyon (ağırlıklı ortalama, ağırlıklı varyans, küme olasılığı) → tekrar.
- K-means, EM'in 0/1 ağırlıklı özel durumudur.
- Aykırı değerler EM'de çok küçük ağırlık alır; kümeleme aykırı değer tespitinde de kullanılır.

## Detaylı Açıklamalar

- K-means amaç fonksiyonu
  - $J = \sum_{j=1}^{K} \sum_{n \in S_j} \lVert x_n - \mu_j \rVert^2$ ifadesinde $K$ küme sayısı, $S_j$ $j$. kümenin elemanları, $\mu_j$ bu kümenin merkezi, $x_n$ kümenin bir elemanıdır. Algoritma $J$'yi en küçük yapan merkezleri ve atamaları arar.
- Yedi örnekli örneğin ayrıntısı (ekrandan, 01:00:00 ve 00:55:00)
  - Öklid mesafesiyle ilk uzaklık tablosu:

    | Örnek | Merkez 1 (1.0, 1.0) | Merkez 2 (5.0, 7.0) |
    |---|---|---|
    | 1 | 0 | 7.21 |
    | 2 (1.5, 2.0) | 1.12 | 6.10 |
    | 3 | 3.61 | 3.61 |
    | 4 | 7.21 | 0 |
    | 5 | 4.72 | 2.5 |
    | 6 | 5.31 | 2.06 |
    | 7 | 4.30 | 2.92 |

  - Örneğin $d(m_1, 2) = \sqrt{|1.0-1.5|^2 + |1.0-2.0|^2} = 1.12$, $d(m_2, 2) = \sqrt{|5.0-1.5|^2 + |7.0-2.0|^2} = 6.10$.
  - Yeni merkezler: $m_1 = \left(\tfrac{1}{3}(1.0+1.5+3.0),\ \tfrac{1}{3}(1.0+2.0+4.0)\right) = (1.83, 2.33)$, $m_2 = \left(\tfrac{1}{4}(5.0+3.5+4.5+3.5),\ \tfrac{1}{4}(7.0+5.0+5.0+4.5)\right) = (4.12, 5.38)$.
  - Bu merkezlerle 3. örneğin uzaklıkları 2.03 ve 1.78 olur; 3. örnek 2. kümeye geçer. Yeni merkezler $(1.25, 1.5)$ ve $(3.9, 5.1)$ olur; bir sonraki iterasyonda atama değişmez (python ile hesaplandı, ikinci iterasyon tablosunun karesi yok).
  - Ders sonrası not: slayttaki 6. örnek için 5.31 değeri $\sqrt{3.5^2+4^2} = 5.315$ olduğundan 5.32'ye de yuvarlanabilir; fark yuvarlamadan kaynaklanır.
  - Aynı örnek $K=3$ için de slaytta, ilk üç örnek başlangıç merkezi alınarak, üç sütunlu uzaklık tablosuyla gösterildi. <!-- BELİRSİZ: K=3 tablosunun ve sonuç kümelerinin karesi yok; değerler nota alınmadı. -->
- EM maksimizasyon formülleri (ekrandan, 01:35:00)
  - Yeni ortalama (ağırlıklı ortalama): $\mu_i' = \dfrac{\sum_{j=1}^{n} w_i(x_j)\, x_j}{\sum_{j=1}^{n} w_i(x_j)}$.
  - Yeni varyans (ağırlıklı varyans): $\sigma_i'^2 = \dfrac{\sum_{j=1}^{n} w_i(x_j)\,(x_j - \mu_i)^2}{\sum_{j=1}^{n} w_i(x_j)}$.
  - Yeni küme olasılığı (toplam ağırlığın bu kümeye düşen payı): $P'(C_i) = \dfrac{\sum_{j=1}^{n} w_i(x_j)}{\sum_{a=1}^{k} \sum_{j=1}^{n} w_a(x_j)}$.
  - Bu değerlerle beklenti ve maksimizasyon adımları, ortalamalar bir iterasyondan diğerine çok az değişene kadar tekrarlanır (ekrandan, 01:55:00).
- K-means'in EM'in özel durumu olması (ekrandan, 01:45:00)
  - $P(x_j \mid C_i) = 1$, eğer $C_i = \arg\min_a \{\delta(x_j, \mu_a)\}$; aksi hâlde 0. Böylece her örnek yalnız en yakın merkezin kümesine tam ağırlıkla katılır.
- Çok boyutlu EM (ekrandan, 01:45:00)
  - Ortalama vektörü $\boldsymbol{\mu}_i = (\mu_i^1, \mu_i^2, \ldots, \mu_i^d)$; kovaryans matrisi $\Sigma_i$ $d \times d$ boyutludur, köşegeninde her öz niteliğin varyansı bulunur.
  - Çok boyutlu Gauss yoğunluğu: $f(\mathbf{x}_j \mid \boldsymbol{\mu}_i, \Sigma_i) = \dfrac{1}{(2\pi)^{d/2} |\Sigma_i|^{1/2}} \exp\left\{-\dfrac{(\mathbf{x}_j - \boldsymbol{\mu}_i)^T \Sigma_i^{-1} (\mathbf{x}_j - \boldsymbol{\mu}_i)}{2}\right\}$. <!-- BELİRSİZ: formülün slayttaki hâlinin karesi yok; altyazıdaki sözlü anlatıma ve standart biçime göre yazıldı. -->
  - İki boyutta her küme, merkezi çevresinde iç içe geçebilen bir Gauss "tepesi" gibi düşünülebilir; aradaki bölgedeki noktalar iki kümeye de belli oranlarda aittir.
- Gauss karışım modeli ve EM
  - EM yöntemi veriyi birden fazla Gauss dağılımının karışımıyla modeller; bu yüzden ikisi arasında fark değil benzerlik vardır. Fuzzy c-means de benzer bir mantıkla her örnek için bir üyelik derecesi (membership) hesaplar, ama bunu olabilirlik olasılığı olarak hesaplamaz.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
