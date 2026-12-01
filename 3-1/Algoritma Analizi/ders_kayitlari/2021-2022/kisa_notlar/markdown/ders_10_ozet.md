# Ders 10 Çalışma Özeti

## Genel Konular

- Azalt ve yönet (decrease and conquer)
  - Problemin örnek (instance) boyutu her adımda belirli bir ölçüde küçültülür, küçük problemin çözümünden asıl problemin çözümüne gidilir.
  - Üç türü vardır: sabit miktarda azaltma (decrease by a constant, çoğunlukla birer birer), sabit oranda azaltma (decrease by a constant factor) ve değişken miktarda azaltma (variable size decrease).
  - Üs alma örneği: $a^n = a^{n-1}\cdot a$ birer birer azaltmadır; $f(n) = f(n-1)\cdot a$ ($n>0$), $f(0)=1$ (ekrandan, 00:15:00).
  - Aynı problem sabit oranda azaltmayla da çözülür: $n$ çiftse $a^n=(a^{n/2})^2$, tekse $a^n=(a^{(n-1)/2})^2\cdot a$, $n=0$ ise $1$ (ekrandan, 00:15:00).
  - Değişken miktarda azaltma örneği: Öklid algoritması, $\gcd(m,n)=\gcd(n, m \bmod n)$. Azalma miktarı her adımda mod değerine göre değişir.
  - İkili arama (binary search), sabit oranda azaltmanın tipik örneğidir: her adımda dizinin yarısı tamamen elenir.
  - Ders sonunda ek örnekler: insertion sort ve topolojik sıralama (ekrandan, 01:25:00).
- Top-down ve bottom-up yaklaşım
  - Bottom-up yaklaşım iteratif çözüme karşılık gelir: $a\cdot a$, sonra $a^3$, $a^4$ diye aşağıdan yukarıya çıkılır.
  - Top-down yaklaşım rekürsif çözüme karşılık gelir: $a^n$, $a^{n-1}\cdot a$ biçiminde alt problemlere inilir.
- İkili aramanın analizi
  - En kötü durum bağıntısı: $C_w(n) = C_w(\lfloor n/2 \rfloor) + 1$ ($n>1$), $C_w(1)=1$ (ekrandan, 00:20:00).
  - $n=2^k$ alınınca $C_w(2^k)=k+1=\log_2 n+1$; genel çözüm $C_w(n)=\lfloor \log_2 n\rfloor+1=\lceil \log_2(n+1)\rceil$.
  - Master teoremiyle: $a=1$, $b=2$, $d=0$, $1=2^0$ olduğu için $\Theta(n^0\log n)=\Theta(\log n)$.
- Böl ve yönet (divide and conquer)
  - Problem genellikle eşit boyutlu birkaç alt probleme bölünür, alt problemler (çoğunlukla rekürsif) çözülür, gerekirse çözümler birleştirilir (ekrandan, 00:20:00).
  - Azalt ve yönetten farkı: bölünen parçaların hepsi ya da en azından birkaçı çözülür; azalt ve yönette ise bir taraf tamamen elenir.
  - Paralel donanımda (çok çekirdek, çok işlemci) parçalar ayrı çekirdeklere verilebildiği için çok verimlidir; örnek olarak görüntünün parçalara ayrılıp filtrelenmesi verildi.
- Master teoremi
  - Genel böl ve yönet bağıntısı: $T(n) = aT(n/b) + f(n)$ (ekrandan, 00:25:00).
  - $a$: çözülen alt problem sayısı, $b$: problemin kaça bölündüğü, $f(n)$: bölme ve çözümleri birleştirme için harcanan zaman.
  - $f(n)\in\Theta(n^d)$, $d\ge 0$ ise: $a<b^d$ için $\Theta(n^d)$; $a=b^d$ için $\Theta(n^d\log n)$; $a>b^d$ için $\Theta(n^{\log_b a})$.
  - Koşullar: $a\ge 1$, $b>1$ (ekrandan, 00:30:00).
  - $n$ sayının bölerek toplanması: $A(n)=2A(n/2)+1$, $a=2$, $b=2$, $d=0$, sonuç $\Theta(n^{\log_2 2})=\Theta(n)$.
- Merge sort ve quicksort karşılaştırması
  - Merge sort her durumda $\Theta(n\log n)$; dezavantajı ek alan ($O(n)$) kullanması; kararlıdır (stable) (ekrandan, 00:40:00).
  - Quicksort: en iyi ve ortalama durum $\Theta(n\log n)$, en kötü durum $\Theta(n^2)$; kararlı değildir (unstable).
- Merge sort
  - Dizi ortadan ikiye bölünür (bölmede iş yapılmaz), asıl iş birleştirmede (merge) yapılır.
  - Bağıntı: $C(n)=2C(n/2)+C_{merge}(n)$, $C(1)=0$; en kötü durumda $C_{merge}(n)=n-1$.
  - $a=2$, $b=2$, $d=1$, $2=2^1$ olduğundan $\Theta(n\log n)$ (ekrandan, 00:45:00).
- Quicksort
  - Asıl iş bölmede (partition) yapılır: pivot, sıralı dizide olması gereken yere yerleşir; solunda ondan küçük ya da eşit, sağında büyük ya da eşit elemanlar kalır.
  - Hoare bölmesi: pivot $A[l]$; $i$ soldan pivottan büyük ya da eşit, $j$ sağdan pivottan küçük ya da eşit eleman arar, bulununca yer değiştirilir; $i\ge j$ olunca durulur, son takas geri alınır, pivot $A[j]$ ile yer değiştirir ve $j$ döner (ekrandan, 00:55:00).
  - En iyi durum: $C_{best}(n)=2C_{best}(n/2)+n$, $C_{best}(1)=0$, sonuç $n\log n$.
  - En kötü durum: sıralı dizi, en soldaki eleman pivot; karşılaştırma sayısı $(n+1)+n+\dots+3=\frac{(n+1)(n+2)}{2}-3\in\Theta(n^2)$.
  - Ortalama durum: $C_{avg}(n)\approx 2n\ln n\approx 1.38\,n\log_2 n$; en iyi duruma göre yaklaşık %38 fazla karşılaştırma (ekrandan, 01:15:00).
  - Pivot seçimi: en sol, en sağ, orta eleman; daha iyi yollar median of three ve randomized quicksort.
- Böl ve yönet ile çözülen diğer problemler
  - İkili ağaç dolaşma, büyük tam sayıların çarpımı, Strassen matris çarpımı ($n^3$ yerine yaklaşık $n^{2.8}$), en yakın nokta çifti (kaba kuvvette $n^2$), dışbükey örtü (convex hull) (ekrandan, 01:25:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Karmaşıklık aynıysa iteratif çözüm tercih edilir
  - $n$ sayıyı böl ve yönetle toplamak da $\Theta(n)$, döngüyle toplamak da $\Theta(n)$.
  - Böl ve yönet her bölmede fonksiyon çağrısı yapar; bu fonksiyon çağrısı yükü (function call overhead) yüzünden büyüme derecesinde kazanç yoksa böl ve yönet tercih edilmez.
  - Kazanç varsa (selection sort $n^2$ yerine merge sort $n\log n$) böl ve yönet anlamlıdır.
- Kararlılık (stability)
  - Aynı değerli elemanlar sıralamadan sonra ilk dizideki göreli sıralarını koruyorsa algoritma kararlıdır.
  - Merge sort kararlıdır; quicksort bunu garanti etmez.
- Quicksort'ta en kötü durum sıralı dizidir
  - Pivot en soldan seçilirse sıralı dizide her bölme yalnız bir elemanı ayırır ve karmaşıklık $n^2$'ye çıkar.
- Master teoremi için $a$, $b$, $d$ doğru okunmalı
  - $b$: kaça bölündüğü, $a$: kaç parçanın çözüldüğü, $d$: $f(n)$'in derecesi. Sabit bir $f(n)$ için $d=0$'dır.

## Kısa Tekrar Notları

- Azalt ve yönet: bir alt problem çözülür, diğer kısım elenir. Böl ve yönet: parçaların hepsi (ya da birkaçı) çözülür.
- Azaltma türleri: sabit miktar (üs alma $a^{n-1}\cdot a$, insertion sort, topolojik sıralama), sabit oran (ikili arama, $a^{n/2}$), değişken (Öklid).
- Bottom-up = iteratif, top-down = rekürsif.
- $T(n)=aT(n/b)+f(n)$, $f(n)\in\Theta(n^d)$: $a<b^d\Rightarrow n^d$; $a=b^d\Rightarrow n^d\log n$; $a>b^d\Rightarrow n^{\log_b a}$; $a\ge1$, $b>1$.
- İkili arama: $C_w(n)=\lfloor\log_2 n\rfloor+1=\lceil\log_2(n+1)\rceil\in\Theta(\log n)$.
- Merge sort: $C_{worst}(n)=2C_{worst}(n/2)+n-1\in\Theta(n\log n)$, kararlı, ek alan $O(n)$.
- Quicksort: en iyi $n\log n$, ortalama $\approx1.38\,n\log_2 n$, en kötü $\Theta(n^2)$, kararsız.
- Pivot seçimi: median of three ya da rastgele pivot, sıralı girdideki kötü durumu önlemeye yardım eder.

## Detaylı Açıklamalar

- Azalt ve yönet yaklaşımında $n$ örnekli bir problem her adımda bir miktar küçültülür. $a^n$ hesabında birer birer azaltma $a^n=a^{n-1}\cdot a$ ile $n$ çarpma yapar. Sabit oranda azaltmada $a^n=(a^{n/2})^2$ kullanılır; $n$ tek ise eksik kalan bir $a$ ayrıca çarpılır: $a^n=(a^{(n-1)/2})^2\cdot a$. Başlangıç koşulu $n=0$ için $1$'dir. Öklid algoritmasında $\gcd(m,n)=\gcd(n, m\bmod n)$ adımında azalma miktarı mod değerine bağlıdır, bu yüzden değişken miktarda azaltma sayılır.
- İkili arama sıralı bir dizide orta elemana bakar. Aranan değer daha büyükse sağa, küçükse sola gidilir; diğer yarı tamamen elenir. Her adımda tek bir karşılaştırma yapıldığı için bağıntı $C_w(n)=C_w(\lfloor n/2\rfloor)+1$, $C_w(1)=1$ olur. $n=2^k$ yerine konunca $C_w(2^k)=k+1=\log_2 n+1$ bulunur (ekrandan, 00:20:00). Master teoreminde $a=1$, $b=2$, $d=0$ ve $1=2^0$ olduğundan sonuç yine $\Theta(\log n)$'dir.
- Master teoreminin ilk örneğinde $n$ sayı iki gruba ayrılıp toplanır: $a_0+\dots+a_{\lfloor n/2\rfloor-1}$ ve $a_{\lfloor n/2\rfloor}+\dots+a_{n-1}$ (ekrandan, 00:35:00). İki yarı da çözüldüğü için $a=2$, ikiye bölündüğü için $b=2$, sonda iki yarının toplamı tek bir toplama olduğu için $f(n)=1$ ve $d=0$'dır. $2>2^0$ olduğundan $\Theta(n^{\log_2 2})=\Theta(n)$ bulunur. Bu, döngüyle toplamanın karmaşıklığıyla aynıdır; bu durumda fonksiyon çağrısı yükü yüzünden iteratif çözüm tercih edilir.
- Merge sort sözde kodu: $n>1$ ise $A[0..\lfloor n/2\rfloor-1]$ dizisi $B$'ye, $A[\lfloor n/2\rfloor..n-1]$ dizisi $C$'ye kopyalanır, ikisi rekürsif sıralanır ve `Merge(B, C, A)` çağrılır (ekrandan, 00:40:00). Merge, iki sıralı diziden her adımda küçük olanı $A$'ya yazar; dizilerden biri bitince öbürünün kalanı $A$'nın sonuna kopyalanır. En kötü durumda elemanlar dönüşümlü geldiği için (1 3 5 7 ile 2 4 6 8 gibi) $n-1$ karşılaştırma yapılır (ekrandan, 00:45:00). $C_{worst}(n)=2C_{worst}(n/2)+n-1$, $a=2$, $b=2$, $d=1$, $2=2^1$, sonuç $\Theta(n\log n)$.
- Quicksort'ta pivot olarak ilk eleman alındığında 5 3 1 9 8 2 4 7 dizisi için $i$ soldan 9'da, $j$ sağdan 4'te durur ve yer değiştirirler; sonra 8 ile 2 yer değiştirir. $i$ ile $j$ birbirini geçince pivot $j$'nin gösterdiği 2 ile yer değiştirir ve dizi 2 3 1 4 5 8 9 7 olur (ekrandan, 00:50:00). 5 artık kesin yerindedir; sol taraf (2 3 1 4) ve sağ taraf (8 9 7) ayrı ayrı sıralanır.
- Quicksort'un en iyi durumunda bölme dizinin ortasından olur, her seviyede toplam $n$ karşılaştırma yapılır: $C_{best}(n)=2C_{best}(n/2)+n$, sonuç $n\log n$. En kötü durumda sıralı dizide pivot en soldan seçilir; sağdan gelen tarama en başa kadar iner, ilk turda $n+1$, sonra $n$, … karşılaştırma yapılır ve toplam $\frac{(n+1)(n+2)}{2}-3\in\Theta(n^2)$ olur (ekrandan, 01:15:00). Ortalama durumda bölme noktası her konumda $1/n$ olasılıkla oluşur: $C_{avg}(n)=\frac1n\sum_{s=0}^{n-1}[(n+1)+C_{avg}(s)+C_{avg}(n-1-s)]$, $C_{avg}(0)=C_{avg}(1)=0$; çözüm $\approx 2n\ln n\approx1.38\,n\log_2 n$.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
