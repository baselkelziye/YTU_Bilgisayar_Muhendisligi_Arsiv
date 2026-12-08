# Ders 4 Genişletilmiş Notu: Eğiticisiz Öz Nitelik Seçimi (Entropi), Benzerlik Ölçüleri ve Temel Bileşen Analizi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Geçen Dersin Hatırlatması: Öz Nitelik Seçimi
- 2. Entropiye Dayalı Öz Nitelik Sıralamaya Giriş
- 3. Mesafe ve Benzerlik Ölçüleri
- 4. Kategorik Veride Benzerlik Matrisi Örneği
- 5. Entropi Kavramı
- 6. Sınıf Etiketsiz Veride Entropi ve Sıralama Algoritması
- 7. Korelasyonla Eğiticisiz Öz Nitelik Seçimi
- 8. Öz Nitelik Birleştirme ve PCA İçin Gerekli Matematik
- 9. Temel Bileşen Analizi (PCA) Adımları
- 10. PCA'nın Sınırlamaları ve LDA
- Örnek Sorular

## 1. Geçen Dersin Hatırlatması: Öz Nitelik Seçimi

Bu hafta veri indirgeme (data reduction) konusuna devam edildi. Slayt seti "Data Mining: Data Reduction" başlığını taşıyor (ekrandan, 00:05:00).

Geçen hafta öz nitelik seçimi (feature selection) yöntemlerine başlanmıştı. Veri indirgeme işlemlerinin büyük bölümü öz nitelikler üzerinde yapılır ve öz nitelikler iki yolla azaltılabilir:

- **Öz nitelik seçimi (feature selection):** ayırt ediciliği yüksek, değerli öz nitelikleri bulup veri setinde tutmak; ayırt ediciliği düşük olanları silmek.
- **Öz nitelik birleştirme (feature composition):** öz nitelikleri birleştirip yeni bir öz nitelik uzayı oluşturmak. Bu dersin ikinci yarısında işlendi.

Öz nitelik seçimi eğiticili (supervised) ve eğiticisiz (unsupervised) yapılabilir. Elde sınıf etiketi varsa, geçen hafta görüldüğü gibi her sınıf için her öz niteliğin ortalaması ve varyansı hesaplanır ve öz nitelikler bunlar üzerinden karşılaştırılır. Slayttaki test şöyledir; $A$ ve $B$ iki sınıfta ölçülen öz nitelik değerleri, $n_1$ ve $n_2$ örnek sayılarıdır (ekrandan, 00:05:00):

$$SE(A - B) = \sqrt{\frac{\mathrm{var}(A)}{n_1} + \frac{\mathrm{var}(B)}{n_2}}$$

$$\text{TEST: } \frac{|\mathrm{mean}(A) - \mathrm{mean}(B)|}{SE(A - B)} > \text{eşik değer}$$

> **Hocanın vurgusu:** Bu yöntemin, özellikle test eşitliğinin mantığını anlamak çok faydalı olacaktır.

Sonucu büyük çıkan öz nitelik sınıfları ayırt etmede daha etkilidir. Bu hafta önce sınıf etiketi olmayan durum için bir yöntem, entropiye dayalı sıralama, ardından öz nitelik birleştirme görüldü.

## 2. Entropiye Dayalı Öz Nitelik Sıralamaya Giriş

Eğiticisiz öz nitelik seçimi demek, elde sınıf etiketi olmaması demektir. Bu bölümde amaç, her öz nitelik için bir entropi hesabı yapmak ve bir öz nitelik veri setinden çıkarıldığında verinin bütününün ne kadar değiştiğine bakarak öz nitelikleri seçmek ya da sıralamaktır.

Slayttaki açıklamalar şöyle özetlenebilir (ekrandan, 00:10:00):

- Entropiye dayalı eğiticisiz seçim ya da sıralama görece basit bir tekniktir; ama öz nitelik sayısı büyüdükçe karmaşıklığı belirgin biçimde artar.
- Temel varsayım: bütün örnekler, çıkış sınıfı olmadan, öz nitelik değerlerinden oluşan vektörler olarak verilmiştir.
- Yaklaşım şu gözleme dayanır: ilgisiz (irrelevant), gereksiz (redundant) ya da her ikisi olan bir öz nitelik kümeden çıkarıldığında veri setinin temel karakteristiği değişmeyebilir.
- Fikir, olabildiğince çok öz nitelik atmak, ama örnekler arasındaki ayırt edilebilirliği hiç öz nitelik atılmamış gibi korumaktır.
- Algoritma, iki $n$ boyutlu örnek arasındaki mesafe $D$ ile ters orantılı olan bir benzerlik ölçüsü $S$ üzerine kuruludur.

Bu yöntemi uygulamak için önce benzerlik (similarity) ve mesafe (distance) kavramları, sonra entropi kavramı ele alındı.

## 3. Mesafe ve Benzerlik Ölçüleri

### 3.1 Benzerlik ile mesafenin ilişkisi

Daha önceki örneklerde (aykırı değer analizi) örnekler arasında mesafe hesaplanmıştı. Bu hafta buna benzerlik ölçüsü eklendi. Benzerlik $S$ ile mesafe $D$ ters orantılıdır. Birbirine çok yakın iki örnek arasındaki mesafe küçüktür, hatta sıfıra yakındır; bu örnekler birbirine çok benzediği için benzerlikleri büyük olmalıdır. Uzak örneklerde mesafe büyük, benzerlik küçüktür.

$i$ ve $j$ örnekleri arasındaki mesafe biliniyorsa benzerliğe şu dönüşümle geçilir:

$$S_{ij} = e^{-\alpha D_{ij}}$$

$\alpha$ katsayısı için farklı çözümler olabilir. Slaytta önerilen çözüm $\alpha = -\ln(0.5)/\bar{D}$'dir; burada $\bar{D}$, mesafe matrisindeki değerlerin ortalaması alınarak bulunur. Yani $\alpha$ veriye bağlı olarak üretilebilir. Slayta göre başarıyla uygulanmış pratik bir uygulamada sabit $\alpha = 0.5$ kullanılmıştır (ekrandan, 00:15:00).

### 3.2 $n$ boyutlu veri seti ve Öklid mesafesi

Hoca tablette $m$ örnekli, $n$ öz nitelikli bir veri seti çizdi (ekrandan, 00:20:00). Her satır bir örnek, her sütun bir öz niteliktir:

```text
          1       2     ...    n
  1    x(1,1)  x(1,2)   ...  x(1,n)
  2    x(2,1)  x(2,2)   ...  x(2,n)
  ...
  m    x(m,1)  x(m,2)   ...  x(m,n)

Sample size: m, n-dimensional data
```

$x_{ik}$, $i$. örneğin $k$. öz niteliğidir. Öz nitelikler nümerikse $i$. ve $j$. satır arasındaki uzaklık hesaplanabilir. Daha önce iki boyutta yazılan Öklid mesafesi $n$ boyuta genelleştirilir. $i$ ve $j$ örnek indeksi olduğu için boyut indeksi olarak $k$ kullanılır:

$$D_{ij} = \left[\sum_{k=1}^{n} (x_{ik} - x_{jk})^2\right]^{1/2}$$

Karşılıklı öz nitelikler arasında fark alınır, farkların kareleri $n$ öz nitelik için toplanır ve toplamın karekökü alınır.

### 3.3 Normalize Öklid mesafesi

Slayttaki formülde tek fark, her farkın o öz niteliğin kendi en büyük ve en küçük değeri arasındaki aralığa bölünmesidir (ekrandan, 00:15:00):

$$D_{ij} = \left[\sum_{k=1}^{n} \left(\frac{x_{ik} - x_{jk}}{\max_k - \min_k}\right)^2\right]^{1/2}$$

Burada $n$ boyut sayısı, $\max_k$ ve $\min_k$ ise $k$. boyutun normalizasyonu için kullanılan en büyük ve en küçük değerlerdir. Her öz nitelik kendi içinde normalize edilmiş olur.

### 3.4 Kategorik öz nitelikler: Hamming benzerliği

Öz nitelikler nümerik değilse mesafe yerine benzerlik hesaplanır. Bunun için "Hamming distance" adı verilen ölçü kullanılır. Hoca adı "distance" olsa da yapılan işin benzerlik hesabı olduğuna dikkat çekti. Tablette yazılan formül (ekrandan, 00:25:00):

$$S_{ij} = \frac{1}{n}\sum_{k=1}^{n} |x_{ik} = x_{jk}|$$

Burada $i$ ve $j$ örneklerinin $k$. öz niteliklerinin birbirine eşit olup olmadığına bakılır. Eşitse terim 1, değilse 0 olur. Terimler $k = 1 \dots n$ için toplanır ve $n$'e bölünür. İki örneğin bütün kategorik öz nitelikleri aynıysa toplam $n$ çıkar ve benzerlik en yüksek değeri olan 1 olur.

> **Hocanın vurgusu:** Yöntemin adı Hamming distance, ama formüldeki sembol $S$'dir; benzerliği gösterir.

Özetle nümerik öz nitelikler için Öklid mesafesi, kategorik öz nitelikler için Hamming benzerliği kullanılır.

## 4. Kategorik Veride Benzerlik Matrisi Örneği

### 4.1 Veri

Slayttaki örnekte 5 örnek ve 3 kategorik öz nitelik vardır (ekrandan, 00:30:00):

| Örnek | $F_1$ | $F_2$ | $F_3$ |
|---|---|---|---|
| $R_1$ | A | X | 1 |
| $R_2$ | B | Y | 2 |
| $R_3$ | C | Y | 2 |
| $R_4$ | B | X | 1 |
| $R_5$ | C | Z | 3 |

$F_3$'ün değerleri 1, 2, 3 olsa da bu bir kukla değişkendir (dummy variable): kategorik değerler veri setinde sayıyla temsil edilmiştir. Bu sayıların neyi temsil ettiği ayrı bir tabloda tutulur. Bu yüzden benzerlik hesabında $F_3$ nümerik öz nitelik gibi kullanılamaz; o da kategoriktir.

### 4.2 Matrisin özellikleri

5 örnek olduğu için benzerlik matrisi $5 \times 5$'lik bir kare matristir ve her örneğin diğerlerine olan benzerliğini gösterir. Mesafe matrisinde olduğu gibi simetriktir. Ana köşegen her örneğin kendisine benzerliğidir ve 1'dir, çünkü her örnek kendisine tamamen (%100) benzer. Simetri nedeniyle yalnız üst üçgen hesaplanır (ekrandan, 00:35:00).

### 4.3 Hesap

Her çift için eşleşen öz nitelik sayısı toplam öz nitelik sayısına (3) bölünür. Derste satır satır şu değerler bulundu:

- $R_1$-$R_2$: hiçbir öz nitelik eşleşmez, $0$.
- $R_1$-$R_3$: $0$.
- $R_1$-$R_4$: $F_2 = X$ ve $F_3 = 1$ eşleşir, $2/3$ (slayttan).
- $R_1$-$R_5$: $0$.
- $R_2$-$R_3$: $F_2 = Y$, $F_3 = 2$ eşleşir, $2/3$.
- $R_2$-$R_4$: yalnız $F_1 = B$ eşleşir, $1/3$.
- $R_2$-$R_5$: $0$.
- $R_3$-$R_4$: $0$.
- $R_3$-$R_5$: yalnız $F_1 = C$ eşleşir, $1/3$.
- $R_4$-$R_5$: $0$.

Sonuç matris (üst üçgen; slayttaki tabloyla aynı, python ile doğrulandı):

```text
        R1    R2    R3    R4    R5
R1       1   0/3   0/3   2/3   0/3
R2             1   2/3   1/3   0/3
R3                   1   0/3   1/3
R4                         1   0/3
R5                               1
```

<!-- BELİRSİZ: R1-R4 çifti için derste verilen sözlü cevap altyazıda yok (00:34:57 - 00:35:49); değer slayttan alındı. -->

## 5. Entropi Kavramı

### 5.1 Tanım

Entropi bilgi teorisinde (information theory) kullanılan global bir ölçüdür. Slayta göre düzenli yapılarda (ordered configuration) düşük, düzensiz yapılarda (disordered configuration) yüksektir (ekrandan, 01:25:00). Entropi mühendislikte pek çok alanda kullanılır; burada bilgi teorisi tarafı, yani bilginin kodlanması ve iletimi açısından ilgilenilir. Hoca tanımı Wikipedia sayfasından gösterdi: $X$ ayrık rastgele değişkeninin olası sonuçları $x_1, \dots, x_n$, olasılıkları $P(x_1), \dots, P(x_n)$ ise

$$H(X) = -\sum_{i=1}^{n} p_i \log_2 p_i$$

Logaritma tabanı farklı uygulamalarda farklı seçilebilir; taban 2 alındığında entropinin birimi bittir. Formülün önündeki eksi işaretine dikkat edilmelidir (ekrandan, 00:45:00).

### 5.2 Düzensiz yapı: iki sınıf, eşit olasılık

Hoca kırmızı ve mavi top örneği verdi. Bir kutudan çekilen toplar masaya diziliyor ve her renkten eşit sayıda top var; toplam 12 topun 6'sı kırmızı, 6'sı mavi. Masada karışık bir yerleşim vardır (ekrandan, 00:45:00):

$$p_1 = \frac{1}{2}, \quad p_2 = \frac{1}{2}$$

$$H = -2 \cdot \frac{1}{2}\log_2 \frac{1}{2} = -\log_2 2^{-1} = -(-1) = 1 \text{ bit}$$

İki sınıflı bir yapıda entropi en büyük değerini, 1'i almıştır.

### 5.3 Düzenli yapı: tek tip örnek

Masaya yalnız bir sınıftan toplar konmuş olsun; kırmızı top yok. O zaman $p_1 = 0$, $p_2 = 1$ olur. $\log_2 1 = \log_2 2^0 = 0$ olduğundan ve $0 \cdot \log 0$ terimi sıfır alındığından

$$H = 0$$

çıkar. Düzenli yapıda entropi küçük, düzensiz yapıda büyüktür.

### 5.4 İki sınıflı yapıda olasılık-entropi ilişkisi

Sınıflardan birinin olasılığı $p$ ise diğerininki $1 - p$'dir. $p = 0$ ya da $p = 1$ olduğunda entropi 0'dır; bu düzenli yapıdır. $p$, $1/2$'ye yaklaştıkça yapı düzensizleşir ve $p = 1/2$'de entropi en büyük değeri olan 1'e ulaşır. Hoca bunu bir eğri olarak tahtaya çizdi.

### 5.5 Dört sınıf, eşit olasılık

Sınıf sayısı 4 olsun ve hepsinin olasılığı eşit olsun. Bu düzensiz yapıdır ve entropi en büyük değerini alır (ekrandan, 00:55:00):

$$H = -\sum_{i=1}^{4} p_i \log_2 p_i = -4 \cdot \frac{1}{4}\log_2 \frac{1}{4} = 2 \text{ bit}$$

Hoca bunu kodlamayla ilişkilendirdi: 4 farklı sınıfı temsil etmek için 2 bitlik ikili değişken (00, 01, 10, 11) yeterlidir. Yapı düzensizden düzenliye doğru gittikçe entropi 1.5, 0.5 gibi daha küçük değerler alabilir.

> **Hocanın vurgusu:** Entropinin sınıf sayısına göre en çok kaç çıkabileceğini kestirebilmek gerekir. Bu, işlem yaparken işinizi kolaylaştırır ve sonucun sağlamasını yapmanıza yardım eder.

> **Ek bilgi (derste anlatılmadı):** Genel olarak eşit olasılıklı $c$ sınıf için entropinin en büyük değeri $\log_2 c$ bittir. Derste verilen iki değer (2 sınıf için 1, 4 sınıf için 2) bu kuralın özel hâlleridir.

## 6. Sınıf Etiketsiz Veride Entropi ve Sıralama Algoritması

### 6.1 Benzerlikle tanımlanan entropi

Yukarıdaki formüller hep sınıf olasılıklarıyla yazılmıştı. Sınıf etiketi olmayan veride olasılık yerine benzerlik kullanılarak entropi yeniden tanımlanır. $N$ örnekli bir veri seti için slayttaki formül (ekrandan, 01:15:00):

$$E = -\sum_{i=1}^{N-1}\sum_{j=i+1}^{N}\left(S_{ij} \times \log S_{ij} + (1 - S_{ij}) \times \log(1 - S_{ij})\right)$$

$i$ benzerlik matrisinin satır numarasıdır, $j$ ise $i+1$'den başlar. Böylece yalnız ana köşegenin üstündeki üçgendeki benzerlikler kullanılır; matris simetrik olduğu için alt üçgen tekrar hesaplanmaz. Örneğin $i = 1$ iken $j = 2$'den başlanır ve ilk terim $S_{12}$'den gelir.

> **Ders sonrası not:** Hoca iç toplamın üst sınırını "$n-1$'e kadar" diye okudu; slayttaki formülde dış toplam $N-1$'e, iç toplam $N$'e kadardır (ekrandan, 01:15:00).

Klasik formüldeki $p \log p$ teriminin yerini $S_{ij}\log S_{ij}$ almıştır. İkinci terim $(1 - S_{ij})\log(1 - S_{ij})$'dir.

**Soru (hoca):** $S_{ij}$ benzerliği gösteriyor ve 1 olması %100 benzerlik demek. $1 - S_{ij}$ neyi temsil eder? **Cevap (öğrenci):** Benzeşmeme oranını. Hoca bu cevabı onayladı: birinci terim benzerlikten, ikinci terim benzememezlikten gelir. Mesafeye benzeyen bir kavram üretilmiş gibi düşünülebilir, ama "benzememe" ifadesi daha uygundur.

Slayta göre bu ölçü her iterasyonda öz niteliklerin sıralamasına karar vermek için hesaplanır. Öz nitelikler, verinin düzenini korumada en az önemli olan öz nitelik adım adım çıkarılarak sıralanır; adımlar geriye doğru ardışık sıralamaya (sequential backward ranking) dayanır ve birkaç gerçek dünya uygulamasında başarıyla denenmiştir (ekrandan, 01:15:00). Önerilen teknik, bir öz nitelik çıkarılmadan önceki ve sonraki entropiyi karşılaştırır; iki değer yakınsa indirgenmiş öz nitelik kümesi orijinal kümeye tatmin edici biçimde yaklaşır.

### 6.2 Algoritmanın adımları

Slayttaki adımlar (ekrandan, 01:20:00):

1. Bütün öz nitelik kümesi $F$ ile başla.
2. Her $f \in F$ için $f$'yi $F$'den çıkar ve $F_f$ alt kümesini elde et. $F$ için entropi ile her $F_f$ için entropi arasındaki farkı bul. Örnekte $(E_F - E_{F-F_1})$, $(E_F - E_{F-F_2})$ ve $(E_F - E_{F-F_3})$ karşılaştırılır.
3. $F$ ile $F_{f_k}$ entropileri arasındaki farkı en küçük yapan öz nitelik $f_k$ olsun.
4. Kümeyi güncelle: $F = F - \{f_k\}$. Örnekte $(E_F - E_{F-F_1})$ en küçükse indirgenmiş küme $\{F_2, F_3\}$ olur ve $F_1$ sıralı listenin en altına yazılır.
5. $F$'de tek öz nitelik kalana kadar 2-4. adımları tekrarla.

### 6.3 Farkın küçük olmasının anlamı

Hoca adımları üç öz nitelikli örnek üzerinden açıkladı. Önce üç öz niteliğin hepsiyle $E_F$ hesaplanır. Sonra $F_1$ dışarıda bırakılır, kalan $F_2$ ve $F_3$ ile entropi hesaplanır ve $E_F$ ile farkına bakılır. Aynı işlem $F_2$ ve $F_3$ dışarıda bırakılarak tekrarlanır.

Diyelim ki en küçük fark $F_1$ çıkarıldığında elde edildi. Bu, $F_1$ dışarıda bırakıldığında geriye kalan iki öz nitelikle bulunan entropinin ana kümenin entropisinden çok az farklı olduğu anlamına gelir. Yani $F_1$'in kümede olup olmaması durumu pek değiştirmez. Fark ne kadar küçükse öz nitelik o kadar az değerlidir. Bu yüzden $F_1$ en kötü öz nitelik olarak listenin en altına konur.

Ardından $\{F_2, F_3\}$ tam küme kabul edilip işlem baştan yapılır: bu kümenin entropisi hesaplanır, her öz nitelik sırayla çıkarılır ve farkı en küçük yapan öz nitelik listede $F_1$'in hemen üstüne yazılır. Böylece öz nitelikler en kötüden başlayarak sıralanmış olur.

## 7. Korelasyonla Eğiticisiz Öz Nitelik Seçimi

Hoca, sınıf etiketi olmayan veride öz nitelik seçmek için entropi dışında ne kullanılabileceğini sordu ve istatistiksel parametrelerin işe yarayabileceğini söyledi. Kendi önerisi korelasyondu.

**Soru (hoca):** Öz niteliklerin birbiriyle korelasyonuna bakılırsa ne söylenebilir? **Cevap (öğrenci):** Korelasyon en yüksekse 1 değerini alır; hiçbir bağlantı yoksa 0 olur; birbirleriyle zıt ilişkiliyse $-1$ değerini alır.

Hoca sonucu şöyle bağladı: Birbiriyle çok korele, yani birbirine çok benzeyen öz niteliklerin hepsinin veri setinde bulunmasına gerek yoktur. Korelasyonu yüksek öz niteliklerden biri elenip yalnız diğeri kullanıldığında veri aynı bilgiyi taşımaya devam eder. Bu da sınıf etiketi gerektirmeyen (unsupervised) bir öz nitelik seçme yöntemi olarak kullanılabilir.

## 8. Öz Nitelik Birleştirme ve PCA İçin Gerekli Matematik

### 8.1 Öz nitelik birleştirme nedir

Öz nitelik seçiminde ayırt edici öz nitelikler tutulup sınıfları ayırmada etkisi düşük olanlar siliniyordu. Öz nitelik birleştirme alternatif bir yaklaşımdır. Slayttaki ifadeyle: öz nitelikler topluca incelenir, birleştirilir ve yeni bir öz nitelik kümesine dönüştürülür. Elde edilen yeni uzayda verinin yerleşimine bakılarak bazı öz niteliklerin gereksiz olduğu ve atılabileceği söylenebilir. Bu işlem temel bileşen analizi (principal component analysis, PCA) ile yapılır.

Hoca anlatımı bir PCA eğitim dokümanı üzerinden yaptı (ekrandan, 01:30:00). PCA'yı anlamak için biraz doğrusal cebir (matris işlemleri) ve biraz istatistik bilmek gerekir; dokümanın "Background Mathematics" bölümü bunların kısa bir özetini verir.

### 8.2 Ortalama ve standart sapma

İstatistikte veriyi temsil etmek için ortalama ve standart sapma kullanılır. Dokümandaki iki küçük veri seti (ekrandan, 01:30:00):

$$[0, 8, 12, 20] \quad \text{ve} \quad [8, 9, 11, 12]$$

İkisinin de ortalaması 10'dur (örneğin $0 + 8 + 12 + 20 = 40$, $40/4 = 10$). Yani ortalamaya bakılırsa iki dizi aynı görünür, ama yapıları çok farklıdır. Birinci dizide değerlerin ortalamaya uzaklığı çok fazladır, geniş bir aralığa dağılmıştır. İkinci dizide değerler ortalamaya yakın, dar bir aralıktadır. Bu değişim aralığını ifade eden şey standart sapmadır:

$$s = \sqrt{\frac{\sum_{i=1}^{n}(X_i - \bar{X})^2}{n - 1}}$$

Örneklem (sample) üzerinde hesaplanırken $n-1$'e bölünür. Derste sorulan "Hangisinde standart sapma daha büyük çıkar?" sorusuna cevap birinci veri setiydi. (Python ile: birinci $s \approx 8.33$, ikinci $s \approx 1.83$.) Karekök alınmazsa elde edilen değer varyanstır.

### 8.3 Kovaryans

Değişken (öz nitelik) sayısı birden fazlaysa, varyansa ek olarak değişkenler arasındaki ilişkiyi ifade eden kovaryans kullanılır. Varyans bir değişkenin kendi içindeki değişimidir; kovaryans iki değişkenin birlikte değişimidir:

$$\mathrm{var}(X) = \frac{\sum_{i=1}^{n}(X_i - \bar{X})(X_i - \bar{X})}{n - 1}$$

$$\mathrm{cov}(X, Y) = \frac{\sum_{i=1}^{n}(X_i - \bar{X})(Y_i - \bar{Y})}{n - 1}$$

Varyans formülünde fark kendisiyle çarpılırken kovaryansta birinci değişkenin kendi ortalamasından farkı, ikinci değişkenin kendi ortalamasından farkıyla çarpılır.

### 8.4 Kovaryans örneği: çalışma saati ve not

Dokümandaki veri setinde 12 öğrencinin bir derse kaç saat çalıştığı ($H$) ve aldığı not ($M$) vardır; yani 12 örnek ve 2 öz nitelik (ekrandan, 01:40:00):

| $H$ | 9 | 15 | 25 | 14 | 10 | 18 | 0 | 16 | 5 | 19 | 16 | 20 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| $M$ | 39 | 56 | 93 | 61 | 50 | 75 | 32 | 85 | 42 | 70 | 66 | 80 |

Toplamlar 167 ve 749, ortalamalar $\bar{H} = 13.92$ ve $\bar{M} = 62.42$'dir.

Hoca her örneğin ortalamayla karşılaştırılmasını, bir öğrencinin "sınıf ortalaması ne, ben altında mıyım üstünde miyim" diye bakmasına benzetti:

- Birinci öğrenci 9 saat çalışmış, ortalamanın yaklaşık 5 saat altında; notu 39, not ortalamasının da altında. Beklenen bir durum.
- İkinci öğrenci 15 saat çalışmış, ortalamanın yaklaşık 1 saat üstünde; ama notu 56, ortalamanın altında. Bu, genel yapıya uymayan bir örnek.
- Üçüncü öğrenci 25 saat çalışmış, ortalamanın neredeyse iki katı; notu 93, sınıftaki en iyi not.

Bu değerlendirme kovaryansla yapılır. Dokümandaki tabloda her satır için $(H_i - \bar{H})$, $(M_i - \bar{M})$ ve bunların çarpımı yazılmıştır; ilk üç satır $(-4.92)(-23.42) = 115.23$, $(1.08)(-6.42) = -6.93$, $(11.08)(30.58) = 338.83$'tür (ekrandan, 01:40:00). Son sütundaki çarpımlar toplanıp $n - 1 = 11$'e bölünerek kovaryans bulunur.

> **Ders sonrası not:** Kovaryansın sayısal değeri kayıtta okunmadı. Tablodaki verilerle python ile hesaplanan değer $\mathrm{cov}(H, M) \approx 122.95$'tir; pozitif çıkması derste söylenen beklentiyle uyumludur.

Normalde bir derse ne kadar çok çalışılırsa o kadar iyi not alınması beklenir, yani kovaryansın pozitif çıkması beklenir. Pozitif kovaryans doğru orantıyı gösterir: biri artarken diğeri de artar, biri azalırken diğeri de azalır.

**Soru (hoca):** Kovaryans negatif çıkarsa ne denir? **Cevap (öğrenci):** Ters orantı vardır. Hoca onayladı: başka bir problemde iki değişken ters orantılı gidiyorsa kovaryans negatif çıkar.

> **Hocanın vurgusu:** Varyans, kovaryans ve korelasyon gibi istatistiksel parametrelerin anlamını mutlaka bilmelisiniz. Anlamını biliyorsanız formülü oradan çıkarabilirsiniz. Kavramları nerede ve nasıl kullanıldıklarıyla ilişkilendirerek öğrenirseniz unutmazsınız.

### 8.5 Kovaryans matrisi

Üç değişkenli ($X$, $Y$, $Z$) bir veri setinde değişken çiftleri arasında kovaryans hesaplanır ve bunlar bir kovaryans matrisi $C$'de toplanır:

$$C = \begin{pmatrix} \mathrm{cov}(X,X) & \mathrm{cov}(X,Y) & \mathrm{cov}(X,Z) \\ \mathrm{cov}(Y,X) & \mathrm{cov}(Y,Y) & \mathrm{cov}(Y,Z) \\ \mathrm{cov}(Z,X) & \mathrm{cov}(Z,Y) & \mathrm{cov}(Z,Z) \end{pmatrix}$$

**Soru (hoca):** Kovaryans matrisinde ana köşegen neyi gösterir? **Cevap (öğrenci):** Varyansı. $\mathrm{cov}(X,X)$, $X$'in varyansıdır; $Y$ ve $Z$ için de aynısı geçerlidir.

Kovaryans matrisi simetriktir, çünkü $\mathrm{cov}(X,Y) = \mathrm{cov}(Y,X)$'tir.

### 8.6 Doğrusal cebir: öz değer ve öz vektör

Önce matris-vektör çarpımı hatırlatıldı. Dokümandaki iki örnek (ekrandan, 01:45:00):

$$\begin{pmatrix}2&3\\2&1\end{pmatrix} \times \begin{pmatrix}1\\3\end{pmatrix} = \begin{pmatrix}11\\5\end{pmatrix}$$

$$\begin{pmatrix}2&3\\2&1\end{pmatrix} \times \begin{pmatrix}3\\2\end{pmatrix} = \begin{pmatrix}12\\8\end{pmatrix} = 4 \times \begin{pmatrix}3\\2\end{pmatrix}$$

İkinci çarpımda matrisin birinci satırı vektörle çarpılınca $2 \cdot 3 + 3 \cdot 2 = 12$, ikinci satırı çarpılınca $2 \cdot 3 + 1 \cdot 2 = 8$ elde edilir. Çıkan $(12, 8)$ vektörü, çarpmada kullanılan $(3, 2)$ vektörünün 4 katıdır. Bir matrisin bir vektörle çarpımı, bir katsayı çarpı aynı vektör olarak yazılabiliyorsa bu katsayı (4) matrisin öz değeri (eigenvalue), vektör ($(3, 2)$) ise öz vektörüdür (eigenvector). Birinci çarpımın sonucu $(1, 3)$'ün katı olmadığı için $(1, 3)$ öz vektör değildir.

> **Ders sonrası not:** Altyazıda çarpım "3 kere 2, 3 kere 2" diye geçiyor; ekrandaki işlemde birinci satır $2 \cdot 3 + 3 \cdot 2 = 12$, ikinci satır $2 \cdot 3 + 1 \cdot 2 = 8$'dir (ekrandan, 01:45:00).

### 8.7 Öz değerlerin ve öz vektörlerin hesabı

Hoca tablette genel yöntemi gösterdi:

$$A\mathbf{x} = \lambda\mathbf{x} \;\Rightarrow\; A\mathbf{x} - \lambda I\mathbf{x} = 0 \;\Rightarrow\; (A - \lambda I)\mathbf{x} = 0$$

Burada $I$ birim matristir. Amaç bu denklemi sağlayan $\lambda$ öz değerlerini ve $\mathbf{x}$ öz vektörlerini bulmaktır. Sıfırdan farklı bir çözüm için $A - \lambda I$ tekil (singular) olmalıdır, yani

$$\det(A - \lambda I) = 0$$

Önce bu denklemden $\lambda$ değerleri bulunur, sonra her $\lambda$ yerine konularak $\mathbf{x}$ vektörleri bulunur.

Örnek (ekrandan, 01:55:00): simetrik $A = \begin{pmatrix}2&1\\1&2\end{pmatrix}$ matrisi.

$$\det\begin{pmatrix}2-\lambda & 1\\ 1 & 2-\lambda\end{pmatrix} = (2-\lambda)^2 - 1 = 0$$

Bu ikinci dereceden denklemin kökleri $\lambda_1 = 1$, $\lambda_2 = 3$'tür.

- $\lambda = 3$ için $\begin{pmatrix}2&1\\1&2\end{pmatrix}\begin{pmatrix}x\\y\end{pmatrix} = 3\begin{pmatrix}x\\y\end{pmatrix}$ çözülür; iki denklem iki bilinmeyenden $x = y$ çıkar. $x = 1$ ise $y = 1$, $x = -1$ ise $y = -1$; orijinden geçen $(1, 1)$ doğrultusu.
- $\lambda = 1$ için aynı biçimde $x = -y$ çıkar; $x = 1$ için $y = -1$, yani $(1, -1)$ doğrultusu.

Hoca için önemli olan vektörün yönelimidir; yönü bulmak yeterlidir. Öz vektörlerin birbirine dik olduğu belirtildi.

> **Ek bilgi (derste anlatılmadı):** Birbirine dik öz vektör özelliği, burada olduğu gibi simetrik matrisler için genel olarak geçerlidir. Kovaryans matrisi de simetrik olduğu için PCA'da bulunan öz vektörler birbirine diktir.

## 9. Temel Bileşen Analizi (PCA) Adımları

Gerekli istatistik ve doğrusal cebir hatırlandıktan sonra, PCA ile veri setinin uzayının başka bir öz nitelik uzayına nasıl dönüştürüldüğü dokümandaki örnek üzerinden adım adım gösterildi.

### 9.1 Adım 1: Veri al

İşlemleri takip etmek kolay olsun diye iki boyutlu bir veri kullanıldı. Gerçek problemlerde öz nitelik sayısı ikiden çok daha fazla olabilir.

### 9.2 Adım 2: Ortalamayı çıkar

Her boyut için ortalama ayrı ayrı hesaplanır ve her örnekten çıkarılır; veri sıfır ortalamalı hâle gelir. Dokümandaki 10 örnekli veri ve ortalaması çıkarılmış hâli (DataAdjust) (ekrandan, 02:20:00):

| $x$ | $y$ | $x - \bar{x}$ | $y - \bar{y}$ |
|---|---|---|---|
| 2.5 | 2.4 | 0.69 | 0.49 |
| 0.5 | 0.7 | -1.31 | -1.21 |
| 2.2 | 2.9 | 0.39 | 0.99 |
| 1.9 | 2.2 | 0.09 | 0.29 |
| 3.1 | 3.0 | 1.29 | 1.09 |
| 2.3 | 2.7 | 0.49 | 0.79 |
| 2.0 | 1.6 | 0.19 | -0.31 |
| 1.0 | 1.1 | -0.81 | -0.81 |
| 1.5 | 1.6 | -0.31 | -0.31 |
| 1.1 | 0.9 | -0.71 | -1.01 |

<!-- BELİRSİZ: Tablonun ilk iki satırı karelerde kesik görünüyor; değerler aynı dokümanın standart örneğinden ve DataAdjust sütunlarından (ortalamalar 1.81 ve 1.91) python ile tamamlandı. -->

Hoca örneklerin $xy$ düzlemindeki çizimini gösterip ortalamanın nerede çıkacağını sordu; öğrenciler ekrandaki işaretleme aracıyla noktaların ortasını işaretledi. Ortalamayı çıkarmak, bu merkez noktayı orijine, $(0, 0)$'a taşımak demektir; veri bu merkez orijine gelecek şekilde kaydırılır (shift).

### 9.3 Adım 3: Kovaryans matrisini hesapla

Ortalaması çıkarılmış veri için kovaryans matrisi hesaplanır.

**Soru (hoca):** İki boyutlu, 10 örnekli bir veri setinde kovaryans matrisi kaça kaç olur? **Cevap (hoca):** Kovaryans değişkenlerin birbiriyle değişimine baktığı için boyutu değişken sayısına bağlıdır; $2 \times 2$ olur. Öz nitelik sayısı 5 olsaydı $5 \times 5$ olurdu.

Örnekteki matris:

$$C = \begin{pmatrix} 0.616 & 0.615 \\ 0.615 & 0.716 \end{pmatrix}$$

Ana köşegen varyanslardır: $x$'in varyansı 0.616, $y$'nin 0.716. $x$ ile $y$'nin kovaryansı 0.615'tir (python ile doğrulandı: 0.6166, 0.6154, 0.7166).

### 9.4 Adım 4: Öz değer ve öz vektörleri hesapla

$2 \times 2$'lik kovaryans matrisinin iki öz değeri ve iki öz vektörü vardır. Öz değerler $0.049$ ve $1.28$'dir. Biri diğerinden belirgin biçimde küçüktür; bu, verinin bir eksen doğrultusunda değişiminin çok büyük, öbür eksen doğrultusunda çok küçük olduğunu gösterir.

Öz vektörler bir matrisin sütunları olarak verilmiştir (ekrandan, 02:25:00):

$$\text{öz vektörler} = \begin{pmatrix} -0.735178656 & -0.677873399 \\ 0.677873399 & -0.735178656 \end{pmatrix}$$

Birinci sütun $u_1 = (-0.735, 0.678)$, $\lambda_1 = 0.049$'a; ikinci sütun $u_2 = (-0.678, -0.735)$, $\lambda_2 = 1.28$'e karşılık gelir. Dokümana göre bunlar birim öz vektörlerdir, yani uzunlukları 1'dir. Hoca öz vektörler için $\mathbf{x}$ yerine yaygın olarak $u$ harfinin de kullanıldığını söyledi.

### 9.5 Adım 5: Bileşenleri seç ve öz nitelik vektörünü oluştur

Dokümandaki çizimde ortalaması çıkarılmış veri artı işaretleriyle, öz vektörler kesikli çizgilerle gösterilmiştir (ekrandan, 02:30:00). Hoca bu iki çizgiyi yeni koordinat düzlemi olarak düşünmeyi önerdi ve örneklerin her iki eksene izdüşümünü çizdi:

- $u_2$ ekseni üzerine izdüşüm alındığında örneklerin değişim aralığı çok geniştir.
- $u_1$ ekseni üzerine izdüşüm alındığında aralık dardır ve noktalar iç içe geçer.

> **Hocanın vurgusu:** Buradaki en büyük kilit nokta şu: örnekleri birbirinden ayırt etmek için onları olabildiğince geniş bir aralıkta ifade etmek idealdir.

Bu yüzden değişimin fazla olduğu $u_2$ ekseni daha değerlidir. Yalnız $u_2$ üzerine izdüşüm alınarak veri tek bir boyutla ifade edilebilir; iki boyuttan bire inilir.

### 9.6 Dönüşümün matrisle yapılması

Hoca dönüşümü tablette gösterdi (ekrandan, 02:35:00):

```text
DataAdjust (10x2)  x  [ u1  u2 ]  =  yeni koordinatlar (10x2)

u1 = (-0.735, 0.677)   lambda1 = 0.049
u2 = (-0.677, -0.735)  lambda2 = 1.28
```

DataAdjust matrisinin birinci satırı (birinci örneğin $x$, $y$ değerleri) $u_1$ ile çarpılınca o örneğin $u_1$ üzerindeki izdüşümü, $u_2$ ile çarpılınca $u_2$ üzerindeki izdüşümü elde edilir. Bütün satırlar için bu yapıldığında $xy$ düzlemindeki veri $u_1 u_2$ düzlemine taşınmış olur. Sonuç yine $10 \times 2$'lik bir matristir; ama $u_2$ ile ilişkili $\lambda_2 = 1.28$, $u_1$ ile ilişkili $\lambda_1 = 0.049$'dan çok büyük olduğu için veri yalnız $u_2$ sütunuyla temsil edilir. Öz değer, hangi eksende dağılımın daha büyük olduğunu gösterir.

Böylece önce bir birleştirme (composition), sonra bir indirgeme (reduction) yapılmış olur. Bu çarpım tam olarak $xy$ düzleminden $u_1 u_2$ düzlemine olan dönüşümü (transformation) gösterir.

### 9.7 Kaç bileşen seçilmeli?

**Soru (hoca):** Veri iki değil beş boyutlu olsaydı? Dönüşümle yine beş boyutlu başka bir uzaya geçilir. Hangi bileşenler ve kaç bileşen seçilecek?

Cevap öz değerlerin sıralanmasıdır. Öz değerler büyükten küçüğe sıralanır: $\lambda_1 > \lambda_2 > \lambda_3 > \dots$ (5 tane). Sonra birikimli oran bir eşikle karşılaştırılır:

$$\frac{\lambda_1}{\sum_{i=1}^{5}\lambda_i} \geq 0.95 \;?$$

Tek bileşen bu eşiği sağlamıyorsa sıradaki öz değer eklenir:

$$\frac{\lambda_1 + \lambda_2}{\sum_{i=1}^{5}\lambda_i} \geq 0.95 \;?$$

Sağlıyorsa iki bileşen yeterlidir: veri, yeni öz nitelik uzayında $u_1$ ve $u_2$ vektörleri üzerindeki konumlarıyla iki boyuta indirgenir. Gerekseydi $\lambda_3$ de eklenip üç boyutlu bir uzaya geçilirdi. Böylece hem dönüştürme hem azaltma yapılmış olur.

> **Ders sonrası not:** Derste iki boyutlu örnek için bu oran hesaplanmadı. Örneğin öz değerleriyle python ile hesaplanınca $1.284 / (1.284 + 0.049) \approx 0.963$ çıkar; 0.95 eşiğine göre tek bileşen yeterlidir.

**Soru (öğrenci):** İlk iki öz değerin toplamı eşiği geçti ve iki vektör yeterli dedik. Dördüncü ve beşinci bileşenlere hiç bakmıyor muyuz? Onların katkısı daha anlamlı bir fark yaratabilir mi? **Cevap:** Hayır. 0.95 eşiği "orijinal veriye %95 benzer bir yapı ürettin" demektir. $\lambda_4$ ve $\lambda_5$'i katmak yalnız %5'lik bir katkı sağlar. Amaç öz nitelik azaltmak olduğu için bu küçük kayıp kabul edilir; $u_4$ ve $u_5$ üzerindeki izdüşümler veri setine katılmaz. Eşik kullanıcının kararıdır; 0.98 seçilirse belki $\lambda_3$ de eklenir, ama yine de 5 boyuttan 3'e inilmiş olur. Bir başka öğrenci, öz değerler büyükten küçüğe sıralandığı için sonrakilerin katkısının ilk ikisinden büyük olamayacağını ekledi; hoca bunu onayladı ve kalan bileşenlerin yalnız %2-3'lük bir katkı sağladığını söyledi.

Hoca veriyi bir bulut olarak çevreleyip PCA'nın en büyük özelliğinin, verinin dağılımının en yoğun olduğu eksene dönüşüm yapması olduğunu gösterdi (ekrandan, 02:45:00). Öz değerlere göre sıralanan öz vektörlerden ilki verinin dağılımı hakkında zaten büyük ölçüde bilgi verir; bu yüzden genelde bir ya da iki eksene indirgemek yeterli olur.

> **Ders sonrası not:** Hoca bulut çizimini anlatırken en büyük dağılımın eksenine "$U_1$ ekseni" dedi (02:44:34); kendi önceki adlandırmasında bu eksen $u_2$ idi ($\lambda_2 = 1.28$). Sıralanmış öz değerlere göre bakıldığında bu eksen birinci bileşendir; hocanın sözü büyük olasılıkla bu sıralamaya göredir.

## 10. PCA'nın Sınırlamaları ve LDA

### 10.1 Öz niteliklerin anlamını kaybetmesi

$u_1$, $u_2$, $u_3$ öz vektörleri yeni koordinat uzayını oluşturur ve bu uzayda değişkenler tamamen farklılaşır. Girişteki veri setinde $x$ ve $y$ örneğin kişilerin yaşları, gelirleri ya da tıbbi bir veri setinde kan ölçümleri gibi sayısal değerlerdi. Yeni uzaya dönüştürülünce bu değerler artık yaş ya da kan ölçümü olmaktan çıkar; ilk öz niteliklerin karıştırılmış bir biçimi olan yeni bir öz nitelik elde edilir.

Bu yüzden PCA ile boyut azaltma bazen tercih edilmeyebilir. Başlangıçta kandaki alyuvar sayısı üzerinden değerlendirme yapılırken, artık ne olduğu tarif edilemeyen bir öz nitelik üretilmiş olur. Örneğin bir tıp uzmanı için bu pek kabul edilebilir değildir; bir öz nitelik karar ağacına konduğunda insanlar onun ne olduğunu bilmek ister.

> **Hocanın vurgusu:** Temel bileşen analizi öz niteliğin anlamını kaybetmemize sebep olur. Yine de veriyle uğraşan kişilerin başta yapması gereken önemli bir işlem olarak görülür.

### 10.2 Sınıf bilgisinin kullanılmaması

Hoca aynı çizim üzerinde örnekleri iki sınıfa ayırdı: bir grup mavi, diğer grup yeşil (ekrandan, 02:50:00). Sonra sordu: sınıf etiketi göz önüne alınınca hangi eksen sınıfları ayırt etmede daha etkilidir?

- Sınıf etiketine bakmadan PCA yapılsaydı büyük öz değerli $u_2$ eksenine ($\lambda_2 = 1.28$) izdüşüm alınacaktı. Ama $u_2$ üzerinde örnekler "yeşil, mavi, yeşil, mavi" diye sırayla dizilir; veri yeşilleri mavilerden ayırt etme yeteneğini kaybeder.
- Küçük öz değerli $u_1$ eksenine ($\lambda_1 \approx 0.049$) izdüşüm alınsaydı mavi örnekler eksenin bir tarafında, yeşil örnekler öbür tarafında toplanır; ayırt edicilik daha fazladır.

**Soru (öğrenci):** Bana $u_2$ mavileri ve yeşilleri daha iyi ayırıyormuş gibi geldi; siz sola yatık çizginin daha net ayırdığını söylediniz. **Cevap:** $u_2$ üzerinde "sıfırdan küçük olanlar mavi, büyük olanlar yeşil" denemez, çünkü örnekler bir o sınıftan bir bu sınıftan gelir. $u_1$ ekseninde ise sıfırın bir tarafındakiler mavi, öbür tarafındakiler yeşil denebilir. Ama PCA kullanıldığında $u_1$ veri setinden atıldı ve veri yalnız $u_2$ ile temsil edildi; yani faydalı bir öz nitelik silinmiş oldu.

> **Ders sonrası not:** Karedeki işaretlemeye göre örnekler python ile $u_1$'e izdüşürüldüğünde, ana eksen üzerinde duran iki nokta ($(-0.81, -0.81)$ ve $(-0.31, -0.31)$) sıfıra çok yakın düşer ($\approx 0.05$ ve $\approx 0.02$) ve ikisi de aynı tarafta kalır. Ayrım büyük olasılıkla hocanın kabaca yaptığı bir çizime dayanır; ana fikir (PCA'nın attığı eksenin sınıfları ayırabileceği) bundan etkilenmez.

PCA dağılımın yalnız yönelimine bakarak karar verir ve sınıf bilgisini hiç kullanmaz. Bu yüzden sınıf etiketli veride her zaman iyi sonuç vermez.

> **Hocanın vurgusu:** Sınıf etiketi varsa, temel bileşen analizi yerine doğrusal diskriminant analizi (linear discriminant analysis, LDA) kullanmak çok daha mantıklıdır.

> **Ek bilgi (derste anlatılmadı):** LDA, izdüşüm eksenini sınıflar arası ayrımı en büyük, sınıf içi yayılımı en küçük yapacak şekilde seçer. Bu yüzden PCA'nın aksine sınıf etiketini doğrudan kullanır.

## Örnek Sorular

### Soru 1: Kategorik veride benzerlik matrisi

(ekrandan, 00:30:00; derste birlikte çözüldü, 00:32:06 - 00:37:43)

Üç kategorik öz nitelikli şu veri setinin Hamming benzerliğine göre $5 \times 5$ benzerlik matrisini oluşturun: $R_1 = (A, X, 1)$, $R_2 = (B, Y, 2)$, $R_3 = (C, Y, 2)$, $R_4 = (B, X, 1)$, $R_5 = (C, Z, 3)$.

**Çözüm (derste verildi):** Köşegen 1, matris simetrik. Üst üçgen: $S_{12} = 0$, $S_{13} = 0$, $S_{14} = 2/3$, $S_{15} = 0$, $S_{23} = 2/3$, $S_{24} = 1/3$, $S_{25} = 0$, $S_{34} = 0$, $S_{35} = 1/3$, $S_{45} = 0$.

### Soru 2: Benzerlik matrisinin köşegeni

(derste sözlü, 00:32:56)

Benzerlik matrisinin ana köşegenindeki sayılar ne olur?

**Çözüm (derste verildi):** 1 olur; her örneğin kendisine benzerliği tamdır (%100).

### Soru 3: Dört eşit olasılıklı sonuç için entropi

(derste sözlü, 00:53:36; ekrandan, 00:55:00)

Dört sonuçlu bir deneyde her sonucun olasılığı eşitse entropi en çok kaç olur?

**Çözüm (derste verildi):** $H = -4 \cdot \frac{1}{4}\log_2\frac{1}{4} = 2$ bit. Dört sınıfı kodlamak için 2 bit yeterlidir.

### Soru 4: $1 - S_{ij}$ teriminin anlamı

(derste sözlü, 01:14:25)

Etiketsiz veri için tanımlanan entropi formülünde $1 - S_{ij}$ neyi temsil eder?

**Çözüm (derste verildi):** İki örnek arasındaki benzeşmeme (benzememe) oranını.

### Soru 5: Entropi dışında eğiticisiz öz nitelik seçimi

(derste sözlü, 01:22:07)

Sınıf etiketi olmayan veride öz nitelik seçerken entropi dışında ne kullanılabilir?

**Çözüm (derste verildi):** Öz nitelikler arası korelasyon. Birbiriyle yüksek korelasyonlu öz niteliklerden yalnız biri tutulur, diğerleri elenir; veri aynı bilgiyi taşımaya devam eder.

### Soru 6: Hangi dizinin standart sapması büyük?

(ekrandan, 01:30:00; derste sözlü, 01:31:49)

$[0, 8, 12, 20]$ ve $[8, 9, 11, 12]$ dizilerinin ortalaması aynıdır. Hangisinin standart sapması daha büyüktür?

**Çözüm (derste verildi):** Birincisinin. (Python ile: $s_1 \approx 8.33$, $s_2 \approx 1.83$.)

### Soru 7: Çalışma saati-not verisi

(ekrandan, 01:40:00; derste sözlü, 01:36:12 ve 01:41:54)

Tablodaki çalışma saati-not veri setinde kaç örnek ve kaç öz nitelik vardır? Kovaryans negatif çıksaydı ne söylenirdi?

**Çözüm (derste verildi):** 12 örnek, 2 öz nitelik. Negatif kovaryans iki değişken arasında ters orantı olduğunu gösterir.

### Soru 8: Kovaryans matrisinin köşegeni ve boyutu

(derste sözlü, 01:43:23 ve 02:21:24)

Kovaryans matrisinin ana köşegeni neyi gösterir? İki boyutlu, 10 örnekli bir veri setinde kovaryans matrisi kaça kaç olur?

**Çözüm (derste verildi):** Ana köşegen değişkenlerin varyanslarıdır. Matrisin boyutu öz nitelik sayısına eşittir: $2 \times 2$.

### Soru 9: Öz değer ve öz vektör

(ekrandan, 01:55:00)

$A = \begin{pmatrix}2&1\\1&2\end{pmatrix}$ matrisinin öz değerlerini ve öz vektör doğrultularını bulun.

**Çözüm (derste verildi):** $(2-\lambda)^2 - 1 = 0 \Rightarrow \lambda_1 = 1$, $\lambda_2 = 3$. $\lambda = 3$ için $x = y$, yani $(1, 1)$ doğrultusu; $\lambda = 1$ için $x = -y$, yani $(1, -1)$ doğrultusu. İki öz vektör birbirine diktir.

### Soru 10: Sınıf etiketli veride hangi eksen?

(ekrandan, 02:50:00; derste sözlü, 02:47:01)

PCA örneğindeki noktalar iki sınıfa ayrılmışsa, sınıfları ayırt etmede hangi eksen daha etkilidir?

**Çözüm (derste verildi):** Küçük öz değerli eksen; bu eksene izdüşümde sınıflar iki tarafa ayrılır, büyük öz değerli eksende ise karışır. PCA bu ekseni attığı için sınıf etiketli veride LDA daha uygundur.

## Dersin Toparlaması

Bu derste veri indirgemenin iki yolu tamamlandı. Öz nitelik seçiminde, sınıf etiketi olmayan veri için entropiye dayalı sıralama görüldü: örnekler arası benzerlik nümerik veride (normalize) Öklid mesafesinden $S = e^{-\alpha D}$ dönüşümüyle, kategorik veride eşleşen öz nitelik oranıyla hesaplanır; benzerlik matrisinin üst üçgeninden bir entropi tanımlanır ve çıkarıldığında entropiyi en az değiştiren öz nitelik adım adım listenin sonuna atılır. Korelasyona dayalı eleme de eğiticisiz bir alternatif olarak tartışıldı.

İkinci yolda öz nitelik birleştirme için temel bileşen analizi işlendi. Standart sapma, kovaryans, kovaryans matrisi ve öz değer-öz vektör hesabı hatırlatıldıktan sonra PCA beş adımda uygulandı: ortalamayı çıkar, kovaryans matrisini kur, öz değer ve öz vektörleri bul, bileşenleri öz değere göre sırala ve veriyi seçilen öz vektörlere izdüşür. PCA'nın öz niteliklerin anlamını yok ettiği ve sınıf bilgisini kullanmadığı, bu yüzden etiketli veride LDA'nın daha uygun olduğu vurgulandı. Hoca bir sonraki derste değer indirgeme (value reduction) konusuna geçileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
