# Ders 28 Çalışma Özeti

## Genel Konular

- Veri modelleme nedir
  - Modelleme, kabaca iki (ya da daha çok) değişken arasındaki ilişkiyi bulmaktır. Elde x'e karşı y değerlerini veren bir tablo (veri kümesi) vardır ve amaç bu ilişkiyi matematiksel bir ifadeyle anlatmaktır.
  - Derste kullanılan örnek veri: $(x, y)$ = (1, 3), (2, 4), (5, 7) (ekrandan, 00:15:00). Bakınca "x arttıkça y artıyor" denebilir; göz kararı çizilen bir doğru için $y = x + 3$ önerildi (ekrandan, 00:20:00).
  - Noktaların hepsi tek bir doğrunun üzerinde olmadığı için her modelin bir hatası vardır: gerçek değer ile modelin tahmini arasındaki dikey farklar.
- Modellemenin iki adımı
  - 1. Model ailesinin seçimi: $y = ax + b$, $y = ax$, $y = ax^2 + bx + c$, $y = \sin(ax) + e^{-bx}$ gibi bir aile seçilir (ekrandan, 00:20:00). Burada $x$ ve $y$ veriden gelir; $a$, $b$, $c$ bilinmeyen parametrelerdir.
  - 2. Parametre optimizasyonu: seçilen ailenin parametreleri, veriye en uygun olacak biçimde bulunur.
  - Model ailesi seçmenin bir algoritması yoktur; bir varsayımdır. Sezgiye, o veri üzerinde başkalarının kullandığı modellere ya da size verilen bilgiye dayanabilir.
- $y = ax$ modeli
  - Bu ailedeki bütün doğrular orijinden geçer; yalnız eğimleri ($a$) farklıdır. Örneğin 45 derecelik doğru $a = 1$, ters yöndeki $a = -1$, daha yatık olanlar $a = 0.5$, daha dik olanlar $a = 2$ gibi (ekrandan, 00:30:00).
  - Farklı $a$ değerleri farklı modellere karşılık gelir; derdimiz veriye en uyumlu $a$'yı bulmaktır.
- Hata fonksiyonu (kareler toplamı)
  - $\text{hata}(a) = \sum_{i=1}^{N} (y_i - a x_i)^2 = \sum_{i=1}^{N} (y_i - \hat{y}_i)^2$; $y_i$ gerçek değer, $\hat{y}_i$ modelin tahmini, $N$ nokta sayısıdır (ekrandan, 00:30:00).
  - Örnek veride $a = 2$ için tahminler 2, 4, 10; farkların kareleri 1, 0, 9; hata 10. $a = 1$ için tahminler 1, 2, 5; farklar 2, 2, 2; hata 12 (ekrandan, 00:35:00). $a = 0$ için hata çok büyüktür (74).
  - Hata yalnız $a$'ya bağlıdır (veri sabittir). $y = ax$ modeli ve kareler toplamı hatası için hata–$a$ grafiği önce azalan sonra artan bir paraboldür; aranan nokta en alt (minimum) noktadır.
  - Başa $1/N$ koymak eğrinin biçimini ve minimum yerini değiştirmez.
  - Farkların kendisi toplanmaz, çünkü artı ve eksi farklar birbirini götürür. Kareler ya da mutlak değerler toplanabilir. $y_i + a x_i$ gibi anlamsız bir ifade iyi bir hata ölçüsü değildir.
- Hata neden sıfıra inmeyebilir
  - Kareler toplamı negatif olamaz. Hatanın sıfır olması için her tahmin gerçek değere eşit olmalıdır; $y = ax$ için bu, bütün noktaların orijinden geçen tek bir doğru üzerinde olması demektir.
  - Örnek verideki noktalar orijinden geçen bir doğru üzerinde olmadığı için hiçbir $a$ sıfır hata veremez. $y = ax + b$ ile hata sıfırlanabilir, ama o zaman iki parametre ($a$ ve $b$) birlikte optimize edilmelidir.
  - Tek bir nokta olsaydı onun hata fonksiyonu ($h_1$, $h_2$, $h_3$) her zaman sıfıra inerdi. Toplam hata bu tek nokta parabollerinin toplamıdır ve en düşük noktası hepsine birden en iyi uyan $a$'dır (ekrandan, 01:15:00).
- Gradyan inişi (eğim düşümü)
  - Ölçeklenebilir yöntem: rastgele bir $a_0$ ile başla, adım adım iyileştir.
  - Bir noktadaki hatanın büyüklüğü gidilecek yönü söylemez: aynı hata değerinde bir fonksiyonda sağa, başka bir fonksiyonda sola gitmek gerekebilir.
  - Türev yönü söyler: türev negatifse $a$ artırılır, pozitifse azaltılır, yani türevin tersi yönüne gidilir.
  - Türevin büyüklüğü adım büyüklüğü hakkında fikir verir: minimumdan uzak, dik yerlerde türev büyüktür (büyük adım), minimuma yaklaştıkça küçülür (küçük adım), minimumda sıfırdır.
  - Güncelleme kuralı: $a_{t+1} = a_t - \alpha \, \nabla h(a_t)$; $\alpha$ öğrenme katsayısıdır ve kullanıcı tarafından verilir (0.01 gibi) (ekrandan, 01:05:00).
- Türev ve algoritma
  - $\nabla h(a) = \sum_{i=1}^{N} -2 x_i (y_i - a x_i)$ (ekrandan, 01:25:00). Türev $a$'ya göre alınır, çünkü $x$ ve $y$ veriden gelen sayılardır.
  - Akış şeması (ekrandan, 01:25:00): START; $N$, $\alpha$, $a$, $\varepsilon$ okunur; $i = 1..N$ döngüsünde $x[i]$, $y[i]$ okunur; $t = 100$, $i = 1$, $A[0] = a$; $t > \varepsilon$ olduğu sürece: $t = 0$, $j = 1..N$ için `t = t + -2*x[j]*(y[j] - A[i-1]*x[j])`, sonra $A[i] = A[i-1] - \alpha t$ ve $i$ bir artırılır; sonunda $A[i-1]$ yazdırılır.
  - Durdurma şartı olarak ya en fazla adım sayısı ya da ardışık $a$ değerleri arasındaki farkın küçülmesi kullanılabilir; farkın $\alpha \cdot$ türev olduğundan türevin $\varepsilon$'dan küçük olması şart olarak seçildi.
  - Ziyaret edilen bütün $a$ değerleri `A` dizisinde tutulur.
- İki parametre: $y = ax + b$
  - $h(a, b) = \sum_{i=1}^{N} (y_i - a x_i - b)^2$ (ekrandan, 01:30:00).
  - $a_{t+1} = a_t - \alpha \nabla h_a$, $b_{t+1} = b_t - \alpha \nabla h_b$; $\nabla h_a = \sum 2 (y_i - a x_i - b)(-x_i)$, $\nabla h_b = \sum 2 (y_i - a x_i - b)(-1)$ (ekrandan, 01:35:00).
  - Hata yüzeyi bir kasenin içi gibidir; yukarıdan bakınca iç içe elipsler görülür ve $(a_0, b_0)$'dan başlayan adımlar en derin noktaya ilerler.
- Konveks ve konveks olmayan hata fonksiyonları
  - Tek çukurlu (konveks) fonksiyonlarda nereden başlanırsa başlansın aynı minimuma varılır; optimizasyon kolaydır (ekrandan, 01:40:00).
  - Çok çukurlu fonksiyonlarda başlangıç noktası varılan minimumu belirler: yerel minimum bulunur, global olduğundan emin olunamaz. Çare: farklı rastgele başlangıçlarla birkaç kez çalıştırıp en düşük hatalı sonucu seçmek.
  - Her türlü veriye uyabilen esnek modellerin hata fonksiyonları böyle karmaşıktır.
- Yapay sinir ağlarıyla bağlantı
  - Yapay sinir ağlarının ağırlıkları bu derste konuşulan parametrelere karşılık gelir; rastgele ilk değerlerden başlanıp türeve göre adım adım güncellenir. Bu sürece eğitim denir; gerçek performans test aşamasında ortaya çıkar.

## Hocanın Özellikle Vurguladığı Kısımlar

- Modelleme iki adımdır: önce model ailesi seçilir (bir varsayım), sonra parametreler optimize edilir.
  - Model seçmenin kesin bir yolu yoktur; parametre bulma ise hata fonksiyonunu minimize etme problemidir.
- Türev, gidilecek yönü söyler; bu çok önemlidir.
  - Hatanın büyüklüğü yön hakkında bilgi vermez. Türevin işaretinin tersine gidilir, büyüklüğü de adımın büyüklüğünü ayarlar.
- Hata ölçüsü mantıklı seçilmelidir.
  - Farklar doğrudan toplanırsa birbirini götürür; kare ya da mutlak değer kullanılır.
- Konveks olmayan fonksiyonlarda gradyan inişi yalnız yerel arama yapar.
  - Bulunan minimum yeterince iyiyse sorun yoktur; geçen haftaki sezgisel algoritmalardaki "yeterince iyi çözüm" anlayışına benzer.
- Algoritma, öğrenilen C bilgisiyle yazılabilecek kadar basittir (iki döngü).
  - Farklı veri kümeleri, öğrenme katsayıları ve rastgele başlangıç noktalarıyla denenmesi, iki boyutta çizdirilmesi önerildi.

## Kısa Tekrar Notları

- Modelleme = değişkenler arasındaki ilişkiyi bulmak; adımlar: model ailesi seçimi + parametre optimizasyonu.
- $y = ax$: orijinden geçen doğrular ailesi, tek parametre $a$.
- Hata: $h(a) = \sum (y_i - a x_i)^2$; örnek veri (1,3), (2,4), (5,7) için $h(2) = 10$, $h(1) = 12$.
- Hata sıfır olamayabilir; sıfır için bütün noktalar modelin üretebileceği bir eğri üzerinde olmalı.
- Türev: $\nabla h(a) = \sum -2 x_i (y_i - a x_i)$.
- Güncelleme: $a_{t+1} = a_t - \alpha \nabla h(a_t)$; $\alpha$ öğrenme katsayısı.
- Dur: türev $\varepsilon$'dan küçük olunca ya da en fazla adım sayısına gelince.
- İki parametrede $a$ ve $b$ aynı anda, kendi kısmi türevleriyle güncellenir.
- Konveks: tek minimum, başlangıç önemsiz. Konveks değil: yerel minimum, birkaç rastgele başlangıç denenir.
- Yapay sinir ağı eğitimi aynı mantıkla (türeve göre adım adım) yapılır.

## Detaylı Açıklamalar

- **Modelin hatası ve kareler toplamı.** Elimizde $N$ tane $(x_i, y_i)$ noktası olsun. Seçtiğimiz model her $x_i$ için bir tahmin $\hat{y}_i$ üretir. Gerçek değerle tahmin arasındaki fark o noktadaki hatadır. Bütün noktaların hatasını tek bir sayıya indirmek için farkların kareleri toplanır: $h(a) = \sum_{i=1}^{N} (y_i - a x_i)^2$. Derste örnek veri (1,3), (2,4), (5,7) için tablo kuruldu (ekrandan, 00:35:00):

  | $x$ | $y$ | $\hat{y}$ ($a=2$) | $\hat{y}$ ($a=1$) | fark$^2$ ($a=2$) | fark$^2$ ($a=1$) |
  |---|---|---|---|---|---|
  | 1 | 3 | 2 | 1 | 1 | 4 |
  | 2 | 4 | 4 | 2 | 0 | 4 |
  | 5 | 7 | 10 | 5 | 9 | 4 |
  | | | | toplam | 10 | 12 |

  Yani $a = 2$, $a = 1$'den daha iyi bir modeldir. $a = 0$ için tahminlerin hepsi 0 olur ve hata $9 + 16 + 49 = 74$ gibi büyük bir değerdir.

- **Neden türev?** Hata–$a$ grafiğinde bir $a_0$ noktasında durduğumuzu düşünelim. Bu noktadaki hata değerini hesaplayabiliriz, ama aynı hata değerinden geçen iki farklı fonksiyon için birinde sağa, ötekinde sola gitmek gerekebilir. Türev ise fonksiyonun o noktada artan mı azalan mı olduğunu söyler. Minimuma inmek istediğimiz için türevin işaretinin tersine gideriz. Türevin büyüklüğü de minimumdan ne kadar uzakta olduğumuz hakkında kabaca bilgi verir; bu yüzden adım türevle orantılı alınır ve bir öğrenme katsayısı $\alpha$ ile ölçeklenir: $a_{t+1} = a_t - \alpha \nabla h(a_t)$.

- **Türevin hesabı.** Zincir kuralıyla $(y_i - a x_i)^2$'nin $a$'ya göre türevi $2 (y_i - a x_i) \cdot (-x_i)$ olur. Bütün noktalar için toplanınca $\nabla h(a) = \sum_{i=1}^{N} -2 x_i (y_i - a x_i)$ bulunur. Algoritmada bu toplam, her adımda $t = 0$'dan başlayıp $j$ döngüsüyle biriktirilir.

- **Algoritmanın C karşılığı.** Derste algoritma akış şeması olarak çizildi, C kodu yazılmadı. Aşağıdaki kod akış şemasına göre ajan tarafından yazıldı, `gcc -Wall` ile derlendi ve örnek veriyle ($\alpha = 0.01$, $a_0 = 0$, $\varepsilon = 0.01$) çalıştırıldı; 11 adımda $a \approx 1.5333$ bulundu (bu verinin kesin minimumu $46/30 \approx 1.5333$, hata $\approx 3.47$).

  ```c
  #include <stdio.h>
  #include <math.h>
  #define MAXADIM 10000
  int main(void) {
      double x[100], y[100], A[MAXADIM];
      int n, i, j;
      double alfa, a, eps, t;
      scanf("%d %lf %lf %lf", &n, &alfa, &a, &eps);
      for (i = 0; i < n; i++)
          scanf("%lf %lf", &x[i], &y[i]);
      A[0] = a;
      t = 100;            /* türev için büyük bir başlangıç değeri */
      i = 1;
      while (fabs(t) > eps && i < MAXADIM) {
          t = 0;
          for (j = 0; j < n; j++)
              t = t + -2 * x[j] * (y[j] - A[i - 1] * x[j]);
          A[i] = A[i - 1] - alfa * t;
          i++;
      }
      printf("adim sayisi: %d, a = %.4f\n", i - 1, A[i - 1]);
      return 0;
  }
  ```

  - Ders sonrası not: Tahtadaki akış şemasında döngü şartı $t > \varepsilon$ olarak yazıldı. Türev negatif olabildiği için (örnek veride $a_0 = 0$'da türev $-92$) bu şart döngüyü erkenden bitirir; şart türevin mutlak değeriyle ($|t| > \varepsilon$) yazılmalıdır. Kodda bu yüzden `fabs` kullanıldı ve ayrıca en fazla adım sınırı eklendi.

- **İki parametreli model.** $y = ax + b$ modeli orijinden geçme zorunluluğunu kaldırır ve çok daha fazla veriye uyabilir. Hata fonksiyonu $h(a, b) = \sum (y_i - a x_i - b)^2$ olur; $a$'ya göre türev öncekiyle aynı biçimdedir, $b$'ye göre türevde iç türev $-1$'dir. Algoritmada $t_a$ ve $t_b$ diye iki toplam birlikte biriktirilir ve $a$, $b$ aynı adımda güncellenir; kodda çok az değişiklik olur. Benzer biçimde $y = ax^2 + bx + c$ gibi üç parametreli modeller de kurulabilir.

- **Yerel ve global minimum.** Kare hatalı doğrusal modellerde hata fonksiyonu konvekstir; tek bir çukuru vardır. Daha karmaşık modellerde hata fonksiyonu birçok çukur içerir. Gradyan inişi başladığı noktaya yakın çukura iner; hangi aralıktan başlanırsa o aralığın minimumuna varılır. Bu yüzden birkaç rastgele başlangıç denenip en düşük hatalı sonuç seçilebilir. Yapay sinir ağlarının eğitimi de böyle yerel bir süreçtir; bulunan çözüm yeterince iyiyse kullanılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
