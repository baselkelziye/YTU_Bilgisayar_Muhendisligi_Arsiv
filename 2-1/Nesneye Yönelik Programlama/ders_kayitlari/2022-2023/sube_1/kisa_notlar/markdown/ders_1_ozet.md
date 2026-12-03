# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin kapsamı
  - Ders, nesneye yönelik programlamayı Java programlama dili üzerinden anlatır. Tasarım dili olarak UML kullanılır.
  - Slayttaki konu listesi (ekrandan, 00:30:00): Java diline genel bakış; nesneler ve sınıflar; UML sınıf şemaları; nesne durumu, davranışı ve metotlar; ilkel tipler ve sarmalayıcılar (wrapper), metot parametrelerinin incelikleri (call-by-value-of-references); nesne ve sınıf işbirlikleri ve ilişkileri; UML etkileşim (sıralama) diyagramları; kalıtım ve soyut sınıflar; arayüzler ve çoklu kalıtım; çok biçimlilik, metot ezme (overriding) ve aşırı yükleme (overloading); enum sınıfları; temel veri yapılarıyla (List ve Map) generic sınıflara giriş; istisna yönetimi; tip dönüştürme; dosya ve akışlarla çalışma (serileştirme); iç sınıflar; çoklu iş parçacığına (multithreading) giriş.
  - Listenin ilk bölümü (enum sınıflarına kadar) dersin ilk yarısını, ikinci bölümü (generic sınıflardan multithreading'e kadar) ikinci yarısını oluşturur.
  - Her nesnenin bir durumu (state) ve davranışı (behavior) vardır; davranış metotlarla gerçeklenir. Nesneler sınıflardan oluşturulur.
- Kaynaklar (ekrandan, 00:15:00)
  - Java için: Deitel & Deitel, "Java How to Program" (7. baskı ya da yenisi, "early objects" sürümü); Horstmann & Cornell, "Core Java 2" Cilt I ve II (7. baskı ya da yenisi).
  - UML için: Martin Fowler, "UML Distilled", 3. baskı (2003).
- Java çalışma ortamı sürümleri (ekrandan, 00:35:00)
  - Standard Edition (JSE): mobil cihazlar dışındaki her tür uygulama için. Derste gereken kütüphanelerin hepsi JSE'de vardır.
  - Micro Edition (JME): mobil cihazlar ve akıllı telefonlar için; JSE kütüphanelerinin bir alt kümesini içerir.
  - Enterprise Edition (JEE): JSE ile bir uygulama sunucusunu (App. server) içerir. Sunucu, JSE ile yazılmış uygulamalara çok katmanlı uygulamalar ve web servisleri için gereken hizmetleri (örneğin transaction desteği) verir. Temel sunucu "Sun Java System Application Server"dır; IBM WebSphere, BEA WebLogic, Apache Tomcat gibi uyumlu alternatifler vardır.
- Java kodunun derlenmesi ve çalıştırılması
  - Kaynak kod `.java` uzantılı dosyaya yazılır. Derleyici (`javac.exe`) bunu ara dosyaya, yani `.class` uzantılı derlenmiş koda dönüştürür.
  - Yorumlayıcı (`java.exe`, Java Sanal Makinesi, JVM) `.class` dosyasını alır ve işlemcide (CPU) çalışabilecek koda dönüştürür.
  - Kod bir IDE ile ya da komut satırında önce `javac`, sonra `java` komutuyla derlenip çalıştırılabilir.
- Java sürüm adlandırması (ekrandan, 00:40:00)
  - Eski (geliştirici) ve yeni (ürün) adlandırma: 1.2 "Java 2 Platform"; 1.3 "J2SE3"; 1.4, 1.5 "J2SE4, J2SE5"; 1.6 (Sun) "Java SE6"; 1.7 (Oracle) "Java SE7"; 1.8 "Java SE8" (LTS); 1.9-1.10 ve 1.12-1.14 kısa ömürlü sürümler (yaklaşık 6 ay, desteği bitti); 1.11 "Java SE11" (LTS); 1.15 "Java SE15".
  - Her yeni sürümde kütüphaneler eklenir ya da aynı işi daha az kodla yazmak için sözdizimi kolaylaştırılır.
- Geliştirme araçları
  - IDE'ler (Eclipse, NetBeans, IntelliJ) sınıf ve metot adlarını hatırlatır, kodu yönetmeyi, derlemeyi ve çalıştırmayı kolaylaştırır. Hoca Eclipse'i önerdi; bir IDE indirilirken Java çalışma ortamı da genelde birlikte kurulur.
  - Düz bir metin editöründe yazıp komut satırında derlemek de mümkündür.
  - UML diyagramları çizmek için Violet UML aracı önerildi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kodları kendiniz yazıp çalıştırın
  - Her derste farklı kavramlar ve kod parçaları gösterilir. Ders sonrasında bu kodları kendiniz yazmanız ya da verilen örnek projeleri bir IDE'ye aktarıp çalıştırmanız beklenir.
- Kavramları başka dillerde de deneyin
  - Sınavlarda Java'dan sorumlusunuz, ama gösterilen her kavramın C# ya da Python karşılığını bulup denemek, nesneye yönelik programlamayı başka dillerle de öğrenmeyi sağlar.
- Derse hazırlanarak gelin
  - Konuyu öğrenmenin en iyi yolu, dersten önce çalışıp soruları hazırlamak ve soruları ders sırasında sormaktır.

## Kısa Tekrar Notları

- Ders: Java ile nesneye yönelik programlama; tasarım için UML.
- Nesne = durum + davranış; davranış metotlarla gerçeklenir; nesneler sınıflardan oluşturulur.
- JSE: genel uygulamalar; JME: mobil, JSE'nin alt kümesi; JEE: JSE + uygulama sunucusu.
- `.java` → `javac` → `.class` → `java` (JVM) → CPU'da çalışan kod.
- LTS sürümler: Java SE8, Java SE11 (slayta göre).
- IDE: Eclipse (önerilen), NetBeans, IntelliJ. UML aracı: Violet UML.

## Detaylı Açıklamalar

- Dersin yaklaşımı
  - Programlama nesneler üzerinden yapılır. Önce Java'nın genel yapısı, sonra sınıf-nesne farkı, nesnenin durumu, davranışı ve metotları, ilkel ve sarmalayıcı veri tipleri anlatılır. Ardından nesneler arası ilişkiler ve bunların UML ile tasarımı, UML etkileşim diyagramları, kalıtım, arayüz, çok biçimlilik, metot ezme ve aşırı yükleme, enum sınıfları gelir. İkinci yarıda Java kütüphaneleriyle veri yapıları (dizi, liste, map), istisna yönetimi (programın ürettiği hataların ele alınması), tip dönüştürme, dosya sistemindeki dosyalarla çalışma, iç sınıflar ve multithreading işlenir.
- Derleme ve yorumlama
  - Hoca Java'yı yorumlanan dil olarak tanıttı. Yorumlanan dillerde kaynak kodu bir derleyici ara dosyaya (derlenmiş kod) çevirir; dile ait bir yorumlayıcı da bu ara dosyayı girdi olarak alıp CPU'da çalışabilen koda dönüştürür. Java'da ara dosya `.class`, derleyici `javac.exe`, yorumlayıcı `java.exe`'dir; Java bu yorumlayıcıya Java Sanal Makinesi der.
  - Ders sonrası not: altyazıda yorumlayıcı da "javac.exe" diye geçiyor; slayt bağlamına göre doğrusu `java.exe`'dir (büyük olasılıkla konuşma ya da Whisper hatası).
- Java sürümleri
  - Slayt bir önceki yıldan kalmıştır; hoca 1.15'in son sürüm olmayabileceğini, sonrasında yeni sürümler çıkmış olabileceğini söyledi. Bu sürümler derste kullanılacak kütüphanelerin neredeyse hepsini içerir.
  - Ders sonrası not: ders tarihinde (Mart 2023) son sürüm büyük olasılıkla Java SE 19, son LTS sürüm ise Java SE 17'ydi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
