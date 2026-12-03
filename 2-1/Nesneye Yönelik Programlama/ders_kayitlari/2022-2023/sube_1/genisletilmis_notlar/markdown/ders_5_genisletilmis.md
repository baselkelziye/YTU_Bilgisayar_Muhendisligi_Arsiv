# Ders 5 Genişletilmiş Notu: Nesneler Arası İlişkilerin Kodlanması: İki Yönlü Association, Aggregation, Composition ve Gallery Örneği

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin yeri ve konu listesi
- 2. Tek yönlü association: Person-Car örneği (tekrar)
- 3. Null denetimi
- 4. MainProgram01 ve sıralama diyagramı
- 5. Sınıf diyagramlarında gizli bilgi
- 6. İki yönlü association
- 7. İki yönlü ilişkiyi tek satırda kurmak
- 8. Aggregation ve composition
- 9. Composition örneği: Gallery sınıfı
- 10. MainProgram04 ve programın çalıştırılması
- Örnek Sorular

## 1. Dersin yeri ve konu listesi

Ders büyük ölçüde İngilizce anlatılıyor; bir öğrenci sorusunun cevabı Türkçe veriliyor. Ekranda dersin konu listesi açılıyor (ekrandan, 00:25:00): Java'ya genel bakış, nesneler ve sınıflar, UML sınıf şemaları, nesne durumu, davranışı ve metotlar, ilkel tipler ve sarmalayıcılar ile metot parametrelerinin inceliği (call-by-value-of-references), nesne ve sınıf iş birlikleri ve ilişkileri, UML etkileşim (sıralama) diyagramları, kalıtım ve soyut sınıflar, arayüzler ve çoklu kalıtım, çok biçimlilik ve metot geçersiz kılma/aşırı yükleme, enum sınıfları; ikinci bölümde generic sınıflar (listeler ve map'ler), istisna yönetimi, tür dönüştürme, dosyalar ve akışlar (serileştirme), iç sınıflar ve çoklu iş parçacığına giriş.

Derste nesneler arası ilişkiler işleniyor. Hoca bu ilişkilerle birlikte UML sıralama diyagramlarından da söz edeceğini, sonraki konuların kalıtım ve soyut sınıflar, zaman kalırsa arayüzler olduğunu belirtiyor.

## 2. Tek yönlü association: Person-Car örneği (tekrar)

Önceki derste association, bir nesnenin başka bir nesneye sahip olduğu sahiplik (ownership) ilişkisi olarak tanımlanmıştı. Bu ilişkinin sınıf gösterimi `nyp02` paketindeki şu UML diyagramıdır (ekrandan, 00:20:00):

| Sınıf | Üye alanlar | Metotlar |
|---|---|---|
| `Person` | `- name : String`, `- car : Car` | `+ Person( name : String )`, `+ getName( ) : String`, `+ getCar( ) : Car`, `+ setCar( Car )`, `+ introduceSelf( ) : String` |
| `Car` | `- plate : String` | `+ Car( String )`, `+ getPlate( ) : String` |
| `MainProgram01` | (yok) | `+ main( String[ ] )` |

İlişkiler:

- `Person` 1 —owns→ 0..1 `Car`: düz çizgili ok, association.
- `MainProgram01` - - -> `Person` ve `MainProgram01` - - -> `Car`: kesikli oklar, dependency.

Bir ilişkinin association olduğunu anlamanın yolu sahip sınıfın üye alanlarına bakmaktır. Bu ilişkide sahip `Person`'dır ve üye alanlarında `Car` tipinde bir değişken vardır. 0..1 çokluğu, bir kişinin sıfır ya da bir arabası olabileceğini söyler. Bu yüzden bir `Person` nesnesi arabasız oluşturulabilir; araba sonradan `setCar` metoduyla eklenebilir. Çokluk `*` olsaydı kişinin sıfır ya da daha çok arabası olabilirdi.

Dependency ilişkisinde ise ikinci sınıf birinci sınıfın üye metotlarında geçer: ya metodun argüman kısmında ya da metodun gövdesinde. `main` metodunun argümanlarında `Car` ya da `Person` yoktur; ama ikisi de `main`'in gövdesinde geçer. Bu yüzden `MainProgram01`'den iki sınıfa da dependency vardır.

`Car` sınıfı basittir: tek üye alanı (`plate`), tek parametreli bir yapıcısı ve `getPlate` metodu vardır. `Person` sınıfının kaynak kodu şöyledir (ekrandan, 00:30:00):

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

İki üye alan vardır: biri `String`, öbürü `Car` tipindedir. Tek parametreli bir yapıcı, ad için bir getter, `car` için getter ve setter ile `introduceSelf` metodu bulunur.

## 3. Null denetimi

`introduceSelf` metodunda önce geçici bir `String` değişkeni tanımlanır ve ona bir metin atanır. Sonra slaytta "Attention!" diye işaretlenmiş `if( car != null )` denetimi gelir. Bu denetim, global `car` değişkeninin gerçekten bir nesneyi gösterip göstermediğine bakar. `car` `null` değilse koşul doğrudur ve plakayı ekleyen satır çalışır. `car` `null` ise, yani araba hiç başlatılmamışsa, o satır atlanır. Metot sonunda `intro` değeri döndürülür.

Bu denetim yapılmazsa JVM satırı çalıştırır. Satırda `car.getPlate()` çağrısı vardır; nesne oluşturulmamışsa var olmayan bir nesnenin metodu çağrılmış olur ve `NullPointerException` oluşur. Bu da programın durmasına yol açar.

> **Hocanın vurgusu:** Bir referansın metodunu çağırmadan önce nesnenin başlatılıp başlatılmadığı denetlenmelidir.

Denetim farklı biçimlerde yazılabilir. `car != null` doğruysa nesne başlatılmıştır. Aynı şey `car == null` ile de denetlenebilir: bu ifade doğruysa nesne başlatılmamış, yanlışsa başlatılmıştır.

## 4. MainProgram01 ve sıralama diyagramı

### 4.1 MainProgram01

`main` metodu tek metottur (ekrandan, 00:35:00):

```java
package nyp02;

public class MainProgram01 {
   public static void main(String[] args) {
       Person oktay;
       oktay = new Person( "Oktay Sinanoğlu" );
       Car rover = new Car( "34 OS 1934" );
       oktay.setCar( rover );
       System.out.println( oktay.introduceSelf() );
       Person aziz = new Person( "Aziz Sancar" );
       System.out.println( aziz.introduceSelf() );
   }
}
```

Önce `Person` tipinde `oktay` değişkeni tanımlanır. Eşitliğin sağ tarafında `new` ile nesne oluşturulur ve nesnenin referansı bu değişkene atanır; bundan sonra nesne bu değişkenle izlenir. Sonraki satırda bir `Car` nesnesi oluşturulur ve referansı `Car` tipindeki `rover` değişkenine atanır. `setCar` metodu bir `Car` referansı alır; `oktay.setCar( rover )` çağrısından sonra kişi nesnesi araba nesnesini bilir. Bu yüzden `oktay.introduceSelf()` hem kişinin adını hem de arabanın plakasını yazar.

Ardından ikinci bir `Person` nesnesi oluşturulur ve referansı `aziz` değişkenine atanır. Bu kişinin arabası yoktur; `introduceSelf` içindeki `if` koşulu yanlış olur, plaka satırı çalışmaz ve yalnız geçici değişkene atanan metin yazılır.

### 4.2 introduceSelf ve MainProgram01'in sıralama diyagramları

`introduceSelf` metodunun sıralama diyagramında `main` metodu, `Person` nesnesinin `introduceSelf` metodunu çağırır. `introduceSelf` içinde aynı nesnenin `getName` metodu çağrılır; bu ayrı bir kod bloğu olarak gösterilir. Sonra `Car` nesnesinin `getPlate` metodu çağrılır ve bir değer döner. Bu çağrının, arabanın `null` olmadığı denetlenerek yapıldığı diyagramda koşul olarak gösterilir. Son olarak metin değeri `main`'e döndürülür.

`MainProgram01`'in sıralama diyagramı şöyledir (ekrandan, 00:40:00):

| Sıra | Gönderen | Alıcı | Mesaj |
|---|---|---|---|
| 1 | `JVM` | `MainProgram01` | `main(...)` |
| 2 | `MainProgram01` | `oktay : Person` | `new("Oktay Sinanoğlu")` |
| 3 | `MainProgram01` | `rover : Car` | `new("34 OS 1934")` |
| 4 | `MainProgram01` | `oktay : Person` | `setCar( rover )` |
| 5 | `MainProgram01` | `oktay : Person` | `introduceSelf( )` |
| 6 | `MainProgram01` | `aziz : Person` | `new("Aziz Sancar")` |
| 7 | `MainProgram01` | `aziz : Person` | `introduceSelf( )` |

Her mesajın dönüşü kesikli bir okla gösterilir; en sonda `MainProgram01`'den JVM'e dönüş vardır.

JVM yalnız `main` metodu olan sınıfı çalıştırabilir ve program çalıştırıldığında `main` metodunu kendiliğinden çağırır. `main` içinde sırasıyla kişi nesnesi oluşturulur, araba nesnesi oluşturulur, araba kişiye atanır ve kişinin `introduceSelf` metodu çağrılır. Sonra ikinci bir kişi nesnesi oluşturulur. Her nesne ayrıdır; yeni bir nesne oluşturulduğunda diyagrama yeni bir dikdörtgen ve altına kesikli bir yaşam çizgisi eklenir. Oluşturma çağrısı nesnenin referansını döndürür. `introduceSelf` çağrısı metin değeri döndürür. Sonunda `main` metodu JVM'e döner ve program durur.

> **Hocanın vurgusu:** Sınavda bir program (örneğin bir `main` ya da `introduceSelf` gibi sıradan bir metot) verilip bu metodun sıralama diyagramının çizilmesi istenebilir. Bunun için kendi kendine alıştırma yapılmalıdır.

## 5. Sınıf diyagramlarında gizli bilgi

Sınıf diyagramlarında bazı uygulama ayrıntıları gizlenebilir. Slayttaki üç grupta üstteki çift, alttakini ima eder; üstteki ilişkiler kapalı (gizli), alttakiler açık gösterilmiştir (ekrandan, 00:45:00):

| Grup | Üstteki (gizli) gösterim | Alttaki (açık) gösterim |
|---|---|---|
| Association | `A` 1 —→ 2 `B` | `A` içinde `- b1, b2 : B`; `A` 1 —→ 2 `B` |
| Dependency | `A` 1 - - -> 1 `B` | `A` içinde `+ metot( b : B )`; `A` 1 - - -> 1 `B` |
| Elmaslı ilişki | `A` ◇— * `B` | `A` içinde `- b[ ] : B`; `A` ◇— * `B` |

İlk grupta `A` sınıfının nesnelerinin iki `B` nesnesi olabilir. Bu, `A`'nın üye alanlarında `B` tipinde iki değişken bulunduğu anlamına gelir. Ayrıntı gizlense bile association'daki çokluklara bakarak anlaşılabilir.

İkinci grupta ilişki dependency'dir; okun iki ucunda da 1 vardır. Dependency olduğu için `B`, `A`'nın üye metotlarında geçer ve yalnız bir `B` geçer. Ayrıntılı gösterimde `A`'nın bir metodunun argümanında `B` tipinde tek bir parametre vardır.

Üçüncü grupta elmas şekli vardır. Hocaya göre elmas ucuna 1 yazmakla elmas çizmek aynı şeydir. Öbür uçtaki `*` nedeniyle `A`'nın nesnelerinde sıfır ya da daha çok `B` olabilir. Bu bir association türü olduğu için `B`, `A`'nın üye alanlarında geçmelidir; sıfır ya da daha çok eleman söz konusu olduğundan bu alan bir dizidir: `- b[ ] : B`.

## 6. İki yönlü association

Tek yönlü association'ın benzeri iki yönlü association'dır. Yeni diyagramda `Person` sınıfının sıfır ya da bir `Car` nesnesi olabilir; `Car` nesnesi de sıfır ya da bir `Person` nesnesine ait olabilir. Ayrıca bir ana program vardır ve iki sınıf da bu programın `main` metodunda geçer, yani ondan iki sınıfa dependency vardır.

`Car` sınıfında artık iki üye alan vardır. Önceki örnekte yalnız `String` tipinde plaka vardı. İki yönlü ilişki kurmak istendiği için `Person` sınıfı artık `Car`'ın üye alanlarında da geçer: `Person` tipinde bir `owner` değişkeni eklenir. Tek fark budur.

`Car` sınıfında iki yapıcı vardır: biri tek parametreli, öbürü iki parametreli. Araba nesnesi yalnız plakayla ya da plaka ve sahip nesnesiyle oluşturulabilir. `owner` için getter ve setter, `plate` için bir setter ve bir `introduceSelf` metodu eklenir; önceki örnekte yalnız `Person`'da `introduceSelf` vardı. `Car.introduceSelf` önce bir `String` tanımlar ve ona metin atar. Sonra `owner` nesnesinin başlatılıp başlatılmadığını denetler; denetim doğruysa, yani bir `Person` nesnesi varsa, metne sahibin bilgilerini ekler ve tüm metni döndürür.

<!-- BELİRSİZ: İki yönlü örnekteki Car sınıfının tam kaynak kodu karelerde görünmedi; yukarıdaki yapı altyazıdaki anlatımdan kuruldu. -->

`nyp03` paketindeki ana program şöyledir (ekrandan, 00:50:00):

```java
01 package nyp03;
02 public class MainProgram02 {
03 public static void main(String[] args) {
04         Person oktay = new Person("Oktay Sinanoğlu");
05         Car rover = new Car("06 OS 1934");
06         oktay.setCar(rover);
07         rover.setOwner(oktay);
08         System.out.println( oktay.introduceSelf() );
09         System.out.println( rover.introduceSelf() );
10
11         Person aziz = new Person("Aziz Sancar");
12         Car honda = new Car("47 AZ 1946");
13         aziz.setCar(honda);
14         honda.setOwner(aziz);
15         System.out.println( aziz.introduceSelf() );
16         System.out.println( honda.introduceSelf() );
17     }
18 }
```

Kişi nesnesi ve araba nesnesi oluşturulur. 6. satırda araba kişiye, 7. satırda kişi arabaya atanır. Bu noktada iki nesne birbirini gösterir: kişi nesnesinden araba nesnesinin, araba nesnesinden kişi nesnesinin metotları çağrılabilir. Sonra iki nesnenin `introduceSelf` metotları çağrılır. Aynı işlem ikinci kişi ve ikinci araba için tekrarlanır.

## 7. İki yönlü ilişkiyi tek satırda kurmak

Hoca şu soruyu soruyor: 6. ve 7. satırlardaki iki ayrı çağrı tek satırda yapılabilir mi? Bu soru önemlidir, çünkü bazen araba kişiye eklenir ama öbür yöndeki atama unutulur. Yalnız bir yönde referans eklenirse iki yönlü ilişki eksik kalır.

Cevap evettir, ama hem `Car` hem `Person` sınıfında değişiklik gerekir.

### 7.1 Car yapıcısında setOwner çağrısı

İlk değişiklik `Car`'ın yapıcısındadır: iki parametreli yapıcı, kendisine verilen sahip nesnesiyle `setOwner` metodunu çağırır. Bu durumda kişi nesnesi, araba nesnesinden önce oluşturulmuş olmalıdır; araba oluşturulurken yapıcıya önceden oluşturulmuş kişi nesnesinin referansı verilir. `setOwner` metodu bu sahibi arabanın üye alanına atar. Böylece araba oluşturulurken sahibine giden referans da kurulmuş olur.

<!-- BELİRSİZ: Yapıcının tam kodu karelerde görünmedi; setOwner çağrısı altyazıdaki anlatımdan alındı. -->

### 7.2 setCar ve setOwner metotlarının değiştirilmesi

İkinci değişiklik iki set metodundadır (ekrandan, 01:05:00):

```java
package nyp03b;
public class Person {
        /*the rest is the same*/
        public void setCar( Car car ) {
                this.car = car;
                if( car.getOwner() != this )
                        car.setOwner(this);
        }
}

package nyp03b;
public class Car {
        /*the rest is the same*/
        public void setOwner( Person owner ) {
                this.owner = owner;
                if( owner.getCar() != this )
                        owner.setCar(this);
        }
}
```

Eskiden `setCar`, gelen arabanın referansını kişinin üye alanına atayıp bitiyordu. Şimdi ek olarak gelen arabanın sahibinin bu kişiden (`this`) farklı olup olmadığına bakılır. Farklıysa arabanın `setOwner` metodu bu kişinin referansıyla çağrılır. `setOwner` de aynı biçimde değiştirilir: gelen kişinin arabası bu araba değilse kişinin `setCar` metodu bu arabanın referansıyla çağrılır. Bu eklemeler iki yönlü ilişkiyi kendiliğinden kurar.

Bu değişiklikten sonraki ana program şöyledir (ekrandan, 00:55:00):

```java
package nyp03c;
public class MainProgram03 {
        public static void main(String[] args) {
                Person oktay = new Person("Oktay Sinanoğlu");
                Car rover = new Car("06 OS 1934", oktay);
                System.out.println( oktay.introduceSelf() );
                System.out.println( rover.introduceSelf() );
        }
}
```

Artık `main` içinde setter'larla nesneleri birbirine tanıtmaya gerek kalmaz. `oktay.introduceSelf()` arabayı, `rover.introduceSelf()` sahibini yazar, çünkü iki nesne birbirini gösterir.

### 7.3 Çağrıların adım adım izlenmesi

Bir öğrenci, metot içindeki işlemlerin `owner` parametresini nasıl değiştirdiğini sordu; hoca akışı Türkçe olarak adım adım tekrarladı.

**Soru:** Metot içinde yapılan işlemler `owner`'ı nasıl değiştiriyor?

**Cevap:** Akış şöyledir:

1. Önce `Person` nesnesi oluşturulur.
2. Sonra `Car` nesnesi iki parametreli yapıcıyla oluşturulur. Birinci parametre plaka, ikinci parametre oluşturulmuş kişi nesnesinin referansıdır.
3. Yapıcı, aynı nesnenin `setOwner` metodunu bu referansla çağırır.
4. `setOwner` önce kişi referansını arabanın `owner` alanına atar. Artık araba, kişi nesnesinin nerede olduğunu bilir.
5. Sonra `owner.getCar()` çağrılır. Kişi nesnesi henüz bu arabadan habersiz olduğu için `null` döner. `null` ile `this` (içinde bulunulan araba nesnesinin referansı) farklıdır; koşul doğrudur.
6. Bu yüzden kişinin `setCar` metodu arabanın referansıyla çağrılır. Kişi, arabanın referansını kendi `car` alanına atar. Artık ilk oluşturulan kişi nesnesi de arabayı tanır.
7. `setCar` içinde de denetim yapılır: `car.getOwner()` çağrılır. Arabaya bu kişinin referansı en başta yapıcıda verildiği için dönen referans `this` ile aynıdır; koşul yanlıştır ve `setOwner` yeniden çağrılmaz.

Referanslar parametre olarak geçirildiği için her nesne bu referansları kullanarak öbür nesnenin metotlarını çağırabilir. Bir nesne, öbür nesnenin içindeki değişkeni ancak o nesnenin set metodunu kullanarak değiştirir.

> **Ek bilgi (derste anlatılmadı):** `!= this` denetimi karşılıklı çağrıların sonsuz bir döngüye girmesini önler. Denetim olmasaydı `setCar` `setOwner`'ı, `setOwner` de yeniden `setCar`'ı çağırır ve yığın taşması (`StackOverflowError`) oluşurdu.

## 8. Aggregation ve composition

### 8.1 Aggregation

Aggregation aslında bir tür association'dır. Aggregation da sonraki composition da association'ın genişletilmiş biçimleridir. Aggregation association'dan biraz daha güçlüdür, ama özünde yine association'dır.

Slayttaki tanım şöyledir (ekrandan, 01:15:00):

- Zayıf bir bütün-parça (whole-part) ilişkisidir.
- Gösterim: `A` ◇— `B` (aggregation). `A` örneklerinin birden çok `B` örneği vardır; `A` bütün, `B` parçadır.
- Diyagramda gösterilmese bile aggregation şunları ima eder: elmas ucunda 1, öbür uçta `*` çokluk ve ok.
- Aggregation association'dan yalnız kavramsal olarak güçlüdür: ilişkinin sıradan bir association'dan daha sıkı kuralları olduğunu ima eder. Örneğin bir otobüs hattı en az iki duraktan oluşur ve hatta yeni durak eklemenin kuralları vardır.
- Örnek diyagram: `Bus Route` 1 ◇—→ 2..* `Stop`.

Bir otobüs hattının en az iki durağı olmak zorundadır, çünkü bir hattın bir başlangıç ve bir bitiş noktası olmalıdır. Elmas 1 anlamına gelir; elmas ya da 1 yazılabilir, ikisi aynıdır, bazen ikisi birlikte görülür. Ayrıca bir durak birden çok hatta bulunabilir; yalnız tek bir hatta ait olmak zorunda değildir.

### 8.2 Composition

Composition da association'ın genişletilmiş bir biçimidir ve aggregation'dan biraz daha güçlüdür; daha güçlü bir bütün-parça ilişkisi olarak düşünülebilir. Örnek: takım ve takım oyuncusu. Bir takımın sıfır ya da daha çok oyuncusu olabilir, ama ikinci nesne yalnız birinciye ait olabilir: bir oyuncu yalnız bir takımda oynar, başka takım nesnelerine ait olamaz.

<!-- BELİRSİZ: Composition slaytındaki UML gösterimi karelerde görünmedi; takım-oyuncu örneği altyazıdan alındı. -->

Üç ilişkide de bir sahiplik vardır: oyuncular takıma, duraklar hatta aittir; hat bu duraklardan oluşur. Aggregation'da hattın en az iki durağı olma zorunluluğu gibi biraz daha güçlü bir ilişki, composition'da ise parçanın yalnız bir bütüne ait olabilmesi gibi daha da güçlü bir ilişki görülür.

### 8.3 Kodlama

Association, aggregation ve composition güçlerine göre ayırt edilse de kodlanmaları hemen hemen aynıdır. Bu ilişkiler veri yapılarıyla kurulur: diziler, listeler, yığınlar, kuyruklar, ağaçlar. Şimdiye kadar yalnız diziler görüldü; diğer veri yapıları dersin ilerisinde görülecek.

> **Ek bilgi (derste anlatılmadı):** UML'de aggregation içi boş elmasla (◇), composition içi dolu elmasla (◆) gösterilir. Composition'da parçanın yaşam süresi genellikle bütüne bağlıdır: bütün yok edilince parçalar da yok olur.

## 9. Composition örneği: Gallery sınıfı

### 9.1 Problem ve UML diyagramı

Problem: satılacak birden çok arabayla ilişkili bir `Gallery` sınıfı oluşturulacak ve önceki örnekteki `Car` sınıfı yeniden kullanılacak. Slaytta, yalnız plakayı parametre alan bir yapıcı eklemek yerine galeri sahibinin geçici bir sahip olarak atanabileceği de söyleniyor.

<!-- BELİRSİZ: Problem tanımının slayt metni karelerde görünmedi; altyazıdan özetlendi. -->

> **Hocanın vurgusu:** Sınavda UML sınıf gösterimi istendiğinde paket, paketin içinde sınıflar, her sınıfta sınıf gösteriminin üç bölümü ve nesneler arasındaki ilişkiler görülmek istenir.

`nyp04` paketinin UML sınıf diyagramı şöyledir (ekrandan, 01:25:00):

| Sınıf | Üye alanlar | Metotlar |
|---|---|---|
| `Person` | `- name : String`, `- car : Car` | `+ Person( name : String )`, `+ getName( ) : String`, `+ getCar( ) : Car`, `+ setCar( Car )`, `+ introduceSelf( ) : String` |
| `Car` | `- plate : String`, `- owner : Person` | `+ Car( plateNo : String, Person )`, `+ getOwner( ) : Person`, `+ setOwner( Person )`, `+ getPlate( ) : String`, `+ setPlate( ) : String`, `+ introduceSelf( ) : String` |
| `Gallery` | `- galleryName : String`, `- cars : Car[]`, `- carCount : int`, `- galleryOwner : Person` | `+ Gallery( name : String, owner : Person )`, `+ getGalleryName( ) : String`, `+ setGalleryName( galleryName : String )`, `+ addCar( car : Car ) : boolean`, `+ searchCar( aCar : Car ) : boolean`, `+ searchCar( plate : String ) : Car`, `+ removeCar( plate : String ) : Car`, `+ sellCar( plate : String, newOwner : Person ) : boolean`, `+ introduceSelf( ) : String` |
| `MainProgram04` | (yok) | `+ main( String[ ] )` |

İlişkiler:

- `Person` 1 ←→ 1 `Car`: iki yönlü association. Kişinin tek bir `Car` tipinde, arabanın tek bir `Person` tipinde üye alanı olduğu için iki uçtaki çokluk 1'dir.
- `Gallery` 1 → 1 `Person`: galerinin tek bir sahibi vardır (`galleryOwner`).
- `Gallery` 1 — * `Car`: composition. Galeri arabalardan oluşur; bir galerinin sıfır ya da daha çok arabası olabilir. Bunu `cars : Car[]` dizisi ve sayaç olarak `carCount` sağlar.
- `MainProgram04` - - -> `Gallery` ve `MainProgram04` - - -> `Car`: `main` metodunda iki sınıf da geçtiği için dependency.

> **Hocanın vurgusu:** Sınavda bir problem tanımı verilip UML diyagramı ve örneğin `Gallery` sınıfının Java kodu istenebilir. Ya da UML diyagramı verilip bir sınıfın yazılması istenebilir. UML'den bazı bilgiler (örneğin getter ve setter metotları) silinip eksik bilginin bulunup diyagrama eklenmesi de istenebilir.

> **Ders sonrası not:** Diyagramda `Car` için `+ setPlate( ) : String` yazıyor; bir setter'ın normalde parametre alması ve `void` döndürmesi beklenir (örneğin `+ setPlate( plate : String )`). Büyük olasılıkla slayttaki gösterim bir yazım hatasıdır.

### 9.2 Üye alanlar ve yapıcı

`Gallery` sınıfının başı şöyledir (ekrandan, 01:30:00):

```java
package nyp04;
public class Gallery {
        private String galleryName;
        private Car[] cars;
        private int carCount;
        private Person galleryOwner;

        public Gallery( String galleryName, Person galleryOwner ) {
            this.galleryName = galleryName; this.galleryOwner = galleryOwner;
            carCount = 0;
            cars = new Car[30];
        }
        public String getGalleryName() { return galleryName; }
        public void setGalleryName(String galleryName) {
           this.galleryName = galleryName;
        }
        public String introduceSelf( ) {
           String intro = "This is a car gallery named "+ galleryName;
           intro += ",  owned by " + galleryOwner.getName();
           intro += ". There are currently " + carCount + " cars to sell.";
           return intro;
        }
```

Üye alanlarda galerinin adı (`String`), arabalar (`Car` dizisi, çünkü bir galerinin sıfır ya da daha çok arabası olabilir), galerideki araba sayısını izlemek için bir tam sayı ve galerinin sahibini gösteren `Person` tipinde bir değişken vardır.

Yapıcı iki parametre alır: galerinin adı ve galerinin sahibi olan kişi nesnesi. Yapıcı bu iki üye alanı günceller, araba sayacını sıfırlar ve 30 boyutunda bir `Car` dizisi oluşturup referansını `cars` alanına atar. Slayttaki notta belirtildiği gibi burada hiçbir yapıcı çalışmaz; bu yalnız dizi için bellek ayrılmasıdır. `cars` 30 hücreli bir diziyi gösterir, ama dizinin hücreleri şu an boştur: dizi araba nesnelerini tutmakla görevlidir, ancak hücrelerde henüz nesne yoktur. Galeri adı için getter ve setter vardır; `introduceSelf` galeri hakkında bilgi veren bir metin döndürür.

### 9.3 addCar metodu

```java
public boolean addCar( Car aCar ) {
   if(!searchCar(aCar) && carCount < cars.length ) {
      cars[ carCount ] = aCar;
      carCount++;
      return true;
   }
   return false;
}//end addCar
```

(ekrandan, 01:35:00)

`addCar` çağrılırken galeriye eklenecek araba nesnesi verilir. İki şey denetlenir: araba galeride zaten var mı ve galerideki araba sayısı dizinin uzunluğundan (30) küçük mü. Slayttaki notta şöyle deniyor: dizinin boyutu `cars.length` ile öğrenilebilir, ama dizideki eleman sayısı öğrenilemez. Bu yüzden `maxCar` gibi bir değişkene gerek yoktur, ama `carCount` gibi bir değişken gerekir (alternatif olarak `public final static int maxCar = 30; private int carCount;` yazılabilir).

Adım adım izleme:

1. Galeri yeni açılmıştır, `carCount = 0`'dır ve bir araba eklenmek isteniyor.
2. `searchCar(aCar)` arabanın galeride olup olmadığına bakar; cevap hayırdır, `false` döner. Önündeki `!` bunu `true` yapar.
3. `carCount` 0 olduğu için 30'dan küçüktür; bu da `true`'dur. Tüm `if` koşulu doğrudur.
4. `cars[0] = aCar;` ile dizinin ilk hücresi yeni arabayı gösterir.
5. Bir araba eklendiği için `carCount` 1 olur ve `true` döndürülür.
6. Sonraki araba için aynı denetimler yapılır; bu kez araba `cars[1]`'e konur ve `carCount` 2 olur.

Yani `carCount` hem arabaların sayısını izler hem de dizide sıradaki hücrenin numarasını belirler.

> **Hocanın vurgusu:** Her ekleme işleminde istisnasız bu iki denetim yapılmalıdır: nesne galeride zaten var mı ve sayı izin verilen en büyük dizi uzunluğundan küçük mü. Hoca bu denetim yapılmazsa sınavda en az beş puan kaybedileceğini söyledi.

> **Ders sonrası not:** Hoca denetim yapılmazsa `NullPointerException` oluşacağını söyledi. Büyük olasılıkla doğrusu şudur: dizi doluyken uzunluk denetimi yapılmazsa `cars[30]` yazılmaya çalışılır ve `ArrayIndexOutOfBoundsException` oluşur; varlık denetimi yapılmazsa aynı araba galeriye iki kez eklenir.

Slaytta ayrıca şu öneriler var: önce eklenecek arabanın dizide olup olmadığını başka bir metotla (`searchCar`) denetlemek akıllıcadır; bir arabanın nasıl satılacağı `sellCar` metoduyla kodlanır. Para konusu da hesaba katılsaydı ne olurdu sorusu alıştırma/ödev olarak bırakılıyor.

### 9.4 searchCar metotları ve overloading

```java
public boolean searchCar( Car aCar ) {
    for( Car car : cars )
        if( car == aCar )
            return true;
    return false;
}
public Car searchCar( String plate ) {
    for( int i = 0; i < carCount; i++ )
        if( cars[i].getPlate().compareTo(plate) == 0 )
            return cars[i];
    return null;
}
```

(ekrandan, 01:40:00)

Birinci `searchCar` bir araba nesnesi alır ve for-each döngüsü kullanır. Daha önce görülen döngü türlerinden biri klasik `for`, bu ise for-each'tir. Döngü `cars` dizisinin 0 numaralı hücresinden başlayarak her nesneyi sırayla yerel geçici değişkene (`car`) atar ve gövdeyi çalıştırır. Gövdede o hücredeki araba ile metoda verilen arabanın aynı olup olmadığı denetlenir. Aynıysa `true` döner, yani araba galeridedir; döngü biterse `false` döner.

İkinci `searchCar` arabayı plakayla arar. Klasik `for` döngüsü `i = 0`'dan başlar, araba sayısı (`carCount`) kadar döner ve her yinelemeden sonra `i`'yi artırır. Her hücredeki arabanın referansı alınır, `getPlate` ile plaka metni elde edilir ve `String` sınıfının daha önce gösterilen `compareTo` metoduyla verilen plakayla karşılaştırılır. Sonuç 0 ise plakalar aynıdır; araba galeridedir ve referansı döndürülür. Hiç eşleşme yoksa `null` döner, yani araba dizide yoktur.

Aynı sınıfta aynı adlı iki metot vardır. İmzaları farklı olduğu sürece aynı adlı metotlar aynı sınıfta bulunabilir; buna overloading (aşırı yükleme) denir. Slaytta da `searchCar` metodunun aşırı yüklenebileceği belirtiliyor.

> **Ders sonrası not:** Hoca metot imzasını dönüş değeri ile argümanların birlikte oluşturduğunu söyledi. Java'da metot imzası yalnız metodun adı ve parametre tiplerinden oluşur; dönüş tipi imzaya dahil değildir. Bu örnekte iki metot parametre tipleriyle (`Car` ve `String`) ayrıldığı için overloading geçerlidir.

### 9.5 removeCar metodu

IDE'de görünen kod şöyledir (ekrandan, 01:50:00):

```java
public Car removeCar( String plate ) {
    for( int i = 0; i < carCount; i++ ) {
        if( cars[i].getPlate().compareTo(plate) == 0 ) {
            Car theCar = cars[i];
            for( int j = i; j < carCount; j++ )
                cars[j] = cars[j+1];
            cars[carCount-1] = null; carCount--;
            return theCar;
```

<!-- BELİRSİZ: Metodun son satırları (döngü dışındaki dönüş) karede görünmedi; anlatıma göre araba bulunamazsa null döner. -->

Araba plakayla silinir. Döngü 0'dan `carCount`'a kadar dizideki her arabanın plakasını verilen plakayla karşılaştırır. Eşitse aranan araba galeridedir; referansı geçici `theCar` değişkenine atanır. Araba dizinin ortasından silindiği için iç `for` döngüsü sonraki indislerdeki değerleri birer geri kaydırır. Sonra eskiden bir arabayı gösteren son dolu indise `null` atanır, toplam araba sayısı bir azaltılır ve silinen arabanın referansı döndürülür.

> **Ders sonrası not:** İç döngü `j < carCount` olduğu için galeri tam doluyken (`carCount = 30`) `cars[j+1]` ifadesi `cars[30]`'a erişir ve `ArrayIndexOutOfBoundsException` oluşur. Bu durum `java` ile çalıştırılarak denendi. Döngü koşulu `j < carCount - 1` olarak yazılırsa sorun ortadan kalkar.

### 9.6 sellCar metodu

`sellCar` iki parametre alır: arabanın plakası ve arabanın yeni sahibinin referansı. Bir arabayı satmak için önce galeriden çıkarmak gerekir. Bu yüzden `sellCar` içinde plakayla `removeCar` çağrılır; bu çağrı arabayı siler ve silinen arabanın referansını döndürür. Bu referans `soldCar` değişkenine atanır. `soldCar` `null` değilse arabanın sahibi yeni sahip yapılır ve `true` döndürülür; değilse `false` döndürülür.

<!-- BELİRSİZ: sellCar metodunun kaynak kodu karelerde görünmedi; yukarıdaki akış altyazıdaki anlatımdan alındı. -->

> **Hocanın vurgusu:** `sellCar` yazılırken silme işlemi yeniden yazılmadı, `removeCar` kullanıldı. Sınavda bir metot istendiğinde aynı sınıfın başka metotlarının kullanılıp kullanılamayacağına bakılmalı, kullanılabiliyorsa kullanılmalıdır. Başka metotların gövdesini yeni bir metotta tekrar yazmak beklenmez; amaç yeniden kullanılabilirliktir.

## 10. MainProgram04 ve programın çalıştırılması

Ana program şöyledir (ekrandan, 01:45:00; galeri sahibinin adı burada genel bir adla değiştirildi):

```java
package nyp04;
public class MainProgram04 {
    public static void main(String[] args) {
        Gallery cars4U = new Gallery("Cars 4 U",
                new Person("Galeri Sahibi"));
        Car bmw = new Car("34 RA 440", null);
        Car audi = new Car("06 AC 432",null);
        if( cars4U.addCar(bmw) ) {
            System.out.println("Adding operation succeeded");
        }
        else { System.out.println("Adding operation failed"); }
        cars4U.addCar(audi);
        System.out.println(cars4U.introduceSelf());
        System.out.println(bmw.introduceSelf());
        if( cars4U.searchCar(bmw) == true ) {
            System.out.println("Search is successful");
        }
        else    System.out.println("Search has failed");
        if( cars4U.removeCar(audi.getPlate()) == audi )
            System.out.println("Remove operation succeeded");
        else    System.out.println("Remove operation failed");
        if( cars4U.searchCar(audi) == false )
            System.out.println("Last operation has correctly failed");
        else    System.out.println("Last operation has incorrectly succeeded");
    }
}
```

Önce bir galeri oluşturulur: yapıcıya galerinin adı ve yapıcı çağrısının içinde oluşturulan bir `Person` nesnesinin referansı ikinci argüman olarak verilir. Sonra iki araba nesnesi oluşturulur; ikinci parametreleri `null`'dır, çünkü bu noktada arabaların sahibi yoktur. `bmw` ve `audi` iki arabayı gösteren referanslardır.

`addCar(bmw)` başarılı olur, çünkü galeride henüz araba yoktur; `else` kısmı çalışmaz. Sonra `audi` de eklenir ve galeri ile `bmw` kendini tanıtır. `searchCar(bmw)` çağrısı `true` döndürür, çünkü `bmw` az önce galeriye eklenmiştir; "Search is successful" yazılır.

Ardından `audi`'nin plakasıyla `removeCar` çağrılır ve dönen referans `audi` ile karşılaştırılır. Son `if` ise `audi`'yi arar; bulunamazsa `false == false` doğru olur ve "Last operation has correctly failed" yazılır.

> **Ders sonrası not:** Hoca anlatırken `audi`'nin galeriye eklenmediğini, bu yüzden `removeCar`'ın `null` döndüreceğini ve "Remove operation failed" yazılacağını söyledi. Ekrandaki kodda `cars4U.addCar(audi);` satırı bulunur ve hocanın IDE'de çalıştırdığı programın çıktısında "Remove operation succeeded" yazar (ekrandan, 01:50:00). Silme başarılı olduğu için `audi` artık galeride yoktur ve son arama `false` döner; "Last operation has correctly failed" çıktısı bu yüzden doğrudur. Görünen sınıf kodlarıyla kurulan bir deneme programı `java` ile çalıştırıldığında da aynı sıra elde edildi.

Programın IDE'deki çıktısı şöyledir (ekrandan, 01:50:00; galeri sahibinin adı genel bir adla değiştirildi):

```text
Adding operation succeeded
This is a car gallery named Cars 4 U,  owned by Galeri Sahibi. There are currently 2 cars to sell.
[CAR] My license plate is 34 RA 440 and my owner is Galeri Sahibi
Search is successful
Remove operation succeeded
Last operation has correctly failed
```

<!-- BELİRSİZ: Çıktının üçüncü satırında null sahiple oluşturulan bmw'nin sahibi galeri sahibi olarak yazılıyor; bu atamayı yapan kod (Gallery ya da Car sınıfının karelerde görünmeyen kısmı) görülmedi. Problem tanımındaki "galeri sahibi geçici sahip olarak atanabilir" ifadesiyle ilgili olabilir. -->

Hoca kodların tamamının ders kaynaklarında bulunduğunu, çalıştırılıp denenebileceğini, `Gallery` sınıfının metotlarının ve `Car` ile `Person` sınıflarının tek tek incelenmesini önerdi. Kalıtım ilişkisi ve arayüzler sonraki derse kaldı.

## Örnek Sorular

### Soru 1

(ekrandan, 00:20:00) Person-Car association'ında `Car` ucunda neden 0..1 çokluğu var?

**Çözüm (derste anlatıldı):** Bir kişinin sıfır ya da bir arabası olabilir. `Person` nesnesi yalnız adla oluşturulur, `car` alanı başlangıçta `null`'dır; araba istenirse sonradan `setCar` ile eklenir. Bu yüzden `introduceSelf` içinde `car != null` denetimi gerekir. `*` yazılsaydı kişinin sıfır ya da daha çok arabası olabilirdi.

### Soru 2

(derste sözlü, 00:52:02) `MainProgram02`'nin 6. ve 7. satırlarındaki `oktay.setCar(rover);` ve `rover.setOwner(oktay);` çağrıları tek satırda yapılabilir mi?

**Çözüm (derste anlatıldı):** Evet. `Car`'ın iki parametreli yapıcısı `setOwner(owner)` çağırır; `setOwner` içinde `if( owner.getCar() != this ) owner.setCar(this);`, `setCar` içinde `if( car.getOwner() != this ) car.setOwner(this);` eklenir. Böylece `Car rover = new Car("06 OS 1934", oktay);` tek satırı iki yönlü ilişkiyi kurar.

### Soru 3

(derste sözlü, 01:00:38) Bir öğrencinin sorusu: Metot içerisinde yapılan işlemler `owner` parametresini nasıl değiştiriyor?

**Çözüm (derste anlatıldı):** Bölüm 7.3'teki adımlar: yapıcı `setOwner`'ı çağırır, `setOwner` sahibi atar ve kişinin arabası `null` olduğu için kişinin `setCar` metodunu arabanın referansıyla çağırır; `setCar` arabayı atar, `car.getOwner()` artık `this` olduğu için zinciri durdurur. Nesneler birbirinin alanlarını yalnız set metotlarıyla değiştirir.

### Soru 4

(ekrandan, 01:35:00) Aşağıdakileri önce kendiniz kodlamayı deneyin: eklenecek arabanın dizide olup olmadığını `searchCar` ile denetleyen `addCar` ve bir arabayı satan `sellCar` metodu.

**Çözüm (derste anlatıldı):** `addCar` Bölüm 9.3'teki koddur. `sellCar` için derste anlatılan akış (kod karede görünmedi; anlatıma göre yazıldı ve `java` ile küçük bir denemede çalıştırıldı):

```java
public boolean sellCar( String plate, Person newOwner ) {
    Car soldCar = removeCar( plate );
    if( soldCar != null ) {
        soldCar.setOwner( newOwner );
        return true;
    }
    return false;
}
```

### Soru 5

(ekrandan, 01:35:00) Alıştırma/ödev: Para konusunu da hesaba katmak gerekseydi ne yapardınız?

> **Çözüm (derste verilmedi):** Bir tasarım önerisi: `Car` sınıfına `- price : double` alanı ve getter/setter, `Person` sınıfına `- balance : double` alanı eklenir. `sellCar( plate, newOwner )` önce `searchCar( plate )` ile arabayı bulur ve alıcının bakiyesinin fiyata yetip yetmediğini denetler; yetmiyorsa `false` döner. Yetiyorsa `removeCar` çağrılır, alıcının bakiyesinden fiyat düşülür, galeri sahibinin bakiyesine eklenir ve arabanın sahibi `newOwner` yapılır. Bu yalnız bir öneridir; derste kodlanmadı.

## Dersin Toparlaması

Bu derste nesneler arası ilişkilerin Java'da nasıl kodlandığı işlendi. Tek yönlü association'da sahip sınıf, sahip olunan sınıfı üye alanında tutar; çokluk 0..1 ise referans `null` olabileceği için metot çağırmadan önce `null` denetimi gerekir. Bir programın akışı UML sıralama diyagramıyla gösterilir: her nesne ayrı bir dikdörtgen ve yaşam çizgisidir, mesajlar ve dönüşleri oklarla çizilir. Sınıf diyagramlarında bazı ayrıntılar gizlenebilir, ama çokluklardan ve ok türünden üye alanlar ya da metot parametreleri çıkarılabilir. İki yönlü association'da iki sınıf birbirini üye alanında tutar; set metotlarına `!= this` denetimiyle karşılıklı çağrı eklenince ilişki tek bir yapıcı çağrısıyla iki yönlü kurulur.

Aggregation ve composition association'ın daha güçlü biçimleridir: aggregation zayıf, composition güçlü bir bütün-parça ilişkisidir; ama kodlanmaları aynıdır. `Gallery` örneğinde composition bir `Car` dizisi ve sayaçla kodlandı; ekleme, arama (overloading ile iki biçimde), silme ve satma metotları yazıldı ve satma işleminde silme metodu yeniden kullanıldı. Sonraki derste kalıtım ilişkisi, soyut sınıflar ve arayüzler işlenecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
