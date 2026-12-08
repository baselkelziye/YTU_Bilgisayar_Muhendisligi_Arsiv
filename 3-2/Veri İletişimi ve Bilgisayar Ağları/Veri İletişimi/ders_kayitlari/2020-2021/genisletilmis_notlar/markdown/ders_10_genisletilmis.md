# Ders 10 Genişletilmiş Notu: IEEE 802.11 Kablosuz Ağlar, DCF, Kanal Kullanımı ve Güvenlik

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yeri: Yerel Ağ Teknolojilerinden Kablosuza
- 2. IEEE 802.11'in Temel Kavramları
- 3. Ethernet'in Devamı: CSMA/CD'den CSMA/CA'ya
- 4. 802.11 Ortam Erişim Denetimi: DCF ve PCF
- 5. DCF Temel Erişim Yöntemi
- 6. Zaman Çizelgeleri Üzerinden DCF
- 7. Üç İstasyonlu Back-off Örneği
- 8. RTS/CTS, Gizli Düğüm ve Açıkta Kalan Düğüm
- 9. Servis Alanları
- 10. Kanal Kullanımı ve Yayılmış Spektrum
- 11. Protokollerin Hız ve Menzil Karşılaştırması
- 12. Diğer Kablosuz Standartlar: Bluetooth, Zigbee, HomeRF, HiperLAN
- 13. Kablosuz Ağlara Yönelik Tehditler
- 14. Kablosuz Ağlarda Güvenlik: WEP, WPA, WPA2
- 15. Yerel Ağ Teknolojilerinin Karşılaştırması
- Örnek Sorular

## 1. Dersin Yeri: Yerel Ağ Teknolojilerinden Kablosuza

Bu derste yerel alan ağı (LAN) teknolojilerine devam edildi. Önceki derslerde önce fiziksel katman, sonra veri bağlantı katmanı ele alınmış; Ethernet (802.3), Token Bus (802.4), Token Ring (802.5) ve FDDI görülmüştü. Bu dersin konusu kablosuz yerel ağ standardı IEEE 802.11, yani Wi-Fi idi. Hoca, IP ve TCP/IP'nin ayrıntılarına bu derste çok girmeyeceğini, bunların üst katman konuları olduğunu ve ağ teknolojileri dersinde ayrıntılı işlendiğini belirtti. Slaytların başlığı "BLM3051 Data Communication, Week 11" idi.

## 2. IEEE 802.11'in Temel Kavramları

Slaytta 802.11 için şu kavramlar sayıldı (ekrandan, 00:25:00):

- RF (radyo frekansı)
- Infrared (kızılötesi)
- Static (sabit)
- Mobile, Nomadic (hareketli) ve altında Roaming (dolaşım)
- Carrier (taşıyıcı)
- Non-Line-of-Sight Propagation (NLSP, görüş hattı dışında yayılım)

### 2.1 Kablosuz ortam

Wi-Fi dendiğinde kablosuz bir iletişim kastedilir. Veri gönderilirken kablolu iletişimdekine çok benzer protokoller kullanılır; fark, ortamda (medium) artık fiziksel bir kablonun olmamasıdır. Bunun yerine alıcı ve verici antenler vardır. Veri, RF ya da kızılötesi gibi çeşitli dalga boylarında kablosuz olarak gönderilebilir.

### 2.2 Mobilite ve roaming

Wi-Fi ile birlikte mobilite kavramı ortaya çıkar. Mobil, hareket halinde olan demektir: bir zemine sabitlenmemiş, yönü ve açısı değişebilen bir cihaz. Hoca bunu evdeki modemle anlattı: modem her yönde belli bir mesafeye kadar çekiyorsa, mutfağa gidip odaya dönerken de bağlantı sürer; kullanıcı mobildir.

Mobilite yalnız ev modemleri için geçerli değildir. Cep telefonlarının mobil olmasının nedeni de mobil şebekedir. Mobil şebekede modemin karşılığı baz istasyonudur (base station). Telefon gün içinde şehrin pek çok yerini dolaşsa da çekmeye devam eder; her seferinde farklı bir baz istasyonundan hizmet alır, ama kullanıcı bunu genelde fark etmez. Hoca bir metrobüs yolculuğunda telefonun yedi sekiz kez baz istasyonu değiştirdiğini, bazı geçişlerde bir iki saniyelik kopukluk olduğunu anlattı. Bağlı olunan baz istasyonunun adı telefon üzerinden görülebilir. Geçiş anında bir mesaj iletimi tamamlanmamışsa uygulama "bir mesajınız olabilir" diye uyarıp mesaj birkaç saniye sonra gelebilir.

Bu geçişe roaming denir. Roaming yalnız yurt dışında başka operatörün şebekesine geçmek değildir; farklı baz istasyonları arasında geçiş yapmak da roaming'dir.

### 2.3 Taşıyıcı sinyal

802.11'de yalnız veri gönderilmez; bir taşıyıcı (carrier) sinyalin üzerine eklenen sinyal mesaj olarak gönderilir.

### 2.4 Görüş hattı dışında yayılım

Kızılötesinde görüş açısı önemlidir. Telefondaki kızılötesi vericiyle projeksiyon ya da televizyon kontrol edilirken telefonun cihaza doğru tutulması gerekir; vericinin ve alıcının birbirine bakması şarttır. 802.11'de ise böyle bir zorunluluk yoktur: telefon başka bir odada modemi görmeden de iletişim kurabilir. GSM'de de kullanıcıların çoğu hangi baz istasyonuna bağlı olduğunu bilmez. Bu çalışma biçimine görüş hattı dışında yayılım (Non-Line-of-Sight Propagation) denir.

Kablolu hatta veri uzun mesafeye gönderildiğinde zayıflama (attenuation) oluyor, sinyalin gücü düşüyor ve kuvvetlendirmek gerekiyordu. Kablosuzda da antenden uzaklaştıkça sinyal zayıflar. Baz istasyonundan ya da modemden uzaklaştıkça iletişimin performansı düşer. Bilgisayarlardaki ve telefonlardaki bağlantı göstergesinin çubuk sayısı (ör. beş seviyeden üçü ya da biri) bunu gösterir.

## 3. Ethernet'in Devamı: CSMA/CD'den CSMA/CA'ya

Slaytta 802.11'in Ethernet'in devamı olduğu, CSMA/CD'nin yerini CSMA/CA'nın (Carrier Sense Multiple Access / Collision Avoidance) aldığı, anten tipinin half-duplex olduğu ve sönümlenmede sinyalin mesafenin karesiyle ters orantılı azaldığı yazıyordu (ekrandan, 00:30:00).

### 3.1 Neden çarpışma tespiti yapılamaz?

Ethernet (802.3) ile 802.11 arasında alt tarafta, yani fiziksel katmanda fark vardır; üst katmanlar ise Ethernet'e çok benzer bir yaklaşım gösterir. Ethernet'te CSMA/CD kullanılıyordu, çünkü çarpışma bir hattın içinde oluyordu. Çarpışmayı fark edebilmek için ayrı bir sinyal bile gönderilebiliyordu; dolayısıyla çarpışma tespiti (collision detection) yapılabiliyordu.

Kablosuzda bir hat yoktur ve çarpışmanın fiziksel olarak tam nerede olacağı bilinemez. Bu yüzden çarpışma tespiti yerine çarpışmadan kaçınma (collision avoidance) tabanlı yöntemler kullanılır. Kaçınma iki yolla yapılır: paketlerin gönderimiyle ilgili zamanlama mekanizmaları ve sezgisel (heuristik) yaklaşımlar. Sezgisel yaklaşımda istasyon hattın boş olduğunu bildiği için değil, boş olma ihtimalini sezdiği için hatta veri çıkarır. Bu yüzden çarpışma olasılığı her zaman vardır; yöntemler bu olasılığı en aza indirmeye çalışır.

### 3.2 Half-duplex anten

En temel sorunlardan biri antenlerin half-duplex olmasıdır. İki anten olsaydı biri gönderirken diğeri dinleyip çeşitli şeyleri yakalayabilirdi. Ama fiyat açısından daha etkili olduğu için genelde tek anten kullanılır; anten zamanın belirli dilimlerinde verici, belirli dilimlerinde alıcıdır. Böyle olunca çarpışmayı tespit etmek pek mümkün değildir.

Hoca bunun yapılan işe bağlı olduğunu da ekledi. Bir arkadaşa mesaj gönderirken ya da video izlerken biraz gecikme sorun değildir; bu tür işler için yüksek kapasiteli pahalı antenlere gerek yoktur. Ama gecikmeye dayanamayan kritik bir komut iletiminde çarpışma olup olmadığını beklemek uygun bir çözüm değildir; orada çift antenli ya da farklı kanallarda çalışan çok antenli yapılar kurmak gerekebilir.

### 3.3 Sönümlenme (fading)

Kablolu ortamda zayıflamaya attenuation, kablosuzda fading denir. Sinyal mesafenin karesiyle ters orantılı zayıflar. Hocanın örneği: 1 metre uzakta 4 birim çeken sinyal, 2 metre uzakta 1 birim çeker.

$$P \propto \frac{1}{d^2} \quad\Rightarrow\quad \frac{P(2\,\text{m})}{P(1\,\text{m})} = \frac{1^2}{2^2} = \frac{1}{4}$$

Sönümlenmeyi yalnız mesafeyle açıklamak doğru değildir; büyük oranda mesafe etkilidir ama fiziksel etkenler de rol oynar. Hoca bunu, baz istasyonuna 1 km uzaklıkta olunduğu ve aradaki bölgeye sürekli yıldırım düştüğü bir senaryoyla anlattı: doğa koşulları da sinyalde zayıflamaya ve bozulmaya yol açar. Bunlara gürültü (noise) denir. Ortam bir hat değil 360 derecelik bir hacim olduğu için gönderilen sinyalin başka bir sinyalle tam nerede çarpıştığını bulmak için her yeri taramak gerekir; half-duplex bir yapıda bu neredeyse imkânsızdır.

## 4. 802.11 Ortam Erişim Denetimi: DCF ve PCF

802.11'in ortam erişim denetimi (MAC) kısmında iki yöntem vardır:

- **DCF (Distributed Coordination Function):** Zorunlu olarak kullanılması gereken MAC protokolüdür. Yöntem olarak CSMA/CA kullanır.
- **PCF (Point Coordination Function):** İsteğe bağlı (optional) kullanılan MAC protokolüdür ve polling (yoklama) mekanizmasıyla çalışır. Polling'de istasyon dürtülür: "bana göndermek istediğin bir şey var mı" ya da "sana bir şey göndereceğim, müsait misin" diye sorulur.

DCF, çok temel bir ortam erişim yöntemidir ve derste bir akış gibi adım adım, ardından grafikler üzerinden anlatıldı.

## 5. DCF Temel Erişim Yöntemi

Slaytta DCF temel erişim yöntemi şu adımlarla verildi (ekrandan, 00:50:00):

- Hattın boş olup olmadığını kontrol eder (Checks if the line is empty).
- Hattı DIFS (DCF Inter-Frame Space) süresi boyunca boş görürse iletime geçer.
- Hat meşgulse, iletim bitene kadar kendi iletimini erteler; DIFS (back-off) süresi dolana kadar bekler.
- Back-off sayacı azalmaya başlar.
- Back-off değeri 0 olduğunda iletir.
- Zamanlama slotları (timing slots).
- Alıcı düğüm, SIFS (Short Inter-Frame Space) ile belirtilen süre kadar bekledikten sonra ACK gönderir; SIFS < DIFS.
- Çarpışma durumunda EIFS (Extended Inter-Frame Space).

### 5.1 Hattın dinlenmesi

Kablosuzda çarpışmayı anlamak imkânsız olsa da istasyon, hattın o an boş olup olmadığını anlayabilir. Hoca bunu evindeki bir modem ve ona bağlı dört cihazla (tablet, telefon, bilgisayar, televizyon) örnekledi. Tek bir kullanıcı olsa bile bu cihazların her biri zaman zaman e-postaları kontrol eder, güncelleme olup olmadığına bakar; yani dört ayrı iletişim ihtiyacı vardır. Bir cihaz iletişime geçmek istediği anda başka bir cihaz iletişimde olabilir. Bu yüzden ilk iş, her istasyonun ayrı ayrı hattın müsait olup olmadığını kontrol etmesidir. Hoca, o an dersi dinlemek için kullanılan Wi-Fi bağlantısının da bu protokolle çalıştığını, ses ve görüntü paketlerinin her seferinde bu süreçten geçtiğini hatırlattı.

### 5.2 Hat boşsa: DIFS kadar bekle

Hat boşsa istasyon hemen göndermez. Hattın boş olduğunu tespit ettiği andan itibaren DIFS süresi kadar daha bekler. Bu sürenin ne kadar olacağına protokol karar verir. Bunun nedeni deneyimle ortaya çıkmıştır: istasyon hattı dinlediği anda kendisine gelen sinyal sönümlenmiş olabilir, ama ardından gelen sinyaller hâlâ yolda olabilir. Bu yüzden istasyon hattı dinler, boşsa DIFS kadar bekler, sonra iletim moduna (transmission mode) geçer.

### 5.3 Hat meşgulse: ertele ve back-off say

Hat dolu olabilir. Bu durumda yapılacak şey, gönderme isteğini hat müsait olana kadar ertelemektir. İstasyon belirli periyotlarla hattı dinlemeye devam eder. Bu beklemelere back-off time denir.

Hocanın örneği: İstasyon hattı dinledi; hat şu an meşgul ve 3 ms sonra boşalacak. İstasyonun back-off süresi ise 500 ms. Hat boşalsa bile istasyon, hattın müsait olup olmadığını ancak hat boşaldıktan 497 ms sonra kontrol eder. Bu durum bir rastgelelik getirir: hattı kontrol etmesi gereken birden çok istasyon (hocanın senaryosunda dört) farklı sürelerde beklediği için hepsi aynı anda hatta çıkmaz.

Back-off süresi her seferinde aynı değildir. Örneğin bir turda 300 ms iken bir sonraki turda rastgele 12 ms olabilir. Her istasyon için bir döngünün (cycle) uzunluğu bellidir; döngü, bir milisaniye, mikrosaniye ya da nanosaniye gibi bir zaman biriminin geçmesi olarak düşünülebilir. İstasyon geriye doğru sayar (countdown) ve back-off değeri sıfıra indiğinde iletim yapar. Hat meşgulken sayaç azalmaz; hat yeniden müsait olunca azalmaya devam eder.

### 5.4 Çekişme penceresi (CW) ve katlanarak büyüme

Hoca, bazı protokollerde istasyon göndermeye çalıştığında hat meşgulse bir CW (contention window) değerinin 32 olarak ayarlandığını, istasyonun 0 ile 31 arasında rastgele bir değer seçtiğini anlattı. Örneğin 17 seçilirse 17, 16, 15, 14, 13... diye geriye sayılır. Sayım bitince hat kontrol edilir; hat hâlâ meşgulse bu kez daha uzun beklenir ve 0 ile 63 arasından bir sayı çekilir. Sonra 0-127, 0-255, 0-511 diye büyüyerek 1023'e kadar giden bir bekleme süreci olur. Bekleme her seferinde ikiye katlanır.

<!-- BELİRSİZ: Hoca 00:42:49'da "bu sefer 256 kadar yani 0 ile 63 arasından" diyor; "256" büyük olasılıkla Whisper ya da dil sürçmesi, bağlamda 0-63 aralığı kastediliyor. -->

### 5.5 Üst katmanlara haber verme

MAC (Media Access Control), 802.11'in veri bağlantı katmanıdır. Veri göndermek için tek gerekli katman bu değildir. Katlanarak büyüyen beklemelere rağmen hat hiç müsait olmuyorsa ya da veri karşıya ulaşamıyorsa, veri bağlantı katmanında yapılabilecek en uç şey üst katmanları olaydan haberdar etmektir. Gerisini üst katmanlar halleder.

### 5.6 Zaman slotları

Zaman slotlara ayrılır; bu, antenin zamanının bölünmesidir. Bir antene dört cihaz bağlıysa ve hepsi aynı anda aynı yoğunlukta göndermek isterse her biri saniyenin ancak dörtte birini kullanabilir (gerçekte çok daha küçük zaman birimleriyle çalışılır). Ama durum her zaman böyle değildir: bir cihaz yalnız birkaç baytlık bir mesaj kontrolü yaparken diğeri büyük bir dosya indiriyor olabilir. Bu yüzden zaman eşit bölünüp "hiç gönderecek bir şeyin yok ama zamanın dörtte birini sana ayırdım" denmez; yoğunluğa göre bir slotlama mekanizması kurulur. Amaç, her istasyonun bir şeyler gönderebilmesi ve birinin sürekli baskın olmamasıdır.

### 5.7 SIFS ve ACK

Bir istasyon karşıya veri gönderdiğinde karşı tarafın ACK (Acknowledgement) göndermesi gerekir. Karşı tarafın mesajı aldıktan sonra ACK göndermeden önce beklediği süreye SIFS (Short Inter-Frame Space) denir. SIFS, DIFS'ten küçüktür. ACK gönderecek istasyon hattı dinlediğinde DIFS değil SIFS kadar bekler. Piggybacking yapılıyorsa ACK başka bir veriyle birlikte de gönderilebilir.

### 5.8 Çarpışma ve EIFS

Kaçınma yöntemlerine rağmen çarpışma olabilir. Hoca bunu üç istasyonlu bir senaryoyla anlattı: biri veri göndermek için DIFS kadar bekliyor, ikincisi ACK göndermek için SIFS kadar bekliyor, üçüncüsü de veri göndermek için DIFS kadar bekliyor. Hatta bir trafik varsa ve bu trafik anlamlı bir mesajsa istasyon bunu anlar; kontrol çerçeveleri sayesinde gelenin bir mesaj ya da ACK olduğunu, kendisine gelmese bile hatta bir mesaj olduğunu bilir. Ama hatta anlamlı bir mesaj yokken hat hâlâ meşgulse bu bir çarpışmadır. Çarpışma anlaşıldığında istasyonlar EIFS (Extended Inter-Frame Space) kadar bekler.

Çarpışmanın temizlenmesinin tek yolu herkesin bir şey göndermeden beklemesidir. Hocanın benzetmesi: 30 kişi aynı anda konuşmaya başlarsa kimse kimseyi anlamaz. Bu karmaşa havadan temizlenemez; rüzgâr esip onu götürmez. Herkesin susması gerekir. Herkes sustuktan sonra belli bir süre beklenir, ardından rastgele bekleme süresinin sonunda biri konuşmaya başlar ve herkes onu dinler.

## 6. Zaman Çizelgeleri Üzerinden DCF

### 6.1 Gönderici, alıcı ve diğer istasyonlar

Slayttaki ilk zaman çizelgesi üç eksenden oluşuyordu (ekrandan, 00:55:00):

```text
sender         |--DIFS-->[ data ]
receiver                         |<-SIFS->[ ACK ]|<--DIFS-->|
other stations                   |               |<--DIFS-->| /// contention
                         |<------------ waiting time ------>|
```

Gönderici (sender) mesaj göndermeden önce DIFS kadar bekler, ardından veriyi (data) gönderir. Alıcı (receiver) veriyi almaya başlar ve alma işlemi biter. Gerçekte biraz gecikme olur ve eksenler kayar, ama anlatımı kolaylaştırmak için bu gösterilmemiştir. Alıcı "mesajı aldım" demek için SIFS kadar bekler ve ACK gönderir. ACK'dan sonra kendisi de bir şey göndermek istiyorsa ayrıca DIFS kadar bekler. Söz almak isteyen diğer istasyonlar (other stations) bütün bu süre boyunca bekler; bekleme süreleri (waiting time) verinin başından ACK'dan sonraki DIFS'in sonuna kadardır. Herkes DIFS kadar bekledikten sonra çekişme (contention) başlar: "hattı sen alırsın, ben alırım" diye bir yarış olur ve çeşitli rastgele beklemelerin sonunda biri hattın kontrolünü ele geçirir.

Burada bir jeton (token) yoktur. Daha önce anlatılan kablolu yapılarda hattı kullanma hakkını bir jeton belirliyordu. Hoca, kablosuzda hatta mesaj göndermek isteyen istasyonun "biraz cengâver olması" gerektiğini, çekingen istasyonların çok fazla mesaj gönderemediğini söyledi.

### 6.2 SIFS neden DIFS'ten kısa?

Hoca bu soruyu özellikle sordu. Bir mesajın alındığına dair cevabın gönderilmesi, başka bir mesajın gönderilmesinden daha önemlidir; bu protokolde de öyledir. SIFS kısa tutulursa ACK öncelikli olarak hatta çıkar. SIFS, DIFS'e eşit ya da ondan uzun olsaydı başka bir istasyon rastgele bir DIFS bekleyip ACK gönderilmeden veri göndermeye başlayabilirdi. Sonuçta herkes birbirine veri gönderir ama ACK'lar gidemezdi.

> **Hocanın vurgusu:** "SIFS süresinin DIFS süresinden kısa olmasının amacı nedir?" diye sorulursa cevap: ACK'nın gönderim önceliğinin normal verinin gönderim önceliğinden yüksek olması içindir.

### 6.3 Back-off penceresi ve çekişme penceresi

İkinci zaman çizelgesi ortamın durumunu tek eksende gösteriyordu (ekrandan, 01:20:00):

- Ortam DIFS'ten uzun süre boşsa hemen erişim yapılır (immediate access when medium is idle for more than DIFS).
- Ortam meşgulken (busy medium) erişim ertelenir (defer access).
- Meşguliyet bitince SIFS, PIFS ve DIFS aralıkları gelir (SIFS < PIFS < DIFS).
- DIFS'ten sonra çekişme penceresi (contention window) başlar. Bu pencerede back-off penceresi (backoff window) slot sürelerine (slot time) bölünmüştür.
- İstasyon bir slot seçer ve ortam boş kaldıkça back-off'u azaltır (select slot and decrement backoff as long as medium is idle). Sayaç bitince sıradaki çerçeve (next frame) gönderilir.

Hoca, verinin gönderildiği zaman diliminde birden fazla verinin gönderilebileceğini, gönderilenin bir veri ya da ACK olabileceğini ve karşı tarafın gönderilen verinin niteliğine göre SIFS ya da DIFS kadar bekleyebileceğini söyledi. PIFS'in ayrıntısına girmedi. Çekişme süresinde örneğin bir baz istasyonuna bağlı yüzlerce ya da binlerce istasyon kendi rastgele süresini seçer; çekişme penceresine DIFS kadar beklemek de dahildir. Sonunda biri hattın kontrolünü ele geçirir. Yine de çarpışma olasılığı her zaman vardır. Çarpışma olduktan sonra hat kullanılamaz hale gelmez; belli bir süre beklenir ve süreç baştan başlar. Kontrolü kim alırsa sıradaki çerçevesini ya da ACK'sını gönderir.

## 7. Üç İstasyonlu Back-off Örneği

Hoca, çarpışmanın olduğu durumu da gösteren bir örneği slayt üzerinden adım adım anlattı (ekrandan, 01:25:00). Slaytta üç istasyonun zaman eksenleri, çerçevenin MAC'e geliş anları (aşağı ok), meşgul ortam ("busy": çerçeve, SIFS, ACK vb.) ve çarpışma (zikzak) işaretleri vardı.

### 7.1 Başlangıç

İstasyon 3'te CW = 31, BO = 0'dır. Çerçevesi gelince DIFS bekler ve hemen gönderir (busy). İstasyon 3 gönderirken istasyon 1 ve 2'ye de çerçeve gelir. Bu istasyonlar hattı zaman zaman dinledikleri için hattın meşgul olduğunu bilirler.

### 7.2 Birinci tur

Hattın meşguliyeti bitince her istasyon DIFS kadar bekler. Ardından her biri, başlangıç değeri CW = 31 olan pencereden, yani 0-31 arasındaki 32 değerden birini rastgele seçer:

| İstasyon | CW | Seçilen BO |
|---|---|---|
| 1 | 31 | 10 |
| 2 | 31 | 19 |
| 3 | 31 | 25 |

Hepsi aynı hızda geriye sayar. Slayttaki rakamların bazı yerlerde sıkışık görünmesi yalnız çizimden kaynaklanır; her sayım adımı aynı süreye denk gelir. İstasyon 1, 9'dan 0'a kadar sayar ve sayacını ilk bitiren olarak hattı alır (busy). Aynı süre içinde istasyon 2 18'den 9'a, istasyon 3 24'ten 15'e iner. Hattın meşgul olduğunu anlayan istasyonlar sayaçlarını durdurur ve kalan değerleri akılda tutar: istasyon 2'de 9, istasyon 3'te 15.

Hoca, hat meşguliyeti bittikten sonra neden yine beklendiğini şöyle açıkladı: verici, alıcı çok yakında olsa bile sinyali yönlü gönderemez; antenin çıkış gücüyle, sinyal sönümlenip sıfırlanacağı yere kadar her yöne yayar. Yakındaki alıcı veriyi almış olsa da sinyal hâlâ yolda olabilir. Bu yüzden meşguliyet bittikten sonra belli bir süre beklenir.

### 7.3 İkinci tur ve çarpışma

DIFS'ten sonra:

- Veri göndermemiş istasyonlar sayımı kaldıkları yerden sürdürür: istasyon 2, 8, 7, 6... diye; istasyon 3, 14, 13... diye.
- Son gönderen istasyon (istasyon 1) yeniden rastgele bir değer seçer: CW = 31, BO = 9.

Gönderen istasyonun yeni değer seçmesinin, bekleyenlerin ise kaldıkları yerden devam etmesinin amacı şudur: her seferinde rastgele değer seçen ve hep yüksek değer çeken bir istasyon hiç gönderemeyebilir. Bekleyenlerin sayacı sıfıra doğru yaklaştıkça sıra onlara gelir.

İstasyon 1 9'dan, istasyon 2 9'da kalan sayacından devam ettiği için ikisi de 8'den 0'a aynı anda iner ve aynı anda göndermeye başlar. Sonuç çarpışmadır. Bu sırada istasyon 3 14'ten 6'ya inmiş ve 6'da durmuştur.

<!-- BELİRSİZ: Hoca 01:25:30 civarında çarpışmadan sonra "F, I, F, S süresi kadar bekleniyordu" deyip slaytta DIFS yazdığını söylüyor; "örnek olduğu için" diyerek geçiyor. Slaytta çarpışmadan sonra da DIFS gösteriliyor. -->

### 7.4 Üçüncü tur

Çarpışmadan sonra çarpışan istasyonlar CW'yi büyütür: 31 yerine 63 olur ve 0-63 arasından seçilir. Amaç, çarpışan istasyonların hemen yeniden hatta çıkmaması, "biraz sakinleşip" diğerlerine sıra vermesidir.

| İstasyon | CW | BO | Sayım | Kalan |
|---|---|---|---|---|
| 1 | 63 | 52 | 51 → 46 | 46 |
| 2 | 63 | 43 | 42 → 37 | 37 |
| 3 | (31) | 6'da kalmıştı | 5 → 0 | gönderir |

İstasyon 3 5'ten saymaya devam eder, sayacı biter ve gönderir. Bu sırada istasyon 1 46'da, istasyon 2 37'de kalır. Gönderim bitince yine DIFS kadar beklenir ve sayım devam eder.

Ara sonuçlar python ile kontrol edildi: birinci turdan sonra kalanlar (0, 9, 15), ikinci turdan sonra (0, 0, 6) yani istasyon 1 ve 2 çarpışır, üçüncü turdan sonra (46, 37, 0) olur. Bu değerler slayttakiyle aynıdır.

> **Ders sonrası not:** Hoca 01:25:54'te CW'nin büyütülmesini anlatırken altyazıda "32 idi ya, 205, 206 yapıyorsunuz" geçiyor; bu büyük olasılıkla Whisper bozmasıdır. Slaytta değer CW = 31'den CW = 63'e çıkıyor ve hoca hemen ardından "0 ile 63 arasında" diyor.

Hoca bu senaryo üzerine bir soru sordu; soru ve çözümü Örnek Sorular bölümündedir.

## 8. RTS/CTS, Gizli Düğüm ve Açıkta Kalan Düğüm

### 8.1 RTS ve CTS

Gönderilen veriler arasında kontrol çerçeveleri de vardır. Kontrol çerçevelerinin hangi bitlerinin ne işe yaradığı daha önce ayrıntılı anlatıldığı için bu derste o konuya girilmedi. Ancak iki kontrol çerçevesi özellikle anıldı (ekrandan, 01:30:00):

- **RTS (Request To Send):** Göndermek isteyen taraf istekte bulunur.
- **CTS (Clear To Send):** Karşı taraf "şu an gönderebilirsin, sorun yok" der.

Polling yapılan durumlarda bu iki çerçeve kontrol amacıyla sıkça kullanılır.

> **Ders sonrası not:** Hoca, emin olmadığını belirterek RTS'nin 5, CTS'nin 4 bayt olduğunu söyledi. Büyük olasılıkla doğrusu: 802.11'de RTS çerçevesi 20 bayt, CTS çerçevesi 14 bayttır. Hocanın "RTS, CTS'den biraz daha uzundur" yorumu doğrudur.

### 8.2 Gizli düğüm (hidden node)

Slaytta A, B ve C adlı üç bilgisayar bir sıra halinde çizilmişti; A ile B ve B ile C arasındaki mesafe d idi (ekrandan, 01:30:00). Mesafelerin eşit olması gerekmez; d1 ve d2 de olabilir.

- A'nın kapsama alanı C'ye kadar ulaşmaz; A, C'yi hiç göremez ve onu yokmuş gibi algılar.
- C'nin kapsama alanı da A'ya ulaşmaz; C hatta gönderdiğinde A hattı boş sanır.
- B ise hem A'yı hem C'yi kapsar.

A, B'ye veri göndermek ister: hattı dinler, müsait görür, DIFS kadar bekler ve B'ye gönderir. Aynısını C de yapar: hattı dinler, müsait görür, DIFS kadar bekler ve B'ye gönderir. B her iki taraftan da alır ve ikisini de alamaz; sinyaller arada bir yerde çarpışır. A, C'nin bir şey göndereceğini bilmez; C de A'nınkini bilmez. Her biri diğeri için gizli düğümdür. Kablolu ağda sinyal zayıflasa bile bütün hat birbirine bağlıdır ve kuvvetlendiriciler vardır; bu sorun kablosuza özgüdür.

### 8.3 Açıkta kalan düğüm (exposed node)

Bu senaryoda dört düğüm vardır ve her birinin kapsama alanı yalnız komşusunu içerir:

- A, B'yi kapsar.
- B, A ve C'yi kapsar.
- C, B ve D'yi kapsar.
- D, C'yi kapsar.

A ile B kendi aralarında, C ile D de kendi aralarında rahatça iletişim kurabilecek durumdadır. B, A'ya veri göndermeye karar verir; B'yi A ve C duyar. B belli bir süre bekleyip hatta veri çıkarır. Bu sırada C de D'ye veri göndermek istemektedir. B'nin gönderdiği veri D'ye ulaşmaz, C'nin D'ye göndereceği veri de A'ya ulaşmaz; yani iki iletişim birbirini bozmazdı. Ama B'nin gönderdiğini duyan C hattı meşgul sanır ve D'ye göndermekten vazgeçer, iletimini erteler. Buna açıkta kalan düğüm (exposed node) sorunu denir: B ve C birbirlerini bu şekilde "açığa çıkarmış" olur.

## 9. Servis Alanları

Kablosuz LAN'lar için servis alanlarından söz edilir (ekrandan, 01:35:00):

- **Temel servis alanı (Basic Service Area):** Birden fazla makinenin kablosuz bağlı olduğu bir LAN. Evdeki cihazların modem üzerinden birbirine bağlı olması örnektir. Hoca, "maksimum 8 düğüm diyelim" diyerek birkaç bilgisayarın bir araya gelerek kablosuz iletişim kurduğu bir yapıdan söz etti.
- **Genişletilmiş servis alanı (Extended Service Area):** Bazı düğümlerin birbirine kablosuz ya da kablolu bağlandığı, birden fazla temel servis alanını bir araya getiren yapı. Bir evdeki kablosuz ağ trafiğinin başka bir evdeki trafikle konuşabilmesi, yani hocanın sesinin öğrenciye ulaşması, temel servis alanlarının kablolu bağlantılarla genişletilip genişletilmiş servis alanlarına bağlanmasıyla olur.

> **Ek bilgi (derste anlatılmadı):** Standart 802.11 terminolojisinde bu yapılar büyük olasılıkla BSS (Basic Service Set) ve ESS (Extended Service Set) olarak geçer; BSS'nin kapladığı alana BSA denir. 802.11 standardı BSS için 8 düğümlük bir sınır koymaz; 8 aktif cihaz sınırı Bluetooth piconet'ine aittir.

Hoca, kablosuz ağların tamamının kablosuz olmadığını vurguladı. Modeme ya da baz istasyonuna kadar kablosuz gidilir; sonrasında veri kablolu gider. Bu yüzden yaşanan sorunlar her zaman kablosuz iletişimden kaynaklanmayabilir; kablosuz düğümün bağlı olduğu kablolu düğümler arasındaki sorunlar ve kablolu çarpışmalar da kablosuz iletişimi etkiler. Örneğin modem IP verir ama internet yoktur: bu, servis sağlayıcı ile modem arasındaki kablolu kısımdan kaynaklanan bir sorundur.

## 10. Kanal Kullanımı ve Yayılmış Spektrum

### 10.1 2.4 GHz kanalları

Slayttaki bilgiler (ekrandan, 01:40:00):

- Bant: 2.4000-2.4835 GHz
- 5 MHz
- 13-15 kanal
- Yayılmış spektrum (Spread-Spectrum): FHSS (Frequency-Hopping Spread Spectrum) ve DSSS (Direct-Sequence Spread Spectrum)

Slayttaki çizimde kanal numaraları ve merkez frekansları şöyleydi; her kanalın genişliği 22 MHz olarak işaretlenmişti:

| Kanal | Merkez frekansı (GHz) |
|---|---|
| 1 | 2.412 |
| 2 | 2.417 |
| 3 | 2.422 |
| 4 | 2.427 |
| 5 | 2.432 |
| 6 | 2.437 |
| 7 | 2.442 |
| 8 | 2.447 |
| 9 | 2.452 |
| 10 | 2.457 |
| 11 | 2.462 |
| 12 | 2.467 |
| 13 | 2.472 |
| 14 | 2.484 |

Modemler 2.4 GHz'te (bazıları aynı zamanda 5 GHz'te) yayın yapar. 2.4 GHz bandı belirli eşik frekanslarla kanallara ayrılmıştır. Genellikle 13 kanal vardır; hoca Japonya'da ek bir kanalın (14) kullanıldığını bildiğini, ama bundan çok emin olmadığını söyledi. Kanalların merkezleri 5 MHz arayla dizilir, her kanalın genişliği ise 22 MHz'dir. Bu yüzden kanallar birbirinin üzerine taşar ve birbirine girişim (interference) yapar. 14. kanal yalnız 12 ve 13 ile girişim yapar; alanının bir kısmı boştur.

> **Ders sonrası not:** Altyazıda hoca bandın "0.5 MHz'lik aralıklar" bırakacak şekilde bölündüğünü söylüyor (01:37:22). Slaytta ve tablodaki merkez frekanslarında kanal aralığı 5 MHz'dir (ör. 2.417 − 2.412 = 0.005 GHz = 5 MHz); "0.5" büyük olasılıkla dil sürçmesi ya da Whisper hatasıdır.

### 10.2 DSSS ve FHSS

Yayılmış spektrumdaki kanallar iki farklı şekilde kullanılabilir:

- **DSSS (Direct-Sequence Spread Spectrum):** Frekans bandındaki bir kanal seçilir ve iletişim o kanal üzerinden yapılır. Örneğin taraflar 7 numaralı kanal üzerinden konuşmaya karar verir. Hoca, DSSS'te verinin karşıya daha doğru ve etkili ulaşması için yapay diziler (artificial sequence) kullanılabileceğini de söyledi: örneğin ilk paket birinci, ikinci paket ikinci, üçüncü paket üçüncü dizilimden gönderilebilir.
- **FHSS (Frequency-Hopping Spread Spectrum):** İletişim ortamında bazı kanallar daha yoğun kullanılıyor olabilir. Frekans atlamalı yöntemde o an hangi kanal daha müsaitse o kanal kullanılır. Örneğin 5 numaralı kanalın yükü diğerlerinden azsa o seçilir; bir sonraki çerçeve farklı bir kanaldan gönderilebilir. Bu yaklaşımda alıcı tarafın bütün kanalları dinleyip hangi kanaldan ne geldiğini bilmesi gerekir.

<!-- BELİRSİZ: Hocanın DSSS için verdiği "yapay dizi" açıklaması altyazıda net değil; slaytta bu konuda ayrıntı yok. -->

### 10.3 Kanal seçimi ve yasal kısıtlar

Modemde 2.4 ya da 5 GHz bandı seçilir; hangi kanalın kullanılacağı ise modemin arayüzünden (firmware) ayarlanabilir. Modem standart kanalların dışında başka kanalları da destekleyebilir, ama bunların bir kısmı bazı ülkelerde yasal değildir; örneğin askerî amaçla kullanılan frekanslara müdahale edilmemesi gerekir. Hoca, çok sayıda Wi-Fi ağının bulunduğu kalabalık bir ortamda 2.4 GHz kanallarının çok yoğun olduğunu, açık kaynak özel bir firmware ile modemi farklı kanallara ayarlayan takımların daha etkili iletişim kurabildiğini anlattı.

> **Hocanın vurgusu:** "Bu kanal mantığını lütfen bilin."

### 10.4 Örtüşmeyen kanallar

Hoca protokollerin kapasitelerini, iç ve dış ortamdaki menzillerini ve örtüşmeyen kanal sayılarını içeren bir tablo gösterdi. Önemli noktalar:

- 2.4 GHz'te 1, 6 ve 11. kanallar birbiriyle örtüşmez; yani 3 örtüşmeyen kanal vardır. Bant 14 kanala çıkarılırsa 14. kanal da örtüşmeyen kanal sayılır ve sayı 4 olur.
- 802.11b ve g'de 3, 802.11a'da 11 örtüşmeyen kanal vardır. 802.11n'de bu sayı modülasyona bağlı olarak 3 ya da 11'dir.
- 802.11a 5 GHz'i, b ve g 2.4 GHz'i destekler; n hem 2.4 hem 5 GHz'te çalışabilir; ac 5 GHz'te çalışır.
- Bluetooth frekans atlamalı yayılmış spektrum kullanır ve 79 kanalı vardır (sürüm 3 için).

<!-- BELİRSİZ: Protokol tablosu 01:42:30 civarında gösterildi ama bu ana ait kare yok; tablodaki kapasite ve menzil değerleri altyazıdan okunamadı. Yukarıdaki maddeler yalnız hocanın sözlü anlattıklarıdır. -->

## 11. Protokollerin Hız ve Menzil Karşılaştırması

Slaytta iki grafik vardı (ekrandan, 01:45:00).

Soldaki grafik veri hızını (bps, 10K'dan 100M'ye logaritmik) mesafeye (feet, 10'dan 10.000'e logaritmik) göre gösteriyordu. Yukarıdan aşağıya yaklaşık olarak:

- 802.16 outdoor/indoor: en yüksek hız, geniş menzil
- 802.11 a/g (54 Mbps)
- 802.11 b (11 Mbps)
- Bluetooth ve Home RF: 1 Mbps civarı, kısa menzil
- 802.11 ve 802.11 outdoor line of sight: 1 Mbps altı, görüş hattında daha uzun menzil
- 3G: 100 Kbps civarı, çok geniş menzil
- 2G: 10 Kbps civarı, en geniş menzil

Sağdaki grafik ağ türlerini hız ve hücre yarıçapına göre sıralıyordu:

| Ağ türü | Standart |
|---|---|
| Wireless Personal Area Network (WPAN) | IEEE 802.15 |
| Wireless Local Area Network (WLAN) | IEEE 802.11 |
| Wireless Metropolitan Area Network (WMAN) | IEEE 802.16 |
| Wireless Wide Area Network (WWAN) | IEEE 802.16e / 802.20 |

Bu sıralamada yukarıdan aşağı veri hızı azalır, hücre yarıçapı 5-10 feet'ten 20-50 km'ye çıkar.

Hoca, gönderilen frekans bandı ve modülasyona göre menzilin değiştiğini, mobil şebekelerin (2G, 3G, 4G, 4.5G) kapsama bakımından en yüksek kapasitede olduğunu, Bluetooth'un bunlara göre çok daha kısa menzilli olduğunu söyledi. 802.11 görüş hattındaysa 3G baz istasyonuna yakın mesafelere bile ulaşabilir. Bu grafiklerden çıkan genel sonuç: veri gönderim hızı arttıkça menzil azalır.

## 12. Diğer Kablosuz Standartlar: Bluetooth, Zigbee, HomeRF, HiperLAN

### 12.1 Bluetooth

Slayttaki bilgiler (ekrandan, 01:50:00):

- BT (Bluetooth): IEEE 802.15.1
- 1994
- Ericsson
- Bluetooth Special Interest Group (SIG)
- 2.45 GHz (2.402-2.480 GHz)
- SSFH (Spread-Spectrum Frequency Hopping)
- 10-100 m
- 24 Mbps

Bluetooth, bugün her telefonda standart olan bir özelliktir. 1994'te Ericsson tarafından geliştirilmiş fiilî (de facto) bir standarttır; ardından IEEE tarafından standartlaştırılmıştır. Bugün Bluetooth SIG adlı grup sürümler ve modüllerle ilgili geliştirmeleri yapar. 2.45 GHz bandında yayın yapar, 79 ayrı kanalda frekans atlamalı yayılmış spektrumla iletişim kurar. 10 ile 100 metre arasında iletişim kurabilir; engel yoksa 100 metreye kadar veri gönderebilir. 24 Mbps'e kadar veri gönderilebilir, ama genelde bu kadar yüksek hıza ihtiyaç duyulmaz.

Hoca, Bluetooth'un özellikle IoT tarafında kullanıldığını, akıllı saat ve kablosuz kulaklıklarla belki Wi-Fi'dan bile daha sık kullanıldığını söyledi. Bluetooth üzerinden doğrudan video izlenmez; antenlerin gücü yüksek değildir. Hoca, telefonun kamerasını Bluetooth ile bağlı bir akıllı saatten kontrol ettiği bir örnekte görüntünün düşük çözünürlüklü ve gecikmeli geldiğini, bunun antenleri ucuza üretmek için yapılan tercihlerden kaynaklanabileceğini anlattı.

Mobil şebekelerde 3G ve 4G yaygınlaşmadan önce, internet desteği olmayan telefonlarda Bluetooth üzerinden grup mesajlaşması yapan uygulamalar vardı.

### 12.2 Piconet ve scatternet

Piconet, birden fazla Bluetooth cihazının bir araya gelerek oluşturduğu ağdır. Piconet'lerin birbirine bağlanmasıyla scatternet'ler oluşur. Hoca, bunların mobil şebekelerin konuşulmadığı eski dönemlerin yapıları olduğunu ve artık kullanılmadığını söyledi.

### 12.3 Zigbee

Hoca, günümüzün hızla IoT tarafına kaydığını, her şeyin akıllı olmaya başladığını söyledi; modeme bağlanıp uzaktan açılıp kapatılabilen akıllı ampulleri basit bir IoT örneği olarak verdi. Zigbee'nin protokol adı IEEE 802.15.4'tür. Daha düşük kapasiteli ve ucuz sensörlerle düşük hızda, düşük miktarda veri göndermeyi amaçlar ve temelde IoT için kullanılır. Örneğin otoparkta her park yerinde araç olup olmadığını okuyan sensörün bir merkeze "dolu" ya da "boş" bilgisi göndermesi gibi işlerde kullanılır. Kablosuz sensör ağlarında Zigbee sensörleri sık görülür.

> **Ders sonrası not:** Hoca Zigbee'yi "Bluetooth'un bir versiyonu" ve "altyapısı Bluetooth temelli" diye anlattı. Büyük olasılıkla doğrusu: Zigbee, IEEE 802.15.4 fiziksel ve MAC katmanları üzerine kurulu ayrı bir standarttır; Bluetooth ise 802.15.1'dir. İkisi de 802.15 (WPAN) ailesindendir ve düşük güçlü kısa menzilli iletişim için kullanılır, ama Zigbee Bluetooth'un bir sürümü değildir.

### 12.4 HomeRF ve HiperLAN

HomeRF ile HiperLAN 1 ve 2, farklı frekans bantlarında çalışan kablosuz protokollerdir. 802.11'in ve Bluetooth'un farklı sürümlerinin yaygınlaşmasıyla birlikte bugün pek kullanılmazlar.

## 13. Kablosuz Ağlara Yönelik Tehditler

Slayttaki başlıklar (ekrandan, 02:00:00):

- Eavesdropping (gizlice dinleme)
- Unauthorization Access (yetkisiz erişim)
  - Intruder (saldırgan): sending message, receiving message, changing message, forging message
  - Compromised (ele geçirilme)
  - Authentication: credential, intrusion detection
- Interference, Jamming
  - Denial of service attack

### 13.1 Dinleme

Kablosuz veri yönsüz olarak herkese gönderilir; ortamda kim varsa onu duyar. Hoca bunu, 100 kişilik bir ortamda birine "nasılsın" diye sorulduğunda herkesin duymasına benzetti: soru yalnız iki kişinin anlayacağı bir kelimeyle sorulsa bile çıkan sesler duyulur, belki anlaşılmaz ama duyulur. Mobil şebeke de Wi-Fi trafiği de dinlenebilir. Aslında mesaj zaten ortamdaki her cihaza ulaşır; cihaz paketi açıp kendisine gelmediğini görür ve bırakır. Dinlemek isteyen biri bunu rahatça yapabilir. Kablolu ağı dinlemek için ise en azından kabloya fiziksel olarak müdahale edip paralel bir hat çekmek gerekir. Bu yüzden kablosuz ağlarda ek yetkilendirme ve güvenlik önlemleri gerekir.

### 13.2 Yetkisiz erişim

Yetkisi olmayan birinin sisteme erişebilmesidir. Bazı güvenlik türlerinde verinin bazı kısımları şifrelenir, bazı kısımları şifrelenmez; şifrelenmeyen kısımlar kullanılarak yetkisiz erişim yapılabilir. Hatta giren bir saldırgan:

- hatta mesaj gönderebilir,
- hattaki mesajları okuyabilir,
- mesajları değiştirebilir,
- sahte mesaj üretebilir (forging): A'dan B'ye giden mesajı alıp onun yerine sanki A gönderiyormuş gibi başka bir mesaj gönderebilir.

Bu durumlarda ağın ya da bağlantının ele geçirilmesi (compromised), yani açığa çıkması söz konusudur. Önlem olarak kimlik doğrulamayla ilgili ek tedbirler gerekir: kimlik bilgilerinin ve anahtarların oluşturulması; gönderilen verinin dinlenip dinlenmediğini ve nasıl dinlendiğini anlamak için saldırı tespit (intrusion detection) yöntemleri; anahtarın statik olmayıp belirli sürelerde değişen dinamik bir anahtar olması.

### 13.3 Girişim ve jamming

Kanalların birbiri üzerine girişim yaptığından daha önce söz edilmişti. Gönderilen veri, istenmeden başka bir verinin üzerine binebilir. Bu bazen istenen, bazen istenmeyen bir durumdur. Hoca bunu sesle anlattı: bir konuşmacıdan daha yüksek sesle konuşan biri varsa, onun sesi ne kadar yüksekse konuşmacı o kadar az duyulur; aynı seviyede konuşurlarsa dinleyen hangisini anlamak istediğini seçebilir; daha alçak konuşursa o anlaşılmaz.

Jammer'lar bütün sinyallerin üzerine bindirerek "çok yüksek sesle bağırır"; diğerlerinin normal iletişimi birbirine ulaşmaz. Hoca, jammer bulunan bir ortamda telefon ile saat arasındaki Bluetooth bağlantısının bile koptuğunu anlattı. Bu tür işlere hizmet engelleme (Denial of Service, DoS) saldırısı denir.

> **Hocanın vurgusu:** Saldırı ya da tehdit denince yalnız veriyi dinlemek ya da değiştirip göndermek akla gelmemeli; verinin A'dan B'ye iletilememesini sağlamak da bir saldırıdır.

### 13.4 Fiziksel tehditler

Kablosuz ağın her zaman tamamen kablosuz olmadığı söylenmişti. Fiziksel tehditler arasında yıldırım, şimşek, sel gibi doğa olayları, kablosuz bağlanılan noktanın birileri tarafından bozulması ya da o noktadan sonraki düğümün kablosunun kesilmesi sayılabilir.

## 14. Kablosuz Ağlarda Güvenlik: WEP, WPA, WPA2

Slayttaki bilgiler (ekrandan, 02:05:00):

- Authentication (kimlik doğrulama)
- Encryption (şifreleme)
- Security types (güvenlik türleri)
  - Wired Equivalent Privacy (WEP): yalnız veri şifrelenir, başlık şifrelenmez; RC4; şifreleme anahtarı çok zayıf
  - Wi-Fi Protected Access (WPA): 2003 ve sonrası; Temporal Key Integrity Protocol (TKIP), kimlik doğrulama
  - WPA2 (2010): Advanced Encryption Standard (AES), Extensible Authentication Protocol (EAP)
  - 2008: TKIP güvenilmez

### 14.1 Kimlik doğrulama ve şifreleme

Ağa kullanıcı adı ve parolayla bağlanabilmek, yani kimlik doğrulama önemlidir. Bunun yanında verinin şifrelenmesi gerekir; böylece dinleyen kişi söyleneni anlayamaz. Hoca şunu vurguladı: kablosuz hat her zaman dinlenebilir; birisi Wi-Fi trafiğini dinlemek istiyorsa dinler. Önemli olan, dinlenen verinin anlaşılamamasıdır. Bazı şifreleme teknikleri (DES gibi) daha çabuk kırılabilir; AES (Advanced Encryption Standard) ile bu iş çok daha zordur.

Modemin arayüzüne girildiğinde güvenlik türü olarak WEP, WPA, WPA2 gibi seçenekler sunulur.

### 14.2 WEP

WEP yalnız çerçevelerdeki veri kısmını şifreler; çerçevenin önünde ve arkasında bulunan başlık bilgilerini şifrelemez. Bunun gerekçesi şudur: başlıkta verinin nereye gideceği yazar; o şifrelenirse verinin nereye gideceği bilinemez. Şifreleme RC4 algoritmasıyla yapılır, ama yöntem çok zayıf olduğu için dışarıdan çok kolay müdahale edilebilir ve mesajlar rahatça dinlenebilir. Bu yüzden WEP kullanılması tercih edilmez.

### 14.3 WPA

WPA (Wi-Fi Protected Access) 2003 sonrasında ortaya çıkmıştır. TKIP (Temporal Key Integrity Protocol) ile yetkilendirme ve şifreleme yapılır. Ancak TKIP'nin çeşitli zayıf yanları bulunduğu için 2008 ve sonrasında güvenilmez kabul edilmiştir. Hoca, modemde WEP ya da TKIP ayarı varsa bunun düzeltilmesi gerektiğini, çünkü trafiğin rahatça dinlenebileceğini söyledi.

### 14.4 WPA2

WPA2'de şifreleme için AES, kimlik doğrulama için EAP (Extensible Authentication Protocol) kullanılır. Kimlik doğrulamada kullanıcı kimliği ve parolası bilinerek kimlik bilgileri (credential) her seferinde yenilenir; iletişim için gereken anahtar her çerçevenin ya da oturumun sonunda yeniden alınır. Böylece anahtarın yakalanması neredeyse imkânsız hale gelir. WPA2'de de zaman zaman çeşitli sorunlar konuşulur, ama diğerlerine göre daha güvenlidir.

> **Ders sonrası not:** Slaytta ve altyazıda WPA2 için 2010 yılı veriliyor. Büyük olasılıkla WPA2 2004'te (IEEE 802.11i) tanımlanmış, 2006'dan itibaren Wi-Fi sertifikasyonu için zorunlu hale gelmiştir; 2010 tarihi bu yaygınlaşma sürecine işaret ediyor olabilir.

Hoca bu güvenlik türlerinin kişisel ağlar için olduğunu, askerî amaçlı ya da daha ciddi korunması gereken iletişimlerin güvenlik sistemlerinin farklı olduğunu belirtti.

## 15. Yerel Ağ Teknolojilerinin Karşılaştırması

Ders boyunca görülen 802.3 Ethernet, 802.4 Token Bus, 802.5 Token Ring, FDDI ve kablosuz ağlar bir tabloda artı (+) ve eksi (−) yönleriyle karşılaştırıldı (ekrandan, 02:15:00). Hoca tabloyu tek tek okumadı, ama iyi bilinmesini istedi.

**802.3 Ethernet**

- \+ Yaygın kullanım, sahip olunmuş deneyim
- \+ Basit algoritma
- \+ Basit kurulum. Yıldız ilingesinde yeni bir bilgisayar eklemek ağın çalışmasını etkilemez.
- \+ Sayısal işaretleşme (Manchester), LSB öncelikli veri iletimi
- \+ Düşük yüklerde gecikme sıfıra yakındır
- − CD donanımı örneksel
- − Yüklü çalışma durumunda veri bozulması (collision) olasılığı artar
- − Non deterministic (gerçek zamanlı uygulamalar için ideal değil)
- − Öncelik mekanizması mevcut değil
- − En az 64 baytlık çerçeveler
- − Sınırlı çerçeve büyüklüğü

**802.4 Token Bus**

- \+ Deterministic
- \+ Öncelik mekanizması (garanti edilmiş bant genişliği)
- \+ Yüklü çalışmada mükemmel sonuç
- \+ Birden fazla kanal üzerinden iletim imkânı (örneksel)
- − Örneksel yapı (modem, amplifier vs.)
- − Son derece karmaşık protokol yapısı
- − Düşük yüklerde gecikmeler artıyor
- − Fiber kullanımına müsait değil

**802.5 Token Ring**

- \+ Sayısal işaretleşme (Differential Manchester), MSB öncelikli veri transferi
- \+ Öncelik mekanizması ve 8 seviye
- \+ Rezervasyon imkânı
- \+ Yüklü çalışmada yüksek verim
- \+ İletim ortamındaki çeşitlilik
- \+ Kısa ve uzun çerçeve yapıları kullanılabilir
- \+ Deterministic
- − Monitör fonksiyonu
- − Düşük yüklerde jeton iletiminde yaşanan gecikmeler

**FDDI**

- \+ Zamana duyarlı veri iletimine öncelik verilmiştir
- \+ Çift halka kullanımı dolayısıyla çalışma sürekliliği vardır
- \+ Fiber kullanımı ile kapsadığı mesafe arttırılmıştır
- − Hız olarak ihtiyaçların gerisinde kalmak üzeredir

**WLAN**

- \+ Mobil olma kavramını getirmiştir
- \+ Fiziksel olarak kablo çekmenin mümkün olmadığı yerlerde son derece tatminkâr sonuçlar üretir
- − Sınırlı mesafe içinde çalışmaktadır
- − Kablolu ağlara nazaran iletişim hızları düşüktür

Hoca tablodan şu noktaları öne çıkardı: jetonlu yapıların en büyük avantajı, o anki bant genişliğinin kesinlikle istasyona ayrılmasıdır; Token Ring'de bunu daha da garantiye almak için rezervasyon yapılabiliyordu. Ethernet'te böyle bir garanti yoktur; istasyon veri göndermek istediğinde hattın ona kalacağı garanti değildir, bu yüzden gerçek zamanlı çalışmaya pek uygun değildir. Wi-Fi'ın güvenlik açısından zayıf yönleri vardır, ama makinenin sabit olmaması, yani mobilite, güçlü yanıdır. FDDI'de fiber altyapı sayesinde çok daha yüksek hızlara ulaşılabiliyordu.

## Örnek Sorular

**Soru 1** (ekrandan, 01:25:00; derste sözlü, 01:26:35): Üç istasyonlu DCF back-off senaryosunda istasyon 3 son çerçevesini gönderdikten sonraki ana T10 diyelim. Bu anda istasyon 1'in sayacı 46'da, istasyon 2'nin sayacı 37'de kalmıştır. T10'dan sonra kesinlikle ilk veri gönderecek istasyon hangisidir?

> **Çözüm (derste verildi):** İstasyon 3. Son gönderen istasyon olduğu için yeni bir rastgele değer seçer ve CW = 31 olduğundan bu değer en fazla 31 olabilir. İstasyon 1'in kalan değeri 46, istasyon 2'ninki 37'dir. İstasyon 3 hangi değeri seçerse seçsin sayacı ötekilerden önce sıfıra iner. Böylece çarpışmaya yol açan istasyonlar beklerken istasyon 3 art arda iki kez veri gönderme hakkı elde eder.

> **Ders sonrası not:** Hoca istasyon 3'ün seçebileceği en büyük değeri 30 olarak söyledi. CW = 31 ile seçim 0-31 aralığından yapıldığı için en büyük değer 31'dir. Sonuç değişmez, çünkü 31 < 37 < 46.

**Soru 2** (derste sözlü, 00:53:41): DCF'de SIFS süresinin DIFS süresinden kısa olmasının amacı nedir?

> **Çözüm (derste verildi):** ACK'nın gönderim önceliğinin normal veri gönderiminin önceliğinden yüksek olması içindir. SIFS kısa olduğundan alıcı, diğer istasyonlar DIFS beklemesini bitirmeden ACK'yı hatta çıkarır. SIFS, DIFS'e eşit ya da ondan uzun olsaydı başka istasyonlar ACK gönderilmeden veri göndermeye başlayabilirdi.

**Soru 3** (derste sözlü, 01:36:34): 2.4 GHz bandı (2.4000-2.4835 GHz) 5 MHz'lik kanallara ayrıldığında kaç farklı kanal olabilir?

> **Çözüm (derste verildi):** Hoca sorunun cevabını, genellikle 13 kanal (bazı ülkelerde 14) olarak verdi. Slayttaki çizimde 1-13. kanalların merkez frekansları 2.412 GHz'ten 2.472 GHz'e kadar 5 MHz arayla dizilir: $(2.472 - 2.412)/0.005 + 1 = 13$. 14. kanal 2.484 GHz'tedir ve bu düzenli aralığın dışındadır. Her kanal 22 MHz genişliğinde olduğu için kanallar örtüşür; birbiriyle örtüşmeyen kanallar 1, 6 ve 11'dir.

## Dersin Toparlaması

Bu derste kablosuz yerel ağ standardı IEEE 802.11 ele alındı. Kablosuz ortamın mobilite, roaming ve görüş hattı dışında yayılım gibi özellikleri ile sinyalin mesafenin karesiyle ters orantılı zayıflaması anlatıldı. Half-duplex antenler ve çarpışmanın konumunun bilinememesi nedeniyle kablosuzda Ethernet'teki gibi çarpışma tespiti yapılamadığı, bunun yerine CSMA/CA ile çarpışmadan kaçınıldığı gösterildi. Zorunlu erişim yöntemi DCF; DIFS, SIFS ve EIFS bekleme süreleri, rastgele back-off ve çarpışma sonrası büyüyen çekişme penceresiyle adım adım ve üç istasyonlu bir örnek üzerinden incelendi. Ardından RTS/CTS, gizli ve açıkta kalan düğüm sorunları, temel ve genişletilmiş servis alanları, 2.4 GHz kanal yapısı ve örtüşmeyen kanallar, DSSS ve FHSS, protokollerin hız-menzil karşılaştırması, Bluetooth ve Zigbee gibi diğer kablosuz standartlar konuşuldu.

Son bölümde kablosuz ağlara yönelik tehditler (dinleme, yetkisiz erişim, jamming ve DoS, fiziksel tehditler) ile WEP, WPA ve WPA2 güvenlik türleri anlatıldı ve ders boyunca görülen yerel ağ teknolojilerinin güçlü ve zayıf yönleri bir tabloda karşılaştırıldı. Hoca, anahtarlama (switching) ve IP modelinin sonraki derslerde ele alınacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
