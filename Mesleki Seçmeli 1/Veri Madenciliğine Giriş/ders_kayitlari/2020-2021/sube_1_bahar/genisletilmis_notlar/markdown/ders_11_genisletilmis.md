# Ders 11 Genişletilmiş Notu: Kümelemeye Giriş, Uzaklık ve Benzerlik Ölçüleri, K-Means ve EM Algoritması

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kümeleme nedir, nerede kullanılır?
- 2. Kümeleme yöntemlerinin türleri
- 3. Uzaklık ölçüleri
- 4. Binary özniteliklerde benzerlik: SMC ve Jaccard
- 5. K-means kümeleme algoritması
- 6. Yedi örnekli K-means örneği
- 7. İlaç örneği: uzaklık ve grup matrisleri
- 8. K-means'in zayıf yönleri
- 9. Etiketsiz veride başarı ölçümü ve Weka uygulaması
- 10. Expectation-Maximization (EM) algoritması
- Örnek Sorular

## 1. Kümeleme nedir, nerede kullanılır?

Bu derste eğiticisiz öğrenmeye (unsupervised learning), yani kümelemeye (clustering) geçilir. Kümelemede etiketli veriye ihtiyaç yoktur; algoritma etiketsiz veri üzerinde çalışır ve örnekleri birbirlerine benzerliklerine göre gruplar.

Hoca kümelemenin kullanım alanlarına üç örnek verir:

- E-posta kutusuna gelen iletileri gruplamak: spam, normal, iş ya da özel iletiler gibi.
- Müşteri alışveriş örüntüleri (customer shopping pattern): müşterileri belli segmentlere ayırmak ya da alışveriş yapma biçimlerini bulmak.
- Görüntü işleme: görüntüde belli bölgeleri tespit etmek.

Kümelemenin en büyük avantajı etiketli veriye ihtiyaç duymamasıdır. Veriyi etiketlemek çok maliyetli bir iştir: etiketlemeyi bir alan uzmanı yapmalıdır, alan uzmanları da genelde çok yoğun çalışan kişilerdir ve büyük miktarda veriyi etiketlemek onlar için çok yorucudur.

## 2. Kümeleme yöntemlerinin türleri

Slaytta kümeleme yöntemleri iki başlıkta toplanır (ekrandan, 00:15:00):

- **Hiyerarşik algoritmalar (hierarchical algorithms):** daha önce kurulmuş kümeleri kullanarak ardışık kümeler bulur. İki türü vardır:
  - *Agglomerative ("bottom-up")*: her eleman ayrı bir küme olarak başlar, kümeler birleştirilerek giderek büyür.
  - *Divisive ("top-down")*: bütün kümeyle başlar ve onu giderek küçülen kümelere böler.
- **Bölümleyici kümeleme (partitional clustering):** bütün kümeleri bir seferde belirler. Bu gruba K-means ve türevleri, Fuzzy c-means kümeleme, QT kümeleme algoritması ve Self-Organizing Feature Maps (SOFM) girer.

Hiyerarşik yöntemler bir sonraki derste işlenecektir. Bölümleyici yöntemler "bütün kümeleri bir seferde" oluştursa da bu işi kendi içinde iteratif olarak yapar.

> **Hocanın vurgusu:** K-means bu işin en temel yöntemidir. K-means anlaşıldığında Fuzzy c-means'in nasıl çalıştığı çok hızlı öğrenilir; bir yapay sinir ağı modeli olan Self-Organizing Feature Map da rahatça anlaşılır. Diğer yöntemler K-means'in üzerine kurgulanır.

## 3. Uzaklık ölçüleri

K-means'in temeli mesafe ölçmeye dayanır. Bu yüzden önce uzaklık ölçüleri gözden geçirilir. Slayttaki listede şu ölçüler vardır (ekrandan, 00:20:00):

- **Öklid uzaklığı (Euclidean, L2 norm):** $p$ boyutlu uzayda $x$ ve $y$ örnekleri arasındaki uzaklık, her boyuttaki farkların kareleri toplamının kareköküdür: $d(x,y)=\sqrt{\sum_{i=1}^{p}(x_i-y_i)^2}$.
- **Manhattan uzaklığı (city-block, L1 norm):** karelerin toplamı yerine mutlak farkların toplamı alınır: $d(x,y)=\sum_{i=1}^{p}|x_i-y_i|$.
- **Minkowski uzaklığı:** sayısal öznitelikler için verilen, Öklid ve Manhattan'ı kapsayan genel ifade.
- **Maksimum norm:** her öznitelikteki mutlak farkların en büyüğü alınır: $d(x,y)=\max_{1\le i\le p}|x_i-y_i|$. Hoca bu ölçüye hiç ihtiyaç duymadığını söyler.
- **Mahalanobis uzaklığı:** değişkenlerdeki farklı ölçekleri ve korelasyonları düzeltir. Her değişkenin ortalamasını ve standart sapmasını bildiği için bunlar üzerinden bir normalizasyon yapar. Hoca bunu uzaklık ölçmede kullanılan iyi yöntemlerden biri sayar.
- **İç çarpım uzayı (inner product space):** iki örnek iki vektör gibi düşünülür, vektörler arasındaki açı uzaklık ölçüsü olarak kullanılır; slayta göre özellikle yüksek boyutlu veriyi kümelerken.
- **Hamming uzaklığı (bazen edit distance):** bir elemanı diğerine çevirmek için gereken en az yer değiştirme sayısıdır. Derste daha önce kategorik öznitelikler arasındaki benzerliği ölçerken kullanılmıştı.

### 3.1 Kosinüs benzerliği

İç çarpım uzayı yaklaşımında yaygın kullanılan ölçü kosinüs benzerliğidir. Düzlemde iki vektör arasındaki açı $\alpha$ olsun. $\alpha$ ne kadar küçükse vektörler aynı doğrultuya o kadar yakındır ve birbirlerine o kadar benzerdir; açı büyüdükçe benzerlik azalır. Benzerliği bulmak için açının kosinüsü kullanılır:

- $\cos 0^\circ = 1$: benzerliğin en büyük olduğu durum.
- $\cos 90^\circ = 0$: benzerlik sıfır.
- $\cos 180^\circ = -1$.

Açı $0^\circ$ ile $180^\circ$ arasında düşünüldüğünde kosinüs $+1$ ile $-1$ arasında değer alır. Bu değer bir benzerlik ya da benzemezlik ölçüsü olarak kullanılır.

### 3.2 Uzaklık ölçüsünün özellikleri

Yeni bir uzaklık ölçüsü (metrik) tanımlanıyorsa şu özellikleri sağlaması gerekir:

- İki örnek arasındaki uzaklık negatif olamaz.
- Bir örneğin kendisine uzaklığı sıfırdır: $d(i,i)=0$.
- Simetri: $d(i,j)=d(j,i)$.
- Üçgen eşitsizliği: düzlemde $i$, $j$, $k$ örnekleri için $d(i,j)\le d(i,k)+d(k,j)$. Bu, üçgenin bir kenarının diğer iki kenarın toplamından büyük olamayacağı kuralından gelir.

> **Ders sonrası not:** Hoca "mesafe sadece pozitif olabilir" dedi; doğrusu mesafenin negatif olmamasıdır (sıfır da olabilir). Bir örneğin kendine uzaklığının sıfır olması da bunu gösterir.

## 4. Binary özniteliklerde benzerlik: SMC ve Jaccard

Öznitelikler 0 ve 1'lerden oluşuyorsa (binary) farklı ölçüler kullanılır. Bunları anlatmak için önce bir olasılık tablosu (contingency table) kurulur (ekrandan, 00:25:00). Tablo, $i$ ve $j$ örneklerinin karşılıklı binary özniteliklerini karşılaştırır:

| | $j=0$ | $j=1$ |
|---|---|---|
| $i=0$ | $a$ | $b$ |
| $i=1$ | $c$ | $d$ |

- $a$: $i$ örneğinde 0, $j$ örneğinde 0 olan özniteliklerin sayısı (0-0 eşleşmesi).
- $b$: $i$ örneğinde 0, $j$ örneğinde 1 olan özniteliklerin sayısı.
- $c$: $i$ örneğinde 1, $j$ örneğinde 0 olan özniteliklerin sayısı.
- $d$: $i$ örneğinde 1, $j$ örneğinde 1 olan özniteliklerin sayısı (1-1 eşleşmesi).

**Simple Matching Coefficient (SMC):** ikili değişkenin simetrik olduğu durumlarda kullanılır. 0-0 ve 1-1 eşleşmelerinin toplamı, toplam öznitelik sayısına bölünür:

$$sim(i,j)=\frac{a+d}{a+b+c+d}$$

**Jaccard katsayısı:** ikili değişkenin asimetrik olduğu durumlarda kullanılır:

$$sim_{Jaccard}(i,j)=\frac{d}{b+c+d}$$

Jaccard'da en önemli eşleşme 1-1 eşleşmesidir; 0-0 eşleşmesi benzerlik olarak kabul edilmez. Kesrin paydasında $a$ hiç yoktur. Hoca bunu "evet" cevaplarıyla örnekler: iki kişinin de "evet" dediği bir öznitelik eşleşmede anlam taşır, ikisinin de "hayır" demiş olması ise bir anlam ifade etmeyebilir.

### 4.1 İnternetten gösterilen örnek

Hoca "Jaccard coefficient for binary attributes" aramasıyla bulduğu bir sitede iki binary vektör örneği gösterir. $x$ ve $y$ örnekleri 10'ar binary öznitelikten oluşur. Eşleşmeler sayıldığında:

- 0-0 eşleşmesi ($f_{00}$, yani $a$): 7
- 0-1 eşleşmesi ($b$): 2
- 1-0 eşleşmesi ($c$): 1
- 1-1 eşleşmesi ($d$): 0

SMC $=(a+d)/10=7/10=0.7$ olur. Jaccard $=d/(b+c+d)=0/3=0$ olur, çünkü hiç 1-1 eşleşmesi yoktur.

<!-- BELİRSİZ: Vektörlerin kendisi ekranda gösterildi, ama o ana ait kare yok; yalnız altyazıda söylenen eşleşme sayıları aktarıldı. -->

### 4.2 Slayttaki örnek

Slayttaki örnek (ekrandan, 00:35:00): $i=10011011$ ve $j=11000110$. Sekiz öznitelik vardır. Karşılıklı bitler sırayla (1,1), (0,1), (0,0), (1,0), (1,0), (0,1), (1,1), (1,0) olur. Sayınca:

- $a$ (0-0) $=1$
- $b$ (0-1) $=2$
- $c$ (1-0) $=3$
- $d$ (1-1) $=2$

SMC: $\dfrac{a+d}{a+b+c+d}=\dfrac{1+2}{8}=\dfrac{3}{8}$.

Jaccard: $\dfrac{d}{b+c+d}=\dfrac{2}{2+3+2}=\dfrac{2}{7}$.

Slaytta Jaccard için $2/8$ yazılıdır. Hoca bunun hata olduğunu, $a$ hariç tutulup $b+c+d$'ye oranlanması gerektiğini ve sonucun $2/7$ olduğunu söyler. Sayımlar python ile doğrulandı.

> **Hocanın vurgusu:** Farklı kaynaklarda bu tabloyu okurken dikkat edin. Bu derste 0-0 eşleşmesine $a$ dendi; ama internette bazı kaynaklar her şeyin tersini kullanır. Bu tür karışıklıklar olabilir.

## 5. K-means kümeleme algoritması

Hoca bu haftanın konusunun kısa olduğunu, çünkü K-means'in (K ortalama) kolay bir algoritma olduğunu söyler.

### 5.1 Tanım ve amaç

K-means $n$ nesneyi (örneği) $K$ parçaya bölmeyi amaçlar; $K<n$ olmalıdır. Slayta göre yöntem Expectation-Maximization (EM) algoritmasına çok benzer. EM, verinin birden fazla Gauss dağılımının toplamından oluştuğunu varsayar ve bunun üzerine kurulur; o da K-means gibi bir kümeleme algoritmasıdır. Hoca EM'i bu dersin sonunda ayrıca anlatır (Bölüm 10).

Elimizde $n$ örnek vardır ve bunlar $K$ adet örtüşmeyen (disjoint) $S_j$ kümesine bölünür. Bölme, kareler toplamı ölçütünü en küçük yapacak biçimde yapılır. Maliyet fonksiyonu (ekrandan, 00:40:00):

$$J=\sum_{j=1}^{K}\sum_{n\in S_j}\lVert x_n-\mu_j\rVert^2$$

Burada $x_n$ $n$. örneği, $\mu_j$ ise $S_j$ kümesinin merkezini (geometric centroid) gösterir. Hoca bunu tablete çizerek anlatır: diyelim üç küme $S_1$, $S_2$, $S_3$ var; birinde dört, birinde iki, birinde beş örnek bulunuyor. Her kümenin bir merkezi vardır: $\mu_1$, $\mu_2$, $\mu_3$. $S_1$ içindeki her örneğin $\mu_1$'e uzaklığı bulunur, karesi alınır ve toplanır; bu bütün kümeler için ($j=1$'den $K$'ya) yapılır. Amaç, örnekleri öyle kümelemektir ki örneklerin kendi küme merkezlerine uzaklıklarının kareleri toplamı en küçük olsun.

### 5.2 Akış şeması

Slayttaki akış şeması şu adımlardan oluşur (ekrandan, 00:45:00):

```text
Başla
  -> Küme sayısı K
  -> Merkezler (centroid)
  -> Nesnelerin merkezlere uzaklığı
  -> En küçük uzaklığa göre gruplama
  -> Hiçbir nesne grup değiştirmedi mi?
       evet  -> Bitir
       hayır -> "Merkezler" adımına dön
```

- **Küme sayısı:** önce $K$ seçilir. Örneğin müşteri segmentasyonunda müşteriler genelde altın, gümüş ve bronz diye 3 kümeye ya da 5 kümeye ayrılır. Başta seçilmiş bir küme sayısı olmalıdır.
- **Başlangıç merkezleri:** $K$ kadar başlangıç küme merkezi (initial cluster centroid) işaretlenir. Bunlar verinin dağıldığı uzayda rastgele seçilebilir ya da örneğin ilk üç örnek üç kümenin başlangıç merkezi yapılabilir.
- **Uzaklık ve gruplama:** bütün örneklerin merkezlere uzaklığı ölçülür, her örnek kendisine en yakın merkezin kümesine konur.
- **Merkez güncelleme:** kümelerin üyeleri belli olunca yeni merkezler bu üyeler üzerinden hesaplanır ve işlemler yeni merkezlerle tekrarlanır.
- **Durma:** bir iterasyondan diğerine geçerken hiçbir örnek bir kümeden başka bir kümeye geçmiyorsa algoritma sonlandırılır.

### 5.3 Adımlar ayrıntılı

1. $K$ değeri belirlenir: kaç küme oluşturulacağına karar verilir.
2. $K$ adet küme merkezi veriden seçilir. Slaytta "training samples" denir; hoca bu ifadenin çok anlamlı olmadığını, çünkü elimizde etiketli veri olmadığını, yalnız bir veri seti olduğunu belirtir. Merkezler rastgele ya da sistematik seçilebilir. Merkezler veri içinden seçildiği için onların uzaklıklarını ayrıca hesaplamaya gerek yoktur; geriye kalan $n-K$ örneğin (remaining samples) merkezlere uzaklığı hesaplanır ve her örnek en yakın kümeye atanır. Ardından kümelerin merkezleri yeniden hesaplanır.
3. Her örnek sırayla alınır ve her küme merkezine uzaklığı hesaplanır. Örnek en yakın merkezin kümesinde değilse o kümeye geçirilir ve kümelerin merkezleri güncellenir.
4. Örneklerin kümeleri değişiyorsa işlemlere devam edilir; bir önceki iterasyonla aynı sonuç alınıyorsa, yani hiçbir örneğin kümesi değişmemişse işlem sonlandırılır. Alternatif olarak bir eşik değeri konabilir: merkezlere uzaklıkların toplamı belli bir eşiğin altına düşene kadar devam edilir.

Merkezi güncellemenin iki yolu vardır: her örnekten sonra güncellemek ya da bütün örneklerin hangi kümeye ait olduğu bulunduktan sonra yeni merkezi hesaplamak. Hoca genelde $n$ örneğin hepsinin uzaklıklarını hesapladıktan sonra merkezleri güncellediklerini ve bunun daha ideal yol olduğunu söyler.

## 6. Yedi örnekli K-means örneği

### 6.1 Veri ve başlangıç

Örnekte 7 örnek ve 2 öznitelik (Variable 1, Variable 2) vardır; veri $K=2$ kümeye ayrılacaktır (ekrandan, 00:50:00):

| Örnek | Variable 1 | Variable 2 |
|---|---|---|
| 1 | 1.0 | 1.0 |
| 2 | 1.5 | 2.0 |
| 3 | 3.0 | 4.0 |
| 4 | 5.0 | 7.0 |
| 5 | 3.5 | 5.0 |
| 6 | 4.5 | 5.0 |
| 7 | 3.5 | 4.5 |

Adım 1 (başlatma): iki küme merkezi rastgele seçilmiş olsun: $m_1=(1.0,1.0)$ (1. örnek) ve $m_2=(5.0,7.0)$ (4. örnek). Veri iki boyutlu olduğu için hoca noktaları düzlemde de çizer: $(1,1)$, $(1.5,2)$, $(3,4)$, $(5,7)$ ve diğerleri.

### 6.2 Birinci iterasyon

Bütün örneklerin iki merkeze Öklid uzaklıkları hesaplanır (ekrandan, 00:55:00):

| Örnek | Merkez 1'e | Merkez 2'ye | Küme |
|---|---|---|---|
| 1 | 0 | 7.21 | 1 |
| 2 | 1.12 | 6.10 | 1 |
| 3 | 3.61 | 3.61 | 1 (eşit) |
| 4 | 7.21 | 0 | 2 |
| 5 | 4.72 | 2.5 | 2 |
| 6 | 5.31 | 2.06 | 2 |
| 7 | 4.30 | 2.92 | 2 |

Örneğin 2. örnek için:

- $d(m_1,2)=\sqrt{(1.0-1.5)^2+(1.0-2.0)^2}=\sqrt{1.25}=1.12$
- $d(m_2,2)=\sqrt{(5.0-1.5)^2+(7.0-2.0)^2}=\sqrt{37.25}=6.10$

> **Ders sonrası not:** Hoca 2. örneğin ikinci merkeze uzaklığını önce "6.50", hesabı da "3.5'in karesi artı 6'nın karesi" diye okudu. Slayttaki ve doğru hesap $\sqrt{3.5^2+5^2}=6.10$'dur.

1. örnek 1. merkezin kendisidir, uzaklığı sıfırdır. 4. örnek de 2. merkezin kendisidir. 3. örnek iki merkeze eşit uzaklıktadır (3.61). Hoca böyle durumlarda kümelerden birinin seçilebileceğini, bunun hiç önemli olmadığını, çünkü iteratif yöntemin bir sonraki iterasyonda kendini toparlayacağını söyler; burada ilk bakılan küme 1. küme olduğu için 3. örnek 1. kümeye konmuştur. Böylece kümeler $\{1,2,3\}$ ve $\{4,5,6,7\}$ olur.

Yeni merkezler her kümedeki örneklerin $x$ ve $y$ koordinatlarının ortalamasıdır:

- $m_1=\left(\frac{1.0+1.5+3.0}{3},\frac{1.0+2.0+4.0}{3}\right)=(1.83,\,2.33)$
- $m_2=\left(\frac{5.0+3.5+4.5+3.5}{4},\frac{7.0+5.0+5.0+4.5}{4}\right)=(4.12,\,5.38)$

(Tam değerler $4.125$ ve $5.375$'tir.) Hoca yeni merkezleri çizimde işaretler: $m_1$ ve $m_2$ birinci iterasyondan ikinciye geçerken yer değiştirmiştir.

### 6.3 İkinci iterasyon

Yeni merkezlerle uzaklıklar yeniden hesaplanır (ekrandan, 01:00:00):

| Örnek | Merkez 1'e | Merkez 2'ye | Küme |
|---|---|---|---|
| 1 | 1.57 | 5.38 | 1 |
| 2 | 0.47 | 4.28 | 1 |
| 3 | 2.04 | 1.78 | 2 |
| 4 | 5.64 | 1.84 | 2 |
| 5 | 3.15 | 0.73 | 2 |
| 6 | 3.78 | 0.54 | 2 |
| 7 | 2.74 | 1.08 | 2 |

Önceki iterasyonda kararsız kalınan 3. örnek artık 2. merkeze daha yakındır ve 2. kümeye geçer. Yeni kümeler $\{1,2\}$ ve $\{3,4,5,6,7\}$ olur. Sonraki merkezler $m_1=(1.25,1.5)$ ve $m_2=(3.9,5.1)$'dir.

> **Ders sonrası not:** Python ile tam merkezler ($m_2=(4.125,5.375)$) kullanılınca bazı uzaklıklar son basamakta farklı çıkar (örneğin 3. örnek için $2.03$ ve 4. örnek için $1.85$). Slayttaki değerler yuvarlanmış merkezlerle hesaplanmış olmalı; atamalar değişmez.

### 6.4 Üçüncü iterasyon ve sonuç

Yeni merkezlerle yedi örneğin uzaklıkları tekrar hesaplanır. İlk iki örnek 1. kümede, diğer beş örnek 2. kümede kalır. Örnekler kümelerini değiştirmemiştir ("there is no change in the clusters"); merkezler sabitlenmiş ve iterasyon sonlanmıştır. Sonuçta 1. kümede iki, 2. kümede beş örnek vardır. 1. kümenin merkezi iki örneğin ortalaması, 2. kümenin merkezi beş örneğin ortalamasıdır. Bütün iterasyonlar python ile doğrulandı.

### 6.5 Aynı veri K=3 ile

Slayt aynı örneği $K=3$ ile de çözer (ekrandan, 01:20:00). Başlangıç merkezleri ilk üç örnektir: $m_1=(1.0,1.0)$, $m_2=(1.5,2.0)$, $m_3=(3.0,4.0)$.

Adım 1 uzaklık tablosu:

| Örnek | $m_1$ | $m_2$ | $m_3$ | Küme |
|---|---|---|---|---|
| 1 | 0 | 1.11 | 3.61 | 1 |
| 2 | 1.12 | 0 | 2.5 | 2 |
| 3 | 3.61 | 2.5 | 0 | 3 |
| 4 | 7.21 | 6.10 | 3.61 | 3 |
| 5 | 4.72 | 3.61 | 1.12 | 3 |
| 6 | 5.31 | 4.24 | 1.80 | 3 |
| 7 | 4.30 | 3.20 | 0.71 | 3 |

İlk üç örnek kendi merkezlerine en yakındır. 4-7 arası örnekler en küçük uzaklıkla 3. kümeye düşer. 1. ve 2. küme merkezleri değişmez; 3. kümenin artık beş üyesi vardır (3, 4, 5, 6, 7) ve bunların ortalaması yeni merkez olur: $m_3=(3.9,5.1)$.

Adım 2 uzaklık tablosu ($m_1=(1.0,1.0)$, $m_2=(1.5,2.0)$, $m_3=(3.9,5.1)$):

| Örnek | $m_1$ | $m_2$ | $m_3$ | Küme |
|---|---|---|---|---|
| 1 | 0 | 1.11 | 5.02 | 1 |
| 2 | 1.12 | 0 | 3.92 | 2 |
| 3 | 3.61 | 2.5 | 1.42 | 3 |
| 4 | 7.21 | 6.10 | 2.20 | 3 |
| 5 | 4.72 | 3.61 | 0.41 | 3 |
| 6 | 5.31 | 4.24 | 0.61 | 3 |
| 7 | 4.30 | 3.20 | 0.72 | 3 |

1. örnek 1. kümede, 2. örnek 2. kümede, 3-7 arası örnekler 3. kümede kalır; merkezler değişmez ve algoritma durur.

> **Ders sonrası not:** Slaytta 1. örneğin $m_2$'ye uzaklığı 1.11, 2. örneğin $m_1$'e uzaklığı 1.12 yazılı. İkisi de aynı uzaklıktır: $\sqrt{0.5^2+1^2}=1.118\approx1.12$.

## 7. İlaç örneği: uzaklık ve grup matrisleri

Hoca bir başka örneği, K-means'i kodlamaya nasıl yaklaşılacağını göstermesi açısından güzel bulur (ekrandan, 01:25:00). Dört ilaç (A, B, C, D) iki öznitelikle verilir: ağırlık indeksi (weight index) ve pH. Koordinatlar: A $(1,1)$, B $(2,1)$, C $(4,3)$, D $(5,4)$.

**Başlatma:** ilk iki örnek merkez alınır: $c_1=A=(1,1)$, $c_2=B=(2,1)$. Grafikte bunlar yıldızla işaretlenmiştir.

**Uzaklık matrisi $D^0$:** Öklid uzaklığıyla iterasyon 0'daki uzaklıklar bir matriste gösterilir. Birinci satır 1. merkeze, ikinci satır 2. merkeze uzaklıklardır. Matris $2\times4$'tür: 2 küme sayısını, 4 örnek sayısını gösterir. Değerler (python ile hesaplandı, ara adım eklendi):

$$D^0=\begin{bmatrix}0 & 1 & 3.61 & 5\\ 1 & 0 & 2.83 & 4.24\end{bmatrix}$$

Her sütunda en küçük değere bakılır: A 1. kümeye, B 2. kümeye, C ve D de 2. kümeye daha yakındır.

**Grup matrisi $G^0$:** her örneğin hangi kümenin elemanı olduğunu gösterir; örnek o gruba atanmışsa ilgili göz 1, değilse 0'dır:

$$G^0=\begin{bmatrix}1 & 0 & 0 & 0\\ 0 & 1 & 1 & 1\end{bmatrix}\quad(\text{sütunlar } A,B,C,D)$$

Hoca bu matrisin kodlamaya yardımcı olduğunu söyler: yeni merkezler bu matris ve örneklerin koordinatları kullanılarak hesaplanır.

**Birinci iterasyon:** yeni merkezler $c_1=(1,1)$ ve $c_2=\left(\frac{2+4+5}{3},\frac{1+3+4}{3}\right)=(3.67,\,2.67)$'dir (ara adım eklendi). Bunlarla $D^1$ uzaklık matrisi kurulur ve her sütunda en küçük değere bakılır. Sonuç grup matrisi:

$$G^1=\begin{bmatrix}1 & 1 & 0 & 0\\ 0 & 0 & 1 & 1\end{bmatrix}$$

Yani A ve B 1. gruba, C ve D 2. gruba aittir. Bu gruplarla yeni ortalamalar hesaplanır: $c_1=(1.5,\,1)$, $c_2=(4.5,\,3.5)$ (python ile hesaplandı).

**Durma:** bir iterasyon daha çalıştırıldığında örnekler yer değiştirmez; $G^2=G^1$ olduğu için iterasyon sonlandırılır.

<!-- BELİRSİZ: Altyazıda G1 matrisinin değerleri bozuk okunuyor ("1, 0, 1, 0, 0, 1, 0, 1"); D1 ve G1 slaydına ait kare yok. Yukarıdaki D0, D1 sonrası merkezler ve G1 python ile hesaplandı. -->

## 8. K-means'in zayıf yönleri

Slayttaki zayıf yönler (ekrandan, 01:30:00):

1. **Veri sayısı azsa başlangıç gruplaması kümeyi belirgin biçimde belirler.** Başlangıç merkezleri rastgele seçildiği için hangi noktaların seçildiği nihai küme dağılımını değiştirebilir. Hoca bunun genelde az örnek olduğunda karşılaşılan bir sorun olduğunu, çok örnek varsa yine ortak bir kümelenme yapısının çıktığını söyler.
2. **Küme sayısı $K$ önceden belirlenmelidir.** Problemi tanımıyorsanız veriyi kaç kümeye ayıracağınızı bilemeyebilirsiniz. Müşteri segmentasyonu gibi bir alanda "3 kümeye böleceğim" denebilir, ama her uygulamada karar vermek kolay değildir. $K$'yı seçmek için değerlendirme ölçütleri kullanılır: kümelerin saflık derecesi ya da Partition Index (PI) hesabı gibi. Algoritma farklı $K$ değerleri için (2, 3, 4...) çalıştırılır, oluşan her küme yapısı için Partition Index hesaplanır ve bunlara göre seçim yapılır. Slayta göre sonuçlar başlangıçtaki rastgele atamalara bağlı olduğu için her çalıştırmada aynı sonuç alınmaz.
3. **Gerçek kümeyi hiçbir zaman bilemeyiz.** Aynı veri farklı sırayla verilirse, veri azsa farklı kümeler çıkabilir. Etiketsiz veriyle çalışıldığı için neyin doğru, neyin yanlış yapıldığına karar vermek kolay değildir.
4. **Başlangıç koşullarına duyarlıdır.** Farklı başlangıç koşulları farklı kümeler üretebilir; algoritma yerel optimuma (local optimum) takılabilir.

Bütün bu dezavantajlara rağmen K-means, makine öğrenmesinde ve pek çok alanda veriyi kümelemek için yaygın kullanılır. Slaytta örüntü tanıma, yapay zekâ, görüntü işleme ve bilgisayarlı görü gibi alanlar sayılmıştır.

## 9. Etiketsiz veride başarı ölçümü ve Weka uygulaması

### 9.1 Soru-cevap

**Soru:** Etiketsiz veri üzerinde çalıştığımız için K-means ile kümelediğimiz veri setinde sistemin başarısını nasıl ölçebiliriz?

**Cevap:** Yöntemlerin başarısı genelde etiketli veriler üzerinden ölçülür (UCI veri havuzundaki veri setleri gibi). Etiket bilgisi kümeleme bitene kadar saklı tutulur; K-means zaten sınıf bilgisine hiç ihtiyaç duymaz. Kümeleme tamamlandıktan sonra oluşan kümeler sınıf etiketleriyle karşılaştırılır ve ne kadarının doğru, ne kadarının yanlış kümelendiği görülür.

**Soru:** Gerçekten etiketimiz yoksa?

**Cevap:** Yöntemin başarısı zaten başka veri setleriyle kıyaslanarak bilinir. Etiket yoksa yöntemin işe yarayıp yaramadığı konusunda bir değerlendirme yapılamaz, ama oluşan kümeler doğru varsayılarak onlara etiket atanabilir.

**Soru:** Bu durumda F-skor, doğruluk (accuracy) ya da saflık (purity) gibi ölçütler kullanılabilir mi?

**Cevap:** Hayır, sınıf etiketi olmadığı için bunlar hesaplanamaz. Yalnız küme merkezlerine uzaklıktan hesaplanan maliyet (cost) bir ölçü olarak kullanılabilir.

### 9.2 Weka ile K-means

Weka, Yeni Zelanda'daki Waikato Üniversitesi'nde Java ile geliştirilmiş, açık kaynak kodlu bir veri madenciliği aracıdır. Kurulum klasöründeki data klasöründe UCI veri havuzundan veri setleri bulunur: breast cancer, diabetes, glass, iris gibi.

Hoca Iris veri setini açar. Iris'te 150 örnek ve 5 sütun (4 öznitelik + sınıf) vardır. Weka her özniteliğin en küçük, en büyük, ortalama ve standart sapma değerlerini gösterir. Sınıf dağılımında 3 sınıf ve her sınıfta 50 örnek vardır: koyu mavi Iris setosa, kırmızı Iris versicolor, turkuaz Iris virginica. Öznitelik histogramlarında sınıflar aynı renklerle görünür. Örneğin sepal length 4.814'ten küçükse 16 örnek vardır ve hepsi setosa'dır. En ayırt edici öznitelik petal length'tir: 1 ile 2.18 arasında değer aldığında 50 örnek doğrudan ayrılır. Petal width de ayırt edici özniteliklerdendir.

Cluster sekmesinde Simple K-means seçilir. "Use training set" seçeneği burada anlamlı değildir; "Classes to clusters evaluation" işaretlenir. Bu seçenek, K-means kümeleri oluşturduktan sonra sınıf etiketlerine bakıp ne kadarının doğru, ne kadarının yanlış kümelendiğini gösterir. Simple K-means'in ayarlarında başlatma yöntemi rastgele, uzaklık fonksiyonu Öklid, en fazla iterasyon 500'dür (ekrandan, 01:40:00). Küme sayısının varsayılanı 2'dir; Iris 3 sınıflı olduğu için 3 yapılır.

Çalıştırınca Weka bir sınıf-küme karışıklık matrisi üretir. Bunu yapabilmesinin nedeni etiketlerin elde olmasıdır; etiket yalnız kümelerin doğruluğunu görmek için kümeleme bittikten sonra açılır. Sonuç:

- Küme 0: 61 örnek; 47'si versicolor. Çoğunluk versicolor olduğu için bu kümeye versicolor etiketi verilir.
- Küme 1: 50 örnek; hepsi setosa. Yanlış kümelenmiş örnek yok.
- Küme 2: 39 örnek; 36'sı virginica, 3'ü versicolor. Kümeye virginica etiketi verilir.

Yanlış kümelenen örnek sayısı $14+3=17$'dir. Oran $17/150\approx\%11.3$'tür; hoca hata oranını %11 diye okur.

**Soru:** Parametreler arasında en fazla iterasyon sayısı var, 500 olarak ayarlanmış. Bunun bir önemi var mı?

**Cevap:** Durma koşulu üç şekilde verilebilir: iterasyon sayısı (ama bu bazen boş yere fazla çalıştırmak demektir), elemanların kümeler arasında yer değiştirmemesi, ya da merkezlere olan uzaklıklar üzerinden tanımlanan bir eşik.

### 9.3 Weka ile EM

Ders sonunda hoca aynı veride EM algoritmasını da çalıştırır (ekrandan, 02:05:00). EM, Weka'da kümeleme için varsayılan gelen algoritmadır. Küme sayısı parametresi varsayılan olarak $-1$'dir (hoca bunun küme sayısını kendisinin bulması anlamına gelip gelmediğini sorar); 3 verilir. "Classes to clusters" sonucu:

| | Küme 0 | Küme 1 | Küme 2 |
|---|---|---|---|
| Iris-setosa | 0 | 50 | 0 |
| Iris-versicolor | 50 | 0 | 0 |
| Iris-virginica | 14 | 0 | 36 |

Küme 0 versicolor, küme 1 setosa, küme 2 virginica olarak etiketlenir. Yanlış kümelenen örnek sayısı 14, oran %9,33'tür. K-means'te versicolor kümesinde 47 doğru örnek vardı, burada 50; hata oranı %11'den %9'a düşmüştür. EM'in başarısı bu veride daha yüksektir.

## 10. Expectation-Maximization (EM) algoritması

Hoca K-means ve EM'i anlatan bir doküman üzerinden ilerler (ekrandan, 01:45:00). Önce dokümanın dilini ve notasyonunu tanıtır.

### 10.1 Temsilci tabanlı kümeleme ve SSE

$d$ boyutlu uzayda $n$ noktalık bir veri seti ve bulunacak küme sayısı $k$ verilsin. Amaç noktaları $k$ gruba bölmektir; bu bölmeye kümeleme denir ve kümeler $C=\{C_1,\dots,C_k\}$ ile gösterilir. Her kümenin bir temsilcisi vardır; yaygın temsilci kümenin ortalama noktası, yani merkezidir (centroid) ve $\mu_i$ ile gösterilir. Kümelemenin iyiliği, noktaların merkezlerinden sapmalarının karelerine dayalı SSE skoruyla ölçülür:

$$SSE(C)=\sum_{i=1}^{k}\sum_{j=1}^{|C_i|}(x_j-\mu_i)^2,\qquad \mu_i=\frac{1}{|C_i|}\sum_{j=1}^{|C_i|}x_j$$

İlk toplam $k$ küme üzerinden, ikinci toplam $C_i$ kümesinin eleman sayısı $|C_i|$ (kümenin kardinalitesi) kadar alınır. Amaç SSE'yi en küçük yapan kümelemeyi bulmaktır: $C^*=\arg\min\{SSE(C)\}$.

### 10.2 Dokümandaki K-means özeti

Dokümanda K-means şöyle yazılır (ekrandan, 01:50:00):

1. $k$ merkez rastgele başlatılır: $\mu_1,\mu_2,\dots,\mu_k$.
2. Küme atama adımı: her $x_j$ için bütün $i\in[1,k]$ merkezlere uzaklık $\delta(x_j,\mu_i)$ hesaplanır; $x_j$ en yakın merkezin kümesine atanır: $C_i^*=\arg\min_i\{\delta(x_j,\mu_i)\}$.
3. Merkezler yeniden hesaplanır: $\mu_i'=\frac{1}{|C_i|}\sum_{x_j\in C_i}x_j$.
4. Yakınsama koşulu: $\sum_i|\mu_i'-\mu_i|<\epsilon$ ise durulur, değilse 2. adıma dönülür. Bütün merkezlerin yer değiştirme miktarlarının toplamı belli bir $\epsilon$ değerinden küçükse durulabilir; bu, üyeliklerin değişmemesine alternatif bir durma koşuludur.

### 10.3 Sert atama ve yumuşak atama

K-means'te bir nokta yalnız bir kümeye ait olabilir; buna sert kümeleme ya da sert atama (hard assignment) denir. EM ise her noktanın her kümeye belli bir olasılıkla ait olmasına izin verir; buna yumuşak atama (soft assignment) denir.

Hoca bunu düzlemde çizerek anlatır. K-means "bu küme ayrı, bu küme ayrı" der ve örnekleri merkezlere uzaklıklarıyla ilişkilendirir. EM ise her kümenin bir dağılım olduğunu (burada normal dağılım) varsayar. Bir örneğin ikinci kümeye ait olma olasılığı daha yüksek olabilir, ama düşük de olsa diğer kümenin de elemanıdır. İç içe geçmiş iki dağılımda sert atama belli bir yerden keser; EM ise her örneğin bütün kümelerin belli bir olasılıkla elemanı olduğunu söyler.

### 10.4 Tek boyutta EM

Dokümandaki tek boyutlu anlatımda veri $k=2$ normal dağılımın karışımından üretilmiş sayılır: $f(x\mid\mu_1,\sigma_1^2)$ ve $f(x\mid\mu_2,\sigma_2^2)$ (ekrandan, 01:55:00). Bu iki dağılım bulunmak istenen iki kümedir. Yalnız karışımdan üretilmiş noktalar görülür; küme parametreleri $\mu_1,\sigma_1^2$ ve $\mu_2,\sigma_2^2$ bilinmez. Amaç bunları EM ile kestirmektir. Üç adım vardır:

**Başlatma (initialization):** her $C_i$ kümesi için ($i=1,\dots,k$) $\mu_i$ ve $\sigma_i^2$ rastgele başlatılır, ayrıca $P(C_i)=\frac{1}{k}$ alınır. Yani her kümenin olma olasılığı başta eşittir.

**Beklenti adımı (expectation step):** her nokta $x_j$ ve her küme $C_i$ için olabilirlik $P(x_j\mid C_i)$ hesaplanır. Her küme normal dağıldığı için:

$$P(x_j\mid C_i)=f(x_j\mid\mu_i,\sigma_i^2)=\frac{1}{\sqrt{2\pi}\,\sigma_i}\,e^{-\frac{(x_j-\mu_i)^2}{2\sigma_i^2}}$$

Hoca bunu çizimle anlatır: x ekseninde bir $x_j$ noktası ve iki dağılım vardır. $C_1$ ve $C_2$'nin $\mu$ ve $\sigma$ parametreleri bilindiği için normal dağılım formülünde yerine yazılarak $x_j$'nin her dağılımdaki olasılığı bulunur. Sonra Bayes teoremiyle $x_j$'nin $C_i$ kümesine ait olma olasılığı hesaplanır (ekrandan, 02:00:00):

$$P(C_i\mid x_j)=\frac{f(x_j\mid\mu_i,\sigma_i^2)\cdot P(C_i)}{\sum_{a=1}^{k}f(x_j\mid\mu_a,\sigma_a^2)\cdot P(C_a)}$$

**Maksimizasyon adımı (maximization step):** sonsal olasılıklar $P(C_i\mid x_j)$ bilindiğine göre küme parametreleri yeniden kestirilir. Kolaylık için $w_i(x_j)=P(C_i\mid x_j)$, noktanın $C_i$ kümesi için ağırlığı olarak tanımlanır. Çizimde $x_j$ noktasının $C_1$'e ait olma olasılığı $C_1$ dağılımını kestiği nokta, $C_2$'ye ait olma olasılığı da $C_2$ dağılımını kestiği noktadır. Yeni merkez, veri setindeki bütün noktaların ($j=1$'den $n$'ye) bu ağırlıklarla ağırlıklandırılmış ortalamasıdır (weighted mean):

$$\mu_i'=\frac{\sum_{j=1}^{n}w_i(x_j)\,x_j}{\sum_{j=1}^{n}w_i(x_j)}$$

Varyans da aynı biçimde ağırlıklı olarak hesaplanır:

$$\sigma_i'^2=\frac{\sum_{j=1}^{n}w_i(x_j)(x_j-\mu_i)^2}{\sum_{j=1}^{n}w_i(x_j)}$$

Normal dağılım için iki parametre gerektiğinden her kümenin yeni ortalaması ve yeni standart sapması böyle bulunur. Dokümanda ayrıca $P'(C_i)$, toplam ağırlığın o kümeye düşen payı olarak yeniden hesaplanır.

> **Ek bilgi (derste anlatılmadı):** Beklenti ve maksimizasyon adımları, parametreler artık belirgin biçimde değişmeyene kadar dönüşümlü tekrarlanır. K-means, her noktanın ağırlığının yalnız en yakın kümede 1, diğerlerinde 0 olduğu özel bir durum gibi düşünülebilir.

Özetle K-means sert üyelik kullanır, 0-1 çalışır; EM ise veri setindeki bütün noktaların her kümenin belli bir olasılıkla elemanı olduğunu söyleyerek işlem yapar. Hoca başarılarına bakıldığında EM'in sert K-means'e göre daha başarılı olduğunu söyler; Weka'daki Iris karşılaştırması da bunu gösterir (Bölüm 9.3).

> **Hocanın vurgusu:** EM'in matematiği çok güzeldir; keskin üyelik yerine yumuşak üyelik kullanır. Bu matematik farklı alanlarda farklı amaçlarla kullanılabilir. Bu tür matematiksel ifadeleri iyi analiz edip okuyabilmek akademik açıdan çok önemlidir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00): $i=10011011$ ve $j=11000110$ örnekleri için verilen binary özelliklere göre $i$ ve $j$ örneklerinin birbirine benzerliğini SMC ve Jaccard katsayısıyla bulun.

> **Çözüm:** Karşılıklı bitler sayılınca $a=1$, $b=2$, $c=3$, $d=2$. $Sim_{SMC}(i,j)=\frac{a+d}{a+b+c+d}=\frac{3}{8}$. $Sim_{Jaccard}(i,j)=\frac{d}{b+c+d}=\frac{2}{7}$. (Slayttaki $2/8$ hatalıdır; hoca $2/7$ olarak düzeltti.)

**Soru 2** (derste sözlü, 00:30:12): 10 binary öznitelikli iki örnekte 0-0 eşleşmesi 7, 0-1 eşleşmesi 2, 1-0 eşleşmesi 1, 1-1 eşleşmesi 0 ise SMC ve Jaccard nedir?

> **Çözüm:** SMC $=(7+0)/10=0.7$. Jaccard $=0/(2+1+0)=0$.

**Soru 3** (ekrandan, 00:50:00): Tablodaki 7 örneği (1 $(1.0,1.0)$, 2 $(1.5,2.0)$, 3 $(3.0,4.0)$, 4 $(5.0,7.0)$, 5 $(3.5,5.0)$, 6 $(4.5,5.0)$, 7 $(3.5,4.5)$) başlangıç merkezleri $m_1=(1.0,1.0)$ ve $m_2=(5.0,7.0)$ olmak üzere K-means ile $K=2$ kümeye ayırın.

> **Çözüm:** 1. iterasyon: kümeler $\{1,2,3\}$, $\{4,5,6,7\}$; merkezler $(1.83,2.33)$, $(4.12,5.38)$. 2. iterasyon: kümeler $\{1,2\}$, $\{3,4,5,6,7\}$; merkezler $(1.25,1.5)$, $(3.9,5.1)$. 3. iterasyonda değişiklik yok, algoritma durur. Ayrıntı Bölüm 6'da.

**Soru 4** (ekrandan, 01:20:00): Aynı veri $K=3$ ile, ilk üç örnek başlangıç merkezi alınarak kümelenirse sonuç ne olur?

> **Çözüm:** 1. adımda 1. örnek 1. kümede, 2. örnek 2. kümede, 3-7 arası örnekler 3. kümede toplanır; $m_3=(3.9,5.1)$ olur. 2. adımda atamalar değişmez; kümeler $\{1\}$, $\{2\}$, $\{3,4,5,6,7\}$.

**Soru 5** (ekrandan, 01:25:00): A $(1,1)$, B $(2,1)$, C $(4,3)$, D $(5,4)$ ilaçları ilk iki örnek merkez alınarak K-means ile iki gruba ayrılırsa $G^0$ ve son grup matrisi ne olur?

> **Çözüm:** $G^0=\begin{bmatrix}1&0&0&0\\0&1&1&1\end{bmatrix}$. Yeni merkezler $(1,1)$ ve $(3.67,2.67)$ ile $G^1=\begin{bmatrix}1&1&0&0\\0&0&1&1\end{bmatrix}$ bulunur; merkezler $(1.5,1)$ ve $(4.5,3.5)$ olur ve $G^2=G^1$ olduğu için durulur. (Ara değerler python ile hesaplandı.)

**Soru 6** (derste sözlü, 01:31:47): Etiketsiz veri üzerinde çalıştığımıza göre K-means ile kümelediğimiz veri setinde sistemin başarısını nasıl ölçebiliriz?

> **Çözüm:** Etiketli bir veri setinde etiket kümeleme bitene kadar saklanır, sonra kümeler sınıf etiketleriyle karşılaştırılır (Weka'da "Classes to clusters evaluation"). Hiç etiket yoksa doğruluk, F-skor ya da saflık hesaplanamaz; yalnız merkezlere uzaklıktan hesaplanan maliyet (SSE) bir ölçü olarak kullanılabilir.

**Soru 7** (derste sözlü, 02:04:20): Weka'da Iris verisi $K=3$ ile kümelendiğinde EM sonucu K-means'e göre nasıldır? Kaç örnek yanlış kümelenmiştir?

> **Çözüm:** K-means 17 örneği yanlış kümeledi (yaklaşık %11). EM 14 örneği yanlış kümeledi (%9,33) (ekrandan, 02:05:00). EM'in hata oranı daha düşüktür.

## Dersin Toparlaması

Bu derste eğiticisiz öğrenmeye, yani kümelemeye geçildi. Kümelemenin etiket istememesi en büyük avantajıdır. Yöntemler hiyerarşik ve bölümleyici olarak ikiye ayrılır. Kümeleme uzaklık ölçmeye dayandığı için Öklid, Manhattan, Minkowski, maksimum norm, Mahalanobis, kosinüs ve Hamming ölçüleri ile bir uzaklık ölçüsünün sağlaması gereken özellikler gözden geçirildi. Binary özniteliklerde olasılık tablosu üzerinden SMC ve Jaccard katsayıları tanımlandı; Jaccard'ın 0-0 eşleşmesini dikkate almadığı vurgulandı.

Ardından K-means'in amacı (kümelerin içindeki kareler toplamını en küçük yapmak), akışı ve adımları anlatıldı, iki ayrı sayısal örnekle iterasyonlar adım adım izlendi ve algoritmanın zayıf yönleri tartışıldı. Weka'da Iris verisiyle kümeleme sonuçlarının etiketlerle nasıl değerlendirildiği gösterildi. Son olarak EM algoritması tanıtıldı: K-means'in sert atamasının yerine, her noktanın her kümeye bir olasılıkla ait olduğu yumuşak atama kullanılır ve Iris verisinde EM, K-means'ten daha düşük hata verdi. Bir sonraki derste hiyerarşik kümeleme yöntemleri işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
