# Ders 1 Genişletilmiş Notu: Sistem, Sinyal ve Analog-Sayısal Dönüşüm; Sayıların İkilik ve Kayan Noktalı Gösterimi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sistem Kavramı
- 2. Sistem Modeli ve Geri Besleme
- 3. Örnek: Arabalardaki Hız Sabitleme Sistemi
- 4. Enformasyon Sistemleri ve Enformasyon Teknolojisi
- 5. Dijital Sistem ve Analog-Sayısal Ayrımı
- 6. Sinyal Kavramı
- 7. Tipik Ölçüm Sistemi ve Dönüştürücüler
- 8. Analog ve Sayısal İşaretin Gösterimi
- 9. Analog-Sayısal Dönüşümün Adımları
- 10. Örnekleme
- 11. Nyquist Oranı
- 12. Nicemleme (Kuantalama)
- 13. Nicemleme Hatası
- 14. Örtüşme (Aliasing) ve Dönüşüm Zinciri
- 15. Sayı Sistemleri ve İşaretli Tam Sayılar
- 16. Kayan Noktalı Sayılar ve IEEE 754
- Örnek Sorular

## 1. Sistem Kavramı

Bir önceki derste veri, enformasyon ve bilgi kavramları konuşulmuştu. Bu derste sinyaller ve sistemler içeriğine sistemin tanımıyla girildi.

En genel tanımıyla sistem, tanımlanmış bir amacı gerçekleştiren, bir araya getirilmiş (entegre) öğeler topluluğudur. "Entegre" burada birleştirmek anlamındadır: sistem, kendi bileşenlerinin birleştirilmiş hâlidir. Bu bileşenler rastgele değil, birbirine düzenli biçimde bağlıdır ve hep birlikte o amaca hizmet eder. Hocanın basit örneği bir elektrik devresidir: girişe bir işaret verildiğinde çıkışta bir lamba yanması gerekiyorsa devrenin bağlantıları bu amaca göre tasarlanmıştır.

Sistem çok genel bir kavram olduğu için her mühendislik alanı onu kendi açısından tanımlar. Hoca, bir gıda mühendisinin "gıda karmaşık bir sistemdir" (food is a complex system) dediği bir sunumdan söz etti. Yazılım mühendisi için birlikte çalışan bilgisayar programları, elektrik mühendisi için bütünleşik devreler (integrated circuits) bir sistemdir.

Slaytta sistemin şu özellikleri sayıldı (ekrandan, 00:10:00):

- Parçalar ya da bileşenler düzenli bir şekilde birbirine bağlıdır.
- Parçalar sistemin içinde olmaktan etkilenir (sistemden çıkınca değişirler).
- Bu topluluk bir iş yapar.
- Topluluk, biri tarafından özel ilgi konusu olarak tanımlanmıştır.

Aynı slaytta, hangi türde olursa olsun kaynakların ele alınmasını, işlenmesini ya da manipülasyonunu (handling, processing, manipulation) içeren her düzenlemenin bir sistem olarak gösterilebileceği yazıyordu.

Hoca, sistemle ilgili yüzlerce farklı tanım bulunabileceğini, hangisi daha anlaşılır geliyorsa onun kullanılabileceğini söyledi. Kendi tercih ettiği tanım şuydu: sistem, belirli bir amacı ya da hedefi gerçekleştirmek için çoklu bileşenlerin birlikte çalışmasıdır.

Sistemler çok büyük ya da çok küçük olabilir. Hava trafik kontrol sistemi ve telefonlarımızın bağlı olduğu telekomünikasyon ağları (istasyonlar, telefonlar, merkezle iletişim, yazılımsal ağ donanımları) karmaşık sistemlere örnektir. Hesap makinesi ya da alarm saati gibi küçük cihazlar da sistem sayılır. Bu küçük ve akıllı cihazların tasarımı gömülü sistemler (embedded systems) konusunun içindedir.

## 2. Sistem Modeli ve Geri Besleme

Sistemler en temelde girişleri (input) ve çıkışları (output) olan, girişleri istenen çıkışlara dönüştüren işlemlere (process) sahip yapılardır. Ana öğeleri ve aralarındaki ilişkiyi görselleştirmek için sistemler bir model üzerinde gösterilir (ekrandan, 00:15:00). Slayttaki maddeler şunlardı:

- Sistemlerin girişleri, işlemleri ve çıkışları vardır.
- Geri besleme (feedback, doğrudan ya da dolaylı) varsa bu bileşen de sistemin çalışması için önemlidir.
- Bunları açıklamak için sistemler genellikle bir modelle anlatılır.
- Model, ana öğeleri ve ilişkilerini göstermeye yardım eder.

Hocanın slayta çizdiği model şöyleydi:

```text
            +---------+
  Input --> | Process | --> Output
     ^      +---------+       |
     |                        |
     +------- geri besleme ---+
  (tamamı: sistem)
```

Bir ya da birden fazla giriş, bir ya da birden fazla çıkış olabilir. Girişleri çıkışlara dönüştüren işlemler ortadaki "process" kutusundadır ve bütününe sistem denir.

Geri besleme özellikle kontrol sistemlerinin parçasıdır. Çıkışın gerçekten istendiği gibi olup olmadığını anlamak için çıkıştan alınan bilgi girişe verilir. Böylece işlem bir sonraki çalışmasında bu bilgiyi de dikkate alır. Hoca bunu arabadaki hız sabitleme sistemiyle somutlaştırdı: araç 100 km/sa'e sabitlendiğinde o an gerçekten 100 ile gitmiyor olabilir; çıkıştan alınan geri besleme bu akışın kontrol edilmesini sağlar.

## 3. Örnek: Arabalardaki Hız Sabitleme Sistemi

Slaytta bu örnek için şu bilgiler vardı (ekrandan, 00:20:00):

- Giriş işareti: referans hız, rüzgar ve yokuş olma durumu.
- Çıkış işareti: arabanın hızı.

Blok şemanın yapısı şöyledir (kaynak: *Signals and Systems for Dummies*):

```text
Kullanıcı arayüzü          Referans                   Rüzgar  Tepe
(aç/kapa, hız ayarla,  <-> hız --> (+) --Hata--> Kontrolör --Gaz--> Araç (plant) --+--> Hız
 artır/azalt)                       ^ (-)                                          |
                                    |                                              |
                                    +------------ Hız sensörü <--------------------+
           [gri alan: sistem (elektriksel ve mekanik sinyaller ve sistemler)]
```

Sürücü kendi konsolundan bir referans hız tanımlar ve araç motoru sürekli kontrol ederek bu hızda kalmaya çalışır. Gri arka planlı bölge sistemin kendisidir. Girişlerden biri kullanıcının arayüz üzerinden verdiği referans hızdır. Diğer girişler aracın istenen hıza ulaşmasını zorlaştıran dış etkilerdir: araç bir tepeye çıkıyorsa motor çok daha fazla zorlanır; rüzgar arkadan eserse hız istenen değerin üstüne çıkabilir, önden eserse gitmeyi zorlaştırır. Dolayısıyla girişler referans hız, rüzgar hızı ve tepe olma durumu, çıkış ise tekerlekteki hızdır.

Geri besleme tekerleğe takılan bir hız sensörüyle alınır. Hocanın sayısal anlatımı şöyleydi:

- Referans hız 100 km/sa, tekerleğin o anki hızı 50 km/sa olsun. Geri beslenen 50 referanstan çıkarılır, hata $100 - 50 = 50$ olur.
- Kontrolör bu hatayı ve dış etkileri gözeterek motora daha hızlı dönmesi için işaret gönderir. Hız 70'e çıksın.
- Bu kez hata $100 - 70 = 30$ olur ve kontrolör daha az gaz verir.
- Hız referansı aşarsa hata negatif olur ve kontrolör ters yönde etki üretir.

Özetle bu sistemde üç giriş, bir çıkış, bu işi yapan bir işlem ve çıkıştan alınan bir geri besleme vardır. Hoca bunun, hâlihazırda çalışan bir sistemin "sinyaller ve sistemler" bakış açısıyla yorumlanması olduğunu belirtti.

## 4. Enformasyon Sistemleri ve Enformasyon Teknolojisi

### 4.1 Enformasyon sistemi

Birçok yerde "bilgi sistemi" olarak geçse de önceki derste information ile knowledge ayrıldığı ve knowledge'a "bilgi" dendiği için derste "information" karşılığı olarak "enformasyon" kullanılır.

Slayttaki tanıma göre enformasyon sistemleri, organizasyonların enformasyonlarını şu yollarla ele almasıdır (ekrandan, 00:25:00):

- depolama (store),
- taşıma (move),
- düzenleme (organize),
- işleme (process).

Hoca bu tanım üzerinden öğrencilere üç örnek sordu (cevaplar aşağıda, Örnek Sorular bölümünde de var):

- **Telefonla haberleşme:** Enformasyon sistemidir. Konuşulan ses işaretini karşı tarafa iletir, yani enformasyonu taşır.
- **Bilgisayar:** Enformasyon sistemidir. Veriyi depolar, başka birine gönderir (taşır), düzenler ve işler; tanımın her parçasını karşılar.
- **Fotokopi makinesi:** Bir sistemdir, çünkü girişine kâğıt verilince çıkışında kopyasını üretir. Ancak burada dijital bir enformasyon işleme ya da telefonda olduğu gibi enformasyonu bir yere aktarma yoktur. Bu yüzden enformasyon sistemi sayılmaz. Enformasyon sistemi denince bilgisayar, işlemci, mikrodenetleyici içindeki dijital süreçler akla gelmelidir.

### 4.2 Enformasyon teknolojisi (IT)

Şirketlerdeki "IT departmanı" ifadesindeki IT, Information Technology'nin kısaltmasıdır ve enformasyon sistemleriyle ilgili teknolojileri kapsar. Bunun bileşenleri:

- **Donanım (hardware):** fiziksel bilgisayar, ağ (network) donanımı.
- **Yazılım (software):** veriyi ve enformasyonu işleyip daha değerli hâle getiren programlar.
- **İnsanlar (people):** donanımı ve yazılımı tasarlayan, yazılım geliştirici, sistem analisti gibi unvanlara sahip uzmanlar.
- **Veri (data):** veri olmadan enformasyondan söz edilemez. Önceki derste anlatılan sıra: önce veri, sonra enformasyon, en son bilgi.

IT, her türlü elektronik veriyi ve enformasyonu işlemek, sorgulamak, üretmek ve iletmek için bilgisayarları ya da bilgi işleyen yapıları kullanmak anlamına gelir. "Her türlü elektronik veri" sesten görüntüye kadar elektronik ortamdaki bütün verileri kapsar.

## 5. Dijital Sistem ve Analog-Sayısal Ayrımı

### 5.1 Analog fotoğraf makinesi örneği

Hoca dijital sisteme geçmeden önce analog sistemlere örnek olarak eski fotoğraf makinesini anlattı. Makinenin bir merceği vardır ve belirli bir alanı görür. Merceğin arkasında, içeri giren ışıkla etkileşip ışık miktarı kadar "yanan" analog bir film bulunur. Filmin önünde bir perde (shutter) vardır. Deklanşöre basılınca perde kalkar, belirli bir süre sonra iner; bu sürede giren ışık filmde iz bırakır. Ardından film bir fotoğrafçıda banyo edilip resim olarak basılır. Bu süreçte her şey mekanik ve kimyasaldır, hiçbir dijital adım yoktur. Yeni fotoğraf makinelerinde ve telefonlarda film yerine bir sensör vardır; sensör doğrudan dijital çıkış verir ve fotoğraf anında dijital ortamda paylaşılabilir.

### 5.2 Dijital sistemin tanımı

Slayttaki tanım (ekrandan, 00:35:00 ve 00:40:00): dijital sistem, ayrık bir enformasyon kümesini (girişler) ve ayrık iç enformasyonu (sistem durumu, system state) alıp ayrık bir enformasyon kümesi (çıkışlar) üretir. Slayttaki blok şema:

```text
Ayrık girişler --> [ Ayrık Enformasyon İşleme Sistemi ] --> Ayrık çıkışlar
                          |            ^
                          v            |
                       [   Sistem Durumu   ]
```

Tanımdaki en önemli kelime "ayrık"tır (discrete). Hoca bunun ne demek olduğunu sordu ve cevap gelmeyince bir ses kaydı örneğiyle açıkladı.

### 5.3 Ses kaydı örneği: analogdan sayısala

Hocanın konuşması bir mikrofonla bir saniye (1000 ms) boyunca kaydedilsin; bu sürede örneğin "a" harfi söylensin. Ekrana çizilen $s(t)$ eğrisi $0$–$1000$ ms aralığında sürekli değişen bir işarettir (ekrandan, 00:35:00). Bu veri bilgisayara nasıl taşınır?

Doğadaki işaretlerin neredeyse hepsi analogdur; sayısal işaret çok azdır. Konuşurken yayılan titreşimler sürekli bir fonksiyondur. Sürekli olmak zamanın her anında tanımlı olmak demektir. Ayrıca genlik sonsuz sayıda değer alabilir.

> **Hocanın vurgusu:** Analog işaretin en önemli özelliği hem zaman ekseninde hem genlik ekseninde sürekli olmasıdır.

Örneğin 100. milisaniyedeki değere bakıldığında $1{,}73\ldots$ diye uzayıp giden sonsuz basamaklı bir sayı çıkar. Sonsuz basamaklı bir değeri bilgisayara taşımak mümkün değildir. Bu yüzden iki adım gerekir:

1. **Zamanda ayrıklaştırma (örnekleme):** Belirli aralıklarla, örneğin 5 ms'de bir gidip değer alınır. Yeni işarete farklı bir ad verilir, çünkü artık aynı işaret değildir. Bu işaret yalnız 5, 10, 15 ms gibi anlarda tanımlıdır.
2. **Genlikte ayrıklaştırma (nicemleme):** Hoca "örnekledikten sonra genlikte sürekli miyiz, ayrık mıyız?" diye sordu. Cevap: hâlâ süreklidir, çünkü örnekleme yalnız o andaki değeri olduğu gibi alır. Bu yüzden genlik ekseni de belirli seviyelere (örneğin 4 seviye) bölünür ve her örnek en yakın seviyeye çekilir.

İki adım sonunda işaret hem zamanda hem genlikte ayrık olur: yalnız belirli anlarda tanımlıdır ve yalnız belirli seviyeleri alır. Bu dijital (sayısal) işarettir ve tanımdaki "ayrık enformasyon" budur.

### 5.4 Dijital sistem örnekleri

Dijital bir sistemin girişi de çıkışı da sayısaldır. Hocanın örneği: telefonda çekilen bir fotoğrafa bir sosyal medya uygulamasında renkleri maviye kaydıran bir filtre uygulamak. Giriş de çıkış da telefondaki sayısal görüntülerdir.

Dijital bilgisayar da bir dijital sistemdir. İçinde bir merkezî işlem birimi (CPU) vardır; CPU'nun içindeki kontrol birimi ve veri yolu (datapath) birlikte çalışarak bellekten bilgi okur ve belleğe yazar. Bellek RAM olabileceği gibi sabit disk ya da SSD gibi depolama aygıtları da olabilir. Girişler klavye, fare, modem, mikrofon gibi kullanıcıdan bilgi alan bütün arayüzlerdir; çıkışlar hoparlör, LCD ekran gibi aygıtlardır. Örneğin mikrofonla alınan ses bilgisayarda kaydedilip hoparlörden dinlenebilir; bir video izlerken basılan bir kısayol tuşu programı kapatır ve sonucu ekranda görülür. Bu yapı mikroişlemciler konusunda ayrıntılı görülür.

## 6. Sinyal Kavramı

Slayttaki tanım: sinyal, fiziksel bir büyüklükle temsil edilen bir enformasyon değişkenidir (ekrandan, 00:45:00). Hocanın beğendiği diğer tanım: sinyaller, fiziksel bir büyüklük hakkında bilgi taşıyan matematiksel fonksiyonlardır.

Hocanın slayta çizdiği örnekler:

- **Ses işareti $s(t)$:** zamana göre değişir. Ses titreşimleri bir elektriksel işarete dönüştürülür.
- **Görüntü işareti:** konuma göre değişir. Hoca bir haritayı örnek verdi: görüntünün bir köşesi bir şehri, başka bir yeri başka bir bölgeyi gösterir; koordinat verildiğinde o noktada ne olduğu görülebilir.
- **Oda sıcaklığı $k(t)$:** sıcaklığın zamana göre değişimi de bir işarettir (örneğin 20–30 derece arasında değişen bir eğri).

Sinyal yalnız ses ve görüntüden oluşmaz; çok farklı bilgiler taşıyabilir.

Dijital sistemlerde işaretler ayrık değerler alır. Bu değerler sonunda bilgisayarda işleneceği için iki seviyeli, yani ikili (binary) değerlerdir. İkili denince akla 0 ve 1 gelir ama aynı şey false/true ya da low/high diye de adlandırılabilir.

## 7. Tipik Ölçüm Sistemi ve Dönüştürücüler

### 7.1 Ölçüm zinciri

Bir şeyi ölçüp ondan bilgi elde eden tipik bir sistem slaytta şöyle gösterildi (ekrandan, 00:50:00):

```text
Fizyolojik ya da dış enerji --> Dönüştürücü (transducer) --> Yükseltici/Algılayıcı --> Analog işaret işleme
      --> [ Bilgisayar: ADC --> İşaret saklama/tamponlama --> İşaret işleme --> Ekran ] -->
```

Başta ölçülmesi gereken fiziksel bir enerji biçimi vardır; bu ses ya da görüntü olmak zorunda değildir, basınç ya da sıcaklık da olabilir. Zincirdeki her kutu kendi başına bir sistemdir; tipik ölçüm sistemi bu sistemlerin art arda bağlanmasıyla oluşur.

### 7.2 Dönüştürücüler: sensörler ve aktüatörler

Dönüştürücü (transducer), bir enerji biçimini başka bir biçime çeviren cihazdır. İşaret işleme uygulamalarında bu enerji dönüşümü bir enformasyon aktarımı olarak düşünülür. Dönüştürücü genel addır ve iki grubu vardır:

- **Sensörler (giriş dönüştürücüleri):** elektriksel olmayan bir enerjiyi elektriksel işarete çevirir. Derste öğrencilerden jeneratör ve mikrofon örnekleri geldi; mikrofon ses titreşimlerini elektriksel işarete dönüştürür.
- **Aktüatörler (çıkış dönüştürücüleri):** elektriksel işareti elektriksel olmayan bir enerjiye çevirir. Örnek: hoparlör. Mikrofonla elektriğe çevrilen ses, hoparlörle yeniden duyulabilir ses olur.

### 7.3 Radyo alıcısı örneği

Hoca zinciri bir radyo yayınını almak üzerinden anlattı:

- Odaya bir radyo alıcısı konur; bu, işareti toplayan dönüştürücü ya da sensördür.
- Yayın yapan yerden çok uzakta olunabileceği için işaret zayıflamıştır; bir yükselticiyle (amplifier) güçlendirilir.
- Yükseltilen işaretteki bozukluklar, örneğin gürültü, analog işaret işlemeyle süzülür. Analog ortamda bunun için üç temel bileşen vardır: direnç, bobin ve kondansatör. Analog işaret işleme bu üç elemanla sınırlı kaldığı için oldukça kısıtlıdır; bilgisayarda ise her türlü algoritma kullanılabilir.
- Ardından işaret bilgisayara (ya da mikroişlemci, mikrodenetleyici gibi başka bir bilgi işleme sistemine) girer. Analog işaret, analog-sayısal dönüştürücü (ADC) ile sayısala çevrilir. ADC telefonlarda, çoğu cihazda ve hazır geliştirme kartlarında bulunur.
- Sayısal işaret depolanabilir ve işlenerek değerli hâle getirilebilir.

İşaret işlemenin kapsamı çok geniştir: ses kaydında genlik ya da ton değiştirilebilir, stüdyo kaydı farklı boyutlara taşınabilir, kamera görüntüsünde yüz tespiti yapılabilir, EEG verisinden bilgi çıkarılabilir. Yapay zeka da artık bu kısmın içindedir: bilgisayar, insanın doğrudan bakarak anlayamadığı veriyi işleyip yararlı hâle getirir. Sonuç kullanıcıya bir ekranla ya da örneğin sesli bir uyarıyla gösterilir.

Analog işaret sürekli bir değişkene bağlıdır ve sonsuz çözünürlüğe sahiptir; değerleri küsuratlı da olabilir. Analogdan sayısala dönüşümde enformasyonun bir kısmı kaybolur: bilginin bir kısmı kurtarılır, kalan kısmı gider. Bu kayıplar genellikle nicemleme hatası olarak bilinir (bkz. Bölüm 13).

## 8. Analog ve Sayısal İşaretin Gösterimi

ADC'ler genellikle bir saat (clock) işaretiyle çalışır. Saat işareti bir kare dalgadır. Dönüştürücü kare dalganın her yükselen kenarında ölçüm alır ve bir sonraki yükselen kenara kadar bu ölçümü tutar: örnekler ve tutar. Slaytta sürekli bir işaret, onu ölçen bir saat ve her saat vuruşunda tutulan basamaklı işaret alt alta gösterildi (ekrandan, 01:05:00). Örneklemenin sıklığı saat işaretinin, yani kare dalganın frekansına bağlıdır; kare dalga daha geniş olsaydı daha seyrek örnek alınırdı.

> **Hocanın vurgusu:** Bu dersin geri kalanında şu iki gösterim kullanılacak, bu çok önemli.

- **Sürekli (analog) işaret:** matematikteki fonksiyon gibi yazılır: $x(t)$. Örnekler: $e^t$, $t^2$, $\sin t$. Bunlar sürekli bir değişkene (zamana) göre değişir.
- **Ayrık (sayısal, digital) işaret:** $x[n]$ biçiminde yazılır. Yuvarlak parantez yerine köşeli parantez kullanılır ve işaret zamana göre değil örnek numarasına göre değişir. Örneğin $x[3]$ işaretin üçüncü örneğidir.

**Soru:** İşaretin sürekli olup olmadığını seviyelerine bakarak anlayabilir miyiz? **Cevap:** Evet. Sürekli işaret zamanda ve genlikte aralıksız değişir. Slayttaki ayrık işaret ise yalnız belirli seviyeleri (sıfır dahil dokuz farklı seviye) alır ve yalnız 1, 2, 3, 4, 5 gibi ayrık anlarda tanımlıdır.

## 9. Analog-Sayısal Dönüşümün Adımları

Slayttaki bilgi (ekrandan, 01:10:00): ADC bir analog işareti sayısallaştırmak için dört adımdan oluşur:

1. Filtreleme (filtering)
2. Örnekleme (sampling)
3. Nicemleme (quantization)
4. İkili kodlama (binary encoding)

Örneklemeden önce işaret, en yüksek frekansını sınırlamak için filtrelenir, çünkü en yüksek frekans örnekleme oranını etkiler. Filtreleme işareti bozmamalı, yani işaretin şeklini etkileyen yüksek frekans bileşenlerini atmalıdır. Filtreleme ayrıca çeşitli gürültü etkilerini gidermek için de kullanılır. ADC kuramında filtreleme adımı kitaplarda her zaman geçmeyebilir; kesin geçen adımlar örnekleme, nicemleme ve kodlamadır.

> **Hocanın vurgusu:** Analog-sayısal dönüşümün nasıl yapıldığı her zaman şöyle akılda tutulmalı: örnekle, kuantala, kodla. Başında filtreleme olabilir de olmayabilir de.

### 9.1 PCM kodlayıcı şeması

Slayttaki şema (ekrandan, 01:15:00) analogdan sayısala dönüşümü görselleştirir. Hoca şemadaki PCM kısmıyla ilgilenmediklerini, önemli olanın dönüşümün adımları olduğunu söyledi:

```text
Analog işaret --> [Örnekleme] --> [Nicemleme] --> [Kodlama] --> 11...1100 (sayısal veri)
                       |               |
                  PAM işareti     Nicemlenmiş işaret
```

- **Örnekleme:** Analog işaret eşit zaman aralıklarıyla örneklenir. Örnekleme periyodu $T_s$ ise örnekler $T_s, 2T_s, 3T_s, \dots$ anlarında alınır. Zamanda sürekli işaret, yalnız bu anlarda tanımlı bir işarete dönüşür.
- **Hocanın sorusu:** Örneklenmiş işaret genlikte sonsuz değer mi alır, ayrık değer mi? Cevap: sonsuz değer alır; bir örneğin değerine bakılırsa $1{,}7587\ldots$ gibi sonsuz basamaklı sayılar görülür. İşaretin iki ekseni vardır: yatay zaman, dikey genlik. Zaman ekseni ayrıklaştırıldı; genlik ekseni de ayrıklaştırılmalıdır.
- **Nicemleme:** Türkçesi nicemlemedir, kuantalama da denir. Değerler belirli bir seviye sayısına göre en yakın seviyeye çekilir. Slayttaki örnekte aralık 8 eşit seviyeye bölünmüştür; ilk örnek 2. seviyeye, bir sonraki 4. seviyeye, bir başkası 6. seviyeye, sonuncusu 0. seviyeye düşmüştür.
- **Kodlama:** Onluk tabandaki seviye numaraları ikilik tabana çevrilir. İlk sembolün değeri 2'dir ve ikilik karşılığı $10$'dur. 8 seviye için her değere 3 bit kullanılırsa 2 → $010$, 4 → $100$, 6 → $110$ olur. Bunlar art arda $010\,100\,110$ diye gönderilir; alıcı her değerin 3 bitle ifade edildiğini bildiği için işareti geri elde edebilir.

## 10. Örnekleme

### 10.1 Eşit aralıklı örnekleme ve örnekle-tut devresi

Örneklemede en önemli şey eşit zaman aralıklarıyla yapılmasıdır. Bir konuşmacının ne zaman susup ne zaman devam edeceği önceden bilinmez; bu yüzden örnekleme düzenli aralıklarla yapılmalıdır.

Örnekleme çoğunlukla örnekle-tut devreleriyle (sample and hold circuits) yapılır. Devre şöyledir:

```text
x(t) ---o/ o---+------> x_ö(t)  (örneklenmiş işaret)
       anahtar |
              === kondansatör
               |
              GND
```

Anahtar $t = nT_s$ anlarında ($n$ tam sayı) kapanır. Kapandığı anda o anki değer kondansatörü şarj eder ve örneklenen değer kondansatörde tutulmuş olur. Hocanın deyişiyle örnekleme işlemini gerçekleştirmek bu kadar basittir. Ancak örnekleme her zaman bir bilgi kaybı da getirir.

### 10.2 Örnekleme periyodu ve frekansı

Slayttaki bilgi (ekrandan, 01:20:00):

- Analog işaret her $T_s$ saniyede bir örneklenir.
- $T_s$ örnekleme aralığı (örnekleme periyodu) olarak adlandırılır.
- $f_s = 1/T_s$ örnekleme oranı ya da örnekleme frekansıdır.

$$f_s = \frac{1}{T_s}$$

Örnek: örnekleme periyodu $T_s = 1$ ms ise, yani her milisaniyede bir örnek alınıyorsa $f_s = 1/(10^{-3}\ \text{s}) = 1000$ Hz $= 1$ kHz olur.

### 10.3 Üç örnekleme yöntemi

- **İdeal örnekleme:** Her $T_s$ anında değer anlık olarak alınır. Pratikte gerçekleştirilemez, çünkü kondansatörü şarj etmek belirli bir süre ister. Çoğunlukla elle yapılan analizlerde ve ispatlarda kullanılır.
- **Doğal örnekleme (natural sampling):** Anahtar $t = T_s$ anında kapanır ve belirli bir süre sonra, örneğin $T_s + 2$ ms'de açılır. Bu süre boyunca kondansatör işaretin eğrisi altında kalan kadar şarj olur.
- **Düz tepeli örnekleme (flat-top sampling, sample and hold):** Aynı devrede anahtar yalnız çok kısa bir süre kapanıp açılır ve o noktadaki değer tutulur.

Pratikte son iki yöntem kullanılır; en çok düz tepeli örnekleme tercih edilir.

### 10.4 Ne kadar sık örneklenmeli?

Hoca öğrencilere iki soru sordu:

- **Çok sık örneklersek ne sorun çıkar?** Öğrencilerden gelen cevap: depolama sorunu. Hoca buna veri büyüdükçe işlemenin zorlaşmasını ve güç sorununu ekledi.
- **Çok seyrek örneklersek ne olur?** Hata artar; hocanın ifadesiyle veri gider, örneklenen veri hiçbir işe yaramaz.

Doğru oranı açıklamak için hoca oda sıcaklığı örneğini verdi: odanın sıcaklığı bir anda 15 dereceden 30 dereceye çıkmaz. Yarım saatte bir ölçüm alıp kaydetmek yeterlidir, çünkü değişim çok azdır. Önemli olan işaretin değişim hızıdır ve değişim denince akla frekans (saniyedeki çevrim sayısı) gelmelidir. İşaret çok sık değişiyorsa, yani frekansı yüksekse ayrıntıları kaçırmamak için daha çok örnek almak gerekir.

## 11. Nyquist Oranı

> **Hocanın vurgusu:** Nyquist oranı her zaman akılda bulunmalı, çok önemli bir orandır.

Nyquist'e göre örnekleme, işaretin frekansının en az iki katında yapılmalıdır. Daha fazlası da sorun değildir. Örnekleme frekansı bu değere eşit ya da daha büyükse işaret kaybedilmez ya da çok az kaybedilir:

$$f_s \ge 2 f_{max}$$

> **Ek bilgi (derste anlatılmadı):** Örnekleme kuramının kesin ifadesinde, bant sınırlı bir işaretin örneklerinden tam olarak geri çatılabilmesi için $f_s > 2f_{max}$ olması gerekir. Tam $f_s = 2f$ ile örneklenen bir sinüste örnekler sıfır geçişlerine denk gelirse bütün örnekler sıfır çıkabilir. Slayttaki $f_s = 2f$ çizimi örneklerin tam tepelere denk geldiği en iyi durumu gösterir.

Slaytta bir sinüsün farklı örnekleme hızlarında geri çatılması gösterildi (ekrandan, 01:25:00):

| Durum | Örnekleme frekansı | Sonuç |
|---|---|---|
| a. Nyquist hızında örnekleme | $f_s = 2f$ | Her periyotta bir tepe ve bir çukur yakalanır; örnekler birleştirilince aynı frekansta üçgen benzeri bir dalga çıkar. En azından tepeler kurtarılır. |
| b. Aşırı örnekleme (oversampling) | $f_s = 4f$ | Tepe, çukur ve sıfır geçişleri yakalanır; elde daha çok bilgi olur. |
| c. Eksik örnekleme (undersampling) | $f_s = f$ | Örnekler birleştirilince sanki başka (çok daha düşük frekanslı) bir dalga varmış gibi bir şekil ortaya çıkar. |

Bu yüzden ideal örnekleme oranı önemlidir ve buna göre örnekleme yapılmalıdır.

Hoca sıcaklık örneğinin tersine sesin çok hızlı değiştiğini, insan sesinin yaklaşık 100 Hz ile 20–22 kHz arasında olduğunu söyledi ve öğrencilere bunun için gereken örnekleme frekansını sordu. Cevap: en az 44 kHz.

> **Ek bilgi (derste anlatılmadı):** Ses CD'lerinde kullanılan 44,1 kHz örnekleme frekansı bu nedenle seçilmiştir; insan kulağının duyabildiği yaklaşık 20 kHz'lik üst sınırın iki katından biraz fazladır.

Slaytta genliği 100 olan bir sinüs ($x(t) = 100 \sin t$ biçiminde) çok sayıda noktada örneklenmiş olarak gösterildi. Bu kadar sık örneklemede bilgi kaybı yoktur ve örneklerin biçimi sinüsü andırır; yapılan tek şey işareti zamanda ayrık hâle getirmektir.

### 11.1 Alçak geçiren ve bant geçiren işaretler

Slaytta iki spektrum gösterildi (ekrandan, 01:30:00):

- **Alçak geçiren işaret (low-pass):** $f_{min} = 0$'dan $f_{max}$'a kadar uzanır. Nyquist oranı $= 2 \times f_{max}$. Hoca bunu insan sesi için $f_{min} = 0$, $f_{max} = 20$ kHz olarak işaretledi.
- **Bant geçiren işaret (bandpass):** $f_{min}$ ile $f_{max}$ arasında uzanır. Nyquist oranı yine $2 \times f_{max}$.

Hocanın örneğinde ses 0–20 kHz, bir telefonun sesi 15–20 kHz aralığındadır. İşaretin sıfırdan mı yoksa $f_{min}$'den mi başladığı önemli değildir; odaklanılması gereken $f_{max}$'tır. İkisinin $f_{max}$'ı aynı olduğu için örnekleme oranları da aynıdır (her ikisi için $2 \times 20 = 40$ kHz).

## 12. Nicemleme (Kuantalama)

### 12.1 Seviye sayısı ve bilgi

Örneklemede zamanda ayrık değerler üretildi; nicemlemede genlikte ayrık değerler üretilir ve değerler belirli seviyelere çekilir. Hoca bunu slaytın renkleriyle açıkladı: slaytta iki renk vardır, siyah ve beyaz; siyaha 0, beyaza 1 denebilir. Aralık daha sık bölünürse tam ortadaki değer griyi, siyaha yakın değer koyu griyi, beyaza yakın değer açık griyi gösterir. Buradan çıkan sonuç: nicemleme seviyesi arttıkça daha fazla bilgiye ulaşılır.

İşaretin bir minimumu ve bir maksimumu vardır; bu aralığın kaç parçaya bölüneceği tasarımcıya kalmıştır. Maksimumdan minimum çıkarılıp seviye sayısı $L$'ye bölünerek adım aralığı (bölge genişliği) bulunur:

$$\Delta = \frac{V_{max} - V_{min}}{L}$$

### 12.2 Nicemleme bölgeleri örneği

Slayttaki örnek (ekrandan, 01:35:00):

- Gerilim işaretinin genlikleri $V_{min} = -20$ V ve $V_{max} = +20$ V olsun.
- $L = 8$ nicemleme seviyesi kullanılmak istensin.
- Bölge genişliği: $\Delta = (20 - (-20))/8 = 5$ V.

Hoca öğrencilere seviyeler arasındaki değeri sordu; cevap 5'ti. Toplam aralık 40 V'tur ve 8'e bölünür. Bu durumda bölgeler $-20$ ile $-15$, $-15$ ile $-10$, $-10$ ile $-5$, … diye gider.

Hoca sonra şunu sordu: $-20$ ile $-15$ arasındaki $-18{,}5$ değeri hangi değere çekilirse en az hata yapılır? Önemli nokta, bu çizgilerin seviye değil bölge olmasıdır. Değer bölgenin orta noktasına çekilirse hata en aza iner:

- $[-20, -15)$ bölgesi → $-17{,}5$
- $[-15, -10)$ bölgesi → $-12{,}5$
- $[-10, -5)$ bölgesi → $-7{,}5$
- $[-5, 0)$ bölgesi → $-2{,}5$
- (yukarı doğru aynı biçimde devam eder)

Yani $-15$ ile $-20$ arasında bir değer varsa, değerin kendisine bakılmadan seviyesi $-17{,}5$ olarak belirlenir. Bu yazılımla kolayca yapılabilir: önce bölgeler belirlenir, sonra orta noktaları seviye olarak alınır.

### 12.3 Seviyelerin numaralandırılması ve kodlanması

Bilgisayara $-17{,}5$ gibi ondalıklı değerler gönderilmez; seviyelere bir numara verilir. Seviye $-17{,}5$ ise numara 0, $-12{,}5$ ise numara 1, … ve $17{,}5$ ise numara 7'dir. Böylece 0'dan 7'ye 8 farklı çıkış elde edilir.

Bu 8 seviye kaç bitle gönderilir? 3 bitin hepsi 1 olunca $4 + 2 + 1 = 7$, hepsi 0 olunca 0 elde edilir; yani 3 bitle 8 farklı değer yazılabilir. Bu $2^3 = 8$ biçiminde de düşünülebilir: seviye sayısı biliniyorsa $2^b = L$ eşitliğinden bit sayısı $b$ bulunur. Kodlar sıraya göre verilir:

| Bölge (V) | Seviye (V) | Numara | 3 bitlik kod |
|---|---|---|---|
| $[-20,-15)$ | $-17{,}5$ | 0 | 000 |
| $[-15,-10)$ | $-12{,}5$ | 1 | 001 |
| $[-10,-5)$ | $-7{,}5$ | 2 | 010 |
| $[-5,0)$ | $-2{,}5$ | 3 | 011 |
| $[0,5)$ | $2{,}5$ | 4 | 100 |
| $[5,10)$ | $7{,}5$ | 5 | 101 |
| $[10,15)$ | $12{,}5$ | 6 | 110 |
| $[15,20]$ | $17{,}5$ | 7 | 111 |

Derste ilk iki satır ve kuralı anlatıldı; tablonun geri kalanı aynı kurala göre dolduruldu (ara adım eklendi) ve Python ile kontrol edildi.

> **Ders sonrası not:** Hoca $-17{,}5$ seviyesinin kodunu bir yerde "0000" diye söyledi; 3 bitlik kodlamada doğrusu $000$'dır.

## 13. Nicemleme Hatası

Slayttaki bilgi (ekrandan, 01:40:00):

- Bir işaret nicemlendiğinde bir hata oluşur: kodlanan işaret gerçek genlik değerinin bir yaklaşığıdır.
- Gerçek değer ile kodlanan değer (bölgenin orta noktası) arasındaki farka nicemleme hatası denir.
- Bölge sayısı arttıkça $\Delta$ küçülür ve bu daha küçük hatalara yol açar.

En yakın seviye yapay olarak getirildiği için orijinal değerle aradaki fark kaçınılmazdır. $\Delta$ ne kadar küçükse o kadar az hata yapılır. Hocanın tahtaya yazdığı karşılaştırma:

$$\frac{20 - (-20)}{5} = 8\ \text{V}, \qquad \frac{20 - (-20)}{100} = 0{,}4\ \text{V}$$

Aynı $\pm 20$ V aralığı 5 bölgeye bölünürse 8 V'luk bölgeler, 100 bölgeye bölünürse 0,4 V'luk bölgeler oluşur. 100 küçük bölgede hata çok daha az olur.

### 13.1 Telefonlardaki ADC örneği

Telefonlar sesi sayısala çevirip işlemek ya da göndermek için mutlaka bir ADC içerir. 12 bitlik bir ADC'nin anlamı şudur: ses aralığı 0 ile 10 V arasındaysa, aralık oluşabilecek bütün seviyelere bölünür:

$$\Delta = \frac{10 - 0}{2^{12}} = \frac{10}{4096} \approx 0{,}0024\ \text{V}$$

Bu oldukça iyi bir çözünürlüktür (Python ile kontrol: $0{,}00244$ V). Çok eski telefonlarda ve düşük maliyetli telefonlarda 8 bitlik ADC'ler kullanılabilir; bunların kalitesi daha düşük olduğu için konuşmada anlaşılmazlıklara yol açabilir.

## 14. Örtüşme (Aliasing) ve Dönüşüm Zinciri

### 14.1 Örtüşme

Hoca konuya bilgisayar oyunlarındaki "anti-aliasing" ayarını sorarak girdi. Öğrencilerden bu ayarın görüntüyü görsel olarak daha iyi hâle getirdiği, pikselli görüntüyü pürüzsüzleştirdiği cevabı geldi.

Örtüşmeyi anlamak için hocanın günlük örnekleri:

- Çok hızlı giden bir aracın tekerleğine bakınca tekerlek geriye dönüyormuş gibi görünebilir.
- Helikopter pervanesi bir sağa bir sola dönüyormuş gibi görünebilir.
- Fabrikalarda ortamın ışığı ile motorun dönme hızı örtüşünce makine ters ya da yavaş dönüyormuş gibi algılanabilir; bu yüzden makineye müdahale eden kişiler kaza geçirebilir.

Hoca bu algıları görme sistemimizin yavaşlığına bağladı. Genel ilke: olayı üreten sürecin frekansı ile onu algılayan (örnekleyen) sürecin frekansı uyumsuzsa örtüşme oluşur. Örneklemede de çok yüksek frekanslı bir işaretten çok az örnek alınırsa örtüşme oluşur. Oyunlarda da grafikler çok yüksek ayrıntıya sahipken ekran kartı yetersizse benzer bozulmalar olur ve bunları gidermek için filtreler kullanılır.

> **Ek bilgi (derste anlatılmadı):** Tekerlek ve pervane örneklerindeki etki, sürekli hareketin kare kare (sinema, video kamera ya da kesikli ışık altında) görülmesinden, yani hareketin düşük bir oranla örneklenmesinden doğar ve "vagon tekerleği etkisi" olarak bilinir. Floresan gibi şebeke frekansıyla titreşen aydınlatma altında dönen makinelerde görülen etkiye stroboskopik etki denir.

Slaytta örneklemeyle ilgili kavramlar listelendi (ekrandan, 01:45:00): aşırı/tam/eksik örnekleme, düzenli/düzensiz örnekleme, doğrusal/logaritmik örnekleme, örtüşme (aliasing), örtüşme önleme filtresi (anti-aliasing filter), imge (image) ve imge önleme filtresi (anti-image filter).

### 14.2 Analogdan sayısala ve geri

Genel olarak analog bir işaretin önce bandı sınırlanır ya da gürültülü kısımları atılır (filtreleme), sonra örnekleme, nicemleme ve kodlama ile sayısallaştırılır. Buna analog-sayısal dönüşüm denir. Tersi işlemler yapılırsa sayısal işaret yeniden analog biçime getirilir ve örneğin ses olarak dinlenebilir. Slayttaki genel şema:

```text
Dış ses --> Mikrofon --> ADC --> DSP (sayısal işaret işleme) --> DAC --> Hoparlör
```

Mikrofonla alınan işaret ADC'den geçince sıfırlar ve birlerden oluşan sayısal bir işarete dönüşür. Bilgisayarda sayısal işaret işleme (Digital Signal Processing, DSP) uygulamaları yapılır. DAC (Digital to Analog Conversion) tam tersini yaparak işareti yeniden analog hâle getirir ve hoparlörden duyulabilir ses çıkar.

### 14.3 Birimler

Hoca birim öneklerinin (kilo, mega, giga, tera ve mili, mikro, nano) bilinmesi gerektiğini söyleyip hızlıca geçti. Hertz saniyedeki çevrim sayısıdır; işlemcilerin hızı saat frekansıyla (artık gigahertz mertebesinde) tanımlanır. Depolama alanları bayt ile ifade edilir (örneğin 2 TB'lık disk). Veri sayılarla (işaretsiz, kayan noktalı vb.), yazıyla, görüntüyle, sesle ve mantıksal değerlerle tanımlanabilir; hepsi sonunda bilgisayarda çalışabilmek için sıfır ve birlere dönüştürülür.

## 15. Sayı Sistemleri ve İşaretli Tam Sayılar

### 15.1 Konumsal sayı sistemi

Slayttaki tanım (ekrandan, 01:50:00): pozitif tabanlı konumsal sayı sistemlerinde $r$ tabanlı bir sayı şu basamak dizisiyle gösterilir:

$$A_{n-1}A_{n-2}\dots A_1A_0\,.\,A_{-1}A_{-2}\dots A_{-m+1}A_{-m}, \qquad 0 \le A_i < r$$

Buradaki nokta taban noktasıdır (radix point). Sayı, tam sayı kısmı ile kesir kısmının toplamı olarak yazılabilir:

$$N = \sum_{i=0}^{n-1} A_i\, r^{i} + \sum_{j=1}^{m} A_{-j}\, r^{-j}$$

Tam kısımda üs $0$'dan $n-1$'e kadar gider; üs negatif olduğunda kesirli kısım oluşur.

Hocanın örneği, onluk tabanda $128{,}12$:

$$128{,}12 = \underbrace{1\cdot 10^2 + 2\cdot 10^1 + 8\cdot 10^0}_{\text{tam kısım} = \sum_{i=0}^{2} A_i 10^i} + \underbrace{1\cdot 10^{-1} + 2\cdot 10^{-2}}_{\text{kesir kısmı}}$$

Hocanın deyişiyle burada matematiksel olarak yeni bir şey yoktur; bilinen şey tam ve küsurat olarak yeniden yorumlanmıştır. Onluk sistemde basamaklar 0–9 arasındaki rakamlardır.

### 15.2 İşaretsiz ve işaretli ikilik sayılar

İşaretsiz ikilik tam sayılarda örneğin 1 sayısı 3 bitte $001$, 5 bitte $00001$ olarak yazılır: en sağdaki bit 1, gerisi 0.

Hoca negatif bir sayının ikilik tabana nasıl çevrileceğini sordu. Öğrencilerden en soldaki biti işaret biti yapmak, en anlamlı basamağa bakmak gibi cevaplar geldi. Bunun için ikiye tümleyen gösterimi kullanılır (ekrandan, 01:55:00):

- Dönüşüm: $a$'yı $-a$'ya çevirmek için $a$'nın bütün bitleri ters çevrilir ve sonuca 1 eklenir.
- Slayttaki 5 bitlik tablo:

| Sayı | 5 bitlik ikiye tümleyen |
|---|---|
| $-16$ | 10000 |
| … | … |
| $-3$ | 11101 |
| $-2$ | 11110 |
| $-1$ | 11111 |
| $0$ | 00000 |
| $+1$ | 00001 |
| $+2$ | 00010 |
| $+3$ | 00011 |
| … | … |
| $+15$ | 01111 |

İşaretsiz olarak 0–15 arası 16 farklı değer 4 bitle ifade edilir. İşaret de söz konusuysa eksiler için de yer gerekir ve bir bit daha eklenerek 5 bit kullanılır.

> **Ders sonrası not:** Slayttaki aralık "$-2^{N-1} < i < 2^{N-1}-1$" biçiminde kesin eşitsizlikle yazılmıştı. Tablodaki $-16$ ve $+15$ değerleri ($N = 5$ için $-2^4$ ve $2^4-1$) de gösterilebildiği için doğrusu $-2^{N-1} \le i \le 2^{N-1}-1$'dir.

Hoca ikiye tümleyen konusunu öğrencilerin bildiğini varsayarak hızlı geçti ve bu derste daha çok kullanılacak gösterimin farklı olduğunu söyledi.

## 16. Kayan Noktalı Sayılar ve IEEE 754

### 16.1 Neden kayan nokta?

Her veri tam sayılardan oluşmaz. Görüntülerde değerler çoğunlukla tam sayıdır ama örneğin oda sıcaklığı ölçülünce $36{,}57$ gibi küsuratlı bir değer gelir ve bunun bilgisayarda saklanması gerekir. Hoca programlama dillerinde ondalıklı sayıların kaç bitle tutulduğunu sordu. Cevap: 64 bit ve 32 bit; ikisi de sık kullanılır. 64 bit daha hassas, 32 bit daha az hassastır ama kesirli sayıları tutmayı sağlar.

Bu sayıların 32 ya da 64 bitte nasıl tutulacağını gösteren ve tüm dünyada temel alınan format IEEE 754 kayan nokta formatıdır. Bilimsel gösterimdeki $1{,}602 \times 10^{-19}$ gibi, sayı iki bileşenle yazılır: bir ondalık kısım ve bir üs.

### 16.2 Sabit noktadan kayan noktaya

Slayttaki bilgi (ekrandan, 02:00:00): onluk kayan nokta gösterimi taklit edilerek "melez" bir ikilik kayan noktalı sayı oluşturulur.

- Önce tam kısmı kesir kısmından ayırmak için bir "ikilik nokta" kullanılır (sabit nokta gösterimi):

$$00011001.110_2 = 1\cdot 2^4 + 1\cdot 2^3 + 1\cdot 2^0 + 1\cdot 2^{-1} + 1\cdot 2^{-2} = 16 + 8 + 1 + 0{,}5 + 0{,}25 = 25{,}75$$

  ($2^{-1} = 0{,}5$, $2^{-2} = 0{,}25$.) Hoca yalnız 1 olan basamakları yazdı: tam kısımda 0., 3. ve 4. basamaklar.

- Sonra ikilik nokta "kaydırılır" (float):

$$00011001.110_2 \Rightarrow 1.1001110 \times 2^4$$

Formatın istediği biçim her zaman "1." ile başlamaktır. Onluk tabanda benzeri: $128{,}12 = 1{,}2812 \times 10^2$; virgül iki basamak kaydırıldığı için $10^2$ ile çarpılır. İkilik tarafta virgülü baştaki 1'in arkasına getirmek için 4 basamak sola kaydırılır, bu yüzden $2^4$ ile çarpılır. Soldaki kısım mantis (mantissa), üstteki kuvvet üs (exponent) olarak adlandırılır.

Bir sayıyı IEEE formatına çevirmek için üç şey bilinmelidir: işaret (sign), mantis ve üs.

### 16.3 Tek duyarlıklı (32 bit) format

32 bitlik formatta bitler 31'den 0'a numaralanır:

| Alan | Bit sayısı | Açıklama |
|---|---|---|
| İşaret (sign) | 1 (bit 31) | Pozitif için 0, negatif için 1 |
| Ötelenmiş üs (biased exponent) | 8 | Gerçek üs + 127 |
| Kesir (fraction) | 23 | Normalize mantisin noktadan sonraki kısmı |

Toplam $1 + 8 + 23 = 32$ bittir. Sayı negatifse (örneğin $-25{,}75$), hiçbir çevirme yapmadan işaret bitinin 1 olacağı bilinmelidir. Üs alanına üssün kendisi değil, ötelenmiş hâli yazılır: format gereği üsse 127 eklenir. Örneğin $2^4$ için $4 + 127$'nin ikilik karşılığı yazılır.

> **Ek bilgi (derste anlatılmadı):** Tek duyarlıklı formatta normal bir sayının değeri $(-1)^{s} \times 1.f \times 2^{e-127}$ formülüyle bulunur; burada $s$ işaret biti, $f$ kesir alanı, $e$ ötelenmiş üs alanıdır. Üs alanının tamamen 0 ve tamamen 1 olduğu değerler sıfır, alt normal sayılar, sonsuz ve NaN için ayrılmıştır. Hoca ötelemenin nedenlerinin sonraki derste tartışılacağını söyledi.

### 16.4 Örnek: 25,75'in IEEE 754 gösterimi

Slayttaki soru (ekrandan, 02:05:00 ve 02:10:00): 25,75'in kayan noktalı gösterimini bulun.

**Adım 1, tam kısım (ikiye bölme):**

| Bölünen | Bölüm | Kalan |
|---|---|---|
| 25 | 12 | 1 |
| 12 | 6 | 0 |
| 6 | 3 | 0 |
| 3 | 1 | 1 |
| 1 | 0 | 1 |

Kalanlar sondan başa okunur: $25 = 11001_2$.

**Adım 2, kesir kısmı (ikiyle çarpma):** $0{,}75 \times 2 = 1{,}5$ → 1 ayrılır; $0{,}5 \times 2 = 1{,}0$ → 1 ayrılır, kesir 0 olduğu için durulur. Bitler baştan sona okunur: $0{,}75 = 0{,}11_2$.

Böylece $25{,}75 = 11001{,}11_2$.

**Adım 3, normalize etme:** Nokta 4 basamak sola kaydırılır: $11001{,}11_2 = 1{,}100111 \times 2^4$. Üs 4'tür.

**Adım 4, alanlar:**

- İşaret biti: sayı pozitif olduğu için $0$.
- Normalize mantis (kesir): baştaki "1." atılır, kalan $1001110$ yazılır ve 23 bite sıfırlarla tamamlanır: $100\,1110\,0000\,0000\,0000\,0000$.
- Ötelenmiş üs: $4 + 127 = 131 = 1000\,0011_2$.

**Sonuç:**

| İşaret | Ötelenmiş üs | Kesir |
|---|---|---|
| 0 | 10000011 | 10011100000000000000000 |

Bu sonuç Python `struct` modülüyle doğrulandı; 32 bitlik sözcüğün onaltılık karşılığı `0x41CE0000`'dır.

**Soru:** Üs neden 4? **Cevap:** Format, sayının "1.kesir" biçiminde olmasını ister. $11001{,}11$ sayısında noktayı baştaki 1'in arkasına getirmek için 4 basamak sola kaydırmak gerekir. İkilik sistemde bir basamak sola kaydırmak 2'ye bölmek demektir; bunu dengelemek için $2^4$ ile çarpılır. Bu onluk sistem gibi değil ikilik sistem gibi düşünülmelidir.

**Soru:** Baştaki "1" (tam kısım) nereye gitti? **Cevap:** Hiçbir yere yazılmaz. Format gereği normalize sayının başında her zaman 1 bulunduğu kabul edilir, bu yüzden yalnız noktadan sonraki kesir kısmı saklanır.

### 16.5 Çift duyarlıklı (64 bit) format

Daha hassas değerler için 64 bitlik çift duyarlıklı (double precision) format kullanılır: 1 işaret biti, 11 bit ötelenmiş üs (8 yerine) ve 52 bit kesir (23 yerine). Programlama dillerinde bir değişken `double` olarak tanımlandığında bu 64 bitlik formatla çalışılır. Bu formatta üsse 127 yerine 1023 eklenir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:25:00): Enformasyon sistemi tanımına (depola, taşı, düzenle, işle) göre aşağıdakiler enformasyon sistemi midir? (a) Telefonla haberleşme, (b) Bilgisayar, (c) Fotokopi makinesi.

> **Çözüm (derste verildi):** (a) Evet, ses işaretini karşı tarafa iletir, yani enformasyonu taşır. (b) Evet, veriyi depolar, taşır, düzenler ve işler. (c) Hayır; fotokopi makinesi giriş alıp çıkış ürettiği için bir sistemdir, ama dijital enformasyon işlemez ve enformasyonu bir yere aktarmaz.

**Soru 2** (derste sözlü, 00:48:11 ve 00:49:04): Elektriksel olmayan enerjiyi elektriksel işarete çeviren (giriş dönüştürücüsü) ve elektriksel işareti elektriksel olmayan enerjiye çeviren (çıkış dönüştürücüsü) birer örnek verin.

> **Çözüm (derste verildi):** Giriş dönüştürücüsü (sensör): mikrofon (öğrencilerden jeneratör örneği de geldi). Çıkış dönüştürücüsü (aktüatör): hoparlör.

**Soru 3** (derste sözlü, 01:12:22): Zamanda örneklenmiş bir işaret genlikte sonsuz değer mi alır, ayrık değer mi?

> **Çözüm (derste verildi):** Sonsuz değer alır. Örnekleme yalnız zamanı ayrıklaştırır; genliği ayrıklaştırmak için nicemleme gerekir.

**Soru 4** (derste sözlü, 01:28:01): İnsan sesinin frekans aralığı yaklaşık 100 Hz ile 20–22 kHz arasındaysa örnekleme frekansı en az ne olmalıdır?

> **Çözüm (derste verildi):** Nyquist oranına göre $f_s \ge 2 f_{max} \approx 2 \times 22 = 44$ kHz.

**Soru 5** (ekrandan, 01:30:00): 0–20 kHz aralığındaki bir alçak geçiren işaret ile 15–20 kHz aralığındaki bir bant geçiren işaret için Nyquist örnekleme oranları nedir?

> **Çözüm (derste verildi):** Belirleyici olan $f_{max}$'tır. İkisinde de $f_{max} = 20$ kHz olduğu için Nyquist oranı ikisinde de $2 \times 20 = 40$ kHz'dir.

**Soru 6** (ekrandan, 01:35:00): $V_{min} = -20$ V ve $V_{max} = +20$ V genlikli bir gerilim işareti $L = 8$ seviyeyle nicemlenecek. Bölge genişliği nedir? $-18{,}5$ V hangi seviyeye çekilir ve kodu nedir?

> **Çözüm (derste verildi):** $\Delta = (20-(-20))/8 = 5$ V. $-18{,}5$ V, $[-20,-15)$ bölgesine düşer ve bölgenin orta noktası olan $-17{,}5$ V'a çekilir. Bu seviyenin numarası 0, 3 bitlik kodu $000$'dır.

**Soru 7** (ekrandan, 01:40:00): Aynı $\pm 20$ V aralığı 5 bölgeye ve 100 bölgeye bölünürse bölge genişlikleri ne olur? Hangisinde nicemleme hatası daha küçüktür?

> **Çözüm (derste verildi):** $40/5 = 8$ V ve $40/100 = 0{,}4$ V. Bölge sayısı arttıkça $\Delta$ küçüldüğü için 100 bölgeli durumda hata daha küçüktür.

**Soru 8** (derste sözlü, 01:40:36): 0–10 V aralığında çalışan 12 bitlik bir ADC'nin adım aralığı nedir?

> **Çözüm (derste verildi):** $\Delta = 10/2^{12} = 10/4096 \approx 0{,}0024$ V.

**Soru 9** (ekrandan, 02:05:00): 25,75'in IEEE 754 tek duyarlıklı kayan noktalı gösterimini bulun.

> **Çözüm (derste verildi):** $25{,}75 = 11001{,}11_2 = 1{,}100111 \times 2^4$. İşaret biti 0; ötelenmiş üs $4 + 127 = 131 = 10000011_2$; kesir $10011100000000000000000$. Sonuç: $0\;10000011\;10011100000000000000000$ (onaltılık `0x41CE0000`, Python ile doğrulandı).

## Dersin Toparlaması

Bu derste önce sistem kavramı tanımlandı: belirli bir amaç için düzenli biçimde bir araya gelmiş, giriş, işlem ve çıkıştan oluşan, gerektiğinde geri beslemeyle çalışan yapılar. Hız sabitleme sistemi bu bakış açısının somut bir örneği oldu. Ardından enformasyon sistemleri ve dijital sistemler ele alındı; dijital sistemin ayrık giriş ve durumdan ayrık çıkış üreten bir yapı olduğu, analog işaretin ise zamanda ve genlikte sürekli olduğu vurgulandı. Sinyalin tanımı, tipik ölçüm sistemi ve dönüştürücüler üzerinden bir işaretin fiziksel dünyadan bilgisayara nasıl geldiği gösterildi.

Dersin ikinci yarısında analog-sayısal dönüşümün adımları (filtreleme, örnekleme, nicemleme, kodlama) ayrıntılı işlendi: örnekleme periyodu ve frekansı, örnekle-tut devresi ve örnekleme yöntemleri, Nyquist oranı, nicemleme bölgeleri ve hatası, örtüşme. Son olarak sayıların konumsal gösterimi, ikiye tümleyen ve IEEE 754 tek ve çift duyarlıklı kayan nokta formatları anlatıldı. Hoca, üs ötelemesinin (127 ve 1023) nedenlerinin bir sonraki derste tartışılacağını belirtti. Bu dersteki $x(t)$ ve $x[n]$ gösterimi dersin geri kalanında kullanılacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
