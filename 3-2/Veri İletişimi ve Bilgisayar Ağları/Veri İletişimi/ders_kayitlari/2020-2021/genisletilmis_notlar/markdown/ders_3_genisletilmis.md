# Ders 3 Genişletilmiş Notu: Çoğullama (FDM, WDM, TDM), Hata Tespit ve Hata Düzeltme Teknikleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yeri: Fiziksel Katmandan Veri Bağı Katmanına
- 2. Çoğullama (Multiplexing) Neden Gerekli?
- 3. FDM: Frekans Bölmeli Çoğullama
- 4. WDM: Dalga Boyu Bölmeli Çoğullama
- 5. TDM: Zaman Bölmeli Çoğullama
- 6. Hata Kontrolüne Giriş: Hatanın Nedenleri ve Türleri
- 7. Kontrol Bloğu Mantığı
- 8. VRC: Dikey Artıklık Kodu (Eşlik Kontrolü)
- 9. LRC: Boylamsal Artıklık Kodu
- 10. CRC: Döngüsel Artıklık Kontrolü
- 11. Checksum (Sağlama Toplamı)
- 12. Hata Düzeltme: Hamming Kodu
- 13. Ders Sonundaki Soru-Cevaplar
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Yeri: Fiziksel Katmandan Veri Bağı Katmanına

Önceki derste paralel ve seri iletim teknikleri ile iletişim ortamlarının özellikleri konuşulmuştu. Bu konular fiziksel katmana yakındı, veri bağı katmanına da kısmen değiniyordu. Bu derste önce önceki haftadan kalan çoğullama (multiplexing) konusu bitirildi. Ardından OSI referans modelinde veri bağı katmanında yapılan işlere geçildi: hata tespit (error detection) ve hata düzeltme (error correction) yöntemleri.

Haftalık konu planında bu ders "Multiplexing (TDM, FDM), Error Detection and Error Correction Techniques" başlığını taşıyor (ekrandan, 00:10:00).

## 2. Çoğullama (Multiplexing) Neden Gerekli?

Veriyi bir yerden bir yere göndermek için iki uç arasında kablolu ya da kablosuz bir bağ olmalıdır. Uzak noktalar arasında radyo frekansı dışında kablosuz bağ pek uygun değildir. Hoca bunu bir örnekle açıkladı: Telefondan yurt dışındaki birine mesaj gönderdiğimizde veri yalnız baz istasyonuna kadar kablosuz gider. Sonrası kablolu bir hattır, örneğin deniz altından geçen kablolar. Her iletişim kurmak isteyen çiftin arasına ayrı hat çekmek hem fiziksel olarak imkânsız hem de maddi açıdan çok pahalıdır.

Slayttaki şekil iki durumu karşılaştırıyor (ekrandan, 00:15:00):

- Solda üç bilgisayar karşıdaki üç bilgisayara üç ayrı hatla bağlıdır.
- Sağda üç bilgisayar bir MUX'a bağlanır. MUX ile DEMUX arasında tek bir kalın hat vardır. DEMUX karşı taraftaki üç bilgisayara dağıtım yapar.

Kişisel bir bilgisayarın ihtiyaç duyduğu kapasite sınırlıdır: Bir kullanıcı en çok örneğin 4 megabitlik yükleme yapıyor olabilir, döşenen hat ise gigabit düzeyindedir. Ayrıca kullanıcı bu tepe hıza her zaman çıkmaz; çoğu zaman ne indirme ne de yükleme kapasiteyi zorlar. Bu yüzden bir grup makinenin trafiği MUX'tan geçirilir, tek bir sinyal gibi karşıya gönderilir, karşı tarafta DEMUX bu sinyali açar ve her veriyi ilgili alıcıya iletir.

### 2.1 Kablosuz tarafta çoğullama

Aynı fikir kablosuz iletişimde de vardır. Televizyon ve radyo bu şekilde çalışır. Cep telefonları ise zaman bölmeli çoğullama yapar: Baz istasyonu antenin zamanını böler. Hocanın örneğinde antenin her saniyesi bin parçaya bölünür ve her parçada farklı bir cihaza hizmet verilir.

Baz istasyonları istatistiğe göre boyutlandırılır. Örneğin bir istasyona aynı anda 7000 cihaz bağlı olabilir, ama aynı anda iletişim kuran en çok 500 civarındadır. Bu yüzden istasyon bin cihaza hizmet verecek biçimde kurulur. Bir deprem gibi olağanüstü bir durumda 7000 cihazın hepsi aynı anda konuşmaya çalışır. Herkes hizmet almaya çalışınca istasyon hiçbirine düzgün hizmet veremez.

Wi-Fi da aynı mantıkla düşünülebilir: Her kullanıcı için ayrı bir ağ adı yayınlansaydı durum çok sıkıntılı olurdu, oysa tek bir ağ birçok kullanıcıya hizmet verir.

Çoğullamanın üç temel tekniği vardır: frekans bölmeli (FDM), dalga boyu bölmeli (WDM) ve zaman bölmeli (TDM) çoğullama.

## 3. FDM: Frekans Bölmeli Çoğullama

Slayttaki maddeler şunlardır (ekrandan, 00:20:00 ve 00:25:00):

- $\sum (\text{p2p } BW) < \text{total } BW$
- Her sinyalin farklı bir taşıyıcı sinyali vardır.
  - Gönderilen sinyal, taşıyıcı sinyallerin toplamıdır.
  - Ses: 300–3300 Hz bant genişliği.
  - Koruma bandı (guarded band).
- Televizyon ve radyo yayınları.

### 3.1 Bant genişliği koşulu

Önce iki cihaz arasındaki noktadan noktaya (peer to peer) bant genişliğine bakılır. Çoğullanacak bütün cihazların noktadan noktaya bant genişliklerinin toplamından daha büyük bant genişliğine sahip bir hat gerekir. Hocanın örneği: Her biri 10 kbps bant genişliğine sahip 10 cihaz varsa, $10 \times 10 = 100$ kbps eder ve FDM için çekilecek hat 100 kbps'den büyük olmalıdır.

### 3.2 Taşıyıcı sinyaller ve toplam sinyal

Önceki haftalarda veriyi göndermek için bir taşıyıcı sinyalin üzerine koyduğumuzu görmüştük. FDM'de her makinenin taşıyıcı sinyali farklıdır. On makine varsa on farklı taşıyıcı kullanılır, bu sinyallerin tamamı toplanır ve karşıya tek bir sinyal olarak gönderilir. Karşıya giden şey onlarca ayrı sinyal değil, tek bir sinyaldir. Alıcı tarafta Fourier dönüşümü gibi yöntemlerle bu sinyal yeniden ayrıştırılır (demultiplexing) ve kaç makinenin verisi çoğullandıysa o kadar ayrı sinyal elde edilir.

Hattın taşıyabileceği taşıyıcı sayısının bir sınırı vardır. Sınır dolduğunda yeni bir talep gelirse (örneğin bir afet anında) o talep için taşıyıcı ayrılamaz.

Ses verisi 300–3300 Hz aralığında çalışır, yani ses için kullanılan taşıyıcı bu aralığı taşıyabilmelidir. Örneğin iki farklı şehirden yapılan iki telefon görüşmesi bir noktadan sonra aynı hattan gider. Seslere öyle farklı taşıyıcılar eklenir ki gittikleri yerde birbirinden ayrılabilirler.

### 3.3 Koruma bandı

Gönderilen sinyal kendi frekansının biraz altına ve üstüne taşar. Hoca bunu radyo örneğiyle anlattı: 88.6 frekansındaki bir istasyonu dinlerken frekansı 88.55'e indirirseniz hem bu istasyonu hem de 88.5'teki istasyonu kısmen duyarsınız. Bu taşmayı dengelemek için kanallar arasına ayrıca bir koruma bandı (guard band) bırakılır. Bu yüzden hattın bant genişliği yalnız kanalların toplamından değil, koruma bantlarıyla birlikte toplamdan da büyük olmalıdır.

> **Hocanın vurgusu:** Koruma bandı kısmı önemlidir; kanallar birbirine karışmasın diye her kanalın çevresinde boşluk bırakılır.

### 3.4 Frekans–zaman grafiği

Slayttaki grafikte dikey eksen frekans, yatay eksen zamandır (ekrandan, 00:25:00). Channel 1, Channel 2, …, Channel n frekans ekseninde üst üste dizilmiş, zaman ekseni boyunca uzanan şeritlerdir. Bütün kanallar aynı anda gönderildiği için zaman ekseni hepsi için ortaktır. Kanalların arasındaki boşluklar koruma bantlarıdır. FDM en çok televizyon ve radyo sinyallerinin taşınmasında kullanılır. Televizyonda bir kanalı manuel eklerken frekansını, uydusunu, polarizasyonunu girmek de bu mantığın sonucudur.

**Soru:** Grafikte kanallar frekans ekseninde neden bu kadar geniş çizilmiş? **Cevap:** Çizim semboliktir, üzerinde değer yoktur. Aralıklar daha dar çizilse de bir şey değişmezdi. Grafiği yakınlaştırılmış bir görüntü gibi düşünmek gerekir. Kanal genişlikleri genelde aynıdır, ama bazı kanalların fiziksel olarak daha fazla yer kapladığı durumlar da vardır.

## 4. WDM: Dalga Boyu Bölmeli Çoğullama

Artık santraller arası bağlantılar ve yurt dışı çıkışları fiber optik kablolarla yapılıyor. Fiber optikte veri iletimi ışık üzerinden yapılır, bu yüzden çoğullama da biraz farklıdır. Yapı olarak FDM'ye çok benzer: Beyaz ışık spektrumlara ayrıldığında farklı bantlar (kanallar) görülür ve veri bu kanalların içinde gönderilebilir. Görünen birkaç bölgenin her birinin de birçok alt kanalı vardır.

Çoğullama prizmalarla yapılır:

- Gönderici tarafta farklı kanallardan gelen ışıklar bir prizmadan geçirilerek beyaz ışığa dönüştürülür.
- Hattan giden şey yalnız beyaz ışıktır; içeride gökkuşağı renklerinde ayrı dalgalar gitmez.
- Alıcı tarafta benzer bir prizma beyaz ışığı yeniden farklı spektrumlara ayırır ve her kanala erişilir.

Hoca bir de şu farkı belirtti: Radyo, televizyon, Wi-Fi ve mobil şebeke sinyallerini göremeyiz, ama fiber optikte kullanılan bu sinyaller görünür spektrumdadır. Bu yüzden fiber optik kablonun ucuna gözle bakılmamalıdır.

## 5. TDM: Zaman Bölmeli Çoğullama

### 5.1 Bant genişliği koşulu ve çalışma mantığı

Slaytta TDM için koşul $\max(\text{p2p } BW) < BW$ olarak verilmiş (ekrandan, 00:30:00). Hocanın örneğinde 10 makinenin bant genişlikleri farklıdır, en yükseği 10 kbps'dir; hattın bant genişliği bundan büyük olmalıdır.

> **Ders sonrası not:** Hoca TDM'ye geçerken FDM için "noktadan noktaya bant genişliklerinin toplamından daha küçük bir bant genişliği gerekiyordu" dedi. Doğrusu, FDM'de hattın bant genişliğinin toplamdan **büyük** olması gerektiğidir (slayt ve önceki anlatım da böyledir).

> **Ders sonrası not:** Slayttaki $\max(\text{p2p } BW) < BW$ koşulu yalnız gereken en düşük sınırı söyler. Hattın taşıması gereken veri hızı, bütün kaynakların hızları toplamından (artı çerçeveleme bitlerinden) az olamaz; derste aşağıda çözülen 8250 bit/s örneği de girişlerin toplamı üzerinden hesaplanır. Bu, büyük olasılıkla slaytın kısaltılmış bir ifadesidir.

TDM'de bütün kanalların frekansı, yani çalışma bandı aynıdır. Zaman eksenini kanallara böler. Slayttaki grafikte Channel 1, Channel 2, …, Channel n zaman ekseni üzerinde yan yana dizilmiş dikey şeritlerdir. Telefon örneğinde LTE ile aynı frekans aralığından gönderirsiniz, ama baz istasyonu size hizmet verirken zamanını örneğin 1000 parçaya böler. Bu parçalardan biri size, bir başkası başka bir kullanıcıya ayrılır.

TDM'nin senkron ve asenkron çalışan türleri vardır.

### 5.2 Senkron TDM

Slayttaki şekilde dört gönderici vardır (ekrandan, 00:35:00): A'nın kuyruğunda A1–A4, B'de B1–B2, C'de C1–C3, D'de yalnız D1 bekler. Şekilde yalnız çoğullama ve gönderme kısmı vardır; karşı tarafta bir de demultiplexing ve açma kısmı olacaktır.

Senkron TDM'de gönderici sayısı belli olduğu için çerçeve uzunluğu da bellidir: dört gönderici varsa her çerçevede dört yuva vardır. Her çerçevenin başında, onun bir çerçeve olduğunu gösteren bir çerçeve biti (frame bit, synch) bulunur. Veriler iletilmesi istenen sırayla alınır:

| Çerçeve | Yuva 1 | Yuva 2 | Yuva 3 | Yuva 4 |
|---|---|---|---|---|
| 1 | A1 | B1 | C1 | D1 |
| 2 | A2 | B2 | C2 | boş |
| 3 | A3 | boş | C3 | boş |
| 4 | A4 | boş | boş | boş |

D'nin ikinci elemanı olmadığı için ikinci çerçevede onun yuvası boş gider. Sonra B biter, sonra C biter ve onların yuvaları da boş gider. Bu düzende alıcının hangi makinenin veri gönderip göndermediğini anlaması çok kolaydır: Çerçevenin ilgili yuvasına bakar, veri varsa o makine göndermiştir, yoksa göndermemiştir. Tek seferde tek çerçeve gönderilmek zorunda da değildir; birden fazla çerçeve de gönderilebilir.

Temel sorun şudur: Bazı makineler diğerlerine göre çok yoğun veri gönderiyor, diğerleri nadiren gönderiyorsa yuvaların çoğu boş gider. Hoca bunu kaba bir hesapla anlattı: Dört yuvalık bir çerçevede yalnız bir yuva doluysa kapasitenin yüzde 75'i boşa gider. Gönderici sayısı 100 olsa ve yalnız biri yoğun gönderse kayıp çok daha büyük olur.

Senkron TDM'nin uygun olduğu durum, göndericilerin aşağı yukarı eşit oranda yük gönderdiği durumdur:

- Ses verisi: Baz istasyonu size zaman ayırır; sizinle aynı anda konuşan başka birinin gönderdiği veri boyutu da neredeyse aynıdır. Görüşmeyi kapattığınız anda TDM'den çıkarsınız ve istasyon o zamanı başka bir kullanıcıya ayırır.
- Güvenlik kameraları: Bir metro istasyonundaki yüzlerce kamera sürekli ve belli boyutlarda veri gönderir. Kamera "önemli bir şey olmadı" diye veri göndermeyi bırakmaz. Bu verilerin bir merkeze taşınmasında senkron TDM mantıklıdır.

**Soru:** Son çerçevede iki yuva boş. Boşluğu göstermek için bir şey gönderiyor muyuz, yoksa yalnız dolu yuvalar mı gidiyor? **Cevap:** Yuva boş gönderilir, çünkü çerçeve boyutu bellidir ve alıcı çerçeveyi bu boyuta göre açar. Daha küçük bir çerçeve gönderilmez. Boş yuva, sinyal verilmeyen ama zamanı belli olan bir aralıktır. Hoca bunu fenerle Mors alfabesi gönderen birine benzetti: Fenerin sönük olması 0 demektir, ama ne kadar süre sönük kaldığı da önemlidir. Bu tür karışıklıkları önlemek için önceki haftalarda görülen kodlama teknikleri, uzun sıfır dizilerinin arasına desen ekliyordu. Ayrıca bu çerçeve veri bağı katmanına girdiğinde önüne ve arkasına kontrolle ilgili başka alanlar da eklenecektir. Şekilde "A1" diye gösterilen şey de tek bir bit değil, aslında büyük bir veri parçasıdır.

### 5.3 Senkron TDM hız hesabı

Hocanın çözdüğü örnek şudur: Dört gönderici birim vardır. Her birim saniyede eşit sayıda, 250 karakter göndermek ister (güvenlik kamerası görüntüsü gibi). Her çerçevede her birimden bir karakter bulunur ve her çerçevenin başına bir çerçeveleme biti eklenir. İletişim hızı en az kaç bit/s olmalıdır?

- Verilen: 4 birim, birim başına 250 karakter/s, karakter 8 bit (ASCII), çerçeve başına 1 senkronizasyon biti.
- Saniyede 250 çerçeve gider; her çerçevede 4 karakter vardır.
- Veri bitleri: $250 \ \tfrac{\text{çerçeve}}{\text{s}} \times 4 \ \tfrac{\text{birim}}{\text{çerçeve}} \times 8 \ \tfrac{\text{bit}}{\text{birim}} = 8000$ bit/s. Birimler sadeleşir, geriye bit/s kalır.
- Senkronizasyon bitleri: $250 \times 1 = 250$ bit/s.
- Sonuç: $8000 + 250 = 8250$ bit/s en düşük iletişim hızıdır.

### 5.4 Asenkron TDM

Asenkron TDM'de yine dört birim farklı miktarda veri göndermek ister (ekrandan, 00:40:00): A'da dört, B'de iki, C'de üç, D'de bir veri birimi vardır. Yuvalar sırayla, yalnız verisi bekleyen birimlerden doldurulur:

| Çerçeve | Yuva 1 | Yuva 2 | Yuva 3 | Yuva 4 |
|---|---|---|---|---|
| 1 | A | B | C | D |
| 2 | A | B | C | A |
| 3 | A | C | boş | boş |

İlk çerçevede her birimden veri vardır. İkinci çerçevede D'nin verisi kalmadığı için sıra yeniden A'ya döner. Üçüncü çerçevede yalnız A ve C kalmıştır. Senkron örnekte dört çerçevede giden veri burada üç çerçeveye sığar. Slayttaki yuvalarda her verinin yanında kaynağını gösteren bir alt indis vardır (A₁, B₂, C₃, D₄).

Buradaki sorun şudur: Senkron TDM'de çerçevenin dördüncü yuvasında her zaman D'nin verisi olduğunu biliyorduk; asenkron TDM'de bu değişebilir. Bu yüzden verinin içine "hangi makineden geliyorum, hangi makineye gidiyorum" bilgisi eklenir, böylece alıcı tarafta demultiplexing sırasında hangi parçanın hangi makineye ait olduğu çözülebilir. Bu ek bilgi verinin boyutunu büyütür. Çerçeve boyutu sabit tutulursa, senkron TDM'de dört çerçevede giden veri ek bilgiler yüzünden üç çerçeveye sığmayabilir ve yine dört çerçeve gerekebilir.

> **Hocanın vurgusu:** Seçim ihtiyaca göre yapılır. Göndericiler arasındaki dengesizlik çok fazlaysa verilere küçük adres bilgileri ekleyerek asenkron TDM yapılır. Makinelerin gönderdiği veriler birbirine çok yakın düzeydeyse senkron TDM oldukça mantıklıdır.

## 6. Hata Kontrolüne Giriş: Hatanın Nedenleri ve Türleri

### 6.1 Hata her zaman vardır

Veri karşı tarafa gönderilirken hatalarla karşılaşılabilir. Hata tek bir bitte de olabilir, birden fazla bitte de. Alıcının, gelen verinin hatalı olduğunu anlayabilmesi gerekir. Bazı yapılar bunun ötesine geçip "hatalı geldiyse şöyle düzelt" diyebilir.

> **Hocanın vurgusu:** Veri iletişimi yapıyorsak her zaman hata vardır. Bu yüzden alıcı, gönderilen verinin hatalı olup olmadığını anlayabilmelidir.

OSI modelinde hata kontrolü veri bağı katmanında, veri paketlenirken yapılır (ekrandan, 01:10:00). Kontrol yalnız alıcıda "hata var mı?" diye bakmak değildir; gönderici taraf da veri bağı katmanında çeşitli işlemler yapar.

### 6.2 Hatanın nedenleri

Slayttaki liste (ekrandan, 01:10:00):

- **Zayıflama (attenuation):** Bağıran birinin sesi uzaklaştıkça zayıflar. Sinyal de kilometrelerce uzağa giderken ortamın dirençleri yüzünden hem kablolu hem kablosuz ortamda zayıflar.
- **Gecikme bozulması (delay distortion):** Görüntü ve ses gibi eş zamanlı gitmesi gereken veriler farklı kanallardan ya da farklı tekniklerle gidiyorsa karşıya da eş zamanlı ulaşmalıdır. Slayt gelip ses üç dakika sonra gelirse akış anlaşılamaz. Ses ve görüntü için kullanılan gönderim ve hata kontrol teknikleri farklı olduğu için bu, gerçek zamanlı çalışması gereken önemli bir problemdir.
- **İletişim ortamındaki gürültü:**
  - Isıl gürültü (thermal noise): Bakır kablodaki elektronların "rastgele" denilen hareketinden doğar.
  - İntermodülasyon gürültüsü (intermodulation noise): Farklı modülasyonların birbiri üzerindeki etkisidir. Radyo dinlerken bir an başka bir istasyonun yayınının araya girmesi buna örnektir.
- **Elektromanyetik etki:** Ethernet kablolarında bir kablodan akım geçince çevrede elektromanyetik alan oluşur ve kablolar birbirini etkiler.
- **Dış etkiler:** Yolun altına döşenmiş kablonun üzerinden geçen ağır araçların ya da iniş-kalkış yapan uçakların oluşturduğu titreşimler.

### 6.3 Hata türleri

Gönderdiğimiz veride hatanın hangi boyutta gerçekleşeceği istatistiksel olarak analiz edilmelidir, çünkü her hata türüne uygun teknikler farklıdır:

- **Tek bit hatası (single bit error):** Örneğin 8 bitlik bir veride yalnız bir bit bozulur.
- **Çoklu bit hatası (multi bit error):** Birbirinin ardı sıra gelmeyen farklı bitlerde iki ya da daha fazla hata oluşur.
- **Hata patlaması (burst error):** Birbirinin ardı sıra gelen bitlerde çoklu bit hatası oluşur.

Bilgisayar ortamında karşıya giden şey her zaman 1 ve 0'lardır, bu üç durum da bu bitler üzerinden tanımlanır.

## 7. Kontrol Bloğu Mantığı

### 7.1 Akla gelen ama işe yaramayan iki çözüm

Slaytta iki soru vardır (ekrandan, 01:15:00):

- **Her iki tarafta da orijinal veri olsa?** Gönderilen veri karşı tarafta da varsa hata yüzde yüz tespit edilir. Ama veri zaten karşı taraftaysa onu göndermenin bir anlamı kalmaz.
- **Veriyi iki kez göndermek?** Alıcı "hatalı" der, veri bir kez daha gönderilir. İkinci gönderimde doğru gitme olasılığı biraz artar, ama üçüncü, dördüncü, on beşinci gönderimde de hata olabilir.

Hoca burada insanla bilgisayar arasındaki farkı vurguladı: Bir insana bir şey söylediğinizde "anlamadım" derse, ilk söylediğinizin bir kısmı aklında kalmıştır ve ikinci seferde kalan kısma odaklanır. Bilgisayar ise sanki hiçbir şeyini anlamamış gibi verinin tamamını yeniden ister; tek bir bitte hata olsa bile yalnız o bit değil, bütün veri yeniden gönderilir.

### 7.2 Kontrol bloğu

Kullanılan yöntem, verinin önüne ya da arkasına bir kontrol bloğu eklemektir. Kontrol bloğu sabit bir değer değildir; verinin ne olduğuna bağlı olarak hesaplanır. Farklı bir veri olsaydı blok da farklı olurdu. Paketlenen birimde veri ile kontrol bloğu art arda eklenir.

Alıcı, kontrol bloğunun nasıl oluşturulduğunu bilir: Örneğin gönderici CRC kullandıysa alıcı da bunu bilir ve yapılan işlemin tersini yapar. Her iki taraf da protokolü bilir.

- Hata yoksa veri doğru kabul edilir.
- Hata varsa iki yol vardır: Tek bit hatası söz konusuysa düzeltmek için işlemler yapılabilir; çoğu durumda ise "veriyi bana yeniden gönder" denir.

Bu derste kontrol bloğunu oluşturmanın dört yöntemi görüldü: VRC, LRC, CRC ve checksum. Ardından hata düzeltme için Hamming kodu anlatıldı.

## 8. VRC: Dikey Artıklık Kodu (Eşlik Kontrolü)

Slayttaki maddeler (ekrandan, 01:20:00):

- Eşlik kontrolü (parity check).
- Basit bir hata kodlama tekniği.
- Hata sayısı tek olmalıdır (yakalanabilmesi için).
- XOR işlemi.

VRC, verideki 1'lerin sayısının tek mi çift mi olduğunu karşı tarafa bildirir. En basit ve en temel hata tespit yöntemidir. Hatayı yüzde yüz tespit edemez, ama hataların neredeyse hepsinin tek bit hatası olduğu biliniyorsa iyi bir yöntem olabilir.

### 8.1 VRC örneği

Hocanın örneğinde 7 bitlik bir veri vardır ve içinde üç tane 1 bulunur. 1'lerin sayısı her zaman çift olsun istendiği için VRC biti 1 olarak eklenir. Böylece eşlik biti ile birlikte 8 bitte dört tane 1 olur. Verideki 1 sayısı dört olsaydı VRC biti 0 olurdu; yani VRC biti her zaman 1 değildir.

<!-- BELİRSİZ: Slayttaki 7 bitlik verinin ve alıcıda bozulmuş hâllerinin bit dizileri karelerde yer almıyor; altyazıdan da tam çıkarılamıyor. Aşağıdaki senaryolar yalnız 1 sayıları üzerinden yazıldı. -->

Alıcı tarafta üç senaryo vardır:

- Veri bozulmadan gelir. Alıcı 1'leri sayar, dört tane bulur (çift), veriyi doğru kabul eder.
- Bir bit bozulur. Alıcı beş tane 1 sayar (tek), veriyi kesinlikle hatalı diye işaretler. Ya düzeltmeye çalışır ya da veriyi yeniden ister.
- İki bit bozulur: Bir 0, 1 olur; bir 1, 0 olur. Alıcı yine dört tane 1 sayar (çift) ve veriyi doğru sanır. Oysa gönderilen veriyle karşılaştırıldığında iki yerde hata vardır.

VRC, tek bit hatası için kurgulanmış bir yöntemdir; çoklu bit hatalarında çözüm üretemez.

## 9. LRC: Boylamsal Artıklık Kodu

LRC iki boyutlu bir VRC'dir (ekrandan, 01:25:00). Gönderilecek dört byte sütun olarak yazılır. Her byte'ın 1'leri sayılır ve VRC biti eklenir. Buna ek olarak farklı byte'ların aynı sıradaki bitleri de aynı şekilde XOR'lanır ve LRC sütunu oluşur.

### 9.1 LRC tablosu

Slayttaki tablo (ekrandan, 01:25:00):

| | Byte 1 | Byte 2 | Byte 3 | Byte 4 | LRC |
|---|---|---|---|---|---|
| bit 1 | 1 | 0 | 1 | 1 | 1 |
| bit 2 | 0 | 0 | 1 | 1 | 0 |
| bit 3 | 0 | 1 | 0 | 1 | 0 |
| bit 4 | 1 | 1 | 0 | 1 | 1 |
| bit 5 | 1 | 0 | 1 | 0 | 0 |
| bit 6 | 0 | 1 | 1 | 0 | 0 |
| bit 7 | 1 | 0 | 0 | 0 | 1 |
| VRC | 0 | 1 | 0 | 0 | 1 |

Hesap adımları:

- Byte 1'de dört tane 1 vardır, VRC 0. Byte 2'de üç tane 1 vardır, VRC 1. Byte 3 ve Byte 4'te dörder tane 1 vardır, VRC 0.
- İlk satırda (1, 0, 1, 1) üç tane 1 vardır, LRC 1. İkinci satırda (0, 0, 1, 1) iki tane, LRC 0. Diğer satırlar da aynı şekilde: 0, 1, 0, 0, 1.
- Sağ alt köşe biti 1'dir. VRC satırında (0, 1, 0, 0) bir tane 1 vardır, LRC sütununda (1, 0, 0, 1, 0, 0, 1) üç tane 1 vardır. İki yönden de 1 çıkar; köşe bit çift yönlü bir kontroldür.

**Soru:** Sağ alt köşe biti hem üstündeki sütunu hem de solundaki satırı çifte tamamlamalı. İkisi farklı sonuç verirse ne yazılır? **Cevap:** Böyle bir durum olmaz. Hoca bunu sayılarla açıkladı: Bir tablodaki sayıları satır satır toplayıp satır toplamlarını, sütun sütun toplayıp sütun toplamlarını yazarsanız, köşedeki genel toplam her iki yoldan da aynı çıkar.

### 9.2 Gönderim sırası

Veri matris olarak gitmez, yine bir bit dizisi olarak gider. Slayttaki gönderim (ekrandan, 01:30:00) sütun sütun, yukarıdan aşağıya yapılır:

```text
10011010 | 00110101 | 11001100 | 11110000 | 10010011 (LRC)
```

Her 8 bitlik blok bir byte'ın 7 bitine VRC bitinin eklenmesiyle oluşur. Son blok LRC sütunu ve köşe bitidir. Gönderim başka bir sırayla da yapılabilir, bunun önemi yoktur.

### 9.3 LRC'nin yakalayamadığı hata

LRC, VRC'ye göre kontrol düzeyini bir adım artırır, ama yine de yakalayamadığı durumlar vardır. Slayttaki ikinci satır hatalı alınan veriyi gösterir (ekrandan, 01:30:00):

```text
Gönderilen: 10011010 | 00110101 | 11001100 | 11110000 | 10010011
Alınan    : 10011010 | 01110111 | 11001100 | 10110010 | 10010011
```

Byte 2'de ve Byte 4'te 2. ve 7. bitler değişmiştir. Her bozuk byte'ta iki bit değiştiği için o byte'ın eşliği değişmez. 2. ve 7. satırlarda da ikişer bit değiştiği için satır eşlikleri de değişmez. Sonuçta bütün VRC ve LRC bitleri doğru çıkar ve alıcı hatayı göremez. Yani aynı sıradaki bitlerde çift yönlü hata değişimleri olduğunda LRC hatayı algılayamaz.

İstatistiksel olarak LRC yalın VRC'ye göre durumu biraz iyileştirir. Fakat bedeli vardır: Veriye hata kontrolü için daha fazla bit eklenirse karşıya daha büyük bir veri gönderilmiş olur.

> **Ders sonrası not:** Hoca toplam verinin 32 bit olduğunu ve üzerine 13 bit eklendiğini söyledi. Tablodaki veri 4 × 7 = 28 bittir. Eklenen bitler 4 VRC + 7 LRC + 1 köşe biti = 12 bittir; gönderilen toplam 5 × 8 = 40 bittir.

### 9.4 LRC üzerine sorular

**Soru:** Hata olunca dört byte'ın tamamını yeniden mi gönderiyoruz? **Cevap:** Evet. Bunu bir çerçeve olarak düşünmek gerekir. VRC de LRC de yalnız "bu veride hata var" der, hatanın nerede olduğunu her zaman söyleyemez. Bu yüzden alıcı çerçevenin yeniden gönderilmesini ister. "Yeniden gönder" mesajı da bir iletişimdir ve o da hatalı gidebilir; bu konular ilerleyen haftalarda görülecek.

**Soru:** Bitlerin LRC'nin göremeyeceği şekilde denk gelmesi çok uç bir durum mu, yoksa gerçekten başımıza gelebilir mi? **Cevap:** Bu, kullanılan ortamın hataya ne kadar açık olduğuyla ilgilidir. VRC ve LRC kullanan teknikler hâlâ vardır. Örneğin bir işlemcinin çekirdekleri arasında veri gönderiliyorsa, karşılaşılabilecek en kötü hata önceden hesaplanmıştır; hata olasılığı milyarda bir gibi bir düzeydeyse bu yöntemler kullanılabilir. Bunu kimse tahmin yürütmez; ortam analiz edilir: Orijinal veri iki tarafta da varken hatta çok sayıda veri gönderilir, dışarıdan darbe gürültüsü üretilir, elektronların daha fazla hareket etmesini sağlayacak yüksek voltajlarda çalışılır. Bu stres testleriyle ortamın ne tür hatalar ürettiği görülür ve yöntem buna göre seçilir.

**Soru:** VRC ya da LRC bitleri de gönderilirken değişebilir mi? **Cevap:** Evet, değişebilir; bu da bir hatadır. LRC ayrı ve hiç hata almayan bir kanaldan gönderilmez. Verinin tamamı hata alabilir; hatanın başta, sonda ya da ortada olması bir şeyi değiştirmez. Bazı teknikler bu tür durumlara daha elverişlidir ve ilerleyen kısımda görülür.

**Soru:** Köşe bitine ihtiyaç olduğuna göre gönderim, bütün veri okunduktan sonra mı başlıyor? **Cevap:** Evet. Gönderen tarafta bütün veri okunur, bitler tek tek sayılır ve kontrol blokları elde edilir. Alan taraf da bu işlemin kontrolünü yapar. İletişim genelde çift yönlü (dupleks) olduğu için her iki taraf da bu işlemleri yapar. Bunun için ağ kartı gibi donanımların içinde özel devreler vardır. Alt seviye programlamadan hatırlanacağı gibi XOR işlemi diğer işlemlere göre hızlı çalışır; bu tür işlerde kullanışlı olduğu için donanımda hızlı yapılması tercih edilmiştir. Bir görüntünün içindeki 1'lerin sayılması bile, GHz düzeyinde çalışan işlemciler sayesinde gerçek zamanlı yapılabilir.

## 10. CRC: Döngüsel Artıklık Kontrolü

CRC, checksum ile birlikte en çok duyulan kontrol tiplerinden biridir. Örneğin 3–4 GB'lık bir işletim sistemi kalıbı indirirken, indirilen verinin doğruluğunu kontrol etmek için ayrıca kontrol değerleri verilir.

Slayttaki maddeler (ekrandan, 01:40:00):

- Gönderilecek veri önceden belirlenmiş bir polinoma bölünür.
- Kalan değer, hata kontrol kodu olarak gönderilecek veriye eklenir.
- Alıcı tarafta kalanın sıfır olması, iletimin hatasız olduğu anlamına gelir.

Polinom $M$ bitten oluşuyorsa kalan $M-1$ bit olur. Örneğin 4 bitlik bir polinomda kalan 3 bittir ve bu 3 bit CRC olarak eklenir. Alıcı tarafta sonuç sıfır çıkıyorsa veri hatasız gelmiştir, sıfırdan farklıysa hata vardır.

Hoca, yaygın CRC polinomlarının 13., 17. ve 33. dereceden olduğunu, 33. dereceden polinom kullanıldığında bir hatanın fark edilmeme olasılığının neredeyse yok denecek kadar az olduğunu söyledi. Ardından 12. ve 16. dereceden ITU standartlarından ve 32. dereceden polinomlardan söz etti. Ayrıca bu polinomların derecelerinin asal seçildiğini belirtti.

> **Ders sonrası not:** Hoca önce "13., 17. ve 33. dereceden" polinomlar dedi, sonra 12, 16 ve 32. dereceden polinomlardan söz etti. Yaygın standartlar (CRC-12, CRC-16, CRC-32) büyük olasılıkla 12, 16 ve 32. derecedendir; bu polinomlar 13, 17 ve 33 bitle yazılır. Aynı şekilde CRC-32'de verinin sonuna büyük olasılıkla 32 bit eklenir. Derecenin asal olması da büyük olasılıkla genel bir kural değildir; 12, 16 ve 32 asal sayı değildir.

### 10.1 CRC örneği

Slayttaki soru (ekrandan, 01:45:00): "Example: Data Sent: 100100, polynom: $x^3 + x^2 + 1$, CRC = ?"

Hoca bunun çok basit bir soru olduğunu, ama işlemin nasıl yapıldığını görmek için birlikte çözüleceğini söyledi. Çözüm ekranda kalemle yazıldı (ekrandan, 01:50:00).

**Adım 1: Böleni bulmak.** Polinomda bir kuvvetin katsayısı varsa (CRC'de bu hep 1'dir) o basamağa 1, yoksa 0 yazılır:

- $x^3$ var → 1
- $x^2$ var → 1
- $x^1$ yok → 0
- $x^0 = 1$ var → 1

Bölen 1101'dir. 4 bit olduğu için $M = 4$.

**Adım 2: Sıfır eklemek.** Verinin sonuna $M - 1 = 3$ tane sıfır eklenir: 100100**000**.

**Adım 3: Mod 2 bölme.** İlkokulda öğrenilen bölmeye benzer, ama çıkarma yerine XOR yapılır (aynıysa 0, farklıysa 1). Her adımda yalnız dört bitlik bloğun ilk bitine bakılır: İlk bit 1 ise bölüme 1 yazılır ve 1101 ile XOR'lanır; 0 ise bölüme 0 yazılır ve 0000 ile XOR'lanır. Sonra sıradaki bit aşağı indirilir.

```text
1001 XOR 1101 = 0100   bölüme 1, sonraki bit (0) inir -> 1000
1000 XOR 1101 = 0101   bölüme 1, sonraki bit (0) inir -> 1010
1010 XOR 1101 = 0111   bölüme 1, sonraki bit (0) inir -> 1110
1110 XOR 1101 = 0011   bölüme 1, sonraki bit (0) inir -> 0110
0110 XOR 0000 = 0110   bölüme 0, sonraki bit (0) inir -> 1100
1100 XOR 1101 = 0001   bölüme 1, bitler bitti
```

Bölüm 111101, kalan 001'dir.

**Adım 4: Sonuç.** Kalan 001, CRC kodudur. Başta eklenen üç sıfır silinip yerine kalan yazılır. Gönderilen veri: **100100001**. Gönderilen veri bu şekilde biraz büyümüş olur. Alıcı tarafta işlemin tersi yapılır.

> **Ek bilgi (derste anlatılmadı):** Alıcı, gelen 100100001 dizisini sıfır eklemeden aynı bölene (1101) mod 2 böler. Hata yoksa kalan 000 çıkar; kalan sıfırdan farklıysa veri hatalı gelmiştir.

**Soru:** Bölme işleminde bulduğumuz bölümün bir anlamı var mı? **Cevap:** Bölümün hiçbir anlamı yoktur. Ancak bölüm basamaklarını doğru yazmak gerekir: Örneğin ilk biti 0 olan bloğa 0 yazıp 0000 ile işlem yapılmazsa doğru kalana ulaşılamaz.

**Soru:** Bu normal matematik bölmesi mi? **Cevap:** Bildiğimiz bölmeye benzer, ama çıkarma yerine XOR kullanılır, bu yüzden biraz farklıdır.

**Soru:** Kalan, eklenen sıfırların yerine mi yazılıyor ve bu işlem veri gönderilmeden önce mi yapılıyor? **Cevap:** Evet. Bu işlem göndermeden önce, veri bağı katmanında yapılır. Sondaki 000 yerine 001 yazılır. Karşı tarafta işlem tersine yapılır: Kalan bilindiği için sonuç sıfır çıkıyorsa hata yoktur, sıfırdan farklıysa hata vardır.

Hoca, örnekte üçüncü dereceden bir polinom kullanıldığını, gerçek sistemlerde ise 33. dereceden polinomlara bölündüğünü söyledi. Onun hesabıyla 33. dereceden bir polinom 34 bitle ifade edilir ve verinin sonuna $34 - 1 = 33$ bit eklenir. Üçüncü dereceden bir polinomla hatanın her zaman doğru tespit edilemeyebileceği, 17 ya da 33 gibi yüksek dereceli polinomlarla neredeyse hiç hata kaçırılmadığı söylenir.

**Soru:** Şu ana kadar yalnız hata olup olmadığına baktık, hatanın nerede olduğuna bakmadık, değil mi? **Cevap:** Evet. Hata tek bitteyse yerinin nasıl bulunacağı birazdan görülecek. Birden fazla bitte hata varsa yerini bulmanın da yöntemleri vardır, ama bu işlemler çoğunlukla veriyi yeniden göndermekten daha uzun sürer. Paketleme ve açma zaman aldığı için genelde "veriyi yeniden gönder" demek daha makuldür. Yeniden göndermek çok pahalıysa durum değişir: Örneğin Mars'a giden bir verinin ulaşması saatler sürüyorsa, yeniden göndermek yerine hatayı düzeltebilecek bir yöntemle göndermek istenebilir. Seçim kullanılan ortama göre yapılır.

## 11. Checksum (Sağlama Toplamı)

Slayttaki maddeler (ekrandan, 02:15:00):

- Gönderici veriyi $N$ bitlik parçalara böler (genelde 16 bit).
- Parçalar bir tümleyen (first complementary) aritmetiğiyle toplanır. Böylece yalnız $N$ bitlik bir toplam elde edilir.
- Toplamdan ikiye tümleyen (two's complement) hesaplanır. Hesaplanan değer gönderilecek bilginin sonuna eklenir.
- Checksum tek sayıdaki hataların hepsini, çift sayıdakilerin çoğunu yakalar. Ancak bir parçada 1 olan bir ya da daha fazla bit 0 olurken başka bir parçada aynı hizada 0 olan bit 1 olursa, sütun toplamında fark oluşmadığı için hata anlaşılmaz.

Hocanın anlatımı şöyledir: Örneğin 256 bitlik bir veri gönderilecekse önce 16 bitlik parçalara ayrılır. Parçaların her biri için bir tümleyen işlemi yapılır ve parçalar alt alta toplanır. Toplamdan yine 16 bitlik bir değer elde edilmesi beklenir; taşmalar ayrı bir anlam taşımaz. Elde edilen toplamın tümleyeni alınır ve bu değer sağlama (checksum) kodu olur. Parçalar sırayla gönderilir, en sona sağlama kodu eklenir. Örneğin 17 parça gönderilecekse karşıya 18 parça gider. Sağlama kodunun uzunluğu parçaların uzunluğuyla aynıdır.

Alıcı son parçanın sağlama için kullanıldığını bilir. İşlemi sağlama koduyla birlikte tekrar yapar. Sonuç sıfırsa veri doğru gelmiştir, sıfırdan farklıysa veri hatalıdır. Hata varsa, tek bit hatası varsayılıyorsa düzeltme yöntemleri kullanılabilir ya da "lütfen yeniden gönder" denir.

Checksum ile ilgili derste sayısal bir örnek yapılmadı. Hoca bunun bir araştırma ödevi gibi kişinin kendisinin deneyebileceği bir konu olduğunu söyledi.

> **Ders sonrası not:** Hoca anlatımında "her parçanın bir tümleyeni alınıp toplanıyor, toplamın ikiye tümleyeni alınıyor" dedi; slaytta da toplamdan ikiye tümleyen hesaplandığı yazıyor. Yaygın kullanılan İnternet sağlama toplamında büyük olasılıkla parçalar bir tümleyen aritmetiğiyle (taşan elde başa eklenerek) toplanır ve sonucun **bir tümleyeni** sağlama kodu olarak gönderilir. Alıcı bütün parçaları sağlama koduyla birlikte aynı şekilde toplayıp sonucun tümleyenini aldığında 0 bulur.

## 12. Hata Düzeltme: Hamming Kodu

### 12.1 Hata düzeltmeye geçiş

Şu ana kadar görülen yöntemler yalnız gelen veride hata olup olmadığını anlamaya çalışıyordu; hatanın yeri üzerinde durulmadı. Burada akla şu gelmemelidir: İnternetten 1 GB'lık bir dosya indirilirken bir bit hata olursa 1 GB yeniden indirilmez. Konuşulan hatalar, parçalara bölünmüş verinin parçalarındaki hatalardır. Hatalı parça hangisiyse yalnız o parça yeniden istenir.

İki yol vardır: Ya "veriyi yeniden gönder" denir ya da tek bir hata varsa Hamming kodu (Hamming distance mantığı) ile hata düzeltilir. Hoca, Levenshtein ve Hamming uzaklıklarının veri yapıları gibi derslerde görülmüş olabileceğini hatırlattı.

### 12.2 Kontrol bitlerinin sayısı

Slayttaki maddeler (ekrandan, 02:20:00):

- $m$ bitlik veri gönderilirse hata 1, 2, …, $m$. bitte olabilir.
- Hatasız durum da eklenince durum sayısı $m+1$ olur.
- Kontrol bloğunun uzunluğu: $\log_2(m+1) \le r$.

Burada yalnız tek bit hatası konuşulmaktadır. Hoca'nın örneği: $m = 7$ ise $7 + 1 = 8$ ve $\log_2 8 = 3$, yani en az 3 kontrol biti gerekir. Ancak kontrol bitleri de bozulabilir. Hata tespitinde bu sorun değildi, çünkü kontrol verisi bozulsa bile karşılaştırmada hata görülür. Hatayı düzeltmeye çalışırken ise kontrol bitlerindeki hatanın da düzeltilebilmesi gerekir. Bu yüzden hoca $7 + 3 + 1 = 11$ hesabıyla yaklaşık 4 bitlik bir $R$ değerine ulaştı. Böylece 7 veri biti ve 4 kontrol biti ile toplam 11 bit gönderilir.

> **Ders sonrası not:** Slayttaki $\log_2(m+1) \le r$ koşulu kontrol bitlerinin kendisinde oluşabilecek hataları hesaba katmaz. Tek bit hatasını düzelten Hamming kodu için doğru koşul $2^r \ge m + r + 1$'dir. $m = 7$ için $r = 3$ yetmez ($8 < 11$), $r = 4$ yeter ($16 \ge 12$). Hocanın ulaştığı 4 kontrol biti bu koşulla uyumludur.

### 12.3 Kontrol bitlerinin yerleşimi ve formüller

Kontrol bitleri 2'nin kuvveti olan konumlara yerleştirilir: 1, 2, 4, 8, 16, … Slayttaki yerleşim (ekrandan, 02:25:00):

| B11 | B10 | B9 | B8 | B7 | B6 | B5 | B4 | B3 | B2 | B1 |
|---|---|---|---|---|---|---|---|---|---|---|
| D7 | D6 | D5 | R4 | D4 | D3 | D2 | R3 | D1 | R2 | R1 |

Slayttaki formüller:

- $R_1 = B_1 \oplus B_3 \oplus B_5 \oplus B_7 \oplus B_9 \oplus B_{11}$
- $R_2 = B_2 \oplus B_3 \oplus B_6 \oplus B_7 \oplus B_{10} \oplus B_{11}$
- $R_3 = B_4 \oplus B_5 \oplus B_6 \oplus B_7$
- $R_4 = B_8 \oplus B_9 \oplus B_{10} \oplus B_{11}$

Burada bir döngü vardır: $R_1$'i hesaplamak için $B_1$ gerekir, ama $B_1$ zaten $R_1$'in kendisidir. Aynı sorun $R_2$–$B_2$, $R_3$–$B_4$ ve $R_4$–$B_8$ için de vardır. Bu yüzden gönderici tarafta kontrol bitlerinin konumları önce boş bırakılır ve kontrol bitleri yalnız veri bitlerinden hesaplanır:

- $R_1 = B_3 \oplus B_5 \oplus B_7 \oplus B_9 \oplus B_{11}$
- $R_2 = B_3 \oplus B_6 \oplus B_7 \oplus B_{10} \oplus B_{11}$
- $R_3 = B_5 \oplus B_6 \oplus B_7$
- $R_4 = B_9 \oplus B_{10} \oplus B_{11}$

### 12.4 Hamming kodu örneği

Gönderilecek veri (D1 … D7) 1, 0, 1, 1, 0, 0, 1'dir (ekrandan, 02:30:00). Konumlara yerleştirilince:

| B11 | B10 | B9 | B8 | B7 | B6 | B5 | B4 | B3 | B2 | B1 |
|---|---|---|---|---|---|---|---|---|---|---|
| 1 | 0 | 0 | ? | 1 | 1 | 0 | ? | 1 | ? | ? |

Kontrol bitleri sırayla XOR alınarak hesaplanır: önce ilk iki bitin XOR'u, sonra çıkan sonuçla sıradaki bitin XOR'u, böyle devam edilir.

- $R_1 = B_3 \oplus B_5 \oplus B_7 \oplus B_9 \oplus B_{11} = 1 \oplus 0 \oplus 1 \oplus 0 \oplus 1 = 1$
- $R_2 = B_3 \oplus B_6 \oplus B_7 \oplus B_{10} \oplus B_{11} = 1 \oplus 1 \oplus 1 \oplus 0 \oplus 1 = 0$
- $R_3 = B_5 \oplus B_6 \oplus B_7 = 0 \oplus 1 \oplus 1 = 0$
- $R_4 = B_9 \oplus B_{10} \oplus B_{11} = 0 \oplus 0 \oplus 1 = 1$

Kontrol bitleri yerlerine konunca gönderilen kod sözcüğü (B11 … B1) şudur (ara adım eklendi):

```text
B11 B10 B9 B8 B7 B6 B5 B4 B3 B2 B1
 1   0   0  1  1  1  0  0  1  0  1   ->  10011100101
```

> **Ders sonrası not:** Altyazıda $R_4$ için "0" geçiyor. Slaytta $R_4 = 0 \oplus 0 \oplus 1 = 1$ yazıyor; doğru değer 1'dir.

Veri boyutu her zaman 7 bit olmak zorunda değildir. Örneğin tek seferde 300 bit de gönderilebilir; o zaman da kontrol bitleri 2'nin kuvveti olan konumlara konur ve formüller değişir.

### 12.5 Alıcı tarafı ve hata tablosu

Alıcı, gönderilen bloğun kaç bit olduğunu ve kontrol bitlerinin hangi konumlarda olduğunu bilir. Kontrol bitlerini yeniden hesaplar ve gelen kontrol bitleriyle XOR'lar; "karşılaştırmak" aslında XOR'lamaktır. Her şey doğruysa iki değer aynıdır, XOR sonucu 0000 çıkar ve veri hatasızdır. Bir değer farklıysa XOR sonucunda 1'ler çıkar ve hatanın yeri slayttaki tablodan okunur (ekrandan, 02:25:00):

| | R4 | R3 | R2 | R1 | Bilgi |
|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 | Hatasız |
| 1 | 0 | 0 | 0 | 1 | 1. bitte hata |
| 2 | 0 | 0 | 1 | 0 | 2. bitte hata |
| 3 | 0 | 0 | 1 | 1 | 3. bitte hata |
| 4 | 0 | 1 | 0 | 0 | 4. bitte hata |
| 5 | 0 | 1 | 0 | 1 | 5. bitte hata |
| 6 | 0 | 1 | 1 | 0 | 6. bitte hata |
| 7 | 0 | 1 | 1 | 1 | 7. bitte hata |
| 8 | 1 | 0 | 0 | 0 | 8. bitte hata |
| 9 | 1 | 0 | 0 | 1 | 9. bitte hata |
| 10 | 1 | 0 | 1 | 0 | 10. bitte hata |
| 11 | 1 | 0 | 1 | 1 | 11. bitte hata |

Slaytta tablodaki bazı 1 hücreleri gri, bazıları taralı gösterilmiştir.

Hatanın yeri bulununca düzeltmek kolaydır, çünkü bir bitin yalnız iki değeri vardır: Hatalı bit 0 ise doğrusu 1, 1 ise doğrusu 0'dır. Bu yüzden Hamming kodu hatanın değerine değil, yerine odaklanır.

> **Ek bilgi (derste anlatılmadı):** Tablodaki $R_4R_3R_2R_1$ değeri ikilik bir sayı olarak okunduğunda doğrudan hatalı bitin numarasını verir (örneğin 0110 = 6). Bunun nedeni her kontrol bitinin, konum numarasının ikilik gösteriminde ilgili basamağı 1 olan bitleri kapsamasıdır: $R_1$ tek numaralı konumları (1, 3, 5, …), $R_2$ ikinci basamağı 1 olanları (2, 3, 6, 7, 10, 11) kapsar. Alıcı slayttaki ilk formülleri, yani kontrol bitinin kendi konumunu da içeren hâlini ($R_1 = B_1 \oplus B_3 \oplus \dots$) kullanır; hata yoksa hepsi 0 çıkar. Böylece gönderici ile alıcı arasındaki "R1 mi B1 mi" çelişkisi ortadan kalkar.

### 12.6 Hamming kodunun sınırları

> **Hocanın vurgusu:** Hamming kodu tek bit hatası (single bit error) içindir. Tek bitte hata varsa yeri bulunabilir.

İstatistiksel olarak tek bit hatası daha olasıdır, ama çoklu bit hatalarının sayısı da göz ardı edilemeyecek kadar fazladır. Birden fazla hatanın yerini bulmak için Hamming kodunun karmaşık sürümleri vardır, ama o kadar çok ayrık değer hesaplanması gerekir ki birden fazla hata olasılığı varsa bu yol, veriyi yeniden göndermekten daha uygulanabilir (feasible) değildir. Ayrıca önceki kodlarda olduğu gibi burada da XOR kullanıldığı için, çift sayıda hata olup biri 0'dan 1'e, diğeri 1'den 0'a değiştiğinde çok farklı olasılıklar ortaya çıkar.

### 12.7 Hamming kodu üzerine sorular

**Soru:** $R_1$ için B3, B5, B7, B9, B11 değerlerini rastgele mi verdik, yoksa bir tabloya göre mi? **Cevap:** Bunlar gönderilecek verinin kendisidir. Kontrol bitlerinin yeri hesaplandığı için o konumlar boş bırakılır, veri bitleri diğer konumlara yerleştirilir. Örneğin B3 0 olsaydı, kontrol tablosundan bağımsız olarak oraya 0 yazılırdı ve sonuç değişebilirdi.

**Soru:** Bu formülleri üretirken bir kural var mı? **Cevap:** Hamming kodunun kuralı vardır ve formüller gönderilecek verinin boyutuna göre değişir. Her boyut için farklı formüller vardır. Hocaya göre Hamming kodunda boyut keyfî seçilemez; örneğin 7 ya da 15 bit gönderilebilir, 15 bitte bir de $R_5$ olur ve $R_1$ hesabına başka bitler de girer. Kişi kafasına göre 17 bit gönderemez; önceden tanımlanmış formüller kullanılır.

**Soru:** Gönderirken alttaki (sadeleştirilmiş) formüllerle R'leri hesaplıyoruz, açarken üstteki formülü mü kullanıyoruz? **Cevap:** Gönderen ve alan tarafta farklı işlemler yapılır. Alıcı hangi konumların kontrol biti olduğunu bilir, onları yerleştirerek $R_1$'i yeniden elde edebilir. Hoca bu örnek için böyle çözülebildiğini, ama sorunun genel cevabını o an bilmediğini söyledi.

**Soru:** Tablodaki bazı 1'lerin taralı, bazılarının gri olmasının anlamı ne? **Cevap:** Hoca o an kesin bir cevap veremedi. Kontrol bitinin tek ya da çift olmasına göre olasılıkların farklılaştığını, tek konumlu bitlerde hata olasılığının biraz daha fazla olabileceğini düşündüğünü, ama bunu sonraki derste netleştireceğini söyledi.

**Soru:** Hamming kodu checksum'ın içinde bir yöntem mi? **Cevap:** Hayır. Checksum hata tespiti (error detection) başlığı altındadır: Alıcı bir sağlama yapar ve hatanın olup olmadığını anlar. Hamming kodu ise hata düzeltme (error correction) yöntemidir: Hata varsa yerini bulup düzeltir. İkisi birbirinden bağımsızdır; Hamming kodu checksum'ın alt dalı değildir.

## 13. Ders Sonundaki Soru-Cevaplar

Ders sonunda bir öğrenci görülen konuları kendi cümleleriyle özetledi; hoca bu özeti düzelterek konuları ayırdı:

- Önce hata türleri ayrılmalıdır: tek bit hatası, çoklu bit hatası ve ardışık bitlerde oluşan çoklu bit hatası (patlama).
- Tek bit hatalarında VRC ve LRC kullanılabilir ve iyi sonuç verir. Birden fazla hata olduğunda, özellikle aynı sıradaki bitlerde farklı yönde hatalar olduğunda bulmakta zorlanırlar.
- CRC, yüksek dereceli polinomlar kullanarak hatanın kaçırılmasını en aza indiren bir yöntemdir.
- Checksum veriyi belirli uzunlukta parçalara ayırır, parçaların bir tümleyenlerini alıp toplar, toplamın tümleyenini sağlama kodu olarak gönderir. Alıcı işlemi tekrar yapar; çıkan sağlama sonucu sıfırsa veri doğru, değilse hatalıdır.
- Hamming kodu ise tamamen ayrı bir başlıktır: hatanın yerini bulup düzeltmek.

**Soru:** Hamming kodu tek bitlik hataları düzeltip yerini buluyor. İki bitlik hataların varlığını da anlayabiliyor muyuz? Tablodaki işaretler bununla ilgili olabilir mi? **Cevap:** Hoca kesin bir cevap vermedi; işaretleri bir sebeple koymuş olabileceğini ama hatırlamadığını, soruyu sonraki derste ele alacağını söyledi.

**Soru:** Fiziksel katman kablolar ya da kablosuz ortamdır; veri bağı katmanı da bilgisayardaki ağ kartları mıdır? **Cevap:** Bu derste anlatılan her şey veri bağı katmanında gerçekleşir. Ancak ağ kartı yalnız veri bağı katmanının işlerini yapmaz, veri bağı katmanında olanlar da yalnız bunlar değildir. İlerleyen haftalarda veri bağı katmanına devam edilecek, sonra ağ katmanı ve diğer katmanlardaki işlemler anlatılacak. Dersin tamamı aslında OSI katmanlarının arka planında neler olduğunu anlatır. Bir öğrencinin ağ teknolojileri dersinin bu dersin devamı olduğunu söylemesi üzerine hoca, ağ konularının daha üst katmanları ilgilendirdiğini, ama oradaki konuları (örneğin hata düzeltme yöntemleri) bu altyapı olmadan anlamanın çok zor olduğunu belirtti.

## Örnek Sorular

**Soru 1** (ekrandan, 01:45:00): Gönderilecek veri 100100, üreteç polinomu $x^3 + x^2 + 1$'dir. CRC kodu nedir?

> **Çözüm (derste verildi, ekrandan, 01:50:00):** Bölen 1101'dir ($M = 4$). Verinin sonuna 3 sıfır eklenir: 100100000. Mod 2 bölmede ara sonuçlar 0100, 0101, 0111, 0011, 0110, 0001; bölüm 111101, kalan 001'dir. CRC = **001**, gönderilen veri **100100001**. Alıcıda 100100001 ÷ 1101 işleminin kalanı 000 çıkar.

**Soru 2** (derste sözlü, 00:38:02): Dört birim her saniye 250 karakter gönderiyor. Senkron TDM'de her çerçevede her birimden bir karakter (8 bit) var ve her çerçevenin başına 1 çerçeveleme biti ekleniyor. Hat en az kaç bit/s olmalıdır?

> **Çözüm (derste verildi):** $250 \times 4 \times 8 + 250 = 8000 + 250 = 8250$ bit/s.

**Soru 3** (ekrandan, 02:30:00): Veri bitleri D1 … D7 = 1, 0, 1, 1, 0, 0, 1 olan 11 bitlik Hamming kodunda $R_1$, $R_2$, $R_3$, $R_4$ kontrol bitlerini bulun.

> **Çözüm (derste verildi, ekrandan):** $R_1 = 1 \oplus 0 \oplus 1 \oplus 0 \oplus 1 = 1$; $R_2 = 1 \oplus 1 \oplus 1 \oplus 0 \oplus 1 = 0$; $R_3 = 0 \oplus 1 \oplus 1 = 0$; $R_4 = 0 \oplus 0 \oplus 1 = 1$. Kod sözcüğü (B11 … B1): 10011100101.

**Soru 4** (ekrandan, 01:30:00): LRC ile gönderilen 10011010 | 00110101 | 11001100 | 11110000 | 10010011 dizisi alıcıya 10011010 | 01110111 | 11001100 | 10110010 | 10010011 olarak ulaşıyor. Alıcı hatayı fark eder mi?

> **Çözüm (derste verildi):** Fark etmez. Byte 2 ve Byte 4'te 2. ve 7. bitler değişmiştir. Her bozuk byte'ta iki bit, her bozuk satırda da iki bit değiştiği için bütün VRC ve LRC eşlikleri doğru çıkar.

**Soru 5** (derste sözlü, 02:54:05): Hamming kodu tek bitlik hataları düzeltebiliyor. İki bitlik hataların varlığı da anlaşılabilir mi?

> **Çözüm (derste verilmedi):** Bu derste görülen 11 bitlik Hamming kodu iki bitlik hatayı güvenilir biçimde ayırt edemez: İki bit bozulduğunda sendrom sıfırdan farklı çıkar, ama başka bir konumu gösterir ve alıcı yanlış biti "düzeltir". İki bitlik hataları da tespit edebilmek için kod sözcüğünün tamamına ek bir genel eşlik biti eklenir (genişletilmiş Hamming, SECDED). Sendrom sıfırdan farklıyken genel eşlik doğru çıkıyorsa iki bitlik hata vardır ve düzeltme yapılmaz, veri yeniden istenir.

## Dersin Toparlaması

Ders iki bölümden oluştu. İlk bölümde aynı iletim ortamının birden fazla akış arasında nasıl paylaştırıldığı görüldü: FDM frekans eksenini kanallara bölüp aralarına koruma bantları koyar, WDM fiber optikte aynı fikri ışığın dalga boylarıyla uygular, TDM ise zamanı yuvalara böler. Senkron TDM'de her göndericinin sabit bir yuvası vardır ve yük dengeliyse verimlidir. Asenkron TDM'de yuvalar yalnız verisi olanlara verilir, ama her parçaya adres bilgisi eklenir.

İkinci bölümde veri bağı katmanındaki hata kontrolüne geçildi. Hata her zaman vardır; zayıflama, gecikme bozulması, gürültü ve dış etkenler tek bit, çoklu bit ve patlama hatalarına yol açar. Veriden hesaplanan bir kontrol bloğu eklenerek hata tespit edilir: VRC tek boyutlu, LRC iki boyutlu eşlik kontrolüdür; CRC mod 2 polinom bölmesinin kalanını, checksum ise parçaların tümleyen toplamını kullanır. Hata düzeltme tarafında Hamming kodu, 2'nin kuvveti olan konumlara yerleştirilen kontrol bitleriyle tek bit hatasının yerini bulur ve düzeltir. Hamming tablosundaki işaretlerin anlamı ve iki bitlik hataların tespiti sorularının sonraki derste ele alınacağı söylendi. Sonraki haftalarda veri bağı katmanının diğer işlerine (yeniden gönderim isteği gibi) geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
