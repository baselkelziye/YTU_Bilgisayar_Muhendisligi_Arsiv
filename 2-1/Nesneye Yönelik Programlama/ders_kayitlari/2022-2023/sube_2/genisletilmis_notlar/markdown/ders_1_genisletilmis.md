# Ders 1 Genişletilmiş Notu: Derse Giriş, Java Çalışma Ortamı, Sürümler ve İlk Program

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Kapsamı ve Dili
- 2. Kaynaklar ve Kaynak Seçimi
- 3. Yapısal Önce mi, Nesne Önce mi?
- 4. Neden UML?
- 5. Konu Listesi
- 6. Java Çalışma Ortamı Sürümleri: JSE, JME, JEE
- 7. Derlenen ve Yorumlanan Diller
- 8. JDK, JRE, JVM ve HotSpot
- 9. Java Sürümlerinin Adlandırılması
- 10. JDK'yı ve Dokümantasyonu Edinmek
- 11. IDE Seçimi ve Eclipse Kurulumu
- 12. İlk Proje ve İlk Program
- 13. UML Çizim Araçları
- Örnek Sorular

## 1. Dersin Kapsamı ve Dili

Ders Java programlama dili üzerinden nesneye yönelik programlamayı anlatır. Ödev ve projelerde başka bir dil değil, yalnız Java kullanılması beklenir. Hoca bunun iki nedenini açıkladı. Birincisi, dersin ilk yarısında dilden bağımsız genel nesneye yönelik konular işlense de ikinci yarısı Java'ya özgü konulara ayrılmıştır. Örneğin dosya işlemleri her dilde yazılabilir, ama derste Java'nın dosya kütüphanesi incelenir.

Derste belirli bir framework (Spring, Hibernate gibi) işlenmez. Java ile grafik kullanıcı arayüzü (GUI) tabanlı kod yazmak da ders kapsamında anlatılmaz, ama GUI öğrenmek için gereken altyapı (örneğin iç sınıflar) verilir. Pencere, düğme, iletişim kutusu gibi işlemler için üçüncü parti bir kütüphane kullanılabilir; yine de genel öneri Java'nın kendi kütüphaneleriyle gelen Swing'i kullanmaktır.

Hoca ayrıca Türkçe karakterlere dikkat çekti: büyük-küçük harf ve özel karakterler programlama dillerinde çok önemli bir rol oynar. Sınıf, metot ve üye alan adlarında Türkçe karakter kullanılmamalıdır; farklı işletim sistemlerinde Türkçe mesajların gösteriminde bile sorun çıkabilir.

> **Hocanın vurgusu:** Sınıf adları, metot adları ve üye alan adları verilirken Türkçe karakter kullanmayın.

## 2. Kaynaklar ve Kaynak Seçimi

Dersi geçmek için ders notları yeterlidir. Kariyerini programlama üzerine kurmak isteyenler için Java iyi bir seçimdir; çok sayıda şirket ve yazılım evi Java kullanır. Diğer yaygın platform Microsoft'un .NET platformudur; orada birden çok dil kullanılabilir ve C# bu platformun nesneye yönelik dilidir. Java'da daha derine inmek isteyenler basılı ve çevrimiçi kitaplardan, ileri Java kurslarından ya da sertifika programlarından yararlanabilir.

Kaynak seçimi için hocanın önerisi şudur: herkesin öğrenme eğilimi ve zevki farklıdır. Bir kitapçıda bir Java kitabı alın, önce zaten bildiğiniz bir konuyu anlatan bölüme bakıp kitabın öğretme yaklaşımını anlamaya çalışın. Sonra bilmediğiniz bir konunun bölümüne bakın ve oradan bir şey öğrenip öğrenemediğinizi görün. Kitap size hitap ediyorsa onu alıp çalışın.

Slayttaki önerilen kitaplar (ekrandan, 00:25:00):

- Java Programlama:
  - Harvey M. Deitel ve Paul J. Deitel, "Java How to Program", Prentice-Hall. 7. baskı ya da yenisi, "early objects" sürümü.
  - C. S. Horstmann ve G. Cornell, "Core Java 2", Cilt I ve II, Prentice-Hall. 7. baskı ya da yenisi.
- UML:
  - Martin Fowler, "UML Distilled", 3. baskı (2003), Addison-Wesley.

"How to Program" bir kitap serisinin adıdır; aynı seride C ve C++ kitapları da vardır. Java kitabının iki yazarından baba akademisyen, oğul uygulayıcıdır; bu yüzden kitap eğitim ile uygulamayı iyi dengeler. Dil her yıl yeni özellikler kazandığı için bu kitapların yeni baskıları bir-üç yılda bir çıkar. Bu nedenle her programlama kitabının, özellikle Java kitabının, mümkün olan en güncel baskısı alınmalıdır.

> **Hocanın vurgusu:** Java'nın en kritik sürümü 1.5'tir. Bir Java kitabı alacaksanız örneklerin Java 1.5 ya da daha yeni sürüme göre verildiğinden emin olun.

"Core Java" tek kitap değil, iki ciltlik bir eserdir; Java çok geniş bir dil olduğu için tek ciltte toplanamamıştır. Dersin son konularından dosya işlemleri ve çoklu iş parçacığı farklı baskılarda farklı ciltlerde yer alır (bir baskıda dosya işlemleri Cilt I'de, çoklu iş parçacığı Cilt II'de; başka bir baskıda tersi). Bu yüzden iki cilde de erişmek gerekir. Kitap Java'yı çok ayrıntılı anlatır.

Fowler'ın kitabının özelliği yalnız UML öğretmemesidir: bir diyagram türünün sözdizimini ve biçimini anlatırken o diyagramın karşılık geldiği programlama yapılarının temel ilkelerini de anlatır. Yalnız UML'ye ayrılmış başka kitaplar da vardır ("UML in a Nutshell", "UML Unleashed" gibi).

**Soru:** Hangi kaynak daha iyi? **Cevap:** Kendinize hitap eden kaynaktan çalışmalısınız. "Java How to Program" ve "Core Java" iyi kitaplar, ama size hitap etmeyebilir; başka kaynaklardan da çalışabilirsiniz. Önemli olan, bu konuya ağırlık verecekseniz çaba göstermenizdir.

## 3. Yapısal Önce mi, Nesne Önce mi?

Tarihsel olarak önce yapısal programlama, sonra nesneye yönelik programlama ortaya çıktı. Nesneye yönelik programlama, yordamsal-yapısal programlamanın bir üst kümesidir: bir nesne kendi içinde yapısal programlama ilkelerine göre çalışır; bunun üstüne hem kendi içinde hem diğer nesnelerle etkileşiminde nesneye yönelik kurallara uyar.

Bilginin hacmi nedeniyle üniversitelerin ve programlama kurslarının çoğu önce yapısal programlamayı, sonra nesneye yönelik programlamayı öğretir. Buna "structured first" (yapısal önce) yaklaşımı denir. Ters sıra da mümkündür: yapısal programlamayı öğrenmeden nesneye yönelikliğin temel ilkeleri ve uygulamalarıyla başlanır, sonra kontrol akışı, karar verme, döngüler gibi yapısal kavramlara geçilir, ardından ileri nesneye yönelik kavramlarla devam edilir. Buna "objects first" (nesne önce) yaklaşımı denir. Hoca, nesne önce yaklaşımının lise düzeyinde bile başarıyla uygulandığı çalışmalar okuduğunu söyledi.

Bölümde algoritma, yapısal programlama ve nesneye yönelik programlama sırası izlendiği için öğrencilerin yapısal kavramları tekrar etmesine gerek yoktur. Bu yüzden "Java How to Program" kitabının iki sürümünden ("early objects" ve "late objects") "early objects" sürümü önerildi.

## 4. Neden UML?

Ders yalnız Java sözdizimini ve Java programlamayı içermez; UML sınıf diyagramları ve UML sıralama (sequence) diyagramları da öğretilir. UML, Unified Modeling Language (Birleşik Modelleme Dili) demektir.

Algoritma derslerinde önce algoritma bir diyagram biçiminde tasarlanır, sonra kodlanır. Aynı şekilde nesneye yönelik programlamada da önce bir nesneye yönelik tasarım yapılır, sonra bu tasarım kodlanır. Bu, nesneye yönelik programlamada çok daha önemlidir: yapısal programlamada bir ya da iki dosyayla çalışılırken en kolay nesneye yönelik problemde bile birden fazla sınıf kodlamak gerekir. Bu yüzden iyi bir tasarım çözümün başarısı için hayati önemdedir.

Gerçek dünyada bir yazılım geliştirme ekibinin parçası olarak çalışırken teknik dokümantasyon her yazılım projesinde önemlidir. Ekipteki her programcı UML diyagramlarını okuyabilmeli, anlayabilmeli, oluşturabilmeli, diyagramları koda ve tersine kodu diyagrama dönüştürebilmelidir. Bu çok aranan bir beceridir.

> **Hocanın vurgusu:** Yazılım geliştirici olarak çalışmayı planlıyorsanız UML'yi baştan sona bilmek zorundasınız.

Tarihsel gelişimde UML çok daha sonra ortaya çıktı. Ondan önce farklı araştırmacılar farklı diyagram türleri kullanıyordu ve yazılımın farklı yönlerinin teknik dokümantasyonu için ortak bir standart yoktu. Bu farklı yaklaşımların güçlü yanları bir araya getirilerek Birleşik Modelleme Dili oluşturuldu; adındaki "unified" (birleşik) buradan gelir.

UML öğretmenin ikinci nedeni, insanların diyagramlarla da iyi öğrenebilmesidir. "Bir resim bin kelimeye bedeldir" sözündeki gibi, grafiklerle düşünmek öğrenmeyi kolaylaştırır. UML belirli bir programlama diline, hatta yalnız nesneye yönelik programlamaya bağlı değildir; bazı UML diyagram türleri başka programlama yaklaşımlarında da kullanılabilir. Bu yüzden UML için ayrı bir kaynak gerekir; çevrimiçi ücretsiz ve ücretli çok sayıda kaynak vardır.

## 5. Konu Listesi

Slayttaki konu listesi (ekrandan, 01:20:00):

- General Outline of the Java Programming Language (Java diline genel bakış)
- Objects and Classes (nesneler ve sınıflar)
- UML Class Schemas (UML sınıf şemaları)
- Object State, Behaviour and Methods (nesne durumu, davranışı ve metotlar)
- Primitives & wrappers, method parameters' intricacies (call-by-value-of-references)
- Object and Class Collaborations and Relations (nesne ve sınıf işbirlikleri ve ilişkileri)
- UML Interaction (Sequence) Diagrams (UML etkileşim/sıralama diyagramları)
- Inheritance and Abstract Classes (kalıtım ve soyut sınıflar)
- Interfaces and Multiple Inheritance (arayüzler ve çoklu kalıtım)
- Polymorphism, Method Overriding and Overloading (çok biçimlilik, metot ezme ve aşırı yükleme)
- Enum classes
- Introduction to generic classes using basic data structures (Lists & Maps)
- Exception handling (istisna yönetimi)
- Typecasting (tip dönüştürme)
- Working with Files and Streams (Serialization)
- Inner classes (iç sınıflar)
- Introduction to Multithreading (çoklu iş parçacığına giriş)
- Unit testing (birim testi)

Hoca bu listeyi şöyle açıkladı. İlk hafta Java diline genel bakış yapılır, sonraki hafta nesneler, sınıflar ve UML sınıf diyagramlarıyla tam hızla başlanır. Nesne durumu, davranışı ve metotlarla ilgili kurallar, ilişkilendirme kuralları, ilkel tipler ve sarmalayıcılar, metot parametrelerinin incelikleri ve Java'da parametre aktarımının nasıl çalıştığı işlenir; hocaya göre Java'nın bu konudaki yaklaşımı kendine özgüdür.

Nesneye yönelik bir program nesneler arasındaki işbirliği olarak çalışır. Bu işbirliklerinin ve ilişkilerin nasıl kurulduğu, sürdürüldüğü ve kullanıldığı dersin çok önemli bir konusudur. UML'de iki tür etkileşim diyagramı vardır: işbirliği (collaboration) diyagramları ve sıralama (sequence) diyagramları. Sıralama diyagramları daha yaygın tercih edildiği için onlar öğretilecektir. UML sınıf diyagramı çözümün genel tasarımını verir; sıralama diyagramı ise nesneler arasındaki çalışma anı etkileşimlerini gösterir. Bu yüzden iki diyagram türü de gereklidir. Sıralama diyagramları nesneleri ve davranışlarını daha iyi kavramak için de yararlı bir araçtır.

> **Hocanın vurgusu:** Sıralama diyagramları ayrıntılı işlenecek. Kodlanmış bir sınıfın belirli bir metodunun sıralama diyagramını çizmeniz ya da bir sıralama diyagramını okuyup ona göre metodun kaynak kodunu yazmanız istenebilir.

Ardından kalıtım, soyut sınıflar ve arayüzler gelir. Çok biçimlilik kalıtımın yararlı bir sonucudur; çok biçimlilik, metot ezme ve aşırı yükleme birlikte incelenir. Enum sınıfları da görülecektir; sıra tam bu olmayabilir, enum sınıfları kalıtımdan önce de işlenebilir. Sonra generic sınıfların kullanımı ve Java'daki temel veri yapıları (listeler ve map'ler) öğretilir. Beklenmeyen bir şey olduğunda bu durumla başa çıkmak için istisna yönetimi (exception handling) öğrenilir; bu her dilin önemli bir parçasıdır.

Tip dönüştürme de öğrenilecek, ama hoca bunu "gerekli bir kötülük" olarak nitelendirdi. İyi tasarım teşvik edilir; iyi tasarım yapılırsa tip dönüştürmeye hiç gerek kalmaz. Java'da yalnız birkaç yerde açık tip dönüştürme yapmak zorunludur; bunun dışında tip dönüştürme önerilmez.

Daha sonra dosyalar ve akışlarla çalışma, iç sınıflar (bir sınıfın içinde tanımlanan sınıf; GUI bileşenlerinde önemli kullanımları vardır) ve hesaplamada daha iyi performans için eşzamanlı çalışan kod yazmayı sağlayan çoklu iş parçacığının temelleri öğretilir. Son olarak birim testi işlenir; bu konu daha erken haftalara da alınabilir.

## 6. Java Çalışma Ortamı Sürümleri: JSE, JME, JEE

Java'nın üç çalışma ortamı sürümü vardır (ekrandan, 01:25:00):

- **Standard Edition (JSE):** Mobil cihaz uygulamaları dışında aklınıza gelebilecek her türlü uygulamayı geliştirmeye uygundur. Derste Java Standard Edition kullanılır.
- **Micro Edition (JME):** Mobil cihazlar, akıllı telefonlar vb. için uygulama geliştirmeye uygundur. JSE kütüphanelerinin bir alt kümesini içerir.
- **Enterprise Edition (JEE):** JSE'yi ve bir uygulama sunucusu yazılımını (App. server) içerir.
  - Uygulama sunucusu, JSE ile kodlanmış uygulamalara çeşitli hizmetler verir.
  - Çok katmanlı uygulamalar, web servisleri gibi daha karmaşık uygulamalar bu hizmetlere ihtiyaç duyar.
  - İşlem (transaction) desteği bu hizmetlerden biridir.
  - Temel uygulama sunucusunun adı "Sun Java System Application Server"dır.
  - Uyumlu başka sunucular da vardır: IBM WebSphere, BEA WebLogic, Apache Tomcat, ...

Hoca JSE ile web mesajlaşma, veri tabanı erişimi, hatta blok zinciri uygulamaları gibi her tür uygulamanın yazılabileceğini söyledi. Ancak projeyi dünyaya açık bir hizmet olarak çalıştırmak için kullanıcı kimlik doğrulama, güvenlik yönetimi, sanal makineler üzerindeki konteynerlerin yönetimi gibi ek hizmetler gerekir. Bu görevlerin kodunu kendiniz yazmanız gerekmez; bunları uygulama sunucusu yazılımları üstlenir. JEE'nin sağladığı kolaylık budur. JEE ile gelen temel sunucunun yanında açık kaynak ya da ücretli alternatifler vardır ve bunlar temel sunucunun üst kümeleridir.

Micro Edition ise eski nesil cep telefonları (tuşlu Nokia telefonlar gibi) yaygınken kullanılıyordu; bu telefonlar "Java destekli" diye tanıtılır ve üzerlerinde basit oyunlar çalıştırılabilirdi. JME, JSE'nin çok küçük bir alt kümesi olduğu için günümüz akıllı telefonlarına tam bir uygulama yazmak onunla mümkün ama son derece zahmetlidir; hoca bunu "iğneyle kuyu kazmak" deyimiyle anlattı. JME hâlâ desteklenmektedir, çünkü asıl hedefi akıllı buzdolabı, kablo TV kutusu gibi çok düşük işlem gücüne sahip donanımlardır. Mobil uygulama için Android ya da iOS programlama veya daha iyisi çapraz platform bir framework önerildi.

## 7. Derlenen ve Yorumlanan Diller

### 7.1 İki yol

Programlama dilleri kabaca iki gruba ayrılır: yorumlanan (interpreted) diller ve derlenen (compiled) diller. Slayttaki şema şöyledir (ekrandan, 01:30:00):

```text
Source code --(Compiler / compilation)--> Compiled code --(Linker / linking)--> Executable code --(OS)--> Execution
                                               |                                                        ^
                                               +------------- Interpretation (Interpreter) -------------+

.java   : kaynak kod
.class  : derlenmiş kod
javac.exe : derleyici
```

Şemanın altındaki kutular:

- JDK (Java Development Kit): `javac.exe`'yi içerir; IDE'yi isteğe bağlı olarak dışarıda bırakır.
- Java Virtual Machine (JVM): `java.exe`/`javaw.exe` komut satırı ve GUI uygulamaları içindir; JRE'ye (Java Runtime Environment) dahildir.

Hangi dilde olursa olsun önce kaynak kod yazılır. Kaynak kod, Not Defteri gibi basit araçlarla okunabilen ve incelenebilen metin biçiminde bir dosyadır; insan için anlaşılırdır ama bilgisayar onu doğrudan anlayıp çalıştıramaz. Bu yüzden derleyici çalıştırılarak kaynak kod derlenmiş koda çevrilir. Java'da kaynak kodun uzantısı `.java`, derlenmiş kodun uzantısı `.class`'tır; derleyici `javac.exe`'dir. IDE kullanılmadığında derleyici doğrudan çağrılır; IDE ile çalışmak çok daha kolay ve verimlidir.

Derlenmiş kod elde edildikten sonra iki yol vardır. Derlenen dillerde bir bağlayıcı (linker) çalıştırılır ve derlenmiş kod hedef işletim sisteminin doğrudan çalıştırabildiği çalıştırılabilir koda dönüştürülür; bu yüzden çalışma anı performansı daha iyidir. Yorumlanan dillerde ise derlenmiş kodu işletim sistemi değil, yorumlayıcı adlı bir program alır; ifadeleri kendi içinde yürütür ve işletim sistemine ne yapacağını söyler. Derlenmiş kod doğrudan değil dolaylı olarak çalıştırılır; bu yüzden yorumlanan dillerde küçük bir performans bedeli olabilir.

### 7.2 Performans bedeli neden önemsiz?

Bu performans bedeli her geçen gün azalıyor. Ayrıca gerçek bir uygulama genellikle kablolu ya da kablosuz ağ üzerinden buluttaki bir sunucuyla iletişim kurar. Bu iletişimin getirdiği gecikme, herhangi bir yorumlayıcının performans bedelinden çok daha yüksektir.

Hoca bunu sayılarla örnekledi: doğrudan çalıştırma ile yorumlama arasında yüzde 10, hatta yüzde 20 fark olsun. Bir işlem Java ile 100 milisaniyede, C ile 80 milisaniyede tamamlansın. İnsan bu farkı fark edemez. Üstelik işlemin sonucu bir sunucuya gönderilip oradan onay alınacaksa ağ haberleşmesi yarım saniye ya da bir saniye sürer. Sistemin asıl darboğazı çoğunlukla yorumlama değildir. Bu yüzden güncel diller ve ortamlar yorumlamaya yöneliyor.

### 7.3 Güvenlik avantajı

Kod doğrudan çalıştırılmadığı için daha güvenlidir. Yorumlayıcı, Java ortamındaki adıyla Java sanal makinesi, kodu yürütür ve kötü niyetli kodun işletim sisteminde doğrudan çalışmasına izin vermez. Böylece işletim sisteminin güvenlik açıklarını kullanmak zorlaşır.

**Soru:** Doğrudan çalışan diller daha hızlıyken neden bu dil yorumlanarak çalışıyor, bunun bir avantajı var mı? **Cevap:** Avantajları güvenlik ve taşınabilirliktir. Güvenliği yalnız saldırganlara karşı bir önlem olarak düşünmemek gerekir. Yapısal programlama derslerinde C'de en basit pointer işleminde bile yıldız beklenirken koymamak ya da yıldız yerine ampersand koymak gibi küçük bir hatanın bütün programı çökertip dondurduğu görülmüştür. Deneyimli programcılar bile zor bir iş yaparken kolayca hata yapabilir. Bu hatalar en iyi durumda programın donmasına, daha kötü durumda buffer overflow gibi temel güvenlik açıklarına yol açar. Örneğin pointer işlemleri doğru yazılmamış bir C programına uzun bir girdi verilerek girdinin bellekte otomatik çalıştırılan bir alana denk gelmesi sağlanabilir. Sanal makine burada bir güvenlik kalkanı sunar.

Hoca sanal makineyi çocuk parkındaki oyun havuzuna benzetti: bebeğinizi sınırları belli bir havuzun içine koyarsınız, bebek orada güzelce oynar, siz de bir yandan telefonunuza ya da kitabınıza bakabilirsiniz. Bebek havuzdan çıkmaya çalıştığında ses çıkar, siz hemen fark edip onu havuza geri koyarsınız. Sanal makine de bilerek ya da bilmeyerek yapılan hataların işletim sisteminin ve bilgisayar platformunun olmaması gereken yerlerine müdahale etmesini engeller.

### 7.4 Taşınabilirlik avantajı

Hocaya göre daha önemli avantaj uygulamanın taşınabilirliğidir. Java'nın resmî sloganı "write once, run anywhere"dir (bir kez yaz, her yerde çalıştır). Derlenmiş kod, bir Java sanal makinesi yazılmış olduğu sürece aklınıza gelebilecek her donanımda aynı şekilde çalıştırılabilir. Java kodu hem işletim sistemi hem donanım açısından farklı platformlarda tam olarak aynı çalışır, aynı davranır ve aynı görünür.

Bir program yazdığınızda onu olabildiğince çok kişiye ulaştırmak istersiniz. Programı Windows için ayrı, farklı Linux dağıtımları için ayrı, macOS için ayrı mı kodlamayı tercih edersiniz, yoksa bir kez kodlayıp aynı uygulamayı bütün platformlarda kullanmayı mı? İkincisinin çok büyük bir avantajı vardır. Teoride bu C ile de yapılabilir, ama teoride kalır: çok farklı C standartları vardır ve C donanıma çok yakın bir dil olduğu için taşınabilirliği zordur. Programın birçok kısmını farklı işletim sistemleri, hatta aynı işletim sisteminin farklı sürümleri için farklı biçimlerde kodlamak gerekir. Hoca, aynı derleyici ve aynı IDE ile yazılmış küçük bir C programının bile iki bilgisayarda farklı davranabildiğini, nedeninin bulunamadığını anlattı; olası nedenler bir işletim sistemi yaması ya da kurulu başka bir program olabilir. Küçük bir programda bu oluyorsa büyük bir uygulamada çok daha fazla aksaklık çıkabilir.

## 8. JDK, JRE, JVM ve HotSpot

Kod derleyebilmek için Java Development Kit (JDK) gerekir; derleyiciler bunun içindedir. Ancak oluşturduğunuz programların çalışması için yalnız sanal makine yeterlidir; müşterileriniz ve kullanıcılarınız yalnız Java sanal makinesine (JVM) ihtiyaç duyar. JDK indirilip kurulduğunda JVM de kendiliğinden kurulur, çünkü JDK Java çalışma ortamını (JRE), JRE de Java sanal makinesini içerir. Slayttaki özet (ekrandan, 01:30:00):

- JDK geliştiriciler için, JRE son kullanıcılar içindir.
- JDK, JRE'yi içerir.
- JSE ⊃ JDK ⊃ JRE.

Java, çalışma anı performansı için HotSpot adlı bir çalışma anı iyileştiricisiyle gelir. HotSpot bazı kod ve bellek iyileştirmeleri yapar; bu yüzden bazı özel kodlar C dilinden bile hızlı çalışabilir. Hoca, C'nin donanıma bağımlılığı düşünüldüğünde küçük hataların performans farklarına yol açabileceğini belirtti. Örneğin bir bağlı liste oluşturup bir milyon kayıtta dolaşan bir test kodunu Java ile yazıp C'den daha hızlı çalıştırabilen kişiler bulgularını paylaşmıştır. Yine de hoca bunun çok önemli olmadığını, asıl darboğazın genellikle başka yerde olduğunu tekrarladı.

> **Ders sonrası not:** Hoca HotSpot'un Java 1.2'den beri geldiğini söyledi. HotSpot 1.2 döneminde ayrı bir eklenti olarak sunuldu; varsayılan sanal makine olması büyük olasılıkla J2SE 1.3 ile oldu.

## 9. Java Sürümlerinin Adlandırılması

### 9.1 Sun dönemi

Java'da maalesef iki farklı adlandırma ve numaralandırma düzeni vardır. Java'yı yaratan Sun Microsystems ilginç bir şirketti: daha çok donanım ve ağ şirketiydi. Yüksek performanslı sunucu ve iş istasyonu bilgisayarları, sunucu ve ince istemci tabanlı sistemler ile gelişmiş ağ ekipmanları üretiyordu. Telekom operatörleri ve finans kuruluşları gibi büyük şirketler bu sistemleri güvenilir bulup kullanıyordu. Şirket ağa bağlı cihazlar üzerine kafa yordu; bunlar bir uçta sunucular, öbür uçta internete bağlı akıllı cihazlardı. Hoca bunları "nesnelerin interneti" terimi ortaya atılmadan önceki nesnelerin interneti cihazları olarak nitelendirdi ve Sun'ın vizyoner ama erken kalmış bir şirket olduğunu söyledi; koşullar o zaman yeterince olgun değildi.

Sun, daha kârlı olmak ve daha yaygın kullanılmak için donanımının yazılım tarafını da denetlemesi gerektiğini düşündü. Kendi işletim sistemini, kendi derleyicilerini ve IDE'lerini oluşturdu; yeni bir nesneye yönelik dil de çıkarmak istedi. O dönemde en yaygın alternatif C++'tı; C++ donanıma çok bağlı bir dil olduğu için daha üst düzey nesneye yönelik dillere ihtiyaç vardı. Java'nın bir motivasyonu da buydu.

Java'nın ilk sürümü 1.0 umut verici bir nesneye yönelik dil olarak görüldü, ama tam bir yazılım yapmaya yetecek kadar olgun değildi. 1.1 de yeterince yaygınlaşmadı. Ardından gelen 1.2 önemli bir sürüm oldu: dil sonunda tam uygulama yazılımı yazmaya yetecek kadar olgunlaştı ve genişledi. Bunun üzerine 1.2 "Java 2 Platform" olarak duyuruldu.

Hoca bunun bir pazarlama numarası olduğunu düşündüğünü söyledi: "Java 2" görünce 2.0 anlaşılır, ama 1.2, 2.0'a eşit değildir. Bunu araba benzetmesiyle anlattı: 1.10 litre motorlu bir arabanın hızlanması ve performansı 2.0 litre motorlu bir arabanınkiyle aynı olmaz. Pek çok kişi bu adlandırmaya kızdı ve benimsemedi; Sun'ın içinde bile benimsemeyen çok çalışan olduğu için Java'nın kendi iç belgelerinde birçok yerde 1.2 olarak geçer.

O günden sonra iki adlandırma dalı oluştu. 1.3 çıktığında "Java 3" denmedi; "Java 2 Platform, Standard Edition 3" (ya da Enterprise Edition 3, Micro Edition 3) denildi, kısaca J2SE3. 1.4 için J2SE4, 1.5 için J2SE5 denildi. 1.5 Java için de önemli bir dönüm noktasıdır; dil bu sürümden itibaren çok kapsamlı, çok geniş ve çok ayrıntılı hâle geldi.

### 9.2 Oracle dönemi

Sun Microsystems bir süre sonra yeterince kârlı olmamaya başladı ve satın alınma tekliflerine açık olduğunu duyurdu. Oracle firması ilgilendi. Oracle önce veri tabanıyla başlamış, sonra kurumsal kaynak planlama sistemlerine genişlemişti; büyüme planlarına bir donanım firmasını katmak makul göründü. Sun'ın tek varlığı donanım değildi; yaygınlaşan Java dili de vardı.

Hoca, Android işletim sisteminin Java'nın açık kaynak kodunun büyük bir kısmını doğrudan kullandığı için önce Sun, sonra Oracle ile Google arasında lisans ücreti davaları görüldüğünü de belirtti.

> **Ders sonrası not:** Altyazıda davayı kimin kazandığı net değil. Oracle-Google davası büyük olasılıkla 2021'de ABD Yüksek Mahkemesi'nin Google lehine "adil kullanım" kararıyla sonuçlandı.

Java 1.6 çıktığında satın alma çalışmaları sürüyordu; 1.6 Sun'ın çıkardığı son sürüm oldu. Bu sürümde kısaltmadaki anlamsız "2" bırakıldı: "Java Platform Standard Edition, version 6", kısaca Java SE6 ya da JSE6. Yine de birçok yerde 1.6 olarak anılmaya devam etti. Tamamen Oracle döneminde çıkan ilk sürüm 1.7'dir (Java SE7).

### 9.3 Sürüm tablosu

Slayttaki tablo (ekrandan, 01:45:00):

| Geliştirici sürümü (eski yol) | Ürün sürümü (yeni yol) |
|---|---|
| Java 1.0, 1.1 | — |
| Java 1.2 | Java 2 Platform |
| Java 1.3 | Java 2 SE 3 (J2SE3) |
| Java 1.4, 1.5 | J2SE4, J2SE5 |
| Java 1.6 {Sun} | Java Platform Standard Edition, version 6 (Java SE6 / JSE6) |
| Java 1.7 {Oracle} | Java Platform Standard Edition, version 7 (Java SE7 / JSE7) |
| Java 1.8 | Java Platform Standard Edition, version 8 (Java SE8 / JSE8); 32 bit eski sistemler için LTS, ders kapsamında olmayan yeni dil özellikleri getirir |
| Java 1.9-1.16 | Kısa ömürlü sürümler (~6 ayda bir); desteği bitti, LTS olan JSE11 hariç |
| Java 1.17 | Java SE17; LTS, ders kapsamında olmayan dil özellikleri ve araçlar |
| Java 1.18 | To be announced |

### 9.4 1.8 ve LTS kavramı

1.8 önemli bir sürümdür, çünkü eski sistemler için uzun süreli destek (Long Term Support, LTS) sürümüdür. Eski sistemler 32 bitlik sistemlerdir: hem merkezi işlem birimi hem uygulama bir adımda en çok 32 bit bilgi işleyebilir. Donanım uzun zamandır 64 bite geçmiş olsa da bazı işletim sistemi sürümleri 32 bitte kaldı. Böyle sistemler kullanılıyorsa ya da Java uygulamalarında geriye dönük uyumluluk korunmak isteniyorsa kod Java 1.8 derleyicisiyle derlenip çalıştırılmalıdır.

Hoca bu yüzden bazı eski açık kaynak ya da akademik yazılımların düzgün çalışması için bilgisayarda Java 1.8 kurulu olmasının gerekebileceğini söyledi. İnternette bulunan bir Java aracı bilgisayarınızda düzgün çalışmazsa mevcut sürümü kaldırıp JDK 1.8 kurmak ya da başka bir bilgisayara yalnız 1.8 kurup denemek önerildi.

1.9'dan 1.16'ya kadar çıkan sürümler genelde kısa ömürlüdür; 6 ayda bir ya da yılda bir çıkar. Slaytta bunlar için "desteği bitti" yazar; bu, LTS olarak işaretlenen sürümlerin Windows'tan Mac'e, Linux'tan Raspberry Pi'ye kadar her platform için küçük güncellemelerle birkaç yıl destekleneceğinin garantisi olduğu anlamındadır. İndirirken ya LTS sürümü ya da en son sürüm seçilebilir; ikisi de ders için sorun çıkarmaz.

> **Ders sonrası not:** Java 9'dan itibaren sürüm numaralarındaki "1." öneki resmî olarak kaldırıldı (örneğin `java -version` çıktısında "15.0.1" yazar). Slayttaki "1.17", "1.18" ve hocanın söylediği "1.20" büyük olasılıkla Java 17, 18 ve 20'yi ifade eder.

### 9.5 Sürüm numarasının ayrıntıları

Örneğin JDK `17.0.2` gibi bir numarada ilk kısım ana sürüm numarasıdır. Üçüncü basamak (ortadaki sıfır) hocanın gördüğü kadarıyla hep sıfır kaldı. Son kısım ise güncelleme numarasıdır ve iki yüzlere, üç yüzlere kadar çıkabilir. Bu güncellemeler küçük hata düzeltmeleri, ufak güvenlik ve performans iyileştirmeleri içerir; bunları kurmak kesinlikle gerekli değildir.

Güncellemelerin olumsuz bir yanı vardır: yeni güncelleme kurulduğunda eskisi silinmez ve boşuna disk alanı kaplar. Özellikle JRE görev çubuğunda sık sık yeni sürüm kurulmasını önerir. Bu yüzden yeni bir JDK ya da JRE sürümü kurulacaksa önce mevcut sürüm kaldırılmalı, sonra yenisi kurulmalıdır.

## 10. JDK'yı ve Dokümantasyonu Edinmek

### 10.1 JDK'yı indirmek

JDK, Oracle'ın Java indirme sayfasından alınır; sayfanın sağ üst köşesindeki "Download Java" düğmesine tıklanır. Kayıt sırasında sayfada şu bilgiler yazıyordu (ekrandan, 02:00:00):

- "Java 19 and Java 17 available now": Java 17 LTS, Java SE platformunun en son uzun süreli destek sürümüdür.
- JDK 19, Mart 2023'e kadar güncelleme alacak ve sonra JDK 20 ile yerini bırakacak.
- JDK 17 en az Eylül 2024'e kadar güncelleme alacak.

Hoca, Java 19 ya da Java 17'nin hangisi kurulursa kurulsun uzun yıllar sorun çıkmayacağını söyledi. Windows, macOS ve Linux için ayrı paketler vardır; hoca Windows için sıkıştırılmış arşiv yerine çalıştırılabilir kurulum dosyasını seçti. Kurulum dosyasına çift tıklayıp hiçbir ayarı değiştirmeden "Next" ile ilerlemek yeterlidir. Eskiden 32 bit ve 64 bit ayrımı vardı, bu ayrım bir süredir kalktı.

### 10.2 API dokümantasyonu

Aynı sayfadan JDK dokümantasyonu da zip dosyası olarak indirilebilir; bir lisans onayı istenir. Zip bilgisayarda uygun bir yere açılır. Dokümantasyon çevrimiçi de vardır; arama motorunda "Java documentation" diye aranarak bulunabilir. Çevrimiçi sayfada en güncel sürümün dokümantasyonu açılır, ama önceki sürümlerinkine de geçilebilir. API dokümantasyonu bağlantısından `java.base` modülüne tıklanır; derste bu modüle odaklanılacaktır. Yerel kopyada `docs/api/index.html` dosyası açılır (ekrandan, 02:05:00). Çevrimiçi ve yerel sürümlerin içeriği aynıdır, yalnız biçemde küçük farklar vardır.

Dokümantasyonda paketler listelenir. Java'da paket (package) bir Java kütüphanesidir; hoca bunu C'deki başlık dosyasına benzetti. Örneğin `java.lang` paketi her kaynak dosyaya kendiliğinden dahil edilen (import edilen) varsayılan pakettir. Paket sayfası önce paketin kullanımına genel bir bakış verir, sonra paketteki her arayüzü, sınıfı, enum'u ve istisnayı listeler. Ekranda `java.lang` paketinin açıklamasında sarmalayıcı sınıflar (`Boolean`, `Character`, `Integer`, `Long`, `Float`, `Double`), `Math`, `String`, `StringBuffer`, `StringBuilder`, sistem işlemleri için `ClassLoader`, `Process`, `Runtime`, `System` gibi sınıflar ve `throw` ile fırlatılabilen nesneleri kapsayan `Throwable` anlatılıyordu (ekrandan, 02:05:00).

Hoca örnek olarak `String` sınıfının sayfasını açtı. Bir sınıf sayfasında önce sınıfın kalıtım hiyerarşisi, sonra uyguladığı bütün arayüzler görülür (kalıtım ve arayüzler sonra işlenecek). Ardından sınıfa genel bakış, nesnesinin nasıl oluşturulacağı ve temel metotların kullanımı gelir. Sonra her kurucu (constructor), her metot ve her üye alan listelenir; her metot için tek cümlelik bir özet vardır. Bağlantıya tıklanınca metodun ayrıntılı açıklaması, kullanım örnekleri, hangi parametrenin ne için kullanıldığı ve ne döndürdüğü görülür.

Bir dil API dokümantasyonundan öğrenilmez. Derste ve Java kitaplarında hangi işin hangi sınıfla nasıl yapılacağı öğretilir; bir sınıfın daha ayrıntılı bilgisine ihtiyaç duyulduğunda kesin kaynak bu dokümantasyondur.

**Soru:** Linux dağıtımlarındaki gibi Java için paket yöneticileri var mı? **Cevap:** Kullanmak için özel bir şeye ihtiyaç yoktur. Yazdığınız Java uygulamasını bir jar dosyası olarak paketleyip paylaştığınızda, bu jar dosyasını kendi yoluna (classpath) ekleyen herkes o paketteki herhangi bir sınıftan nesne oluşturup metotlarını çağırabilir ya da o sınıflardan kalıtımla yeni sınıflar türetebilir. Java sanal makinesinin kendi sınıf yükleme mekanizması (class loader) vardır ve bu mekanizma sanal makinenin içine gömülüdür.

### 10.3 Kurulumu denetlemek

JDK'nın doğru kurulup kurulmadığını anlamak için komut satırı açılır ve `java -version` yazılır. Hocanın ekranındaki çıktı (ekrandan, 02:10:00):

```text
> java -version
java version "15.0.1" 2020-10-20
Java(TM) SE Runtime Environment (build 15.0.1+9-18)
Java HotSpot(TM) 64-Bit Server VM (build 15.0.1+9-18, mixed mode, sharing)

> mava -version
'mava' is not recognized as an internal or external command,
operable program or batch file.
```

Böyle bir sürüm çıktısı görülüyorsa JDK doğru kurulmuştur. Çıktıda Java çalışma ortamının sürümü ve daha önce söz edilen HotSpot iyileştiricisi görünür. Hoca kasten yanlış komut (`mava`) yazarak kurulum başarısız olduğunda görülecek mesajı gösterdi.

**Soru:** 1.8 kullanılabilir mi? **Cevap:** Evet, 1.8 ile bu dersin örnekleri sorunsuz çalışır.

## 11. IDE Seçimi ve Eclipse Kurulumu

Java'yı kurup dokümantasyonu indirdikten sonra derleme, çalıştırma ve proje oluşturma işleri için bir IDE indirmek yararlı olur. Bir dönem JDK, NetBeans IDE ile birlikte paketlenmiş olarak da indirilebiliyordu; artık uzun zamandır doğrudan ve yalnız JDK olarak indiriliyor.

Hoca Eclipse IDE'yi tercih ediyor. Bunun bir nedeni alışkanlık: yaklaşık 20 yıl önce Eclipse birçok IDE'nin önündeydi; diğerleri bu farkı epey kapattı. Eclipse eklentilerle çok farklılaştırılabilen bir yazılım ailesidir. Örneğin IBM, Microsoft'un Team Foundation Server'ına alternatif olarak sunduğu Rational ürün ailesini Eclipse eklentileri geliştirerek oluşturdu. Bu araçlar proje görevleri tanımlayıp programcılara atamaktan görevlerin kim tarafından, ne zaman, ne kadarının yapıldığının kaydı ve analizine kadar yazılım geliştirme yaşam döngüsünün her ihtiyacını başka yazılımlara geçmeden karşılar; gerçek bir ortamda bunlara ihtiyaç vardır. NetBeans, JCreator, IntelliJ gibi başka IDE'ler de kullanılabilir.

> **Hocanın vurgusu:** Java'nın taşınabilirliği çok yüksek olduğu için farklı IDE'lerle çalışmak genellikle sorun çıkarmaz. Hocanın paylaşacağı kaynak kodlar da herhangi bir IDE'ye aktarılabilir.

Eclipse'in bir avantajı, kurulum için yönetici yetkisine ihtiyaç duymamasıdır: sıkıştırılmış dosya açılır ve çift tıklanarak kullanılır. Yeter ki bilgisayarda bir JDK kurulu olsun. Eclipse.org sitesinin tasarımı Java sitesine benzer; sağ üst köşede indirme düğmesi vardır. Hoca doğrudan "Download" yerine "Download Packages" bağlantısını önerdi. Bu ders için yeterli olan paket "Eclipse IDE for Java Developers"tır (302 MB; Windows, macOS ve Linux sürümleri var). Doğrudan indirme düğmesi büyük olasılıkla kurumsal Java ve web geliştiricileri için ek eklentiler içeren 516 MB'lık "Eclipse IDE for Enterprise Java and Web Developers" paketini indirir; bu ders için gerekmez. C/C++ geliştirme için de ayrı bir Eclipse sürümü vardır; onu kullanmak için bir C/C++ derleyicisini ayrıca kurup IDE ile ilişkilendirmek gerekir (ekrandan, 02:15:00).

Eclipse ilk kez çalıştırıldığında varsayılan çalışma alanı (workspace) olarak hangi dizinin kullanılacağını sorar; varsayılan olarak kullanıcı hesabı dizininde bir `eclipse-workspace` klasörü önerilir. "Bunu varsayılan olarak kullan ve bir daha sorma" kutusu işaretlenip devam edilebilir. Ardından bir karşılama penceresi gelir; kapatıldığında bir daha açılmaz. Soldaki Package Explorer penceresi ilk proje oluşturulduğunda kendiliğinden açılır.

## 12. İlk Proje ve İlk Program

### 12.1 Proje oluşturma ve sürüm uyuşmazlığı

Yeni proje için File > New > Java Project seçilir ve projeye bir ad verilir. "Use default location" seçiliyse proje, seçilen çalışma alanının altında proje adıyla aynı adlı bir dizinde oluşturulur. Bu pencerede projenin hangi Java sürümünün kurallarına göre derleneceği (execution environment) ya da varsayılan JRE seçilebilir.

Derste hocanın bilgisayarında JDK 15 kuruluyken en yeni Eclipse sürümü projeye varsayılan olarak JavaSE-19 kütüphanesini atadı ve şu hata çıktı (ekrandan, 02:20:00):

```text
Unbound classpath container: 'JRE System Library [JavaSE-19]' in project 'NYP_Denemeler'
The project cannot be built until build path errors are resolved
```

Çözüm, proje oluşturulurken execution environment olarak bilgisayarda kurulu olan sürümü (burada JavaSE-15) seçmekti. Hoca, eski denemelerde JDK sürümü eski olsa bile Eclipse'in sorun çıkarmadığını, ama JDK ile Eclipse sürümleri arasında çok fazla yıl açılınca böyle sorunlar olabildiğini söyledi; Eclipse'in farklı sürümlerinin birlikte çalışmayı sevmediği JDK sürümleri olabilir. En kolayı, Java'nın da Eclipse'in de en son sürümünü indirmektir.

Proje içinde Java'nın standart kütüphanesi (JRE System Library; altında `java.base` modülü ve paketleri) yalnız referans olarak görünür; bunlar projeye doğrudan eklenmez, gerektiğinde ilgili sınıflar kullanılır. Kaynak kodlar `src` dizini altında yer alır. Eclipse ayarlarından bu davranış değiştirilebilir, ama hoca `.java` uzantılı kaynak dosyalarla `.class` uzantılı derlenmiş dosyaların ayrı dizinlerde durmasının tercih edildiğini, bu yüzden ayarın böyle kalmasını önerdi.

### 12.2 Paket ve sınıf

Önce bir paket oluşturuldu. Paket konusu ileride işlenecek, ama ortak bir amaca hizmet eden sınıf kodlarını ortak bir paket altında toplamak her zaman önerilir. İlk hafta olduğu için paketin adı `hafta01` yapıldı. Paketin üzerinde sağ tıklayıp New > Class ile `Merhaba` adlı bir sınıf oluşturuldu ve "main metodunu oluştur" seçeneği işaretlendi.

`main` metodu C'deki `main` gibidir: bir sınıfın içinde `main` metodu varsa o sınıfın kodu doğrudan çalıştırılmaya başlanabilir. Metot adı aynı kalmıştır, imzası C'dekinden biraz farklıdır, ama `main` görüldüğünde bunun başlangıç noktası olduğu hemen anlaşılır. Eclipse'in ürettiği iskelet (ekrandan, 02:25:00):

```java
package hafta01;

public class Merhaba {

    public static void main(String[] args) {
        // TODO Auto-generated method stub

    }

}
```

`public`, `static`, `void`, `private`, `protected`, `final`, `abstract` gibi anahtar kelimelerin ne olduğu sonraki bir-iki hafta içinde anlatılacak; şimdilik kalıp olarak düşünülmesi istendi.

### 12.3 Yorum, çıktı ve çalıştırma

Sözdizimi bu açılardan C'ye benzer: `//` tek satırlık yorum, `/*` ile `*/` arası çok satırlık yorumdur. Eclipse'in kolaylığı kullanılarak `sysout` yazıp Ctrl+Space basıldığında kod tamamlama `System.out.println` ifadesini yazar. Metinler (string) Java'da da çift tırnakla yazılır. Hoca Türkçe karakterlerin doğru çıktığını göstermek için metne Türkçe karakter de koydu. Dosya Ctrl+S ile kaydedildi, sınıfın üzerinde sağ tıklanıp Run As > Java Application seçildi. Sınıfta `main` metodu olmasaydı bu seçenek çıkmazdı. Alttaki konsol penceresinde çıktı Türkçe karakterlerle sorunsuz göründü.

Tamamlanmış programın bu notu hazırlayan tarafından kurulan hali:

```java
package hafta01;

public class Merhaba {

    public static void main(String[] args) {
        System.out.println("Merhaba Dünya, ders başladı");
    }

}
```

Çıktı:

```text
Merhaba Dünya, ders başladı
```

<!-- BELİRSİZ: println içindeki metnin tamamı karede okunamıyor; konsolda yalnız "Merhaba Dünya, d..." görünüyor, altyazıda "Merhaba, dünya, ders, başladı ve bitiyor" geçiyor. Metin bu nota yaklaşık olarak alındı. -->

Kod bu notu hazırlayan tarafından `java` ile çalıştırılıp yukarıdaki çıktı doğrulandı.

Hoca `System.out` ifadesinde nokta konunca Eclipse'in `System` sınıfının üyelerini listelediğini, `out` üyesinin ne olduğunun da `public`, `final`, `static` gibi kavramlar görüldükten sonra açıklanacağını söyledi. Bir öğrencinin sorusu üzerine `\n`'nin, C'deki `printf` içinde yazıldığı gibi yeni satır karakteri olduğu söylendi.

> **Ek bilgi (derste anlatılmadı):** `System.out.print` satır sonu eklemez, `System.out.println` ekler. `System.out.printf` ise C'deki `printf` gibi biçim dizgisiyle çalışır.

### 12.4 Dosyalar diskte nerede?

Projenin üzerinde Properties > Resource seçildiğinde projenin diskteki konumu görülür ve yanındaki düğmeyle klasör açılabilir. Çalışma alanı dizininin altında proje adıyla aynı adlı bir dizin vardır. Bu dizinde:

- `.settings` klasörü projeye özel, çoğunlukla Eclipse'e özgü ayarları ve yapılmışsa derleme ayarlarını tutar.
- `src` altında, paket adıyla aynı adlı klasörde (`hafta01`) `Merhaba.java` kaynak dosyası durur (ekrandan, 02:30:00). Bu dosya Not Defteri ile açılıp okunabilir.
- `bin` altında, yine paket adlı klasörde `Merhaba.class` derlenmiş dosyası durur.

`.class` dosyası Not Defteri ile açıldığında çoğu anlamsız görünür, ama bazı parçalar seçilebilir: `hafta01` paketindeki `Merhaba` sınıfının adı, bütün sınıfların genel üst sınıfı olan `Object` sınıfı (ayrıntıları sonra görülecek), çağrılan `println` metodu ve yazılan metin. Onaltılık (hexadecimal) olarak bakıldığında biçim daha anlamlı görünür. Hoca bu biçimi bilmenin kesinlikle gerekmediğini, yalnız ilk hafta olduğu için gösterdiğini söyledi.

Bir projenin kaynak kodları paylaşılacaksa proje dizini sıkıştırılıp içinde yalnız `src` dizini bırakılabilir; `bin` içeriğine gerek yoktur, çünkü proje bir IDE'ye aktarıldığında `bin` dizini ve diğer dosyalar kendiliğinden yeniden oluşturulur.

## 13. UML Çizim Araçları

Slayttaki ücretsiz geliştirme araçları listesi (ekrandan, 02:35:00):

- IDE: Integrated Development Environment.
- Eclipse (http://www.eclipse.org):
  - UML şeması çizmek için bir eklenti (eUML2 gibi) kurmak gerekir.
  - GUI uygulaması yazmak için bir eklenti kurmak gerekir.
  - Bilgisayarda yönetici yetkisi gerekmez, zip'i açmak yeter.
  - 64 bit ve 32 bit ayrımına dikkat edilmeli (Eclipse IDE 2018-09 M3 son 32 bit sürümdür).
- Apache NetBeans:
  - UML şeması çizmek için bir eklenti gerekir.
  - Yerleşik GUI düzenleyicisi vardır.
  - Kurulum için yönetici yetkisi gerekir.
- JCreator, IntelliJ gibi tercih edilen diğer IDE'ler.
- Ücretsiz UML modelleme araçları:
  - Violet UML: hafif, bu ders için yeterli.
  - ArgoUML.

Hoca ders notlarındaki UML şemalarını Violet UML ile çizdiğini söyledi. Violet UML basit bir jar dosyasıdır; bilgisayarda JDK kuruluysa kendiliğinden çalıştırılabilir. Öğrencilerin buna ancak örneğin bir şema çizmeleri gereken çevrimiçi bir sınav olursa ihtiyacı olacaktır.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:34:17): Doğrudan çalıştırılan diller daha hızlıyken Java neden yorumlanarak çalışır? Bunun bir avantajı var mı?

> **Cevap (derste verildi):** İki avantajı vardır. Birincisi güvenliktir: kodu sanal makine yürüttüğü için bellek ve pointer hataları ya da kötü niyetli kod işletim sisteminin ve platformun başka yerlerine doğrudan erişemez; sanal makine bir güvenlik kalkanıdır. İkincisi ve daha önemlisi taşınabilirliktir: derlenmiş kod, JVM'si olan her işletim sistemi ve donanımda aynı şekilde çalışır ("write once, run anywhere"). Yorumlamanın küçük performans bedeli, ağ iletişimi gibi gerçek dünyadaki gecikmelerin yanında önemsizdir.

**Soru 2** (derste sözlü, 02:07:28): Linux dağıtımlarındaki gibi Java için paket yöneticisi var mı?

> **Cevap (derste verildi):** Kullanmak için özel bir paket yöneticisine gerek yoktur. Sınıflar bir jar dosyası olarak paketlenip paylaşılır; jar dosyasını yoluna ekleyen herkes içindeki sınıfları kullanabilir ya da onlardan kalıtımla yeni sınıflar türetebilir. JVM'nin içine gömülü kendi sınıf yükleme (class loader) mekanizması vardır.

## Dersin Toparlaması

Bu ilk derste dersin kapsamı, Java'nın neden seçildiği, önerilen kaynaklar ve UML'nin nesneye yönelik tasarımdaki yeri anlatıldı. Ardından Java'nın üç çalışma ortamı sürümü (JSE, JME, JEE), derlenen ve yorumlanan diller arasındaki fark, yorumlamanın güvenlik ve taşınabilirlik avantajları, JDK-JRE-JVM ilişkisi ve HotSpot iyileştiricisi ele alındı. Java sürümlerinin Sun ve Oracle dönemlerindeki iki farklı adlandırma düzeni ve LTS kavramı açıklandı.

Dersin son bölümünde uygulamaya geçildi: JDK ve API dokümantasyonu indirildi, kurulum `java -version` ile denetlendi, Eclipse kurulup ilk proje, ilk paket ve `main` metodu olan ilk sınıf oluşturuldu ve çalıştırıldı. `public`, `static`, `void` gibi anahtar kelimelerin anlamı ile nesneler, sınıflar ve UML sınıf diyagramları sonraki derslerde işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
