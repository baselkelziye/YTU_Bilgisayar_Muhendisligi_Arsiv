# Ders 12 Genişletilmiş Notu: TÜBİTAK 1512 Proje Önerisi Sunumları (2. Oturum)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun biçimi
- 2. Genetik algoritma ile montaj hattı dengeleme
- 3. Ebeveynler için yapay zeka destekli karar destek uygulaması
- 4. Enerji uyarlamalı mikro veri merkezi yönetim sistemi
- 5. Ev yemeği üreticileri için sanal restoran platformu
- 6. Kampüs içi araç paylaşım platformu
- 7. Banka uygulamasına gömülü su tüketimi takip modülü
- 8. Hocanın kapanış uyarısı
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun biçimi

Bu kayıt yeni bir konu anlatımı değildir. Dönem projesi olarak gruplar bir TÜBİTAK 1512 (girişimcilik destek programı) başvurusu hazırlamıştır ve bu oturumda önerilerini sunarlar. Kayıt Zoom kaydıdır: her grup sırayla ekranını paylaşır, kamerasını açar ve sunumunu yapar; sunum sonunda soru alınır. Oturumda altı öneri sunulur. Hoca normalde sunumlardan sonra toplu bir geri bildirim verdiğini, bu oturumda ise yalnızca kısa bir genel uyarı yapabileceğini söyler (bkz. Bölüm 8).

Sunumların hepsi benzer bir iskelet izler, çünkü bir 1512 başvurusunun bölümleri bellidir: problemin tanımı, önerilen çözüm ve yenilikçi yönü, kullanılacak teknoloji, pazar ve rakip analizi, iş modeli ve gelir modeli, iş paketleri ve zaman çizelgesi, ölçülebilir başarı ölçütleri, bütçe ve ekip. Aşağıda her öneri bu bölümlerin nasıl doldurulduğunu gösteren bir örnek olarak ele alınmıştır. Öneri içeriği öğrencilerin sunduğu içeriktir; yer yer düzeltme gereken noktalar "Ders sonrası not" olarak belirtilmiştir.

## 2. Genetik algoritma ile montaj hattı dengeleme

### 2.1 Montaj hattı nedir?

İlk grup, üretimde önemli bir yeri olan montaj hattı dengeleme problemini genetik algoritma ile çözmeyi önerir. Ekip içinde bir kişi proje yöneticisi, diğeri algoritma ve yazılım geliştirici rolündedir.

Montaj hattı, belirli operasyonların hareketli bir bant üzerinde sıralı olarak yapıldığı, iş gücü ya da robotların kullanıldığı bir sistemler bütünüdür. İşlemlerin sırası kritik olduğu için hattı tasarlayanlar önce işlerin sırasını belirler, sonra işleri istasyonlara atar. Kurulumun amacı en kısa sürede en verimli üretimi yapmak ve buna bağlı olarak maliyeti optimize etmektir. Bir hatta birkaç iş istasyonu bulunur; ürün bant üzerinde ilerlerken her istasyonda farklı işçiler farklı parçaları monte eder. Hatlar U tipi, L tipi gibi farklı şekillerde olabilir.

### 2.2 Montaj hattı dengeleme probleminin sınıflandırılması

Ekrandaki slayt (ekrandan, 00:05:00) montaj hattı dengeleme problemini (MHDP) iki ölçüte göre ayırır:

- Operasyon süresine göre:
  - Deterministik MHDP: işlerin süreleri bellidir.
  - Stokastik MHDP: süreler olasılıklara göre değişir.
  - Bulanık MHDP: süreler belirsiz, değişken değerlerle ifade edilir.
- Hattın yapısına göre:
  - Tek modelli hat: hatta tek bir ürün işlenir.
  - Çok modelli hat: aynı hatta benzer ürünler işlenir.
  - Karışık modelli hat: farklı ürünler sırayla işlenir.

Aynı slayttaki şema, literatürdeki ayrıntılı sınıflandırmayı verir: model sayısı (tek, çoklu, karışık model), hat düzeni (düz hat: tek taraflı, iki taraflı, çok taraflı, paralel; U tipi hat: tek, paralel), görev sürelerinin belirliliği (deterministik süreler; olasılıklı süreler: stokastik, bulanık) ve hattın amacı (Type 1, Type 2, Type 3, Type 4, Type 5, Type E, Type F). Şemada kesikli çizgiyle işaretlenen bölge "SALB problemleri"dir: tek model, düz hat ve deterministik süreler. Grup, çalışmasını tek modelli hatta, yani basit montaj hattı dengeleme (SALB) problemi üzerinde yapacağını söyler.

> **Ek bilgi (derste anlatılmadı):** Literatürde SALB-1 genellikle çevrim süresi verilmişken istasyon sayısını en aza indirmeyi, SALB-2 ise istasyon sayısı verilmişken çevrim süresini en aza indirmeyi amaçlar. Şemadaki "Type" etiketleri bu tür farklı amaç fonksiyonlarını gösterir.

### 2.3 Genetik algoritma

Genetik algoritma, zor ve karmaşık optimizasyon problemlerini çözmek için kullanılan, doğadaki "en iyinin hayatta kalması" ilkesine dayanan evrimsel (metasezgisel) bir yöntemdir. Çözüm adayları kromozomlarla temsil edilir ve her adayın ne kadar iyi olduğu uygunluk (fitness) fonksiyonuyla ölçülür. Yeni adaylar operatörlerle üretilir:

- Seçim: uygunluğu yüksek adayların bir sonraki nesle aktarılma şansı daha yüksektir.
- Çaprazlama: iki kromozom arasında parça değişimi yapılır.
- Mutasyon: tek bir gen değiştirilerek popülasyonda çeşitlilik sağlanır.

Sıralama her nesilde değiştirilir, uygunluk yeniden hesaplanır; en iyi sonuca ulaşıldığında (ya da durma ölçütü sağlandığında) algoritma durdurulur.

Literatür kısmında grup, basit montaj hattı dengelemenin özellikle yöneylem araştırması (operations research) alanında çalışılan çok eski bir problem olduğunu, 1990'larda ve 2000'lerde daha teorik ve en küçükleme algoritmalarıyla çalışıldığını, metasezgisel algoritmalarla çözümün daha sonra yaygınlaştığını aktarır.

> **Ders sonrası not:** Sunumda genetik algoritmanın 2000'li yıllardan sonra ortaya çıktığı söylendi. Genetik algoritmalar büyük olasılıkla 1970'lerde John Holland'ın çalışmalarıyla ortaya çıkmıştır; 2000'ler bu yöntemlerin uygulamada yaygınlaştığı dönemdir.

### 2.4 Planlanan çalışmalar

Senaryoda üretim haftalık talebe göre ilerler; amaç işlerin istasyonlara en verimli dağılımı, işçilerin en verimli kullanımı ve sürenin en aza indirilmesidir. Bunun için şu adımlar planlanır:

- İş etüdü (zaman ölçümü): her işçinin başında durularak bir parçanın montajının ortalama ne kadar sürdüğü ölçülür ve not edilir. Algoritmaya verilecek süreler buradan gelir.
- Öncül ilişkileri: bir iş bitmeden diğerine geçilemiyorsa birinci iş ikincinin öncülüdür. İşler birbirinden bağımsız ya da bağımlı olabilir; bu ilişkiler bir öncülük matrisinde tutulur. Örneğin 21. işin 10 öncülü varsa, 21. iş başlamadan bu 10 işin tamamlanmış olması gerekir.
- Operasyonların ağ diyagramı (ekrandan, 00:10:00): operasyonlar incelenir, hangi işin diğerinden önce başlayıp bittiği analiz edilir, her operasyona bir numara atanır ve bir ağ diyagramı çizilir. Karedeki diyagramda solda birkaç kısa paralel kol (bir, iki ya da üç düğümlü zincirler) tek bir düğümde birleşir, ardından işler tek bir zincir halinde sırayla devam eder.
- Kodlama: işler bir permütasyon olarak kodlanır (permütasyon kodlaması); genetik algoritma kütüphaneleri ve fonksiyonları kullanılarak seçim, çaprazlama ve mutasyon uygulanır, uygunluk değerine göre istasyon sayısı hesaplanır.
- Araçlar ve arayüz: algoritma Python ile yazılır; müşteriler için Django ile bir "assembly line balancing" arayüzü tasarlanır. Arayüzde popülasyon büyüklüğü gibi teknik parametreler değiştirilerek sonuç kendi hattına göre uyarlanabilir. Çıktı, hatta kaç işçinin çalışacağı, hangi işin ne kadar sürdüğü gibi değerlerdir.

Kaynakça olarak Python ve Django belgeleri ile DergiPark'taki montaj hattı dengeleme ve genetik algoritma makaleleri gösterilir.

## 3. Ebeveynler için yapay zeka destekli karar destek uygulaması

### 3.1 Problem

İkinci grubun odağı 0-4 yaş arası çocuğu olan ebeveynlerdir. Ekrandaki slayt (ekrandan, 00:15:00) dört problemi sıralar:

- Bilgi kirliliği: internetteki binlerce çelişkili ebeveynlik tavsiyesi.
- Kriz anı yönetimi: ağlama nöbeti ya da uyku reddi gibi kriz anlarında uzmana ulaşamama.
- Statik uygulamalar: mevcut uygulamaların yalnız "veri tutması" (uyku saati, bez sayısı) ama çözüm önermemesi.
- Kişiselleştirme eksikliği: her çocuğa aynı standart tavsiyelerin verilmesi.

Mevcut çözümler ya çok genel bilgi sunar ya da yüksek maliyetli uzman görüşü gerektirir; ikisi de her an ulaşılabilir değildir. Temel problem, ebeveynlerin tam ihtiyaç duydukları anda güvenilir ve kişiye özel yönlendirmeye ulaşamamasıdır.

### 3.2 Çözüm ve teknoloji

Önerilen ürün, yapay zeka destekli, mobil tabanlı bir karar destek sistemidir; kendini "ebeveynin cebinde çalışan sanal bir pedagog" olarak konumlar ve sloganı "veri değil çözüm sunuyoruz"dur. Ebeveyn çocuğun günlük davranışlarını, kriz anı notlarını ve kendi duygu durumunu doğal bir dille girer; sistem bu veriyi analiz edip yaşa ve duruma uygun aktivite ve öneriler sunar. Örnek: "bebeğim uyumuyor" yazan bir ebeveyne, bebeğin gelişim haftasına ve ebeveynin stres düzeyine uygun bir uyku stratejisi önerilir; yeme problemi, ekran kullanımı ya da davranış krizi gibi durumlarda sakinleştirici ve uygulanabilir öneriler verilir.

Kullanılacak teknolojiler:

- Doğal dil işleme (NLP): ebeveynin serbest metin girdilerinin analizi.
- Duygu analizi: metinlerdeki stres ve tonun belirlenmesi; öneriler bu tona göre ayarlanır.
- Makine öğrenmesi: sistemin zamanla öğrenmesi ve kişiselleşmesi, çocuğun gelişiminin takibi, diğer kullanıcılarla karşılaştırmalı veri.
- Altyapı: arka uçta Python, mobil uygulamada Flutter, maliyet ve erişilebilirlik için bulut tabanlı sistem.

Etik tasarım bu önerinin öne çıkan yanıdır: kamera ve sensör gibi mahremiyet riski taşıyan teknolojiler kullanılmaz, yalnız ebeveynin girdisine dayalı, etik ve açıklanabilir bir yapay zeka modeli hedeflenir. Veriler anonimleştirilecek, ebeveynlerden açık rıza alınacaktır. Çocuk verisi hassas olduğundan KVKK ve bilimsel etik kurallarına uyum temel öncelik olarak belirtilir.

### 3.3 Pazar, rakipler ve iş modeli

Pazar analizi slaytı (ekrandan, 00:20:00): hedef kitle Türkiye'de 0-4 yaş aralığında çocuğu olan ebeveynlerdir; pazar büyüklüğü 5 milyonun üzerinde hedef çocuk nüfusu ve yılda 950.000'in üzerinde yeni doğumdur. Müşteri profili dijital okuryazarlığı yüksek, ilk kez ebeveyn olan, 7/24 erişilebilirlik arayan Y ve Z kuşağıdır. Genç ebeveynlerin %90'ından fazlasının mobil uygulama kullanması mobil çözümü destekler.

Rakipler iki gruptur: küresel veri takip uygulamaları ve yerel canlı uzman platformları. Önerinin farkı, rakiplerin veri takibine odaklanmasına karşılık kriz anında anlık çözüm ve yönlendirme sunması, randevu ve bekleme süresi olmadan 7/24 erişim ve dolar bazlı yüksek fiyatlar yerine her bütçeye uygun bir modeldir.

İş modeli hizmet olarak yazılım (SaaS) ve freemium yapıdadır: temel özellikler ücretsiz, çocuğun gelişimine dair kişiselleştirilmiş analizler ve gelişmiş koçluk desteği aylık ya da yıllık premium abonelikle sunulur. Büyüme için düşük prodüksiyon maliyetli sosyal medya içerikleri, ileride çevrim içi eğitim platformları ve bebek ürünü markalarıyla iş birlikleri düşünülür; dördüncü yılda yurt dışına açılma hedeflenir.

### 3.4 İş paketleri, başarı ölçütleri ve bütçe

Proje takvimi 12 aydır ve beş iş paketinden oluşur (ekrandan, 00:25:00):

| İş paketi | İçerik | Süre (ay) |
|---|---|---|
| İP1 | Analiz, gereksinim ve veri seti oluşturma | 2 |
| İP2 | Yapay zeka modeli geliştirme | 5 |
| İP3 | Mobil uygulama ve arka uç geliştirme | 7 |
| İP4 | Test, entegrasyon ve pilot uygulama | 2 |
| İP5 | Final raporlama ve ticarileşme hazırlığı | 1 |

İP2 ve İP3 üçüncü aydan itibaren paralel yürür. İP1'de literatür taraması yapılır ve etiketli veri oluşturulur; İP4'te 50 kişilik (ideal olarak 100 kişilik) bir ebeveyn pilot grubuyla beta testleri ve kullanıcı kabul testleri yapılır.

Somut başarı ölçütleri: NLP modelinin duygu durumu ve kriz tespitinde %85'in üzerinde doğruluk; pilot testlerin en az 50 (hedef 100) aktif ebeveynle tamamlanması; sistemin önerilerinin pedagojik uygunluğunun uzman görüşüyle %95 oranında örtüşmesi.

Toplam bütçe 900.000 TL olarak verilir; en büyük kalem 480.000 TL ile personel (Ar-Ge) gideridir. <!-- BELİRSİZ: Diğer bütçe kalemleri altyazıda eksik (yaklaşık 00:27:12-00:27:35 arası boş), karede de görünmüyor. -->

Ekip disiplinler arası bir yapıdadır (mühendislik ve sosyal bilimler); bu, araştırma yönteminde disiplinler arası bir yaklaşım olarak sunulur.

## 4. Enerji uyarlamalı mikro veri merkezi yönetim sistemi

### 4.1 Mikro veri merkezi

Üçüncü grup, önerisini açıkça TÜBİTAK 1512 kapsamında sunar. Mikro veri merkezi, geleneksel büyük veri merkezlerinin bileşenlerini (UPS ve PDU gibi güç sistemleri, switch ve router gibi ağ ekipmanları, depolama ekipmanları, sunucular) tek bir kabin ya da birkaç kabinle küçük bir alanda bir araya getiren yapıdır (ekrandan, 00:35:00). Tercih nedenleri: milisaniyelik gecikmenin önemli olduğu uygulamalarda düşük gecikme, modülerlik ve ölçeklenebilirlik, başlangıçta büyük yatırım gerektirmemesi ve hızlı kurulum. Telekomünikasyon altyapıları, KOBİ'ler, bankalar, hastaneler ve eğitim kurumları kullanıcı ve hedef pazardır.

Önerilen sistem (E-MDC), küçük ve orta ölçekli veri merkezlerinin enerji tüketimini çevresel koşullara ve sistem yüküne göre otomatik olarak optimize eden akıllı bir kontrol sistemidir. Amaç enerji verimliliğini artırmak, israfı önlemek ve buna bağlı olarak karbon ayak izini azaltmaktır.

### 4.2 Pekiştirmeli öğrenme ajanı

Toplanan verilerin değerlendirilip en uygun eylemin seçilmesinde pekiştirmeli öğrenme (reinforcement learning, RL) kullanılır. Sensörlerin topladığı veri RL ajanına gelir, ajan en verimli senaryoyu belirleyip eylem alır; alınan eylemler, sağlanan tasarruf ve sistem durumu yönetim panelinde gösterilir. Çalışma ilkesi bir öğrenme döngüsüdür:

- Keşif (exploration): ajan zaman zaman yeni stratejiler deneyerek daha iyi çözümler arar.
- Sömürü (exploitation): ajan öğrendiği en iyi stratejileri uygular.
- Eylemler: fan hızlarını artırma ya da azaltma, UPS modlarını değiştirme, soğutma yoğunluğunu ayarlama, bazı sunucuları düşük güç moduna alma.
- Ödül: enerji tasarrufu pozitif ödül getirir; sistem sıcaklığının kritik seviyeye ulaşması ya da yüksek enerji tüketimi negatif ödül (ceza) getirir.

Böylece ajan zaman içinde enerji verimliliği ile sistem güvenliği arasındaki dengeyi öğrenir.

### 4.3 PUE ve tasarruf hesabı

Veri merkezinin enerjiyi ne kadar verimli kullandığı PUE (Power Usage Effectiveness, güç kullanım etkinliği) ile ölçülür:

$$\text{PUE} = \frac{\text{toplam tesis enerjisi}}{\text{BT ekipmanı enerjisi}}$$

Sunumdaki örnek adım adım şöyledir:

- Verilen: BT ekipmanı (sunucu, depolama, ağ) 6 kW; destek sistemleri (soğutma, UPS, PDU, aydınlatma) 4 kW.
- Toplam: $6 + 4 = 10$ kW.
- PUE: $10 / 6 \approx 1{,}67$. Yani her 1 birim BT enerjisi için yaklaşık $4/6 \approx 0{,}67$ birim destek enerjisi harcanır; 1 kW BT işi için toplam yaklaşık 1,67 kW harcanır.
- Paylar: BT $6/10 = \%60$, destek sistemleri $\%40$.
- E-MDC destek tüketimini 4 kW'tan 3 kW'a düşürürse: toplam 9 kW, PUE $= 9/6 = 1{,}5$; birim BT enerjisi başına destek enerjisi $3/6 = 0{,}50$; destek payı $3/9 \approx \%33$.

Bu düşüşün getirileri dört başlıkta sunulur:

- Doğrudan maliyet tasarrufu: 1 kW tasarruf, sürekli çalışan bir sistemde yılda $24 \times 365 = 8760$ saat, yani 8760 kWh demektir. Sanayi elektriği için ortalama 5 TL/kWh alınırsa $5 \times 8760 = 43.800$ TL yıllık tasarruf eder. Çok şubeli bir banka gibi birden fazla mikro veri merkezi olan bir kurumda tasarruf katlanır.
- Sürdürülebilirlik: kWh başına ortalama 0,492 kg CO$_2$ salımı kabulüyle $8760 \times 0{,}492 \approx 4310$ kg, yani yaklaşık 4,31 ton CO$_2$ yıllık salım önlenir.
- Pozitif geri besleme: destek enerjisi azalınca daha az ısı oluşur, daha az ısı daha az soğutma, daha az soğutma daha az enerji demektir.
- Ekipman ömrü: daha düşük sıcaklık daha az termal stres, dolayısıyla daha düşük donanım değiştirme maliyeti demektir.

Sayısal değerler python ile doğrulandı ($10/6 = 1{,}667$; $9/6 = 1{,}5$; $5 \times 8760 = 43.800$; $8760 \times 0{,}492 = 4309{,}92$).

> **Ders sonrası not:** Sunumda salım değeri "1 kW elektrik üretiminde 0,492 kg" diye söylendi; güç (kW) değil enerji (kWh) birimi kullanılmalıdır: 1 kWh başına 0,492 kg CO$_2$. Hesap da zaten 8760 kWh üzerinden yapılmıştır.

### 4.4 Teknik mimari ve donanım

Ürünün mimarisi dört bloktan oluşur:

- Sensörler: sıcaklık, nem, akım ve güç gibi kritik verileri toplar. <!-- BELİRSİZ: Verilerin kontrolcüye iletildiği protokoller altyazıda "ITC veya YOL" diye geçiyor; büyük olasılıkla I²C ve başka bir seri haberleşme protokolü kastediliyor, karede doğrulanamadı. -->
- Kontrolcü: verileri işleyip bulutta ya da yerel sunucuda çalışan arka uçtaki optimizasyon motoruna gönderir. İletişim ESP32 üzerindeki Wi-Fi ve Bluetooth ile sağlanır.
- Optimizasyon motoru: sistemin "kalbi" olan, uyarlamalı kararlar üreten RL ajanı. Ajan üç kaynaktan veri alır: anlık sensör verileri, geçmiş zaman serisi verileri ve anlık sistem yükü.
- Yönetim ve kontrol paneli: müşterinin anlık izleme ve kontrol arayüzü. Panel enerji tüketimi, sıcaklık ve nem gibi değerleri anlık gösterir, trend ve anomaliler için tarihsel grafikler sunar, belirlenen eşikler aşıldığında anlık bildirim gönderir.

Sistem uzaktan (over-the-air) güncelleme ve güvenli veri iletimi destekler. Donanım modülü mevcut mikro veri merkezlerine sonradan takılabilecek (retrofit) kompakt bir muhafaza içinde tasarlanır; kritik elektriksel ve çevresel ölçümlerin %1 hassasiyetle alınması temel başarı ölçütlerinden biridir. Geleneksel sistemlerin statik kurallarına karşılık RL ajanı sürekli öğrenerek dinamik soğutma ayarları, optimize edilmiş fan döngüleri ve UPS yük yönetimi kararları üretir; hedef %15-%25 arası enerji tasarrufudur.

> **Ders sonrası not:** Sunumda ajanın PUE değerini "maksimize ettiği" söylendi. PUE'nun alt sınırı 1'dir ve düşük PUE daha verimli demektir; ajanın amacı PUE'yu düşürmektir.

### 4.5 Rakip analizi, iş modeli, plan ve bütçe

Rakip karşılaştırma tablosu (ekrandan, 00:45:00):

| Özellik | Büyük DCIM çözümleri | Yerli rakipler | E-MDC |
|---|---|---|---|
| Otonom optimizasyon | Pahalı / opsiyonel | Yok | Var (RL ajanı) |
| Kurulum kolaylığı | Düşük | Orta | Çok yüksek |
| Maliyet | Çok yüksek | Orta | Uygun |
| Hedef kitle | Kurumsal | Kısıtlı | KOBİ ve orta ölçek |

Büyük DCIM (veri merkezi altyapı yönetimi) çözümleri çok fonksiyonlu ama on binlerce dolara varan fiyatlarıyla küçük ve orta işletmelere uygun değildir; yerli rakipler çoğunlukla yalnız izleme ve raporlama (sıcaklık, nem ölçümü) yapar. Fiyatlandırma 4.500 TL tek seferlik yazılım lisansı ve yıllık 3.000 TL'lik SaaS destek paketi olarak planlanır. Pazara giriş üç aşamalıdır: pilot müşterilerle doğrudan satış ve referans oluşturma, sistem entegratörleri ve BT danışmanlık firmalarıyla iş birliği, sektörel yayınlar ve çevrim içi platformlarda dijital pazarlama. İş modeli tek seferlik satışın yanında abonelik ve profesyonel hizmetlerle (kurulum, danışmanlık, bakım) tekrar eden gelire dayanır.

Teknolojik doğrulama 12 ay ve dört iş paketinde planlanır: ilk 4 ayda sensör seçimi, kontrol kartı (PCB) tasarımı, üretimi ve ilk fonksiyonel testler (çalışır bir donanım ön prototipi); 1.-8. aylarda ESP32 tabanlı gömülü yazılım; ardından arka uç altyapısı ve gösterge paneli; son pakette enerji optimizasyonu algoritmaları, pilot müşteri ortamında kurulum ve en az %15 enerji tasarrufunun kanıtlanması. Başarı ölçütleri teknik (sensör verilerinin %1 hassasiyetle toplanması ve kesintisiz donanım-yazılım entegrasyonu), performans (pilot ortamda en az %10 tasarruf), ürünleşme (ticari ürüne dönüşmeye hazır, kararlı ön prototip) ve raporlama (kapsamlı teknik doğrulama raporu) başlıklarında tanımlanır.

Bütçe dağılımı (ekrandan, 00:50:00): personel giderleri 540.000 TL, teçhizat ve yazılım 189.840 TL, malzeme giderleri 69.342 TL, hizmet alımları ve diğer yaklaşık 100.000 TL. Kalemlerin toplamı 899.182 TL'dir (python ile toplandı); sunumda toplam destek talebi yaklaşık 900.000 TL olarak söylenir. Personel giderinin en büyük kalem olması, kurucu ortakların süreçte aktif çalışacak olmasıyla açıklanır.

## 5. Ev yemeği üreticileri için sanal restoran platformu

### 5.1 Sorunlar

Dördüncü grup, evinde yemek üretmek isteyen bireylerle güvenilir, sağlıklı ev yemeğine ulaşmak isteyen kullanıcıları aynı platformda buluşturan, yapay zeka destekli bir dijital ekosistem önerir. Ekrandaki slayt (ekrandan, 00:55:00) dört sorunu tanımlar:

- Fırsat eşitsizliği (Sorun 1): bireylerin ekonomik ve mesleki fırsatlara erişiminin sınırlı olması, potansiyellerini değerlendirememelerine ve üretime yeterince katılamamalarına neden olur.
- Sosyal eşitsizlik (Sorun 2): farklı sosyoekonomik gruplar arasında gelir dağılımında adaletsizlik ve fırsat eşitsizliği vardır.
- Sağlıksız beslenme (Sorun 3): zaman yetersizliği ve bilgi eksikliği hazır ve sağlıksız gıdalara yönelmeye, bu da obezite ve sağlık sorunlarına yol açar; Türkiye'de obezite oranı yaklaşık %30 seviyesine ulaşmıştır.
- Uzman iş gücü erişimsizliği (Sorun 4): sağlık, beslenme ve girişimcilik alanındaki uzmanların (örneğin diyetisyenler) yeterli dijital ve fiziksel çalışma alanına erişememesi, yetkinliklerini kullanmalarını zorlaştırır.

### 5.2 Çözüm ve gelir modeli

Önerilen ürün, farklı bireylerin ürettiği yemekleri tek çatı altında toplayan sanal bir restoran ağıdır; her sanal restoran kendi mutfağında üretim yapan bir bireye aittir ve süreçler mobil ve web uygulaması üzerinden yönetilir. Üç bileşen vardır: küçük girişimcilerin ev yemeklerini düşük maliyetle ulaştırdığı sanal restoranlar; tek bir firmaya bağlı kalmadan çeşitlilik sunan abonelik usulü yemek paketleri; uzman diyetisyenlerle kişisel hedeflere uygun beslenme programı oluşturan ve kullanıcıyı uygun ürün ve satıcılarla eşleştiren çevrim içi diyetisyen desteği.

Gelir modeli üç kalemlidir: web sitesindeki reklam gelirleri ve premium hizmetler, verilen her siparişten alınan kâr payı, sanal restoran sahiplerinden alınan küçük ücretler.

### 5.3 Pazar, pazarlama ve plan

Pazar slaytı (ekrandan, 01:00:00): Türkiye'de yaklaşık 15 milyon kişi yemeklerini çevrim içi sipariş eder; bu yılda yaklaşık 250 milyon porsiyon çevrim içi yemek siparişine karşılık gelir ve siparişlerin %75'i çevrim içidir. Grup, bu verilerin konunun yalnız teorik değil pratik bir karşılığı olduğunu gösterdiğini belirtir.

Pazarlama politikası agresif pazarlama yerine kullanıcı davranışını ve güven ilişkisini merkeze alır; dört başlığı promosyonlar (platformu denemeyi teşvik eden küçük indirimler), ödüller (hediye kuponları ve kampanyalar), içerik üreticileriyle iş birlikleri (yemek içeriği üretenlerin sanal restoran açmaya teşvik edilmesi) ve hâlihazırda küçük ölçekte yemek satan girişimcilerin tek çatı altında toplanmasıdır. Ortaklık yapısında kurucular çoğunluk hissesini korur, %30'luk bir melek yatırımcı payı bırakılır; gerekçe karar alma süreçlerinde kontrolün kurucularda kalmasıdır.

İki yıllık hedefler slaytı (ekrandan, 01:05:00) altı faz verir: Faz 1'de pilot bölge olarak büyük bir şehirde hizmete başlanması; Faz 2'de üniversite öğrencilerinin yoğun olduğu şehirlere yayılma; Faz 3'te kâr payının bir kısmının doğaya ve eğitime harcanması; Faz 4'te dönemsel staj olanakları; Faz 5'te sanal restoran sahipleri ve deneyimli girişimcilerin bir "Geleceğin Girişimcileri" platformunda buluşturulup eğitim ve mentorluk verilmesi; Faz 6'da bu girişimcilerin ekibe dahil edilmesi.

Yatırım gerekçesi olarak modelin mevcut yemek sipariş uygulamalarından farkı vurgulanır: ürün sağlayanlar bireysel küçük girişimcilerdir, yapı sağlıklı beslenmeyi merkeze alır ve büyük restoran yatırımı gerektirmeden küçük üreticilerin satış yapabilmesini sağlar.

## 6. Kampüs içi araç paylaşım platformu

Beşinci öneri tek kişilik bir ekip tarafından sunulur; analiz, geliştirme, test ve doğrulama süreçlerinin tamamı sunucu tarafından yürütülür.

Problem: üniversite kampüslerinde ciddi trafik ve park sorunu vardır; araçlar çoğunlukla tek kişiyle kullanılır, bu da yakıt maliyetini ve çevresel etkiyi artırır. Kampüs içinde sürdürülebilir ulaşımı destekleyen, üniversite topluluğuna özel, güvenli ve kontrollü bir araç paylaşım sistemi yoktur; bu durum plansız ve güvensiz çözümlere yol açar.

Çözüm: üniversite topluluğuna özel bir araç paylaşım platformu. Üniversite uzantılı e-posta doğrulamasıyla kapalı ve daha güvenli bir ekosistem oluşturulur. Sistemde sürücü ve yolcu için rol tabanlı kullanıcı akışı, ilan tabanlı eşleştirme ve filtreleme, mesafe ve rota bilgisine dayalı ücret hesaplama, kullanıcı puanlama ve geri bildirim, yetkilendirme ve erişim kontrolü bulunur. Mimari istemci-sunucu yapısındadır: mobil uygulama yalnız arayüzü sunar, tüm iş mantığı ve doğrulama arka uç servislerinde yürür; veri tabanında kullanıcı, ilan, eşleşme ve puanlama verileri tutulur.

Prototip arayüz slaytında (ekrandan, 01:15:00) dört temel ekran görülür: giriş ve kayıt, ilan oluşturma (kalkış, varış, tarih-saat, boş koltuk ücreti), eşleşmeler (mesafe, puan ve ücretle listelenen sürücüler) ve profil ile puanlama. Sunucu bu ekranların geliştirilmiş değil, prototip olarak tasarlanmış olduğunu düzeltir.

Literatür ve pazar analizinde şehirler arası yolculuk paylaşımı uygulamaları ve ticari yolculuk platformları incelenir; bunların kampüsteki kısa mesafe ve kapalı doğrulama ihtiyacına uygun olmadığı belirtilir. Yenilikçi yönler: üniversiteye özel kapalı doğrulama, kampüs odaklı kısa mesafe çözümü ve etik veri işleme. Etik açıdan proje KVKK'ya uygun tasarlanır, konum verisi en az düzeyde işlenir, üniversite e-posta doğrulaması kullanılır ve veri saklama süreleri sınırlandırılır.

Başarı ölçütleri pilot süreçte ölçülür: en az 10 aktif kullanıcı, en az 5 başarılı sürücü-yolcu eşleşmesi, temel sistem bileşenlerinin kararlı çalışması ve kullanıcı geri bildirimlerinde güven ve kullanılabilirlik algısı. Zaman çizelgesi 18 ay ve dört fazdır: ilk 3 ayda analiz, senaryolar, sistem mimarisi ve veri modeli; 4.-9. aylarda mobil uygulama, arka uç ve API servisleri, kimlik doğrulama ve eşleştirme modülleri; sonraki fazlarda test, pilot ve sonuçların değerlendirilmesi.

Bütçe 360.000 TL olarak öngörülür; niş ve küçük bir proje olduğu için düşük tutulmuştur:

| Kalem | Tutar | Pay |
|---|---|---|
| Personel ve yazılım geliştirme | 160.000 TL | yaklaşık %44 |
| Yazılım ve altyapı | 90.000 TL | %25 |
| Test, pilot ve doğrulama | 70.000 TL | yaklaşık %19 |
| Yaygınlaştırma ve raporlama | 40.000 TL | yaklaşık %11 |

Kalemlerin toplamı 360.000 TL'dir; paylar python ile hesaplandı (%44,4; %25,0; %19,4; %11,1).

## 7. Banka uygulamasına gömülü su tüketimi takip modülü

### 7.1 Problem: su kıtlığı

Son grup, bir bankacılık uygulaması içinde çalışacak bir su tüketimi takip modülü önerir. Çıkış noktası, hayatın en temel kaynağı olan sudur. Grup, küresel eğilimler raporlarında (karede raporun adı NIC Küresel Eğilimler Raporu olarak geçer; ekrandan, 01:30:00) su kıtlığının iklim değişikliği, nüfus artışı ve su kaynaklarının kirlenmesi nedeniyle arttığının ve ileride bölgeler ve devletler arasında su çatışmaları yaşanabileceğinin vurgulandığını aktarır; riskli bölgeler arasında Orta Asya ve Fırat-Dicle havzası sayılır. Türkiye'nin su stresi altındaki ülkelere yaklaştığı ve yakın zamanda bazı büyük şehirlerde suyun belirli saatlerde kesildiği örnek olarak verilir.

### 7.2 Çözüm

Bugün hane ya da şirket, su faturasını çoğunlukla yalnız bir önceki ayın harcamasına bakarak tahmin eder. Önerilen sistem bireysel ve kurumsal müşterilerin su tüketimini gerçek zamanlı ve anlaşılır biçimde göstererek tasarruf davranışını güçlendirmeyi amaçlar; temel ilke "ölçemediğimiz şeyi yönetemeyiz"dir. Sistem iki kısımdan oluşur (ekrandan, 01:25:00):

- Veri toplama ve işleme: kamu kurumlarıyla (su idareleri) entegre olarak faturadaki tüketim verisinin API ile sisteme aktarılması; bankadaki otomatik ödeme talimatları ve kamu verilerinin tek bir veri çatısında birleştirilmesi; makine öğrenmesi tabanlı anlık ve tahmine dayalı veri analizi.
- Kullanıcı arayüzü ve kurumsal panel: mobil bankacılık temelli müşteri arayüzü; işletmeler için sektör karşılaştırmaları ve kurumsal sürdürülebilirlik raporlarına veri akışı.

Ürün akışında kullanıcı faturasını sisteme girer ya da banka, kurumla entegre çalışarak faturaları otomatik ekler; müşteri ile fatura eşleştirilir, harcama anından itibaren bir veri havuzu oluşur, bu veriler makine öğrenmesi modelleriyle analiz edilip tahminler kullanıcıya gösterilir.

### 7.3 Teknoloji ve arayüz

Teknoloji altyapısı:

- Veri entegrasyonu: kamu kurumları ve bankalar arasında çift yönlü veri entegrasyonu; fatura tüketim verisinin otomatik akışı; veri temizleme, kullanıcı doğrulama ve şema eşleştirme.
- Makine öğrenmesi: gelecek ay tüketimi için zaman serisi tahmini, aşırı tüketim için anomali tespiti, benzer tüketim profillerinin gruplanması (kümeleme), davranış analizi ve segmentasyon.
- Mobil: mevcut banka uygulamasına gömülü, iOS ve Android destekli modül; bildirim sistemi.
- Veri güvenliği: banka ve kamu verisi kullanıldığı için regülasyonlara ve KVKK'ya uyum.

Mobil arayüz slaytı (ekrandan, 01:30:00) beş ekran gösterir: tanıtım ve aktivasyon; ana gösterge paneli (aylık su ayak izi, tahmini fatura tutarı, "bölgenizdeki ortalamaya göre %15 daha tasarruflusunuz" gibi karşılaştırma); detaylı analiz (aylara göre ton cinsinden tüketim ve fatura grafiği, aylık fatura kırılımı); hedef ve tasarruf (yüzde olarak tasarruf hedefi belirleme, tahmini fatura kazancı ve tasarruf ipuçları); kolektif etki (topluluğun toplam tasarrufu). Bölgesel karşılaştırma haritası, pandemi döneminde kullanılan ve bölgedeki durumu gösteren uygulamalara benzetilir.

Etki analizinde kullanıcıya (gerçek zamanlı takip, aylık karşılaştırma ve tasarruf analizi), bankaya (mobil bankacılığa eklenen sürdürülebilir bir ürün, müşteri bağlılığının artması) ve makro düzeyde (sürdürülebilir su yönetimine veri temelli katkı, geniş ölçekli davranış değişikliği) etkiler sayılır. Plan: 2026'nın ilk çeyreğinde veri modeli ve API entegrasyonu; ikinci ve üçüncü çeyrekte mobil arayüz tasarımı, karşılaştırma modellemesi ve veri işleme entegrasyonu; son çeyrekte tüketim hesaplama ve tahmin modelleri, performans optimizasyonu, model doğrulama ve testler; 2027'de piyasaya çıkış.

## 8. Hocanın kapanış uyarısı

Oturum boyunca hoca sunumlar arasında kısa yorumlar yapar. Ebeveyn destek uygulaması için sunumun belli açılardan çok iyi olduğunu ve önerinin biraz daha derlenip toparlanarak gerçek bir başvuruya dönüştürülmesinin önünde büyük bir engel görmediğini söyler.

Son sunumdan sonra hoca bütün gruplara kısa bir genel uyarı yapar. Konsept gereği bir 1512 başvurusu yapılmaktadır; dolayısıyla sunumlar da bu başvuruya uygun olmalıdır. Sunum yapılırken karşıdaki kişi ders projesini dinleyen bir hoca ya da bir grup öğrenci değildir: yapılan şey, değerlendirme sürecinin bir aşaması olarak 1512 başvurusunun sunumudur ve sunumlar buna göre organize edilmelidir.

> **Hocanın vurgusu:** Bir ders projesi anlatmıyorsunuz; 1512 başvurunuzun sunumunu yapıyorsunuz. Sunumu bu değerlendirme aşamasının bir parçası olarak kurun.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:08:33): Ev yemeği satışı yapılan bir platformda satıcıların güvenilirliği nasıl sağlanabilir?

> **Derste verilen cevap:** Grup bu konuya raporda değindiğini, sunumda atladığını söyler. Önerilen önlemler: kamu kurumlarını da devreye sokarak bir denetim mekanizması kurmak; platforma katılmak isteyen satıcıdan üretim yerinin temizliği gibi asgari şartları baştan sağlamasını istemek; kullanıcıların satıcıları puanladığı bir puanlama sistemiyle satıcının zaman içindeki güvenilirliğini izlemek. Soruyu soran kişi ilk akla gelenin hijyen standardı olduğunu, bu yolla takibin mümkün olabileceğini ekler.

## Dersin Toparlaması

Bu oturumda altı TÜBİTAK 1512 önerisi sunuldu: genetik algoritma ile montaj hattı dengeleme, ebeveynler için NLP ve duygu analizine dayalı bir karar destek uygulaması, pekiştirmeli öğrenmeyle enerji tüketimini optimize eden bir mikro veri merkezi yönetim sistemi, ev yemeği üreticileri için sanal restoran platformu, kampüs içi araç paylaşım platformu ve banka uygulamasına gömülü bir su tüketimi takip modülü. Sunumlar aynı başvuru iskeletini izledi: problem, çözüm ve yenilikçi yön, teknoloji, pazar ve rakip analizi, iş modeli, iş paketleri, ölçülebilir başarı ölçütleri ve bütçe. Sayısal iddiaların hesapla desteklenmesi (PUE ve tasarruf hesabı gibi), başarı ölçütlerinin somut yazılması ve hassas veri içeren projelerde etik ve KVKK önlemlerinin tasarıma baştan yerleştirilmesi öne çıkan iyi örneklerdi.

Hocanın kapanıştaki uyarısı bütün gruplar için ortaktır: sunum bir ders projesi anlatımı değil, gerçek bir 1512 başvurusunun değerlendirme aşamasındaki sunumu olarak düşünülmeli ve buna göre organize edilmelidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
