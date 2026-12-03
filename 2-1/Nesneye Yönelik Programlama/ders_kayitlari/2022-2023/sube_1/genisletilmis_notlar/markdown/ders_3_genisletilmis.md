# Ders 3 Genişletilmiş Notu: Kurucular, Sıralı Diyagram, İmza, İlkel Türler, Sarmalayıcılar, String, Math, Random ve Scanner

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sınıf ve Nesne: Car Örneğinin Tekrarı
- 2. Kurucu Metot, Derleme ve Çalıştırma
- 3. Getter, Setter ve private Üye Alanlar
- 4. main Metodu ve Kontrol Akışı
- 5. UML Sıralı Diyagram
- 6. Car Sınıfının İkinci Sürümü ve Metot İmzası
- 7. Eclipse'te Örnek Kodlar
- 8. İlkel Veri Türleri ve Bellek
- 9. Sarmalayıcı Sınıflar
- 10. Aritmetik ve Kısaltma Operatörleri
- 11. Bit Düzeyi İşlemler
- 12. Otomatik Kutulama ve Integer.compareTo
- 13. String Sınıfı
- 14. Math Sınıfı ve Statik Metotlar
- 15. java.util.Random Sınıfı
- 16. Komut Satırı Giriş/Çıkış: Scanner
- Örnek Sorular

## 1. Sınıf ve Nesne: Car Örneğinin Tekrarı

Ders, önceki derste kalınan slayttan, kurucu (constructor) konusunun tekrarıyla başladı. Hoca önce iki hatırlatma yaptı: yazılan programın mantık akışı (kontrol akışı) `main` metodunun içindedir; `main` metodu olmayan bir sınıf çalıştırılamaz; `main` metodu olan bir sınıf çalıştırıldığında `main` içindeki satırlar birinciden sonuncuya sırasıyla yürütülür.

Slayttaki örnek `Car` sınıfıdır (ekrandan, 00:25:00):

```java
package nyp01a;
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
      aCar = new Car( "34 RA 440" );
      aCar.introduceSelf( );
   }
}
```

Kodun ilk bölümünde üye alan (data member field) vardır: tek bir alan, türü `String`, erişim belirleyicisi `private`. İkinci bölümde üye metotlar (member methods) yer alır.

Aynı sınıfın UML gösterimi (sınıf diyagramı) üç bölmeden oluşur: en üstte sınıfın adı, ortada üye alanlar, altta üye metotlar. Slayttaki diyagram şöyledir (ekrandan, 00:25:00):

| Bölme | İçerik |
|---|---|
| Sınıf adı | `Car` |
| Üye alanlar | `- plate : String` |
| Üye metotlar | `+ Car( plateNr : String )`, `+ getPlate( ) : String`, `+ setPlate( String )`, `+ introduceSelf( )`, `+ main( String[ ] )` |

`-` işareti `private`, `+` işareti `public` demektir. Slayttaki öneriler: önce sınıf şeması çizilir, sonra şema koda eşlenir; kod düzgün girintili ve camel case adlandırmayla yazılır.

Hoca sınıf ile nesne arasındaki ilişkiyi bir araba benzetmesiyle anlattı. Bir arabanın kağıt üzerindeki tasarımı sınıftır. Bu tasarıma göre fabrikada bir araba üretilirse gerçek dünyada fiziksel bir nesne ortaya çıkar; bu da nesnedir. Sınıfın içinde, ondan üretilecek nesnenin bütün ayrıntıları vardır: üye metotlar nesnenin sahip olacağı fonksiyonel özellikler, üye alanlar ise nesnenin içinde tutacağı veridir.

## 2. Kurucu Metot, Derleme ve Çalıştırma

Bir sınıftan nesne üretebilmek için kurucu metot gerekir. Kurucu özel bir metottur:

- Adı sınıfın adıyla aynı olmak zorundadır.
- Bildiriminde dönüş tipi yoktur.
- Çoğunlukla erişim belirleyicisi `public`'tir.
- Sıfır parametreli, bir parametreli, iki parametreli vb. kurucular yazılabilir.

Programcı sınıfa hiç kurucu yazmamışsa ne olur? Hoca bunu derleme süreciyle açıkladı. Kaynak kod Java derleyicisine verilir, derleyici kodu derleyip `.class` dosyası üretir: `Car.java` derlenince `Car.class` oluşur. Kurucu yoksa derleyici koda sıfır parametreli bir kurucu ekler ve öyle derler. Yani geliştirici yazmasa bile her sınıfın bir kurucusu vardır. Derlenmiş `.class` dosyası sonra Java Sanal Makinesi'ne (JVM) girdi olarak verilir ve JVM sınıfı işlemcide yürütür.

> **Ders sonrası not:** Hoca derleyiciyi "java.exe" diye andı ve Java'yı yorumlanan bir dil olarak niteledi. Doğrusu büyük olasılıkla şudur: derleyici `javac`'tır ve kaynak kodu bytecode'a (`.class`) çevirir; `java` komutu JVM'i başlatır ve JVM bu bytecode'u yorumlar ya da çalışma anında derler (JIT).

**Soru:** Kurucuların dönüş değeri olmadığı söylendi, ama oluşturulan nesnenin referansını döndürüyor gibi görünüyor?
**Cevap:** Evet. Kurucu tanımlanırken bir dönüş tipi belirtilmez; örneğin `setPlate` metodunda adın önünde `void` ya da `String` gibi bir dönüş tipi yazar, kurucuda ise yalnız sınıf adıyla aynı olan ad vardır. Ama sonuçta sınıfla aynı türde bir nesne elde edilir.

> **Ek bilgi (derste anlatılmadı):** Teknik olarak kurucu bir değer döndürmez (`return` ile değer veremez). Nesneyi bellekte ayıran ve referansını üreten `new` ifadesidir; kurucu yalnız bu yeni nesnenin alanlarını ilk değerlerine getirir.

## 3. Getter, Setter ve private Üye Alanlar

`Car` sınıfındaki `getPlate` ve `setPlate`, üye alan için yazılan getter ve setter metotlarıdır.

- Getter sıfır parametreli bir metottur ve üye alanın değerini döndürür.
- Setter, üye alanın değerini güncellemek için kullanılır; dönüş tipi `void`'dir.

Bütün üye alanlar `private` tanımlanır. Amaç şudur: sınıftan bir nesne oluşturulduğunda bu nesnenin verisi yalnız o sınıfın metotlarıyla değiştirilebilsin; bellekteki başka bir nesne gelip ilk nesnenin verisini doğrudan değiştiremesin. Hoca başka durumların da olabileceğini ama bunların çok nadir olduğunu söyledi.

> **Hocanın vurgusu:** Sınavlarda ve dönem projesinde bütün üye alanların `private` tanımlanması ve her `private` üye alan için getter ve setter metotlarının yazılması beklenir.

## 4. main Metodu ve Kontrol Akışı

`main` metodu bir sınıfı çalıştırmak (yürütmek) için kullanılan metottur. Bir sınıftan üretilen nesnelerin bir iş yapması isteniyorsa, sınıfın `main` metodu olmalıdır. Kontrol akışı `main` içindedir: sınıf çalıştırıldığında JVM birinci satırı, sonra ikinci, sonra üçüncü satırı yürütür.

Örnekteki `main` şöyle işler:

1. `Car aCar;` türü `Car` olan bir değişken tanımlar.
2. `aCar = new Car( "34 RA 440" );` önce kurucu bu metinle çağrılarak bir `Car` nesnesi oluşturulur, sonra bu nesnenin referansı değişkene atanır.
3. `aCar.introduceSelf( );` bu nesnenin `introduceSelf` metodunu çağırır.

İkinci satır gibi içinde eşitlik olan bir satırda JVM önce eşitliğin sağ tarafını yürütür: nesneyi oluşturur ve fiziksel bellekte bir yere koyar. Ardından bu yerin adresini (referansı) soldaki değişkene atar. Bundan sonra kodun içinde bu nesneye `aCar` değişkeni üzerinden ulaşılır.

Nesne bu sınıfa göre oluşturulduğu için sınıftaki bütün üyeler (`introduceSelf` dahil) nesnede vardır. `introduceSelf` çağrıldığında JVM bu metodu ikinci satırda oluşturulan nesne için yürütür. Metodun içinde `getPlate()` çağrılır; bu, aynı nesnenin başka bir üye metodudur ve `plate` alanının değerini döndürür. Nesne ilk oluşturulurken kurucuda `"34 RA 440"` metni `plate`'e atandığı için dönen değer budur. JVM `"My plate: "` ile bu metni birleştirip konsola yazar.

Kod `java` ile çalıştırıldığında çıktı şudur:

```text
My plate: 34 RA 440
```

## 5. UML Sıralı Diyagram

Hoca sınıf diyagramının (bir sınıfın ya da sınıflar ve aralarındaki ilişkilerin gösterimi) yanında ikinci bir UML diyagramı türünü tanıttı: sıralı diyagram (sequence diagram). Sıralı diyagram, bir metodun içindeki kontrol akışını gösterir. Slayttaki açıklama: örnek koddaki `main` metodu, bir tür etkileşim diyagramı olan sıralı diyagramla gösterilir; okların sırasına ve hizasına çok dikkat edilmelidir (ekrandan, 00:40:00).

Slayttaki diyagram metin olarak şöyledir (ekrandan, 00:40:00):

```text
Sütunlar (yaşam çizgileri):   :Car            aCar:Car
1. main ------------------->  [:Car aktivasyonu başlar]
2. :Car ---- new("34 RA 440") ---->  aCar:Car  [kurucu bloğu]
3. :Car <- - - - - - - - - - - - -  aCar:Car  (kesikli dönüş: nesne referansı)
4. :Car ---- introduceSelf() ----->  aCar:Car  [introduceSelf bloğu]
5.                                  aCar:Car --getPlate()--> kendisi (iç içe blok)
6. :Car <- - - - - - - - - - - - -  aCar:Car  (kesikli dönüş)
7. <- - - - :Car  (main biter, kontrol JVM'e döner)
```

Hocanın anlatımıyla:

- `main` metodu JVM tarafından çağrılır; JVM bir sınıfı ancak `main` metoduyla yürütebilir.
- `main` içinde `new` anahtar sözcüğüyle bir nesne oluşturulduğu için diyagrama yeni bir nesne sütunu eklenir. Sütun başlığında iki noktanın solunda nesnenin adı (`aCar`), sağında türü (`Car`) yazar.
- Nesne sütunundaki kısa kod bloğu kurucu metottur. Kurucu oluşturulan nesnenin referansını döndürür. Dönüş değerleri düz okla değil, kesikli okla gösterilir.
- Sonra aynı referansla `introduceSelf()` çağrılır. Aynı referans kullanıldığı için oluşturulan nesnenin metodu çağrılmış olur; bu yüzden ok aynı nesne sütununa gider.
- `introduceSelf` içinde plaka değerini almak için `getPlate()` çağrılır. Bu aynı nesnenin başka bir metodu olduğundan nesne kendine bir ok çizer ve iç içe bir blok açılır.
- `introduceSelf` bir `void` metottur, değer döndürmez, yalnız sonucu konsola yazar. Yine de yürütme `main`'e döndüğü için kesikli dönüş oku çizilir. JVM sonra varsa alttaki satırları yürütür.
- `main` bitince yürütme JVM'e döner ve JVM programı sonlandırır.

> **Hocanın vurgusu:** Sınavlarda farklı metotlar için sıralı diyagram çizilmesi istenebilir: yazılan `main` metodu için ya da programdaki belirli bir metot için.

## 6. Car Sınıfının İkinci Sürümü ve Metot İmzası

### 6.1 İki alanlı Car

Slayttaki ikinci sürüm (ekrandan, 00:45:00):

```java
package nyp01b;
public class Car {
   private String plate;
   private String chassisNR;
   public Car( String plateNr, String chassisNR ) {
      plate = plateNr;
      this.chassisNR = chassisNR;
   }
   public String getPlate() {
      return plate;
   }
   public void setPlate(String plate) {
      this.plate = plate;
   }
   public String getChassisNR( ) {
      return chassisNR;
   }
}
```

Sınıf diyagramı (ekrandan, 00:45:00):

| Bölme | İçerik |
|---|---|
| Sınıf adı | `Car` |
| Üye alanlar | `- plate : String`, `- chassisNR : String` |
| Üye metotlar | `+ Car( String, String )`, `+ getPlate( ) : String`, `+ setPlate( String )`, `+ getChassisNR( ) : String` |

İki `private String` üye alan ve iki parametreli bir kurucu vardır. Kurucunun ilk satırında argüman doğrudan `plate` alanına atanır. İkinci satırda `this` anahtar sözcüğü kullanılır: parametrenin adı üye alanın adıyla aynı olduğunda, ikisini ayırt etmek ve üye alanı göstermek için `this` gerekir.

Plaka için getter ve setter, şasi numarası için yalnız getter vardır. Hoca şasi numarası için setter'ın da yazılması gerektiğini, her üye alan için getter ve setter beklediğini söyledi.

Bu sürümün öncekinden farkı `main` metodunun olmamasıdır. Slayttaki not: bu sürüm `main` içermediği için tek başına çalıştırılıp test edilemez; bu amaçla `main` metodu olan başka bir sınıf yazmak gerekir.

Kod, küçük bir test sınıfıyla `java` ile çalıştırıldı ve beklenen değerleri döndürdü.

### 6.2 Aynı imzalı kurucular

Hoca ardından iki sınıf yazımını karşılaştırdı. Birincisinde, önceki slayttaki gibi tek bir iki parametreli kurucu vardır. İkincisinde iki ayrı tek parametreli kurucu vardır (biri plaka, biri şasi numarası için, ikisinin parametresi de `String`). <!-- BELİRSİZ: bu slayt karelerde görünmüyor; kurucuların tam kodu altyazıdan kuruldu. -->

İkinci yazımda iki kurucunun imzası aynıdır ve aynı sınıfta aynı imzalı iki metot olamaz; derleyici kodu derlerken hata verir. Birinci yazımda tek bir iki parametreli kurucu olduğu için sorun yoktur.

Bu kural kurucular için olduğu kadar diğer metotlar için de geçerlidir. Metodun gövdesi (süslü parantezlerin içi) farklı olabilir; imza aynıysa kod derlenemez. Argümanların adlarının farklı olması bir şey değiştirmez, önemli olan türlerin aynı olmasıdır.

Benzer bir kod `java` ile denendiğinde şu hata alındı:

```text
error: constructor Dup(String) is already defined in class Dup
```

> **Hocanın vurgusu:** Sınavlarda aynı imzaya sahip iki metot yazılırsa puan kaybedilir.

> **Ders sonrası not:** Hoca imzayı metodun adı, argümanların sayısı ve türleri ile dönüş değerinin toplamı olarak tanımladı. Java'da imza büyük olasılıkla yalnız metot adı ve parametre türlerinden (sayı ve sıra dahil) oluşur; dönüş tipi imzaya girmez. Bu yüzden yalnız dönüş tipi farklı olan iki metot da aynı imzalı sayılır ve derlenmez.

## 7. Eclipse'te Örnek Kodlar

Hoca, ders sayfasındaki örnek kodları Eclipse'e aktarmış olarak gösterdi. Paket gezgininde dönem boyunca işlenecek paketler (`nyp01a`, `nyp01b`, `nyp01c`, `nyp01d`, ...) görünür (ekrandan, 00:50:00).

### 7.1 Scanner'lı Car

`nyp01d` paketindeki `Car` sınıfının `main` metodu (ekrandan, 00:50:00):

```java
public static void main( String[] args ) {
    Car aCar;
    Scanner input = new Scanner( System.in );
    System.out.print("Enter a license plate: ");
    aCar = new Car( input.nextLine( ) );
    aCar.introduceSelf( );
    input.close();
}
```

Dosyanın başında `import java.util.*;` vardır. İlk satırda türü `Car` olan değişken tanımlanır. İkinci satırda konsoldan okuma yapan bir `Scanner` nesnesi oluşturulup değişkene atanır (bu sınıf ileride ayrıntılı işlendi). Konsola bir mesaj yazılır, kullanıcının girdiği değer kurucuya argüman olarak verilerek `Car` nesnesi oluşturulur, `introduceSelf` çağrılır ve en sonda `Scanner` nesnesinin `close` metodu çağrılır.

Program çalışırken Eclipse konsolunda kırmızı durdurma düğmesi yanar; bu, yürütmenin sürdüğünü gösterir. Kullanıcı plakayı girince program nesneyi oluşturur, `introduceSelf` sonucu konsola yazar ve program biter; kırmızı düğme söner.

### 7.2 MainTest sınıfı

Bu kez `Car` sınıfı kendi `main`'iyle değil, başka bir sınıfla yönetilir (ekrandan, 00:55:00):

```java
package nyp01d;

import java.util.Scanner;

public class MainTest {
        public static void main( String[] args ) {
                Car aCar;
                Scanner input = new Scanner( System.in );
                System.out.print("Enter a license plate: ");
                String plateNr =  input.nextLine( );
                aCar = new Car( plateNr );
                aCar.introduceSelf( );
                input.close();
        }
}
```

`MainTest`'in hiç üye alanı yoktur ve `main` dışında metodu yoktur. Okunan değer önce yerel bir `String` değişkene atanır, sonra `Car` nesnesi oluşturulur. `Car` ve `MainTest` aynı paketin (`nyp01d`) altında olduğu için birbirlerini görürler; bu yüzden `MainTest`'in `main`'inde `Car` nesnesi oluşturulabilir. Çalıştırıldığında öncekiyle aynı sonucu verir (ekrandan, 00:55:00: girilen değer `My plate: ...` biçiminde yazıldı).

Buradan çıkan sonuç: `main` metodu sınıfın kendi içinde de, başka bir sınıfta da tutulabilir. Sınıflar farklı paketlerde olsaydı, sınıfın nerede olduğunu bildirmek için bir `import` ifadesi gerekirdi.

### 7.3 İki nesneyle deneme

Hoca kodla oynayarak bir deneme daha gösterdi: türü `Car` olan bir değişken tanımlanır, bir nesne oluşturulup `introduceSelf` çağrılır; ikinci bir nesne oluşturulup başka bir değişkene atanır ve onun `introduceSelf`'i çağrılır. Bu noktada bellekte iki nesne vardır. Sonra ikinci nesnenin plakası `getPlate` ile alınıp `setPlate` ile birinci nesneye atanır ve `introduceSelf` yeniden çağrılır. <!-- BELİRSİZ: bu denemenin kodu karelerde görünmüyor. -->

Hoca, aynı şekilde kodları kendi geliştirme ortamında açıp metotları çağırmanın, yeni nesneler oluşturmanın, bir nesnenin değerini alıp diğerine atamanın ve kodu değiştirip her seferinde çalıştırmanın dersi öğrenmek için gerekli olduğunu söyledi.

## 8. İlkel Veri Türleri ve Bellek

Nesneye yönelik dillerde de, C gibi dillerde olduğu gibi veri türleri vardır. Java'da sekiz ilkel (primitive) veri türü bulunur: `int`, `long`, `short`, `byte`, `double`, `float`, `char`, `boolean`.

Slayttaki tanımlar (ekrandan, 01:00:00):

- İlkel tür: tek bir bilgi birimidir (sınıf değildir).
- Sarmalayıcı (wrapper): bir ilkel üye alanı ve o alanla ilgili bazı yararlı metotları olan sınıftır.

Kesirli kısmı olmayan sayılar için slayttaki tablo (ekrandan, 01:00:00):

| İlkel | Anlamı | Aralık | Sarmalayıcı |
|---|---|---|---|
| `int` | Tamsayı (4 bayt) | −2.147.483.648 … +2.147.483.647 | `Integer` |
| `long` | Büyük tamsayı (8 bayt) | yaklaşık $\pm 9{,}22 \times 10^{18}$; örnek: `long natID = 12345678900L;` | `Long` |
| `short` | Küçük tamsayı (2 bayt) | −32.768 … +32.767 | `Short` |
| `byte` | Bir bayt | −128 … +127 | `Byte` |

Hoca ayrıca `double`'ın 8 bayt, `float`'ın 4 bayt yer kapladığını söyledi. <!-- BELİRSİZ: kesirli türler, char ve boolean için slayt karelerde görünmüyor. -->

Bu bayt gereksinimleri, JVM'in fiziksel bellekte ne kadar yer ayıracağını belirler. Hocanın örneği: bilgisayarda 16 GB fiziksel bellek varsa JVM bunun bir kısmını, diyelim 1 GB'ını ayırır ve program bu 1 GB içinde çalışır. Bir nesne oluşturulduğunda JVM onu fiziksel bellekte bir yere koyar ve bu ayrılmış alandan yer tüketir. Nesnenin üye alanlarındaki her `int`, `long`, `short`, `float` vb. için türüne göre yer ayrılır.

## 9. Sarmalayıcı Sınıflar

Java, her ilkel türe karşılık gelen bir sınıf sağlar: `int` için `Integer`, `double` için `Double`, `float` için `Float`, `char` için `Character` vb. Bu sınıflar Java ile birlikte gelen varsayılan kütüphanededir (Java SDK).

Slayttaki bilgiler (ekrandan, 01:05:00):

- Sarmalayıcıyı, sardığı (kutuladığı) ilkel türden yalnız bir üye alanı olan bir sınıf gibi düşünebilirsiniz.
- Sarmalayıcılar yararlı metotları için ve ilkellerin kullanılamadığı durumlarda kullanılır. Serileştirme ve map indeksleri bu tür durumlara örnektir; ileriki haftalarda işlenecek.
- Sarmalayıcılar `java.lang` paketindedir.
- `Integer` sınıfının bazı yararlı metotları:
  - `int compareTo(Integer anotherInteger)`
  - `int intValue()`
  - `static int parseInt(String s)`
  - `String toString()`
  - `static String toString(int i)`
  - `static Integer valueOf(String s)`

Hoca bu metotlarla neler yapılabileceğini örnekledi: bir metnin içindeki tamsayı değeri alınabilir (metin tamsayıya çevrilebilir), bir tamsayı metne çevrilebilir, iki tamsayı karşılaştırılabilir. Bu metotlar olmasa bunlar için ayrıca kod yazmak gerekirdi. Sarmalayıcı sınıflar çok sık kullanılır.

İlkel türler istenirse sınıf olarak, istenirse normal ilkel tür olarak kullanılabilir. Sınıf olarak kullanılınca bir `Integer` nesnesi oluşturulmuş olur. Slayttaki örnek (ekrandan, 01:05:00):

```java
Integer sarma1 = 1, sarma2 = 7;
//could use sarma1 = new Integer( 1 ); but that constructor is deprecated,
//i.e it will be removed from the language in a future version
System.out.println("Sonuç1:"+sarma1.compareTo(sarma2)); //-1
```

## 10. Aritmetik ve Kısaltma Operatörleri

Toplama, çıkarma, çarpma, bölme ve yüzde (kalan) işlemleri ilkel türlerde sorunsuz kullanılır. Java ayrıca daha az kod yazarak aynı işlemi yapmayı sağlayan kısaltmalar sunar:

- `a += number` ifadesinin açılımı `a = a + number`'dır.
- Aynı şekilde `-=`, `*=`, `/=`, `%=` operatörlerinin açılımı çıkarılabilir.
- `i++` ve `++i`, `i = i + 1` demektir; `i--` ve `--i` değeri bir azaltır.

`++` ile `++i` arasındaki fark yalnız bir atamanın içinde kullanıldıklarında ortaya çıkar:

- `++` değişkenin sağındaysa (son ek), önce atama yapılır, sonra değer artırılır.
- `++` değişkenin solundaysa (ön ek), önce değer artırılır, sonra atama yapılır.

Hocanın adım adım anlattığı örnek:

1. Başta `i`'ye 3 atanır.
2. `a = i++;` satırında önce `i`'nin değeri `a`'ya atanır, sonra `i` artırılır: `a = 3`, `i = 4`.
3. `b = ++a;` satırında önce `a` artırılır (3'ten 4'e), sonra `b`'ye atanır: `a = 4`, `b = 4`.

<!-- BELİRSİZ: bu slayt karelerde görünmüyor; değişken adları ve satırlar altyazıdan kuruldu. -->

Aynı adımlar `java` ile çalıştırılarak doğrulandı (`3 4` ve `4 4`).

## 11. Bit Düzeyi İşlemler

Aritmetik işlemlerin dışında bit düzeyi (binary) işlemler de vardır. İkili sayı düzeninde 12 ve 25 şöyle yazılır; bitlerin basamak değerleri sağdan $2^0, 2^1, 2^2, 2^3, \dots$ diye ilerler. Slayttaki örnek (ekrandan, 01:10:00):

```text
12 = 00001100 (In Binary)
25 = 00011001 (In Binary)

Bitwise OR Operation of 12 and 25
  00001100
| 00011001
  ________
  00011101  = 29 (In decimal)
```

```java
class BitwiseOR {
    public static void main(String[] args) {

        int number1 = 12, number2 = 25, result;

        result = number1 | number2;
        System.out.println(result);
    }
}
```

Bu koddan ayrıca şu görülür: aynı satırda virgülle ayırarak birden çok değişkenin türü birlikte belirlenebilir (`number1`, `number2`, `result` hepsi `int`).

Hocanın anlatımıyla JVM `number1 | number2` ifadesini görünce iki sayıyı ikili düzene çevirir, bitler üzerinde OR işlemini yapar ve sonucu yeniden tamsayıya çevirip yazdırır. Bit düzeyi AND de aynı kodla, `|` yerine `&` yazılarak gösterildi.

Hesap (AND için ara adım eklendi):

```text
  00001100   (12)
& 00011001   (25)
  ________
  00001000   = 8
```

İki sonuç `java` ile çalıştırılarak doğrulandı: `12 | 25 = 29`, `12 & 25 = 8`.

> **Ders sonrası not:** Hoca OR işlemi için "bunları binary düzende topluyor" dedi. Doğrusu OR bir toplama değildir: her bit konumunda iki bitten en az biri 1 ise sonuç biti 1 olur. Bu örnekte sonuç (29), 12 + 25 = 37 ile aynı değildir.

## 12. Otomatik Kutulama ve Integer.compareTo

Aradan sonra hoca sarmalayıcıların amacını özetledi: ilkel türlerle yapılamayan bazı işlevleri Java'nın çekirdek kütüphanesi bu sınıflarla sunar ve bütün ilkel türlerin sarmalayıcısı vardır.

> **Hocanın vurgusu:** Yalnız slaytlardan değil, paylaşılan kodlardan da sorumlusunuz. Sınavda paylaşılan kodlardan gelen bir soru görürseniz şaşırmayın.

`Integer sarma1 = 1, sarma2 = 7;` satırında türü `Integer` (sarmalayıcı) olan değişkenlere, sarmalayıcı nesnesi oluşturmak yerine doğrudan tamsayı değerleri atanır. Bu yapılabilir. JVM bir nesneye tamsayı değeri atanmaya çalışıldığını anlar, kendisi bir `Integer` nesnesi oluşturur, değeri kurucusuna verir ve nesnenin referansını değişkene atar. Buna otomatik kutulama (autoboxing) denir. Bu satırda iki ayrı `Integer` nesnesi oluşur: `sarma1` değeri 1 olan nesneyi, `sarma2` değeri 7 olan nesneyi gösterir.

Sarmalayıcıların yararlı metotlarından biri karşılaştırmadır: `sarma1.compareTo(sarma2)`. Hocanın anlattığına göre karşılaştırılan değer (argüman) ilk değerden büyükse `-1`, küçükse `+1` döner. Örnekte 1 ile 7 karşılaştırıldığı için sonuç `-1`'dir (slayttaki yorum da `//-1`).

Kod `java` ile çalıştırıldı: `Sonuç1:-1`; ters yönde `sarma2.compareTo(sarma1)` ise `1` verdi.

> **Ek bilgi (derste anlatılmadı):** İki değer eşitse `compareTo` `0` döndürür. Slayttaki yoruma göre `new Integer(1)` kurucusu kullanımdan kaldırılmıştır; yerine otomatik kutulama ya da `Integer.valueOf` kullanılır.

## 13. String Sınıfı

### 13.1 Metotlar ve compareTo

`String` sınıfı sık kullanılan önemli bir sınıftır. İlkel türlerin sarmalayıcılarından biri değildir, ama tür olarak çok kullanılır. Slayttaki bilgiler (ekrandan, 01:30:00):

- `String` sınıfının bazı metotları:
  - `int length()`: metnin uzunluğu
  - `int compareTo(String anotherString)`: iki metni karşılaştırma
  - `int compareToIgnoreCase(String str)`: büyük/küçük harfi önemsemeden karşılaştırma
- `System.out.println(String)`: `print` / `println`

Örnek (ekrandan, 01:30:00):

```java
package nyp01c;
public class StringOps01 {
   public static void main( String args[] ) {
      String strA, strB;
      strA = "A string!";
      strB = "This is another one.";
      System.out.println(strA.compareTo(strB));
   }
}
```

`main` metodunun imzası bütün `main` metotlarında aynıdır, değişmez.

> **Hocanın vurgusu:** `main` metodunun imzası ezbere bilinmeli. Sınavda `main`'in imzası yanlış yazılırsa, kodda `static` ya da `void` unutulursa puan kaybedilir. Dersin amacı nesneye yönelik programlamayı öğretmek, ama aynı zamanda herhangi bir öğretici ya da ek kaynak olmadan temel Java kodu yazabilmeyi sağlamaktır.

İki değişkene metin değerleri atandığında, tıpkı `Integer`'da olduğu gibi Java bir `String` nesnesi oluşturmak istendiğini anlar, nesneyi oluşturur ve referansını değişkene atar. Hoca bunu da otomatik kutulama olarak nitelendirdi; burada iki ayrı `String` nesnesi vardır.

`strA.compareTo(strB)` birinci nesnenin `compareTo` metodunu çağırıp onu ikinciyle karşılaştırır. İkinci metin sözlük sırasında (lexicographic) birinciden büyükse sonuç negatiftir; burada `T`, `A`'dan büyük olduğu için çıktı eksi bir değerdir. İkinci metin sözlük sırasında birinciden küçük olsaydı çıktı pozitif olurdu.

Kod `java` ile çalıştırıldı, çıktı `-19` oldu (`'A'` = 65, `'T'` = 84, fark −19).

> **Ek bilgi (derste anlatılmadı):** Java'da metne doğrudan değer atamak teknik olarak "otomatik kutulama" değil, metin sabiti (string literal) kullanımıdır; sabitler JVM'in metin havuzunda tutulur. Sonuç yine bir `String` nesnesinin referansıdır.

### 13.2 contains ve toUpperCase

`String` sınıfının başka yararlı metotları da vardır: bir metnin başka bir metnin içinde olup olmadığını denetleyen `contains`, `toUpperCase` ve `toLowerCase` gibi.

Slayttaki örnek (ekrandan, 01:35:00):

```java
package nyp01c;
public class StringOps02 {
   public static void main( String args[] ) {
      String strA = "İstanbul", strB = "Yıldız";
      System.out.println(strA.contains(strB));
      strB = "tan";
      System.out.println(strA.contains(strB));
      strB.toUpperCase();
      System.out.println(strB);
      System.out.println(strA.contains(strB));
      strB = strB.toUpperCase();
      System.out.println(strB);
      System.out.println(strA.contains(strB));
   }
}
```

Satır satır akış:

1. İki `String` nesnesi oluşur: `strA` → `"İstanbul"`, `strB` → `"Yıldız"`.
2. `strA.contains(strB)`: "İstanbul" "Yıldız"ı içermediği için `false`.
3. `strB = "tan";` yeni bir `String` nesnesi oluşur ve `strB` artık onu gösterir. "Yıldız" içeren nesneyi artık hiçbir değişken göstermez.
4. `strA.contains(strB)`: "İstanbul" "tan"ı içerdiği için `true`.
5. `strB.toUpperCase();` büyük harfli "TAN" metnini döndürür, ama nesnenin içindeki veriyi değiştirmez ve dönen değer hiçbir yere atanmaz.
6. `System.out.println(strB);` hâlâ küçük harfli `tan` yazar.
7. `strA.contains(strB)`: içerik değişmediği için yine `true`.
8. `strB = strB.toUpperCase();` bu kez dönen büyük harfli metin `strB`'ye atanır; `strB` artık içeriği "TAN" olan bir nesneyi gösterir.
9. `System.out.println(strB);` `TAN` yazar.
10. `strA.contains(strB)`: "İstanbul"da "TAN" büyük harflerle geçmediği için `false`.

Hoca kodu Eclipse'te çalıştırdı; konsol çıktısı şudur (ekrandan, 01:40:00):

```text
false
true
tan
true
TAN
false
```

Kod `java` ile çalıştırıldı ve aynı çıktı alındı.

## 14. Math Sınıfı ve Statik Metotlar

`Math` sınıfı da `random` gibi çok kullanışlı metotları olan önemli bir sınıftır. Slayttaki bilgiler (ekrandan, 01:45:00):

- Bu sınıfın yaygın matematik işlevleri için statik metotları vardır.
- `public static double Math.random( )`: pozitif işaretli, 0.0'a eşit ya da büyük ve 1.0'dan küçük bir `double` değer döndürür.

```java
package nyp01c;
public class MathOps01 {
    public static void main(String[] args) {
        double value = Math.random();
        System.out.println("The generated random value is: " + value);
    }
}
```

Hoca burada olası bir itirazı ele aldı: şimdiye kadar öğrenilene göre bir nesnenin metodunu çağırmak için önce o sınıftan nesne oluşturmak gerekir. Ama `static` anahtar sözcüğü anlatılırken söylendiği gibi, `static` sözcüğü üye alanlar ve üye metotlar için kullanılabilir; bir metot statik tanımlanmışsa onu çağırmak için sınıftan nesne oluşturmaya gerek yoktur, doğrudan `SınıfAdı.metotAdı` biçiminde çağrılır. `random` `Math` sınıfının statik bir metodu olduğu için `Math.random()` diye doğrudan çağrılır ve dönen `double` değer konsola yazdırılır.

`Math` sınıfının diğer önemli metotları:

- `abs`: verilen değerin mutlak değerini döndürür.
- `max`: iki ilkel değerden büyük olanı döndürür; örneğin iki `double` alıp `double` döndüren sürümü.
- `min`: iki değerden küçük olanı döndürür.
- `ceil`: yukarı yuvarlar; 3.1 verilirse 4 döner.
- `floor`: aşağı yuvarlar; 3.9 verilirse 3.0 döner.
- `round`: en yakın değere yuvarlar.
- `sqrt`: argümanın karekökünü döndürür.

`java` ile denendiğinde `Math.ceil(3.1)` = `4.0`, `Math.floor(3.9)` = `3.0`, `Math.max(2.0, 5.0)` = `5.0`, `Math.sqrt(16)` = `4.0` çıktı.

> **Hocanın vurgusu:** Sınavda "bir rastgele sayı üretip şu amaçla kullanın" denirse, `Math` sınıfını ya da `random` metodunu kullanmanız gerektiği söylenmeyecek. `Math` sınıfının metotlarını ezbere bilmeli ve kodda kullanabilmelisiniz.

**Soru:** C'de gerçekten rastgele bir sayı elde etmek için zaman kütüphanesini kullanıp bir sayıyla çarpıyorduk. Burada böyle bir şeye gerek var mı?
**Cevap:** Burada yok. `Math` sınıfındaki `random` herhangi bir argüman almaz. İleride bir `Random` sınıfı da öğrenilecek; o, girdi olarak argüman alabilir ve bunlardan biri zaman olabilir, böylece üretim daha da farklılaşır. Rastgele sayı sınıfları bilgisayardaki kuvars kristaline dayalı saatten değer alabilir ya da farklı bir rastgele sayı üreteci kullanabilir.

## 15. java.util.Random Sınıfı

Hoca, paylaşılan kodlarda `round` metodunun ve `Random` sınıfının örneklerini gösterdi. `Random` sınıfı `java.util` paketindedir. `java.util` paketindeki bütün sınıfları içe aktarmak için paket adından sonra nokta ve yıldız yazılır: `import java.util.*;`.

Eclipse'teki örnek (ekrandan, 01:50:00):

```java
package nyp01c;

import java.util.*;

public class RandomOps {
    public static void main(String[] args) {
        Random generator = new Random();
        int intVal = generator.nextInt();
        System.out.println("I have got " + Math.abs(intVal) + " pebbles.");
        int bounded = generator.nextInt(11);
        System.out.println("I have painted my " + bounded + " fingers.");
    }
}
```

Bir `Random` nesnesi oluşturulur ve ondan bir tamsayı istenir. `Random`'ın birden çok kurucusu vardır: parametresiz kurucu kullanılabileceği gibi farklı tohum (seed) değerleri, örneğin zaman değeri de verilebilir. İkinci çağrıda bir argümanla yine bir tamsayı istenir.

Kod `java` ile çalıştırıldı (sonuçlar rastgele olduğu için her çalıştırmada değişir), örneğin `I have got 1389739981 pebbles.` ve `I have painted my 4 fingers.`.

> **Ders sonrası not:** Hoca `nextInt(11)` için "isteyeceğim değerin kaçıncı sırada olduğunu söyleyebilirim" dedi. Doğrusu büyük olasılıkla argümanın bir üst sınır olduğudur: `nextInt(11)` 0 ile 10 arasında (0 ve 10 dahil) bir tamsayı döndürür.

> **Hocanın vurgusu:** Paylaşılan sınıflardaki bütün `Math`, `Random` ve `String` örneklerinden sorumlusunuz. Kodları çalıştırmalı, içlerini okumalı, değiştirmeyi denemeli ve öğrenmelisiniz; sınavda "bunu ilk defa görüyorum" deme şansınız yok.

## 16. Komut Satırı Giriş/Çıkış: Scanner

Konsola bir şey yazmak için `System.out`'un `println` ve `print` metotları kullanılır. Kullanıcıdan bir şey almak için ise `Scanner` sınıfı kullanılır.

Slayttaki bilgiler (ekrandan, 01:55:00):

- `java.util.Scanner` sınıfıyla giriş işlemleri (JDK 5.0 ve sonrası).
- İlkleme: `Scanner in = new Scanner(System.in);`
- `System.in`: `java.io.InputStream` türünde `public static` bir üye.
- Girdi almak için metotlar (her seferinde bir öğe): `String nextLine()`, `int nextInt()`, `float nextFloat()`, ...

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

`Scanner` de `Math` ve `Random` gibi `java.util` paketindedir. `java.util.*` bunların hepsini içe aktarır; bu örnekte özellikle `Scanner` sınıfı eklenmek istendiği için `import java.util.Scanner;` yazılmıştır.

Akış:

1. `Scanner` nesnesi oluşturulur. Girdi olarak `System.in` alır; hocanın anlatımıyla bu, konsol ile JVM'in belleği arasında bir kanal kurar. Bir `Scanner` nesnesi oluşturulurken varsayılan argüman `System.in`'dir. Nesnenin referansı türü `Scanner` olan değişkene atanır.
2. Konsola bir soru yazılır ve kullanıcıdan karşılık istenir. `Scanner` ile bir şey almak için metotlarından biri çağrılır: burada `nextLine` ile ad alınır.
3. Konsola başka bir soru yazılır ve `nextInt` ile tamsayı değeri alınır.
4. Değerler konsola yazılır.
5. Son olarak `Scanner` nesnesi `close` metoduyla kapatılır, çünkü konsol ile bellek arasındaki o kanala artık gerek yoktur.

Kod `java` ile örnek bir ad ve 7 yaşı girilerek çalıştırıldı; çıktının sonu `Next year, you'll be 8.` oldu.

### 16.1 nextInt sonrasında nextLine tuzağı

Hocanın dikkat çektiği bir durum: önce `nextInt` ile bir tamsayı, hemen ardından metin değeri alınmak istenirse, `nextInt`'ten hemen sonra bir `nextLine` yazmak gerekir. Bu, `Scanner` nesnesinin gerçekleştirilme biçiminden kaynaklanan bir durumdur: `nextInt`'in hemen ardından çalışan `nextLine` beklemeden ileri geçer ve programın kullanıcının yazacağı metni yakalamadan tamamlanmasına yol açar. Çözüm: `nextInt`, `nextFloat`, `nextDouble` gibi sayısal bir okumadan sonra `nextLine` bir kez boşa çağrılır, ikinci `nextLine` yazılan metni yakalar. Hoca bunun `Scanner` için Java'nın yayımladığı öğreticide de anlatıldığını söyledi.

Bu durum `java` ile denendi: girdi olarak önce bir sayı, sonra bir metin verildiğinde, `nextInt`'ten sonraki ilk `nextLine` boş metin döndürdü, ikinci `nextLine` metni okudu.

> **Ek bilgi (derste anlatılmadı):** Nedeni, `nextInt`'in yalnız sayıyı okuyup kullanıcının Enter tuşuyla girdiği satır sonu karakterini tamponda bırakmasıdır. Ardından gelen `nextLine` bu satır sonuna kadar olan boş metni okuyup hemen döner.

### 16.2 Tam örnek ve sıra geleneği

Son olarak hoca o ana kadar öğrenilenleri birleştiren tam bir örnek gösterdi: bir paket, `java.util` altındaki `Scanner`'ın (`java.util.*` ile) içe aktarılması, bir üye alanı olan `Car` sınıfı, getter ve setter metotları, tek parametreli kurucu, `void` dönen `introduceSelf` metodu ve `main` metodu. Bu örnekte kurucu getter ve setter'lardan sonra yazılmıştı. Hoca bunun derleyici hatası vermediğini, ama gelenek olarak önce kurucunun yazıldığını ve öyle yapılması gerektiğini söyledi. <!-- BELİRSİZ: bu slaytın kodu karelerde görünmüyor. -->

## Örnek Sorular

**Soru 1** (ekrandan, 01:35:00): Aşağıdaki programın çıktısı nedir?

```java
String strA = "İstanbul", strB = "Yıldız";
System.out.println(strA.contains(strB));
strB = "tan";
System.out.println(strA.contains(strB));
strB.toUpperCase();
System.out.println(strB);
System.out.println(strA.contains(strB));
strB = strB.toUpperCase();
System.out.println(strB);
System.out.println(strA.contains(strB));
```

> **Çözüm (derste verildi, ekrandan 01:40:00; java ile doğrulandı):** `false`, `true`, `tan`, `true`, `TAN`, `false`. `toUpperCase()` metni yerinde değiştirmez; sonuç atanmadıkça `strB` küçük harfli kalır.

**Soru 2** (ekrandan, 01:10:00): `int number1 = 12, number2 = 25;` için `number1 | number2` ve `number1 & number2` kaçtır?

> **Çözüm (OR derste verildi; AND sonucu derste söylenmedi, java ile doğrulandı):** `00001100 | 00011001 = 00011101 = 29`; `00001100 & 00011001 = 00001000 = 8`.

**Soru 3** (ekrandan, 01:05:00): `Integer sarma1 = 1, sarma2 = 7;` için `sarma1.compareTo(sarma2)` ne döndürür?

> **Çözüm (derste verildi):** `-1`; argüman (7) çağıran nesnedeki değerden (1) büyüktür.

**Soru 4** (ekrandan, 01:30:00): `"A string!".compareTo("This is another one.")` çağrısının sonucu pozitif mi negatif mi?

> **Çözüm:** Derste sonucun eksi olduğu söylendi; `'A'` sözlük sırasında `'T'`'den önce gelir. `java` ile çalıştırıldığında değer `-19` çıktı (derste sayısal değer verilmedi).

**Soru 5** (derste sözlü, 00:46:00): Aynı sınıfta, biri plaka biri şasi numarası için iki ayrı tek parametreli `String` kurucu yazılırsa ne olur?

> **Çözüm (derste verildi):** İki kurucunun imzası aynıdır (aynı ad, aynı parametre türü), derleyici hata verir. Parametre adlarının farklı olması sonucu değiştirmez.

**Soru 6** (derste sözlü, 00:35:28): Kurucuların dönüş değeri olmadığı söylendi; oluşturulan nesnenin referansını döndürmüyor mu?

> **Çözüm (derste verildi):** Bildirimde dönüş tipi yazılmaz, ama sonuçta sınıf türünde bir nesnenin referansı elde edilir (bkz. bölüm 2'deki ek bilgi).

**Soru 7** (derste sözlü, 01:48:09): Java'da `Math.random()` için C'deki gibi zamanla tohumlamaya gerek var mı?

> **Çözüm (derste verildi):** Hayır; `Math.random()` argüman almaz. Tohum (ör. zaman) verilebilen ayrı bir `java.util.Random` sınıfı vardır.

## Dersin Toparlaması

Bu derste `Car` örneği üzerinden sınıf ile nesne ilişkisi, kurucu metodun kuralları, derleyicinin kurucu yoksa sıfır parametreli kurucu eklemesi, `private` üye alanlar ve getter/setter düzeni pekiştirildi. `main` içindeki atamalarda önce sağ tarafın yürütüldüğü, nesnenin bellekte bir yere konup referansının değişkene atandığı gösterildi; aynı akış UML sıralı diyagramıyla çizildi. Metot imzası kavramıyla aynı imzalı iki kurucu ya da metodun derlenmediği anlatıldı ve Eclipse'te `main`'in ayrı bir test sınıfında tutulabileceği gösterildi.

Dersin ikinci yarısında Java'nın sekiz ilkel türü, bellek gereksinimleri, sarmalayıcı sınıflar ve otomatik kutulama, aritmetik/kısaltma ve bit düzeyi operatörler, ardından `String`, `Math`, `Random` ve `Scanner` sınıflarının sık kullanılan metotları işlendi. Hoca bir sonraki derste metot parametreleri ve kontrol akışı konusuyla devam edileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
