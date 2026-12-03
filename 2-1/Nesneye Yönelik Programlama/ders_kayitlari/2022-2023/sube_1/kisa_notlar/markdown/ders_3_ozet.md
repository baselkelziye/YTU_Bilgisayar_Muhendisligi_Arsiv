# Ders 3 Çalışma Özeti

## Genel Konular

- Sınıf, nesne ve `Car` örneğinin tekrarı
  - Sınıf bir şablondur, nesne bu şablona göre üretilen gerçek varlıktır. Hoca bunu kağıt üzerindeki araba tasarımı (sınıf) ile fabrikada bu tasarıma göre üretilen fiziksel araba (nesne) benzetmesiyle anlattı.
  - Sınıfın içinde üye alanlar (data member fields: nesnenin tutacağı veri) ve üye metotlar (nesnenin fonksiyonel özellikleri) bulunur.
  - UML sınıf diyagramında üç bölme vardır: en üstte sınıf adı, ortada üye alanlar, altta üye metotlar. `-` private, `+` public demektir (ekrandan, 00:25:00).
  - Slayttaki sınıf diyagramı (ekrandan, 00:25:00):

    | Car |
    |---|
    | `- plate : String` |
    | `+ Car( plateNr : String )`, `+ getPlate( ) : String`, `+ setPlate( String )`, `+ introduceSelf( )`, `+ main( String[ ] )` |

  - Slayttaki öneriler: önce sınıf şemasını çiz, sonra şemayı koda eşle; düzgün girinti ve camel case kullan (ekrandan, 00:25:00).
- Kurucu (constructor) metot
  - Adı sınıf adıyla aynıdır, dönüş tipi yazılmaz, çoğunlukla `public` tanımlanır. Sıfır, bir, iki ve daha çok parametreli kurucular olabilir.
  - Programcı hiç kurucu yazmazsa derleyici koda sıfır parametreli bir kurucu ekler ve öyle derler. Yani her sınıfın bir kurucusu vardır.
  - Derleyici kaynak dosyadan `.class` dosyası üretir (`Car.java` → `Car.class`); Java Sanal Makinesi (JVM) bu `.class` dosyasını alıp çalıştırır.
- Getter ve setter metotları, `private` üye alanlar
  - Getter sıfır parametreli metottur ve üye alanın değerini döndürür. Setter üye alanın değerini günceller, dönüş tipi `void`'dir.
  - Üye alanlar `private` tanımlanır; amaç, nesnenin verisinin yalnız kendi sınıfının metotlarıyla değiştirilmesi, bellekteki başka bir nesnenin bu veriyi doğrudan değiştirememesidir.
- `main` metodu ve kontrol akışı
  - `main` metodu olmayan bir sınıf tek başına çalıştırılamaz. JVM `main` içindeki satırları birinciden sonuncuya sırayla yürütür.
  - `aCar = new Car("34 RA 440");` gibi bir atamada önce eşitliğin sağ tarafı yürütülür: nesne oluşturulur, fiziksel bellekte bir yere konur, sonra bu yerin referansı soldaki değişkene atanır. Nesneye artık bu değişken üzerinden erişilir.
  - `aCar.introduceSelf()` çağrısında `introduceSelf` içindeki `getPlate()` aynı nesnenin başka bir metodunu çağırır ve kurucuda atanmış olan plaka değerini döndürür; iki metin birleştirilip konsola yazılır.
- UML sıralı diyagram (sequence diagram)
  - Sınıf diyagramından farklı olarak bir metodun içindeki kontrol akışını gösterir (ekrandan, 00:40:00).
  - `main`'in diyagramı: `main` okuyla `:Car` aktivasyonu başlar; `new("34 RA 440")` ile `aCar:Car` nesnesi oluşturulur, kurucudan dönüş kesikli okla gösterilir; `introduceSelf()` çağrısı, onun içinde aynı nesneye kendine dönen `getPlate()` çağrısı ve dönüşler; en sonda kontrol JVM'e kesikli okla döner.
  - Dönüş değeri olmayan (`void`) bir metottan sonra da kontrolün çağırana dönüşü kesikli okla gösterilir.
- `Car` sınıfının ikinci sürümü ve imza (signature)
  - `plate` ve `chassisNR` adlı iki `private String` alan, iki parametreli kurucu; ikinci atamada aynı ad olduğu için `this.chassisNR` kullanılır (ekrandan, 00:45:00).
  - Bu sürümde `main` yoktur, bu yüzden tek başına çalıştırılıp test edilemez; test için `main`'i olan başka bir sınıf yazılır.
  - Aynı imzaya sahip iki metot (ya da iki kurucu) aynı sınıfta olamaz, derleme hatası verir. Parametre adlarının farklı olması bir şey değiştirmez, önemli olan parametre türleridir.
- Eclipse'te örnek kodlar
  - `Car` sınıfının `Scanner` ile plakayı kullanıcıdan alan sürümü çalıştırıldı (ekrandan, 00:50:00).
  - `MainTest` sınıfı: yalnız `main` metodu olan, `Car` nesnesini başka bir sınıftan yöneten sınıf. Aynı paketteki sınıflar birbirini görür; farklı paketteyse `import` gerekir (ekrandan, 00:55:00).
  - İki `Car` nesnesi oluşturup birinin plakasını alıp diğerine atamak gibi denemeler gösterildi.
- İlkel veri türleri (primitive types)
  - Java'da sekiz ilkel tür vardır: `int`, `long`, `short`, `byte`, `double`, `float`, `char`, `boolean`.
  - Bellek gereksinimleri (ekrandan, 01:00:00): `int` 4 bayt (−2.147.483.648 … +2.147.483.647), `long` 8 bayt (yaklaşık $\pm 9{,}22 \times 10^{18}$), `short` 2 bayt (−32.768 … +32.767), `byte` 1 bayt (−128 … +127). Altyazıya göre `double` 8, `float` 4 bayttır.
  - JVM fiziksel belleğin bir bölümünü ayırır (örnekte 16 GB'lık bir makinede 1 GB); program bu alanda çalışır ve her nesnenin alanları için bu alandan yer ayrılır.
- Sarmalayıcı (wrapper) sınıflar
  - Her ilkel türe karşılık Java kütüphanesinde bir sınıf vardır (`Integer`, `Long`, `Short`, `Byte`, `Double`, `Float`, `Character`, `Boolean`). Sarmalayıcılar `java.lang` paketindedir (ekrandan, 01:00:00 ve 01:05:00).
  - Kullanılma nedeni yararlı metotlarıdır: `int compareTo(Integer anotherInteger)`, `int intValue()`, `static int parseInt(String s)`, `String toString()`, `static String toString(int i)`, `static Integer valueOf(String s)` (ekrandan, 01:05:00).
  - Otomatik kutulama (autoboxing): `Integer sarma1 = 1, sarma2 = 7;` yazılınca Java kendiliğinden `Integer` nesneleri oluşturur. `new Integer(1)` kurucusu slayta göre kullanımdan kaldırılmıştır (deprecated).
- Aritmetik ve kısaltma operatörleri
  - `+ - * / %` ilkel türlerde kullanılır. `a += number` → `a = a + number`; `-=`, `*=`, `/=`, `%=` de aynı mantıktadır.
  - `i++` (son ek): atamada önce değer kullanılır, sonra artırılır. `++i` (ön ek): önce artırılır, sonra kullanılır. `--` azaltma için aynı kural geçerlidir.
- Bit düzeyi işlemler
  - `12 = 00001100`, `25 = 00011001`; `12 | 25 = 00011101 = 29` (ekrandan, 01:10:00). Bit düzeyi AND de aynı kodla `&` kullanılarak gösterildi.
- `String` sınıfı
  - `length()`, `compareTo(String)`, `compareToIgnoreCase(String)`, `contains`, `toUpperCase`, `toLowerCase` gibi metotlar (ekrandan, 01:30:00).
  - `String` ataması da otomatik bir `String` nesnesi oluşturur.
  - `toUpperCase()` nesnenin içeriğini değiştirmez, büyük harfli yeni bir metin döndürür; sonucu bir değişkene atanmazsa etkisi kalmaz (ekrandan, 01:35:00 ve 01:40:00).
- `Math` sınıfı
  - Statik metotları vardır, nesne oluşturmadan `Math.random()` diye sınıf adıyla çağrılır.
  - `Math.random()` 0.0'a eşit ya da büyük, 1.0'dan küçük bir `double` döndürür (ekrandan, 01:45:00).
  - `abs`, `max`, `min`, `ceil` (yukarı yuvarlama), `floor` (aşağı yuvarlama), `round` (en yakına yuvarlama), `sqrt` (karekök).
- `java.util.Random` sınıfı
  - `Random generator = new Random(); generator.nextInt(); generator.nextInt(11);` (ekrandan, 01:50:00). Kurucusuna tohum (seed) değeri verilebilir.
  - `java.util.*` ile paketteki bütün sınıflar içe aktarılır.
- Komut satırı giriş/çıkış ve `Scanner`
  - Çıkış: `System.out.print` ve `System.out.println`.
  - Giriş: `java.util.Scanner`; `Scanner in = new Scanner(System.in);`, `nextLine()`, `nextInt()`, `nextFloat()`; iş bitince `close()` (ekrandan, 01:55:00).
  - `nextInt()` gibi sayısal bir okumanın hemen ardından metin okunacaksa önce bir kez boşa `nextLine()` çağrılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- `private` üye alanlar ve getter/setter
  - Hoca sınavda ve dönem projesinde bütün üye alanların `private` tanımlanmasını ve her biri için getter ve setter yazılmasını beklediğini söyledi. İkinci `Car` sürümünde şasi numarasının setter'ının da olması gerektiğini belirtti.
- Aynı imzalı metot yazmamak
  - Aynı sınıfta aynı imzalı iki metot ya da kurucu yazmak derlenmez; sınavda bundan puan kaybedilir.
- Sıralı diyagram
  - Sınavda yazılan `main` metodu ya da programdaki belirli bir metot için sıralı diyagram çizilmesi istenebilir. Dönüşler kesikli okla gösterilir.
- `main` metodunun imzası
  - `public static void main(String[] args)` imzası ezbere bilinmeli; `static` ya da `void` unutulursa sınavda puan kaybedilir. Dersin amacı yardım almadan temel Java kodu yazabilmektir.
- Paylaşılan kodlar da sorumluluk kapsamında
  - Slaytların yanında paylaşılan örnek kodlardan (`String`, `Math`, `Random` işlemleri dahil) da soru gelebilir; kodlar çalıştırılmalı, okunmalı ve değiştirilerek denenmelidir.
- `Math` metotlarını bilmek
  - Sınavda "rastgele sayı üret" denirse hangi sınıfın ve metodun kullanılacağı söylenmeyecek; `Math` sınıfının metotları bilinmeli.

## Kısa Tekrar Notları

- Sınıf = şablon, nesne = şablondan üretilen gerçek varlık.
- Kurucu: sınıfla aynı ad, dönüş tipi yazılmaz; hiç yazılmazsa derleyici sıfır parametreli kurucu ekler.
- `new` ile oluşturulan nesnenin referansı değişkene atanır; atamada önce sağ taraf yürütülür.
- Üye alanlar `private`; erişim getter/setter ile.
- İmza: metot adı ve parametre türleri (sayısı ve sırası). Aynı imzalı iki metot derlenmez; parametre adları önemsiz.
- `main` olmayan sınıf tek başına çalışmaz; test için ayrı `main`'li sınıf yazılabilir. Farklı paketteyse `import` gerekir.
- 8 ilkel tür; `int` 4, `long` 8, `short` 2, `byte` 1, `double` 8, `float` 4 bayt.
- Her ilkelin `java.lang` içinde bir sarmalayıcısı var; `Integer x = 1;` otomatik kutulamadır.
- `a = i++` önce atar sonra artırır; `b = ++a` önce artırır sonra atar.
- `12 | 25 = 29`, `12 & 25 = 8`.
- `String` nesnesi değişmez; `s.toUpperCase()` sonucu atanmazsa `s` aynı kalır.
- `Math.random()` → $[0.0, 1.0)$ aralığında `double`; `Math` metotları statiktir.
- `Scanner`: `nextInt()` ardından metin okumadan önce boş bir `nextLine()`.

## Detaylı Açıklamalar

- Kurucu, derleme ve çalıştırma
  - Hoca kurucuyu, sınıftan nesne üretmek için gereken özel metot olarak tanımladı. Kurucunun adı sınıf adıyla aynıdır ve bildiriminde dönüş tipi yoktur. Programcı kurucu yazmazsa derleyici, `Car.java`'yı `Car.class`'a derlerken koda kendisi sıfır parametreli bir kurucu ekler. Sonra JVM `.class` dosyasını girdi olarak alıp çalıştırır.
  - Bir öğrenci kurucunun aslında oluşturulan nesnenin referansını döndürdüğünü sordu. Hoca, kurucunun bildiriminde dönüş tipi belirtilmediğini ama sonuçta sınıf türünde bir nesne (referansı) elde edildiğini söyledi.
  - Ders sonrası not: Hoca derleyiciyi "java.exe" diye andı; doğrusu büyük olasılıkla derleyici `javac`, JVM'i başlatan program `java`'dır. Teknik olarak kurucu bir değer döndürmez; nesnenin referansını üreten `new` ifadesidir.
- Eşitlikli satırın yürütülmesi
  - `aCar = new Car("34 RA 440");` satırında JVM önce sağ tarafı yürütür: `Car` nesnesini oluşturur, kurucuya verilen metni `plate` alanına atar ve nesneyi fiziksel bellekte bir yere koyar. Sonra bu yerin adresini (referansı) `aCar` değişkenine atar. Bundan sonra `aCar.introduceSelf()` ile o nesnenin metotları çağrılabilir.
  - `introduceSelf` içinde `getPlate()` çağrılır; bu, aynı nesnenin `plate` alanının değerini (kurucuda atanan metni) döndürür. JVM `"My plate: "` ile bu metni birleştirip konsola yazar. Kod `java` ile çalıştırıldı, çıktısı `My plate: 34 RA 440` oldu.
- Sıralı diyagramın okunması
  - Diyagramda `main` metodu JVM tarafından çağrılır ve `:Car` sütununda bir aktivasyon çubuğu başlar. `new` ile yeni nesne oluşturulduğu için ayrı bir `aCar:Car` sütunu çizilir: iki noktanın solunda nesne adı, sağında türü yazar. Kurucunun kod bloğu bu sütunda kısa bir çubuktur ve dönüşü (nesne referansı) kesikli okla gösterilir. Ardından aynı referansla `introduceSelf()` çağrılır; içinde aynı nesnenin `getPlate()` metodu kendine dönen bir okla çağrılır. `introduceSelf` `void` olsa da yürütme `main`'e döndüğü için kesikli dönüş oku çizilir. `main` bitince kontrol JVM'e döner ve program sonlanır.
- İmza (signature)
  - Hocanın gösterdiği ikinci örnekte bir sınıfta iki ayrı tek parametreli `String` kurucu vardı (biri plaka, biri şasi numarası için). Parametre adları farklı olsa da türleri aynı olduğundan imzalar aynıdır ve derleyici hata verir. Benzer bir kod `java` ile denendi: `constructor ... is already defined` hatası alındı.
  - Ders sonrası not: Hoca imzaya metodun dönüş tipini de kattı. Java'da imza büyük olasılıkla yalnız metot adı ve parametre türlerinden (sayı, sıra) oluşur; yalnız dönüş tipi farklı olan iki metot da aynı imzalı sayılır ve derlenmez.
- `++` ön ek ve son ek
  - Hocanın anlattığı örnekte `i`'ye 3 atanır. `a = i++;` satırından sonra `a = 3`, `i = 4` olur, çünkü son ekte önce atama yapılır. Ardından `b = ++a;` satırında `a` önce 4'e çıkar, sonra `b`'ye atanır: `a = 4`, `b = 4`. <!-- BELİRSİZ: slaytın bu kısmı karelerde görünmüyor; değişken adları ve satırlar altyazıdan kuruldu. -->
- Bit düzeyi OR ve AND
  - `int number1 = 12, number2 = 25, result;` satırı, aynı satırda virgülle birden çok değişken tanımlanabildiğini de gösterir. `result = number1 | number2;` bitleri karşılaştırır: `00001100 | 00011001 = 00011101 = 29` (ekrandan, 01:10:00). AND için `12 & 25 = 00001000 = 8` olur (java ile doğrulandı).
  - Ders sonrası not: Hoca OR işlemi için "binary düzende topluyor" dedi; doğrusu OR toplama değil, her bit konumunda en az biri 1 ise 1 veren mantıksal işlemdir.
- `Integer.compareTo`
  - `sarma1.compareTo(sarma2)` (1 ile 7) çağrısı `-1` döndürür; argüman büyükse `-1`, küçükse `+1`, eşitse `0` (ekrandan, 01:05:00; java ile doğrulandı).
- `String` örnekleri
  - `StringOps01`: `"A string!".compareTo("This is another one.")` sözlük sırasında `A` (65), `T`'den (84) önce geldiği için negatif sonuç verir; java ile çalıştırıldığında `-19` çıktı (karakter kodları farkı).
  - `StringOps02` (ekrandan, 01:35:00 ve 01:40:00): `strA = "İstanbul"`, `strB = "Yıldız"` ile başlar. Çıktı sırasıyla `false`, `true`, `tan`, `true`, `TAN`, `false` olur: `strB.toUpperCase();` sonucu atanmadığı için `strB` hâlâ `tan`'dır; ancak `strB = strB.toUpperCase();` ile `strB` yeni `"TAN"` nesnesini gösterir ve `"İstanbul"` küçük harfli olduğu için `contains` `false` döner. Kod java ile çalıştırıldı, aynı çıktı alındı.
- `Math` ve `Random`
  - Statik metotlar nesne oluşturmadan sınıf adıyla çağrılır; bu yüzden `Math.random()` doğrudan kullanılır.
  - Hoca örnekleri: `ceil(3.1)` → 4 (yukarı yuvarlama), `floor(3.9)` → 3.0 (aşağı yuvarlama). Java'da ikisi de `double` döndürür (`4.0`, `3.0`).
  - Bir öğrenci, C'de gerçek rastgelelik için zaman kütüphanesinin kullanıldığını hatırlatıp burada da gerekip gerekmediğini sordu. Hoca, `Math.random()`'un argüman almadığını, ayrıca kurucusuna zaman gibi bir tohum değeri verilebilen `java.util.Random` sınıfının olduğunu söyledi.
  - `RandomOps` (ekrandan, 01:50:00): `nextInt()` rastgele bir `int` (örnekte `Math.abs` ile pozitife çevrilir), `nextInt(11)` sınırlı bir `int` üretir.
  - Ders sonrası not: Hoca `nextInt(11)` için "kaçıncı sıradaki değeri" istendiğini söyledi; doğrusu büyük olasılıkla argümanın üst sınır olduğu, `nextInt(11)`'in 0 ile 10 arasında (10 dahil) bir tamsayı döndürdüğüdür.
- `Scanner` ve `nextLine` tuzağı
  - `ConsoleIOv1` (ekrandan, 01:55:00): ad `nextLine()` ile, yaş `nextInt()` ile okunur, `"Hello, " + name + ". Next year, you'll be " + (age + 1) + "."` yazdırılır, sonra `in.close()`. Yaş 7 girilince çıktı `... Next year, you'll be 8.` olur.
  - `nextInt()` sayıyı okur ama satır sonunu tamponda bırakır. Hemen ardından gelen `nextLine()` bu boş satırı okur ve kullanıcının yazacağı metni beklemeden geçer. Bu yüzden sayısal okumadan sonra bir kez boşa `nextLine()` çağrılır, ikinci `nextLine()` asıl metni yakalar (java ile denendi: ilk `nextLine()` boş metin döndürdü).
- Kodlarda sıra kuralı
  - Son örnekte kurucu getter/setter'lardan sonra yazılmıştı; derleyici hata vermez ama gelenek olarak önce kurucu yazılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
