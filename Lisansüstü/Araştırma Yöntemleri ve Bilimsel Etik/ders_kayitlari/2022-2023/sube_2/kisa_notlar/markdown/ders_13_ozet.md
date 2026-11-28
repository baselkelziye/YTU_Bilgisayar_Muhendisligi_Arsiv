# Ders 13 Çalışma Özeti

## Genel Konular

- Dersin yapısı: TÜBİTAK 1001 formatında proje önerisi sunumlarının devamı
  - Bu derste konu anlatımı yoktur; gruplar araştırma projesi önerilerini Zoom üzerinden ekran paylaşarak sunar, hoca her sunumdan sonra soru sorar ve geri bildirim verir.
  - Sunumlar 1001 formunun ana başlıklarını izler: özgün değer (problem, önem, literatür, amaç ve hedefler), yöntem, proje yönetimi (iş paketleri, zaman planı, risk yönetimi, araştırma olanakları) ve yaygın etki (öngörülen çıktılar ve etkiler).
  - Derste beş öneri sunulur: sinir ağlarıyla sera gazı salımının tahmini, deprem sonrası müdahale ekiplerinin yapay zekâ destekli ciddi oyunla eğitimi, kablosuz sensör ağlarında eliptik eğri kriptografisi, Türkçe yazım değerlendirme ve denetim aracı, siber tehdit algılama merkezi sistemi.
- Sinir ağlarıyla karbon ve sera gazı salımının tahmini
  - Amaç, Türkiye'nin önümüzdeki yıllardaki CO2 ve CO2 eşdeğeri sera gazı miktarını çok katmanlı bir sinir ağıyla tahmin etmek ve salımı en çok etkileyen faktörleri bulmaktır.
  - Gerekçe olarak az sayıda ülkeden oluşan bir grubun küresel nüfusun %49,2'sine, gayri safi yurtiçi hasılanın %64,2'sine, fosil yakıt tüketiminin %66,4'üne ve fosil CO2 salımının %67,8'ine sahip olduğu gösterilir (ekrandan, 00:10:00).
  - Literatürde üç çalışma özetlenir: beş ülke için 8 girdi, 5 gizli ve 1 çıkış nöronlu bir ağ (en etkili parametre ülkeye göre değişir); Çin için ekonomik gelişmişlik ve enerji tüketimine dayalı bir tahmin; Türkiye için ağırlıkları ve bias değerleri karıştırılmış kurbağa sıçrama (shuffled frog leaping) algoritmasıyla optimize edilen 8-12-1 yapılı ileri beslemeli bir ağ.
  - Yöntem slaytı (ekrandan, 00:15:00): son 30 yılın her çeyreği için World Bank'ten ekonomik büyüme, enerji tüketimi, Ar-Ge, doğrudan yabancı yatırım, ticarette açıklık, sanayileşme ve kentleşme; IMF'den finansal gelişim; TÜİK'ten motorlu taşıt sayısı ve CO2e verisi. Akış: veri seti, ön işleme, çok katmanlı sinir ağı (Python, TensorFlow), CO2e tahmini. Katman ve düğüm sayıları, aktivasyon fonksiyonları, dropout ve batch normalizasyon katmanları değiştirilerek denenecek; verinin %80'i eğitim, %20'si test, k katlı çapraz doğrulama.
  - İş paketleri: proje yönetimi (18 ay boyunca), sistem analizi, veri yönetimi, sistem tasarımı ve gerçekleme, testler ve iyileştirme. Risk tedbirleri: hiperparametrelerin farklı biçimlerde ayarlanması, birden çok veri setinde doğrulama, aşırı öğrenmeye karşı erken durdurma.
- Ciddi oyunla deprem sonrası müdahale ekiplerinin eğitimi
  - Problem: müdahale ekiplerinin eğitimi teorik ve pratik kısımdan oluşur; gerçeğe yakın deprem sonrası senaryoları fiziksel olarak kurmak pahalıdır ve her yıkılma senaryosu için ayrı ortam hazırlanamaz (ekrandan, 00:40:00).
  - Literatürde iki boyutlu ve deprem öncesi hazırlığa odaklanan oyunlar bulunduğu, deprem sonrası müdahaleye yönelik üç boyutlu bir ciddi oyunun bulunmadığı söylenir.
  - Ciddi oyun (serious game), eğlenceden çok eğitimi amaçlayan oyundur ve simülasyon kavramıyla kesişir. Yıllara göre yayımlanan ciddi oyun sayısı ve pazar payının değişimi grafikle gösterilir: eğitim payı %65,8'den %25,7'ye iner, reklamcılık %30,6'ya çıkar (ekrandan, 00:45:00).
  - Geliştirme süreci (ekrandan, 00:50:00): gereksinimler, dijital içerik tasarımı (işitsel tasarım OpenAL ve C++; görsel tasarım Blender, ZBrush, Photoshop), yazılım tasarımı (Unreal Engine, Python, C++) ve yapay zekâ algoritmaları, Unreal Engine'de oyun tasarımı.
  - Yapay zekâ olarak pekiştirmeli öğrenme seçilir, çünkü oyun "eylem - çevreden tepki - yeni eylem" döngüsüyle ilerler; derin öğrenme buna destek olarak kullanılır. Artçı sarsıntı, enkaz altından yardım çağrısı, kurtarılan kişinin bayılması gibi öngörülemeyen olaylar bu yolla üretilecektir.
  - Eğitim ve değerlendirme (ekrandan, 00:55:00 ve 01:00:00): teorik eğitim uzmanlardan, pratik eğitim oyunla; ardından anket ve rapor. Tatbikatta geleneksel yolla eğitilmiş grup ile oyunla eğitilmiş grup karşılaştırılır; değerlendirme istatistiksel analiz ve uzman görüşüyle yapılır.
- Kablosuz sensör ağlarında eliptik eğri kriptografisi (ECC)
  - Kablosuz sensör ağları, fiziksel ya da çevresel koşulları izleyen çok sayıda sensörden oluşur; kullanım alanları IoT, akıllı tarım, akıllı şehir, uzaktan hasta izleme, gözetim, heyelan ve gürültü tespitidir. Kablosuz ağ, kablolamayı önlediği, cihaz eklemeyi kolaylaştırdığı, maliyeti düşürdüğü ve merkezden izlenebildiği için tercih edilir (ekrandan, 01:10:00).
  - Zorluklar: kapsama alanı, enerji verimi, güvenlik (DoS, wormhole, sinkhole, ortadaki adam saldırıları), ölçeklenebilirlik, katmanlar arası optimizasyon.
  - Düşük hesaplama gücüne sahip düğümler için RSA maliyetlidir; ECC aynı güvenlik düzeyini çok daha kısa anahtarla sağlar. Artan işlem ve veri yükü nedeniyle hızlı kriptografiye ihtiyaç vardır (ekrandan, 01:15:00).
  - Eliptik eğri $y^2 = x^3 + ax + b$ biçimindedir ve $x$ eksenine göre simetriktir. Nokta toplama: iki noktadan geçen doğru eğriyi üçüncü bir noktada keser, bu noktanın $x$ eksenine göre simetriği toplamdır.
  - ECC'de Diffie-Hellman (ekrandan, 01:20:00): taraflar taban noktası $P$ olan bir eğride anlaşır; açık anahtarlar $Q_A = K_A P$, $Q_B = K_B P$; ortak gizli anahtar $R = K_A Q_B = K_B Q_A$. Eğri ve açık anahtarlar herkese açıktır, özel anahtarlar ve $R$ bilinmez.
  - Optimizasyon fikri: skaler çarpımdaki nokta toplama sayısı anahtardaki 1 bitlerinin sayısına (Hamming ağırlığı) bağlıdır. Örnekte $n = 1788 = (11011111100)_2$ sekiz tane 1 içerir; $C = 2^{11} - 1 - n = 259 = (100000011)_2$ ile $n = 2^{11} - 1 - C$ yazılınca beş terim kalır, toplama sayısı 8'den 5'e iner. Her nokta toplama 2 kare alma, 2 çarpma, 1 ters alma gerektirdiği için 6 kare alma, 6 çarpma ve 3 ters alma tasarruf edilir.
  - Plan 12 ay: literatür, laboratuvar kurulumu (LoRa ağ geçidi, RS485-LoRaWAN dönüştürücü, sıcaklık-nem sensörü; ekrandan, 01:25:00), ECC uygulaması, optimizasyon ve güvenlik kontrolleri, raporlama.
- Türkçe yazım değerlendirme ve denetim aracı
  - Web tabanlı bir editörde gerçek zamanlı yazım denetimi ve metnin okuyucuda bırakacağı etkinin yazara gösterilmesi amaçlanır.
  - Önerilen çözüm (ekrandan, 01:40:00): varlık ismi tanıma (NER), sözcük türü etiketleme (PoS), metin ton analizi, metin ve üslup sınıflandırma, yazım denetimi, metin tamamlama, metin skorlandırma.
  - Mimari (ekrandan, 01:45:00): giriş ve hesap sayfaları, Keycloak ile kimlik doğrulama, middleware, Elasticsearch'te dokümanlar, Docker içinde NLP servisleri, BERT tabanlı gömmelerin Redis üzerinde yayınla-abone ol yapısıyla paylaşılması, veri etiketleme arayüzü.
  - BERT'in bileşenleri işlevlere eşlenir: maskeli dil modeli bağlamsal yazım denetimi ve metin tamamlama için, sonraki cümle tahmini (ikili sınıflandırma) birbirinden bağımsız ardışık cümleleri bulup paragraf önermek için kullanılır.
  - Riskler olasılık, etki ve yanıt stratejisiyle verilir (ekrandan, 01:55:00): etiketli veri yetersizliği (elle etiketleme), model başarımının %95'in altında kalması, uygulamanın akıcı çalışmaması (GPU, ölçekleme), açık kaynak editörün yetersiz kalması.
- Siber tehdit algılama merkezi sistemi
  - Araştırma sorusu: çeşitli kaynaklardan veri toplayıp analiz eden bir sistemle siber tehditlere erken uyarı verilebilir mi?
  - Akış şeması (ekrandan, 02:10:00): veri seti oluşturma, ön işleme (normalizasyon, ölçekleme, boş ve anlamsız değerlerin kaldırılması), veri bölme (%70 eğitim, %30 test), SVM ile eğitim, başarı ölçme.
  - Veri kaynağı olarak güvenlik duvarı, IPS ve IDS logları; ön işlemede tarih biçimlerinin standartlaştırılması ve gerekli alanların (NAT, port, politika eylemi) seçilmesi anlatılır.
  - Gösterilen örnek çıktı dosyası (ekrandan, 02:20:00) bağlantı kayıtlarından oluşur: süre, protokol tipi, servis, bayrak, kaynak ve hedef bayt sayıları ve "normal" ya da "snmpgetattack" etiketi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Literatür özeti ve özgün değer rapora yazılmalıdır
  - Literatür taraması yapılmış ama rapora konmamışsa hakem onu bilemez; hakemin kendi araştırmasını yapması beklenemez. Mevcut çalışmalar ile önerinin farkı açıkça yazılmalıdır.
  - Literatür bilgisi yöntem bölümünde değil literatür bölümünde verilir; yöntemde yalnız kendi yaklaşımınız anlatılır.
- Yöntem seçimi gerekçelendirilmeli ve alternatifler düşünülmelidir
  - Girdiler zaten sayısal özelliklerse yapay sinir ağı "özellik çıkarmak" için seçilemez; klasik yapay sinir ağı özellik çıkaran bir yapı değildir, özellik çıkarma evrişimli ağlara özgüdür.
  - Sayısal çıktı üreten bir problem regresyon problemidir; doğrusal olmayan regresyon, lojistik regresyon ya da lasso gibi yöntemler de denenmelidir. "SVM hızlıdır" demek yetmez; daha hızlı ya da daha başarılı yöntemler olabilir, SVM'in hangi türünün kullanılacağı da belirtilmelidir.
- Metrik problem türüne uygun olmalıdır
  - Precision, recall, accuracy ve F1 sınıflandırma metrikleridir; sayısal çıktı üreten bir tahminde RMSE ve MAE gibi hata ölçüleri kullanılır.
- "Geri yayılımlı sinir ağı" bir mimari değildir
  - Geri yayılım bir öğrenme algoritmasıdır, ağın mimarisi hakkında bilgi vermez; kastedilen genellikle ileri beslemeli bir ağdır. Bu kavram makalelerde de sık yanlış kullanılır.
- Veri kalitesi ile dengesiz veri ayrı risklerdir
  - Gürültülü, eksik, tekrarlı ya da aralık dışı değerler veri kalitesi sorunudur; çıktı değerlerinin bazı aralıklarda çok az örnek içermesi dengesiz veri sorunudur ve risk tablosunda ayrıca ele alınmalıdır.
- Girdi-çıktı ilişkisi ve veri seti açıkça tanımlanmalıdır
  - Girdi dosyasındaki ham alanlardan modele giren özelliklerin nasıl elde edildiği (özellik çıkarma adımı) gösterilmelidir; veri setinin kaynağı, büyüklüğü, çeşitliliği ve dili raporda belirtilmelidir.
- Eğitim-test bölünmesi ve çapraz doğrulama
  - Sonuç yetersiz diye bölünme oranını değiştirip yeniden denemek, önceki eğitimi çöpe atmak demektir; asıl yöntem k katlı çapraz doğrulamadır.
- Kriptografik karşılaştırma güvenlik ölçütleriyle yapılmalıdır
  - ECC ile RSA karşılaştırılırken işlem karmaşıklığının nereden geldiği açıklanmalı; ayrıca karışıklık (confusion) ve yayılma (diffusion) özellikleri entropi, histogram gibi ölçütlerle incelenmelidir.
- Başarı ölçütü bilimsel olmalıdır
  - "Düzgün sonuç verirse" gibi ifadeler için bir metrik tanımlanmalı; ölçülemeyen görsel gerçekçilik için kullanıcı geri bildirimi gibi bir değerlendirme belirtilmelidir.
- Sunumda bütünlük (insicam)
  - Amaç, hedef ve öneri bölümleri mantıksal bir sırada olmalı; bu kısımlarda fazla ayrıntı verip projenin gerçeklenmesine dair ayrıntıyı eksik bırakmak sunumu zayıflatır.

## Kısa Tekrar Notları

- Literatür özeti olmadan özgün değer gösterilemez; rapora yazılmayan çalışma yok sayılır.
- Sayısal girdi ve sayısal çıktı: regresyon problemi; RMSE ve MAE gibi metrikler kullanılır.
- Yapay sinir ağı özellik çıkarmaz; evrişimli ağlar çıkarır.
- Geri yayılım öğrenme algoritmasıdır, mimari değildir.
- Veri kalitesi (gürültü, eksik, tekrarlı veri) ile dengesiz veri ayrı risklerdir.
- k katlı çapraz doğrulama, sabit bir eğitim-test oranından daha güvenilirdir.
- ECC Diffie-Hellman: $Q_A = K_A P$, $Q_B = K_B P$, $R = K_A Q_B = K_B Q_A$.
- Skaler çarpım maliyeti anahtarın Hamming ağırlığına bağlıdır; 1788 örneğinde toplama sayısı 8'den 5'e iner.
- Kriptografide güvenlik değerlendirmesi: karışıklık ve yayılma, entropi ve histogram analizleri.
- BERT: maskeli dil modeli ve sonraki cümle tahmini; Türkçe için önceden eğitilmiş sürümler ve RoBERTa, ALBERT gibi alternatifler vardır.

## Detaylı Açıklamalar

- Sera gazı tahmini önerisine geri bildirim
  - Hoca önce literatürdeki girdilerin sayısal olup olmadığını ve ağın çıktısının ne olduğunu sorar; çıktı doğrudan ton cinsinden salım miktarıdır. Ardından yapay sinir ağının neden seçildiğini sorgular. Öğrencilerin "özellikleri otomatik çıkarmak" ve "ağırlıklara bakarak hangi girdinin etkili olduğunu görmek" cevaplarına karşı, girdilerin zaten birer özellik olduğunu ve klasik yapay sinir ağının özellik çıkarmadığını hatırlatır.
  - Tek gizli katmanlı, 12 nöronlu bir ağı, girdilerin ağırlıklarla çarpılıp 12 nörona, oradan tek çıktıya bağlandığı bir yapı olarak tarif eder; bu bir regresyon problemidir, kategorik bir çıktı (az karbonlu, çok karbonlu gibi) üretilmez. Bu nedenle doğrusal olmayan regresyon, lojistik regresyon ve lasso gibi alternatiflerin de denenmesi gerektiğini, tek katmanlı ağların bir noktadan sonra problemi iyi çözemediğini söyler.
  - Bir makalede geçen "BP sinir ağı" ifadesinin yanlış olduğunu açıklar: geri yayılım (backpropagation) bir öğrenme algoritmasıdır; geri yayılımla eğitilen ağın mimarisi büyük olasılıkla ileri beslemelidir.
  - Risk analizinde dengesiz veri dağılımı eksik bulunur. Hocanın örneği: çıktı 1 ile 100 arasında bir milyon örnek, 300 ile 350 arasında yalnız 10-20 örnek içeriyorsa bu dengesiz veri problemidir. 0 ile 100 arasında olması gereken bir parametrenin 500 gelmesi ise veri kalitesi sorunudur.
- Ciddi oyun önerisine geri bildirim
  - Hoca "düzgün sonuç veren algoritmalar" ifadesi için bilimsel bir metrik sorar. Öğrenci, gerçekçilik için PSNR ya da SNR gibi standart bir ölçüt bulunmadığını, değerlendirmenin öznel olduğunu söyler; hoca bunun kullanıcı geri bildirimiyle yapılacağını kabul eder ve konuyu beğendiğini belirtir.
- ECC önerisine geri bildirim
  - Raporda ve sunumda literatür özeti yoktur; hoca "bu fikri daha önce kimse uygulamadı mı?" diye sorar ve mevcut çalışmalarla farkın yazılması gerektiğini vurgular.
  - ECC'nin RSA'ya üstünlüğünün yalnız anahtar uzunluğu (bellek) mı yoksa işlem karmaşıklığı mı olduğunu sorar; "iki algoritmada da asal sayılar ve çarpma var, fark nereden geliyor?" sorusuna net bir cevap alınamaz. Ayrıca bir şifreli metnin güvenli sayılması için temel iki kavramın, karışıklık ve yayılmanın, bu iki algoritma için karşılaştırılmasını ve entropi, histogram gibi analizlerin yapılmasını bekler. "Ders anlatmıyoruz, bu bir proje" diyerek yöntem ve özgün değer bölümlerinin ayrıntılı yazılması gerektiğini belirtir.
- Türkçe yazım aracı önerisine geri bildirim
  - Hoca kullanılacak veri setlerinin Türkçe olup olmadığını, raporda bilimsel kaynağının, kimin hazırladığının, büyüklüğünün ve çeşitliliğinin belirtilip belirtilmediğini sorar. BERT'in makalelerdeki yüksek başarımının Türkçe için geçerli olup olmadığını sorgular; grup Türkçe için önceden eğitilmiş bir sürümün ve NER, PoS gibi alt görevlerde test edilmiş çalışmaların bulunduğunu söyler. Hoca yetersiz kalırsa RoBERTa, ALBERT gibi alternatiflere bakılmasını önerir.
- Siber tehdit önerisine geri bildirim
  - Hoca örnek girdi ve çıktı dosyaları üzerinden girdi-çıktı ilişkisini sorgular: çıktı dosyasındaki ilk altı sütun girdiden nasıl elde ediliyor, model yalnız son sütunu (sınıf etiketini) mi üretiyor? Ham veriden ayırt edici özelliklerin çıkarılması (özellik çıkarma) adımının tanımlanmadığını, k-means'in özellik çıkarmadığını, yalnız grupladığını belirtir.
  - SVM seçiminin gerekçesini ve hangi SVM türünün kullanılacağını sorar; %70-%30 bölünmesini eleştirir ve k katlı çapraz doğrulamayı önerir. Son olarak amaç, hedef ve öneri slaytlarının sırasının ve bütünlüğünün zayıf olduğunu, projenin gerçeklenmesine dair ayrıntının yetersiz kaldığını söyler.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
