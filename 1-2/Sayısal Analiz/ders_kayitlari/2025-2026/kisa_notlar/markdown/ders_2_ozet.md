# Ders 2 Çalışma Özeti

## Genel Konular

- Doğrusal denklem takımlarında tam ve yaklaşık çözüm
  - Doğrusal denklem takımları için iki tür algoritmik çözüm vardır: tam (kesin) çözüm veren dolaysız yöntemler ve yaklaşık çözüm veren dolaylı yöntemler.
  - Tam çözüm algoritmik olarak bulunabildiği hâlde yaklaşık çözümün tercih edilmesinin nedeni maliyettir. Tam çözümün süre ve bellek maliyeti yaklaşık çözümünkinden çok büyükse ($\text{Cost}_{\text{exact}} \gg \text{Cost}_{\text{approximate}}$) yaklaşık çözüm seçilir (ekrandan, 00:10:00).
  - Kök bulma konusunda tam çözüme baştan ulaşılamayacağı kabul ediliyordu; bu konuda ise tam çözüm vardır, sorun onun maliyetidir.
- Doğrusal denklem ve doğrusal denklem takımı
  - Bilinmeyenler yalnız birinci dereceden bulunur, birbirleriyle çarpılmaz, önlerinde yalnız sabit katsayı vardır (örnek: $3x - 3y = 8$, $8x + 5y = 26$).
  - $n$ bilinmeyen için birbirinden bağımsız $n$ denklem gerekir. Birden çok doğrusal denklemin oluşturduğu sisteme doğrusal denklem takımı denir.
  - Yok etme ya da yerine koyma gibi analitik yöntemler iki-üç bilinmeyende işe yarar. Bilinmeyen sayısı arttığında (5, 15 bilinmeyen) ve katsayılar tam sayı olmadığında (örneğin $3.8x + 7.26y = 8.63$) elle çözüm mantıksızlaşır. Bu yüzden sistem matris biçimine getirilir.
- Matris biçimi
  - $3x + 5y = 0$, $8x - 7y = 78$ sistemi $\begin{bmatrix} 3 & 5 \\ 8 & -7 \end{bmatrix}\begin{bmatrix} x \\ y \end{bmatrix} = \begin{bmatrix} 0 \\ 78 \end{bmatrix}$ olarak yazılır: $2\times2$ katsayılar matrisi ile $2\times1$ bilinmeyenler vektörü çarpılır, $2\times1$ sonuç elde edilir (ekrandan, 00:15:00).
  - Matris elemanı $a_{ij}$ önce satır, sonra sütun indisiyle anılır. C dilinde indis sıfırdan başladığı için $a_{12}$ elemanı `A[0][1]` olur.
- Matris işlemlerinin tekrarı
  - Transpoz: satırlar sütun yapılır. $A^T = A$ ise matris simetriktir (ekrandan, 00:20:00).
  - Kofaktör: elemanın bulunduğu satır ve sütun silinir, kalan matrisin determinantı $(-1)^{i+j}$ ile çarpılır. Örneğin $\alpha_{22} = (-1)^{2+2}\begin{vmatrix} a_{11} & a_{13} \\ a_{31} & a_{33} \end{vmatrix}$.
  - Kofaktörlerden oluşan matrisin transpozu adjoint (ek) matristir; ters matris $A^{-1} = \dfrac{\operatorname{adj}(A)}{\det(A)}$ ile bulunur. Bu yol çok maliyetlidir.
  - Toplama ve çıkarma için boyutlar aynı olmalıdır; bu işlemler lineerdir: $2x + 3y = 0$ ile $5x + 8y = 5$ taraf tarafa toplanabilir.
    - Ders sonrası not: hoca ve tahtadaki yazı toplamı $8x + 11y = 5$ diye verdi (ekrandan, 00:25:00); doğrusu $7x + 11y = 5$'tir.
  - Çarpım: $(x \times y)$ ile $(y \times z)$ matrisin çarpımı $(x \times z)$ olur; birincinin sütun sayısı ikincinin satır sayısına eşit olmalıdır. Her eleman, bir satır ile bir sütunun nokta çarpımıdır (ekrandan, 00:25:00).
  - Matrisler birbirine bölünmez, yalnız bir sayıya bölünerek ölçeklenebilir.
- Elementer satır işlemleri (genişletilmiş katsayılar matrisi üzerinde)
  - Bir satır sıfırdan farklı bir sayıyla çarpılabilir.
  - İki satırın yeri değiştirilebilir.
  - Bir satır (ya da bir sayıyla çarpılmış hâli) başka bir satıra eklenebilir (ekrandan, 00:30:00).
  - Orijinal matris ile genişletilmiş ve üzerinde elementer satır işlemi yapılmış matrislerin çözümleri aynıdır.
- Elementer satır işlemleriyle ters matris
  - $[A \mid I]$ yazılır; sol taraf birim matrise getirildiğinde sağ taraf $A^{-1}$ olur.
  - Sıra: önce köşegenin altı sıfırlanır, sonra köşegen elemanları 1 yapılır, en son köşegenin üstü sıfırlanır (ekrandan, 00:35:00).
  - $A = \begin{bmatrix} 1 & 2 \\ 3 & 4 \end{bmatrix}$ için $A^{-1} = \begin{bmatrix} -2 & 1 \\ 3/2 & -1/2 \end{bmatrix}$.
  - Matrisin $(1,1)$ elemanı 0 olmamalıdır; 0 ise satırların yeri değiştirilir.
- Kare olmayan matrislerde yaklaşık ters (pseudo-inverse)
  - Satır sayısı sütun sayısından büyükse $C = A^T A$ (kare matris) kurulur, onun tersi alınır: soldan ters.
  - Sütun sayısı satır sayısından büyükse $C = A A^T$ kurulur: sağdan ters.
- Gauss-Jordan eliminasyonuyla matrisin tersi
  - Örnek: $A = \begin{bmatrix} 5 & 2 & -4 \\ 1 & 4 & 2 \\ 2 & 3 & 6 \end{bmatrix}$ (ekrandan, 00:40:00).
  - Adımlar: satırı köşegen elemanına bölerek köşegeni 1 yapmak, sonra o sütunun diğer elemanlarını o satırın uygun katını çıkararak sıfırlamak; her sütun için tekrar.
- Dolaysız yöntemler: Cramer yöntemi
  - Sistem $[A][X] = [C]$ biçimine getirilir. $x_k$ için $A$'nın $k$. sütunu yerine $C$ yazılır, determinantı $|A|$'ya bölünür (ekrandan, 00:45:00).
  - Az sayıda denklem için uygundur; $n$ bilinmeyen için $n+1$ determinant gerekir, büyük matrislerde determinant hesabı çok zorlaşır.
- Dolaysız yöntemler: Gauss yok etme (eliminasyon) yöntemi
  - Denklem sayısı bilinmeyen sayısına eşit olmalıdır. Genişletilmiş katsayılar matrisi elementer satır işlemleriyle üst üçgen matris hâline getirilir (ekrandan, 00:50:00).
  - Son denklemden başlayarak geriye doğru yerine koyma ile önce $z$, sonra $y$, sonra $x$ bulunur.
  - Örnek sistem ($3.6x + 2.4y - 1.8z = 6.3$, $4.2x - 5.8y + 2.1z = 7.5$, $0.8x + 3.5y + 6.5z = 3.7$; katsayılar ekrandaki ara sonuçlardan ve LU örneğinden geri hesaplandı) için son üst üçgen biçim (ekrandan, 00:55:00):
    - $x + 0.667y - 0.5z = 1.75$
    - $y - 0.489z = -0.017$
    - $z = 0.281$
- Gauss-Jordan yöntemiyle denklem çözümü
  - Gauss eliminasyonu devam ettirilip köşegenin üstü de sıfırlanır, katsayılar matrisi birim matris olur; kökler geriye doğru yerine koymaya gerek kalmadan doğrudan okunur.
- LU ayrıştırması (slaytta "Cholesky yöntemi", "yoğunlaştırılmış yoketme yöntemleri" başlığı altında)
  - $[A] = [L][U]$: $L$ alt üçgen, $U$ köşegeni 1 olan üst üçgen matristir (ekrandan, 01:05:00).
  - $[L][U][X] = [C]$ yazılır; önce $[L][Y] = [C]$ ileri yerine koymayla $Y$, sonra $[U][X] = [Y]$ geriye yerine koymayla $X$ bulunur (ekrandan, 01:00:00).
  - Elemanlar sırayla bulunur: $L_{11} = a_{11}$, $U_{12} = a_{12}/L_{11}$, $U_{13} = a_{13}/L_{11}$, sonra $L_{21}$, $L_{22}$, ...
  - Örnekte $Y = (1.75,\ -0.02,\ 0.28)$ ve $X = (1.81,\ 0.12,\ 0.28)$ bulundu (ekrandan, 01:10:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Yaklaşık çözümün gerekçesi maliyettir
  - Tam çözüm mümkün olduğu hâlde süre ve bellek maliyeti çok büyükse yaklaşık yöntemlere gidilir; aksi hâlde hedef her zaman tam çözümdür.
- Simetrik olmama durumunu bulmak daha kolaydır (karşıt örnek)
  - Simetri kontrolünde köşegen atlanır ve $a_{ij} = a_{ji}$ karşılaştırılır. Tek bir eşitsizlik bulununca döngü bitirilir, çünkü matrisin simetrik olmadığını göstermeye bir karşıt örnek (counter example) yeter.
  - İkili sonuçlu (ya 1 ya 0) bir problemde birini ispatlamak zorsa, tersini ispatlamak daha kolay olabilir.
- En alttakinden başlayarak sıfırlama
  - Ters matris ve eliminasyon işlemlerinde önce köşegenin altı sıfırlanır; sıra, daha önce yapılan sıfırları bozmayacak şekilde seçilir. Bir satır kendisiyle değil, ancak başka bir satırla (üstteki, zaten düzenlenmiş satırla) toplanıp çıkarılır.
- Algoritmik düşünme
  - Elementer satır işlemleri analitik yok etme yöntemini programlanabilir hâle getirir. Gauss-Jordan ile tersi bulan kodu yazmak kolaydır, ama maliyeti matris büyüdükçe hızla artar.
- LU ayrıştırmasının fikri
  - Tek bir zor işlem yerine iki kolay üçgen sistem çözülür; hoca bunu "dik bir yokuşu bir seferde çıkmak yerine az eğimli yokuşlardan çıkmak" benzetmesiyle anlattı.
  - Önce $L$, sonra $U$: sıra önemlidir ($A = LU$).

## Kısa Tekrar Notları

- Dolaysız (tam çözüm) yöntemler: Cramer, Gauss eliminasyonu, Gauss-Jordan, LU (slaytta Cholesky).
- Matris çarpımı için iç boyutlar eşit olmalı: $(m\times n)(n\times p) = (m\times p)$.
- $A^{-1} = \operatorname{adj}(A)/\det(A)$; pratikte $[A \mid I] \to [I \mid A^{-1}]$ ile bulunur.
- Satır işlemleri: çarpma, yer değiştirme, bir satırın katını başka satıra ekleme. Çözümü değiştirmez.
- Pivot ($a_{11}$) sıfırsa satır değiştir.
- Kare olmayan matris: uzun matriste $A^TA$ (soldan ters), geniş matriste $AA^T$ (sağdan ters).
- Cramer: $x_k = \det(A_k)/\det(A)$, $A_k$: $k$. sütunu $C$ ile değiştirilmiş matris.
- Gauss: üst üçgen + geriye yerine koyma. Gauss-Jordan: birim matris, kökler doğrudan.
- LU: $LY = C$ (ileri), $UX = Y$ (geri).
- Örnek sistemin çözümü: $x \approx 1.81$, $y \approx 0.12$, $z \approx 0.28$.

## Detaylı Açıklamalar

- Simetri kontrolü algoritması
  - Hocanın tahtaya yazdığı iskelet: `for i = 1 → N`, `for j = 1 → N`, `if (i ≠ j)` ise $a_{ij}$ ile $a_{ji}$ karşılaştırılır (ekrandan, 00:20:00). Simetrik olabilmesi için matrisin kare olması gerekir.
  - Örnekte $\begin{bmatrix} 1 & 2 & 3 \\ 2 & 5 & 6 \\ 3 & 6 & 9 \end{bmatrix}$ simetriktir. $a_{21}$ yerine 8 yazılırsa ilk karşılaştırmada $2 \ne 8$ çıkar ve döngü hemen bitirilebilir.
- Elementer satır işlemlerinin örneği (ekrandan, 00:30:00)
  - Başlangıç: $\left[\begin{array}{ccc|c} 1 & 3 & -1 & 10 \\ 3 & -1 & 2 & 5 \\ 1 & 5 & 2 & -3 \end{array}\right]$.
  - $S_1 + S_2 \to S_1$ ile ilk satır $[4\ \ 2\ \ 1 \mid 15]$ olur.
  - Slaytta ardından "$3 \cdot S_1 \to S_3$" yazılıp üçüncü satır $[12\ \ 6\ \ 3 \mid 45]$ gösterilmiştir. Hoca bu sonucun başlangıçtaki üçüncü satırla ilgisiz göründüğünü ve slaytın düzeltilmesi gerektiğini söyledi.
  - Ders sonrası not: $[12\ \ 6\ \ 3 \mid 45]$, yeni birinci satırın 3 katıdır; üçüncü satırın yerine yalnız bu yazılırsa eski üçüncü satırın bilgisi kaybolur ve çözüm değişir. Geçerli işlem $S_3 + 3S_1 \to S_3$ olurdu ve $[13\ \ 11\ \ 5 \mid 42]$ verirdi.
- $2\times2$ ters matris örneği (ekrandan, 00:35:00)
  - $\left[\begin{array}{cc|cc} 1 & 2 & 1 & 0 \\ 3 & 4 & 0 & 1 \end{array}\right] \xrightarrow{-3S_1 + S_2 \to S_2} \left[\begin{array}{cc|cc} 1 & 2 & 1 & 0 \\ 0 & -2 & -3 & 1 \end{array}\right] \xrightarrow{-\frac{1}{2}S_2 \to S_2} \left[\begin{array}{cc|cc} 1 & 2 & 1 & 0 \\ 0 & 1 & 3/2 & -1/2 \end{array}\right] \xrightarrow{-2S_2 + S_1 \to S_1} \left[\begin{array}{cc|cc} 1 & 0 & -2 & 1 \\ 0 & 1 & 3/2 & -1/2 \end{array}\right]$
  - Sonuç python ile doğrulandı.
- Gauss-Jordan ile $3\times3$ ters matris (ekrandan, 00:40:00)
  - 1. işlem: 1. satır $a_{11} = 5$'e bölünür: $[1\ \ 0.4\ \ -0.8 \mid 0.2\ \ 0\ \ 0]$.
  - 2. işlem: 2. satırdan $a_{21} \cdot$ 1. satır çıkarılır: $[0\ \ 3.6\ \ 2.8 \mid -0.2\ \ 1\ \ 0]$.
  - Sonra 3. satırdan $a_{31} \cdot$ 1. satır çıkarılır, 2. satır $3.6$'ya bölünür, 2. sütunun üstü ve altı sıfırlanır; en son 3. satır köşegen elemanına bölünür ve 3. sütunun üstü sıfırlanır.
  - Sonuç (python ile hesaplandı, derste yalnız ilk adımlar ekranda okundu): $A^{-1} = \dfrac{1}{106}\begin{bmatrix} 18 & -24 & 20 \\ -2 & 38 & -14 \\ -5 & -11 & 18 \end{bmatrix} \approx \begin{bmatrix} 0.170 & -0.226 & 0.189 \\ -0.019 & 0.358 & -0.132 \\ -0.047 & -0.104 & 0.170 \end{bmatrix}$.
- Cramer örneği
  - Üç bilinmeyenli bir sistem için $|A| = -5$ bulundu ve kökler $1$, $3$, $-2$ olarak hesaplandı. <!-- BELİRSİZ: Cramer örneğinin denklem sistemi kareye düşmedi; altyazıda yalnız "eksi 11, 8 ve 1" sütunu ve sonuçlar geçiyor. -->
  - Hesap makineleri küçük sistemleri determinant yoluyla çözer; 7-8 değişkende zorlanır.
- Gauss eliminasyonu adımları (ekrandan, 00:55:00)
  - 1. işlem: 1. satır $a_{11} = 3.6$'ya bölünür.
  - 2. işlem: 2. satır $a_{21}$'e bölünür, 1. satır çıkarılır, sonuç tekrar $a_{21}$ ile çarpılır (sonuç: 2. satırdan $a_{21}$ kez 1. satır çıkarılmış olur): $[0\ \ -8.6\ \ 4.2 \mid 0.15]$.
  - 3. işlem: aynısı 3. satır için $a_{31}$ ile: $[0\ \ 2.966\ \ 6.9 \mid 2.3]$.
  - 4. işlem: 2. satır $a_{22} = -8.6$'ya bölünür: $[0\ \ 1\ \ -0.489 \mid -0.017]$.
  - 5. işlem: 3. satırdan $a_{32}$ kez 2. satır çıkarılır: $[0\ \ 0\ \ 8.35 \mid 2.35]$.
  - 6. işlem: 3. satır $8.35$'e bölünür.
  - Ders sonrası not: slaytta ve hocanın anlatımında son değer $z = 2.81$ diye geçti; doğrusu $2.35/8.35 \approx 0.281$'dir. LU örneğindeki $x_3 = 0.28$ de bunu doğrular.
  - Geriye doğru yerine koyma: $x_i = \dfrac{c_i - \sum_{j=i+1}^{n} a_{ij}x_j}{a_{ii}}$, $i = n, n-1, \ldots, 1$.
- LU örneği (ekrandan, 01:10:00)
  - $L = \begin{bmatrix} 3.6 & 0 & 0 \\ 4.2 & -8.6 & 0 \\ 0.8 & 2.96 & 8.4 \end{bmatrix}$, $C = (6.3,\ 7.5,\ 3.7)$: $y_1 = 1.75$, $y_2 = -0.02$, $1.4 - 0.059 + 8.4y_3 = 3.7 \Rightarrow y_3 = 0.28$.
  - $U = \begin{bmatrix} 1 & 0.67 & -0.5 \\ 0 & 1 & -0.49 \\ 0 & 0 & 1 \end{bmatrix}$: $x_3 = 0.28$, $x_2 - 0.49 \cdot 0.28 = -0.02 \Rightarrow x_2 = 0.12$, $x_1 + 0.08 - 0.14 = 1.75 \Rightarrow x_1 = 1.81$.
  - $L$ ve $U$ python ile yeniden hesaplandı; $L_{33} \approx 8.35$ (slaytta yuvarlanmış hâli 8.4).
- Karmaşıklık hakkında
  - Hoca Gauss ve Gauss-Jordan yöntemlerinin maliyetini "$n^2$" olarak anlattı ve LU ayrıştırmasının bunu "iki tane $n$'lik" işleme indirdiğini söyledi.
  - Ders sonrası not: büyük olasılıkla yuvarlanmış bir anlatımdır. Gauss eliminasyonu ve LU ayrıştırmasının kendisi $n\times n$ matris için $O(n^3)$ işlem ister; LU'nun asıl kazancı, ayrıştırma bir kez yapıldıktan sonra her yeni sağ taraf vektörü için çözümün yalnız $O(n^2)$ işlemle (iki üçgen sistem) yapılabilmesidir.
- Diğer düzeltmeler
  - Ders sonrası not: hoca ortogonal matrisi "tersiyle kendisinin eşit olduğu matris" diye andı; doğrusu transpozu tersine eşit olan matristir ($A^T = A^{-1}$).
  - Ders sonrası not: slaytta "Cholesky" adı verilen yöntem genel LU ayrıştırmasıdır (köşegeni 1 olan $U$ ile yapılan biçimi Crout yöntemi olarak da bilinir). Asıl Cholesky ayrıştırması simetrik pozitif tanımlı matrisler için $A = LL^T$ biçimindedir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
