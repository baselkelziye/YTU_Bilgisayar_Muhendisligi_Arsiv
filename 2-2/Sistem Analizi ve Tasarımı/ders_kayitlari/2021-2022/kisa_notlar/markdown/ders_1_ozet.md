# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin gündemi (ekrandan, 00:05:00)
  - Bilgi sistemi türleri, bilgi sisteminin tarafları ve bilgi sistemi geliştirme süreci.
- Bilgi sisteminin amaçları
  - Hatırlatma: bilgi sisteminin bir amacı vardır; sıfır ya da daha fazla girdi (veri) alır, bunları işler, saklar, dağıtır ve işlenmiş, ilişkilendirilmiş bilgi olarak çıktı üretir.
  - Amaçlar türe göre değişir: bir problemin analizi, günlük işlerin yürütülmesi, üründen prototipe ve üretim kontrolüne kadar süreçlerin yönetimi, yönetim faaliyetlerine destek (raporlama, öngörü), karmaşık nesnelerin canlandırılması ve kontrolü, karar almaya destek.
- Bilgi sistemi türleri piramidi (ekrandan, 00:10:00)
  - Dört seviye, altı tür. Alttan üste:
    - İşlemsel seviye: İşlemsel Bilgi Sistemleri (İBS, Transaction Processing Systems, TPS).
    - Bilgi seviyesi: Bilgi Tabanlı İş Sistemleri (BTİS) ve Ofis Otomasyon Sistemleri (OOS).
    - Yönetim seviyesi: Yönetim Bilgi Sistemleri (YBS, Management Information Systems, MIS) ve Karar Destek Sistemleri (KDS, Decision Support Systems).
    - Stratejik seviye: Üst Yönetim Bilgi Sistemleri (ÜBS).
  - Piramidin tabanında işletme birimleri yer alır: satış ve pazarlama, üretim, finans, muhasebe, insan kaynakları.
- İşlemsel Bilgi Sistemleri (ekrandan, 00:30:00)
  - Başka sistemlere girdi ve temel oluşturur. İşlenmiş veriyi sınıflar, saklar, bakımını yapar, değiştirir, güncelleştirir, geri çağırır.
  - Akış: girdiler (veri toplama, hazırlama, giriş) → işlem (saklama, geri çağırma, sınıflama, sıralama, güncelleme) → çıktılar (raporlar, sorgu cevapları, diğer sistem girdileri, ürün).
  - Örnekler: öğrenci bilgi sistemi, sipariş takibi ve işleme, makine kontrolü, nakit yönetimi, bordro, borç/alacak muhasebesi, insan kaynakları, kartlı geçiş sistemi.
- Ofis Otomasyon Sistemleri
  - Kelime işlem, hesap tablosu, takvim, toplantı (görüntülü görüşme), doküman yönetimi, e-posta gibi günlük ofis işleri.
  - Özünde işlemsel bilgi sistemidir; ama genel amaçlı olduğu ve her kurumda değiştirilmeden kullanılabildiği için ayrı bir tür sayılır.
- Bilgi Tabanlı İş Sistemleri
  - Bilgiyi kullanarak iş (tasarım, simülasyon) üretir: CAD/CAM uygulamaları, simülasyon, sanal/artırılmış gerçeklik. Üretimden çok üretim öncesi seviyededir.
- Yönetim Bilgi Sistemleri
  - Yöneticilerin kullandığı sistemlerdir: işlerin doğru gidip gitmediğinin takibi, kontrolü, raporlanması (dashboard), gerektiğinde karar desteği.
  - Alt yönetim işlemleri kontrol eder, orta yönetim kaynak paylaşımını analiz eder, genel müdür seviyesi stratejik plan için kullanır; birimler arası bilgi akışını da sağlar.
- Karar Destek Sistemleri (ekrandan, 00:35:00)
  - Planlı ya da plansız karar vermek için tüm aşamaları destekleyen sistem; raporlardan çıkan planlı bilgi akışıyla çözüme özeldir.
  - İçerebilecekleri: özelleştirilmiş programlama dili; istatistiksel, optimizasyon, olasılık ve finans analizleri; veritabanı; grafik gösterim; tahmin, hedef arama, rapor.
  - Yapı: veri, karar modelleri ve karmaşık yazılım sistemi birbirine bağlıdır; kullanıcı yalnız karmaşık yazılım sistemiyle etkileşir.
  - Çıktı yalnız öneridir; kullanıp kullanmamak karar vericiye kalır.
- Uzman sistemler
  - Karar destek çıktısını bir geri besleme gibi kullanıp süreci otomatik olarak yeniden düzenleyen özel karar destek sistemleri.
- Üst Yönetim Bilgi Sistemleri (ekrandan, 00:40:00)
  - Stratejik seviyede çalışır; işletme dışı verileri ve YBS + KDS ile işletme içi verileri alır; veri madenciliği (OLAP, drill down) kullanır.
  - Hedefler: işletme performansı ve rakip aktivite takibi, sorunların görülmesi, fırsatların değerlendirilmesi, ileriye dönük tahmin.
- Bilgi sistemleri arası etkileşim (ekrandan, 00:45:00)
  - İBS yalnız çıktı verir (YBS, KDS, BTİS/OOS); ÜBS yalnız alır; aradaki türler hem alır hem verir.
- Bilgi sisteminin tarafları
  - Kullanıcı (müşteri), yönetici (proje yöneticisi ve üst düzey yönetici), sistem analisti, sistem tasarımcıları, yazılımcılar, destek personeli.
- Bilgi sistemi geliştirme süreci (ekrandan, 01:30:00)
  - Adımlar: problemin tanımı, fizibilite, analiz, genel tasarım, ayrıntılı tasarım, gerçekleştirme, bakım.
  - Süreç modelleri: klasik süreç (waterfall), artımlı (iteratif) model, model (prototip) oluşturma, spiral model, RUP, aşırı programlama (XP), Scrum.

## Hocanın Özellikle Vurguladığı Kısımlar

- Ofis otomasyonu da aslında bir işlemsel bilgi sistemidir
  - Ayrı tür sayılmasının nedeni çok genel amaçlı olması ve hiç değiştirilmeden her kurumda kullanılabilmesidir; bir fabrikaya özel işlemsel sistem ise bir üniversitede kullanılamaz.
- Karar destek sistemi ile uzman sistem farkı
  - Karar destek sistemi yalnız çıktı üretir, kullanıp kullanmamak yöneticiye kalır. Uzman sistem ise çıktıyı geri besleme gibi kullanarak işleri insan eli değmeden otomatik olarak yeniden düzenler.
- Kullanıcı sistemin varoluş sebebidir
  - Beklentilerini tam ve açık belirleyemeyen kullanıcı tehlikelidir: analizden sonra bile "ben bunu dememiştim" diyerek işlerin baştan yapılmasına yol açabilir.
  - Kullanıcı için sistem bir kara kutudur; programlama dili, mimari, donanım gibi teknik ayrıntılar değil, işlev ve kullanım önemlidir. Başarı kriterleri en başta kullanıcıyla birlikte belirlenmelidir.
- Sistem analisti dersin odak noktasıdır
  - İş tarafı ile teknik taraf arasındaki köprüdür; bu köprü çökerse iki taraf birbiriyle konuşamaz.
- Proje yöneticiliği ve yazılım mimarlığı birikimle kazanılan rollerdir
  - Diğer rollerden geçerek, süreci deneyimleyerek ulaşılır; "mezun oldum, mimar oldum" diye bir şey yoktur.
- Kendi kodunu test etmek doğru değildir
  - İnsan kendi hatasını her zaman göremez; ayrı test personeli daha doğru çözümdür.
- Waterfall her proje için uygun değildir
  - Gereksinimler sözleşmeyle kesin tanımlıysa (askeri proje, şartnameli ihale) en güzel modeldir; istekler muğlak ve değişkense doğasına aykırıdır.
- Aşırı programlamanın 12 pratiği incelenmeli
  - Hoca XP'nin günümüz çevik süreçlerinin çıkış noktası olduğunu, pratiklerin ayrıntılı incelenmesini istedi.

## Kısa Tekrar Notları

- Piramit (alttan üste): İBS → BTİS + OOS → YBS + KDS → ÜBS. Altı tür, dört seviye (işlemsel, bilgi, yönetim, stratejik).
- İBS: günlük işler; girdi → işlem → çıktı; öğrenci bilgi sistemi, kartlı geçiş, bordro, sipariş.
- OOS: kelime işlem, hesap tablosu, takvim, e-posta, doküman yönetimi; genel amaçlı İBS.
- BTİS: CAD/CAM, simülasyon, sanal gerçeklik; uzmanlar ve teknik personel kullanır.
- YBS: takip, kontrol, raporlama, dashboard; alt, orta ve üst yönetim kullanır.
- KDS: veri + karar modelleri + karmaşık yazılım sistemi; tahmin, simülasyon, özel rapor; çıktı yalnız öneri.
- Uzman sistem: KDS çıktısını geri beslemeyle otomatik uygulayan sistem.
- ÜBS: stratejik seviye; işletme içi + dışı veri; OLAP, drill down; 5 yıllık plan, bütçe, kâr ve iş gücü planlaması.
- Etkileşim: İBS yalnız verir, ÜBS yalnız alır, KDS yalnız ÜBS'yi besler.
- Taraflar: kullanıcı, yönetici (proje yöneticisi, üst düzey yönetici/sponsor), analist, tasarımcı, yazılımcı, destek personeli.
- Proje yöneticisi için işlev ve plan; üst düzey yönetici için maliyet ve fayda önemlidir.
- Analistin dört beceri alanı: analitik düşünme, teknik bilgi, yönetim ve iş bilgisi, insan ilişkileri.
- Geliştirme adımları: problem tanımı → fizibilite → analiz → genel tasarım → ayrıntılı tasarım → gerçekleştirme → bakım.
- Waterfall: geri dönüş yok; artımlı ve prototip modelde geri dönüşler var; spiral risk güdümlüdür; RUP kullanım senaryosu ve mimari merkezli, artımlı ve iteratiftir; XP'de 4 değer ve 12 pratik vardır; Scrum en yaygın çevik süreçtir.

## Detaylı Açıklamalar

- Bilgi sistemi türleri piramidi
  - Hocanın ekrandaki piramidinde her seviyenin örnek işleri yazar (ekrandan, 00:10:00):
    - Stratejik seviye: 5 yıllık satış tahmini, 5 yıllık plan, 5 yıllık bütçe planlama, kâr planlama, iş gücü planlaması.
    - Yönetim seviyesi: satış yönetimi, satış bölge analizi, envanter kontrolü, üretim programlama, yıllık bütçeleme, maliyet analizi, yatırım analizi, fiyat/kâr analizi.
    - Bilgi seviyesi: bilgisayar destekli tasarım/üretim, simülasyon, sanal gerçeklik, kelime işlem, doküman yönetimi, elektronik takvim.
    - İşlemsel seviye: sipariş takibi, sipariş işleme, makine kontrolü, tesis/fabrika programlama, hammadde hareketleri kontrolü, nakit yönetimi, bordro yönetimi, borçlar ve alacaklar muhasebesi, tazminat, eğitim ve geliştirme, işçi kaydı tutma.
  - Slaytta karar destek sistemlerinin kısaltması "DDS" yazıyordu; hoca bunun yanlış olduğunu, Decision Support Systems (Türkçe KDS) olması gerektiğini söyledi.
  - Hoca seviyeleri çalışan profiliyle eşleştirdi: işlemsel seviye daha çok doğrudan işin yapıldığı kısım, bilgi seviyesi mühendislik ve tasarım kısmı, yönetim seviyesi yöneticiler, en üst ise CEO, CTO, CFO, yönetim kurulu gibi üst yönetim.
- İşlemsel bilgi sistemi örneği: öğrenci bilgi sistemi
  - Girdiler: öğrenci, ders ve akademisyen bilgileri. İşlemler: ders planı oluşturma, ders kaydı, listelerin gösterilmesi, sınav tanımlama, not girişi, sınav ağırlıklarının değiştirilmesi, dönem sonunda başarı durumunun hesaplanması. Çıktılar: harf notları ve puan karşılıkları, bunların kaydedilmesi.
- İşlemsel bilgi sistemi örneği: kartlı geçiş
  - Turnikede RFID çipli kart okutulur; sistem etiketin seri numarasını okur ve merkeze gönderir (veri toplama). Seri numarasının hangi öğrenciye ait olduğu, öğrencinin tanımlı olup olmadığı ve giriş engeli bulunup bulunmadığı kontrol edilir (işlem). Uygunsa turnike açılır; içerideki öğrenci sayısı bir artar ve bu bilgi bir rapora ya da yönetim bilgi sistemine gönderilebilir (çıktı). Çıkışta aynı işlemler tersinden yapılır.
- Bilgi tabanlı iş sistemi örneği
  - Yangın söndürücü üreten bir firma, alışılmış silindir yerine küp biçimli yeni bir söndürücü tasarlamak isterse CAD uygulamasıyla dijital tasarım yapar, CAM ile üretimini ve üretim kontrolünü sağlar. Simülasyonla "hammadde azalırsa üretim ve maliyet nasıl değişir" gibi senaryolar denenebilir. Bu sistemler insanın yerini almaz; tasarımı yine insan yapar.
- Karar destek sistemi örneği
  - Fiyat takip sitelerinin geçmiş fiyat verilerine bakarak birkaç gün sonrası için fiyat tahmini vermesi tam bir karar destek davranışıdır. Kullanıcı bu öneriye uyup uymamakta serbesttir.
  - Yalnız mevcut veriyi izleyen dashboard karar desteği sunmaz, yalnız bilgi sunar (analitik raporlama). Haftalık, bölgesel, bayi türüne göre kırılımlar ve tahminler üretilebildiğinde sistem karar destek sistemine dönüşür.
  - Karar modelleri temel istatistik, finansal seri analizi ya da makine öğrenmesi modelleri olabilir; hoca Python ekosisteminde scikit-learn gibi kütüphaneleri örnek verdi.
- Uzman sistem örneği
  - Üretim bilgi sistemini ve stoku dinleyen bir sistem, üretim hızı arttığı hâlde stok besleme hızının düşük kaldığını görürse hammadde sipariş aralığını bir haftadan beş-altı güne indirir ve sipariş işlemini otomatik olarak bu aralıkta çalıştırır.
- Üst yönetim bilgi sistemi yapısı (ekrandan, 00:40:00)
  - İşletme içi veri: İBS ve YBS verileri, finansal veriler, ofis sistemleri, modelleme analiz. İşletme dışı veri: rakipler, borsa, yasal düzenlemeler. Bunlar ÜBS uçbirimine grafikler, arayüzler, rapor ve ekranlar olarak gelir.
  - "Yeni bir sektöre girelim mi" gibi stratejik kararlar için hem kendi grubunun eski verilerini hem dışarıdan toplanan rakip bilgilerini kullanır. Kullanıcısı az olduğu için genellikle kuruma özel geliştirilir.
- Bilgi sistemleri arası etkileşim (ekrandan, 00:45:00)
  - Diyagramdaki oklar:

    ```text
    İBS  -> YBS, KDS, BTİS/OOS      (yalnız verir)
    BTİS/OOS -> YBS, KDS
    YBS  -> BTİS/OOS, KDS, ÜBS
    KDS  -> ÜBS                      (tek çıktısı ÜBS)
    ÜBS  <- YBS, KDS                 (yalnız alır)
    ```

- Sistem analistinin beceri alanları (ekrandan, 01:15:00)
  - Analitik düşünme: problemi belirlemek, parçalara ayırmak, parçalar arası ilişkileri kurmak, alternatif çözümleri eş ağırlıkla karşılaştırmak.
  - Teknik bilgi: donanım, programlama dilleri, işletim sistemleri, veritabanı yönetim sistemleri, ağlar, haberleşme protokolleri; teknolojilerin nasıl entegre edileceği; sürecin tamamı (tasarım, gerçekleştirme, test). <!-- BELİRSİZ: bu beceri alanının slayttaki tam başlığı karelerde görülmedi -->
  - Yönetim ve iş bilgisi: işin işleyişine ve organizasyon yapısına hakimiyet; sektör, hedef, strateji, plan, kurum kültürü; kaynak, proje, risk ve değişim yönetimi.
  - İnsan ilişkileri: müşteri ihtiyaçlarını ve kullanıcı davranışlarını belirleyebilmek, rahat iletişim kurmak, dinlemek, ilerlemeyi belgeleyip paydaşlara aktarmak.
- Analistin problem çözme adımları (ekrandan, 01:00:00)
  - Problemi araştırmak ve anlamak → çözümün maliyetine karşılık faydaları belirlemek → çözümün ihtiyaçlarını belirlemek → alternatif çözümleri belirlemek → en iyi çözümü belirlemek → seçilen çözümün ayrıntılarını belirlemek → çözümü uygulamak → istenen sonuçların elde edildiğinden emin olmak için izlemek.
- Tasarımcılar, yazılımcılar ve destek personeli
  - Tasarımcılar: yazılım mimarı, veritabanı yöneticisi, ağ mimarı, web/mobil (ön yüz) mimarı, grafik sanatçısı, güvenlik uzmanı ve gerekirse özel teknoloji uzmanları.
  - Yazılımcılar (ekrandan, 01:20:00): iş süreçlerini ve gereksinimleri bilgisayar diline çevirir, analist ve tasarımcı girdilerini kullanır, sistemin çalışan hâlini üretir; CASE araçları kod üretimini kolaylaştırır; kod optimizasyonu ve entegrasyon önemlidir. Sistem programcıları, veritabanı programcıları ve test personeli de bu gruptadır.
  - Destek personeli (ekrandan, 01:25:00): sistemin devamlılığını sağlar; ağ iletişimi, donanım, yazılım ve parametreleri, çıktıları düzenleme, ürün desteği, güvenlik, web arayüzleri ve dış sistem entegrasyonlarından sorumludur.
- Bilgi sistemi geliştirme süreci tablosu (ekrandan, 01:30:00)

  | Adım | İşlem | Çıktılar |
  |---|---|---|
  | Problemin tanımı | Problemi ortaya koymak | İhtiyaçlar belirlenir |
  | Fizibilite çalışması | Projenin kapsamı ve hedefleri ortaya konarak olabilirliğini belirlemek | Fizibilite çalışması raporu |
  | Analiz | Problemin çözümlerini ortaya koymak | Çözümün lojik modeli |
  | Genel tasarım | Sistemin nasıl gerçekleştirileceğini belirleme | Sistemin maliyeti ve üst düzey dizaynı |
  | Ayrıntılı tasarım | Genel tasarımda belirlenen sisteme ait alt sistemlerin tanımlanması | Sistemin özellikleri ve ayrıntılı tasarım |
  | Gerçekleştirme | Programı yazma, yükleme ve test | Çalışan sistem ve dokümantasyon |
  | Bakım | Sistemin bakımını yaparak desteklemek | Çalışan sistem |

- Süreç modelleri
  - Waterfall (ekrandan, 01:35:00): gereksinim analizi → tasarım → gerçekleştirme → test → bakım; ayrıntılı biçimde gereksinim toplama → fizibilite → tasarım → kodlama → test → kurulum → bakım. Her adım bitmeden sonrakine geçilmez, geri dönüş yoktur.
  - Artımlı (iteratif waterfall): her iterasyon sonunda bir sürüm çıkar; sonuca göre gerekli aşamaya ya da en başa dönülüp süreç yeniden işletilir.
  - Model (prototip) oluşturma (ekrandan, 01:40:00): gereksinimlerin derlenmesi → taslak tasarım → model oluşturma → gereksinimlerin işlenmesi → yazılımın üretimi. Model oluşturmadan taslak tasarıma ve gereksinimlerin derlenmesine, yazılımın üretiminden gereksinimlerin işlenmesine ve gereksinimlerin derlenmesine geri dönüş vardır; prototip nihai ürüne dönüşene kadar döngü sürer.
  - Spiral model: her turda altı faz (müşteri iletişimi, planlama, risk analizi, mühendislik, yapım ve yayım, müşteri değerlendirmesi). Turlar içten dışa: kavram geliştirme, yeni ürün geliştirme, ürünü zenginleştirme, bakım. Risk güdümlüdür; çevik süreçlerin atası sayılır.
  - RUP (ekrandan, 01:45:00): nesneye yönelik, artımlı ve iteratif; kullanım senaryoları (use case) ön planda ve mimari merkezli. Fazlar: Inception, Elaboration, Construction, Transition. Her iterasyonda gereksinim, analiz, tasarım, gerçekleştirme ve test işlerinin hepsinden biraz yapılır; ağırlık iterasyonlar ilerledikçe gereksinimden teste doğru kayar.
  - Aşırı programlama (XP) (ekrandan, 01:50:00): 4 temel değer (iletişim, basitlik, geri besleme, cesaret) ve 12 pratik (sistem metaforu, ekip üyesi müşteri, kısa aralıklı yayımlar, planlama oyunu, basit tasarım, ortak kod mülkiyeti, kodlama standartları, eşli programlama, test, sürekli tümleştirme, devamlı yeniden tasarım, devam ettirilebilir hız: 40 saat/hafta).
  - Scrum: XP esaslarına dayanır; sabit uzunlukta iterasyonlar, her iterasyon başında planlama, sonunda gözden geçirme, her gün kısa bir toplantı. Kontratlı işlere uydurulması zorlamadır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
