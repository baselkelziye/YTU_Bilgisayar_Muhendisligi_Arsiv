# Ders 10 Çalışma Özeti

## Genel Konular

- Tek çevrimli bilgisayarın hatırlatılması (ekrandan, 00:10:00)
  - Kaynak kitap: Mano ve Kime, "Logic and Computer Design Fundamentals". Bu derste 9. bölümün son şekli (tek çevrimli bilgisayar, Şekil 9-15) kısaca tekrar edilir, ardından giriş-çıkış birimleri ve haberleşme konusuna geçilir.
  - Assembler, assembly kodunu 16 bitlik komuta çevirir; komut çözücü (instruction decoder) bu komuttan kontrol işaretlerini (DA, BA, AA, MB, FS, MD, RW, MW, PL, JB, BC) üretir. Bu işaretler ALU'nun ne yapacağını, hangi MUX'un hangi girişi seçeceğini ve PC'nin artırılacağını mı yoksa yeni bir değer mi alacağını belirler.
  - Şemadaki gri bölge (veri yolu: yazmaç dosyası, fonksiyon birimi, MUX'lar) mikro işlemciye karşılık gelir. Tek başına çalışamaz; veri belleği (RAM, disk) ve giriş-çıkış birimleri adres çıkışı (Address out) ve veri çıkışı (Data out) hatları üzerinden bağlanır.
- Mikro işlemci ve mikro denetleyici farkı
  - Mikro işlemci yalnız veri yolu yapısını (CPU çekirdeğini) içerir; bellek ve diğer birimler anakart üzerinde ayrıdır. Performans gerektiren işlerde (bilgisayar) kullanılır.
  - Mikro denetleyici tek bir yonga içinde CPU çekirdeğiyle birlikte belleği ve giriş-çıkış birimlerini de barındırır. Gömülü sistemlerde (robot süpürge, akıllı saat) kullanılır.
- Giriş-çıkış birimlerinin önemi
  - Gömülü bir sistem (robot süpürge, sürücüsüz araç) çevresini sensörlerle (lazer mesafe ölçümü, temas butonları, kamera, lidar) algılar; bu yüzden giriş-çıkış birimleriyle doğru haberleşme gerekir.
- Klavye: tarama mantığı (ekrandan, 00:20:00)
  - Klavyenin içinde bir mikro denetleyici, bir 3'e 8 dekoder ve 16 girişli bir MUX vardır. Mikro denetleyiciden 3 bit dekodere (8 satır), 4 bit MUX'a (16 sütun) gider.
  - Dekoderin bir satırı lojik 1 ile enerjilendirilir, MUX ile sütunlar sırayla okunur. Bir tuşa basılmışsa satır ile sütun kısa devre olur ve 1, MUX üzerinden mikro denetleyiciye ulaşır. Mikro denetleyici (satır, sütun) çiftinin hangi karaktere karşılık geldiğini kendi tablosundan bilir.
  - Tam bir tarama $8 \times 16 = 128$ kontrol gerektirir. Tarama sürekli tekrarlanır; basılı tutulan tuş her taramada yeniden gönderilir.
  - Satırı seçip sütunları sırayla kontrol etmeye "sürme" (drive) denir.
  - Bu işi ayrı bir mikro denetleyici yapar, çünkü CPU'nun sürekli tuş taramakla uğraşması onun asıl işlerini aksatır.
- Sabit disk (ekrandan, 00:30:00)
  - Elektromekanik bir saklama birimidir. Manyetik disk dıştan içe halkalara (track) ve sektörlere ayrılır; okuma-yazma kafası bu halkalar arasında gezinerek elektromanyetik alanla bitleri okur ya da değiştirir.
  - Kafayı süren bir elektronik kart vardır: dışarıdan adres, okuma/yazma isteği ve veri alır. SSD'ye göre yavaştır ama kapasitesine göre ucuzdur.
- Ekranlar (ekrandan, 00:35:00)
  - Dokunmatik ekran hem giriş hem çıkış birimidir.
  - CRT (katot ışınlı tüp) monitörde arkadaki elektron tabancasından çıkan elektronlar saptırma plakalarıyla yönlendirilir, ekran tarama mantığıyla taranır (sürülür). Renkler kırmızı, yeşil, mavi ile oluşturulur.
  - LCD'de arka ışık (backlight) dikey ve yatay polarizörlerden geçirilerek her pikselin rengi ayarlanır. Arka ışık floresan ya da LED olabilir; LED arka ışık daha parlak ve kaliteli görüntü verir.
- Arayüz (interface) ve ortak hatlar (ekrandan, 00:40:00)
  - Bütün giriş-çıkış birimleri CPU'nun veri hattı (data bus), adres hattı (address bus) ve kontrol hattına doğrudan değil, aradaki bir arayüz modülü üzerinden bağlanır. Arayüz yazılım değil, donanımsal bir birimdir (örn. anakarttaki USB arayüz entegresi).
  - Arayüz, birimden gelen bilgiyi saklar ve CPU uygun olduğunda aktarır; arayüz olmasaydı bilgi birimin üzerinde kalır, yeni bilgi gelince kaybolurdu.
  - Her arayüzün bir adresi vardır. CPU adres hattına bir adres çıkar; yalnız o adresle eşleşen arayüz yanıt verir. Okuma/yazma bilgisi kontrol hattından gelir.
  - Slayttaki şemada klavye arayüzü arasındaki ok çift yönlü çizilmiştir; hoca bunun tek yönlü olması gerektiğini söyledi (klavye giriş birimidir).
- Arayüzün iç yapısı (ekrandan, 00:45:00 – 00:50:00)
  - CPU tarafı: çift yönlü veri hattı (bus buffers üzerinden), CS (chip select), RS1, RS0 (register select), RD (I/O read), WR (I/O write). Birim tarafı: Port A, Port B, kontrol ve durum yazmaçları.
  - Port A ve Port B: dış dünyaya veri sağlayan, giriş ya da çıkış olarak programlanabilen (örn. 8 bitlik) yazmaçlar.
  - Kontrol yazmacı: portların giriş mi çıkış mı olacağını belirler; port kullanılmadan önce mutlaka yapılandırılır.
  - Durum yazmacı: birimin durumunu (örn. tuşa basıldı mı) bayrak gibi tutar.
  - Yazmaç seçim tablosu: CS = 0 ise veri hattı yüksek empedanstadır. CS = 1 iken RS1 RS0 = 00 Port A, 01 Port B, 10 kontrol yazmacı, 11 durum yazmacı.
  - Okuma/yazma iki ayrı uçla (RD, WR) ya da tek bir R/W ucuyla verilebilir.
- Adres çözümleme (ekrandan, 00:50:00; 01:05:00)
  - 8 bitlik adres hattında en düşük 2 bit RS1 ve RS0'a gider, kalan 6 bit (A7–A2) adres çözücüye girer ve CS'yi üretir.
  - Örnek: adresi 22H olan arayüz için CS = $\overline{A_7}\,\overline{A_6}\,A_5\,\overline{A_4}\,\overline{A_3}\,\overline{A_2}$ (AND kapısı).
  - Çözücü 3 enable girişli bir 3'e 8 dekoderle de kurulabilir (iki arayüz örneği, Örnek Sorular).
- CPU ile arayüz arasında paralel aktarım (ekrandan, 01:25:00 – 01:30:00)
  - Strobe ile aktarım: hedef başlatmalı (destination-initiated) ve kaynak başlatmalı (source-initiated).
  - El sıkışma (handshaking) ile aktarım: request/reply işaretleriyle hedef ve kaynak başlatmalı türler.
- Paralel ve seri haberleşme (ekrandan, 01:35:00 – 01:40:00)
  - Paralel: her bit ayrı bir hattan aynı anda gider (örn. 32 hatlı veri hattı).
  - Seri: bitler tek hat üzerinden sırayla gider. Karşılıklı haberleşme için iki hat (TX ve RX) gerekir.
  - Asenkron seri haberleşmede başlangıç biti, karakter bitleri (önce LSB) ve dur bitleri vardır; iki taraf hız, paket boyu ve başlangıç/bitiş koşulları üzerinde önceden anlaşır.
  - Saat (clock) hattı paylaşılırsa senkron haberleşme olur; klavye arayüze senkron seri haberleşmeyle bağlıdır.
- USB hub
  - Bir porttan yaklaşık 128 cihaza kadar çoğullama yapılabilir; her cihaza ayrı adres verilir. Çok yüksek veri hızlı cihazlar (iki yüksek hızlı kamera) aynı hub'da USB hız sınırını aşabilir.
- Yoklama (polling) ile veri okuma (ekrandan, 01:45:00)
  - Akış: durum yazmacını oku, bayrak bitini kontrol et; 0 ise başa dön, 1 ise veri yazmacını oku, veriyi belleğe aktar; işlem bitmediyse tekrarla.
  - CPU sürekli sorgu yaptığı için verimsizdir; daha verimli yol kesme (interrupt) tabanlı aktarımdır.
- Kesmeye giriş (ekrandan, 01:50:00)
  - Kesme istekleri farklı kaynaklardan CPU'nun girişine gelir; CPU her komutun bitiminde ve kesme izni (enable interrupt) biti 1 ise kesmeyi kabul eder, kabul işareti gönderir ve en öncelikli kaynağın kesme vektör adresi CPU'ya iletilir. Konu bu derste tamamlanmadı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Port kullanılmadan önce kontrol yazmacı yapılandırılmalıdır
  - Port A'ya 55H yazmak LED'leri sırayla yakar, ama bundan önce portun çıkış olduğu kontrol yazmacına yazılmalıdır; hoca bu kısmı "çok kilit" olarak niteledi.
- Adresin bölünmesi
  - 8 bitlik adreste son iki bit yazmaç seçimi (RS1, RS0), kalan altı bit chip select içindir; hoca bunu "çok önemli bir kısım" olarak vurguladı.
- Senkron ve asenkron haberleşme farkı
  - Saat paylaşılmazsa veri küçük paketlerle, başlangıç/dur bitleriyle, temkinli gönderilir; saat paylaşılırsa daha uzun paketlerle daha hızlı gönderilebilir. Hoca bunun altını özellikle çizdi.
- CPU ile arayüz arasındaki haberleşme asenkron olmak zorundadır, çünkü CPU'nun tek işi arayüzlerle haberleşmek değildir.
- Strobe yöntemlerinin dezavantajları
  - Hedef başlatmalı aktarımda hedef, kaynaktaki verinin güncel olup olmadığını bilemez; kaynak başlatmalı aktarımda kaynak, hedefin veriyi alıp almadığını bilemez. El sıkışma bu sorunu karşılıklı işaretleşmeyle çözer.

## Kısa Tekrar Notları

- Mikro işlemci: yalnız CPU çekirdeği. Mikro denetleyici: çekirdek + bellek + giriş-çıkış tek yongada.
- Klavye: 3 bit dekoder (8 satır) × 4 bit MUX (16 sütun), tam tarama 128 kontrol.
- Disk: track ve sektör, manyetik kafa; CRT: elektron tabancası + saptırma; LCD: arka ışık + polarizörler.
- CPU ↔ arayüz ↔ birim. Arayüz donanımsaldır, adresi vardır.
- Arayüz yazmaçları: Port A, Port B, kontrol, durum. RS1 RS0: 00 A, 01 B, 10 kontrol, 11 durum; CS = 0 ise yüksek empedans.
- 8 bit adres: A1–A0 → RS1–RS0, A7–A2 → adres çözücü → CS.
- Strobe: hedef başlatmalı / kaynak başlatmalı. El sıkışma: request + reply.
- Asenkron seri çerçeve: başlangıç biti (0), 8 karakter biti (LSB önce), dur biti (1).
- Saat paylaşımı varsa senkron; klavye–arayüz senkron seri, CPU–arayüz asenkron.
- Polling: durum oku → bayrak kontrol → veri oku → belleğe yaz → tekrar. Verimsiz; kesme daha verimli.

## Detaylı Açıklamalar

- Klavyede tarama şöyle işler: mikro denetleyici dekodere 000 vererek ilk satırı lojik 1 yapar, sonra MUX'a sırasıyla 0000, 0001, ... değerlerini vererek o satırdaki 16 tuşu tek tek okur. Okunan değer 0 ise tuşa basılmamıştır. Örneğin satır 000 ve sütun 15'te 1 okunursa mikro denetleyici tablosundan bu konumun hangi karakter olduğunu bulur ve bilgisayara gönderir. Birden fazla tuşa aynı anda basılmış olabileceği için tarama her seferinde bütün tuşlar için yapılır. Mikro denetleyici bu işi mikrosaniyeler mertebesinde yaptığından insanın tuş hızı tarama hızını aşamaz; klavyeler arasında tarama süresi için genel bir standart yoktur, süreyi mikro denetleyicinin saat frekansı ve tuş sayısı etkiler. Klavye, mekanik buton ve elektronik tarama devresinin birleştiği hibrit bir birimdir.
  > **Ders sonrası not:** Hoca MUX'un 4 seçme ucuyla "254 kaynaktan" birini seçtiğini söyledi; 4 bitlik seçme ucu $2^4 = 16$ giriş seçer (slaytta da $2^4$ yazılmıştır).
- Arayüz üzerinden okuma: CPU, durum yazmacını okumak için adres hattına arayüzün adresini çıkarır (CS = 1, RS1 RS0 = 11) ve okuma yapacağını kontrol hattından bildirir. Tuşa basılmadıysa durum yazmacı 0 döner. Klavye taramasını bitirip bilgiyi gönderdiğinde arayüzde Port A'ya basılan tuşun ASCII karşılığı yazılır ve durum biti 1 olur. CPU'nun bu biti sürekli okuması yoklama (polling) mantığıdır.
- Port A ile LED örneği: Port A'nın 8 ucuna birer LED bağlıysa ve bit 7'den bit 0'a "sönük, yanık, sönük, yanık, ..." isteniyorsa yazılacak değer $0101\,0101_2 = 55H$ olur (ekrandan, 00:45:00).
- Adres çözümleme: arayüzün adresi 22H ($0010\,0010_2$) ise üst 6 bit 001000'dır. A7, A6, A4, A3, A2'nin tümleyenleri ve A5'in kendisi bir AND kapısına verilir; adres doğruysa bütün girişler 1 olur ve CS aktifleşir. A1 doğrudan RS1'e, A0 doğrudan RS0'a bağlanır. Bu adreste RS1 RS0 = 10 olduğundan erişilen yazmaç kontrol yazmacıdır.
- Strobe ile aktarım (ekrandan, 01:25:00): Hedef başlatmalı aktarımda hedef birim (örn. CPU) strobe darbesi üretir; kaynak birim yükselen kenarı görünce veriyi hatta koyar, düşen kenardan kısa bir süre sonra kaldırır; hedef veriyi darbe süresince okur. Kaynak başlatmalı aktarımda kaynak (örn. klavye) önce veriyi hatta koyar, bir süre sonra strobe üretir; hedefin söz hakkı yoktur.
- El sıkışma: Hedef başlatmalı türde hedef request'i yükseltir; kaynak veriyi hatta koyar ve reply ile "koydum" der; hedef veriyi okur, request'i düşürür; ardından reply de düşer. Kaynak başlatmalı türde kaynak veriyi hatta koyup "verim hazır" diye hedefi uyarır, hedef "müsaitim, alıyorum" yanıtını verir, veri bu aralıkta aktarılır.
- Asenkron seri örnek (ekrandan, 01:35:00): hat boştayken 1'dedir; gönderici hattı 0'a çekerek başlangıç bitini verir, sonra 8 biti LSB'den başlayarak eşit zaman aralıklarında gönderir. Slayttaki dizide sırasıyla gelen bitler 1, 1, 0, 0, 0, 1, 0, 1'dir. Alıcı bunları ters çevirince (MSB solda) $1010\,0011_2 = A3H$ elde eder. 8 bit alındıktan sonra bir ya da iki dur biti (lojik 1) gelir.
- Klavye denetleyicisi örneği (ekrandan, 01:40:00): CPU tarafında I/O write, I/O read, adres hattı, veri hattı ve kesme isteği (interrupt request); arayüzde giriş, çıkış, kontrol ve durum yazmaçları ile bir mikro denetleyici; klavye tarafında güç, klavye saati, klavye seri verisi ve toprak hatları vardır. Saat paylaşıldığı ve veri tek hattan gittiği için bu bağlantı senkron seri haberleşmedir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
