# Ders 8 Çalışma Özeti: IEEE 802.4 Token Bus, IEEE 802.5 Token Ring ve FDDI

## Genel Konular

- Token (jeton) tabanlı erişimin gerekçesi
  - Önceki derste görülen yöntemlerde (hattı dinleme, rastgele bekleme) iki istasyon hattı aynı anda boş bulup gönderime başlayabilir; çarpışma olur ve en kötü durumda bazı bilgisayarlar göndermek için çok uzun bekler.
  - Token yaklaşımında hatta tek bir token dolaşır; yalnız token'ı elinde tutan istasyon gönderir. Token sendeyse başkasında yoktur, bu yüzden çarpışma olmaz.
  - Token fiziksel bir nesne değildir; başı ve sonu belli, özel bir kontrol frame'idir. O da hataya uğrayabilir; bu durumu ayrı bir izleyici (moderatör/monitor) istasyon yönetir.
- IEEE 802.4 Token Bus
  - 1980'lerde General Motors tarafından ortaya konmuştur (ekrandan, 00:20:00).
  - Fiziksel topoloji bus ya da tree'dir; her bilgisayar sağındaki ve solundaki komşusunu (en azından yerel ağdaki adresini) bilir. Böylece mantıksal bir halka kurulur.
  - Mantıksal halka kurulduktan sonra en yüksek numaralı bilgisayar gönderime başlar; işi bitince token'ı komşusuna verir. Göndereceği bir şey olmayan istasyon token'ı hemen bir sonrakine aktarır.
  - Yeni bilgisayar eklenip çıkarılabilir; ama her ekleme için komşuluklar, en fazla token devretme süresi ve sorun anındaki davranış tanımlanmalıdır.
  - MAC protokolü karmaşıktır: sistemdeki her bilgisayar 10'a kadar farklı zaman bilgisi tutmalı ve yaklaşık 24 durum (state) bilgisini değerlendirmelidir (ekrandan, 00:20:00).
  - 75 Ω koaksiyel kablo; üç modülasyon tekniği: phase continuous FSK, phase coherent FSK, multilevel duobinary amplitude modulated shift keying (ekrandan, 00:20:00).
  - En yüksek hız slaytta "1,5 ve 10 Mbps" yazar (ekrandan, 00:20:00). <!-- BELİRSİZ: slayttaki "1,5 ve 10 Mbps" ifadesi "1, 5 ve 10 Mbps" olarak da okunabilir; hoca yalnız 10 Mbps'i vurguladı. -->
- 802.4 frame yapısı (ekrandan, 00:25:00)
  - Preamble (1 byte) | SD: Starting Delimiter (1 byte) | FC: Frame Control (1 byte) | Hedef adres (2-6 byte) | Kaynak adres (2-6 byte) | Data Unit (0-8182 byte) | CRC (4 byte) | ED: Ending Delimiter (1 byte).
  - Frame boyutu 802.3'ün yaklaşık 5 katıdır.
  - Öncelik mekanizması: 4 seviye, 0, 2, 4, 6. En yüksek öncelikli olan önce hareket eder.
- IEEE 802.5 Token Ring
  - Aynı token fikri halka (ring) topolojisinde uygulanır: gönderilecek bilgisayarlar verilerini sırayla gönderir (ekrandan, 00:30:00).
  - Halka yapısı token'ın herkesten bir kez geçip geri dönmesini sağlar; bus'taki gibi bir istasyondan iki kez geçme durumu olmaz, adil bir dolaşım elde edilir.
  - Halka, bilgisayarları fiziksel olarak çember gibi dizerek kurulmaz; hub/switch benzeri cihazın içinde oluşturulur.
  - Token boyutu 3 byte'tır ve hat boş olsa bile hatta dolaşır (ekrandan, 00:35:00).
  - Senkron (S frame) ve asenkron (A frame) frame'ler farklı ele alınır: istasyon önce S frame'leri, kalan süresinde A frame'leri gönderir.
  - Token resizing, bitin fiziksel uzunluğu, öncelik ve rezervasyon, zaman sınırı, izleme istasyonu (No Token Frame, Orphan Frame) bu protokolün başlıca kavramlarıdır.
- 802.5 frame yapısı
  - Kart (NIC) adresleri standart olarak 6 byte'tır; kodlama differential Manchester'dır; hız 16 Mbps'e kadar çıkar, daha sonraki fiber versiyonlar 100 Mbps ve gigabit hızlara ulaşır.
  - Standart veri bloğu 4500 byte'tır.
  - Üç tür frame vardır: token (SD, AC, ED), veri frame'i ve abort frame.
  - 802.3 ve 802.4'te önce en düşük anlamlı bit (LSB), 802.5'te önce en yüksek anlamlı bit (MSB) gönderilir.
- FDDI (Fiber Distributed Data Interface)
  - IEEE değil, ANSI standardıdır; fiber optik kablo üzerinde 100 Mbps hıza ulaşır ve token tabanlı çalışır.
  - S frame / A frame ayrımı burada da vardır.
  - Kart üzerinde 5 zamanlama register'ı bulunur (3 temel, 2 yardımcı): token'ın geri dönüş süresi, ortalama ve en fazla aktarım süresi gibi değerleri ölçer; token belirli süre içinde gelmezse istasyonun ne yapacağını belirler.
  - Kodlama 4B/5B ve NRZI'dir: her 4 bitlik veri, tablodan 5 bitlik bir koda çevrilir. Veri kodlarında ardışık ikiden fazla sıfır yoktur; artan 5 bitlik kodlar kontrol/framing sembolü olarak kullanılır.
  - Frame yapısı 802.5'e çok benzer, abort frame yoktur; hocanın bildiği kadarıyla kısa veri dolguyla (padding) tamamlanmaz.
  - Çift halka yapısı: düz oklu birinci halka ve ters yönde ikinci halka. Bağlantı elemanları DAS, SAS, DAC, SAC ve MIC A/B/M/S portlarıdır (ekrandan, 01:05:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Token kavramı her yerde karşınıza çıkar
  - Token bus, token ring ya da başka bir "token" geçtiğinde şunları sormak gerekir: token'a sahip olan hangi ayrıcalıklara sahip, token nasıl dolaşıyor, rezervasyon nedir, orphan frame nedir. Hikâyenin uzun anlatılmasının nedeni budur.
- Orphan frame sınavlarda sorulur
  - Alıcısı tarafından alınmadığı için halkada sürekli dolaşan frame'dir.
- İzleme istasyonu iki durumda hatta müdahale eder
  - No Token Frame ve Orphan Frame. "Monitoring station hangi durumlarda müdahale eder?" sorusunun cevabı budur.
- 1980'lerde 10 Mbps
  - Bugünkü ev internet hızlarıyla kıyaslamadan önce bu hızın 1980'lerde elde edildiğine dikkat edilmesi istendi.
- Bitin fiziksel uzunluğu
  - "Bir bit kaç metredir?" sorusu garip görünse de hesaplanabilir ve sorulan bir sorudur.
- Senkronizasyonun zorluğu
  - Her düğümün saati kendi donanımıyla ilerler ve zamanla kayar; mikro saniye düzeyinde çalışan bir protokolde 10 farklı zaman bilgisini senkron tutmak kolay değildir.

## Kısa Tekrar Notları

- Token = gönderme hakkını taşıyan kontrol frame'i. Elinde token olan gönderir, diğerleri bekler, çarpışma olmaz.
- 802.4 Token Bus: bus/tree topoloji, mantıksal halka, General Motors, 1980'ler, 75 Ω koaksiyel, 3 modülasyon, 10 Mbps'e kadar.
- 802.4 frame: Preamble 1, SD 1, FC 1, DA 2-6, SA 2-6, Data 0-8182, CRC 4, ED 1 byte.
- 802.4 öncelik seviyeleri: 0, 2, 4, 6.
- 4 byte CRC = 32 bit kontrol alanı (CRC-32).
- 802.5 Token Ring: halka topolojisi, 3 byte token (SD, AC, ED), adresler 6 byte, differential Manchester, 4500 byte veri, MSB önce.
- Önce S frame'ler, kalan zamanda A frame'ler gönderilir.
- Bitin fiziksel uzunluğu $= SP/R$ metre; $L$ metrelik halkadaki bit sayısı $b = L \cdot R / SP$.
- Rezervasyon AC byte'ı ile yapılır; yüksek öncelik düşük öncelikli rezervasyonu iptal eder.
- İzleme istasyonu: No Token Frame ve Orphan Frame durumlarında yeni token basar.
- FDDI: ANSI, fiber, 100 Mbps, 5 zamanlama register'ı, 4B/5B + NRZI, çift halka, abort frame yok.

## Detaylı Açıklamalar

### Token bus'ta token'ın dolaşımı ve zaman aşımı

Token bus'ta token'ı alan istasyon göndereceği bir şey varsa token'ı tutar, iletimini yapar (bu sırada karşı taraftan ACK gibi kontrol frame'leri de gelebilir), sonra token'ı numara ya da öncelik sırasına göre komşusuna verir. Göndereceği bir şey yoksa token'ı hemen aktarır. Hiç kimse veri göndermiyorsa token herkesten geçip kısa sürede başlangıç istasyonuna döner. Bu yüzden her istasyon, özellikle moderatör istasyon, token'ın kendisine en geç ne zaman dönmesi gerektiğini kestirebilir. Hoca bunu 10 düğüm ve düğüm başına 2 ms devretme süresiyle örnekledi; hesaplanan tur süresinin katları alınarak bir bekleme sınırı (örnekte 80 ms) belirlenir. Bu süre içinde ne hatta trafik görülür ne de token geri gelirse moderatör sorun olduğunu anlar ve kontrolü ele alır. <!-- BELİRSİZ: hocanın 20, 40, 80 ms ara değerlerini hangi formülle bulduğu altyazıdan net çıkmıyor; hoca "belli bir formül" dedi. -->

Yeni bilgisayar eklemek mümkündür ama zahmetlidir: her ağ kartının performansı farklıdır, bu yüzden yeni düğümün en fazla token devretme süresi, sağındaki ve solundaki düğümler ve sorun anında moderatörlerle nasıl konuşacağı tek tek tanımlanır.

### Saat senkronizasyonu neden zor

Saatler bir kez senkronize edildikten sonra her düğüm zamanı kendi işlemcisindeki zamanlayıcıyla ilerletir. Bu zamanlayıcılar elektronik devrelerdir; eski bir cihazla yeni bir cihazın zaman ölçümü biraz farklı olur. Hoca bunu, kendini internetten güncellemeyen araba saatlerinin bir ayda bir dakika geri kalmasıyla ve bir günün tam 24 saat değil, 24 saatten $\epsilon$ kadar az ya da fazla olmasıyla anlattı. Küçük $\epsilon$ farkları birikir. Günlük hayatta iki dakikalık hassasiyet yeterliyken mikro saniyelerle çalışan senkron bir protokolde düğümlerin sürekli senkron tutulması gerekir.

### Öncelik ve rezervasyon

Öncelik bir istasyonun ana (primary) istasyon olması, ağ kartının daha hızlı olması ya da işinin gerçekten acil olması gibi nedenlerle verilebilir. Hoca, aynı hatta bir video dersi ile bir füze fırlatma komutunun bulunduğunu düşündürerek önceliğin neden gerekli olduğunu anlattı.

Token ring'de rezervasyon token'ın AC (Access Control) byte'ı ile yapılır (ekrandan, 00:45:00). Henüz göndermeye hazır olmayan ama bir sonraki turda gönderecek olan istasyon, AC alanına kendi adresini ve öncelik seviyesini yazar ve token'ı dolaştırır. Token'ı elinde bekletmez, çünkü uzun bekletme token kayboldu sanılmasına ve izleme istasyonunun müdahalesine yol açar. Daha yüksek öncelikli bir istasyon (örneğin seviye 4 rezervasyonu gören seviye 6 istasyon) bu rezervasyonu iptal edip kendi rezervasyonunu yazar. Token ilk rezervasyon yapana döndüğünde o istasyon kendi adresini göremez ve token'ı komşusuna verir.

Bu düzende yüksek öncelikli küçük bir grup hattı domine edebilir. Bunu önlemek için rezervasyonu iptal edilen istasyon, sonraki turda yalnız bir tur için, rezervasyonunu iptal eden istasyonun seviyesinden rezervasyon yapabilir; veri gönderdikten sonra kendi seviyesine döner.

### Bitin fiziksel uzunluğu

Hattın hızı $R$ Mbps ise bir bitin süresi (bit extraction rate) $1/R$ µs'dir. Sinyal yayılma hızı $SP$ m/µs ise her bit halkada $SP/R$ metre yer kaplar. $L$ metrelik bir halkada aynı anda bulunabilecek bit sayısı (ekrandan, 00:35:00):

$$b = \frac{L}{SP/R} = \frac{L \cdot R}{SP}$$

Derste örnek: $SP = 200$ m/µs, $R = 1$ Mbps, $L = 1000$ m için $b = 1000 \cdot 1 / 200 = 5$ bit. Her bit 200 metre yer kaplar, 1 km'lik halkaya 5 bit sığar (python ile doğrulandı).

- Ders sonrası not: hoca örnekte birimi "metre bölü milisaniye" diye söyledi; slayttaki birim m/µs'dir ve 5 bit sonucu ancak bu birimle çıkar.

### Zaman sınırı, izleme istasyonu ve orphan frame

Her istasyona token'ı tutabileceği bir süre verilir (örnekte 10 ms). Bu süre içinde önce S frame'ler, sonra A frame'ler gönderilir; iş erken biterse token hemen komşuya geçer. Hoca bunu, 3. dakikasını izlediğiniz bir dizinin 17. dakikasının size gönderilmesinin anlamsız olmasıyla anlattı: tek bir istasyonun hattı açgözlü biçimde tutması yerine token'ın herkese dolaşması gerekir.

İzleme istasyonu ayrı bir cihaz değil, düğümlerden biridir. Hatta token dizilimine uyan bir şey belirli süre görülmezse (örnekte 20 bilgisayar × 10 ms = 200 ms, iki katı 400 ms) "No Token Frame" durumu oluşur ve izleme istasyonu yeni token basar. Bekleme süresi, eski token'ın yeni token basıldıktan hemen sonra geri gelmesine izin vermeyecek biçimde seçilmiştir.

Orphan frame, B'nin A'ya gönderdiği ama A'nın (ağdan kopma, kart arızası, yoğunluk gibi nedenlerle) almadığı ve halkada dolaşıp duran frame'dir. Gönderen kendi frame'inin döndüğünü görse de kontrolü kendisi yapmaz. İzleme istasyonu parametresindeki tur sayısından sonra frame'i A gibi davranarak hattan alır, B'nin elindeki token'ı geçersiz kılmak için bir zaman aşımı bekler ve yeni token basar.

### FDDI bağlantı yapısı

FDDI'da iki halka vardır: düz oklarla gösterilen birinci halka ve ters yöndeki ikinci halka (ekrandan, 01:05:00). Halkalardan biri kontrol/yoklama, diğeri veri aktarımı için ya da ikisi aynı anda veri için kullanılabilir. Çift halkaya bağlanan istasyonlar DAS, tek bağlantılı istasyonlar SAS'tır. DAC ve SAC adlı yoğunlaştırıcılar çift halkadan tekli bağlantılara geçişi sağlar; şekilde portlar MIC A, MIC B, MIC M (master) ve MIC S (slave) olarak işaretlidir. Hocanın vurguladığı gibi bu bağlantı yapıları büyük ölçüde hub'ın içinde kurulur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
