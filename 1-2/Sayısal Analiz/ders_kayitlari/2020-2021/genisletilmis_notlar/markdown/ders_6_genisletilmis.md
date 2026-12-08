# Ders 6 Genişletilmiş Notu: Matris Tersi, Pseudo-Inverse ve Doğrusal Denklem Sistemleri: Cramer, Gauss ve Gauss-Jordan Eliminasyonu

> Bu not, ders kaydının altyazısından ve ekran görüntülerinden hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Proje için fonksiyon modellemesi: tekrar
- 2. Önceki quiz sorularına kısa bakış
- 3. Matrislerle ilgili tekrar ve düzeltmeler
- 4. Elementer satır işlemleri
- 5. Elementer satır işlemleriyle matrisin tersi
- 6. Kare olmayan matrislerin tersi: pseudo-inverse
- 7. Gauss-Jordan eliminasyonuyla matrisin tersi
- 8. Doğrusal denklem takımları
- 9. Cramer yöntemi
- 10. Gauss eliminasyon yöntemi
- 11. Gauss-Jordan eliminasyon yöntemi
- 12. Hazır kütüphaneyle çözüm
- 13. C ile ilgili sorular: dizi döndürme, kütüphaneler, transpoz
- Örnek Sorular
- Dersin Toparlaması

## 1. Proje için fonksiyon modellemesi: tekrar

Ders bir öğrencinin sorusuyla başladı: önceki derste anlatılan kök bulma yöntemlerini kodlarken fonksiyon girişte nasıl tanımlanacaktı? Hoca bunun bir önceki dersin başında anlatıldığını hatırlatıp kısaca özetledi.

Fonksiyon kullanıcıdan bir metin (string) olarak alınmaz. Bir polinomu tanımlamak için önce derecesi, sonra katsayıları tek tek alınır. Bunları saklamanın en mantıklı yolu dizidir, gerekirse matristir. Her fonksiyon türünün kendi parametreleri vardır:

- Polinom: katsayılar ve dereceler.
- Logaritma: taban, logaritmanın içindeki ifade ve öndeki katsayı.
- Trigonometrik fonksiyon: $3\sin(5x)$ gibi bir terimde sinüsün önündeki değer (3) ve parantez içindeki değer (5); iki ayrı katsayı.
- Üstel fonksiyon: $a \cdot b^x$ biçiminde.

### 1.1 Menü ile terim terim giriş

Hoca örnek olarak $3\sin(5x) + x^3 - 5x^2 - 7 = 0$ denklemini aldı (ekrandan, 00:05:00). Ekranda yazdığı menü şuydu:

```text
Fonksiyona eklenecek terimin türünü giriniz:
1 - Trigonometrik
2 - Polinom
3 - Logaritmik
4 - Üstel
```

Arktanjant gibi ters trigonometrik fonksiyonlara gerek olmadığını söyledi. Akış şöyle ilerler:

- Trigonometrik seçilirse alt tür sorulur: sinüs, kosinüs, tanjant, kotanjant (önce sinüs ve kosinüs modellenebilir).
- Sinüs seçildikten sonra "katsayı giriniz" (3) ve "açı giriniz" (5) sorulur. Hoca parantez içindekinin aslında derece değil açı olduğunu belirtti. Bu iki değer bir dizide saklanır.
- Ardından "terim eklemek ister misiniz? (E/H)" sorulur. Evet denirse ana menü yeniden gelir.
- Bu kez polinom seçilir, derecesi sorulur (3). Sonra sıfırıncı dereceden başlayarak her terimin katsayısı alınır: sıfırıncı dereceli terim $-7$, birinci dereceli $0$, ikinci dereceli $-5$, üçüncü dereceli $1$ (ekrandan, 00:10:00).
- Katsayılar dizide, dizinin indisi terimin derecesi olacak şekilde saklanır: $[-7,\ 0,\ -5,\ 1]$. Böylece derece ayrıca saklanmaz.
- Hayır denince elde $3\sin(5x)$ ve $x^3 - 5x^2 - 7$ parçaları hazırdır; programın ilk terimin sinüs, ikincinin polinom olduğunu bilmesi yeterlidir.

Hoca modellemede basitten başlayıp karmaşığa doğru ilerlemeyi önerdi. Ne kadar ayrıntılı analiz yapılırsa o kadar iyi olur; ama veri yapısı tasarımında bir sınır koymak istemedi. Söylediklerinin yalnız fikir vermek için olduğunu, tasarımı öğrencilerin düşünmesi gerektiğini belirtti. Bir öğrencinin önerdiği "polinom dizisini matris olarak saklamak" da olabilir dedi.

### 1.2 Logaritma ve üstel değerlerin hesaplanması

Logaritmik bir terimde de $x$'e bağlı bir ifade vardır ve iteratif yöntemde $x$'e değer verilerek gerçek değer hesaplanır. Örneğin $\log_{10} x$ modellenmiş ve arama $x = 5$'ten başlıyorsa önce $\log_{10} 5$, sonra $x$ güncellenince $\log_{10} 6$ hesaplanır. Bu değerler elle çözümde hesap makinesiyle bulunur; programda da C'nin matematik kütüphanesindeki logaritma ve $e^x$ fonksiyonları kullanılır.

Hoca bunu sınav örneğiyle bağladı: iteratif yöntemlerin ilerleyebilmesi için gerçek değerlere ihtiyaç vardır, bilinmeyen bir değeri yerine yazamazsınız. Elle çözümde hesap makinesinin yaptığı işi programda kütüphane fonksiyonları yapar.

### 1.3 Newton-Raphson için türev

**Soru:** Newton-Raphson'da türevi kullanıcı mı girecek?
**Cevap:** Girmesine gerek yok. Fonksiyonu aldıktan sonra türevini hesaplayan fonksiyonlar yazılabilir. Polinomun türevi diziden kolayca alınır. Sinüs için "sinüs türevi al" gibi bir fonksiyon yazılır; katsayıları tutan bir `double` dizisini alır ve içerideki sinüsü kosinüse çevirir.

Polinom türevi yeni bir dizide saklanır. $x^3 - 5x^2 - 7$ için $[-7,\ 0,\ -5,\ 1]$ dizisinden türevin dizisi $[0,\ -10,\ 3]$ olur, yani $3x^2 - 10x$. Derece bir azalır, $k$. indisteki katsayı $k$ ile çarpılıp $k-1$. indise yazılır. Hoca ayrıca $3\sin(5x^2)$ ya da $3\sin(e^x)$ gibi iç içe ifadelerin işi karmaşıklaştırdığını, projede yalnız tek değişkenli basit terimlerin ($\sin(5x)$ gibi) düşünülmesinin yeterli olduğunu söyledi.

## 2. Önceki quiz sorularına kısa bakış

Hoca bir önceki derste doğrusal olmayan denklemlerin çözümünün bittiğini hatırlatıp önceki quizin cevaplarını hızlıca gösterdi. Sorular öğrencilere farklı biçimlerde geldiği için cevaplar farklılık gösterebilirdi. Anlatılanlar (soru metinleri ekranda görülmedi):

- Bir kök bulma sorusunda önce fonksiyonun aralıkta sürekli olduğu kontrol edilir, sonra aralıkta işaret değişimi (sıfırdan geçiş) olup olmadığına bakılır. Ardından orta nokta 1,5'e, sonra 1 ile 1,5 arasında işaret değişimi olup olmadığına, sonra 1,25'e bakılır ve durma kriterine göre devam edilir.
- Durma koşullarıyla ilgili soruda verilen koşulların hepsi durma koşulu olarak kullanılabilir.
- İki eğrinin kesişme noktasını bulma sorusunda kesişme noktası ortak çözüm demektir: iki ifade birbirine eşitlenip tek bir denklem haline getirilir ve Newton-Raphson ile 4 noktasından başlanarak arama yapılır.

<!-- BELİRSİZ: Quiz sorularının metinleri ve denklemleri ekranda görülmedi; altyazıdaki "2-8-Sinus x artı 3 eşittir 0" ve "cevabımız 21" ifadeleri çözülemedi. -->

Hoca, sınav sorularının da bu tarzda olacağını, sayısal analizde kod yazılmayacağını, adım adım iteratif çözüm isteneceğini söyledi: "Şu yöntemle denklemin kökünü bulun, durma kriteri şu, kaç adım gidileceğini bulun."

## 3. Matrislerle ilgili tekrar ve düzeltmeler

Doğrusal denklem takımlarının çözümüne geçmeden önce matrisler kısaca tekrar edildi.

- **Ortogonal matris:** slayttaki tanımda bir yazım hatası düzeltildi. Ortogonal matris tersi transpozuna eşit olan matristir: $A^{-1} = A^T$.
- **Transpoz:** satırlar sütun, sütunlar satır olur (ekrandan, 00:20:00):

$$[A] = \begin{bmatrix} 1 & 2 & 3 \\ 4 & 5 & 6 \\ 7 & 8 & 9 \end{bmatrix}, \qquad [A]^T = \begin{bmatrix} 1 & 4 & 7 \\ 2 & 5 & 8 \\ 3 & 6 & 9 \end{bmatrix}$$

Hoca projede bu bölümden kodlanacak ilk basit işin transpoz almak olduğunu söyledi. Sonra kofaktör matrisi üzerinden ek (adjoint) matris hesaplanır ve ondan matrisin tersi bulunur. Ters alma kodunda matrisin kare ve determinantının sıfırdan farklı olması gerekir. Matrislerde toplama ve çıkarma da yapılabilir.

> **Ders sonrası not:** Hoca burada ek matrisin "transpozesine bölünerek" matrisin tersinin alındığını söyledi. Doğrusu ek matrisin determinanta bölünmesidir: $A^{-1} = \dfrac{\operatorname{adj}(A)}{\det A}$. Hoca ilerleyen dakikalarda bunu "ek matrisi oluşturup determinantına bölerek" diye doğru biçimde de söyledi.

### 3.1 Determinant ve kofaktör hesabının maliyeti

Kofaktör hesabında $A$ matrisinin $\alpha_{11}$ kofaktörü $(-1)^{1+1}$ ile, o elemanın satırı ve sütunu dışında kalan elemanların determinantının çarpımıdır. İç içe çok sayıda determinant hesabı olduğu için maliyetli bir işlemdir. $5 \times 5$ bir matriste her kofaktör için $4 \times 4$ determinant gerekir. Sarrus kuralı yalnız $3 \times 3$ matrislerde uygulanabilir, $4 \times 4$'te uygulanamaz.

### 3.2 $2 \times 2$ matrisin tersi için kısayol

Hoca bir kısayolu hatırlamaya çalıştı, öğrenciler tamamladı: $2 \times 2$ matriste köşegendeki iki elemanın (1. ve 4.) yeri değiştirilir, diğer ikisinin (2. ve 3.) işareti değiştirilir ve sonuç determinanta bölünür. Kod yazarken $2 \times 2$ matrisler için bu yol işe yarar; ama genel bir çözüm için kofaktör ve ek matris yolu kullanılmalıdır.

> **Ek bilgi (derste anlatılmadı):** Formül olarak: $\begin{bmatrix} a & b \\ c & d \end{bmatrix}^{-1} = \dfrac{1}{ad - bc}\begin{bmatrix} d & -b \\ -c & a \end{bmatrix}$.

## 4. Elementer satır işlemleri

Hoca elementer satır işlemlerinin denklem çözümünde neyi sağladığını lise düzeyindeki bir örnekle açıkladı:

$$2x + 3y = 8, \qquad 3x - y = 12$$

Bunu çözerken "ikinci denklemi 3 ile çarpalım, $y$'ler gitsin" denir. Elementer satır işlemleri bu işi $x$ ve $y$'leri yazmadan, yalnız katsayılarla ($2,\ 3,\ 8$ ve $3,\ -1,\ 12$) sistematik biçimde yapar. İki bilinmeyende iş kolaydır; ama 5 bilinmeyen olduğunda bir denklemi 3 ile çarpıp $y$'leri yok ederken $z$'ler ve $t$'ler birbirine karışır ve hiçbir zaman bir bilinmeyen düşürülemeyebilir. Satır işlemleri bilinmeyen düşürmeyi sistematik hale getirir.

Üç temel işlem (ekrandan, 00:30:00):

- Genişletilmiş matristeki bir satır istenen bir sayıyla çarpılabilir. Örnek: $2 \cdot S_1 \to S_1$.
- İki satırın yeri değiştirilebilir: $S_1 \leftrightarrow S_2$.
- Bir satır (ya da bir katı) başka bir satıra eklenebilir. Örnek: $S_3 \leftarrow S_3 + 3S_1$, yani üç tane $S_1$ $S_3$'ün üzerine eklenip sonuç yeniden $S_3$'e atanır.

Slayttaki ilk örnek:

$$\left[\begin{array}{ccc|c} 1 & 3 & -1 & 10 \\ 3 & -1 & 2 & 5 \\ 1 & 5 & 2 & -3 \end{array}\right] \xrightarrow{2 S_1 \to S_1} \left[\begin{array}{ccc|c} 2 & 6 & -2 & 20 \\ 3 & -1 & 2 & 5 \\ 1 & 5 & 2 & -3 \end{array}\right]$$

**Soru:** Satır değiştirme örneğinde sağ taraftaki 10 ile 5'in de yer değiştirmesi gerekmez mi?
**Cevap:** Evet. Slaytta yalnız katsayılar yer değiştirmiş, sağ taraf aynı kalmıştı; bu bir hatadır. Doğrusu:

$$\left[\begin{array}{ccc|c} 1 & 3 & -1 & 10 \\ 3 & -1 & 2 & 5 \\ 1 & 5 & 2 & -3 \end{array}\right] \xrightarrow{S_1 \leftrightarrow S_2} \left[\begin{array}{ccc|c} 3 & -1 & 2 & 5 \\ 1 & 3 & -1 & 10 \\ 1 & 5 & 2 & -3 \end{array}\right]$$

## 5. Elementer satır işlemleriyle matrisin tersi

Matrisin tersi ek matris yerine elementer satır işlemleriyle de bulunabilir. Fikir, bir matrisin birim matrisle çarpımı ile birim matrisin matrisin tersiyle ilişkisinden gelir (ekrandan, 00:25:00):

$$[A][I] \xrightarrow{\text{elementer işlemler}} [I][A]^{-1}$$

Verilen matris $A$ ile birim matris $I$ üzerinde aynı elementer satır işlemleri yapılır. $A$ birim matris haline gelirken birim matris $A$'nın tersine dönüşür. Slayttaki notlar:

- Sadece kare matrislerin tersi alınır.
- Her kare matrisin tersi olmayabilir. $A$ birim matris haline getirilirken bir satır tamamen 0 oluyorsa tersi alınamaz.
- Matris kare değilse, tersi alınmadan önce bir ön işlem uygulanmalıdır.

### 5.1 Bir satırın sıfır olması neden ters almayı engeller?

Hoca $\begin{bmatrix} 6 & 8 & 5 \\ 0 & 0 & 0 \\ 3 & 4 & 3 \end{bmatrix}$ matrisini örnek verdi. Sarrus kuralıyla determinant hesaplanırken her çarpımda sıfır satırdan bir eleman bulunur, bu yüzden bütün çarpımlar sıfırdır ve determinant sıfır olur. Bunun anlamı şudur: üç bilinmeyen var ama gerçekte iki denklem var. Üç bilinmeyenli bir sistem iki denklemle çözülemez; üçüncü denklemin sıfır olması çözüm için yeterli bilgi olmadığını söyler.

> **Hocanın vurgusu:** Matrisin tersini almanın ön koşulları (kare olması, determinantın sıfırdan farklı olması) kilit bilgilerdir. Yüksek lisans ya da doktora mülakatında veya bir iş görüşmesinde "matrisin tersini nasıl alırsınız?" diye sorulabilir.

### 5.2 Örnek: $2 \times 2$ matrisin tersi

Hoca bir $2 \times 2$ örneği adım adım çözdü. <!-- BELİRSİZ: Matris ekranda görülmedi; anlatımdaki işlemlerden $A = \begin{bmatrix} 1 & 2 \\ 3 & 4 \end{bmatrix}$ olduğu çıkarıldı. --> Amaç soldaki matrisi birim matrise çevirmektir.

- İkinci satırdaki 3'ü sıfırlamak için birinci satır 3 ile çarpılıp ikinci satırdan çıkarılır ($S_2 \leftarrow S_2 - 3S_1$). Sol taraf: $3 - 3 = 0$, $4 - 6 = -2$. Sağ taraf: $0 - 3 = -3$, $1 - 0 = 1$.
- İkinci satır $-1/2$ ile çarpılır: sol $[0,\ 1]$, sağ $[3/2,\ -1/2]$.
- İkinci satırın 2 katı birinci satırdan çıkarılır ($S_1 \leftarrow S_1 - 2S_2$): sol $[1,\ 0]$, sağ $[1 - 3,\ 0 + 1] = [-2,\ 1]$.

$$A^{-1} = \begin{bmatrix} -2 & 1 \\ 3/2 & -1/2 \end{bmatrix}$$

Hoca bir satırın kendi içinde başka bir sayı "çıkarılamayacağını", ancak bir sayıyla çarpılıp bölünebileceğini hatırlattı; çıkarma işlemi başka bir satırın katıyla yapılır. Bu mantık birazdan denklem çözümünde Gauss-Jordan yöntemi olarak kullanılacaktır.

## 6. Kare olmayan matrislerin tersi: pseudo-inverse

Hoca kare olmayan matrisin tersi için daha önce verdiği adı sordu; adı pseudo-inverse'tür. Literatürde bu adla geçer.

> **Hocanın vurgusu:** Doktora yeterlik sınavında, yüksek lisans giriş mülakatında ya da bir iş başvurusunda kare olmayan bir matrisin tersi sorulursa, "doğrudan tersi yoktur ama pseudo-inverse'i vardır" denmelidir.

### 6.1 Satır sayısı > sütun sayısı

Ekrandaki örnek (ekrandan, 00:35:00):

$$A = \begin{bmatrix} 1 & 2 \\ 3 & 4 \\ 2 & 1 \end{bmatrix}_{3 \times 2}$$

- 1. adım: $A^T A = C$ matrisi elde edilir. $A^T$ $2 \times 3$, $A$ $3 \times 2$ olduğu için $C$ $2 \times 2$ boyutunda kare bir matristir.
- 2. adım: $C^{-1} A^T = A^{-L}$ (soldan ters). $C$ kare olduğu için tersi alınabilir (yine bir satır sıfır olmamak koşuluyla).
- Sonuç: $A^{-L} A = I$ verir.

Yani transpozla matrisin kendisi çarpılır, çıkan kare matrisin tersi alınır ve $A^T$ ile çarpılır; elde edilen matris pseudo-inverse'tür. Denklem sistemi bu yolla çözüldüğünde bilinmeyenlerin yaklaşık değerleri bulunur.

> **Çözüm (derste verilmedi):** Ekrandaki $A$ için $C = A^TA = \begin{bmatrix} 14 & 16 \\ 16 & 21 \end{bmatrix}$, $\det C = 38$ ve $A^{-L} = C^{-1}A^T \approx \begin{bmatrix} -0{,}2895 & -0{,}0263 & 0{,}6842 \\ 0{,}3158 & 0{,}2105 & -0{,}4737 \end{bmatrix}$. $A^{-L}A = I$ olduğu python ile doğrulandı.

### 6.2 Sütun sayısı > satır sayısı

Matris $2 \times 3$ ise aynı formül uygulandığında $A^T A$ $3 \times 3$ olur; boyut büyür. Bunu önlemek için $A A^T$ ($2 \times 3$ çarpı $3 \times 2$) hesaplanır ve yine $2 \times 2$ bir $C$ bulunur. Bu durumda çarpım sırası değişir: $A^T C^{-1}$. Matris çarpımında sıranın önemli olduğu, boyutlar yer değiştirdiği için çıktının buna göre değiştiği hatırlatıldı.

Hoca literatürde genellikle bu iki durumun ayrılmadığını, doğrudan "transpozla kendisini çarp, tersini al" biçiminin görüldüğünü söyledi. Ders slaytlarında durumlar ayrılmıştır, çünkü amaç $C$ matrisini olabildiğince küçük tutmaktır.

> **Ek bilgi (derste anlatılmadı):** Satır sayısı fazla olan durumda $(A^TA)^{-1}A^T$, $AX = C$ sistemini en küçük kareler anlamında çözer; bu yüzden pseudo-inverse "yaklaşık" çözüm verir. Sütun sayısı fazla olan durumdaki $A^T(AA^T)^{-1}$ ise sağdan terstir: $A \cdot A^T(AA^T)^{-1} = I$.

## 7. Gauss-Jordan eliminasyonuyla matrisin tersi

Ekrandaki örnek (ekrandan, 00:40:00):

$$A = \begin{bmatrix} 5 & 2 & -4 \\ 1 & 4 & 2 \\ 2 & 3 & 6 \end{bmatrix}, \qquad [A \mid I] = \left[\begin{array}{ccc|ccc} 5 & 2 & -4 & 1 & 0 & 0 \\ 1 & 4 & 2 & 0 & 1 & 0 \\ 2 & 3 & 6 & 0 & 0 & 1 \end{array}\right]$$

Hoca bu konuların Lineer Cebir dersinde de görüldüğünü belirtti. Bu yöntemler tam sonucu bulan (dolaysız) yöntemlerdir; ayrıca yaklaşık sonuç üreten iteratif yöntemler de vardır ve onlar sonra işlenecektir. Gauss-Jordan'da amaç soldaki matrisi birim matrise benzetmektir. Bunun elle yapılırken belli bir kuralı yoktur, biraz sezgisel ilerlenir; ama Gauss eliminasyonu ve Gauss-Jordan için yazılmış kodlar vardır.

Adımlar (slayttaki değerler iki basamağa yuvarlanmıştır; ekrandan, 00:40:00, 00:45:00, 00:50:00):

**1. işlem: 1. satırı $A_{11}$'e böl.** Pivot eleman 5'tir. $2/5 = 0{,}4$, $-4/5 = -0{,}8$; sağ tarafta $1/5 = 0{,}2$.

$$\left[\begin{array}{ccc|ccc} 1 & 0{,}4 & -0{,}8 & 0{,}2 & 0 & 0 \\ 1 & 4 & 2 & 0 & 1 & 0 \\ 2 & 3 & 6 & 0 & 0 & 1 \end{array}\right]$$

**2. işlem: 2. satırdan $A_{21} \cdot$ 1. satırı çıkar.** $A_{21} = 1$ olduğu için 1. satır olduğu gibi çıkarılır: $1 - 1 = 0$, $4 - 0{,}4 = 3{,}6$, $2 - (-0{,}8) = 2{,}8$; sağda $0 - 0{,}2 = -0{,}2$, $1$, $0$.

**3. işlem: 3. satırdan $A_{31} \cdot$ 1. satırı çıkar.** $A_{31} = 2$; 1. satırın 2 katı $[2,\ 0{,}8,\ -1{,}6 \mid 0{,}4,\ 0,\ 0]$ çıkarılır: $0$, $2{,}2$, $7{,}6$; sağda $-0{,}4$, $0$, $1$.

$$\left[\begin{array}{ccc|ccc} 1 & 0{,}4 & -0{,}8 & 0{,}2 & 0 & 0 \\ 0 & 3{,}6 & 2{,}8 & -0{,}2 & 1 & 0 \\ 0 & 2{,}2 & 7{,}6 & -0{,}4 & 0 & 1 \end{array}\right]$$

**4. işlem: 2. satırı $A_{22}$'ye böl.** Burada hoca ve öğrenciler bir süre "$A_{22}$ hangisi?" diye tartıştı; kastedilen o andaki matristeki 3,6'dır. $2{,}8 / 3{,}6 \approx 0{,}78$; sağda $-0{,}2/3{,}6 \approx -0{,}06$, $1/3{,}6 \approx 0{,}28$.

$$\left[\begin{array}{ccc|ccc} 1 & 0{,}4 & -0{,}8 & 0{,}2 & 0 & 0 \\ 0 & 1 & 0{,}78 & -0{,}06 & 0{,}28 & 0 \\ 0 & 2{,}2 & 7{,}6 & -0{,}4 & 0 & 1 \end{array}\right]$$

**5. işlem: 1. satırdan $A_{12} \cdot$ 2. satırı çıkar.** Hoca önce "$A_{12}$"yi satır-sütun indisi gibi okuyup 2. satırı 2 ile çarpınca sıfır elde edilemeyeceğini fark etti. Bir öğrencinin açıklamasıyla netleşti: $A_{12}$, o andaki matriste 1. satır 2. sütundaki değerdir, yani 0,4. 2. satır 0,4 ile çarpılıp 1. satırdan çıkarılınca $0{,}4 - 0{,}4 = 0$ ve $-0{,}8 - 0{,}4 \cdot 0{,}78 \approx -1{,}11$ olur. Sağ taraf $[0{,}22,\ -0{,}11,\ 0]$ olur.

**6. işlem: 3. satırdan $A_{32} \cdot$ 2. satırı çıkar.** $A_{32} = 2{,}2$. 3. satırın ikinci sütunu sıfırlanır; köşegende $5{,}88$ kalır (ekrandan, 00:50:00).

$$\left[\begin{array}{ccc|ccc} 1 & 0 & -1{,}11 & 0{,}22 & -0{,}11 & 0 \\ 0 & 1 & 0{,}78 & -0{,}06 & 0{,}28 & 0 \\ 0 & 0 & 5{,}88 & -0{,}27 & -0{,}62 & 1 \end{array}\right]$$

**7. işlem: 3. satırı $A_{33}$'e böl.** 5,88'e bölünce köşegen 1 olur:

$$\left[\begin{array}{ccc|ccc} 1 & 0 & -1{,}11 & 0{,}22 & -0{,}11 & 0 \\ 0 & 1 & 0{,}78 & -0{,}06 & 0{,}28 & 0 \\ 0 & 0 & 1 & -0{,}05 & -0{,}11 & 0{,}17 \end{array}\right]$$

**8. ve 9. işlemler:** 1. satırdan $-1{,}11$ katı çıkarılarak (yani 1,11 katı eklenerek) ve 2. satırdan 0,78 katı çıkarılarak üçüncü sütunun üstü sıfırlanır. Sol tarafta birim matris, sağ tarafta $A^{-1}$ kalır.

> **Çözüm (derste verilmedi):** Son matris ekranda görülmedi. Python ile yuvarlamasız hesaplanan ters: $A^{-1} \approx \begin{bmatrix} 0{,}1698 & -0{,}2264 & 0{,}1887 \\ -0{,}0189 & 0{,}3585 & -0{,}1321 \\ -0{,}0472 & -0{,}1038 & 0{,}1698 \end{bmatrix}$. Slayttaki ara değerlerde yuvarlama farkları vardır (örneğin 6. işlemde $-0{,}27$ ve $-0{,}62$ yerine $-0{,}278$ ve $-0{,}611$; 7. işlemde $-0{,}05$ yerine $-0{,}047$).

### 7.1 Sürecin sistematiği

Hoca adımların ardındaki düzeni şöyle özetledi: önce birinci sütun ele alınır, ikinci ve üçüncü satırlarda o sütun sıfırlanır. Sonra ikinci sütuna geçilir. Köşegen eleman 1 değilse satır doğrudan ona bölünür. Böylece satır ve sütun taraması şeklinde, adım adım birim matris oluşturulur. Elle çözümde başka yollar da mümkündür; örneğin bir satırı $1/2$ ile çarpıp başka bir satırdan çıkarmak. İşlem uzayabilir ama sonuç değişmez. Kodlanırken hangi satırın kullanılacağına mutlak ya da bağıl değere bakılarak karar verilebilir.

Hoca kendisinin matris tersi gerektiğinde hazır kütüphane kullandığını, bu adımları ayrıntılı kodlamadığını; ileride anlatılacak yaklaşık yöntemlerin kodlamasının daha kolay olduğunu söyledi.

## 8. Doğrusal denklem takımları

Aradan sonra doğrusal (lineer) denklem takımlarının çözümüne geçildi. Denklem takımı, kaç bilinmeyen varsa o kadar, birbiriyle orantılı olmayan denklemden oluşan sistemdir. Genel olarak $n$ bilinmeyenli $m$ adet denklemden oluşur (ekrandan, 00:55:00):

$$\begin{aligned} a_{11}x_1 + a_{12}x_2 + \dots + a_{1n}x_n &= c_1 \\ a_{21}x_1 + a_{22}x_2 + \dots + a_{2n}x_n &= c_2 \\ &\ \ \vdots \\ a_{m1}x_1 + a_{m2}x_2 + \dots + a_{mn}x_n &= c_m \end{aligned}$$

Bu sistem $AX = C$ biçiminde gösterilir:

- $A$: denklemlerdeki katsayıları içeren matris.
- $X$: bilinmeyenlerin yazıldığı tek sütunluk matris.
- $C$: eşitliğin sağ tarafındaki sonuç değerlerinin yazıldığı sütun matrisi.

$C$ vektörü sıfırsa sistem **homojen**, sıfırdan farklıysa **homojen olmayan** denklem takımıdır. Homojen olmayan sistemleri çözmek için iki grup yöntem vardır: dolaysız (doğrudan) ve dolaylı yöntemler. Slayttaki listeye göre (ekrandan, 01:10:00) dolaysız yöntemler Cramer yöntemi, yok etme (eliminasyon) yöntemleri (Gauss eliminasyonu, Gauss-Jordan) ve ayrıştırma yöntemleri; dolaylı yöntemler ise Jacobi ve Gauss-Seidel gibi iteratif yöntemlerdir. <!-- BELİRSİZ: Liste slaytın küçük önizlemesinden okundu; ayrıştırma yöntemi altındaki madde adı net okunamadı. -->

## 9. Cramer yöntemi

Cramer yöntemi basit ve pek çok yerde görülen bir yöntemdir. Sistem $AX = C$ biçiminde yazılır ve her bilinmeyen için bir determinant oranı hesaplanır (ekrandan, 01:15:00 ve 01:25:00):

$$x_i = \frac{|A_i|}{|A|}$$

$A_i$ matrisi, $A$'daki katsayılar korunarak yalnız $i$. sütunun yerine $C$ değerleri ($c_1, c_2, \dots, c_n$) yazılarak kurulur.

> **Ders sonrası not:** Hoca anlatırken "$i$. satırdaki katsayıların yerine $C$ yazılır" dedi; tahtada kurduğu $A_1$, $A_2$, $A_3$ matrislerinde de görüldüğü gibi doğrusu $i$. **sütunun** yerine $C$ yazılmasıdır.

Determinantın sıfırdan farklı olması gerekir. Bir satır tamamen sıfırsa determinant sıfırdır. Hoca bir sütunun tamamen sıfır olmasının da aynı sonucu doğurduğunu bir örnekle doğruladı: üç denklemin hiçbirinde $x$'in katsayısı yoksa $x$ hakkında bilgi yoktur ve tek çözüm bulunamaz. Transpoz alındığında sıfır sütun sıfır satıra dönüşür, determinant da değişmez. Hoca bu tür kuralları ezberlemek yerine bir örnek üzerinden hatırlamayı önerdi.

Yöntemin maliyeti determinant hesabıdır. $2 \times 2$ matriste determinant çapraz çarpımların farkıyla kolayca bulunur, $3 \times 3$'te Sarrus kuralı uygulanır; ama 4-5 bilinmeyenli büyük sistemlerde determinant çok karmaşıklaşır ve Cramer elle çözüm için uygun değildir. Hoca devre teorisinde çevre akımları ve düğüm gerilimleri yöntemlerinde de böyle denklem sistemlerinin çıktığını, bazı hesap makinelerinin katsayılar girilince sistemi çözdüğünü, ama 5-6 bilinmeyende bunun yavaşladığını anlattı.

### 9.1 Örnek

$$\begin{aligned} x_1 - 2x_2 + x_3 &= -1 \\ 2x_1 + x_2 - 3x_3 &= 8 \\ 3x_1 - 2x_2 + 2x_3 &= 2 \end{aligned}$$

Ekrandaki matrisler (ekrandan, 01:25:00):

$$A = \begin{bmatrix} 1 & -2 & 1 \\ 2 & 1 & -3 \\ 3 & -2 & 2 \end{bmatrix}, \quad A_1 = \begin{bmatrix} -1 & -2 & 1 \\ 8 & 1 & -3 \\ 2 & -2 & 2 \end{bmatrix}, \quad A_2 = \begin{bmatrix} 1 & -1 & 1 \\ 2 & 8 & -3 \\ 3 & 2 & 2 \end{bmatrix}, \quad A_3 = \begin{bmatrix} 1 & -2 & -1 \\ 2 & 1 & 8 \\ 3 & -2 & 2 \end{bmatrix}$$

$|A|$ Sarrus kuralıyla hesaplandı. Pozitif çapraz çarpımlar: $1 \cdot 1 \cdot 2 = 2$, $(-2)(-3)(3) = 18$, $1 \cdot 2 \cdot (-2) = -4$; toplam $16$. Negatif çapraz çarpımlar: $3 \cdot 1 \cdot 1 = 3$, $(-2)(-3)(1) = 6$, $2 \cdot 2 \cdot (-2) = -8$; toplam $1$. (ara adım eklendi: çarpımlar terim terim yazıldı.)

$$|A| = 16 - 1 = 15$$

$|A_1|$ için pozitif çarpımlar: $(-1)(1)(2) = -2$, $(-2)(-3)(2) = 12$, $(1)(8)(-2) = -16$; toplam $-6$. Negatif çarpımlar: $2 \cdot 1 \cdot 1 = 2$, $(-2)(-3)(-1) = -6$, $2 \cdot 8 \cdot (-2) = -32$; toplam $-36$.

$$|A_1| = -6 - (-36) = 30, \qquad x_1 = \frac{30}{15} = 2$$

Tahtadaki sonuçlar $x_1 = 2$, $x_2 = 1$, $x_3 = -1$'dir. Hoca kısa yol olarak şunu gösterdi: iki bilinmeyen bulunduktan sonra üçüncüsü için yeniden determinant hesaplamaya gerek yoktur. $x_1 = 2$ ve $x_2 = 1$ birinci denkleme konursa $2 - 2 + x_3 = -1$, yani $x_3 = -1$ bulunur.

> **Çözüm (derste verilmedi):** Python ile $|A_2| = 15$ ve $|A_3| = -15$ bulundu; $x_2 = 15/15 = 1$, $x_3 = -15/15 = -1$. Üç denklem de bu değerlerle sağlanır.

**Soru (hocanın sorusu):** Bu yöntemin zorluğu nedir?
**Cevap:** Determinant hesabı. Determinant hesaplanırken bütün elemanların elden geçirilmesi gerekir. Mantığı kolaydır ama büyük sistemlerde mutlaka bir programlama aracı ya da hesap makinesi gerekir.

## 10. Gauss eliminasyon yöntemi

Gauss eliminasyonunda katsayı matrisi ve sonuç sütunu birlikte yazılır:

$$\left[\begin{array}{ccc|c} a_{11} & a_{12} & a_{13} & c_1 \\ a_{21} & a_{22} & a_{23} & c_2 \\ a_{31} & a_{32} & a_{33} & c_3 \end{array}\right]$$

Elementer satır işlemleriyle köşegenin bir tarafındaki elemanlar sıfırlanır. Böylece önce tek bir bilinmeyen doğrudan bulunur, sonra o kullanılarak ikincisi, ardından ikisi kullanılarak üçüncüsü bulunur. İşlem birim matris hesabından daha kısadır. Hoca kaynaklarda bazen alt üçgenin, bazen üst üçgenin sıfırlandığını, sonucun değişmediğini söyledi; örnekte köşegenin altı sıfırlandı.

### 10.1 Örnek

$$\begin{aligned} x + 2y + z &= 5 \\ 2x + 5y + 3z &= 14 \\ -x - 3y + z &= -6 \end{aligned}$$

Hoca önce üçüncü denklemin ilk katsayısını $+1$ olarak söyledi; bir öğrenci "$R_3 - R_1$ olmayacak mı?" diye sorunca notuna bakıp katsayının $-1$ olduğunu düzeltti (ekrandan, 01:30:00 ve 01:35:00).

$$\left[\begin{array}{ccc|c} 1 & 2 & 1 & 5 \\ 2 & 5 & 3 & 14 \\ -1 & -3 & 1 & -6 \end{array}\right]$$

En üstteki eleman pivot olarak alınır ve altındaki iki eleman sıfırlanır:

- $R_2 \to R_2 - 2R_1$: $2 - 2 = 0$, $5 - 4 = 1$, $3 - 2 = 1$, $14 - 10 = 4$.
- $R_3 \to R_3 + R_1$: $-1 + 1 = 0$, $-3 + 2 = -1$, $1 + 1 = 2$, $-6 + 5 = -1$.

$$\left[\begin{array}{ccc|c} 1 & 2 & 1 & 5 \\ 0 & 1 & 1 & 4 \\ 0 & -1 & 2 & -1 \end{array}\right]$$

- $R_3 \to R_3 + R_2$: $0$, $-1 + 1 = 0$, $2 + 1 = 3$, $-1 + 4 = 3$.
- $R_3 \to R_3 / 3$: köşegen 1 olur.

$$\left[\begin{array}{ccc|c} 1 & 2 & 1 & 5 \\ 0 & 1 & 1 & 4 \\ 0 & 0 & 1 & 1 \end{array}\right]$$

Bu matris yeniden denklem olarak okunur. Hoca sağ tarafa artık özgün değerlerin (5, 14, $-6$) değil, son değerlerin (5, 4, 1) yazılması gerektiğine dikkat çekti:

$$x + 2y + z = 5, \qquad y + z = 4, \qquad z = 1$$

Geriye doğru gidilerek (hoca buna geri izleme, "backtracking" dedi) $z = 1$, $y = 4 - 1 = 3$, $x = 5 - 2 \cdot 3 - 1 = -2$ bulunur.

Hoca yöntemi Cramer'e göre daha iyi buldu; ama satır işlemlerinin bazen uzayabildiğini, her yöntemin kendi zorlukları olduğunu söyledi.

## 11. Gauss-Jordan eliminasyon yöntemi

Gauss-Jordan, matris tersi hesabına benzer biçimde Gauss eliminasyonunun geliştirilmiş halidir. Hem alt hem üst üçgen sıfırlanır ve katsayı matrisi birim matrise dönüştürülür:

$$\left[\begin{array}{ccc|c} a_{11} & a_{12} & a_{13} & c_1 \\ a_{21} & a_{22} & a_{23} & c_2 \\ a_{31} & a_{32} & a_{33} & c_3 \end{array}\right] \to \left[\begin{array}{ccc|c} 1 & 0 & 0 & c_1' \\ 0 & 1 & 0 & c_2' \\ 0 & 0 & 1 & c_3' \end{array}\right]$$

Sağdaki $c_1'$, $c_2'$, $c_3'$ doğrudan $x$, $y$, $z$ değerleridir. Gauss eliminasyonuna göre daha fazla satır işlemi yapılır, ama işlem sonundaki denklemlerde yerine koyma maliyeti ortadan kalkar.

### 11.1 Örnek

$$\begin{aligned} x + y - z &= 2 \\ -2x + y + z &= -5 \\ x - 2y + 3z &= -3 \end{aligned}$$

$$\left[\begin{array}{ccc|c} 1 & 1 & -1 & 2 \\ -2 & 1 & 1 & -5 \\ 1 & -2 & 3 & -3 \end{array}\right]$$

Adımlar (ekrandan, 01:45:00 ve 01:50:00):

- $R_2 \to R_2 + 2R_1$: $0$, $1 + 2 = 3$, $1 - 2 = -1$, $-5 + 4 = -1$.
- $R_3 \to R_3 - R_1$: $0$, $-2 - 1 = -3$, $3 + 1 = 4$, $-3 - 2 = -5$.

$$\left[\begin{array}{ccc|c} 1 & 1 & -1 & 2 \\ 0 & 3 & -1 & -1 \\ 0 & -3 & 4 & -5 \end{array}\right]$$

- $R_3 \to R_3 + R_2$: $0$, $0$, $4 - 1 = 3$, $-5 - 1 = -6$.
- $R_3 \to R_3 / 3$: $[0,\ 0,\ 1 \mid -2]$. Hoca bunu ayrı bir matris çizmeden aynı yerde düzeltti.

$$\left[\begin{array}{ccc|c} 1 & 1 & -1 & 2 \\ 0 & 3 & -1 & -1 \\ 0 & 0 & 1 & -2 \end{array}\right]$$

Şimdi üst üçgen sıfırlanır:

- $R_1 \to R_1 + R_3$: $[1,\ 1,\ 0 \mid 0]$.
- $R_2 \to R_2 + R_3$: $[0,\ 3,\ 0 \mid -3]$.
- $R_2 \to R_2 / 3$: $[0,\ 1,\ 0 \mid -1]$.
- $R_1 \to R_1 - R_2$: $[1,\ 0,\ 0 \mid 1]$.

$$\left[\begin{array}{ccc|c} 1 & 0 & 0 & 1 \\ 0 & 1 & 0 & -1 \\ 0 & 0 & 1 & -2 \end{array}\right] \quad\Rightarrow\quad x = 1,\ y = -1,\ z = -2$$

Matris çarpımı olarak düşünülürse birinci satır $[1,\ 0,\ 0]$ ile $[x,\ y,\ z]^T$ çarpılınca yalnız $x$ kalır, $x = 1$; ikinci satırdan $y = -1$, üçüncüden $z = -2$ gelir. Hoca ekrana bakarak bu işlemleri yazmanın gerçekten yorucu ve kafa karıştırıcı olduğunu söyledi.

### 11.2 İki yöntemin karşılaştırması ve algoritma

Hoca örneği algoritmik açıdan gözden geçirdi: önce birinci sütun hedef alındı ve altındaki iki eleman sıfırlandı; sonra ikinci sütunda hangi satırla hangisinin toplanacağına bakıldı ($R_3 + R_2$). Alt üçgen bittikten sonra köşegen bölmeyle 1 yapıldı. Üst üçgen için sondaki sütundan geriye doğru çalışıldı. Gauss eliminasyonu ve Gauss-Jordan için kodlar vardır; kod varsa algoritma da vardır, yani iş rastgele ya da sezgisel değil, belli bir sistematikle yapılır.

Özetle:

- **Gauss eliminasyonu:** üçgenlerden biri sıfırlanır ve köşegen 1 yapılır. Önce $z$ bulunur, sonra $z$ yerine konarak $y$, sonra ikisi konarak $x$ bulunur.
- **Gauss-Jordan:** iki üçgen de sıfırlanır, birim matris elde edilir; sağdaki değerler doğrudan $x$, $y$, $z$'dir.

## 12. Hazır kütüphaneyle çözüm

Hoca daha önce paylaştığı bir çevrimiçi kaynağı (Python Numerical Methods kitabının doğrusal denklem sistemleri bölümü) açtı (ekrandan, 01:55:00). Ekrandaki örnek:

$$\begin{aligned} 4x_1 + 3x_2 - 5x_3 &= 2 \\ -2x_1 - 4x_2 + 5x_3 &= 5 \\ 8x_1 + 8x_2 &= -3 \end{aligned}$$

```python
import numpy as np

A = np.array([[4, 3, -5],
              [-2, -4, 5],
              [8, 8, 0]])
y = np.array([2, 5, -3])

x = np.linalg.solve(A, y)
print(x)
```

Çıktı: `[ 2.20833333 -2.58333333 -0.18333333]` (python ile doğrulandı). `numpy.array` dizi ya da matris oluşturur; `np.linalg.solve` katsayı matrisini ve sonuç vektörünü girdi olarak alıp sistemi tek satırda çözer.

Hoca bu fonksiyonun arkada ne kullandığını açıp gösterdi: çözücü LU ayrıştırması yapar. Verilen $A$ matrisini $P$, $L$ ve $U$ matrislerine ayırır ve sonuca bunlar üzerinden ulaşır; bu da derste yapılan elemeye çok benzer bir işlemdir. LU ayrıştırmasının ayrıntısı ve yaklaşık çözüm veren iteratif yöntemler (Gauss-Seidel; ekrandan, 02:00:00) sonraki derslerde anlatılacaktır.

> **Ek bilgi (derste anlatılmadı):** LU ayrıştırmasında $A = LU$ (gerekirse satır değişimi için $PA = LU$) yazılır; $L$ alt üçgen, $U$ üst üçgen matristir. Sistem önce $Ly = b$ ileri yerine koymayla, sonra $Ux = y$ geriye yerine koymayla çözülür.

## 13. C ile ilgili sorular: dizi döndürme, kütüphaneler, transpoz

### 13.1 Fonksiyondan dizi döndürmek

**Soru:** C'de fonksiyondan dizi nasıl döndürülür?
**Cevap:** C'de fonksiyon dizi döndüremez. Dinamik bellek ayırma ile oluşturulmuş bir dizinin işaretçisi döndürülebilir, ama şimdilik buna gerek yoktur. Sonuç dizisi fonksiyona parametre olarak verilir: `void` bir fonksiyon bir giriş dizisi (örneğin 10 elemanlı) ve bir çıkış dizisi `b` alır, girişteki dizinin türevini alıp `b`'ye yazar. Diziler fonksiyonlara adresle (call by reference mantığıyla) aktarıldığı için fonksiyon içinde `b` üzerinde yapılan her değişiklik çağıran yerdeki diziye yansır. Bu yüzden `return` ile bir şey döndürmeye gerek yoktur.

Aşağıdaki kod derste yazılmadı; hocanın sözlü anlattığı iki işlemi (dizi parametresiyle polinom türevi ve iki döngüyle transpoz) göstermek için ajan tarafından yazıldı, `gcc -Wall` ile derlenip çalıştırıldı. Çıktısı `0 -10 3` ve $\begin{bmatrix} 1 & 2 & 3 \\ 4 & 5 & 6 \end{bmatrix}$ matrisinin transpozudur.

```c
#include <stdio.h>
#define MAXD 10
#define R 2
#define C 3

/* p[k]: x^k teriminin katsayısı. Türev dizisi parametreyle döner. */
void polinom_turev(const double p[], int derece, double t[]) {
    int k;
    for (k = 1; k <= derece; k++)
        t[k - 1] = k * p[k];
}

void transpoz(double m1[R][C], double m2[C][R]) {
    int i, j;
    for (i = 0; i < R; i++)
        for (j = 0; j < C; j++)
            m2[j][i] = m1[i][j];
}

int main(void) {
    double p[MAXD] = {-7, 0, -5, 1};   /* x^3 - 5x^2 - 7 */
    double t[MAXD];
    double m1[R][C] = {{1, 2, 3}, {4, 5, 6}};
    double m2[C][R];
    int k, i, j;

    polinom_turev(p, 3, t);
    for (k = 0; k < 3; k++)
        printf("%g ", t[k]);
    printf("\n");

    transpoz(m1, m2);
    for (i = 0; i < C; i++) {
        for (j = 0; j < R; j++)
            printf("%g ", m2[i][j]);
        printf("\n");
    }
    return 0;
}
```

Hoca projede amacın önce problemi çözmek olduğunu, başka dillerle karşılaştırmaya gerek olmadığını söyledi.

> **Hocanın vurgusu:** Proje standart C ile yapılmalıdır, C++ ile değil. Veri yapıları, algoritma analizi, işletim sistemleri gibi ilerideki derslerde C bir araç olarak kullanılacak ve ödevler C ile yapılacaktır. Bu yüzden C'yi şimdiden iyi öğrenmek gerekir.

### 13.2 Hangi işler için kütüphane kullanılabilir?

**Soru:** Kütüphane kullanılabilir derken neyi kastediyorsunuz? Üs alma, $\log 5{,}8$ gibi hesaplar mı? Türev için kütüphane var mı?
**Cevap:** Elle çözümde hesap makinesiyle yapılabilecek işler (üs alma, logaritma, sinüs, kosinüs, $e^x$ gibi gerçek değerler) için hazır kütüphane kullanılabilir. Türev için hazır bir kütüphane kullanılmayacak. Polinomun türevi bellidir: bir diziden başka bir dizi elde edilir. Sayısal türev konusu bir-iki bölüm sonra gelecektir; o zaman sayısal türev de kullanılabilir, ama başlangıçta analitik türevi kodlamak yeterlidir.

Hoca örnek türevler verdi:

- $\sin(2x)$'in türevi $2\cos(2x)$'tir.
- $\sin(x^2)$'nin türevi $2x\cos(x^2)$'dir: içerinin türevi alınır, içerisi aynen yazılır, sinüs kosinüse döner.

Ancak projede sinüsün içinde üstel ya da başka bir fonksiyon olmadığını, yalnız $\sin(3x)$, $\sin(5x)$ gibi basit terimlerin düşünülmesini, kapsamın çok geniş tutulmamasını önerdi.

### 13.3 Transpoz ve döndürme

**Soru:** Matrisin transpozu 90 ya da 180 derece döndürme ile alınabilir mi? Aynı matris üzerinde yapılabilir mi?
**Cevap:** Transpoz döndürme değildir; 90 ya da 180 derece döndürmek başka bir işlemdir. Kare matriste transpoz aynı matris üzerinde, köşegene göre simetrik elemanlar yer değiştirilerek alınabilir. Kare olmayan $m \times n$ bir matrisin transpozu $n \times m$ boyutundadır ve hocaya göre aynı matris üzerinde kayıpsız yapılamaz; derste de iki matris kullanılır. Giriş matrisinden yeni matrise iki iç içe döngüyle kopyalama yapılır: `M2[j][i] = M1[i][j]`.

> **Ek bilgi (derste anlatılmadı):** C'de `double M[m][n]` gibi sabit boyutlu bir iki boyutlu dizi $n \times m$ olarak yeniden yorumlanamadığı için bu bağlamda ikinci matris kullanmak doğaldır. Matris tek boyutlu bir dizide satır satır saklanıyorsa, kare olmayan matrisler için de yerinde (in-place) transpoz algoritmaları vardır, ama bunlar daha karmaşıktır.

## Örnek Sorular

**1. (ekrandan, 00:10:00)** $3\sin(5x) + x^3 - 5x^2 - 7 = 0$ denkleminin polinom kısmı, indisi dereceyi gösteren bir dizide nasıl saklanır ve türevinin dizisi nedir?

Çözüm (derste verildi): Dizi $[-7,\ 0,\ -5,\ 1]$. Türev dizisi $[0,\ -10,\ 3]$, yani $3x^2 - 10x$.

**2. (derste sözlü, 00:26:54)** Bir matris kare değilse tersini almak için ne yapılır, buna ne ad verilir?

Çözüm (derste verildi): Doğrudan tersi yoktur, pseudo-inverse alınır. Satır sayısı fazlaysa $A^{-L} = (A^TA)^{-1}A^T$, sütun sayısı fazlaysa $A^T(AA^T)^{-1}$.

**3. (derste sözlü, 00:25:20)** $\begin{bmatrix} 6 & 8 & 5 \\ 0 & 0 & 0 \\ 3 & 4 & 3 \end{bmatrix}$ matrisinin tersi alınabilir mi?

Çözüm (derste verildi): Hayır. Bir satır tamamen sıfır olduğu için determinant sıfırdır; üç bilinmeyene karşı gerçekte iki denklem vardır.

**4. (ekrandan, 00:40:00)** $A = \begin{bmatrix} 5 & 2 & -4 \\ 1 & 4 & 2 \\ 2 & 3 & 6 \end{bmatrix}$ matrisinin tersini Gauss-Jordan eliminasyonuyla bulunuz.

Çözüm (derste adım adım verildi, son matris ekranda görülmedi): Bölüm 7'deki adımlarla $A^{-1} \approx \begin{bmatrix} 0{,}1698 & -0{,}2264 & 0{,}1887 \\ -0{,}0189 & 0{,}3585 & -0{,}1321 \\ -0{,}0472 & -0{,}1038 & 0{,}1698 \end{bmatrix}$ (python ile).

**5. (ekrandan, 01:25:00)** $x_1 - 2x_2 + x_3 = -1$, $2x_1 + x_2 - 3x_3 = 8$, $3x_1 - 2x_2 + 2x_3 = 2$ sistemini Cramer yöntemiyle çözünüz.

Çözüm (derste verildi): $|A| = 15$, $|A_1| = 30$, $x_1 = 2$; $x_2 = 1$, $x_3 = -1$.

**6. (ekrandan, 01:35:00)** $x + 2y + z = 5$, $2x + 5y + 3z = 14$, $-x - 3y + z = -6$ sistemini Gauss eliminasyonuyla çözünüz.

Çözüm (derste verildi): $R_2 - 2R_1$, $R_3 + R_1$, $R_3 + R_2$, $R_3/3$ ile $z = 1$, $y = 3$, $x = -2$.

**7. (ekrandan, 01:50:00)** $x + y - z = 2$, $-2x + y + z = -5$, $x - 2y + 3z = -3$ sistemini Gauss-Jordan eliminasyonuyla çözünüz.

Çözüm (derste verildi): $x = 1$, $y = -1$, $z = -2$.

**8. (ekrandan, 01:55:00)** $4x_1 + 3x_2 - 5x_3 = 2$, $-2x_1 - 4x_2 + 5x_3 = 5$, $8x_1 + 8x_2 = -3$ sistemini `numpy.linalg.solve` ile çözünüz.

Çözüm (ekranda verildi): $x \approx [2{,}2083,\ -2{,}5833,\ -0{,}1833]$.

## Dersin Toparlaması

Ders, proje için fonksiyonların terim terim ve dizilerle modellenmesini, kütüphanelerin yalnız hesap makinesinin yapacağı işler için kullanılmasını ve polinom türevinin diziden hesaplanmasını hatırlatarak başladı. Ardından matris tersi konusu tamamlandı: elementer satır işlemleriyle $[A \mid I] \to [I \mid A^{-1}]$ dönüşümü, ters almanın ön koşulları (kare matris, sıfırdan farklı determinant), kare olmayan matrisler için pseudo-inverse ve Gauss-Jordan ile $3 \times 3$ bir matrisin tersi adım adım işlendi.

İkinci yarıda $AX = C$ biçimindeki doğrusal denklem takımları ve dolaysız çözüm yöntemleri anlatıldı. Cramer yöntemi determinant oranlarıyla çözer ama büyük sistemlerde maliyetlidir. Gauss eliminasyonu köşegen altını sıfırlayıp geriye doğru yerine koyar. Gauss-Jordan birim matrise kadar ilerleyip çözümü doğrudan verir. Hazır kütüphanelerin bu işi LU ayrıştırmasıyla yaptığı gösterildi. LU ayrıştırması ve Gauss-Seidel gibi yaklaşık çözüm veren iteratif (dolaylı) yöntemler sonraki derslerin konusudur.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
