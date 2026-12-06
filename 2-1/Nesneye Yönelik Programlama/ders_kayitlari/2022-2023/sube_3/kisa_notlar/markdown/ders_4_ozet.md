# Ders 4 Çalışma Özeti

## Genel Konular

- Nesneler arası ilişkilerin genel çerçevesi
  - Derste dört ilişki türü üzerinden gidildi: association ve dependency önceki derste görülmüştü, bu derste aggregation ve composition işlendi. Kalıtım (inheritance) ilişkisi sonraki derslere bırakıldı.
  - Aggregation ve composition, association'ın daha özel (daha kuvvetli) halleridir. UML diyagramında bazen elmas yerine düz association oku çizilir; bu durumda ilişkinin aggregation mı composition mı olduğunu problem alanından çıkarmak gerekir.
- Aggregation (zayıf parça-bütün ilişkisi)
  - Slayttaki tanım: "Represents a weak whole-part relationship", "A instances has multiple B instances", "A: Whole, B: Part" (ekrandan, 00:15:00).
  - UML'de bütün (A) tarafında içi boş elmas çizilir. Diyagramda yazmasa bile elmas ucunda `1`, öbür uçta `*` (multiplicity) ve ok olduğu kabul edilir.
  - Aggregation association'dan yalnız kavramsal olarak daha güçlüdür: parçayı bütüne eklemenin daha sıkı kuralları vardır.
  - Örnek: otobüs hattı ve duraklar. Bir hat (`Bus Route`) en az iki duraktan (`Stop`) oluşur: `Bus Route 1 ◇—— 2..* Stop` (ekrandan, 00:15:00). Aynı durak birden fazla hatta kullanılabilir; bu yüzden ilişki aggregation'dır.
- Composition (güçlü parça-bütün ilişkisi)
  - UML'de içi dolu elmasla gösterilir.
  - Parçalar bütünü oluşturur ve bir parça aynı anda yalnız bir bütüne ait olabilir. Parça başka bir bütüne geçerse öncekiyle ilişkisi kesilir.
  - Örnekler: futbol takımı ve oyuncular (bir oyuncu aynı anda yalnız bir takımda oynar), üniversite ve öğrenciler (bir öğrenci aynı anda tek bir üniversitede kayıtlıdır).
  - Aggregation ile farkı: aggregation'da aynı parça başka bütünlerde de kullanılabilir, composition'da kullanılamaz.
- Bire-çok (`1..*`) ilişkilerin gerçeklenmesi
  - Slayt: "Implementation of 1..* association, aggregation and composition is similar." Çokluğu gerçeklemek için bir veri yapısı seçmek gerekir: diziler, listeler, yığınlar, kuyruklar, heap'ler, ağaçlar, graflar (ekrandan, 00:20:00).
  - Kodda üç ilişki türü de aynı biçimde yazılır: sınıfın içinde diğer sınıfın nesnelerini tutan bir dizi ya da liste alanı bulunur.
- `nyp04` paketi: `Person`, `Car`, `Gallery`, `MainProgram04`
  - UML diyagramında `Person` ile `Car` arasında `1` — `0..1` çift yönlü association, `Gallery` ile `Person` (galeri sahibi) arasında association, `Gallery` ile `Car` arasında `1` — `*` association, `MainProgram04` ile `Gallery` ve `Car` arasında dependency vardır (ekrandan, 00:25:00).
  - Diyagramda `Gallery`–`Car` ilişkisi association olarak çizilmiştir. Hoca bunu problem alanına göre yorumladı: bir araç aynı anda birden fazla galerinin envanterinde satışa konabiliyorsa aggregation, konamıyorsa composition olur. Hukuken bir aracın tek sahibi olduğu varsayımıyla örnekte composition'a yakın bir ilişki düşünüldü.
- Eclipse'te kodlama
  - `Person`: `name`, `car` alanları; `Person(String name)` kurucusu; `getName`, `getCar`, `setCar`; `introduceSelf()` metodu `String` döndürür ve arabası varsa plakasını da söyler (ekrandan, 00:35:00).
  - `Car`: `plate`, `owner` alanları; kurucu hem plakayı hem sahibi alır, bu yüzden sahibi olmayan araba oluşturulamaz; getter/setter'lar ve `introduceSelf()`.
  - `Gallery`: `galleryName`, `ArrayList<Car> cars`, `carCounts`, `galleryOwner` alanları; kurucuda liste `new ArrayList<>()` ile ilklendirilir ve sayaç 0 yapılır (ekrandan, 01:30:00). Metotlar: `addCar`, iki `searchCar` (aşırı yükleme), `removeCar`, `sellCar`, `introduceSelf`.
- `ArrayList` metotları
  - `add`, `contains`, `indexOf`, `get`, `remove(int index)` kullanıldı. Hoca IDE'deki açıklamaları (Javadoc) okumayı özellikle önerdi.
  - Gelişmiş `for` (for-each) döngüsü: listenin her elemanı sırayla döngü değişkenine atanır; döngü liste bitince ya da `return` ile çıkılınca sona erer.
- Çift yönlü ilişkide tutarlılık sorunu
  - Araba kurucusu sahibini alır ama kişinin `car` alanını doldurmaz. Bu yüzden `main` içinde `kisi1.setCar(araba1)` ayrıca çağrıldı. Hoca bunun kurucu içinde yapılmasının daha doğru olduğunu söyledi ve ödev olarak bıraktı.
  - Galeriye eklenen arabanın sahibi galeri sahibi olarak güncellenir; fakat eski sahibin `car` alanı hâlâ o arabayı gösterir. Eski sahip "arabam var" demeye devam eder. Eski sahipten arabayı silen tek satır öğrencilere bırakıldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Aggregation ve composition'ı ayırt etmek
  - İkisinde de parçalar bütünü oluşturur. Belirleyici soru, parçanın aynı anda başka bir bütüne de ait olup olamayacağıdır. Bu bilgi çoğu zaman UML'de değil problem alanının kurallarında saklıdır.
- `addCar` içinde dönüş değerinin kontrolü
  - Sayacı `add` çağrısından önce artırmak, ekleme başarısız olursa sayacı yanlış bırakır. `return` satırından sonra artırmak ise hiç çalışmaz. Doğrusu `if (cars.add(aCar)) { carCounts++; return true; } else { return false; }` biçimindedir (ekrandan, 00:50:00).
- Tek yönlü ve çift yönlü ilişki sorumluluğu
  - Çift yönlü association'da iki tarafın da güncellenmesi programcının sorumluluğundadır. Kurucu ya da setter içinde yapılmazsa `main` içinde her nesne için ayrı ayrı yazmak gerekir ve bu kolayca unutulur.
  - `setCar` yalnız atama yapmamalı; kişinin zaten arabası varsa (UML'e göre en fazla bir araba) uyarı vermeli ya da `boolean` döndürmelidir.
- Kullanıcıya dönük çıktılar
  - Program çıktıları noktalama ve yazım kurallarına uygun, devrik olmayan ve teknik terim içermeyen cümlelerle yazılmalıdır. "Kurucu çağrılmadığı için şu metot çağrılamıyor" gibi mesajlar yalnız hata ayıklama içindir.
- Pratik yapmak
  - Metot isimleri anlaşılır seçilmeli. Kodlar yazılmadan, denenmeden anlaşılmaz; hoca öğrencilerin kodu kurcalamasını, satırları silip sonuçlarını denemesini istedi.

## Kısa Tekrar Notları

- Aggregation: zayıf parça-bütün, içi boş elmas, parça başka bütünlerde de olabilir (otobüs hattı–durak, `1` — `2..*`).
- Composition: güçlü parça-bütün, içi dolu elmas, parça tek bir bütüne aittir (takım–oyuncu).
- İkisi de association'ın özel halidir; kodda `1..*` association ile aynı şekilde, liste/dizi alanıyla gerçeklenir.
- `ArrayList` kurucuda ilklendirilmezse `null` kalır; `add` çağrısı `NullPointerException` verir.
- `contains(o)`: listede `o`'ya eşit en az bir eleman varsa `true`.
- `indexOf(o)` ile bulunan indeks `remove(int)` ve `get(int)` ile kullanılır.
- `searchCar(String)`: for-each ile gez, `getPlate().equals(plaka)` ise arabayı döndür, bulunamazsa `null`.
- `sellCar`: arabayı bul, yoksa `false`; varsa `removeCar(plaka)` ile listeden çıkar, `setOwner(newOwner)` ile sahibini değiştir, `true` döndür. Sayaç zaten `removeCar` içinde azaldığı için ikinci kez azaltılmaz.
- Çift yönlü ilişkide bir tarafı güncelleyip öbürünü unutmak tutarsız durum (bug) üretir.

## Detaylı Açıklamalar

- Aggregation'ın association'dan farkı şudur: association'da A nesnesi B'nin bazı özelliklerini kullanır ve A'nın B, C, D gibi birçok sınıfla association'ı olabilir. Aggregation'da ise A, B parçalarının bir araya gelmesiyle oluşur. Otobüs hattı örneğinde her durağın konumu, ilçesi, akıllı durak olup olmadığı gibi özellikleri vardır; hat ise bu durak nesnelerinin bir araya gelmesinden oluşur. Bir durak birçok hatta kullanılabildiği için ilişki composition değil aggregation'dır. Futbol takımında ise bir oyuncu başka bir takıma geçtiğinde eski takımla bağı kesilir; parça aynı anda tek bütüne ait olduğu için ilişki composition'dır.

- `nyp04` diyagramındaki sınıf üyeleri (ekrandan, 00:25:00):

  ```text
  Person                         Car
  - name : String                - plate : String
  - car : Car                    - owner : Person
  + Person( name : String )      + Car( plateNo : String, Person )
  + getName( ) : String          + getOwner( ) : Person
  + getCar( ) : Car              + setOwner( Person )
  + setCar( Car )                + getPlate( ) : String
  + introduceSelf( ) : String    + setPlate( ) : String
                                 + introduceSelf( ) : String
  Gallery
  - galleryName : String
  - cars : Car[ ]
  - carCount : int
  - galleryOwner : Person
  + Gallery( name : String, owner : Person )
  + getGalleryName( ) : String
  + setGalleryName( galleryName : String )
  + addCar( car : Car ) : boolean
  + searchCar( aCar : Car ) : boolean
  + searchCar( plate : String ) : Car
  + removeCar( plate : String ) : Car
  + sellCar( plate : String, newOwner : Person ) : boolean
  + introduceSelf( ) : String

  MainProgram04
  + main( String[ ] )
  ```

  Diyagramda `cars` bir dizi (`Car[]`) olarak verilmiştir; derste önceki hafta görülen `ArrayList<Car>` kullanıldı. Diyagramdaki `setPlate( ) : String` imzası slayttaki haliyle aktarıldı; kodda IDE'nin ürettiği `void setPlate(String plate)` kullanıldı.

- `Gallery` sınıfının derste yazılan son hali (ekrandan, 00:55:00, 01:20:00, 01:25:00, 01:30:00, 01:35:00):

  ```java
  package galeri;

  import java.util.ArrayList;

  public class Gallery {
      private String galleryName;
      private ArrayList<Car> cars;
      private int carCounts;
      private Person galleryOwner;

      public Gallery(String galleryName, Person galleryOwner) {
          this.galleryName = galleryName;
          this.galleryOwner = galleryOwner;
          cars = new ArrayList<>();
          this.carCounts = 0;
      }

      public boolean addCar(Car aCar) {
          if(cars.add(aCar)) {
              cars.get(cars.indexOf(aCar)).setOwner(galleryOwner);
              carCounts++;
              return true;
          }else {
              return false;
          }
      }

      public boolean searchCar(Car aCar) {
          return cars.contains(aCar);
      }

      public Car searchCar(String plaka) {
          for (Car car : this.cars) {
              if(car.getPlate().equals(plaka))
                  return car;
          }
          return null;
      }

      public Car removeCar(String plaka) {
          for (Car car : this.cars) {
              if(car.getPlate().equals(plaka)) {
                  cars.remove(cars.indexOf(car));
                  carCounts--;
                  return car;
              }
          }
          return null;
      }

      public boolean sellCar(String plaka, Person newOwner) {
          Car yeniCar = searchCar(plaka);
          if(yeniCar == null) {
              return false;
          }else {
              removeCar(plaka);
              yeniCar.setOwner(newOwner);
              return true;
          }
      }
      // getGalleryName, setGalleryName ve introduceSelf ayrıca yazıldı
  }
  ```

  `addCar` içinde ekrandaki ilk satır (`cars.get(cars.indexOf(aCar)).setOwner(...)`) ile alternatif olarak gösterilen `aCar.setOwner(galleryOwner)` aynı nesneyi değiştirir; hoca ikisini de denemeyi önerdi (ekrandan, 01:35:00). Bu kod ve aşağıdaki sınıflar ajan tarafından tek dosyada birleştirilip `java` ile çalıştırıldı; çıktılar dersteki konsol çıktılarıyla uyumludur.

- Çift yönlü ilişkinin sorunu `main` çıktısında görüldü. Araba oluşturulup `setCar` ile kişiye bağlandıktan sonra galeriye eklenince kişi hâlâ "Benim adım ... Arabam da var. Plaka numarası: 34TYU1243" diyor (ekrandan, 01:45:00), aynı araba ise sahibinin artık galeri sahibi olduğunu söylüyor (ekrandan, 01:50:00). Yani `Car.owner` güncellendi ama eski sahibin `Person.car` alanı güncellenmedi. Bir öğrenci, `addCar` içinde arabanın eski sahibine ulaşıp onun arabasını `null` yapmayı önerdi; hoca bunu doğru yön olarak kabul edip satırın yazılmasını öğrencilere bıraktı.

- `null` hakkında: her nesne referansı `null` alabilir; ilklendirilmemiş alanlar zaten `null`'dır. `null` bir referans üzerinden metot çağrılırsa `NullPointerException` alınır. Bir öğrencinin sorusu üzerine hoca, kişinin arabasını kaldırmak için `setCar(null)` çağrılabileceğini, ama "set etmek" kavramıyla doğrudan örtüşmediğini söyledi; ayrı bir kaldırma metodu yoktur.

<!-- BELİRSİZ: Car sınıfının kodu karelerde görünmedi; Car alanları ve imzaları UML'den, introduceSelf metni konsol çıktısından (ekrandan, 01:50:00) alındı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
