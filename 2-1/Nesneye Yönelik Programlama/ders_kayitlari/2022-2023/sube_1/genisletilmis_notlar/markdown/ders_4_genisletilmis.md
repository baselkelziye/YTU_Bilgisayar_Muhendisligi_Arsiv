# Ders 4 Genişletilmiş Notu: Metot Parametreleri, Kontrol Akışı ve Nesneler Arası İlişkiler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Dersin Tekrarı: Önemli Sınıflar ve Konsol Girdi/Çıktısı
- 2. Metot Parametreleri: Call by Value ve Call by Value of References
- 3. Aynı Metot İçinde Takas: İlkel Değerler ve Referanslar
- 4. Dizilerin Metoda Geçirilmesi
- 5. Kontrol Akışı: Karar Yapıları ve Döngüler
- 6. Nesneler Arası İlişkiler: Association ve Dependency
- 7. Tek Yönlü Association'ın Kodlanması: Person ve Car
- 8. Sıralama Diyagramı
- Örnek Sorular

## 1. Önceki Dersin Tekrarı: Önemli Sınıflar ve Konsol Girdi/Çıktısı

Ders, Eclipse ortamının kullanımına kısa bir hatırlatmayla başlar. Hocanın paylaştığı kod projesi Eclipse'e içe aktarılınca (import) "Project Explorer" bölümünde görünür; herhangi bir sınıf dosyası açılıp değiştirilebilir, çalıştırıldığında sonuç "Console" bölümünde görülür. Ekranda projede `nyp01c`, `nyp01d`, `nyp01e`, `nyp02`, `nyp03`, `nyp03b`, `nyp04` gibi paketler ve derste geçen `MethodParametersTest1/2/3`, `Person`, `Car`, `MainProgram01` dosyaları görülür (ekrandan, 00:05:00 ve 00:20:00). Hoca, derste anlatılan her şeyin bu kodlarla denenmesini özellikle istedi.

Önceki dersten hatırlatılanlar şunlardır. Her ilkel (primitive) veri tipinin Java yazılım geliştirme kitiyle gelen bir sarmalayıcı (wrapper) sınıfı vardır. Bunların yanında `String`, `Math` ve `Random` sınıfları da önemlidir. Her biri için ayrı bir slaytta metotları gösterilmişti.

> **Hocanın vurgusu:** Bu sınıfların metotları denenerek öğrenilmelidir; sınavda bu sınıflarla ilgili bilgi sorulabilir.

> **Ders sonrası not:** Hoca bu sınıfların genelde `java.util` paketinde olduğunu söyledi. `Scanner` ve `Random` `java.util` paketindedir; `String`, `Math` ve sarmalayıcı sınıflar ise `java.lang` paketindedir (bu paket otomatik içe aktarılır).

### 1.1 Konsola yazma ve konsoldan okuma

`System.out` ile konsola yazılır; `println` ve `print` metotları bunun içindir. Kullanıcıdan bilgi almak için `Scanner` nesnesi kullanılır. Slayttaki bilgiler şunlardır (ekrandan, 00:10:00):

- `java.util.Scanner` sınıfıyla girdi işlemleri JDK 5.0 ve sonrasında vardır.
- Başlatma: `Scanner in = new Scanner(System.in);`
- `System.in`, `java.io.InputStream` tipinde `public static` bir üyedir.
- Tek seferde bir eleman okuyan metotlar: `String nextLine()`, `int nextInt()`, `float nextFloat()`, ...

Hoca `System.in`'i klavye ile fiziksel bellek, yani program arasında bir kanal olarak düşünmeyi önerdi. `new Scanner(System.in)` bu kanalı kuran nesneyi oluşturur, referansı da yerel `in` değişkenine atanır; bundan sonra nesneye bu referansla erişilir. Scanner ile iş bitince `close()` metodu çağrılarak kanal kapatılmalıdır.

Slayttaki örnek (ekrandan, 00:10:00):

```java
package nyp01c;
import java.util.Scanner;
public class ConsoleIOv1 {
   public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      System.out.print("What is your name? ");
      String name = in.nextLine();
      System.out.print("How old are you? ");
      int age = in.nextInt();
      System.out.println("Hello, " + name +
         ". Next year, you'll be " + (age + 1) + ".");
      in.close();
   }
}
```

`nextLine()` kullanıcının girdiği metni `String` olarak, `nextInt()` ise tam sayı olarak döndürür; değerler yerel değişkenlere atanıp ekrana yazılır.

### 1.2 `nextInt()` sonrasında `nextLine()` sorunu

Önceki derste söylenen bir uyarı yinelendi: önce `nextInt()` ile bir sayı, hemen ardından `nextLine()` ile bir metin okunmak istenirse ilk `nextLine()` kullanıcının metnini almaz. Bu yüzden araya, sonucu hiçbir değişkene atanmayan bir `nextLine()` çağrısı konur; metin ondan sonraki `nextLine()` ile okunur. Bu, yalnız önce tam sayı sonra metin okunan durumlar için gereklidir.

> **Ders sonrası not:** Hoca bunu Scanner sınıfındaki bir hataya (bug) karşı geçici çözüm olarak anlattı. Büyük olasılıkla daha doğru açıklama şudur: `nextInt()` yalnız sayıyı okur ve kullanıcının bastığı Enter'ın ürettiği satır sonunu tamponda bırakır; ilk `nextLine()` bu boş satırı okur. Bu bir hata değil, metotların tasarımından kaynaklanan bir davranıştır.

### 1.3 Tam bir sınıf örneği

Hoca önceki derste gösterilen tam bir sınıf örneğini hatırlattı: `private` tanımlı üye alanlar, bu alanlar için getter ve setter metotları, tek parametreli bir yapıcı (constructor), hiçbir şey döndürmeyen (`void`) ve konsola bir şey yazan bir metot ve bir `main` metodu. `main` içinde bir Scanner nesnesi oluşturulur, kullanıcıdan bilgi istenir, bu bilgiyle tek parametreli yapıcı çağrılarak bir `Car` nesnesi oluşturulur ve referansı `Car` tipindeki yerel değişkene atanır; ardından nesnenin `introduceSelf` metodu çağrılır. En sonda Scanner nesnesinin `close()` metodu çağrılır.

## 2. Metot Parametreleri: Call by Value ve Call by Value of References

Slayt başlığı "Method Parameters and Control Flow" (ekrandan, 00:15:00). Java'da sekiz ilkel veri tipi vardır (int, double, float, char, byte vb.). Bunların dışında ilkel olmayan, karmaşık veri tipleri de vardır.

- Parametre ilkel tipteyse Java **call by value** kullanır: metoda değerin kendisi kopyalanarak gönderilir.
- Parametre ilkel olmayan bir tipteyse Java **call by value of references** kullanır: metoda referansın değeri kopyalanarak gönderilir.

Bu fark `MethodParametersTest1` sınıfıyla gösterildi.

### 2.1 `MethodParametersTest1` sınıfı

Ekrandaki kod (ekrandan, 00:25:00, 00:20:00 ve 00:30:00):

```java
package nyp01e;

@SuppressWarnings("all")
public class MethodParametersTest1 {
    private Integer wrapI, wrapJ;

    public void ilkelDuzenle( int x ) { x++; }
    public void sarmalayiciDuzenle( Integer x ) { x=x+1; }
    public void ilkelDegistir( int x, int y ) {
        int temp;
        temp = x;
        x = y;
        y = temp;
    }
    public void sarmalayiciDegistir( Integer x, Integer y ) {
        Integer temp; temp = x; x = y; y = temp;
    }
    public void sarmalayiciDegistirAlt(Integer x, Integer y) {
        Integer temp;
        temp = new Integer(x);
        x = new Integer(y);
        y = new Integer(temp);
    }
    public void swapForReal( ) {
        Integer temp = wrapI;
        wrapI = wrapJ;
        wrapJ = temp;
    }
    public static void main(String[] args) {
        MethodParametersTest1 test = new MethodParametersTest1();
        test.tryMe();
    }
    public void tryMe() {
        int count = 3;
        System.out.println("Before : " + count );
        this.ilkelDuzenle(count);
        System.out.println("After: " + count );

        Integer wrap = 5;
        System.out.println("Before : " + wrap );
        this.sarmalayiciDuzenle(wrap);
        System.out.println("After: " + wrap );

        int count1 = 1, count2 = 2;
        System.out.println("Before : " + count1 + ", " + count2 );
        this.ilkelDegistir(count1, count2);
        System.out.println("After: " + count1 + ", " + count2 );

        Integer wrap1 = 1;
        Integer wrap2 = 2;
        System.out.println("Before : " + wrap1 + ", " + wrap2 );
        this.sarmalayiciDegistir(wrap1, wrap2);
        System.out.println("After: " + wrap1 + ", " + wrap2 );

        System.out.println("Before : " + wrap1 + ", " + wrap2 );
        this.sarmalayiciDegistirAlt(wrap1, wrap2);
        System.out.println("After: " + wrap1 + ", " + wrap2 );
        // ... (wrapI = 3; wrapJ = 5; yazdırma; swapForReal(); yazdırma)
    }
}
```

<!-- BELİRSİZ: tryMe metodunun swapForReal bölümü karelerde görünmüyor; son satırdaki yorum hocanın anlatımından kuruldu, tam kod ve yazdırma biçimi doğrulanamadı. -->

Konsoldaki çıktının görünen kısmı (ekrandan, 00:30:00):

```text
Before : 3
After: 3
Before : 5
After: 5
Before : 1, 2
After: 1, 2
Before : 1, 2
After: 1, 2
Before : 1, 2
After: 1, 2
```

Eclipse, `new Integer(...)` kullanımını üstü çizili gösterir (ekrandan, 00:20:00).

> **Ek bilgi (derste anlatılmadı):** `Integer(int)` yapıcısı Java 9'dan beri "deprecated" (kullanımdan kaldırılması önerilen) olarak işaretlidir; Eclipse'in üstünü çizmesi bundandır. Yerine `Integer.valueOf(x)` ya da doğrudan autoboxing (`Integer t = x;`) kullanılır.

Bu örnekleri yerel derleyiciyle derleyip çalıştırma imkânı olmadı; çıktılar ekrandaki konsoldan alınmıştır.

`main` metodunda önce sınıfın bir nesnesi oluşturulur ve referansı `test` değişkenine atanır. Sonra bu nesnenin `tryMe()` metodu çağrılır. `tryMe()` sınıfın bir metodu olduğundan, sınıftan oluşturulan her nesnede bu metot da bulunur.

### 2.2 İlkel parametre: `ilkelDuzenle`

`count = 3` önce yazılır: `Before : 3`. Sonra `ilkelDuzenle(count)` çağrılır. Parametre ilkel tipte olduğundan Java call by value yapar: 3 değeri metodun yerel `x` değişkenine kopyalanır. `x++` ile yerel `x` 4 olur, ama bu yalnız metodun içindeki yerel değişkendir. Geri dönüldüğünde `count` hâlâ 3'tür: `After: 3`.

### 2.3 Sarmalayıcı parametre: `sarmalayiciDuzenle`

`Integer wrap = 5;` satırında sağ tarafta bir tam sayı, sol tarafta `Integer` tipinde bir değişken vardır. Derleyici bundan bir `Integer` nesnesi oluşturmak istendiğini anlar ve bunu bizim yerimize yapar; nesnenin referansını `wrap`'e atar. Buna **boxing (autoboxing)** denir.

`sarmalayiciDuzenle(wrap)` çağrılınca referansın değeri yerel `x`'e kopyalanır; `x` de 5 değerli nesneyi gösterir. `x = x + 1` satırında değer 6 olur ve derleyici yeni bir `Integer` nesnesi oluşturmak istendiğini anlar: 6 değerli yeni bir nesne oluşturulur ve yerel `x` artık onu gösterir. Ama `wrap` hâlâ 5 değerli nesneyi gösterir; o nesnenin değeri değişmemiştir. Bu yüzden çıktı `Before : 5`, `After: 5` olur.

### 2.4 İki değeri takas etmek: `ilkelDegistir`

`count1 = 1`, `count2 = 2` önce yazılır. `ilkelDegistir` metoduna değerler kopyalanır. Metot yerel bir `temp` tanımlar, `x`'i `temp`'e, `y`'yi `x`'e, `temp`'i `y`'ye atar; böylece metodun kapsamı içinde `x` ve `y` takas edilir. Ama `count1` ve `count2` değişmez; çıktı `1, 2` olarak kalır.

### 2.5 Sarmalayıcılarla takas: `sarmalayiciDegistir` ve `sarmalayiciDegistirAlt`

`Integer wrap1 = 1; Integer wrap2 = 2;` satırlarında yine autoboxing yapılır. `sarmalayiciDegistir(wrap1, wrap2)` içinde `x`, `y` ve `temp` referansları kullanılır ve metodun kapsamında takas edilir. Geri dönüldüğünde `wrap1` ve `wrap2` hâlâ aynı nesneleri gösterir; çıktı `1, 2` olur.

> **Ders sonrası not:** Hoca bu metotta derleyicinin `x`, `y` ve `temp` için üç ayrı nesne oluşturduğunu söyledi. Büyük olasılıkla doğrusu: `sarmalayiciDegistir` içinde hiç yeni `Integer` nesnesi oluşturulmaz; `temp = x; x = y; y = temp;` satırları yalnız referans değerlerini yerel değişkenler arasında kopyalar. Sonuç (çağıranın değişmemesi) hocanın söylediğiyle aynıdır.

`sarmalayiciDegistirAlt` aynı işi yapar, ama bu kez autoboxing'i derleyiciye bırakmak yerine nesneler `new Integer(...)` ile açıkça oluşturulur. Sonuç yine aynıdır: `1, 2`.

### 2.6 Gerçek takas: `swapForReal`

Son metot, sınıfın üye alanları olan `wrapI` ve `wrapJ`'yi kullanır. Hocanın anlatımına göre `wrapI`'ye 3, `wrapJ`'ye 5 atanır; derleyici her biri için bir `Integer` nesnesi oluşturup referanslarını bu alanlara atar. Önce 3 ve 5 yazılır. `swapForReal()` içinde `wrapI`'nin referans değeri `temp`'e, `wrapJ`'nin referans değeri `wrapI`'ye, `temp`'in değeri `wrapJ`'ye atanır. Bu kez değişen, metodun yerel değişkenleri değil, nesnenin üye alanlarıdır. Geri dönülüp yazıldığında `wrapI` 5 değerli nesneyi, `wrapJ` 3 değerli nesneyi gösterir.

## 3. Aynı Metot İçinde Takas: İlkel Değerler ve Referanslar

`MethodParametersTest2` sınıfı (ekrandan, 00:35:00):

```java
package nyp01e;

public class MethodParametersTest2 {
    public void tryMe( ) {
        int x = 1, y = 2;
        System.out.println("Before : " + x + ", " + y );
        int temp;
        temp = x;
        x = y;
        y = temp;
        System.out.println("After: " + x + ", " + y );

        Integer sarma1 = 3;
        Integer sarma2 = 5;
        System.out.println("Before : " + sarma1 + ", " + sarma2 );
        Integer gecici = sarma1;
        sarma1 = sarma2;
        sarma2 = gecici;
        System.out.println("After: " + sarma1 + ", " + sarma2 );
    }
    public static void main(String[] args) {
        MethodParametersTest2 test = new MethodParametersTest2();
        test.tryMe();
    }
}
```

Çıktı (ekrandan, 00:35:00):

```text
Before : 1, 2
After: 2, 1
Before : 3, 5
After: 5, 3
```

İlk bölümde `x` ve `y` ilkel değişkenlerdir; `temp` aracılığıyla değerleri gerçekten takas edilir.

İkinci bölümde `sarma1` 3 değerli, `sarma2` 5 değerli `Integer` nesnelerini gösterir (autoboxing). `Integer gecici = sarma1;` satırında `sarma1`'in referans değeri `gecici`'ye atanır; artık ikisi de 3'ü gösterir. `sarma1 = sarma2;` satırından sonra `sarma1` ve `sarma2` aynı nesneyi, yani 5'i gösterir. `sarma2 = gecici;` ile `sarma2` 3'ü gösterir. Burada değişen nesnelerin değerleri değil, referansların değerleridir.

### 3.1 Referansı bir adres gibi düşünmek

Hoca farkı anlatmak için kodun içine yorum satırları yazdı (ekrandan, 00:40:00):

```java
Integer sarma1 = 3;
//sarma1 = "0x001233"
//"0x001233"  ===>  (value(3), method1, method2)
//sarma1.method1();
```

Yani `sarma1` örneğin `0x001233` gibi bir değer taşıyan bir referanstır. Bu referans fiziksel bellekte bir nesneyi gösterir; nesnenin içinde değer (3) ve metotlar (method1, method2, ...) vardır. Nesnenin bir metodu çağrılmak istendiğinde `sarma1.method1()` gibi bu referans kullanılır. "Referansın değerini değiştirmek", bu referansı başka bir değişkene atamaktır: atama bitince `gecici` de aynı nesneyi gösterir. İlkel tiplerde ise değişkenin kendisindeki değer (1 ya da 2) değişir.

## 4. Dizilerin Metoda Geçirilmesi

`MethodParametersTest3` sınıfı (ekrandan, 00:45:00):

```java
package nyp01e;

public class MethodParametersTest3 {
    public static void main(String[] args) {
        int[] dizi = { 1, 2, 3, 4, 5 };
        LowHighSwap.doIt( dizi );
        for( int j = 0; j < dizi.length; j++ )
            System.out.print( dizi[j] + " " );
    }
}

class LowHighSwap {
    static void doIt( int[] z ) {
        int temp = z[ z.length - 1 ];
        z[ z.length - 1 ] = z[ 0 ];
        z[ 0 ] = temp;
    }
}
/* Using static has nothing to do with the
 * "call-by-value-of-references" issue. */
```

Çıktı (ekrandan, 00:45:00): `5 2 3 4 1`

### 4.1 Diziyi tanımlamanın yolları

Hoca bir tam sayı dizisinin farklı yollarla tanımlanabileceğini gösterdi: `new int[5]` ile dizi oluşturulup elemanlar tek tek atanabilir (`dizi[0] = 1; dizi[1] = 2; ...`) ya da Java'nın kolaylaştırılmış sözdizimiyle `int[] dizi = {1, 2, 3, 4, 5};` yazılabilir. İkinci yazımda derleyici, boyutu 5 olan bir dizi oluşturulmak istendiğini anlar ve değerleri yerleştirir.

> **Ders sonrası not:** Hoca bu kısa yazımda derleyicinin autoboxing yaptığını söyledi. Büyük olasılıkla doğrusu: `{1, 2, 3, 4, 5}` bir dizi başlatıcısıdır (array initializer); `int` elemanlar nesneye dönüştürülmez, yani autoboxing yoktur.

### 4.2 Bir dosyada birden çok sınıf

Şimdiye kadar her `.java` dosyasında tek bir `public` sınıf görülmüştü. Bir dosyada birden çok sınıf olabilir, ama yalnız bir tane `public` sınıf olabilir ve dosyanın adı bu `public` sınıfın adı olmalıdır (burada `MethodParametersTest3.java`). Ek sınıflar, o sınıfın işine yarayan yardımcı sınıflar olarak eklenebilir; `LowHighSwap` böyle bir sınıftır.

### 4.3 Statik metot

`LowHighSwap` sınıfının tek metodu `doIt` statiktir. Statik metodu çağırmak için sınıfın nesnesini oluşturmaya gerek yoktur; metot doğrudan `LowHighSwap.doIt(dizi)` diye çağrılır. Metot bir değer döndürmez (`void`) ve girdi olarak bir tam sayı dizisi alır. Kodun sonundaki yoruma göre `static` kullanılmasının "call by value of references" konusuyla ilgisi yoktur.

### 4.4 Dizi bir nesne gibidir

Bir dizi oluşturulduğunda JVM fiziksel bellekte bir alan ayırır ve bu alanı gösteren bir referans değeri üretir. Hoca bunu kodun içine yorumla yazdı (ekrandan, 01:05:00):

```java
int[] dizi = { 1, 2, 3, 4, 5 };
//  dizi ="0XA0203034" ==>  (5,2,3,4,1) (memory allocation for int array)
...
static void doIt( int[] z ) {
// z = "0XA0203034"
```

`dizi` bu bellek alanının referansını tutar. `doIt(dizi)` çağrısında referansın değeri `z`'ye kopyalanır; artık `z` de aynı diziyi gösterir. Bu yüzden metot içinde dizi elemanlarına yapılan değişiklik çağıranda da görülür.

> **Ders sonrası not:** Hoca `doIt` içinde aynı boyutta başka bir dizi oluşturulduğunu söyledi; ekrandaki kodda yeni bir dizi oluşturulmaz, `z` yalnız `dizi` ile aynı diziyi gösterir. Hocanın sonraki anlatımı da bununla uyumludur.

### 4.5 `doIt` adım adım

- Dizinin uzunluğu `z.length = 5`; indisler 0'dan başlar, son indis `5 - 1 = 4`'tür.
- `temp = z[4] = 5`.
- `z[4] = z[0] = 1`; dizi `{1, 2, 3, 4, 1}` olur.
- `z[0] = temp = 5`; dizi `{5, 2, 3, 4, 1}` olur.
- `main`'deki `for` döngüsü `dizi`'nin elemanlarını aralarına boşluk koyarak yazar: `5 2 3 4 1`. `dizi` hâlâ aynı diziyi gösterdiği için ilk ve son elemanın değişmiş olduğu görülür.

Teneffüsten sonra hoca konuyu şöyle bağladı: dizi argümanıyla metot çağırmak, ilkel olmayan tiplerle metot çağırmakla aynıdır; call by value of references kullanılır. Dizinin elemanları ister ilkel (int, float, double) ister karmaşık tipte olsun, dizi oluşturmak bellekteki bir alanı gösteren bir nesne referansı oluşturmaktır.

## 5. Kontrol Akışı: Karar Yapıları ve Döngüler

Slayt "Altering the Control Flow" (ekrandan, 01:10:00). Bu yapılar Java'da da benzer sözdizimiyle vardır; slaytta kısa bir özet verilir.

### 5.1 `if` yapısı

```text
if (condition) {...} else if (condition) {...} ... else {...}
```

`if`'ten sonra bir koşul ve gövde gelir. İstenirse `else if` ile ek koşullar ve onların gövdeleri yazılır; birden çok `else if` olabilir. En sonda `else` gelir. Çoğu zaman yalnız `if` ve `else` görülür: koşul sağlanırsa JVM `if` gövdesini, sağlanmazsa `else` gövdesini çalıştırır. `else` için koşul yazılmaz.

> **Ders sonrası not:** Slaytta `else (condition) {...}` yazılıdır; Java'da `else` koşul almaz, hoca da anlatımında `else` için koşul yazılmadığını belirtti.

Koşul kısmı için:

- Karşılaştırma işleçleri: `<`, `>`, `<=`, `>=`, `==`, `!=`
- Mantıksal işlemlerde çift işleç kullanılır: `&&` (ve), `||` (veya)

### 5.2 Döngüler

```java
for( initialStatement; conditionStatement; incrementStatement ) { ... }
while( condition ) { ... }
do { ... } while( condition );
switch / case ...
```

- `for`: başlangıç kısmında genelde döngü değişkenine ilk değer atanır; artırım kısmında bu değişken artırılır ya da azaltılır; koşul kısmı `if`'teki koşul gibidir. Koşul sağlandığı sürece JVM gövdeyi tekrar çalıştırır.
- `while`: tek bir koşul vardır. JVM gövdeyi çalıştırmadan önce koşulu denetler; koşul doğru olduğu sürece gövde çalışır.
- `do-while`: gövde, koşul denetlenmeden önce bir kez çalışır; sonra koşul denetlenir ve sağlandığı sürece gövde tekrar çalışır.
- `switch / case`: bir koşul ve bu koşulun alabileceği, `case` anahtar sözcüğüyle tanımlanmış değerler vardır; koşul hangi değere uyuyorsa o `case`'in gövdesi çalışır.

Hoca bu yapıların örneklerinin paylaştığı kodlarda bulunduğunu, sınıfların bulunup her döngünün ve `if` yapısının denenmesi gerektiğini söyledi.

## 6. Nesneler Arası İlişkiler: Association ve Dependency

Nesneye yönelik programlarda nesneler, programın işlevini tamamlamak için birbirine mesaj gönderir. Mesaj göndermek, bir nesnenin başka bir nesnenin metodunu çağırmasıdır; nesneye yönelik programlama dünyasında metot çağrısına "mesaj gönderme" de denir. Nesneler arasında bu çağrıları mümkün kılan ilişkiler kurulur. İlişki türleri:

- Association (ilişkilendirme)
- Dependency (bağımlılık)
- Aggregation
- Composition
- Inheritance (kalıtım)

Bu derste ilk ikisi işlendi; diğerleri sonraki derslere kaldı.

### 6.1 Association

Slayt (ekrandan, 01:15:00):

- Association'ın özü **sahipliktir** (ownership).
- Mesaj gönderebilen nesne, mesajın alıcısını bir üye alan (member field) olarak tutar.
- Örnek: bir müşteri ve siparişleri. İlişkinin mantıksal adı ve çoklukları da diyagramda gösterilir.

UML diyagramı (metin olarak):

```text
+----------+  1     gives     *  +-------+
| Customer |-------------------->| Order |
+----------+                     +-------+
```

Bir müşteri sıfır ya da daha çok sipariş verebilir. Müşteri siparişi verir, ama bir anlamda sipariş nesneleri müşteri nesnesine aittir. Okun Order tarafındaki `*` "sıfır ya da daha çok", Customer tarafındaki `1` "bir" demektir.

> **Hocanın vurgusu:** Association'dan söz edildiğinde her zaman sahiplik düşünülmelidir. "İkinci nesne birinci nesneye ait midir?" sorusu sorulur; mantıklıysa ilişki association'dır.

UML'de association şöyle gösterilir: A'dan B'ye düz çizgili bir ok, "A, B'ye sahiptir" demektir. Yani A'nın örnekleri B'nin örneklerine mesaj gönderebilir, başka bir deyişle B'nin metotlarını çağırabilir. Burada sınıflar ayrıntısız gösterilmiştir: normalde sınıf gösterimi üç bölümlüdür (ad, üye alanlar, üye metotlar), ama ayrıntılar gizlenip yalnız sınıf adı bir dikdörtgen içinde yazılabilir.

Association iki yönlü de olabilir: A, B'ye ve B, A'ya mesaj gönderebilir. O durumda A sınıfında B'nin, B sınıfında da A'nın örnekleri bulunabilir. Okun yönü önemlidir, çünkü hangi nesnenin hangisine mesaj gönderebileceğini söyler. Okun iki ucundaki çokluklar da önemlidir.

### 6.2 Çokluklar

Hoca sol tarafı 1 kabul ederek sağ taraftaki çoklukları açıkladı:

| Çokluk | Anlamı |
|---|---|
| `*` | sıfır ya da daha çok |
| `1..*` | bir ya da daha çok |
| `1` | yalnız bir |
| `1..11` | birden on bire kadar |

### 6.3 Gizli bilgi

Slayt (ekrandan, 01:20:00): ilişki çizgi ve oklarla gösteriliyorsa sınıf içindeki ayrıntılar yazılmayabilir. Aşağıdaki iki diyagram aynıdır:

```text
Diyagram 1:
+----------+  1     gives     *  +-------+
| Customer |-------------------->| Order |
+----------+                     +-------+

Diyagram 2:
+-----------------------+  1          *  +-------+
| Customer              |--------------->| Order |
+-----------------------+                +-------+
| - orders[] : Order    |
+-----------------------+
```

İkinci gösterimde sınıf üç bölümlüdür: adı, üye alanları (`- orders[] : Order`) ve metotlar (burada yazılmamış). İkisi de geçerli bir association gösterimidir; birinde ayrıntılar gizlenmiş, ötekinde gösterilmiştir. Association'da ikinci sınıf, birinci sınıfın üye alanlarında geçer; sipariş nesneleri müşteri nesnesinin üye alanında olduğu için müşteriye aittir.

### 6.4 Dependency

Slayt (ekrandan, 01:20:00):

- Dependency'nin özü, **bir metodun parametresi olmak** ya da **geçici kullanımdır**; sahiplik yoktur.
- Gösterim:

```text
+-------------------+               +---+
|         A         |               |   |
+-------------------+ - - - - - - ->| B |
| + aMethod( b : B )|               |   |
+-------------------+               +---+
```

"A, B'ye bağımlıdır" demek, A'nın örneklerinin `aMethod` gövdesinde B'nin örneklerine mesaj gönderebilmesi demektir.

Dependency'de ikinci sınıf üye alanlarda değil, yalnız birinci sınıfın bir metodunda geçer: metodun argümanlarında, gövdesinde, yapıcıda ya da `main` metodunda; hangisi olduğu fark etmez. Ok yine birinci sınıftan (ikinci sınıftan söz eden metotları içeren sınıftan) ikinciye gider, ama bu kez düz değil, **kesikli** bir oktur.

## 7. Tek Yönlü Association'ın Kodlanması: Person ve Car

### 7.1 Sınıf diyagramı

Slayt "Coding the Relations Between Objects - Association: One Way" (ekrandan, 01:25:00). Her kişinin bir arabası olabildiği bir alan modeli (domain model) ve bu modeli kullanan, çalıştırılabilmesi için `main` metodu olan bir program kurulur. Slayta göre alan modeli ile program farklı paketlerde durmalıdır.

Dış dikdörtgen paketi gösterir (`nyp02`); içinde üç sınıf vardır. Her sınıf üç bölümlüdür:

| Sınıf | Üye alanlar | Üye metotlar |
|---|---|---|
| Person | `- name : String`, `- car : Car` | `+ Person( name : String )`, `+ getName() : String`, `+ getCar() : Car`, `+ setCar( Car )`, `+ introduceSelf() : String` |
| Car | `- plate : String` | `+ Car( String )`, `+ getPlate() : String` |
| MainProgram01 | (yok) | `+ main( String[] )` |

İlişkiler:

- Person `1` —owns→ `0..1` Car: düz ok, association. Bir kişi nesnesi sıfır ya da bir araba nesnesine sahip olabilir.
- MainProgram01 - - -> Person ve MainProgram01 - - -> Car: kesikli ok, dependency. `main` metodunda hem `Person` hem `Car` sınıfından söz edildiği için MainProgram01'in nesneleri bu iki sınıfın varlığına bağımlıdır. Kesikli ok bağımlı olunan sınıfı gösterir.

Slaytta iki soru da yer alır: "Neden association'da 0..1?" ve "Gizli bilgi: Car sınıfının yapıcısına bakın." (Bkz. Örnek Sorular.)

### 7.2 `Car` ve `Person` sınıfları

`Car` sınıfında `String` tipinde bir üye alan (`plate`) ve iki metot vardır: yapıcı ve `getPlate()`.

`Person` sınıfının kodu (ekrandan, 01:30:00):

```java
package nyp02;
public class Person {
   private String name;
   private Car car;

   public Person( String name ) {
      this.name = name;
   }
   public String getName( ) { return name; }
   public Car getCar( ) { return car; }
   public void setCar( Car car ) { this.car = car; }

   public String introduceSelf( ) {
      String intro;
      intro = "Hello, my name is " + getName();
      if( car != null )
         intro += "and I have a car with license plate "
            + car.getPlate()+ ".";
      return intro;
   }
}
```

Slaytta `if( car != null )` satırı "Attention!" notuyla işaretlidir.

Üye alan bölümünde iki alan vardır: biri `String`, öteki ilkel olmayan `Car` tipindedir. Bu satırlarda yalnız değişkenler tanımlanır; ne `String` ne de `Car` nesnesi oluşturulur. Ardından yapıcı, `name` için getter, `car` için getter ve setter ve sıradan bir metot olan `introduceSelf()` gelir.

`introduceSelf()` önce `String` tipinde yerel bir değişken tanımlar ve ona `"Hello, my name is " + getName()` değerini atar. Sonra `car` üye alanının gerçekten bir nesneyi gösterip göstermediğini denetler. `car` tanımlanmıştır, ama ona bir `Car` nesnesinin referansı atanmamış olabilir. `null` değilse `if` gövdesi çalışır: `car` nesnesinin `getPlate()` metodu çağrılır, plaka metne eklenir. Son olarak metin döndürülür.

> **Hocanın vurgusu:** Bir nesneyi gösterip göstermediği bilinmeyen bir referans üzerinden metot çağırmadan önce `null` denetimi yapılmalıdır.

> **Ek bilgi (derste anlatılmadı):** Slayttaki kodda `"Hello, my name is " + getName()` ile `"and I have ..."` arasında boşluk yoktur; büyük olasılıkla çıktıda ad ile "and" bitişik yazılır. `null` bir referans üzerinden metot çağrılsaydı `NullPointerException` oluşurdu; `if` denetimi bunu önler.

### 7.3 `MainProgram01` akışı

Hocanın anlatımına göre `main` metodunda sırasıyla şunlar yapılır:

- `Person` tipinde bir değişken tanımlanır, bir `Person` nesnesi oluşturulur ve referansı bu değişkene atanır.
- Bir `Car` nesnesi oluşturulur ve referansı yerel bir değişkene atanır.
- Kişi nesnesinin `setCar` metodu çağrılır. `setCar`, aldığı referansın değerini kişinin `car` üye alanına atar; artık bu alan arabayı gösterir.
- Kişinin `introduceSelf()` metodu çağrılır. İlk iki satır çalışır, sonra `car` alanı denetlenir; bir nesneyi gösterdiği için `if` gövdesi de çalışır ve plaka metne eklenir.
- İkinci bir `Person` nesnesi oluşturulur, referansı başka bir değişkene atanır ve `introduceSelf()` çağrılır. Bu nesne için `setCar` çağrılmadığından `car` alanı `null`'dır; koşul yanlış olur ve `if` gövdesi çalışmaz. Yalnız ad yazılır.

<!-- BELİRSİZ: MainProgram01 ve Car sınıflarının kaynak kodu karelerde görünmüyor; akış hocanın anlatımından ve 01:35:00'daki sıralama diyagramından kuruldu. -->

## 8. Sıralama Diyagramı

`introduceSelf()` metodu için bir sıralama (sequence) diyagramı çizildi. Metot `Person` nesnesinin içindedir:

- Dışarıdan `Person` nesnesinin `introduceSelf()` metodu çağrılır.
- Metot, aynı nesnenin `getName()` metodunu çağırır (nesne kendi metodunu çağırır).
- `if` içinde `Car` nesnesinin `getPlate()` metoduna çağrı yapılır, yani başka bir nesneye mesaj gönderilir; bu metot bir değer döndürür.
- Dönen değerle metin işlenir ve `introduceSelf()` bir `String` döndürür.

<!-- BELİRSİZ: introduceSelf sıralama diyagramının slaydı karelerde görünmüyor; adımlar altyazıdan alındı. -->

Aynı şey `main` programı için de yapılabilir; hoca bunu öğrencilere alıştırma olarak bıraktı (bkz. Örnek Sorular).

### 8.1 Soru-cevap

**Soru:** Bir sınıf `Person`'ı kullanıyor ve `Person` da dolaylı olarak `Car` nesnesini kullanıyorsa, bu dolaylı ilişkiyi de göstermek gerekir mi? Örneğin `main` programı `Person`'ı kullanıyor ama `Car`'dan hiç söz etmiyorsa?

**Cevap:** `main` `Car`'dan hiç söz etmiyorsa `main` ile `Car` arasında dependency olmaz; yalnız `Person`'a dependency çizilir. `Person` ile `Car` arasında ise `Car` üye alanda geçtiği için zaten association vardır. `Car` ayrıca `Person`'ın bir metot gövdesinde de geçebilir, ama o durumda ayrıca dependency gösterilmez.

## Örnek Sorular

**Soru 1** (ekrandan, 01:25:00): Person-Car sınıf diyagramında association neden `0..1` çokluğuyla gösterilmiştir?

> **Çözüm (derste verilmedi):** `Person` sınıfında `car` tek bir referans alanıdır; bu yüzden bir kişi en fazla bir arabaya sahip olabilir (üst sınır 1). Alan yalnız tanımlanır, yapıcıda nesne atanmaz; `setCar` çağrılana kadar `null`'dır. Yani bir kişinin hiç arabası olmayabilir (alt sınır 0). Kodda `if (car != null)` denetiminin bulunması da bu "hiç olmayabilir" durumunun karşılığıdır.

**Soru 2** (ekrandan, 01:25:00): Gizli bilgi: `Car` sınıfının yapıcısına bakın.

> **Çözüm (derste verilmedi):** Diyagramda `Car` sınıfının tek yapıcısı `+ Car( String )`'dir ve `plate` alanı için bir setter yoktur. Büyük olasılıkla vurgulanmak istenen şudur: bir `Car` nesnesi ancak bir plaka verilerek oluşturulabilir (parametresiz yapıcı yoktur) ve plaka sonradan değiştirilemez. Parametrenin plakaya atandığı bilgisi diyagramda açıkça yazmaz; bu bilgi koda bakınca görülür.

<!-- BELİRSİZ: Soru 2'nin derste beklenen cevabı anlatılmadı; çözüm ajanın yorumudur. -->

**Soru 3** (derste sözlü, 01:34:25; ekrandan, 01:35:00): `MainProgram01`'in çalışması için sıralama diyagramını kendiniz çizin, sonra sonucunuzu kontrol edin.

> **Çözüm (ekrandan, 01:35:00, slayttaki diyagram; örnek veriler genel adlarla değiştirildi):** Yaşam çizgileri (soldan sağa): `JVM`, `MainProgram01`, `kisi1 : Person`, `araba : Car`, `kisi2 : Person`. Mesajlar sırasıyla (her çağrının dönüşü kesikli okla gösterilir):

```text
JVM            -> MainProgram01 : main(...)
MainProgram01  -> kisi1 : Person : new("<ad 1>")
MainProgram01  -> araba : Car    : new("<plaka>")
MainProgram01  -> kisi1 : Person : setCar( araba )
MainProgram01  -> kisi1 : Person : introduceSelf()
MainProgram01  -> kisi2 : Person : new("<ad 2>")
MainProgram01  -> kisi2 : Person : introduceSelf()
MainProgram01 - - > JVM          : (main biter)
```

Slayttaki bu diyagramda `introduceSelf()` çağrılarının içindeki `getName()` ve `getPlate()` mesajları gösterilmez; bunlar Bölüm 8'deki `introduceSelf()` diyagramında yer alır.

**Soru 4** (ekrandan, 00:05:00): Ekranda açık olan `StringOps01` sınıfının çıktısı nedir?

```java
package nyp01c;

public class StringOps01 {
    public static void main( String args[] ) {
        String strA, strB;
        strA = "A string!";
        strB = "This is another one. A longer one.";
        System.out.println(strA.compareTo(strB));
    }
}
```

> **Çözüm (derste verilmedi):** `compareTo` iki metni sözlük sırasıyla karşılaştırır; ilk farklı karakterde iki karakterin kod değerlerinin farkını döndürür. İlk karakterler `'A'` (65) ve `'T'` (84) olduğundan sonuç $65 - 84 = -19$'dur; çıktı `-19` olur (python ile doğrulandı). Negatif değer, `strA`'nın sözlük sırasında `strB`'den önce geldiğini gösterir.

## Dersin Toparlaması

Bu derste önce konsoldan okuma ve önemli kütüphane sınıfları hatırlatıldı, sonra dersin ana konusu olan metot parametrelerine geçildi. Java'da ilkel tipler değer kopyalanarak (call by value), nesneler ve diziler ise referansın değeri kopyalanarak (call by value of references) metotlara geçirilir. Metot içinde parametre referansını başka bir nesneye yönlendirmek ya da `Integer` gibi değişmez bir nesneyi "artırmak" çağıranı etkilemez; buna karşılık aynı nesnenin ya da dizinin içeriğini değiştirmek çağıranda da görülür. Kontrol akışı yapıları (`if-else`, `for`, `while`, `do-while`, `switch`) kısaca özetlendi.

Dersin son bölümünde nesneler arası ilişkilere giriş yapıldı. Association sahiplik ilişkisidir ve ikinci sınıfın birinci sınıfın üye alanında yer almasıyla kurulur (düz ok); dependency ise ikinci sınıfın yalnız bir metotta geçici olarak kullanılmasıdır (kesikli ok). Person-Car örneği bu ilişkilerin koda ve UML sınıf ve sıralama diyagramlarına nasıl yansıdığını gösterdi. Sonraki derste nesneler arası ilişkilerle (aggregation, composition, kalıtım) devam edilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
