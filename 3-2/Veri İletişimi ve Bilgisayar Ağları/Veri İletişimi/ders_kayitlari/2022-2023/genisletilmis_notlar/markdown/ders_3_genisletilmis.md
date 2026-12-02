# Ders 3 Genişletilmiş Notu: Devre ve Paket Anahtarlama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Anahtarlamanın Dersteki Yeri
- 2. Yayımlamalı ve Anahtarlamalı Ağlar
- 3. Devre Anahtarlama
- 4. Uzay Bölmeli Devre Anahtarlama
- 5. Zaman Bölmeli Anahtarlama ve Melez Yapılar
- 6. Kontrol Sinyalleşmesi
- 7. Paket Anahtarlama
- 8. Datagram Yaklaşımı ve Yönlendirme
- 9. Zahiri Devre (Virtual Circuit)
- 10. Paket Büyüklüğünün Başarıma Etkisi
- 11. Devre ve Paket Anahtarlamanın Karşılaştırılması
- Örnek Sorular
- Dersin Toparlaması

## 1. Anahtarlamanın Dersteki Yeri

Ders slaytlar paylaşılarak çevrim içi anlatıldı. Konu anahtarlamaydı (switching). Hoca önce konunun dersin kapsamındaki yerini açıkladı. Bölümdeki ağ dersleri iki parçaya ayrılmıştır: veri iletişimi (datacom) temelde ikinci katmana kadar olan işleri ele alır; ağ katmanı ve üstü ise ayrı bir ağ teknolojileri dersinde işlenir. Bu yüzden anahtarlama burada tüm ayrıntısıyla değil, katmanlar arası bağlantıların yerine oturması için genel hatlarıyla konuşuldu.

Anahtarlamanın çıkış noktası şudur: çok sayıda cihazın birbiriyle iletişim kurabilmesi için bir şekilde birbirine bağlanması gerekir. İki cihaz varsa noktadan noktaya (point-to-point) bağlantı yeterlidir; geniş alan ağlarında sıkça yapılan da budur. Cihaz sayısı arttığında bu modeli sürdürmek herkesin herkese bağlı olduğu bir mesh topolojisi doğurur. Bu da maliyetli ve verimsizdir.

Alternatif olarak bütün cihazlar merkezi bir noktaya bağlanabilir ya da ortak bir yol (bus) topolojisi kurulabilir. Bu yapılarda ise cihaz başına düşen kapasite azalır ve mesafe sınırı ortaya çıkar.

## 2. Yayımlamalı ve Anahtarlamalı Ağlar

Slaytta bilgisayar ağlarının genel olarak iki yapıyla karşımıza çıktığı yazıyordu: broadcast (yayımlamalı) ve switched (anahtarlamalı) (ekrandan, 00:05:00).

- **Yayımlamalı yapı:** Paylaşılan bir iletim ortamının kullanılması esasına dayanır ve yerel alan ağlarında kullanılır. Herkes aynı ortama aynı anda erişir. Hoca, önceki derste en son 802.11 (Wi-Fi) konuşulduğu için akılda yalnız Wi-Fi kalmış olabileceğini, ama Ethernet, Token Ring ve Token Bus'ın da ortak bir ortamı kullanan yayımlamalı yapılar olduğunu hatırlattı.
- **Anahtarlamalı yapı:** Birbirinden uzaktaki bilgisayar sistemlerini bir araya getirmek için geniş alan ağlarında tercih edilir. İki uç, ara elemanlar üzerinden atlamalar yapılarak konuşturulur. Örneğin A'dan Z'ye giden veri önce C'ye, C'den T'ye, T'den X'e, X'ten Z'ye gider. Bu atlama devre, paket ya da mesaj düzeyinde yapılabilir; hangisinin kullanılacağı altyapı teknolojisine bağlıdır.

Anahtarlamalı ağlarda veri, ağı oluşturan ara elemanların (node, düğüm) üzerinden geçmek kaydıyla iletilir (ekrandan, 00:15:00). Bu ara elemanlar bir yönlendirici (router) da olabilir, bir bilgisayar sistemi de. Günümüzde akla gelen iki temel teknik devre ve paket anahtarlamadır:

- Devre anahtarlama kısmen basittir ve sabit bir iletim hızı sağlayabilir.
- Paket anahtarlama daha karmaşıktır ama değişken iletim hızlarına imkân verir.

İnternette kullanılan paket anahtarlamadır; devre anahtarlama ise özellikle servis sağlayıcıların sunduğu geniş alan bağlantı türlerinde hâlâ kullanılmaktadır.

## 3. Devre Anahtarlama

### 3.1 Temel Fikir

Devre anahtarlamalı ağ, haberleşecek iki düğüm arasında doğrudan bir hattın (devrenin) kurulmasından sorumludur. Hoca bunu eski telefon santralleriyle anlattı: eski filmlerde biri telefonu kaldırıp "bana şu şehri bağla" der; santraldeki görevli elindeki atlama kablolarının bir ucunu bir yere, diğer ucunu başka bir yere takar. Sinyal bir üst santrale, oradan daha üste çıkar, sonra hedefe doğru aşağı inerek en uç noktaya kadar bağlanır. Yapılan iş bundan ibarettir.

Günümüzde de servis sağlayıcıların verdiği bazı hizmetlerde en azından bir yere kadar devre anahtarlama vardır; üstünde IP ile paket anahtarlama devam eder. Hoca dial-up interneti, ISDN'i ve ADSL'i örnek verdi: bunlarda devre anahtarlama yerel döngü (local loop) kısmındadır, sonrasında başka bir yapıya geçilir.

### 3.2 Örnek Ağ ve Yol Seçimi

Slaytta bir bulut içinde 1'den 6'ya numaralı düğümler ve buluta bağlı A, B, C bilgisayarları vardı (ekrandan, 00:20:00). Bulut bir servis sağlayıcının iç ağını temsil eder. Karedeki bağlantılar şunlardır:

| Düğüm | Bağlı olduğu düğümler |
|---|---|
| A | 1 |
| 1 | A, 2, 3 |
| 2 | 1, 4, 5 |
| 3 | 1, 4, 6 |
| 4 | 2, 3, 6 |
| 5 | 2, 6, B |
| 6 | 3, 4, 5, C |

A'dan B'ye 1-2-5, 1-3-4-2-5 ya da 1-3-6-5 gibi farklı yollarla gidilebilir. Hangi yolun seçileceği alttaki sistemle doğrudan ilişkilidir. Bir düğüme bağlı olan tek abone A değildir; her düğümde başka aboneler de vardır. Bu abonelerin trafiği yukarı doğru (uplink) çıkar ve bu yüzden yukarıda, aşağı doğru bağlantılara göre daha yüksek kapasiteli hatlar kullanılır (trunk hatlar; hoca daha önce konuşulan T1, T2, T3 hatlarını hatırlattı). Bu hatların paylaşılması gerekir; paylaşım daha önce görülen çoğullama teknikleriyle (TDM, FDM) yapılır.

Yol seçimi bir ölçüte göre yapılır. Ayrıntısı ağ teknolojileri dersinde görülecek olsa da hoca şu örneği verdi: gelen trafik bir hizmet kalitesi (QoS) isteyebilir; örneğin 1 Mbit ya da 10 Mbit bant genişliği, gecikme ya da jitter için belli sınırlar. Her hattın bir kapasitesi vardır ve üzerinden daha önce kurulmuş bağlantılar vardır; önemli olan kalan kapasitedir. 1-2 hattında kalan kapasite 1 Mbit'i karşılamıyorsa 3 yönü denenir; 3'ten sonra duruma göre 4 seçilip 2'ye ve oradan 5'e, ya da 4'ten 6'ya ve 6'dan 5'e gidilebilir.

### 3.3 Üç Aşama: Kurulum, İletim, Sonlandırma

1. **Bağlantının kurulması:** Telefonu kaldırıp çevir sesini alır, numarayı çevirirsiniz. Beklediğiniz sürede anahtarlama yapılır ve karşı tarafa ulaşılır. Ardından karşı tarafın telefonu çalar (sizin duyduğunuz çalma sesiyle karşı tarafın çalması aynı anda değildir). Karşı taraf bağlantıyı kabul ederse bir sonraki aşamaya geçilir.
2. **Veri iletimi:** Gönderilecek ve alınacak ne varsa iletilir. Size bir kanal ayrılmıştır; örneğin 1 Mbit istediyseniz ve onda birini kullansanız da o kapasite sizindir.
3. **Bağlantının sonlandırılması:** İş bittiğinde devreye dahil olan herkesin bundan haberdar olması, bunu onaylaması ve kullandıkları kapasiteyi boşaltması gerekir.

## 4. Uzay Bölmeli Devre Anahtarlama

Devre anahtarlamalı yapılar uzay bölmeli (space division) ve zaman bölmeli (time division) olarak iki grupta incelenir.

### 4.1 Crossbar Anahtar

Slayta göre uzay bölmeli anahtarlama, örneksel telefon şebekeleri için tasarlanmış anahtarlara verilen en genel isimdir; en yaygın olarak Cross-Bar (çapraz çubuk) ve çok kademeli anahtarlar (multistage switch) kullanılır (ekrandan, 00:25:00).

Cross-Bar anahtarlar N giriş hattını M çıkış hattına bağlar. Her kesişim noktasında bir transistör kullanılarak giriş ve çıkış hatları birbirine bağlanır. Bunu N satır ve M sütundan oluşan bir ızgara gibi düşünebilirsiniz: her satırın her sütunla kesiştiği yerde bir anahtarlama elemanı vardır. Bu yüzden gereken eleman sayısı

$$N \times M$$

olur.

Bu yapının sorunu önce maliyettir; ama maliyetin bir kısmı da boşa harcanır. Herhangi bir anda bütün girişler aktif olsa bile N giriş en çok N çıkışa bağlanır; yani aynı anda en çok N eleman kullanılır. Bulundurulan eleman sayısı ise $N \times M$'dir. Slayttaki ifadeyle, tam kapasitede bile aktif elemanların toplam elemanlara oranı

$$\frac{N}{N \times M}$$

kadardır. M büyüdükçe sorun büyür, çünkü yatırımın çoğu kullanılmaz.

### 4.2 Çok Kademeli Anahtar

Çok kademeli anahtarlar, crossbar anahtarların kademeli olarak birbirine bağlanmasıyla oluşturulur (ekrandan, 00:30:00). Tek bir büyük crossbar yerine küçük crossbar'lar art arda kullanılır.

Slayttaki örnek 15 giriş ve 15 çıkış içindir. Tek bir crossbar ile gereken eleman sayısı slaytta "255 (15x15)" olarak yazılıydı; çok kademeli yapıda ise 78 ($3 \times 5 \times 2 + 2 \times 3 \times 3 + 3 \times 2 \times 5$) (ekrandan, 00:30:00). Hoca yapıyı şöyle anlattı: 15 giriş üç tane beşli giriş grubuna ayrılır, bunların çıkışları ikili tutulur, o ikililerin çıkışları üç girişli ve üç çıkışlı ayrı bileşenlere bağlanır ve böyle katman katman gidilir.

Adım adım hesap:

- Birinci kademe: 3 tane $5 \times 2$ crossbar, $3 \cdot 5 \cdot 2 = 30$ eleman.
- Orta kademe: 2 tane $3 \times 3$ crossbar, $2 \cdot 3 \cdot 3 = 18$ eleman.
- Son kademe: 3 tane $2 \times 5$ crossbar, $3 \cdot 2 \cdot 5 = 30$ eleman.
- Toplam: $30 + 18 + 30 = 78$ eleman.

> **Ders sonrası not:** Slaytta ve anlatımda tek crossbar için 255 eleman dendi; $15 \times 15 = 225$'tir. Doğru karşılaştırma 225 ile 78'dir (python ile kontrol edildi).

Kademeli yapının ikinci faydası hata toleransıdır (failover). 15 giriş tek noktada toplanmadığı ve ara kademelerde birden fazla yol bulunduğu için ara elemanlardan biri bozulsa bile anahtarlamaya devam etme şansı vardır. Slaytta bunun "arada kullanılan anahtarlar sayesinde iki uç arasında alternatif bağlantı imkânları" olarak yazıldığı ve istatistiksel olarak bu yapılarda mevcut anahtarlama elemanlarının %25 kadarının kullanıldığı belirtiliyordu (ekrandan, 00:30:00).

## 5. Zaman Bölmeli Anahtarlama ve Melez Yapılar

### 5.1 Zaman Bölmeli Çoğullamanın Hatırlatılması

Zaman bölmeli çoğullamada (TDM) kaynak doğrudan bölünmez; kaynağın kullanım süresi slotlara bölünür ve slotlar farklı kullanıcılara atanır. Bunun artısı çarpışma (collision) olasılığının düşük olmasıdır. Eksisi ise söyleyecek bir şeyi olmayanların slotunun da beklenmesidir.

Hoca örneği şöyle kurdu: A, B, C ve D adında dört kullanıcı var; statik atamada A birinci, B ikinci, C üçüncü, D dördüncü slotu kullanıyor. A'nın gönderecek çok verisi var, diğerlerinin hiç yok. Yine de A iki slot kullanmak için arada üç slot beklemek zorundadır.

Bu sorun atama dinamik yapılarak çözülebilir: ihtiyacı olan, ihtiyacı olduğunda slot ister. Ama statik atamada slotun sırası verinin kimden geldiğini zaten söylüyordu; dinamik atamada her slota aktarılan bilgiyle birlikte **adres bilgisi** de eklenmelidir.

### 5.2 Time Slot Interchange (TSI)

Saf zaman bölmeli çoğullamada A, B, C ve D'den gelen bilgi geldiği sırayla hatta çıkar. Bazı özel durumlarda bu sıranın değişmesi istenebilir. Bunun için Time Slot Interchange (TSI) adı verilen, üzerinde bellek bulunan basit bir cihaz kullanılır. Örneğin C ve D öne geçecekse TSI, A ve B'yi tampona alır, önce C'yi ve D'yi çıkarır, sonra A ve B'yi çıkarır.

<!-- BELİRSİZ: Altyazıda cihazın adı "Time Slot Interface", kısaltması "TSE" diye geçiyor; yaygın adı Time Slot Interchange (TSI) olduğu için böyle yazıldı. İlgili slaytın karesi yok. -->

### 5.3 Melez Anahtarlama

Zaman ve uzay bölmeli anahtarlama bir arada kullanılabilir. Slayta göre her iki tekniğin özelliklerinden yararlanan melez yapılar kurularak hem kullanılacak düğüm sayısı hem de iletim sırasında oluşan gecikmeler azaltılabilir (ekrandan, 00:35:00). Slayttaki örnekler:

- TST (Time-Space-Time)
- TSST (Time-Space-Space-Time)
- STTS (Space-Time-Time-Space)

Hoca amacın, farklı alanlarda (zaman ve uzay) anahtarlama yaparak gereken anahtarlama elemanı sayısını azaltmak olduğunu söyledi. 15x15 örneğinde eleman sayısı 78'e indi; ama bine bin gibi büyük bir anahtarda tek bir yöntemle milyon mertebesinde eleman gerekirken birden fazla yöntemi birleştirmek sayıyı çok daha fazla düşürür.

## 6. Kontrol Sinyalleşmesi

### 6.1 Ne İçin Gerekli?

Devre anahtarlamalı ağlarda bağlantının tesisi, yönetilmesi ve sonlandırılması amacıyla özel kontrol sinyalleşmeleri kullanılır. Bu sinyalleşme abone-santral, santraller arası ve santral-yönetim merkezleri arasında yapılır (ekrandan, 00:40:00). Üç alanda taşınan bilgi farklıdır. Abone-santral ve santral-santral sinyalleşmeleri birbirine benzer; santral-yönetim sinyalleşmesi ise genelde hat kapasitesi, cihaz durumu ve performans gibi telemetri bilgilerini taşır.

Slayttaki görevler (ekrandan, 00:40:00):

- Aboneye çevir, meşgul ve karşı tarafın çalmasını ifade eden seslerin verilmesi,
- Bağlantı kurmak için abone tarafından tuşlanan ya da çevrilen numaraların santrale aktarılması,
- Santraller arasında bir bağlantının kurulamadığını, sonlandırıldığını ya da bitirildiğini belirleyen bilgilerin yollanması,
- Abonenin telefonunun aranmasını takiben çalmasını sağlayan sinyalin yollanması,
- Faturalama amaçlı işlevleri yerine getirebilmek için bilgi aktarılması,
- Santraller arasındaki bağlantıların (trunk) durumları hakkında rotalama ve bakım amaçlı bilgilerin taşınması,
- Hata bulmaya yarayan ya da sistem sorunlarını izole edebilmek amacıyla kullanılabilecek bilgilerin aktarılması,
- Özel amaçlı cihazların (uydu kanallarını kullanan) kontrolü için gerekli sinyaller.

Hoca bazı maddeleri açtı. Abonenin tuşladığı numara santrale, oradan diğer santrallere sonuna kadar aktarılmalıdır. Uç noktaya ulaşıldığında telefonun çalması için bir sinyal gerekir. Faturalama (accounting) için de sinyalleşme gerekir: hoca farklı ülkelerde farklı ücretlendirme modelleri olduğunu (ör. kullanıldığı gün başına hak düşen ön ödemeli kartlar, belli saniyede bir düşen kontör) örnek verdi; hangi model kullanılırsa kullanılsın bu bilginin merkeze iletilmesi gerekir. Santraller arasındaki trunk hatlar, üzerinden hiç konuşma geçmese bile çalışıp çalışmadığını denetlemek için sinyalleşmeye ihtiyaç duyar. Sistemi oluşturan cihazların durumlarıyla ilgili kontrol mesajları da gerekir.

### 6.2 Sinyalleşme Türleri

Sinyalleşme iki ana yolla yapılabilir:

- **Kanal içi (in-channel) sinyalleşme:** Kontrol sinyalleri, veri aktarımı için kullanılan kanalla aynı kanaldan taşınır. İki türü vardır:
  - **Band içi (in-band):** Sesi taşıyan frekans bandı aynı zamanda kontrol sinyallerini de taşır; ses ya da veriyle kontrol sinyali bir arada yollanır.
  - **Band dışı (out-of-band):** Kontrol ve ses sinyalleri aynı kanalı kullanır ama farklı frekans aralıklarından gönderilir. Avantajı, ses iletimi yokken de kontrol sinyali gönderilebilmesidir; band içinde kontrol bilgisinin gitmesi için ses aktarımının da olması gerekir.
- **Ortak kanal (common channel) sinyalleşmesi:** Sinyalleşme ayrı bir kanal üzerinden yapılır. Örnek ISDN'dir: B kanalı, D kanalı gibi her kanalın belirli bir görevi vardır. Bu sayede bağlantı kurma ve kontrol bilgisinin aktarılması gibi işler hızlanır.

> **Ek bilgi (derste anlatılmadı):** ISDN'de B (bearer) kanalları kullanıcı verisini ya da sesi, D kanalı ise sinyalleşme bilgisini taşır. Telefon şebekelerinde yaygın ortak kanal sinyalleşme sistemi büyük olasılıkla SS7 (Signaling System No. 7) olarak bilinir.

## 7. Paket Anahtarlama

### 7.1 Devre Anahtarlama Neden Yetmedi?

İnternet önce telefon hatları üzerinden yayılmaya başladı: önce örneksel yapı üzerinden, sonra ISDN ve ADSL ile sayısala geçildi. Telefon yapısı devre anahtarlamalıdır ve taşınan verinin bir karakteristiği vardır: konuşma için belli bir örnekleme hızı ve dolayısıyla belli bir bant genişliği kullanılır; siz konuşmasanız da bu bant genişliğinde aynı miktarda veri aktarılır.

Bilgisayar ağlarında ise trafik patlamalıdır (bursty). Bir anda 4K video izlemeye başlayıp bant genişliğini çok yoğun kullanabilir, biraz sonra yalnız metin tabanlı bir haberleşmeyle neredeyse hiç kullanmayabilirsiniz. Hattın kullanım şekli sürekli değişir. Bu yüzden devre anahtarlamalı yapılar günümüzün veri trafiği için en uygun çözüm değildir ve paket anahtarlamalı yapıya ihtiyaç duyulur.

### 7.2 Paket Anahtarlamanın Özellikleri

Slayta göre paket anahtarlamalı yapılar şu özellikleri dikkate alındığında veri haberleşmesi için daha uygun bir çözümdür (ekrandan, 00:45:00):

- Ücretlendirmenin bağlantı süresinden çok yollanan bilgi miktarına göre yapılması,
- Farklı zamanlarda oluşabilecek trafik patlamalarının ihtiyacı olan ek kapasitenin sağlanmasına imkân vermesi,
- Değişken durumlara karşı daha çabuk tepki verebilmesi, uyarlanabilir (adaptive) olması.

Hoca bu maddeleri devre anahtarlamayla karşılaştırarak açtı. Devre anahtarlamada iletim için devreyi kullandığınız süre boyunca ödeme yaparsınız; paket anahtarlamada ücret aktarılan veri miktarına göredir. Kapasite açısından iki durumda da fiziksel hattın sınırları içindesiniz; ama devre anahtarlamanın temel örneği olan ses iletiminde, ortamın kapasitesi daha yüksek olsa bile size ayrılan kapasiteyle sınırlısınız.

Uyarlanabilirlik açısından, devre anahtarlamada baştan sona fiziksel bir bağlantı kurulur ve herhangi bir noktada sorun çıkınca devre ortadan kalkar; devre yeniden kurulmalı ve yapı destekliyorsa iletim kaldığı yerden sürmelidir. Paket anahtarlamada ise verinin hangi yöne gideceğine veri düğüme ulaştığında, dinamik olarak karar verilir. Benzer bir paket daha önce A yönüne gönderildiyse bu kez B yönüne gönderilebilir; çünkü A yönü çalışmıyor olabilir ya da o yöndeki tamponlar dolmuş, tıkanıklık (congestion) oluşmuştur. Hocanın ifadesiyle "yangına körükle gitmemek" için paket öbür tarafa yollanır. Böylece iletişimi sürdürme olasılığı artar.

### 7.3 Tarihçe: Hiyerarşik Telefon Ağından Mesh'e

Telefon şebekesi hiyerarşiktir: toll office'ler kademe kademe dizilir, orijinal yapıda beş seviye vardır. Mahalledeki santral bir üst seviyedeki santrale, o bir üstüne bağlanır; trafik uplink'lerle yukarı çıkar, bir merkezde toplanır, başka bir merkeze bağlanır ve tekrar aşağı dağılır. Bu yapı yerel yıldız topolojilerinden oluşur. Üst seviyedeki bir santral arızalanır ya da saldırıya uğrarsa ağ en az iki parçaya kopar.

1960'larda bir saldırı durumunda haberleşmenin nasıl süreceği sorusu bu sorunu gündeme getirdi. Çözüm, Baran isimli bir araştırmacının ortaya attığı fikre dayanır ("Baran's Network" diye aratılırsa ayrıntısı bulunabilir): cihazları mesh'e yakın bir topolojiyle bağlamak ve yönlendirmeyi dinamik yapmak. Paket anahtarlamanın bütün fikri budur. ARPANET ve ardından internet de böyle gelişti: önce üniversiteler, bugünkü yönlendiricilerin dev hâli olan cihazlarla noktadan noktaya bağlandı; sonra bu bağlantılar çoğaltılarak mesh'e yaklaştırıldı. Hoca bunun herkesi herkese bağlamak anlamına gelmediğini, bir şehirdeki üniversitenin birkaç farklı şehre, onların da başka şehirlere bağlanması gibi çoklu bağlantılar kurulduğunu anlattı.

## 8. Datagram Yaklaşımı ve Yönlendirme

### 8.1 Datagram

Paket anahtarlamalı yapıda kullanılan servise ya da oluşan ağa zaman zaman datagram denir; "datagram network" ya da paket yerine "datagram" ifadesi duyulabilir.

Hoca TCP/IP'yi örnek verdi. IP katmanı paket anahtarlamalıdır. Üstündeki TCP (Transmission Control Protocol) sizin yerinize sanal bir bağlantı kurar; devre anahtarlamalı değildir ama bağlantı yönelimlidir (connection oriented). Paket kaybı ya da bağlantı kopması gibi durumları yönetir. UDP (User Datagram Protocol) ile gönderilen veri ise tamamen paket anahtarlama mantığıyla karşıya gider ya da gitmez; gitmesinden, gitmemesinden, hatalı gitmesinden kimse sorumlu değildir; bunu isteyen kendisi yapmalıdır.

> **Ders sonrası not:** Altyazıda TCP'nin açılımı "Transport Control Protocol" diye geçiyor; doğrusu Transmission Control Protocol'dür.

Datagram adı posta, telefon, telgraf hizmetlerine benzetmeden gelir. Telgrafta (telegram) bir yazı gönderilir; burada ise veri gönderilir, bu yüzden datagram denir. Benzetmenin bir nedeni de yoldur: bir şehirden başka bir şehre gönderilen telgraf farklı şehirler üzerinden gidebilir; datagramlar da o anki duruma göre farklı noktalardan gidebilir.

Slayttaki maddeler (ekrandan, 00:55:00):

- Alışılagelmiş posta sistemi datagram yaklaşımının en iyi örneğidir: paketin alıcısına ulaşması için mümkün olan tüm çaba gösterilir, ama iki nokta arasında yollanan paketlerin gönderildikleri sırada geleceğinin garantisi yoktur.
- Her paket, altyapının o anki durumuna göre ara düğümlerdeki cihazlar tarafından farklı bir yol üzerinden iletilebilir.
- Paketlerin her ara düğümde ne tarafa yönlendirileceğinin belirlenmesi gerekir. Bunun için her düğümde bir rota tablosu olması, bunun güncel tutulması ve düğümün bu tablo üzerinde gerekli işlemleri yapabilecek işlem kabiliyetine sahip olması gerekir.
- Her düğümde uygun yolun belirlenebilmesi için yollanan her paketin başında gönderenin ve alıcının adres bilgileri bulunmalıdır.

### 8.2 Yönlendirme Algoritmaları

Her düğümde yönlendirme (routing) yapılmalıdır. Ayrıntılar ağ teknolojileri dersine bırakıldı, ama hoca genel bir çerçeve verdi. Rotalama algoritmaları farklı şekillerde sınıflandırılabilir; örneğin proaktif ve reaktif algoritmalar vardır. Proaktif bir algoritma önceden hazırlık yapar. Bir rotalama ölçütü vardır: maliyet, atlama (hop) sayısı, süre, gecikme ya da bant genişliği olabilir. Her ölçüt için bilginin sürekli toplanıp güncel tutulması gerekir. Örneğin üç ayrı bağlantısı olan bir yönlendirici, bu bağlantıların gecikme bilgisini güncel tutmalı; periyodik olarak bağlantının diğer ucunda kimin olduğunu, bilginin değişip değişmediğini kontrol etmeli ve bunları bir yerde saklamalıdır. Bu bilgilerin saklandığı yapı rota tablosudur (routing table).

### 8.3 Rota Tablosunun Büyüklüğü ve Adres Toplama

Rota tablosunun optimizasyonu ayrı bir problemdir. Hoca TCP/IP üzerinden anlattı:

- **Classful adresleme:** İlk kullanılan yöntemde adresin hangi aralıkta olduğu, coğrafi konum hakkında ipucu verir; rotalama buna göre yapılır ve bazı açılardan kolaydır. Ama adres bloklarını tutmak, dağıtmak ve adresleri verimli kullanmak mümkün değildir.
- **Subnetting:** Bugün IP adresleri yanında bir subnet mask ile kullanılır ve adresler bölünür. Bu yapılınca her adres için rota tablosunda bilgi tutmak gerekecek noktaya gelinir; bu da her ağ cihazında çok büyük bellek demektir ve olası değildir.
- **Toplama (aggregation):** Çözüm adresleri toplamaktır. Hocanın benzetmesi: bir şehirden yola çıkıp başka bir ilin bir ilçesindeki bir köye gideceksiniz. Yola çıkarken doğrudan köyün yerini sormazsınız; önce ilin yolunu, ile varınca ilçenin yolunu sorarsınız. Böylece yüzlerce adres tek bir kayıtta tutulabilir.

> **Ek bilgi (derste anlatılmadı):** Subnet mask'lerin sınıf sınırlarından bağımsız kullanıldığı yönteme CIDR (Classless Inter-Domain Routing) denir. CIDR ile ardışık adres blokları tek bir önek (ör. /16) altında toplanarak rota tablosunda tek kayıtla gösterilebilir.

## 9. Zahiri Devre (Virtual Circuit)

Datagram ağı üzerinde devre anahtarlamalı yapıya benzer yapılar kurmak mümkündür. Bunu fiziksel olarak yapmak mümkün değildir; sanal olarak yapılır ve buna zahiri devre (virtual circuit) denir.

Slayta göre zahiri devre yaklaşımında veri, datagram yapısına benzer şekilde paketler hâlinde iletilir. Bu iletim için gönderici ile alıcı arasında bir kereye mahsus olarak, altyapının o anki durumu dikkate alınarak zahiri bir devre kurulur (ekrandan, 01:00:00). Yani hâlâ paket anahtarlamalı bir yapıdasınız ve bilgi paket paket aktarılır; ama paketlerin izleyeceği rota önceden sabitlenir ve bütün paketler aynı devreyi izler.

Zahiri devre yaklaşımı anahtarlamalı (switched, SVC) ve sabit (permanent, PVC) olmak üzere iki alt grupta incelenir (ekrandan, 01:00:00).

> **Hocanın vurgusu:** SVC ve PVC ayrıntıları bilinmesi gereken detaylar değildir; şimdilik virtual circuit kavramını bilmek yeterlidir, devamı ağ teknolojileri dersinde görülecektir.

## 10. Paket Büyüklüğünün Başarıma Etkisi

Paket anahtarlamada paket büyüklüğünün başarıma etkisi de konuşuldu. Slayttaki grafikte siyah kutucuklar başlık (header) bilgisini, beyaz kutucuklar kullanıcı verisini gösteriyordu. Paket anahtarlamada her paket için, paketin nereden geldiği ve nereye gideceği gibi temel bilgileri içeren bir başlık oluşturulmalıdır.

Grafikteki üç örnekte de bilgi X'ten çıkıp A'ya, A'dan B'ye, B'den Y'ye gidiyordu. Hoca, kullanıcı verisi kısmı küçükken birim zamanda aktarılabilen bilginin, büyükken aktarılabilen bilgiden çok farklı olduğunu vurguladı: bilgi küçük paketler hâlinde gönderilirse gönderilen toplam bilginin büyük bir kısmı başlık için harcanır. Hoca bir sayısal hesaba başladı ama çevrim içi derste sayılarla anlatmanın zor olacağını söyleyerek vazgeçti.

<!-- BELİRSİZ: Bu slaytın (paket büyüklüğü grafiği) karesi yok; paket sayıları ve kutucuk boyları doğrulanamadı. -->

> **Ek bilgi (derste anlatılmadı):** Paketleri küçültmenin bir yararı da vardır: her düğüm paketi tamamen aldıktan sonra ilettiği için (store-and-forward) küçük paketler ardışık düğümlerde aynı anda iletilebilir (pipelining) ve toplam gecikme azalabilir. Paket çok küçülünce ise başlık yükü bu kazancı aşar; bu yüzden büyük olasılıkla bir en uygun paket boyu vardır.

## 11. Devre ve Paket Anahtarlamanın Karşılaştırılması

Slayttaki karşılaştırma başlıkları şunlardı (ekrandan, 01:05:00): bağlantı kurulumu, rota belirleme, adres bilgisi, sıralı iletim, değişen ağ durumlarına uyum.

| Ölçüt | Devre anahtarlama | Paket anahtarlama |
|---|---|---|
| Bağlantı kurulumu | İletimden önce bağlantının kurulması beklenir | Doğrudan paket gönderilerek başlanır; ilk paket daha hızlı varır |
| Rota belirleme | Kurulumda bir kez; sonra ek zaman kaybı yok | Her paket için ayrı; varış zamanları değişir (jitter) |
| Adres bilgisi | Gerekmez, hat iki uca özeldir | Her pakette gerekir |
| Sıralı iletim | İlk gönderilen ilk varır | Sıra bozulabilir |
| Değişen ağ durumuna uyum | Düğüm bozulursa devre kopar | Sonraki paketler başka yoldan gider |

Ayrıntılar:

- **Bağlantı kurulumu ve rota:** Devre anahtarlamada iletime başlamadan önce bağlantı kurulumu için bir süre beklenir; ama bağlantı kurulduktan sonra veri aktarırken ek zaman kaybı yoktur. Paket anahtarlamada rota her paket için belirlenir. Başlangıçta doğrudan paket gönderildiği için ilk paket, bağlantı yönelimli bir yapıya göre yerine çok daha hızlı varır. Ama sonrasında her paket farklı noktalarda, farklı şekillerde anahtarlanabileceğinden paketler düzenli aralıklarla varmaz; varış zamanlarında değişiklikler olur. Paket gecikmesindeki bu değişime **jitter** denir.
- **Adres:** Devre anahtarlamada iki uca özel bir hat kurulmuştur; bilginin nereden gelip nereye gittiği bellidir, adres bilgisine gerek yoktur. Paket anahtarlamada bir paketin nerelerden geçeceğini ne gönderici ne alıcı bilir; bu yüzden paketin kimden gelip nereye gittiği bilgisi gereklidir.
- **Sıra:** Devre anahtarlamada göndericiden ilk çıkan paket karşı tarafa ilk varan pakettir. Paket anahtarlamada bir paket A-B-C-D yolunu izlerken diğeri A-B-Z-X-T gibi daha uzun bir yoldan gidebilir ve kendisinden sonraki paketten de sonra varabilir. Sıralı ve düzgün iletişim gerekiyorsa bunu üst katman sağlar: TCP alıcı tarafta bir tampon oluşturur, paketleri orada sıralar ve sonra uygulama katmanına aktarır.
- **Değişen ağ durumlarına uyum:** Her iki yapıda da arada yönlendiriciler, düğümler vardır ve bunlar birer cihaz olduğu için yeniden başlatılabilir ya da arıza yapabilir. Devre anahtarlamada yapılabilecek bir şey yoktur: devre kopar. Hocanın benzetmesiyle, iki nokta arasına bir ip çekmiştiniz ve ip koptu; yapılacak tek şey ipi yeniden çekmektir. Paket anahtarlamada ise sıraya dizilmiş bir grup çocuk düşünün; çocuklardan biri oyundan çıkarsa topu daha uzağa ya da başka biri üzerinden atarsınız. Bu anlık bir uyum değildir ve paket kaybı yine olabilir: paketiniz C düğümünün tamponunda iletim için beklerken yönlendirici kapanırsa o paket kaybolur; ama sonraki paketler başka yollardan hedefe ulaştırılabilir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00): 15 giriş ve 15 çıkışı olan bir anahtar tek bir crossbar ile kurulursa kaç anahtarlama elemanı gerekir? Aynı anahtar, birinci kademede üç tane $5 \times 2$, ortada iki tane $3 \times 3$ ve son kademede üç tane $2 \times 5$ crossbar'dan oluşan çok kademeli bir yapıyla kurulursa kaç eleman gerekir?

> **Çözüm:** Tek crossbar için $N \times M = 15 \times 15 = 225$ eleman gerekir (slaytta 255 yazıyordu; bu bir yazım hatasıdır). Çok kademeli yapıda $3 \cdot 5 \cdot 2 + 2 \cdot 3 \cdot 3 + 3 \cdot 2 \cdot 5 = 30 + 18 + 30 = 78$ eleman gerekir. Tam kapasitede tek crossbar'da aynı anda en çok 15 eleman aktif olur; aktif oran $15/225 \approx \%6.7$'dir. Sonuçlar python ile kontrol edildi.

**Soru 2** (derste sözlü, 00:20:23): OFDM ile FDM'nin farkı nedir? Neden OFDM kullanılır, avantajı nereden gelir?

Hoca bu soruyu daha önce öğrencilere sorduğunu hatırlattı ve kitaptan kopyalanmış cevapların değil, nedenini yorumlayan cevapların değerli olduğunu söyledi.

> **Çözüm (derste verilmedi):** FDM'de kanallar birbirine karışmasın diye alt taşıyıcılar arasında koruma bantları bırakılır; bu bantlar spektrumu boşa harcar. OFDM'de alt taşıyıcılar birbirine dik (ortogonal) seçilir: her alt taşıyıcının frekansı sembol süresinin tersinin tam katıdır, bu yüzden bir alt taşıyıcının tepe noktasında diğerlerinin spektrumu sıfırdır. Böylece alt taşıyıcıların spektrumları üst üste binebilir ve koruma bandına gerek kalmaz; aynı bant genişliğine daha çok alt taşıyıcı sığar. Ayrıca yüksek hızlı veri birçok düşük hızlı alt akışa bölündüğü için her alt akışın sembol süresi uzar; bu da çok yollu yayılımın yol açtığı semboller arası girişime (ISI) karşı dayanıklılık sağlar. OFDM bu nedenle Wi-Fi, LTE ve ADSL gibi sistemlerde kullanılır.

## Dersin Toparlaması

Bu derste çok sayıda cihazı birbirine bağlamanın iki ana yolu karşılaştırıldı. Yayımlamalı ağlar ortak bir ortamı paylaşır ve yerel alan ağlarında kullanılır; anahtarlamalı ağlar ise veriyi ara düğümler üzerinden atlatarak uzak sistemleri birleştirir. Devre anahtarlamada önce iki uç arasında bir hat kurulur, veri iletilir ve hat sonlandırılır. Bu hattı kuran anahtarlar uzay bölmeli (crossbar, çok kademeli), zaman bölmeli (TDM, TSI) ya da ikisinin karışımı (TST, TSST, STTS) olabilir; çok kademeli ve melez yapılar eleman sayısını düşürür ve alternatif yol sağlar. Bağlantının kurulması, yönetilmesi ve faturalanması için kanal içi ya da ortak kanal kontrol sinyalleşmesi gerekir.

Bilgisayar trafiğinin patlamalı yapısı paket anahtarlamayı doğurdu. Datagram yaklaşımında her paket bağımsız olarak, düğümlerdeki rota tablolarına göre yönlendirilir; bu esneklik ve hata toleransı sağlar ama adres yükü, jitter ve sıra bozulması getirir. Zahiri devre, paket anahtarlamalı bir ağ üzerinde sabit bir sanal yol kurarak iki yaklaşımı birleştirir. Paket büyüklüğü seçilirken başlık yükü de dikkate alınmalıdır. Bir sonraki konu olarak geniş alan ağları (WAN) konuşulacaktı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
