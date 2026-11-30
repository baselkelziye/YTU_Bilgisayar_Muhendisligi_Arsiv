# Ders 12 Çalışma Özeti

## Genel Konular

- Çember üzerinde nokta birleştirme deneyi
  - Akış diyagramı (ekrandan, 00:10:00): kullanıcıdan m ve s okunur, `i = 1` yapılır; j = 1..m döngüsünde `yi = (i * s) mod m`, `birlestir(yi, i)`, `i = yi` çalışır.
  - Çemberin üzerinde eşit aralıklı m nokta vardır (1, 2, ..., m; koordinatları bilinir). `birlestir(a, b)` a. ve b. noktalar arasına çizgi çeker. Her çağrıda bir önceki çizginin bittiği noktadan yeni çizgi başlar.
  - Farklı (m, s) çiftleri için ilginç desenler oluşur; ekranda 337 ile 10, 12, 14, 15, 19, 20, 22 ve 53 ile 2, 3, 35, 41, 51 değerlerinin çizimleri gösterildi (ekrandan, 00:15:00).
- Aynı mekanizma bir sayı üreteci olarak
  - Bazı s değerlerinde m noktanın hepsine uğranır, bazılarında yalnız bir kısmına. Tahtadaki 300 ile 12 → 150, 17 → 290, 19 → 300 sayıları hocanın "sallıyorum" dediği temsili değerlerdir (ekrandan, 00:20:00).
  - Her sayı yalnız bir öncekinden üretildiği için bir sayı tekrar gelirse dizi oradan aynen tekrarlanır: 3, 7, 19, 42, 3'ten sonra 7 gelir (ekrandan, 00:20:00).
  - Uyumlu (m, s) çiftinde dizinin bir turunda hiçbir sayı tekrar etmez; her sayının gelme olasılığı eşittir ve bir sonraki sayıyı tahmin etme olasılığı $1/m$ olur.
- Sözde rastgelelik (pseudo-random)
  - Bilgisayar deterministiktir; gerçek rastgele sayı üretemez, yalnız rastgelelik illüzyonu oluşturur.
  - m küçükse desen hemen fark edilir: m = 6 için 6, 1, 4, 3, 5, 2, 6, 1, 4, 3 dizisi (ekrandan, 00:35:00) zar oyununda tekrar eden bir örüntü olarak görülür. m = 600.000.000 gibi büyük bir değerde örüntüyü yakalamak pratikte imkânsızdır.
  - Üretilen büyük sayı doğrudan gösterilmez; örneğin zar için mod 6 alınarak gösterilir.
- Seed (çekirdek değeri)
  - Dizi hep aynı yerden başlarsa program her çalıştığında aynı zarlar aynı sırayla gelir. Çözüm her çalıştırmada dizinin farklı bir yerinden başlamaktır.
  - Başlangıç değeri $i_0$ seed'dir. C'de seed için 1 Ocak 1970'ten beri geçen saniye sayısı kullanılır (ekrandan, 00:45:00).
- Doğrusal eşlenik üreteç (LCG)
  - $R[n] = (a \cdot R[n-1] + c) \bmod m$, gerçek bir örnek: $a = 1366$, $c = 150889$, $m = 714025$ (ekrandan, 00:50:00).
- Aralığa indirgeme
  - 1..m arasında üretilen R'den 1..n aralığı ($m \gg n$): $K = (R \bmod n) + 1$; $R \bmod n$ 0..n-1 verir, +1 ile 1..n olur (ekrandan, 01:05:00).
  - Aynı işi x..y aralığı için yapmak öğrencilere bırakıldı.
- Deste karıştırma (1..52)
  - Saf yöntem: rastgele sayı üret, daha önce geldiyse yeniden üret. Sona doğru boş yer azaldığı için çağrı sayısı hızla artar (ekrandan, 01:10:00).
  - Hızlı yöntem: dizi sıralı başlar (1, 2, ..., 52); her adımda iki rastgele indis (örneğin 13 ve 17, sonra 12 ve 41) seçilip içerikleri yer değiştirilir. Adım başına maliyet sabittir (ekrandan, 01:20:00).
- Uniform ve normal dağılım
  - Uniform: her değerin gelme olasılığı eşittir (zar, kart).
  - Gerçek dünyadaki süreçler çoğunlukla normal (Gauss) dağılımlıdır: not dağılımı, hedefe atılan okların izleri. Ortalama $\mu$ ve standart sapma $\sigma$ ile ayarlanır (ekrandan, 01:20:00).
  - Ayrık örnek: 1..7 için oranlar %5, %10, %20, %30, %20, %10, %5 ise 1000 örnekte yaklaşık 50, 100, 200, 300, 200, 100, 50 adet gelir.
- Uniform üreteçten normal benzeri sayı
  - $a = uni(1, N)$, $b = uni(1, N)$, $c = \frac{a+b}{2}$ (ekrandan, 01:35:00). Uçlardaki değerler tek bir çiftle (c = 1 için a = b = 1, c = 100 için a = b = 100), ortadaki değerler çok sayıda çiftle elde edilir; dağılım ortada yığılır.
  - Diğer dağılımlar da (Bernoulli, Poisson vb.) uniform üreteçten türetilir.
- Robotun rastgele yürüyüşü
  - Başlangıç (x0, y0) ve adım sayısı N okunur; her adımda `r = random(1, 4)` ile yön seçilir ve iç içe if'lerle x ya da y bir artırılır/azaltılır (ekrandan, 01:45:00).
  - 8 yönde (ekrandan, 01:50:00): 1 → (x+1, y), 2 → (x+1, y+1), 3 → (x, y+1), 4 → (x-1, y+1), 5 → (x-1, y), 6 → (x-1, y-1), 7 → (x, y-1), 8 → (x+1, y-1).
  - if'siz çözümler: (1) x ve y için ayrı ayrı 1..3 arasında sayı üretip 2 çıkarmak (-1, 0, 1); (0, 0) hareketsiz durumu da çıkar. (2) 8 elemanlı dx ve dy tabloları tutup `r = random(1, 8)`, `x = x + dx[r]`, `y = y + dy[r]` yapmak.
- Monte Carlo ile $\pi$
  - Akış diyagramı (ekrandan, 02:20:00): N okunur, `S = 0`; i = 1..N döngüsünde `x = rand(0,1)`, `y = rand(0,1)`; `x*x + y*y < 1` ise `S = S + 1`; sonunda `S / N` yazdırılır.
  - (x, y) birim karede rastgele bir noktadır; koşul noktanın birim çeyrek dairenin içinde olduğunu sınar. $S/N \approx \pi/4$, dolayısıyla $4S/N \approx \pi$. N büyüdükçe yaklaşım iyileşir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bilgisayarlarda gerçek rastgele sayı üretilemez
  - Yalnız sözde rastgelelik mümkündür. Rastgelelik illüzyonu tamamen m'nin büyüklüğüne bağlıdır; tahmin edilebilirlik $1/m$'ye iner.
  - Hoca "gerçek rastgelelik nasıl üretilir" sorusunu araştırılması gereken güzel bir konu olarak bıraktı.
- Seed değişmezse rastgelelik bozulur
  - Dizi uzun olsa da her çalıştırmada ilk zarlar aynı gelir; bu yüzden seed zamana bağlanır.
- Her sayı yalnız bir öncekine bağlıdır
  - Bir değer tekrar ederse ardından gelen bütün dizi tekrar eder.
- Ölçeklenebilir kod
  - Yön sayısı arttıkça satır sayısı artan if zinciri yerine tablo (dx, dy) ya da aritmetik kullanılmalıdır.
- Karıştırmada sabit maliyet
  - Yer değiştirme yöntemi her adımda aynı sürede çalışır; "daha önce geldi mi" kontrolüne dayalı yöntem sona doğru yavaşlar.

## Kısa Tekrar Notları

- `yi = (i * s) mod m; i = yi` bir sayı üretecidir; uygun (m, s) ile uzun ve tekrarsız bir dizi verir.
- Tekrar eden bir değer, dizinin oradan aynen tekrarlanması demektir.
- Tahmin olasılığı $1/m$; m büyükse dizi rastgele görünür.
- Seed = başlangıç değeri; C'de zamana (1.1.1970'ten beri saniye) bağlanır.
- LCG: $R[n] = (a R[n-1] + c) \bmod m$; örnek $a = 1366$, $c = 150889$, $m = 714025$.
- 1..n aralığı: $(R \bmod n) + 1$.
- Deste karıştırma: iki rastgele indisin içeriğini değiştir, tekrarla.
- Uniform: hepsi eşit olasılıklı; normal: ortada yığılma, $\mu$ ve $\sigma$.
- İki uniform sayının ortalaması ortada yığılan bir dağılım verir.
- Rastgele yürüyüşte if yerine dx/dy tablosu.
- Monte Carlo: $4 \cdot S/N \approx \pi$.

## Detaylı Açıklamalar

- Dersin başında hoca bir akış diyagramı çizdi: m ve s okunur, i = 1'den başlanır, m kez `yi = (i * s) mod m` hesaplanır, i ile yi noktaları birleştirilir ve i = yi yapılır. Çemberin üzerindeki m nokta eşit aralıklıdır ve her birinin koordinatı bilinir; `birlestir(2, 5)` 2. ve 5. noktaları birleştirir, ardından 5 ile başka bir nokta, sonra o nokta ile bir sonraki birleştirilir. Ekranda paylaşılan tabloda m = 337 ve m = 53 için farklı s değerlerinin ürettiği desenler gösterildi. Hoca desenlerin kendisinin değil, arkasındaki fikrin önemli olduğunu söyledi.
- Fikir şudur: bazı (m, s) çiftleri için süreç m noktanın hepsine uğrar. Bu, 1 ile m arasındaki sayıların karışık bir sırada, hiçbiri tekrar etmeden üretildiği anlamına gelir. Her sayı yalnız bir önceki sayıdan hesaplandığı için bir değer tekrar ettiği anda dizi oradan itibaren aynen tekrarlanır. Hoca bunu 3, 7, 19, 42, 3, ? sorusuyla gösterdi: cevap 7'dir, ardından 19 gelir. Dizinin uzunluğu (periyodu) m ise bir turda her sayı tam bir kez geçer, her sayının gelme olasılığı eşittir ve bir sonraki sayıyı tahmin etme olasılığı $1/m$'dir. Karşı örnek olarak hoca, sayıların yarısı 3 olsaydı tahmin şansının %50 olacağını söyledi.
- Bu mekanizma bilgisayarların "aklından sayı tutma" yoludur. Ancak dizi deterministiktir: m = 6 için 6, 1, 4, 3, 5, 2 dizisi kendini tekrar eder ve bir tavla oyununda kullanıcı bunu hemen fark eder. m'yi örneğin 600 milyon yapınca örüntünün fark edilmesi pratikte imkânsızlaşır. Arka planda büyük bir sayı üretilir ve kullanıcıya mod 6 alınmış hali zar olarak gösterilir.
- İkinci sorun başlangıç noktasıdır. i hep 1'den başlarsa programı her çalıştırdığınızda aynı zarlar aynı sırada gelir. Çözüm her çalıştırmada dizinin başka bir yerinden başlamaktır. Bu başlangıç değerine seed (çekirdek) denir. Hoca C'nin seed için 1 Ocak 1970'ten beri geçen saniyeyi kullandığını söyledi; program farklı anlarda çalıştırıldıkça farklı başlangıç değerleri elde edilir.
- Sohbetten gelen bir soruda, ilk zar 2 geldiyse ikincisinin 2 gelip gelemeyeceği soruldu. Hoca, üretecin içindeki büyük sayının ardışık olarak tekrar etmediğini, ama zar bu sayının mod 6 alınmış hali olduğu için zar değerinin art arda aynı gelebileceğini açıkladı.
- Gerçekte kullanılan bir üreteç olarak doğrusal eşlenik üreteç tahtaya yazıldı: $R[n] = (a \cdot R[n-1] + c) \bmod m$, $a = 1366$, $c = 150889$, $m = 714025$. Hoca bunun yaklaşık 714 bin uzunluğunda bir çevrim verdiğini söyledi.

> **Ders sonrası not:** Altyazıda c değeri "889" gibi duyuluyor; tahtada 150889 yazıyor (ekrandan, 00:50:00). Bu parametrelerle üretecin periyodu tam 714025'tir (python ile doğrulandı). Ayrıca C'de seed kendiliğinden zamana bağlanmaz; hocanın kastettiği büyük olasılıkla programcının genellikle yaptığı `srand(time(NULL))` çağrısıdır ve `time` 1 Ocak 1970'ten beri geçen saniyeyi döndürür.

> **Ders sonrası not:** `yi = (i * s) mod m` biçiminde (c = 0) üreteçte değerler 0..m-1 arasındadır; 0'a düşülürse dizi 0'da kalır. Bu yüzden en fazla m-1 farklı değer görülür (örneğin m = 337 asal ve s = 10 için 336). Hocanın "m farklı sayının hepsi" ifadesi yaklaşık olarak anlaşılmalıdır (python ile doğrulandı).

- Rastgele sayılar oyunlar ve simülasyonlar gibi olasılık içeren her yerde gerekir; bilgisayar deterministik (belirlenimci) bir yapı olduğu için stokastik süreçler bu üreteçlerle simüle edilir.
- Aralığa indirgeme: 1..m'den gelen R'yi 1..n'e çekmek için $K = (R \bmod n) + 1$ kullanılır. x..y (örneğin 49..98) aralığı öğrencilere bırakıldı.
- Deste karıştırmada ilk akla gelen yol, 1..52 arasında sayı üretip daha önce üretilmişse atmaktır. Sayıların çoğu üretildikten sonra yeni bir sayıya ulaşmak için çok sayıda çağrı gerekir; çağrı sayısı grafiği sona doğru dikleşir. Daha iyi yol: dizi 1, 2, ..., 52 olarak başlar, iki rastgele indis i ve j seçilir ve içerikleri değiştirilir; bu birçok kez (örneğin 50 kez) tekrarlanır. Her adım sabit sürede biter.
- Normal dağılım: Hoca öğrencilere notların uniform dağılıp dağılmayacağını sordu; cevap, ortada yığılan çan eğrisiydi. Normal dağılımın ortalaması ve varyansı/standart sapması vardır; dar ya da geniş olabilir. Duvardaki kırmızı noktaya binlerce ok atıldığında izlerin merkezde yoğun, dışa doğru seyrek olması da normal dağılım örneğidir. Ayrık bir örnekte 1..7 arasındaki değerlerin oranları %5, %10, %20, %30, %20, %10, %5 ise 1000 örnekte yaklaşık 50, 100, 200, 300, 200, 100, 50 adet görülür.
- Normal dağılımdan sayı üretmek için ayrı bir mekanizma gerekmez: iki uniform sayı a ve b üretilip $c = (a+b)/2$ alınır. Öğrencilere 5 dakika düşünme süresi verildi. Açıklama: 1..100 aralığında c = 1 için yalnız a = b = 1, c = 100 için yalnız a = b = 100 vardır, ama c = 50 için çok sayıda (a, b) çifti vardır. Bu yüzden ortadaki değerler daha sık gelir.

> **Ders sonrası not:** Hoca iki uniform sayının ortalamasının normal dağılım verdiğini söyledi. Tam olarak bu ortalama üçgen biçimli bir dağılımdır (örneğin 1..100 için a + b = 101 toplamını 100 çift, 2 ve 200 toplamlarını birer çift verir; python ile sayıldı). Daha çok uniform sayının ortalaması alındıkça dağılım normale yaklaşır (merkezi limit teoremi).

- Rastgele yürüyüş: Robot (x0, y0)'dan başlar ve N adım atar; her adımda dört yönden biri eşit olasılıkla seçilir. Akış diyagramında `r = random(1, 4)` ve iç içe kararlar vardır: 1 → x+1, 2 → y+1, 3 → x-1, 4 → y-1. Hoca önce yön değişkenine y dediğini, bunun koordinat y ile karıştığını fark edip r olarak düzeltti. 8 yönde her yön için ayrı if gerekir; yön sayısı 16 ya da 48 olursa kod büyür. Öğrencilere if kullanmadan çözüm soruldu.
- Sohbetten gelen çözüm: x ve y için ayrı ayrı 1..3 arasında sayı üretilip 2 çıkarılır; böylece her biri -1, 0 ya da 1 olur. Bu 9 durum verir, biri (0, 0) hareketsizliğidir; hoca bunun ayrıca çıkarılabileceğini ama kalmasının büyük sorun olmadığını söyledi. Hocanın gösterdiği ikinci yol: 2 satır × 8 sütunluk bir tablo (dx ve dy dizileri) tutmak, `r = random(1, 8)` üretmek ve `x = x + dx[r]`, `y = y + dy[r]` yapmak. Aşağıdaki C kodu derste yazılmadı; ajan tarafından yazılıp `gcc -Wall` ile derlendi ve çalıştırıldı:

```c
#include <stdio.h>
#include <stdlib.h>
#include <time.h>

int main(void) {
    /* indis 1..8 yonler; 0. eleman kullanilmiyor */
    int dx[9] = {0, 1, 1, 0, -1, -1, -1, 0, 1};
    int dy[9] = {0, 0, 1, 1, 1, 0, -1, -1, -1};
    int x, y, n, i, r;
    srand(time(NULL));
    printf("x0 y0 N: ");
    if (scanf("%d %d %d", &x, &y, &n) != 3) return 1;
    for (i = 1; i <= n; i++) {
        r = rand() % 8 + 1;          /* 1..8 */
        x = x + dx[r];
        y = y + dy[r];
        printf("%d: yon %d -> (%d, %d)\n", i, r, x, y);
    }
    return 0;
}
```

- Monte Carlo ile $\pi$: x ve y 0 ile 1 arasında gerçel sayılardır (0.23, 0.92 gibi). $x^2 + y^2 < 1$ ise nokta, merkezi orijinde olan birim çemberin birinci bölgedeki çeyreğinin içindedir. Çeyrek dairenin alanı $\pi/4$, birim karenin alanı 1 olduğu için $S/N \approx \pi/4$ olur. Öğrenciler bunu sohbetten buldu. N büyüdükçe sonuç $\pi/4$'e yaklaşır. Hoca $\pi$'nin irrasyonel olduğu için hiçbir yerde tam saklanamayacağını, ama dilenen doğrulukta yaklaşık hesaplanabileceğini söyledi ve dersin ilk haftalarındaki seri açılımı yöntemini hatırlattı. Aşağıdaki C kodu derste yazılmadı; akış diyagramından ajan tarafından yazıldı, `gcc -Wall` ile derlendi, N = 1.000.000 için $4S/N \approx 3.1408$ verdi:

```c
#include <stdio.h>
#include <stdlib.h>
#include <time.h>

int main(void) {
    long n, i, s = 0;
    double x, y;
    srand(time(NULL));
    printf("N: ");
    if (scanf("%ld", &n) != 1 || n <= 0) return 1;
    for (i = 1; i <= n; i++) {
        x = (double)rand() / RAND_MAX;   /* 0-1 araliginda */
        y = (double)rand() / RAND_MAX;
        if (x * x + y * y < 1)
            s = s + 1;
    }
    printf("S/N = %f\n", (double)s / n);
    printf("4*S/N = %f\n", 4.0 * s / n);
    return 0;
}
```

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
