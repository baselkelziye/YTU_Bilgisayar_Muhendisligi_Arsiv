# Ders 1 Çalışma Özeti

## Genel Konular

- $e^x$ seri açılımını döngülerle hesaplama
  - Seri: $e^x = 1 + \frac{x}{1} + \frac{x^2}{2!} + \frac{x^3}{3!} + \cdots$ (ekrandan, 00:40:00). İki yaklaşım vardı: her adımda $x^n$ ve $n!$'i baştan bulup bölmek ya da $x^{n+1} = x^n \cdot x$ ve $(n+1)! = n! \cdot (n+1)$ eşitlikleriyle önceki değeri güncellemek (ekrandan, 00:10:00).
  - Kötü çözümde dış döngünün içinde biri kuvvet, biri faktöriyel için iki iç döngü vardır. Her terimde yaklaşık $2k$ işlem yapılır; toplam iş $n^2$ mertebesine çıkar.
  - İyi çözümde `pay` ve `payda` döngüden önce 1 yapılır, her adımda `pay = pay * x;` ve `payda = payda * i;` ile güncellenir. Toplam iş $n$ mertebesine iner.
  - `pay` ve `payda` tam sayı olduğu için bölmeden önce açık tip dönüşümü yapılır: `sonuc = sonuc + ((float)pay)/payda;`. Öncelik sırasından emin değilseniz parantez kullanın.
  - Çarpımla biriken değişken 0 ile değil 1 ile başlatılır; 0 ile başlarsa sonuç hep 0 kalır.
  - $x=3$ ve 11 terimle sonuç 20.08410 çıkar, gerçek değer $e^3 \approx 20.0855$'tir. Aradaki fark kesme hatasıdır.
  - Terim sayısı büyüyünce `int` taşar ($2^{31}-1$ sınırı) ve sonuç bozulur. Derste 25 terimle 27.64 gibi yanlış bir değer görüldü.
  - `printf` ekrana bastığı karakter sayısını döndürür. Derste `printf("%d", printf(...))` ile gösterildi.
- Fibonacci ve algoritmik iyileştirme
  - Önceki derste diziyle ve iki değişkenle yazılan Fibonacci çözümleri $n$ işlem gerektirir.
  - Kuvveti yarıya bölerek hesaplamak ($x^n = x^{n/2} \cdot x^{n/2}$) işlem sayısını $\log n$'e indirir. Fibonacci de bir kuvvet hesabına çevrilirse $\log n$ adımda bulunabilir.
  - Arama aralığını tam ortadan bölmek yerine başka bir oranla (örneğin $3/4$) bölmek şanslı durumda daha az yere bakmayı sağlar. Sonuç verinin dağılımına bağlıdır.
- Armstrong sayıları (basamak küpleri toplamı kendine eşit sayılar)
  - Soru: 1 ile 1000 arasında basamaklarının küplerinin toplamı kendisine eşit sayıları bulmak (ekrandan, 01:20:00). Dizi kullanılmaz.
  - Üç basamak için basamaklar `% 10` ile alınır, sayı `/ 10` ile kısaltılır; bu üç kez tekrarlanır (ekrandan, 00:50:00). Sonuç: 1, 153, 370, 371, 407. Slayttaki listede 407 eksikti.
  - Genel çözümde iç döngü `while(num>0)` olur. `do-while` ile de aynı sonuç çıkar, çünkü sayı en az 1'dir (ekrandan, 01:15:00).
  - Basamak sayısı kadar kuvvet alınırsa (4 basamak için 4. kuvvet) 1634 de bulunur. Bunun için önce bir döngüyle basamaklar sayılır.
- Dizide eleman arama
  - Sırasız bir dizide ilk geçtiği yeri bulmak `while` ister. $k$. geçtiği yer için önce kaç kez geçtiği sayılabilir, sonra yeniden aranır; toplam $2n$, yani $n$ mertebesindedir.
  - Son geçtiği yeri bulmak için diziyi sondan aramak gerekir. En iyi durumda 1, en kötü durumda $n$ karşılaştırma yapılır.
- Önermeler ve karşıt örnek
  - Önerme, sonucu doğru ya da yanlış olan hüküm cümlesidir.
  - $\forall n \in \mathbb{N}^+$ için $n^2 + n + 41$ asal mıdır? $0 < n < 40$ için asaldır, $n = 40$ için $1681 = 41^2$ çıkar. Önerme yanlıştır (ekrandan, 01:20:00).
  - Doğruluğu göstermek sonsuz bir döngü gerektirir. Yanlışlığı göstermek için tek bir karşıt örnek yeter. Bu yüzden döngü bir `flag` ile kurulur.
  - Asallık testi: 2'den başlayarak $n-1$'e kadar bölen aranır. `while(N % i != 0 && i < N) i++;` döngüsünden sonra `i == N` ise sayı asaldır (ekrandan, 01:35:00). Bakılan üst sınır $n/2$'ye ya da $\sqrt{n}$'e indirilebilir. Eratosthenes kalburu bilinen bir hızlandırmadır.
  - $a^4 + b^4 + c^4 = d^4$ denkleminin pozitif doğal sayılarda çözümü olmadığı önermesi: çözüm $a=95800$, $b=217519$, $c=414560$, $d=422481$ ile vardır. Yanlışlığı ancak 1988'de bulunabildi (ekrandan, 01:20:00). Arama iç içe döngülerle yapılır; bir örnek bulununca bütün döngüler `flag` ile durdurulur.
  - "2 dışındaki her çift tam sayı iki asalın toplamıdır" önermesinin doğru mu yanlış mı olduğu bilinmiyor. 8 için $3+5$ bulunur, ama bu önermeyi kanıtlamaz (ekrandan, 01:50:00).
- C temellerinin tekrarı
  - Akış diyagramı sembolleri: başla/bitir, giriş/çıkış, işlem dikdörtgeni, `for`, `while`, `repeat-until`/`do-while` ve `if` (ekrandan, 02:10:00). `if`'in iki kolu da aşağı gider; bir kolu yukarı giderse bu bir döngü olur.
  - Değişkenin özellikleri: etiket (ad), adres, değer, tür, değer aralığı (range), boyut. Bir de değer tipi / referans tipi ayrımı vardır: değer tipi derin kopya (deep copy), referans tipi sığ kopya (shallow copy) ile aktarılır.
  - İsimlendirme: harf ya da `_` ile başlar, rakamla başlamaz, `_` dışında özel karakter içermez, ayrılmış kelime olamaz, büyük-küçük harf duyarlıdır. Birden fazla kelimede camelCase önerilir (`maxNumber`).
  - Skaler veri tipleri tablosu (ekrandan, 02:20:00), `sizeof` operatörü, `const` ve `#define` (metin yerine koyma), literal sonekleri (`U`, `L`), sekizli (`0` önekli) ve onaltılı (`0x`) yazım.
  - Ondalık ayırıcı virgül değil noktadır. `1.5e-2` geçerlidir, virgüllü yazım geçersizdir.
  - Giriş/çıkış: `printf`, `scanf`, `puts`, `gets`, `getchar` (ekrandan, 02:25:00). Biçim belirteçleri `%c`, `%d`, `%s`, `%ld`, `%u`, `%f`, `%lf`, `%x`. `scanf` ile karakter dizisi okunurken `&` yazılmaz, çünkü dizinin adı zaten adrestir. `scanf("%s")` boşlukta durur.
  - Tip karışımı: `num = 2 * 1.2;` sonucu `num`'un türüne bağlıdır (`int` ise 2, `double` ise 2.4). `2.0 + 1/2` sonucu 2.0'dır, çünkü `1/2` tam sayı bölmesidir (ekrandan, 02:30:00). Örtük dönüşüm üst kümeye doğru olur; açık dönüşüm cast operatörüyle yapılır. Ondalıklı sayı tam sayıya atanınca kesilir (2.99 → 2).
  - Operatör önceliği ve birleşme yönü (associativity) (ekrandan, 02:40:00): `X = Y*t/z*f(u) + l;` ifadesinde önce fonksiyon çağrısı, sonra soldan sağa çarpma/bölme, sonra toplama, en son atama yapılır. Atama ve `?:` sağdan sola birleşir: `x=y=t=5+t;` ifadesinde $t=8$ ise üçü de 13 olur.
  - `C[i++]=K[j++]` ifadesinde atama `i` ve `j`'nin eski değerleriyle yapılır, ikisi sonra artar (ekrandan, 02:50:00).
  - `++i` ile `i++` farkı, `8/3++` ifadesinin lvalue hatası vermesi ve derleyici optimizasyonu.

## Hocanın Özellikle Vurguladığı Kısımlar

- Hazır fonksiyon değil, algoritma
  - Bu bir algoritma dersidir. Sınavda `pow` gibi hazır fonksiyonlar yerine işlemi en verimli biçimde kendiniz yazmanız istenebilir.
- Önceki sonucu kullanmak
  - $x^{n+1} = x^n \cdot x$ ve $(n+1)! = n!(n+1)$ ile iç döngüler kalkar; $n^2$ mertebeli çözüm $n$ mertebesine iner.
- Karşıt örnek
  - Bir önermenin doğruluğunu göstermek için binlerce çalışan örneğe güvenilemez. Yanlışlığını göstermek için tek bir karşıt örnek yeter, doğruluğu için ispat gerekir.
- Akış diyagramında `if`
  - `if`'in iki kolu da aşağı gider. Sınavda en sık görülen hatalardan biri budur.
- Tip dönüşümü
  - Hem sağ tarafın hem sol tarafın türüne bakılır. Tam sayı bölmesinde ondalık kısım atılır.
- Öncelik tablosu
  - Operatör önceliği ezberlenmez; tabloya bakılır ya da parantez kullanılır.
- Bol pratik
  - En basit IDE ile bol kod yazın, hata yapın ve hatalarınızı giderin. IDE önerilerine körü körüne güvenmeyin.

## Kısa Tekrar Notları

- $e^x$: `pay *= x; payda *= i; sonuc += (float)pay/payda;` ile $O(n)$.
- Çarpımla biriken değişken 1 ile, toplamla biriken değişken 0 ile başlar.
- `int` sınırı $2^{31}-1 = 2\,147\,483\,647$; $3^{20}$ ve $13!$ bu sınırı aşar.
- Basamak alma: `digit = num % 10; num /= 10;`, döngü koşulu `num > 0`.
- 3 basamaklı Armstrong sayıları: 1, 153, 370, 371, 407; 4. kuvvetle 1634.
- $n^2+n+41$, $n=40$ için $41^2$ olduğundan asal değildir.
- Asallık: 2'den $\sqrt{n}$'e kadar bölen yoksa asal.
- Karşıt örnek bulununca bütün iç içe döngüler `flag` ile kesilir.
- `1/2 == 0`; `2.0 + 1/2 == 2.0`; `(float)j / k` ile önce dönüşüm yapılır.
- Atama sağdan sola birleşir; `*`, `/`, `%` soldan sağa.
- `scanf` ile dizgi okurken `&` yok; diğer türlerde `&` gerekir.

## Detaylı Açıklamalar

- Ders, $e^x$ serisinin iki farklı kodlamasıyla başladı. İlk çözümde dış döngü `for(i=1;i<=N;i++)` her terimi dolaşır. İçeride `pay` ve `payda` her terimde 1'e çekilir, iki ayrı `for(j=1; j<=i; j++)` döngüsüyle $x^i$ ve $i!$ hesaplanır (ekrandan, 00:15:00 ve 00:25:00). Hoca bu çözümü kâğıt üzerinde analiz etti: $k$. terimde kuvvet ve faktöriyel için toplam $2k$ işlem yapılır; $n$ terim için iş $n^2$ mertebesindedir. İkinci çözümde iç döngüler kalkar; `pay` ve `payda` önceki değerlerinden güncellenir. Çıktılar aynıdır, işlem sayısı $n$ mertebesine iner. Derste kullanılan iki kodun tam hali aşağıdadır. Kodlar ekrandaki satırlardan kuruldu; `gcc -Wall` ile derlendi ve $x=3$ için `Sonuc = 20.08410` çıktısını verdi.

```c
#include <stdio.h>

int main(){
    int x;
    int N=11;
    int i, j;
    float sonuc=1.0;
    int pay, payda;
    printf("Enter x"); scanf("%d",&x);
    for(i=1;i<=N;i++){
        pay=1;
        for(j=1; j<=i; j++){
            pay = pay * x;
        }
        payda=1;
        for(j=1; j<=i; j++){
            payda = payda * j;
        }
        sonuc = sonuc + ((float)pay)/payda;
    }
    printf("\nSonuc = %2.5f\n", sonuc);
    return 0;
}
```

```c
#include <stdio.h>

int main(){
    int x;
    int N=11;
    int i;
    float sonuc=1.0;
    int pay=1, payda=1;
    printf("Enter x"); scanf("%d",&x);
    for(i=1;i<=N;i++){
        pay = pay * x;
        payda = payda * i;
        sonuc += (float)pay/payda;
    }
    printf("\nSonuc 2 = %2.5f\n", sonuc);
    return 0;
}
```

- Ders sonrası not: Derste $N=15$ ile 20.096 görüldü ve hoca hassasiyetin ne kadar doğru olduğunu bilmediğimizi söyledi. Ajanın denemesinde de iki kod $N=15$ için 20.09694 verdi. Python ile 16 terimin gerçek toplamı 20.08553'tür. Sapmanın nedeni `int payda`'nın $13! = 6\,227\,020\,800$ değerinde taşmasıdır; `pay` da $3^{20}$'de taşar. Doğru sonuç için `double` ya da `long long` kullanılmalıdır.
- Armstrong sorusunda bir öğrenci basamakları `% 10` ve `/ 10` ile almayı önerdi. Üç basamaklı sürüm üç ayrı adımla yazıldı; ardından basamak sayısı büyüyünce bu adımların bir `while` döngüsüne konması gerektiği konuşuldu. Döngülü sürüm (ekrandan, 01:10:00):

```c
#include <stdio.h>

int main(){
    int i, num, digit, sum;
    for(i=1;i<=99999;i++){
        num = i;
        sum = 0;
        while(num>0){
            digit = num % 10;
            sum += digit*digit*digit;
            num /=10;
        }
        if(sum == i){
            printf("%d \n", sum);
        }
    }
    return 0;
}
```

  Derste üst sınır büyük seçildiğinde program uzun süre aradı, ama 407'den sonra yeni bir sayı bulamadı. Yukarıdaki kod 99999 sınırıyla derlendi ve çalıştırıldı; çıktısı 1, 153, 370, 371, 407 oldu. Hocanın açıklaması şöyleydi: 4 ve daha fazla basamaklı sayılarda basamak küpleri toplamı sayının kendisine yetişemez. `do { ... } while(num>0);` sürümü Dev-C++ hata ayıklayıcısında `digit`, `sum`, `num` izlenerek adım adım çalıştırıldı (ekrandan, 01:15:00). `num` en az 1 olduğu için iki döngü aynı sonucu verir.
- Önermeler bölümünde $n^2+n+41$ örneğinde döngü bir `flag` ile kurulur. Önerme bozulana kadar $n$ artırılır; içeride ayrıca bir asallık testi gerekir. Hocanın OneNote'ta çizdiği test `i=2; while(N % i != 0 && i < N) i++;` döngüsü ve ardından `if(i == N)` kontrolüdür (ekrandan, 01:35:00). $N=15$ için $i=3$'te bölen bulunur, $i \neq 15$ olduğundan sayı asal değildir. Bu iki parçayı birleştiren tam kod derste yazılmadı, öğrencilere bırakıldı. Ajan bir çözüm yazıp test etti; çözüm genişletilmiş nottaki Örnek Sorular bölümündedir.
- $a^4+b^4+c^4=d^4$ için bir öğrenci üç iç içe döngü önerdi. Hoca sınırı belli olmayan bir aramada `for` yerine koşulla duran `while` gerektiğini ve dördüncü kök almak yerine $d$'nin de bir döngüyle aranabileceğini söyledi. Ayrıca bir çözüm bulununca bütün döngülerin aynı `flag` ile durdurulması gerektiğini vurguladı.
- İkinci yarıda C tekrar slaytı işlendi. Skaler tipler tablosu (ekrandan, 02:20:00):

| Tip | Boyut (bayt) | Alt sınır | Üst sınır |
|---|---|---|---|
| `char` | 1 | -128 | 127 |
| `unsigned char` | 1 | 0 | 255 |
| `short int` | 2 | -32768 | 32767 |
| `unsigned short int` | 2 | 0 | 65535 |
| `int` | 4 | -2,147,483,648 | 2,147,483,647 |
| `unsigned int` | 4 | 0 | 4,294,967,295 |
| `long int` | 8 | $-2^{63}$ | $2^{63}-1$ |
| `unsigned long int` | 8 | 0 | $2^{64}-1$ |
| `float` | 4 | | |
| `double` | 8 | | |

- Ders sonrası not: Slaytta `unsigned short int` üst sınırı 65536 yazıyor; doğrusu $2^{16}-1 = 65535$'tir (tabloya doğrusu yazıldı). Hoca `int` aralığını sözlü olarak "eksi 2 üzeri 32 ile 2 üzeri 31 eksi 1" diye söyledi; doğrusu $-2^{31}$ ile $2^{31}-1$'dir. `long int`'in 8 bayt olması platforma bağlıdır; derste kullanılan 64 bit Windows derleyicisinde `long` büyük olasılıkla 4 bayttır, 8 bayt için `long long` kullanılır.
- Operatör önceliğinde cppreference tablosu açıldı (ekrandan, 02:40:00). Cast operatörü bölmeden önce gelir; `(float)j / k` ifadesinde önce `j` dönüştürülür. Atama en sonda yapılır ve sağdan sola birleşir. `++i` ile `i++` karşılaştırmasında hoca, `i++`'nın eski değeri geçici bir yerde tuttuğu için optimize etmeyen bir derleyicide bir adım fazla iş yapabileceğini söyledi. Modern derleyiciler ikisini de aynı artırma komutuna çevirebilir. `8/3++` yazımı derlenmez; `gcc` "lvalue required as increment operand" hatası verir, çünkü `++` yalnız değişkene uygulanır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
