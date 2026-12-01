# Ders 13 Genişletilmiş Notu: Dinamik Programlama: Fibonacci, Bozuk Para Dizisi, Sırt Çantası, Robot ile Para Toplama ve Düzenleme Uzaklığına Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dinamik Programlama Nedir
- 2. Fibonacci Sayıları
- 3. Bozuk Para Dizisi Problemi
- 4. 0/1 Sırt Çantası Problemi
- 5. Robot ile Para Toplama Problemi
- 6. Düzenleme Uzaklığına Giriş
- Örnek Sorular
- Dersin Toparlaması

## 1. Dinamik Programlama Nedir

Bu haftanın konusu dinamik programlamadır (dynamic programming). Hoca, adındaki "programming" sözcüğünün literatürde aslında "planlama" anlamında kullanıldığını belirtti. Yaklaşım Bellman tarafından ortaya atılmıştır.

> **Ders sonrası not:** Altyazıda ad "Robert Bellman", yıl 1950 olarak geçiyor. Yaklaşımı ortaya atan büyük olasılıkla Richard Bellman'dır ve yöntem 1950'lerde geliştirilmiştir.

Temel prensip, alt problemlerin çözümlerini ana problemin çözümü için kullanarak sonuca ulaşmaktır. Teknik daha çok optimizasyon problemlerinde, zaman zaman da kombinatorik problemlerde karşımıza çıkar. Zaman karmaşıklığını azaltmak için kullanılan yöntemlerden biridir.

Hoca dinamik programlamayı bellek kullanımı açısından "biraz daha bonkör" bir yaklaşım olarak niteledi. Belleğin gücünden, yani alt problemlerin çözümlerini saklama yeteneğinden yararlanılır. Yineleme bağıntısı kurulabilen problemlerde problem özyinelemeli (recursive) olarak çözülmez; önce alt problemlerin sonuçları elde edilir, sonra bu sonuçlar üzerinden ana problemin sonucuna ulaşılır.

Bu yaklaşımın dayandığı kavram **en iyilik ilkesidir (principle of optimality)**: bir problemin optimal sonucuna ulaşmak için o problemin alt problemlerinin optimal sonuçlarını elde etmek ve kullanmak gerekir. Bu yüzden bu tür çözümlerde her zaman önce alt problemlerin optimal sonuçları bulunur, oradan ana problemin optimal sonucuna gidilir.

## 2. Fibonacci Sayıları

Dinamik programlamanın ilk örneği Fibonacci sayılarıdır. Her sayı kendinden önceki iki sayının toplamıdır (ekrandan, 00:10:00):

$$0, 1, 1, 2, 3, 5, 8, 13, 21, 34, \dots$$

Yineleme bağıntısı:

$$F(n) = F(n-1) + F(n-2), \quad n > 1, \qquad F(0)=0,\ F(1)=1.$$

Ekrandaki özyinelemeli kod (ekrandan, 00:10:00):

```c
int fibonacci(int n) {
    if (n == 0)
        return 0;
    if (n == 1)
        return 1;
    return fibonacci(n-1) + fibonacci(n-2);
}
```

Ekrandaki çağrı ağacında `fib(5)`, `fib(3)` ve `fib(4)`'ü çağırır. `fib(3)`, `fib(1)` ve `fib(2)`'yi; `fib(4)` de `fib(2)` ve `fib(3)`'ü çağırır. Kritik nokta şudur: yineleme bağıntısına dayanan özyinelemeli çözüm bazı işlemleri gereksiz yere tekrar tekrar yapar (ağaçta `fib(2)` ve `fib(3)` birden çok kez hesaplanır). Bu yüzden her özyinelemeli yaklaşım verimli değildir.

Dinamik programlamada aynı bağıntı özyineleme kullanılmadan, önceki sonuçlar saklanarak hesaplanır. Ekrandaki dizide indisler 0'dan 8'e kadardır (ekrandan, 00:10:00):

| indis | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 |
|---|---|---|---|---|---|---|---|---|---|
| değer | 0 | 1 | 1 | 2 | 3 | 5 | 8 | 13 | 21 |

İlk alt problem 0 ve 1 değerleridir. İkinci sayı için önceki iki değer toplanır ($0+1=1$). Üçüncü sayı için yine hesaplanmış iki değer kullanılır ($1+1=2$). Dördüncü sayı için üçüncü ve ikinci sayılar toplanır. Sonunda sekizinci Fibonacci sayısı, yedinci ve altıncı sayıların toplamı olarak $13+8=21$ bulunur. Önemli olan, kendinden önceki alt problemlerin sonucunu bir yerde saklamak ve ana problemin çözümünü bu sonuçlarla elde etmektir. Ekranda bu kısmın yanına "Space Complexity" başlığı da not edildi.

## 3. Bozuk Para Dizisi Problemi

### 3.1 Problem tanımı

Elimizde bir sıra halinde dizilmiş bozuk paralar $c_1, c_2, \dots, c_n$ vardır. Bu paralar arasından toplam değeri en yüksek olacak şekilde para seçilmesi istenir. Hoca, optimizasyon problemlerinde genelde bir kısıt (constraint) olduğunu, kısıt olmadan bir optimizasyon probleminden söz etmenin pek mümkün olmadığını vurguladı. Buradaki kısıt şudur: seçilen paranın yanındaki para seçilemez, yani yan yana iki para alınamaz; aralarında mutlaka boşluk bırakılır. Hem en yüksek toplam hem de hangi paraların seçildiği bulunmalıdır.

Ekrandaki örnek dizi (ekrandan, 00:15:00):

$$5,\ 1,\ 2,\ 10,\ 6,\ 2$$

Ekranın kenarında komşu olmayan bazı aday seçimler denenmiştir: $5, 2, 6$; $1, 10, 2$; $5, 10, 2$.

> **Ders sonrası not:** Altyazıda dizi "5, 1, 10, 6, 2" diye geçiyor; ekrandaki dizi $5, 1, 2, 10, 6, 2$'dir ve hesaplar bu diziyle yapılmıştır.

### 3.2 Tabloyu adım adım doldurma

Başlangıçta elde hiç para yoktur, değer 0'dır. Birinci para 5'tir; onu alınca değer 5 olur. Birinci yerine ikinci parayı (1) almak 1 verirdi; 5 daha büyük olduğu için 5 tutulur. Üçüncü para 2'dir; 5 ile 2 komşu olmadığından ikisi alınabilir ve değer 7 olur.

Dördüncü para 10'dur. 10 alınırsa 2 alınamaz; o zaman 10, 2'den önceki en iyi değerle (5) toplanır ve 15 elde edilir. 10 alınmazsa eldeki değer 7'dir. 15 daha büyük olduğu için 10 ve 5 alınır. Beşinci para 6'dır; 6 alınırsa 10 alınamaz, bu durumda 6 ile 7 toplanır, 13 olur. Ama 10'u almak 15 vermişti, bu yüzden 6 bırakılır ve 15 bir sonraki adıma taşınır. Son para 2'dir; 6 alınmadığı için 2 alınabilir. Sonuç: komşu olmayan paralarla ulaşılabilecek en yüksek toplam 17'dir.

### 3.3 Yineleme bağıntısı

Ekranda önce $F(n) = \max((c_n + c_{n-2}), c_{n-1})$ biçiminde bir ifade yazıldı, sonra kutu içinde doğru bağıntı verildi (ekrandan, 00:15:00):

$$F(n) = \max\{\,c_n + F(n-2),\ F(n-1)\,\}, \quad n > 1, \qquad F(0)=0,\ F(1)=c_1.$$

İlk değer her zaman 0'dır, çünkü başta elde para yoktur. $F(1)$ için başka seçenek olmadığından değer mutlaka $c_1$'dir. Sonraki her adımda iki seçenek vardır: ya o para alınır ve iki önceki değerle (o paranın komşusuna kadar olan en iyi değer) toplanır, ya da para alınmaz ve bir önceki değer (o ana kadar olan en iyi değer) kullanılır.

Ekrandaki hesap (ekrandan, 00:15:00):

- $F(0)=0$, $F(1)=c_1=5$
- $F(2)=\max\{1+0,\ 5\}=5$
- $F(3)=\max\{2+5,\ 5\}=7$
- $F(4)=\max\{10+5,\ 7\}=15$
- $F(5)=\max\{6+7,\ 15\}=15$
- $F(6)=\max\{2+15,\ 15\}=17$

| index | 0 | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|---|
| C | – | 5 | 1 | 2 | 10 | 6 | 2 |
| F | 0 | 5 | 5 | 7 | 15 | 15 | 17 |

### 3.4 Karmaşıklık

Zaman karmaşıklığı $\Theta(n)$, yer karmaşıklığı da $\Theta(n)$'dir (ekrandan, 00:20:00). Aynı problem kaba kuvvetle (brute force) çözülseydi yaklaşık $2^n$'lik bir karmaşıklık ortaya çıkardı; $n$ büyüdükçe bunu yönetmek çok zorlaşır.

> **Hocanın vurgusu:** Dinamik programlamada mutlaka bir yer (space) karmaşıklığı artışı söz konusudur.

### 3.5 Hangi paraların seçildiğini bulma

Tablo yalnız değeri (17) verir; hangi paraların alındığı ayrıca bulunmalıdır. Yöntem şudur: sondan başlanır. Bir değer kendinden önceki değerle aynı değilse o para mutlaka alınmıştır. Alınan paranın komşusu alınamayacağı için iki adım geriye gidilir.

- $F(6)=17$, $F(5)=15$ ile aynı değil → $c_6$ alındı. İki adım geri: $F(4)$.
- $F(4)=15$, $F(3)=7$ ile aynı değil → $c_4$ alındı. İki adım geri: $F(2)$.
- $F(2)=5$, $F(1)=5$ ile aynı → $c_2$ alınmadı; $c_1$ alındı.

Ekranda da $c_1$, $c_4$ ve $c_6$ daire içine alınmıştır (ekrandan, 00:15:00). Üç para (5, 10, 2) alınarak 17 elde edilir.

## 4. 0/1 Sırt Çantası Problemi

### 4.1 Problem tanımı

Sırt çantası problemi (knapsack problem), bir eve giren hırsızın, çuvalının taşıyabileceği ağırlık sınırı içinde parasal değeri en yüksek eşyaları seçme problemidir. Kaba kuvvetle çözüldüğünde karmaşıklık üstel büyür.

<!-- BELİRSİZ: Altyazıda kaba kuvvet karmaşıklığı "2N-1" diye geçiyor; büyük olasılıkla boş olmayan alt kümelerin sayısı olan 2^n - 1 kastediliyor. -->

En büyüklenmek istenen değerlerin toplamıdır; kısıt çuvalın kapasitesidir (ekrandan, 00:25:00):

$$\text{maximize } \sum v_i \quad \text{subject to } W$$

Hoca önce beş eşyalı bir örneğe göz gezdirdi. Bu örnekte değerler kolay ayrıştırılabildiği için tek bir eşyayı alarak kilo sınırında kalıp 90 lira değerinde bir eşyayla evden ayrılmanın mümkün olduğu hemen görülüyordu. Ama eşya sayısı büyüdükçe karmaşıklık artar ve kaba kuvvet uygulanabilir olmaktan çıkar.

<!-- BELİRSİZ: Beş eşyalı ilk örneğin ağırlık ve değerleri okunabilen bir karede yok. -->

### 4.2 Neden iki boyutlu tablo

Bozuk para dizisinde tek boyutlu bir dizi yetiyordu; orada yalnız paranın kendisi önemliydi. Burada iki parametre vardır: eşyanın kendisi ve ağırlığı. Değerin alınıp alınmayacağı bu ikisinin arasındaki ilişkiye göre belirlenir. Bu yüzden iki boyutlu bir tablo kurulur: satırlarda eşyalar, sütunlarda ağırlık sınırları vardır. Hiç eşya olmayan 0. satır ve ağırlık sınırı 0 olan 0. sütun sıfırlarla doldurulur.

Ekrandaki örnek (ekrandan, 00:25:00), $W = 5$:

| eşya | ağırlık | değer |
|---|---|---|
| 1 | 2 | 12 |
| 2 | 1 | 10 |
| 3 | 3 | 20 |
| 4 | 2 | 15 |

Her eşya için iki durum vardır (ekrandan, 00:25:00):

- Durum 1: eşya $i$ alınır.
- Durum 2: eşya $i$ alınmaz.

Eşyanın alınmamasının sebebi kısıtı sağlamamasıdır: ya eşyanın kendisi çuvalın kapasitesinden ağırdır ya da daha önce alınan eşyalara eklendiğinde kapasite aşılır.

### 4.3 Tabloyu adım adım doldurma

**Eşya 1 (2 kg, 12).** 1 kg sınırında eşya 1 sığmaz, 0 yazılır. 2 kg sınırında eşya 1 alınabilir, 12 yazılır. 3, 4 ve 5 kg sınırlarında başka eşya olmadığı için yine 12 yazılır.

**Eşya 2 (1 kg, 10).** Artık hem eşya 1 hem eşya 2 kullanılabilir. 1 kg sınırında eşya 1 alınamıyordu ama eşya 2 sığar, değer 10 olur. 2 kg sınırında yukarıdaki 12 daha büyüktür; iki eşya birlikte 3 kg ettiği için sığmaz, 12 kullanılır. 3 kg sınırında ikisi birlikte sığar: $12 + 10 = 22$. 4 ve 5 kg sınırlarında yalnız iki eşya olduğu için değer en fazla 22'dir.

**Eşya 3 (3 kg, 20).** 1 kg'da 10, 2 kg'da 12 kalır. 3 kg sınırında ya eşya 3 alınır (20) ya da yukarıdaki 22 (eşya 1 ve 2) kullanılır; 22 daha büyük olduğu için 22 yazılır. 4 kg sınırında eşya 3 alınıp kalan 1 kg'daki en iyi değer (10) eklenir: $20 + 10 = 30$; yukarıdaki 22'den büyük olduğu için 30 yazılır. 5 kg sınırında eşya 3 ile kalan 2 kg'daki 12 toplanır: $20 + 12 = 32 > 22$, 32 yazılır.

**Eşya 4 (2 kg, 15).** 1 kg'da 10 kalır. 2 kg sınırında eşyanın kendisi (15) yukarıdaki 12'den büyüktür, 15 yazılır. 3 kg sınırında eşya 4 ile kalan 1 kg'daki 10 toplanır: $15 + 10 = 25 > 22$, 25 yazılır. 4 kg sınırında $15 + 12 = 27$ yukarıdaki 30'dan küçüktür, 30 aşağı taşınır. 5 kg sınırında eşya 4 ile kalan 3 kg'daki 22 toplanır: $15 + 22 = 37 > 32$, 37 yazılır.

Sonuç tablosu (ekrandan, 00:25:00 ve 00:35:00):

| eşya \ $w$ | 0 | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 | 0 | 0 |
| 1 | 0 | 0 | 12 | 12 | 12 | 12 |
| 2 | 0 | 10 | 12 | 22 | 22 | 22 |
| 3 | 0 | 10 | 12 | 22 | 30 | 32 |
| 4 | 0 | 10 | 15 | 25 | 30 | 37 |

Bütün ağırlıklar ve bütün eşyalar hesaba katıldıktan sonra, kısıtlara uyan en yüksek değer tablonun sağ alt köşesindedir: 37.

> **Ders sonrası not:** Hoca bu noktada sonucu sözlü olarak "30" diye andı; tablonun sağ alt köşesindeki değer 37'dir.

Ekranın yanında ilk hücreler için ara hesaplar da yazıldı (ekrandan, 00:25:00): $P(1,1)=0$; $P(1,2)=\max\{12+0,\ 0\}=12$; $P(2,3)=\max\{P(1,2)+10,\ P(1,3)\}=\max\{12+10,\ 12\}=22$.

### 4.4 Yineleme bağıntısı

Eşya alınmıyorsa önceden gelen değer, yani bir önceki satırın aynı ağırlıktaki değeri kullanılır (ekrandan, 00:25:00):

$$\text{Durum 2:}\quad P(i,w) = P(i-1, w)$$

Eşya alınıyorsa eşyanın değeri eklenir. Ayrıca eşya kilo hakkının bir kısmını kullandığı için, bir önceki satırda ağırlık sınırından eşyanın ağırlığı çıkarılmış hücreye bakılır:

$$\text{Durum 1:}\quad P(i,w) = P(i-1, w - w_i) + v_i$$

Örnek: 37 hesaplanırken eşya 4 alındı, ağırlığı 2'ydi. $5 - 2 = 3$; bir önceki satırın 3 kg sütunundaki değer 22'dir. $22 + 15 = 37$.

Birleşik bağıntı (ekrandan, 00:35:00):

$$
P[i,w] =
\begin{cases}
P[i-1, w] & \text{eğer } w_i > w \\
\max\{\,P[i-1, w-w_i] + v_i,\ P[i-1, w]\,\} & \text{diğer durumlarda}
\end{cases}
$$

Başlangıç (initialization): $P[0,w] = 0$, $P[i,0] = 0$.

Alınmak istenen eşya o anki ağırlık sınırından büyükse eşya alınamaz ve bir önceki satırın aynı ağırlıktaki değeri kullanılır. Eşya sınırı aşmıyorsa iki seçenek vardır: eşyanın ağırlığını çıkarıp bir önceki satırdaki değere eşyanın değerini eklemek ya da eşyayı almayıp bir önceki satırdaki aynı ağırlığın değerini almak. İkisi de hesaplanır ve büyüğü seçilir. Örneğin 22'ye 15 eklenip 37 elde edildi, 32'den büyük olduğu için 37 seçildi.

### 4.5 Hangi eşyaların alındığını bulma

Ekranda yön kuralı şöyle yazıldı (ekrandan, 00:35:00):

- Yukarı ok, alınmadı (not taken): $P[i,j] = P[i-1,j]$.
- Sol üst çapraz ok, alındı (taken): $P(i-1, w-w_i)$'ye gidilir.

Tablonun sağ alt köşesinden başlanır. Değer üstündeki değerle aynı değilse eşya alınmıştır; aynıysa alınmamıştır.

- $P[4,5]=37$, üstündeki $32$ ile aynı değil → eşya 4 alındı. Ağırlığı 2; $5-2=3$ → $P[3,3]=22$.
- $P[3,3]=22$, üstündeki $22$ ile aynı → eşya 3 alınmadı. Bir satır yukarı: $P[2,3]=22$.
- $P[2,3]=22$, üstündeki $12$ ile aynı değil → eşya 2 alındı. Ağırlığı 1; $3-1=2$ → $P[1,2]=12$.
- $P[1,2]=12$, üstündeki $0$ ile aynı değil → eşya 1 alındı. 0. satıra ve değeri 0 olan hücreye gelince iş biter.

Ekranda eşya 1, 2 ve 4 işaretli, eşya 3 çarpılıdır; alınanlar 4, 2, 1 diye yazılmıştır (ekrandan, 00:35:00). Toplam ağırlık $2+1+2=5$, toplam değer $12+10+15=37$. Böylece adım adım geriye giderek hangi eşyaların alındığı da ekrana yazdırılabilir.

## 5. Robot ile Para Toplama Problemi

### 5.1 Problem tanımı

Hoca bu örneği yüz yüze derste paylaşmadığını, zaman uygun olduğu için kısaca üzerinden geçtiğini söyledi. Bir alan ızgara hücrelerine ayrılmıştır. Bir robot bu hücreler üzerinde hareket ederek paraları toplamayı hedefler. Giriş sol üst köşedendir (Entrance); robot sağa ve aşağı giderek sağ alt köşedeki çıkışa ulaşır. Hangi rotadan ilerlerse en çok parayı toplayacağı, çözülecek optimizasyon problemidir (ekrandan, 00:40:00).

Ekrandaki $5 \times 6$ ızgarada (satır, sütun) paraların konumları şunlardır (ekrandan, 00:40:00): (1,5), (2,2), (2,4), (3,4), (3,6), (4,3), (4,6), (5,1), (5,5).

<!-- BELİRSİZ: (4,6) hücresindeki para, kırmızı yol çizgisinin altında kaldığı için karede tam seçilmiyor; konumu F tablosundaki F[4,6]=5 değerinden çıkarıldı. -->

### 5.2 Algoritma

Ekrandaki sözde kod (ekrandan, 00:40:00):

```text
F[1,1] <- C[1,1]
for j <- 2 to m do
    F[1,j] <- F[1,j-1] + C[1,j]
for i <- 2 to n do
    F[i,1] <- F[i-1,1] + C[i,1]
    for j <- 2 to m do
        F[i,j] <- max(F[i-1,j], F[i,j-1]) + C[i,j]
return F[n,m]
```

İlk satır yalnız soldan, ilk sütun yalnız yukarıdan beslenir. Diğer her hücrede yukarıdan ve soldan gelen değerlerin büyüğü alınır, hücrede para varsa 1 eklenir.

### 5.3 Tabloyu doldurma

Birinci satırda para yalnız 5. sütundadır; ilk dört hücre 0, 5. hücre 1 olur ve 1 değeri 6. hücreye taşınır. İkinci satırın ilk hücresi 0'dır; hemen yanında para olduğu için ikinci hücre 1 olur. Sonraki hücrede para yoktur ve soldan 1 gelir. Dördüncü sütunda bir para daha vardır, değer 2 olur. Beşinci sütunda yukarıdan 1, soldan 2 gelir, büyüğü olan 2 alınır; 6. sütunda da aynı biçimde 2 yazılır. Üçüncü satırda (3,4) hücresine yukarıdan 2, soldan 1 gelir; hücrede para olduğu için büyük olana 1 eklenir ve 3 olur. Satır böyle devam eder ve son hücreye ulaşıldığında değer 5 bulunur.

Derste doldurulan $F$ tablosu (ekrandan, 00:40:00):

| $i$ \ $j$ | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| 1 | 0 | 0 | 0 | 0 | 1 | 1 |
| 2 | 0 | 1 | 1 | 2 | 2 | 2 |
| 3 | 0 | 1 | 1 | 3 | 3 | 4 |
| 4 | 0 | 1 | 2 | 3 | 3 | 5 |
| 5 | 1 | 1 | 2 | 3 | 4 | 5 |

Robot en iyi ihtimalle 5 para toplayarak çıkar. Ekranda çizilen yol (ekrandan, 00:40:00): girişten (2,2)'ye inip oradaki parayı alır, sağa (2,4)'e gider, aşağı (3,4)'e iner, sağa (3,6)'ya gider, sonra (4,6) üzerinden aşağı inerek çıkışa ulaşır. Bu problem de önceki problemler gibi, gelinen noktaya kadar olan en iyi rotanın değeri hesaplanarak dinamik programlamayla çözülür.

### 5.4 Soru-cevap: paraların değeri farklı olsaydı

**Soru:** Paraların değeri 1 değil de farklı farklı olsaydı aynı algoritma uygulanabilir miydi?

**Cevap:** Hoca soruyu güzel bulup ızgarada örnek değerler yazdı: bir para 3 birim, biri 1 birim, biri 2 birim olsun. Önce sınıfa fikir sordu. Bir öğrenci önce bir yerde hata olacakmış gibi hissettiğini, ama yukarıdan ve soldan gelenin büyüğü alındığı için mantığın aynı kaldığını düşündüğünü söyledi. Hoca örnek üzerinde gösterdi: 3 birimlik değer taşındığında bir sonraki paralı hücrede $3 + 2 = 5$ olur, bu da diğer yoldan gelen 1 ile karşılaştırılır ve 5 yazılır. Yani o noktaya kadar olan en iyi değer her durumda taşınır, değer hesabında sorun olmaz. Hoca bunun bir fikir yürütme olduğunu belirtti: değerler farklı olduğunda hangi yoldan geçildiğini, yani hangi paraların alındığını bulmak için sırt çantası problemindeki "ağırlığı çıkararak geri gitme" mantığına benzer bir düzenleme gerekebilir. Genel olarak mantık çok değişmeden, ufak rötuşlarla uygulanabilir.

## 6. Düzenleme Uzaklığına Giriş

Son kısım, bir sonraki derse giriş olarak düzenleme uzaklığı (edit distance) problemidir. Levenshtein algoritmasıyla çözülür ve iki kelimenin birbirine uzaklığını bulmayı hedefler. Ekrandaki tanım (ekrandan, 00:45:00): "The Levenshtein distance is a string metric for measuring difference between two sequences."

Yazım hatası yapıldığında otomatik düzeltme (autocorrect) bu tür algoritmalarla çalışır. Ekrandaki üç temel durum (ekrandan, 00:45:00):

1. "sunny" / "sumny": bir harf yanlış yazılmıştır → değiştirme (substitution, replacement). Uzaklık 1.
2. "sunny" / "suny": bir harf unutulmuştur → silme (deletion). Uzaklık 1.
3. "sunny" / "sunnyy": fazladan bir harf eklenmiştir → ekleme (insertion). Uzaklık 1.

Amaç, kullanıcının hatalı yazdığı kelimeye sözlükte en yakın doğru kelimeleri bulup önermektir. Bunun için sözlükteki kelimelerle yazılan kelime arasındaki uzaklık hesaplanır. Kelimeler karmaşıklaştıkça harflerin eşleşmesi, eşleşmemesi ve eklenen harfler hesaba katılmalıdır. Ekrandaki örnek (ekrandan, 00:45:00):

$$dist(\text{MATHS}, \text{ARTS}) = 3$$

Ekranda iki farklı hizalama gösterildi:

```text
MATHS        MATHS
_ARTS        ART_S
```

Her iki hizalamada da üç işlem gerekir; uzaklık 3'tür. Dinamik programlamayla çözümde iki kelimeden biri sütunlara, diğeri satırlara yerleştirilir. Harfler aynıysa bir işlem, farklıysa bir ceza puanı uygulanır. Hoca bu konunun ayrıntısını, diğer grupla aynı seviyede kalmak için bir sonraki derse bıraktı.

> **Ek bilgi (derste anlatılmadı):** Levenshtein uzaklığının standart bağıntısı $D[i,j] = \min\{D[i-1,j]+1,\ D[i,j-1]+1,\ D[i-1,j-1] + [a_i \ne b_j]\}$ biçimindedir; başlangıçta $D[i,0]=i$, $D[0,j]=j$ alınır. Bu bağıntıyla MATHS ile ARTS arasındaki uzaklık 3 çıkar.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): $5, 1, 2, 10, 6, 2$ bozuk para dizisinde, yan yana iki para seçmeden elde edilebilecek en yüksek toplamı ve seçilen paraları bulun.

> **Çözüm (derste verildi):** $F(n) = \max\{c_n + F(n-2), F(n-1)\}$, $F(0)=0$, $F(1)=5$. $F = 0, 5, 5, 7, 15, 15, 17$. En yüksek toplam 17. Geri izleme ile $c_6$, $c_4$, $c_1$ alınır: $2 + 10 + 5 = 17$.

**Soru 2** (ekrandan, 00:25:00): Kapasitesi $W=5$ olan çuval ve eşyalar (ağırlık, değer): (2, 12), (1, 10), (3, 20), (2, 15) için 0/1 sırt çantası problemini dinamik programlamayla çözün ve alınan eşyaları bulun.

> **Çözüm (derste verildi):** Tablonun son satırı $0, 10, 15, 25, 30, 37$'dir; en yüksek değer $P[4,5]=37$. Geri izleme: eşya 4 alındı ($37 \ne 32$), eşya 3 alınmadı ($22 = 22$), eşya 2 alındı ($22 \ne 12$), eşya 1 alındı ($12 \ne 0$). Alınanlar 1, 2, 4; ağırlık 5, değer 37.

**Soru 3** (ekrandan, 00:40:00): Paraları (1,5), (2,2), (2,4), (3,4), (3,6), (4,3), (4,6), (5,1), (5,5) hücrelerinde olan $5 \times 6$ ızgarada, sol üstten girip yalnız sağa ve aşağı giden robot en çok kaç para toplar?

> **Çözüm (derste verildi):** $F[i,j] = \max(F[i-1,j], F[i,j-1]) + C[i,j]$ ile tablo doldurulur; $F[5,6] = 5$. Bir en iyi yol (2,2), (2,4), (3,4), (3,6), (4,6) paralarını toplar.

**Soru 4** (derste sözlü, 00:39:35): Robot ile para toplama probleminde paraların değerleri 1 yerine farklı olsaydı aynı algoritma kullanılabilir miydi?

> **Cevap (derste verildi):** Değer hesabı için evet; yukarıdan ve soldan gelen en iyi değerin büyüğüne hücredeki paranın değeri eklenir. Hangi paraların toplandığını bulmak için sırt çantasındaki geri izleme mantığına benzer ufak bir düzenleme gerekebilir.

**Soru 5** (ekrandan, 00:45:00): MATHS ile ARTS kelimeleri arasındaki düzenleme uzaklığı nedir?

> **Çözüm (derste verildi):** 3. Örneğin "ART_S" hizalamasında M→A ve A→R değiştirme, T eşleşir, H silinir (ya da eşdeğer üç işlem), S eşleşir. Sonuç Python ile Levenshtein bağıntısı kullanılarak da 3 bulundu.

## Dersin Toparlaması

Bu derste dinamik programlamanın temel fikri, yani alt problemlerin optimal sonuçlarını saklayıp ana problemin optimal sonucunu bunlardan kurmak ele alındı. Fibonacci örneği, özyinelemeli çözümün aynı işleri tekrar ettiğini ve sonuçları saklamanın bunu önlediğini gösterdi. Bozuk para dizisi problemi tek boyutlu bir tabloyla $\Theta(n)$ zamanda çözüldü; kaba kuvvetteki yaklaşık $2^n$'lik maliyetin karşılığında bellek harcandı. Sırt çantası problemi eşya ve ağırlık olmak üzere iki parametre içerdiği için iki boyutlu tabloyla çözüldü; seçilen eşyalar tablonun sağ alt köşesinden geriye izlenerek bulundu. Robot ile para toplama problemi de aynı mantıkla, her hücreye gelinen en iyi yolun değeri hesaplanarak çözüldü.

Ders, bir sonraki haftanın konusu olan düzenleme uzaklığına (Levenshtein algoritması) giriş yapılarak bitti. Sonraki derste düzenleme uzaklığının ve biyoinformatikte kullanılan en uzun ortak alt dizi (longest common subsequence) probleminin, yine dinamik programlamayla benzer mantıkla nasıl çözüldüğü anlatılacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
