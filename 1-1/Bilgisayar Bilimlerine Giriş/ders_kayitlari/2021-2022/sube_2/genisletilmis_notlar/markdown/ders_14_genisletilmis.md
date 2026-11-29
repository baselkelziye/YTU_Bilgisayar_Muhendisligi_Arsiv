# Ders 14 Genişletilmiş Notu: Uygulama 3: Dizi Problemleri için Akış Diyagramı ve C Kodu

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun yapısı
- 2. Soru 1: Elemanları önceki ve sonraki elemanın çarpımıyla değiştirme
- 3. Soru 1'in C koduna geçirilmesi
- 4. Soru 2: Dizideki mükemmel sayıların adedi
- 5. Soru 3: Diziyi ekstra dizi kullanmadan ters çevirme
- 6. Soru 4: Negatif ve pozitif elemanların ortalaması
- Örnek Sorular

## 1. Oturumun yapısı

Bu kayıt bir uygulama (problem çözümü) oturumudur. Ekranda "BBG, Uygulama-3" başlıklı bir sunum açıktır (ekrandan, 00:20:00). Her soruda önce soru gösterilir, öğrencilere birkaç dakika akış diyagramı çizmeleri için süre verilir, sonra çözüm birlikte kurulur. Akış diyagramları diagrams.net (draw.io) ile çizilir (ekrandan, 00:45:00); C kodları Dev-C++ 5.11 ve TDM-GCC 4.9.2 derleyicisiyle yazılır ve çalıştırılır (ekrandan, 00:55:00).

Oturumda dört dizi sorusu çözülür. Birinci ve üçüncü sorunun hem akış diyagramı hem C kodu, ikinci ve dördüncü sorunun yalnız akış diyagramı yapılır. Akış diyagramı ile C kodu arasındaki farklar (indisler, değişken tanımlama, bellek ayırma) birinci sorunun kodu yazılırken ayrıntılı anlatılır.

## 2. Soru 1: Elemanları önceki ve sonraki elemanın çarpımıyla değiştirme

### 2.1 Soru

Elemanları kullanıcı tarafından girilen bir dizideki elemanların değerleri, önceki ve sonraki elemanın çarpımı ile değiştirilecektir (ekrandan, 00:35:00). Slayttaki örnek:

```text
Dizi     = {2, 3, 4, 5, 6}
           {2*3, 2*4, 3*5, 4*6, 5*6}
Son hali = {6, 8, 15, 24, 30}
```

İlk elemanın öncesi olmadığı için kendisi ile sonraki eleman çarpılır ($2 \cdot 3 = 6$). Ortadaki her eleman önceki ve sonraki elemanın çarpımı olur: $2 \cdot 4 = 8$, $3 \cdot 5 = 15$, $4 \cdot 6 = 24$. Son elemanın sonrası olmadığı için kendisi ile önceki eleman çarpılır ($5 \cdot 6 = 30$). Sonuç ekrana yazdırılır.

Bir öğrenci sondan başa doğru gitmeyi önerdi; anlatıma göre sondan da baştan da gidilebilir. Derste baştan gidildi.

### 2.2 Diziyi okuma

Akış diyagramı her zamanki gibi başlar: kullanıcıya "Dizi boyutunu giriniz" mesajı verilir, N okunur, sonra `i <- 1, N, 1` döngüsüyle her adımda `A[i]` okunur (ekrandan, 00:45:00). Akış diyagramında dizi indisi 1'den başlar ve N'e kadar birer birer artar.

Döngü bloğunda okun nereden çıkıp nereye döndüğüne dikkat edilmelidir; ödevlerde dönüş okunun yanlış yere bağlandığı çok görülmüştür.

Diziyi `A[N]` diye tek blokta okumak da bazen kabul edilir, ama dersin başında döngüyle okumak istenir; konu oturmadan `A[N]` yazmak, `A[N]`'in bütün diziyi temsil ettiği yanılgısına yol açar (bkz. 3.6).

### 2.3 Eski değeri kaybetmeme sorunu

İlk ve son elemanın işlenişi farklı olduğu için ilk eleman döngüden önce hesaplanır. Ancak bir sorun vardır: ilk eleman $2 \cdot 3 = 6$ olarak değiştirildiğinde, ikinci eleman için gereken $2 \cdot 4$ çarpımındaki eski 2 kaybolur. Bu yüzden ilk eleman değiştirilmeden önce eski değeri bir değişkende saklanır:

```text
prev = A[1]
A[1] = A[1] * A[2]
```

### 2.4 Kullanıcı girdisi kontrolüne bir örnek

Öğrencilerin sık sorduğu "kullanıcının girdisini kontrol edecek miyiz?" sorusuna burada bir örnek verilir. Kullanıcı dizi boyutunu 1 girerse yukarıdaki blokta kullanılan `A[2]` yoktur. Bu yüzden işlemlerin önüne bir karar bloğu konur: `N > 1` doğruysa hesaplamalar yapılır, yanlışsa doğrudan dizi yazdırma bloğuna gidilir (ekrandan, 00:50:00).

### 2.5 Ortadaki elemanlar için döngü

İlk eleman işlendiği için döngü 2'den başlar. N. elemanın da sonraki komşusu olmadığından döngü N-1'de biter: `i <- 2, N-1, 1`. Döngünün gövdesi şöyledir (ekrandan, 00:50:00):

```text
curr = A[i]
A[i] = prev * A[i+1]
prev = curr
```

`curr`, değiştirilmeden önceki şimdiki değeri saklar; çünkü bir sonraki adımda bu değer "önceki" olarak lazım olacaktır. Örnekte `i = 2` iken `curr = 3` olur, `A[2] = prev * A[3]` ile $2 \cdot 4 = 8$ hesaplanır, sonra `prev = 3` yapılır. Döngü N-1'e kadar böyle devam eder.

**Soru:** Daha önce kullandığımız `i` değişkenini bu döngüde yeniden kullanabilir miyiz? **Cevap:** Evet. Art arda gelen ayrı döngülerde `i` her döngünün başında yeniden başlatıldığı için sorun yoktur. Okuma döngüsü bittiğinde `i` N+1 olarak çıkmıştır; ikinci döngü onu 2'den yeniden başlatır. İki döngü iç içe olsaydı ve ikisinde de `i` kullanılsaydı, iç döngü dıştakinin `i` değerini değiştireceği için `i` ve `j` gibi farklı adlar gerekirdi.

### 2.6 Son eleman ve yazdırma

Döngüden sonra son eleman, kendisi ile önceki elemanın (saklanmış eski değeri `prev`) çarpımı olarak hesaplanır: `A[N] = A[N] * prev`. Döngüden `i` N olarak çıktığı için `A[i]` de yazılabilir. Ardından `if` bloğu kapanır, dizi bir döngüyle yazdırılır ve akış "stop" bloğunda biter.

Bu sırada bir öğrencinin uyarısıyla diyagramdaki bir eksik düzeltildi <!-- BELİRSİZ: altyazıda uyarının neyle ilgili olduğu net değil (00:49:35) -->. Son elemanın formülü "bir önceki değişken (`prev`) çarpı kendisi" olarak tekrarlandı.

## 3. Soru 1'in C koduna geçirilmesi

### 3.1 Ortam

Bölümde C kullanılan derslerin laboratuvarlarında Dev-C++ kuruludur. Ödev formatı dokümanında kullanılan IDE ve derleyici sürümü yazılıdır; gönderilen kodun değerlendirme ortamında çalışması için bu ayrıntılara uyulması istenir. Sürüm farkı bile kodun çalışmamasına yol açabilir. Dosya varsayılan olarak C++ (`.cpp`) kaydedilebilir; `.c` olarak kaydetmek gerekir.

### 3.2 Programın iskeleti

`#include` ile kütüphane eklenir. `printf` ve `scanf` gibi giriş-çıkış işlemleri için standart giriş-çıkış kütüphanesi `stdio.h` gerekir. Ardından "driver" fonksiyonu denen `main` tanımlanır: `int main()`. Buradaki `int` fonksiyonun dönüş tipidir; `void` olsaydı fonksiyon değer döndürmezdi. Program sonunda `return 0;` işletim sistemine programın başarıyla bittiğini bildirir. Fonksiyonlar ve dönüş tipleri ileride ayrıntılı işlenecektir.

### 3.3 Değişken tanımlama ve dizi boyutu

Akış diyagramında değişken tanımlanmaz, ama C'de kullanılan her değişken önce tanımlanmalıdır (bu her dil için geçerli değildir). `int` tamsayı değişken tanımlar; aynı satırda birden çok değişken virgülle ayrılarak tanımlanır.

Dizi için önemli bir fark vardır. Program çalıştırılınca işletim sistemi önce program için bellekte yer ayırır. Bir tamsayı dört byte yer kaplar ve dizinin her elemanı için ayrı yer ayrılır; bu yüzden dizinin ne kadar yer kaplayacağı en başta bilinmelidir. `int A[n]` gibi bir yazım Dev-C++'ta çalışabilir, ama yanlış bir kullanım sayılır. Çalışma zamanında bellek ayırma ileride öğretilecektir; şimdilik diziye büyük sabit bir boyut verilir (`A[50]`) ve kullanıcıdan alınan `n` kadar eleman kullanılır.

Birbiriyle ilgisiz değişkenler okunabilirlik için ayrı satırlarda tanımlanır: döngü indisi `i` ayrı, `prev` ve `curr` ayrı satırdadır. Kod yazarken yeni bir değişken gerekirse başa dönülüp tanımı eklenir.

### 3.4 printf, scanf ve `&`

`printf` ekrana yazmak için kullanılır; mesaj çift tırnak içinde verilir. `scanf` okuma yapar; tamsayı için `%d` kullanılır. Kayan noktalı sayılarda `float` için `%f`, `double` için `%lf` kullanılır.

`scanf("%d", &n)` içindeki `&` değişkenin adresine erişir: kullanıcı 5 girdiğinde 5 değeri bellekte `n`'nin adresine yazılır. `scanf` ekrana mesaj yazmaz; mesaj için önce `printf` kullanılır.

`printf("%d adet eleman giriniz", n)` satırında ise `&` yoktur, çünkü burada değişkenin değeri gerekir. Kullanıcı 5 girdiyse ekranda "5 adet eleman giriniz" yazar. Mesaja sabit bir sayı yazmak yerine değişkeni kullanmak, kullanıcının kaç eleman gireceğini doğru bildirir.

`\n` ekranda alt satıra geçirir; `\t` sekme (tab) boşluğu bırakır.

### 3.5 İndisler: akış diyagramında 1..N, C'de 0..N-1

Akış diyagramında dizinin ilk indisi 1, son indisi N'dir. C'de ilk indis 0, son indis N-1'dir. Bu yüzden okuma döngüsü `for(i=0; i<n; i++)` olarak yazılır. Kullanıcıya "0. elemanı giriniz" yerine "1. elemanı giriniz" demek için mesajda `i+1` yazdırılır.

`i++` kısa yazımdır ve `i = i + 1` anlamına gelir; `i--` de `i = i - 1` demektir.

**Soru:** Döngüde `i` tekrar `int` diye tanımlanmalı mı? **Cevap:** Hayır; `i` en başta tanımlandı. Ayrıca `for(int i=0; ...)` yazımı başka IDE'lerde çalışsa da kullanılan Dev-C++ sürümü ve ayarında hata verir; değişkenler fonksiyonun başında tanımlanmalıdır. Bu tamamen kullanılan ortamla ilgilidir; kod mantığında bir sorun yoktur.

> **Ek bilgi (derste anlatılmadı):** Döngü başlığında değişken tanımlamaya C99 standardıyla izin verilmiştir. GCC 4.9 sürümü C dosyalarını varsayılan olarak daha eski bir standartla (gnu89) derlediği için bu yazım orada hata verir; `-std=c99` seçeneğiyle izin verilebilir. Derste bu ayarın her öğrenci için ayrı ayrı yapılamayacağı söylendi.

### 3.6 `if` bloğu ve indislerin kaydırılması

`if(n>1){ ... }` yazılır. `if` normalde `if-else` yapısındadır: süslü parantez içindeki ilk kısım doğru durumda, `else` kısmı yanlış durumda yapılır. Yanlış durumda yapılacak iş yoksa `else` yazılmaz.

Akış diyagramındaki ifadeler C'ye geçirilirken bütün indisler bir azaltılır: ilk eleman `A[0]`, ikinci `A[1]`, son eleman `A[n-1]` olur. Bu yüzden ortadaki elemanları işleyen döngü `for(i=1; i<n-1; i++)` şeklindedir; `n-1` dahil edilmez, çünkü o son elemandır ve ayrı işlenir.

Döngüden çıkıldığında `prev` ve `i` değerlerini korur; aynı fonksiyon içinde akış devam ettiği sürece hiçbir değişkenin değeri silinmez. Fonksiyonlar görüldüğünde değişkenlerin kapsam dışında silindiği görülecektir.

Bir döngü ya da `if` altında tek komut varsa süslü parantez olmadan yalnız o komut çalışır; birden çok komut için parantez gerekir. Sonradan satır eklerken hata yapmamak için parantezleri baştan koymak önerilir.

### 3.7 Tam kod ve çalıştırma

Derste yazılan kod (ekrandan, 01:05:00, 01:15:00, 01:35:00):

```c
#include<stdio.h>

int main(){
    int n, A[50]; //the size of the array, array
    int i;
    int prev, curr;

    printf("Lutfen dizi boyutunu giriniz:");
    scanf("%d", &n);

    printf("%d adet eleman giriniz", n);
    for(i=0;i<n;i++){
        printf("\n%d. elemani giriniz:", i+1);
        scanf("%d",&A[i]);
    }

    if(n>1){
        prev = A[0];
        A[0] = A[0] * A[1];

        for(i=1;i<n-1;i++){
            curr=A[i];
            A[i] = prev*A[i+1];
            prev = curr;
        }

        A[n-1] = A[n-1]*prev;
    }

    printf("\nSonuc:");

    for(i=0;i<n;i++){
        printf("%d\n", A[i]);
    }

    return 0;
}
```

Derste program 5 elemanla çalıştırıldı ve `2 3 4 5 6` girdisi için `6, 8, 15, 24, 30` sonucu satır satır yazdırıldı; dönüş değeri 0 görüldü. Kod `gcc -Wall` ile uyarısız derlendi ve aynı girdiyle aynı sonucu verdi; `n = 1` girildiğinde eleman değişmeden yazdırıldı (ajan tarafından test edildi).

Kodu en baştan sona hatasız yazıp sonra çalıştırmak gerekmez; bir kısmı yazılıp çalıştırılır, doğru olduğu görülünce devam edilir. Program F11 ya da "Execute" menüsüyle çalıştırılabilir. Konsol penceresinin renkleri ayarlardan değiştirilebilir, ama dersin amacı IDE öğretmek değil, akış diyagramını koda geçirebilecek kadar C öğretmektir.

### 3.8 Ek sorular

**Soru:** Döngüdeki bütün elemanlar aynı anda (tek satırda) girilebilir mi? **Cevap:** Evet, hata alınmaz; denenerek görülebilir. Dizi elemanları kodun içinde de verilebilir; bunlar ileride öğrenilecektir.

**Soru:** Döngü N-1 dahil gitsin istenirse ne yapılır? **Cevap:** `<=` kullanılır. Genelde `0`'dan `n`'e kadar eşitliksiz (`i < n`) yazılır; `i` n'e eşit olunca döngüden çıkılır.

Yorum satırı için `//` yazılır; o noktadan satır sonuna kadar her şey yorum olur (örnekte `//the size of the array, array`). `/* ... */` ise birden çok satırı yoruma alır. Ödevlerde kodun anlaşılır olması için yorum yazılması önerilir.

## 4. Soru 2: Dizideki mükemmel sayıların adedi

### 4.1 Soru

Mükemmel sayılar kendisi hariç pozitif tam bölenlerinin toplamına eşit olan sayılardır (perfect number). Örnek: $6 = 1+2+3$, $28 = 1+2+4+7+14$. Elemanları kullanıcı tarafından girilen bir dizide kaç adet mükemmel sayı olduğunu bulan algoritmanın akış diyagramı çizilecektir (ekrandan, 01:20:00).

### 4.2 Akış diyagramı

Dizi boyutu ve elemanlar önceki soruda olduğu gibi okunur. Kaç tane mükemmel sayı olduğu bulunacağı için bir sayaç tanımlanır ve henüz hiç bulunmadığı için sıfırdan başlatılır: `n_count = 0` (ekrandan, 01:25:00).

Sonra `i <- 1, N, 1` döngüsüyle bütün elemanlar gezilir. Her elemanın bölenleri toplanacağı için bir `toplam` değişkeni tutulur ve bu değişken her elemanda döngünün başında sıfırlanır. Sıfırlanmazsa önceki elemanın toplamı üzerine eklenir ve yeni eleman için baştan başlanmamış olur.

Bölenlere bakmak için iç içe ikinci bir döngü kurulur. Dış döngü `i` ile diziyi gezdiği için iç döngüde farklı bir değişken (`j`) kullanılır. Bölen ararken 1'den sayının kendisine kadar gitmek gerekmez; sayının yarısına kadar bakmak yeterlidir. Bu yüzden iç döngü `j <- 1, A[i]/2, 1` şeklindedir ve döngü gereksiz yere dönmez.

İç döngüde bölünebilme mod (kalan) ile kontrol edilir: `(A[i] % j) = 0` doğruysa `toplam = toplam + j` yapılır; yanlışsa bir şey yapmaya gerek yoktur (ekrandan, 01:30:00).

İç döngü bitince `toplam = A[i]` diye sorulur. Doğruysa sayı mükemmeldir ve sayaç artırılır: `n_count = n_count + 1`. Yanlış durumda yapılacak bir şey yoktur. Dış döngü de bittiğinde `n_count` ekrana yazdırılır ve akış biter.

### 4.3 6 sayısı için iz

| j | 6 % j | toplam |
|---|---|---|
| (başlangıç) | | 0 |
| 1 | 0 | 0 + 1 = 1 |
| 2 | 0 | 1 + 2 = 3 |
| 3 | 0 | 3 + 3 = 6 |

$6/2 = 3$ olduğu için 4'e bakılmaz; döngü biter. Toplam 6'ya eşit olduğu için 6 mükemmel sayıdır ve sayaç bir artar. Bölünmeyen bir $j$ olsaydı hiçbir şey yapılmadan devam edilirdi.

> **Ek bilgi (derste anlatılmadı):** Sayının kendisi hariç en büyük pozitif böleni en fazla sayının yarısıdır, çünkü 1'den büyük en küçük bölen en az 2'dir. Bu yüzden $A[i]/2$'den büyük $j$ değerleri (sayının kendisi dışında) bölen olamaz ve aranmaları gereksizdir.

## 5. Soru 3: Diziyi ekstra dizi kullanmadan ters çevirme

### 5.1 Soru ve önerilen çözümler

Elemanları kullanıcı tarafından girilen bir dizi, özellikle ekstra dizi kullanmadan ters çevrilecektir: `1-2-3-4` dizisi `4-3-2-1` olur.

Bir öğrenci şu çözümü önerdi: dizinin yarısına kadar ilk elemanla sondan birinciyi, ikinciyle sondan ikinciyi yer değiştirmek; boyut tekse ortadaki eleman zaten yerinde kalır. Bu, döngüyü dizi boyutunun yarısı kadar döndürmek demektir ve doğru bir çözümdür.

Derste bunun yanında, ileride görülecek bir algoritmaya benzeyen iki indisli bir yaklaşım gösterildi. Biri baştaki elemanı (`pre`, "previous" ya da "start"), biri sondaki elemanı (`last`, "end") gösteren iki indis tutulur. Bu indislerin gösterdiği elemanlar değiş tokuş (swap) edilir, sonra baştaki indis bir artırılır, sondaki bir azaltılır ve işlem tekrarlanır. Tahtada çizilen 2, 3, 4, 5 örneğinde ilk swap'tan sonra dizi 5, 3, 4, 2; ikinci swap'tan sonra 5, 4, 3, 2 olur.

Durma koşulu: baştaki indis her zaman sondaki indisten küçük olmalıdır. Tek boyutlu bir dizide iki indis ortada eşitlenir, çift boyutluda birbirini geçer; iki durumda da koşul yanlış olur ve dizi ters çevrilmiş olur. Bu yüzden yalnız `pre < last` kontrolü yeterlidir.

### 5.2 Akış diyagramı

Dizi okunduktan sonra `pre = 1`, `last = N` başlatılır (ekrandan, 01:40:00). Bir while döngüsü (karar bloğu ve dönüş oku) kurulur: `pre < last` olduğu sürece swap yapılır.

Swap'ı öğrenciler söyledi:

```text
temp = A[pre]
A[pre] = A[last]
A[last] = temp
```

Ardından okunabilirlik için ayrı bir işlem bloğunda `pre = pre + 1`, `last = last - 1` yapılır ve ok karar bloğuna geri bağlanır. Okun karar bloğunun doğru köşesine geldiğine dikkat edilmeli, döngü `if` ile karıştırılmamalıdır. Koşul yanlış olunca döngüden çıkılır ve dizi yazdırılır.

**Soru:** Bu, for döngüsünde tek indis kullanılarak yapılabilir mi? **Cevap:** Evet; `A[i]` sondan karşılığı olan elemanla yer değiştirilerek tek `i` ile yapılabilir (öğrencinin önerdiği yarıya kadar dönen çözüm) <!-- BELİRSİZ: öğrencinin söylediği indis ifadesi altyazıda bozuk (01:42:41) -->. C'de bir for döngüsünde iki değişken de kullanılabilir: `i` 0'dan, `j` n-1'den başlatılır, virgülle ayrılır; her adımda `i` bir artırılır, `j` bir azaltılır (örneğin `i < n/2` koşuluyla). Sağlamasını yapmak öğrencilere bırakıldı.

### 5.3 Debug

Kod yazılmadan önce kısaca debug gösterildi. Bazen hata o kadar basittir ki kişi kendisinden beklemediği için göremez; noktalı virgül eksikliği derleyicide hemen görünür ama küçük mantık hataları görünmez. Bunun için şüphelenilen yere bir breakpoint konur (örnekte döngü içindeki `curr=A[i];` satırı, ekrandan, 01:45:00). Program debug modunda çalıştırılınca orada durur; o ana kadarki değişken değerleri incelenir, sonra adım adım ilerleyerek hata aranır. Ayrıntısı sonraki dönemde anlatılacaktır.

### 5.4 C kodu

Akış diyagramı çizildikten sonra kod yazmak dilin sözdizimine (syntax), yani dil kurallarına bağlıdır. Önemli olan algoritmayı kurabilmektir.

C'de indisler sıfırdan başladığı için `pre = 0`, `last = n-1` olur. Derste yazılan kodun okuma kısmı birinci soruyla aynıdır; değişen kısım şöyledir (ekrandan, 01:50:00, kodun tamamı karede görünmüyor):

```c
    pre = 0;
    last = n-1;
    while(pre < last){
        temp = A[pre];
        A[pre] = A[last];
        A[last] = temp;
        pre++;
        last--;
    }
```

`pre++` yerine `pre = pre + 1`, `last--` yerine `last = last - 1` da yazılabilir. Sonra "Sonuc" mesajıyla dizi bir döngüyle yazdırılır.

İlk çalıştırmada `temp` tanımlanmadığı için derleyici "undeclared" hatası verdi; `temp` tanımlanınca kod çalıştı. 5 eleman için `1 2 3 4 5` girildi ve `5 4 3 2 1` sonucu alındı (ekrandan, 01:50:00). Okuma kısmı birinci sorudaki gibi tamamlanan kod `gcc -Wall` ile derlendi; `1 2 3 4 5` için `5 4 3 2 1`, `2 3 4 5` için `5 4 3 2` sonucunu verdi (ajan tarafından test edildi).

> **Hocanın vurgusu:** "Ekstra dizi kullanmadan" denen sorularda dizinin içeriği gerçekten değiştirilmelidir. Diziyi olduğu gibi bırakıp yalnız tersten yazdırmak istenen çözüm değildir ve kabul edilmez.

**Soru:** İki dizi doğrudan eşitlenebilir mi? **Cevap:** Hayır. `A[n]` bütün diziyi değil, tek bir elemanı temsil eder; C'de sıfırdan başlandığı için n. indisli bir eleman da yoktur, son eleman `A[n-1]`'dir. Atama, ilk elemandan son elemana bir for döngüsüyle eleman eleman yapılmalıdır.

C, hazır fonksiyonu çok az olan temel bir dildir. Derste hazır fonksiyon kullanılması istenmez; amaç akış diyagramındaki bütün işlemleri kendi başına kodlamayı öğrenmek ve ileride kullanılacak hazır fonksiyonların arka planda ne yaptığını bilmektir.

## 6. Soru 4: Negatif ve pozitif elemanların ortalaması

### 6.1 Soru

Elemanları kullanıcı tarafından girilen bir dizideki negatif ve pozitif elemanların ortalamasını bulup yazdıran algoritmanın akış diyagramı çizilecektir (ekrandan, 02:05:00).

### 6.2 Akış diyagramı

Ortalama için dört bilgi gerekir: pozitif sayıların adedi ve toplamı, negatif sayıların adedi ve toplamı. Bu yüzden dört değişken sıfırla başlatılır (ekrandan, 02:00:00):

```text
n_counter = 0
p_counter = 0
n_sum = 0
p_sum = 0
```

`i <- 1, N, 1` döngüsüyle bütün elemanlar gezilir. En basit kontrol `A[i] < 0` kararıdır: doğruysa eleman negatiftir, değilse pozitif kabul edilir.

```text
A[i] < 0 doğru:  n_counter = n_counter + 1
                 n_sum = n_sum + A[i]
A[i] < 0 yanlış: p_counter = p_counter + 1
                 p_sum = p_sum + A[i]
```

İki dal birleştikten sonra döngü devam eder. Döngüden çıkınca ortalamalar hesaplanır:

```text
n_avg = n_sum / n_counter
p_avg = p_sum / p_counter
```

Son olarak çıktı bloğunda tırnak içinde mesaj ve virgülle değişken adı yazılarak `"Negatif", n_avg, "Pozitif", p_avg` yazdırılır ve akış biter.

**Soru:** Eleman sıfırsa ne olur? **Cevap:** Bu çözümde sıfır pozitif tarafa düşer. Sıfır için ayrı bir `if` bloğu konabilir ya da koşullar "ve" ile birleştirilebilir. Zaman kısıtı nedeniyle derste dizinin pozitif ve negatif sayılardan oluştuğu varsayıldı.

**Soru:** Dizide hiç negatif ya da hiç pozitif sayı yoksa ne olur? **Cevap:** İlgili sayaç sıfırda kalır ve ortalama hesabında sıfıra bölme hatası olur. Bu kontrol de bir `if` ile eklenebilir.

> **Ek bilgi (derste anlatılmadı):** C'de iki tamsayı bölündüğünde sonuç tamsayıya kesilir. Bu soru C'ye geçirilirken ortalamanın kesirli çıkması için toplamlardan biri `float` tipine dönüştürülmelidir, örneğin `n_avg = (float)n_sum / n_counter;`.

## Örnek Sorular

### Soru 1

(ekrandan, 00:35:00) Elemanları kullanıcı tarafından girilen bir dizideki elemanların değerlerini önceki ve sonraki elemanın çarpımı ile değiştiriniz. Örnek: Dizi = {2, 3, 4, 5, 6}, son hali = {6, 8, 15, 24, 30}.

> **Çözüm (derste verildi):** İlk eleman döngüden önce `prev = A[1]`, `A[1] = A[1] * A[2]` ile; ortadaki elemanlar `i = 2 .. N-1` döngüsünde `curr = A[i]`, `A[i] = prev * A[i+1]`, `prev = curr` ile; son eleman `A[N] = A[N] * prev` ile işlenir. Hepsi `N > 1` koşuluna bağlanır. C kodu 3.7'dedir.

### Soru 2

(ekrandan, 01:20:00) Mükemmel sayılar kendisi hariç pozitif tam bölenlerinin toplamına eşit olan sayılardır ($6 = 1+2+3$, $28 = 1+2+4+7+14$). Elemanları kullanıcı tarafından girilen bir dizide kaç adet mükemmel sayı olduğunu bulan algoritmanın akış diyagramını çiziniz.

> **Çözüm:** Akış diyagramı derste verildi (bölüm 4.2). Aşağıdaki C kodu derste yazılmadı; akış diyagramından ajan tarafından yazıldı, `gcc -Wall` ile derlendi ve `6 28 12 496 1 7` girdisi için 3 sonucu verdi.

```c
#include<stdio.h>

int main(){
    int n, A[50];
    int i, j;
    int toplam, n_count;

    printf("Lutfen dizi boyutunu giriniz:");
    scanf("%d", &n);
    for(i=0;i<n;i++){
        printf("%d. elemani giriniz:", i+1);
        scanf("%d",&A[i]);
    }

    n_count = 0;
    for(i=0;i<n;i++){
        toplam = 0;
        for(j=1;j<=A[i]/2;j++){
            if(A[i] % j == 0){
                toplam = toplam + j;
            }
        }
        if(toplam == A[i]){
            n_count = n_count + 1;
        }
    }

    printf("Mukemmel sayi adedi: %d\n", n_count);
    return 0;
}
```

### Soru 3

(derste sözlü, 01:34:05) Elemanları kullanıcı tarafından girilen bir diziyi ekstra dizi kullanmadan ters çeviriniz. Örnek: 1-2-3-4 → 4-3-2-1.

> **Çözüm (derste verildi):** `pre` baştan, `last` sondan başlatılır; `pre < last` olduğu sürece `A[pre]` ile `A[last]` bir `temp` değişkeniyle yer değiştirilir, `pre` artırılır, `last` azaltılır. C kodu 5.4'tedir.

### Soru 4

(ekrandan, 02:05:00) Elemanları kullanıcı tarafından girilen bir dizideki negatif ve pozitif elemanların ortalamasını bulup yazdıran algoritmanın akış diyagramını çiziniz.

> **Çözüm:** Akış diyagramı derste verildi (bölüm 6.2). Aşağıdaki C kodu derste yazılmadı; ajan tarafından yazıldı, derste sözü edilen sıfıra bölme kontrolü eklendi, `gcc -Wall` ile derlendi ve `-2 -4 3 5 10` girdisi için negatif ortalama $-3.00$, pozitif ortalama $6.00$ verdi.

```c
#include<stdio.h>

int main(){
    int n, A[50];
    int i;
    int n_counter, p_counter, n_sum, p_sum;
    float n_avg, p_avg;

    printf("Lutfen dizi boyutunu giriniz:");
    scanf("%d", &n);
    for(i=0;i<n;i++){
        printf("%d. elemani giriniz:", i+1);
        scanf("%d",&A[i]);
    }

    n_counter = 0; p_counter = 0; n_sum = 0; p_sum = 0;
    for(i=0;i<n;i++){
        if(A[i] < 0){
            n_counter = n_counter + 1;
            n_sum = n_sum + A[i];
        }
        else{
            p_counter = p_counter + 1;
            p_sum = p_sum + A[i];
        }
    }

    if(n_counter > 0){
        n_avg = (float)n_sum / n_counter;
        printf("Negatif ortalama: %.2f\n", n_avg);
    }
    if(p_counter > 0){
        p_avg = (float)p_sum / p_counter;
        printf("Pozitif ortalama: %.2f\n", p_avg);
    }
    return 0;
}
```

## Dersin Toparlaması

Bu uygulamada diziler üzerinde dört tipik problem çözüldü: elemanları komşularına göre yerinde güncelleme, iç içe döngüyle bölen toplama ve sayma, iki indisle yerinde ters çevirme, koşula göre ayrı sayaç ve toplam tutarak ortalama bulma. Ortak noktalar şunlardır: yerinde değiştirmede eski değeri yardımcı değişkende saklamak, kenar durumları (ilk ve son eleman, boyut 1, sıfıra bölme) ayrıca düşünmek, sayaç ve toplamları doğru yerde sıfırlamak ve iç içe döngülerde farklı indis adları kullanmak.

Akış diyagramından C'ye geçerken en önemli farklar indislerin 0'dan n-1'e gitmesi, değişkenlerin önceden tanımlanması, dizi boyutunun derleme zamanında sabit verilmesi ve `scanf`'te adres operatörünün kullanılmasıdır. Algoritma kurulduktan sonra kod yazmak dilin sözdizimini uygulamaktan ibarettir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
