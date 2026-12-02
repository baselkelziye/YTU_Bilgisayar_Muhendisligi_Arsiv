# Ders 12 Genişletilmiş Notu: Proje Önerisi Sunumları: Vardiya Planlama, Akıllı Sulama, Akıllı Şehir Veri Platformu ve Matematik Başarısı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yapısı
- 2. Doğrusal Regresyonla Otomatik Vardiya Planlama Sistemi
- 3. IoT Tabanlı Akıllı Sulama Sistemi
- 4. Akıllı Şehirler İçin Veri Analizi Platformu
- 5. Meslek Lisesi Öğrencilerinin Matematik Başarısını Etkileyen Faktörler
- Dersin Toparlaması

## 1. Dersin Yapısı

Bu derste konu anlatımı yoktur. Kayıt bir Zoom oturumudur ve dönem boyunca hazırlanan proje önerilerinin sunumlarına ayrılmıştır. Her grup, dersin ödevi olarak hazırladığı bir TÜBİTAK 1001 araştırma projesi önerisini ekran paylaşarak sunar (ekrandan, 00:50:00). Bu oturumda dört grup sunum yaptı. Grubun her üyesi önerinin bir bölümünü anlattı; hoca sunumlar arasında kısa geri bildirim verdi.

Sunumlar, proje başvuru formunun bölümlerini izler: konu ve önemi, amaç ve hedefler, yöntem, iş paketleri ve iş-zaman çizelgesi, risk yönetimi, araştırma olanakları, yaygın etki ve bütçe. Bu yüzden ders, önceki haftalarda anlatılan proje önerisi yazımının uygulamalı bir tekrarı gibi okunabilir.

> **Hocanın vurgusu:** Sunumda konuşanın kamerası açık olmalıdır. Hoca ilk grubun sunumunda kameranın açılmasını istedi (00:04:25); sunum becerisi de değerlendirmenin bir parçasıdır.

## 2. Doğrusal Regresyonla Otomatik Vardiya Planlama Sistemi

### 2.1 Konu ve problem

Grubun konu slaytındaki tanım şudur (ekrandan, 00:05:00): "Vardiya tahminleme, perakende sektöründeki iş gücü yönetimini otomatikleştiren ve optimizasyonunu sağlayan bir yapay zeka tabanlı yazılım geliştirme projesidir."

Vardiya yönetim sisteminde her gün için kaç vardiya olacağı belirlenir ve o sayıda personel grubu oluşturulur. Grup, bu işin perakende sektöründe çoğu zaman mağaza müdürü tarafından elle yapıldığını anlattı: müdür her hafta bir vardiya yazılımında personeli tek tek atar. Bu hem uzun bir emek ister hem de birçok faktörü aynı anda göz önünde bulundurmayı gerektirir.

Grup elle planlamanın üç zorluğunu sıraladı:

- **Tarihsel veriye dayalı elle planlamanın sınırları:** örneğin bayram dönemi için vardiya planlayan müdür, geçmiş bayram dönemlerinin verisine bakarak plan yapar. Bu iş gücü kaybına yol açar ve verimliliği düşürür.
- **Değişen müşteri talebine ve personel durumuna uyum zorluğu:** müşteri trafiği saate ve mağazanın konumuna göre değişir; bu dalgalanmayı tahmin etmek zordur.
- **Optimizasyon eksikliği:** örneğin pazartesi günü en çok satışın 15.00-17.00 arasında yapıldığını düşünelim. Müdür bunu öngöremezse o saatlerde personel yetersiz kalır, plan verimsiz olur.

### 2.2 Hedef ve beklenen faydalar

Grubun hedefi, mağaza kapasitesi, müşteri yoğunluğu, personelin görev tanımları ve ziyaretçi sayısı gibi kısıtları dikkate alarak hızlı ve kolay bir vardiya planı hazırlamaktır. Böylece müşteri memnuniyetinin, satışların ve personel memnuniyetinin artması beklenir.

Otomatik vardiya tahminleme sisteminin faydaları dört başlıkta sayıldı:

- **Verimlilik ve maliyet tasarrufu:** doğru zamanda doğru çalışanın görevlendirilmesiyle üretim artar, israf azalır; fazla mesai ve iş gücü eksikliğinden doğan maliyetler düşer.
- **Müşteri memnuniyeti ve satış:** daha hızlı ve tutarlı hizmet müşteri memnuniyetini ve sadakatini artırır.
- **Personel planlamasının iyileşmesi:** çalışanların tercihleri planlamaya dahil edilebilir; iş-yaşam dengesi motivasyonu ve bağlılığı artırır.
- **Dinamik planlama:** plan sabit kalmaz, talepteki dalgalanmalara ve değişen koşullara göre güncellenir.

### 2.3 Sistemin uygulanması

Uygulama slaytında üç adım vardır (ekrandan, 00:10:00):

- Bir otomatik vardiya tahminleme sistemi seçme ve kurma
- Sistemin mevcut vardiya planlama sistemleriyle entegrasyonu
- Sistemin izlenmesi ve optimize edilmesi

Sistem seçiminde işletmenin ihtiyaçları, verinin kalitesi ve güncelliği, kullanıcı dostu bir arayüz, kurumsal kaynak planlama (ERP) ve müşteri ilişkileri yönetimi (CRM) gibi sistemlerle entegrasyon <!-- BELİRSİZ: Altyazıda "USP sistemi" geçiyor; büyük olasılıkla ERP kastediliyor. --> ve kullanıcı eğitimi gibi destek hizmetleri göz önüne alınır. Kurulumda veri toplama (ör. hava durumu ve geçmiş vardiya verisi), verinin işlenmesi ve modelleme yapılır. Entegrasyon doğru ve güvenli olmalıdır; personel bilgisinin tutulduğu sistemler de buna dahildir. İzleme aşamasında geri bildirimler, performans göstergeleri ve yeni veriler sisteme sürekli eklenir.

### 2.4 Doğrusal regresyonun rolü

Grup, doğrusal regresyonu geçmiş satış verisini ve diğer faktörleri kullanarak satış talebini tahmin eden bir istatistiksel yöntem olarak tanıttı. Tahmin edilen satış, mağazaya ne kadar personel gerektiğini belirlemekte kullanılır. Böylece mağazanın en yoğun saatlerde yeterli personeli olur; özel günler ve pazarlama kampanyaları gibi olaylara nasıl tepki verileceği planlanabilir; tam zamanlı ve yarı zamanlı personelin satışa etkisi incelenebilir. Grup, yöntemin fazla personel israfını önleyerek maliyet tasarrufu sağladığını, müşterinin bekleme süresini ve sıra oluşumunu azalttığını belirtti.

Modeli etkileyen faktörler olarak mağaza konumu, mevsim, özel günler ve mağazanın yoğun saatleri sayıldı.

> **Ek bilgi (derste anlatılmadı):** Çoklu doğrusal regresyon, bağımlı değişkeni (burada satış ya da personel ihtiyacı) bağımsız değişkenlerin doğrusal birleşimi olarak modeller: $y = \beta_0 + \beta_1 x_1 + \dots + \beta_k x_k + \varepsilon$. Katsayılar genelde en küçük kareler yöntemiyle, hata kareleri toplamını en küçük yapacak biçimde kestirilir. Mevsim ya da özel gün gibi kategorik faktörler modele kukla (0/1) değişkenlerle girer.

### 2.5 İş paketleri

Grubun yöntem slaytındaki iş paketleri şunlardır (ekrandan, 00:15:00):

| No | İş paketi ve alt işler |
|---|---|
| İP1 | Veri Toplama ve İşleme |
| 1.1 | Geçmiş satış verilerini toplama ve işleme |
| 1.2 | Hava durumu ve özel gün verilerini toplama ve işleme |
| 1.3 | Anket ve görüşmelerden veri toplama |
| 1.4 | Verileri analiz etme ve hazırlama |
| 1.5 | Haftalık / saatlik ziyaretçi sayısı veri analizi |
| İP2 | Makine Öğrenmesi Modeli Geliştirme |
| 2.1 | Farklı algoritmaları deneme ve değerlendirme |
| 2.2 | En iyi modeli seçme ve optimize etme |
| İP3 | Optimizasyon Modeli Geliştirme |
| 3.1 | Matematiksel programlama modelini geliştirme |
| 3.2 | Modelin doğruluğunu ve performansını test etme |
| İP4 | Pilot Uygulama |
| 4.1 | Pilot mağazalarda sistemi uygulama |
| 4.2 | Verileri toplama ve analiz etme |
| İP5 | Değerlendirme ve Raporlama |
| 5.1 | Sonuçları analiz etme ve raporlama |
| 5.2 | Projenin bulgularını sunma |
| İP6 | Sistemin Mağazalara Dağıtımı |
| 6.1 | Sistemi mağazalara kurma ve konfigüre etme |
| 6.2 | Kullanıcı eğitimi |
| 6.3 | Kullanıcı rehberleri ve eğitim materyalleri hazırlama |
| İP7 | Sistemin Desteklenmesi ve İzlenmesi |
| 7.1 | Sistem hatalarını düzeltme ve performansı izleme |
| 7.2 | Sistemin sürekli iyileştirilmesi |

Anlatımda pilot uygulamanın önemi öne çıktı: geliştirilen model önce birkaç pilot mağazada gerçek veriyle doğrulanır ve performansı değerlendirilir; ancak bundan sonra diğer mağazalara yaygınlaştırılır. Son aşamada sistemin kullanımına destek verilir, hatalar ve güncellemeler yönetilir.

### 2.6 Kazanımlar

Grup projenin kazanımlarını şöyle sıraladı: daha dengeli ve öngörülebilir vardiya düzeni, iş gücünün daha etkin kullanılması ve operasyonel verimliliğin artması, müşteri hizmet seviyesinin yükselmesi, talep değişikliklerine ve beklenmedik durumlara hızlı yanıt verebilme ve vardiya planlamanın veri odaklı hâle gelmesi.

## 3. IoT Tabanlı Akıllı Sulama Sistemi

### 3.1 Akıllı tarım neden önemli?

Grubun slaytındaki gerekçe şudur (ekrandan, 00:20:00): tarıma elverişli toprakların giderek azalması ve tarıma ilgi duyan kitlenin küçülmesi tarım sektörünü olumsuz etkileyen başlıca faktörlerdir; tarımsal su kaynaklarının kısıtlılığı ve insan gücünün daha verimli kullanılma ihtiyacı da tarımda verimliliği artırmanın önemini gösterir.

Grup, bu nedenlerle eldeki toprak ve su kaynaklarını en iyi biçimde kullanmak için yeni teknolojilere ihtiyaç olduğunu, akıllı tarımın gelecekte gıda güvenliği ve sürdürülebilirlik için kritik bir rol oynayacağını savundu. Odaklandıkları sorun sulama sistemlerinin verimsizliğidir: sulama öncesinde bitkinin ne kadar suya ihtiyaç duyduğu tahmin edilebilir, ama sulama sürerken gerektiğinde müdahale etmek zordur; elle ya da otonom uzaktan sulama kontrolü yoktur.

Akıllı tarımın avantajları olarak şunlar sayıldı:

- Sensör teknolojileri ve veri analitiğiyle üretim süreçleri daha etkin izlenir; verim ve ürün kalitesi artar.
- Akıllı sulama su israfını önler ve çevresel sürdürülebilirliği artırır.
- Otomatikleştirilmiş ekipman iş gücü maliyetini düşürür.
- Veri odaklı yaklaşım karar alma süreçlerini iyileştirir ve tarımsal riskleri azaltır.

### 3.2 Projenin amacı

Projenin amacı, arazi sahibinin ya da çiftçinin araziye gitmeden bir mobil uygulama üzerinden o günkü hava sıcaklığını, topraktaki su miktarını ve güneş ışığını izleyebileceği, buna göre sulama sistemini otonom ya da elle kontrol edebileceği bir sistem tasarlamaktır. Böylece su kaynaklarının daha etkin kullanılması, yaşlı tarım işçilerinin arazideki yükünün azalması, ürün miktarı ve kalitesinin artması hedeflenir. Grup ayrıca kayıt düzeni oluşturarak daha iyi kararlar alınmasını ve gübre ile ilaç gibi kimyasalların kullanımının azaltılmasını amaçladıklarını söyledi.

### 3.3 İş-zaman çizelgesi

Grubun iş-zaman çizelgesi 36 aylıktır (ekrandan, 00:25:00). Her paketin projenin başarısındaki önemi yüzde olarak verilmiştir:

| No | İş paketi | Başarıdaki önemi (%) | Aylar |
|---|---|---|---|
| 1 | Kapsam belirlenmesi, literatür araştırması ve elektronik malzemelerin araştırılması ve temini | 15 | 1-9 |
| 2 | Donanım ekipmanlarının testleri ve NodeMCU ile gömülü yazılımların oluşturulması | 15 | 8-22 |
| 3 | Sistemin internet ve aplikasyon ortamında verilerinin görünür sağlanması | 20 | 17-31 |
| 4 | Bütün sistemin bir araya getirilerek projenin bitirilmesi | 30 | 25-34 |
| 5 | Raporlama | 20 | 28-36 |

Yüzdelerin toplamı $15+15+20+30+20 = 100$'dür. Paketlerin aylarının üst üste binmesi, bir paket bitmeden sonrakinin başlayabildiğini gösterir; örneğin donanım testleri literatür araştırmasının son iki ayında başlar.

Anlatıma göre ilk adımda projenin hedefleri ve kısıtları netleştirilir, gereksinimler belirlenir ve proje planı oluşturulur. Literatür araştırmasında benzer projelerde kullanılan teknolojiler, yöntemler ve bulgular incelenir. Sensörler, kontrol sistemleri ve diğer elektronik bileşenler dikkatle seçilip uygun tedarikçiden temin edilir. Donanım testleri ve gömülü yazılım adımında donanımın uyumluluğu ve yazılımın istenen işlevselliği sınanır. Verinin internet ve uygulama ortamında görünür hâle getirilmesi, son kullanıcıyla etkileşimi sağlayan adımdır. Entegrasyonda donanım ve yazılım birleştirilir; son aşamada elde edilen veriler, testler, karşılaşılan zorluklar ve sonuçlar raporlanır.

### 3.4 Kullanılan donanım

Grup sistemde kullanılacak bileşenleri şöyle tanıttı:

- **NodeMCU:** Wi-Fi bağlantısı olan bir mikrodenetleyici kartı. Sensörlerden gelen veriyi toplar, kablosuz olarak buluta aktarır ve uzaktan sulama kontrolünde kullanılır.
- **Arduino Nano:** küçük bir mikrodenetleyici kartı. Sensörlerden veri toplar ve motorları kontrol eder.
- **Toprak nem sensörü:** toprağın nem seviyesini ölçer; böylece ne kadar su verileceği belirlenir, aşırı ya da yetersiz sulama önlenir.
- **DHT11 sıcaklık ve nem sensörü:** havanın sıcaklığını ve nemini ölçer.
- **16x2 LCD ekran:** sensör verilerini ve kontrol talimatlarını metin olarak gösterir, kullanıcıya yerinde geri bildirim verir.

Ayrıca mikrodenetleyiciler arasında seri veri haberleşmesi yapıldığı söylendi. <!-- BELİRSİZ: Seri haberleşme için anılan bileşenin adı altyazıda kesik (00:27:43) ve karede görülmedi. -->

Elektronik tasarımda sensörlerin ve mikrodenetleyicilerin yerleşimi ve montajı planlanır, güç beslemesi ve elektriksel bağlantılar belirlenir. Yazılım tarafında ekibin yeteneklerine göre ortak bir programlama dili seçilir; mikrodenetleyici yazılımı kodlanır, cihazın ağ üzerinden haberleşmesi için ağ yazılımı geliştirilir ve bulut entegrasyonu yapılır. Son adım test ve doğrulamadır.

### 3.5 Uygulama arayüzü

Grup, mobil uygulama için bir prototip arayüz gösterdi (ekrandan, 00:30:00). "Akıllı Sulama" başlıklı ekranda dört gösterge vardır: sıcaklık (örnekte 24 °C), hava nemi (%52), toprak nemi (%61) ve ışık (%18). Altta bir toprak nem grafiği bulunur; grafik canlı, 1 saat, 6 saat, 1 gün, 1 hafta, 1 ay ve 3 ay aralıklarında görüntülenebilir. Grup, bu grafiğin toprak nemindeki zaman içindeki değişimi göstererek sulama kararlarının daha bilinçli verilmesini sağlayacağını söyledi.

### 3.6 Bütçe, riskler ve beklenen sonuçlar

Maliyet çizelgesinde makine ve teçhizat, sarf malzemesi, hizmet alımı ve diğer giderler kategoriler hâlinde listelenmiştir; finansman kaynakları TÜBİTAK'tan talep edilen katkı ve öneren kuruluş katkısıdır. <!-- BELİRSİZ: Bütçe tablosu karede görülmedi; altyazıda toplam maliyet yaklaşık 297 bin TL olarak geçiyor, değer kareyle doğrulanmadı. -->

Grup iki risk üzerinde durdu:

- **Yüksek maliyet:** kısıtlı bütçeyle çalışan tarım işletmeleri için engel olabilir. Önlem olarak dünyada benzer sorunlarla karşılaşmış projelerin incelenmesi, maliyeti düşüren tekniklerin öğrenilmesi önerildi.
- **Yazılım entegrasyonu:** farklı yazılımların, kullanılan donanım ve sensörlerle uyumlu çalışması için entegrasyonun dikkatle planlanması gerekir.

Beklenen sonuçlar su tasarrufu ve verimlilik, kullanıcı kolaylığı ve uzaktan erişim, gelecekteki iyileştirmeler ve sistem performansının değerlendirilmesidir.

## 4. Akıllı Şehirler İçin Veri Analizi Platformu

### 4.1 Projenin tanımı

Grup, şehirlerde toplanan farklı veri kaynaklarını analiz ederek daha yaşanabilir, sürdürülebilir ve verimli şehirler oluşturmayı amaçlayan bir platform önerdi. Platform sensörlerden, kameralardan, trafik sistemlerinden, sosyal medyadan ve diğer kaynaklardan gelen veriyi raporlar; şehir yöneticilerinin daha bilinçli karar almasına ve hizmetleri optimize etmesine yardım eder.

### 4.2 Akıllı şehir dönüşümü yol haritası

Yol haritası slaytında altı aşama ve her aşamanın alt başlıkları vardır (ekrandan, 00:35:00):

| Aşama | Alt başlıklar |
|---|---|
| Akıllı şehir ekosistemine entegrasyon | Stratejinin oluşturulması; finans kaynaklarının belirlenmesi; ekosisteme entegrasyon |
| Dönüşüm için kurumsal kapasitenin artırılması | Sistem altyapısı; veri altyapısı; insan kaynakları |
| Dönüşüm kararlarının alınması | Sektörler; bileşenler; hizmetler |
| Dönüşüm için kolaylaştırıcı ve yönlendirici ortam oluşturulması | Teknolojiler; standartlar; riskler/çözümler; yerel bilgi sistemleri; ulusal bilgi sistemleri |
| Kentsel hizmetlerin dönüşümünün sağlanması | İnovasyon; projeler, çözümler, uygulamalar; ulusal sistemlere entegrasyon |
| İzleme, değerlendirme, raporlama | Merkezi ve yerel yönetim hizmetlerinin değerlendirilmesi; akıllı şehir endeksinin ve yaşam kalitesi endeksinin oluşturulması; ulusal endekslere entegrasyon |

Grup, ilk aşamada şehirde zaten var olan sistemlerin platforma entegre edileceğini, stratejik planlama ve finansmanın kritik olduğunu, yerel yönetimlerle (ör. belediyeler) birlikte çalışılacağını söyledi. Nihai amaç sonuçların akıllı şehir ve yaşam kalitesi endeksleriyle ölçülebilmesidir.

### 4.3 Uygulama alanları

- **Ulaşım optimizasyonu:** trafik ışıklarının senkronizasyonundan toplu taşıma rotalarının optimizasyonuna kadar yöntemlerle trafik akışı iyileştirilir; tıkanıklık, seyahat süresi ve hava kirliliği azalır.
- **Kamu güvenliği:** kolluk kuvvetlerinden alınan verilerle suç modelleri analiz edilir, olası suç bölgeleri belirlenir ve devriye kaynaklarının dağıtımı için bir raporlama ve pano aracı sunulur.
- **Enerji tasarrufu:** enerji tüketimi analiz edilerek optimize edilmiş bir enerji planı çıkarılır.
- **Atık yönetimi:** atık toplama rotaları optimize edilir, geri dönüşüm oranı artırılır, yönetim maliyeti düşer.

### 4.4 Platformun özellikleri

Grup platform özelliklerini üç başlıkta inceledi:

- **Bağlantı:** veri kaynaklarından sürekli canlı veri akışı; bu, sorunlara hızlı tepki vermeyi ve altyapının etkili yönetilmesini sağlar.
- **Sürdürülebilirlik:** enerji kaynakları, enerji tüketimi, sera gazı emisyonları, su kaynakları, atık yönetimi ve çevre dostu şehir başlıkları. Kaynakların verimli kullanılması ve atık yönetiminin iyileşmesi sera gazı emisyonunu düşürür.
- **Yaşam kalitesi** (ekrandan, 00:40:00): toplu taşıma, temiz hava, düşük suç oranı, düşük çevre kirliliği, yüksek ekonomik kazanç, artan yaşam kalitesi.

Karar destek sistemleri bölümünde akıllı şehir kavramının akıllı yönetim, akıllı insanlar, akıllı ekonomi ve akıllı çevre gibi alanlardan oluştuğu anlatıldı. Örnek uygulamalar olarak yenilenebilir kaynaklarla bireysel ve ortak elektrik üretimi, entegre güvenlik sistemleri, trafik yoğunluğuna göre geçişi düzenleyen ışıklar, akıllı kavşaklar, akıllı sulama ve akıllı atık yönetimi sayıldı.

### 4.5 Amaç ve hedefler

Projenin amacı toplanan veriyi analiz ederek anlamlandırmak ve kentsel süreçlerin nasıl iyileştirilebileceğine dair çıktılar üretmektir. Dört hedef tanımlandı:

- **Veri entegrasyonu:** şehir yönetim sistemleri, halka açık kaynaklar, trafik yönetim sistemi, dijital ve operasyon sistemleri, meteoroloji ve güvenlik verilerini birleştiren bir veri depolama çözümü.
- **Gerçek zamanlı veri işleme:** anlık karar ihtiyacına cevap vermek; örneğin trafik yoğunluğu tespit edilince alternatif yollara yönlendirme, bir yangında ilgili birimlere hızla bildirim.
- **Analitik modüller:** enerji tüketimi, trafik akışı ve ısınma ihtiyacı gibi belirli alanlara özel derin analiz.
- **Kullanıcı dostu arayüz** (ekrandan, 00:45:00): şehir yöneticileri ve vatandaşlar için kolay erişim, panolarla canlı takip ve karar destek personeli. Konunun uzmanı olmayan birinin bile grafiklerden anlam çıkarabilmesi amaçlanır.

### 4.6 Toplumsal ve ekonomik etkiler, güvenlik

Toplumsal etki olarak daha temiz bir çevre, daha az trafik sıkışıklığı, daha iyi toplu taşıma organizasyonu ve elektrik kesintilerinin daha iyi planlanması sayıldı. Grup, planlı işleyen bir şehirde insanların daha mutlu olacağını savundu.

Ekonomik etki olarak trafikte harcanan zaman ve yakıt, enerji ve su israfının azalması öne çıkarıldı. Örnek olarak su şebekesindeki bir sızıntının merkezi bir izleme ekibi tarafından uzaktan tespit edilip o bölgedeki suya uzaktan müdahale edilmesi verildi. Trafik optimizasyonunda da sıkışma öngörülen noktalar için önceden alternatif rotalar üretilebilir.

Grup son olarak güvenlik riskine değindi: veriler devlet kurumlarından ya da yetkili kuruluşlardan canlı olarak çekileceği için kişisel bilgilerin sızmaması gerekir. Ayrıca su şebekesi gibi uzaktan müdahale edilebilen bir altyapı dışarıdan saldırıya açık olursa sabotaj için kullanılabilir; bu yüzden güvenlik ayrı ve önemli bir çalışma gerektirir.

## 5. Meslek Lisesi Öğrencilerinin Matematik Başarısını Etkileyen Faktörler

### 5.1 Amaç

Son grup, meslek lisesi öğrencilerinin matematik başarısı ile bu başarıyı etkileyen faktörler arasındaki ilişkiyi inceleyen bir araştırma projesi sundu. Matematik bilimden finansa ve mühendisliğe kadar birçok alanı etkiler; birçok öğrenci için zorlayıcıdır ve stres yaratabilir. Projenin amaçları şunlardır:

- Başarıyı etkileyen faktörleri ve aralarındaki ilişkiyi anlamak.
- Kaynak tahsisi, müfredat tasarımı, destek programları, öğretmen eğitimi, teknoloji entegrasyonu ve değerlendirme-geri bildirim gibi alanlarda etkili politikalar geliştirmeye katkı sağlamak.
- Faktörleri sistematik olarak belirlemek: önce kapsamlı bir literatür taraması, sonra öğrencilerden, öğretmenlerden ve ilgili taraflardan anket ve görüşmelerle veri toplama, istatistiksel ve nitel analiz, ardından uzman doğrulaması.

### 5.2 Araştırma tasarımı

Yöntem slaytı üç bölümden oluşur (ekrandan, 00:55:00):

- **Araştırma tasarımı:** araştırma, belirli bir zamanda meslek lisesi öğrencilerinin matematik başarısı ile onu potansiyel olarak etkileyen faktörler arasındaki ilişkiyi değerlendirecektir.
- **Bağımlı ve bağımsız değişkenler:** bağımlı değişken meslek lisesi öğrencilerinin matematik başarısıdır. Bağımsız değişkenler öğrencinin demografik özellikleri (yaş, cinsiyet), öğrenme stratejileri, öğretim yöntemleri, okul kaynakları ve aile faktörleri gibi etmenlerdir.
- **Veri toplama araçları:** nicel veriler anketlerle toplanacak, matematik başarısını ölçmek için standart testler kullanılacaktır. Nitel veriler odak grupları ve derinlemesine mülakatlarla elde edilecek, faktörlerin öğrenci deneyimi üzerindeki etkisini daha ayrıntılı incelemeye olanak tanıyacaktır.

Anlatımda araştırma amacının net tanımlanıp hipotezlerin buna göre kurulacağı, hedef kitlenin meslek lisesi öğrencileri olduğu ve örneklem büyüklüğü ile örnekleme yönteminin belirleneceği söylendi. Nicel veriler ilişkisel (korelasyonel) analiz, doğrusal regresyon ve faktör analizi gibi istatistiksel yöntemlerle değerlendirilecektir. Ön çalışma ve fizibilite aşamasında benzer araştırmalardan ve literatür taramasından elde edilen bilgi, veri toplama sürecine rehberlik edecektir.

> **Ek bilgi (derste anlatılmadı):** Bir tasarımda bağımlı değişken açıklanmak istenen sonuç, bağımsız değişkenler onu açıklaması beklenen etmenlerdir. Belirli bir zamanda bir kez ölçüm yapılan bu tür tasarım kesitsel (ilişkisel) bir tasarımdır; değişkenler arasındaki ilişkiyi gösterir ama tek başına neden-sonuç ilişkisini kanıtlamaz. Faktör analizi, çok sayıda anket maddesini daha az sayıda gizil boyutta toplamak için kullanılır.

### 5.3 İş paketleri

Grup projeyi beş iş paketine böldü.

**İş paketi 1, araştırma tasarımı:** araştırma soruları belirlenir; bu sorular öğrencilerin matematiğe yönelik tutumları ve bu tutumları etkileyen faktörler hakkında bilgi verecektir. Soruları yanıtlamaya en uygun ve geçerli yöntemler seçilir. Araştırma sorularının ve hipotezlerin net olması başarı ölçütüdür. Ara çıktı, öğrencilerin matematiğe yönelik tutumları üzerine ayrıntılı bir teknik rapor ve analiz sonuçlarıdır.

**İş paketi 2, veri toplama** (ekrandan, 01:00:00): bu paket kapsamında öğrencilerin demografik özellikleri, öğrenme stratejileri, öğretim yöntemleri ve sosyo-ekonomik durumları gibi faktörleri içeren veri toplanması hedeflenir. Veri toplama, nicel ve nitel verilerin birlikte kullanıldığı karma bir metodoloji izler. Yapılacak işler:

- Anket sorularının tasarlanması ve geliştirilmesi
- Anket formunun düzenlenmesi ve görsel tasarımının yapılması
- Anketin geçerliliğinin ve güvenirliğinin test edilmesi
- Anket formları ve diğer veri toplama araçlarının hazırlanması
- Veri toplama araçlarının test edilmiş ve onaylanmış olması
- Katılımcılarla iletişim ve randevu planı

Başarı ölçütü, anket formlarının katılımcılarla denenip güvenilir ve geçerli sonuç verdiğinin, araçların anlaşılır ve kolay kullanılır olduğunun gösterilmesidir.

**İş paketi 3, veri analizi yöntemlerinin belirlenmesi:** önce nicel veriler için istatistiksel analiz yöntemleri, ardından nitel verilerin analiz yöntemleri belirlenir; analiz için gereken yazılımlar seçilip hazırlanır. Başarı ölçütü, nicel ve nitel verilerin araştırma sorularını yanıtlamaya uygun olduğunun ve yöntemlerin doğruluğunun belirlenmesidir.

**İş paketi 4, bulguların yorumlanması ve raporlanması:** veriler anlamlı biçimde yorumlanır, sonuçlar sağlam bir temele oturtulur. Bulguların raporlanması ve sunumların hazırlanması bu paketin en kritik görevleridir. Hedef kitleler belirlenir, onlara uygun iletişim stratejileri ve sunum materyalleri hazırlanır.

**İş paketi 5, süreç değerlendirmesi ve iyileştirme:** projenin başından sonuna kadar geçen süreç incelenir; hedeflere zaman çizelgesine uyularak ulaşılıp ulaşılmadığı kontrol edilir, proje ekibinin performansı analiz edilir. Bu değerlendirme gelecek projelerde eksiklerin giderilmesi için de kullanılır.

### 5.4 Risk yönetimi

Grup, bazıları her proje için geçerli olan ve projenin her aşamasında karşılaşılabilecek riskleri ve önlemlerini anlattı. Risk slaytında her risk bir önlemle eşlenir (ekrandan, 01:05:00):

| Risk | İlgili süreç | Açıklama | Önlem (B planı) |
|---|---|---|---|
| Katılımcıların ilgisizliği | Veri toplama sürecinin planlanması ve koordinasyonu | Katılımcıların anketlere ya da mülakatlara isteksizlik göstermesi, veri toplamanın zorlaşması | Katılımcıları proje hakkında daha fazla bilgilendirmek ve motive etmek için iletişim stratejisini güçlendirmek |
| Veri kaybı | Veri toplama araçlarının geliştirilmesi | Veri toplama aşamasında teknik sorunlar nedeniyle veri kaybı | Veri yedekleme sistemlerinin oluşturulması ve verinin düzenli olarak yedeklenmesi |

<!-- BELİRSİZ: Veri kaybı önleminin ortası karede logo arkasında kalıyor; "düzenli olarak" ifadesi anlatımdan tamamlandı. -->

Grup, katılımcı ilgisizliğini en büyük risk olarak gördü: projenin temel verisi anketten gelir; katılımcı sayısı az kalırsa küçük bir kitleyle yapılan analiz geneli temsil etmez. Veri kaybında ise proje en başa döner; yedekleme temel önlemdir, gerekirse profesyonel destek alınabilir.

Slaytın devamında iki risk daha anlatıldı:

- **Analiz sürecinde beklenmeyen zorluklar:** seçilen analiz yöntemi veri kümesine uymayabilir ya da kullanılan araçlar onu desteklemeyebilir. Önlem, iki üç alternatif analiz yönteminin hazır tutulup sırayla denenmesi ve gerekirse teknik destek alınmasıdır.
- **Proje ekibinin dağılması:** veri toplamak için çok insan gücü gerekir. Önlem, görevlerin tek kişiye değil ikili ya da üçlü gruplara verilmesi ve her aşamada dokümantasyon tutulmasıdır; böylece bir üye ayrılsa da iş yedeklenmiş olur.

### 5.5 Araştırma olanakları

Veri için meslek liselerindeki öğretmenlerle iletişim kurulup anketler uygulanabilir; çevrim içi anket araçlarıyla süreç hızlandırılabilir. Bilimsel veri tabanlarında bu konuda hazırlanmış tutum ölçekleri ve öğrenme güçlükleri üzerine araştırmalar vardır; literatür taraması bunlar üzerinden yapılabilir. Akademisyenlerden ve branş öğretmenlerinden uzman görüşü alınarak sorular birlikte hazırlanabilir ve projenin değerlendirilmesinde onların rehberliğinden yararlanılabilir.

### 5.6 Yaygın etki ve öngörülen çıktılar

Öngörülen çıktılar slaytı şöyledir (ekrandan, 01:10:00):

- Projenin bulgularını içeren en az bir akademik makale veya bildiri: proje sonuçlarının derlenmesinden sonra 6-12 ay.
- Meslek lisesi öğrencilerinin matematik başarısını artırmaya yönelik eğitim materyalleri veya rehberlerin oluşturulması: proje tamamlandıktan sonra 12-18 ay.
- Proje kapsamında çalışan araştırmacıların veya öğrencilerin, matematik başarısını etkileyen faktörler üzerine tezler hazırlaması: proje sürecinin sonunda. <!-- BELİRSİZ: Bu maddenin süresi karede logo arkasında kalıyor; yalnız "24-" başlangıcı okunuyor. -->

Sunumu yapan öğrenci, projenin en önemli katkısının sorunun nerede yoğunlaştığını göstermek olacağını söyledi: öğrencilerin başarısızlığı aileden mi, beslenmeden mi, tutumdan mı kaynaklanıyor? Bu bağlamda uluslararası ölçme ve değerlendirme araştırmalarına (TIMSS ve PISA) değinildi ve meslek liselerinde matematik başarısının dünya genelinde de düşük kaldığı belirtildi.

> **Ders sonrası not:** Sunumda TIMSS'in dört yıllık bir döngüyle yapıldığı ve beşinci-sekizinci sınıfları kapsadığı söylendi. TIMSS büyük olasılıkla dört yılda bir, 4. ve 8. sınıf düzeylerinde uygulanır; PISA ise 15 yaş grubundaki öğrencileri ölçer.

Sonuçların yalnız akademide kalmaması, okullarda toplantılar ve sunumlarla öğrenci ve öğretmenlere aktarılması, çevrim içi toplantılar, sosyal medya materyalleri ve eğitim fuarlarıyla devlet ve özel okullara ulaştırılması önerildi.

Oluşması öngörülen etkiler zaman ufkuna göre verildi: bir yıl içinde başarının artmasıyla eğitimdeki eşitsizliklerin azalması (grup bunun kısa vade için iddialı olduğunu kabul etti) <!-- BELİRSİZ: Altyazıda "eğitim değişikliklerinin azalması" geçiyor; "eşitsizlik" okuması tahmindir. -->, iki yıl içinde iş gücü piyasasına daha donanımlı bireylerin katılması, üç yıl içinde yetenekli gençlerin yetişmesiyle bilimsel ve teknolojik gelişmeye katkı. Grup, mekanik sistemlerin yerini mekatronik ve programlanabilir sistemlere bıraktığı bir dönemde teknisyenlerin bile daha üst düzey bilgiye ihtiyaç duyduğunu, matematik okuryazarlığının bu yüzden önemli olduğunu savundu.

> **Hocanın vurgusu:** Hoca bu grubun anlatımı için slaytları okumadan gerçekten anlattıklarını ve bunun iyi olduğunu söyledi (01:14:39).

## Dersin Toparlaması

Bu derste dört grup, dersin proje önerisi ödevini sundu. Öneriler farklı alanlardan gelse de aynı iskeleti izledi: bir problem ve gerekçesi, ölçülebilir amaç ve hedefler, bir yöntem, aylara yayılmış ve başarıya katkı yüzdeleri verilmiş iş paketleri, her riske bir B planı eşleyen risk tablosu ve zaman ufkuyla verilmiş çıktılar. Vardiya planlama önerisi doğrusal regresyonla bir tahmin problemini, akıllı sulama önerisi bir donanım-yazılım geliştirme sürecini, akıllı şehir önerisi bir veri entegrasyonu ve analitik platformunu, matematik başarısı önerisi ise bağımlı ve bağımsız değişkenleri, nicel ve nitel veri toplama araçlarını ve istatistiksel analizi açıkça ayıran bir sosyal bilim araştırma tasarımını örnekledi.

Bu sunumlardan çıkan temel ders, bir proje önerisinde yöntemin, iş planının ve risklerin somut ve ölçülebilir yazılması; pilot uygulama ve anketin geçerlik-güvenirlik testi gibi doğrulama adımlarının plana baştan konması ve sunumda slaytın okunmadan anlatılmasıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
