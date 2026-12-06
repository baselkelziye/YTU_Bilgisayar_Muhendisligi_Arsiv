# Ders 2 Genişletilmiş Notu: Doğrusal Denklem Takımlarının Çözümü (Matris İşlemleri, Ters Matris, Cramer, Gauss, Gauss-Jordan ve LU Ayrıştırması)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Tam Çözüm mü, Yaklaşık Çözüm mü?
- 2. Doğrusal Denklem ve Doğrusal Denklem Takımı
- 3. Denklem Takımının Matris Biçimi
- 4. Matris Kavramlarının Tekrarı
- 5. Matrislerde Toplama, Çıkarma ve Çarpma
- 6. Elementer Satır İşlemleri
- 7. Elementer Satır İşlemleriyle Ters Matris
- 8. Kare Olmayan Matrislerde Yaklaşık Ters
- 9. Gauss-Jordan Eliminasyonuyla Matrisin Tersi
- 10. Dolaysız Yöntemler ve Cramer Yöntemi
- 11. Gauss Yok Etme (Eliminasyon) Yöntemi
- 12. Gauss-Jordan Yöntemiyle Denklem Çözümü
- 13. LU Ayrıştırması (Slaytta Cholesky Yöntemi)
- Örnek Sorular

## 1. Tam Çözüm mü, Yaklaşık Çözüm mü?

Bir önceki derste doğrusal olmayan bir fonksiyonun köklerini bulma konusu bitmiş ve doğrusal denklem takımlarına giriş yapılmıştı. Bu derste doğrusal denklem takımlarının çözümünde kullanılan algoritmalar ele alındı (ekrandan, 00:05:00). Bu çözümler iki gruba ayrılır: tam (kesin) çözüm veren yöntemler ve yaklaşık çözüm veren yöntemler. İkisi de algoritmik çözümdür.

Hoca derse bir soruyla başladı: Bir algoritmayla kesin çözüme ulaşabiliyorsam, aradığım kökün doğruluğundan neden ödün vereyim, yaklaşık çözümle neden ilgileneyim? Cevap maliyettir. Tam çözüme ulaşmak için gereken süre ya da bellek çok büyükse, yani tam çözümün maliyeti yaklaşık çözümün maliyetinden çok çok büyükse yaklaşık çözüm tercih edilir (ekrandan, 00:10:00):

$$\text{Cost}_{\text{exact}} \gg \text{Cost}_{\text{approximate}}$$

Böyle bir durum yoksa hedef elbette tam çözümdür. Bu konu kök bulma konusundan bu yönüyle ayrılır: kök bulmada tam çözümün bulunamayacağı neredeyse baştan kabul ediliyor, köke yeterince yaklaşmak amaçlanıyordu. Doğrusal denklem takımlarında ise algoritmik olarak tam çözüm vardır; önce tam çözüm yöntemleri anlatılır, ama bunların maliyeti bazen çok yüksektir.

## 2. Doğrusal Denklem ve Doğrusal Denklem Takımı

İki bilinmeyenli iki denklem düşünelim:

$$3x - 3y = 8, \qquad 8x + 5y = 26$$

Bunlar doğrusal denklemlerdir. Doğrusallık şuradan gelir: bilinmeyenler kare gibi bir kuvvette değildir, birinci derecedendir; bir bilinmeyen başka bir bilinmeyenle çarpılmaz, önünde yalnız sabit bir katsayı vardır.

Bir doğrusal denklemde birden fazla bilinmeyen varsa, bunları bulmak için bilinmeyen sayısı kadar birbirinden bağımsız denkleme ihtiyaç vardır. İki bilinmeyen için iki, üç bilinmeyen için üç denklem gerekir. Bu denklemlerin bir arada oluşturduğu sisteme **doğrusal denklem takımı** denir.

Lise ve calculus derslerinden bilinen yöntemler yok etme ve yerine koymadır: önce $y$ ya da $x$ yok edilir, sonra bulunan değer yerine konur. Bu manuel (analitik) çözüm iki, üç, belki dört bilinmeyen için yapılabilir. İki genel sorun vardır:

- Bilinmeyen sayısı fazladır. Fazlalık göreceli bir kavramdır, ama beş bilinmeyenli bir denklemi analitik yöntemle çözmek bile kolay değildir; 15 bilinmeyen çok daha zordur.
- Katsayılar tam sayı değildir. Örneğin $3.8x + 7.26y = 8.63$ ve $3.88x + 3.67y = -8.77$ gibi bir sistemde "şu denklemi şu sayıyla, öbürünü eksiyle çarpalım" yaklaşımı kolay işlemez.

Bu yüzden sistemdeki bütün denklemler matris biçimine getirilir ve algoritmik yöntemler kullanılır.

## 3. Denklem Takımının Matris Biçimi

Hocanın tahtadaki örneği (ekrandan, 00:15:00):

$$3x + 5y = 0, \qquad 8x - 7y = 78$$

Katsayılar alınır: $3, 5, 8, -7$. İki denklemde de bilinmeyenler aynı sıradadır (önce $x$, sonra $y$). Bilinmeyenler bir vektör olarak yazılır:

$$\begin{bmatrix} 3 & 5 \\ 8 & -7 \end{bmatrix} \begin{bmatrix} x \\ y \end{bmatrix} = \begin{bmatrix} 0 \\ 78 \end{bmatrix}$$

$2\times2$'lik katsayılar matrisi ile $2\times1$'lik bilinmeyenler vektörü çarpılabilir ve sonuç $2\times1$'lik olur. Bu biçime getirildikten sonra katsayılar matrisi ya da sağ taraf üzerinde yapılacak değişikliklerle $x$ ve $y$ bulunmaya çalışılır.

Matris, satır ve sütunlardan oluşan iki boyutlu bir dizidir; tek satır ya da sütundan oluşursa vektör (dizi) adını alır (ekrandan, 00:15:00). Bir eleman önce satır, sonra sütun numarasıyla anılır: $a_{ij}$. Bu, programlamadaki iki boyutlu dizilerle aynı mantıktır. C dilinde indis sıfırdan başladığı için matematikteki $a_{12}$ elemanı C'de `A[0][1]` olur.

## 4. Matris Kavramlarının Tekrarı

Alt üçgen, üst üçgen, köşegen, birim ve bant matrisleri bir önceki derste konuşulmuştu; hoca bunları geçti ve işlemlere odaklandı.

### 4.1 Transpoz ve Simetrik Matris

Transpozda matrisin satırları sütun yapılır: birinci satır $1, 2, 3$ birinci sütun olur, ikinci satır $4, 5, 6$ ikinci sütun olur, vb. Bir matrisin transpozu kendisine eşitse, yani $A^T = A$ ise matrise **simetrik matris** denir (ekrandan, 00:20:00):

$$A = \begin{bmatrix} 1 & 2 & 3 \\ 2 & 5 & 6 \\ 3 & 6 & 9 \end{bmatrix} = A^T$$

### 4.2 Simetri Kontrolü Algoritması

Hoca bir matrisin simetrik olup olmadığını kontrol eden bir algoritma sordu ve öğrencilerle birlikte kurdu. Köşegen elemanları transpozda yerinde kaldığı için onlara bakmaya gerek yoktur. Önce $a_{12}$ ile $a_{21}$, sonra $a_{13}$ ile $a_{31}$, ... karşılaştırılır. Tahtadaki iskelet (ekrandan, 00:20:00):

```text
for i = 1 → N
  for j = 1 → N
    if (i ≠ j)
      a[i][j] ile a[j][i] karşılaştırılır
```

Simetrik olabilmesi için matrisin kare olması gerekir; aksi hâlde karşılıklı elemanlar eşleşmez.

> **Ek bilgi (derste anlatılmadı):** İç döngü $j = i+1$'den başlatılırsa her eleman çifti yalnız bir kez karşılaştırılır ve köşegen kendiliğinden atlanır; karşılaştırma sayısı yaklaşık yarıya iner.

### 4.3 Karşıt Örnek (Counter Example) Fikri

Hoca ikinci bir soru sordu: Bir matrisin simetrik olduğunu bulmak mı kolaydır, simetrik olmadığını bulmak mı? Bir öğrenci olmadığını bulmanın daha kolay olduğunu, çünkü ilk yanlışta geri kalana bakmaya gerek kalmadığını söyledi. Hoca bunu onayladı ve örnek verdi: yukarıdaki matriste $a_{21}$ yerine 8 yazılırsa ilk karşılaştırmada $2 \ne 8$ çıkar; devam etmeye gerek yoktur. Buna **karşıt örnek bulmak** denir.

> **Hocanın vurgusu:** Sonucu ya 1 ya 0 olan bir problemde 1'i ispatlamak zorsa ve tersini ispatlamak kolaysa, tersinden gitmek daha kolaydır. Döngü, sağlamayan ilk örnek bulunduğunda bitirilir; bir tane sağlamayan örnek yeterlidir. Algoritmalara bu şekilde yaklaşmak gerekir.

### 4.4 Kofaktör, Adjoint ve Ters Matris

Bir elemanın kofaktörü bulunurken o elemanın bulunduğu satır ve sütun silinir. Kalan matrisin determinantı $(-1)^{i+j}$ ile çarpılır. Örneğin $a_{22}$'nin kofaktörü:

$$\alpha_{22} = (-1)^{2+2} \begin{vmatrix} a_{11} & a_{13} \\ a_{31} & a_{33} \end{vmatrix}$$

$2+2 = 4$ olduğu için işaret çarpanı 1'dir. Determinant, bir matrisin gerçek sayılardaki karşılığı olan tek bir sayıdır. Kofaktörlerden oluşan matrise **kofaktör matrisi**, onun transpozuna **adjoint (ek) matris** denir. Ters matris, adjoint matrisin determinanta oranıdır:

$$A^{-1} = \frac{\operatorname{adj}(A)}{\det(A)}$$

> **Ders sonrası not:** Altyazıda bu oran "transpoza oranlamak" gibi geçiyor; doğrusu adjoint matrisin determinanta bölünmesidir.

Hoca bu işlemin çok maliyetli olduğunu, daha kolay yolların aranacağını söyledi. Hoca ortogonal matrisi de "tersiyle kendisinin eşit olduğu matris" diye hatırlattı.

> **Ders sonrası not:** Ortogonal matris, transpozu tersine eşit olan matristir: $A^T = A^{-1}$ (yani $A A^T = I$).

## 5. Matrislerde Toplama, Çıkarma ve Çarpma

### 5.1 Toplama ve Çıkarma

İki matrisi toplayıp çıkarabilmek için önce boyutlarının aynı olması gerekir; aynı konumdaki elemanlar toplanır (ekrandan, 00:25:00). Bunlar lineer işlemlerdir. Hoca lineerliği şu örnekle anlattı: $2x + 3y = 0$ ile $5x + 8y = 5$ taraf tarafa toplanırsa yeni bir geçerli denklem elde edilir. Bu toplama lineer olduğu için aynısı matrislerde de yapılabilir.

> **Ders sonrası not:** Hoca ve tahtadaki yazı toplamı $8x + 11y = 5$ diye verdi (ekrandan, 00:25:00); doğrusu $(2+5)x + (3+8)y = 0 + 5$, yani $7x + 11y = 5$'tir.

### 5.2 Çarpma ve Nokta Çarpım

Çarpımda boyutlara bakmak gerekir. $x \times y$'lik bir matris ile $y \times z$'lik bir matris çarpılırsa sonuç $x \times z$'lik olur; ortadaki boyutların aynı olması şarttır. Slayttaki ifadeyle $A[i,j]$ ile $B[m,n]$ matrislerinin çarpılabilmesi için $j = m$ olmalıdır (ekrandan, 00:25:00).

Matris çarpımı nokta çarpımın (dot product) genelleştirilmiş hâlidir. İki vektörün nokta çarpımında karşılıklı elemanlar çarpılır ve çarpımlar toplanarak tek bir sayı elde edilir. Matris çarpımında birinci matrisin birinci satırı ile ikinci matrisin birinci sütunu nokta çarpılır ve sonuç $(1,1)$ konumuna yazılır. Birinci satır ile ikinci sütun $(1,2)$'ye, üçüncü satır ile dördüncü sütun $(3,4)$'e gider. Bu yüzden satırın uzunluğu ile sütunun uzunluğu aynı olmalıdır.

Matrisin matrise bölümü yoktur; ama bir matris bir sayıya bölünerek ölçeklenebilir.

## 6. Elementer Satır İşlemleri

Elementer satır işlemleri denklem sistemlerinin çözümünde, matris tersinin bulunmasında ve başka işlemlerde kullanılır. Bunlar analitik yok etme yöntemine benzer: "şu denklemi ikiyle, bunu beşle çarpayım da bir değişken yok olsun" fikri, sistematik ve programlanabilir hâle getirilir.

Sistem önce **genişletilmiş katsayılar matrisi** olarak yazılır: dikey çizginin solunda bilinmeyenlerin katsayıları, sağında denklemlerin sonuçları bulunur. Üç işlem vardır:

- Bir satır bir sayıyla çarpılabilir. Örneğin $x + 3y - z = 10$ yerine $2x + 6y - 2z = 20$ yazmak hiçbir şeyi değiştirmez; ama başka bir değişkeni yok etmeyi kolaylaştırabilir.
- İki satırın yeri değiştirilebilir. Denklemlerin belli bir sırada verilmesi gerekmez; sıra değişince çözüm değişmez. Bu işlem birazdan pivot sıfır olduğunda işe yarayacaktır.
- Bir satır başka bir satıra eklenebilir ya da bir satır bir sayıyla çarpılıp başka bir satıra eklenebilir (ekrandan, 00:30:00).

Hepsi lineer işlemlerdir; "lineer cebir" adı da buradan gelir. Slayttaki kural: orijinal matris ile genişletilmiş ve üzerinde elementer satır işlemi yapılmış matrislerin çözümleri aynıdır.

### 6.1 Slayttaki Örnek

Başlangıç matrisi (ekrandan, 00:30:00):

$$\left[\begin{array}{ccc|c} 1 & 3 & -1 & 10 \\ 3 & -1 & 2 & 5 \\ 1 & 5 & 2 & -3 \end{array}\right]$$

$S_1 + S_2 \to S_1$: birinci ve ikinci satır toplanıp birinci satıra yazılır: $1+3 = 4$, $3-1 = 2$, $-1+2 = 1$, $10+5 = 15$. Yeni birinci satır $[4\ \ 2\ \ 1 \mid 15]$ olur.

Slaytta ardından "$3 \cdot S_1 \to S_3$" yazılmış ve üçüncü satır $[12\ \ 6\ \ 3 \mid 45]$ gösterilmiştir. Hoca bu sonucun başlangıçtaki üçüncü satır $[1\ \ 5\ \ 2 \mid -3]$ ile ilgisiz göründüğünü, slaytın düzeltilmesi gerektiğini söyledi.

> **Ders sonrası not:** $[12\ \ 6\ \ 3 \mid 45]$, yeni birinci satırın 3 katıdır. Üçüncü satırın yerine yalnız bu yazılırsa eski üçüncü denklemin bilgisi kaybolur ve sistem artık aynı çözüme sahip olmaz. Geçerli işlem $S_3 + 3S_1 \to S_3$ olurdu: $[1+12\ \ 5+6\ \ 2+3 \mid -3+45] = [13\ \ 11\ \ 5 \mid 42]$.

## 7. Elementer Satır İşlemleriyle Ters Matris

Bir matris birim matrisle çarpılırsa değişmez; bir matris tersiyle çarpılırsa birim matris elde edilir: $A A^{-1} = I$. Buradan şu fikir çıkar: $A$'nın yanına birim matris konur, $[A \mid I]$. Elementer satır işlemleriyle sol taraf birim matris hâline getirilir. Aynı işlemler sağ tarafı da etkiler; sol taraf birim matris olduğunda sağ taraf $A^{-1}$ olur.

Matrisin tersinin alınabilmesi için kare olması gerekir, ama her kare matrisin tersi yoktur.

### 7.1 Örnek: $2\times2$ Matrisin Tersi

$A = \begin{bmatrix} 1 & 2 \\ 3 & 4 \end{bmatrix}$ (ekrandan, 00:35:00).

Sıra şöyledir: önce köşegenin altı (1. satır, 1. adım: 3 sıfır yapılır), sonra köşegen elemanları (2. adım: 1 yapılır), en son köşegenin üstü (3. adım: 2 sıfır yapılır).

1. adım: 3'ü sıfır yapmak için satırı kendisinden çıkaramayız; ama birinci satırın 3 katı ikinci satırdan çıkarılabilir ($-3S_1 + S_2 \to S_2$). İkinci satır: $3 - 3\cdot1 = 0$, $4 - 3\cdot2 = -2$, $0 - 3\cdot1 = -3$, $1 - 3\cdot0 = 1$:

$$\left[\begin{array}{cc|cc} 1 & 2 & 1 & 0 \\ 3 & 4 & 0 & 1 \end{array}\right] \to \left[\begin{array}{cc|cc} 1 & 2 & 1 & 0 \\ 0 & -2 & -3 & 1 \end{array}\right]$$

> **Hocanın vurgusu:** En diptekinin sıfır yapılması hemen hemen her yöntemde karşımıza gelecek; buna dikkat edin.

2. adım: birinci köşegen elemanı zaten 1'dir. 1 olmasaydı, örneğin 5 olsaydı satırın tamamı 5'e bölünürdü. İkinci köşegen elemanı $-2$'yi 1 yapmak için ikinci satır $-\frac{1}{2}$ ile çarpılır ($-\frac{1}{2}S_2 \to S_2$):

$$\left[\begin{array}{cc|cc} 1 & 2 & 1 & 0 \\ 0 & 1 & 3/2 & -1/2 \end{array}\right]$$

3. adım: üstteki 2'yi sıfır yapmak için ikinci satır $-2$ ile çarpılıp birinci satıra eklenir ($-2S_2 + S_1 \to S_1$). İkinci satırın ilk elemanı sıfır olduğu için birinci sütun bozulmaz:

$$\left[\begin{array}{cc|cc} 1 & 0 & -2 & 1 \\ 0 & 1 & 3/2 & -1/2 \end{array}\right] \quad\Rightarrow\quad A^{-1} = \begin{bmatrix} -2 & 1 \\ 3/2 & -1/2 \end{bmatrix}$$

Sonuç python ile doğrulandı. Hoca sırayı özetledi: en diptekinden başlandı, sonra köşegene, en son en tepedekine gidildi; önce alt taraf, sonra üst taraf halledilir.

Slayttaki not (ekrandan, 00:35:00): matrisin $(1,1)$ gözündeki değer 0 olmamalıdır. Sıfır ise ilk iş sıfırdan kurtarmaktır; bu yüzden satırların yeri değiştirilir.

Hoca aynı yöntemin üç, dört, beş bilinmeyenli denklemlerde de kullanılacağını söyledi.

## 8. Kare Olmayan Matrislerde Yaklaşık Ters

Kare olmayan matrisin tersi yoktur, ama yaklaşık tersi (pseudo-inverse) olabilir. Bu da her durumda bulunmayabilir. Kare olmayan matrisin yaklaşık tersi için önce bazı ön işlemler gerekir.

- Satır sayısı sütun sayısından büyükse (örneğin $3\times2$): transpoz ile kendisi çarpılır, $C = A^T A$. $2\times3$ ile $3\times2$ çarpılınca $2\times2$'lik bir kare matris elde edilir; daha küçük bir boyuta inilmiş olur. Bu kare matrisin tersi alınır, sonra tekrar transpozla çarpılır. Buna **soldan ters** denir.
- Sütun sayısı satır sayısından büyükse işlem tersinden yapılır: $C = A A^T$, sonra $C^{-1}$ bulunur. Buna **sağdan ters** denir.

Yaklaşık ters, yaklaşık hesaplamalarda işe yarar.

> **Ek bilgi (derste anlatılmadı):** Tam sütun ranklı uzun bir matris için soldan ters $(A^TA)^{-1}A^T$, tam satır ranklı geniş bir matris için sağdan ters $A^T(AA^T)^{-1}$ biçimindedir. Soldan ters $A$ ile soldan çarpılınca, sağdan ters $A$ ile sağdan çarpılınca birim matris verir.

## 9. Gauss-Jordan Eliminasyonuyla Matrisin Tersi

Az önce uygulanan yöntem aslında Gauss-Jordan eliminasyonudur. Bu kez $3\times3$'lük bir örnek (ekrandan, 00:40:00):

$$A = \begin{bmatrix} 5 & 2 & -4 \\ 1 & 4 & 2 \\ 2 & 3 & 6 \end{bmatrix}, \qquad [A \mid I]$$

**1. işlem: 1. satırı $a_{11}$'e böl.** Birinci satır 5'e bölünür:

$$\left[\begin{array}{ccc|ccc} 1 & 0.4 & -0.8 & 0.2 & 0 & 0 \\ 1 & 4 & 2 & 0 & 1 & 0 \\ 2 & 3 & 6 & 0 & 0 & 1 \end{array}\right]$$

**2. işlem: 2. satırdan $a_{21} \cdot$ 1. satır çıkar.** Köşegenin altının sıfır olması gerekir. $a_{21} = 1$ olduğu için ikinci satırdan birinci satırın 1 katı çıkarılır: $1 - 1 = 0$, $4 - 0.4 = 3.6$, $2 - (-0.8) = 2.8$, $0 - 0.2 = -0.2$:

$$\left[\begin{array}{ccc|ccc} 1 & 0.4 & -0.8 & 0.2 & 0 & 0 \\ 0 & 3.6 & 2.8 & -0.2 & 1 & 0 \\ 2 & 3 & 6 & 0 & 0 & 1 \end{array}\right]$$

Bir satır kendisiyle toplanıp çıkarılamaz, ancak başka bir satırla işlem yapılabilir. Üstteki satırın kullanılmasının nedeni, birinci satırın başı zaten 1 yapılmıştır ve tekrar bozulmamalıdır.

**3. işlem: 3. satırdan $a_{31} \cdot$ 1. satır çıkar.** Böylece birinci sütunun altı tamamen sıfırlanır (ara adım eklendi, python ile hesaplandı): $[0\ \ 2.2\ \ 7.6 \mid -0.4\ \ 0\ \ 1]$. Dördüncü satır olsaydı ondan $a_{41}$ kez, beşinci satırdan $a_{51}$ kez birinci satır çıkarılırdı; işlem $n$ satır için aynı düzende ilerler.

**4. işlem: 2. satırı $a_{22}$'ye böl.** İkinci satır $3.6$'ya bölünür, köşegen elemanı 1 olur.

**5. işlem: 2. sütunun üstünü ve altını sıfırla.** Önce üstten başlanır: birinci satırdan $a_{12}$ kez ikinci satır çıkarılır, sonra üçüncü satırdan $a_{32}$ kez ikinci satır çıkarılır. Genel kural: köşegen dışındaki her elemanı sıfırlamak için, o elemanın kendi katsayısı kadar, köşegeni o anda işlenen satır çıkarılır.

Hoca burada sınıfa sonraki adımı sordu; cevap: üçüncü satır kendi köşegen elemanına bölünerek 1 yapılır, sonra üçüncü sütunun geri kalanı sıfırlanır.

**6-7. işlem: 3. satırı $a_{33}$'e böl, 3. sütunun üstünü sıfırla.** Birinci satırdan $a_{13}$ kez, ikinci satırdan $a_{23}$ kez üçüncü satır çıkarılır. Üçüncü satırın ilk iki elemanı sıfır olduğu için bu çıkarma önceki sütunları bozmaz. Hoca sıfırların bilerek bu sırayla üretildiğini vurguladı: böylece son kısma kadar hiçbir satır tekrar bozulmaz.

Sonunda sol taraf birim matris, sağ taraf $A^{-1}$ olur. Ekranda yalnız ilk iki işlem okundu; sonuç python ile hesaplandı:

$$A^{-1} = \frac{1}{106}\begin{bmatrix} 18 & -24 & 20 \\ -2 & 38 & -14 \\ -5 & -11 & 18 \end{bmatrix} \approx \begin{bmatrix} 0.170 & -0.226 & 0.189 \\ -0.019 & 0.358 & -0.132 \\ -0.047 & -0.104 & 0.170 \end{bmatrix}$$

($\det A = 106$.)

Hoca, bir yapay zekâ aracına "$n\times n$'lik bir matrisin Gauss-Jordan yöntemiyle tersini bulan kodu yaz" denirse bunu kolayca yazacağını, algoritmanın basit olduğunu söyledi. Zorluğu maliyetidir: matris büyüdükçe döngü sayısı hızla artar.

> **Ders sonrası not:** Hoca maliyeti "$n^2$ defa döndürmek" diye anlattı. Gauss-Jordan ile $n\times n$ matrisin tersini bulmak büyük olasılıkla $O(n^3)$ işlem ister: $n$ sütunun her biri için $n$ satır, her satırda da yaklaşık $2n$ eleman güncellenir.

## 10. Dolaysız Yöntemler ve Cramer Yöntemi

Doğrusal denklem takımlarının çözüm yöntemleri iki gruptur: tam çözüm veren **dolaysız** yöntemler ve tam çözüm vermeyen **dolaylı** (iteratif) yöntemler. Bu derste dolaysız yöntemlere bakıldı.

### 10.1 Cramer Yöntemi

Cramer yöntemi, matris tersini bulma yönteminden çok farklı değildir. Denklem takımı katsayılar matrisi, bilinmeyenler vektörü ve sonuç vektörü olarak $[A][X] = [C]$ biçimine getirilir; az sayıda denklemden oluşan sistemlerde kullanılır (ekrandan, 00:45:00):

$$\begin{bmatrix} a_{11} & a_{12} & a_{13} \\ a_{21} & a_{22} & a_{23} \\ a_{31} & a_{32} & a_{33} \end{bmatrix}\begin{bmatrix} x_1 \\ x_2 \\ x_3 \end{bmatrix} = \begin{bmatrix} c_1 \\ c_2 \\ c_3 \end{bmatrix}$$

$x_1$'i bulmak için birinci sütunun yerine $c_1, c_2, c_3$ yazılır, diğer sütunlar aynen kalır; bu matrisin determinantı $|A|$'ya bölünür. $x_2$ için ikinci, $x_3$ için üçüncü sütunun yerine $C$ yazılır:

$$x_1 = \frac{\begin{vmatrix} c_1 & a_{12} & a_{13} \\ c_2 & a_{22} & a_{23} \\ c_3 & a_{32} & a_{33} \end{vmatrix}}{|A|}, \quad x_2 = \frac{\begin{vmatrix} a_{11} & c_1 & a_{13} \\ a_{21} & c_2 & a_{23} \\ a_{31} & c_3 & a_{33} \end{vmatrix}}{|A|}, \quad x_3 = \frac{\begin{vmatrix} a_{11} & a_{12} & c_1 \\ a_{21} & a_{22} & c_2 \\ a_{31} & a_{32} & c_3 \end{vmatrix}}{|A|}$$

$|A|$ hepsinde aynıdır; bir ölçekleme katsayısı gibi bir kez hesaplanır.

Hoca, hesap makinelerindeki doğrusal denklem çözücülerin genellikle bu yolu kullandığını söyledi: arkada bir determinant algoritması vardır ve $3\times3$ için gecikmeden hesaplar. Ama 7-8 değişkenli bir sistemde makine zorlanır, çünkü matris büyüdükçe determinant hesabı zorlaşır. Üç değişken için dört determinant (üç pay, bir $|A|$), sekiz değişken için dokuz determinant gerekir.

Derste üç bilinmeyenli bir örnek çözüldü: $|A|$ Sarrus yöntemiyle (ilk iki satır aşağıya tekrar yazılarak) $-5$ bulundu; $x_1$ için $C$ sütunu birinci sütunun yerine konup $-5$'e bölündü. Sonuçlar $1$, $3$ ve $-2$ çıktı. <!-- BELİRSİZ: Cramer örneğinin denklem sistemi kareye düşmedi; altyazıda yalnız "eksi 11, 8 ve 1" sütunu ve sonuçlar geçiyor, sistem yeniden kurulamadı. -->

> **Hocanın vurgusu:** Yöntem kolay görünür, ama $6\times6$'lık bir matrisin determinantını almak bile kolay değildir. İki-üç bilinmeyenli basit sistemler için uygundur.

## 11. Gauss Yok Etme (Eliminasyon) Yöntemi

### 11.1 Fikir

Yok etme yöntemleri doğrusal denklem sistemlerini çözer. Slayttaki soru: her doğrusal denklem sistemini çözer mi? Koşul: denklem sayısı bilinmeyen sayısına eşit olmalıdır. Adımlar (ekrandan, 00:50:00):

- Denklem sistemi genişletilmiş katsayılar matrisi şeklinde yazılır.
- Elementer satır işlemleri uygulanır.
- Katsayılar matrisi üst üçgen matris hâline getirilir.

Hoca üçgen biçimin neden istendiğini bir tahta örneğiyle anlattı. Bilinmeyenler $x, y, z$, sağ taraf $10, 18, 78$ olsun. Birinci satırın katsayıları $8, L, M$ ve $L = M = 0$ ise birinci denklem $8x + 0\cdot y + 0\cdot z = 10$ olur ve $x$ doğrudan bulunur: $x = 10/8$. İkinci satır $10, 7, 0$ ise $10x + 7y + 0\cdot z = 18$ olur; $x$ zaten bilindiği için yerine konup $y$ bulunur. Böylece önce $x$, sonra $y$, sonra $z$ aşama aşama bulunur. Tahtadaki bu örnek alt üçgen biçimdeydi; üst üçgen biçimde aynı mantık sondan başa işler.

Üst üçgen matriste köşegenin altındaki her şey sıfır, geri kalan elemanlar güncellenmiş yeni değerlerdir ($\bar{a}_{11}, \bar{a}_{12}, \ldots$). Sondaki denklemden başlanarak geriye doğru işlem yapılır: son denklemden $z$, sonra $y$, sonra $x$ bulunur. Bu, analitik yöntemdeki işin aynısıdır, ama sistematik hâlde.

### 11.2 Sayısal Örnek

Örnek sistem:

$$\begin{aligned} 3.6x + 2.4y - 1.8z &= 6.3 \\ 4.2x - 5.8y + 2.1z &= 7.5 \\ 0.8x + 3.5y + 6.5z &= 3.7 \end{aligned}$$

<!-- BELİRSİZ: Başlangıç sistemi kareye düşmedi. Birinci sütun (3.6, 4.2, 0.8) ve sağ taraf (6.3, 7.5, 3.7) LU örneği slaytından okundu; diğer katsayılar ekrandaki ara sonuçlardan geri hesaplandı ve python ile bütün ara adımları tutuyor. -->

Hoca katsayılar ondalıklı olduğu için analitik çözümün zor olduğunu, belki her şeyi 10 ile genişletip $36, 42, 8$ gibi sayılarla çalışılabileceğini, ama 10 ile düzelmeyen sayılarda işin iyice zorlaşacağını söyledi.

**1. işlem: 1. satırı $a_{11}$'e böl.** Birinci satır $3.6$'ya bölünür: $[1\ \ 0.667\ \ -0.5 \mid 1.75]$. Pivotu 1 yapmak, altındakileri sıfırlamanın yoludur.

**2. işlem: 2. satırı $a_{21}$'e böl, 2. satırdan 1. satırı çıkar, 2. satırı $a_{21}$ ile çarp.** Önce ikinci satır $4.2$'ye bölünür, ilk elemanı 1 olur; birinci satır çıkarılınca o eleman 0 olur; sonra satır tekrar $4.2$ ile çarpılır. Bölüp sonra çarpmak sonucu değiştirmez, net etkisi ikinci satırdan $4.2$ kez birinci satırın çıkarılmasıdır: $[0\ \ -8.6\ \ 4.2 \mid 0.15]$.

**3. işlem: 3. satırı $a_{31}$'e böl, 3. satırdan 1. satırı çıkar, 3. satırı $a_{31}$ ile çarp** (ekrandan, 00:55:00):

$$\left[\begin{array}{ccc|c} 1 & 0.667 & -0.5 & 1.75 \\ 0 & -8.6 & 4.2 & 0.15 \\ 0 & 2.966 & 6.9 & 2.3 \end{array}\right]$$

Sistem 4, 5, 6 satırlı olsaydı aynı işlem her satır için tekrarlanırdı.

**4. işlem: 2. satırı $a_{22}$'ye böl** ($-8.6$):

$$\left[\begin{array}{ccc|c} 1 & 0.667 & -0.5 & 1.75 \\ 0 & 1 & -0.489 & -0.017 \\ 0 & 2.966 & 6.9 & 2.3 \end{array}\right]$$

**5. işlem: 3. satırı $a_{32}$'ye böl, 3. satırdan 2. satırı çıkar, 3. satırı $a_{32}$ ile çarp.** Birinci sütundaki sıfır bozulmaz, onunla tekrar uğraşmaya gerek kalmaz:

$$\left[\begin{array}{ccc|c} 1 & 0.667 & -0.5 & 1.75 \\ 0 & 1 & -0.489 & -0.017 \\ 0 & 0 & 8.35 & 2.35 \end{array}\right]$$

Burada durulabilir: son satır $0\cdot x + 0\cdot y + 8.35z = 2.35$ demektir.

**6. işlem: 3. satırı $a_{33}$'e böl.** Son satır $[0\ \ 0\ \ 1 \mid 0.281]$ olur ve $z$ doğrudan okunur.

> **Ders sonrası not:** Slaytta ve hocanın anlatımında bu değer $2.81$ diye geçti (ekrandan, 00:55:00); doğrusu $2.35 / 8.35 \approx 0.281$'dir. Aynı sistemin LU çözümünde de $x_3 = 0.28$ bulunur.

Geriye doğru yerine koyma (python ile doğrulandı):

- $z \approx 0.2817$
- $y = -0.0174 + 0.4884 \cdot 0.2817 \approx 0.1201$
- $x = 1.75 - 0.6667 \cdot 0.1201 + 0.5 \cdot 0.2817 \approx 1.8108$

Hoca geriye doğru hesabın algoritmasını da anlattı: son indisten ($i = n$) başlanır ve her kök, sağ taraftan önceden bulunmuş köklerin katkıları çıkarılarak hesaplanır:

$$x_i = \frac{c_i - \sum_{j=i+1}^{n} a_{ij}\, x_j}{a_{ii}}, \qquad i = n, n-1, \ldots, 1$$

(Formül, hocanın sözlü anlatımına göre düzenlendi; köşegeni 1 yapılmış matriste payda 1'dir.)

## 12. Gauss-Jordan Yöntemiyle Denklem Çözümü

Gauss eliminasyonunun iyileştirilmiş hâli şudur: üst üçgen matriste kalmak yerine köşegenin üstü de sıfırlanır ve katsayılar matrisi tam bir birim matris hâline getirilir. O zaman kökler geriye doğru yerine koymaya gerek kalmadan doğrudan okunur. Bu, Gauss eliminasyonunun devamı gibidir ve **Gauss-Jordan yöntemi** adını alır.

Yukarıdaki örnekte son matriste $z$ doğrudan okunur ama $x$ ve $y$ okunamaz. Devam etmek için ikinci satırdaki $-0.489$ sıfırlanır: ikinci satıra üçüncü satırın $0.489$ katı eklenir. Bu güncelleme sağ tarafı da değiştirir ve $y$ de doğrudan okunur hâle gelir. Aynısı birinci satırdaki $0.667$ ve $-0.5$ için yapılınca sonuç:

$$\left[\begin{array}{ccc|c} 1 & 0 & 0 & x \\ 0 & 1 & 0 & y \\ 0 & 0 & 1 & z \end{array}\right], \qquad x \approx 1.81,\ y \approx 0.12,\ z \approx 0.28$$

(Sayısal sonuç python ile hesaplandı; derste yalnız işlemlerin yapılışı anlatıldı.)

## 13. LU Ayrıştırması (Slaytta Cholesky Yöntemi)

### 13.1 Neden Ayrıştırma?

Gauss eliminasyonu ve Gauss-Jordan tam çözümü bulur, ama $n\times n$'lik bir matris için maliyetlidir. Bunu hızlandırmak için katsayılar matrisi biri alt üçgen (lower), diğeri üst üçgen (upper) olan iki basit matrise ayrıştırılır. Slayt bu yöntemi "Yoğunlaştırılmış Yoketme Yöntemleri" başlığı altında **Cholesky yöntemi** olarak veriyor (ekrandan, 01:00:00):

$$[A][X] = [C] \;\Rightarrow\; [L][U][X] = [C]$$

$U$ ile $X$'in çarpımına $Y$ denir:

$$[U][X] = [Y], \qquad [L][Y] = [C]$$

$A$ $n\times n$ ise $L$ ve $U$ da $n\times n$'dir. $U$ ile $X$'i çarpmak kolaydır, çünkü $U$'nun içinde çok sayıda sıfır vardır. Hiçbir şey değişmez; yalnız matris daha basit parçalarla gösterilmiştir.

> **Ders sonrası not:** Slaytta "Cholesky" adı verilen yöntem genel LU ayrıştırmasıdır; köşegeni 1 olan $U$ ile yapılan bu biçim Crout yöntemi olarak da bilinir. Asıl Cholesky ayrıştırması simetrik pozitif tanımlı matrisler için $A = LL^T$ biçimindedir. Hoca da yöntemi çoğunlukla "LU yöntemi" diye andı.

### 13.2 Maliyet Hakkında Hocanın Anlatımı

Hoca $n$, $2n$ ve $n^2$ fonksiyonlarının $n$ sonsuza giderken nasıl büyüdüğünü sordu. $n$ bir doğrudur, $2n$ biraz daha diktir, $n^2$ ise bir noktadan sonra çok hızlı büyür. Hocanın anlatımına göre $L$ ve $U$'ya ayrıştırmanın maliyeti $n$ ve $n$, toplam $2n$ gibidir; $3n$, $4n$, $5n$ olsa bile $n$ tane $n$'e ulaşana kadar $n^2$'nin altında kalır.

Hocanın benzetmesi: dik bir yokuşu bir seferde çıkmak yerine, bazı hayvanların yaptığı gibi yokuşu eğimli eğimli, az eğimli parçalarla çıkmak hedefe ulaşmanın maliyetini düşürür.

Hoca sonunda burada da $n^2$ mertebesinde bir karmaşıklık olduğunu, ama sabit terimler ve alt mertebe terimler yüzünden daha hızlı sonuca gidildiğini ekledi. Excel ya da JavaScript gibi ortamlardaki bazı kütüphanelerin matris tersi ve benzeri işlemlerde Cholesky ya da LU yöntemini kullandığını söyledi.

> **Ders sonrası not:** Bu anlatım büyük olasılıkla yuvarlanmış bir sezgidir. $n\times n$ matrisin LU ayrıştırması da Gauss eliminasyonu gibi $O(n^3)$ işlem ister (yaklaşık $\frac{2}{3}n^3$). LU'nun asıl kazancı, ayrıştırma bir kez yapıldıktan sonra her yeni sağ taraf $C$ için çözümün yalnız iki üçgen sistemle, $O(n^2)$ işlemle yapılabilmesidir.

### 13.3 $L$ ve $U$ Elemanlarının Bulunması

Ayrıştırma (ekrandan, 01:05:00):

$$\begin{bmatrix} a_{11} & a_{12} & a_{13} \\ a_{21} & a_{22} & a_{23} \\ a_{31} & a_{32} & a_{33} \end{bmatrix} = \begin{bmatrix} L_{11} & 0 & 0 \\ L_{21} & L_{22} & 0 \\ L_{31} & L_{32} & L_{33} \end{bmatrix}\begin{bmatrix} 1 & U_{12} & U_{13} \\ 0 & 1 & U_{23} \\ 0 & 0 & 1 \end{bmatrix}$$

Hoca bu ayrıştırmayı "LU decomposition" diye adlandırdı; SVD ayrıştırmasının da var olduğunu, farklı amaçlar için kullanıldığını, bu ders için LU'nun yeterli olduğunu söyledi.

Elemanlar matris çarpımı açılarak sırayla bulunur. Hoca sınıfa $L$'nin birinci satırı ile $U$'nun birinci sütununun çarpımını sordu: $L_{11}\cdot1 + 0\cdot0 + 0\cdot0$. Bir öğrenci bunun $a_{11}$'e eşit olduğunu söyledi. Doğru: iki matrisin çarpımı $A$'ya eşit olacağı için $L_{11} = a_{11}$ baştan bulunur.

$L$'nin birinci satırı ile $U$'nun ikinci sütunu çarpılırsa $L_{11} U_{12} = a_{12}$ çıkar; $L_{11}$ bilindiği için $U_{12} = a_{12}/L_{11}$ bulunur. Benzer biçimde $L_{11} U_{13} = a_{13}$'ten $U_{13}$ bulunur. Hocanın deyişiyle bu "çorap söküğü gibi" gelir: $L_{11}$'den $U_{12}$ ve $U_{13}$'e, oradan $L_{21}$'e, $L_{21}$ ve $U_{12}$'den $L_{22}$'ye geçilir; aşağı doğru genişleyerek bütün $L$ ve $U$ elemanları yerine koyma yoluyla bulunur. Köşegen elemanı doğrudan bulunur; köşegen dışındakiler ise bilinenler çıkarılıp ilgili köşegen elemanına bölünerek (oranlanarak) bulunur.

> **Ek bilgi (derste anlatılmadı):** Bu biçim için genel formüller $L_{ij} = a_{ij} - \sum_{k=1}^{j-1} L_{ik}U_{kj}$ ($i \ge j$) ve $U_{ij} = \dfrac{a_{ij} - \sum_{k=1}^{i-1} L_{ik}U_{kj}}{L_{ii}}$ ($i < j$) şeklindedir.

### 13.4 Çözüm: Önce $LY = C$, Sonra $UX = Y$

Hoca sıranın önemli olduğunu vurguladı: $A = LU$'dur, $UL$ değil. Önce $U$ ile $X$'in çarpımına $Y$ denir; $L$ ile $Y$'nin çarpımı $C$'yi verir. Önce $Y$, sonra $X$ bulunur.

Örnek, Gauss eliminasyonundaki sistemin aynısıdır (ekrandan, 01:10:00).

**$[L][Y] = [C]$, $Y$ çözülür:**

$$\begin{bmatrix} 3.6 & 0 & 0 \\ 4.2 & -8.6 & 0 \\ 0.8 & 2.96 & 8.4 \end{bmatrix}\begin{bmatrix} y_1 \\ y_2 \\ y_3 \end{bmatrix} = \begin{bmatrix} 6.3 \\ 7.5 \\ 3.7 \end{bmatrix}$$

- $y_1 = 6.3 / 3.6 = 1.75$
- $4.2 \cdot 1.75 - 8.6\, y_2 = 7.5 \Rightarrow y_2 \approx -0.02$ (ara adım eklendi)
- $0.8 \cdot 1.75 + 2.96 \cdot (-0.02) + 8.4\, y_3 = 3.7$, yani $1.4 - 0.059 + 8.4\, y_3 = 3.7 \Rightarrow y_3 = 0.28$

**$[U][X] = [Y]$, $X$ çözülür:**

$$\begin{bmatrix} 1 & 0.67 & -0.5 \\ 0 & 1 & -0.49 \\ 0 & 0 & 1 \end{bmatrix}\begin{bmatrix} x_1 \\ x_2 \\ x_3 \end{bmatrix} = \begin{bmatrix} 1.75 \\ -0.02 \\ 0.28 \end{bmatrix}$$

- $x_3 = 0.28$
- $x_2 - 0.49 \cdot 0.28 = -0.02 \Rightarrow x_2 = 0.12$
- $x_1 + 0.08 - 0.14 = 1.75 \Rightarrow x_1 = 1.81$

$L$ ve $U$ python ile yeniden hesaplandı: $L_{32} \approx 2.967$, $L_{33} \approx 8.349$ (slaytta 8.4'e yuvarlanmış), $U_{23} \approx -0.488$. Kesin çözüm $x \approx (1.8108,\ 0.1201,\ 0.2817)$ olup slayttaki sonuçla uyuşur. $L$'nin birinci sütunu $A$'nın birinci sütunu, $U$'nun satırları da Gauss eliminasyonundaki köşegeni 1 yapılmış satırlarla aynıdır; bu, iki yöntemin aynı hesabı farklı düzende yaptığını gösterir.

### 13.5 Dolaysız Yöntemlerin Ortak Noktası

Cramer, Gauss, Gauss-Jordan ve LU dolaysız yöntemlerdir: hangisi olursa olsun, yavaş ya da hızlı, tam sonuca götürür. Hoca bir sonraki derste bu konudan devam edileceğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Derste kısaca ayrımı yapılan dolaylı yöntemler (örneğin Jacobi ve Gauss-Seidel iterasyonları) bir başlangıç tahmininden başlayıp çözüme adım adım yaklaşır; çok büyük ve seyrek sistemlerde tam çözümün maliyeti yüksek olduğunda tercih edilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:08:22): Bir doğrusal denklem takımının kesin çözümüne algoritmik olarak ulaşabiliyorsak, yaklaşık çözümle neden ilgilenelim?

> **Çözüm:** Tam çözümün süre ve bellek maliyeti yaklaşık çözümün maliyetinden çok büyükse ($\text{Cost}_{\text{exact}} \gg \text{Cost}_{\text{approximate}}$) yaklaşık çözüm tercih edilir. Aksi hâlde hedef tam çözümdür.

**Soru 2** (derste sözlü, 00:17:14; ekrandan, 00:20:00): Bir matrisin simetrik olup olmadığını kontrol eden bir algoritma nasıl yazılır? Simetrik olduğunu bulmak mı kolaydır, olmadığını bulmak mı?

> **Çözüm:** Matris kare olmalıdır. İki iç içe döngüyle $i \ne j$ olan her çift için $a_{ij}$ ile $a_{ji}$ karşılaştırılır; köşegene bakılmaz. Eşit olmayan ilk çift bulununca döngü bitirilir ve matris simetrik değildir. Simetrik olmadığını göstermek daha kolaydır, çünkü bir karşıt örnek yeter; simetrik olduğunu göstermek için bütün çiftlere bakmak gerekir.

**Soru 3** (ekrandan, 00:35:00): $A = \begin{bmatrix} 1 & 2 \\ 3 & 4 \end{bmatrix}$ matrisinin tersini elementer satır işlemleriyle bulunuz.

> **Çözüm:** $-3S_1 + S_2 \to S_2$, $-\frac{1}{2}S_2 \to S_2$, $-2S_2 + S_1 \to S_1$ işlemleriyle $[A \mid I] \to [I \mid A^{-1}]$ ve $A^{-1} = \begin{bmatrix} -2 & 1 \\ 3/2 & -1/2 \end{bmatrix}$ (ayrıntı Bölüm 7.1'de).

**Soru 4** (ekrandan, 00:40:00): $A = \begin{bmatrix} 5 & 2 & -4 \\ 1 & 4 & 2 \\ 2 & 3 & 6 \end{bmatrix}$ matrisinin tersini Gauss-Jordan eliminasyonuyla bulunuz.

> **Çözüm (derste yalnız ilk adımlar verildi, sonuç python ile hesaplandı):** İlk iki adım: $[1\ \ 0.4\ \ -0.8 \mid 0.2\ \ 0\ \ 0]$ ve $[0\ \ 3.6\ \ 2.8 \mid -0.2\ \ 1\ \ 0]$. Sonuç: $A^{-1} = \dfrac{1}{106}\begin{bmatrix} 18 & -24 & 20 \\ -2 & 38 & -14 \\ -5 & -11 & 18 \end{bmatrix}$.

**Soru 5** (derste sözlü, 00:48:48; ekrandan, 00:50:00): Katsayılar matrisinin birinci satırı $8, 0, 0$ ve sağ tarafın ilk elemanı 10 ise hangi bilinmeyen doğrudan bulunur?

> **Çözüm:** $8x + 0\cdot y + 0\cdot z = 10$ olduğu için $x = 10/8 = 1.25$ doğrudan bulunur. Üçgen matris biçiminin amacı budur: bilinmeyenler sırayla, yerine koyarak bulunur.

**Soru 6** (ekrandan, 00:55:00 ve 01:10:00): $3.6x + 2.4y - 1.8z = 6.3$, $4.2x - 5.8y + 2.1z = 7.5$, $0.8x + 3.5y + 6.5z = 3.7$ sistemini Gauss eliminasyonu ve LU ayrıştırmasıyla çözünüz.

> **Çözüm:** Gauss eliminasyonuyla üst üçgen biçim $x + 0.667y - 0.5z = 1.75$, $y - 0.489z = -0.017$, $8.35z = 2.35$ olur. LU ile $Y = (1.75,\ -0.02,\ 0.28)$ bulunur. Sonuç: $x \approx 1.81$, $y \approx 0.12$, $z \approx 0.28$ (python ile doğrulandı). Sistemin başlangıç katsayılarının bir kısmı ekrandaki ara sonuçlardan geri hesaplanmıştır.

**Soru 7** (derste sözlü, 01:02:17): $n$ sonsuza giderken $n$, $2n$ ve $n^2$ fonksiyonlarından hangisi en hızlı büyür?

> **Çözüm:** $n^2$. $kn$ biçimindeki her doğrusal fonksiyon, yeterince büyük $n$ için $n^2$'nin altında kalır.

**Soru 8** (derste sözlü, 01:04:51; ekrandan, 01:05:00): $A = LU$ ayrıştırmasında $L$'nin birinci satırı ile $U$'nun birinci sütununun çarpımı ($L_{11}\cdot1 + 0\cdot0 + 0\cdot0$) neye eşittir?

> **Çözüm:** $a_{11}$'e. Buradan $L_{11} = a_{11}$ bulunur; ardından $L_{11}U_{12} = a_{12}$ ile $U_{12}$, $L_{11}U_{13} = a_{13}$ ile $U_{13}$ hesaplanır.

## Dersin Toparlaması

Bu derste doğrusal denklem takımlarının tam çözüm veren (dolaysız) yöntemleri ele alındı. Önce yaklaşık çözümün neden gerekebileceği maliyet açısından tartışıldı, ardından denklem takımı $[A][X] = [C]$ matris biçimine getirildi ve gerekli matris işlemleri (transpoz, simetri, kofaktör, adjoint, toplama, çarpma) tekrar edildi. Elementer satır işlemleriyle $[A \mid I] \to [I \mid A^{-1}]$ dönüşümü üzerinden ters matris bulundu; kare olmayan matrisler için soldan ve sağdan yaklaşık ters fikri verildi.

Çözüm yöntemlerinden Cramer yöntemi determinantlarla, Gauss eliminasyonu üst üçgen biçim ve geriye doğru yerine koymayla, Gauss-Jordan yöntemi birim matris biçimiyle, LU ayrıştırması da iki üçgen sistemin art arda çözülmesiyle işlendi. Aynı üç bilinmeyenli sistemin Gauss ve LU ile çözümü iki yöntemin aynı hesabı farklı düzende yaptığını gösterdi. Bir sonraki derste dolaysız yöntemlerden devam edilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
