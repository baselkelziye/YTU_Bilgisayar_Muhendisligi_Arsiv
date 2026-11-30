# Ders 28 Genişletilmiş Notu: Veri Modelleme, Hata Fonksiyonu ve Gradyan İnişi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Modelleme nedir
- 2. Modellemenin iki adımı: model ailesi ve parametreler
- 3. y = ax modeli ve hata fonksiyonu
- 4. Hata ne zaman sıfır olabilir
- 5. Minimumu adım adım bulmak: türev ve güncelleme kuralı
- 6. Tek nokta hata fonksiyonları ve algoritmanın akış şeması
- 7. İki parametreli model: y = ax + b
- 8. Konveks ve konveks olmayan hata fonksiyonları
- 9. Yapay sinir ağlarıyla bağlantı
- Örnek Sorular
- Dersin Toparlaması

## 1. Modelleme nedir

Bu ders, dönemin konuları tamamlandıktan sonra, sınavla doğrudan ilgisi olmayan ama algoritmik düşünmeye katkı sağlayacak bir giriş dersi olarak işlendi. Konu veri modellemedir: en temel düzeyde bir yapı birkaç örnek üzerinden kurulur, sonra günümüzdeki yansımaları konuşulur. Ders bir çizim tahtası (beyaz tahta) üzerinde anlatıldı.

Modelleme, çok kabaca, bir şeyler arasındaki ilişkiyi bulmak diye tanımlanabilir. En basit durumda elimizde x'e karşı y değerlerini veren bir tablo vardır; bu tablo düzlemde noktalar olarak çizilebilir. Derste kullanılan tablo şudur (ekrandan, 00:15:00):

| $x$ | $y$ |
|---|---|
| 1 | 3 |
| 2 | 4 |
| 5 | 7 |

Amaç bu iki değişken arasındaki ilişkiyi bulmaktır. Veri tek boyutluysa bakarak bir şeyler söylenebilir: bu örnekte "x arttıkça y artıyor" gibi görünüyor. İlişkiyi tam olarak ifade etmek istersek göz kararı noktaların arasından bir doğru çizebiliriz; hoca bunun için $y = x + 3$ gibi bir ifade önerdi (ekrandan, 00:20:00). Bütün noktalar tek bir doğru üzerinde olmadığından bu doğrunun bir hatası vardır: her noktada gerçek değer ile doğrunun verdiği değer arasındaki dikey fark (tahtada yeşil çizgilerle gösterildi). $y = x + 3$ tamamen göz kararı bir tahmindi; asıl soru bu ilişkinin sistemli bir yolla bulunup bulunamayacağıdır.

## 2. Modellemenin iki adımı: model ailesi ve parametreler

Bir modeli bulmak için iki iş yapılır (ekrandan, 00:20:00):

- 1. Model ailesinin seçimi
- 2. Parametre optimizasyonu (modelin parametrelerinin bulunması)

### 2.1 Model ailesi

İlk adım bir tahminde bulunmak, yani bir model ailesi tanımlamaktır. Bu aslında bir varsayım, bir seçimdir. Tahtada dört örnek aile yazıldı:

- $y = ax + b$
- $y = ax$
- $y = ax^2 + bx + c$
- $y = \sin(ax) + e^{-bx}$

Bu ifadelerde $x$ ve $y$ (tahtada kırmızıyla altı çizilenler) elimizdeki veriden gelir. $a$, $b$, $c$ (yeşille işaretlenenler) ise bilinmeyen parametrelerdir. Bu dört aile yalnız örnektir; yazılabilecek ailenin sınırı yoktur.

Model ailesi seçmenin kesin bir algoritması yoktur. Bir model seçmek bir varsayımda bulunmak demektir. Seçim sezgiye, o veri kümesi üzerinde başkalarının yaptığı çalışmalarda kullanılan modellere ya da daha önce görülen örneklere dayanabilir; bu yüzden "ayakları yere basan" bir işlem değildir. Size en baştan "x ile y arasındaki ilişki şu modele uyar" denmiş olsa bile, bunu söyleyen kişi açısından bu yine bir varsayımdır.

### 2.2 Parametre optimizasyonu

Aile seçildikten sonra, içindeki bilinmeyen parametreler bulunmalıdır: $y = ax + b$ için $a$ ve $b$, $y = ax$ için yalnız $a$, ikinci derece polinom için $a$, $b$, $c$. Bu parametreler veriye göre bulunur; nasıl bulunacakları dersin geri kalanının konusudur.

## 3. y = ax modeli ve hata fonksiyonu

### 3.1 Ailenin üyeleri

Örnek olarak $y = ax$ ailesi seçildi. Bu seçimle de bir varsayım yapılmış olur: bu aileden oluşturulabilecek bütün modeller orijinden geçen doğrulardır. Tahtada farklı $a$ değerleri için doğrular çizildi (ekrandan, 00:30:00):

- 45 derecelik doğru $a = 1$'e karşılık gelir.
- Ters yöne eğik doğru $a = -1$'dir.
- Daha yatık bir doğru, örneğin $a = 0.5$.
- Daha dik bir doğru, örneğin $a = 2$.

$a$ değiştikçe farklı modeller elde edilir, ama hepsi orijinden geçmek zorundadır. Hangi $a$'nın seçileceği sorusunun cevabı: elimizdeki veriye en uyumlu olan $a$.

Hoca bunu dört noktalı bir çizimle gösterdi: noktaların yakınından geçen bir doğrunun hataları (noktalarla doğru arasındaki dikey parçalar) küçüktür; noktalardan uzaklaşan başka bir $a$ değerinin doğrusu ise bazı noktalarda çok büyük hatalar yapar. İki doğruyu birbirinden farklı kılan tek şey $a$ değeridir. En uygun $a$'nın yakınında hatalar küçük, ondan uzaklaştıkça büyüktür.

### 3.2 Hatanın tanımı

Hata, $a$'ya bağlı bir fonksiyon olarak tanımlanır (ekrandan, 00:30:00):

$$\text{hata}(a) = \sum_{i=1}^{N} (y_i - a x_i)^2 = \sum_{i=1}^{N} (y_i - \hat{y}_i)^2$$

Burada $N$ elimizdeki nokta sayısıdır. Her nokta için $x_i$, $a$ ile çarpılarak bir tahmin bulunur: $\hat{y}_i = a x_i$ ("y şapka", tahmin). $y_i$ ise gerçek değerdir. Hata, gerçek değerlerle tahminler arasındaki farkların karelerinin toplamıdır.

### 3.3 Sayısal örnek

Derste aynı tablo üzerinde $a = 2$ ve $a = 1$ için hata hesaplandı (ekrandan, 00:35:00).

$a = 2$ için model $y = 2x$'tir; tahminler $x$'lerin iki katıdır:

| $x$ | $y$ | $\hat{y} = 2x$ | $(y - \hat{y})^2$ |
|---|---|---|---|
| 1 | 3 | 2 | $1^2 = 1$ |
| 2 | 4 | 4 | $0^2 = 0$ |
| 5 | 7 | 10 | $(-3)^2 = 9$ |

Toplam: $\text{hata}(2) = 1 + 0 + 9 = 10$.

$a = 1$ için model $y = x$'tir; tahminler 1, 2, 5'tir:

| $x$ | $y$ | $\hat{y} = x$ | $(y - \hat{y})^2$ |
|---|---|---|---|
| 1 | 3 | 1 | $2^2 = 4$ |
| 2 | 4 | 2 | $2^2 = 4$ |
| 5 | 7 | 5 | $2^2 = 4$ |

Toplam: $\text{hata}(1) = 12$. (Hoca hesap sırasında bir an karıştırıp düzeltti; tahtadaki son değerler 4, 4, 4 ve toplam 12'dir.)

$a = 0$ için model her şeye 0 der; hoca bu durumda hatanın "kocaman" olduğunu söyledi. Hesaplanırsa $3^2 + 4^2 + 7^2 = 9 + 16 + 49 = 74$ olur (ara adım eklendi).

### 3.4 Hata–a grafiği

Hata değeri yalnız $a$'ya bağlıdır; $x$ ve $y$ verilmiş tablodan gelen sabitlerdir. Yatay eksene $a$, dikey eksene hata konursa, $a = 0$'da büyük, $a = 1$'de yaklaşık 12, $a = 2$'de yaklaşık 10 olan bir eğri elde edilir. $y = ax$ modeli ve kareler toplamı hatası için bu eğri önce azalan, sonra artan bir paraboldür (ekrandan, 00:35:00). Aranan $a$, eğrinin en alt noktasıdır: elimizdeki verilere göre hatası minimum olan $a$. Yani yapılan iş hata fonksiyonunu minimize etmektir.

Hatanın başına $1/N$ konabilir (ortalama hata); her şeyi aynı sayıya bölmek eğrinin biçimini ve minimumun yerini değiştirmez.

### 3.5 Neden farkların kareleri?

Farklar doğrudan toplanırsa artı ve eksi farklar birbirini götürebilir; bu yüzden kareleri alınır. Bunun yerine mutlak değerler de toplanabilir:

$$\text{hata}(a) = \sum_{i=1}^{N} |y_i - a x_i|$$

Hata ölçüsü için "illa böyle yapılacak" diye bir kural yoktur, ama tanım mantıklı olmalıdır. Örneğin $y_i + a x_i$ gibi bir ifade iyi bir hata ölçüsü olmaz.

> **Ek bilgi (derste anlatılmadı):** Farkların karelerinin toplamını en küçük yapan yönteme "en küçük kareler" denir. $y = ax$ modeli için minimum kapalı biçimde de bulunabilir: $a^* = \sum x_i y_i / \sum x_i^2$. Derste kullanılan veride bu $46/30 \approx 1.533$ ve en küçük hata yaklaşık $3.47$'dir; yani tahtadaki parabolün en alt noktası $a = 1$ ile $a = 2$ arasındadır.

## 4. Hata ne zaman sıfır olabilir

Hata eğrisi sıfıra değmiyor; negatif olamayacağı da açık, çünkü karelerin toplamıdır. Hoca, eğrinin sıfıra değebileceği bir durum olup olmadığını sordu.

**Soru:** Bir $a$ için hata nasıl sıfır olabilir? **Cevap:** Her $y$ değeri tahmine eşit olmalıdır. $y = ax$ modelinde bu, bütün noktaların orijinden geçen tek bir doğru üzerinde olması demektir.

Hoca bir öğrencinin "doğru üzerinde olmaları yeter" cevabını düzeltti: derste kullanılan üç nokta bir doğru üzerinde olsa bile, $y = ax$ için doğrunun orijinden geçmesi de gerekir. Bu veri ve bu model için hiçbir $a$ sıfır hata veremez. Noktalar orijinden geçen bir doğru üzerinde dizilmiş olsaydı (tahtada yeşil noktalarla gösterildi), o doğrunun eğimi sıfır hata verirdi.

**Soru:** $y = ax + b$ gibi bir model seçilirse hata sıfırlanabilir mi? **Cevap:** Olabilir, ama o durumda tek bir parametre değil, $a$ ve $b$ olmak üzere iki parametre birlikte optimize edilmelidir.

Kısacası hatanın sıfıra inip inemeyeceği hem veriye hem modele bağlıdır.

## 5. Minimumu adım adım bulmak: türev ve güncelleme kuralı

### 5.1 Yaklaşım

Hata fonksiyonunun minimum noktasını bulmak için matematikte birçok yöntem vardır. Derste en ölçeklenebilir olan yaklaşım anlatıldı; sayısal analiz derslerinde benzerleri görülür. Temel konu optimizasyondur: burada aranan optimum, hatanın minimum değeridir.

Fikir şudur: belli bir aralıktan rastgele bir başlangıç noktası $a_0$ seçilir ("sallanır"). Sonra bu noktanın özelliklerine, örneğin hatasına bakılarak adım adım iyileştirilir.

### 5.2 Hatanın büyüklüğü yön söylemez

Verilen bir $a_0$ için hata değeri hesaplanabilir; tablo elimizde olduğu için formülde yerine koymak yeter. Ama hatanın büyüklüğü bir sonraki adımda hangi yöne gidileceğini söylemez. Hoca bunu aynı noktadan geçen iki farklı eğriyle gösterdi (ekrandan, 00:55:00): mavi eğrideysek $a$'yı bir yöne, yeşil eğrideysek öbür yöne götürmek gerekir; ama iki durumda da $a_0$'daki hata değeri aynıdır.

### 5.3 Türev yönü söyler

$a_0$ noktasında teğet çizilince durum değişir.

**Soru:** Bu noktada mavi fonksiyonun türevi pozitif mi negatif mi? **Cevap:** Negatif. Yeşil fonksiyonun aynı noktadaki türevi ise pozitiftir.

Türev, fonksiyonun o noktada azalan mı artan mı olduğunu söyler. Minimuma doğru gitmek istediğimiz için türevin tersi yönüne gideriz: türev negatifse $a$ artırılır, pozitifse azaltılır.

> **Hocanın vurgusu:** Türev bize hangi yöne gitmemiz gerektiğini söylüyor; bu çok önemli.

### 5.4 Adımın iki bileşeni

Kurulmak istenen yapı $a_{t+1} = a_t + (\text{bir şey})$ biçimindedir: mevcut $a_t$'den bir sonraki $a_{t+1}$'e geçiş, örneğin $a_0 \to a_1 \to a_2 \to \dots$ diye minimuma yaklaşıp orada durmak. Bu hareketin iki bileşeni vardır (ekrandan, 01:00:00):

- 1. Yön: hangi tarafa gidilecek?
- 2. Büyüklük: ne kadar gidilecek?

Yön türevin tersi olarak belirlendi. Türev bir büyüklük de taşır, yani hem işareti hem büyüklüğü vardır.

### 5.5 Türevin büyüklüğü adımı ayarlar

Hoca, eğrinin dik bir yerindeki $a_0$'dan bir adım atılıp $a_1$'e gelinince türevin nasıl değiştiğini sordu.

**Soru:** $a_0$'dan $a_1$'e gidince türev azaldı mı, arttı mı? Tam minimum noktasında türev nedir? **Cevap:** Türevin büyüklüğü azalır; minimum noktasında türev sıfırdır.

Buna göre optimuma yaklaştıkça daha küçük adımlar atılmalıdır. Türevin kendi büyüklüğü bunu sağlayabilir: türev büyükse büyük olasılıkla minimumdan uzakta, dik bir yerdeyizdir ve büyük adım atmak uygundur; tabana yakınken türev zaten küçüktür. Türevin sıfır olduğu nokta aradığımız noktadır.

### 5.6 Öğrenme katsayısı

Türevin verdiği büyüklük fikrinin ölçeklenmesi gerekebilir. Bunun için bir çarpan eklenir: $\alpha$, öğrenme katsayısı. Böylece güncelleme mekanizması tamamlanır (ekrandan, 01:05:00):

$$a_{t+1} = a_t - \alpha \, \nabla h(a_t)$$

Burada $\nabla h(a_t)$, hata fonksiyonunun $a_t$ noktasındaki türevidir. Öğrenme katsayısı kullanıcı tarafından dışarıdan verilir: 0.01, 2, 5 gibi. Bu belirlendikten sonra algoritmanın bütün parçaları elimizdedir.

> **Ek bilgi (derste anlatılmadı):** Öğrenme katsayısı çok büyük seçilirse adımlar minimumun üzerinden atlayıp giderek büyüyebilir ve algoritma ıraksar. Derste kullanılan veriyle ajan tarafından yapılan denemede $\alpha = 0.01$ ile yöntem birkaç adımda yakınsadı, $\alpha = 0.04$ ile ıraksadı. Bu yüzden $\alpha$ genellikle küçük seçilir ve denenerek ayarlanır.

## 6. Tek nokta hata fonksiyonları ve algoritmanın akış şeması

### 6.1 Toplam hata, tek nokta hatalarının toplamıdır

Aradan sonra üç noktalı bir veri ve $y = ax$ modeli üzerinden devam edildi (ekrandan, 01:15:00). Hoca hata eksenine $h_1$, $h_2$, $h_3$ diye üç parabol çizdi; bunların hepsi tabana (sıfıra) değiyordu.

**Soru:** Bu üç eğri neyi ifade ediyor? **Cevap:** Elimizde yalnız o nokta olsaydı hata fonksiyonunun ne olacağını. Tek bir nokta varsa $y = ax$ modeliyle her zaman sıfıra inen bir hata fonksiyonu elde edilir; her nokta için ayrı bir optimum $a$ vardır.

Hata fonksiyonu açılınca bu açıkça görülür (ekrandan, 01:25:00):

$$h(a) = \underbrace{(y_1 - a x_1)^2}_{h_1(a)} + \underbrace{(y_2 - a x_2)^2}_{h_2(a)} + \underbrace{(y_3 - a x_3)^2}_{h_3(a)}$$

Toplam hata bu üç fonksiyonun toplamıdır (tahtada yeşil eğri). Derdimiz hepsine birden mümkün olduğunca uyan $a$'dır; yeşil eğrinin minimum noktası budur ve genellikle sıfıra inmez.

### 6.2 Türevin hesabı

Türev neye göre alınacak? Optimize edilen şey $a$'dır; $x$'ler ve $y$'ler bilinen sayılardır. Bu yüzden türev $a$'ya göre alınır. Karesel ifadenin türevi "2 çarpı içi, çarpı içinin türevi" kuralıyla bulunur; $(y_i - a x_i)$'nin $a$'ya göre türevi $-x_i$'dir (ekrandan, 01:25:00):

$$\nabla h(a) = \sum_{i=1}^{N} -2 x_i (y_i - a x_i)$$

### 6.3 Akış şeması

Bütün bileşenler hazır olunca algoritma akış şeması olarak çizildi (ekrandan, 01:25:00). Akış şu sıradadır:

```text
START
Oku: N (nokta sayısı), alfa (öğrenme katsayısı), a (başlangıç değeri), eps
i = 1'den N'e kadar:
    Oku: x[i], y[i]
t = 100, i = 1, A[0] = a
t > eps olduğu sürece:
    t = 0
    j = 1'den N'e kadar:
        t = t + -2 * x[j] * (y[j] - A[i-1] * x[j])
    A[i] = A[i-1] - alfa * t
    i = i + 1
Yaz: A[i-1]
```

Akışla ilgili derste söylenenler:

- Kullanıcıdan nokta sayısı $N$, öğrenme katsayısı $\alpha$ ve başlangıç değeri $a_0$ alınır, sonra bir döngüyle $x_i$ ve $y_i$ okunur.
- Ana döngünün bir sınırı olmalıdır. İki seçenek konuşuldu: en fazla adım sayısı ya da ardışık iki $a$ arasındaki fark çok küçülünceye kadar devam etmek. Ardışık $a$'lar arasındaki fark $\alpha$ çarpı türev olduğu ve $\alpha$ sabit olduğu için, daha az kafa karıştırıcı olan türev üzerinden şart seçildi: türev $\varepsilon$'dan (örneğin 0.01) büyük olduğu sürece dön. Türev için başta büyük bir değer ($t = 100$) verilir ki döngüye girilsin.
- Ziyaret edilen bütün $a$ değerleri `A` dizisinde tutulur: $A[0]$ başlangıç değeridir, her adımda $A[i] = A[i-1] - \alpha \cdot t$ hesaplanır.
- Türev her adımda yeniden $t = 0$'dan başlanarak iç döngüde biriktirilir. İç döngünün indisi, dıştakiyle karışmasın diye $j$ seçildi. Türev $A[i-1]$ noktasında hesaplanır.
- $i$'yi artırmayı unutmamak gerekir; döngü bitince son değer $A[i-1]$'dedir.

> **Ders sonrası not:** Tahtadaki akış şemasında döngü şartı $t > \varepsilon$ diye yazıldı. Türev negatif olabilir (derste kullanılan veride $a_0 = 0$ için türev $-92$'dir); bu durumda şart ilk adımda yanlış olur ve döngü hiç çalışmaz ya da erken biter. Şart türevin mutlak değeriyle, $|t| > \varepsilon$ biçiminde yazılmalıdır.

### 6.4 C ile uygulama (derste yazılmadı)

Hoca algoritmanın iki döngülü basit bir kod olduğunu söyleyip yazılmasını önerdi; derste C kodu yazılmadı. Aşağıdaki kod akış şemasına göre ajan tarafından yazıldı, `gcc -Wall` ile derlendi ve çalıştırıldı. Döngü şartında `fabs` kullanıldı ve ayrıca en fazla adım sınırı eklendi.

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

Girdi `3 0.01 0 0.01 1 3 2 4 5 7` (N = 3, $\alpha$ = 0.01, $a_0$ = 0, $\varepsilon$ = 0.01 ve derste kullanılan üç nokta) için çıktı:

```text
adim sayisi: 11, a = 1.5333
```

Hoca farklı veri kümeleri oluşturmayı, öğrenme katsayısıyla oynamayı ve $a$'yı farklı rastgele noktalardan başlatıp neler olduğunu görmeyi önerdi.

## 7. İki parametreli model: y = ax + b

### 7.1 Neden daha esnek bir model?

$y = ax$ çok kısıtlı bir modeldir: orijinden geçme zorunluluğu yüzünden uyum sağlayabileceği veri kümeleri çok azdır. Hoca, orijinden uzakta neredeyse yatay dizilmiş noktalar çizdi: $y = ax$ bu veriye orijinden geçen kötü bir doğru uydurur, $y = ax + b$ ise noktaların içinden geçen çok daha iyi bir doğru bulabilir (ekrandan, 01:30:00).

### 7.2 Hata fonksiyonu

Artık iki parametre olduğu için hata fonksiyonu $a$ ve $b$'ye bağlıdır (ekrandan, 01:30:00):

$$h(a, b) = \sum_{i=1}^{N} (y_i - a x_i - b)^2$$

Karşılaştırma için tek parametreli hali: $h(a) = \sum_{i=1}^{N} (y_i - a x_i)^2$.

### 7.3 Güncelleme kuralları ve türevler

$a$ ve $b$ için ayrı rastgele başlangıçlar seçilir ve ikisi için de aynı işlem yapılır (ekrandan, 01:35:00):

$$a_{t+1} = a_t - \alpha \, \nabla h_a(a_t), \qquad b_{t+1} = b_t - \alpha \, \nabla h_b(b_t)$$

Türevler yine "2 çarpı içi, çarpı içinin türevi" kuralıyla alınır:

$$\nabla h_a = \sum_{i=1}^{N} 2 (y_i - a x_i - b) \cdot (-x_i), \qquad \nabla h_b = \sum_{i=1}^{N} 2 (y_i - a x_i - b) \cdot (-1)$$

$a$'ya göre türevde içinin türevi yine $-x_i$'dir, yani öncekinden farkı yalnız parantez içindeki $-b$'dir. $b$'ye göre türevde içinin türevi yalnız $-1$'dir.

Algoritmada çok az şey değişir: türev için $t_a$ ve $t_b$ diye iki toplam her adımda sıfırlanıp aynı iç döngüde biriktirilir ($t_b$'de $x_j$ çarpanı yoktur), sonra $a$ ve $b$ birlikte güncellenir ve sonunda ikisi yazdırılır.

### 7.4 Hata yüzeyi

Tek değişkende hata fonksiyonu bir paraboldü. İki değişkende, bu model için, $a$ ve $b$ eksenleri üzerinde bir kasenin içine benzeyen bir yüzey elde edilir; en alt noktası yine tam sıfıra değmeyebilir (ekrandan, 01:35:00). Yüzeye tam yukarıdan bakılınca iç içe elipsler görülür: ortadaki en derin (en düşük hatalı) yerdir, dışa doğru hata artar. Rastgele bir $(a_0, b_0)$ noktasından başlanır ve adım adım en derin noktaya, $(a_N, b_N)$'ye doğru ilerlenir. Bu hareketler çizdirilerek görülebilir.

### 7.5 Daha çok parametre

$y = ax^2 + bx + c$ gibi üç parametreli bir model de tanımlanabilir; hata fonksiyonu $h(a, b, c)$ olur. Böyle modeller eğri biçimli verilere uyum sağlayabilir; bu tür verilere $y = ax$ yalnız kabaca bir doğru uydurur. Ekstra parametre eklemek modeli daha çeşitli verilere uyabilir hale getirir.

## 8. Konveks ve konveks olmayan hata fonksiyonları

### 8.1 Her veriye uyan model var mı?

Veriyi bilmiyorsak modeli nasıl seçeceğiz? Her türlü veriye uyum sağlayan modeller var mı? Hocanın cevabı: var; kendine göre avantajları ve dezavantajları olsa da vardır. Ama bu karmaşık modellerin hata fonksiyonları buradakiler kadar "güzel" değildir.

### 8.2 Konveks fonksiyonlar

Derste görülen tek ve iki parametreli hata fonksiyonları tek çukurludur; bunlara konveks fonksiyonlar denir (ekrandan, 01:40:00). Bunlarda nereden başlandığı varılan yeri pek etkilemez: soldan başlanırsa sağa, sağdan başlanırsa sola gidilir, ama hep aynı minimuma varılır. Üç, beş boyutta da durum böyledir. Bu yüzden konveks fonksiyonlarda optimizasyon kolaydır.

### 8.3 Konveks olmayan fonksiyonlar

Hoca çok sayıda tepe ve çukuru olan bir hata fonksiyonu çizdi; en derin çukur sağ taraftaydı (ekrandan, 01:40:00). Bu en derin noktaya nasıl ulaşılacak? Belli bir aralıktan başlanırsa gradyan inişi o aralığın çukuruna iner; başka bir aralıktan başlanırsa başka bir çukura (ekrandan, 01:45:00). Yani başlangıç noktası varılan sonucu değiştirir.

Bu durumda yapılan optimizasyon yereldir: başlangıç noktasına yakın bir minimum bulunur, ama bunun global minimum olduğundan emin olunamaz. Bir çare, farklı rastgele başlangıçlarla birkaç kez çalıştırıp her birinin hatasına bakmak ve en iyisini seçmektir. Yine de konveks olmayan fonksiyonlarda genellikle yerel minimumlar bulunur, global minimuma erişmek pek mümkün değildir.

Her türlü veriye uyabilecek esneklikteki modellerin hata (loss) fonksiyonları maalesef böyle karmaşıktır. Derste anlatılan algoritmanın adı gradient descent'tir (eğim düşümü, gradyan inişi). Yerel arama yaptığı için rastgele bir başlangıçtan adım adım bir minimuma götürür; bu minimum yeterliyse sorun yoktur. Bu, geçen hafta sonunda konuşulan sezgisel algoritmalara benzer: belki çok daha iyi bir çözüm vardır, ama ona ulaşmak pratik değildir; yeterince iyi bir çözüme doğru ilerlenir.

> **Hocanın vurgusu:** Gradyan inişi yerel bir aramadır; konveks olmayan fonksiyonlarda bulunan minimumun global olduğu garanti edilemez.

## 9. Yapay sinir ağlarıyla bağlantı

Anlatılanlar, günümüzde birçok problemin çözümünde kullanılan yapay sinir ağlarının temelidir. Yapay sinir ağlarında modeller ve dolayısıyla hata fonksiyonları çok karmaşıktır, ama yapılan işlem aynıdır:

- Ağın ağırlıkları, bu derste konuşulan parametrelere karşılık gelir.
- Ağırlıklara başlangıçta rastgele ilk değerler atanır.
- Hata fonksiyonunun o noktadaki türevine göre adım adım ilerlenir. Ağırlıkların veri kümesine uyumlu hale gelmesi sürecine eğitim denir.
- Daha sonra bir test süreci gelir; gerçek performans ancak testte ortaya çıkar.

Çok katmanlı gerçek bir sinir ağında optimizasyon süreci biraz daha karmaşıktır, ama temel mantık aynıdır: doğrudan türev üzerinden hareket edilir. Hoca, türev üzerinden hareket etmekten daha iyi bir yöntemin Newton'dan beri bulunamadığını söyledi. İkinci dereceden türevler de vardır, ama çok sayıda parametre olduğunda bunlar doğrudan pek kullanılamaz.

> **Ek bilgi (derste anlatılmadı):** İkinci türevleri kullanan yöntemler (Newton yöntemi gibi) her parametre çifti için bir ikinci türev, yani parametre sayısının karesi kadar değer gerektirir. Milyonlarca ağırlığı olan ağlarda bu çok pahalı olduğu için uygulamada büyük olasılıkla birinci türeve dayanan gradyan inişi ve türevleri tercih edilir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00): Veri (1, 3), (2, 4), (5, 7) ve model $y = ax$ için $a = 2$ ve $a = 1$ durumlarında kareler toplamı hatasını hesaplayın. Hangisi daha iyi bir modeldir?

> **Çözüm (derste verildi):** $a = 2$: tahminler 2, 4, 10; farkların kareleri 1, 0, 9; hata 10. $a = 1$: tahminler 1, 2, 5; farkların kareleri 4, 4, 4; hata 12. Hatası daha küçük olduğu için $a = 2$ daha iyidir.

**Soru 2** (derste sözlü, 00:40:30): Hata fonksiyonu bir $a$ için sıfıra değebilir mi? Hangi durumda?

> **Çözüm (derste verildi):** Karelerin toplamı olduğu için negatif olamaz. Sıfır olması için her tahmin gerçek değere eşit olmalıdır; $y = ax$ modelinde bu, bütün noktaların orijinden geçen tek bir doğru üzerinde olması demektir. Derste kullanılan veri için bu sağlanmaz.

**Soru 3** (derste sözlü, 00:51:30): Mavi fonksiyonun $a_0$ noktasındaki türevi pozitif mi negatif mi? Buna göre $a$ hangi yöne değiştirilmelidir?

> **Çözüm (derste verildi):** Negatiftir; türevin tersi yönüne gidileceği için $a$ artırılır. Aynı noktada türevi pozitif olan yeşil fonksiyonda ise $a$ azaltılır.

**Soru 4** (derste sözlü, 00:57:30): $a_0$'dan minimuma doğru bir adım atılıp $a_1$'e gelince türev nasıl değişir? Minimum noktasında türev nedir?

> **Çözüm (derste verildi):** Türevin büyüklüğü azalır; minimumda türev sıfırdır. Bu yüzden türevin büyüklüğü adım büyüklüğünü ayarlamak için kullanılabilir.

**Soru 5** (derste sözlü, 01:14:40): Tahtadaki $h_1$, $h_2$, $h_3$ eğrileri neyi ifade eder?

> **Çözüm (derste verildi):** Elde yalnız o nokta olsaydı hata fonksiyonunun ne olacağını. Tek nokta için $y = ax$ ile hata her zaman sıfıra iner; toplam hata bu üç fonksiyonun toplamıdır ve onun minimumu aranır.

**Soru 6** (derste sözlü, 01:22:35): Gradyan inişinde türev hangi değişkene göre alınır?

> **Çözüm (derste verildi):** Optimize edilen değişkene, yani $a$'ya göre. $x$'ler ve $y$'ler veriden gelen sabit sayılardır.

**Soru 7** (derste sözlü, 01:26:20): Akış şemasındaki algoritmayı kodlayın; farklı veri kümeleri, öğrenme katsayıları ve başlangıç noktalarıyla deneyin. İki parametreli $y = ax + b$ modeli için de uygulayın.

> **Çözüm (derste verilmedi):** Tek parametreli C kodu 6.4'tedir; derste kullanılan veriyle $\alpha = 0.01$, $a_0 = 0$ için 11 adımda $a \approx 1.5333$ bulunur. İki parametreli sürümde her adımda $t_a = \sum -2 x_j (y_j - a x_j - b)$ ve $t_b = \sum -2 (y_j - a x_j - b)$ hesaplanıp $a$ ve $b$ birlikte güncellenir. Ajan tarafından yazılıp derlenen iki parametreli sürüm aynı veriyle ($\alpha = 0.01$, $a_0 = b_0 = 0$, her iki türev $10^{-4}$'ün altına inene kadar) 626 adımda $a \approx 1.0000$, $b \approx 2.0000$ buldu. Bu verinin üç noktası $y = x + 2$ doğrusu üzerindedir; bu yüzden iki parametreli modelle hata sıfıra iner (4. bölümdeki tartışmayla uyumlu).

## Dersin Toparlaması

Bu derste veri modellemenin en temel yapısı kuruldu. Modelleme iki adımdan oluşur: önce bir varsayım olarak model ailesi seçilir, sonra bu ailenin parametreleri veriye en uygun olacak biçimde bulunur. Uygunluk, gerçek değerlerle tahminler arasındaki farkların karelerinin toplamı olan hata fonksiyonuyla ölçülür ve parametre bulma işi bu fonksiyonu minimize etmeye dönüşür. Minimuma ulaşmak için gradyan inişi kullanıldı: rastgele bir başlangıçtan türevin tersi yönünde, öğrenme katsayısıyla ölçeklenmiş adımlarla ilerlenir; türev çok küçülünce durulur. Tek parametreli $y = ax$ için türev ve akış şeması çıkarıldı, iki parametreli $y = ax + b$ için yalnız ikinci bir türevin eklendiği görüldü.

Son bölümde, konveks hata fonksiyonlarında başlangıcın önemsiz olduğu, karmaşık ve esnek modellerin konveks olmayan hata fonksiyonlarında ise yalnız yerel minimumların bulunabildiği konuşuldu. Aynı türeve dayalı adım adım güncelleme, yapay sinir ağlarının eğitiminin de temelidir; bu ders sonraki dönemlerdeki makine öğrenmesi ve yapay sinir ağı derslerine küçük bir giriş niteliğindedir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
