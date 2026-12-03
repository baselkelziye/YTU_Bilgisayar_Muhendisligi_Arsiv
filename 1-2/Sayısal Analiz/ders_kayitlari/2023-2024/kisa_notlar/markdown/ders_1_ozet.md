# Ders 1 Çalışma Özeti

## Genel Konular

- Elementer (temel) satır işlemleri
  - Denklem sistemlerinin matrisle çözümünde kullanılır. Her denklem bir satır olur; bilinmeyenlerin katsayıları sol bloğa, sağ taraf değerleri genişletilmiş kısma yazılır.
  - Üç işlem vardır: bir satırı sıfırdan farklı bir sayıyla çarpmak/bölmek, iki satırın yerini değiştirmek, bir satırın bir katını başka bir satıra eklemek.
  - Örnek sistem (ekrandan, 00:10:00): $x+3y-z=10$, $3x-y+2z=5$, $x+5y-2z=-3$. Satır 1 ile satır 2 toplanınca $[4\;\;2\;\;1\;|\;15]$ elde edilir; birinci satırın 3 katı üçüncü satıra eklenince $[4\;\;14\;\;-5\;|\;27]$ olur.
  - Bu işlemler sistemin çözümünü değiştirmez.
- Elementer satır işlemleriyle matris tersi
  - $[A\,|\,I]$ yan yana yazılır; $A$ birim matrise çevrilirken aynı işlemler $I$ üzerinde de yapılır ve $I$ tarafı $A^{-1}$ olur.
  - Tersin olması için matris kare olmalı ve $\det A \neq 0$ olmalıdır (örneğin tamamen sıfır bir satır varsa ters yoktur).
  - $2\times2$ örnek (ekrandan, 00:15:00): $A=\begin{bmatrix}1&2\\3&4\end{bmatrix}$. Önce sol alttaki 3 sıfırlanır ($R_2 \leftarrow R_2-3R_1$), sonra köşegen 1 yapılır ($R_2 \leftarrow -\tfrac12 R_2$), en son sağ üstteki 2 sıfırlanır ($R_1 \leftarrow R_1-2R_2$). Sonuç: $A^{-1}=\begin{bmatrix}-2&1\\1.5&-0.5\end{bmatrix}$.
- Kare olmayan matrisin yaklaşık tersi (pseudo-inverse)
  - Satır sayısı sütun sayısından fazlaysa $A^TA$, sütun sayısı fazlaysa $AA^T$ ile kare bir matris elde edilir, sonra bu kare matrisin tersiyle devam edilir.
- Gauss-Jordan yöntemiyle matris tersi
  - Her sütunda önce köşegen eleman 1 yapılır (satır köşegen elemana bölünür), sonra o sütunun diğer bütün elemanları sıfırlanır.
  - Örnek (ekrandan, 00:20:00): $A=\begin{bmatrix}5&2&-4\\1&4&2\\2&3&6\end{bmatrix}$. İlk adımda 1. satır 5'e bölünür: $[1\;\;0.4\;\;-0.8\,|\,0.2\;\;0\;\;0]$. İkinci adımda 2. satırdan $a_{21}\cdot$(1. satır) çıkarılır: $[0\;\;3.6\;\;2.8\,|\,-0.2\;\;1\;\;0]$.
  - Karmaşıklık yaklaşık $n^2$ satır işlemi; işlem $n$ kez tekrarlanırsa $n^3$'e çıkar ve büyük matrislerde yavaşlar.
- Lineer denklem takımları ve çözüm yöntemlerinin sınıflandırılması
  - $n$ bilinmeyenli $m$ denklem: $a_{i1}x_1+\dots+a_{in}x_n=c_i$; matris biçimi $AX=C$ (ekrandan, 00:25:00).
  - Dolaysız (direkt) yöntemler tam çözüm verir: Cramer, Gauss eliminasyonu, Gauss-Jordan, Cholesky (LU).
  - Dolaylı (iteratif) yöntemler yaklaşık çözüm verir: Jacobi, Gauss-Seidel.
- Cramer yöntemi
  - $x_i$ için $A$'nın $i$. sütunu sağ taraf vektörü $C$ ile değiştirilir; bu matrisin determinantı $\det A$'ya bölünür.
  - $3\times3$ sistemde 4 determinant hesaplanır; işlem yükü fazladır. Derste örneğin $\det A=-5$, kökler $1, 3, -2$ olarak verildi.
- Gauss yok etme (eliminasyon) yöntemi
  - Bilinmeyen sayısı kadar denklem olmalıdır. Genişletilmiş matris üst üçgen hale getirilir, sonra en son denklemden başlayarak geriye doğru yerine koyma yapılır.
  - Geri yerine koyma formülü (ekrandan, 00:35:00): $x_i=\dfrac{1}{a_{ii}}\left[c_i-\sum_{j=i+1}^{n}a_{ij}x_j\right]$, $i=n-k+1$, $k=1,\dots,n$.
  - Basit örnek (ekrandan, 00:30:00): $\begin{bmatrix}2&-3&2\\0&1&-2\\0&0&1\end{bmatrix}\begin{bmatrix}x\\y\\z\end{bmatrix}=\begin{bmatrix}5\\8\\2\end{bmatrix}$ için $z=2$, $y=8+2z=12$, $x=(5+3y-2z)/2=18.5$.
  - Pivot eleman: her adımda 1 yapılan köşegen elemanı. Pivot 1 yapılmadan altındaki elemanlar sıfırlanamaz.
- Gauss-Jordan yöntemi (denklem çözümü)
  - Eliminasyona benzer; pivotun hem altı hem üstü sıfırlanır. Sol taraf birim matris olunca sağ taraf doğrudan çözümdür, geri yerine koymaya gerek kalmaz.
- Cholesky (LU ayrıştırma) yöntemi
  - $A=LU$; $L$ alt üçgen, $U$ köşegeni 1 olan üst üçgen matristir (ekrandan, 00:45:00).
  - $LUX=C$ sistemi iki adıma ayrılır: $UX=Y$ ve $LY=C$. Önce ileri yerine koymayla $Y$, sonra geri yerine koymayla $X$ bulunur.
  - Çarpım eşitliğinden: $L_{11}=a_{11}$, $L_{21}=a_{21}$, $L_{31}=a_{31}$, $U_{12}=a_{12}/L_{11}$, $U_{13}=a_{13}/L_{11}$; diğerleri bulunanlar kullanılarak sırayla hesaplanır.
- Jacobi iterasyon yöntemi
  - Her sütunda mutlak değerce en büyük katsayı köşegene getirilir (gerekirse satırlar yer değiştirir). Bu sağlanmazsa iterasyon ıraksayabilir.
  - Her denklemden kendi köşegen bilinmeyeni çekilir: $x_1=(c_1-a_{12}x_2-\dots-a_{1n}x_n)/a_{11}$.
  - Her iterasyon yalnız bir önceki iterasyonun değerlerini kullanır.
  - Durma ölçütü: bütün bilinmeyenlerde ardışık iki değer arasındaki mutlak fark verilen hatadan küçük olmalıdır; yalnız birinin küçülmesi yetmez.
- Gauss-Seidel yöntemi
  - Jacobi ile aynıdır; tek fark, bir iterasyon içinde yeni bulunan değerin hemen kullanılmasıdır. Genelde daha hızlı yakınsar.
- Doğrusal olmayan denklem takımları (genişletilmiş Newton-Raphson)
  - $f(x,y)=0$, $g(x,y)=0$ için iki değişkenli Taylor serisi açılır, birinci türevden sonrası atılır.
  - Sonuç doğrusal bir sistemdir: $\begin{bmatrix}f_x&f_y\\g_x&g_y\end{bmatrix}\begin{bmatrix}\Delta x\\\Delta y\end{bmatrix}=\begin{bmatrix}-f\\-g\end{bmatrix}$; $x_{yeni}=x+\Delta x$, $y_{yeni}=y+\Delta y$.
  - Üç değişkende $3\times3$ kısmi türev matrisi kullanılır (ekrandan, 01:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Köşegen baskınlık (diagonal dominance)
  - Jacobi ve Gauss-Seidel'de her sütunun mutlak değerce en büyük elemanı köşegende olmalıdır. Büyük katsayı paydaya geldiği için kesirler küçülür ve ıraksama önlenir.
  - Ek bir yeterli koşul olarak köşegen elemanın mutlak değeri, satırdaki diğer katsayıların mutlak değerleri toplamından büyük ya da ona eşit olabilir.
  - Bazı sistemlerde köşegen baskınlık sağlanamaz; o zaman bu yöntemler uygulanamaz.
- Durma ölçütü bütün kökler için kontrol edilir.
  - Tek bir kök için yaklaşık değer bulmadan farklı olarak burada bütün bilinmeyenlerin değişimi $\varepsilon$'un altına inmelidir.
- Karmaşıklık
  - Satır işlemleri ve yerine koyma ayrı ayrı yaklaşık $n^2$ işlem getirir; büyük sistemlerde dolaysız yöntemler yavaşlar. İteratif yöntemler birkaç iterasyonla çözüme yaklaşır.
- Formül ezberlemek yerine mantık
  - LU ayrıştırmada formülü ezberlemek gerekmez; $L$ ile $U$ çarpılıp $A$ ile eşitlenerek katsayılar sırayla bulunur.
- Doğrusal olmayandan doğrusala
  - Doğrusal olmayan denklem takımı, her adımda $\Delta x,\Delta y$ için doğrusal bir denklem takımına dönüşür; yani bu dersin önceki yöntemleriyle çözülür.

## Kısa Tekrar Notları

- Satır işlemleri: çarp/böl, yer değiştir, bir satırın katını diğerine ekle.
- $[A|I] \to [I|A^{-1}]$; ters için kare ve $\det A\neq0$.
- Kare olmayan matris: $A^TA$ ya da $AA^T$ ile kare hale getir (pseudo-inverse).
- Dolaysız: Cramer, Gauss eliminasyonu, Gauss-Jordan, Cholesky/LU. Dolaylı: Jacobi, Gauss-Seidel.
- Cramer: $x_i=\det A_i/\det A$.
- Gauss eliminasyonu: üst üçgen + geri yerine koyma. Gauss-Jordan: birim matris, yerine koyma yok.
- LU: $LY=C$, sonra $UX=Y$.
- Jacobi: eski değerler; Gauss-Seidel: güncel değerler.
- Jacobi örneği: $3x+y-2z=9$, $-x+4y-3z=-8$, $x-y+4z=1$; (1,1,1)'den başlayarak 13. iterasyonda $(3,-2,-1)$.
- Doğrusal olmayan takım: Jacobian $\cdot\,\Delta = -F$, sonra güncelle.

## Detaylı Açıklamalar

- Gauss-Jordan ile matris tersi örneği (ekrandan, 00:20:00; ara adımlar python ile kontrol edildi)
  - $A=\begin{bmatrix}5&2&-4\\1&4&2\\2&3&6\end{bmatrix}$, $[A\,|\,I]$ ile başlanır.
  - 1. sütun: 1. satır 5'e bölünür. Sonra 2. satırdan $1\cdot R_1$, 3. satırdan $2\cdot R_1$ çıkarılır. 2. satır $[0\;\;3.6\;\;2.8\,|\,-0.2\;\;1\;\;0]$, 3. satır $[0\;\;2.2\;\;7.6\,|\,-0.4\;\;0\;\;1]$ olur.
  - 2. sütun: 2. satır 3.6'ya bölünür; bu satırın uygun katları 1. ve 3. satırdan çıkarılarak 2. sütunun üstü ve altı sıfırlanır.
  - 3. sütun: 3. satır kendi köşegenine bölünür, 1. ve 2. satırlardaki 3. sütun elemanları sıfırlanır.
  - Sonuç (python ile hesaplandı): $A^{-1}\approx\begin{bmatrix}0.1698&-0.2264&0.1887\\-0.0189&0.3585&-0.1321\\-0.0472&-0.1038&0.1698\end{bmatrix}$.
- Gauss eliminasyonu örneği (ekrandan, 00:35:00)
  - Üst üçgen ve köşegeni 1 yapılmış sistem: $\begin{bmatrix}1&0.667&-0.5\\0&1&-0.489\\0&0&1\end{bmatrix}\begin{bmatrix}x\\y\\z\end{bmatrix}=\begin{bmatrix}1.75\\-0.017\\0.281\end{bmatrix}$.
  - $z=0.281$; $y-0.489z=-0.017 \Rightarrow y\approx0.120$; $x=1.75-0.667y+0.5z\approx1.810$ (y ve x python ile hesaplandı).
  <!-- BELİRSİZ: Bu örneğin orijinal katsayı matrisi karelerde görünmüyor; altyazıda ikinci pivot için 4.2 değeri geçiyor. -->
- Jacobi iterasyon örneği (ekrandan, 01:15:00 ve 01:25:00)
  - Verilen sistem: $-x+4y-3z=-8$, $3x+y-2z=9$, $x-y+4z=1$; hata $\varepsilon=0.001$.
  - İlk iki denklem yer değiştirince her sütunun en büyük elemanı köşegene gelir: $3x+y-2z=9$, $-x+4y-3z=-8$, $x-y+4z=1$.
  - İterasyon denklemleri: $x=\dfrac{9-y+2z}{3}$, $y=\dfrac{-8+x+3z}{4}$, $z=\dfrac{1-x+y}{4}$.
  - Soru başlangıç değerlerini 0 verse de tablo $(1,1,1)$ ile başlatılmıştır. İlk iterasyon: $x=3.333$, $y=-1.000$, $z=0.250$.
  - Tablo 13. iterasyonda $x=3.000$, $y=-2.000$, $z=-1.000$ değerine ulaşır (python ile doğrulandı).
- Gauss-Seidel örneği
  - Aynı sistem ve aynı başlangıç $(1,1,1)$. $x=3.333$ Jacobi ile aynıdır; $y$ hesaplanırken yeni $x$ kullanıldığı için $y=-0.417$ çıkar.
  - Yaklaşık 7-8 iterasyonda çözüme yaklaşılır; Jacobi'den hızlıdır (python ile doğrulandı).
- Doğrusal olmayan takım örneği
  - İki değişkenli örnekte kısmi türevler $f_x=2x$, $f_y=1$, $g_x=1$, $g_y=2y$; başlangıç $(x_0,y_0)=(0.7,\,1.7)$, Jacobian $\begin{bmatrix}1.4&1\\1&3.4\end{bmatrix}$.
  - Doğrusal sistem çözülüp $\Delta x,\Delta y$ bulunur, değerler güncellenir; iterasyonlar sürdükçe çözüm $(1,2)$'ye oturur.
  <!-- BELİRSİZ: Örneğin denklemleri ve ara sayısal değerleri karede görünmüyor. Altyazıda f için "x kare artı y eksi üç" geçiyor; g okunamıyor. Hocanın okuduğu Δx≈0.31, x≈1.01, y≈2.08 değerleri doğrulanamadı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
