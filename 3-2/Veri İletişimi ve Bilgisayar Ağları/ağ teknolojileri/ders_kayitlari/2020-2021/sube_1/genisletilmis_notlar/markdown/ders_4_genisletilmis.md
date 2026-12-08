# Ders 4 Genişletilmiş Notu: Ağ Katmanında Servis Kalitesi (Quality of Service)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Servis Kalitesine Giriş
- 2. Uygulama Gereksinimleri
- 3. Ağ Servis Kategorileri: CBR, VBR, ABR
- 4. Trafik Şekillendirme
- 5. Leaky Bucket ve Token Bucket
- 6. Paket Zamanlama: Round Robin ve WFQ
- 7. Kabul Kontrolü ve Akış Tanımı
- 8. Bütünleşik Servisler (Integrated Services) ve RSVP
- 9. Ayrımlaştırılmış Servisler (Differentiated Services)
- 10. Örnek Sorular

Bu ders iki öğretim üyesi tarafından birlikte anlatıldı; biri slaytları yönetip ara ara ek örnekler verdi. Notta ikisinin anlatımı birlikte aktarılır, gerektiğinde "ikinci hoca" diye ayrılır.

## 1. Servis Kalitesine Giriş

Bir önceki derste tıkanıklık kontrolü (congestion control) işlenmiş ve konu servis kalitesine (Quality of Service, QoS) kadar gelmişti. Bu dersin amacı QoS'u olabildiğince ayrıntılı işleyip ağ katmanının bu bölümünü tamamlamaktır. Sonra ağlar arası bağlantı (internetworking) konusuna, yani TCP/IP'nin ağ katmanındaki karşılığı olan IP'ye geçilecektir.

Slayttaki QoS başlıkları şunlardır (ekrandan, 00:05:00):

- Application requirements (uygulama gereksinimleri)
- Traffic shaping (trafik şekillendirme)
- Packet scheduling (paket zamanlama)
- Admission control (kabul kontrolü)
- Integrated services (bütünleşik servisler)
- Differentiated services (ayrımlaştırılmış servisler)

### 1.1 QoS neden gerekir?

Bütün uygulamaların ağdan beklentisi aynı olsaydı ve uygulamalar trafiğe bağlı olarak farklı davranmasaydı QoS'tan söz etmek anlamlı olmazdı. Oysa uygulamalar belirli örnekler üzerinden kategorilere ayrılabilir ve her kategoriye bant genişliği, gecikme gibi ölçütlerle kalite standartları getirilebilir. Hocalar, derste o anda yaşanan ses sorunlarının da (çevrim içi derste ses ve görüntü trafiğinin taşınması) bu kalite kısıtlarının bir parçası olduğunu belirtti.

### 1.2 Başlıklara genel bakış

Ağ katmanı paketlerin topolojide bir noktadan diğerine atlamalı (hop-by-hop) taşınmasını sağlar. Önceki derste görüldüğü gibi topolojinin tasarım kriterlerine uyulmazsa ya da söz verilenden fazla trafik üretilirse doğrudan tıkanıklık oluşur. Bu yüzden servis kalitesini kontrol etmenin en iyi yolu trafiği şekillendirmektir; şekillendirme, trafiğin uygulamadan nasıl çıktığından bağımsız olarak ağ katmanında yapılır.

- Şekillendirme host tarafında yapılırsa **traffic shaping** adını alır.
- Host'un bağlı olduğu servis sağlayıcı (ISP) tarafında, topolojinin bütününde (bütüncül, holistik biçimde) yapılırsa **traffic policing** (trafik denetimi) olur. ISP topolojinin sahibi ve yöneticisi olduğu için bu iş yalnızca uygulamanın çıkış noktasında değil, ağın tamamında yapılır.

Paket zamanlama, işletim sistemleri dersindeki işlemci zamanlamasının karşılığıdır. Orada paylaşılan kaynak işlemci zamanıydı; burada yönetilmesi gereken kaynak, paketlerin bir noktadan diğerine aktarılmasıdır. Bu yüzden paketlerin hareketi üzerinden bir zamanlama (scheduling) yapılır.

Kabul kontrolü tıkanıklık kontrolünde de görülmüştü: uygulama servis sağlayıcıyla el sıkışır ve "bant genişliği, hız ve gecikme açısından ihtiyacım bu; ben bu kurallara uyacağım, sen de paketlerimin buna uygun gitmesini sağla" der. Tıkanıklık kontrolü yöntemlerinin bir ucunda önleyici (preventive, proaktif), öbür ucunda tepkisel (reactive) yöntemler vardı; kabul kontrolü bunların ortasında, uygulama ile topolojiyi yönetenler arasında karşılıklı bir anlaşma olarak durur.

### 1.3 Integrated ve differentiated servislere iki bakış

QoS uygulanırken olaya hangi taraftan bakıldığına göre bütünleşik servis (integrated service) ya da ayrımlaştırılmış servis (differentiated service) istenebilir. Hoca bunu İngilizcedeki "tomato" kelimesinin iki farklı okunuşuna benzetti: ikisi de aynı kapıya çıkar.

- **Integrated:** Servisler aynı topoloji üzerinden kaynaktan hedefe taşınmak zorundadır. Bunlar bir kurala göre birleştirilerek aktarılır; birleştirirken her servisin "şu biçimde trafik üreteceğim" diye beyan ettiği kurallar gözetilir.
- **Differentiated:** Servis sağlayıcı gelen trafiğe bakar, sınıflandırır, farklılıklarını ortaya çıkarır (differentiation) ve "bu uygulama şu sınıfta, ona şunu uygulayacağım" der.

Hoca bunu yukarıdan aşağı (top-down) ve aşağıdan yukarı (bottom-up) bakış olarak da özetledi.

İkinci hoca, differentiated services'e yalnızca kullanıcının QoS isteği olarak bakılmaması gerektiğini ekledi. ISP'ler eşler arası (peer-to-peer) trafiği genelde istemez; bir telefon şirketi de kendi altyapısı üzerinden başka birinin IP üzerinden ses (voice over IP) hizmeti vermesini sözleşmeyle yasaklayabilir. ISP bu trafiği tanımlayıp (bir sınıfa koyup) sınırlamak, atmak ya da farklı fiyatlandırmak isteyebilir. Kısacası QoS teknikleri hem kullanıcının ya da uygulamanın servis kalitesi hem de ağın genel servis kalitesi açısından düşünülmelidir.

### 1.4 Over-provisioning yeterli mi?

İkinci hoca bir alternatifi de hatırlattı: ağ gereğinden geniş tasarlanırsa (over-provisioning) QoS ile uğraşmaya gerek kalmayabilir. Karasal telefon ağı bunun örneğidir; telefonu kaldırdığınızda her zaman çevir sesi (dial tone) alırsınız, çünkü kapasite boldur. Ancak "gereğinden fazla"nın ne kadar olması gerektiği bilinmez; bugün fazla tasarlanan kapasite üç ya da beş yıl sonra yetersiz kalabilir. Bu yüzden sonunda yine QoS'a ihtiyaç duyulur.

## 2. Uygulama Gereksinimleri

### 2.1 Dört ölçüt

Uygulamaların ağ katmanından kalite açısından beklediği dört ölçüt vardır:

- **Bandwidth (bant genişliği)**
- **Delay (gecikme)**
- **Jitter:** gecikmenin anlık değişimi. Hoca bunu gecikme dağılımının standart sapması olarak açıkladı: normal (Gauss) dağılım geniş ve basık bir şapka gibi mi, yoksa sivri bir ok gibi mi?
- **Loss (kayıp)**

### 2.2 Uygulama gereksinimleri tablosu

Slayttaki tablo şöyledir (ekrandan, 00:25:00). Slaytın başlığı "Different applications care about different properties; we want all applications to get what they need" der.

| Uygulama | Bandwidth | Delay | Jitter | Loss |
|---|---|---|---|---|
| Email | Low | Low | Low | Medium |
| File sharing | High | Low | Low | Medium |
| Web access | Medium | Medium | Low | Medium |
| Remote login | Low | Medium | Medium | Medium |
| Audio on demand | Low | Low | High | Low |
| Video on demand | High | Low | High | Low |
| Telephony | Low | High | High | Low |
| Videoconferencing | High | High | High | Low |

Slaytın altındaki not: "High" zorlayıcı bir gereksinim demektir, örneğin düşük gecikme ihtiyacı.

> **Hocanın vurgusu:** Tablodaki Low, Medium ve High bant genişliğinin düşük, orta ya da yüksek olması değildir. Bant genişliğinin, gecikmenin, jitter'ın ya da kaybın o uygulamanın kalitesine etkisidir. Low ise o ölçüt çok etkili değildir, High ise çok etkilidir.

Slaytta bazı High değerleri pembe ile vurgulanmıştır. Hocalar, video on demand satırındaki bant genişliği "High" değerinin de vurgulanması gerektiğini, unutulduğunu belirtti.

### 2.3 Uygulamaların tek tek incelenmesi

**E-posta.** Bir e-postayı gönderdiğinizde, alıcının posta kutusuna o anda düşmesini beklemiyorsanız, sizden çıktığı anda iş sizin için bitmiştir. Bilgiyi gönderip cevabını almak zamansal olarak birbirinden ayrılmıştır, çok asenkrondur; anlık istek-cevap (request-response) yoktur. Günümüzde e-postalar video ve ses de içerebilir, ama klasik e-posta metinden oluşur; bu yüzden bant genişliği ihtiyacı düşük kabul edilir. Gecikmeden etkilenmesi de düşüktür: iki ya da on dakika gecikmesi büyük önem taşımaz. E-posta önce istemciden bir posta sunucusuna, sonra sunucular arasında aktarılır; gönderilebilecek en büyük e-posta boyutu da zaten sınırlıdır. Paketler arası gecikmenin değişmesi (jitter) de sorun değildir. E-postadaki en büyük sorun veriyi kaybetmektir; kaybolursa tekrar gönderilmesi gerekir.

**Ses: telefon ve audio on demand.** İkinci hoca canlı bir örnek verdi: o anda yapılan ders hem bir telefon görüşmesi hem de bir sesli yayın gibidir. İkisinde de jitter High olarak işaretlidir; öğrencilerin hocaların sesini iyi ya da kötü duyması teknik olarak gecikmeye ve jitter'a bağlıdır. Jitter kötüleşince kalite de kötüleşir. Bant genişliği ise bu uygulamalarda düşük bir ihtiyaçtır: ses aktarmak için gereken bant genişliği zaten karşılanmış olmalıdır ve anlık değişmesi bizi çok etkilemez. Videoya kıyasla telefon ya da podcast dinleme gibi yalnız ses içeren işler oldukça düşük bir bant genişliğiyle yapılabilir.

> **Ders sonrası not:** Hoca, kaydı sonradan izlemeyi (audio on demand) ve telefonu aynı kategoride saydı. Tabloda ikisinin de jitter değeri High'dır, ama gecikme değerleri farklıdır: audio on demand için Low, telephony için High.

**Dosya paylaşımı.** Burada baskın ölçüt bant genişliğidir. Dosya yerel diskteyken bugün PCI Express NVMe SSD'ler kullanılıyor; diskten erişimdeki gecikmeye neredeyse hiç toleransımız yok, çünkü işlemciler ve veri yolları çok hızlandı ve işlenecek veri miktarı büyük. Aynı veriyi ağdan alırken birinci ölçüt bant genişliği olur: 1 gigabit yerine 10, 10 yerine 100 gigabit ile almak isteriz.

### 2.4 Gürültülü komşu (noisy neighbor)

Topolojide aynı anda yalnızca tek tip uygulamanın paketleri akmaz; pek çok farklı uygulamanın paketleri aynı anda akar. Önceki derste görüldüğü gibi her topolojinin birim zamanda aktarabileceği bir azami paket miktarı vardır ve bunun üstüne çıkılınca tıkanıklık başlar. Mühendislik açısından amaç, o anda aktarılacak farklı tipteki paketleri birbirinin ayağına en az basacak şekilde bir araya getirip aktarmaktır.

Hoca burada "gürültülü komşu" kavramını anlattı. Apartmanda daireler duvarlarla birbirinden ayrılmıştır ve birbirinden izole sayılır. Ama yan dairede televizyon ya da müzik yüksek sesle açılırsa, duvar inceyse ya da yüksek sesle konuşuluyorsa siz de rahatsız olursunuz. Ağda da dosya paylaşımı gibi uygulamalar ne kadar bant genişliği varsa o kadarını kullanmaya meyillidir. Kısıtlanmazsa ağın kaynaklarını tekeline alır (monopolize eder) ve diğer uygulamaları rahatsız eder. Aynı ölçütte ihtiyacı yüksek birden fazla uygulama aynı anda taşınmak zorundaysa topolojinin üzerindeki yük daha da artar.

Bu durumda yapılması gerekenler:

- Uygulamanın tipine göre en uygun kalite parametrelerini sunmak.
- Uygulamanın tipi önceden bildirilmiyorsa, trafiğe bakarak bunu anlayabilmek. Servis sağlayıcıların eşler arası trafiği ya da kendi sunmadıkları VoIP trafiğini tanıması bunun örneğidir.

## 3. Ağ Servis Kategorileri: CBR, VBR, ABR

### 3.1 ATM ağları

Slayttaki kategoriler ATM ağlarından alınmış örneklerdir. Buradaki ATM, para çekilen makine değil, **Asynchronous Transfer Mode** ağıdır. ATM hücre (cell) yapısında çalışır; bugünkü paket anahtarlamanın daha küçük ölçekli bir sürümü gibi düşünülebilir. Hücreler 53 bayt uzunluğundadır ve özel anahtarlar (switch) üzerinden aktarılır; bu sırada tamponlama ve sınırlandırma yapılır. QoS hem ATM'de hem klasik telefon ağında çok çalışılmış bir konudur. Telefon ağında tek tip trafik (ses) olduğu için konu oturmuştur; dijital dünyada sesli ve görüntülü konferansın devreye girmesi işi farklılaştırmıştır. ATM bir dönem Ethernet ile birlikte kullanıldı, bugün pek örneği kalmadı. İkinci hoca, ATM'nin bugün ADSL içinde bir katman olarak, adaptasyon katmanı 5 (AAL5) biçiminde kullanıldığını belirtti.

İkinci hocanın vurguladığı nokta şudur: küçük paket boyutu sayesinde QoS uygulama şansı artar, çünkü trafik daha hassas biçimde ölçülüp yönetilebilir. Bu fikir paket zamanlamada tekrar karşımıza çıkar.

> **Ek bilgi (derste anlatılmadı):** ATM hücresinin 53 baytı büyük olasılıkla 5 baytlık başlık ve 48 baytlık yükten oluşur. 48 bayt, büyük olasılıkla 64 bayt isteyen ABD tarafı ile 32 bayt isteyen Avrupa tarafı arasında bir uzlaşma olarak seçilmiştir. Derste bu uzlaşmaya kısaca değinildi, ama altyazı bu noktada anlaşılmıyor.

<!-- BELİRSİZ: 00:33:56 civarında ATM hücre boyunun "Amerika Avrupa" uzlaşmasıyla ilgili cümle altyazıda bozuk ("4864"); hangi sayıların söylendiği net değil. -->

### 3.2 Dört kategori

Slayttaki tablo (ekrandan, 00:35:00). Slaytın başlığı: "Network provides service with different kinds of QoS (Quality of Service) to meet application requirements".

| Network Service | Application |
|---|---|
| Constant bit rate | Telephony |
| Real-time variable bit rate | Videoconferencing |
| Non-real-time variable bit rate | Streaming a movie |
| Available bit rate | File transfer |

Slaytın notunda da videokonferansın sıkıştırma nedeniyle değişken hızlı, telefonun ise genelde daha düşük ve sabit hızla taşındığı yazar (ekrandan, 00:35:00).

### 3.3 Constant bit rate (CBR)

Bit hızı, yani bant genişliği açısından sabit olan servistir; en temel örneği telefondur. Konuşma sesinin üst frekansı yaklaşık 4 kHz'dir. Bu sesi dijitale çevirirken örnekleme teoremine (Nyquist) göre en yüksek frekansın iki katıyla, yani 8 kHz ile örneklemek gerekir. Bu yüzden telefon kanalına 10, 20 ya da 100 gibi daha büyük değerler vermenin anlamı yoktur. Şarkıcılar 20-22 kHz'e kadar çıkabilir, ama normal konuşmada ses bu sınırın altında kalır. Sonuç olarak telefon trafiği sabit hızlıdır: CBR.

<!-- BELİRSİZ: 00:35:31 ve 00:36:23'te altyazıda "3604" geçiyor; konuşma bandının üst sınırı için söylenen değer büyük olasılıkla 3400 Hz civarıdır, ama altyazıdan net değil. -->

> **Hocanın vurgusu:** "Bunu aklınızın bir kenarına yazın, önemli bir şey." İkinci hoca bunun asıl gerçek hayatta karar verirken işe yarayacağını ekledi.

> **Ders sonrası not:** Hoca bir yerde "telefon kanalının maksimum genişliği 8 kHz olacak" dedi, trafik şekillendirme kısmında da "8 kHz ile, 8 kilobit ile hiç durmadan gelecek" dedi. 8 kHz kanal genişliği değil örnekleme hızıdır; kanal genişliği yaklaşık 4 kHz'dir. Örnek başına 8 bit kullanan klasik sayısal telefon kanalında bit hızı büyük olasılıkla $8000 \times 8 = 64$ kbit/s'dir, 8 kbit/s değildir. Anlatımın özü (telefon trafiğinin sabit hızlı olduğu) doğrudur.

### 3.4 Real-time variable bit rate (RT-VBR)

Videonun temel özelliği bir sahnenin diğerine büyük olasılıkla benzememesidir: birinde aydınlık daha fazla, diğerinde daha azdır; kontrast değişir. Aynı aydınlatmada bile başınızın duruşu ya da ışığın yansıması sahnedeki değerleri değiştirir. Bu, aynı noktanın kaç bitle ifade edileceğini değiştirir. Durağan resimlerde JPEG, hareketli görüntüde MPEG ile görüntü parçalara bölünür ve parçalardaki değişim fark (delta) olarak gönderilir.

Videokonferansta görüntünün en az gecikmeyle karşıya gitmesi gerekir. Kafanızı oynattığınızda karşı taraf bunu bir saniye sonra görürse beyin bunu fark eder, çünkü yüz yüze iletişimde hareketler milisaniyeler mertebesinde algılanır. Bir yandan gerçek zamanlılık sağlanmalı, öbür yandan sahnedeki değişim yüzünden anlık bit hızı ihtiyacı değişir. Bu yüzden videokonferans **real-time variable bit rate** (RT-VBR) servisidir.

### 3.5 Non-real-time variable bit rate (NRT-VBR)

Kaydedilmiş bir ders videosu ya da bir video sitesindeki film izlenirken olaylar izlendiği anda gelişmez; çoktan kaydedilmiştir. Kareler arasındaki fark yine değiştiği için her kare için aktarılacak bilgi miktarı farklıdır, yani yine VBR vardır. Ancak bu kez istemci tarafında önden tamponlama yapılabilir: izleyici 19. saniyeyi izlerken arka planda 20, 21 ve 22. saniyeler alınıp kenara konabilir. Böylece gerçek zamanlılık ihtiyacı ortadan kalkar.

Hocalar bu noktada uygulama tablosuna geri döndü. Video on demand ile videokonferans gecikme açısından karşılaştırıldığında video on demand'de gecikmenin etkisi düşüktür: izleyici oynat tuşuna basar, video yarım saniye sonra başlar ve bu sırada yeterince veri tamponlanır; sonra akış (stream) biçiminde devam eder. Videokonferansta gecikmenin etkisi High'dır. İkisi de video aktarır ve ikisi de VBR'dir; fark birinin gerçek zamanlı, diğerinin gerçek zamanlı olmamasıdır.

### 3.6 Available bit rate (ABR)

Son kategori "olduğu kadar" anlamına gelen **available bit rate**'tir. Tabloda en altta yer almasının nedeni önceliğidir:

- Önce CBR trafiği sağlanır, çünkü adı üstünde sabit bir hız gerektirir.
- Sonra RT-VBR, sonra NRT-VBR sağlanır.
- Geriye ne kalırsa ABR'ye verilir. En tipik örneği dosya aktarımıdır.

İnternetten bir şey indirirken ilerleme çubuğu bazen göz açıp kapayana kadar dolar, bazen yavaş yavaş ilerler. Ağı o sırada üstteki üç kategorideki uygulamalar yoğun kullanıyorsa ABR kapasitesi azalır ve indirme yavaşlar. Hoca, pandemi döneminde insanların belirli saatlerden sonra ve kısıtlamaların olduğu saatlerde daha çok çevrim içi video izlediğini, bu saatlerde indirmelerin yavaşladığını örnek verdi. Ağ ve servis sağlayıcıyla bağlantı hızınız aynı kalsa bile, çalıştırdığınız başka bir uygulama bile indirme hızınızı düşürebilir, çünkü ABR en alt seviyededir.

### 3.7 Soru-cevap: ADSL ve asimetrik bağlantılar

**Soru:** İndirme (download) ile yükleme (upload) hızı arasındaki büyük fark her yerde böyle midir?

**Cevap:** ADSL'de DSL "Digital Subscriber Line" demektir; baştaki A, bağlantının asimetrik olduğunu söyler. Ev kullanıcıları servis sağlamaz, servis alır; bu yüzden ADSL dijital kanalı iki yönde simetrik şekillendirmez, eve gelen yöne daha fazla, evden çıkan yöne daha az kapasite verir. Kablo modemde de durum benzerdir. Öğrenci, ADSL ile saatler süren bir yüklemenin cep telefonu bağlantısıyla dakikalar içinde bittiğini söyledi.

**Soru:** Uydu tabanlı geniş bant internette de durum aynı mıdır? Herkese açık bir ortamda kimin ağın parçası olacağı nasıl sınırlanır?

**Cevap:** Hoca, ayrıntısını incelemediğini, ama genel teknik bilgisine göre uydu bağlantılarında yukarı ve aşağı yönlerin aynı olmadığını söyledi: gökyüzünden aşağıya veri indirmek, yerden yukarı toplayıp çıkarmaktan çok daha kolaydır ve simetrik kanal çok pahalı olur. İkinci hoca, ödenen ücrete göre simetrik ya da asimetrik bağlantı verilebileceğini ekledi. Ağa kimin katılacağı kabul kontrolünün (network admission) bir parçasıdır. Fiziksel katman kablosuz (RF) bile olsa, onun üzerine oturan katmanlarla bant genişliği sınırlaması yapılabilir; bunun için fiber ya da bakır kablo gerekmez. Bunun aracı da trafik şekillendirmedir.

İkinci hoca, mobil ağlarda bölgedeki kullanıcı sayısı arttıkça hızın düştüğünü, çünkü kaynağın paylaşılmak zorunda olduğunu, uydu ağlarında da yerden uyduya çıkış için bir merkezden geçmek gerekeceği için benzer bir paylaşımın olacağını söyledi. Hoca, dünyanın çevresini uydularla saran bu fikrin yeni olmadığını, 1980'lerin sonunda ortaya atılan Motorola Iridium projesinin bir örneği olduğunu belirtti.

## 4. Trafik Şekillendirme

### 4.1 Ortalama hız ve burst

Slayt (ekrandan, 00:55:00): "Traffic shaping regulates the average rate and burstiness of data entering the network. Lets us make guarantees." Yanındaki şekilde host'tan çıkan paketler, "Shape traffic here" diye işaretlenmiş bir çizgiden geçtikten sonra ağa (Network) girer: çizginin üstünde paketler düzensiz aralıklarla gelir, altında düzenli çıkar.

Trafik şekillendirmenin iki önemli noktası vardır; bunlar hem ilişkili hem farklıdır:

1. **Ortalama hız (average rate)** ayarlanır.
2. **Burstiness**, yani hızdaki anlık artışlar düzenlenir. Yalnız artış dikkate alınır, çünkü azalma zaten işimize gelir.

CBR'de (telefon) hız değişmez. VBR'de ise sahne simsiyahken kodlanacak neredeyse hiçbir şey yoktur; JPEG ve MPEG sıkıştırması da yapıldığı için giden bilgi neredeyse sıfırdır. Sonra güneş doğup bütün sahneyi aydınlattığında sıfır olan değerler 4K çözünürlükte, 10-12 bitlik değerlere yayılır ve anlık olarak çok daha büyük bir bant genişliği gerekir: bir burst oluşur.

### 4.2 Burst neden istenmez?

İkinci hoca bunu ağ cihazlarının tamponlarıyla açıkladı. Her ağ cihazının bir tampon (buffer) alanı vardır; cihaz bir hattan aldığı bilgiyi başka bir hatta aktarır. Bir anahtar (switch) örneğin 48 alt bağlantıdan (downlink) aldığını bir üst bağlantıya (uplink) aktarır; bir router üç-beş arayüz arasında paket aktarır. Cihaz hat hızında çalışsa bile hatların hızları farklı olabilir ve aynı anda birden fazla arayüzden yoğun trafik gelebilir. Bunların hepsi tamponun dolmasına ve sonunda paket düşürülmesine (drop) yol açar. Bu yüzden ani gelen burst'ü zamana yaymak, trafiği sanki sabit hızlıymış gibi şekillendirmek gerekir.

### 4.3 Garanti

> **Hocanın vurgusu:** Trafik şekillendirme ortalama hızı ve anlık artışı yalnızca düzenlemekle kalmamalı, bunu garantili biçimde yapmalıdır.

Kullanıcı servis sağlayıcıyla el sıkışıp "CBR değerim şu kadar, VBR'de burst değerim şu kadar" der ve kendine uygun bir tarife seçer. Sonra daha yüksek bir hızla ya da daha büyük burst'lerle trafik üretip ucuza kurtulmaya çalışamamalıdır. Bu, servis sağlayıcının finansal kaygıları için gereklidir. Ayrıca servis sağlayıcı bunu sağlayamazsa, aynı ortamda böyle davranan kullanıcılar varken herkes gecikmeden, kayıptan ve jitter'dan rahatsız olur ve topluca bir sorun yaşanır. Slayttaki şekilde de çizginin üstünde paketler ne hızda gelirse gelsin, altında belirlenen kurala göre çıkar.

## 5. Leaky Bucket ve Token Bucket

### 5.1 Slayttaki iki kova

Slayt (ekrandan, 01:00:00): "Token/Leaky bucket limits both the average rate (R) and short-term burst (B) of traffic. For token, bucket size is B, water enters at rate R and is removed to send; opposite for leaky."

Şekilde iki kova vardır:

- **Leaky bucket (solda):** Gönderilecek su (veri) kovaya konur ("Put in water to send"), kova yüksekliği $B$'dir, alttaki delikten su $R$ hızıyla akar. Altyazı: "need not full to send", yani göndermek için kovanın dolu olmaması gerekir.
- **Token bucket (sağda):** Musluktan kovaya $R$ hızıyla su (token) dolar, kova yüksekliği $B$'dir; göndermek için kovadan su ya da token alınır ("Take out water/tokens to send"). Altyazı: "need some water to send", yani göndermek için kovada biraz su olması gerekir.

Hoca, slayt başlığında "Token/Leaky" sırasıyla yazılmasına rağmen şekilde soldakinin leaky, sağdakinin token bucket olduğuna dikkat çekti.

### 5.2 Leaky bucket

Bucket kova, leaky ise delik, su kaçıran demektir. Kovanın altındaki deliğin büyüklüğü akan su miktarını belirler; kovanın içinde ne kadar su olursa olsun çıkış hızı değişmez. Toplu iğne başı kadar bir delikten su ince bir iplik gibi akar; delik büyütülürse daha geniş akar. Ama kovadaki su bitene kadar aşağıdaki akışın hızı hiç değişmez.

Hoca uç bir senaryoyu, sınavlardaki havuz problemlerine benzeterek anlattı: kovaya bir musluktan sürekli su verilsin ve musluk kapatılmasın. Bir noktada kova taşar. Kova taşsa bile, deliğin çapı değişmediği için aşağıdan çıkış aynı hızda devam eder. Kovanın taşması, yani yeni gelen suyun kovada duramaması, paketlerin düşürülmesi ve işlenememesi anlamına gelir: router'ın ya da host'un ağ arayüzüne bağlı tamponların dolması.

Her host'un, her router'ın, her ağ arayüzünün bir tamponu vardır; yöntemi ortaya atanlar bunu bir kova olarak canlandırmıştır. Deliğin çapı, yani tampondan dışarı bilgi çıkarma hızı hep sabittir. Bu yüzden leaky bucket **constant bit rate** trafiği için uygulanan bir yöntemdir.

### 5.3 Token bucket

Token bucket'tan dışarı bir şey çıkarabilmek için elinizde kredi (token) olması gerekir. Kredi varsa alttaki delik açıktır ve akıtır. İkinci hoca bunu çay ocaklarındaki pul (fiş) sistemine benzetti: önceden pul alırsınız, pul gösterdikçe çay gelir; pul bitince yeni çay için, yani yeni paket çıkarmak için yeni pul almanız gerekir.

Çalışma biçimi şöyledir:

- Belirli bir token üretim süresinde (token generation time) bir token üretilip kenara konur.
- Trafik gelmezse token'lar birikir. Örneğin 10 tur boyunca hiç trafik gelmezse kenarda 10 token birikir.
- O anda gelen trafik 10 token'ın izin verdiği miktara eşit ya da ondan azsa hiç beklemeden, arka arkaya çıkar. Bu anlık bir burst'tür.
- Burst en fazla biriken token'lar kadar sürer. Token'lar bitince trafik bir sonraki token'ı beklemek zorundadır ve çıkış sabit hıza (CBR'ye) döner.

Bu yöntem bir emniyet valfi gibidir: kontrolsüz gelen trafiğin olduğu gibi çıkış hattına basılmasına sınırlı ölçüde izin verir. Bu hiç durmadan yapılsaydı önceki derste görüldüğü gibi tıkanıklığa yol açardı. Bu yüzden burst'e en fazla biriken token bitene kadar izin verilir, sonra leaky bucket'taki gibi belirli bir hızla devam edilir. Leaky bucket katı kurallıdır, kendini uyarlamaz; token bucket kenardaki token miktarına bağlı olarak uyarlanır. Bu yüzden token bucket **variable bit rate** trafiğe uygundur.

> **Hocanın vurgusu:** Biriken token miktarı da sınırlanmalıdır: en fazla tampon boyutu kadar. Aksi hâlde dışarı çıkan trafik bir sonraki router'a gereksiz yük bindirir; onun tamponu biter, paket düşürmek zorunda kalır ve tıkanıklık başlar.

### 5.4 Kova boyutunun etkisi

Slayt (ekrandan, 01:05:00) aynı host trafiğinin farklı kova boyutlarıyla nasıl şekillendiğini gösterir. Sol sütunda hız (Rate, Mbps) grafikleri, sağ sütunda kovadaki token miktarı (Bucket, KB) grafikleri vardır; yatay eksen 0-1000 ms zamandır.

| Durum | Parametreler | Çıkış hızı (sol grafik) | Kova seviyesi (sağ grafik) |
|---|---|---|---|
| (a)/(d) Host trafiği | $R = 200$ Mbps, $B = 16000$ KB | 125 MB/s hızla 125 ms, sonra 25 MB/s hızla 250 ms | 16000 KB'den düşer, sonra yeniden dolar |
| (b)/(e) Şekillendirilmiş | $R = 200$ Mbps, $B = 9600$ KB | Kısa bir burst, sonra 25 MB/s (şekil notu: "With R=25 MB/s, B=9600 KB") | 9600 KB'den sıfıra iner: "Bucket empties, traffic delayed" |
| (c)/(f) Şekillendirilmiş | $R = 200$ Mbps, $B = 0$ KB | Sürekli 25 MB/s ("With R=25 MB/s, B=0") | "Bucket always empty" |

Slaytın sonucu: "Smaller bucket size delays traffic and reduces burstiness" (küçük kova trafiği geciktirir ve burst'ü azaltır). Slaytın konuşmacı notuna göre $R=200$ Mbps, $B=16000$ KB, bu host trafiğini değiştirmeden geçirebilen en küçük token bucket'tır: $R$ dönem boyunca ortalama hızdır, $B$ ise kovanın bir noktada ancak sıfıra indiği en küçük değerdir (ekrandan, 01:05:00).

Birimler arasındaki ilişki (ara adım eklendi): $200 \text{ Mbps} = 200/8 = 25$ MB/s ve $125 \text{ MB/s} = 125 \times 8 = 1000$ Mbps. Bu yüzden grafikte hız ekseni 1000'e kadar çıkar.

Hocanın anlatımı: $R$ değişmez. $B$ büyükken trafik kısa bir süre çok yüksek hızla dışarı çıkabilir. $B=9600$ KB olunca bu süre kısalır; token'lar biter ve yeni token oluşmasını beklemek gerekir. $B=0$ yapılırsa token bucket **leaky bucket gibi çalışır**: geldikçe sabit hızda çıkarır.

> **Ders sonrası not:** Hoca burst'ü "16.000 KB olursa 125 ms için 125 Mbps" ve "sadece 125.000 saniye için" diye okudu. Slayttaki değer 125 MB/s (yani 1000 Mbps) hızla 125 ms'dir.

> **Ek bilgi (derste anlatılmadı):** Kova dolu başlar ve burst sırasında hem token harcanıp hem $R$ hızıyla yeni token gelirse, kovanın net boşalma hızı burst hızı ile $R$ arasındaki farktır. $B=9600$ KB ve 125 MB/s burst için bu süre büyük olasılıkla $9.6 / (125 - 25) = 0.096$ s, yani yaklaşık 96 ms olur. Hocalar formüllerin kitapta olduğunu, slaytta yer almadığını söyledi.

> **Hocanın vurgusu:** Slaytlar kitabın sıkıştırılmış hâlidir; bir slayt kitapta 10-15 sayfaya karşılık gelebilir. Leaky bucket ve token bucket formüllerinin bulunduğu kısım kitaptan ayrıca okunmalıdır.

## 6. Paket Zamanlama: Round Robin ve WFQ

### 6.1 FIFO'nun sorunu

İkinci hoca konuyu işlemci zamanlamasıyla bağladı. Router'lar çoğu zaman birden fazla arayüzden gelen bilgiyi başka bir arayüzden çıkarır; farklı giriş kuyrukları (input queue) ve farklı akışlar vardır. Akışlardan biri açgözlü (greedy), agresif biçimde sürekli veri basıyorsa, standart ilk giren ilk çıkar (FIFO) uygulandığında kuyruğa çok daha fazla paket sokar ve diğer trafikleri ezer. Amaç bunu daha adil (fair) hâle getirmektir.

### 6.2 Round robin

Slayt (ekrandan, 01:10:00): "Packet scheduling divides router/link resources among traffic flows with alternatives to FIFO (First In First Out)". Şekilde üç giriş kuyruğu vardır:

```text
Kuyruk 1: [1][1][1]   (biri dar, ikisi geniş paket)
Kuyruk 2: [2][2]
Kuyruk 3: [3][3][3]
        --> Round-robin service -->
Çıkış hattı: 3 2 1 3 2 1  --> (sağdan sola sırayla 1, 2, 3, 1, 2, 3 alınır)
```

Şeklin altyazısı "Example of round-robin queuing"dir. Kutuların genişliği paket boyunu gösterir.

Genel yöntemin adı işletim sistemlerinden bilinen **round robin**'dir: kuyruklardan sırayla birer paket alınır. Hoca şekil üzerinden şunu gösterdi: ilk turda 1. kuyruktan büyük, 2.'den küçük, 3.'ten büyük bir paket alınır; ikinci turda 1.'den küçük, 2.'den büyük bir paket alınır. İki turun sonunda 1. ve 2. kuyruktan çıkan toplam uzunluk eşit olur, ama 3. kuyruğun ikinci paketi de büyük olduğu için 3. kuyruktan daha fazla bit çıkmış olur.

Bant genişliği bit/s cinsinden ifade edildiği için paket sayısı değil bit miktarı önemlidir. Agresif ve büyük paket gönderen bir uygulama varsa klasik round robin'de o kuyruk birim zamanda diğerlerinden daha fazla bit çıkarır; dengesiz bir çıkış oluşma olasılığı yüksektir.

En temel çözüm bütün paketlerin aynı boyda olmasıdır, ama bu her uygulama için sağlanamayabilir. Bir topoloji için en büyük paket boyu belirlenip her noktada uygulanırsa son paket dışındaki paketlerin neredeyse hepsi aynı boyda olur. Paket boylarına IP konusunda ayrıntılı dönülecektir.

### 6.3 Weighted Fair Queueing (WFQ)

Slayt (ekrandan, 01:15:00): "Fair Queueing approximates bit-level fairness with different packet sizes; weights change target levels. Result is WFQ (Weighted Fair Queueing)."

Fair, hakkaniyetli, karşılıklı hakların gözetildiği, eşit davranılan demektir. Kuyruklama yapılır, ama kuyruklara ağırlık (weight) verilir. Hoca bunu işletim sistemlerindeki çok seviyeli kuyruklara (multilevel queue, multilevel feedback queue) benzetti: orada her kuyruğa birbirinin katı olan zaman dilimleri (time quantum) verilirdi; bir kuyruktan sekiz iş yapılınca diğerinden bir iş yapılır ve bir turun sonunda hepsine eşdeğer süre verilmiş olurdu.

Slayttaki pembe not: "Packets may be sent out of arrival order" (paketler geliş sırasından farklı sırada gönderilebilir). Ağ katmanı paketlerin sırasını bozma hakkına sahiptir, sıralama varış noktasında yapılır; bu özellikle datagram ağlarında böyledir. Bu hak, trafiği düzenlemek için lehte kullanılabilir: birinci kuyruktan belirli uzunlukta bir paket çekildiyse, ikinci kuyruktan ona en yakın uzunluktaki paket, en başta değil ikinci ya da üçüncü sırada olsa bile, gönderilebilir. Böylece birim zamanda her kuyruktan aynı miktarda bit gönderilir. Bir kuyrukta bekleyen paketlerin aynı uygulamadan arka arkaya geldiğinin garantisi de yoktur; farklı host'lardan gelmiş olabilirler. Bu yüzden sırayı bozmak büyük bir karmaşıklık yaratmaz.

Bir başka yaklaşım, paketin gelişi ile çıkışı arasındaki bekleme süresini paket uzunluğuna göre normalize ederek ortalama bekleme sürelerini eşitlemektir. Hepsinde amaç aynıdır: farklı kuyruklardan çekilen paketlerin, zamana yayıldığında uzunluk ya da bekleme süresi cinsinden ortalama olarak eşdeğer olması.

### 6.4 Slayttaki WFQ örneği

Slayttaki şekilde (ekrandan, 01:15:00) üç giriş kuyruğu vardır: 1. kuyrukta A ve F, 2. kuyrukta B, D ve H, 3. kuyrukta C, E ve G. 3. kuyruğun ağırlığı 2'dir ("Weight is 2"). H geç gelmiştir ("Arrives late"); F, D'den sonra gelmesine rağmen önce gider ("Arrives after D but goes first").

Bitiş sanal zamanı formülü:

$$F_i = \max(A_i, F_{i-1}) + \frac{L_i}{W}$$

Burada $A_i$ paketin varış zamanı, $F_{i-1}$ aynı kuyruktaki önceki paketin bitiş zamanı, $L_i$ paket uzunluğu, $W$ kuyruğun ağırlığıdır. Slayttaki konuşmacı notuna göre sanal zaman turlarla ölçülür; bir turda ağırlığı 1 olan kuyruk 1 bit, ağırlığı $W$ olan kuyruk $W$ bit gönderir. Bitiş sanal zamanları gönderim sırasını belirler ("Finish virtual times determine transmission order").

| Paket | Kuyruk (ağırlık) | Varış zamanı | Uzunluk | Bitiş zamanı | Çıkış sırası |
|---|---|---|---|---|---|
| A | 1 (1) | 0 | 8 | 8 | 1 |
| B | 2 (1) | 5 | 6 | 11 | 3 |
| C | 3 (2) | 5 | 10 | 10 | 2 |
| D | 2 (1) | 8 | 9 | 20 | 7 |
| E | 3 (2) | 8 | 8 | 14 | 4 |
| F | 1 (1) | 10 | 6 | 16 | 5 |
| G | 3 (2) | 11 | 10 | 19 | 6 |
| H | 2 (1) | 20 | 8 | 28 | 8 |

Tablodaki değerler slayttan alınmıştır; kuyruk sütunu şekilden okunmuştur. Derste tablo satır satır hesaplanmadı. Formülle hesap şöyledir (ara adım eklendi):

- A: $\max(0, 0) + 8/1 = 8$
- C: $\max(5, 0) + 10/2 = 10$
- B: $\max(5, 0) + 6/1 = 11$
- E: $\max(8, 10) + 8/2 = 14$
- F: $\max(10, 8) + 6/1 = 16$
- G: $\max(11, 14) + 10/2 = 19$
- D: $\max(8, 11) + 9/1 = 20$
- H: $\max(20, 20) + 8/1 = 28$

Bitiş zamanlarına göre sıralama A, C, B, E, F, G, D, H olur; bu, slayttaki çıkış sırasıyla aynıdır.

## 7. Kabul Kontrolü ve Akış Tanımı

### 7.1 Akışın parametrelerle tanımlanması

İkinci hoca, bir noktadan diğerine akan trafiğe akış (flow) dendiğini ve bu akışın bir şekilde tanımlanması gerektiğini anlattı. Akış cihazlarda işlemci yükü, tampon kullanımı ve bant genişliği kullanımı yaratır, ama "bu trafik şu router'da şu kadar işlemci yükü yaratır" gibi bir ifade kurulamaz. Bunun yerine, ağın akışın kendisine uygun olup olmadığına karar verebileceği tanımlayıcı parametreler gerekir. Bunlar şimdiye kadar konuşulanlardan çıkar: token bucket'ın hızı ve kova boyutu, en yüksek veri hızı, en küçük ve en büyük paket boyu.

Slayt (ekrandan, 01:20:00): "Admission control takes a traffic flow specification and decides whether the network can carry it. Sets up packet scheduling to meet QoS."

| Parametre | Birim |
|---|---|
| Token bucket rate | Bytes/sec |
| Token bucket size | Bytes |
| Peak data rate | Bytes/sec |
| Minimum packet size | Bytes |
| Maximum packet size | Bytes |

Tablonun adı "Example flow specification"dır.

### 7.2 Router'ın kararı

Bu karara göre, bir sanal devre (virtual circuit) kurulacaksa yol bu parametreleri karşılayabilen router'lar üzerinden seçilir ve yol boyunca seçilen router'lar trafiği bu parametrelere göre taşır. Router'lar kendi kapasitelerini bu parametreler cinsinden bildikleri için yeni bir trafiği kabul edip edemeyeceklerine kolayca karar verebilir: token bucket rate ve size, peak data rate, minimum ve maximum packet size cinsinden tampon ve işlemci kaynakları yetiyorsa kabul eder, yetmiyorsa isteği geri çevirir.

İkinci hoca, router'ın isteği tamamen reddetmek yerine bir alternatif sunabileceğini de ekledi, örneğin farklı bir hız önermek. Hoca bunun bir el sıkışma (handshake) olabileceğini kabul etti: router "sen bunu istiyorsun, ben şunu karşılayabilirim" diyebilir.

Hangisi olursa olsun, yönlendirme (routing) bu çalışma prensibine göre yapılır: sanal devre, kabul kontrolü parametreleri ilk giriş noktasından son çıkış noktasına kadar her router'a iletilip "uygun mu?" sorusunun cevabı alınarak adım adım kurulur. Kabul kontrolü uygulanan yapılarda bu böyle yapılır.

### 7.3 Akış (flow) kavramı

> **Hocanın vurgusu:** Bunun adı **flow specification**'dır (akış tanımı); aklınızda tutun.

Akış, iki uygulama arasında topoloji tarafından paket paket aktarılan, gönderen ve alan uygulama açısından aynı sırada olan, birbirini izleyen paketlerdir. Topolojide sanal devre ya da datagram kullanılmasına bağlı olarak paketler gerçekten sırayla da ilerleyebilir, sırasız da ilerleyebilir; yine de buna akış denir. TCP/IP'ye geçildiğinde bir akışın hangi ölçütlerle tanımlandığı ayrıntılı görülecektir: kaynak adresi, hedef adresi, kaynak portu, hedef portu ve protokol.

### 7.4 Kabul kontrolünün işleyişi

Bir sonraki slaytta (karesi yok) solda bir trafik kaynağı vardır. Kaynak router'a girerken kabul parametrelerini (token, tampon, kova ile ilgili parametreler ve gecikme gereksinimleri) belirtir. Bu trafik router'da bir kuyruğa eşlenir (map edilir); kuyruklar daha önce görülen ağırlıklı adil kuyruklama ve round robin mantığıyla boşaltılır. Router "bu trafiğin özelliği buysa bende bu tür trafik için şu kuyruk var" der ve gelen trafiği o kuyruktan çıkarır.

Slayttaki "Holds for all traffic patterns, all topologies" ifadesini hoca şöyle açıkladı: bunun topolojinin tamamında uygulanması gerekir. Tek bir router'ın bunu yapması, sonrasında da böyle devam edeceği anlamına gelmez; topolojideki router'ların bunu ortak uygulaması gerekir.

<!-- BELİRSİZ: Admission Control (2) slaytının karesi yok; slayttaki şeklin ayrıntıları yalnız altyazıdaki anlatımdan aktarıldı. -->

## 8. Bütünleşik Servisler (Integrated Services) ve RSVP

### 8.1 Temel fikir

Slayt (ekrandan, 01:25:00):

- Design with QoS for each flow; handles multicast traffic.
- Admission with RSVP (Resource reSerVation Protocol):
  - Receiver sends a request back to the sender (alıcı göndericiye doğru istek yollar).
  - Each router along the way reserves resources (yol üzerindeki her router kaynak ayırır).
  - Routers merge multiple requests for same flow (router'lar aynı akış için gelen istekleri birleştirir).
  - Entire path is set up, or reservation not made (ya bütün yol kurulur ya da rezervasyon yapılmaz).

Her akış için QoS parametreleri verilebilir. Ayrıca çoklu yayın (multicast) trafiği diğer trafiklerle bir arada taşınabilir. Multicast'te bir kaynak aynı bilgiyi topolojinin tamamına değil bir gruba gönderir ve grup üyeleri bilgiyi neredeyse eş zamanlı alır; bu özellikle video ve ses yayınları için önemlidir. Bu trafiğin mevcut yapıya entegre edilmesi (integrated services adı buradan gelir) için kabul kontrolü gerekir; bunu yapan protokol RSVP'dir.

### 8.2 RSVP örneği

İkinci hoca bir sonraki slayttaki şekil üzerinden anlattı (karesi yok). Şekilde üstte 1 ve 2 numaralı kaynaklar (canlı video yayını yapan göndericiler), altta 3, 4 ve 5 numaralı alıcılar (yayını izlemek isteyenler) ve aralarında harflerle adlandırılmış router'lar vardır.

- 3 numaralı alıcı 1 numaralı yayını izlemek istediğinde 3'ten 1'e doğru bir istek gider; alıcı bir bakıma yayına abone olur. Bu istek gereken bant genişliği ve diğer parametrelerle J, H, E ve A üzerinden bir rezervasyon oluşturur.
- Aynı alıcı 2 numaralı yayını da izlemek istediğinde J, H, E ve C üzerinden ikinci bir yol oluşur.
- 5 numaralı alıcı 1 numaralı yayını izlemek istediğinde, 3 numaralı alıcı için H'ye kadar zaten rezerve edilmiş bir kaynak vardır. 5'in isteği bu kaynağın içine entegre edilir; yeni bir akış başlatılmaz. Akış H'ye kadar ortak gelir, oradan dallanır.

İkinci hoca kaynak ihtiyacının alıcıya göre farklı olabileceğini örnekledi: 3 numaralı alıcı yayını 4K çözünürlükte, 5 numaralı alıcı 640x480 gibi daha düşük bir çözünürlükte izliyor olabilir. 3'ün ayırdığı büyük bant genişliği 5'in ihtiyacını da karşılıyorsa 5 mevcut rezervasyona dahil edilir.

> **Hocanın vurgusu:** Bu yapıda işi başlatan alıcılardır. Ağda bir tarafın istemci, diğer tarafın sunucu olması gerekir. Bu yaklaşım daha çok video on demand ve sayısal yayıncılık için kullanılır.

<!-- BELİRSİZ: RSVP şeklinin (Integrated Services (2)) karesi yok. Altyazıda 5 numaralı alıcının dalının "H'dan L'ye, L'den 5'e" gittiği söyleniyor, bir yerde de "H ve E arasında, A ile E arasında" ortak rezervasyondan söz ediliyor; düğüm adları ve dallanma noktası kareden doğrulanamadı. -->

## 9. Ayrımlaştırılmış Servisler (Differentiated Services)

### 9.1 Temel fikir

Slayt (ekrandan, 01:30:00): "Design with classes of QoS; customers buy what they want. Expedited class is sent in preference to regular class. Less expedited traffic but better quality for applications."

Şekilde iki boru vardır: üstteki boruda az sayıda hızlandırılmış paket (expedited packets) rahatça ilerler, alttaki boruda çok sayıda normal paket (regular packets) sıkışık biçimde ilerler.

İkinci hocanın anlatımıyla amaç farklı trafik sınıfları oluşturmak ve her sınıfa nasıl davranılacağını belirlemektir. En basit hâliyle trafik "sıradan" ve "önemli" (aciliyeti yüksek) diye ikiye ayrılır. Sıradan trafik için bir kanal vardır ve bütün normal paketler oraya konur. Ne zaman geleceği bilinmeyen özel bir paket grubu için ise kaynak önceden ayrılıp tutulur; bu paketler gelince o kaynak üzerinden gönderilir. Böylece özel paketler alttaki karmaşaya girmez, üstten devam eder.

İkinci hocanın günlük hayattan örnekleri:

- Kargo şirketi paket gönderirken "normal mi, ertesi gün teslim mi?" diye sorar.
- Eğlence parklarında herkes biletle normal kuyruğa girer; ama birkaç dolar fazla ödeyenler için doğrudan geçilen ayrı, hızlandırılmış (expedited) bir kuyruk vardır.

### 9.2 DiffServ'ün uygulanması

Slayt (ekrandan, 01:35:00): "Implementation of DiffServ: Customers mark desired class on packet. ISP shapes traffic to ensure markings are paid for. Routers use WFQ to give different service levels."

Şekildeki akış şöyledir:

```text
Packet source --> Classifier --(dört öncelik sınıfı)--> Policer --(on iki öncelik/düşürme sınıfı)-->
    DiffServ işaretli paket --> Router [Gold | Silver | Bronze | ... ] --> çıkış
                                       (ağırlıklı adil kuyruklar, WFQ)
```

- **Sınıflandırıcı (classifier):** paketleri dört öncelik sınıfına (four priority classes) ayırır.
- **Denetleyici (policer):** on iki öncelik/düşürme sınıfı (twelve priority/drop classes) oluşturur; sıkışma anında hangi sınıftan nasıl paket düşürüleceğine dair ayrı düşürme sınıfları vardır.
- **Router:** DiffServ işareti taşıyan paketleri Gold, Silver, Bronze ve dördüncü bir sınıf için ağırlıklı adil kuyruklara (weighted fair queues) koyar. Hoca dördüncü sınıfa şaka yollu "tin" (teneke) dedi.

İkinci hoca bu yapının, ISP'nin kullanıcı trafiğini sınıflandırıp bir tıkanıklık ya da sorun anında hangi trafiği düşüreceğini, hangisine öncelik vereceğini belirlemesine çok uygun olduğunu söyledi. Hoca da bugün neredeyse bütün ISP'lerin bu mantıkla çalıştığını belirtti.

Hocaların verdiği örnekler:

- Bir operatörün IPTV hizmeti ayrı bir kutuyla gelir. Fiber bağlantıda modem yapılandırmasında, kutunun bağlandığı port için "IPTV kutusu bağlantısı" diye bir ayar yapılır. Bu porttan çıkan trafik etiketlenir, eve gelen trafik de etiketine göre o porta gönderilir. Hoca bunun DiffServ'ün statik olarak yapılan farklı bir uygulaması olduğunu söyledi.
- Tabletlerde kullanılan veri hatlarının trafiği de çıkışta benzer biçimde etiketlenir ve router'lardan geçerken bu etikete göre işlem görür.

Gold, Silver, Bronze gibi sınıflar da ağırlıklı adil kuyruklamanın farklı bir uygulamasıdır.

> **Hocanın vurgusu:** Gold, Silver, Bronze adlandırması kitabın yaklaşımıdır; gerçek uygulamaların bu adlarla sınırlı olduğu düşünülmemelidir.

## 10. Örnek Sorular

**1. (derste sözlü, 00:14:32)** İşletim sistemlerinde paylaşılan kaynakları paylaştırmanın en iyi yollarından biri neydi? Bunun ağdaki karşılığı nedir?

> **Cevap (derste verildi):** İşlemci zamanının planlanması (CPU scheduling). Ağda paylaşılan kaynak paketlerin bir noktadan diğerine aktarılmasıdır; bu yüzden paketler üzerinden bir zamanlama (packet scheduling) yapılır.

**2. (derste sözlü, 00:37:34)** Videoda sahneden sahneye aydınlık, renk ve kontrastın değişmesi neyi değiştirir?

> **Cevap (derste verildi):** Aynı noktanın kaç bitle ifade edileceğini. Bu yüzden videonun anlık bit hızı değişkendir (VBR).

**3. (ekrandan, 00:35:00)** Telefon, videokonferans, film izleme (streaming) ve dosya aktarımı hangi ağ servis kategorisine girer?

> **Cevap (derste verildi):** Telefon: constant bit rate (CBR). Videokonferans: real-time variable bit rate. Film izleme: non-real-time variable bit rate. Dosya aktarımı: available bit rate (ABR).

**4. (derste sözlü, 00:58:32)** Leaky bucket'ta kovanın taşması, yani yeni gelen suyun kovada duramaması ne anlama gelir?

> **Cevap (derste verildi):** Paketlerin düşürülmesi (drop), işlenememesi; router'ın ya da host'un ağ arayüzüne bağlı tamponların dolması.

**5. (derste sözlü, 00:59:36)** Leaky bucket hangi tür trafik için uygun bir yöntemdir? Token bucket hangisi için?

> **Cevap (derste verildi):** Leaky bucket çıkış hızı hiç değişmediği için constant bit rate (CBR) trafiği için uygundur. Token bucket, biriken token'lar kadar burst'e izin verdiği için variable bit rate (VBR) trafiğe uygundur.

**6. (derste sözlü, 01:02:17)** Token bucket'ta 10 tur boyunca trafik gelmediği için kenarda 10 token birikmiştir. Ardından gelen burst en fazla ne kadar sürebilir, sonra ne olur?

> **Cevap (derste verildi):** Burst en fazla biriken 10 token kadar sürer. Token'lar bitince trafik yeni token üretilmesini beklemek zorundadır ve çıkış sabit hıza (CBR'ye) döner.

**7. (derste sözlü, 01:05:59; ekrandan, 01:05:00)** Token bucket boyutu $B=0$ yapılırsa token bucket nasıl çalışır?

> **Cevap (derste verildi):** Leaky bucket gibi çalışır: paketler geldikçe sabit $R$ hızında çıkar, kova hep boştur. Slayttaki genel sonuç: küçük kova trafiği geciktirir ve burst'ü azaltır.

**8. (derste sözlü, 01:10:45)** Paket boyları farklı olduğunda klasik round robin'in yarattığı dengesizliğin en temel çözümü ne olabilir?

> **Cevap (derste verildi):** Bütün paketlerin aynı boyda olması. Bu her uygulama için sağlanamayabilir; bir topoloji için en büyük paket boyu belirlenip her noktada uygulanırsa son paket dışındaki paketler neredeyse aynı boyda olur. Diğer çözüm ağırlıklı adil kuyruklamadır (WFQ).

**9. (ekrandan, 01:15:00)** WFQ örneğinde paketlerin bitiş sanal zamanlarını $F_i = \max(A_i, F_{i-1}) + L_i/W$ ile hesaplayıp çıkış sırasını bulun (3. kuyruğun ağırlığı 2, diğerlerinin 1).

> **Çözüm (derste verilmedi, slayttaki tabloyla karşılaştırıldı):** Bölüm 6.4'teki hesapla bitiş zamanları A=8, C=10, B=11, E=14, F=16, G=19, D=20, H=28 olur; çıkış sırası A, C, B, E, F, G, D, H'dir. Bu, slayttaki "Output order" sütunuyla aynıdır.

**10. (derste sözlü, 01:20:01)** Router, akış tanımındaki parametreleri karşılayamayacak durumdaysa isteği ne yapmalıdır?

> **Cevap (derste verildi):** Geri çevirmelidir. İkinci hocanın eklediği gibi, tamamen reddetmek yerine farklı bir hız gibi bir alternatif de önerebilir.

## Dersin Toparlaması

Bu derste ağ katmanında servis kalitesi bütün başlıklarıyla işlendi. Önce uygulamaların bant genişliği, gecikme, jitter ve kayıp açısından farklı gereksinimleri tablo üzerinden incelendi; tablodaki düzeylerin ölçütün değerini değil kaliteye etkisini gösterdiği vurgulandı. Ardından ATM kökenli servis kategorileri (CBR, RT-VBR, NRT-VBR, ABR) telefon, videokonferans, film izleme ve dosya aktarımı örnekleriyle açıklandı. Trafik şekillendirmenin ortalama hızı ve burst'ü garantili biçimde düzenlemesi gerektiği, bunun leaky bucket (sabit çıkış) ve token bucket (biriken token kadar burst) ile nasıl yapıldığı ve kova boyutunun trafiğe etkisi gösterildi.

Paket zamanlamada round robin'in farklı paket boylarında adil olmadığı, WFQ'nun bitiş sanal zamanlarıyla bunu düzelttiği anlatıldı. Kabul kontrolünde akış tanımı (flow specification) parametreleri ve router'ların bu parametrelere göre kabul ya da ret kararı vermesi işlendi. Son olarak akış başına QoS sağlayan bütünleşik servisler (RSVP ile) ve sınıf başına QoS sağlayan ayrımlaştırılmış servisler karşılaştırıldı. Sonraki derslerde ağlar arası bağlantıya (internetworking) ve IP'ye geçilecek; akışın beş öğeyle tanımlanması ve paket boyları orada ayrıntılı görülecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
