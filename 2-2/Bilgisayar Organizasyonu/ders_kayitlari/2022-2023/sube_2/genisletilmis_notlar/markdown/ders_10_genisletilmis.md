# Ders 10 Genişletilmiş Notu: Giriş-Çıkış Birimleri, Arayüz, Adres Çözümleme ve Veri Aktarım Yöntemleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Tek çevrimli bilgisayarın hatırlatılması
- 2. Mikro işlemci ve mikro denetleyici
- 3. Giriş-çıkış birimlerinin önemi
- 4. Klavye ve tarama mantığı
- 5. Sabit disk
- 6. Ekranlar: CRT ve LCD
- 7. Arayüz (interface) kavramı
- 8. Arayüzün iç yapısı
- 9. Adres çözümleme
- 10. CPU ile arayüz arasında aktarım: strobe ve el sıkışma
- 11. Paralel ve seri haberleşme
- 12. USB hub
- 13. Yoklama (polling) ile veri okuma
- 14. Kesmeye giriş
- Örnek Sorular

Ders, Mano ve Kime'nin *Logic and Computer Design Fundamentals* kitabındaki tek çevrimli bilgisayarın kısa bir tekrarıyla açılır. Ardından bu bilgisayarın dış dünyayla nasıl bağlandığı sorusuna geçilir: mikro işlemci ile mikro denetleyici farkı, klavye, sabit disk ve ekran gibi giriş-çıkış birimlerinin çalışması, CPU ile bu birimler arasındaki arayüz, arayüzün yazmaçları ve adres çözümleme anlatılır. Aradan sonra CPU ile arayüz arasındaki aktarım yöntemleri (strobe, el sıkışma), paralel ve seri haberleşme, yoklama ile veri okuma işlenir; kesme konusuna giriş yapılır ama konu bu derste tamamlanmaz. Anlatım ders slaytları (kitap şekilleri) üzerinde kalemle işaretleme, video gösterimi ve bir çizim tahtası üzerinde el çizimiyle yürür.

## 1. Tek çevrimli bilgisayarın hatırlatılması

Hoca önce kitabın içindekiler sırasını gösterir: kombinasyonel lojik devreler, yazmaçlar ve yazmaç aktarımları, bellek birimleri (RAM, ROM ve çeşitleri) ve son olarak "Computer Design Basics" bölümünde inşa edilen tek çevrimli (single cycle) bilgisayar. Bu bilgisayarın son hali Şekil 9-15'tir (ekrandan, 00:10:00).

Şemadaki yapı şöyledir:

- Kontrol kısmı: PC, komut belleği (Instruction memory), komut çözücü (Instruction decoder), dallanma denetimi (Branch Control; V, C, N, Z bayraklarını ve PL, JB, BC işaretlerini alır), Extend ve Zero fill blokları.
- Komut çözücünün çıkışları: DA, BA, AA, MB, FS, MD, RW, MW, PL, JB, BC kontrol işaretleri.
- Veri yolu kısmı: yazmaç dosyası (Register file; D, A, B adresleri), MUX B (yazmaç ya da sabit), fonksiyon birimi (Function unit; FS ile seçilir, V, C, N, Z bayraklarını üretir), veri belleği (Data memory; Address, Data in, Data out, MW) ve MUX D.

Bir assembly kodu verildiğinde assembler onu 16 bitlik bir komuta çevirir. Bu komutun alanları ayrılarak çözümleme devresine girer. Çözümleme devresinden çıkan kontrol işaretlerine göre ALU'nun hangi işlemi yapacağı ve hangi MUX'un hangi girişi seçeceği otomatik olarak belirlenir. Komutun türüne göre PC bir artırılır, ötelenir ya da ona başka bir değer atanır.

Hoca bu şemada gri ile gösterilen bölgenin (yazmaç dosyası, MUX B, fonksiyon birimi ve bunları bağlayan yollar, yani datapath) büyük ölçüde mikro işlemci dediğimiz şeye karşılık geldiğini söyler. Bu yapı tek başına çalışamaz: bir yerden veri okuması ve bir yere veri yazması gerekir. Bunun için şemada bir veri belleği vardır; bu bir RAM olabileceği gibi veri bir sabit diskten de okunabilir. Ayrıca bilgisayar kasasına bağlı başka donanımlar da vardır: fare ve klavye gibi giriş birimleri (input device), yazıcı, sabit disk, ekran gibi birimler. Şemadaki Address out ve Data out hatlarının bütün bu birimlerin girişine kadar uzandığı düşünülebilir. Dersin geri kalanı bu birimlerle haberleşmenin nasıl yapıldığını inceler.

## 2. Mikro işlemci ve mikro denetleyici

Hoca, mikro işlemci (microprocessor) ile mikro denetleyici (microcontroller) arasındaki farkı sorar ve kendisi açıklar.

**Mikro işlemci** içinde yalnız gri kısımla gösterilen veri yolu yapısı bulunur; tek başına çalışması mümkün değildir. Bir bilgisayarı açıp bakıldığında anakart üzerine monte edilmiş, soğutucusu olan ayrı bir işlemci görülür. Anakartın geri kalanı bellek gibi bilgisayarın ihtiyaç duyduğu diğer bileşenleri taşır. Mikro işlemciler çoğunlukla performans gerektiren işlerde (bilgisayarlar gibi) kullanılır.

**Mikro denetleyici** ise tek bir yonga altında yalnız bu gri yapıyı değil, belleği ve farklı giriş-çıkış birimlerini de içerir; hepsi küçük bir pakette toplanmıştır. Çok yüksek performans gerekmeyen gömülü sistemlerde kullanılır: örneğin bir robot süpürgenin içinde mikro işlemci değil mikro denetleyici vardır. Hoca son yıllarda mikro denetleyicilerin de oldukça iyi performansa ulaştığını ekler. Akıllı saat gibi bir üründe bir anakart koymak mümkün değildir; her şeyin küçük bir yongaya gömülmesi gerekir, bu yüzden mikro denetleyici kullanılır.

## 3. Giriş-çıkış birimlerinin önemi

Hoca giriş-çıkış birimlerinin önemini robot süpürge örneğiyle açıklar. Robot süpürge yolunu belirleyebilmek için mutlaka dışarıdan bilgiye ihtiyaç duyar. Örneğin lazer desenleri atıp yansıyan lazerin dönüş süresine bakarak çevresini tarar ve engellere olan mesafeyi anlar. Etrafına butonlar eklenebilir: bir yere çarptığında butona basılır ve robot çarptığını anlar. Robot ne kadar donatılırsa o kadar çok giriş birimi olur. Bunun gelişmiş hali sürücüsüz araçlardır; bunlarda kameradan lidara kadar elliye yakın sensör bulunur.

Bütün bunlar, giriş-çıkış birimlerini anlamanın ve onlarla iyi haberleşmenin neden gerektiğini gösterir: dışarıdan gelen bilginin içeriye doğru aktarılması gerekir. Hoca konuyu "bilgisayar" üzerinden anlatsa da aynı mantığın gömülü sistemlere ve bilgisayar biçiminde olmayan bütün akıllı cihazlara da uygulanabileceğini belirtir.

## 4. Klavye ve tarama mantığı

### 4.1 Klavyenin yapısı

Klavye bir giriş birimidir. Bir tuşa basıldığında karşı tarafa iki bilgi gitmelidir: bir tuşa **basıldığı** bilgisi ve **hangi** tuşa basıldığı bilgisi. Basıldı bilgisi bir durum bilgisidir; ALU'da işlem sonrası zero, carry ve overflow bayraklarının set olması gibi, burada da bir tuşa basılınca bir bit 1 olur.

Slayttaki şekilde (ekrandan, 00:20:00) klavyenin içindeki donanım görülür: bir mikro denetleyici (Microcontroller), bir dekoder (Decoder), bir çoklayıcı (Multiplexer) ve satır-sütun ızgarası şeklinde dizilmiş tuşlar. Mikro denetleyiciden dekodere 3 bit, MUX'a 4 bit gider. Klavyeden bir kablo çıkar ve bilgisayarın USB portuna girer.

- Dekodere 3 bit geldiği için $2^3 = 8$ satırdan biri seçilebilir.
- MUX'a 4 bit geldiği için $2^4 = 16$ sütundan biri çıkışa aktarılabilir.

> **Ders sonrası not:** Hoca anlatırken MUX'un "254 tane kaynaktan" birini seçebileceğini söyledi; 4 bitlik seçme ucu $2^4 = 16$ girişten birini seçer. Slayta da kırmızıyla $2^4$ yazılmıştır (ekrandan, 00:20:00).

### 4.2 Neden ayrı bir mikro denetleyici?

Hoca, bu işin neden CPU yerine klavyedeki ayrı bir mikro denetleyiciyle yapıldığını sorar. Cevabı kendisi verir: CPU'nun kendine göre pek çok işi vardır (aritmetik işlemler, koşturulan algoritmalar). Sürekli gidip "butona basıldı mı" diye tarama yapmasına gerek yoktur. Bu yüzden klavyeye bir mikro denetleyici konur; bu denetleyici CPU'dan bağımsız olarak sürekli tuşları kontrol eder.

### 4.3 Tarama algoritması

Tarama şöyle yürür:

1. Mikro denetleyici dekodere 000 verir. Dekoderin 0. çıkışı lojik 1 (devreye göre 5 V ya da 3,3 V), diğer çıkışları lojik 0 olur.
2. O satırdaki bir tuşa basılırsa satır ile sütun kısa devre olur ve 1 sinyali MUX'un ilgili girişine ulaşır. Basılmamışsa hiçbir sinyal iletilmez.
3. Dekoder 000'da sabit tutulurken MUX'a sırasıyla 0000, 0001, ... değerleri verilir. Her adımda MUX çıkışı mikro denetleyici tarafından okunur. 0 okunursa o tuşa basılmamıştır.
4. Bütün sütunlar bittikten sonra sonraki satıra geçilir.

Bir tuşa basılmış olsa bile tarama durdurulmaz, çünkü kullanıcı aynı anda birden fazla tuşa basıyor olabilir. Örneğin dekoder 000 iken MUX'un 15. girişinde 1 okunursa, mikro denetleyici kendi tablosundan "dekoder 000, MUX 15" konumunun hangi karaktere karşılık geldiğini bilir ve bu bilgiyi bilgisayara gönderebilir.

Tam bir tur tarama sonunda basılan tuşların bilgisi gönderilir, sonra yeni bir tura başlanır. Mikro denetleyici bu işi mikrosaniyeler mertebesinde yapar; insanın tuşa basma hızı buna yetişemez. Bu yüzden bir tuş basılı tutulduğunda her tarama sonunda bilgi yeniden gönderilir ve örneğin bir kelime işlemcide aynı harf art arda yazılır.

**Soru:** Klavyeler arasında tarama süresi farkı var mı, örneğin biri 1 ms'de, diğeri 0,1 ms'de tarama yapıyor gibi bir bilgi var mı? **Cevap:** Bu, alınan klavyenin özelliklerine bakılarak öğrenilebilir; genel bir standart yoktur. Mikro denetleyicinin saat frekansı ve tuş sayısı süreyi etkiler. Ama en kötü klavyede bile tarama, insanın tuşa basma hızından çok daha hızlıdır.

Satırı seçip sütunları sırayla kontrol etmeye **sürme** (drive) denir. Klavye hem mekanik (buton) hem elektronik (tarama devresi) bir sistemdir; giriş-çıkış birimleri her zaman yalnız elektronik ya da yalnız mekanik değildir, ikisinin karışımı olabilir.

## 5. Sabit disk

Anlatım SSD değil, manyetik disk üzerine kurulu sabit disk (hard disk) içindir. Hoca bir video üzerinden diskin içini gösterir (ekrandan, 00:30:00).

Sabit diskte bir manyetik disk ve ucu okuma/yazma noktasını gösteren bir kol (manyetik kafa) vardır. Veri yazılırken ya da okunurken kafa bir elektromanyetik alan uygular ve o noktadaki bilgiyi değiştirir. Disk dıştan içe doğru halkalara ayrılmıştır; halkalar da sektörlere bölünür. Kafa bu halkalar arasında gezinerek okuma ya da yazma yapar. Bu çizgiler çıplak gözle görülmez, ancak mikroskopla görülebilir.

> **Ders sonrası not:** Hoca sektörün başlangıç ve bitiş noktalarına "track" dendiğini söyledi; büyük olasılıkla kastedilen ayrımdır: diskteki eş merkezli halkaların her biri track, bir track'in açısal parçası sektördür.

Bu mekanik işi süren bir elektronik kart da vardır. Dışarıdan bakıldığında disk bir bellek birimi gibi görünür: adres bilgisi, okuma/yazma isteği ve (yazma için) veri gelir. Örneğin "5 numaralı adrese 10 değerini yaz" istendiğinde kart, kafayı 5 numaralı adresin konumuna götürür ve oraya elektromanyetik alan uygulatarak değeri yazar.

Sabit diskler elektromekanik oldukları için günümüzde daha az tercih edilir, ama kapasitelerine göre fiyatları çok uygundur; SSD ile her iş çözülebilse de bu yüzden hâlâ kullanılırlar.

## 6. Ekranlar: CRT ve LCD

Ekran hem giriş hem çıkış birimi olabilir: dokunmatik bir ekrana basıldığında bilgi gönderilir, ekran sürekli görüntü gösterdiği için de çıkış birimidir.

**CRT (katot ışınlı tüp) monitör:** Eski monitörlerin ve televizyonların arkaya doğru uzun olmasının sebebi en arkada bir elektron tabancası bulunmasıdır. Renkli ekranlarda üç temel renk (kırmızı, yeşil, mavi) birleştirilerek farklı renkler oluşturulur; bu üç renk görüntüleme teknolojisinde, kameralarda ve telefonlarda da kullanılır. Tabancadan fırlatılan elektronun ekranda ilgili yere düşmesi için yönlendirme plakaları kullanılır. Plakalar sırayla farklı enerjilendirilerek ekran tarama mantığıyla, piksel piksel taranır. Bu da yine ekranı "sürmek" (drive) olarak adlandırılır; bu işi yapan bir sürücü devre vardır.

**LCD monitör:** Günümüzde monitörler çoğunlukla LCD'dir; en büyük avantajları ince olmaları ve daha az güç tüketmeleridir. Arkada bir arka ışık (backlight) bulunur. Bu ışık dikey ve yatay polarizörlerden geçer; bunlara enerji verilerek ışığın dikey ve yatay bileşenleri ayarlanır ve böylece istenen renk istenen piksele basılır. Bu iş paralel olarak yapılır. Arka ışık kaynağı floresan ya da LED olabilir. "LED monitör" dediğimiz şey, arka ışığın daha kaliteli ve parlak olması için LED kullanılan LCD monitördür (ekrandan, 00:35:00).

## 7. Arayüz (interface) kavramı

### 7.1 Ortak hatlar ve arayüz

Klavye, ekran, yazıcı, disk gibi bütün birimler CPU'nun veri hattına (data bus), adres hattına (address bus) ve kontrol hattına bağlıdır; yani işlemci bunların her biriyle iletişim kurmak zorundadır. Slayttaki şemada (ekrandan, 00:40:00) CPU'nun bu üç hattına dört arayüz bağlıdır: klavye (giriş birimi), CRT ekran (çıkış birimi), yazıcı (çıkış birimi) ve manyetik disk (giriş ve çıkış birimi).

CPU bu birimlerle doğrudan değil, aradaki bir **arayüz** (interface) modülü üzerinden haberleşir. Arayüzün fiziksel karşılığı, örneğin klavye kablosunun anakartta bağlandığı yerdeki donanımdır. Klavyenin kendi mikro denetleyicisi bilgi hazır olduğunda bunu arayüze aktarır; arayüz de CPU'nun boş olduğu bir zamanda bilgiyi CPU'ya gönderir.

Arayüz olmasaydı bilgi klavyenin ya da yazıcının üzerinde kalırdı. CPU önemli bir algoritma koşturuyorsa çok acil bir durum olmadıkça klavye ya da yazıcıyla uğraşmak istemez. Bu arada yeni bilgiler gelir ama saklanacak yer olmadığı için sorun çıkar. Bu yüzden mutlaka bir arayüz vardır.

Hoca bir anakart görseli üzerinden işlemci yuvasını, RAM yuvalarını, PCI yuvalarını ve USB portlarını gösterir. USB portuna takılan bir cihazın bilgisi anakarttaki USB arayüz entegrelerine gider. Arayüz yazılım değil, donanımsal bir birimdir: bilgiler orada bekler ve gerektiğinde CPU'ya gönderilir.

**Soru:** Bu arayüz sayesinde kesme (interrupt) mekanizması mı düzenlenmiş oluyor? **Cevap:** Kesme kullanılabilir, yoklama (polling) ile de bilgi çekilebilir ya da DMA gibi bir yöntemle aktarılabilir. Arayüz bu konuda çeşitlilik sağlar; istenen yapı kurgulanabilir.

**Soru:** İşlemciyi yoran bir iş çalışırken klavyeden yazılan harfler ekrana hemen düşmüyor, işlemci boşa düşünce arka arkaya geliyor; bu bununla mı ilgili? **Cevap:** Evet, klavye için anlatılan durum budur. Kesme kullanılsa da benzer bir durum kesmenin önceliğine bağlı olarak ortaya çıkabilir.

Hoca slayttaki bir hatayı da düzeltir: klavye ile arayüzü arasındaki ok çift yönlü çizilmiştir, ama klavye bir giriş birimi olduğu için ok tek yönlü (klavyeden arayüze) olmalıdır. Arayüz bu bilgiyi veri hattına aktarır.

### 7.2 Birimlerin adreslenmesi

Bütün arayüzler adres hattını ve veri hattını paylaştığı için CPU'nun hangi birimle konuştuğunu belirtmesi gerekir. Bu yüzden her birimin (arayüzün) bir adresi vardır: örneğin X1, X2, X3, X4. CPU manyetik diskten bir şey okumak istiyorsa adres hattına diskin adresini (X4) çıkarır; ne yapılacağını (okuma mı yazma mı) kontrol hattından bildirir; yazacaksa veriyi veri hattına koyar. Adres hattında X4'ü gören bütün arayüzler "ben değilim" der, yalnız diskin arayüzü "bu benim" der ve işlemi yapar.

**Soru:** Bir cihaza iki klavye bağlanırsa ikisi aynı arayüze mi bağlanır, yoksa her birinin kendi arayüzü mü olur? **Cevap:** Arayüz yongası ikisini de idare eder; USB arayüz entegresi onlara farklı adresler verir.

## 8. Arayüzün iç yapısı

Slayttaki şekil (ekrandan, 00:45:00) bir arayüzün içini gösterir. Sol taraf CPU'ya, sağ taraf giriş-çıkış birimine bakar.

```text
CPU tarafı                                      Birim tarafı
Bidirectional data bus <-> Bus buffers <-> Internal bus <-> Port A register  <-> I/O data
Chip select   -> CS                         Internal bus <-> Port B register  <-> I/O data
Register select -> RS1, RS0                 Internal bus <-> Control register  -> Control lines
I/O read      -> RD   (Timing and control)  Internal bus <-> Status register  <-  Status lines
I/O write     -> WR
```

### 8.1 Port A ve Port B

Port kısmı arayüzün dış dünyaya veri sağlayan kısmıdır. Port A ve Port B birer yazmaçtır (örneğin 8 bitlik) ve **giriş ya da çıkış olarak programlanabilir**.

- Port A'nın 0'dan 7'ye kadar her ucuna bir LED bağlanırsa, LED'ler istenildiğinde yakılıp söndürülür; port **çıkış** olarak kullanılır.
- Port A'ya 8 buton bağlanırsa her butona basılıp basılmadığı bilgisi porta gelir; port **giriş** olarak tanımlanmalıdır.

LED örneğinde bit 7'den bit 0'a doğru "sönük, yanık, sönük, yanık, ..." deseni isteniyorsa yazılacak ikili değer $0101\,0101_2$, yani $55H$ olur (ekrandan, 00:45:00). Port A yazmacına 55H yazıldığında uçlara bağlı LED'ler birer atlayarak yanar.

> **Hocanın vurgusu:** Bunu yapmadan önce mutlaka portun bir çıkış donanımı olduğunu söylemek, yani portu yapılandırmak (konfigüre etmek) gerekir; bu kısım "çok kilit".

### 8.2 Kontrol yazmacı ve durum yazmacı

Portun nasıl kullanılacağı **kontrol yazmacına** (control register) en başta yazılır. Hoca basit bir örnek verir: kontrol yazmacının iki biti olsun; bit 0 Port A'nın, bit 1 Port B'nin giriş mi çıkış mı olacağını seçsin. Arayüzü ayağa kaldırmak için önce kontrol yazmacına uygun değer yazılır.

**Durum yazmacı** (status register) çoğunlukla birimin durumunu, örneğin klavyeye basılıp basılmadığını tutar; CPU'daki durum bayrakları gibi düşünülebilir. Bu bilgi öğrenilmek istendiğinde durum yazmacı okunur.

### 8.3 Seçim uçları

Arayüzü etkinleştirmek için **chip select** (CS) 1 yapılmalıdır. CS, arayüzün adresinden üretilir: CPU adres hattına örneğin X4 adresini çıkardığında, X4 ile ilişkili arayüzün CS'si 1 olur. Bunun için adres hattına bir **adres çözücü** devre bağlanır; çözücünün çıkışlarından biri CS ucuna gider. Çözücü, gelen adresin arayüzün adresiyle eşleşip eşleşmediğini kontrol eder, eşleşiyorsa arayüzü aktif hale getirir.

Okuma ya da yazma bilgisi kontrol hattından gelir. Bazı arayüzler bunu iki ayrı uçla (RD, WR) alır, bazıları tek bir R/W ucuyla alır: örneğin 0 verildiğinde yazma, 1 verildiğinde okuma.

Arayüz ayrıca iki yazmaç seçme ucu (RS1, RS0) alır. Bunlar da adres çözümleme tarafından, verilen adresin belirli bir kısmından elde edilir. Seçim tablosu (ekrandan, 00:50:00):

| CS | RS1 | RS0 | Seçilen yazmaç |
|----|-----|-----|----------------|
| 0 | x | x | Yok: veri hattı yüksek empedansta |
| 1 | 0 | 0 | Port A yazmacı |
| 1 | 0 | 1 | Port B yazmacı |
| 1 | 1 | 0 | Kontrol yazmacı |
| 1 | 1 | 1 | Durum yazmacı |

Örneğin durum yazmacını okumak için CS = 1, RS1 = 1, RS0 = 1 verilir ve okuma yapılacağı bildirilir; durum yazmacı iç hatta bağlanır ve bilgisi okunur. Kontrol yazmacı için RS1 RS0 = 10 verilir; kontrol yazmacı hem yazılabilir hem okunabilir.

### 8.4 Klavyeden okuma senaryosu

Klavyeden sürekli olarak bir tuşa basılıp basılmadığı ve basıldıysa hangi tuşa basıldığı öğrenilmek isteniyor olsun. CPU durum yazmacını okumak için CS, RS1, RS0'a 1, 1, 1 verir ve okuma yapacağını, yazma yapmayacağını belirtir. Basılmadıysa durum yazmacından 0 döner. Okur, 0; okur, 0. Bu sürekli kontrol etme işi yoklama (polling) mantığıdır; CPU bu sırada arayüzü kontrol eder.

Bilginin arayüze hemen gelmemesinin sebebi klavyedeki taramanın bir süre almasıdır (birkaç milisaniye de olsa). Tarama bitince bilgi gönderilir, arayüze ulaşır; arayüzde Port A'ya bağlıysa basılan tuşun bilgisi (büyük olasılıkla ASCII karşılığı) Port A'ya yazılır. Böylece CPU hangi tuşa basıldığını öğrenebilir.

## 9. Adres çözümleme

### 9.1 Adresin bölünmesi

Hoca basitlik için 8 bitlik bir işlemci mimarisi varsayar: veri hattı da adres hattı da 8 bittir (gerçekte adres hattı çoğunlukla daha geniştir). Önce arayüzün adresi belirlenir; örnekte bu adres $22H = 0010\,0010_2$ olsun. CPU adres hattına bu değeri yazar.

> **Hocanın vurgusu:** 8 bitlik adresin en düşük anlamlı 2 biti RS1 ve RS0'ı gösterir; geri kalan 6 bit chip select için kullanılır. Bu kısım "çok önemli bir kısım".

22H'de son iki bit 10'dur: RS1 = 1, RS0 = 0. CS de aktifse bu, kontrol yazmacıyla ilgili bir işlem demektir.

### 9.2 AND kapısıyla çözücü

Üst altı bit 001000'dır (A7…A2). CS'yi üretmek için:

- A7'nin tümleyeni,
- A6'nın tümleyeni,
- A5'in kendisi,
- A4'ün tümleyeni,
- A3'ün tümleyeni,
- A2'nin tümleyeni

bir AND kapısına verilir. Bu bir mintermdir:

$$CS = \overline{A_7}\,\overline{A_6}\,A_5\,\overline{A_4}\,\overline{A_3}\,\overline{A_2}$$

Adres doğru geldiğinde 0 olan bitlerin tümleyeni 1, A5 zaten 1 olduğundan bütün girişler 1 olur ve CS aktifleşir; yani "bu arayüzü seçtim, bu cihazla çalışmak istiyorum" anlamına gelir. A1 doğrudan RS1'e, A0 doğrudan RS0'a bağlanır. Hoca bu tasarımın çok basit olduğunu vurgular.

### 9.3 İki arayüzlü örnek

Bir öğrencinin isteği üzerine hoca çizim tahtasında bir örnek çözer (ekrandan, 01:00:00 – 01:05:00). Bir CPU, klavyeye bağlı Interface 1 ve (örneğin ekrana bağlı) Interface 2 vardır; ikisi de adres, veri ve kontrol hatlarını paylaşır. Adresler:

- Interface 1: $5CH = 0101\,1100_2$
- Interface 2: $7CH = 0111\,1100_2$

(Derste C'nin açılımı önce 1101 diye söylendi, sonra öğrencilerle birlikte 1100 olarak düzeltildi.) Hoca önce son iki biti RS olarak yorumlamaya başlar, sonra düzeltir: arayüzü seçecek olan adres soldaki 6 bittir; adres tanımındaki son iki bit önemli değildir.

CPU adres hattına 5F çıkarmış olsun. (Hoca önce 5E dedi, sonra "kafa karışıklığı olmasın, F olsun" diyerek 5F'ye çevirdi; tahtadaki etiket 5EH olarak kalmıştır.) $5FH = 0101\,1111_2$. Son iki bit 11 olduğu için durum yazmacı okunmak isteniyor; belki klavyeye basılıp basılmadığı sorgulanıyor. Üst 6 bit 010111 Interface 1'in adresiyle eşleşir, Interface 2'ninkiyle (011111) eşleşmez; öyleyse Interface 1'in CS'si seçilmelidir.

> **Ders sonrası not:** Tahtada kalan 5EH ($0101\,1110_2$) kullanılsaydı RS1 RS0 = 10 olur ve kontrol yazmacı seçilirdi; hocanın söylediği durum yazmacı yorumu 5FH içindir.

CS üretici devre bir AND kapısıyla (yukarıdaki gibi bitlerin kendileri ya da tümleyenleri verilerek) kurulabilir. Hoca kitaptaki örneği hatırlayarak bir dekoderle çözümü gösterir:

- Kullanılan dekoderin üç enable girişi (E3, E2, E1) ve A, B, C seçme girişleri vardır. Enable girişlerinin hepsine 1 verilmezse dekoder hiçbir çıkış üretmez.
- İki adresin üst 6 biti yan yana yazılır: 010111 ve 011111. A4, A3, A2 ikisinde de 111'dir. Bu üç bit enable girişlerine verilirse, iki adresten biri geldiğinde dekoder aktif olur; başka bir adreste pasif kalır.
- Seçme girişlerine A7, A6, A5 verilir (A7 → A, A6 → B, A5 → C); çıkış numarasını A7A6A5 değeri belirler.
- Interface 1 için A7A6A5 = 010 → dekoderin 2. çıkışı; Interface 2 için 011 → 3. çıkışı aktif olur.
- Dekoderin 2. çıkışı Interface 1'in CS'sine, 3. çıkışı Interface 2'nin CS'sine bağlanırsa ilgili arayüz otomatik olarak seçilir.

<!-- BELİRSİZ: Hoca seçme girişleri için "C en düşük anlamlı" dedi; ama verdiği çıkış numaraları (010 → 2, 011 → 3) A7'nin en anlamlı bit olduğu sırayla tutarlıdır. Dekoder giriş adlandırması tahtada okunmuyor. -->

Aradan sonra hoca özetler: adres, veri ve kontrol hatlarına bağlı pek çok arayüz olabilir; her biri bir giriş-çıkış birimiyle ilgilenir. Her birinin bir adresi vardır; adres söylendiğinde o adresteki arayüzün CS'si 1, diğerlerininki 0 olacak şekilde bir adres çözücü devre bulunur. CPU bu sayede onlarla iletişim kurar.

## 10. CPU ile arayüz arasında aktarım: strobe ve el sıkışma

### 10.1 İki ayrı haberleşme

Sistemde iki farklı haberleşme vardır:

- **Arayüz ile CPU arasında:** Klavye taramasını yapıp bilgiyi arayüze aktarır; bilgi arayüzün yazmaçlarında saklanır ve CPU istediğinde gidip çeker. Aynı şekilde CPU ekrana bir şey bastıracağında taramayı kendisi yapmaz; bilgiyi arayüze atar, CRT ekran belirli aralıklarla arayüzden çekip taramayı kendisi yapar.
- **Arayüz ile giriş-çıkış birimi arasında.**

CPU her zaman boşta olmadığı, çoğunlukla çalışıyor olduğu için CPU ile arayüz arasında farklı haberleşme stratejileri geliştirilmiştir; her birinin avantajları ve dezavantajları vardır.

Genel adlandırma: **kaynak birim** (source unit) veriyi üreten, **hedef birim** (destination unit) veriyi alan birimdir. Örneğin kaynak klavye, hedef arayüz ya da (arayüz yoksa) CPU olabilir.

### 10.2 Hedef başlatmalı strobe aktarımı

Slayttaki şekil (a) (ekrandan, 01:25:00): hedef birim bir **strobe** kontrol işareti (belirli uzunlukta dikdörtgen bir darbe) üretir. Kaynak birim strobe'un yükselen kenarını gördüğünde veriyi hemen veri hattına çıkarır ve hedefin almasını bekler. Strobe bittikten (düşen kenardan) belirli bir süre sonra kaynak veriyi hattan kaldırır. Yani yükselen kenar "bu veriyi almak istiyorum, veriyi hatta aç" demektir; düşen kenar "aldım, artık kapatabilirsin" demektir. Buna **destination-initiated transfer** denir.

Hoca sorunun ne olabileceğini sorar ve cevaplar: hedef "bu bilgiye erişmek istiyorum" der, ama kaynaktaki bilgi eski olabilir. Güzel olan, kaynağın işini bitirdikten sonra "yeni bilgi var, al" demesidir. Veri hazır mı değil mi bilinemez; bu bir dezavantajdır.

### 10.3 Kaynak başlatmalı strobe aktarımı

Şekil (b): kaynak (örneğin klavye) bir tarama turunu tamamlayınca hiçbir şey sormadan veriyi veri hattına çıkarır. Verinin hatta oturduğundan emin olduktan belirli bir süre sonra strobe üretir ve hedefin veriyi bu aralıkta almasını bekler. Burada hedefin hiçbir söz hakkı yoktur; kaynak, hedefin veriyi alıp almadığını bilemez. Bu da **source-initiated transfer**'in dezavantajıdır.

### 10.4 El sıkışma (handshaking)

Daha gelişmiş yöntemlerde iki taraf daha fazla kontrol işareti paylaşır, yani "kendi aralarında daha çok diyalog kurar"; böylece daha kontrollü bir yapı oluşur.

**Hedef başlatmalı el sıkışma:** Hedef (CPU) bir **request** (talep) işareti yükseltir: "veriyi istiyorum". Kaynak (klavye) yükselen kenarı görür görmez veriyi veri hattına çıkarır; bir süre sonra "veriyi çıktım" diye **reply** işaretini yükseltir. Hedef reply'ı alınca her şeyin yolunda olduğunu anlar, veriyi okur ve request'i düşürür. Request kesilince reply da bir süre sonra sonlanır. Böylece veri hattı üzerinden bir veri paylaşılmış olur. Karşılıklı bir diyalog olduğu için bu yönteme el sıkışma (handshaking) denir.

**Kaynak başlatmalı el sıkışma:** Kaynak verisi hazır olur olmaz veriyi veri hattına çıkarır, sonra "verim hazır" diyerek hedefi uyarır. Hedef "müsaitim, almaya başladım" işaretini gönderir; veri bu iki işaret arasında aktarılır (ekrandan, 01:30:00).

Bu yöntemlerin her biri farklı amaçlar için kullanılabilir.

## 11. Paralel ve seri haberleşme

### 11.1 Paralel haberleşme

Buraya kadarki aktarımların hepsi paraleldir. Veri hattında belki 8, belki 32 bit vardır; yani karşı tarafa 32 kablo bağlıdır. Veri hatta çıktığında 32 kablonun hepsi aynı anda güncellenir. Buna **paralel haberleşme** denir. CPU'dan arayüzlere veri hattı üzerinden aktarım da paraleldir.

### 11.2 Seri haberleşme

Haberleşme seri de yapılabilir. Klavye ile arayüz arasındaki haberleşme çoğunlukla seridir, çünkü klavye bilgisayara tek bir kabloyla bağlanır; USB arayüzü de seri bir arayüzdür. İki birim arasına 32 hat çekilirse veri paralel gider; aynı 32 bit tek kablodan gönderilirse seri haberleşme yapılmış olur.

Hoca 32 bitin tek kablodan nasıl gönderilebileceğini sorar ve açıklar. Karşılıklı haberleşme için iki kablo gerekir: biri gönderme (transmit, TX), diğeri alma (receive, RX) içindir (ekrandan, 01:35:00).

> **Hocanın vurgusu:** En başta iki tarafın belirli bilgileri paylaşıyor olması gerekir: hangi hızla haberleşileceği, başlangıç ve bitiş koşulları, bir pakette kaç bit gönderileceği. İki taraf da kullanılan seri haberleşme protokolünü bilmelidir.

### 11.3 Asenkron seri çerçeve

İki taraf 8 bitlik bir veri paketi gönderileceğini bilsin ve buna göre yapılandırılmış olsun. Hat boştayken lojik 1'dedir. Gönderici veri göndereceğini belirtmek için hattı 0'a çeker; bu **başlangıç biti**dir (start bit). Alıcı bunu görünce hazırlığını yapar. Ardından gönderici her biti teker teker, zaman bölmeli olarak, her biri bir zaman aralığında olmak üzere gönderir: önce en düşük anlamlı bit (LSB, bit 0), sonra bit 1, bit 2, … bit 7.

Slayttaki örnekte (ekrandan, 01:35:00) başlangıç bitinden sonra gelen karakter bitleri sırasıyla şöyledir:

| Bit | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
|-----|---|---|---|---|---|---|---|---|
| Değer | 1 | 1 | 0 | 0 | 0 | 1 | 0 | 1 |

Alıcı bunları ters çevirerek (en anlamlı bit solda) yazar: $1010\,0011_2$. Üst dört bit $1010_2 = 10 = A$, alt dört bit $0011_2 = 3$; sonuç $A3H$ olur.

Alıcı 8 biti aldıktan sonra **dur bitinin** (stop bit) gelmesini bekler; protokole göre iki ya da bir lojik 1 dur biti olarak konur. Bu kurallar bütününe **haberleşme protokolü** denir.

### 11.4 Senkron ve asenkron

Bu seri haberleşmede iki taraf ortak bir saat paylaşmadığı için haberleşme **asenkron**dur. Gönderici karşı tarafa saat işaretini de paylaşırsa haberleşme **senkron** olur; o zaman çok daha yüksek miktarda veri art arda, daha uzun paketlerle ve daha hızlı gönderilebilir.

> **Hocanın vurgusu:** Saat paylaşılmazsa, hata olmaması için veri küçük paketler halinde, daha temkinli gönderilmelidir. Senkron haberleşmede paketler daha uzun, asenkron haberleşmede daha kısadır. Hoca bunun altını özellikle çizdi.

### 11.5 Klavye denetleyicisi örneği

Slayttaki örnekte (ekrandan, 01:40:00) CPU ile "Keyboard controller and interface" arasında I/O write, I/O read, adres hattı, veri hattı ve kesme isteği (interrupt request) hatları vardır. Arayüzün içinde giriş, çıkış, kontrol ve durum yazmaçları ile bir mikro denetleyici bulunur; arayüzü de yönetecek bir şey olması gerektiği için arayüzlerde de mutlaka bir mikro denetleyici olur. Klavyede de bir mikro denetleyici vardır.

Klavye ile arayüz arasında dört hat vardır: güç (power), klavye saati (keyboard clock), klavye seri verisi (keyboard serial data) ve toprak (ground). Güç ve toprak çoğunlukla zaten bulunur. Saat hattı her zaman olmayabilir; burada var, öyleyse haberleşme senkrondur. Veri tek hattan aktarıldığı için seridir. Sonuç: klavye, arayüz tarafına bilgisini **senkron seri haberleşme** ile gönderir.

CPU ile arayüzler arasındaki haberleşme ise mutlaka asenkron olmak zorundadır, çünkü CPU'nun tek işi arayüzlerle haberleşmek değildir.

## 12. USB hub

Bilgisayarda bir ya da iki USB portu olsa da bir USB hub ile bunlar çoğullanabilir. Hoca bu yolla yaklaşık 128 USB cihazına kadar çıkılabildiğini, her cihaz için ayrı bir adres tanımlandığını söyler. Ancak çok yüksek hızlı cihazlar aynı anda kullanılmak isteniyorsa hub buna imkân vermeyebilir. Joystick, fare, mikrofon, hoparlör gibi görece basit cihazlarda sorun olmaz; ama örneğin iki yüksek hızlı kamera aynı hub'a bağlanırsa, ne kadar güç verilirse verilsin, veri çok yoğun geldiği için USB haberleşme hızının üstüne çıkılır ve veri aktarımı bir anda kesilebilir.

> **Ek bilgi (derste anlatılmadı):** USB'de bir host denetleyicisine 7 bitlik adres alanı nedeniyle büyük olasılıkla en fazla 127 cihaz (hub'lar dahil) bağlanabilir; hocanın "yaklaşık 128" ifadesi bu sınıra karşılık gelir.

## 13. Yoklama (polling) ile veri okuma

Arayüzün içinde bir veri yazmacı ve bir durum yazmacı olsun. Durum yazmacında bir bayrak (flag) biti vardır ve giriş-çıkış biriminde ilgili durumun (örneğin bir butona basılıp basılmadığının) bilgisini tutar. Slaytta arayüzde ayrıca "ready" ve "acknowledge" kısımlarının olduğu belirtilir.

CPU arayüzden klavye bilgisini çekmek istesin. Önce klavyenin bağlı olduğu arayüzün adresini (örneğin 50H) adres hattına çıkarır, okuma yapacağını bildirir ve durum yazmacını okur. Veri hattı üzerinden CPU'ya gelen değerin en düşük anlamlı bitine, yani bayrak bitine bakar. Bayrak 0 ise butona basılmamıştır ya da bilgi arayüzde henüz güncellenmemiştir.

Akış şeması (ekrandan, 01:45:00):

```text
     +--> Read status register
     |          |
     |    Check flag bit
     |          |
     +--(0)-- Flag
                | (1)
        Read data register
                |
       Transfer data to memory
                |
       Operation complete? --No--> (başa, Read status register)
                | Yes
         Continue program
```

Bayrak 1 olunca basıldığı bilindiği için veri yazmacı okunur; orada basılan tuşun ASCII karakteri vardır. Bu veri belleğe aktarılır; gerekiyorsa onunla ilgili bir işlem yapılır (örneğin belirli bir tuşa basıldıysa programı sonlandırmak). Klavyede basılan şeyler sürekli ekrana yazdırılacaksa işlem bitmez ve döngü sürekli döner.

Yoklama mantığında CPU sürekli "var mı? yok. var mı? yok." diye sorgular; sanki başka işi yokmuş gibi bu işle uğraşır. Bu yüzden algoritma verimli değildir. Hoca daha verimli bir yolun ne olabileceğini sorar ve dersin başında bir öğrencinin değindiği fikre döner: CPU'nun zaten yapması gereken pek çok iş vardır, sürekli yoklama onu yorar. Bunun yerine **kesme (interrupt) tabanlı** bir veri aktarımı düşünülebilir.

## 14. Kesmeye giriş

Hoca kesme yapılandırmasında CPU'nun nasıl çalıştığını kısaca anlatır. Kesmeler farklı kaynaklardan gelebilir; hangi kaynaktan gelirse gelsin CPU'nun girişine bir istek olarak ulaşır. CPU her komutu işledikten sonra komutun bitiminde bir işaret oluşur; ayrıca kesme izni (enable interrupt) biti 1 yapılmışsa CPU kesmeye girer. CPU "kesme için hazırım" işaretini (kabul) verir; istekler birden fazla kaynaktan gelebileceği için bunlardan en öncelikli olanın **kesme vektör adresi** CPU'ya gönderilir.

Slaytta öncelikli kesme yapısının şekli de görünür (ekrandan, 01:50:00): Device 0, Device 1, Device 2 PI/PO uçlarıyla zincir halinde bağlıdır, her biri CPU veri hattına kendi vektör adresini (VAD 0, VAD 1, VAD 2) koyabilir; kesme istekleri bir OR kapısında birleşerek CPU'ya gider, CPU'dan dönen kesme kabul (interrupt acknowledge) işareti ilk cihazın PI girişine bağlıdır. Bu yapı derste anlatılmadı; kesme konusu sonraki bir derse bırakıldı.

> **Ek bilgi (derste anlatılmadı):** Bu bağlantı biçimi "daisy chain" öncelik yapısıdır: kabul işareti zincirde sırayla ilerler, kesme isteyen ilk cihaz işareti durdurup kendi vektör adresini veri hattına koyar; böylece zincirde CPU'ya en yakın cihaz en yüksek önceliğe sahip olur.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:23:25): Mikro denetleyiciden dekodere 3 bit ve MUX'a 4 bit giden klavyede tüm tuşların bir kez taranması kaç adımda gerçekleşir?

> **Çözüm:** Dekoder $2^3 = 8$ satır, MUX $2^4 = 16$ sütun seçer. Her tuş ayrı ayrı kontrol edildiği için $8 \times 16 = 128$ MUX çıkışı okunmalıdır. Taramanın sonunda basılan tuşların bilgisi gönderilir; bu bir turdur. (Derste bir öğrenci "2 × 16" diye sordu, hoca doğrusunu 8 × 16 olarak verdi.)

**Soru 2** (ekrandan, 00:45:00): Port A'nın 8 ucuna birer LED bağlıdır. Bit 7'den bit 0'a doğru LED'ler "sönük, yanık, sönük, yanık, …" olacak şekilde yakılmak isteniyor. Port A yazmacına hangi değer yazılmalıdır?

> **Çözüm:** Sönük = 0, yanık = 1 ise bit 7…0 = 0101 0101 olur. Üst dört bit $0101_2 = 5$, alt dört bit $0101_2 = 5$; değer $55H$. Bu yazılmadan önce kontrol yazmacına Port A'nın çıkış olduğu yazılmalıdır.

**Soru 3** (derste sözlü, 00:55:38): 8 bitlik adres hattına bağlı bir arayüzün adresi 22H'dir. Chip select işaretini üreten adres çözücüyü tasarlayın; bu adresle hangi yazmaç seçilir?

> **Çözüm:** $22H = 0010\,0010_2$. A1 A0 = 10 → RS1 = 1, RS0 = 0 → kontrol yazmacı. Üst altı bit A7…A2 = 001000; $CS = \overline{A_7}\,\overline{A_6}\,A_5\,\overline{A_4}\,\overline{A_3}\,\overline{A_2}$ (altı girişli AND). A1 doğrudan RS1'e, A0 doğrudan RS0'a bağlanır.

**Soru 4** (ekrandan, 01:00:00 – 01:05:00): Bir CPU'ya adres, veri ve kontrol hatlarını paylaşan iki arayüz bağlıdır: Interface 1'in adresi 5CH, Interface 2'nin adresi 7CH'dir. (a) CPU adres hattına 5FH çıkarırsa hangi arayüzün hangi yazmacı seçilir? (b) Üç enable girişli bir 3'e 8 dekoderle iki arayüzün CS işaretlerini üreten çözücüyü tasarlayın.

> **Çözüm:** $5CH = 0101\,1100_2$, $7CH = 0111\,1100_2$; arayüz adresini üst altı bit belirler: Interface 1 → 010111, Interface 2 → 011111.
>
> (a) $5FH = 0101\,1111_2$. Üst altı bit 010111 → Interface 1. A1 A0 = 11 → durum yazmacı (örneğin klavyeye basılıp basılmadığı okunur).
>
> (b) İki adreste ortak olan A4 A3 A2 = 111 bitleri dekoderin üç enable girişine verilir; dekoder yalnız bu iki adresten biri geldiğinde aktif olur. Seçme girişlerine A7, A6, A5 verilir. Interface 1 için A7A6A5 = 010 → çıkış 2; Interface 2 için 011 → çıkış 3. Çıkış 2 Interface 1'in CS'sine, çıkış 3 Interface 2'nin CS'sine bağlanır.

**Soru 5** (derste sözlü, 01:22:52): Hedef başlatmalı strobe aktarımında sorun ne olabilir?

> **Çözüm:** Hedef veriyi istediğinde kaynaktaki verinin hazır ya da güncel olup olmadığını bilemez; kaynak eski bir veriyi hatta koyabilir. Kaynak başlatmalı strobe'da ise tersine kaynak, hedefin veriyi alıp almadığını bilemez. El sıkışma (request/reply) bu belirsizlikleri karşılıklı işaretleşmeyle giderir.

**Soru 6** (ekrandan, 01:35:00): Asenkron seri hatta başlangıç bitinden sonra sırasıyla 1, 1, 0, 0, 0, 1, 0, 1 bitleri geliyor (önce LSB). Gönderilen 8 bitlik değer onaltılık tabanda nedir?

> **Çözüm:** İlk gelen bit LSB olduğundan bitler ters çevrilir: bit 7…0 = 1010 0011. $1010_2 = A$, $0011_2 = 3$; değer $A3H$. Ardından bir ya da iki dur biti (lojik 1) gelir.

**Soru 7** (derste sözlü, 01:44:55): Yoklama (polling) ile klavyeden okuma algoritmasının daha verimli bir versiyonu nasıl olurdu?

> **Çözüm:** Yoklamada CPU durum yazmacını sürekli sorgular ve zamanını boşa harcar. Daha verimli yol kesme (interrupt) tabanlı aktarımdır: arayüz veri hazır olduğunda CPU'ya kesme isteği gönderir, CPU yalnız o zaman veriyi okur ve arada kendi işlerine devam eder.

## Dersin Toparlaması

Bu derste tek çevrimli bilgisayarın veri yolu kısmının mikro işlemciye karşılık geldiği hatırlatıldı ve bu yapının dış dünyayla nasıl bağlandığı incelendi. Mikro işlemci ile mikro denetleyici ayrıldı; klavyenin dekoder ve MUX ile satır-sütun tarama yaptığı, sabit diskin manyetik kafayla track ve sektörlere eriştiği, CRT ve LCD ekranların nasıl sürüldüğü anlatıldı. Bütün birimlerin CPU'nun veri, adres ve kontrol hatlarına donanımsal arayüzler üzerinden bağlandığı, arayüzün Port A, Port B, kontrol ve durum yazmaçlarından oluştuğu ve 8 bitlik adresin son iki bitinin yazmaç seçimine, kalan altı bitinin adres çözücü üzerinden chip select'e gittiği örneklerle gösterildi.

Aradan sonra CPU ile arayüz arasındaki aktarım yöntemleri (hedef ve kaynak başlatmalı strobe, el sıkışma), paralel ve seri haberleşme, asenkron seri çerçeve (başlangıç biti, LSB önce gelen karakter bitleri, dur biti) ve senkron-asenkron farkı işlendi. Yoklama ile okuma algoritmasının verimsizliği gösterilerek kesme tabanlı aktarıma giriş yapıldı; kesme yapısı ve öncelik konusu bir sonraki derse bırakıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
