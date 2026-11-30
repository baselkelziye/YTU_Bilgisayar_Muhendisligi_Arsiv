# Ders 3 Genişletilmiş Notu: main Metodu, İlk Sınıf ve this, Sıralı Diyagram, Kurucular, İlkel Türler ve Sarmalayıcılar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kontrol Akışının Başlangıcı: main Metodu
- 2. Konsola Yazdırma
- 3. İlk Sınıfın Tasarımı: Car Sınıf Diyagramı
- 4. Car Sınıfının Kodlanması ve this İşaretçisi
- 5. Sınıfı Test Etmek ve Kodun Varyasyonları
- 6. Sınıf Diyagramı ile Kodun Eşlenmesi, Girinti ve Adlandırma
- 7. main Metodunun Sıralı Diyagramı
- 8. Car Sınıfının İkinci Sürümü: Plaka ve Şasi Numarası
- 9. Birden Çok Kurucu: Derleme Hatası ve Bug
- 10. final Üye Alanlar ve Aynı Türden Parametreler
- 11. İlkel Türler ve Sarmalayıcılar
- 12. İlkellerle İşlemler ve Math Sınıfı
- 13. Integer Sınıfının Metotları
- 14. String Sınıfının Metotları
- Örnek Sorular

## 1. Kontrol Akışının Başlangıcı: main Metodu

Ders, önceki derste başlanan kontrol akışı konusunun ayrıntılarıyla açıldı. Programlamaya ilk başlandığından beri bilinen tanıma göre kontrol akışı, komutların yürütülme sırasıdır. Nesneye yönelik programlamada ise kontrol akışı nesneler arasında gönderilen mesajlardan oluşur. Bir mesaj, bir nesnenin başka bir nesnenin metodunu çağırması demektir. Yine de bir kodun çalışabilmesi için sabit bir başlangıç noktası gerekir. Bu nokta `main` metodudur.

Slayttaki bilgi şöyledir (ekrandan, 00:15:00):

- Programın kontrol akışının bir başlangıç noktası olmalıdır. Bu nokta, programcının belirlediği bir sınıf içindeki `main` adlı statik metottur: `public static void main(String[ ] args)`.
- `args` dizisi programa komut satırından başlangıç parametreleri aktarmak için kullanılır.
- `static` olması zorunludur, çünkü kontrol akışının başında hiç nesne oluşturulmamıştır.
- `main` metodunun görevi ilk nesneleri oluşturmak ve programın yürütülmesini başlatmaktır. Nesneye yönelik bir program nesneler arasında gönderilen mesajlardan oluşur.
- Bir sınıfta `main` metodunun bulunması, bu metodun her zaman kullanılacağı anlamına gelmez.
- Terim: blok/gövde, birden çok komut içeren kod parçasıdır ve süslü parantezler `{ }` arasında gösterilir.

İmzadaki her kelimenin bir anlamı vardır:

- **`public`:** Metot dışarıdan serbestçe çalıştırılabilir.
- **`static`:** Hoca bunun `main` metodunun asıl önemli özelliği olduğunu söyledi. Bir program nesneler arasındaki metot çağrılarından oluşur, ama kodun başında hiç nesne yoktur. Hoca durumu "yumurta mı tavuktan, tavuk mu yumurtadan çıkar" sorusuna benzetti. Statik metotlar bir sınıfın bütün örnekleri arasında ortak bir metot gibi kullanılabildiği için, bir statik metodu çağırmak için nesne gerekmez. `main` statik olduğu için başta hiç nesne oluşturmadan çağrılabilir.
- **`void`:** C dilindeki kardeşinin aksine, programın nasıl sonlandığını anlatan bir dönüş kodu döndürmez. Java'da bunun için başka yollar vardır: bir şey ters giderse istisna (exception) oluşturulabilir, hata bloğu yazılabilir. İstisnalar dersin ilerleyen haftalarında işlenecek.
- **`main`:** Ad, C dilinden gelen gelenekle aynıdır.
- **`String[] args`:** Komut satırından `main` metoduna aktarılan başlangıç parametreleridir. Örneğin JDK kurulumunu sınamak için `java` çalıştırılabilir dosyası `-version` parametresiyle çağrılmıştı; Java bir şey derlemedi, `-version` parametresini gördü ve kurulum bilgisini verdi. Derste bu parametrelere dayanılmayacak; girdi kullanıcıdan, daha sonra da dosyalardan alınacak.

## 2. Konsola Yazdırma

Bir şey yazdırmak için `System.out.print` ya da `System.out.println` metotları kullanılır. `System` büyük harfle başladığı için bir sınıftır. `out` bu sınıfın statik bir üyesidir; bu yüzden doğrudan sınıf adı üzerinden, statik yolla erişilir. `out` üyesinin `print` adlı bir metodu vardır; her türden parametre alır ve konsola yazar.

`+` operatörü dizgi birleştirme için de kullanılır. Bu aşırı yüklenmiş (overloaded) bir operatördür: iki işleneni de sayısalsa sayısal toplama yapar, işlenenlerden biri `String` ise dizgi birleştirme yapar. `print` ile `println` arasındaki fark, `println`'in parametrelerin sonuna satır sonu karakteri eklemesidir.

## 3. İlk Sınıfın Tasarımı: Car Sınıf Diyagramı

Bundan sonra ilk sınıf bütün ayrıntılarıyla tasarlandı, kodlandı ve bu türden bir nesne oluşturulup tanıtım metodu çağrılarak test edildi. Kod sıfırdan yazıldı. Bir öğrenci sohbetten kodu kendilerinin de yazması gerekip gerekmediğini sordu; hoca isteyenin paralel olarak yazabileceğini, sıkılan öne geçebileceğini, isteyenin de yavaş gidip soru sorabileceğini söyledi.

Tasarım Violet UML Editor ile yapıldı (ekrandan, 00:25:00). Yeni bir sınıf diyagramına bir sınıf konur ve özellikler penceresinde adı, üye alanları ve metotları girilir.

- **Sınıf adı:** Sınıf bir arabayı temsil edeceği için adı `Car`'dır.
- **Benzersiz tanımlayıcı:** Her sınıfın en az bir benzersiz tanımlayıcı üyesi olmalıdır. Üye alanlar veri gizleme ilkesine uymak için private olmalıdır. UML'de eksi işareti private demektir. Üye alanın adı `plate`, türü `String`'dir: `- plate : String`. Plaka benzersiz tanımlayıcıdır, başka üye alan gerekmez.
- **Kurucu:** Sınıfta benzersiz tanımlayıcı olduğu için her araba bir plakayla oluşturulmalıdır. Bunu zorlamanın doğru yolu, benzersiz tanımlayıcıyı parametre alan, varsayılan olmayan bir kurucudur. Kurucunun adı sınıf adıyla aynıdır: `+ Car( plateNr : String )`.
- **Getter:** Plakanın değerini öğrenmek için `getPlate` adlı bir get metodu gerekir. Adlandırma kuralı: `get` kelimesi ve üye adı, her yeni kelime büyük harfle. Get metodunun parametresi yoktur, çünkü her araba nesnesi kendi plakasını bilir. Dönüş türü, metot parantezinden sonra iki nokta ile yazılır: `+ getPlate( ) : String`.
- **Setter:** Bir araba başka bir sahibe satıldığında yeni sahip plakayı değiştirmek isteyebilir. Set metodu plakanın yeni değerini parametre alır: `+ setPlate( String )`.
- **Tanıtım metodu:** Sınıfı test etmek için nesne hakkında bilgi yazdıran bir tanıtım metodu eklenir: `+ introduceSelf( )`. Parametre almaz, bir şey döndürmez.
- **main metodu:** Hoca önce unuttuğu `main` metodunu da ekledi: `+ main( String[] )`.

Metotlar nesnenin iç ayrıntılarıyla ilgili olmadığı ve kullanılmaları istendiği için public yapılır; UML'de artı işaretiyle gösterilir.

Sınıf diyagramının son hali (ekrandan, 00:35:00):

```text
+-------------------------------+
|              Car              |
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

### 3.1 UML'de parametre adını yazmamak

`main` metodunda parametre adı yazılmadı, yalnız `String[]` yazıldı. Bu bir kısaltmadır: `args` adını vermek zorunlu değildir, yeter ki parametre türü `String` dizisi olsun. Bu kısaltma, belirsizlik yaratmadığı sürece başka metotlarda da kullanılabilir. Örneğin `setPlate` bir setter olduğu ve parametresi yeni plaka bilgisini taşıyacağı için parametre adı belirsizlik yaratmadan silinebilir. Kurucuda ise tek parametre olsa ve büyük olasılıkla o üyeyi ilklemek için kullanılacak olsa da hoca daha açık olmak için adı yazmayı tercih etti.

Violet UML Editor'de yakınlaştırma olmadığı için hoca kodu göstermek üzere yakınlaştırabildiği PowerPoint slaytlarını kullandı.

## 4. Car Sınıfının Kodlanması ve this İşaretçisi

Kodlamaya `public class Car` ile başlanır, sonra üye alan eklenir: `private String plate;`. Kodda sıra önce erişim kuralı, sonra tür, sonra addır. UML'de sıra farklıdır: önce erişim kuralı, sonra ad, sonra tür. Hoca bunun Pascal gösterimine benzediğini ve UML gösterimi standartlaştırılırken yıllar önce yapılmış bir tercih olduğunu söyledi. Bu yüzden UML'de bir sıra, kodda başka bir sıra kullanılır.

**Kurucu.** `public Car(String plateNr)` gövdesinde yalnız bir atama yapılır: `plate = plateNr;`. Yani parametre alınıp üye alana atanır. Eclipse'te üye alan mavi, parametre düz siyah renkte gösterildiği için hangisinin hangisi olduğu renkten de anlaşılır. Kurucuların dönüş türü yoktur, `void` bile yazılmaz.

**Getter.** `getPlate` metodu `String` türündeki plaka alanını döndüreceği için dönüş türü `String`'dir ve kodda dönüş türü metot adından önce yazılır: `public String getPlate() { return plate; }`.

**Setter.** Bir set metodu bir şey döndürmez, bu yüzden `void` işaretlenir. `void` "hiçbir şey" demektir. Kurucularda `void` yazılmaz, ama bir şey döndürmeyen diğer metotlarda yazılır.

### 4.1 Etkisiz atama uyarısı

Hoca setter'ın parametre adını bilerek üye alanla aynı koydu ve `plate = plate;` yazdı. Eclipse bir uyarı verdi: "The assignment to variable plate has no effect". Hoca öğrencilerden bunun nedenini bir dakika düşünmelerini istedi.

Açıklama şudur: Bilgisayarların zekâsı yoktur, yazılıma zekâyı kodumuz verir. Yazılım, bir şey belleğe açıkça saklanmadıkça unutkandır. Üye alanın adı `plate`, metot parametresinin adı da `plate`'tir. Derleyici bu parametre adını en son gördüğü için, `plate` yazıldığında parametrenin kastedildiğini düşünür. Bu yüzden atama, parametrenin değerini yine parametreye atar ve gerçekten hiçbir etkisi olmaz. Üye alan hiç değişmez. Eclipse'in vurgulama özelliği de bunu gösterir: herhangi bir `plate`'e tıklandığında eşittirin iki yanındaki `plate` de parametre olarak vurgulanır.

### 4.2 this işaretçisi

Atamanın sol tarafındaki `plate`'in üye alan, sağ tarafındakinin parametre olduğunu ayırt etmek gerekir. Parametre için ek bir şey yapmaya gerek yoktur. Soldakinin üye alan olduğunu belirtmek için `this` adlı özel işaretçi, ayrılmış bir anahtar kelime kullanılır. `nesneReferansı.üye` gösterimiyle `this.plate` yazılır (ekrandan, 00:35:00):

```java
public void setPlate( String plate ) {
    this.plate = plate;
}
```

`this`, metodu çağrılan nesneyi temsil eder. Bir nesnenin kodunda, bir metotta `this` yazıldığında bu işaretçi, metodu çağrılan nesneyi gösterir. Yani hangi nesnenin `setPlate` metodu çağrılmışsa o nesnenin `plate` üye alanına, parametre olarak gelen `plate` değeri atanır. Eclipse'te `this` de `package`, `public`, `class`, `private`, `return`, `void` gibi diğer ayrılmış kelimeler gibi koyu mor ve kalın yazılır; `this.plate`'in `plate` kısmı ise üye alan gibi mavidir.

**Soru:** (Sohbetten) Bu kısım tam anlaşılmadı. **Cevap:** Hoca anlatımı Türkçe tekrarladı. Aynı sonucu kurucudaki gibi parametreye farklı bir ad (`plateNr`) vererek de elde edebilirdi; ama `this` işaretçisini öğretmek için parametre adını bilerek üye alan adıyla aynı koydu. `this` özel bir işaretçidir ve metodu çağrılan nesne anlamına gelir.

> **Hocanın vurgusu:** Bu konular çok temel ve en önemli konulardandır. En ufak bir şüphe varsa sorulmalıdır.

## 5. Sınıfı Test Etmek ve Kodun Varyasyonları

### 5.1 introduceSelf ve main

Tanıtım metodu arabanın plakasını `System.out.println` ile yazar. Sonra sınıfı test etmek için `main` metodu eklenir; bu metotta bir `Car` nesnesi tanımlanıp oluşturulur ve `introduceSelf` metodu çağrılır. Java dizilerde köşeli parantezlerin dizi adından önce ya da sonra yazılmasına izin verir: C'deki alışılmış `String args[]` gösterimi de, `String[] args` gösterimi de geçerlidir.

Önce yalnız `Car aCar;` tanımlanıp `aCar.introduceSelf();` çağrılmaya çalışıldığında Eclipse "The local variable aCar may not have been initialized" hatası verir. Hoca, `aCar`'ın bir değişken değil bir nesne olduğunu, ama gerçekten ilklenmediğini söyledi. Nesneyi kullanmadan önce kurucusunu çağırarak ilklemek gerekir. Plaka elle kodun içine yazılır (ekrandan, 00:45:00):

```java
public void introduceSelf( ) {
    System.out.println("My license plate is: " + plate);
}
public static void main(String[] args) {
    Car aCar;
    aCar = new Car("34 RA 440");
    aCar.introduceSelf();
}
```

Çıktı (ekrandan, 00:45:00):

```text
My license plate is: 34 RA 440
```

### 5.2 Küçük değişiklikler

Hoca aynı kod üzerinde birkaç varyasyon gösterdi:

- Nesne tek satırda tanımlanıp ilklenebilir: `Car aCar = new Car("34 RA 440");`.
- `introduceSelf` içinde plakaya dört yolla erişilebilir ve hepsi aynı sonucu verir: `plate`, `this.plate`, `getPlate()`, `this.getPlate()`.
- Aynı türden başka nesneler de oluşturulabilir. İkinci bir araba oluşturulup plakası `setPlate` ile değiştirilir, sonra tanıtılır.

Bu değişikliklerden sonraki kod ve çıktısı (ekrandan, 00:55:00 ve 01:25:00):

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

```text
My license plate is: 34 RA 440
My license plate is: 35 IZ 35
```

Kod ajan tarafından da çalıştırıldı ve aynı çıktıyı verdi. Beklendiği gibi ikinci araba güncellenmiş plakasıyla tanıtılır.

## 6. Sınıf Diyagramı ile Kodun Eşlenmesi, Girinti ve Adlandırma

> **Hocanın vurgusu:** Bir UML sınıf diyagramını koda ve kodu UML sınıf diyagramına dönüştürebilmek gerekir. İki yönlü dönüşüm yapılabilmelidir.

Hoca diyagram ile kodu çizerek eşleştirdi (ekrandan, 00:45:00): sınıf adı `Car` ile `public class Car`; `-` ile `private`; `plate` adı ile `plate`; `String` türü ile `String`. UML'deki iki noktanın Java'da bir karşılığı yoktur. Kurucu public'tir, adı sınıf adıyla aynıdır ve parametresi `plateNr : String` biçiminde yazılmıştır. Geri kalan metotlar da aynı şekilde metot tanımlarından koda aktarılır.

Gelenek olarak sınıf diyagramında önce üye alanlar, sonra metotlar yazılır. İstenirse sıra değiştirilebilir. Java kodunda da üye alan ve metot tanımlarının sırası C dilindeki kadar katı değildir; üye alan sınıf gövdesinin son satırına bile yazılabilir. Ama üye alanlar sınıfın iç işleyişiyle yakından ilgili olduğu ve private yazıldığı için önce onlar yazılır.

**Girinti.** IDE girintiyi otomatik yapar; örneğin gövdenin başında Enter'a basıldığında bir sekme ekler ve kod gövdesi düz bir hizada kalır. Girinti sayesinde hangi komutun hangi bloğa ait olduğu kolayca anlaşılır.

> **Hocanın vurgusu:** Sınavda kod yazarken de girinti yapılmalıdır.

**camelCase.** Sınıf adları dışında adlar hep küçük harfle başlar; ikinci ve sonraki kelimelerin baş harfi büyük yazılır. Örneğin `setPlate`'te `P`, `introduceSelf`'te `S` büyüktür.

## 7. main Metodunun Sıralı Diyagramı

Ardından `main` metodunun UML sıralı (sequence) diyagramı, cevaba bakmadan yalnız kaynak koddan elle çizildi. Violet UML Editor'de yeni bir sıralı diyagram açıldığında araç paleti diyagram türüne göre değişir (ekrandan, 00:55:00).

### 7.1 Çizim adımları

- **main'in başlangıcı:** Çizilen, `Car` sınıfının `main` metodudur. Statik bir metot olduğu için hangi `Car` örneği olduğu fark etmez, nesne adı önemsizdir; yaşam çizgisine yalnız `Car` yazılır. Bir aktivasyon çubuğu eklenir. Violet'te bir ok boşluktan başlayamaz; her ok bir bileşenden başlayıp başka bir bileşende bitmelidir. Bu yüzden boş bir yardımcı nesne ve aktivasyon çubuğu konur, çağrı oku oradan `Car`'ın aktivasyon çubuğuna çizilir ve üzerine `main` yazılır. Parametre kullanılmadığı için `main( ... )` biçiminde yazılır.
- **Kurucu çağrısı:** `main`'in ilk satırı `aCar` adında `Car` türünden bir nesne tanımlar ve kurucusunu çağırır. Bunun için yeni bir yaşam çizgisi konur ve `aCar : Car` diye adlandırılır; hoca bunun nesne referansı için en kısa gösterim olduğunu söyledi. Kurucu çağrısında yalnız `new` yazılır, çünkü kurucu adının sınıf adıyla aynı olduğu bilinir. Verilen parametre de tırnakla yazılır: `new("34 RA 440")`. Kurucu yalnız atamayı yapıp döner.
- **Diyagramı kısa tutmak:** Diyagram çok uzamasın diye ikinci arabayla ilgili satırlar bu diyagramdan çıkarıldı.
- **introduceSelf:** Kontrol `main`'e döndükten sonra aynı nesnenin `introduceSelf` metodu çağrılır. Çağrı oku `main`'in aktivasyon çubuğundan başlayıp `aCar`'da biter; Violet aktivasyon çubuğunu otomatik ve doğru ekler.
- **Kendi metodunu çağırma:** `introduceSelf` içinde aynı nesnenin `getPlate` metodu çağrılır. Aynı nesneden aynı nesneye çağrı, ok aynı aktivasyon çubuğunda başlatılıp bitirilerek çizilir; ek aktivasyon çubuğu otomatik eklenir ve ok kendini gösterir. `getPlate` başka bir metot çağırmaz. Kendine yapılan çağrıda ayrı bir dönüş oku çizilmez; ek aktivasyon çubuğunun bittiği yer o metodun bitişini gösterir.
- **Dönüşler:** `introduceSelf`'in bitişi için `aCar`'dan `main`'e bir dönüş oku çizilir. Sonra `main`'de başka komut kalmadığı için `main`'in sonunu gösteren bir dönüş oku daha çizilir.

Diyagramın metin hali (ekrandan, 01:05:00):

```text
              :Car                          aCar:Car
               |                               |
  --main----->[ ]                              |
               [ ]----new("34 RA 440")------->[ ]
               [ ]<- - - - - - - - - - - - - -[ ]
               [ ]----introduceSelf( )------->[ ]
               [ ]                            [ ]--getPlate( )--+
               [ ]                            [ [ ] ]<----------+
               [ ]<- - - - - - - - - - - - - -[ ]
  <- - - - - -[ ]
               |                               |
```

Ders notlarında `main` oku ile son dönüş oku, diyagramın geri kalanından farklı görünür; çünkü bunlar Violet'te değil PowerPoint'te eklenmiştir. Hoca diyagramı Violet'te kaydedip "File > Export > Image file" ile resim dosyasına aktarmayı, sonra bir resim düzenleyicide yardımcı nesneyi kırpmayı gösterdi. Çevrim içi bir sınavda diyagram çizmek gerekirse bu zahmetli işleme gerek olmadığını, Violet'te göründüğü haliyle kullanmanın yeterli olacağını söyledi.

### 7.2 Diyagramı okumak

Slaytın başlığı "Pay utmost attention to the ordering and alignment of the arrows!" idi (ekrandan, 01:05:00). Bir sıralı diyagramda aşağı inildikçe zaman ilerler; diyagramın başı başlangıç, aşağısı sonsuz gibi düşünülebilir. Bu yüzden önce `main` çağrılır. `main`'in başlangıcı ile bitişi arasında, yani `main`'in içinde iki metot çağrısı yapılır: önce kurucu, o bitince `introduceSelf`. `introduceSelf`'in başlangıcı ile bitişi arasında da `getPlate` çağrılır.

- `introduceSelf` ile `getPlate` iç içedir: `getPlate`, `introduceSelf`'in içindedir.
- Kurucu çağrısı ile `introduceSelf` ardışıktır: biri başlayıp biter, sonra öbürü başlayıp biter.
- Kurucu, `introduceSelf` ve onun içindeki `getPlate` birlikte `main`'in içindedir.

> **Hocanın vurgusu:** Sıralı diyagram elle çizilirken metot çağrıları arasında fark edilir bir boşluk bırakılmalıdır. Bazı öğrenciler ikinci oku öncekiyle aynı hizadan, daha kötüsü önceki çağrıdan daha yukarıdan başlatıyor. Bu, zamanda geri gitmek demektir ve imkânsızdır. Düşey eksendeki hiza önemlidir.

Aradan sonra hoca bir de okların yönüne dikkat çekti: ok, metot çağrısını yapan taraftan başlar ve metodu çağrılan nesnede biter.

## 8. Car Sınıfının İkinci Sürümü: Plaka ve Şasi Numarası

Hoca `main` metodunun mutlaka bu sınıfa eklenmek zorunda olmadığını, projedeki başka bir sınıfa bir `main` konup çalışmanın oradan da başlatılabileceğini söyledi. Ardından `Car` sınıfının ikinci üye alan eklenmiş başka bir sürümüne geçildi. Aynı adlı ama farklı tasarımlı bir sınıf olduğu için başka bir pakette (`hafta03b`) yer alır.

Bu sürümün iki üye alanı vardır: `plate` ve `chassisNr`. İkisi de `String` olduğu için kodda tek satırda yazılabilir: `private String plate, chassisNr;`. İstenirse UML'de de tek satırda gösterilebilir: `- plate, chassisNr : String` (ekrandan, 01:25:00).

### 8.1 Kurucu gösteriminde belirsizlik

Ders notlarındaki diyagramda kurucu kısaltılmış biçimde yazılmıştı. Hoca bu kısaltmanın belirsiz olduğunu söyledi: iki `String` parametre ve iki `String` üye alan vardır, ama hangi parametrenin hangi üyeye karşılık geldiği bilinmez. Bu yüzden kurucu olabildiğince açık yazılmalıdır, örneğin `+ Car( plate : String, chassisNr : String )`. Üye alan tanımına benzer şekilde `+ Car( plate, chassisNr : String )` gibi bir gösterim de denendi, ama hoca ilkini daha iyi buldu. <!-- BELİRSİZ: Hocanın denediği gösterimlerin tam metni karede yalnız kısmen okunuyor. -->

UML not bileşeni de gösterildi: bir not bileşeni herhangi bir UML diyagram öğesine bir bağlayıcıyla bağlanabilir. Hoca, Violet'te not taşındığında bağlayıcının bir ucunun düzgün takip etmediğini, bunun aracın küçük bir kusuru olduğunu belirtti.

### 8.2 IDE ile kurucu, getter ve setter üretme

Şasi numarası aracın şasisine kazınan ve hiçbir şekilde değiştirilemeyen bir numaradır; plaka ise değiştirilebilir. İki alan da sınıf için çok önemli olduğu için ikisini birden ilkleyen bir kurucu yazılır.

Eclipse'te bir üye alana sağ tıklayıp "Source > Generate Constructor using Fields" seçildiğinde bütün üye alanlar seçilip kurucu sınıfın sonuna otomatik eklenebilir. Üretilen koddaki `super()` çağrısı kalıtımla ilgilidir; şimdilik anlamlı bir şey yapmadığı için silindi. Çok tuşa basmak yerine kurucu bu yolla hızlıca oluşturulur.

Getter ve setter'lar için de "Source > Generate Getters and Setters" kullanılır. Plaka için hem get hem set üretilir, ama şasi numarası değişmemesi gerektiği için yalnız `getChassisNr` üretilir. Hoca yeni eklenenleri sınıf gövdesinin sonunda görmek için "insert as last member" seçeneğini kullandı. Ekrana daha çok kod sığdırmak için metotları tek satıra sıkıştırdı; normalde böyle kod yazılmadığını, alıştırma çözümlerinde bir slayta ya da ekrana daha çok kod sığsın diye böyle yaptığını söyledi.

## 9. Birden Çok Kurucu: Derleme Hatası ve Bug

Bir sınıfta birden çok kurucu yazılabilir. İki üye alan olduğu için farklı kurucular yazmak istenebilir. Hoca önce slayttaki örneği anlattı (ekrandan, 01:30:00):

```java
// Soldaki (doğru) kod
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

// Sağdaki (yanlış) kod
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

Slayttaki açıklamalar: Gerçek dünyada her arabanın bir plakası ve bir şasi numarası olmalıdır. Bu yüzden iki alan da iki parametreli aynı kurucuda ilklenmelidir. Soldaki kod doğru, sağdaki yanlıştır. Sağdaki kod derlenmez; derlenseydi mantığı yanlış (buggy) olurdu. Gerçek dünyada bir arabanın şasi numarası hiç değişmez, bu yüzden o alanın setter'ı yazılmadı; yazılsaydı başka bir bug oluşurdu.

Sağdaki kod iki nedenle yanlıştır:

- **İş kuralına uymaz.** Sağdaki kodla plakası olup şasi numarası olmayan bir araba oluşturulabilir. Yasaya göre bir araba ya plaka ve şasi numarasıyla ya da yalnız şasi numarasıyla var olabilir. Hoca, şasi numarası belli olan ama plakası sonra verilecek bir araba için yalnız şasi numaralı bir kurucunun anlamlı olduğunu söyledi.
- **Derleme hatası verir.** İki kurucu da derleyici için aynıdır: ikisinin de adı aynıdır ve ikisi de tek bir `String` parametre alır. Parametre adları farklıdır, ama adlar önemli değildir; yerine `P`, `C` ya da herhangi bir şey yazılabilir. Derleyici iki kurucuyu ayırt edemez; bu aynı kurucunun iki kez tanımlanması olur ve kod derlenmez.

### 9.1 Türler farklıysa: derlenen ama hatalı kod

Hoca şasi numarasının `String` değil `int` olduğunu varsaydı ve slaytta türleri elle değiştirdi (ekrandan, 01:35:00). Bu durumda iki kurucunun imzası farklı olur: biri `String`, öbürü `int` parametreli kurucudur. Derleme hatası alınmaz, ama bir bug eklenmiş olur. Kod derleyici için geçerlidir, ama iş mantığının gereksinimlerini bozar.

Ayrıca aynı nesneyi ilklemek için iki farklı kurucu kullanılamaz. Önce plakayla `new` çağırıp sonra aynı değişkene şasi numarasıyla tekrar `new` çağırmak işe yaramaz: bir kurucu çağrıldığında nesnenin önceki içeriği tamamen gider. Aslında hemen silinmez, silinmek üzere işaretlenir; değişken artık tamamen başka bir nesneyi gösterir.

Hoca bunu Eclipse'te gösterdi (ekrandan, 01:40:00). Kurucuları üretirken `super()` çağrılarını sildi ve şasi numarası `int` olduğu için getter'ın dönüş türünü de `int` yaptı:

```java
package hafta03c;

public class Car {
    private String plate;
    private int chassisNr;

    public Car(String plate) {
        this.plate = plate;
    }
    public Car(int chassisNr) {
        this.chassisNr = chassisNr;
    }

    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }
    public int getChassisNr() { return chassisNr; }

    public static void main(String[] args) {
        Car aCar = new Car("34 RA 440");
        aCar = new Car(1234);
        System.out.println("Plate:"+aCar.getPlate());
        System.out.println("Chassis:"+aCar.getChassisNr());
    }
}
```

```text
Plate:null
Chassis:1234
```

Plaka `null` olmuştur. `null`, henüz ilklenmemiş bir nesne anlamına gelen özel bir değerdir. Neden böyle olduğu: İkinci kurucu çağrıldıktan sonra önceki `aCar` nesnesi kaybolur, silinmek üzere işaretlenir ve değişken tamamen yeni bir nesneyi gösterir. Bu yeni nesnenin plaka alanına hiç atama yapılmamıştır; bu kurucu yalnız şasi numarasını atar. Kod ajan tarafından da çalıştırıldı ve aynı çıktıyı verdi.

> **Hocanın vurgusu:** Bir nesne oluşturulurken birden çok alanın ilklenmesi isteniyorsa, her önemli üyeyi ilkleyecek kadar parametresi olan tek bir kurucu yazılmalıdır. Bu biçimde ayrı ayrı kurucular yazılmamalıdır.

### 9.2 İş kuralına uygun kurucular

İş kuralına uygun olan şudur: araba ya plaka ve şasi numarasıyla ya da yalnız şasi numarasıyla oluşturulabilir. Hoca `hafta03b` paketindeki sürüme kopyala-yapıştırla ikinci bir kurucu ekledi. İlk araba yalnız şasi numarasıyla oluşturulur, ikinci araba hem şasi numarası hem plakayla.

Kod ilk çalıştırılmak istendiğinde bir derleme hatası çıktı. Hoca bunun kendi hatası değil, IDE'nin hatası olduğunu açıkladı: kod başka bir paketten kopyalanıp yapıştırıldığı için Eclipse fazladan bir `import` satırı eklemişti. Bu satır silinince hata kalktı.

İlk araba için plaka henüz verilmediğinden plaka `null`, şasi numarası doğru çıktı. İkinci araba için ikisi de doğru yazıldı. İlk arabaya oluşturulduktan sonra `setPlate` ile plaka verilebilir. Bu değişiklikten sonraki çıktı (ekrandan, 01:45:00):

```text
Plate:06 AN 06
Chassis:ABC1234D567
Plate:34 RA 440
Chassis:DEF890AB
```

Hoca, nesneyi `main` içinden tek tek alanlarını yazdırarak tanıtmanın daha zahmetli olduğunu ve benzer satırları tekrar tekrar yazmak gerektiğini söyledi. Bu iyi bir kodlama biçimi değildir. Ayrı bir `introduceSelf` metodu olan ilk sürüm test için çok daha uygundur; bu sürüme de bir `introduceSelf` metodu eklenmesi en iyisidir.

## 10. final Üye Alanlar ve Aynı Türden Parametreler

### 10.1 final üye alanlar

Sınıf, şasi numarası için setter yazılmadan kodlandığı için şasi numarası teoride değiştirilemez. Ama uygulamada hoca `main` metodunda `another.chassisNr = ...` biçiminde bir atama yazdı. `main` aynı sınıfın içinde olduğu için private üye alana doğrudan erişip yeni değer atayabilir. Bu bir sorundur.

Bu sorun, şasi numarası alanı `final` olarak işaretlenerek giderilir. `final` üyeye bir kez değer atanabilir, sonra değeri değiştirilemez. Artık plaka sıradan bir private üyedir, şasi numarası ise private ve final bir üyedir. Bu yüzden ikisi ayrı satırlarda yazılmalıdır:

```java
private String plate;
private final String chassisNr;
```

Bu değişiklikten sonra `main`'deki atama satırı "The final field cannot be assigned" derleme hatası verir. İstenen de budur.

> **Hocanın vurgusu:** Bir üye alanın değişmemesi isteniyorsa `final` işaretlenmelidir. Genelde set metodu eklememek yeter, ama daha iyi ve daha kolay anlaşılır kod yazmak için bu tür alanlar `final` yapılmalıdır.

### 10.2 Parametrenin doğru üyeye atanması

Aradan sonraki bir sırada hoca, sohbete yazılmış bir soruyu cevapladı.

**Soru:** İki parametreli kurucuda ilk parametrenin şasi numarası değil de plaka olmasını sağlayan nedir? **Cevap:** Aslında bunu sağlayan hiçbir şey yoktur; sağlayan, programcının yaptığı atamaların sırasıdır. İlk parametre `plate` üyesine, ikincisi `chassisNr` üyesine atanmıştır. Kazayla tersi de yapılabilirdi; tek parametreli kurucuda bile parametre yanlış üyeye atanabilir ve hiçbir hata çıkmaz. Hoca bunu Eclipse'te gösterdi (ekrandan, 02:10:00): tek parametreli kurucuya bilerek `this.plate = chassisNr;` yazdı. Bu sırada `final` alana hiç atama yapılmadığı için hata çıktı; hoca `final`'ı kaldırınca hata da kalktı. Ayrıca iki parametreli kurucuda önce plaka parametresini yazmak zorunlu değildir; parametreler `Car(String chassisNr, String plate)` sırasıyla da verilebilir, yeter ki atama `this.plate = plate; this.chassisNr = chassisNr;` diye doğru yapılsın.

> **Hocanın vurgusu:** Bir metotta aynı türden iki parametre varsa UML'de parametre adları yazılmadan geçilmemeli, sırayla yazılmalı ve UML'deki sıra koda aynı sırada aktarılmalıdır. En ufak bir dikkatsizlikte atamalar yanlış olur ve ayıklanması gereken bir bug çıkar.

## 11. İlkel Türler ve Sarmalayıcılar

Java'da sınıf olmayan yapılara ilkel (primitive) tür denir. Slayttaki tanımlar (ekrandan, 01:50:00):

- **İlkel tür:** Tek bir bilgi birimidir (sınıf değildir).
- **Sarmalayıcı (wrapper):** Karşılık gelen ilkel türden tek bir üye alanı ve o üyeyle ilgili bazı yararlı metotları olan bir sınıftır.

### 11.1 Tam sayılar

Java'da kesir kısmı olmayan sayılar (ekrandan, 01:50:00):

| İlkel | Anlamı | Aralık | Sarmalayıcı |
|---|---|---|---|
| `int` | Tam sayı (4 bayt) | Alt: −2.147.483.648, Üst: +2.147.483.647 | `Integer` |
| `long` | Büyük tam sayı (8 bayt) | ± 9,22 × 10^18^; örnek: `long natID = 12345678900L;` | `Long` |
| `short` | Küçük tam sayı (2 bayt) | Alt: −32.768, Üst: +32.767 | `Short` |
| `byte` | Bir bayt | Alt: −128, Üst: +127 | `Byte` |

`int` sınıf değil ilkeldir; ona karşılık gelen sarmalayıcı `Integer` sınıfıdır ve `int` türünde bir üye alanı vardır. `long` büyük tam sayılar içindir. Hoca $9{,}22 \times 10^{18}$ sayısını şöyle okuttu: virgülü iki basamak sağa kaydırınca 922 olur, bu da $922 \times 10^{16}$, yani 922'nin sonuna 16 sıfır demektir. Ulusal kimlik numarası gibi `int` aralığına sığmayan uzun sayılar `long` ile tanımlanabilir. Bir `long` değer yazılırken sayının sonuna büyük `L` konur; böylece sıradan bir tam sayıyla karıştırılmaz. Hoca, kimlik numarası gibi değerlerin `String` olarak da modellenebileceğini, derste genelde `String` tercih ettiğini söyledi. Bu kadar geniş aralık gerekmiyorsa `short`, gerekirse yalnız bir bayt kullanan `byte` seçilebilir.

> **Ders sonrası not:** Hoca `int` için aralığı sözlü olarak "± 2,1 milyon" diye söyledi; doğrusu slayttaki gibi yaklaşık ± 2,1 milyardır. Hoca ayrıca `int`, `short` ve `byte` türlerinin başına `unsigned` yazılarak yalnız negatif olmayan değerlerin (örneğin `short` için 0–65.535, `byte` için 0–255) tutulabileceğini söyledi. Java'da `unsigned` anahtar kelimesi yoktur; bu C/C++'a özgüdür ve Java'nın `int`, `long`, `short`, `byte` türleri her zaman işaretlidir. `byte` için üst sınır sözlü olarak 129 dendi; doğrusu slayttaki gibi +127'dir.

Bir sarmalayıcının sınıf diyagramı çizilmek istenirse, örneğin `Integer` sınıfı için, sınıf adı `Integer`, değer üye alanı `int` türünde yazılır. Hoca Java API belgelerinde (`java.lang` paketi) `Integer` sınıfını açtı. Belgede "The Integer class wraps a value of the primitive type int in an object. An object of type Integer contains a single field whose type is int." yazdığını, yani tam olarak sınıf diyagramındaki gibi olduğunu gösterdi. Bu sınıf Java'nın ilk sürümünden beri vardır. Metotları arasında karşılaştırma (`compare`, `compareTo`), değeri başka türlere çevirme (örneğin `floatValue`; hoca bunun nesnenin kendisini değiştirmediğini, başka bir ilkele atanacak dönüştürülmüş değeri verdiğini söyledi), iki değerin en büyüğünü ya da en küçüğünü bulan statik metotlar, bir dizgiden onlu ama ikili, sekizli, onaltılı gibi başka tabanlarda da tam sayı ayrıştırma, işaret değiştirme, ikiye tümleyen ve farklı tabanlarda dizgi gösterimi vardır.

### 11.2 Gerçel sayılar, karakter ve mantıksal tür

Kesir kısmı olan sayılar ile `char` ve `boolean` (ekrandan, 02:00:00):

| İlkel | Anlamı | Aralık | Sarmalayıcı |
|---|---|---|---|
| `double` | Büyük gerçel sayı | ± 1,79 × 10^308^ | `Double` |
| `float` | Küçük gerçel sayı | ± 3,4 × 10^38^ | `Float` |
| `char` | Bir karakter | 'a'-'z', 'A'-'Z' vb. (UTF-16 kodlaması) | `Character` |
| `boolean` | Mantıksal | false – true | `Boolean` |

Hoca büyüklükleri Türkçe açıkladı: $1{,}79 \times 10^{308}$, virgülü iki basamak sağa kaydırınca 179 olur; kalan üs $308 - 2 = 306$ olduğu için 179'un sonuna 306 sıfır konur. $3{,}4 \times 10^{38}$ ise 34'ün sonuna 37 sıfır demektir.

- **`double`:** Büyük ve hassas gerçel sayılar içindir. Çok geniş bir aralığa erişilir ve hesaplar bilimsel olarak hassastır. Bunun bedeli vardır: daha çok bellek kullanır ve işlemleri daha yavaştır.
- **`float`:** Küçük gerçel sayılar içindir; aralığı yine de çok geniştir. Avantaj ve dezavantajları `double`'ın tersidir: daha az bellek kullanır ve işlemleri daha hızlıdır, ama `double` kadar hassas değildir ve aralığı daha dardır.
- **Seçim:** Bilimsel hesap gerekmiyorsa `float`, daha çok hassasiyet gerekiyorsa `double` seçilebilir. Derste ikisi de kullanılabilir; hoca genelde `double` kullanıyor. Sarmalayıcıları büyük harfle `Double` ve `Float`'tur.
- **`char`:** Tek bir karakterdir. Java varsayılan olarak UTF-16 kodlamasını kullanır; bu kodlama farklı alfabeli diller dahil birçok dildeki aksanlı harfleri destekler. Sarmalayıcısı `Character`'dır. Derste genelde karakterlerle değil dizgilerle çalışılacak.
- **`boolean`:** Mantıksal türdür, değeri `false` ya da `true` olur. Sarmalayıcısı `Boolean`'dır.

## 12. İlkellerle İşlemler ve Math Sınıfı

Slayttaki içerik (ekrandan, 02:05:00):

```text
Operations with primitives:
  Arithmetic: + - * / %
    Remember operator precedence
    ++, --,
    ++i and i++ differs: y * ++z, y * z++
    Shorthands: +=  -=  *=  /=  %=
    Check the static methods of java.lang.Math: pow, abs, round, ...
  Binary:
    Boolean algebra: & | ~ ^ (and or not xor)
    Shifting: << >>
    Ex: The rightmost 4th bit of n: (n&8)/8 or (n&(1<<3))>>3
```

- **Aritmetik:** Toplama, çıkarma, çarpma, bölme ve mod (`%`) operatörleri vardır. Çarpma, bölme ve mod işlemlerinin toplama ve çıkarmaya göre önceliği vardır. `a + b * c` yazılırsa önce `b * c` hesaplanır, sonra `a` eklenir; önce `a` ile `b` toplanıp sonra `c` ile çarpılmaz. Parantezle bu öncelik değiştirilebilir.
- **`++` ve `--`:** Ön ek ve son ek biçimleri vardır ve diğer operatörlerle birleştirilebilir. `y * ++z` ön ek biçimidir: önce `z` artırılır, sonra `y` artırılmış değerle çarpılır. `y * z++` ise önce `y` ile `z`'yi çarpar, sonra `z`'yi artırır.
- **Math sınıfı:** Nesne oluşturmadan doğrudan sınıf adıyla kullanılan yararlı statik metotları vardır. `Math.abs` bir ifadenin mutlak değerini, `Math.round` bir gerçel sayının yuvarlanmış tam sayı değerini, `Math.pow` bir sayının kuvvetini (üs almayı) verir.
- **Bit düzeyi operatörler:** Ve `&`, veya `|`, değil `~`, özel veya (xor) `^`. Mantıksal değil operatörü ise ünlem işaretidir (`!`). Kaydırma operatörleri `<<` ve `>>` C dilindeki gibidir.
- **Örnek:** `n`'nin sağdan 4. biti `(n&8)/8` ile bulunur; 8, 2'nin 3. kuvveti olduğu için bölme yerine kaydırma da kullanılabilir: `(n&(1<<3))>>3`. Hoca bu işlemlerin ayrıntısına girmedi, çünkü önceki derslerde çok görülmüştü.

> **Ders sonrası not:** Hoca xor operatörünü sözlü anlatırken adını tam hatırlayamadı ve "tilde" de dedi. Slayttaki doğru eşleme şudur: `~` değil (not), `^` özel veya (xor) operatörüdür.

Kod ajan tarafından denendi: `n = 13` (ikilik 1101) için iki ifade de 1 verir.

## 13. Integer Sınıfının Metotları

Slayttaki bilgi (ekrandan, 02:15:00): Bir sarmalayıcı, sarmaladığı (kutuladığı) ilkel türden tek bir üye alanı olan bir sınıf olarak düşünülebilir. Sarmalayıcılar yararlı metotları için ve ilkellerin kullanılamadığı durumlarda kullanılır. Serileştirme (serialization) ve map yapılarının indeksleri, ilerleyen haftalarda işlenecek bu tür durumlara örnektir. Sarmalayıcılar `java.lang` paketindedir.

`Integer` sınıfının bazı yararlı metotları:

- **`int compareTo(Integer anotherInteger)`:** Statik değil, sıradan bir metottur; bir `Integer` nesnesinin metodu çağrılır. Nesne kendi değerini parametredeki tam sayının değeriyle karşılaştırır. Metodu çağrılan nesnenin değeri parametreden küçükse negatif, eşitse sıfır, büyükse pozitif bir değer döndürür.
- **`int intValue()`:** İçindeki tam sayı alanının değerini doğrudan döndürür.
- **`String toString()`:** Tam sayının dizgi gösterimini döndürür.
- **`static int parseInt(String s)`:** Statik metottur, doğrudan sınıf adıyla çağrılır. Dizgiyi tarar, içinden bir tam sayı değeri çıkarır ve döndürür. Dönen değer bir ilkel değişkene atanabilir ya da bir `Integer` nesnesi oluşturmak için kullanılabilir.
- **`static String toString(int i)`:** Önceki `toString`'e benzer, ama statiktir. Parametre olarak bir `int` alır ve dizgi gösterimini döndürür.
- **`static Integer valueOf(String s)`:** Bir dizgiyi alıp `Integer` nesnesine dönüştürür. Dizgi sayısal değilse bir istisna oluşur.

Slayttaki tanımlama örneği (ekrandan, 02:15:00):

```java
Integer sarma1 = 1, sarma2 = 7;
//could use sarma1 = new Integer( 1 ); but that constructor is deprecated,
//i.e it will be removed from the language in a future version
```

Hoca "wrapping"in Türkçede "sarmalamak" diye çevrilebileceğini, nesne adının da buradan "sarma" konduğunu söyledi.

### 13.1 Kullanımdan kaldırılmış kurucu

IDE'de `Wrappers` adlı bir sınıf açıldı (ekrandan, 02:20:00):

```java
Integer sarma1, sarma2;
sarma1 = 7; sarma2 = 10;
```

Bunlar ilkel değil nesne olduğu için nesnelerin `new Integer(8)` gibi oluşturulması beklenebilir. Bu yazıldığında Eclipse kurucunun üstünü çizer ve bir uyarı verir: kurucu 9. sürümden beri kullanımdan kaldırılmış (deprecated) ve silinmek üzere işaretlenmiştir. Kullanımdan kaldırılmış bir kurucu geriye uyumluluk için hâlâ desteklenir, ama JDK'nın ileriki bir sürümünde dilden tamamen çıkarılabilir; kullanmak programcının kendi riskidir.

Hoca bazı metotların neden kullanımdan kaldırıldığını da açıkladı: bazen bazı durumlarda beklendiği gibi çalışmazlar ve bu hataları gidermek değmeyecek kadar çok emek ister. Ayrıca bir metot kullanımdan kaldırılırken yerine yeni bir şey getirilir ve bu yeni şey genelde kaldırılandan daha çok özelliği kapsar.

Aslında `sarma1 = 7;` satırında da yeni bir nesne oluşturulmaktadır; Java bu basitleştirilmiş gösterimi kullanmaya izin verir. Bu bir ilkel sanılmamalıdır. `sarma1.` yazıldığında nesnenin birçok metodu listelenir. `int e = 7;` gibi bir ilkelde ise `e.` diye bir şey yazılamaz, çünkü ilkellerin metodu yoktur; yalnız nesnelerin metotları vardır.

### 13.2 compareTo gösterimi

`System.out.println(sarma1.compareTo(sarma2));` çalıştırıldı. Değeri 7 olan birinci nesnenin `compareTo` metodu çağrılır ve parametre olarak ikinci nesne verilir. Parametrenin değeri metodu çağrılan nesneninkinden büyük olduğu için negatif bir sayı döner; çıktı −1 oldu. Karşılaştırma ters yönde yapıldığında, yani ikinci nesneye birinciyle karşılaştırması sorulduğunda pozitif bir sayı (1) döndü. İki değer birlikte büyütülse de sonuç aynı kalır. Değerler eşit olduğunda sıfır döner. Bu değerler ajan tarafından da denendi (−1, 1, 0).

## 14. String Sınıfının Metotları

`String` sınıfı dizgileri temsil eder. Aşağıdaki metotlar statik değildir, bir nesneye gönderilir.

- **`length()`:** Nesnenin temsil ettiği dizginin uzunluğunu bir tam sayı olarak döndürür.
- **`compareTo(String anotherString)`:** `Integer` sürümüne benzer, ama büyük/küçük harfi de hesaba katar. Karşılaştırma sözlük sırasına göredir. Bir kelime sözlükte parametredeki dizgiden önce geliyorsa sonuç negatif, iki dizgi büyük/küçük harf dahil tamamen eşitse sıfır, aksi halde pozitiftir.
- **`compareToIgnoreCase(String anotherString)`:** Büyük/küçük harf bilgisini hesaba katmadan karşılaştırır.

### 14.1 compareTo örneği

Slayttaki örnek kod IDE'ye kopyalandı (ekrandan, 02:25:00). PowerPoint'ten yapıştırılan kodun girintisi bozuk geldi; hoca Ctrl+A ile bütün kodu seçip "Source > Correct Indentation" ile girintiyi düzeltti. PowerPoint'e kod yazılmadığı, ama orada gösterilen kodun da hizalı olması gerektiği için böyle durumlar çıkıyor.

```java
package hafta03;

public class StringOps01 {
    public static void main( String args[] ) {
        String strA, strB;
        strA = "A string!";
        strB = "This is another one.";
        System.out.println(strA.compareTo(strB));
    }
}
```

`strA = "A string!";` yerine `strA = new String("A string!");` de yazılabilir; hoca önce bu kurucunun da kullanımdan kaldırıldığını sandı, sonra yanlış hatırladığını söyleyerek düzeltti: `String` için kurucuyla ilkleme de doğrudan atama da hâlâ desteklenir ve aynı anlama gelir.

Karşılaştırma ilk harflerden başlar. İkisi de büyük harftir; alfabede, sözlükte `A`, `T`'den önce gelir. `A`'ya kendini `B` ile karşılaştırması sorulduğu ve `A` önce geldiği için sonuç negatif olur. Çıktı −1 değil −19 oldu. Hoca farklı harflerle denemeler yaptı: alfabede birbirine yakın İngiliz harfleri karşılaştırıldığında −2, −3 gibi küçük değerler çıktı. Türkçe karakterler yazıldığında ise fark çok büyüdü (yaklaşık −134). <!-- BELİRSİZ: Hocanın denediği harfler ve bazı ara sonuçlar altyazıda net değil ve karelerde görünmüyor. -->

Bunun nedeni şudur: karşılaştırma İngiliz alfabesine göre ASCII değerleriyle hesaplanır; `'A'` 65, `'T'` 84 olduğu için fark $65 - 84 = -19$'dur (ara adım eklendi). Türkçe ya da aksanlı özel harfler ASCII kümesinin çok ötesinde yer aldığı için fark çok büyük çıkar.

> **Hocanın vurgusu:** `compareTo` sonucunun değerine güvenmeyin, yalnız işaretine güvenin: negatif, pozitif ya da sıfır.

Ardından büyük harfle `OR` ile küçük harfle `or` karşılaştırıldı ve bu kez pozitif bir sayı çıktı, çünkü bilgisayar sözlüğünde büyük harfler küçük harflerden önce gelir. Hoca bunun ASCII kümesinden geldiğini açıkladı: ASCII'de önce büyük harfler, sonra küçük harfler gelir ve ikisi de İngiliz alfabesi sırasıyla dizilir; aksanlı harfler kümenin çok ötesindedir ve bu düzen ASCII'nin üst kümesi olan UTF kodlamalarında da korunur. C'de bir karakterin değerine sabit bir fark ekleyip çıkararak büyük/küçük harfe çevirme yapılmıştı; Java'da bunun için `toUpperCase` ve `toLowerCase` metotları kullanılır ve hoca bunun bir zayıflık değil, mantıklı bir yaklaşım olduğunu söyledi.

> **Ek bilgi (derste anlatılmadı):** `String.compareTo`, iki dizgide ilk farklı karakterin konumunda bu karakterlerin UTF-16 kod değerlerinin farkını döndürür. Bir dizgi öbürünün ön ekiyse uzunluk farkını döndürür. Bu yüzden `"or".compareTo("OR")` sonucu `'o' - 'O' = 111 - 79 = 32` olur; ajan bunu çalıştırarak doğruladı.

### 14.2 Diğer metotlar

Slayttaki liste (ekrandan, 02:30:00):

- **`boolean equals(String anotherString)`:** Hangisinin büyük ya da küçük olduğuyla değil, yalnız eşit olup olmadıklarıyla ilgileniliyorsa kullanılır. Metodu çağrılan dizgi parametredeki dizgiye eşitse `true`, değilse `false` döner. Büyük/küçük harfe duyarlıdır.
- **`boolean equalsIgnoreCase(String anotherString)`:** Aynı karşılaştırmayı büyük/küçük harfe duyarsız yapar.
- **`boolean contains(String anotherString)`:** Bir dizginin başka bir dizginin içinde geçip geçmediğini belirler. Dizgi kendini tarar ve parametredeki dizgiyi kendi içinde bulursa `true`, bulamazsa `false` döner. Bu da büyük/küçük harfe duyarlıdır. Hoca Java API'de `String` sınıfına baktı ve `contains`'in büyük/küçük harfe duyarsız bir sürümü olmadığını gösterdi.
- **`String toUpperCase()` ve `String toLowerCase()`:** Dizginin değerini gerçekte değiştirmezler. Metodu alan nesnenin değerini değiştirmeden yalnız büyük ya da küçük harfli gösterimini döndürürler. Bu metotlar çağrıldıktan sonra `String` nesnesinin durumu değişmez.

Slaytta bu bilgiye dayanarak bir sonraki slayttaki kodun çıktısının ne olacağı soruldu. Bu soru Örnek Sorular bölümünde çözüldü.

## Örnek Sorular

### Soru 1 (derste sözlü, 00:32:45)

Aşağıdaki setter'da Eclipse "The assignment to variable plate has no effect" uyarısı veriyor. Neden? Nasıl düzeltilir?

```java
private String plate;
public void setPlate( String plate ) {
    plate = plate;
}
```

**Çözüm (derste verildi):** Parametre adı üye alan adıyla aynıdır ve derleyici `plate` adını en son gördüğü tanıma, yani parametreye bağlar. Atama parametrenin değerini yine parametreye atar, üye alan değişmez. Düzeltme, sol taraftaki üye alanı `this` ile belirtmektir: `this.plate = plate;`. Parametreye farklı bir ad vermek (`plateNr`) de bir çözümdür.

### Soru 2 (ekrandan, 01:40:00)

Aşağıdaki `main` metodunun çıktısı nedir? Neden?

```java
public class Car {
    private String plate;
    private int chassisNr;
    public Car(String plate) { this.plate = plate; }
    public Car(int chassisNr) { this.chassisNr = chassisNr; }
    public String getPlate() { return plate; }
    public int getChassisNr() { return chassisNr; }

    public static void main(String[] args) {
        Car aCar = new Car("34 RA 440");
        aCar = new Car(1234);
        System.out.println("Plate:"+aCar.getPlate());
        System.out.println("Chassis:"+aCar.getChassisNr());
    }
}
```

**Çözüm (derste verildi):**

```text
Plate:null
Chassis:1234
```

İkinci `new` çağrısı tamamen yeni bir nesne oluşturur; plakası atanmış ilk nesne kaybolur (silinmek üzere işaretlenir). Yeni nesnenin plaka alanı hiç atanmadığı için `null`'dır. Birden çok alan aynı kurucuda ilklenmelidir.

### Soru 3 (ekrandan, 01:30:00)

Slayttaki sağdaki kodda (tek `String` parametreli iki kurucu: biri plakayı, biri şasi numarasını ilkler) ne yanlıştır?

**Çözüm (derste verildi):** Kod derlenmez, çünkü iki kurucu da aynı ada ve aynı parametre türüne sahiptir; parametre adları imzaya girmez. Derlenseydi bile mantık hatalı olurdu: plakası olup şasi numarası olmayan bir araba oluşturulabilirdi ve iki alanı iki ayrı kurucuyla aynı nesneye vermek mümkün değildir.

### Soru 4 (derste sözlü, 02:07:53)

İki parametreli `Car` kurucusunda ilk parametrenin şasi numarası değil de plaka olarak kullanılmasını ne sağlar?

**Çözüm (derste verildi):** Hiçbir şey; yalnız programcının kurucu gövdesinde parametreleri doğru üyelere ataması sağlar. Bu yüzden aynı türden iki parametresi olan metotlarda UML'de parametre adları yazılmalı ve aynı sıra koda aktarılmalıdır.

### Soru 5 (ekrandan, 02:25:00)

Aşağıdaki kodun çıktısı nedir?

```java
String strA, strB;
strA = "A string!";
strB = "This is another one.";
System.out.println(strA.compareTo(strB));
```

**Çözüm (derste verildi):** `-19`. İlk karakterler `'A'` (65) ve `'T'` (84) olduğu için sonuç $65 - 84 = -19$'dur. Sonucun değerine değil işaretine güvenilmelidir: negatif olması `strA`'nın sözlük sırasında önce geldiğini gösterir. Ajan kodu çalıştırarak doğruladı.

### Soru 6 (ekrandan, 02:35:00)

`toUpperCase`/`toLowerCase` metotlarının nesnenin durumunu değiştirmediğini düşünerek aşağıdaki kodun çıktısını bulun.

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

**Çözüm (derste verildi, hoca kodu IDE'de de çalıştırdı):**

```text
false
true
tan
true
TAN
false
```

Adım adım:

- `"İstanbul"` içinde `"Yıldız"` yoktur: `false`.
- `strB` artık `"tan"`'dır; `"İstanbul"` içinde `"tan"` geçer: `true`.
- `strB.toUpperCase();` yalnız yeni bir dizgi döndürür, sonucu atanmadığı için `strB` hâlâ küçük harfli `"tan"`'dır: `tan`.
- Bu yüzden içerme sorgusu yine `true` verir.
- `strB = strB.toUpperCase();` ile dönen değer atanır, `strB` artık `"TAN"`'dır: `TAN`.
- `"İstanbul"` ilk harfi dışında küçük harflidir ve `contains` büyük/küçük harfe duyarlıdır; `"TAN"` geçmez: `false`.

Ajan kodu çalıştırarak aynı çıktıyı elde etti.

## Dersin Toparlaması

Bu derste nesneye yönelik bir programın nasıl başladığı (`main` metodunun neden `public static void` olduğu) ve ilk sınıfın tasarımdan teste kadar bütün yolu görüldü. `Car` sınıfı önce UML sınıf diyagramıyla tasarlandı, sonra koda aktarıldı; bu sırada `this` işaretçisinin, getter/setter adlandırmasının, girintinin ve camelCase'in önemi vurgulandı. Aynı programın `main` metodu UML sıralı diyagramıyla çizildi ve okların zaman eksenindeki sırasına dikkat çekildi. Sınıfın ikinci sürümünde birden çok kurucunun nasıl derleme hatasına ya da iş kuralını bozan bir bug'a yol açabileceği, bir nesneye ikinci kez `new` uygulamanın önceki değerleri kaybettirdiği ve değişmemesi gereken alanların `final` yapılması gerektiği gösterildi.

Dersin son bölümünde Java'nın ilkel türleri ile sarmalayıcı sınıfları, ilkellerle yapılan işlemler ve `Integer` ile `String` sınıflarının temel metotları işlendi. `compareTo` sonucunun yalnız işaretine güvenilmesi ve `toUpperCase`/`toLowerCase` metotlarının nesnenin durumunu değiştirmemesi örneklerle gösterildi. Slaytlarda sıradaki konu `Math` sınıfıdır (örneğin `Math.random()`); sarmalayıcıların zorunlu olduğu serileştirme ve map yapıları ise ilerleyen haftalarda işlenecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
