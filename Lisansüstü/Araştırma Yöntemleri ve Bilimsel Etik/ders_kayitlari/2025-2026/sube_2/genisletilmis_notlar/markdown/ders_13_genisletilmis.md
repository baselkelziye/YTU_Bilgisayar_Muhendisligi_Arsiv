# Ders 13 Genişletilmiş Notu: Öğrenci Proje Önerisi Sunumları (TÜBİTAK 1512 Simülasyonu)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun biçimi
- 2. Sunum 1: Yapay zeka destekli kanser destek ve erken teşhis platformu
- 3. Sunum 2: Çok modlu akıllı gözlük
- 4. Sunum 3: Yapay zeka kullanımını etik açıdan denetleyen tarayıcı eklentisi
- 5. Sunum 4: Rehberli çekimle araç hasar tespiti
- 6. Sunum 5: Yapay zeka destekli sosyal kaygı tespit uygulaması
- 7. Sunum 6: Kivi üretiminde erken uyarı ve kalite izleme sistemi
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun biçimi

Bu kayıt bir Zoom oturumudur ve tamamı öğrenci gruplarının proje önerisi sunumlarına ayrılmıştır; hoca konu anlatmaz ve kamerası kapalıdır. Dönem boyunca hazırlanan proje önerileri, bir girişimcilik destek programına (gruplardan biri açıkça TÜBİTAK 1512 sürecini anar) başvuruluyormuş gibi sunulur. Hoca grupları numarasıyla sırayla çağırır, her grup ekranını paylaşıp sunumunu yapar. Bu oturumda altı grup sunum yapar; hoca yalnız ilk sunumdan sonra bir soru sorar ve oturumun sonunda genel bir değerlendirme yapmaz.

Sunumların hepsi bir destek başvurusunda beklenen bölümleri aşağı yukarı aynı sırayla izler:

- Problem ve gerekçe (çoğunlukla istatistik ve kaynakla)
- Önerilen çözüm ve temel modüller
- Teknik mimari ve kullanılacak teknolojiler
- Hedef kitle ve pazar
- Rakip analizi ve ayrışma noktaları
- İş modeli ve gelir kalemleri
- İş paketleri ve zaman planı
- Bütçe dağılımı
- Başarı ölçütleri ve riskler
- Ekip ve görev dağılımı

Aşağıda sunumlar derste yapıldığı sırayla verilmiştir. Bir sunumda grup sırası değişir: geç bağlanan bir grup, sıradaki diğer gruplardan sonra sunar.

## 2. Sunum 1: Yapay zeka destekli kanser destek ve erken teşhis platformu

### 2.1 Problem

Kapak slaytında projenin adı OncoCare, alt başlığı "Yapay Zeka Destekli Kanser Destek ve Erken Teşhis Platformu" olarak verilir (ekrandan, 00:10:00). Grup, kanserin dünyada en yaygın ölüm nedenlerinden biri olduğunu, Dünya Sağlık Örgütü tahminlerine göre hasta sayısının yaklaşık 20 milyon düzeyinde olduğunu ve yıllar içinde yaklaşık %15'lik bir artış görüldüğünü söyler. Türkiye için de 2018'den 2025'e benzer bir artış eğilimi aktarılır; erkeklerde akciğer, prostat ve kalın bağırsak, kadınlarda meme, kalın bağırsak ve rahim kanserlerinin öne çıktığı belirtilir.

Sorun yalnız fiziksel değildir: hastalar psikolojik ve sosyal olarak da zor bir süreçten geçer, mevcut sağlık sisteminde psikolojik desteğe erişim yetersizdir, erken teşhis farkındalığı düşüktür ve internetteki bilgiler dağınık ve çoğu zaman güvenilmezdir. Ayrıca tetkik randevularının aylar sürebildiği, bunun da erken tanıyı geciktirdiği belirtilir.

### 2.2 Çözüm ve modüller

Platformun temel faaliyetleri şunlardır:

- **Duygu durumu analizli yapay zeka asistanı:** Uygulamadaki yapay zeka modülü, hastaların ve hasta yakınlarının mesajlarını analiz ederek duygu durumunu (anksiyete, stres, moral, motivasyon) tespit eder; buna göre kişiselleştirilmiş psikolojik yönlendirmeler, nefes egzersizleri, motivasyon cümleleri ve günlük destek önerileri sunar. Zaman içindeki duygu değişimlerini izleyerek riskli durumları belirler ve gerektiğinde psikolog desteğine yönlendirir (ekrandan, 00:15:00).
- **Erken teşhis ve tedavi konseyi:** Kullanıcı belirli bir ücret karşılığında uzman hekimlerden oluşan konseye başvurur; hekimler kişiyi uygun tarama ve testlere yönlendirir, sonuçlara göre riskli konularda bilgilendirir ve tedavi planı çıkarır.
- **Erken teşhis animasyonları:** El muayenesinin birçok kanser türünde erken tanıda önemli rol oynadığı (kesin tanı koymasa da) vurgulanır. Meme, testis, baş ve boyun muayeneleri için öğretici animasyonlar ve testlerle düzenli muayene teşvik edilir.
- **Hastalık süreçleri ve bilgi edinme köşesi:** Hastalar ve yakınları internette buldukları kaynaklara inanmakta ya da sağlıklı bilgiye ulaşmakta zorlanır; uygulama uzmanlarca teyit edilmiş bilgileri ve kullanıcıların merak ettiği soruların cevaplarını yayınlar (ekrandan, 00:25:00).
- **Evde bakım hizmetleri:** Enjeksiyon, pansuman gibi ihtiyaçlar için evde bakım hemşiresine uygulama üzerinden 7/24 talep.
- **Bildirimler:** Sağlık ve beslenme önerileri, yıllık taramalar ve muayeneler için hatırlatmalar.

### 2.3 Hedef kitle, iş modeli ve pazar

Ana hedef kitle tanı almış ve tedavi gören hastalardır; ikinci grup hasta yakınlarıdır. Henüz tanı almamış ama bilgi almak isteyen bireyler, danışmanlık veren psikolog, beslenme uzmanı ve terapistler ile kanserle mücadele dernekleri de ekosistemin parçasıdır.

İş modeli slaytta "abonelik + hizmet komisyonu + kurumsal işbirliklerine dayalı hibrit bir dijital sağlık modeli" olarak tanımlanır ve gelir kalemleri şöyle sıralanır (ekrandan, 00:20:00):

1. Premium üyelik: yapay zeka duygu analizi, kişisel raporlar ve gelişmiş özelliklere erişim.
2. Uzman görüşme komisyonları: psikolog, beslenme uzmanı, nefes terapisti ve doktor görüşmelerinden komisyon.
3. Erken teşhis konseyi ücretleri: uzman hekim değerlendirmesi için tek seferlik hizmet bedeli.
4. Evde bakım hizmetleri: hemşirelik ve evde sağlık hizmetlerinden komisyon.
5. Kurumsal sponsorluk ve reklam: dernekler, sağlık markaları ve kurumlarla işbirliği gelirleri.
6. Kurumsal paketler: hastaneler, klinikler ve sigorta firmalarına özel paket satışları.

Temel erişim ücretsizdir. Pazar tarafında Türkiye'de her yıl 270 binin üzerinde yeni tanı konduğu ve hasta ve yakını olarak 1,5 milyonun üzerinde bir kitle bulunduğu söylenir. Mevcut çözümlerin tek bir hizmete (yalnız psikoloji ya da yalnız beslenme) odaklandığı, erken teşhis yönlendirmesi, duygu analizi, uzman danışmanlığı, evde bakım ve doğrulanmış bilgiyi tek platformda birleştiren bir çözüm olmadığı ileri sürülür.

### 2.4 Takvim ve bütçe

12 aylık plan: 1-3. aylarda analiz, tasarım ve duygu analizi için veri hazırlığı; 2-6. aylarda mobil uygulama ve yapay zeka modelinin geliştirilmesi; 5-10. aylarda entegrasyonlar, testler ve pilot uygulama; 10-11. aylarda kullanıcı geri bildirimiyle iyileştirme; 12. ayda lansman. Bütçe yazılım, yapay zeka, uzman danışmanlığı, teknik altyapı ve pilot testleri kapsar; ilk yıl ürün geliştirmeye, ikinci yıldan itibaren gelir üretmeye ayrılır.

### 2.5 Hocanın sorusu

Sunumdan sonra hoca, "doğrulanmış" bilgi iddiasıyla yapay zekanın ilişkisini sorar (Örnek Sorular bölümünde ayrıntılı). Grup önce doğrulanmış bilginin kullanıcının doğrudan doktora soru sorup cevap almasından geldiğini anlatır; hoca bunun başka bir şey olduğunu, asıl sorunun sistemde yapay zeka olup olmadığı ve çıktısının doğrulanıp doğrulanmadığı olduğunu belirtir. Sonunda grup, soru havuzunun yapay zekayla filtrelenip benzer soruların gruplanacağını, üretilen cevabın kullanıcıya gitmeden önce doktor onayından geçeceğini netleştirir.

> **Hocanın vurgusu:** Bir öneride yapay zekanın rolü ve çıktısının uzman tarafından doğrulanıp doğrulanmadığı net olmalıdır; "yapay zeka olacak mı, olmayacak mı" sorusunun açık bir cevabı bulunmalıdır.

## 3. Sunum 2: Çok modlu akıllı gözlük

### 3.1 Problem

İkinci grubun projesinin adı Seçici Görü'dür. Çıkış noktası, insanların farklı ihtiyaçlar için birden fazla gözlük taşımak zorunda kalmasıdır: yakını ya da uzağı görememe, astigmat, bilgisayar ve telefon başında mavi ışığa hassasiyet, dışarıda güneş gözlüğü ihtiyacı, gece araç kullanırken reklam panoları ve farların yarattığı parlama.

### 3.2 Çözüm

Slaytta ürünün özellikleri şöyle verilir (ekrandan, 00:30:00):

- **Otomatik mavi ışık filtresi:** Ekran kullanımında gözleri aktif olarak korur.
- **Polarize güneş modu:** Tek dokunuşla ya da otomatik olarak UV korumalı güneş gözlüğüne dönüşür.
- **Gece görüş desteği ve anti-glare:** Gece parlamalarını azaltır, kontrastı artırarak daha net ve güvenli görüş sağlar.
- **Otomatik mod yönetimi:** Ortam ışığına göre modlar arasında kendiliğinden geçer.
- **Akıllı bağlantı:** Bluetooth üzerinden çağrı yanıtlama ve müzik dinleme.

Teknik çözümde ana lens üç katmandan oluşur. Ortadaki katman elektrokromik camdır: belirli bir voltaj uygulandığında kararır ve güneş gözlüğü işlevini üstlenir (bu teknolojinin toplantı odası camlarında da kullanıldığı hatırlatılır). Önündeki ve arkasındaki katmanlardan biri mavi ışık filtresi, diğeri parlama önleyici (anti-glare) kaplamadır. Çerçevedeki ışık sensöründen gelen veri analiz edilir ve elektrokromik cama gerekli sinyal gönderilerek kararma ayarlanır. Ani ışık değişimlerinde ya da çok aydınlık iç mekânlarda yanlış tetiklenme olabileceği için elle mod değiştirme tuşu ve mobil uygulamadan mod yönetimi de eklenir. Çerçevedeki dokunmatik alanlar çağrı yanıtlama ve şarkı değiştirme için kullanılır.

### 3.3 Konumlandırma ve aşamalar

Pazardaki yer iki eksenli bir haritayla gösterilir: dikey eksen optik koruma (düşükten gelişmişe), yatay eksen akıllı fonksiyonlardır (ekrandan, 00:35:00). Haritada geleneksel gözlükler (örnek olarak mavi ışık gözlükleri; tek amaca yönelik, akıllı özellik yok) gelişmiş optik koruma ama düşük akıllı fonksiyon bölgesinde, Bluetooth destekli gözlükler (ses odaklı, gelişmiş optik filtreleme yok) akıllı ama düşük optik koruma bölgesinde, standart gözlükler ikisinde de düşük bölgede, önerilen ürün ise iki eksende de yüksek bölgede yer alır. Ayrışma noktaları: çok modlu tek çözüm (mavi ışık + güneş + gece), ortam ışığına göre otomatik mod geçişi, hem göz sağlığına hem akıllı yaşama odaklanma.

<!-- BELİRSİZ: Karedeki haritada yatay eksenin iki ucu da "Düşük Akıllı Fonksiyonlar" diye yazılmış; sağ ucun "Gelişmiş Akıllı Fonksiyonlar" olması gerektiği büyük olasılıkla slayt hatasıdır. -->

Geliştirme üç aşamada planlanır:

1. **Alfa prototip:** Mavi ışık ve güneş modu gibi temel optik modüllerin danışman kişi ve şirketlerle çalıştırılması, Bluetooth ve ışık sensörü testleri.
2. **Hafifletme ve küçültme:** Elektronik ve bataryanın standart bir gözlük çerçevesine sığdırılması. Grup, ürün VR gözlükleri kadar büyük ya da ağır olursa günlük hayatta kullanılamayacağını, batarya büyüdükçe ağırlığın da arttığını, bu yüzden güç ve ağırlık arasında bir denge kurulması gerektiğini vurgular.
3. **Satışa hazır ürün:** Avrupa ve Türkiye standartlarına uygun tasarım, seri üretim ve ücretsiz mobil uygulama.

Hedeflenen teknik değerler: %35 mavi ışık filtreleme, uluslararası standartlara uygun UV koruması, 70 gramdan hafif gövde, aktif kullanımda 4 saatten uzun pil ömrü ve 50 milisaniyenin altında görüntü işleme gecikmesi.

### 3.4 İş paketleri, pazar ve bütçe

12 aylık plan dört iş paketine ayrılır (ekrandan, 00:40:00):

- **WP1 Optik modül geliştirme ve doğrulama:** Optik filtre ve sensör modüllerinin tasarımı, prototip lenslerin üretimi ve performans ölçümleri. Mavi ışık filtresinin belirli frekans aralığındaki ışığı engellemesi gibi standartların karşılandığı doğrulanır.
- **WP2 Elektronik donanım ve Bluetooth entegrasyonu:** Mikrodenetleyici, BLE modülü ve güç yönetimi devresinin tasarımı, entegrasyonu ve testleri.
- **WP3 Endüstriyel tasarım, mekanik prototip ve ergonomi:** Nihai ürün formunun tasarımı, hafif ve ergonomik prototiplerin üretimi, dayanıklılık testleri.
- **WP4 Yazılım ve mobil uygulama geliştirme:** Gömülü yazılım, BLE iletişim protokolleri ve mobil uygulama. En uzun süreceği düşünüldüğü için projenin erken safhasında başlayıp sona kadar sürer.

> **Ders sonrası not:** Karedeki Gantt şemasında çubukların kapladığı aylarla çubukların yanındaki süre etiketleri (4, 5, 9 ve 10 ay) birebir örtüşmüyor; örneğin WP1 çubuğu yaklaşık 3 ay kaplarken etiketi "4 Ay" yazıyor. Etiketler büyük olasılıkla bitiş ayını ya da yaklaşık süreyi gösteriyor. Bir öneride çizelge ile metin tutarlı olmalıdır.

Pazar olarak giyilebilir teknoloji, göz sağlığı ve gözlük pazarlarının kesişimi gösterilir (toplam 96,5 milyar dolar olarak verilir). Hedef kitle yoğun ekran kullanan profesyoneller, gece sürücüleri ve teknoloji meraklılarıdır. Pazara giriş stratejisi üç başlıktır (ekrandan, 00:45:00):

- **Dağıtım kanalları:** Teknoloji mağazaları ve seçkin gözlük mağazalarına distribütörlük; online pazar yerleri ve kendi e-ticaret sitesi üzerinden doğrudan tüketiciye (D2C) satış.
- **Pazarlama planı:** Lansmana özel indirim ve ön sipariş; sosyal medya, Google Ads ve teknoloji odaklı influencer işbirlikleri; billboard ve outdoor reklamlar.
- **Üretim modeli:** Uzmanlaşmış OEM/ODM üreticileriyle fason üretim; optik ve elektronik bileşenlerin Asya (Çin, Tayvan) ve Türkiye'deki tedarikçilerden temini.

Toplam proje maliyeti yaklaşık 7,84 milyon TL olarak verilir: %66,1 malzeme giderleri (prototipleme ve seri üretime hazırlık bileşenleri), %25,5 Ar-Ge ve yönetim ekibi ihtiyaçları, %1,4 seyahat, %0,6 diğer giderler. Şirket türü olarak, ortakların sorumluluğunun sermayeyle sınırlı olması ve kuruluş maliyetinin düşüklüğü nedeniyle iki ortaklı, %50-%50 paylı limited şirket seçilir.

<!-- BELİRSİZ: Altyazıdaki yüzdeler toplamı %93,6 ediyor; aradaki bir kalem (yaklaşık %6,4) "kaynak olarak ayrılmış olacak" cümlesinin başında kaybolmuş görünüyor. -->

## 4. Sunum 3: Yapay zeka kullanımını etik açıdan denetleyen tarayıcı eklentisi

### 4.1 Problem

Üçüncü projenin adı Veri Bilinci Asistanı, alt başlığı "Yapay Zekâ Kullanımını Gerçek Zamanlı Etik Olarak Denetleyen Tarayıcı Eklentisi"dir (ekrandan, 00:50:00). Grup iki sorun tanımlar. Birincisi, yapay zeka araçları yaygın kullanılırken kullanıcılar kişisel verilerini, kurumsal bilgileri ya da etik açıdan riskli içerikleri farkında olmadan bu sistemlere aktarabilir. İkincisi, bu riskler gerçek zamanlı görünür değildir; kullanıcı riski çoğu zaman iş bittikten sonra ya da hiç fark etmeden almış olur. Mevcut araçlar dil bilgisi ya da intihal kontrolü yapar, ama yapay zeka kullanımına özgü gerçek zamanlı etik denetim sunmaz.

### 4.2 Çözüm

Önerilen çözüm tarayıcı içinde çalışan bir etik denetim eklentisidir. Tarayıcı eklentisi seçilmesinin gerekçesi, kullanıcıların yapay zeka araçlarını zaten tarayıcıdan kullanması ve ekstra bir davranış değişikliği istenmemesidir. Eklenti, kullanıcı yazarken (yazım bittikten sonra değil) metni tarar ve riskli bölümü işaretleyip kısa bir gerekçe ve öneri verir. Uyarı kullanıcıyı durduran bir engel değil, farkındalık kazandıran bir rehber olarak tasarlanır. Kapsanan riskler kişisel veri paylaşımı, kaynak eksikliği ve gizlilik ihlalidir.

Ürün bileşenleri:

- Tarayıcı eklentisi
- NLP tabanlı metin analiz modülü
- Etik risk sınıflandırıcısı
- Etik skor üretici (kullanıcının paylaştığı içerik için yüzdesel skor)
- Kullanıcı bildirim arayüzü

Ayırt edici unsurlar: gerçek zamanlı analiz, Türkçe odaklı tasarım (mevcut araçların Türkçede sınırlı çalıştığı belirtilir), KVKK uyumunun tasarımın merkezinde olması (gereksiz veri toplamama, veriyi en az düzeyde işleme), kolay kurulum ve düşük maliyet.

### 4.3 Hedef kitle, rakipler ve fikri haklar

Hedef kullanım alanları slaytta beş başlıkta verilir: üniversiteler, akademik yayın, bireysel yapay zeka kullanıcıları, kurumsal şirketler ve içerik üreticileri (ekrandan, 00:55:00). Akademik alanda yapay zeka kullanımının hızla arttığı ama etik sınırların çoğu zaman net olmadığı vurgulanır; kurumsal tarafta amaç yapay zekayı yasaklamak değil, kontrollü ve etik bir çerçevede kullanılmasını sağlamaktır.

Rakip analizinde intihal kontrol araçları, gizlilik ve çerez engelleme eklentileri ve kurumsal veri güvenliği çözümleri incelenir. Bunların ortak eksikliği, yapay zeka kullanımı sırasında oluşan etik riskleri gerçek zamanlı ele almamaları ve Türkçe odaklı olmamalarıdır. Grup, var olan araçların yerini almak yerine onların kapsamadığı alanı tamamlayan bir katman önerdiğini söyler.

Fikri haklar üç katmanda ele alınır:

- **Telif hakkı:** Tarayıcı eklentisinin kod tabanı ve özgün yazılım tasarımı.
- **Marka tescili:** Ürünün adı ve görsel kimliği.
- **Geliştirme bilgisi (know-how):** Etik analiz motorunun riskleri nasıl tanımladığı, hangi içeriği hangi gerekçeyle riskli saydığı ve bu kararların hangi veri setleriyle üretildiği; dışarıdan doğrudan kopyalanamayan bu birikim asıl korunması gereken unsur olarak görülür.

### 4.4 Riskler ve ölçeklenme

Riskler: etik risklerin yanlış sınıflandırılması (kullanıcının yanlış yönlendirilmesi), farklı senaryolarda tutarsız sonuçlar, veri koruma mevzuatındaki güncellemelerin takibi. Önlemler: pilot test ve örnek senaryo doğrulaması, sürekli güncelleme, kullanıcı geri bildirimi.

Ölçeklenme yaklaşımı (ekrandan, 01:00:00): 0-6 ay prototip, 6-12 ay pilot kullanım, 1-2 yıl SaaS satış, ardından üniversiteler ve kurumlarla genişleme. Prototip döneminde başarı; uyarıların isabeti, yanlış alarm oranı ve kullanıcıların uyarıları ne kadar faydalı bulduğuyla ölçülür. Pilot dönemde üniversiteler ve seçili kurumsal kullanıcılarla gerçek kullanım senaryoları test edilir.

## 5. Sunum 4: Rehberli çekimle araç hasar tespiti

### 5.1 Problem

Dördüncü projenin adı AutoSpect'tir: küçük ve orta ölçekli araç hasarlarında kullanıcıyı fotoğraf çekerken yönlendiren ve süreci uçtan uca dijitalleştiren bir mobil uygulama. Grup, hasar tespit sürecindeki sorunları üç başlıkta toplar: çok sayıda manuel ve operasyonel işlemin yarattığı darboğaz; hatalı analiz, hatalı giriş ve tekrarlayan iş akışlarından doğan finansal kayıp; bunların sonucu olarak kötü müşteri deneyimi.

### 5.2 GIGO ve rehberli görüntü yakalama

Projenin çıkış noktası "Yapay Zekanın Kör Noktası: GIGO (Çöp Giren Çöp Çıkar)" slaytıyla anlatılır (ekrandan, 01:05:00): kötü girdiler mevcut yapay zeka analiz motorlarına girdiğinde çıktı da belirsiz ve hatalı olur. Grup, bu ilkenin bütün yapay zeka modelleri için geçerli olduğunu, ama girdinin görüntü olduğu senaryolarda daha da önemli olduğunu vurgular.

Bu yüzden sistemin merkezinde GIA (Kılavuzlu Görüntü Yakalama) modülü vardır. Modül, kullanıcı fotoğraf çekerken parlaklık, netlik, bulanıklık, açı ve yansıma gibi parametreleri izler ve "şu açıdan çek", "bulanıklığı şöyle engelle", "parçanın şu kısmını çek" gibi anlık yönlendirmeler verir. Artırılmış gerçeklik teknolojileri ve düzlem algılama (plane detection) gibi algoritmalar kullanılır. Böylece iyi girdi daha çekim anında üretilir ve çekirdek analitik motora nitelikli veri gider.

### 5.3 Ekosistem ve teknoloji

Dijital ekosistemin dört bileşeni şöyle gösterilir (ekrandan, 01:10:00):

- **Çekirdek analitik motoru:** Yapay zeka beyni; gelişmiş derin öğrenme mimarileri.
- **Kurumsal iş akışı:** Merkezi yönetim ve karar destek arayüzü olan web portalı.
- **Entegrasyon katmanı:** Mevcut poliçe yönetim sistemleri, ERP ve CRM sistemleriyle uyum.
- **GIA modülü:** Kullanıcıyı yönlendiren akıllı asistan olarak mobil arayüz.

Akış: rehberli çekim, yapay zeka analizi, standart bir ön hasar raporu (bir hasar skoru ile), API'ler üzerinden servislere, bayilere ve hasar yönetim şirketlerine iletim. Teknoloji yığını: mobil için React Native ya da Flutter, web için React ve Vue, arka uçta mikroservis mimarisi (API gateway, Docker, Kubernetes), yapay zeka için Python, TensorFlow ve OpenCV (nesne tespiti, piksel bazında hasar tespiti, parlaklık ve bulanıklık analizi), bulut için AWS ve Google Cloud. Geliştirme üç fazdadır: rehberli çekim sistemi, analitik motora veri gönderip raporlama, standart rapor ve entegrasyon.

### 5.4 Rakipler ve iş modeli

Rakip olarak Tractable, Solera ve yerli bir girişim olan Archmir anılır. Grubun analizine göre rakiplerin neredeyse tamamı sürecin ikinci yarısına, yani analize odaklanır: API'den fotoğraf alır, analiz edip sonuç döner ve fotoğrafın iyi çekildiğini varsayar. Bu yaklaşım güçlü ama reaktiftir. Karşılaştırma tablosu şöyledir (ekrandan, 01:15:00):

| Kritik yetkinlik | Tractable/Solera | Archmir | AutoSpect |
|---|---|---|---|
| GIGO problemi | Yüksek zafiyet (girdiye bağımlı) | Yüksek zafiyet (girdiye bağımlı) | Çözüldü (kaynağında standardizasyon) |
| Çekim yönlendirme | Sınırlı / reaktif (hata sonrası) | Yok | Var (anlık, proaktif, AR destekli) |
| Kalite kontrolü | Sunucu taraflı (yavaş) | Sunucu taraflı (yavaş) | Cihaz üzerinde (anlık) |
| Kullanıcı profili | Eğitimli kullanıcı / yüksek hata payı | Eğitimli kullanıcı / yüksek hata payı | Acemi kullanıcıyı uzmanlaştırır |

Gelir modeli üç başlıktır: kurumsal abonelik (kurumun eksper maliyeti ve zaman kaybında lisans bedelinden fazla tasarruf), kullanım başına (analiz edilen dosya başına) ödeme ve kâr marjı en yüksek kalem olan kurumsal entegrasyon ve danışmanlık (özel modeller, özel paneller, tek seferlik kurulum).

### 5.5 İş paketleri ve bütçe

Proje beş iş paketine ayrılır: analiz ve mimari (teknik gereksinimler, farklı renk ve ışık koşullarında çekilmiş yaklaşık 1000-2000 pilot görüntünün toplanması ve etiketleme stratejisi); GIA modülü (cihaz üzerinde çalışan algoritmalar ve AR arayüzü); yapay zeka motoru (hasar tespiti ve sınıflandırma için derin öğrenme modellerinin geliştirilmesi, optimizasyonu ve testi); entegrasyon ve prototip; pilot ve canlıya çıkış. İlk yıl için 145 bin kâr projeksiyonu verilir. Hibe bütçe dağılımı şöyledir (ekrandan, 01:20:00): alet-teçhizat-yazılım %39, danışmanlık %31, personel giderleri %21, malzeme giderleri %8, seyahat giderleri %1. Danışmanlığın hukuki, mali ve sigorta sektörüne uyum için alınacağı belirtilir.

## 6. Sunum 5: Yapay zeka destekli sosyal kaygı tespit uygulaması

### 6.1 Problem

Beşinci grup, sosyal medya kaynaklı sosyal kaygıya yönelik bir karar destek sistemi önerir. Gerekçe olarak dünyada 5,24 milyar sosyal medya kullanıcısı olduğu ve günlük ortalama kullanımın 3 saate yaklaştığı belirtilir; akademik araştırmaların pasif sosyal medya kullanımı ile sosyal kaygı arasında pozitif ilişki gösterdiği aktarılır. FOMO (gelişmeleri kaçırma korkusu) bir paradoks yaratır: kullanıcı kaygısını azaltmak için platforma girer, aşırı kullanım kaygıyı artırır, kaygıyı azaltmak için yeniden girer ve bir döngüye hapsolur. Temel eksiklik, bireylerin ne kadar kullandıklarını bilip bunun ruh hallerini nasıl etkilediğini bilmemesidir.

Mevcut ekran süresi uygulamaları yalnız betimsel istatistik sunar ("dün 5 saat şu uygulamayı kullandın"), "neden kaygılı hissediyorum" sorusunu cevaplamaz. Önerilen sistem ise kestirimsel analiz yapar ve "gece saatlerinde X uygulamasını kullanmak kaygı seviyeni artırma eğilimindedir" gibi neden-sonuç içgörüleri üretir.

### 6.2 Dijital fenotipleme ve veri füzyonu

Çözüm dijital fenotipleme ve veri füzyonu ilkesine dayanır (ekrandan, 01:25:00). Slayttaki tanım: pasif dijital ayak izlerini (kullanım süresi, sıklığı, zamanlaması) ve aktif duygu durumu bildirimlerini birleştirerek sosyal kaygı tetikleyicilerini öngören kestirimsel bir karar destek sistemi. Süreç dört adımdır:

1. **Pasif veri toplama:** Ekran süresi API'leri ile arka planda, müdahalesiz (non-intrusive) veri akışı; hangi uygulamanın günün hangi saatinde, ne kadar ve hangi sıklıkla kullanıldığı (ör. gece 2'de 45 dakika kullanım).
2. **Aktif veri toplama:** Süre tek başına anlamsız olduğu için Liebowitz Sosyal Kaygı Ölçeği tabanlı, emoji odaklı anlık duygu durumu bildirimleri ("şu an nasıl hissediyorsun?"); böylece kullanımın mutluluk mu gerginlik mi yarattığı etiketlenir.
3. **Kestirimsel analiz:** Python tabanlı makine öğrenmesi modeli iki veri setini birleştirerek korelasyon ve nedensellik örüntülerini tespit eder.
4. **Kişiselleştirilmiş içgörü:** Kullanıcıya somut, veriye dayalı geri bildirim.

Sistem engelleyici (blocker) değildir; farkındalık yaratarak kullanıcının kendi "dijital diyetini" yönetmesini sağlar. Örnek olarak, kullanıcı gece geç saatte olumsuz haberleri durmadan kaydırmaya başladığında (doomscrolling) "geç saatte kullanım kaygını artırabilir, mola vermek ister misin?" gibi bir bildirim gönderilir.

### 6.3 Teknik yapı, plan ve başarı ölçütleri

Mobil tarafta React Native ile tek kod tabanından iOS ve Android, arka uçta Python ve PostgreSQL kullanılır. Yapay zeka modeli için veri madenciliğinde yaygın CRISP-DM metodolojisi izlenir ve XGBoost ile eğitilir. Veriler uçtan uca AES-256 şifrelemeyle korunur ve KVKK'ya uygun biçimde anonimleştirilir.

12 aylık plan altı iş paketidir: ilk 3 ay etik kurul onayı, teknik tasarım ve veri seti hazırlığı; 4-10. aylarda paralel yazılım geliştirme ve model eğitimi; 11. ayda 50 kişilik beta testi; 12. ay sonunda mağazalarda yayın. Grup, ilk yarıda önceliğin arayüz çizmek değil, etik kurul iznini almak ve modeli hedef doğruluğa ulaştırmak olduğunu vurgular. Başarı ölçütleri: API entegrasyonlarında %95 veri doğruluğu, kaygı tahmininde en az %75 doğruluk, %1'in altında çökme oranı.

### 6.4 Pazar, iş modeli ve bütçe

Slayttaki pazar ve iş modeli (ekrandan, 01:30:00):

- **Sektör:** Hızla büyüyen küresel dijital refah (digital wellbeing) ve mobil analitik pazarı.
- **B2C hedef kitle:** Dijital yorgunluk yaşayan 18-35 yaş Z ve Y kuşağı (üniversite öğrencileri, beyaz yakalılar).
- **B2B potansiyel:** Anonimleştirilmiş veri setleri için akademik kurumlar ve pazar araştırma şirketleri.
- **Gelir modeli:** B2C freemium abonelik (ücretsiz temel takip; premium'da ayrıntılı korelasyon analizleri ve kişiselleştirilmiş farkındalık modülleri, aylık ya da yıllık) ve B2B kurumsal lisanslama ("Çalışan Dijital Dengesi" paketleri).
- **Sürdürülebilirlik:** Yazılım tabanlı olduğu için marjinal üretim maliyeti sıfıra yakındır; uygulama mağazaları üzerinden küresel ölçeklenebilir.

Talep edilen bütçe 900 bin TL'dir: 660 bin TL personel, 120 bin TL donanım, kalan kısım danışmanlık ve hizmet alımı. Personel payı yaklaşık %73,3'tür; grup bunu projenin bir yazılım ve Ar-Ge projesi olmasıyla, en büyük maliyetin kurucuların 12 ay tam zamanlı çalışması olmasıyla açıklar.

> **Ders sonrası not:** Sunumda kalan kısım "60 bin TL" olarak söylendi; 900 - 660 - 120 = 120 bin TL eder. Personel payının %73,3 olması (660/900) toplamın 900 bin TL olduğunu doğrular, dolayısıyla danışmanlık ve hizmet alımı kalemi büyük olasılıkla 120 bin TL'dir.

## 7. Sunum 6: Kivi üretiminde erken uyarı ve kalite izleme sistemi

### 7.1 Problem

Son grubun projesi "Kivi Üretiminde Yapay Zeka Destekli Erken Uyarı ve Kalite İzleme Sistemi"dir; slayttaki tanımı: kivi tarlalarındaki hastalık, sulama ve kalite sorunlarını drone ve yapay zeka ile erken tespit eden akıllı izleme sistemi (ekrandan, 01:35:00). Kivinin ihracat potansiyeli ve uzun raf ömrüyle katma değerli bir ürün olduğu, Türkiye'nin üretimde üst sıralarda olmasına karşın verimliliğin dünya ortalamasının altında kaldığı ve ihracatta kalibre, şekil gibi kalite standartlarının kritik olduğu belirtilir.

Üç ana sorun tanımlanır:

- **Hastalıklar:** İnsan gözüyle fark edilmeleri uzun sürer; fark edildiğinde meyve kaybedilmiş olur ve hastalık çevredeki bitkilere yayılır.
- **Sulama arızası:** Arıza sonucu bitkiler strese girer.
- **Deforme meyve:** Ayıklama şu anda bahçe gezilerek elle yapılır.

### 7.2 Çözüm ve teknoloji

Sistem dört adımda çalışır: görüntüleme sistemi (drone) bahçeyi önceden belirlenmiş periyotlarla tarar, görüntüler otomatik olarak buluta aktarılır, yapay zeka modeli riskleri analiz eder, bildirilmesi gereken bir durumda üreticiye mobil uygulamadan anlık bildirim gider. Teknolojik bileşenler slaytta dört başlıktır (ekrandan, 01:40:00): CNN tabanlı görüntü işleme modelleri, drone ve yüksek çözünürlüklü kamera sistemi, veri füzyonu ve bulut tabanlı analiz, mobil uygulama. Hastalık tespiti ve meyve deformasyonu (anomali) modülleri için YOLO ve U-Net gibi nesne tespiti ve görüntü bölütleme mimarileri planlanır.

<!-- BELİRSİZ: Altyazıda "YOLO B7" geçiyor; büyük olasılıkla YOLOv7 kastediliyor. -->

Yenilikçi yön olarak analizlerin tek platformda birleşmesi ve modellerin yalnız kiviye özel eğitilmesi (niş alan, daha doğru sonuç) öne çıkarılır; yapının benzer ürünlere ölçeklenebileceği belirtilir. Hedef kullanıcılar üreticiler, tarım kooperatifleri, büyük ölçekli çiftlikler ve çok sayıda üreticiye ulaşan tarım danışmanlarıdır. Rakip olarak genel tarla takibi yapan yerli bir girişim ve daha maliyetli bulunan yabancı bir çözüm (Taranis) anılır; fark, meyveye özel model ve daha düşük maliyettir.

<!-- BELİRSİZ: Yerli rakibin adı altyazıda "tarla, ayo" diye geçiyor; büyük olasılıkla bir tarım teknolojisi girişiminin adı. -->

### 7.3 Plan, maliyet ve başarı ölçütleri

12 aylık plan beş iş paketidir: ilk 2 ay gereksinim analizi ve uçuş rotaları dahil teknik parametreler; 3-5. aylarda veri toplama ve etiketleme; 5. aydan itibaren yaklaşık 6 ay derin öğrenme modellerinin geliştirilmesi; 8. aydan itibaren mobil uygulama ve bulut entegrasyonu; son 2 ayda MVP ve pilot uygulama.

Maliyet tablosu şöyledir (ekrandan, 01:45:00):

| No | Kalem | Teknik özellik | Kullanım amacı | Birim fiyat (USD) | Toplam (TL) |
|---|---|---|---|---|---|
| 1 | Drone | Uzun uçuş süresi, RTK konumlandırma, engel algılama, hava şartlarına dayanıklı | Görsel analiz | 2.351,50 | 100.000 |
| 2 | Bilgisayar | Güçlü GPU'lu masaüstü (model eğitimi) | Yapay zeka süreçleri | 1.058,07 | 45.000 |
| 3 | Bilgisayar | Orta seviye laptop (mobil/backend, saha, dokümantasyon) | Mobil uygulama geliştirme | 822,94 | 35.000 |
| 4 | Sunucu | Bulut sunucu (AWS, GCP, DigitalOcean) | Yazılımların barındırılması | 822,94 | 35.000 |
| 5 | App Store geliştirici hesabı | - | Yayınlama | 299 | 12.715,27 |
| 6 | Google Play geliştirici hesabı | - | Yayınlama | 25 | 1.063 |
| 7 | Harici SSD | 1 TB | Görsel veri yedekleme | 117,56 | 5.000 |
| | **Toplam** | | | | **233.778,27** |

Kalemler toplandığında $100.000 + 45.000 + 35.000 + 35.000 + 12.715{,}27 + 1.063 + 5.000 = 233.778{,}27$ TL eder; tablo toplamı doğrudur (python ile kontrol edildi). TL/USD oranı bütün satırlarda yaklaşık 42,5 alınmıştır. Bütçenin en büyük payı yaklaşık %70 ile personel gideridir.

Satış planı birinci yıl 5, ikinci yıl 12, üçüncü yıl 20 müşteridir. Başarı ölçütleri: hastalık ve hasar tespitinde %85, meyve deformasyonunda %80 doğruluk eşiği; geleneksel manuel yöntemlere göre %50 daha hızlı tespit; saha testlerinde %80 kullanıcı memnuniyeti.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:23:55): Yapay zeka destekli kanser destek platformu sunumundan sonra hoca sorar: Platformda "doğrulanmış" bilgi sağlanacağı söylendi. Sistemde yapay zeka olacak mı? Olacaksa, yapay zekanın çıktısı kullanıcıya gitmeden önce doktora doğrulatılacak mı?

> **Cevap (derste verildi):** Grup önce kullanıcının doğrudan doktora soru sorabileceğini, doktordan gelen cevabın doğrulanmış bilgi olduğunu söyler. Hoca bunun ayrı bir şey olduğunu belirtip soruyu yineler. Netleşen cevap: yapay zeka kullanılacak; soru havuzunda toplanan sorular yapay zekayla filtrelenip benzerleri gruplanacak, üretilen cevap doğrudan yayınlanmayacak, kullanıcıya ulaşmadan önce doktor onayından geçecek.

## Dersin Toparlaması

Bu oturumda altı grup, dönem projesi olarak hazırladıkları proje önerilerini bir destek programı jürisine sunar gibi sundu: kanser hastaları için yapay zeka destekli destek ve erken teşhis platformu, çok modlu akıllı gözlük, yapay zeka kullanımını gerçek zamanlı etik açıdan denetleyen tarayıcı eklentisi, rehberli çekimle araç hasar tespiti, dijital fenotiplemeyle sosyal kaygı tespiti ve kivi bahçeleri için drone tabanlı erken uyarı sistemi. Bütün sunumlar aynı öneri iskeletini izledi: sayısal verilerle gerekçelendirilmiş problem, modüllere ayrılmış çözüm, teknik mimari, hedef kitle ve rakip analizi, iş modeli, iş paketleri, bütçe ve ölçülebilir başarı ölçütleri.

Oturumdan çıkan başlıca dersler şunlardır: rakiplerden fark bir konumlandırma haritası ya da karşılaştırma tablosuyla somut gösterilmelidir; başarı ölçütleri sayısal olmalıdır; çizelgeler, yüzdeler ve bütçe kalemleri kendi içinde tutarlı olmalıdır; yapay zeka içeren bir öneride yapay zekanın rolü ve çıktısının nasıl doğrulanacağı açıkça tanımlanmalıdır. Hocanın tek sorusu da tam bu son noktaya yönelikti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
