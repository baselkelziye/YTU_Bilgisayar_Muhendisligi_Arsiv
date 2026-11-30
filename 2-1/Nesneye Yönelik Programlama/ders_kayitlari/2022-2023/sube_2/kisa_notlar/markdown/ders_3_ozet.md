# Ders 3 Çalışma Özeti

## Genel Konular

- Kontrol akışının başlangıcı: `main` metodu
  - Nesneye yönelik bir programda kontrol akışı, nesneler arasında gönderilen mesajlardan (bir nesnenin başka bir nesnenin metodunu çağırmasından) oluşur. Ama programın çalışmaya başlayabilmesi için sabit bir başlangıç noktası gerekir.
  - Bu nokta, programcının seçtiği bir sınıftaki `public static void main(String[] args)` metodudur (ekrandan, 00:15:00).
  - `public`: dışarıdan serbestçe çalıştırılabilir.
  - `static`: başka türlü olamaz, çünkü kontrol akışının başında hiç nesne yoktur. Statik metot, sınıfın bütün örneklerinin ortak metodu gibidir ve nesne oluşturmadan çağrılabilir. Hoca bunu "tavuk mu yumurtadan, yumurta mı tavuktan" sorusuna benzetti.
  - `void`: C'deki `main`'in aksine bir dönüş kodu döndürmez. Hata durumları istisnalar (exception) gibi başka yollarla ele alınır.
  - `args` dizisi komut satırından programa başlangıç parametresi aktarmak içindir (örneğin `java -version` çağrısındaki `-version`). Derste bu parametreler kullanılmayacak.
  - `main` metodunun görevi ilk nesneleri oluşturup programın yürütülmesini başlatmaktır. Bir sınıfta `main` bulunması onun her zaman kullanılacağı anlamına gelmez.
  - Blok/gövde: birden çok komut içeren, süslü parantez `{ }` arasında yazılan kod parçasıdır.
- Konsola yazdırma
  - `System.out.print(...)` ve `System.out.println(...)`: `System` bir sınıftır (büyük harfle başlar), `out` onun statik üyesidir, bu yüzden doğrudan sınıf adıyla erişilir. `println` sona satır sonu ekler.
  - `+` aşırı yüklenmiş bir operatördür: iki işlenen de sayıysa toplama, biri `String` ise birleştirme (concatenation) yapar.
- İlk sınıfın tasarımı ve kodlanması: `Car`
  - Tasarım önce UML sınıf diyagramı olarak Violet UML Editor ile çizildi, sonra Eclipse'te kodlandı (ekrandan, 00:25:00 ve 00:35:00).
  - UML'de `-` private, `+` public demektir. Üye alan `- plate : String` biçiminde (erişim, ad, tür) yazılır; Java kodunda sıra erişim, tür, addır.
  - Her nesnenin benzersiz bir tanımlayıcısı olmalı (plaka). Plakasız araba olmaması için varsayılan olmayan, plakayı parametre alan bir kurucu yazılır.
- `this` işaretçisi
  - Metot parametresinin adı üye alanla aynıysa, derleyici adı en son gördüğü tanıma, yani parametreye bağlar. `plate = plate;` hiçbir etki yapmaz ve Eclipse uyarı verir.
  - `this`, metodu çağrılan nesneyi gösteren özel işaretçidir. `this.plate = plate;` üye alana parametreyi atar.
- UML sıralı (sequence) diyagram
  - `main` metodunun sıralı diyagramı çizildi: düşey eksen zamanı gösterir, aşağı indikçe zaman ilerler.
  - Kurucu çağrısı `new("34 RA 440")` diye yazılır. Aynı nesnenin kendi metodunu çağırması (`introduceSelf` içinde `getPlate`) kendine dönen okla ve iç içe aktivasyon çubuğuyla gösterilir.
- `Car` sınıfının ikinci sürümü: plaka ve şasi numarası
  - İki üye alan (`plate`, `chassisNr`) ve ikisini birden ilkleyen kurucu. Eclipse'in "Source > Generate Constructor using Fields" ve "Generate Getters and Setters" komutları gösterildi.
  - Şasi numarası değişmeyeceği için setter yazılmaz.
- Birden çok kurucu
  - Aynı ad ve aynı parametre türleriyle iki kurucu derleme hatası verir. Parametre adları imzaya girmez.
  - Türler farklı olsa bile (örneğin `String` plaka, `int` şasi) bir nesne için iki kurucuyu ardı ardına çağırmak işe yaramaz: ikinci `new` tamamen yeni bir nesne oluşturur, önceki plaka kaybolur ve `null` olur.
- `final` üye alanlar
  - `final` alana yalnız bir kez değer atanabilir. Sonradan atama derleme hatası verir.
- İlkel türler ve sarmalayıcılar (wrapper)
  - İlkel tür tek bir bilgi birimidir (sınıf değildir). Sarmalayıcı, tek bir ilkel üye alanı ve onunla ilgili yararlı metotları olan sınıftır. Sarmalayıcılar `java.lang` paketindedir.
  - `int`/`Integer`, `long`/`Long`, `short`/`Short`, `byte`/`Byte`, `double`/`Double`, `float`/`Float`, `char`/`Character`, `boolean`/`Boolean`.
- İlkellerle işlemler ve `Math` sınıfı
  - Aritmetik operatörler, öncelik, `++`/`--` ön ve son ek biçimleri, `+=` gibi kısaltmalar, bit düzeyi operatörler ve kaydırma. `Math.abs`, `Math.round`, `Math.pow` gibi statik metotlar.
- `Integer` ve `String` sınıflarının metotları
  - `Integer`: `compareTo`, `intValue`, `toString`, statik `parseInt`, `toString(int)`, `valueOf`.
  - `String`: `length`, `compareTo`, `compareToIgnoreCase`, `equals`, `equalsIgnoreCase`, `contains`, `toUpperCase`, `toLowerCase`.

## Hocanın Özellikle Vurguladığı Kısımlar

- UML sınıf diyagramı ile kod arasında iki yönlü dönüşüm yapabilmek
  - Hoca, sınıf diyagramından kod yazmayı ve koddan diyagram çizmeyi ikisini de bilmek gerektiğini söyledi. Diyagram ile kod tek tek eşleştirildi (ekrandan, 00:45:00).
- `this` işaretçisi temel ve önemli bir konudur
  - Anlaşılmadığı için anlatım Türkçe tekrarlandı. Hoca bu konuların "çok temel" olduğunu, en ufak şüphede soru sorulmasını istedi.
- Sıralı diyagramda okların hizası
  - Düşey eksen zamandır. Bir metot çağrısının oku öncekinin oku ile aynı hizadan, hele daha yukarıdan başlatılmamalı; bu zamanda geri gitmek demektir. Okun yönü çağıran nesneden çağrılan nesneye doğrudur.
- Kurucu tasarımı iş kurallarına uymalı
  - Gerçek dünyada her arabanın plakası ve şasi numarası olmalıdır. İki alanı ayrı kurucularla ilklemek ya derleme hatası verir ya da mantık hatası (bug) üretir. Önemli bütün alanlar aynı kurucuda ilklenmelidir.
- Derleme hatası ile bug farkı
  - Derleyicinin kabul ettiği bir kod da iş mantığını bozabilir. Örneğin plakası olup şasi numarası olmayan araba yaratmaya izin veren kurucu.
- Değişmemesi gereken alanı `final` yapmak
  - Setter yazmamak genelde yeter, ama kodun daha iyi ve anlaşılır olması için bu alanlar `final` işaretlenmelidir.
- Aynı türden iki parametresi olan metotlar
  - UML'de parametre adları yazılmadan geçilmemeli ve kodda da aynı sırada aktarılmalıdır. Parametrenin doğru üyeye atanmasını hiçbir şey garanti etmez, yalnız programcının dikkati.
- Girinti ve camelCase
  - Sınavda da kod yazarken girinti yapılmalı. Sınıf adları dışında adlar küçük harfle başlar, sonraki kelimeler büyük harfle başlar (`setPlate`, `introduceSelf`).
- `compareTo` sonucunun değerine değil işaretine güvenilmeli
  - Negatif, sıfır ya da pozitif olması anlamlıdır. Türkçe karakterlerde fark çok büyük çıkabilir.
- `toUpperCase`/`toLowerCase` nesnenin durumunu değiştirmez
  - Yalnız yeni bir `String` döndürür. Sonucu kullanmak için atama gerekir.

## Kısa Tekrar Notları

- `main` statiktir, çünkü başta hiç nesne yoktur. `void` döner, `String[]` alır.
- `System.out` statik üyedir. `println` satır sonu ekler. `+` bir işlenen `String` ise birleştirme yapar.
- UML: `- ad : Tür` (private), `+ metot( parametre : Tür ) : DönüşTürü` (public). Java: `private Tür ad;`.
- Kurucunun dönüş türü yoktur, `void` bile yazılmaz. Dönüş değeri olmayan diğer metotlara `void` yazılır.
- Getter: `getPlate()`, parametresiz, alanı döndürür. Setter: `setPlate(String)`, `void`.
- Parametre adı üye alanla aynıysa üye alana `this.ad` ile erişilir.
- `introduceSelf` içinde `plate`, `this.plate`, `getPlate()`, `this.getPlate()` aynı sonucu verir.
- Sıralı diyagram: aşağı = ileri zaman; ardışık çağrılar ayrı hizada; kendi metodunu çağırma kendine dönen okla gösterilir.
- Aynı ad ve aynı parametre türleri olan iki kurucu derlenmez; parametre adı imzaya girmez.
- Bir nesneye ikinci kez `new` ile kurucu çağırmak yeni nesne yaratır; eski alan değerleri kaybolur (`null`).
- `final` alan bir kez atanır, sonra değiştirilemez.
- Sarmalayıcılar: `Integer`, `Long`, `Short`, `Byte`, `Double`, `Float`, `Character`, `Boolean`.
- `Integer sarma1 = 7;` kısa yazımı da bir nesne oluşturur. `new Integer(...)` kurucusu kullanımdan kaldırılmıştır (deprecated).
- `a.compareTo(b)`: a < b ise negatif, eşitse 0, büyükse pozitif.
- `String.contains` büyük/küçük harfe duyarlıdır ve büyük/küçük harfe duyarsız bir sürümü yoktur.
- `strB.toUpperCase();` tek başına `strB`'yi değiştirmez; `strB = strB.toUpperCase();` gerekir.

## Detaylı Açıklamalar

- **İlk sınıf ve testi.** `Car` sınıfının kodu, sınıf diyagramındaki sırayla yazıldı (ekrandan, 00:45:00 ve 00:55:00):

  ```java
  package hafta03;

  public class Car {
      private String plate;

      public Car( String plateNr ) {
          plate = plateNr;
      }
      public String getPlate( ) {
          return plate;
      }
      public void setPlate( String plate ) {
          this.plate = plate;
      }
      public void introduceSelf( ) {
          System.out.println("My license plate is: "
                  + this.getPlate());
      }
      public static void main(String[] args) {
          Car aCar = new Car("34 RA 440");
          aCar.introduceSelf();
          Car another = new Car("06 ANK 06");
          another.setPlate("35 IZ 35");
          another.introduceSelf();
      }
  }
  ```

  Çıktı (ekrandan, 01:25:00; ajan tarafından da çalıştırıldı):

  ```text
  My license plate is: 34 RA 440
  My license plate is: 35 IZ 35
  ```

  Bir nesne yalnız tanımlanıp (`Car aCar;`) ilklenmeden metodu çağrılırsa Eclipse "may not have been initialized" hatası verir. Nesne önce `new` ile kurucusu çağrılarak oluşturulmalıdır. Tanım ve ilkleme tek satırda da yapılabilir. UML'de metot parametresinin adı belirsizlik yaratmıyorsa yazılmayabilir (`+ setPlate( String )`, `+ main( String[] )`), ama kurucuda adı yazmak daha açıktır. Java'da dizi parantezleri adın önüne ya da arkasına yazılabilir (`String[] args`, `String args[]`).

- **Sıralı diyagram.** `main` metodunun diyagramında iki yaşam çizgisi vardır: `:Car` ve `aCar:Car` (ekrandan, 01:05:00). Akış metin olarak şöyledir:

  ```text
  :Car                         aCar:Car
   |--main-->[ ]
   |         [ ]--new("34 RA 440")-->[ ]
   |         [ ]<- - - - - - - - - - [ ]
   |         [ ]--introduceSelf()--->[ ]
   |         [ ]                     [ ]--getPlate()--> (kendine)
   |         [ ]                     [ ]<-- iç içe aktivasyon çubuğu
   |         [ ]<- - - - - - - - - - [ ]
   |<- - - - [ ]
  ```

  Kurucu çağrısı ile `introduceSelf` çağrısı ardışıktır (biri bitince öbürü başlar). `getPlate` çağrısı `introduceSelf`'in içinde iç içedir; kendine yapılan çağrılarda ayrı bir dönüş oku çizilmez, ek aktivasyon çubuğunun bitişi metodun sonunu gösterir. Violet UML Editor'de bir ok boşluktan başlayamadığı için `main` okunu çizmek amacıyla boş bir yardımcı nesne ve aktivasyon çubuğu konur.

- **İki kurucu sorunu.** Slayttaki doğru ve yanlış kod (ekrandan, 01:30:00):

  ```java
  // Doğru
  public class Car {
     private String plate;
     private String chassisNR;
     public Car( String plateNr,
                 String chassisNR ) {
        plate = plateNr;
        this.chassisNR = chassisNR;
     }
     /* Rest of the code */
  }

  // Yanlış
  public class Car {
     private String plate;
     private String chassisNR;
     public Car( String plateNr ) {
        plate = plateNr;
     }
     public Car(String chassisNR ) {
        this.chassisNR = chassisNR;
     }
     /* Rest of the code */
  }
  ```

  Sağdaki kod derlenmez, çünkü iki kurucu da tek `String` parametreli aynı imzaya sahiptir. Şasi numarası `int` yapılırsa derlenir, ama mantık hatalıdır. Hoca bunu Eclipse'te gösterdi (ekrandan, 01:40:00): `aCar = new Car("34 RA 440");` ardından `aCar = new Car(1234);` yazıldığında çıktı `Plate:null` ve `Chassis:1234` olur. İkinci kurucu çağrısı yeni bir nesne oluşturur; önceki nesne silinmek üzere işaretlenir. `null`, henüz ilklenmemiş bir nesne referansını gösteren özel değerdir.

  Doğru çözüm, iş kuralına uyan kurucuları yazmaktır: yalnız şasi numarasıyla ve şasi numarası ile plakayla. Plakası sonradan `setPlate` ile verilebilir (ekrandan, 01:45:00).

- **`final` alan.** Setter yazılmasa bile aynı sınıfın içindeki `main` metodu private alana doğrudan atama yapabilir (`another.chassisNr = ...`). `private final String chassisNr;` yapıldığında bu satır "The final field cannot be assigned" derleme hatası verir.

- **İlkel türler (ekrandan, 01:50:00 ve 02:00:00).**

  | İlkel | Anlamı | Aralık | Sarmalayıcı |
  |---|---|---|---|
  | `int` | Tam sayı (4 bayt) | −2.147.483.648 … +2.147.483.647 | `Integer` |
  | `long` | Büyük tam sayı (8 bayt) | ± 9,22 × 10^18^ (`long natID = 12345678900L;`) | `Long` |
  | `short` | Küçük tam sayı (2 bayt) | −32.768 … +32.767 | `Short` |
  | `byte` | Bir bayt | −128 … +127 | `Byte` |
  | `double` | Büyük gerçel sayı | ± 1,79 × 10^308^ | `Double` |
  | `float` | Küçük gerçel sayı | ± 3,4 × 10^38^ | `Float` |
  | `char` | Bir karakter | 'a'-'z', 'A'-'Z' vb. (UTF-16) | `Character` |
  | `boolean` | Mantıksal | false – true | `Boolean` |

  `long` sabitlerin sonuna büyük `L` konur. `double` daha hassastır ama daha çok bellek kullanır ve işlemleri yavaştır; `float` daha az yer tutar ve hızlıdır ama daha az hassastır. Derste ikisi de kullanılabilir.

  > Ders sonrası not: Hoca derste `int`, `short` ve `byte` için başa `unsigned` eklenerek yalnız negatif olmayan değerlerin tutulabileceğini söyledi. Java'da `unsigned` anahtar kelimesi yoktur (bu C/C++'a özgüdür); Java'nın tam sayı türleri hep işaretlidir. Ayrıca `byte` üst sınırı sözlü olarak 129 dendi, doğrusu slayttaki gibi +127'dir.

- **İşlemler (ekrandan, 02:05:00).** `y * ++z` önce `z`'yi artırır sonra çarpar; `y * z++` önce çarpar sonra artırır. Bit operatörleri `&`, `|`, `~`, `^` (and, or, not, xor); kaydırma `<<`, `>>`. Slayttaki örnek: `n`'nin sağdan 4. biti `(n&8)/8` ya da `(n&(1<<3))>>3` ile bulunur.

- **`Integer` ve `String` örnekleri.** `Integer sarma1 = 7, sarma2 = 10;` ile `sarma1.compareTo(sarma2)` −1, ters yönde 1, eşit değerlerde 0 verdi. `"A string!".compareTo("This is another one.")` −19 verdi (ekrandan, 02:25:00): ilk karakterler `'A'` (65) ve `'T'` (84) olduğu için fark −19'dur. Büyük harfler ASCII'de küçük harflerden önce geldiği için `"or".compareTo("OR")` pozitiftir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
