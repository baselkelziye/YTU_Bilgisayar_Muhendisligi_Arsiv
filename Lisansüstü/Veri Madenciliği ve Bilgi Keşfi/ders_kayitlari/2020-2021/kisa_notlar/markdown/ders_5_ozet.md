# Ders 5 Çalışma Özeti

## Genel Konular

- Değer indirgeme (values reduction) ve öz nitelik ayrıklaştırma (feature discretization)
  - Veri indirgemenin ikinci grup tekniği, bir öz niteliğin aldığı ayrık değer sayısını azaltır. Sürekli (nümerik) bir öz niteliğin değerleri az sayıda aralığa bölünür ve her aralık tek bir sembolle temsil edilir (ekrandan, 00:05:00).
  - Faydası: veri tanımı ve veri madenciliği sonuçları sadeleşir, anlaşılması kolaylaşır; ayrık değerlerle çalışan daha fazla yöntem uygulanabilir hale gelir.
  - "Eski usul" (old fashioned) ayrıklaştırmada aralıklar bir kişinin ön bilgisiyle elle belirlenir. Örnek: 0-150 arası yaş; çocukluk, ergenlik, yetişkinlik, orta yaş ve yaşlılık diye bölünür. Kesim noktaları (cut-off points) özneldir.
  - Bugün bu kararın sisteme otomatik verdirilmesi istenir. Bunun için iki soru cevaplanmalıdır: kesim noktaları nerede olacak, her aralığı hangi temsilci değer (representative value) gösterecek.
  - Temsilci değer kategorik bir ad (çocuk, ergen, yetişkin; low, medium, high) ya da 1, 2, 3, 4 gibi bir kukla değişken (dummy variable) olabilir.
  - Daha önce görülen veri yumuşatma (data smoothing) da değer indirgemede kullanılabilir: değerler sıralanır, eşit frekanslı bölmeleme (equal frequency partitioning) ile aralıklara konur, her aralık ortalama, medyan ya da sınır değerleriyle temsil edilir.
- ChiMerge tekniği
  - Bir öz niteliğin aralıklarının kalitesini $\chi^2$ istatistiğiyle analiz eden otomatik bir ayrıklaştırma algoritmasıdır (ekrandan, 00:10:00).
  - Birbirine komşu iki aralıktaki verinin dağılımını, örneklerin sınıf etiketlerine göre karşılaştırır. Sınıf etiketi gerektirdiği için gözetimli (supervised) bir yöntemdir.
  - $\chi^2$ testi çıkış sınıfının aralıklardan bağımsız olduğunu söylüyorsa aralıklar birleştirilir; aksi halde aralıklar arasındaki fark istatistiksel olarak anlamlıdır ve birleştirme yapılmaz.
  - Üç adım:
    - Nümerik öz nitelik küçükten büyüğe sıralanır.
    - Her aralıkta tek bir değer olacak şekilde başlangıç aralıkları kurulur.
    - Komşu aralık çiftleri için $\chi^2$ hesaplanır; en küçük $\chi^2$'li çift eşik değerinin altındaysa birleştirilir. Her iterasyonda yalnız bir birleştirme yapılır, sonra testler tekrarlanır.
- $\chi^2$ testi ve olumsallık tablosu (contingency table)
  - İki aralık ve $k$ sınıf için $2 \times k$ tablo kurulur. $A_{ij}$: $i$. aralıkta $j$. sınıfa ait örnek sayısı; $R_i$: $i$. aralıktaki örnek sayısı (satır toplamı); $C_j$: $j$. sınıfa ait örnek sayısı (sütun toplamı); $N$: iki aralıktaki toplam örnek sayısı (ekrandan, 00:15:00).
  - Beklenen frekans: $E_{ij} = \dfrac{R_i \cdot C_j}{N}$.
  - Test: $\chi^2 = \displaystyle\sum_{i=1}^{2}\sum_{j=1}^{k} \frac{(A_{ij} - E_{ij})^2}{E_{ij}}$.
  - $E_{ij} = 0$ çıkarsa sıfıra bölmeyi önlemek için küçük bir değer (örnekte 0.1) kullanılır.
  - Eşik değeri, serbestlik derecesi $d = 1$ için 2.706 alınmıştır.
- ChiMerge örneği (12 örnek, tek sürekli öz nitelik F, sınıf etiketi K)
  - Sıralı F değerleri ve sınıfları: 1(1), 3(2), 7(1), 8(1), 9(1), 11(2), 23(2), 37(1), 39(2), 45(1), 46(1), 59(1) (ekrandan, 00:25:00).
  - Başlangıç sınırları komşu değerlerin orta noktasından seçildi: 0, 2, 5, 7.5, 8.5, 10, 17, 30, 38, 42, 45.5, 52.5, 60.
  - $[7.5, 8.5]$ ile $[8.5, 10]$: $\chi^2 = 0.2 < 2.706$, birleştirilir; yeni aralık $[7.5, 10]$ (ekrandan, 00:40:00).
  - İlerleyen bir adımda $[0, 7.5]$ ile $[7.5, 10]$: $\chi^2 \approx 0.834$, birleştirilir.
  - Sonuçta üç aralık kalır: $[0, 10]$, $[10, 42]$, $[42, 60]$.
  - $[0, 10]$ ile $[10, 42]$: $\chi^2 = 2.72 > 2.706$, birleştirme önerilmez (ekrandan, 00:50:00).
- Sınıflandırmaya geçiş: Bayes sınıflandırıcı
  - Veri ön işleme bölümü bitti; sınıflandırma (classification) başlığına geçildi. Slaytlar "Introduction to Data Mining, 2nd Edition" (Tan, Steinbach, Karpatne, Kumar) kitabının "Classification: Alternative Techniques / Bayesian Classifiers" bölümünden (ekrandan, 01:10:00).
  - Koşullu olasılık: $P(Y \mid X) = \dfrac{P(X, Y)}{P(X)}$. Bayes teoremi: $P(Y \mid X) = \dfrac{P(X \mid Y)\,P(Y)}{P(X)}$.
  - Menenjit örneği: menenjit hastalarının %50'sinde boyun tutulması görülür; $P(M) = 1/50000$, $P(S) = 1/20$. Boyun tutulması olan bir hastanın menenjit olma olasılığı $P(M \mid S) = \dfrac{P(S \mid M)P(M)}{P(S)}$ ile bulunur.
  - Sınıflandırmada her öz nitelik ve sınıf etiketi rastgele değişken kabul edilir. Öz nitelikleri $(X_1, \dots, X_d)$ olan bir kayıt için $P(Y \mid X_1, \dots, X_d)$'yi en büyük yapan $Y$ değeri sınıf olarak seçilir (ekrandan, 01:15:00).
- Naive Bayes sınıflandırıcı
  - Öz nitelikler sınıf verildiğinde koşullu bağımsız (conditionally independent) kabul edilir: $P(X_1, \dots, X_d \mid Y_j) = \prod_i P(X_i \mid Y_j)$.
  - Koşullu bağımsızlık örneği: kol boyu ve okuma becerisi. Küçük çocukların kolu kısa, okuma becerisi sınırlıdır; ama yaş sabit tutulunca ikisi arasında ilişki yoktur, yani yaş verildiğinde koşullu bağımsızdırlar.
  - Kategorik öz niteliklerde $P(X_i \mid Y)$ tablodan sayılarak bulunur.
  - Sürekli öz niteliklerde öz niteliğin her sınıf içinde normal (Gauss) dağıldığı varsayılır: $P(X_i \mid Y_j) = \dfrac{1}{\sqrt{2\pi\sigma_{ij}^2}}\, e^{-\frac{(X_i - \mu_{ij})^2}{2\sigma_{ij}^2}}$. Her (öz nitelik, sınıf) çifti için ayrı ortalama ve varyans hesaplanır (ekrandan, 01:35:00).
  - $P(X)$ iki sınıf için de aynı olduğu için hesaplanmaz; yalnız $P(X \mid Y)P(Y)$ karşılaştırılır.
- Kredi verisi örneği (10 kayıt: Refund, Marital Status, Taxable Income, Evade)
  - Test kaydı: $X = (\text{Refund} = \text{No}, \text{Divorced}, \text{Income} = 120\text{K})$ (ekrandan, 01:20:00).
  - $P(\text{Yes}) = 3/10$, $P(\text{No}) = 7/10$.
  - $P(X \mid \text{No}) = 4/7 \times 1/7 \times 0.0072 \approx 0.0006$; $P(X \mid \text{Yes}) = 1 \times 1/3 \times 1.2 \times 10^{-9} = 4 \times 10^{-10}$ (ekrandan, 01:45:00).
  - $P(X \mid \text{No})P(\text{No}) > P(X \mid \text{Yes})P(\text{Yes})$, sınıf = No.
- Sıfır olasılık sorunu ve Laplace düzeltmesi
  - 7 numaralı kayıt silinirse No sınıfında hiç "Divorced" kalmaz, $P(\text{Divorced} \mid \text{No}) = 0$ olur ve bütün çarpım sıfırlanır (ekrandan, 01:55:00).
  - Bunu önlemek için sayılar birer artırılarak dengeleme yapılır: Laplace düzeltmesi (Laplace adjustment).
  - Öz nitelikler bağımsız değilse Bayes inanç ağı (Bayesian belief network) gibi başka bir teknik kullanılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- ChiMerge gözetimli bir yöntemdir
  - Komşu aralıkların sınıf etiketlerine bakarak birleştirme kararı verdiği için sınıf etiketine ihtiyaç duyar.
- Her iterasyonda yalnız bir birleştirme
  - Bütün komşu çiftler için test yapılır, yalnız en küçük $\chi^2$'li çift birleştirilir. Birleşen aralığın üst ve alt komşularıyla ilişkisi değiştiği için testler her adımda yeniden hesaplanır.
- Eşik değeri esnetilebilir
  - 2.706, $\chi^2$ dağılım tablosundan seçilmiş bir değerdir. Sonunda çok fazla aralık kalıyorsa eşik büyütülerek daha az sayıda, daha geniş aralık elde edilebilir.
- Sıfıra bölme
  - $E_{ij} = 0$ ise 0.1 ya da 0.01 gibi sıfıra çok yakın küçük bir değer seçilir. Amaç küçük bir değeri ihmal ederek işlemin sonucunu alabilmektir.
- Naive Bayes'in temel kabulü
  - Olasılığın öz nitelik olasılıklarının çarpımı olarak yazılabilmesi için öz niteliklerin koşullu bağımsız olması gerekir. "Naive" (saf) adı bu kabulden gelir.
- Olasılıkları tablo üzerinden çıkarın
  - Hoca, her kategorik öz nitelik için sınıf etiketine göre bir sayım tablosu kurmayı önerdi (örneğin Refund için Yes sınıfında yes = 0, no = 3; No sınıfında yes = 3, no = 4). Satır toplamlarının sınıf sayılarına (3 ve 7) eşit çıkması sayımın kontrolüdür; böylece hata yapma ihtimali azalır.
- Aralık verilmiş öz nitelik kategorik gibi kullanılır
  - Öz nitelik aralıklar halinde verilmişse (100-120 "low", 120-130 "medium" gibi) normal dağılım kullanılmaz, kategorik öz nitelik gibi sayılır. Tek tek sürekli değerler varsa normal dağılım kullanılır.
- Bayes inanç ağını araştırın
  - Hoca, lisansüstü derste konunun devamının öğrencinin araştırmasıyla tamamlanması gerektiğini belirterek Bayesian belief network konusunu örnekleriyle incelemeyi önerdi.

## Kısa Tekrar Notları

- Ayrıklaştırma: sürekli öz nitelik → az sayıda aralık → her aralığa bir sembol (ad ya da kukla sayı).
- ChiMerge: sırala, her değere bir aralık kur, komşu aralıkları $\chi^2$ ile test et, en küçük $\chi^2 <$ eşik ise birleştir, tekrarla.
- $E_{ij} = R_i C_j / N$; $\chi^2 = \sum\sum (A_{ij} - E_{ij})^2 / E_{ij}$; $E_{ij} = 0$ ise 0.1.
- Eşik: $d = 1$ için 2.706; esnetilebilir.
- Örnek sonucu: $[0,10]$, $[10,42]$, $[42,60]$; $[0,10]$-$[10,42]$ için $\chi^2 = 2.72 > 2.706$.
- Bayes: $P(Y \mid X) = P(X \mid Y)P(Y)/P(X)$; en büyük sonsal olasılıklı sınıf seçilir; $P(X)$ ortak olduğu için hesaplanmaz.
- Naive Bayes: koşullu bağımsızlık → $P(X \mid Y) = \prod_i P(X_i \mid Y)$.
- Sürekli öz nitelik: sınıf içi ortalama ve varyansla Gauss yoğunluğu.
- Örnek: $P(\text{Income}=120 \mid \text{No}) = 0.0072$ (ortalama 110, varyans 2975); test kaydı No sınıfına atanır.
- Sıfır olasılık tüm çarpımı sıfırlar → Laplace düzeltmesi.
- Bağımsızlık yoksa: Bayesian belief network.

## Detaylı Açıklamalar

- **Değer indirgeme neden gerekli?** Veri indirgemede öz nitelik sayısını azaltan öz nitelik seçimi ve öz nitelik birleştirme yöntemleri daha önce görülmüştü. Değer indirgeme ise bir öz niteliğin aldığı farklı değerlerin sayısını azaltır. Sürekli bir öz nitelik, örneğin yaş, çok sayıda farklı değer alır; bunları tek tek kullanmak yerine aralıklara bölüp her aralığa bir ad vermek veriyi sadeleştirir. Elle yapılan bölmede kesim noktaları kişiden kişiye değişir; yaş gibi sosyal bir bilgide bile çocukluğun ya da ergenliğin nerede başlayıp bittiğine karar vermek kolay değildir. Bu nedenle kesim noktalarının veriden otomatik bulunması istenir.

- **ChiMerge'de başlangıç aralıkları:** Örnekteki 12 değer sıralıdır. Her aralıkta tek bir değer kalacak şekilde, komşu iki değerin tam ortası sınır seçilir: 1 ile 3 arası 2, 3 ile 7 arası 5, 7 ile 8 arası 7.5, 8 ile 9 arası 8.5, 9 ile 11 arası 10, 11 ile 23 arası 17, 23 ile 37 arası 30, 37 ile 39 arası 38, 39 ile 45 arası 42, 45 ile 46 arası 45.5, 46 ile 59 arası 52.5. Alt uç 0, üst uç 60 alınır.

- **Sezgisel tahmin:** Hoca hesaplamaya geçmeden önce, aynı sınıftan örneklerin aynı aralıkta toplanması hedefiyle kesim noktalarının nereye konacağını sordu. Bir öğrenci ilk kesimi 5'e koyacağını söyledi. Algoritma bu sezgisel değerlendirmeyi istatistiksel bir ölçütle yapar.

- **Birinci test, $[7.5, 8.5]$ ile $[8.5, 10]$:** Her iki aralıkta birer örnek vardır (8 ve 9), ikisi de sınıf 1'dir. Tablo: $A_{11} = 1$, $A_{12} = 0$, $A_{21} = 1$, $A_{22} = 0$; $R_1 = R_2 = 1$, $C_1 = 2$, $C_2 = 0$, $N = 2$. $E_{11} = E_{21} = 1 \cdot 2 / 2 = 1$; $E_{12} = E_{22} = 0$ olduğundan 0.1 alınır. $\chi^2 = (1-1)^2/1 + (0-0.1)^2/0.1 + (1-1)^2/1 + (0-0.1)^2/0.1 = 0.2$ (ekrandan, 00:40:00). $0.2 < 2.706$ olduğu için sınıf frekanslarında anlamlı fark yoktur, aralıklar $[7.5, 10]$ olarak birleştirilebilir.
  - **Ders sonrası not:** Slayttaki tabloda önce $C_1 = 1$ yazıyordu; hoca bunu $C_1 = 2$ olarak düzeltti (00:36:04). Slayttaki genel formülde $(A_{ij} - E_{ij})/E_{ij}$ yazıyor, kare eksik; doğrusu $(A_{ij} - E_{ij})^2/E_{ij}$'dir ve slayttaki sayısal hesap da kareli formülle yapılmıştır.
  - **Ders sonrası not:** Slayt 33'te birleştirmenin "$X^2 >$ threshold" iken yapılacağı yazıyor; derste anlatılan kural ve örnekler, birleştirmenin $\chi^2$ eşiğin **altında** iken yapıldığını gösterir.

- **Ara adım, $[0, 7.5]$ ile $[7.5, 10]$:** Birkaç birleştirmeden sonra $[0, 7.5]$ aralığında 1, 3, 7 değerleri (sınıf 1'den 2, sınıf 2'den 1 örnek), $[7.5, 10]$ aralığında 8, 9 değerleri (sınıf 1'den 2 örnek) vardır. $R_1 = 3$, $R_2 = 2$, $C_1 = 4$, $C_2 = 1$, $N = 5$. Hoca sonucu 0.834 olarak verdi; değer eşiğin altında olduğu için aralıklar birleştirilebilir. Python ile kontrolde $\chi^2 = 0.833$ çıkar; fark yuvarlamadandır.

- **Son test, $[0, 10]$ ile $[10, 42]$:** $[0,10]$'da sınıf 1'den 4, sınıf 2'den 1; $[10,42]$'de sınıf 1'den 1, sınıf 2'den 3 örnek vardır. $N = 9$. Beklenen frekanslar 2.78, 2.22, 2.22, 1.78 olur ve $\chi^2 = 2.72 > 2.706$ çıkar. Aralıklar arasındaki fark anlamlıdır, birleştirme önerilmez. Bu sonuç, sezgisel değerlendirmede de bu iki aralığın birleşmemesi gerektiği tahminiyle uyumludur.

- **Bayes sınıflandırıcının mantığı:** Eğitim verisinden sınıfların önsel olasılıkları $P(Y)$ ve her sınıf içinde öz niteliklerin olasılıkları $P(X_i \mid Y)$ çıkarılır. Test kaydı için her sınıfın sonsal olasılığı Bayes teoremiyle yazılır. Payda $P(X)$ bütün sınıflarda ortaktır, bu yüzden yalnız paylar karşılaştırılır ve en büyüğü veren sınıf atanır.

- **Kredi örneğinde Yes sınıfı:** Yes sınıfında 3 kayıt vardır (5, 8, 10). Üçünde de Refund = No olduğundan $P(\text{Refund}=\text{No} \mid \text{Yes}) = 3/3$; üçünden biri boşanmış olduğundan $P(\text{Divorced} \mid \text{Yes}) = 1/3$. Gelirler 95K, 85K, 90K; ortalama 90, varyans 25. Bu dağılımda 120 çok uzakta kaldığı için $P(\text{Income}=120 \mid \text{Yes}) \approx 1.2 \times 10^{-9}$ olur.

- **Kredi örneğinde No sınıfı:** No sınıfında 7 kayıt vardır. Refund = No olan 4 kayıt: $4/7$. Boşanmış 1 kayıt: $1/7$. Gelirler 125, 100, 70, 120, 60, 220, 75 (bin); ortalama 110, örneklem varyansı 2975, standart sapma 54.54. $P(\text{Income}=120 \mid \text{No}) = \dfrac{1}{\sqrt{2\pi}\cdot 54.54} e^{-\frac{(120-110)^2}{2 \cdot 2975}} = 0.0072$ (ekrandan, 01:35:00).

- **Karar:** $P(X \mid \text{No})P(\text{No}) \approx 0.0006 \times 0.7 \approx 4.1 \times 10^{-4}$, $P(X \mid \text{Yes})P(\text{Yes}) = 4 \times 10^{-10} \times 0.3 = 1.2 \times 10^{-10}$. No sınıfı çok daha büyük çıktığı için test kaydı "No" olarak etiketlenir. Değerler python ile doğrulandı.

- **Sıfır olasılık:** Bir öz nitelik değeri bir sınıfta hiç görülmemişse o koşullu olasılık sıfır olur ve çarpımın tamamı sıfırlanır; sınıflandırıcı diğer öz niteliklerdeki bilgiyi kaybeder. Slaytta 7 numaralı kaydın silindiği durumda $P(\text{Divorced} \mid \text{No}) = 0$ olur. Hoca bunun Laplace düzeltmesiyle, sayılar birer artırılarak giderildiğini anlattı.
  - **Ders sonrası not:** Bu slaytta (ekrandan, 01:55:00) Yes sınıfının gelir istatistiği de "If class = No: sample mean = 90" diye yazılmış; ikinci satır Yes sınıfına aittir. Aynı slayttaki No sınıfı gelir değerleri (ortalama 91, varyans 685) de büyük olasılıkla yuvarlanmış ya da hatalıdır: kalan altı No kaydından ortalama 91.67, örneklem varyansı 746.67 çıkar. Bu slayt derste ayrıntılı işlenmedi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
