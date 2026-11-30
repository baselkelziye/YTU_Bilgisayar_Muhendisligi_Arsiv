# Ders 4 Genişletilmiş Notu: Math ve Random Sınıfları, Scanner ile Konsol Girdisi, Parametre Aktarımı ve Nesneler Arası İlişkiler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Math Sınıfı
- 2. Random Sınıfı ve Sözde Rastgele Sayılar
- 3. Konsoldan Girdi: Scanner
- 4. Car Sınıfında Plakanın Kullanıcıdan Alınması
- 5. Metot Parametreleri: Call-by-Value-of-References
- 6. Denetim Akışı Yapıları
- 7. Nesneler Arası İlişkiler
- 8. Association: Sahiplik İlişkisi
- 9. Gizli Bilgi
- 10. Dependency: Bağımlılık İlişkisi
- 11. Tek Yönlü Sahiplik: Person ve Car Tasarımı
- 12. Tasarımın Kodlanması ve null Denetimi
- 13. introduceSelf Metodunun Sıralama Şeması
- Örnek Sorular

## 1. Math Sınıfı

Önceki derste string işlemleri tamamlanmıştı. String işlemleri işlenirken nesneler üzerinde çok duruldu: kendi bilgisiyle çalışan, kendini başka nesnelerle karşılaştıran nesneler. Bu derste önce `Math` sınıfıyla devam edildi.

`Math` sınıfı sık gereken matematiksel işlemler için yararlı statik metotlar içerir. Rastgele bir değer üretmenin en hızlı ve kolay yolu `Math.random()` metodudur. Bu metot `public static` bir metottur ve $[0, 1)$ aralığında bir `double` döndürür: 0 dahildir, 1 hariçtir. Sonuç başka bir aralıkta isteniyorsa ek çarpma ve toplama işlemleriyle istenen aralığa taşınır. Rastgele sayılar ve Java'daki gerçeklemeleri hakkında daha çok ayrıntı vardır, ama derste bu kadarı yeterli görüldü.

### 1.1 abs, max, min ve hocanın `<primitive>` gösterimi

Slaytta metotlar şöyle verilir (ekrandan, 00:15:00):

```text
variations of public static <primitive> Math.abs(<primitive> a)
    returns the absolute value of parameter a where <primitive> is any primitive type, i.e.
    public static double Math.abs(double a)
variations of public static <primitive> Math.max(<primitive> a, b)
    returns the value of the greater of the two parameters ...
    public static double Math.max(double a, double b)
variations of public static <primitive> Math.min(<primitive> a, b)
    returns the value of the smaller of the two parameters ...
    public static double Math.min(double a, double b)
```

`abs` bir sayının mutlak değerini döndürür: negatif sayıda pozitif karşılığını, pozitif sayıda sayının kendisini verir. `double` verilirse `double`, `int` verilirse `int` döndürür. Küçüktür-büyüktür işaretleri arasına tür yazmak hocanın kendi gösterimidir ve "aynı tür iki yere de konarak metodun birden çok sürümü elde edilir" demektir; bir endüstri standardı değildir.

Bu, **aşırı yükleme (overloading)** örneğidir: aynı adlı ama farklı parametre listeli metotlar vardır. `+` işaretinin hem toplama hem string birleştirme yapması da aşırı yüklemedir. Kurucular için de aşırı yükleme yapılabildiği önceki derslerde görülmüştü. `max` iki parametreden büyüğünü, `min` küçüğünü döndürür.

### 1.2 Yuvarlama ve karekök

- `ceil(a)`: yukarı yuvarlar. $a = 3.1$ ise sonuç $4$'tür.
- `floor(a)`: aşağı yuvarlar. $3.9$, $3$ olur. Bir `double` değeri `int`'e atarken olduğu gibi noktadan sonraki kısım atılır.
- `round(a)`: olağan yuvarlama. $3.5 \to 4$, $3.1 \to 3$.
- `sqrt(a)`: karekök. Sayı pozitif olmalıdır; negatif sayıda istisna oluşmaz, sonuç "not a number" (`NaN`) olur. Bu yüzden dikkatli olmak gerekir.

Bu değerler ajan tarafından Java ile denendi: `Math.ceil(3.1)` → `4.0`, `Math.floor(3.9)` → `3.0`, `Math.round(3.5)` → `4`, `Math.round(3.1)` → `3`, `Math.sqrt(-1)` → `NaN`.

## 2. Random Sınıfı ve Sözde Rastgele Sayılar

Slayttaki bilgiler (ekrandan, 00:20:00):

```text
All computer systems rely on pseudo-random number generators.
  It is modeled by java.util.Random class
  If Math.random( ) is used directly, JRE automatically generates a
  Random object and uses it in the entire lifetime of the JVM
  Random class has some useful non-static methods to obtain random
  values of desired primitives:
    public boolean nextBoolean( )   returns [false, true]
    public double nextDouble( )     returns [0.0, 1.0)
    public float nextFloat ( )      returns [0.0, 1.0)
    public int nextInt( )           returns (-2^32, 2^32)
    public int nextInt( int bound ) returns [0, bound)
    public long nextLong( )         returns [0, 2^48)
```

`Math.random()` yerine doğrudan `Random` sınıfının metotları da kullanılabilir. Herhangi bir tam sayı için `nextInt()`, sınırlı bir tam sayı için `nextInt(int bound)` kullanılır; ikincisi 0 dahil, üst sınır hariç bir değer döndürür. `nextDouble` ve `nextFloat` $[0, 1)$ aralığında değer verir.

> **Ders sonrası not:** Slaytta `nextInt()` için $(-2^{32}, 2^{32})$, `nextLong()` için $[0, 2^{48})$ yazıyor; hoca da `nextLong`'un 0'dan başladığını söyledi. Doğrusu: `nextInt()` bütün `int` değerlerini, yani $[-2^{31}, 2^{31}-1]$ aralığını üretir. `nextLong()` negatif değerler de döndürebilir; 48 bitlik bir tohumla çalıştığı için büyük olasılıkla bütün `long` değerlerini üretemez.

Bilgisayardaki rastgele sayılar tamamen rastgele değildir, sözde rastgeledir (pseudo-random). Daha iyi rastgelelik için rastgele üretici uygun bir tohum (seed) değeriyle başlatılmalıdır. `Math.random()` kullanıldığında JRE'nin arka planda oluşturduğu `Random` nesnesi bu tohumla ilgilidir. Tohumun nasıl ayarlanacağı için bir Java kaynağına ya da çevrim içi belgelere bakılabilir; hoca bunun sınav için gerekli olmadığını söyledi.

### 2.1 Random kullanım örneği

Örnekte rastgele üretici varsayılan kurucuyla oluşturulur ve `generator` adı verilir. Tam sayı için `generator.nextInt()` çağrılır. Hoca örneği sayılabilir bir nesne adediyle kurdu: çakıl taşı sayısı negatif olamaz, ama `nextInt()` negatif değer döndürebilir; bu yüzden yazdırmadan önce `Math.abs(...)` ile mutlak değer alınır. "Şu kadar parmağımı boyadım" gibi bir cümle için sayının 0 ile 10 arasında olması gerekir; bu durumda üst sınır verilir. Alt sınır 0'dır, üst sınır verilen değerdir ve hariçtir. 1 ile 10 arasında bir sayı isteniyorsa `nextInt(10)` 0–9 arası değer verir, sonuca 1 eklenince aralık 1–10 olur. Metodun verdiği aralık ihtiyaca uymuyorsa bu tür toplamalar yapılabilir. Hoca bu örnekleri basit bulduğu için çalıştırmadı.

> **Ders sonrası not:** Hoca 1–10 aralığı için önce "üst sınır olarak 9 verip 1 eklenir" dedi, hemen ardından 10 verip 1 eklemeyi anlattı. Doğrusu `nextInt(10) + 1`'dir; `nextInt(9) + 1` yalnız 1–9 arası değer verir.

## 3. Konsoldan Girdi: Scanner

Konsola yazdırma zaten biliniyor: `print`, `println` ve C'dekiyle aynı biçimlendirme belirteçlerini kullanan `printf`. Daha önemli olan kullanıcıdan girdi almaktır. Önceki örneklerde değerler (örneğin araba plakaları) elle verilmişti; işe yarar bir program yazmak için kullanıcıdan girdi almak gerekir. Bu derste girdi komut satırından alınacak; ileride metin ve ikili dosyalardan girdi alınacak. Grafik arayüzlere girilmeyecek, ama ders sonunda Java'nın varsayılan GUI kütüphanesi Swing'i ya da başka bir GUI çatısını kendi başına öğrenebilecek bilgi edinilmiş olacak.

### 3.1 Neden Scanner?

Java bütün girdi ve çıktı kaynaklarını aynı biçimde ele alır: komut satırı, disk dosyası, internet bağlantısı, bir GUI bileşeni aynı girdi/çıktı kütüphaneleriyle modellenir. Bu kütüphaneleri öğrenmek, programlamaya yeni başlayan biri için de, başka diller bilip Java'ya yeni gelen biri için de kolay değildir. JDK 5'ten önce kullanıcıdan girdi almak bu yüzden zordu. JDK 5'ten beri `java.util` paketindeki `Scanner` sınıfı bu işi kolaylaştırır. Hocaya göre sınıfın küçük bir hatası vardır; bu hata ve aşılma yolu aşağıda anlatılıyor.

`System.out` statik üyesi gibi bir de `System.in` statik üyesi vardır, ama doğrudan kullanılması zordur. Bu yüzden `System.in` nesnesi `Scanner` kurucusuna verilir. Girdi için şu metotlar kullanılır:

- `nextLine()`: kullanıcının girdiği metni `String` olarak döndürür.
- `nextInt()`: tam sayı okur.
- `nextFloat()`, `nextDouble()` ve diğerleri: öteki ilkel türler için.

### 3.2 ConsoleIOv1: ad ve yaş

Kod Eclipse'te gösterildi (ekrandan, 00:35:00):

```java
package hafta04;

import java.util.Scanner;

public class ConsoleIOv1 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("What is your name? ");
        String name = in.nextLine();
        System.out.print("How old are you? ");
        int age = in.nextInt();
        System.out.println("Hello, " + name +
                ". Next year, you'll be " + age + 1 + ".");
        in.close();
    }
}
```

Nesneye `in` adının verilmesi tesadüftür; `System.in` ile karışmaması için başka bir ad daha iyi olabilirdi. Eclipse'teki renklendirmeden görüldüğü gibi `System.in` yalnız bir yerde geçer, diğer bütün `in` başvuruları `Scanner` nesnesidir.

Programın sonunda `in.close()` çağrılır. Bu satır olmazsa Eclipse "Resource leak: 'in' is never closed" uyarısı verir. Bu uyarı eski JDK sürümlerinde yoktu. Hoca kendi örneklerinde kapatmamaktan dolayı bir sızıntı görmediğini, ama açık bir uyarı verildiğine göre bir olasılık olduğunu söyledi.

> **Hocanın vurgusu:** `Scanner` nesnesinin `close()` metodunu her koşulda çağırmayı unutmayın.

### 3.3 `+` işlecinin soldan sağa değerlendirilmesi

Derste gösterilen ilk sürümde `(age + 1)` parantez içindeydi ve çıktı doğruydu: ad boşluk ve Türkçe karakter içerse bile sorunsuz okundu (hoca bunun C'de sorun çıkardığını hatırlattı), yaşa 1 eklendi. Sonra parantez kaldırıldı ve yukarıdaki kod elde edildi. Bu durumda çıktıda yaşın yanına "1" eklenir; örneğin yaş 20 girilirse "Next year, you'll be 201." yazılır (hoca kendi değerleriyle denedi ve "Ölümsüz müyüm, vampir miyim?" diye espri yaptı).

Nedeni, `+` işlecinin soldan sağa değerlendirilmesidir:

- İlk `+` solunda bir string, sağında bir string görür, birleştirme yapar; sonuç da bir string olur.
- `+` işleci iki yanından birinde string görürse birleştirme işlecidir. Bu yüzden `". Next year, you'll be "` eklenirken de birleştirme olur.
- `age` önündeki `+` solunda string, sağında sayı görür; bir işlenen string olduğu için `age` stringe çevrilip eklenir.
- Toplama olmasını istediğimiz son `+` da solunda birleştirilmiş bir string, sağında sayı görür; 1 de stringe çevrilip eklenir.

Varsayılan soldan sağa değerlendirmeyi geçersiz kılmak için toplama ve işlenenleri parantez içine alınır: `" + (age + 1) + "`. Böylece önce toplama, sonra birleştirmeler yapılır.

> **Hocanın vurgusu:** `age + 1` işlemi mutlaka parantez içine alınmalı; aksi halde `+` toplama olarak çalışmaz.

### 3.4 ConsoleIOv2: soruların sırası değişince

İkinci sürümde yalnız soruların sırası değiştirildi: önce yaş, sonra ad soruldu. Çalıştırınca yaş girildikten sonra adı girme fırsatı verilmedi; ad boş string oldu. `NullPointerException` ya da `null` değer yoktu; yalnız ad olarak boş string vardı, yani adı okuyan satır hiçbir girdi almadı.

Çözüm, sonucu hiçbir yere atanmayan fazladan bir `nextLine()` satırıdır (ekrandan, 00:40:00):

```java
package hafta04;

import java.util.Scanner;

public class ConsoleIOv2 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("How old are you? ");
        int age = in.nextInt();
        System.out.print("What is your name? ");
        in.nextLine();
        String name = in.nextLine();
        System.out.println("Hello, " + name +
                ". Next year, you'll be " + (age + 1) + ".");
        in.close();
    }
}
```

Bu satır eklenince ad girilebildi ve her şey düzgün çalıştı. Hoca bunu JDK 5'ten beri var olan bir hata olarak anlattı: `Scanner` sınıfının kaynak kodu Unix'e kadar uzanan eski bir üçüncü taraf kütüphaneye dayanıyormuş; o kütüphanenin bir kopyasını oluşturup Java çatısına koymak karmaşık bir iş olduğu için düzeltilmemiş. Bunun başlıca nedeni ticari uygulamaların komut satırından girdi almamasıdır: ya grafik arayüzden ya da (Java ara katman yazılımlarında sık görüldüğü gibi) başka bir bilgi sisteminden internet bağlantısıyla, dosyadan ya da başka yollarla girdi alırlar. Hata, ilkel bir bilgi okunduktan sonra string gibi ilkel olmayan bir bilgi okunmaya çalışıldığında ortaya çıkar; aşma yolu fazladan bir `nextLine()` eklemektir.

> **Ders sonrası not:** Hoca bu davranışı bir hata (bug) olarak anlattı. Büyük olasılıkla daha doğru açıklama şudur: `nextInt()` yalnız sayıyı okur ve Enter tuşunun bıraktığı satır sonu karakterini girdi akışında bırakır; ardından gelen `nextLine()` bu boş satırın sonuna kadar okuyup hemen boş string döndürür. Bu, `Scanner`'ın belgelenmiş davranışıdır. Çözüm yine aynıdır: araya fazladan bir `nextLine()` çağrısı. Ajan bu davranışı Java ile denedi; parantezsiz sürümde yaş 20 için "201", parantezli sürümde "21" çıktı ve fazladan `nextLine()` olmadan ad boş geldi.

## 4. Car Sınıfında Plakanın Kullanıcıdan Alınması

Slaytta "Let's change the main method so that the license plate of the car is obtained from the user" yazar; yanında `Car` sınıfının UML şeması vardır (ekrandan, 00:45:00):

```text
+-------------------------------+
|             Car               |
+-------------------------------+
| - plate : String              |
+-------------------------------+
| + Car( plateNr : String )     |
| + getPlate( ) : String        |
| + setPlate( String )          |
| + introduceSelf( )            |
| + main( String[] )            |
+-------------------------------+
```

Şemanın ilk bölmesinde sınıf adı vardır. Tek üye alan `plate`'tir ve türü `String`'dir; üye alanlar "ad : tür" biçiminde yazılır. Plaka aynı zamanda her `Car` nesnesinin tekil tanımlayıcısıdır, bu yüzden kurucuya parametre olarak verilir. Plakayı okumak ve değiştirmek için getter ve setter vardır; `introduceSelf` nesne hakkında komut satırına bilgi yazar; `main` kontrol akışının başlangıcıdır.

`main` metotları her zaman statiktir. Hoca bunu herkes bildiği için sınıf şemasında açıkça göstermediğini, ama `main` dışındaki statik ve/veya `final` üyelerin şemada açıkça gösterilmesi gerektiğini söyledi.

Kod (ekrandan, 00:50:00):

```java
package hafta04;
import java.util.*;

public class Car {
    private String plate;
    public Car( String plateNr ) {
        plate = plateNr;
    }
    public String getPlate() {
        return plate;
    }
    public void setPlate(String plate) {
        this.plate = plate;
    }
    public void introduceSelf( ) {
        System.out.println( "My plate: " + getPlate() );
    }
    public static void main( String[] args ) {
        Car aCar;
        Scanner input = new Scanner( System.in );
        System.out.print("Enter a license plate: ");
        aCar = new Car( input.nextLine( ) );
        aCar.introduceSelf( );
        input.close();
    }
}
```

Bu kez `Scanner` nesnesinin adı `input`'tur. Plaka kullanıcıdan alınıp geçici bir string nesnesine kaydedilmeden doğrudan kurucu çağrısına verilir. Kurucunun iki string parametresi olsaydı (örneğin plaka ve şasi numarası), her biri ayrı geçici değişkenlere alınmalıydı. Hoca kullanıcıya her zaman tam olarak neyin girileceğini söyleyen bir çıktı vermeyi tercih ettiğini anlattı: "plakayı ve şasi numarasını girin" deyip art arda iki `nextLine()` yazmak yerine önce "plakayı girin" yazdırılıp değer alınır, sonra "şasi numarasını girin" yazdırılıp o değer alınır. Hoca geçici değişkenleri her zaman tercih etmediğini, ama hem programcının hem kullanıcının gözünden anlaşılabilirliğe eşit önem verdiğini söyledi. Çalıştırınca girilen plaka "My plate: ..." biçiminde yazdırıldı.

### 4.1 Üye alana doğrudan erişim

Bu bölüm Türkçe anlatıldı. `main` içinde `aCar.plate = ...` gibi, plaka biçimine uymayan bir değer doğrudan üye alana atanabilir. Normalde bu yapılmamalıdır, ama JDK buna izin verir: bu `main` metodu `Car` sınıfının kodunun içindedir, yani `Car` sınıfının `main` metodudur; sınıf kendi içinden kendi üyelerine, `private` olsalar bile, istediği gibi erişebilir.

`main` metodu kesilip başka bir sınıfa (`MainTest`) taşındığında aynı satır derleme hatası verir: o alana erişilemez. Değer ancak `setPlate` metoduyla değiştirilebilir. Bu da kötü bir değer olabilir, ama en azından üye alana dışarıdan erişilemez; bu, veriyi gizlemek için daha iyi bir yoldur. Setter metodu plaka biçimine uymayan değerleri reddedecek biçimde de yazılabilirdi; bu düzenli ifadeler (regular expression) denen yöntemle yapılabilir, ama ders kapsamında görülmeyecek.

## 5. Metot Parametreleri: Call-by-Value-of-References

### 5.1 C'den farkı

Yapısal programlamada C dilinde parametre aktarmanın iki mekanizması vardı: call-by-value ve call-by-reference. Normal parametre verildiğinde call-by-value çalışıyordu: parametrede fonksiyon içinde yapılan değişiklik kalıcı olmuyordu. İşaretçi kullanıldığında, yani parametrenin adresi verilip karşı tarafta işaretçi olarak alındığında parametrede yapılan değişiklikler kalıcı oluyordu.

Java'da iki ayrı mekanizma yoktur; Java'nın çalışma biçimi bu ikisinin karışımıdır ve "call-by-value-of-references" diye anılır. Slayttaki ifadeler (ekrandan, 01:10:00):

```text
Java uses "call-by-value" calling style when passing primitive parameters to methods.
  This calling style works in the same way when you pass parameters
  without pointers in the C/C++ language.
Java uses "call-by-value-of-references" when passing non-primitive parameters to methods.
  This calling style is different than the style "call-by-references", i.e.
  when you pass parameters as pointers in the C/C++ language.
  Well, this style is very similar to the pointer style, except you cannot
  change the memory address of object parameters
    This means that changes to object parameters are permanent,
    except re-initializing and swapping objects.
Examine the following code and its output:
  PS: Wrappers, although being non-primitive, are passed according to
  "call-by-value" style.
```

Kurallar:

- Bir metoda ilkel parametre verilirse metot içinde ona yapılan değişiklikler metot bitince geçerli olmaz; metottan dönülünce çağrının yapıldığı yerdeki değer eski haline döner.
- Bir metoda nesne verilirse, metot içinde o nesnenin durumunu değiştiren komutlar kalıcıdır.
- Tek istisna: parametre olan nesnenin adresini değiştiren işlemler. Bunlar, parametreye kurucu çağırarak yeni bir nesne atamak ve bir referansı başka bir referansın gösterdiği yere atamaktır (C'de bir işaretçinin gösterdiği yeri değiştirmek gibi). Bunlar kalıcı olmaz.
- Ek istisna: sarmalayıcı (wrapper) sınıflar ilkel olmasalar da call-by-value tarzında aktarılmış gibi davranır.

> **Hocanın vurgusu:** Bu konu çok kritik ve anlaşılması kolay olmayabilir; bu yüzden hem İngilizce hem Türkçe tekrar edildi.

> **Ek bilgi (derste anlatılmadı):** Teknik olarak Java'da her şey değerle aktarılır; nesne parametresinde aktarılan değer referansın bir kopyasıdır. Metot bu kopya üzerinden nesnenin durumunu değiştirebilir, ama kopyayı başka bir nesneye yönlendirmek çağıran taraftaki referansı etkilemez. Sarmalayıcı sınıflar (`Integer` gibi) değiştirilemez (immutable) olduğu için `w++` gibi bir işlem yeni bir nesne oluşturup yerel kopyaya atar; bu yüzden değerle aktarılmış gibi görünürler.

### 5.2 MethodParametersTest1

Örnek Eclipse'te incelendi. `main` metodu yalnız aynı sınıftan bir nesne oluşturup `tryMe` metodunu çalıştırır. Kodun `main` içine taşınması da aynı sonucu verirdi; hoca bunu kontrol akışının yalnız `main` ile başladığını, gerisinin nesneye yönelik biçimde yürüdüğünü göstermek için böyle yazdı. Örnekte bir değeri değiştirmek ve iki değeri takas etmek (`count1 = 1`, `count2 = 2` iken `count1 = 2`, `count2 = 1` yapmak) için farklı metotlar denenir:

- İlkel düzenleme: `int` parametre alıp değerini artıran metot.
- Sarmalayıcı düzenleme: aynı işi bir `Integer` nesnesiyle yapan metot.
- İlkel takas: `x` ve `y` ilkelleri için geleneksel takas kodu.
- Sarmalayıcı takas: aynı takas sarmalayıcılarla.
- Sarmalayıcı takasın başka bir sürümü: doğrudan atama yerine sarmalayıcı kurucuları kullanılarak değerler kopyalanır.
- Gerçek takas: sınıfın iki sarmalayıcı üye alanı üzerinde yapılan takas.

`tryMe` metodunun ekranda görünen kısmı (ekrandan, 01:15:00 ve 01:20:00):

```java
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
    // ... (devamı ekranda görünmüyor)
}
```

Sarmalayıcı takas metodunun gövdesinden ekranda görünen satırlar şunlardır (ekrandan, 01:15:00):

```java
    Integer temp = wrapI;
    wrapI = wrapJ;
    wrapJ = temp;
```

<!-- BELİRSİZ: Diğer metotların (ilkelDuzenle, sarmalayiciDuzenle, ilkelDegistir, sarmalayiciDegistirAlt ve üye alanlarla yapılan gerçek takas) tam gövdeleri karelerde görünmüyor; yukarıdaki açıklamalar anlatımdan kurulmuştur. -->

`sarmalayiciDegistirAlt` sürümünde kullanılan sarmalayıcı kurucuları üstü çizili görünür, yani kullanımdan kalkmıştır (deprecated). Kullanımdan kalkmış metotlar JDK'nın ileriki sürümlerinde kaldırılabilir; çünkü yeni sürümlerde bu işler için daha iyi yollar sunulmuştur, ayrıca bu metotlarda çoğunlukla düzeltilmesi zor ya da kolay hatalar veya güvenlik kaygıları vardır. Kullanılmamaları önerilir; hoca yalnız eğitim amacıyla kullandı. Bu sürüm de çalışmaz. Takas ancak sınıfın kendi üye alanları üzerinde yapıldığında gerçekten gerçekleşir.

Çıktının ekranda görünen kısmı (ekrandan, 01:20:00):

```text
Before : 3
After: 3
Before : 5
After: 5
Before : 1, 2
After: 1, 2
Before : 1, 2
After: 1, 2
```

İlkel değer metot içinde gerçekten artar, ama metot bitince eski değerine döner; değişiklik kalıcı değildir, değer hâlâ 3'tür. Sarmalayıcıda da kalıcı değildir: önce 5, sonra 5. İlkel ve sarmalayıcı takas sürümlerinin hepsinde önceki ve sonraki değerler aynıdır. Son olarak üye alanlar üzerinde gerçek takas denendiğinde önceki ve sonraki değerler farklıdır, takas çalışır.

Türkçe tekrarda hoca kodu metot içinde yapılan değişikliklerin metot içinde geçerli olduğunu, ama metottan dönülünce eski haline döndüğünü göstermek için yazdığını belirtti.

### 5.3 Dizi parametresi

Diziler için durumun nasıl olduğunu göstermek üzere hoca dizinin ilk elemanıyla son elemanının yerini değiştiren bir örnek hazırladı. Konuyu biraz daha zorlaştırmak için takas işlemini başka bir sınıfın metoduna yaptırdı, araya bir kademe daha koydu. Dizi `1, 2, 3, 4, 5` olarak tanımlanır. Java'da `length` ile dizinin kapasitesi öğrenilir; indisler 0'dan `length - 1`'e kadardır, son elemana `dizi[dizi.length - 1]` ile ulaşılır. Bu eleman 0 indisli elemanla takas edilir.

Çıktı (ekrandan, 02:10:00):

```text
5 2 3 4 1
```

Birinci ve beşinci elemanların yeri değişmiştir. Buradan çıkan ders şudur: dizi parametreleri ilkel olmayan tür gibi ele alınır, call-by-value-of-references mekanizması geçerlidir. Ajan aynı mantığı (ilk ve son elemanı takas eden bir metot) Java ile denedi ve `5 2 3 4 1` çıktısını aldı.

## 6. Denetim Akışı Yapıları

Slaytta "The structures you are familiar with since BBG2 also exists in Java with similar syntax" yazar ve kısa bir özet verilir (ekrandan, 01:25:00):

```text
DECISION MAKING - THE IF STATEMENT
if (condition) {...} else if (condition) {...} ... else (condition) {...}
  About the condition part:
    Comparison: <  >  <=  >=  ==  !=
    Double operator is used in logical operations: &&  ||
LOOPS
for( initialStatement; conditionStatement; incrementStatement ) { ... }
while( condition ) { ... }
do { ... } while( condition );
switch / case ...
```

Karar verme kodları, döngüler (`for`, `while`, `do-while`) ve `switch-case` C'dekiyle aynı söz dizimiyle Java'da da vardır; derste bunların üzerinden ayrıca geçilmedi. Kendini bu konularda eksik hisseden öğrenciler herhangi bir Java kitabından çalışabilir; hoca ayrıca algoritma geliştirme üzerine çözümlü ve çözümsüz bol örnek içeren Türkçe bir kitabı önerdi.

> **Ek bilgi (derste anlatılmadı):** Slayttaki `else (condition) {...}` gösterimi büyük olasılıkla bir yazım hatasıdır; Java'da `else` dalı koşul almaz, `else { ... }` biçiminde yazılır.

## 7. Nesneler Arası İlişkiler

Nesneye yönelik bir program, nesnelere mesaj göndererek, yani nesnelerin metotlarını çağırarak çalışır. Bir nesnenin başka bir nesneye mesaj gönderebilmesi ya da onu kullanabilmesi için aralarında bir tür ilişki olmalıdır. Bu ilişkiler tasarlanır ve kodlanır. Başlıca beş ilişki türü vardır:

- association (sahiplik),
- dependency (bağımlılık),
- aggregation,
- composition,
- inheritance (kalıtım).

Bir de associative class vardır; ama association ile karışabilir ve UML sınıf şemalarında ayrı bir gösterimi yoktur (aslında vardır, ama olağan ilişkilerle de gösterilebilir ve ortaya çıkan kod aynıdır). Diğer beşi iki sınıf arasında olurken associative class iki sınıf arasındaki ilişkiyi yönetir. Konu zaten yeterince zor olduğu için bu ilişki derste dışarıda bırakıldı.

Bu ilişkiler sınıf şemalarında gösterilir, ama hocanın sürekli tavsiyesi sınıflar cinsinden değil nesneler cinsinden düşünmektir. Bunlar aslında nesneler arasındaki ilişkilerdir; tek istisna kalıtımdır. Kalıtım sınıf düzeyinde bir ilişkidir, diğerleri nesne düzeyindedir.

İngilizce terimlerin anlamını hatırlamak kolay değildir. Hoca bu dersi Türkçe anlatırken de terimleri birebir çevirmek yerine özlerini anlatan ifadeler kullandığını söyledi: örneğin association "ilişki", dependency "bağımlılık" diye çevrilirse, ilişki kurulduğunda da arada bir bağımlılık olduğu için ayrım kaybolur. Bu yüzden ilişkiler özleri üzerinden düşünülmelidir: association için "ownership" ya da Türkçe "sahiplik ilişkisi".

## 8. Association: Sahiplik İlişkisi

Slayttaki tanım (ekrandan, 01:30:00):

```text
The essence of association is ownership.
The object that can send a message has the receiver of the message as a member field.
Example: A customer and his/her orders
  The logical name and the quantities of the relation are also shown in this diagram.
```

Mesaj gönderebilen nesne, mesajın alıcısını üye alan olarak tutar; yani diğer nesneye sahiptir. Örnek: bir müşteri ve siparişleri.

UML sınıf şemalarında her ilişki farklı bir okla gösterilir; belirli bir ilişkiyi göstermek için okun hem gövdesi hem ucu birlikte düşünülmelidir. Association için okun gövdesi düz çizgi, ucu açıktır (kapalı üçgen değil).

```text
+----------+  1      gives       *  +-------+
| Customer |------------------------>| Order |
+----------+                        +-------+
```

Bir müşteri birden çok sipariş verir. `*` sıfır ya da daha fazla, `1` bir demektir. Sayılar ilişkili oldukları sınıfa yakın yazılır: bir müşteri sıfır ya da daha fazla sipariş verir. İstenirse okun üstüne ilişkinin iş alanındaki mantıksal açıklaması (burada "gives") yazılır.

### 8.1 Gösterim ve yön

Slayttaki gösterimler (ekrandan, 01:35:00):

```text
A ---- name ---- B      Association
A -------------> B      A owns B = instances of A can send messages to instances of B
A <------------> B      A owns B and B owns A = two-way connection
```

Bu ilişkiler yönlüdür, bu yüzden ok ucu önemlidir; ok ucu ilişkinin yönünü gösterir. `A`'dan başlayıp `B`'de biten okta `A`, `B`'ye sahiptir: `A` örnekleri `B` örneklerinin metotlarını çağırabilir. Tersi mümkün değildir: `A`, `B`'yi bilir, ama `B`, `A` hakkında hiçbir şey bilmez, çünkü bu tasarımda `B`'den `A`'ya ok yoktur. İki uçta ok varsa `A`, `B`'ye ve `B`, `A`'ya sahiptir: `A`'da `B` türünden, `B`'de `A` türünden bir üye alan vardır; bu iki yönlü bir ilişkidir.

Slayta göre ok çizilmemişse ya iki yönlü bağlantı vardır ya da yön henüz mimar tarafından düşünülmemiştir. Hoca bunun yazılım projesinin başlangıç aşamalarında kabul edilebilir olduğunu, ama sonraki aşamalarda ok uçlarının bulunması gerektiğini söyledi.

> **Hocanın vurgusu:** Bu derste ok uçları her zaman çizilmeli; hoca da her zaman çizecek.

### 8.2 Kardinalite

İlişkinin uçlarındaki sayılara kardinalite denir; o uçtaki nesne sayısını gösterirler (ekrandan, 01:35:00):

| Gösterim | Anlam |
|---|---|
| `*` | 0 ya da daha fazla |
| `1..*` | 1 ya da daha fazla |
| `1` | yalnız 1 |
| `1..11` | 1'den 11'e kadar (iki uç dahil) |

Belirli bir aralık için iki nokta kullanılır. Tek bir sayı o sayının tam kendisidir. `1..11` yazılırsa o tarafta herhangi sayıda `B` nesnesi olabilir, ama sayısı 1 ile 11 arasında olmalıdır.

Hoca bunu Türkçe bir örnekle açıkladı: fakülte ya da bölüm "bir ders şubesi en fazla 100 kişiyle açılır, daha fazlası varsa iki grup açılmalıdır; on kişiden az ders açılmaz" diye bir kural koysa, öğrenci ile ders arasındaki ilişkinin öğrenci tarafına `10..100` yazılır. Kural "20 kişiden az grup açılmaz ama özel hallerde 10 kişiye kadar indirilebilir" olsa yine öğrenci tarafına `10..100` yazılır.

## 9. Gizli Bilgi

Bir ilişki çizgi ve oklarla gösterilmişse sınıfın içindeki bazı ayrıntılar yazılmayabilir; bu ayrıntıların şemadan çıkarılabilmesi gerekir. Slayttaki iki şema aynıdır (ekrandan, 01:40:00):

```text
Şema 1:
+----------+  1      gives       *  +-------+
| Customer |------------------------>| Order |
+----------+                        +-------+

Şema 2:
+--------------------+
|      Customer      |
+--------------------+  1                   *  +-------+
| - orders[] : Order |------------------------>| Order |
+--------------------+                         +-------+
|                    |
+--------------------+
```

Bir müşteri birden çok sipariş veriyorsa müşteri birden çok `Order` nesnesiyle ilişkilidir. Birden çok sipariş nesnesini müşteri içinde tutmanın şu an bilinen tek yolu dizidir; `order1`, `order2` gibi tek tek alanlar olamaz, çünkü `*` n adet sipariş demektir. Derste ileride liste ve map gibi hazır veri yapıları da görülecek, ama başlangıçta olağan diziler kullanılacak. Soldaki gibi bir şema görüldüğünde `Customer` sınıfında `Order` türünden bir dizi üye alan olduğu bilinmelidir; sınıfın kaynak kodu yazılırken bu dizi üye alan olarak yazılmalı ve yeni sipariş ekleme gibi metotlarda diziye eleman ekleme, eleman arama gibi işlemler yapılmalıdır.

Hoca, derste bir UML sınıf şemasının verilip sınıfların tamamının ya da bazı metotlarının kodunun istenebileceğini; ya da bir metodun iç işleyişinin UML sıralama şemasıyla verilip kodunun istenebileceğini (veya tersinin) anlattı. Bu sırada bazı bilgiler kasten gizlenebilir.

> **Hocanın vurgusu:** Gizli bilginin farkında olun. Soldaki gibi bir şema gördüğünüzde anlamının sağdaki gibi olduğunu bilmelisiniz; kodu yazarken diziyi ve onu yöneten (eleman ekleyen, çıkaran) metotları eklemelisiniz.

## 10. Dependency: Bağımlılık İlişkisi

Slayttaki tanım ve gösterim (ekrandan, 01:45:00):

```text
The essence of dependency is either being a parameter of a method or
temporary usage, without ownership.

+---------------------+
|          A          |
+---------------------+
|                     |            +-----+
+---------------------+ - - - - - >|  B  |
| + aMethod( b : B )  |            +-----+
+---------------------+

A depends on B = instances of A can send messages to instances of B in the body of aMethod.
```

Bağımlılığın iki anlamı vardır, ikisinden biri olabilir:

- **Metot parametresi olmak:** `A` sınıfında `B` türünden üye alan yoktur, ama `A`'nın metotlarından biri `B` türünden parametre alır. Bu durumda `A`'dan `B`'ye kesik çizgili, açık uçlu bir ok çizilir.
- **Sahiplik olmadan geçici kullanım:** `A`'nın hiçbir metodu `B` türünden parametre almaz, ama bir ya da daha çok metodunun gövdesinde `B` türünden geçici bir nesne tanımlanır. Yine kesik çizgili, açık uçlu ok çizilir.

`A`'da `B` türünden bir üye alan da olsaydı okun gövdesi düz çizgi olurdu. Sahiplik bağımlılığı geçersiz kılar (ownership overrides dependency): iki durum birden varsa yalnız ağır olan ilişki, yani sahiplik gösterilir; kesik çizgi artık çizilmez.

## 11. Tek Yönlü Sahiplik: Person ve Car Tasarımı

Önce tasarım yapılıp ayrıntıları konuşuldu, aradan sonra kodlandı. Slayttaki şema (ekrandan, 01:50:00):

```text
paket: nyp02

+-------------------------------+
|            Person             |
+-------------------------------+
| - name : String               |
| - car : Car                   |
+-------------------------------+  1   owns   0..1  +----------------------+
| + Person( name : String )     |------------------>|         Car          |
| + getName( ) : String         |                   +----------------------+
| + getCar( ) : Car             |                   | - plate : String     |
| + setCar( Car )               |                   +----------------------+
| + introduceSelf( ) : String   |                   | + Car( String )      |
+-------------------------------+                   | + getPlate( ) : String|
          ^                                         +----------------------+
          :                                                    ^
          :  (kesik ok)                                        :  (kesik ok)
+----------------------+                                       :
|    MainProgram01     |- - - - - - - - - - - - - - - - - - - -+
+----------------------+
| + main( String[] )   |
+----------------------+
```

`Car` sınıfı önceki `Car` sınıflarıyla aynı tasarımdadır, bu yüzden kodu yeniden kullanılır: plaka, plakayı atayan kurucu ve getter. Setter ve `introduceSelf` de olabilir, ama bu örnek için gerekli değildir; odak tek yönlü ilişkidir.

`Person` sınıfının iki üye alanı vardır: `String` türünden `name` ve büyük harfli `Car` türünden küçük harfli `car`. Kurucu yalnız adı alır. Bu doğrudur, çünkü her kişinin adı olmalıdır ama her kişinin arabası yoktur. Bu yüzden bir kişinin sıfır ya da bir arabası vardır (`0..1`). Bu iki noktadan anlaşılır: ilişkideki sayılardan ve kurucu imzasından, özellikle parametrelerinden. Kurucu `Car` almaz, ama araba `setCar` ile atanabilir.

Ad için getter vardır, setter yoktur: kişinin adı değiştirilemez. Arabası ise değiştirilebilir, bu yüzden araba için getter ve setter vardır. `introduceSelf` öncekilerden farklıdır: artık konsola yazmak yerine bilgiyi `String` olarak döndürür. Böylece bu bilgiyle istenen yapılabilir: konsola yazdırılabilir, bir metin dosyasına kaydedilebilir. Bu daha kullanışlı bir çalışma biçimidir ve bundan sonra böyle devam edilecek. Kişi kendini tanıtırken adını söyler; arabası varsa plakasını da ekler.

Bu sınıflarda `main` metodu yoktur. İş mantığı (problem alanı) sınıfları olan `Person` ve `Car`'ı sınamak ve göstermek için `main` içeren ayrı bir sınıf olacaktır. O sınıfta `Person` ya da `Car` türünden üye alan olmayacak; nesneler `main` içinde oluşturulacak. Bu yüzden ana sınıf ile iş mantığı sınıfları arasındaki ilişki bağımlılıktır: kesik çizgili, açık uçlu ok.

### 11.1 Kurucu imzası ve kardinalite

Hoca şemaya ikinci bir kurucu ekleyerek anlattı: `Person(String, Car)`. Parametre adlarını yazmaya gerek yoktur, türleri yeterlidir, çünkü tek string üye alan ve tek `Car` üye alan vardır.

- Hem `Person(String)` hem `Person(String, Car)` varsa `Car` tarafında yine `0..1` yazılır, çünkü ilk kurucuyla oluşturulan kişinin arabası olmaz.
- Yalnız `Person(String, Car)` olsaydı (ilk kurucu olmasaydı) bir kişiye her zaman hem ad hem araba vermek gerekirdi; `0..1` yerine `1` yazılmalı, ilişki bire bir olmalıydı.

> **Hocanın vurgusu:** Kurucu imzaları ya da parametre listeleri verilmeyebilir. Bir sınıftan çıkan oklara ve türlerine bakarak o sınıfın ne gibi kuruculara ve ek metotlara sahip olması gerektiği çıkarılmalıdır.

## 12. Tasarımın Kodlanması ve null Denetimi

### 12.1 Car sınıfının düzenlenmesi

`Car` sınıfının kodu yeniden kullanıldı. `main` metodu `MainProgram01` sınıfına taşınacağı için `Car`'dan çıkarıldı ve artık gerekmeyen `import` satırı silindi. `introduceSelf` de `Person`'daki gibi bilgiyi yazdırmak yerine döndürecek biçimde değiştirildi (ekrandan, 02:10:00 değişiklik öncesi).

### 12.2 Person sınıfı

`Person` sınıfı Eclipse'te oluşturuldu. Hızlanmak için Eclipse'in otomatik üretme özellikleri kullanıldı: üye alanın üstünde sağ tık, "Source", "Generate Constructor using Fields". Tasarıma sadık kalmak için yalnız `name` seçildi; iki parametreli sürüm istenseydi `car` da işaretlenirdi. Üretilen kodda bulunan `super()` çağrısı kalıtımla ilgilidir, ileride işlenecek, şu an gerekli olmadığı için silindi. Sonra "Source", "Generate Getters and Setters" ile `car` için getter ve setter, `name` için yalnız getter üretildi.

İlk sürümde `introduceSelf` şöyle yazıldı (ekrandan, 02:20:00):

```java
public String introduceSelf() {
    return "My name is " + getName() + " and I have a car with plate "
            + car.getPlate();
}
```

Kişiyle ilişkili arabanın plakasına, üye alan olan `car` referansı üzerinden `car.getPlate()` ile ulaşılır; Eclipse'in otomatik tamamlaması `Car` sınıfının kaynak kodundan çıkarılan `getPlate` metodunu önerir.

### 12.3 MainProgram01 ve NullPointerException

`MainProgram01` sınıfında bir kişi ve bir araba oluşturulur; `setCar` ile araba kişiye verilir ve ilişki kurulur; `introduceSelf`'in döndürdüğü string yazdırılır. Hoca örneklerini kısa tutmak için girdiyi kullanıcıdan almadı. Kod ekrandaki yapıya göre şöyledir; kişi adları ve plaka genel değerlerle değiştirilmiştir (ekrandan, 02:25:00):

```java
package hafta04;

public class MainProgram01 {

    public static void main(String[] args) {
        Person ali;
        ali = new Person( "Ali Yılmaz" );
        Car rover = new Car( "34 AB 123" );
        ali.setCar( rover );
        System.out.println( ali.introduceSelf() );
        Person ayse = new Person( "Ayşe Kaya" );
        System.out.println( ayse.introduceSelf() );
    }
}
```

Arabası olan kişide program çalışır. Ama araba atanmamış bir kişide şu hata alınır (ekrandan, 02:20:00):

```text
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "hafta04.Car.getPlate()"
    at hafta04.Person.introduceSelf(Person.java:21)
    at hafta04.MainProgram01.main(MainProgram01.java:9)
```

İstisna `Person` sınıfının `introduceSelf` metodunda oluşmuş, `MainProgram01`'in `main` metodundan çağrılmıştır; satır numaralarına tıklanınca Eclipse o noktalara götürür. Sorun şudur: kişinin arabası yoktur, ama sınıf kodu ilişkili olmadığı bir nesnenin plakasını almaya çalışır. Bu durumda `car` üye alanının değeri `null`'dır: atanmamış, ilklendirilmemiş, mevcut değil. Hem iş mantığı sorunu hem çalışma zamanı sorunudur. Bir kişinin arabasız olabilmesi istendiği için `introduceSelf` daha iyi yazılmalıdır.

### 12.4 null denetimiyle düzeltilmiş introduceSelf

Metot şöyle çalışmalıdır: kişi adını söyler; arabası varsa plakasını tanıtıma ekler. Önce geçici bir `info` stringi kurulur. Bir üye alan ya da nesne ilklendirilmemişse değeri `null`'dır. `null`, dile gömülü özel bir değerdir ve "orada hiçbir şey yok" demektir; Eclipse onu anahtar kelime renginde gösterir. Arabanın olup olmadığı `if` ile denetlenir (ekrandan, 02:45:00):

```java
package hafta04;

public class Person {
    private String name;
    private Car car;

    public Person(String name) {
        this.name = name;
    }
    public Car getCar() {
        return car;
    }
    public void setCar(Car car) {
        this.car = car;
    }
    public String getName() {
        return name;
    }
    public String introduceSelf() {
        String info = "My name is " + getName();
        if(car != null)
            info += " and I have a car with plate "
                    + car.getPlate();
        return info;
    }
}
```

Artık arabası olmayan kişi yalnız adını söyler; arabası olan kişi adını ve plakasını söyler. Ajan bu sınıfları `MainProgram01` mantığıyla Java'da çalıştırdı; çıktı şöyledir:

```text
My name is Ali Yılmaz and I have a car with plate 34 AB 123
My name is Ayşe Kaya
```

### 12.5 null karşılaştırma biçimleri

Bir nesnenin ilklendirilmiş, yani bellekte etkin olup olmadığı denetlenmek istenirse:

- Nesne ilklendirilmişse `obj1 == null` ifadesi `false`, `obj1 != null` ifadesi `true` olur.
- Nesne ilklendirilmemişse `obj1 == null` ifadesi `true`, `obj1 != null` ifadesi `false` olur.

Hangisi ihtiyaca uygunsa o kullanılabilir.

## 13. introduceSelf Metodunun Sıralama Şeması

Koda bakarak `Person` sınıfının `introduceSelf` metodunun UML sıralama şeması (sequence diagram) Violet UML ile çizildi.

### 13.1 Nesneler

Her nesne bir kutu ile gösterilir; çift tıklanıp nesne adı yazılır. Belirli bir kişi nesnesinin değil, herhangi bir `Person` nesnesinin `introduceSelf` metodu çizildiği için kutuya `:Person` yazılır; Violet bunu otomatik olarak altı çizili gösterir. Elle çizerken başa iki nokta konmalı ve sınıf adının altı mutlaka çizilmelidir.

İkinci nesne `car : Car` olarak yazılır: `car`, üye alanın adıdır (küçük harfli), iki noktadan sonra türü gelir (büyük harfli). Bu kez hem nesne adı hem tür kullanılır; `Person` kutusunda nesne adı gerekmez, çünkü herhangi bir kişi nesnesinin metodu çizilmektedir.

### 13.2 Mesajlar

Violet UML bir metot çağrısı okunun bir nesnede başlayıp bir nesnede bitmesini ister; bir ok boşluktan başlatılamaz. Bu yüzden solda geçici bir nesne ve etkinlik çubuğu çizilip `introduceSelf()` çağrısı oradan başlatıldı. Elle çizerken bu soldaki geçici nesne çizilmez.

Şemanın akışı (ekrandan, 02:35:00 ve 02:45:00):

```text
[geçici]              :Person                      car : Car
   |                     |                              |
   |--introduceSelf()--->|                              |
   |                     |--+ getName()                 |
   |                     |<-+  (aynı nesneye çağrı)     |
   |                     |                              |
   |                     |----[car != null] getPlate()->|
   |                     |<- - - - - - plate - - - - - -|
   |<- - - - info - - - -|                              |
```

- Sıralama şemasında metot çağrıları gösterilir. `introduceSelf` içindeki ilk çağrı aynı nesnenin `getName` metodudur; ok aynı nesnede başlayıp biter ve önceki etkinlik çubuğunun içinde ikinci bir etkinlik çubuğu oluşur. Bu doğru bir gösterimdir, çünkü `getName`, `introduceSelf`'in içinden çağrılır ve aynı nesnenin metodudur.
- `getName` bitince, araba `null` değilse `car` nesnesinin `getPlate()` metodu çağrılır. Ok `getName`'in bitişinden sonra başlar ve `car : Car` nesnesinde biter; Violet etkinlik çubuğunu otomatik ekler (eklemezse elle eklenebilir).
- `getPlate` basit bir getter olduğu için içinde başka çağrı yoktur; plakayı döndürür. İstenirse dönüş okunun üstüne `plate` yazılır.
- `introduceSelf` içinde başka çağrı yoktur; string bilgi çağırana döner. Dönüş okunun üstüne `info` yazılabilir, ama çok önemli değildir.

Şema kaydedilip bir resim dosyasına aktarılabilir. Hoca geçici nesneyi resimden bir resim düzenleyiciyle silmeyi de gösterdi; bununla uğraşmak istemeyenler geçici nesneyi bırakabilir.

### 13.3 Sınıf şemasıyla tutarlılık

`getPlate` metodu `Car` sınıfında, `introduceSelf` metodu `Person` sınıfındadır. Bu yüzden `introduceSelf` etiketli ok `Person`'da biter, `getPlate` oku `Car` nesnesine gider, çünkü metot o sınıfta tanımlıdır. `Person`'a `setPlate` gibi bir ok çizmek yanlıştır, çünkü `Person` sınıfında böyle bir metot yoktur.

### 13.4 Zaman ekseni ve boşluklar

Violet UML çağrılar arasına boşluklar koyar. Önce `introduceSelf` çağrılır; içinde `getName` çağrılır, başlar ve biter. Etkinlik çubuğunun bitişi metodun bitişidir; bu yüzden kendi kendine yapılan çağrıdan sonra ayrıca kesik çizgili bir dönüş oku çizilmez. `getName` tamamen bittikten sonra `getPlate` çağrılır, çalışır ve döner. Sonra dönüş oku gösterilir.

Böylece hangi çağrının hangi metodun içinde yapıldığı ve hangisinin hangisinden sonra geldiği kolayca görülür: `getName` ve `getPlate`, `introduceSelf`'in başlangıcı ile bitişi arasında başlayıp bittiği için onun içinde çağrılmıştır; `getName` bittikten sonra `getPlate` çağrıldığı için ikisi sıralı çalışır. Dikey eksendeki noktalar zaman noktalarıdır.

> **Hocanın vurgusu:** Elle ya da başka bir araçla çizerken bu boşlukları koruyun. Bir çağrıyı onu çağıran metodun çağrısıyla aynı yükseklikten ya da daha yukarıdan başlatmayın; bu, zamanda geriye gitmek demektir ve imkânsızdır.

### 13.5 Koşullu çağrı

`getPlate` çağrısı her zaman çalışmaz, yalnız `car` nesnesi `null` değilse çalışır. Bu yüzden metot adından önce köşeli parantez içinde `if` koşulu yazılmalıdır: `[car != null] getPlate()`. Metot adından önce köşeli parantez içinde bir ifade varsa bu bir `if` koşulu demektir. Kısaca `[notNull]` da yazılabilir: "araba null değilse `getPlate` çalıştı". İki biçim de kabul edilir.

> **Hocanın vurgusu:** Koşulu açık ya da kısa biçimde mutlaka yazın; unutmayın.

## Örnek Sorular

### Soru 1: Parantezsiz birleştirme (ekrandan, 00:35:00; derste sözlü, 00:34:19)

Aşağıdaki satırda kullanıcı yaş olarak 20 girerse ne yazdırılır, neden?

```java
System.out.println("Hello, " + name +
        ". Next year, you'll be " + age + 1 + ".");
```

**Çözüm (derste verildi, değer genelleştirildi):** "... Next year, you'll be 201." yazılır. `+` işleçleri soldan sağa değerlendirilir; her adımda sol işlenen bir string olduğu için `age` ve `1` sırayla metne eklenir. Toplama için `(age + 1)` yazılmalıdır; o zaman "21" çıkar.

### Soru 2: nextInt sonrası nextLine (ekrandan, 00:40:00; derste sözlü, 00:37:54)

Önce `int age = in.nextInt();`, sonra `String name = in.nextLine();` çalıştırılırsa `name` neden boş gelir, nasıl düzeltilir?

**Çözüm (derste verildi):** `nextInt` sonrasında okunan `nextLine` hiçbir girdi almaz ve boş string döndürür. Araya sonucu atanmayan bir `in.nextLine();` eklenince sorun çözülür (açıklama için Bölüm 3.4'teki ders sonrası nota bakın).

### Soru 3: Parametre aktarımı (ekrandan, 01:10:00 ve 01:20:00)

"Examine the following code and its output": `count = 3` bir ilkel artırma metoduna, `wrap = 5` bir sarmalayıcı artırma metoduna verildikten sonra, `count1 = 1, count2 = 2` ve `wrap1 = 1, wrap2 = 2` takas metotlarına verildikten sonra "After" satırlarında hangi değerler yazılır?

**Çözüm (derste verildi):** `After: 3`, `After: 5`, `After: 1, 2`, `After: 1, 2`. İlkeller değerle aktarılır; sarmalayıcılar ilkel olmasa da değerle aktarılmış gibi davranır; parametre referanslarının takası çağıran tarafı etkilemez.

### Soru 4: Dizi takası (ekrandan, 02:10:00)

`{1, 2, 3, 4, 5}` dizisi başka bir sınıftaki bir metoda verilip metotta `0` ve `length - 1` indisli elemanlar takas edilirse, dönüşte dizi yazdırıldığında ne çıkar?

**Çözüm (derste verildi):** `5 2 3 4 1`. Dizi parametreleri ilkel olmayan tür gibi ele alınır; dizinin elemanlarında yapılan değişiklik kalıcıdır.

### Soru 5: Kurucu ve kardinalite (derste sözlü, 01:54:49)

`Person` sınıfının yalnız `Person(String, Car)` kurucusu olsaydı `Person → Car` sahiplik ilişkisinin `Car` ucundaki kardinalite ne olurdu? Hem `Person(String)` hem `Person(String, Car)` olsaydı ne olurdu?

**Çözüm (derste verildi):** Yalnız iki parametreli kurucu varsa her kişinin arabası olmak zorundadır; kardinalite `1` olur. İki kurucu birlikte varsa tek parametreli kurucuyla arabasız kişi oluşturulabildiği için `0..1` kalır.

## Dersin Toparlaması

Ders `Math` sınıfının statik metotları ve `Random` sınıfıyla başladı, `Scanner` ile konsoldan girdi almaya geçti. `+` işlecinin soldan sağa değerlendirilmesi yüzünden toplama işleminin parantez içine alınması gerektiği ve ilkel bir değerden sonra `nextLine` okurken fazladan bir `nextLine()` çağrısı gerektiği uygulamalı gösterildi. Ardından Java'nın parametre aktarma biçimi incelendi: ilkeller ve sarmalayıcılar değerle aktarılmış gibi davranır; nesneler ve diziler üzerindeki durum değişiklikleri kalıcıdır, ama parametreye yeni nesne atamak ya da referansları takas etmek kalıcı olmaz.

İkinci yarıda nesneler arası ilişkilere girildi. Association (sahiplik) düz çizgili, açık uçlu okla; dependency (bağımlılık) kesik çizgili, açık uçlu okla gösterilir; ok yönü kimin kime mesaj gönderebileceğini, kardinalite ise uçtaki nesne sayısını belirtir. Şemalardaki gizli bilgiyi okumak ve kurucu imzasıyla kardinalite arasındaki bağı kurmak vurgulandı. `Person`–`Car` tek yönlü sahiplik örneği kodlandı; `null` denetimi ile `NullPointerException` önlendi ve `introduceSelf` metodunun sıralama şeması koşullu çağrı gösterimiyle birlikte çizildi. Sonraki derste aynı örneğin `main` metodunun (biri arabalı, biri arabasız iki kişi) sıralama şeması çizilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
