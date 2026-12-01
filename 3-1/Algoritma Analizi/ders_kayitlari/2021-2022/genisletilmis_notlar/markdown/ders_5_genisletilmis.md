# Ders 5 Genişletilmiş Notu: Algoritma Analizine Giriş ve Asimptotik Notasyon

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Amacı ve Kaynaklar
- 2. İyi Bir Algoritmanın Özellikleri
- 3. Çalışma Süresini Ölçmek Neden Yeterli Değil
- 4. Satır Satır İşlem Sayma
- 5. Büyüme Hızları ve Sadeleştirme
- 6. Asimptotik Notasyonlar
- 7. En İyi, En Kötü ve Ortalama Durum
- 8. Sık Kullanılan Toplamlar
- 9. Sık Rastlanan Büyüme Dereceleri
- 10. İki Mülakat Sorusu
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Amacı ve Kaynaklar

Veri yapıları ve algoritmalar dersinde birinci sınıftaki algoritma tasarımı bilgisi bir üst seviyeye taşınmış; sıralama ve arama gibi sık kullanılan algoritmalar ile yığın, kuyruk, ağaç ve graf gibi veri yapıları görülmüştü. Örneğin yığın kullanarak bir aritmetik ifadenin nasıl çözüleceği, graf kullanarak bir A noktasından B noktasına nasıl gidileceği incelenmişti.

Algoritma analizi dersi bunu bir adım ileri götürür. Bir yandan geliştirilen algoritmaların matematiksel olarak nasıl analiz edileceği, yani zamanı ve yeri ne kadar iyi kullandıklarının nasıl değerlendirileceği öğrenilir. Öte yandan hashing, dinamik programlama, backtracking ve branch and bound gibi daha ileri algoritma türleri görülür.

Hocanın önerdiği kaynaklar ekrandaki ders tanıtım belgesinde yer alır (ekrandan, 00:05:00):

- Ana kitap: Anany Levitin, "Introduction to the Design & Analysis of Algorithms" (3. baskı). Slaytları internette kolayca bulunabilir.
- Yardımcı kitap: Steven Skiena, "The Algorithm Design Manual". Farklı algoritmaları farklı bir gözle, ayrıntılı anlatır; kendi çözümünü üretmek isteyenlere önerildi.
- Yardımcı kitap: Robert Sedgewick, "Algorithms" (4. baskı).
- Princeton'ın algoritma dersinin slaytları ve soruları da derste çok kullanılır.

## 2. İyi Bir Algoritmanın Özellikleri

Hoca, bir algoritma tasarlanırken dikkat edilmesi gereken beş özelliği tahtaya yazdı (ekrandan, 00:20:00):

- Doğru (correct) olmalı.
- Verimli (efficient) olmalı: zamanı (time) ve yeri (space) iyi kullanmalı.
- Kolay geliştirilebilir (easy to implement) olmalı.
- Basit (simple) olmalı.
- Genel amaçlı (general) olmalı: olabildiğince statik bilgi içermemeli, bir problemin genel çözümü için kullanılabilmeli.

Algoritma analizi dersinde en çok ikinci özellik üzerinde durulur: zamanı ve yeri iyi kullanan algoritmaların nasıl tasarlanacağı ve en önemlisi zamanı ve yeri ne kadar kullandıklarının nasıl değerlendirileceği.

## 3. Çalışma Süresini Ölçmek Neden Yeterli Değil

Hoca öğrencilere şunu sordu: Bir algoritmanın çalışma süresi ölçülüp "milisaniyede çalışıyor, iyi" ya da "saniyelerce sürüyor, kötü" denebilir mi?

**Soru:** Çalışma süresine bakarak algoritmanın iyi olup olmadığı söylenebilir mi? **Cevap (öğrencilerden):** Bellekte yeterli yer olmayabilir; farklı ve büyük veriler için farklı performans çıkabilir. Hoca bu cevapları doğru buldu.

Cevap hayırdır. Bu tür ölçümler çok yaygındır (örneğin derin öğrenme algoritmaları için "üç gün sürdü" denir), ama yaygın olması doğru olduğu anlamına gelmez. Bir programın bilgisayarda çalışma süresini etkileyen birçok etken vardır:

- Bilgisayarın hızı.
- Belleğin durumu.
- Derleyicinin ne kadar verimli kod ürettiği.
- İşlenecek eleman sayısı: 10 eleman için milisaniyeler süren bir program 100 bin eleman için dakikalar sürebilir.
- Verinin durumu: Quicksort normalde $n\log n$ karmaşıklıkla çalışır, ama hocanın örneğinde tersten sıralı bir dizide $n^2$'ye çıkar.
- Algoritmanın kendisi: aynı problemi biri daha karmaşık, biri daha az döngü ve denetimle çözebilir.

Bilgisayar kişiden kişiye değişir. Daha iyi tasarlanmış bir kod zayıf bir makinede, daha kötü bir kod güçlü bir makinede daha hızlı çalışabilir. Aynı kod C'de Java'dakinden hızlı çalışabilir. Aynı program 10 örnekle başka, 500 örnekle başka sonuç verir.

Hoca bu etkenleri iki gruba ayırdı (ekrandan, 00:25:00):

- Sisteme bağlı etkiler (system dependent effects):
  - Donanım: bellek, cache.
  - Yazılım: derleyici, garbage collector.
  - Sistem: işletim sistemi, ağ, çalışan diğer uygulamalar.
- Sistemden bağımsız etkiler (system independent effects):
  - Algoritmanın kendisi.

Ölçülen süre öznel bir değerlendirmedir, çünkü bir başkasının aynı koşulları birebir kurması çok zordur. Algoritma hakkında nesnel bir fikir vermek için algoritmanın kendisine bakılmalıdır. Bu da çalışma süresini saatle ölçmek yerine, girişte verilen eleman sayısı $n$'e bağlı olarak algoritmanın kaç adım sürdüğünü hesaplamak demektir.

## 4. Satır Satır İşlem Sayma

Hoca önce yapılan her işin tek tek sayıldığı bir örnek verdi. Kod, bir dizideki sıfırları sayar (ekrandan, 00:30:00 ve 00:35:00):

```c
int count = 0, i, n;
for (i = 0; i < n; i++)
    if (a[i] == 0)
        count++;
```

Her işlemin kaç kez yapıldığı bir tabloyla çıkarıldı (ekrandan, 00:35:00):

| İşlem | Sayı |
|---|---|
| Değişken tanımı (variable declaration) | 3 |
| Atama (assignment) | 2 |
| Küçüktür karşılaştırması (less than compare) | $n+1$ |
| Eşitlik karşılaştırması (equal to compare) | $n$ |
| Dizi erişimi (array access) | $n$ |
| Artırma (increment) | $n$ ile $2n$ arası |

Ayrıntılar:

- Değişken tanımı: `count`, `i`, `n` olmak üzere 3 tanedir. Hoca tahtada önce 2 yazmış, bir öğrencinin uyarısı üzerine 3 olarak düzeltti.
- Atama: `count = 0` ve `i = 0`.
- `i < n` denetimi $n+1$ kez yapılır. Hoca bunu $n=3$ ile açıkladı: $i=0,1,2$ için denetim doğru çıkar, $i=3$ için bir kez daha yapılır ve döngüden çıkılır; toplam 4 denetim.
- `a[i] == 0` denetimi döngü içinde olduğundan $n$ kez yapılır. Bunun için `a[i]`'ye bellekte $n$ kez erişilir.
- `i++` $n$ kez yapılır. `count++` ise hiç yapılmayabilir (hiçbir eleman 0 değilse) ya da $n$ kez yapılabilir (bütün elemanlar 0 ise). Bu yüzden artırma sayısı $n$ ile $2n$ arasındadır.

Toplam işlem sayısı $3+2+(n+1)+n+n+n = 4n+6$ (en az) ile $5n+6$ (en çok) arasındadır.

Hoca sonra şunu sordu: İki kişi aynı işi yapan bir algoritma yazsa, birininki $4n+6$, ötekininki $4n+8$ çıksa hangisi daha iyidir? Cevap: ikisi denktir. Birisi fazladan bir değişken tanımlamış ya da ekrana bir çıktı yazdırmış olabilir. Hatta $4n+6$ ile $8n+9$ da denktir; döngüye eklenen iki komut $2n$'i $3n$ ya da $4n$ yapabilir. Ayrıca büyük programlarda bütün komutları tek tek saymak işi çok zorlaştırır. Asıl bakılması gereken, $n$ büyüdüğünde bu sabitlerin ne kadar etkili olduğudur.

## 5. Büyüme Hızları ve Sadeleştirme

### 5.1 Büyüme hızı tablosu

Hoca, farklı karmaşıklıktaki algoritmaların süreleri için bir tablo yazdı (ekrandan, 00:40:00). Tablodaki değerler işlem başına 1 nanosaniye varsayımıyla tutarlıdır (ara adım eklendi; python ile doğrulandı).

| $n$ | $\lg n$ | $n$ | $n\lg n$ | $n^2$ | $2^n$ | $n!$ |
|---|---|---|---|---|---|---|
| 10 | 0.003 µs | 0.01 µs | 0.033 µs | 0.1 µs | 1 µs | 3.66 ms |
| $10^8$ | 0.027 µs | 0.1 s | 2.66 s | 115.7 gün | | |

Ayrıca $n=100$ için $2^n$ karmaşıklıklı bir algoritmanın yaklaşık $4\times10^{13}$ yıl süreceği yazıldı. Hoca önce bu değeri $n=10^8$ satırındaymış gibi söyledi, sonra $n=100$ için olduğunu belirterek düzeltti.

$n=10$ iken $\lg n$ ile $n\lg n$ arasında bile hissedilir bir fark yoktur. $n=10^8$ olduğunda ise $n$ karmaşıklıklı algoritma 0.1 saniyede biterken $n^2$ karmaşıklıklı algoritma 115 günden fazla sürer. Asıl fark buradadır: algoritmaları karşılaştırırken $n$ mi, $n\log n$ mi, $n^2$ mi olduğuna bakılmalıdır. $4n+5$ yerine $2n+9$ olması, $n$ büyüdükçe neredeyse hiçbir şey değiştirmez.

> **Hocanın vurgusu:** Karmaşıklık hesabında odaklanılması gereken, karmaşıklığı etkileyen ana etkendir; birkaç komut fazlalığı değildir.

### 5.2 Sadeleştirme adımları

$4n^2+2n+9$ karmaşıklıklı bir algoritma şu üç adımla sadeleştirilir (ekrandan, 00:45:00):

- Sabit terimler atılır (ignore constant terms): $4n^2+2n$.
- Katsayılar atılır (ignore coefficients): $n^2+n$.
- En baskın terim alınır (pick the most significant term): $n^2$.

Gerekçe yine tablodadır: $n=10^8$ için $n^2$ terimi 115 gün sürerken $n$ teriminin katkısı 0.1 saniyedir. 115 güne 0.1 saniye eklemek bir şey değiştirmez.

Bu yüzden komut komut saymak yerine en çok zaman alan, en çok tekrarlanan işlem belirlenir ve yalnız onun kaç kez yapıldığına bakılır. Sıfır sayma örneğinde bu işlem `if (a[i] == 0)` denetimidir ve $n$ kez yapılır. Karmaşıklık $n$'dir; bu iş $2n$ kez yapılsaydı da karmaşıklık $n$ denirdi. Algoritmalar derecelerine göre karşılaştırılır: $n$ olan $n^2$ olandan iyidir; "$n+2$ olan $n+8$ olandan iyidir" demenin büyük bir bilgi değeri yoktur.

Aradan sonra hoca bir noktayı ekledi: Çok ayrıntıya inilirse, assembly dilinde görüldüğü gibi atamanın, move işleminin ve artırmanın kaç saat çevrimi (cycle) sürdüğüne kadar inmek gerekirdi. Oysa önemli olan toplama mı çarpma mı yapıldığı değil, işin $n$ kez mi $n^2$ kez mi yapıldığıdır.

## 6. Asimptotik Notasyonlar

$n$ sonsuza giderken fonksiyonların davranışını anlatmak için asimptotik notasyon kullanılır. Üç notasyon vardır:

- Big-O: asimptotik üst sınır (asymptotic upper bound).
- Big-Omega: asimptotik alt sınır (asymptotic lower bound).
- Big-Theta: asimptotik sıkı sınır (asymptotic tight bound).

### 6.1 Big-O notasyonu

Karmaşıklık gösterilirken her yerde en çok kullanılan notasyondur. Tanım (ekrandan, 01:05:00):

$$0 \le f(n) \le c\cdot g(n), \quad \forall n \ge n_0 > 0,\ c > 0 \ \Rightarrow\ f(n) \in O(g(n))$$

Hocanın çizdiği grafikte yatay eksen eleman sayısı $n$, dikey eksen çalışma süresidir. $n_0$ noktasına kadar $c\,g(n)$ eğrisi $f(n)$'in altında kalabilir; ama $n_0$'dan sonra $c\,g(n)$ hiçbir zaman $f(n)$'in altına düşmez, ona eşit ya da ondan büyük olur.

**Örnek: $2n+10 \in O(n)$ mi?** (ekrandan, 01:05:00)

Burada $g(n)=n$'dir. Şartın sağlanması için:

$$2n+10 \le c\,n \iff 10 \le (c-2)\,n$$

$n_0=1$ alınırsa $10 \le c-2$ olmalıdır. $c=12$ seçilirse $10 \le 12-2$ sağlanır. Kontrol:

- $n=8$: $12\cdot8=96 \ge 2\cdot8+10=26$.
- $n=2$: $12\cdot2=24 \ge 2\cdot2+10=14$.

Demek ki $n_0=1$, $c=12$ için şart sağlanır ve $2n+10 \in O(n)$'dir. Böylece katsayı ve sabitlerle dolu karmaşık ifadeler basitçe $O(n)$ diye gösterilebilir.

**Soru:** $2n+10$, $O(n^2)$ ile de gösterilebilir mi? **Cevap:** Evet. $2n+10 \le c\,n^2$ şartı bir noktadan sonra her zaman sağlanır. Hoca $n_0=1$ için $12 \le c$ gerektiğini, örneğin $c=13$ ile şartın sağlandığını, $c=11$ ile sağlanmadığını gösterdi. Ancak üst sınır olarak çok büyük bir şey söylemek tercih edilmez. Amaç algoritmayı en verimli biçimde ifade etmektir; $n$ karmaşıklıklı bir algoritmaya $n^2$ demek son derece anlamsızdır.

### 6.2 Big-Omega notasyonu

Tanım (ekrandan, 01:10:00):

$$0 \le c\cdot g(n) \le f(n), \quad \forall n \ge n_0 > 0,\ c > 0 \ \Rightarrow\ f(n) \in \Omega(g(n))$$

Grafikte $n_0$ noktasından sonra $c\,g(n)$ hiçbir zaman $f(n)$'in üzerine çıkmaz.

**Örnek: $5n^2 \in \Omega(n)$ mi?** $5n^2 \ge c\,n$ olmalıdır. $n_0=1$ için $5 \ge c$ gerekir; örneğin $c=5$ ya da daha küçük bir $c$ ile şart sağlanır. Demek ki $5n^2 \in \Omega(n)$'dir.

**Soru:** $5n^2$, $\Omega(n^3)$ ile gösterilebilir mi? **Cevap:** Hayır. $5n^2 \ge c\,n^3$ şartı $5 \ge c\,n$ demektir; yani $c\,n$ her zaman 5'in altında kalmalıdır. Hoca örnek verdi: $c=1$ alınırsa $n=5$'e kadar şart sağlanır, ama $n=6$ olduğu anda bozulur. $c$ ne seçilirse seçilsin, $n$ büyüdükçe $c\,n$ bir noktada mutlaka 5'i geçer. (Hoca bu kısmı anlatırken önce eşitsizliği yanlış yönde yazdı, sonra düzeltti.)

**Soru:** $5n^2 \in \Omega(n^2)$ denebilir mi? **Cevap:** Evet. $5n^2 \ge c\,n^2$ şartı örneğin $c=4$ ile her pozitif $n$ için sağlanır.

<!-- BELİRSİZ: Omega örneğinin yazıldığı tahta sayfası karelerde görünmüyor; örnek altyazıdan kuruldu. -->

Alt sınır da makul seçilmelidir. Hocanın örneğinde selection sort her zaman $n^2$ karmaşıklıkla çalışır. Ona $\Omega(1)$ ya da $\Omega(n)$ demek matematiksel olarak yanlış değildir, ama hiçbir zaman o kadar aşağı inmediği için anlamlı bir alt sınır değildir.

### 6.3 Big-Theta notasyonu

Sıkı sınır, fonksiyonun gerçek seviyesini gösterir. Big-O'da bir fonksiyon kendisinden yüksek dereceli bir şeyle, Big-Omega'da düşük dereceli bir şeyle gösterilebilir; Big-Theta'da ise gerçekten neyse o gösterilir. Tanım (ekrandan, 01:25:00):

$$0 \le c_1\cdot g(n) \le f(n) \le c_2\cdot g(n), \quad \forall n \ge n_0 > 0,\ c_1>0,\ c_2>0 \ \Rightarrow\ f(n) \in \Theta(g(n))$$

Grafikte $f(n)$, aynı $g(n)$ fonksiyonunun iki farklı katı arasında kalır: $n_0$'dan sonra $c_2 g(n)$ hep altında ya da eşit, $c_1 g(n)$ hep üstünde ya da eşit olur (hoca adlandırmayı karıştırdı ama hangi sabite $c_1$, hangisine $c_2$ denildiğinin önemi olmadığını söyledi). $g(n)$ değişmez, yalnız çarpanlar değişir. Yani $f$ aynı anda hem $O(g(n))$ hem $\Omega(g(n))$ şartını sağlamalıdır.

**Örnek: $f(n)=4n^2+2n \in \Theta(n^2)$ mi?** (ekrandan, 01:25:00)

$$0 \le c_1 n^2 \le 4n^2+2n \le c_2 n^2$$

- Birinci şart: $c_1 n^2 \le 4n^2+2n$. $c_1=4$ alınırsa $4n^2 \le 4n^2+2n$ olur; $n$ pozitif olduğundan her zaman sağlanır. $n_0=1$ için $4 \le 6$.
- İkinci şart: $4n^2+2n \le c_2 n^2$. $c_2=6$ alınırsa $4n^2+2n \le 4n^2+2n^2$, yani $n \le n^2$ olur; pozitif tam sayılar için her zaman sağlanır.

$c_1=4$, $c_2=6$, $n_0=1$ ile iki şart birlikte sağlandığından $4n^2+2n \in \Theta(n^2)$'dir.

**$\Theta(n^3)$ ya da $\Theta(n)$ olabilir mi?** Hayır.

- $\Theta(n^3)$ için $c_1 n^3 \le 4n^2+2n$ gerekir. Bir noktadan sonra $n^3$ terimi $n^2$'yi geçer; bu şart hiçbir zaman sürekli sağlanamaz.
- $\Theta(n)$ için $4n^2+2n \le c_2 n$ gerekir. Büyük bir $c$ seçilerek bir süre götürülebilir, ama belli bir noktadan sonra $n^2$ terimi $n$'i geçer ve şart bozulur.

Sonuç: sıkı sınırda ifadenin en yüksek terimine birebir denk olan fonksiyon kullanılmalıdır.

## 7. En İyi, En Kötü ve Ortalama Durum

Bir algoritma tasarlanırken en önemli işlerden biri en iyi durum (best case), en kötü durum (worst case) ve ortalama durum (average case) karmaşıklıklarını hesaplamaktır (ekrandan, 01:30:00).

### 7.1 En büyük elemanı bulma (findMax)

Kod (ekrandan, 01:35:00):

```c
int findMax(int n, int a[])
{
    int i, max;
    max = a[0];
    for (i = 1; i < n; i++)
    {
        if (a[i] > max)
            max = a[i];
    }
    return max;
}
```

Komut komut saymak yerine en çok tekrarlanan işlem seçilir. Algoritmanın yükü döngüdedir; döngüde en sık yapılan iş `a[i] > max` karşılaştırmasıdır. Bu, algoritmanın temel işlemidir (basic operation). $C(n)$ karşılaştırma sayısı olmak üzere:

$$C(n) = \sum_{i=1}^{n-1} 1 = n-1 \ \Rightarrow\ O(n)$$

**Soru:** Bu algoritmanın en iyi durumu nedir? **Cevap (bir öğrenci):** En iyi durumu ile en kötü durumu aynıdır. Hoca doğruladı: en büyük elemanı bulmak için dizinin sonuna kadar bakmak zorunludur.

Ortalama durum "ortalamayı almak" anlamına gelmez; istatistiksel olarak beklenen durumu gösterir. Örneğin en büyük eleman beşinci adımda bulunup çıkılabilseydi ortalama durum farklı olurdu. Ama findMax'ta en büyük elemanın bulunduğu ancak dizinin sonunda anlaşılır. Bu yüzden en iyi, en kötü ve ortalama durum $n$'dir ve algoritmanın tamamı için $\Theta(n)$ denebilir (ekrandan, 01:40:00).

Hoca findMax için $O(n)$, $\Omega(n)$ ve $\Theta(n)$'nin üçünün de doğru olduğunu söyledi: en az $n$ adım sürer ($\Omega(n)$), en çok $n$ adım sürer ($O(n)$), aşağısı ya da yukarısı olmadan tam $n$ adım sürer ($\Theta(n)$). Kitaplarda üçü de görülebilir.

> **Hocanın vurgusu:** findMax için $\Theta(n)$ demek algoritmanın özelliğini en iyi gösteren ifadedir; bunu gören, bütün durumlarda karmaşıklığın $n$ olduğunu hemen anlar.

### 7.2 Durum kavramları: bir dizide eleman arama

Hoca kavramları bir dizide $x$ sayısını aramak üzerinden açıkladı:

- En iyi durum: ilk bakılan eleman aranan elemandır; 1 adım.
- En kötü durum: aranan eleman dizinin sonundadır (ya da hiç yoktur); $n$ adım.
- Ortalama durum: aranan eleman 3., 5. ya da $n$. sırada olabilir; bütün bu durumlar için beklenen adım sayısı.

### 7.3 Sıralı arama (sequential search)

Sırasız bir dizide $x$ aranır; elemanlara tek tek bakılır, bulununca durulur. Hocanın yazdığı algoritma $i=0$'dan başlayıp elemanları sırayla karşılaştırır; eleman bulunursa adresini (indisini), bulunamazsa $-1$ döndürür.

<!-- BELİRSİZ: Sıralı arama kodunun tahtadaki tam hali karelerde görünmüyor; yalnız altyazıdaki anlatım aktarıldı. -->

- En iyi durum: karmaşıklık 1. Aranan eleman ilk elemandır.
- En kötü durum: karmaşıklık $n$. Örneğin aranan 9 dizide yoksa bütün elemanlara tek tek bakılır.

**Ortalama durum** (ekrandan, 01:45:00 ve 02:00:00):

- Aranan elemanın dizide olma (başarılı arama) olasılığı $p$, $0 \le p \le 1$.
- Elemanın $i$. sırada olma olasılığı $p/n$.
- Eleman 1. sıradaysa 1, 2. sıradaysa 2, ..., $n$. sıradaysa $n$ karşılaştırma yapılır.
- Eleman dizide yoksa (olasılık $1-p$) $n$ karşılaştırma yapılır.

$$C_{avg}(n) = \left[1\cdot\frac{p}{n} + 2\cdot\frac{p}{n} + \dots + n\cdot\frac{p}{n}\right] + n(1-p) = \frac{p}{n}\,(1+2+\dots+n) + n(1-p)$$

- Başarılı arama ($p=1$): $\frac{1}{n}\cdot\frac{n(n+1)}{2} + 0 = \frac{n+1}{2}$.
- Başarısız arama ($p=0$): $n\cdot 1 = n$.

Her iki durumda da $C_{avg} = O(n)$'dir.

> **Ders sonrası not:** Hoca başarılı arama sonucunu sözlü anlatırken altyazıda "$n-1$, 2" gibi geçiyor; tahtadaki doğru sonuç $\frac{n+1}{2}$'dir (ekrandan, 02:00:00).

Aradan sonra hoca sıralı aramanın gösterimini toparladı. Eleman 1 aramada da, $n/2$ aramada da, $n$ aramada da bulunabilir. Üst sınır $O(n)$, alt sınır $\Omega(1)$'dir. Ancak karmaşıklık koşula göre 1 de $n$ de olabildiği için algoritmanın tümü için $\Theta$ kullanılamaz. En kötü durumda bütün elemanlara bakmak gerektiği için "sıralı aramanın en kötü durumu $\Theta(n)$'dir" denebilir. Karmaşıklığı belirtmek için normalde $O(n)$ demek yeterlidir.

## 8. Sık Kullanılan Toplamlar

Karmaşıklık hesabında sık karşılaşılan toplamlar:

- Bir alt sınırdan üst sınıra kadar sabit bir iş yapılıyorsa ($l \le u$):
$$\sum_{i=l}^{u} 1 = u - l + 1$$
- İç içe iki döngüde iç döngü $i$ kez dönüyorsa (önce 1, sonra 2, ..., en son $n$ işlem):
$$\sum_{i=1}^{n} i = \frac{n(n+1)}{2} \approx \frac{n^2}{2}$$
- Daha az kullanılan kareler toplamı:
$$\sum_{i=1}^{n} i^2 = \frac{n(n+1)(2n+1)}{6} \approx \frac{n^3}{3}$$

Başka toplamlar çıkarsa hesaplanarak kullanılabilir.

## 9. Sık Rastlanan Büyüme Dereceleri

Hoca sık rastlanan algoritmaların büyüme derecelerini bir tabloyla verdi (ekrandan, 02:05:00; son iki satır ve üstel satır altyazıdan):

| Tanım | Büyüme derecesi | Örnek |
|---|---|---|
| Sabit (constant) | $1$ | $a=b+c$; iki sayının küçüğünü bulmak; $O(1)$ |
| Logaritmik (logarithmic) | $\log N$ | İkili arama; $O(\log_2 N)$ |
| Doğrusal (linear) | $N$ | findMax (tek döngü) |
| Doğrusal-logaritmik (linearithmic) | $N\log_2 N$ | Merge sort, heap sort (böl ve yönet) |
| Karesel (quadratic) | $N^2$ | İç içe iki döngü; selection sort |
| Kübik (cubic) | $N^3$ | İç içe üç döngü; matris çarpımı |
| Üstel (exponential) | $2^N$ | Bütün olasılıkları deneyen arama (exhaustive search) |

- Sabit: 3, 10 ya da 30 adım sürebilir, ama $n$'e bağlı değildir ve $n$ ile büyümez.
- Logaritmik: ikili aramada başta $n$ eleman, sonra $n/2$, sonra $n/4$ eleman kalır ve bu 1'e kadar sürer. Her adımda ikiye bölündüğü için en çok $\log n$ adım yapılır.
- Doğrusal-logaritmik: heap sort'ta heapify işlemi $\log n$'dir; bu $n$ kez yapılınca $n\log n$ olur.
- Üstel: hocanın örneği sırt çantası (knapsack) problemidir. Farklı fiyat ve ağırlıkta $n$ eşya vardır ve en çok 10 kilo alınabilir; amaç taşınan değeri en büyük yapmaktır. Bir yol, bütün seçim olasılıklarını tek tek denemektir (birinci eşyayı al ya da alma, ikinciyi al ya da alma ...). Bu yaklaşımın karmaşıklığı $2^n$'dir. Hoca dinamik programlama ile daha iyi bir çözümün ileride görüleceğini söyledi. Tablodaki gibi $n=100$ için $2^n$ yaklaşık $4\times10^{13}$ yıl sürer; bu algoritmalar gerçek zamanda çözülemez.

> **Ders sonrası not:** Hoca $2^n$ karmaşıklıklı kaba kuvvet çözümü için "non-deterministik polinomsal algoritma" ifadesini kullandı. Büyük olasılıkla kastedilen, sırt çantası probleminin (karar biçimi) NP-tam bir problem olduğu ve bilinen polinom zamanlı bir çözümünün olmadığıdır; $2^n$ karmaşıklıklı bir algoritma kendi başına "NP algoritması" sayılmaz.

> **Hocanın vurgusu:** Bu karmaşıklıkları ezberlemek gerekmez. $n$'e bağlı olmayan işin 1, ikiye bölünerek ilerleyenin $\log n$, ikiye bölünerek ilerleyip $n$ kez yapılanın $n\log n$, her durumu deneyenin $2^n$ olduğunu bilmek önemlidir. Algoritmanın çalışma şekli bilinirse karmaşıklık rahatça söylenebilir.

## 10. İki Mülakat Sorusu

Hoca, ilk derste de sorduğu ve büyük bir teknoloji şirketinin staj mülakatında sorulmuş iki soruyu tartıştırdı.

### 10.1 Kareleri alınmış sıralı dizi

Negatif ve pozitif sayılardan oluşan, büyükten küçüğe sıralı bir dizinin elemanlarının kareleri alınıyor. Negatif sayılar kare alınınca pozitif olduğu için sıra bozuluyor. Dizi yeniden (büyükten küçüğe) sıralı hale nasıl getirilir? $n\log n$'lik genel bir sıralama istenmiyor, çünkü dizinin bir sırası zaten var.

Tahtadaki son örnekte dizi $[13, 9, 7, 0, -8, -11, -14]$, kareleri $[169, 81, 49, 0, 64, 121, 196]$'dır (ekrandan, 02:15:00).

<!-- BELİRSİZ: Tahtadaki dizide bir eleman önce -10 (karesi 100), sonra altyazıya göre -11 (karesi 121) yapıldı; karedeki yazı üst üste karalanmış. -->

Öğrencilerden gelen öneriler:

- Negatif kısmın başladığı yeri bir değişkene kaydetmek. Hoca bunun tek başına yetmediğini, asıl istenenin sıralama olduğunu hatırlattı.
- Bir öğrenci iki uçtan $i$ ve $j$ işaretçileriyle başlayıp uçları karşılaştırmayı ve yer değiştirmeyi önerdi. Hoca bu yolu tahtada denedi: yer değiştirmelerle en küçük eleman sona atılabiliyor, ama bir tur sonunda 64 ile 49 gibi elemanların sırası düzelmiyor. Tur tekrarlanırsa karmaşıklık $O(n)$'i aşıyor. Hoca fikri yine de güzel buldu.
- Ortadan başlayıp sona doğru gitmek önerildi; ama ortanın nerede olduğu bilinmiyor.

Hocanın verdiği çözüm: Mülakatta sorulması gereken soru "yardımcı dizi kullanabilir miyim?" sorusudur; bu tür sorularda buna genelde izin verilir. Çözüm bir merge işlemidir. İki işaretçi kullanılır; biri dizinin başından, biri sonundan başlar. Her adımda iki işaretçideki değerlerden büyük olan yeni diziye yazılır ve o işaretçi ilerletilir:

- 196 ile 169: 196 yazılır.
- 169 ile 121: 169 yazılır.
- 121 ile 81: 121 yazılır.
- 81 ile 64: 81 yazılır.
- 64 ile 49: 64 yazılır.
- 49 ile 0: 49 yazılır; en sonunda 0 yazılır.

Sonuç $[196, 169, 121, 81, 64, 49, 0]$'dır (python ile doğrulandı). Karmaşıklık $O(n)$'dir.

### 10.2 Aynı anda açık en fazla parantez sayısı

Bir matematiksel ifadede açma ve kapama parantezleri vardır. İfade boyunca herhangi bir anda açık olan en fazla parantez sayısı isteniyor (ekrandan, 02:25:00). Örneğin üç parantez açılıp ikisi kapanırsa o ana kadar en fazla 3 parantez açık olmuştur; kalan bir açık parantezin üstüne yenileri açılırsa sayı yeniden artar ve daha büyük bir değer görülürse en büyük değer güncellenir (hocanın tahtadaki örneğinde en büyük değer önce 3, sonra 4 oldu).

Çözüm: yığın (stack) kullanılır. Açma parantezleri kapama gelene kadar yığında tutulur; bir yandan da o ana kadarki en büyük derinlik tutulur ve güncellenir.

**Soru (bir öğrenci):** Yığın kullanmaya gerek var mı, sayarak yapılamaz mı? **Cevap:** İfade matematiksel bir ifade olduğu için ")a+b(" gibi hatalı ifadeler de yakalanmalıdır. Yığın kullanmanın sebebi parantezlerin hem sırasını hem sayısını birlikte denetlemektir. Sayaçla da yapılabilir, ama bu denetimi sayaçla yapmak gereksiz iş çıkarır.

Hoca bu tür soruların sınıf seviyesinde çözülebilir olduğunu, biraz zorlanarak cevaplanabileceğini söyledi ve öğrencileri büyük şirketlerin mülakatlarında şanslarını denemeye teşvik etti.

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00): Aşağıdaki kod parçasında her işlem türünün kaç kez yapıldığını bulun ve toplam işlem sayısını yazın.

```c
int count = 0, i, n;
for (i = 0; i < n; i++)
    if (a[i] == 0)
        count++;
```

> **Çözüm (derste verildi):** Değişken tanımı 3, atama 2, `i<n` karşılaştırması $n+1$, `a[i]==0` karşılaştırması $n$, dizi erişimi $n$, artırma $n$ ile $2n$ arası. Toplam $4n+6$ ile $5n+6$ arası.

**Soru 2** (derste sözlü, 00:37:50): $n=10^8$ için $n^2$ karmaşıklıklı bir algoritma (işlem başına 1 ns) ne kadar sürer?

> **Çözüm (derste verildi):** $10^{16}$ ns $=10^7$ s, yaklaşık 115.7 gün (ekrandan, 00:40:00).

**Soru 3** (ekrandan, 01:05:00): $2n+10 \in O(n)$ olduğunu gösterin.

> **Çözüm (derste verildi):** $2n+10 \le c\,n \iff 10 \le (c-2)n$. $n_0=1$, $c=12$ ile sağlanır; $n=8$ için $96 \ge 26$, $n=2$ için $24 \ge 14$.

**Soru 4** (derste sözlü, 01:05:29): $2n+10$, $O(n^2)$ ile gösterilebilir mi?

> **Çözüm (derste verildi):** Evet; örneğin $n_0=1$, $c=13$ ile $2n+10 \le c\,n^2$ sağlanır. Ama gereğinden büyük üst sınır vermek anlamsızdır.

**Soru 5** (derste sözlü, 01:10:32): $5n^2$, $\Omega(n)$, $\Omega(n^2)$ ve $\Omega(n^3)$ ile gösterilebilir mi?

> **Çözüm (derste verildi):** $\Omega(n)$: evet ($n_0=1$, $c \le 5$). $\Omega(n^2)$: evet ($c=4$). $\Omega(n^3)$: hayır; $5 \ge c\,n$ büyüyen $n$ için sağlanamaz.

**Soru 6** (ekrandan, 01:25:00): $4n^2+2n \in \Theta(n^2)$ olduğunu gösterin. $\Theta(n^3)$ ya da $\Theta(n)$ olabilir mi?

> **Çözüm (derste verildi):** $c_1=4$: $4n^2 \le 4n^2+2n$; $c_2=6$: $4n^2+2n \le 6n^2 \iff n \le n^2$; $n_0=1$. $\Theta(n^3)$ olamaz (alt sınır bozulur), $\Theta(n)$ olamaz (üst sınır bozulur).

**Soru 7** (ekrandan, 01:35:00): findMax algoritmasının temel işlemi, karşılaştırma sayısı ve en iyi, en kötü, ortalama durum karmaşıklıkları nedir?

> **Çözüm (derste verildi):** Temel işlem `a[i] > max`; $C(n)=\sum_{i=1}^{n-1}1=n-1$; üç durum da $n$; $\Theta(n)$.

**Soru 8** (ekrandan, 02:00:00): Sıralı aramanın ortalama durum karşılaştırma sayısını, başarılı arama olasılığı $p$ cinsinden bulun.

> **Çözüm (derste verildi):** $C_{avg}=\frac{p}{n}\cdot\frac{n(n+1)}{2}+n(1-p)$; $p=1$ için $\frac{n+1}{2}$, $p=0$ için $n$; $O(n)$.

**Soru 9** (ekrandan, 02:15:00): Büyükten küçüğe sıralı, negatif sayılar da içeren bir dizinin elemanlarının kareleri alınıyor. Kareler dizisini $O(n)$ zamanda yeniden sıralayın. Örnek: $[13, 9, 7, 0, -8, -11, -14]$.

> **Çözüm (derste verildi):** Kareler $[169, 81, 49, 0, 64, 121, 196]$. Biri baştan biri sondan başlayan iki işaretçiyle, her adımda büyük olanı yeni diziye yazan merge işlemi: $[196, 169, 121, 81, 64, 49, 0]$; $O(n)$ zaman, $O(n)$ ek yer.

**Soru 10** (ekrandan, 02:25:00): Bir matematiksel ifadede herhangi bir anda açık olan en fazla parantez sayısını bulan algoritmayı tasarlayın.

> **Çözüm (derste ana fikri verildi):** Açma parantezleri yığına itilir, kapama gelince yığından çıkarılır; bir yandan da o ana kadarki en büyük yığın boyu tutulup güncellenir. Yığın, parantezlerin sırasının doğruluğunu da denetlemeyi sağlar. (Ara adım eklendi: kapama geldiğinde yığın boşsa ya da ifade sonunda yığın boş değilse ifade hatalıdır; tek geçiş, $O(n)$.)

## Dersin Toparlaması

Bu derste algoritmaların verimliliğinin çalışma süresi ölçülerek değil, girdi boyutu $n$'e bağlı adım sayısıyla değerlendirilmesi gerektiği görüldü. Satır satır sayma örneği, sabitlerin ve katsayıların büyük $n$ için önemsiz olduğunu; büyüme hızı tablosu ise asıl farkın derecede ($n$, $n\log n$, $n^2$, $2^n$) olduğunu gösterdi. Bu fikir Big-O (üst sınır), Big-Omega (alt sınır) ve Big-Theta (sıkı sınır) tanımlarıyla biçimselleştirildi ve $2n+10$, $5n^2$, $4n^2+2n$ örnekleriyle sabitlerin nasıl seçildiği gösterildi.

Ardından en iyi, en kötü ve ortalama durum kavramları findMax ve sıralı arama üzerinden işlendi; sık kullanılan toplamlar ve sık rastlanan büyüme dereceleri özetlendi. Ders, karelerin doğrusal zamanda sıralanması ve en derin parantez sayısı gibi mülakat sorularıyla analiz düşüncesinin uygulanmasıyla bitti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
