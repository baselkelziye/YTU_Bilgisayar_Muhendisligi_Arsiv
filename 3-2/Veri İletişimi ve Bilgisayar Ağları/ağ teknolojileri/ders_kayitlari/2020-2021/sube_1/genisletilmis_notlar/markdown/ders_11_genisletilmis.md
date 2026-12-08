# Ders 11 Genişletilmiş Notu: Bağlantı Sonlandırma, Akış Kontrolü, Çökme Kurtarma ve Bant Genişliği Tahsisi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bağlantı Sonlandırma: Sorun ve Asimetrik Sonlandırma
- 2. Simetrik Sonlandırma ve İki Ordu Problemi
- 3. Normal Sonlandırma Akışı ve Zamanlayıcılar
- 4. Sonlandırmada Hata Durumları
- 5. Hata Kontrolü ve Akış Kontrolü
- 6. Tampon Stratejileri
- 7. Akış Kontrolü Örneği
- 8. Çoğullama ve Ters Çoğullama
- 9. Çökme Kurtarma
- 10. Transport Katmanında Tıkanıklık Kontrolü
- 11. İstenen Bant Genişliği Tahsisi
- 12. Gönderim Hızının Düzenlenmesi ve AIMD
- Örnek Sorular
- Dersin Toparlaması

Bu ders, iki hocanın birlikte yürüttüğü ortak bir derstir. Slaytların bir kısmını bir hoca, bir kısmını diğeri anlattı. Diğer hocanın anlattığı bölümlerin sesi kayda büyük ölçüde girmemiştir. Bu bölümlerde not, ekrandaki slayttan ve kayıtta duyulan ek yorumlardan kurulmuştur. Slaytlar Tanenbaum ve Wetherall'ın *Computer Networks* (5. baskı) kitabının transport katmanı bölümündendir.

## 1. Bağlantı Sonlandırma: Sorun ve Asimetrik Sonlandırma

Bir önceki derste bağlantı kurulumu (connection establishment) ve üç yönlü el sıkışma (3-way handshake) işlenmişti: bağlantı üç mesajla başlatılıyordu. Bu derste bağlantının sonlandırılmasına (connection release) geçildi.

Bağlantının sonlanması, başlatılması kadar önemli ve hassas bir konudur. Transport katmanı burada bağlantı yönelimli çalışır, alttaki ağ katmanı ise çoğu zaman datagram modunda çalışır ve güvenilir değildir. Paketler kaybolabilir, gecikebilir, çoğalabilir (duplicate). Buna rağmen gönderici taraftan çıkan paketler, son paket de dahil, düzgün, güvenilir ve sıralı şekilde karşıya aktarılmalıdır. Yani bağlantıyı kapatırken de en son çıkan paketlerin hedefe vardığından emin olmak zorundayız.

Bir başka nokta: A hostundaki uygulama B hostundaki uygulamayla konuşurken, özel bir durum yoksa iletişimin çift yönlü (duplex) olduğu varsayılır. Ama transport katmanı bu çift yönlü iletişimi iki tane tek yönlü (uniplex) akışla sağlar: biri A'dan B'ye, diğeri B'den A'ya. Bu yüzden A bağlantıyı kapatmak istediğinde B'den A'ya akış hâlâ sürebilir; bunu engelleyen hiçbir şey yoktur. Tersi de geçerlidir.

Buradan sonlandırmanın temel fikri çıkar: hangi taraf başlatırsa başlatsın, diğer taraf bağlantının sonlanacağından haberdar olmalı, paket göndermeyi kesmeli ve ağ katmanında hâlâ yolda olan, farklı yollardan farklı gecikmelerle gelecek paketlerin hedefe varması beklenmelidir.

Ekrandaki ilk slayt şunu söyler (ekrandan, 00:10:00):

- Temel sorun, sonlandırma sırasında güvenilirliği sağlamaktır (key problem is to ensure reliability while releasing).
- Asimetrik sonlandırma (bir tarafın bağlantıyı koparması) anidir ve veri kaybettirebilir (abrupt and may lose data).

Slayttaki zaman diyagramı şöyledir:

```text
Host 1                         Host 2
  | ---- CR ----------------------> |
  | <--------------------- ACK ---- |
  | ---- DATA --------------------> |
  | ---- DATA ------ - - - - - - -> X   (teslim edilmez)
  | <--------------------- DR ----- |
  "No data are delivered after a disconnect request"
```

Bağlantı kurulduktan sonra Host 1 veri gönderir. İkinci DATA yoldayken Host 2 bağlantıyı kesmek için DR (disconnect request) gönderir. DR'den sonra gelen veri teslim edilmez; bu veri kaybolur. Hoca, istemci (client) de sunucu (server) de bağlantıyı kapatabilir dedi; ama "bağlantıyı kapattım, sonrası beni ilgilendirmez" demek bu ani kopuşa denk gelir. Slayttaki "abrupt" kelimesindeki "ab-" ekini "abnormal" kelimesindekiyle ilişkilendirip aklınızda tutabilirsiniz: bir şeylerin sağlıklı olmadığını anlatır. Düzgün yönetilmezse Host 1'den Host 2'ye ya da tersine paket kaybetme olasılığı çok yüksektir.

## 2. Simetrik Sonlandırma ve İki Ordu Problemi

Simetrik sonlandırmada iki taraf "bağlantıyı karşılıklı kapatalım" diye anlaşır. Slayta göre iki tarafın birlikte kapatmaya karar vermesi transport katmanı tarafından tek başına sağlanamaz (ekrandan, 00:20:00). Hoca bunun genel bir ilkeye dayandığını söyledi: bir katmanı etkileyen hata durumları o katmanın içinde çözülemez; çözüm bir üst katmanda olmalıdır. Bu, işin doğasında olan bir şeydir.

Bu durumu anlatan klasik örnek iki ordu problemidir (two-army problem). Slayttaki çizimde vadide üç askerlik beyaz ordu (White army), iki yamaçta ikişer askerlik iki mavi ordu (Blue army #1 ve #2) vardır (ekrandan, 00:20:00). Mavi ordular toplamda dört kişidir, beyazlardan sayıca üstündür. Ama bu üstünlük ancak iki mavi ordu aynı anda saldırırsa işe yarar; tek tek saldıran ordu üçten az olduğu için yenilir. Saldırı anını eşzamanlamak için mesajlaşmaları gerekir, ancak haberci vadiden geçer ve beyazlar tarafından görülür. Böylece eşzamanlama sağlanamaz.

> **Ek bilgi (derste anlatılmadı):** Problemin özü şudur: her onay mesajı da kaybolabileceği için, son mesajı gönderen taraf onun ulaştığından hiçbir zaman emin olamaz. Bu yüzden sonlu sayıda mesajla iki tarafın kesin olarak ortak karar verdiğini garanti eden bir protokol yoktur.

Hoca örneği şöyle bağladı: ağ katmanı transport katmanına ait paketleri düşman gözüyle, bilerek kaybetmez. Ama paketler gecikir, kaybolur, yanlış yere gider, çift gelir ya da farklı gecikmelerle gelir. Bu da transport katmanındaki eşzamanlamaları ve simetrik yapıları bozar. Kâğıt üzerinde A ile B "bağlantıyı şu anda, milisaniyesine kadar aynı anda kapatıyoruz" diye anlaşabilir gibi görünür, ama böyle bir şey yoktur. Çözüm, ağ katmanının sorunları bilinerek üretilmelidir.

## 3. Normal Sonlandırma Akışı ve Zamanlayıcılar

Normal sonlandırma sırası şöyledir:

- Host 1 bir DR gönderir ve bir zamanlayıcı (timer) başlatır. Bu DR'nin makul bir süre sonra Host 2'ye varmasını ve Host 2'nin kendi DR'si ile cevap vermesini bekler.
- Host 2 kendi DR'sini gönderir ve o da bir zamanlayıcı başlatır. Çünkü gönderdiği DR'ye Host 1'den onay (acknowledgement) bekler.
- Host 1, Host 2'nin DR'sini kendi zamanlayıcısı dolmadan alır ve ACK gönderir. Host 2 ACK'yi kendi zamanlayıcısı dolmadan alır. Bağlantı sonlanır.

Her şey düzgünken, paket kaybı ve ek gecikme yokken bağlantı yine üç mesajla sonlanır. Bu da bir el sıkışmadır, ama bu kez "başlatalım" için değil "sonlandıralım" için yapılır.

> **Hocanın vurgusu:** "3-way handshake" terimi hep bağlantı kurulumuyla ilişkilendirildiği için bağlantının sonlandırılması için bu terimi kullanmayın; yanlış kullanmış olursunuz. Ama sonlandırmada da üç mesaj olduğunu bilin.

Hoca burada bir soru sordu: Bu zamanlayıcılar yalnız DR'nin karşıya belirli sürede gitmesini ve cevap üretilmesini sağlamakla kalmaz; değerleri başka neyi garanti edecek kadar uzun seçilmelidir? Cevap: ağ katmanında hâlâ aktarılmakta olan, farklı yollardan ve farklı gecikmelerle gelen paketlerin de hedefe (Host 1'den Host 2'ye ve tersine) varmasını. "Paket kaybolmayacak" dediğimiz için bunu aklımızda tutmamız gerekir.

## 4. Sonlandırmada Hata Durumları

Önceki akış "mutlu senaryo"dur (happy path). Slayttaki üç senaryo ise hata durumlarının zamanlayıcı ve yeniden gönderimle (timer and retransmission) nasıl ele alındığını gösterir (ekrandan, 00:25:00).

### 4.1 Son ACK kaybolur

```text
Host 1                                   Host 2
Send DR + start timer   --- DR --->
                        <--- DR ---      Send DR + start timer
Release connection
Send ACK                --- ACK ---> (Lost)
                                         (Timeout) release connection
```

Host 1'den Host 2'ye DR gitmiş, Host 1'in zaman aşımı içinde Host 2'nin DR'si gelmiştir. Ama Host 1'in ACK'si yolda kaybolur ve Host 2'nin zaman aşımı içinde gelmez. Gerçek uygulamalarda işi garantiye almak için yeniden deneme (retry) mekanizması kullanılır. En yalın haliyle Host 2 şöyle düşünebilir: "Host 1'den bana DR geldi, ben de ona gönderdim. Ondan bana artık ekstra paket kalmamıştır. Zaman aşımım doldu; gelecek paket olsaydı gelirdi. Daha fazla beklemeye ya da yeniden denemeye gerek yok." Böylece bağlantı Host 2 tarafında zaman aşımıyla, Host 1 tarafında ise DR'nin gelmesiyle açıkça (explicit) sonlanır.

### 4.2 DR kaybolur

```text
Host 1                                   Host 2
Send DR + start timer   --- DR --->      Send DR & start timer
            (Lost) <--- DR ---
(Timeout) send DR
+ start timer           --- DR --->      Send DR & start timer
Release connection      <--- DR ---
Send ACK                --- ACK --->     Release connection
```

Host 2'nin gönderdiği DR kaybolur. İlk senaryodan farkı şudur: kendisine DR gelmediği için Host 1, Host 2'nin kendi DR'sini alıp almadığını bilemez. Belki aldı ve cevabı kayboldu, belki hiç almadı. Bu yüzden "zaman aşımı doldu, kapatıyorum" diyemez; süreci yeniden başlatmalıdır. DR'yi yeniden gönderir ve zamanlayıcıyı başlatır. Ağdaki sorun bu sırada düzelmişse Host 2 DR ile cevap verir, zamanlayıcısını başlatır ve zaman aşımı dolmadan Host 1'den ACK gelir. ACK gelmeseydi ne olacağının cevabı ilk senaryodadır.

### 4.3 Uç durum: çok sayıda DR kaybolur

```text
Host 1                                   Host 2
Send DR + start timer   --- DR --->      Send DR & start timer
            (Lost) <--- DR ---
(Timeout) send DR
+ start timer           --- DR ---> (Lost)
   ...                                   (Timeout) release connection
(N Timeouts) release connection
```

Ağ o kadar kötüdür ki (hocanın örneğiyle kablosuz ya da uydu bağlantısı, fırtına, kötü hava) paketlerin çoğu kaybolur. Host 1 DR gönderir, cevap gelmez, zaman aşımında yeniden gönderir; bu kez kendi DR'si de gitmez. Host 2 ise bir DR almıştır, yani Host 1'in bağlantıyı kapatmak istediğinin farkındadır. Kendi DR'sini de göndermiştir. Bu yüzden ilk senaryodaki gibi zaman aşımından sonra kendi tarafında bağlantıyı gönül rahatlığıyla kapatabilir.

Host 1 ise Host 2'nin ne yaptığını bilemediği için ikinci senaryoya döner ve DR + zamanlayıcıyı tekrar tekrar dener. Bunun bir üst sınırı olmalıdır; sonsuza kadar denenemez. N deneme (ör. üç ya da beş) sonunda hâlâ bir şey gelmiyorsa Host 1 de "daha fazla uğraşmanın imkânı yok" deyip bağlantıyı kapatır. Böylece iki taraf açısından da bağlantı kapanmış olur.

Hoca bu hata durumlarının tamamının ağ katmanında oluştuğuna, ağ katmanının bunları düzeltmek için hiçbir şey yapmadığına ve bütün tedbirlerin transport katmanında alındığına dikkat çekti.

> **Hocanın vurgusu:** Bir katmanda oluşan hata, o katmanın üstünde değerlendirilip düzeltilmelidir. Ağ katmanındaki hatayı transport katmanında toparladık. Transport katmanında oluşacak sorunları ise transport katmanında toparlama şansımız yok; bunun için üstteki katman, TCP/IP'de uygulama katmanı gerekir.

## 5. Hata Kontrolü ve Akış Kontrolü

Slayt iki temel fikri verir (ekrandan, 00:40:00):

- Hata kontrolünün temeli, bağlantı katmanından bilinen, sağlama toplamı (checksum) ve yeniden gönderim kullanan kayan penceredir (sliding window).
- Akış kontrolü (flow control) gönderici ve alıcıdaki tamponlamayı yönetir.
  - Sorun, verinin ağa/ağdan ve uygulamaya/uygulamadan farklı zamanlarda gitmesidir.
  - Pencere, alıcıdaki kullanılabilir tampon miktarını göndericiye bildirir.
  - Bu, değişken boyutlu bir kayan pencere oluşturur.

<!-- BELİRSİZ: Bu slaytın asıl anlatımı diğer hocaya aittir ve sesi kayıtta yoktur (yaklaşık 00:36-00:39); aşağıdaki açıklamalar kayıtta duyulan ek yorumlardandır. -->

Hoca bu slayta şu yorumu ekledi: bağlantı katmanı (data link layer) adı üzerinde tek bir bağlantıyla (link) sınırlıdır. Oysa topoloji dediğimizde çok atlamalı (multiple hop) bir yapıdan söz ederiz. Tek atlamada bağlantı katmanında yapılan iş yeterlidir. Ama çok atlamada, bağlantı katmanında akış kontrolü yapmış olmamız üst katmanlarda da yapılmış olduğunu garanti etmez. Bu yüzden akış kontrolü ağ katmanına ve transport katmanına da taşınır. Bir yerde de durmak gerekir: bu sorumluluğu uygulamaya vermek anlamlı değildir. Sonuç olarak akış kontrolü üç katmana bölünmüştür ve üçünde de yapılır. Hata kontrolü için de aynısı geçerlidir: iki nokta arasında doğruluğun garanti edilmesi, çok atlamalı bir yolda uçtan uca doğruluğun garantisi değildir.

Hata kontrolünü düzgün yapabilmek, yani hatayı tespit ettiğimiz anda en hızlı şekilde müdahale edip en az kayıpla kurtulabilmek için mutlaka kayan pencere kullanmak zorundayız. Bilgi bir bütün olarak gönderilemez; uygulamadan çıkan mesaj parçalara bölünür:

- Transport katmanında bir pencereye göre bölünen parçaya segment,
- ağ katmanında paket,
- bağlantı katmanında çerçeve (frame) denir.

İdeal durum segment boyutu = paket boyutu = çerçeve boyutu olmasıdır. Böylece arada birleştirme, parçalama ve yeniden bütünleştirme dertleriyle uğraşılmaz.

Transport katmanı TCP/IP protokol takımında uygulama katmanının hemen altındadır ve uygulamaya yakındır. Bu yüzden akış kontrolünü kolaylaştırmak için orada değişken boyutlu kayan pencere kullanmak faydalıdır. Alıcının daha çok tamponu varsa göndericinin hızı artırılabilir. Bağlantı katmanında ise pencere boyutu hep aynıydı ve sıra numarası 3 ya da 7 bitle tanımlanıyordu; transport katmanında pencere değişebilir, daha esnektir.

> **Ders sonrası not:** Hoca sıra numaraları için "7'ye göre mod, 127'ye göre mod" dedi. Doğrusu, 3 bitlik sıra numarası mod 8, 7 bitlik sıra numarası mod 128 aritmetiğiyle çalışır; 7 ve 127 bu durumlarda (Go-Back-N için) en büyük pencere boyutlarıdır.

### 5.1 Soru-cevap: bağlantı katmanında sorun yokken neden genel olarak sorun olabilir?

**Soru:** Bağlantı katmanında sorun olmamasına rağmen genelde sorun olabileceği söylendi. Daha iyi canlanması için bir örnek verilebilir mi?

**Cevap:** Bu soruyu önce diğer hoca cevapladı (sesi kayıtta yok). Ardından ders hocası şunu ekledi: bağlantı katmanında daha çok tek bitlik hatalar değerlendirilir ve hataların patlama (burst) halinde geldiği varsayılır; ideal koşullarda aynı çerçevede iki ya da daha fazla patlama olmamalıdır. Ama olduğunda, bir bit çevrilmesi (bit flip) hatası başka bir bit çevrilmesi hatasıyla tamamen örtülebilir. CRC'nin başarısı derecesine bağlıdır ve yüzde yüz değildir: tek bitlik hataların tamamını bulur, iki bitlik hataların bir kısmını bulur, üç bitlik hataları fark edebilir ya da etmeyebilir. Bu yüzden bir çerçevenin bir bağlantının bir ucundan öbür ucuna hatasız gitmiş görünmesi, yüzde yüz hatasız olduğu anlamına gelmez. Uçtan uca çapraz kontrol (cross control) bu yüzden gereklidir.

<!-- BELİRSİZ: Hoca CRC başarısı için "99.98" gibi bir oran söyledi; hangi CRC derecesi ve hangi hata türü için olduğu altyazıdan anlaşılmıyor. -->

## 6. Tampon Stratejileri

Slayt, farklı tampon stratejilerinin verimlilik ile karmaşıklık arasında bir denge kurduğunu söyler (ekrandan, 00:50:00):

- a) Zincirlenmiş sabit boyutlu tamponlar (chained fixed-size buffers): Her TPDU sabit boyutlu bir tampona konur; kısa TPDU'larda tamponun bir kısmı boş kalır.
- b) Zincirlenmiş değişken boyutlu tamponlar (chained variable-size buffers): Tampon boyutu TPDU'ya göre değişir.
- c) Tek büyük dairesel tampon (one large circular buffer): TPDU 1, 2, 3, 4 art arda tek bir tampona yazılır; sonda kullanılmayan alan kalır.

<!-- BELİRSİZ: Bu slaytın asıl anlatımı diğer hocaya aittir ve sesi kayıtta yoktur (yaklaşık 00:47-00:50). -->

Hoca, sabit boyutlu tamponlarda kalan boş alanın işletim sistemlerindeki iç parçalanmadan (internal fragmentation) başka bir şey olmadığını hatırlattı. Ardından şu noktayı ekledi:

Ağ trafiği düşükse tamponların, sabit boyutlu ya da değişken boyutlu olsun, gerektikçe ayrılıp (allocation) bırakılması (deallocation) büyük sorun değildir. Ama trafik artıyorsa en kötü senaryolardan biri şudur: tamponu ayırırsınız, kullanırsınız, bırakırsınız; tekrar ayırır, kullanır, bırakırsınız. Senaryo düzgün görünür ama arkada bir sorun vardır. Programlama dillerinden hatırlarsanız bu ayırma heap alanında, sonuçta malloc ve free ile yapılır. İlk tamponu ayırma süreniz ile arada pek çok malloc/free yapıldıktan sonra n'inci tamponu ayırma süreniz aynı değildir. Boş alanın bulunması, işletim sistemlerindeki sıkıştırma (compaction) mantığı ya da dinamik bellek ayırmadaki çöp toplama (garbage collection) ile boş alanların kullanılabilir bir bütüne dönüştürülmesi derken ayırma süresi doğrusal olmaktan çıkar. Yüksek trafik altında bu doğrusal olmama daha da artar ve paket işleme gecikmeleri değişir. Böylece trafiğe yapay olarak titreşim (jitter) eklenmiş olur; sebebi tamamen tampon ayırma ve bırakma sürelerinin eşit olmamasıdır. Düşük trafikte bunu fark etmezsiniz bile.

Yüksek trafikte çözüm ya tamponları önceden ayırmak ya da ayırma/bırakmayı gruplar halinde (chunk chunk), örneğin 20'şer ya da 30'ar tampon birden yapmaktır. Böylece jitter 20'ye, 30'a bölünür ve görünmez hale gelir. En sağdaki çözüm (dairesel tampon) en ideal olanıdır, ama orada da en değerli kaynaklardan biri olan bellek baştan ayrılmış olur; bu unutulmamalıdır.

## 7. Akış Kontrolü Örneği

Slaytın başlığı: "A'nın verisi B'nin tamponuyla sınırlıdır" (ekrandan, 00:55:00). Tablo şöyledir (B'nin tamponundaki hangi sıra numaralarının yer ayırdığı yanda gösterilir):

| No | Yön | Mesaj | B'nin tamponu | Açıklama |
|---:|:---:|---|---|---|
| 1 | A → B | request 8 buffers | — | A 8 tampon ister |
| 2 | B → A | ack = 15, buf = 4 | 0 1 2 3 | B yalnız 0-3 mesajlarına izin verir |
| 3 | A → B | seq = 0, data = m0 | 0 1 2 3 | A'nın 3 tamponu kaldı |
| 4 | A → B | seq = 1, data = m1 | 0 1 2 3 | A'nın 2 tamponu kaldı |
| 5 | A → B (kayıp) | seq = 2, data = m2 | 0 1 2 3 | Mesaj kayboldu ama A 1 tamponu kaldığını sanıyor |
| 6 | B → A | ack = 1, buf = 3 | 1 2 3 4 | B 0 ve 1'i onaylar, 2-4'e izin verir |
| 7 | A → B | seq = 3, data = m3 | 1 2 3 4 | A'nın 1 tamponu kaldı |
| 8 | A → B | seq = 4, data = m4 | 1 2 3 4 | A'nın tamponu bitti, durmalı |
| 9 | A → B | seq = 2, data = m2 | 1 2 3 4 | A zaman aşımına uğrar ve yeniden gönderir |
| 10 | B → A | ack = 4, buf = 0 | 1 2 3 4 | Her şey onaylandı ama A hâlâ bloke |
| 11 | B → A | ack = 4, buf = 1 | 2 3 4 5 | A artık 5'i gönderebilir |
| 12 | B → A | ack = 4, buf = 2 | 3 4 5 6 | B bir yerde yeni bir tampon buldu |
| 13 | A → B | seq = 5, data = m5 | 3 4 5 6 | A'nın 1 tamponu kaldı |
| 14 | A → B | seq = 6, data = m6 | 3 4 5 6 | A yine bloke |
| 15 | B → A | ack = 6, buf = 0 | 3 4 5 6 | A hâlâ bloke |
| 16 | B → A (kayıp) | ack = 6, buf = 4 | 7 8 9 10 | Olası kilitlenme (potential deadlock) |

Tablodaki izin aralıkları şu kuralla okunur: izin verilen sıra numaraları "ack + 1" den başlar ve "buf" kadardır. Örneğin 2. satırda ack = 15; sıra numaraları büyük olasılıkla 4 bitlik (mod 16) düşünüldüğünde bir sonraki numara 0'dır, buf = 4 ile 0-3'e izin verilir. 6. satırda ack = 1, buf = 3 ile 2, 3 ve 4'e; 12. satırda ack = 4, buf = 2 ile 5 ve 6'ya; 16. satırda ack = 6, buf = 4 ile 7-10'a izin verilir (ara adım eklendi).

<!-- BELİRSİZ: Tablonun satır satır anlatımı diğer hocaya aittir ve sesi kayıtta yoktur (yaklaşık 00:54-01:00); aşağıdaki vurgular ders hocasının ek yorumlarıdır. -->

> **Hocanın vurgusu:** Her sene benzer bir karışıklık olur. Gerçek hayat uygulamalarında ACK, beklenen bir sonraki sıra numarasını gösterir. Bu slayttaki akışta ise ACK en son doğru alınanı gösterir. Yani burada "ack = 1", 1 de dahil olmak üzere doğru aldım demektir; gerçek hayatta bunun karşılığı "ack = 2", yani "2'yi bekliyorum" olur. Bunu unutmayın.

Son satırdaki kilitlenmeden çıkılabilmesi için, yeri geldiğinde A tarafında ve B tarafında zaman aşımlarının devreye girmesi gerekir.

Hoca bir noktaya daha dikkat çekti: ACK mesajıyla yalnız onay gönderilmez; akış kontrolü açısından bir sonraki turda ne kadar bilgi kabul edilebileceği de gönderilir. Tablodaki buf değerinin 0, 1 ya da 2 olması buna denk gelir. B "sıfır bilgi kabul edebilirim" derken iki adım sonra "iki bilgi kabul edebilirim" der; en son kaybolan mesajda ise dört bilgi kabul edebileceğini söyler. Yani pencere boyutu değişir; daha önce söylenen değişken boyutlu pencere budur.

## 8. Çoğullama ve Ters Çoğullama

Slayt, transport ve ağ katmanı arasında oluşabilecek iki paylaşım türünü verir (ekrandan, 01:05:00):

- Çoğullama (multiplexing): birden çok bağlantı tek bir ağ adresini paylaşır. Şekilde 4. katmandaki dört transport adresi 3. katmandaki tek bir ağ adresine iner ve tek bir yönlendirici hattından (router line) çıkar.
- Ters çoğullama (inverse multiplexing): birden çok adres tek bir bağlantıyı paylaşır. Şekilde tek bir transport adresi 3. katmandaki üç ağ adresine dağılır ve üç ayrı hattan aşağı iner.

<!-- BELİRSİZ: Slaytın asıl anlatımı diğer hocaya aittir ve sesi kayıtta yoktur (yaklaşık 01:02-01:03). -->

Ders hocası ters çoğullamaya şu yorumu ekledi: ters çoğullamayı düzgün yapabilmek için ağ katmanında bu bağlantıları bir grup, bir bütün olarak, birleştirerek (aggregate) tanımlamak gerekir. Birinci öncelik, hangi bağlantı üzerinden gönderildiyse cevabın da aynı bağlantı üzerinden gelmesidir; o bağlantıdan gelemiyorsa diğerinden gelir ve bunun da yönetilmesi gerekir. Bunu alt katmanda LACP (Link Aggregation Control Protocol) yapar. LACP şu anki konunun parçası değildir: ağ katmanının altında, ortam erişim denetimi (MAC, medium access control) alt katmanının parçasıdır ve Ethernet ve benzeri teknolojiler için geçerlidir. Ama mantık aynıdır: yukarıdan aşağıya ters çoğullama yapabilmek gerekir, çünkü bir hostun birden fazla ağ adresi olabilir ve bunu engelleyen hiçbir şey yoktur.

## 9. Çökme Kurtarma

Slaytın ana fikri şudur: uygulama, çökmeden (crash) kurtulmaya yardım etmelidir. Transport katmanı tek başına başarısız olabilir, çünkü onay gönderme (A, ack) ve yazma (W, write) işlemi birlikte atomik değildir (ekrandan, 01:10:00).

Slayttaki tablo, gönderen hostun stratejisi ile alıcı hostun olay sırasının her birleşiminde protokolün sonucunu verir. Alıcı stratejileri iki gruptur: önce ACK sonra yaz (AC(W), AWC, C(AW)) ve önce yaz sonra ACK (C(WA), WAC, WC(A)).

| Gönderen stratejisi | AC(W) | AWC | C(AW) | C(WA) | WAC | WC(A) |
|---|---|---|---|---|---|---|
| Always retransmit | OK | DUP | OK | OK | DUP | DUP |
| Never retransmit | LOST | OK | LOST | LOST | OK | OK |
| Retransmit in S0 | OK | DUP | LOST | LOST | DUP | OK |
| Retransmit in S1 | LOST | OK | OK | OK | OK | DUP |

OK: protokol doğru çalışır. DUP: protokol çift (duplicate) mesaj üretir. LOST: protokol bir mesajı kaybeder.

> **Ek bilgi (derste anlatılmadı):** Tanenbaum'un gösteriminde A onay gönderilmesini, W uygulamaya yazılmasını, C çökmeyi gösterir; parantez içindeki olay çökme nedeniyle gerçekleşmez. S0, göndericinin yanıt bekleyen segmenti olmadığı durumu; S1 ise bir segmentin onay beklediği durumu gösterir. Tablonun her satırında en az bir DUP ya da LOST bulunduğu için, transport katmanının kendi içinde her çökme sırasında doğru çalışan bir strateji yoktur.

<!-- BELİRSİZ: Tablonun ayrıntılı anlatımı diğer hocaya aittir ve sesi kayıtta yoktur (yaklaşık 01:05-01:09). Diğer hocanın dosya sunucusu örneği verdiği ders hocasının sözünden anlaşılıyor; ayrıntısı kayıtta yok. -->

Ders hocası çoğalmanın neden sorun olabileceğini şöyle açıkladı. Dosya sunucusu örneğinde aynı bloğu bir daha yazmak zararsızdır: "çifte kavrulmuş" olur, o kadar. Ama bunun bir para çekme işlemi (transaction) olduğunu düşünün. Müşteri ATM'den 500 lira çekti, ATM parayı verdi, bankadaki bakiyeden 500 lira düşülmesi gerekiyor. Burada çoğalma ("always retransmit" mantığı yüzünden) olursa ATM 500 lira vermesine rağmen hesaptan 1000 lira düşebilir. Kayıp (lost) da kabul edilemez: hesaptan 500 lira çektiniz ama bu arka taraftaki kayda yansımadı, hesabınızda o 500 lira hâlâ görünüyor. Bir senaryo müşteriye, diğeri bankaya avantajlıdır; ikisi de kabul edilemez.

Bazı işlemler art arda n kez yapılsa bile tutarsızlığa yol açmaz, tutarlılık (consistency) açısından sorun çıkarmaz. Bunlara idempotent işlem (idempotent transaction) denir. Para çekme gibi işlemlerde ise aynı işi n kez tekrarlarsanız aynı işi n kez yapmış olursunuz ve kötü sonuç alırsınız.

Bu sorunun transport katmanının bir üst katmanında çözülmesi gerekir. OSI modelinde bu oturum (session) katmanının işi olurdu; ama TCP/IP protokol takımında oturum katmanı uygulama katmanının parçası sayıldığı için çözüm uygulama katmanındadır.

## 10. Transport Katmanında Tıkanıklık Kontrolü

Tıkanıklık (congestion) kontrolü daha önce ağ katmanında uzun uzun işlenmişti; slaytta da "previous" diye bu hatırlatılır. Ama tıkanıklık kontrolünü aynı zamanda transport katmanında da yapmak gerekir. Ağ katmanı olaya paket bazında, belki akış bazında bakar. Transport katmanı ise uygulamanın hemen altındadır. Ağ katmanını konuşurken de söylendiği gibi, uygulamanın paket gönderme hızının azaltılması ya da durdurulması gerekir ve uygulama bunu bilmelidir. Bu yüzden tıkanıklık kontrolü yalnız ağ katmanında bırakılmaz.

Hoca üç kontrol türünün katmanlara dağılımını şöyle özetledi:

| Kontrol | Bağlantı katmanı | Ağ katmanı | Transport katmanı |
|---|---|---|---|
| Hata kontrolü | Evet | Bazen (yapılmayabilir) | Mutlaka |
| Akış kontrolü | Evet | Evet | Evet |
| Tıkanıklık kontrolü | Hayır | Evet | Evet |

Bağlantı katmanında neden tıkanıklık kontrolü yapılmadığının cevabı: bağlantı katmanındaki akış kontrolü, o bağlantıdaki tıkanıklık kontrolüne eşittir. Gönderici ile alıcının mantıksal alıp verme hızları birbirine eşitlendiğinde o bağlantıda hem teoride hem pratikte tıkanıklık oluşma olasılığı yoktur. Ama bağlantılar art arda gelip topoloji atlama atlama (hop by hop) genişlediğinde tıkanıklık kontrolünün ağ ve transport katmanında yapılması gerekir.

## 11. İstenen Bant Genişliği Tahsisi

### 11.1 Goodput ve tıkanıklık çöküşü

İstenen bant genişliği tahsisi (desirable bandwidth allocation), öngörülen uygulamaları ve topolojinin yapısını tatmin edecek bir bant genişliği dağıtımıdır. Burada daha önce tanımlanan goodput kavramı önemlidir: goodput, throughput'un kaliteli, anlamlı olanıdır. Birim zamanda bir şey yapıyorum ama yalnız yeniden gönderimden doğan paketleri gönderiyorsam bunun büyük bir anlamı yoktur; patinaj çekiyorum demektir. Uygulamalar ilerlemez, paketlerin devamı gelmez. Ağa baktığımda binlerce paket görürüm, muhteşem görünür; ama bunların %10'u yeni, %90'ı yeniden gönderimdir. İstenen durum ise paketlerin %95'inin, hatta %99'unun yeni olmasıdır.

Slayttaki sol grafik (ekrandan, 01:15:00):

- Yatay eksen: sunulan yük (offered load, paket/s), yani saniyede ağa ve dolayısıyla transport katmanına aktarılmak üzere verilen paketler.
- Dikey eksen: goodput (paket/s), gerçekten teslim edilenler.
- Kesikli yatay çizgi: kapasite (capacity). Her topolojinin bir en büyük kapasitesi vardır, bunu geçme şansımız yoktur; geçtiğimizde tıkanıklık olur.
- "Desired response" eğrisi kapasiteye asimptotik yaklaşır. "Congestion collapse" eğrisi ise belli bir yükten sonra aşağı düşer. Gri dairenin içi, kararın verildiği, tıkanıklığın başladığı bölgedir.
- Alt yazı: tıkanıklık başlayınca goodput yükten daha yavaş artar.

Önemli olan, tıkanıklıktan dolayı çökme yaşamamak, en büyük kapasiteye güzelce, asimptotik biçimde yaklaşmaktır. Kapasitenin tam kendisine hiçbir zaman ulaşılamaz. Üç beş atlamalı, her şeyin senkron çalıştığı çok küçük bir yapıda bu sağlanabilir; ama atlama atlama ilerlerken asenkron ilerleriz. ATM'nin (Asynchronous Transfer Mode) çözmeye çalıştığı şeylerden biri budur: ağın tamamında ortak bir hücre zamanlaması (cell timing) uygulanır, bütün anahtarlar aynı anda bir hücreyi girişten çıkışa aktarır ve yukarıdaki düz çizgiye neredeyse ulaşılır. Bizim konuştuğumuz topolojilerde ise yönlendiricilerin mikrosaniye bazında saatlerinin senkron olması bir yana, normal saatleri saniye bazında senkron olsa bile iyidir; bunun için NTP gibi bir eşzamanlama çalıştırılır. Bu yüzden kapasiteyi düz bir çizgi halinde sağlamak imkânsızdır, ona ancak yaklaşılabilir.

Sağdaki grafik aynı olayı gecikmeyle gösterir (ekrandan, 01:15:00): yatay eksen sunulan yük, dikey eksen gecikme (saniye). Tıkanıklığın başlangıcında (onset of congestion, gri daire) gecikme keskin biçimde artmaya başlar ve dikey kesikli çizgiye doğru sonsuza gider. Çünkü paketler kaybolur, aktarılamaz, çöpe atılır (yük atma, load shedding). Bu durumdan kesinlikle kaçınılmalıdır. Hoca bunu akmayan trafikte dur kalk ilerlemeye benzetti: harita uygulaması varış süresini 50 dakika, 51, 53, 55 diye sürekli artırır ve nerede duracağını bilemezsiniz. Buradaki durum aynıdır, yalnız araçlar yerine paketler vardır.

Bant genişliğini artırmak altyapıyı değiştirmek demektir: yönlendiricilerin işlem gücü, belleği, bağlantı ve fiziksel katman teknolojileri değişir. Ne yaparsanız yapın bir üst seviyeye çıkarırsınız; 1 Gb'ten 10'a, 25'e, 40'a, 50'ye, 100'e. Standart bitince yine başlangıç noktasına dönülür: eldeki bant genişliğini hakkaniyetli (fair) biçimde, kimseyi özellikle kayırmadan ihtiyaca göre dağıtmak gerekir.

> **Ders sonrası not:** Hoca "şu anda 100 Gb üzeri yok diyelim" dedi. Büyük olasılıkla 200 ve 400 Gb Ethernet de 2017'de standartlaşmıştır (IEEE 802.3bs); hocanın asıl vurgusu, bant genişliğinin sonsuz artırılamayacağıdır.

### 11.2 Max-min adillik

Slayt: adil kullanım bütün akışlara bant genişliği verir (aç kalma yok); max-min adillik darboğazdan eşit pay verir (ekrandan, 01:20:00). Örnek topolojide altı yönlendirici (R1-R6) vardır; soldaki A, B, C, D sağdaki A, B, C, D'ye gider.

- A akışı R1-R2-R3 üzerinden 2/3 kullanır.
- B, C ve D akışları R4'ten R5'e gelir ve bu bağlantıyı 1/3'er paylaşır. R4-R5 darboğaz bağlantısıdır (bottleneck link) ve tamamen dolmuştur.
- B, R5'ten yukarı R2'ye geçer ve R2-R3'te A ile birleşir. R2-R3'ün yükü 2/3 + 1/3 = 1'dir; burası da tam doludur. R2-R3 üzerinden A'nın 2/3'ü dışında ancak 1/3 aktarılabilir, daha fazlası konursa sorun oluşur.
- C ve D, R5-R6 üzerinden 1/3'er ile devam eder (toplam 2/3).

R4-R5 ya da R2-R3 arasına yeni bir akış eklenirse tıkanıklık olur, hatta aç kalmaya (starvation) yol açılır. Örneğin R2-R3 üzerinden zaten iki akış gider; üçüncü bir akış konursa ona yer yoktur ve paketlerine sıra gelmez. İşletim sistemlerinden bilinen starvation, bir prosese işlemci zamanının verilememesiydi. Burada ise bir haberleşmenin akışındaki paketlerin bir yönlendiriciden diğerine kabul edilebilir bir zaman dilimi içinde aktarılamamasıdır.

<!-- BELİRSİZ: 01:22-01:23 arasında diğer hocanın ek yorumu kayıtta yok; ders hocası "kalan kapasiteyi diğer akışlara paylaştırmak" fikrini onayladı. -->

### 11.3 Trafik deseni değişince hızlı yakınsama

Trafik akışları sabit değildir. Telefon örneğinde insan sesi 4 kHz kabul edilir ve iki katıyla örneklenir; sessizlik olsun, konuşma olsun, bağırma ya da mırıldanma olsun, bir telefon görüşmesi için sabit bir bant genişliği yeter. Bu, ağ katmanında hizmet kalitesi (QoS) parametrelerinde de kullanılmıştı.

> **Ders sonrası not:** Hoca "8 kHz'lik bir bant genişliği yeter" dedi. Doğrusu, 4 kHz'lik ses saniyede 8000 örnekle (8 kHz örnekleme hızıyla) örneklenir. Büyük olasılıkla klasik telefon sisteminde her örnek 8 bitle kodlanır ve sonuç $8000 \times 8 = 64$ kbps olur.

Ama isteğe bağlı video (video on demand), görüntülü ya da sesli arama, gerçek zamanlı video konferans gibi uygulamalarda sahneler değişir, konuşan sayısı değişir, sessizlikler ve görüntüler girer. Uygulamanın doğasından da ani değişimler olur: bir saat önce boşta duran bir e-ticaret sitesi büyük indirim günlerinde bir saat sonra çılgınca trafik almaya başlar ya da bir sonuç açıklandığında bir siteye inanılmaz trafik oluşur. Bu anlık değişimleri değerlendirip trafik yapısındaki değişikliğe göre bant genişliği kullanımını dengelemek gerekir.

Dengelenmezse ne olur? Hoca devre dersinden örnek verdi: bir sisteme genişliği sıfıra yakın, yüksekliği sonsuz olan bir impuls uygulayıp frekans spektrumuna bakarsanız çok sayıda frekansta çok yüksek değerli bileşenler görürsünüz. Çünkü dengedeki bir sistemin dengesini bir anda kötü biçimde bozmuşsunuzdur ve düzgün bir noktaya oturması uzun sürer. Burada da kontrol mekanizması yeterince hızlı olmalıdır. Değişikliğe ayak uyduramazsa sistem parametreleri kötüleşir ve tıkanıklık beklenenden önce oluşur.

Slayt: trafik desenleri değişince bant genişliği düzeylerinin hızla yakınsamasını isteriz (ekrandan, 01:25:00). Grafikte yatay eksen zaman (saniye), dikey eksen bant genişliği payıdır (0 ile 1 arası):

- Başta tek akış (Flow 1) vardır ve hattın %100'ünü kullanır.
- 1. saniyede Flow 2 başlar. Flow 1 hızla yavaşlar, Flow 2 artar ve ikisi 0,5'te birleşir. Burada önceki max-min örneğindeki gibi baştan belirlenmiş bir pay (1/3 gibi) yoktur; hat boştur ve iki akış için bir üst sınır konmamıştır. Hattın en büyüğü 1'dir ve iki akış bunu uyumlu biçimde 0,5-0,5 paylaşır.
- 4. saniyede Flow 3 başlar. Flow 1 ve Flow 2, Flow 3'ün ihtiyacına uygun olarak biraz iner ve o seviyede devam eder. Flow 3 kendini küçük bir değerle sınırlamıştır, daha fazla ihtiyacı yoktur.
- 9. saniyede Flow 2 durur. Flow 3'te bir artış olmaz, çünkü ekstra ihtiyacı yoktur. Flow 1 ise hızla artar.
- Her an akışların toplamı hâlâ 1'in içindedir.

<!-- BELİRSİZ: Grafikte 4-9 saniye arasındaki paylar yaklaşık 0,4 (Flow 1 ve Flow 2) ve 0,1 (Flow 3) gibi görünüyor; kesin değerler slaytta yazılı değil. -->

Demek ki bant genişliği anlık akış sayısına ve akışların karakteristik değişimlerine ayak uyduracak şekilde yönetilmelidir. İdeal durum budur.

## 12. Gönderim Hızının Düzenlenmesi ve AIMD

### 12.1 Akış kontrolü mü, tıkanıklık kontrolü mü?

<!-- BELİRSİZ: "Regulating the Sending Rate (1)" slaytı kareler arasında yok; aşağıdaki anlatım altyazıdan (01:30-01:32) kurulmuştur. -->

Slaytta bir musluk, musluktan damlayan su, bir huni ve belli genişlikte bir boru hattı çizilidir; boru hattı topolojiyi temsil eden bir bulut içindedir, altta da bir alıcı vardır. Gönderici iki farklı nedenle yavaşlamak zorunda kalabilir:

- Birincisi alıcının gönderici kadar hızlı olmamasıdır: işlemcisi yavaştır, tamponu ya da belleği küçüktür. Hızlı bir göndericinin karşısında düşük kapasiteli bir alıcı varsa akış kontrolü yapmak gerekir.
- İkincisi tıkanıklıktır. Burada sorun topolojide, ağın kendisindedir: ağ paketleri yeterince hızlı aktaramaz. Bu tek başına göndericinin ya da alıcının sorunu değil, ağın genel sorunudur.

İkinci slaytta (ekrandan, 01:35:00) iç tıkanıklık (internal congestion) olan dar bir boru hattı ve altında büyük kapasiteli bir alıcı (large-capacity receiver, kova) vardır. Slayt: "Odağımız bu problemle, tıkanıklıkla uğraşmaktır." Alt yazı: yavaş bir ağın yüksek kapasiteli bir alıcıyı beslemesi, tıkanıklık kontrolü gerektirir.

Önceki slaytta alıcının kapasitesi yetersizdi, ağda bir sorun yoktu; bu akış kontrolüyle çözülüyordu. Burada alıcının kapasitesi yerindedir ama ağ tıkandığı için alıcıya paketler yeterince hızlı gelmez; bunu tıkanıklık kontrolü çözer. Akış kontrolü ile tıkanıklık kontrolü iç içe geçer ve çok benzer görünür, ama bu iki slayt hangi durumda hangisinin gerektiğini çok net söyler.

### 12.2 Tıkanıklık sinyalleri

Slayt, ağın transport uç noktasına yavaşlamasını (ya da hızlanmasını) söylemek için kullanabileceği farklı tıkanıklık sinyallerini verir (ekrandan, 01:40:00):

| Protokol | Sinyal | Açık (explicit) mı? | Kesin (precise) mi? |
|---|---|---|---|
| XCP | Kullanılacak hız | Evet | Evet |
| ECN'li TCP | Tıkanıklık uyarısı | Evet | Hayır |
| FAST TCP | Uçtan uca gecikme | Hayır | Evet |
| CUBIC TCP | Paket kaybı | Hayır | Hayır |
| TCP | Paket kaybı | Hayır | Hayır |

<!-- BELİRSİZ: Bu slaytın asıl anlatımı diğer hocaya aittir ve sesi büyük ölçüde kayıtta yoktur (yaklaşık 01:36-01:39); "drop tail" ve büyük olasılıkla RED (altyazıda "rally") kuyruk yönetimi bu sırada anıldı. -->

Ders hocası şunu ekledi: standart TCP uygulamasındaki tıkanıklık kontrolü paket kaybına dayanır. Ama diğer hocanın da söylediği gibi bu, "yangına körükle gitmeyi" gerektirir: tıkanıklık ancak paketler kaybolmaya başladığında fark edilir. Bu sinyal ne açıktır ne de kesindir. CUBIC, FAST ve XCP gibi adlar, bu konudaki akademik çalışmalar sonucunda ortaya atılan yöntemlere verilen isimlerdir. CUBIC yine paket kaybından tespit eder ama biraz iyileştirilmiş haldir. FAST uçtan uca gecikmeyi, ECN'li TCP uyarıyı kullanır. En üstteki XCP en gelişmiş olanıdır: ağ, uç noktaya doğrudan "şu hıza kadar in, şu hıza kadar çık" diye kullanılacak hızı bildirir.

### 12.3 AIMD

Önceki grafikte bir akış başlamış, bir süre sonra diğeri gelmiş, ikisi 0,5'te birleşmiş, sonra üçüncüsü gelmişti. Bu yakınsamanın hem hızlı hem düzgün olması gerektiği söylenmişti.

Slaytta (ekrandan, 01:45:00) yatay eksen 1. kullanıcının, dikey eksen 2. kullanıcının bant genişliğidir. İki akış tek başlarına iken ikisi de %100'e kadar çalışabilir. İkisi aynı anda varken ve birine %40, diğerine %30 gibi bir sınır konmamışken:

- Adillik doğrusu (fairness line): iki payın eşit olduğu, orijinden geçen 45 derecelik doğru. Önceki grafikte iki akışın 0,5'te buluşması bu doğru üzerinde olmak demektir; aralarında hakkaniyetli bir paylaşım yapılmıştır.
- Verimlilik doğrusu (efficiency line): iki payın toplamının kapasiteye eşit olduğu doğru.
- İki doğrunun kesiştiği nokta optimal noktadır (optimal point).
- Grafikte "Start" noktasından başlayan oklar zikzak çizerek optimal noktaya yaklaşır.

Hoca toplamsal (additive) ve çarpımsal (multiplicative) değişimi şöyle ayırdı: adillik doğrusuna paralel hareket edilerek yapılan artırma ya da azaltma toplamsaldır; bilinen artı ya da eksi şeklinde bir değer eklenir ya da çıkarılır. Çarpımsal artırma ya da azaltmada ise orijine göre çizilen ikinci bir doğru boyunca hareket edilir; bu doğrunun adillik doğrusuyla açısı farklıdır. Bu da yüzdesel bir değişimdir. Hızlı hareket etmek isteniyorsa çarpımsal ilerlemek, hassas ayar yapmak isteniyorsa toplamsal ilerlemek gerekir. Mantık şudur: bir yandan yüzdesel değişimle olması gereken yere olabildiğince yakınsa, sonra artı eksiyle ince ayar yap.

> **Ders sonrası not:** Hoca toplamsal değişime örnek olarak "0,5'i 0,6 yaptım, öbürünü 0,4'e düşürdüm" dedi. Bu örnekte toplam sabit kaldığı için hareket verimlilik doğrusu boyuncadır. Toplamsal artışta iki kullanıcı payına aynı miktarı ekler (ör. ikisi de +0,1); hareket bu yüzden adillik doğrusuna paraleldir.

Slaytın sonucu: AIMD (Additive Increase Multiplicative Decrease, toplamsal artış çarpımsal azalış) kontrol kuralı adil ve verimli bir noktaya yakınsar; TCP bu yüzden AIMD kullanır.

> **Hocanın vurgusu:** AIMD aklınızda kalsın. Bu bir kontrol kuralıdır (control law) ve yalnız ağlar için geçerli değildir; süreç kontrolünde bir motorun dönüş hızını ya da bir şeyin açısını olabildiğince hızlı ve aynı zamanda hassas ayarlamak istediğinizde de uygulanır. Burada ağa uygulanmıştır: hem adilliğe (fairness) dikkat eder hem de olabildiğince hızlı, verimli (efficient) çalışır.

Diğer hocanın eklediği ve ders hocasının onayladığı yorum şudur: AIMD ile var olan tıkanıklığa çok hızlı tepki verilir, çünkü azaltma çarpımsaldır. Sonra temkinli biçimde, "ortalık rahatladı mı, biraz daha artırayım" diye toplamsal olarak artırılır.

Klasik TCP'nin içindeki mekanizma budur: toplamsal artış, çarpımsal azalış. Bu mekanizma paket kaybıyla tetiklenir. TCP/IP daha yakından incelenirken Reno ve Tahoe gibi sürümler görülecektir; adları ABD'deki bazı yerlerden gelir. Bu sürümler toplamsal ya da çarpımsal kısımda farklılık gösterir.

Kablosuz ağlarla ilgili slayt (wireless issues) derste geçildi. Bir sonraki konu UDP'dir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:22:55): Bağlantı sonlandırmada her iki hostun başlattığı zamanlayıcılar yalnız DR'nin karşıya gidip cevap üretilmesini beklemek için değildir. Zamanlayıcı değerlerinin başka neyi garanti edecek kadar uzun seçilmesi gerekir?

> **Cevap (derste verildi):** Ağ katmanında hâlâ aktarılmakta olan, farklı yollardan farklı gecikmelerle gelen paketlerin de hedeflerine (Host 1'den Host 2'ye ve Host 2'den Host 1'e) varmasını. Transport katmanında paket kaybetmemek hedeflendiği için bu gereklidir.

**Soru 2** (derste sözlü, 00:28:47): Host 2'nin gönderdiği DR kaybolursa Host 1, ilk senaryodaki Host 2 gibi "zaman aşımı doldu, kapatıyorum" diyebilir mi? Ne yapması gerekir?

> **Cevap (derste verildi):** Diyemez. Kendisine DR gelmediği için kendi DR'sinin ulaşıp ulaşmadığını bilemez; belki ulaştı ve cevap kayboldu, belki hiç ulaşmadı. Süreci yeniden başlatmalı, DR'yi tekrar gönderip zamanlayıcıyı yeniden başlatmalıdır. Deneme sayısının bir üst sınırı (N) vardır.

**Soru 3** (derste sözlü, 00:43:39): Bağlantı katmanında sorun olmamasına rağmen uçtan uca sorun olabilmesine bir örnek verilebilir mi?

> **Cevap (derste verildi):** CRC'nin hata yakalama gücü yüzde yüz değildir. Tek bitlik hataların tamamını bulur, ama çok bitlik hataların bir kısmını kaçırabilir; bir bit çevrilmesi başka bir bit çevrilmesiyle örtülebilir. Bu yüzden çerçevenin bir bağlantıyı hatasız geçmiş görünmesi kesin hatasız olduğunu göstermez ve uçtan uca çapraz kontrol gerekir.

**Soru 4** (derste sözlü, 01:13:11): Hata ve akış kontrolü bağlantı katmanında da yapılırken tıkanıklık kontrolü neden bağlantı katmanında yapılmaz?

> **Cevap (derste verildi):** Bağlantı katmanındaki akış kontrolü o bağlantıdaki tıkanıklık kontrolüne eşittir; gönderici ile alıcının hızları eşitlendiğinde tek bağlantıda tıkanıklık oluşmaz. Tıkanıklık, bağlantılar art arda gelip topoloji atlama atlama genişlediğinde ortaya çıkar; bu yüzden ağ ve transport katmanında yapılır.

**Soru 5** (derste sözlü, 01:21:41): Max-min adillik örneğinde R4-R5 ya da R2-R3 bağlantısına yeni bir akış eklenirse ne olur?

> **Cevap (derste verildi):** İki bağlantı da tamamen doludur (R4-R5: $3 \times 1/3 = 1$, R2-R3: $2/3 + 1/3 = 1$). Yeni akış tıkanıklığa, hatta aç kalmaya (starvation) yol açar: yeni akışın paketlerine kabul edilebilir bir süre içinde sıra gelmez.

**Soru 6** (derste sözlü, 01:42:18): İki akışın eşit pay aldığı, grafikte 45 derecelik doğruya ne ad verilir?

> **Cevap (derste verildi):** Adillik doğrusu (fairness line). Adillik doğrusu ile verimlilik doğrusunun kesiştiği nokta optimal noktadır.

## Dersin Toparlaması

Ders, transport katmanında bağlantının güvenilir biçimde nasıl sonlandırılacağıyla başladı. Asimetrik sonlandırmanın veri kaybettirebileceği, simetrik sonlandırmanın ise iki ordu probleminde görüldüğü gibi transport katmanında tek başına çözülemeyeceği gösterildi. Pratikte üç mesajlı bir akış, zamanlayıcılar ve sınırlı sayıda yeniden deneme kullanılır; son ACK kaybı, DR kaybı ve uç durum senaryoları bu araçlarla ele alınır. Ardından hata ve akış kontrolünün bağlantı, ağ ve transport katmanlarına neden dağıldığı, tampon stratejileri ve değişken boyutlu pencere örneği, çoğullama ve ters çoğullama ile çökme kurtarmada uygulama katmanının rolü işlendi.

Dersin son bölümü tıkanıklık kontrolüne ayrıldı: goodput ve tıkanıklık çöküşü, max-min adillik, değişen trafiğe hızlı yakınsama, akış kontrolü ile tıkanıklık kontrolü arasındaki fark, protokollerin kullandığı tıkanıklık sinyalleri ve TCP'nin kullandığı AIMD kuralı. Bir sonraki derste UDP ile devam edilecek; TCP'nin Reno ve Tahoe gibi sürümlerindeki tıkanıklık kontrolü ayrıntıları da TCP/IP incelenirken görülecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
