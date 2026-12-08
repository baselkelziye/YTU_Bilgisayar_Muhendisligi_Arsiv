# Ders 4 Genişletilmiş Notu: Veri Bağı Kontrolü: Bağlantı Yönetimi, Akış Kontrolü ve ARQ Yöntemleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Veri Bağı Kontrolünün Görevleri
- 2. Bağlantı Yönetimi: Enq/Ack
- 3. Bağlantı Yönetimi: Poll/Select
- 4. Akış Kontrolü ve Tampon
- 5. Stop & Wait
- 6. Stop & Wait'te Hat Kullanım Oranı
- 7. Sliding Window
- 8. Gönderici ve Alıcı Pencereleri
- 9. Pencere Boyutu Neden $2^n - 1$?
- 10. Sliding Window'da Hat Kullanım Oranı
- 11. Hata Kontrolü: Stop & Wait ARQ
- 12. Sliding Window ARQ ve Go-Back-N
- 13. Selective Reject (Selective Repeat) ARQ
- 14. Stop & Wait mi, Sliding Window mı?
- Örnek Sorular

## 1. Veri Bağı Kontrolünün Görevleri

Önceki hafta veri bağı katmanında hata tespiti ve hatanın yerinin bulunması işlenmişti. Bu haftanın konusu, aynı katmanda akışın nasıl kontrol edildiğidir. Hata olduğunda ya da veri ulaşmadığında alıcı veriyi yeniden ister ("bunu hatalı aldım, tekrar gönder"). Gönderici de "mesajını aldım" gibi bilgilendirme mesajları alır. Dersin ana sorularından biri şudur: Bu "alındı / alınamadı" mesajlarının kendisi de ağda kaybolabilir ya da bozulabilir mi?

Slaytta veri bağı katmanının temel görevleri sıralandı (ekrandan, 00:10:00). Hoca bunları şöyle açıkladı:

- **Framing:** Gönderilecek mesaj frame'lere bölünür. Senkronizasyonu garanti altına almak için her frame'in başlangıç ve bitiş noktası belirlenir.
- **Akış kontrolü (flow control):** Gönderici çok hızlı paket gönderebiliyor, alıcı bu hızda alamıyor olabilir. Akış kontrolü iki tarafın uyumlu hızda çalışmasını sağlar ve hızlı göndericinin alıcıyı paketlere boğmasını engeller.
- **Hata kontrolü:** Hatayı anlamanın ve yerini bulmanın farklı yöntemleri görülmüştü. Tek bitlik hatalar dışında, hata olduğunda büyük oranda yeniden iletim (retransmission) istenir.
- **Adresleme:** Gönderilen paketin içine gideceği fiziksel adres yazılır. İki tarafın veri bağı katmanı paketin doğru adrese teslim edilmesinden sorumludur.
- **Bağlantı yönetimi:** Gönderici doğrudan veri yollamaz. Önce "sana mesaj göndereceğim, müsait misin?" diye sorar. Karşı taraf müsaitse bağlantı kurulur, bağlantı süresince veri frame'leri gönderilir ve karşılığında "aldım" cevapları gelir. Gönderilecek veri bitince bağlantı karşılıklı olarak sonlandırılır.

Hoca akış kontrolü için tampon (buffer) sorusunu baştan cevapladı. Alıcının tamponu vardır, ama akış kontrolü zaten bu tamponu hesaba katar. Gönderici her durumda daha hızlıysa tampon da dolar. Tampon dolunca paketler ağda kaybolmaya başlar. Alıcı kaybolan paketleri yeniden ister, gönderici aynı paketleri tekrar yollar ve ağ trafiği boşuna artar.

## 2. Bağlantı Yönetimi: Enq/Ack

Derste iki bağlantı yönetimi yöntemi görüldü. Biri noktadan noktaya (point-to-point) bağlantılar için Enq/Ack (Enquiry/Acknowledgement) yöntemidir ve WAN'larda kullanılır (ekrandan, 00:15:00). Diğeri çok noktalı (multi-point) bağlantılar için Poll/Select yöntemidir ve LAN'larda bir primary cihaz üzerinden yürür.

Enq/Ack'te yalnız iki makine birbiriyle haberleşir. Bütün kontrol bu iki makinenin içinde yapılır; arada iletişimi yönlendiren başka bir cihaz yoktur. Bir taraf mesaj gönderdiğinde karşı taraf ona mutlaka içerik göndermek zorunda değildir. Ama en azından "mesajını aldım" demelidir. Belirli bir sürede mesaj beklediği halde gelmezse "mesajın bana ulaşmadı" diye uyarmalıdır.

Bu yöntemde iki ucun eş özellikte olması beklenir. Hoca karşı örnek olarak bilgisayar ve yazıcıyı verdi: İkisi ağ üzerinden bağlıdır ve birbirine mesaj gönderir, ama kapasiteleri eşit olmadığı için bu yapıya girmezler.

Akış slayttaki zaman diyagramında gösterildi (ekrandan, 00:20:00):

```text
Gönderici                      Alıcı
   ---- ENQ ------------------->     Bağlantının kurulması
   <--- ACK --------------------
   ---- DATA ------------------>     Veri aktarımı
   <--- ACK --------------------
   ---- DATA ------------------>
   <--- ACK --------------------
        .....
   ---- EOT ------------------->     Bağlantının sonlandırılması
```

ENQ isteği "seninle iletişime geçeceğim, ne diyorsun?" anlamındadır. Karşı taraf ACK gönderirse bağlantı kurulur. NACK gönderirse "şu an seninle bağlantı kuramam" der. Bunun nedeni başka biriyle bağlantıda olması ya da işlem yükünün ağı yönetemeyecek kadar ağır olması olabilir. Bu işlemler milisaniyeler içinde olduğu için gönderici kısa süre sonra yeniden sorabilir ve karşı taraf bu sefer müsait olabilir.

Bağlantı kurulduktan sonra frame'ler gönderilir ve her biri için ACK alınır. Bağlantıyı başlatan tarafın verisi bitince EOT (End of Transmission) gönderilir. Karşı taraf bundan aktarımın bittiğini anlar.

Hoca bu diyagramın en iyi durum (best case) olduğunu vurguladı. Burada "gitmiş" demek, mesajın karşıya hatasız ulaşması demektir. Mesaj yolda koparsa alıcının bir mesaj beklemesi gerektiğinden bile haberi olmaz. Mesaj ulaşır ama hata kontrolünde hata yakalanırsa alıcı "bunu hatalı aldım, tekrar gönder" der. EOT mesajı da ulaşmayabilir. Bu durumlar dersin ilerleyen kısmında ele alındı.

## 3. Bağlantı Yönetimi: Poll/Select

### 3.1 Primary ve secondary cihazlar

Poll/Select çok noktalı bir yaklaşımdır ve genellikle LAN'larda kullanılır (ekrandan, 00:25:00). Bir primary ve birden çok secondary cihaz vardır; bütün işlem primary üzerinden yürür.

Secondary'ler "mesajım var, al" diye kendiliğinden gönderemez. Hepsi aynı anda gönderirse hatta çakışma olur. Hatta o an kimin konuşacağına primary karar verir.

- **Poll:** Primary her secondary'ye sırayla "söylemek istediğin bir şey var mı?" diye sorar. Örneğin 1 numaralı secondary 2 numaralıya bir şey söylemek istiyorsa, pollda paketi primary'ye verir ve "bunu 2'ye ilet" der. Hattın boş olup olmadığını primary bildiği için paketi 2'ye o iletir. 2'nin cevabı da 1'e doğrudan gitmez; primary bir sonraki pollda 2'ye sorduğunda cevap alınır ve 1'e iletilir.
- **Select:** Primary bir secondary ile konuşmak istediğinde ağa adresli bir select mesajı gönderir ("3 numaralı makineyle konuşacağım"). Konuşma sürdükçe hatta yalnız bu haberleşme olur.

Primary iki secondary'nin çok uzun konuştuğunu görürse araya girip yeniden poll yapabilir. Hoca bunu time division multiplexing'e benzetti: Tek bir hat vardır ve aynı anda tek iletişim yapılabilir. Bu yüzden primary diğerlerine de "senin mesajın var mı?" diye sorar, sonra yarıda kalan konuşmaya döner. WAN'da her cihaza ayrı hat çekilemediği için bu yöntem LAN'larda kullanılır.

### 3.2 Select örneği

Primary 2 numaralı makineyi select eder. Makine müsaitse ACK gönderir. Hoca müsaitliğin yalnız ağ bakımından olmadığını vurguladı: Makinede biri oyun oynuyor ya da render alıyor olabilir; bilgisayarlar boşta beklemez. O yüzden "birkaç milisaniye sonra tekrar deneyelim" cevabı da gelebilir.

Her veri gönderiminden sonra ya ACK ya da NACK beklenir. Belirli bir zaman diliminde veri gelmemişse ve EOT de gelmemişse alıcı mesajın ulaşmadığını anlayabilir. Veri ulaşmış ama hatalıysa da NACK gönderilir. Tek frame gönderilip cevap beklendiği için NACK'in hangi frame'e ait olduğu bellidir. İleride görülecek yöntemlerde çok sayıda frame art arda gider; o zaman alıcı "4 numaralı frame gelmedi" ya da "5'e kadar olanlar geldi" gibi mesajlar verir. Konuşma primary'nin EOT'u ile biter.

### 3.3 Poll örneği

Slayttaki poll örneği (ekrandan, 00:30:00):

```text
Primary <-> Secondary 1:  POLL ->        <- NACK
Primary <-> Secondary 2:  POLL ->        <- DATA
                          ACK  ->        <- EOT
Primary <-> Secondary 3:  POLL ->        <- DATA
                          ACK  ->        <- DATA
                          ACK  ->        <- DATA
                          TimeOut ->
```

1. secondary'nin söyleyecek bir şeyi yoktur ve NACK döner. 2. secondary veri gönderir, primary ACK verir ve 2. secondary EOT ile bitirir. 3. secondary çok konuşur; ayrılan süre (hocanın örneğinde 5 saniye) dolunca primary TimeOut gönderir. Pollda "söyleyecek bir şeyim yok" diyen bir cihazın aklına sonradan bir şey gelebilir. TimeOut ona da zaman ayırmak içindir.

Zaman her cihaza eşit bölünmek zorunda değildir. Ağda daha etkin olan cihazlara primary daha fazla süre ayırabilir; bunun için ayrı algoritmalar vardır.

TimeOut gelmeden önce gönderilen son DATA için ACK gönderilmemiştir. Bu yüzden 3. secondary'ye sıra yeniden geldiğinde o veriyi tekrar gönderir.

### 3.4 Soru-cevaplar

**Soru:** NACK ne anlama geliyor? **Cevap:** Non/not acknowledgement, yani "alamadım". ACK "aldım" demektir. Pollda ise NACK'in anlamı "şu an sana söylemek istediğim bir şey yok"tur. Poll'a karşı cihaz ya NACK ya da DATA ile cevap verir. Primary gelen verinin hatalı olduğunu anlarsa NACK, "o veriyi hatalı aldım, tekrar gönder" anlamına gelir. NACK başı sonu belli, özel bir frame'dir.

**Soru:** LAN'larda her zaman bu yapı mı kullanılır? **Cevap:** Hayır. Ama bu yapı kullanılacaksa LAN'da kullanılır; WAN'da her cihaza ayrı hat çekilemez.

**Soru:** Primary son veriyi aldıktan sonra ACK göndermeden TimeOut mu veriyor? Yoksa ACK gönderse 3. cihaz yeniden veri mi yollar? **Cevap:** Diyagram akış anlaşılsın diye mesajları sırayla gösteriyor. Gerçekte primary süresine bakar ve süre dolduğu anda, veri yoldayken bile TimeOut gönderir. Uç bir durum: Veri gelir, ACK gönderilir, hemen arkasından TimeOut da gönderilir. ACK TimeOut'tan önce ulaşırsa secondary yeni veri gönderir, ama bu verinin artık bir önemi yoktur. ACK hatta kaybolursa secondary aldığı veriyi onaylanmamış sayar ve sırası geldiğinde yeniden gönderir. Karşı taraf aynı veriyi iki kez alabilir. Bu yüzden ileride frame'lerin başına numara konur; alıcı kopyayı (duplicate) bu numaradan anlar.

**Soru:** Primary 2. bilgisayardan bir veri aldı ama 1'e ya da 3'e iletmedi mi? **Cevap:** Diyagramda verinin içeriği görünmüyor. Gelen verinin bir adresi vardır. Örneğin 2. secondary, "3. bilgisayar önceki zaman diliminde bana bir şey göndereceğini söylemişti, ona sorsana" diyor olabilir. Primary de bunun üzerine 3'ü poll eder. Primary 1 ile konuşmak isteseydi select yapardı.

**Soru:** Bu yapı yalnız kablolu ağlarda mı var? **Cevap:** Hayır, kablosuz yapıda da vardır. Kablosuzda da hattı doldurmamak gerekir.

**Soru:** Bu bus topolojisi mi? **Cevap:** Bus gibi düşünülebilir, ama olmak zorunda değil. Star ya da başka bir LAN topolojisi de olabilir. Diyagramdaki dikey eksenler zamanı gösterir.

**Soru:** TimeOut'tan sonra 3. bilgisayar 2. bilgisayarla konuşmak isterse 2'ye poll mu atar? **Cevap:** Secondary poll atmaz; poll'u primary yapar. Primary sırası gelince 2'yi poll eder.

Hoca poll ve select'i sınıf benzetmesiyle anlattı. Öğretmen bir öğrenciye adıyla seslenip ona bir şey söylerse bu select olur. "Söylemek isteyen var mı?" diye tek tek sorarsa poll olur. Öğrenciler birbirine doğrudan konuşamaz. Biri "hocam, arkadaşım kalemtıraşını düşürmüş" der, öğretmen de mesajı (yorum katmadan) ilgili öğrenciye iletir.

**Soru:** Neden en sonda TimeOut gönderiliyor? **Cevap:** Sınıfta çok konuşan bir öğrenci diğerlerinin hakkını yer. Öğretmen "herkes en fazla bir dakika konuşsun, sonra sana döneceğim" der. Ağda da örneğin 100 makine varsa saniye 100'e bölünür ve her makineye 10 ms ayrılır. Makine bu sürede söyleyeceğini bitiremezse kalanını bir sonraki zaman diliminde söyler. TimeOut ayrı bir frame'dir; alan makine süresinin dolduğunu bilir ve sonra kaldığı yerden devam eder.

> **Hocanın vurgusu:** Önemli olan, belirli bir sürenin olması ve TimeOut'un ayrı bir frame olmasıdır. Bu süre cihazlar için eşit olmak zorunda değildir; primary'deki algoritmalar bazı cihazlara daha fazla süre verebilir.

**Soru:** TimeOut'tan önce aldığımız son veri alınmış sayılır mı? **Cevap:** Hayır. ACK gönderilmeyen hiçbir veri alınmış sayılmaz; sıra gelince o veri yeniden gönderilir.

**Soru:** Primary select yaptıktan sonra ne tür veriler gönderir? **Cevap:** Primary de LAN'ın bir parçası olan bir makinedir ve secondary'lere göndermek istediği şeyler olabilir. Örneğin yazıcı yalnız 2 numaralı makineye bağlıysa yazdırma işi için 2 select edilir. Dağıtık sistemlerde bir makineye hesaplama işi (örneğin kripto para madenciliği) verilecekse de select yapılır ve veriler "işle, sonucu bana dön" diye gönderilir. Kesin tek bir neden söylenemez.

## 4. Akış Kontrolü ve Tampon

Slayttaki iki kavram "overwhelm" ve "buffer"dır (ekrandan, 00:50:00). Akış kontrolünün temel amacı karşı tarafı paketlere boğmamaktır. Aksi halde karşı tarafın tamponu dolup taşar, paketler ağda kaybolur ve gönderici hâlâ paket göndermeye devam eder.

Alıcı bir paketi aldıktan sonra onu hata kontrolünden geçirir, gerekirse düzeltmeye çalışır. Bu sırada yeni veri gelirse çöpe atılmaz. Geldiği sırayla tampona yerleştirilir. Tampon FIFO (first in first out) mantığıyla çalışır: İlk gelen ilk alınır, hatalı mı, kaç numaralı frame mi diye kontrol edilir.

Tampon iki tarafta da vardır. Anlatım kolaylığı için hep tek yönlü konuşulur, ama iletişim aslında karşılıklıdır. Hoca Zoom dersinin kendisini örnek verdi: Hoca öğrencilere ses ve video gönderirken öğrenciler de hocaya gönderir. Her iki taraf da karşının mesajlarını aldığını bildirir ve her iki tarafın da tamponu vardır.

Tamponun en belirgin görüldüğü yer görüntülü görüşmelerdir. Ağda sıkışıklık olunca gönderilemeyen veri göndericinin tamponunda birikir. Bağlantı düzelince bu veri bir anda gelir. Alıcı onu gerçek zamanlı hızda oynatırsa karşı taraf hep gecikmeli konuşuyor gibi olur. Bu yüzden biriken kısım, YouTube'da 2 kat hızla izler gibi hızlıca oynatılır ve gerçek zaman yeniden yakalanır.

Temelde iki akış kontrolü yöntemi vardır: Stop & Wait ve Sliding Window.

## 5. Stop & Wait

Stop & Wait'te her transfer için bir ACK gerekir (ekrandan, 00:55:00). Gönderici bir frame gönderir ve karşı taraf "mesajını aldım" diyene kadar başka bir şey göndermez.

Gönderilen mesaj karşıya hiç ulaşmazsa karşı taraf ne "aldım" ne de "hatalı aldım" diyebilir. Bu yüzden gönderici ağ bilgisine göre bir zaman aşımı (timeout) kurar. Hocanın örneğinde mesaj karşıya en fazla 15 ms'de gider, ACK da en fazla 15 ms'de döner; timeout 30 ms'ye ayarlanır. ACK 3 ms sonra da gelebilir; gelirse yeni frame gönderilir. Alıcı gürültü nedeniyle frame'in bozulduğunu fark ederse NACK gönderir. Tek frame gönderildiği için NACK'in son gönderilen frame'e ait olduğu bellidir. 30 ms içinde hiç cevap gelmezse aynı mesaj yeniden gönderilir.

Timeout olduğunda gönderici şu üç durumdan hangisinin yaşandığını bilemez:

1. Gönderilen mesaj karşıya hiç ulaşmamıştır.
2. Mesaj doğru ulaşmıştır, ama karşı tarafın ACK'sı göndericiye ulaşmamıştır.
3. Mesaj hatalı ulaşmıştır ve karşı tarafın NACK'i göndericiye ulaşmamıştır.

İkinci durumda timeout sonrası yeniden gönderilen veri bir kopyadır (duplicate). Diğer iki durumda veri zaten yeniden gönderilmek zorundaydı.

> **Ders sonrası not:** Hoca diğer iki durum için "%66'lık bir kesim" dedi (00:54:17). Bu, üç durumdan ikisi anlamında bir sayımdır. Üç durum eşit olasılıklı olmak zorunda değildir; büyük olasılıkla gerçek oran hattın hata ve kayıp oranlarına bağlıdır.

Stop & Wait'in avantajları slaytta ve anlatımda şöyle verildi:

- **Paketler küçük parçalardan oluşur.** Gönderip beklemek süresinin kısa olması ve sürekli cevap alınabilmesi için frame'ler küçük tutulur.
- **Tampon verimli kullanılır.** Tamponda en fazla bir frame bekler, böylece tampon boyutu kabaca bellidir. Sürekli gönderilen yöntemlerde birçok frame birikebilir.
- **İletim ortamı daha kısa süre meşgul edilir.**
- **Küçük paketlerde hatayla karşılaşma olasılığı düşüktür.** Ayrıca hata kontrol hesapları (örneğin CRC) paket büyüdükçe daha fazla işlem gücü ister. 8 bitlik, 32 bitlik ve 128 bitlik paketlerin kontrol maliyeti çok farklıdır.
- **LAN'da diğer cihazlara hızla süre ayrılabilir.** Poll/Select ile 5 makinelik bir LAN'da küçük paketlerle haberleşilirse diğer makineler de çabuk söz alır.

Hoca "büyük paket zaten daha çok veri taşımıyor mu, 5 küçük yerine 2 büyük paket gönderilsin" itirazını da cevapladı. Büyük paket gönderilirken TimeOut gelirse paketin bir kısmı alınmış, bir kısmı alınmamış olur ve israf büyür. Hoca yapılan analiz ve testlere göre, Stop & Wait'te diğer cihazların primary'yi bekleme süresinin sliding window'a göre biraz daha kısa olduğunu söyledi.

## 6. Stop & Wait'te Hat Kullanım Oranı

Bütün yöntemlerde hattın kapasitesinin ne kadarının kullanıldığı hesaplanır: hat kullanım oranı (line utilization rate, U). Slayttaki tanımlar şunlardır (ekrandan, 01:30:00):

- $t_{frame}$: tek bir frame'in iletim süresi. Verinin tamamı değil, örneğin 32 frame'den yalnız birinin karşıya aktarılma süresidir.
- $t_{prop}$: göndericiden alıcıya geçen süre (yayılım süresi).
- $t_{ack}$: alıcıdan ACK'nın bütün bitlerinin çıkması için geçen süre.
- $T_F = t_{frame} + t_{prop} + t_{ack} + t_{prop}$

Hoca $t_{prop}$ ile iletim süresi arasındaki farkı üniversite sınavlarındaki tren-tünel sorularına benzetti. Trenin tamamının tünelden çıkması bir süre alır; bu, frame'in bütün bitlerinin hatta çıkmasına ($t_{frame}$) benzer. Trenin başının karşıya ulaşması ise ayrı bir süredir; bu da $t_{prop}$'tur. Alıcı tarafta tamponda bekleme gibi ek süreler de olabilir.

ACK çok küçük olduğu için $t_{ack}$, diğer sürelerin yanında epsilon gibi kalır ve genellikle formüle alınmaz. Hat kullanım oranı, bir frame'in gönderim süresinin toplam döngü süresine oranıdır:

$$U = \frac{t_{frame}}{T_F} \approx \frac{t_{frame}}{t_{frame} + 2t_{prop}}$$

> **Ders sonrası not:** Hoca anlatırken "tüm geçen zamanı bir frame'i göndermek için geçen zamana bölerek" dedi (01:30:51). Doğrusu tersidir: Bir frame'in süresi toplam süreye bölünür. Aksi halde U 1'den büyük çıkardı. Slayttaki $U = 1/(1+2a)$ formülü de bu doğru tanımdan çıkar.

$a = t_{prop}/t_{frame}$ tanımlanırsa (ekrandan, 01:35:00):

$$a = \frac{t_{prop}}{t_{frame}} \quad\Longrightarrow\quad U = \frac{1}{1+2a}$$

$$t_{prop} = \frac{\text{distance}}{\text{velocity}} = \frac{d}{v}, \qquad t_{frame} = \frac{\text{frameSize}}{\text{dataRate}} = \frac{L}{R}$$

Hoca bu formülün bir tanım tercihi olduğunu, sliding window'da farklı hesaplanacağını söyledi.

### 6.1 Örnek: Stop & Wait hat kullanımı

Slayttaki örnek (ekrandan, 01:35:00):

- İki nokta arası $d = 1000$ km $= 10^6$ m.
- Veri hızı $R = 155{,}52$ Mbps $= 155{,}52 \cdot 10^6$ bit/s.
- Hattaki iletim (yayılım) hızı $v = 2 \cdot 10^8$ m/s.
- Frame boyu $L = 424$ bit. Bu, yalnız veri değil, başına ve sonuna eklenen bilgilerle birlikte frame'in toplam uzunluğudur.
- Soru: Stop & Wait akış kontrolü modunda hat kullanım oranı (U) nedir?

Hoca birimlere dikkat çekti: Süre hesabında mesafe metreye, veri hızı bit/s'ye çevrilir; kilometre saniyeye bölünmez. Ayrıca veri gönderme hızı (R) ile hattın yayılım hızı (v) farklı şeylerdir.

Hoca yöntemi verdi, sayısal işlemi küsuratlı olduğu için ayrıntılı yapmadı. Adımlar (sayısal sonuç python ile doğrulandı):

1. $t_{prop} = d/v = 10^6 / (2 \cdot 10^8) = 5 \cdot 10^{-3}$ s $= 5$ ms
2. $t_{frame} = L/R = 424 / (155{,}52 \cdot 10^6) \approx 2{,}726 \cdot 10^{-6}$ s $\approx 2{,}726\ \mu$s
3. $a = t_{prop}/t_{frame} \approx 5 \cdot 10^{-3} / 2{,}726 \cdot 10^{-6} \approx 1834$
4. $U = 1/(1+2a) \approx 1/3669 \approx 2{,}73 \cdot 10^{-4}$

Hat zamanın yaklaşık %0,027'sinde kullanılır. Uzun mesafe ve yüksek hızda Stop & Wait hattı neredeyse hep boş bırakır.

## 7. Sliding Window

### 7.1 Fikir

Stop & Wait'te hat kullanımı düşüktür (ekrandan, 01:40:00). Hattın kapasitesi yüksek olsa da tek frame gönderilip beklenir. Hoca bunu yol benzetmesiyle anlattı: 1000 km'lik (ya da 100 km'lik) bir yola tek bir araba gönderiyorsunuz. Araba karşıya varınca "vardım" diye başka bir araba geri dönüyor. Bu sırada yolun geri kalanı boştur. Arabalar birbirinin üstüne çıkmadan, 15 dakika arayla art arda yola çıkarılırsa yol çok daha verimli kullanılır. Bu sorunun cevabı sliding window yöntemidir.

Sliding window'da veri yine frame'lere bölünür, ama gönderici her frame için ACK beklemeden yeni frame gönderebilir. Frame'ler konvoy halinde gider. Alıcı her frame için ayrı ACK göndermek zorunda değildir. Tek frame için ACK gönderebileceği gibi "gönderdiğin 100 frame'i aldım" diye toplu ACK da gönderebilir. ACK beklemeden gönderilebilecek frame sayısı pencere (window) boyutuyla sınırlıdır.

Alıcının tamponu vardır. Alıcı gelen frame'leri tampona alır, teker teker kontrol eder ve örneğin "17 frame almışım" diye numaralarını söyleyerek onaylar.

### 7.2 Frame numaraları

Frame numarası bu yöntemde kritiktir. Hoca üst katmanlara da değindi: Yönlendirme (routing) üst katmanların işidir. bir şehirden Trabzon'a arabayla farklı yollardan gidilebildiği gibi, 300 frame'in her biri hat yoğunluğuna göre farklı yoldan gidebilir. Sonra gönderilen frame önce ulaşabilir. Paketi birleştirmek ve hangi frame'in eksik ya da hatalı olduğunu bilip yeniden istemek için frame numarası gerekir. Veri bağı katmanındaki numara buna hazırlıktır.

Alıcıda frame'ler gönderildiği sırayla gelmeyebilir. Bu yüzden alıcı sıralama (sorting) algoritmalarıyla frame'leri dizer, eksik olanı bulmak için arama (search) yapar.

Numara $n$ bitle ifade edilir. $n = 3$ ise $2^3 = 8$ farklı numara (0-7) verilebilir. 16 frame gönderilirse her numaradan iki frame olur. Örneğin iki tane 3 numaralı frame vardır. Alıcı "3'ü alamadım" dediğinde hangi pencerenin 3'ü kastedilir? Pencere boyutunun ve tamponların doğru ayarlanması bu yüzden önemlidir.

### 7.3 Piggybacking

Anlatımda hep tek yönlü konuşuldu, ama iletişim genelde çift yönlüdür (duplex). Frame boyu örneğin 424 bitken ACK çok küçüktür. Piggybacking, ACK ya da NACK bilgisinin karşı tarafa gönderilen veri frame'inin üzerine eklenerek gönderilmesidir. Hoca ismi, arkasına kuyruk eklenmiş bir domuz görüntüsüyle açıkladı. Bu yöntem sliding window'da vardır, Stop & Wait'te yoktur.

**Soru:** Piggybacking'i kısaca tekrar anlatır mısınız? **Cevap:** WhatsApp'ta mesaj gönderdiğinizi düşünün. Ağ yoksa mesaj sizin tamponunuzda bekler. Ağ gelince mesaj sizden çıkar ve tek tik olur. Karşıya ulaşınca, yani karşı taraf ACK gönderince çift tik olur. Karşı taraf bu arada size zaten bir metin ya da video gönderiyordur. ACK birkaç bitlik bir şeydir. Onu ayrıca göndermek yerine zaten gidecek mesajın sonuna eklemek, ağı ekstra meşgul etmemiş olur. Küçük bir mesaj da ağı bir an için meşgul eder.

**Soru:** Pencere boyutu 2 ise en fazla iki ACK mı bekleriz? **Cevap:** Hayır. Pencere 2 ise ACK gelmeden en fazla iki frame gönderilir. Karşı taraf ikisini de aldıysa tek bir ACK ile ikisini birden onaylayabilir.

**Soru:** ACK mesajın başına mı eklenmeli? **Cevap:** Başına da sonuna da eklenebilir; önemli olan veriyle birlikte gitmesidir.

**Soru:** ACK olduğunu belirten ayrı bir işaret gerekmez mi? **Cevap:** Hayır. İki tarafta da aynı veri bağı protokolü çalıştığı için aynı dili konuşurlar. Örneğin frame boyu 424 bit ise alıcı 424 bit bekler. Daha az gelir ve veri kesilirse frame hatalıdır ve yeniden istenir. Piggyback için 4 bit ekleniyorsa ve 428 bit gelirse, alıcı ACK'nın yerini ve boyunu protokolden bilir. Protokol ACK bitlerinin frame içinde dağıtılmasını da tanımlayabilir.

## 8. Gönderici ve Alıcı Pencereleri

### 8.1 Gönderici taraf

Slaytta pencere boyutu $W = 2^n - 1$ olarak verildi. $n = 3$ için $W = 2^3 - 1 = 7$'dir (ekrandan, 01:55:00). Hoca nedenin birkaç slayt sonra açıklanacağını söyledi.

Gönderilecek frame'ler 0 1 2 3 4 5 6 7 0 1 2 3 ... diye sıralanır. Başta işaretçi (pointer) pencerenin başındadır. Her seferinde aynı sayıda frame göndermek gerekmez; sayı o anki yoğunluğa ve iş yüküne göre değişir. Gönderilen frame kadar işaretçi pencere içinde ilerler.

Gönderilen frame'ler ACK gelene kadar tamponda tutulur. Gönderildiği anda silinseydi alıcı yeniden iletim istediğinde tekrar gönderilemezdi. Örneğin 0, 1, 2, 3 gönderildi ve bunlar için ACK geldi; bu frame'ler tampondan çıkarılır ve pencere kaydırılır (slide). İşaretçi yerinde kalır, yalnız pencere kayar.

Sonra 4 ve 5 gönderilirse işaretçi ilerler ama pencere kaymaz. İşaretçi en fazla pencerenin sonuna kadar gidebilir; daha fazlası için ACK beklenir. Örneğin yalnız 4 için ACK gelirse pencere bir kayar ve 4 tampondan silinir.

Bir frame veri bağı katmanında bir kez sağlıklı ulaştıysa bu katmanın sorumluluğu biter. Üst katmanlar (örneğin uygulama katmanı) aynı veriyi kendi nedenleriyle yeniden isteyebilir; örneğin güvenlik için bazı bilgiler sürekli gönderilebilir. Bu, başka bir problemdir.

### 8.2 Alıcı taraf

Alıcıda işaretçi tamponun başındadır (ekrandan, 02:00:00). Pencere boyutunu iki taraf da protokolden bilir. 0, 1, 2, 3 alınınca işaretçi bunların sonuna çekilir. Alıcı ACK 4 gönderdiği anda kendi penceresini, onayladığı frame'leri kapsayacak şekilde kaydırır.

Alıcı her frame'i alır almaz ACK göndermek zorunda değildir. Her aldığında ACK gönderseydi penceresini de her seferinde kaydırırdı. Amaç her frame için ACK göndermemektir. Frame'ler birikir, bir süre yeni frame gelmeyebilir ve alıcı bir noktada toplu onay gönderir. Bu sayı her seferinde aynı olmak zorunda değildir.

**Soru:** 0, 1, 3 geldi, 2 gelmedi; hangi ACK gönderilir? **Cevap:** Bunun için iki yöntem var: Sıra bozulduğu için reject mesajı gönderilir ya da selective reject mesajı gönderilir. Birincisinde sırayı bozan frame'den itibaren hepsi istenir, sonrakiler dikkate alınmaz. İkincisinde yalnız eksik frame istenir. Bunlar 12. ve 13. bölümlerde ele alındı.

**Soru:** Alıcı sadece ACK göndermek istediğinde mi pencereyi kaydırır? **Cevap:** Evet. ACK göndermek için de frame'leri almış olması gerekir; kafasına göre ACK gönderemez.

### 8.3 Çift taraflı örnek

Solda gönderici, sağda alıcı vardır; gri bölge penceredir.

1. Gönderici 0'ı gönderir, işaretçisini ilerletir, pencere yerinde kalır. Alıcı 0'ı alınca işaretçisini ilerletir.
2. Gönderici 1'i gönderir. Alıcı ACK 2 gönderir: "2'ye kadarki frame'lerin hepsini aldım, şimdi 2'yi gönder." Alıcı bunu gönderdiği anda kendi penceresini kaydırır.
3. ACK 2 göndericiye gelince gönderici işaretçiyi değiştirmez, pencereyi iki birim kaydırır.
4. Gönderici DATA 2'yi gönderir, alıcı ACK 3 ile cevap verir. ACK iki frame için de, tek frame için de gelebilir.
5. Gönderici 3, 4, 5'i gönderir. Alıcı tek bir ACK 6 ile "6'ya kadarki bütün frame'leri aldım, şimdi 6'yı gönder" der.

İşaretçi gönderimle, pencerenin kayması ACK ile ilgilidir.

Aradan sonra bir örnek daha verildi. Gönderici 0, 1, 2'yi gönderir ve işaretçi 3'e gelir. Alıcı ACK 3 gönderir; bu "3'ü istiyorum", yani "0, 1, 2'yi başarıyla aldım" demektir. Gönderici sonra 3, 4, 5, 6'yı gönderir. Alıcı o an yalnız 3 ve 4'ü aldıysa ACK 5 gönderir. Gönderici pencereyi 5'e kadar kaydırır, ama işaretçi 7'dedir; 5 ve 6 hâlâ onay bekler. Bunlar ulaşınca yeni bir ACK gelir, pencere kayar ve 7'den itibaren gönderime devam edilir.

## 9. Pencere Boyutu Neden $2^n - 1$?

Hoca bu slaytın asıl amacının pencere boyutunun neden $2^n$ olmadığını göstermek olduğunu söyledi (ekrandan, 02:20:00). Slayttaki akış:

```text
Gönderici                                   Alıcı
Data 0  ----------------------------------> (0 alındı)
        <---------------------------------- Ack 1
Data 1, 2, 3, 4, 5, 6, 7, 0  -------------> (8 frame = 2^3)
        <---------------------------------- Ack 1
Problem ???  (gönderici 1'i mi yeniden göndermeli, yeni 1'i mi?)
```

$n = 3$ iken pencere 8 olsaydı, gönderici Ack 1'den sonra 1'den 0'a kadar 8 frame gönderebilirdi. İki durum düşünelim:

- **Hepsi alındı:** En son 0 alındığı için alıcı "0'a kadar aldım, yeni frame 1" anlamında Ack 1 gönderir.
- **Hiçbiri alınmadı:** Hepsi kayboldu ya da bozuldu. Alıcı yine Ack 1 gönderir, çünkü hâlâ 1'i beklemektedir.

İki durumda da gönderici Ack 1 alır ve hepsinin mi alındığını yoksa hiçbirinin mi alınmadığını ayırt edemez. Pencere $2^n - 1 = 7$ olursa gönderici 1'den 7'ye kadar gönderir, 0'ı göndermez. Hepsi alınırsa Ack 0, hiçbiri alınmazsa Ack 1 gelir ve belirsizlik ortadan kalkar.

> **Hocanın vurgusu:** Buradaki önemli husus, pencere $2^n$ olsaydı karşılaşılacak problemdir. Pencere boyutu bu yüzden $2^n - 1$ seçilir.

> **Ders sonrası not:** Hoca açıklamanın sonunda "bu yüzden iki üzeri en eksi bir karışıklığa sebebiyet veriyor" dedi (02:20:13). Karışıklığa neden olan pencere boyutu $2^n$'dir; $2^n - 1$ bu karışıklığı önleyen seçimdir. Cümlenin devamı da bunu doğrular.

**Soru:** Hangi ACK'nın gönderileceği o anki duruma mı bağlı? **Cevap:** Alıcı almadığı bir frame'in ACK'sını kesinlikle gönderemez. Aldıkları tamponda bekliyor ya da henüz hata kontrolünden geçmemiş olabilir. Makine aynı anda video izleme, mesajlaşma, müzik gibi birçok ağ trafiği yürütür. Alıcı, göndericinin penceresini kaydırabilmesi için o ana kadar işlediği frame'ler için ACK gönderebilir.

**Soru:** Frame'ler neden 0'dan 7'ye kadar numaralı? **Cevap:** Örnekte $n = 3$ seçildi. 3 bitle $2^3 = 8$ numara, yani 0-7 verilebilir. Pencere boyutu 7 olur. Bunlar anlatım kolaylığı için seçilmiş örnek değerlerdir. Pencere 127 ya da daha büyük de olabilir.

## 10. Sliding Window'da Hat Kullanım Oranı

Slayttaki ifadeler şöyledir (ekrandan, 02:25:00):

- Stop & Wait'te $a = t_{prop}/t_{frame}$.
- Sliding window'da $t_{frame} = 1$ alınır, böylece $a = t_{prop}$ olur. Süreler frame süresi biriminden ifade edilir.
- $W \ge 2a + 1$ ise $U = \%100$.

Hoca bunu yine yol benzetmesiyle açıkladı. 100 km'lik yola bir araba çıkar çıkmaz arkasından diğeri çıkar. Karşı taraf hepsini aynı anda alabilir. Yol çift yönlüdür ve karşı yönden ACK'lar ya da karşının verileri gelir. Pencere örneğin 5000 ise ACK almadan 5000 araba gönderilebilir. Pencere o kadar büyüktür ki gönderilen frame'ler hattı ve döngü süresini tamamen doldurur. Hat sürekli doludur ve gönderici hâlâ gönderebilir. Bu, hattın en yüksek düzeyde kullanılmasıdır. Hoca bunun optimal bir durum olduğunu, gerçekleştirmenin kolay olmayabileceğini de ekledi.

Pencere bu kadar büyük değilse kullanım pencere boyutu oranında olur. Stop & Wait'te bir frame gönderilip beklenirken burada aynı anda $W$ frame (örneğin 7 ya da 127) gönderilebilir.

> **Ek bilgi (derste anlatılmadı):** $W < 2a + 1$ durumundaki formül slaytın derste görülen kısmında yer almıyordu. Standart kaynaklarda büyük olasılıkla $U = W/(1+2a)$ olarak verilir. $W = 1$ alınınca Stop & Wait formülü $U = 1/(1+2a)$ elde edilir.

<!-- BELİRSİZ: W < 2a+1 için U formülü slaytta gösterilmiş olabilir; kare bu kısmı göstermiyor, altyazıda yalnız "Windows size oranında" deniyor (02:26:23). -->

## 11. Hata Kontrolü: Stop & Wait ARQ

Alıcı mesajı hatalı alırsa otomatik yeniden iletim ister: ARQ (Automatic Repeat reQuest). Hata kontrolü Stop & Wait ve Sliding Window için ayrı incelenir. Sliding window'da da iki yöntem vardır: Go-Back-N ve Selective Reject.

Stop & Wait'te de frame'lerin numarası vardır: 0 ve 1. Senaryolar şunlardır:

- **Normal akış:** 0 gönderilir, alıcı ACK 1 döner ("0'ı aldım, 1'i gönder").
- **Hatalı frame:** 1 gönderilir, alıcı NACK döner ("1'i hatalı aldım, tekrar gönder"). 1 yeniden gönderilir, alıcı ACK 0 döner ("1'i aldım, 0'ı gönder"). Mod aritmetiği gereği 1'den sonraki numara 0'dır.
- **Kayıp frame:** 0 gönderilir ama karşıya hiç ulaşmaz. Ulaşmayan frame için NACK gelmez; NACK ancak ulaşmış ama hatalı bir frame için gönderilir. Timeout dolunca 0 yeniden gönderilir, ulaşırsa ACK 1 gelir.
- **Kayıp ACK** (ekrandan, 02:30:00):

```text
Gönderici                                   Alıcı
DATA 0  ----------------------------------> (alındı)
        <-----------X---------------------- ACK 1 (yolda kayboldu)
(Time out)
DATA 0 retransmission  -------------------> DATA 0 kopya alındı, son kopya silinir
        <---------------------------------- ACK 1
```

Alıcı, ACK'sının göndericiye ulaşıp ulaşmadığını bilemez. Gönderici 0'ı yeniden gönderdiğinde alıcı ACK 1'in ulaşmadığını anlar. Frame numarası olmasaydı alıcı yeniden gelen frame'in bir kopya mı yoksa yeni bir veri mi olduğunu anlayamazdı.

> **Hocanın vurgusu:** Buradaki kısım önemli. Her frame'e cevap gelen Stop & Wait'te bile 0/1 numarası, kayıp ACK sonrasında kopyaların ayırt edilmesi için gereklidir.

## 12. Sliding Window ARQ ve Go-Back-N

### 12.1 Sliding window'da hata kontrolünün farkları

Sliding window'da hata kontrolü daha karmaşıktır, çünkü gönderici onay gelmeden göndermeye devam eder. Slayttaki maddeler (ekrandan, 02:35:00):

- Pencere içindeki frame'ler alındı bilgisi olmadan gönderildiği için bazı farklar doğar.
- Gönderici ACK gelene kadar frame'leri tamponda tutar.
- Alıcıdan gelen ACK/NACK bilgisinde hangi frame için olduğunu gösteren bir numara alanı vardır. Örneğin 0-4 gönderildi, 2 gelmedi; alıcı 2'nin gelmediğini bildirebilir.
- **Receive Ready (RR):** RR 3'ten sonra RR 6 gelirse "3, 4, 5 numaralı frame'leri aldım, 6'yı bekliyorum" demektir.
- Frame'ler doğru geliyorsa alıcı onayı biriktirip bir süre sonra gönderebilir. Ama hatalı her frame alıcı tarafından hemen bildirilir: REJ (Reject) ya da SREJ (Selective Reject) ile.
- Göndericinin bir zamanlayıcısı (timer) vardır. Alıcı da belirli bir zamanda veri bekliyorsa onun da zamanlayıcısı olabilir.

Gönderici cevap alamadığında iki durum olabilir: Veri frame'i hiç ulaşmamıştır (lost data frame) ya da frame ulaşmış ama ACK kaybolmuştur (lost acknowledge frame). Gönderici bunlardan hangisinin olduğunu ayırt edemez. Birincisinde yeniden göndermek doğrudur; ikincisinde yeniden gönderim bir kopya üretir.

### 12.2 Go-Back-N: bozuk frame

1. Gönderici ACK beklemeden DATA 0'dan DATA 4'e kadar göndermeye başlar.
2. Alıcı ilk üçünü alınca RR 3 gönderir: "0, 1, 2'yi aldım, 3'ü bekliyorum." Bu sırada gönderici eşzamanlı olarak DATA 3'ü de göndermektedir.
3. 3. frame bozulur (corruption). Sonra 4 ve 5 alıcıya ulaşır.
4. Alıcı REJ 3 gönderir: "3'ten itibaren hepsini yeniden gönder." Ulaşmış olan 4 ve 5 doğru mu yanlış mı diye kontrol bile edilmez, doğrudan atılır.
5. Gönderici 3, 4, 5'i yeniden gönderir.

### 12.3 Go-Back-N: kayıp frame (sıra bozukluğu)

1. 0, 1, 2, 3 gönderilir; 0, 1, 3 ulaşır, 2 kaybolur. Bu arada 4 de gönderilmiştir.
2. Alıcı 2'nin gelmediğini, elinde 0, 1, 3 olup 2'nin olmamasından anlar ve REJ 2 gönderir.
3. Gönderici 2'den itibaren 2, 3, 4'ü yeniden gönderir.

Beş frame'in (0-4) dördü, yani %80'i ulaşmıştı. Yalnız %20'lik bir kayıp olmasına rağmen Go-Back-N'de frame'lerin %60'ı (2, 3, 4) yeniden istenir. Ulaşmış olan 3 ve 4 hesaba katılmaz.

### 12.4 Go-Back-N: kayıp RR

Slayttaki akış (ekrandan, 02:40:00):

```text
Gönderici                                   Alıcı
DATA0, DATA1, DATA2  ---------------------> 
DATA3  -----------------------------------> 
        <-----------X---------------------- RR 3 (yolda kayboldu)
DATA4, DATA5, DATA6  ---------------------> 
(Time out)
RR (Poll bit = 1)  -----------------------> ACK request for last state
        <---------------------------------- RR 7
DATA7  -----------------------------------> 
```

Pencere 7'dir. Gönderici DATA 0-6'yı sürekli gönderir. Alıcının RR 3 mesajı yolda kaybolur. Gönderici penceredeki bütün frame'leri gönderdikten sonra bir timeout süresi bekler. Hâlâ RR gelmezse P (poll) biti 1 olan bir RR gönderir: "Ne oldu, hiç cevap vermiyorsun? Bütün pencereyi gönderdim, yeni pencereye başlamam için cevap vermen lazım." Alıcı RR 7 ile "6 dahil hepsini aldım, 7'yi gönder" der ve gönderici DATA 7'yi gönderir.

Poll'a gelen RR de kaybolabilir. O zaman yine timeout beklenir ve yeniden sorulur. Hoca, protokolde örneğin "5 kez dene, hâlâ olmuyorsa bekle" gibi bir kural olabileceğini söyledi. Bu durum ağda bir çakışma (collision) ya da başka bir sorun olduğunu gösterir. Bütün RR'lerin kaybolduğu durumlar da olabilir.

**Soru:** RR neden 3'te gönderildi, neden 4'te değil? **Cevap:** Akışta 3 numaralı frame ulaşmadan önce 0, 1, 2 ulaşmıştı. 2 ulaşınca alıcı RR 3 gönderdi, yani "3'ü gönder, öncekileri aldım". 3 yalnız bir örnektir. Alıcı 5'i alınca RR 6 da diyebilirdi; bu o anki yoğunluğuna bağlıdır. Alıcı boştaysa ve başka işi yoksa her frame için RR bile gönderebilir; bu Stop & Wait'e benzer. Gönderici ise RR'yi beklemeden göndermeye devam eder. Bunun hesaplanması için arka planda ayrı yöntemler vardır.

## 13. Selective Reject (Selective Repeat) ARQ

### 13.1 Özellikler

Selective Reject'te yalnız gelmeyen ya da hatalı gelen frame istenir. 0-4 gönderilip yalnız 2 ulaşmadıysa yalnız 2 talep edilir. Slayttaki maddeler (ekrandan, 02:45:00):

- **Alıcı frame'leri sırasız alır.** Hepsini alır, sonra hangisinin eksik olduğunu bulmak için arama yapar. Arama sıralı veride daha etkilidir (hoca ikili aramayı örnek verdi), bu yüzden önce sıralama gerekir. Arama ve sıralama algoritmaları gerekir.
- **İşlem karmaşıklığı artar.**
- **Pencere küçülür:** Go-Back-N'de $W = 2^n - 1$, Selective Reject'te $W \le (2^n + 1)/2$.
- Mesaj REJ değil SREJ olarak gelir.
- Alıcı hatalı frame'den sonraki hatasız frame'leri kabul eder.
- Hatalı frame'ler yüzünden frame'ler farklı sırada gelir; kopyalar (duplicated) da oluşabilir.

Hoca pencerenin küçülmesini işlem yüküyle açıkladı. Örneğin $n = 7$ için Go-Back-N'de pencere 127 iken Selective Reject'te 64'e düşer. 64 frame'i sıralamak ve içinde aramak, 127 frame'e göre farklı işlem gücü gerektirir. Hangi eşikten sonra hangi yöntemin daha etkili olduğu ağlarda test edilerek belirlenir.

> **Ders sonrası not:** Slayttaki formüle göre $n = 3$ için $W \le (8+1)/2 = 4{,}5$, yani $W = 4$ olur; $n = 7$ için $W \le 129/2 = 64{,}5$, yani $W = 64$ olur. Büyük olasılıkla ders kitaplarında bu sınır $W \le 2^{n-1}$ diye yazılır; tam sayı olarak aynı sonucu verir.

<!-- BELİRSİZ: Hocanın n=3 için Selective Reject pencere boyutunu söylediği yer altyazıda "9 bölü 4" diye bozuk (02:43:28); slayttaki formül esas alındı. -->

Go-Back-N'de alıcı sırayla bekler: 0, 1, 2'yi aldıktan sonra 3 hatalıysa ya da gelmediyse REJ 3 der. Gönderici diğerlerini gönderse bile alıcı önce 3'ü, sonra 4'ü bekler. Selective Reject'te ise hatasız gelen bütün frame'ler alınır, sonra sıralanır.

### 13.2 Örnek: bozuk frame

0, 1, 2, 3, 4 gönderilir. 2 hatalı gelir; alıcı hata kontrolüyle bunu anlar ve SREJ 2 gönderir: "2'yi hatalı aldım." Gönderici yalnız 2'yi yeniden gönderir. 3 ve 4 zaten ulaşmış olduğu için tekrar gönderilmez. Gönderici 5 ve 6 ile devam eder.

### 13.3 Örnek: kayıp frame

Slayttaki akış (ekrandan, 02:50:00):

```text
Gönderici                                   Alıcı
DATA 0  ----------------------------------> 
DATA 1  -------------X                      (kayboldu)
DATA 2  ----------------------------------> Unordered frame
DATA 3  ----------------------------------> 
        <---------------------------------- SREJ 1
DATA 4  ----------------------------------> 
DATA 1 (Retransmit)  ---------------------> 
DATA 5  ----------------------------------> 
DATA 6  ----------------------------------> 
```

1 numaralı frame hiç ulaşmaz; 0, 2, 3 gelir. Alıcı sıra bozukluğundan 1'in eksik olduğunu anlar ve SREJ 1 gönderir. Gönderici yalnız 1'i yeniden gönderir. 0, 2, 3, 4 zaten gönderilmiş olduğu için 5 ve 6 ile devam eder.

**Soru:** Frame'ler farklı yollardan gidebiliyorsa 2 daha boş bir yoldan gidip 1'den önce varmış olamaz mı? Alıcı 1'in kaybolduğunu nasıl bilir? **Cevap:** Frame'lerin farklı yollardan gittiğini veri bağı katmanı bilmez; yönlendirme üst katmanların işidir. Alıcı sırasız gelen frame'leri kendisi sıralar ve belirli bir bekleme süresi vardır. Göndericinin frame'leri sırayla gönderdiğini bilir. Eksik frame için SREJ gönderir. Üst katmanlar bu sefer frame'i farklı bir yoldan gönderebilir ve yeni frame eskisinden önce varabilir; eski de sonra gelirse kopya oluşur. Kopyaların bir nedeni budur. Ağda çok ciddi gecikmeler olur ve pencere aşılırsa, örneğin iki farklı penceredeki aynı numaralı frame karışabilir. Ağ hiçbir zaman kusursuz çalışmaz. Üst katmanlar parçaları birleştirirken sorun görürse alt katmandan yeniden istenmesini sağlar. Veri bağı katmanı yalnız paketlerin tek tek gönderimiyle ilgilenir.

### 13.4 Örnek: kayıp RR

Slayttaki son örnek (ekrandan, 02:55:00):

```text
Gönderici                                   Alıcı
        <---------------------------------- RR0
DATA 0 ... DATA 3  -----------------------> 
        <-----------X---------------------- RR 3 (yolda kayboldu)
DATA4 .... DATA6  ------------------------> 
(Time out)
RR (P biti = 1)  -------------------------> ACK request for last state
        <---------------------------------- RR 7
DATA7  -----------------------------------> 
```

Alıcı RR 0 ile veri ister. Gönderici 0, 1, 2, 3'ü gönderir. Alıcının "3'e kadar aldım" diyen RR 3'ü yolda kaybolur. Gönderici pencere sınırını aşmadan bütün pencereyi gönderir, sonra timeout bekler ve P biti 1 olan RR ile son durumu sorar. RR 7 gelirse "7'ye kadar hepsini aldım, 7'yi gönder" anlamına gelir. Hoca slayttaki "P bir = 1" ifadesinin "P biti = 1" olması gerektiğini belirtti.

Hoca benzer bir senaryoyu da anlattı: 0-6 gönderilir ve 6 kaybolur. Alıcı cevap göndermez ya da cevabı kaybolur. Bütün pencere gönderilince gönderici P biti 1 olan RR ile sorar. Alıcı RR 0 gönderirse hiçbir şey almamış, yani gönderilenlerin hepsi kaybolmuştur. RR 6 gönderirse 6'ya kadar olanları almış ve 6'yı bekliyordur.

**Soru:** Bir karışıklık olsa, gönderici yalnız DATA 1 ve DATA 2'yi göndermişken alıcı RR 5 gönderebilir mi? **Cevap:** Hayır. Bilgisayar yöntemi doğru uygular; almadığı bir frame'i "aldım" diye bildiremez. 1 ve 2 gönderildiyse en fazla RR 3 gelir. Önceki pencereden kalan bir onay da olamaz, çünkü gönderici bir pencerenin karşıya ulaşıp ulaşmadığını öğrenmeden pencereyi ilerletmez.

**Soru:** Son slaytta RR 3 kaybolup alıcı cevap veremeden gönderici neden 6 ve sonrasını göndermeye devam etti? **Cevap:** Pencere boyutu kadar gönderebilir. Pencere 7 ise cevap gelmeden 7 frame'i tamamlayabilir, yani işaretçiyi pencerenin sonuna kadar götürebilir. Pencereden sonrasını ise gönderemez. Mutlaka "aldım" mesajını beklemesi gerekir; mesaj kaybolsa bile yeniden gelmesini bekler.

## 14. Stop & Wait mi, Sliding Window mı?

Sliding window daha iyi gibi görünse de her durumda daha iyi değildir. Alıcıdaki sıralama, arama ve selective reject işlemleri işlem süresi ister. Ağın kapasitesine bağlı olarak sliding window bazı durumlarda Stop & Wait'ten daha kötü çalışabilir. Örneğin gönderici 7 frame'lik pencerenin tamamını göndermiştir, ama alıcı frame'leri sıralayıp cevap gönderemiyordur. Bu da hat kullanımında soruna yol açar.

> **Hocanın vurgusu:** "Sliding window Stop & Wait'ten daha iyidir, artık onu kullanalım" diye bir şey yoktur. Yöntem ağ altyapısına ve ihtiyaca göre seçilir. Bu da test edilerek anlaşılır.

## Örnek Sorular

**Soru 1** (ekrandan, 01:35:00): İki nokta arasında 1000 km ($d = 10^6$ m) mesafede, 155,52 Mbps ($R = 155{,}52 \cdot 10^6$ bit/s) hızla veri iletişimi yapılıyor. Hattın iletim hızı $v = 2 \cdot 10^8$ m/s, frame boyu $L = 424$ bit. Stop & Wait akış kontrolü modunda hat kullanım oranı (U) nedir?

Derste verilen yöntem: $a = t_{prop}/t_{frame}$, $U = 1/(1+2a)$, $t_{prop} = d/v$, $t_{frame} = L/R$.

> **Çözüm (derste sayısal olarak verilmedi):** $t_{prop} = 10^6/(2\cdot10^8) = 5$ ms. $t_{frame} = 424/(155{,}52\cdot10^6) \approx 2{,}726\ \mu$s. $a \approx 1834$. $U = 1/(1+2\cdot1834) \approx 2{,}73\cdot10^{-4}$, yani yaklaşık %0,027 (python ile doğrulandı).

**Soru 2** (ekrandan, 02:20:00): Frame numaraları $n = 3$ bitle veriliyor. Pencere boyutu $2^n = 8$ seçilirse ne problem çıkar?

Derste verilen cevap: Ack 1'den sonra 1, 2, ..., 7, 0 gönderilir. Hepsi alınırsa da hiçbiri alınmazsa da alıcı Ack 1 gönderir. Gönderici iki durumu ayırt edemez. Pencere $2^n - 1 = 7$ olursa hepsi alındığında Ack 0, hiçbiri alınmadığında Ack 1 gelir.

**Soru 3** (derste sözlü, 00:53:19): Stop & Wait'te timeout dolduğunda hangi durumlar söz konusu olabilir, hangisinde yeniden gönderim bir kopya üretir?

Derste verilen cevap: (1) Frame ulaşmamıştır. (2) Frame doğru ulaşmış, ACK kaybolmuştur. (3) Frame hatalı ulaşmış, NACK kaybolmuştur. Kopya yalnız (2)'de oluşur. Stop & Wait ARQ'da 0/1 numarası sayesinde alıcı kopyayı tanır ve siler.

**Soru 4** (derste sözlü, 01:58:38): Alıcıya 0, 1 ve 3 geldi, 2 gelmedi. Alıcı ne gönderir, gönderici neyi yeniden yollar?

Derste verilen cevap: Go-Back-N'de alıcı REJ 2 gönderir ve gönderici 2'den itibaren (2, 3, 4 ...) hepsini yeniden yollar. Selective Reject'te alıcı SREJ 2 gönderir ve yalnız 2 yeniden gönderilir.

**Soru 5** (ekrandan, 02:45:00): $n = 3$ bitlik sıra numarasıyla Go-Back-N ve Selective Reject'te en büyük pencere boyutları nedir?

> **Çözüm (derste $n = 3$ için Selective Reject sonucu net verilmedi):** Go-Back-N: $W = 2^3 - 1 = 7$. Selective Reject: $W \le (2^3 + 1)/2 = 4{,}5$, yani $W = 4$.

## Dersin Toparlaması

Bu derste veri bağı katmanının bağlantı yönetimi, akış kontrolü ve hata kontrolü görevleri birlikte işlendi. Bağlantı yönetiminde, WAN'daki noktadan noktaya bağlantılar için Enq/Ack (ENQ, ACK, DATA/ACK, EOT) yöntemi görüldü. LAN'daki çok noktalı bağlantılar için de primary cihazın poll, select ve TimeOut ile hattı yönettiği Poll/Select yöntemi görüldü. Akış kontrolünde Stop & Wait'in basitliği ve küçük paket avantajları, düşük hat kullanımıyla ($U = 1/(1+2a)$) birlikte ele alındı. Sliding window bu sorunu, pencere boyutu kadar frame'i ACK beklemeden konvoy halinde göndererek çözer. Pencerenin $2^n - 1$ olması ACK belirsizliğini önler; $W \ge 2a+1$ olduğunda hat tam kullanılır.

Hata kontrolünde, Stop & Wait ARQ'da 0/1 numaralamanın kopyaları ayırt etmeye yaradığı görüldü. Sliding window'da RR, REJ ve SREJ mesajlarıyla iki yaklaşım karşılaştırıldı. Go-Back-N hatalı frame'den sonraki her şeyi atıp yeniden ister. Selective Reject yalnız eksik ya da hatalı frame'i ister, ama sıralama ve arama yükü yüzünden daha küçük pencere kullanır. Ders, yöntem seçiminin ağ altyapısına ve ihtiyaca göre test edilerek yapılması gerektiği vurgusuyla bitti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
