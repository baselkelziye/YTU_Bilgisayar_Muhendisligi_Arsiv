# Ders 3 Çalışma Özeti

## Genel Konular

- Önceki konuların kısa tekrarı
  - Bilgi sistemi türleri: işlemsel bilgi sistemleri (TPS), yönetim bilgi sistemleri (MIS), karar destek sistemleri (DSS) ve üst yönetim bilgi sistemleri; bunların kurum hiyerarşisindeki yeri ve birbirleriyle ilişkisi.
  - Bilgi sistemi geliştirmede yer alan taraflar: kullanıcı, yönetici (proje yöneticisi ve üst düzey yönetici), programcı/yazılım geliştirici, sistem analisti ve bilgi sistemi destek personeli (ekrandan, 00:10:00).
  - CASE (Computer Aided Software Engineering, bilgisayar destekli yazılım mühendisliği): yazılım geliştiriciler ve sistem analistleri bu araçları bilmelidir. Ekrandaki örnekler: CASE araçları (Rational Rose, Visual Analyst), sistem geliştirme paketleri (Microsoft Access, VisualAge, PowerBuilder), bütünleşik geliştirme ortamları (Sun Forte Java, Microsoft Visual Studio .Net) (ekrandan, 00:15:00).
  - Destek personeli yalnız tekniker değildir; ağ, güvenlik ve donanımın çalışmasını sağlayan mühendisler de bu gruptadır.
- Sistem analistinin görevleri
  - Yazılım geliştiren grup ile işi isteyen kullanıcılar arasında köprü kurar; ihtiyaçları ve sorunları ortaya koyar.
  - Problem çözümünde: problemi araştırıp anlamak, çözüm maliyetini ve sağlayacağı faydayı belirlemek (fizibilite), çözüm ihtiyaçlarını ve alternatif çözümleri ortaya koymak, en iyi çözümü seçmek, seçilen çözümün ayrıntılarını analiz etmek ve sonucun istenene uygunluğunu izlemek.
- Sistem analistinin bilgi ve becerileri
  - Analitik düşünme: çözülecek problemi anlamak, büyük resmi kaybetmeden sistemin parçalarını inceleyebilmek.
  - Teknik bilgi: işletim sistemleri, veri tabanı yönetimi, haberleşme protokolleri, programlama dilleri; neyin yapılabilir olduğunu yorumlayabilmek için.
  - Yönetim ve iş (business) bilgisi: müşterinin isteklerini, hangi departmanda hangi işin yapıldığını anlamak için; kaynak, proje ve risk yönetimi bilgisi.
  - İnsan ilişkileri: yönetimle, ekip içinde ve kullanıcılarla doğru soru sorabilme, cevabı anlayabilme ve iletişim kurabilme.
- Bilgi sistemi geliştirme aşamaları ve süreç modelleri
  - Aşamalar: problem tanımı, fizibilite (olurluluk) çalışması, analiz, genel tasarım, ayrıntılı tasarım, gerçekleştirme (programlama, yükleme, test), kullanım ve bakım.
  - Süreç modelleri: klasik şelale (waterfall) modeli (bir aşama bitince diğeri başlar), prototip (model oluşturma), RAD, spiral model ve son yıllarda yaygınlaşan çevik (agile) yaklaşımlar. <!-- BELİRSİZ: altyazıda "RAT model" geçiyor; büyük olasılıkla RAD (Rapid Application Development) kastediliyor. -->
- Ön inceleme ve fizibilite çalışması
  - Amaç projenin olabilirliğini (olurluluğunu) araştırmaktır.
  - Ön inceleme: projeye gerçekten ihtiyaç var mı, ne gerekiyor, ne kadar süre gerekiyor, tahmini bütçe nedir gibi genel sorular.
  - Teknik fizibilite: günümüzdeki yazılım ve donanım imkânlarıyla soruna çözüm bulunabilir mi, bulunabilirse hangi yollarla.
- Ekonomik fizibilite
  - Yeni projenin ekonomik riski araştırılır; bütün maliyetler hesaplanarak maliyet-fayda analizi yapılır (ekrandan, 00:20:00).
  - Maliyet kalemleri: donanım ve yazılım harcamaları, personel harcamaları (sistem analisti, tasarımcı, programcı vb. adam-saat ücretleri).
  - Yöntemler: bugünkü değer (net present value, NPV), iç verim oranı (internal rate of return, IRR), başabaş noktası (break-even) ve geri ödeme süresi (ekrandan, 00:20:00).
  - Bugünkü değer yöntemi: farklı dönemlerdeki nakit giriş ve çıkışlarını paranın zaman değerini dikkate alarak bugünkü değere indirger. <!-- BELİRSİZ: formül ekranda gösterildi ama kareye girmedi; yalnız "R_t, t yılındaki net getiri" tanımı okunuyor (ekrandan, 00:25:00). -->
  - İç verim oranı: yatırımın ömrünü dikkate alır; yatırım maliyetinin yıllar itibarıyla elde edilen gelirlere göre ifade edildiği karlılık oranıdır.
  - Başabaş noktası: işletme aşamasında toplam satışların (gelirin) toplam giderlere eşit olduğu nokta; bu noktadan sonra gelir maliyeti aşar (ekrandan, 00:25:00).
  - Geri ödeme süresi: Geri Ödeme Süresi = Yatırım Tutarı / Yıllık Nakit Akışı (ekrandan, 00:30:00).
- Zaman fizibilitesi
  - Belirlenen süre içinde projenin tamamlanıp tamamlanamayacağı araştırılır; en çok kullanılan teknikler PERT ve Gantt'tır (ekrandan, 00:30:00).
  - PERT (Program Evaluation and Review Technique): ilk kez 1954'te NASA tarafından POLARIS füzesinin yapımında kullanılmış; faaliyetleri ağ şeklinde düzenler (ekrandan, 00:30:00).
  - Süre tahminleri: iyimser süre (gecikmesiz en kısa), kötümser süre (gecikmeleri hesaba katan en uzun) ve en yaklaşık (en olası) süre. Beklenen süre: $S_b = \dfrac{S_i + 4S_e + S_k}{6}$.
  - CPM (Critical Path Method): her faaliyet için tek (ortalama) süre kullanılır; PERT süreler belirsizken daha uygundur.
  - Gantt çizelgesi: problemin tanımından sistemin işletilmesine kadar bütün aktivitelerin ne zaman başlayıp biteceğini ve kilometre taşlarını (milestone) gösterir (ekrandan, 00:40:00).
  - Proje yönetim aracı olarak Microsoft Project kullanılır.
- Diğer fizibilite türleri
  - Sosyal (operasyonel, işletim) fizibilite: önerilen sistemin kullanıcılar tarafından benimsenip benimsenmeyeceği (ekrandan, 00:45:00).
  - Yönetim fizibilitesi: üst yönetimin projeyi uygun bulup desteklemesi.
  - Yasal fizibilite: patent, lisans gibi haklar ve yasalara uygunluk.
- Farklı çözüm önerilerinin değerlendirilmesi
  - Her aday sistem için ayrı fizibilite yapılır; aday sistemler matrisinde sütunlar önerilen sistemleri, satırlar teknoloji, ara birim, veri, işlem gibi özellikleri gösterir (ekrandan, 00:50:00).
  - Ağırlıklı puanlama: teknik %30, ekonomik %30, zaman %10 ağırlıkla puan verilir (ekrandan, 00:55:00).
- Uygulama (Gantt, PERT ve MS Project)
  - Gantt çizelgesi 1910'larda Henry Gantt tarafından önerilmiştir; faaliyetlerin süresi, başlangıç-bitiş zamanları ve kullanılan kaynaklar diyagramdan okunur (ekrandan, 01:10:00).
  - İş kırılım yapısı (Work Breakdown Structure, WBS): her faaliyet alt faaliyetlere bölünür.
  - Faaliyetler arası ilişkiler: bitiş-başlangıç (finish to start), başlangıç-başlangıç (start to start), bitiş-bitiş (finish to finish), başlangıç-bitiş (start to finish).
  - Kritik yol kırmızı, kritik olmayan faaliyetler mavi, bolluk (slack) gri uzun çizgiyle gösterilir; süresi sıfır olan görev kilometre taşıdır (ekrandan, 01:15:00).
  - Kaynak: insan, ekipman, para gibi projenin ilerlemesi için gereken her şey; ücret girilince maliyet hesaplanır.
  - PERT diyagramı graf temellidir: faaliyetler düğüm, aralarındaki bağlantılar kenardır; ilişkileri gösterir ama paralelliği Gantt kadar iyi göstermez.
  - MS Project'te bir bitirme projesi örneği adım adım kuruldu (literatür taraması, danışman toplantısı, veri seti oluşturma, ara rapor yazımı, uygulama) (ekrandan, 01:40:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Bugünkü değer formülünü ezberlemek gerekmez
  - Ama ekonomik fizibilitede hangi analizlerin yapıldığını ve bugünkü değerin neyle ilgili olduğunu bilmek gerekir.
- Ekonomik fizibilite yalnız maliyet değildir
  - Maliyete karşılık ne kadar kâr ve fayda sağlanacağı da sorulur (maliyet-fayda analizi). Hoca bunu "attığımız taş ürküttüğümüz kurbağaya değecek mi" diye özetledi.
- Zaman kritik bir faktördür
  - Süresi belli (deadline'ı olan) bir işte, iş ne kadar iyi yapılırsa yapılsın geç biterse anlamını yitirir.
- Sosyal fizibilite ihmal edilmemelidir
  - Teknik olarak iyi bir sistem, kullanıcı alışkın değilse başarısız olabilir (banka çalışanları ve dokunmatik ekran örneği).
- Üst yönetimin desteği
  - Projenin başarısı için üst yönetimin tam desteğini almak çok önemlidir.
- Puanlama yorumla birlikte kullanılır
  - Aday sistem karşılaştırmasında sayılar yalnız başlangıçtır; yorum da önemlidir.
- MS Project'te kritik yolu ve bolluğu araç hesaplar
  - Süreler ve öncüller girilince hangi görevin kritik olduğu ve bolluk süreleri otomatik belirlenir; bunları görmek için "Biçim" menüsünde "Kritik Görevler" ve "Bolluk" işaretlenmelidir.

## Kısa Tekrar Notları

- Sistem analisti: kullanıcı ile geliştirici arasında köprü; problemi anlar, maliyet-fayda belirler, alternatifleri değerlendirir.
- Analist becerileri: analitik düşünme, teknik bilgi, yönetim ve iş bilgisi, insan ilişkileri.
- Aşamalar: problem tanımı, fizibilite, analiz, genel tasarım, ayrıntılı tasarım, gerçekleştirme, bakım.
- Fizibilite türleri: teknik, ekonomik, zaman, sosyal (operasyonel), yönetim, yasal.
- Ekonomik fizibilite yöntemleri: NPV, IRR, başabaş noktası, geri ödeme süresi.
- Geri ödeme süresi = yatırım tutarı / yıllık nakit akışı.
- Toplam maliyet = sabit maliyet + çalıştırma giderleri; başabaş noktasında toplam gelir = toplam maliyet.
- PERT beklenen süre: $(S_i + 4S_e + S_k)/6$; CPM tek süre kullanır.
- Gantt: zaman çizelgesi, kilometre taşı, kritik yol, kaynak ataması; PERT: graf, ilişkiler.
- Faaliyet ilişkileri: FS, SS, FF, SF.
- Kritik yol kırmızı, kritik olmayan mavi, bolluk gri; sıfır süreli görev kilometre taşıdır.

## Detaylı Açıklamalar

- Sistem analistinin problem çözümündeki yeri
  - Sistem analisti, işi isteyen taraf ile yazılımı geliştiren taraf arasında çalışır. Önce problemin ne olduğunu araştırır ve anlar, sonra çözümün maliyetini ve bu maliyete karşılık sağlanacak faydaları belirler. Bu, fizibilite analizinin konusudur. Ardından çözüm ihtiyaçlarını, alternatif çözümleri ve bunların en iyisini ortaya koyar; seçilen çözümün ayrıntılarını analiz eder ve sonucun başta istenene uygun olup olmadığını izler.
  - Bunun için sistemin hedeflerini, kalite faktörlerini, maddi ve zaman kısıtlarını doğru anlamalı ve karşı tarafa doğru anlatabilmelidir. Teknik bilgi, neyin yapılabilir olduğunu söyleyebilmek için; iş bilgisi, müşterinin dilini ve kurumun işleyişini anlamak için; insan ilişkileri ise doğru soruyu sorup cevabı doğru yorumlamak için gereklidir.

- Ekonomik fizibilitenin hesap mantığı
  - Bir bilgi sistemi yatırımı bugün para harcanmasını gerektirir, faydası ise ileriki yıllarda gelir. Bu nedenle bugün yapılan harcamanın ileride elde edilecek getiriyle kıyaslanması gerekir. Bugünkü değer yöntemi, gelecekteki nakit akışlarını bugünkü değere indirger; nakit akışlarının bugünkü değeri başlangıç yatırımından büyükse yatırım kabul edilebilir.
  - Başabaş noktası grafiğinde (ekrandan, 00:25:00) yatay eksen birim, dikey eksen maliyettir. Sabit maliyet yatay bir çizgidir (donanım alımı, yazılım geliştirme, geliştirme personeli). Toplam maliyet, sabit maliyetin üstüne çalıştırma giderlerinin eklenmesiyle artan bir doğrudur. Toplam gelir sıfırdan başlar ve birim (satış, kullanım) arttıkça yükselir. İki doğrunun kesiştiği nokta başabaş noktasıdır; bu noktadan sonra sistemin geliri maliyetinden yüksektir. Hoca paket program örneği verdi: program hazırlandıktan sonra farklı kurumlara satıldıkça maliyet karşılanır.
  - Geri ödeme süresi, yatırımın yapılıp yapılmayacağına karar vermede en çok kullanılan yöntemlerden biridir ve yatırımın kaç yılda kendini ödeyeceğini verir.

- PERT, CPM ve Gantt
  - Yazılım projesinde bir aşamanın süresi kimyasal bir proses gibi kesin değildir. Bu yüzden PERT'te her iş için iyimser, kötümser ve en olası süre verilir ve bunlardan beklenen süre hesaplanır. Süreler kesin biliniyorsa tek süre kullanan CPM yeterlidir.
  - PERT ağında olaylar mantıksal bir sırayla dizilir; şelale modelinde aşamalar arka arkaya gelir, ama alternatif yollar da olabilir. Ekrandaki örnekte üç yol ve süreleri verildi: 1-2-5-7-8 = 19 hafta, 1-4-6-7-8 = 15 hafta, 3-4-6-7-8 = 13 hafta (ekrandan, 00:40:00).
  - Gantt çizelgesinde yapılacak işler tarih sırasıyla, kilometre taşlarıyla, en erken ve en geç başlama-bitiş tarihleriyle ve kritik yolla birlikte gösterilir. Kilometre taşı, sistem geliştirme sürecindeki dönüm noktasıdır (analizin bitmesi, tasarımın bitmesi gibi).

- Aday sistemlerin karşılaştırılması
  - Ekrandaki örnekte (ekrandan, 00:55:00) üç aday sistem teknik (%30), ekonomik (%30) ve zaman (%10) fizibilitesine göre puanlandı. Ekonomik satırda maliyetler yaklaşık 350.000 $, 418.040 $ ve 400.000 $; geri dönüş süreleri 4,5, 3,5 ve 3,3 yıl; net getiriler 210.000 $, 306.748 $ ve 325.500 $'dır. Zaman satırında hazır alınacak birinci sistem 3 aydan az sürdüğü için en yüksek puanı alır.

- MS Project uygulaması
  - Görevler otomatik zamanlanır: süre ve öncüller girilince başlangıç ve bitiş tarihleri araç tarafından hesaplanır. Üst görevin süresi alt görevlerden hesaplanır.
  - Öncül alanında görev kimliği yazılır; "TB" bitiş-başlangıç, "BB" başlangıç-başlangıç ilişkisidir, "+1 gün" öteleme ekler, birden çok öncül noktalı virgülle ayrılır (ekrandan, 01:40:00).
  - Varsayılan çalışma haftası pazartesi-cuma'dır; "Çalışma Zamanını Değiştir" ile cumartesi ve pazar eklenirse görev süreleri değişmez, bitiş tarihi öne gelir.
  - Kaynak sayfasında kişilerin ücreti girilir; örnekte haftalık 30 birim ücretle 3 günlük işin maliyeti 18 olarak hesaplandı.
  - "Ağ Diyagramı" görünümü Gantt'ı PERT diyagramına çevirir; kilometre taşları farklı (elmasa benzer) şekilde gösterilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
