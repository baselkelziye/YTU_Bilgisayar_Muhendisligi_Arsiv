# Ders 26 Genişletilmiş Notu: Kumarbazın İkilemi Simülasyonu, Matris Çarpımı, External Merge Sort ve Sezgisel Algoritmalar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kumarbazın ikilemi: oyunun tanımı
- 2. Tek bir oyunun algoritması
- 3. Oyunun seyrini saklamak ve çizdirmek
- 4. Mutlu sonla bitme olasılığını simülasyonla tahmin etmek
- 5. Simülasyon sonuçları ve kumarbazın ikilemi
- 6. Matris çarpımı algoritması ve karmaşıklığı
- 7. Matris zinciri çarpımında sıranın önemi
- 8. RAM'e sığmayan diziyi sıralamak: external merge sort
- 9. Çok karmaşık problemler ve sezgisel algoritmalar
- Örnek Sorular
- Dersin Toparlaması

## 1. Kumarbazın ikilemi: oyunun tanımı

Dersin ilk konusu "gambler's dilemma", yani kumarbazın ikilemi olarak bilinen kavramdır. Amaç, basit bir şans oyununda kumarbazın evine mutlu dönme olasılığını hesaplamaktır. Bunun için önce oyunun bir simülasyonu kurulacak, sonra bu simülasyon olasılığı tahmin etmek için kullanılacaktır.

Oyun şöyledir (ekrandan, 00:35:00):

- Kumarbaz oyuna elinde $N$ lirayla girer.
- Her turda $P$ olasılıkla 1 lira kazanır, $1-P$ olasılıkla 1 lira kaybeder.
- Parası $N + M$ liraya ulaşırsa sevinerek (mutlu), 0 liraya düşerse üzülerek oyundan çıkar. Başka bir bitiş durumu yoktur.
- $N$ ve $M$ dışarıdan, kullanıcıdan alınır.

Hoca oyunun nasıl dallandığını tahtada bir ağaçla gösterir. Başlangıçta 10 lira varsa ilk turda para ya 11 ya da 9 olur. İkinci turda 11'den 12'ye çıkılabilir ya da 10'a inilebilir; 9'dan 10'a çıkılabilir ya da 8'e inilebilir. Üçüncü turda 13, 11, 9, 7 gibi değerler ortaya çıkar ve bu böyle sürer. $M = 5$ seçilirse bir noktada para 15 lira olur ve kumarbaz oyundan çıkar; ya da 0 lira kalır ve yine oyundan çıkar.

## 2. Tek bir oyunun algoritması

Hoca öğrencilerden, oyuncu 0 ya da $N+M$ liraya ulaşana kadar oyunu oynatan bir algoritma (akış diyagramı) tasarlamalarını ister. Bunun için 0 ile 1 arasında düzgün dağılımlı (uniform: bütün değerlerin gelme olasılığı eşit) sayı üreten bir rastgele sayı üretecinin olduğu varsayılır. Kaç tur oynanacağı baştan belli olmadığı için nasıl bir döngü kurulacağının düşünülmesi istenir.

### 2.1 Girdiler ve bitiş eşiği

Kullanıcıdan $N$, $M$ ve $P$ alınır. Sonra $H = N + M$ hesaplanır (ekrandan, 00:35:00). Bunun sebebi şudur: elimizdeki mevcut parayı yine $N$ değişkeninde tutacağız ve oyun boyunca $N$'yi değiştireceğiz. Bitiş koşulunda doğrudan $N + M$ yazılırsa, $N$ değiştikçe bu toplam da değişir ve bitiş koşulu bozulur. $H$ bir kez, en başta hesaplanırsa bitiş koşulu hiç değişmez.

### 2.2 Döngü

Oyun, para $H$'den küçük ve 0'dan büyük olduğu sürece devam eder. Kaç tur döneceği bilinmediği için bir `while` gerekir. Akış diyagramındaki karar kutusu `N < H and 0 < N` şeklindedir; koşul sağlanmazsa `STOP` kutusuna gidilir (ekrandan, 00:35:00).

### 2.3 Olasılıklı adım: rastgele sayıyı eşikle karşılaştırmak

Örneğin $P = 0.3$ olsun. 0.3 olasılıkla $+1$, 0.7 olasılıkla $-1$ eklenmelidir. Hoca 0-1 aralığını bir doğru parçası gibi çizer ve iki parçaya böler: 0 ile 0.3 arası kazanma ($+1$), 0.3 ile 1 arası kaybetme ($-1$) (ekrandan, 00:35:00). Rastgele seçilen değer 0.3'ten küçükse kazanılır, büyükse kaybedilir. Bu çok kez yapıldığında $+1$'lerin oranı %30, $-1$'lerin oranı %70 olur; istenen de budur.

Akış diyagramında bu karar `rand() > 1-p` olarak yazılmıştır: doğruysa $N = N + 1$, değilse $N = N - 1$ (ekrandan, 00:35:00). Hoca karşılaştırmanın tersinin de ($P$'den küçük mü diye bakmak) kullanılabileceğini, bunun çok önemli olmadığını söyler. Ayrıca $t = 0$ ile başlatılan bir sayaç her turda $t = t + 1$ ile artırılır; böylece kaç tur döndüğü görülür.

> **Hocanın vurgusu:** Algoritmanın en "tricky" kısmı `rand` ile yapılan iştir. 0-1 aralığında bir sayı çekilir; sayı belli bir eşiğin üstündeyse bir şey, altındaysa başka bir şey yapılır. O eşik değeri olayların olma olasılığını ayarlamamızı sağlar. Bu, şimdiye kadar görülmemiş bir yaklaşımdır.

## 3. Oyunun seyrini saklamak ve çizdirmek

Oyun bittiğinde paranın baştan sona nasıl değiştiğini görmek isteyebiliriz: $N$'den başlar, azalır, artar ve bir yerde biter. Hoca her adımdaki $N$ değerini saklamak için algoritmaya ne eklenmesi gerektiğini sorar. Bir öğrencinin cevabıyla bir dizi oluşturulur ve dizinin $t$. indisine o anki para yazılır: $t = t + 1$ adımının hemen öncesine (ya da sonrasına) $R(t) = N$ kutusu eklenir (ekrandan, 00:40:00).

Bu dizi çizdirildiğinde yatay eksen $t$, dikey eksen paradır; eğriler $N$'den başlar, $H$ çizgisine ya da 0'a dokunduğunda biter (ekrandan, 00:40:00). Tahtada farklı renklerde birkaç eğri vardır: biri yükselip $H$'ye vurur, diğerleri inip 0'a dokunur. Her renk algoritmanın baştan bir kez daha çalıştırılması, yani ayrı bir oyundur.

## 4. Mutlu sonla bitme olasılığını simülasyonla tahmin etmek

Oyun simüle edildikten sonraki soru şudur: oyun $K$ kez oynansa bunların bir kısmı mutlu, bir kısmı üzgün biter; mutlu olma olasılığı nedir?

Bir olayın olasılığını yaklaşık olarak bulmak için olay çok kez çalıştırılır, her seferinde sonucun ne olduğuna bakılır ve bir sayaç artırılır. Örneğin oyun bir milyon kez oynatılır; her oyunun sonunda `while`'dan $N+M$ ile mi, 0 ile mi çıkıldığına bakılır ve mutlu bitenler sayılır. Sonunda mutlu biten oyun sayısı toplam oyun sayısına bölünür.

> **Hocanın vurgusu:** Bu yöntem olasılığı hesaplamaz, yaklaşık değerini hesaplar. Olasılığın kendisini hesaplamak için başka şeyler yapmak gerekir.

**Soru:** Mutlu sonla bitme olasılığının $N$ ile bir bağlantısı var mı? **Cevap:** Neden olmasın, diye düşünülebilir: örneğin 10 liradan 20 liraya çıkmakla 100 liradan 110 liraya çıkmanın olasılığı eşit olmayabilir. (Bu sorunun cevabı simülasyon sonuçlarında ortaya çıkar; Bölüm 5.)

**Soru:** `while`'ın içinde bir `if` açıp $N$ 0'a eşit olduğunda sayıp sonra tur sayısı $t$'ye bölsek olmaz mı? **Cevap:** Olmaz. Şu anda çizilen `while` ve içi bir tek oyundur. $R(t)$ dizisinin sonu ya $N+M$ ya da 0 ile biter; oyun bittiğinde oradan bir olasılık elde edilemez. Olasılık için oyunun kendisini tekrar tekrar oynatmak gerekir.

**Soru:** Bu çizdiğimiz `while`'ın dışında, onu kapsayan bir döngü mü açmalıyız; `while` mı, tur sayısı kadar `for` mu? **Cevap:** Oyunu kapsayan bir döngü gerekir. Burada kastedilen oyunun içindeki tur sayısı değil, oyunun kaç kez oynatılacağıdır ($K$). Oyunların kendi uzunlukları ($t$ değerleri) birbirinden farklıdır: biri 10 adımda, biri 100 adımda biter; teorik olarak bir oyunun sonsuza kadar sürme olasılığı da vardır. Ama oyunun kaç kez oynatılacağı bellidir, bu yüzden `for` kullanılır. Bu `for`, oyunun tamamını, yani `while`'ı kapsayan bir yerde olmalıdır; her döngüde bir oyun oynatılır ve oyun bitince sonucuna bakılır.

### 4.1 Algoritmadaki değişiklikler

Hoca değişiklikleri akış diyagramına sırayla ekler: <!-- BELİRSİZ: değiştirilmiş akış diyagramının karesi yok (00:45:00 karesi değişiklikten önce, 00:50:00 karesi boş sayfa); aşağıdaki adımlar altyazıdan kurulmuştur. -->

- `while`'ın üstüne $i = 1$'den başlayıp birer birer $K$'ya kadar dönen bir `for` eklenir.
- Oyun bittiğinde artık `STOP`'a gidilmez; bir soru sorulur: $N == H$ mi? Doğruysa kazanma sayacı artırılır. Sayacın adı $K$ ile karışmasın diye $Z$ seçilir: $Z = Z + 1$. Sonra `for` döngüsüne dönülür.
- Her oyunun sonunda $N$ ya 0 ya da $H$ olur. Yeni oyunu baştan başlatmak için para yeniden başlangıç değerine çekilmelidir. Bunun için başlangıçta `eskiN = N` saklanır; her oyunun başında, $t$'nin sıfırlandığı yerde $N = $ `eskiN` yapılır, sonra `while`'a girilir.
- $M$ ve $H$ oyun boyunca değişmez.

**Soru:** $N$'yi ayrı bir değişkende tutmak yerine $H - M$ yazsak nasıl bir kazancımız ya da kaybımız olur? **Cevap:** Olur, doğru: $H$ ve $M$ sabit olduğu için eski $N$ her zaman $H - M$'dir. Her oyun başında $N = H - M$ yazılabilir ve fazladan bir değişkene gerek kalmaz; bellekte bir değişkenlik kazanç olur.

`for` bittiğinde elde $Z$ değeri vardır. Olasılığın yaklaşık değeri $Z / K$'dır; çıktı olarak bu verilir ve iş biter.

### 4.2 Simülasyonun C ile yazılmış hâli (derste yazılmadı)

Derste algoritma yalnız akış diyagramıyla kuruldu, C kodu yazılmadı. Aşağıdaki kod akış diyagramının C karşılığıdır; ajan tarafından `gcc -Wall` ile derlenip denendi ($N=100$, $M=10$, $P=0.473$, $K=200000$ için yaklaşık 0.339; $M=20$ için yaklaşık 0.116 çıktı).

```c
#include <stdio.h>
#include <stdlib.h>
#include <time.h>

int main(void) {
    int n, m, k;
    double p;
    printf("n, m, p, k: ");
    if (scanf("%d %d %lf %d", &n, &m, &p, &k) != 4) return 1;
    srand((unsigned) time(NULL));

    int h = n + m;          /* bitiş eşiği, oyun boyunca değişmez */
    int z = 0;              /* mutlu biten oyun sayısı */
    for (int i = 1; i <= k; i++) {
        int para = h - m;   /* her oyun başında para yeniden n olur */
        while (para < h && para > 0) {
            double r = (double) rand() / RAND_MAX;   /* [0,1] aralığında */
            if (r > 1 - p) para++;
            else para--;
        }
        if (para == h) z++;
    }
    printf("mutlu olma olasiligi ~ %f\n", (double) z / k);
    return 0;
}
```

## 5. Simülasyon sonuçları ve kumarbazın ikilemi

Hoca daha önce çalıştırdığı simülasyonların sonuçlarını tahtaya yazar. $P = 0.473$ sabit tutulur; bu, yarıya yakın ama yarıdan düşük, kumar için "epey iyi" bir orandır. Mutlu olma olasılığı $mp$ ile gösterilir (ekrandan, 00:55:00):

| $N$ | $M$ | $mp$ |
|---|---|---|
| 100 | 10 | 0.339 |
| 1000 | 10 | 0.341 |
| 100 | 20 | 0.115 |
| 1000 | 20 | 0.114 |
| 1 000 000 | 100 | 0.0002 |

İlk satırın anlamı: 100 lirası olan kumarbaz ya 110 liraya ya da 0 liraya gidecektir; 110 lirayla eve dönme olasılığı 0.339'dur.

### 5.1 Sonuçların yorumu

Hoca sonuçlardan ne çıkarılabileceğini sorar. Bir öğrenci "kumar oynamasınlar" der; hoca bunun nedenini sorar. Bir başka öğrenci $N$ arttıkça olasılığın azaldığını söyler. Hoca burada genel bir uyarı yapar:

> **Hocanın vurgusu:** Tek bir şeyi seçip onun üzerinden yorum yapmak mantıklı değildir. Erişilebilen bütün bilgilere birden bakarak yorum yapmak gerekir; tek bir noktaya bakıp hareket ederseniz yanlış tahminlerde bulunabilirsiniz.

Bir öğrenci olasılığın $P$ ve $M$ değerlerine bağlı olduğunu, $P$ 0.5'in altında olduğu için $M$ büyüdükçe kazanma olasılığının azaldığını söyler. Hoca doğrular ve asıl sonucu verir: olasılığın $N$ ile ilgisi yoktur. Kumarhaneye 100 lirayla da, bir milyon lirayla da girilse sonuç değişmez; sonuç $M$'ye (kazanılmak istenen miktara) ve $P$'ye bağlıdır, $P$'yi ise oyuncu seçemez. Tahtaya şu sınır yazılır (ekrandan, 01:00:00):

$$
mp \le \left(\frac{P}{1-P}\right)^{M}
$$

Hoca "küçük" derken çok çok küçük değil, bu değere yakın olduğunu, bu yüzden "küçük eşit" yazdığını belirtir.

> **Ders sonrası not:** Ajan python ile hesapladı: $P = 0.473$ için $P/(1-P) \approx 0.8975$; $(0.8975)^{10} \approx 0.339$, $(0.8975)^{20} \approx 0.115$, $(0.8975)^{100} \approx 0.00002$. Kesin kumarbazın iflası formülü de $N = 100$ ve $N = 1000$ için aynı değerleri (0.339 ve 0.115) verir. Tahtada $N = 1\,000\,000$, $M = 100$ için yazılan 0.0002 büyük olasılıkla 0.00002 ($2 \times 10^{-5}$) olmalıdır. $N = 1000$, $M = 10$ için 0.341 ile 0.339 arasındaki fark simülasyonun rastgeleliğinden gelir.

### 5.2 Neden "ikilem"?

Bu sonuç sağduyuya uygun değildir. Sokaktaki insanlara "bu adamın evine mutlu dönme olasılığı kumarhaneye kaç parayla girdiğine bağlı mıdır?" diye sorulsa çoğu "elbette bağlıdır, ne kadar paran varsa o kadar şanslısın" der. Oysa sonuç, ne kadar para kazanmak istendiğine bağlıdır. Hoca bunun matematiksel olarak şaşırtıcı bir sonuç olduğunu söyler.

**Soru:** Bu formüle göre kazanma olasılığı %50-%50 olursa $mp$ doğrudan 1 mi olur? **Cevap:** $P$'nin 0.5'in üstünde olması bambaşka bir durumdur; burada $P$'nin 0.5'in altında olduğu durum inceleniyor. $P$ 0.5 ya da üstünde olursa formül 1 (ya da 1'den biraz küçük bir değer) verir; buradaki kadar küçük değerler görülmez. Gerçek hayatta, kumarhanelerde $P$ 0.5'in üstünde olmaz.

> **Ek bilgi (derste anlatılmadı):** Tam $P = 0.5$ durumunda $P/(1-P) = 1$ olduğu için sınır 1'dir, ama bu yalnız bir üst sınırdır. Adil oyunda $N$'den başlayıp $N+M$'ye ulaşma olasılığı kesin olarak $N/(N+M)$'dir; örneğin $N = 100$, $M = 10$ için yaklaşık 0.91 olur. Yani adil oyunda sonuç $N$'ye bağlıdır; $N$'den bağımsızlık büyük $N$ için ve $P < 0.5$ iken geçerlidir.

**Soru:** Bir kişinin 100 lirayla girmesi ile... sonucun $N$ ile nasıl bağlantılı olmadığını anlamadım. **Cevap:** Bu sağduyuya ters, değil mi? 10 liran var ve 11 lira olsun istiyorsun; 100 liran var ve 101 lira olsun istiyorsun. Bu ikisinin olasılığı aynıdır. Hoca bunun neden böyle olduğunu anlatmadığını, yalnız sonuçlara bakarak öyle göründüğünü gösterdiğini söyler ve nedenini araştırmayı öğrencilere bırakır.

Hoca konuyu, beklenmedik sonuçların açıklama beklediği, düşünmeye zorladığı ve yeni şeyler öğrenme fırsatı sunduğu için değerli olduğunu söyleyerek kapatır: bütün tahminler doğru çıksa dünya çok sıkıcı bir yer olurdu.

## 6. Matris çarpımı algoritması ve karmaşıklığı

Aradan sonra konu matristir. $A$ matrisi $n \times m$, $B$ matrisi $m \times p$ boyutlu olsun; çarpımları $C$ matrisi $n \times p$ boyutludur (ekrandan, 01:15:00). Yapılan işlem: $A$'nın bir satırındaki elemanlar $B$'nin bir sütunundaki elemanlarla sırayla çarpılır, çarpımlar toplanır ve toplam $C$'nin ilgili hücresine yazılır. Sonra aynı satır $B$'nin bir sonraki sütunuyla çarpılır, sonuç yan hücreye yazılır ve bu böyle sürer.

### 6.1 Akış diyagramı

Hoca algoritmayı akış diyagramıyla kurar (ekrandan, 01:20:00):

- `START`, sonra kullanıcıdan $n, m, p$ okunur (matrisleri almak için önce boyutlar gerekir).
- $A$ okunur: $i = 1..n$ ve içinde $j = 1..m$ döngüleriyle $A[i,j]$ okunur.
- $B$ okunur: $i = 1..m$ ve içinde $j = 1..p$ döngüleriyle $B[i,j]$ okunur.
- Çarpım: $C$'nin $n \cdot p$ elemanının her biri için iş yapılacağından en dışta $i = 1..n$ ve $j = 1..p$ döngüleri vardır. Bir elemanı bulmak için iki sayının çarpımı yetmez; $A$'nın $i$. satırıyla $B$'nin $j$. sütunundaki $m$ çift çarpılıp toplanmalıdır. Bu yüzden üçüncü bir döngü gerekir: $k = 1..m$.
- $j$ döngüsünün içinde, $k$ döngüsünden önce toplam değişkeni sıfırlanır: $T = 0$.
- $k$ döngüsünün gövdesi: $T = T + A[i,k] \cdot B[k,j]$.
- $k$ döngüsü bitince $C[i,j] = T$ yazılır; $i$ döngüsü bitince `STOP`.

> **Hocanın vurgusu:** İşin özü, $A$'nın $i$. satırıyla $B$'nin $j$. sütununun çarpılmasıdır; bunu yapmak için $m$ tane işlem yapılır.

### 6.2 Karmaşıklık

**Soru:** Bu algoritmanın karmaşıklığı nedir? **Cevap:** Bir öğrenci "$n$ çarpı $p$ çarpı $m$ gibi" der; hoca doğrular: en içteki işleme $n \cdot m \cdot p$ kez girilir. Tahtaya $O(n \cdot p \cdot m)$ yazılır (ekrandan, 01:25:00).

**Soru:** İki matris de kare olsaydı ($n = m = p$) karmaşıklık ne olurdu? **Cevap:** $n^3$.

Matris çarpımı bu algoritmayla $O(n^3)$'tür. Daha karmaşık algoritmalarla bu, $O(n^{2.xx})$ düzeyine indirilebilir; hoca üssü 2'den biraz büyük bir değere indiren yeni algoritmaların çıkmaya devam ettiğini söyler (ekrandan, 01:25:00). <!-- BELİRSİZ: altyazıda üs değeri "7 benen civarlarında, 7-6" diye bozuk; tahtada yalnız "2.xx" yazıyor. -->

> **Ek bilgi (derste anlatılmadı):** Bilinen ilk alt-kübik algoritma Strassen algoritmasıdır ve yaklaşık $O(n^{2.81})$ karmaşıklığa sahiptir. Sonraki teorik algoritmalar üssü 2.4 civarına kadar indirmiştir, ancak bunlar sabit çarpanları çok büyük olduğu için pratikte nadiren kullanılır.

### 6.3 Matris çarpımı neden önemli?

Matris çarpımı özellikle günümüzdeki yapay zekâ teknolojisi için çok kritiktir. Yapay zekâ tarafındaki işlerin hepsi matris çarpımları üzerinden yürür ve donanımlar çok boyutlu matrisleri hızlı çarpmak için tasarlanır. Kullanıcı isteklerine cevap verilmesinde (inference time) hız çok önemlidir; bu yüzden matris çarpımını hızlandırmak değerlidir. Bir yol yukarıdaki gibi daha düşük karmaşıklıklı algoritmalardır; diğer yol, çarpılacak birden fazla matris olduğunda çarpımların sırasını iyi seçmektir.

### 6.4 Matris çarpımının C ile yazılmış hâli (derste yazılmadı)

Derste yalnız akış diyagramı çizildi. Aşağıdaki kod onun C karşılığıdır (C'de indisler 0'dan başlar); ajan tarafından `gcc -Wall` ile derlenip 2×3 ve 3×2 boyutlu iki matrisle denendi (sonuç 58 64 / 139 154).

```c
#include <stdio.h>

#define MAX 10

int main(void) {
    int n, m, p, i, j, k;
    double A[MAX][MAX], B[MAX][MAX], C[MAX][MAX], T;
    scanf("%d %d %d", &n, &m, &p);
    for (i = 0; i < n; i++)
        for (j = 0; j < m; j++) scanf("%lf", &A[i][j]);
    for (i = 0; i < m; i++)
        for (j = 0; j < p; j++) scanf("%lf", &B[i][j]);
    for (i = 0; i < n; i++)
        for (j = 0; j < p; j++) {
            T = 0;
            for (k = 0; k < m; k++)
                T = T + A[i][k] * B[k][j];
            C[i][j] = T;
        }
    for (i = 0; i < n; i++) {
        for (j = 0; j < p; j++) printf("%6.1f", C[i][j]);
        printf("\n");
    }
    return 0;
}
```

## 7. Matris zinciri çarpımında sıranın önemi

Elimizde üç matris olsun (ekrandan, 01:25:00): $A$ (10×30), $B$ (30×5), $C$ (5×60). $D = ABC$ çarpımı 10×60 boyutlu bir matristir. Bu çarpım iki yolla yapılabilir: önce $A$ ile $B$ çarpılıp sonuç $C$ ile çarpılır, $(AB)C$; ya da önce $B$ ile $C$ çarpılıp $A$ sonuçla çarpılır, $A(BC)$. Başka bir olasılık yoktur.

Bir $a \times b$ matrisi ile $b \times c$ matrisinin çarpımı Bölüm 6'daki algoritmayla $a \cdot b \cdot c$ işlem tutar. İki yol adım adım (ekrandan, 01:30:00):

**Birinci yol, $(AB)C$:**

- $AB$: $10 \cdot 30 \cdot 5 = 1500$ işlem; sonuç 10×5 boyutludur.
- $(AB)C$: (10×5)·(5×60) için $10 \cdot 5 \cdot 60 = 3000$ işlem.
- Toplam: $1500 + 3000 = 4500$.

**İkinci yol, $A(BC)$:**

- $BC$: $30 \cdot 5 \cdot 60 = 9000$ işlem; sonuç 30×60 boyutludur.
- $A(BC)$: (10×30)·(30×60) için $10 \cdot 30 \cdot 60 = 18000$ işlem.
- Toplam: $9000 + 18000 = 27000$.

Ders sırasında bir öğrenci $AB$'nin 15.000 olup olmadığını sorar; hoca $10 \cdot 30 \cdot 5$'in 1500 olduğunu kontrol eder ve değerin doğru olduğunu söyler.

Sonuç açısından sıra hiçbir şey değiştirmez (değiştirmemesini zaten istiyoruz), ama karmaşıklık açısından bariz bir fark vardır: 4500'e karşı 27000, yani 6 kat. Bu oran durumdan duruma değişir. Örneğin $A, B, C, D, E, F$ gibi altı matris çarpılacaksa olası sıra sayısı iki değil çok daha fazladır ve kazanç çok büyük olabilir.

**Soru:** Çarpmayı yapmadan çarpmanın karmaşıklığını hesaplamak mümkün mü? **Cevap:** Evet. Az önce $A$, $B$, $C$ çarpılmadan karmaşıklıkları hesaplandı; bütün hikâye yalnız boyutlara bağlıdır. Dolayısıyla çarpmalar yapılmadan önceden bir planlama yapılabilir. Ancak bu planlamanın kendi karmaşıklığı da ayrı bir konudur; hoca buna dersin sonunda geri döner (Bölüm 9).

> **Hocanın vurgusu:** Kilit soru, çarpmayı yapmadan karmaşıklığı hesaplayıp en iyi sırayı seçebilmektir.

## 8. RAM'e sığmayan diziyi sıralamak: external merge sort

Bu kısa ara konu, önceki derste bağlı listeler anlatılırken söz edilen "RAM'de ardışık yer bulunup bulunmaması" konusuyla ilişkilidir.

### 8.1 Veri RAM'e sığıyorsa

1 GB RAM ve sabit diskte duran 1 GB'lık bir dizi olsun (ekrandan, 01:40:00). Önce veri RAM'e çekilir (1), RAM'de bir sıralama algoritması çalıştırılır (2), sonra dizi eski yerine yazılır (3). Hızlı bir algoritma istenir; quick sort ve merge sort'un ikisinin de karmaşıklığı $n \log n$'dir. Ama merge sort $n$ elemanlık bir dizi için fazladan $n$ elemanlık alana ihtiyaç duyar, yani 1 GB dizi için 2 GB RAM gerekir. Quick sort yerinde (in-place) sıralama yaptığı için bu durumda kullanılabilir.

### 8.2 Veri RAM'e sığmıyorsa

Şimdi RAM yine 1 GB, ama sıralanacak veri 9 GB olsun. Veri RAM'e sığmaz. "Gider RAM satın alırım" bir çözüm değildir, çünkü RAM'e sığmayan her yeni problemde aynı durum tekrar eder. Fazladan RAM almadan çözüm: **external merge sort** (ekrandan, 01:40:00). "External" denmesinin sebebi işlemin yalnız RAM içinde yapılamaması, verinin sabit disk üzerinden parça parça alınıp işlenmesidir. "Merge sort" kısmı da algoritmanın içinde birleştirmeli sıralama mantığının kullanılmasından gelir.

**Birinci aşama: parçaları kendi içinde sıralamak.** 9 GB'lık dizi 1 GB'lık 9 parçaya ayrılır (RAM'e sığacak boyutta). Birinci parça RAM'e çekilir, sıralanır, yerine yazılır; sonra ikinci, üçüncü ve dokuzuncu parçaya kadar aynısı yapılır. Bu işlemden sonra dizi sıralı olmaz: her parça kendi içinde sıralıdır, bütün dizi değildir. Tahtadaki örnekte parçalar şöyledir (ekrandan, 01:40:00):

```text
[1, 3, 7] [12, 16, 18] [2, 5, 9] [7, 9, 12] ...
```

**Çok yollu birleştirme fikri.** Daha önce iki sıralı diziden tek bir sıralı dizi elde eden algoritma görülmüştü: her diziden o anki elemana bakılır, küçük olan çıkışa yazılır ve o dizide ilerlenir. Aynı mantık dört, hatta $K$ dizi için de çalışır. Her dizinin o anki elemanlarından en küçüğü yazılır ve o dizinin göstergesi bir ilerletilir. Tahtadaki örnekte önce 1, sonra 2, sonra 3 yazılır; bir dizi bittiğinde o diziye artık bakılmaz ve bütün diziler bitene kadar devam edilir (ekrandan, 01:45:00). Bu problemde 9 parça olduğu için 9 yollu birleştirme yapılacaktır; 9 sayısı veri ve RAM boyutuna göre değişir.

> **Ders sonrası not:** Tahtadaki birleştirme sonucu "1 2 3 7 9 9 12 12 16 18" olarak yazılmış (ekrandan, 01:45:00). Dört parçanın doğru birleşimi 1, 2, 3, 5, 7, 7, 9, 9, 12, 12, 16, 18'dir; tahtada 5 ve ikinci 7 atlanmıştır.

**Sorun.** Birleştirme yapabilmek için hem giriş dizilerinin hem de çıkış dizisinin RAM'de durması gerekir. Sabit disk üzerinde bu işi yapmak her şeyi korkunç yavaşlatır. Ama 9 GB'lık veri RAM'e sığmaz; sığsaydı bile merge sort fazladan yer istediği için 18 GB RAM gerekirdi.

**İkinci aşama: tamponlarla birleştirme.** İşin püf noktası, parçaların kendi içinde sıralı olmasıdır. 1 GB'lık RAM 100 MB'lık 10 parçaya bölünür (ekrandan, 01:45:00):

- İlk 9 bölmeye, 9 sıralı parçanın her birinin baştaki %10'luk kısmı (100 MB) konur. Böylece RAM'in 900 MB'ı dolar.
- Kalan 100 MB'lık bölme çıkış tamponudur.

Bu 9 bölme sanki 9 ayrı sıralı diziymiş gibi birleştirilir: her adımda en küçük eleman çıkış tamponuna yazılır (2, 3, 7, ... gibi). Çıkış tamponu (100 MB) doldukça diskte açılan 9 GB'lık yeni alana boşaltılır. Bir giriş bölmesinin işi bittiğinde o bölme boşalmış olur; o veri hangi parçadan alındıysa, o parçanın diskteki bir sonraki %10'luk kısmı getirilip boşalan bölmeye yazılır (ekrandan, 01:50:00). Adım adım sonuna kadar gidildiğinde 9 GB'lık dizi bütün olarak sıralanmış olur.

**Soru (hocanın kendi sorusu):** Sonradan getirilen bir parça, o ana kadar sıralanmış olan diziden daha küçük elemanlar içeremez mi? **Cevap:** İçeremez. Her parça kendi içinde sıralıdır; bir parçanın ilk %10'u (örneğin 1, 2, 3, 6, 7, 8) bittikten sonra getirilen sonraki kısmı mutlaka daha büyük elemanlardan oluşur. Bu yüzden sıralı dizi üretme mantığı bozulmaz.

**Soru (öğrenci):** Önce birinci grubu alıp RAM'in boş yerinde sıralayıp yerine koysak, aynı şeyi diğer gruplar için yapsak olmaz mı? **Cevap:** O yalnız her grubu kendi içinde sıralar; gruplar zaten kendi içlerinde sıralıdır. İstenen, bütün dizinin sıralı olmasıdır; bunun için gruplar boş bırakılan alanda çok yollu olarak birleştirilmelidir.

> **Ek bilgi (derste anlatılmadı):** Bu yöntem genel olarak "$k$-yollu birleştirme" diye bilinir. Her adımda $k$ elemanın en küçüğünü bulmak doğrudan bakılırsa $k$ karşılaştırma ister; çok sayıda parça olduğunda bu seçim genellikle bir min-yığın (min-heap) ile $O(\log k)$ sürede yapılır.

## 9. Çok karmaşık problemler ve sezgisel algoritmalar

### 9.1 Alt küme toplamı

Son aradan sonra hoca bir problem verir: $N$ tane sayı var (6, 3, 12, 4, 7, ..., 8 gibi); bu sayıların içinde toplamı 15 olan alt kümeleri bulmak (ekrandan, 02:05:00). Örnekler: $\{12, 3\}$, $\{7, 8\}$, $\{3, 4, 8\}$. Bu problem derste çözülmez; hoca yalnız karmaşıklığının $n!$ olduğunu, yani "hiç sevmediğimiz türden" çok hızlı büyüyen bir karmaşıklık olduğunu söyler. $n = 10$ ile $n = 11$ arasında yaklaşık $n$ kat fark vardır: belli bir ölçekteki problemi çözen bir donanım kurduysanız, $n$'den $n+1$'e geçince donanımı $n$ katına çıkarmanız gerekir. $n^2$ gibi karmaşıklıklara hiç benzemez.

> **Ders sonrası not:** Hoca bu problemin karmaşıklığını $O(n!)$ olarak verdi ve daha hızlı çözen bir algoritma olmadığını söyledi. Bütün alt kümeleri deneyen kaba kuvvet çözüm $2^n$ alt küme üretir; karmaşıklık büyük olasılıkla $O(2^n)$ (üstel) olarak düşünülmelidir. Bu da çok hızlı büyür, ama $n!$'den yavaştır.

### 9.2 Gezgin satıcı problemi

Elimizde $n$ şehir ve koordinatları vardır; bir başlangıç şehrinden (B) yola çıkılır. Gezgin satıcı bütün şehirlere gitmek istemektedir ve en kısa rotayı arar (ekrandan, 02:05:00). Tahtada farklı renklerde birkaç olası rota çizilir. Bu problemin karmaşıklığı da $O(n!)$'dir; $n$ şehir sayısıdır.

**Soru:** Bu Dijkstra algoritması mı? **Cevap:** Hayır. Dijkstra bir noktadan bir noktaya (A şehrinden B şehrine) en kısa yolu bulan bir algoritmadır. Burada ise bütün şehirlerden geçen en kısa rota aranmaktadır; bu başka bir problemdir.

Hoca, dersin başlarında söz edilen matris çarpım sırasını planlama probleminin de bunun gibi bir problem olduğunu hatırlatır. Bu problemler bu kadar karmaşık diye çözülmeyecek mi? Çözülecek, ama farklı bir yolla.

### 9.3 Sezgisel algoritmalar

Kritik kavram **sezgisel algoritmalar**dır (ekrandan, 02:05:00). Bir problemin optimal çözümü çok karmaşıksa, işe yeterli ölçüde yarayacak ama çok daha hızlı bulunan bir çözüm aranır. Gezgin satıcı için hızlıca bir rota önerilebilir; bu rota büyük ihtimalle optimal değildir, daha kısası vardır. Ama optimal rotayı bulmak korkunç uzun sürdüğü için çok daha düşük karmaşıklıklı, "yeterince iyi" bir çözüm kabul edilir. Hoca, insanların da birçok durumda böyle davrandığını, mükemmeli aramanın çok uzun sürdüğünü ve o kadar uzun bir arayışa devam etme hevesinin kolay olmadığını belirtir.

Gezgin satıcı için kullanılan sezgisel kural çok basittir: **bulunduğun yere en yakın (gidilmemiş) şehre git** (ekrandan, 02:10:00). B'den başlanır, en yakın şehre gidilir; oradan, kalanlar arasında en yakın şehre gidilir; bu, tek şehir kalana kadar sürer. Böylece bir rota bulunur.

**Soru:** Bu algoritmanın karmaşıklığı nedir? **Cevap:** Bir öğrenci her şehir için diğer $n-1$ şehre bakılacağını, bu yüzden $n(n-1)$ olduğunu söyler. Hoca yaklaşımın iyi olduğunu ama küçük bir düzeltme gerektiğini söyler: ilk şehirde $n-1$ şehre bakılır, bir şehre gidildikten sonra $n-2$ şehre bakılır ve bu 1'e kadar azalır. Toplam $(n-1) + (n-2) + \dots + 1$'dir (ekrandan, 02:10:00); kabaca yarısı olsa da önemli değildir, karmaşıklık $O(n^2)$'dir.

**Soru:** $n^2$ iyi mi? **Cevap:** $n!$'e göre çok çok daha iyidir; $n!$'lik bir karmaşıklığı $n^2$'ye indirebilmek mükemmel bir şeydir.

**Soru:** Avantajı ve dezavantajı nedir? **Cevap:** Avantajı hızdır. Dezavantajı en iyi yolu bulamamaktır: optimal değildir. Tahtada bulunan rotanın optimal olmadığı rahatlıkla görülebilir.

Sezgisel algoritmalar, bir sorunun karmaşıklığı çok yüksek olduğunda idare eden çözümleri çok hızlı bulmak için geliştirilir; adları da buradan gelir: kuralı kendiniz uydurursunuz. İleride bazı sezgisel algoritmaların belli kısıtlar altında, belli problem türlerinde optimal çözümü garanti edebildiği görülecektir; ama sezgisel algoritmaların temel derdi daha iyi çözüm bulmak değil, yeterince iyi bir çözümü çok hızlı bulmaktır. Yapay sinir ağı eğitim algoritmaları da sezgiseldir; mükemmel çözümü aramak, teorik olarak mümkün olsa bile, evrenin yaşı kadar beklemeyi gerektirebilir.

> **Hocanın vurgusu:** Optimallik ve hız bir ödünleşimdir (trade-off). Rekabetin içindeyseniz ve örneğin 0.1 milisaniyede cevap üretmeniz, kullanıcı YouTube'da bir videoya tıkladığı anda milyonlarca kişiye aynı anda sonraki videoları önermeniz gerekiyorsa, mükemmel değil ama hızlıca verilebilen yeterince iyi bir çözüme yönelmeniz gerekir.

> **Ek bilgi (derste anlatılmadı):** Gezgin satıcı için en yakın komşu (nearest neighbor) sezgiseli açgözlü (greedy) bir yaklaşımdır. Bulduğu rota bazı örneklerde optimal rotadan belirgin şekilde uzun olabilir; bu yüzden pratikte genellikle 2-opt gibi iyileştirme adımlarıyla birlikte kullanılır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00; derste sözlü, 00:24:01): Kumarbaz oyuna $N$ lirayla girer. Her turda $P$ olasılıkla 1 lira kazanır, $1-P$ olasılıkla 1 lira kaybeder. Parası $N+M$ ya da 0 olunca oyundan çıkar. 0-1 aralığında düzgün dağılımlı sayı üreten bir `rand()` olduğunu varsayarak tek bir oyunu oynatan algoritmayı tasarlayın.

> **Çözüm (derste verilen):** $N, M, P$ okunur; $H = N + M$, $t = 0$. `while (N < H and 0 < N)`: `rand() > 1-P` ise $N = N + 1$, değilse $N = N - 1$; $t = t + 1$. Döngü bitince `STOP`. Tur sayısı belirsiz olduğu için `while` kullanılır.

**Soru 2** (derste sözlü, 00:35:50): Her adımdaki $N$ değerini saklamak için algoritmaya nasıl bir ekleme yapılmalıdır?

> **Çözüm (derste verilen):** Bir $R$ dizisi oluşturulur; $t = t + 1$ adımının yanına $R(t) = N$ eklenir. Bu dizi çizdirilerek oyunun seyri görülür.

**Soru 3** (derste sözlü, 00:39:03): Bu oyunun mutlu sonla bitme olasılığını (yaklaşık olarak) hesaplamak için algoritmada nasıl bir değişiklik yapılmalıdır?

> **Çözüm (derste verilen):** Oyunun tamamını kapsayan bir `for` ($i = 1..K$) eklenir. Her oyun başında $N = H - M$ (ya da saklanan eski $N$) yapılır. Oyun bitince $N == H$ ise $Z = Z + 1$. Sonuç $Z / K$.

**Soru 4** (ekrandan, 00:55:00; derste sözlü, 00:53:00): $P = 0.473$ için tahtadaki simülasyon sonuçlarına bakarak mutlu olma olasılığının neye bağlı olduğunu, neye bağlı olmadığını yorumlayın.

> **Çözüm (derste verilen):** Olasılık $N$'ye bağlı değildir; $M$'ye ve $P$'ye bağlıdır. $M$ büyüdükçe hızla düşer ve yaklaşık olarak $(P/(1-P))^M$ ile sınırlıdır.

**Soru 5** (derste sözlü, 01:20:00): $n \times m$ ile $m \times p$ boyutlu iki matrisi çarpan algoritmanın karmaşıklığı nedir? İki matris de kare olsaydı ne olurdu?

> **Çözüm (derste verilen):** $O(n \cdot m \cdot p)$; kare matrislerde $O(n^3)$.

**Soru 6** (ekrandan, 01:30:00): $A$ (10×30), $B$ (30×5), $C$ (5×60) için $(AB)C$ ve $A(BC)$ çarpımlarının işlem sayılarını hesaplayın. Hangisi tercih edilmelidir?

> **Çözüm (derste verilen):** $(AB)C$: $1500 + 3000 = 4500$. $A(BC)$: $9000 + 18000 = 27000$. $(AB)C$ 6 kat daha az işlem gerektirir.

**Soru 7** (derste sözlü, 01:34:00): RAM 1 GB, sabit diskteki dizi 9 GB ise fazladan RAM almadan dizi nasıl sıralanır?

> **Çözüm (derste verilen):** External merge sort: dizi 1 GB'lık 9 parçaya bölünüp her parça RAM'de sıralanır ve yerine yazılır. Sonra RAM 100 MB'lık 10 bölmeye ayrılır; 9 bölmeye her parçanın sıradaki %10'u konur, kalan bölme çıkış tamponudur. 9 yollu birleştirme yapılır; çıkış tamponu dolunca diske yazılır, boşalan giriş bölmesine o parçanın sonraki %10'u getirilir.

**Soru 8** (ekrandan, 02:10:00; derste sözlü, 02:07:38): Gezgin satıcı problemi için "bulunduğun yere en yakın şehre git" sezgiselinin karmaşıklığı nedir? Avantajı ve dezavantajı nedir?

> **Çözüm (derste verilen):** $(n-1) + (n-2) + \dots + 1$ karşılaştırma, yani $O(n^2)$. Avantajı hız ($n!$'e göre çok daha iyi), dezavantajı optimal rotayı garanti etmemesi.

## Dersin Toparlaması

Ders, bir problemi çözmenin farklı yüzlerini gösteren dört konudan oluştu. İlk olarak kumarbazın ikilemi üzerinden rastgele sayı ile olasılık ayarlama, belirsiz sayıda tekrar için `while`, belli sayıda tekrar için `for` kullanımı ve bir olasılığın simülasyonla yaklaşık hesaplanması gösterildi. Sonuçlar, kazanma olasılığının girilen paraya değil, kazanılmak istenen miktara bağlı olduğu şaşırtıcı bir gerçeği ortaya koydu. Ardından matris çarpımının üç iç içe döngülü algoritması ve $O(nmp)$ karmaşıklığı kuruldu; birden fazla matris çarpılırken sıranın sonucu değil, işlem sayısını çok büyük ölçüde etkilediği görüldü.

Sonra RAM'e sığmayan bir dizinin, parçaları kendi içinde sıralayıp çok yollu birleştirmeyle sıralandığı external merge sort anlatıldı. Son olarak $n!$ karmaşıklıklı alt küme ve gezgin satıcı problemleri üzerinden, optimal çözüm yerine yeterince iyi bir çözümü çok hızlı bulan sezgisel algoritmalar tanıtıldı. Hoca, sezgisel algoritmalara yapay zekâ derslerinde daha ayrıntılı dönüleceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
