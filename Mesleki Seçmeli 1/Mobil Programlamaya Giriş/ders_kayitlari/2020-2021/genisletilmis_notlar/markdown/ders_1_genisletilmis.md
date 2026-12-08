# Ders 1 Genişletilmiş Notu: Mobil Bilgi İşleme Genel Bakış

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yaklaşımı: Mobil Programlama Neden Farklıdır?
- 2. Kablosuz İletişim ve Hücresel Ağ Nesilleri
- 3. Kablosuz Haberleşme Yöntemleri
- 4. Konum Belirleme ve GPS
- 5. Cep Telefonu, Sensörler ve Nesnelerin İnterneti
- 6. İnsan Duyuları ve Elektronik Ölçüm
- 7. İnsanı İzleyen Uygulamalar ve Dijitalleşme
- 8. Bulut Bilişim ve Mobil Teknolojinin Komşu Alanları
- 9. Ubiquitous (Pervasive) Computing ve İlgili Araştırma Alanları
- 10. İnsan-Bilgisayar Etkileşimi
- 11. Çevresel Zekâ (Ambient Intelligence)
- 12. Telefon Türleri: Feature Phone ve Smartphone
- 13. Mobil Cihaz Ailesi
- 14. Sensör Ağlarından IoT'ye ve Dijital Unutma
- Örnek Sorular

## 1. Dersin Yaklaşımı: Mobil Programlama Neden Farklıdır?

Hoca dersin ilk bölümünde dersin nasıl kurgulandığını anlattı. Mobil programlama demek Java ya da Android demek değildir. Mobil uygulama geliştirmek için çok farklı programlama dilleri kullanılır ve çok farklı işletim sistemlerinden söz edilir (işletim sistemi havuzu son yıllarda daralmış olsa da). Bu yüzden ders önce mobil teknolojileri, mobil dünyanın temelini oluşturan yapıları anlatır, ardından programlamaya geçer. Nesneye dayalı programlamada nasıl bir dilden çok kavram öğretiliyorsa, burada da amaç bir dili ya da işletim sistemini öğretmek değil, şu soruları cevaplayabilmektir:

- Bir mobil program geliştirirken dikkate alınması gereken ölçütler nelerdir?
- Gerçek hayatta bir mobil uygulama geliştirirken hangi adımlardan geçilir?
- Web uygulaması (web application) ya da masaüstü uygulaması (desktop application) geliştirmekten farkı nedir?

### 1.1 Kısıtlar ve pil kapasitesi

Dersin öğrenim çıktıları arasında en önemlisi, akıllı telefondaki kısıtlar (işlemci, bellek, pil kapasitesi) göz önünde tutularak uygulama tasarlamaktır (ekrandan, 00:25:00). Web uygulaması ile mobil uygulama aynı bakış açısıyla üretilmez; masaüstü uygulaması için de aynısı geçerlidir.

> **Hocanın vurgusu:** En büyük kısıt, işlemci gücünü bir kenara koyarsak, pil kapasitesidir. Bütün hikâye pil kapasitesini iyi kullanmakla ilgilidir. Bir gün bir kimyacı çığır açan bir buluş yapsa ve telefon pilleri bir ay dayansa, belki bu konuda bu kadar emek harcamayacağız.

Mobil uygulama geliştirme yöntemleri tek bir sınıf altında incelenmez; farklı yaklaşımlar vardır ve bunlar ileride karşılaştırmalı olarak incelenecektir. Uygulamanın markete aktarılma süreci de dersin öğrenim çıktıları arasındadır.

### 1.2 Kaynaklar, sürümler ve API level

Dersin kitabı Bill Phillips ve Brian Hardy'nin "Android Programming: The Big Nerd Ranch Guide" kitabıdır; yardımcı kitap olarak Dawn ve David Griffiths'in "Head First Android Development" kitabı verilmiştir (ekrandan, 00:20:00). Ancak programlama dilleri ve mobil işletim sistemleri sürekli güncellendiği için en güvenilir kaynak developer.android.com'dur. Temel bilgi kitaplardan alınabilir, ama güncel fonksiyon, metot, sınıf kullanımları ve yeni yapılar buradan izlenmelidir.

Android Studio sürümü ve uygulamanın geliştirildiği API level konusunda belli bir seviyede ortak anlaşma yapılacaktır. Çünkü farklı API level'larında bazı programlar çalışmaz, bazı metotlar zamanla eskir (deprecated) ve farklı sorunlar çıkar. Uygulamalar telefonu olanlar tarafından telefonda, olmayanlar tarafından emülatörde denenecektir.

### 1.3 Hazır kod kullanmak

Hoca, mobil programlamada (algoritmik derslerden farklı olarak) internette bulunan kodu öğrenmek ve üzerine geliştirmek için kullanmaya karşı olmadığını söyledi. Ancak şu noktalara dikkat edilmelidir:

- Bulunan kodun doğru çalıştığı doğrulanmalıdır.
- Kodun neyin ne olduğunu anlayacak kadar bilgi gerekir; kod birebir kopyalanmamalı, geliştirilen uygulamanın bir parçası olarak kullanılmalıdır.
- Bulunan kodların bir kısmı eskimiştir. Daha güncel, daha verimli yapılar tercih edilmelidir: örneğin bir kodda ListView kullanılmışsa RecyclerView kullanmak daha uygun olabilir.

Ayrıca hoca, her konuyu tek tek anlatmanın mümkün olmadığını, kendisinin kavramı ve temel bilgiyi vereceğini, ayrıntıların internetten araştırılarak tamamlanacağını belirtti.

### 1.4 Uygulamanın görselliği

Mobil programlama yalnız uygulamayı tasarlamak değil, onu kullanıcıya beğendirmektir. Görselliği ve tasarımı iyi olmayan, karmaşık bir uygulamayı ne kadar iyi olursa olsun kimse kullanmaz. Bu yüzden geliştirilen uygulamalar yalnız işlevsel değil, görsel olarak da düzgün olmalıdır.

## 2. Kablosuz İletişim ve Hücresel Ağ Nesilleri

Aranın ardından hoca asıl konuya geçti. Mobil teknolojiler hayatımıza kablosuz iletişimle girdi. Mobil kavramı mobiliteden, yani hareket kabiliyetinden gelir; herkesin hareket edebilen cihazlar üzerinden işini yapabilmesini sağlayan temel unsur kablosuz iletişimdir.

### 2.1 Telefonlardan GSM'e

Kablosuz iletişim önce ev içindeki telefonlarla başladı. Sonra telsiz telefonların menzili uzadı, bahçeden konuşabilir hale gelindi. Ardından GSM ağından söz edilmeye başlandı ve sıfırıncı, birinci, ikinci nesil derken bugün 5G konuşulur hale geldi. Her nesil kendi yeniliklerini getirdi:

- **1G (first generation):** Analog haberleşme. Radyo sinyalleriyle kablosuz haberleşme yapılır. Telefondaki sayısal sinyal analoga dönüştürülür, analog olarak taşınır, karşı tarafta yeniden sayısala çevrilir.
- **2G (second generation):** Sayısal haberleşme ve sayısal paket taşınımı başlar. SMS (Short Message Service) hayatımıza girer.
- Ardından GPRS paketleri, 3G (UMTS), LTE, 4.5G ve en son 5G gelir.

<!-- BELİRSİZ: Altyazıda "CSM networkinden" geçiyor; bağlamdan GSM ağı olarak düzeltildi. -->

GSM ağı üzerinden temel olarak iki tür haberleşme yapılır: ses (voice) ve veri (data) aktarımı. 1G ve 2G ağırlıkla ses taşımak üzerine kuruluydu. Verinin de taşınmasıyla telefonlar yalnız SMS ve konuşma değil, akıllı telefonlarla gelen anlık mesajlaşma (instant messaging) uygulamalarını (WhatsApp, Telegram gibi) da çalıştırır hale geldi. Bugün birçok IoT cihazı da operatörlerin SIM kartlarını kullanarak GSM ağı üzerinden haberleşir.

### 2.2 5G ve otonom araçlar

5G bazı yerlerde kullanılmaya başlasa da dersin yapıldığı dönemde dünyada yaygın değildi. Hocaya göre 5G'nin en büyük destekçilerinden biri otonom araç endüstrisidir. Sebebi, 5G'de gecikme süresinin 1 ms düzeyine inmesidir. A ve B noktaları arasında 1 ms gecikme, neredeyse gerçek zamanlı haberleşme demektir.

Bu neden kritiktir? Otonom bir araçta daha yüksek gecikmeyle verilen bir karar ciddi bir kazaya yol açabilir. Bu yüzden atılacak en büyük adımlardan biri, araçlar arası haberleşmede (vehicular network, vehicle-to-vehicle communication) 5G'nin kullanılmasıdır. Kablosuz araç haberleşmesi başlı başına bir alandır ve bazı lisansüstü programlarda bunun için özel dersler vardır.

### 2.3 Hareket ve kör noktalar

Mobil olduğunuzda haberleşme sırasında paket kaybı artar, çünkü hareket ederken baz istasyonu değiştirirsiniz. Eskiden baz istasyonu değişirken konuşmalarda kesintiler olurdu; bugün bu en aza inmiştir. Ama hücresel ağların birbiriyle kesişmediği kör noktalar (blind spot) hâlâ vardır ve buralarda bağlantı kesilebilir.

## 3. Kablosuz Haberleşme Yöntemleri

Hoca "Kablosuz iletişim (wireless communication) denince aklınıza hangi protokoller geliyor?" diye sordu ve cevapları tek tek değerlendirdi.

### 3.1 TCP/IP neden cevap değil?

**Soru:** TCP/IP olabilir mi? **Cevap:** TCP/IP kablosuz haberleşmeye özgü bir protokol değildir. TCP ve UDP, haberleşmeyi iki farklı şekilde kurgulamamızı sağlayan iki temel protokoldür: TCP'de el sıkışarak haberleşilir, UDP'de ise gönderilen paketlerin yerine ulaşması garanti edilmez. Hocanın sorusu kablosuz haberleşmeye, özellikle de uygulama seviyesine yakın yöntemlere yönelikti.

> **Ders sonrası not:** Hoca TCP ve UDP'nin "network layer" seviyesinde olduğunu söyledi; doğrusu büyük olasılıkla şudur: TCP ve UDP taşıma katmanı (transport layer) protokolleridir, IP ise ağ katmanındadır.

### 3.2 Öğrencilerin saydığı yöntemler

- **Wi-Fi (IEEE 802.11):** 802.11 ailesinden türer; a, b, g, n gibi birçok sürümü vardır. Araçlar arası haberleşme için de "p" sürümü (802.11p) ortaya atılmıştır.
- **Bluetooth.**
- **NFC (Near Field Communication):** Yakın alan iletişimi.
- **Bluetooth Low Energy (BLE):** Bluetooth'tan farklı, yeni ortaya atılmış bir protokoldür; amacı enerji tüketimini daha düşük tutarak veri aktarmaktır.
- **GSM ağı:** Baz istasyonları üzerinden haberleşme. Hoca bunu mobil teknolojilerde en kritik yaklaşımlardan biri olarak niteledi.
- **GPS:** Konum tabanlı uygulamaları besleyen haberleşme (bölüm 4).
- **Kızılötesi (infrared):** Telefonlar kumanda olarak kullanılabilir, televizyon kontrol edilebilir.
- **Ultrasonik sensörler:** Telefonda olmasa da IoT cihazlarında kullanılır. Özellikle araçların kendi kendine park etmesinde, diğer araca ne kadar yaklaşıldığını hesaplayıp uyarmak ya da park sistemine yardım etmek için işe yarar.

### 3.3 Radyo dalgaları ve çoklu erişim

Bu yöntemlerin hepsinde veri radyo dalgalarıyla, farklı frekans bantları kullanılarak taşınır. Hoca, genelde CDMA, bazen de TDMA teknolojisinden yararlanıldığını söyledi: TDMA'da aynı frekans farklı zaman dilimlerinde paylaştırılır. Hoca CDMA'yı "aynı anda farklı frekansların kullanılması" diye tanımladı.

> **Ders sonrası not:** Hocanın CDMA tanımı FDMA'ya (frekans bölmeli çoklu erişim) uyuyor. CDMA'da (kod bölmeli çoklu erişim) büyük olasılıkla kastedilen şudur: kullanıcılar aynı frekans bandını aynı anda paylaşır ve birbirlerinden farklı kodlarla ayrılır.

## 4. Konum Belirleme ve GPS

**Soru:** GPS'in açılımı nedir? **Cevap:** Global Positioning System. (Öğrenciler "systems" ve "services" arasında kararsız kaldı; doğrusu "System"dir.)

GPS şu açıdan kritiktir: Bugün konum tabanlı yapılan bütün işler, uydu haberleşmesiyle konumun belirlenmesine dayanır. Konum ne kadar doğru olursa uygulamalar o kadar iyi çalışır ve kullanıcı memnuniyeti o kadar yüksek olur.

Konum, kabaca triangülasyon denilen yöntemle, en az üç uydudan alınan bilginin birleşimiyle bulunur. Doğruluk bazen çok yüksek, bazen düşüktür: şehir içinde yüksek, şehir dışında daha düşüktür. Bunun bir sebebi, konum belirlenirken yalnız GPS'in değil, Wi-Fi ve baz istasyonlarının da kullanılmasıdır. Bir baz istasyonu bir yere dikildiğinde oranın konumu bellidir; telefona gelen sinyaller işlenerek konum bulunabilir.

> **Ek bilgi (derste anlatılmadı):** Uydu tabanlı konumlamada alıcı, uydulara olan uzaklıkları sinyalin geliş süresinden hesaplar. Üç boyutlu konum ve alıcı saat hatası için pratikte büyük olasılıkla en az dört uydu gerekir; bu yöntem geometrik olarak trilaterasyon diye de anılır.

GPS genel bir ad gibi kullanılsa da aslında ABD'nin kullandığı sistemdir. Rusya GLONASS'ı kullanır; başka ülkelerin de kendi sistemleri vardır.

**Soru:** GPS'in bu kadar büyük faydasına karşın en büyük dezavantajı nedir? **Cevap:** Batarya tüketimi. Son dönemde telefonlar, optimizasyon için konumu daha çok baz istasyonu ve Wi-Fi erişim noktası bilgisiyle hesaplar. Özellikle şehir içinde çok sayıda erişim noktası olduğundan bu yöntemle doğruluk yüksektir. GPS daha çok büyük hareketlerde belirleyici olur; küçük hareketler baz istasyonu ve Wi-Fi bilgisiyle izlenir. Amaç pili olabildiğince az tüketmektir.

## 5. Cep Telefonu, Sensörler ve Nesnelerin İnterneti

### 5.1 Telefon kaç cihazın yerini tutar?

**Soru:** Bir cep telefonu, onun yaptığı işleri yapabilmek için cebimizde kaç farklı cihaz taşımaktan bizi kurtarır? **Cevap:** Öğrenciler fotoğraf makinesi, harita, Game Boy gibi bir oyun konsolu ve mektup saydı; bir öğrenci sayının geliştirilen uygulamalara bağlı olduğunu, neredeyse sınırsız olabileceğini, bir başkası telefonun içindeki sensörlere ve onların nasıl çeşitlendirildiğine bağlı olduğunu söyledi. Hoca, sınıfta herkese tek tek sorulduğunda 50'nin üzerinde cihaz çıktığını belirtti: kitap, televizyon, radyo, CD çalar, metre, çalar saat, fotoğraf makinesi, video kamera, adım sayar, nabız ölçer gibi.

### 5.2 Bilgisayardan farkı: insan odaklı yapı

Cep telefonları zamanla bilgisayara yaklaşsa da yapı olarak farklı davranır. Bilgisayarlar daha çok belli hesaplama (computational) işleri için hizmet verirken, cep telefonları üzerlerindeki sensörler sayesinde insanla etkileşimin en yüksek düzeye çıktığı cihazlar haline geldi. Kişinin günlük hayattaki konforunu artıran seçenekler sunmaya başladılar. Yalnız telefonlar değil, akıllı saatler ve giyilebilir cihazlar da mobil teknolojiler altında sayılır. Böylece insan odaklı (human oriented) bir yapı oluştu.

### 5.3 Sensörlerin tarihsel yolculuğu

**Soru:** Cep telefonu yokken sensör kullanımı en çok nerede karşımıza çıkıyordu? **Cevap:** Bir öğrenci denizaltılar ve savaş zamanı uygulamalarını önerdi. Hoca doğruladı: Sensörler ilk olarak askeri uygulamalarda kullanıldı ve sensör ağlarıyla (sensor networks) mobil teknolojilerin ilk adımı atıldı. Örnekler:

- Sahada askerlerin kamp alanlarının etrafına yerleştirdikleri sensörler.
- Denizaltılardaki ve uçaklardaki sensörler.

Ardından sensörler çevresel uygulamalara yayıldı: bitkilerin takibi, hayvanların izlenmesi. Tarımda toprak belli bir kuruluğa ulaştığında damlama sulamanın devreye girmesi; belgesellerde görülen, hayvanlara yerleştirilen mikrodenetleyicilerle göç yollarının izlenmesi; Afrika'da alana yerleştirilen kameralarla hayvanların yaşamının ve türlerine yönelik tehditlerin analizi bunlara örnektir.

Bir süre sonra sensör ağları hareket kabiliyeti kazanmaya başladı. Araziye atılan sensör düğümlerinin bir noktadan başka bir noktaya taşınması gerekebiliyordu; bir düğüm bir taşın arkasına düştüğü için kamerası göremiyor olabiliyordu. Bu yüzden düğümlerin üzerine küçük paletler konarak hareket kabiliyeti kazandırıldı.

### 5.4 Akıllı telefonlar ve IoT

Bu gelişim genelden (askeri ve çevresel uygulamalar) özele doğru kaydı ve 2010'lu yıllarda insana ulaştı; 2010'dan itibaren akıllı telefonlardan söz edilmeye başlandı. Akıllı telefonlar da Nesnelerin İnterneti (Internet of Things, IoT) kavramını tetikledi: her cihazı özel olarak üretip mikrodenetleyici koymak yerine, mevcut eşyaların içine elektronik aksam yerleştirip onları akıllı hale getirmek. Bugün bulaşık makinesinden çamaşır makinesine ve sağlık cihazlarına kadar birçok cihazın kendi elektronik devresi ve belli yetenekleri vardır.

Belirli bir işi yapmakla yükümlü bu elektronik cihazlara gömülü sistemler (embedded systems) denir. Bilgisayar ise her türlü görevi yapabilir: müzik dinlenir, belge yazılır ve okunur, uygulama indirilir, oyun oynanır. Telefon için de bu geçerlidir. Çamaşır ya da bulaşık makinesinde böyle bir şans yoktur; daha özel işler yapılır.

### 5.5 Araçlar

**Soru:** Sensör ağları, cep telefonları ve IoT dışında mobil teknolojilere eklenen ya da eklenmekte olan ne vardır? **Cevap:** Araçlar. Elektrikli araçlar üretiliyor, ama asıl değişim otonom ve yarı otonom araçların yollara çıkmasıyla başlayacak. O zaman araç ağları devreye girecek ve her araç kendi başına bir IoT cihazı gibi davranacak; araçlar birbirleriyle haberleşerek kazaları en aza indirebilecek. Bugün bile bazı araçlarda öndeki araca belli bir mesafede yaklaşıldığında otomatik yavaşlama ve yoldan çıkıldığında sürücüyü (örneğin uyuyakaldıysa) ciddi biçimde uyarma özellikleri vardır. Hepsi iki temele dayanır: kablosuz haberleşme ve sensörler.

## 6. İnsan Duyuları ve Elektronik Ölçüm

**Soru:** İnsanın kaç temel sensörü (duyusu) vardır ve bunlardan hangileri robotlarda ya da elektronik cihazlarda vardır? **Cevap:** Beş duyu vardır: duyma, görme, dokunma, tat ve koku. Öğrenciler görme ve duymanın cihazlarda olduğunu, dokunmanın sensör olarak sayılabileceğini, kokunun ise üzerinde çok çalışıldığı halde henüz başarılamadığını söyledi.

Hoca, koku ve tadın insan için çok kritik olduğunu (Covid döneminde tat alamamanın ne kadar acı olduğunun duyulduğunu) ama çevresel zekâ uygulamaları için şu an büyük önem taşımadığını söyledi. Koku konusunda ciddi çalışmalar vardır; asıl hedef, robotun koku alması değil, elektronik cihazın üreteceği kokunun insanda uyandıracağı duyguyu yaratmaktır.

**Soru:** İnsanda bir de ivmeyi, yani aşağı-yukarı, ileri-geri hareketi algılama da yok mu? **Cevap:** Bu dokunma başlığı altında incelenir. Gözü kapalıyken bir aracın fren yaptığını ya da hızlandığını hissedebiliriz, çünkü bize uygulanan kuvveti algılarız. Ama aracın kaç km/sa hızla gittiğini yalnız tahmin edebiliriz: 30 deriz 35 çıkar, 45 deriz 52 çıkar. Gözü kapalı biri bir tepeye çıkarılsa bulunduğu yüksekliğin 800 mi 300 metre mi olduğunu söyleyemez. Bir uçak bunu bu kadar doğru yapamasaydı kimse uçağa binmezdi.

Hocanın vardığı sonuç: İnsan genel karar vermede robotlardan çok daha yeteneklidir; ama hız, yükseklik ve basınç gibi ölçümleri elektronik cihazlar bizden çok daha doğru yapar. Havacılıkta en küçük hata bile uçakların uçuştan çekilip sistemlerinin yeniden gözden geçirilmesine yol açar.

Beş duyu, ortamla ve birbirimizle iletişimimizin temelidir. Hoca bunu uzaktan derse bağladı: sınıfta öğrencilerin sıkılıp sıkılmadığını, anlayıp anlamadığını görüp ona göre çözüm üretirken, uzaktan bu geri bildirim yoktur. E-postada da ton ve görüntü olmadığı için aynı cümle kimine yumuşak, kimine sert gelir. Duygular ve hisler, robotların zamanla kazanacağı ve mobil teknolojilerle insanda daha yakından izlenen bir alana dönüşmüştür.

## 7. İnsanı İzleyen Uygulamalar ve Dijitalleşme

### 7.1 Uyku analizi

**Soru:** Uyku analizi hangi cihazlarla yapılır ve neden kritiktir? **Cevap:** Bir öğrenci, telefonun kullanılmadığı uzun aralıktan (örneğin 8 saatlik boşluk) kişinin ne zaman uyuduğunun anlaşılabileceğini ve düzensiz uykunun bu şekilde tespit edilebileceğini söyledi. Hoca bunun işin başlangıç noktası olduğunu belirtti: telefon kullanım alışkanlıklarından kişinin ne zaman uyuduğu, işe ve eve ne zaman gittiği çıkarılabilir.

Ama uyku analizi artık uykunun ne kadar kaliteli olduğunu ölçecek noktaya gelmiştir. Bu, uyku apnesi gibi ciddi yaşam riski taşıyan hastalıklar nedeniyle önemlidir. Normalde bu ölçümler uyku laboratuvarlarında kişiye sensörler bağlanarak yapılır. Son yıllarda ise cep telefonları ve akıllı saatlerle kişinin nabzı ölçülerek, kol hareketleri izlenerek ve çıkardığı sesler kaydedilerek ayrıntılı bilgi veren, hatta bunu doktora gönderen uygulamalar kullanılmaktadır.

### 7.2 Gizlilik ve geri dönüşü olmayan yol

Bu, elektronik cihazların insanları hiç olmadığı kadar izlediği anlamına gelir. Uygulamalar çok sayıda izin ister ve bu izinler verildiğinde kişi hakkında akıl almayacak kadar bilgiye sahip olunabilir; hoca bunun seçim sonuçlarını etkileyebilecek noktaya kadar gittiğinin örneklerinin bulunduğunu söyledi. Hocaya göre bu geri dönüşü olmayan bir yoldur: Endüstri 4.0 ile dijitalleşme çağındayız ve yapılan her iş dijital bir süreçte saklanmaktadır.

Her şeyin dijital saklanmasının bir sorunu, saklanan verinin miktarıdır. Telefonlarda, cihazlarda saklanan veriler vardır ve bir kişinin hem bilgisayarı hem telefonu olduğunda aynı veri farklı yerlerde saklanabilir.

## 8. Bulut Bilişim ve Mobil Teknolojinin Komşu Alanları

**Soru:** Aynı bilginin farklı cihazlarda ayrı ayrı saklanmasını önlemenin yolu hangi teknolojidir? **Cevap:** Bulut (cloud) teknolojisi. Bulut, mobil teknolojiyi tamamlayan bir teknolojidir: Her yerden, her cihazdan, istenen her an bir bilgiye erişmek için buluttan yararlanılır. Bu, bir sonraki bölümde tanımlanan ubiquitous ya da pervasive computing alanıyla doğrudan ilişkilidir; bu alan, bilgiye kablosuz erişilebilen bütün cihazları (dizüstü bilgisayar, akıllı saat, tablet, telefon) kapsar ve verinin çok iyi yönetilmesini gerektirir.

**Soru:** Bulut yalnız veri saklama hizmeti mi verir? **Cevap:** Bir öğrenci, bulutun hesaplama (computing), veritabanı hizmetleri, birçok hazır servis ve hatta hazır makine öğrenmesi modelleri sunduğunu söyledi. Hoca bunları hizmet modelleriyle adlandırdı:

- **Software as a Service (SaaS):** Örneğin Excel ya da Word'ü kendi bilgisayarınıza kurmak yerine bulut üzerinden kullanırsınız.
- **Platform as a Service (PaaS):** Bir platformun hizmetini alırsınız; örneğin bir makine kiralayıp üzerine işletim sistemi kurarsınız ya da kurulu olanı kiralarsınız.
- **Infrastructure as a Service (IaaS):** Bir şirket kendi altyapısını başka bir şirkete kullandırır.

Bu modeller yeni iş modellerinin ve ölçeklenebilirliğin temelidir. Hoca, bulut sağlayıcılarının kaynakları dünyanın uyanık olan bölgelerine kaydırdığı (gündüz bir bölgeye, gece başka bir bölgeye) stratejilerden söz edildiğini anlattı: Uyuyan bölgelerde istek az olduğu için kaynaklar ayakta olan bölgelere verilir. Böylece her bölge için ayrı kaynak tutmak yerine yük dengeleme (load balancing) yapılır.

Eskiden bir bilgisayar web sunucusu, başka bir bilgisayar veritabanı sunucusu olarak çalışırdı. Bugün sanallaştırma (virtualization) ile tek bir donanım üzerinde birden fazla sunucu kurgulanabilir; amaç kaynakları iyi kullanmaktır.

### 8.1 Yapay zekâ ve sağlık

Mobil teknolojiler tek başına bir çalışma alanı değildir; bulut bilişim ve yapay zekâ gibi alanlarla iç içedir. Telefonların çoğu artık karar verir: sokakta mı yürüdüğünüzü, otobüse mi bindiğinizi izler; ne kadar enerji harcadığınızı, kaç kat çıktığınızı, kaç kilometre yürüdüğünüzü, gün içindeki tansiyon ve nabız değerlerinizi raporlar. Eskiden pahalı olan özel sensörler artık yaygınlaşmıştır; parmak izi sensöründen oksijen ölçüme kadar gelinmiştir. Hoca, Apple Watch 6'nın kan oksijen seviyesini ölçtüğünü ve bunun Covid döneminde önemli olduğunu belirtti: oksijen seviyesi belli bir düzeyin altına düştüğünde tablo kötüleşmeye başlar, bu düşüşü erken fark etmek kötü senaryonun önüne geçebilir.

Sağlıktan askeri alana, tarımdan zoolojiye, turizmden günlük kullanıma kadar mobil cihazların hayata doğrudan etki ettiği bir döneme girilmiştir. Hocanın dönemlendirmesi:

- **2010'lu yıllar:** Uygulamaların temel alanlarının ortaya çıkışı.
- **2015 sonrası:** Daha sofistike uygulamalar.
- **2020-2030:** İnsanı izleyen ve hayatını kolaylaştıracak bilgileri sunan uygulamaların öne çıktığı; bunun yanında havadan veri taşınan cihazlarda verilerin korunmasına yönelik önlemlerin önem kazandığı yıllar.

## 9. Ubiquitous (Pervasive) Computing ve İlgili Araştırma Alanları

İkinci aradan sonra hoca, konudan konuya geçmesinin sebebinin öğrencilere bir bakış açısı kazandırmak olduğunu söyledi ve terimleri not almalarını istedi.

> **Hocanın vurgusu:** Mobil teknoloji denince bu terminolojiyi bilmek ve ne olduklarından haberdar olmak önemlidir. Örneğin Bluetooth Low Energy'nin normal Bluetooth'tan farkı ya da baz istasyonu ile Wi-Fi erişim noktası arasındaki fark bilinmelidir. Yalnız mobil programlamayı değil, mobil teknolojileri nasıl kullanacağınızı da bilmeniz gerekir.

Hoca bir not defteri uygulamasında "Introduction to Mobile Programming" başlığını açıp tarihi (10.03.2021) yazdı ve ilk tanımı verdi (ekrandan, 01:55:00):

> **Ubiquitous Computing (Pervasive Computing):** It is a concept in software engineering and computer science where computing is made to appear everywhere and anywhere.
>
> In contrast to desktop computing, ubiquitous computing can occur using any device, in any location.

Türkçesiyle: Ubiquitous computing, yazılım mühendisliği ve bilgisayar biliminde hesaplamanın her yerde ve her an var olacak şekilde sunulduğu bir kavramdır. Masaüstü hesaplamanın aksine, herhangi bir cihazla ve herhangi bir konumda gerçekleşebilir. Hoca bu kavramların Türkiye'de lisans düzeyinde pek kullanılmadığını, yurt dışında bununla ilgili yüksek lisans dersleri bulunduğunu söyledi.

Bu kavram kullanıcıyı konumdan, cihazdan, zamandan ve biçimden (format) bağımsız kılar. En güzel örneği akıllı cep telefonlarıdır.

### 9.1 Dokunduğu araştırma alanları

Hoca bu çalışma alanının dokunduğu araştırma alanlarını sıraladı:

- Dağıtık programlama (distributed programming / distributed computing)
- Mobil hesaplama (mobile computing)
- Konum hesaplama (location computing)
- Mobil ağlar (mobile networking)
- Bağlam farkında hesaplama (context-aware computing)
- Sensör ağları (sensor networks)
- İnsan-bilgisayar etkileşimi (human-computer interaction)

<!-- BELİRSİZ: Bu liste altyazıdan alındı; hocanın ekrana yazdığı listeyi gösteren kare yok (02:00:00 ve 02:05:00 karelerinde sayfa boş görünüyor). Yazılış biçimi doğrulanamadı. -->

### 9.2 Dağıtık programlama örneği: deprem anında haberleşme

Deprem anında cep telefonu şebekelerinde ciddi bir kilitlenme olur; özellikle sesli haberleşme mümkün olmaz. Hocanın hatırlattığı son depremde haberleşme WhatsApp gibi anlık mesajlaşma uygulamalarıyla nispeten daha iyi kurulabilmiştir. Ama daha büyük depremlerde bu da yetmeyebilir. O zaman cihazların birbiri üzerinden haberleşmesi yaklaşımından söz edilir (overlay networking): Bir cep telefonu, aday protokollerden biri olan Bluetooth ile çevresindeki başka bir telefona mesaj aktarır; böylece baz istasyonlarındaki sorun aşılıp mesaj daha uzak noktalara taşınır. Bu, dağıtık hesaplama için çok uygun bir örnektir. Askeri uygulamalarda arazide dağıtılmış sensör düğümlerinin merkezi yapıdan bağımsız olarak birbirleriyle haberleşmesi de böyledir.

### 9.3 Bağlam (context) nedir?

**Soru:** Bağlam (context) nedir? **Cevap:** Durum, bağlam. Şu anki bağlamımız: hoca oturmuş ders anlatıyor, öğrenciler bir masanın başında ders dinliyor; evde olmak da bir bağlamdır. İlgili eşya ya da kişinin o andaki durumunu ifade eden her bilgiye bağlam denir.

Elektronik cihazlardan beklenen, insanın bağlamını anlamasıdır: kişi toplantıdaysa telefonu sessize almak; eve yaklaşıyorsa telefonun konum bilgisinden bunu anlayıp evdeki kombiyi devreye sokmak gibi. Çevresel zekâ uygulamaları bunu hedefler; IoT'nin arkasındaki kavram da budur: insanın hayatını kolaylaştıran, güvenliğini ve konforunu artıran, insanı izleyip ona çözümler üreten uygulamalar. Sensör ağları doğal olarak bunun bir parçasıdır.

## 10. İnsan-Bilgisayar Etkileşimi

Hoca, insan-bilgisayar etkileşimi (human-computer interaction) adlı derslerin farklı üniversitelerde bulunduğunu söyledi.

**Soru:** İnsan-bilgisayar etkileşimi neden bu kadar önemli ve popüler hale geldi? **Cevap:** Bir öğrenci insanı daha iyi anlamak ve konforunu artırmak için önemli olduğunu söyledi ve arama motorlarını örnek verdi: bir sitede arama çubuğu zor bulunurken başka bir sitede kolayca bulunur. Bir başka öğrenci, makineler insanların işlerini devraldıkça onlarla iletişim kurmanın yolunu düşünmek gerektiğini söyledi. Hoca iki açıklamayı da doğru buldu: Bu cihazlarla gün geçtikçe daha çok etkileşimdeyiz; cihazların bilgiyi bize sunma şekli de bizden bilgiyi alma şekli de çok kritiktir.

### 10.1 Girdi yollarının evrimi

**Soru:** İlk bilgisayarlar bilgiyi bizden nasıl alıyordu? **Cevap:** Mekanik olarak ve delikli kartlarla (punch card). Elektrik yokken mekanik olarak programlanabilen cihazlar vardı; Charles Babbage'ın Difference Engine'i bunlardandır. Bilgisayar kartlardan bilgiyi okuyup işleyerek karar veriyordu. Sonraki gelişim şöyle sıralandı:

- Klavye ile komutlar üzerinden anlaşma.
- Yazmak zor geldiği için fare (mouse) ve iz sürücü (tracker); farenin bir türü olarak joystick (oyun dünyasında önce çubuk biçiminde).
- PlayStation kumandaları gibi tuşlu, ergonomik denetleyiciler.
- Sanal klavyeler ve dokunmatik ekran (touch screen). Dirençli (resistive) ekranlar dokunmayı daha geç algılıyor ve sorun çıkarıyordu; kapasitif (capacitive) ekranlar gelince dirençli olanlar büyük ölçüde kullanımdan kalktı.
- Sesli komut: konuşmadan metne (speech-to-text) ve metinden konuşmaya (text-to-speech). Hoca bunu "insanın tembelliği üzerine kurulu icatlar" diye esprili biçimde anlattı: küçük ekranlı, sıkışık klavyede yazmak zor ve hataya açıktır.

### 10.2 Ses tanımadaki başarı ve derin öğrenme

Hocaya göre beş yıl öncesine göre cihazların sesi metne çevirmesinde inanılmaz bir başarı vardır; eskiden söylenenin yarısı kulaktan kulağa oyunundaki gibi farklı çevrilirdi.

**Soru:** Bu olumlu değişimi sağlayan teknoloji nedir? **Cevap:** Yapay zekâ. Bu büyük başlığın altına inildiğinde derin öğrenme, onun altında da daha fazla verinin temin edilip öğretilmesi bulunur; arkasında donanımların daha kapasiteli hale gelmesi de vardır. Bunlar bir araya geldiğinde cihazlar görüntüden ve sesten, insanın öğrendiğine benzer biçimde, yapay sinir ağlarıyla öğrenebilmektedir.

Hoca bunu dengeli bir şekilde ifade etti: Her şey yapay sinir ağıyla çözülemez, her problemde daha iyi sonuç vermez, derin öğrenme her yöntemden daha iyi değildir. Ama büyük veriyle çalışıldığında insan beynini en iyi taklit eden yapay sinir ağları, eğitim süreci uzun olsa da çok başarılı modeller üretebilmektedir.

> **Hocanın vurgusu:** Derin öğrenme ve makine öğrenmesi, bir bilgisayar mühendisinin mezun olduğunda haberdar olması ve belli ölçüde bilgi birikimine sahip olması gereken konulardır. Hangi alanda çalışılırsa çalışılsın bu birikim insanı öne taşır.

### 10.3 Cihazın bilgiyi sunması ve veri görselleştirme

İnsan-bilgisayar etkileşimi yalnız sesle komut vermek değildir; telefonun ya da bilgisayarın bilgiyi bize, ortamımıza uygun ve anlaşılır biçimde aktarması da önemlidir: titreşim, ışık, kısa bir ton. Örneğin bir tondan mesajın kimden geldiğini anlarız; bazı grupları sessize alır, bazı kişileri sesli bırakırız. Akıllı saatler ve ileride giyilebilir teknolojilerle bilginin cihaza geçişi ve hesaplama sonuçlarının bize dönme şekli daha da önem kazanacaktır.

Bu bağlamda hoca veri görselleştirmeye (data visualization) değindi. Araştırma sonuçlarını doğru görselleştirmeyle sunmak çalışmayı çok daha iyi gösterir. Hangi grafik arayüzünün, hangi grafik türünün (bar chart, pie chart, yatay, dikey, regresyon) ve hangi renklerin kullanıldığı önemlidir. Veri bilimi çalışırken yalnız makine öğrenmesi değil, sonuçları karşı tarafa aktarabilmek de gerekir; karışık bir sunumda çok başarılı sonuçlar bile karşı tarafı etkilemeyebilir.

## 11. Çevresel Zekâ (Ambient Intelligence)

Hoca yeni bir sayfada çevresel zekânın tanımını yazdı (ekrandan, 02:10:00):

> **Ambient Intelligence (Çevresel Zekâ):** In computing, ambient intelligence refers to electronic environments that are sensitive and responsive to the presence of people.

Türkçesiyle: Hesaplamada çevresel zekâ, insanların varlığına duyarlı ve tepki veren elektronik ortamları ifade eder. Hoca tanımdaki iki kelimenin altını çizdi: **sensitive** (duyarlı) ve **responsive** (tepki veren). Kurulan elektronik ortam, oradaki insanların varlığını algılamalı, hareketlerine duyarlı olmalı ve ihtiyaçlarına karşılık verebilmelidir.

Örnek: Bir sistem bir ışığın açık kalıp kalmadığını izliyor ve hangi saatler arasında açık ya da kapalı olduğunu, gece yarısı açık kaldığını size raporluyor. Güzel, ama bir anlamı yok; ışığı kapatmıyor. Yani responsive tarafı eksik. 15-20 yıl önce olduğu gibi ortamı yalnız izlemek yetmez; ortamı izleyip algılamak ve buna çözüm bulmak gerekir.

### 11.1 Aktüatör

Sensör ağlarında da aktüatör (actuator) kavramı vardır: tepki gösteren, aksiyon alan yapı. Bir sensör normalde yalnız ortamı izler; sensör ve aktüatörden oluşan bir yapı ise hem izler hem çözüm üretir. Oda termostatı buna örnektir: oda sıcaklığını izler ve oda belli bir sıcaklığa ulaştığında kombiyi kapatır. Bu responsive bir yapıdır.

IoT uygulamaları (akıllı evler, akıllı ulaşım) da insanla ilgili değişiklikleri izleyip çözüm üretmeyi hedefler: eve gelmeden kombiyi yakmak, evden çıkarken kapatmayı unuttuysanız kapatmak ya da evde kimse yoksa kombinin kendini belli bir sıcaklığa çekmesi çevresel zekâ uygulamalarıdır.

### 11.2 Sensör ağları ile IoT farkı

IoT uygulamaları sensör ağlarından insan odaklı olmalarıyla ayrılır. Sensör ağları daha çok uygulamaya özgü (application specific) çözümler üretir; IoT ağları ise insana özgü, insan odaklı (human oriented) yaklaşımlar üretir.

## 12. Telefon Türleri: Feature Phone ve Smartphone

**Soru:** Bugüne kadar hayatımızda kaç tip telefondan söz edebiliriz? **Cevap:** Bir öğrenci çevirmeli telefonları, kapaklı telefonları ve akıllı telefonları saydı. Hoca sıralamayı şöyle tamamladı:

- **Çevirmeli telefonlar:** Analog telefonlar.
- **Tuşlu telefonlar:** Yine analog haberleşme.
- **Telsiz telefonlar (cordless):** Evin içinde bir baz istasyonu vardır; olduğunuz yerde değil, hareket ederek konuşmanızı sağlar.
- Bunların hepsi sabit hat (landline) üzerinden haberleşir: ses trafiği kablo üzerinden karşı tarafa aktarılır.
- Sonra mobil telefonlar gelir.

**Soru:** Mobil telefon, smartphone ve feature phone kavramları neyi ifade eder? **Cevap:** Bir öğrenci, "mobil"in taşınabilir anlamına geldiği için bütün taşınabilir telefonları kapsadığını (belki telsiz telefonu bile), "akıllı" sıfatının ise bilgisayar gibi iletişim kurabilen cihazları ifade ettiğini söyledi. Hoca bunu güzel bir tanım olarak kabul etti.

### 12.1 Mantıksal sensörler

Dersin sırasında arka planda bir telefon çalınca hoca, telefon akıllı olsaydı derste ya da toplantıda olunduğunu anlayıp sesi otomatik kısabileceğini söyledi. Bir öğrenci iOS'un bir süredir takvimde yakın zamanda toplantı varsa kilit ekranında öneri gösterdiğini belirtti. Hoca bunu önemli bir noktaya bağladı: Yalnız fiziksel sensörler yoktur. Akıllı telefonların karar vermesini sağlayan bütün veri kaynakları bir sensör görevi görür; bunlara mantıksal (logical) ya da sanal (virtual) sensörler denir. Takvim bunlardan biridir: aldığınız bir biletle uçuşunuz hatırlatılır, eklediğiniz bir toplantıya göre telefon sessize alınabilir; sessizdeyken bir kişi iki kez ararsa ses açılabilir. Mobil işletim sistemleri her yeni sürümde kullanıcıların alışkanlıklarını gözeterek bu tür özellikler ekler.

### 12.2 Feature phone

Bir öğrenci yıllar önce çıkmış, tek öne çıkan özelliği ekranının tamamen şeffaf olması olan bir telefonu örnek verdi: yazılım olarak pek bir şey sağlamayan, bir özelliğe dayanarak satılan telefon. Hoca bu girişi beğendi ve tanımı verdi:

Feature phone'un temel görevi arama ve mesajlaşmadır. Üzerinde sensör neredeyse yoktur; en iyi ihtimalle takvim uygulaması vardır ve e-posta atılabilir. Bunlar 2G üzerinden de yapılabilir. Anlık mesajlaşma uygulamaları normalde feature phone'larda yoktur.

Bununla birlikte, birkaç yıldır özellikle Afrika ve Asya ülkelerinde yaygınlaşan bir mobil işletim sistemi vardır: KaiOS (ekrandan, 02:25:00). KaiOS, tuşlu ya da küçük ekranlı, yetenekleri sınırlı feature phone'ları internete bağlayan, WhatsApp gibi uygulamalar sunan ve yeteneklerini internet üzerinden artırabilen bir işletim sistemidir. Bu bölgelerde ekonomik şartlar nedeniyle telefonların akıllı telefon düzeyinde olmaması bu sistemi öne çıkarmıştır.

### 12.3 Smartphone

Akıllı telefon pahalı telefon demek değildir, ama özellikleri onu belli ölçüde pahalı yapar: tam ekran dokunmatik ekran, en azından ivmeölçer gibi minimum sensörler, birçoğunda jiroskop ve manyetometre. Bu özellikler sayesinde insanla etkileşimi olan, üzerinde yüzlerce, binlerce uygulamanın çalışabileceği bir bilgisayar yeteneğine sahip, kendini akıllıca yönetebilen (örneğin batarya ayarını yapabilen) ve e-posta, konuşma ve mesajlaşmanın ötesinde en az 50 cihazın yeteneğini taşıyan bir telefondur.

> **Hocanın vurgusu:** Telefonu akıllı yapan şey, çevresiyle etkileşimi, çevresinden bilgi alıp verebilmesi ve bu bilgiyi kullanarak karar verebilmesidir.

Mobil telefonlar her iki türü de kapsar, ama temelde feature phone ve smartphone olarak ikiye ayrılır.

## 13. Mobil Cihaz Ailesi

**Soru:** Mobil telefonların ötesinde, mobil cihazlar (mobile devices) denince başka neler gelir? **Cevap:** Öğrencilerin ve hocanın birlikte oluşturduğu liste:

- Akıllı saatler.
- Giyilebilir cihazlar (wearable devices).
- Tabletler; hatta hem tablet hem PC olarak kullanılan tablet PC'ler.
- Dizüstü bilgisayarlar taşınabilir oldukları için mobil cihaz olarak adlandırılabilir, ama hoca onları daha çok bilgisayar sınıfında tuttuğunu söyledi.
- Akıllı gözlükler: Giyilebilir cihazlar arasında en çok dikkat çeken Google Glass bir dönem herkesi heyecanlandırmış ama proje sonlanmıştır.
- Dronlar (İHA ve SİHA da bu ailededir).
- Araçlar.

Ekrandaki şemada "Mobile Phone" altında "Feature Phone" (ve KaiOS) ile "Smartphone" dalları, "Mobile Devices" altında ise "Mobile Phones", "Smart watches", "Wearable Devices", "Drones", "Vehicles" ve daire içine alınmış "Smart TVs" yer alır; "Laptop" ve "Tablet" bir çizgiyle diğerlerinden ayrılmıştır (ekrandan, 02:35:00).

### 13.1 Giyilebilir cihazların zorluğu

Giyilebilir cihazların hayata girmesi kolay olmamıştır. Bugün en başarılı olanlar saatlerdir; insanlar saate uyum sağladı. Bunda hem kişilerin saat takma alışkanlığı hem de saat endüstrisinin teknoloji firmalarıyla doğru çalışması etkilidir: kayıştan kadrana kadar insanı mutlu eden tasarımlar vardır. Hocanın vardığı nokta yine tasarımdır: insanın önce tasarım konusunda ikna olması gerekir. Kimse yüzünde çok büyük, yanında sensör kutusu olan bir gözlük takmak istemez. Hoca bu teknolojileri ileride lenslerin içinde görebileceğimizi, ama birçok teknolojinin düşünüldüğü kadar çabuk gelmediğini söyledi. Otonom araçlar için de durum aynıdır: regülasyonlar gibi adımlardan geçmeleri gerekir ve hocaya göre 2030'ların başı bile kolay olmayabilir.

### 13.2 Dronlar ve sensör ağları

**Soru:** Dronların sensör ağlarıyla kıyaslandığında en büyük farkı nedir? **Cevap:** Hoca önce sensör ağını açıkladı: Askerlerin araziye dağıttığı, ortam sıcaklığı, nem ve ses bilgisi toplayan küçük cihazlar. Öğrenciler hareket kabiliyetini (mobility) ve özel bir ağa sahip olmamayı önerdi. Hoca, sensör ağlarında da tam olarak özel bir ağ olmadığını açıkladı: Burada ad hoc ağ denilen, topolojisi standart olmayan, daha çok komşular (neighbor) üzerinden haberleşen, baz istasyonuyla doğrudan haberleşmeyen bir yapı vardır; bilgi düğümler üzerinden atlamalı (hop) olarak merkeze iletilir.

Dronların en büyük farkı üç boyuttur: üç boyutta hareket ederler ve üç boyutta kontrol edilmeleri gerekir. Klasik bir sensör ağı da arazide aslında üç boyuttadır, ama planlamalar genelde bir düzlemde olduğu varsayılarak yapılır. Dronda böyle bir şans yoktur. Sualtı sensör ağlarında (underwater sensor networks) da durum aynıdır: denizin derinliği nedeniyle üç boyutlu düşünülmek zorundadırlar.

### 13.3 Beacon'lar

**Soru:** Beacon'lar mobil cihaz sayılabilir mi? **Cevap:** Yeni nesil beacon'lar için konuşulabilir, ama bunlar diğer cihazlarla karşılaştırıldığında daha çok gömülü sistem özelinde kalır ve listedeki cihazlar kadar işlemci yeteneğine sahip değildir.

### 13.4 Akıllı TV ve iki bakış açısı

**Soru:** Televizyon mobil bir cihaz mıdır? **Cevap:** Bir öğrenci, hareketli olmamak dışında mobil teknolojilerin çoğu özelliğine sahip olduğu, biraz fazla büyük bir tablet gibi olduğu için mobil cihaza çok yakın olduğunu söyledi. Hoca katıldı: Akıllı TV haberleşmesini çoğunlukla kablosuz yapar, üzerinde çalışan uygulamalarda mobil cihazlardaki kısıtların birçoğu görülür ve bunlara özel uygulamalar geliştirilir. Android'in akıllı saatler, akıllı TV'ler ve hatta araçlar için özel uygulama geliştirme paketleri vardır.

> **Ders sonrası not:** Hoca bu paketleri "Android Wear altında" diye andı; Android Wear (bugün Wear OS) akıllı saatler içindir. TV ve araçlar için ayrı platformlar (Android TV, Android Auto/Automotive) büyük olasılıkla kastedilmiştir.

Hoca ayrıca araç üreticilerinin teknoloji şirketleriyle iş birliği yaparak aracın telefona gelen bir dijital anahtarla açılması gibi teknolojiler üzerinde çalıştığını, bunun hırsızlık biçimlerini de değiştireceğini söyledi.

**Soru:** Dizüstü bilgisayarı bilgisayar tarafına ayırdınız, ama araba ve TV'yi mobil cihaz saydınız; bu çelişkili değil mi? **Cevap:** Hoca burada iki bakış açısı olduğunu kabul etti:

- Cihazın kendisinin hareketli olması.
- İletişimini mobil haberleşme üzerinden sağlaması.

Akıllı TV kablosuz haberleştiği için sayılırsa, kablosuz haberleşen bir PC'yi de saymak gerekir. Bu yüzden hoca akıllı TV'yi parantez içine aldı: Ona mobil uygulama geliştirme yaklaşımlarıyla uygulamalar geliştirildiği ve mobil iletişim kurabildiği için bu cihazlara yakın gösterilir. Akıllı TV mobil cihazın kendisi değil, "ailenin bir kuzeni"dir.

**Soru:** O halde bütün IoT cihazlarını da böyle sayabilir miyiz? **Cevap:** IoT cihazları da bu ailenin parçasıdır, ama uzak akrabadır, çünkü birçoğu taşınabilir değildir. IoT cihazları da kendi içinde ikiye ayrılır: buzdolabı, çamaşır makinesi, kombi gibi evdeki taşınmaz cihazların hareket kabiliyeti yoktur; bir kaleme bu yetenek yüklendiğinde ise mobil özelliği olur.

## 14. Sensör Ağlarından IoT'ye ve Dijital Unutma

Hoca dersi şu tarihsel özetle bağladı:

- Sensör ağları 30-40 yıldır hayatımızdadır.
- Mobil haberleşmeyle mobil telefonlar ve ardından feature phone'lar gelir.
- 2000-2007 arasında Nokia N95 gibi cihazlar ve kullandıkları işletim sistemi akıllı telefonlara geçişi sağlar; 2007'den itibaren akıllı telefonlar hayatımıza girer. Asıl akıllı telefon dönemi Android ve iOS ile başlar.
- Telefonlar akıllı ve hareketli olunca bunun kazancını gören topluluk, tüm eşyaların akıllı hale getirilebileceğini söyler ve 2010'lardan itibaren Nesnelerin İnterneti, Endüstri 4.0 ile birlikte hayatın merkezine yerleşir.

<!-- BELİRSİZ: Altyazıda Nokia N95'in işletim sistemi "SIM bir işletim sistemi" diye geçiyor; büyük olasılıkla Symbian kastediliyor. -->

Asıl hikâye bundan sonra başlar: Her cihazın veri ürettiği bir dünyada bu verinin işlenmesi, saklanması ve anlamlandırılması gerekir; çok miktarda gereksiz veri ortaya çıkar. Ya anlamlı biçimde saklanmalı ya da bir kısmından kurtulunmalıdır. Bu noktada hoca dijital unutma (digital forgetting) kavramını yazdı (ekrandan, 02:35:00): İnsan nasıl bazı şeyleri unutuyorsa, cihazların hafızasından da bazı bilgilerin temizlenmesi gerekecektir. Bugün bu temizlik bizim kontrolümüzde yapılıyor; ileride daha akıllı mekanizmalarla yapılması bekleniyor, çünkü bütün cihazları tek tek kontrol edecek insan gücü olmayacak. Hocaya göre kullanımda olan cihaz sayısı onlarca milyara ulaşmıştır; eskiden bir kişinin tek bilgisayarı varken bugün dizüstü bilgisayarı, tableti, akıllı saati ve telefonu olabilir ve bunları yönetmek zorlaşır.

## Örnek Sorular

Aşağıdaki sorular derste hoca tarafından sözlü olarak soruldu. Cevaplar derste verilen cevaplardır.

**1. (derste sözlü, 01:01:45)** Kablosuz iletişim denince hangi protokoller ve yöntemler akla gelir?

> **Çözüm:** Wi-Fi (IEEE 802.11 ailesi), Bluetooth, Bluetooth Low Energy, NFC, GSM ağı, GPS; ayrıca kızılötesi ve ultrasonik haberleşme. TCP/IP kablosuza özgü değildir.

**2. (derste sözlü, 01:06:08)** GPS'in açılımı nedir?

> **Çözüm:** Global Positioning System.

**3. (derste sözlü, 01:08:39)** GPS'in bu kadar faydasına karşın en büyük dezavantajı nedir?

> **Çözüm:** Batarya tüketimi. Bu yüzden telefonlar konumu, özellikle şehir içinde, baz istasyonu ve Wi-Fi erişim noktası bilgisiyle de hesaplar.

**4. (derste sözlü, 01:11:15)** Bir cep telefonu, cebimizde kaç cihaz taşımaktan bizi kurtarır?

> **Çözüm:** Sınıfta yapılan sayımlarda 50'nin üzerinde cihaz çıktığı söylendi: fotoğraf makinesi, video kamera, harita, oyun konsolu, kitap, radyo, televizyon, CD çalar, metre, çalar saat, adım sayar, nabız ölçer vb.

**5. (derste sözlü, 01:14:46)** Cep telefonundan önce sensörler en çok nerede kullanılıyordu?

> **Çözüm:** Askeri uygulamalarda (kamp alanı sensörleri, denizaltı ve uçak sensörleri); ardından çevresel uygulamalarda.

**6. (derste sözlü, 01:20:48)** İnsanın kaç temel duyusu vardır ve bunlardan hangileri elektronik cihazlarda bulunur?

> **Çözüm:** Beş: duyma, görme, dokunma, tat, koku. Görme, duyma ve dokunma cihazlarda vardır; koku üzerinde çalışılmaktadır.

**7. (derste sözlü, 01:31:04)** Aynı verinin farklı cihazlarda ayrı ayrı saklanmasını önlemek için hangi teknoloji kullanılır?

> **Çözüm:** Bulut (cloud) teknolojisi.

**8. (derste sözlü, 01:32:25)** Bulut yalnız veri saklama hizmeti mi sunar?

> **Çözüm:** Hayır; hesaplama, veritabanı, hazır servisler ve makine öğrenmesi modelleri de sunar. Hizmet modelleri: SaaS, PaaS, IaaS.

**9. (derste sözlü, 01:57:20)** Bağlam (context) nedir?

> **Çözüm:** Bir eşyanın ya da kişinin o andaki durumunu ifade eden her türlü bilgi.

**10. (derste sözlü, 01:58:58)** İnsan-bilgisayar etkileşimi neden bu kadar önemli hale geldi?

> **Çözüm:** Cihazlarla giderek daha çok etkileşimdeyiz; cihazların bilgiyi bize sunma ve bizden alma şekilleri kritik hale geldi. Makineler insanların işlerini devraldıkça onlarla iletişim kurmanın yolları önem kazanıyor.

**11. (derste sözlü, 02:00:27)** İlk bilgisayarlar bilgiyi bizden nasıl alıyordu?

> **Çözüm:** Mekanik olarak ve delikli kartlarla; ardından klavye, fare, joystick, dokunmatik ekran ve sesli komut geldi.

**12. (derste sözlü, 02:03:11)** Ses tanımadaki büyük başarıyı sağlayan teknoloji nedir?

> **Çözüm:** Yapay zekâ; daha ayrıntılı olarak derin öğrenme, büyük veri ve daha kapasiteli donanımlar.

**13. (derste sözlü, 02:13:48)** Mobil telefon, smartphone ve feature phone arasındaki fark nedir?

> **Çözüm:** Mobil telefon, taşınabilir telefonların genel adıdır ve iki türü kapsar. Feature phone arama ve mesaj odaklıdır, sensörü yok denecek kadar azdır. Smartphone dokunmatik ekranı, sensörleri ve binlerce uygulamayı çalıştırabilen bilgisayar yeteneğiyle çevresiyle etkileşip karar verebilir.

**14. (derste sözlü, 02:20:51)** Mobil telefonlar dışında hangi cihazlar mobil cihaz sayılır?

> **Çözüm:** Tabletler, akıllı saatler, giyilebilir cihazlar, dronlar ve araçlar; akıllı TV ailenin "kuzeni" sayılır, dizüstü bilgisayar daha çok bilgisayar sınıfındadır.

**15. (derste sözlü, 02:23:48)** Dronların sensör ağlarına göre en büyük farkı nedir?

> **Çözüm:** Üç boyutta hareket etmeleri ve üç boyutta kontrol edilmeleri gerekmesi. Sensör ağları genelde düzlemde varsayılarak planlanır.

**16. (derste sözlü, 02:27:41)** Televizyon mobil bir cihaz mıdır?

> **Çözüm:** Tam olarak değil; hareketli değildir. Ama kablosuz haberleşmesi, mobil cihazlardaki kısıtlara benzer kısıtları ve mobil yaklaşımlarla geliştirilen uygulamaları nedeniyle mobil cihazlara yakın kabul edilir.

## Dersin Toparlaması

Bu ilk derste mobil programlamaya doğrudan kodla değil, mobil teknolojilerin temeliyle girildi. Mobiliteyi mümkün kılan kablosuz iletişim, 1G'den 5G'ye hücresel ağ nesilleri, Wi-Fi, Bluetooth, BLE, NFC, GSM ve GPS gibi haberleşme yöntemleri ve konum belirlemede pil tüketiminin belirleyici rolü ele alındı. Sensörlerin askeri uygulamalardan çevresel uygulamalara, oradan akıllı telefonlara ve IoT'ye uzanan yolculuğu; bulut bilişim, yapay zekâ ve insan-bilgisayar etkileşiminin mobil teknolojiyle iç içeliği anlatıldı. Ubiquitous computing ve çevresel zekâ tanımlandı; bağlam, aktüatör, mantıksal sensör, feature phone, smartphone ve mobil cihaz ailesi kavramları netleştirildi.

Bütün bu konuların ortak noktası, mobil uygulama geliştirmenin masaüstü ya da web geliştirmeden farklı kısıtlar altında, özellikle sınırlı pil kapasitesi altında, insanla sürekli etkileşen cihazlar için yapılmasıdır. Sonraki derste mobil cihazlara daha yakından bakılacak, mobil uygulama geliştirme yöntemleri, programlama dilleri ve geliştirme ortamları ele alınacak; ardından Android programlamanın temellerine geçilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
