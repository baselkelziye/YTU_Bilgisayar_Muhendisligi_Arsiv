# Ders 1 Genişletilmiş Notu: Veri İletişimine Giriş, Ağ Sınıflandırmaları ve OSI Referans Modeli

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Kapsamı ve Terminolojinin Önemi
- 2. İletişim, Telekomünikasyon ve Protokol
- 3. İletişimin Tarihsel Gelişimi
- 4. Veri İletişiminin Bileşenleri ve Özellikleri
- 5. Bilgisayar Ağlarının Avantajları
- 6. Bilgisayar Ağlarını Değerlendirme Ölçütleri
- 7. Standartlar: De Jure ve De Facto
- 8. Bilgisayar Ağlarının Sınıflandırılması
- 9. Topolojiler
- 10. İletim Modları
- 11. Adresleme Modelleri
- 12. Veri Akışı, Bit Hızı, Throughput, Response Time ve Jitter
- 13. OSI Referans Modeli
- 14. OSI Katmanlarının Görevleri
- 15. TCP/IP ve Diğer Modellerle Karşılaştırma
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Kapsamı ve Terminolojinin Önemi

Ders, veri iletişimi ve bilgisayar ağları konularını birlikte kapsar. Dönemin ilk yarısında OSI modelinin Physical katmanı ve ardından uzun süre Data Link katmanındaki teknikler, yöntemler ve algoritmalar işlenir; bu kısım dersin "veri iletişimi" bölümüdür. Dönemin son haftalarında ise Network ve Transport katmanlarına ait ağ teknolojileri konularına geçilir (ekrandan, 00:10:00). Session, Presentation ve Application katmanları bu dersin kapsamında ayrıntılı anlatılmaz; ağ uygulamaları ve ağ programlama gibi derslerin konusudur.

Hoca dersi bir terminoloji dersi olarak tanımladı. Her derste onlarca yeni kavram geçer ve bir kavramın Türkçeye çevirisini bilmek yetmez: kavram söylendiğinde akla gelmesi gereken bir yöntem, algoritma ya da tekniktir. Kavramların sözlük anlamı çoğu zaman veri iletişimindeki anlamından farklıdır.

> **Hocanın vurgusu:** Sınavlardaki eksiklerin önemli bir kısmı kavramların iyi anlaşılmamasından kaynaklanır. Her derse dikkatle katılmak ve anlaşılmayan kavramı sormak gerekir.

Kaynak olarak "Data Communication" ve "Computer Networks" adlı kitaplar önerildi. Temel sistemlerin çatısı 1970-1990 arasında kurulduğu için kitabın güncelliğinden çok konuları kapsaması önemlidir.

## 2. İletişim, Telekomünikasyon ve Protokol

### 2.1 İletişim

Veri iletişimi en temelde 0 ve 1'lerden oluşan bir diziyi karşı tarafa gönderme çabasıdır. Daha genel anlamda iletişim (communication), bir bilginin karşı tarafa iletilmesi ve paylaşılmasıdır. Hoca o anda öğrencilerle kurduğu iletişimi örnek verdi: ağızdan çıkan sözler, jestler ve mimikler iletilmek istenen bilgiyi taşır. İletişim metin, görüntü, video ya da ses tabanlı olabilir; bilgisayar ortamında hepsinin temeli yine 1 ve 0'dır.

### 2.2 Telekomünikasyon

Bir sınıfta olunsaydı hocanın sesi ve görüntüsü hiçbir sayısallaştırma sistemine girmeden doğrudan göze ve kulağa ulaşırdı. Ancak iletişim kurmak istenen taraflar her zaman seslenme ya da görme mesafesinde değildir. "Tele" Yunancada "uzak" anlamına gelir; telekomünikasyon uzak mesafe iletişimidir.

Trafiğin yönü farklı olabilir. O anki çevrim içi derste olduğu gibi trafik büyük ölçüde tek yönlü olabilir: hoca konuşur, görüntüsü ve ekranı izlenir, geri bildirim çok azdır. Trafik çift yönlü de olabilir; çift yönlüde iki taraf eş zamanlı ya da sıralı konuşabilir. Telefon ve televizyon ses ve görüntüyü, faks ve SMS metni ileten telekomünikasyon sistemleridir. İçerikteki veri her zaman 1 ve 0 olarak iletilir. İletim sayısal ya da analog olabilir; sayısal iletimde her bit tek tek karşıya gönderilir. Bunun ayrıntıları sonraki haftalarda işlenecektir.

### 2.3 Protokol

> **Hocanın vurgusu:** Bu derste üzerinde en çok durulacak kavram protokoldür.

Bilgisayar tabanlı veri iletişimi için iki uçta da bir donanıma ihtiyaç vardır: gönderici tarafta verici (transmitter), alıcı tarafta alıcı (receiver). Bu yetmez; iki tarafın ortak bir dilinin olması gerekir. Hoca, dersi Afrika'daki bir dilde anlatsaydı öğrencilerin derse katılacağını ama hiçbir şey anlamayacağını, buna iletişim denemeyeceğini söyledi. Anlatılanın anlaşılması için ortak ifadeler gerekir: dil, ortak jest ve mimikler. Bu ortak kurallar bütününe protokol denir.

Protokol hem donanımda (hardware) hem yazılımda (software) desteklenmelidir. Hocanın benzetmesinde konuşma dilinin donanım kısmı gırtlak ve ses üretme yapısıdır; bazı dillerdeki harfleri o dili konuşanların bir kısmı bile söyleyemez. Yazılım kısmı ise duyulan sesin anlaşılması ve ona göre davranılmasıdır: biri "yürü git" dediğinde yürüyüp gitmek, sesi yazılıma dönüştürmektir.

## 3. İletişimin Tarihsel Gelişimi

### 3.1 Yazı ve bilginin birikmesi

İnsan topluluklarının çok uzun bir geçmişi olsa da bu geçmişin büyük kısmına ait veri yoktur. Bilgi Sümerlerle, yazının kullanılmasıyla birlikte kalıcı hale gelir; tarih çağları da bununla başlar. Sözlü aktarım bilginin birikerek ilerlemesine engeldir: yazı sayesinde bilgi gelecek nesillere taşınabilmiştir. Antik dönemde İskenderiye Kütüphanesi gibi büyük yazma eser koleksiyonları oluşmuştur.

Hoca, Türklerin ilk yazılı eseri olarak Orhun Abideleri'ni andı ve Türk kültüründe destanların kulaktan kulağa sözlü aktarıldığını hatırlattı. "Söz uçar, yazı kalır": bir destan kulaktan kulağa geçtikçe ilk halinden uzaklaşır ve bambaşka bir hal alır.

> **Ders sonrası not:** Hoca Orhun Abideleri'ni "M.S. 7. yüzyıl" diye tarihlendirdi; Orhun Abideleri büyük olasılıkla 8. yüzyılın ilk yarısında (720'ler-730'lar) dikilmiştir.

Bu durum veri iletişimi için de geçerlidir: gönderilen veri ile karşı tarafa ulaşan verinin birebir aynı olmasını garanti eden teknikler kullanmak zorundayız. Hocanın örneğinde bir kişi adını söyler ama ad karşıya benzer sesli başka bir ad olarak ulaşırsa bu kabul edilemez.

### 3.2 İlk teknikler kablosuzdur

Veri iletişimi denince ilk tekniklerin kablolu olduğu, kablosuza sonra geçildiği düşünülür. Oysa uzak mesafe iletişimin ilk teknikleri kablosuzdur: duman, davul, posta güvercini ve başka kuşlar. Hoca, posta güvercinlerinin geniş bir coğrafyada mesaj taşımak için kullanıldığını anlattı: mesaj kuşun ayağına bağlanır ve gönderilir. Ancak güvercin yolda ölebilir, kaybolabilir; mesaj ulaşmayabilir.

> **Hocanın vurgusu:** Ağdaki mesajların başına da aynı şeyler gelir. Bir mesajı göndermek, onun karşıya ulaşacağı anlamına gelmez. Bu yüzden bazı durumlarda tekrar tekrar göndermek gerekir.

### 3.3 Telgraf ve telefon

Bakır kablonun kullanılmasıyla kablolu iletişim ön plana çıkmış ve telgraf yaygınlaşmıştır. Bugün medyada "telgraf gönderdi" ifadesi kalıplaşmış bir anlamda, "mesaj gönderdi" yerine kullanılır. Telefon da büyük ölçüde telgraf hatları üzerinden gelişmiştir; telgrafta, telefonda ve modern internette bakır kablo üzerinden taşınan şey elektrondur. Telefonun 1900'lerden hemen önce bulunmasıyla telekomünikasyon önem kazanmıştır.

> **Ders sonrası not:** Hoca "kablonun keşfi için bakırın keşfine ihtiyaç var, o da 1800'ler" dedi. Bakır antik çağdan beri bilinir; kastedilen büyük olasılıkla telgraf için bakır kabloların 19. yüzyılda yaygınlaşmasıdır.

## 4. Veri İletişiminin Bileşenleri ve Özellikleri

### 4.1 Beş temel bileşen

Slaytta veri iletişiminin olmazsa olmazları beş madde olarak verildi (ekrandan, 00:35:00):

- Message (mesaj): karşıya iletilecek bilgi. Metin, video, ses dosyası, görüntü ya da yalnız 1 ve 0'lardan oluşan ikili (binary) bir uygulama dosyası olabilir.
- Sender (gönderici): mesajı birinin göndermesi gerekir; mesaj kendiliğinden oluşmaz.
- Receiver (alıcı): mesajı alacak taraf.
- Medium (ortam): verinin iletildiği ortam. Bakır kablo, fiber optik kablo ya da kablosuz ortamda radyo sinyalleri olabilir.
- Protocol (protokol): IEEE gibi standart geliştiren kuruluşlarca tanımlanmış ortak kurallar.

Protokolün neden şart olduğunu hoca şöyle anlattı: karşıya bir sembol çizip gönderilmiş olsun. Gönderici, alıcı ve ortam vardır, sembol de ulaşmıştır. Ama alıcı sembolün ne anlama geldiğini bilmiyorsa, yani aralarında bir protokol yoksa buna veri iletişimi denmez.

> **Hocanın vurgusu:** Veri iletişiminin temel bileşenleri (essentials) her yıl vize ya da finalde sorulur.

Bu derste gönderici, alıcı, terminal ya da makine denildiğinde şekillerde genellikle masaüstü bilgisayar simgesi kullanılır. Kastedilen bir uç birimdir (terminal): bulaşık makinesi, cep telefonu, bilgisayar ya da akıllı saat olabilir; önemli olan haberleşme sistemini içinde barındırmasıdır.

### 4.2 Veri iletişiminin özellikleri

- Delivery (teslim): gönderilen mesaj karşı tarafa ulaşmalıdır. Hocanın örneğinde "uyudun mu" yazılıp gönderildiğinde karşıya yalnız "uyudun" ya da yalnız "mu" gitmesi veya mesajın bozulması teslim sayılmaz. Ne gönderildiyse iletişimin sonunda karşı tarafın elinde o olmalıdır.
- Accuracy (doğruluk): veri doğru formatta, doğru içerikte ve doğru sırada ulaşmalıdır. Örneğin 10 parça gönderilecekse parçalar doğru sırada iletilmelidir, çünkü alıcı onları birleştirip bir resim oluşturacak olabilir.
- Timeliness (zamanında iletim): farklı protokollerin vaat ettiği farklı iletim süreleri vardır; iletişim bu kabul edilebilir süre içinde tamamlanmalıdır. Bir mesajlaşma uygulamasında mesajın üç gün sonra ulaşması kabul edilemez. Hoca kargo benzetmesi yaptı: aynı şehir içinde verilen bir siparişin on günde teslim edilmesi zaman kısıtını sağlamaz; yoğunluk önceden bilinen bir durumdur. Veri iletişiminde de yoğunluk olur; Network katmanında bununla başa çıkma teknikleri işlenecektir.

## 5. Bilgisayar Ağlarının Avantajları

- Resource sharing (kaynak paylaşımı): kendi ekran kartı yetmeyen biri modelini bulut ortamında eğitir. Bölümde hoca odalarında genellikle yazıcı yoktur; bütün hocalar çıktılarını bölümdeki tek yazıcıya gönderir (ekrandan, 00:40:00). Bu, bir bilgisayar ağının içinde olunduğu için mümkündür.
- Bilgi paylaşımı: gönderilen verinin boyutundan, şeklinden ve tipinden bağımsız olarak karşıya doğru iletilmesi.
- Load balancing / load sharing (yük dengeleme): dağıtık sistemlerde sık karşılaşılan kavramdır. Örneğin yalnız bir ülkede bir anda milyonlarca kişi aynı videoyu izlemek isterse, yük sunuculara dağıtılır; bazı sunucular kullanıcıya daha uzak olsa bile yük paylaşımı için kullanılabilir.
- Reliability (güvenilirlik): bir mesajlaşma uygulamasından gönderilen mesajın ulaşacağına duyulan güven ile kargoya verilen bir paketin ulaşacağına duyulan güven karşılaştırıldığında bilgisayar ağlarının güvenilirliği daha yüksektir. Hocanın örneğinde kargoyla gelen çay bardakları kırık gelebilir; dijital veri ise doğru ulaşır.
- Ekonomiklik ve uzaktan gerçek zamanlı iletişim: farklı şehirlerdeki kişiler hocanın konuşmasını, görüntüsünü ve ekranını neredeyse eş zamanlı izleyebilir; ağ zayıfsa iletişim kesintili olabilir.

## 6. Bilgisayar Ağlarını Değerlendirme Ölçütleri

Slayttaki ölçütler şunlardır (ekrandan, 01:05:00 ve 01:10:00):

```text
Performance
  - Transmit time
  - Response time
QoS
  - Circuit-switched (Synchronous) -> Bit rate, Min Error Rate, Transmission Rate
  - Packet-switched (Asynchronous) -> Maximum Packet Size, Mean Packet Transfer Rate,
                                      Mean Packet Error Rate, Jitter, Mean Packet Transmit Delay
Reliability/Availability
  - MTBF - Mean Time Between Failure
  - Restoring Time
  - 5-9 -> 99,999%
Security
Scaleable
Adaptable
  - Software, Hardware
```

### 6.1 Performans

Transmit time, verinin gönderilmeye karar verildiği andan itibaren gönderilmesinin ne kadar sürdüğüdür. Response time, veri karşıya iletildikten sonra karşı tarafın veriyi doğru ya da hatalı aldığını bildiren bir yanıtın dönmesine kadar geçen süredir.

### 6.2 Hizmet kalitesi (QoS)

Devre anahtarlamalı (circuit-switched) ağlarda gönderilen bitlerin ne kadarının ulaştığı ve ne kadar hata yapıldığı ölçülür; bunun için çeşitli hata hesaplama teknikleri vardır. Paket anahtarlamalı (packet-switched) ağlarda başka ölçütler kullanılır. Her iki ağ türü de ileride işlenecektir.

### 6.3 Güvenilirlik ve 5-9 kuralı

Arızalar arasındaki ortalama süre (MTBF) ve arızanın giderilme süresi (restoring time) için eşik değerler vardır; bunların altında kalan ağ güvenilir ya da kullanılabilir sayılmaz. Bir ağın güvenilir sayılması için gönderilen bitlerin $\%99{,}999$ oranında başarıyla iletilmesi beklenir; buna 5-9 kuralı denir.

Bu oran çok yüksek görünür, ama hoca onu bit bazında hesapladı:

- Hata oranı: $1 - 0{,}99999 = 10^{-5}$.
- Ortalama hatasız gönderilen bit sayısı: $1/10^{-5} = 100.000$ bit, yani 100 kilobit.
- Bayta çevirme: $100.000 / 8 = 12.500$ bayt, yaklaşık 12,5 KB.

Yani yaklaşık 12 KB veri hatasız gönderildikten sonra bir bit hatalı gider. Bir fotoğrafın birkaç megabayt, sıkıştırılmış bir dosyanın gigabaytlar boyutunda olduğu düşünülünce bu, sık rastlanan bir hatadır. Üstelik paketler 80 bit, 100 bit gibi boyutlardadır ve tek bir bitin hatalı olması bile bütün paketin yeniden gönderilmesini gerektirir.

> **Ders sonrası not:** Hoca sonucu "12 kilobayt" diye verdi, sonra "kabaca yuvarlayalım, her 15 kilobaytta bir bitlik hata" dedi. Hesabın sonucu yaklaşık 12,5 KB'tır (python ile doğrulandı).

Kullanıcının bir mesajın ulaşacağına güveni yüzde yüze yakındır, ama arka planda iş böyle yürümez. "Merhaba" mesajı yolda bozulup "marhaba" olarak ulaşabilir ya da hiç ulaşmayabilir. Alıcı tarafta kontrol yapılır, hatalı ya da eksik alım tespit edilince mesaj yeniden gönderilir; bu, karşıda doğru mesaj oluşana kadar tekrarlanır. Saniyenin altındaki sürelerde gerçekleştiği için kullanıcı hiç hata yokmuş gibi algılar.

### 6.4 Güvenlik, ölçeklenebilirlik ve uyarlanabilirlik

Ağlar güvenlik performanslarına göre de değerlendirilir. Bazı ağlar yeni bilgisayarların katılımına kolayca olanak tanırken bazılarının protokolleri buna izin vermez; bir bilgisayar ağdan koptuğunda durumun ne kadar hızlı telafi edildiği de bir ölçüttür. Uyarlanabilirlik (adaptable), yazılım ve donanım yapılandırmalarının uyumudur: bir donanım belki 30 protokolü destekler, karşı taraftaki donanım bambaşka olabilir; ikisinin üzerinde ortak bir protokol çalışıp çalışamayacağı önemlidir.

## 7. Standartlar: De Jure ve De Facto

### 7.1 De jure standartlar

Standart belirlemek için kurulmuş bir kuruluşun üyeleri (örneğin bilgisayar sektöründe çalışan büyük firmaların temsilcileri) bir masa etrafında toplanır, fikir alışverişi yapar ve bir standart üzerinde anlaşır. Herkes kendi ürününde bu standardı kullanmayı kabul eder. Bu tür standartlara de jure standart denir; hoca "jüri" benzetmesi yaptı. Bu derste genel olarak ISO, ITU ve IEEE standartlarına bakılacaktır; TSE'nin de standartları vardır.

### 7.2 De facto standartlar

Bir firma bir ürünü kendi bildiği gibi geliştirir; ürün yaygınlaşır ve onunla birlikte çalışmak isteyen herkes ona uyum sağlamak zorunda kalır. Böyle hayatımıza girmiş standartlara de facto standart denir. Hocanın örnekleri:

- QWERTY (Q) klavye dizilimi: daktilo döneminde bir üreticinin belirlediği dizilim, bugün bütün bilgisayarlarda kullanılır.
- VHS: analog video kasetlerindeki video formatı.
- PDF: bir firmanın, belgenin her bilgisayarda aynı görünmesi için geliştirdiği belge tipi. Eskiden aynı kelime işlemci dosyası farklı bilgisayarlarda açılınca şekiller kayardı; bugün başka programlar da PDF üretebilir ama standart bir firmadan yayıldığı için de facto sayılır.
- Erkek gömleklerinde düğmelerin sağda, kadın kıyafetlerinde solda olması: giyim firmaları bir araya gelip karar vermemiştir, ama bütün üreticiler böyle üretir.

## 8. Bilgisayar Ağlarının Sınıflandırılması

İlk bilgisayar ağları 1970'lerin başında ARPANET ile başlamıştır (ekrandan, 01:20:00). Mikroişlemciler ve C gibi programlama dilleriyle karşılaştırıldığında bilgisayar ağları hayatımıza biraz daha geç girmiştir.

### 8.1 İletim tekniğine göre

- Broadcast: bir gönderen, N alıcı vardır. Hoca, çevrim içi derste yalnız kendisinin konuştuğu, öğrencilerin izlediği durumu bu yapıya benzetti; öğrenciler isterse konuşabildiği için Zoom'un yapısı aslında tam olarak böyle değildir.
- Peer-to-peer (P2P): bir gönderen, bir alıcı vardır.

### 8.2 Boyuta göre

Slayttaki sınırlar (ekrandan, 01:20:00):

| Ağ türü | Açılım | Kapsam |
|---|---|---|
| PAN | Personal Area Network | < 10 m |
| LAN | Local Area Network | < 100 m - 200 m |
| CAN | Campus Area Network | < 1-5 km |
| MAN | Metropolitan Area Network | şehir/ilçe ölçeği |
| WAN | Wide Area Network | en büyük ölçek |

- PAN: kurulabilecek en küçük ağlardır. Telefon ile akıllı saat arasındaki bağlantı, telefondan açılan hotspot'a bağlanan bir bilgisayar ya da USB üzerinden internet paylaşımı örnektir. Kablolu ya da kablosuz olabilir.
- LAN: evdeki birden fazla cihazın bağlı olduğu ağ gibi düşünülebilir. Servis sağlayıcıdan internet alınır, ev içi ağ bir modemle kurulur. Modeme kablolu ve kablosuz cihazlar, IoT ile birlikte akıllı ampuller, akıllı prizler gibi onlarca cihaz bağlanabilir. Her cihaza mantıksal ağ adresini modemdeki DHCP sunucusu atar.
- CAN: birden fazla LAN'ın bir araya gelmesiyle oluşur. Şirketlerde, örneğin yüzlerce bilgisayarın bulunduğu bir binada kurum içi uygulamalara kurum ağı üzerinden erişilmesi buna örnektir. Kurum dışına çıkmadan kurum içindeki bütün bilgisayarlar haberleşebilir; kampüs ağları da böyledir.
- MAN: içinde bir ya da birden fazla servis sağlayıcının bulunduğu, şehirlerin altyapısını oluşturan ağdır. İnternet servis sağlayıcılarının santralleri vardır ("santral" Fransızcadır, İngilizcesi "central", yani merkez). Hoca burada büyük şehirleri değil, daha çok küçük şehir ya da ilçe ölçeğini kastetti. <!-- BELİRSİZ: Hoca MAN'dan sonra ülke ölçeğinde kullanılan, düzenlemelerle yönetilen bir ağ türünden de söz etti; altyazıda adı net değil (büyük olasılıkla "Regional Area Network"). -->
- WAN: dünyanın herhangi bir yerindeki biriyle iletişimi sağlayan en büyük ağdır. İnternet özelleşmiş bir WAN'dır; WAN, birçok bölgesel ağın, CAN'ın ve LAN'ın birleşmesinden oluşur. <!-- BELİRSİZ: Hoca WAN için bir mesafe sınırı söyledi ("bin kilometre" gibi); altyazıda cümle bozuk, slaytta bu kısım okunmadı. -->

Hoca farklı ağ boyutlarının erişebildiği hızları gösteren bir grafik de gösterdi; grafik yaklaşık 2016 yılına ait olduğu için bugün çok daha yüksek hızlara erişilebildiğini belirtti. LAN'lar farklı donanım ve yazılım protokol desteklerine göre farklı hızlarda kurulabilir. Genellikle ev içi modemle kurulan iletişimin hızı, modemle santral arasındaki iletişimin hızından yüksektir. WAN'da da bugün 1 Gbps'in çok üstünde hızlara ulaşılmıştır.

## 9. Topolojiler

Topoloji, ağdaki terminallerin birbirine nasıl bağlandığını gösteren yapıdır. Slaytta altı topoloji sayıldı (ekrandan, 01:25:00): Bus, Star, Tree, Ring, Mesh, Hybrid. Buradaki bağlantı tipleri kablolu ağlar içindir; kablosuz ağlarda bağlantı radyo frekansları üzerinden kurulur.

### 9.1 Bus topolojisi

Bakır ya da fiber optik bir hat vardır ve her terminal bu hatta bağlıdır. Terminaller birbiriyle iletişim kurabilecek durumdadır ama istedikleri an hattı kullanamazlar. Ağı yöneten bir ya da birden fazla primary cihaz olabilir; geri kalan secondary cihazlar primary'nin yönlendirmesi ölçüsünde iletişim kurar. Yoksa iki cihaz aynı anda veri göndermeye kalkınca collision (çarpışma) oluşur: veri hatta çarpışır, karşıya başarılı iletilemez ve hat bir süre kullanılamaz hale gelir.

Bus topolojisinin dezavantajı, kablo bir noktadan koptuğunda ağın ikiye bölünmesidir; kopma noktasının öbür tarafındaki cihazlara artık mesaj gönderilemez.

### 9.2 Star topolojisi

Ağda switch ya da hub gibi bir aktif eleman vardır ve her terminal tek tek bu elemana bağlıdır. 30 terminal bağlıysa elemandan 30 kablo çıkar.

### 9.3 Tree topolojisi

Star topolojisinin kademeli (cascade) uygulanmasıdır: aktif elemanlar birbirine de bağlanarak daha büyük bir ağ oluşturulur. Hocanın örneği: bir switch'e en çok 50 bilgisayar bağlanabiliyorsa 51. bilgisayar bağlanamaz. Bir porta yeni bir switch bağlanırsa ilk switch'te 49, ikinci switch'te 50 bilgisayar olur ve $49 + 50 = 99$ makinelik bir ağ elde edilir.

### 9.4 Ring topolojisi

Bus topolojisine çok benzer ama hat bir halka oluşturur; halka bir noktadan kesilirse bus topolojisi elde edilir. Kablo bir noktadan koptuğunda veri halkanın öbür yönünden gönderilebilir. Bu yüzden bus topolojisine göre daha avantajlıdır.

### 9.5 Mesh topolojisi

Her terminal ağdaki bütün diğer terminallere kabloyla bağlıdır (ekrandan, 01:30:00). 50 cihazlı bir ağda her cihazdan 49 kablo çıkar ve her cihazın ağ kartının bu kadar kabloyu destekleyebilmesi gerekir. Kablolama çok karmaşıktır. En büyük avantajı, herhangi bir bağlantı koptuğunda diğer bilgisayarların iletişiminin etkilenmemesidir; en kötü durumda veri bir başka cihaz üzerinden bir atlamayla (hop) gönderilir. Mesh yapısı daha çok küçük ölçekli yapılarda, örneğin bir anakartın üzerindeki birimlerin birbirleriyle hızlı haberleşmesi için ayrı ayrı yollar tanımlanmasında karşımıza çıkar.

> **Ders sonrası not:** Hoca kablo sayısını "50 x 49" diye verdi. Her kablo iki cihaz arasında ortak olduğundan farklı kablo sayısı $50 \cdot 49 / 2 = 1225$'tir; $50 \cdot 49 = 2450$ ise kablo uçlarının (port) toplam sayısıdır (python ile doğrulandı).

### 9.6 Hybrid topoloji

Birden fazla farklı topolojinin bir arada kullanılmasıdır. Slayttaki örnekte bir ring topolojisinin bir elemanı üzerinden tree topolojisine, tree topolojisinin bir elemanı üzerinden de bus topolojisine bağlanılmıştır. İki topolojide birden çalışan geçiş elemanının donanımsal olarak her ikisini de desteklemesi gerekir.

## 10. İletim Modları

- Simplex: tek bir gönderici veriyi iletir, karşı taraf yanıt vermez; monolog gibidir. Klasik mouse hareketini algılayıp bilgisayara gönderir, bilgisayarın mouse'a veri göndermesi beklenmez. Marketteki barkod okuyucu da barkod numarasını bilgisayara iletir, tersi beklenmez.
- Half-duplex: iki taraf da konuşabilir ama aynı anda konuşamaz; biri gönderirken diğeri onun bitirmesini bekler. Kablolu yapılarda gönderme ve almanın tek bir hat üzerinden yapıldığı durumlarda görülür. Kablosuz örneği telsizdir: tuşa basan kişi o frekansta yayın hakkına sahip olur, frekansı dinleyen bütün telsizler onu duyar. Konuşmanın bittiği bazı telsizlerde bir sinyalle bildirilir, bazılarında kişinin "tamam" demesi gerekir. İki taraf aynı anda tuşa basarsa havada çarpışma olur ve hiçbiri anlaşılmaz.
- Duplex (full-duplex): bir taraf veri gönderirken diğeri de aynı anda gönderebilir. Telefon görüşmesinde iki tarafın sesi aynı anda iletilir; günümüz bilgisayar ağları da böyledir.

## 11. Adresleme Modelleri

Slayttaki adresleme modelleri ve örnekleri (ekrandan, 01:40:00):

| Model | Slayttaki örnek |
|---|---|
| Broadcast | TV |
| Multicast | Stream Video |
| Anycast | DNS |

Hoca bunlara sözlü olarak Unicast'i de ekledi.

- Broadcast: bir gönderici, N alıcı vardır. Bir TV kanalı belirli bir frekanstan yayın yapar; izlemek isteyen o frekansı açar. Kanal açılmasa bile yayın çanak antene kadar gelir. Herkes izleyebilir, izin almaya gerek yoktur; alıcının göndericiye yanıt vermesi de pek söz konusu değildir.
- Multicast: broadcast'e benzer ama veri yalnız abone olan kullanıcılara gönderilir. Bir canlı video yayını, bilgisayar ağa bağlı olsa bile kullanıcıya kendiliğinden gelmez. Kullanıcı yayının bağlantısına tıkladığında yayıncıya bir talep gider, yayıncı kullanıcının IP adresini listesine ekler ve veriyi listesindeki bütün adreslere gönderir.
- Anycast: hoca bunu DNS üzerinden örnekledi ve bir IP grubunu alt gruplara ayırıp "bu gruptaki terminallere veriyi gönder" demeye benzetti; ayrıntısının DNS ve IP konuları işlenirken anlaşılacağını söyledi. <!-- BELİRSİZ: Altyazıda bu kısım "Nyquist" diye bozulmuş; slayta göre konu Anycast'tir. Hocanın anycast tanımı altyazıdan tam çıkmıyor. -->
- Unicast: bir gönderici, bir alıcı vardır. Alıcı, gönderilen verinin içinde yazan adrestir. Mektup gibidir: üzerinde göndericinin ve alıcının adresi yazar ve tek bir kişiye iletilir.

> **Ek bilgi (derste anlatılmadı):** Anycast'te aynı adresi birden fazla sunucu paylaşır ve paket bu sunuculardan genellikle ağ açısından en yakın olanına iletilir. Kök DNS sunucularının dünyanın birçok yerinde aynı adresle hizmet vermesi bunun bilinen örneğidir. Yani anycast'te veri gruptaki herkese değil, gruptan bir alıcıya gider.

> **Hocanın vurgusu:** Multicast ile broadcast arasındaki fark sınavda mutlaka sorulur. Anycast'in nasıl çalıştığı ve "aşağıdakilerden hangisi anycast'e örnektir" türü sorular da mutlaka gelir.

## 12. Veri Akışı, Bit Hızı, Throughput, Response Time ve Jitter

Slaytta bu bölüm şu maddelerle verildi (ekrandan, 01:45:00 ve 01:50:00): Symmetric, Asymmetric; bps (bit-ps), Bps (Byte-ps); Kilo (k), Mega (M), Giga (G), Tera (T), Peta (P), Exa (E), Zetta (Z) ve Yotta (Y); Throughput, Response time, Jitter.

### 12.1 Simetrik ve asimetrik iletim

İletimde önemli soru şudur: bir taraf veriyi ne yoğunlukta gönderiyorsa karşı taraf da benzer yoğunlukta mı gönderiyor? Bir taraf yalnız ses ya da metin gönderiyor ya da yalnız "aldım" bilgisini dönüyorsa iletim asimetriktir. Görüntülü görüşmede iki tarafın da görüntüsü ve sesi karşıya gider; bu iletim simetriktir.

### 12.2 bps ve Bps

Küçük b ile yazılan bps "bit per second", büyük B ile yazılan Bps "byte per second" demektir. Veri iletişiminde hesaplar bit bazındadır; saniyede gönderilen veri 8 Gbps, 15 Mbps gibi ifade edilir. Bayt daha çok depolamayla ilgili durumlarda kullanılır: RAM için "16 gigabit" değil "16 gigabayt" denir. Slaytta öneklerin hepsi büyük harfle yazılırken kilonun küçük k ile yazıldığı vurgulandı; hoca bunun Kelvin'i gösteren büyük K ile karışmaması için olduğunu söyledi.

> **Ek bilgi (derste anlatılmadı):** SI sisteminde kilo öneki küçük "k" ile yazılır; büyük "K" bir önek değil, sıcaklık birimi kelvinin simgesidir. Mega ve daha büyük önekler büyük harfle yazılır.

### 12.3 Throughput

Hoca kavramı bir soruyla açtı: "Karşı tarafa 100 MB veri göndermek için kaç MB veri göndermem lazım?"

Veri 1 MB'lık parçalarla gönderilsin. Bir parça hatalı ulaşırsa alıcı onu tekrar ister, gönderici 1 MB daha gönderir; toplamda 100 yerine 101 MB gönderilmiş olur. Bir parça yine hatalı gider, biri hiç ulaşmaz, birinin başına başka bir şey gelir. Sonunda karşı tarafta yine 100 MB oluşur ama gönderici örneğin 150 MB'lık trafiğe yol açmıştır. Gönderilen miktar ile alıcının elinde oluşan miktar birbirine yakınsa throughput yüksek, uzaksa throughput düşüktür.

Kablosuz ağda kaynaktan uzaklaştıkça throughput düşer. Modeme yakınken bağlantı seviyesi tamdır ve 100 MB için örneğin 102 MB gönderilir. Modemden uzaklaşınca sinyal zayıflar (attenuation), hatalı iletim olasılığı artar ve 100 MB için 150 MB göndermek gerekebilir. Yani modemden uzaklaşınca gönderme hızı yavaşlamaz; hata arttığı için throughput düşer. Hoca, sinyalin zayıf çektiği bir bodrum katta mobil veri kotasının beklenenden çok daha hızlı bitmesini de bu duruma örnek verdi.

> **Hocanın vurgusu:** Throughput bu ders boyunca çok kullanılacak bir kavramdır; bazı durumların sebebi olarak "throughput'un düşük olması" gösterilecektir.

### 12.4 Response time

Gönderici tarafta verinin gönderilmesi için geçen süre, verinin yolda geçirdiği süre, karşı tarafın hata olup olmadığını değerlendirmesi ve yanıtın göndericiye dönmesi response time'a dahildir. Response time ne kadar düşükse bağlantı o kadar hızlıdır.

### 12.5 Jitter

Ağdaki sıkışıklık, tıkanıklık ve rotalama sorunları yüzünden veri beklenen ya da ortalama süreden sapmayla, daha geç iletilebilir; buna jitter denir. Rotalama algoritmaları jitter'ı göz önünde bulundurarak farklı rotalar önerebilir; her zaman tek bir rota yoktur.

## 13. OSI Referans Modeli

### 13.1 Modelin niteliği

İletişim protokoller üzerinden yürür ve bu protokoller kategorilere ayrılıp katmanlandırılır. Bunun için geliştirilmiş referans model OSI referans modelidir. "Referans" denmesinin sebebi, modelin hiçbir zaman olduğu gibi hayata geçirilmemiş olmasıdır: hiçbir ağ kartında haberleşme birebir OSI'ye göre yapılmaz. Ancak katmanlı yapısı çok iyi bölünmüştür; anlaşılması, anlatılması ve öğrenilmesi kolaydır. Bu yüzden katmanlı yapı nerede öğretilirse öğretilsin OSI üzerinden anlatılır. Günümüzde kullanılan TCP/IP gibi katmanlı modeller OSI'nin katmanlarını farklı şekillerde gruplar.

Slaytta modelin kaynağı "ISO - 1984" ve "De Jure" olarak verildi (ekrandan, 02:05:00). Model, ağ kartı geliştiren ve ağla ilgili iş yapan şirketlerin temsilcilerinden oluşan bir kurulca geliştirilmiş de jure bir standarttır. Açık, esnek ve farklı yapılarla birlikte kullanılabilir. İlk ağların kurulmasının üzerinden 10-15 yıl geçtiği ve veri iletişiminin nasıl olması gerektiği iyi kavrandığı için güçlü (robust) ve dinamik bir yapı ortaya çıkmıştır.

> **Ders sonrası not:** Hoca girişte ve bu bölümün başında OSI'yi "IEEE'nin modeli" diye andı, ardından "ISO tarafından" diye düzeltti. Slaytta da "ISO - 1984" yazıyor; OSI referans modeli ISO'nun standardıdır.

> **Hocanın vurgusu:** Modeller anlatılırken anlatılan algoritma ve teknikler gerçek hayatta kullanılan tekniklerdir. OSI yalnızca bu teknikleri kategorilere ayırır; en iyi kategorilendirme sistemi olarak OSI kabul edilir.

### 13.2 Yedi katman ve veri akışı

OSI yedi katmandan oluşur: 7 Application, 6 Presentation, 5 Session, 4 Transport, 3 Network, 2 Data Link, 1 Physical.

Hoca akışı bir örnekle anlattı. A terminalindeki bir mesajlaşma uygulaması B'ye metin tabanlı bir mesaj gönderecek olsun. Mesaj Application katmanından Presentation katmanına iner; orada gereken işlemler yapılır, önüne bir bilgi eklenir ve alt katmana verilir. Session, Transport ve Network katmanlarında da işlemler yapılıp önüne birer bilgi eklenir. Data Link katmanında hem önüne (header) hem arkasına (trailer) bilgi eklenir. En son Physical katmanda veri karşıya iletilir. B tarafında veri katmanlardan yukarı doğru geçer ve Application katmanında mesaj görünür.

### 13.3 Ara düğümler (hop)

A ile B aynı ağda olmayabilir; örneğin hibrit bir yapıda farklı LAN'larda olup internet üzerinden birbirine erişebilirler. Veri karşıya ulaşmak için başka cihazlardan geçer. Hocanın örneğinde bir şehirden başka bir şehre gönderilen veri önce yerel santrale, oradan güzergahtaki başka şehirlerin santrallerine, en son hedef şehrin santraline ve oradan alıcıya gider. Her ara cihazın kendi Physical, Data Link ve Network katmanı vardır; her geçişe hop denir (ekrandan, 02:10:00).

Slayttaki şekil şöyledir (ekrandan, 02:10:00):

```text
        A                                                    B
Application Layer  ---------- Peer to peer ----------  Application Layer
    7-6 Interface                                          7-6 Interface
Presentation Layer ---------- Peer to peer ----------  Presentation Layer
    6-5 Interface                                          6-5 Interface
Session Layer      ---------- Peer to peer ----------  Session Layer
    5-4 Interface                                          5-4 Interface
Transport Layer    ---------- Peer to peer ----------  Transport Layer
    4-3 Interface    +- ara düğümler -------------+        4-3 Interface
Network Layer        | Network       Network      |    Network Layer
    3-2 Interface    | Data Link     Data Link    |        3-2 Interface
Data Link Layer      | Physical      Physical     |    Data Link Layer
    2-1 Interface    +----------------------------+        2-1 Interface
Physical Layer  ------ fiziksel bağlantı ---------->   Physical Layer
```

Alt üç katman her hopta devreye girer: A'nın Data Link katmanı aslında nihai alıcı olmayan ara düğümün Data Link katmanıyla konuşur, veri tamamen ara düğüme ulaştıktan sonra o düğüm bir sonrakine gönderir. Transport, Session, Presentation ve Application katmanları ise doğrudan B ile bağlantı varmış gibi, peer-to-peer haberleşiyormuş gibi davranır.

Hoca burada, dünyadaki herhangi iki insanın birbirine en fazla birkaç tanıdık zinciriyle bağlı olduğunu söyleyen bir sosyoloji kavramından söz etti ve internette de verinin az sayıda hopla iletilmeye çalışıldığını, "30-40 hop gibi büyük rakamlar canlanmasın" diye bunu anlattığını belirtti.

> **Ders sonrası not:** Hoca bu kavramı "en fazla 5 hop" diye verdi. Bilinen adı büyük olasılıkla "altı derece ayrılma" (six degrees of separation) kuramıdır. İnternette iki uç arasındaki gerçek hop sayısı ise büyük olasılıkla çoğu zaman 5'ten fazladır (onlu sayılarda); hocanın amacı sayının yüzlerce olmadığını vurgulamaktı.

### 13.4 Katman grupları

- User support katmanları: Application, Presentation, Session.
- Servis katmanı: Transport.
- Network support katmanları: Network, Data Link, Physical.

### 13.5 Encapsulation

Slayttaki ilk madde: "Each layers add a header package." (ekrandan, 02:15:00). Her katman bir üst katmandan aldığı paketin önüne bir header ekler. Data Link katmanı yalnız hata kontrolünde kullanılmak üzere sonuna bir de trailer ekler. Bu yapıya encapsulation denir. 7. katmanda alınan veriye her katmanda bir header eklenir; 2. katmanda hem header hem trailer eklenir; Physical katman veriyi 1 ve 0 olarak bit bazında karşı tarafın Physical katmanına iletir. Alıcı tarafta katmanlar, matruşka bebekleri gibi kutuları teker teker açarak en içteki mesaja ulaşır.

## 14. OSI Katmanlarının Görevleri

### 14.1 Physical katman

Bit dizilerinin gönderici ile alıcı arasında peer-to-peer iletimini sağlar. Buradaki eş nihai alıcı olmayabilir: A, B'ye gönderirken A'nın Physical katmanı aradaki ilk düğümün Physical katmanıyla konuşur. Genel özellikleri:

- Veri elektromanyetik dalgalar üzerinden iletilir.
- Paketlerin yönü (A'dan B'ye mi, B'den A'ya mı) önemlidir.
- Analog iletimde sinyalin genliği, dalga boyu, faz farkı ve frekansı verinin içeriğini taşır.
- Bağlantının başlaması ve bitmesi için ayrıca sinyaller gönderilir.

Ayrıntılar sonraki haftalarda işlenecektir.

### 14.2 Data Link katmanı

Slayttaki maddeler (ekrandan, 02:20:00):

```text
- Extract/divide frames from the messages.
- Send frames to receiver side in an order.
- Using acknowledgment (ACK) info;
    - In case of an error,
    - In case of not receive the package,
    - Re-transmission
- Add header and trailer data to frames.
    - To determine the starting and ending points of the frame.
- Header includes;
    - Sender address,
    - Receiver address,
    - Order info
```

Data Link katmanı üst katmandan aldığı mesajı parçalara bölerek frame'ler üretir. Hocanın örneğinde 100 KB'lık bir mesaj 10'ar KB'lık 10 frame'e bölünür; alıcının Data Link katmanı bu frame'leri birleştirip yeniden 100 KB'lık mesajı oluşturur. Frame'lerin sırayla gönderilmesi ya da sırasız geldiyse sıralanması da bu katmanın işidir.

Bu katman ACK (acknowledgement) bilgisini karşıya iletir; gönderici de karşıdan belli bir süre içinde ACK bekler. Gönderilen frame hatalı mı gitti, hiç mi gitmedi, hatasız mı ulaştı ya da başka bir sebeple yeniden mi gönderilmesi gerekiyor; bunlar Data Link katmanında belirlenir. Frame'in mantıksal olarak nerede başlayıp nerede bittiğini gösteren başlangıç ve bitiş bitleri vardır. Header'da gönderici ve alıcı adresi ile frame'in sıra numarası bulunur; trailer'da hata kontrolü ve düzeltmesi için üretilen bir kod bulunur.

Genel görevleri:

- Verinin düğümden düğüme, sonunda hatasız iletilmesi. Arada hatalar olabilir; hata kontrol teknikleri hatayı yakalar, hata düzeltilir; Data Link katmanının görevi bittiğinde veri hatasız iletilmiş olmalıdır.
- Donanım düzeyinde adresleme: MAC (Media Access Control) adresleri header'a yerleştirilir.
- Ağdaki elemana erişimin ve gelen verilerin önceliklendirilmesinin kontrolü.
- Akış kontrolü: ACK alıp vermenin yanında "şu an çok yoğunum, gönderme", "çok hızlı gönderiyorsun, yavaşla", "17 mesaj aldım, 18.'yi bekliyorum" gibi akışı yönlendiren mesajlaşmalar.
- Hata kontrolü (error handling): mesajın aslında ne olması gerektiğini karşıya söyleyen bir hata kontrol bloğu gönderilir; alıcı mesajın hatalı gelip gelmediğini bununla anlar.
- Gönderim frekansının ve senkron ya da asenkron çalışmanın belirlenmesi.

LAN'larda Data Link katmanı Logical Link Control (LLC) ve Media Access Control (MAC) olmak üzere iki alt katmandan oluşur; ikisi de IEEE 802 projesinin kollarıdır. Data Link katmanında gönderici ile alıcı aynı ağdadır: yalnız bir sonraki hopa kadar göndermekten sorumlu olunur, sonraki hopların Data Link katmanlarıyla muhatap olunmaz.

### 14.3 Network katmanı

Data Link katmanında frame denen veri birimine Network katmanında paket (package) denir; hoca ilerleyen derslerde buna datagram da diyeceğini belirtti. Network katmanı paketlerin doğru bir rota üzerinden karşıya başarıyla iletilmesinden sorumludur. A'dan B'ye 30 farklı rota olabilir; hangisinden gidileceğine farklı ağlar üzerinden atlayan bir yol planlamasıyla karar verilir. Rotalama için gereken veriler router (yönlendirici) adlı ağ elemanlarındaki routing tablolarında tutulur.

Anahtarlama (switching) bağlantılı (connection-oriented) ya da bağlantısız (connectionless) olabilir. Telefon altyapısındaki gibi A ile B arasında fiziksel olarak sürekli, yalnız bu görüşmeye ayrılmış bir hat kurulabilir. Ya da bağlantı kurulmaz; paketin hangi rotadan gittiğinden bağımsız olarak karşıya en uygun koşullarda ulaşması istenir. Bu karar Network katmanında verilir.

Data Link katmanında donanım düzeyinde adresleme vardı; Network katmanında mantıksal (logical) adresleme vardır. Bu adres, ilerleyen haftalarda görüleceği gibi IP (Internetworking Protocol) adresidir. Slayttaki maddeler (ekrandan, 02:30:00):

```text
- Address must be different from DLL's addresses.
    - Logical Address
- Data transfer occurs between the source and the destination.
- General functions of the Network Layer;
    - Source to Destination packet delivery
    - Logical addressing
    - Routing
    - Address transformation
        - Between logical and physical addresses
    - Multiplexing
        - Multiple physical connections on a single network connection at the same time
```

Adres dönüşümü, Data Link katmanındaki donanım adresi ile Network katmanındaki mantıksal IP adresinin eşlenmesidir. Multiplexing, ağdaki her cihaza ayrı bir kanal ayrılamadığı için santraller arasında çoğullayıcılarla birden çok bağlantının tek bir ağ bağlantısı üzerinden aynı anda taşınmasıdır.

### 14.4 Transport katmanı

Network katmanındaki paketlerin birleşmesiyle veri oluşur. Üst katmanlarda veriye header'lar eklenmiş ama veri parçalanmamıştı; veri ilk kez Transport katmanında parçalanarak aşağı verilir. Transport katmanındaki her veri parçasına segment denir.

Bu katman bilgisayarlar arasında değil, uygulamalar arasında peer-to-peer haberleşme sağlar. Bunun için ek bir adresleme mekanizması kullanılır: her makinenin bir IP adresi olduğu gibi, makinedeki uygulamalara özel port bilgisi vardır. Uygulamaya ait portlardan veri gönderip alma, servis erişim noktaları (service access point) üzerinden port ve soketlerle yapılır. Segmentlere sıra numarası header olarak eklenir; alıcının Transport katmanı segmentler sırasız gelse bile onları doğru sırada birleştirerek bütünü oluşturur. Transport katmanı bağlantılı (connection-oriented) ve bağlantısız (connectionless) servislerin nasıl çalışacağını düzenler; bunlar ileride bir hafta boyunca işlenecektir.

Veri birimlerinin özeti:

| Katman | Veri birimi |
|---|---|
| Data Link | frame |
| Network | paket (package/datagram) |
| Transport | segment |

### 14.5 Session katmanı

Slayttaki maddeler (ekrandan, 02:35:00): "This layer is responsible for ensuring continuity" (Synchronization), "Choosing connection type" (Half-duplex, Duplex), "Session data transfering" (Password, Logon verification).

Session katmanı verinin sürekliliğinden ve doğru kişilerin erişimiyle gönderilmesinden sorumludur:

- Senkronizasyon: iki tarafın gönderme ve alma zamanlamasının uyumlu olması için bir el sıkışma (handshaking) yapılır.
- Bağlantı tipinin seçimi: half-duplex ya da duplex.
- Kimlik doğrulama (authentication): veri karşıya ulaşsa bile doğru kullanıcı ya da doğru parola yoksa açılamaz.
- Alt oturumlar (subsection): veri farklı alt oturumlar üzerinden gönderilebilir. Her birinin ayrı numarası vardır; yalnız bazıları kapatılıp diğerlerinden veri alışverişi sürdürülebilir. Oturumların farklı yetki düzeylerinde doğrulanmış olması da mümkündür.
- Checkpoint: 300 GB'lık bir veri gönderilirken bağlantı 147. GB'ta koparsa ve yeniden kurulması 15 dakika sürecekse, gönderilenlerin boşa gitmemesi için ara noktalara checkpoint atılır. Son checkpoint 145. GB'ta atılmışsa yalnız 2 GB'lık kayıpla, oturum bilgileri kullanılarak gönderime devam edilir.
- Graceful close: bütün veri gönderildikten sonra iletişimin düzgün kapatılmasıdır. Hoca, telefonda "sen kapat, hayır sen kapat" diye uzayan konuşmaların tersine, iki tarafın da söyleyeceği kalmadığında bağlantının hemen kapanmasına benzetti.

### 14.6 Presentation katmanı

Farklı formatlarda konuşan sistemlerin birlikte çalışabilmesini (interoperability) sağlar. Gönderici veriyi bir formatta yollar; alıcının Presentation katmanı onu kendi anlayacağı formata çevirip Application katmanına iletir. Hoca, iki tarafın farklı bayt sıralamalarıyla çalışmasını ve bunun Presentation katmanında giderilmesini örnek verdi; buna soyut veri sözdizimi (abstract data syntax) denir. Hocanın benzetmesinde biri Fransızca söyler, Presentation katmanı Türkçeye çevirip karşıya Türkçe gösterir.

> **Ek bilgi (derste anlatılmadı):** Altyazıda bozuk geçen örnek büyük olasılıkla little-endian ve big-endian bayt sıralamasıdır. Little-endian'da çok baytlı bir sayının en düşük anlamlı baytı belleğin düşük adresine, big-endian'da en yüksek anlamlı baytı düşük adrese yazılır. İki farklı sıralamayla çalışan sistemler aynı baytları farklı sayı olarak yorumlayacağı için bir dönüşüm gerekir.

Ayrıca verinin şifrelenmesi (encryption) ve alıcı tarafta şifrenin çözülmesi (decryption), görüntü ve video gibi büyük verilerin sıkıştırılması ve açılması da Presentation katmanının görevidir; sıkıştırılmadan gönderilen ham veri çok uzun sürebilir.

### 14.7 Application katmanı

Ağ haberleşmesi yapacak uygulamaların ve kullanıcı arayüzlerinin bulunduğu katmandır: elektronik posta, dosya aktarımı, uzak masaüstü bağlantısı, web tarayıcısı, video platformları gibi.

## 15. TCP/IP ve Diğer Modellerle Karşılaştırma

OSI hayata geçmemiş ideal bir modeldir; günlük hayatta kullanılan TCP/IP modelidir. Hocanın o anda öğrencilere ulaşan sesi, görüntüsü ve slaytı da TCP/IP üzerinden iletiliyordu. Katmanların karşılığı:

| OSI | TCP/IP |
|---|---|
| Application, Presentation, Session | Application (uygulama katmanı) |
| Transport | Transport |
| Network | Internet |
| Data Link, Physical | Network Access |

Transport katmanı iki modelde birebir aynıdır ve aynı protokolleri kullanır.

Başka katmanlı modeller de vardır. Hoca bir modelde taşıma ve oturum katmanları yerine "ağ servisleri" diye bir katman tanımlandığını, oturum katmanının daha az görevle kullanıldığını gösterdi. <!-- BELİRSİZ: Altyazıda modelin adı "DNA modeli" diye geçiyor (büyük olasılıkla DECnet/Digital Network Architecture); karşılaştırma tablosu karelerde görünmedi. --> Model ne olursa olsun kullanılan algoritmalar, yöntemler ve protokoller aynıdır; modeller yalnız farklı kategorilendirmelerdir.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:05:24): Bir ağın güvenilir sayılması için 5-9 kuralına ($\%99{,}999$ başarı) uyması beklenir. Bu oranla ortalama kaç bayt veri hatasız gönderildikten sonra bir bit hatalı gider?

**Çözüm (derste verildi):**

- Hata oranı: $1 - 0{,}99999 = 10^{-5}$.
- Hatasız bit sayısı: $1/10^{-5} = 100.000$ bit = 100 kilobit.
- Bayt: $100.000/8 = 12.500$ bayt, yaklaşık 12,5 KB.

Hoca sonucu "yaklaşık 12 kilobayt" diye verdi ve bu miktarın günümüzdeki dosya boyutlarına göre çok küçük olduğunu, 5-9 kuralının bit bazında sanıldığı kadar yüksek olmadığını vurguladı.

**Soru 2** (derste sözlü, 01:45:06): Karşı tarafa 100 MB veri ulaştırmak için kaç MB veri göndermek gerekir?

**Cevap (derste verildi):** Kesin bir sayı yoktur; hatalı ya da kayıp parçaların yeniden gönderilmesine bağlıdır. Hiç hata olmazsa 100 MB yeter; hatalar yüzünden örneğin 150 MB göndermek gerekebilir. Gönderilen miktarın alınana yakınlığı throughput'u gösterir: yakınsa throughput yüksek, uzaksa düşüktür.

**Soru 3** (derste sözlü, 01:50:45): Bir öğrenci sordu: İndirme hızı neden bit cinsinden gösterilirken indirilen dosyanın boyutu bayt cinsinden gösterilir?

**Cevap (derste verildi):** Depolama birimlerinde (RAM, SSD, disk) adreslenebilen en küçük birim bayttır; bir byte'ın 7. bitine ayrı bir adres verilemez. Bu yüzden boolean bile bir baytta tutulur ve dosya boyutu bayt ile gösterilir. İletimde ise veri bit bit gönderilir, hatalar bit düzeyinde konuşulur ve parite gibi hata kontrolleri bitlerdeki 1 sayısının tek ya da çift olmasına bakar. Bu yüzden iletim hızı bit/saniye ile ifade edilir.

**Soru 4** (derste sözlü, 01:27:38): En çok 50 bilgisayar bağlanabilen bir switch kullanılan star topolojisini tree topolojisine genişletmek için bir porta ikinci bir switch bağlanırsa ağda en çok kaç bilgisayar olur?

**Çözüm (derste verildi):** İlk switch'in bir portu ikinci switch'e gider, ilk switch'te $50 - 1 = 49$ bilgisayar kalır; ikinci switch'e 50 bilgisayar bağlanır. Toplam $49 + 50 = 99$ bilgisayar.

**Soru 5** (derste sözlü, 01:29:11): 50 cihazlı bir mesh topolojisinde her cihazdan kaç kablo çıkar, toplam kaç kablo gerekir?

**Çözüm:** Her cihaz diğer 49 cihaza bağlanır, her cihazdan 49 kablo çıkar. Hoca toplamı "50 x 49" diye verdi.

> **Çözüm (derste verilmedi):** Her kablo iki cihazı birbirine bağladığı için $50 \cdot 49$ çarpımı her kabloyu iki kez sayar. Farklı kablo sayısı $\binom{50}{2} = 50 \cdot 49 / 2 = 1225$'tir (python ile doğrulandı).

## Dersin Toparlaması

Bu derste veri iletişiminin temel kavramları kuruldu. İletişim, telekomünikasyon ve protokol kavramlarından sonra veri iletişiminin beş bileşeni (mesaj, gönderici, alıcı, ortam, protokol) ve üç özelliği (teslim, doğruluk, zamanında iletim) anlatıldı. Bilgisayar ağlarının avantajları, değerlendirme ölçütleri ve 5-9 kuralının bit bazındaki anlamı, de jure ve de facto standartlar, ağların iletim tekniği ve boyuta göre sınıflandırılması, altı topoloji, üç iletim modu ve dört adresleme modeli işlendi. Throughput, response time ve jitter kavramları ders boyunca kullanılacak temel ölçüler olarak tanıtıldı.

Dersin son bölümünde OSI referans modeli, katmanlar arası veri akışı, ara düğümlerde yalnız alt üç katmanın çalışması, encapsulation ve her katmanın görevleri özetlendi; TCP/IP modeliyle karşılaştırma yapıldı. Hoca, sonraki derslerden itibaren Physical katmanla başlayarak teknik ayrıntılara gireceklerini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
