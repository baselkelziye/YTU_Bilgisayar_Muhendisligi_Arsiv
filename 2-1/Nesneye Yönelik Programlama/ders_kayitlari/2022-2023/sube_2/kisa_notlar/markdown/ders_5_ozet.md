# Ders 5 Çalışma Özeti

## Genel Konular

- `main` metodunun sıralı (sequence) diyagramı
  - Önceki hafta çizilen `introduceSelf` diyagramı genişletilerek `MainProgram01` sınıfındaki `main` metodunun sıralı diyagramı Violet UML ile çizildi (ekrandan, 00:20:00).
  - Yaşam çizgileri: `MainProgram01`, `oktay : Person`, `rover : Car`. Mesajlar sırasıyla `main(...)`, `new("Oktay Sinanoğlu")`, `new("34 OS 1934")`, `setCar(rover)`, `introduceSelf()`, kendine çağrı `intro += getName()`, koşullu çağrı `[!null] intro += getPlate()` ve dönüşler (`plate`, `intro`).
  - Kurucu yalnız üye alanları ilklediği için hemen dönüş oku çizilebilir. Basit get/set metotlarının içi ayrıca gösterilmez.
  - İkinci kişi (`aziz`) için `introduceSelf` ayrıntısı tekrar çizilmez; yalnız çağrı ve dönüş oku konur.
- UML sınıf diyagramında gizli bilgi (hidden information)
  - Bazı uygulama ayrıntıları sınıf diyagramında yazılmadan da anlaşılır (ekrandan, 00:30:00):
    - `A` → `B`, çokluk 1'e 2: `A` sınıfında `- b1, b2 : B` üye alanları vardır.
    - `A` - - → `B` (kesikli bağımlılık, 1'e 1): `A` sınıfının `+ metot(b : B)` gibi `B` parametreli bir metodu vardır (geçici kullanım).
    - `A` ◇— `B`, çokluk `*`: `A` sınıfında `- b[] : B` dizisi (ya da ileride liste/harita gibi başka bir veri yapısı) vardır.
- Çift yönlü ilişki (two-way association)
  - Kişi arabasını bilir ama araba sahibini bilmiyorsa ilişki tek yönlüdür. Arabaya sahibini sorabilmek için ilişki çift yönlü yapılır (ekrandan, 00:35:00).
  - `Car` sınıfına `- owner : Person` üye alanı, `getOwner()`, `setOwner(Person)` metotları ve ikinci kurucu `Car(plateNo : String, Person)` eklenir; `introduceSelf` sahibi varsa adını da yazar.
  - Çokluklar her iki uçta `0..1`: kişi arabasız yaratılabilir, araba da sahipsiz yaratılabilir (tek parametreli kurucu yüzünden).
  - İlişkiyi `main` içinde iki yönde de ayrı ayrı kurmak gerekir. Biri unutulursa istisna oluşmaz ama hata (bug) olur: kişi arabası yok der, araba ise sahibini söyler.
- İlişkiyi tek çağrıyla iki yönde kurmak ve sonsuz özyineleme
  - `setCar` içinde `car.setOwner(this)`, `setOwner` içinde `owner.setCar(this)` yazılınca metotlar birbirini sonsuza kadar çağırır ve `java.lang.StackOverflowError` oluşur (ekrandan, 00:50:00).
  - Çözüm: karşı tarafta ilişki zaten kuruluysa çağrı yapılmaz: `if (car.getOwner() != this) car.setOwner(this);` ve `if (owner.getCar() != this) owner.setCar(this);` (ekrandan, 01:05:00 ve 01:25:00).
  - İkinci kurucu da aynı esnekliği sağlamalıdır: `this.owner = owner;` atamasından sonra `this.owner.setCar(this);` çağrılır ya da yalnız `owner.setCar(this);` yazılır.
- Kümelenme (aggregation) ve bileşim (composition)
  - Kümelenme zayıf bir bütün-parça ilişkisidir; içi boş elmas bütün tarafındadır. Elmas ucunda 1, öbür uçta `*` ve ok gösterilmese de vardır (ekrandan, 01:30:00).
  - Kümelenme ilişkiden yalnız kavramsal olarak güçlüdür: parça eklemenin iş kuralları vardır. Örnek: otobüs hattı en az 2 duraktan oluşur (`1` - `2..*`); bir durak birden çok hatta bulunabilir.
  - Bileşim daha güçlüdür (dolu elmas): parça aynı anda yalnız bir bütüne ait olabilir. Örnek: takım-oyuncu (`1` - `*`, "plays"); profesyonel oyuncu aynı anda tek takımda oynar (ekrandan, 01:35:00).
  - Kodlamada ilişki, kümelenme ve bileşim arasında fark yoktur; bire çok ilişkide bütün sınıfta bir veri yapısı (şimdilik dizi) tutulur.
- Galeri örneği: nesneleri dizide saklamak
  - `Gallery` sınıfı: `galleryName`, `cars : Car[]`, `carCount : int`, `galleryOwner : Person`; metotlar `addCar`, iki aşırı yüklenmiş `searchCar`, `removeCar`, `sellCar`, `introduceSelf` (ekrandan, 01:40:00).
  - Kapasite kurucuya parametre olarak verilir; dizinin kapasitesi her zaman `cars.length` ile öğrenilebilir, ayrı üye alan gerekmez.
  - `addCar`: araba zaten varsa ya da dizi doluysa `false`, değilse `cars[carCount] = aCar; carCount++;` ve `true`.
  - `searchCar(Car)`: nesne referansını `==` ile karşılaştırır, `boolean` döndürür. `searchCar(String plate)`: plakayı `equalsIgnoreCase` ile karşılaştırır, `Car` ya da `null` döndürür.
  - `removeCar`: konumu bulan özel (private) `findPos` metodu (bulamazsa `-1`), sağdaki elemanları sola kaydırma, son dolu hücreyi `null` yapma, `carCount--`, silinen arabayı döndürme.
  - `sellCar`: `removeCar` sonucu `null` değilse arabanın sahibi yeni sahip yapılır ve `true` döner.
  - Test kodu her beklenen sonucu `if/else` ile kendisi denetlemelidir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Gizli bilgi slaytı sınav notları için çok önemlidir
  - Sınıf diyagramındaki ok ve çokluklar, yazılmamış üye alanlarını ve metot parametrelerini ima eder. Hoca bunu yolcu uçağındaki yedek motorlara benzetti: diyagramda bazı bilgiler gereksiz tekrar (redundant) olduğundan gizlenebilir.
- Çift yönlü ilişki güçlüdür ama kodlaması zordur
  - İhtiyaç yoksa ilişkiyi tek yönlü kodlayın. Sonradan gerekirse o zaman çift yönlü yapın; ilişki ne kadar esnek olursa o kadar çok kod ve o kadar çok hata olasılığı vardır (ekrandan, 01:20:00).
- Arama metodunu ekleme metodunun içine gömmeyin
  - Dizide arama başlı başına yararlı bir iştir, ayrı metot olarak yazılıp çağrılmalıdır. Sınavda tasarımda verilmese bile böyle bir metodun gerektiği bilinmelidir.
- `boolean` döndürmesi gereken arama metodu referans döndürmemelidir
  - Hoca `searchCar(Car)` içinde önce `cars[i]` döndürmeye kalkıp düzeltti; zaten elde olan referansı geri döndürmek anlamsızdır ve sınavda puan kaybettirir.
- Dizi tasarımı arayüzü etkilememeli
  - `findPos` yalnız dizi kullanıldığı için gereken bir iç ayrıntıdır, bu yüzden `private` yazılır. Veri yapısı seçimi kodu etkiler ama metot adlarını ve imzalarını etkilememelidir.
- Döngü sınırlarına dikkat
  - Diziden eleman silerken döngünün başlangıç ve bitiş sınırları özellikle dikkat ister.
- Test etmek kodlamaktan zordur
  - Derste satış testi başarısız göründü; sorun kodda değil, test vakasında (zaten çıkarılmış arabanın satılmaya çalışılması) çıktı. İleride birim testi (unit testing) işlenecek.

## Kısa Tekrar Notları

- Sıralı diyagramda kurucu çağrısı `new(...)`, kendine çağrı kendine dönen ok, koşullu çağrı `[koşul]` ile gösterilir.
- 1'e 2 ok = iki üye alan; kesikli bağımlılık = metot parametresi; `*` = dizi ya da koleksiyon üye alanı.
- Çift yönlü ilişkide iki tarafa da üye alan ve get/set gerekir; ilişki iki yönde de kurulmalıdır.
- Karşılıklı set metotları koşulsuz birbirini çağırırsa `StackOverflowError` oluşur; `!= this` denetimiyle döngü kesilir.
- `this`, metodu çağrılan nesneyi gösterir.
- Kümelenme: içi boş elmas, parça birden çok bütüne ait olabilir. Bileşim: dolu elmas, parça aynı anda tek bütüne aittir.
- Dizide nesne saklarken eleman sayacı (`carCount`) zorunludur; kapasite `dizi.length`'tir.
- Silme: konumu bul, sola kaydır, son dolu hücreyi `null` yap, sayacı azalt.
- Testte beklenen değeri programın kendisi karşılaştırsın; hem `if` hem `else` dalı çıktı versin.

## Detaylı Açıklamalar

- **Sıralı diyagram.** `main` metodunda önce `Person` türünden `oktay` nesnesi `new Person("Oktay Sinanoğlu")` ile, sonra `Car` türünden `rover` nesnesi `new Car("34 OS 1934")` ile yaratılır; bu iki çağrı `MainProgram01` yaşam çizgisinden ilgili nesnelere giden `new(...)` mesajlarıyla gösterilir. Ardından `oktay.setCar(rover)` çağrılır ve dönüş oku çizilir. `introduceSelf()` çağrısında `oktay` kendi `getName()` metodunu çağırır (kendine dönen ok, iç içe aktivasyon çubuğu), arabası varsa `[!null]` koşuluyla `rover` nesnesinin `getPlate()` metodunu çağırır. Kod `car` üye alanını kullanır ama o anda bu alan `rover` nesnesini gösterdiği için ok `oktay`'dan `rover`'a çizilir. Bir öğrencinin sorusu üzerine hoca `intro +=` yazımını açıkladı: `intro` metnine önce ad, sonra sabit metin ve plaka eklenerek birikimli bir string kurulduğunu göstermek için böyle yazılmıştır. İlk adımda `=` yazmak daha doğru olurdu; ayrıntılı yazmak, dönen `intro` değerinin nereden geldiğini anlamayı kolaylaştırır.
- **Çift yönlü ilişkinin kodlanması.** `Car` sınıfına `private Person owner;` eklenir, Eclipse'in "Source > Generate Getters and Setters" komutuyla `getOwner`/`setOwner` üretilir. `introduceSelf` önce `"My plate: " + getPlate()` metnini kurar, `owner != null` ise `" and my owner is " + owner.getName()` ekler. `MainProgram02`'de `oktay.setCar(rover)` ve `rover.setOwner(oktay)` birlikte çağrılır; çıktı (ekrandan, 00:45:00):

  ```text
  My name is Oktay Sinanoğlu and I have a car with plate 06 OS 1934
  My plate: 06 OS 1934 and my owner is Oktay Sinanoğlu
  My name is Aziz Sancar and I have a car with plate 47 AS 1946
  My plate: 47 AS 1946 and my owner is Aziz Sancar
  ```

- **Sonsuz özyineleme ve yığın taşması.** Bir metot içinden başka bir metot çağrıldığında dıştaki metodun durum bilgisi Java sanal makinesinde bir yığına itilir. `setCar` ve `setOwner` birbirini koşulsuz çağırınca yığın tükenene kadar çağrı sürer ve `StackOverflowError` oluşur; yığın izinde `Car.setOwner (Car.java:20)` ve `Person.setCar (Person.java:15)` satırları sırayla tekrarlanır (ekrandan, 00:50:00). Düzeltilmiş kod (ekrandan, 01:05:00 ve 01:25:00):

  ```java
  // Person
  public void setCar(Car car) {
      this.car = car;
      if (car.getOwner() != this)
          car.setOwner(this);
  }
  // Car
  public void setOwner(Person owner) {
      this.owner = owner;
      if (owner.getCar() != this)
          owner.setCar(this);
  }
  ```

  `rover.setOwner(oktay)` çağrısında `owner` alanı `oktay` olur; `oktay.getCar()` henüz `null` olduğu için `oktay.setCar(rover)` çağrılır. Bu kez `rover.getOwner()` zaten `oktay` olduğundan `setOwner` yeniden çağrılmaz ve akış sona erer. Bu sürümle `main` içindeki ikinci kurma satırları kaldırılsa da, bırakılsa da sonuç doğrudur. (Kod ajan tarafından Java ile çalıştırılarak denendi.)
- **Galeri sınıfının kodu.** Kurucu `Gallery(String name, Person owner, int capacity)` dizi için `cars = new Car[capacity];` yapar. `addCar` tek satırda iki sorunu denetler: `if (searchCar(aCar) || carCount == cars.length) return false;`. `removeCar` derste önce şöyle yazıldı (ekrandan, 02:10:00): `findPos(plate)` ile konum bulunur, `-1` ise `null` döner; `Car goner = searchCar(plate);` ile silinecek araba saklanır; `for (int i = pos; i < carCount - 1; i++) cars[i] = cars[i + 1];` ile kaydırılır; `carCount--;` ve `return goner;`. Bir öğrenci `null` atamasının döngünün dışında olması gerektiğini söyledi, hoca onayladı.

  > **Ders sonrası not:** Derste yazılan sürümde `cars[carCount] = null;` satırı vardı. Doğrusu, sayaç azaltılmadan önce son dolu hücreyi boşaltan `cars[carCount - 1] = null;` satırıdır; hocanın ders notundaki sürüm de böyledir (ekrandan, 02:35:00). `cars[carCount]` yazılırsa dizi doluyken `ArrayIndexOutOfBoundsException` oluşur, dolu değilken de son eleman dizide iki kez kalır (ajan tarafından Java ile denendi).

- **Satış ve test.** `sellCar(String plate, Person newOwner)` önce `removeCar(plate)` çağırır; sonuç `null` değilse `soldCar.setOwner(newOwner)` yapılır ve `true` döner, değilse `false`. Derste ilk denemede satış başarısız göründü, çünkü test kodu daha önce galeriden çıkarılmış `audi` arabasını satmaya çalışıyordu. `bmw` satılınca çıktı doğru oldu (ekrandan, 02:40:00):

  ```text
  Selling car is successful
  My plate: 34 RA 440 and my owner is Richie Lucky
  My name is Richie Lucky and I have a car with plate 34 RA 440
  ```

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
