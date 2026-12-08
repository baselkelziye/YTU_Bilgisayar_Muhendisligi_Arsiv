# Ders 4 Çalışma Özeti: Veri Bağı Kontrolü: Bağlantı Yönetimi, Akış Kontrolü ve ARQ Yöntemleri

## Genel Konular

- Veri bağı katmanının temel görevleri (ekrandan, 00:10:00)
  - Framing: gönderilecek mesaj frame'lere bölünür; senkronizasyonu sağlamak için her frame'in başlangıç ve bitiş noktaları belirlenir.
  - Akış kontrolü (flow control): hızlı gönderici, daha yavaş alıcıyı paketlere boğmamalıdır. Alıcının tamponu (buffer) dolarsa paketler kaybolur, alıcı onları yeniden ister ve ağ trafiği boşuna artar.
  - Hata kontrolü: hata tespit ve düzeltme yöntemleri önceki haftalarda görülmüştü; tek bitlik hatalar dışında genellikle yeniden iletim (retransmission) istenir.
  - Fiziksel adresleme: frame'in doğru adrese teslimi iki tarafın veri bağı katmanının sorumluluğundadır.
  - Bağlantı yönetimi: veri göndermeden önce bağlantı kurulur, veri aktarılır, iş bitince bağlantı sonlandırılır.
- Bağlantı yönetimi yöntemleri
  - Enq/Ack (Enquiry/Acknowledgement): noktadan noktaya bağlantılar için, WAN'larda kullanılır (ekrandan, 00:15:00). Haberleşen iki cihazın kapasite bakımından eş olması beklenir; bilgisayar ile yazıcı bu yapıya örnek değildir.
  - Akış (ekrandan, 00:20:00): ENQ ile istek, ACK ile kabul (bağlantı kurma); DATA ve ACK çiftleri (veri aktarımı); EOT (End of Transmission) ile sonlandırma. Alıcı meşgulse ENQ'ya NACK ile cevap verebilir.
  - Poll/Select: çok noktalı bağlantılar için, LAN'larda kullanılır (ekrandan, 00:25:00). Bir primary cihaz ve birden çok secondary cihaz vardır; hattı primary yönetir.
  - Poll: primary sırayla her secondary'ye "söyleyeceğin bir şey var mı?" diye sorar. Secondary ya NACK (söyleyecek bir şeyim yok) ya da DATA ile cevap verir. Secondary'ler birbirine doğrudan değil, primary üzerinden haberleşir.
  - Select: primary bir secondary ile konuşmak istediğinde onu adresiyle seçer; secondary müsaitse ACK verir, veri aktarılır, EOT ile biter.
  - TimeOut: primary, çok uzun konuşan bir secondary'nin süresi dolunca ayrı bir TimeOut frame'i gönderir. Böylece hat diğer cihazlara da paylaştırılır. Süre her cihaz için eşit olmak zorunda değildir; primary içindeki algoritmalar belirler.
- Akış kontrolü (ekrandan, 00:50:00)
  - Amaç alıcıyı boğmamak (overwhelm) ve tampon taşmasını önlemektir. Her iki tarafın da FIFO mantığıyla çalışan bir tamponu vardır.
  - İki temel yöntem: Stop & Wait ve Sliding Window.
- Stop & Wait (ekrandan, 00:55:00)
  - Her frame için ACK beklenir; ACK gelmeden yeni frame gönderilmez.
  - Gönderici bir zaman aşımı (timeout) süresi kurar; süre içinde cevap gelmezse aynı frame'i yeniden gönderir.
  - Avantajları: paketler küçük parçalardan oluşur, tampon verimli kullanılır (tamponda en fazla bir frame bekler), iletim ortamı kısa süre meşgul edilir, küçük pakette hata olasılığı ve hata kontrolü yükü daha düşüktür.
- Hat kullanım oranı (line utilization, U)
  - $t_{frame}$: bir frame'in iletim süresi; $t_{prop}$: göndericiden alıcıya yayılım süresi; $t_{ack}$: ACK'nın bütün bitlerinin alıcıdan çıkma süresi (ekrandan, 01:30:00).
  - $T_F = t_{frame} + t_{prop} + t_{ack} + t_{prop}$; $t_{ack}$ çok küçük olduğu için ihmal edilir.
  - $a = \dfrac{t_{prop}}{t_{frame}}$, $U = \dfrac{1}{1+2a}$, $t_{prop} = \dfrac{d}{v}$, $t_{frame} = \dfrac{L}{R}$ (ekrandan, 01:35:00).
- Sliding Window (ekrandan, 01:40:00)
  - Stop & Wait'te U düşüktür. Sliding window'da gönderici belirli sayıda frame'i ACK beklemeden gönderir; frame'ler konvoy halinde gider.
  - Alıcı her frame için ayrı ACK göndermek zorunda değildir; birden çok frame'i tek ACK ile onaylayabilir.
  - Frame'ler $n$ bitlik sıra numarası taşır; $n = 3$ için $2^3 = 8$ numara (0-7) vardır.
  - Pencere boyutu $W = 2^n - 1$; $n = 3$ için $W = 7$ (ekrandan, 01:55:00).
  - Piggybacking: çift yönlü (duplex) iletişimde ACK/NACK bilgisinin, ters yönde giden veri frame'ine eklenerek gönderilmesi.
- Gönderici ve alıcı pencereleri
  - Gönderici: gönderdikçe işaretçiyi (pointer) ilerletir, ama frame'leri ACK gelene kadar tamponda tutar. ACK gelince pencere kayar ve onaylanan frame'ler tampondan silinir. İşaretçi en fazla pencerenin sonuna kadar gidebilir.
  - Alıcı: frame aldıkça işaretçiyi ilerletir; ACK gönderdiği anda kendi penceresini kaydırır (ekrandan, 02:00:00).
  - ACK $k$: "$k$'ya kadarki frame'leri aldım, şimdi $k$ numaralı frame'i bekliyorum" demektir.
- Neden $2^n$ değil de $2^n - 1$? (ekrandan, 02:20:00)
  - $n = 3$, pencere 8 olsaydı: ACK 1'den sonra 1, 2, ..., 7, 0 frame'leri gönderilir. Hepsi alınırsa da hiçbiri alınmazsa da alıcı "ACK 1" gönderir; gönderici iki durumu ayırt edemez.
- Sliding window'da hat kullanımı (ekrandan, 02:25:00)
  - $t_{frame} = 1$ alınır, böylece $a = t_{prop}$ olur. $W \ge 2a+1$ ise $U = \%100$ olur, yani hat sürekli doludur. Aksi halde U pencere boyutuyla orantılıdır.
- Hata kontrolü: ARQ (Automatic Repeat reQuest)
  - Stop & Wait ARQ: frame'ler 0 ve 1 ile numaralanır. Bir ACK kaybolursa gönderici timeout sonunda DATA 0'ı yeniden gönderir; alıcı numaradan kopya (duplicate) olduğunu anlar ve son kopyayı siler (ekrandan, 02:30:00).
  - Sliding Window ARQ (ekrandan, 02:35:00): gönderici frame'leri ACK gelene kadar tamponda tutar; ACK/NACK bilgisinde frame numarası alanı vardır; RR (Receive Ready) 3 ve RR 6 ardışık gelirse 3, 4, 5 alınmış, 6 bekleniyor demektir; hatalı frame alıcı tarafından hemen REJ ya da SREJ ile bildirilir; göndericide timer vardır (kayıp veri frame'i, kayıp ACK frame'i).
  - Go-Back-N: hatalı ya da eksik frame'den sonra gelen bütün frame'ler kontrol edilmeden atılır; REJ $k$, "$k$'dan itibaren hepsini yeniden gönder" demektir.
  - Selective Reject (Selective Repeat): yalnız hatalı ya da eksik frame (SREJ $k$) yeniden istenir; hatasız gelen frame'ler kabul edilir (ekrandan, 02:45:00).
  - Selective Reject'te frame'ler sırasız gelir; sıralama ve arama algoritmaları gerekir, işlem karmaşıklığı artar. Bu yüzden pencere küçültülür: Go-Back-N'de $W = 2^n - 1$, Selective Reject'te $W \le (2^n+1)/2$.

## Hocanın Özellikle Vurguladığı Kısımlar

- ACK gelmemiş hiçbir frame alınmış sayılmaz.
  - Poll/Select'te TimeOut'tan önce gelen son veri için ACK gönderilmemişse, secondary sırası geldiğinde o veriyi yeniden gönderir.
- Frame numaraları kopyaları ayırt etmek içindir.
  - Stop & Wait'te bile 0/1 numarası olmasaydı, ACK kaybolduğunda yeniden gönderilen frame'in kopya olduğu anlaşılamazdı.
- Timeout sonunda gönderici üç durumu ayırt edemez.
  - Frame hiç ulaşmamış olabilir; frame doğru ulaşmış ama ACK kaybolmuş olabilir; frame hatalı ulaşmış ve NACK kaybolmuş olabilir. İkinci durumda yeniden gönderim kopya üretir.
- Pencere boyutunun $2^n - 1$ olmasının nedeni ACK belirsizliğidir.
  - Hoca bunu "burada anlatılmaya çalışılan önemli husus" olarak işaretledi.
- Sliding window her zaman Stop & Wait'ten iyi değildir.
  - Alıcıdaki sıralama/arama yükü ve ağ altyapısı bazı durumlarda Stop & Wait'i daha mantıklı kılar; ihtiyaca göre test edip seçmek gerekir.
- Alıcı almadığı bir frame için ACK gönderemez.
  - Ama aldığı frame'ler tamponda beklerken o ana kadar işlediklerini onaylayabilir.

## Kısa Tekrar Notları

- Veri bağı kontrolü: framing, akış kontrolü, hata kontrolü, adresleme, bağlantı yönetimi.
- Enq/Ack: noktadan noktaya, WAN; ENQ → ACK → DATA/ACK ... → EOT.
- Poll/Select: çok noktalı, LAN; primary sorar (poll) ya da seçer (select); NACK = söyleyecek bir şeyim yok; TimeOut ile süre paylaştırılır.
- Stop & Wait: her frame için ACK; timeout ile yeniden gönderim.
- $a = t_{prop}/t_{frame}$, $U = 1/(1+2a)$, $t_{prop} = d/v$, $t_{frame} = L/R$.
- Sliding Window: $W$ frame ACK beklemeden gönderilir; $W = 2^n - 1$; toplu ACK; piggybacking.
- ACK $k$ / RR $k$: $k$'dan öncekiler alındı, $k$ bekleniyor.
- $W \ge 2a+1$ ise $U = \%100$.
- Stop & Wait ARQ: 0/1 numaralama ile kopya tespiti.
- Go-Back-N: REJ $k$ → $k$'dan itibaren hepsi yeniden gönderilir.
- Selective Reject: SREJ $k$ → yalnız $k$ yeniden gönderilir; $W \le (2^n+1)/2$.
- Pencere dolup cevap gelmezse timeout sonrası RR (P biti = 1) ile alıcının son durumu sorulur.

## Detaylı Açıklamalar

- Enq/Ack ve Poll/Select akışları
  - Enq/Ack'te bağlantıyı başlatan taraf ENQ gönderir. Karşı taraf ACK ile kabul eder ya da NACK ile reddeder; ret, başka bir bağlantı ya da yüksek işlem yükü gibi nedenlerle olabilir. Bu işlemler milisaniyeler içinde olduğu için gönderici kısa süre sonra yeniden deneyebilir. Veri aktarımında her DATA frame'ine bir ACK gelir. Göndereceği veri biten başlatıcı taraf EOT gönderir.
  - Poll örneği (ekrandan, 00:30:00): primary 1. secondary'ye POLL gönderir, NACK alır. 2. secondary'ye POLL gönderir, DATA alır, ACK verir ve 2. secondary EOT ile bitirir. 3. secondary'ye POLL gönderir; DATA/ACK çiftleri sürer, son DATA'dan sonra primary TimeOut gönderir. Son DATA'nın ACK'sı gönderilmediği için o veri bir sonraki pollda yeniden gönderilir.
  - Hocanın sınıf benzetmesi: öğretmen bir öğrenciye adıyla seslenip bir şey söylerse bu select, "söylemek isteyen var mı?" diye tek tek sorarsa bu poll olur. Öğrenciler birbirine doğrudan konuşamaz, mesajı öğretmen iletir. Çok konuşan öğrenciye "bir dakikan doldu, herkesi dinleyip sana döneceğim" demek TimeOut'a karşılık gelir.
  - Poll/Select bus topolojisine bağlı değildir; star ya da başka bir LAN topolojisinde, kablosuz yapıda da olabilir. WAN'da her cihaza ayrı hat çekmek mümkün olmadığı için bu yaklaşım LAN'larda kullanılır.
- Stop & Wait ve hat kullanımı
  - Gönderici ağ parametrelerinden en kötü durumu tahmin eder. Hocanın örneğinde tek yön en fazla 15 ms sürüyorsa ACK en geç 30 ms'de gelmelidir; timeout 30 ms'ye kurulur.
  - $t_{prop}$ ile iletim süresi arasındaki farkı hoca tren-tünel benzetmesiyle anlattı: $t_{frame}$ bütün bitlerin hatta çıkması için gereken süre, $t_{prop}$ ise bir bitin karşı tarafa ulaşma süresidir.
  - Örnek (ekrandan, 01:35:00): $d = 1000$ km $= 10^6$ m, $R = 155{,}52$ Mbps, $v = 2\cdot10^8$ m/s, $L = 424$ bit. $t_{prop} = 10^6 / (2\cdot10^8) = 5$ ms; $t_{frame} = 424 / (155{,}52\cdot10^6) \approx 2{,}726\ \mu s$; $a \approx 1834$; $U = 1/(1+2a) \approx 2{,}73\cdot10^{-4}$ (yaklaşık %0,027). Hoca yalnız yöntemi anlattı; sayısal sonuç python ile hesaplandı.
  - Hocanın yol benzetmesi: 1000 km'lik yola tek araba gönderip "vardım" haberi gelene kadar beklemek yolu boş bırakır. Arabaları aralıklarla art arda göndermek (konvoy) sliding window fikridir.
- Sliding window ayrıntıları
  - Gönderici tarafta (ekrandan, 01:55:00) 0, 1, 2, 3 gönderilince işaretçi 3'ün sonuna gelir, pencere yerinde kalır. Bu dört frame için ACK gelince pencere kayar ve frame'ler tampondan silinir. Yalnız 4 için ACK gelirse pencere bir kayar. Tampondan silmek için ACK beklenir; çünkü alıcı yeniden iletim isteyebilir.
  - Alıcı tarafta (ekrandan, 02:00:00) 0-3 alınınca işaretçi 4'ün önüne gelir. ACK 4 gönderildiğinde alıcı penceresi kayar. Alıcı her frame için ACK göndermek yerine biriktirip toplu onaylayabilir.
  - Çift taraflı örnekte DATA 0 ve 1'den sonra ACK 2, DATA 2'den sonra ACK 3, DATA 3-4-5'ten sonra tek ACK 6 gönderilir. İşaretçi gönderimle, pencere kayması ACK ile ilgilidir.
  - Piggybacking'i hoca WhatsApp'taki tek/çift tik ile anlattı. Çift tik, karşı tarafın ACK'sı gelince konur. Karşı taraf zaten mesaj gönderiyorsa ACK'yı ayrı göndermek yerine o mesajın içine eklemek ağı daha az meşgul eder. ACK'nın frame'deki yeri ve boyu protokolde tanımlı olduğu için ayrı bir işarete gerek yoktur.
- ARQ örnekleri
  - Go-Back-N, bozuk frame: 0, 1, 2 alınır, RR 3 gönderilir; 3 bozulur, 4 ve 5 gelir ama atılır; REJ 3 gönderilir; gönderici 3, 4, 5'i yeniden yollar.
  - Go-Back-N, kayıp frame: 0, 1, 3 gelir, 2 gelmez; alıcı sıra bozukluğundan 2'nin eksik olduğunu anlar ve REJ 2 gönderir; 2, 3, 4 yeniden gönderilir. Beş frame'in %80'i ulaşmışken %60'ı yeniden istenmiş olur.
  - Go-Back-N, kayıp RR (ekrandan, 02:40:00): $W = 7$, DATA 0-6 gönderilir, RR 3 yolda kaybolur. Pencere bitince timeout beklenir, sonra P biti 1 olan RR ile son durum sorulur. RR 7 gelir ve DATA 7 gönderilir. Protokol belirli sayıda (örneğin 5) denemeden sonra vazgeçebilir.
  - Selective Reject (ekrandan, 02:50:00): DATA 1 kaybolur, 2 sırasız gelir; SREJ 1 gönderilir; gönderici yalnız 1'i yeniden yollar ve 5, 6 ile devam eder. Bozuk gelen 2 için de SREJ 2 ile yalnız 2 yeniden gönderilir.
  - Selective Reject'te kayıp RR örneği (ekrandan, 02:55:00): RR 3 kaybolur; pencere bitip timeout dolunca RR (P biti = 1) gönderilir; RR 7 gelince DATA 7 gönderilir. Slaytta "P bir = 1" yazıyordu; hoca bunun "P biti" olması gerektiğini söyledi.
- Ders sonrası notlar
  - Hoca hat kullanımını anlatırken "toplam süreyi bir frame'in gönderim süresine bölüyoruz" dedi (01:30:51); doğrusu tersidir: $U = t_{frame}/T_F$. $t_{ack}$ ihmal edilince bu, $U = 1/(1+2a)$ verir.
  - Hoca pencere örneğinin sonunda "bu yüzden $2^n - 1$ karışıklığa neden oluyor" dedi (02:20:13); karışıklığa neden olan pencere boyutu $2^n$'dir, $2^n - 1$ bu karışıklığı önler.
  - Hoca $n = 3$ için Selective Reject pencere sınırını söylerken ifade altyazıda anlaşılmıyor (02:43:28). Slayttaki formüle göre $W \le (8+1)/2 = 4{,}5$, yani $W = 4$ olur. Hocanın $n = 7$ için verdiği 127'den 64'e düşme örneği de bu formülle uyumludur. Büyük olasılıkla ders kitaplarında bu sınır $2^{n-1}$ olarak yazılır; tam sayı olarak aynı sonucu verir.
  <!-- BELİRSİZ: Hocanın n=3 için Selective Reject pencere boyutunu söylediği yer altyazıda "9 bölü 4" diye bozuk (02:43:28); slayttaki formül esas alındı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
