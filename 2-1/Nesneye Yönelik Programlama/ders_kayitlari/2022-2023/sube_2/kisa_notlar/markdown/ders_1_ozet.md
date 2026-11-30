# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin kapsamı
  - Ders Java ile nesneye yönelik programlamayı anlatır. Slayttaki konu sırası: Java diline genel bakış, nesneler ve sınıflar, UML sınıf şemaları, nesne durumu, davranışı ve metotlar, ilkel tipler ve sarmalayıcılar (wrapper), metot parametrelerinin incelikleri (call-by-value-of-references), nesne ve sınıf işbirlikleri ve ilişkileri, UML etkileşim (sıralama) diyagramları, kalıtım ve soyut sınıflar, arayüzler ve çoklu kalıtım, çok biçimlilik, metot ezme (overriding) ve aşırı yükleme (overloading), enum sınıfları, temel veri yapılarıyla (List ve Map) generic sınıflara giriş, istisna yönetimi, tip dönüştürme, dosya ve akışlarla çalışma (serileştirme), iç sınıflar, çoklu iş parçacığına giriş, birim testi (ekrandan, 01:20:00).
  - Konu sırası kesin değildir. Örneğin enum sınıfları kalıtımdan önce de işlenebilir.
  - Dersin ilk yarısı dilden bağımsız nesneye yönelik konuları, ikinci yarısı Java'ya özgü kütüphaneleri (dosya kütüphanesi gibi) ele alır. Bu yüzden yalnız Java kullanılır.
  - Spring gibi bir framework işlenmez. Java ile grafik arayüz (GUI) kodlama derste anlatılmaz, ama gereken altyapı (iç sınıflar vb.) verilir. GUI için Java'nın kendi Swing kütüphanesi önerilir.
- Kaynaklar
  - Java için: Deitel & Deitel, "Java How to Program" (7. baskı ya da yenisi, "early objects" sürümü) ve Horstmann & Cornell, "Core Java" Cilt I ve II (7. baskı ya da yenisi) (ekrandan, 00:25:00).
  - UML için: Martin Fowler, "UML Distilled", 3. baskı. Bu kitap UML'yi anlatırken her diyagramın karşılık geldiği nesneye yönelik ilkeleri de öğretir.
  - Hangi kitabın uygun olduğunu anlamak için bildiğiniz bir konunun bölümünü okuyup anlatım tarzına, sonra bilmediğiniz bir konunun bölümünü okuyup ondan bir şey öğrenip öğrenemediğinize bakmak önerildi.
- Yapısal önce mi, nesne önce mi?
  - Tarihte önce yapısal programlama, sonra nesneye yönelik programlama ortaya çıktı. Nesneye yönelik programlama yapısal programlamanın üst kümesidir: bir nesnenin kendi içi yapısal kurallarla çalışır, üstüne nesneye yönelik kurallar eklenir.
  - "Structured first" yaklaşımında önce yapısal, sonra nesneye yönelik konular öğretilir. "Objects first" yaklaşımında önce nesnenin temel ilkeleri, sonra kontrol akışı ve döngüler, ardından ileri nesneye yönelik konular gelir. İki yaklaşım da başarılı olabilir.
- UML (Unified Modeling Language)
  - Algoritma derslerinde önce akış diyagramı çizip sonra kodlandığı gibi, nesneye yönelik programlamada da önce tasarım yapılır, sonra kodlanır. En basit problemde bile birden fazla sınıf gerektiği için iyi tasarım çözümün başarısı için çok önemlidir.
  - Derste UML sınıf diyagramları ve sıralama (sequence) diyagramları öğretilir. Sınıf diyagramı çözümün genel tasarımını, sıralama diyagramı çalışma anındaki nesne etkileşimlerini gösterir.
  - UML'den önce farklı araştırmacıların farklı diyagram türleri vardı. Bunların güçlü yanları birleştirilerek "unified" (birleşik) dil oluşturuldu.
- Java çalışma ortamı sürümleri (ekrandan, 01:25:00)
  - Standard Edition (JSE): mobil cihazlar dışında her türlü uygulama için. Derste JSE kullanılır.
  - Micro Edition (JME): mobil ve küçük cihazlar için; JSE kütüphanelerinin bir alt kümesidir. Günümüz akıllı telefonları için çok zahmetlidir; düşük işlem gücüne sahip cihazlara (akıllı buzdolabı, TV kutusu) yöneliktir.
  - Enterprise Edition (JEE): JSE artı bir uygulama sunucusu (App. server). Sunucu kimlik doğrulama, güvenlik, işlem (transaction) desteği gibi hizmetleri verir; bunların kodu ayrıca yazılmaz. Temel sunucu "Sun Java System Application Server"dır; IBM WebSphere, BEA WebLogic, Apache Tomcat gibi uyumlu alternatifler vardır.
- Derlenen ve yorumlanan diller (ekrandan, 01:30:00)
  - Kaynak kod (`.java`) derleyici (`javac.exe`) ile derlenmiş koda (`.class`) dönüştürülür.
  - Derlenen dillerde bağlayıcı (linker) derlenmiş kodu işletim sisteminin doğrudan çalıştırdığı çalıştırılabilir koda çevirir. Yorumlanan dillerde derlenmiş kodu bir yorumlayıcı çalıştırır; Java'da bu yorumlayıcı Java Sanal Makinesi'dir (JVM).
  - Yorumlamanın küçük bir performans bedeli vardır, ama gerçek uygulamalarda ağ gecikmesi bu farktan çok daha büyüktür.
  - Avantajları: güvenlik (kod işletim sisteminde doğrudan çalışmaz, bellek hataları sistemin başka yerlerine zarar veremez) ve taşınabilirlik ("write once, run anywhere").
- JDK, JRE, JVM
  - JDK (Java Development Kit) geliştiriciler içindir, `javac.exe`'yi içerir. JRE (Java Runtime Environment) son kullanıcı içindir ve JVM'yi (`java.exe`/`javaw.exe`: komut satırı ve GUI uygulamaları için) içerir. JSE ⊃ JDK ⊃ JRE.
  - HotSpot adlı çalışma anı iyileştiricisi kod ve bellek iyileştirmeleri yapar; bazı kodlar bu sayede C'den bile hızlı çalışabilir.
- Java sürüm adlandırması (ekrandan, 01:45:00)
  - Eski (geliştirici) ve yeni (ürün) adlandırma yan yana yaşar: 1.2 "Java 2 Platform", 1.3 "J2SE3", 1.4 ve 1.5 "J2SE4/J2SE5", 1.6 (Sun'ın son sürümü) "Java SE6", 1.7 (ilk Oracle sürümü) "Java SE7", 1.8 "Java SE8".
  - 1.5 en kritik sürümdür; dil bu sürümle çok genişledi. Kaynak kitap 1.5 ya da yenisine göre yazılmış olmalıdır.
  - 1.8, 32 bit eski sistemler için uzun süreli destekli (LTS) sürümdür. Eski bazı araçlar yalnız 1.8 ile çalışabilir.
  - 1.9-1.16 kısa ömürlü sürümlerdir (yaklaşık 6 ayda bir). JSE11 ve JSE17 LTS sürümleridir.
  - `17.0.2` gibi bir numarada ilk kısım ana sürüm, son kısım güncelleme numarasıdır. Güncelleme küçük hata, güvenlik ve performans düzeltmeleri içerir. Yeni güncelleme eskisini silmez; yeni sürüm kurmadan önce eskisini kaldırmak önerildi.
- JDK ve dokümantasyon
  - JDK Oracle'ın Java indirme sayfasından alınır; o tarihte JDK 19 en son, JDK 17 LTS sürümdü (ekrandan, 02:00:00). İkisi de ders için uygundur.
  - API dokümantasyonu çevrimiçi okunabilir ya da zip olarak indirilip `docs/api/index.html` ile yerelde açılabilir. Derste `java.base` modülü kullanılır.
  - Paket (package) bir Java kütüphanesidir; C'deki başlık dosyasına benzetildi. `java.lang` her kaynak dosyaya kendiliğinden dahil edilen pakettir. Bir sınıfın sayfasında kalıtım hiyerarşisi, uyguladığı arayüzler, kurucular, metotlar ve üye alanlar yer alır (ekrandan, 02:05:00).
  - Kurulum komut satırında `java -version` ile denetlenir. Yanlış komut (örneğin `mava -version`) "is not recognized as an internal or external command" hatası verir (ekrandan, 02:10:00).
- IDE ve ilk program
  - Hoca örneklerini Eclipse ile yapar; NetBeans, IntelliJ, JCreator gibi başka IDE'ler de kullanılabilir. Eclipse yönetici yetkisi istemez, zip açılıp çalıştırılır. İndirirken "Download Packages" altından "Eclipse IDE for Java Developers" seçilmelidir (ekrandan, 02:15:00).
  - Eclipse ilk açılışta bir çalışma alanı (workspace) dizini sorar. File > New > Java Project ile proje oluşturulur. Kaynak kodlar `src`, derlenmiş dosyalar `bin` dizinindedir.
  - Projede seçilen JRE sürümü kurulu değilse (örneğin JavaSE-19 seçili, bilgisayarda 15 kurulu) "Unbound classpath container" hatası çıkar; çözüm kurulu sürümü (execution environment) seçmektir (ekrandan, 02:20:00).
  - Önce bir paket (`hafta01`), içinde `main` metodu olan bir sınıf (`Merhaba`) oluşturuldu. `main` metodu olan sınıf doğrudan çalıştırılabilir (Run As > Java Application).
  - Eclipse'te `sysout` yazıp Ctrl+Space basınca `System.out.println` tamamlanır. Yorumlar C'deki gibidir: `//` tek satır, `/* ... */` çok satır.
- UML çizim araçları: Violet UML (hafif, ders için yeterli) ve ArgoUML (ekrandan, 02:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Soru sormak
  - Canlı katılmanın en büyük avantajı soru sorabilmektir; takıldığınız yerde hemen sormanız istendi.
- UML bilmek yazılım geliştirici için zorunludur
  - Ekipteki her programcı UML diyagramlarını okuyabilmeli, oluşturabilmeli, koda ve koddan diyagrama dönüştürebilmelidir. Teknik dokümantasyon her yazılım projesinde önemlidir.
  - Sıralama diyagramları ayrıntılı işlenecek: bir metodun sıralama diyagramını çizmek ya da bir diyagramdan metot kodunu yazmak istenebilir.
- Tip dönüştürme "gerekli bir kötülüktür"
  - İyi tasarım yapılırsa tip dönüştürmeye gerek kalmaz. Java'da yalnız birkaç yerde açık dönüştürme zorunludur.
- Türkçe karakter kullanmayın
  - Sınıf, metot ve üye alan adlarında Türkçe karakter kullanılmamalıdır; farklı işletim sistemlerinde sorun çıkabilir. Büyük-küçük harf ayrımı programlama dillerinde önemlidir.
- Taşınabilirlik güvenlikten de önemlidir
  - Programı Windows, farklı Linux dağıtımları ve macOS için ayrı ayrı kodlamak yerine bir kez yazıp her yerde çalıştırmak büyük avantajdır. C'de bu teoride mümkündür ama donanıma çok yakın olduğu için pratikte zordur.
- Kaynak seçimi
  - Java kaynağı en az 1.5 sürümünü desteklemelidir; mümkün olan en güncel baskı alınmalıdır.

## Kısa Tekrar Notları

- `.java` → `javac` → `.class` → JVM yorumlar.
- JSE: genel uygulamalar; JME: küçük/mobil cihazlar; JEE: JSE + uygulama sunucusu.
- JSE ⊃ JDK ⊃ JRE; JDK geliştirici, JRE son kullanıcı içindir.
- Yorumlamanın iki avantajı: güvenlik ve taşınabilirlik ("write once, run anywhere").
- HotSpot: çalışma anı kod ve bellek iyileştiricisi.
- Kritik sürüm 1.5; 32 bit eski sistemler için 1.8; LTS sürümler 11 ve 17.
- 1.2 "Java 2" diye pazarlandı ama 2.0 değildir.
- `java -version` ile kurulum denetlenir.
- `java.lang` paketi her dosyaya kendiliğinden dahil edilir.
- `main` metodu olan sınıf doğrudan çalıştırılabilir; `src` kaynak, `bin` derlenmiş dosyalar.
- Tanımlayıcılarda Türkçe karakter yok.
- UML: sınıf diyagramı tasarımı, sıralama diyagramı çalışma anı etkileşimini gösterir.

## Detaylı Açıklamalar

- Derleme ve yorumlama
  - Kaynak kod insanın okuyabildiği bir metin dosyasıdır, bilgisayar onu doğrudan çalıştıramaz. Derleyici bu kodu derlenmiş koda çevirir. C gibi derlenen dillerde bağlayıcı derlenmiş kodu işletim sisteminin doğrudan çalıştırdığı bir dosyaya dönüştürür; bu yüzden çalışma anı performansı daha iyidir. Java gibi yorumlanan dillerde derlenmiş kodu (`.class`) sanal makine yürütür ve işletim sistemine ne yapacağını söyler.
  - Hoca performans farkını şöyle değerlendirdi: yorumlamanın getirdiği yüzde 10-20'lik fark, örneğin 80 ms yerine 100 ms, insanın fark edemeyeceği bir farktır. İşlemin sonucu bir sunucuya gidip onay bekleyecekse ağ iletişimi yarım saniye ya da bir saniye sürer; asıl gecikme oradadır. HotSpot iyileştirmeleri sayesinde bağlı liste üzerinde bir milyon kayıtta dolaşan bir test kodunu Java ile C'den hızlı çalıştıranlar da olmuştur.
  - Güvenlik avantajı için hoca çocuk parkı benzetmesini kullandı: sanal makine, bebeğin içinde güvenle oynadığı sınırları belli bir oyun havuzu gibidir. C'de bir pointer işleminde yıldız yerine ampersand koymak gibi küçük bir hata programı çökertebilir, daha kötüsü buffer overflow gibi güvenlik açıklarına yol açabilir. Sanal makine bu hataların işletim sistemine ve platformun başka yerlerine taşmasını engeller.

- Java sürümlerinin tarihi
  - Java, aslen donanım ve ağ şirketi olan Sun Microsystems tarafından geliştirildi. Sun, donanımının yazılım tarafını da denetlemek için kendi işletim sistemini, derleyicilerini ve nesneye yönelik bir dil olarak Java'yı çıkardı. O dönemde en yaygın nesneye yönelik dil C++'tı; Java donanımdan daha bağımsız, daha üst düzey bir dil olarak tasarlandı.
  - 1.0 umut verici ama olgunlaşmamış bir sürümdü; 1.1 de yeterince yaygınlaşmadı. 1.2 ile dil tam uygulama yazmaya yetecek olgunluğa ulaştı ve "Java 2 Platform" adıyla duyuruldu. Hoca bunu bir pazarlama numarası olarak niteledi ve 1.10 motorlu bir arabayla 2.0 litre motorlu arabanın aynı olmayacağı benzetmesini yaptı. O günden sonra iki ayrı adlandırma dalı oluştu.
  - Sun daha sonra Oracle tarafından satın alındı. 1.6, Sun'ın çıkardığı son sürüm oldu ve adlandırmadaki anlamsız "2" bu sürümde bırakıldı (Java SE6). Tamamen Oracle döneminde çıkan ilk sürüm 1.7'dir.

| Eski adlandırma | Yeni adlandırma (ekrandan, 01:45:00) |
|---|---|
| Java 1.0, 1.1 | — |
| Java 1.2 | Java 2 Platform |
| Java 1.3 | Java 2 SE 3 (J2SE3) |
| Java 1.4, 1.5 | J2SE4, J2SE5 |
| Java 1.6 (Sun) | Java SE6 / JSE6 |
| Java 1.7 (Oracle) | Java SE7 / JSE7 |
| Java 1.8 | Java SE8; 32 bit eski sistemler için LTS |
| Java 1.9-1.16 | Kısa ömürlü sürümler (JSE11 LTS hariç) |
| Java 1.17 | Java SE17, LTS |

  - Ders sonrası not: Java 9'dan itibaren sürüm numaralarında "1." öneki resmî olarak kaldırıldı; slayttaki "1.17" ve "1.18" büyük olasılıkla Java 17 ve Java 18'i ifade eder. HotSpot'un Java 1.2 ile geldiği söylendi; HotSpot 1.2 döneminde ek olarak sunuldu, varsayılan sanal makine olması büyük olasılıkla 1.3 ile oldu.

- İlk program
  - Ekrandaki sınıf iskeleti (ekrandan, 02:25:00); `println` içindeki metin altyazıdan ve konsol çıktısından kurulmuştur:

  ```java
  package hafta01;

  public class Merhaba {

      public static void main(String[] args) {
          System.out.println("Merhaba Dünya, ders başladı");
      }

  }
  ```

  - Kod bu notu hazırlayan tarafından `java` ile çalıştırıldı; çıktı `Merhaba Dünya, ders başladı` oldu. Türkçe karakterler konsolda sorunsuz göründü.
  - <!-- BELİRSİZ: println içindeki metnin tam hali karede kısmen görünüyor ("Merhaba Dünya, d..."); altyazıda "Merhaba, dünya, ders, başladı ve bitiyor" geçiyor. -->
  - `public`, `static`, `void`, `String[] args` gibi anahtar kelimelerin anlamı sonraki haftalarda anlatılacak; şimdilik kalıp olarak kabul edilmesi istendi.
  - Kaynak dosya `workspace/<proje>/src/hafta01/Merhaba.java`, derlenmiş dosya `bin/hafta01/Merhaba.class` olarak durur. `.class` dosyası not defteriyle açılırsa çoğu okunmaz, ama `Object` (tüm sınıfların ortak üst sınıfı), `println` gibi bazı adlar ve metin seçilebilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
