# Ders 2 Lab Çalışma Özeti: Proteus ile 8086 Lab Ortamına Giriş, 74273, 8255 ve Adres Çözümleme

## Genel Konular

- Lab problemlerinin genel yapısı
  - Her lab sorusu bir metin ve bazen görsellerden oluşan bir problemdir. Beklenen, problemi çözen Assembly kodunu yazmak ve devre bağlantılarını tamamlayarak çalışan bir sistem kurmaktır (ör. "butona bastım, LED yandı" gibi simülasyon adımları).
  - Öğrenciye genelde sıfırdan proje değil, işlemcinin ve adresleme için gerekli bazı elemanların yerleştirildiği hazır bir Proteus şeması verilir; giriş-çıkış elemanları ve çevre birimi bağlantıları öğrenciye bırakılır.
- Proteus 8 Professional ile proje oluşturma
  - New Project, proje adı, varsayılan şablondan şema, "do not create PCB", firmware projesi oluşturma adımları.
  - Firmware adımında aile ve kontrolör olarak 8086, derleyici olarak MASM32 seçilir; MASM genelde varsayılan kurulu gelmez, ayrıca kurulması gerekir.
  - Çalışma alanında iki sekme bulunur: Schematic Capture (sürükle-bırak devre tasarımı) ve Source Code (Assembly kodu).
- 8086'nın Proteus şemasındaki pinleri
  - RESET, READY, INTR, HOLD, HLDA, TEST, NMI, MN/MX, CLK, AD0-AD15, A16-A19, ALE, BHE, DT/R, DEN, RD, WR, M/IO.
  - BHE, ALE, AD0-AD15, RESET ve MN/MX derste soru-cevapla ayrıntılı ele alındı.
- Zaman çoğullama (time multiplexing)
  - AD0-AD15 hatları bazen adres, bazen veri taşır; adres 20 bit, veri 16 bittir ve adresin ilk 16 biti veriyle aynı hatları paylaşır.
  - ALE sinyali, hat üzerinde o anda adres bulunduğunu bildirir.
- Aktif düşük ve aktif yüksek pinler
  - Pin adının üzerinde çizgi ya da pin ucunda yuvarlak (bubble) varsa pin 0 ile aktiftir; yoksa 1 ile aktiftir.
- Proteus'ta bus, terminal ve etiket (label) kullanımı
  - Kalın mavi çizgiler bus'tır (çok bitli adres/veri yolu), ince çizgiler tek bitlik hatlardır.
  - Aynı adı taşıyan iki etiket arka planda birbirine bağlı sayılır; böylece uzun kablolar çekmeden düzenli ve okunabilir şema kurulur.
- 74273: 8 bitlik D tipi, pozitif kenar tetiklemeli flip-flop
  - Clock 0'dan 1'e geçtiği anda D girişlerindeki veri Q çıkışlarına aktarılır.
- 8255 PPI (Programlanabilir Çevre Birimi Arayüzü)
  - Sol tarafta D0-D7 veri hatları, sağ tarafta PA, PB, PC olmak üzere 8'er bitlik üç port vardır; portlar Assembly'de giriş ya da çıkış olarak programlanır.
  - Veri işlemciyle `IN` ve `OUT` komutlarıyla aktarılır.
- 3'e 8 dekoder (74LS137) ve adres çözümleme
  - Çıkışları aktif düşüktür; üç enable girişi uygun beslendiğinde CBA girişine göre tek bir çıkış 0'a çekilir.
  - Dekoder, çevre biriminin yalnızca istenen adreste çalışması için chip select üretir.
- Tam bir lab şemasının blokları
  - 8086, adresi veriden süzen üç adet 74273, adres çözümleme dekoderi, 8255 ve giriş-çıkış elemanları (butonlar, 7 segment gösterge).
- Çift adreslerden başlayan 8255 adres tablosu (F8h örneği) ve BHE-A0 ilişkisi
- Proteus'ta simülasyonu çalıştırma ve adım adım debug

## Hocanın Özellikle Vurguladığı Kısımlar

- AD0-AD15'te adres ve verinin aynı hatlardan geçmesi çok kritiktir
  - 8255'e AD hatlarından veri gönderirken hatta o anda gerçekten veri olduğundan emin olmak gerekir.
  - ALE'den alınan bilgi adres işlerinde doğrudan kullanılamayabilir; ALE 1 durumundan 0'a inerken adresin hatta tamamen yerleşmesi için bir süre geçer, sinyal akış grafiklerine bakılmalıdır.
- Pin üzerindeki çizgi/yuvarlak ayrımı
  - BHE (pin 34) çizgili olduğu için 0 olduğunda bus'ın yüksek baytı etkindir.
  - MN/MX pininde MN çizgisizdir; pin 1 ile beslenince işlemci minimum modda çalışır. Lablarda hep minimum mod kullanılacak, bu bağlantı değiştirilmeyecek.
- RESET pininin toprağa bağlı olması
  - İşlemci resetlenmek istenmedikçe RESET 0'da tutulur.
- Etiketleme
  - Etiketin adı önemli değildir, önemli olan aynı adın diğer uçta da birebir kullanılmasıdır.
- Proteus'un işlemci özelliklerindeki "Program File" yolu
  - Paylaşılan ya da yeniden kurulan projelerde bu yol hatalı olabilir; çalışan bir projeden alınan yolla güncellenmelidir.
- Proteus'ta kablo çizdikten sonra Escape tuşu kalemi her zaman bırakmaz; sol araç çubuğundaki seçim imlecine tıklamak gerekir.
- Adres çözümlemede dikkat: F8h'den sonra gelen çift adres FAh'dır, F0h değildir (onaltılık sayılır).

## Kısa Tekrar Notları

- Lab işi = Assembly kodu + devre bağlantısı + istenen simülasyon adımlarının çalıştığını göstermek.
- Proteus projesi: firmware projesi, aile/kontrolör 8086, derleyici MASM32.
- 8086: adres 20 bit, veri 16 bit; AD0-AD15 zaman çoğullamalı, A16-A19 ayrı.
- ALE = Address Latch Enable; hatta adres olduğunu gösterir.
- BHE = Bus High Enable; aktif düşük, pin 34.
- Çizgi ya da bubble = aktif düşük.
- MN/MX = 1 → minimum mod; RESET toprakta → reset yok.
- Kalın mavi = bus; aynı ada sahip etiketler bağlıdır.
- 74273: oktal D tipi, pozitif kenar tetiklemeli flip-flop; CLK pin 11, MR pin 1 (aktif düşük).
- Üç adet 74273, AD hattından yalnız adresi geçirip A0-A19 adres yolunu oluşturur.
- 8255: D0-D7 veri, PA/PB/PC portları, RD, WR, A0, A1, RESET, CS.
- 74LS137: girişler A, B, C (C en anlamlı bit); enable E1 aktif yüksek, E2 ve LE aktif düşük; çıkışlar Y0-Y7 aktif düşük.
- F8h, yalnız çift adres: F8h, FAh, FCh, FEh; A0 hep 0, A2-A1 8255 register seçimi, A7-A3 = 11111 dekoder için.
- BHE = 1, A0 = 0 → çift adresteki bayt, D0-D7.

## Detaylı Açıklamalar

- **Lab ortamı ve problem türü.** Eskiden işlemcinin, keypad'in ve çevre birimlerinin bulunduğu fiziksel bir deney kutusu kullanılırken artık Proteus simülasyon ortamında işlemci ve çevre birimleri sürükle-bırak ile yerleştirilip birbirine bağlanır, kod da ortamın içinde yazılıp çalıştırılır. Örnek bir lab problemi şöyle tarif edildi: keypad'den girilen tek basamaklı sayıların toplamını 7 segment göstergede gösteren, taşma olduğunda göstergenin orta segmentini yakan Assembly kodunu yazıp devre bağlantılarını gerçekleyiniz. <!-- BELİRSİZ: altyazıda "single led" geçiyor; büyük olasılıkla 7 segment gösterge kastedildi. --> Konu akışı 8255 ile temel giriş-çıkış, 8255 ile handshake, USART (haberleşme), sayaçlar ve kesmeler (interrupt) olarak verildi.

- **Proteus'ta proje oluşturma.** Program açılınca New Project seçilir, proje adı verilir (ör. lab_0). Şema adımında varsayılan şablon bırakılır, PCB adımında "do not create PCB" seçilir. Firmware adımında "create firmware project" işaretlenir, aile ve kontrolör olarak 8086, derleyici olarak MASM32 seçilir. Derleyici listesinde başka IDE'lere ait derleyiciler de görünür; bazıları kurulu gelir, MASM genelde gelmez ve listeden kurulması gerekir. Finish ile proje açılır. 8086 ailesi seçildiği için şemaya işlemci (U1) kendiliğinden konur. (ekrandan, 00:20:00)

- **8086'nın varsayılan bağlantıları.** Ekrandaki şemada RESET (pin 21) toprağa, READY (pin 22) ve MN/MX (pin 33) ise lojik 1 kaynağına (üçgen sembol) bağlıdır. (ekrandan, 00:25:00) RESET işlemciyi başlangıç durumuna döndüren bir pindir; resetlemek gerekmedikçe 0'da tutulur. READY'nin 1 olması işlemcinin çalışabilir durumda olduğunu gösterir. MN/MX'te MN çizgisiz, MX çizgilidir; pin 1 ile beslendiğinde minimum mod seçilir. Minimum mod, ek buffer ya da bellek elemanına ihtiyaç duymadan sınırlı özelliklerle çalışmak demektir. Pin toprağa çekilirse maksimum mod olur. İşlemcinin özelliklerinde program dosyası yolu ve clock frekansı ayarlanabilir.

- **BHE ve bayt seçimi.** 16 bitlik veri yolu ortadan ikiye ayrılır: D0-D7 en az anlamlı bayt, D8-D15 en anlamlı bayttır. BHE (Bus High Enable), o anda yolun yüksek baytının etkin olup olmadığını bildirir. Üzerinde çizgi olduğu için pin 34 = 0 olduğunda yüksek bayt etkindir.

- **ALE ve zaman çoğullama.** Şemada AD[0..15] kalın mavi bir bus olarak görünür; bu, 16 bitlik bir yoldur. 8086 tasarımcıları entegreye 16 ek bacak koymak yerine adresin ilk 16 bitini ve veriyi aynı hatlara koymuştur. Bu yüzden hat bazen adres, bazen veri taşır; buna zaman çoğullama denir. ALE (Address Latch Enable) çizgisizdir, yani 1 ile aktiftir: ALE 1 iken hatta adres bilgisi vardır. ALE 1'den 0'a inerken adres hatta tamamen yerleşmiş olur; arada geçen süre tasarımda dikkate alınmalıdır.

- **Bus, terminal ve etiket.** Bir bus'ın ucu boş bırakılırsa bağlantı oluşmaz. Sağ tık, Place, Terminal ile bus terminali konur, bus'a bağlanır ve sağ tık, Edit Properties ile pinle aynı adda bir etiket verilir (ör. `AD[0..15]`). (ekrandan, 00:30:00) Aynı adda bir etiket başka bir yerde yeniden yaratıldığında iki uç arka planda bağlanmış olur. Tek bitlik hatlar da aynı yolla etiketlenir: hatta sağ tık, Place Label ile ad verilir (ör. AD0, AD1, ...). Terminal türleri arasında DEFAULT, INPUT, OUTPUT, BIDIR, POWER, GROUND ve BUS bulunur. (ekrandan, 01:00:00)

- **74273.** Kütüphaneden (P, Pick Devices) anahtar kelimeyle aranır. Açıklaması "octal D-type positive edge triggered flip-flop"tur: 8 bitlik, D tipi, clock'un 0'dan 1'e geçtiği kenarda tetiklenen flip-flop. D0-D7 girişleri 3, 4, 7, 8, 13, 14, 17, 18 numaralı pinlerde, Q0-Q7 çıkışları 2, 5, 6, 9, 12, 15, 16, 19 numaralı pinlerdedir; CLK pin 11, MR (aktif düşük reset) pin 1'dir. (ekrandan, 00:35:00) Clock'un yükselen kenarında girişte bekleyen veri çıkışa geçer.

- **8255.** Mikroişlemciyle giriş-çıkış elemanları arasında düzgün bir arayüz sağlayan, en çok kullanılan arayüz entegresidir. Ekrandaki bağlantıda AD0-AD7 (bus `AD[0..7]`) D0-D7'ye; RD pin 5'e, WR pin 36'ya bağlıdır; adres hattı A1, 8255'in A0 girişine (pin 9), adres hattı A2 ise A1 girişine (pin 8) bağlıdır; RESET (pin 35) toprağa, CS (pin 6) `CS8255` etiketine bağlıdır. Sağda PA0-PA7, PB0-PB7, PC0-PC7 portları vardır. (ekrandan, 00:40:00) Portlar Assembly'de giriş ya da çıkış olarak programlanır; butondan gelen veri porttan okunur, LED'lere veri porta yazılır.

- **74LS137 dekoder.** Kütüphanede "3-Line to 8-Line Decoders/Demultiplexers With Address Latches" olarak geçer. Girişler A (pin 1), B (pin 2), C (pin 3); enable girişleri E1 (pin 6, aktif yüksek), E2 (pin 5, aktif düşük), LE (pin 4, aktif düşük); çıkışlar Y0-Y7 (pin 15'ten 7'ye) aktif düşüktür. (ekrandan, 00:45:00) Entegre E1 = 1, E2 = 0, LE = 0 iken çalışır. Bu durumda CBA girişindeki sayıya karşılık gelen tek çıkış 0'a çekilir, diğerleri 1 kalır; örneğin CBA = 000 olduğunda Y0 low olur. Bu davranış adres çözümleme için çok uygundur.

- **Tam lab şeması.** Örnek şema beş bloktan oluşur: 8086 (RD, WR, M/IO, NMI terminalleriyle), adresi veriden ayıran üç adet 74273 (U6: AD0-AD7 → A0-A7, U7: AD8-AD15 → A8-A15, U10: AD16-AD19 → A16-A19, çıkışları `ADR[0..19]` bus'ına), adres çözümleme dekoderi 74LS137, 8255A ve sağda butonlar ile 7 segment gösterge. (ekrandan, 00:50:00) 74273'lerin işi bir filtre gibi AD hattından yalnız adresin geçmesini sağlamaktır; bunun için clock girişleri ALE ile ilişkili biçimde beslenmelidir. Süzülen adreslerden de istenen adres dekoderle seçilir ve 8255'in chip select'i etkin olur.

- **F8h örneği.** "Başlangıç G/Ç adresi F8h olan, yalnız çift adresleri kullanan bir 8255 bağlayın." 8255'in dört adresi (üç port ve kontrol) ardışık çift adreslerdir: F8h, FAh, FCh, FEh. İkilik karşılıklarında A0 hep 0'dır, A2-A1 register seçimi olarak 8255'e gider, A7-A3 = 11111 ise dekoderin girişlerine ve enable'larına (gerekirse AND/OR gibi kapılarla) bağlanarak yalnız bu adreslerde chip select üretilir. BHE-A0 tablosuna göre BHE = 1, A0 = 0 iken çift adresteki bayt D0-D7 üzerinden aktarılır; 8 bitlik çevre birimi bu yüzden çift adreslere ve D0-D7'ye bağlanır. (ekrandan, 00:55:00)

- **Simülasyon ve debug.** Kod Source Code sekmesine yazılır, tasarım bitince sol alttaki oynat (Run Simulation) düğmesiyle çalıştırılır. Debug menüsünden simülasyon adım adım yürütülebilir (Step Over, Step Into vb.); bu sırada registerlara yazılan değerler ikilik olarak görülür, böylece örneğin AX'e yazılan değerin gerçekten yazılıp yazılmadığı kontrol edilir. (ekrandan, 01:00:00)

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
