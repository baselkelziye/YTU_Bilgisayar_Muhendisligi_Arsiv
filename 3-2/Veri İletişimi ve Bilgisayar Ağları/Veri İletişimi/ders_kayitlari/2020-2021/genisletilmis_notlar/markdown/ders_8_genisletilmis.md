# Ders 8 Genişletilmiş Notu: IEEE 802.4 Token Bus, IEEE 802.5 Token Ring ve FDDI

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Token tabanlı erişime neden ihtiyaç duyuldu
- 2. IEEE 802.4 Token Bus
- 3. 802.4 frame yapısı ve öncelik
- 4. IEEE 802.5 Token Ring
- 5. Token resizing ve bitin fiziksel uzunluğu
- 6. Rezervasyon, zaman sınırı ve izleme istasyonu
- 7. 802.5 frame yapısı
- 8. FDDI (Fiber Distributed Data Interface)
- Örnek Sorular
- Dersin Toparlaması

## 1. Token tabanlı erişime neden ihtiyaç duyuldu

Önceki derste 802.3 ailesinde hattın nasıl paylaşıldığı görülmüştü. Bu ders 802.4 ve 802.5 ile devam eder; bir sonraki derste kablosuz iletişim (802.11) ele alınacaktır. Bu derste iletişimin tamamen kablolu olduğu varsayılır.

Kablolu ortak bir hatta veri göndermek isteyen istasyonun temel sorunu, aynı anda başka birinin de gönderip göndermediğini bilmemesidir. Bir istasyon hattı dinler ve boş bulur; başka bir istasyon da aynı anda dinler ve boş bulur. İkisi aynı anda göndermeye başlarsa veriler çarpışır (collision), hatta bir sıkışıklık (congestion) oluşur ve karşı tarafa anlamlı veri göndermek imkânsızlaşır. Önceki derste bunu azaltmak için hat boşalır boşalmaz değil, rastgele bir süre bekleyip göndermek gibi yaklaşımlar görülmüştü. Bu yaklaşım çarpışmayı azaltır ama üretilen rastgele sayıların birbirine yakın çıkması gibi durumlarda çarpışma yine olabilir. Ayrıca en kötü durumda bazı bilgisayarlar göndermek için çok uzun bekler (ekrandan, 00:05:00).

Token yaklaşımında ağda tek bir token (Türkçede "jeton" denebilir) dolaşır. Örneğin bus ya da tree topolojisiyle bağlanmış 10 bilgisayardan yalnız token'ı elinde olan veri gönderebilir. Tek bir token olduğundan, token sizdeyse başkasında yoktur; istasyon hattı gönül rahatlığıyla kullanır. Hoca bunu insanlarla karşılaştırdı: insanlara "elinde jeton olan konuşsun" denince bazıları yine de konuşur, ama bilgisayarlar token'ı yoksa konuşmaz. Bu yüzden bu düzende çarpışma imkânsızdır.

Token fiziksel bir nesne değildir. Daha önce görülen kontrol frame'leri gibi, başı ve sonu belli bir ağ paketidir (frame). Bu nedenle o da yolda hataya uğrayabilir; bir biti bozulabilir. Bu tür durumları yöneten bir moderatör (izleme istasyonu) mekanizması vardır ve ilerleyen bölümlerde anlatılır.

## 2. IEEE 802.4 Token Bus

### 2.1 Ortaya çıkışı ve topoloji

802.4 Token Bus 1980'lerde General Motors tarafından ortaya konmuştur (ekrandan, 00:20:00). Fiziksel topoloji bus ya da tree'dir. Her bilgisayar sağındaki ve solundaki bilgisayarı, en azından yerel ağ içindeki adreslerini tanır. Böylece fiziksel bus üzerinde mantıksal bir halka kurulur. Slayttaki maddeler şöyledir (ekrandan, 00:20:00):

- Bus ve tree topolojisi.
- Her bilgisayar sağındaki ve solundaki bilgisayarları tanır.
- Mantıksal halka kurulduktan sonra en yüksek numaralı bilgisayar gönderir.
- Kontrol frame'ini (token) komşusuna verir.
- Çarpışma imkânsızdır.
- Yeni bilgisayarlar eklenip çıkarılabilir.

### 2.2 Token'ın dolaşımı

Token'ı alan istasyon önce göndereceği bir şey olup olmadığına bakar. Varsa token'ı elinde tutar ve göndermeye başlar. Gönderim sırasında karşı taraftan ACK gibi kontrol frame'leri de gelir; bu trafik de aynı süreç içindedir. İşi bitince token'ı, protokolün belirlediği sıraya göre (numarası daha yüksek olan ya da önceliği olan komşu; herkes eşitse sağdaki ya da soldaki) komşusuna verir. Token'ı alan bir sonraki istasyon göndereceği bir şey yoksa token'ı hemen bir sonrakine aktarır; varsa aynı şekilde iletimini yapıp token'ı devreder.

### 2.3 Moderatör ve token'ın dönüş süresi

Hat boşsa her bilgisayar, özellikle moderatör, token'ın kendisine yaklaşık ne kadar sonra döneceğini bilir. Sıranın başındaki istasyon token'ı sağındakine verir, o da sağındakine verir ve token sonunda başlangıca geri gelir. Kimse veri göndermiyorsa (ki hatta veri olup olmadığı dinlenebilir) bu tur kısa sürer. Her istasyon için "en fazla token devretme süresi" gibi bir parametre vardır; bu değerlerin en büyüğü alınarak tur süresi kestirilir.

Hoca bunu şöyle örnekledi: 10 bilgisayar var ve her biri token'ı 2 ms'de devrediyor. Tur 20 ms sürer; sistem bunun katlarını alarak bir bekleme sınırı belirler (örnekte 80 ms). Moderatör bu süre içinde ne hatta veri trafiği görür ne de gönderdiği token kendisine dönerse bir sorun olduğuna karar verir ve kontrolü ele alır. <!-- BELİRSİZ: hocanın 20, 40 ve 80 ms değerlerini hangi formülle bağladığı altyazıdan net çıkmıyor; hoca yalnız "belli bir formül" dedi. -->

### 2.4 Yeni bilgisayar eklemenin zorluğu

Yeni bilgisayar eklemek mümkündür ama zahmetlidir. Her bilgisayarın ağ arabirim kartı (NIC) farklıdır; kimisi daha performanslıdır, kimisi daha az. Yeni bir bilgisayar eklendiğinde onun en fazla token devretme süresine karar verilip tanımlanması, sağındaki ve solundaki bilgisayarın belirlenmesi ve bir sorun çıktığında moderatörlerle nasıl konuşacağının tanımlanması gerekir.

### 2.5 MAC protokolünün karmaşıklığı ve senkronizasyon

Slayta göre 802.4 MAC protokolü oldukça karmaşıktır: sisteme dahil her bilgisayar 10'a kadar farklı zaman bilgisi tutmalı ve yaklaşık 24 durum (status) bilgisini değerlendirmelidir (ekrandan, 00:20:00). <!-- BELİRSİZ: altyazıda 00:15:17 ile 00:15:49 arasında yaklaşık 30 saniyelik bir boşluk var; bu aradaki anlatım kayıtta yok. -->

Bu zaman bilgilerinin iletişimden önce senkronize edilmesi gerekir. Senkronizasyonun bir kez yapılıp bırakılamamasının nedeni şudur: senkronizasyondan sonra her düğüm zamanı kendi işlemcisindeki zamanlayıcıyla ilerletir. Bu zamanlayıcılar elektronik devrelerdir; on yıllık bir cihazla yeni bir cihazın zaman ölçümü birbirinden biraz farklı olur. Hoca günlük hayattan örnekler verdi:

- İnternetten kendini güncellemeyen araba saatleri ayarlandıktan bir ay sonra bir dakika geri kalabilir.
- Eskiden kol saatleri düzenli olarak televizyondaki saate bakılarak yeniden ayarlanırdı, çünkü analog saatler de kayar.
- Çok iyi bir saat bir günü milisaniye hassasiyetle tam 24 saat olarak ölçse bile asıl sorun bir günün tam 24 saat olmamasıdır; gün 24 saatten $\epsilon$ kadar az ya da fazladır. Bu $\epsilon$'lar birikerek zaman farklarına yol açar.

Günlük hayatta "saat 9'da buluşalım" dendiğinde bir dakika önce ya da sonra gelmek sorun değildir; iki dakikalık bir hassasiyet yeterlidir. Ama mikro saniyelerle çalışan senkron bir iletişimde 10 farklı zaman bilgisini tutup senkron kalmak kolay değildir. Protokolün karmaşıklığının bir kaynağı budur.

### 2.6 Fiziksel katman

802.4, 75 Ω koaksiyel kablo üzerinde çalışacak şekilde tasarlanmıştır. Versiyonlarında üç farklı modülasyon tekniği kullanılır (ekrandan, 00:20:00):

- Phase continuous frequency shift keying.
- Phase coherent frequency shift keying.
- Multilevel duobinary amplitude modulated shift keying.

En yüksek hız slaytta "1,5 ve 10 Mbps" olarak yazılıdır (ekrandan, 00:20:00); hoca 10 Mbps'i vurguladı. <!-- BELİRSİZ: slayttaki "1,5 ve 10 Mbps" ifadesi "1, 5 ve 10 Mbps" diye de okunabilir. -->

> **Hocanın vurgusu:** 10 Mbps bugünkü ev bağlantılarına göre düşük görünebilir, ama bu hızın 1980'lerde elde edildiğine dikkat edin. Bunlar ciddi mühendislik işleridir.

## 3. 802.4 frame yapısı ve öncelik

### 3.1 Framing

Framing denince her zaman aynı fikir akla gelmelidir: gönderilen veri parçalara (frame) bölünür; her frame'in başında başlangıç ve kontrol bilgileri, ortasında veri, sonunda hata denetimi için alanlar bulunur. 802.4 frame'i şu alanlardan oluşur (ekrandan, 00:25:00):

| Alan | Boyut |
|---|---|
| Preamble | 1 byte |
| SD (Starting Delimiter) | 1 byte |
| FC (Frame Control) | 1 byte |
| Dest. Addr. (hedef adres) | 2-6 byte |
| Src. Addr. (kaynak adres) | 2-6 byte |
| Data Unit | 0-8182 byte |
| CRC | 4 byte |
| ED (Ending Delimiter) | 1 byte |

- **Preamble:** bir verinin gelmekte olduğunu haber verir.
- **SD:** "frame'im başlıyor" bilgisidir.
- **FC:** kontrol bilgileri taşır. Bit dizisinin değerine göre "gönderdin ama gelmedi", "sana bir şey göndermek istiyorum, müsait misin (poll)" ya da piggybacking gibi anlamlar kodlanır.
- **Hedef ve kaynak adres:** frame'in nereye ve nereden gittiği.
- **Data Unit:** 8182 byte'a kadar veri taşıyabilir.
- **CRC:** 4 byte'tır. 4 byte = 32 bit, yani 32 bitlik bir CRC kontrol alanı karşıya gönderilir.
- **ED:** "CRC de geldi, frame bitiyor" bilgisidir.

Slayta göre frame boyutu 802.3'ünkünün yaklaşık 5 katıdır (ekrandan, 00:25:00).

> **Ders sonrası not:** Hoca bir yerde bu karşılaştırmayı "802.4'e göre" diye söyledi; slayttaki ve kastedilen karşılaştırma 802.3'e göredir. 802.3'teki büyük olasılıkla 1500 byte'lık en büyük veri alanıyla kıyaslanırsa $8182/1500 \approx 5{,}45$ olur.

> **Ek bilgi (derste anlatılmadı):** 32 bitlik bir CRC alanı (CRC-32), derecesi 32 olan (dolayısıyla 33 katsayılı) bir üreteç polinomuyla hesaplanır. Hoca derecenin "31, 32, 33 civarı" olduğunu söyledi; kalan (CRC alanı) uzunluğu polinomun derecesine, yani 32 bite eşittir.

### 3.2 Öncelik mekanizması

Token bus'ta bazı istasyonlar diğerlerine göre önceliklidir. Bunun nedeni istasyonun ana (primary) istasyon olması, ağ kartının daha hızlı olması (işini çabuk bitirip hattı boşaltacağı için) ya da gerçek dünyadaki işinin acil olması olabilir. Hoca şu benzetmeyi yaptı: aynı hatta bir yanda video ders akıyor, öte yanda bir füze fırlatma komutu rampaya gitmeyi bekliyor. Füze komutu sıranın gelmesini beklerse iş işten geçer; bu yüzden ona öncelik vermek gerekir.

Slayta göre 4 öncelik seviyesi vardır: 0, 2, 4, 6 (ekrandan, 00:25:00). En yüksek önceliğe sahip olan önce hareket eder. Örneğin token'ı alan ama veriyi henüz hazır olmayan bir istasyon, bir sonraki turda göndermek istediğini ve öncelik seviyesinin 6 olduğunu token üzerine işaretleyebilir. Token'ı sonra alan ve bir şey göndermek isteyen istasyon, sonraki turda daha yüksek öncelikli birinin göndereceğini görünce bir tur bekleyebilir. Kendisi de 6 seviyesindeyse durum farklıdır.

## 4. IEEE 802.5 Token Ring

### 4.1 Topoloji ve adalet

Aynı token fikrinin halka (ring) topolojisindeki versiyonu 802.5 Token Ring'dir. Slayttaki tanım: gönderilecek bilgisayarların verilerini sırayla gönderdiği ilkesine dayanan bir tekniktir (ekrandan, 00:30:00).

Bus yapısında token bir uçtan diğerine gidip geri gelirken ortadaki bir istasyondan iki kez geçebilir. Önceliği yüksek olanları ortaya yerleştiren bir düzenle bu dengelenebilir, ama halka daha doğal bir çözümdür: token herkesten bir kez geçtikten sonra gönderene geri döner. Burada halkadaki bütün düğümlerin düzgün çalıştığı varsayılır.

Halka topolojisinin bilinen avantajı da hatırlatıldı: iki düğüm arasındaki bağlantı koparsa komşuya halkanın öbür yönünden yine ulaşılabilir.

**Soru:** Halka için bilgisayarları çember gibi dizmek ya da kabloları halka biçiminde çekmek mi gerekir? **Cevap:** Hayır. Her bilgisayarın ağ kartından çıkan kablo hub ya da switch benzeri bir cihaza takılır; topoloji bu cihazın içinde kurulur. Fiziksel bir halka varsa o da cihazın içindedir.

### 4.2 Senkron ve asenkron frame'ler

Token ring'in token bus'a göre önemli bir avantajı, senkron ve asenkron gönderilmesi gereken verilere farklı davranabilmesidir. Senkron gönderimde alıcının verinin ne zaman geleceğine dair bir beklentisi vardır. Asenkron gönderimde alıcı "bana bir şey gelmiş" diye bekleyişsiz karşılar. Bu yüzden asenkron verinin biraz gecikmesi o kadar önemli değildir ve senkron veriye kendiliğinden öncelik verilmiş olur.

Gönderilecek frame'ler iki türdür: senkron gönderilen **S frame** ve asenkron gönderilen **A frame**. İstasyon kendisine gelen ve başkalarına iletilecek frame'leri bir tamponda (buffer) biriktirir. Token kendisine geldiğinde tamponuna bakar; ayrılan süresini önce S frame'leri göndermeye, arta kalan süreyi A frame'leri göndermeye harcar.

### 4.3 Token boyutu

Token 3 byte'tır ve hat boş olsa bile hatta her zaman bu 3 byte'lık frame dolaşır (ekrandan, 00:35:00).

## 5. Token resizing ve bitin fiziksel uzunluğu

### 5.1 Token resizing

Slaytta "Token Re-Sizing" adıyla geçen kavram şöyle anlatıldı (ekrandan, 00:35:00): Token kendisine gelen, öncelik seviyesi yeterli ve veri göndermek isteyen istasyon token'ı hattan alır ("cebine koyar"), artık dolaşmasına izin vermez ve kendi frame'lerini göndermeye başlar. Token 3 byte'tır; gönderilen frame ise çok daha büyüktür (yalnız veri kısmı 8182 byte, toplamda yaklaşık 8500 byte; hocanın burada 802.4 sayısını örnek verdiği anlaşılıyor). Hoca, bunun token'ın içeriğini değiştirmek olarak düşünülmemesi gerektiğini söyledi.

Gönderilen frame'in veri içermesi şart değildir. Örneğin karşı taraf daha önce veri göndermiştir ve tamponda ona gönderilecek bir ACK bekliyordur. Bilgilendirme ya da kontrol frame'i göndermek de aynı kapsamdadır.

> **Ek bilgi (derste anlatılmadı):** 802.5 standardında token'ı yakalayan istasyon, büyük olasılıkla token'ın AC byte'ındaki token bitini değiştirerek onu veri frame'inin başlangıcına dönüştürür ve arkasına frame'in kalan alanlarını ekler. Standart literatürde bu işlem genellikle "token seizing / capturing" diye geçer.

### 5.2 Bitin fiziksel uzunluğu

"Bir bit kaç metredir?" garip bir soru gibi görünse de bitlerin hat üzerinde kapladığı fiziksel bir uzunluk vardır ve hesaplanabilir. Bir bit karşıya gönderilirken belirli bir süre boyunca hatta yer kaplayan bir sinyaldir; bu sinyalin metre cinsinden uzunluğu bulunur. Slayttaki tanımlar şunlardır (ekrandan, 00:35:00):

| Büyüklük | Değer |
|---|---|
| Transmission speed (iletim hızı) | $R$ Mbps |
| Bit extraction rate (bir bitin süresi) | $1/R$ µs |
| Signal propagation rate (yayılma hızı) | $SP$ m/µs |
| Her bitin halkada kapladığı uzunluk | $SP/R$ m |

Her bitin kaç metre olduğu bulunduktan sonra hattın uzunluğu $L$ metre biliniyorsa, hat doluyken aynı anda kaç bit sığacağı bulunur:

$$b = \frac{L}{SP/R} = \frac{L \cdot R}{SP}$$

Örnek çözüm adım adım bölüm sonundaki Örnek Sorular'da verilmiştir: $SP = 200$, $R = 1$ Mbps, $L = 1000$ m için $b = 5$ bit.

## 6. Rezervasyon, zaman sınırı ve izleme istasyonu

### 6.1 Rezervasyon neden gerekir

Rezervasyon şu durum içindir: istasyon şu anda gönderecek bir şeyi olmadığı halde bir sonraki turda büyük olasılıkla gönderecektir. "Token'ı elinde bekletsin, verisi hazır olunca göndersin" denebilir; ama token uzun süre bir istasyonda kalırsa diğerleri token'a bir şey olduğunu (token da bir frame olduğu için bozulabilir) düşünür ve moderatör müdahale eder. Bu nedenle verisi hazır olmayan istasyon token'ı hemen bırakır ve rezervasyon yapar; böylece herkes iletişimin sağlıklı sürdüğünü görür.

### 6.2 AC byte'ı ile rezervasyon

Rezervasyon için token içindeki AC (Access Control) alanı kullanılır (ekrandan, 00:45:00). AC, token'ın 3 byte'ından biridir. Rezervasyon yapmak isteyen istasyon bu alana kendi numarasını (adresini) ve öncelik seviyesini koyar.

Örnek akış:

1. Öncelik seviyesi 4 olan bir istasyon rezervasyon yapar, AC alanına kendi adresini ve 4 seviyesini yazar ve token'ı komşusuna verir.
2. Komşu istasyon da şu an gönderecek verisi olmadığı halde bir sonraki turda göndereceği için rezervasyon yapmak ister. Token'ın 4 seviyesiyle rezerve edildiğini görür; kendi seviyesi 6'dır. Önceki rezervasyonu iptal edip kendi adresini ve seviyesini yazar.
3. Token halkada dönüp ilk rezervasyon yapan istasyona geldiğinde o istasyon kendi numarasını göremez, kendisinden yüksek öncelikli birinin rezervasyon yaptığını anlar ve token'ı yan tarafa verir.

### 6.3 Yüksek önceliğin hattı domine etmesi

Öncelik seviyesi 4 tanedir ama bu 4 bilgisayar olduğu anlamına gelmez; bütün istasyonlar aynı seviyeye de ayarlanabilir. Bilgisayarların örneğin %25'i daha yüksek bir seviyedeyse bu kısım hattı domine eder ve diğerleri bir şey yapamaz. Bunu önlemek için rezervasyonu iptal edilen istasyon, bir sonraki turda yalnız bir tur için, rezervasyonunu iptal edenin seviyesinden (örnekte 6) rezervasyon yapabilir.

**Soru:** Bu yükseltme yalnız bir kez mi geçerlidir? Seviyesi 2 olan bir istasyonun rezervasyonu seviye 6 olan biri tarafından iptal edilirse sonraki turda 6'dan mı, 4'ten mi rezervasyon yapar? **Cevap:** Kendisinden ne kadar yüksek bir seviyeden iptal edildiyse o seviyeden, yani 6'dan yapar; aksi halde sürekli 6 seviyesindekiler gönderir. Seviye 0'dan 6'ya bile çıkılabilir, ama bu yalnız bir tur içindir: istasyon bir veri gönderir, sonra yine kendi seviyesine döner.

### 6.4 Zaman sınırı (Time Limitation)

Her istasyona token'ı tutabileceği bir süre ayrılır (ekrandan, 00:50:00); örnekte herkes en fazla 10 ms oyalanabilir. Bu süre içinde önce S frame'ler, ardından varsa A frame'ler gönderilir. İş erken biterse token hemen yan tarafa paslanır. Süre bitmeden iş bitmezse kalan kısım token bir sonraki tura geldiğinde gönderilir.

Hoca bunu bir dizi izleme örneğiyle anlattı: izleyiciye bir saniyede ulaşması gereken veri miktarı bellidir. Filmin 3. dakikasını izleyen birine 17. dakikayı göndermenin anlamı yoktur; birkaç saniyelik ön yükleme yeter. Bu nedenle bir istasyonun hattı açgözlü biçimde tutması yerine token'ın herkese dolaşması gerekir.

### 6.5 İzleme istasyonu (Monitor Station)

Düğümlerden biri hattı izler (ekrandan, 00:50:00). İzleme istasyonu ayrı bir cihaz değil, ağdaki makinelerden biridir.

**No Token Frame.** Token yolda bozulabilir: örneğin token geçerken kabloya metal bir şey çarpar ve bir bit bozulur. Bu durumda hatta token yoktur. Hatta gürültü benzeri işaretler dolaşıyor olabilir, ama bunların dizilimi token diziliminde değilse token yok demektir. İzleme istasyonu belirli bir süre bekler: örnekte her bilgisayara 10 ms ayrılmış ve 20 bilgisayar var, tur 200 ms; bunun 2 katı olan 400 ms boyunca hâlâ token dolaşmıyorsa "No Token Frame" durumuna geçilir ve izleme istasyonu hatta yeni bir token basar.

**Soru:** Yeni token basıldıktan hemen sonra (örneğin 1 ms sonra) gecikmiş eski token geri gelemez mi? **Cevap:** Gelemez. Bu durumlar test edilmiştir; izleme istasyonunun bekleme süresi bunu engelleyecek biçimde belirlenmiştir ve bu sürenin kendine ait bir formülü vardır.

**Orphan Frame.**

> **Hocanın vurgusu:** Orphan frame sınavlarda sıkça sorulan bir kavramdır.

Orphan "yetim" demektir. B istasyonu token'ı alıp A'ya bir frame gönderir. Frame halkada bir tur atıp B'ye geri döner, A onu almamıştır ve frame dolaşmaya devam eder. A ağdan kopmuş, kablosu ya da ağ kartı arızalanmış ya da çok meşgul olabilir. A frame'i almadıkça frame hatta sürekli dolaşır. İzleme istasyonunun bir parametresi vardır (örneğin frame'in iki-üç kez dolaşması); bu sınıra ulaşıldığında frame'i orphan olarak işaretler ve müdahale eder:

1. A gibi davranarak frame'i kendisi alır ve hattı boşaltır.
2. B'nin elindeki token'ı geçersiz kılmak için belirli bir zaman aşımı (time-out) süresi bekler.
3. Hatta yeni bir token basar.

> **Hocanın vurgusu:** "İzleme istasyonu hangi durumlarda hatta müdahale eder?" diye sorulursa cevap iki durumdur: No Token Frame ve Orphan Frame.

**Soru:** Gönderen istasyon kendi frame'inin kendisine geri geldiğini fark etmez mi? **Cevap:** Fark eder, ama bunun kontrolünü kendisi yapmaz. Gönderen taraf bir an önce gönderip bitirmek ister ve söz hakkı kendisindeyken karşı taraf almasa bile göndermeye devam eder. Olumsuz durumu izleme istasyonu denetler. Gönderen istasyon aynı zamanda izleme istasyonuysa kendi frame'ine müdahale edebilir, ama bunu izleme istasyonu sıfatıyla yapar.

### 6.6 Bu davranışları kim belirler

**Soru:** Cihazlar arasındaki bu bağlantı ve sıra kararlarını kim belirler? **Cevap:** Protokoller. 802.5 gibi IEEE protokolleri ağ kartının içinde tanımlıdır. Telefonlarda da ağ kartı vardır; bir telefonun hangi ağ protokollerini desteklediği teknik özelliklerinde yazar ve bir cihazın farklı bir ülkenin şebekesinde çalışıp çalışmayacağı bu desteğe bağlıdır.

> **Hocanın vurgusu:** Token kavramı ileride sürekli karşınıza çıkacak. Token bus, token ring ya da başka bir "token" duyduğunuzda şunları sorun: token'a sahip olan hangi ayrıcalıklara sahip, token nasıl dolaşıyor, token üzerinde rezervasyon ne demek, orphan frame nedir. Konunun hikâye gibi uzun anlatılmasının nedeni budur.

## 7. 802.5 frame yapısı

802.5'te her makinenin ağ arabirim kartının (NIC) adresi standart olarak 6 byte'tır; önceki framing yapılarında adres 2 ile 6 byte arasındaydı. Kodlama olarak differential Manchester kullanılır. Hız 16 Mbps'e kadar çıkar; sonraki versiyonlar 100 Mbps'e ve gigabit hızlarına ulaşır, bunlar bakır yerine fiber optik kablolu versiyonlardır. <!-- BELİRSİZ: hoca 100 Mbps ve gigabit versiyonların adlarını "T'si" ve "V'si" gibi söyledi; altyazıdan tam adları okunamıyor. -->

Bit sırası açısından bir fark vardır: 802.3 ve 802.4'te verinin önce en düşük anlamlı biti (LSB), 802.5'te ise önce en yüksek anlamlı biti (MSB) gönderilir.

Framing yapısında adres alanları 6'şar byte'tır ve standart olarak 4500 byte'lık bir veri bloğu gönderilir (802.4'te bu 8182 byte'tı). Veri bloğunun içinde de çeşitli kontrol ve bilgi alanları vardır. 802.5'te üç farklı frame vardır:

- **Token:** 3 byte; starting delimiter, AC (Access Control) ve ending delimiter'dan oluşur.
- **Veri frame'i:** adresler, veri ve kontrol alanlarını taşır.
- **Abort frame:** moderatör devreye girdiğinde her şeyin iptal edildiğini ve her şeyin yeniden başlatılacağını duyuran, megafonla yapılan bir anons gibi düşünülebilecek frame'dir.

<!-- BELİRSİZ: 802.5 framing slaydı 5 dakikalık karelerde yer almadığı için alanların tam sırası ve boyutları buraya aktarılamadı. -->

## 8. FDDI (Fiber Distributed Data Interface)

### 8.1 Genel özellikler

FDDI, 802.3, 802.4 ve 802.5'ten farklı bir protokoldür. Bu protokoller IEEE'nindir; FDDI ise ANSI standardıdır. Fiber optik kablolar üzerinde 100 Mbps'e kadar hıza ulaşır. Bu sırada anlatılmasının nedeni token tabanlı çalışmasıdır: token mekanizması artık bilindiği için ayrıntısına yeniden girilmez.

> **Ders sonrası not:** Hoca standardı "ANSI ve ITU" diye söyledi; FDDI'nin uluslararası karşılığı büyük olasılıkla ITU değil ISO standardıdır (ISO 9314).

FDDI'da da S frame ve A frame kavramları vardır: senkronizasyon odaklı çalışan frame'ler S frame, diğerleri A frame olarak gönderilir.

### 8.2 Zamanlama register'ları

802.4 ve 802.5'te 10 farklı zaman bilgisi tutulması gerektiği söylenmişti. FDDI'da da senkron çalışması gereken frame'ler olduğu için ağ kartı (NIC) üzerinde zamanlama register'ları tanımlıdır: 3 temel ve 2 yardımcı olmak üzere 5 register. Her birinin amacı farklıdır. Örneğin biri token gönderildikten sonra ne zaman geri döndüğünü, biri A'dan B'ye, B'den C'ye, C'den D'ye gibi aktarımların ortalama süresini, biri en fazla aktarım süresini ya da en fazla toplam dolaşma süresini hesaplar. Bu ölçümler formüllerde kullanılarak istasyona, token ne kadar süre içinde geri gelmezse bir aksiyon alması gerektiği söylenir.

### 8.3 4B/5B kodlama

FDDI'da 4B/5B kodlama ve NRZI (non-return to zero inverted) tekniği kullanılır.

> **Ders sonrası not:** Hoca kodlamayı bir yerde "4 byte'tan 5 byte'a" diye söyledi; doğrusu 4 bitten 5 bite dönüşümdür.

4 bitlik bir veri bir arama tablosunda (lookup table) karşılığı olan 5 bitlik koda çevrilir. 5 bitlik kodlar, ardışık ikiden fazla sıfır gelmeyecek biçimde seçilmiştir; 5 bitlik dizilerde üç sıfırın arka arkaya geldiği kodlar veri için kullanılmaz. 32 olası 5 bitlik koddan 16'sı veriye ayrıldığı için artan kodlar vardır; bunlar framing ve kontrol sembolü olarak kullanılır. Kontrol sembollerinde üç sıfırın arka arkaya gelmesi gibi durumlar olabilir. Karşılaştırma için: 802.5'te differential Manchester, 802.3'te ise farklı hızlı Ethernet sürümleri için üç farklı kodlama görülmüştü.

> **Ek bilgi (derste anlatılmadı):** Standart 4B/5B tablosunda 16 veri kodu şunlardır: 0000→11110, 0001→01001, 0010→10100, 0011→10101, 0100→01010, 0101→01011, 0110→01110, 0111→01111, 1000→10010, 1001→10011, 1010→10110, 1011→10111, 1100→11010, 1101→11011, 1110→11100, 1111→11101. Bu kodların hiçbirinde ikiden fazla ardışık sıfır yoktur (python ile denetlendi). J (11000) ve K (10001) gibi kontrol sembollerinde üç ardışık sıfır bulunur.

### 8.4 FDDI framing

FDDI'ın framing yapısı 802.5'e çok benzer; tek fark abort frame'in kullanılmamasıdır. Token'da yine başlangıç ve bitiş sınırlayıcıları ile rezervasyon için kullanılan AC alanı vardır. Veri frame'inin en büyük boyutu yaklaşık 4500 byte'tır, ama veri bu kadar büyük olmak zorunda değildir. Bazı protokoller küçük veriyi dolgu (padding) ile tamamlıyordu; hocanın bildiği kadarıyla (yanılıyor olabileceğini belirterek) FDDI dolgu yapmaz, veri azsa o kadarı gönderilir.

### 8.5 Çift halka ve bağlantı elemanları

FDDI mekanizmasını gösteren şekilde şu bileşenler bulunur (ekrandan, 01:05:00):

- **First Ring:** düz oklarla gösterilen birinci halka.
- **Second Ring:** kesik oklarla gösterilen, ters yöndeki ikinci halka.
- **DAS:** iki halkaya da bağlanan istasyonlar; her birinde MIC A ve MIC B portları vardır.
- **DAC:** MIC A, MIC B portlarıyla çift halkaya, MIC M (master) portlarıyla tekli istasyonlara bağlanan yoğunlaştırıcı.
- **SAC:** DAC'nin bir M portuna MIC S ile bağlanan ve kendi MIC M portlarından tekli istasyonlara bağlantı veren eleman.
- **SAS:** tek bağlantılı istasyonlar; MIC S portuyla bir DAC ya da SAC'nin M portuna bağlanır.
- Lejant: M = Master, S = Slave.

Şekildeki bağlantılar metin olarak şöyledir: iki DAS ve DAC, MIC A ve MIC B portları üzerinden hem birinci hem ikinci halkayla birbirine bağlı bir halka oluşturur. DAC'nin bir MIC M portu bir SAS'ın MIC S portuna, diğer MIC M portu SAC'nin MIC S portuna bağlanır. SAC'nin MIC M portu da başka bir SAS'ın MIC S portuna bağlanır.

Halkalardan biri kontrol ya da yoklama amacıyla (izleme istasyonu için), diğeri veri aktarımı için kullanılabilir; ya da ikisi aynı anda veri göndermek için kullanılabilir. Farklı mimariler mümkündür. Hoca DAS'ı "dual access station" diye açıkladı: hem girdi hem çıktı yönünde ve çift halkayla erişilebilen istasyon. DAC'ler çift halkadaki istasyonları tekli (single) istasyonlara bağlar; çift bağlantı yapabilen bir yere de tekli bağlantı yapılabilir. Çiftten tekliye ya da tekliden çifte dönüşüm bu yoğunlaştırıcılar üzerinden yapılır. Bu yapılar büyük ölçüde hub'ın içinde bulunur: bilgisayarın kontrol kartı hub'a bir kabloyla bağlıdır ve kablonun çok kısa olduğu düşünülürse her şey hub içinde kontrol ediliyor gibi düşünülebilir.

> **Ek bilgi (derste anlatılmadı):** Standart adlandırmada DAS "Dual Attachment Station", SAS "Single Attachment Station", DAC "Dual Attachment Concentrator", SAC "Single Attachment Concentrator", MIC ise "Media Interface Connector" anlamına gelir. Hoca bunları "dual access station", "middle interface" gibi adlarla söyledi; kastedilen bileşenler aynıdır.

## Örnek Sorular

### Soru 1: L metrelik halkada aynı anda kaç bit bulunur

(ekrandan, 00:35:00; sayısal değerler derste sözlü, 00:37:56)

Slayttaki soru: "What is the number of bits (b) that can be simultaneously on an L-meter ring?" İletim hızı $R$ Mbps, bit süresi $1/R$ µs, yayılma hızı $SP$ m/µs, her bitin kapladığı uzunluk $SP/R$ m. Derste verilen değerler: $SP = 200$ m/µs, $R = 1$ Mbps, $L = 1000$ m.

**Çözüm (derste verildi):**

1. Bir bitin süresi: $1/R = 1/1 = 1$ µs.
2. Bir bitin halkada kapladığı uzunluk: $SP/R = 200/1 = 200$ m (ara adım eklendi).
3. Halkadaki bit sayısı: $b = L \cdot R / SP = 1000 \cdot 1 / 200 = 5$ bit.

Sonuç: 1 km'lik halkaya aynı anda 5 bit sığar (python ile doğrulandı).

> **Ders sonrası not:** Hoca yayılma hızının birimini "metre bölü milisaniye" diye söyledi; slayttaki birim m/µs'dir. 200 m/ms alınsaydı bir bit 200 km yer kaplardı ve 1 km'lik halkaya bir bit bile sığmazdı; 5 bit sonucu m/µs ile çıkar (200 m/µs = $2 \times 10^8$ m/s).

### Soru 2: 4 byte'lık CRC ne demektir

(derste sözlü, 00:22:45)

802.4 frame'inde CRC alanı 4 byte'tır. Bu ne anlama gelir?

**Çözüm (derste verildi):** 4 byte = 32 bit. Karşı tarafa 32 bitlik bir CRC değeri gönderilir; bu CRC-32 türü, 32. dereceden bir üreteç polinomuyla hesaplanan bir kontroldür.

### Soru 3: İzleme istasyonu hangi durumlarda müdahale eder

(derste sözlü, 00:50:41)

**Çözüm (derste verildi):** İki durumda: hatta belirli süre token görülmediğinde (No Token Frame) yeni token basar; alıcısı tarafından alınmadan halkada dolaşan frame'de (Orphan Frame) frame'i hattan alır, zaman aşımını bekleyip yeni token basar.

### Soru 4: Rezervasyonu iptal edilen istasyon hangi seviyeden rezervasyon yapar

(derste sözlü, 00:45:09)

Seviyesi 2 olan bir istasyonun rezervasyonu seviyesi 6 olan bir istasyon tarafından iptal edildi. Sonraki turda bu istasyon hangi seviyeden rezervasyon yapar?

**Çözüm (derste verildi):** Kendisini iptal eden istasyonun seviyesinden, yani 6'dan; ama yalnız bir tur için. Bir veri gönderdikten sonra kendi seviyesine döner.

## Dersin Toparlaması

Bu derste çarpışmaya dayalı erişim yöntemlerinin sorunlarına karşı geliştirilen token tabanlı yaklaşım ele alındı. 802.4 Token Bus'ta fiziksel bus/tree üzerinde mantıksal bir halka kurulur, token komşudan komşuya dolaşır ve yalnız token sahibi gönderir; protokol 10 zaman ve 24 durum bilgisi gerektiren karmaşık bir yapıdadır, 4 öncelik seviyesi (0, 2, 4, 6) ve 8182 byte'a kadar veri taşıyan bir frame yapısı vardır. 802.5 Token Ring aynı fikri halka topolojisinde uygular: 3 byte'lık token, S/A frame ayrımı, token resizing, AC byte'ı ile öncelik ve rezervasyon, istasyon başına zaman sınırı ve No Token Frame ile Orphan Frame durumlarında müdahale eden izleme istasyonu bu protokolün temel parçalarıdır. Bitin fiziksel uzunluğu ($SP/R$) ve halkadaki bit sayısı ($b = L R / SP$) hesaplandı.

Son olarak token tabanlı çalışan ama IEEE yerine ANSI standardı olan FDDI incelendi: fiber üzerinde 100 Mbps, 5 zamanlama register'ı, 4B/5B ve NRZI kodlama, abort frame içermeyen framing ve DAS, SAS, DAC, SAC bileşenleriyle kurulan çift halka yapısı. Bir sonraki derste kablosuz protokollere, özellikle 802.11'e geçilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
