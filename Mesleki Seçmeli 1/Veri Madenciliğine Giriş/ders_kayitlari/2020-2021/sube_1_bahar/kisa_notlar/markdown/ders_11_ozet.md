# Ders 11 Çalışma Özeti: Kümelemeye Giriş, Uzaklık ve Benzerlik Ölçüleri, K-Means ve EM Algoritması

## Genel Konular

- Kümeleme (clustering) ve eğiticisiz öğrenme
  - Kümeleme, sınıf etiketi olmayan veriyi benzerliğe göre gruplar; etiketli veriye ihtiyaç duymaz.
  - Kullanım alanları: e-postaları gruplama (spam, iş, özel), müşteri alışveriş örüntüleri ve müşteri segmentasyonu, görüntü işlemede bölge tespiti.
  - En büyük avantajı etiket istememesidir; veriyi alan uzmanına etiketletmek çok maliyetlidir.
- Kümeleme yöntemlerinin türleri (ekrandan, 00:15:00)
  - Hiyerarşik algoritmalar: daha önce kurulan kümelerden yola çıkarak ardışık kümeler bulur.
    - Agglomerative (aşağıdan yukarı): her eleman ayrı küme olarak başlar, kümeler birleştirilerek büyür.
    - Divisive (yukarıdan aşağı): bütün küme ile başlar, giderek küçük kümelere bölünür.
  - Bölümleyici (partitional) kümeleme: bütün kümeleri bir seferde belirler, ama kendi içinde iteratiftir.
    - Örnekler: K-means ve türevleri, Fuzzy c-means, QT kümeleme, Self-Organizing Feature Maps (SOFM).
- Uzaklık ölçüleri (ekrandan, 00:20:00)
  - Öklid (L2): $d(x,y)=\sqrt{\sum_{i=1}^{p}(x_i-y_i)^2}$
  - Manhattan / city-block (L1): $d(x,y)=\sum_{i=1}^{p}|x_i-y_i|$
  - Minkowski: Öklid ve Manhattan'ın genellemesi.
  - Maksimum norm: $d(x,y)=\max_{1\le i\le p}|x_i-y_i|$
  - Mahalanobis: değişkenlerdeki farklı ölçekleri ve korelasyonları düzeltir; ortalama ve standart sapma ile bir normalizasyon yapar.
  - İç çarpım uzayı (kosinüs): iki örnek iki vektör gibi düşünülür, aradaki açı benzerlik ölçüsü olur.
  - Hamming uzaklığı: bir elemanı diğerine çevirmek için gereken en az yer değiştirme sayısı; kategorik özniteliklerde kullanılır.
- Uzaklık ölçüsünün özellikleri
  - Negatif olamaz; bir örneğin kendine uzaklığı sıfırdır; simetriktir ($d(i,j)=d(j,i)$); üçgen eşitsizliğini sağlar ($d(i,j)\le d(i,k)+d(k,j)$).
- Binary özniteliklerde benzerlik (ekrandan, 00:25:00)
  - Olasılık tablosu (contingency table): $a$ = 0-0, $b$ = 0-1, $c$ = 1-0, $d$ = 1-1 eşleşme sayısı ($i$ örneği önce, $j$ örneği sonra).
  - Simple Matching Coefficient (SMC): $sim(i,j)=\dfrac{a+d}{a+b+c+d}$; ikili değişken simetrikse kullanılır.
  - Jaccard katsayısı: $sim_{J}(i,j)=\dfrac{d}{b+c+d}$; ikili değişken asimetrikse kullanılır, 0-0 eşleşmesi hesaba katılmaz.
- K-means kümeleme
  - $n$ örneği $K<n$ adet örtüşmeyen kümeye ($S_j$) böler.
  - Amaç, örneklerin kendi küme merkezlerine uzaklıklarının kareleri toplamını en küçük yapmaktır: $J=\sum_{j=1}^{K}\sum_{n\in S_j}\lVert x_n-\mu_j\rVert^2$.
  - Adımlar: $K$ seçilir, başlangıç merkezleri seçilir, her örnek en yakın merkeze atanır, merkezler yeniden hesaplanır, hiçbir örnek küme değiştirmeyene kadar tekrarlanır.
- K-means'in zayıf yönleri (ekrandan, 01:30:00)
  - Az veride başlangıç gruplaması sonucu belirgin biçimde etkiler.
  - $K$ önceden belirlenmelidir.
  - Gerçek kümeyi hiçbir zaman bilemeyiz; az veride sıra değişince farklı kümeler çıkabilir.
  - Başlangıç koşullarına duyarlıdır; yerel optimuma takılabilir.
- Weka ile kümeleme uygulaması (Iris veri seti)
  - Simple K-means ile $K=3$: 17 örnek yanlış kümelendi (yaklaşık %11).
  - EM ile $K=3$: 14 örnek yanlış kümelendi (%9,33) (ekrandan, 02:05:00).
- Expectation-Maximization (EM) algoritması
  - K-means "sert atama" (hard assignment) yapar: her nokta yalnız bir kümeye aittir.
  - EM "yumuşak atama" (soft assignment) yapar: her nokta her kümeye belli bir olasılıkla aittir.
  - Veri, $k$ normal dağılımın karışımı varsayılır; başlatma, beklenti (E) ve maksimizasyon (M) adımları vardır.

## Hocanın Özellikle Vurguladığı Kısımlar

- K-means temel yöntemdir
  - K-means anlaşıldığında Fuzzy c-means ve Self-Organizing Feature Map gibi yöntemler onun üzerine kolayca kurulur.
- Jaccard formülünde $a$ yoktur
  - Paydada yalnız $b+c+d$ bulunur; slayttaki örnekte Jaccard için yazılan $2/8$ hatalıdır, doğrusu $2/7$'dir.
  - Kaynaklarda 0-0 ve 1-1 eşleşmelerinin harf atamaları ters verilebilir; tablo okunurken dikkat edilmelidir.
- Mahalanobis uzaklığı
  - Ölçek ve korelasyon farklarını düzelttiği için iyi bir uzaklık ölçüsü olarak önerildi.
- Merkez güncelleme zamanı
  - Merkez her örnekten sonra ya da bütün örnekler atandıktan sonra güncellenebilir; hoca ikincisini daha ideal buluyor.
- Durma koşulları
  - Küme üyelikleri değişmeyince durmak, merkezlerin yer değiştirme toplamı bir eşiğin altına inince durmak ya da en fazla iterasyon sayısı vermek.
- Etiketsiz veride başarı ölçümü
  - Başarı genelde etiketli veri setinde, etiket kümeleme bitene kadar saklanarak ölçülür. Gerçekten etiket yoksa doğruluk, F-skor ya da saflık hesaplanamaz; ancak merkezlere uzaklık maliyeti (SSE) bir ölçü olarak kullanılabilir.
- EM'in matematiği
  - Hoca EM'in Bayes teoremini kullanan matematiğini çok güzel buluyor ve bu tür matematiksel ifadeleri okuyup analiz edebilmeyi akademik açıdan önemli sayıyor.

## Kısa Tekrar Notları

- Kümeleme etiketsiz veriyle çalışan eğiticisiz öğrenmedir.
- Hiyerarşik (agglomerative, divisive) ve bölümleyici (K-means vb.) yöntemler vardır.
- Öklid = karelerin toplamının kökü; Manhattan = mutlak farkların toplamı; maksimum norm = en büyük mutlak fark.
- Uzaklık: negatif değil, $d(i,i)=0$, simetrik, üçgen eşitsizliği.
- SMC $=(a+d)/(a+b+c+d)$; Jaccard $=d/(b+c+d)$.
- Örnek: $i=10011011$, $j=11000110$ için $a=1,b=2,c=3,d=2$; SMC $=3/8$, Jaccard $=2/7$.
- K-means: $K$ seç, merkez başlat, en yakın merkeze ata, ortalamayla merkezi güncelle, üyelik değişmeyene kadar tekrarla.
- Eşit uzaklıkta kalan örnek herhangi bir kümeye atanabilir; sonraki iterasyonlar düzeltir.
- 7 örneklik K=2 örneğinin sonucu: $\{1,2\}$ ve $\{3,4,5,6,7\}$, merkezler $(1.25,1.5)$ ve $(3.9,5.1)$.
- K-means sert atama, EM yumuşak atama yapar; EM yeni merkezi olasılıklarla ağırlıklı ortalama olarak bulur.

## Detaylı Açıklamalar

- **Uzaklık ve benzerlik.** K-means'in temeli mesafe ölçmektir. Sayısal özniteliklerde Öklid (L2), Manhattan (L1) ya da Minkowski uzaklığı kullanılır. Maksimum norm, her öznitelikteki mutlak farkların en büyüğünü alır; hoca bunu pek kullanmadığını söyledi. Mahalanobis uzaklığı her değişkenin ortalama ve standart sapmasını bildiği için ölçek ve korelasyon etkilerini düzeltir. Kosinüs benzerliğinde iki vektör arasındaki açı $\alpha$ küçüldükçe vektörler aynı doğrultuya yaklaşır ve daha benzer sayılır: $\cos 0^\circ=1$ en büyük benzerlik, $\cos 90^\circ=0$ benzerlik yok, $\cos 180^\circ=-1$; değer $-1$ ile $+1$ arasındadır.
- **Binary benzerlik örneği (ekrandan, 00:35:00).** $i=10011011$ ve $j=11000110$ örneklerinde karşılıklı bitler sayılınca $a=1$ (0-0), $b=2$ (0-1), $c=3$ (1-0), $d=2$ (1-1) bulunur. SMC $=(1+2)/8=3/8$. Jaccard $=2/(2+3+2)=2/7$. Slayttaki $2/8$ değeri hatalıdır; hoca bunu derste düzeltti. Hocanın internetten gösterdiği 10 öznitelikli bir başka örnekte 0-0 eşleşmesi 7, 0-1 eşleşmesi 2, 1-0 eşleşmesi 1, 1-1 eşleşmesi 0 idi; SMC $=7/10=0.7$, Jaccard $=0/3=0$ olur.
- **K-means'in akışı (ekrandan, 00:45:00).** Akış şemasında sıra şudur: küme sayısı $K$ seçilir, merkezler belirlenir, nesnelerin merkezlere uzaklığı hesaplanır, en kısa uzaklığa göre gruplanır, "hiçbir nesne grup değiştirmedi mi?" sorusunun cevabı evetse biter, hayırsa merkez adımına dönülür. $K$ çoğu zaman probleme göre seçilir; örneğin müşteri segmentasyonunda altın, gümüş, bronz gibi 3 küme. Başlangıç merkezleri veriden rastgele ya da sistematik (örneğin ilk $K$ örnek) seçilebilir. Merkezler veriden seçildiği için kalan $n-K$ örneğin uzaklığı hesaplanır.
- **Yedi örneklik K=2 örneği (ekrandan, 00:50:00, 00:55:00, 01:00:00).** Veriler: 1 $(1.0,1.0)$, 2 $(1.5,2.0)$, 3 $(3.0,4.0)$, 4 $(5.0,7.0)$, 5 $(3.5,5.0)$, 6 $(4.5,5.0)$, 7 $(3.5,4.5)$. Başlangıç merkezleri $m_1=(1,1)$ ve $m_2=(5,7)$. İlk atamada 3. örnek iki merkeze de $3.61$ uzaklıktadır ve ilk bakılan küme olan 1. kümeye konur; kümeler $\{1,2,3\}$ ve $\{4,5,6,7\}$ olur. Yeni merkezler $m_1=(1.83,2.33)$ ve $m_2=(4.12,5.38)$'dir. İkinci atamada 3. örnek 2. merkeze daha yakın çıkar ($2.04$'e karşı $1.78$); kümeler $\{1,2\}$ ve $\{3,4,5,6,7\}$, merkezler $(1.25,1.5)$ ve $(3.9,5.1)$ olur. Bir sonraki iterasyonda küme üyelikleri değişmez ve algoritma durur. Sonuçlar python ile doğrulandı.
- **Aynı veri K=3 ile (ekrandan, 01:20:00).** Başlangıç merkezleri ilk üç örnektir. İlk adımda 1 ve 2 kendi kümelerinde kalır, 3-7 arası örnekler 3. kümeye düşer. 3. kümenin yeni merkezi $(3.9,5.1)$ olur, ikinci adımda atamalar değişmez.
- **İlaç örneği ve grup matrisi (ekrandan, 01:25:00).** Dört ilaç (A $(1,1)$, B $(2,1)$, C $(4,3)$, D $(5,4)$; öznitelikler ağırlık indeksi ve pH) için ilk iki örnek merkez alınır. Uzaklık matrisi $D^0$ ($K\times n$, yani $2\times4$) her sütunda en küçük değere göre okunur ve grup matrisi $G^0$ kurulur: bir örnek bir gruba atanmışsa o gözde 1, değilse 0 vardır. $G^0$'da A 1. gruba; B, C, D 2. gruba aittir. Bu matris kodlamada merkezleri hesaplamayı kolaylaştırır. Sonraki iterasyonlarda gruplar $\{A,B\}$ ve $\{C,D\}$ olur; $G^2=G^1$ olunca iterasyon biter.
- **Etiketsiz veride değerlendirme ve Weka.** Bir öğrencinin sorusu üzerine hoca, kümeleme yöntemlerinin başarısının genellikle etiketli veride, etiket saklanarak ölçüldüğünü anlattı. Weka'da "Classes to clusters evaluation" seçeneği bunu yapar. Iris verisinde (150 örnek, 4 öznitelik + sınıf, her sınıfta 50 örnek) Simple K-means $K=3$ ile kümeler 61, 50 ve 39 örnek içerdi. 61'lik kümenin 47'si versicolor, 39'luk kümenin 36'sı virginica, 50'lik kümenin tamamı setosa idi. Her kümeye çoğunluk sınıfı etiketi verilince $14+3=17$ örnek yanlış kümelenmiş olur (yaklaşık %11). Aynı veride EM algoritması 14 hatayla (%9,33) daha başarılı çıktı.
- **EM algoritması (ekrandan, 01:55:00, 02:00:00).** K-means'te SSE skoru $SSE(C)=\sum_{i=1}^{k}\sum_{x_j\in C_i}(x_j-\mu_i)^2$ en küçük yapılır. EM'de tek boyutta veri $k$ normal dağılımın karışımı sayılır. Başlatmada her küme için $\mu_i$ ve $\sigma_i^2$ rastgele seçilir ve $P(C_i)=1/k$ alınır. Beklenti adımında $P(x_j\mid C_i)=\frac{1}{\sqrt{2\pi}\sigma_i}e^{-\frac{(x_j-\mu_i)^2}{2\sigma_i^2}}$ hesaplanır, Bayes teoremiyle $P(C_i\mid x_j)=\frac{f(x_j\mid\mu_i,\sigma_i^2)P(C_i)}{\sum_{a=1}^{k}f(x_j\mid\mu_a,\sigma_a^2)P(C_a)}$ bulunur. Maksimizasyon adımında $w_i(x_j)=P(C_i\mid x_j)$ ağırlıklarıyla yeni ortalama $\mu_i'=\frac{\sum_j w_i(x_j)x_j}{\sum_j w_i(x_j)}$ ve yeni varyans $\sigma_i'^2=\frac{\sum_j w_i(x_j)(x_j-\mu_i)^2}{\sum_j w_i(x_j)}$ hesaplanır. Böylece her nokta bütün kümelere belli bir olasılıkla üye olur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
