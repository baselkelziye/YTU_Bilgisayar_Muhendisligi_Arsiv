# Ders 3 Genişletilmiş Notu: Dizilerin Fonksiyonlara Aktarılması, Kabarcık Sıralama, Karakter Dizileri ve Dinamik Bellek Ayırmaya Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Dersin Tekrarı: Değer ve Adres ile Aktarım
- 2. Dizilerin Fonksiyonlara Aktarılması
- 3. Derin ve Sığ Kopyalama
- 4. `&` ve `*` Operatörlerinin İki Anlamı
- 5. Kullanıcıdan Dizi Okuyan ve Yazdıran Program
- 6. Sıralama Algoritmaları: Selection Sort ve Bubble Sort
- 7. Bubble Sort'un Kodlanması
- 8. Karakter Dizileri (String)
- 9. String Uzunluğu ve Büyük Harfe Çevirme
- 10. String Sabitleri ve İki İşaretçinin Aynı Yeri Göstermesi
- 11. Değiştirilemez Bellek ve Süreç Bellek Düzeni
- 12. Sabit Boyutlu Dizinin Sınırları
- 13. Dinamik Bellek Ayırma
- 14. Diziyi Fonksiyonda Oluşturup Döndürmek
- Örnek Sorular

## 1. Önceki Dersin Tekrarı: Değer ve Adres ile Aktarım

Ders, geçen hafta işlenen işaretçi ve fonksiyon konularının kısa bir tekrarıyla başladı. Bir değişken tanımlandığında (`int a = 3;`) o değişkenin etiketiyle yapılan her işlemde aslında etiketin gösterdiği değer kullanılır. `a = a + 3;` yazıldığında `a` yerine yalnız 3 değeri gelir; değişkenin adresi ya da bellekteki boyutu bu işlemde rol oynamaz.

### 1.1 Değer ile aktarım (pass by value)

Hoca tahtaya şu fonksiyonu yazdı (ekrandan, 00:10:00):

```c
void f1(int a){
    a++;
}
```

`main` içinde `int a = 3;` tanımlanıp `f1(a);` çağrıldığında fonksiyona `a` değişkeni değil, 3 değeri gider. Fonksiyonun parametresinin adı da `a` olsa bu ayrı bir değişkendir. Fonksiyonun içinde yeni bir `a` oluşur, içine 3 yazılır, `a++` ile 4 olur. Fonksiyon bitince onun içinde yapılan her şey geçerliliğini yitirir. Değerler bellekte çöp olarak durmaya devam eder, ama `main` içindeki `a` yine 3'tür.

Hoca bunu stack bölgesini kutularla çizerek gösterdi: en altta `main` çerçevesi ve içinde `a = 3` vardır. Adresler örnek olarak 0, 1, 2, 3 diye numaralandı (gerçekte adresler böyle küçük sayılar olmaz). `f1` çağrılınca üste fonksiyonun çerçevesi eklenir, fonksiyon bitince bu çerçeve kullanılmaz hale gelir.

Değer aktarımı birçok durumda işe yarar. Ama bazen fonksiyondan bir değerin değişerek gelmesi ya da birden fazla değerin geri döndürülmesi istenir. O zaman fonksiyona değer değil, adres gönderilir.

### 1.2 Adres ile aktarım

```c
void f2(int *p){
    *p = *p + 5;
}
```

`main` içinde `f2(&a);` çağrılır (ekrandan, 00:10:00). Parametre `int *` türündedir; `a` bir `int` olduğu için `&a` da `int *` türündedir ve türler uyuşur. Stack çiziminde `a`'nın adresi 1 kabul edilirse `p`'nin içinde 1 yazar. `*p = *p + 5;` ifadesi "p'nin gösterdiği yerdeki değere 5 ekle ve oraya yaz" demektir. 1 numaralı adreste 3 vardı, 8 olur. Fonksiyon içinde `p = p + 1;` yazılsaydı bu yalnız yerel işaretçiyi değiştirirdi (artık 1'i değil sonraki adresi gösterirdi), `a`'yı etkilemezdi. Fonksiyon bitince `p` yok olur, ama `main` içindeki `a` güncel değeriyle (8) korunur.

### 1.3 Swap örneği

Adres aktarımı en çok iki değerin birlikte değişmesi gereken durumlarda, örneğin swap fonksiyonunda kullanılır (ekrandan, 00:25:00):

```c
void swap(int *x, int *y){
    int t = 0;
    t = *x;     // değer
    *x = *y;    // değer
    *y = t;     // değer
}
```

Hoca buradaki üç satırdaki ifadelerin hepsinin "değer" olduğunu, ama adres üzerinden erişilen değerler olduğunu vurguladı. `main` içinde `x = 4, y = 8` için `swap(&x, &y);` çağrısından sonra `x = 8, y = 4` olur. Bütün bu işlemler belleğin stack bölgesinde yapılır.

## 2. Dizilerin Fonksiyonlara Aktarılması

Geçen hafta anlatılmayan ayrıntı dizilerle ilgiliydi. Bir dizi şöyle tanımlanır (ekrandan, 00:25:00):

```c
int dizi[15];
float fdizi[10];
```

Buradaki `dizi` ya da `fdizi` etiketi sıradan bir değişken etiketi gibi değildir. Etiket kendiliğinden bir işaretçi görevi görür ve dizinin ilk elemanının, yani sıfırıncı elemanın adresini tutar. 15 elemanlık yer istenirse bellekte 15 elemanlık bir bölge açılır ve dizi adı bu bölgenin başını gösterir.

### 2.1 Dizi parametreli fonksiyon

Hoca iki fonksiyon yazdı (ekrandan, 00:25:00):

```c
void f3(int dizi[15]){
    int i;
    for(i=0; i<15; i++){
        dizi[i] = i;
    }
}

void f4(int *d, int n){
    int i;
    for(i=0; i<n; i++){
        /* üç yazım da doğru: */
        *d = i + 1; d++;
        /* *(d+i) = i + 1;  */
        /* d[i] = i + 1;    */
    }
}
```

`main` içinde dizi sıfırlarla başlatıldı (ekrandan, 00:30:00):

```c
int dizi[15] = {0};   // bütün elemanlar 0; yazılmazsa çöp değerler kalır
f3(dizi);             // dizi: 0 1 2 ... 14
f4(dizi, 15);         // dizi: 1 2 ... 15
```

Hoca "`f3(dizi)` satırından sonra dizide ne olur?" diye sordu. Bir öğrenci elemanların 1'den başlayarak dolacağını söyledi; hoca `i` sıfırdan başladığı için ilk elemanın 0, son (on dördüncü) elemanın 14 olacağını düzeltti. Asıl önemli nokta şuydu: orijinal dizi fonksiyonun içinde birebir değişir. Sıradan bir değişkende olmayan bu davranış, dizinin adı başlı başına bir işaretçi olduğu için çok mantıklıdır.

`f4` fonksiyonunda döngü sınırı olarak 15 yerine parametre olarak gelen `n` kullanıldı. Değerler `i+1` yapılınca dizi `1 2 3 ... 15` olur. Hoca `f4` içindeki üç yazımın (`*d = ...; d++;`, `*(d+i) = ...`, `d[i] = ...`) hepsinin doğru olduğunu, normal dizi gösteriminin işaretçide de çalıştığını belirtti.

### 2.2 Dizinin adresini göndermenin üç yolu

Ekranda şu çağrılar yan yana yazıldı (ekrandan, 00:30:00):

```c
f4(dizi, 15);
f4(&dizi[0], 15);
f4(&dizi, 15);
```

Üçü de aynı adresi gönderir. Hoca `&dizi` yazımının "işaretçinin işaretçisi" anlamına gelmediğini, bunun dizilere özgü bir istisna olduğunu söyledi.

> **Ek bilgi (derste anlatılmadı):** `dizi` ile `&dizi` sayısal olarak aynı adresi verir, ama türleri farklıdır: `dizi` ifadesi `int *`'a dönüşür, `&dizi` ise `int (*)[15]` (15 elemanlı diziyi gösteren işaretçi) türündedir. Bu yüzden `f4(&dizi, 15)` çağrısında birçok derleyici tür uyarısı verir; uygulamada `dizi` ya da `&dizi[0]` yazmak tercih edilir.

## 3. Derin ve Sığ Kopyalama

Hoca değer aktarımı ile adres aktarımı arasındaki farkı kopyalama kavramıyla bağladı.

- **Derin kopyalama (deep copy):** `f1(a)` çağrısında değer ikinci kez bellekte tutulur. Fonksiyon bitince bu kopya üzerine yazılabilir hale gelir, ama aktarım sırasında bir kopyalama olur. Tek bir değişken için bu önemli değildir. Hoca ileride yapılar (struct) anlatılırken bir yapı elemanını doğrudan aktarmanın da derin kopyalama olacağını söyledi.
- **Sığ (shallow) ya da gölge (shadow) kopyalama:** Adres aktarıldığında değer kopyalanmaz, yalnız adres kopyalanır ve veriye bu adres üzerinden erişilir. "Shallow" sığ, "shadow" gölge demektir; ikisi de "deep"in karşıtı olarak kullanılır.

Diziler söz konusu olunca derin kopyalama çok mantıksızdır. Milyon elemanlı bir diziyi fonksiyona gönderip değerlerini kopyalamak hem bellek israfı hem de zaman maliyeti olurdu. Bu yüzden diziler otomatik olarak sığ kopyalama ile aktarılır ve fonksiyonda yapılan değişiklik orijinal diziyi değiştirir. `f4(dizi, n)` çağrısı iki türü tek örnekte gösterir: `n` (15) derin kopyalama ile, dizi sığ kopyalama ile gelir.

Hoca geçen haftaki bir swap örneğini de hatırlattı: `x = 0`, `y = 1`, `px = &x`, `py = &y` tanımlandıktan sonra amaç `x` ve `y`'yi değiştirmek değil, `px`'in `y`'yi, `py`'nin `x`'i göstermesini sağlamaktı (ekrandan, 00:25:00). Bunun için işaretçilerin değerini değil, işaretçilerin adreslerini göndermek ve fonksiyonu işaretçiyi gösteren işaretçi parametreleriyle tanımlamak gerekir. Sonunda `x` hâlâ 0, `y` hâlâ 1'dir, ama `px` üzerinden 1'e ulaşılır.

## 4. `&` ve `*` Operatörlerinin İki Anlamı

Hoca bu iki sembolün iki farklı anlamı olduğunu tahtada gösterdi (ekrandan, 00:30:00):

| Sembol | Tekli (unary) kullanım | İkili (binary) kullanım |
|---|---|---|
| `&` | `&x`: adres operatörü | `3 & 8`: bit düzeyinde VE (bitwise AND) |
| `*` | `*x`: içerik (dereference) operatörü | `3 * 8`: çarpma |

Tekli operatör tek işlenen (operand), ikili operatör iki işlenen ister. `&` ve `*` yan yana gelince birbirini götürür: `x` bir `int` iken `*&x` ifadesi "x'in adresinin gösterdiği yer" demektir ve sonuç `x`'tir.

## 5. Kullanıcıdan Dizi Okuyan ve Yazdıran Program

Hoca, daha önce konuşulan "dizinin en büyük beşinci elemanını bulma" gibi problemleri hatırlattı. Bunun yolu önce diziyi kullanıcıdan okumak, sonra bir sıralama algoritmasıyla sıralamak ve istenen sıradaki elemanı almaktır. Bu amaçla Dev-C++'ta bir program yazıldı.

### 5.1 Sabit boyut sorunu

Eleman sayısı `N` kullanıcıdan alınacaktı. Ama C yapısal bir dil olduğu için değişkenler blok başında tanımlanır. `int dizi[N];` yazılsa `N` henüz okunmamış olur ve içindeki çöp değer dizinin boyutu olur. Mevcut bilgilerle çözüm, olabilecek en büyük eleman sayısını `#define MAX 100` ile belirleyip bu kadar yer ayırmak ve `N` kadarını kullanmaktır.

Hoca "`N` değişkeni stack'te mi, heap'te mi?" diye sordu; cevap stack'ti. Bu dizi de stack'tedir. Boyutu dinamik olarak değişen diziler ise heap bölgesinde olacaktır; heap, stack'e göre çok daha geniş bir alandır.

### 5.2 Okuma fonksiyonu

Hoca önce "Bu fonksiyon değer döndürüyor mu?" diye sordu. Fonksiyon çağrısı bir `x = ...` atamasının sağında olmadığı için değer döndürmez ve `void` ile başlar. Parametre `int dizi[]` ya da `int *p` olabilir. Okuma fonksiyonu (ekrandan, 02:35:00):

```c
void diziyeElemanOku(int *p, int N){
    int i;
    for(i=0;i<N;i++){
        printf("%d. dizi elemani =",i);
        //scanf("%d",p); p++; //ok
        scanf("%d",&p[i]);
        //scanf("%d",p+i); //ok
    }
}
```

Üç yazım da doğrudur. `p[i]` doğrudan bir değeri ifade ettiği için `scanf`'e adresini vermek üzere önüne `&` konur. `p` bir adres olduğundan `p+i` de bir adrestir; önüne yeniden `&` konmaz.

**Soru:** `&p[i]` yazınca işaretçinin işaretçisi olmuyor mu? **Cevap:** Olmuyor. Köşeli parantez kullanıldığında doğrudan `p`'den `i` uzaklıktaki elemandaki değere gidilir. O değerin adresine gitmek için `&` kullanmak gerekir. `p` işaretçi de olsa normal bir dizi de olsa bu böyledir.

İlk yazımla üçüncü yazım arasındaki fark: ilkinde `p` her adımda bir sonraki elemanı gösterecek şekilde güncellenir, üçüncüsünde `p` sabit kalır ve her seferinde `i` kadar ötedeki adrese gidilir.

### 5.3 Yazdırma fonksiyonu

Yazdırma fonksiyonu da değer döndürmediği için `void`'dir. Başlık olarak bir string alır; string de bir karakter dizisidir, bu yüzden parametresi `char *`'dır (ekrandan, 00:45:00):

```c
void diziyiYazdir(char *mesaj, int d[], int N){
    int i;
    printf("*****%s******\n",mesaj);
    for(i=0;i<N;i++){
        printf("%3d ",d[i]);
        //printf("%3d ",*d); d++ //ERROR
        //printf("%3d ",*(d+i));
    }
}
```

`%3d` sayıyı üç karakterlik alana yazar. `d[i]` ve `*(d+i)` doğrudur. Hoca `*d` yazdırıp ardından `d++` yapmayı, parametre `int d[]` olarak alındığında "izin vermez" diyerek ERROR diye işaretledi.

> **Ders sonrası not:** Hoca `int d[]` biçimindeki parametrede `d++` yapılamayacağını söyledi. C standardında fonksiyon parametresi olan `int d[]` aslında `int *d` ile aynıdır ve `d++` derlenir; artırılamayan şey `main` içinde tanımlanan gerçek dizinin adıdır (`dizi++` geçersizdir). Bu ayrım büyük olasılıkla dizi adı ile işaretçi parametre arasındaki farkı vurgulamak için yapıldı.

`main` içinde önce `diziyeElemanOku(dizi, N)`, sonra `diziyiYazdir("before", dizi, N)` çağrıldı. İlk derlemede prototip eksik olduğu için uyarı alındı; prototipler eklendi. Hoca prototiplerde parametre adlarının yazılmayabileceğini gösterdi: `void diziyiYazdir(char *mesaj, int [], int );` (ekrandan, 00:45:00). 6 eleman (`2 7 9 6 3 5`) girilerek "before" çıktısı denendi. `main` sonunda `return 0;` olmadığında program dönüş değeri olarak son `printf`'in döndürdüğü 6'yı gösterdi; `return 0;` eklenince düzeldi.

## 6. Sıralama Algoritmaları: Selection Sort ve Bubble Sort

Hoca sıralama fonksiyonunu yazmadan önce öğrencilere hangi sıralama algoritmalarını bildiklerini sordu; bubble, insertion ve selection sort gibi cevaplar geldi. Dizi parametresi `int d[]` ya da `int *p` olarak alınabilir. `d+i` yazıldığında derleyici elemanın boyutunu (`sizeof`) arka planda kendisi hesaba katar; adres `int` için dörder dörder ilerler.

Sıralama aksi belirtilmedikçe küçükten büyüğe yapılır.

### 6.1 Selection Sort (seçmeli sıralama)

Örnek dizi `4 8 3 7 6 5` (ekrandan, 00:50:00):

1. Dizinin en küçük elemanı (3) bulunur ve birinci elemanla yer değiştirilir: `3 8 4 7 6 5`. En küçük eleman artık "cepte"dir.
2. Kalan kısmın en küçüğü (4) bulunur ve ikinci elemanla yer değiştirilir: `3 4 8 7 6 5`.
3. Böyle devam edilir.

Hoca bunu "kör bir algoritma" diye niteledi: her adımda körü körüne kalan kısmın en küçüğü aranır. Mantığı en kolay, ama en kötü performanslı olanıdır. `for(i=1..n)` içinde `for(j=1..n)` gibi iki tam döngüyle yaklaşık $n^2$ işlem yapar.

### 6.2 Bubble Sort (kabarcık sıralama)

Bubble sort elemanları ikişer ikişer kontrol eder; komşular arasında sıra bozukluğu varsa hemen yer değiştirir. Aynı dizi için birinci tur (ekrandan, 00:50:00):

| Karşılaştırma | Sıra bozuk mu? | Dizi |
|---|---|---|
| 4 - 8 | hayır | `4 8 3 7 6 5` |
| 8 - 3 | evet | `4 3 8 7 6 5` |
| 8 - 7 | evet | `4 3 7 8 6 5` |
| 8 - 6 | evet | `4 3 7 6 8 5` |
| 8 - 5 | evet | `4 3 7 6 5 8` |

Birinci turun sonunda selection sort'un en küçüğü başa getirmesine benzer biçimde, bubble sort en büyüğü (8) sona getirdi ve diziyi biraz derli toplu hale getirdi. İkinci turda 8'e bakmaya gerek yoktur:

| Karşılaştırma | Sıra bozuk mu? | Dizi |
|---|---|---|
| 4 - 3 | evet | `3 4 7 6 5 8` |
| 4 - 7 | hayır | `3 4 7 6 5 8` |
| 7 - 6 | evet | `3 4 6 7 5 8` |
| 7 - 5 | evet | `3 4 6 5 7 8` |

İkinci turun sonunda en büyük iki eleman yerindedir. Turlar böyle sürer. Bir turda hiçbir komşu çifti arasında sıra bozukluğu yoksa dizi sıralıdır ve döngüleri durdurmak gerekir; gereksiz yere döngü çevrilmemelidir. $N$ elemanlı dizide en fazla $N$ tur gerekir, ama dizi arada bir yerde çoktan sıralanmış olabilir. Böylece bubble sort tam $n^2$'ye gitmeden, daha az işlemle biter.

### 6.3 Animasyonla karşılaştırma

Hoca bir sıralama algoritmaları animasyon sitesinde üç algoritmayı karşılaştırdı. Karışık bir dizide insertion sort ilk, bubble sort ikinci bitti; selection sort körü körüne devam ettiği için en geç bitti. Birbirine yakın elemanlardan oluşan dizide de insertion sort yine hızlıydı. Ters sıralı dizide bubble sort ile selection sort başa baş gitti, insertion sort yine erken bitti. Hoca üçünün de $n^2$ karmaşıklıkta olduğunu, daha hızlı algoritmaların $n \log n$ ailesinde yer aldığını söyledi. Bu üçlü içinde en iyisi insertion sort, sonra bubble sort, sonra selection sort'tur; kodlaması en kolay olan ise selection sort'tur.

## 7. Bubble Sort'un Kodlanması

### 7.1 Döngü yapısının seçimi

Hoca hangi döngülerin kullanılacağını sordu. Bir öğrenci "dışta do-while, içte for" önerdi ve hoca bunu onayladı. İki `for` yazmak, başlangıcı, bitişi ve adım sayısı belli iki döngü demektir; içeride `break` kullanmadan yapı erken bitirilemez ve gereksiz döngüler döner. Dıştaki `do-while` "bu turda hiç swap yapma gereği duyduk mu?" sorusunu kontrol eder. Dizi zaten sıralı olsa bile bunun anlaşılması için en az bir tur dönmek gerekir; `do-while` bunu sağlar.

Hoca bunu `4 7 6 8 9` dizisiyle anlattı: ilk turda yalnız 7-6 arasında bir yer değiştirme olur ve dizi `4 6 7 8 9` olur. İkinci turda hiç yer değiştirme olmaz, algoritma burada durur.

### 7.2 İç döngünün sınırları

İç döngünün başlangıç ve bitişi tartışıldı. Döngü 1'den başlatılırsa `p[i]` ile `p[i-1]` karşılaştırılabilir; 0'dan başlatılırsa `p[i]` ile `p[i+1]` karşılaştırılır. 0'dan başlanınca son karşılaştırma $(N-2)$. ve $(N-1)$. elemanlar arasında olduğu için koşul `i < N-1` olmalıdır.

### 7.3 Kod

Derste yazılan son hali (ekrandan, 01:05:00; karşılaştırma satırının işaretçi gösterimi ekrandan, 01:30:00):

```c
void diziSirala(int *p, int N){
    int i, t, j = 0, c = 1;
    int swap;
    do{
        swap = 0;
        for(i = 0; i < N-1-j; i++){
            c++;
            //if(p[i]>p[i+1]){
            if(*(p+i) > *(p+i+1)){
                t = p[i];
                p[i] = p[i+1];
                p[i+1] = t;
                swap = 1;
            }
        }
        j++;
    }while(swap == 1);
    printf("Siralama %d adimda bitti\n", c);
}
```

Her tur başında "hiç swap yapılmadı" kabul edilip `swap = 0` yapılır. `p[i] > p[i+1]` ise iki eleman geçici değişken `t` ile yer değiştirir ve `swap = 1` yapılır. Bir turda hiç yer değiştirme olmazsa `while(swap==1)` koşulu yanlış olur ve döngü biter.

> **Hocanın vurgusu:** `if(*(p+i) > *(p+i+1))` gibi işaretçi gösterimleri biraz karışıktır, ama bunlara alışmak gerekir; sınavlarda en çok bunlardan soru gelecektir.

Program `main` içinde `diziSirala(dizi, N)` ve ardından `diziyiYazdir("after", dizi, N)` ile denendi. `4 3 8 6 5 9` girildiğinde after çıktısı `3 4 5 6 8 9` oldu. Çıktının düzgün görünmesi için yazdırma fonksiyonunun sonuna bir `printf("\n")` eklendi.

### 7.4 En kötü durum ve `j` ile iyileştirme

Ters sıralı dizi bubble sort için en kötü durumdur. Hoca `5 4 3 2 1` dizisini elle izledi (ekrandan, 01:10:00):

```text
Birinci tur: 4 5 3 2 1 -> 4 3 5 2 1 -> 4 3 2 5 1 -> 4 3 2 1 5
İkinci tur:  3 4 2 1 5 -> 3 2 4 1 5 -> 3 2 1 4 5
```

Bir turda en az bir swap yapıldıysa bir tur daha döner. Her turun sonunda en büyük eleman yerine oturduğu için sonraki turda ona bakmaya gerek yoktur. Bu yüzden iç döngü sınırı `N-1-j` yapıldı ve `j` her turun sonunda bir artırıldı. İlk turda $N-1$. elemana, ikinci turda $N-2$. elemana kadar gidilir.

**Soru:** `j` for döngüsünün içinde artırılmalı değil mi? **Cevap:** Hayır. `j` for içinde artırılırsa tur bitmeden sınır daralır ve dizi doğru sıralanmaz. Sınır turlarla ilgilidir; `j` tur bittikten sonra artırılmalıdır.

Döngünün kaç kez döndüğünü görmek için `c = 1` ile başlayan bir sayaç eklendi ve iç döngüde artırıldı. Derste görülen sonuçlar (python ile aynı kurallarla yeniden hesaplandı, sonuçlar aynı çıktı):

| Girdi | `N-1-j` sınırıyla | `N-1` sınırıyla (`j` yok) |
|---|---|---|
| `5 4 3 2 1` | 11 adım | — |
| `4 3 5 1 6` | 11 adım | 17 adım |

Hoca sayıların elle hesaplanıp karşılaştırılabileceğini söyledi.

Son olarak `main` içinde dizi `{0}` ile sıfırlanıp okuma öncesinde de bir kez yazdırıldı ("at first"); böylece başlangıç, okuma sonrası ("before") ve sıralama sonrası ("after") halleri görüldü. Hoca bu örnekte işaretçi aritmetiği, dizi, fonksiyon ve algoritmanın bir arada olduğunu, programlama dersinde olması gereken hemen her şeyin burada bulunduğunu söyledi.

## 8. Karakter Dizileri (String)

Aradan sonra bir öğrencinin elemanları işaretçi olan dizilerle ilgili sorusu kısaca cevaplandı: `int *dizi[5];` beş elemanlı bir işaretçi dizisidir; beş elemanın her biri bir adres tutar. Örneğin `int x, y, z, ...` tanımlıysa dizinin sıfırıncı elemanı `x`'in değil, `x`'in adresi olur. Hoca bu konunun sonra ayrıca işleneceğini söyledi.

### 8.1 String nedir?

String, karakterlerden oluşan bir dizidir (array of chars). `"YIL..."` gibi bir metnin her harfi bir karakterdir ve dizinin bir elemanına karşılık gelir. Sonda stringin bittiğini gösteren `'\0'` karakteri bulunur. Buna string sonu (end of string, null karakter) denir. Bu, iki kelime arasındaki boşluk (white space) değildir.

Bellekte karakterler art arda durur; stringler de dizi olduğu için (bu örnekte) stack bölgesindedir. Bir string için karakter sayısı + 1 kadar yere ihtiyaç vardır. Bir dizinin elemanına nasıl erişiliyorsa stringin elemanına da öyle erişilir: `ad[0]` ilk karaktere ulaşır ve örneğin büyük harf küçüğe çevrilebilir. Karakterler özünde tamsayı gibi çalışır, ama `int` gibi 4 değil 1 bayttır.

### 8.2 String tanımları

```c
char str[MAX];               // en fazla MAX-1 karakter + '\0'
char str1[] = "10 spaces";   // boyut otomatik: 9 karakter + '\0' = 10
```

Hoca sondaki `'\0'`'ın önemini vurguladı: o olmadan stringin sonu bilinmez, ekrana yazdırırken yanlış şeyler görülür.

### 8.3 Stringi karakter karakter incelemek

Yazılan kod (ekrandan, 01:35:00 ve 01:40:00):

```c
char str1[] = "10 spaces";
N = sizeof(str1)/sizeof(str1[0]);
printf("==%s==\n",str1); //  \0 değerini görene kadar tüm karakterleri yaz
for(i=0;i<N;i++){
    printf("%p %c %d\n",&str1[i],str1[i],str1[i]);
}
```

`sizeof(str1)/sizeof(str1[0])` dizinin eleman sayısını verir; bu kalıp `int` dizilerinde de, `char` dizilerinde de çalışır. Döngü her karakterin adresini (`%p`), kendisini (`%c`) ve ASCII kodunu (`%d`) yazdırır. Çıktıda (`gcc` ile yeniden çalıştırılarak doğrulandı):

| Karakter | ASCII |
|---|---|
| `1` | 49 |
| `0` | 48 |
| boşluk | 32 |
| `s` | 115 |
| `p` | 112 |
| `a` | 97 |
| `c` | 99 |
| `e` | 101 |
| `s` | 115 |
| `'\0'` | 0 |

Karakterler 1 bayt olduğu için adresler birer birer değişir. Hoca küçük harfin büyük harften 32 fazla olduğunu hatırlattı (`'A'` = 65, `'a'` = 97; İngiliz alfabesindeki 26 harf için). En sondaki 0 değeri `'\0'`'dır; yazılmasa da oradadır.

`%s` ise şunu yapar: verilen değişkenin gösterdiği adrese gider, oradan başlayarak her karakterin değerine bakar ve `'\0'` görene kadar bütün karakterleri yazar. Normalde string yazdırmak için `%s` kullanılır; döngüyle yazdırmanın amacı stringin önceki tamsayı dizisinden hiçbir farkı olmadığını göstermekti.

### 8.4 Ortaya `\0` koymak

Hoca stringin ortasına bir `\0` yazdı ve sordu: `%s` ne yazar, döngü kaç kez döner? `%s` "10 sp" kısmını yazıp durdu, çünkü araya konan `\0` stringin sonuymuş gibi davrandı. Döngü ise artık 11 kez döndü: `sizeof` dizinin tamamına bakar ve sona derleyicinin eklediği görünmeyen `\0`'ı da sayar. <!-- BELİRSİZ: \0'ın stringde tam yazıldığı konum altyazıdan net değil; anlatıma göre "10 sp" kısmından hemen sonra. "10 sp\0aces" ile gcc denemesinde %s "10 sp" yazdı, sizeof 11 verdi. -->

## 9. String Uzunluğu ve Büyük Harfe Çevirme

### 9.1 Uzunluk fonksiyonu

Bir stringin uzunluğu `sizeof` dışında kendi yazılan bir fonksiyonla da hesaplanabilir (ekrandan, 01:40:00 ve 01:45:00):

```c
int uzunluk(char *p){
    int i=0;
    while(*(p+i)!='\0'){
        i++;
    }
    return i;
}
```

Hoca normalde tek tırnak içine tek karakter yazıldığını, `'\0'`'ın ise özel bir kaçış karakteri olduğunu söyledi (`'\n'` de Enter'a karşılık gelen kaçış karakteridir). Döngü `p+0`, `p+1`, ... adreslerindeki değerleri `'\0'` ile karşılaştırır, ona ulaşınca durur ve `i`'yi döndürür.

Denemede `"Deneme-1"` için 8, `"10 spaces"` için 9 sonucu alındı. `'\0'` stringin kapladığı yere sayılır, ama karakter uzunluğuna sayılmaz. Hazır fonksiyon `strlen` (`string.h` içinde) aynı sonucu verdi (ekrandan, 01:55:00):

```c
printf("Deneme-1 uzunluk:%d or %d\n",uzunluk("Deneme-1"),strlen("Deneme-1"));
printf("%s uzunluk:%d \n",str1,uzunluk(str1));
```

### 9.2 Stringi tamsayı sıralama fonksiyonuna vermek

Stringler dizi gibi erişilebildiği için hoca `diziSirala` fonksiyonuna bir string göndermeyi denedi. Derleyici karakter dizisinin tamsayı dizisine doğrudan dönüştürülemeyeceğini söyledi; fonksiyonun parametresi `char *p` yapıldı. Sonra fonksiyona `"Deneme-1"` string sabiti gönderildi ve debug modunda adım adım izlendi. "Add watch" ile `p`, `*(p+i)`, `*(p+i+1)`, `p+i`, `t`, `p[i]` ve `p[i+1]` değerleri izlendi; örneğin `p = 0x404012 "Deneme-1"`, `*(p+i) = 110 'n'`, `*(p+i+1) = 101 'e'` görüldü (ekrandan, 01:55:00). Yer değiştirme satırına gelince segmentasyon hatası (segmentation fault) alındı. Hoca önce bunu stringdeki karakterlerin `=` ile değiştirilmesine bağladı; aynı fonksiyon `str1` dizisiyle çağrıldığında ise sorunsuz çalıştı ve karakterler sıralandı. Sebep sonraki bölümde açıklandı: string sabitleri değiştirilemez bir bellek bölgesinde durur.

Hoca ayrıca bir diziye `=` ile yeni bir string atanamayacağını gösterdi: `str1 = "20 spaces";` geçersizdir. Dizinin tek tek elemanlarına erişmek geçerlidir, ama bu atama değildir.

### 9.3 `mutation`: küçük harfleri büyütmek

Amaç, verilen stringteki bütün küçük harfleri `toupper` gibi hazır bir fonksiyon kullanmadan büyük harfe çevirmek ve değişikliğin çağıran taraftaki stringe yansıdığını göstermekti (ekrandan, 01:55:00):

```c
void mutation(char *p){
    int l = uzunluk(p);
    int i;
    for(i=0;i<l;i++){
        if((p[i]>=97 && p[i]<'z')){
            p[i] = p[i]-32;
        }
    }
}
```

Hoca önce büyük harf aralığını (65'ten başlar, `'Z'` 90'dır) düşündü, sonra küçük harf aralığını kullanmanın daha düzgün olacağına karar verdi: `p[i]` 97 (`'a'`) ile `97+26` arasındaysa küçük harftir ve 32 çıkarılarak büyük harfe çevrilir.

**Soru:** 97 yerine doğrudan `'a'` yazabilir miyiz? **Cevap:** Evet, örtük (implicit) tür dönüşümü yapılır ve karakterin sayısal karşılığı kullanılır.

İlk denemede çıktı değişmedi. Bir öğrenci döngüde `i<i` yazıldığını fark etti; `i<l` olarak düzeltildi. Sonuçta `"10 spaces"` stringi `"10 SPACES"` oldu (`gcc` ile doğrulandı). Hoca amacın mutasyonun kendisi değil, fonksiyona gelen işaretçi ile `main` içindeki stringin aynı adresi gösterdiğini ve değişikliğin orijinale yansıdığını göstermek olduğunu söyledi.

> **Ders sonrası not:** Ekrandaki koşulda üst sınır `p[i]<'z'` yazılıydı; bu `'z'` harfini dışarıda bırakır. Hocanın anlattığı `p[i] < 97+26` (ya da `p[i] <= 'z'`) doğrudur.

## 10. String Sabitleri ve İki İşaretçinin Aynı Yeri Göstermesi

Hoca hazır bir kod üzerinden devam etti (ekrandan, 02:00:00 ve 02:05:00):

```c
char metin[10]="deneme";
char *str="deneme string";
printf("1:%s %s \n",metin, pchar);
char *pChar=metin;
printf("2:%s %s \n",metin, pchar);
metin[0] = 'D';
printf("3:%s %s \n",metin, pchar);
*pchar = 'Y';
printf("4:%s %s \n",metin, pchar);
```

Ekrandaki bu ilk halde işaretçi `pChar` diye tanımlanıp `pchar` diye kullanılmıştı ve 1. satırda tanımından önce kullanılıyordu; kodun sonraki halinde `pchar` yukarıda tanımlandı, 1. satır yorum satırı yapıldı ve `pchar=metin;` ataması kullanıldı (ekrandan, 02:05:00). Stringler `char metin[10]` gibi boyut verilerek ya da `char metin[]` diye saklanabilir; `char *str = "..."` biçimindeki saklama ise farklıdır. `pchar = metin;` satırından sonra `metin` ve `pchar` bellekteki aynı "deneme" stringini gösteren iki işaretçi gibidir. Hoca bunu çizdi: bellekte d, e, n, e, m, e karakterleri art arda durur, `metin` ilk hücreyi gösterir, sonradan oluşturulan `pchar` da aynı hücreyi gösterir. Bu bir sığ kopyalamadır.

Hoca bunu bir sınav sorusu gibi sundu: dört `printf` satırının ekran çıktısı ne olur?

- **1. satır:** `pchar` henüz hiçbir yere işaret etmiyor. `%s` içindeki çöp adrese gidip `'\0'` görene kadar yazmaya çalışır. İzin varsa bir şeyler görülür, yoksa işletim sistemi programı kapatır. Derste program bu satırda bir şey yazdıramadı. Hoca sınavda bu durumun "birinci parametre `deneme` yazar, ikinci parametre yüzünden belirsiz durum vardır, program kapanabilir, çalışma zamanı hatası olabilir" diye açıklanması gerektiğini söyledi. Derleme zamanında bir hata yoktur.
- **2. satır:** `deneme deneme`
- **3. satır:** `metin[0] = 'D'` ikisine de yansır: `Deneme Deneme`
- **4. satır:** Değişiklik `pchar` üzerinden yapılsa da ikisine yansır: `Yeneme Yeneme`

İlk satır yorum satırı yapıldıktan sonraki çıktılar `gcc` ile yeniden çalıştırılarak doğrulandı. Hoca insanların genelde `=` ile bir stringin aynısının başka bir yere kopyalandığını sandığını, oysa `=`'in bunu yapmadığını vurguladı. Birebir kopyalama için ayrı bir yol vardır (örneğin bir kişinin adını başka bir yere kopyalamak gibi); bu konu sonra işlenecektir.

### 10.1 Uzunluğu saymanın gereksiz ve doğru yolları

Kodun devamı (ekrandan, 02:05:00):

```c
v=strlen(metin);
while(metin[i]!='\0'){
    //u++; unnecassary
    i++;
}
u = 0;
while(*pChar!='\0'){
    pChar++;
    u++;
}
printf("%d %d %d",i,u,v);
```

`strlen(metin)` 6 verdi. Hoca en sık yapılan hatalardan birinin, `i` zaten uzunluğu tutarken ayrıca bir `u` sayacını da aynı döngüde artırmak olduğunu söyledi; döngü sonunda ikisi aynı değere ulaşır, bu gereksizdir. İkinci döngüde ise işaretçi kullanıldığı için `u` gereklidir: `pChar` adres olarak ilerler, uzunluk için kullanılamaz, uzunluğu `u` sayar. Üç değer de 6 çıkar.

### 10.2 Noktadan sonraki harfi büyütmek

Kodda bir `for` döngüsü stringin başından sonuna kadar `pchar`'ı birer birer ilerletiyordu. İçinde (ekrandan, 02:10:00):

```c
if(*pchar=='.'){
    pchar+=2;
    *pchar-=32;
}
```

Nokta görülünce işaretçi iki karakter ileri götürülür ve oradaki karakterden 32 çıkarılır, yani küçük harf büyük harfe çevrilir. Sonuç "SATIR38" etiketiyle yazdırıldı. <!-- BELİRSİZ: Bu döngünün başı ve üzerinde çalıştığı metnin noktalı hali karelerde görülemedi; yalnız if bloğu ve sonrası ekranda. -->

### 10.3 İşaretçiyle string dolaşmak

Kodun sonu (ekrandan, 02:10:00):

```c
printf("SATIR38:\n%s\n",metin);
for(i=0;i<strlen(str);i++){
    printf("%c",str[i]);
}
for(pchar=&str[0];*pchar!='\0';pchar++){
    printf("%c",*pchar);
}
printf("\n%s",str);
```

İkinci döngüde `pchar` artık yeni bir yeri, `str` stringinin başını gösterir ve `'\0'` görene kadar ilerletilir. Üç yazdırma da "deneme string" çıktısını verir (`gcc` ile doğrulandı).

Hoca aradan sonra `for(i=0;i<strlen(a);i++)` yazımına bir not ekledi: `for` döngüsü ilk atamayı bir kez yapar, ama koşulu her adımda yeniden kontrol eder. Koşulda `strlen` varsa fonksiyon her kontrolde yeniden çağrılır ve aynı stringin uzunluğu defalarca hesaplanır. Uzunluğu bir kez bir değişkene (`int N = strlen(a);`) almak, derleyici optimizasyonunun olmadığı durumlarda kodu hızlandırır.

## 11. Değiştirilemez Bellek ve Süreç Bellek Düzeni

Aradan sonra gelen bir soru, ekrana not olarak yazıldı ve cevaplandı (soru metni Örnek Sorular bölümünde). Cevap: string sabitleri (literal) ya da sabit diziler stack bölgesinde saklanmaz; değiştirilemez (immutable) olarak ayrı, sabit bir yerde tutulur. Bu yüzden onları değiştirmeye çalışmak hata verir. `char a[] = "deneme";` yazıldığında ise sabit stack segmente kopyalanır ve istenildiği gibi değiştirilebilir. Hoca `char *p = "deneme";` için başa normalde `const` yazılmasının daha doğru olacağını, çünkü bunun aslında bir sabit gibi davrandığını söyledi.

> **Ek bilgi (derste anlatılmadı):** String sabitinin değiştirilmeye çalışılması C standardında tanımsız davranıştır (undefined behavior). Yaygın derleyiciler sabitleri salt okunur bir bölüme (örneğin `.rodata`) koyar ve yazma denemesi segmentasyon hatasıyla sonuçlanır. `const char *p = "deneme";` yazılırsa aynı hata derleme sırasında yakalanır.

Bunu koddan görmek için şu program yazıldı (ekrandan, 02:25:00):

```c
#include <string.h>

int main(){
    int i;
    char *p = "deneme"; // immutable data segment
    char a[] = "deneme"; // stack segment
    int N = strlen(a);
    for(i=0;i<N;i++){
        printf("%c %c %p %p\n",a[i],p[i],&a[i],&p[i]);
    }
}
```

Hoca bunun yalnız okuma yaptığını, yazma yapılmadığı için sorun çıkmayacağını belirtti. Sonra `i`, `p` ve `a` değişkenlerinin kendi adresleri de yazdırıldı. Çıktıda `i`, `p` ve `a` stack'te birbirine yakın adreslerde çıktı; aradaki fark, `p` işaretçisinin 8 bayt yer kaplamasından kaynaklanıyordu. Hoca `p`'nin gösterdiği yerin bizi ilgilendirmediğini, ama `p`'nin de bir değişken olarak bellekte barınmaya hakkı olduğunu söyledi. `a`'nın adresi ile `a[0]`'ın (yani `'d'`'nin) adresi aynıydı, çünkü dizi adı ilk elemanın yerini gösterir. `p`'nin gösterdiği "deneme" karakterleri ise hiç benzemeyen, bambaşka bir adres aralığındaydı.

Bunun sebebi, program çalışınca ona ayrılan bellek uzayının kendi içinde parçalara bölünmesidir. Hoca "process memory layout" görselleri üzerinden bunu gösterdi (ekrandan, 02:30:00). Görseldeki düzen yukarıdan aşağı şöyleydi:

```text
Kernel space          (kullanıcı kodu okuyamaz/yazamaz; denerse segmentation fault)
Stack                 (aşağı doğru büyür)
Memory Mapping Segment (dinamik kütüphaneler, ör. libc)
Heap                  (yukarı doğru büyür)
BSS segment           (ilk değeri verilmemiş statik değişkenler, sıfırla dolar)
Data segment          (programcının ilk değer verdiği statik değişkenler)
Text segment          (programın ikili kodu)
```

Hoca data segmentinin statik ve global değişkenlerin bulunduğu yer olduğunu, sabit verilerin de bu tür değiştirilemez alanlarda durduğunu, adreslerin bu yüzden farklı çıktığını söyledi. Ayrıca programın bellek düzenini (stack ve heap'in nerede başlayıp bittiğini) komut satırında gösteren araçlar olduğunu, bunların genelde güvenlik açıklarını ve hataları test etmek için kullanıldığını ekledi.

> **Hocanın vurgusu:** Sabit bir string kullanılacaksa `char *p = "..."` biçimi uygundur; değiştirilecekse mutlaka `char a[] = "..."` biçimi kullanılmalıdır.

## 12. Sabit Boyutlu Dizinin Sınırları

Son konuya, dinamik bellek ayırmaya geçmeden önce hoca sıralama programındaki `#define MAX 100` çözümünün sorunlarını gösterdi.

- `N = 99` ya da `100` girilirse kayıp yok denecek kadar azdır.
- `N = 5` girilirse 100 elemanlık yer ayrılmış, 5'i kullanılmıştır; yer israf edilir.
- `N > MAX` girilirse dizinin dışına taşılır.

Bunu denemek için elemanları klavyeden okumak yerine rastgele dolduran bir fonksiyon yazıldı: `diziyeElemanDoldur(dizi, N)` her elemana `rand() % 1000` ile 0 ile 1000 arasında bir değer yazar (ekrandan, 02:40:00). Yazdırma fonksiyonuna elemanlar arasında virgül ve boşluk eklendi.

`N = 200` girildiğinde "at first" çıktısında ilk 100 eleman 0'dı (çünkü `{0}` ile sıfırlanmıştı), sonrası dizinin dışındaki çöp değerlerdi. Doldurmadan sonra `N` kadar üç basamaklı sayı geldi; sıralamadan sonra dizinin dışındaki yerler de karıştığı için değişik, kocaman sayılar görüldü ve program `return 0` ile bitmedi. Hoca bunu programın deterministik sonuç vermemesi diye açıkladı: programa ait olmayan, bilgisi olmayan yerler kullanılıyordu.

`N = 1000` girildiğinde program durdu: 100 elemanlık yer ayrılmışken fazladan 900 elemanlık hakkı olmayan yere erişiliyordu ve işletim sistemi bu ihlali fark edip programı sonlandırdı. "before" çıktısına bile gelinemedi. Ayrıca program çalışırken ihtiyaç 1000'den 2000'e çıksa sabit diziyi büyütmenin makul bir yolu yoktur.

Sonuç olarak kullanıcıdan alınan eleman sayısına göre dizi yönetmek normalde böyle yapılmaz: `N <= MAX` için yöntem biraz israfı göze alarak kullanılabilir, aksi halde sorundur. Çözüm belleğin stack bölgesi yerine heap bölgesini dinamik bellek ayırma ile kullanmaktır.

## 13. Dinamik Bellek Ayırma

### 13.1 Teori

Stack bölgesi adresleri yukarıdan aşağı doğru genişler. Heap bölgesi de üst üste koyma mantığıyla, ama yukarı doğru genişler. Heap'in güzelliği, stack'ten çok daha kapsamlı ve dinamik olması, istenildiği şekilde artıp azalabilecek biçimde bellekten yer alınabilmesidir. Buna dinamik bellek ayırma (dynamic memory allocation) denir. "Allocation" tahsis demektir ve hoca tahsisin izinle olan bir şey olduğunu vurguladı: kimse bir şeyi kendi kendine tahsis etmez (ekrandan, 02:45:00).

```text
Programım --- talep (demand/request) ---> İşletim sistemi (OS)
Programım <--- yanıt (response): OK ya da NOT AVAILABLE ---
```

Hoca isteğin kime yapılacağını sordu; cevap işletim sistemiydi. Çünkü ana belleğin yönetim hakkı işletim sistemindedir ve bellekte yalnız bizim programımız yoktur. Talep API'ler ve kütüphaneler aracılığıyla iletilir. Yanıt uygunsa istenen yer verilir, uygun değilse (örneğin istenen kadar yer yoksa) verilmez ve program kapatılır.

### 13.2 Dört fonksiyon

- **`malloc` (memory allocation):** "Bana şu kadar yer ayır" demektir. Parametre eleman sayısı değil, bayt sayısıdır. Bu yüzden `N * sizeof(int)`, `N * sizeof(double)` ya da kendi yapımız için `N * sizeof(my_data)` yazılır (ekrandan, 02:45:00). Yapı örneğin 20 baytlıksa `N` tane 20 baytlık yer istenmiş olur. `malloc` ayırdığı yeri çöp değerleriyle verir.
- **`calloc` (clear allocation):** `malloc`'un biraz özelleşmiş halidir. İki parametre alır: eleman sayısı ve bir elemanın boyutu (`calloc(N, sizeof(int))`). Toplam boyut `malloc(N*sizeof(int))` ile aynıdır.
- **`realloc` (reallocation):** İstenen yer yetmediğinde ya da fazla geldiğinde kullanılır. Daha önce ayrılmış yerin işaretçisi ve yeni boyut (bayt) verilir.
- **`free`:** Ayrılan yer iş bitince işletim sistemine geri verilmelidir; aksi halde program bellek hatalarıyla karşılaşır, bilgisayar bellek yetersizliğinden işlem yapamaz hale gelebilir. `free`'ye daha önce ayrılan yeri gösteren işaretçi verilir.

> **Ek bilgi (derste anlatılmadı):** Hoca `calloc`'u "clear allocation" diye tanıttı; `calloc` ayırdığı belleği sıfırlarla doldurur, `malloc` ise içeriği başlatmaz. `realloc` bloğu gerekirse yeni bir adrese taşıyabilir ve eski içeriği oraya kopyalar; bu yüzden dönüş değeri yeni adres olarak kullanılmalıdır.

Dizilerin yönetimi, elemana erişim ve kullanıcıdan veri okuma, dinamik dizilerde de normal dizilerdekiyle tamamen aynıdır. Tek fark istenen yerin belleğin heap bölgesinde olmasıdır.

### 13.3 Stack'teki dizi ile karşılaştırma

Önce `#include <stdlib.h> //for malloc, calloc.` eklendi; `malloc` ve `calloc` bu başlık dosyasındadır (ekrandan, 02:50:00). `main` içinde `int a[5]={1,2,3,4,5};` tanımlandı; bu dizinin boyutu program çalışırken değiştirilemez ve stack bölgesindedir.

Diziyi yazdırmak için hem sabit hem dinamik dizide kullanılacak bir fonksiyon yazıldı. Hoca elemanın değerini ve adresini farklı yazımlarla yan yana yazdırdı: değer için `p[i]` ve `*(p+i)`, adres için `p+i` ve `&p[i]`. Bunların hepsi aynı sonucu verir. Bir başka yol olarak `p` yazdırılıp sonra `p++` yapılabileceğini de söyledi. Fonksiyonun son hali (ekrandan, 02:55:00):

```c
void printArray(char *str, int *p, int n){
    int i;
    printf("Segment:%s\n",str);
    for(i=0;i<n;i++){
        /* her eleman için değer ve adres farklı yazımlarla yazdırıldı */
    }
}
```

<!-- BELİRSİZ: printArray döngüsünün içindeki printf satırının son hali karelerde görülemedi; 02:50:00 karesinde ilk hali printf("%d -- %p", p[i], p+i) idi. -->

`printArray("Stack segment", a, 5)` çağrısında değerler 1, 2, 3, 4, 5 ve adresler dörder dörder artan değerler olarak görüldü.

### 13.4 `malloc` ile dizi

Kod (ekrandan, 02:55:00):

```c
int main(){
    int a[5]={1,2,3,4,5};
    int N;
    int* dizi;
    printArray("Stack segment",a,5);
    printf("Enter N"); scanf("%d",&N);
    dizi = malloc(N*sizeof(int));
    if(dizi ==NULL){
        printf("Allocation Error!"); return -1;
    }
    else{
        printf("Allocation Successfull");
        /* printArray("Heap segment for malloc", dizi, N); */
    }
    /* free(dizi); */
    return 0;
}
```

`malloc` `void *` türünde bir değer döndürür. Hoca `void` (fonksiyonun dönüş değerinin olmaması) ile `void *`'ın farklı şeyler olduğunu, `void *`'ın cast ile her türe dönüştürülebilen bir işaretçi olduğunu hatırlattı. Dönen değer dizinin başlangıç adresidir ve bir `int *` değişkende tutulur. Hoca birçok öğrencinin bu noktada bağlantıyı kaybettiğini, ama `dizi`'nin sıradan bir `int` işaretçisinden hiçbir farkı olmadığını, `malloc`'un ayrı bir konu değil yalnız ek bir işlem olduğunu söyledi.

Ayırma başarısız olursa `NULL` döner; bu kontrol edilmeli ve hata mesajı verilmelidir.

> **Hocanın vurgusu:** Derleyici dönüşümü arka planda otomatik yapsa da `malloc`'un sonucunun dizinin türüne açıkça cast edilmesi beklenir: `dizi = (int*) malloc(N*sizeof(int));`

Çalıştırmada heap'ten alınan dizinin adresleri stack'teki `a` dizisinin adreslerinden bambaşka bir aralıktaydı ve elemanlarda çöp değerler vardı; adresler yine dörder dörder arttı. Hoca normalde bu iki bölgeden birinde adreslerin artarken diğerinde azalması beklenebileceğini, burada ikisinin de arttığını, bunun büyük olasılıkla Windows'un bellek yönetimiyle ilgili olduğunu söyledi. Dersin sonunda `free(dizi);` eklendi. 100 elemanlık bir istek yapıldığında işletim sistemi uygun başka bir adres aralığı verdi.

## 14. Diziyi Fonksiyonda Oluşturup Döndürmek

Hoca aynı işi `malloc`'u `main` içinde doğrudan çağırmak yerine bir fonksiyona taşıyarak yaptı (ekrandan, 03:05:00):

```c
#include <stdio.h>
#include <stdlib.h> //for malloc, calloc.
void printArray(char *str, int *p, int n);
int main(){
    int a[5]={1,2,3,4,5};
    int N;
    int* dizi;
    printArray("Stack segment",a,5);
    printf("Enter N"); scanf("%d",&N);
    dizi = createArray(N);

    free(dizi);
    return 0;
}
int* createArray(int N){
    int* dizi;
    dizi = (int*) malloc(N*sizeof(int));
    if(dizi == NULL){
        printf("Allocation Error!"); return -1;
    }
    else{
        printf("Allocation Successfull\n");
        return dizi;
    }
}
```

Fonksiyon bir `int *` döndürdüğü için dönüş türü `int*`'dır. Hoca öğrencilere sordu: `createArray` içindeki `i` gibi bir değişken nerede? Stack'te. `int *dizi` işaretçisi nerede? O da stack'te. Fonksiyon çalıştıktan sonra oluşan `N` elemanlı dizi nerede? Heap'te.

Heap'teki bloğun başlangıç adresi, stack'teki `dizi` değişkeninde tutulur ve `return` ile döndürülür. Fonksiyon bitince yerel `dizi` değişkeni yaşamaz; ama döndürülen adres değer kopyalamayla `main`'deki `dizi` değişkenine geçer. Heap'teki blok ise `free` edilene kadar yaşamaya devam eder ve artık `main`'deki işaretçiyle ona erişilir.

Hoca bunu stack'teki yerel bir diziyle karşılaştırdı: fonksiyon içinde `int D[100];` oluşturulsaydı bu dizi stack'te olurdu ve fonksiyon bitince yeri tamamen kaybolurdu. İçindeki değerler okunabilse de o yer artık programa ait değildir ve üzerine yazılabilir. Heap ise stack gibi çalışmaz: yine üst üste yığar ("heap" zaten yığın demektir), ama yığılan blok fonksiyon tamamlansa bile silinmez, ta ki `free` ile serbest bırakılana kadar. İşaretçi burada yalnız o bölgeye erişme kolaylığı sağlar.

> **Hocanın vurgusu:** Heap'te ayrılan yer, hangi fonksiyonda oluşturulmuş olursa olsun, `free` edilene kadar yaşar. Bu önemli bir bilgidir.

Kodun tamamlanması sırasında şu noktalar eklendi:

- `main` içinde `if(dizi != NULL)` kontrolü yapılır; dizi `NULL` değilse önce `printArray` çağrılır, iş bitince `free(dizi)` yapılır.
- İlk derlemede `createArray`'in prototipi olmadığı için hata alındı. Hoca işaretçi döndüren bir fonksiyonun prototipinin mutlaka yazılması gerektiğini söyledi.
- `printArray` üç parametre alır; çağrıda üçü de gönderilmelidir (`printArray("...", dizi, N)`).

`N = 15` ile çalıştırıldığında yer oluşturuldu, içindeki değerler yazdırıldı ve program sorunsuz kapandı.

> **Ders sonrası not:** Ekrandaki `createArray` kodu başarısızlık durumunda `return -1;` yapıyordu. Hoca `NULL` döndürmenin de olabileceğini söyledi; işaretçi döndüren bir fonksiyonda doğrusu `return NULL;`'dır, çünkü `main`'deki `if(dizi != NULL)` kontrolü ancak öyle anlamlı olur. Bu düzeltmeyle, `printArray` döngüsü değer ve adresleri yazacak biçimde doldurularak ve `main`'e `NULL` kontrolü eklenerek tam program `gcc -Wall` ile derlendi ve `N = 3` ile çalıştırıldı.

> **Hocanın vurgusu:** Sınavlarda sık sorulan bir kalıp: "N elemanlı `int` (ya da `float`) için yer açan bir fonksiyon yazınız." Fonksiyonun genel hali budur; `int` yerine `float` ya da kendi yapı türünüz yazılır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:17:57): `int dizi[15] = {0};` tanımlandıktan sonra `f3(dizi);` çağrılıyor. `f3` içinde `for(i=0;i<15;i++) dizi[i]=i;` yapılıyor. Çağrıdan sonra `main` içindeki dizide ne olur?

> **Çözüm (derste verildi):** Dizi adres ile aktarıldığı için orijinal dizi değişir: `0 1 2 ... 14`. Elemanlar 1'den değil 0'dan başlar, çünkü `i` 0'dan başlar.

**Soru 2** (derste sözlü, 00:34:10): `main` içinde tanımlanan `int N;` ve `int dizi[MAX];` belleğin stack bölgesinde mi, heap bölgesinde mi?

> **Çözüm (derste verildi):** İkisi de stack'tedir. Heap, dinamik bellek ayırma ile kullanılır.

**Soru 3** (derste sözlü, 01:05:07): Bubble sort kodunda iç döngü sınırını daraltan `j` değişkeni `for` döngüsünün içinde mi artırılmalıdır?

> **Çözüm (derste verildi):** Hayır. `j` her tur bittikten sonra, `for`'un dışında ve `do-while`'ın içinde artırılır. `for` içinde artırılırsa sınır tur bitmeden daralır ve dizi doğru sıralanmaz.

**Soru 4** (ekrandan, 02:00:00): Aşağıdaki kodda dört `printf` satırının ekran çıktısı ne olur?

```c
char metin[10]="deneme";
char *pchar;
printf("1:%s %s \n",metin, pchar);
pchar=metin;
printf("2:%s %s \n",metin, pchar);
metin[0] = 'D';
printf("3:%s %s \n",metin, pchar);
*pchar = 'Y';
printf("4:%s %s \n",metin, pchar);
```

> **Çözüm (derste verildi):** 1. satırda `metin` "deneme" yazar, ama `pchar` henüz bir yeri göstermediği için ikinci parametrenin sonucu belirsizdir; program çalışma zamanında çökebilir (derleme hatası yoktur). 2. satır `deneme deneme`, 3. satır `Deneme Deneme`, 4. satır `Yeneme Yeneme` olur; iki işaretçi aynı yeri gösterdiği için her değişiklik ikisine de yansır. (2-4. satırlar gcc ile doğrulandı.)

**Soru 5** (ekrandan, 02:45:00): `char *p = "deneme"; // immutable data segment` ve `char a[] = "deneme"; // stack segment` tanımlarından sonra `p[0] = 'D';` ataması neden hata veriyor da `a[0] = 'D';` vermiyor?

> **Çözüm (derste verildi):** `"deneme"` string sabiti değiştirilemez (immutable) bir veri bölgesinde tutulur; `p` yalnız orayı gösterir ve oraya yazmak çalışma zamanı hatasına yol açar. `a[]` ise sabitin stack'e kopyalanmış halidir ve değiştirilebilir. (gcc ile denendi: `p[0]='D';` satırı segmentasyon hatası verdi.)

**Soru 6** (derste sözlü, 03:01:51): `createArray` içinde tanımlanan döngü değişkeni ve `int *dizi` işaretçisi nerede tutulur? Fonksiyonun ayırdığı `N` elemanlı dizi nerededir?

> **Çözüm (derste verildi):** Yerel değişkenler ve işaretçi stack'tedir; `malloc` ile ayrılan dizi heap'tedir. Fonksiyon bitince yerel işaretçi yok olur, ama döndürülen adres sayesinde heap'teki diziye `free` edilene kadar erişilebilir.

**Soru 7** (derste sözlü, 03:07:01): N elemanlı bir `int` dizisi için heap'te yer açan ve adresini döndüren bir fonksiyon yazınız.

> **Çözüm (derste verildi, `NULL` dönüşüyle düzeltilmiş hali):**
>
> ```c
> int* createArray(int N){
>     int* dizi;
>     dizi = (int*) malloc(N*sizeof(int));
>     if(dizi == NULL){
>         printf("Allocation Error!");
>         return NULL;
>     }
>     printf("Allocation Successfull\n");
>     return dizi;
> }
> ```
>
> `float` için `int` yerine `float` yazılır. Çağıran taraf dönen değeri `NULL` için kontrol etmeli ve iş bitince `free` yapmalıdır.

## Dersin Toparlaması

Bu derste önce değer ve adres ile parametre aktarımı tekrar edildi ve dizilerin fonksiyonlara otomatik olarak adres ile, yani sığ kopyalama ile aktarıldığı gösterildi. Dizi ve işaretçi gösterimlerinin (`d[i]`, `*(d+i)`, `&d[i]`, `d+i`) eşdeğerliği, kullanıcıdan dizi okuyan, yazdıran ve sıralayan bir program üzerinde pekiştirildi. Selection sort ile bubble sort karşılaştırıldı; bubble sort `do-while` ve `swap` bayrağıyla, her turda daralan `N-1-j` sınırıyla kodlandı ve adım sayıları ölçüldü.

İkinci bölümde stringlerin `'\0'` ile biten karakter dizileri olduğu, uzunluğun nasıl hesaplandığı, karakterlerin ASCII değerleriyle nasıl dönüştürüldüğü görüldü. String sabitlerinin değiştirilemez bir bölgede tutulduğu, `=` operatörünün string kopyalamadığı ve iki işaretçinin aynı stringi gösterebildiği örneklerle anlatıldı. Son olarak sabit boyutlu dizilerin israf ve taşma sorunları gösterilerek dinamik bellek ayırmaya geçildi: `malloc`, `calloc`, `realloc` ve `free` tanıtıldı, heap'te dizi oluşturan ve adresini döndüren bir fonksiyon yazıldı. Hoca dinamik bellek konusunun diğer kısımlarının ve string kopyalamanın sonraki derste ele alınacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
