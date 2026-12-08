# Ders 7 Lab Genişletilmiş Notu: İkili Arama Ağacında Ortalama Arama Derinliğinin İncelenmesi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Uygulamanın amacı
- 2. Ağacın kurulması ve arama yolu uzunluğu
- 3. Deney düzeni: $N$ aralığı, tekrarlar ve ortalamalar
- 4. Arama süresinin ölçülmesi
- 5. Logaritmik eğri uydurma
- 6. Sonuçların grafikle gösterilmesi
- 7. Soru-cevaplar ve uygulama önerileri
- Örnek Sorular

## 1. Uygulamanın amacı

Bu uygulama oturumunun konusu, ikili arama ağacının (binary search tree) arama maliyetini deneyle ölçmektir. Teoride, rastgele kurulan bir ikili arama ağacında bir elemanı aramanın maliyetinin $\log n$ mertebesinde olduğu derste söylenmişti. Bu çalışmada öğrenciden, ağaç boyutu büyüdükçe ortalama arama derinliğinin ve arama süresinin nasıl değiştiğini kendi koduyla gözlemlemesi, yani "algoritmik karmaşıklığın canlı canlı nasıl değiştiğini" görmesi beklenir.

Ekranda paylaşılan uygulama metninin başlığı "İkili Arama Ağacında ortalama arama derinliğinin incelenmesi"dir (ekrandan, 00:05:00). Hoca, ağaç boyutu $N$ arttıkça arama maliyetinin katsayılı bir logaritmik ölçekle arttığının bu deneyle görüleceğini vurguladı.

## 2. Ağacın kurulması ve arama yolu uzunluğu

### 2.1 Rastgele ağaç

İlk adım, bir ikili arama ağacı oluşturma ve arama kodu yazmaktır. $N$ adet rastgele tamsayı üretilir ve bu değerler **üretildikleri sırayla**, tek tek ağaca eklenir. Hoca bunu "herhangi bir optimizasyon yok, sırayla" diye açıkladı: ağaç dengelenmez, ekleme sırası tamamen rastgele sayıların sırasıdır. Örneğin $N = 1000$ ise 1000 rastgele sayı üretilir ve birinciden bininciye kadar ağaca yerleştirilir.

Ekrandaki metne göre aynı değer birden fazla üretilebilir; bu durumda ağaçtaki düğüm sayısı $\le N$ olur (ekrandan, 00:05:00).

### 2.2 Ağacın veri yapısı

Hoca, ağacın dizi ile değil, derste yapıldığı gibi işaretçili (bağlı) düğümlerle, yani her düğümde sol ve sağ çocuk için iki işaretçi bulunan yapıyla kurulmasını istedi. Arama da derste anlatıldığı gibidir: aranan değer düğümdeki değerden küçükse sola, büyükse sağa dallanılır. Diziyle yapmak mümkündür, ama hoca bunu tercih etmediğini belirtti.

> **Hocanın vurgusu:** Ağaç dizi ile değil, bağlı liste mantığında çift işaretçili düğümlerle kurulmalıdır.

### 2.3 Arama ve yol uzunluğu

Ağaç kurulduktan sonra, üretilen değerlerin içinden, yani ağaçta yer alan değerlerden rastgele biri seçilir. Hoca örnek olarak 588. sayının seçildiğini düşündü. Bu değer ağaçta kökten başlanarak aranır ve aranırken ne kadar yol gidildiği, yani arama yolunun uzunluğu (path length) kaydedilir.

Ekrandaki tanıma göre arama yolu uzunluğu, kökten başlayarak geçilen kenar sayısıdır; kökün yol uzunluğu 0'dır ($\text{PathLength}_{\text{kök}} = 0$) (ekrandan, 00:05:00). Örneğin aranan değer kökün sol çocuğunun sağ çocuğundaysa yol uzunluğu 2 olur.

## 3. Deney düzeni: $N$ aralığı, tekrarlar ve ortalamalar

### 3.1 $N$ aralığı

Tek bir $N$ için yapılan işlem $N = [100 .. 10000]$ aralığındaki **bütün** değerler için ayrı ayrı yapılır (ekrandan, 00:05:00). Bu, 9900 farklı $N$ değeri demektir.

### 3.2 Her $N$ için 100 tekrar

Her $N$ değeri için deney 100 kez tekrarlanır. Hoca bunu bir örnekle adım adım anlattı:

- Döngünün bir adımında $N = 5542$ olsun. 5542 rastgele sayı üretilir ve bunlardan bir ağaç kurulur.
- Ağaçtaki sayılardan rastgele biri aranır; yol uzunluğu ve süre kaydedilir.
- Bu 100 kez yapılır, **ama aynı ağaçta değil**: her seferinde ağaç yok edilir, yeniden 5542 yeni rastgele sayı üretilip 5542 elemanlı yeni bir ağaç kurulur ve yeni rastgele bir sayı aranır.
- 100 tekrarın sonunda $N = 5542$ için bir ortalama yol uzunluğu ve bir ortalama süre elde edilir ve kenara yazılır.
- Sonra $N$ bir artırılır ($N = 5543$) ve aynı işlem tekrarlanır; ardından 5544, ve böyle devam edilir.

Ekrandaki metinde de "Her tekrarda eski ağacı silmeli (yok etmeli), boş ve yeni bir ağaç ile çalışmalısınız" yazar (ekrandan, 00:05:00).

> **Hocanın vurgusu:** 100 tekrar aynı ağaç üzerinde yapılmaz; her tekrarda ağaç silinip yeni rastgele sayılarla baştan kurulur.

### 3.3 Sonuç dizileri

Bu işlemlerin sonunda her $N$ için tek bir ortalama kalır. Böylece elde 9900 elemanlı iki dizi olur:

- Ortalama arama yolu uzunluklarını (ortalama derinlikleri) tutan 9900 değerlik dizi,
- Ortalama arama sürelerini tutan 9900 değerlik dizi.

Hoca, 100 tekrarın tek tek değerlerinin de atılmamasını önerdi; çünkü bunlar, her $N$ için değerlerin dağılımını gösteren grafik için gereklidir (Bölüm 6).

## 4. Arama süresinin ölçülmesi

Yol uzunluğunun yanında her aramanın ne kadar sürdüğü de ölçülür. Hoca bunun için C'deki `time.h` başlığından `clock_t` türünü, `clock()` fonksiyonunu ve `CLOCKS_PER_SEC` sabitini kullanan kısa bir örnek verdi (ekrandan, 00:10:00):

```c
#include <time.h>
int main(){
    clock_t t;
    t = clock();
    // ağaçta arama fonksiyonu
    t = clock() - t;
    double sure = ((double)t)/CLOCKS_PER_SEC; // saniye cinsinden süre
    printf("%f \n", sure);
    return 0;
}
```

Mantık basittir: arama fonksiyonu çağrılmadan önce bir `clock()` değeri alınır, fonksiyon bittikten sonra yeniden `clock()` alınır ve aradaki fark bulunur. Fark `CLOCKS_PER_SEC`'e bölününce saniye cinsinden bir ondalık (float) değer çıkar. Bu, tek bir aramanın süresidir; her $N$ için 100 tekrarın ortalaması alınır.

Ekrandaki kodda `printf` kullanıldığı hâlde `#include <stdio.h>` satırı yoktur; bu satır eklenince kod `gcc -Wall` ile uyarısız derlenip çalıştırıldı.

> **Ek bilgi (derste anlatılmadı):** `clock()` işlemci zamanını sınırlı bir çözünürlükle (çoğu sistemde mikrosaniye ya da daha kaba adımlarla) ölçer. Birkaç düzine karşılaştırmalık tek bir arama bu çözünürlükten kısa sürebileceği için ölçülen sürelerin çoğu 0 ya da tek bir adım çıkabilir; bu yüzden süre verisi yol uzunluğuna göre büyük olasılıkla çok daha gürültülü olur. 100 tekrarın ortalaması bu gürültüyü bir ölçüde azaltır.

## 5. Logaritmik eğri uydurma

### 5.1 Ne uydurulacak?

Elde edilen iki ortalama dizisine (yol uzunluğu ve süre için ayrı ayrı) logaritmik bir eğri uydurulur. Eğrinin iki katsayısı vardır; hoca bunları $A$ ve $B$ diye adlandırdı ve biçimi $A\ln x \pm B$ olarak verdi. Sonuçta "bu deneylerin ortalama değerleri için şöyle bir yaklaşık fonksiyon elde ettim" diye bir sonuç üretilir. Ekrandaki metinde bu adım "üstel (logaritmik) fonksiyon uydurunuz" diye yazılmıştır (ekrandan, 00:05:00).

Hoca kendi denemesinde ortalama yol uzunluğu için yaklaşık $2.87\ln x \pm 0.355$ gibi bir fonksiyon bulduğunu söyledi. <!-- BELİRSİZ: katsayılar yalnız altyazıdan (00:07:04); karede görünmüyor ve işaret (artı/eksi) net değil. -->

### 5.2 Örnek eğri uydurma kodu

Logaritmik eğri uydurmayı bilmeyenler için hoca ekranda örnek bir C kodu verdi. Örnekte en fazla 20 eleman için tanımlama yapılmış, $x$ ve $y$ değerleri kullanıcıdan alınmaktadır (ekrandan, 00:10:00):

```c
#include<stdio.h>
#include<math.h>

int main(){
    int n,i;
    float sumx=0,sumy=0,sumxy=0,sumx2=0,x[20],y[20],logx[20],logy[20];
    float a,b;

    printf("\n Enter n:");
    scanf("%d",&n);

    printf("\n Enter x values:");
    for(i=0;i<=n-1;i++){
        scanf("%f",&x[i]);
    }

    printf("\n Enter y values:");
    for(i=0;i<=n-1;i++){
        scanf("%f",&y[i]);
    }

    for(i=0;i<=n-1;i++){
        logx[i]=log(x[i]);
        logy[i]=log(y[i]);
        sumx=sumx +logx[i];
        sumy=sumy +logy[i];
        sumxy=sumxy +logx[i]*logy[i];
        sumx2=sumx2 +logx[i]*logx[i];
    }

    b = (n*sumxy - sumx*sumy)/(n*sumx2 - sumx*sumx);
    a = exp((sumy - b*sumx)/n);

    printf("\nY = %4.3fln(x)-%4.3f\n",a,b);

    return 0;
}
```

Hocanın anlatımına göre işin özü döngüdedir: döngü içinde katsayıların hesaplanması için gereken toplamlar ($\sum x$, $\sum y$, $\sum xy$, $\sum x^2$) hesaplanır, ardından iki formülle $a$ ve $b$ bulunur. Kodun formülleri şunlardır (burada toplamlar logaritması alınmış değerler üzerindendir):

$$b = \frac{n\sum xy - \sum x\sum y}{n\sum x^2 - \left(\sum x\right)^2}, \qquad a = \exp\!\left(\frac{\sum y - b\sum x}{n}\right)$$

Kod `gcc -Wall -lm` ile uyarısız derlendi.

> **Ders sonrası not:** Hoca bu kodun $a\ln x - b$ biçiminde logaritmik bir eğri bulduğunu söyledi; kodun çıktı satırı da `Y = a ln(x) - b` biçimindedir. Ancak kod hem $x$'in hem $y$'nin logaritmasını alıp $\ln y$'yi $\ln x$'e karşı doğruya uydurduğu için aslında $\ln y = \ln a + b\ln x$, yani $y = a\,x^{b}$ (kuvvet fonksiyonu) modelini bulur. Kod, $x = 1,2,3,4$ ve $y = 3,12,27,48$ ($y = 3x^2$) girdisiyle çalıştırıldığında `Y = 3.000ln(x)-2.000` yazdı; yani bulduğu $a = 3$ ve $b = 2$ kuvvet modelinin katsayılarıdır. $y = a\ln x + b$ uydurmak için $y$'nin logaritması alınmaz, yalnız $x$'in logaritması alınır:
>
> $$a = \frac{n\sum (\ln x_i)\,y_i - \sum \ln x_i \sum y_i}{n\sum (\ln x_i)^2 - \left(\sum \ln x_i\right)^2}, \qquad b = \frac{\sum y_i - a\sum \ln x_i}{n}$$

### 5.3 Eğri neden logaritmik?

Hoca, derste arama maliyetinin "$\log n$ mertebesinde" olduğu söylenip yuvarlandığını hatırlattı; bu yuvarlamanın sonucu deneyde bir grafik olarak ortaya çıkar. $N$ arttıkça ortalama arama yolu da artar, ama artış logaritmik ölçekte ve bir katsayıyla ölçeklenmiş olarak gerçekleşir. Bu yüzden grafik başta hızla yükselir, sonra yataylaşır ve bir yerde "doygunluğa ulaşıyormuş" gibi görünür. Hoca her öğrencinin deneyinde ne kadar farklı katsayılar çıkacağını görmek istediğini de söyledi; rastgelelik yüzünden katsayılar kişiden kişiye biraz değişir.

> **Ek bilgi (derste anlatılmadı):** $n$ farklı anahtarın rastgele sırayla eklendiği bir ikili arama ağacında, rastgele seçilen bir düğümün kökten ortalama uzaklığı (kenar sayısı) bilinen bir sonuçtur: $2\left(1+\frac{1}{n}\right)H_n - 4 \approx 2\ln n - 2.85$, burada $H_n$ harmonik sayıdır. Bu yüzden ortalama yol uzunluğuna uydurulan $a\ln x + b$ eğrisinde $a$'nın büyük olasılıkla 2'ye yakın çıkması beklenir.

## 6. Sonuçların grafikle gösterilmesi

Grafik çizimi zorunlu değildir, ek bir çalışmadır. Ekrandaki örnek grafikte yatay eksen $N = 100$'den $10000$'e gider (ekrandan, 00:05:00). Her $N$ için 100 tekrarın yol uzunlukları dikey nokta sütunları olarak görünür; bu sütunların ortalamaları üzerine kırmızı noktalarla uydurulan logaritmik eğri oturtulmuştur. Eğri başta dik yükselir, sonra yavaşça yataylaşır.

Hoca, grafiğin Excel, MATLAB, Python ya da çevrim içi bir araç gibi herhangi bir ortamda çizilebileceğini söyledi. 9900 noktanın hepsini çizmek ağır gelirse yalnız 100, 200, 300, 400, ... gibi 100'er adımlı $N$ değerleri grafiğe konabilir. Esas beklenen grafik değil, uydurulan denklemlerdir.

## 7. Soru-cevaplar ve uygulama önerileri

**Soru:** Her $N$ değeri için kaç çalıştırma yapılacak; toplam kaç $N$ değeri var, 100 mü 10000 mi? **Cevap:** $N$ 100'den 10000'e kadar gider, yani 9900 farklı $N$ değeri vardır; her biri için 100 tekrar yapılır.

**Soru:** Ağaç dizi ile kurulabilir mi? **Cevap:** Kurulabilir, ama istenen bu değildir. Derste olduğu gibi işaretçili (sol ve sağ işaretçili) düğüm yapısıyla kurulması ve aramanın küçükse sola, büyükse sağa dallanarak yapılması beklenir.

**Soru:** $N$ ve rastgele tamsayılar nasıl üretilecek? **Cevap:** $N$ kullanıcıdan alınmaz; 100'den 10000'e giden bir döngünün sayacıdır. Döngünün her adımında $N$ tane rastgele sayı üretilip ağaç kurulur (Bölüm 3.2'deki $N = 5542$ örneği).

Hoca, çalışma süresi hakkında da bilgi verdi: kendi denemesinde en büyük $N = 10000$ için 100 tekrar birkaç saniye sürmüş, bütün deney yarım saatten az sürmüştür. Önerisi işi adım adım yapmaktır: önce tek bir $N$ için tek bir tekrar yazılıp doğrulanır, sonra 100 tekrara ve ortalamaya geçilir, en son bütün $N$ aralığı çalıştırılır. Bütün işi bir anda yapmaya çalışmak hataya açıktır.

## Örnek Sorular

### Soru 1: İkili arama ağacında ortalama arama derinliği (ekrandan, 00:05:00)

Ekranda verilen uygulama sorusunun akademik metni:

- $N$ adet rastgele tamsayı değer üretip bu değerleri üretildikleri sıra ile ekleyerek bir ikili arama ağacı oluşturunuz. Aynı değerler üretilebilir; ağaçtaki düğüm sayısı $\le N$ olacaktır.
- Oluşturduğunuz ikili arama ağacında yer alan (ürettiğiniz değerlerin içinden) rastgele seçilen bir elemanı ağaçta arayınız. Arama yolu uzunluğunu (path) hesaplayınız (kökten başlayarak geçtiğiniz kenar sayısı, $\text{PathLength}_{\text{kök}} = 0$).
- Arama fonksiyonu için çalışma süresini bulunuz.
- Bu işlemleri $N = [100..10000]$ değerleri için ayrı ayrı yapınız. Her $N$ değeri için deneyinizi 100 tekrar olacak şekilde işletip her $N$ için path uzunlukları ve sürelerin ortalama değerlerini hesaplayınız (sonuçta 9900 ayrı $N$ değeri için 100'er tekrarın ortalaması; her tekrarda eski ağaç silinmeli, boş ve yeni bir ağaç ile çalışılmalı).
- Hesaplayarak elde ettiğiniz 9900 adet ortalama değere (path ve süre için ayrı ayrı) üstel (logaritmik) fonksiyon uydurunuz.
- Ek olarak: path uzunluğu ve arama sürelerinin dağılımı üzerinde uydurulan fonksiyonu gösteren iki grafik çiziniz.

> **Çözüm (derste verilmedi):** Aşağıdaki C kodu ajan tarafından yazıldı; derste yazılmadı. Ağaç işaretçili düğümlerle kurulur, aynı değer ikinci kez gelirse eklenmez (düğüm sayısı $\le N$), arama kökten itibaren kenar sayısını döndürür, her tekrarda ağaç silinir ve sonunda iki ortalama dizisine $y = a\ln x + b$ en küçük kareler formülleriyle uydurulur (Bölüm 5.2'deki ders sonrası nottaki formüller). Kod `gcc -Wall -O2 ... -lm` ile uyarısız derlendi. Süreyi kısaltmak için $N$ üst sınırı 1000 ve 3000 yapılarak çalıştırıldı; ortalama yol uzunluğu için sırasıyla yaklaşık $1.94\ln x - 2.47$ ve $1.99\ln x - 2.73$ bulundu. Bu sonuç, Bölüm 5.3'teki ek bilgide verilen $\approx 2\ln n - 2.85$ değerine yakındır; katsayılar rastgelelik yüzünden her çalıştırmada biraz değişir. Tek bir aramanın süresi `clock()` çözünürlüğüne yakın olduğu için süre katsayıları çok küçük ve gürültülü çıkar.

```c
#include <stdio.h>
#include <stdlib.h>
#include <time.h>
#include <math.h>

#define NMIN 100
#define NMAX 10000
#define TEKRAR 100

typedef struct dugum {
    int deger;
    struct dugum *sol, *sag;
} DUGUM;

DUGUM *ekle(DUGUM *kok, int deger) {
    DUGUM *yeni, *p = kok, *ata = NULL;
    while (p != NULL) {               /* aynı değer varsa ekleme yapılmaz */
        if (deger == p->deger) return kok;
        ata = p;
        p = (deger < p->deger) ? p->sol : p->sag;
    }
    yeni = malloc(sizeof(DUGUM));
    yeni->deger = deger;
    yeni->sol = yeni->sag = NULL;
    if (ata == NULL) return yeni;
    if (deger < ata->deger) ata->sol = yeni; else ata->sag = yeni;
    return kok;
}

int ara(DUGUM *kok, int deger) {      /* kökten itibaren geçilen kenar sayısı */
    int yol = 0;
    while (kok != NULL && kok->deger != deger) {
        kok = (deger < kok->deger) ? kok->sol : kok->sag;
        yol++;
    }
    return yol;
}

void sil(DUGUM *kok) {
    if (kok == NULL) return;
    sil(kok->sol);
    sil(kok->sag);
    free(kok);
}

void uydur(const double *y, int m, const char *ad) { /* y = a ln(x) + b */
    double sx = 0, sy = 0, sxy = 0, sx2 = 0, a, b;
    int i;
    for (i = 0; i < m; i++) {
        double lx = log((double)(i + NMIN));
        sx += lx; sy += y[i]; sxy += lx * y[i]; sx2 += lx * lx;
    }
    a = (m * sxy - sx * sy) / (m * sx2 - sx * sx);
    b = (sy - a * sx) / m;
    printf("%s: y = %g ln(x) %+g\n", ad, a, b);
}

int main(void) {
    static double ortYol[NMAX - NMIN + 1], ortSure[NMAX - NMIN + 1];
    int n, k, i, m = NMAX - NMIN + 1, *dizi;
    srand((unsigned)time(NULL));
    dizi = malloc(NMAX * sizeof(int));
    for (n = NMIN; n <= NMAX; n++) {
        double topYol = 0, topSure = 0;
        for (k = 0; k < TEKRAR; k++) {
            DUGUM *kok = NULL;
            clock_t t;
            for (i = 0; i < n; i++) {
                dizi[i] = rand();
                kok = ekle(kok, dizi[i]);
            }
            int aranan = dizi[rand() % n];
            t = clock();
            topYol += ara(kok, aranan);
            t = clock() - t;
            topSure += ((double)t) / CLOCKS_PER_SEC;
            sil(kok);
        }
        ortYol[n - NMIN] = topYol / TEKRAR;
        ortSure[n - NMIN] = topSure / TEKRAR;
    }
    uydur(ortYol, m, "yol");
    uydur(ortSure, m, "sure");
    free(dizi);
    return 0;
}
```

## Dersin Toparlaması

Bu uygulama oturumunda ikili arama ağacının teorideki $O(\log n)$ ortalama arama maliyetinin deneyle nasıl gözlemlenebileceği anlatıldı. Rastgele sırayla eklenen $N$ elemanla kurulan ağaçta rastgele bir elemanın kökten uzaklığı (arama yolu uzunluğu) ve arama süresi ölçülür; bu ölçüm $N = 100..10000$ aralığındaki her değer için, her seferinde yeni bir ağaçla 100 kez tekrarlanıp ortalaması alınır. Süre ölçümü `time.h` içindeki `clock()` ve `CLOCKS_PER_SEC` ile yapılır.

Elde edilen ortalamalara $a\ln x + b$ biçiminde bir eğri uydurulduğunda, $N$ büyüdükçe arama derinliğinin logaritmik olarak, yani başta hızlı sonra giderek yavaşlayarak arttığı görülür. Ekranda verilen örnek eğri uydurma kodu aslında kuvvet fonksiyonu ($a x^{b}$) uydurur; logaritmik model için yalnız $x$'in logaritması alınmalıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
