# Ders 4 Çalışma Özeti: Ağ Katmanında Servis Kalitesi (Quality of Service)

## Genel Konular

- Servis kalitesine (Quality of Service, QoS) giriş
  - QoS, ağ üzerinden akan trafiğin kalitesini kontrol etmeye yarayan mekanizmaların bütünüdür. Bütün uygulamaların ihtiyaçları aynı olsaydı QoS'tan söz etmek anlamlı olmazdı; uygulamalar ihtiyaçlarına göre kategorilere ayrılır ve her kategoriye kalite ölçütleri uygulanır.
  - Bu başlık altında işlenen konular (ekrandan, 00:05:00): uygulama gereksinimleri, trafik şekillendirme (traffic shaping), paket zamanlama (packet scheduling), kabul kontrolü (admission control), bütünleşik servisler (integrated services) ve ayrımlaştırılmış servisler (differentiated services).
  - Trafik şekillendirme kaynakta (host tarafında) yapılınca traffic shaping adını alır. Servis sağlayıcı (ISP) tarafında, topolojinin bütününde yapıldığında traffic policing (trafik denetimi) olur.
  - Paket zamanlama, işletim sistemlerindeki işlemci zamanlamasının (CPU scheduling) ağdaki karşılığıdır: paylaşılan kaynak burada paketlerin bir noktadan diğerine aktarılmasıdır.
  - Kabul kontrolü, tıkanıklık kontrolünde de görülen el sıkışmadır: uygulama ihtiyaçlarını (bant genişliği, hız, gecikme) bildirir, ağ bunları karşılayıp karşılayamayacağına karar verir.
- Uygulama gereksinimleri (ekrandan, 00:25:00)
  - Dört ölçüt: bant genişliği (bandwidth), gecikme (delay), jitter (gecikmedeki anlık değişim, yani gecikme dağılımının yayvanlığı) ve kayıp (loss).
  - Tablodaki Low/Medium/High, ölçütün değerinin değil, o ölçütün uygulamanın kalitesine etkisinin (ihtiyacın ne kadar zorlayıcı olduğunun) düzeyidir.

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

  - E-posta asenkrondur: birkaç dakika gecikmesi önemli değildir, bant genişliği ihtiyacı düşüktür; asıl sorun verinin kaybolmasıdır.
  - Ses uygulamalarında (telefon, sesli konferans) kaliteyi belirleyen gecikme ve jitter'dır; bant genişliği ihtiyacı düşüktür.
  - Dosya paylaşımında baskın ölçüt bant genişliğidir.
  - Video on demand ile videokonferans arasındaki fark gecikmedir: kayıtlı video istemcide önceden tamponlanabildiği için gecikmenin etkisi düşüktür, videokonferans gerçek zamanlıdır.
- Ağ servis kategorileri (ekrandan, 00:35:00; ATM ağlarından örnek)
  - Constant bit rate (CBR): telefon.
  - Real-time variable bit rate (RT-VBR): videokonferans.
  - Non-real-time variable bit rate (NRT-VBR): film izleme (streaming).
  - Available bit rate (ABR): dosya aktarımı. Öncelik sırası CBR, RT-VBR, NRT-VBR'dır; geriye kalan kapasite ABR'ye verilir.
  - ATM (Asynchronous Transfer Mode) 53 baytlık hücrelerle çalışan bir ağdır; küçük birim QoS'u daha hassas uygulamaya imkân verir. ATM bugün ADSL içinde adaptasyon katmanı (AAL5) olarak yaşamaktadır.
- Trafik şekillendirme (ekrandan, 00:55:00)
  - Ağa giren verinin ortalama hızını (average rate) ve anlık artışlarını (burstiness) düzenler; bunu garantili biçimde yapması gerekir.
  - Burst istenmez çünkü her ağ cihazının sınırlı bir tamponu vardır; ani yoğun trafik tamponu doldurur ve paket düşürülür.
- Leaky bucket ve token bucket (ekrandan, 01:00:00)
  - İki parametre: ortalama hız $R$ ve kova boyutu $B$.
  - Leaky bucket (delik kova): kovanın altındaki deliğin çapı, yani tampondan çıkış hızı sabittir. Kova taşarsa gelen paketler düşürülür. CBR trafiğe uygundur.
  - Token bucket: dışarı paket çıkarmak için token (kredi) gerekir. Token'lar $R$ hızıyla üretilip kovada birikir. Biriken token'lar bitene kadar paketler beklemeden çıkar (kontrollü burst), sonra çıkış token üretim hızına iner. VBR trafiğe uygundur.
  - Kova boyutu küçüldükçe trafik daha çok geciktirilir ve burst azalır; $B=0$ olunca token bucket leaky bucket gibi davranır (ekrandan, 01:05:00).
- Paket zamanlama (ekrandan, 01:10:00 ve 01:15:00)
  - FIFO'da agresif (greedy) ve büyük paket gönderen akış diğerlerini ezer.
  - Round robin kuyruklardan sırayla paket alır, ama paket boyları farklıysa bit cinsinden adil olmaz.
  - Fair Queueing bit düzeyinde adaleti farklı paket boylarıyla yaklaşık olarak sağlar; ağırlıklar eklenince Weighted Fair Queueing (WFQ) elde edilir. Bitiş sanal zamanı $F_i = \max(A_i, F_{i-1}) + L_i/W$ gönderim sırasını belirler; paketler geliş sırasından farklı sırada gönderilebilir.
- Kabul kontrolü ve akış tanımı (ekrandan, 01:20:00)
  - Akış tanımı (flow specification) parametreleri: token bucket rate (bayt/s), token bucket size (bayt), peak data rate (bayt/s), minimum packet size (bayt), maximum packet size (bayt).
  - Router, kaynakları (tampon, işlemci, bant genişliği) yetiyorsa akışı kabul eder, yetmiyorsa reddeder ya da başka değerlerle karşı teklif yapabilir. Sanal devre kurulurken yol bu parametreleri karşılayan routerlar üzerinden seçilir.
  - Akış (flow): iki uygulama arasında paket paket aktarılan, gönderen ve alan açısından sıralı paketler dizisidir. TCP/IP'de akış kaynak adresi, hedef adresi, kaynak portu, hedef portu ve protokolden oluşan beşli ile tanımlanır.
- Bütünleşik servisler (IntServ) ve RSVP (ekrandan, 01:25:00)
  - Her akış için QoS verilir; çoklu yayın (multicast) trafiğini de destekler.
  - Kabul RSVP (Resource reSerVation Protocol) ile yapılır: alıcı göndericiye doğru istek yollar, yol üzerindeki her router kaynak ayırır, aynı akış için gelen istekler birleştirilir, ya bütün yol kurulur ya da rezervasyon yapılmaz.
- Ayrımlaştırılmış servisler (DiffServ) (ekrandan, 01:30:00 ve 01:35:00)
  - QoS sınıfları tanımlanır; müşteri istediği sınıfı satın alır. Hızlandırılmış (expedited) sınıf normal sınıfa tercih edilerek gönderilir.
  - Uygulama: müşteri paketi istediği sınıfla işaretler, ISP işaretlerin ücreti ödenmiş olduğundan emin olmak için trafiği şekillendirir, routerlar farklı servis düzeyleri için WFQ kullanır.

## Hocanın Özellikle Vurguladığı Kısımlar

- CBR kavramı ve telefon örneği
  - Hoca CBR'yi "aklınızın bir kenarına yazın, önemli" diye vurguladı. Konuşma sesinin üst frekansı yaklaşık 4 kHz olduğu için Nyquist teoremine göre 8 kHz ile örneklemek yeter; bu yüzden telefon kanalına daha fazla kapasite vermenin anlamı yoktur.
- Tablodaki Low/Medium/High'ın anlamı
  - Bunlar bant genişliğinin ya da gecikmenin büyüklüğü değil, o ölçütün kaliteye etkisinin düzeyidir. Hocalara göre slaytta video on demand satırındaki bant genişliği "High" değeri de vurgulanmalıydı.
- Over-provisioning tek başına çözüm değildir
  - Kapasiteyi gereğinden fazla tutmak (karasal telefon ağında olduğu gibi) QoS ihtiyacını azaltır, ama ne kadar fazlanın yeteceği bilinmez; bugün yeten kapasite birkaç yıl sonra yetmeyebilir.
- Trafik şekillendirmenin garantili olması
  - Kullanıcı servis sağlayıcıyla belirli bir CBR ve burst değeri üzerinden anlaşıp sonra daha fazla trafik basamamalıdır. Şekillendirme yapılmazsa bütün kullanıcılar gecikme, kayıp ve jitter'dan topluca etkilenir.
- Token bucket boyutunun sınırı
  - Biriken token miktarı tampon boyutuyla sınırlanmalıdır; yoksa bir sonraki router'ın tamponu dolar, paket düşer ve tıkanıklık başlar.
- Kaynak kitaptaki formüller
  - Slaytlar kitabın sıkıştırılmış hâlidir; leaky bucket ve token bucket formülleri slaytta yoktur, kitaptan ayrıca okunmalıdır.

## Kısa Tekrar Notları

- QoS ölçütleri: bandwidth, delay, jitter, loss.
- Jitter: paketler arası gecikmenin değişimi; ses ve video için kritiktir.
- E-posta: kayba duyarlı, gecikmeye duyarsız. Dosya paylaşımı: bant genişliği. Telefon: gecikme ve jitter. Videokonferans: bant genişliği, gecikme ve jitter.
- Servis kategorileri: CBR (telefon), RT-VBR (videokonferans), NRT-VBR (film izleme), ABR (dosya aktarımı).
- Kayıtlı video istemcide tamponlanabilir, bu yüzden gecikmeye duyarsızdır.
- ABR en alt önceliktir: ağı üst kategoriler yoğun kullandığında indirmeler yavaşlar.
- Trafik şekillendirme: ortalama hız + burst; host'ta shaping, ISP'de policing.
- Leaky bucket: sabit çıkış, taşarsa düşür, CBR için.
- Token bucket: biriken token kadar burst, sonra $R$ hızında, VBR için; $B=0$ ise leaky bucket olur.
- Round robin paket boyu farklıysa adil değildir; WFQ bitiş sanal zamanına göre gönderir: $F_i = \max(A_i, F_{i-1}) + L_i/W$.
- Flow specification: token bucket rate, token bucket size, peak data rate, minimum ve maximum packet size.
- IntServ: akış başına QoS, RSVP, multicast; DiffServ: sınıf başına QoS, işaretleme, WFQ.

## Detaylı Açıklamalar

- Uygulamaların farklı ihtiyaçları
  - Bir ağda aynı anda tek tip uygulamanın paketleri akmaz. Her topolojinin birim zamanda aktarabileceği bir azami paket miktarı vardır; bu aşılınca tıkanıklık başlar. Mühendislik açısından amaç, o anda aktarılacak farklı tipteki paketleri birbirinin ayağına en az basacak biçimde bir araya getirmektir.
  - Hoca bunu "gürültülü komşu" (noisy neighbor) benzetmesiyle anlattı: apartman daireleri duvarlarla ayrılmış olsa da yan dairede yüksek sesle müzik dinlenirse rahatsız olursunuz. Dosya paylaşımı gibi uygulamalar bulabildiği bütün bant genişliğini kullanmaya meyillidir; kısıtlanmazsa ağın kaynaklarını tekeline alır ve diğer uygulamaları rahatsız eder.
  - Ağ, uygulamanın tipini önceden bilmiyorsa trafiği inceleyerek anlayabilmelidir. İkinci hoca, servis sağlayıcıların eşler arası (peer-to-peer) trafiği ya da kendi sunmadıkları IP üzerinden ses (VoIP) trafiğini tanıyıp sınırlamak, düşürmek ya da farklı ücretlendirmek isteyebildiğini; bu yüzden DiffServ'ün yalnızca kullanıcının QoS isteği olarak değil, ağın bütünü açısından da düşünülmesi gerektiğini ekledi.
  - IntServ ile DiffServ aynı işe iki yönden bakar: IntServ'de her servis beyan ettiği kurallarla bütüne katılır, DiffServ'de servis sağlayıcı gelen trafiği inceleyip sınıflara ayırır. Hoca bunu yukarıdan aşağı ve aşağıdan yukarı bakış olarak özetledi.
- Telefon ve video örnekleri
  - Telefon için konuşma sesi yaklaşık 4 kHz'e kadar çıkar; şarkıcılar 20-22 kHz'e kadar çıkabilse de normal konuşma için 8 kHz örnekleme yeterlidir. Bu nedenle telefon trafiği sabit hızlıdır (CBR).
  - Videoda sahneler birbirinden farklıdır: aydınlık, kontrast ve renkler değiştikçe aynı noktanın kaç bitle ifade edileceği değişir. Durağan resimde JPEG, hareketli görüntüde MPEG ile görüntü parçalara bölünür ve parçalardaki değişim fark (delta) olarak gönderilir. Bu yüzden anlık bit hızı değişkendir (VBR).
  - Videokonferansta görüntünün en az gecikmeyle gitmesi gerekir, çünkü yüz yüze iletişimde hareketler milisaniyeler içinde algılanır; bu RT-VBR'dir. Kayıtlı bir video izlenirken istemci önden birkaç saniyeyi tamponlayabildiği için gerçek zamanlılık ortadan kalkar; bu NRT-VBR'dir.
- ADSL ve simetrik olmayan bağlantılar (öğrenci sorusu)
  - ADSL'deki A, asimetrik (asymmetric) anlamına gelir: ev kullanıcısı servis sağlamadığı, servis aldığı için indirme kapasitesi yükleme kapasitesinden büyük tutulur. Kablo modemde de durum benzerdir.
  - Hocaya göre uydu bağlantılarında da kanallar genelde asimetriktir; fiziksel katman kablosuz olsa bile üst katmanlarda bant genişliği sınırlaması yapılabilir, bunun aracı da trafik şekillendirmedir. Mobil ağlarda bölgedeki kullanıcı sayısı arttıkça kullanıcı başına hız düşer, çünkü kaynak paylaşılır.
- Token bucket örneği (ekrandan, 01:05:00)
  - Slayttaki host trafiği önce 125 MB/s hızla 125 ms, sonra 25 MB/s hızla 250 ms gönderir. Şekillendirme $R=200$ Mbps (25 MB/s) ile yapılır.
  - $B=16000$ KB iken trafik değişmeden geçer. $B=9600$ KB iken kova boşalınca trafik geciktirilir, burst kısalır. $B=0$ iken çıkış sürekli 25 MB/s'dir, kova hep boştur. Sonuç: küçük kova trafiği geciktirir ve burst'ü azaltır.
  - Ders sonrası not: hoca burst hızını "125 Mbps" ve süresini "125.000 saniye" diye okudu; slayttaki değer 125 MB/s (1000 Mbps) hızla 125 ms'dir.
- Round robin ve WFQ
  - Round robin'de kuyruklardan sırayla birer paket alınır. Bant genişliği bit/s cinsinden ölçüldüğü için büyük paket gönderen kuyruk birim zamanda daha çok bit çıkarır ve adalet bozulur. Bir çözüm bütün paketleri aynı boyda tutmaktır, ama bu her uygulama için mümkün değildir.
  - WFQ, işletim sistemlerindeki çok seviyeli kuyruklarda kuyruklara birbirinin katı olan zaman dilimleri verilmesine benzer. Ağ katmanı paketlerin sırasını bozma hakkına sahip olduğu için (sıralama varış noktasında yapılır) bu esneklik adaleti sağlamak için kullanılır. Bir başka yaklaşım, paketin bekleme süresini paket uzunluğuna göre normalize ederek ortalama bekleme sürelerini eşitlemektir.
- DiffServ'ün günlük örnekleri
  - İkinci hoca kargo firmasının "normal mi, ertesi gün mü" sorusunu ve eğlence parklarında ücretli hızlı geçiş kuyruğunu örnek verdi: normal kuyruk ve öncelikli (expedited) kuyruk.
  - Sınıflandırıcı (classifier) paketleri dört öncelik sınıfına, denetleyici (policer) on iki öncelik/düşürme sınıfına ayırır; router Gold, Silver, Bronze gibi ağırlıklı adil kuyruklar kullanır (ekrandan, 01:35:00). Hoca bu sınıf adlarının kitabın yaklaşımı olduğunu, gerçekte farklı adlandırılabileceğini belirtti.
  - Günümüzde neredeyse bütün ISP'ler bu mantıkla çalışır: IPTV kutusunun bağlandığı port ya da tablet hatlarının trafiği etiketlenir ve routerlarda bu etikete göre işlem görür.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
