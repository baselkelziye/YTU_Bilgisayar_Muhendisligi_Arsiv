# Ders 7 Genişletilmiş Notu: HDLC Çalışma Mekanizması, IEEE 802 Projesi ve Ethernet (Aloha, CSMA, CSMA/CD)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. HDLC'ye Dönüş: Üç Çerçeve Tipi ve Üç Aşamalı Mekanizma
- 2. Bağlantının Kurulması ve Sonlandırılması
- 3. Noktadan Noktaya Veri Aktarımı ve Piggybacking
- 4. Alıcı Meşgulken: RNR ve RR ile Bekleme
- 5. Çerçeve Kaybı: REJ ile Yeniden Gönderim
- 6. Çok Noktalı Yapı: Poll
- 7. Çok Noktalı Yapı: Select
- 8. Birleşik (Combined) Mod
- 9. Yerel Alan Ağları ve IEEE 802 Projesi
- 10. MAC ve LLC Alt Katmanları
- 11. IEEE 802.3 Ethernet'in Doğuşu: Aloha ve Slotted Aloha
- 12. CSMA: Önce Dinle, Sonra Gönder
- 13. CSMA/CD: Çarpışmayı Algılamak
- 14. "Neden 802?" Hikayesi
- 15. Ethernet Çerçeve Yapısı
- 16. Ethernet Sürümleri, Metro Ethernet ve PoE

## 1. HDLC'ye Dönüş: Üç Çerçeve Tipi ve Üç Aşamalı Mekanizma

Derse, önceki haftalarda başlanan HDLC (High-Level Data Link Control) yöntemini hatırlatarak başlandı. HDLC'de üç farklı çerçeve (frame) tipi vardır ve her birinin amacı farklıdır:

- **I-frame (Information):** Verinin kendisini taşır.
- **S-frame (Supervisory):** Akış ve hata kontrolü gibi denetim işlevlerini taşır.
- **U-frame (Unnumbered):** Bağlantı kurma, sonlandırma gibi işleyişe dair komutları taşır.

Önceki derslerde bu çerçevelerin başlıklarında ve bayraklarında ne olduğu anlatılmıştı. Bu derste mekanizmanın nasıl işlediği örnekler üzerinden gösterildi, ardından 802 protokollerine geçildi.

Slayta göre HDLC üç aşamalı bir mekanizmayla çalışır (ekrandan, 00:10:00):

1. Taraflardan biri, verinin sıralı biçimde alınıp verilebilmesi için bağlantıyı kurmalıdır.
2. Kullanıcı verisi ile hata kontrolü için gereken akış ve denetim bilgisi iki uç arasında aktarılmalıdır.
3. Taraflardan biri bağlantıyı sonlandırır.

Hoca, bağlantının mutlaka kurulması gerekip gerekmediği sorusuna şöyle cevap verdi: Bazı Ethernet sürümlerinde bağlantı her zaman vardır (fully connected), hat sürekli açıktır ve "şu an gönderebiliyor muyum?" diye ayrıca kontrol edilmez; isteyen istediği an gönderir. HDLC'de ise taraflardan biri bağlantıyı mutlaka başlatmalıdır. Bunu karşılıklı bir anlaşmayla yapar: "Sana veri göndereceğim, uygun musun?" sorusuna karşı taraf ya "uygunum, gönder" ya da "şu an müsait değilim" diye cevap verir.

İki tarafın da aynı protokolle davranması gerekir. Yük altında kaldığında, hatalı bir mesaj aldığında ya da akışı yavaşlatmak istediğinde ("bana çok veri gönderiyorsun, yeter") her iki taraf aynı biçimde tepki vermezse iletişim kurulamaz. Hoca bunu bir tarafın Türkçe, diğerinin İngilizce konuşmasına benzetti: arada bir çevirmen gerekir. Bu çeviri işi ileride 802 projesinde görülecektir.

Bağlantıyı başlatan tarafın onu sonlandırması gerekmez. Hocanın örneği: A bağlantıyı başlatır ve B'ye 1000 paket göndermeye başlar. 500 paketten sonra B'nin de A'ya göndereceği 1000 paket olduğu ortaya çıkar, iki taraf karşılıklı gönderir. A kendi 1000 paketini bitirdiğinde B'nin hâlâ 250 paketi kalmıştır. B gönderimini bitirdikten sonra bağlantıyı B kapatabilir.

## 2. Bağlantının Kurulması ve Sonlandırılması

Bağlantı kurma örneğinde A ve B'nin zaman çizelgeleri yan yana çizildi. Önceki haftada U-frame'lerin 5 bitlik değiştirici alanla $2^5 = 32$ farklı mesaj tipi olabileceği konuşulmuştu.

- A, B'ye U-frame ile bağlantı başlatma isteği gönderir. Çerçevenin başında ve sonunda bayrak (flag) vardır, sonunda FCS alanı bulunur, adres alanına alıcının adresi yazılır.
- B isteği kabul ederse UA (Unnumbered Acknowledgment) ile cevap verir. Kabul etmek zorunda değildir; DM (Disconnect Mode) ile reddedebilir.
- Bağlantı aktifken I-frame ve S-frame'lerle veri aktarılır.
- Sonunda A, DISC komutuyla bağlantıyı sonlandırmayı önerir, B de UA ile kabul eder.

<!-- BELİRSİZ: Bağlantı kurma ve sonlandırma slaytının karesi yok; bu slayttaki P/F bitlerinin "don't care" olduğu söyleniyor ama bit değerleri okunamadı. SABM ve UA'nın bit düzeni yalnız birleşik mod slaytında görülüyor (Bölüm 8). -->

> **Hocanın vurgusu:** Bir taraf "müsait değilim" diyorsa gerçekten müsait değildir. Protokolde "müsaitim ama canım istemiyor" gibi bir durum yoktur; reddetmenin her zaman geçerli bir sebebi vardır.

## 3. Noktadan Noktaya Veri Aktarımı ve Piggybacking

Bağlantı kurulduktan sonra I-frame'lerle veri gönderilir. I-frame'in denetim alanında iki numara vardır:

- **N(S):** Gönderilen çerçevenin numarası.
- **N(R):** Karşı taraftan beklenen sıradaki çerçevenin numarası.

Bu numaralar üçer bitliktir, yani $2^3 = 8$ değer alır. Kayan pencere (sliding window) kullanıldığı için pencere boyutu 7'dir. Daha uzun numaralı sürümler de vardır, ama derste anlaşılır olsun diye kısa pencereli sürüm kullanıldı.

Slayttaki örnek akış şöyledir (ekrandan, 00:15:00). Gösterim "I, N(S), N(R)" biçimindedir:

| Sıra | Yön | Çerçeve | Adres | Denetim alanı | Anlamı |
|---|---|---|---|---|---|
| 1 | A → B | I, 0, 0 | B | 0, 000, P/F, 000 | 0 numaralı çerçevemi gönderiyorum; sen de göndereceksen 0'ını bekliyorum |
| 2 | B → A | I, 0, 1 | A | 0, 000, P/F, 001 | Kendi 0 numaralımı gönderiyorum; senin 0'ını aldım, 1'i bekliyorum |
| 3 | A → B | I, 1, 1 | B | 0, 001, P/F, 001 | 1 numaralımı gönderiyorum; senden 1'i bekliyorum |
| 4 | A → B | I, 2, 1 | B | 0, 010, P/F, 001 | 2 numaralımı gönderiyorum; senden hâlâ 1'i bekliyorum |
| 5 | B → A | I, 1, 3 | A | 0, 001, P/F, 011 | Kendi 1 numaralımı gönderiyorum; senden 3'ü bekliyorum |
| 6 | A → B | S, RR, 2 | B | 10, 00, P/F, 010 | Gönderecek verim kalmadı; senin 0 ve 1'ini aldım, 2'yi bekliyorum |

İkinci satırda B, hem kendi verisini gönderiyor hem de A'nın 0 numaralı çerçevesini aldığını bildiriyor. Hoca burada "buna ne diyorduk?" diye sordu, bir öğrenci "piggybacking" diye cevap verdi.

> **Hocanın vurgusu:** Gönderilen verinin içinde karşı tarafa onay (ACK) bilgisinin de gönderilmesine **piggybacking** denir. Bu tür bir yapı her görüldüğünde akla bu kavram gelmelidir.

N(R) değerinin anlamı derste defalarca tekrarlandı: "Senden 1 numaralı çerçeveyi bekliyorum" demek "0'ı aldım" demektir. Bir sonrakini bekleyen, bir öncekini almıştır. Beşinci satırda B'nin "3'ü bekliyorum" demesi, A'nın 0, 1, 2 numaralı çerçevelerinin geldiği anlamına gelir. A'nın 3. ve 4. satırlarda cevap beklemeden iki çerçeve art arda göndermesi kayan pencere sayesindedir.

Son satırda A'nın gönderecek verisi kalmadığı için I-frame değil S-frame (RR) gönderir. Hoca bunu "üç numaralı çerçevem olsaydı onu gönderecektim, ama göndereceklerim bitti, senden 2 numaralıyı almaya hazırım" diye yorumladı.

**Soru:** Başlangıçta A "senden 0'ı bekliyorum" dedi. B'nin gönderecek verisi olmasaydı cevabı ne olurdu?
**Cevap:** O zaman B'nin I-frame göndermesine gerek yoktu. Piggybacking yapmadan yalnız bir S-frame, RR, 1 gönderirdi: "0'ı aldım, senden 1'i bekliyorum". Gönderecek verisi olmayan taraf da onay bilgisini mutlaka göndermelidir; onay gelmezse gönderici penceresini kaydıramaz.

## 4. Alıcı Meşgulken: RNR ve RR ile Bekleme

İkinci örnek, bağlantının başından değil, süren bir aktarımın ortasından alınmış bir kesittir. Burada veri gönderen B'dir (ekrandan, 00:25:00):

| Sıra | Yön | Çerçeve | Adres | Denetim alanı | Anlamı |
|---|---|---|---|---|---|
| 1 | B → A | I, 3, 0 | A | 0, 011, P/F, 000 | 3 numaralı çerçevemi gönderiyorum; senden 0'ı bekliyorum |
| 2 | A → B | S, RNR, 4, F | B | 10, 10, F=1, 100 | Şu an müsait değilim; ama 3'ü aldım, müsait olunca 4'ü gönder |
| 3 | B → A | S, RR, 0, P | A | 10, 00, P=1, 100 | Hazır mısın? (Göndereceğin varsa senden 0'ı bekliyorum) |
| 4 | A → B | S, RNR, 4, F | B | 10, 10, F=1, 100 | Hâlâ müsait değilim; müsait olunca 4'ü bekliyorum |
| 5 | B → A | S, RR, 0, P | A | 10, 00, P=1, 100 | Hazır mısın? |
| 6 | A → B | S, RR, 4, F | B | 10, 00, F=1, 100 | Evet hazırım, 4'ü gönder |
| 7 | B → A | I, 4, 0 | A | 0, 100, P/F, 000 | 4 numaralı çerçevemi gönderiyorum; senden 0'ı bekliyorum |

RNR (Receive Not Ready), bir denetim bilgisi taşıyan S-frame'dir. A meşgul olmasına rağmen B'nin gönderdiği 3 numaralı çerçeveyi almış ve saklamıştır. Bu yüzden RNR'nin N(R) alanına 4 yazar. B'nin normalde sıradaki işi 4 numaralı çerçeveyi göndermektir. A'nın mesajı üzerine veri göndermeyi bırakır ve karşı tarafı RR, P=1 ile yoklar. Hoca, RNR ile birlikte F bitinin, RR ile birlikte P bitinin 1 olduğunu; veri gönderilirken son çerçeve dışındaki I-frame'lerde ise P/F'nin 0 olduğunu söyledi.

Zaman çizelgesinde RNR'den hemen sonra "hazır mısın?" sorulmuş gibi görünse de arada rastgele bir süre beklendiği düşünülmelidir. Örnekte iki kez sorulmuştur, ama gerçekte yüzlerce kez sorulabilir. Müsait olmamanın nedeni alıcının kendisi olmayabilir: bir çarpışma (collision), bir yavaşlama ya da iş yükü fazlalığı olabilir. Önemli olan, alıcının en azından S-frame ile "müsait değilim" diyebilecek kadar veri gönderebilmesidir.

## 5. Çerçeve Kaybı: REJ ile Yeniden Gönderim

Her şey her zaman yolunda gitmez. Hat çalışmayabilir ya da çerçeve karşıya ulaşır ama bir iki biti bozulmuş olabilir. Bozulma fark edilince verinin yeniden istenmesi gerekir. Örnek, yine uzun bir akıştan alınmış bir kesittir (ekrandan, 00:30:00):

| Sıra | Yön | Çerçeve | Adres | Denetim alanı | Not |
|---|---|---|---|---|---|
| 1 | A → B | I, 3, 0 | B | 0, 011, P/F, 000 | Ulaştı |
| 2 | A → B | I, 4, 0 | — | — | Yolda bozuldu (slaytta şimşek işareti) |
| 3 | A → B | I, 5, 0 | B | 0, 101, P/F, 000 | Ulaştı |
| 4 | B → A | S, REJ, 4 | A | 10, 01, P/F, 100 | 4'ten itibaren yeniden gönder |
| 5 | A → B | I, 4, 0 | B | 0, 100, P/F, 000 | Yeniden gönderim |
| 6 | A → B | I, 5, 0 | B | 0, 101, P/F, 000 | Yeniden gönderim |

Çerçeve tipi denetim alanının ilk bitlerinden anlaşılır: I-frame "0" ile, S-frame "10" ile, U-frame "11" ile başlar. B, 5 numaralı çerçeveyi alana kadar 4'ün başına bir şey geldiğini anlayamaz; belki A henüz göndermemiştir. 5 gelince 4'ün kaybolduğu anlaşılır ve S-frame ile REJ (reject) komutu gönderilir.

Burada Go-Back-N kullanılmıştır: 4 ve ondan sonra gönderilen bütün çerçeveler yeniden gönderilir. Selective reject kullanılsaydı yalnız hatalı gelen çerçeve istenir ve yalnız o yeniden gönderilirdi.

## 6. Çok Noktalı Yapı: Poll

Noktadan noktaya iletişimde veri doğrudan A'dan B'ye gider. Çok noktalı (multipoint) yapıda ise bir birincil (primary) istasyon ve birden çok ikincil (secondary) istasyon vardır; bütün akış birincil tarafından yönetilir. Örnekte bir birincil ve A, B adlı iki ikincil vardır, hepsi aynı hatta bağlıdır (ekrandan, 00:40:00).

Adres alanına alıcının adresi ya da birincil-ikincil ağında alıcının numarası yazılır. Hoca, "elimde bir top olsa ve onu bir öğrenciye atsam, 'sana atıyorum' demem gerekmez" itirazını ele aldı: burada gönderilen sinyal yalnız A'ya gitmez, hattın tamamına yayılır ve B'ye de ulaşır. B adres alanına bakar, çerçevenin kendisine ait olmadığını anlar ve onunla ilgilenmez.

**Soru:** Burada bir veri yolu (bus) yapısı mı var, yani switch yok mu?
**Cevap:** Evet, bus yapısı gibi düşünülebilir. Burada bus ve ring gibi topolojilerden söz ediliyor. Switch'li sürümler IEEE 802 tarafındadır ve dersin ilerleyen bölümlerinde görülecektir.

**Soru:** HDLC, mikrodenetleyicili bir sistemdeki CAN bus gibi yapılarda da kullanılabilir mi, yoksa daha üst katman bir protokol mü?
**Cevap:** CAN bus, OSI referans modelinde farklı katmanları kapsayacak biçimde geliştirilmiş bir protokoldür. HDLC ise yalnız veri bağı katmanında (ikinci katman) çalışır. Bu derste ağ katmanına geçilmeyecektir; ağ katmanı başka bir derste anlatılır. Veri bağı katmanı karşı tarafa veriyi bir türlü gönderemezse bunu üst katmanlara bildirir, üst katmanlar da başka bir yol haritası çıkarır. Bugün görülecek 802.3 Ethernet de veri bağı katmanında çalışır, ve 802 projesinin hepsi HDLC'yi temel alıp bazı alanlarını değiştirir. Hoca, o anda kendi sesinin öğrencilere bu tür bir veri bağı protokolüyle ulaştığını söyledi. Öğrencinin "bu daha çok hub'lı yapılarda mı kullanılır?" sorusuna da evet dedi.

Poll, birincilin ikincile "bana ya da başka bir ikincile göndereceğin bir şey var mı?" diye sormasıdır. RR çerçevesi P=1 ile gönderilirse çok noktalı yapıda poll anlamına gelir. Slayttaki akış:

| Sıra | Yön | Çerçeve | Adres | Denetim alanı | Slayttaki açıklama |
|---|---|---|---|---|---|
| 1 | Birincil → A | S-frame RR | A | 01, 00, P=1, 000 | Birincil, ikincil A'yı yoklar (RR, P=1) |
| 2 | A → Birincil | I-frame | A | 0, 000, F=0, 000 | A ilk veri çerçevesini gönderir (F=0) |
| 3 | A → Birincil | I-frame | A | 0, 001, F=1, 000 | A son veri çerçevesini gönderir (F=1) |
| 4 | Birincil → A | S-frame RNR | A | 01, 10, P=0, 010 | Birincil, aldığı çerçevelerin doğru geldiğini bildirir (RNR, N(R)=2, P=0) |

> **Hocanın vurgusu:** Çok noktalı yapıda adres alanına aldanmayın. Hangi ikincille konuşuluyorsa onun adresi yazılır, çünkü diğer taraf her durumda birincildir. A birincile cevap gönderirken de adres alanında yine A yazar.

İkinci satırda F=0, "sana göndereceğim daha çok veri var" demektir. Üçüncü satırda F=1 olunca birincil bunun son çerçeve olduğunu anlar. Birincilin ilk işi, çerçeveleri alıp almadığını bildirmektir, çünkü A'nın mesajları birincile ulaşmamış da olabilir. RNR, N(R)=2 "0 ve 1 numaralı çerçeveleri aldım" demektir. RNR kullanıldığı için birincil ayrıca "şu an yeni veri almaya hazır değilim" de demiş olur. Hoca, slayttaki ikinci satırda bir alana bir sıfır daha yazılması gerektiğini, bunun gözden kaçtığını söyledi.

> **Ders sonrası not:** Bu slayttaki S-frame'lerde tip bitleri "01" yazılmış, noktadan noktaya slaytlarında ise "10" yazılmıştır. Hoca S-frame'i "bir sıfır" diye tanıttı (Bölüm 5). Fark büyük olasılıkla bitlerin hangi sırayla yazıldığından kaynaklanır; slaytlar arasında tutarlılık yoktur.

**Soru:** A cihazı son I-frame'de F=1 yaptı. Bu, artık veri göndermeyeceği anlamına mı geliyor? Öyleyse birincil neden ayrıca "hazır değilim" diyor?
**Cevap:** F=1, yalnız o veri bütününün son çerçevesi olduğunu gösterir. Örneğin büyük bir sıkıştırılmış dosya beş parçaya bölünmüşse, beşi de elinizde olmadan açamazsınız. Uygulama katmanında veri sıkıştırılmış ya da şifrelenmiş olabilir. 17 çerçevelik bir PDF gönderildiyse 17'si de alındıktan sonra açılır ve üst katmana verilir (çerçevenin doğru gelip gelmediği zaten CRC ile denetlenir). Aynı bağlantıda ardından 19 çerçevelik bir resim de gönderilebilir. Yani bir çerçeve dizisini bitirmek bağlantıyı kapatmak demek değildir; bağlantıyı kapatmak için U-frame'ler vardır. Birincil de "göndermek istediğin bir şey olursa şu an gönderme" demektedir.

## 7. Çok Noktalı Yapı: Select

Poll, birincilin ikincillere "söyleyeceğin bir şey var mı?" diye sormasıdır. Birincil bir ikincile veri gönderecekse onu seçmelidir (select). Örnekte birincil ikincil B'yi seçer:

- Birincil, B'ye RNR, P=1 gönderir. Çok noktalı yapıda RR ile P=1 poll, RNR ile P=1 select anlamına gelir. Buradaki RNR "iletişime hazır değilim" anlamında değildir.
- B, RR ile cevap verir: "Beni seçtiğini anladım, müsaitim, veri gönderebilirsin. Sen de bana bir şey göndereceksen 0 numaralı çerçeveni bekliyorum."
- Birincil, veriyi I-frame içinde gönderir. Son çerçeve değilse P/F biti 0, son çerçeveyse 1 olur.
- B, S-frame RR ile 0 numaralı çerçeveyi aldığını ve 1'i beklediğini bildirir. Bu S-frame'de F=1, "sana göndereceğim bir veri yok" anlamına gelir. Birincil buna göre göndermeye devam eder ya da akışı sonlandırır.

<!-- BELİRSİZ: Select slaytının karesi yok; çerçevelerin bit değerleri okunamadı. Hoca bu slaytta N(R) alanlarının başına üçer sıfır yazılmasının unutulduğunu söyledi. -->

"Sen de bana bir şey göndereceksen" ifadesi yapının full duplex olduğunu gösterir: iki taraf karşılıklı gönderebilir ve onaylar piggybacking ile taşınır. Hoca, select ile seçim yapıldığında I-frame'deki P/F bitinin çok fazla önem taşımadığını söyledi. Akışı zaten birincil yönettiği için, verisi bitince bağlantıyı sonlandırma çerçevesini kendisi gönderir.

## 8. Birleşik (Combined) Mod

Üç yapı vardı: noktadan noktaya yapı (A ve B birbirine farklı zamanlarda veri gönderir), çok noktalı yapı (bir birincil ve ikinciller) ve birleşik (combined) mod. Birleşik modda iki taraf da noktadan noktaya yapıdaki gibi veri göndermeye başlayabilir. Her biri istediği zaman birincil rolünü üstlenip diğerine ikincil gibi davranabilir. Bu örnek akışın başından itibaren gösterilmiştir (ekrandan, 00:50:00):

| Sıra | Çerçeve | Adres | Denetim alanı | Slayttaki açıklama |
|---|---|---|---|---|
| 1 | U-frame (SABM) | B | 11, 11, P=1, 100 | A'dan B'ye bağlantı isteği gider; A bağlantının denetimini alır (P=1) |
| 2 | U-frame (UA) | A | 11, 00, F=1, 110 | B, A'nın isteğini kabul eder (F=1). İki istasyon da birleşik tiptir, bundan sonra P/F bitlerinin önemi kalmaz |
| 3 | I-frame | B | 0, 000, P/F, 000 | A, 0 numaralı çerçeveyi gönderir |
| 4 | I-frame | B | 0, 001, F=1, 000 | Slaytta "A sends frame 0" yazıyor (bkz. not) |
| 5 | I-frame | A | 0, 000, P/F, 010 | B, A'ya kendi verisiyle birlikte 2 numaralı çerçeveyi beklediğini bildirir (piggybacking) |
| 6 | I-frame | A | 0, 001, P/F, 010 | B, 1 numaralı çerçevesini gönderir; A'dan 2'yi bekler |
| 7 | I-frame | A | 0, 010, P/F, 010 | B, kendi 2 numaralı çerçevesini gönderir; A'dan 2'yi bekler |
| 8 | S-frame (RR) | B | 01, 00, P/F, 011 | A'nın B'ye gönderecek verisi olmadığı için ayrı bir S-frame gönderir; sonraki çerçeveleri bekler |

> **Ders sonrası not:** Slayttaki dördüncü satırın açıklaması "A sends frame 0" diye yazılmış. Bu çerçeve N(S)=001 taşır, yani A'nın 1 numaralı çerçevesidir. Hoca da anlatırken "birinci frame'ini gönderiyor" dedi.

> **Hocanın vurgusu:** B'nin "senden 2 numaralı çerçeveyi bekliyorum" demesi, 2'ye kadar olan bütün çerçeveleri, yani 0 ve 1'i aldığı anlamına gelir. A zaten 0 ve 1'i göndermişti; burada 2 yazması her şeyin yolunda gittiğini gösterir.

Son satırda A'nın gönderecek verisi olmadığından S-frame RR gönderir. Bir I-frame olsaydı N(S) alanında 2 yazacaktı; S-frame'de ise yalnız N(R)=3 vardır: "0, 1, 2'yi aldım, senden 3'ü bekliyorum." İki taraf sırayla gönderiyormuş gibi görünse de bunlar milisaniyeler içinde yüz binlerce kez olduğu için sorun çıkmaz.

## 9. Yerel Alan Ağları ve IEEE 802 Projesi

Aradan sonra yerel alan ağlarında (LAN) kullanılan veri bağı protokollerine geçildi. Bu protokoller genelde çok noktalı modda çalışır. Slayttaki temel modeller (ekrandan, 01:15:00):

- Ethernet: IEEE 802
- Token Bus: IEEE 802
- Token Ring: IEEE 802
- FDDI/CDDI (Fiber/Copper Distributed Data Interface): ANSI
- WLAN (Wireless LAN): IEEE 802

Slaytta ayrıca "veri bağı katmanı HDLC'den oluşur" yazar. Bunlar ve daha karmaşık başka protokoller HDLC'yi referans alır, sağını solunu, bayraklarını değiştirerek kullanır.

IEEE 802 projesindeki numaralar (ekrandan, 01:20:00):

- LAN'lar: 802.3 Ethernet, 802.4 Token Bus, 802.5 Token Ring
- Kablosuz LAN'lar: 802.11 Wi-Fi

Ethernet bugün hâlâ yerel ağlarda kullanılır. Hoca, Ethernet'in zamanla kampüs, geniş alan ve metropolitan alan ağlarında da kullanılmak istendiğini, bunun Metro Ethernet ile sağlandığını söyledi (Bölüm 16). Ethernet'in hızları da zaman içinde çok değişmiştir: 1972'de başlar, 80'lere doğru sorunları giderilerek yaygınlaşır.

Kablosuz yerel ağlar 802.11 ile tanımlanır; Wi-Fi kartı alırken görülen 11n, 11b gibi adlar bu ailenin farklı sürümleridir. Kişisel alan ağlarında Bluetooth ve ZigBee gibi protokoller vardır. ZigBee daha çok nesnelerin interneti (IoT) tarafında kullanılır. Hoca, mobil şebekeler yaygınlaşmadan önce Bluetooth'un telefonlar arasında dosya aktarmak için çok kullanıldığını anlattı: 3-5 megabaytlık bir mp3 dosyası birkaç dakikada gönderilebiliyordu. Bunlar da 802 projesinin dallarıdır.

WiMAX da 802 ailesindedir, ama çok kullanılan bir protokol değildir. Hoca bunu bir baz istasyonu gibi büyük bir direğin çevresindeki birkaç kilometrelik alana kablosuz hizmet vermesine benzetti. Üniversite kampüsündeki kablosuz ağ her binanın çatısındaki antenlerle sağlanır; kampüsün ortasındaki tek bir büyük antenden bütün kampüse erişilseydi bu WiMAX olurdu. Bu protokoller de jure (standart kuruluşunca) ortaya çıkmıştır. Uydudan internet hizmeti gibi yeni yapılar ise de facto (fiilen yaygınlaşarak) protokoller oluşturabilir.

> **Ek bilgi (derste anlatılmadı):** Bluetooth ve ZigBee'nin temel aldığı kişisel alan ağı standartları 802.15 ailesindedir (ZigBee'nin alt katmanları 802.15.4). WiMAX ise 802.16 standardıdır.

## 10. MAC ve LLC Alt Katmanları

802 projesinin değerini artıran şeylerden biri, farklı protokoller arasında çeviri sağlamasıdır. Yerel ağdaki cihazların fiziksel katmanın üstündeki katmanları veriyi farklı biçimlerde işliyor olabilir; bir taraf Türkçe, diğeri İngilizce konuşur gibi. 802 projesi, araya koyduğu mantıksal bağ katmanıyla bu çeviriyi yapar; böylece iki tarafın aynı protokolü kullanmasına gerek kalmaz.

Slayta göre 802 projesinin amacı LAN'larda kullanılan protokoller arasında uyumluluk sağlamaktır ve iki parçası vardır: MAC (Media Access Control) ve LLC (Logical Link Control) (ekrandan, 01:25:00). OSI referans modelinde hâlâ veri bağı katmanındayız, ama 802 projesinde bu katman iki alt katmana bölünür:

- **MAC:** Fiziksel katmanla birlikte ortamın nasıl paylaşılacağını belirler. Token Ring, Token Bus ve CSMA/CD gibi yöntemler kullanılır.
- **LLC:** Bağlantıyı mantıksal düzeyde denetler ve çeviri işini yapar.

### 10.1 MAC'te Üç Yaklaşım

MAC kısmında üç tip yaklaşım vardır:

- **Sabit (fixed) tabanlı:** Hangi istasyonun ne zaman göndereceği önceden belirlidir.
- **Çekişme (contention) tabanlı:** İstasyonlar ortam için çekişir: "önce ben göndereceğim", "hayır sen göndereceksin".
- **Jeton (token) tabanlı:** Bağlantıyı açma anahtarı (token) kimdeyse yalnız o bağlantı başlatabilir. İşi bitince jetonu başka bir istasyona geçirir. Topoloji bus ise bus'a, ring ise ring'e uygun jetonlu yapılar vardır; bunlar sonraki haftada görülecek.

En büyük sorun şudur: Bir istasyon karşıya veri gönderirken karşı taraf da aynı anda gönderirse veriler hatta çarpışır (collision) ve anlamsız hale gelir. Bu çarpışmayı algılamak bile zordur, çünkü beklenen şey bir onaydır ve onayın gelebilmesi için de hattın boş olması gerekir.

### 10.2 LLC Servisleri ve PDU

LLC temelde üç biçimde çalışır:

- **Onaysız bağlantısız (datagram) servis:** Veri gönderilir, karşı taraftan onay beklenmez. Alan alır, alamayan alamaz. Hocanın örneği uydu yayınıdır: izleyici uyduya sürekli "aldım, alamadım" demez, aldığı kısmı işler.
- **Bağlantı yönelimli servis:** Daha eski bir yapıdır. Veri göndermeye başlamadan önce bağlantının elle ya da yardımcı programlarla zaten kurulmuş olduğu varsayılır. Onaysız serviste ise bağlantıyı başlatmak için en azından "sana veri göndereceğim" denir, ama karşı taraf "gönder" diyemez.
- **Onaylı servis:** Derste en çok konuşulan yapıdır. Karşı taraf her veri için "aldım" ya da "alamadım" mesajı gönderir.

<!-- BELİRSİZ: Servis adları altyazıda bozuk ("un-ACK connection" iki farklı servis için geçiyor); LLC slaytının karesi yok. Adlar, anlatılan davranışa ve standart LLC servislerine göre yazıldı. -->

LLC'de ayrıca bir protokol veri birimi (PDU) vardır. Bu bir bayt dizisidir ve şu alanlardan oluşur:

- **Hedef servis erişim noktası (DSAP):** Verinin kime gönderildiği; çok noktalı yapıda alıcının adresi.
- **Kaynak servis erişim noktası (SSAP):** Gönderenin bilgisi.
- **Denetim alanı:** HDLC'deki U-frame ve S-frame benzeri denetim çerçevelerinin kullanılabildiği alan.
- **Bilgi alanı:** Gönderilecek veri.

<!-- BELİRSİZ: Kaynak servis erişim noktası altyazıda açıkça adlandırılmıyor ("ben gönderiyorum bunu onu da söylemiş oluyoruz" deniyor). -->

## 11. IEEE 802.3 Ethernet'in Doğuşu: Aloha ve Slotted Aloha

Ethernet çalışmaları 1972'de Xerox'ta başlar. Ethernet temelde iki gruba ayrılır (ekrandan, 01:30:00):

| Grup | Tür | Kodlama | Örnekler |
|---|---|---|---|
| BaseBand | Dijital | Manchester | 10Base5, 10Base2, 10BaseT |
| BroadBand | Analog | Phase Shift Keying | 10Broad36 |

Evlerde kullanılan Cat 3, 4, 5, 6, 7 gibi Ethernet kablolarının her biri farklı bir protokolle çalışır; hangisinin kullanıldığını ağ kartı bilir.

### 11.1 Aloha

Slayttaki bilgiler: Aloha, Bob Metcalfe, 1973, Hawaii adaları, radyo ağı, çarpışma, kullanım oranı %18 (ekrandan, 01:35:00). Hikâye şöyledir: Hawaii'deki adalar arasında veri aktarılmak isteniyordu. Adalar arasında kablo yerine radyo frekanslarıyla bir ağ kurulması düşünüldü. Model 1972'de oluşturuldu, 1973'te adalarda denendi.

Sorunlar hemen çıktı. Radyo sinyalinin karşıya ulaşması bir zaman alır; yüksek frekansla gönderirken karşı tarafla senkron olmak kolay değildir. İki taraf aynı frekansta aynı anda gönderirse çarpışma, hatta tıkanıklık (congestion) olur. Bağlantısız bir yöntem bile kullanılsa, çarpışma varken karşı taraf "aldım" ya da "alamadım" bile diyemez.

Aloha'da hiçbir tıkanıklık denetimi yoktur. Göndermek isteyen istasyon istediği an gönderir; karşı tarafın o an boş olup dinlemesi garanti değildir. Bu yüzden çarpışma çok yaygındır. Çarpışma kullanım oranını düşürür. Hoca %18'i şöyle yorumladı: 100 baytlık veri gönderildiğinde 18 baytı ulaşıyor, geri kalan 82 baytın başına yolda bir şey geliyor gibi düşünülebilir.

> **Ders sonrası not:** Slaytta Aloha'nın yanında Bob Metcalfe adı yazıyor. ALOHAnet büyük olasılıkla Hawaii Üniversitesi'nde Norman Abramson'ın ekibince geliştirildi; Metcalfe ise Ethernet'i Xerox'ta bu çalışmadan esinlenerek tasarladı. %18 ve %37 değerleri de taşınan baytların oranı değil, kanalın başarılı iletimle geçen en yüksek zaman oranıdır: Aloha için $\frac{1}{2e} \approx 0{,}184$, Slotted Aloha için $\frac{1}{e} \approx 0{,}368$.

### 11.2 Slotted Aloha

Kullanım oranını artırmak için Slotted Aloha geliştirildi. Burada zaman dilimlere (slot) bölünür ve istasyon yalnız slotun içinde gönderir. Hocanın örneği: dört istasyon var ve saniye dört parçaya bölünmüş; ilk çeyrekte A, ikincide B, üçüncüde C, dördüncüde D gönderiyor. Bir istasyonun slotu saniyenin ikinci çeyreğiyse ve şu an üçüncü çeyrekteysek, göndermeye başlamak için üç çeyrek daha beklemesi gerekir. Bu yöntemle kullanım oranı %37'ye çıkar.

> **Ders sonrası not:** Hocanın örneği her istasyona sabit bir slot veriyor; bu, sabit tabanlı (TDMA benzeri) bir paylaşımdır. Standart Slotted Aloha'da slotlar istasyonlara ait değildir: her istasyon herhangi bir slotun başında gönderebilir ve iki istasyon aynı slotta gönderirse yine çarpışma olur.

**Soru (hocanın sorduğu):** Bu bir çözüm mü? Teoride çözümse kullanım oranı %100 olması gerekmez mi?
**Cevap:** Ortamın fiziksel yapısından gelen hatalı iletimin dışında, istasyonların saatleri bir süre sonra birbirinden kayar. Saniye dörde bölündüğünde bu rahat görünebilir, ama gerçekte slotlar çok daha küçüktür ve bütün istasyonlarda zamanın aynı olması gerekir. Zamanı tutan elektronik devreler gürültülü çalışabilir. Hocanın örneğinde adada biri makinesini buzdolabının ya da çalışan bir çamaşır makinesinin üstüne koymuştur; oluşan manyetik alan saat sinyalini üreten devreyi bozabilir. Ayrıca istasyon başına sabit slotlu yapıda yalnız bir istasyon gönderiyorsa saniyenin dörtte üçünde hat boş kalır.

## 12. CSMA: Önce Dinle, Sonra Gönder

Slotted Aloha'yı iyileştirmek için CSMA (Carrier Sense Multiple Access) geliştirildi. Slayttaki çeşitler: Nonpersistent CSMA, 1-Persistent CSMA, p-Persistent CSMA ve CSMA/CD (ekrandan, 01:45:00 ve 01:50:00).

### 12.1 Temel Fikir ve Aynı Anda Çıkma Sorunu

Hocanın nonpersistent CSMA diye anlattığı temel fikir iki adımdır: hatta şu an veri var mı diye bak; yoksa gönder. Bütün istasyonlar böyle çalışır: önce dinler, hat boşsa gönderir.

Sorun hemen görülür. Hoca bunu karşılaşan iki kişinin birbirine yol vermeye çalışmasına benzetti: biri sağa geçer, öbürü de sağa; biri sola geçer, öbürü de sola. İki istasyon aynı anda hattı dinleyip boş bulursa ikisi de aynı anda gönderir ve yine çarpışma olur.

Çarpışmanın asıl sorunu fark edilememesidir. Çarpışma olduğu anlaşılsa "biri sussun, diğeri göndersin" denebilirdi. Ama gönderilen veriye karşılık "aldım" mesajı gelmez; karşı taraf gönderdiyse onun gönderip göndermediği de bilinemez. Örneğin kayan pencerede 7 çerçevenin hepsi gönderilir, cevap gelmez, bir süre beklenip karşı taraf dürtülür, o da ulaşmaz. Çarpışmaların hesaplanması için matematiksel formüller ve üstel çalışan yöntemler vardır.

Hoca bunu zincirleme trafik kazasına benzetti: on araba birbirine girer, trafik öyle sıkışır ki kazayı temizlemesi gereken çekiciler ve polis bile olay yerine ulaşamaz. Çarpışma çok arttığında hat hiç kullanılamaz hale gelir.

### 12.2 Hat Boşalınca Hep Birlikte Çıkmak

Hocanın örneği: on istasyon var. Yedinci istasyon sürekli veri gönderiyor, diğer dokuzu da göndermek istiyor. Hepsi hattı dinler, dolu olduğunu görür ve bekler. Hat boşaldığı anda dokuzu birden aynı anda göndermeye başlar. Hoca, kullanım oranının yeterince artmamasının temel nedeninin bu olduğunu söyledi.

Bunun için hat boşalınca hemen değil, rastgele bir süre sonra gönderilmesi önerildi (rastgelelik için belirli bir formül vardır; hoca karmaşık olduğu için slayta koymadığını söyledi). Böylece bekleyen dokuz istasyon aynı anda çıkmaz ve çarpışma azalır. p-persistent yapıda bir adım daha eklenir: rastgele süre bekledikten sonra hat yeniden dinlenir, çünkü bu arada başka biri hattı kullanmaya başlamış olabilir. Boşsa gönderilir, değilse birinci adıma dönülür. Yani çift kontrol yapılır.

**Soru (hocanın sorduğu):** İki istasyon aynı bekleme süresini üretemez mi, ya da biri birkaç milisaniye önce göndermeye başlamışken sinyali öbürüne ulaşmadan öbürü de gönderemez mi?
**Cevap:** Böyle bir durum olabilir. Bu yöntem kullanım oranını yükseltir ama %100'e çıkarmaz. Ayrıca en kötü durum hesaba katılır: birbirine fiziksel olarak en uzak iki istasyon (örneğin üçüncü ve onuncu) arasında verinin ne kadar sürede gittiği ölçülür, en kısa rastgele bekleme süresi bu sürenin katları olarak seçilir. Dinleme, en uzaktaki istasyonun sinyalinin ne kadar sürede gelebileceği bilinerek yapılır.

> **Ders sonrası not:** Hoca anlatırken çeşitleri karıştırdığını kendisi de söyledi ("van persistent'ı p persistent'a karıştırmış olduk"). Standart tanımlar şöyledir: **1-persistent** CSMA'da istasyon hat meşgulken sürekli dinler ve hat boşaldığı an olasılık 1 ile gönderir; hat boşalınca hep birlikte çıkma sorunu bu yöntemindir. **Nonpersistent** CSMA'da hat meşgulse istasyon rastgele bir süre bekleyip yeniden dinler, boşsa hemen gönderir. **p-persistent** CSMA'da hat boş bulununca p olasılıkla gönderilir, 1-p olasılıkla bir slot beklenip yeniden dinlenir.

**Soru (sohbetten gelen, hoca sonradan cevapladı):** İstasyonlar farklı frekanslar kullansa çarpışma olmaz mı?
**Cevap:** Olmaz, çünkü her farklı frekansı yakalayabilmek için o frekanslarda çalışan ayrı antenler gerekir; on frekans için on anten koymak gerekir. Frekansların içinde kullanılabilen kanallar vardır (802.11'de görülecek), ama temelde aynı frekanslarla çalışılır. 70'li ve 80'li yıllarda donanım da buna elverişli değildi.

## 13. CSMA/CD: Çarpışmayı Algılamak

Önceki yöntemlerde istasyonlar çarpışmayı fark edene kadar tekrar tekrar veri gönderir. CSMA/CD (Collision Detection) bunun üzerine çarpışmayı algılayan bir yapı ekler. Hoca bunu trafik benzetmesiyle anlattı: polis yoldaki tıkanıklığın sebebini görmek ister ama trafikten olay yerine gidemez; bir drone gönderip trafiğin yoğunluktan mı kazadan mı durduğuna bakar. On kişinin aynı anda konuştuğu bir ortamda da herkesin aynı anda konuştuğu, ortaya çıkan sinyalin özelliklerinden anlaşılabilir.

Slayttaki akış (ekrandan, 01:55:00):

```text
Bilgisayar göndermeye hazır
        |
        v
Kanalı dinle (Listen to Ch.)
  - Kanal kullanımda  --> tekrar dinle (Try Again)
  - Kanal boş         --> veriyi gönder ve kanalı dinlemeye devam et
                             |
                             +-- çarpışma yok    --> iletim tamamlandı
                             |
                             +-- çarpışma oldu   --> jamming sinyali gönder
                                                       |
                                                       v
                                  Exponential Binary Back-off algoritmasının
                                  verdiği süre kadar bekle --> tekrar dene
```

Adımlar:

1. İstasyon göndermeye hazırdır ve kanalı dinler. Kanal kullanımdaysa belirli aralıklarla tekrar dinler; çok konuşan istasyonun bir süre sonra susacağı umulur.
2. Kanal boşsa veriyi gönderir ve gönderirken kanalı dinlemeyi sürdürür. Hoca bunu kuyuya taş atıp sesini dinlemeye benzetti: gönderdiğin şey çarpıştı mı diye bir yandan dinlersin.
3. Sorun yoksa iletim tamamlanır. Burada gönderilen şey bir çerçevedir; bütün bir PDF değil. Sonraki çerçeve için aynı süreç yeniden işler.
4. Gönderirken çarpışma fark edilirse çarpışmayı temizleyen bir jamming sinyali gönderilir. Çarpışmaya karışan iki taraf da bu sinyali gönderebilir. Diğer istasyonlar da hattı dinlerken veri akışı mı yoksa jamming sinyali mi olduğunu ayırt edebilir.
5. Hat temizlendikten sonra exponential binary back-off algoritmasının ürettiği süre beklenir ve yeniden denenir.

Hoca jamming sinyalini, önemli kişilerin güvenliği için araçların üstüne konan ve bütün kablosuz trafiği kesen karıştırıcılara benzetti. Buradaki jamming sinyali ise yalnız çarpışmayı temizlemek için protokolde anlaşılmış bir sinyaldir.

**Soru:** Bekleme, jamming sinyali durana kadar mı sürüyor?
**Cevap:** Exponential binary back-off yöntemi rastgele bir bekleme süresi üretir; formülleri karışık olduğu için slayta konmamıştır, kitaplarda bulunur. Girdileri gönderim zamanı, gönderilen verinin boyutu, jamming sinyalinin ne kadar gönderildiği gibi değerlerdir; çıktısı "şu kadar süre bekle" olur. Yöntem, çarpışmaya yol açan iki tarafı farklı sürelerde bekletecek biçimde değer üretir. Süre bitince istasyon yeniden göndermeye geçer, ama yine önce hattı dinler.

> **Ek bilgi (derste anlatılmadı):** Klasik Ethernet'te back-off süresi şöyle seçilir: n. çarpışmadan sonra istasyon $0$ ile $2^{k}-1$ arasında rastgele bir tam sayı seçer ($k = \min(n, 10)$) ve bu sayı kadar slot süresi bekler. Her yeni çarpışmada aralık iki katına çıktığı için yönteme "üstel ikili geri çekilme" denir; 16 denemeden sonra çerçeve bırakılır.

## 14. "Neden 802?" Hikayesi

Hoca, bu derste sık sorulan "neden 802, neden 801 ya da 807 değil?" sorusuna verilen bir cevabı bir hikâyeyle aktardı. Hikâye, standartların çoğu zaman eski kararlara dayandığını gösteren bir benzetmedir:

Bir öğrenci, uzaya gönderilen roketlerin çaplarının neden hep aynı olduğunu sorar. Cevap şöyledir: İnsanlar önce atlarla yolculuk etmiş, yollar atların geçtiği yerlerde oluşmuştur. Tekerleğin icadıyla atların arkasına iki tekerlekli arabalar takılmış; tekerleklerin geçtiği hizada toprak sertleşmiş, ot bitmez olmuştur. Sanayi devriminden sonra tren rayları da bu eski yolların üzerine, at arabası tekerleklerinin genişliğinde döşenmiştir. Dağlar trenin genişliği kadar delinmiş, tüneller standart ölçülerde yapılmıştır. Roketler üretildikleri yerden fırlatılacakları yere trenle taşındığı için tünellere sığmak zorundadır. Sonuçta roketin çapı, atın arkasının genişliğine dayanır.

Bir öğrenci de bunu "her şey birbirine eklenerek, çok eski kurallara dayanarak ilerliyor" diye yorumladı. Hoca 802 adının ise şakayla karışık bir açıklamasını verdi: protokol kitabında 802. sayfaya denk geldiği için bu adın verildiği anlatılır. Hocanın asıl mesajı, bazı numaraların ve ölçülerin derin bir teknik sebebi olmayabileceğidir; adamlar böyle yapmak istemiş ve böyle yapmıştır.

> **Ders sonrası not:** Hoca 802 adının kökenini şaka olarak anlattı. Yaygın açıklamaya göre ad büyük olasılıkla projenin Şubat 1980'de (80-2) başlamasından gelir.

## 15. Ethernet Çerçeve Yapısı

Karşıya veri gönderirken her çerçevenin başında ve sonunda ne olacağı belirlenmelidir. IEEE 802.3 Ethernet çerçevesinin alanları (ekrandan, 02:10:00):

| Alan | Boyut | Açıklama |
|---|---|---|
| Preamble | 7 bayt | 10101010 dizisi; senkronizasyon için |
| SFD (Start of Frame Delimiter) | 1 bayt | 10101011; "veri buradan sonra başlıyor" |
| Dest. Addr (hedef adres) | 2-6 bayt | Alıcının adresi |
| Src. Addr (kaynak adres) | 2-6 bayt | Gönderenin adresi |
| Length (uzunluk) | 2 bayt | Veri alanının uzunluğu |
| Data Unit (veri) | 46-1500 bayt | Gönderilen veri |
| CRC | 4 bayt | CRC-32 hata denetimi ($4 \times 8 = 32$ bit) |

Hoca, adresin en çok 6 baytla ifade edildiğini söyledi ve bununla kaç farklı adres yazılabileceğini düşünmeyi önerdi. Uzunluk alanı için de şunu anlattı: veri uzunluğu 255 ve altındaysa bir baytta, daha büyükse iki baytta tutulabilir; örneğin 1024 baytlık veri için iki bayt gerekir. Küçük değerlerde de alan iki bayt gönderilir, ilk bayta sıfırlar doldurulur. Bu yüzden hesaplarda uzunluk alanı her zaman 2 bayt alınmalıdır.

> **Ders sonrası not:** 802.3'te uzunluk alanı her zaman 2 bayttır (16 bit, en çok 65535); "1 ya da 2 bayt" diye değişken değildir. Slayttaki "2-6 byte" değeri adres alanlarına aittir. 2 baytlık adresler büyük olasılıkla yalnız ilk 802.3 sürümünde bir seçenekti; günümüzde adresler 6 bayttır ($2^{48}$ farklı adres).

### 15.1 Örnek: Minimum Çerçeve Boyutu

Hoca bunu sınavda sorulabilecek bir soru biçiminde sordu: IEEE 802.3 Ethernet çerçeve yapısında minimum çerçeve boyutu nedir?

- Verilen: slayttaki alan boyutları; minimum çerçeve için her alanın en küçük değeri alınır.
- İşlem (hocanın toplamı): $7 + 1 + 2 + 2 + 2 + 46 + 4$
- Sonuç: $64$ bayt.

Hoca maksimum boyutun da en büyük değerler toplanarak bulunacağını, uzunluk alanının burada da 2 alınacağını söyledi.

> **Ders sonrası not:** Hocanın toplamı preamble ve SFD'yi içerir ve adresleri 2 bayt alır. Standart Ethernet'te minimum çerçeve de 64 bayttır, ama büyük olasılıkla farklı biçimde sayılır: preamble ve SFD hariç, 6 baytlık adreslerle $6 + 6 + 2 + 46 + 4 = 64$ bayt. Veri 46 bayttan kısaysa doldurma (padding) eklenir.

## 16. Ethernet Sürümleri, Metro Ethernet ve PoE

### 16.1 Paylaşımlı ve Anahtarlamalı Ethernet

Hoca, gönderilen çerçeveler için onay beklenip beklenmemesine göre değişen yöntemleri ve bağlantının baştan sürekli kurulu olduğu durumları hatırlattı. Paylaşımlı (shared) ve anahtarlamalı (switched) Ethernet aynı protokolün farklı sürümleridir. Daha önce HDLC'de hep hub üzerinden bus ya da ring topolojileri kurulmuştu; burada ise switch üzerinden adresleme yapılır ve bunun için ayrı bir protokol geliştirilmiştir. Konu geniş olduğu için ayrıntısına girilmedi; jetonlu yapılar anlatılınca daha iyi anlaşılacağı söylendi.

### 16.2 Fast Ethernet ve Gigabit Ethernet

Slayttaki sürümler (ekrandan, 02:15:00):

- **IEEE 802.3u, IEEE 802.3y, Fast Ethernet:** 10 Mbps'tan 100 Mbps'a; auto negotiation.
- **IEEE 802.3z, IEEE 802.3ab, Gigabit Ethernet:** Cat5/5e/6/7/8 kablolar; 100 Mbps'tan 1000 Mbps'a; auto negotiation.

Auto negotiation, iki tarafın karşılıklı anlaşarak iletim hızını belirlemesidir. Bir taraf 100 Mbps gönderebilse de karşı taraf o hızda alamıyorsa iki taraf daha düşük bir hızda anlaşır. Hoca bunu, bir hizmet sağlayıcıdan hattın kapasitesinden düşük bir hız paketi almaya benzetti, ama buradaki konunun yerel ağlar olduğunu vurguladı.

Bunların yanında 10 Gigabit Ethernet ve 100 Gigabit Ethernet (100G) için de 802.3 ailesinde ayrı protokoller vardır. Hocanın hesabı: 100 Gbps saniyede 100 gigabit demektir; 8'e bölünce saniyede yaklaşık 12 gigabayt eder.

- Verilen: $100$ Gbit/s
- İşlem: $100 / 8$
- Sonuç: $12{,}5$ GB/s (hoca yuvarlayarak "12 gigabayt" dedi).

Bu hızlar en çok yerel ağda iki bilgisayar arasında kullanılır. İnternet bağlantısı söz konusu olduğunda bu hızlara henüz ulaşılamaz, ama tasarlanan protokoller bunları mümkün kılar.

### 16.3 Metro Ethernet

Ethernet kavramı her zaman yerel ağlarla özdeşleşmiştir, çünkü kullanılan Cat kabloların menzili kısadır (birkaç metreden en çok 100 metreye kadar). Kablo uzadıkça, Cat 7 bile kullanılsa, sinyal zayıflar (zayıflama) ve gürültü artar; hoca 20 metrelik bir kabloyla 2-3 metrelik kablo arasında performansın belirgin biçimde düştüğünü örnek verdi. Ancak az önce geçilen protokollerin bazılarında kablolar 80-90 kilometreye kadar veri iletebilir.

Metro Ethernet, Ethernet'i yerel ağın dışına, kampüs, geniş alan ve metropolitan alan ağlarına yayan yapı ve protokollerdir. 80 kilometrelik bir hatla, iki yöne düşünüldüğünde büyük bir şehri kapsayabilecek bir metropolitan ağ kurulabilir. Bu yüksek hızlar büyük hatlar içindir: örneğin bir üniversiteye gelen ve oradan çıkan hat üzerinden saniyede 12 gigabaytlık verinin gidip gelmesi normaldir, çünkü binlerce kullanıcı aynı anda veri alıp gönderir.

### 16.4 Power over Ethernet (PoE)

Power over Ethernet, Ethernet hattı üzerinden veriyle birlikte elektrik de taşımaktır. Hoca bunu, cihaz seçerken bakılmaya değer bir özellik olarak tanıttı.

**Soru/katkı:** Bir öğrenci, PoE'nin özellikle IP kameralarda tercih edildiğini, Ethernet kablosundaki 4 çiftin yalnız 2'sinin veri için kullanıldığını ve boştaki çiftlerin cihaza güç taşımak için kullanıldığını söyledi.
**Cevap:** Hoca, gücün illa iki telden taşınmak zorunda olmadığını, farklı sayıda tel de kullanılabileceğini ekledi. Genel mantık şudur: cihaz ayrıca fişe takılmaz, yalnız Ethernet kablosu takılır ve kablo hem gücü hem veriyi taşır. Bunun için hem cihazın hem hattın PoE'yi desteklemesi gerekir. Hoca güvenlik kameralarını ve alev dedektörlerini örnek verdi: içeri tek bir kablo girer, hem cihazı besler hem de alarm bilgisini merkezi bir yere iletir. PoE'nin nesnelerin interneti ile birlikte daha sık karşımıza çıkacağını söyledi.

PoE ile genelde DC akım gönderilir ve yalnız düşük güçlü cihazlar beslenebilir; buzdolabı gibi bir cihaz Ethernet'ten beslenemez. Hoca üst sınırı 24-30 vat civarı diye verdi.

> **Ders sonrası not:** PoE standartlarına göre kaynak tarafındaki güç büyük olasılıkla 802.3af'te 15,4 W, 802.3at'te (PoE+) 30 W, 802.3bt'de ise 60-90 W düzeyindedir. Yani 30 W sınırı yalnız eski sürümler için geçerlidir.

**Soru:** Metro Ethernet kısaca tekrar açıklanabilir mi?
**Cevap:** Ethernet her zaman yerel ağlarla özdeşleşmiş bir kavramdır, çünkü kabloların menzili kısadır. Uzun mesafeli protokoller (ör. 80 km) sayesinde Ethernet; kampüs, geniş alan ve metropolitan alan ağlarına yaygınlaştırılabilir. Metro Ethernet bu yaygınlaştırmayı ve ona yönelik protokolleri ifade eder.

**Soru (sohbetten aktarıldı):** Bilgisayarın içinde de bu kadar hızlı iletim var mı?
**Cevap:** Evet, olabilir. SSD'lere gigabit düzeyinde yazılır; ön belleğe (cache) ve RAM'e okuma-yazma çok hızlıdır. Ancak burada ana kart üzerindeki veri yolu kullanılır ve bunun bu anlamda bir protokolü yoktur. Hata oranı çok düşüktür, çarpışma ya da tıkanıklık olmaz. Mikroişlemci derslerinde görülen veri, adres ve kontrol bacakları bu aktarımı sağlar.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:17:28): Bir I-frame'de "sana 0 numaralı çerçevemi gönderiyorum, senin 0 numaralı çerçeveni aldım, 1'i bekliyorum" bilgisi birlikte gönderiliyor. Verinin içinde onay bilgisinin de gönderilmesine ne ad verilir?

> **Çözüm:** Piggybacking. Veri çerçevesinin N(R) alanı, karşı taraftan alınan çerçevelerin onayını taşır; ayrıca bir onay çerçevesi göndermek gerekmez.

**Soru 2** (derste sözlü, 00:21:26): Noktadan noktaya örnekte A, I, 0, 0 gönderdi. B'nin gönderecek verisi olmasaydı cevabı ne olurdu?

> **Çözüm:** B, I-frame yerine S-frame RR, 1 gönderirdi: "0'ı aldım, 1'i bekliyorum." Onay mutlaka gönderilir; yoksa A penceresini kaydıramaz.

**Soru 3** (ekrandan, 00:30:00): A, I, 3, 0; I, 4, 0; I, 5, 0 çerçevelerini gönderiyor ve 4 numaralı çerçeve yolda bozuluyor. B ne zaman ve hangi çerçeveyle tepki verir, Go-Back-N'de hangi çerçeveler yeniden gönderilir?

> **Çözüm:** B, 5 numaralı çerçeveyi aldığında 4'ün kaybolduğunu anlar ve S-frame REJ, 4 (denetim alanı 10, 01, P/F, 100) gönderir. Go-Back-N'de 4 ve 5 yeniden gönderilir. Selective reject kullanılsaydı yalnız 4 gönderilirdi.

**Soru 4** (derste sözlü, 01:34:48): Slotted Aloha teoride bir çözümse kullanım oranı neden %100 değil de %37'dir?

> **Çözüm:** Derste verilen cevap: ortamın fiziksel hatalarının yanında istasyonların saatleri zamanla senkron kalamaz; slotlar küçüldükçe bütün istasyonlarda zamanın aynı olması zorlaşır. Ayrıca istasyon başına sabit slotta tek istasyon gönderirken hattın büyük kısmı boş kalır.

**Soru 5** (derste sözlü, 01:45:55): Rastgele bekleme kullanan CSMA'da iki istasyon aynı bekleme süresini üretirse ya da biri göndermeye başlamışken sinyali öbürüne ulaşmadan öbürü de gönderirse ne olur?

> **Çözüm:** Çarpışma yine olabilir; yöntem kullanım oranını artırır ama %100 yapmaz. Bu riski azaltmak için en kısa rastgele bekleme süresi, birbirine en uzak iki istasyon arasındaki yayılma süresinin katları olarak seçilir.

**Soru 6** (derste sözlü, 02:11:19; ekrandan, 02:10:00): IEEE 802.3 Ethernet çerçeve yapısında minimum çerçeve boyutu nedir? Maksimum boyutu da benzer biçimde hesaplayın.

> **Çözüm:** Derste verilen minimum: $7 + 1 + 2 + 2 + 2 + 46 + 4 = 64$ bayt (slayttaki en küçük değerler, uzunluk alanı 2 bayt).

> **Çözüm (maksimum, derste verilmedi):** Slayttaki en büyük değerlerle $7 + 1 + 6 + 6 + 2 + 1500 + 4 = 1526$ bayt. Standart sayımda preamble ve SFD hariç tutulur: minimum $6 + 6 + 2 + 46 + 4 = 64$ bayt, maksimum $6 + 6 + 2 + 1500 + 4 = 1518$ bayt (python ile doğrulandı).

## Dersin Toparlaması

Dersin ilk yarısında HDLC'nin nasıl işlediği zaman çizelgeleri ve çerçeve bitleri üzerinden gösterildi. Bağlantı U-frame'lerle (SABM/UA, DISC/UA) kurulup kapatılır. Veri I-frame'lerle taşınır ve N(S), N(R) numaralarıyla izlenir. Onay ya veriyle birlikte (piggybacking) ya da ayrı bir S-frame ile (RR) gönderilir. RNR alıcının meşgul olduğunu, REJ ise Go-Back-N ile yeniden gönderimi bildirir. Çok noktalı yapıda RR, P=1 poll, RNR, P=1 select anlamına gelir. Birleşik modda iki taraf da birincil rolünü üstlenebilir.

İkinci yarıda yerel ağların veri bağı protokollerine geçildi. IEEE 802 projesi veri bağı katmanını MAC ve LLC alt katmanlarına böler ve protokoller arasında uyumluluk sağlar. Ethernet'in kökü olan Aloha'dan Slotted Aloha'ya, oradan CSMA çeşitlerine ve CSMA/CD'ye uzanan gelişim, ortak ortamda çarpışmayı azaltma ve kullanım oranını artırma çabası olarak anlatıldı. Ethernet çerçeve yapısı, Fast ve Gigabit Ethernet, Metro Ethernet ve PoE ile 802.3 tamamlandı. Sonraki haftalarda jetonlu yapılar (802.4 Token Bus, 802.5 Token Ring) ve 802.11 Wi-Fi protokollerinin görüleceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
