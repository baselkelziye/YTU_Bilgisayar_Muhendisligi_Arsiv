# Ders 12 Çalışma Özeti

## Genel Konular

- Dersin yapısı: TÜBİTAK 1001 formatında proje önerisi sunumları
  - Bu derste konu anlatımı yoktur. Kayıt bir Zoom oturumudur; dört grup dönem ödevi olarak hazırladıkları TÜBİTAK 1001 araştırma projesi önerilerini ekran paylaşarak sunar (ekrandan, 00:50:00). Hoca sunumlar arasında kısa geri bildirim verir.
  - Sunumlar başvuru formunun ana başlıklarını izler: konu ve önemi, amaç ve hedefler, yöntem, iş paketleri ve iş-zaman çizelgesi, risk yönetimi, araştırma olanakları, yaygın etki ve bütçe.
  - Sunulan dört öneri: doğrusal regresyonla otomatik vardiya planlama sistemi, IoT tabanlı akıllı sulama sistemi, akıllı şehirler için veri analizi platformu ve meslek lisesi öğrencilerinin matematik başarısını etkileyen faktörler üzerine bir araştırma.
- Doğrusal regresyonla otomatik vardiya planlama önerisi
  - Konu: vardiya tahminleme, perakende sektöründeki iş gücü yönetimini otomatikleştiren ve optimize eden yapay zekâ tabanlı bir yazılım geliştirme projesidir (ekrandan, 00:05:00).
  - Problem: vardiya planı çoğu perakende işletmesinde mağaza müdürü tarafından her hafta elle hazırlanır. Geçmiş dönem verisine (ör. önceki bayram dönemi) bakarak yapılan elle planlama zaman alır, değişen müşteri trafiğine uyum sağlayamaz ve en yoğun saatleri öngöremediği için verimsizdir.
  - Hedef: mağaza kapasitesi, müşteri yoğunluğu, personelin görev tanımları ve ziyaretçi sayısı gibi kısıtları dikkate alarak hızlı bir vardiya planı üretmek; müşteri memnuniyeti, satış ve personel memnuniyetini artırmak.
  - Yöntem: doğrusal regresyonla geçmiş satış verisi ve diğer faktörlerden (mağaza konumu, mevsim, özel günler, kampanyalar, yoğun saatler) satış ve personel ihtiyacı tahmin edilir.
  - Uygulama adımları (ekrandan, 00:10:00): sistemi seçme ve kurma, mevcut vardiya planlama sistemleriyle entegrasyon, sistemin izlenmesi ve optimize edilmesi.
  - Yedi iş paketi (ekrandan, 00:15:00): veri toplama ve işleme, makine öğrenmesi modeli geliştirme, optimizasyon modeli geliştirme, pilot uygulama, değerlendirme ve raporlama, sistemin mağazalara dağıtımı, sistemin desteklenmesi ve izlenmesi.
- IoT tabanlı akıllı sulama sistemi önerisi
  - Problem: tarıma elverişli toprakların ve tarıma ilgi duyan kitlenin azalması, tarımsal su kaynaklarının kısıtlılığı ve insan gücünün daha verimli kullanılması ihtiyacı (ekrandan, 00:20:00). Sulama sürerken müdahale etmek zordur; elle ya da otonom uzaktan sulama kontrolü yoktur.
  - Amaç: çiftçinin araziye gitmeden mobil uygulamadan hava sıcaklığı, toprak nemi ve ışık verilerini izleyip sulamayı otonom ya da elle yönetebileceği bir sistem.
  - Donanım: NodeMCU (Wi-Fi bağlantılı mikrodenetleyici; veriyi buluta aktarır, uzaktan kontrolü sağlar), Arduino Nano (sensör verisi toplama ve motor kontrolü), toprak nem sensörü, DHT11 sıcaklık ve nem sensörü, 16x2 LCD ekran.
  - İş-zaman çizelgesi 36 aylık, beş iş paketlidir; paketlerin başarıya katkı yüzdeleri 15, 15, 20, 30 ve 20'dir (ekrandan, 00:25:00).
  - Uygulama arayüzü prototipi sıcaklık, hava nemi, toprak nemi ve ışık göstergeleriyle bir toprak nem grafiği içerir (ekrandan, 00:30:00).
  - Riskler: yüksek maliyetin kısıtlı bütçeli tarım işletmeleri için engel olması ve farklı yazılım ile donanımların entegrasyonu.
- Akıllı şehirler için veri analizi platformu önerisi
  - Sensörler, kameralar, trafik sistemleri, sosyal medya ve diğer kaynaklardan gelen veriyi analiz ederek şehir yöneticilerinin karar almasını destekleyen bir platform.
  - Akıllı şehir dönüşümü yol haritası altı aşamalıdır (ekrandan, 00:35:00): ekosisteme entegrasyon, kurumsal kapasitenin artırılması, dönüşüm kararlarının alınması, kolaylaştırıcı ortamın oluşturulması, kentsel hizmetlerin dönüşümü, izleme-değerlendirme-raporlama.
  - Uygulama örnekleri: ulaşım optimizasyonu (trafik ışığı senkronizasyonu, toplu taşıma rotaları), suç modellerinin analiziyle kamu güvenliği, enerji tüketiminin analizi, atık toplama rotalarının optimizasyonu.
  - Platform özellikleri üç başlıkta incelenir: bağlantı (sürekli canlı veri akışı), sürdürülebilirlik ve yaşam kalitesi (ekrandan, 00:40:00).
  - Hedefler: veri entegrasyonu, gerçek zamanlı veri işleme, analitik modüller ve kullanıcı dostu arayüz (ekrandan, 00:45:00).
  - Risk: canlı veri çekildiği için kişisel verilerin sızmaması ve altyapının (ör. su şebekesi) dışarıdan müdahaleye açık olmaması gerekir; güvenlik ayrı bir çalışma ister.
- Meslek lisesinde matematik başarısını etkileyen faktörler önerisi
  - Bir sosyal bilim araştırması tasarımıdır: araştırma amacı ve hipotezler, hedef kitle, örneklem büyüklüğü ve örnekleme yöntemi belirlenir.
  - Bağımlı değişken matematik başarısı; bağımsız değişkenler demografik özellikler (yaş, cinsiyet), öğrenme stratejileri, öğretim yöntemleri, okul kaynakları ve aile faktörleridir (ekrandan, 00:55:00).
  - Veri toplama karma yöntemdir: nicel veri için anket ve standart testler, nitel veri için odak grupları ve derinlemesine mülakatlar. Analizde ilişkisel analiz, doğrusal regresyon ve faktör analizi kullanılacaktır.
  - Beş iş paketi: araştırma tasarımı, veri toplama (anketin geçerlik ve güvenirlik testi dahil, ekrandan, 01:00:00), veri analizi yöntemlerinin belirlenmesi, bulguların raporlanması ve yaygınlaştırma, süreç değerlendirmesi.
  - Riskler ve B planları (ekrandan, 01:05:00): katılımcı ilgisizliği (iletişim stratejisini güçlendirme), veri kaybı (yedekleme), analiz yönteminin veriye uymaması (alternatif yöntemler), ekibin dağılması (ikili-üçlü görev paylaşımı ve sürekli dokümantasyon).
  - Öngörülen çıktılar (ekrandan, 01:10:00): en az bir makale ya da bildiri, öğrencilere yönelik eğitim materyalleri ve rehberler, bu konuda tezler.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sunumda konuşanın kamerası açık olmalıdır
  - Hoca ilk gruba kameranın açık olması gerektiğini hatırlatır; sunum becerisi değerlendirmenin bir parçasıdır.
- Slayt okunmaz, anlatılır
  - Son grubun anlatımı için hoca slaytları okumadan gerçekten anlattıklarını ve bunun iyi olduğunu söyler.

## Kısa Tekrar Notları

- TÜBİTAK 1001 önerisinin iskeleti: konu ve önem, amaç, yöntem, iş paketleri ve iş-zaman çizelgesi, risk yönetimi ve B planı, araştırma olanakları, yaygın etki, bütçe.
- İş-zaman çizelgesinde her paket için aylar ve paketin başarıdaki önemi (yüzde) verilir; yüzdelerin toplamı 100'dür.
- İş paketi tanımı: amaç, yapılacak işler, başarı ölçütü, ara çıktılar.
- Bağımlı değişken incelenen sonuçtur (matematik başarısı, satış); bağımsız değişkenler onu etkilediği düşünülen faktörlerdir.
- Nicel veri: anket, standart test; nitel veri: odak grubu, derinlemesine mülakat. İkisi birlikte karma yöntemdir.
- Anketin geçerliği ve güvenirliği uygulamadan önce test edilir.
- Risk tablosu her riske bir önlem eşler: ilgisizlik → iletişim, veri kaybı → yedekleme, uygun olmayan yöntem → alternatif yöntem, ekip dağılması → dokümantasyon.
- Pilot uygulama, modelin geniş dağıtımdan önce sınırlı sayıda birimde gerçek veriyle doğrulanmasıdır.

## Detaylı Açıklamalar

- Bu ders, araştırma yöntemleri dersinde anlatılan proje önerisi yazımının uygulamasıdır. Dört grubun önerileri aynı iskeleti izler: bir problem tanımlanır, amaç ve hedefler yazılır, yöntem seçilir, iş iş paketlerine bölünüp aylara yayılır, riskler ve B planları listelenir, beklenen çıktılar ve etkiler belirtilir.
- Vardiya planlama önerisi, bir tahmin problemini doğrusal regresyonla çözer. Geçmiş satış verisi, hava durumu ve özel günler, anket ve görüşme verisi ile haftalık ve saatlik ziyaretçi sayısı toplanıp işlenir. Ardından farklı algoritmalar denenir, en iyi model seçilir ve bir matematiksel programlama (optimizasyon) modeli kurulur. Model önce pilot mağazalarda gerçek veriyle doğrulanır, sonra bütün mağazalara dağıtılır; kullanıcı eğitimi, rehberler ve sürekli iyileştirme son paketlerdedir (ekrandan, 00:15:00). Grubun beklediği kazanımlar dengeli vardiya düzeni, iş gücünün daha etkin kullanılması, müşteri memnuniyeti ve veri odaklı karar almadır.
- Akıllı sulama önerisi bir donanım-yazılım geliştirme projesidir. İş paketleri kapsam belirleme ve literatür araştırmasıyla başlar, elektronik malzemelerin seçimi ve temini, donanım testleri ve gömülü yazılım, verinin internet ve mobil uygulamada görünür hâle getirilmesi, bütün bileşenlerin birleştirilmesi ve raporlamayla sürer. Elektronik tasarımda sensör ve mikrodenetleyicilerin yerleşimi ile güç beslemesi planlanır; yazılım tarafında mikrodenetleyici yazılımı, ağ yazılımı ve bulut entegrasyonu yapılır, en sonda test ve doğrulama gelir. <!-- BELİRSİZ: Bütçe tablosu karede görülmedi; altyazıda toplam maliyet yaklaşık 297 bin TL olarak geçiyor, değer kareyle doğrulanmadı. -->
- Akıllı şehir önerisi bir veri entegrasyonu ve analitik platformudur. Şehir yönetim sistemleri, halka açık veri kaynakları, trafik yönetim sistemi, meteoroloji ve güvenlik verileri bir veri deposunda birleştirilir. Gerçek zamanlı işleme anlık kararlar içindir (ör. trafik sıkışınca alternatif yola yönlendirme, yangında ilgili birimlere bildirim). Analitik modüller enerji tüketimi ve trafik akışı gibi alanlara özeldir. Sonuçlar teknik bilgisi olmayan kullanıcıların da anlayacağı grafik ve panolarla sunulur. Grup toplumsal etki olarak daha temiz bir çevre ve daha az trafik, ekonomik etki olarak yakıt, enerji ve su israfının azalmasını (ör. şebekedeki su sızıntısının uzaktan tespiti) öne çıkarır.
- Matematik başarısı önerisi bu ders için en tipik araştırma tasarımıdır: araştırma sorusu ve hipotezler, bağımlı ve bağımsız değişkenler, örneklem ve örnekleme yöntemi, nicel ve nitel veri toplama araçları ve istatistiksel analiz yöntemleri açıkça ayrılmıştır. Anket formu katılımcılarla denenerek geçerlik ve güvenirliği sınanır; analiz için yazılımlar önceden seçilir. Grup, analiz yönteminin veri kümesine uymaması riskine karşı iki üç alternatif yöntemin hazır tutulmasını önerir. Yaygın etki bölümünde makale ya da bildirinin proje sonuçlarının derlenmesinden 6-12 ay sonra, eğitim materyallerinin proje bitiminden 12-18 ay sonra çıkması öngörülür (ekrandan, 01:10:00); sonuçların yalnız akademide kalmayıp okullarda sunumlarla paylaşılması gerektiği vurgulanır. Grup ayrıca TIMSS ve PISA gibi uluslararası ölçme araştırmalarına değinir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
