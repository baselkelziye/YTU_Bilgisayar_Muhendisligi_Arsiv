# Ders 12 Genişletilmiş Notu: Özyinelemeli Algoritmaların Analizi: Kuvvet Alma, Özyineleme Ağacı, Fibonacci ve Bağlantılı Bileşen Etiketleme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Rekürans bağıntısı ve geriye doğru yerine koyma
- 2. Kuvvet alma: iteratif çözümler
- 3. Kuvvet alma: özyinelemeli çözümler
- 4. Toplamsal terimin $n$'e bağlı olması
- 5. Özyineleme ağacıyla bölmeli bağıntılar
- 6. Azaltmalı bağıntılar ve üstel karmaşıklık
- 7. Fibonacci sayıları
- 8. Bağlantılı bileşen etiketleme
- Örnek Sorular
- Dersin Toparlaması

## 1. Rekürans bağıntısı ve geriye doğru yerine koyma

Önceki derste özyinelemeli (recursive) algoritmalar daha çok kod olarak incelenmişti. Bu derste odak, bu algoritmaların **analizi**dir.

İteratif bir algoritmanın çalışma zamanı $T(n)$, temel operasyonun kaç kez tekrarlandığına bakılarak doğrudan yazılabilir; sonuç $n^3 + 4n^2 - 5n + 8$ gibi kapalı bir ifadedir. Özyinelemeli bir algoritmada ise durum farklıdır. Örneğin faktöriyel için

$$T(n) = T(n-1) + 1$$

yazılır. Burada ne $T(n)$ ne de $T(n-1)$ bilinir; $T(n)$ kendisinin daha küçük bir girdideki değeri cinsinden tanımlanmıştır. Bu tür ifadeye **rekürans bağıntısı** (recurrence relation) denir. Çözmek için iki yöntem görülmüştü: **özyineleme ağacı** (recursion tree) ve **geriye doğru yerine koyma** (backward substitution).

Her özyinelemeli algoritmada bir **temel durum** (base case), yani sonlanma durumu bulunmalıdır. Faktöriyel için bu, $T(0)$ ya da $T(1)$'in tek bir işlem olmasıdır. Temel durum olmazsa algoritma sonsuza kadar kendini çağırır. Analiz de bu temel duruma ulaşana kadar sürer.

### 1.1 $T(n) = T(n-1) + 1$ çözümü

$n$ yerine $n-1$ yazılınca $T(n-1) = T(n-2) + 1$ olur ve yerine konur:

$$T(n) = T(n-2) + 1 + 1 = T(n-3) + 1 + 1 + 1 = \dots$$

Bir adımda $+1$, iki adımda $+2$, üç adımda $+3$ birikir. Genel olarak $T(n) = T(n-k) + k$. $k$'yı temel duruma ulaştıracak biçimde seçeriz: $k = n$ için

$$T(n) = T(0) + n = n + 1$$

çıkar. $T(0)$ bir birim kabul edildiği için algoritma yaklaşık $n$ işlem yapar.

### 1.2 Analiz sorularının biçimi

Özyinelemeli algoritma analizi iki biçimde karşımıza çıkar. Birincisinde rekürans bağıntısı doğrudan verilir ve çözülmesi istenir. İkincisinde bir sözde kod ya da kod verilir; önce koddan rekürans bağıntısı üretilir, sonra yerine koyma ya da ağaç ile çözülür. Dersin ilk bölümünde ikinci türden başlandı: aynı problem için birkaç kod yazıldı ve her birinin bağıntısı çıkarıldı.

## 2. Kuvvet alma: iteratif çözümler

Derste Dev-C++ ortamında $x^n$ hesaplayan fonksiyonlar yazıldı. `main` fonksiyonu sonucu şu satırla basıyordu (ekrandan, 00:15:00):

```c
printf("%d ^ %d = %d", 2, 10, kuvvet1(2, 10));
```

### 2.1 `kuvvet1`: düz döngü

```c
int kuvvet1(int x, int n){
    int i, r = 1;
    for(i=1;i<=n;i++){
        r = r * x;
    }
    return r;
}
```

(ekrandan, 00:20:00) Döngü 1'den $n$'e kadar ($n$ dahil) birer artar ve $n$ çarpma yapar. Temel operasyon çarpma alınırsa $T(n) = n$ olur: $n$ büyüdükçe çarpma sayısı doğrusal artar. Fonksiyonlar `main`'den sonra yazıldığı için prototiplerinin de yukarıya yazılması gerektiği hatırlatıldı.

### 2.2 `kuvvet2`: yarılayarak

Hoca önce şu gözlemi yaptı: $x^n$'i bulmak için $x^{n/2}$'yi bulup karesini almak yeter; $x^{n/2}$ için de $x^{n/4}$'ün karesi alınır. Ama $n$'in çift ya da tek olması durumu değiştirir. Çiftse karesi alınır; tekse önce bir çarpma ile "teklikten kurtulmak" gerekir. Ne kadar döneceği önceden belli olmadığı için `while` kullanıldı (ekrandan, 00:25:00):

```c
int kuvvet2(int x, int n){
    int r=1;
    while(n > 0){
        if(n % 2 == 0){
            x = x * x;
            n = n / 2;
        }
        else{
            r = r * x;
            n = n - 1;
        }
    }
    return r;
}
```

$x^{10}$ ile izlenirse: 10 çift olduğu için taban karesine çıkar (2 ise 4 olur) ve üs 5'e iner. 5 tek olduğu için sonuç tabanla çarpılır ve üs 4'e iner. Bu böyle sürer. Teorik olarak hemen her iteratif algoritma özyinelemeliye, her özyinelemeli algoritma da iteratife dönüştürülebilir.

**Analiz.** Üs sürekli yarılanarak sıfıra iner: $n, n/2, n/4, n/8, \dots$ $k$ iterasyondan sonra $n/2^k$ olur ve bu 1'e ulaşınca durur:

$$\frac{n}{2^k} = 1 \Rightarrow 2^k = n \Rightarrow k = \log_2 n$$

Yani $T(n) = \log n$; `kuvvet1`'e göre çok daha kısa sürede sonuca ulaşılır.

## 3. Kuvvet alma: özyinelemeli çözümler

### 3.1 `kuvvet3`: doğrusal özyineleme

```c
int kuvvet3(int x, int n){
    if(x!=0 && n==0)
        return 1;
    return x*kuvvet3(x,n-1);
}
```

(ekrandan, 00:25:00 ve 00:30:00) Temel durum: üs sıfırsa (taban sıfırdan farklı kabul edilerek) 1 döner. `if` doğruysa fonksiyon zaten `return` ile çıktığı için `else` yazmaya gerek yoktur.

**Analiz.** Bir karşılaştırma, bir `&&`, bir `return` ve bir çarpma, yani yaklaşık 4 temel operasyon vardır; sonra aynı algoritma $n-1$ için tekrar çalışır: $T(n) = 4 + T(n-1)$. Sabit 4 yerine 1 yazmak sonucu değiştirmez; bölüm 1.1'deki gibi $T(n) \approx n$ çıkar.

**Soru:** Bu çözümün zaman açısından faydası yok; başka bir zararı var mı? **Cevap:** Bellek. Fonksiyon kendini çağırdığı için her çağrıda yığın (stack) bellek kullanılır. Aslında yalnız özyinelemede değil, her fonksiyon çağrısında yığın kullanılır. Sonuçta zamandan kazanç olmadı, bellekten kayıp oldu.

### 3.2 `kuvvet4`: yarılayan ama iki kez çağıran özyineleme

İteratif `kuvvet2`'deki yarılama fikri özyinelemeye taşındı (ekrandan, 00:30:00 ve 00:45:00):

```c
int kuvvet4(int x, int n){
    if(x!=0 && n==0)
        return 1;
    else if(n % 2 == 0){
        return kuvvet4(x,n/2)*kuvvet4(x,n/2);
    }
    else{
        return x*kuvvet4(x,n/2)*kuvvet4(x,n/2);
    }
}
```

**Soru:** Tek üs durumunda ifadeye ne eklemek gerekir? **Cevap (bir öğrenci):** Başına `x*`. Örneğin $x^5$ için tamsayı bölmesiyle $5/2 = 2$ olduğundan $x \cdot x^2 \cdot x^2$ hesaplanır.

**$x^5$ için iz sürme** (ekrandan, 00:35:00). `f(x,5)` çağrılır; 5 tek olduğu için `x * f(x,2) * f(x,2)` hesaplanacaktır. İlk `f(x,2)` çağrılır; 2 çift olduğu için `f(x,1) * f(x,1)` gerekir. `f(x,1)` tek olduğu için `x * f(x,0) * f(x,0)` hesaplar; `f(x,0)` 1 döndürür, böylece `f(x,1)` $x$ döner. İkinci `f(x,1)` de aynı işleri tekrarlar ve `f(x,2)` = $x^2$ olur. Sonra ikinci `f(x,2)` çağrılır ve az önce yapılan işlemlerin aynısı tekrar yapılır. Sonunda $x \cdot x^2 \cdot x^2 = x^5$ elde edilir. Sorun açıktır: aynı fonksiyon aynı parametreyle iki kez çağrılıyor, aynı hesap tekrar tekrar yapılıyor ve çağrılar bir ağaç gibi dallanıyor.

**Analiz.** Her çağrıda birkaç karşılaştırma ve `return` var (1 birim). Özyinelemeli çağrılar ya çift kolundan ya tek kolundan yapılır, her durumda ikişer tane ve $n/2$ için:

$$T(n) = 2T(n/2) + 1$$

Derste bu bağıntı önce kabaca açıldı; bir öğrencinin sorusu üzerine adım adım yeniden çözüldü (ekrandan, 00:50:00):

$$T(n) = 2\left(2T(n/4) + 1\right) + 1 = 2^2 T(n/4) + 3$$

$$= 2\left(2\left(2T(n/8) + 1\right) + 1\right) + 1 = 2^3 T(n/8) + 7$$

$$= 2^k T\!\left(\frac{n}{2^k}\right) + 2^k - 1$$

$n/2^k = 1$ olana kadar iner: $n = 2^k$, iki tarafın logaritması alınınca $k = \log_2 n$. Yerine konunca

$$T(n) = 2^{\log_2 n} T(1) + 2^{\log_2 n} - 1 = n \cdot 1 + n - 1 \approx 2n$$

Sabit katsayı atıldığı için $T(n) \approx n$ olur. Yarılamaya rağmen kazanç yoktur; üstelik yığın kullanımı da kayıptır.

> **Ders sonrası not:** Hoca ilk çözümde (00:36-00:37) sabit terimleri $k$ olarak toplayıp $n + \log n$ sonucunu yazdı. Doğru toplam yukarıdaki gibi $2^k - 1$'dir ve sonuç $2n - 1$'dir; hoca bunu soru üzerine yaptığı ikinci çözümde (00:46-00:50) düzeltti. Her iki yolda da karmaşıklık $O(n)$'dir.

### 3.3 `kuvvet5`: sonucu saklayan özyineleme

İyileştirmenin yolu, bir kez yapılan hesabı tekrar yapmamak, yani bir değişkende saklamaktır. Böylece iki çarpandan biri, yani bağıntıdaki 2 katsayısı ortadan kalkar (ekrandan, 00:45:00):

```c
int kuvvet5(int x, int n){
    int r;
    if(x!=0 && n==0)
        return 1;
    r = kuvvet5(x,n/2);
    if(n % 2 == 0){
        return r*r;
    }
    else{
        return x*r*r;
    }
}
```

Derste ilk yazımda özyinelemeli çağrı yanlış fonksiyon adıyla (`kuvvet`) ve son satır `return` olmadan yazılmıştı; ikisi de düzeltildi (ekrandan, 00:40:00 ve 00:45:00).

**$x^5$ için yığınla iz sürme.** `f(x,5)` temel durum değildir; `r = f(x,2)` çağrılır. `f(x,2)` içinde `r = f(x,1)`, onun içinde `r = f(x,0)` çağrılır. `f(x,0)` 1 döndürür ve bu değer `f(x,1)`'deki `r`'ye kopyalanır. $n = 1$ tek olduğu için `x*1*1 = x` döner; `f(x,2)`'deki `r` artık $x$'tir. 2 çift olduğu için $x^2$ döner. `f(x,5)`'te `r` = $x^2$, 5 tek olduğu için $x \cdot x^2 \cdot x^2 = x^5$ döner. Hoca, bu tür kodu takip etmekte zorlanılırsa her çağrının yığın çerçevesini çizerek adım adım izlemeyi önerdi.

**Analiz.** Birkaç karşılaştırma, bir atama, bir `return` (5-6 işlem, 1 birim) ve tek bir özyinelemeli çağrı vardır:

$$T(n) = T(n/2) + 1 = T(n/4) + 2 = T(n/8) + 3 = \dots = T\!\left(\frac{n}{2^k}\right) + k$$

$n/2^k = 1 \Rightarrow k = \log_2 n$, dolayısıyla $T(n) = T(1) + \log_2 n \approx \log n$. Kazanç, bir kez hesaplanan değeri tekrar hesaplamamaktan gelir.

> **Ders sonrası not:** Hoca 00:44:41'de sonucu bir an "$n$" diye söyledi; hemen ardından bağıntının sonucunu $\log n$ olarak yazdı. Doğrusu $\log n$'dir.

**Soru:** Neden temel işlem sayısını 1 yazıyoruz, daha fazla işlem yok mu? **Cevap:** Var; karşılaştırmalar, `&&`, atama ve `return` sayılırsa 10 kadar işlem çıkabilir. Ama $T(n) = \log n + 10$'da $\log n$, $n$'e bağlı olduğu için büyüyen terimdir; 10 sabittir ve 1 olarak yazılabilir.

Derste beş fonksiyon da çalıştırıldı ve hepsi aynı sonucu verdi. Kodlar ajan tarafından tek dosyada `gcc -Wall` ile derlenip çalıştırıldı: beşi de $2^{10} = 1024$, `kuvvet5(3,5)` ise 243 verdi.

## 4. Toplamsal terimin $n$'e bağlı olması

Şimdiye kadarki bütün örneklerde bağıntıda $+1$ vardı. Hoca, bunun zorunlu olmadığını göstermek için bilerek "anlamsız" bir kuvvet fonksiyonu yazdı: fonksiyon kendini $n-1$ için çağırmadan önce `for (t = 1; t <= n; t++) u = u * t;` gibi $n$ kez dönen bir döngü çalıştırıyordu. Bu durumda her çağrıda $n$ işlem vardır:

$$T(n) = n + T(n-1)$$

İç içe iki döngü olsaydı $n^2$ gelirdi. Koddaki özyinelemeli çağrının ana değişkeni $n$'dir ve çağrı içinde $n$'e bağlı iterasyon görülürse bağıntıya o terim eklenir.

### 4.1 $T(n) = n + T(n-1)$ çözümü

(ekrandan, 00:55:00)

$$T(n) = n + T(n-1) = n + (n-1) + T(n-2) = n + (n-1) + (n-2) + T(n-3)$$

$$= n + (n-1) + \dots + (n-k) + T(n-k-1)$$

İçerinin sıfır olduğu durumu ararız: $n - k - 1 = 0 \Rightarrow k = n - 1$. Yerine konunca

$$T(n) = n + (n-1) + (n-2) + \dots + 1 + T(0) = \frac{n(n+1)}{2} + 1$$

$T(0)$ 1 birim alındı. Karmaşıklık $n^2$'dir: kod $n$ kez küçülür, birinci adımda $n$, ikincide $n-1$, üçüncüde $n-2$ işlem yapar. Bu bağıntıyı sağlayan gerçek algoritmalar da vardır.

## 5. Özyineleme ağacıyla bölmeli bağıntılar

Bu bölümde ders notlarındaki çözümlü örnekler üzerinden gidildi. Bu örnekler hem özyineleme ağacıyla hem geriye doğru yerine koyma ile çözülebilir; ağaç, maliyetleri görmeyi kolaylaştırır.

### 5.1 $T(n) = 2T(n/4) + n$

Kodda fonksiyon kendini iki kez $n/4$ için çağırıyor ve her çağrıda $n$'e bağlı $n$ tane işlem yapıyor demektir. İki çağrının çarpma ile birleştirilmesi şart değildir; önemli olan kodda iki çağrı olmasıdır.

Ağaç (ekrandan, 01:00:00):

| Seviye | Düğüm sayısı | Düğüm maliyeti | Seviye toplamı |
|---|---|---|---|
| 0 | 1 | $n$ | $n$ |
| 1 | 2 | $n/4$ | $n/2$ |
| 2 | 4 | $n/16$ | $n/4$ |
| 3 | 8 | $n/64$ | $n/8$ |
| $h$ | $2^h$ | 1 | |

Ağaç $n/4^h = 1$ olana kadar derinleşir: $h = \log_4 n$. Toplam:

$$T(n) = n + \frac{n}{2} + \frac{n}{4} + \frac{n}{8} + \dots = n\sum_{i=0}^{\log_4 n}\left(\frac{1}{2}\right)^i$$

Slayttaki çözüm geometrik seri formülüyle devam eder:

$$T(n) = n\,\frac{1 - (1/2)^{\log_4 n + 1}}{1/2} = 2n\left(1 - \frac{2^{-\log_4 n}}{2}\right) = 2n\left(1 - \frac{1}{2\sqrt{n}}\right) = 2n - \sqrt{n} = O(n)$$

> **Ders sonrası not:** Slayttaki ara adımda $2^{-\log_4 n} = n^{-\log_4 2}$ ifadesi $n^{-2}$ diye yazılmış. $\log_4 2 = 1/2$ olduğundan doğrusu $n^{-1/2} = 1/\sqrt{n}$'dir; slaydın sonraki adımı ($\frac{1}{2\sqrt{n}}$) ve sonucu ($2n - \sqrt{n}$) buna göre doğrudur. Sonuç python ile $n = 4^5$ ve $n = 4^8$ için doğrulandı.

Hoca bu sonucu bir pasta benzetmesiyle açıkladı: elimizde bütün bir pasta ($n$) var. Ona önce yarısını, sonra çeyreğini, sonra onun yarısını ekliyoruz. Bu sonsuza kadar sürerse bir pasta daha elde ederiz, toplam iki pasta olur. $2n$'deki katsayı atıldığı için karmaşıklık $n$'dir. $2n$'den eksik kalan $\sqrt{n}$ düşük dereceli terim olduğu için önemsizdir.

### 5.2 $T(n) = 8T(n/2) + n$

Bu kez kod kendini 8 kez, yarı boyutla çağırıyor ve her çağrıda $n$ işlem var. Kökte $n$; birinci seviyede 8 tane $n/2$, yani $4n$; ikinci seviyede 64 tane $n/4$, yani $16n$. Seviye toplamları $4^0 n, 4^1 n, 4^2 n, \dots$ biçiminde büyür. Ağaç $n/2^h = 1$, yani $h = \log_2 n$ seviyeye iner (ekrandan, 01:05:00):

$$T(n) = n\sum_{i=0}^{\log_2 n} 4^i = n\,\frac{4^{\log_2 n + 1} - 1}{4 - 1} = \frac{n}{3}\left(4 \cdot 4^{\log_2 n} - 1\right)$$

$4^{\log_2 n} = n^{\log_2 4} = n^2$ olduğundan

$$T(n) = \frac{n}{3}\left(4n^2 - 1\right) = O(n^3)$$

Bir önceki örnekten farkı, seri oranının 1'den küçük değil büyük olmasıdır: terimler katlanarak artar.

### 5.3 $T(n) = 8T(n/2) + n^2$

Yine 8 çağrı var ama her çağrıda $n^2$ işlem yapılıyor. Kökte $n^2$; 8 tane $(n/2)^2$, yani $2n^2$; 64 tane $(n/4)^2$, yani $4n^2$; 512 tane $(n/8)^2$, yani $8n^2$ (ekrandan, 01:05:00):

$$T(n) = n^2(1 + 2 + 4 + 8 + \dots) = n^2\sum_{i=0}^{\log_2 n} 2^i = n^2\left(2 \cdot 2^{\log_2 n} - 1\right) = n^2(2n - 1) = O(n^3)$$

### 5.4 $T(n) = 4T(n/3) + 1$ ve $T(n) = 4T(n/3) + n$

Burada girdi 2'ye değil 3'e bölünüyor ve fonksiyon 4 kez çağrılıyor. Ağaç $n/3^h = 1$ olana kadar iner: $h = \log_3 n$. Sabit maliyetli durumda ($+1$) hoca sonucun $n^{\log_3 4}$ olduğunu söyledi.

$+n$ durumunda seviye toplamları $n, 4 \cdot \frac{n}{3}, 16 \cdot \frac{n}{9}, \dots$ olur; $n$ parantezine alınınca $(4/3)^i$ terimleri kalır (ekrandan, 01:10:00):

$$T(n) = n\sum_{i=0}^{\log_3 n}\left(\frac{4}{3}\right)^i$$

$$\sum_{i=0}^{\log_3 n}\left(\frac{4}{3}\right)^i = \frac{(4/3)^{\log_3 n + 1} - 1}{4/3 - 1} = 4\left(\frac{4}{3}\right)^{\log_3 n} - 3 = 4n^{\log_3 (4/3)} - 3 = 4n^{\log_3 4 - 1} - 3$$

$$T(n) = n\left(4n^{\log_3 4 - 1} - 3\right) = 4n^{\log_3 4} - 3n = O(n^{\log_3 4})$$

$\log_3 4 \approx 1.26$'dır.

Ayrıca 9 çağrılı ve $n/3$ boyutlu bir örnekte ağaç yine $\log_3 n$ derinleşir ve sonucun $n^2$'ye gittiği söylendi. <!-- BELİRSİZ: 9 çağrılı örneğin toplamsal terimi altyazıdan anlaşılmıyor; slaytın o kısmı karelerde görünmedi --> Hoca birbirine çok benzeyen bu örneklerin bir kısmını çalışma sorusu olarak bıraktı.

### 5.5 Genel yöntem

Bütün örneklerde izlenen yol aynıdır:

- Ağacın nasıl derinleştiği belirlenir: yarılanarak, dörde ya da üçe bölünerek (divide), veya birer ikişer azalarak (decrease).
- Ağaç yüksekliği $h$, girdi temel duruma ($T(1)$ ya da $T(0)$) ulaşınca bulunur.
- Her seviyenin toplam maliyeti yazılır.
- Seviyeler toplanır; bu genelde sonlu bir geometrik seridir: $\sum_{i=0}^{h} r^i = \frac{r^{h+1} - 1}{r - 1}$.

> **Hocanın vurgusu:** Bu örneklerin tekrar edilmesi önemli; bu konudan mutlaka soru gelecek. Ağacın derinliği ve her seviyedeki toplam maliyet doğru bulunmalı.

## 6. Azaltmalı bağıntılar ve üstel karmaşıklık

### 6.1 $T(n) = 2T(n-1) + 1$: yerine koyma

$T(n) = T(n-1) + 1$'in $n$ verdiği görülmüştü. Peki fonksiyon kendini iki kez $n-1$ için çağırırsa? Derste yerine koyma ile açıldı (ekrandan, 01:20:00):

$$T(n) = 2T(n-1) + 1 = 2\left(2T(n-2) + 1\right) + 1 = 2^2 T(n-2) + 3$$

$$= 2^3 T(n-3) + 7 = \dots = 2^k T(n-k) + (2^k - 1)$$

İçerinin sıfır olduğu yerde $k = n$ olur ve $T(0) = 1$ alınırsa baskın terim $2^n$'dir. $n = 5$ için yaklaşık 32 işlem demektir.

> **Ders sonrası not:** Hoca derste sabit terimleri toplarken 2, 6 gibi değerler yazıp sonucu $2^n + 2n - 2$ olarak verdi ve "ne olduğu önemli değil" dedi. Doğrusu: sabit terimler $1 + 2 + 4 + \dots + 2^{k-1} = 2^k - 1$ toplanır ve $T(n) = 2^n T(0) + 2^n - 1 = 2^{n+1} - 1$ olur (python ile $n = 0..5$ için doğrulandı). Karmaşıklık her iki durumda da $O(2^n)$'dir.

Bu tür algoritmalar permütasyon, kombinasyon ve optimizasyon içeren kombinatoryal problemlerde görülür. Karmaşıklık $n^2$, $n^3$ gibi polinom değil, $2^n$ mertebesindedir.

### 6.2 Özyineleme ağacıyla aynı bağıntı

(ekrandan, 01:10:00 ve 01:25:00) Kök 1 birim işlem yapar ve iki tane $T(n-1)$ çağırır; onlar ikişer tane 1 birim yapar ve dört tane $T(n-2)$ çağırır:

| Seviye | Düğüm sayısı | Seviye toplamı |
|---|---|---|
| 0 | 1 | 1 |
| 1 | 2 | 2 |
| 2 | 4 | 4 |
| 3 | 8 | 8 |
| $h$ | $2^h$ | $2^h$ |

Ağaç $n, n-1, n-2, \dots$ diye iner ve $n - h = 0$, yani $h = n$ seviyede biter:

$$T(n) = 1 + 2 + 4 + 8 + 16 + \dots = \sum_{i=0}^{n} 2^i = \frac{2^{n+1} - 1}{2 - 1} = O(2^n)$$

Slaytta "çok fazla" notu düşülmüştü. Girdi bölünerek değil birer ikişer azalarak küçülüyor ve fonksiyon kendini birden çok kez çağırıyorsa üstel algoritma çıkar. Üç çağrı olsaydı ($3T(n-1) + 1$) karmaşıklık $3^n$ olurdu.

### 6.3 Bu bağıntıyı üreten kod

Hoca bağıntıya uyan bir kod "uydurdu" (ekrandan, 01:35:00):

```c
int f(int n){ // T(n)= 2*T(n-1) + 1
    if(n==0)
        return 1;
    return f(n-1)+f(n-1);
}
```

`f(3)` çağrılınca `f(2)`, o da `+` işlemine geçmeden `f(1)`'i, o da `f(0)`'ı çağırır. `f(0)` 1 döndürür; sonra ikinci `f(0)` çağrılır, `f(1)` biter; ardından ikinci `f(1)` çağrılır. Çağrılar ikili bir ağaç gibi dallanır. `f(10)` çalıştırıldığında 1024 çıktı: her seviyede iki eşit değer toplandığı için $1+1=2$, $2+2=4$, ... diye $2^{10}$ hesaplanır. `f(3)` 8 verir.

`+` yerine `*` yazılınca sonuç 1 çıktı: azala azala `f(0)`'a inilir, oradan 1 döner ve 1'lerin çarpımı hep 1'dir. Üçüncü bir `+f(n-1)` eklenince üç kollu ağaç oluşur ve $3^n$ maliyet çıkar (ekrandan, 01:35:00).

Bağıntıdaki $+1$ yerine $+n$ olması için fonksiyonun içine, çağrılardan önce $n$ kez dönen bir `for` döngüsü koymak yeterlidir.

Kodlar ajan tarafından `gcc -Wall` ile derlenip çalıştırıldı: toplamalı sürümde `f(10)` = 1024 ve `f(3)` = 8, çarpmalı sürümde `f(3)` = 1, üç çağrılı toplamalı sürümde `f(3)` = 27.

### 6.4 Örnek: 0-1 şifresi

$n$ uzunluğunda, yalnız 0 ve 1'lerden oluşan bir şifre en kötü durumda kaç denemede bulunur? Her konumda 2 seçenek vardır, toplam $2^n$ olası şifre vardır. Bu tür deneme algoritmalarının karmaşıklığı da $2^n$ mertebesindedir.

## 7. Fibonacci sayıları

### 7.1 Özyinelemeli Fibonacci

Fibonacci dizisi 0 ve 1 ile başlar ve her terim önceki ikisinin toplamıdır: 0, 1, 1, 2, 3, 5, ... $n$. terimi bulmak için önce $(n-1)$. ve $(n-2)$. terimler hesaplanıp toplanır. Derste yazılan kod (ekrandan, 01:35:00):

```c
int fib(int n){
    if(n==0)
        return 0;
    else if(n==1)
        return 1;
    return fib(n-1)+fib(n-2);
}
```

```c
printf("fib(%d) = %d\n", 3, fib(3)); // 0 1 1 2 3 5
printf("fib(%d) = %d\n", 5, fib(5)); // 0 1 1 2 3 5
```

Çıktılar `fib(3) = 2` ve `fib(5) = 5`'tir (ajan tarafından derlenip doğrulandı).

**Analiz.** Bağıntı $T(n) = T(n-1) + T(n-2) + 1$'dir; $+1$ karşılaştırmaların sabit maliyetidir. Önceki örnekten farkı çağrıların özdeş olmamasıdır: biri $n-1$, diğeri $n-2$ ile çağırır. Bu yüzden özyineleme ağacı ya da yerine koyma ile doğrudan çözmek pek mümkün değildir. Böyle bağıntılar karakteristik denklem yöntemiyle çözülür; hoca bunun ayrık matematik dersinde görüleceğini, işaretler ve sistemler ile algoritma derslerinde de karşılaşılacağını söyledi.

En kötü durum düşünülerek iki çağrı da $n-1$ kabul edilirse $T(n) \le 2T(n-1) + 1$ ve karmaşıklık $O(2^n)$ olur. Gerçek çözüm $\left(\frac{1+\sqrt{5}}{2}\right)^n$ mertebesindedir.

**Soru:** Bu sayı size bir şey hatırlatıyor mu? **Cevap (bir öğrenci):** Altın oran. $\frac{1+\sqrt{5}}{2} \approx 1.618$ (ekrandan, 01:40:00).

Slayttaki açıklama: değer $2^n$'den küçüktür, çünkü bazı özyineleme kolları daha önce biter; ağaç dengesizdir, bir taraf birer, öbür taraf ikişer iner ve hepsi aynı seviyede değildir.

> **Ders sonrası not:** Hoca 01:38'de tabanı kabaca "$(1+2)/2 = 1.5$" diye yaklaşık hesapladı. Kesin değer $\frac{1+\sqrt{5}}{2} \approx 1.618$'dir; slayttaki değer de budur.

### 7.2 İteratif Fibonacci

İki değişkenle başlanır: `x = 0`, `y = 1`. Döngüde `t = x + y; x = y; y = t;` işlemleri $n$ kez tekrarlanır. Karmaşıklık $O(n)$'dir. Slayttaki yorumla: Fibonacci önceden $O(n)$ ile hesaplanabiliyordu; `fib(n)=fib(n-1)+fib(n-2)` biçiminde özyinelemeli tanımlayınca çok daha kötü oldu. Bu örnek daha çok eğitim ve analiz amacıyla anlatılır.

### 7.3 Matris kuvvetiyle Fibonacci

**Soru (slayt):** Fibonacci($n$)'i $O(n)$'den daha iyi bulabilir miyiz? Bunun için $2 \times 2$'lik bir matris kullanılır (ekrandan, 01:40:00):

$$F = \begin{bmatrix}1 & 1\\ 1 & 0\end{bmatrix}, \quad F^2 = \begin{bmatrix}2 & 1\\ 1 & 1\end{bmatrix}, \quad F^3 = \begin{bmatrix}3 & 2\\ 2 & 1\end{bmatrix}, \quad F^4 = \begin{bmatrix}5 & 3\\ 3 & 2\end{bmatrix}, \quad F^5 = \begin{bmatrix}8 & 5\\ 5 & 3\end{bmatrix}$$

Her kuvvet bir öncekinin $F$ ile çarpımıdır. Matrisin elemanları ardışık Fibonacci sayılarıdır: sağ üstteki ve sol alttaki eleman $n$. sayı, sağ alttaki $(n-1)$. sayı, sol üstteki $(n+1)$. sayıdır. Bu, $F_{n+1} = F_n + F_{n-1}$ bağıntısının yalnız bir değişken dönüşümüdür. Matrisi saklamak zorunlu değildir; dört değişken (sırası önemli olmak üzere) ve dört yedek değişkenle de yapılabilir.

Kuvvet alma $n$ kez çarpma ile yapılırsa karmaşıklık yine $O(n)$ olur. Ama bölüm 3.3'te bir sayının kuvveti $\log_2 n$'de bulunmuştu; aynı yöntem matrise uygulanabilir. Tek fark, çarpılan şeyin sayı değil $2 \times 2$'lik matris olmasıdır. İki $2 \times 2$ matrisin çarpımı 8 çarpma ve 4 toplama, toplam 12 temel işlemdir ve $n$'e bağlı değildir, yani sabittir. Dolayısıyla $F^n$, ve onunla $n$. Fibonacci sayısı, $O(\log n)$'de bulunur.

Özet olarak $n$. Fibonacci sayısı için:

| Yöntem | Karmaşıklık |
|---|---|
| Özyinelemeli tanım | $O(2^n)$ (tam olarak $\approx 1.618^n$) |
| İteratif döngü | $O(n)$ |
| Matris kuvveti (yarılayarak) | $O(\log n)$ |

## 8. Bağlantılı bileşen etiketleme

### 8.1 Problem

Önceki derste kavramı tanıtılan **bağlantılı bileşen etiketleme** (connected component labeling) bir görüntüdeki bağlı bölgeleri bulur. Girdi 0 ve 1'lerden oluşan bir matristir: 0 siyah (arka plan, bir şey ifade etmez), 1 beyaz (nesne ya da veri). Örneğin bir röntgen ya da tomografi görüntüsünde sıkıntılı bir bölge, bir kitle olup olmadığına bakmak gibi görüntü işleme problemlerinde çok kullanılır.

Matris taranır; etiketlenmemiş bir 1 görülünce yeni bir etiket numarası verilir ve ona bağlı bütün 1'ler aynı etiketi alır. İki pikselin bağlı sayılması komşuluk tanımına bağlıdır: **4 komşuluk** (üst, alt, sağ, sol) ya da **8 komşuluk** (çaprazlar dahil).

Ders notundaki örnek (ekrandan, 01:45:00):

Girdi matrisi ve 4 komşulukla etiketlenmiş çıktı (4 bileşen):

```text
Girdi              Etiketler
0 0 0 0 0 0 0      0 0 0 0 0 0 0
1 0 0 0 1 1 1      1 0 0 0 2 2 2
1 1 1 0 0 1 0      1 1 1 0 0 2 0
1 1 0 0 0 1 0      1 1 0 0 0 2 0
0 0 0 1 0 1 0      0 0 0 3 0 2 0
0 0 1 1 0 0 0      0 0 3 3 0 0 0
0 0 0 0 0 1 1      0 0 0 0 0 4 4
```

Hoca, tarama sırasında bir 1 bulununca önce aşağısına, sonra sağına, yukarısına, soluna bakılarak bağlı piksellerin aynı etiketle işaretlendiğini tahta üzerinde gösterdi.

### 8.2 Derinlemesine arama ile özyinelemeli çözüm

Bu iş için farklı teknikler vardır; bunlardan biri arama algoritmalarıdır. Bir 1 bulunduktan sonra komşusuna, sonra onun komşusuna gidilerek derinlemesine yayılmak **derinlemesine arama** (depth-first search, DFS) diye adlandırılır. Önce bütün komşulara bakıp sonra ilerlemek ise genişlemesine aramadır. Burada DFS seçildi, çünkü doğal olarak özyinelemeli çağrılarla yazılır. Hoca bunu daha önceki dört yönde hareket eden robot örneğine benzetti; orada hareket rastgeleydi, burada sistematiktir.

Derste hazır bir kod incelendi (ekrandan, 01:55:00 ve 02:00:00):

```c
void dfs(int x, int y, int current_label, int m[][10], int row_count, int col_count, int label[][10]) {
    int direction;
    // direction vectors
    int dx[] = {+1, 0, -1, 0};
    int dy[] = {0, +1,  0, -1};
    //      down, right, up, left

    if (x < 0 || x == row_count) return; // out of bounds
    if (y < 0 || y == col_count) return; // out of bounds
    if (label[x][y] || !m[x][y]) return; // already labeled or not marked with 1 in m

    // mark the current cell
    label[x][y] = current_label;
    // recursively mark the neighbors
    for (direction = 0; direction < 4; ++direction)
        dfs(x + dx[direction], y + dy[direction], current_label, m, row_count, col_count, label);
}
```

Parametreler: bulunulan koordinatlar `x`, `y`; o ana kadarki etiket `current_label`; girdi matrisi `m`; satır ve sütun sayıları; etiketlerin saklandığı `label` matrisi. Fonksiyon önce matrisin sınırları dışına çıkılıp çıkılmadığına bakar; çıkıldıysa hiçbir şey yapmadan döner. Hücre zaten etiketliyse ya da girdide 0 ise yine döner. Değilse hücreyi etiketler ve dört yön için kendini çağırır. Yön 0 aşağı, 1 sağ, 2 yukarı, 3 sol demektir; böylece önce gidilebildiği kadar aşağı gidilir.

Girdi matrisi kodda $8 \times 10$'luktu; kullanıcıdan bir görüntü okunarak da verilebilir. Etiket matrisi aynı boyutta ve `static` tanımlanır; bunun nedeni bütün etiketlerin başlangıçta sıfır olmasıdır. `main`, bütün satır ve sütunları dolaşır ve etiketlenmemiş her 1 için yeni etiketle `dfs` çağırır.

Döngü yalnız kodu kısaltmak içindir. Aynı iş dört ayrı satırla da yazılabilir:

```c
dfs(x+1, y, current_label, m, row_count, col_count, label);
dfs(x, y+1, current_label, m, row_count, col_count, label);
dfs(x-1, y, current_label, m, row_count, col_count, label);
dfs(x, y-1, current_label, m, row_count, col_count, label);
```

Hoca bu dört satırı yazıp çalıştırdı ve aynı sonucun çıktığını gösterdi. Çalıştırılan kodun 4 komşuluk çıktısında toplam 6 bağlantılı bileşen bulundu. <!-- BELİRSİZ: koddaki 8x10 girdi matrisinin değerleri karelerde okunamadı; 6 ve 4 bileşen sonuçları altyazıdan alındı -->

### 8.3 8 komşuluk

**Soru:** 8 komşuluk kullanılsa bileşen sayısı kaç olur? Bir öğrenci "sekiz" dedi; hoca sorunun karmaşıklık değil parça sayısı olduğunu hatırlattı. **Cevap:** Çalıştırılan kodun çıktısında 4 ve 5 numaralı bölgeler çapraz komşulukla birleşir, 6 numaralı bölge de bunlara bağlanır; toplam 4 bileşen kalır.

8 komşuluk için dört çapraz yön eklenir. Hoca bunları ezbere değil bir piksel çizerek belirlemeyi önerdi: $(x, y)$ pikselinin çaprazları $(x+1, y+1)$, $(x+1, y-1)$, $(x-1, y+1)$, $(x-1, y-1)$'dir. Çalıştırınca 4 bileşen bulundu. Ardından iki bölge arasındaki bir 0 hücresi 1 yapıldı; tekrar çalıştırınca o bölgelerin birleştiği görüldü. Daha kompakt yazım için yön dizileri 8 elemanlı yapılır ve döngü 8'e kadar döner; kodun geri kalanı aynıdır.

Kodun 7x7 ders notu matrisine uyarlanmış hali ajan tarafından `gcc -Wall` ile derlenip çalıştırıldı; 4 ve 8 komşulukta 4'er bileşen ve yukarıdaki etiket matrisi elde edildi.

### 8.4 Neden `return` ile sonuç döndürülmüyor?

**Soru:** Fonksiyonda sonuç `return` ile döndürülmüyor; etiketler nasıl çağırana ulaşıyor? **Cevap (bir öğrenci, hoca onayladı):** Diziler ve matrisler fonksiyona adresleriyle iletilir. Kodda görünür bir pointer olmasa da gizli bir pointer vardır: başlangıçta tamamen sıfır olan `label` matrisi, fonksiyon içinde doldurulmuş haliyle çağırana döner.

### 8.5 Karmaşıklık

Hocanın kaba analizi: fonksiyon kendini 4 kez çağırır ve çağrı dışında yalnız sabit sayıda karşılaştırma ve atama vardır (1 birim). Bağıntıyı $T(n) = 4T(n-1) + 1$ diye yazınca seviyeler $1, 4, 16, \dots, 4^i$ olur ve $i = n$'e kadar inince $4^n$ çıkar. **Soru:** 8 komşulukta ne olur? **Cevap (bir öğrenci):** $8^n$. Hoca bu durumu "bayağı sıkıntılı" diye niteledi ve programın 8 komşulukta bilgisayarı yorduğunu belirtti.

> **Ek bilgi (derste anlatılmadı):** Bu üstel bağıntı kaba bir üst sınırdır. Koddaki `label[x][y]` denetimi sayesinde her hücre en fazla bir kez etiketlenir ve her hücreden en fazla 4 (ya da 8) çağrı yapılır. Bu yüzden toplam çağrı sayısı hücre sayısıyla orantılıdır; algoritma $R \times C$'lik bir matriste büyük olasılıkla $O(R \cdot C)$ zamanda çalışır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:26:34): `kuvvet3`'ün iteratif sürüme göre zamandan bir faydası yok. Başka bir zararı var mı?

> **Çözüm:** Evet, bellek. Her özyinelemeli çağrı yığında yeni bir çerçeve açar; $n$ derinliğinde çağrı $n$ çerçeve demektir. İteratif sürüm sabit bellek kullanır.

**Soru 2** (derste sözlü, 00:30:31): `kuvvet4`'te üs tek olduğunda `return` ifadesine ne eklenmelidir?

> **Çözüm:** Başına `x*` eklenir: `return x*kuvvet4(x,n/2)*kuvvet4(x,n/2);`. Tamsayı bölmesinde $5/2 = 2$ olduğundan $x^5 = x \cdot x^2 \cdot x^2$ olur.

**Soru 3** (ekrandan, 01:00:00): $T(n) = 8T(n/2) + n$ için özyineleme ağacını çiziniz.

> **Çözüm:** Seviyeler $n, 8 \cdot \frac{n}{2} = 4n, 64 \cdot \frac{n}{4} = 16n, \dots$; $h = \log_2 n$. $T(n) = n\sum_{i=0}^{\log_2 n} 4^i = \frac{n}{3}(4n^2 - 1) = O(n^3)$ (ekrandan, 01:05:00).

**Soru 4** (ekrandan, 01:05:00): $T(n) = 8T(n/2) + n^2$ için özyineleme ağacını çiziniz.

> **Çözüm:** Seviyeler $n^2, 8(n/2)^2 = 2n^2, 64(n/4)^2 = 4n^2, \dots$; $h = \log_2 n$. $T(n) = n^2\sum_{i=0}^{\log_2 n} 2^i = n^2(2n - 1) = O(n^3)$.

**Soru 5** (ekrandan, 01:10:00): $T(n) = 2T(n-1) + 1$ için özyineleme ağacını çiziniz.

> **Çözüm:** $i$. seviyede $2^i$ tane 1; $n - h = 0 \Rightarrow h = n$. $T(n) = \sum_{i=0}^{n} 2^i = 2^{n+1} - 1 = O(2^n)$.

**Soru 6** (derste sözlü, 01:22:25): $n$ elemanlı, yalnız 0 ve 1'lerden oluşan bir şifre en kötü ihtimalle kaç denemede bulunur?

> **Çözüm:** Her konum için 2 seçenek vardır; $2^n$ deneme.

**Soru 7** (derste sözlü, 01:25:38): $T(n) = 3T(n-1) + 1$ olsaydı karmaşıklık ne olurdu?

> **Çözüm:** $3^n$. Ağaçta $i$. seviyede $3^i$ düğüm vardır ve $\sum_{i=0}^{n} 3^i = \frac{3^{n+1} - 1}{2}$.

**Soru 8** (derste sözlü, 01:27:37): `f(n)` kodunda bağıntıdaki $+1$ yerine $+n$ olması için kodda nasıl bir değişiklik yapılmalıdır?

> **Çözüm:** Özyinelemeli çağrılardan önce $n$ kez dönen bir `for` döngüsü eklenir; her çağrı $n$ işlem yapar ve $T(n) = 2T(n-1) + n$ olur.

**Soru 9** (derste sözlü, 01:29:24 ve 01:30:28): `return f(n-1)+f(n-1);` için `f(10)` neden 1024 verir? Toplama yerine çarpma yazılınca neden 1 çıkar?

> **Çözüm:** Toplamada her seviyede iki eşit değer toplanır: $f(0) = 1$, $f(1) = 2$, $f(2) = 4$, ..., $f(10) = 2^{10} = 1024$. Çarpmada $f(0) = 1$ ve $1 \cdot 1 = 1$ olduğundan bütün değerler 1 kalır.

**Soru 10** (ekrandan, 01:40:00): Fibonacci($n$)'i $O(n)$'den daha iyi bulabilir miyiz?

> **Çözüm:** Evet. $F = \begin{bmatrix}1 & 1\\ 1 & 0\end{bmatrix}$ matrisinin $n$. kuvvetinin elemanları Fibonacci sayılarıdır. Kuvvet yarılayarak (`kuvvet5` mantığıyla) alınırsa $\log n$ matris çarpımı yeter; her çarpım sabit 12 işlemdir. Sonuç $O(\log n)$.

**Soru 11** (derste sözlü, 01:44:10): Bir Fibonacci sayısının hesabında en iyi ihtimalle karmaşıklık nedir?

> **Çözüm:** Matris kuvvetiyle $O(\log n)$.

**Soru 12** (derste sözlü, 02:02:33): Ders örneğinde 8 komşuluk kullanılsa bağlantılı bileşen sayısı kaç olur?

> **Çözüm:** Koddaki matriste 4 komşulukla bulunan 6 bölgeden 4, 5 ve 6 numaralılar çapraz bağlantılarla birleşir; 4 bileşen kalır.

**Soru 13** (derste sözlü, 02:07:15): `dfs` fonksiyonu etiketleri `return` ile döndürmediği halde sonuç çağırana nasıl ulaşır?

> **Çözüm:** `label` matrisi fonksiyona adresiyle iletilir; fonksiyon içindeki değişiklikler doğrudan çağırandaki matrise yazılır.

## Dersin Toparlaması

Bu derste özyinelemeli algoritmaların analizi işlendi. Kuvvet alma problemi üzerinden aynı işin farklı yazımlarının çok farklı karmaşıklıklar verdiği görüldü: düz döngü ve doğrusal özyineleme $n$, yarılayan iteratif çözüm $\log n$, aynı alt problemi iki kez çağıran özyineleme yine $n$, alt sonucu saklayan özyineleme ise $\log n$. Ana ders, bir kez hesaplanan değeri tekrar hesaplamamak ve özyinelemenin yığın belleği maliyetini göz ardı etmemektir. Ardından rekürans bağıntılarının geriye doğru yerine koyma ve özyineleme ağacıyla çözümü çalışıldı. Bölmeli bağıntılarda ağaç yüksekliği logaritmik, seviye toplamları geometrik seri oldu; azaltmalı ve çok kollu bağıntılarda ise üstel karmaşıklık ortaya çıktı.

Fibonacci sayıları üç yolla karşılaştırıldı: özyinelemeli tanım üstel ($\approx 1.618^n$), iteratif çözüm $O(n)$, matris kuvveti $O(\log n)$. Son olarak bağlantılı bileşen etiketleme problemi derinlemesine aramayla özyinelemeli çözüldü; 4 ve 8 komşuluk farkı ve dizilerin fonksiyona adresle iletilmesi gösterildi. Hoca ağaç derinliğinin ve seviye maliyetlerinin bulunmasını çalışılması gereken temel beceri olarak gösterdi ve slaytlardaki bazı örnekleri çalışma sorusu olarak bıraktı. Labirent örneğinin karakter dizileri konusu işlenirken ele alınacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
