# Ders 2 Genişletilmiş Notu: Mobil İşletim Sistemleri ve Uygulama Geliştirme Yaklaşımları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Mobile Computing: Tanım ve Üç Alt Alan
- 2. Mobil Donanım: ARM, RISC ve Enerji
- 3. İşletim Sistemi Türleri ve Mobil İşletim Sisteminin Farkları
- 4. Mobil İşletim Sistemleri: Liste, Pazar Payı ve Tarihçe
- 5. iOS ve Android Karşılaştırması
- 6. Simülatör ve Emülatör
- 7. Sanal Asistanlar
- 8. Mobil Güvenlik
- 9. Mobil Uygulama Geliştirme Yaklaşımları
- Örnek Sorular
- Dersin Toparlaması

## 1. Mobile Computing: Tanım ve Üç Alt Alan

Ders, bir önceki haftada yapılan mobil teknolojiler girişinin üzerine kurulur: bu hafta mobil işletim sistemlerine ve mobil uygulama geliştirme yöntemlerine geçilir. Hoca önce mobile computing'in tanımını tahtaya yazdı (ekrandan, 00:10:00):

> "Mobile Computing is a technology that allows transmission of data, voice and video via a computer or any other wireless enabled device without having to be connected to a fixed physical link."

Tanımın kritik noktası, cihazın sabit bir fiziksel bağlantıya bağlı olmadan haberleşebilmesidir; mobiliteyi sağlayan budur. Mobile computing üç başlık altında incelenir: mobile communication, mobile hardware ve mobile software. Hoca bu başlıkları, mobil teknolojilerle ilgilenen biri için araştırma ve proje alanı seçmeye yarayan bir harita olarak sundu.

### 1.1 Mobile communication

Hoca öğrencilerden her başlık için örnek istedi. Bir öğrenci arka planda bir RESTful API'ye ya da ağ servisine bağlanıp veritabanından bilgi okumayı önerdi. Hoca bunun yanlış olmadığını ama daha net bir örnek vereceğini söyledi: near field communication (NFC). NFC'nin geliştirilmesi doğrudan mobile communication alanının konusudur. Bluetooth, Bluetooth Low Energy ve Wi-Fi da bu başlıkta sayılır.

**Soru:** 4G, 5G, GPRS gibi teknolojiler de bu başlığa girer mi? **Cevap:** Evet. Tahtada "GSM Operations" ve onun altında "Cellular Network → 5G" olarak yazıldı (ekrandan, 00:10:00). NFC ve Wi-Fi bir grupta toplanabilir, ama hücresel ağ tamamen ayrı bir alandır ve özellikle 5G üzerine şu anda ciddi çalışma yürütülmektedir.

**Soru:** Mars'taki bir araca yazılım yüklenmesi ve oradan fotoğraf aktarılması mobile computing kapsamına girer mi? **Cevap:** Hoca önce ülkelerin uzay çalışmaları için ayrı kurumlar kurduğunu ve bu çalışmaların uzaya gitme, uzayda yaşam koşulları, uzayda savunma ve robotlar, uzaydan görüntü aktarımı gibi alt başlıklara ayrıldığını anlattı. Fiziksel bir bağlantı olmadığı için uzaydan görüntü aktarımı mobile communication başlığında değerlendirilebilir. Oradaki koşullar ve aktarım yöntemleri farklıdır, ama genel olarak uydu haberleşmesi mantığıyla ilerler.

### 1.2 Mobile hardware ve mobile software

Mobile hardware için bir öğrenci katlanabilir ekranları ve 5G yongalarını önerdi; hoca bunların kesinlikle sayılabileceğini, ama alanın merkezinde başka konuların olduğunu söyledi: işlemci, bellek, SD kart ve telefon içindeki diğer bileşenler. Mobile software ise işletim sistemlerini, uygulamaları ve mobil uygulama geliştirme tekniklerini kapsar. Tahtada mobile hardware karşısına "ARM-based Microcontrollers", mobile software karşısına "Android Doze" ve "Mobile Operating System" yazıldı (ekrandan, 00:25:00).

## 2. Mobil Donanım: ARM, RISC ve Enerji

### 2.1 ARM ailesi ve komut setleri

**Soru:** Mobile hardware deyince akla gelen işlemci ailesi nedir? **Cevap:** ARM işlemciler. Hoca ardından bu ailenin hangi komut setini kullandığını sordu; bir öğrenci reduced instruction set cevabını verdi.

İşlemciler için iki temel komut seti yaklaşımı vardır: RISC (reduced instruction set) ve CISC (complex instruction set). ARM ailesinin Intel ailesine göre mobilde baskın olmasının nedeni RISC kullanmasıdır: daha temel ve basit komutlar kullanır, bu yüzden daha az enerji harcar. Karşılığında, özellikle hesaplama açısından karmaşık bazı işlerde CISC mimarisine göre performansı bir tık düşüktür.

> **Ek bilgi (derste anlatılmadı):** Intel ve AMD'nin masaüstü işlemcileri x86 ailesindendir ve CISC komut setini kullanır. RISC'te komutlar sabit uzunlukta ve basittir; bu, donanımı sadeleştirir ve güç tüketimini azaltır.

Mobil donanımda batarya kritik bir bileşendir, ama doğrudan bilgisayar mühendisliğinin çalışma alanı değildir. Üzerinde çok araştırma yapılmış başka bir bileşen ekranlardır: kapasitif ve rezistif dokunmatik ekranlar. Akıllı saatlerde de aynı hedef geçerlidir: donanım bileşenlerinin mümkün olduğunca küçültülmesi ve daha az enerji harcaması.

### 2.2 Apple'ın yardımcı işlemcisi

**Soru:** Apple telefonlarında ana işlemcinin yanındaki yardımcı işlemci (co-processor) ne için tasarlandı? **Cevap:** Bir öğrenci grafik işlemcisi olmadığını, bir başkası cihazların birbirine daha hızlı bağlanması için olabileceğini önerdi. Hoca asıl amacın sensör verisi olduğunu anlattı. Sensörlerden çok sık veri okunması gerekir; örneğin ivmeölçerden saniyede yüz kez veri alınması, bu iş ana işlemcide olsaydı ana işlemcinin hiç uyutulamaması demektir. Sensör kullanımı ve veri toplama frekansı arttıkça, işlemcinin belirli sürelerde uyutulması gerektiği görüldü. Sensörler çok az enerji tükettiği için onları işleyen işlemcinin de az enerji tüketmesi istendi; bu yüzden ek sensör bilgileri için yardımcı işlemci, temel işler için ana işlemci kullanıldı. Böylece ana işlemci, özellikle telefon kullanılmadığı zamanlarda, enerji tasarrufu sağlar.

> **Ek bilgi (derste anlatılmadı):** Apple bu yardımcı işlemcilere "M" serisi hareket yardımcı işlemcisi (motion coprocessor) adını verir; ilki büyük olasılıkla 2013'te iPhone 5s ile gelen M7'dir.

### 2.3 Yazılımsal enerji yönetimi: Android Doze

**Soru:** Telefonlar kapalı ve hareketsiz kaldığında daha az enerji tüketmek için işletim sisteminde yazılımsal bir mekanizma var mı? **Cevap:** Bir öğrenci sekiz çekirdekli işlemcilerde dört çekirdeğin az iş gerektiren durumlarda, diğer dördünün yoğun işlerde devreye girdiğini söyledi. Hoca bunun donanım tarafı için doğru olduğunu kabul etti: birden fazla çekirdek kullanan mobil cihazlar, bazı işlerde çekirdeklerin bir kısmını kullanmayıp enerji tasarrufu sağlayabilir. Ama sorduğu yazılım tarafıydı.

Yazılım tarafında Android'in işletim sistemine gömülü Doze mekanizması vardır. Doze telefonun hareket etmediği anları tespit eder, telefonun kullanılmadığını varsayar ve arka plan görevlerini azaltır. Hoca örnek olarak bir mesajlaşma uygulamasının yeni mesajları sorgulama sıklığını verdi: telefon kenarda duruyorsa bu tür ana işlemler yavaşlatılır ve sıklıkları azaltılır. Doze sonradan geliştirildi; makine öğrenmesi teknikleri kullanan daha sofistike yaklaşımlar da vardır. Android aynı zamanda araçta mı olduğunuzu, yürüyüp yürümediğinizi hesaplayabilir ve günlük hareket miktarını tutabilir.

## 3. İşletim Sistemi Türleri ve Mobil İşletim Sisteminin Farkları

### 3.1 İşletim sistemi türleri

İşletim sistemi, üzerinde çalıştığı donanımın kaynaklarını yöneten temel ana yazılımdır. Bilgisayarlarda desktop işletim sistemleri kullanılır. Bunun dışında server işletim sistemleri, real-time işletim sistemleri ve mobil işletim sistemleri vardır.

**Soru:** Başka işletim sistemi türleri var mı? **Cevap:** Bir öğrenci giyilebilir cihazlar için Tizen'i örnek verdi; hoca bunlara daha çok embedded operating system dendiğini söyledi. Her gömülü sistem için işletim sistemi yoktur, ama yakında küçük gömülü cihazlarda da küçük işletim sistemleri beklenir. Burada bir paradoks vardır: gömülü cihaz belirli bir görevi olan cihazdır, o zaman neden işletim sistemine ihtiyaç duysun? Görünen o ki gömülü sistemler zamanla tek bir görev yerine birden fazla görev üstlenmekte ve yetenekleri artmaktadır. Bir başka öğrenci robotlar için tasarlanmış ROS'u (Robot Operating System) önerdi; hoca bunu da onayladı.

Bu işletim sistemlerinin kendi alanlarında adlandırılmasının nedeni, çalıştıkları donanımın özelliklerine uygun tasarlanmaları gerektiğidir. Örneğin mobil işletim sistemi tasarlarken Linux çekirdeğini kullanmakta sorun yoktur; ama çekirdek dışındaki yetenekleri PC'den alırsanız birçok gereksiz özelliği mobile taşımış olursunuz. Öte yandan mobilde olması gereken bazı yetenekler PC işletim sisteminde yoktur: güç kaynağına bağlı bir PC'de enerji sorunu yoktur, aynı işletim sistemi bir telefonda çalışsaydı pil saatler mertebesinde tükenirdi. Bu yüzden her cihaz grubu için ayrı işletim sistemi tasarlanır.

### 3.2 İşletim sisteminin görevleri

Bir işletim sisteminin temel görevleri şunlardır:

- Process management
- Memory management
- Dosya sisteminin yönetimi
- Device driver yönetimi
- Networking
- Security

Mobil işletim sistemi bu görevlerin çoğunluğunu üstlenir.

### 3.3 Mobil işletim sistemini farklı kılan gereksinimler

Hoca mobil işletim sisteminin desktop işletim sisteminden farkını sordu ve öğrencilerin cevaplarını derledi:

- **Enerji ve kaynak kısıtı:** Taşınabilir cihazda batarya sınırlıdır; öncelikler değiştiği için performanstan kısıp pil ömrü kazanılabilir. Hoca bunu genel kaynak tüketimine genişletti. Eskiden telefonlar aynı anda iki uygulamayı yan yana çalıştıramazdı; çok çekirdekli işlemciler bunu son yıllarda mümkün kıldı.
- **Sensör verisinin işlenmesi:** Telefon masaüstü ya da dizüstü bilgisayara göre çok daha fazla sensör bilgisi toplar. Sensörlerden gelen kesmeler (interrupt) diğer kaynaklardan gelenlerden farklı yönetilmelidir, çünkü sensörler çok sık ve yüksek frekanslı veri üreten bileşenlerdir.
- **Tek kullanıcı:** Mobil işletim sistemlerinde aynı anda birden fazla kullanıcının kullanma imkanı yoktur. Bir öğrenci bazı üreticilerde misafir modu ve kilitli ayrı kullanıcı açılabildiğini söyledi; hoca bunun özel bir durum olduğunu, bilgisayardaki kadar ayrıntılı bir çok kullanıcı yapısı olmadığını, bunun da telefonun genelde tek kişi tarafından kullanılmasından kaynaklandığını belirtti.
- **Kablosuz bağlantı yönetimi:** Bir öğrenci kablosuz iletişim (Bluetooth, NFC, GSM) yoğun olduğu için güvenliğin önemli olduğunu söyledi. Hoca bu konuyu, telefonun kablosuz seçenekler arasında akıllıca geçiş yapması olarak genişletti: dışarıda hücresel veri, eve ya da işe gelince bilinen bir Wi-Fi erişim noktasına geçiş. Böylece büyük veriler Wi-Fi'dan indirilir ve enerji tasarrufu sağlanır. Son 7-8 yıldır bu geçiş işletim sistemi tarafından otomatik yapılır; ilk zamanlarda kullanıcı Wi-Fi'ı kendisi açıp kapatmak zorundaydı.
- **Gömülü uygulamalar ve sensör verisinin bilgiye dönüşmesi:** İşletim sistemi yerleşik sağlık uygulamalarıyla günlük yürünen mesafe, çıkılan merdiven sayısı, kalp ritmi gibi verileri saklar.

Hocanın özeti: mobil işletim sisteminin bilgisayardan en önemli farkı, hem sürekli çevrimiçi kalmak için bağlantılar arasında geçiş yapmak zorunda olması hem de farklı sensörlerden gelen veriyi en kısa sürede bilgiye dönüştürmekten sorumlu olmasıdır.

## 4. Mobil İşletim Sistemleri: Liste, Pazar Payı ve Tarihçe

### 4.1 Tahtadaki liste

Hoca öğrencilerle birlikte mobil işletim sistemlerini tahtaya yazdı, sonra hâlâ yaşayanları işaretledi (ekrandan, 00:55:00):

| İşletim sistemi | Hâlâ yaşıyor (tahtada işaretli) |
|---|---|
| iOS | evet |
| Android | evet |
| Symbian | hayır |
| Windows Phone | hayır |
| BlackBerry OS | hayır |
| KaiOS | evet |
| Tizen | evet |
| Bada | hayır |
| Kali Linux | hayır |
| Harmony | evet |
| Sailfish | evet |
| Ubuntu Touch | evet |

Listedeki Kali Linux'u bir öğrenci telefonda çalıştırabildiğini söyleyerek önerdi; hoca bu konuyu bilmediğini söyledi. Hoca sıralamadaki "vardı" kelimesine dikkat çekti: bu alanda her şey hızla tarih oluyor. Tizen için "var ile yok arası" dedi.

> **Ek bilgi (derste anlatılmadı):** Kali Linux bir telefon işletim sistemi değil, güvenlik testleri için hazırlanmış bir Linux dağıtımıdır; mobil cihazlarda büyük olasılıkla Kali NetHunter adlı sürümüyle Android üzerinde çalıştırılır.

### 4.2 Pazar payı

Hocanın son istatistiklerden verdiği yaklaşık değerler: Android yaklaşık %75, iOS yaklaşık %25, KaiOS %1'in altında. Bu, artık Windows Phone, BlackBerry OS ve Symbian'ın olmadığı bir dünyada fiilen iki işletim sisteminden söz edildiğini gösterir. PC dünyasında Linux, macOS ve Windows vardır, ama mobil dünya daralmıştır. Sailfish, Ubuntu Touch, KaiOS gibi alternatiflerin çoğu Linux çekirdeğini kullanır ve büyük ölçüde topluluk projesi olarak yaşar. Hocaya göre şu anki durumu değiştirecek, arkadan gelen bir işletim sistemi görünmüyor.

### 4.3 Tarihçe

**Soru:** İlk mobil işletim sistemi hangisidir? **Cevap:** Symbian. Nokia tarafından kullanılan Symbian, telefonlardaki ilk mobil işletim sistemi kabul edilir (yaklaşık 2000'lerin başı). Palm OS gibi sistemleri ilk sayanlar da vardır, ama onlar telefon değil avuç içi bilgisayarlar içindir. O dönemin telefonlarında fotoğraf çekme, hesap makinesi, mesajlaşma, telefon görüşmesi ve biraz oyun vardı; büyük ekran yönetimi ya da çok sayıda kablosuz iletişim protokolü söz konusu değildi. İlk akıllı telefon 2007'de iOS ile, ardından Google'ın Android'iyle hayatımıza girdi.

**Soru:** Android'in en son sürümü nedir? **Cevap:** Bir öğrenci 10 olduğunu, bu yıl 11'e geçmesi gerektiğini söyledi; hoca da en son kararlı sürüm olarak 10'u bildiğini, her yıl yeni bir sürüm geldiğini söyledi. Hoca ardından "14 sürümü şu anda en güncel sürüm" dedi ve alt sürümlerin her ay güncellendiğini ekledi.

> **Ders sonrası not:** Derste Android'in en son kararlı sürümü olarak 10 söylendi; dersin yapıldığı tarihte en güncel kararlı sürüm büyük olasılıkla Android 11'di (Eylül 2020'de yayımlandı). Hocanın andığı "14" sürümü büyük olasılıkla iOS 14'tür.

## 5. iOS ve Android Karşılaştırması

iOS ve Android'in işletim sistemi olarak görevleri çoğunlukla ortaktır, ama rekabet halinde oldukları için yetenekleri farklıdır. Hoca farkları öğrencilerden topladı ve her birini açıkladı.

### 5.1 Lisans ve güvenlik

iOS kapalı kaynak kodludur (proprietary license), Android açık kaynaktır. Apple iOS'u şirket içi stratejileri doğrultusunda, topluluktan destek almadan tamamen kendi kaynaklarıyla geliştirir. Bu, iOS'u özellikle güvenlik alanında Android'e göre bir tık önde tutar.

### 5.2 Cihaz çeşitliliği ve donanım uyumu

iOS belirli bir donanım üzerinde çalıştığı için daha az değişkenle uğraşır, bu yüzden daha performanslı ve verimlidir. iOS'un cihaz çeşitliliği çok düşük, Android'inki çok yüksektir. Android'de her üretici (Samsung, HTC, OPPO ve diğerleri) cihazının özelliklerini kullanmak için kendi ROM'unu hazırlamak ve her yeni güncellemeye müdahil olmak zorundadır. Apple donanımı da kendi çatısı altında ürettiği için yazılım-donanım uyumu en üst noktadadır.

Hoca bunu bir benzetmeyle anlattı: bir kıyafeti herkese uyacak şekilde dikemezsiniz. iOS el işçiliğiyle tek tip üretim gibidir; Android ise genel kalıplara göre makineyle yapılan fason üretime benzer. İnce ayrıntıya bakınca fark net görülür. Bu farkın görüldüğü yerlerden biri batarya tüketimidir: Android cihazlar iOS ile yarışabilmek için daha büyük bataryalar kullanır; güç tüketimine bakıldığında iOS çok daha etkilidir.

### 5.3 Güncellemeler

iOS'ta güncellemeler planlı ve programlı gelir, en eski telefonlara bile yeni sürüm ulaşır. Android'de bunun garantisi yoktur: güncelleme bir ay sonra, beş ay sonra gelebilir ya da hiç gelmeyebilir. Android 8'de kalan bir cihaz 9'un yeni özelliklerini, güvenlik iyileştirmeleri dahil, kullanamaz. Donanım çeşitliliği çok fazla olduğu için Android tarafı güvenlik için her zaman daha fazla çözüm üretmek zorunda kalır.

### 5.4 Uygulama yükleme ve yayınlama

Bir öğrenci Android'de market dışı uygulama yüklenebildiğini, iOS'ta yüklenemediğini söyledi. Hoca bunun güvenliğe dayandığını ve kullanıcı memnuniyetini de etkilediğini anlattı. Android geliştiricilere, son dönemde kısıtlasa da, arka plan servislerinden tüm kaynaklara kadar geniş erişim verir; geliştiriciler bu yüzden memnundur. iOS ise hangi bileşeni hangi amaçla kullanacağınıza karışır, belirli görevler dışında kullanıma izin vermez, uygulamayı kontrol eder ve bir aksaklık bulursa yayına almaz. Android'de de kontrol vardır ama o kadar sıkı değildir. Bunun sonucu olarak iOS'ta gereksiz (junk) uygulama sayısı düşüktür; Android'de önemli oranda vardı, ama son dönemde ciddi bir temizliğe gidildi.

Android'de izin verirseniz market dışı bir uygulamayı rahatça yükleyebilirsiniz. iOS'ta uygulama yüklemek için ya geliştirici modunda bir Mac cihazınız olmalı ya da uygulamayı App Store'dan indirmelisiniz.

**Soru:** iOS'ta bunun dışında hangi seçenek vardır? **Cevap:** Jailbreak. Android'deki karşılığı telefonu root'lamaktır.

Jailbreak ya da root yapıldığında her türlü yetkiye ve tüm kaynaklara erişim imkanı doğar. Normalde firmalar kullanıcıyı belirli bir alanın içinde tutarak alttaki bileşenleri korumak ister. Root ya da jailbreak yapan kullanıcı cihazın performansını artırabilir, işletim sisteminin bazı yüklerinden kurtulabilir; ama en büyük problem güvenliktir: artık ne garanti kapsamında korunursunuz ne de bilgilerinizin çalınmasına karşı bir çözüm üretme şansınız kalır. İki platformda da bunu yapmak mümkündür.

### 5.5 Programlama dilleri ve SDK'lar

iOS'ta Swift ve Objective-C, Android'de Kotlin, Java ve native düzeyde yazmak için C/C++ kullanılır. Native programlama, işletim sistemi üreticisinin sunduğu SDK'larla program geliştirmek demektir: iOS SDK ve Android SDK. Android ayrıca NDK (Native Development Kit) sunar; bu, alt katmanda donanıma yakın, daha performanslı ve daha enerji verimli kod yazmayı sağlar. iOS'ta bu daha kısıtlıdır; C kullanılabilir ve Objective-C zaten C'nin nesne yönelimli bir türevidir. Hocanın hatırladığı kadarıyla 2014'ten beri iOS'ta Swift kullanılır ve Swift çoğu noktada performans ve geliştirme hızı bakımından Objective-C'den başarılı kabul edilir.

### 5.6 Bellek ve dosya erişimi

Bir öğrenci iOS'ta SD kart takılamadığını hatırlattı. iOS cihazlarda gelen hafızayı genişletme şansı yoktur; cihazlar belirli kapasitelerle satılır ve veriler dahili (onboard) bellekte saklanır. Android'de iki bellek vardır: internal memory ve external memory. Internal memory karta yerleşik bir modüldür; yetmezse SD kart takılarak external memory kullanılır. External memory'nin sorunu dışarıdan müdahaleye açık olmasıdır: kart çıkarılıp başka bir yere takılabilir. Bu yüzden Android uygulamaların ve hassas bilgilerin internal memory'de tutulmasını tavsiye eder. Veri saklama konusuna gelindiğinde dosyaların fiziksel olarak bu iki yerde saklanabildiği görülecek.

### 5.7 Custom ROM, ADB ve kurumsal yönetim

- **Custom ROM:** Google Android'in tek bir sürümünü geliştirir; Samsung gibi üreticiler bunu alıp kendi özelliklerini ekler (özel ana ekran, daha hızlı yazmak için özel sanal klavye). Böylece hem kendi yerleşik özelliklerini katarlar hem de Android'in yetersiz kaldığı bazı noktalarda performansı yükseltirler. iOS birkaç cihaz üzerinden yönetildiği için buna ihtiyaç yoktur.
- **Komut satırı:** Bir öğrenci Android'de basit Linux komutları çalıştırılabildiğini söyledi. Hoca Android'in ADB üzerinden cihaza erişim imkanı verdiğini, bunun testleri hızla yapmayı ve yeni uygulama fikirlerini denemeyi kolaylaştırdığını anlattı. iOS'ta ise yalnız onun verdiği kapsamda iş yapılabilir; özellikle arka plan işleri, arka planda enerji tüketimini en aza indirmek için kısıtlanmıştır.
- **Mobile device management (MDM):** Bir öğrenci Android'de bir firmanın cihazı belirli bir görev için kısıtlayabildiğini söyledi. Hoca bunun MDM konusu olduğunu anlattı: cihazı veren kurum saha çalışanlarını konum dahil analiz edebilir, kullanılacak uygulamaları belirleyebilir. Şirketler bunun için daha çok Android telefonları tercih eder, çünkü iOS bu tür özelleştirmeye izin vermez.
- **USB erişimi:** Android telefon bilgisayara takıldığında bir USB depolama cihazı gibi dosya sistemine erişilebilir. iOS'un kendi mekanizması vardır; bir dönem iTunes üzerinden erişiliyordu. iOS bunun için macOS cihazı ya da başka bir işletim sisteminde uygun bir yazılım gerektirir.

### 5.8 Geliştirme ortamı: Apple cihazı şartı

Bir öğrenci iOS geliştirmek için en az bir Apple cihazı gerektiğini, Android'de ise çeşitli emülatörler kullanılabildiğini söyledi. Hoca bunu doğruladı: iOS tarafında geliştirmek için mutlaka bir Apple cihazına ihtiyaç vardır; Apple test aşamasında bile uygulamanın gerçek bir iOS cihazında denenmesini bekler. Android ise "cihazın olmasa da sana emülatör sunuyorum" der. iOS'ta bunun karşılığı simülatördür.

## 6. Simülatör ve Emülatör

### 6.1 Sınıf tartışması

Hoca simülatör ile emülatör arasındaki farkı her yıl sorduğunu, çok kullanılmalarına rağmen temel farkların bilinmeyebildiğini söyledi. Bir öğrenci simülatörün uygulamayı gerçekten çalıştırmadığını, çalışıyormuş gibi temsili olarak gösterdiğini; emülatörün ise yüzde yüz native olmasa da gerçekten çalıştırdığını söyledi. Hoca cevabın yüzde doksan doğru olduğunu söyleyip ekleme yaptı: emülatör donanımdaki davranışları birebir aktaran bir yazılım ortamıdır.

Bunun üç sonucu vardır:

- Emülatör yazmak çok zor bir iştir. Android birçok marka ve modelin telefonunu emüle etme imkanı verir.
- Emülatör gerçek hayata yakın bir test imkanı sunar.
- Emülatörler yavaş çalışır, çünkü donanımı birebir taklit etmeye çalışır. Android'de kod yazanlar emülatörün ne kadar yavaş olduğunu bilir.

Simülatör ise ortamı fikir vermek için canlandırır: uygulama bir telefonda üç aşağı beş yukarı nasıl görünürdü, onu gösterir. Ama performans, arka planda belleğin sıkışık olması gibi durumların karşılığını simülatörde alamazsınız. Apple bunu bir strateji olarak kullanır ve emülatör geliştirmez: kod gerçek donanımda çalışacaktır; emülatördeki gerçek donanımdan en ufak farklı bir deneyimle test edilip yayımlanan uygulama kullanıcı deneyimini kötü etkileyebilir. Apple bu riske girmez, yalnız fikir veren bir simülatör sunar.

**Soru:** Emülatörler sanal makinedir, simülatör değildir diyebilir miyiz? **Cevap:** Tam olarak böyle söylenemez; ikisi de sonuçta yazılımdır. Hoca farkı iki benzetmeyle açıkladı. Simülasyon, örneğin İstanbul trafiğini simüle etmek gibidir: belli oranda trafik çıktığında ya da yağmur yağdığında ne kadar yoğunluk oluşacağını kabaca gösterir, genel bir fikir verir. Uçuş simülatörü oyunlarında da bir uçuş deneyimi yaşanır, ama gerçek rüzgar gibi koşullar tamamen modellenmez. Emülatör ise Boeing ya da Airbus gibi firmaların pilot eğitimi için kurduğu, uçağın hareketini tamamen yansıtan, kanat açısı değiştiğinde sarsıntının koltuğa kadar iletildiği ortama benzer; pilotlar burada saatlerce uçtuktan sonra gerçek uçağa geçer. Bu yüzden emülatöre "sanal cihaz" demek tam doğru olmaz.

### 6.2 Tahtadaki tanımlar ve karşılaştırma

Hoca bu konuyu slayta koymadığını, not alınmasını istediğini söyleyerek tahtaya yazdı (ekrandan, 01:25:00):

- **Simulation:** "A simulation is a system that behaves similar to something else, but is implemented in an entirely different way. It provides the basic behaviour of a system but may not necessarily abide all of the rules of the system being used."
- **Emulation:** "An emulation is a system that behaves exactly like something else and abides by all of the rules of the system being emulated."

| Emulators | Simulators |
|---|---|
| Makine seviyesi (assembly) dillerle yazılır | Yüksek seviye dillerle yazılır |
| Hata ayıklamaya (debugging) daha uygundur | Hata ayıklama için zayıftır |
| Complete re-implementation | Partial re-implementation |

Emülatörün düşük seviye dillerle yazılması zorunludur, çünkü donanımı birebir taklit etmenin başka yolu yoktur. Simülatörler daha genel yazıldığı için yüksek seviye dillerle geliştirilebilir.

### 6.3 Derste test için tercih

iOS simülatör, Android emülatör kullanır. Bu ders kapsamında hoca mümkün olduğunca testlerin gerçek telefonlar üzerinde yapılmasını istedi. Gerekçe emülatörün kötü olması değil, test sırasında çok kaynak tüketip bilgisayarı yavaşlatmasıdır. Telefon yoksa emülatör iyi bir alternatiftir; sensörlere kadar senaryo uygulama şansı verir.

> **Hocanın vurgusu:** Elinizde hazır bir telefon varsa uygulamaları o telefon üzerinde çalıştırmanız tercih edilir.

## 7. Sanal Asistanlar

Bir öğrenci farklar yerine benzerliklerden söz etti: iki platformda da sanal asistan vardır (Google Assistant ve Siri). Telefon dışındaki sanal asistanlar olarak Microsoft Cortana ve Amazon Alexa sayıldı.

**Soru:** Telefondaki asistanlarla Cortana ya da Alexa arasında fark var mı? **Cevap:** Bir öğrenci Alexa gibi asistanlarla evdeki cihazların kontrol edilebildiğini söyledi. Hoca telefondaki sanal asistanların şu anda daha çok sesli komutlara hızlı bilgi döndürmek ve basit işler (hava durumu sormak, müzik çalmak) üzerine kurulu olduğunu söyledi.

**Soru:** Gelecekte asistanların ne tür işler yapmasını bekliyorsunuz? **Cevap:** Bir öğrenci "şu olduğunda şunu yap" tarzı koşullu komutlar önerdi: örneğin batarya %40'ın altına düşünce düşük güç moduna geçmek ya da eve gelindiği baz istasyonlarından anlaşılınca Wi-Fi'ı açmak; bunlar bugün ayrı uygulamalarla yapılabiliyor. Bir başka öğrenci ışığı söndürmek, sıcaklığı artırmak gibi eylemleri önerdi. Hoca akıllı evlere, akıllı binalara ve akıllı araçlara doğru hızla gidildiğini söyledi. Örnek olarak telefondan gönderilen dijital anahtarla, anahtar olmadan aracın başkası tarafından açılabilmesini verdi. Evlerde de dijital kilitlere geçiliyor, ama mekanik ve dijital kilit arasında önemli riskler vardır. Hoca, beş yıl önce mobil ödemenin ciddi bir risk taşıdığını, bugün kademeli güvenlik modelleriyle telefonla ödemenin yaygınlaştığını hatırlattı.

## 8. Mobil Güvenlik

### 8.1 iOS'un temeli: Darwin

Hoca güvenlik konusuna geçmeden önce, programlamaya hemen geçmek istemediğini, çünkü bu konuların bir kısmının bu ayrıntıda bilinmeyebileceğini söyledi ve sordu: **Soru:** iOS hangi işletim sistemini temel alır? **Cevap:** Öğrenciler önce Unix, sonra macOS dedi; hoca daha özel bir isim istedi. Doğru cevap Darwin OS'tur. Apple sıfırdan bir işletim sistemi yazmadı, var olanları sadeleştirdi. Hocaya göre IoT cihazları için işletim sistemleri yaygınlaştığında da muhtemelen var olan işletim sistemlerinin sadeleştirilmiş halleri kullanılacaktır; çekirdekte hepsi aynı kaynak yönetimi mekanizmasını kullandığı için sıfırdan icat yoluna genelde gidilmez.

<!-- BELİRSİZ: Hoca Darwin adının kökenine dair bir şey söyledi ("Darwin ... isminden geliyor"), altyazı bozuk olduğu için aktarılmadı. -->

### 8.2 Güvenliğin iki boyutu

Bir öğrenci Android'de uygulamaların hangi izinleri kullanacağının seçilebildiğini söyleyince hoca güvenliğin iki boyutu olduğunu belirtti: verinin korunması için izinlerle ilgili düzenlemeler ve telefona erişimle ilgili düzenlemeler. Önce erişim konuşuldu.

### 8.3 Telefona erişim yöntemleri

- **Parmak izi (fingerprint) ve Face ID:** Telefonu açmak ve kilitli tutmak için en önemli iki yöntem.
- **Parola (PIN):** Biyometrik yöntemlerin işe yaramadığı durumlarda kullanılır. Standart PIN son yıllarda 4 haneden 6 haneye çıkarıldı; ekran kilidi ve uygulamaları korumak için kullanılır.
- **Desen (pattern):** PIN'e benzer bir koruma.
- **Ses tanıma (voice recognition):** Doğrudan telefonda olmasa da bazı firmalar sesten kişinin kim olduğunu doğrular.

### 8.4 Tek kullanımlık şifreler ve Level of Assurance

Hoca web sitelerine girişte kullanılabilecek tek şifre gibi yapılara ilgi olup olmadığını sordu. Bir öğrenci Google'ın bir doğrulama uygulamasının hesaplara giriş için kısa süreli tek kullanımlık şifre verdiğini söyledi. Hoca soruyu farklı kastettiğini, ama tek kullanımlık şifrelerin de ayrı bir konu olduğunu belirtti. Bankacılık uygulamalarında kendi şifrenizin dışında bir mobil şifre ya da cep şifresi oluşturabilirsiniz; şifre SMS ile ya da son dönemde bankanın uygulaması üzerinden gelir. Bunlar alışverişte ve kredi kartı harcamalarında kullanılan iki ya da üç adımlı kimlik doğrulama mekanizmalarıdır.

<!-- BELİRSİZ: Öğrencinin andığı uygulamanın adı altyazıda bozuk ("8 variance"); büyük olasılıkla Google Authenticator. Öğrenci şifrenin 15 saniyelik olduğunu söyledi. -->

> **Ders sonrası not:** Öğrenci şifrenin 15 saniyelik olduğunu söyledi; Google Authenticator gibi TOTP uygulamalarında kodlar büyük olasılıkla varsayılan olarak 30 saniyede bir yenilenir.

Kimlik doğrulamanın seviyeleri vardır: Level of Assurance (LoA) 1, 2, 3, 4. Hoca burada "şifreleme" yerine "authentication" demenin daha doğru olduğunu belirtti. Gelinen son nokta, kimlik doğrulamanın SIM kart üzerinde yapılmasıdır: böylece işlem telefonun üzerindeki müdahalelerden kurtarılır ve en alt seviyede gerçekleşir. Özellikle LoA 2 ve LoA 3 son dönemde yaygınlaşmaya başlamıştır.

### 8.5 Uygulama seviyesinde güvenlik

Telefondaki bilgilerin korunması da önemlidir ve uygulamaya özgü çözümler vardır. Anlık mesajlaşma uygulamaları kendi özelinde konuşmanın uçtan uca şifreli olduğu garantisini verir. İşletim sistemi seviyesinde korumalar olsa da, bir uygulama tasarladığınızda onun içindeki bilgilerin korunmasından siz sorumlu olursunuz. Gizli belgeler bile artık e-posta yerine anlık mesajlaşma uygulamalarıyla paylaşılıyor; bunun bilgi çalınması gibi riskleri vardır, uygulamalar bu yüzden uçtan uca şifreleme sunar. Hocaya göre regülasyonlar gereği kurum ve devlet belgelerinin yurt dışı kaynaklı uygulamalar üzerinden paylaşılması kısıtlanacak, kurumlar kendi mekanizmalarını daha sık kullanmaya başlayacaktır.

### 8.6 İşletim sistemi seviyesinde güvenlik: bootloader ve izinler

**Soru:** İşletim sistemi seviyesinde, telefona girişin ve kimlik doğrulamanın dışında hangi güvenlik önlemleri vardır? **Cevap:** Bir öğrenci işletim sisteminin değiştirilememesi için bootloader kilidini söyledi: bootloader kilidi açılmadan ROM yüklenemez. Bir başkası, uygulamanın kamera gibi sensörler için izin istemesi gerektiğini söyledi.

Hoca izin konusunu uygulama geliştirirken dikkat edilmesi gereken çok önemli bir nokta olarak açtı. Rehber, kamera, galeri, mesajlar gibi kullanıcıya özel bilgilere ya da cihazın donanım özelliklerine erişmek için artık statik ya da dinamik olarak izin alınması gerekir. Android'de iki yol vardır: izin AndroidManifest dosyasına yazılır, ama izin türüne bağlı olarak manifest yetmez ve izin kod içinde çalışma anında (runtime) kullanıcıya sorularak alınır. Son dönemde izinler daha çok runtime'da isteniyor. İkinci değişiklik şudur: eskiden izin bir kez verilir, sonra uygulama sınırsız erişebilirdi; şimdi uygulama her seferinde sorar: "Bu seferlik mi izin vermek istiyorsun, yoksa genel mi?" İzinlerin hem çeşidi hem sayısı gün geçtikçe artıyor.

> **Hocanın vurgusu:** Uygulama geliştirirken izin kısımlarını çok dikkatli kollamak gerekiyor.

### 8.7 Framework kullanımı

**Soru:** Güvenli bir uygulama için kodu doğrudan bir editörde yazmak yerine ne kullanmanız istenir? **Cevap:** Öğrenciler önce git ya da katmanlı mimariyi önerdi; doğru cevap framework'tür.

Framework, hazır kütüphanelerin sunulduğu bir yapıdır. Etkisi iki yönlüdür: hazır kodları kullanımınıza sunar ve belirli bir kod standardı dayattığı için güvenlik açıklarından en az etkilenmenizi sağlar. Aklınıza gelmeyen bazı kontrolleri, kullandığınız yapıya göre framework kendiliğinden kodun içine yerleştirir. Hoca bu yüzden, yalnız güvenlik için değil, uygulama geliştirirken mutlaka bir framework tercih edilmesini istedi; artık Notepad ya da benzeri bir editörde düz yazarak uygulama geliştirme dönemi kalmadı. Örnekler: PHP'de Laravel, iOS'ta Cocoa Touch.

Android Studio hem framework hem IDE (Integrated Development Environment) olarak görülebilir. İkisi birbirine benzer, ama IDE daha çok geliştirme sürecine yönelik imkanlar verirken framework kütüphane ya da API düzeyinde imkan sağlar.

### 8.8 Arayüzler

Hoca iki platformun farklı fiziksel arayüzler de kullandığını hatırlattı: Android cihazlar USB Type-C, iOS ise Lightning kullanır. Bu biraz pazarlama işidir; Apple kendi arayüzlerini, çevre birimlerini ve aksesuarlarını kullandırmayı tercih eder. Ortak kullanılan mekanizmalar da vardır; NFC bunlardan biridir, ama hocaya göre iOS bu konuda hâlâ dirençlidir ve izin verildiği söylense de yaygınlaştığı görülmemiştir.

## 9. Mobil Uygulama Geliştirme Yaklaşımları

### 9.1 Beş yaklaşım

**Soru:** Mobil uygulama geliştirmede hangi temel yaklaşımlar kullanılır? **Cevap:** Bir öğrenci Android Studio'da Java ya da Kotlin kullanmayı söyledi; hoca bunun yaklaşımlardan yalnız birine karşılık geldiğini belirtti. Bir başkası nesne yönelimli programlamayı önerdi; hoca nesne yönelimli, yapısal ve fonksiyonel programlamanın genel programlama yaklaşımları olarak doğru olduğunu, ama sorunun mobil dünya için olduğunu söyledi. Bir öğrenci native, cross-platform ve progressive web app cevabını verdi.

Tahtaya yazılan beş yaklaşım (ekrandan, 02:10:00):

- Native Development
- Cross-Platform Tools Development
- Hybrid App Development
- Mobile Web Development
- Progressive Web App Development

Hoca mobile web development ile progressive web app'in biraz iç içe geçtiğini belirtti. Bir öğrenci Flutter'ın web ve gömülü sistem (araç içi uygulamalar) desteği verdiğini söyledi; hoca bunu bilmediğini, bakacağını, belki telefonun ötesindeki gömülü cihazlar için daha geniş bir programlama mantığı kurmaya yönelik bir yapı olabileceğini söyledi.

### 9.2 Native development

Bir öğrenci native geliştirmeyi çevrimdışı, yalnız o telefonda çalışan uygulama olarak tanımladı; hoca bunun doğru olmadığını söyledi. Bir başka öğrenci işletim sistemi yayıncılarının önerdiği ortamlarda (iOS için Swift, Android için Android Studio) geliştirme dedi; hoca bunu toparladı:

Native development, mobil işletim sistemini geliştiren üreticilerin yayımladığı software development kit'leri kullanarak yapılan uygulama geliştirmedir. Apple'ın verdiği yapı iOS SDK, Google'ın verdiği yapı Android SDK'dır. Bunlar firmaların sunduğu, donanımın tamamına erişen saf geliştirme ortamlarıdır.

Native geliştirmenin artıları:

- Donanımın yetenekleri maksimum düzeyde kullanılır. Diğer dört yöntem bir katman üzerinden programlama yaptırır ve bazı donanımlara erişim ya yoktur ya da kısıtlıdır.
- UI bileşenlerine ve izin alınan donanıma doğrudan erişilir; en iyi kullanıcı deneyimi (UX) ve arayüz (UI) sağlanır.
- Uygulama bir dönüşümden geçmediği için enerji tüketimi ve kod boyutu bakımından avantajlıdır.

Android'de programlama dili olarak Java ve Kotlin, ek olarak C ve C++ kullanılır; iOS'ta Swift kullanılır, Objective-C desteği hocanın bildiği kadarıyla sürüyor. Swift biraz daha betik diline yakındır ve Objective-C'nin karmaşık yapısını ortadan kaldırır; Kotlin de aynı şekilde Java'nın birçok yükünden arındırılmış, olumlu karşılanan temiz bir dildir. Hoca bu derste Kotlin anlatmayacağını, amacın bir dil öğretmek değil, mobil dünyadaki incelikleri ve geliştirme tekniklerini aktarmak olduğunu söyledi.

> **Hocanın vurgusu:** Android'de Java mı Kotlin mi sorusu varsa cevap doğrudan Kotlin'dir; kod büyüklüğü ve verimlilik bakımından daha olumlu sonuç verir.

Native geliştirmenin dezavantajı: bu alanda bilgi sahibi kişilere ihtiyaç vardır ve tek bir kodla iki platform için uygulama üretilemez. iOS yazan bir kişiye ve Android yazan bir kişiye ihtiyaç vardır; bu hem maliyet hem uzayan bir süreç demektir.

### 9.3 Cross-platform tools

Bu sorunu çözmek için cross-platform araçlar üretildi; mantıkları "write once, run anywhere" (WORA) yaklaşımıdır. İlk çıktıklarında iOS, BlackBerry, Windows Phone, Android gibi çok sayıda platformu desteklemeye çalıştıkları için UI bileşenleri ve kullanıcı deneyimi çok kötüydü. Hoca bu dersi anlatmaya ilk başladığında cross-platform araç kullanmak isteyene "uzak dur" dediğini, ama bugün ciddi ve başarılı alternatifler olduğunu söyledi.

**Soru:** En popüler iki cross-platform aracı hangisidir? **Cevap:** Flutter ve React Native. **Soru:** Flutter hangi dili kullanır? **Cevap:** Google'ın geliştirdiği Dart dili.

Hoca dil sayısının çokluğunu takip etmenin zor olduğunu, ama dillerin genel yapısının benzer olduğunu, yalnız kuralların ve bazı komutların yazımının değiştiğini söyledi; C'den türeyen C++, C# ve Java gibi diller C'nin sözdizimini kullanır. Bu yüzden dil öğrenmek büyük bir problem değildir. Asıl önemli olan cross-platform araçların ürettiği kodun verimliliğidir: kod boyutu ve enerji tüketimi.

Bir cross-platform araç seçerken sorulacak başlıca ölçütler:

- Hangi işletim sistemlerini destekliyor?
- Ürettiği kodun verimliliği nasıl?
- Native bileşenleri ne kadar destekliyor?

**Soru:** React Native ve Flutter'ın rakipleri kimlerdi, hangileri hâlâ var? **Cevap:** Öğrencilerin çoğu bilmediğini söyledi. Bir öğrenci Xamarin'i önerdi; hoca onayladı: C# kullanır ve diğerlerine göre görece eski bir araçtır. Ionic ve PhoneGap da sayıldı. Bir öğrenci Flash üzerinde ActionScript ile geliştirilen eski bir yapıyı hatırladı; hoca bunun doğru olabileceğini ama devam etmediğini söyledi.

<!-- BELİRSİZ: Cross-platform araçlar sayılırken altyazıda "Epsilon" ve "birthday challenge" gibi bozuk geçen adlar var; hangi araçlar olduğu anlaşılamadı. -->

**Soru:** Bu framework'lerde ağırlıklı olarak hangi dil kullanılır? **Cevap:** JavaScript. Cross-platform dünyasının parlayan yıldızları JavaScript, CSS ve HTML'dir. Kolay öğrenilir, web teknolojilerinde standart haline gelmiştir ve web uygulaması olarak hemen her şey yapılabilir; bu yüzden birçok yeni cross-platform aracı bu dillerle kodlama imkanı sunar. React Native de bunun üzerine kuruludur. Xamarin'in C# kullanmasının nedeni, başlangıçta Windows telefon uygulamaları yazmak için oluşturulmuş olmasıdır; Windows o tarafı sürdüremedi ve Xamarin bugün diğer platformlar için uygulama geliştirmeye yarar. Google ise Flutter'da yeni bir dile, Dart'a gitti.

Web dillerini kullanmanın sıkıntılarından biri, JavaScript komutlarının farklı tarayıcılarda farklı ele alınmasıdır. Ama bir cross-platform aracının dönüştürücü API'leri yazılan yapıyı iOS ve Android'deki UI bileşenlerine düzgün dönüştürebiliyorsa, UI ve UX çok yüksek bir noktaya erişir. React Native'in başarısı buradan gelir: işlevsel olarak zaten belli bir noktaya gelmişti, görsel olarak da neredeyse native kadar UI bileşenleri üretebildiği için bu araçlar native ile ciddi biçimde yarışır hale geldi. Kameraya erişim, düşük seviye telefon özellikleri ve konum tabanlı servislerle ilgili büyük sıkıntılar kalmadı.

Hocanın değerlendirmesi: React Native ya da Flutter ile uygulama geliştirmek isteyene, birkaç teknik soru sorduktan sonra "neden olmasın, hemen başlayın" der; beş yıl önce olsa tereddüt ederdi. Zamanın değerli olduğu bir noktada iki ayrı yazılımcı yerine bu konuda uzman bir kişiyle iki platforma uygulama geliştirilebilir. Ancak oyunlar gibi performans gerektiren ya da çok düşük seviyeli işlerde native hâlâ tartışmasız tercih edilmelidir. Native development'ı bilmek yine de önemlidir.

### 9.4 Hybrid app development

**Soru:** Hybrid app development nedir, cross-platform'dan farkı ne? **Cevap:** Bir öğrenci uygulamanın bir kısmının native, bir kısmının cross-platform ile yazılması olabileceğini önerdi. Hoca kavramı şöyle açıkladı:

Native ya da cross-platform araçlarla geliştirilen uygulamalar paketlenip markete konabilir: Android'de APK ya da Android App Bundle, iOS'ta IPA; paketin içinde bütün bileşenler bulunur. Hybrid uygulama ise web teknolojileriyle (JavaScript, HTML, CSS) geliştirilir ve WebView üzerinden, WebKit aracılığıyla çalışır; yani tarayıcı temelli çalışır gibi düşünülebilir. Mobile web ve progressive web app'ten farkı, bu uygulamanın bir container içine alınıp markette yer alacak şekilde, sanki native ya da cross-platform bir uygulamaymış gibi paketlenmesidir. Cordova gibi araçlar bu paketleme imkanını verir. Uygulama marketten indirilir, ama açıldıktan sonra native gibi değil, WebView üzerinden çalışır; JavaScript, HTML ve CSS kodları orada işlenir.

**Soru:** React Native'de de böyle bir yapı var mı? Üzerinde React kullanıyor. **Cevap:** Hoca React Native'i bu yaklaşımların iç içe geçmiş hali olarak tanımladı ve hybrid'i bir önceki nesil uygulama geliştirme tekniği olarak andı. React Native web teknolojisi kısmını kullanır, ama ürettiği kod hybrid gibi WebView üzerinden çalışmaz; ilgili iOS ve Android kütüphanelerine dönüşüm yapıldıktan sonra native bir yapıda çalışır. Bu da performans kazancı sağlar. Bir öğrenci istenirse native bileşenlerin kullanılabildiğini, ama içinde bir HTML etiketi açıp WebView gibi bir bölüm de açılabildiğini, genelde native'in önerildiğini ekledi. Hoca bunun çok önemli bir nokta olduğunu söyledi: React Native'i öne çıkaran, hem native olarak sunabilmesi hem de esnek biçimde WebView'da çalışabilen kodlamaya izin vermesidir; muhtemelen bu kadar hızlı popüler olmasının nedeni budur.

Hybrid uygulamaya bilinen bir örnek sorulduğunda hoca ezbere hatırlamadığını söyledi. Hybrid yaklaşımın temel mantığı "web teknolojilerini kullanalım ama markette olalım" idi; bugün React Native ve Ionic gibi araçlar bunu fazlasıyla sağladığı için hybrid geliştirme artık o kadar yaygın değildir.

### 9.5 Mobile web ve progressive web app

Kalan iki yaklaşımın temel mantığı responsive tasarımdır. Normal bir web geliştirme yapılır; HTML5'in bazı temel özelliklerini kullanmak katkı sağlar ve görünüm, tablete ya da telefona geçildiğinde ekran boyutuna göre kendini düzenler. Bunun dışında her şey tarayıcı üzerinden yürür. Örneğin native'de güvenlik çok yüksek, cross-platform'da belli bir seviyedeyken, mobile web'de güvenlik kullanılan tarayıcıya (Chrome, Safari, Firefox) bağlıdır. Mobile web geliştirmede PC, tablet ya da telefon fark etmeksizin insanlara normal bir web tarayıcısı üzerinden ulaşılır. Artısı çok hızlı geliştirme ve her cihazdan erişimdir; özel bir iş yapılmıyorsa avantajlı görünür.

**Soru:** Bir sosyal medya uygulamasının tarayıcıdan giriliyormuş gibi çalışan "lite" sürümü buna örnek mi? **Cevap:** Hoca muhtemelen öyle olduğunu, sayılabileceğini söyledi. Feature phone'lar ve düşük seviyeli akıllı telefonlar için basit bilgi aktaran uygulamaları markete koymak yerine telefonun tarayıcısından erişim sağlamak daha akıllıcaydı ve birçok şirket bunu benimsedi. Son dönemde cross-platform araçlar geliştiricileri yeniden market uygulamasına doğru itiyor. Ama orada da sorun vardır: her uygulama kendi içinde bir dünyadır, yüklemek ve çalıştırmak belli bir performans maliyeti demektir. Bunun yerine, uygulamanın yalnız kullanılan bölümünün indirildiği "instant" yaklaşım gelmeye başladı; Android'in instant application çözümleri vardır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:07:18): Mobile computing'in üç alt başlığı olan mobile communication, mobile hardware ve mobile software için örnek çalışmalar veriniz.

> **Çözüm:** Mobile communication: NFC, Bluetooth, BLE, Wi-Fi, GSM operasyonları ve hücresel ağda 5G. Mobile hardware: ARM tabanlı işlemci ve mikrodenetleyiciler, bellek, SD kart, kapasitif ve rezistif ekranlar, katlanabilir ekranlar. Mobile software: Android Doze, mobil işletim sistemleri, uygulamalar ve geliştirme teknikleri.

**Soru 2** (derste sözlü, 00:13:46): ARM işlemci ailesi hangi komut seti mimarisini kullanır ve bu neden mobilde avantajlıdır?

> **Çözüm:** RISC (reduced instruction set). Daha basit komutlar kullandığı için daha az enerji harcar; bu, Intel ailesine (CISC) göre mobilde baskın olmasının nedenidir. Karşılığında karmaşık hesaplamalarda performansı biraz düşüktür.

**Soru 3** (derste sözlü, 00:16:13): Apple telefonlarındaki yardımcı işlemci (co-processor) ne için kullanılır? Bunun yazılımsal bir karşılığı var mıdır?

> **Çözüm:** Sensörlerden yüksek frekansla gelen veriyi toplamak için; böylece ana işlemci uyuyabilir ve enerji tasarrufu sağlanır. Yazılımsal karşılığa örnek Android Doze'dur: telefon hareketsizken arka plan işlerinin sıklığını azaltır.

**Soru 4** (derste sözlü, 00:26:07): Bir mobil işletim sistemini masaüstü işletim sisteminden ayıran gereksinimler nelerdir?

> **Çözüm:** Enerji ve kaynak kısıtı, çok sayıda sensörden gelen yüksek frekanslı verinin işlenmesi, kablosuz bağlantılar arasında otomatik geçiş ve sürekli çevrimiçi kalma, aynı anda birden fazla kullanıcının desteklenmemesi.

**Soru 5** (derste sözlü, 00:50:47): Telefonlardaki ilk mobil işletim sistemi hangisidir?

> **Çözüm:** Nokia'nın kullandığı Symbian (2000'lerin başı). Palm OS avuç içi bilgisayarlar içindir.

**Soru 6** (derste sözlü, 01:00:05): iOS'ta App Store ve geliştirici modundaki Mac dışında uygulama yüklemenin yolu nedir, Android'deki karşılığı nedir ve riski nedir?

> **Çözüm:** Jailbreak; Android'deki karşılığı root'lamaktır. Tüm kaynaklara erişim ve olası performans artışı sağlar, ama garanti ve güvenlik kaybedilir.

**Soru 7** (derste sözlü, 01:12:13): Simülatör ile emülatör arasındaki fark nedir?

> **Çözüm:** Emülatör sistemi birebir taklit eder ve bütün kurallarına uyar; makine seviyesi dillerle yazılır, hata ayıklamaya uygundur, complete re-implementation'dır ve yavaştır. Simülatör benzer davranır ama farklı biçimde gerçeklenir; yüksek seviye dillerle yazılır, hata ayıklama için zayıftır, partial re-implementation'dır. Android emülatör, iOS simülatör kullanır (ekrandan, 01:25:00).

**Soru 8** (derste sözlü, 01:41:15): iOS hangi işletim sistemini temel alır?

> **Çözüm:** Darwin OS (Unix tabanlı).

**Soru 9** (derste sözlü, 01:43:29): Bir telefona erişimde kullanılan güvenlik yöntemleri nelerdir?

> **Çözüm:** Parmak izi, Face ID, PIN (4 haneden 6 haneye çıktı), desen ve bazı firmalarda ses tanıma.

**Soru 10** (derste sözlü, 01:54:34): Bir uygulamanın güvenli olması için kodu doğrudan bir editörde yazmak yerine ne kullanılmalıdır?

> **Çözüm:** Framework. Hazır kütüphaneler sunar ve belirli bir kod standardı dayattığı için güvenlik açıklarını azaltır (örneğin Laravel, Cocoa Touch).

**Soru 11** (derste sözlü, 02:00:02): Mobil uygulama geliştirmede temel yaklaşımlar nelerdir?

> **Çözüm:** Native development, cross-platform tools development, hybrid app development, mobile web development, progressive web app development (ekrandan, 02:10:00).

**Soru 12** (derste sözlü, 02:10:51): En popüler iki cross-platform aracı hangisidir, Flutter hangi dili kullanır, cross-platform araçlarda ağırlıklı olarak hangi dil kullanılır?

> **Çözüm:** Flutter ve React Native. Flutter Dart dilini kullanır. Cross-platform araçlarda ağırlıklı olarak JavaScript (HTML ve CSS ile) kullanılır; Xamarin ise C# kullanır.

**Soru 13** (derste sözlü, 02:20:51): Hybrid app development nedir, cross-platform ve React Native'den farkı nedir?

> **Çözüm:** Web teknolojileriyle yazılan uygulama, Cordova gibi araçlarla markete konacak bir pakete alınır ama WebView/WebKit üzerinde çalışır. React Native ise web teknolojisi kısmını kullansa da kodu native bileşenlere dönüştürerek çalıştırır, WebView'a dayanmaz.

## Dersin Toparlaması

Bu derste mobile computing tanımlanıp communication, hardware ve software alt alanlarına ayrıldı. Donanım tarafında ARM ve RISC'in enerji avantajı, Apple'ın sensör verisi için yardımcı işlemcisi; yazılım tarafında Android Doze anlatıldı. İşletim sistemi türlerinden sonra mobil işletim sistemini farklı kılan gereksinimler (enerji, sensör verisi, kablosuz bağlantı yönetimi, tek kullanıcı) tartışıldı. Mobil işletim sistemlerinin listesi, pazar payları ve tarihçesinin ardından iOS ile Android lisans, cihaz çeşitliliği, güncelleme, uygulama yükleme, dil, bellek, custom ROM ve geliştirme ortamı bakımından karşılaştırıldı. Simülatör ile emülatör farkı tanımlar ve tabloyla verildi, mobil güvenliğin erişim, kimlik doğrulama, izin ve framework boyutları konuşuldu.

Dersin son bölümünde beş mobil uygulama geliştirme yaklaşımı tanıtıldı; native, cross-platform ve hybrid ayrıntılı anlatıldı, mobile web ve progressive web app kısaca özetlendi. Hoca mobil programlama dillerinin karşılaştırmasına ve Android'in instant application çözümlerine sonraki derslerde değinileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
