# Ders 4 Genişletilmiş Notu: Aggregation ve Composition İlişkileri, Gallery Örneği (ArrayList ile Bire-Çok İlişki)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Nesneler Arası İlişkilere Genel Bakış
- 2. Aggregation
- 3. Composition
- 4. Bire-Çok İlişkilerin Gerçeklenmesi
- 5. nyp04 Paketi: UML Diyagramı ve İlişkilerin Yorumu
- 6. Person ve Car Sınıflarının Kodlanması
- 7. Gallery Sınıfının Kodlanması
- 8. Ana Program ve Çift Yönlü İlişkinin Tutarlılık Sorunu
- 9. null Değeri Üzerine Bir Soru
- Örnek Sorular

## 1. Nesneler Arası İlişkilere Genel Bakış

Ders, nesneler ve sınıflar arasındaki ilişkiler konusunun devamıdır. Slaytın kapağı "Relationships Between Objects and Classes" başlığını taşır (ekrandan, 00:10:00). Önceki derste association (ilişkilendirme) ve dependency (bağımlılık) görülmüştü. Bu derste parça-bütün ilişkileri olan aggregation ve composition işlendi. Kalıtım (inheritance) ilişkisi ise sonraki derslere bırakıldı.

Hoca baştan bir uyarı yaptı: aggregation ve composition'ın UML'de kendine özgü bir gösterimi (elmas işareti) vardır. Ancak bu ilişkiler diyagramda bazen düz bir association oku, bazen de dependency gibi çizilebilir. Böyle durumlarda ilişkinin gerçekte aggregation mı yoksa composition mı olduğunu problem alanının kurallarından çıkarmak gerekir.

Böylece temel olarak dört ilişki türü elde edilmiş olur: association, dependency, aggregation ve composition. Aggregation ile composition, association'ın daha özel halleridir; association daha geniş bir kavramdır.

## 2. Aggregation

### 2.1 Tanım ve gösterim

Slayttaki tanım şöyledir (ekrandan, 00:15:00):

- "Represents a weak whole-part relationship"
- "A instances has multiple B instances."
- "A: Whole, B: Part."
- "Even if it is not shown in the diagrams, aggregation implies the following: 1 on the diamond end, * (multiplicity) and arrow on the other end"
- "Aggregation is stronger than association, but only conceptually. It implies that this relation has stronger rules than a regular association."

UML'de aggregation, bütünü temsil eden A sınıfı tarafında içi boş bir elmasla gösterilir:

```text
A <>———— B          (Aggregation)
```

Yani A'nın bir örneği, B'nin birden çok örneğini öznitelik olarak içinde barındırır. Burada önemli olan, B'lerin küçük parçalar olarak bir araya gelip A'yı oluşturmasıdır. B başka yerlerde de kullanılabilir, ama A'nın oluşma biçimi B'lerin bir araya gelmesidir.

Elmas ucundaki `1` ve öbür uçtaki `*` çokluk (kardinalite) değerleri diyagramda yazılmasa bile vardır kabul edilir. Bazen "en az şu kadar" gibi değerler de yazılır.

### 2.2 Association'dan farkı

Association'da A ile B arasında bir ilişki vardır ve A nesnesi B nesnesinin bazı özelliklerini kullanır. A'nın aynı anda B, C ve D ile ayrı ayrı association ilişkisi olabilir. Aggregation'da ise A, B'lerden oluşur. Fark kavramsaldır: aggregation, parçanın bütüne eklenmesi için daha sıkı kurallar olduğunu ifade eder.

### 2.3 Otobüs hattı örneği

Hoca, bir şehir içi otobüs hattının güzergâhını örnek verdi. Hattın güzergâhında birçok durak vardır. Durakların da kendi özellikleri bulunur: hangi konumda ve hangi ilçede olduğu, bilgi ekranı olan akıllı bir durak mı yoksa sıradan bir durak mı olduğu gibi. Durakları tutan bir sınıf, hattı tutan ayrı bir sınıf düşünülebilir. Hat, temelde durakların bir araya gelmesiyle oluşan şeydir. Örneğin hattın 50 durağı varsa her durak farklı bir örnektir ve kendi değerleri vardır, ama hat bu durakların hepsinin bir araya gelmesinden oluşur.

Slayttaki diyagram (ekrandan, 00:15:00):

```text
Bus Route  <>———————>  Stop
           1       2..*
```

Slayttaki açıklamaya göre bir otobüs hattı en az iki duraktan oluşur ve hatta yeni durak eklemenin kuralları vardır.

Dikkat edilecek nokta şudur: bir durak birden fazla hat için kullanılabilir. Büyük bir duraktan pek çok farklı hat geçebilir. Durak yalnız tek bir hatta ait olmak zorunda değildir. Bu yüzden ilişki çok kuvvetli değildir, ama yine de bir parça-bütün ilişkisidir. İşte bu, aggregation'dır.

## 3. Composition

Composition, aggregation'a çok benzer ama onun daha kuvvetli halidir. UML'de yine elmasla gösterilir, ancak elmasın içi doludur.

Durak örneğinde birden fazla durak bir araya gelerek bir hattı oluşturuyordu, ama o duraklar başka hatlarda da kullanılabiliyordu. Composition'da durum böyle değildir: birden fazla nesne bir araya gelerek başka bir nesneyi oluşturuyorsa ve parçalar yalnız orada bulunabiliyor, başka hiçbir yerde bulunamıyorsa buna composition denir.

Hocanın örnekleri:

- **Futbol takımı ve oyuncular:** Takım oyunculardan oluşur. Bir oyuncu A takımında oynarken aynı anda B takımına kayıtlı olup orada oynayamaz. Sözleşmesi biter ve B takımına geçebilir, ama o zaman A takımıyla ilişkisi kesilir.
- **Üniversite ve öğrenciler:** Üniversite yalnız öğrencilerden oluşuyormuş gibi düşünülürse, bir yerde öğrenciyken başka bir üniversitede aynı anda öğrenci olunmaz. Başka bir üniversiteye geçen kişinin önceki kaydı silinir.

Özetle: parçalar bütünü oluştururken yalnız o bütüne ait olmak zorundaysa ilişki composition'dır. Parçalar bütünü oluşturuyor ama aynı parçalar başka bütünlerde de kullanılabiliyorsa ilişki aggregation'dır.

> **Hocanın vurgusu:** UML diyagramında aggregation ve composition için elmas işareti beklense de bazen association oku görülebilir. Bu durumda ilişkinin composition ya da aggregation olduğunu sizin çıkarmanız beklenir.

## 4. Bire-Çok İlişkilerin Gerçeklenmesi

Slayt (ekrandan, 00:20:00):

- "Implementation of 1..* association, aggregation and composition is similar."
- "In order to implement multiplicity, we must choose a data structure: Arrays, lists, stacks, queues, heaps, trees, graphs, etc."

Yani kodda bu üç ilişki aynı biçimde yazılır: bir sınıfın öznitelikleri arasında diğer sınıfın nesnelerini tutan bir dizi ya da liste bulunur ve bu yapı ilklendirilir. Karşı tarafta tek bir nesne varsa düz association yeterlidir; `n` tane nesne varsa uygun bir veri yapısı seçmek gerekir. Önceki derste `ArrayList` kullanılmıştı. Hoca listeler, yığınlar, kuyruklar, heap'ler, ağaçlar ve graflar gibi yapıların da Java kütüphanelerinde hazır bulunduğunu ve ders boyunca örneklerinin görüleceğini söyledi.

## 5. nyp04 Paketi: UML Diyagramı ve İlişkilerin Yorumu

### 5.1 Diyagram

Hoca kodu hazır çalıştırmak yerine boş bir projede baştan yazmayı seçti; büyük bir kodun içinden küçük parçaları yakalamak zor olduğu için adım adım gitmenin daha öğretici olduğunu söyledi. `nyp04` paketinde dört sınıf vardır: `Person`, `Car`, `Gallery` ve `MainProgram04` (ekrandan, 00:25:00).

```text
Person                                   Car
- name : String                          - plate : String
- car : Car                              - owner : Person
+ Person( name : String )     1    0..1  + Car( plateNo : String, Person )
+ getName( ) : String       <---------->  + getOwner( ) : Person
+ getCar( ) : Car                        + setOwner( Person )
+ setCar( Car )                          + getPlate( ) : String
+ introduceSelf( ) : String              + setPlate( ) : String
                                         + introduceSelf( ) : String
```

```text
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

Diyagramdaki ilişkiler:

| İlişki | Tür | Çokluk |
|---|---|---|
| `Person` — `Car` | çift yönlü association | `1` — `0..1` |
| `Gallery` → `Person` (galeri sahibi) | association | `1` — `1` |
| `Gallery` → `Car` | association | `1` — `*` |
| `MainProgram04` → `Gallery`, `Car` | dependency (kesikli ok) | — |

### 5.2 İlişkilerin yorumu

Kişi ile araba arasındaki ilişki önceki dersten bilinir: bir kişinin bir arabası olabilir ve kişinin özniteliklerinde ilişkili sınıfın bilgisi tutulur. Kişi ile galeri arasındaki ilişkide kişi galerinin sahibidir.

Galeri ile araba arasındaki ilişki daha ilginçtir. Galeri, taşıt satmak için kurulmuş bir işletmedir; araçlar bir araya gelerek galerinin envanterini oluşturur. O halde association'ın daha özelleşmiş bir hali söz konusu olabilir. Hangisi olduğu hukuki işleyişe bağlıdır:

- Bir araç A galerisinin envanterine kaydedildikten sonra aynı anda B galerisinde de satışa çıkarılabiliyorsa ilişki **aggregation** olur. Hoca bunun için "bir araba dört farklı galerinin envanterinde olabilir, hangisi önce satarsa kazancı o alır" gibi uydurma bir senaryo verdi.
- Envantere işlenen araç başka bir galeri üzerinden satılamıyorsa ilişki **composition** olur.

Hoca örnekte composition'ı esas aldı: araçların ruhsatı vardır ve bir araç hukuken tek bir kişiye (gerçek ya da tüzel) kayıtlıdır. Aynı plakalı, aynı motor numaralı bir aracı başka biri aynı anda satın alamaz. Araç galeriye satıldıysa sahibi galeridir; galeri onu başka bir galeriye satmadıkça diğer galeri onu satışa çıkaramaz. Diyagramda ilişkinin association olarak çizilmesi temelde doğrudur, ama ayrıntıya inildikçe duruma göre aggregation'a ya da composition'a kayabilir.

Diyagramda `cars` bir dizi (`Car[]`) olarak verilmiştir; derste önceki hafta görülen `ArrayList<Car>` kullanıldı. `Person` içinde `Car`, `Car` içinde `Person` özniteliği olduğu için hangisi önce yazılırsa yazılsın IDE "bu türü tanımıyorum" diye uyarır; öbür sınıf yazılınca uyarı kaybolur.

## 6. Person ve Car Sınıflarının Kodlanması

### 6.1 Proje kurulumu

Eclipse'te yeni bir proje (`nyp-ders4`) ve içinde `galeri` paketi oluşturuldu. `Person`, `Car`, `Gallery` sınıfları ve `main` metodu içeren `MainProgram` sınıfı eklendi (ekrandan, 00:30:00). Kurucular, getter ve setter'lar Eclipse'in `Source > Generate ...` menüsüyle otomatik üretildi; hoca sınavda bunların elle yazılacağını, derste yalnız zaman kazanmak için otomatik üretildiğini belirtti. Otomatik üretilen kurucudaki `super()` çağrısı silindi; bu konu kalıtımda ele alınacak.

### 6.2 Person sınıfı

Diyagrama göre `name` için yalnız getter vardır, `car` için hem getter hem setter vardır. Kurucu yalnız adı alır; araba başlangıçta verilmez. `introduceSelf()` parametre almaz ve `String` döndürür. Kişi adını söyler; üzerine kayıtlı bir araba varsa plakasını da söyler. Arabanın olup olmadığı `this.car != null` ile kontrol edilir (ekrandan, 00:35:00 ve 01:50:00):

```java
package galeri;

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
        String intro = "";
        intro = intro + "Benim adım " + this.name + ". ";
        if(this.car != null) {
            intro = intro + "Arabam da var. Plaka numarası: " + this.car.getPlate();
        }else {
            intro = intro + "Arabam yok.";
        }
        return intro;
    }
}
```

`getPlate()` henüz yazılmadığı için önce IDE hata gösterdi; `Car` sınıfında getter üretilince hata kendiliğinden kalktı. Noktadan sonraki boşluk, program çalıştırılınca çıktının sıkışık göründüğü fark edilip sonradan eklendi.

### 6.3 Car sınıfı

`Car` sınıfının iki özniteliği vardır: `plate` ve `owner`. Kurucu hem plakayı hem de sahibi alır. Bu yüzden sahibi olmadan bir araba oluşturulamaz ve `introduceSelf()` içinde sahibin `null` olup olmadığını kontrol etmeye gerek yoktur. Kişide `if` kontrolü yapıldı çünkü bir kişinin arabası olmayabilir; ama bir araba varsa mutlaka sahibi vardır. Bu çıkarım kurucunun yapısından yapılır.

<!-- BELİRSİZ: Car sınıfının kodu karelerde görünmedi. Aşağıdaki kod UML imzalarından, altyazıdaki anlatımdan ve konsol çıktısından (ekrandan, 01:50:00) kuruldu. -->

```java
package galeri;

public class Car {
    private String plate;
    private Person owner;

    public Car(String plate, Person owner) {
        this.plate = plate;
        this.owner = owner;
    }

    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }
    public Person getOwner() { return owner; }
    public void setOwner(Person owner) { this.owner = owner; }

    public String introduceSelf() {
        return "Benim ben bir arabayım. Plaka numaram: " + this.plate
                + ".Sahibimin ismi: " + owner.getName();
    }
}
```

## 7. Gallery Sınıfının Kodlanması

### 7.1 Öznitelikler ve kurucu

Dört öznitelik `private` olarak yazıldı: galerinin adı, araçları tutan `ArrayList`, araç sayısı ve galeri sahibi (ekrandan, 00:40:00 ve 00:45:00). Araç sayısı aslında `ArrayList`'in boyutuna eşittir ve oradan da alınabilir; ama diyagramda ayrı bir öznitelik olarak istendiği için yazıldı. Bu durumda her ekleme ve çıkarmada güncellenmesi gerekir.

Tek bir kurucu vardır ve galerinin adını ve sahibini alır: adı ya da sahibi olmayan bir galeri olamaz. Galeri yeni kurulduğunda üzerinde hiç araba yoktur, bu yüzden sayaç 0 yapılır. Getter ve setter yalnız galeri adı için vardır.

Listenin ilklendirilmesi başta unutuldu; `main` yazılırken fark edilip kurucuya eklendi (ekrandan, 01:30:00). Liste `new` ile ilklendirilmeden içine eleman eklenemez.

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

    public String getGalleryName() {
        return galleryName;
    }

    public void setGalleryName(String galleryName) {
        this.galleryName = galleryName;
    }
```

> **Ek bilgi (derste anlatılmadı):** İlklendirilmemiş bir referans alanı `null` değerini taşır. `cars` ilklendirilmeden `cars.add(...)` çağrılırsa program çalışma anında `NullPointerException` ile durur.

### 7.2 addCar: dönüş değerinin kontrolü

`addCar` bir `Car` alır ve `boolean` döndürür: araba listeye eklenebildi mi, eklenemedi mi. `ArrayList`'in `add` metodu da `boolean` döndürdüğü için ilk akla gelen `return cars.add(aCar);` yazmaktır. Ancak sayacın da artırılması gerekir. Hoca olası yanlışları tek tek tartıştı:

- Sayacı `add` çağrısından önce artırmak: ekleme `false` dönerse araba eklenmemiş ama sayaç artmış olur.
- Sayacı `return` satırının altına koymak: `return` her durumda metottan çıktığı için o satır hiç çalışmaz.

Doğrusu sonucu `if` ile kontrol etmektir (ekrandan, 00:50:00):

```java
    public boolean addCar(Car aCar) {
        if(cars.add(aCar)) {
            carCounts++;
            return true;
        }else {
            return false;
        }
    }
```

`else` yazmak zorunlu değildir; `if` bloğu `return` ile bittiği için ekleme başarısızsa akış zaten alt satıra düşer. Bu tasarım tercihidir.

> **Ders sonrası not:** Hoca eklemenin "liste dolduğu için" `false` dönebileceğinden söz etti. `ArrayList.add` gerektiğinde kapasitesini kendiliğinden büyütür ve Java belgelerine göre her zaman `true` döndürür; `false` dönüşü kümeler (`Set`) gibi eleman reddedebilen koleksiyonlarda anlamlıdır. Bu yüzden dönüş değerini kontrol etmek yine de iyi bir alışkanlıktır, ama `ArrayList` için `else` dalı büyük olasılıkla hiç çalışmaz.

### 7.3 searchCar: iki aşırı yüklenmiş sürüm

İki arama metodu vardır. Biri araba nesnesiyle arar ve `boolean` döndürür; öbürü plakayla arar ve `Car` döndürür.

Nesneyle aramada listenin her elemanını gezip eşitlik kontrolü yapmak mantıklıdır, ama liste bunun için hazır bir metot sunar. IDE'de `cars.` yazıldığında çıkan öneriler arasında `contains` vardır. Açıklaması: "Returns true if this list contains the specified element. More formally, returns true if and only if this list contains at least one element e such that ..." Buradaki "at least one" ifadesi, aynı arabanın listeye birden fazla kez eklenebildiğini gösterir.

```java
    public boolean searchCar(Car aCar) {
        return cars.contains(aCar);
    }
```

**Soru:** Arama metodunu çağıracağımız yerde doğrudan listenin metodunu çağırsak olmaz mı? **Cevap:** Liste galerinin `private` alanıdır; dışarıdan doğrudan erişilemez. Sınıfın `public` `searchCar` metodu üzerinden aramak daha doğrudur. Dışarıdan erişmek imkânsız değildir ama daha zahmetlidir.

Plakayla aramada liste kendisi böyle bir metot sunmaz, bu yüzden liste gezilir. Hoca, gerçek sistemlerde (örneğin on milyon araç varken) her elemanla tek tek metin karşılaştırması yapmanın maliyetli olduğunu, verinin baştan iyi tasarlanması ve iyi arama algoritmaları kullanılması gerektiğini belirtti. Burada basit doğrusal arama yapıldı.

For-each döngüsü listenin ilk elemanını alır, gövdeyi çalıştırır; sonra ikinci elemanı alır, ve bu böyle devam eder. Döngü ya bütün elemanlar bitince ya da arada bir `return` ile çıkılınca sona erer. Plakalar `String` olduğu için `==` yerine `equals` ile karşılaştırılır. Liste sonuna kadar gezilip araba bulunamazsa nesne döndüren bir metot olarak "hiçbir şey bulunamadı" anlamında `null` döndürülür (ekrandan, 00:55:00):

```java
    public Car searchCar(String plaka) {
        for (Car car : this.cars) {
            if(car.getPlate().equals(plaka))
                return car;
        }
        return null;
    }
```

> **Hocanın vurgusu:** `contains`, `equals` gibi metotların açıklamalarını IDE'de okuyun; neyi karşılaştırdıklarını ve ne döndürdüklerini bilerek kullanın. Metotlarınıza da işlevini anlatan isimler verin.

### 7.4 removeCar

`removeCar` plakayı alır, arabayı galerinin listesinden çıkarır ve çıkardığı arabayı döndürür. Bu henüz satış değildir; yalnız listeden çıkarmadır. Plakayla arandığı için yine liste gezilir. `ArrayList`'in `remove` metodu indeks alan sürümüyle kullanıldı; arabanın indeksi `indexOf` ile bulundu. Bir öğrenci de "`indexOf` olabilir mi?" diye önerdi. Araba listeden çıkınca sayaç azaltılır; bir `if` içinde birden fazla işlem yapılacağı için süslü parantezler eklendi (ekrandan, 01:20:00):

```java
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
```

> **Ek bilgi (derste anlatılmadı):** `ArrayList`'in `remove(Object o)` sürümü de vardır; `cars.remove(car)` yazmak indeks bulmadan aynı elemanı siler. Ayrıca for-each döngüsü sürerken listeden eleman silmek genelde `ConcurrentModificationException` riskini taşır; burada silmenin hemen ardından `return` ile döngüden çıkıldığı için sorun oluşmaz.

### 7.5 sellCar

`sellCar` plakayı ve yeni sahibi alır, `boolean` döndürür. Hoca olayı şöyle kurguladı: araba nesnesi oluşturulmuş ve galerinin listesine kaydedilmiştir. Listeden çıkarılsa da nesne var olmaya devam eder, yalnız artık o galeride değildir. Satışta iki şey değişir: arabanın sahibi değişir ve galerinin listesinden bir eleman çıktığı için araç sayısı azalır.

Önce araba, daha önce yazılan plakayla arama metoduyla bulunur. Sonuç `null` ise öyle bir araba yoktur ve `false` döndürülür; `main` tarafında bu sonuca göre "satmak istediğiniz araç sistemde yok" gibi bir uyarı verilebilir. Araba bulunduysa listeden çıkarılır ve sahibi yeni sahip yapılır (ekrandan, 01:25:00):

```java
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
```

Çıkarma için kendi yazdığımız `removeCar` çağrıldı. Sayaç `removeCar` içinde zaten azaldığı için burada ikinci kez azaltılmaz. Hoca bu tercihin verimli olmadığını da belirtti: araba nesnesi elde olduğu halde `removeCar(plaka)` listeyi plaka için yeniden tarar. Nesne biliniyorsa doğrudan listeden silmek daha az iş yükü getirir; burada kendi yazılan metodu kullanmayı göstermek için bu yol seçildi.

Hoca burada bir soru da sordu: arabayı listeden alıp `yeniCar` adlı bir değişkene atarsam ve onun sahibini değiştirirsem, listedeki nesnenin sahibi gerçekten değişir mi? Bu, `main` içinde denenecek bir soru olarak bırakıldı; `addCar` içindeki iki alternatif satır (bkz. 8.3) aynı soruya dolaylı olarak cevap verir.

> **Ek bilgi (derste anlatılmadı):** Java'da nesne türünden değişkenler nesnenin kendisini değil, ona bir referansı tutar. `searchCar` listedeki nesnenin referansını döndürür; `yeniCar.setOwner(...)` aynı nesneyi değiştirdiği için değişiklik listeden de, o nesneyi gösteren her yerden de görülür.

### 7.6 introduceSelf

Galeri kendini tanıtırken toplam araç sayısını ve araçların plakalarını söyler. Plakalar for-each döngüsüyle tek tek metne eklenir; sınıf içinde `this.cars` ile `cars` aynı şeydir, `this` yalnız okunabilirlik için yazıldı (ekrandan, 01:25:00):

```java
    public String introduceSelf() {
        String intro = "";
        intro = intro + "Benim ben bir galeriyim. Galerimde toplam " + carCounts + " tane araba satışa hazır. ";
        intro = intro + "Galeride bulunan araçların plakaları:\n";
        for (Car car : this.cars) {
            intro = intro + car.getPlate() + "\n";
        }
        return intro;
    }
}
```

<!-- BELİRSİZ: Bu metodun son hali karede tam görünmedi (ekranda ikinci satır yazılırken kesiliyor). Döngü gövdesi ve satır sonu karakterleri altyazıdaki anlatımdan kuruldu; hoca önce bir satırı yanlışlıkla atama ile yazıp sonra "intro = intro + ..." biçimine düzeltti ve alt satıra geçmesi için satır sonu ekledi. -->

## 8. Ana Program ve Çift Yönlü İlişkinin Tutarlılık Sorunu

### 8.1 Nesnelerin oluşturulması

`main` içinde dört kişi, birkaç araba ve bir galeri oluşturuldu. Kişilerden biri galeri sahibi olacak, diğerlerinin üzerine araba kaydedilecekti. Plakalar `34TYU1243`, `16YUR1243`, `35TYU1243`, `06TYU1243`, `41TYU1243`, `77TYU1243` gibi farklı illerin plaka kodlarıyla verildi; galeri `new Gallery("Super Galeri", kisi3)` ile oluşturuldu ve bazı arabalar `addCar` ile galeriye eklendi (ekrandan, 01:40:00). Aşağıda kişi adları genel adlarla değiştirilmiştir.

Hiç arabası olmayan dördüncü kişi kendini tanıttığında çıktı "Benim adım Kişi D. Arabam yok." biçimindedir. Hoca burada çıktı üslubuna dikkat çekti.

> **Hocanın vurgusu:** Kullanıcının okuyacağı çıktılar Türkçe yazım ve noktalama kurallarına uygun, devrik olmayan ve teknik terimlerden uzak cümlelerle yazılmalıdır. Programı kullanacak kişi bir galeri sahibidir; "kurucu çağrılmadığı için bu metot çağrılamıyor" gibi bir mesaj ona gösterilmez, bu tür mesajlar yalnız programcının hata ayıklaması içindir.

### 8.2 Birinci sorun: kurucu kişiye arabayı atamıyor

Birinci kişinin iki arabası olduğu halde kendini tanıtınca "Arabam yok." dediği görüldü (ekrandan, 01:40:00). Sebep: `Car` kurucusu sahibi alıp kendi `owner` alanına yazıyor, ama kişinin `setCar` metodu çağrılmadığı için kişi tarafında arabanın bilgisi yok. Önceki derste söylendiği gibi association çift yönlü olunca işler karmaşıklaşır ve bu karmaşıklığı programcının kontrol etmesi gerekir.

Hoca önce `main` içinde `kisi1.setCar(araba1);` satırını ekledi. Bu çalışır, ama her araba için ayrı ayrı yazmak gerekir ve çift yönlü ilişkilerde gözden kaçmaya çok müsaittir. Bu işin kurucunun içinde yapılması daha mantıklıdır; önceki haftanın slaytlarında bununla ilgili örnekler vardır. Kurucuda `this` ile arabayı sahibine atama ödev olarak bırakıldı (bkz. Örnek Sorular).

UML'e bakılınca bir kişinin `0..1` arabası olabildiği, yani en fazla bir arabası olabileceği görüldü. Kişi başına iki araba atanması mantık hatasıydı; kod her kişiye bir araba düşecek şekilde düzeltildi (ekrandan, 01:45:00):

```java
        Car araba1 = new Car("34TYU1243", kisi1);
        kisi1.setCar(araba1);
        Car araba3 = new Car("35TYU1243", kisi2);
        kisi2.setCar(araba3);
        Car araba5 = new Car("41TYU1243", kisi3);
        kisi3.setCar(araba5);
```

> **Hocanın vurgusu:** `setCar` yalnız atama yapıp geçmemeli. Kişinin zaten bir arabası olup olmadığı `getCar()` ile kontrol edilmeli; varsa "bu kişinin arabası var, eklenemiyor" diye uyarı verilmeli ya da metot `void` yerine `boolean` döndürmelidir.

### 8.3 Galeriye eklenen arabanın sahibi

Hoca mantıksal bir tasarım sorusu açtı. Galeri devlet açısından tüzel kişiliği olan bir işletmedir. Galeri sahibinin kendi arabası ile galeride satılacak arabalar normalde farklı şeylerdir. Bir araba galeriye eklendiğinde arabanın sahibi artık galeri olmalıdır. Arabayı oluştururken sahibini boş bırakamadığımız için iki yol vardır: "galeri" adında bir kişi oluşturup arabayı onun üzerine kaydetmek ya da `addCar` çağrılınca arabanın sahibini galeri sahibi yapmak. İkincisi seçildi; UML bunu doğrudan söylemese de hoca kendi yorumunu kodladı.

Sahibi `add` çağrısından önce değiştirmek sorunludur: ekleme başarısız olursa araba galeriye girmemiş ama sahibi değişmiş olur. Bu yüzden sahip, ekleme başarılı olduktan sonra, `if` bloğunun içinde güncellendi. Arabanın listedeki indeksi `indexOf` ile bulundu ve o indeksteki arabanın sahibi değiştirildi. Bir öğrenci, `indexOf` içine yanlış değişkenin yazıldığını fark etti ve düzeltildi. Hoca ayrıca aynı işi `aCar.setOwner(galleryOwner);` satırının da yaptığını gösterip ikisini de denemeyi önerdi (ekrandan, 01:35:00):

```java
    public boolean addCar(Car aCar) {
        if(cars.add(aCar)) {
            cars.get(cars.indexOf(aCar)).setOwner(galleryOwner);
            // alternatif: aCar.setOwner(galleryOwner);
            carCounts++;
            return true;
        }else {
            return false;
        }
    }
```

### 8.4 İkinci sorun: eski sahip hâlâ arabası olduğunu sanıyor

Galeri oluşturulup arabalar eklendikten sonra birinci kişi kendini galeriye eklemeden önce ve sonra iki kez tanıttı. İki çıktı da aynıdır (ekrandan, 01:45:00):

```text
Benim adım Kişi A. Arabam da var. Plaka numarası: 34TYU1243
Benim adım Kişi A. Arabam da var. Plaka numarası: 34TYU1243
```

Hoca sınıfa "burada bir problem var mı?" diye sordu; cevap gelmeyince sorunu kendisi açıkladı. Araba galeriye eklenince `addCar` arabanın sahibini galeri sahibi yaptı. Yani kişinin bu noktada artık arabası olmaması gerekir. Arabanın kendini tanıtması bunu doğrular: araba sahibinin artık galeri sahibi olduğunu söyler (ekrandan, 01:50:00; hoca bu sırada galeri sahibini dördüncü kişi yapmıştı):

```text
Benim ben bir arabayım. Plaka numaram: 35TYU1243.Sahibimin ismi: Kişi D
```

Aynı satır, araba galeriye eklenmeden önce çalıştırılınca eski sahibin adını verir. Sonuç olarak `Car.owner` güncellendi ama eski sahibin `Person.car` alanı güncellenmedi; nesneler tutarsız durumdadır. Bir düzeltme yapıldı, bir tane daha yapılmalıdır.

**Soru:** `aCar` üzerinden eski sahibine ulaşıp onun arabasına `null` atayabilir miyiz? Galeriye verdiğimize göre artık sahibinin arabası olmaması gerekir. **Cevap:** Evet, yapılması gereken budur. Hoca eklenecek satırın çok basit olduğunu söyleyip yazmayı öğrencilere bıraktı (bkz. Örnek Sorular).

Galeri kendini tanıttığında toplam araç sayısını ve plakaları listeler. Önce iki araba ekliydi; üçüncü araba da eklenince galeri üç arabası olduğunu söyledi.

## 9. null Değeri Üzerine Bir Soru

**Soru:** Setter metoduna değer olarak `null` verebilir miyim? Örneğin `setCar(null)` yazsam kabul eder mi? **Cevap:** Set etmek için kullanılan bir değer değildir; "set etme" kavramıyla doğrudan örtüşmez. Ama amaç bir kişinin üzerindeki arabayı kaldırmaksa ve sınıfta ayrı bir kaldırma metodu yoksa `setCar(null)` çağrısı yapılabilir; denemek gerekir. `null` tipsiz bir değerdir ve her nesne referansına atanabilir. İlklendirilmemiş nesne alanları zaten `null` değerindedir. `null` bir referans üzerinden işlem yapılırsa karşınıza `NullPointerException` çıkar.

Hoca bu noktada, örneğin listeyi ilklendiren satır olmasaydı nasıl bir hata alınacağını denemeyi önerdi.

> **Hocanın vurgusu:** Kodu yazarken hata çıkınca düzeltiyorum, ama siz de bu işlere kafa yorun. Satırları silip ne olduğunu deneyin. Yazmadan, pratik yapmadan anlaşılabilecek şeyler değil.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:24:47): `Gallery` ile `Car` arasındaki ilişki diyagramda association olarak çizilmiştir. Bu ilişki aggregation mı, composition mı olmalıdır?

> **Çözüm (derste verildi):** Probleme bağlıdır. Bir araç aynı anda birden çok galerinin envanterinde satışa konabiliyorsa aggregation, konamıyorsa composition'dır. Aracın hukuken tek bir sahibi olduğu ve galeriye satılan aracı başka bir galerinin satışa çıkaramayacağı varsayımıyla derste composition'a yakın bir ilişki kabul edildi.

**Soru 2** (derste sözlü, 00:44:09): `addCar` içinde araç sayacını nerede artırmalıyız? `return cars.add(aCar);` satırından önce ya da sonra artırmanın sorunu nedir?

> **Çözüm (derste verildi):** Önce artırılırsa ekleme başarısız olduğunda sayaç yanlış kalır. `return` satırından sonra yazılan kod hiç çalışmaz. Doğrusu `if (cars.add(aCar)) { carCounts++; return true; } else { return false; }` biçimidir.

**Soru 3** (derste sözlü, ödev olarak bırakıldı, 01:40:40): Araba oluşturulurken sahibi verildiğinde kişinin `car` alanı da kendiliğinden dolsun. Bunu `Car` kurucusunda nasıl yaparsınız?

> **Çözüm (derste verilmedi):** Kurucuda sahibin setter'ı `this` ile çağrılır. Böylece `main` içinde ayrıca `kisi1.setCar(araba1)` yazmak gerekmez. Ajan tarafından `java` ile denendi; arabası kurucuda verilen kişi "Arabam da var. Plaka numarası: ..." der.
>
> ```java
> public Car(String plate, Person owner) {
>     this.plate = plate;
>     this.owner = owner;
>     owner.setCar(this);
> }
> ```

**Soru 4** (derste sözlü, 01:43:38 ve 01:46:39): Araba galeriye eklendikten sonra eski sahibi hâlâ "Arabam da var" diyor. Sorun nedir ve `addCar` içine hangi satır eklenmelidir?

> **Çözüm (derste verilmedi):** Sorun, `Car.owner` güncellenirken eski sahibin `Person.car` alanının güncellenmemesidir. Sahip değiştirilmeden önce eski sahibin arabası `null` yapılır. Ajan tarafından `java` ile denendi; eklemeden sonra eski sahip "Arabam yok." der.
>
> ```java
> if(cars.add(aCar)) {
>     if (aCar.getOwner() != null) aCar.getOwner().setCar(null);
>     aCar.setOwner(galleryOwner);
>     carCounts++;
>     return true;
> }
> ```

**Soru 5** (derste sözlü, 01:42:14): UML'e göre bir kişinin en fazla bir arabası olabilir. `setCar` bu kuralı nasıl korumalıdır?

> **Çözüm (derste kısmen verildi):** Hoca, `getCar()` ile kişinin mevcut arabası kontrol edilip varsa uyarı verilmesini ya da metodun `boolean` döndürmesini önerdi; kodu yazmadı. Örneğin `public boolean setCar(Car car) { if (car != null && this.car != null) return false; this.car = car; return true; }` biçiminde yazılabilir (derste verilmedi). `car != null` koşulu, Soru 4'teki `setCar(null)` ile arabayı kaldırma çağrısının reddedilmemesi içindir.

## Dersin Toparlaması

Bu derste nesneler arası ilişkilerin son iki türü olan aggregation ve composition işlendi. İkisi de parça-bütün ilişkisidir ve association'ın özel halleridir. Aggregation'da parça başka bütünlerde de kullanılabilir (otobüs hattı ve durak), composition'da parça yalnız tek bir bütüne aittir (takım ve oyuncu). UML'de sırasıyla içi boş ve içi dolu elmasla gösterilirler, ama diyagramda düz association olarak çizildiklerinde türlerini problem alanından çıkarmak gerekir. Kodda üçü de aynı biçimde, bir liste ya da dizi alanıyla gerçeklenir.

Ardından `Person`, `Car` ve `Gallery` sınıfları Eclipse'te baştan yazıldı. `ArrayList`'in `add`, `contains`, `indexOf`, `get` ve `remove` metotları ile for-each döngüsü kullanıldı; dönüş değerlerini kontrol etmenin ve sayaçları doğru yerde güncellemenin önemi görüldü. `main` üzerinde yapılan denemeler, çift yönlü association'da bir tarafı güncelleyip öbürünü unutmanın tutarsız nesne durumları ürettiğini gösterdi; bu tutarlılığı sağlamak programcının sorumluluğundadır. Sonraki derste ilişkilerin sonuncusu olan kalıtım ile devam edilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
