# Ders 10 Genişletilmiş Notu: TÜBİTAK 1001 Proje Önerisi Sunumları ve Geri Bildirimler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin yapısı ve sunum iskeleti
- 2. Mobil uygulamalarda yapay zekâ destekli sızma testi
- 3. Yapay zekâ tabanlı akıllı ev sistemleriyle enerji verimliliği
- 4. Kapalı alanlarda konum tespit sistemi
- 5. Kanser teşhisinde görüntü işleme ve yapay zekâ ile lezyon tespiti
- 6. Geri bildirimlerden çıkan genel ilkeler
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin yapısı ve sunum iskeleti

Bu derste konu anlatımı yapılmaz. Kayıt bir Zoom oturumudur: gruplar sırayla ekran paylaşır, dönem projesi olarak hazırladıkları araştırma projesi önerisini TÜBİTAK 1001 (Bilimsel ve Teknolojik Araştırma Projelerini Destekleme Programı) başvuru formunun yapısına göre sunar. Her sunumdan sonra hoca grubun slaytlarını hızlıca yeniden açtırır, eksik gördüğü yerleri sorar ve kısa bir geri bildirim verir. Bu derste dört öneri sunulur.

Sunumlar, ayrıntıda farklılaşsa da aynı iskeleti izler:

- Konu ve önemi: problemin neden önemli olduğu, gerekirse istatistiklerle.
- Özgün değer: literatürdeki çalışmalar, onların eksikleri ve önerinin farkı; araştırma sorusu ve hipotez.
- Amaç ve hedefler.
- Yöntem: veri toplama, veri ön işleme, model ya da sistem tasarımı, analiz ve değerlendirme.
- Proje yönetimi: iş paketleri (hedef, yapılacak işler, başarı ölçütü, ara çıktılar), iş-zaman planı, risk yönetimi tablosu (risk ve B planı), araştırma olanakları (altyapı ve ekipman).
- Yaygın etki: öngörülen etkiler ve kalkınma planıyla ilişkisi, etkinin gerçekleşme zamanı, yaygınlaştırma ve paylaşım etkinlikleri.
- Bütçe.

## 2. Mobil uygulamalarda yapay zekâ destekli sızma testi

### 2.1 Problem ve amaç

İlk grup, mobil uygulamaların güvenlik açıklarını derin sinir ağlarıyla bulan ve sızma testlerini otomatikleştiren bir sistem önerir. Gerekçeleri şudur: mobil teknoloji hızla gelişmekte, uygulamaların güvenliği giderek önem kazanmakta, ama açıkları bulmak için kullanılan geleneksel yöntemler yetersiz ve zaman alıcı kalmaktadır.

Slaytta iki temel tanım verilir (ekrandan, 00:05:00):

- Sızma testi: etik hackerlar ya da güvenlik uzmanları tarafından bir bilgisayar sistemini veya ağı sistematik olarak değerlendirmek için kullanılan bir güvenlik testi türüdür. Temel amacı, sistemdeki güvenlik açıklarını bulmak ve bu açıkları kötü niyetli saldırganların kullanmasını engellemektir.
- Derin sinir ağları yönteminin hedefi: mobil uygulamalardaki güvenlik zafiyetlerini belirlemek için geleneksel sızma testlerinin yerine daha yenilikçi bir yaklaşım sunmak. Derin sinir ağları, karmaşık ve dinamik mobil uygulama kodunu analiz etme yeteneğiyle açık tespit sürecini optimize eden bir araç olarak kullanılacaktır.

Projenin hedefleri beş maddede toplanır: mobil uygulama güvenliğini artırmak, sızma testlerini otomatikleştirip hızlandırmak, potansiyel riskleri önceden belirleyen proaktif bir açık tespiti yapmak, geliştiricileri güvenlik konusunda bilinçlendirmek ve genel olarak mobil uygulama güvenliğine katkı sağlamak.

### 2.2 Yöntem

Yöntem bölümünde önce yapay sinir ağları kısaca anlatılır: ağ girdiyi alıp işleyerek çıktı üretir; bu sırada bağlantı ağırlıkları verilere göre sürekli ayarlanır ve optimizasyon yöntemleriyle güçlenir. Bu ayarlama sürecine öğrenme denir. Derin öğrenme, çok sayıda katman içeren sinir ağlarını ifade eder ve daha karmaşık öğrenme gereksinimlerini karşılar.

Önerilen süreç dört adımdır:

- Veri toplama: çeşitli mobil uygulamalardan, hem ticari hem açık kaynaklı, veri toplanır. Mevcut sızma testi araçları ve özel tasarlanmış veri toplama araçları kullanılır. Amaç, gerçek dünya uygulamalarından elde edilen verilerle modeli beslemektir; toplanan veri model eğitimine uygun biçime dönüştürülür (ekrandan, 00:25:00).
- Model eğitimi: veri temizleme, özellik seçimi ve özellik mühendisliği adımlarından sonra derin öğrenme modeli eğitilir.
- Analiz ve sonuçlar: derin sinir ağları, yapay zekâ ve veri madenciliği teknikleriyle veri kümelerinden bilgi çıkarılır, model gerçek veri kümeleri üzerinde değerlendirilir.
- Beklenen sonuç: benzer saldırıların yaklaşık %90 oranında tespit edilebilmesi ve sistemin canlı ortama taşınması.

### 2.3 İş paketleri

İş paketleri, projenin aşamalarını ve görevlerini kapsayan, proje yönetiminin izlenmesine yarayan bir araç olarak tanıtılır. Beş iş paketinin hedefleri slaytta şöyledir (ekrandan, 00:10:00):

| İş paketi | Hedef |
|---|---|
| Altyapı sistemlerinin kurulması | Yapay zekâ tabanlı sızma testi altyapısının kurulması ve hazırlanması; altyapının güvenilirliğinin ve performansının test edilmesi |
| Veri toplama ve analizi | Verileri topladıktan sonra temizlemek, veri analizi yöntemini belirleyerek analizin ve raporun yorumlanması |
| Modelin eğitilmesi, test edilmesi ve model kontrollerinin sağlanması | Modelin mobil uygulama güvenlik testleri için eğitilmesi, doğrulanması ve kontrollerinin sağlanması |
| Test senaryolarının çıkarılması | Ürünün kullanıma sunulmadan önce tam olarak test edilmesi ve hatasız sunulması |
| Canlı geçişin sağlanması | Son kullanıcıya hazır hâle gelen ürünün yayımlanması ve kullanıma başlatılması |

Her iş paketi için ayrıca yapılacak işler (ör. donanım, yazılım, sunucu ve veri tabanı kurulumu; veri kaynaklarının belirlenmesi; birim testleri, kullanıcı testleri ve test otomasyonu), başarı ölçütleri (ör. altyapının tamamlanması, verinin belli bir standartta olması, modelin test sonuçlarına uygunluğu, kullanıcının uygulamaya sorunsuz erişmesi) ve ara çıktılar (ör. veri kümeleri ve geçici raporlar, kontrol ve entegrasyon raporu, otomatik ve elle yürütülen test senaryolarının sonuçları) tanımlanır. Ara çıktı, bir projenin belli bir aşamasında ya da bir görevin tamamlanmasında elde edilen ve bilgi aktarmak, geri bildirim almak ve hedefe doğru ilerlemek için kullanılan sonuçtur.

### 2.4 Risk yönetimi, altyapı ve etkiler

Risk tablosunda dört risk ve karşılıkları verilir (ekrandan, 00:15:00):

| Risk | Önlem |
|---|---|
| Yapay zekânın yanlış ya da hatalı sonuç üretmesi, modelin yetersiz kalması | Şirket içinde bir sürekli iyileştirme birimi kurulması ve denetim faaliyetiyle hataların en aza indirilmesi |
| Yapay zekânın saldırganlarca kötüye kullanılması | Bir siber güvenlik biriminin güncel siber güvenlik trendlerini izleyip güncellemelerle sisteme yansıtması |
| Altyapı sorunları | Bir operasyon biriminin canlı ortamı 7/24 izlemesi, periyodik bakım; bulut ortamı sayesinde sorunların az olması beklenir |
| Veri toplama sırasında verinin kalitesiz ve yetersiz olması | Veri temizleme ve ön işleme (normalleştirme, standartlaştırma), veri zenginleştirme (yapay zekâ teknikleriyle veri kümesi boyutunu artırma), otomatik ya da elle veri kalite kontrolü |

Altyapı olarak ağ yönlendiricileri ve güvenlik duvarları, saldırı simülasyonu için sanal ağlar, gerçekçi ve güncel veri kümeleri, girdiye göre doğru çıktı üretilip üretilmediğini inceleyecek bir test ortamı ve bulut sunucu sayılır. Bulut seçiminin gerekçesi güvenlik, sürekli erişilebilirlik ve "kullandığın kadar öde" modeliyle ölçeklenebilirliktir.

Öngörülen etkiler, kalkınma planıyla ilişki ve zaman çizelgesiyle verilir (ekrandan, 00:20:00). Kalkınma planı ilişkisi olarak dijital dönüşüm sürecindeki firmaların en büyük kaygılarından birinin veri güvenliği olduğu, projenin bu güvenli ortamı sağlayarak katkı vereceği söylenir. Etki çizelgesi ilk 6, 12, 24 ve 36 ay için kademelidir: önce yerel pazardaki boşluğu doldurmak, sonra ulusal pazarda yaygınlaşmak, ardından küresel pazara açılmak ve sonunda aracın güvenlik ekipleri için birincil bir araç hâline gelmesi.

Bütçe 36 aylık bir süre için yaklaşık 4 milyon TL olarak öngörülür; bunun 1,5 milyon TL'sinin TÜBİTAK'tan, 2,5 milyon TL'sinin destekleyici kuruluşlardan karşılanması planlanır. Harcama kalemleri arasında en büyüğü %40 ile yazılım maliyetleridir (altyapı ve yapay zekâ maliyetleri); ardından çalışan ve test cihazı giderlerini içeren uygulama süreçleri, %20 pazarlama ve bakım maliyetleri gelir. <!-- BELİRSİZ: uygulama süreçleri ve bakım kalemlerinin yüzdesi altyazıda net değil ("115 güçlü" diye bozulmuş) ve karede görünmüyor. -->

### 2.5 Hocanın soruları ve geri bildirim

Sunumdan sonra hoca yöntem slaytlarına yeniden bakar ve yöntemin çok genel kaldığını söyler: "çeşitli mobil uygulamalar" denilen uygulamaların hangileri olduğu, derin öğrenmede hangi modelin kullanılacağı ve modelin görevinin ne olduğu belli değildir.

**Soru:** Modelin çıktısı ne olacak, görevi ne? Sınıflandırma mı?
**Cevap:** Grup, ağın düğüm ve gizli katman yapısıyla, başlangıç değerleriyle ve çekirdek ayarlarıyla oynayarak optimizasyon yapacaklarını, verinin zenginliğinin çok önemli olduğunu söyler. Veri olarak bazı firmaların düzenli paylaştığı güvenlik verileri ve anlaşmalı mikroservis uygulamalarının API'leri üzerinden elde edilecek önceki sızma testi kayıtları kullanılacaktır. Modelin çıktısı bir tür öngörü olacaktır: "şu oranda, şu yönden saldırı olabilir" biçiminde.

> **Hocanın vurgusu:** Yöntem bölümünde genel ifadeler yetmez; verinin nereden geleceği, hangi modelin kullanılacağı ve modelin hangi görevi (sınıflandırma, tahmin vb.) yapacağı açıkça yazılmalıdır.

> **Ek bilgi (derste anlatılmadı):** Grubun tarif ettiği "şu oranda saldırı olabilir" çıktısı, aslında her açık türü için bir olasılık üreten çok sınıflı ya da çok etiketli bir sınıflandırma problemine karşılık gelir. "Forecast" terimi genellikle zaman serisi tahmini için kullanılır. Yöntem bölümünde problemin türünü doğru adlandırmak, değerlendirme ölçütlerinin (doğruluk, F1, ROC eğrisi vb.) seçimini de belirler.

## 3. Yapay zekâ tabanlı akıllı ev sistemleriyle enerji verimliliği

### 3.1 Konu, özgün değer, araştırma sorusu ve hipotez

İkinci grup, enerji verimliliğini artırmak için yapay zekâ tabanlı akıllı ev sistemleri öneren bir TÜBİTAK 1001 projesi sunar. Sistem ev aletlerinin enerji tüketimini sürekli izleyecek, kullanıcı alışkanlıklarını analiz edecek ve tüketimi en uygun hâle getirecek ayarlamalar yapacaktır. Ayarlar bir mobil uygulama üzerinden kişiselleştirilebilecek; enerji tasarruf modları, otomatik ayarlar ve tüketim önerileri kullanıcının yaşam tarzına göre düzenlenecektir.

Grubun özgün değer iddiası, sistemin mevcut sistemlerden farklı olarak kullanıcı davranışlarını öğrenmesi ve bu bilgiyi enerji yönetiminde stratejik olarak kullanmasıdır. Slaytta araştırma sorusu ve hipotez ayrı ayrı yazılır (ekrandan, 00:30:00):

- Araştırma sorusu: Akıllı ev sistemleri, kullanıcı alışkanlıklarını analiz ederek enerji tüketimini nasıl optimize edebilir?
- Hipotez: Yapay zekâ destekli algoritmalar, kullanıcı alışkanlıklarına dayalı enerji yönetimi sağlayarak %20'ye kadar enerji tasarrufu sağlayabilir.

Hipotezin projenin ilerleyen aşamalarında pilot uygulamalarla sınanacağı belirtilir.

### 3.2 Amaç, hedefler ve yöntem

Amaç, enerji verimliliğini artırarak daha yaşanabilir bir dünyaya katkı vermektir. Hedefler: enerji kullanımını izleyip yönetmeye yarayan bir mobil uygulama, ev aletlerinin tüketiminin sürekli izlenmesi, ihtiyaca göre enerji tasarrufu modları ve otomatik ayarlar (ör. evde kimse yokken cihazların tasarruf moduna geçmesi) ve sonunda tasarrufun ve kullanıcı memnuniyetinin ölçülmesi.

Yöntem şu adımlardan oluşur:

- Veri toplama: akıllı ev cihazlarından, mobil uygulamadan ve kullanıcı etkileşimlerinden gerçek zamanlı veri.
- Analiz: makine öğrenmesi teknikleriyle modelleme; regresyon analizleri ve sınıflandırma algoritmaları.
- Değişkenler: bağımsız değişkenler günün saati, hava durumu ve evdeki kişi sayısıdır; bağımlı değişken enerji tüketimidir.
- İstatistiksel testler: veri kümesi üzerinde istatistiksel testlerle hangi yöntemlerin gerçekten tasarruf sağladığı belirlenir.
- Pilot uygulama: bir evde prototip sistem kurulur ve altı ay boyunca izlenir; bulgular sistemin işe yarayıp yaramadığını gösterir.

> **Ek bilgi (derste anlatılmadı):** Bu tasarımda hipotezi sınamak için tasarım öncesi ve sonrası tüketimi karşılaştırmak gerekir. Tek bir pilot evde mevsim ve hava etkisi tasarrufla karışabileceğinden, bağımsız değişkenler (hava durumu, kişi sayısı) model içinde kontrol değişkeni olarak tutulur ya da bir kontrol grubu kullanılır. Böylece "%20'ye kadar tasarruf" iddiası başka etkenlerden ayrılabilir.

### 3.3 İş-zaman planı

Plan 36 aylıktır ve aşamaları slaytta şöyle görünür (ekrandan, 00:35:00):

| Süre | Aşama | Yürütenler |
|---|---|---|
| 1-3. ay | Literatür taraması ve veri toplama planının oluşturulması | Araştırma ekibi |
| 4-9. ay | Algoritma geliştirme | Araştırma ekibi, yazılım mühendisleri |
| 10-15. ay | Pilot uygulama ve ilk değerlendirme | Araştırma ekibi, test mühendisleri |
| 16-25. ay | Optimizasyon ve ayarlama | Araştırma ekibi, yazılım mühendisleri |
| 22-30. ay | Nihai değerlendirme ve rapor hazırlığı | Araştırma ekibi, proje lideri |
| 31-36. ay | Yaygın etki ve paylaşım | Araştırma ekibi ve iletişim danışmanları |

Literatür taraması aşaması projenin bilimsel temelini sağlamlaştırmak ve araştırma sorusunu netleştirmek için yapılır. Algoritma geliştirmede başlangıç testleri yapılır, her test geri bildirim sağlar. Pilot uygulamada sistemin gerçek ev ortamında nasıl çalıştığı değerlendirilir, optimizasyon aşamasında bu sonuçlara göre iyileştirme yapılır. Nihai değerlendirmede sonuçlar kapsamlı bir raporda toplanır; son aşamada bulgular bilimsel makaleler, konferans sunumları ve medya etkinlikleriyle duyurulur.

### 3.4 Bütçe

Toplam bütçe 10,7 milyon TL'dir ve üç kaynaktan oluşur:

- TÜBİTAK'tan talep edilen katkı: 7,2 milyon TL (araştırma ve geliştirme çalışmalarının ana finansmanı).
- Öneren kuruluş katkısı: 2,1 milyon TL (teknik altyapı, ekipman ve operasyonel giderler).
- Diğer kuruluşların katkısı: 1,4 milyon TL (test ve optimizasyon faaliyetleri).

Kontrol: $7{,}2 + 2{,}1 + 1{,}4 = 10{,}7$ milyon TL; toplam tutarlıdır.

### 3.5 Risk yönetimi

Risk yönetiminin iş-zaman planıyla eş zamanlı yürütülmesi gerektiği vurgulanır. Tablo her iş paketine bir risk ve B planı eşler (ekrandan, 00:40:00):

| İP | Risk | B planı |
|---|---|---|
| 1 | Yetersiz literatür bulguları ya da güncel bilgiye erişimde zorluk | Alternatif literatür kaynaklarına yönelmek, daha geniş tarama yapmak, konferans ve webinarlara katılmak |
| 2 | Algoritma geliştirmede beklenenden düşük performans ya da optimizasyon sorunları | Farklı makine öğrenmesi modellerini denemek, parametreleri yeniden ayarlamak, gerekirse ekibi yazılım mühendisi ve veri bilimciyle genişletmek |
| 3 | Pilot evlerden elde edilen verilerin yetersiz ya da düşük kaliteli olması | Yedek teknik ekipman sağlamak, veri toplama yöntemini yeniden değerlendirmek, pilot süreyi uzatmak |
| 4 | Optimizasyon ve ayarlamalarda beklenen sonuçların alınamaması | İyileştirme yöntemlerini çeşitlendirmek, farklı senaryolarda daha fazla test yapmak, kullanıcı geri bildirimlerini kullanmak |
| 5 | Nihai değerlendirme ve rapor hazırlığında analiz hataları ya da yanılgılar | Daha fazla çalışma yapmak, doğrulama adımlarını artırmak, istatistiksel yöntemleri güncellemek, dış uzmanlardan destek almak |
| 6 | Yaygın etki ve paylaşım etkinliklerine yetersiz ilgi | Alternatif iletişim stratejileri, sosyal medyada etkin olmak, web seminerleri, konferans ve atölyeler |

Sunumda bunlara ek olarak çapraz doğrulama ve A/B testinin algoritmanın genelleme performansını artırmak için kullanılabileceği, alanında uzman bir danışmana bütçe ayrılabileceği, raporların bağımsız bir üçüncü tarafça değerlendirilmesinin ve katı raporlama standartlarının hataları azaltacağı söylenir.

### 3.6 Araştırma olanakları, etkiler ve yaygınlaştırma

Araştırma olanakları tablosunda yapay zekâ laboratuvarı (algoritma geliştirme ve test), veri toplama cihazları (sensörler, akıllı ölçüm aletleri; gerçek zamanlı tüketim verisi), bilgisayar ve sunucular (veri analizi), mobil uygulama geliştirme platformu ve test ve simülasyon yazılımları (tüketim senaryolarının simülasyonu) yer alır.

Öngörülen etkiler tablosu üç etki türünü ve gerçekleşme zamanını verir (ekrandan, 00:45:00):

| Etki türü | Öngörülen etki | Zaman |
|---|---|---|
| Toplumsal/kültürel | Yaşam kalitesine katkı, sürdürülebilir çevre ve enerjiye katkı | Projenin 6-12. ayı |
| Ekonomik | Potansiyel sektörel uygulama alanları, küresel pazar öngörüleri, istihdam katkısı | Projenin 18-24. ayı |
| Ulusal güvenlik | Enerji güvenliği, siber güvenlik | Projenin 12-18. ayı |

Yaygınlaştırma etkinlikleri olarak web sayfası, bilimsel konferans sunumları, çalıştaylar ve eğitim programları, sosyal medya kampanyaları, teknoloji fuarları ve proje pazarları sayılır.

Hoca bu grubun slaytlarına da hızlıca bakar; amaçlar ve regresyon ile sınıflandırma analizlerinin yer aldığı yöntem slaytını görüp sunumu olumlu karşılar.

## 4. Kapalı alanlarda konum tespit sistemi

### 4.1 Problem: GPS neden iç mekânda yetmez

Üçüncü grup kapalı alanlarda konum tespit sistemi önerir. Konum belirlemede en bilinen yöntem küresel konumlama sistemi GPS'tir. GPS açık alanda çok kullanışlıdır, ama bina, tünel ve kapalı alanlarda radyo sinyallerinin zayıflaması, bozulması ya da hiç ulaşamaması yüzünden yeterli çalışmaz; katlar ve duvarlar arasında sinyal yansır. Bu nedenle iç mekânda konum belirlemek için yerel çözümler aranır: radyo frekansıyla tanımlama (RFID), pasif kızılötesi, ultra geniş bant (UWB), Wi-Fi (WLAN) ve Bluetooth. Bu çözümlerin genel adı iç mekân konumlama sistemi (IPS) olarak geçer.

### 4.2 Literatürdeki teknolojiler

**RFID.** Bir nesneye ya da kişiye ait tanımlama bilgisini radyo dalgalarıyla kablosuz ileten sistemlerin genel adıdır. İki temel bileşeni okuyucu ve taşıyıcıdır (etiket); bunlara anten, bilgisayar ve veri tabanı eklenir. Okuyucu, taşıyıcının belleğindeki veriyi almak için antene enerji verir; anten radyo sinyali yayarak taşıyıcıyı etkinleştirir, etkinleşen taşıyıcı belleğindeki veriyi gönderir. Taşıyıcılar güç kaynağına göre ikiye ayrılır: aktif taşıyıcıların genellikle pilden aldıkları kendi güç kaynakları vardır, pasif taşıyıcılar gücü okuyucunun sinyalinden alır.

**Pasif kızılötesi (PIR).** İnsan vücudunun yaydığı, çıplak gözle görülmeyen kızılötesi dalgaları algılayan ısıya duyarlı sensörlerdir. Sensör kapalı bir mekâna yerleştirildiğinde ortamın termal arka planını algılar ve bir termal referans belirler. Sonra menzili içinde kızılötesi enerji değişimi olduğunda ortamda bir kişinin bulunduğunu bildirir.

**WLAN (Wi-Fi).** Ofis, okul ve kamusal alanlarda yaygın olan kablosuz yerel ağ altyapısına bir konum belirleme katmanı eklenerek Wi-Fi donanımlı her mobil cihazın konumu bulunur. Yeni erişim noktası ekleyerek kapsama kolayca genişler. Dezavantajları: eşya düzenindeki değişikliklerin radyo sinyallerini olumsuz etkilemesi, altyapısı olmayan binalarda kurulum maliyetinin yüksek olması ve başka cihazların sinyalleriyle karışma olasılığı.

**UWB.** Slayttaki metin şöyledir (ekrandan, 00:55:00): ultra geniş bant teknolojisi çok kısa radyo sinyalleriyle veri alışverişi yapma prensibine dayanır. UWB tabanlı bir konum belirleme sistemi, konumu belirlenecek nesnelerin taşıdığı kendine has etiketlerden, sabitlenmiş radyo sinyali alıcılarından ve bir konum belirleme platformundan oluşur. Açık görüş hattına ihtiyaç duymadan az enerji tüketimiyle yüksek hassasiyette konum belirleyebilir. Etiketlerin yaydığı sinyaller daha geniş bir radyo spektrumu kullandığı için çevredeki sinyallerden etkilenmez ve çok yolluluğa karşı dirençlidir. Diğer sistemlerden daha yüksek hassasiyete (15 cm) ve doğruluğa sahip olsa da kapsamlı bir alıcı-verici altyapısı gerektirdiği ve pahalı olduğu için yaygınlaşamamıştır; literatürde henüz geniş kabul görmüş bir UWB yaklaşımı yoktur.

**Bluetooth.** Üç bileşenden oluşur: kullanıcıya ya da eşyaya takılan küçük Bluetooth etiketleri, sabit konumlu erişim noktaları ve merkezî yazılım platformu (bilgisayar ya da bulut tabanlı). Etiketler sürekli sinyal yayar, erişim noktaları bu sinyalleri algılayıp merkezî platforma iletir. Çoğu telefonda ve mobil cihazda Bluetooth bulunduğu için yaygın kullanılır.

**GPS ve hibrit sistemler.** Kapalı alanda GPS'i kullanabilmek için önce sabit altyapılar kurulmuş, ama maliyet yüksek olduğu için Wi-Fi, Bluetooth, manyetik alan ve hücresel sinyallerden yararlanan hibrit sistemlere geçilmiştir. Bu sistemler daha sonra manyetometre, barometre, ivmeölçer ve jiroskop gibi sensörlerle birleştirilerek daha karmaşık hâle gelmiştir. Avantajları yüksek doğruluk, alışveriş merkezi, stadyum, havalimanı gibi geniş alanlarda kullanılabilmesi ve çoğu telefonda bulunmasıdır; dezavantajları çok katlı ve çok odalı binalarda performans kaybı, sürekli sinyal alışverişinin pil tüketimini artırması ve kurulum maliyetidir.

### 4.3 Karşılaştırma tablosu

Grup literatür taramasını bir tabloyla özetler (ekrandan, 01:00:00; slayttaki kaynak: Lemieux (2009) ve Candy (2008)):

| Teknoloji | Avantajlar | Dezavantajlar | Doğruluk |
|---|---|---|---|
| RFID | Açık görüş hattı gerektirmez; her ortamda çalışır; hızlı etkileşim; pasif taşıyıcılar daha ucuz, küçük ve pilsiz | Pasif taşıyıcıların duyarlılığı daha düşük; okuyucular pahalı | Okuyucu dağılımına bağlı olarak 1 cm ile 2 m arası <!-- BELİRSİZ: hücrenin bir kısmı konuşan kişinin video kutusunun altında kalıyor. --> |
| UWB | Açık görüş hattı gerektirmez; yüksek hassasiyet (15 cm) | Kapsamlı sensör ve donanım gereksinimi; yüksek maliyet | 0,3 m |
| Bluetooth | Her türden Bluetooth cihazı izlenebilir (telefon, mp3 çalar, dizüstü); değişken okuma mesafesi (1 m civarı); küçük kurulumlarda ucuz | Geniş ölçekli kurulumlarda maliyetli; sınırlı bant genişliği; bir ana bağlantıya en fazla yedi alt bağlantı; aktarmada gecikme | 2-15 m |
| WLAN (Wi-Fi) | IEEE 802.11 altyapısını kullanabilme; düşük maliyet | Çok katlı ve yoğun alanlarda performans düşüklüğü; sinyal yansıması ve dinamik ağ yapısı yüzünden değişken sinyal gücü | 1-3 m (50 m menzil içinde) |
| GPS | Yüksek doğruluk; geniş kapsam; kullanım kolaylığı | Bina içine GPS uydularına benzer küçük vericiler kurma gerekliliği; yüksek maliyet | 1 m civarı |
| Kızılötesi | Kompakt; düşük güç tüketimi | Gün ışığına duyarlı; açık görüş hattı gerektirir; kurulum ve bakım maliyetli | 5-10 m |

Grup, tabloya göre RFID'nin birçok açıdan öne çıktığını, ama tek bir teknoloji yerine birinin dezavantajını diğerinin avantajıyla kapatan hibrit bir sistem kurmaya karar verdiğini söyler.

### 4.4 Önerilen hibrit sistem ve kullanım alanları

Önerilen tasarım şöyledir:

- Bina girişine konan istasyonlarda RFID kart okutularak kişinin binaya girdiği bilgisi alınır.
- Bina içinde hangi bölümde olunduğunu anlamak için enerji verimliliği nedeniyle Bluetooth Low Energy (BLE) sensörleri kullanılır.
- Uç birimler ile sunucu tarafındaki toplayıcı (konsantratör) cihazlar MQTT ve TCP/IP tabanlı bir protokolle haberleşir.
- Konum, sinyal gücü ve sinyalin antene geliş açısı gibi büyüklüklerden matematiksel işlemlerle hesaplanır.
- Harita için açık kaynak bir harita servisi ile mekânın teknik çizimi birleştirilir; çizim parça parça hazırlanır ("böl, parçala, yönet" yaklaşımı).

Kullanım alanları slaytta şöyle sıralanır (ekrandan, 01:05:00): büyük mağaza, müze, havaalanı, ofis ve konferans salonlarında yer ve yön bulma; alışveriş merkezlerinde istenen mağazaya en kısa yolu hesaplama; konum tabanlı fırsat ve reklam bildirimi; kapalı mekân oyunları; anons yerine en yakın personele doğrudan ulaşma (ör. hastanede acil durumda en yakın doktora). Sunumda ayrıca otel ve tatil köylerinde tesis içi yer bulma, fuar ve kongre merkezlerinde stant bulma ve hastanede hastaya poliklinik rotası çizme örnekleri verilir. Ana iş modeli, alışveriş merkezindeki mağazalara konan cihazlarla müşterinin mobil uygulamasının haberleşmesi ve müşteriye en yakın mağazanın kampanyasının bildirilmesidir.

> **Ders sonrası not:** Sunumda GPS'in kısıtlarına örnek olarak Mısır ile İsrail arasındaki Altı Gün Savaşı'nda GPS erişimi engellendiği için tankların çölde kaybolduğu anlatıldı. Bu savaş 1967'de oldu; GPS ise büyük olasılıkla 1970'lerde geliştirilmeye başlandı ve 1990'larda tam olarak hizmete girdi. Bu yüzden anekdot tarihsel olarak doğru değildir.

### 4.5 Hocanın geri bildirimi

Hoca bu sunumda slaytlarda çok fazla metin olduğunu, hiç şekil ya da grafik bulunmadığını ve bazı yerlerde slayttaki metnin anlatılmak yerine okunduğunu söyler. Slaytlar yalnızca yol göstermek içindir; bir slayta iki üç madde, her maddeye dört beş kelime konup konu anlatılmalıdır. Yine de yöntemlerin (teknolojilerin) anlatılmasını olumlu bulur.

**Soru (grubun açıklaması):** Neden proje paketleri yerine teknolojileri anlattınız?
**Cevap:** Grup, iş paketlerini ve proje ayrıntılarını başvuru formunda zaten anlattıkları için aynı bilgiyi tekrarlamak istemediklerini, bu yüzden sunumda araştırdıkları yöntemlere ağırlık verdiklerini söyler.

> **Hocanın vurgusu:** Slayt bir yol göstericidir; metinle doldurulmaz ve okunmaz. Az sayıda kısa madde ve şekil ya da grafik kullanılmalıdır.

## 5. Kanser teşhisinde görüntü işleme ve yapay zekâ ile lezyon tespiti

### 5.1 Problem ve önemi

Dördüncü grup, kanser teşhisinde görüntü işleme ve yapay zekâ desteğiyle lezyon tespiti öneren bir proje sunar. Sunum, kanserin dünya genelinde ölümle sonuçlanan hastalıklar arasında ikinci sırada olduğunu, erken teşhis yapılabilirse ölüm oranının düşürülebileceğini anlatarak başlar. Grubun aktardığı istatistikler:

- 2023'te yaklaşık 20 milyon yeni kanser vakası tespit edilmiş, bunların yaklaşık 10 milyonu ölümle sonuçlanmıştır.
- 2040'a kadar vakalarda büyük bir artış beklenmektedir; artışın büyük kısmının sağlık altyapısının yetersiz olabildiği orta ve düşük gelirli ülkelerde olacağı öngörülür.
- Vakaların yaklaşık %50'sinde hastalık ileri evrede tespit edilmektedir.

> **Ders sonrası not:** Sunumda 2040 için "%60'lık bir artışla 30 milyon yeni vaka" dendi. 20 milyonun %60 fazlası 32 milyondur; 30 milyon ise %50'lik artışa karşılık gelir. Kaynaktaki rakamın büyük olasılıkla "30 milyonun üzerinde" ya da farklı bir başlangıç yılına göre verildiği düşünülmelidir.

Erken teşhiste en büyük yardımcı görüntüleme tetkikleridir: manyetik rezonans (MR), pozitron emisyon tomografisi (PET) ve bilgisayarlı tomografi (BT). Bu görüntülerin doğru ve hızlı yorumlanması erken teşhis oranını artırır; hastalık tedaviye daha uyumlu bir evrede yakalanır, cerrahi dışı tedaviler uygulanabilir ve tedavi maliyeti düşer.

### 5.2 Literatürdeki çalışmalar

Grup üç çalışmayı inceler (ekrandan, 01:15:00):

| Çalışma | Konu | Yöntem | Sonuç |
|---|---|---|---|
| Jin vd., 2021 | Ultrason görüntülerinde yumurtalık kanseri tespiti | U-Net ve türevleri (U-Net++, ResNet'li U-Net, CE-Net) ile otomatik segmentasyon | CE-Net ile 0,89 Pearson korelasyonu; otomatik segmentasyon elle yapılanla uyumlu |
| Cho vd., 2020 | Rahim ağzı kanserinin kolposkopik fotoğraflarla tespiti | CNN (Inception-ResNet-v2, ResNet-152) | Lezyonların yüksek/düşük riskli diye ikili sınıflandırmasında CIN sisteminde %78,1, LAST sisteminde %70,8 doğruluk |
| Khazendar vd., 2015 | Yumurtalık kanseri ultrason görüntülerinde iyi/kötü huylu sınıflandırma | IOTA veri kümesi, 2B B-mod statik görüntüler, LBP histogramları ve SVM | Ön işleme öncesi %62, sonrası %77 doğruluk |

Slaytta Cho vd. için sonuç "%78" olarak geçer; ayrıntılı oranlar sözlü anlatımdan alınmıştır. Slaytın sağındaki sütun grafiği ResNet, CNN, SVM ve U-Net için üç seriyi karşılaştırır. <!-- BELİRSİZ: grafiğin eksen ve seri anlamları slaytta etiketlenmemiş, sunumda da açıklanmadı. -->

### 5.3 Literatürdeki boşluk ve hipotez

Grup, literatürden üç eksik çıkarır:

- Derin öğrenme modelleri daha başarılı ve tutarlı sonuç verse de farklı derin öğrenme modelleri birlikte kullanılmamıştır.
- Model eğitimleri tek bir veri kümesi üzerinde ve az sayıda gözlemle yapılmıştır; bu genelleme yeteneğini sınırlar.
- Biyomedikal veriler ile görüntü verileri ayrı ayrı kullanılmıştır.

Buna karşı önerilen çözüm, farklı derin öğrenme yöntemlerinin güçlü yönlerini birleştiren kümülatif (topluluk) bir model ve farklı veri kaynaklarının birleştirilmesiyle daha geniş bir eğitim verisidir. Hipotez slaytta şöyledir (ekrandan, 01:20:00): farklı derin öğrenme algoritmalarının kümülatif biçimde kullanılmasıyla oluşturulan modelin, erken teşhis amacıyla yapılan görüntüleme tetkiklerine ait sonuçların biyomedikal verilerle birleştirilerek oluşturulan veri tabanıyla eğitilmesiyle doğruluk oranı yüksek sınıflandırma yapılabilir. Aynı slaytta üç oran gösterilir: otokodlayıcılar %89, yeni veri kaynakları %97, ortalama %91.

### 5.4 Ön çalışma ve araştırma tasarımı

Ön çalışma, önceden eğitilmiş modellerin ve yöntemlerin uygunluğunu projeden bağımsız olarak sınamak için yapılır. Ana veri kümesi yüksek kaliteli rahim ağzı fotoğraflarından, ek veri kümesi daha düşük kaliteli fotoğraflardan oluşur. Girdiler, nesnelerin internetinin sağlık hizmetlerine uygulanmış hâli olan IoHT (Internet of Health Things) tabanlı bir sistemden otomatik olarak alınır. Özellik çıkarımı için CNN kodlayıcı olarak Inception-ResNet-v2 ve ResNet-152 birlikte kullanılır; çıkarılan özellikler her döngüde farklı bir makine öğrenmesi sınıflandırıcısıyla denenir. Tahmin, patoloğun incelemesiyle karşılaştırılır ve sonuç normal ya da anormal olarak verilir.

Araştırma tasarımı slaytı (ekrandan, 01:25:00) çalışmanın amacını "görüntüleme tetkiklerinin erken kanser teşhisindeki rolünü değerlendirmek ve otokodlayıcılarla geliştirilmiş derin öğrenme algoritmalarının etkinliğini test etmek" diye tanımlar ve değişkenleri ayırır:

- Bağımsız değişkenler: görüntüleme tetkikleri (MR, PET, BT), biyomedikal veriler ve otokodlayıcılarla çıkarılmış özellikler.
- Bağımlı değişkenler: kanser teşhisinin doğruluğu ve sınıflandırılması.

Aynı slayttaki grafik, bir otokodlayıcının girdi sinyali (mavi) ile yeniden kurduğu sinyali (kırmızı) ve aradaki hatayı (gölgeli alan) gösterir; yatay eksen 0-140 arasında örnek indeksidir, düşey eksen yaklaşık 0,25-0,65 arasındadır. <!-- BELİRSİZ: sunumda grafik için "110'u geçtikten sonra hata değerinin girdinin altında kaldığı" söylendi; grafikte bu bölgede yeniden kurulan sinyal girdinin altında görünüyor, ama ifadenin ne kastettiği net değil. -->

> **Ders sonrası not:** Sunumda bağımsız değişkenler için bir yerde "bağımlı değişkenlere bağlı olan kısım" dendi; doğrusu terstir: bağımlı değişken bağımsız değişkene bağlı olarak değişen sonuçtur. Ayrıca BT için "radyo dalgaları" dendi; BT X ışını kullanır, radyo dalgaları manyetik alanla birlikte MR'da kullanılır. PET de dışarıdan ışın göndermez; vücuda verilen radyoaktif işaretli bir maddenin yaydığı sinyali algılar.

### 5.5 Veri toplama ve yöntem

Veri toplama planı slayttadır (ekrandan, 01:30:00): patolojik olarak doğrulanmış servikal neoplastik ve normal lezyonlara ait görüntüleme sonuçlarını içeren ve biyomedikal bilgilerin bulunduğu farklı veri kümelerinin birleştirilmesi planlanır. Üç kaynak tek bir "birleştirilmiş yeni veri kümesi"nde toplanır:

- Üç farklı hastaneden toplanan görüntüleme sonuçları (literatürdeki çalışmada kullanılan veri).
- TCIA (The Cancer Imaging Archive): anonim olarak beslenen güncel kanser görüntü verileri.
- NCBI (National Center for Biotechnology Information): görüntüden çok sayısal ve metinsel biyomedikal veriler.

Grup, görsel veriyle sayısal ve sözel verinin bu biçimde birleştirilmesinin önceki çalışmalarda kullanılmadığını söyler. Kullanılan teknikler:

- Çok girdili modeller (multi-input models): görüntünün yanında metin, sayısal veri ya da etiket gibi başka türden girdileri de alan modeller.
- Veri füzyonu (data fusion): farklı türdeki ya da biçimdeki verileri bir araya getirme.
- Otokodlayıcı ile özellik çıkarımı: büyük veriyi daha düşük boyutlu bir temsile indirir. Otokodlayıcı iki bölümden oluşur: kodlayıcı (encoder) girdiyi düşük boyutlu bir temsile dönüştürür, kod çözücü (decoder) bu temsili yeniden orijinal girdiye dönüştürür. Bu temsil verinin önemli özelliklerini yakalar ve sonraki algoritmanın daha hızlı ve net sonuç vermesini sağlar.
- Transfer öğrenme: otokodlayıcının öğrendiği özellikleri başka görevlere aktarma.
- Normalizasyon, ince ayar ve hiperparametre ayarı; son sınıflandırıcı olarak CNN.

Grup, test verisinde %91 civarında bir doğruluk elde ettiklerini ve sonuçları literatürle karşılaştırılabilir kılmak için doğruluk ve F1 skorunu raporladıklarını söyler. Projenin amacı erken teşhis, erken tedavi planlaması ve kaynakların optimize edilmesidir; proje sağlık alanındaki kalkınma planı hedefleriyle ilişkilendirilir.

> **Ek bilgi (derste anlatılmadı):** Tıbbi sınıflandırmada sınıflar çoğu zaman dengesiz olduğu için yalnız doğruluk yanıltıcı olabilir; bu yüzden F1 skoru, duyarlılık (hasta olanı yakalama oranı) ve özgüllük de raporlanır. Birden çok kaynaktan veri birleştirildiğinde aynı hastanın verisinin hem eğitim hem test kümesine düşmemesi de sonucun güvenilirliği için önemlidir.

### 5.6 Hocanın geri bildirimi

Hoca bu grubun literatür taramasını dolu, slaytlarını ve anlatımını iyi bulur.

## 6. Geri bildirimlerden çıkan genel ilkeler

Dört sunumdan sonra hocanın yorumları, iyi bir proje önerisi ve sunumu için şu ilkelerde toplanır:

- Yöntem somut olmalıdır: veri kaynağı, model ve modelin görevi ile çıktısı açıkça yazılır. "Çeşitli uygulamalar", "sinir ağları" gibi genel ifadeler yetmez.
- Araştırma sorusu ve hipotez ayrı yazılır; hipotez sınanabilir ve mümkünse sayısal bir hedef içerir.
- Bağımsız ve bağımlı değişkenler açıkça ayrılır.
- Literatür taraması yalnız çalışmaları sıralamaz, onların eksiklerini ve önerinin bu eksiği nasıl kapattığını gösterir.
- Slaytlar az metin ve çok şekil ya da grafik içerir; okunmaz, anlatılır.
- Sunumda mimik, ses tonu ve anlatım da önemlidir; bu yüzden konuşanın kamerası açık olmalıdır.

## Örnek Sorular

**1.** (derste sözlü, 00:25:08) Veri toplama bölümünde "çeşitli mobil uygulamalardan ticari ve açık kaynaklı veri toplanacak" deniyor. Bu uygulamalar hangileri olabilir, veri nereden gelecek?

> **Cevap (derste verildi):** Bazı firmaların ve uygulamaların düzenli olarak paylaştığı güvenlik verileri kullanılacak; ayrıca mikroservis içeren bazı uygulamalarla anlaşılarak API'leri üzerinden daha önce yapılmış sızma testlerine ait veriler alınacak ve tek bir veri biçimine dönüştürülecek.

**2.** (derste sözlü, 00:25:20) Derin öğrenme kısmında hangi model kullanılacak?

> **Cevap (derste verildi):** Grup belirli bir model adı vermez; düğüm ve gizli katman yapısı, başlangıç değerleri ve çekirdek ayarlarıyla oynayarak kendi optimizasyonlarını yapacaklarını söyler. Hoca bu cevabın ve yöntemin genel kaldığını belirtir.

**3.** (derste sözlü, 00:26:47) Modelin çıktısı ne olacak, görevi ne? Sınıflandırma mı?

> **Cevap (derste verildi):** Model bir öngörü (forecast) benzeri çıktı verecek: hangi oranda ve hangi yönden saldırı olabileceğini bildirecek.

## Dersin Toparlaması

Bu derste dört grup, TÜBİTAK 1001 formatında hazırladıkları araştırma projesi önerilerini sundu: mobil uygulamalarda derin sinir ağlarıyla otomatik sızma testi, kullanıcı alışkanlıklarını öğrenen akıllı ev sistemleriyle enerji tasarrufu, RFID, BLE ve benzeri teknolojileri birleştiren kapalı alan konumlama sistemi ve farklı veri kaynaklarını birleştirip otokodlayıcı ve CNN kullanan kanser teşhis modeli. Sunumlar, dersin önceki haftalarında anlatılan proje önerisi bileşenlerinin (araştırma sorusu, hipotez, değişkenler, yöntem, iş paketleri, risk yönetimi, yaygın etki, bütçe) uygulamalı örnekleri oldu.

Hocanın geri bildirimleri iki noktada yoğunlaştı: yöntem bölümünün somut olması (hangi veri, hangi model, hangi çıktı) ve slaytların metinle doldurulmayıp yol gösterici olarak kullanılması. Literatür boşluğundan hipoteze açıkça geçen ve değişkenlerini tanımlayan öneri iyi örnek olarak öne çıktı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
