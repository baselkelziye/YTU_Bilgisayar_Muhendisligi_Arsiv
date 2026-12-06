# Ders 10 Çalışma Özeti

## Genel Konular

- Typecasting (tür dönüştürme) ve sınıf hiyerarşisi
  - Slayt maddeleri (ekrandan, 00:10:00): "An instance of a sub class can be used wherever an instance of its super class is expected" (Type-Safe Operation); "We can convert a specific object to a more general one without loosing any information"; elle (manual) cast kuralları: "From the interface to the class of the object", "From the super class to the sub class".
  - Alt sınıf nesnesinin üst sınıf türüyle tanımlanması (örneğin bir sekreter nesnesinin `Employee` türüyle tutulması) şimdiye kadar örneklerde sürekli yapılan, tür güvenli (type-safe) bir işlemdir.
  - Üst sınıf daha az bilgi taşır, alt sınıf ek bilgiler taşır. Özelden genele dönüşümde bilgi kaybı olmaz.
  - Ters yöndeki dönüşüm (arayüzden nesnenin sınıfına, üst sınıftan alt sınıfa) elle yazılan cast ile yapılır. Her tür her türe cast edilemez.
- Typecasting örneği: `MarketShelf`, `Item`, `Food`, `Electronics`
  - UML (ekrandan, 00:15:00): `Item` bir arayüzdür (`«interface»`). `Food` ve `Electronics` bu arayüzü gerçekler (kesikli çizgi, içi boş üçgen uç).
  - `Food`: `- expireDate : Date`, `+ Food(expireDate : Date)`, `+ getExpireDate() : Date`, `+ isExpired() : boolean`.
  - `Electronics` sınıfının alanları ve metotları diyagramda gizlenmiştir (gösterilmemesi, olmadığı anlamına gelmez). Notlar: "electronics do not expire", "some methods excluding expiration operations".
  - `MarketShelf`: `- items : LinkedList<Item>`, `+ addItem(Item) : boolean`, `+ doesExist(Item) : boolean`, `+ printExpiredItems()`. `MarketShelf` ile `Item` arasında `1` – `*` çokluklu association vardır (bir rafta birden çok ürün bulunur).
  - `printExpiredItems()` her `Item`'ı dolaşır; `instanceof Food` ile ürünün yiyecek olup olmadığını sınar, yiyecekse `(Food) item` biçiminde cast edip `isExpired()` metodunu çağırır.
  - `Electronics`'e cast edilip `isExpired()` çağrılsaydı derleyici, bu sınıfta böyle bir metot olmadığı için hata verirdi.
- Tarih ile ilgili sınıflar (`Date`, `Calendar`)
  - Bilgisayar sistemlerinde zaman, 1 Ocak 1970'ten bu yana geçen milisaniye sayısı olarak (uygun bir tamsayı türünde) saklanır; yıl, ay, gün, saat gibi parçalara bir metotla ayrılır.
  - `Date` ve `Calendar` sınıfları birbirlerinin özelliklerini kullanarak dönüştürülebilir; bu da bir tür casting örneğidir. <!-- BELİRSİZ: Calendar–Date örnek kodunun slaytı karelerde yok; yalnız altyazıdan alındı. -->
  - `Date` nesnelerinde `before` ile bir tarihin diğerinden önce olup olmadığı karşılaştırılır (`isExpired` içinde son kullanma tarihi bugünle karşılaştırılır).
  - Kullanımdan kalkan (deprecated) kurucular IDE'de işaretlenir; ileriki sürümlerde kalkmayacak kurucuları seçmek gerekir.
- Dosyalarla çalışma
  - Büyük uygulamalarda veri genellikle doğrudan dosyalarda değil, veritabanı yönetim sistemlerinde tutulur; dosya işlemleri yine de temel bir beceridir.
  - İlgili istisnalar (ekrandan, 00:25:00): `java.io.IOException` (genel G/Ç hataları), `java.io.EOFException extends IOException` (dosya ya da akış sonuna beklenmedik biçimde ulaşıldı), `java.io.FileNotFoundException extends IOException` (dosya verilen yolda bulunamadı), `java.lang.SecurityException extends java.lang.RuntimeException` (işlem güvenlik kısıtları yüzünden yapılamıyor).
  - Dosya işlemlerinde istisna olasılığı yüksektir; kodlar mutlaka `try`–`catch` (gerekirse `finally`) içine alınır.
  - Java'da dosya işlemleri iki gruba ayrılır: file management (dosya ve klasör oluşturma, yeniden adlandırma, silme, kopyalama) ve I/O operations (dosya içeriğini okuma ve yazma).
- `java.io.File` sınıfı
  - Kurucu dosya adını (yolunu) alır. Tam yol (absolute path) ya da ortam değişkenine göre göreli yol verilebilir. Yol ayırıcı Windows'ta `\`, Unix/Linux'ta `/` işaretidir; Java dizgesinde `\` kaçış karakteri olduğu için `\\` yazılır. Platformdan bağımsız kullanım için statik `File.separator` ve `File.separatorChar` vardır.
  - Klasör ve dosya adını ayrı alan kurucu da vardır; döngüyle aynı klasöre farklı adlarla çok sayıda dosya üretirken işe yarar. <!-- BELİRSİZ: kurucu imzalarının slaytı karelerde yok. -->
  - Metotlar (ekrandan, 00:30:00): `exists()`, `isFile()`, `getParentFile()`, `getCanonicalPath() throws IOException`, `canRead()`, `canWrite()`, `createNewFile()` (yalnız dosya), `mkdir()` (yalnız klasör), `mkdirs()` (gerekli üst klasörlerle birlikte), `renameTo(File newName)`, `delete()`.
  - Bu metotlar "emin misiniz?" diye sormaz; silme gibi geri dönüşü olmayan işlemlerde onayı programcının kullanıcıdan alması gerekir.
- Akışlarla (stream) G/Ç
  - Slayt (ekrandan, 00:35:00): Java'da her G/Ç kaynağı (dosya, bellek, komut satırı, ağ) bir akış olarak temsil edilir.
  - İkili (binary) G/Ç hızlı ve verimlidir ama insanca okunması zordur; metin (text) G/Ç bunun tersidir.
  - Sıralı erişimde (sequential) bir kayda ulaşmak için öncekilerin hepsinden geçilir; rastgele erişimde (random) kayda doğrudan ulaşılır. Disk dosyaları rastgele erişimlidir, ağdan gelen veri akışı değildir.
- Serileştirme (serialization) ve `transient`
  - Bir nesnenin tamamını ikili biçimde dosyaya yazmak için sınıfı `java.io.Serializable` arayüzünü gerçeklemelidir.
  - Yazma `FileOutputStream` + `ObjectOutputStream`, okuma `FileInputStream` + `ObjectInputStream` zinciriyle yapılır.
  - `transient` anahtar sözcüğüyle işaretlenen alan dosyaya yazılmaz; okunduğunda değeri yokmuş gibi gelir (`String` için `null`).
- Annotation'lar
  - `@` ile başlayan satırlar annotation'dır (ekrandan, 00:40:00). Derleyiciye, IDE'ye ya da başka programlara sınıf, alan ve metot hakkında meta bilgi verir. Örnek: uyarıları bastırmak için `@SuppressWarnings("all")` (ekrandan, 01:20:00).
- Kod örneği: `Contact`, `CreateContacts`, `ShowContacts` (Eclipse)
  - `Contact implements java.io.Serializable`; `serialVersionUID`; `name`, `phone`, `eMail` alanları (ekrandan, 01:00:00).
  - `CreateContacts` kullanıcıdan kişi sayısını ve kişi bilgilerini alır, önce kişi sayısını, sonra her `Contact` nesnesini `contacts.dat` dosyasına yazar (ekrandan, 00:50:00).
  - `ShowContacts` aynı sırayla okur: önce sayıyı `Integer`'a, sonra her nesneyi `Contact`'a cast eder ve ekrana yazar.
  - `eMail` alanı `transient` yapılınca okunan çıktıda e-posta yerine `null` görünür (ekrandan, 01:00:00).
- Inner class (iç sınıf)
  - Bir sınıfın içinde tanımlanan sınıftır; dıştakine outer class, içtekine inner class denir.
  - Inner class, outer class'ın `private` olanlar dahil bütün alanlarına erişebilir. `private` tanımlanan inner class dışarıdaki paketlerden görünmez; adı gizli kalır.
  - Örnek (ekrandan, 01:20:00): `Person` sınıfının içinde `private class Employee` (`salary` alanı, kurucu, getter/setter, `toString()` içinde outer class'ın `private name` alanı kullanılır).
  - İç sınıf nesnesi, bir dış sınıf nesnesi üzerinden oluşturulur. `main` dış sınıfın içinde ya da başka bir sınıfta olabilir.
  - Üçüncü örnekte `Person`, inner class türünden bir alan tutar ve `enlist(salary)` metoduyla bu alanı kurar; dışarıdan `Employee` hiç görünmez.
  - Thread'ler ve GUI konularında çok kullanılacaktır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Arayüz UML'de bir sınıf gibi çizilse de sınıf değildir.
- Özelden genele dönüşümde bilgi kaybı yoktur; genelden özele dönüşüm elle cast gerektirir ve önce `instanceof` ile tür sınanmalıdır.
- Dosya işlemlerinde hata olasılığı çok yüksektir; `try`–`catch` kullanmak şarttır.
- `printStackTrace()` programcı için, ekrana yazılan açıklayıcı mesaj kullanıcı içindir. Mühendis bakışıyla hata yalnız ekrana yazılmamalı; program akışı kullanıcıya başka bir dosya adı ya da konum önerecek biçimde yönlendirilmelidir.
- Dosyaya hangi sırayla ve hangi biçimde yazıldıysa aynı sırayla ve aynı biçimde okunmalıdır.
- Dosya uzantısı dosyanın türünü belirlemez; serileştirilmiş veri dosyaları genelde `.dat` diye adlandırılır.
- Silme işlemlerinde kullanıcıdan onay almak programcının sorumluluğudur.
- `transient`, güvenlik nedeniyle dosyaya yazılmaması gereken alanlar (örneğin maaş) için kullanılır.
- Uyarılar hata değildir ama dikkate alınmalıdır; bir sonraki sürümde kalkacak bir yapıyı haber veriyor olabilir.

## Kısa Tekrar Notları

- Upcasting (alt → üst): otomatik, tür güvenli, bilgi kaybı yok.
- Downcasting (üst/arayüz → alt): `(AltSinif) nesne` ile elle yapılır; önce `instanceof` ile kontrol edilir.
- `File`: `exists`, `isFile`, `getParentFile`, `getCanonicalPath`, `canRead`, `canWrite`, `createNewFile`, `mkdir`, `mkdirs`, `renameTo`, `delete`.
- İstisnalar: `IOException` → `EOFException`, `FileNotFoundException`; `SecurityException` bir `RuntimeException`'dır.
- Binary: hızlı, okunması zor. Text: yavaş, okunması kolay.
- Sequential: baştan sona; random: doğrudan. Disk rastgele, ağ akışı sıralı.
- Serileştirme: `implements Serializable`, `ObjectOutputStream(new FileOutputStream(ad))`, `writeObject`; okuma `ObjectInputStream(new FileInputStream(ad))`, `readObject` + cast.
- `transient` alan diske yazılmaz; okununca varsayılan değer gelir.
- Inner class outer class'ın `private` üyelerine erişir; `private` inner class dışarıdan görünmez.

## Detaylı Açıklamalar

- Typecasting'de temel fikir, alt sınıfın üst sınıfın her şeyini ve fazlasını taşımasıdır. Bu yüzden alt sınıf nesnesi üst sınıf türünden bir değişkende güvenle tutulabilir. Market örneğinde raftaki her şey `Item` olarak tutulur; ama son kullanma tarihi yalnız `Food` için anlamlıdır. `printExpiredItems()` bu yüzden önce `instanceof Food` ile türü sınar, sonra cast eder ve `isExpired()` çağırır (ekrandan, 00:15:00):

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

- Hoca, `Item` arayüzünü soyut sınıf olarak yeniden tasarlamayı ve hangi metotların üst tarafa taşınabileceğini düşünmeyi alıştırma olarak önerdi.
- Serileştirme örneğinde yazma kısmı şöyledir (ekrandan, 00:50:00):

```java
try {
    String fileName = "contacts.dat";
    FileOutputStream fos = new FileOutputStream(fileName);
    ObjectOutputStream yazici = new ObjectOutputStream(fos);
    yazici.writeObject( contactCount );
    for( Contact aContact : contacts )
        yazici.writeObject( aContact );
    yazici.close();
    System.out.println("The information you have entered has been successfully saved in file " + fileName);
} catch( IOException e ) {
    System.out.println("An exception has occured during writing to file.");
    e.printStackTrace();
}
input.close();
```

- Dosya adı tam yol olmadan verilirse dosya projenin çalışma klasöründe oluşur. Her çalıştırmada dosya yeniden oluşturulduğundan eski içerik silinir; var olan dosyaya ekleme yapan bir yapı ayrıca kurulmalıdır.
- Okuma tarafında önce kişi sayısı okunur, `for` döngüsü bu sayıya göre döner; her `readObject()` sonucu `Contact`'a cast edilir. Yanlış dosya adı verildiğinde `FileNotFoundException` alındı. <!-- BELİRSİZ: ShowContacts kodunun karesi yok; okuma kodu altyazıdan anlatıldı. -->
- `eMail` alanı `private transient String eMail;` yapılıp program yeniden çalıştırıldığında çıktıda ad ve telefon geldi, e-posta `null` geldi (ekrandan, 01:00:00). Hoca `int` bir alan için muhtemelen 0 döneceğini söyledi; bu doğrudur (ajan tarafından `java` ile denendi).
- Inner class örneğinde `Employee` sınıfının `toString()` metodu `return name + " " + salary;` biçimindedir; `name` outer class `Person`'un `private` alanıdır ve iç sınıftan doğrudan erişilir (ekrandan, 01:20:00).

> **Ders sonrası not:** Hoca inner class içinde statik metot tanımlanamayacağını söyledi. Bu, Java 15 ve öncesi için doğrudur; büyük olasılıkla Java 16'dan (JEP 395) itibaren inner class'larda statik üyeler tanımlanabilir. Derste görünen proje JavaSE-17 kullanıyordu (ekrandan, 00:55:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
