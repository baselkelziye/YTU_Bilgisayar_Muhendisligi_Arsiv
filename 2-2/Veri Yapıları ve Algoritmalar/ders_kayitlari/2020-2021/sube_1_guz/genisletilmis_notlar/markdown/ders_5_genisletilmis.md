# Ders 5 Genişletilmiş Notu: Yığın (Stack) ve Kuyruk (Queue), Dizi ve Linkli Liste Gerçeklemeleri, Parantez Kontrolü, Infix-Postfix Dönüşümü

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Planı ve Terimler
- 2. Stack Nedir?
- 3. Stack Overflow ve Stack Underflow
- 4. Stack'in Kullanım Alanları ve Parsing
- 5. Dizi ile Stack
- 6. Stack ile String Ters Çevirme ve Palindrom Kontrolü
- 7. Linkli Liste ile Stack
- 8. Parantez Kontrolü
- 9. Infix ve Postfix Gösterimi
- 10. Infix'ten Postfix'e Dönüşüm
- 11. Postfix İfadenin İşlenmesi
- 12. Stack'te İşlem Karmaşıklığı
- 13. Kuyruk (Queue)
- 14. Dizi ile Kuyruk ve Dairesel Kuyruk
- 15. Linkli Liste ile Kuyruk
- 16. Kuyrukta İşlem Karmaşıklığı ve Soyut Veri Tipi

## 1. Dersin Planı ve Terimler

Bu derste birbirine çok benzeyen iki veri yapısı ele alındı: yığın (stack) ve kuyruk (queue). Her biri için şu sorular cevaplandı: Ne işe yarar? Nerelerde kullanılır? Dizi ve linkli liste ile nasıl gerçeklenir? Örnek problemlerde nasıl kullanılır?

Hoca önce bir terim sorununa dikkat çekti. Türkçe kaynaklarda stack için bazen "yığın", bazen "yığıt" kullanılır. İki hafta sonra görülecek heap veri yapısı için de aynı iki sözcük karışık kullanılır. Bu karışıklık yüzünden derste ve dönem boyunca İngilizce karşılıklar kullanılacak: "stack", "heap" ve "queue". Bunlar literatürde en çok bilinen adlardır.

## 2. Stack Nedir?

Stack, aynı türden verileri dizi gibi bir arada tutan, ama verilere erişimi belli bir mantıkla düzenleyen bir veri yapısıdır. Slayttaki tanım: "Bir veri öbeğinin sadece tek bir uçtan erişilebildiği bir veri yapısı" (ekrandan, 00:15:00).

Hoca bunu bir kova ya da kutu benzetmesiyle anlattı. Kutunun sadece üstü açıktır. Kutuya önce bir kitap konur, üstüne ikincisi, üçüncüsü, dördüncüsü konur ve kutu dolar. Kutudan kitap alınmak istendiğinde sadece en üstteki alınabilir, çünkü kutuya başka bir yerden erişilemez. İngilizcede bu yüzden "stack of books" ya da "stack of plates" denir. Raftaki tabaklarda da durum aynıdır. En alttaki tabağı çekmeye kalkarsanız hepsi yıkılır.

Bu davranışa **LIFO (Last In First Out)**, yani "son giren ilk çıkar" denir. Tersinden FILO (First In Last Out, ilk giren son çıkar) diye de okunabilir. Kutunun en altındaki kitap ilk girmiştir, ama kutudan en son çıkar.

### 2.1 Stack İşlemleri

Stack'in iki temel işlemi vardır:

- **push:** stack'e yeni bir eleman eklemek.
- **pop:** stack'ten bir eleman çekmek.

Bu adlar literatürdeki karşılıklardır, "ekle/çıkar" diye Türkçeleştirilmez. Bunların dışında gerçeklemelerde sıkça şu yardımcı işlemler bulunur (ekrandan, 00:15:00):

- **peek / top:** en üstteki elemanın değerine stack'ten çıkarmadan bakmak. Hoca bunu, taşınma sonrası hangi kutuda hangi kitapların olduğunu hatırlamayıp kutunun kapağını açarak en üstteki kitaba bakmaya benzetti. Peek sonrası stack yine aynı sayıda eleman içerir.
- **isEmpty:** stack boş mu?
- **isFull:** stack dolu mu?

Son ikisi push ve pop işlemlerinde sınır kontrolü için kullanılır.

### 2.2 LIFO'nun Adım Adım Görünüşü

Stack'te önce 1 vardır. 2 push edilince 1 altta kalır ve erişilebilen eleman 2 olur. 3 push edilince tepeye 3 gelir. Stack böyle yukarı doğru bir kule gibi büyür. Stack'ler genelde aşağıdan yukarıya dolan bir yapı olarak çizilir. 4, 5, 6 da eklenince tepede 6 durur. Sonra pop yapılınca tek bir eleman, 6 çıkar. Ardından sırasıyla 5, 4, 3, 2 ve 1 pop edilir. Artık stack'te eleman yoktur ve `isEmpty` doğru (true) döndürür. Stack 6 eleman tutabilecek şekilde tanımlansaydı, 6 eklendiği anda `isFull` doğru döndürürdü.

## 3. Stack Overflow ve Stack Underflow

**Stack overflow**, programcılıkta en çok karşılaşılan durumlardan biridir. Bilinen soru-cevap sitesinin adı da buradan gelir. Push işleminden önce `isFull` kontrolü yapılmazsa stack taşar. 6 kitap alan bir kutuya 7. kitap konamaz, kitap kutunun dışına taşar.

Stack sadece programcının kullandığı bir veri yapısı değildir. Derleyiciler fonksiyon çağrılarını ve geri dönüş değerlerini tutmak için stack kullanır. Özyinelemeli (recursive) fonksiyonlar kendini tekrar tekrar çağırdığında önceki çağrıların değerleri stack sayesinde saklanır. Özyineleme derleyicinin ayırdığı stack alanına sığmazsa program stack overflow hatası verir.

**Stack underflow** bunun tersidir. Elemanlar teker teker pop edilir, son eleman da çıkar ve stack boşalır. Buna rağmen `isEmpty` kontrolü yapmadan pop etmeye devam edilirse, aslında bellekte başka bir yerde duran ilgisiz bir veri okunur. İki durumu da engellemek programcının elindedir.

Linkli liste ile yapılan bir stack'e teorik olarak sonsuz düğüm eklenebilir. Pratikte ise adreslenebilen ya da programa ayrılan bellek bir üst sınır koyar. Örneğin sadece 4 GB bellek adreslenebiliyorsa, bunun üstünde düğüm oluşturup push etmeye çalışmak yine overflow'a yol açar. Bu yüzden linkli liste kullanılsa bile bir sınır tanımlamak doğru olur.

**Soru:** Bu sınır derleyicideki sınır mı, yoksa RAM'in sınırı mı? **Cevap:** Sadece RAM değil, takas dosyası (swap) da adreslemeye katılabilir. Asıl sınır mimarinin adresleme sınırıdır. 32 bitlik bir mimaride en fazla $2^{32}$ adres vardır ve bunun bir kısmı başka işlere ayrıldığı için bunların hepsi de kullanılamaz. Hoca bu ayrıntılara takılmadan stack'i bir veri yapısı olarak öğrenmenin yeterli olduğunu söyledi.

## 4. Stack'in Kullanım Alanları ve Parsing

Stack'in kullanıldığı başlıca yerler:

- Programların işletimi sırasında fonksiyon çağrıları.
- Derleyicide ayrıştırma (parsing): yazılan ifadeleri atomik parçalarına bölmek.
- Infix ve postfix ifade dönüşümü. İnsanlar aritmetiği `3 + 5` gibi infix yazar. Derleyici ise parantezleri, çarpma ve toplamaları bir bakışta göremez. Verilen stringi bir uçtan girip işlemek zorundadır. Stack bunun için etkili bir çözümdür.
- Kod kontrolü, örneğin parantez dengesi. Geliştirme ortamları kapanmayan bir parantezi hemen kırmızıyla gösterir. Bu kontrol stack ile çok hızlı yapılabilir.
- Dizi ya da string ters çevirme. Hoca bir dizinin minimum elemanının da stack ile rahatça bulunabileceğini söyledi.

Stack'in bütün işlemleri $O(1)$ sürede yapılır. Bu zaman avantajı pek çok problemde hız kazandırır. Bu yüzden stack çok sevilen ve çok kullanılan bir yapıdır.

### 4.1 Parsing Nedir?

Hoca parsing'i `int MAXSIZE = 8;` satırı üzerinden anlattı. Noktalı virgüle kadar olan kısım C için anlamlı bir kod satırıdır. Derleyici bu satırı önce parçalara ayırır:

- `int` bir anahtar kelimedir ve değişken tipini bildirir.
- Boşluktan sonra gelen `MAXSIZE` bir addır. Adın ne olduğu önemli değildir. Derleyici bunu sembol tablosunda (değişken tablosunda) tutar ve bellekte bir adrese karşılık getirir.
- `=` ve `8` ile derleyici şunu anlar: bellekte `MAXSIZE` ile gösterilen ve bir `int` kadar yer kaplayan alana 8 değeri yazılacaktır.

Satırın bu şekilde parçalara ayrılmasına parsing denir.

> **Ders sonrası not:** Hoca 32 bitlik bir tamsayı için "4 byte" dedikten sonra "bu 4 bitin içine" ifadesini kullandı. Doğrusu 4 byte, yani 32 bittir.

## 5. Dizi ile Stack

Stack iki yolla oluşturulabilir (ekrandan, 00:25:00):

- **Dizi kullanarak:** statiktir, boyutu sabittir. Basit ve hızlı bir çözümdür. Sabit boyutlu bir dizi tanımlanır ve sadece bir ucundan ekleme ve çekme yapılır.
- **Linkli liste kullanarak:** dinamiktir, teorik olarak asla dolmaz.

Dizi ile stack tanımı:

```c
#include <stdio.h>
int MAXSIZE = 8;
int stack[8];
int top = -1;
```

`MAXSIZE` bir `#define` ile de tanımlanabilir. Burada 8 gözlü bir stack vardır. İstenirse 25 de yazılabilir. Bu sayı kutunun ne kadar derin olduğunu, yani kaç kitap alacağını belirler. `top`, stack işaretçisidir (stack pointer). En üstteki elemanın dizideki indisini tutar. Göstergeye benzer ama C'deki pointer değil, indis tutan bir tamsayı değişkenidir.

`top` neden 0 değil de -1 ile başlar? Bu gerçeklemeye bağlıdır, 0 ile de başlanabilir. Ama push işleminde önce stack işaretçisini artırıp sonra o indise değeri yazmak daha basit bir çözümdür. 0 ile başlansaydı `isEmpty` kontrolü 0. gözü gösterecekti ve pop gibi işlemleri buna göre yeniden tasarlamak gerekecekti. -1, stack'in en altının bile altında olmak, yani tamamen boş olmak anlamına gelir.

### 5.1 peek, isEmpty ve isFull

Slayttaki kodlar (ekrandan, 00:35:00):

```c
int isempty() {
   if(top == -1)
      return 1;
   else
      return 0;
}

int isfull() {
   if(top == MAXSIZE)
      return 1;
   else
      return 0;
}

int peek() {
   return stack[top];
}
```

Hoca `peek` kodunu gösterip "Bu kodda ne hata var?" diye sordu. Cevap stack underflow'dur. Stack boşken `stack[top]`, yani `stack[-1]` döndürülür. Hata alınmasa bile stack'te olmayan bir değer döner. Bu yüzden önce `top`'un -1 olup olmadığı kontrol edilip sonra değer döndürülmelidir.

**Soru:** Bir öğrenci denediğinde rastgele değerler gördüğünü söyledi. Neden? **Cevap:** Örneğin dizi 487 numaralı bellek gözünden başlıyorsa, -1 indisi 486 numaralı gözdeki değeri okur. Bu göze bizim bir atamamız yoktur, bu yüzden rastgele değerler görülür. C'de bellek kontrolünün tamamen programcıda olması bunu mümkün kılar.

`isEmpty`, `top` -1 ise 1, değilse 0 döndürür. Burada bir sorun yoktur. `isFull` için ise dikkatli olmak gerekir. Dizi 8 elemanlıdır, indisler 0'dan 7'ye kadar gider, yani `top` en fazla 7 olabilir. Bu yüzden `top == MAXSIZE` yerine `top == MAXSIZE - 1` kontrolü yapmak gerekir. Hoca kodu basit tutmak için sözde koda yakın yazdığını, uç nokta kontrollerinin (`MAXSIZE` mi, eşit mi, `-1` mi) her zaman dikkatle yapılması gerektiğini vurguladı.

### 5.2 push

Push algoritmasında `MAXSIZE`, stack dizisi ve eklenecek veri verilmiş kabul edilir. `top` başta -1'dir. Stack dolu değilse stack işaretçisi bir artırılır ve artırılan indise yeni veri yazılır. Doluysa "stack full" yazılır ve işlem yapılmaz. C'de iki adım tek satırda `stack[++top] = data;` diye de yazılabilir. <!-- BELİRSİZ: push slaytının karesi yok; kod yapısı altyazıdaki anlatımdan kuruldu. -->

Push genelde `void` döndürür. Hata kontrolü yapılacaksa eklenemediğinde -1 gibi bir hata kodu döndürülebilir. O zaman dönüş tipi `int` ya da `bool` olur. Dönüş değeri kullanılmazsa, 8 elemanlı stack'e 10 değer gönderildiğinde sadece ekranda iki kez "full" yazısı görülür. Programın kendisi push'un başarılı olup olmadığını bilmez.

`top` ve `stack` fonksiyonların dışında global olarak tanımlandığı için bütün fonksiyonlar bunlara erişebilir. Hoca bunun sadece basitlik için yapıldığını, daha etkili gerçeklemelerin de bulunduğunu söyledi.

### 5.3 pop

Pop işlemi parametre almaz ama bir değer döndürür (ekrandan, 00:40:00):

```c
int pop() {
   int data;

   if(!isempty()) {
      data = stack[top];
      top = top - 1;
      return data;
   } else {
      printf("empty\n");
   }
}
```

Slayttaki akış şemasında da aynı mantık vardır: `top ≠ -1` ise `data ← stack(top)`, `top ← top - 1` ve `data` çıktı olarak verilir. Değilse "Empty" yazılır.

Stack boşsa hiçbir şey döndürülmemelidir. Ama fonksiyon `int` döndürdüğü için hoca `else` dalının altına bir `return -1;` eklenmesinin iyi olacağını söyledi.

Pop'ta `stack[top]` gözüne NULL ya da 0 atanmaz. Eski değer orada durmaya devam eder, ama artık erişilemez, çünkü stack işaretçisi bir alttaki gözü gösterir. Böylece diziyi silip yeniden yazmadan o göz "çöp" olarak bırakılır. Unutulmaması gereken tek şey stack işaretçisini azaltmaktır. `top`'un -1'in altına düşme ihtimali yoktur, çünkü `!isempty()` kontrolü bunu engeller. Bu yüzden `top = top - 1` rahatça yazılabilir.

## 6. Stack ile String Ters Çevirme ve Palindrom Kontrolü

### 6.1 String Ters Çevirme

"merhaba" stringini ters çevirmek için her karakter sırayla stack'e push edilir (ekrandan, 00:50:00). Stack başta boştur. Önce `m`, sonra `e` push edilir ve `m` aşağı kayar. Ardından `r`, `h`, `a`, `b`, `a` gelir. Hoca stack'i burada bakkalların kullandığı yaylı bozuk para kumbarasına benzetti: paralar tepeden eklenir, yine tepeden çekilir, dolunca başka para alınmaz.

Sonra bütün karakterler pop edilir. İlk pop `a`'yı verir ve çıktının birinci gözüne yazılır. Sonra `b`, `a`, `h`, `r`, `e`, `m` gelir. Artık pop edilecek eleman kalmaz ve sonuç "abahrem" olur. Slayttaki `Ø` işareti stack'in boş olduğunu gösterir. Başlangıçta da sonda da stack boştur.

**Soru:** Bu işlemin karmaşıklığı nedir? **Cevap:** Bir öğrenci $O(1)$ dedi. Bir başkası her işlemin $O(1)$ olduğunu ama $n$ işlem yapıldığını söyledi. Hoca toplamın $O(n)$ olduğunu onayladı: push için $n$, pop için $n$ işlem, yani $2n$ işlem yapılır, Big-O gösteriminde bu $O(n)$'dir.

### 6.2 Palindrom Kontrolü

Slayttaki soru: "Verilen string'in palindrom olup olmadığını nasıl kontrol edersiniz?" (ekrandan, 00:50:00). Palindrom, düzü de tersi de aynı okunan kelimedir.

Öğrencilerden gelen fikirler:

- $n$ karakterli bir stringin $n/2$'den sonraki kısmını stack ile ters çevirip ilk yarıyla karşılaştırmak. Hoca bunun olabileceğini, ama iki ayrı $n/2$ döngüsü gerektireceğini söyledi.
- `size - 1 - top` gibi bir indisle karşılaştırmak. Hoca stack'te sadece tepeye erişildiğini, yani sadece push ve pop yapılabildiğini hatırlattı. Çözüm bu kısıtla düşünülmelidir.
- Bütün kelimeyi stack'e atıp hepsini pop etmek. Böylece kelimenin tersi elde edilir ve asıl kelimeyle karşılaştırılır.

Hoca son fikri sohbet penceresine yazdığı kısa bir kodla tamamladı. Önce bütün karakterler push edilir (bir `for` döngüsüyle). Sonra:

```c
for (i = 0; i < len; i++)
    if (str[i] == pop())
        count++;

if (count == len)
    printf("is palindrome");
```

`count` 0'dan başlar. Sonunda `count` karakter sayısına eşitse, tersten pop edilen bütün karakterler baştan sona okunan karakterlerle aynı demektir. Yani string palindromdur. <!-- BELİRSİZ: kod sohbet penceresine yazıldı ve karede görünmüyor; altyazıdan kuruldu, değişken adları kesin değil. -->

Bu işlem $n/2$'ye kadar yapılarak da optimize edilebilir. O zaman karakter sayısının tek mi çift mi olduğuna bakılmalıdır. Tek uzunlukta ortadaki karakterin öncesine kadar push edilip ikinci yarı tersten karşılaştırılır.

> **Hocanın vurgusu:** İkinci bir dizi, çok sayıda `if` ve iç içe döngüler yazmadan, sadece bir veri yapısını yerinde kullanarak problem tek bir sayaçla çözülebilir. Veri yapıları bu yüzden önemlidir. Asıl mesele onları doğru kullanmaktır.

## 7. Linkli Liste ile Stack

Dizi ile stack mantığı kavramak için basit bir gerçeklemedir. İkinci gerçekleme linkli listedir. Başta sadece bir NULL vardır. Bir eleman push edilince bir düğüm oluşturulur ve bu düğüm top (head) olarak gösterilir. Bir eleman daha push edilince yeni düğüm oluşturulur, eski top'a bağlanır ve yeni top olarak kendisi gösterilir. Böylece her yeni eleman listenin başına eklenir ve yukarı doğru büyüyen bir yapı elde edilir. Düğüm oluşturup bağlantıyı değiştirmek $O(1)$'dir.

Pop'ta top'un gösterdiği düğümün değeri alınır, top'un `next`'i yeni top yapılır ve eski düğüm `free` edilir. Bu da $O(1)$'dir. Bunlar önceki derslerde görülen linkli listenin başına eleman ekleme ve ilk elemanı silme işlemleridir, başka bir fark yoktur. Her pop'ta en baştaki düğüm uçar ve yeni top bir sonrakini gösterir. Bu tam olarak stack mantığıdır.

### 7.1 Tanımlar

Slayttaki tanımlar (ekrandan, 00:55:00):

```c
#include <stdio.h>
#include <stdlib.h>

struct node
{
    int data;
    struct node *ptr;
}*top,*top1,*temp;

int  peek(void);
void push(int data);
int  pop(void);
void isEmpty(void);
void destroy(void);
void stack_count(void);
void create(void);

int count = 0;
```

Düğüm yapısında fark yoktur: bir `data` ve kendi tipinden bir işaretçi. İşaretçi genelde `next` diye adlandırılır, burada `ptr` denmiştir. Slayttaki şekilde 40, 18, 33, 21, 08, 12 değerli bir stack ile aynı verinin `Head (Top) → 40 → 18 → 33 → NULL` biçimindeki linkli liste karşılığı gösterilir.

- `top`: stack'in tepesindeki düğüm.
- `top1` ve `temp`: geçici işaretçiler. Pop sırasında baştaki düğümün değerini ve bağlantısını kaybetmemek, yeni head'i doğru göstermek ve eski düğümü bellekten temizlemek için kullanılır.
- `count`: global sayaç, stack boyutunu tutar. Örneğin 10 elemanlı bir stack isteniyorsa eleman sayısını her seferinde baştan saymadan bilmek ve "stack full" diyebilmek için gerekir.

`destroy` bütün stack'i yok etmek için yazılabilecek bir fonksiyondur.

### 7.2 create, peek, isEmpty

- **create:** `top = NULL` yapılır. Başta ortada stack'e eklenmiş hiçbir düğüm yoktur.
- **stack_count:** `count` değişkenini ekrana yazar.
- **peek:** `top`'un gösterdiği düğümdeki `data`'yı döndürür. Burada da `isEmpty` kontrolü yapmak daha iyidir, çünkü NULL gösteren bir işaretçinin `data`'sı bilinemez.
- **isEmpty:** `top == NULL` ise stack yeni oluşturulmuş ya da boştur ve 1 döndürülür. Değilse stack'te kaç eleman olduğu yazılıp 0 döndürülür. Hoca burada `return count` yazılmaması gerektiğini, çünkü soru "boş mu" olduğu için doğru ya da yanlış döndürülmesi gerektiğini vurguladı. Basitlik için `int` kullanılmıştır, istenirse `bool` da kullanılabilir.

### 7.3 push

Push bir veri alır ve iki durumu ayırır: <!-- BELİRSİZ: push slaytının karesi yok; adımlar altyazıdan kuruldu. -->

- **Stack boşsa:** `sizeof(struct node)` kadar yer `malloc` ile ayrılır ve `top` bu düğüme bağlanır. Düğümün işaretçisi NULL yapılır ("benden sonra kimse yok"), `data` alanına gelen veri yazılır.
- **Stack boş değilse:** `temp` ile yeni bir düğüm oluşturulur. `temp`'in işaretçisi eski `top`'u gösterir, `data`'sı atanır, sonra `top = temp` yapılır.

Geçici düğüm kullanılmadan doğrudan `top`'a yeni düğüm atansaydı eski `top`'un yeri kaybolurdu. Hoca bunun daha optimize yazılabileceğini ama bu haliyle daha okunaklı olduğunu söyledi.

### 7.4 pop

Slayttaki kod (ekrandan, 01:00:00):

```c
int pop()
{
    int ret;
    top1 = top;

    if (top1 == NULL)
    {
        printf("\n Error : Trying to pop from empty stack");
        return -1;
    }
    else
        top1 = top1->ptr;
    ret = top->data;
        printf("\n Popped value : %d", top->data);
    free(top);
    top = top1;
    count--;
    return ret;
}
```

`ret`, dönüş değeri (return value) için kullanılır. `top1`, `top`'u bozmadan ikinci düğüme ulaşmak için kullanılır. Stack boşsa underflow'u önlemek için hata yazılıp -1 döndürülür. Boş değilse `top1` bir sonraki düğüme geçer, `top`'un gösterdiği değer `ret`'e alınır, eski düğüm `free` edilir, yeni top olarak `top1` gösterilir ve bir eleman çekildiği için `count` azaltılır.

**Soru:** Burada `top1` yerine önceki fonksiyondaki `temp` kullanılamaz mıydı? **Cevap:** Kullanılabilirdi. İki ayrı değişkene gerek yoktur, biri yeterlidir. Hoca büyük olasılıkla fonksiyonları farklı zamanlarda yazdığı için böyle olduğunu söyledi.

### 7.5 destroy

`top1` sırayla `top`'tan başlatılır. NULL olmadığı sürece her düğüm `free` edilip bir sonrakine geçilir. Böylece bütün stack boşaltılır. Bu fonksiyon şart değildir.

## 8. Parantez Kontrolü

Derleyicilerin stack'i nasıl kullandığına basit bir örnek olarak parantez kontrolü anlatıldı. Kodda normal parantez, köşeli parantez ve küme parantezi olmak üzere üç tür parantez vardır. Sorulan şudur: Bu parantezler doğru sayıda ve doğru sırada, yani dengeli açılıp kapanmış mı?

### 8.1 Algoritmanın Mantığı

Parantez olmayan bütün karakterler atlanır. Açma parantezi görüldüğünde stack'e push edilir. Kapama parantezi görüldüğünde stack'ten bir eleman pop edilir ve gelen kapama paranteziyle eşleşip eşleşmediğine bakılır. Eşleşme kontrolü için ayrı bir fonksiyon yazılabilir. Eşleşiyorsa devam edilir, eşleşmiyorsa hata verilir. İfadenin sonuna gelindiğinde stack boşsa parantezler dengelidir.

Kısaca: **açma gördükçe push, kapama gördükçe pop.**

### 8.2 Doğru Örnek: `[ ( ) ] { }`

Slayttaki adımlar (ekrandan, 01:20:00):

| Adım | Okunan | İşlem | Stack (alttan üste) |
|---|---|---|---|
| 1 | `[` | push | `[` |
| 2 | `(` | push | `[ (` |
| 3 | `)` | pop `(`, eşleşti | `[` |
| 4 | `]` | pop `[`, eşleşti | boş |
| 5 | `{` | push | `{` |
| 6 | `}` | pop `{`, eşleşti | boş |
| 7 | son | stack boş | OK |

### 8.3 Hatalı Örnek: `[ ( ( ) ]`

| Adım | Okunan | İşlem | Stack (alttan üste) |
|---|---|---|---|
| 1 | `[` | push | `[` |
| 2 | `(` | push | `[ (` |
| 3 | `(` | push | `[ ( (` |
| 4 | `)` | pop `(`, eşleşti | `[ (` |
| 5 | `]` | pop `(`, eşleşmedi (hata) | `[` |

Beşinci adımda stack'ten normal parantez açması gelir ama okunan karakter köşeli parantez kapamasıdır. Eşleşme yoktur, 0 döndürülür. Kullanıcıya ilk açılan ya da son kapanan parantez gösterilerek "bunlar eşleşmiyor" denebilir. Geliştirme ortamları bu noktayı kırmızıya boyar. Slaytta ayrıca şu not vardır: en sonda stack boş değilse ifade yine hatalıdır. Stack'te kalan eleman sayısına bakılarak "3 parantez kapanmamış" gibi bir sonuç da söylenebilir.

**Soru:** İlk parantezden sonraki her parantezde mi pop yapılır? **Cevap:** Hayır. Sadece kapama parantezi görüldüğünde pop yapılır ve pop edilen açma paranteziyle karşılaştırılır. Açma parantezlerinde push edilir.

### 8.4 Sözde Kod

Slayttaki sözde kod (ekrandan, 01:25:00):

```text
for i ← 0 to n-1 do
    if exp[i] is '(' or '{' or '['
        push(exp[i])
    else if exp[i] is ')' or '}' or ']'
        if (S is Empty || TOP does not pair exp[i])
            return 0
        else
            pop()
        end if
    end if
end for

if (S is Empty)
    return 1
else
    return 0
end if
```

Karakter ne açma ne kapama parantezi ise (sayı, noktalı virgül gibi) döngü onu atlar. Kapama parantezi geldiğinde iki şart birlikte kontrol edilir: stack boş mu, ya da tepedeki eleman (peek) gelen kapamayla eşleşmiyor mu? Bu durumlardan biri varsa 0 döndürülür. Stack boş değil ve eşleşme varsa o eleman pop edilir. Burada doğrudan pop edip eşleşmeye bakmak da mümkündür. Hoca daha okunaklı olsun diye açık açık yazdı.

Stack boş kontrolü gereklidir, çünkü ifadede çok fazla kapama parantezi varsa stack erken boşalabilir. Döngü bitince stack'te hâlâ eleman varsa yine hata vardır. Stack boşsa ifade doğrudur ve 1 döndürülür. Sadece push, pop ve basit bir eşleşme fonksiyonuyla dengeyi kontrol etmek, hatta stack'te kalan eleman sayısına bakarak dengesizliğin miktarını söylemek mümkündür.

## 9. Infix ve Postfix Gösterimi

### 9.1 Operatör Öncelikleri

Hoca önce operatör önceliklerini gösteren bir tablo açtı. Tabloda öncelik yukarıdan aşağıya azalır: en üstte parantezler, sonra artırma operatörleri, mantıksal değil, çarpma-bölme, toplama-çıkarma, kaydırma (shift) gibi operatörler gelir. Ayrıntılı tablo internette bulunabilir. Infix-postfix dönüşümünde bu öncelik sırasına dikkat etmek gerekir. <!-- BELİRSİZ: öncelik tablosunun karesi yok; tablonun tam içeriği altyazıdan çıkmıyor. -->

### 9.2 Derleyici Neden Postfix İster?

Slayttaki başlık: "Derleyici bir yönden çalışabilir." (ekrandan, 01:30:00). Bir insan `3 + 2` ifadesine bakınca iki tamsayının toplandığını hemen görür. Derleyici ise ifadeyi bir uçtan okur. İfadeyi `3 2 +` biçiminde okuması daha kolaydır: önce 3, sonra 2 alınır, sonra "bunları topla" görülür.

- **Infix:** operatör terimlerin arasındadır (`3 + 2`).
- **Postfix:** operatör terimlerden sonra gelir (`3 2 +`).
- **Prefix:** operatör önce gelir. Benzer şekilde ele alınabilir.

Slayttaki ikinci örnek: `3 + 2 * 5 + 1 => 3 2 5 * + 1 +` (ekrandan, 01:30:00). Derleyici bu ifadeyi soldan sağa saf bir şekilde işlerse $3+2=5$, $5 \cdot 5 = 25$, $25+1 = 26$ bulur. Bu yanlıştır. Çarpmanın önceliği olduğu için doğrusu $3 + 10 + 1 = 14$'tür.

Postfix ifadede ise makine soldan ilerler: 3, 2 ve 5 alınır. `*` görülünce son iki eleman çarpılır ve 10 yazılır. `+` görülünce 3 ile 10 toplanıp 13 bulunur. Sonra 1 gelir ve `+` ile $13 + 1 = 14$ elde edilir. İfade tek taraftan giderek doğru işlenir. Ama bunun için terimlerin bir yerde tutulması gerekir ve bu iş için de stack kullanılır. Örneklerde terimler tek basamaklı sayı ya da tek karakter olarak seçilir. Böylece her biri ayrı bir göz ya da sembol gibi düşünülebilir.

Hoca burada "operand" sözcüğünün Türkçesini sordu. Sınıfta "işlenen" karşılığında karar kılındı.

Burada iki ayrı problem vardır:

1. Verilen infix ifade postfix ifadeye nasıl dönüştürülür?
2. Dönüştürülmüş postfix ifade nasıl işlenip (evaluate) sonuca ulaşılır?

## 10. Infix'ten Postfix'e Dönüşüm

### 10.1 Birinci Yol: Tam Parantezleme

Hoca bunu matematik derslerinde öğretilen kolay yol diye tanıttı. Örnek ifade:

$$a / b - c + d * e - a * c$$

1. Bütün ifade öncelik kurallarına göre parantezlenir. `a / b` paranteze alınır, sonra `- c` ile birlikte paranteze alınır. Öncelikten dolayı `d * e` ve `a * c` kendi parantezlerine girer. Aynı öncelikteki `+` ve `-` soldan sağa işlenir.
2. Her operatör ait olduğu parantezin sağ tarafına, yani kapanış parantezinin yerine taşınır.
3. Bütün parantezler silinir.

Sonuç:

$$a\ b\ /\ c\ -\ d\ e\ *\ +\ a\ c\ *\ -$$

Terimlerin (a, b, c, d, e, a, c) sırası infix ve postfix'te aynı kalır. Bu yol da adım adım tanımlandığı için algoritmaya dönüştürülebilir, ama iç içe döngüler gerekir. <!-- BELİRSİZ: bu örneğin slaytı karelerde yok; ifade ve sonuç altyazıdan kuruldu, python ile doğrulandı. -->

### 10.2 İkinci Yol: Stack ile Dönüşüm

Bu yol programlamaya daha uygundur ve gerçeklemesi daha kolaydır. Slayttaki varsayımlar (ekrandan, 01:35:00):

- Operatörler: `(`, `)`, `+`, `-`, `*`, `/`, `%`. Hoca örnekte üs alma operatörünü de kullanacağını söyledi.
- Terimler: tek basamaklı tamsayı ya da tek karakterlik değişken.
- Operatörler için bir stack kullanılır.
- Terimler ifadeden oldukları gibi alınıp çıktıya eklenir.
- Stack'teki operatörlerin önceliği gelen operatörün önceliğinden **BÜYÜK ya da EŞİT** olduğu sürece bu operatörler sırasıyla stack'ten pop edilip çıktıya eklenir.
- Yeni gelen operatör push edilir.
- İfade bitene (EoS, End of String) kadar devam edilir. EoS görüldüğünde stack'tekiler de pop edilip çıktıya eklenir.

Terimlerin sırası birinci yoldaki gibi değişmediği için doğrudan çıktıya yazılabilir. Örneğin stack'te `*` varken `+` gelirse `*` pop edilip çıktıya yazılır, sonra `+` push edilir.

Slayttaki sözde kod (ekrandan, 01:40:00):

```text
push('(')
add(')') to infix.end
while (Stack is NOT Empty)
    read(char)
    if (number)
        add(char, Y)
    if ('(')
        push('(')
    if (operator)
        while (peek.precedence >= this.precedence)
            add(pop(), Y)
        push(operatör)
    if (')')
        add(pop(), Y)
```

Burada `Y` çıktıdır. İşlem bütün ifadeyi tek bir parantezin içine almakla başlar: stack'e `(` push edilir, ifadenin sonuna `)` eklenir. Sayı görülünce doğrudan çıktıya yazılır. Parantez açması görülünce doğrudan push edilir. Operatör görülünce stack'in tepesine peek edilir. Tepedeki operatör daha öncelikliyse (ya da eşitse) pop edilip çıktıya yazılır, sonra yeni operatör push edilir. Parantez kapaması görülünce parantezin içindeki işlem bitmiştir. Stack'ten pop edilip çıktıya yazılır. Hoca, slaytı sade tutmak için karakterler bitince stack'te kalanların hepsini pop eden kısmı yazmadığını, bunun da varsayılması gerektiğini söyledi.

### 10.3 Örnek 1: `a * ( b + c ) / d`

Parantez olmasaydı önce $a \cdot b$ ile $c / d$ hesaplanır, sonra toplanırdı. Parantez burada `b + c`'nin önce yapılması gerektiğini söyler. Adımlar (ekrandan, 01:45:00):

| Okunan | İşlem | Stack (alttan üste) | Çıktı |
|---|---|---|---|
| `a` | çıktıya | boş | `a` |
| `*` | stack boş, push | `*` | `a` |
| `(` | push | `* (` | `a` |
| `b` | çıktıya | `* (` | `a b` |
| `+` | tepede `(`, push | `* ( +` | `a b` |
| `c` | çıktıya | `* ( +` | `a b c` |
| `)` | `(` görülene kadar pop: `+` çıktıya, `(` atılır | `*` | `a b c +` |
| `/` | tepedeki `*` eşit öncelikli, pop; `/` push | `/` | `a b c + *` |
| `d` | çıktıya | `/` | `a b c + * d` |
| EoS | kalanları pop et | boş | `a b c + * d /` |

`*` ile `/` aynı önceliktedir. Eşit öncelikte de pop edilmesinin nedeni, soldaki operatörün sağdakinden önce işlenmesi gerektiğidir. Sonuç (ekrandan, 01:45:00):

$$a * (b + c) / d \;\Rightarrow\; a\ b\ c\ +\ *\ d\ /$$

### 10.4 Örnek 2: `4 ^ 2 * 3 - 3 + 8 / 4 / ( 1 + 1 )`

Bu ifade bilerek karışık seçildi: parantez, bölme, çarpma, toplama, çıkarma ve önceliği daha yüksek olan üs alma birlikte bulunur. Adımlar (ekrandan, 01:55:00):

| Okunan | İşlem | Stack (alttan üste) | Çıktı |
|---|---|---|---|
| `4` | çıktıya | boş | `4` |
| `^` | stack boş, push | `^` | `4` |
| `2` | çıktıya | `^` | `4 2` |
| `*` | `^` daha öncelikli, pop; `*` push | `*` | `4 2 ^` |
| `3` | çıktıya | `*` | `4 2 ^ 3` |
| `-` | `*` daha öncelikli, pop; `-` push | `-` | `4 2 ^ 3 *` |
| `3` | çıktıya | `-` | `4 2 ^ 3 * 3` |
| `+` | `-` eşit öncelikli, pop; `+` push | `+` | `4 2 ^ 3 * 3 -` |
| `8` | çıktıya | `+` | `4 2 ^ 3 * 3 - 8` |
| `/` | `+` öncelikli değil; `/` push | `+ /` | `4 2 ^ 3 * 3 - 8` |
| `4` | çıktıya | `+ /` | `4 2 ^ 3 * 3 - 8 4` |
| `/` | `/` eşit, pop; `/` push | `+ /` | `4 2 ^ 3 * 3 - 8 4 /` |
| `(` | push | `+ / (` | aynı |
| `1` | çıktıya | `+ / (` | `... 8 4 / 1` |
| `+` | tepede `(`, push | `+ / ( +` | `... 8 4 / 1` |
| `1` | çıktıya | `+ / ( +` | `... 8 4 / 1 1` |
| `)` | `(` görülene kadar pop: `+` çıktıya | `+ /` | `... 8 4 / 1 1 +` |
| EoS | `/` sonra `+` pop | boş | `... 1 1 + / +` |

Slaytta stack tepeden aşağı doğru yazılır. Örneğin "Stack: /+" tepede `/`, altta `+` demektir. Hoca iki bölmenin art arda gelmesinde eşit öncelik kuralının çarpma için daha anlamlı olduğunu ama algoritmanın her durumda aynı davranması gerektiğini belirtti. Sonuç:

$$4\ 2\ \hat{}\ 3\ *\ 3\ -\ 8\ 4\ /\ 1\ 1\ +\ /\ +$$

Sonuç parantezlerden kurtulmuştur ve soldan sağa rahatça işlenebilir.

> **Ek bilgi (derste anlatılmadı):** Matematikte üs alma genelde sağdan birleşmeli kabul edilir: $a^{b^{c}} = a^{(b^{c})}$. Derste kullanılan "büyük ya da eşitse pop et" kuralı bütün operatörleri soldan birleşmeli işler. Art arda iki `^` içeren ifadelerde, büyük olasılıkla, gelen operatör `^` iken sadece kesin büyük öncelikte pop edilecek şekilde kural değiştirilir. Derste böyle bir ifade geçmedi.

## 11. Postfix İfadenin İşlenmesi

Postfix ifade soldan sağa tek bir geçişle işlenir ("we make a single left-to-right scan of it"). Bu kez stack'te operatörler değil, operatörlerin etkileyeceği değerler (terimler) tutulur. Kural (ekrandan, 01:50:00):

- Terim (sayı) görülürse stack'e push edilir.
- Operatör görülürse stack'ten iki eleman pop edilir ("is an operator, pop two elements of the stack"), işlem bunlara uygulanır ve sonuç stack'e push edilir.
- İfade bitince stack'teki tek değer pop edilir. Bu değer sonuçtur.

### 11.1 Örnek: `6 2 / 3 - 4 2 * +`

| Okunan | İşlem | Stack (üstten alta) |
|---|---|---|
| `6` | push | 6 |
| `2` | push | 2, 6 |
| `/` | pop 2 ve 6; $6/2$ | $6/2$ (=3) |
| `3` | push | 3, $6/2$ |
| `-` | pop iki eleman; $6/2 - 3$ | $6/2-3$ (=0) |
| `4` | push | 4, $6/2-3$ |
| `2` | push | 2, 4, $6/2-3$ |
| `*` | pop iki eleman; $4 \cdot 2$ | $4*2$ (=8), $6/2-3$ |
| `+` | pop iki eleman; topla | $6/2-3+4*2$ (=8) |

Hoca her adımda sayısal sonuç yerine infix stringini kurmayı tercih etti. Böylece postfix ifade tekrar infix'e çevrilmiş olur: `6 / 2 - 3 + 4 * 2`. İstenirse her adımda aritmetik işlem yapılıp doğrudan sayı da tutulabilir. Sonuç $3 - 3 + 8 = 8$'dir. EoS görülünce stack'teki değer pop edilir ve stack boşalır.

Dikkat: operatör gelince ilk pop edilen sağ terim, ikinci pop edilen sol terimdir. `6 2 /` için işlem $6 / 2$'dir, $2/6$ değil.

### 11.2 Örnek 2'nin İşlenmesi

Önceki bölümde bulunan `4 2 ^ 3 * 3 - 8 4 / 1 1 + / +` ifadesi işlenir. Bu kez stack'te sayısal değerler tutulur (tamsayı stack'i). Slayttaki adımlar (ekrandan, 02:00:00):

| Okunan | İşlem | Stack (üstten alta) |
|---|---|---|
| `4` | push | 4 |
| `2` | push | 2, 4 |
| `^` | $4^2 = 16$ | 16 |
| `3` | push | 3, 16 |
| `*` | $16 \cdot 3 = 48$ | 48 |
| `3` | push | 3, 48 |
| `-` | $48 - 3 = 45$ | 45 |
| `8` | push | 8, 45 |
| `4` | push | 4, 8, 45 |
| `/` | $8 / 4 = 2$ | 2, 45 |
| `1` | push | 1, 2, 45 |
| `1` | push | 1, 1, 2, 45 |
| `+` | $1 + 1 = 2$ | 2, 2, 45 |
| `/` | $2 / 2 = 1$ | 1, 45 |
| `+` | $45 + 1 = 46$ | 46 |

Sonuç **46**'dır. Hoca slaytta ikinci adımın "Stack: 4 2" diye ters yazıldığını belirtti. Stack üstten alta yazıldığı için doğrusu "2 4" olmalıdır.

> **Ders sonrası not:** Hoca sonucu elle kontrol ederken bir yerde karıştırdı ve 46'nın nereden yanlış olabileceğini sordu. Hesap doğrudur: $4^2 \cdot 3 - 3 + 8/4/(1+1) = 48 - 3 + 2/2 = 48 - 3 + 1 = 46$. Bu değer python ile de doğrulandı.

## 12. Stack'te İşlem Karmaşıklığı

- **push:** dizi gerçeklemesinde `top` artırılıp değer yazılır, linkli listede yeni düğüm oluşturulup bağlanır. Sabit sayıda işlem yapılır, döngü yoktur: $O(1)$.
- **pop:** dizide `top` okunup azaltılır, linkli listede düğüm alınıp `free` edilir: $O(1)$.
- **peek:** sadece `stack[top]` döndürülür: $O(1)$.
- **isEmpty / isFull:** sadece baştaki ya da sondaki değere ya da sayaca bakılır: $O(1)$.

Karmaşıklık çok düşük olduğu için stack döngü içinde kullanıldığında $n \cdot n$ ya da $n \log n$ gibi bir maliyet yaratmaz. String ters çevirmeden notasyon dönüşümüne kadar çok farklı uygulamalarda kullanılabilmesinin nedeni budur.

## 13. Kuyruk (Queue)

Kuyruk da stack'e benzer bir yapıdır ama bir farkı vardır. Stack'te kutunun ya da kovanın tek ağzı vardır. Kuyruk ise iki ucu olan bir hortum ya da boru gibidir. Elemanlar bir uçtan eklenir ve sadece diğer uçtan okunur ya da çıkar.

Bu davranışa **FIFO (First In First Out)**, yani "ilk giren ilk çıkar" denir. Tersten okununca da (first out first in) aynı anlam çıkar, ama hep FIFO denir. Kuyruğa ilk eklenen eleman mutlaka ilk sırada işlem görür. Slayttaki uçağa biniş kuyruğu fotoğrafında önce sıraya giren biniş kartını verip geçer, sonra ikinci, üçüncü ve dördüncü gelen işlenir.

### 13.1 Kuyruk İşlemleri

Stack'teki push ve pop'un karşılıkları:

- **enqueue:** kuyruğa ekleme.
- **dequeue:** kuyruktan çekme.

Bunlara insert ve remove da denebilir. Ama push ve pop demek doğru olmaz, çünkü push ve pop yaylı bir mekanizmayı çağrıştırır ve kuyrukta böyle bir mekanizma yoktur. Kitaplarda ve uygulamalarda fiili standart olarak enqueue ve dequeue kullanıldığı için fonksiyonlar bu adlarla anılır.

### 13.2 Kullanım Alanları

- **İşletim sistemleri:** işlemcide süreçlerin çalışma sırasını belirlemek için. Örneğin round robin zamanlamada bir kuyruk, hatta dairesel kuyruk (circular queue) birebir kullanılır.
- **Giriş-çıkış (I/O) işlemleri.**
- **Ağlarda paket iletimi:** Burada paketlerin internette farklı yollardan gitmesi kastedilmez. Bir router ya da switch alt ağdan gelen paketleri geliş sırasıyla iletir: ilk geleni ilk, $n$. geleni $n$. sırada yollar. Bu bir paket kuyruğu mekanizmasıdır.

Hoca kuyrukla ilgili ayrıca bir uygulama örneği çözmeyeceğini söyledi.

## 14. Dizi ile Kuyruk ve Dairesel Kuyruk

Kuyruk da stack gibi iki yolla oluşturulabilir:

- **Dizi ile:** statiktir, boyutu sabittir. Kuyrukların genelde sabit sayıda bekleme ya da işlem sırasına sahip olması beklenir. Ama düz bir diziyle kuyruk kurmak maliyetlidir. Bu maliyet dairesel kuyruk yapısıyla, yani birden fazla işaretçi kullanarak giderilir ve işlemler $O(1)$'e iner.
- **Linkli liste ile:** dinamiktir. Her eklemede yeni düğüm oluşturulup sona bağlanır. Teorik olarak hiç dolmaz. İstenirse 10, 15, 20 gibi bir sınır konup "11. elemanı kabul etmiyorum" denebilir.

### 14.1 Basit Çözüm ve Maliyeti

10 gözlü boş bir dizi düşünelim. Slayttaki adımlar (ekrandan, 02:25:00):

| İşlem | Dizi |
|---|---|
| `enqueue(3)` | `3 . . . . . . . . .` |
| `enqueue(5)` | `3 5 . . . . . . . .` |
| `enqueue(8)` | `3 5 8 . . . . . . .` |
| `enqueue(1)` | `3 5 8 1 . . . . . .` |
| `dequeue()` | `. 5 8 1 . . . . . .` → kaydırma → `5 8 1 . . . . . . .` |
| `dequeue()` | `. 8 1 . . . . . . .` → kaydırma → `8 1 . . . . . . . .` |
| `enqueue(7)` | `8 1 7 . . . . . . .` |

Stack olsaydı ekleme ve çıkarma aynı uçtan yapılırdı. Kuyrukta ise 5 ikinci eleman olarak eklenir. Sayılar uçağa binmek için bekleyenlerin numaraları gibi düşünülebilir. İlk kişi uçağa gidince (dequeue) baştaki göz boşalır. Ama kuyruğun başında boşluk olmamalıdır, bu yüzden kalan elemanlar birer adım öne kaydırılır. Örneğin üç eleman varken üç kaydırma gerekir. `enqueue(7)` ise boyut bilgisiyle doğrudan son boş göze yazılır.

Sonuç olarak bu yaklaşımda `enqueue` $O(1)$, ama `dequeue` $O(n)$ maliyetlidir. Daha akıllıca bir çözüm gerekir.

### 14.2 Dairesel Kuyruk (Circular Queue)

Yine dizi kullanılır, ama tek bir işaretçi yerine iki indis tutulur: birinci elemanın yerini gösteren **front** ve son elemanın yerini gösteren **rear**. Burada "işaretçi", C'deki pointer değil, ilgili indisi tutan bir değerdir. Bir de eleman sayısını tutan **size** vardır. Boyut front ve rear üzerinden aritmetikle de bulunabilir, ama ayrı bir sayaç tutmak daha basittir.

Örnek: kuyrukta 4, 5, 6, 7 vardır. `front` 0. indisi, `rear` 3. indisi gösterir ve `size` 4'tür. `MAXSIZE` 10 seçilmiştir. 11. eleman gelirse "kuyruk dolu" hatası döndürülmelidir.

Boş kuyruk `front = -1`, `rear = -1`, `size = -1` ile oluşturulur. Burada -1 "eleman yok" anlamında kullanılır.

- **isEmpty:** `size` 0'dan küçükse kuyruk boştur. Bu tek satırda döndürülebilir.
- **isFull:** `size` `MAXSIZE`'a eşitse kuyruk doludur.

**enqueue (rear sonda değilken):** 4, 5, 6, 7 varken 10 eklenecekse `rear` 3'ten 4'e artırılır, 4. göze 10 yazılır ve `size` bir artırılır. `front` aynı yerde kalır. Bu işlem $O(1)$'dir, sadece `MAXSIZE`'ı aşmamaya dikkat edilir.

**enqueue (rear sonda iken):** Bir süre dequeue yapıldığını düşünelim. Altı eleman çıkmış, dört eleman kalmıştır. Slayttaki durum (ekrandan, 02:30:00):

```text
. . . . . . 2 3 5 6        size=4, front=6, rear=9

enqueue(10)

10 . . . . . 2 3 5 6       size=5, front=6, rear=0
```

Normalde elemanları kaydırmak gerekirdi ve bu $O(n)$ maliyet getirirdi. Burada ise `rear` bir artırılınca `MAXSIZE`'a ulaşır. Bu durumda `rear` doğrudan 0 yapılır ve değer 0. göze yazılır. `front` değişmez. Sonra bir dequeue yapılırsa `front`'taki eleman (2) çekilir ve `front` bir ilerler. Yeni enqueue işlemleri `rear`'ı artırarak boş gözlere yazar. Örneğin kuyruk "2 3 5 6 10 15 20" gibi dolmaya devam eder. Eklendikçe `size` artırılır, çekildikçe azaltılır.

Böylece 10 elemanı taşırmadan ve hiç kaydırma yapmadan, sadece `front` ile `rear` indislerini ve boyutu tutarak hem ekleme hem çıkarma $O(1)$ sürede yapılır. Dizi sürekli başa dönen dairesel bir yapı gibi kullanılır.

**enqueue kodunun mantığı:** <!-- BELİRSİZ: dairesel kuyruk enqueue slaytının karesi yok; adımlar altyazıdan kuruldu. -->

1. `size` `MAXSIZE`'dan küçük değilse yer yoktur ve hata verilir. Eşitlik ya da büyüklük kontrolü dikkatle kurulmalıdır, gerçekleme slayttakiyle birebir aynı olmak zorunda değildir.
2. Kuyruk boşsa (`size < 0`) değer 0. göze yazılır, `front` ve `rear` 0 yapılır, `size` 1 olur.
3. `rear` dizinin son gözündeyse ve hâlâ yer varsa değer 0. göze yazılır ve `rear` 0 yapılır. Önce dolu olmadığı kontrol edildiği için hiçbir değerin üzerine yazılmaz. Sonra `size` artırılır.
4. Diğer durumlarda `rear`'dan sonra hâlâ boşluk vardır. Değer bir sonraki göze yazılır, `rear` artırılır ve `size` artırılır. Bu iki adım `++rear` ile tek satırda da yapılabilir.

Bu fonksiyonda döngü yoktur. Sadece bir `if` ve içinde iki `if` daha bulunur. Toplam altı civarında işlem yapılır ve bu sayı kuyruk boyutuna bağlı değildir. Bu yüzden enqueue $O(1)$'dir.

**dequeue:** enqueue'da `rear` artırılıp ekleme yapıldığı gibi, burada da `front`'un gösterdiği değer alınır ve `front` bir artırılır. Slayttaki durum (ekrandan, 02:35:00):

```text
4 5 6 7 . . . . . .        size=4, front=0, rear=3

dequeue()

. 5 6 7 . . . . . .        size=3, front=1, rear=3
```

Alınan değer dönüş değeri olarak gönderilir, `front` 0'dan 1'e çıkar ve `size` 4'ten 3'e iner. `size`'ı azaltmayı unutmamak gerekir. Kodda geçici bir değişken (başta 0) kullanılır. `size` 0'dan küçükse gönderilecek bir şey yoktur. Burada `return -1` gibi bir dönüş koymak faydalıdır. Eleman varsa `front`'taki değer geçici değişkene alınır, `size` azaltılır, `front` artırılır ve geçici değişken döndürülür.

**Soru:** Dequeue sırasında silinen yerdeki değere NULL ya da başka bir değer atanmadı. Bu bir sorun yaratır mı? **Cevap:** İstenirse atanabilir. `q[front] = NULL` ya da 0 yazılabilir. Atanmasa da sorun olmaz, değer orada boş olarak durur. Önemli olan `front` ve `rear`'ı doğru kullanmaktır. Kuyruğu yazdırmak için `front`'tan başlayıp `size` kadar eleman yazdırmak yeterlidir. Ama dairesellik unutulmamalıdır: sona gelindiğinde indis 0'a döndürülmelidir. Hoca, bellekte eski değer bırakmak istemeyen birinin bunu silebileceğini söyledi.

### 14.3 Alternatif Gerçekleme

Slayttaki ikinci gerçeklemede sayaçlar 0'dan başlar (ekrandan, 02:40:00):

```c
#define MAX 6

int intArray[MAX];
int front = 0;
int rear = -1;
int itemCount = 0;

int isEmpty() { return itemCount == 0; }

int isFull() { return itemCount == MAX; }

int size() { return itemCount; }

void enqueue(int data) {
   if(!isFull()) {
      if(rear == MAX-1) {
         rear = -1;
      }

      intArray[++rear] = data;
      itemCount++;
   }
}

int dequeue() {
   int data = intArray[front++];
   if(front == MAX) {
      front = 0;
   }
   itemCount--;
   return data;
}
```

Burada `front` 0'dan, `rear` -1'den ve `itemCount` 0'dan başlar. `isFull` ve `isEmpty` sayacın `MAX` ya da 0 olup olmadığına bakar. Enqueue'da kuyruk dolu değilse ve `rear` sondaysa `rear` -1 yapılır. Bunun nedeni atamanın `++rear` ile yapılmasıdır: önce artırma, sonra yazma. Böylece -1'den artan `rear` 0. gözden yazmaya başlar. Ardından sayaç artırılır. Dequeue'da `front` artırılarak değer alınır. `front` `MAX`'a ulaşırsa 0 yapılır, yani `front` da dairesel olarak döner.

Hoca bu kodda `isEmpty`'nin dequeue'da kullanılmadığını fark etti. Hoca mantığı anlatmak için kodu basit tuttuğunu, ama `MAX` mı `MAX-1` mi, büyük mü eşit mi gibi uç nokta kontrollerinin mutlaka gözden geçirilmesi gerektiğini söyledi.

## 15. Linkli Liste ile Kuyruk

Linkli liste ile teorik olarak sonsuz uzunlukta, pratikte adreslenebilen bellekle sınırlı bir kuyruk yapılabilir. İstenirse bir "full" sınırı konup örneğin en fazla 10 eleman kabul edilebilir.

### 15.1 Yapılar

Bir linkli liste için her zaman olduğu gibi bir düğüm yapısı gerekir: `data` ve `next`. Şekildeki örnekte A, B'yi, B de C'yi gösterir ve C son elemandır.

Kuyruk için ayrıca bir `struct` gerekir. Dizi gerçeklemesindeki üç değişken burada da tutulur:

- `int count`: eleman sayısı.
- `Node *front`: ilk dequeue edilecek düğüm.
- `Node *rear`: en son enqueue edilen düğüm.

Kuyruk yapısı aslında bir linkli listeyi iki işaretçiyle gösterir. `front`, dizideki front indisinin yaptığı işi yapar, ama işaretçiyle yapar. `rear` da kuyruğa en son eklenmiş düğümü gösterir. Temel fark, dizide indislerin sayı olarak, burada ise bellek adresi olarak tutulmasıdır.

### 15.2 init ve isEmpty

Başlangıçta `count` 0 yapılır, `front` ve `rear` NULL'dır. `isEmpty` için `q->rear == NULL` kontrolü yeterlidir: sonda eleman yoksa kuyruk boştur. Aynı kontrol `front` ile de yapılabilir.

### 15.3 enqueue

Algoritma:

1. Yeni bir düğüm oluşturulur ve içine değer yazılır (örneğin 4).
2. Kuyruk boşsa hem `front` hem `rear` bu düğümü gösterir, çünkü tek eleman vardır. Düğümün `next`'i NULL'dır.
3. Kuyruk boş değilse eski `rear` düğümünün `next`'i yeni düğüme bağlanır ve `rear` yeni düğümü gösterir. `front` değişmez.
4. Sayaç her seferinde artırılır.

Slayttaki kod (ekrandan, 02:45:00):

```c
void enqueue(Queue *q, int value){
    if (q->count < FULL){
        Node *tmp;
        tmp = malloc(sizeof(Node));
        tmp->data = value;
        tmp->next = NULL;
        if(!isempty(q)){
            q->rear->next = tmp;
            q->rear = tmp;
        }
        else{
            q->front = q->rear = tmp;
        }
        q->count++;
    }
    else{
        printf("List is full\n");
    }
}
```

İlk kontrol sayacın `FULL`'den küçük olup olmadığıdır. `FULL` başta `#define` ile 10 olarak tanımlanmıştır. Teorik olarak sonsuz bir kuyruk isteniyorsa bu kontrol kaldırılır. Hoca `malloc` dönüşünün tip dönüşümünün (cast) yazılmadığını, bunun bir uyarıya yol açabileceğini belirtti.

Dizi ile tek fark, gözlerin statik olmamasıdır. Her eleman geldiğinde önce düğümü oluşturulup değeri konur. Kuyruk boşsa `front` ve `rear` birlikte güncellenir, değilse sadece `rear` güncellenir.

### 15.4 dequeue

Dequeue'da ilk düğüm yok edilir. Algoritma:

1. İlk düğüm, değeri kaybolmasın diye geçici bir işaretçiyle tutulur.
2. Düğümün değeri döndürülmek üzere bir değişkene kopyalanır.
3. `front`, kendi `next`'ine bağlanır. Bu anda ilk düğüme kuyruk üzerinden erişim kaybolur.
4. Geçici işaretçi hâlâ o düğümü gösterdiği için düğüm `free` edilebilir.
5. Toplam eleman sayısı azaldığı için sayaç bir azaltılır.

Kodda kuyruğun adresi parametre olarak alınır. `Node *tmp` geçici işaretçisi tanımlanır ve dönüş değeri `n` olarak `q->front->data` alınır. Sonra `tmp = q->front` yapılır, `q->front = q->front->next` ile ilk düğüm atlanır, `count` azaltılır, `tmp` `free` edilir ve `n` döndürülür. Böylece bellekte erişilemeyen bir düğüm (dangling) kalmaz. <!-- BELİRSİZ: linkli kuyruk dequeue slaytının karesi yok; kod satırları altyazıdan kuruldu. -->

## 16. Kuyrukta İşlem Karmaşıklığı ve Soyut Veri Tipi

Sadece `rear` tutan basit dizi kullanılmadığında, yani dairesel dizi ya da linkli liste kullanıldığında karmaşıklıklar şöyledir (ekrandan, 02:50:00):

- **Enqueue $O(1)$:** düğüm oluşturup bağlamak ya da indisi artırıp değeri yazmak sabit sayıda işlemdir.
- **Dequeue $O(1)$:** değeri çekip düğümü yok etmek ya da değeri çekip indisi artırmak sabit sayıda işlemdir. Sayaçların artırılıp azaltılması da sabittir.
- **Peek $O(1)$:** `front`'taki elemanın değeri kuyruktan çıkarılmadan döndürülür.
- **isEmpty $O(1)$, isFull $O(1)$:** sayının 0 ya da $n$ olup olmadığına bakan tek bir kontrol yapılır.

Kuyruk da stack gibi çok verimlidir. Hangisinin seçileceği probleme bağlıdır: problem LIFO davranışıyla mı, FIFO davranışıyla mı daha iyi çözülüyor? Bu iki yapı birbirinden de üretilebilir. Örneğin stack kullanarak kuyruk ya da kuyruk kullanarak stack yapılabilir.

**Soru:** Stack'in ortasındaki elemanlara yazma yapamamamız gerekir, değil mi? Okuyabiliyoruz ama yazamıyoruz. Assembly'de bunu doğrudan yapabiliyorduk. **Cevap:** Elde bir dizi olduğu için herhangi bir indisteki değere gidip okumak da yazmak da teknik olarak mümkündür. Bütün işaretçiler elinizdedir, gidip 5. elemanı değiştirebilirsiniz. Ama önemli olan, stack'in bir **soyut veri tipi (abstract data type)** olmasıdır. Kullanıcıyı gerçekleme ayrıntılarından soyutlar. Kullanıcı sadece $O(1)$ sürede eleman ekleyip çekebilmelidir. Mantık gereği ortadaki eleman değiştirilmemelidir. Stack büyük olasılıkla hazır bir kütüphane olarak kullanılır ve ona sadece push ve pop yapılır. "Bir de 5. elemanı versen" denemez.

> **Ek bilgi (derste anlatılmadı):** C++'taki `std::stack` ve `std::queue` bu soyutlamaya örnektir. Bunlar ara elemanlara indisle erişim vermez. Sadece `push`, `pop` ve `top` (kuyrukta `front`) gibi uç işlemlerini sunar.

## Örnek Sorular

**1. (derste sözlü, 00:31:48; kod ekrandan, 00:35:00)** Aşağıdaki `peek` fonksiyonunda ne hata vardır?

```c
int peek() {
   return stack[top];
}
```

> **Çözüm:** Boş stack kontrolü yoktur. Stack boşken `top = -1` olduğu için `stack[-1]` okunur. Bu bir stack underflow'dur ve bellekteki ilgisiz bir değer döner. Önce `top == -1` olup olmadığı kontrol edilmelidir.

**2. (derste sözlü, 00:43:15)** "merhaba" stringini stack ile ters çevirme işleminin karmaşıklığı nedir?

> **Çözüm:** Her push ve pop $O(1)$'dir. $n$ karakter için $n$ push ve $n$ pop, yani $2n$ işlem yapılır. Toplam karmaşıklık $O(n)$'dir.

**3. (ekrandan, 00:50:00)** Verilen string'in palindrom olup olmadığını stack ile nasıl kontrol edersiniz?

> **Çözüm:** String karakter karakter stack'e push edilir. Sonra `i = 0..n-1` için `str[i] == pop()` ise sayaç artırılır. Sonunda sayaç uzunluğa eşitse string palindromdur. Karşılaştırma $n/2$'ye kadar da yapılabilir. Bu durumda tek uzunlukta ortadaki karakter atlanır.

**4. (ekrandan, 01:20:00)** `[ ( ) ] { }` ve `[ ( ( ) ]` ifadelerindeki parantezler dengeli midir?

> **Çözüm:** İlki dengelidir. Her kapama, pop edilen açmayla eşleşir ve sonda stack boştur. İkincisinde `]` geldiğinde stack'ten `(` çıkar ve eşleşme olmaz. Ayrıca sonda stack boş değildir. İfade dengeli değildir.

**5. (ekrandan, 01:30:00)** `3 + 2 * 5 + 1` ifadesini postfix'e çevirin ve değerini bulun.

> **Çözüm:** Postfix: `3 2 5 * + 1 +`. İşleme: $2 \cdot 5 = 10$, $3 + 10 = 13$, $13 + 1 = 14$. Soldan sağa saf işlem ($3+2=5$, $5\cdot5=25$, $25+1=26$) yanlış sonuç verir.

**6. (derste sözlü, 01:31:51)** `a / b - c + d * e - a * c` ifadesini tam parantezleme yoluyla postfix'e çevirin.

> **Çözüm:** $(((a/b)-c)+(d*e))-(a*c)$ biçiminde parantezlenir. Operatörler kapanış parantezlerine taşınıp parantezler silinince `a b / c - d e * + a c * -` elde edilir.

**7. (ekrandan, 01:45:00)** `a * ( b + c ) / d` ifadesini stack ile postfix'e çevirin.

> **Çözüm:** `a b c + * d /` (adımlar Bölüm 10.3'teki tabloda).

**8. (ekrandan, 01:50:00)** `6 2 / 3 - 4 2 * +` postfix ifadesini işleyin.

> **Çözüm:** $6/2 = 3$, $3 - 3 = 0$, $4 \cdot 2 = 8$, $0 + 8 = 8$. Sonuç 8'dir. Infix karşılığı `6 / 2 - 3 + 4 * 2`'dir.

**9. (ekrandan, 01:55:00 ve 02:00:00)** `4^2*3-3+8/4/(1+1)` ifadesini postfix'e çevirip işleyin.

> **Çözüm:** Postfix: `4 2 ^ 3 * 3 - 8 4 / 1 1 + / +`. İşleme: 16, 48, 45, $8/4=2$, $1+1=2$, $2/2=1$, $45+1=46$. Sonuç 46'dır.

**10. (ekrandan, 02:30:00)** 10 gözlü dairesel kuyrukta `front = 6`, `rear = 9`, `size = 4` iken (değerler 2, 3, 5, 6) `enqueue(10)` yapılırsa yeni durum ne olur?

> **Çözüm:** `rear` artırılınca `MAXSIZE`'a ulaşır ve 0'a döner. 10 değeri 0. göze yazılır. Yeni durum: `front = 6`, `rear = 0`, `size = 5`. Kaydırma yapılmaz.

**11. (derste sözlü, 02:37:35)** Dairesel kuyrukta dequeue edilen göze NULL ya da 0 atamak gerekir mi?

> **Çözüm:** Gerekmez. `front`, `rear` ve `size` doğru tutulduğu sürece o gözdeki eski değer kullanılmaz. İstenirse temizlik için sıfırlanabilir.

**12. (derste sözlü, 02:51:19)** Stack dizi ile gerçeklendiğinde ortadaki elemanlar değiştirilebilir mi?

> **Çözüm:** Teknik olarak dizi indisiyle değiştirilebilir. Ama stack soyut veri tipidir ve sadece tepedeki elemana push ve pop ile erişime izin verir. Ortadaki elemana müdahale stack mantığına aykırıdır.

## Dersin Toparlaması

Bu derste iki temel doğrusal veri yapısı görüldü. Stack tek uçtan erişilen LIFO yapısıdır. Dizi ile `top` indisi üzerinden, linkli liste ile listenin başına ekleme ve baştan silme yoluyla gerçeklenir. Bütün işlemleri $O(1)$'dir. Overflow ve underflow'u önlemek için `isFull` ve `isEmpty` kontrolleri şarttır. Stack'in gücü uygulamalarda görüldü: string ters çevirme, tek sayaçla palindrom kontrolü, parantez dengesi kontrolü, infix ifadeyi operatör stack'iyle postfix'e çevirme ve postfix ifadeyi terim stack'iyle soldan sağa tek geçişte işleme.

Queue iki uçlu FIFO yapısıdır. Düz dizi ile gerçeklendiğinde dequeue sırasında kaydırma gerektiği için $O(n)$ maliyetlidir. Dairesel kuyrukta `front`, `rear` ve `size` ile indisler başa döndürülür ve bütün işlemler $O(1)$'e iner. Linkli liste ile kuyruk `front` ve `rear` işaretçili bir yapı ile kurulur. Her iki yapı da soyut veri tipidir. Hangisinin seçileceği, problemin LIFO mu yoksa FIFO mu davranış istediğine bağlıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
