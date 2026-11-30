# Ders 10 Genişletilmiş Notu: Algoritma Analizi: Toplam Notasyonuyla Döngü Sayısı Hesabı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Yöntem: döngüyü toplam olarak yazmak
- 2. Tek döngüde temel toplamlar ve çarpım
- 3. İç içe iki döngü: dışarı çekme kuralı
- 4. İç döngü sınırı dış değişkene bağlı olduğunda
- 5. while döngüsü ve logaritmik sayaç
- 6. Geometrik seri formülünün çıkarılması
- 7. Koşullu sayma: j mod i
- 8. Sınırı önceden hesaplanan döngüler
- 9. Üç ve daha fazla iç içe döngü
- Örnek Sorular
- Dersin Toparlaması

Ders Zoom üzerinden, beyaz tahta paylaşılarak yürütüldü. Bütün algoritmalar akış diyagramı olarak çizildi. Akış diyagramlarında `for` döngüsü, üst satırında "değişken ← başlangıç" ve adım, alt satırında bitiş değeri yazan bir kutuyla gösterildi (örneğin "i ← 1 | 1 | N": i 1'den başlar, birer artar, N'e kadar gider). Karar kutuları T (true) ve F (false) dallarına ayrıldı, bağlantılar numaralı dairelerle gösterildi. Derste kod yazılmadı; bütün örnekler akış diyagramı üzerinden çözüldü. Her örnekte öğrencilere birkaç dakika düşünme süresi verildi, cevaplar sohbetten toplandı, sonra çözüm tahtada birlikte yapıldı.

## 1. Yöntem: döngüyü toplam olarak yazmak

Dersin konusu algoritma analizidir: bir algoritmayı çalıştırmadan, belirli bir noktadan kaç kez geçildiğini ya da sonunda yazdırılan değerin ne olacağını N'e bağlı olarak bulmak. Her örnekte aynı kalıp kullanıldı: kullanıcıdan N okunur, bir T değişkeni başlangıç değerine (çoğunlukla 0) atanır, bir ya da birkaç döngü çalışır ve sonunda T yazdırılır. Sorulan hep aynıdır: T'nin değeri N'e bağlı olarak nedir?

Bunun için toplam ($\sum$) notasyonu kullanılır. $\sum_{i=1}^{N} 1$ ifadesi "i = 1'den N'e kadar birleri topla" demektir. Hoca bunu bir `for` döngüsüne benzetti: nereden başlayıp nerede bittiği bellidir ve her adımda toplama yapılır. Aslında bu bir seri gösterimidir; öğrenciler bunu matematik derslerindeki serilerden tanıyordu.

Temel fikir şudur: her `for` döngüsü bir toplam sembolü olur, döngünün başlangıç değeri toplamın alt sınırı, bitiş değeri üst sınırıdır; en içteki `T = T + x` satırındaki x de toplamın içine yazılır. İç içe döngüler iç içe toplamlara dönüşür.

## 2. Tek döngüde temel toplamlar ve çarpım

### 2.1 `T = T + 1`

İlk algoritma: N okunur, `T = 0`, i = 1'den N'e birer birer giden bir döngü, içinde `T = T + 1`, sonunda T yazdırılır. Her geçişte T bir artar ve döngü N kez döner; T sıfırdan başladığı için sonuç N'dir. Toplam notasyonuyla (ekrandan, 00:15:00):

$$T = \sum_{i=1}^{N} 1 = 1 \cdot N = N$$

### 2.2 `T = T + i`

İçerideki satır `T = T + i` olursa her adımda i eklenir (ekrandan, 00:20:00):

$$T = \sum_{i=1}^{N} i = 1 + 2 + 3 + \dots + N = \frac{N(N+1)}{2}$$

Bu, bir önceki haftada da konuşulan 1'den N'e kadar sayıların toplamıdır.

### 2.3 `T = T + 2`

Hoca, içeriye 2 yazılırsa ne olacağını sordu; sohbetten doğru cevap geldi. Toplamın içi 2 olur ve sonuç 2N'dir (ekrandan, 00:20:00):

$$T = \sum_{i=1}^{N} 2 = 2 \cdot N = 2N$$

### 2.4 `T = T + T` ve çarpım sembolü

Sonra içerisi `T = T + T` yapıldı. T sıfırdan başladığı için sohbetten gelen cevaplar 0'dı ve doğruydu: sıfırlar istendiği kadar toplansa da sonuç sıfırdır.

Soruyu anlamlı hâle getirmek için T = 1'den başlatıldı ve öğrencilere üç dakika düşünme süresi verildi. T'yi T kadar artırmak, T'yi iki katına çıkarmak demektir. Her adımda çarpma yapıldığı için toplam yerine çarpım ($\prod$, pi) sembolü kullanılır (ekrandan, 00:25:00):

$$T = \prod_{i=1}^{N} 2 = 2^N$$

**Soru:** Sonuç $T \cdot 2^N$ diye yazılabilir mi? **Cevap:** Burada T'nin değeri sorulduğu için sonucu T'ye bağlı yazmak anlamlı değildir. T'nin başlangıç değeri 1 olduğundan sonuç $2^N$'dir; başlangıç değeri örneğin 3 olsaydı $3 \cdot 2^N$ olurdu.

## 3. İç içe iki döngü: dışarı çekme kuralı

### 3.1 `T = T + 1`

Yeni algoritma: N okunur, `T = 0`, dış döngü i = 1..N, iç döngü j = 1..N·N (yani N²'ye kadar), en içte `T = T + 1` (ekrandan, 00:25:00). İki iç içe döngü iki iç içe toplam demektir. Dıştaki toplam i'nin, içteki j'nin toplamıdır:

$$T = \sum_{i=1}^{N} \left( \sum_{j=1}^{N^2} 1 \right)$$

İç toplam N² tane birin toplamıdır, yani N². Bu değer i'ye bağlı değildir. Böylece (ekrandan, 00:35:00):

$$T = \sum_{i=1}^{N} N^2 = N \cdot N^2 = N^3$$

### 3.2 `T = T + i`

Öğrencilere üç dakika verildi ve en içteki 1 yerine i yazılırsa ne olacağı soruldu. Hoca toplam formuyla çözmenin sonucu çok daha kolay verdiğini hatırlattı.

$$T = \sum_{i=1}^{N} \left( \sum_{j=1}^{N^2} i \right)$$

İç toplamın içindeki i, iç toplamın değişkeni (j) ile ilgili değildir; dış döngünün değişkenidir. Bu yüzden iç toplam açısından sabit gibidir ve dışarı çekilebilir (ekrandan, 00:35:00):

$$T = \sum_{i=1}^{N} \left( i \sum_{j=1}^{N^2} 1 \right) = \sum_{i=1}^{N} \left( i \cdot N^2 \right)$$

**Soru:** $\sum_{j=1}^{N^2} 1$, 1'den N²'ye kadar sayıların toplamı mıdır? **Cevap:** Hayır, N² tane birin toplamıdır, değeri N²'dir. 1'den N²'ye kadar sayıların toplamı olsaydı sonuç farklı olurdu.

N² de dış toplamın değişkenine bağlı olmadığından dışarı çıkar; i ise çıkamaz:

$$T = N^2 \sum_{i=1}^{N} i = N^2 \cdot \frac{N(N+1)}{2}$$

> **Hocanın vurgusu:** Sonuç 4. dereceden bir ifade olmalıdır. Sohbette 5. dereceden sonuç bulanlar vardı; onlar bir yerde hata yapmıştır. Sonucun derecesi hızlı bir kontroldür.

### 3.3 `T = T + j`

Bu kez en içe j yazıldı. j iç toplamın kendi değişkeni olduğundan dışarı çekilemez. Ama $\sum_{j=1}^{N^2} j$, 1'den N²'ye kadar sayıların toplamıdır; $\frac{n(n+1)}{2}$ formülünde n yerine N² konur:

$$T = \sum_{i=1}^{N} \left( \sum_{j=1}^{N^2} j \right) = \sum_{i=1}^{N} \frac{N^2 (N^2+1)}{2}$$

Bu ifadede i yoktur, dolayısıyla tamamen dışarı çekilir ve geriye $\sum_{i=1}^{N} 1 = N$ kalır:

$$T = \frac{N^2 (N^2+1)}{2} \sum_{i=1}^{N} 1 = N \cdot \frac{N^2 (N^2+1)}{2}$$

Sonuç bu kez 5. derecedendir. Hoca, sayılarla ve eşitliklerle biraz oynayarak programı yazmadan ve çalıştırmadan T'nin değerine ulaşılabildiğini, bu notasyonun analizi çok kolaylaştırdığını vurguladı.

## 4. İç döngü sınırı dış değişkene bağlı olduğunda

### 4.1 `T = T + 1`

Yeni algoritmada iç döngünün üst sınırı dış değişkene bağlıdır: i = 1..N, j = 1..i·i, en içte `T = T + 1` (ekrandan, 00:45:00). Öğrencilere dört dakika verildi. Çözüm (ekrandan, 01:05:00):

$$T = \sum_{i=1}^{N} \left( \sum_{j=1}^{i \cdot i} 1 \right) = \sum_{i=1}^{N} i^2 = \frac{N(N+1)(2N+1)}{6}$$

İç toplam i² tane birin toplamıdır, yani i². Kalan $\sum i^2$ formülü öğrencilerin daha önce gördüğü bilinen bir formüldür.

### 4.2 `T = T + i`

En içe i yazılırsa, i iç toplamın değişkeni olmadığı için yine dışarı alınır (ekrandan, 01:05:00):

$$T = \sum_{i=1}^{N} \left( \sum_{j=1}^{i \cdot i} i \right) = \sum_{i=1}^{N} \left( i \sum_{j=1}^{i \cdot i} 1 \right) = \sum_{i=1}^{N} i \cdot i^2 = \sum_{i=1}^{N} i^3 = \left( \frac{N(N+1)}{2} \right)^2$$

Hoca, küplerin toplamının kareler toplamından daha kolay bir açılımı olduğunu hatırlattı: 1'den N'e kadar sayıların toplamının karesidir.

### 4.3 `T = T + j`

Üçüncü değişiklik olarak en içe j yazıldı ve öğrencilere üç dakika verildi. j iç toplamın değişkenidir; iç toplam 1'den i²'ye kadar sayıların toplamıdır. $\frac{n(n+1)}{2}$ formülünde n yerine i² konur (ekrandan, 01:10:00):

$$T = \sum_{i=1}^{N} \left( \sum_{j=1}^{i \cdot i} j \right) = \sum_{i=1}^{N} \frac{i^2 (i^2+1)}{2}$$

Açılırsa i⁴ ve i² terimleri ve bunların yarımları çıkar; 1/2 dışarıda tutulur:

$$T = \frac{1}{2} \left( \sum_{i=1}^{N} i^4 + \sum_{i=1}^{N} i^2 \right)$$

$\sum i^2$ formülü önceden yazılmıştı. $\sum i^4$ için hoca formülün "pek zarif olmadığını" söyleyerek şunu verdi:

$$\sum_{i=1}^{N} i^4 = \frac{N^5}{5} + \frac{N^4}{2} + \frac{N^3}{3} - \frac{N}{30}$$

Sonucun 5. dereceden olacağı önceden kestirilebilir. Hoca $\sum i^5$ formülünü de öğrencilerin araştırmasını önerdi.

> **Ek bilgi (derste anlatılmadı):** $\sum i^4$ formülü tek kesir olarak $\frac{N(N+1)(2N+1)(3N^2+3N-1)}{30}$ biçiminde de yazılır. Bu formül ve derste kullanılan diğer toplam formülleri küçük N değerleri için python ile doğrulandı.

## 5. while döngüsü ve logaritmik sayaç

### 5.1 Problem

Bu kez `for` yerine `while` kullanıldı (ekrandan, 01:15:00):

```text
START
  N oku
  T = 0
  i = 1
  i <= N olduğu sürece:
      T = T + 1
      i = i * 2
  T yaz
STOP
```

T her adımda bir artar, i ise iki katına çıkar. Kolaylık için N'in ikinin bir kuvveti olduğu düşünülebilir. Öğrencilere üç dakika verildi.

### 5.2 Çözüm

Sohbetten iki tabanında logaritma içeren cevaplar geldi.

**Soru:** Bu logaritma nereden çıktı? **Cevap (bir öğrenci):** i her seferinde iki katına çıktığı için üstel olarak artar; bu yüzden döngü sayısı iki tabanında $\log N$ ile ilgilidir.

Tam değer için i'nin başlangıcına bakılır: i 1'den başlar, sonra 2, 4, 8, ... değerlerini alır. T her geçişte bir arttığı için T = $\log_2 N + 1$ olur (ekrandan, 01:25:00):

$$T = \sum_{i=0}^{\log_2 N} 1 = \sum_{i=1}^{\log_2 N + 1} 1 = \log_2 N + 1$$

İki yazım biçimi aynı sonucu verir: toplam i = 0'dan başlarsa üst sınır $\log_2 N$, i = 1'den başlarsa üst sınır $\log_2 N + 1$ olur.

**Soru:** Sonuç +2 olmaz mı? **Cevap:** N = 2⁵ = 32 için içeri i = 1, 2, 4, 8, 16, 32 değerlerinde girilir; bu 6 kezdir ve $\log_2 32 + 1 = 6$. Yani +1 doğrudur.

### 5.3 N ikinin kuvveti değilse

N örneğin 48 ise $\log_2 48$ tam sayı değildir; tam sayıya yuvarlanması gerekir. Burada aşağı yuvarlama kullanılır (ekrandan, 01:25:00):

- $\lfloor \log_2 48 \rfloor = 5$
- $\lfloor \log_2 63 \rfloor = 5$ (32 ile 63 arasındaki bütün sayılar 5'e yuvarlanır)
- $\log_2 64 = 6$ (hangi yöne yuvarlanırsa yuvarlansın)

Buna göre genel sonuç $T = \lfloor \log_2 N \rfloor + 1$'dir. Örneğin N = 48 için i = 1, 2, 4, 8, 16, 32 değerlerinde içeri girilir ve T = 6 olur (python ile doğrulandı).

### 5.4 `T = T + i` yapılırsa

Döngü içi `T = T + i` yapıldı ve şu soruldu: sonuç $T = \sum_{i=0}^{\log_2 N} i$ diye yazılabilir mi (ekrandan, 01:25:00)?

**Soru:** Bu yazım doğru mu? **Cevap (sohbetten bir öğrenci):** Olmaz, çünkü i birer birer artmıyor. Hoca bunu onayladı: i her seferinde iki katına çıkar ve toplanan değerler 1, 2, 4, 8, ... olur, yani ikinin kuvvetleridir. Doğru yazım şudur (ekrandan, 01:35:00):

$$T = \sum_{i=0}^{\log_2 N} 2^i$$

Bu toplamı çözmek için önce daha genel bir formül çıkarıldı.

## 6. Geometrik seri formülünün çıkarılması

### 6.1 Genel toplam

Çözülecek genel toplam şudur:

$$T = \sum_{i=0}^{N} A^i$$

Hoca bu formülün çoğu öğrenci tarafından ezberlendiğini, burada nereden çıktığının gösterileceğini söyledi. Bu tür ifadelerle uğraşırken ilk adım ifadeyi açık yazmaktır (ekrandan, 01:40:00):

$$T = A^0 + A^1 + A^2 + \dots + A^{N-1} + A^N$$

### 6.2 Adım adım çıkarım

$A^0 = 1$ olduğundan 1 sol tarafa atılır:

$$T - 1 = A^1 + A^2 + \dots + A^{N-1} + A^N$$

Sağ taraf A parantezine alınır:

$$T - 1 = A \left( A^0 + A^1 + \dots + A^{N-2} + A^{N-1} \right)$$

Parantezin içi, T'nin açık yazımının son terimi ($A^N$) çıkarılmış hâlidir. Yani parantez içi $T - A^N$'e eşittir:

$$T - 1 = A \left( T - A^N \right) = AT - A^{N+1}$$

T'ler bir tarafa toplanır:

$$A^{N+1} - 1 = AT - T = T(A - 1)$$

$$T = \frac{A^{N+1} - 1}{A - 1}$$

Pay ve payda −1 ile çarpılarak $\frac{1 - A^{N+1}}{1 - A}$ biçiminde de yazılabilir (ekrandan, 01:40:00).

> **Hocanın vurgusu:** Bu çıkarımın püf noktası, T'nin kendisini farklı bir biçimde elde edip yeniden kendi içinde kullanmaktır. Böylece T eşitliğin iki yanında görünür ve çekilebilir. Pek çok formül ezberlenebilir, ama nereden geldiğini bilmek çok daha iyidir; bu süreçlere hâkim olunca analiz çok daha kolay yapılır.

### 6.3 Probleme dönüş

Problemdeki toplam $\sum_{i=0}^{\log_2 N} 2^i$'dir. Genel formülde A = 2, üst sınır N yerine $\log_2 N$ konur:

$$T = \frac{2^{\log_2 N + 1} - 1}{2 - 1} = 2^{\log_2 N + 1} - 1$$

$2^{\log_2 N + 1} = 2 \cdot 2^{\log_2 N}$ yazılır. $2^{\log_2 N}$ ifadesinde taban ile üs yer değiştirebilir: $2^{\log_2 N} = N^{\log_2 2} = N^1 = N$. Sonuç:

$$T = 2N - 1$$

Hoca bu sonucun ilk bakışta görülmesinin zor olduğunu, genel bir formül çıkarıp yerine koyarak adım adım bu sonuca varıldığını söyledi. N = 32 için T = 1 + 2 + 4 + 8 + 16 + 32 = 63 = 2·32 − 1 (python ile doğrulandı).

> **Ek bilgi (derste anlatılmadı):** N ikinin kuvveti değilse toplanan en büyük terim $2^{\lfloor \log_2 N \rfloor}$ olur ve sonuç $2^{\lfloor \log_2 N \rfloor + 1} - 1$'dir; bu 2N − 1'den küçüktür. Örneğin N = 48 için T = 63 olur (python ile doğrulandı).

### 6.4 Bırakılan soru ve analiz üzerine

Hoca, toplam $\sum_{i=0}^{N} i \cdot A^i$ olsaydı nasıl bulunacağını öğrencilere bıraktı. Ayrıca derste yapılanın matematiksel analiz olduğunu, bilgisayar ve programlama tek başına çok şey sağlasa da asıl güçlü ikilinin "analiz eden insan + yardımcısı bilgisayar" olduğunu söyledi.

## 7. Koşullu sayma: j mod i

### 7.1 Problem

Yeni algoritma (ekrandan, 01:45:00):

```text
START
  N oku
  T = 0
  i = 1'den N'e kadar:
      j = 1'den i*i'ye kadar:
          eğer j mod i == 0 ise (T dalı):
              T = T + 1
  T yaz
STOP
```

Öğrencilere beş dakika verildi ve i, j ve T değerlerinin adım adım izlenmesi istendi.

### 7.2 Tabloyla çözüm

T'yi bulmak, `T = T + 1` noktasından kaç kez geçildiğini bulmak demektir. Hoca i, j ve T sütunlarından oluşan bir tablo kurdu (ekrandan, 01:55:00):

| i | j değerleri (sayılanlar) | T |
|---|---|---|
| 1 | 1 (1) | 1 |
| 2 | 1, 2, 3, 4 (2 ve 4) | 1 + 2 = 3 |
| 3 | 1, ..., 9 (3, 6, 9) | 1 + 2 + 3 = 6 |

- i = 1 iken j yalnız 1'dir; 1 mod 1 = 0, T = 1.
- N = 2 iken i = 1 durumuna ek olarak i = 2 durumu gelir; j = 1..4 arasında 2'ye tam bölünenler 2 ve 4'tür, yani 2 tane. T = 1 + 2 = 3.
- N = 3 iken j = 1..9 arasında 3'e tam bölünenler 3, 6, 9'dur; 3 tane daha gelir, T = 6.

Genelleme: 1'den i²'ye kadar olan sayılar arasında i'nin katları i, 2i, ..., i·i olmak üzere tam i tanedir. Dolayısıyla:

$$T = \sum_{i=1}^{N} i = \frac{N(N+1)}{2}$$

### 7.3 Koşul tersine çevrilirse

Artırma işlemi T dalından F dalına alınırsa, yani `j mod i != 0` olduğunda T artırılırsa ne olur?

**Soru:** T'nin değeri artar mı, azalır mı? **Cevap (bir öğrenci):** Artar. Hoca onayladı: tam bölünmeme durumu daha fazladır. Her i için iç döngüde i² değer vardır ve bunların yalnız i tanesi tam bölünür; geriye $i^2 - i$ tane kalır (ekrandan, 01:55:00):

$$T = \sum_{i=1}^{N} \left( i^2 - i \right)$$

> **Ek bilgi (derste anlatılmadı):** Bu toplam bilinen formüllerle $\frac{N(N+1)(2N+1)}{6} - \frac{N(N+1)}{2} = \frac{(N-1)N(N+1)}{3}$ olarak kapalı biçimde yazılabilir (python ile doğrulandı).

## 8. Sınırı önceden hesaplanan döngüler

### 8.1 Önce K'yı bulmak

Yeni algoritma (ekrandan, 02:10:00):

```text
START
  N oku
  K = 1
  i = 1'den N'e kadar:
      K = K * 2
  i = 1'den N'e kadar:
      j = 1'den K'ya kadar:
          T = T + 1
  T yaz
STOP
```

Sohbette sabit bir sayı yazan oldu; hoca sonucun N'e bağlı olması gerektiğini hatırlattı.

Önce iç döngünün sınırı olan K bulunmalıdır. İlk döngü N kez döner ve her seferinde K'yı ikiyle çarpar: N = 1 iken K = 2, N = 3 iken K = 8 (ekrandan, 02:10:00). Demek ki:

$$K = 2^N$$

### 8.2 `T = T + 1`

$$T = \sum_{i=1}^{N} \sum_{j=1}^{K} 1 = \sum_{i=1}^{N} \sum_{j=1}^{2^N} 1 = \sum_{i=1}^{N} 2^N = N \cdot 2^N$$

İç toplam $2^N$ tane birin toplamıdır; bu değer i'ye bağlı olmadığından N kez toplanır (ekrandan, 02:15:00).

### 8.3 `T = T + i`

En içe i yazılırsa, i iç toplamın değişkeni olmadığından dışarı alınır; $2^N$ de dış toplamın değişkenine bağlı olmadığından dışarı çıkar (ekrandan, 02:15:00):

$$T = \sum_{i=1}^{N} \sum_{j=1}^{2^N} i = \sum_{i=1}^{N} \left( i \cdot \sum_{j=1}^{2^N} 1 \right) = \sum_{i=1}^{N} i \cdot 2^N = 2^N \cdot \frac{N(N+1)}{2}$$

En içe j yazılırsa ne olacağı öğrencilere bırakıldı.

### 8.4 İç döngü while ve J ikiyle çarpılırsa

Son problemde iç döngü bir `while` döngüsüdür (ekrandan, 02:20:00):

```text
START
  N oku
  T = 0
  K = 1
  i = 1'den N'e kadar:
      K = K * 2
  i = 1'den N'e kadar:
      J = 1
      J < K olduğu sürece:
          T = T + 1
          J = J * 2
  T yaz
STOP
```

İlk döngü bir önceki problemle aynıdır, yani $K = 2^N$. Öğrencilere üç dakika verildi; sohbette $N^2$ ve $N^2 + N$ gibi cevaplar geldi.

J her seferinde ikiyle çarpıldığından ve J < K olduğu sürece dönüldüğünden, iç döngü K kez değil $\log_2 K$ kez döner. J birer birer artsaydı K kez dönerdi. Buna göre (ekrandan, 02:20:00):

$$T = \sum_{i=1}^{N} \sum_{j=1}^{\log_2 K} 1 = \sum_{i=1}^{N} \sum_{j=1}^{\log_2 2^N} 1$$

$\log_2 2^N$ ifadesinde taban ile üs yer değiştirebildiği için $\log_2 2^N = N$'dir. İç toplam N olur, dış toplam da N tane N'i toplar:

$$T = \sum_{i=1}^{N} N = N \cdot N = N^2$$

> **Ders sonrası not:** J = 1'den başlayıp J < K koşuluyla ilerlediği için içeri J = 1, 2, 4, ..., $2^{N-1}$ değerlerinde girilir; bu tam N kezdir. Dolayısıyla sonuç $N^2 + N$ değil $N^2$'dir (python ile doğrulandı).

## 9. Üç ve daha fazla iç içe döngü

Son olarak hoca iç içe üç döngü olabileceğini gösterdi: i = 1..N, j = 1..M, k = 1..P ve en içte `T = T + 1`. Bu durumda üç iç içe toplam yazılır:

$$T = \sum_{i=1}^{N} \sum_{j=1}^{M} \sum_{k=1}^{P} 1 = N \cdot M \cdot P$$

Döngü sayısı üç ya da beş olsun, yöntemde hiçbir fark yoktur: bu gösterim sayesinde ifadeler istenildiği gibi düzenlenip hesap yapılabilir. Hoca ders notlarında birkaç küçük ek örnek daha bulunduğunu, ama bunların çok kritik olmadığını belirtti.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): N okunur, `T = 0`, i = 1..N döngüsünde `T = T + 2`. T kaçtır? İçerisi `T = T + T` olursa, T = 0 ve T = 1 başlangıçları için T kaçtır?

> **Çözüm:** $\sum_{i=1}^{N} 2 = 2N$. `T = T + T` için T = 0'dan başlarsa sonuç 0'dır; T = 1'den başlarsa her adımda iki katına çıkar: $\prod_{i=1}^{N} 2 = 2^N$ (ekrandan, 00:25:00).

**Soru 2** (ekrandan, 00:25:00): i = 1..N, j = 1..N·N iç içe döngülerinde en içte `T = T + i` yapılırsa T kaçtır? `T = T + j` olursa?

> **Çözüm:** $T = \sum_{i=1}^{N} i \cdot N^2 = N^2 \cdot \frac{N(N+1)}{2}$ (4. derece; ekrandan, 00:35:00). `T = T + j` için $T = N \cdot \frac{N^2(N^2+1)}{2}$ (5. derece).

**Soru 3** (ekrandan, 00:45:00): i = 1..N, j = 1..i·i, en içte `T = T + 1`. T kaçtır? İçerisi `T = T + i` ve `T = T + j` olursa?

> **Çözüm:** $\sum i^2 = \frac{N(N+1)(2N+1)}{6}$; `T = T + i` için $\sum i^3 = \left(\frac{N(N+1)}{2}\right)^2$ (ekrandan, 01:05:00); `T = T + j` için $\frac{1}{2}\left(\sum i^4 + \sum i^2\right)$ (ekrandan, 01:10:00).

**Soru 4** (ekrandan, 01:15:00): `T = 0, i = 1`; i ≤ N olduğu sürece `T = T + 1`, `i = i * 2`. T kaçtır? İçerisi `T = T + i` olursa?

> **Çözüm:** $T = \lfloor \log_2 N \rfloor + 1$ (ekrandan, 01:25:00). `T = T + i` için $T = \sum_{i=0}^{\log_2 N} 2^i = 2N - 1$ (N ikinin kuvveti iken).

**Soru 5** (derste sözlü, 01:39:44): $\sum_{i=0}^{N} i \cdot A^i$ toplamı nasıl bulunur?

> **Çözüm (derste verilmedi):** Aynı "T'yi kendi içinde kullanma" fikri uygulanır: $T - AT = \sum_{i=1}^{N} A^i - N A^{N+1}$ olur ve buradan $T = \frac{A - (N+1)A^{N+1} + N A^{N+2}}{(1-A)^2}$ bulunur (A ≠ 1; küçük N ve A değerleri için python ile doğrulandı).

**Soru 6** (ekrandan, 01:45:00): i = 1..N, j = 1..i·i ve `j mod i == 0` ise `T = T + 1`. T kaçtır? Artırma `j mod i != 0` durumunda yapılırsa?

> **Çözüm:** $T = \sum_{i=1}^{N} i = \frac{N(N+1)}{2}$; tersi için $T = \sum_{i=1}^{N} (i^2 - i)$ (ekrandan, 01:55:00).

**Soru 7** (ekrandan, 02:10:00): K = 1'den başlayıp N kez ikiyle çarpıldıktan sonra i = 1..N, j = 1..K döngüsünde `T = T + 1` yapılıyor. T kaçtır? İç döngü `J = 1; J < K iken T = T + 1, J = J * 2` olursa?

> **Çözüm:** $K = 2^N$, $T = N \cdot 2^N$ (ekrandan, 02:15:00). while hâlinde iç döngü $\log_2 2^N = N$ kez döner ve $T = N^2$ olur (ekrandan, 02:20:00).

## Dersin Toparlaması

Bu derste algoritma analizinin temel aracı olarak toplam notasyonu kullanıldı. Her döngü bir toplam sembolüne, en içteki işlem toplamın içine dönüştürüldü; iç içe döngüler iç içe toplamlar oldu. Sadeleştirmede en önemli kural, toplamın değişkenine bağlı olmayan çarpanların dışarı çekilebilmesi, bağlı olanların ise bilinen toplam formülleriyle ($\sum 1$, $\sum i$, $\sum i^2$, $\sum i^3$, $\sum i^4$) hesaplanmasıdır. İç döngünün sınırı dış değişkene bağlı olduğunda da aynı yöntem işler.

Sayaç ikiyle çarpılarak ilerlediğinde döngü sayısı logaritmik olur ve toplanan değerler geometrik seri oluşturur; bu serinin formülü $\frac{A^{N+1}-1}{A-1}$, T'nin kendi içinde yeniden kullanılmasıyla çıkarıldı. Koşullu sayma örneğinde tabloyla değerler izlenip genellendi, sınırı önceden hesaplanan döngülerde ise önce sınır ($K = 2^N$) bulunup sonra toplam yazıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
