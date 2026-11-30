# Ders 4 Genişletilmiş Notu: Yaklaşık Değerler, Algoritma İyileştirme ve Önermelerin Doğruluğu

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki dersin tekrarı
- 2. Faktöriyel ve Stirling yaklaşımı
- 3. x üzeri n algoritması ve izleme
- 4. Bilgisayarda yaklaşık değer: pi sayısı
- 5. e üzeri x için Taylor serisi ve adım adım iyileştirme
- 6. Fibonacci sayıları ve bellek iyileştirmesi
- 7. Önermeler: doğrulama, yanlışlama ve ispat
- Örnek Sorular
- Dersin Toparlaması

## 1. Önceki dersin tekrarı

Ders, önceki haftanın konusunun hatırlatılmasıyla başladı. Önceki derste bir algoritmanın başka bir algoritmadan nasıl daha iyi olabileceği konuşulmuştu. "İyi" kavramı için sayılan ölçütler şunlardı:

- Hız
- Bellek
- Anlaşılırlık
- Tutarlılık
- Kullanıcı dostu olma
- Doğruluk

Doğruluk için hava tahmini örneği verildi: hava tahmini yapan iki algoritmadan biri diğerinden daha doğru tahminler üretebilir.

**Soru:** Tutarlılık da bu anlama gelmiyor mu? **Cevap:** Tutarlılık, tahminlerin doğruluğu olarak tanımlanırsa öyle denebilir; ama tutarlılık (kendi içinde tutarlı olma) ve doğruluk iki ayrı ölçüt olarak da tanımlanabilir.

Ardından Gauss'un hikâyesi hatırlatıldı: 1'den $N$'ye kadar olan sayıların toplamı için bir yöntem geliştirmesi ve aynı işi çok hızlı yapan bir sınıf arkadaşı. Buradan çıkan ders, yalnız sonuca odaklanmamak, sürecin kendisine de değer vermekti; çünkü yenilikçi fikirleri asıl süreç ortaya çıkarır.

## 2. Faktöriyel ve Stirling yaklaşımı

Gauss formülü hatırlatıldı (ekrandan, 00:10:00):

$$1 + 2 + 3 + \dots + N = \frac{(1+N)\,N}{2}$$

Burada $N$ tane toplama işlemi sabit sayıda (üç) işleme indirilmişti. Hoca bu kez toplama işaretlerinin yerine çarpma koymayı önerdi:

$$1 \cdot 2 \cdot 3 \cdot 4 \cdots N = N!$$

Bu faktöriyeldir. Faktöriyel için Gauss'unkine benzer bir formül var mı sorusuna cevap **Stirling formülü** oldu (ekrandan, 00:10:00):

$$n! \approx \sqrt{2\pi n}\left(\frac{n}{e}\right)^n$$

Buradaki işaret eşitlik değil, "yaklaşık eşittir"dir. Yani formül $n!$'in kendisini değil, belli bir hata aralığında kalan yakın bir değeri verir. Daha da yakın sonuç için ek düzeltme terimlerinin eklendiği daha karmaşık biçimleri vardır; derste bu temel biçime odaklanıldı.

### 2.1 Stirling formülünün işlem sayısı

Hoca formülün işlem sayısını sordu:

- $\sqrt{2\pi n}$ kısmı: $n$ ile 2 ve $\pi$ çarpılıp karekök alınır. Bu, $n$'nin değerinden bağımsız, **sabit sayıda** işlemdir.
- $\left(\frac{n}{e}\right)^n$ kısmı: $e$ sabittir; $n/e$ bir kez bulunur, sonra kendisiyle $n$ kez çarpılır. Bu kısım $n$ işlemdir.

Dolayısıyla düz hesapta $n$'den sabite bir düşüş görünmez; $n$'de kalınır, üstelik sonuç da yaklaşıktır. Ancak birkaç ders sonra $x^n$'nin $\log_2 n$ adımda hesaplanabileceği gösterilecek. O zaman Stirling formülüyle $n!$'in yaklaşık değeri $\log_2 n$ adımda bulunabilir.

Bu iyileşmenin büyüklüğünü görmek için birkaç değer karşılaştırıldı:

| $n$ | $\log_2 n$ | Hızlanma ($n / \log_2 n$) |
|---|---|---|
| 4 | 2 | 2 kat |
| 1024 | 10 | yaklaşık 102 kat |
| $1024 \cdot 1024 \approx 10^6$ | 20 | yaklaşık 52429 kat |

> **Ders sonrası not:** Hoca 1024 için önce "on kat" dedi, bir öğrenci düzeltti; $10^6$ için "beş bin kat mı?" dedi. Doğrusu $1024/10 \approx 102$ ve $1048576/20 \approx 52429$ kattır (python ile hesaplandı).

$n$ büyüdükçe kazanç artar. Yaklaşıklık kabul edilebilir olduğu sürece Stirling formülü işe yarar bir formüldür, ama bunun için kuvvetin $\log_2 n$ adımda alınması gerekir.

## 3. x üzeri n algoritması ve izleme

Önce $x^n$'nin standart (düz) çözümü yapıldı. Akış diyagramı (ekrandan, 00:15:00 ve 00:20:00):

```text
START
  oku: x, N
  T = 1
  i = 1'den N'ye, 1'er artarak:
      T = T * x
  yaz: T
STOP
```

Kaç kez işlem yapılacağı baştan belli olduğundan döngü olarak `for` uygundur.

### 3.1 Karmaşıklığın ölçülmesi

Bir algoritmanın karmaşıklığı, algoritmanın en çok geçtiği yoldan kaç kez geçtiği bulunarak hesaplanır. Bu diyagramda başlangıç, okuma ve yazdırma kutularından birer kez geçilir; en çok geçilen yol döngü gövdesidir ve $i$ 1'den $N$'ye birer birer gittiği için oradan $N$ kez geçilir. Karmaşıklık $N$ mertebesindedir.

### 3.2 İlk sürümdeki hata

Hoca ilk olarak döngü gövdesine $x = x \cdot x$ yazmıştı (ekrandan, 00:15:00). Bu sürüm $x=2$ ile izlendi (ekrandan, 00:20:00):

| Adım | $x$ |
|---|---|
| başlangıç | 2 |
| $i=1$ sonu | 4 |
| $i=2$ sonu | 16 |
| $i=3$ sonu | 256 |

**Soru:** Bu ne hesaplıyor? **Cevap:** Her adımda $x$'in karesini alıyor. Sonuç $x^n$ değil, $x^{2^n}$'dir ($2^{2^3} = 2^8 = 256$).

Düzeltmek için ayrı bir değişken ($T$) açıldı. Bir öğrenci $T$'yi 0 ile başlatmayı önerdi; ama çarpım hep 0 kalacağı için $T=1$ ile başlatıldı. Yeni sürümde $x$ sabit kalır (2), $T$ ise sırasıyla $2, 4, 8, 16, \dots$ olur; sonunda $x$ değil $T$ yazdırılır.

Aşağıdaki C kodu derste yazılmadı; tahtadaki akış diyagramından ajan tarafından yazıldı, `gcc -Wall` ile derlendi ve `2 3` girdisiyle 8, `2 10` girdisiyle 1024 verdi.

```c
#include <stdio.h>

int main(void) {
    double x, t = 1;
    int n, i;
    scanf("%lf %d", &x, &n);
    for (i = 1; i <= n; i++)
        t = t * x;          /* x = x * x yazılırsa x^(2^n) bulunur */
    printf("%g\n", t);
    return 0;
}
```

## 4. Bilgisayarda yaklaşık değer: pi sayısı

Yaklaşık değerler genelde sevilmez; faktöriyelin tam değeri bulunabiliyorken neden yaklaşık değer kullanılsın? Bazı değerler tam olarak bulunup bilgisayarda tutulabilir. Ama bazı durumlarda yaklaşık değerden kaçmak mümkün değildir; bu, bilgisayarların doğası gereğidir.

Örnek $\pi$ sayısıdır (ekrandan, 00:25:00). $\pi = 3{,}14$ değildir; basamakları sonsuza kadar ve tekrar etmeden gider. Bu yüzden $\pi$'nin gerçek değeri sınırlı bir belleğe sığmaz; bilgisayarda depolanamaz. Oysa pek çok hesap $\pi$ ile yapılır. Çözüm, yaklaşık bir değerle iş görmektir. Bazı uygulamalara virgülden sonra birkaç basamak yeter, bazılarına çok daha fazlası gerekir. Dolayısıyla istenen duyarlılıkta yaklaşım üreten bir işlem gerekir.

> **Ders sonrası not:** Tahtada $\pi \approx 3.1459\ldots$ yazıldı; doğrusu $\pi \approx 3.14159\ldots$ dur.

Bunun için pek çok seri vardır; derste şu kullanıldı (ekrandan, 00:25:00):

$$\pi = 4 - \frac{4}{3} + \frac{4}{5} - \frac{4}{7} + \frac{4}{9} - \frac{4}{11} + \dots$$

Seri sonsuza kadar gittiği için burada eşittir yazılabilir. İlk bir terim alınırsa 4, iki terim alınırsa $4 - \frac43$ bulunur ve böyle gider. Her kısmi toplam $\pi$'nin bir yaklaşığıdır. Kısmi toplamlar gerçek değerin bir altında, bir üstünde salınır; terim sayısı arttıkça aradaki mesafe kapanır ama gerçek değere hiçbir zaman dokunulmaz.

### 4.1 Problem ve ilk çözüm

Kullanıcı yalnız $N$'yi verir: "ilk $N$ terimi kullanarak $\pi$'nin yaklaşık değerini hesapla." Seri şöyle yeniden yazılabilir (ekrandan, 00:30:00):

$$\pi \approx 4\left(1 - \frac{1}{3} + \frac{1}{5} - \frac{1}{7} + \frac{1}{9} - \dots\right)$$

Döngüde yalnız parantez içi toplanır, sonunda sonuç 4 ile çarpılır.

Paydalar $1, 3, 5, 7, \dots$ dir. $i=1$ iken 1, $i=2$ iken 3, $i=3$ iken 5 veren ifade $2i-1$'dir. Yani $i$. terim $k = \frac{1}{2i-1}$ olur. İşaret ise $i$ tekken artı, $i$ çiftken eksidir. İlk akış diyagramı (ekrandan, 00:30:00):

```text
START
  oku: N
  P = 0
  i = 1'den N'ye, 1'er artarak:
      k = 1 / (2*i - 1)
      eğer i mod 2 == 1 ise   P = P + k
      değilse                 P = P - k
  yaz: P * 4
STOP
```

**Soru:** Payda neden $2i-1$? **Cevap:** $i=1$ için 1, $i=2$ için 3, $i=3$ için 5 elde etmek için. Soruyu soran öğrenci $i$'nin 0'dan başladığını sanmıştı; $i$ 0'dan başlasaydı ifade farklı yazılırdı.

### 4.2 if'ten kurtulmak

Bir öğrenci `if` yerine başka bir formül kullanmayı önerdi. Hoca önce mevcut çözümün doğru olduğunu teyit etti, sonra iyileştirmeye geçti. Bir artı bir eksi giden başka bir şey $-1$'in kuvvetleridir. Ama her adımda $(-1)^i$'yi yeniden hesaplamak (örneğin $(-1)^{20}$) gereksiz iştir. Bunun yerine şu gözlem kullanılır (ekrandan, 00:35:00):

$$(-1)^n = (-1)\cdot(-1)^{n-1}$$

Bir önceki değer $-1$ ile çarpılınca sıradaki değer elde edilir. Yeni akış diyagramı (ekrandan, 00:35:00):

```text
M = 1
i = 1'den N'ye, 1'er artarak:
    k = 1 / (2*i - 1)
    M = M * (-1)
    P = P + k * M
```

Bu sıralamada ilk adımda $M$ önce $-1$ olur ve ilk terim çıkarılmış olur; bu yanlıştır. Düzeltmek için ya $M$ başlangıçta $-1$ yapılır ya da iki satırın yeri değiştirilir: önce $P = P + k\cdot M$, sonra $M = M\cdot(-1)$.

Böylece klasik bir yol izlenmiş oldu: problem önce `if` ile düz biçimde çözüldü, sonra iyileştirildi. Önce $1, 3, 5, 7$ paydaları $i$ ile ifade edildi, sonra tek-çift ayrımı mod ile yapıldı, en sonunda mod işleminden de (her adımda bir işlem) kurtulup $+1/-1$ arasında değişen bir değişken kullanıldı.

Aşağıdaki C kodu derste yazılmadı; düzeltilmiş akış diyagramından ajan tarafından yazıldı ve `gcc -Wall` ile derlendi. 5 terimle 3.339683, 1000 terimle 3.140593 verdi.

```c
#include <stdio.h>

int main(void) {
    int n, i;
    double p = 0, k, m = 1;
    scanf("%d", &n);
    for (i = 1; i <= n; i++) {
        k = 1.0 / (2 * i - 1);
        p = p + k * m;      /* önce işlem, sonra işaret değişir */
        m = m * (-1);
    }
    printf("%.6f\n", 4 * p);
    return 0;
}
```

> **Ek bilgi (derste anlatılmadı):** Bu seri Leibniz serisi olarak bilinir ve çok yavaş yakınsar; 1000 terimde bile yalnız iki-üç basamak doğrudur. C'de `1 / (2*i - 1)` yazılırsa tam sayı bölmesi yapılır ve $i>1$ için sonuç 0 olur; bu yüzden pay `1.0` yazılmıştır.

## 5. e üzeri x için Taylor serisi ve adım adım iyileştirme

İkinci yaklaşık değer örneği $e^x$ oldu (ekrandan, 00:40:00):

$$e^x = 1 + x + \frac{x^2}{2!} + \frac{x^3}{3!} + \dots + \frac{x^n}{n!} + \dots$$

Bu, $\pi$ örneğinden daha zordur. $\pi$ serisinde $x$ yoktu ve paydayı $2i-1$ ile kolayca ifade etmek mümkündü. Burada hem kuvvetler hem faktöriyeller vardır ve terimi $i$'nin kendisiyle doğrudan yazmak mümkün değildir.

Öğrencilere 10 dakika verildi: problemi önce hiçbir yardım almadan, kâğıt kalemle, düz mantıkla çözmeleri istendi.

### 5.1 Girdiler ve yakınsama

Kullanıcıdan alınacaklar $x$ ve $N$'dir. $N$ kaç terim alınacağını gösterir. Ne kadar çok terim alınırsa $e^x$'in gerçek değerine o kadar yaklaşılır (hassasiyet artar). Tahtadaki grafikte yatay eksen $N = 1, 2, 3, \dots$, düz çizgi $e^x$'in gerçek değeridir; bulunan değer alttan yaklaşır, ama $N$ sonsuza çıkarılamayacağı için hiçbir zaman ona ulaşmaz (ekrandan, 00:55:00). Küçük $N$ ile hata büyük, büyük $N$ ile hata küçüktür.

### 5.2 Saf çözüm: iki iç döngü

Toplam $T$ değişkeninde tutulur. Serinin ilk terimi 1 olduğundan $T=1$ ile başlanır ve döngü $i=1$'den başlatılır ($x = \frac{x^1}{1!}$ olarak da yazılabilir). Her $i$ için iki şey bulunmalıdır: $x^i$ ve $i!$. Bunlar için iç döngüler kullanılır (ekrandan, 00:55:00 ve 01:00:00):

```text
START
  oku: x, N
  T = 1
  i = 1'den N'ye, 1'er artarak:
      M = 1
      j = 1'den i'ye: M = M * x        (M = x^i)
      P = 1
      j = 1'den i'ye: P = P * j        (P = i!)
      T = T + M / P
  yaz: T
STOP
```

Burada iki ardışık döngüde aynı $j$ indisi kullanıldı. İlk döngünün işi bittiği için bu sorun değildir; ama iç içe döngülerde aynı indisi kullanmak sorun çıkarır.

**Soru:** $0!$ sorun olur mu? **Cevap:** Bu çözümde $0!$ hiç hesaplanmıyor; $i$ 1'den başlıyor ve ilk terim (1) $T$'nin başlangıç değeri olarak alındı.

**Soru (sohbetten):** $M/P$ tam sayı olmazsa ne olur? **Cevap:** Zaten genelde tam sayı olmaz. Kod yazarken buna kesinlikle dikkat etmek gerekir: $M$, $P$ ve $T$ tam sayı tipinde tanımlanmamalıdır.

**Soru:** İki $j$ döngüsünün başlangıcı, sınırı ve artış miktarı aynı; neden tek döngüde iki işlem yapılmıyor? **Cevap:** Yapılabilir; bu, sıradaki iyileştirmedir. Sınırlar farklı olsaydı birleştirilemezdi.

### 5.3 İyileştirme 1: tek iç döngü

Aradan sonra bir öğrencinin dikkat çektiği nokta uygulandı. İki döngünün başlangıç ve bitiş indisleri aynı olduğu için tek döngü yeter (ekrandan, 01:20:00):

```text
M = 1, P = 1
j = 1'den i'ye:
    M = M * x
    P = P * j
T = T + M / P
```

### 5.4 İyileştirme 2: iç döngüsüz çözüm

İpucu olarak şu iki eşitlik yazıldı (ekrandan, 01:20:00):

$$x^n = x \cdot x^{n-1}, \qquad n! = n \cdot (n-1)!$$

Bir önceki kuvveti $x$ ile, bir önceki faktöriyeli $n$ ile çarpmak sıradaki değeri verir. O hâlde iç döngüye hiç gerek yoktur. $M=1$ ve $P=1$ ilk atamaları dış döngünün önüne alınır; dış döngünün her adımında $M = M\cdot x$ yapılınca $M$ hep $x^i$ olur. $P$ için ise $j$ değil $i$ kullanılmalıdır: $P = P\cdot i$. $P$ sırasıyla 1, 2, 3 ile çarpılır ve hep $i!$ olur. Hoca bunu "şık bir çözüm" olarak niteledi.

### 5.5 Karmaşıklık karşılaştırması

Karmaşıklık, en içteki yerden kaç kez geçildiğiyle ölçülür.

- **İki iç döngülü sürüm:** $i$ 1'den $n$'ye, $j$ 1'den $i$'ye gider. $i=1$ iken 1, $i=2$ iken 2, ..., $i=n$ iken $n$ kez geçilir; toplam yaklaşık $n^2/2$. İki iç döngünün her birinden $n^2/2$ kez geçildiği için toplam $n^2$ mertebesidir.
- **Tek iç döngülü sürüm:** $n^2/2$. İşi iki kat hızlandırır.
- **İç döngüsüz sürüm:** Döngüden $n$ kez geçilir. Karmaşıklık $n^2$'den $n$'ye iner; bu büyük bir zaman kazancıdır. Bellek açısından ek bir maliyet yoktur.

Aşağıdaki C kodu derste yazılmadı; üç akış diyagramından ajan tarafından yazıldı, `gcc -Wall` ile derlendi. `1 10` girdisiyle üç sürüm de 2.718282, `2 15` girdisiyle 7.389056 verdi.

```c
#include <stdio.h>

int main(void) {
    double x, t1 = 1, t2 = 1, t3 = 1, m, p;
    int n, i, j;
    scanf("%lf %d", &x, &n);
    /* 1) iki ayrı iç döngü */
    for (i = 1; i <= n; i++) {
        m = 1;
        for (j = 1; j <= i; j++) m = m * x;
        p = 1;
        for (j = 1; j <= i; j++) p = p * j;
        t1 = t1 + m / p;
    }
    /* 2) tek iç döngü */
    for (i = 1; i <= n; i++) {
        m = 1; p = 1;
        for (j = 1; j <= i; j++) { m = m * x; p = p * j; }
        t2 = t2 + m / p;
    }
    /* 3) iç döngüsüz: önceki değerler kullanılır */
    m = 1; p = 1;
    for (i = 1; i <= n; i++) {
        m = m * x;
        p = p * i;
        t3 = t3 + m / p;
    }
    printf("%.6f %.6f %.6f\n", t1, t2, t3);
    return 0;
}
```

## 6. Fibonacci sayıları ve bellek iyileştirmesi

Fibonacci sayıları şöyle tanımlanır (ekrandan, 01:25:00):

$$F(1) = 1, \quad F(2) = 1, \quad F(n) = F(n-1) + F(n-2)$$

Örneğin $F(3) = 2$; dizi $1, 1, 2, 3, 5, 8, 13, 21, \dots$ diye gider. Problem: $n$. Fibonacci sayısını bulmak.

### 6.1 Dizi kullanan çözüm

En basit çözüm bir dizi kullanmaktır (ekrandan, 01:30:00):

```text
START
  oku: N
  F[1] = 1
  F[2] = 1
  i = 3'ten N'ye, 1'er artarak:
      F[i] = F[i-1] + F[i-2]
  yaz: F[N]
STOP
```

Zaman karmaşıklığı $n$'dir. Ama $10^6$. Fibonacci sayısı istenirse dizinin bir milyon elemanlı olması gerekir; bellek gereksinimi de $n$'dir.

### 6.2 Sabit sayıda değişkenle çözüm

Bu kez iyileştirme yönü hız değil, bellektir. Dizi kullanmadan, $n$'ye bağlı olmayan sabit sayıda (3, 5, 10 gibi) değişkenle çözüm istendi. Hoca, örneğin $n/2$'lik bellek kullanmanın da bir iyileşme olduğunu ama yine $n$'ye bağlı kaldığını, sabit bellekle çözmenin çok daha büyük bir iyileşme olacağını belirtti. Öğrencilere 5 dakika düşünme süresi verildi.

Üç değişkenli çözümde $(f_1, f_2, f_3)$ üçlüsü dizinin üzerinde bir pencere gibi kayar (ekrandan, 01:45:00):

| Adım | $f_1$ | $f_2$ | $f_3$ |
|---|---|---|---|
| 1 | 1 | 1 | 2 |
| 2 | 1 | 2 | 3 |
| 3 | 2 | 3 | 5 |

$f_1 = f_2 = 1$ ile başlanır. Her adımda önce yeni terim bulunur, sonra değerler geri sardırılır:

```text
f3 = f2 + f1
f1 = f2
f2 = f3
```

İki değişkenli çözümde de $(f_1, f_2)$ ikilisi $(1,1) \to (1,2) \to (2,3) \to (3,5) \to \dots$ diye ilerler. Problem tek değişkenle çözülemez, ama iki değişkenle çözülebilir.

**Soru:** Dizili hâlde $n$ verince $n$. eleman yazdırılıyordu; üç ya da iki değişkenli hâlde ekrana ne yazdırılıyor? **Cevap:** En son bulunan değer, yani üç değişkenli çözümde $f_3$; o $n$. Fibonacci sayısıdır.

Hızdan bir kazanç yoktur: dizili çözümde de değişkenli çözümde de atamalar yapılır, hatta dizili sürüm daha az işlem gibi görünebilir. Kazanç yalnız bellektedir. Bu örnek, bir algoritmanın yalnız hız açısından değil, bellek açısından da iyileştirilebileceğini gösterir.

Fibonacci sayısını $n$'den daha düşük karmaşıklıkla bulmak ilk bakışta imkânsız görünür, çünkü her eleman önceki ikisinin toplamıdır. Ama bu mümkündür ve ileriki bir derste görülecektir.

Aşağıdaki C kodu derste yazılmadı; üç değişkenli kısım tahtadaki adımlardan, iki değişkenli kısım ise derste ayrıntısı verilmediği için ajanın kendi çözümüdür. `gcc -Wall` ile derlendi; $n=10$ için iki sürüm de 55, $n=2$ için 1 verdi.

```c
#include <stdio.h>

int main(void) {
    int n, i;
    long long f1, f2, f3, a, b;
    scanf("%d", &n);
    /* üç değişkenli çözüm */
    f1 = 1; f2 = 1; f3 = 1;
    for (i = 3; i <= n; i++) {
        f3 = f1 + f2;
        f1 = f2;
        f2 = f3;
    }
    /* iki değişkenli çözüm */
    a = 1; b = 1;
    for (i = 3; i <= n; i++) {
        b = a + b;      /* b yeni terim */
        a = b - a;      /* a eski b */
    }
    printf("%lld %lld\n", f3, b);
    return 0;
}
```

## 7. Önermeler: doğrulama, yanlışlama ve ispat

### 7.1 n² + n + 41 önermesi

Tahtaya şu önerme yazıldı (ekrandan, 01:55:00):

$$\forall n \in \mathbb{N}^+ :\quad n^2 + n + 41 \text{ asaldır.}$$

$\forall$ "her" anlamına gelir. $n=1$ için $1+1+41 = 43$, $n=2$ için $47$, $n=3$ için $53$ bulunur; hepsi asaldır. Peki önerme doğru mu?

Derste öğrencilerden çeşitli yorumlar geldi:

- Bir öğrenci, $n$ sonsuza kadar gittiği için deneyerek doğrulanamayacağını söyledi. Hoca bu bakış açısını doğru buldu: çalışan örneklerle bir önerme kanıtlanamaz.
- Bir öğrenci $n=4$'te bozulduğunu sandı; ama $16+4+41 = 61$ asaldır.
- Bir öğrenci bunun bir asallık testi olarak kullanılıp kullanılamayacağını sordu. Cevap: Bu, bütün asal sayıları veren bir formül değildir; bütün asallar bu biçimde yazılamaz.
- Bir öğrenci, tek bir değer bile önermeyi bozuyorsa önermenin yanlış olacağını söyledi; hoca onayladı.

Karşı örnek $n=40$'tır:

$$40\cdot 40 + 40 + 41 = 41 \cdot 40 + 41 = 41\,(40+1) = 41 \cdot 41 = 1681$$

$40 \cdot 40 + 40$, 41 tane 40 demektir; 41 parantezine alınınca sayı $41 \cdot 41$ olur ve asal değildir. Tek bir çalışmayan örnek önermeyi yanlışlamaya yeter. Hoca, bunun her şeyi tek tek denemeden, biraz düşünerek (41'in çarpan olarak nasıl ortaya çıkabileceğine bakarak) bulunabileceğini belirtti.

### 7.2 Dördüncü kuvvetler önermesi

İkinci önerme (ekrandan, 01:55:00):

$$\neg\exists\, a, b, c, d \in \mathbb{N}^+ :\quad a^4 + b^4 + c^4 = d^4$$

Yani bu denklemi sağlayan hiçbir pozitif tam sayı dörtlüsü yoktur; denklemin pozitif tam sayılarda çözümü yoktur. Bir öğrenci hepsine 3 vermeyi önerdi; $3^4+3^4+3^4 \neq 3^4$ olduğu için olmaz.

Önerme yanlıştır; bunu göstermek için bir karşı örnek gerekir (ekrandan, 02:00:00):

$$a = 95800,\quad b = 217519,\quad c = 414560,\quad d = 422481$$

Bu değerler için eşitlik sağlanır (python ile doğrulandı: $95800^4 + 217519^4 + 414560^4 = 422481^4$). Önermenin yanlış olduğu 1988'de gösterildi.

**Soru:** Bu neden ancak 1988'de bulundu? **Cevap (öğrencilerden):** Bir insanın bunu elle bulması mümkün değildir; karşı örnek bilgisayarla bulunmuştur. Bilgisayarlar 1945-1950'lerden itibaren ortaya çıkmıştır. Hoca, $n=40$ karşı örneğini ise bir insanın 1'den 40'a kadar deneyerek bulabileceğini belirtti.

Bilgisayarla bir önerme deneysel olarak doğrulanamaz, ama karşı örnek bulunarak yanlışlanabilir.

### 7.3 Karşı örnek arayan algoritma

**Soru:** Bu önermenin yanlış olduğunu göstermek için nasıl bir algoritma gerekir, karmaşıklığı ne olur? **Cevap:** $a, b, c, d$ değerleri sistematik olarak değiştirilerek denenir. Bunun için iç içe dört döngü kurulur (ekrandan, 02:00:00):

```text
START
  oku: N          (kaça kadar denenecek)
  a için döngü
    b için döngü
      c için döngü
        d için döngü
          eğer a^4 + b^4 + c^4 == d^4 ise  yaz: a, b, c, d
STOP
```

Karmaşıklık $N^4$'tür. $d$'nin diğerlerinden büyük olması gerektiği gibi gözlemlerle döngülerin başlangıç değerleri daraltılabilir. Hoca, bu programı yazıp başka dörtlüler bulmaya çalışmayı ve başka dörtlüler olup olmadığını araştırmayı önerdi.

Aşağıdaki C kodu derste yazılmadı; tahtadaki dört döngülü fikirden ajan tarafından yazıldı (döngüler $a \le b \le c < d$ olacak biçimde daraltıldı). `gcc -Wall` ile derlendi ve $N=50$ ile çalıştırıldı ("bulunamadi" verdi; karşı örnek çok daha büyük sayılardadır). `long long` ile üç dördüncü kuvvetin toplamı yaklaşık $N \le 40000$ için taşmadan hesaplanabilir; 1988 örneğinin büyüklüğündeki sayılar için daha geniş tipler gerekir.

```c
#include <stdio.h>

int main(void) {
    long long n, a, b, c, d, s;
    int bulundu = 0;
    scanf("%lld", &n);
    for (a = 1; a <= n; a++)
        for (b = a; b <= n; b++)
            for (c = b; c <= n; c++) {
                s = a*a*a*a + b*b*b*b + c*c*c*c;
                for (d = c + 1; d <= n; d++)
                    if (d*d*d*d == s) {
                        printf("%lld %lld %lld %lld\n", a, b, c, d);
                        bulundu = 1;
                    }
            }
    if (!bulundu) printf("bulunamadi\n");
    return 0;
}
```

### 7.4 Doğruluk için ispat gerekir

Bir önermenin doğru olduğunu göstermek için ne gerekir? Hoca örnek olarak $1 + 2 + \dots + n = \frac{n(n+1)}{2}$ önermesini verdi. Bu her $n$ için doğrudur ve hiçbir sınırdan sonra yanlışlanamaz. Ama bu, deneyerek söylenmez; deneme her zaman bir sınırda durmak zorundadır ve önerme o sınırın ötesinde yanlışlanabilir. Doğruluğun dayanağı **matematiksel ispattır**.

Bir öğrenci tümevarım fikrini hatırlattı: bir değer için doğruysa ve her değer bir sonrakini gerektiriyorsa önerme hep doğru olur. Hoca bunu domino taşlarına benzetti: ilk taş devrilir ve her taş bir sonrakini devirirse dizi ne kadar uzun olursa olsun hepsi devrilir.

> **Hocanın vurgusu:** Matematiksel ispat önemli bir konudur; bunu bilin.

Hoca, matematikte tümevarım, tümdengelim ve olmayana ergi (saçmalığa indirgeme) gibi birçok ispat yöntemi olduğunu, ama sayısal deneyle ispat yapılamayacağını söyledi.

### 7.5 En büyük asal sayı var mı?

**Soru:** Asal sayıların sonu var mı, en büyük asal sayı var mı? Öğrenciler "yok" dedi. Bir öğrenci, sayılar sonsuza gittiği için içlerinde hep böleni olmayan sayılar bulunacağını söyledi. Hoca bunun bir ispat olmadığını belirtti: belki bir yerden sonra asallar bitiyordur, çünkü asallar arasındaki mesafe giderek açılıyor olabilir; "şu ana kadar böyle görünüyor, ileride de öyledir" varsayımıyla hareket edilemez. Asal sayıların sonsuz olduğu Öklid'den beri bilinmektedir ve Öklid'in bir ispatı vardır; hoca bu ispatın araştırılmasını önerdi.

### 7.6 Doğruluğu bilinmeyen önermeler

Özetle:

- Bir önermenin **doğru** olduğunu göstermek için ispat gerekir.
- **Yanlış** olduğunu göstermek için bir karşı örnek gerekir.

İspatı da karşı örneği de olmayan bir önermenin doğru mu yanlış mı olduğu bilinmez. Dördüncü kuvvetler önermesi 1988'e kadar böyleydi: ispatı yoktu (ispatı olsaydı zaten karşı örnek çıkmazdı) ve karşı örneği de bilinmiyordu. 1988'de bilgisayarlar sayesinde karşı örnek bulundu ve önermenin yanlış olduğu anlaşıldı.

Bugün de doğruluğu bilinmeyen önermeler vardır. Çok basit görünen bir örnek:

> 2 dışındaki bütün çift tam sayılar iki asal sayının toplamıdır.

Örneğin $16 = 11 + 5$. Bu önermenin ispatı yoktur; çok büyük sayılara kadar denenmiş, ama ders tarihi (2023) itibarıyla karşı örnek de bulunmamıştır. Dolayısıyla doğru ya da yanlış olduğu bilinmemektedir. İleride biri ispatlarsa doğru, biri karşı örnek bulursa yanlış olduğu kesinleşecektir.

> **Ek bilgi (derste anlatılmadı):** Bu önerme Goldbach sanısı olarak bilinir. Dördüncü kuvvetler önermesi Euler'in bir sanısıyla ilişkilidir; ilk karşı örnek 1988'de Elkies tarafından bulunmuş, derste yazılan en küçük çözüm ise büyük olasılıkla aynı yıl Frye tarafından bilgisayar aramasıyla bulunmuştur.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): $x$ ve $N$ verildiğinde $x^N$'yi hesaplayan akış diyagramında döngü gövdesine $x = x \cdot x$ yazılırsa ne hesaplanır? $x=2$, $N=3$ için sonucu izleyin ve algoritmayı düzeltin.

> **Çözüm:** $x$ değerleri $2 \to 4 \to 16 \to 256$ olur; algoritma $x^{2^N}$ hesaplar. Düzeltme: ayrı bir $T=1$ değişkeni tutulur, döngüde $T = T \cdot x$ yapılır ve sonunda $T$ yazdırılır ($T$: $2, 4, 8$). Karmaşıklık $N$.

**Soru 2** (ekrandan, 00:30:00): Kullanıcıdan $N$ alıp $\pi = 4 - \frac43 + \frac45 - \frac47 + \dots$ serisinin ilk $N$ terimiyle $\pi$'nin yaklaşık değerini hesaplayan algoritmayı yazın. Sonra `if` ve mod işlemi kullanmayan bir sürüm yazın.

> **Çözüm:** $P=0$; $i=1..N$ için $k = \frac{1}{2i-1}$; `i mod 2 == 1` ise $P = P + k$, değilse $P = P - k$; sonunda $4P$ yazdırılır. İyileştirilmiş sürümde $M=1$ tutulur; her adımda önce $P = P + k\cdot M$, sonra $M = M\cdot(-1)$ yapılır.

**Soru 3** (ekrandan, 00:40:00; derste 10 dakikalık alıştırma): Kullanıcıdan $x$ ve $N$ alıp $e^x = 1 + x + \frac{x^2}{2!} + \dots$ serisinin terimleriyle $e^x$'i yaklaşık hesaplayan algoritmayı önce düz biçimde yazın, sonra iyileştirin. Her sürümün karmaşıklığı nedir?

> **Çözüm:** Düz sürüm: $T=1$; $i=1..N$ için iç döngülerle $M = x^i$ ve $P = i!$ bulunur, $T = T + M/P$. Karmaşıklık $n^2$. İki iç döngü birleştirilirse $n^2/2$. $M = M\cdot x$, $P = P\cdot i$ ile iç döngü kaldırılırsa $n$. $M$, $P$, $T$ tam sayı tipinde olmamalıdır.

**Soru 4** (ekrandan, 01:30:00; derste 5 dakikalık alıştırma): $n$. Fibonacci sayısını dizi kullanmadan, $n$'ye bağlı olmayan sabit sayıda değişkenle hesaplayan algoritmayı yazın.

> **Çözüm:** $f_1 = f_2 = 1$; $i=3..n$ için $f_3 = f_1 + f_2$, $f_1 = f_2$, $f_2 = f_3$; sonunda $f_3$ yazdırılır. Zaman $n$, bellek sabit. İki değişkenle de çözülebilir (yukarıdaki C koduna bakın).

**Soru 5** (ekrandan, 01:55:00): "$\forall n \in \mathbb{N}^+$, $n^2+n+41$ asaldır" önermesi doğru mudur?

> **Çözüm:** Yanlıştır. $n=40$ için $40^2 + 40 + 41 = 41\cdot 40 + 41 = 41 \cdot 41 = 1681$ asal değildir. Tek karşı örnek yeter.

**Soru 6** (ekrandan, 02:00:00): "$a^4+b^4+c^4=d^4$ denklemini sağlayan pozitif tam sayı dörtlüsü yoktur" önermesini yanlışlamak için nasıl bir algoritma gerekir, karmaşıklığı nedir?

> **Çözüm:** Kaça kadar deneneceği ($N$) okunur; $a, b, c, d$ için iç içe dört döngü kurulur ve en içte $a^4+b^4+c^4 = d^4$ sınanır. Karmaşıklık $N^4$; $d > a, b, c$ gibi gözlemlerle arama daraltılabilir. Karşı örnek: $95800^4 + 217519^4 + 414560^4 = 422481^4$.

**Soru 7** (derste sözlü, 02:06:01): En büyük asal sayı var mıdır?

> **Çözüm (derste verilmedi):** Yoktur. Öklid'in ispatı (olmayana ergi): Asalların sonlu sayıda olduğunu ve $p_1, p_2, \dots, p_k$ olduğunu varsayalım. $Q = p_1 p_2 \cdots p_k + 1$ sayısı bu asalların hiçbirine bölünmez (her birine bölümünden kalan 1'dir). O hâlde $Q$ ya kendisi asaldır ya da listede olmayan bir asal böleni vardır; her iki durumda da listenin tüm asalları içerdiği varsayımı çelişkiye düşer.

## Dersin Toparlaması

Bu derste yaklaşık değerlerin neden kaçınılmaz olduğu ve bir algoritmanın adım adım nasıl iyileştirildiği işlendi. Stirling formülü faktöriyele yaklaşık bir değer verir; kuvvet alma $\log_2 n$ adımda yapılabilirse büyük $n$ için çok büyük hız kazandırır. $\pi$ gibi sonsuz basamaklı sayılar bilgisayarda tutulamadığı için seriyle istenen duyarlılıkta yaklaşılır. $\pi$ ve $e^x$ örneklerinde ortak yöntem, önce problemi düz mantıkla doğru çözmek, sonra tekrar eden hesaplamaları (mod, $(-1)^i$, $x^i$, $i!$) bir önceki değeri kullanarak ortadan kaldırmaktı; $e^x$'te bu, karmaşıklığı $n^2$'den $n$'ye indirdi. Fibonacci örneği ise iyileştirmenin yalnız hız değil, bellek yönünde de yapılabileceğini gösterdi.

Dersin son bölümünde önermeler ele alındı: bir önerme çalışan örneklerle kanıtlanamaz, matematiksel ispat gerekir; yanlışlamak için ise tek bir karşı örnek yeter. Karşı örnek aramak için kaba kuvvet algoritmaları ($N^4$ gibi) kullanılabilir. İspatı da karşı örneği de olmayan önermelerin doğruluğu bilinmez. Kuvvetin $\log_2 n$ adımda hesaplanması ve Fibonacci sayısının $n$'den daha düşük karmaşıklıkla bulunması ileriki derslerde görülecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
