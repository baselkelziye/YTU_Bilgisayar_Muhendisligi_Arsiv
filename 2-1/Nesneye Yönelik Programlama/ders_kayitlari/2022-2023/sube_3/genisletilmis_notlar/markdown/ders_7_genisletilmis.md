# Ders 7 Genişletilmiş Notu: Exception Handling ve JUnit ile Birim Testi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Hatalar ve Exception Kavramı
- 2. Java'da Exception Sınıf Hiyerarşisi
- 3. try-catch Blokları
- 4. catch Bloğunda Ne Yapılmalı?
- 5. finally Bloğu ve Temiz Çıkış
- 6. throws ve throw
- 7. Kendi Exception Sınıfımızı Yazmak
- 8. Eclipse Örneği: ImpossibleInfo, Person ve TestExceptions
- 9. toString ve Override Üzerine Sorular
- 10. JUnit ile Birim Testi
- 11. Eclipse Örneği: Fowler'ın Video Kiralama Testleri
- 12. Manuel Testin Dezavantajları
- Örnek Sorular

## 1. Hatalar ve Exception Kavramı

Dersin konusu exception handling, yani hata yakalama ve ele alma sistemleri ile birim testleridir. Hoca, exception handling'in nesneye yönelik programlamada çok önemli olduğunu ve mutlaka kullanılacak yapılardan biri olduğunu vurguladı. C gibi dillerde olası hatalar `if`-`else` kontrol bloklarıyla ya da ekrana yazdırılan mesajlarla ele alınır. Java'da bu iş daha düzenli ve profesyonel bir biçimde yapılabilir.

Kodun akışında çeşitli sorunlar çıkabilir: bu sorunlar akışı bozabilir, programın mantığını bozabilir ya da programın çalışmasını tamamen engelleyebilir. Slayttaki hata kaynakları şunlardır (ekrandan, 00:15:00):

- Bugs in JVM: Java sanal makinesi sürekli güncellenir; ondan kaynaklanan sorunlar olabilir.
- Wrong input by the user: kullanıcıdan tamsayı beklerken metin girilmesi gibi.
- Buggy code written by us: sözdizimi hatası olmayan ama mantık hatası içeren kod; ilklendirilmemiş dizi, dizinin boyutundan fazla eleman koymak, yığın taşması.
- Acts of God: tek başına bir programcının kontrol edemeyeceği durumlar; internet trafiğinin her yönü, dosya erişim hakları vb. Slayt yine de "But we should be aware of them and deal with them!" der.

Hoca C ile bir karşılaştırma yaptı: 10 elemanlı bir diziye 11. elemanı koymaya çalışınca yetkisiz bellek erişimi yüzünden program sonlanabilir. Programı sonlandırmak bir seçenektir, ama başka stratejiler de geliştirilebilir. Örneğin dizi küçük olduğu için eleman eklenemiyorsa ve uygunsa dizinin boyutu büyütülüp eleman öyle eklenebilir.

"Murphy kuralları" gereği bir program hatalı çalışacaksa bunun her zaman önüne geçilemez. Hoca ağ örneği verdi: internet bağlantısı kötü olabilir, ya da programın çalıştığı ortamda VPN gerekebilir ve ağ, uygun olmayan IP'lerden gelen bağlantıları denetleyip engelleyebilir. Bunlar programcının kontrolünde olmayan ama programın çalışmasını engelleyebilecek durumlardır. Dosya erişim hakları da bu hataların en büyük sebeplerinden biridir (dosya işlemleri sonraki derste ele alınacak).

Önemli bir nokta: programda hata çıkabilecek bir yer olması, orada hatanın mutlaka oluşacağı anlamına gelmez. Ama oluşursa diye hata rutinlerini yazmak, yani o "istisnai durumu" (exception) ele almak (handle etmek) gerekir. Hataları değerlendirmenin başka yolları da vardır: bir metodun doğru çalışıp çalışmadığını anlamak için `true`/`false` döndürmesi beklenebilir ya da form bileşenleri üzerinden ekrana mesaj yazdırılabilir. Exception handling ise bu derste ilk kez görülen, hatalarla başa çıkmanın en düzenli yoludur.

## 2. Java'da Exception Sınıf Hiyerarşisi

Java'da hata türleri bir sınıf hiyerarşisi oluşturur. Slayttaki UML diyagramı şöyledir (ekrandan, 00:45:00):

```text
                Throwable
                    ^
          +---------+---------+
          |                   |
        Error             Exception
     (unchecked)              ^
                    +---------+-----------+
                    |                     |
               IOException        RuntimeException
                (checked)           (unchecked)
```

`Throwable` bir sınıftır (`java.lang` paketinde). Ondan kalıtım yoluyla `Error` ve `Exception` türer. `Exception`'dan da `IOException` ve `RuntimeException` türer. Diyagramdaki notlara göre `Error` ve `RuntimeException` unchecked, `IOException` checked'tır.

Slayttaki açıklamalar (ekrandan, 00:20:00):

- `java.lang.Error`: "indicates serious problems that a reasonable application should not try to catch". Örnekler: JVM'in iç hataları; `java.lang.UnsupportedClassVersionError`, kod farklı Eclipse/IDE sürümleri arasında taşındığında ortaya çıkabilir.
- `java.lang.RuntimeException`: "This is mostly caused by our buggy code". Örnekler: `java.lang.NullPointerException` (ilklendirilmemiş bir nesneyi kullanmaya çalışmak), `java.lang.IndexOutOfBoundsException` (dizide olmayan bir elemana erişmeye çalışmak).

`Error`, programın akışını bizim müdahale edemeyeceğimiz biçimde bozan olaylardır; bunları handle etmek bile mümkün olmayabilir. Hoca `UnsupportedClassVersionError` için geriye uyumluluğu hatırlattı: Java'da yazılan kod genelde sonraki sürümlerde de çalışır, ama bunun da sınırları vardır ve uyumsuzluk varsa bu hata ile bildirilir.

`RuntimeException`'ların çoğu bizim hatalı kodumuzdan gelir. `NullPointerException`'ın en büyük sebebi bir nesneyi kurucusuyla oluşturmadan (ilklendirmeden) kullanmaktır. `IndexOutOfBoundsException` ise 10 elemanlı bir dizinin 11. elemanına yazmak ya da 17. elemanını okumak gibi taşma durumlarında çıkar. Sıfıra bölme de bir çalışma zamanı hatasıdır.

`IOException`'lar `java.io` paketindedir. Giriş-çıkış birimlerinden gelir: komut satırından okunan veriler, ama daha çok dosyadan okuma/yazma ve internetten gelen verinin doğru biçimde gelip gelmediği ya da hiç gelip gelmediği. Bu exception'larda programın akışını programcı kendisi yönlendirmelidir. `RuntimeException`'lar `java.lang`'ın, `IOException`'lar `java.io`'nun altındadır.

Checked ve unchecked ayrımı ders sırasında bir öğrenci sorusu üzerine ayrıca açıklandı; bkz. Örnek Sorular.

## 3. try-catch Blokları

Hatalar `try`-`catch` blokları içinde ele alınır. Slayttaki şablon (ekrandan, 00:25:00):

```java
try {
    /* error-prone methods */;
}
catch( AnException e ) {
    /* Dealing with error */
}
```

Hatalı çalışma ihtimali olan kod `try` bloğunun içine yazılır. Bu tek satır olmak zorunda değildir; 10 satırlık bir blok, başka sınıfların metotlarını çağıran karmaşık bir iş olabilir. `try` "bunu çalıştırmayı dene" demektir. Kod hatasız çalışırsa `try`-`catch` hiç yokmuş gibi davranılır. Hata çıkarsa `catch` bloğuna gelinir.

`catch` bloğunda hangi tür hatanın yakalanacağı belirtilir: matematiksel bir hata, `NullPointerException`, `IOException` vb. Exception tipleri için kendi sınıflarımızı da yazabiliriz (bkz. Bölüm 7). `catch` içinde exception sonucu ne yapılması gerekiyorsa o yapılır. Hocanın örneği: bir bölme işleminde sıfıra bölme hatası alınırsa sonucun atanacağı değişkene 0 değeri verilebilir. Ya da kullanıcıya bir uyarı mesajı verilip programın akışına devam edilir.

> **Hocanın vurgusu:** `try` bloğu çalıştırılamadığında `catch` bloğu çalışır ve ardından program kaldığı yerden devam eder. `try`-`catch` olmasaydı hata oluşur ve program orada çalışmayı sonlandırırdı, nasıl ilerleyeceğini bilemezdi.

Yazılan kodda birden fazla türde hata olabilir: aynı blokta `NullPointerException`, sıfıra bölme gibi matematiksel exception'lar ve `IOException` alma ihtimali bulunabilir. Bu durumda birden fazla `catch` bloğu yazılır ve her biri için ayrı davranış tanımlanır: `NullPointerException` gelirse şunu yap, `IOException` gelirse bunu yap. Slayt bunu "It is possible to handle multiple exceptions as well" diye verir (ekrandan, 00:30:00).

<!-- BELİRSİZ: Birden çok catch bloğunun slayttaki kod örneği karede animasyon nedeniyle görünmüyor; yalnız başlık satırı okunuyor. -->

## 4. catch Bloğunda Ne Yapılmalı?

Slayt (ekrandan, 00:35:00):

- "What should I do in a catch block?"
  - "Inform the user about the error with the `e.printStackTrace()` method."
  - "Log this error"

Exception nesnesinin `printStackTrace()` metodu hatanın bilgilerini ve izini yazdırır. Bunun yanında `System.out.println` ile kullanıcının anlayabileceği bir dilde mesaj da yazdırılabilir.

Hoca burada kılavuzlarda bile "kullanıcıya hatanın ne olduğunu yazdır" dendiğini, ama yıllardır bu işle uğraşan biri ve bir son kullanıcı olarak bunu kesinlikle önermediğini söyledi. Geliştirme ve test sırasında yığın izini yazdırmak çok mantıklıdır; ama ürün son kullanıcıya çıktığında hata mesajını ekrana basmak yanlıştır.

Bankacılık örneği: kullanıcı para göndermek için bir modüle tıklar ve ekranda "NullPointerException" yazar. Kullanıcı bunun ne demek olduğunu, parasının nerede olduğunu bilemez. Benzer şekilde "session timeout" mesajı da kullanıcıya işleminin gerçekleşip gerçekleşmediğini söylemez. Programcı için bu uyarılar çok değerlidir: session süresini uzatmak ya da timeout olduğunda kullanıcıyı daha iyi bilgilendirmek gerektiğini gösterir. Kullanıcıya ise şöyle bir mesaj verilmelidir: "İşleminiz gerçekleştirilememiştir. Verilen süre içinde işlem gerçekleştirilemediğinden hesabınızdan herhangi bir para aktarımı yapılmamıştır. Bir süre sonra tekrar deneyiniz." Hoca, hata mesajının hangi sınıfın hangi satırında ne olduğunu gösteren kısmının kullanıcıya gösterilmesinin hiçbir gereği olmadığını; bir ATM ekranında uzun bir hata çıktısı görmenin de aynı sorunu taşıdığını anlattı.

> **Hocanın vurgusu:** `catch` içinde ekrana mesaj yazarken muhatap olunan kitlenin bu konularda hiçbir bilgisi olmadığını düşünerek hareket edin; uyarı yazılacaksa kullanıcının anlayacağı dilde yazılmalıdır.

Dosya örneğinde fark şöyledir: `e.printStackTrace()` teknik olarak "file not found" benzeri bir bilgi verir. Kullanıcıya ise "Verdiğiniz dosya yolunda aradığım dosyayı bulamadım, dosya yolunun doğru olup olmadığını kontrol edin" gibi bir mesaj yazılmalıdır.

### 4.1 Loglama

Hoca `catch` içinde hatanın logunu almanın önemini ayrıca vurguladı. Program çalışırken hatalarla karşılaşılıyorsa programı geliştiren firmanın bunu bilip düzeltmesi gerekir; bu da loglarla olur. Hata logları geliştiricinin sunucusuna gönderilir (programlar bazen "hata raporunu gönderelim mi" diye sorar), geliştiriciler inceler ve güncelleme çıkarır. Hocaya göre aslında hata olsa da olmasa da programın bütün akışında log tutulmalıdır: bilgi güvenliği için ve günümüzde büyük veri ve yapay zeka uygulamaları için. Örneğin e-ticaret siteleri farenin bir ürünün üzerine gelip gelmediğini bile kaydedip işleyebilir.

## 5. finally Bloğu ve Temiz Çıkış

Slaytın devamı (ekrandan, 00:35:00):

- "If this is a very serious error, you may release some resources and make a 'clean exit' in the finally block."
  - "Scopes of the try block and the finally block are different. Therefore you cannot access the temporary variables/objects defined in the try block from the finally block. Plan your 'clean exit' accordingly."
  - "The finally block executes whether an exception is thrown or not."

Yapı şöyledir: bir `try` bloğu, bir ya da daha fazla `catch` bloğu ve en sonda bir `finally` bloğu. `finally`, hata alınsa da alınmasa da kod çalıştıktan sonra mutlaka çalıştırılmak istenen işler içindir; buna "clean exit" (temiz çıkış) denir.

En tipik kullanım dosya işlemleridir: bir dosya açılır, içindeki yazılar okunur, onlara göre bir iş yapılır. Dosya bulunamazsa bir "file not found" türü exception alınır ve handle edilir. Dosya açılmış ama veriler bir diziye aktarılırken `NullPointerException` alınmış olabilir; o da handle edilir. Ya da her şey sorunsuz yapılmıştır. Hangisi olursa olsun, en sonda dosyayı kapatan komut `finally` içine yazılır: `try` çalışsa da `catch` çalışsa da `finally` kesin olarak çalışır.

Slayttaki dosya örneğinde bir metot dosya işlemi yaptığı için kodu `try` içine alır; `catch (IOException e)` ile `IOException` sınıfından bir `e` nesnesi yakalanır, `finally` içinde ise okuma-yazma için kullanılan nesne kapatılarak kaynaklar serbest bırakılır.

<!-- BELİRSİZ: Dosya işlemli finally örneğinin slayt kodu karelerde görünmüyor; yapı hocanın anlatımından aktarıldı. -->

## 6. throws ve throw

Programcı checked bir exception kullanıyorsa bunu metodun içinden de bildirebilir. Hata çıkabilecek satırlar bir metodun içindeyse ve metot patlayacaksa metot hata verir, yani exception üretir. Bu durumda metodun prototipi yazıldıktan sonra `throws` anahtar sözcüğü ve metodun üretebileceği exception tipi yazılır. Metodu çağıran taraf da bu exception'ı `catch` bloklarıyla handle eder.

Slayt (ekrandan, 00:40:00): "Throwing an exception: If something terrible may happen during your code, you can throw an exception".

Programın akışında `try`-`catch` dışında, hatanın olduğunu programcının kendi kontrolüyle anlayabileceği durumlar vardır. Hocanın örnekleri:

- Bir `B` değişkeninin program mantığı gereği hiçbir zaman 3 değerini almaması gerekiyordur.
- Sayılar büyükten küçüğe sıralanmıştır ve en küçük sayının belli bir değerin altında olmaması gerekir.
- 18 yaşından küçüklerin yapamayacağı bir iş için tutulan listede 18 yaşından küçük kimse olmamalıdır.

Bunlar program için istisnai, hatalı durumlardır ve bunları programcı kendisi handle etmelidir: bir `if` ile koşul kontrol edilir ve `throw new ...` ile kendi ürettiğimiz exception fırlatılır. Exception sınıfının içinde de o durumda yapılacak işler yazılabilir. 18 yaş örneğinde hoca bir hastane senaryosu anlattı: kişi 18 yaşından küçükse velisinin bilgileri başka bir veritabanından bulunur ve veliye durumu bildiren bir mesaj gönderilir.

## 7. Kendi Exception Sınıfımızı Yazmak

Java'da kendi exception sınıfımızı yazabiliriz. Hoca bunu güzel bir özellik olarak niteledi: "burada olsa olsa şöyle bir hata alınır" diye öngörülen durum için özel bir tür tanımlanabilir.

- Yazılmak istenen exception checked ise `IOException` sınıfından kalıtımla türetilir (`extends`).
- Unchecked ise `RuntimeException`'dan türetilir.

Hoca iki şeyi ayırdı: bir sınıfın 10 metodundan biri `IOException` alabiliyorsa o metodun prototipinden sonra `throws IOException` yazılır. Kendi exception sınıfını yazmak ise farklıdır: burada yeni bir exception türü tanımlanır ve bu tür ortaya çıktığında nasıl davranılacağı söylenir.

Slayttaki örnekte yeni sınıfın kurucusu üst sınıfın kurucusuyla aynı prototipe sahiptir ve `super` ile üst sınıftakilerin çalışması sağlanır. Ayrıca ek bir kurucu daha vardır; hata oluştuğunda ekrana bir mesaj yazdırmak ya da başka işler yapmak isteniyorsa bunlar bu kurucunun içine yazılır.

<!-- BELİRSİZ: Kendi exception sınıfının slayttaki kodu karede görünmüyor; hoca ek kurucunun Java/JDK 5 öncesiyle ilgili bir notunu okudu, ayrıntısı altyazıdan net çıkmıyor. -->

## 8. Eclipse Örneği: ImpossibleInfo, Person ve TestExceptions

Hoca konuyu Eclipse'te çalışan bir örnekle gösterdi. `nyp09` paketinde dört dosya vardır: `ExceptionExample01.java`, `ImpossibleInfo.java`, `Person.java`, `TestExceptions.java` (ekrandan, 00:50:00). Hoca kodda görülecek `@` ile başlayan annotation'ların (örneğin serileştirmeyle ilgili olan) sonraki haftalarda anlatılacağını, şimdilik dikkate alınmamasını söyledi.

### 8.1 ImpossibleInfo sınıfı

Ekrandaki kod (ekrandan, 00:50:00):

```java
package nyp09;
import java.io.IOException;
/* @home: Check the needed additions
 * if we had extended this exception
 * from java.lang.RuntimeException
 */
@SuppressWarnings("serial")
public class ImpossibleInfo extends IOException {
    public ImpossibleInfo( String errorMessage ) {
        super( errorMessage );
    }
}
```

<!-- BELİRSİZ: Kurucu satırı ve super çağrısı karede ipucu kutusuyla kısmen örtülü; görünen parçalar ve hocanın anlatımıyla tamamlandı. -->

Sınıfın adı "böyle bir bilgi olamaz" anlamında `ImpossibleInfo`'dur ve `IOException`'dan türetilmiştir, yani checked bir exception'dır. Kurucusu bir `String` alır ve onu `super` ile üst sınıfa (`IOException`) verir. Hoca bunu, üst sınıftaki bir hata mesajı alanının `super` ile ayarlanması diye açıkladı: kendi sınıfımızda `this.errorMessage = errorMessage` yazmak yerine bu iş üst sınıfa yaptırılır. `ImpossibleInfo` `IOException`'dan türediği için onun bütün metotlarına sahiptir ve onları kullanabilir. `IOException`'ın `java.io` paketinde olduğuna dikkat edilmelidir (bu yüzden `import java.io.IOException;` satırı vardır).

### 8.2 Person sınıfı

Ekrandaki kod (ekrandan, 00:55:00, 01:05:00):

```java
package nyp09;

public class Person {
    private String name;
    private int age;

    public Person( String name ) throws ImpossibleInfo {
        setName(name);
        //this.name = name;
    }

    public String getName( ) {
        return name;
    }

    public int getAge( ) {
        return age;
    }

    public String toString() {
        return getName() + " " + getAge( );
    }

    public void setName( String isim ) throws ImpossibleInfo {
        if( isim.length() < 5 )
            throw new ImpossibleInfo("İsim çok kısa: " + isim );
        this.name = isim;
    }

    public void setAge( int age ) throws ImpossibleInfo {
        if( age < 0 || age > 150 )
            throw new ImpossibleInfo( "Impossible age: " + age );
        this.age = age;
    }
}
```

`setName` satırının yanında kod içinde kısa bir örnek isim yorumu da vardır (iki kısa kelimeden oluşan, toplam uzunluğu 5 olan bir ad-soyad örneği).

Kurucu bir ad alır, ama bu ad exception üretebilir: geçersiz bir ad girilmiş olabilir ve programcı bunu kontrol etmelidir. Hoca uydurma bir kural koydu: adlar belli bir uzunluktan kısa olamasın (kodda ad ve soyadın toplamı 5 karakter). Ya da verilebilecek adların bulunduğu bir sözlük olsun, ad orada değilse kabul edilmesin. Böyle bir exception hazır bulunmaz; programcı kendisi yazar.

Normalde `setName` yalnız `this.name = isim` atamasını yapar. Ama verilen ad koşulları sağlamıyorsa hemen atama yapılamaz. Bu yüzden önce uzunluk kontrol edilir; 5 karakterden kısaysa `throw new ImpossibleInfo("İsim çok kısa: " + isim)` çalışır. `throw` çalıştığı anda `ImpossibleInfo`'nun kurucusu çağrılır, mesaj `super` ile ayarlanır ve metodun akışı orada kesilir; kullanıcıya da bilgilendirici bir mesaj verilmiş olur. Exception fırlatılmazsa ad atanır.

Hoca `else` yazılmamasını şöyle açıkladı: `if`'e girilirse `throw` ile akış kesildiği için atama satırı hiç çalışmaz; girilmezse atama satırı çalışır.

`setAge` de `ImpossibleInfo` üretebilir: yaş 0'dan küçük ya da 150'den büyükse "Impossible age" mesajıyla exception fırlatılır. Hoca gerçek veri setlerinde bu tür hataların çok görüldüğünü anlattı: bir kayıtta doğum yılı olarak 1932 yerine yanlışlıkla 2032 seçilirse kişi henüz doğmamış ve yaşı negatif görünür; böyle birine kredi verilmiş, borç için dava açılmış bir senaryo ciddi sorunlar doğurur. Yaş kontrolü yapılmazsa bu verinin girilmesine izin verilmiş olur. Koşul `age > 150` olduğu için 150 kabul edilir, 151 kabul edilmez.

### 8.3 TestExceptions sınıfı

Ekrandaki son hali (ekrandan, 01:10:00):

```java
package nyp09;

import java.util.*;

public class TestExceptions {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        try {
            System.out.print("Enter person's name: ");
            String name = in.nextLine();
            Person insan = new Person(name);
            System.out.print("Enter age: ");
            int age = in.nextInt();
            insan.setAge(age);
            System.out.println(insan);
        }
        catch (ImpossibleInfo e) {
            //System.out.println(e.toString());
            e.printStackTrace();
        }
        finally {
            in.close();
        }
    }
}
```

`Scanner`, klavyeden (konsoldan) okuma yapmak için kullanılır. `Scanner in = new Scanner(System.in);` kısmı kalıptır. Ardından `in` nesnesinin okunacak veri tipine uygun metodu çağrılır: `next`, `nextLine`, `nextBoolean`, `nextByte`, `nextDouble`, `nextInt` vb. `nextInt` `int`, `nextLine` `String` döndürür. Ad metin olduğu için `nextLine`, yaş tamsayı olduğu için `nextInt` kullanılmıştır.

`finally` içinde `in.close()` çağrılır: program bittiği için ekrandan okuma yapan nesneye artık ihtiyaç yoktur ve en azından JVM onu temizleyene kadar boşuna bellek kaplamasın diye kapatılır.

Çalıştırmalar şöyle ilerledi:

1. Önce yaşla ilgili satırlar yorum satırına alındı ve kısa bir ad girildi (ekrandan, 01:00:00). `ImpossibleInfo` fırlatıldı, "İsim çok kısa" mesajı ve yığın izi yazıldı, programın akışı durdu. Yığın izi hangi sınıfın hangi satırında ne olduğunu gösterir: `TestExceptions`'ta `Person` kurucusu çağrılmış, `Person`'ın 8. satırı (`setName` çağrısı) 26. satırdaki `throw`'a gitmiştir. Hoca `e.printStackTrace()` yerine `System.out.println(e.toString())` yazıldığında yalnız mesaj satırının çıktığını gösterdi; yığın izi geliştiricinin hatanın yerini bulması içindir, son kullanıcıya gösterilmemelidir.
2. Yorumlar açıldı. Geçerli bir ad ve 156 yaşı girildi: `setAge` exception fırlattı. Negatif yaş da aynı sonucu verir.
3. Geçerli ad ve geçerli yaş girildiğinde (karede 123) `System.out.println(insan)` `toString()` metodunu çağırdı ve ad ile yaş yan yana yazıldı (ekrandan, 01:05:00).

> **Ders sonrası not:** Kodlar tek dosyada birleştirilip `java` ile çalıştırıldı (ajan tarafından, paket satırı olmadan). Kısa ad (`abc`) için çıktı `ImpossibleInfo: İsim çok kısa: abc`, 156 yaşı için `ImpossibleInfo: Impossible age: 156`, geçerli ad ve 123 yaşı için `<ad> 123` oldu. `nyp09` paketinde çalıştırıldığında `e.toString()` çıktısında sınıf adının önüne `nyp09.` gelir.

### 8.4 Hata hangi satırdan geldi?

**Soru:** 12. satırdaki hata constructor'dan mı yakalandı?

**Cevap:** Evet. `new Person(name)` çağrısı `Person` kurucusuna gider. Kurucunun imzasında zaten `throws ImpossibleInfo` yazılıdır. Standart bir kurucu `this.name = name` yapardı; ama adı kurallara göre kontrol etmek istediğimiz için kurucu `setName(name)` çağırır. `setName` bir setter'dır ve kriterleri kontrol eder; kriterler sağlanmazsa exception fırlatır ve akış kesilir. Yani hata kurucunun çağırdığı setter'da üretilir.

> **Hocanın vurgusu:** Kurucunun içinde alanlara doğrudan atama yapmak yerine setter'lar da çağrılabilir. Böylece doğrulama kuralları tek yerde (setter'da) toplanır.

## 9. toString ve Override Üzerine Sorular

Ara vermeden önce öğrencilerden `toString` üzerine sorular geldi.

**Soru:** `toString` için bazen üstüne override yazıyoruz; burada neden yazılmadı?

**Cevap:** Hoca önce kalıtım açısından cevap verdi: `Person` başka bir sınıftan türemiş olsaydı ve o sınıfın kendine has bir `toString`'i olsaydı, alt sınıfta onu farklı biçimde kullanmak istediğimizde override söz konusu olurdu. `Person`'dan başka bir sınıf türetilip onun `toString`'inin farklı çalışması istenirse o sınıfta override edilir.

**Soru:** Bu, normal `toString`'den farklı mı?

**Cevap:** Hoca bunu gösterdi. `Person` bir sınıftır, `insan` bu sınıftan üretilmiş bir nesnedir. Bir nesne ekrana yazdırılmak istendiğinde, `toString` tanımlı değilse yalnız nesnenin kimliğine benzeyen bir değer yazılır. `toString` yorum satırına alınıp program yeniden çalıştırıldığında çıktı `nyp09.Person@2f4d3709` oldu (ekrandan, 01:10:00). `toString` tanımlanırsa nesne bu şekilde yazdırıldığında hangi bilgilerin görüneceğini programcı belirler.

Bir öğrenci aynı gün yapılan lab uygulamasında kalıtım olmadan da `toString`'in üstüne `@Override` yazıldığını belirtti. Hoca bunu şöyle açıkladı: her sınıf, hiçbir sınıftan türetilmese bile varsayılan olarak `Object` sınıfından türer. `Object` bütün sınıfların üstündedir; bir `Person` nesnesi `Object` tipinde bir değişkene de atanabilir. `Object`'in de bir `toString` metodu vardır ve `toString` yazılmadığında görülen çıktı ondan gelir. Dolayısıyla `Person`'daki `toString`, görünmez bir şekilde `Object`'teki metodu override eder; `@Override` annotation'ı bunu açıkça belirtmek için yazılır. Eclipse'te 20. satırın yanındaki üçgen işaret de metodun bir üst sınıf metodunu override ettiğini gösterir (ekrandan, 01:05:00).

> **Hocanın vurgusu:** Asıl önemli olan `Object`'ten gelen varsayılan override değil, kendi kalıtım hiyerarşimizde bir alt sınıfın üst sınıf metodunu farklı bir iş yapsın diye override etmesidir. Bu her durumda değil, yalnız davranışın değişmesi istendiğinde gerekir.

> **Ek bilgi (derste anlatılmadı):** `@Override` annotation'ı yazılmasa da metot override edilmiş olur. Annotation yazıldığında derleyici üst sınıfta aynı imzalı bir metot olup olmadığını kontrol eder; imza yanlış yazılmışsa (örneğin `tostring`) hata verir. Bu yüzden yazılması iyi bir alışkanlıktır.

## 10. JUnit ile Birim Testi

Aradan sonra birim testlerine (unit testing) geçildi. Eclipse'te kullanılabilen JUnit kütüphanesi ile yazılan kodların nasıl test edileceği anlatıldı. JUnit'in farklı sürümleri vardır (3, 4 ve onların alt sürümleri) ve sürüme göre bazı şeylerin farklı biçimde adlandırılması gerekir.

Bir sınıfın içindeki bir metodun istenen işi yapıp yapmadığını kontrol etmek için test senaryoları (test case) yazılır. Her birim (unit) istenen işi yapıyor mu, nerelerde hata çıkıyor, bunu kontrol eden testlere unit test denir. Test mühendisliği ayrı bir uzmanlık alanıdır ve kendi metodolojisi vardır.

JUnit 3'teki yapı (slaytlardan, hocanın anlatımına göre):

- Bir sınıfı test edecek sınıfın adının başına `Test` gelir (örneğin `TestCustomer`).
- Birden çok sınıfı ya da modülü birlikte test etmek için `TestAll` diye bir yapı kurulur.
- JUnit bir framework'tür. İçindeki `TestCase` sınıfının `protected` bir `setUp` metodu vardır; teste dair ayarlar, girdi parametreleri ve yapılandırma burada hazırlanır.
- `Assert` sınıfının metotlarıyla karşılaştırma yapılır: eşit mi, doğru mu, farklı mı, boş mu gibi.
- Test sınıfları `TestCase`'den kalıtımla türetilir; içine test edilecek metotlar yazılır. Test sınıfı, test ettiği sınıfları kullandığı için onlara bağımlıdır (dependency).
- Çok sayıda test sınıfının hepsini tek seferde çalıştırmak için `TestAll` sınıfı yazılır ve `suite` metodu üzerinden testlerin tamamı çalıştırılır.

<!-- BELİRSİZ: JUnit 3 yapısını gösteren UML diyagramı ve sınıf/metot adları karelerde görünmüyor; liste altyazıdaki anlatımdan kuruldu. -->

JUnit 4.x (ekrandan, 01:25:00):

- "In addition to preserving backwards compatibility with v3, jUnit v4 adds annotation support:"
  - "Test classes are no longer needed to inherit from the TestCase class."
  - "Test case methods' names no longer need to start with the test word, it is enough to annotate them by using the @test annotation."

JUnit 4'te `@Before` annotation'ı ile hazırlık (setup) tamamlanır, `@Test` annotation'ı ile test metodu işaretlenir. Hazırlık şunları içerebilir: metodun hangi girdi ve çıktı değerleriyle test edileceği, kabul edilebilir değer aralıkları. Hocanın örneği: bir sensörden okunan nem değerini hesaplayan kod. Nem %0 ile %100 arasında olmalıdır; farklı girdilerle %117 çıkıyorsa bir hata vardır. Hangi aralığın kabul edileceği de uygulamaya göre değişir: bir sunucu odasında nemin %60'ı, başka birinde %70'i geçmemesi gerekebilir. Test bu parametrelere göre hazırlanır.

JUnit 3'te olmayıp 4'te gelen bir başka özellik exception desteğidir. Test case'ler de birer sınıftır ve metotları çalışırken hata çıkabilir; test sırasında exception handling kullanılması gerekiyorsa JUnit 4 ve sonrası kullanılmalıdır.

## 11. Eclipse Örneği: Fowler'ın Video Kiralama Testleri

Örnekte müşteriler (`Customer`), filmler (`Movie`) ve film kiralamayı temsil eden `Rental` sınıfı vardır; kiralama ücreti gibi bilgiler müşteriden alınır. Slayttaki UML sekans diyagramı bu akışı gösterir. Hoca sınıfların ayrıntısına girmedi (henüz görülmeyen koleksiyonlar kullanıldığı için); amaç bu akıştaki metotların doğru çalışıp çalışmadığını test eden test case'leri yazmaktır. Paketin adı `unitTestingByFowler`'dır (ekrandan, 01:30:00).

### 11.1 TestCustomer

Ekrandaki kodun görünen kısmı (ekrandan, 01:30:00; müşteri adı genel bir adla değiştirildi):

```java
package unitTestingByFowler;

import junit.framework.TestCase;

public class TestCustomer extends TestCase {
    private Customer musteri;

    private Movie matrix, monster, surrogate, terminator;

    protected void setUp() {
        musteri = new Customer("Ad Soyad");
        matrix = new Movie("The Matrix",Movie.REGULAR);
        monster = new Movie("Monsters, Inc.",Movie.CHILDRENS);
        surrogate = new Movie("Surrogates", Movie.NEW_RELEASE);
        terminator = new Movie("Terminator Salvation",Movie.NEW_RELEASE);
    }

    public void testGetName( ) {
        String sonuc = musteri.getName( );
        assertEquals("Ad Soyad",sonuc);
    }

    public void testStatementWhenEmpty( ) {
        String sonuc = musteri.statement();
        // ... beklenen metinle karşılaştırma
    }
    // ...
}
```

<!-- BELİRSİZ: testStatementWhenEmpty'nin beklenen metni ve sonraki test metotları karede görünmüyor. -->

Hoca JUnit 3 kullandığını, kendi kurulumunun eski olduğunu, öğrencilerin güncel sürümü yükleyip annotation'larla çalışabileceğini söyledi; bu örnekte annotation yoktur.

- `TestCustomer`, `TestCase`'den türetilmiştir. İçinde bir `Customer` nesnesi ve dört `Movie` nesnesi tanımlıdır.
- `setUp()` teste hazırlık metodudur: müşteri ve filmler burada ilklendirilir. Burada verilen değerler, testlerde karşılaştırılacak referans değerlerdir.
- `testGetName`: `Customer`'ın `getName` metodunun doğru çalışıp çalışmadığını test eder. `getName` bir `String` döndürür; bu sonuç, programcının kendi yazdığı karşılaştırma verisiyle `assertEquals` ile karşılaştırılır. Eşitse test başarılıdır; değilse bir yerde yanlışlık vardır (örneğin arka planda metnin bozulması).
- `testStatementWhenEmpty`: müşterinin hiç kiralaması yokken `statement()` metodunun döndürdüğü metin beklenen metinle karşılaştırılır.
- Diğer testler müşteriye çeşitli filmler kiralandıktan sonra `statement()`'ın ne döndürmesi gerektiğini kontrol eder; kiralamanın uzun ya da kısa olmasına göre sonuç değişir. Bir test de bonus bilgisini (`statement`'taki ek puan bilgisini) içeren metni karşılaştırır. Toplam 5 test senaryosu vardır.

### 11.2 TestAll ve suite

Ekrandaki kod (ekrandan, 01:35:00):

```java
package unitTestingByFowler;
import junit.framework.*;
public class TestAll {
    public static Test suite( ) {
        TestSuite suite = new TestSuite(/* ... */);
        suite.addTestSui/* ... */;
        return suite;
    }
}
```

<!-- BELİRSİZ: TestSuite kurucusunun argümanı ve addTestSuite satırının devamı karede ipucu kutusuyla örtülü. -->

`TestAll` sınıfında `public static` bir `suite` metodu vardır; bir `TestSuite` oluşturur, test sınıflarını ekler ve döndürür. Hoca bu kullanımın ayrıntısının ileride thread'ler anlatılırken daha iyi anlaşılacağını söyledi. `suite` metodu çağrıldığında bütün testler çalıştırılır; ayrıca çağrılacak bir `main` metodu yoktur, beklenen şey testlerin çalışıp sonuç üretmesidir.

> **Ek bilgi (derste anlatılmadı):** JUnit 3'te bu kalıp genellikle `TestSuite suite = new TestSuite("açıklama"); suite.addTestSuite(TestCustomer.class);` biçiminde yazılır; `addTestSuite`, verilen `TestCase` sınıfındaki `test` ile başlayan bütün metotları takıma ekler.

### 11.3 Testleri çalıştırmak

Testler Eclipse'te "Run As > JUnit Test" ile çalıştırılır ve JUnit'in arayüzü açılır. Hoca örnekte daha önce bilerek bir değeri değiştirmişti (bir 0'ı 1 yapmıştı). İlk çalıştırmada şerit kırmızı oldu: `testGetName` ve bazı testler geçmiş, birinde sorun çıkmıştı; arayüz hangi testte ve hangi `assert` işleminde başarısız olunduğunu gösterdi. Değer düzeltilince şerit yeşile döndü. Beklenen sonuçlarla üretilen sonuçlar aynıysa test başarılı sonuçlanır.

Karşılaştırılan çıktıların metin olması gerekmez: tamsayı, dizi, koleksiyon, bir mantıksal değer ya da bir resim olabilir. Beklenen değeri, metodun doğru çalışırsa ne üretmesi gerektiğini düşünerek programcı (insan) hesaplar; test, metodun bunu üretip üretmediğini karşılaştırır.

## 12. Manuel Testin Dezavantajları

Unit test kullanılmadığında programcılar kodlarını kendi yöntemleriyle test eder: en basit haliyle değerleri ekrana yazdırıp (`System.out.println`, C'de `printf`) gözle kontrol eder ya da debug modunda adım adım ilerler. Bunlar manuel testlerdir.

Slayt (ekrandan, 01:40:00):

- "Disadvantages of manual testing:"
  - "Our test code is one overly long function that is harder to examine."
    - "We may forget what we are testing about."
  - "We may need to manually search any 'Problem' string in a long and verbose output text."

Hocanın açıklamaları:

- Manuel test insan faktörünü işin içine katar.
- Manuel testlerin farklı girdilerle ve farklı kişilerce tekrarlanması zordur.
- Testler bir programa dönüştürülmediği için hangi testlerin yapıldığı, hangilerinin eksik kaldığı karalama kâğıdında kalır ve unutulabilir.
- Bir test senaryosu birçok alt senaryodan oluşuyorsa, ara basamaklara test koyarak sorunun nereden kaynaklandığı doğrudan bulunabilir; manuel testte her birine ayrı ayrı bakmak gerekir.
- 30 testin sonuçlarını gözle karşılaştırırken uzun metinlerin ortasındaki karakter farkları dalgınlıkla gözden kaçabilir.

Unit testler, modüller tamamlandıktan sonra kullanılarak test işini otomatikleştirir. Kodun modüler olması zaten nesneye yönelik programlamadan gelen bir özelliktir.

> **Hocanın vurgusu:** Program müşterinin karşısına çıkmadan önce unit testlerin kesinlikle yapılması, yazılım mühendisliğinin önemli konularından biridir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:43:21): Slaytta geçen checked ve unchecked kavramlarını açıklayınız.

> **Cevap (derste verilen):** `Throwable`'dan `Error` üretiliyorsa programcının bu hatayı kontrol etmesi ve yapabileceği bir şey yoktur; bu yüzden unchecked'tır. `Exception`'lar ise handle edilebilir, yani programın akışının nasıl ilerleyeceğine karar verilebilir. `IOException`'lar (`java.io`) checked'tır: giriş-çıkış kontrol edilemediği için bu hataların olması daha olasıdır ve programcı bunları zaten kontrol eder (örneğin yaş istenirken harf girilmesi). `RuntimeException`'lar programcının hatasından doğar; programcı hiç olmasın diye yazmaya çalışır ve önceden bir kontrol mekanizması kurmak zordur, bu yüzden unchecked'tır.

> **Ek bilgi (derste anlatılmadı):** Derleyici açısından fark şudur: checked exception üretebilen kod ya `try`-`catch` içinde olmalı ya da metot `throws` ile bunu bildirmelidir; yoksa kod derlenmez. Unchecked exception'lar için böyle bir zorunluluk yoktur.

**Soru 2** (ekrandan, 00:50:00): `ImpossibleInfo` sınıfının üstündeki yorumda ev ödevi olarak şu soruluyor: "Check the needed additions if we had extended this exception from java.lang.RuntimeException." Bu exception `IOException` yerine `RuntimeException`'dan türetilseydi kodda neler değişirdi?

> **Çözüm (derste verilmedi):** `RuntimeException` `java.lang` paketinde olduğu için `import java.io.IOException;` satırına gerek kalmaz; sınıf `public class ImpossibleInfo extends RuntimeException` olur ve kurucu aynı kalır (`super(errorMessage)`). Exception unchecked olacağı için `Person`'daki kurucu, `setName` ve `setAge` imzalarındaki `throws ImpossibleInfo` ifadeleri zorunlu olmaktan çıkar (yazılabilir ama gerekmez). `TestExceptions`'taki `try`-`catch` da zorunlu değildir; kaldırılırsa geçersiz girdide program yığın iziyle sonlanır, kalırsa davranış aynıdır. Ajan tarafından denendi: `throws` ifadeleri kaldırılıp sınıf `RuntimeException`'dan türetilince kod çalıştı ve aynı çıktıyı verdi; `IOException`'dan türetilmiş haliyle `throws` kaldırılınca ise derleyici "unreported exception ImpossibleInfo; must be caught or declared to be thrown" hatası verdi.

**Soru 3** (derste sözlü, 01:02:26): `TestExceptions`'ın 12. satırındaki (`new Person(name)`) hata constructor'dan mı yakalandı?

> **Cevap (derste verilen):** Evet. Kurucu `throws ImpossibleInfo` ile bildirilmiştir ve içinde `setName(name)` çağrılır. `setName` adın uzunluğunu kontrol eder ve koşul sağlanmazsa `throw new ImpossibleInfo(...)` ile exception fırlatır; exception kurucu üzerinden `main`'deki `catch` bloğuna ulaşır.

**Soru 4** (derste sözlü, 01:04:27): `Person` sınıfındaki `toString` metodunun üstüne neden `@Override` yazılmadı? `toString` olmasaydı ne yazdırılırdı?

> **Cevap (derste verilen):** Her sınıf varsayılan olarak `Object`'ten türer ve `Object`'in bir `toString` metodu vardır; `Person`'daki `toString` onu override eder, `@Override` bunu açıkça belirtmek için yazılan bir annotation'dır. `toString` olmasaydı `System.out.println(insan)` `nyp09.Person@2f4d3709` gibi sınıf adı ve bir kimlik değeri yazdırırdı (ekrandan, 01:10:00). Kendi kalıtım hiyerarşimizde ise override, alt sınıfın metodu farklı bir iş yapsın istendiğinde gerekir.

**Soru 5** (ekrandan, 00:55:00 ve 01:05:00): `Person` sınıfı için aşağıdaki girdilerle `TestExceptions` çalıştırılırsa (catch bloğunda `System.out.println(e.toString())` varken) ne yazdırılır? (a) ad: üç harfli bir ad; (b) ad: geçerli, yaş: 156; (c) ad: geçerli, yaş: 123.

> **Cevap:** (a) `nyp09.ImpossibleInfo: İsim çok kısa: <ad>`; yaş sorulmaz, çünkü exception kurucuda fırlatılır ve `try` bloğunun geri kalanı atlanır. (b) `nyp09.ImpossibleInfo: Impossible age: 156`. (c) `<ad> 123` (`toString` çıktısı). Derste (a), (b) ve (c) durumları çalıştırılarak gösterildi; çıktılar ajan tarafından `java` ile de doğrulandı (paket satırı olmadan çalıştırıldığı için `nyp09.` öneki görünmedi).

## Dersin Toparlaması

Bu derste Java'da hataların nasıl sınıflandırıldığı ve ele alındığı görüldü. `Throwable`'dan türeyen `Error` ve `Exception` ayrımı, `Exception`'ın altında checked `IOException` ve unchecked `RuntimeException` ayrımı anlatıldı. `try`-`catch`-`finally` blokları, birden çok `catch`, `throws` ile bildirim ve `throw` ile exception fırlatma işlendi; `IOException`'dan türetilen `ImpossibleInfo` sınıfıyla `Person` nesnesinin adı ve yaşı doğrulandı. Hoca özellikle son kullanıcıya teknik hata mesajı gösterilmemesi, hataların loglanması ve verinin programcı tarafından doğrulanması gerektiğini vurguladı. Ardından `toString` ve `Object` sınıfından gelen override konusu öğrenci sorularıyla açıldı.

Dersin ikinci bölümünde JUnit ile birim testi anlatıldı: JUnit 3'te `TestCase`'den türetme, `setUp`, `test` ön ekli metotlar, `assertEquals` ve `TestAll.suite()`; JUnit 4'te `@Before` ve `@Test` annotation'ları. Fowler'ın video kiralama örneğinde testlerin kırmızı ve yeşil sonuçları gösterildi ve manuel testin dezavantajları tartışıldı. Hoca sonraki derste dosya işlemlerinin (akışlar) ele alınacağını; annotation'ların ve serileştirmenin de ilerleyen haftalarda anlatılacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
