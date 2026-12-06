# Ders 14 Genişletilmiş Notu: TÜBİTAK 1512 Proje Önerisi Sunumları (Son Oturum)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun biçimi
- 2. Sunum 1: Akıllı ve proaktif evde yaşlı takip ve bakım asistanı
- 3. Sunum 2: Tıbbi görüntüleme için yapay zeka tabanlı API servisi
- 4. Sunum 3: Yapay zeka destekli kestirimci bakım platformu
- 5. Sunumların karşılaştırılması

## 1. Oturumun biçimi

Bu kayıt bir konu anlatımı değildir. Dönem projesi olarak hazırlanan, girişimcilik destek programına (TÜBİTAK 1512 tarzı) başvuru niteliğindeki proje önerilerinin sunulduğu oturumların sonuncusudur. Kayıt bir Zoom oturumudur; slaytlar öğrencilerin ekran paylaşımından gelir. Hoca grupları sırayla çağırır, her sunumdan sonra soru olup olmadığını sorar. Bu oturumda soru gelmez ve hoca sunumlar hakkında akademik bir değerlendirme yapmaz.

Üç grup sunum yapar. Sunumlar, önceki oturumlarda da görülen proje önerisi iskeletini izler:

- Problem tanımı ve gerekçe (çoğunlukla istatistiklerle)
- Önerilen çözüm ve yenilikçi yön
- Kullanıcı senaryosu ve teknik mimari
- İş paketleri ve zaman çizelgesi
- Bütçe
- Rakip analizi ve konumlandırma
- İş modeli, pazarlama ve finansal plan
- Başarı ölçütleri, beklenen sonuçlar ve yaygın etki

## 2. Sunum 1: Akıllı ve proaktif evde yaşlı takip ve bakım asistanı

### 2.1 Problem ve amaç

Proje, yaşlı bireylerin evde ya da huzurevi gibi kurumlarda daha güvenli ve bağımsız yaşamasını hedefler. Problem, yaşlıların tek başına kaldığı durumlarda yaşadığı zorluklardır. Grup, mevcut yöntemlerin iki eksiğini öne çıkarır: kontrol yapıları sınırlıdır ve proaktif değildir. Mevcut sistemler çoğunlukla olay gerçekleştikten sonra haber verir.

Önerilen yenilikçi yaklaşımlar yapay zeka, çok sayıda sensör, giyilebilir teknolojiler ve duygusal destek sistemleridir. Duygusal destek tarafında günlük etkileşimler, hatırlatıcı mesajlar ve bilgilendirici bildirimlerle yalnızlık hissinin azaltılması amaçlanır. Bunun somut örneği "dijital çerçeve"dir: aile bireylerinin ve sevdiklerinin fotoğraflarının sürekli bir akış içinde gösterildiği bir ekran. Hem hatırlatıcı hem destekleyici bir işlev görmesi düşünülür.

### 2.2 Önerilen çözüm ve ürün

Çözümün merkezinde süreci reaktif değil proaktif yönetmek vardır:

- Sensörlerle sürekli veri izleme
- Yapay zekayla davranış analizi ve anomali tespiti
- Mobil uygulama ve panel üzerinden gerçek zamanlı bildirim

Giyilebilir cihaz seçimi bir kullanılabilirlik kararıdır. Grup, acil durum butonu gibi vücut üzerinde taşınması gereken basit cihazların yaşlı birey tarafından takılmaması, takılmak istenmemesi ya da unutulması sorununa dikkat çeker. Bu yüzden akıllı yüzük gibi rahat, takıldığı unutulabilecek giyilebilir teknolojiler önerilir.

Ürün; sensörler, bulut altyapısı, yapay zeka modelleri, mobil uygulama ve dijital panelden oluşan entegre bir çözümdür. İki teknik vurgusu vardır:

- **Çoklu sensör füzyonu:** Tek başına bir sensörün doğruluğu çoğu zaman yeterli değildir. Farklı sensörlerden gelen veriler birleştirilince daha doğru, güvenilir ve anlamlı sonuçlar elde edilir.
- **Kişiye özel yapay zeka:** Model genel bir kural yerine bireyin kendi normal davranışını ve rutinini öğrenir; anomali, o kişinin rutininin dışına çıkılması olarak tanımlanır.

### 2.3 Kullanıcı senaryosu

Slayttaki senaryo maddeleri şunlardır (ekrandan, 00:15:00):

- Sensörler kullanıcıyı günlük yaşam içinde izler.
- Veriler buluta aktarılır ve yapay zeka tarafından analiz edilir.
- Düşme veya rutin dışı durum algılandığında sistem uyarı verir.
- Aile üyeleri ya da mobil uygulama anında bildirim alır.
- Dijital panel üzerinden güncel durum ve geçmiş aktiviteler görüntülenir.

Aynı slayttaki akış şeması sırasıyla şu adımlardan oluşur:

```text
Sensörler veri toplar -> Bulut aktarımı -> Yapay zeka analizi
  -> Anomali / düşme tespiti -> Mobil bildirim -> Panelde görüntüleme
```

Sunumu yapan öğrenci, sistemin bireyin rutinini öğrendikten sonra rutin dışı durumları erken aşamada, hatta düşme gibi olaylar gerçekleşmeden yakalamayı hedeflediğini vurgular. Riskli bir durumda hem kullanıcı hem de ilgili kişiler (aile, bakım veren) bilgilendirilir.

### 2.4 Teknoloji mimarisi

Mimari beş katmandan oluşur:

- **Sensör katmanı:** veri toplama. <!-- BELİRSİZ: toplanan büyüklüklerin adı altyazıda bozuk ("iğme, hareket ve ortamın hassasiyetleri"); hareket dışındakiler net değil. -->
- **Ağ geçidi (gateway):** verinin ön işlenmesi ve buluta güvenli gönderimi.
- **Bulut altyapısı:** API, veritabanı ve veri işleme hattı (pipeline).
- **Yapay zeka motoru:** rutin analizi, anomali tespiti, düşme algılama.
- **Uygulama katmanı:** mobil uygulama, dijital panel, anlık bildirimler ve dijital çerçeve.

### 2.5 İş paketleri, takvim ve bütçe

Proje 12 ay sürer ve 5 iş paketinden oluşur:

- İP1: Sensör ve donanım geliştirme
- İP2: Veri toplama ve bulut altyapısı
- İP3: Yapay zeka modelleri
- İP4: Mobil uygulama ve dijital panel
- İP5: Entegrasyon ve pilot testler

Yapay zeka modelleri ile entegrasyon ve pilot test paketlerine diğerlerinden daha uzun süre ayrılır. Gerekçe, kişiye özel rutini tespit edebilmek ve modellerin doğruluğunu prototip üzerinde doğrulayabilmektir. Takvim 1 Ocak'ta başlayacak biçimde çizilmiştir.

Toplam bütçe 483.722 TL'dir. En büyük kalem yaklaşık 360 bin TL ile personel gideridir; bu toplamın yaklaşık %74'üdür (ara adım eklendi: $360.000 / 483.722 \approx 0{,}744$). Malzeme ve seyahat kalemleri daha düşüktür. Seyahat bütçesi, huzurevleri ve belediyelerle iş birliği içeren fuarlarda projeyi tanıtmak için planlanır.

### 2.6 Rakip analizi ve projenin avantajları

Grup, pazardaki rakip çözümlerin genellikle tek sensörlü ve kural tabanlı olduğunu ya da yalnız acil durum butonu mantığıyla çalıştığını belirtir. Bu çözümlerde gerçek zamanlı analiz, kişiye özel yapay zeka ve çoklu sensör füzyonu yoktur. Düşme algılamada yanlış alarm (false positive) oranları yüksektir; giyilebilir cihaz zorunluluğu yaşlı birey için kullanmayı unutma riskini doğurur; bildirimler çoğu zaman olay gerçekleştikten sonra gelir.

Slayttaki "Projenin avantajları" listesi şöyledir (ekrandan, 00:20:00):

- Çoklu sensör füzyonu
- Giyilebilir ve sabit sensör birleşimi
- Kişiye özel yapay zeka modelleri
- Rutin analizi ve anomali tespiti
- Dijital çerçeve ve mobil uygulama
- Gerçek zamanlı bildirim
- Ürün tıbbi cihaz sınıfına girmediği için ruhsat alma zorunluluğu bulunmaz.
- Tek seferde yapılan ödeme sayesinde yaşlı bakım masrafları düşer.
- Teknokent firması olarak kurulacağı için kira gibi giderler düşük olur.

> **Ek bilgi (derste anlatılmadı):** Düşme algılama ve sağlıkla ilgili uyarı üreten bir yazılımın tıbbi cihaz sayılıp sayılmayacağı, ürünün beyan edilen kullanım amacına bağlıdır. Teşhis ya da izleme amacı iddia edilirse yazılım büyük olasılıkla tıbbi cihaz yazılımı (SaMD) kapsamına girer. Aynı oturumdaki radyoloji önerisi bu yüzden belgelendirme sürecini planına almıştır.

### 2.7 Beklenen sonuçlar ve yaygın etki

Beklenen sonuçlar: çoklu sensör ve giyilebilir teknolojiye dayalı entegre bir yaşlı takip prototipi; pilot uygulamada doğruluk, güvenilirlik ve kullanıcı deneyiminin ölçülmesi; prototipin ürünleşmeye uygun teknik olgunluğa ulaşması.

Yaygın etki olarak toplumsal fayda (yaşlıların evde ve kurumlarda daha huzurlu yaşaması), erken tespitle sağlık hizmetlerindeki yükün ve bakım maliyetlerinin azalması, aile ve bakım verenler için güven ve erişilebilirlik, IoT, yapay zeka ve sağlık teknolojileri alanında yeni Ar-Ge çalışmalarına temel oluşturma ve yerli bir dijital sağlık ürünü kazandırma sayılır.

## 3. Sunum 2: Tıbbi görüntüleme için yapay zeka tabanlı API servisi

Sunumun başlığı "Radyolojinin Geleceği: Akıllı, Erişilebilir, Sınırsız", alt başlığı "Tıbbi Görüntüleme Süreçlerini Dönüştüren Yapay Zeka Tabanlı API Servisi"dir (ekrandan, 00:25:00). Grup, sunumu bir destek programı jürisine hitap eder biçimde kurgular.

### 3.1 Problem: yoğunluk ve insan kaynağı

Sunum günlük bir senaryoyla açılır: hastanede koridor kalabalığı, doktorun hastaya çok kısa zaman ayırabilmesi, MR ya da tomografi için haftalar sonrasına randevu verilmesi. Grup bu sorunların ortak nedenini yoğunluk ve uzman sayısının yetersizliği olarak koyar. Radyoloji raporunun sisteme düşmesinin devlet hastanelerinde bir hafta ile on gün, üniversite hastanelerinde aylar sürebildiği söylenir. Amaç, görüntü analizi yükünü doktorun üzerinden almak ve yorgunluğa bağlı hata payını azaltmaktır.

Sorunun ikinci boyutu teknik altyapıdır. Hastaneler yeni teknolojiye ulaşmak için çok pahalı cihaz yatırımları yapmak zorunda kalır; yapay zeka entegrasyonları kapalı devre sistemlerle ve ağır donanımlarla satılır. Mevcut görüntü arşivleme ve iletişim sistemleri ile iş istasyonları "yüksek duvarlı bahçeler" haline gelmiştir: marka bağımlılığı (vendor lock-in) ile veri donanımın içine hapsedilir, entegrasyon zorlaşır, lisans maliyetleri yüksektir.

Grup bunu bir benzetmeyle anlatır: rakipler hastanelere "devasa gemiler" yapıp satmaya çalışırken, öneri mevcut gemilere yön veren bir "pusula" olmak ister. Yani mevcut sistemlerin yerine geçmek değil, onlara eklenmek hedeflenir.

### 3.2 Çözüm: akıllı radyoloji kopilotu

Sistemin akışı slaytta şöyle gösterilir (ekrandan, 00:30:00):

```text
Girdi: Tıbbi görüntü (DICOM) -> Yapay zeka modeli -> 3 çıktı
  1. Skorlama: anomali olasılığını gösteren bir yüzde (örn. %92)
  2. Sınıflandırma ve haritalandırma: görüntü üzerinde anomalinin
     yerini ve türünü gösteren ısı haritası
  3. Ön tanı raporu: bulguları özetleyen, yapılandırılmış metin çıktısı
```

Slaytın altında tüm çıktıların DICOM, HL7 ve FHIR standartlarıyla uyumlu olduğu yazar. Sözlü anlatımda modelin EfficientNet ve U-Net sinir ağlarını kullanacağı söylenir; U-Net görüntü katmanlarını ayırmak (bölütleme) için kullanılır. Açık kaynak ağlar kullanıldığı için başlangıç maliyetinin düşük olacağı belirtilir.

> **Ek bilgi (derste anlatılmadı):** DICOM tıbbi görüntülerin saklanması ve aktarılması için kullanılan standarttır; HL7 ve FHIR ise sağlık bilgi sistemleri arasında klinik veri alışverişi için kullanılan standartlardır. U-Net, piksel düzeyinde bölütleme için yaygın kullanılan kodlayıcı-çözücü yapılı bir ağdır; EfficientNet ise sınıflandırmada kullanılan, ölçeklenmesi dengelenmiş bir evrişimli ağ ailesidir.

Ürün bir yazılım paketi olarak değil, API hizmeti olarak sunulur. Böylece mevcut görüntü arşivleme sistemlerine (PACS) ve hastane bilgi yönetim sistemlerine (HBYS) kolayca entegre olur. Fiyatlandırma kullandıkça öde modelidir: istek başına yaklaşık 10-15 TL. Bu, hastaneyi büyük bir başlangıç yatırımı riskine sokmaz.

### 3.3 Neden şimdi ve neden Türkiye

Grup, küresel medikal yapay zeka pazarının hızla büyüdüğünü bir grafikle gösterir. <!-- BELİRSİZ: pazar büyüklüğü rakamları altyazıda bozuk ("2 milyar dolar", "30-20 milyar dolar"); doğru değerler karede doğrulanamadı. --> Veri hacmi büyürken raporlayacak doktor sayısının aynı hızla artmadığı, bu yüzden bir pazar açığı oluştuğu savunulur.

Başlangıç pazarı olarak Türkiye seçilir. Gerekçe, Türkiye'nin MR ve BT çekim sayısında OECD ülkeleri arasında en üst sırada olduğu ve her bin kişiden yaklaşık iki yüzünün bu çekimlerden birini yaptırdığıdır. Bu yoğunluk hekimler için iş yükü krizi, girişim için ise algoritmayı eğitmek ve geliştirmek üzere bir veri fırsatıdır.

> **Ders sonrası not:** Sunumda bu sıralamanın "gelişmiş 100 ülke arasında" yapıldığı söylendi; OECD'nin üye sayısı büyük olasılıkla 38 civarındadır, karşılaştırma OECD ülkeleri arasındadır.

### 3.4 Gelir modeli ve hedefler

Strateji, hastane hastane gezmek yerine HBYS firmaları ve PACS üreticileriyle entegrasyon ortaklığı kurmaktır. Grup, en büyük beş HBYS firmasının pazarın yaklaşık %80'ine hakim olduğunu, bu yüzden bu beş firmayla anlaşmanın sektörün büyük kısmına erişim sağlayacağını belirtir. Türkiye'de yaklaşık 900 devlet ve 500'ün üzerinde özel hastane olduğu, bunların yaklaşık %90'ının HBYS kullandığı söylenir.

Gelir hedefi: ilk yıl 12 pilot müşteri ve 1,8 milyon TL ciro; dördüncü yılın sonunda 65 müşteri ve 8 milyon TL ciro.

### 3.5 Rekabet ve konumlandırma

Konumlandırma haritası iki eksenlidir (ekrandan, 00:35:00): yatay eksen kurulum maliyeti ve karmaşıklığı (düşükten yükseğe), dikey eksen entegrasyon esnekliği (düşükten yükseğe).

- Yabancı rakipler (büyük tıbbi cihaz üreticileri): yüksek kurulum maliyeti, düşük entegrasyon esnekliği; donanıma bağlı sistemler.
- Yerli rakipler (proje bazlı çalışan yazılım firmaları): düşük-orta maliyet, düşük entegrasyon esnekliği; yerel sunucu kurulumu gerektirir.
- Önerilen girişim: düşük kurulum maliyeti, yüksek entegrasyon esnekliği.

Grup, API tabanlı hizmet veren doğrudan bir rakip bulamadığını, mevcut büyük oyuncuları rakipten çok ileride iş ortağı olarak gördüğünü söyler. Görüntü üreten donanım firmalarının, ürettikleri DICOM verisini işleyen bir hizmetle çatışmayacağı savunulur.

Fikri mülkiyet API modeliyle korunur: kod, algoritma ve model sunucuda kalır, kimseye kod satılmaz, lisans anlaşması yapılmaz; teknik bilgi (know-how) içeride kalır. Veri güvenliği için sunucular Türkiye'de tutulacak ve hasta verisi anonimleştirilerek işlenecektir; böylece KVKK uyumu sağlanır. B2B model sayesinde doğrudan satış ve kamu ihalesi süreçleri, bu süreçleri zaten yürüten HBYS firmaları üzerinden dolaylı olarak aşılır.

### 3.6 Engeller, teknik hedefler ve takvim

"Yolculuktaki engeller ve çözüm planları" slaytı üç başlık içerir (ekrandan, 00:40:00):

- **Regülasyonlar:** Tıbbi Cihaz Yönetmeliği kapsamında tıbbi cihaz yazılımı (SaMD) için TİTCK kaydı ve CE belgelendirme süreçleri planlandı. KVKK uyumu için sunucular Türkiye'de konumlandırılacak.
- **Pazar riskleri:** Bürokratik satış süreçlerini aşmak için doğrudan hastaneler yerine HBYS firmalarıyla B2B ortaklıklara odaklanılacak.
- **Teknik hedefler:** Hedeflenen duyarlılık %90'ın, özgüllük %85'in üzerinde; K-katlı çapraz doğrulama (k-fold cross validation) ile doğrulanacak.

Sözlü anlatımda radyolojide geriye dönük hata oranının %3-5 arasında olduğu, yorgunlukta %30'a kadar çıkabildiği belirtilir; hedef bu "yorgunluk körlüğünü" azaltmaktır. Avrupa sertifikalarının ileride Avrupa pazarına girişte anahtar rol oynaması beklenir.

> **Ek bilgi (derste anlatılmadı):** Duyarlılık (sensitivity), gerçekten hasta olanların ne kadarının model tarafından pozitif bulunduğudur: $TP/(TP+FN)$. Özgüllük (specificity), sağlam olanların ne kadarının negatif bulunduğudur: $TN/(TN+FP)$. Tarama amaçlı tıbbi sistemlerde kaçırılan vakanın maliyeti yüksek olduğu için duyarlılık genelde daha yüksek tutulur.

Ar-Ge takvimi 18 aydır: önce veri setlerinin temizlenmesi ve algoritma mimarisinin tasarımı (temel atma), sonra projenin "kalbi" olan modelin eğitimi, doğrulanması ve optimizasyonu, en sonda pilot testler, API'nin ürünleştirilmesi ve ilk faturanın kesilmesi. <!-- BELİRSİZ: evrelerin ay aralıkları altyazıda tutarsız ("ilk 5 ay", "6. ve 18. aylar arası", "son 4 ay"; toplam 18'i aşıyor). -->

Destek programından talep edilen bütçe 900 bin TL'dir ve yaklaşık %80'i (ara adım eklendi: $0{,}8 \times 900.000 = 720.000$ TL) nitelikli personele ayrılır. Grup bunu, hazır kütüphane kullanmak yerine özgün teknoloji ürettikleri için bütçenin "beyin takımını" finanse edeceği biçiminde gerekçelendirir.

## 4. Sunum 3: Yapay zeka destekli kestirimci bakım platformu

### 4.1 Problem ve motivasyon

Üçüncü öneri, Endüstri 4.0 için yapay zeka destekli bir kestirimci bakım (predictive maintenance) platformudur (PreMainTech). Çıkış noktası plansız duruşların maliyetidir. Grup, sanayi işletmelerinde genel yaklaşımın "arıza çıkınca onar" olduğunu ve bunun ciddi maliyet doğurduğunu söyler.

Örnek: bir kutu fabrikasının kısa teslim süreli büyük bir siparişi vardır ve ürünü üretip ihraç etmesi gerekir. Bir makine ya da bantta arıza çıkarsa teslim tarihi kayar ve müşteri ilişkisi zedelenir. Platformun mottosu buna karşı "arıza çıkmadan tahmin et"tir.

### 4.2 Çözüm

Slayttaki çözüm özeti şöyledir (ekrandan, 00:45:00):

- **Ürün:** Bulut tabanlı SaaS (hizmet olarak yazılım) platformu.
- **Teknoloji:** IoT sensör verisi ve hibrit yapay zeka (LSTM ve Random Forest).
- **İşlev:** Titreşim ve sıcaklık verilerini analiz ederek arızayı gerçekleşmeden tahmin eder.
- **Değer önermesi:** Arızaları 24 saat önceden tespit etme ve %90 başarı oranı.

Grup arızanın gerçekleştikten sonraki maliyetinin çok daha yüksek olduğunu, önceden tahminin projeyi öne çıkardığını vurgular.

### 4.3 Yenilikçi yönler

- **Hibrit model:** Derin öğrenme ve makine öğrenmesi algoritmaları birlikte kullanılır; böylece daha hassas analiz hedeflenir.
- **Yaşayan model:** "Modeli eğittik, test ettik, artık hep aynısını kullanırız" yaklaşımı reddedilir. Model bir döngü olarak ele alınır ve MLOps/DevOps süreçleriyle sürekli güncellenir.
- **Düşük veri ihtiyacı:** Büyük rakiplerin işletmelerden bol ve temiz veri beklediği, oysa birçok işletmenin sağlıklı veri toplayamadığı belirtilir. Platformun düzensiz ve eksik veri setleriyle de yüksek doğrulukla çalışabileceği savunulur.

> **Ders sonrası not:** Sunumda aşırı örnekleme (oversampling) ve alt örneklemenin (undersampling) "eksik veriyi fazlaştırmak ya da azaltmak" için kullanılacağı söylendi. Bu yöntemler büyük olasılıkla sınıf dengesizliğini gidermek içindir (ör. arıza örneklerinin az olması); eksik değerler için ayrı yöntemler (atama, imputation) gerekir.

### 4.4 Teknik doğrulama ve başarı ölçütleri

Veri kaynakları NASA rulman veri seti ve pilot müşteri verisidir. NASA verisi derin öğrenme tarafında daha teknik ve derin analiz yapabilmek için seçilir. Yöntem tarafında Python, InfluxDB ve React-TS kullanılır.

Başarı ölçütleri:

- Anomali tespitinde %90 doğruluk
- Arıza zamanını %85 başarıyla tahmin etme

> **Ek bilgi (derste anlatılmadı):** InfluxDB, sensör ölçümleri gibi zaman damgalı veriler için tasarlanmış bir zaman serisi veritabanıdır. LSTM ise uzun süreli bağımlılıkları öğrenebilen bir tekrarlayan sinir ağı türüdür; titreşim ve sıcaklık gibi zaman serilerinde arıza öncesi örüntüleri yakalamak için yaygın kullanılır.

### 4.5 Pazar ve hedef kitle

Slayttaki pazar analizi (ekrandan, 00:50:00):

- **Pazar büyüklüğü:** Küresel kestirimci bakım pazarı yılda %25-30 büyüyor.
- **Hedef kitle:** Otomotiv yan sanayi, metal işleme ve gıda sektöründeki KOBİ'ler.
- **Pilot bölge:** Marmara Bölgesi organize sanayi bölgeleri (OSB).
- **İhtiyaç:** Duruş maliyetine tahammülü olmayan ama büyük lisansları alamayan üreticiler.

Marmara'nın seçilmesinin iki nedeni vardır: otomotiv yan sanayinin bu bölgede (Sakarya, Kocaeli, İstanbul, Bursa) yoğunlaşması ve sık yapılacak saha ziyaretlerinin konaklama, yol ve yemek maliyetlerini düşük tutmak. Uzak bölgelerdeki OSB'lere gitmenin maliyeti artıracağı belirtilir.

### 4.6 Rekabet

Yerli rakiplerin daha düşük teknolojili, yalnız izleme ve alarm sunan sistemler olduğu söylenir. Grup, var olan bir sisteme sonradan yapay zeka eklemek yerine ürünü baştan yapay zeka üzerine kurduklarını vurgular. Küresel büyük rakiplerin ise maliyetinin yüksek olduğu, anlaşma ve kurulum süreçlerinin aylar sürdüğü, bu yüzden KOBİ'ye uygun olmadığı belirtilir. Önerinin hızlı kurulum ve uygun fiyatla KOBİ'lere daha uygun olduğu savunulur.

### 4.7 Zaman planı ve iş modeli

12 aylık plan 5 iş paketinden oluşur: gereksinim analizi, veri altyapısı, yapay zeka model geliştirme, panel (dashboard) geliştirme, test ve doğrulama. <!-- BELİRSİZ: ilk iki paketin adı altyazıda bozuk ("geksilme analizi", "vira altyapısı"); gereksinim analizi ve veri altyapısı olarak okundu. --> En kritik paketler yapay zeka modeli ve panel geliştirmedir; bunlara yaklaşık 5'er ay, toplamda 10 ay ayrılır (paketler paralel yürür).

Gelir modeli B2B aylık ya da yıllık aboneliktir. Grup önce tek paket düşünmüş, sonra vazgeçmiştir. Gerekçe, her KOBİ'nin sermaye yapısı ve ihtiyacının farklı olmasıdır. Bu yüzden üç paket sunulur: standart paket, kurumsal paket, danışmanlık ve kurulum. Birinci yılın amacı kâr değil pilot müşteri kazanmaktır: ilk yıl sonunda 5 pilot müşteri, üçüncü yıl sonunda 60 müşteri ve yaklaşık 2,7 milyon TL ciro hedeflenir.

### 4.8 Pazarlama ve finansal plan

Pazarlama faaliyetleri (ekrandan, 00:55:00):

- Kurumsal web sitesi ve SEO çalışması
- LinkedIn B2B reklamları
- Sektörel fuarlara katılım
- Pilot uygulama (demo) günleri
- E-posta bülteni ve içerik pazarlaması
- Google Ads (arama motoru) reklamları
- Partnerlik görüşmeleri

Grup, finansal planı iş fikrinden sonra bir girişimin "kalbi" olarak görür. Dört ana gider kalemi vardır: kuruluş giderleri, demirbaş ve donanım, yazılım ve lisanslar, diğer giderler (tescil, mali müşavirlik, sunucu masrafları gibi alt başlıklarla). Üç yıllık tahmini gelir-gider tablosunda sunucu ve bulut giderleri, personel giderleri (yapay zeka tabanlı bir girişimde nitelikli personel nedeniyle yüksek), pazarlama-satış ve genel yönetim giderleri yer alır. İlk yıl kâr hedeflenmez; ikinci yıldan sonra müşteri sayısı arttıkça kâr artar ve üçüncü yıl sonunda yaklaşık 1,1 milyon TL kâr öngörülür.

Son olarak nakit akış projeksiyonu gösterilir. Grup, gelir-gider ve kâr-zarar tablolarının yanında nakit akışının da kritik olduğunu vurgular. Başlangıçtaki ana nakit girişi destek programının ön ödemesidir; nakit çıkışları donanım-yazılım alımları, personel maaşları, faturalar ve sunucu masraflarıdır. Projeksiyon 6. ve 12. aylar için tablo halinde verilir.

## 5. Sunumların karşılaştırılması

Üç öneri aynı iskeleti kullanır ama farklı tercihler yapar:

| Boyut | Sunum 1 (yaşlı takip) | Sunum 2 (radyoloji API) | Sunum 3 (kestirimci bakım) |
|---|---|---|---|
| Temel fikir | Rutin dışılığı önceden yakalamak | Görüntü raporlamayı hızlandırmak | Arızayı önceden tahmin etmek |
| Yapay zeka | Kişiye özel rutin ve anomali modeli | EfficientNet, U-Net | LSTM ve Random Forest |
| İş modeli | Tek seferlik ödeme | Kullandıkça öde (API) | Kademeli abonelik |
| Süre | 12 ay | 18 ay | 12 ay |
| Başarı ölçütü | Pilotta doğruluk, güvenilirlik, deneyim | Duyarlılık > %90, özgüllük > %85 | %90 anomali doğruluğu, %85 arıza zamanı |
| Düzenleyici konu | Tıbbi cihaz sayılmadığı savunulur | SaMD, TİTCK, CE, KVKK | Ele alınmadı |

İki ortak tema öne çıkar. Birincisi reaktif-proaktif ayrımıdır: hem yaşlı takip hem kestirimci bakım önerisi, olay olduktan sonra haber vermek yerine olay olmadan tahmin etmeyi yenilikçi yön olarak sunar. İkincisi bütçede personelin baskınlığıdır: yazılım ve yapay zeka ağırlıklı önerilerde en büyük gider kalemi nitelikli personeldir (Sunum 1'de yaklaşık %74, Sunum 2'de yaklaşık %80).

## Dersin Toparlaması

Bu oturumda proje önerisi sunumları tamamlanır. Üç öneri (evde yaşlı takip asistanı, radyoloji için yapay zeka API'si, sanayi için kestirimci bakım platformu), bir destek programı başvurusunun beklediği öğeleri somut örneklerle gösterir: sorunun sayısal gerekçesi, çözümün bileşenleri ve mimarisi, rakiplerden ayrışma (konumlandırma haritası, avantaj listesi), iş paketlerine bölünmüş takvim, kalem kalem bütçe, ölçülebilir başarı ölçütleri ve sürdürülebilir bir iş modeli.

Sunumlardan çıkan dersler, sağlık gibi düzenlemeye tabi alanlarda belgelendirme ve kişisel veri korumanın önerinin parçası olması gerektiği, başarı ölçütlerinin duyarlılık-özgüllük ya da önceden tahmin süresi gibi doğrulanabilir sayılarla verilmesi gerektiği ve yapay zeka modelinin tek seferlik değil sürekli güncellenen bir süreç olarak planlanabileceğidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
