# Ders 8 Genişletilmiş Notu: Yığıt Uygulamaları, Yığıt İşlemlerinin C ile Gerçeklenmesi ve Infix-Postfix Dönüşümü

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Yığıt Kullanımına Örnek: Editörde Geri Alma
- 2. Derleyicide Parantez Denetimi
- 3. Yığıt İşlemlerinin C ile Gerçeklenmesi
- 4. Aritmetik İfade Gösterimleri: Infix, Prefix, Postfix
- 5. İşlem Önceliği ve Infix'ten Postfix'e Dönüşüm
- 6. Postfix İfadenin Operand Yığıtı ile Hesaplanması
- 7. Eksik Kalan Durum: Parantezler
- Örnek Sorular
- Dersin Toparlaması

## 1. Yığıt Kullanımına Örnek: Editörde Geri Alma

Ders, bir önceki derste başlanan yığıt (stack) konusunun devamıdır. Yığıtın son giren ilk çıkar (Last In First Out, LIFO) mantığıyla çalıştığı hatırlatıldıktan sonra ilk kullanım örneği olarak metin editörlerindeki geri alma (undo) özelliği anlatıldı.

Bir editörde "The weather is very beautiful" cümlesinin yazıldığını düşünelim. Yazar aslında "partly cloudy" yazmak istemiş olsun ve önce "beautiful" kelimesini, ardından "very" kelimesini silsin. Her silme işleminde silinen kelime yığıta konur: önce "beautiful", sonra "very" push edilir. Yazar fikrini değiştirip geri almak isterse ilk undo, yığıtın tepesindeki "very" kelimesini geri getirir ve ekranda "The weather is very" görünür. İkinci undo "beautiful" kelimesini getirir ve cümle "The weather is very beautiful" hâline döner.

Hızlı yazarken sık kullanılan undo/redo özelliğinde yapılan değişiklikler yığıtta saklanır. Böylece en son yapılan değişiklik ilk önce geri alınır; daha eski değişikliklere dönmek için yığıtın altına doğru inilir.

## 2. Derleyicide Parantez Denetimi

İkinci kullanım örneği, derleyicilerin bir ifadedeki parantezlerin doğru yerleştirilip yerleştirilmediğini denetlemesidir (ekrandan, 00:15:00; tahtadaki başlık "Stack Usage in Compilers").

### 2.1 Örnek ifadeler

Tahtaya beş ifade yazıldı. İlk dördü sözdizimi hatası (syntax error) içerir, beşincisi doğrudur:

- 1: `(a+b(` hatalı <!-- BELİRSİZ: Karede bu ifadenin başında bir işaret daha var (`-(a+b(` gibi okunuyor); ilk karakter tam seçilemedi. Yığıt çiziminde iki `(` görünüyor. -->
- 2: `)a+b(` hatalı
- 3: `a*(b+c(` hatalı
- 4: `a)*(b+c(` hatalı
- 5: `((a+b)*c)` doğru

### 2.2 Yığıtla denetim

Hoca bu denetimin yığıtla nasıl yapılacağını öğrencilere sordu. Bir öğrenci biri semboller, biri operatörler için iki yığıt tutmayı önerdi; hoca bu denetimde operatör ve operandlarla hiç ilgilenilmediğini, yalnız parantezlere bakıldığını, öğrencinin önerisinin dersin ilerleyen kısmındaki konuya (ifade hesaplama) denk geldiğini söyledi.

Kural şöyledir:

- Her açma parantezi `(` görüldüğünde push yapılır.
- Her kapama parantezi `)` görüldüğünde pop yapılır.
- Kapama parantezi geldiğinde yığıt boşsa, pop edilecek bir açma parantezi olmadığı için hemen hata verilir.
- İfadenin tamamı tarandığında yığıt boşsa (stack empty) her parantezin karşılığı vardır ve sözdizimi doğrudur (syntax correct).
- İfade bittiğinde yığıt boş değilse karşılığı olmayan açma parantezi vardır; hata verilir.

Örneklerin izlenmesi:

- **1. örnek:** İki açma parantezi push edilir. Hiç kapama parantezi gelmez. İfade bitince yığıt doludur; açma parantezlerinin karşılığı kullanılmamıştır, bu yüzden hata.
- **2. örnek:** Bir öğrenci doğru cevabı verdi: ilk karakter kapama parantezidir; yığıt boş olduğu için pop yapılamaz ve ilk karakterde doğrudan hata verilir.
- **3. örnek:** `(` push, `(` push, `)` pop. Yığıtta bir `(` kalır ama ifadenin sonuna gelinmiştir. Yığıt boş olmadığı için hata.
- **5. örnek:** İki açma parantezi push edilir. İlk kapama parantezinde biri pop edilir, bir tane kalır. İkinci kapama parantezinde o da pop edilir. Sonda yığıt boştur; ifade doğrudur.

Bu fonksiyon yalnız aç ve kapa parantezlerin doğru sayıda ve sırada olup olmadığına bakar. C'de kod yazarken bir parantez unutulduğunda derleyicinin "missing parenthesis" türünden bir hata vermesi bu tür bir denetimin sonucudur. Programlama dillerinde birden fazla parantez tipi vardır; burada tek tip konuşuldu, ama daha karmaşık durumlar da aynı yığıt yapısıyla denetlenebilir. Hoca, bu iş için yığıt kullanmanın zorunlu olmadığını ama yığıt kullanımına çok uygun bir örnek olduğunu belirtti.

> **Ek bilgi (derste anlatılmadı):** Birden fazla parantez tipinde (`()`, `[]`, `{}`) yaygın yöntem, açma parantezinin kendisini push etmek ve kapama parantezinde pop edilen açma parantezinin aynı tipte olup olmadığını da kontrol etmektir. Tip uyuşmazsa (örneğin `(]`) ifade hatalıdır.

## 3. Yığıt İşlemlerinin C ile Gerçeklenmesi

Önceki derste başlığı atılan yığıt işlemleri (stack operations) bu derste C koduna döküldü. Kod tahtada öğrencilere sorularak adım adım yazıldı (ekrandan, 00:25:00, 00:30:00, 00:35:00, 00:40:00).

### 3.1 Yığıt yapısı

```c
#define MAX 10

typedef struct {
    int item[MAX];
    int top;
} STACK;
```

Elemanları saklamak için bir dizi (`item`) yeterli değildir; yığıtta her an farklı bir noktada bulunulur ve bu noktanın da saklanması gerekir. Hoca bunu sorduğunda bir öğrenci "uzunluk bilgisi", bir başkası "indis" dedi; hoca Assembly'de görülen base pointer, stack pointer ve data segment pointer'ı hatırlatarak bunun bir yığıt işaretçisi olduğunu, burada `top` olarak adlandırıldığını söyledi. Bu yapı `STACK` diye adlandırıldı.

### 3.2 Başlatma: initStack

```c
void initStack(STACK *s) {
    s->top = 0;
}
```

Bir öğrenci `malloc` ile yer ayırmak gerektiğini düşündü. Hoca, dizinin yapı içinde sabit boyutla tanımlandığını, ayrıca yer ayırmaya gerek olmadığını söyledi. Yığıt ilk başlatıldığında içi boştur ve `top` sıfırıncı konumu gösterir; yapılacak tek iş `top`'a 0 atamaktır.

### 3.3 Boş ve dolu kontrolü

```c
int isEmpty(STACK *s) {
    if (s->top == 0)
        return 1;
    else
        return 0;
}

int isFull(STACK *s) {
    if (s->top == MAX)
        return 1;
    else
        return 0;
}
```

`top` sıfır ise yığıt boştur; değilse içinde en az bir eleman vardır. `top` `MAX`'a eşitse yığıt doludur ve fonksiyon 1 döndürür.

**Soru:** `isFull` içinde `top == MAX` yerine `top == MAX-1` mi kontrol edilmeli?
**Cevap:** Bu tamamen gerçeklemeye bağlıdır. Burada `top` 0'dan başlatıldığı ve push'ta önce eleman yerleştirilip sonra `top` artırıldığı için `MAX` kontrol edilir. `top`'u başlangıçta -1 yapan ve boşluğu `top == -1` ile kontrol eden gerçeklemeler de vardır. Yeter ki yığıt tutarlı biçimde yapılandırılsın.

**Soru:** Diziyle çalışırken dizi indisi 0'dan başladığı için -1'den başlamak daha mantıklı olmaz mı?
**Cevap:** Bu yalnız gerçekleme farkıdır. 0'dan başlayan sürümde önce eleman yerleştirilir, sonra işaretçi ilerletilir; -1'den başlayan sürümde önce işaretçi ilerletilir, sonra eleman yerleştirilir. İki gerçeklemenin birbirine üstünlüğü yoktur.

### 3.4 push

```c
int push(int x, STACK *s) {
    if (isFull(s))
        return 0;
    else {
        s->item[s->top++] = x;
        return 1;
    }
}
```

`push` iki parametre alır: eklenecek eleman ve yığıtın adresi. Yığıtın adresi gönderilir ki fonksiyona yalnız adres kopyalansın. İlk iş yığıtın dolu olup olmadığını `isFull` ile kontrol etmektir; doluysa 0 döndürülür.

Dolu değilse ne yapılacağı sorulduğunda bir öğrenci "önce `top`'u artırıp sonra elemanı yerleştiririz" dedi. Hoca bu gerçeklemede tersinin doğru olduğunu açıkladı: `top` şu anda boş olan sıfırıncı konumu gösterdiği için önce eleman `item[top]`'a yazılır, sonra `top` artırılır. Öğrencinin söylediği sıra, `top`'un -1 ile başlatıldığı gerçeklemeye uyar.

Tahtada önce iki satırlık sürüm (`s->item[s->top] = x;` ardından `s->top++;`) düşünüldü, sonra bu tek ifadeye indirildi: `s->item[s->top++] = x;`. Sonek artırma (`top++`) önce `top`'un gösterdiği yere `x`'i yerleştirir, sonra `top`'un değerini bir artırır. <!-- BELİRSİZ: push gövdesi karelerde görünmüyor (00:30:00 karesinde yalnız `if (isFull(s))` satırı var); gövde altyazıdan kuruldu. -->

**Soru:** Tek ifadeyle yazmak karmaşıklık açısından bir şey değiştirir mi? Yine iki işlem yapılıyor.
**Cevap:** Karmaşıklık değişmez; iki yazımda da `top` artırılır ve `item` dizisinin bir gözüne erişilir. Tek farkı, kısa yazımda `top`'un değerine bir kez erişilmesidir; iki ifadeli yazımda hem artırma hem dizi erişimi için `top`'a ayrı ayrı erişilir. Bu çok büyük bir fark yaratmaz ama gömülü sistemlerde ya da kaynağı kısıtlı ortamlarda işe yarayabilir.

### 3.5 pop

```c
int pop(STACK *s, int *x) {
    if (isEmpty(s))
        return 0;
    else {
        --s->top;
        *x = s->item[s->top];
        return 1;
    }
}
```

Normalde pop'a eleman gönderilmez; ancak alınan değer bellekte başka bir değişkene atanmak istendiği için o değişkenin adresi (`int *x`) gönderilir. Pop yapabilmek için yığıtta eleman olması gerekir; bu yüzden önce `isEmpty` ile kontrol edilir, boşsa 0 döndürülür.

Boş değilse bir öğrenci doğru cevabı verdi: önce `top` azaltılır, sonra eleman okunur. Yığıta bir eleman konduğunda `top` onun bir üstündeki boş konumu gösterir; en üstteki elemana ulaşmak için önce `top` bir aşağı çekilir, ardından `item[top]` değeri `*x`'e yazılır ve 1 döndürülür.

Burada da kısaltma yapılabilir: önek azaltma doğrudan indisin içine konur, `*x = s->item[--s->top];`. Önce `top` bir azaltılır, sonra bu değer indis olarak kullanılır ve yığıtın en üstündeki değer `x`'in adresine yazılır.

**Soru:** Pop'ta değer yığıttan tamamen çıkarılmalı değil mi? Burada değer yalnız `x`'e kopyalanıyor ve dizide yer kaplamaya devam ediyor; `free` gerekmez mi?
**Cevap:** Burada dizi statik olarak `MAX = 10` boyutunda tanımlandı, eleman orada kalır; yalnız `top`'un yeri değişir. Gerçek kullanımlarda genellikle eleman eklendikçe yığıt büyütülür, eleman çıkarıldıkça C'de `realloc` ile boyutu küçültülür. Aynı şey bağlı liste ile de yapılabilir; o zaman çıkarılan eleman boşuna yer kaplamaz ve bellek yönetimi de yapılmış olur. Bu derste bu yapılmadı, ama öğrencinin gözlemi doğrudur.

### 3.6 peek (top)

```c
int peek(STACK *s, int *x) {
    int adr;
    if (isEmpty(s))
        return 0;
    else {
        adr = s->top - 1;
        *x = s->item[adr];
        return 1;
    }
}
```

Zaman zaman `top` diye de adlandırılan `peek` fonksiyonu yazılırken önce pop'taki gibi `top` azaltılıp değer okundu. Hoca bunun doğru olup olmadığını sordu. Bir öğrenci değeri kaybetmemek için `top`'un yeniden artırılması gerektiğini söyledi. Hoca bunun bir çözüm olduğunu, alternatif olarak geçici bir değişken (`adr`, `tmp` gibi) tanımlanıp ona `s->top - 1` atanabileceğini gösterdi. Böylece `top`'un gösterdiği yer kaybedilmez ama en üstteki elemanın değeri de okunur. Tahtadaki son sürüm geçici değişkenli olandır (ekrandan, 00:40:00).

**Soru:** Bu `peek` fonksiyonunun amacı nedir?
**Cevap:** Bazen yığıtın en üstündeki elemanın yalnız değerine ihtiyaç duyulur. Pop yapılırsa eleman dışarı çıkar ve o değer bir daha kullanılamaz, bir alttaki elemana geçilir. `peek` yığıttaki elemanı kaybetmeden en üstteki değeri verir ve yığıtı değiştirmez.

**Soru:** İstenen zaten o değer; neden `return x` değil de `return 1` yazıldı?
**Cevap:** Bu fonksiyonların hepsinde dönüş değeri, fonksiyonun işini yapıp yapamadığını gösterir. Pop 0 döndürüyorsa pop yapılamamış, 1 döndürüyorsa yapılmıştır; peek için de aynısı geçerlidir (eleman yoksa işini yapamamıştır). Bu bilgiyi alabilmek için 0 ve 1 döndürülür, okunan değer ise adresi gönderilen değişkene yazılır. Böyle bir kaygı olmasaydı bulunan değer doğrudan döndürülebilirdi.

**Soru:** Neden doğrudan `s->item[s->top]` okunmuyor da bir eksiği alınıyor?
**Cevap:** Yığıtta iki eleman varsa `top` ikinci elemanın değil onun üstündeki boş konumun indisini gösterir. Bu yüzden bir aşağıya bakmak gerekir; `top`'u aşağı çekersek yerini kaybederiz, bu nedenle yeni bir değişken kullanılır. Diğer gerçeklemede (`top` -1'den başlıyorsa) `top` doğrudan en üstteki elemanı gösterir ve öğrencinin dediği gibi `s->item[s->top]` okunabilir.

Hoca bu fonksiyonların, `top`'un 0 ya da -1'den başlatılmasına göre küçük farklarla her yerde görülen standart yığıt fonksiyonları olduğunu söyledi.

> **Ders sonrası not:** Fonksiyonlar tahtada parça parça yazıldı, derste derlenmedi. Ajan bu kodu kısa bir `main` ile `gcc -Wall` altında derleyip çalıştırdı: 10 push başarılı oldu, 11. push 0 döndürdü; `peek` en üstteki 9'u okudu ve `top` 10'da kaldı; ardından `pop` 9'u verdi ve `top` 9 oldu.

## 4. Aritmetik İfade Gösterimleri: Infix, Prefix, Postfix

Yeni sayfada "Arithmetic Expression Evaluation" başlığıyla derleyici tarafındaki bir başka sık iş ele alındı (ekrandan, 00:50:00). İnsan bir aritmetik ifadeye bakıp işlem önceliğini kendiliğinden ayırt edebilir, ama bilgisayarın bunun için bir algoritmaya ve bir gösterime ihtiyacı vardır. Tahtadaki örnek `(3+5)*2/3+7` ve `a+b*c` idi. `a+b*c` yazıldığında parantez yoksa önce `a+b` değil, önceliği yüksek olan `b*c` yapılır, çıkan sonuç `a` ile toplanır.

Aritmetik ifadeler için üç gösterim vardır:

- **Infix:** Bildiğimiz gösterim; operatör iki operandın arasındadır: `A+B`.
- **Prefix:** Operatör operandlardan önce gelir: `+AB`.
- **Postfix:** Operatör operandlardan sonra gelir: `AB+`.

Derste bir öğrenci "suffix" terimini de sordu; hoca İngilizcede "ek" anlamına geldiğini, bilgisayar bilimlerindeki kullanımını o an hatırlayamadığını, bakıp söyleyeceğini belirtti.

### 4.1 Dönüşüm örnekleri (ekrandan, 00:55:00)

`A+B*C` ifadesinde önce `B` ile `C` çarpılır, bu yüzden prefix'te `B` ve `C`'den önce çarpma işareti gelir (`*BC`). Sonra bu sonuç `A`'ya eklenecektir; `A` ve toplama işareti öne yazılır: `+A*BC`. Postfix'te tersine işlemler sona eklenir: önce `ABC` ve çarpı, sonra artı: `ABC*+`.

`A+B*C+D` ifadesi öğrencilere soruldu. Bir öğrencinin ilk prefix denemesi tam olmadı. Hoca adım adım gitti: ilk yapılacak işlem `B*C`'dir (`*BC`); buna `A` eklenir (`+A*BC`); sonra sonuca `D` eklenir ve başa bir artı daha konur: `++A*BCD`. Postfix için bir öğrenci önce `BC*`, sonra sağa artı ve sola `A` (`ABC*+`) önerdi; son adımda `D` ve artının ikisi de sağa yazılmalıdır: `ABC*+D+`.

Hoca burada temel bir kuralı vurguladı: eşit öncelikli işlemler (toplama-çıkarma ya da çarpma-bölme) yapılıyorsa soldan sağa gidilir. Bu yüzden `B*C`'nin sonucu önce `A` ile, oradan çıkan sonuç da `D` ile toplanır.

## 5. İşlem Önceliği ve Infix'ten Postfix'e Dönüşüm

### 5.1 İşlem önceliği

Tahtada "Precedence of Arithmetic Operations" başlığı altında öncelik sırası yazıldı (ekrandan, 00:55:00):

```text
(        en yüksek
*  /
+  -     en düşük
```

Parantez en üsttedir, ardından çarpma ve bölme, en altta toplama ve çıkarma gelir; öncelik yukarı doğru artar.

### 5.2 Örnek ifade ve işlem sırası

Örnek infix ifade `a+b*c-d/e*f` oldu. Postfix, prefix'e göre daha çok tercih edilir; derleyiciler genelde infix ifadeyi postfix'e dönüştürüp hesaplar. Önce işlem sırası belirlendi (ekrandan, 01:00:00):

1. `b*c`
2. Sonucun `a` ile toplanması
3. `d/e`
4. Sonucun `f` ile çarpılması
5. İki taraftan gelen sonuçların birbirinden çıkarılması

Bu ifadenin postfix karşılığı tahtaya yazıldı: `abc*+de/f*-`.

### 5.3 Operatör yığıtı ile dönüşüm

Dönüşümde operatörler için bir yığıt (operator stack) kullanılır; ifade soldan sağa sırayla okunur. Bir öğrenci önce en son yapılacak işlemi (eksi) push etmeyi önerdi; hoca ifadenin soldan sağa okunduğunu, eksiye henüz gelinmediğini, önce artının görüleceğini hatırlattı.

Adımlar (ekrandan, 01:00:00 ve 01:15:00; çıktı altına 1-11 numaralı sıra yazılmıştı):

- `a` operanddır, doğrudan çıktıya yazılır (1).
- `+` push edilir.
- `b` çıktıya yazılır (2).
- `*` gelir; önceliği tepedeki `+`'dan yüksek olduğu için push edilir.
- `c` çıktıya yazılır (3).
- `-` gelir. Bir öğrenci, işlem önceliği nedeniyle çarpının üstüne eksinin konamayacağını, çıkarılması gerektiğini söyledi. Yeni gelen operatörün önceliği tepedeki `*`'dan düşük olduğu için `*` pop edilir ve çıktıya yazılır (4).
- Tepede şimdi `+` vardır. Artı mı çıkarılmalı, eksi mi üstüne konmalı? Bir öğrenci önce birbirlerine üstünlükleri olmadığı için üstüne konabileceğini söyledi. Hoca hangisinin önce yapılması gerektiğini sordu: önce artı, sonra eksi. Eksi artının üstüne konursa bu sıra korunamaz. Bu yüzden kurala ek yapılır: pop sırasında tepedeki operatörün önceliği gelen operatöre **eşit** olduğunda da pop'a devam edilir. `+` pop edilip çıktıya yazılır (5). Yığıt boşalır ve `-` push edilir.
- `d` çıktıya yazılır (6).
- `/` gelir; önceliği `-`'den yüksek olduğu için push edilir.
- `e` çıktıya yazılır (7).
- `*` gelir. Bir öğrenci önce E ile F çarpılıp sonra D'ye bölüneceğini düşünerek push denmesi gerektiğini söyledi; hoca bunun yanlış olduğunu belirtti. Başka bir öğrenci doğru cevabı verdi: aynı öncelikte soldaki işlem önce yapılır. `*` ile `/` eşit öncelikli olduğu için `/` pop edilip çıktıya yazılır (8). Sonra tepede `-` kalır; `*`'ın önceliği ondan yüksek olduğu için `*` push edilir.
- `f` çıktıya yazılır (9).
- İfade bitti. Yığıtta kalanlar sırayla pop edilir: önce `*` (10), sonra `-` (11).

```text
Okunan  Yığıt (alt→üst)  Çıktı
a       -                a
+       +                a
b       +                ab
*       + *              ab
c       + *              abc
-       -                abc*+
d       -                abc*+d
/       - /              abc*+d
e       - /              abc*+de
*       - *              abc*+de/
f       - *              abc*+de/f
son     (boş)            abc*+de/f*-
```

Sonuç `abc*+de/f*-` olur. Hoca bu şekilde push ve pop işlemlerini ve öncelik bilgisini bir kurala dönüştürerek infix'i postfix'e çeviren programın sözel olarak ifade edildiğini, bundan sonrasının yalnız akış diyagramı çizmek ya da kodu yazmak olduğunu söyledi.

> **Ek bilgi (derste anlatılmadı):** Derste sözel olarak kurulan bu kural, literatürde Dijkstra'nın "shunting-yard" (manevra sahası) algoritması olarak bilinen yöntemin parantezsiz hâlidir. Bu kural sol birleşmeli operatörler için geçerlidir; üs alma gibi sağ birleşmeli operatörlerde eşit öncelikte pop yapılmaz.

> **Ders sonrası not:** Ajan dönüşüm kuralını python ile uyguladı; `a+b*c` için `abc*+`, `a+b*c+d` için `abc*+d+`, `a+b*c-d/e*f` için `abc*+de/f*-` sonuçları tahtadakilerle aynıdır.

## 6. Postfix İfadenin Operand Yığıtı ile Hesaplanması

Postfix'e dönüştükten sonra ne yapılacağı ele alındı. Değişkenlere değer verildi (ekrandan, 01:10:00):

$$a=7,\quad b=2,\quad c=4,\quad d=6,\quad e=3,\quad f=5$$

`abc*+de/f*-` ifadesinde değişkenlerin yerine değerler konunca `724*+63/5*-` elde edilir. (Hoca yazarken `f`'yi bir an unuttu, sonra düzeltti.) Önceki aşamada operatörler için yığıt kullanılmıştı; şimdi sayılarla çalışıldığı için operand yığıtı (operand stack) kullanılır.

Kural şöyledir:

- Sayı görüldüğünde push edilir.
- Operatör görüldüğünde işlem için iki operand gerekir; yığıttan iki sayı pop edilir, işlem yapılır ve sonuç yeniden push edilir.
- Yığıttan ilk çekilen eleman işlemin ikinci (sağ) operandı, ikinci çekilen eleman işlemin birinci (sol) operandıdır.

Adım adım çözüm:

- 7, 2 ve 4 sırayla push edilir. Yığıt (alttan üste): 7, 2, 4.
- `*` gelir: önce 4, sonra 2 pop edilir. İş 1: $2 \times 4 = 8$. 8 push edilir. Yığıt: 7, 8.
- `+` gelir: 8 ve 7 pop edilir. İş 2: $7 + 8 = 15$. 15 push edilir. Yığıt: 15.
- 6 ve 3 push edilir. Yığıt: 15, 6, 3.
- `/` gelir. Burada kritik nokta operand sırasıdır: önce çekilen 3 ilk yazılırsa $3/6$ olur, bu doğru değildir. İlk çekilen 3 ikinci sıraya, ikinci çekilen 6 başa yazılır. İş 3: $6 / 3 = 2$. 2 push edilir. Yığıt: 15, 2.
- 5 push edilir. Yığıt: 15, 2, 5.
- `*` gelir: 5 ve 2 pop edilir. İş 4: $2 \times 5 = 10$. 10 push edilir. Yığıt: 15, 10.
- `-` gelir: 10 ve 15 pop edilir; ikinci çekilen 15 başa, ilk çekilen 10 ikinci sıraya yazılır. İş 5: $15 - 10 = 5$. Yığıt boşalır, sonuç 5'tir.

Kontrol: $7 + 2\cdot 4 - (6/3)\cdot 5 = 7 + 8 - 10 = 5$ (ajan python ile doğruladı).

Hoca dersin sonunda bu işin derleyicide aslında iki ayrı aşamada değil tek bir işlemde yapıldığını gösteren bir örneğin bir sonraki derste çözüleceğini söyledi.

> **Hocanın vurgusu:** Bu notasyonları öğrenmek ve bu konuda bilgi sahibi olmak önemlidir; birkaç kez tekrar edilince oturur.

## 7. Eksik Kalan Durum: Parantezler

Hoca son olarak yapılan örnekte neyin dikkate alınmadığını sordu. Öğrenciler operatör yığıtı, boşluk kontrolü ve hata yönetimi, taşma (overflow) durumları gibi cevaplar verdi. Hoca operatör yığıtının ilk aşamada zaten kullanıldığını, aradığı cevabın daha basit olduğunu söyledi: örnekte parantez yoktu.

Dersin başında parantez denetimi yapılmış olsa da infix-postfix dönüşümünde açma ve kapama parantezlerinin algoritmik olarak nasıl ele alınacağı konuşulmadı. Yöntem parantezsiz ifadelerde doğru çalışır; parantez olduğunda küçük bir düzenleme gerekir. Hoca bunu öğrencilerin bir sonraki derse kadar düşünmesine bıraktı.

> **Ek bilgi (derste anlatılmadı):** Yaygın düzenleme şöyledir: açma parantezi her zaman push edilir; kapama parantezi gelince açma parantezine kadar olan operatörler pop edilip çıktıya yazılır, açma parantezi de atılır. Yığıtta açma parantezi tepedeyken gelen operatör push edilir, yani parantez yığıt içinde bir sınır görevi görür.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Aşağıdaki ifadelerin parantez kullanımını yığıtla denetleyin: (1) `(a+b(` (2) `)a+b(` (3) `a*(b+c(` (4) `a)*(b+c(` (5) `((a+b)*c)` <!-- BELİRSİZ: 1. ifadenin başındaki karakter karede tam okunamadı. -->

> **Çözüm (derste verildi):** `(` için push, `)` için pop. (1) Yığıtta açma parantezleri kalır → hata. (2) İlk karakter `)`, boş yığıttan pop yapılamaz → hata. (3) İki push, bir pop; sonda bir `(` kalır → hata. (4) İkinci karakter `)` gelir, yığıt boştur → hata (derste ayrıca izlenmedi, ara adım eklendi). (5) İki push, iki pop; sonda yığıt boş → doğru.

**Soru 2** (ekrandan, 00:40:00): Tahtada ilk yazılan `peek` gövdesinde `top` azaltılıp `*x = s->item[s->top]` okunuyordu. Bu doğru mudur, ne değiştirilmelidir?

> **Çözüm (derste verildi):** Doğru değildir; `top` azaltılınca yığıtın tepesi kaybedilir ve fonksiyon pop gibi davranır. Ya okumadan sonra `top` yeniden artırılır ya da geçici bir değişkene `adr = s->top - 1` atanıp `*x = s->item[adr]` okunur.

**Soru 3** (derste sözlü, 00:35:07): `pop` fonksiyonundaki `--s->top; *x = s->item[s->top];` satırları kısaltılabilir mi?

> **Çözüm (derste verildi):** Evet: `*x = s->item[--s->top];`. Önek azaltma önce `top`'u bir azaltır, sonra yeni değer indis olarak kullanılır.

**Soru 4** (ekrandan, 00:55:00): `A+B*C+D` ifadesinin prefix ve postfix karşılıklarını yazın.

> **Çözüm (derste verildi):** Prefix `++A*BCD`, postfix `ABC*+D+`.

**Soru 5** (ekrandan, 01:00:00): `a+b*c-d/e*f` ifadesini operatör yığıtı kullanarak postfix'e çevirin.

> **Çözüm (derste verildi):** `abc*+de/f*-` (adımlar Bölüm 5.3'teki tabloda).

**Soru 6** (ekrandan, 01:10:00): $a=7, b=2, c=4, d=6, e=3, f=5$ için `abc*+de/f*-` ifadesini operand yığıtıyla hesaplayın.

> **Çözüm (derste verildi):** `724*+63/5*-` → $2\cdot4=8$, $7+8=15$, $6/3=2$, $2\cdot5=10$, $15-10=5$. Sonuç 5.

**Soru 7** (derste sözlü, 01:13:15): Yapılan infix-postfix dönüşüm algoritmasında dikkate alınmayan durum nedir?

> **Çözüm (derste verildi):** Parantezler. Örnekte parantez yoktu; parantezli ifadeler için algoritmada ek düzenleme gerekir (düzenlemenin kendisi derste verilmedi; yaygın yöntem Bölüm 7'deki ek bilgi bloğundadır).

## Dersin Toparlaması

Bu derste yığıtın iki kullanım alanı (editörde geri alma ve derleyicide parantez denetimi) gösterildi, ardından dizi tabanlı bir yığıtın `initStack`, `isEmpty`, `isFull`, `push`, `pop` ve `peek` fonksiyonları C ile yazıldı. `top`'un 0 ya da -1'den başlatılmasının yalnız bir gerçekleme tercihi olduğu, fonksiyonların dönüş değerinin işlemin başarısını gösterdiği ve `peek`'in yığıtı değiştirmeden tepedeki değeri okuduğu üzerinde duruldu.

Dersin ikinci yarısında aritmetik ifadelerin infix, prefix ve postfix gösterimleri tanıtıldı. İşlem önceliği ve eşit öncelikte soldan sağa kuralına dayanarak operatör yığıtıyla infix'ten postfix'e dönüşüm, operand yığıtıyla da postfix ifadenin hesaplanması örnek üzerinden adım adım yapıldı. Parantezli ifadelerin dönüşümü açık bırakıldı; bir sonraki derste derleyicinin dönüşüm ve hesaplamayı tek işlemde nasıl yaptığını gösteren bir örnek çözüleceği, ardından kuyruk (queue) konusuna geçileceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
