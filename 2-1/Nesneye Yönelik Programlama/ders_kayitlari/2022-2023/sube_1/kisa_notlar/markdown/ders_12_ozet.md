# Ders 12 Çalışma Özeti

## Genel Konular

- Veri yapılarının kısa tekrarı
  - Önceki derste işlenen veri yapıları hatırlatıldı: dizi, `LinkedList`, `ArrayList`, `Vector`, `HashMap`, `Hashtable`.
  - `Vector`, `ArrayList` ile aynı işlevleri sunar; farkı iş parçacığı güvenli (thread-safe) olmasıdır. Aynı ilişki `Hashtable` ile `HashMap` arasında da vardır. Çok iş parçacıklı programda güvenli olanlar tercih edilir.
- İstisna yönetimi (exception handling)
  - Amaç: program çalışırken oluşan hataların (kullanıcı girdisi, dosya sistemi, bellek vb.) programı tamamen durdurmasını engellemek; kullanıcıya bilgi vermek ya da önleyici işlem yapmak.
  - Java'da her istisna türü bir sınıfla modellenir. Sınıf ağacı (ekrandan, 00:25:00): `Throwable` en üstte; altında `Error` ve `Exception`; `Exception` altında `IOException` ve `RuntimeException`.
  - Denetlenen (checked) ve denetlenmeyen (unchecked) istisnalar: `Error` ve `RuntimeException` denetlenmez; `IOException` denetlenir.
  - Denetlenen istisna ya `try-catch` ile yakalanmalı ya da metot imzasında `throws` ile çağırana bırakılmalıdır.
  - `try` bloğuna hata üretebilecek kod, `catch` bloğuna hata anında çalışacak kod yazılır. Birden çok `catch` olabilir; hata türüne uyan tek bir `catch` çalışır.
  - `finally` bloğu hata olsa da olmasa da çalışır; kaynakları kapatmak (temiz çıkış) için kullanılır.
  - Her istisna sınıfında `printStackTrace()` metodu bulunur; hata hakkındaki ayrıntıları konsola yazar.
  - Kendi istisna sınıfımızı var olan bir istisna sınıfını genişleterek yazabiliriz; yapıcıda `super(...)` çağrılır.
  - `throw new ...` ile istisnayı programcı kendisi fırlatabilir.
- Tür dönüşümü (typecasting)
  - Alt sınıf nesnesi, üst sınıf beklenen her yerde kullanılabilir; bu dönüşüm güvenli ve otomatiktir.
  - Ters yöndeki dönüşüm (arayüzden nesnenin sınıfına, üst sınıftan alt sınıfa) güvensizdir ve elle yapılır.
  - Elle dönüşümden önce `instanceof` ile tür denetlenmelidir.
  - Market rafı örneği: `Item` arayüzü, onu gerçekleyen `Food` ve `Electronics` sınıfları; `LinkedList<Item>` içinde ikisi birlikte tutulur.
  - `Calendar` ve `Date` sınıflarının kullanımı.
- Dosyalarla çalışma
  - İki işlem grubu: dosya yönetimi (oluşturma, silme, yeniden adlandırma) ve giriş/çıkış (I/O) işlemleri (okuma, yazma).
  - Hocaya göre dosyayla ilgili istisnalar denetlenen istisnalardır; kod `try-catch` içine alınmalıdır (listedeki `SecurityException` ise `RuntimeException` alt sınıfıdır, yani denetlenmez).
  - `java.io.File` sınıfı ve metotları.
  - Akışlar (streams): ikili veri için `InputStream`/`OutputStream`, metin için `Reader`/`Writer`.
  - Nesne yazma için `ObjectOutputStream` + `FileOutputStream`, nesne okuma için `ObjectInputStream` + `FileInputStream` zincirlenir.
  - Serileştirme (serialization) ve ters serileştirme (deserialization); `Serializable` arayüzü ve `serialVersionUID`.
  - `Arkadas` örneği: dizi ile ve bağlı liste ile nesneleri dosyaya yazma ve geri okuma.

## Hocanın Özellikle Vurguladığı Kısımlar

- `try-catch` yapısı çok önemlidir
  - Hoca, `try-catch` ve istisna yönetiminin final sınavında kesinlikle karşılaşılacak bir konu olduğunu söyledi; web sitesindeki kodlarla yeterince örnek çalışılmasını önerdi.
- Denetlenen istisna mutlaka ele alınmalıdır
  - `IOException` ve onu genişleten her sınıf (örneğin kendi yazdığımız `ImpossibleInfo`) denetlenen istisnadır. Ya `try-catch` içine alınır ya da metot `throws` ile tanımlanır; ikinci durumda metodu çağıran yer `try-catch` kullanmak zorundadır.
- Tür dönüşümünden önce mutlaka `instanceof` ile kontrol
  - Kontrol yapılmadan bir `Electronics` nesnesi `Food` türüne dönüştürülmeye çalışılırsa tür dönüşümü hatası alınır.
- `File` nesnesi oluşturmak diskte dosya oluşturmak değildir
  - Gerçek dosya ancak `createNewFile()` (klasör için `mkdir()`/`mkdirs()`) çağrılınca oluşur.
- Bağlı liste dosyaya yazılırken içindeki her nesne serileştirilebilir olmalıdır
  - Aksi halde hata alınır.
- Dosyadan okunan nesnenin türünü yazan bilir
  - Dosyaya önce `Integer`, sonra `Arkadas` nesneleri yazıldığı bilindiği için okurken güvenle bu türlere dönüştürülür.

## Kısa Tekrar Notları

- `Throwable` → `Error` (unchecked), `Exception` → `IOException` (checked), `RuntimeException` (unchecked).
- Unchecked örnekleri: sıfıra bölme, `null` referans üzerinden metot çağrısı (`NullPointerException`), dizide olmayan indis (`IndexOutOfBoundsException`).
- `try { ... } catch (XException e) { ... } finally { ... }`; `finally` normalde her durumda çalışır.
- `metot(...) throws XException` → hata çağıran yerde ele alınır.
- Kendi istisnan: `class ImpossibleInfo extends IOException { ImpossibleInfo(String m) { super(m); } }`.
- `@SuppressWarnings("serial")`: `serialVersionUID` tanımlanmayan serileştirilebilir sınıfta uyarıyı bastırır.
- Yukarı dönüşüm otomatik, aşağı dönüşüm elle: `if (item instanceof Food) ((Food) item).isExpired();`.
- `Calendar.getInstance()` bugünün tarihini verir; `add`, `set`, `getTime()` ile `Date` elde edilir; `Calendar.MONTH` için 0 = Ocak.
- `File` metotları: `exists`, `isFile`, `getParentFile`, `getCanonicalPath`, `canRead`, `canWrite`, `createNewFile`, `mkdir`, `mkdirs`, `renameTo`, `delete`; `boolean` dönenler başarıda `true` verir.
- İkili dosya: hızlı, verimli, insan okuyamaz. Metin dosyası: daha yavaş, insan okuyabilir.
- Sıralı erişim baştan okur; rastgele erişim doğrudan bir konuma gider.
- Yazma: `new ObjectOutputStream(new FileOutputStream(ad))` + `writeObject`; okuma: `new ObjectInputStream(new FileInputStream(ad))` + `readObject` + tür dönüşümü.
- Serileştirilecek sınıf `java.io.Serializable` arayüzünü gerçekler ve `private static final long serialVersionUID` tanımlar.
- Okuma kodunda `ClassNotFoundException` ve `IOException` yakalanır.

## Detaylı Açıklamalar

### İstisna yönetimi

İstisna yönetiminin amacı, çalışma sırasında oluşan bir hatanın programı tamamen durdurmasını önlemektir. Hata kullanıcının girdisinden, üzerinde çalışılan dosyadan ya da bellekten kaynaklanabilir. Böyle bir durumda kullanıcıya bilgi verilir ya da programın çalışmaya devam etmesi için önleyici bir işlem yapılır.

Java'da istisna sınıfları, veri yapısı sınıfları gibi çekirdek kütüphanede hazır bulunur ve bir kalıtım ağacı oluşturur (ekrandan, 00:25:00). `java.lang.Error` programın dışındaki, örneğin Java Sanal Makinesi ya da çalışma ortamıyla ilgili hataları temsil eder ve genellikle ele alınmaz. `java.lang.RuntimeException` denetlenmeyen bir istisnadır: sıfıra bölme, `null` referans üzerinden metot çağırma ve dizide olmayan bir indise erişme bu gruptadır. Bunlar `try-catch` içine alınmak zorunda değildir, ama alınırsa program çalışmayı sürdürebilir. `IOException` ise denetlenen istisnadır ve mutlaka ele alınmalıdır.

<!-- BELİRSİZ: Hoca Throwable için "interface, so class, abstract class" dedi; Throwable Java'da somut (abstract olmayan) bir sınıftır. -->

Genel yapı (ekrandan, 00:30:00):

```java
try {
    /* error-prone methods */;
}
catch( AnException e ) {
    /* Dealing with error */
}
```

Programcı denetlenen bir istisnayı o metotta ele almamayı seçebilir; ama sonunda biri onu ele almak zorundadır. Bu durumda o "biri", metodu çağıran yerdir:

```java
aMethod(...) throws AnException {
    /* error-prone methods */
}
```

Slayttaki örnek (ekrandan, 00:35:00) bir dosyadan şekilleri okuyup çizen bir metottur. Dosya erişimi `IOException` fırlatabildiği için kod `try` bloğundadır; `catch` bloğunda hata mesajı ve `e.toString()` yazdırılır, `e.printStackTrace()` çağrılır ve `System.exit(1)` ile çıkılır; `finally` bloğunda `graphics.releaseSources()` ile kaynaklar bırakılır.

- **Ders sonrası not:** Hoca `System.exit(1)` çağrılsa bile `finally` bloğunun "ne olursa olsun" çalışacağını söyledi (slaytta da `//Multithreaded, allows finally to be run` yorumu var). Doğrusu: `System.exit()` JVM'i durdurur ve aynı iş parçacığındaki `finally` bloğu çalışmaz. Bu, `catch` içinde `System.exit(1)` çağıran küçük bir programla JDK 25'te denendi; `finally` içindeki satır yazdırılmadı.

Kendi istisna sınıfımız var olan bir sınıfı genişletir. `IOException` genişletilirse yeni sınıf da denetlenen istisna olur. Yapıcıların ilk satırında `super(...)` ile üst sınıfın yapıcısı çağrılır. Bir metot beklenmeyen bir durumda istisnayı kendisi fırlatabilir (ekrandan, 00:40:00):

```java
public class AProgram {
    public void processFile ( ) throws MyFileFormatException{
        some_statements();
        if( an_unexpected_situation )
            throw new MyFileFormatException("... happened");
    }
}
```

`Person` örneğinde (ekrandan, 00:45:00) `setAge` metodu yaş 0'dan küçük ya da 150'den büyükse `ImpossibleInfo` fırlatır ve imzasında `throws ImpossibleInfo` vardır. `ImpossibleInfo`, `IOException` sınıfını genişletir ve üzerinde `@SuppressWarnings("serial")` notu bulunur. Test sınıfında `Scanner` ile ad ve yaş alınır; `setAge` çağrısı `try` içindedir, `catch` hatayı yazar, `finally` `Scanner` nesnesini kapatır. Bu sınıflar ajan tarafından eksik kısımları tamamlanarak derlendi ve çalıştırıldı: 25 girişinde kişi bilgisi, 200 girişinde `Impossible age: 200` yazdı.

### Tür dönüşümü

Kalıtım kuralına göre alt sınıfın bir örneği, üst sınıfın beklendiği her yerde kullanılabilir (ekrandan, 00:50:00). Özelden genele dönüşüm bilgi kaybı olmadan otomatik yapılır. Ters yöndeki dönüşüm risklidir ve elle yapılır; buna Java'da "type casting" denir. Elle dönüşüm iki yönde yapılabilir: arayüzden nesnenin sınıfına ve üst sınıftan alt sınıfa. Bu işlem güvensiz olduğu için önce kontrol gerekir.

Market rafı örneğinde `Item` bir arayüzdür; `Food` ve `Electronics` onu gerçekler. `MarketShelf` sınıfı ürünleri `LinkedList<Item>` içinde tutar, yapıcıda listeyi oluşturur, `doesExist` ile ürünün listede olup olmadığına bakar, `addItem` ile ürün yoksa ekler. `printExpiredItems` metodu (ekrandan, 00:55:00):

```java
public void printExpiredItems( ) {
    boolean hasExpiredItem = false;
    System.out.println("Expired item(s): ");
    for( Item item : items ) {
        if( item instanceof Food )
            if( ((Food)item).isExpired() ) {
                hasExpiredItem = true;
                System.out.println(item);
            }
    }
    if( hasExpiredItem == false )
        System.out.println("All items are fresh!");
}
```

`main` metodunda (ekrandan, 01:00:00) `Calendar.getInstance()` ile bugünün tarihi alınır, `cal.add(Calendar.DAY_OF_MONTH,1)` sonrası `future`, `YEAR` 2010, `MONTH` 0 (Ocak), `DATE` 13 yapıldıktan sonra `past` tarihi elde edilir. Rafa geçmiş ve gelecek tarihli iki `Food` ile bir `Electronics` eklenir. `Food.isExpired()` (ekrandan, 01:05:00) `new Date()` ile bugünü alır ve `expireDate.before(today)` ise `true` döndürür.

- **Ders sonrası not:** Hoca `cal.add(Calendar.DAY_OF_MONTH, 1)` için "ayın günü 1 olacak" dedi; `add` gün değerini 1 yapmaz, tarihe bir gün ekler (yarın). Ayrıca slayttaki `main` metodu `shelf.checkForExpiration()` çağırıyor, oysa gösterilen metodun adı `printExpiredItems()`; büyük olasılıkla slaytta ad uyuşmazlığı var. Kod `printExpiredItems()` ile derlenip çalıştırıldığında yalnız 13 Ocak 2010 tarihli yiyecek listelendi.

### Dosyalarla çalışma

Dosya işlemleri iki gruba ayrılır (ekrandan, 01:20:00): dosya yönetimi ve I/O işlemleri. İlgili istisnalar: `java.io.IOException`, `java.io.EOFException` (dosya ya da akış sonuna beklenmedik biçimde ulaşıldı), `java.io.FileNotFoundException` (dosya verilen yolda yok), `java.lang.SecurityException` (güvenlik kısıtı yüzünden işlem yapılamıyor). I/O işlemleri yalnız dosyalarla değil TCP soketleri, web sayfaları ve konsolla da yapılır; bu yüzden dosya işlemlerinden ayrılmış ve hepsi için aynı biçimde kodlanmıştır.

`File` nesnesi oluştururken dosya adı ve gerekirse yol verilir. Yol verilmezse dosya programın çalıştığı klasörde aranır/oluşturulur. Yol tam (mutlak) ya da göreli olabilir; klasör ayırıcısı işletim sistemine göre değişir (Windows'ta `\`, Unix'te `/`).

Akış örneklerinde (ekrandan, 01:30:00) kaynak dosyadan programa ve programdan hedefe (sink) akan nesneler gösterildi. Nesne okumak için `FileInputStream` baytları okur ve `ObjectInputStream`'e verir; o da nesneyi kurup `readObject()` ile programa verir. Yazarken nesne `ObjectOutputStream`'e verilir, o da `FileOutputStream` aracılığıyla dosyaya yazar. Nesneyi dosyaya yazmak serileştirme, dosyadan nesneye çevirmek ters serileştirmedir.

`Arkadas` sınıfı (ekrandan, 01:35:00) `java.io.Serializable` arayüzünü gerçekler, `private static final long serialVersionUID = 1L;` tanımlar ve `isim`, `telefon`, `ePosta` alanlarıyla bunların get/set metotlarını ve `toString` metodunu içerir. `serialVersionUID`, sınıfın zamanla değişen sürümlerinden yazılmış nesneleri ayırt etmeye yarar ve nesneyle birlikte dosyaya yazılır.

`ArkadasOlustur` (ekrandan, 01:45:00) kullanıcıdan arkadaş sayısını alır, bir `Arkadas` dizisi oluşturur, döngüde her arkadaşın adını, telefonunu ve e-posta adresini sorar. Ardından dosyaya önce arkadaş sayısını bir `Integer` nesnesi olarak, sonra her `Arkadas` nesnesini yazar. `ArkadasGoster` (ekrandan, 01:50:00) önce `Integer` okur, sonra o kadar `Arkadas` nesnesini okuyup yazdırır. Bağlı liste sürümünde (ekrandan, 01:55:00) sayı yazmaya gerek kalmaz: `yazici.writeObject(arkadaslar)` ile bütün liste ve içindeki nesneler tek seferde yazılır, okurken `LinkedList<Arkadas>` türüne dönüştürülür. Hem dizi hem bağlı liste sürümü ajan tarafından küçük bir veriyle derlenip çalıştırıldı; okunan kayıtlar yazılanlarla aynı çıktı.

- **Ders sonrası not:** Hoca `ClassNotFoundException` için önce "dosya yok", sonra "tür dönüşümüyle ilgili" dedi. Doğrusu: `readObject()` okunan nesnenin sınıfını bulamazsa `ClassNotFoundException` fırlatır; hatalı tür dönüşümü ise `ClassCastException` verir. Dosyanın bulunamaması `FileNotFoundException` (bir `IOException`) ile bildirilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
