# Ders 11 Çalışma Özeti

## Genel Konular

- Ders biçimi: öğrenci girişim projesi sunumları (son oturum)
  - Bu derste konu anlatımı yapılmaz. Gruplar, önceki derslerde üzerinde çalışılan teknogirişim proje önerisi biçiminde hazırladıkları iş fikirlerini sunar (Zoom kaydı; slaytlar öğrencilerin ekran paylaşımından).
  - Bu derste üç sunum yapılır. Her sunumun ardından soru-cevap olur; hoca ilk sunumdan sonra proje önerisi sunumunun nasıl olması gerektiğine dair ayrıntılı geri bildirim verir.
  - Sunumlarda ortak başlıklar: sektör ve ihtiyaç, ürün ve hizmetler, kullanılacak yöntem ve teknolojiler, iş-zaman planı, başarı kriterleri, rakip analizi, mali tablo.
- Sunum 1: Dijital kasiyer (self-servis restoranlar için görüntü tanıma ile ödeme otomatı)
  - Hedef kitle self-servis hizmet veren restoranlardır. Bu niş için ayrı sektör verisi bulunmadığından ev dışı tüketim ve İstanbul gastronomi ekonomisi raporlarından genel veriler kullanılır: 2020'de sektör büyüklüğü yaklaşık 125 milyar TL, pandemiyle birlikte büyük düşüş, yaklaşık 1 milyon kişilik istihdam; restoran harcamalarının kişi başı gelire oranı yaklaşık %6. <!-- BELİRSİZ: 2021 düşüşünün "58 milyar TL'ye düşüş" mü "58 milyar TL'lik düşüş" mü olduğu altyazıdan net değil. -->
  - Karşılaştırma slaytı (ekrandan, 00:10:00): dijital kasiyer personel maliyetini düşürür, dijital ödeme sistemleriyle entegre çalışır, müşteri deneyimini artırır; insan kasiyerde güvenilir personel bulma zorluğu, sahte para maliyeti ve yoğun saatlerde yanlış hesap sorunları vardır.
  - Nakit kaldırılır; ödeme kredi kartı ya da dijital yemek kartı (QR kodu kameraya gösterilerek) ile alınır. Satış verisi, hangi tepside ne satıldığını raporlayarak müşteri alışkanlıklarının analizine imkân verir.
  - İki ürün (ekrandan, 00:15:00): otomat (monitör, kamera, sabit disk, fiziksel kart okuyucu ve geliştirici kart; yazılım çevrimdışı ve çevrimiçi çalışır) ve online satış platformu (müşterinin menü ve ürün bilgilerini yönettiği otomasyon sistemi; öğrenilmiş bilgi bulut depolamada yedeklenir; otomatlar platforma asenkron bağlıdır).
  - Otomat akışı (ekrandan, 00:15:00): kameradan tepsinin algılanması → tepsinin fotoğrafının çekilmesi → fotoğraftaki ürünlerin makine öğrenmesi yöntemiyle tanınması → tanınan ürünlerin fiyatlarıyla monitörde gösterilmesi → kullanıcının ödeme yöntemini seçip ödemeyi tamamlaması → satışın kaydedilmesi.
  - Teknolojiler: istemcide makine öğrenmesi, asenkron mesaj kuyrukları (RabbitMQ ya da Kafka), yerel veritabanı, tak-çıkar donanım entegrasyonu, nesne yönelimli programlama; platformda bulut (depolama, barındırma, veritabanı; ilk yıl paylaşımlı kullanım için aylık yaklaşık 60 dolar), Angular/React bileşen tabanlı ön yüz, platformdan bağımsız ASP.NET Core.
  - İş planı: kuruluş, veri toplama ve ayrıştırma, veri modeli ve algoritma geliştirme, platform ve istemci yazılımı (yazılım yaşam döngüsü aşamalarıyla), prototip ve üreticiden numune, stres/yük/performans testleri, dış bir güvenlik firmasından KVKK uyumluluğu ve projenin baştan sona test edilmesi hizmeti, ilk müşteriyle dağıtım; satış yalnız kendi sitesinden, reklam dijital ajanslarla. Sonraki aşamada stok yönetimi ve akıllı stok tahmini.
- Sunum 2: İletişim tasarımı terminolojisi üzerine basılı çizgi roman ve interaktif görsel roman
  - Amaç: tasarım öğrencileri ve profesyonelleri için özel amaçlı İngilizce (ESP) kapsamında tasarım terminolojisini öğreten, ders dışı yardımcı bir kaynak üretmek. Bu alanda Türkçe/ulusal kaynak yetersiz, ithal kitaplar pahalıdır.
  - Çıktılar: basılı çizgi roman, interaktif görsel roman ve ek kaynakların (okuma parçaları, dil çalışmaları) bulunduğu web sayfası.
  - Tasarım ve içerik (ekrandan, 00:35:00): tasarım konsepti Scott McCloud'un "Understanding Comics" (1993) kitabından esinlenir; karakter tasarımı Comicgen V1 (açık kaynak, iki boyutlu karakter üretici); HTML5 tarafında EaselJS; görsel roman motoru Ren'Py (Python tabanlı; altyazıda ve slaytta "Penry/PEN'RY" diye geçer); iletişim tasarımı terminolojisi ve ek kaynaklar.
  - Pazarlama: 2022 itibarıyla 54 görsel iletişim tasarımı bölümüne numune gönderilmesi ve hocalarla örnek ders izlencesi paylaşılması. Başarı kriterleri: en az bir bölümde kullanılması, minimum satış sayısına ulaşılması, yurt dışında ilk satış; uzun vadede küresel kullanım ve alt alanlara (oyun tasarımı, veri görselleştirme, yeni medya) yönelik kaynaklar.
  - Süreç (ekrandan, 00:40:00): 2023'te kuruluş, gereksinim analizi, tasarım; 2024'te basılı çizgi roman, interaktif görsel roman ve internet sitesinin oluşturulması ile son testler. İki ayak birbirine bağlıdır; interaktif roman basılı romanın daha dar kapsamlı bir parçası gibidir.
  - Mali tablo: teçhizat/yazılım alımı 32 bin TL, danışmanlık yaklaşık 68 bin TL, 16 ay personel 240 bin TL. Kitap satış fiyatı 120 TL, yayınevindeki birim maliyet 43,80 TL; yazar telifi olarak satışın %50'si alınır. Satışın 160 adetten en az 340 adete çıkması ve 3. yılın sonunda başa baş noktasına gelinmesi hedeflenir.
  - Rakipler: üniversitelerin PDF olarak paylaştığı kaynaklar ve profesyonel olarak basılan tek bir sanat-tasarım ESP kitabı (yaklaşık 70 dolar); benzer kitaplar belirli bir İngilizce düzeyi gerektirir ve interaktif ek kaynak sunmaz.
- Sunum 3: Algoritmik merkeziyetsiz finans (DeFi) protokolü
  - Merkeziyetsiz finans: geleneksel finansta bir aracı kurum (banka, yatırım şirketi) paranın emanetçisidir; DeFi'da aracı yoktur, işlemler akıllı sözleşmeler üzerinden yürür. Açık kaynak oldukları için şeffaftır.
  - Ürün ve hizmetler (ekrandan, 00:50:00): merkeziyetsiz borç verme (kripto paralarını ödünç verip faiz kazanma), staking (tokenları platformda belli süre kilitleyerek yönetişim kararlarına oy verme ve ödül kazanma), risk yönetimi araçları, çapraz zincir desteği (birden fazla blok zincir ağı), kullanıcı dostu arayüz, güvenlik ve şeffaflık.
  - Farklılaştırıcı: matematiksel bir algoritmayla rekabetçi faiz oranları ve token teşviki; 3. parti firmalarca güvenlik denetimi (audit).
  - Yöntemler (ekrandan, 00:55:00): 1) çevik (Agile) geliştirme, 2) akıllı sözleşme geliştirme, 3) zincirler arası iletişim, 4) sürüm kontrolü, 5) otomatik testler, 6) sürekli entegrasyon ve dağıtım (CI/CD), 7) bağımsız güvenlik denetimleri.
  - Akıllı sözleşme: belirli şartlar yerine gelince kendiliğinden çalışan koddur; örnek olarak bir kısıtlamanın, kullanıcı belli miktarda kripto yatırınca kalkması verilir.
  - İş planı: tasarım → çekirdek bileşen geliştirme (ön yüz ve arka uç) → prototip ve alfa/beta testleri → güvenlik denetimi ve uyumluluk → lansman ve pazarlama. Kısa vade (0-6 ay) temel bileşenler ve akıllı sözleşmeler; orta vadede yeni blok zincirler; uzun vade (18 ay ve sonrası) sektörde liderlik.
  - Rakip analizi tablosu (ekrandan, 01:00:00): proje, AAVE, MakerDAO ve Compound; düşük faiz oranları, yenilikçi algoritma, zincirler arası uyum, kullanıcı dostu arayüz ve hızlı işlem süresi ölçütleriyle karşılaştırılır.
  - Teknoloji yığını (soru-cevaptan): akıllı sözleşmeler Solidity, ön yüz JavaScript/React, arka uç veritabanı için MS SQL Server ya da Oracle (karar verilmemiş).

## Hocanın Özellikle Vurguladığı Kısımlar

- Proje önerisi sunumunda muğlak ifadeler yerine somut teknik bilgi
  - "Cihazdaki algoritmalarla çözeceğiz" ya da "bu teknolojilerle bu iş rahat yapılıyor" gibi havada kalan ifadeler yerine jüri spesifik bilgi bekler: hangi algoritma, nasıl çözülecek, beklenen başarı oranı ne?
- Başarı kriteri ve literatür
  - Benzer bir problemi (örneğin tabaktaki yemeği görüntüden tanıma) daha önce mutlaka birileri denemiştir. O çalışmaların başarı oranları ne, sen neyi başarılı sayacaksın, hangi durumda proje başarısız olacak? Bunlar net konmalıdır.
  - Örnek soru tipi: aynı gün birbirine benzeyen yemekler (kuru fasulye, nohut, barbunya) sunulursa bunların ne kadarını, ne kadar hatayla ayırt edebilmeyi bekliyorsun?
- Sunum süresinin yönetimi sunucunun sorumluluğudur
  - Teknik ayrıntı sunumu uzatacaksa, daha az önemli slaytlar hızlı geçilip yer açılmalıdır.
  - Genel bir "projeyi mümkün kılan teknolojiler" slaytı yerine, bileşenleri ve her bileşende hangi problemin neyle çözüleceğini kısa anahtar kelimelerle gösteren basit bir blok diyagram tek slaytta çok daha fazlasını anlatır.
- Görsel tasarım tek başına yetmez
  - Hoca ilk sunumun görselliğini beğenir ama içeriğin teknik tarafının doldurulması gerektiğini söyler.

## Kısa Tekrar Notları

- Bu ders bir sunum oturumudur: dijital kasiyer, tasarım terminolojisi çizgi romanı ve DeFi protokolü.
- Proje önerisinde jüri sorusu: hangi algoritma, hangi başarı oranı, başarı kriteri ne, literatürde benzer çalışmalar ne kadar başarılı?
- Genel teknoloji listesi yerine bileşen blok diyagramı + anahtar kelimeler.
- Sunum süresini yönetmek sunucunun işidir; az önemli kısımlar kısaltılıp teknik kısma yer açılır.
- Görüntü tanıma tabanlı otomat akışı: algılama → fotoğraf → makine öğrenmesiyle tanıma → fiyatlı liste → ödeme → kayıt; çevrimdışı/çevrimiçi çalışma ve asenkron kuyrukla senkronizasyon.
- Self-servis otomatın açık sorunu, ödemeden çıkan müşteridir; bu temelde bir turnike problemidir.
- DeFi: aracısız, akıllı sözleşmeye dayalı, açık kaynak ve şeffaf; staking ile yönetişime katılım.
- Rakip analizi ölçüt × rakip tablosuyla verilir.

## Detaylı Açıklamalar

- **Dijital kasiyerin çalışma biçimi.** Self-servis restoranda müşteri sıraya girip yemeklerini tepsiye aldıktan sonra normalde kasiyere ödeme yapar. Projede kasiyerin yerini kamera ve monitörden oluşan bir otomat alır. Müşteri geldiğinde sistem önce tepsiyi, sonra tepsideki yemekleri görüntüden tanır ve monitörde güncel fiyatlarıyla bir liste çıkarır. Müşteri ödeme yöntemini seçer; kredi kartı otomatın kart okuyucusundan, dijital yemek kartı ise QR kodun kameraya gösterilmesiyle alınır. Satış kaydedilir; bağlantı varsa mesaj kuyruğu üzerinden hemen platforma gönderilir, yoksa otomat çevrimdışı çalışmaya devam eder ve veriyi daha sonra aktarır (ekrandan, 00:15:00). Sunum, yıllar içinde biriken "doğrulanmış ürün görüntüsü" verisinin ayrıca ticari bir değer taşıdığını öne sürer.
- **Hocanın geri bildirimi: jürinin bekledikleri.** Hoca, böyle bir proje önerisinde jürinin doğrudan soracağı soruları sıralar: Hangi algoritma kullanılacak? Beklenen başarı oranı ne? Benzer görünen yemekler aynı gün sunulursa hangi doğrulukla ayrılabilecek? Tabaktaki yemeği tanıma üzerine daha önce görüntü işleme ya da derin öğrenme çalışmaları yapılmıştır; bu çalışmalarda elde edilen başarı oranları ve projenin kendi başarı kriteri (ne olursa "tamam", ne olursa "olmadı" denecek) sunumda yer almalıdır. Öğrenci, benzer bir sistemin Japonya'da bir kampüste denendiğini ve test aşamasında başında bir görevli durduğunu belirtir; hoca bu tür bilgilerin ve teknik ayrıntının sunuma girmesi gerektiğini söyler.
- **Ödemeden çıkma sorusu.** Bir dinleyici, hesabı ödemeden gitmeye çalışanlara karşı önlemi sorar. Sunucu bunu henüz düşünmediğini söyler; hoca bunun temelde bir turnike problemi olduğunu belirtir. Sunucu, ödeme alındıktan sonra kapının kısa bir süre (örneğin 15 saniye) açık kalacağı bir turnike senaryosunu önerir.
- **Çizgi roman projesinin teknik araçları.** Karakterler açık kaynak Comicgen ile üretilir; bu araçla karakterlere komut verilip sahneler oluşturulabilir ve çıktılar HTML5 sayfalarına (EaselJS ile) gömülebilir. İnteraktif görsel roman, Python tabanlı Ren'Py motoruyla geliştirilir; sunuma göre bu motorla 1500'den fazla görsel roman ve oyun yapılmıştır (ekrandan, 00:35:00).
- **DeFi protokolünün işleyişi.** Kullanıcılar elindeki kripto paraları (Bitcoin, Ethereum, Avalanche, Polygon vb.) platforma ödünç vererek faiz kazanır, başkaları da bunları borç alır; bu, bankaya mevduat yatırma ve kredi çekmenin aracısız karşılığıdır. Staking'de kullanıcı tokenlarını belli bir süre platforma kilitler ve yönetimin önerdiği değişikliklere evet/hayır oyu verir. Zincirler arası iletişim farklı blok zincirler arasında veri ve varlık aktarımını sağlar. Platformun güvenliği bağımsız güvenlik denetimiyle, şeffaflığı açık kaynak olmasıyla sağlanır. Rakip analizi tablosunda proje bütün ölçütlerde "O" (var) olarak gösterilir; AAVE zincirler arası uyum ve hızlı işlem süresinde, MakerDAO yenilikçi algoritmada, Compound kullanıcı dostu arayüzde "O", diğer hücreler "X"tir (ekrandan, 01:00:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
