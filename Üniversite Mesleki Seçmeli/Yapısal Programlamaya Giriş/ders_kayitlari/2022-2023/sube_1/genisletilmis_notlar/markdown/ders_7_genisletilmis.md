# Ders 7 Genişletilmiş Notu: Uygulama: Sayı Ters Çevirme, Polinom Değeri ve Diziyi X'e Göre Ayırma

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun yapısı ve çalışma ortamı
- 2. Soru 1: Bir sayıyı tersine çevirmek
- 3. Soru 2: Derecesi kullanıcıdan alınan polinomun değeri
- 4. Soru 3: Diziyi X değerine göre ikiye ayırmak
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun yapısı ve çalışma ortamı

Bu kayıt bir uygulama oturumudur: teori anlatılmaz, üç problem C dilinde baştan sona yazılır. Sorular bir PowerPoint dosyasındaki slaytlardan okunur (Soru 1, Soru 2, Soru 3), kod Dev-C++ 5.9.1 (TDM-GCC derleyicisi) üzerinde yazılıp çalıştırılır (ekrandan, 00:20:00 ve 00:40:00). Bazı sorular birden fazla yolla çözülür ve hangisinin daha iyi olduğuna bakılır.

Oturumun başında iki teknik uyarı yapıldı. Birincisi, Dev-C++'ta yeni dosya açarken uzantının `.c` olması gerekir; `.cpp` uzantılı dosyalar C++ derleyicisiyle derlenir ve bu derste kullanılmaz. İkincisi, değişken adlarında ve metinlerde Türkçe karakter kullanılmamalıdır (ekrandaki kodlarda da "sayi", "Lutfen" gibi yazımlar kullanıldı).

> **Hocanın vurgusu:** Bu derste ve genel olarak C kullanılan derslerde `goto` ve `continue` kullanılmaması isteniyor. `break` yalnızca `switch-case` yapısı içinde kullanılabilir; döngüden kaçmak için kullanılması iyi bir çözüm sayılmaz.

Öğrencilere, en basit kodları bile kendi ellerinde sıfırdan yazmaları önerildi; amaç el alışkanlığı kazanmaktır.

## 2. Soru 1: Bir sayıyı tersine çevirmek

### 2.1 Problem

Slayttaki soru: "Kullanıcıdan alınan bir sayıyı tersine çeviren C kodunu yazınız." Kodun başına örnek olarak `//sayi:123  tersi:321` yorumu yazıldı (ekrandan, 00:20:00). Sayının kaç basamaklı olduğu önceden bilinmez; 3 basamaklı da olabilir 4 basamaklı da. Bu yüzden basamakları tek tek, bir döngüyle ayırmak gerekir.

### 2.2 Matematiksel çözüm

İki değişken tanımlanır: kullanıcıdan alınan `sayi` ve sonucu tutacak `ters_sayi`. `ters_sayi` başlangıçta 0 yapılır, çünkü ilk adımda ona hiçbir şey eklenmemiş olmalıdır. Döngü gövdesi iki satırdır (ekrandan, 00:25:00):

```c
ters_sayi=ters_sayi*10+sayi%10;
sayi/=10;
```

Birinci satır sayının son basamağını (`sayi % 10`) alır ve ters sayının sağına ekler: ters sayıyı 10 ile çarpmak onu bir basamak sola kaydırır, kalan rakam da birler basamağına eklenir. İkinci satır sayının son basamağını atar.

123 için adım adım izleme (derste anlatıldığı gibi):

| Adım | `sayi` (başta) | `sayi % 10` | `ters_sayi` | `sayi / 10` |
|---|---|---|---|---|
| 1 | 123 | 3 | 0 · 10 + 3 = 3 | 12 |
| 2 | 12 | 2 | 3 · 10 + 2 = 32 | 1 |
| 3 | 1 | 1 | 32 · 10 + 1 = 321 | 0 |

Üçüncü adımdan sonra `sayi` 0 olur ve döngü biter. Döngüden çıkınca sonuç yazdırılır; çalıştırıldığında 123 için 321 çıktı.

Burada yapılan tabloya derste **analiz tablosu** dendi: her adımda değişkenlerin aldığı değerler yazılır. Bu, kodu doğrulayarak ilerlemeyi kolaylaştırır. Aynı amaçla döngünün içine geçici bir `printf` koyup her adımda `sayi` ve `ters_sayi` değerlerini yazdırmak da mümkündür; böylece kodun nereye kadar doğru çalıştığı görülür.

**Soru:** Döngünün içinde 1'i 10'a bölünce neden 0 oluyor? **Cevap:** Tam sayı bölmesinde sonucun yalnız tam kısmı alınır, virgülden sonrası atılır. 1 / 10 = 0,1'in tam kısmı 0'dır; sayı 0 olunca döngü koşulu sağlanmaz ve döngüden çıkılır.

### 2.3 Negatif sayılar

İlk sürümde döngü koşulu `while(sayi>0)` idi. Negatif bir sayı girildiğinde döngüye hiç girilmedi ve sonuç 0 çıktı. Bir öğrenci, sayı negatifse önce -1 ile çarpıp pozitife çevirmeyi, işlemden sonra tekrar negatife çevirmeyi önerdi; bu da çalışır, ama daha kısa bir yol var. Sohbetten gelen öneriyle koşul `while(sayi!=0)` yapıldı: döngü sıfır dışındaki her değer için, pozitif ya da negatif, çalışır. Bu değişiklikle -123 girildiğinde doğrudan -321 elde edildi (ekrandan, 00:30:00).

Son hâl (ekrandan, 00:30:00; `gcc -Wall` ile derlendi, 123 için 321 ve -123 için -321 verdi):

```c
#include<stdio.h>
//sayi:123  tersi:321
int main(){
    int sayi, ters_sayi=0;
    printf("Lutfen tersini elde etmek istediginiz sayiyi giriniz\n");
    scanf("%d",&sayi);
    while(sayi!=0)
    {
        ters_sayi=ters_sayi*10+sayi%10;
        sayi/=10;
    }
    printf("Tersi->%d\n",ters_sayi);
    return 0;
}
```

> **Ek bilgi (derste anlatılmadı):** C99 ve sonrasında tam sayı bölmesi sıfıra doğru yuvarlanır, kalan da bölünenin işaretini alır: `-123 / 10 = -12`, `-123 % 10 = -3`. Bu yüzden negatif sayıda her adımda negatif bir rakam eklenir ve sonuç kendiliğinden negatif çıkar.

> **Hocanın vurgusu:** Kod yalnız tek bir girdiyle denenmemeli. Burada da 123 çalıştı ama negatif sayıda çalışmadı. Kodun istenen her koşulda çalışıp çalışmadığı farklı girdilerle sınanmalıdır.

### 2.4 Dizili çözüm

Aynı problem bir dizi kullanılarak tekrar çözüldü. Önce `rakamlar` adında bir dizi tanımlandı; boyutu `#define MAX 50` ile makro olarak verildi. Makro kullanmanın nedeni şudur: boyut değiştirilmek istenirse kodun içinde her yeri tek tek değiştirmek yerine yalnız en üstteki satır değiştirilir.

Bu sürümde birinci döngü yalnız rakamları ayırır ve diziye yazar; çarpma yapmaz. Ekrandaki kod (ekrandan, 00:35:00):

```c
#include<stdio.h>
#define MAX 50
//sayi:123  tersi:321
int main(){
    int sayi, ters_sayi=0, rakamlar[MAX],i=0,j,kalan;
    printf("Lutfen tersini elde etmek istediginiz sayiyi giriniz\n");
    scanf("%d",&sayi);
    while(sayi!=0)
    {
        kalan=sayi%10;
        rakamlar[i]=kalan;
        i++;
        sayi/=10;
    }
    for(j=0;j<i;j++){
        ters_sayi=ters_sayi*10+rakamlar[j];
    }
    printf("Tersi->%d\n",ters_sayi);
    return 0;
}
```

Yazarken `i`'nin 0'dan başlatılması unutulmuştu; izleme sırasında fark edilip `i=0` eklendi. Kullanılan her değişkenin yukarıda tanımlanıp tanımlanmadığını ara ara kontrol etmek gerekir.

123 için birinci döngü: `kalan = 3`, `rakamlar[0] = 3`, `i = 1`, sayı 12; `kalan = 2`, `rakamlar[1] = 2`, `i = 2`, sayı 1; `kalan = 1`, `rakamlar[2] = 1`, `i = 3`, sayı 0. Dizi 3, 2, 1 olur ve `i` dizideki rakam sayısını (3) tutar.

İkinci döngü dizinin eleman sayısı kadar döner ve basamak değerleriyle çarpma işini yapar: `j = 0` için ters sayı 0 · 10 + 3 = 3; `j = 1` için 3 · 10 + 2 = 32; `j = 2` için 32 · 10 + 1 = 321. Bu satır, ilk çözümdeki formülle aynıdır; tek fark rakamın diziden okunmasıdır. Kod derlendi ve 123 için 321 verdi.

Bir öğrenci sohbetten, ters sayıyı hesaplamak yerine dizinin elemanlarını sırayla yazdırmayı önerdi. Hesaplama satırı silinip döngüde dizi elemanları yazdırılınca 123 için ekranda yine 321 görüldü. <!-- BELİRSİZ: bu yazdırma sürümünün tam kodu karelerde görünmüyor; negatif sayıdaki davranışı altyazıdan net anlaşılmıyor. -->

> **Ek bilgi (derste anlatılmadı):** Yazdırma sürümü bir tam sayı üretmez, yalnız rakamları yan yana basar. Örneğin 120 girilirse hesaplayan sürüm 21 verir, yazdıran sürüm ise "021" basar. Ters sayının kendisi başka bir işlemde kullanılacaksa hesaplayan sürüm gerekir.

## 3. Soru 2: Derecesi kullanıcıdan alınan polinomun değeri

### 3.1 Problem

Slayttaki soru: "Kullanıcıdan tek değişkenli bir denklemin derece sayısını, her bir terimin katsayısını, x değişken değerini alan ve sonucu hesaplayıp yazan c kodunu yazınız." Slayttaki örnek: $3x^2 + 2x + 4$, $x = 4$ için sonuç 60 (ekrandan, 00:40:00). Kontrol: $3 \cdot 16 + 2 \cdot 4 + 4 = 48 + 8 + 4 = 60$.

Denklem yalnız x'e bağlıdır. Önce derece alınır; bu dereceye göre o kadar sayıda katsayı istenir; sonra x alınır ve sonuç hesaplanıp yazdırılır.

### 3.2 Terim sayısı

$3x^2 + 2x + 1$ gibi ikinci dereceden bir polinomun üç terimi vardır: $3x^2$, $2x$ ve $1$. Genel olarak N. dereceden bir polinomun N + 1 terimi, dolayısıyla N + 1 katsayısı vardır. Adım sayısı bilindiği için katsayılar `for` döngüsüyle alınır: `for(i=0;i<=N;i++)`. `i` 0'dan başladığı için koşul `i <= N`'dir; `i` 1'den başlasaydı koşul `i <= N + 1` yazılırdı. Döngüde ilk yazımda `i` yerine büyük `I` yazılmıştı, bir öğrencinin uyarısıyla düzeltildi.

### 3.3 Hesaplama

Değişkenler: derece `N`, değişken değeri `x`, okunan katsayı `katsayi`, sonuç `toplam` (başta 0) ve x'in o anki kuvvetini tutan geçici değişken `tmp`. Her turda okunan katsayı `tmp` ile çarpılıp toplama eklenir, sonra `tmp` x ile çarpılarak bir sonraki kuvvete geçilir. Böylece katsayılar küçük dereceden başlayarak girilir: önce sabit terim ($x^0$), sonra x'in, sonra $x^2$'nin katsayısı.

İlk çalıştırmada sonuç yanlış çıktı, çünkü `tmp`'ye başlangıç değeri verilmemişti. `tmp=1` eklenince doğru çalıştı.

> **Hocanın vurgusu:** Başlangıç değerlerini atamayı unutmayın. `toplam` 0'dan, `tmp` 1'den başlamalıdır; aksi hâlde değişken bellekte rastgele bir değerle başlar ve sonuç yanlış çıkar.

Ekrandaki kod (ekrandan, 00:50:00; `tmp=1` satırı 00:55:00 karesinden):

```c
#include<stdio.h>
//3x^2+2x+1 x=3 ise sonuc=34  N DENKLEMIN DERECESI
int main(){
int N,x,katsayi,toplam=0,i,tmp;
printf("N degeri ?");
scanf("%d",&N);
printf("X degeri ?");
scanf("%d",&x);
tmp=1;
for(i=0;i<=N;i++)
{
printf("%d dereceli terimin katsayisi ?",i);
scanf("%d",&katsayi);
toplam+=katsayi*tmp;
tmp *=x;
}
printf("Sonuc=%d",toplam);
return 0;
}
```

Derste denenen girdi: N = 2, x = 3, katsayılar sırayla 1, 2, 3 (yani $3x^2 + 2x + 1$). Adım adım (ara adım eklendi):

| `i` | katsayı | `tmp` (çarpmadan önce) | `toplam` | `tmp` (sonra) |
|---|---|---|---|---|
| 0 | 1 | 1 | 0 + 1 · 1 = 1 | 3 |
| 1 | 2 | 3 | 1 + 2 · 3 = 7 | 9 |
| 2 | 3 | 9 | 7 + 3 · 9 = 34 | 27 |

Sonuç 34'tür; kodun başındaki yorumda da aynı değer yazıyordu. Kod `gcc -Wall` ile derlendi; bu girdiyle 34, slayttaki örnekle (N = 2, x = 4, katsayılar 4, 2, 3) 60 verdi.

### 3.4 Katsayıları diziye almak

Aynı soru katsayılar bir diziye alınarak tekrar yazıldı: `katsayi` yerine `katsayilar[MAX]` dizisi tanımlandı, boyut yine `#define MAX 50` makrosuyla verildi (ekrandan, 00:55:00). Aynı girdiyle yine 34 sonucu alındı.

> **Ders sonrası not:** Ekrandaki dizili sürümde `scanf("%d",&katsayilar[MAX]);` ve `toplam+=katsayilar[MAX]*tmp;` yazılıydı (ekrandan, 00:55:00). 50 elemanlı bir dizinin geçerli indeksleri 0 ile 49 arasıdır; `katsayilar[MAX]`, yani `katsayilar[50]`, dizinin dışına yazar. Bu tanımsız davranıştır; derste program doğru sonuç verse de buna güvenilemez. Doğrusu her terimin katsayısını kendi gözüne yazmak için `katsayilar[i]` kullanmaktır.

### 3.5 Programı do-while ile tekrarlamak

Sonra şu soruldu: program bir hesap makinesi gibi sürekli çalışsın, kullanıcı isteyene kadar yeni bir polinom alıp sonucunu hesaplasın. Bunu nasıl yaparız?

Bir öğrenci, kodu sonsuz bir `while` döngüsüne koyup döngüyü bitirmek için kullanıcıdan bir girdi istemeyi önerdi. Bu olabilir, ama program en az bir kez çalışmalı; yani en az bir polinom hesaplanmalı. Bu durumda uygun yapı `do-while`'dır. Bütün hesap `do { ... }` bloğunun içine alındı, `char` türünde `devam` adlı bir değişken tanımlandı, döngünün sonunda kullanıcıya tekrar denemek için E ya da e'ye basması söylendi ve `while` koşulunda büyük E ile küçük E kontrol edildi. Çalıştırıldığında sonuç yazıldıktan sonra soru soruldu; E girilince program yeni bir polinom istedi.

<!-- BELİRSİZ: do-while sürümünün tam kodu karelerde görünmüyor. Aşağıdaki kod anlatıma göre ajan tarafından kuruldu, katsayilar[i] düzeltmesi ve her turda toplam=0 eklenerek derlendi ve denendi. -->

```c
#include<stdio.h>
#define MAX 50
int main(){
    int N,x,katsayilar[MAX],toplam,i,tmp;
    char devam;
    do{
        toplam=0;
        printf("N degeri ?");
        scanf("%d",&N);
        printf("X degeri ?");
        scanf("%d",&x);
        tmp=1;
        for(i=0;i<=N;i++){
            printf("%d dereceli terimin katsayisi ?",i);
            scanf("%d",&katsayilar[i]);
            toplam+=katsayilar[i]*tmp;
            tmp*=x;
        }
        printf("Sonuc=%d\n",toplam);
        printf("Tekrar denemek icin E ya da e basin\n");
        scanf(" %c",&devam);
    }while(devam=='E' || devam=='e');
    return 0;
}
```

Bu kod derlendi; iki tur arka arkaya denendiğinde 34 ve 60 sonuçlarını verdi.

> **Ek bilgi (derste anlatılmadı):** `scanf(" %c", ...)` içindeki baştaki boşluk, önceki girişten kalan satır sonu karakterini atlar. Boşluk konmazsa `%c` bu `\n` karakterini okur ve döngü beklenmedik biçimde biter. Ayrıca `toplam` döngünün içinde sıfırlanmazsa ikinci turdaki sonuç birinci turunkine eklenir.

**Soru:** `do` yazdık; bunun normal `while`'dan farkı ne? **Cevap:** `do-while`'da önce `do` bloğu koşula bakılmadan çalıştırılır, sonraki turlar `while`'daki koşula göre yapılır; yani gövde en az bir kez çalışır. Normal `while`'da koşul baştan kontrol edilir; koşul yanlışsa gövdeye hiç girilmeyebilir. Burada `do-while` seçilmesinin nedeni, kullanıcıya soru sormadan önce en az bir hesabın yapılmasıdır.

## 4. Soru 3: Diziyi X değerine göre ikiye ayırmak

### 4.1 Problem

Slayttaki soru: "Bir dizinin elemanlarını dışarıdan girilen bir X sayısına göre küçükleri dizinin baş tarafına, büyükleri ise son tarafına yerleştiren programı yazınız." (ekrandan, 01:00:00).

Dizinin eleman sayısı ve elemanları kullanıcıdan alınır; 5 elemanlı da olabilir 6 elemanlı da. Sonra X alınır ve her eleman X ile karşılaştırılır: X'ten büyükler sağa (sona), küçükler sola (başa) gider. Bu tam bir sıralama değildir: iki grubun kendi içinde küçükten büyüğe dizilmesi gerekmez, yalnız X'e göre doğru tarafta olmaları yeterlidir. Derste kullanılan örnek: 8 3 4 9 7 dizisi ve X = 5 (ekrandan, 01:05:00).

### 4.2 Algoritma

İki indeks kullanılır: `bas` dizinin başını (0), `son` dizinin sonunu (n - 1) gösterir. `bas < son` olduğu sürece:

- `dizi[bas]` X'ten büyükse bu eleman sona gönderilir: `dizi[bas]` ile `dizi[son]` yer değiştirir ve `son` bir azaltılır. Sondan gelen eleman artık baştadır ve bir sonraki turda o da X ile karşılaştırılır.
- Değilse eleman zaten doğru taraftadır ve `bas` bir artırılır.

Yer değiştirmede baştaki eleman kaybolmasın diye önce `yedek` adlı geçici değişkene kopyalanır. Geçici değişkenler tam da bu amaçla kullanılır.

Ekrandaki kod (ekrandan, 01:05:00, 01:10:00 ve 01:15:00). Son yazdırma döngüsü karelerde tam görünmüyor; aşağıdaki hâli ajan tarafından eklendi:

```c
#include<stdio.h>
#define MAX 50
// 8 3 4 9 7   x=5
int main(){
int dizi[MAX];
int bas,son;
int x,n,i,yedek;
printf("Dizinin Eleman Sayisi :");
scanf("%d",&n);
for(i=0;i<n;i++){
printf("Dizinin %d Elemani :",i);
scanf("%d",&dizi[i]);
}
printf("X:");
scanf("%d",&x);
bas=0,son=n-1;
while(bas<son){
    if(dizi[bas]>x)
    {
        yedek=dizi[bas];
        dizi[bas]=dizi[son];
        dizi[son]=yedek;
        son--;
    }else{
        bas++;
    }
}
for(i=0;i<n;i++){
printf("%d ",dizi[i]);
}
return 0;
}
```

Yazım sırasında önce `bas` ve `son` için başlangıç değeri, sonra `yedek` değişkeninin tanımı unutulmuştu; ikisi de eklendi. İlk çalıştırmada bir süslü parantez yanlış yerde olduğu için çıktı tekrar tekrar yazıldı; parantez yerine taşınınca program doğru çalıştı.

### 4.3 Örnek üzerinde izleme

Dizi 8 3 4 9 7, n = 5, X = 5; başta `bas = 0`, `son = 4`.

| Tur | `bas`, `son` | `dizi[bas]` | İşlem | Dizi (sonra) |
|---|---|---|---|---|
| 1 | 0, 4 | 8 > 5 | 8 ile 7 değişir, `son` = 3 | 7 3 4 9 8 |
| 2 | 0, 3 | 7 > 5 | 7 ile 9 değişir, `son` = 2 | 9 3 4 7 8 |
| 3 | 0, 2 | 9 > 5 | 9 ile 4 değişir, `son` = 1 | 4 3 9 7 8 |
| 4 | 0, 1 | 4 > 5 değil | `bas` = 1 | 4 3 9 7 8 |

`bas` ile `son` eşitlenince döngü biter. Derste ekranda görülen çıktı 4 3 9 7 8 idi: 5'ten küçük olan 4 ve 3 solda, büyük olan 9, 7 ve 8 sağdadır. İlk turda 7 ile 8'in ikisi de 5'ten büyük olduğu hâlde yer değiştirdiğine dikkat edin: algoritma her zaman baştaki elemanı X ile karşılaştırır, sondan gelen elemanı da sonraki turda kontrol eder. Kod derlendi ve aynı girdiyle 4 3 9 7 8 verdi.

> **Ders sonrası not:** Derste bu kod için "burada bubble sort yapılıyor" denildi. Kabarcık sıralaması komşu elemanları karşılaştırıp diziyi tamamen sıralar. Buradaki işlem ise diziyi bir eşik değerine göre iki uçtan ikiye ayıran bir bölümlemedir (partition); sonuç sıralı değildir, örnekte de 9 7 8 kendi içinde sırasızdır.

> **Ek bilgi (derste anlatılmadı):** Bu tür iki uçlu bölümleme, hızlı sıralama (quicksort) algoritmasının temel adımıdır. Her turda ya `bas` artar ya `son` azalır; bu yüzden döngü en fazla n - 1 tur döner.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): Kullanıcıdan alınan bir sayıyı tersine çeviren C kodunu yazınız. (Örnek: sayı 123, tersi 321.)

> **Çözüm:** Döngüde `ters_sayi = ters_sayi * 10 + sayi % 10; sayi /= 10;` işlemleri `sayi != 0` olduğu sürece tekrarlanır; `ters_sayi` 0'dan başlar. Tam kod Bölüm 2.3'te. 123 → 321, -123 → -321.

**Soru 2** (derste sözlü, 00:25:34): Bu kod negatif sayılar için de çalışsın diye ne değiştirilebilir?

> **Çözüm:** Döngü koşulu `sayi > 0` yerine `sayi != 0` yapılır. Bir diğer yol, negatif sayıyı -1 ile çarpıp işlemden sonra işareti geri vermektir.

**Soru 3** (ekrandan, 00:40:00): Kullanıcıdan tek değişkenli bir denklemin derece sayısını, her bir terimin katsayısını, x değişken değerini alan ve sonucu hesaplayıp yazan C kodunu yazınız. (Örnek: $3x^2 + 2x + 4$, $x = 4$ için sonuç 60.)

> **Çözüm:** `tmp = 1`, `toplam = 0` ile başlanır; `for(i=0;i<=N;i++)` döngüsünde katsayı okunur, `toplam += katsayi * tmp; tmp *= x;` yapılır. Tam kod Bölüm 3.3'te. Slayt örneği: $48 + 8 + 4 = 60$.

**Soru 4** (derste sözlü, 00:53:55): Bu program, kullanıcı isteyene kadar yeni bir denklem alıp çözmeye devam etsin, ama en az bir kez çalışsın. Nasıl yaparız?

> **Çözüm:** Hesap kodu bir `do-while` döngüsüne alınır, döngü sonunda kullanıcıdan bir karakter okunur ve `while(devam=='E' || devam=='e')` koşuluyla tekrar edilir. Örnek kod Bölüm 3.5'te.

**Soru 5** (ekrandan, 01:00:00): Bir dizinin elemanlarını dışarıdan girilen bir X sayısına göre küçükleri dizinin baş tarafına, büyükleri ise son tarafına yerleştiren programı yazınız. (Derste kullanılan örnek: 8 3 4 9 7, X = 5.)

> **Çözüm:** `bas = 0`, `son = n - 1`; `while(bas < son)` içinde `dizi[bas] > x` ise baş ile son yer değiştirir ve `son--`, değilse `bas++`. Tam kod Bölüm 4.2'de. Örneğin sonucu: 4 3 9 7 8.

## Dersin Toparlaması

Bu uygulama oturumunda döngü ve dizi bilgisi üç problem üzerinde pekiştirildi. Sayı ters çevirmede `%` ve `/` operatörleriyle basamak ayırma, tam sayı bölmesinin ondalık kısmı atması ve döngü koşulunun (`> 0` yerine `!= 0`) negatif sayıları da kapsayacak biçimde seçilmesi görüldü; aynı problem rakamları bir diziye alarak da çözüldü. Polinom değerinde x'in kuvvetlerini bir geçici değişkende biriktirme, N. dereceden polinomun N + 1 katsayısı olduğu ve döngü sınırının buna göre `i <= N` yazılması, programı `do-while` ile kullanıcı istedikçe tekrarlama işlendi. Son olarak bir dizi, iki uçtan ilerleyen indekslerle ve geçici değişkenle yer değiştirerek bir X değerine göre ikiye ayrıldı.

Oturum boyunca tekrarlanan alışkanlıklar şunlardır: değişkenlere başlangıç değeri vermek, kullanılan her değişkeni tanımlamak, ara değerleri analiz tablosu ya da `printf` ile izlemek ve kodu tek bir girdiyle değil farklı koşullarla denemek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
