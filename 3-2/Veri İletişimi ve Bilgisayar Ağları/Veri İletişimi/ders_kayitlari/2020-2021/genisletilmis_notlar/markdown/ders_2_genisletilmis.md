# Ders 2 Genişletilmiş Notu: Veri İletim Teknikleri ve İletim Ortamları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dijital Veri İletim Teknikleri ve İletim Ortamının Özellikleri
- 2. Paralel İletim
- 3. Seri İletim: RS-232-C ve RS-422
- 4. Asenkron (Eşzamansız) Seri İletim
- 5. Senkron (Eşzamanlı) Seri İletim
- 6. Eşzamanlı ve Eşzamansız İletimin Karşılaştırması
- 7. DTE ve DCE Cihazlar, Standartlar
- 8. İletim Ortamı Türleri: Kablo, Işık, Radyo Dalgası
- 9. Ömür ve Maliyet; Wi-Fi Bandı ve Kanalı
- 10. Kılavuzlu Ortamlar: Koaksiyel Kablo
- 11. Kılavuzlu Ortamlar: Bükümlü Çift (Twisted Pair)
- 12. UTP Kablolarda Kategori Ölçütleri
- 13. CAT Kablolar, Konnektörler ve AWG
- 14. Fiber Optik Kablolar
- 15. Fiber Optik Kablo Kullanırken Dikkat Edilecekler
- 16. Kılavuzsuz Ortamlar
- 17. Veri İletimine Alternatif Var mı?

## 1. Dijital Veri İletim Teknikleri ve İletim Ortamının Özellikleri

Hoca derse önceki haftaları hatırlatarak başladı. İlk hafta veri iletişiminin genel kavramları, sonraki iki hafta OSI referans modelinin yedi katmanı, geçen hafta da analog ve dijital sinyaller işlenmişti. Bu haftanın konusu veri iletim (transmission) teknikleri ve iletim ortamlarıdır. Anlatılanlar çoğunlukla fiziksel katman (physical layer) ve veri bağı katmanı (data link layer) içinde kalır.

Önce "medium" kavramı tekrar edildi. Bir veriyi bir yere gönderirken verinin karşı tarafa ulaşana kadar içinde bulunduğu ortama medium denir. Veri paketlenip hazırlandıktan sonra karşıya giderken iki uç birbirine örneğin fiber optik kabloyla ya da çeşitli tiplerdeki bakır kablolarla bağlı olabilir. Geçen hafta görüldüğü gibi sinyal yolda zayıflar, bozulur ve gürültü ekler. Bunu önlemek için ne sıklıkla güçlendirici kullanılacağı gibi sorular da ortamın özelliklerine bağlıdır.

Slaytta ortamın özellikleri şöyle sıralanmıştı (ekrandan, 00:10:00):

- İletim ortamında mekanik bağlantıyı sağlayan konnektör tipi.
- Tel (hat) sayısı.
  - Sinyal tipi: analog mı, dijital mi gönderilecek?
  - Amaç: örneğin gerçek zamanlı hız gerekiyorsa ve hedef bir metre ötedeki bir makineyse kullanılacak teknik, 300 metre ötedeki ve "gitsin yeter" denen bir makineye göre farklı olur.
- Frekans, genlik ve faz: ortamın izin verdiği ölçüde ayarlanmaları önemlidir.

Hoca, bir kabloyu kestiğinizde içinden başka kabloların çıktığını hatırlattı. Gönderilecek verinin ihtiyacına göre kaç ayrı hat gerektiği önemli bir tasarım kararıdır. Fiber optik tarafta, geçen hafta görülen sinyal işleme tekniklerinin çoğuna gerek kalmayacak, çünkü ortamın kendisi bazı imkanlar sağlıyor. Bakır kablolarda ise işin arkasında malzeme bilimi ve fizik vardır. Kablodan düşük gerilimli de olsa elektrik geçtiği için manyetik alan oluşur. Kablo bu manyetik alanla hem çevresini etkiler hem de diğer elektriksel etkilerden etkilenir.

En kaba sınıflandırmada iletim ikiye ayrılır: paralel ve seri.

## 2. Paralel İletim

Paralel iletimde aynı anda birden fazla bit karşıya gönderilir. Örneğin bir byte (8 bit) gönderilecekse iki makine 8 ayrı veri kablosuyla bağlıdır ve tek bir clock darbesinde 8 bit birden gider. Sayı illa 8 olmak zorunda değildir, paralel iletimin farklı sürümleri vardır.

Eski yazıcıların (örneğin nokta vuruşlu yazıcıların) paralel portları bu tekniğin tipik örneğidir. Bu konnektörlerde 25, 36 hatta 40'a yakın pin bulunur, ama pinlerin hepsi veri taşımaz. Slayttaki iki konnektör şemasında (ekrandan, 00:15:00):

- DB-25 erkek konnektörde 2-9 numaralı pinler Data bit 0-7'dir. Diğer pinler Strobe, Autofeed, Error, Reset, Select, Paper out, Busy, Acknowledge ve signal ground hatlarıdır.
- 36 pinli Centronics erkek konnektörde (yazıcı tarafı) yine Data bit 0-7 bulunur. Kalan pinler Strobe, Acknowledge, Busy, Paper out, Select, Autofeed, Reset, Error, Shield ve çok sayıda signal ground'dur.

Yani her iki konnektör de temelde 8 bit gönderir. Geri kalan pinler kontrol ve güç içindir. Yazıcının meşgul olduğunu, kağıdın bittiğini, hata ya da reset durumunu bildiren ayrı pinler vardır. Centronics daha fazla kontrol sinyaline ihtiyaç duyar.

Standart paralel arayüzde hız yaklaşık 155 kByte/s'dir (ekrandan, 00:15:00). Veri hızı normalde kilobit, megabit, gigabit cinsinden konuşulur. Paralel iletimde aynı anda bir byte gönderildiği için hesap byte üzerinden yapılır. Bu çok yüksek bir hız değildir. Üstelik en fazla kablo uzunluğu 7,5 metredir. Bu uzunluk boyunca veri arada başka bir ağ donanımından geçmez, yani bilgisayar ile yazıcı doğrudan bağlıdır. Geliştirilmiş paralel iletim yöntemleri saniyede yaklaşık 3 MB veri gönderebilir. <!-- BELİRSİZ: altyazıda "EGP ve EPP" geçiyor; büyük olasılıkla EPP (Enhanced Parallel Port) ve ECP (Extended Capabilities Port) kastediliyor. -->

Paralel port konnektörü görünüş olarak bilgisayarlardaki VGA kablosuna benzer. Bir ucu erkek, öbür ucu dişidir ve pinler birbirinin tam karşısına oturur. Laplink ve interlink gibi sık kullanılan arayüzler vardır.

Paralel iletim günümüzde pek kullanılmıyor. Bunun nedenleri:

- Bir kablonun içinde 36 ayrı tel vardır. Bu doğal olarak daha maliyetlidir.
- Kabloyu örneğin 100 metreye uzatmak için hem maliyet artar hem de daha iyi malzeme ve teknik gerekir.
- Çok sayıda hattın senkronizasyonu ve çok pin kullanımı sorun çıkarır.

Temel mantık şudur: aynı anda birden fazla biti karşı tarafa tek seferde gönderebilmek.

**Soru (sohbetten aktarıldı):** Burada clock senkronizasyonu yok mu?
**Cevap:** Şu an anlatılan durumda iki taraf arasında mantıksal ya da fiziksel düzeyde bir senkronizasyon yok. Clock senkronizasyonunun olduğu durumlara ileride geçilecek.

## 3. Seri İletim: RS-232-C ve RS-422

Seri iletimde tek bir veri hattı vardır. Gönderilecek veri bu hat üzerinden farklı zaman dilimlerinde birer bit olarak karşıya ulaştırılır (ekrandan, 00:20:00; slaytta iki bilgisayar arasında tek hat üzerinde sırayla giden bitler çizilmişti).

"Tek hat" ifadesi half-duplex için geçerlidir. Full-duplex iletişimde siz veri gönderirken karşı taraf da size veri gönderir. Tek hat üzerinde aynı anda çift yönlü veri göndermek ek teknikler gerektirir ve iletim hızını düşürür. Bu yüzden full-duplex için bir alış ve bir veriş olmak üzere iki veri hattı düşünülür. İkisi de yine seri çalışır, veriyi birer bitlik sinyaller halinde iletir.

### 3.1 RS-232-C

RS-232-C seri iletişimde en çok kullanılan tasarımlardan biridir. Slayttaki bilgiler (ekrandan, 00:25:00):

- 9 tel:
  - RX (alım)
  - TX (gönderim)
  - GND (toprak)
  - 6 akış kontrol (flow control) teli
- 155 kbit/s
- 15 metre
- NRZ-L:
  - $(-15 \sim -5)\,V_{DC} \rightarrow 1$
  - $(+5 \sim +15)\,V_{DC} \rightarrow 0$

Paralel tarafta 25, 36, 40 küsur tel varken burada 9 tel vardır. Altı akış kontrol telini birçok durumda görmeyeceğiz. Veri asenkron gönderilecekse seri iletişim iki kabloyla bile yapılabilir. Hoca "kablo içinde kablo" derken tek tek yalıtılmış, ayrı plastikle sarılmış hatları kastettiğini belirtti. Bunlar şerit kablo gibi yan yana da olabilir, bilgisayar toplayanların anakarta taktığı ince kablolar gibi.

Hız 155 kbit/s'dir. Bu, paralel portun ulaştığı hızdan düşüktür. Bunun bir nedeni seri gönderimdir. Diğer nedeni asenkron iletimde neyin ne zaman gönderileceği konusunda bir anlaşma olmaması ve kontrol kısmının artmasıdır.

Geçen hafta görülen NRZ-L kodlamasında bu kablo $-15$ ile $-5$ volt arasındaki değerleri 1, $+5$ ile $+15$ volt arasındaki değerleri 0 olarak gönderir. Bu teknikte veri gönderimi sırasında sıfır gerilim seviyesi hiç oluşmaz. Ancak mantıksal düzeyde karşılıklı bir senkronizasyon sağlanamayabilir. Bu da birazdan görülecek sorunları doğurur.

### 3.2 RS-422 ve uzunluk sınırları

RS-232'nin daha gelişmiş hali RS-422'dir. Aynı mimaride çalışır, ama hocanın verdiği değere göre 300 metreye kadar kablo uzunluğuna izin verir.

300 metreye neden gerek olsun? Kablolar yalnız ev ve iş yerinde kullanılmaz. Bütün ülkenin internet altyapısı kablolardan oluşur. Evinizin servis sağlayıcının santraline ne kadar uzak olduğu, kablonun uzunluğuyla doğrudan ilgilidir.

Peki neden 300 metre de 500 metre değil? 500 metre de çalışır, 232 kablosunu 15 metreden uzun kullanıp çalıştığını görebilirsiniz. Sınırın nedeni hata oranıdır. Hocanın örneğinde 300 metreye kadar hata yaklaşık %1'dir, 300 metreden sonra birden %15'lere çıkar, yani her 100 bitten 15'i hatalı gelir. Belli bir limitten sonra hata üstel olarak artar. Hatalı gelen veri tekrar istendiği için sonuçta hızınız azalır.

> **Ders sonrası not:** RS-422 standardında en büyük kablo uzunluğu düşük hızlarda büyük olasılıkla 1200 metre civarındadır. Hocanın verdiği 300 metre, belirli bir hız için verilmiş bir değer olabilir.

Seri iletişimde iki temel teknik vardır: asenkron ve senkron iletişim. Hocaya göre seri iletişimde asenkron yapı iki kabloyla, senkron yapı dört kabloyla kurulabilir.

## 4. Asenkron (Eşzamansız) Seri İletim

### 4.1 Temel özellikler

Slayttaki maddeler (ekrandan, 00:35:00):

- Basit, ucuz.
- Taraflar arasında verinin geliş ritmi aynı değildir.
- Gelen iletimin ne zaman başladığını ve ne zaman bittiğini söylemek mümkün değildir.
- Alıcı ve verici her bitin hatta ne kadar kalacağı konusunda anlaşmalıdır.
- Start bit: 0, pozitif gerilim.
  - 8-N-1
    - 1 + 8 + 1 → LSB
    - N: parity biti yok

Asenkron iletimin çekici yanı ucuz ve basit olmasıdır. Senkron iletişimde iletimin bir ritmi vardır: siz gönderdiğinizde karşı taraf alır, alamıyorsa neyi alamadığını bilir. Asenkron tarafta ise siz gönderirsiniz, karşı tarafın ne zaman alacağı ile ilgilenmezsiniz.

Gelen mesajın ne zaman başlayıp bittiği, mesajın önüne ve arkasına bir şeyler eklenmeden anlaşılamaz. Nereden başladığını bilmediğiniz bir mesaj anlamsızdır. Bu yüzden her mesajın başına ve sonuna bitler eklenir. Gönderici ve alıcı farklı uzunlukta bitler kullanarak da anlaşabilir. Örneğin bir bitin belli bir süresi varsa, ondan daha uzun süren bir bit "bitiş biti" anlamına gelebilir.

Genellikle NRZ-L yapısı kullanılır. Start biti olarak 0, yani $+5$ ile $+15$ volt arasında pozitif bir gerilim gönderilir.

### 4.2 8-N-1 ve 7 bitlik düzen

8-N-1 düzeninde gönderilecek veri 8 bittir. Senkronizasyon olmadığında alıcı "şu an kaçıncı biti okuyorum" sorusunda zorlanır. Denemelerde 8 bitten sonra hata oranının yükseldiği görülmüş, bu yüzden 8 bitte kesilmiştir. Bir karakter şöyle gönderilir:

- 1 start biti (0),
- 8 veri biti,
- süre bakımından uzun bir stop biti.

8 bit göndermek için 10 bit gönderilir. Kayıp, toplam içindeki payına göre $2/10 = \%20$, veriye göre $2/8 = \%25$'tir. Önce en az anlamlı bit (LSB) gönderilir, sonra anlamlı bitlere doğru gidilir. Bu düzende parity kontrolü yoktur, yani hata kontrolü için ek bir çaba harcanmaz.

Bir diğer düzende tek seferde 7 bit veri gönderilir. Yine bir başlangıç ve bir bitiş biti vardır, ayrıca even parity kontrol edilir: gelen verideki 1'lerin sayısının çift olup olmadığına bakılır. Hata tespiti için bir bit daha gitmiş olur. Hata kontrolü ileride ayrıntılı işlenecek.

Stop biti 1,5-2 bit uzunluğundadır. Örneğin her bit belli bir sürede gönderiliyorsa stop biti, stop biti olduğu anlaşılsın diye bunun yaklaşık iki katı sürede gönderilir. Asenkron olduğu için verinin nerede başlayıp bittiği bu şekilde anlaşılır.

**Soru:** 8-N-1'de 8 bitten sonra kesiyoruz, yani 8 bit yollayıp başına sonuna 2 bit mi ekliyoruz? Küçük paketler halinde mi gidiyor?
**Cevap:** Evet. Her iletimde 8 bit artı 2 bit gider. Küçük paketler halinde gönderilir ve paketler yaklaşık %20 büyüyerek gider. Bu, yalnız 8 bitlik veriler gönderilebilir demek değildir. Örneğin 1,5 GB'lık bir film 8 bitlik parçalara bölünerek gönderilir.

Hoca burada bir hesap yaptı. Saniyede 3 MB'a ulaşan bir hızda 1,5 GB'lık dosya $1500/3 = 500$ saniyede gider. Bu yaklaşık 8,3 dakikadır (hoca "9 dakika falan" dedi). Başa ve sona eklenen bitler de hesaba katılınca süre biraz daha uzar. Hoca bunu "11-12 dakika" diye tahmin etti. Veriye göre %25'lik ek yükle hesap yaklaşık $500 \times 1{,}25 = 625$ saniye, yani yaklaşık 10,4 dakika eder (ara adım eklendi).

> **Ders sonrası not:** Hoca 3 MB/s değerini "asenkronda yüksek hızlarda" diye kullandı. Derste bu değer daha önce geliştirilmiş paralel yöntemler için verilmişti. RS-232-C için slaytta 155 kbit/s yazıyor. Hesap yalnız yöntemi göstermek içindir.

### 4.3 Byte'lar arasındaki boşluklar (gap)

Slayttaki ifade (ekrandan, 00:40:00): gönderici ile alıcı arasındaki iletişim eşzamanlı yapılmadığı için gönderilen byte'lar arasında değişken süreli boşluklar (gap) vardır. Şekilde veri akış yönü sağa doğrudur. Her çerçeve "start (Ø), Byte, stop (1)" alanlarından oluşur ve çerçeveler arasında farklı uzunlukta boşluklar vardır.

Boşluklar sürekli değildir. Belirsiz zaman aralıkları, rastgele üretilmiş aralıklar ya da belirli aralıklar olabilir. Bu boşluklar zaman kaybettirmez mi? Evet, boşluklarda da veri gönderilse daha hızlı olurdu. Ancak asenkron çalışıldığı ve verinin başı ile sonu bir taşıyıcı (carrier) sinyal üzerinden bildirilmediği için böyle bir yapı gerekir. Geçen hafta görülen Manchester ve differential Manchester gibi mantıksal senkronizasyon yöntemleri de burada kullanılmaz.

**Soru (dersin ilerleyen kısmında, 01:30:20 civarı):** Asenkron iletimde neden aralarda boşluk (gap) bırakılan bir teknik var?
**Cevap:** Boşluk da bir veri kaybıdır. 8 bit göndermek için başa bir 0 (pozitif gerilim) konur. Ama bu 0, bir önceki iletimin ortasındaki bir 0 da olabilir, çünkü veri içinde de 0'lar gönderilir. Bir önceki gönderim ile bir sonraki arasında boşluk olursa, boşluğun ardından gelen 0 artık kesin olarak başlangıç bitidir. Yalnız 0 gelmesi yetmez. Bu yüzden bazı tekniklerde belirli clock aralıklarında, bazılarında rastgele, bazılarında aynı uzunlukta boşluk bırakılır.

**Soru:** Boşluk nasıl sağlanıyor, o sırada hatta hiçbir şey yok mu?
**Cevap:** Asenkron tarafta boşluk için hiçbir şey gönderilmez. Veri gönderilirken hatta sıfır gerilim olamaz. NRZ-L'de pozitif gerilim 0'ı, negatif gerilim 1'i temsil ediyordu. Hatta $-5$ V ile $+5$ V arasında bir değer varsa veri gönderilmiyor demektir.

### 4.4 Zaman kayması (time skew) ve dial-up

Slayttaki maddeler (ekrandan, 00:45:00):

- Time skew
  - İki taraf arasındaki işlem hızı farkı %5 ise
    - 8. bit → %45
- Dial-up
  - Carrier signal

Gönderilen verinin karşıya ulaşmasında bir zaman kaybı olur, ama ne zaman ulaştığı bilinmez. Hoca bunu bir kargo örneğiyle anlattı: bir gönderinin 72 saatte gitmesi bekleniyor, ama süre %5 artı ya da eksi sapabiliyor. Her bitte %5'lik bir belirsizlik varsa bu belirsizlik bitler boyunca birikir. Start bitinden sonra bitler gönderildikçe son bitlere gelindiğinde belirsizlik %45'e ulaşır. Bu oranın %50'nin üstüne çıkması istenmez, çünkü alıcı artık hangi biti okuduğunu karıştırır. Bu yüzden asenkron iletimde bir seferde 7-8 bit gönderilir.

Slayttaki %45 değeri, %5'lik kaymanın start biti dahil dokuz bit süresi boyunca toplanmasıyla elde edilir: $9 \times \%5 = \%45$ (ara adım eklendi). <!-- BELİRSİZ: hoca anlatırken "yedi tanesinin bittiği anda %45" dedi, slaytta "8th -> 45%" yazıyor. Bit sayımının başlangıç noktası altyazıdan net değil. -->

Eskiden internete çevirmeli (dial-up) modemlerle bağlanılırdı. Bağlanırken modemden telefon tuşlanıyormuş gibi sesler gelirdi. Bu bağlantılarda asenkron seri iletişim kullanılıyordu ve hız düşüktü:

- Veri tek seferde küçük parçalar halinde gönderilmek zorundaydı.
- Araya boşluklar konmak zorundaydı.
- Her küçük parçanın önüne ve arkasına bitler eklenmek zorundaydı.

Dial-up'ta asenkron iletim bir taşıyıcı sinyalle birlikte taşınmaya çalışıldı. Normalde ses için döşenmiş telefon altyapısından daha yüksek hacimli internet verisinin nasıl taşınacağı sorusuna bir dönem çözüm buydu. Sonra ADSL'e geçildi. Kilobitlerle ölçülen internetten 1 megabite geçiş o dönem için büyük bir devrimdi.

Ders arasında bir öğrenci eski bir 56K modemden söz etti. Hoca, modemin bağlanırken uzun süre ses çıkarmasının, taşıyıcı sinyalin (carrier) karşı taraftan algılanmaya çalışılmasından kaynaklandığını açıkladı. Taşıyıcının başı ve sonu yakalanamazsa işlem tekrarlanır. Veri gelmeye başladığında hat otomatik olarak cevaplanır, bir telefonun kendiliğinden açılması gibi.

## 5. Senkron (Eşzamanlı) Seri İletim

### 5.1 Temel özellikler

Slayttaki maddeler (ekrandan, 00:50:00):

- Asenkrona göre tek iletimde çok daha büyük veri aktarımı (>1000 byte).
- Veri iletimi yoksa:
  - Hatta özel bir bit dizisi gönderilir.
- Bilginin düzgün aktarılması için işlemler ortak bir zamanlama işaretine göre yapılmalıdır.

Asenkronda tek seferde 8 bit gönderiliyor ve başına sonuna bitler ekleniyordu. Senkron iletimde bir pakette yüzlerce, binlerce byte gönderilebilir. İki makine kabloyla bağlı ama veri göndermiyorsa bile hatta özel bir bit dizisi dolaşır ve senkronizasyon sürekli korunur. Böylece veri göndermeye başlandığı anda hat zaten senkrondur.

Burada da gönderilen verinin karşıya ulaşmasında bir zaman kayması olabilir. Fark şudur: bu kaymanın ne kadar olduğu bilinebilir, zaman işaretlenebilir.

Hoca zaman senkronizasyonunun zorluğunu dağıtık sistemlerden bir örnekle anlattı. Bir gün milisaniye hassasiyetinde tam 24 saat değildir. Dünyanın hareketlerine bağlı küçük farklar oluşur. Milisaniye hassasiyetinde çalışması gereken işlemler için dünyanın çeşitli yerlerinde saati hesaplayan istasyonlar vardır ve bu istasyonların bile birbiriyle senkron olması gerekir. Telefon ve bilgisayarlar saatini internetten bu merkezlere göre ayarlar. Ayar kapatılırsa bir süre sonra dakikalarca fark oluştuğu görülür. Sorun şudur: merkez "şu an saat budur" bilgisini gönderir, ama bu bilgi yolda belirsiz bir süre geçirir. "Şu saatte gönderdim" demek de yetmez, çünkü iki tarafın saati zaten senkron değildir. Dağıtık tarafta bu sorun tam çözülemez. Senkron iletimde zamanın işaretlenmesi daha makul biçimde ilerler.

Senkron iletim için hocanın benzetmesi bir otomotiv fabrikasının üretim hattıdır. Hat sabit hızla, örneğin saniyede bir metre ilerler. Bir çalışan koltukları, bir diğeri direksiyonu, bir başkası camı takar. Her biri işini kendisine ayrılan zaman aralığında (örneğin 33 saniyede) bitirir. Araba ilerlerken çalışana yeni araba gelir, önceki arabanın tamponunu da başka biri takar. Senkron iletişim bu düzene benzer.

### 5.2 Clock kablosu ve maliyet

Senkronizasyon clock darbeleriyle sağlanır. Bazı senkron tekniklerde clock darbeleri ayrı bir kablodan gönderilir. Seri iletişimin önemli bir amacı az kablo kullanarak maliyeti düşürmekti. Bir kablo daha eklemek, metre başına maliyeti hemen artırır. Clock bilgisi ayrı kablodan gönderiliyorsa ve en sorunlu konu clock üzerinden senkronizasyon olduğu için bu yöntem daha çok kısa mesafeli hatlarda kullanılır. Diğer durumda veri, senkronizasyon için gönderilen özel bir bit dizisinin üzerinde gider.

### 5.3 Preamble, postamble ve HDLC örneği

Fiziksel senkronizasyonun yanında mantıksal düzeyde de senkronizasyon sağlanır. Kontrol ve senkronizasyon için verinin önüne preamble, sonuna postamble bit dizileri eklenir. Asenkronda başa bir 0 biti, sona bazen bir parity biti ve uzun bir stop biti ekleniyordu. Burada ise paketler 1000 byte'tan büyüktür, belki 4000-5000 byte'tır. Kontrol bit dizileri mantıksal seviyeye göre farklı uzunluktadır ama en fazla yaklaşık 100 bittir. HDLC'de (High-Level Data Link Control) önüne ve arkasına eklenen kontrol bitlerinin toplamı 48 bittir.

Hocanın derste çözdüğü örnek:

- **Verilen:** 1000 karakter HDLC ile gönderilecek. Her karakter ASCII tablosundan, 8 bit. Bu 1000 karakter bir blok olarak gönderilir. HDLC kontrol bitleri: 48.
- **İşlem:** Blok $1000 \times 8 = 8000$ bittir. Toplam $8000 + 48 = 8048$ bit gönderilir.
- **Sonuç:** Kontrol bitlerinin yükü $48/8048 \approx \%0{,}6$'dır.

Asenkron tarafta bu oran %20'dir. Senkron iletimde de başa ve sona bir şeyler eklenir, hatta tek bit değil bit dizileri eklenir. Ama tek seferde çok daha büyük veri gönderildiği için yük yaklaşık %0,6-1 düzeyinde kalır.

> **Ders sonrası not:** Hoca bu karşılaştırmada bir an "asenkron olduğu için tek seferde daha büyük veriler gönderebiliyoruz" dedi. Bağlama göre kastedilen senkron iletimdir.

## 6. Eşzamanlı ve Eşzamansız İletimin Karşılaştırması

Slayttaki tablo (ekrandan, 01:20:00):

| Eşzamanlı (senkron) | Eşzamansız (asenkron) |
|---|---|
| + Çok daha verimli kullanım | + Basit |
| + Daha iyi hata kontrolü | + Ucuz |
| + Yüksek iletim hızı | + Zamanlama için ek çaba gerekir |
| | + Sınırlı hız |
| | − Sınırlı hata kontrol mekanizması (parity) |
| | − Start/stop bitleri nedeniyle %20 kayıp |

Eşzamanlı iletimde bitler çok daha verimli kullanılır. Asenkronda kontrol kısmının veri üzerindeki yükü %20 ve üstündeyken burada %1'ler düzeyindedir. Hata kontrolü daha iyidir, çünkü gönderilen kontrol bitleri daha kapsamlıdır, hata hızlı yakalanır ve kanal boşken bile özel bir senkronizasyon bit dizisi dolaştığı için senkronizasyon sürekli sağlanır. Hesaplardan da görüldüğü gibi yüksek veri iletim hızlarına ulaşılabilir.

Eşzamansız iletim daha basittir: tek seferde 8 bitlik veri gönderilir, başına ve sonuna birer bit eklenir. Hem hat maliyeti hem elektrik tüketimi açısından daha ucuzdur. Zamanlama için ek çaba gerekir. Taşıyıcı sinyal üzerinden bir şeyler yapılabilir, ama bu kapasiteyi düşürür ve hız senkron tarafa göre sınırlı kalır. Hata kontrolü parity gibi basit mekanizmalarla yapılır: gönderilen 1'lerin sayısının çift mi tek mi olduğuna bakılır. İki bit birden bozulursa parity bunu yakalayamaz.

> **Ders sonrası not:** Hoca bağlantısı koptuktan sonra konuya dönerken "eşzamansızda daha iyi hata kontrolleri var" dedi. Slayta ve hemen ardından yaptığı açıklamaya göre doğrusu, daha iyi hata kontrolünün eşzamanlı iletimde olduğudur.

**Soru:** 5G, hata kontrolünü sıfıra yakın bir düzeye indirdiği için mi bir devrim sayılıyor?
**Cevap:** Hoca önce mobil 5G ile modemlerdeki 5 GHz bandını ayırdı. Mobil 5G'de dalga boyu küçülür, bu sayede yüksek frekanslarda çok daha hızlı veri akışı sağlanır. Sorun şudur: dalga boyu küçüldükçe kullanıcının baz istasyonuna daha yakın olması gerekir, yani çok daha sık baz istasyonu kurmak gerekir. Bu yüzden telefonların ve bilgisayarların da bir tür erişim noktası gibi davranması fikri vardır. Hocaya göre 5G sıradan ev internet kullanıcısının hayatında radikal bir değişiklik yaratmayacak. Asıl fark, gecikmenin ve kopmaların kritik olduğu gerçek zamanlı uygulamalarda (örneğin uzaktan ameliyat) olacak.

## 7. DTE ve DCE Cihazlar, Standartlar

Senkron veri iletişimi iki tür donanım birimi üzerinden çalışır:

- **DCE (Data Circuit-terminating Equipment):** Bildiğimiz modem.
- **DTE (Data Terminal Equipment):** Modeme bağlanan ve veri aktarımı için kullanılan her şey: bilgisayar (akıllı telefonlar da bu anlamda bilgisayardır), yazıcı, faks gibi modem aracılığıyla bağlanan cihazlar.

> **Hocanın vurgusu:** Sınavda "DTE cihazlara örnek veriniz" gibi sorular gelebilir, bu ayrıma dikkatli bakmak lazım.

İletişim şöyle işler: bir DTE cihaz mutlaka bir DCE cihaza bağlıdır. Ağdaki konuşma DCE cihazdan DCE cihaza olur ve karşı taraftaki DCE yine bir DTE cihaza bağlıdır.

```text
DTE  -->  DCE  ==== (ağ) ====  DCE  -->  DTE
```

Senkronizasyonu sağlayan, sinyali ve başlangıç/bitiş bitlerini gönderen işlemler bu DCE cihazlar üzerinden yapılır.

Cihazların birbiriyle konuşabilmesi için ortak standartlarda haberleşmeleri gerekir. Hoca bu standartları ezberlemenin gerekmediğini, ama çeşitli firma ve kuruluşlarca standartlar geliştirildiğini bilmenin önemli olduğunu söyledi. Çoğu de facto, bir kısmı de jure standarttır. Bir modemin desteklediği standart tipleri vardır. Başka bir IP adresine veri gönderdiğinizde o adresin bağlı olduğu modem, sizin kullandığınız protokolü anlayan bir makinedir. Farklı markalardaki modemlerin birbirini anlaması bu standartlar sayesindedir.

## 8. İletim Ortamı Türleri: Kablo, Işık, Radyo Dalgası

Veri bugün temelde üç şekilde karşıya gönderilebilir (ekrandan, 01:35:00):

- **Kablo (wire):** Kablolu iletim.
- **Işık (light):** Işık kablonun içinden gönderilebilir (fiber optik kablolar) ya da bir modemden havaya yayılabilir.
- **Radyo dalgası (radio wave):** Mobil hattımız, modemin 2,4 GHz veya 5 GHz yayını, radyo yayını, çanak antenle uydudan yayın almak hep radyo dalgasıdır.

Işık yayan modemler, radyo dalgasına göre çok yüksek hızlara ulaşabilir. Ama radyo dalgalarının belli dalga boyları duvardan geçebilirken ışık geçemez. Modemle aranızda herhangi bir engel varsa ışık size ulaşmaz, modemi doğrudan görmeniz gerekir. Ortam ışığının buna karışmaması için kullanılan ışık, insan gözünün görmediği türdendir. Radyo dalgaları yönsüzdür. Işığın da yönsüz bir türü vardır: odadaki bir ampul her yeri aydınlatır. Ama ampulün üstü gibi karanlıkta kalan noktalar sorun olur. Bu yüzden ışıkla çalışan bir modem her ev için ihtiyacı karşılamayabilir. Dersin odağı ışık tarafında fiber optik kablolar olacak.

> **Ek bilgi (derste anlatılmadı):** Görünür ya da kızılötesi ışıkla havadan veri taşıyan bu tür sistemler literatürde genellikle Li-Fi (Light Fidelity) ya da optik kablosuz iletişim adıyla anılır.

**Soru:** Radyo dalgalarını da ışık olarak biliyorum. Bunlar farklı dalga boyları mı, farklı bir ışık mı?
**Cevap:** Hepsi elektromanyetik spektrumun parçalarıdır ve spektrum birazdan gösterilecek. Ama gönderim teknikleri farklıdır. Wi-Fi, mobil şebeke ve uydu iletişiminde radyo dalgalarının dalga boyları farklı olduğu için işlenmeleri de farklıdır. Işığın kablo içinde ve havada gönderimi daha da farklı olduğu için ayrı ele alınır.

## 9. Ömür ve Maliyet; Wi-Fi Bandı ve Kanalı

### 9.1 Ömür ve maliyet grafiği

Veri iletim ortamları, bilgisayarlar ve yazılımlar genellikle ömür (life) ve maliyet (cost) parametreleriyle değerlendirilir. Slayttaki çubuk grafikte (ekrandan, 01:40:00) sol tarafta ömür, sağ tarafta maliyet gösterilir:

| Bileşen | Ömür | Maliyet |
|---|---|---|
| Kablolama (wiring) | En uzun | En düşük |
| Yerel ağ (LAN) teknolojisi | Daha kısa | Daha yüksek |
| Bilgisayar teknolojisi | Daha da kısa | Daha da yüksek |
| Yazılım | En kısa | En yüksek |

Bir şeyin maliyeti ne kadar düşükse ömrü o kadar uzundur. Bu her zaman kaliteli olduğu anlamına gelmez. Hocanın örneğine göre bazı yerlerde kablolar doksanlı yıllarda, akıllı telefonlardan çok önce döşenmiştir ve hâlâ kullanılmaktadır. Bir kez altyapı maliyeti ödenir, uzun süre kullanılır.

Bir LAN kurmak için ise satın alma yapılır: iş yerinde şu kadar makine, şu kadar kablosuz cihaz var, buna göre bir sistem kurulur. Bu teknolojinin ömrü modemin ve teknolojinin ömrüyle sınırlıdır. Örneğin yeni alınan bir telefon yalnız 5 GHz ile çalışıyorsa ortamdaki 2,4 GHz ağları göremez. Kablolu altyapıya göre daha hızlı değişen teknolojilerdir: raf ömrü daha kısa, maliyeti daha yüksektir.

Bilgisayar teknolojisi derken donanım (işlemci, RAM, anakart) kastedilir. Moore yasasına göre bir bilgisayar 18 ayda bir eskir: bir buçuk yıl sonra ondan iki kat daha iyi bir teknoloji çıkmış olur. Uzun yıllar işlemcilerdeki gelişim bu yasayı izledi. Artık transistörlerde inilebilecek fiziksel sınıra yaklaşıldığı için bu gidiş sürmüyor ve elektrikle çalışan bilgisayarlardan farklı yapılara, transistör dışındaki elemanlara geçiş düşünülüyor.

> **Ek bilgi (derste anlatılmadı):** Gordon Moore'un 1965'teki gözlemi aslında bir yonga üzerindeki transistör sayısının düzenli aralıklarla (sonradan yaklaşık iki yılda bir) ikiye katlandığıdır. "18 ayda bir performansın iki katına çıkması" bu gözlemin yaygın bir yorumudur.

Yazılımın maliyeti en yüksek, ömrü en kısadır. Sürekli güncelleme çıkar. Hoca, güncellemelerin açıklamasını okumadan "tümünü güncelle" demek yerine yalnız ihtiyaç duyulan özellikler için güncelleme yapmayı ve veri israfından kaçınmayı önerdi.

**Soru:** Linux'ta da sürekli güncelleme geliyor. Bu telefondaki güncellemelerden farklı mı?
**Cevap:** Bilgisayara kurulan bir program, siz onu açmadıkça ya da otomatik güncellemeyi etkinleştirmedikçe güncelleme uyarısı göstermez. Uygulamalar bir dağıtım sistemi (mağaza) üzerinden sunuluyorsa sistem güncelleme olduğunda bildirim çıkarır. İkisi farklı mekanizmalardır.

### 9.2 Wi-Fi: frekans bandı ve kanal

2,4 GHz ve 5 GHz bantlarında çok sayıda kanal vardır. Modemler örneğin 300 kanalı destekleyebilir, ama bir ülkede yasal olarak kullanılabilen kanal sayısı çok daha azdır. Aynı donanım farklı ülkelere farklı firmware ile satılır. Bir ülkede yasal olan bir kanal başka bir ülkede yasal olmayabilir.

Bant ile kanal ayrı şeylerdir. Hocanın örneği: küçük ofislerin yan yana olduğu bir binada Wi-Fi'ya bağlanmak istediğinizde yüzlerce ağ görürsünüz. Herkes varsayılan ayarları değiştirmediği için aynı kanaldan konuşmaya çalışır. Kanal bir boru gibidir: ortamda 17 boru varken herkes aynı borudan konuşuyorsa tıkanıklık olur. Çözüm, modemin arayüzüne girip (örneğin 192.168.1.x gibi bir adresten) kanalı değiştirmektir. Hangi ağın hangi kanalda olduğunu tarayıp daha boş kanala geçmek mümkündür.

**Soru:** Çift bantlı bir modemde iki ağa ayrı isimler verdim. Anlatılan şey bu mu?
**Cevap:** Hayır. Önce 5G (mobil teknoloji) ile 5 GHz (frekans) karıştırılmamalıdır. Bir modem destekliyorsa iki bantta aynı anda yayın yapabilir ve bazı kullanıcılar birine, bazıları diğerine bağlanabilir. 2,4 GHz daha uzaktan çeker ama veri kapasitesi düşüktür. Frekans yükseldikçe veri daha kısa mesafeye gönderilebilir. Anlatılan kanal ise aynı bandın içindeki alt kanallardır. Apartmanda herkes 2,4 GHz'de aynı kanalı kullanıyorsa başka bir kanala geçmek daha hızlı iletişim demektir.

**Soru:** 192.168.x.x ile başlayan, 100, 101, 102 gibi adresleri ayarladım. Kanal bunlar mı?
**Cevap:** Hayır, bunlar IP adresleridir. Her cihazın fiziksel bir MAC adresi vardır. Modem bu MAC adresine göre yerel ağda bir IP adresi verir. Bu otomatik olabilir ya da elle adres rezervasyonu (reservation) yapılabilir. Modemin internette tek bir IP adresi vardır. Modeme bağlı bütün cihazlar dışarıya bu tek IP üzerinden çıkar. Bu, makinelere isim vermek gibidir. Kanal ise verinin gönderildiği yoldur.

**Soru:** Kanalı değiştirdiğimizde kablosuz sinyalin neyini değiştirmiş oluyoruz?
**Cevap:** Gönderilen kanalı değiştirmiş oluyoruz. GHz değeri ne kadar hızlı konuştuğunuzu gösterir: 5 GHz ile 2,4 GHz arasındaki fark budur. Kanal ise iki odayı bağlayan farklı borulardan hangisinin kullanıldığıdır. Modem kurulumda o an en uygun kanalı seçer, ama bu seçim genelde kendiliğinden güncellenmez. Yıllar içinde çevredeki ağlar değişir, bu yüzden ara sıra tarama yapıp daha boş kanala geçmek gerekir. Teknik olarak kanallar arasında dalga boyunda küçük farklar vardır.

## 10. Kılavuzlu Ortamlar: Koaksiyel Kablo

İletim ortamları kılavuzlu (guided) ve kılavuzsuz (unguided) olarak ikiye ayrılır. Guided, ortamda verinin izlediği bir kablonun, bir "rehberin" bulunduğu anlamına gelir. Fiziksel katmanda bağlanan kablonun kalitesi, çapı ve özellikleri veriyi göndermek için ne kadar elverişli olduğunu belirler.

Slayttaki bilgiler (ekrandan, 02:00:00):

- Coaxial Cable
  - AUI (Attachment Unit Interface)
  - Ethernet
  - Thick: 10 mm

Şekillerde 10BASE-5 ağ kartı, DB-15'ten AUI'ye bağlantı ve kalın (thicknet) omurga kablosuna takılı bir transceiver ile transceiver kablosu görülüyordu.

Koaksiyel kablo deyince akla çanak antenden televizyona ya da uydu alıcısına takılan kablolar gelmelidir. Bilgisayar tarafında Ethernet için kullanılmıştır. Eski bilgisayarlarda koaksiyel Ethernet portu bulunurdu. Bu kullanım artık eskidi.

Kablonun yapısı içten dışa:

- Ortada asıl bakır iletken,
- onun dışında plastik yalıtım,
- onun dışında alüminyum shield (hem dışarıya yayılan hem dışarıdan gelen manyetik alanı azaltarak hatayı düşürmek için),
- en dışta plastik kılıf.

Kalın (thick) türde 10 mm olarak ölçülen kısım asıl iletkenin çevresidir. Koaksiyel kabloda kablonun uzun olması beklenmez. Hocanın örneği: üç katlı bir evde tek çanak antenden üç televizyona kablo çekilirse antene en yakın televizyon kaynağın çoğunu kullanır, uzun kabloyla bağlı televizyona sinyal yetmeyebilir. Sinyalin güçlendirilmesi gerekir. Normal bakır elektrik kablosu gibi kesip birbirine bağlayıp bantlamak yetmez. Kalın kablolarda transceiver'lara "vampir" denen özel bağlantılar kullanılır. İnce türler (yaklaşık 5 mm) bilgisayara televizyon kablosu gibi bağlanır ve T aygıtlarla çoklanır: girişi bir uca takıp iki çıkış almak mümkündür. Shield yalnız hatayı azaltmak için değil, büyük olasılıkla topraklama için de kullanılır. Bu yüzden yalnız içteki bakır iletkenleri birleştirmek yetmez, bağlantının bütün katmanlarıyla yapılması gerekir.

## 11. Kılavuzlu Ortamlar: Bükümlü Çift (Twisted Pair)

Slayttaki bilgiler (ekrandan, 02:05:00):

- Coaxial Cable: AUI, Ethernet, Thick: 10 mm, Thin: 5 mm
- Twisted pair
  - DGM (Data Grade Medium)
  - CATs
  - 2-12 twist/step
  - Different colors
  - 3 farklı tür vardır:
    - UTP (Unshielded Twisted Pair)
      - 100 m = 90 m + 10 m

Twisted, bükülmüş anlamına gelir. Bu kabloların temel amacı manyetik alanın etkisini mümkün olduğunca azaltmaktır. Hocanın örneği: çift yönlü (duplex) iletim yapan bir kablonun bir teli TX, diğeri RX olsun. Kablonun üstüne bir demir çubukla vurulursa ya da üzerinden araba geçerse, teller düz olsaydı hep üstte kalan aynı hat sorun yaşardı. Oysa çift yönlü konuşmada iki yönün hata oranlarının aynı olması gerekir. Bükümlü çiftte teller sürekli yer değiştirdiği için dış etki tek bir hatta değil, dönüşümlü olarak her iki hatta gelir. Bükümün temel amacı da elektromanyetik etkiyi azaltmaktır.

En çok kullanılan bükümlü çift kablolar CAT kablolarıdır, halk arasında patch kablosu da denir. Bilgisayara kablolu internet bağlarken bu kablolar kullanılır. CAT 1'den başlayıp CAT 8'e kadar giden kategoriler vardır. Hoca slayttaki "2-12" ifadesini 2 ile 12 arasında telin birbiriyle bükülebilmesi olarak açıkladı. CAT kablolarda teller ikişer ikişer bükülür. <!-- BELİRSİZ: Slaytta "2-12 twist/step" yazıyor. Bu ifade büyük olasılıkla birim uzunluktaki büküm sayısını anlatıyor, hocanın açıklaması ise bükülen tel sayısı yönündeydi. -->

Farklı renkler farklı anlamlar taşır. Bir CAT kablosunu kestiğinizde içinden dört çift çıkar. Mavi, turuncu, yeşil ve kahverengi teller her biri beyaz bir telle bükülmüştür. İki kabloyu birbirine bağlarken aynı renkler birleştirilir. RJ45 jack'e takarken de belli bir renk sırası vardır. Teknisyenler bu sırayı ezbere bilir, bilmeyenler bakarak takar.

Üç tür bükümlü çift vardır:

- **UTP (Unshielded Twisted Pair):** Shield yoktur, yalnız plastik kılıf vardır. CAT kablolarda kullanılan türdür. Slayttaki "100 m = 90 m + 10 m" ifadesini hoca o an açıklayamadı.
- **ScTP (Screened Twisted Pair):** Çiftlerin tamamını saran alüminyum ya da bakır plakadan bir shield vardır. Dış etkilere daha az maruz kalır, maliyeti de artar.
- **STP (Shielded Twisted Pair):** Dışta genel bir shield vardır, ayrıca her bükümlü çiftin üzerinde de ayrı bir shield bulunur. Çiftlerin birbirine manyetik etkisi böylece azalır.

> **Ek bilgi (derste anlatılmadı):** Yapılandırılmış kablolama standartlarında "90 m + 10 m" ifadesi genellikle 90 metrelik sabit (kalıcı) kablo ile iki uçtaki toplam 10 metrelik patch kablonun birlikte 100 metrelik kanal sınırını oluşturmasını anlatır.

Kabloların ucuna jack takılır, jack bilgisayardaki girişe oturur. Slayttaki eski görselde teller yatay dizilmişti. Yeni kategorilerde (CAT 7 gibi) farklı diziliş görülebilir.

## 12. UTP Kablolarda Kategori Ölçütleri

UTP kablolar kapasite bakımından şu ölçütlerle değerlendirilir (ekrandan, 02:25:00 ve 02:30:00):

- Sinyal frekansı (signal frequency)
- Tel uzunluğu (wire length)
- Doğru bağlantılar (correct connections)
- Zayıflama (attenuation)
- NEXT (Near-End Crosstalk)
- PSNEXT (Power Sum NEXT)
- FEXT (Far-End Crosstalk)
- ELFEXT (Equal Level FEXT)
- PSELFEXT (Power Sum ELFEXT)

Hataların azaltılması için doğru bağlantı önemlidir: örneğin beş kablo birbirine bağlanacaksa hangi ekipmanın kullanılacağı, fiber optik kablo kesildikten sonra bağlantı noktasında veri kaybı olmadan nasıl birleştirileceği gibi sorular performansı etkiler.

### 12.1 Attenuation (zayıflama)

Attenuation, sinyalin kanal içinde ne ölçüde zayıfladığıdır. Dışarıdan gelen etkiler göz önüne alındığında sinyal daha fazla zayıflar. Ne kadar uzunlukta ne kadar gürültüyle karşılaştığı önemlidir.

Hoca bunu kablo kalınlığıyla ilişkilendirdi. 5 mm kalınlığında yuvarlak bir bakır kabloda elektrik, kablonun dış yüzeyinden yaklaşık 1 mm içeriden hareket eder. Sağdan ve soldan 1'er mm gidince $5 - 2 = 3$ mm kalır. Kablo 10 mm olursa yine sağdan soldan 1'er mm gider ve $10 - 2 = 8$ mm kalır. Yani kablo iki kat kalınlaştığında (5'ten 10'a) verinin iletildiği kısım 3'ten 8'e çıkar. Verinin metal üzerinde nasıl iletildiği de bu yüzden önemlidir.

> **Ders sonrası not:** Hoca akımın yüzeyden 1 mm içeride aktığını söyledi. Bilinen deri etkisinde (skin effect) ise yüksek frekanslı akım büyük olasılıkla iletkenin yüzeyine yakın ince bir katmanda yoğunlaşır, merkeze doğru akım yoğunluğu azalır. Kalın kablonun daha az zayıflattığı sonucu yine geçerlidir, ama mekanizma hocanın anlattığının tersidir.

### 12.2 Crosstalk: NEXT ve PSNEXT

Slayttaki şemada (ekrandan, 02:25:00) yerel (local) ve uzak (remote) uçta dört çift vardır, her uçta TX/RX hatları bir hibrit (H) bloğuna bağlanır. Şemada ECHO, ATTENUATION, NEXT ve ELFEXT okları gösterilir.

Bir kablonun içinde dört farklı renkte bükümlü çift vardır. NEXT, diğer bir çiftin belirlenen bir çift üzerinde oluşturduğu elektromanyetik etkidir. Buna crosstalk (karışma) denir. NEXT, sinyalin girdiği uçta ölçülür: sinyal bir uçtan verilir ve aynı uçta komşu çiftteki etkiye bakılır, ya da tam tersi yapılır.

PSNEXT, her bir çiftte oluşan NEXT etkilerinin toplamıdır. Normalde olmaması gerekir ama bazen bir çiftte etki düşükken diğerinde çok yüksek olabilir, örneğin bükümü düzgün yapılmamışsa. Hepsinin toplamı PSNEXT değerini verir.

### 12.3 FEXT, ELFEXT ve PSELFEXT

NEXT'te gönderilen sinyalin diğer kanalda oluşturduğu etki aynı uçta ölçülüyordu. FEXT'te ise etki uzak uçta ölçülür: sinyal bir uçtan gönderilir ve uca ulaştığında diğer çiftte nasıl bir etki oluşturduğuna bakılır.

**Soru (hocanın kendi sorduğu):** Sinyal yol boyunca zayıflıyor. Bu, uzak uçta ölçülen elektromanyetik etkiyi azaltmaz mı?
**Cevap:** Evet. ELFEXT, FEXT değerinden zayıflamanın (attenuation) çıkarılmasıyla bulunur. Her çiftin diğerleri üzerindeki ELFEXT değerleri bulunur. Bunların toplamına PSELFEXT (Power Sum ELFEXT) denir. Bunlar kabloların başarısını test ederken kullanılan temel ölçütlerdir.

## 13. CAT Kablolar, Konnektörler ve AWG

### 13.1 CAT 5e ve propagation delay

Slayttaki CAT 5e maddeleri (ekrandan, 02:30:00):

- gigabit Ethernet
- 4 pieces of 2 (ikişerli 4 çift)
- Propagation delay
  - Skew
    - Fastest - Slowest

CAT 5 serisi en sık kullanılan kablolardır ve gigabit Ethernet sağlar. Bunlar da bakır kablolardır. İçinde ikişer ikişer dört çift bulunur, her çiftin rengi farklıdır. Her çiftin RX/TX uçları olduğu için iletişim çift yönlüdür.

Veri dört farklı çiftten gönderildiğinde her çiftte varış süresi farklı olabilir. Hocanın örneği:

- **Verilen:** Dört çiftte ölçülen varış süreleri 11 ms, 15 ms, 7 ms ve 17 ms.
- **İşlem:** En yavaş ile en hızlı çiftin süreleri birbirinden çıkarılır: $17 - 7$.
- **Sonuç:** 10 ms.

Kanal için beklenen bir değer vardır (örneğin 11 ms). Bundan daha uzun sürede giden varsa bir gecikme farkı (skew) vardır. Hoca bu farka propagation delay dedi.

> **Ders sonrası not:** Slaytta bu hesap "Skew: Fastest - Slowest" alt başlığında. Standart terimlerde propagation delay sinyalin tek bir çiftte uçtan uca gidiş süresidir, en yavaş ve en hızlı çift arasındaki fark ise büyük olasılıkla "delay skew" olarak adlandırılır. Gerçek kablolarda bu değerler milisaniye değil nanosaniye düzeyindedir. Hocanın sayıları yöntemi göstermek içindir.

### 13.2 AWG

Kabloların üzerinde zaman zaman AWG değerleri görülür. AWG, kablonun çap cinsinden kalınlığını söyleyen uluslararası bir standarttır. Örneğin robotik uygulamalarda genellikle 22 ve 24 AWG kalınlıkta kablolar kullanılır. Elektrikçiden kablo alırken kalınlık, kesit ve ağırlık bilgisini içeren AWG kodunu söylemek işi kolaylaştırır. Bilinmiyorsa en kötü ihtimalle arızalı kabloyu götürüp "bundan istiyorum" demek gerekir.

### 13.3 Konnektörler: RJ45 ve GG45

Konnektörlerin erkek ve dişi tarafları vardır. Biri bilgisayarda, biri ona bağlanacak kabloda olabilir. Dört çift için 8 bağlantı (pin) gerekir. Slayttaki konnektör şemasında (ekrandan, 02:30:00):

- RJ45 = Cat. 5e/6/6A
- GG45 = Cat. 7/7A

GG45 CAT 7 ile birlikte çıkan daha yeni bir teknolojidir. Hatayı azaltmak için kablo ve konnektör üzerine ek bağlantılar eklenmiştir.

> **Hocanın vurgusu:** Yalnız kablonun iletim tekniğinin ya da fiziksel imkanlarının iyi olması yetmez. Konnektörlerin ve konnektör bağlantılarının da iyi olması gerekir. Elle çakılan, shield'sız konnektörlerle yapılan bağlantı ile fabrikada basılmış hazır konnektörler arasında veri gönderim hızı bakımından ciddi farklar gözlenebilir.

### 13.4 UTP kabloların sınıflandırılması

UTP, üç tür arasında donanım olarak en düşük kalitede olandır ve sınıflandırma onun üzerinden yapılır. Bugün bulunabilecek en son kategori CAT 8'dir. Hocanın yorumuna göre CAT 4'ten sonra ses için ayrı kanal bulundurma ihtiyacı kalmamıştır, çünkü ses de IP üzerinden (Voice over IP) veri olarak taşınır. Kategorilerin her birinin MHz cinsinden farklı frekansları vardır. Frekans yükseldikçe birim zamanda gönderilebilecek veri miktarı artar.

Konnektör tiplerinde "double connectivity", farklı yönlerden takılabilen bağlantı anlamına gelir. Hoca bunu USB örneğiyle anlattı: normal USB tek yönde takılır, Type-C hangi yönde çevrilirse çevrilsin takılabilir.

Tablodan hocanın okuduğu değerler: CAT 7A için 15 metreye kadar 100 gigabit, 50 metreye kadar 40 gigabit veri gönderilebilir. Bir başka satırda 30-50 metre arasında 40 gigabitten fazla veri gönderilebileceği söylendi. CAT 8 satırındaki değerler kategorinin planlandığı döneme aittir, güncel değerler farklı olabilir. <!-- BELİRSİZ: Kategori tablosunu gösteren kare yok. Hangi değerin hangi kategoriye ait olduğu altyazıdan tam çıkmıyor. -->

## 14. Fiber Optik Kablolar

### 14.1 Yapı

Slayttaki bilgiler (ekrandan, 02:35:00):

- Fiber Optic Cables
  - 300.000 km/s
  - >= 100 Gbps (500 Gbps'e ulaşıldı)
  - Core
  - Cladding
  - Primary buffer
  - Secondary buffer

Kılavuzlu ortamlarda koaksiyel ve bükümlü çift kablolardan sonra üçüncü tür fiber optik kablodur. Işık saniyede yaklaşık 300.000 km hızla gider ve fiber optik kablolarda veri ışıkla taşınır. 100 Gbps değerini rahatça geçer, bazı kablo tekniklerinde 500 Gbps'e ulaşıldığı gözlenmiştir.

Fiber optik kablo dışarıdan bakıldığında dört katmandan oluşur:

- **Core (çekirdek):** Işığın gönderildiği camdan ortam. Işığın kırılmasını farklı şekillerde kontrol etmeyi sağlar.
- **Cladding:** Yine camdan oluşan, ışığın dışarı çıkmasını engelleyen katman. Işık çekirdekte ilerleyebilir, cladding'e çarpınca dışarı çıkamaz ve seke seke karşı tarafa iletilir.
- **Primary buffer** ve **secondary buffer:** Dış etkilerden koruyan iki plastik katman.

Bakır kablolar gibi elektromanyetik olarak etkilenmediği için ek bir koruyucu shield yoktur.

Fiber optik kablolar kullanım yerine göre ikiye ayrılır:

- **İç ortam kabloları:** Dış hava koşullarıyla fazla muhatap olmayan kablolar.
- **Dış ortam kabloları:** Yağmur, rüzgar, çamur gibi etkenlerle karşılaşan kablolar. Bunlarda dört katmanın üzerine bir zırh (armor) ve zırhı kapatan bir plastik kılıf daha konur.

### 14.2 Single mode ve multimode

Fiber optik kablolar temelde ikiye ayrılır: single mode fiber ve multimode fiber.

Single mode fiberde çekirdek, gönderilen ışığın dalga boyuna çok yakın genişliktedir. Bu yüzden ışık dalgaları fazla kırılmadan, sekmeden düz bir şekilde karşı tarafa iletilir. Kanal geniş olmadığı için aynı anda tek bir ışın gönderilebilir.

> **Ders sonrası not:** Hoca çekirdek genişliğini 9 nanometre, ışığın dalga boyunu 1,3-1,5 nanometre olarak söyledi. Doğrusu büyük olasılıkla çekirdek çapı yaklaşık 9 mikrometre, kullanılan dalga boyları ise yaklaşık 1310 ve 1550 nanometredir (1,3-1,55 mikrometre).

Multimode fiberde kanal daha geniştir ve birden fazla ışın aynı anda içinde gidebilir. İki türü vardır:

- **Step index:** Işık duvarlara (cladding sınırına) sık çarparak, kırılarak gider. Aynı anda gönderilen ışınlar farklı yollar izlediği için dağılma (dispersion) yüksektir. Bu yüzden pek tercih edilmez.
- **Graded index:** Işınlar daha az kırılarak, toplanma noktaları daha fazla olacak şekilde gider. Dispersiyon daha küçüktür ve veri gönderim bant genişliği oldukça artar.

Işığın nasıl gönderildiği de önemlidir. Kaynağın önüne bir mercek konur ve merceğin nasıl düzenlendiği ışığın yolunu etkiler. Hocaya göre kapasite bakımından single mode taraf daha düşüktür ve multimode kullanmak gerekir. <!-- BELİRSİZ: Hoca "single taraf kapasite olarak daha düşük" anlamında bir şey söyledi. Bilinen uygulamada büyük olasılıkla single mode fiber uzun mesafede daha yüksek bant genişliği sunar; altyazıdaki ifade ("angle taraf") bozuk olduğu için hocanın kastı kesin değil. -->

### 14.3 Konnektörler ve döşeme

Fiber optik kabloların konnektörleri bakır kablolara göre daha profesyonel ve karmaşıktır (ekrandan, 02:40:00; slaytta üç farklı fiber konnektörün fotoğrafı vardı). Bakır CAT kablosunu kesip tellerini birbirine bağlarsanız belki yine çalışır. Fiber optik kablo ise ışığı kıran ve yansıtan cam katmanlardan oluştuğu için elle kesilip konnektörsüz bağlanamaz.

> **Ek bilgi (derste anlatılmadı):** Fiber optik konnektörlerin yaygın türleri arasında LC, ST ve SC bulunur. Slayttaki fotoğraflar büyük olasılıkla bu türleri gösteriyordu.

Fiber optik altyapı kabloları sokakta döşenirken görülebilir. Bunlar genellikle büyük turuncu borulardır, renklerine göre farklı anlamlar taşırlar. Bakır kablo bükülüp kıvrılabilir, ama fiber optik kablo en fazla belli bir açıyla bükülmelidir. İçindeki cam kırılırsa iletimde çok büyük hatalar oluşur.

### 14.4 Işık kaynakları ve alıcı

- **LED (Light Emitting Diode):** Gönderilen ışık tam olarak odaklanamaz. Bu yüzden bant genişliği düşüktür.
- **ILD (Injection Laser Diode):** Işık odaklanabilir. Bant genişliği, yani veri gönderim kapasitesi açısından çok daha etkilidir.

Hocanın benzetmesi: bir fener ya da LED ampul yaktığınızda her yönü aydınlatır. Bir lazer işaretçide ise ışığın hangi yöne gideceğini tam olarak belirleyebilirsiniz.

Alıcı tarafta ışığı algılayan elemana photodiode denir. Işık da uzaklaştıkça dağılarak zayıflar, bu yüzden uzun mesafelerde güçlendirme yapılabilir.

### 14.5 Fiber optik kablonun avantajları

Işık elektrik sinyaliyle doğrudan ilişkili değildir. Bakır kablolar birbirine manyetik etki yapar, elektrik kablosuna şehir şebekesinden gelen bir gerilim ya da statik elektrik karışması bile bozulmaya yol açabilir. Fiberde bu tür etkiler söz konusu değildir. Bakır kabloya göre avantajlar:

- Çok daha yüksek bant genişliği.
- Elektromanyetik dalgalardan etkilenmeme.
- Bakırdaki gerilim zayıflamasına göre çok daha düşük zayıflama.
- Çevredeki elektriksel etkilerden etkilenmeme (sıyrılmış metal tellerin birbirine değmesi gibi sorunlar yoktur).
- Aynı alanda daha fazla veri gönderebilme, yerden tasarruf.
- Güvenlik: bakır kabloyu açıp paralel bir hat çekerek dinlemek mümkünken fiber optikte gönderen ve okuyan taraf farklıdır. Araya girmek için özel mekanik ekipman gerekir.

## 15. Fiber Optik Kablo Kullanırken Dikkat Edilecekler

Slayttaki ilk madde (ekrandan, 02:45:00): iki uçta kullanılan fiberlerin çekirdek kısımları tam olarak örtüşmelidir.

Kablonun uçlarındaki konnektörlerin birbirine tam oturması gerekir. Bakır kabloda elle çakılan bir konnektör tam oturmasa da düşük hızlarda sorun çıkarmayabilir, fabrikasyon konnektörlerle daha yüksek hızlara ulaşılır. Fiberde ise bu işin otomasyonla yapılması gerekir. Dikkat edilecek diğer noktalar:

- **Toz, kir, yağ ve çizikler:** Işığın geçtiği cam kısımda oluşan her kir ve çizik önemlidir. Konnektör takılırken uçlar alkolle ya da hava tabancasıyla temizlenir. Çizikler cilalanıp törpülenerek yuvarlatılır. Bu yüzden bakımı zordur.
- **Hassasiyet:** Telefon şarj kablosu gibi sallanıp bükülemez. Sert bir sallama bile içerideki camı bozabilir.
- **Koruma kapağı:** Kullanılmayan kablonun cam kanalına toz girip birikebilir. Bu yüzden konnektör uçlarına şapka gibi bir kılıf geçirilmelidir.
- **Lazer tehlikesi:** Kaynak lazer ise canlıların gözüne zarar verebilir. Verinin gelip gelmediğini anlamak için kablonun ucuna bakılmamalıdır.

## 16. Kılavuzsuz Ortamlar

### 16.1 Elektromanyetik spektrum

Kılavuzsuz (unguided) ortamlarda veri bakır kablo üzerinden elektrikle ya da fiber üzerinden ışıkla değil, atmosfer üzerinden gönderilir. Slayttaki spektrum şemasında (ekrandan, 02:50:00) dalga boyu (metre) yaklaşık $10^{3}$'ten $10^{-12}$'ye, frekans yaklaşık $10^{6}$'dan $10^{20}$ Hz'e uzanır. Dalga boyu uzundan kısaya doğru radyo dalgaları, mikrodalgalar, kızılötesi, görünür ışık, morötesi, "yumuşak" ve "sert" X ışınları ve gama ışınları sıralanır. Kaynak örnekleri olarak AM radyo, FM radyo, mikrodalga fırın, radar, insanlar, ampul, X ışını makineleri ve radyoaktif elementler gösterilir.

Dalga boyu değiştikçe dalgaların farklı miktarda veri taşıyabilmesi söz konusudur. İnsan gözü spektrumun yalnız çok küçük görünür kısmını görür. Hiperspektral ve multispektral kameralar farklı filtrelerle farklı spektrum aralıklarından görüntü alarak insan gözünün görmediği şeyleri gösterebilir. Uydularda da bu tür kameralar kullanılır.

Derste odaklanılacak üç kablosuz tür: radyo frekansları, mikrodalgalar ve kızılötesi.

### 16.2 Yayılım türleri

İletişim atmosferin katmanları, özellikle iyonosfer üzerinden gerçekleşir. Hocanın verdiği aralıklar:

- **Yer dalgası (ground propagation):** Yer ile iyonosfer arasında, yaklaşık 2 MHz'e kadar.
- **Gök dalgası:** İyonosfer üzerinden, yaklaşık 2-30 MHz.
- **Görüş hattı (line of sight):** 30 MHz'in üstü.

### 16.3 Radyo frekansları

- Yaklaşık 3 kHz ile 1 GHz arasında kullanılır, daha çok televizyon ve radyo yayını için.
- **Omnidirectional (çok yönlü):** Anten yayını 360 derece her yöne gönderir. Alıcı antenin vericiye çevrilmesi gerekmez.
- Duvarın içinden rahatça geçebilecek dalga boylarına sahiptir.
- Kullanmak için mutlaka yetkililerden izin almak gerekir. Devletler bu frekansları satar ya da kiralar. Örneğin bir radyo istasyonu belli bir frekanstan (ve onun biraz altı ve üstünden) yayın yapar, başkası o frekansı kendi isteğiyle kullanamaz.
- İzin almadan kullanılabilen radyo frekansları da vardır: Bluetooth ve Wi-Fi gibi.

### 16.4 Mikrodalgalar

Slayttaki maddeler (ekrandan, 02:55:00):

- Uydu - yer istasyonu
- Parabolik ve horn antenler
  - Tek yönlü (unidirectional)
  - LOS - Line Of Sight (görüş hattı)
- Mikrodalgalar duvardan geçemez.
- Kullanılan sinyal gücüne bağlı olarak alıcı-verici arasındaki canlılara zararlı olabilir.

Mikrodalgalar daha çok uydu ile yer arasındaki haberleşmede kullanılır. Çanak anten ile uydu arasındaki televizyon yayını mikrodalga üzerindendir. Yönlüdür: anten ters çevrilirse büyük olasılıkla çekmez. Antenler birbirine doğru çevrilse bile arada bina varsa iletişim olmaz. Bu yüzden antenler binaların tepelerine konur. Hocanın verdiği frekans aralığı yaklaşık 1-300 GHz'tir. Hoca belli dalga boylarının canlılar için zararlı olabildiğini, bir kısmının duvardan geçip bir kısmının geçemediğini de ekledi.

### 16.5 Kızılötesi (infrared)

- Daha yüksek frekanslarda çalışır.
- **Noktadan noktaya (point to point):** İki taraf kısa mesafeden birbirini görmelidir. En bilinen örnek evdeki cihazların kumandalarıdır: kumanda cihaza doğru tutulmazsa çalışmaz.
- İnsan gözü göremez ama telefon kameraları görebilir. Kumanda telefon kamerasına tutulup tuşa basıldığında ışık görülür. Pili zayıfsa ışık sönük, bozuksa hiç ışık yoktur.
- Dinlenmeye karşı diğerlerine göre biraz daha güvenlidir. Veri yine de ayrıca şifrelenerek gönderilmelidir.
- Diğer sinyallerle üst üste binme açısından daha elverişlidir.
- Hocanın verdiği değerlere göre en fazla 8 metre mesafede 75 kbps, en yüksek durumda yaklaşık 4 Mbps hıza ulaşılabilir.

Hoca, Bluetooth'tan önceki dönemde telefonların birbirine yaklaştırılıp kızılötesi ile müzik dosyası gibi veriler aktarıldığını anlattı. Telefonlar uzaklaşınca bağlantı koparırdı.

Slaytta farklı ortam tiplerinin maliyet, hız, sinyal zayıflaması, güvenlik, düğüm ekleme ve mesafe açısından karşılaştırıldığı bir tablo vardı. Hoca bunların zaten konuşulduğunu söyleyerek tabloyu ayrıca anlatmadı. <!-- BELİRSİZ: karşılaştırma tablosunu gösteren kare yok. -->

## 17. Veri İletimine Alternatif Var mı?

Son slaytta "Veri iletiminde alternatif bir seçenek olabilir mi?" sorusu ve "300GHz-400THz" ifadesi vardı (ekrandan, 03:00:00). Hoca slayttaki bilginin yanlış olduğunu, o kısmı kastetmediğini söyledi.

Asıl soru şuydu: guided, unguided, seri, paralel, senkron, asenkron gibi bütün bu teknikler olmadan daha hızlı veri gönderilebilir mi? Hoca bir örnek verdi: 90 GB'lık bir oyun dosyasını internetten indirmek saatler sürebilir. Bazı firmalar bu veriyi hızlı bir SSD'ye koyup motor kuryeyle gönderiyor, alıcı da bilgisayarına kopyalıyor. Veri bir yerden bir yere daha hızlı gitmiş olur. Ancak kuryenin yakıtının bitmesi, yolda kalması gibi çok farklı etkenler vardır. Hoca bunun gerçek anlamda bir veri iletim alternatifi olmadığını, ama böyle hizmetlerin de var olduğunu belirtti. Konular bu derste bitmedi, kaldığı yerden devam edilecek.

## Örnek Sorular

**1. (derste sözlü, 01:32:48)** DTE cihazlara örnek veriniz.

> **Çözüm (derste verilen):** DTE (Data Terminal Equipment), DCE'ye (modeme) bağlanıp veri aktarımı için kullanılan cihazlardır: bilgisayar, akıllı telefon, yazıcı, faks. DCE ise modemdir.

**2. (derste sözlü, 01:17:10)** 1000 karakterlik (her karakter 8 bit) bir blok HDLC ile senkron olarak gönderilecek. HDLC'de çerçevenin önüne ve arkasına eklenen kontrol bitlerinin toplamı 48'dir. Kaç bit gönderilir ve kontrol bitlerinin yükü nedir? Bunu asenkron 8-N-1 iletimle karşılaştırınız.

> **Çözüm (derste verilen):** $1000 \times 8 = 8000$ veri biti, $8000 + 48 = 8048$ toplam bit. Yük $48/8048 \approx \%0{,}6$. Asenkron 8-N-1'de her 8 veri bitine 2 bit eklendiği için 10 bitin 2'si, yani %20'si kontrol yüküdür.

**3. (derste sözlü, 02:27:23)** Bir CAT 5e kablosunun dört çiftinden gönderilen sinyaller 11 ms, 15 ms, 7 ms ve 17 ms'de ulaşıyor. En yavaş ve en hızlı çift arasındaki gecikme farkı nedir?

> **Çözüm (derste verilen):** $17 - 7 = 10$ ms. Hoca bu değere propagation delay dedi. Slaytta bu fark "skew" olarak geçiyor.

**4. (derste sözlü, 00:39:10)** Saniyede 3 MB'a ulaşan bir bağlantıda 1,5 GB'lık bir dosya yaklaşık ne kadar sürede gönderilir? Asenkron iletimin start/stop bitleri hesaba katılınca süre nasıl değişir?

> **Çözüm (derste verilen, ara adımlar eklendi):** $1500/3 = 500$ saniye, yaklaşık 8,3 dakika (hoca "9 dakika falan" dedi). Her 8 bit için 10 bit gittiğinde gönderilecek bit sayısı %25 artar: $500 \times 1{,}25 = 625$ saniye, yaklaşık 10,4 dakika. Hoca bunu yaklaşık "11-12 dakika" diye tahmin etti.

## Dersin Toparlaması

Bu derste dijital verinin fiziksel olarak nasıl taşındığı iki açıdan ele alındı. Önce iletim teknikleri işlendi: paralel iletim çok hatla tek clockta çok bit gönderir, ama maliyet ve mesafe sorunları yüzünden yerini seri iletime bırakmıştır. Seri iletimde asenkron yöntem basit ve ucuzdur, start/stop bitleri, byte'lar arasındaki boşluklar ve zaman kayması yüzünden yaklaşık %20 kayıpla ve düşük hızla çalışır. Senkron yöntem büyük blokları preamble/postamble ve sürekli dolaşan senkronizasyon dizileriyle gönderir. HDLC örneğinde yük %0,6'ya iner, hata kontrolü daha iyi, hız daha yüksektir. DTE ve DCE ayrımı da bu iletişimin uç cihazlarını tanımlar.

İkinci bölümde iletim ortamları incelendi. Kılavuzlu ortamlarda koaksiyel kablo, bükümlü çift (UTP, ScTP, STP) ve fiber optik kablo görüldü. Bükümlü çiftlerin kalitesi attenuation, NEXT, PSNEXT, FEXT, ELFEXT, PSELFEXT ve gecikme farkı gibi ölçütlerle değerlendirilir. Fiber optik kablo yüksek bant genişliği, elektromanyetik bağışıklık ve güvenlik sağlar ama bakımı ve bağlantısı hassastır. Kılavuzsuz ortamlarda radyo dalgaları, mikrodalgalar ve kızılötesi; yönlülük, duvardan geçebilme, lisans gereksinimi ve mesafe açısından karşılaştırıldı. Ortam karşılaştırmasının kalanı sonraki derse kaldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
