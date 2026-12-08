# Ders 1 Genişletilmiş Notu: Bilgisayar Güvenliği Problemi, Saldırı Ekonomisi ve Güven Zinciri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Kaynakları ve Yaklaşımı
- 2. Bilgisayar Güvenliği Neden Bir Problem?
- 3. Zafiyet İstatistikleri
- 4. Vaka Çalışması: Zoom İstemcisi
- 5. Dersin Hedefleri ve Kapsamı
- 6. Saldırganlar Neden Sistem Ele Geçirir?
- 7. Sunucu Tarafı Saldırılar ve Veri Hırsızlığı
- 8. Zafiyet Pazarı
- 9. Neye Güvenebiliriz? Güven Zinciri
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Kaynakları ve Yaklaşımı

Hoca, dersin konusunun çok canlı olduğunu, sürekli yeni saldırıların ve daha önce görülmemiş zafiyetlerin ortaya çıktığını söyleyerek başladı. Bir saldırı ya da yeni tür bir zafiyet ders kitabına girene kadar yıllar geçeceği için ders kitabı izlemek anlamlı değildir. Bu yüzden ders malzemesi olarak çevrimiçi kaynaklar kullanılır; yeri geldiğinde forumlardaki yazışmalar bile dersin parçası olur.

En çok yararlanılan kaynak Stanford Üniversitesi'nin CS 155 dersinin herkese açık slaytlarıdır. Ders, bu slaytlar üzerinden ama hocanın kendi yorumu ve değerlendirmesiyle işlenir. Slaytlar İngilizce, anlatım Türkçedir.

## 2. Bilgisayar Güvenliği Neden Bir Problem?

Slaytta bilgisayar güvenliği probleminin üç temel nedeni sıralanır (ekrandan, 00:20:00):

- Lots of buggy software (çok sayıda hatalı yazılım)
- Social engineering is very effective (sosyal mühendislik çok etkilidir)
- Money can be made from finding and exploiting vulns (zafiyet bulup kullanmaktan para kazanılabilir)

### 2.1 Hatasız uygulama yoktur

Hataların kaynağı farklı olabilir: yanlış bir algoritmik yaklaşım, sorunlu bir kütüphane ya da mimari tasarım. Günümüzde neredeyse bütün uygulamalar mesajlaşma ve etkileşim içerir; bu etkileşimde güvenlikle ilgili unsurlar gözetilmeden tasarım yapılırsa sorun doğar. Hocanın deyişiyle, tek satırlık bir "hello world" yazmıyorsak geliştirdiğimiz ve kullandığımız her uygulamada hata olması en doğal şeydir.

Bu hataların bir kısmı güvenlik açısından zararsızdır, çünkü uygulamanın normal akışını değiştirmeye izin vermez. Bazı hatalar ise uygulamanın asıl amacı dışında bir şey yapmasını, hatta saldırganın istediği bir kod parçasını çalıştırmasını sağlar. Bu tür hatalara **zafiyet** (vulnerability) denir. Kısacası bütün hatalar zafiyet olarak düşünülebilir, ama bir kısmı düşük risklidir, bir kısmı ise uygulama akışının değişmesine izin verdiği için çok tehlikelidir.

> **Ders sonrası not:** Hoca 00:21:28'de tehlikeli zafiyetler için de "uygulama akışının değişmesine izin vermiyor" dedi; bağlamdan doğrusu "izin veriyor" olmalıdır, bir dil sürçmesidir.

### 2.2 Sosyal mühendislik

E-posta, Instagram, Twitter ya da SMS ile gelen bir link, o an ilgilendiğiniz konuyla ilgili bir mesaj ya da bilgilendirme gibi görünürse, çoğu zaman doğruluğuna bakmadan söyleneni yaparsınız: linke tıklarsınız, bir sayfaya gidersiniz, form doldurursunuz. Bu noktada ya bilgisayarınıza kötü niyetli bir programın yüklenmesinin önünü açarsınız ya da kimlik, şifre, banka bilgisi gibi hassas bilgilerinizi başkalarıyla paylaşmış olursunuz.

### 2.3 Saldırı ekonomisi

Üçüncü neden bu işin bir ekonomisi olmasıdır. Slayttaki çerçeve bunu üç pazara ayırır (ekrandan, 00:25:00):

1. Marketplace for exploits (exploit pazarı): zafiyet bulmanın bir bedeli vardır.
2. Marketplace for owned machines (PPI): Bir dizüstü, masaüstü, tablet ya da telefonun kontrolünü ele geçirip onu başkalarına kullandırmanın da bir ekonomisi vardır. Hoca bunu "pay per view" benzetmesiyle anlattı: burada "pay per install" vardır. Saldırı için bir grup makineye ihtiyacı olan kişi bir siteden bu makineleri satın alır ve üzerlerine belirli bir kodun yüklenmesini ister, bunun bedelini de öder. Bu işlemler büyük ölçüde kripto paralar üzerinden yapılır.
3. Many methods to profit from owned machines: Ele geçirilen bilgisayardan kimlik, banka ya da şifre verisi alınabilir. Tersine, veriler şifrelenip sahibinin açamayacağı hale getirilir ve geri dönüşü için fidye istenir.

Bilgisayar sistemlerindeki ve ağ protokollerindeki güvenlik problemleri bu üç maddenin getirdiği riskler yüzünden önemlidir. Bunların önüne geçmek için önce nasıl gerçekleştiklerini anlamak, sonra tedbirleri ve zafiyet içermeyen sistemlerin nasıl tasarlanacağını öğrenmek gerekir.

## 3. Zafiyet İstatistikleri

### 3.1 2019'da en çok zafiyet içeren ürünler

Slayt "Top 10 Products by Total Number of Distinct Vulnerabilities" başlığını taşır. "Distinct" birbirinin türevi olmayan, birbirinden tamamen farklı zafiyetler demektir. Hocanın okuduğu sayılar: Android 414, Debian 360, Windows 10 357 (Windows Server 2016 ile birbirinin tamamlayıcısı), Windows Server 2019 351, Acrobat 342, cPanel 321, Windows 7 250, Windows Server 2008 248. <!-- BELİRSİZ: Bu tablonun karesi yok; sayılar yalnız altyazıdan alındı ve ürün-sayı eşleşmesi kesin değil. -->

Hoca bazı ayrıntıları yorumladı:

- Debian bir zamanlar en güvenli dağıtım olarak bilinirdi. Ubuntu'nun altyapısı Debian'dır; Ubuntu'nun ticarileşmesiyle zamana karşı bir yarış başlamış ve aceleye gelen işler zafiyet sayısını artırmıştır.
- Acrobat'ın hem okuyucu sürümünde hem de belge oluşturma, değiştirme ve imzalama sürümünde aynı zafiyetler vardır. Okuyucu indirilirken diğer özellikler de kod olarak içinde gelir, yalnız ücret ödenince etkinleşir.
- Birkaç hafta önce Windows Active Directory servisine şifre kullanmadan en yetkili kullanıcı olarak bağlanılabilen yeni bir zafiyet gösterildi. Özel karakterli, büyük-küçük harfli, uzun "strong password" kullanıp haftada bir değiştirseniz bile böyle bir zafiyet sisteme şifresiz girilmesine izin verir. İşin ciddiyeti buradadır: bazı zafiyetler basittir, bazıları felakete yol açar.

> **Ek bilgi (derste anlatılmadı):** Hocanın sözünü ettiği Active Directory zafiyeti büyük olasılıkla 2020 Ağustos'unda yamanan ve Eylül 2020'de ayrıntıları yayımlanan "Zerologon" (CVE-2020-1472) açığıdır. Bu açık Netlogon protokolündeki bir kriptografik hata sayesinde etki alanı denetleyicisinde yönetici yetkisi elde etmeye izin veriyordu.

### 3.2 İstismar edilen uygulamalar (2017)

Kaspersky Security Bulletin 2017'ye dayanan pasta grafik (ekrandan, 00:30:00):

| Uygulama | Pay |
|---|---|
| Browser | %42.56 |
| Android | %27.13 |
| Office | %17.63 |
| Java | %6.95 |
| Adobe Flash | %4.51 |
| PDF | %1.22 |

(Toplam %100.00 tutar; python ile doğrulandı.)

Hocanın yorumları:

- **Tarayıcı** en büyük paya sahiptir, çünkü günümüzde kullanıcı arayüzü tamamen tarayıcılara taşınmıştır.
- **Android** "korkunç bir rakam"dır: iOS olmayan telefonların neredeyse tamamında Android vardır.
- **Office** (Excel, PowerPoint, Outlook) olmazsa olmaz programlardır.
- **Java**'nın payı eskiye göre azalmıştır, çünkü tarayıcı içinden doğrudan Java çağrılıp çalıştırılması engellenmiştir; orada çok ciddi açıklar vardı. Onun yerine tarayıcıya hareket katmak için JavaScript gelmiştir. Ancak JavaScript'i düzenleyen ECMAScript sürümleri sürekli değişir, her sürüm eskisindeki bir tanımı farklılaştırır. Bu büyük bir parçalanmaya yol açar: çalışma ortamları buna yetişemez, yetişse bile eski çalışma ortamları yaşamaya devam eder.
- **Adobe Flash** mobil cihazlardan neredeyse tamamen kalkmıştır ama masaüstünde vardır. Animasyonlar için aktif script yazılmasına izin verir; çalışma ortamı oluşturulurken neredeyse hiçbir güvenlik tedbiri alınmamış, sorunlar fark edildikçe yamalanmış ve bu da ortalığı iyice karıştırmıştır.
- **PDF**'nin %1.22'lik payı bile ciddidir. Önceki listedeki Acrobat Reader ile birlikte düşünüldüğünde hem zafiyet çokluğunu hem kullanım yaygınlığını gösterir.

## 4. Vaka Çalışması: Zoom İstemcisi

Pandemiyle birlikte uzaktan görüşmeler başladı ve en çok kullanılan uygulamalardan biri Zoom oldu. Bir dönem arka arkaya Zoom zafiyetleriyle ilgili haberler çıktı. Hoca bunun iki yüzü olduğunu söyledi: yaşayanlar için kötüdür, çünkü mahremiyetlerini kaybederler; ama ortaya çıkan her zafiyet, açığı kapatırken yeni açık oluşturulmadığı sürece ürünün güçlenmesine yardım eder.

Slayt başlığı "Why so many security bugs? Case study: Zoom client"tır (ekrandan, 00:45:00). Kullanıcıların mahremiyet beklentisi vardır, ama:

1. Problems with crypto (Marczak and Scott-Railton, April 2020)
2. How not to save a user click (J. Leitschuh, July 2019)
3. Disable MacOS hardened runtime (P. Wardle, April 2020)

### 4.1 Kripto kullanımı yetmez

Kullanıcılar mahremiyete önem verir, ama "kripto kütüphanesi kullanıyoruz" demek mahremiyeti sağlamaz. Kütüphanenin doğru kurallar çerçevesinde kullanılması gerekir. "Veriyi şifreleyerek gönderdim, karşı taraf da bana şifreleyerek gönderdi, artık haberleşme güvenli" demek yetmez; bunun ciddi analizinin yapılması gerekir.

Hoca ayrıca kullanıcının fare ve klavyeyle yaptığı her girişin (kullanıcı adı, şifre, banka bilgisi, hatta özel bir mektup) mahremiyet açısından hassas olduğunu hatırlattı. Sistemde yüklü bir program tuş basışlarını algılayıp kaydedebiliyorsa bu da bir mahremiyet problemidir.

### 4.2 Bir tıklamayı kurtarmanın yanlış yolu

Birçok uygulama şu yöntemi kullanır: uygulamayı başlatmak istediğinizde tarayıcıda bir linke tıklarsınız ve yerelde uygulama açılır. Örneğin e-postada "toplantıya katılmak için aşağıdaki linke tıklayın" yazar. Slayttaki şema şöyledir (ekrandan, 00:35:00):

```text
zoom.com (sunucu)  <-->  Browser  --launch-->  Zoom app
                         [ https://zoom.com/[meeting] ]
                         (kullanıcının macOS sistemi)
```

Tarayıcı toplantı bilgisiyle zoom.com'a erişir, zoom.com da tarayıcıya Zoom uygulamasını doğru parametrelerle başlatmasını söyler. Ses ve görüntünün katılımcılar arasında anahtarlanması merkezi bir noktada, Zoom'un sunucularında yapılır. Hoca kendi bağlantısında, zoom.com'a erişilmesine rağmen coğrafi yakınlık nedeniyle Zoom'un Almanya'daki sunucularının kullanıldığını gördüğünü anlattı: sunucu seçimi kapasiteye, bant genişliğine ve coğrafi yakınlığa göre dengelenebilir. İşletim sisteminin macOS, Windows ya da Linux olması çok fark etmez; slaytta macOS üzerinden anlatılmıştır.

Sorunlar ortaya çıkmadan önce Zoom'un yapısı şöyleydi: istemci yerelde küçük bir web sunucusu çalıştırıyordu. Birçok uygulama bunu, REST API üzerinden konuşabilmek için yapar: uygulamanın içine HTTP isteklerini alıp uygulamaya ileten ve sonucu döndüren çok ince bir web sunucusu gömülür. Bu sunucu 19421 numaralı portta çalışıyordu. İstek, istemciyi başlatacak (launch), ona "join" eylemini ve konferans numarasını iletecek biçimdeydi. Öğrencinin bir sisteme girip dersi seçip "katıl" demesi ve hiç toplantı kimliği ya da şifre girmemesi bu tür bir mekanizma sayesindedir.

Slayttaki akış: "To launch the application, web page from zoom.com tells browser to send an HTTP request to the local web server." Yani zoom.com tarayıcıya, Zoom istemcisinin içindeki web sunucusuna belirli bir isteği iletmesini söyler; o da istemciyi açar ve doğrudan oturuma bağlar. Bu istekler arada hiçbir diyalog içermez; iş tamamen otomatikleşir.

### 4.3 Saldırı

Slayt "The problem [J. Leitschuh, July 2019]" başlığını taşır (ekrandan, 00:40:00):

- Any web site can send a request to the local web server
  - Joins users to conference w/o user's knowledge!

Şemada evil.com'dan gelen içerik tarayıcıya kırmızı bir parça olarak yerleşir ve şu istek yerel Zoom web sunucusuna gönderilir:

```text
http://localhost:19421/launch?action=join&confno=[confrence number]
```

Saldırgan, kullanıcının kendi isteğiyle tıkladığı bir linkle tarayıcıyı evil.com'a götürür. Kötü niyetli sunucu tarayıcıya "şu konferansa katılacaksın" bilgisini verir. Yerel web sunucusu isteğin yerel tarayıcıdan geldiğini gördüğü için ona güvenir ve bağlantıyı kurar. Sorun buradadır: yerelde çalışan web sunucusu, isteğin aslında kötü niyetli bir web sitesinden gönderildiğini bilmez. Sonuçta kullanıcı haberi olmadan bir konferansa sokulabilir.

Hoca bu arada güvenlik analizlerindeki adlandırmayı hatırlattı: A Alice, B Bob, E ise "evil", yani kötü niyetli taraftır. İnternette doküman okurken bu adları görünce şaşırmamak gerekir.

Hoca, bir dönem bir devlet başkanının toplantısına başkalarının girmesi olayını da andı. Kişisel toplantı kimliğini sosyal medyada yayımlamak ve şifre kullanmamak da sorgulanması gereken şeylerdir. Ama uygulama açısından bakıldığında, geliştiricinin bu güvenlik senaryosunu analiz etmemiş olması affedilir bir eksiklik değildir. Her şey internet üzerinden mesajlaşmayla yürüdüğü için, geliştiricinin düşünmediği bir senaryoyu saldırgan düşünürse en mahrem toplantıya bile girebilir.

Çözüm yerel web sunucusunu kaldırmaktır. Hocaya göre komik olan, tasarımda aslında gerekmeyen bir parçanın bulunmasıydı; muhtemelen başta işi hızlı yürütmek için ya da başka bir kod tabanından görülüp kopyalandığı için eklenmişti. Tarayıcı Zoom istemcisini açtıktan sonra istemci kendi sunucusuna bağlanıp ne yapacağını öğrenebilir.

### 4.4 Reference monitor ve macOS hardened runtime

İşletim sisteminin normal güvenlik mekanizmasının üzerinde artık bir ek kontrol mekanizması vardır; bu yalnız macOS'ta değil Linux ve Windows'ta da bulunur. Derste işletim sistemi güvenliği kısmında ayrıntılı işlenecek olan bu yapıya **reference monitor** denir. İşletim sistemine yönelen bütün istekleri bağımsız olarak değerlendirir, isteğin bir zafiyeti tetikleyip saldırıya yol açıp açamayacağına bakar ve buna göre izin verir ya da vermez. Uygulamanın bu mekanizmayla uyumlu olması gerekir; uyumlu değilse mekanizma tetiklenir ve kullanıcıyı uyarır.

Bu uyarı ilk kez Windows Vista'da karşımıza çıktı: "Şu uygulama şunu yapmak istiyor, izin veriyor musunuz?" Hocaya göre sıkıntı, mekanizmanın pratikte anlamsız olmasıdır. Bilgisayar mühendisi olsanız bile bu konuda uzman değilseniz, yüklemek istediğiniz bir uygulama "C'de şu dizin için şu izne ihtiyacım var" gibi anlamsız bir şey sorduğunda hayır diyecek insan neredeyse yoktur, çünkü yüklemeyi zaten siz istiyorsunuz. Evet dendiği anda başka sıkıntılar başlar.

Zoom'un o dönemki sürümleri macOS'taki bu mekanizmayla uyumlu değildi. Bu yüzden uygulamayla birlikte XML olarak kodlanmış bir güvenlik profili dağıtılıyordu. Profildeki bir kutu ses ve kameraya erişim ihtiyacını belirtiyordu; altta turuncu-sarı işaretlenmiş satırda ise "Disable Library Validation" yazıyordu. <!-- BELİRSİZ: XML profil slaytının karesi yok; içerik altyazıdaki anlatımdan aktarıldı. --> Kamera ve ses erişimi kullanıcının onayını gerektirir, kütüphanelerin orijinalliğinin doğrulanmasını kapatan satır ise gerektirmez. Ama kullanıcı üstteki iki izne "tamam" dediği anda alttaki de onaylanmış olur.

Sonuç: Bir linkten Zoom uygulaması indiriyorsunuz, uygulama mikrofon ve kameraya erişeceğini söylüyor, siz de evet diyorsunuz. Ama uygulamanın içindeki SSL kütüphanesi saldırgan tarafından değiştirilmiş, proxy modunda çalışan bir kütüphane olabilir: gerçek SSL kütüphanesini de içerir ama araya girer. Böylece ses, görüntü, ekran paylaşımı ve beyaz tahtaya yazılan her şeyin orijinaline erişip istediği yere gönderebilir.

Bunun olmaması için uygulamanın, yükleneceği işletim sisteminin güvenlik şartlarına uygun olarak onaylanmış ve kriptografik olarak imzalanmış olması, bu imzayı içinde taşıması gerekir. O zaman macOS, Windows ya da Linux uygulamayı yüklerken imzaya bakarak geçerli olduğunu anlar ve kullanıcıya sormasına bile gerek kalmaz. Diğer durumda, profil dosyasının yapısı yüzünden kullanıcıya soru sorulduğu anda yararlanılabilecek bir saldırı vektörü oluşur.

## 5. Dersin Hedefleri ve Kapsamı

### 5.1 Hedefler

Slayttaki hedefler (ekrandan, 00:50:00):

- Understand exploit techniques
  - Learn to defend and prevent common exploits
- Understand the available security tools
- Learn to architect secure systems

İlk hedef, zafiyetlerden yararlanma (exploitation) tekniklerini anlamaktır. Amaç kendimizi bu tekniklere karşı koruyabilmektir. Hoca bunu aşıya benzetti: aşı bilinen hastalıklardan etkilenmemek için yapılır; biz de uygulamalarımıza temel tekniklere karşı koruma mekanizmaları yerleştirerek bu saldırıların büyük çoğunluğunu devre dışı bırakırız.

İkinci hedef güvenlik araçlarını anlamaktır. Açık kaynaklı ya da ücretli birçok zafiyet tarama ve güvenlik analizi aracı vardır. Ama bir aracın neye baktığını, neyi analiz ettiğini bilmiyorsak sonuçlarını doğru yorumlayamayız. Hangi durumda hangi aracı kullanacağımızı da bilmeliyiz: "Vidayı çekiçle vidalayamazsınız, tornavidaya ihtiyacınız var."

Üçüncü hedef güvenli sistemleri tasarlamayı öğrenmektir. Hoca, mühendisin kariyeri boyunca önce programlama, sonra tasarım, sonra yönetim aşamasında olacağını, bunların hepsinde güvenliği dikkate alması gerektiğini söyledi.

> **Hocanın vurgusu:** Bir sistemin güvenli çalışması için yapılan tasarım faaliyetleri %10-15 civarında ek yük getirir. Bağımsız kurumların değerlendirmelerine göre bu tasarım ve analiz aşamasında yapılmazsa, zafiyetleri ve tehditleri sonradan ortadan kaldırmak %85-95 mertebesinde ek maliyet gerektirir. Baştan biraz daha fazla zaman harcamak en kolayıdır.

### 5.2 Kapsam

Slayttaki bölümler (ekrandan, 00:55:00):

- Part 1: basics (architecting for security)
  - Securing apps, OS, and legacy code: sandboxing, access control, and security testing
- Part 2: Web security (defending against a web attacker)
  - Building robust web sites, understand the browser security model
- Part 3: network security (defending against a network attacker)
  - Monitoring and architecting secure networks
- Part 4: securing mobile applications

Bu derste 1, 2 ve 3. bölümler işlenecek, 4. bölüm (mobil uygulama güvenliği) işlenmeyecektir. Bazı konulara değinilip belirli bir noktada kesilecektir.

Web güvenliğinin iki tarafı vardır: web siteleri ve tarayıcı. Web sitelerini tek başına güvenli yapmak anlamsızdır, çünkü onlara tarayıcı üzerinden erişilir; tarayıcıların da güvenli olması gerekir. Ağ güvenliğinde ise bugün neredeyse tek protokol olan TCP/IP dahil ağ protokollerinin tasarımında güvenlik tedbirlerinin zamanında yeterince alınmadığı görülecektir. Bazı açıkların çözümleri uygulanmaktadır; bazılarının çözümü ise çok karmaşık, pahalı ya da imkansızdır.

> **Hocanın vurgusu:** Derste görülecek araçların çoğu açık kaynaklıdır ve internette anlatılan konularla ilgili örnek kodlar bulunur. Bunları yalnız yerelde kurulan sanal makineler (VM) arasında deneyin. İnternette "şuraya bu paketi göndersem ne olur?" merakına kesinlikle girmeyin; bunun bedeli ciddi hukuki sorunlar olabilir.

## 6. Saldırganlar Neden Sistem Ele Geçirir?

En temel sebep ekonomiktir; ilerleyen slaytlarda çok yüksek paraların söz konusu olduğu görülür. Hoca, bu bölümdeki her şeyin yalnız masaüstü ve dizüstü için değil, tablet ve telefonlar için de geçerli olduğunu özellikle vurguladı.

### 6.1 IP adresi ve bant genişliği çalmak

Slayt (ekrandan, 01:15:00): "Attacker's goal: look like a random Internet user." Ele geçirilen makinenin ya da telefonun IP adresi kullanılır. Saldırgan bir sistemin kontrolünü ele geçirirse oraya saldırı kodunu yükleyip saldırıyı kendisi değil o sistem üzerinden yapar. Kontrol edilen sistemle saldırgan arasında bir bağlantı yoksa, saldırıyı onun yaptığının anlaşılması çok zorlaşır.

**Spam.** Araştırmalar ele geçirilen IP adreslerinin çoğunlukla spam göndermek için kullanıldığını gösteriyor (slaytta örnek: the storm botnet). Spam, bizim yazmadığımız bir e-postaya karşılık değil, kendiliğinden gelen ve bir ürünü tanıtan ya da bir form doldurmamızı isteyen e-postadır. Slayttaki "Spamalytics" sonuçları:

- 1:12M pharma spams leads to purchase: 12 milyon ilaç spam'inden biri satın almayla sonuçlanır. Oran küçük görünür, ama günde milyarlarca e-posta gönderildiği ve büyük kısmı spam olduğu için çok ciddi bir hacim söz konusudur.
- 1:260K greeting card spams leads to infection: Doğum günü, terfi gibi tebrik kartlarının büyük çoğunluğu kullanıcının bir linke tıklayıp zararlı program yüklemesi için gönderilir ve 260 binde biri enfeksiyonla sonuçlanır.

> **Hocanın vurgusu:** Böyle bir tebrik kartı geldiğinde bunun sosyal mühendislik için gönderildiğini düşünüp hiç gelmemiş gibi davranmak gerekir.

**Hizmet engelleme (DoS).** Bant genişliği ele geçirilince o sistem başka bir sistemi servis veremez hale getirmek için kullanılabilir. Her sistemin internet bağlantısının ve işlem gücünün bir üst sınırı vardır; bunun üzerinde istek gelirse cevap veremez. Hoca bunu bölüm sekreterliğiyle anlattı: iki sekreter birim zamanda belirli sayıda problemi çözebilir, aynı anda iki üç öğrenciyle ilgilenebilir; ama yüz öğrenci aynı anda gelirse ikisi de kilitlenir ve kimseye hizmet veremez. Bu tipik bir denial of service saldırısıdır. Bilgisayarda bunun için çok farklı kaynaklardan aynı hedefe sürekli ağ isteği gönderilmesi gerekir.

Karanlık ağdaki fiyatlar: 1 saatlik saldırı 20 $, 24 saatlik saldırı 100 $. 24 kat süre için yalnız 5 kat para ödenir ($100/20 = 5$, $24/1 = 24$; python ile doğrulandı), yani "toplu alımda indirim" vardır. Burada saldırıyı yapan ile yaptıran birbirinden yalıtılmış olur.

Hoca bu noktada "click fraud" kavramını da andı ve bunu tıklamalar, tuş basışları ve menü seçimlerinin saldırgana gitmesi olarak anlattı.

> **Ders sonrası not:** Hoca click fraud'u tuş basışlarının ve tıklamaların saldırgana gönderilmesi olarak anlattı; bu tanım keylogger'a uyar. Click fraud büyük olasılıkla ele geçirilmiş makinelerle reklamlara sahte tıklamalar yaptırıp reklam gelirinden haksız kazanç sağlamak anlamında kullanılmıştır.

### 6.2 Kullanıcı kimlik bilgilerini çalmak

Slayt "Why compromise systems? 2. Steal user credentials" başlığını taşır: "keylog for banking passwords, corporate passwords, gaming pwds". Örnek: SilentBanker (and many like it) (ekrandan, 01:20:00). Şemadaki akış:

```text
1. Kullanıcı (Alice) ---- User requests login page ----> Bank (Bob)      [yeşil]
2. Bank ---- Bank sends login page needed to log in ----> (yolda)        [yeşil]
3. Malware injects Javascript ----> kullanıcının ekranındaki sayfa       [kırmızı]
4. When user submits information, also sent to attacker                  [kırmızı]
```

Yeşil oklar meşru, zararsız trafiği gösterir. Banka giriş sayfasını gönderir, ama araya giren kötü niyetli bileşen sayfaya, girilen tuşları kendisine gönderen bir JavaScript parçası yerleştirir.

**Soru:** (Sohbetten) Bu bir keylogger mı? **Cevap:** Evet, aynı şey.

Hoca, bankacılık ilk başladığında ve HTTPS yaygın değilken bu saldırının çok kolay olduğunu anlattı: bankanın sayfasının birebir aynısı oluşturulur, sosyal mühendislikle kullanıcı oraya yönlendirilirdi. Bugün HTTPS ile de sayfa görüntüsü taklit edilebilir; yeter ki kullanıcı kanıp gönderilen linke girsin. Araya birinin girip müdahale ettiği saldırıya "man in the middle" denir. Bu yapıda araya giren bileşen tarayıcı olduğu için saldırıya **Man-in-the-Browser (MITB)** denir.

Finans, banka ve kredi bilgisi çalmak için çok sayıda kötü niyetli program (malware, malicious software) vardır. Kaspersky'nin 2017 bülteninde listelenen 10 bankacılık zararlısı sürekli güncellenir, çoğu birbirinin mutasyona uğramış halidir. Yaptıkları üç şey slaytta yazılıdır:

- Record banking passwords via keylogger: bankacılık şifrelerini keylogger ile kaydeder.
- Spread via spam email and hacked websites: spam e-posta ve ele geçirilmiş web siteleriyle yayılır. Hocaya göre ikisi de sosyal mühendisliğe işaret eder.
- Maintains access to PC for future installs: makinenin kontrolünü elde tutar, böylece PPI için ileride başka amaçlarla kullanılabilir.

**FinSpy (Financial Spy).** Mobil cihazlarda son dönemde öne çıkan bu yazılımın iOS ve Android sürümleri vardır. Yüklendiğinde kişi bilgilerini, çağrı geçmişini, konum bilgisini, SMS'leri ve WhatsApp, Telegram gibi şifreli iletişim sunduğunu söyleyen uygulamalardaki yazışmaları toplar. Hoca bunun nasıl mümkün olduğunu şöyle açıkladı: yazışma internette şifreli gidip gelse ve cihazda şifreli saklansa bile ekranda gösterilmek için açık hale dönüştürülmesi gerekir. Cihaza yerleşmiş bir uygulama bu noktada araya girip açık metni alabilir.

2017 öncesindeki Android sürümlerinde SMS ya da e-postayla gönderilen bir linke tıklanınca uzaktan yüklenebiliyordu. Bunun yol açtığı kayıplardan sonra alınan tedbirlerle artık hem iOS hem Android'de fiziksel erişim gerekir. Şarj için kullanılan USB bağlantısı üzerinden dosya sistemine, hatta terminal kabuğuna erişilebilir. Bu yüzden cihazın fiziksel olarak korunmasız kaldığı durumlarda ilgili araçlarla bu yazılım yüklenebilir.

### 6.3 Fidye yazılımı (ransomware)

Ransomware, "ransom software", yani fidye yazılımıdır. Aslında bir kötü niyetli programdır, ama amacı girdiği sistemdeki verileri şifrelemektir. Sistemin açılışını etkilemez; yalnız kullanıcının oluşturmuş olma ihtimali yüksek olan yerlerdeki dosyaları (örneğin Documents ve kullanıcı ev dizinleri) şifreler. Kullanılan anahtarın uzunluğu yüzünden verileri makul bir sürede geri döndürmek çoğu zaman mümkün değildir. Fidye yazılımı süreli bir talepte bulunur: belli bir sürede öderseniz şu kadar, sonra daha fazla; o süre de geçerse veriler kaybolur.

Slayttaki tablo, saldırıya uğrayan kullanıcıların yüzdesine göre en yaygın fidye yazılımlarını verir (ekrandan, 01:25:00):

| Sıra | Ad | Saldırıya uğrayan kullanıcı (%) |
|---|---|---|
| 1 | WannaCry | 7.71 |
| 2 | Locky | 6.70 |
| 3 | Cerber | 5.89 |
| 4 | Jaff | 2.58 |
| 5 | Cryrar/ACCDFISA | 2.20 |
| 6 | Spora | 2.19 |
| 7 | Purgen/GlobeImposter | 2.11 |
| 8 | Shade | 2.06 |
| 9 | Crysis | 1.25 |
| 10 | CryptoWall | 1.13 |

Slaytın sağ tarafında WannaCry için ("a worldwide problem"):

- Worm spreads via a vuln. in SMB (port 445)
- Apr. 14, 2017: Eternalblue vuln. released by ShadowBrokers
- May 12, 2017: Worm detected (3 weeks to weaponize)

Hoca, bu solucanın yayılmasındaki en aktif saldırı noktasının, yani **saldırı vektörünün** (attack vector) Windows'un SMB (Server Message Block) protokolü olduğunu anlattı. SMB, TCP/IP üzerinde 445 numaralı portu dinler; dosya paylaşımı, açma, okuma, yazma, hatta uzaktan çalıştırmaya izin verir. Uzun süredir açıkları olan, sürekli yamanan ama yine yeni açıkları çıkan bir protokoldür. Windows XP döneminde tek bir paketle 445 numaralı port üzerinden makinenin yeniden başlatılması sağlanabiliyordu.

> **Ders sonrası not:** Hoca SMB için "Windows'un Samba protokolü" dedi. SMB, Windows'un dosya paylaşım protokolüdür; Samba ise bu protokolün Unix/Linux için yazılmış ayrı bir gerçekleştirimidir.

Solucan hemen kendini göstermedi: 3 hafta boyunca çevresindeki diğer sistemlere yerleşmeye çalıştı. Amaç mümkün olan en büyük zararı vermekti. Bir Windows etki alanında SMB kullanılıyorsa ortada bir ağ vardır, bir makineden diğerine atlanabilir; bir makine yamanmadıysa diğerlerinin de yamanmamış olma ihtimali çok yüksektir. Hoca WannaCry'ın çok sayıda türevi olduğunu ve bunların devam edeceğini söyledi.

Fidye ekranında 15 Mayıs'a kadar ödenirse 300 $ istendiği, sonra tutarın artacağı, 19 Mayıs'a kadar ödenmezse "your files will be lost" yazdığı okundu. Ödeme bir Bitcoin adresine yapılır. Bu adresin kime ait olduğunu bulmak zor olduğundan saldırganın kim olduğu bile bilinmez. Dağıtım için de büyük olasılıkla ya ele geçirilmiş bir web sitesi ya da sosyal mühendislikle tıklatılan bir link kullanılır.

## 7. Sunucu Tarafı Saldırılar ve Veri Hırsızlığı

### 7.1 Veri hırsızlığı

Slayt (ekrandan, 01:30:00):

- Data theft: credit card numbers, intellectual property
  - Example: Equifax (July 2017), ≈ 143M "customer" data impacted
    - Exploited known vulnerability in Apache Struts (RCE)
  - Many many similar attacks since 2000

Apache Struts, günümüzdeki Angular benzeri bir web çatısıdır (framework). İçinde bilinen bir uzaktan kod çalıştırma (remote code execution) zafiyeti vardı. Saldırganlar bu zafiyetle içeri girdi; uygulamanın arkasında veritabanı bağlantısı olduğu için yaklaşık 143 milyon kullanıcının verisini dışarı çıkardılar.

Sunucu saldırıları siyasi amaçla da yapılabilir; hoca örnek olarak Tunus'a ve GitHub'a yapılan saldırıları andı.

### 7.2 Ziyaretçilere zararlı yazılım bulaştırma

Bir diğer amaç, siteyi ziyaret edenlere kötü niyetli program bulaştırmaktır. Bunun için karanlık ağda hazır bir servis vardır. <!-- BELİRSİZ: Altyazıda aracın adı "MPEG" olarak geçiyor; büyük olasılıkla "MPack" adlı istismar araç setidir. Karesi yok. --> Siteye PHP tabanlı bir iframe yerleştirilir. Iframe tek bir nokta kadar küçük, görünmez olabilir; reklam izleyicileri de benzer görünmez noktalar kullanır. Kullanıcının bu noktaya tıklaması gerekmez; o bölgeyi kaydırması yetebilir. Bilgisayarda gerekli tedbirler alınmamışsa kötü niyetli kod yüklenir, kontrol kullanıcının elinden çıkar ve önceki bölümde sayılan saldırılar mümkün hale gelir.

Slaytta okunan ayrıntılar: "Management console provides statistics on infection rates", birkaç yüz dolara satılır; "Customer care can be purchased: one year support contract". Hoca, yasa dışı bir servis için bakım sözleşmesi sunulmasını en komik nokta olarak gördü. Yapılan bir inceleme, çoğunlukla SQL injection yoluyla yaklaşık 500 bin sitenin bu araçla enfekte olduğunu gösteriyor.

Buna karşı bugün **güvenli gezinme (safe browsing)** hizmetleri vardır (Google ve Mozilla). Arka planda siteler dolaşılır, hangisinde kötü niyetli iframe ya da kod olduğu dinamik ya da kural tabanlı JavaScript analiziyle belirlenir ve bir katalog oluşturulur. Tarayıcıya bir adres girildiğinde ya da bir linke tıklandığında bu kontrol otomatik devreye girer; site güvenli değilse kırmızı bir uyarı çıkar. Kullanıcı yine de devam etmekte ısrar ederse sonuçlarına katlanır.

### 7.3 Ne çalınıyor?

Slayt "Data theft: what is stolen (2012-2015)", kaynak California breach notification report, 2015 (ekrandan, 01:35:00). Çubuk grafikteki yaklaşık değerler (milyon kayıt):

| Kayıt türü | Yaklaşık kayıt (milyon) |
|---|---|
| SSN (sosyal güvenlik numarası) | 24 |
| Payment Card | 16 |
| Medical/Health Ins. | 18 |
| Driver's License | 9 |
| Online Credentials | 12 |

> **Ders sonrası not:** Hoca araştırmanın 2002-2012 yıllarını kapsadığını söyledi; slaytta dönem 2012-2015, kaynak 2015 tarihli California raporudur.

Hoca bu verilerin çok değerli olduğunu, hem çalanlar tarafından başka sistemlere girmek için kullanıldığını hem de başka kötü niyetli gruplara satıldığını söyledi.

### 7.4 Şirketler müşteri verisini nasıl kaybeder?

Slayt "How companies lose customer data", kaynak PrivacyRights.org, 2020 (ekrandan, 01:40:00):

| Neden | Pay |
|---|---|
| malware/hacking | %32 |
| Accidental disclosure | %22 |
| Physical document loss | %21 |
| lost/stolen laptops or servers | %17 |
| insider misuse/attack | %8 |

(Toplam %100; python ile doğrulandı.)

En yüksek pay malware/hacking'dir, ama hocaya göre korkutucu olan diğer iki dilimdir:

- **Fiziksel doküman kaybı (%21):** belgelerin açıkta bırakılması, çöpe atılması, arşive kaldırılırken başlarına bir şey gelmesi ya da bir yerde unutulması.
- **Kazara ifşa (%22):** uygulamaya yeni bir sürüm yüklenir, anlık bir hata olur; fark edilip tedbir alınana kadar çok sayıda veri dışarı sızar.

**İçeriden kötüye kullanım** genellikle memnun olmayan çalışanlardan gelir. Hoca bir uluslararası bankadaki olayı anlattı: dünya genelindeki teknik sorumluluk pozisyonundaki bir yönetici, yönetim kuruluna yükseltilmeyi beklerken bu hak yine verilmeyince farklı kıtalardaki yönlendiricilere girip yapılandırmalarını sıfırladı ve uçtan başlayarak hepsini yeniden başlattı. Bankanın dünya çapındaki iç ağı çöktü. Kişi yargılanıp cezalandırıldı, ama ağın ayağa kaldırılması sırasındaki mali kayıp ve itibar kaybı çok büyüktü.

**Kayıp ya da çalıntı dizüstü ve sunucular:** Diskteki veriler aksi belirtilmedikçe açık metin (plain text) olarak saklanır. Çok yüksek güvenlikli kurumlarda donanım düzeyinde disk şifrelemesi kullanılır. Şifreleme yoksa ve şirket dizüstünüzü kaybederseniz ya da çaldırırsanız, saldırganın şifrenizi bilmesine gerek yoktur: diski çıkarıp sektör sektör okuyabilir. Hoca gördüğü bir olayı anlattı: bir banka şubelerdeki memur bilgisayarlarını (diski olan, Windows çalışan küçük mini PC'ler) yenilemiş, eskilerini hurdacıya vermiş; hurdacı bunları parçalamadan ikinci el piyasaya çıkarmış ve bazıları üzerinde hangi şubeye ait olduğu bilgisiyle satışa konmuştu. Saldırganlar için bu disklerdeki veri büyük bir ganimettir.

> **Ders sonrası not:** Hoca kayıp/çalıntı cihaz dilimini anlatırken oranın "%8'den büyük" olduğunu söyledi; slaytta bu dilim %17'dir, %8 içeriden kötüye kullanım dilimidir.

### 7.5 Kart verileri neden şifrelenmeden saklanır?

Veri hırsızlığında kurum kart bilgilerini şifrelediyse veri şifreli halde, şifrelemediyse açık halde çalınır. Hocaya göre bankacılık sektöründe birçok kurum bu verileri hâlâ şifrelemeden saklıyor, çünkü şifreleme mevcut uygulamaların neredeyse tamamının gözden geçirilmesini gerektirir; bu hem zaman hem maliyet demektir. Bunun yerine savunma katmanlara dayanır: bankacılık düzenlemeleri verilerin yalnız banka içinde, yurtdışı veri merkezlerinde kesinlikle değil, tutulmasını ister. Veritabanları bankanın en iç ağındadır; oraya ulaşmak için birkaç güvenlik duvarı ve farklı ağlardan geçmek gerekir. Ayrıca veritabanının kullanıcı yetkilendirmesi ve hangi kullanıcının hangi sorguyu nereden çalıştırdığını ve ne döndüğünü kaydeden loglama vardır.

Hoca, 2019 ve 2020 başında bazı e-ticaret firmalarının da ciddi sorunlar yaşadığını, o zamana kadar büyük kısmının bu verileri şifrelemeden sakladığını söyledi. Bunun sonucunda çok sayıda kredi kartı bankalar tarafından "gri bölge" denen bir bölgeye alındı: çalınmış olma ihtimali yüksek kartlar. Bu kartlarla yapılan işlemler ayrıca incelenir, en ufak şüphede kart kara listeye alınır. Hocanın uyarısı: "Nasıl olsa bu veriler şifreli saklanıyordur" diye güvenmemek gerekir.

## 8. Zafiyet Pazarı

Zafiyet pazarının bir aydınlık bir de karanlık tarafı vardır. Karanlık ağda bir zafiyet ya da ele geçirilmiş veriler çok ciddi paralar kazandırabilir; aydınlık tarafta ödemeler buna göre çok düşük kalır.

Slayt "Marketplace for Vulnerabilities", Option 1: bug bounty programs (many) (ekrandan, 01:45:00):

- Google Vulnerability Reward Program: up to $31,337
- Microsoft Bounty Program: up to $100K
- Apple Bug Bounty program: up to $200K
- Stanford bug bounty program: up to $1K
- Pwn2Own competition: $15K

Google kendi puanlamasına göre en fazla 31.337 $ öder.

> **Ek bilgi (derste anlatılmadı):** 31337 sayısı rastgele değildir; hacker kültüründe "eleet/elite" sözcüğünün rakamla yazılışıdır ("leet speak"). Google bu nedenle üst sınırı bu sayıya göre belirlemiştir.

Aydınlık tarafta olup zafiyetlerin karanlık pazara gitmesini engellemek iddiasıyla onları satın alan firmalar da vardır. Hocaya göre Zerodium, belgelenmesi koşuluyla bazı iOS açıklarına 2 milyon $, Android açıklarına 2,5 milyon $ ödüyordu (2019 rakamları). <!-- BELİRSİZ: Zerodium slaytlarının karesi yok; tutarlar altyazıdan alındı. --> Sonraki slaytlar uzaktan kod çalıştırma (RCE), yerel yetki yükseltme (LPE), sandbox kaçışı ve VM kaçışı gibi zafiyet türleri için Windows, macOS, Linux ve mobil platformlardaki ödemeleri gösterir.

Zerodium'un Sıkça Sorulan Sorular sayfasında "Who are ZERODIUM's customers?" sorusunun cevabı: "ZERODIUM customers are government organizations mostly from Europe and North America in need of advanced zero-day exploits and cybersecurity capabilities." Hoca, bir firmanın devletlere sıfırıncı gün (zero-day) saldırılarıyla ilgili bilgi sağladığını açıkça yazmasını değerlendirdi. İyi tarafından bakılırsa hükümetler bu saldırılara hazırlıklı olmak için bu bilgiyi istiyor olabilir. Ama siber dünyada saldırıların en önemli sürpriz faktörü sıfırıncı gün saldırılarıdır; bunlar çok ciddi zarar verme potansiyeli taşır. Hoca yorumu öğrencilere bıraktı.

## 9. Neye Güvenebiliriz? Güven Zinciri

Dersin son kısmı Ken Thompson'ın Turing Ödülü aldığında yaptığı konuşmaya dayanır. Hoca bu konuşmanın güvenlik konusunda çok temel, felsefi bir yaklaşım gösterdiğini söyleyip orijinal makalenin okunmasını tavsiye etti.

> **Ders sonrası not:** Hoca konuşmanın 1984'te yapıldığını söyledi. Ken Thompson büyük olasılıkla 1983 Turing Ödülü'nü almış, "Reflections on Trusting Trust" adlı konuşma metni 1984'te yayımlanmıştır.

Thompson soruyu Unix üzerinden sormuştu; derste aynı soru bir Linux dağıtımı (örneğin Ubuntu) üzerinden ve yalnız login programına odaklanarak soruldu. Aynı mantık bütün programlar için geçerlidir.

### 9.1 Login programına güvenebilir miyiz?

Slayt (ekrandan, 01:50:00): "Can we trust the 'login' program in a Linux distribution? (e.g. Ubuntu) — No! the login program may have a backdoor → records my password as I type it."

Ağa bağlı bile olmasanız, terminal ile bilgisayar arasında yalnız bir kablo olan yerel bir terminalden bağlansanız bile login programı şifrenizi açık metin olarak kaydedebilir, hatta başka bir yere gönderebilir.

### 9.2 Kaynak koduna güvenebilir miyiz?

"Login programının kaynak kodunu bana gösterin, satır satır inceleyeyim; zaten 100-150 satırdır" diyebilirsiniz. Ubuntu'da her şey açık kaynaktır; kodu inceler, tertemiz olduğunu görür ve kendiniz derlersiniz. Soru şuna dönüşür: login kaynak koduna güvenebilir miyiz? Cevap yine hayırdır. Kullandığınız derleyici akıllı yazılmış olabilir: kaynak kodda login yapısını gördüğünde ikili koda bir login arka kapısı enjekte edebilir (slaytta kırmızıyla gösterilir).

### 9.3 Derleyiciye güvenebilir miyiz?

O zaman derleyiciye de güvenmeyip onun kaynak kodunu inceleyip derleyiciyi kendimiz derleriz. Hoca bunu GNU C derleyicisi üzerinden anlattı: aynı platformda olunsa bile çapraz derlemeyle (cross compilation) başlanır, o platformdaki C derleyicisiyle GNU C derleyicisi derlenir, birkaç turdan sonra derleyici kendi kendini derleyerek olması gereken seviyeye gelir. Bunun nedeni basittir: C derleyicisi C ile yazılmıştır, onu derlemek için de bir C derleyicisine ihtiyaç vardır. Yani başlangıçta, sıfır noktasında, ikili halde bir C derleyicisi vardır.

Slayttaki soru: "What if compiler binary has a backdoor?" Derleyicinin kaynak kodu tertemizdir, ama onu derleyen o başlangıçtaki küçük derleyici iki arka kapı yerleştirir: biri derleyiciye, biri login'e. Kötü niyetli ikili derleyici, derlediği kodun bir derleyici olduğunu görünce derleyici arka kapısını yerleştirir. Böylece üretilen yeni derleyici, login programını derlerken "bu login programı" deyip login arka kapısını ekler. Sonuç olarak kaynak kodu ne kadar incelersek inceleyelim, tertemiz olsa bile onu ikili koda dönüştüren parçanın içinde bir şey olmadığından emin değilsek güvenme şansımız yoktur.

### 9.4 Postayla gelen bir dizüstüne neye güvenebiliriz?

Slayt (ekrandan, 01:55:00): "I order a laptop by mail. When it arrives, what can I trust on it?"

- Applications and/or operating system may be backdoored ⇒ solution: reinstall OS and applications
- How to reinstall? Can't trust OS to reinstall the OS. ⇒ Boot Tails from a USB drive (Debian)
- Need to trust pre-boot BIOS, UEFI code. Can we trust it? ⇒ No! (e.g. ShadowHammer operation in 2018)

Hoca bunu şöyle anlattı: bir siteden bir dizüstü sipariş ettiniz. Uygulamada ya da işletim sisteminde arka kapı olabilir; çözüm işletim sistemini ve uygulamaları yeniden kurmaktır. Ama login için söylenen her şey her program için geçerli olabileceğinden aynı döngü yeniden yaşanır. Bunu bir kenara koyup oraya güvendiğimizi varsayalım. Peki işletim sistemi ilk açılışta neyle açılır? BIOS ya da onun yeni hali UEFI tarafından. Anakarttaki bu gömülü yazılıma güvenebilir miyiz? Hayır. 2018'de BIOS ve UEFI'nin kötü niyetli kod enjekte edecek şekilde güncellenmesini sağlayan bir saldırı çıktı. Hoca adının ("gölge çekiç") yerinde olduğunu söyledi: darbenin nereden geldiğini görmezsiniz bile; her şey tertemiz görünür ama altyapı kötüdür.

> **Ders sonrası not:** Hoca UEFI'yi "Universal Enhanced Firmware Interface" diye açtı; doğrusu "Unified Extensible Firmware Interface"tir.

Hoca eskiden anakartlar için sürekli BIOS/firmware güncellemesi yapıldığını hatırlattı: yeni donanımı kullanmak için yüklemek zorundasınız, ama beraberinde başka bir şeyin yüklenmediğini bilemezsiniz. Bugün BIOS güncellemeleri çoğunlukla işletim sistemi çalışırken, bir programla yapılabilmektedir; USB ya da CD'den açılış sırasına girmeye bile gerek yoktur.

> **Ek bilgi (derste anlatılmadı):** Slayttaki Tails, USB bellekten canlı olarak açılabilen, Debian tabanlı ve gizliliğe odaklı bir Linux dağıtımıdır. Kurulu işletim sistemine güvenilemediğinde yeniden kurulum bu tür dışarıdan açılan bir sistemle yapılabilir; ama açılış yine BIOS/UEFI üzerinden olduğu için güven sorunu bir alt katmana iner.

### 9.5 Trusted computing base

Soru "What can we trust?" sorusuna döner. Gerçek bir bilişim güvenliği perspektifiyle bakarsak hiçbir şeye güvenmememiz gerekir, çünkü her şey ele geçirilmiş olabilir. Ama bu durumda ilerleme şansı kalmaz, sıfır noktasına geri dönülür.

Çözüm **güvenilir hesaplama tabanıdır (trusted computing base)**: güvendiğimiz en temel çalışma ortamı. Örneğin "BIOS'a güveniyorum, çünkü içindeki kod kriptografik bir anahtarla korunuyor ve üreticisi onu kendisinin yerleştirdiğini söylüyor" deriz. Elbette bu kez üreticinin yerleştirdiği kodda arka kapı olabilir; ama bu güveni kabul edersek şu iki ilke uygulanır:

- Assume some minimum part of the system is not compromised.
- Then build a secure environment on top of that.

Yani en alttaki noktaya güven varsayılır ve sistemin geri kalanı onun üzerine kurulur.

## Örnek Sorular

**Soru 1** (ekrandan, 00:40:00; derste sözlü, 00:35:57: "Bu güvenlik yapısı bypass edilebilir mi?"): Zoom istemcisi yerelde 19421 portunda bir web sunucusu çalıştırıp `http://localhost:19421/launch?action=join&confno=[conference number]` isteğiyle toplantıya katılıyorsa, bu yapıya saldırı düzenlenebilir mi?

> **Çözüm (derste verildi):** Evet. Herhangi bir web sitesi (evil.com) kullanıcının tarayıcısı üzerinden bu isteği yerel web sunucusuna gönderebilir. Yerel sunucu isteğin yerel tarayıcıdan geldiğini görüp güvenir ve isteğin kötü niyetli bir siteden tetiklendiğini bilemez. Kullanıcı haberi olmadan toplantıya sokulur. Çözüm, gereksiz olan yerel web sunucusunu kaldırıp istemcinin ne yapacağını doğrudan Zoom sunucusundan öğrenmesidir.

**Soru 2** (ekrandan, 01:50:00): Can we trust the "login" program in a Linux distribution (e.g. Ubuntu)?

> **Çözüm (derste verildi):** Hayır. Login programında yazılan şifreyi kaydeden bir arka kapı olabilir. Kaynak kodunu inceleyip kendimiz derlesek bile derleyici login kodunu tanıyıp arka kapı ekleyebilir; derleyiciyi kaynak kodundan derlesek bile başlangıçtaki ikili derleyici hem derleyiciye hem login'e arka kapı yerleştirebilir. Kodu ikili koda dönüştüren parçaya güvenemiyorsak kaynak kodun temiz olması yetmez.

**Soru 3** (ekrandan, 01:55:00): I order a laptop by mail. When it arrives, what can I trust on it?

> **Çözüm (derste verildi):** Uygulamalar ve işletim sistemi arka kapılı olabilir; yeniden kurmak bir çözümdür, ama yeniden kurulumu yapan sisteme ve açılıştaki BIOS/UEFI koduna da güvenmek gerekir. ShadowHammer (2018) bu kodun da ele geçirilebileceğini gösterdi. Tam güvenlik açısından hiçbir şeye güvenilemez; pratik çözüm, sistemin küçük bir parçasının ele geçirilmediğini varsayıp güvenli ortamı onun üzerine kurmaktır (trusted computing base).

**Soru 4** (derste sözlü, 01:18:08; sohbetten gelen soru): SilentBanker örneğindeki saldırı bir keylogger mıdır?

> **Çözüm (derste verildi):** Evet. Zararlı yazılım banka giriş sayfasına JavaScript enjekte eder ve kullanıcının girdiği bilgiler saldırgana da gönderilir. Araya giren bileşen tarayıcı olduğu için bu saldırıya Man-in-the-Browser (MITB) denir.

## Dersin Toparlaması

Bu derste bilgisayar güvenliğinin neden bir problem olduğu üç neden üzerinden ele alındı: hatasız yazılım olmaması ve bazı hataların uygulama akışını değiştiren zafiyetlere dönüşmesi, sosyal mühendisliğin etkinliği ve zafiyetler etrafında oluşan büyük ekonomi. İstatistikler tarayıcı, Android ve ofis yazılımları gibi yaygın ürünlerin saldırı yüzeyinin büyüklüğünü gösterdi. Zoom vaka çalışması, gereksiz bir yerel web sunucusu ve yanlış kurulmuş bir güvenlik profili gibi tasarım kararlarının, kripto kullanılsa bile mahremiyeti nasıl yok edebileceğini somutlaştırdı. Ardından saldırganların motivasyonları (IP ve bant genişliği, kimlik bilgisi, fidye, veri hırsızlığı), şirketlerin veri kaybetme yolları ve bug bounty ile karanlık pazar arasındaki zafiyet pazarı incelendi.

Ders, Ken Thompson'ın "neye güvenebiliriz?" sorusuyla kapandı: login programından derleyiciye, işletim sisteminden BIOS/UEFI'ye kadar her katman ele geçirilmiş olabilir. Pratik çözüm, küçük bir güvenilir hesaplama tabanı varsayıp güvenli ortamı onun üzerine kurmaktır. Dersin devamında uygulama ve işletim sistemi güvenliği (sandboxing, erişim kontrolü, reference monitor, güvenlik testi), ardından web ve ağ güvenliği işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
