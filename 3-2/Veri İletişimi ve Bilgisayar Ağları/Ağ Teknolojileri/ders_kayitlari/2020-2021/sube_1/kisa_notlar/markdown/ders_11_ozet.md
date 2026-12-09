# Ders 11 Çalışma Özeti: Bağlantı Sonlandırma, Akış Kontrolü, Çökme Kurtarma ve Bant Genişliği Tahsisi

## Genel Konular

- Bağlantı sonlandırma (connection release)
  - Bağlantıyı sonlandırmak, kurmak kadar hassastır. Alttaki ağ katmanı paket kaybedebilir, geciktirebilir, çoğaltabilir; buna rağmen son pakete kadar her şey güvenilir ve sıralı teslim edilmelidir.
  - Çift yönlü (duplex) iletişim, transport katmanında iki tek yönlü akışla sağlanır. A bağlantıyı kapatmak istese bile B'den A'ya akış sürebilir.
  - Asimetrik sonlandırma: bir taraf bağlantıyı tek başına koparır. Ani bir kopuştur ve veri kaybettirebilir; DR'den sonra gelen veri teslim edilmez (ekrandan, 00:10:00).
  - Simetrik sonlandırma: iki tarafın birlikte kapatmaya karar vermesi transport katmanı tek başına çözülemez. Bu, iki ordu problemiyle (two-army problem) gösterilir (ekrandan, 00:20:00).
- İki ordu problemi
  - Vadide 3 askerlik beyaz ordu, iki yamaçta ikişer askerlik iki mavi ordu vardır (ekrandan, 00:20:00). Mavi ordular toplamda üstündür ama ancak aynı anda saldırırlarsa kazanırlar.
  - Saldırı anını ayarlamak için gönderilen haberci vadiden geçer ve yakalanabilir; hiçbir taraf mesajının ulaştığından kesin emin olamaz.
  - Ağ katmanı paketleri kasıtla kaybetmez, ama kayıp, gecikme ve çoğalma transport katmanındaki eşzamanlamayı bozar.
- Normal sonlandırma akışı
  - Host 1 DR (disconnect request) gönderir ve zamanlayıcı başlatır. Host 2 kendi DR'si ile cevap verir ve o da zamanlayıcı başlatır. Host 1 ACK gönderir, bağlantı kapanır.
  - Bu da üç mesajlık bir el sıkışmadır, ama "3-way handshake" adı bağlantı kurulumu için kullanılır.
  - Zamanlayıcılar, ağda farklı yollardan gecikerek gelen paketlerin de varmasını bekleyecek kadar uzun seçilmelidir.
- Hata durumları: zamanlayıcı ve yeniden gönderim (ekrandan, 00:25:00)
  - Son ACK kaybolur: Host 2 zaman aşımıyla bağlantıyı kapatır.
  - Host 2'nin DR'si kaybolur: Host 1 karşı tarafın DR'sini alıp almadığını bilemez, zaman aşımından sonra DR'yi yeniden gönderir.
  - Uç durum: çok sayıda DR kaybolur. Host 2 tek zaman aşımından sonra, Host 1 ise N deneme sonra bağlantıyı kapatır.
  - Hatalar ağ katmanında oluşur, transport katmanında toparlanır. Transport katmanındaki hatalar ise ancak üst katmanda (TCP/IP'de uygulama) çözülebilir.
- Hata kontrolü ve akış kontrolü
  - Hata kontrolünün temeli bağlantı katmanından gelen kayan pencere, sağlama toplamı ve yeniden gönderimdir (ekrandan, 00:40:00).
  - Akış kontrolü gönderici ve alıcıdaki tamponları yönetir. Pencere, alıcıdaki boş tampon miktarını göndericiye bildirir; böylece değişken boyutlu kayan pencere oluşur.
  - Bağlantı katmanı tek bir bağlantıyla sınırlıdır. Çok atlamalı (multi-hop) yolda uçtan uca doğruluk ve akış kontrolü için bu işler ağ ve transport katmanlarında da yapılır.
  - Parçalara transport katmanında segment, ağ katmanında paket, bağlantı katmanında çerçeve (frame) denir. İdeal durum segment = paket = çerçeve boyutudur.
- Tampon stratejileri (ekrandan, 00:50:00)
  - a) Zincirlenmiş sabit boyutlu tamponlar, b) zincirlenmiş değişken boyutlu tamponlar, c) tek büyük dairesel tampon.
  - Sabit boyutlu tamponda kullanılmayan alan kalır (iç parçalanmaya benzer).
  - Yüksek trafikte sürekli ayırma/bırakma (malloc/free) süresi sabit kalmaz ve trafiğe jitter ekler. Çözüm tamponları önceden ya da toplu (ör. 20'şer, 30'ar) ayırmaktır. Dairesel tampon idealdir ama belleği baştan ayırır.
- Akış kontrolü örneği: A'nın verisi B'nin tamponuyla sınırlıdır (ekrandan, 00:55:00)
  - Her ACK, alındı bilgisinin yanında alıcının bir sonraki turda kaç birim kabul edebileceğini (buf) taşır; pencere boyutu değişir.
  - Son satırda tampon açan ACK kaybolursa iki taraf da birbirini bekler (olası kilitlenme). Çıkış için iki tarafta da zaman aşımı gerekir.
- Çoğullama (multiplexing) (ekrandan, 01:05:00)
  - Çoğullama: birden çok transport bağlantısı tek ağ adresini paylaşır.
  - Ters çoğullama: birden çok ağ adresi tek bağlantıyı paylaşır. Bir hostun birden fazla ağ adresi olabilir.
  - Alt katmanda bağlantıların birleştirilmesi LACP (Link Aggregation Control Protocol) ile yapılır; bu, Ethernet gibi teknolojilerde MAC alt katmanının işidir.
- Çökme kurtarma (crash recovery) (ekrandan, 01:10:00)
  - Uygulama çökmeden kurtulmaya yardım etmelidir; transport katmanı tek başına yetmez, çünkü ACK gönderme ve yazma işlemi atomik değildir.
  - Göndericinin dört stratejisi (her zaman, hiç, S0'da, S1'de yeniden gönder) ile alıcının altı sırası (AC(W), AWC, C(AW), C(WA), WAC, WC(A)) karşılaştırılır. Her stratejide en az bir durum DUP ya da LOST verir.
  - Tekrarı zararsız (idempotent) işlemler sorun çıkarmaz; para çekme gibi işlemlerde çoğalma da kayıp da kabul edilemez.
- Tıkanıklık kontrolü ve istenen bant genişliği tahsisi
  - Hata kontrolü bağlantı, ağ (isteğe bağlı) ve transport katmanında; akış kontrolü üç katmanda; tıkanıklık kontrolü ağ ve transport katmanında yapılır.
  - Verim (goodput), yalnız yeni ve faydalı veriyi sayan verimdir. Sunulan yük arttıkça goodput kapasiteye asimptotik yaklaşmalı, tıkanıklık çöküşü (congestion collapse) olmamalıdır. Tıkanıklık başlayınca gecikme sonsuza doğru tırmanır (ekrandan, 01:15:00).
  - Max-min adillik: darboğaz bağlantısındaki pay akışlar arasında eşit dağıtılır, hiçbir akış aç kalmaz (starvation) (ekrandan, 01:20:00).
  - Trafik deseni değişince bant genişliği payları hızla yeni dengeye yakınsamalıdır (ekrandan, 01:25:00).
- Gönderim hızının düzenlenmesi
  - Gönderici iki nedenle yavaşlar: alıcı yavaşsa akış kontrolü, ağ yetersizse tıkanıklık kontrolü (ekrandan, 01:35:00).
  - Protokoller tıkanıklığı farklı sinyallerle algılar: XCP (kullanılacak hız), ECN'li TCP (uyarı), FAST TCP (uçtan uca gecikme), CUBIC TCP ve klasik TCP (paket kaybı) (ekrandan, 01:40:00).
  - AIMD (toplamsal artış, çarpımsal azalış) adil ve verimli noktaya yakınsar; TCP bu yüzden AIMD kullanır (ekrandan, 01:45:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- "3-way handshake" terimi bağlantı sonlandırma için kullanılmamalı
  - Sonlandırma da üç mesajla yapılır, ama terim bağlantı kurulumuyla özdeşleşmiştir. Sonlandırmaya bu adı vermek yanlış kullanım sayılır.
- Bir katmanda oluşan hata o katmanın içinde çözülemez
  - Ağ katmanındaki hatalar transport katmanında toparlanır. Transport katmanındaki sorunlar için bir üst katman gerekir.
- Zamanlayıcı değerlerinin seçimi
  - Zamanlayıcı yalnız DR'ye cevap beklemek için değildir; yolda kalan paketlerin de hedefe varmasını garanti edecek kadar uzun olmalıdır.
- Slayttaki ACK numarası ile gerçek hayattaki ACK farklı
  - Akış kontrolü örneğinde ACK, en son doğru alınan sıra numarasını gösterir (ack = 1: 0 ve 1 alındı). Gerçek uygulamalarda ACK beklenen bir sonraki sıra numarasıdır (aynı durumda ack = 2).
- Bağlantı katmanında hatasız geçen çerçeve kesin hatasız değildir
  - CRC tek bitlik hataları yakalar, ama çok bitli hataları her zaman yakalayamaz. Bu yüzden uçtan uca çapraz kontrol gerekir.
- Akış kontrolü ile tıkanıklık kontrolü karıştırılmamalı
  - Alıcı yetersizse akış kontrolü, alıcı güçlü ama ağ tıkalıysa tıkanıklık kontrolü gerekir.
- AIMD bir kontrol kuralıdır
  - Hızlı ama kaba ayar çarpımsal, ince ayar toplamsal yapılır. Tıkanıklığa hızlı tepki verip azaltır, ortalık rahatlayınca temkinli artırır.

## Kısa Tekrar Notları

- Bağlantı sonlandırma: asimetrik (tek taraf, veri kaybı olabilir) ve simetrik (iki ordu problemi, transport tek başına çözemez).
- Normal akış: DR + zamanlayıcı, DR + zamanlayıcı, ACK.
- Hata durumları: son ACK kaybı, DR kaybı, uç durum (N zaman aşımı sonra zorla kapatma).
- Akış kontrolü değişken boyutlu kayan pencere kullanır; ACK içinde "buf" alıcının boş tampon sayısını bildirir.
- Tampon kaybolan ACK nedeniyle olası kilitlenme, zaman aşımıyla çözülür.
- Tampon türleri: zincirli sabit, zincirli değişken, dairesel.
- Çoğullama: çok bağlantı, tek ağ adresi. Ters çoğullama: çok ağ adresi, tek bağlantı.
- Çökme kurtarma: ACK ve yazma atomik değil, uygulama katmanı yardım etmeli.
- Tıkanıklık kontrolü ağ ve transport katmanında yapılır.
- Goodput kapasiteye yaklaşmalı, çöküş olmamalı; tıkanıklıkta gecikme hızla artar.
- Max-min adillik: darboğazda eşit pay, starvation yok.
- Sinyaller: XCP hız, ECN uyarı, FAST gecikme, CUBIC ve TCP paket kaybı.
- AIMD: toplamsal artış, çarpımsal azalış; klasik TCP paket kaybıyla tetiklenir.

## Detaylı Açıklamalar

- Bağlantı sonlandırmanın zorluğu
  - Transport katmanı bağlantı yönelimli çalışırken alttaki ağ katmanı çoğu zaman datagram modundadır ve güvenilir değildir. Bu yüzden kapanış sırasında da son paketlerin hedefe vardığından emin olunmalıdır.
  - Sonlandırmanın ana fikri şudur: hangi taraf başlatırsa başlatsın, diğer taraf haberdar olmalı, paket göndermeyi kesmeli ve ağda farklı yollardan farklı gecikmelerle gelen paketlerin varması beklenmelidir.
  - Ekrandaki asimetrik sonlandırma örneğinde Host 1 bağlantıyı kurar (CR, ACK) ve veri gönderir. İkinci DATA yoldayken Host 2 DR gönderir; DR'den sonra gelen veri teslim edilmez ve kaybolur (ekrandan, 00:10:00).
- Normal sonlandırma ve hata durumları
  - Normal akışta Host 1'in zamanlayıcısı dolmadan Host 2'nin DR'si gelir, Host 2'nin zamanlayıcısı dolmadan Host 1'in ACK'si gelir.
  - Son ACK kaybolursa Host 2 şöyle düşünebilir: karşı taraftan DR aldım, ben de DR gönderdim, zaman aşımı doldu; gelecek paket olsaydı gelirdi. Bu yüzden zaman aşımıyla kapatır. Host 1 ise DR aldığı için açıkça kapatmıştır.
  - Host 2'nin DR'si kaybolursa Host 1 kendi DR'sinin ulaşıp ulaşmadığını bilemez. Zaman aşımında "kapatıyorum" diyemez, DR'yi yeniden gönderip süreci baştan başlatır.
  - Uç durumda (ör. kötü havada kablosuz ya da uydu bağlantısı) Host 2 bir DR almış ve kendi DR'sini göndermiştir, zaman aşımıyla gönül rahatlığıyla kapatır. Host 1 yeniden denemeye devam eder. Deneme sayısının bir üst sınırı (N) vardır; N denemeden sonra Host 1 de bağlantıyı kapatır.
- Akış kontrolünün katmanlara dağılması
  - Bağlantı katmanı adı üzerinde tek bağlantıyla sınırlıdır. Çok atlamalı yolda bağlantı katmanında akış kontrolü yapılmış olması üst katmanlarda yapılmış sayılmaz. Bu görev ağ ve transport katmanına da taşınır, uygulamaya bırakılmaz.
  - Transport katmanı uygulamaya en yakın katman olduğu için değişken boyutlu pencere orada kullanışlıdır: alıcının tamponu çoksa gönderici hızlandırılabilir. Bağlantı katmanında pencere boyutu sabittir ve sıra numarası 3 ya da 7 bitle sınırlıdır.
  - Ders sonrası not: Hoca "7'ye göre mod, 127'ye göre mod" dedi. Doğrusu 3 bitlik sıra numarasında mod 8 (en büyük pencere 7), 7 bitlikte mod 128 (en büyük pencere 127) aritmetiğidir.
- Akış kontrolü örneği (ekrandan, 00:55:00)
  - A 8 tampon ister, B ack = 15, buf = 4 ile yalnız 0-3 mesajlarına izin verir. A m0 ve m1'i gönderir, m2 kaybolur ama A bunu bilmez.
  - B ack = 1, buf = 3 ile 0 ve 1'i onaylar, 2-4'e izin verir. A m3 ve m4'ü gönderir, tamponu biter, zaman aşımında m2'yi yeniden gönderir.
  - B ack = 4, buf = 0 ile her şeyi onaylar ama A hâlâ bekler. Sonra buf = 1 ve buf = 2 ile 5 ve 6'ya izin verir. A m5 ve m6'yı gönderir, yine tıkanır.
  - Son satırda B ack = 6, buf = 4 ile 7-10'a izin verir, ama bu mesaj kaybolursa olası kilitlenme oluşur.
- Çökme kurtarma ve idempotent işlemler
  - Bir dosya sunucusuna aynı bloğun iki kez yazılması zararsızdır. Para çekme gibi bir işlemin çoğalması ise ATM'nin bir kez para verip hesaptan iki kez düşmesine yol açar. Kayıpta ise çekilen para hesaptan düşmez. Biri müşteriye, diğeri bankaya avantajlıdır; ikisi de kabul edilemez.
  - Tekrarlandığında sonucu değiştirmeyen işlemlere idempotent işlem denir. Çökme sorunu TCP/IP'de uygulama katmanında çözülmelidir (oturum katmanı uygulamanın parçası sayılır).
- Goodput ve tıkanıklık çöküşü
  - Ağda binlerce paket olabilir ama bunların %90'ı yeniden gönderimse ağ "patinaj çeker"; uygulamalar ilerlemez. Goodput bu yüzden önemlidir.
  - Kapasiteye ancak yaklaşılabilir: yönlendiriciler eşzamanlı çalışmaz, saatleri bile tam senkron değildir. ATM'de ağ genelinde ortak hücre zamanlaması olduğu için bu ideale çok yaklaşılır.
  - Gecikme grafiği, tıkanıklık başlayınca gecikmenin sınırsız arttığını gösterir; hoca bunu akmayan trafikte sürekli artan varış süresine benzetti.
- Max-min adillik örneği (ekrandan, 01:20:00)
  - A akışı R1-R2-R3 üzerinden 2/3 alır. B, C ve D akışları R4-R5 darboğaz bağlantısını 1/3'er paylaşır. B, R5'ten R2'ye geçip R2-R3'te A ile birleşir (2/3 + 1/3 = 1).
  - R4-R5 ve R2-R3 dolmuştur; buraya yeni bir akış eklenirse tıkanıklık, hatta starvation olur.
- Bant genişliğinin hızlı yakınsaması (ekrandan, 01:25:00)
  - Tek akış hattın tamamını kullanırken 1. saniyede ikinci akış başlar ve ikisi 0,5'te buluşur. 4. saniyede üçüncü akış küçük ihtiyacıyla başlar, diğer ikisi biraz iner. 9. saniyede ikinci akış durunca birinci akış hızla artar.
  - Ses için örnek: insan sesi 4 kHz kabul edilip iki katıyla örneklenir, bu tür trafik sabittir. Video konferans ya da ani trafik artışı (ör. büyük indirim günlerinde e-ticaret sitesi) ise değişkendir. Kontrol mekanizması yeterince hızlı değilse, devredeki ani impuls gibi, sistem dengesi bozulur ve tıkanıklık erken gelir.
- AIMD (ekrandan, 01:45:00)
  - İki kullanıcının bant genişliği eksenlerde gösterilir. Adillik doğrusu (fairness line) iki payın eşit olduğu 45 derecelik doğrudur, verimlilik doğrusu (efficiency line) toplamın kapasiteye eşit olduğu doğrudur; kesişimleri optimal noktadır.
  - Toplamsal değişim adillik doğrusuna paralel hareket ettirir; çarpımsal değişim orijinden geçen doğru boyunca hareket ettirir. AIMD ile nokta zikzak çizerek optimal noktaya yakınsar.
  - Klasik TCP, AIMD'yi paket kaybıyla tetikler. Reno ve Tahoe gibi sürümler artış ve azalış ayrıntılarında farklıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
