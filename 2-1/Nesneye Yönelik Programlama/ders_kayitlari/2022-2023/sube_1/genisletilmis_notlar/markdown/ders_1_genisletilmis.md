# Ders 1 Genişletilmiş Notu: Derse Giriş, Konu Listesi ve Java Çalışma Ortamı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Kapsamı ve Kaynaklar
- 2. Dersin Konu Listesi
- 3. Nasıl Çalışılmalı?
- 4. Java Çalışma Ortamı Sürümleri: JSE, JME, JEE
- 5. Java Kodunun Derlenmesi ve Yorumlanması
- 6. Java Sürümleri
- 7. Geliştirme Ortamları ve UML Araçları

## 1. Dersin Kapsamı ve Kaynaklar

Bu ders nesneye yönelik programlamayı (Object-Oriented Programming) Java programlama dili üzerinden öğretir. Bu ilk ders bir giriş dersidir: dersin ne öğreteceği ve hangi araçlarla çalışılacağı anlatılır, konuların ayrıntısına sonraki haftadan itibaren girilir. Ders İngilizce anlatılır.

Slaytta önerilen kaynaklar şunlardır (ekrandan, 00:15:00):

- Java programlama için:
  - Harvey M. Deitel ve Paul J. Deitel, "Java How to Program", Prentice-Hall (7. baskı ya da yenisi, "early objects" sürümü). Derste izlenen ana kitap budur.
  - C. S. Horstmann ve G. Cornell, "Core Java 2", Cilt I ve II, Prentice-Hall (7. baskı ya da yenisi). Ek başvuru kitabıdır.
- UML için:
  - Martin Fowler, "UML Distilled", 3. baskı (2003), Addison-Wesley.

UML, nesneye yönelik programları tasarlamak için kullanılacak tasarım dilidir. Kitaplar kütüphanede de bulunur.

## 2. Dersin Konu Listesi

Slayttaki konu listesi iki bölüme ayrılmıştır (ekrandan, 00:30:00). Hoca ilk bölümün dersin ilk yarısında, ikinci bölümün ikinci yarısında işleneceğini söyledi.

İlk bölüm:

- Java programlama diline genel bakış
- Nesneler ve sınıflar (Objects and Classes)
- UML sınıf şemaları (UML Class Schemas)
- Nesne durumu, davranışı ve metotlar (Object State, Behaviour and Methods)
- İlkel tipler ve sarmalayıcılar (primitives & wrappers), metot parametrelerinin incelikleri (call-by-value-of-references)
- Nesne ve sınıf işbirlikleri ve ilişkileri (Object and Class Collaborations and Relations)
- UML etkileşim (sıralama) diyagramları (UML Interaction (Sequence) Diagrams)
- Kalıtım ve soyut sınıflar (Inheritance and Abstract Classes)
- Arayüzler ve çoklu kalıtım (Interfaces and Multiple Inheritance)
- Çok biçimlilik, metot ezme ve aşırı yükleme (Polymorphism, Method Overriding and Overloading)
- Enum sınıfları

İkinci bölüm:

- Temel veri yapılarıyla (List ve Map) generic sınıflara giriş
- İstisna yönetimi (Exception handling)
- Tip dönüştürme (Typecasting)
- Dosya ve akışlarla çalışma (serileştirme)
- İç sınıflar (Inner classes)
- Çoklu iş parçacığına giriş (Introduction to Multithreading)

Hoca konuları şöyle açıkladı. Önce Java diline genel bir bakış yapılır, sonra nesnelere geçilir; çünkü nesneye yönelik programlamada kod nesneler kullanılarak yazılır. Nesneler sınıflara dayanarak oluşturulur, bu yüzden sınıf ile nesne arasındaki fark da konuşulur. Her nesnenin bir durumu (state) ve bir davranışı (behavior) vardır; her nesnenin davranışı metotlar olarak gerçeklenir. Programlamanın tamamı nesneler kullanılarak yapılacaktır. Java'daki ilkel (primitive) ve sarmalayıcı (wrapper) veri tipleri de bu bölümde işlenir. Bunlardan sonra öğrenci Java dilinin nasıl kullanılacağı hakkında bir fikir edinmiş olur.

Ardından nesneler arası ilişkiler gelir. Kod yazarken farklı nesne ilişkilerinden yararlanılır ve bu ilişkiler UML ile tasarlanır; bu yüzden UML etkileşim diyagramları da öğretilir. Kalıtım, arayüz, çok biçimlilik, metot ezme ve aşırı yükleme nesneye yönelik programlamanın önemli kavramlarıdır. Enum sınıfları ise hocanın ifadesiyle özel türde sınıflardır.

İkinci yarıda Java kütüphaneleri kullanılarak veri yapıları (dizi, liste, map vb.) gerçeklenir. İstisna yönetimi, program bir hata ürettiğinde bu hatanın nasıl ele alınacağını öğretir. Tip dönüştürmede bir nesnenin başka bir türe dönüştürülmesi, dosya konusunda dosya sistemindeki dosyalarla çalışmak, iç sınıflarda iç içe sınıf oluşturmak işlenir. Son olarak Java ile multithreading kodu yazılır.

## 3. Nasıl Çalışılmalı?

Her derste farklı kavramlar anlatılır ve farklı kod parçaları gösterilir. Dersin sitesinde örnek projeler zip dosyaları olarak paylaşılır. Bu projeleri indirip bir editöre (IDE) aktarmak ve kodlar üzerinde deney yapmak beklenir. Her dersten sonra gösterilen bütün kodları kendiniz yazmalı ya da verilen örnekleri çalıştırmalısınız.

Sınavlarda Java'dan sorumlu olunsa da hoca şunu önerdi: nesnelerden ve UML'den başlayıp dersin sonuna kadar her kavram için bir Java kodu gösterildiğinde, aynı kavramın C# ya da Python sürümünü de bulup denemek. Böylece nesneye yönelik programlama başka dillerle de öğrenilmiş olur.

> **Hocanın vurgusu:** Konuyu öğrenmenin en iyi yolu, dersten önce konuyu çalışıp soruları hazırlamak ve bu soruları ders sırasında sormaktır. Sitedeki kodlarla da deney yapın.

## 4. Java Çalışma Ortamı Sürümleri: JSE, JME, JEE

Java programlama dilinin farklı sürümleri (edition) vardır. Her sürüm program yazarken kullanılacak temel kütüphaneleri içerir. Slayttaki tanımlar şunlardır (ekrandan, 00:35:00):

- **Standard Edition (JSE):** Mobil cihazlar için olanlar dışında her tür uygulamayı geliştirmeye uygundur.
- **Micro Edition (JME):** Mobil cihazlar, akıllı telefonlar vb. için uygulama geliştirmeye uygundur. JSE kütüphanelerinin bir alt kümesini içerir.
- **Enterprise Edition (JEE):** JSE'yi ve bir uygulama sunucusu yazılımını (App. server) içerir.
  - Uygulama sunucusu, JSE ile kodlanmış uygulamalara çeşitli hizmetler verir.
  - Çok katmanlı (multi-tiered) uygulamalar, web servisleri gibi daha karmaşık uygulamalar bu hizmetlere ihtiyaç duyar.
  - İşlem (transaction) desteği bu hizmetlerden biridir.
  - Temel uygulama sunucusunun adı "Sun Java System Application Server"dır.
  - Uyumlu başka sunucular da vardır: IBM WebSphere, BEA WebLogic, Apache Tomcat vb.

Hoca bu ders için gereken kütüphanelerin hepsinin Standard Edition'da bulunduğunu söyledi. Bir editör indirildiğinde Java çalışma ortamı da genelde varsayılan olarak onunla birlikte kurulur.

## 5. Java Kodunun Derlenmesi ve Yorumlanması

Hoca Java'yı yorumlanan (interpreted) bir dil olarak tanıttı: derlenmiş Java kodu çalıştırılırken aynı anda işlemcide yürütülür.

Yorumlanan bir dilde süreç şöyledir:

1. Programcı kaynak kodu yazar.
2. Dilin derleyicisi kaynak kodu alır ve bir ara dosyaya, yani derlenmiş koda (compiled code) dönüştürür.
3. Dile ait bir yorumlayıcı (interpreter) bu derlenmiş kodu girdi olarak alır ve işlemcide (CPU) çalışabilecek koda dönüştürür.

Java'da bu adımların karşılıkları:

```text
Kaynak kod (.java)
   |  derleyici: javac.exe
   v
Ara dosya / derlenmiş kod (.class)
   |  yorumlayıcı: java.exe  (Java Sanal Makinesi, JVM)
   v
CPU'da çalışan kod
```

Java bu yorumlayıcıya Java Sanal Makinesi (Java Virtual Machine) adını verir. Diğer yorumlanan dillerin yorumlayıcılarının da kendi adları vardır, ama hepsinin temel görevi ara dosyayı alıp işlemcide çalışabilen koda çevirmektir.

> **Ders sonrası not:** Altyazıda yorumlayıcının adı da "javac.exe" diye geçiyor. Derleyici `javac.exe`, yorumlayıcı (JVM'yi başlatan komut) `java.exe`'dir; bu büyük olasılıkla konuşma ya da Whisper hatasıdır.

Kodu komut satırından çalıştırmak isteyen kişi önce `javac` ile derler, sonra `java` ile çalıştırır. Örneğin Textpad gibi bir metin editöründe kod yazıp komut satırında Java Standard Edition komutlarıyla derlemek ve çalıştırmak tamamen kabul edilebilir. Bunun yerine bir editör kullanılırsa derleme ve çalıştırma işi editör tarafından kolaylaştırılır.

> **Ek bilgi (derste anlatılmadı):** `.class` dosyalarındaki ara koda "bytecode" denir. Günümüz JVM'leri bytecode'u yalnız satır satır yorumlamaz; sık çalışan kısımları çalışma anında makine koduna derler (JIT, just-in-time derleme). Örneğin `Merhaba.java` dosyası `javac Merhaba.java` ile derlenir, `java Merhaba` ile çalıştırılır.

## 6. Java Sürümleri

Java ortaya çıktığından beri birçok sürümü yayımlandı. Her sürümde yeni kütüphaneler eklenir ya da aynı işi daha az kodla yapabilmek için dilin sözdizimi güncellenir; amaç sözdizimini programcılar için olabildiğince kolaylaştırmaktır.

Slayttaki eski ve yeni adlandırma tablosu (ekrandan, 00:40:00):

| Geliştirici sürümü (eski adlandırma) | Ürün sürümü (yeni adlandırma) |
|---|---|
| Java 1.0, 1.1 | |
| Java 1.2 | Java 2 Platform |
| Java 1.3 | Java 2 SE 3 (J2SE3) |
| Java 1.4, 1.5 | J2SE4, J2SE5 |
| Java 1.6 (Sun) | Java Platform Standard Edition, version 6 (Java SE6 / JSE6) |
| Java 1.7 (Oracle) | Java Platform Standard Edition, version 7 (Java SE7 / JSE7) |
| Java 1.8 | Java Platform Standard Edition, version 8 (Java SE8 / JSE8); eski sistemler için LTS (uzun süreli destek), bu derste işlenmeyen yeni dil özellikleri getirir |
| Java 1.9-1.10, 1.12-1.14 | Kısa ömürlü sürümler (her biri yaklaşık 6 ay), desteği bitti |
| Java 1.11 | Java SE11; LTS, bu derste işlenmeyen dil özellikleri ve araçlar |
| Java 1.15 | Java SE15; tabloda "güncel sürüm" |

Hoca bu slaydın bir önceki yıldan kaldığını, 1.15'in artık son sürüm olmadığını ve sonrasında yeni sürümler çıktığını tahmin ettiğini söyledi. Bu sürüm, derste kullanılacak kütüphanelerin neredeyse hepsini içerir.

> **Ders sonrası not:** Ders tarihinde (Mart 2023) son sürüm büyük olasılıkla Java SE 19, en yeni LTS sürüm ise Java SE 17'ydi.

## 7. Geliştirme Ortamları ve UML Araçları

Bütünleşik geliştirme ortamları (IDE) yazılım ve bilgisayar mühendislerinin yaygın olarak kullandığı araçlardır. Kodu etkili ve hızlı yazmayı sağlarlar: kütüphanelerdeki sınıfların ve metotların adlarını hatırlatırlar, kodu yönetmek ve yazmak için kullanışlı arayüzler sunarlar, derlemeyi ve çalıştırmayı kolaylaştırırlar. Eclipse gibi bir editör indirilirken Java'nın da indirilmesi istenir; böylece bilgisayarda hem editör hem de dilin kütüphaneleri bulunur.

- **Eclipse:** Hocanın önerdiği editör.
- **NetBeans** ve **IntelliJ:** Kullanılabilecek diğer editörler.

UML diyagramlarını tasarlamak için Violet UML adlı araç önerildi. Nesneye yönelik programları tasarlarken bir UML aracı kullanmak tavsiye edildi.

## Dersin Toparlaması

Bu giriş dersinde dersin Java ile nesneye yönelik programlamayı ve UML ile tasarımı öğreteceği, konuların nesneler ve sınıflardan başlayıp nesne ilişkileri, kalıtım, arayüz ve çok biçimlilik üzerinden generic veri yapılarına, istisna yönetimine, dosyalara, iç sınıflara ve multithreading'e uzanacağı anlatıldı. Java'nın JSE, JME ve JEE sürümleri, kaynak koddan (`.java`) derlenmiş koda (`.class`) ve JVM ile çalıştırmaya giden süreç, sürüm adlandırması ve önerilen geliştirme araçları tanıtıldı.

Konuların ayrıntısına bir sonraki dersten itibaren girilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
