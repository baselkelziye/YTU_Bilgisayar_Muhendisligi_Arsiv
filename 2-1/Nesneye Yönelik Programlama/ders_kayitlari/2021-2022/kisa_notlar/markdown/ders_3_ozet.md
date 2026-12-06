# Ders 3 Çalışma Özeti

## Genel Konular

- Önceki dersin kısa tekrarı
  - Nesneye yönelik bir program, nesnelerin birbirlerinin metotlarını çağırmasıyla yürür. Bir nesnenin davranışı, sınıf kodu yazılarak tanımlanır.
  - Sınıfın çekirdeğinde veri (üye alanlar, member field) vardır, onu metotlar (üye metotlar, member method) sarar. "Üye" (member) sözcüğü ikisini birden kapsar. Sınıf yerine "tip" ya da "tür" (type) de denir.
  - Nesnenin durumu (state), bütün üye alanlarının o andaki değerlerinin kümesidir.
  - Üyelere doğrudan erişilmez, metotlar üzerinden erişilir. Okuma amaçlı erişim metotları `get`, değiştirme amaçlı olanlar `set` ile başlar ve alan adıyla devam eder.
  - Her nesnenin bir tekil tanımlayıcısı (UID) olmalıdır: arabanın plakası, öğrencinin numarası, çalışanın sicil numarası gibi.
  - UML sıralama (sequence) şemasında nesne, altı çizili `nesneAdı:SınıfAdı` yazılı bir dikdörtgendir. Kesikli dikey çizgi nesnenin yaşam çizgisidir, metot çalıştığı süre ince dikdörtgenle gösterilir, dönüş kesikli okla çizilir ve dönen değer okun üstüne yazılır.
- Paketler (packages)
  - Ortak bir amaca hizmet eden sınıflar paketlerde toplanır. Paket mantıksal bir yapıdır ama dosya sisteminde klasör hiyerarşisi olarak karşılığı vardır: `com.fileWizard.File` sınıfının kaynak kodu `com\fileWizard\File.java` yolunda durur (ekrandan, 00:15:00).
  - UML'de paket, üst etiketinde paket adı yazan bir klasör simgesiyle gösterilir. Sınıflar ve alt paketler bu klasörün içine çizilir.
  - Başka bir paketteki sınıf `import` ile eklenir: `import package1.ClassA;` tek sınıfı, `import package1.*;` paketteki bütün sınıfları ekler.
  - `*` ile eklemek bellek israfına yol açmaz, çünkü Java sanal makinesi bir sınıfın bayt kodunu yalnızca o sınıf gerçekten kullanıldığında yükler.
  - `import package1.*;` alt paketleri kapsamaz. Alt paketteki sınıf için `import package1.package2.*;` ya da `import package1.package2.ClassC;` yazılır.
  - Farklı paketlerde aynı adlı sınıflar olabilir (`java.io.File` ve `com.fileWizard.File`). İkisi aynı kodda kullanılırsa her yerde paket adıyla birlikte tam ad (fully qualified class name) yazılmalıdır.
- Görünürlük kuralları ve bilgi gizleme
  - Bir nesne kendi bütün üyelerine ve kendisiyle aynı sınıftan olan bütün nesnelerin üyelerine kısıtsız erişebilir. Bu erişimi kısıtlamanın yolu yoktur. Kısıtlama yalnız farklı türden nesnelere uygulanabilir.
  - Bilgi gizleme ilkesi (information hiding principle): bir nesnenin iç işleyişiyle ilgili üyeler farklı türden nesnelerden gizlenir. Böylece bir nesneyi kullanmak için onun iç yapısını bilmek gerekmez ve kullanılan sınıftaki bir değişiklik onu kullanan sınıfları daha az etkiler.
  - Erişim belirteçleri ve UML simgeleri: `public` (`+`, kısıt yok), `private` (`-`, farklı türden nesneler erişemez), `protected` (`#`, kalıtımla ilgili), `package` (`~`, aynı paketteki sınıflara açık; Java'da hiçbir belirteç yazılmazsa varsayılan budur).
  - Üye alanlar her zaman `private`, dışarıya hizmet veren metotlar genellikle `public` tanımlanır. Nesnenin iç işleyişine ait kritik metotlar `private` yapılır. Bütün metotları `private` olan bir nesne kullanılamaz, dolayısıyla anlamsızdır.
  - Bilgi gizleme hiçbir zaman kusursuz uygulanamaz: bir nesne başka bir nesneyi kullanıyorsa aralarında bağımlılık vardır. Ama ilkeye ne kadar uyulursa bir değişiklikten etkilenen sınıf sayısı o kadar azalır.
- UML sınıf şeması
  - Sınıf üç bölmeli bir dikdörtgendir: üstte sınıf adı, ortada üye alanlar, altta üye metotlar.
  - Üye alan `- alanAdı : Tür` biçiminde yazılır (örneğin `- plate : String`). Kodda sıra tersidir: önce tür, sonra ad.
  - Parametresiz metotta da parantez yazılır (`+ aPublicVoidMethod( )`), yoksa üye alanla karışabilir. Dönüş tipi parantezden sonra iki nokta ile yazılır (`+ aPublicMethod( ) : ReturnType`). Parametreler `ad : Tür` biçiminde, virgülle ayrılarak yazılır (ekrandan, 00:35:00).
  - Tek parametreli bir metotta parametrenin anlamı metot adından belliyse parametre adı yazılmayabilir: `+ setPlate( String )`. Birden fazla parametrede her parametrenin adı yazılmalıdır.
- Adlandırma
  - Erişim metotlarına accessor ya da access method da denir. `member` adlı alanın metotları `getMember` ve `setMember` olur.
  - Java'da yalnız sınıf adları büyük harfle başlar. Alan ve metot adları küçük harfle başlar ve sonraki kelimeler büyük harfle birleştirilir (camel casing).
- Üyelerin özel durumları: `static` ve `final`
  - `static` "ortak kullanım" demektir. `static` bir üye alan o sınıfın bütün nesneleri tarafından paylaşılır: bir nesne için değiştirilirse herkes için değişir. Bu hem bellek tasarrufu hem mantıksal tutarlılık sağlar (örnek: her arabanın 4 tekerleği vardır).
  - `static` bir üye metot, sınıfın bütün nesnelerinin aynı davranmasını sağlar.
  - `static` üyelere nesne üzerinden değil, sınıf üzerinden erişilebilir: `ClassName.memberName` (ekrandan, 01:05:00).
  - `final` "bir kez değer atanır, sonra değiştirilemez" demektir. `final` alana değer genellikle nesne oluşturulurken, yani kurucu metotta atanır (örnek: şasi numarası; öğrenci numarası, sicil numarası, T.C. kimlik numarası).
  - `final` üye metotlar alt sınıflarda yeniden tanımlanamaz (override edilemez). Ayrıntısı kalıtım konusunda görülecek.
  - Bir üye hem `final` hem `static` olabilir, çünkü ikisinin amacı farklıdır.
  - UML'de bu durumlar türden sonra küme parantezi içinde yazılır: `{final}`, `{static}`, `{final, static}`. Buradaki küme parantezleri metot gövdesi anlamına gelmez.
- Kurucu (constructor) ve sonlandırıcı (finalizer) metotlar
  - Kurucu, bir nesne oluşturulurken programcının açıkça (`new` ile) çağırdığı metottur. Görevi üye alanlara ilk değerlerini atamaktır. Türkçede ilklendirici, yapılandırıcı ya da kurucu denir.
  - Kurucu kuralları (ekrandan, 01:30:00): `public` olur, adı sınıf adıyla aynıdır, gövdesinde `return` kullanılmaz ve dönüş tipi yazılmaz (`void` bile yazılmaz). `final` alanlara değer atamak için en uygun yerdir.
  - Sonlandırıcı metot (`finalize`), nesne bellekten silineceği zaman JVM tarafından örtük olarak çağrılır. Parametre almaz, değer döndürmez. Java'da bellek yönetimi büyük ölçüde JVM'ye bırakıldığı için derste bu metotların üzerinde durulmayacak.
  - Atık toplayıcı (garbage collector), artık hiçbir referansın göstermediği nesneleri silinebilir olarak işaretler. Asıl silme işi bellek azalınca yapılır.
- Nesne tanımlama ve ilklendirme (instantiation)
  - Bir nesneyi tanımlamak yetmez, kurucusu çağrılarak ilklendirilmesi gerekir: `kitt = new Car();`.
  - Sıralama şemasında kurucu çağrısı, nesne dikdörtgenine giden `new` etiketli okla gösterilir (ekrandan, 01:35:00).
  - Nesne referansı üye alan olarak tanımlanabilir (sınıfın nesnesi yaşadığı sürece geçerlidir) ya da bir metodun içinde geçici değişken olarak tanımlanabilir (yalnız o metot çalışırken geçerlidir, kapsam/scope).
  - Hiç parametre almayan kurucuya varsayılan kurucu (default constructor) denir. Sınıfa hiç kurucu yazılmazsa varsayılan kurucu otomatik eklenir. Parametreli bir kurucu yazılınca bu otomatik ekleme yapılmaz.
  - Aynı adlı ama parametre sayısı ya da türleri farklı birden fazla kurucu (ya da metot) yazılabilir: aşırı yükleme (overloading). Aynı imzalı iki metot olamaz.
- Denetim akışı ve `main` metodu
  - Denetim akışı, komutların yürütülme sırasıdır. Nesneye yönelik programda kodun yazılma sırasıyla yürütülme sırası çoğu zaman farklıdır.
  - Akışın başlangıç noktası programcının seçtiği bir sınıftaki `public static void main(String[] args)` metodudur (ekrandan, 01:45:00).
  - `main` `static` olmak zorundadır, çünkü program başlarken henüz hiçbir nesne yoktur (yumurta-tavuk sorunu).
  - `args` dizisi komut satırından verilen parametreleri taşır. Eleman sayısı `args.length` ile öğrenilir.
  - `main`'in görevi ilk nesneleri oluşturup programı başlatmaktır. Bir sınıfta `main` olması onun her zaman kullanılacağı anlamına gelmez.
  - Blok (gövde), küme parantezleri arasındaki kod parçasıdır.
- Eclipse'te ilk bütüncül örnek: `Car` sınıfı
  - Önce UML sınıf şeması çizildi (`- plate : String`, `+ Car( plateNr : String )`, `+ getPlate( ) : String`, `+ setPlate( String )`, `+ introduceSelf( )`, `+ main( String[ ] )`), sonra koda döküldü.
  - `setPlate(String plate)` içinde parametre adı alan adıyla aynı olduğu için `this.plate = plate;` yazılması gerekti.
  - İki ayrı nesnenin durumu aynı olabilir (durum eşitliği). İki referans aynı nesneyi gösterebilir (nesne aynılığı). `==` referansların aynı nesneyi gösterip göstermediğini sınar.
  - İlklendirilmemiş referansın değeri `null` olur. `null` bir referans üzerinden metot çağrılırsa `NullPointerException` oluşur ve program durur.

## Hocanın Özellikle Vurguladığı Kısımlar

- Üye alanlar her zaman `private` tanımlanmalı
  - Bilgi gizleme ilkesinin gereğidir. Hoca bu kurala uyulmamasını ciddi bir hata saydığını vurguladı. Varsayılan `package` görünürlüğüne bırakılan alanlar da güvenli değildir: paket mühürlenmezse dışarıdan biri aynı pakete kendi sınıfını ekleyip bu alanlara erişebilir.
- Her sınıfa tekil tanımlayıcıyı parametre alan bir kurucu yazılmalı
  - Tekil tanımlayıcısı olmayan bir nesne oluşturmak anlamsızdır. Sınıf şemasında kurucu gösterilmemiş olsa bile kod yazılırken kurucu eklenmelidir.
  - Varsayılan kurucu bu derste işe yaramaz. Örneğin her arabanın bir plakası olmalıdır. Bunu zorlamanın doğru yolu, bütün kurucuların plakayı parametre olarak almasıdır.
- `static` = ortak kullanım, `final` = bir kez atanır
  - İkisi Türkçeye çevrilince ("durağan", "son") karışıyor. Hoca bu iki anlamın akılda böyle kalmasını istedi.
- Alan adı ile parametre adı aynıysa alan `this.` ile belirtilmeli
  - Yoksa derleyici en içteki tanımı, yani parametreyi kullanır ve atama parametrenin kendisine yapılır, alan değişmez.
- Bir nesne ilklendirilmeden kullanılamaz
  - Kurucu çağrılmadan kullanılan referans `null`'dur ve `NullPointerException` oluşur.

## Kısa Tekrar Notları

- Paket = ortak amaçlı sınıflar, dosya sisteminde klasör. `import paket.Sinif;` ya da `import paket.*;` (alt paketler dahil değil).
- Aynı sınıftan nesneler birbirlerinin bütün üyelerine erişebilir. Kısıtlama yalnız farklı türlere uygulanır.
- `+` public, `-` private, `#` protected, `~` package (Java'da varsayılan).
- UML: `- ad : Tür`, `+ metot( p : Tür ) : DönüşTipi`. Parametresiz metotta da `( )` yazılır.
- Getter/setter: `getAlan()`, `setAlan(...)`. Sınıf adları büyük harfle başlar, diğer adlar camelCase yazılır.
- `static`: bütün nesneler paylaşır, `SinifAdi.uye` ile erişilir. `final`: bir kez atanır. İkisi birlikte olabilir. UML'de `{final}`, `{static}`.
- Kurucu: `public`, sınıfla aynı ad, dönüş tipi ve `return` yok, `new` ile çağrılır.
- Hiç kurucu yazılmazsa varsayılan kurucu eklenir. Parametreli kurucu yazılınca eklenmez.
- Overloading: aynı ad, farklı parametre listesi.
- `public static void main(String[] args)` akışın başlangıcıdır. `static` olmasının nedeni başlangıçta hiç nesne olmamasıdır.
- `this` = metodu çağrılan nesne. `this.plate = plate;`
- `a == b` referans aynılığını sınar. Durumları aynı olan iki farklı nesne için sonuç `false` olur.
- İlklendirilmemiş referans `null`'dur. Üzerinden metot çağrısı `NullPointerException` verir.

## Detaylı Açıklamalar

- **Bilgi gizlemenin sezgisi.** Hoca iki benzetme kullandı. Televizyon izlemek için ekranın LCD kristalleriyle mi yoksa katot ışınlı tüple mi çalıştığını bilmek gerekmez. Uzaktan kumandadaki birkaç evrensel tuşu (açma/kapama, kanal, ses) bilmek yeter. Televizyon kullanıcı için bir kara kutudur. İkinci benzetmede bir öğrenci hocadan borç para ister. Hoca para verir ama kredi kartını ve şifresini vermez: öğrenci hocanın "borç verme" metodunu çağırır, hocanın mali durumuna doğrudan erişmez. Hoca benzetmenin bir sınırı olduğunu da belirtti: öğrenci ve hoca aynı sınıftan (insan) nesneler olsaydı, Java kuralına göre birbirlerinin bütün üyelerine erişebilirlerdi.
- **`package` görünürlüğünün sakıncası.** Java'da belirteç yazılmayan üye `package` görünürlüğüne sahip olur. Sınıflar `.jar` paketiyle dağıtılırken paket mühürlenmezse başka biri o pakete kendi sınıfını ekleyebilir ve `package` görünürlüğündeki alanlara erişebilir. Bu yüzden alanlar açıkça `private` yazılır.
- **`protected` hakkında.** Hoca `protected`'ı "alt sınıflar için public, diğerleri için private gibi" diye özetledi ve kalıtım doğru kullanılırsa bu belirtece gerek kalmayacağını söyledi.
  - Ders sonrası not: Slaytta da yazdığı gibi Java'da `protected` üyeler alt sınıfların yanı sıra aynı paketteki bütün sınıflara da açıktır ("visible to package and subclasses", ekrandan, 00:35:00).
- **`static` örnekleri.** Bir araba yarışı oyununda yüzlerce `Car` nesnesi çizilecekse, her nesnede ayrı bir `tekerlekSayisi` alanı tutmak aynı değeri yüzlerce kez saklamak olur. Alan `static` yapılırsa tek bir kopya bulunur ve hiçbir nesne "benim üç tekerleğim var" diyemez. `static` metot için hoca iki benzetme verdi. Birincisi, bir askeri okulda yoklamada belli bir numara okunduğunda bütün öğrencilerin aynı cevabı vermesi geleneği. İkincisi, eski bir Türk filminde zindandaki bütün esirlerin gardiyanın "Karamurat kim?" sorusuna "Karamurat benim" diye cevap vermesi. İkisinde de aynı mesaja bütün nesneler aynı davranışla karşılık verir.
- **`System.out.println` çözümlemesi.** `System` büyük harfle başladığı için bir sınıftır (`java.lang` paketinde). `System.out` sınıf adı üzerinden erişildiğine göre `out`, `System`'in `static` bir üye alanıdır ve standart çıktıyla ilişkili bir nesnedir. `print` içeriği yazar, `println` yazdıktan sonra satır sonu ekler.
- **Atık toplayıcı ve bellek.** Hoca, varsayılan olarak bir Java uygulamasına 256 MB bellek ayrıldığını ve küçük örneklerde atık toplayıcının devreye girdiğini görmenin zor olduğunu söyledi. Bu yüzden `finalize` ile deney yapmayı önermedi.
  - Ders sonrası not: Güncel JVM'lerde varsayılan en büyük yığın (heap) boyutu sabit 256 MB değildir. Büyük olasılıkla fiziksel belleğin dörtte biri gibi makineye bağlı bir değerdir ve `-Xmx` seçeneğiyle ayarlanır. `finalize` de Java 9'dan beri kullanımdan kaldırılmış (deprecated) durumdadır.
- **Varsayılan kurucuyu kim ekler?** Hoca, sınıfa hiç kurucu yazılmazsa varsayılan kurucuyu Java sanal makinesinin bayt koda eklediğini söyledi.
  - Ders sonrası not: Varsayılan kurucuyu derleme sırasında derleyici (`javac`) ekler, çalışma sırasında JVM eklemez.
- **`Car` örneğinin son hali ve çıktısı** (ekrandan, 02:35:00 ve 02:45:00). Eclipse'te `hafta02` paketinde yazılan kod:

```java
package hafta02;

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
    public void introduceSelf() {
        System.out.println("My license plate is " + this.getPlate());
    }
    public static void main(String args[]) {
        Car aCar = new Car("34 RA 440");
        aCar.introduceSelf();
        aCar.setPlate("06 ANK 06");
        aCar.introduceSelf();
    }
}
```

  - Çıktı (ekrandan, 02:25:00): `My license plate is 34 RA 440` ve `My license plate is 06 ANK 06`. Kod, ajan tarafından `java` ile tek dosya kaynak kodu modunda çalıştırıldı ve aynı çıktıyı verdi.
  - `introduceSelf` içindeki ifade dört biçimde yazılabilir: `plate`, `this.plate`, `getPlate()`, `this.getPlate()`. Hoca, sıralama şemasında ayrıntı göstermek için getter'lı biçimi seçti.
  - Hata ayıklayıcıda (debug) iki farklı `Car` nesnesinin farklı kimlikleri (`id=21`, `id=23`) görüldü. Aynı plakaya sahip olsalar bile bunlar bellekte farklı nesnelerdir (ekrandan, 02:45:00). `anotherCar = aCar;` atamasından sonra ise iki referans aynı nesneyi gösterir ve birindeki değişiklik ötekinden de görülür.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
