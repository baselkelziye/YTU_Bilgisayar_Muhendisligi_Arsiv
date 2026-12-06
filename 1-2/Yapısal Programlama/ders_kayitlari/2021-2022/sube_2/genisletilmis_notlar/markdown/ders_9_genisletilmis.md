# Ders 9 Genişletilmiş Notu: Yapılar, typedef, Yapılarda İşaretçiler, const Parametreler ve Kendine Başvuran Yapılar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Yapılara Neden İhtiyaç Var: Soyutlama
- 2. Yapı Tanımlama ve Değişken Üretme
- 3. typedef ile Yapı Tanımlama
- 4. Polinom Örneği: Alanlara Erişim
- 5. Yapı İşaretçisi ve Ok Operatörü
- 6. Modeli Düzeltmek: Terim ve Polinom Yapıları
- 7. İç İçe Yapılar
- 8. Polinomu Okuma ve Yazdırma
- 9. Call by Reference ve const İşaretçiler
- 10. Yapıların Fonksiyonlara Geçirilmesi
- 11. Kendine Başvuran Yapılar ve Bağlı Listeye Giriş
- 12. Yapı İlklendirme ve Elle Kurulan Liste
- Örnek Sorular

## 1. Yapılara Neden İhtiyaç Var: Soyutlama

Ders, sınavdan önce başlanan yapılar (structure) konusuyla ve yapılardan türeyen birlikler (union) başlığıyla açıldı (ekrandan, 00:10:00). Hoca konuya bir veri tabanı örneğiyle girdi: öğrencilerin bilgilerini tutan bir program yazılacak olsun. Bir öğrencinin adı, soyadı, numarası, sınav notları, aldığı ders kodları gibi nitelikleri vardır. Şimdiye kadar öğrenilen araçlarla (sıralı, şartlı ve tekrarlı yapılar, diziler, matrisler) bunun için her nitelik ayrı bir değişken olur: adlar için bir karakter matrisi, soyadlar için bir tane daha, numaralar için bir tane daha, notlar için `double` diziler.

Slayttaki örnek aynı sorunu 1000 çalışan için gösterir. Ad ve soyad metin, numara tamsayı, maaş ondalıklı sayıdır; diziler kullanılırsa birden çok tek boyutlu dizi gerekir (ekrandan, 00:15:00):

```c
char names[1000][20], surnames[1000][20];
int IDs[1000]; float salaries[1000];
```

Hoca bunun yazılım mühendisliği açısından programı zorlaştırdığını söyledi. Gerçek dünyada "öğrenci" ya da "çalışan" diye tek bir varlık vardır; bu varlığın bilgisayarda birbirinden kopuk değişkenlerle modellenmemesi gerekir. Bu yüzden programcı kendi değişken türünü tanımlar. Tür tanımlandıktan sonra o türden tek değişken, dizi, `malloc` ile dinamik dizi, matris ya da işaretçi üretilebilir.

Hoca yapıların bu dönemde öğrenilen dinamik bellek yönetimi (dynamic memory allocation), fonksiyonlar ve işaretçilerle birlikte kullanılacağını belirtti: yapı dizileri, yapıların fonksiyonlara parametre olarak gönderilmesi, fonksiyondan yapı döndürülmesi ve yapı ile işaretçinin birlikte kullanımı.

Yapı tanımlarken temel (primitive) veri türleri yine kullanılır; yapı bu türlerden kurulan birleşik (kompozit) bir türdür. Hoca bu işin bir soyutlama (abstraction) olduğunu söyledi ve öğrencilere soyutlamanın ne demek olduğunu sordu. Sezgi için iki günlük örnek verdi. Birincisi harflerdir: büyük ve küçük "e" harfi görünüşte farklıdır, ama ikisini görünce de aynı sesi çıkarırız. Gerçek dünyadaki bir ses bir sembolle temsil edilmiştir; başka bir sembol seçilseydi yine aynı sesi çıkarırdık. İkincisi "hafta sonu"dur: gerçekte günler bir şeye göre değişmez, hafta içi ve hafta sonu ayrımını işimizi kolaylaştırmak için biz yaparız. Programlamada da öğrenci sonunda bellekte 0 ve 1'lerle saklanacağı için bu dönüşümü kuran bir model gerekir.

## 2. Yapı Tanımlama ve Değişken Üretme

Yapı `struct` anahtar kelimesiyle tanımlanır. Ardından yapıya bir ad verilir, süslü parantez açılır ve noktalı virgüle kadar olan kısımda yapının üye değişkenleri (member variables) yazılır. Slayttaki çalışan yapısında dört alan vardır: ad, soyad, numara ve maaş. Bellekte bu yapı türünden bir değişken için yer ayrıldığında bu, tek bir değişkendir; ama içinde dört alan vardır ve alanlar yazıldıkları sırayla peş peşe yerleşir.

Hoca burada işaretçi aritmetiğinin kullanılamayacağını vurguladı: ad alanına bir sayı ekleyerek soyad alanına gidilemez, çünkü alanların boyutları farklıdır (karakter dizisi 20 bayt, tamsayı 4 bayt, başka bir alan 8 bayt olabilir). Alanlara adlarıyla erişilir.

Yapı genellikle `main`'den önce, bir fonksiyon prototipi gibi tanımlanır. Değişken üretirken `int a;` yazar gibi, başına `struct` ve yapının adı yazılır:

```c
struct employee e1;          /* tek değişken */
struct employee *ep;         /* işaretçi */
struct employee e[1000];     /* 1000 elemanlı dizi */
```

Dizi tanımı `int b[1000];` yazmaktan farksızdır. Çift işaretçi de tanımlanabilir.

Hoca ders boyunca slaytların dışında kendi örneğini kullanacağını, bu sene polinom üzerinden gideceğini söyledi. Öğrencilere bir polinomun modellenmesi için hangi özelliklere ihtiyaç olduğunu sordu; cevap katsayı ve derece oldu. Katsayı `float` ya da `double`, derece ise tamsayı olmalıdır. Yazılan sıra bellekteki yerleşimi belirler: önce katsayıya, sonra dereceye yer açılır. Sıra tersine de yazılabilir, sorun olmaz. Bu tanımdan `struct polinom p1;` biçiminde değişken üretilir.

## 3. typedef ile Yapı Tanımlama

Her seferinde `struct` yazmak yerine, `int` gibi tek kelimeyle tür yazmanın yolu `typedef`'tir. `typedef A B;` yazıldığında `A` yerine `B` kullanılabilir; örneğin `typedef int tamsayi;` sonrası `tamsayi` yazılan her yerde `int` anlaşılır.

> **Ders sonrası not:** Hoca `typedef`'i "yazılan adın yerine türün kopyalanması" gibi anlattı. Metin düzeyinde yerine koyma `#define` önişlemcisinin işidir; `typedef` ise derleyicinin tanıdığı bir tür takma adı (alias) üretir. Kullanım açısından sonuç benzerdir.

Yapı tanımının önüne `typedef` konursa, kapanan süslü parantezden sonra yazılan ad bütün yapı tanımını (struct kelimesi dahil) temsil eder. Slayttaki biçim şöyledir (ekrandan, 00:25:00):

```c
typedef struct {
    char name[20], surname [20];
    int  ID;
    float salary;
} EMPLOYEE ;
```

Bundan sonra `EMPLOYEE e1;` ya da `EMPLOYEE employees[1000];` yazılır. Büyük harf kullanımı bir gelenektir: bu adı gören, arkada bir yapı olduğunu anlar. Hoca dosya konusunda görülecek `FILE *fp;` tanımının da aynı mantıkta olduğunu, `FILE`'ın arkasında bir yapı bulunduğunu belirtti.

Hoca Dev-C++'ta üç yazımı karşılaştırdı:

- Yalnız `struct polinom { ... };`: değişken `struct polinom p1;` ile üretilir.
- `typedef struct polinom1 { ... } POLINOM;`: değişken hem `POLINOM p4;` hem `struct polinom1 p5;` ile üretilebilir. Aynı ad iki yerde kullanılamaz.
- `typedef struct { ... } POLINOM2;`: `struct` adının yeri boş olduğu için yalnız `POLINOM2 p6;` ile değişken üretilebilir.

Hoca ikinci ya da üçüncü yazımı önerdi; genelde `struct`'tan sonraki ad küçük harfle, `typedef` adı aynı adın büyük harfli haliyle yazılır.

> **Hocanın vurgusu:** Yapılar, dinamik bellek yönetimiyle birlikte bu dersin en önemli konularıdır. Dönem projesi de genellikle yapılar üzerine olur ve sonraki dönemdeki veri yapıları dersinde bu konu çok kullanılır.

## 4. Polinom Örneği: Alanlara Erişim

Yapı değişkeninin alanlarına iki yolla erişilir: işaretçisiz ve işaretçili. İşaretçisiz erişimde nokta operatörü kullanılır. Slayttaki örnekte `EMPLOYEE` türünden bir değişkenin `ID` alanına 1234 atanır (ekrandan, 00:35:00):

```c
EMPLOYEE e1;          /* slayttaki değişken adı genel bir adla değiştirildi */
e1.ID = 1234;
```

Hoca polinom kodunda önce ilk değerleri sıfırladı ve yazdırdı. Ekrandaki yapı ve `main`'in başı şöyledir (ekrandan, 00:45:00 ve 00:40:00):

```c
#include <stdio.h>
// a1 X ^ n + a2 X ^n-1 ...+ an X ^ 0
typedef struct polinom1{
    double katsayi;
    int derece;
}POLINOM;

int main(){
    POLINOM p1;
    POLINOM *p2;
    p1.derece=0;
    p1.katsayi=0;
    printf("%2.2lf X ^ %d\n",p1.katsayi,p1.derece);
    printf("Derece ve katsayi giriniz\n");
    scanf("%d",&p1.derece);
    scanf("%lf",&p1.katsayi);
    printf("%2.2lf X ^ %d\n",p1.katsayi,p1.derece);
```

Katsayı `double` olduğu için `printf`'te `%d` değil `%lf` kullanılmalıdır; `%d` ile yazdırınca anlamsız değerler görülür. İlk çalıştırmada çıktı `0.000000 X ^ 0` idi (ekrandan, 00:30:00).

Asıl önemli nokta `scanf`'tir. `scanf` adres ister. `&p1` yapının adresini verir, ama bize yapının değil, onun altındaki `derece` alanının adresi gerekir. Bu yüzden `&p1.derece` yazılır: `p1.derece` bir değer tutan bir yerdir, `&` onun adresini verir. Normal bir değişkenden farkı kalmaz. Derste girilen değerlerle `4 X ^ 5` gibi bir terim okundu. Katsayı `double` olduğu için `scanf`'te `%lf` (long float) kullanıldı.

## 5. Yapı İşaretçisi ve Ok Operatörü

Hoca bir de `POLINOM *p2;` tanımladı ve öğrencilere `p2`'nin bir yeri gösterip göstermediğini sordu. Göstermez; bu durumda `p2` üzerinden alana erişmeye çalışmak anlamsız değerler verir ya da derleyici izin vermez. Önce bir yeri göstermesi gerekir: `p2 = &p1;`.

İşaretçi üzerinden erişimde operatör önceliği önemlidir. Hoca paylaştığı operatör öncelik tablosunu açtı: yapı ve birlik üye erişim operatörleri (nokta ve ok) en yüksek önceliktedir, `*` (dereference) daha düşüktür. Bu yüzden parantezsiz `*e_ptr.ID` yazılırsa önce `e_ptr.ID` hesaplanmaya çalışılır ve sonuç bir adresmiş gibi o adresteki değer istenir; bu, izin olmayan bir yere erişmek demektir. Doğrusu `(*e_ptr).ID`'dir. Parantez, yıldız ve nokta birlikte göze hoş görünmediği için ok operatörü getirilmiştir (ekrandan, 00:35:00):

```c
EMPLOYEE *e_ptr;
e_ptr->ID = 1234;
/* aynı anlam: */
(*e_ptr).ID = 1234;
```

Hoca slayttaki bu iki satırın ayrı ayrı kod gibi düşünülürse çalışmayacağını, çünkü `e_ptr`'nin henüz bir yeri göstermediğini hatırlattı.

Kodda `p2=&p1;` sonrası `p2->katsayi` ve `p2->derece` yazdırıldı ve `p1` ile aynı değerler görüldü. Ardından adresler yazdırıldı (ekrandan, 00:40:00):

```c
printf("%p %p %p %p %p\n",&p1, p2, &p1.derece,&p2->katsayi,&p1.katsayi);
```

`p1.derece` değer verir; sayısal adres için başına `&` gelir. `p2->katsayi` de değer verir; adres için yine `&` gerekir. Çıktıda `&p1` ile `p2` aynıdır. Yapı için ayrılan bloğun başına ilk üye olan `katsayi` yerleştiği için `&p1.katsayi` ve `&p2->katsayi` de aynı adrestir; `derece` ise 8 bayt ileridedir (ekranda `...E0` ve `...E8` gibi).

İşaretçi ile `scanf` için de alanın adresi gerekir (ekrandan, 00:40:00):

```c
scanf("%d",&p2->derece);
```

Hoca akla gelebilecek bir itirazı kendisi dile getirdi: "Ama p2 zaten işaretçi değil mi?" Cevabı: `p2`'nin işaretçi olması önemli değildir; `p2->derece` bir değeri gösterir ve o değerin adresi gerekir. Aynı şey `&(*p2).derece` ile de yazılabilir.

Ekranda bir satırda `&p1->katsayi` yazılmıştı. Hoca derlemede bunun hata verdiğini ve `p1` normal bir değişken olduğu için ok operatörünün kullanılamayacağını, bunun `p2` olması gerektiğini söyledi.

> **Hocanın vurgusu:** Ok operatörü kesinlikle normal değişkenlerle kullanılamaz, işaretçi gerekir. Bu erişim varyasyonlarının hepsine hakim olmak gerekir; call by value ya da call by reference yapılacak yere göre biri ya da diğeri kullanılacaktır.

İşaretçiyle atama da yapıldı (ekrandan, 00:50:00):

```c
p2=&p1;
p2->derece=33;
(*p2).katsayi=7;
```

Bu kodun tamamı ajan tarafından gcc ile derlenip çalıştırıldı; `3 2.5` girişiyle `2.50 X ^ 3`, atamalardan sonra `7.00 X ^ 33` çıktı ve `&p1`, `p2`, `&p1.katsayi` aynı adresi verdi.

## 6. Modeli Düzeltmek: Terim ve Polinom Yapıları

Hoca bir polinomun genel yazılışını hatırlattı:

$$a_1x^n + a_2x^{n-1} + \dots + a_nx^0$$

Sonra öğrencilere sordu: bu polinom, tek katsayı ve tek dereceden oluşan `p1` değişkeniyle saklanabilir mi? Cevap hayırdır; yapı yalnız tek bir terimi temsil eder. Öğrencilerden gelen öneriler şunlardı: katsayıları bir dizide tutmak ya da polinom türünden bir dizi oluşturmak. Hoca katsayı dizisi ve derece dizisi tutmanın sağlıklı olmadığını, çünkü terim sayısının önceden bilinmediğini ve iki dizinin birbiriyle uyuşması gerektiğini söyledi (ekrandaki ara denemede `double katsayi[];` yazılmıştı, ekrandan, 00:45:00).

Önce mevcut yapıdan `malloc` ile n elemanlı bir dizi açıldı. `sizeof(POLINOM)` yapının boyutunu verir; hoca bunu `int` için 4 ve `double` için 8 bayttan toplam 12 bayt diye hesapladı ve `malloc`'un sonucunu `POLINOM*` türüne dönüştürdü. Sonra bir `for` döngüsünde `scanf("%d", &p2[i].derece)` gibi okuma yapılabileceğini gösterdi: `p2[i]` bir eleman verir, alanının adresi için yine `&` gerekir.

> **Ders sonrası not:** Hoca yapının boyutunu 12 bayt diye hesapladı. Derleyici alanları hizalamak için boşluk (padding) ekler; `double` ve `int` içeren bu yapı için `sizeof` 64 bit gcc'de 16 bayt çıktı (ajan tarafından denendi). Bu yüzden boyut elle hesaplanmaz, `sizeof` kullanılır.

Hoca bu modelin adlandırmayla uyuşmadığını vurguladı: n elemanlı bu dizinin her elemanına "polinom" demek yanlıştır, çünkü polinomdaki her toplanan bir terimdir ve her terimin bir derecesi ve bir katsayısı vardır. Bu yüzden yeni bir dosyada önce `TERIM` yapısı, sonra onu içeren `POLINOM` yapısı tanımlandı (ekrandan, 00:55:00):

```c
#include <stdio.h>

typedef struct{
    int derece;
    double katsayi;
}TERIM;

typedef struct{
    TERIM *terimler;
    int terimsayisi;
}POLINOM;

int main(){
    int N;
    POLINOM p1;
    p1.terimsayisi=N;
    p1.terimler = (TERIM*) malloc(p1.terimsayisi*sizeof(TERIM));
}
```

Tanım sırası önemlidir: `TERIM` önce tanımlanmalıdır. Terimler için sabit boyutlu bir dizi yerine işaretçi tutulur, böylece dinamik olarak `malloc` ile yer açılabilir. Terim sayısı ayrıca bir üye olarak tutulur; `malloc` ile yer açıldıktan sonra bu bilgi kaybolduğu için ileride gerekecekse yapının içinde saklanması kodu daha modüler yapar.

**Soru:** `malloc`'un başında neden `(TERIM*)` yazıldı? **Cevap:** Bir `int` dizisi için `int*` kullanıldığı gibi, bu da terimleri tutan bir dizidir ve başlangıç adresi `TERIM` türünde bir işaretçiyle tutulur.

## 7. İç İçe Yapılar

Aradan sonra hoca bir yapının içinde başka bir yapının bulunmasını (nested structure) slayttan anlattı. Örneğin kişilerin doğum tarihi ya da askere gittiği tarih gün, ay, yıl gibi alanlardan oluşur; tarih ayrı bir yapı olarak tanımlanıp kişi yapısının içine konur. Bir kişinin doğum tarihi tek olduğu için tek bir değişken yeterlidir, işaretçi gerekmez. Ama yurt dışına çıkış tarihleri gibi çok sayıda olabilecek bilgi için tarih türünden bir işaretçi tutulabilir.

Slayttaki örnekte çalışan yapısındaki `enlisted` alanı bir tarih yapısıdır (slayttaki değişken adı genel bir adla değiştirildi):

```c
e1.enlisted.year = 2008;      /* değişken üzerinden */
e->enlisted.year = 2009;      /* e, e1'in adresini gösteren işaretçi */
```

`e` işaretçi olduğu için ilk erişim okla, `enlisted` normal bir yapı alanı olduğu için ikinci erişim noktayla yapılır. `enlisted` de işaretçi olsaydı `e->enlisted->year` yazılırdı.

## 8. Polinomu Okuma ve Yazdırma

### 8.1 Rastgele değerler ve yazdırma

Hoca terim sayısını kullanıcıdan aldı ve terimlere rastgele değerler verdi. Derecelere döngü değişkeni, katsayılara `rand() % 5` atandı; başta `srand` ile tohum verildi (ekrandan, 01:50:00 ve 02:10:00):

```c
for(i=0;i<p1.terimsayisi;i++){
    p1.terimler[i].derece = i+1;
    p1.terimler[i].katsayi = rand() %5;
}
```

Yazdırırken polinom biçimi kullanıldı: önce katsayı, sonra `X ^`, sonra derece, sonra `+`. `p1.terimler` bir dizi olduğu için `p1.terimler[i].katsayi` ve `p1.terimler[i].derece` yazılır. Hoca ilk çalıştırmada `scanf`'in terim sayısı atamasından sonra kaldığını, bu yüzden `N`'nin çöp değeriyle çok sayıda terim yazıldığını gösterdi ve okumayı yukarı taşıdı. Ekrandaki çıktılardan biri şöyledir (ekrandan, 01:15:00):

```text
Terim sayisi giriniz5
3.0 X ^ 0 +1.0 X ^ 1 +0.0 X ^ 2 +4.0 X ^ 3 +0.0 X ^ 4 +
```

> **Ders sonrası not:** Ekrandaki derlemelerde `malloc` için "incompatible implicit declaration of built-in function 'malloc'" uyarısı vardı. `malloc` için `#include <stdlib.h>`, `srand(time(NULL))` için `#include <time.h>` eklenmelidir.

Hoca çıktının sonundaki fazladan `+` işaretinin nasıl kaldırılacağını sordu. En basit yol, döngüyü `terimsayisi-1`'e kadar çalıştırmak ve son terimi döngüden sonra `+` olmadan yazmaktır. Hoca bu yazdırma kodunun her yerde kopyala yapıştır yapılmaması için bir fonksiyona taşınması gerektiğini, bunun yapıların fonksiyonlara geçirilmesi konusunda yapılacağını söyledi.

Tersten yazdırmak için döngü tersten çalıştırılır. Dizi `terimsayisi` elemanlı olduğu için son indis `terimsayisi-1`'dir; `i>0` iken azalır, çıkışta `i` sıfır olduğu için sıfırıncı terim döngü dışında yazılır (ekrandan, 01:20:00):

```c
for(i=p1.terimsayisi-1;i>0;i--){
    printf("%2.1lf X ^ %d + ",p1.terimler[i].katsayi, p1.terimler[i].derece);
}
printf("%2.1lf X ^ %d\n",p1.terimler[i].katsayi, p1.terimler[i].derece);
```

### 8.2 Kullanıcıdan okuma

Sonra değerler `scanf` ile okundu. `p1` normal bir değişkendir, içinde `terimsayisi` ve `terimler` alanları vardır. `p1.terimler` bir adres verir, ama altındaki `derece` alanının adresi için yine `&` gerekir (ekrandan, 01:20:00):

```c
for(i=0;i<p1.terimsayisi;i++){
    printf("%d. terimin katsayisi ve derecesi",i);
    scanf("%lf",&p1.terimler[i].katsayi);
    scanf("%d",&p1.terimler[i].derece);
}
```

Derste üç terim için `1.2` ve `3`, `2` ve `8`, `5` ve `6` girildi; çıktı `1.2 X ^ 3 + 2.0 X ^ 8 + 5.0 X ^ 6` oldu.

### 8.3 İşaretçi üzerinden

`p2 = &p1;` sonrası aynı işlemler işaretçiyle yapıldı. `p2->terimsayisi` doğrudan bir değerdir. Terimlere `p2->terimler[i].katsayi` ya da `(*p2).terimler[i].derece` ile erişilir (ekrandan, 01:45:00):

```c
for(i=0;i<p2->terimsayisi-1;i++){
    printf("%2.1lf X ^ %d + ",p2->terimler[i].katsayi,(*p2).terimler[i].derece);
}
printf("%2.1lf X ^ %d\n",p2->terimler[i].katsayi,(*p2).terimler[i].derece);
```

`scanf` ile okurken `&p2->terimler[i].katsayi` yazılır. Hoca bir denemede `terimler[i]`'den sonra ok kullanınca "invalid argument" hatası aldı ve düzeltti: `terimler[i]` bir dizi elemanıdır, içinde işaretçi yoktur; alanına nokta ile erişilir. Ok yalnız `terimler[i]` bir işaretçi tutsaydı kullanılırdı.

> **Hocanın vurgusu:** Dinamik bellek yönetimi, işaretçiler ve yapılar artık birlikte kullanılıyor; bu kombinasyonlara alışmak gerekir.

## 9. Call by Reference ve const İşaretçiler

Hoca önceki derslerde eksik kalan bir noktayı toplu anlattı. Yeni bir dosyada `x=5`, `y=6` tanımlandı, `x` değerle, `y` adresle bir fonksiyona gönderildi (ekrandan, 01:25:00 ve 01:40:00):

```c
void f(int x, int *y){
    x=0;
    *y=0;
}
```

Fonksiyon çağrısından önce `5 6`, sonra `5 0` yazılır. `x` gönderildiğinde değeri kopyalanır, `y` gönderildiğinde yalnız adres kopyalanır ve fonksiyon çağıranın değişkenini değiştirebilir.

Yapılarda da aynı durum vardır. Yapı değerle gönderilirse birebir kopyalanır; bu hem bellekte fazladan yer tutar hem de kopyalamanın bir maliyeti vardır. Bu yüzden adresle geçiş tercih edilir. Ama adresle geçişin bir sakıncası vardır: örneğin yalnız yazdırma yapan bir fonksiyonun veriyi değiştirmesi istenmiyorsa buna bir engel konmalıdır. Bunun aracı `const`'tur. Derste üç biçim denendi (ekrandan, 01:30:00 ve 01:40:00):

```c
void f1(int x,const int *y){
    x=0;
    //*y=0; invalid
    y=&x; // valid
}
```

`const int *y`: işaretçinin gösterdiği tamsayı değeri değiştirilemez. `*y=0` yazılırsa derleyici "read-only bir yere atama yapılamaz" hatası verir. Ama işaretçinin kendisi değiştirilebilir: `y=&x` geçerlidir; artık `y` fonksiyonun yerel `x`'ini gösterir ve bundan sonraki hiçbir işlem çağırandaki değişkeni bozmaz.

`int *const y`: işaretçi sabittir. Gösterilen yer değiştirilemez (`y=&x` için derleyici "assignment of read-only parameter 'y'" hatası verir), ama oradaki değer değiştirilebilir (`*y=0` geçerlidir). `main`'de `x=y=7;` sonrası `f2(x,&y)` çağrıldı ve çıktı `7 7` sonra `7 0` oldu.

`const int *const y` (hoca bunu `f3` olarak yazdı): hem işaretçi hem gösterdiği değer sabittir; iki atama da geçersizdir (ekrandaki hata: "assignment of read-only location '*y'", ekrandan, 01:40:00).

Ajan, bu dört fonksiyonu gcc ile derleyip çalıştırdı: çıktı `5 6`, `5 0`, `7 7`, `7 0` oldu; geçersiz satırlar açıldığında derleyici aynı iki hata mesajını verdi.

> **Hocanın vurgusu:** Maliyet ve performans açısından call by value pek tercih edilmez; call by reference kullanılır. Fonksiyonun içinde değişiklik yapılması istenmiyorsa, özellikle C++ programcılarının yaptığı gibi, fonksiyon tanımında `const` yazılır. Hiçbir şeyin değişmemesi isteniyorsa en garantisi iki `const`'lu biçimdir.

Hoca bu konunun bağlı listelerde işe yarayacağını söyledi: bağlı listeye ekleme ya da silme yaparken baş (head) düğümün değişme ihtimali vardır. Listenin ilk düğümü silinirse `head` değişmelidir ve bunun için fonksiyonda çift işaretçi gibi bir mekanizma gerekecektir. Bağlı listeler ayrık matematik dersinde kağıt üzerinde anlatılmıştı, burada kod üzerinde konuşulacak.

## 10. Yapıların Fonksiyonlara Geçirilmesi

### 10.1 Değerle geçiş

Hoca slayttan devam etti: bir yapı bir fonksiyona gönderildiğinde varsayılan olarak call by value ile gider, yani kopyalanır. Önceki polinom dosyası kopyalandı ve yazdırma kodu bir fonksiyona taşındı (ekrandan, 01:45:00):

```c
void polinomYaz(POLINOM p1){
    int i;
    printf("Polinom adres-2:%p\n",&p1);
    for(i=0;i<p1.terimsayisi-1;i++){
        printf("%2.1lf X ^ %d + ",p1.terimler[i].katsayi,p1.terimler[i].derece);
    }
    printf("%2.1lf X ^ %d\n",p1.terimler[i].katsayi,p1.terimler[i].derece);
    p1.terimler[0].derece = p1.terimler[0].katsayi = 0;
}
```

`main`'de `printf("Polinom adres-1:%p\n",&p1);` sonrası `polinomYaz(p1);` iki kez çağrıldı (ekrandan, 01:50:00). İki adres farklı çıktı: fonksiyondaki `p1` başka bir yerdedir. Hoca fonksiyonda ilk terimi sıfırlamanın çağırana yansımayacağını bekliyordu; ama ikinci çağrıda ilk terimin sıfırlandığı görüldü. Hoca bunu araştırmak için fonksiyonda `p1.terimsayisi = 28;` yazdı ve `main`'de terim sayısını yeniden yazdırdı: terim sayısı değişmemişti.

Açıklama şudur: yapı gerçekten kopyalanır, `terimsayisi` alanı yeni bir yere kopyalandığı için fonksiyondaki değişiklik dışarıya yansımaz. Ama `terimler` alanı yalnız bir adres tutar; kopyalanan şey bu adrestir. İki kopya da `malloc` ile açılmış aynı diziyi gösterdiği için dizinin içindeki değişiklik çağıranda da görülür. Hoca bunun yine call by value olduğunu, işaretçi alanlı yapıların kopyalanmasının (structure copy) ileride ayrıca konuşulacağını söyledi.

> **Ders sonrası not:** Hoca bu kopyalamaya "deep copy" dedi. Yaygın terimle bu sığ kopyadır (shallow copy): işaretçi alanın kendisi kopyalanır, gösterdiği veri kopyalanmaz. Ajan gcc ile denedi: dört terimli bir polinomda fonksiyondan sonra ilk terim `0.0 X ^ 0` oldu, terim sayısı 4 kaldı.

Aynı mantıkla `polinomOku(POLINOM p1)` adlı okuma fonksiyonu da değerle yazıldı. Terimler dizisinin içi değiştirilebildiği için okuma "kısmen call by reference gibi" çalışır; ama `p1.terimsayisi` gibi bir alan fonksiyonda değiştirilirse dışarıya yansımaz.

### 10.2 Adresle geçiş

Sonra `polinomYazv2` yazıldı. Ona `p2` (yani `p1`'in adresi) ya da doğrudan `&p1` gönderilir; parametre artık bir işaretçidir ve fonksiyon call by reference gibi çalışır. İçeride `p1.terimler[i].katsayi` yerine `p1->terimler[i].katsayi` yazılır. `main`'deki çağrılar şöyledir (ekrandan, 01:55:00):

```c
p2 = &p1;

polinomYazv2(p2);
polinomOku(&p1);
```

Okuma fonksiyonunun ikinci sürümünde her şey fonksiyonun içinde yapıldı: terim sayısı da kullanıcıdan doğrudan `scanf("%d", &p1->terimsayisi);` ile alındı, sonra `p1->terimsayisi` kadar dönülerek katsayılar ve dereceler okundu. Derlemede eski koddan kopyalanan küçük hatalar (döngü değişkeninin tanımı, terim sayısı adı) düzeltildi.

Hoca slayttan, call by reference'ın (pass by reference) daha hızlı ve etkili olduğunu tekrar etti ve bu yolu tercih ettiğini söyledi. İşaretçi yapının tamamını gösterir, tek tek alanlarını göstermez; bu yüzden işaretçi üzerinden `scanf` yapılırken alan için yine `&` yazılır.

## 11. Kendine Başvuran Yapılar ve Bağlı Listeye Giriş

### 11.1 Neden bağlı liste

`malloc` ile 10 terimlik yer açıldığında polinom 10 terimde kalır; 11. terim için `realloc` gerekir. Ayrıca dizide bellekte peş peşe n tane yer bulma sorunu vardır. Bağlı listede eleman eklendikçe liste genişler, silindikçe daralır; `realloc` ile uğraşılmaz.

Hoca Microsoft Whiteboard'da çizdi (ekrandan, 02:00:00): önceki yapıda polinom bir terim dizisi ve terim sayısı tutuyordu. Yeni yapıda her terim (derece, katsayı) kendinden sonraki terimin adresini de tutar. Bağlı listenin mantığı budur: her düğüm (node) bir veri ve bir sonraki düğümü gösteren `next` işaretçisi taşır; istenirse bir önceki düğümü gösteren bir işaretçi de eklenir. Bu düğümlerden birden fazlası art arda bağlanınca bağlı liste (linked list) olur.

### 11.2 Self-structure

Terimin içine "bir sonraki terim" diye bir alan yazılacaktır. Bu alan bir terim değişkeni olamaz; bir sonrakinin adresi, yani terim türünde bir işaretçi olmalıdır. Kendi içinde kendi türünden bir adres saklayan bu yapıya kendine başvuran yapı (self-referential structure) denir.

Hoca önce şu sorunu gösterdi: `typedef struct { ... } POLINOM;` biçiminde ad verilmemiş bir yapının içinde `POLINOM *next;` yazılamaz, çünkü derleyici o satıra geldiğinde `POLINOM` henüz tanımlanmamıştır (incomplete). Bu yüzden `struct`'tan sonra bir ad verilir ve içeride `struct ad *next;` yazılır. Yapı kendi türünden bir değişken (işaretçi olmayan) de içeremez; tanımı bitmemiş bir türün değişkeni oluşturulamaz, bu yüzden işaretçi yazmak zorunludur. Ekrandaki tanım şöyledir (ekrandan, 02:05:00):

```c
#include <stdio.h>

typedef struct terim{
    int derece;
    double katsayi;
    struct terim *next;
}TERIM;
```

### 11.3 Terim sayısı ve head

Hoca terim sayısının nerede tutulacağını sordu ve her terimin içine eklenip eklenemeyeceğini tartıştı. Her düğümde aynı bilgiyi tutmak gereksiz yer kaybıdır. Bunun yerine ayrı bir yapı kullanılır. Bağlı listenin özel elemanı baş düğümdür (head node); polinomu tutabilmek için polinom yapısında terim türünde bir `head` işaretçisi, gerekirse terim sayısı tutulur.

Hoca sonra şunu sordu: n elemanlı bir bağlı listenin sonuna eleman eklemek için kaç işlem gerekir? Sona gitmek için n adım gerekir. Ama son düğümün adresi `last` gibi bir alanda saklanırsa doğrudan oraya eklenir. Başlangıçta `head` ve `last` `NULL`, terim sayısı sıfırdır; her eklemede `head` ve `last` güncellenir. Ayrıntılar bağlı listeler konusunda verilecektir. Polinomu saklamak için aslında `head` yeterlidir; diğer alanlar ilk ve son terimi ve terim sayısını kolayca bulmak içindir.

<!-- BELİRSİZ: Kendine başvuran yapı dosyasındaki POLINOM yapısının alanlarının tam listesi (head, last, terim sayısı) karelerde görünmüyor; yalnız kapanış satırı görünüyor. -->

## 12. Yapı İlklendirme ve Elle Kurulan Liste

### 12.1 İlklendirme

Bir yapı değişkeni tanımlanırken ilk değer verilebilir. Dizilerde olduğu gibi eşittirden sonra süslü parantez açılır ve değerler alanların tanım sırasıyla yazılır. İlk polinom dosyasında (katsayı önce, derece sonra) `POLINOM p3 = {4.5, 6};` biçiminde bir ilklendirme yapılıp `p3.katsayi` ve `p3.derece` yazdırıldı.

Yapının içinde başka bir yapı ya da yapı işaretçisi varsa önce iç değişken oluşturulur. İkinci dosyada şu satırlar yazıldı (ekrandan, 02:10:00):

```c
TERIM t={3,4.0};
POLINOM p2={...};
```

`p2` ilklendirilirken `terimler` alanına `t`'nin adresi ve terim sayısına bir değer verildi; `polinomYazv2(&p2)` çıktısında tek terim `4.0 X ^ 3` göründü. <!-- BELİRSİZ: p2'nin ilklendirme satırının tam içeriği karede tamamlanmamış; altyazıda terim sayısı için 6 dendiği duyuluyor, ama çıktıda tek terim yazıldı. -->

Hoca bir denemede derleyici hatası aldı ve "atama burada olmuyor, bu başka dilde var" diyerek düzeltti. <!-- BELİRSİZ: hatalı satırın tam hali karede görünmüyor; muhtemelen süslü parantezli değerlerin tanım dışında atama olarak yazılmasıydı. --> Süslü parantezle toplu değer verme C'de yalnız tanım sırasında (ilklendirmede) yapılabilir.

### 12.2 Elle kurulan bağlı liste

Kendine başvuran yapıyla üç terim oluşturuldu ve elle bağlandı (ekrandan, 02:15:00):

```c
int main(){
    TERIM t1={1,1};
    TERIM t2={2,2};
    TERIM t3={3,3};
    TERIM *thead, *tmp;
    thead=&t3;
    t3.next = &t2;
    t2.next = &t1;
    t1.next=NULL;
    tmp=thead;
    while(tmp!=NULL){
        printf("Derece %d Katsayi %lf",tmp->derece,tmp->katsayi);
        tmp = tmp->next;
    }
}
```

`thead` ilk düğüm olan `t3`'ü gösterir. `t3.next` bir işaretçidir ve `t2`'nin adresini, `t2.next` de `t1`'in adresini alır; `t1.next` `NULL`'dur. `tmp` işaretçisi baştan başlar ve `NULL` olana kadar her adımda `tmp = tmp->next` ile ilerler. `tmp` işaretçi olduğu için alanlarına okla erişilir. Çıktıda sırayla `3 3`, `2 2`, `1 1` görüldü; ajan kodu (satır sonu eklenmiş haliyle) gcc ile derleyip aynı sonucu aldı. İstenildiği kadar düğüm eklenebilir.

Sonra bir polinom yapısı üzerinden aynı liste kuruldu: `p1.head = &t1;` yazıldı ve bağlar `t1 → t2 → t3` yönünde yeniden kurulmak istendi. Hoca burada bağların değişmesine dikkat çekti: `t1.next = &t2;` satırına gelindiğinde eski bağ kopar. `t3.next` hâlâ `&t2` olarak kaldığı için gezinme `1 1` sonrası `2 2`, `3 3`, `2 2`, `3 3` diye sonsuza kadar sürdü. `t3.next = &t1;` yazılınca dairesel bir liste oluştu ve `1 2 3, 1 2 3, ...` diye sonsuza kadar yazdırıldı.

Son olarak `POLINOM *p2` işaretçisiyle `p2->head` üzerinden gezinme denendi; `t3.next = NULL;` yapılıp `tmp = p2->head;` ile döngü kuruldu (ekrandan, 02:20:00):

```c
t1.next = &t2;
t2.next = &t3;
t3.next = NULL;
tmp = p2->head;
while(tmp!=NULL){
    printf("Derece %d Katsayi %lf\n",tmp->derece,tmp->katsayi);
    tmp = tmp->next;
}
```

İlk denemede çıktı doğru gelmedi. Hoca bunun nedeninin `p2`'nin gerçek bir polinom değişkenini göstermemesi olduğunu söyledi: işaretçinin kullanılabilmesi için önce bir polinom oluşturulup `p2`'nin onu göstermesi gerekir.

Hoca bağlı listelerde iki yaklaşım olduğunu özetledi: ya yalnız bir `head` işaretçisi tutulur ve diğer düğümlere oradan gidilir, ya da `head`'i (ve gerekirse `last` ile terim sayısını) tutan bir liste yapısı kullanılır. Düğümleri uç uca ekleme işi ileride elle değil, başa ve sona ekleme yapan fonksiyonlarla yapılacaktır.

> **Ek bilgi (derste anlatılmadı):** Bu örnekte düğümler `main` içinde yerel değişken olarak tanımlandı. Gerçek bağlı liste fonksiyonlarında düğümler genellikle `malloc` ile açılır, çünkü yerel değişkenler tanımlandıkları fonksiyon bitince geçersiz olur.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:14:21): Soyutlama (abstraction) ne demektir?

> **Cevap (derste verildi):** Gerçek dünyadaki bir varlığı ya da kavramı işimizi kolaylaştıracak bir temsille modellemektir. Harflerin bir sesi sembolize etmesi ve hafta içi ile hafta sonu ayrımı günlük örneklerdir; programlamada öğrenci gibi bir varlığın bilgisayarda tek bir türle modellenmesi de bir soyutlamadır.

**Soru 2** (derste sözlü, 00:20:31): Bir polinomu yapı ile modellemek istesek hangi özellikleri olmalıdır?

> **Cevap (derste verildi):** Katsayı ve derece. Katsayı `float` ya da `double`, derece tamsayıdır.

**Soru 3** (derste sözlü, 00:31:44): `POLINOM *p2;` tanımından hemen sonra `p2` bir yeri gösterir mi?

> **Cevap (derste verildi):** Göstermez. Önce `p2 = &p1;` gibi bir atama ile bir yapıyı göstermesi gerekir; aksi halde alanlarına erişmek anlamsız değerler verir.

**Soru 4** (derste sözlü, 00:44:26): $a_1x^n + a_2x^{n-1} + \dots + a_nx^0$ biçimindeki bir polinom, yalnız `double katsayi; int derece;` alanlarından oluşan bir yapı değişkeniyle saklanabilir mi?

> **Cevap (derste verildi):** Hayır. Bu yapı yalnız tek bir terimi temsil eder. Terim yapısı ayrı tanımlanıp polinom yapısında terimleri gösteren bir işaretçi (dinamik dizi) ve terim sayısı tutulur.

**Soru 5** (derste sözlü, 01:14:21): Polinomu yazdırırken son terimden sonra çıkan fazladan `+` işareti nasıl kaldırılır?

> **Cevap (derste verildi):** Döngü `terimsayisi-1`'e kadar çalıştırılır, son terim döngüden sonra `+` olmadan ayrıca yazdırılır.

**Soru 6** (derste sözlü, 01:15:46): Polinomu tersten yazdırmak için ne yapılır?

> **Cevap (derste verildi):** Döngü `i = terimsayisi-1`'den başlatılır, `i>0` iken azaltılır; döngüden çıkınca `i=0` olan terim yazdırılır (kod Bölüm 8.1'de).

**Soru 7** (derste sözlü, 01:44:28): Yapı değerle gönderilen `polinomYaz(POLINOM p1)` fonksiyonunda `p1.terimler[0].katsayi = 0` yazılırsa bu değişiklik çağıran yere yansır mı?

> **Cevap (derste verildi, denemeyle):** Yansır. Yapı kopyalanır, ama `terimler` alanı bir adres tuttuğu için iki kopya aynı diziyi gösterir. Buna karşılık fonksiyonda `p1.terimsayisi` değiştirilirse çağırandaki değer değişmez.

**Soru 8** (derste sözlü, 02:04:28): Bağlı listeyle tutulan polinomda terim sayısı her terim düğümünün içinde tutulabilir mi?

> **Cevap (derste verildi):** Tutulmamalıdır; her düğümde aynı bilgiyi saklamak gereksiz yer kaybıdır. Terim sayısı, `head` işaretçisini de tutan ayrı bir polinom yapısında saklanır.

**Soru 9** (derste sözlü, 02:06:05): n elemanlı bir bağlı listenin sonuna eleman eklemek için kaç işlem gerekir?

> **Cevap (derste verildi):** Sona gitmek için n adım gerekir. Son düğümün adresi `last` gibi bir alanda tutulursa ekleme doğrudan yapılır.

**Soru 10** (ekrandan, 01:30:00 ve 01:40:00): Aşağıdaki fonksiyonlarda hangi atamalar geçerlidir?

```c
void f1(int x, const int *y);
void f2(int x, int *const y);
void f3(const int x, const int *const y);
```

> **Cevap (derste verildi):** `f1`: `*y=0` geçersiz, `y=&x` geçerli. `f2`: `*y=0` geçerli, `y=&x` geçersiz. `f3`: ikisi de geçersiz. `main`'de `x=5, y=6` için `f(x,&y)` sonrası `5 0`, `x=y=7` için `f2(x,&y)` sonrası `7 0` yazdırılır (gcc ile doğrulandı).

## Dersin Toparlaması

Bu derste farklı türden verileri tek bir değişken altında toplayan yapılar ele alındı. Yapının `struct` ile tanımlanması, `typedef` ile tek kelimelik bir tür adına dönüştürülmesi, alanlara nokta ve ok operatörleriyle erişim, `scanf` için alan adresinin alınması ve işaretçinin önce bir yapıyı göstermesi gerektiği polinom örneği üzerinde çalışıldı. Tek terimli modelin yetersizliği görülünce `TERIM` ve `POLINOM` yapılarıyla, `malloc` ile açılan dinamik bir terim dizisi kuruldu; böylece yapılar, işaretçiler ve dinamik bellek yönetimi birlikte kullanıldı.

Ardından `const` ile işaretçi parametrelerin hangi kısmının sabitleneceği, yapıların fonksiyonlara değerle ve adresle geçirilmesi ve işaretçi alan içeren yapılarda değerle geçişin dizinin içeriğini yine de paylaştığı gösterildi. Son bölümde kendine başvuran yapılarla bağlı listenin düğüm yapısı kuruldu ve elle bağlanan bir liste `tmp` işaretçisiyle gezildi. Sonraki derste bağlı listelerin ekleme ve silme fonksiyonlarıyla devam edileceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
