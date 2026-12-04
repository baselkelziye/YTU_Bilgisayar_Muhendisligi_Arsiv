# Ders 1 Genişletilmiş Notu: Analogdan Sayısala: Örnekleme, Nicemleme ve Elektronik Sistemlere Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Kaynakları ve Kapsamı
- 2. Bilgisayar Mühendisliği Neden Elektronik Öğrenir?
- 3. Analog Dünya ve Sayısal Dünya
- 4. Sinüzoidal İşaret ve Fourier Analizi
- 5. Örnekleme ve Örnekleme Frekansı
- 6. Nicemleme (Quantization)
- 7. Elektronik Sistemler: Bozulma, Gürültü, Sensörler ve Eyleyiciler
- 8. Ölçüm Araçları ve Sonraki Konu
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Kaynakları ve Kapsamı

Dersin temel kaynağı Robert L. Boylestad ve Louis Nashelsky'nin *Electronic Devices and Circuit Theory* kitabıdır. Ders slaytları bu kitaptan hazırlanmıştır. Slaytta ayrıca önerilen kitaplar şunlardır (ekrandan, 00:05:00):

- *Electronics - A Systems Approach* (Neil Storey)
- *Electronic Circuits - Fundamentals & Applications* (Michael H. Tooley)
- *The Art of Electronics* (Paul Horowitz, Winfield Hill)
- *Schaum's Outline of Electronic Devices and Circuits* (Jimmie J. Cathey)
- *Electronic Devices and Circuits* (Theodore F. Bogart, Jeffrey S. Beasley, Guillermo Rico)
- *Electronic Devices and Circuits: Discrete and Integrated* (Denton J. Dailey)
- *Electronics Fundamentals: Circuits, Devices & Applications* (Thomas L. Floyd, David Buchla)
- *Electronic Devices and Circuits I* (A. P. Godse, U. A. Bakshi)
- *Electronic Devices: Circuits and Applications* (William D. Stanley)
- *Electronic Devices and Circuits* (David A. Bell)
- *Microelectronic Circuits* (Adel Sedra, Kenneth Smith)

Kitabın ilk bölümü yarı iletken teknolojisini anlatır: P tipi ve N tipi malzemeler, bunların atomik yapısı, elektronun nasıl iletildiği ve diyotların nasıl yapıldığı. Hoca bu bölümün (diyotların yapılışı, zener diyotlar ve direnç seviyeleri dahil) okunmasını ve genel kültür olarak iyi anlaşılmasını istedi.

Dersin genel akışı slaytlarda şöyle verildi: temel elektrik devreleri, yarı iletken teknolojisine giriş, diyotlar ve bunların DC ile AC işaretlerdeki davranışı, ardından transistörler ve işlemsel yükselteçler (op-amp). Devre denemeleri için Multisim, Proteus ya da diyot, transistör, direnç gibi az sayıda elemanı benzetebilen basit simülasyon programları kullanılabilir.

## 2. Bilgisayar Mühendisliği Neden Elektronik Öğrenir?

Hoca dersi "Bu dersi neden görüyoruz?" sorusuyla açtı. Bilgisayar mühendisliğinin başlangıç noktası 1950'lerde yarı iletken transistörün bulunuşudur. Transistör, en basit hâliyle çıkışında 1 ve 0 üretebilen yarı iletken bir yapıdır; 1 ve 0'ın elektronik olarak üretilebilmesiyle meslek gelişmeye başladı. Yarı iletkenler ayrıca yonga (çip) biçiminde üretilebilir.

Transistörden önce aynı işi vakum tüpleri yapıyordu. Bunlar cam gövdeli, içinde teller ve altında ayakları olan yapılardı. Sivil ve askeri alanda, sıcak-soğuk değişen ortamlarda ya da taşınırken kolayca kırıldıkları için kullanışlı değillerdi. Yarı iletken teknolojisiyle büyük radyolar cebe sığacak hâle geldi ve bir devrim başladı: önce basit hafızalı sistemler ve hesap makineleri, sonra mikrodenetleyiciler (MC), mikroişlemciler (MP) ve bunların üzerinde çalışan işletim sistemleri ortaya çıktı.

Hoca "computer" kelimesinin birebir karşılığının "hesaplayıcı" olduğunu hatırlattı. Bir mikroişlemci ya da mikrodenetleyici bilgiyi saymaz; hafızadaki bilgiyi alır ve üzerinde algoritmik, mantıksal, cebirsel ya da sıralama gibi hesaplamalar yapar. Bu yüzden kalbinde işlem yapabilen bir ana eleman bulunan, dış dünyadan veri alıp hesaplama yaparak bir çıktı üreten her cihaz (tablet, cep telefonu, basit bir modem) bu anlamda bir bilgisayardır (ekrandan, 00:30:00). Dersin amacı, bu cihazların arka planındaki donanımda elektriğin nasıl iletildiğini ve yarı iletkenlerle 1 ve 0'ların nasıl tutulduğunu anlamaktır.

## 3. Analog Dünya ve Sayısal Dünya

Dış dünya süreklidir, yani **analogdur**. Dışarıdan ölçtüğümüz ya da duyularımızla algıladığımız her şey (sıcaklık, kalp sesi, ses, görüntü) sürekli değerler taşır. Bilgisayar tarafı ise 1 ve 0 ile çalışır; bu taraf **ayrık (discrete)** ya da sayısal taraftır (ekrandan, 00:30:00).

**Soru:** Kuantum bilgisayarlar analog olarak mı çalışıyor? **Cevap:** Hoca bu konuda derin bilgisi olmadığını, ama sistem 1 ve 0 mantığına dayanıyorsa yine sayısal demek gerektiğini söyledi.

### 3.1 Bir ve iki boyutlu işaretler

Analog dünyadaki veriler genellikle bir boyutlu bir işaret $x(t)$ ile gösterilir: zamana bağlı bir sıcaklık verisi ya da stetoskoptan gelen kalp atışı gibi. Böyle bir işaret bilgisayarda bir dizi (array) olarak saklanabilir (ekrandan, 00:25:00).

Görüntüler ise $x$ ve $y$ yönü olan iki boyutlu verilerdir. Gri seviyeli (siyah-beyaz) bir görüntü tek bir matriste saklanabilir. Renkli fotoğraflar ve MR verileri gibi veriler çok boyutludur. Ayrıklaştırma anlatılırken genellikle bir boyutlu işaret kullanılır.

### 3.2 Bilgisayardaki iki kısıt

Analogdan ayrığa geçmenin amacı, dış dünyadaki veri üzerinde işlem yapabilmektir: sıcaklık ya da EKG verisini işlemek, ses işaretini MP3'e çevirmek, fotoğraf makinesiyle çekilen RGB görüntüyü bilgisayara koymak gibi. Bilgisayarda kaynakların yarattığı iki temel kısıt vardır:

- Mikroişlemcinin işlem gücü: **computational complexity** (hesaplama karmaşıklığı).
- Hafıza: **memory complexity** ya da **storage complexity** (bellek/depolama karmaşıklığı).

Dış dünyadaki veriyi bilgisayara atabilmek için onu ayrıklaştırmak, yani zamanda belli örneklerini alarak ilerlemek gerekir. Bu da hemen bir mühendislik sorusunu doğurur: ne sıklıkla örnek alınmalı? Bu soruya bölüm 5'te dönülür; önce sinüzoidal işaret ve Fourier analizi hatırlatıldı.

## 4. Sinüzoidal İşaret ve Fourier Analizi

### 4.1 Periyot ve frekans

Periyot ile frekans arasındaki ilişki $T = 1/f$'dir. Frekans, birim zamandaki (örneğin bir saniyedeki) salınım, yani çevrim (cycle) sayısıdır; birimi hertz'dir (Hz). Hoca tahtada şu örnekleri verdi (ekrandan, 00:40:00):

| Periyot $T$ | Frekans $f = 1/T$ |
|---|---|
| 1 s | 1 Hz |
| 0,5 s | 2 Hz |
| 0,25 s | 4 Hz |

Periyot küçüldükçe bir saniyeye daha çok çevrim sığar ve frekans büyür.

### 4.2 Sinüzoidal işaretin üç özelliği

Sinüzoidal bir işaret şu biçimde yazılır (ekrandan, 00:35:00 ve 01:05:00):

$$x(t) = A\sin(\omega t + \phi) = A\sin(2\pi f t + \phi)$$

Burada $\omega = 2\pi f$ açısal frekanstır. Sinüzoidal işaretin üç ayırt edici özelliği vardır:

1. **Genlik ($A$):** Standart sinüs $[-1, +1]$ aralığında salınır. Başında $A$ çarpanı varsa işaret $-A$ ile $+A$ arasında salınır; örneğin $\pm 5$ V ya da $\pm 12$ V.
2. **Periyot ya da frekans ($T = 1/f$):** Frekans bir sinüsten diğerine değişebilir.
3. **Faz ($\phi$):** Sinüsün sıfırdan başlaması gerekmez; zaman ekseninde kaydırılabilir. Bu kaymaya faz denir.

Fazın birimi için bir çevrim esas alınır: $T$ uzunluğundaki bir çevrim $360^\circ$ ya da $2\pi$ radyandır. Tahtada çizilen yeşil işaret, sinüse göre bir çevrimin dörtte biri kadar kaymıştır; bu $90^\circ$ ya da $\pi/2$ radyan faz farkı demektir (ekrandan, 00:40:00). Bu kaymış işaret kosinüstür.

> **Ders sonrası not:** Hoca bu açıyı bir yerde "pi bölü 2 derece" dedi; doğrusu $\pi/2$ **radyan**dır ($= 90^\circ$).

Buradan çıkan sonuç şudur: sinüs ve kosinüs ayrı işaretler değildir, ikisi de sinüzoidal işarettir ve aralarındaki fark $90^\circ$ faz farkıdır.

### 4.3 Fourier analizi

1800'lerin başında yaşamış matematikçi Fourier, herhangi bir **keyfi (arbitrary)** matematiksel fonksiyonun, yani belirli bir matematiksel formu olmayabilecek bir fonksiyonun, bileşenlerine nasıl ayrılacağını incelemiştir. Bugün bu fonksiyonu bir işaret $x(t)$ olarak yorumluyoruz. Sonuç şudur: keyfi bir işaret, farklı genlik, periyot ve fazlara sahip sinüzoidal bileşenlerin toplamı olarak elde edilebilir. İdeal olarak frekans $0$'dan başlar, $\infty$'a kadar gider (ekrandan, 01:05:00).

Tahtada bu toplam alt alta çizilen sinüslerle gösterildi: önce $f = 0$ bileşeni (düz çizgi), sonra $f = 10$, $f = 20$ gibi giderek sıklaşan sinüzoidaller, aralarda "$+ \dots +$" ile (ekrandan, 00:40:00).

- **$f = 0$ bileşeni DC bileşendir.** Salınım yoktur, sabit bir değerdir. Pil gibi sabit enerji veren bir kaynak düşünülebilir: 1,5 V'luk pil sürekli 1,5 V verir (zamanla biraz azalsa da).
- **$f > 0$ bileşenleri AC bileşenlerdir.** Salınım yapan işaretlerdir; prizdeki şebeke gerilimi buna örnektir. Türkiye'de şebeke 220 V, 50 Hz; ABD'de 110 V, 60 Hz'dir.

### 4.4 En yüksek frekans: $F_{max}$

İdealde frekans sonsuza gider, ama gerçek hiçbir işarette sonsuz frekans yoktur. Hoca bunu kendi sesiyle örnekledi: ses telleri belli bir hızdan fazla titreşemez, bu yüzden ses işaretinin bir **en yüksek frekansı** vardır. İnsan sesi yaklaşık $0$–$4$ kHz arasındadır (tiz seslerde 4,5–5 kHz'e çıkabilir). EKG işaretinin de bir en yüksek frekans bileşeni vardır (ekrandan, 00:45:00).

Bir işareti oluşturan en yüksek frekanslı bileşene $F_{max}$ denir. $F_{max}$'tan sonraki bileşenlerin genliği sıfırdır, yani o frekanslarda salınan işaret yoktur (ekrandan, 00:45:00).

**Soru:** Sinüzoidaller periyodik olduğuna göre, bunların toplamı yine periyodik bir işaret vermez mi; keyfi bir işaret nasıl çıkar? **Cevap:** Hoca, bileşenlerin farklı faz ve frekanslarda olduğunu, bazı bileşenlerin birbirini belli yerlerde söndürdüğünü ya da bastırdığını, pozitif ve negatif kısımların birbirini yok edebildiğini anlattı. İdealde sonsuz sayıda frekans kullanılmasının nedeni budur; bazı frekansların genliği sıfır da olabilir. Bunun matematiksel karşılığı taban fonksiyonu (basis function) kavramıdır.

> **Ek bilgi (derste anlatılmadı):** Tam periyodik olmayan işaretler için Fourier serisi yerine Fourier dönüşümü kullanılır; burada frekans ekseni süreklidir ve sonsuz sayıda sinüzoidal bileşen birbirini zamanın büyük kısmında söndürüp yalnız işaretin tanımlı olduğu bölgede güçlendirebilir. Hocanın "bazı bileşenler bazı yerleri bastırıyor" sözü bu durumu anlatır.

**Soru:** Bir işaretin başlangıcından bitişine kadar olan süreye özel bir ad verilir mi? **Cevap:** Hoca özel bir ad bilmediğini, başlangıç zamanı ve bitiş zamanı denebileceğini söyledi.

## 5. Örnekleme ve Örnekleme Frekansı

### 5.1 Ne sıklıkla örnek almalı?

İşareti bilgisayara koymak için zaman ekseninde belli aralıklarla örnek (sample) alınır. İki örnek arasındaki süre **örnekleme periyodu** $T_s$'dir (sampling period). Tersi **örnekleme frekansıdır**:

$$F_s = \frac{1}{T_s}$$

Örnekleme frekansı, birim zamanda (örneğin bir saniyede) alınan örnek sayısı olarak düşünülebilir. Periyot küçüldükçe, yani daha sık örnek alındıkça frekans büyür.

Örnek almanın sıklığı için bir alt sınır yoktur: iki örnek arasında yine sonsuz sayıda değer vardır, 0,1 saniyede bir de alınabilir, 0,0001 saniyede bir de. Seçimde iki yönlü bir denge vardır (ekrandan, 00:30:00):

- **Çok sık örnek almak:** Gerçek işarete daha çok yaklaşılır, ama daha çok hafıza gerekir (hatta veri sığmayabilir) ve bu kadar çok örneği işlemek daha çok güç ve zaman harcatır.
- **Seyrek örnek almak:** Hafızada daha az yer kaplar, ama elde edilen veri daha az ayrıntılıdır. İşaretteki bir minimum ya da hızlı değişimler örneklerin arasına düşerek kaçırılabilir.

Bu yüzden örnekler arası aralık, önemli bilgi kaçırılmadan olabildiğince geniş tutulmalıdır. Hoca bunu "en önemli mühendislik sorusu" olarak vurguladı.

### 5.2 $F_s \geq 2F_{max}$ kuralının çıkarılışı

Hoca işaretin en yüksek frekanslı bileşenini büyüteçle yakından bakar gibi tek bir çevrim olarak yeniden çizdi. Bu bileşenin bir çevriminin süresi (ekrandan, 00:45:00):

$$T_{max} = \frac{1}{F_{max}}$$

$T_{max}$, işaretteki en yüksek frekans bileşeninin periyodudur. Örnekleme hızı bu bileşene göre seçilirse, daha düşük frekanslı bileşenlerin her çevriminde zaten daha çok örnek alınmış olur. En kötü durum en yüksek frekansta ortaya çıkar.

**En kötü durum (yalnız tepe ve çukur noktaları):** Bir çevrimde yalnız tepe ve çukur noktasından birer örnek alınırsa, iki örnek arası süre yarım çevrimdir (ekrandan, 00:50:00):

$$T_{max} = 2T_s \quad\Rightarrow\quad \frac{1}{F_{max}} = 2\cdot\frac{1}{F_s} \quad\Rightarrow\quad F_s = 2F_{max}$$

**Daha iyi örnekleme (tepe, çukur ve geçişler):** Tepe ve çukurların yanında aradaki sıfır geçişlerinden de örnek alınırsa, bir çevrimde dört örnek olur: $T_{max} = 4T_s$, yani $F_s = 4F_{max}$.

En kötü durumdaki $2F_{max}$ alt sınırdır. Bu yüzden genel kural şöyle yazıldı (ekrandan, 00:50:00):

$$\boxed{F_s \geq 2F_{max}}$$

Yani bir işareti örneklerken kullanılabilecek en düşük örnekleme frekansı, işaretin en yüksek frekans bileşeninin iki katıdır. $F_s$ $4F_{max}$, $8F_{max}$, $16F_{max}$ gibi artırılırsa işaret daha iyi temsil edilir, ama hafıza da o ölçüde büyür.

> **Hocanın vurgusu:** Örnekleme frekansının seçimi bir mühendislik sorusudur; alt sınır $2F_{max}$'tır, üstüne çıkmak daha iyi temsil ama daha çok hafıza demektir.

> **Ek bilgi (derste anlatılmadı):** Bu kural Nyquist–Shannon örnekleme teoremi olarak bilinir ve $2F_{max}$ değerine Nyquist hızı denir. Teoride tam $F_s = 2F_{max}$ seçilirse en yüksek frekanslı sinüs sıfır geçişlerinden örneklenip kaybolabileceği için, kesin ifade genellikle $F_s > 2F_{max}$ biçiminde verilir.

### 5.3 Ses kaydı örneği

Hoca şu senaryoyu verdi: sınıftaki bir mühendis hocanın sesini derste kaydetmek istiyor; bir mikrofon ve bir kayıt cihazı kuruyor. Cihazın ne kadar sürede bir örnek alıp kaydedeceğini belirlemesi için önce örnekleme frekansını seçmesi gerekir (ekrandan, 00:50:00).

- Verilen: İnsan sesi yaklaşık $0$–$4$ kHz, yani $F_{max} = 4$ kHz.
- Kural: $F_s \geq 2F_{max} = 2 \cdot 4 = 8$ kHz.
- Sonuç: Örnekleme frekansı en az $8$ kHz olmalıdır. $16$ kHz seçilirse örneklerin arasına birer örnek daha, $32$ kHz seçilirse onların da arasına birer örnek daha konmuş olur; temsil iyileşir ama hafıza artar.

$8$ kHz saniyede 8000 örnek demektir. İki örnek arası süre:

$$T_s = \frac{1}{F_s} = \frac{1}{8000}\ \text{s} = 125 \times 10^{-6}\ \text{s} = 125\ \mu\text{s}$$

Mikro, $10^{-6}$ yani milyonda birdir. Bu "telefon kalitesi" olarak bilinen en düşük kalitedir; GSM şebekesinde cep telefonuyla konuşurken ses $8$ kHz ile örneklenir.

Hoca örnekleme kalitesinin dosya boyutuna etkisini MP3 ile anlattı: telefon kalitesinde 1 MB tutan bir parça, daha yüksek kalitede kaydedildiğinde daha çok yer kaplar ama farklı frekans özellikleri kaçırılmadığı için kulağa daha iyi gelir. Kapasite yalnız depolama sorunu değildir; YouTube ya da Netflix gibi akış servislerinde verinin kullanıcıya iletilme hızı da önemlidir.

> **Ders sonrası not:** Hoca MP3 için "128 kHz", MP4 için "256, 512 kHz'de örneklenmiş" ifadelerini kullandı. Büyük olasılıkla burada bit hızı (kbps) ile örnekleme frekansı karıştırıldı. MP3'teki 128, 256 gibi değerler genellikle saniyedeki kilobit (bit hızı) değerleridir; ses dosyalarında yaygın örnekleme frekansları 8, 16, 44,1, 48, 96 kHz gibi değerlerdir.

**Soru:** Bugün depolama arttığına göre, boyuttan kazanmak için hâlâ frekansları kısıyor muyuz, yoksa daha sık örnek almaya mı başladık? **Cevap:** Hoca, ilk MP3'lere göre artık çok daha yüksek kalitede kodlanmış sürümler bulunduğunu, ama kapasitenin hep bir sorun olduğunu söyledi: bir parça çok yüksek kalitede gigabaytlarca tutulabilir, ama bunun kullanıcıya nasıl iletileceği ayrı bir kısıttır.

**Soru:** Bir müzik dosyası, çaların desteklediğinden daha yüksek frekansla örneklenmişse ne olur? **Cevap:** Çalar kendi örnekleme frekansına uyan örnekleri alıp (örneğin bazılarını atlayarak) çalabilir; işaret daha seyrek örneklenmiş gibi analoğa çevrilir. Bu durumda özgün kalite yakalanamayabilir, bozulma olabilir.

### 5.4 Örnekleme sonrası: ayrık zaman

$F_s$ seçildikten sonra işaret artık ayrık zamanlarda ilerler: birinci örnek hafızanın bir gözüne, ikinci örnek bir sonrakine, üçüncü örnek bir sonrakine yazılır (ekrandan, 01:10:00). Zaman ekseni ayrıklaştırıldı, ama bir sorun daha kaldı.

## 6. Nicemleme (Quantization)

### 6.1 Genlik ekseni de ayrıklaştırılmalı

Örnekleme yalnız zaman eksenini ayrıklaştırır; genlik değerleri hâlâ sürekli, yani sonsuz hassasiyettedir. Bir örnek 3,5 iken bir sonraki 3,6798... gibi virgülden sonra sonsuza giden bir değer olabilir. Böyle bir sayı sınırlı genişlikteki bir hafıza hücresine yazılamaz. Bu yüzden genlik ekseni de ayrıklaştırılmalıdır. Genlikteki bu ayrıklaştırma işlemine **nicemleme (quantization)** denir.

### 6.2 Bit sayısı ve kuanta seviyeleri

Hafızadaki her hücrenin bit sayısı bellidir: 8 bitlik bir hücre 1 bayt, 16 bitlik bir hücre 2 bayttır (ekrandan, 01:10:00). Hoca bit sayısının neyi değiştirdiğini adım adım gösterdi:

- **1 bit:** Yalnız 0 ya da 1 tutulabilir. Genlik ekseni iki bölgeye ayrılır; tahtada üst bölge 0, alt bölge 1 olarak işaretlendi. Bu durumda yalnız işaretin pozitif mi negatif mi olduğu saklanabilir (ekrandan, 01:00:00).
- **2 bit:** Dört değer kodlanır: 00, 01, 10, 11. Genlik ekseni dört bölgeye bölünür. Daha önce aynı kodu alan iki örnek (ikisi de "negatif" sayılan) artık 10 ve 11 gibi farklı kodlarla ayrılır; yani gösterim hassaslaşır (ekrandan, 01:10:00).
- **3 bit:** Bir bit daha eklenince her bölge tekrar ikiye bölünür ve 8 seviye elde edilir. Tahtada 2 bitte aynı bölgeye düşen değerler 100, 101, 110 gibi kodlarla birbirinden ayrıldı (ekrandan, 01:10:00).

Genel olarak $n$ bit ile $2^n$ seviye kodlanır ($2^1 = 2$, $2^2 = 4$, $2^3 = 8$). Bu seviyelere **kuanta seviyeleri** denir. Kuanta aralıkları daraldıkça işaretin genliği daha iyi temsil edilir.

### 6.3 Nicemleme de kayıplıdır

Örneklemede olduğu gibi nicemlemede de kayıp vardır. Aynı kuanta aralığına düşen iki farklı değer (örneğin biri aralığın üstünde, diğeri altında) aynı kodla saklanır; aralarındaki fark kaybolur. Bir seviye daha eklemek bu iki değeri ayırabilir, ama hafıza hücresinin genişliği sınırlı olduğu için ne kadar bit eklenirse eklensin bir kayıp kalır.

> **Hocanın vurgusu:** Ayrıklaştırma, yani hem örnekleme (sampling) hem nicemleme (quantization), muhakkak bir kayıp içerir.

### 6.4 Ayrık işaret ve sayısal işaret

Örneklenmiş işarete **ayrık (discrete) işaret** denir. Bu örneklerin genlik değerlerinin 1 ve 0'lara çevrilmiş hâline ise **sayısal (digital) işaret** denir; tahtada örnek olarak "1010" kodu gösterildi (ekrandan, 01:10:00). Böylece analogdan sayısala geçiş tamamlanmış olur.

**Soru (sohbetten):** Nicemlemenin bir alt sınırı var mı? **Cevap:** Hoca, örneklemede olduğu gibi nicemlemede de doğal bir alt sınır olmadığını, hafıza, yer ve hız yettiği sürece kuanta aralıklarının istenildiği kadar küçültülebileceğini söyledi.

**Soru:** Nicemlemenin bir üst sınırı var mı? **Cevap:** En kaba nicemleme, yalnız pozitif ve negatifin tutulduğu 1 bitlik durumdur. Bu sonuç ihtiyacı karşılıyorsa kullanılabilir; seçim istenen hassasiyete bağlıdır.

**Soru:** $1/F_{max}$'a $T_{max}$ yerine $T_{min}$ demek daha mantıklı olmaz mı? **Cevap:** Hoca $T_{max}$'ın "en yüksek frekanslı bileşenin periyodu" anlamında kullanıldığını söyledi.

> **Ek bilgi (derste anlatılmadı):** Öğrencinin itirazı haklı bir noktaya değiniyor: en yüksek frekanslı bileşenin periyodu, işaretteki bileşenlerin periyotları arasında en küçük olanıdır. $T_{max}$ gösterimi "$F_{max}$'a karşılık gelen periyot" anlamında bir adlandırmadır.

## 7. Elektronik Sistemler: Bozulma, Gürültü, Sensörler ve Eyleyiciler

Aradan sonra hoca ilk slayt dosyasına geçti.

### 7.1 Analog ve sayısal ses sistemleri

Slayttaki örnekte bir plak çalar vardır: analog ses doğrudan analog yükselteçlerle (amplifier) güçlendirilir ve hoparlöre verilir; arada hiçbir sayısal işlem yoktur. MP3 ve disklerde ise ses 0 ve 1'lerden oluşan sayılar olarak saklanır; çalınırken sayısaldan analoğa çevrilir, güçlendirilir ve hoparlöre verilir.

### 7.2 Sensörler ve eyleyiciler

Bir elektronik sistemin dış dünyayla iki tür bağlantısı vardır:

- **Sensör (algılayıcı):** Dış dünyadaki sıcaklık, ses gibi bir büyüklüğü alıp işlenebilir elektriksel işarete çevirir.
- **Eyleyici (actuator):** Sensörün tersidir. Sistemden çıkan veriyi alır, gerekirse analoğa çevirir ve mekanik, ışık ya da ses gibi bir fiziksel etkiye dönüştürür. Hoparlör bir eyleyicidir; 1 ve 0 bilgisinden hareket üreten step motorlar da öyle.

### 7.3 Bozulma ve gürültü

Analog sistemlerin en büyük sorunlarından biri bozulmadır (distortion). Slaytta bütün sistemlerin elektriksel işareti bir ölçüde bozduğu, örnek olarak **kırpma (clipping)**, **geçiş bozulması (crossover distortion)** ve **harmonik bozulma** verildi (ekrandan, 01:25:00). Kırpmada sinüs tepe noktalarında tam oluşamaz, düzleşir; geçişlerde de sinüsün biçimi bozulabilir. Hoca bu bozulmanın her zaman istenmeyen bir şey olmadığını, elektro gitarlardaki karakteristik tonun yükselteçteki bozulmadan yararlanılarak oluşturulduğunu ekledi.

Analog sistemlerdeki ikinci büyük sorun **gürültüdür**. Gürültü eyleyicinin ya da elektronik sistemin kendisinden gelebileceği gibi dış ortamdan da gelebilir; analog sistemler gürültüden çok etkilenir. Sayısal sistemlerde de kablolar üzerindeki 1 ve 0'lara gürültü biner, ama giderilmesi daha kolaydır: bir eşik (threshold) belirlenir, örneğin eşiğin üstü 5 V (1), altı 0 V (0) kabul edilir. Ayrıca sayısal işaretler üzerinde algoritmik düzeltmeler ve başka işlemler yapmak kolaydır. Bunlar sayısal sistemlerin avantajlarıdır.

### 7.4 Sensör performansı: hata, doğruluk ve kesinlik

Bir sensörün performansını çalışma aralığı, çözünürlüğü, hata toleransı, doğruluk (accuracy), belirsizlik (uncertainty) ve kesinlik (precision) gibi kavramlar belirler. Slayttaki tanımlar şöyledir (ekrandan, 01:30:00):

- **Hata (error):** Gerçek ya da en iyi kabul edilen değer ile ölçülen değer arasındaki farktır.
- **Doğruluk (accuracy):** Bir ölçümdeki hatanın büyüklüğünün göstergesidir; ölçümlerin hedef değere ne kadar yakın olduğunu anlatır.
- **Kesinlik/netlik (precision):** Tekrarlanabilirliğin ölçüsüdür; ölçümlerin birbirine ne kadar yakın toplandığını anlatır.

Hedef tahtası örneğinde oklar hep aynı yere ama merkezden uzağa saplanıyorsa ölçüm **kesin ama doğru değildir** (precise, but not accurate). Hoca bunu bir gerilim örneğiyle açıkladı: 4 V ölçülmesi gereken yerde ölçüm hep 5 V çıkıyorsa netlik iyidir ama doğruluk düşüktür; bu sapma aletten ya da aradaki kablodan kaynaklanabilir. Ölçümler dağınıksa hem netlik hem doğruluk düşüktür. Hem doğru hem net bir ölçüm için okumaların ölçülmek istenen değerin etrafında toplanması gerekir.

### 7.5 Sensör türleri

Dış dünyadaki değişimleri elektriksel işarete çeviren sensörler çalışma ilkesine göre dirençli (rezistif), endüktif, kapasitif, piezoelektrik, ışıkla değişen (fotorezistif), elastik ve termal olarak sınıflanır. Sensör teknolojisi özellikle mekatronik ve robotikte önemlidir. Derste geçen örnekler:

- **Dirençli termometreler ve termistörler:** Direnci sıcaklıkla değişir; bu değişimin yarattığı gerilim düşümü ya da artışından sıcaklık hesaplanır.
- **Yarı iletken (PN jonksiyonlu) sensörler:** Fotovoltaik sensörler ışıkla ürettikleri gerilimi değiştirir. Işığın varlığına ya da yokluğuna göre karar veren sensörler, örneğin telefon yüze yaklaşınca ekranı kapatan sensör, bu türdendir.
- **Kuvvet ve basınç sensörleri**, **potansiyometreler** (hareketle direnci ayarlanan), **endüktif yakınlık sensörleri**, **lazer sensörler**.
- **Anahtarlar (switch):** Açılıp kapanarak en basit biçimde varlık/yokluk bilgisi verir.
- **Opto-anahtarlar:** Lazer teknolojisinden önce farelerde çok kullanılırdı. İki kule gibi yapı arasından ışık gönderilir; aradan geçen yarıklı disk ışığı keser ya da geçirir. "Işık yok, var, yok, var" dizisinin hızından dönmenin varlığı, miktarı ve hızı bulunur.
- **Mikrofon:** En basit ses sensörüdür; ses basıncıyla elektriksel işaret değişir.

> **Ders sonrası not:** Hoca ışığa duyarlı sensörlerde "kondüktivitesi yani kapasitans değeri değişen" dedi. İletkenlik (conductivity) ile kapasitans farklı büyüklüklerdir; fotorezistif/fotoiletken sensörlerde ışıkla değişen büyüklük büyük olasılıkla iletkenlik (dolayısıyla direnç) kastedilmiştir.

### 7.6 Eyleyici türleri

Derste geçen eyleyiciler (ekrandan, 01:35:00):

- **Dirençli ısıtıcılar:** Direnç üzerinden geçen akımla ısı üretir.
- **Işık eyleyicileri:** Genel aydınlatmada akkor lambalar ve floresan lambalar kullanılır; güçleri bir watt'ın kesrinden yüzlerce watt'a kadar çıkar, kullanımı kolaydır ama yavaştır ve işaretleşme/iletişim uygulamalarına uygun değildir. **LED'ler (ışık yayan diyotlar)** içinden akım geçince ışık üretir; farklı yarı iletken malzemelerle farklı renkler elde edilir; tek tek ya da yedi parçalı gösterge (seven-segment display) gibi çok parçalı aygıtlarda kullanılır. Yedi parçalı gösterge, lojik devreler dersinden bilinen ve 1-0 bilgisini görsel hâle getiren bir eyleyicidir.
- **LCD'ler** (sıvı kristal ekranlar).
- **Solenoidler:** Elektrik uygulandığında mekanik hareket üreten, örneğin kapı kilitlerinin açılıp kapanmasını sağlayan yapılar.
- **Ölçü aletleri** (akım, gerilim ölçerler).
- **Motorlar:** Elektriksel işareti harekete çevirir; step motorlar, AC ve DC motorlar robotik ve endüstriyel uygulamalarda çok kullanılır.

## 8. Ölçüm Araçları ve Sonraki Konu

Dönem boyunca en önemli araçlardan biri **osiloskoptur**. Örneğin bir güç kaynağına bir diyot ve bir direnç bağlanmış bir devrede girişe sinüs verildiğinde çıkışta nasıl bir işaret oluştuğu osiloskopla görülür; giriş ve çıkış karşılaştırılarak devrenin giriş-çıkış ilişkisi belirlenir. Transistörlü devreler için de aynı yöntem kullanılır. Eskiden daha çok analog osiloskoplar varken artık işaretleri kaydedip inceleyebilen **sayısal osiloskoplar** da yaygınlaşmıştır. **Sayısal multimetreler** ucuzlamış ve erişilebilir olmuştur; hoca gerilim ve akım ölçebilecek bir multimetreye sahip olmanın yararlı olacağını söyledi.

Slaytlardaki kontrol sistemleri ve yükselteçlerle ilgili kısımlar op-amp konusunda ayrıntılı işleneceği için geçildi. Bir sonraki konu diyotlar, yani ilk yarı iletken yapıdır. Bunun için önce P tipi ve N tipi malzemelerin ne olduğu ve silikon üzerinde nasıl oluşturulduğu incelenecektir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:27:06): Analog bir işareti örnekleyecek bir mühendisin aklına gelmesi gereken ilk soru nedir?

> **Çözüm:** "Ne sıklıkla örnek almalıyım?", yani örnekleme frekansı $F_s$ ne olmalı? Örnekler arası aralık önemli bilgi kaçırılmadan olabildiğince geniş tutulmalıdır.

**Soru 2** (derste sözlü, 00:28:15): Örnekleri çok sık almanın ve seyrek almanın yararı ve zararı nedir?

> **Çözüm (derste verildi):** Çok sık örnek almak gerçek işarete yaklaştırır, ama daha çok hafıza kullanır (veri sığmayabilir) ve işlemek için daha çok güç ve zaman gerekir. Seyrek örnek almak hafızada daha az yer kaplar, ama veri daha az ayrıntılı olur; tepe noktaları ve hızlı değişimler kaçırılabilir.

**Soru 3** (derste sözlü, 00:46:04; ekrandan, 00:50:00): En yüksek frekanslı bileşenin yalnız tepe ve çukur noktalarından örnek alınırsa $T_s$ ile $T_{max}$ arasında nasıl bir ilişki olur? Örnekleme frekansı için hangi koşul çıkar?

> **Çözüm (derste verildi):** İki örnek arası süre yarım çevrimdir: $T_{max} = 2T_s$. $1/F_{max} = 2/F_s$ olduğundan $F_s = 2F_{max}$ bulunur; bu en kötü durumdur, dolayısıyla $F_s \geq 2F_{max}$. Sıfır geçişleri de örneklenirse $T_{max} = 4T_s$ ve $F_s = 4F_{max}$ olur.

**Soru 4** (derste sözlü, 00:48:58): İnsan sesi yaklaşık $0$–$4$ kHz arasındaysa, ses kaydı yapan bir sistemin örnekleme frekansı ne olmalıdır? İki örnek arasındaki süre ne olur?

> **Çözüm (derste verildi):** $F_{max} = 4$ kHz, dolayısıyla $F_s \geq 2 \cdot 4 = 8$ kHz. $8$ kHz'de $T_s = 1/8000 = 125\ \mu$s'dir. $16$ ya da $32$ kHz seçilirse işaret daha iyi temsil edilir ama hafıza artar.

**Soru 5** (derste sözlü, 00:35:53; ekrandan, 00:40:00): Bir sinüzoidalin periyodu $T = 1$ s, $0{,}5$ s ve $0{,}25$ s ise frekansı nedir?

> **Çözüm (derste verildi):** $f = 1/T$: sırasıyla $1$ Hz, $2$ Hz, $4$ Hz.

**Soru 6** (derste sözlü, 00:37:09): Bir çevrimin dörtte biri kadar kaymış sinüzoidalin faz farkı nedir?

> **Çözüm (derste verildi):** Bir çevrim $360^\circ = 2\pi$ rad olduğundan dörtte biri $90^\circ = \pi/2$ rad'dır. Sinüse göre bu kadar kaymış işaret kosinüstür.

**Soru 7** (derste sözlü, 00:59:39 ve 01:00:45): Hafıza hücresi 1, 2 ve 3 bit olduğunda genlik kaç seviyeye ayrılabilir?

> **Çözüm (derste verildi):** $2^n$ seviye: 1 bitte 2, 2 bitte 4 (00, 01, 10, 11), 3 bitte 8 seviye.

## Dersin Toparlaması

Bu derste bilgisayar mühendisliğinin elektronikle bağı kuruldu: meslek, 1 ve 0'ı elektronik olarak üreten yarı iletken transistörle başladı. Dış dünyanın analog, bilgisayarın ise ayrık olduğu vurgulandı ve analogdan sayısala geçişin iki adımı ayrıntılı işlendi. Önce sinüzoidal işaretin genlik, frekans ve faz parametreleri ile keyfi bir işaretin sinüzoidallerin toplamı olarak yazılabileceğini söyleyen Fourier analizi hatırlatıldı; buradan işaretin en yüksek frekansı $F_{max}$ tanımlandı ve en kötü durum incelenerek $F_s \geq 2F_{max}$ örnekleme kuralı çıkarıldı. Ardından genliğin sınırlı bitle temsil edilmesi için nicemleme anlatıldı: $n$ bit $2^n$ kuanta seviyesi verir ve hem örnekleme hem nicemleme kaçınılmaz olarak kayıp içerir.

Dersin ikinci kısmında elektronik sistemlerin dış dünyayla bağlantısı ele alındı: sensörler ve eyleyiciler, analog sistemlerde bozulma ve gürültü, sensör performansında hata, doğruluk ve kesinlik kavramları ile osiloskop ve multimetre gibi ölçüm araçları. Bir sonraki konu diyotlardır; bunun için yarı iletkenlerin yapısı ile P ve N tipi malzemelerin nasıl oluşturulduğu önceden çalışılmalıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
