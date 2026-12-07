# Ders 6 Genişletilmiş Notu: Araştırma Projesi Önerisi Sunumları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi
- 2. Sunum 1: Yapay zekâ destekli görüntü işleme platformu
- 3. Sunum 2: Finansal işlemlerde akıllı dolandırıcılık tespit sistemi
- 4. Sunum 3: IoT cihazları için güvenlik test sistemi
- 5. Sunum 4: Termal görüntüleme ile meyve-sebze çürümesinin erken tespiti
- 6. Sunum 5: Zihinsel gelişim bozuklukları için soru-cevap botu
- 7. Sunum 6: Olası İstanbul depreminde afet koordinasyonu
- 8. Sunum 7: WFAS veri seti ve CLIP modeliyle yüz sahteciliği tespiti
- 9. Hocanın genel geri bildirimleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin biçimi

Bu kayıt bir Zoom oturumudur. Hoca konu anlatmaz; gruplar dönem boyunca hazırladıkları araştırma projesi önerilerini ekran paylaşarak sunar. Öneriler TÜBİTAK proje başvuru formunun bölümlerine göre düzenlenmiştir: projenin amacı ve özgün değeri, literatür taraması, yöntem, proje yönetimi (iş paketleri, iş-zaman çizelgesi, risk yönetimi), araştırma olanakları, bütçe, projeden elde edilmesi öngörülen çıktılar ve öngörülen etkiler.

Bu derste yedi sunum yapılır. Her sunumun sonunda hoca kısa bir değerlendirme yapar; bazı sunumlardan sonra yöntem ya da literatür üzerine soru sorar. Bu not sunumları sunuluş sırasıyla verir; slaytta görülen tablo ve şemalar metne dökülmüştür.

## 2. Sunum 1: Yapay zekâ destekli görüntü işleme platformu

### 2.1 Amaç ve özgün değer

Grup, herkesin, hatta yazılım bilmeyen kullanıcıların da kendi görüntü işleme modelini eğitebileceği bir framework önerir. Piyasada bir görüntü işleme çözümü istendiğinde genellikle ek kamera ve donanım gerektiği için maliyet yüksektir. Önerilen platform yazılım ağırlıklı olduğu için maliyeti düşürmeyi amaçlar.

"Projenin amacı" slaytı (ekrandan, 00:05:00) şu noktaları sıralar:

- Nüfus ve sirkülasyonun yoğun olduğu yerlerde (fabrika, havalimanı, hastane, AVM, mağaza, otopark vb.) işletmelerin mevcut donanımlarına tam uyumlu entegrasyonla obje analizi (insan, araç vb.) yapmak; güvenlik ve diğer bütün aktiviteleri analiz eden anlık görüntü işleme, uyarı ve yapay zekâ çözümleri sağlamak. Çözümler makine öğrenmesi altyapısıyla oluşturulmuş modellerin üzerine giydirilmiş senaryolarla sağlanır.
- Amatör kullanıcılara hazır modellerle kendi senaryolarını sürükle-bırak mantığıyla oluşturma imkânı vermek; profesyonel kullanıcıların kendi modellerini optimize etmesine ve özel kod entegrasyonuna izin vermek; çalışmaları sabit bir framework ve platform altında toplamak.
- Servis ve platform altyapısıyla vatandaşlara ve işletmelere hizmet vermek.
- Donanım ağırlıklı, maliyetli çözümler yerine yazılım ve platform yapısıyla analiz, uyarı, öğrenme ve raporlama fonksiyonlarını tek altyapıda birleştirmek.
- OpenVINO gibi rakip platformlara göre esneklik sunmak; modüler yapısıyla akıllı şehir ve IoT entegrasyonuna uygun olmak.

Örnek kullanım olarak sosyal mesafe denetimi verilir: kullanıcı kendi verisini platforma aktarır, modelini eğitir ve aynı framework üzerinde çalıştırır. Platform CCTV kameralar ve DVR kayıtlarıyla çalışabilecektir.

### 2.2 Yöntem ve iş paketleri

Sistemin çekirdek mimarisi C++ ve Java üzerine kurulur; üzerine açılan SDK'lar (Python, Java, C++) ile hem profesyonel hem normal kullanıcı için kod yazılabilir hâle getirilir. Görüntüler grubun sunucularında işlenir ve sonuçlar kullanıcıya gösterilir.

Proje 18 ayda, dört iş paketiyle tamamlanacaktır:

| İş paketi | Önemi |
|---|---|
| 1. Sistem analizi ve veri toplama | %20 |
| 2. Dinamik çekirdek yazılım ve kullanıcı arayüzü platformu | %30 |
| 3. Yapay zekâ modelleri ve optimizasyon | %30 |
| 4. Saha performans ve fonksiyon testleri | %20 |

<!-- BELİRSİZ: Altyazıda 3. paketin oranı "bir paket olan ... yüzde otuz" diye bozuk geçiyor; toplamın %100 olması için 2. ve 3. paketin %30 olduğu varsayıldı. -->

- Birinci paket dört adımdır: ihtiyaç analizleri, önceki bilimsel çalışmaların incelenmesi, sistem gereksinimlerinin belirlenmesi ve ilk faz için test senaryolarının hazırlanması.
- İkinci paket beş adımdır (ekrandan, 00:10:00): platformun dinamik çekirdek yazılımının geliştirilmesi, sürükle-bırak mantığıyla web uygulaması ve kullanıcı ekranı, uyarı ve alarm fonksiyonları, raporlama modülü ve API entegrasyonu.
- Üçüncü paket beş adımdır: görüntü kalitesi düzeltme algoritmalarıyla kameraların uzak mesafe ve düşük ışıktaki performansının iyileştirilmesi, ardından test ve optimizasyon.
- Dördüncü paket üç adımdır: test senaryolarının sistem üzerinde uygulanması ve gerekli revizyonlar.

### 2.3 Riskler

İki ana risk görülür. Birincisi düşük kaliteli CCTV görüntüleridir; bu, model performansını düşürür. Tedbir olarak literatürde karşılığı olan çözünürlük ve kalite artırma yöntemleri uygulanabilir. İkincisi kamera sayısının çok olduğu alanlardır; aynı anda çok görüntü gelmesi aşırı yük, gecikme ve işlem maliyeti doğurur. Tersine, çok yüksek kaliteli görüntüler de işlem maliyetini artırdığı için gerektiğinde kaliteyi düşürmek bir çözümdür.

### 2.4 Çıktılar, etkiler ve bütçe

Ekonomik, ticari ve sosyal çıktıların proje bitiminden bir-bir buçuk yıl sonra, ekonomik etkilerin iki-üç yıl içinde ortaya çıkması beklenir. Platformun akıllı şehir teknolojilerine, iş güvenliğine ve denetime (iş güvenliği ihlali, sınır ihlali, kurala uymayanların tespiti) katkı sağlaması ve araştırmacıların model performanslarını izleyebileceği bir ortam sunması hedeflenir.

Toplam bütçe yaklaşık 402 bin TL'dir; bunun 312 bin TL'si makine ve teçhizat, kalanı hizmet alımıdır. Makine-teçhizat tablosunun ilk kısmı (ekrandan, 00:15:00):

| Adı / modeli | Kullanım gerekçesi | Teknik özellik | Bedel (TL) |
|---|---|---|---|
| NVIDIA | Sunucuya 3 adet takılarak farklı eğitim ve modellemeler üzerinde aynı anda çalışmak | NVIDIA Titan RTX veya Tesla V100 | 152.250 |
| Jetson Nano | Yapay zekâ algoritmalarını hızlı çalıştırma ve optimizasyon | 4 çekirdekli 64-bit ARM CPU, 4 GB LPDDR4 | 2.020 |
| Jetson Xavier NX | Modellerin farklı platformlardaki optimizasyonu | 384 çekirdekli NVIDIA GPU, 48 Tensor Core | 8.800 |
| Intel Neural Compute Stick 2 | Sunucuya bağlı olmadan iş istasyonlarında model denemesi | Intel Movidius Myriad X VPU, 4 GB | 2.420 |
| Edge TPU Dev Board | Modellerin farklı platformlardaki optimizasyonu | NXP i.MX 8M SoC, GC7000 Lite GPU, 1 GB LPDDR4 | 2.114 |

Ek olarak test ortamı için CCTV kameralar, macOS üzerinde deneme için Mac Mini ve sahada kullanılacak, ekran kartlı yüksek performanslı dizüstü bilgisayarlar sayılır. Hizmet alımında yeni teknolojilerin entegrasyonu için bir öğretim üyesinden akademik danışmanlık ve mali müşavir hizmeti vardır. Seyahat, bursiyer ve geçici personel gideri öngörülmez.

Hoca sunumu genel olarak beğenir, ama ilk slaytlarda çok fazla metin olduğunu söyler.

> **Hocanın vurgusu:** Slaytlardaki metin azaltılmalı, önemli noktalar tek tek madde olarak yazılmalı ve ayrıntılar sözlü anlatılmalıdır.

## 3. Sunum 2: Finansal işlemlerde akıllı dolandırıcılık tespit sistemi

### 3.1 Sistem ve hedefler

Önerilen sistem iki modülden oluşur: kural motoru ve davranış motoru. Kural tabanlı, gerçek zamanlı, dağıtık veritabanı temelli (veri ızgarası kullanan), akıllı ve öğrenebilen bir dolandırıcılık tespit sistemi olarak tanımlanır. Özgün değerleri, davranış modellemesi ile kural motorunu birleştirmesi, kurumların kendi kurallarını sisteme ekleyebilmesi ve dağıtık bir altyapı üzerine kurulmasıdır.

Amaç ve hedefler slaytı (ekrandan, 00:20:00):

- Dolandırıcılık faaliyetlerinin tespiti
- Dolandırıcılık faaliyetlerinin önlenmesi
- Kullanıcı alışkanlıklarının öğrenilmesi
- Yüksek doğruluk oranında çalışması
- Hatalı alarmların minimum seviyede olması
- Programı kullanan kurumların kendi kurallarını tanımlayabilecekleri kadar esnek bir sistem olması
- Sistemde yapılacak değişikliklerin etkisinin önceden fark edilmesi
- İstatistiki raporlama özelliği

### 3.2 Literatür taraması

- **DBSCAN (1996):** Benzer verileri gruplayarak öznitelik çıkarmak için kullanılan yoğunluğa dayalı kümeleme algoritmasıdır. Sezgi olarak belirli yarıçaplı bir daire düşünülür; dairenin içinde kalan noktalar benzer davranış olarak bir küme sayılır.
- **Graf tabanlı bir kümeleme algoritması:** Benzer davranışları gösteren düğümlerin bir graf üzerinde birleştirilmesiyle öznitelik elde edilir. <!-- BELİRSİZ: Altyazıda algoritmanın adı "Rack" ve "ROP" diye geçiyor; büyük olasılıkla bağlantı (link) tabanlı ROCK kümeleme algoritmasıdır. -->
- **Von Mises dağılımı:** Kredi kartı işlem saati döngüseldir; saat 24'ten sonra yeniden başa döner. Bu yüzden işlem zamanı doğrusal değil dairesel bir dağılımla modellenir ve müşterinin alışık olduğu saatlerin dışındaki işlemler fark edilebilir.
- **Sosyal ağ teorisi:** Bir dolandırıcılık faaliyetinden önce hangi aktivitelerin yapıldığı zincirleme olarak çıkarılır ve bir faaliyetin dolandırıcılık olma olasılığı bu zincire göre değerlendirilir.
- **Makine öğrenmesi tabanlı bir kredi kartı çalışması:** Genetik algoritma, karar ağacı ve rastgele orman ile öznitelik seçimi yapılmış ve yüksek başarı elde edilmiştir.
- **Duyarlılık odaklı bir çalışma:** KNN, LDA ve lojistik regresyon ile testler yapılmış ve duyarlılığın arttığı görülmüştür.

> **Ek bilgi (derste anlatılmadı):** Von Mises dağılımı, açı gibi döngüsel değişkenler için normal dağılımın karşılığıdır. Saat 23:50 ile 00:10 arasındaki fark doğrusal ölçekte büyük görünür ama dairesel ölçekte yalnız 20 dakikadır; bu yüzden işlem saati gibi değişkenlerde tercih edilir.

### 3.3 İş paketleri ve kural motoru

Proje dört aşamada tasarlanır:

1. **Davranış motoru modülü:** Projenin "akıllı" kısmıdır. Müşterinin internet ve mobil bankacılık işlemleri üzerinde kümeleme ve sınıflandırma modelleri çalıştırılır.
2. **Kural motoru modülü:** Bankadaki dolandırıcılık analistlerinin senaryolarını kurallara dönüştürebileceği esnek bir yapıdır.
3. **Raporlama ve arayüz:** Sisteme gelen işlem sayısı, bunların ne kadarının anomali sayıldığı, anomalilerden kaçının gerçekten dolandırıcılık olduğu, müşterinin hangi saatlerde ve hangi cihazlarla giriş yaptığı gibi raporlar sunulur.
4. **Entegrasyon ve test:** Banka her işlemde sisteme "bu işlem anomali mi?" diye sorar; cevabın en fazla 500 milisaniyede dönmesi hedeflenir. Yük testleri ve bankanın kanallarıyla entegrasyon testleri bu aşamada yapılır.

Kural motoru için gösterilen örnek senaryo "İnternetten para transferi" akışıdır (ekrandan, 00:25:00):

```text
Masaüstü / mobil kanal
  -> Olay akışı doğrulama + kural motoru  <->  Kural defteri (Rule Book)
  -> Kontrol değişkenlerinin yüklenmesi
  -> Para transferi olayının kaydedilmesi
  -> Transfer istatistiklerinin hesaplanması
  -> Günlük toplam tutar kontrolü
  -> Günlük en yüksek tutar kontrolü
  -> Günlük transfer sayısı kontrolü
  -> Aynı/benzer hedef hesaba günlük transfer kontrolü
  -> Vaka (case) oluşturma

Kontrol değişkenleri:
  exceptional_transfer_total_amount_daily = 50.000
  exceptional_transfer_max_amount_daily   = 10.000
  exceptional_transfer_count_daily        = 10
  exceptional_transfer_to_similar_dest_account_daily = 5
```

Konuşmacı örneği şöyle açıklar: aynı hedef hesaba gün içinde 5'ten fazla transfer yapılırsa bu anomali sayılır. Kontrol değişkenleri bankadan bankaya değişir ve çalışma anında güncellenebilir. Ayrıca bir kural geçmiş işlemler üzerinde çalıştırılarak "bu kural geçmişte olsaydı kaç anomaliyi yakalardım, hangi işlemleri kaçırırdım" sorusu cevaplanabilir.

### 3.4 Araştırma süreci ve örnek veri seti

Araştırmanın bağlamı, finans sektörünün büyümesi ve e-ticaret gibi alanlarda bankacılık sistemlerinin yaygınlaşmasıyla dolandırıcılık riskinin artmasıdır; bu artış elle kontrol edilemeyecek düzeydedir. Katılımcılar siber güvenlik uzmanları, veri analistleri ve dolandırıcılığa maruz kalan kişi ya da kurumlardır. Veri, API ve veritabanı sorgularıyla, kurumlar izin verirse onların veri setlerinden toplanır; olmazsa sentetik veri setiyle devam edilir.

Örnek veri seti (ekrandan, 00:30:00):

| İşlem tarihi | Müşteri ID | İşlem miktarı | İşlem türü | Dolandırıcılık durumu |
|---|---|---|---|---|
| 1.04.2024 09:00 | 1289 | 10000 TL | Kredi kartı | 0 |
| 1.04.2024 09:10 | 1290 | 4000 TL | Kredi kartı | 0 |
| 1.04.2024 09:20 | 1291 | 354 TL | Kredi kartı | 0 |
| 1.04.2024 09:25 | 1292 | 3000 TL | Kredi kartı | 0 |
| 1.04.2024 09:30 | 1293 | 8000000 TL | Kredi kartı | 1 |
| 1.04.2024 09:34 | 1294 | 2500 TL | Kredi kartı | 0 |
| 1.04.2024 09:36 | 1295 | 200 TL | Kredi kartı | 0 |
| 1.04.2024 09:43 | 1296 | 20000 TL | Kredi kartı | 0 |

Saat 09:30'daki 8.000.000 TL'lik işlem dolandırıcılık (1) olarak etiketlenir; sistemin bunu otomatik tespit edip sorumlulara anında bildirmesi beklenir. Sistem yalnız anomali tabanlı değil, davranışsal da çalışacaktır: aylık harcaması 20 bin TL civarında olan bir kullanıcı bir ay 100 bin TL'nin üzerinde harcama yaparsa bu normal davranışın dışı sayılır.

### 3.5 Model eğitim süreci

1. Veriler toplanır ve ön işlemden geçirilir. Örneğin kategorik işlem türleri sayıya çevrilir (kartla çekim 0, havale 1 gibi).
2. Veri eğitim ve test kümelerine bölünür.
3. Lojistik regresyon, KNN, graf tabanlı kümeleme gibi algoritmalarla modeller eğitilir.
4. Hem zaman hem maliyet açısından en iyi sonucu veren model seçilir; gerekirse birkaç algoritma birlikte kullanılır.
5. Sentetik veriyle eğitilen model gerçek dünya verisiyle test edilir. Performans yetersizse eksikler belirlenip giderilir.

### 3.6 Çıktılar ve etkiler

Bilimsel çıktılar: projede oluşacak veri setinin halka açık yayınlanması ve sonuçların ulusal ve uluslararası konferans ve dergilerde yayımlanması. Ekonomik çıktılar: sistemin ürünleştirilip finans kurumlarına hizmet olarak satılması, kullanan işletmelerin rekabet gücünün artması ve yeni iş imkânları. Araştırmacı yetiştirme: projede bir lisans öğrencisinin görev alması ve yüksek lisansta bu alanda çalışmaya teşvik edilmesi. Yaygınlaştırma için finans kurumlarıyla tanıtım toplantısı, yayınlar ve bir proje web sayfası planlanır.

Öngörülen etkiler slaytı (ekrandan, 00:35:00) üç başlık içerir: toplumsal/kültürel etki (çevrimiçi işlemlere duyulan güvensizliğin azalması, finans kuruluşlarına güvenin artması), ekonomik etki (ürünleştirme, yeni iş ve pozisyon fırsatları) ve ulusal güvenlik etkisi (dolandırıcılık en yaygın siber suç türlerinden biri olduğu için siber suç oranlarında düşüş).

### 3.7 Hocanın değerlendirmesi

Hoca, literatür taramasının yapılmış ve konuyla ilgili modellerin gösterilmiş olmasını beğenir. LDA kısaltmasının Türkçeye yanlış çevrildiğini söyler: hocaya göre LDA (Latent Dirichlet Allocation) genellikle konu modellemesinde kullanılır, "latent" kelimesi "gizli" anlamına gelir. Bu tür modellerin değerlendirilmesinde sınıflandırmadaki F1 skoru yerine perplexity gibi kendine özgü skorlar kullanılır.

> **Ders sonrası not:** Hoca LDA'yı konu modellemesindeki Latent Dirichlet Allocation olarak yorumlar. Grup LDA'yı KNN ve lojistik regresyonla birlikte sınıflandırma algoritması olarak saydığı için kastedilen büyük olasılıkla Linear Discriminant Analysis'tir (doğrusal ayırtaç analizi). İki yöntem tamamen farklıdır; proje metninde kısaltmanın açılımı mutlaka yazılmalıdır.

## 4. Sunum 3: IoT cihazları için güvenlik test sistemi

### 4.1 Sorun ve özgün değer

"Özgün değer" slaytı (ekrandan, 00:40:00) gerekçeleri sıralar:

- Statista portalı IoT cihazlarının sayısının 2030 yılına kadar 29 milyarı aşacağını öngörüyor.
- İletişim arayüzleri ve potansiyel saldırı noktaları artıyor.
- DDoS saldırıları gerçekleştirmek, trafiği kamufle etmek ya da web kameraları aracılığıyla cihaz sahiplerini gözetlemek mümkün; saldırgan cihazın kontrolünü de ele geçirebilir.
- Dark web pazarında IoT cihazlarına saldırı hizmetleri satılıyor; bu, saldırgan kitlesinin büyüdüğünü gösteriyor.
- Kullanıcılar fabrika çıkışındaki varsayılan şifreleri değiştirmiyor.
- 2023 SonicWall Siber Tehdit Raporu'na göre 2023'ün ilk altı ayında IoT cihazlarına yapılan saldırılar bir önceki yılın aynı dönemine göre %37 artarak yaklaşık 57 milyondan 78 milyona çıkmıştır.
- Tehditleri gerçek zamanlı tespit etmek hedefleniyor.

Grubun yaklaşımı dört adımdır: cihazın dışa açık arayüzlerini belirlemek, her arayüz için olası saldırı ve tehditleri listelemek, bu saldırılara karşı önleyici ve anında engelleyici tedbirleri belirlemek, saldırı senaryolarını cihaz üzerinde deneyerek cihazın saldırgana bilgi vermediğini doğrulamak. Sistem bir yazılım olduğu için yeni saldırı türleri ortaya çıktıkça güncellemeyle güncel savunma standartlarında tutulabilecektir.

### 4.2 Yöntem ve sistem şeması

Robot süpürge ya da CCTV kamera gibi cihazlar IoT'dir; bir robot süpürgenin ele geçirilmesi üzerindeki sensör ve kameraların da ele geçirilmesi demektir. Bu yüzden her IoT kullanıcısının segmentlere ayrılmış bir ağ yapısı olmalıdır: internet servis sağlayıcısından ayrı şifreli ve farklı SSID'li izole bir ağ istenir ve IoT cihazları bu ağda tutulur. Böylece bir IoT cihazını ele geçiren saldırgan ağ içinde yatay hareketle telefon ve bilgisayarlara ulaşamaz.

Sistem şeması (ekrandan, 00:45:00):

```text
IoT1, IoT2, IoT3  ->  IoT ağı  <-  Yazılım
Yazılım:
  - Cihazların varsayılan şifresini değiştirerek kendi şifre yöneticisinde tutar
  - Sensörlerle ölçüm yaparak anomali tespiti yapar (ısı, ışık, gaz vb.)
  - Cihazların ağ yapısındaki normal akışı ölçerek derin öğrenme yapar
      -> Anomali tespiti
      -> Alarm üretir ve zafiyeti olan cihazın çalışmasını durdurur
```

Ürün ağa bağlandıktan sonra bir süre trafiği izleyerek ağın olağan akışını öğrenir. Aktif çalışma fazında olağan dışı hareketleri loglar ve alarm üretir; ciddi bir anomali ya da saldırı görürse ilgili cihazı durdurur. Isıtma-soğutma gibi akıllı ev aletlerinin sensör ölçümlerindeki ani değişiklikler de loglanıp bildirim olarak sunulur.

### 4.3 İş-zaman çizelgesi

Çizelge sekiz maddedir ve her maddede ilgi alanına göre farklı ekip üyeleri görev alır. Projenin başarısında en önemli madde dördüncü maddedir: tespit mekanizmalarının geliştirilmesi.

- **Hazırlık:** Ekip ve hedeflerin belirlenmesi, tartışmalardan sonra bir hedef dokümanı ve kimin ne zaman ne yapacağını, testlerin hangi adımdan sonra yapılacağını gösteren iş planı belgesi.
- **Literatür incelemesi:** Benzer projelerden yararlanarak zaman kazanmak ve üzerine yeni bir teknik koymak; sonuçların raporlanması.
- **Siber tehdit ortamının analizi:** Saldırgan gibi düşünmek: "Bu ortama nereden sızarım, ilk giriş noktam neresi olur, girdikten sonra yetkimi nasıl yükseltirim?" Tehditler belirlenip sınıflandırılır ve analiz raporuna eklenir.
- **Tespit mekanizmalarının geliştirilmesi** (ekrandan, 00:50:00): IoT cihazlarında anormal davranışları tespit edecek mekanizmalar, tespit algoritmalarının tasarlanması ve geliştirilmesi, algoritmaların uygulanması ve test edilmesi, test sonuçlarının analizi.
- **Cihaz ve sensör seçimi ve entegrasyonu:** Önceki raporlara göre cihaz ve sensörlerin seçilip satın alınması ve uyumluluk testleri.
- **Veri toplama ve analiz algoritmaları:** Önceki çalışmalarda veri setlerinin azlığından yakınıldığı için cihaz ve saldırı çeşitliliği önemlidir. İncelenen çalışmalarda derin öğrenme tarafında CNN, LSTM ve GAN gibi algoritmaların kullanıldığı görülür; grup bunları genetik algoritmayla birlikte kullanmak ister. <!-- BELİRSİZ: Altyazıda "CNN, LSTM, Ciro ve GAN" geçiyor; "Ciro" büyük olasılıkla GRU'dur. -->
- **Yöntemin uygulanması:** Tespitten sonra aksiyon alınır. Örneğin cihazlar bir güvenlik duvarının arkasında farklı VLAN'lardadır; sensör bir saldırıyı algılayıp uyarı gönderince ilgili VLAN API üzerinden kapatılabilir. Testler bir siber güvenlik laboratuvarının sanal sunucularında saldırılar denenerek yapılır.
- **Sonuçların analizi ve raporlanması** (ekrandan, 00:55:00): elde edilen verilerin analizi, analiz sonuçlarının yorumlanması ve tablo ile grafiklerle raporlanması.

### 4.4 Risk yönetimi ve araştırma olanakları

- Ekipten birinin ayrılması: yedek personel belirlenir; iş paketlerinde kim hangi aşamada çalışıyorsa ona yedek atanır.
- Beklenmeyen bir eksiklik: yeniden literatür çalışması yapılır, ancak bu süreyi uzatabilir.
- Finansal sıkıntı: bütçe ve harcamalar düzenli raporlanır.
- Veri kaybı: güvenlik duvarı ayarlarının ve sanal sunucuların yedeklenmesi.
- Ekip içi iletişim: çevik yazılım yönetimi ve günlük toplantılar.
- Teknolojik arızalar: 7/24 destek ekibi.

Araştırma olanakları: mevcut IoT cihazları (çeşitlendirilecek), verilerin toplanacağı ve güvenlik duvarı üzerinden entegre edilecek bir veri analizi yazılımı, yazılımın geliştirileceği makine öğrenmesi sunucusu ve saldırı testleri için bir siber güvenlik laboratuvarı.

### 4.5 Çıktılar ve etkiler

Akademik çıktı olarak DergiPark'ta yayın yapılması hedeflenir. DergiPark, TÜBİTAK'a bağlı, akademik dergilerin ücretsiz olarak elektronik ortamda yayımlandığı bir sitedir. Yaygınlaştırma için iki kongrede sunum planlanır: 12. Uluslararası Mühendislik ve Teknoloji Yönetimi Kongresi ve SAVTEK 2024 Savunma Teknolojileri Kongresi (siber tehdit ve savunma teması).

Öngörülen etkiler tablosu (ekrandan, 01:00:00) etki türlerini, kalkınma planıyla ilişkisini ve oluşma zamanını verir:

| Etki türü | Öngörülen etki | Oluşma zamanı |
|---|---|---|
| Toplumsal/kültürel | Daha güvenli ve esnek bir dijital ortama katkı; IoT hizmetlerinin kesintiye uğratılmasını ve siber suçları önlemeye katkı | Proje sonrası |
| Ekonomik | Okul, hastane, kamu binası ve özel kuruluşlardaki kameralar gibi IoT cihazlarına yapılacak saldırılarda ekonomik kayıpların önlenmesi | Proje sonrası |
| Ulusal güvenlik | IoT ekosistemlerini hedef alan saldırıları tespit ve analiz etme; IoT'nin faydalarından ödün vermeden daha güvenli bir dijital ortam | Proje sonrası |

Konuşmacı, konunun güncelliğini göstermek için uluslararası bir güvenlik şirketinin (büyük olasılıkla Symantec) 2018 İnternet Güvenliği Tehdit Raporu'na göre 2016'dan 2017'ye IoT'ye yönelik saldırıların %600 arttığını aktarır.

Hoca, literatür taramasının tam olarak gösterilip gösterilmediğini sorar (bkz. Örnek Sorular).

## 5. Sunum 4: Termal görüntüleme ile meyve-sebze çürümesinin erken tespiti

Bu grubun slaytları İngilizcedir, anlatım büyük ölçüde Türkçe yapılır.

### 5.1 Sorun

Tarım ürünleri hassastır; darbe, çizilme, ezilme, bakteri, mantar, aşırı olgunlaşma ve uygun olmayan depolama koşulları nedeniyle çürüyebilir (ekrandan, 01:05:00: depolamada ürün kaybı, tüketicinin yüksek kalite talebi ve bozulmanın ekonomik etkisi). Çürüme yayılan bir süreçtir; yığındaki tek bir ürünün bozulması diğerlerini de bozabilir. Müşteriler şekli biraz bozuk ya da az çürümüş ürünü almadığı için ekonomik kayıp oluşur.

Mevcut yöntemler ilkeldir:

- **Görsel inceleme:** Bir denetçinin gözle bakmasına dayanır; öznel ve hataya açıktır.
- **Dokunma ve koklama:** Hijyenik değildir; yine öznel ve hataya açıktır.
- **Laboratuvar analizi:** En kesin sonucu verir, ama her üreticinin ya da halin laboratuvara erişimi olmadığı için masraflı ve verimsizdir.

### 5.2 Önerilen yöntem

Grup termal görüntüleme ile derin öğrenmeyi birleştirerek çürümeyi gözle görülebilir hâle gelmeden tespit etmeyi önerir; hedef %90 doğruluktur. Çürüyen bölge normal dokudan farklı bir sıcaklığa sahiptir ve termal görüntüde yoğun bir bölge olarak görünür. Görüntüler IoT yaklaşımıyla Wi-Fi üzerinden alınacaktır.

Termal görüntüleme slaytı (ekrandan, 01:10:00) bir elma yığınının normal ve termal görüntüsünü ve şu akışı gösterir:

```text
Giriş: Termal kamera  ->  İşlem: Raspberry Pi 4  ->  Çıkış: Bilgisayar
```

İş paketleri: termal görüntü alma düzeneğinin kurulması ve entegrasyonu, görüntülerin toplanması ve ön işlenmesi, yapay zekâ algoritmalarının eğitilmesi ve geliştirilmesi, çürük tespiti ve uyarı sisteminin kurulması. Meyvenin çanak ve sap kısımları da yoğunluk nedeniyle daha sıcak görünebileceği için ön işleme adımları gerekir.

### 5.3 Literatür

- CNN tabanlı bir meyve kusuru tespit çalışmasında elma, muz ve portakaldaki çürümeyi tespit etmek için özel bir model ile önceden eğitilmiş AlexNet, LeNet-5, VGG16 ve VGG19 karşılaştırılmıştır. CNN'ler hasat öncesi ve sonrası kusur tespitinde kullanılabilir. Elmalar üzerinde yapılan bir çalışmada AlexNet ile %92,5 doğruluk aktarılır.
- Başka bir çalışmada elma, muz ve portakalın çürük ve sağlam hâlleriyle altı sınıflı bir görüntü kümesi eğitim, doğrulama ve test olarak ayrılmış; önerilen CNN modeli VGG16, VGG19, MobileNet ve Xception ile karşılaştırılmış, önerilen model %97,82 ile en yüksek başarıyı vermiştir.
- Bir diğer çalışmada farklı boyuttaki görüntüler 256×256'ya getirilip normalize edilmiş; üç evrişim katmanlı iki modelden biri max pooling, diğeri average pooling kullanmıştır. Max pooling bölgedeki en yüksek değeri, average pooling ortalamayı alır. Ayrıca hafif mimarisi, hızı ve düşük sistem gereksinimi nedeniyle önceden eğitilmiş MobileNetV2 de denenmiştir. MobileNetV2'de taban modelin katmanları dondurulur, üzerine eğitilebilir bir baş katman eklenir ve yalnız yeni katmanlar veri setiyle eğitilir.

Karşılaştırma tablosu (ekrandan, 01:15:00):

| Model | Epok | Eğitim kaybı | Eğitim doğruluğu | Doğrulama kaybı | Doğrulama doğruluğu |
|---|---|---|---|---|---|
| Max pooling | 13 | %5,84 | %94,49 | %4,12 | %94,97 |
| Average pooling | 13 | %6,96 | %93,06 | %5,28 | %93,72 |
| MobileNetV2 | 13 | %3,15 | %99,46 | %3,18 | %99,61 |

Grup, maliyeti düşük, doğruluğu yüksek ve gerçek zamanlı sınıflandırmaya uygun olduğu için MobileNetV2'yi kullanmayı seçer. Çalışmada MobileNetV2 average pooling ile kullanılmıştır; grup ise termal görüntüde en sıcak (en yüksek değerli) bölgenin en önemli bilgi olduğunu düşünerek max pooling kullanmayı ve daha çok meyve-sebze türüyle çalışmayı önerir.

### 5.4 Sistem mimarisi ve sonuç

Hallerde ve sebze-meyve yığınlarının bulunduğu yerlerde kurulacak kameralardan alınan görüntüler Raspberry Pi ile işlenip kiralanan bir sunucuda toplanır. Görüntüler ön işleme ve filtrelemeden geçer, öznitelik çıkarılır, çürük yığınlar tespit edilince uyarı sistemi tetiklenir. Model eğitildikten sonra anlık görüntüden doğrudan sınıflandırma hedeflenir. Sistemin avantajları erken tespit, işçilik maliyetinin azalması, yüksek duyarlılık ve özgüllükle doğruluk ve verimliliğin artması; amaç gıda israfını önlemek ve tüketiciye daha kaliteli ürün sunmaktır.

Hoca bu sunumu her yönüyle beğenir: anlatım, slaytlar, yöntem ve adımlar net, literatür iyi sunulmuştur.

## 6. Sunum 5: Zihinsel gelişim bozuklukları için soru-cevap botu

### 6.1 Amaç ve hedefler

Proje, okul öncesi çağdaki çocuklarda zihinsel gelişim bozukluklarının (otizm başta olmak üzere bağlanma bozuklukları, diskalkuli, öğrenme güçlükleri gibi geniş bir yelpaze) erken fark edilmesine yardım eden bir soru-cevap botu önerir. Bu rahatsızlıklar ömür boyu etkilidir; erken müdahaleyle etkileri azaltılabilir ve toplumun sağlık ve eğitim yükü hafifler.

Amaçlar aileler arasında farkındalık yaratmak, erken teşhis ve müdahaleyi özendirmek, uzman işbirlikleriyle güçlü bir bilgi tabanı kurmak ve ailelere eğitim vermektir. Değerlendirme kriterleri: botun kullanım oranları, eğitim materyallerinin indirilme sayısı ve eğitime katılanların önce-sonra bilgi ve farkındalık düzeyleri.

### 6.2 İş paketleri

Proje 36 ay sürer ve beş iş paketine ayrılır. En önemlisi botun geliştirilmesidir (veri toplama, işleme ve programlama); ilk 18 ay botun geliştirilmesi, sonraki 18 ay etkilerin gözlenmesi ve değerlendirilmesi için planlanır. Diğer paketler eğitim materyallerinin hazırlanması, eğitimlerin verilmesi, farkındalık etkinlikleri ve seminerler, değerlendirme ve raporlamadır.

### 6.3 Veri toplama ve veri seti

Veri, uzman psikiyatristlerden ve daha önce çocuğuna teşhis konmuş ailelerden toplanacaktır. Belirtiler slaytı (ekrandan, 01:25:00) dört başlık verir:

- **Dikkat eksikliği:** dikkat dağınıklığı, konsantrasyon güçlüğü, çabuk sıkılma.
- **İletişim güçlükleri:** sözel ve sözel olmayan iletişimde zorluk, sosyal etkileşimde güçlük.
- **Öğrenme güçlükleri:** okuma, yazma, matematik gibi akademik alanlarda zorluk, öğrenmede yavaş ilerleme.
- **Davranış sorunları:** uyumsuz davranışlar, öfke patlamaları, takıntılı davranışlar, dürtüsellik.

Veri setinde her çocuk için yaş, cinsiyet, aile öyküsü, sosyoekonomik durum, motor beceriler, dil becerileri, öğrenme güçlüğü, duygusal durum, iletişim durumu ve anksiyete, depresyon, disleksi gibi geçmiş teşhisler yer alır; teşhis konmuş ve sağlıklı çocuk örnekleri birlikte toplanır.

### 6.4 Ön işleme ve SVM

Ön işleme adımları:

- **Veri temizleme:** Eksik, hatalı ya da tutarsız değerler (yanlış girilmiş yaş ya da gelir, ortalamanın çok üstündeki değerler) ayıklanır ya da ortalama gibi geçerli bir değerle doldurulur.
- **Veri dönüşümü:** Metin ve kategorik değerler sayısal değerlere çevrilir.
- **Öznitelik seçimi:** En önemli öznitelikler belirlenir ve model bunlarla eğitilir.
- **Tutarlılık kontrolü:** Tutarsız veriler doğruluğu saptıracağı için düzeltilir.

Model olarak destek vektör makinesi (SVM) seçilir. SVM, sınıfları ayırma sınırlarıyla ayıran denetimli bir öğrenme algoritmasıdır; çekirdek fonksiyonlarıyla doğrusal olmayan ayrımlar da yapabilir ve az öznitelikle yüksek başarı verebilir. Veri doğrusal ayrılamıyorsa bir çekirdek fonksiyonu seçmek gerekir:

- **Doğrusal çekirdek:** doğrusal ayrılabilen veri için.
- **Polinom çekirdek:** doğrusal olmayan problemlere uygundur, ama öznitelik sayısı arttıkça performansı düşer.
- **RBF (radyal tabanlı fonksiyon):** en esnek ve güçlü seçenek olarak sunulur; grup verisi doğrusal olmadığı için RBF'yi seçer.

Hiperparametre ayarlama slaytı (ekrandan, 01:30:00) iki parametre verir: C parametresi sınıflandırma hatasına verilen ceza miktarını kontrol eder; gamma parametresi RBF çekirdeği için önemli bir hiperparametredir.

> **Ders sonrası not:** Slaytta "daha yüksek C değerleri aşırı öğrenmeyi önler" ve "gamma özniteliklerin önem derecesini belirler" yazar. Doğrusu: yüksek C eğitim hatalarına daha çok ceza verip düzenlileştirmeyi azaltır, bu yüzden aşırı öğrenme riskini büyük olasılıkla artırır; aşırı öğrenmeyi önlemek için C küçültülür. Gamma ise RBF çekirdeğinde tek bir eğitim örneğinin etki alanının genişliğini belirler; büyük gamma daha dar, daha kıvrımlı bir karar sınırı verir.

Veri %80 eğitim, %20 test olarak ayrılır; model doğruluk ve F1 skoru gibi ölçütlerle değerlendirilir; farklı çekirdek ve hiperparametre seçimleri denenerek en iyi sonuç aranır.

### 6.5 Doğal dil işleme adımları

Botun SVM'ye veri verebilmesi için önce kullanıcının yazdığını anlaması gerekir. NLP, insan dili ile bilgisayar arasında köprü kurar ve doğal dili bilgisayarın işleyebileceği biçime dönüştürür. Önce veri temizleme, bütünleştirme, dönüştürme ve azaltma gibi ön işlemler yapılır. Sunulan adımlar:

1. **Cümle bölümlendirme (sentence segmentation):** Paragraf cümlelere bölünür.
2. **Tokenizasyon:** Metin kelime, alt kelime ya da karakter gibi küçük parçalara (token) ayrılır.
3. **Kök bulma (stemming):** Kelimeler köklerine indirgenir; "koştu, koşmak, koşuyor" gibi farklı çekimler "koş" olarak normalleştirilir.
4. **Lemmatizasyon:** Kelimenin anlamca doğru sözlük biçimi bulunur; "koştu" "koşmak" olarak anlaşılır. Stemming'e göre daha net ve anlamsal olarak doğrudur.
5. **Durak kelime analizi (stop words):** İngilizcede "is, a, the, and" gibi çok sık geçen kelimeler işaretlenip filtrelenir, önemli kelimelere odaklanılır.
6. **Bağımlılık ayrıştırma (dependency parsing):** Cümledeki kelimelerin birbirleriyle ilişkisi bir ağaçla gösterilir; ana fiil kök düğümdür.
7. **Konuşma bölümü (POS) etiketleme** (ekrandan, 01:35:00): Kelimelere fiil, zarf, isim, sıfat gibi dilbilgisi etiketleri verilir; amaç yazım denetimi, çeviri, sosyal medya izleme gibi görevler için metinden anlam çıkarmaktır.
8. **Öznitelik çıkarma:** Kelime ve ifadeler sayısal vektörlerle temsil edilir; bu vektörler ve etiketlerle SVM eğitilir.

### 6.6 Risk, olanaklar ve etkiler

Riskler: verinin güvenilmez ya da düşük kaliteli olması (veri sağlayanların denetimi, düzenli güncelleme), metin işleme hataları nedeniyle soruların yanlış anlaşılması (kontrol mekanizmaları, algoritmaların sürekli iyileştirilmesi), hassas konuda yanlış bilgilendirmenin ailelerde kaygı yaratması (uzman danışmanlığı ve periyodik kontrol), veri gizliliği (anonimleştirme ve güvenli depolama). Araştırma olanakları: model eğitimi için bilgisayar, TensorFlow gibi araçlar, sunucu altyapısı, veri analizi ve görselleştirme yazılımları.

Beklenen çıktılar makale ve kitap bölümü gibi yayınlar, ürün ve patentler ve yeni araştırmacılar için projelerdir; yaygınlaştırma web sayfası, sosyal medya, seminer ve broşürlerle yapılacaktır. Grup etkileri 12. Kalkınma Planı hedefleriyle eşleştirir (ekrandan, 01:40:00):

1. **İnsana yatırım ve insani gelişme:** ZGB'li (zihinsel gelişim bozukluğu olan) çocukların erken teşhis ve desteklenmesiyle insan sermayesine yatırım.
2. **Eğitimde kalite ve erişimde adalet:** ZGB'li çocukların eğitimlerinin desteklenmesi.
3. **Sağlıkta kalite ve erişimde adalet:** sağlık hizmetlerine erişimde adalete katkı.
4. **Sosyal güvenlik ve sosyal hizmetler:** çocukların ve ailelerin sosyal hizmetlere erişiminin kolaylaşması.

Toplumsal etkiler yaşam kalitesinin artması (kısa vade), farkındalık ve anlayışın artması, sosyal entegrasyon ve kapsayıcı bir toplum (uzun vade); ekonomik etkiler iş gücüne katılım, ekonomik katılım ve Ar-Ge faaliyetlerinin artması; ulusal güvenlik etkileri eğitimli ve sağlıklı nüfus, sosyal denge ve ayrımcılığın azalması olarak verilir.

Hoca bu sunumdan sonra yöntemin somutluğunu sorgular (bkz. Örnek Sorular).

## 7. Sunum 6: Olası İstanbul depreminde afet koordinasyonu

### 7.1 Özet ve özgün değer

Makine öğrenmesi algoritmaları afet koordinasyonunda afet risklerini tahmin etmek, geçmiş afet verilerini analiz ederek hazırlık çalışmalarına yön vermek ve afet sonrasında hasar tespiti ile kaynak dağıtımına yardım etmek için kullanılabilir. Sosyal medya platformları da afetzedeler ile yardım eden topluluk arasında iletişim ve koordinasyon sağlar.

İstanbul deprem tehlikesi en yüksek şehirlerden biridir ve burada olacak büyük bir deprem bütün Türkiye'yi kültürel ve ekonomik olarak etkiler. Bu yüzden afet sonrası müdahalenin hızlı ve koordineli olması hayatidir. Proje iki parçalıdır: deprem öncesi için bir tahmin modeli ve asıl özgün kısım olarak deprem sonrası acil durum ekiplerinin koordinasyonu. 6 Şubat depreminde sosyal medyadan gelen verilerle acil durum ekiplerine bilgi akışı sağlandığı hatırlatılır. Kullanılacak veriler: AFAD ve deprem araştırma kurumlarının verileri, İBB verileri, tahmin için sismik veriler; koordinasyon için acil çağrı kayıtları, trafik kamerası görüntüleri ve sosyal medya verileri.

### 7.2 Yöntemler

Yöntem slaytı (ekrandan, 01:55:00) dört adım verir:

1. **Deprem hazırlık planı için veritabanı oluşturulması:** veri toplama ve ön işleme için Kandilli Rasathanesi ve Deprem Araştırma Enstitüsü, IRIS, Kaggle; araç olarak Pandas, NumPy.
2. **Lojistik regresyon modeli ile İstanbul'da yüksek risk barındıran bölgelerin sınıflandırılması:** literatürde makine öğrenmesi, derin öğrenme ve sınıflandırma için Naive Bayes, lojistik regresyon, SVM ve derin öğrenme (CNN, HNN) modelleri kullanılmıştır; görselleştirme için Matplotlib, Seaborn.
3. **Model çıktılarının ilgili kurum ve kuruluşlarla paylaşılması:** belediye, bakanlıklar, Kandilli Rasathanesi gibi kurumlarla.
4. **Deprem ve koordinasyon planı oluşturulması:** bir karar destek mekanizması.

Literatürde depremleri tahmin eden ya da tehlikeli/tehlikesiz diye sınıflandıran algoritmalar çalışılmıştır. Grup lojistik regresyonu seçer: eğitim verisiyle öğrendikten sonra yeni bir girdi için bir sınıfa ait olma olasılığını tahmin eden ve "tehlikeli / tehlikesiz" gibi sınırlı sayıda sonuç veren bir sınıflandırma algoritmasıdır.

### 7.3 Proje yönetimi, riskler ve olanaklar

Proje yaklaşık 18 ay ve 7 iş paketidir. Başarıda toplam %50 öneme sahip üç paket öne çıkar: veritabanının oluşturulması (3 ay; tutarlı sonuç için en kritik adım), lojistik regresyon modelinin kurulması ve ayarlanması (2 ay) ve deprem koordinasyon planının oluşturulması (2 ay).

Riskler ve tedbirler proaktif biçimde belirlenir. Proje süresi uzarsa önce İstanbul'un en riskli bölgeleriyle başlanır; böylece takvim bitmeden en kritik bölgeler tamamlanmış olur. Lojistik regresyon modeli tutarlı sonuç vermezse farklı algoritmalar denenir ya da parametreler gözden geçirilir. Başlıca veri kaynakları en güncel İstanbul nüfus sayımı verisi, 2019 İstanbul Deprem Çalıştayı çıktıları ve açık veri kaynaklarındaki önceki çalışmalardır.

### 7.4 Çıktılar ve etkiler

Çıktılar iki uluslararası dergi makalesi ve erken uyarı, afet sonrası koordinasyon ve müdahale ile hasar değerlendirmesine katkıdır. Depremin maddi ve manevi yıkıcı etkileri düşünüldüğünde ekonomik ve toplumsal etkilerin olumlu olması beklenir; altyapının zarar görmesiyle oluşacak güvenlik sorunlarının hızlı koordinasyonla azaltılması ulusal güvenlik etkisi olarak gösterilir.

Hoca sunumu çok beğendiğini söyler.

## 8. Sunum 7: WFAS veri seti ve CLIP modeliyle yüz sahteciliği tespiti

### 8.1 Sorun ve hipotez

Yüz tanıma bankacılık, kripto para uygulamaları, pasaport işlemleri ve telefonlarda kimlik doğrulama için yaygınlaşmıştır. Kötü niyetli kişiler iki boyutlu baskılar, üç boyutlu maskeler ve heykellerle bu sistemleri aşmaya çalışır. Basit yöntemler gazete görselleri ya da tişört üzerindeki fotoğraf, gelişmiş yöntemler 3B maskelerdir.

Hipotez: CLIP modelini WFAS veri seti üzerinde kullanmak, diğer veri setlerine kıyasla daha başarılı sonuçlar verecektir.

### 8.2 WFAS veri seti

Literatürdeki veri setleri genellikle "Face Anti-Spoofing Dataset" diye adlandırılır. WFAS (Wild Face Anti-Spoofing Dataset), farklılığını vurgulamak için ayrı bir isimle yayımlanmıştır. Slayt (ekrandan, 02:05:00) üç özelliğini verir:

- **Geniş yelpaze:** Diğer veri setlerine göre daha çok sahtecilik türünü kapsar.
- **Gerçek dünya performansı:** Gerçek koşullarda yüz sahteciliği tespiti algoritmalarını test etmek için uygun bir ortam sunar.
- **Farklı koşullarda başarı:** Işık koşulları, görüntü kalitesi ve çevresel faktörler gibi birçok koşulu içerir.

Veri seti 2023'te, Barselona Üniversitesi'nin de bulunduğu beş araştırma grubundan 12 araştırmacı tarafından yayımlanmıştır. Yaklaşık 321 bin sahte özneye ait 853 bin görüntü ve 148 bin gerçek özneye ait 529 bin görüntü içerir; toplam yaklaşık 469 bin özne ve 1 milyonun üzerinde görüntüdür. Literatürdeki setlerde özne sayısı genellikle 15, 50, 100 gibi küçük sayılardır ve saldırı türü 3-4 tanedir; WFAS'ta 17 saldırı (presentation attack) türü vardır: şeffaf maske, alçı maske, reçine maske gibi maskeler; gazete, poster, fotoğraf gibi baskılar; bilgisayar, tablet, TV ekranları; LCD, OLED ve IPS gibi farklı ekran türleri. Az örneği olan türler (örneğin kıyafet üzerindeki yüzler) eğitimde değil yalnız testte kullanılarak modelin görmediği türlere genellemesi ölçülebilir.

### 8.3 CLIP modeli

CLIP (Contrastive Language-Image Pre-training) OpenAI tarafından geliştirilmiştir. Yalnız bir sınıflandırma algoritması değildir; görsel ve metin (açıklama, caption) bilgisini aynı modelde birleştirir ve aralarındaki ilişkiyi öğrenir. Mimaride bir metin kodlayıcı ve bir görüntü kodlayıcı vardır; görüntü kodlayıcı vision transformer (dikkat mekanizması) kullandığı için ayrı bir nesne tespiti yapmadan görüntüdeki önemli bölgelere dikkat eder. Metin ve görsellerden oluşan çok büyük bir veri setiyle eğitildiği için ince ayar yapılmadan bile birçok görevde çalışabilir.

CLIP slaytı (ekrandan, 02:10:00) üç özelliği verir:

- **Çok kipli (multimodal) öğrenme kapasitesi:** çeşitli yüz sahteciliği senaryolarında esneklik; bankacılık, kripto para ve kimlik doğrulama gibi alanlarda etkili.
- **Esnek uygulama alanları:** 2B baskılar, 3B maskeler ve video oynatmalar gibi sahtecilik türlerini tespit etmeye uygun.
- **Genişletilmiş sahtecilik tespiti:** görüntü ve metin verilerini aynı modelde eş zamanlı işleyerek her iki veriden öğrenebilir.

Sahtecilik tespitinde tek bir saldırı türüne (yalnız baskı ya da yalnız ekran) odaklanan modeller yeni saldırı türleri çıktığında yetersiz kalır; çok kipli tek bir modelle birçok saldırı türüne aynı anda çözüm aranır. CLIP sıfır atış (zero-shot) tahmin yapabilir: model ayrıca sınıflandırma için eğitilmeden "bu fotoğraf sahtedir / gerçektir" gibi metinlerle karşılaştırılarak karar verebilir. Eğitimde ise görsele "iPhone ekranından çekilmiş bir yüze aittir ve sahtedir" gibi zengin açıklamalar verilebilir.

### 8.4 Ön işleme

WFAS, CLIP'e uygun biçimde (her görsel için ne görüldüğünü anlatan metinle) etiketlenmiş değildir; bu yüzden bir açıklama etiketleme süreci gerekir. Çevresel faktörler de yazılmalıdır: bir fotoğrafta hem gerçek bir yüz hem de tişört üzerindeki sahte bir yüz bulunabilir ya da yüzün yalnız bir kısmı görünebilir. Hiç incelenmemiş tek bir hatalı görsel bile modelin öğrenmesini bozabileceği için veri seti doğrudan incelenmelidir. Ardından görüntüler kullanılan araca uygun biçime normalize edilip CLIP mimarisiyle eğitilir.

### 8.5 Özgün değer ve bilimsel kalite

Slayt (ekrandan, 02:15:00) dört başlık verir: yeni veri seti ve modelin (WFAS ve CLIP) bir araya getirilmesi, yüz sahteciliği tespitinde daha geniş ve güvenilir çözümler sunma potansiyeli, internetten elde edilen sahte görüntülerle oluşturulmuş veri seti sayesinde gerçek dünya senaryolarının daha iyi yansıtılması ve yapay zekâ ile biyometrik güvenlik alanında yeni yöntemlere katkı. Grup, burada konunun yüz tanıma değil, sahte yüzlerin sistemi geçmesinin önlenmesi olduğunu vurgular; telefon ekranından ya da vesikalık fotoğraftan gösterilen bir yakının yüzü gibi girişimler de engellenmelidir.

### 8.6 İş paketleri, ekipman ve riskler

Dokuz iş paketi 36 aya yayılır (ekrandan, 02:20:00):

| İP | İş paketi | Önem | Aylar |
|---|---|---|---|
| 1 | WFAS veri setinden veri toplanması | %10 | 1-4 |
| 2 | Toplanan verilerin belirlenmesi | %10 | 5-8 |
| 3 | Belirlenen verilerin ön işlemesi | %10 | 8-12 |
| 4 | Ön işlemesi tamamlanan verilere örnekleme tekniği uygulanması | %10 | 11-16 |
| 5 | CLIP modelinin kullanımı | %10 | 17-20 |
| 6 | CLIP modelinin eğitimi ve doğrulaması | %15 | 21-24 |
| 7 | CLIP modeli performans değerlendirmesi | %15 | 25-29 |
| 8 | CLIP modeli testlerinin yapılması | %10 | 30-34 |
| 9 | Elde edilen bütün bulguların derlenmesi | %10 | 35-36 |

Önem yüzdelerinin toplamı $7 \times 10 + 2 \times 15 = 100$'dür. Ön işleme aşamasında veriler standart biçime getirilir, arka plandaki gürültü temizlenir ve örnekleme yöntemiyle sınıf dengesizliği giderilir. Model aşamaları eğitim, doğrulama, performans değerlendirmesi, beta ve kullanıcı A/B testlerini kapsar.

Kullanılacak ekipman (ekrandan, 02:20:00): algoritmaların eğitilmesi ve test edilmesi için Amazon EC2 üzerinde kiralık GPU'lu sanal makine; 320 GB GPU belleği, 600 GB/s NVSwitch eşler arası bağlantı. Saatlik ücret 32 dolar, öngörülen kullanım 24 saattir; maliyet $32 \times 24 = 768$ dolardır.

Riskler: WFAS verisinin ihtiyaçları karşılamaması (önce diğer veri setleri incelenip uyarlanır, gerekirse kendi verileri oluşturulur) ve CLIP modelinin istenen şekilde çalışmaması (arıza tespiti ve verilerde değişiklik).

Hoca sunumu net ve slaytları güzel bulur.

## 9. Hocanın genel geri bildirimleri

Sunumlardan sonra verilen değerlendirmeler proje önerisi hazırlarken dikkat edilmesi gereken noktaları toplar:

- Slaytlar metin yığını olmamalı; önemli noktalar madde olarak yazılıp sözlü anlatılmalıdır.
- Kısaltmalar ve teknik terimler Türkçeye doğru çevrilmeli, yöntemin türüne uygun değerlendirme metrikleri seçilmelidir (sınıflandırma için F1, konu modellemesi için perplexity gibi).
- Literatür taraması "yapılacak" diye geçiştirilmemeli; incelenen çalışmalar ve yöntemleri sunulmalıdır.
- Yöntem somut olmalı: genel tanımlar yerine projede hangi adımların uygulanacağı ve sistemin çıktısının ne olacağı belirtilmelidir.
- Yöntemi, adımları ve literatürü net olan sunumlar (meyve çürümesi, deprem koordinasyonu, yüz sahteciliği) iyi örnek olarak gösterilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:00:46): IoT güvenlik projesinde literatür taraması tam olarak yapılmış mı, yoksa yalnız "yapılacak" mı denmiş? Yönteme tekrar bakılabilir mi?

> **Cevap (derste verildi):** Grup, literatürün giriş aşamasında inceleneceğini, ancak veri toplama ve analiz algoritmaları bölümünde incelenen derin öğrenme çalışmalarını aktardıklarını söyler. Bu çalışmalarda ileride iki yönlü LSTM (Bidirectional LSTM) ve genetik algoritmayla çalışılacağı belirtilmiştir; grup buna GAN eklemeyi planlar. Hoca raporu ayrıca inceleyeceğini söyler.

**Soru 2** (derste sözlü, 01:41:53): NLP yöntemlerinin tanımlarını verdiniz; projede tam olarak bu süreçlerin hepsini mi uygulayacaksınız, sistemin çıktısı ne olacak?

> **Cevap (derste verildi):** Grup sunduğu adımları izlemeyi planlar. Hedef kitle 0-6 yaş çocuklar olduğu için bilgileri aileler girer. Bot, NLP ile kullanıcının girdilerinden veri çıkarır; bu veriler teşhis konmuş ve sağlıklı çocuklardan oluşan veri setiyle eğitilmiş SVM modeline verilir. Çıktı bir risk sınıflandırmasıdır: çocuğun hangi risk grubuna (hangi bozukluk grubuna) girebileceği belirlenip bot üzerinden aileye sunulur.

## Dersin Toparlaması

Bu derste yedi grup, TÜBİTAK proje başvuru formunun bölümlerine göre hazırladıkları araştırma projesi önerilerini sundu: görüntü işleme platformu, finansal dolandırıcılık tespiti, IoT güvenlik testi, termal görüntülemeyle çürüme tespiti, zihinsel gelişim bozuklukları için soru-cevap botu, İstanbul depremi için afet koordinasyonu ve yüz sahteciliği tespiti. Her sunum amaç ve özgün değerden başlayıp literatür, yöntem, iş paketleri ve önem yüzdeleri, risk ve B planı, araştırma olanakları, bütçe, çıktılar ve etkilerle ilerledi; bu yapı, bir araştırma önerisinin hangi sorulara cevap vermesi gerektiğini somut örneklerle gösterir.

Hocanın geri bildirimleri iyi bir öneride literatürün açıkça gösterilmesi, yöntemin ve beklenen çıktının somut tanımlanması, terimlerin ve kısaltmaların doğru kullanılması ve slaytların sade tutulması gerektiğini vurgular.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
