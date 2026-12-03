# Ders 5 Çalışma Özeti

## Genel Konular

- Tek yönlü association'ın kodlanması (tekrar): Person-Car örneği
  - UML sınıf diyagramı (ekrandan, 00:20:00), `nyp02` paketi: `Person` (`- name : String`, `- car : Car`; `+ Person(name : String)`, `+ getName() : String`, `+ getCar() : Car`, `+ setCar(Car)`, `+ introduceSelf() : String`), `Car` (`- plate : String`; `+ Car(String)`, `+ getPlate() : String`) ve `MainProgram01` (`+ main(String[])`).
  - İlişkiler: `Person` 1 —owns→ 0..1 `Car` (association); `MainProgram01`'den `Person`'a ve `Car`'a kesikli ok (dependency).
  - Association'ı anlamanın yolu, sahip sınıfın üye alanlarına bakmaktır: `Person`'ın üye alanlarında `Car` tipinde bir değişken vardır. 0..1 çokluğu bir kişinin arabasız da oluşturulabileceğini, arabanın sonradan `setCar` ile eklenebileceğini gösterir. `*` olsaydı sıfır ya da daha çok araba anlamına gelirdi.
  - Dependency'de ikinci sınıf birinci sınıfın bir metodunun parametresinde ya da gövdesinde geçer; `main` gövdesinde hem `Person` hem `Car` geçtiği için iki dependency vardır.
  - `introduceSelf()` (ekrandan, 00:30:00): `intro = "Hello, my name is " + getName();` sonra `if( car != null )` denetimiyle `"and I have a car with license plate " + car.getPlate() + "."` eklenir.
  - `car` hiçbir nesneyi göstermiyorsa (`null`) ve denetim yapılmazsa `car.getPlate()` çağrısı `NullPointerException` verir ve program durur. Denetim `car != null` ya da `!(car == null)` biçiminde yazılabilir.
  - `MainProgram01` (ekrandan, 00:35:00): bir `Person` ve bir `Car` (`"34 OS 1934"`) oluşturulur, `setCar` ile bağlanır, `introduceSelf()` yazdırılır; ikinci kişi arabasız oluşturulur ve yalnız adını tanıtır.
- UML sıralama (sequence) diyagramı
  - `MainProgram01`'in sıralama diyagramı (ekrandan, 00:40:00): yaşam çizgileri `JVM`, `MainProgram01`, `oktay : Person`, `rover : Car`, `aziz : Person`. Mesajlar sırasıyla `main(...)`, `new("Oktay Sinanoğlu")`, `new("34 OS 1934")`, `setCar( rover )`, `introduceSelf( )`, `new("Aziz Sancar")`, `introduceSelf( )`; her çağrının dönüşü kesikli okla gösterilir.
  - JVM yalnız `main` metodu olan sınıfı çalıştırır ve `main`'i kendisi çağırır. Oluşturulan her yeni nesne için ayrı bir dikdörtgen ve altında kesikli yaşam çizgisi çizilir.
  - `introduceSelf` içindeki `car != null` denetimi sıralama diyagramında koşul olarak gösterilir.
- Sınıf diyagramlarında gizli bilgi (ekrandan, 00:45:00)
  - Üç grupta üstteki çizim alttakini ima eder: `A` 1 → 2 `B` association'ı, `A` içinde `- b1, b2 : B` üye alanlarını; `A` 1 - - -> 1 `B` dependency'si, `A` içinde `+ metot( b : B )` metodunu; `A` ◇— * `B` ilişkisi `A` içinde `- b[ ] : B` dizisini ima eder.
- İki yönlü association
  - `Person` 0..1 ile 0..1 `Car`: kişi bir arabaya, araba da bir sahibe sahip olabilir. Artık `Car` sınıfının üye alanlarında da `Person` tipinde `owner` değişkeni vardır.
  - `Car` sınıfında iki yapıcı vardır: yalnız plakayla ya da plaka ve sahiple nesne oluşturulabilir. `owner` için getter/setter ve `Car`'a da bir `introduceSelf()` eklenir; bu metot `owner` başlatılmışsa sahibin bilgisini de ekler.
  - `MainProgram02` (ekrandan, 00:50:00), `nyp03` paketi: `oktay.setCar(rover);` ve `rover.setOwner(oktay);` iki ayrı satırda yazılır (6. ve 7. satırlar). Biri unutulursa iki yönlü ilişki eksik kalır.
  - Çözüm (ekrandan, 01:05:00), `nyp03b` paketi: `Person.setCar` içinde `this.car = car; if( car.getOwner() != this ) car.setOwner(this);`, `Car.setOwner` içinde `this.owner = owner; if( owner.getCar() != this ) owner.setCar(this);`. Ayrıca `Car`'ın iki parametreli yapıcısı `setOwner`'ı çağırır.
  - `MainProgram03` (ekrandan, 00:55:00), `nyp03c` paketi: `Person oktay = new Person("Oktay Sinanoğlu"); Car rover = new Car("06 OS 1934", oktay);` tek satırı iki yönlü ilişkiyi kurar; ayrıca setter çağırmaya gerek kalmaz.
- Aggregation ve composition
  - Aggregation (ekrandan, 01:15:00): zayıf bütün-parça (whole-part) ilişkisidir. `A` ◇— `B`: A bütün, B parçadır; A'nın birden çok B örneği vardır. Gösterilmese de elmas ucunda 1, öbür uçta `*` çokluk ve ok ima edilir.
  - Aggregation association'dan yalnız kavramsal olarak güçlüdür: daha sıkı kurallar ima eder. Örnek: `Bus Route` 1 ◇→ 2..* `Stop`; bir otobüs hattının en az iki durağı (başlangıç ve bitiş) olmalıdır. Bir durak birden çok hatta da bulunabilir.
  - Composition daha güçlü bir bütün-parça ilişkisidir: parça yalnız bir bütüne ait olabilir. Örnek: bir takımın sıfır ya da daha çok oyuncusu vardır, ama bir oyuncu yalnız bir takımda oynayabilir.
  - Association, aggregation ve composition'ın kodlanması benzerdir; ilişkiler diziler, listeler, yığınlar, kuyruklar, ağaçlar gibi veri yapılarıyla kurulur.
- Composition örneği: Gallery
  - Problem: satılacak birden çok arabayı tutan bir `Gallery` sınıfı yazılır; önceki `Car` sınıfı yeniden kullanılır.
  - UML sınıf diyagramı (ekrandan, 01:25:00), `nyp04` paketi: `Gallery` (`- galleryName : String`, `- cars : Car[]`, `- carCount : int`, `- galleryOwner : Person`; `+ Gallery(name : String, owner : Person)`, `+ getGalleryName() : String`, `+ setGalleryName(galleryName : String)`, `+ addCar(car : Car) : boolean`, `+ searchCar(aCar : Car) : boolean`, `+ searchCar(plate : String) : Car`, `+ removeCar(plate : String) : Car`, `+ sellCar(plate : String, newOwner : Person) : boolean`, `+ introduceSelf() : String`).
  - İlişkiler: `Person` 1 ↔ 1 `Car` (iki yönlü association), `Gallery` 1 → 1 `Person` (galeri sahibi), `Gallery` 1 — * `Car` (composition), `MainProgram04`'ten `Gallery`'ye ve `Car`'a dependency.
  - Yapıcı (ekrandan, 01:30:00): ad ve sahip atanır, `carCount = 0`, `cars = new Car[30];`. Slayttaki not: burada hiçbir `Car` yapıcısı çalışmaz, yalnız dizi için bellek ayrılır; dizinin hücreleri boştur.
  - `addCar` (ekrandan, 01:35:00): `if( !searchCar(aCar) && carCount < cars.length ) { cars[carCount] = aCar; carCount++; return true; } return false;`. Dizinin boyutu `cars.length` ile öğrenilir ama dolu eleman sayısı öğrenilemez; bu yüzden `carCount` gerekir.
  - `searchCar(Car aCar)` for-each döngüsüyle referans karşılaştırır; `searchCar(String plate)` klasik `for` ile `cars[i].getPlate().compareTo(plate) == 0` denetler ve arabayı ya da `null` döndürür (ekrandan, 01:40:00). Aynı adlı iki metot overloading örneğidir.
  - `removeCar(String plate)` (ekrandan, 01:50:00): bulunan arabayı `theCar`'da tutar, sonraki elemanları bir geri kaydırır, son dolu hücreyi `null` yapar, `carCount--` ve `theCar`'ı döndürür.
  - `sellCar(plate, newOwner)`: önce `removeCar(plate)` çağrılır; dönen araba `null` değilse sahibi `newOwner` yapılır ve `true` döner, değilse `false`.
  - `MainProgram04` (ekrandan, 01:45:00) ve çıktısı (ekrandan, 01:50:00): ekleme başarılı, galeri iki arabayla tanıtılır, arama başarılı, silme başarılı ve "Last operation has correctly failed".

## Hocanın Özellikle Vurguladığı Kısımlar

- Null denetimi
  - Bir referansın metodunu çağırmadan önce nesnenin başlatıldığı (`!= null`) denetlenmelidir; yoksa `NullPointerException` oluşur.
- Ekleme metodundaki iki denetim
  - Her ekleme işleminde istisnasız iki şey denetlenir: eklenecek nesne zaten var mı ve eleman sayısı dizinin uzunluğundan küçük mü. Hoca bu denetim yapılmazsa sınavda puan kaybedileceğini söyledi.
- Aynı sınıfın metotlarını yeniden kullanmak
  - `sellCar` içinde silme kodu yeniden yazılmaz, `removeCar` çağrılır. Hoca sınavda bir metot istendiğinde sınıfın başka metotlarının kullanılabiliyorsa kullanılmasını beklediğini söyledi (yeniden kullanılabilirlik).
- Sınavda beklenen UML
  - UML sınıf diyagramı istenince paket, paketin içindeki sınıflar, her sınıfın üç bölümü (ad, üye alanlar, metotlar) ve sınıflar arası ilişkiler çizilmelidir.
  - Sınavda bir problem tanımından UML çizmek, verilen UML'den bir sınıfın Java kodunu yazmak, eksik bırakılmış bilgiyi (örneğin getter/setter) UML'e eklemek ya da bir metodun (örneğin `main` veya `introduceSelf`) sıralama diyagramını çizmek istenebilir. Hoca bunun için kendi kendine alıştırma yapılmasını önerdi.

## Kısa Tekrar Notları

- Association: sahiplik; ikinci sınıf birinci sınıfın üye alanlarında geçer. UML'de düz çizgi ve ok.
- Dependency: ikinci sınıf yalnız bir metodun parametresinde ya da gövdesinde geçer. UML'de kesikli ok.
- Aggregation: zayıf bütün-parça; içi boş elmas bütün tarafındadır; parça birden çok bütüne ait olabilir.
- Composition: güçlü bütün-parça; parça yalnız bir bütüne aittir.
- Üçü de özünde association'dır ve aynı biçimde (diziler ve veri yapılarıyla) kodlanır.
- İki yönlü association'da iki setter birbirini `!= this` denetimiyle çağırırsa ilişki tek çağrıyla iki yönlü kurulur.
- `new Car[30]` yalnız referans dizisi oluşturur, `Car` nesnesi oluşturmaz.
- `cars.length` dizinin boyutudur; dolu eleman sayısı için `carCount` gibi bir sayaç tutulur.
- Aynı adlı, farklı parametreli metotlar overloading'dir.
- Sıralama diyagramında her nesne ayrı bir dikdörtgen ve kesikli yaşam çizgisiyle gösterilir.

## Detaylı Açıklamalar

- İki yönlü ilişkinin tek satırda kurulması
  - `Car rover = new Car("06 OS 1934", oktay);` çağrısında `Car`'ın iki parametreli yapıcısı `setOwner(oktay)` çağırır. `setOwner` önce `this.owner = owner` ile arabanın sahibini atar. Sonra `owner.getCar()` çağrılır; kişi henüz arabadan habersiz olduğu için `null` döner. `null != this` doğrudur, bu yüzden `owner.setCar(this)` çağrılır.
  - `Person.setCar` arabanın referansını `car` alanına atar. Ardından `car.getOwner() != this` denetlenir; araba sahibini zaten bildiği için dönen referans `this` ile aynıdır, koşul yanlıştır ve `setOwner` yeniden çağrılmaz. Böylece sonsuz karşılıklı çağrı oluşmaz.
  - Sonuçta iki nesne birbirini gösterir: `oktay.introduceSelf()` arabanın plakasını, `rover.introduceSelf()` sahibin adını yazabilir. Bir nesne, öbür nesnenin alanını yalnız onun set metodunu çağırarak değiştirir.
  - Bu açıklama bir öğrencinin "metot içindeki işlemler `owner` parametresini nasıl değiştiriyor?" sorusu üzerine Türkçe olarak tekrar anlatıldı.
- `Gallery` sınıfının çalışması
  - `addCar`: galeri boşken `searchCar(aCar)` `false` döner, `!` ile `true` olur; `carCount` 0 olduğu için 30'dan küçüktür. Araba `cars[0]`'a konur, `carCount` 1 olur. Sonraki araba `cars[1]`'e konur ve sayaç 2 olur. `carCount` hem eleman sayısını hem de sıradaki boş hücrenin indisini tutar.
  - `searchCar(Car)`: for-each döngüsü dizinin her hücresini sırayla geçici değişkene alır ve `==` ile referans karşılaştırır; eşleşme varsa `true`, yoksa `false` döner.
  - `searchCar(String)`: `i = 0`'dan `carCount`'a kadar her arabanın `getPlate()` değeri `String.compareTo` ile karşılaştırılır; sonuç 0 ise plakalar aynıdır ve araba döner.
  - `removeCar`: bulunan hücreden sonraki elemanlar birer geri kaydırılır, son dolu hücre `null` yapılır ve sayaç bir azaltılır; silinen arabanın referansı döner.
  - `sellCar`: `removeCar`'dan dönen referans `soldCar`'a atanır; `null` değilse `soldCar`'ın sahibi `newOwner` yapılır.
- `MainProgram04` (ekrandan, 01:45:00)

  ```java
  Gallery cars4U = new Gallery("Cars 4 U", new Person("Galeri Sahibi"));
  Car bmw = new Car("34 RA 440", null);
  Car audi = new Car("06 AC 432", null);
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
  ```

  - Slayttaki galeri sahibinin adı burada genel bir adla değiştirildi. Arabalar `null` sahiple oluşturulur, çünkü henüz sahipleri yoktur.

  > **Ders sonrası not:** Hoca anlatırken `audi`'nin galeriye eklenmediğini, bu yüzden silmenin başarısız olacağını söyledi. Ekrandaki kodda `cars4U.addCar(audi);` satırı vardır; IDE'de çalıştırılan programın çıktısı da "Remove operation succeeded" ve ardından "Last operation has correctly failed" yazar (ekrandan, 01:50:00). Son satır, silinen `audi`'nin artık galeride bulunmadığını doğrular.

  > **Ders sonrası not:** Hoca metot imzasının dönüş değeri ile parametrelerden oluştuğunu söyledi. Java'da imza yalnız metodun adı ve parametre tipleridir; dönüş tipi imzaya girmez. Yalnız dönüş tipi farklı olan iki metot aynı sınıfta tanımlanamaz.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
