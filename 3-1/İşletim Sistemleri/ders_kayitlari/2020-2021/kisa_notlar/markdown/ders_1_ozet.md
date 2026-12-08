# Ders 1 Çalışma Özeti: İşletim Sistemine Giriş: Tanım, Hedefler ve Bilgisayar Sisteminin Dört Bileşeni

## Genel Konular

- Dersin kaynakları ve konu haritası
  - Ana çatı Silberschatz, Galvin ve Gagne'nin "Operating System Concepts" kitabının (9. baskı) bölümleridir; yeri geldiğinde Tanenbaum ve Stallings kitaplarına da başvurulur (ekrandan, 00:40:00).
  - Birinci bölümün (Chapter 1: Introduction) başlıkları: işletim sistemlerinin ne yaptığı, bilgisayar sistemi organizasyonu ve mimarisi, işletim sistemi yapısı ve işlemleri, süreç yönetimi, bellek yönetimi, depolama yönetimi, koruma ve güvenlik, çekirdek veri yapıları, hesaplama ortamları, açık kaynak işletim sistemleri.
  - Örnekler Linux üzerinden yapılır.
- İşletim sistemlerinin bugünkü yeri
  - Konu bilgisayar bilimlerinde uzun zamandır oturmuş bir alandır, ama işletim sistemi masaüstü ve dizüstünden set-top box'a, telefona, tablete ve beyaz eşyaya kadar işlemci olan her yerde vardır.
  - Bilgisayar sistemine "can veren", donanımı istediğimiz işler için kullanmamızı sağlayan katmandır.
- İşletim sisteminin temelleri: veri yapıları ve algoritmalar
  - Yönetilecek çok sayıda kaynak ve veri vardır; bunlar uygun veri yapılarında tutulur, üzerlerinde algoritmalar çalıştırılır.
  - Çekirdek veri yapıları dersin neredeyse tamamında konuşulacak bir konudur.
- İşletim sistemi nedir? (ekrandan, 00:45:00)
  - Tanım: bilgisayarın kullanıcısı ile bilgisayar donanımı arasında aracılık yapan programdır ("A program that acts as an intermediary between a user of a computer and the computer hardware").
  - İşletim sistemi de bir programdır: donanım seviyesinde (firmware, gömülü) ya da uygulama seviyesinde (sistem uygulaması) yazılmış olabilir.
  - İşletim sistemi bir kaynak yöneticisidir: işlemci, bellek, ikincil depolama (disk, CD, USB) gibi kaynakları yönetir.
- İşletim sisteminin hedefleri (ekrandan, 00:45:00)
  - Kullanıcı programlarını çalıştırmak ve kullanıcı problemlerinin çözümünü kolaylaştırmak.
  - Bilgisayar sistemini kullanımı rahat hale getirmek.
  - Bilgisayar donanımını verimli kullanmak.
- Bilgisayar sisteminin dört bileşeni (ekrandan, 00:55:00)
  - Donanım: işlemci, bellek ve çevre birimleri (disk, ağ kartı, ekran, klavye, fare, dokunmatik ekran).
  - İşletim sistemi: donanımın farklı uygulamalar ve kullanıcılar arasında kullanımını kontrol eder ve koordine eder.
  - Sistem ve uygulama programları: derleyici, assembler, metin editörü, veritabanı sistemi, web tarayıcı, oyun, video konferans sistemi.
  - Kullanıcılar: insanlar, ama giderek daha çok makineler ve diğer bilgisayarlar.
- İşletim sistemi ne yapar? Bakış açısına bağlıdır
  - Kullanıcı rahatlık, kolay kullanım ve iyi performans ister; kaynakların nasıl kullanıldığı onu ilgilendirmez.
  - Paylaşılan sistem (mainframe, minicomputer, sunucu) bütün kullanıcıları aynı anda memnun etmek için donanımı aralarında düzgün paylaştırmalıdır.
  - İş istasyonu gibi kullanıcıya ayrılmış sistemler ve mobil cihazlar farklı ölçütlere göre davranır; mobilde performansın yanında pil ömrü öne çıkar.
  - Ortak tanım: işletim sistemi bir kaynak yöneticisi ve kaynak kullanımında çıkan çatışmaların çözümleyicisidir.

## Hocanın Özellikle Vurguladığı Kısımlar

- İşletim sistemi kullanıcı ile donanım arasındaki ara yüzdür
  - Hoca bu tanımın hiç unutulmaması gerektiğini söyledi.
- İşletim sistemi bir kaynak yöneticisidir
  - Bütün bakış açıları için geçerli olan tanım budur; buna kaynak çatışmalarının çözümü de eklenir.
- Veri yapıları ve algoritmalar işletim sisteminin iki temelidir
  - Daha önceki derslerde "neden gerekli" diye düşünülen veri yapıları ve algoritmaların işletim sistemlerinde gerçekten kullanıldığı görülecektir.
- Bilgisayar mühendisi arka planda ne olduğunu bilmelidir
  - Tasarım, onu çalıştıracak yapıyla uyumlu yapılırsa performans artar.
- Diğer derslerle bağlantı
  - Dosya yönetimi için depolama yönetimi, bilişim sistemleri güvenliği için koruma ve güvenlik konularının bilinmesi gerekir.

## Kısa Tekrar Notları

- İşletim sistemi: kullanıcı ile donanım arasında aracı programdır.
- Hedefler: programları çalıştırmak ve problem çözümünü kolaylaştırmak, rahat kullanım, donanımı verimli kullanmak.
- İkincil depolamadaki program çalışmak için belleğe getirilmelidir; işlemci komutları bellekten okur.
- İşletim sistemi olmasaydı tek satırlık "hello world" bile arka planda yüzlerce ya da binlerce satır gerektirebilirdi.
- Katalizör benzetmesi: iyi işletim sistemi kaynakları az kullanır, kalanını kullanıcı programlarına bırakır.
- Dört bileşen: donanım, işletim sistemi, sistem ve uygulama programları, kullanıcılar.
- Meyve çekirdeği benzetmesi: donanımı saran temel kısım "çekirdek" (kernel) adını buradan alır.
- Tek kullanıcıdan çok kullanıcıya, kişisel bilgisayarla yeniden tek kullanıcıya, bugün yine çok kullanıcıya dönülmüştür.
- Bakış açısı: kullanıcı rahatlık ve performans ister; paylaşılan sistem adil paylaşım ister; mobil cihaz pil ömrü ister.
- Windows Registry anahtar-değer biçiminde, üzerinde arama, ekleme, güncelleme ve silme yapılabilen basitleştirilmiş bir veritabanıdır.

## Detaylı Açıklamalar

- **İşletim sistemi neden gerekli?** Bilgisayar sistemi kullanmamızın amacı kendi işlerimizi daha hızlı ve verimli gördürmektir. İşletim sistemi bu süreçte aracıdır: donanım ayrıntılarını bilmeden donanımı en verimli şekilde kullanmamızı sağlar. Yeni bir dil öğrenirken yazılan "hello world" programında ekrana yazının istenen yerde çıkması için donanımın programlanması, yönetilmesi ve verinin ekrandaki ilgili yere aktarılması gerekir. Bunların hepsini işletim sistemi sağlar.
- **Kaynak yöneticisi olarak işletim sistemi:** İşlemci en temel kaynaktır, ama tek başına yetmez. Program ve verinin tutulacağı bellek gerekir. Disk, CD ya da USB gibi ikincil depolamada duran bir program orada çalıştırılamaz; işletim sistemi onu belleğe getirir, işlemci de o programın komutlarını bellekten çalıştırır ve komutlar ihtiyaç duydukları veriye erişir.
- **Rahat kullanım:** Önce yalnız alfanümerik ekranlar vardı; sonra grafik ekranlar, onları kullanmak için fare, ardından dokunmatik ekranlar geldi. Donanımın ilerlemesi tek başına yetmez, kolay kullanılır hale getirilmesi gerekir.
- **Verimlilik ve katalizör benzetmesi:** Katalizör reaksiyonu başlatır ve reaksiyon sonunda miktarı başlangıçtakine ne kadar yakınsa o kadar iyidir. İşletim sistemi de bir program olduğu için işlemci, bellek ve disk kullanır. Bunları ne kadar az kullanırsa kullanıcı programlarına o kadar çok kaynak kalır; işletim sisteminin çalıştığı "anlaşılmamalıdır".
- **Dört bileşenin katmanlı yapısı (ekrandan, 00:55:00):** Şekilde en altta bilgisayar donanımı, onu saran işletim sistemi, onun üstünde sistem ve uygulama programları (compiler, assembler, text editor, ..., database system) ve en üstte bu programları kullanan user 1, user 2, ..., user n vardır. Meyvenin ortasındaki çekirdek nasıl dış katmanlarla sarılıysa donanım da işletim sistemiyle sarılır; bu yüzden işletim sisteminin temel kısmına çekirdek (kernel) denir.
- **Kullanıcı kavramının genişlemesi:** Yakın zamana kadar kullanıcı denince yalnız insan düşünülürdü. Bugün makineler arası iletişim, nesnelerin interneti ve kablosuz algılayıcı ağlarında algılayıcılar ve eyleyiciler insan olmadan ham veriyi ya da ondan elde edilen sonuçları taşır; geri besleme ile karar verilir ve iş yapılır. Yani işletim sistemleri ve üzerindeki uygulamalar birbirleriyle konuşur.
- **Bakış açısına göre işletim sistemi:** Kullanıcı açısından kolay, kesintisiz ve hızlı çalışma beklenir. Paylaşılan bir sunucu kendisine bağlanan herkesi memnun etmek için donanım performansını kullanıcılar arasında düzgün paylaştırmalıdır. Bugünkü dizüstü ve masaüstü bilgisayarlar bile iş istasyonu düzeyinde güce sahiptir. Mobil cihazlarda iş hızlı yapılmalı, ama pil uzun süre dayanmalıdır. Sonuçta her durumda geçerli tanım: işletim sistemi kaynak yöneticisi ve kaynak çatışmalarının çözümleyicisidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
