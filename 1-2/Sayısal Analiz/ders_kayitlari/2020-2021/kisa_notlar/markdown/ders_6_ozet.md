# Ders 6 Çalışma Özeti: Matris Tersi, Pseudo-Inverse ve Doğrusal Denklem Sistemleri: Cramer, Gauss ve Gauss-Jordan Eliminasyonu

## Genel Konular

- Fonksiyonların programda modellenmesi (proje için tekrar)
  - Fonksiyon terim terim kullanıcıdan alınır; metin (string) olarak okunmaz. Menüde tür sorulur: 1 trigonometrik, 2 polinom, 3 logaritmik, 4 üstel (ekrandan, 00:05:00).
  - Örnek: $3\sin(5x) + x^3 - 5x^2 - 7 = 0$. Trigonometrik terim için katsayı (3) ve açının katsayısı (5) saklanır; polinom için derece ve katsayılar dizinin indisine göre tutulur: $[-7,\ 0,\ -5,\ 1]$ (ekrandan, 00:10:00).
  - Logaritma, üstel, sinüs gibi gerçek değerler C'nin matematik kütüphanesiyle hesaplanır; elle çözümde hesap makinesinin yaptığı işi bu fonksiyonlar yapar.
  - Newton-Raphson için türevi kullanıcıdan almak gerekmez: polinomun türevi diziden yeni bir diziye hesaplanır ($[-7,0,-5,1] \to [0,-10,3]$), $\sin$ terimi $\cos$ terimine çevrilir.
- Matrislerle ilgili kısa tekrar
  - Ortogonal matris: tersi transpozuna eşit olan matris, $A^{-1} = A^T$.
  - Transpoz: $[A]^T$, satırlar sütun olur (ekrandan, 00:20:00). Projede ilk kodlanacak işlem budur; sonra kofaktör ve ek (adjoint) matris üzerinden ters alma.
  - Matrislerde toplama ve çıkarma yapılabilir.
- Elementer satır işlemleri
  - Bir satırı sıfırdan farklı bir sayıyla çarpmak, iki satırın yerini değiştirmek, bir satırın katını başka bir satıra eklemek ($S_3 \leftarrow S_3 + 3S_1$).
  - Bu işlemler bilinmeyen sayısı arttığında denklem sistemini sistematik biçimde çözmeyi sağlar.
- Elementer satır işlemleriyle matrisin tersi
  - $[A \mid I] \to [I \mid A^{-1}]$: sol taraf birim matrise dönüşürken sağ taraf matrisin tersi olur (ekrandan, 00:25:00).
  - Yalnız kare matrisin tersi alınır; her kare matrisin tersi yoktur. İşlem sırasında bir satır tamamen sıfır olursa determinant sıfırdır, ters alınamaz.
  - Kare olmayan matris için önce ön işlem gerekir (pseudo-inverse).
- Kare olmayan matrisin tersi (pseudo-inverse)
  - Satır sayısı > sütun sayısı: $C = A^T A$ (kare), sonra $A^{-L} = C^{-1} A^T$ (soldan ters), $A^{-L} A = I$ (ekrandan, 00:35:00).
  - Sütun sayısı > satır sayısı: $C = A A^T$, ters $A^T C^{-1}$ biçiminde sağdan alınır. Amaç $C$'yi olabildiğince küçük boyutta tutmaktır.
  - Denklem sisteminde bilinmeyenlerin yaklaşık değerlerini verir.
- Gauss-Jordan eliminasyonuyla matris tersi
  - Örnek $A = \begin{bmatrix} 5 & 2 & -4 \\ 1 & 4 & 2 \\ 2 & 3 & 6 \end{bmatrix}$; adımlar: 1. satırı $A_{11}$'e böl, alttaki elemanları sıfırla, 2. satırı $A_{22}$'ye böl, 2. sütunu sıfırla, 3. satırı $A_{33}$'e böl, 3. sütunu sıfırla (ekrandan, 00:40:00 - 00:50:00).
  - Slayttaki adım açıklamaları kısa ve kafa karıştırıcıdır: "$A_{12}$ ile çarp" ifadesi o andaki matrisin elemanını (0,4) anlatır.
- Doğrusal denklem takımları
  - $m$ denklem, $n$ bilinmeyen; $AX = C$ biçiminde yazılır. $A$ katsayı matrisi, $X$ bilinmeyenler sütunu, $C$ sağ taraf sütunu (ekrandan, 00:55:00).
  - $C = 0$ ise homojen, $C \ne 0$ ise homojen olmayan denklem takımı.
  - Homojen olmayan sistemler için dolaysız (doğrudan) ve dolaylı (iteratif) yöntemler vardır. Bu derste dolaysız yöntemler işlendi.
- Cramer yöntemi
  - $x_i = \dfrac{|A_i|}{|A|}$; $A_i$, $A$'nın $i$. sütununa $C$ yazılarak elde edilir (ekrandan, 01:25:00).
  - Örnek: $x_1 - 2x_2 + x_3 = -1$, $2x_1 + x_2 - 3x_3 = 8$, $3x_1 - 2x_2 + 2x_3 = 2$. $|A| = 15$, $|A_1| = 30$, $x_1 = 2$, $x_2 = 1$, $x_3 = -1$.
  - Determinant hesabı büyük matrislerde çok maliyetlidir; elle çözüm için 2x2 ve 3x3 (Sarrus) dışında uygun değildir.
- Gauss eliminasyonu
  - Elementer satır işlemleriyle köşegenin altı sıfırlanır, köşegen 1 yapılır, sonra geriye doğru yerine koyma ile bilinmeyenler bulunur.
  - Örnek: $x + 2y + z = 5$, $2x + 5y + 3z = 14$, $-x - 3y + z = -6$ → $z = 1$, $y = 3$, $x = -2$ (ekrandan, 01:35:00).
- Gauss-Jordan eliminasyonu
  - Hem alt hem üst üçgen sıfırlanır, katsayı matrisi birim matris olur; sağ sütun doğrudan çözümü verir. Geriye yerine koyma maliyeti kalkar, buna karşılık daha çok satır işlemi yapılır.
  - Örnek: $x + y - z = 2$, $-2x + y + z = -5$, $x - 2y + 3z = -3$ → $x = 1$, $y = -1$, $z = -2$ (ekrandan, 01:50:00).
- Hazır kütüphaneyle çözüm
  - Python'da `numpy.linalg.solve(A, y)` sistemi tek satırda çözer; arkada LU ayrıştırması kullanır (ekrandan, 01:55:00). LU ve Gauss-Seidel gibi yöntemler sonraki derslerin konusudur.
- C ile ilgili uygulama notları
  - C'de fonksiyondan dizi döndürülmez; sonuç dizisi parametre olarak verilir, diziler fonksiyona adresle geçtiği için değişiklikler çağırana yansır.
  - Transpoz için iki matris ve iki iç içe döngü yeterlidir: `M2[j][i] = M1[i][j]`.

## Hocanın Özellikle Vurguladığı Kısımlar

- Matrisin tersinin ön koşulları
  - Matris kare olmalı ve determinantı sıfırdan farklı olmalıdır. Hoca bunların iş görüşmesi, yüksek lisans ya da doktora mülakatında sorulabilecek kilit bilgiler olduğunu söyledi.
  - Kare olmayan matrisin "doğrudan tersi yoktur, pseudo-inverse'i vardır" cevabı beklenir.
- Bir satır ya da bir sütun tamamen sıfırsa determinant sıfırdır
  - Satır sıfırsa elde gerçekte bir denklem eksiktir; sütun sıfırsa bir bilinmeyen hiçbir denklemde geçmez. İki durumda da tek çözüm yoktur.
- Modellemede basitten karmaşığa gitmek
  - Önce tek değişkenli basit terimler ($\sin(5x)$ gibi), sonra iç içe fonksiyonlar. Veri yapısı tasarımı öğrenciye bırakıldı.
- Kütüphane kullanımı sınırı
  - Hesap makinesinin yapacağı işler ($\log$, $e^x$, $\sin$) için kütüphane kullanılabilir; türev için hazır kütüphane kullanılmaz, polinom türevi diziyle hesaplanır.
- C'nin önemi
  - Veri yapıları, algoritma analizi, işletim sistemleri gibi derslerde C araç olarak kullanılacağı için standart C'de ustalaşmak gerekir.
- Gauss-Jordan'ın elle uygulanması sezgiseldir
  - Elle çözümde hangi satırın kullanılacağı tek bir kurala bağlı değildir; kodda ise sütun sütun, sistematik bir sıra izlenir.

## Kısa Tekrar Notları

- Elementer satır işlemleri: satırı sayıyla çarp, iki satırı değiştir, bir satırın katını başka satıra ekle.
- Ters: $[A \mid I] \to [I \mid A^{-1}]$. Kare ve $\det A \ne 0$ şart.
- $2 \times 2$ kısayolu: köşegen elemanların yerini değiştir, diğer ikisinin işaretini değiştir, determinanta böl.
- Pseudo-inverse: satır > sütun → $(A^TA)^{-1}A^T$; sütun > satır → $A^T(AA^T)^{-1}$.
- $AX = C$; $C = 0$ homojen, $C \neq 0$ homojen olmayan.
- Cramer: $x_i = |A_i| / |A|$, $A_i$'de $i$. sütun yerine $C$.
- Gauss: alt üçgeni sıfırla, köşegeni 1 yap, geriye yerine koy.
- Gauss-Jordan: birim matrise kadar devam et, sağ sütun çözüm.
- `numpy.linalg.solve` LU ayrıştırmasıyla çözer.
- C'de dizi parametre ile döndürülür.

## Detaylı Açıklamalar

Dersin başında proje için fonksiyon modellemesi yeniden özetlendi. Kullanıcı fonksiyonu bir metin olarak yazmaz; program önce eklenecek terimin türünü sorar. Trigonometrik terim seçilirse alt türü (sinüs, kosinüs, tanjant, kotanjant), sonra katsayı ve açının katsayısı alınır. $3\sin(5x)$ için 3 ve 5 bir dizide saklanır. Ardından "terim eklemek ister misiniz?" sorusuyla menü yeniden gelir; polinom seçilirse derece (3) ve sıfırıncı dereceden başlayarak katsayılar alınır. $x^3 - 5x^2 - 7$ için dizi $[-7,\ 0,\ -5,\ 1]$ olur; dizinin indisi terimin derecesini tutar. Polinom türevi aynı mantıkla yeni bir diziye yazılır: $k$. indisteki katsayı $k$ ile çarpılıp $k-1$. indise geçer, sonuç $[0,\ -10,\ 3]$, yani $3x^2 - 10x$ olur. Sinüs teriminin türevi kosinüs terimine çevrilir; $\sin(2x)$'in türevi $2\cos(2x)$'tir. $\sin(x^2)$ gibi iç içe ifadeler ($2x\cos(x^2)$) mümkündür ama projede tek değişkenli basit terimler yeterlidir.

Doğrusal denklem takımlarına geçmeden önce elementer satır işlemleri tekrarlandı. Slayttaki satır değiştirme örneğinde yalnız katsayılar yer değiştirmiş, sağ taraf (10 ve 5) değiştirilmemişti; bir öğrencinin uyarısıyla genişletilmiş matriste sağ tarafın da satırla birlikte yer değiştirmesi gerektiği düzeltildi (ekrandan, 00:30:00). $2 \times 2$ bir matrisin tersi elementer satır işlemleriyle adım adım bulundu: ikinci satırdaki 3'ü sıfırlamak için birinci satırın 3 katı çıkarıldı, ikinci satır $-1/2$ ile çarpıldı, sonra ikinci satırın 2 katı birinci satırdan çıkarıldı. Sağ tarafta $\begin{bmatrix} -2 & 1 \\ 3/2 & -1/2 \end{bmatrix}$ elde edildi. <!-- BELİRSİZ: Bu örneğin matrisi ekranda görülmedi; anlatımdan $\begin{bmatrix} 1 & 2 \\ 3 & 4 \end{bmatrix}$ olduğu çıkarıldı ve sonuç python ile doğrulandı. -->

Kare olmayan matrisler için pseudo-inverse anlatıldı. $3 \times 2$ bir $A$ için $A^T A$ $2 \times 2$ boyutunda kare bir $C$ matrisi verir; bu kare matrisin tersi alınabilir ve $C^{-1}A^T$ soldan ters olur, $A^{-L}A = I$. Sütun sayısı fazlaysa $AA^T$ hesaplanır ve çarpım sırası değişir: $A^T C^{-1}$. Matris çarpımı değişmeli olmadığı için sıranın önemli olduğu vurgulandı. Denklem sistemlerinde pseudo-inverse bilinmeyenlerin yaklaşık değerini verir.

Gauss-Jordan ile ters alma örneğinde $[A \mid I]$ üzerinde dokuz adım uygulandı. Birinci satır 5'e bölünerek $[1,\ 0{,}4,\ -0{,}8 \mid 0{,}2,\ 0,\ 0]$ elde edildi. İkinci satırdan birinci satır, üçüncü satırdan iki katı çıkarılarak birinci sütun sıfırlandı: $[0,\ 3{,}6,\ 2{,}8]$ ve $[0,\ 2{,}2,\ 7{,}6]$. İkinci satır 3,6'ya bölündü ($0{,}78$), birinci satırdan ikinci satırın 0,4 katı çıkarılınca $-0{,}8 - 0{,}4 \cdot 0{,}78 \approx -1{,}11$ bulundu. Üçüncü satırdan ikinci satırın 2,2 katı çıkarılınca köşegende 5,88 kaldı; bu satır 5,88'e bölündü ve son sütun yukarı doğru sıfırlandı (ekrandan, 00:45:00 ve 00:50:00). Hoca bu sürecin elle yapılırken sezgisel olduğunu, kodda ise sütun sütun sistematik ilerlendiğini söyledi.

İkinci yarıda $AX = C$ gösterimi, homojen ve homojen olmayan sistemler ve dolaysız yöntemler işlendi. Cramer yönteminde her bilinmeyen için katsayı matrisinin ilgili sütunu $C$ ile değiştirilir ve determinantların oranı alınır. Örnekte $|A| = 15$ ve $|A_1| = 30$ hesaplanarak $x_1 = 2$ bulundu; $x_2 = 1$ ve $x_3 = -1$ de aynı yolla ya da bulunan değerler denklemlere konarak elde edilir. Gauss eliminasyonunda köşegen altı sıfırlanıp köşegen 1 yapıldıktan sonra son denklemden başlayarak geriye doğru yerine konur. Gauss-Jordan'da işlem birim matrise kadar sürdürülür ve sağ sütun doğrudan $x$, $y$, $z$ değerlerini verir. Son olarak hazır kütüphanelerin (`numpy.linalg.solve`) bu işi LU ayrıştırmasıyla yaptığı gösterildi; LU ve iteratif yöntemler (Gauss-Seidel) ileriki derslere bırakıldı.

- **Ders sonrası not:** Hoca Cramer yönteminde $A_i$'yi kurarken "$i$. satıra $C$ değerleri yazılır" dedi; tahtadaki matrislerde de görüldüğü gibi doğrusu $i$. **sütunun** yerine $C$ yazılmasıdır.
- **Ders sonrası not:** Hoca bir yerde ek (adjoint) matrisin "transpozuna bölünerek" ters alındığını söyledi; doğrusu ek matrisin determinanta bölünmesidir, $A^{-1} = \operatorname{adj}(A) / \det A$. Hoca daha sonra bunu doğru biçimde de söyledi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
