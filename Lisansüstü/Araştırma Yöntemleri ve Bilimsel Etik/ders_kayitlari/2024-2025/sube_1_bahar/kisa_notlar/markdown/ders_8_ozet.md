# Ders 8 Çalışma Özeti

## Genel Konular

- Ders biçimi: öğrenci proje önerisi sunumları ve hocanın geri bildirimi
  - Kayıt bir Zoom oturumudur. Öğrenci grupları TÜBİTAK 1001 biçiminde hazırladıkları araştırma projesi önerilerini ekran paylaşarak sunar (ekrandan, 00:10:00 ve 00:50:00). Birinci grup sınıftan, ikinci grup çevrim içi sunar.
  - İki öneri sunulur: "Sosyal Medyada İroni ve Alay Unsurlarının Otomatik Tespiti: İngilizce Tweet'ler Üzerine Bir Doğal Dil İşleme Yaklaşımı" ve "IoT Teknolojilerini Kullanan Afet Sonrası Yönetim Sistemi".
  - Her sunumun ardından hoca hem slayt tasarımı hem de proje önerisi yazımı hakkında geri bildirim verir. Dersin asıl öğretici kısmı bu geri bildirimlerdir.
- Birinci öneri: İngilizce tweet'lerde ironi tespiti
  - Problem: ironi çoğunlukla söylenenin tersini ima eder; sosyal medya dilinde bağlamsal derinlik taşıdığı için klasik metin madenciliği yöntemleri yetersiz kalabilir (ekrandan, 00:20:00). Örnek olarak, ilk okumada ironi olduğu anlaşılmayan bir komedyen esprisi verilir.
  - Literatür (ekrandan, 00:15:00): ironi türleri (verbal irony, situational irony, sarcasm; sarkazmın daha agresif bir ton taşıdığı ve farklı tespit yöntemleri gerektirdiği), BERT, RoBERTa, GPT gibi bağlamsal dil modelleriyle performans artışı, metin, emoji ve görselin birlikte işlendiği çoklu modalite yaklaşımları.
  - Veri seti: SemEval-2018 Task 3A; dengeli, dil bilimciler tarafından elle etiketlenmiş bir tweet veri seti. Sütunlar: indeks, etiket (ironik = 1, değil = 0), tweet metni; eğitim ve test bölmesi kullanılır.
  - Ön işleme: küçük harfe dönüştürme, yalnız anlamsız noktalama ve özel karakterlerin temizlenmesi (ironiye işaret eden emoji ve büyük harfli vurgular korunur), durak kelimeler (stop words) önce çıkarılıp başarıyı artırdığı için geri eklenir, tokenizasyon ve kelimeleri köküne indirme.
  - Özellik çıkarımı: TF-IDF; küçük veri setlerinde başarılı, Naive Bayes, lojistik regresyon, random forest gibi klasik sınıflandırıcılarla uyumlu ve uygulaması kolay. Word2Vec ve RoBERTa daha iyi bağlam yakalar ama maliyeti yüksektir.
  - Özellik seçimi sorunu (ekrandan, 00:45:00): 20.000'den fazla özellik aşırı öğrenmeye (overfitting) yol açar; çözüm iki aşamalıdır: filtreleme + Harmony Search ile özellik seçimi.
  - Harmony Search parametreleri (ekrandan, 00:25:00): HMS = 50, HMCR = 0,7, PAR = 0,3, 10.000 iterasyon, amaç fonksiyonu 5 katlı çapraz doğrulama ile F1 skoru.
  - Sınıflandırıcılar: Naive Bayes, Random Forest, destek vektör makineleri. Grubun sözlü aktarımına göre en iyi doğruluğu ortalama %66,49 ile Random Forest verir. KNN düşük doğruluk, CNN ise çok veri ve uzun eğitim süresi gerektirdiği için seçilmez.
  - İyileştirme önerileri: özellik mühendisliği, veri setini genişletme, başka meta-sezgisel algoritmalar, birden fazla sınıflandırıcıyı birleştiren topluluk (ensemble) modeller.
  - Proje yönetimi: 36 aylık iş-zaman çizelgesinde 8 iş paketi, her birinin proje başarısındaki önemi %12,5 (ekrandan, 00:30:00). Her iş paketi için hedef, başarı ölçütü, ara çıktılar, riskler ve B planı tablosu verilir (ekrandan, 00:35:00).
- İkinci öneri: IoT tabanlı afet sonrası yönetim sistemi
  - Araştırma sorusu: IoT teknolojileri kullanılarak afet sonrası yönetim süreçlerinin verimliliği nasıl artırılabilir? Bina hasarı ve insan yoğunluğu gibi bilgilerle kurtarma ekiplerinin öncelik belirlemesine yardım eden bir sistem hedeflenir.
  - IoT tanımı (ekrandan, 00:50:00): fiziksel nesnelerin sensör, yazılım ve ağ bağlantılarıyla birbirleriyle ya da merkezi sistemlerle veri alışverişi yaptığı ekosistem. Temel özellikler: sensörlerle veri toplama, bağlantı (Wi-Fi, Bluetooth, GSM), veri işleme ve analiz, otonom karar alma.
  - Bulanık mantık tabanlı karar destek sistemi: kesin olmayan, belirsiz verilerle karar almayı simüle eden yöntem; bina hasarı yüksek ve insan yoğunluğu fazla bölgeye yüksek öncelikli alarm üretir.
  - Proje planlaması (ekrandan, 00:55:00): hazırlık (ihtiyaç analizi, kapsam, MVP), teknik tasarım (donanım ve yazılım mimarisi), çevik geliştirme (iki haftalık sprint'ler), test ve doğrulama (birim, entegrasyon, saha, kullanıcı kabul testleri), dağıtım ve yaygınlaştırma.
  - Pilot saha çalışması (ekrandan, 01:00:00): 5 stratejik bina, 7 baz istasyonu, 50 Wi-Fi erişim noktası, 10 IoT sensörü (Arduino Mega + ADXL345 / BMP180); normalde 24 saatte bir, anormal durumda anında veri iletimi; 5,5 şiddetinde deprem senaryosu; metrikler: veri doğruluğu ≥ %90, tepki süresi < 10 s, 72 saat kesintisiz çalışma.
  - Yöntem (ekrandan, 01:05:00): karma araştırma tasarımı (nicel sensör verisi + nitel uzman görüşmeleri), veri toplama, veri analizi (Kalman filtresi, mekânsal interpolasyon), istatistiksel analiz (tanımlayıcı ve çıkarımsal: Pearson korelasyonu, ANOVA, regresyon), makine öğrenmesi (CNN ile hasar sınıflandırma, PCA ile boyut azaltma), çok kriterli karar analizi, geçerlilik ve güvenilirlik (10 katlı çapraz doğrulama, 3 farklı lokasyonda dış geçerlilik).
  - Risk yönetimi (ekrandan, 01:10:00): 12 riskli bir tablo; her riske karşı B planı (ör. veri akışı kesilmesine çoklu iletişim kanalı, veri sızıntısına AES-256 ve çok faktörlü kimlik doğrulama).

## Hocanın Özellikle Vurguladığı Kısımlar

- Proje önerisi bitmiş bir çalışma gibi anlatılmaz
  - Öneride "yaptık, uyguladık" değil "yapacağız, uygulamayı planlıyoruz" denir. Sonuç beklenmez.
  - Öneride literatürde neler yapıldığı, neyin eksik kaldığı, bu eksiğin nasıl tamamlanacağı, kullanılacak yöntem ve riskler yazılır.
  - Yöntem seçimi literatüre dayandırılır: "geçmişte benzer soruyu çözmek için bu yöntemler uygulanmış, biz de kendi araştırma sorumuzu bu yöntemle cevaplamayı planlıyoruz."
  - Küçük bir veride pilot çalışma yapılabilir; "pilot çalışmada bu yöntem iyi sonuç verdi, bu yüzden asıl çalışmada kullanmayı planlıyoruz" denebilir.
- Sayısal hedefler ve eşikler gerekçelendirilir
  - "Tepki süresi 10 saniyenin altında" gibi bir eşik için "neden bu değer, kim belirlemiş?" sorusunun cevabı verilmelidir; değer araştırmadan geliyorsa literatüre atıf yapılır.
- Slayt tasarımı
  - Slaytta çok fazla metin olmaz; ana noktalar madde olarak yazılır, yanında şekil olabilir.
  - Yazı tipi okunur büyüklükte olur, ne çok küçük ne çok büyük.
  - Diyagram ve şemalar açık olmalı; bakan kişi adımları diyagramdan anlayabilmelidir.
  - Sözde kod (pseudocode) konabilir; kodun kendisi değil, ne yapılacağını anlatan kısa bir gösterim. Bitirme projesi gibi uygulanmış çalışmaların sunumunda özellikle yararlıdır.
  - Üretken yapay zekâyla hazırlanan içerik sadeleştirilmeli; slayta konan her şey anlaşılarak konmalıdır.
- Sunuş tekniği
  - Slayt okunmaz, anlatılır. Ne çok yavaş ne çok hızlı, ne çok yüksek ne çok kısık sesle konuşulur.
  - Çevrim içi sunumda kamera açık olur.
  - Süre tutarak prova yapılır; konuşma hızı verilen süreye (ör. 20 dakika) göre ayarlanır.

## Kısa Tekrar Notları

- Proje önerisi = plan. Gelecek zaman kipi, literatüre dayalı gerekçe, eksiklik, yöntem, risk ve B planı.
- Her sayısal hedef ya da eşik için kaynak ya da gerekçe göster.
- Pilot çalışma küçük veride yapılabilir ve yöntem seçimini destekler.
- Slayt: az metin, ana noktalar, okunur font, açık diyagram, gerekirse sözde kod.
- Sunuş: okumadan anlat, orta hız ve ses, kamera açık, süre tutarak prova.
- İroni tespiti önerisi: SemEval-2018 Task 3A, TF-IDF, Harmony Search ile özellik seçimi (HMS 50, HMCR 0,7, PAR 0,3), Naive Bayes / Random Forest / SVM.
- Afet yönetimi önerisi: IoT sensörleri + GSM/Wi-Fi yoğunluk tahmini + bulanık mantık karar destek; YTÜ kampüsünde pilot saha çalışması; 12 maddelik risk tablosu.

## Detaylı Açıklamalar

- **Öneri ile rapor farkı.** Hocanın birinci gruba yönelttiği temel eleştiri anlatım kipidir. Grup, sınıflandırıcıları "çalıştırdık, Random Forest en iyi sonucu verdi, CNN ve KNN'i tercih etmedik" diye anlatmış, yani bitmiş bir çalışmayı raporluyormuş gibi sunmuştur. Hoca, proje önerisinde bir projenin önerildiğini, sonuç beklenmediğini hatırlatır. Doğru kurgu şudur: literatürde bu problem için hangi yöntemlerin kullanıldığı ve nerede yetersiz kaldığı gösterilir; bu eksikliği kapatmak için hangi yöntemin neden uygulanacağı anlatılır. Eğer küçük bir veri üzerinde ön deneme yapıldıysa bu "pilot çalışma" olarak sunulur ve asıl çalışmadaki yöntem seçiminin gerekçesi olarak kullanılır.
- **Eşiklerin gerekçesi.** İkinci grubun pilot saha çalışması slaytında veri doğruluğu ≥ %90, tepki süresi < 10 s ve 72 saat kesintisiz çalışma hedefleri vardır (ekrandan, 01:00:00). Hoca bu değerlerin nereden geldiğini sorar. Grup, 10 saniyenin afet yönetiminde kritik bir süre olduğunu ve değerin kendi araştırmalarından geldiğini söyler. Hoca bunun sunumda ve öneride söylenmesi, yani literatüre atıf yapılması gerektiğini belirtir. Gerekçesiz bir sayısal hedef, değerlendirici için keyfi görünür.
- **Harmony Search akışı (ekrandan, 00:25:00).** Slayttaki akış şemasına göre her yeni çözüm bileşeni şöyle üretilir: $\text{ran}() < HMCR$ ise harmoni belleğinden rastgele bir değer alınır (memory consideration); değilse arama aralığından rastgele bir değer üretilir (random selection). Bellekten alınan değer $\text{ran}() < PAR$ ise ±$\text{ran}()\cdot bw$ kadar kaydırılır (pitch adjustment). Grubun genel adımları: başlat → harmoni üret → iyileştir → değerlendir → güncelle → sonlandır. Özellik seçimi için amaç fonksiyonu 5 katlı çapraz doğrulamadaki F1 skorudur.
- **Afet yönetimi yönteminin bileşenleri.** Grup karma yöntem kullanır: sensörlerden gelen nicel veri ile uzmanların nitel değerlendirmesi birleştirilir. Kalman filtresi hatalı sensör verisini temizler, mekânsal interpolasyon ölçüm alınamayan yerler için tahmini değer üretir. Korelasyon sensör verisi ile hasar düzeyi arasındaki ilişkiyi, regresyon ise gelecekteki hasar tahminini verir. CNN hasarı hafif, orta, ağır diye sınıflandırır; PCA veri boyutunu küçültür. Sensör verisinin eksik ya da belirsiz olduğu durumlarda bulanık mantık tabanlı karar desteği kullanılır.
- **Slayt örnekleri.** Hoca, birinci grubun bazı slaytlarını iyi örnek olarak gösterir: ana noktaları belli, yazıları okunur, ne çok küçük ne çok büyük. İkinci grubun slaytları için ise metnin çok yoğun ve küçük olduğunu, içeriğin sadeleştirilebileceğini söyler. Diyagram kullanıldığında, bakan kişi adım adım ne yapıldığını diyagramdan anlayabilmelidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
