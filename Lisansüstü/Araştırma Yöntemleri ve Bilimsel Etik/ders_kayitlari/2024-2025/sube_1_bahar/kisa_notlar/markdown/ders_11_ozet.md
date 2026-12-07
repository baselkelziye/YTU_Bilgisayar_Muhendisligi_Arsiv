# Ders 11 Çalışma Özeti

## Genel Konular

- Ders biçimi: öğrenci proje önerisi sunumları ve hocanın geri bildirimi
  - Kayıt bir Zoom oturumudur. Öğrenci grupları TÜBİTAK 1001 biçiminde hazırladıkları araştırma projesi önerilerini ekran paylaşarak sunar; konuşan kişinin kamerası köşede görünür (ekrandan, 00:05:00 ve 00:40:00).
  - Beş öneri sunulur: akıllı sınıfta gerçek zamanlı dikkat ve duygu takibi; sığırlarda topallığın görüntü işleme ve yapay zekâ ile tespiti; müzik dinleme alışkanlıklarından duygu durumu tahmini; Türkçe sahte haber tespiti; market stok optimizasyonuyla gıda israfının azaltılması.
  - Hoca sunumların ardından sorular sorar; özellikle girdi-çıktı tanımı, başarı ölçümü ve slayt tasarımı üzerinde durur. Dersin öğretici kısmı bu sorular ve geri bildirimlerdir.
- Birinci öneri: akıllı sınıfta gerçek zamanlı öğrenci analizi
  - Amaç: öğretmene öğrencilerin dikkat ve duygu durumunu anlık gösteren bir sistem; yoklama ve öğretmenin kendi dersine dair geri bildirim de hedeflenir.
  - Proje özeti slaytı: literatürdeki eksiklikleri gideren, etik odaklı bir eğitim çözümü; görüntü işleme, yüz tanıma, dikkat takibi, gerçek zamanlı, eğitim teknolojileri (ekrandan, 00:05:00).
  - Özgün değer: yüz ifadesi, göz hareketi ve beden postürü gibi çoklu sinyallerin birlikte değerlendirilmesi; gerçek zamanlı çalışma; yüz tanıma verisinin yalnız yoklama için kullanılması, duygu sonuçlarının anonim ve toplu işlenmesi.
  - Yöntem slaytı dört adımlıdır: veri toplama, derin öğrenme, sistem entegrasyonu, pilot uygulama (ekrandan, 00:10:00). Veri, sınıfa yerleştirilen kameralardan toplanır ve öğrenci ile akademisyenlerin katılımıyla etiketlenir (gözetimli öğrenme); önceden eğitilmiş modeller transfer öğrenme ile ince ayarlanır (fine-tuning); sonuçlar bir gösterge panelinde sunulur.
  - Proje sonuçlarının yayılımı: prototip sistem, akademik makaleler, çalıştaylar, açık kaynak, eğitim kurumları ve akademik dünyayla paylaşım (ekrandan, 00:15:00).
- İkinci öneri: sığırlarda topallığın görüntü işleme ve yapay zekâ ile tespiti
  - Problem: topallık süt sığırlarında hayvan sağlığını ve verimi düşürür; grubun aktarımına göre geç fark edilirse süt verimi %15-20 düşebilir. Mevcut değerlendirme görsel ve özneldir.
  - Hedefler: tasarım ve sistem geliştirme tarafındaki hedefler ile performans değerlendirme ve doğrulama tarafındaki hedefler; amaçlar: veri kaynaklarının entegrasyonuyla geliştirilecek bir yapay zekâ sistemiyle erken teşhis, hayvancılıkta dijitalleşme yönünde ulusal bir model (ekrandan, 00:25:00).
  - Yöntem (ekrandan, 00:30:00): (1) veri toplama: saha gözlemleriyle görüntü ve sensör verisi, açık kaynaklı veri setleri (CowScreeningDB); (2) görüntü işleme: videonun karelere ayrılması, ineklerin YOLOv5 ile tespiti, OpenPifPaf ile poz/iskelet tahmini; (3) makine öğrenmesi: özellik çıkarımı, skorlama (locomotion score), CatBoost, model performansının değerlendirilmesi; (4) mobil/web arayüzü: riskli hayvan sayısı, gerçek zamanlı bildirim, hayvan bazlı rapor; (5) sistem geri bildirimiyle sürekli öğrenme.
  - Özellikler: yürüyüş örüntüsü, sırt eğimi, baş yüksekliği, adım uzunluğu ve simetrisi. Değerlendirme: duyarlılık, özgüllük ve veteriner skorlarıyla uyum için Cohen'in kappa katsayısı.
    <!-- BELİRSİZ: Altyazıda "Fons Kappa" geçiyor (00:31:50); bağlama göre Cohen'in kappa katsayısı kastediliyor. -->
  - Çıktılar: bilimsel/akademik, ekonomik/ticari/sosyal, araştırmacı yetiştirilmesi ve yeni projelere yönelik (ekrandan, 00:35:00).
- Üçüncü öneri: müzik dinleme alışkanlıklarından duygu durumu tahmini
  - Fikir: kullanıcıdan anket ya da geri bildirim almadan, Spotify API'den alınan mikro davranışlarla (şarkıyı atlama, tekrar dinleme, dinleme saati) duygu durumu tahmini.
  - Literatürdeki boşluk (ekrandan, 00:40:00): mevcut çalışmalar manuel etiketleme, kısa vadeli tahmin ya da içerik temelli (şarkı sözü) analize odaklanır; çoğu statik sınıflama yapar, zaman içindeki değişkenliği analiz etmez.
  - Doğal etiketleme (ekrandan, 00:45:00): duygu temalı çalma listeleri (ör. "Enerjik Sabahlar") ve BPM, enerji, valans gibi şarkı öznitelikleriyle otomatik etiketleme; eksik veriler normalize edilir ve ileri-geri doldurma ile tamamlanır; veriler zaman serisi biçimine dönüştürülür.
  - Modelleme: zaman serisi modelleri (LSTM, GRU, Transformer); değerlendirme ROC-AUC, F1, doğruluk ve çapraz doğrulama.
  - Proje yönetimi (ekrandan, 00:55:00): 36 ay, 8 iş paketi. Riskler (ekrandan, 01:00:00): API erişiminde kısıtlama, veri formatı; düşük model performansı, zayıf duygu temsili; çözüm: mock veri üretimi, veri artırma, alternatif etiketleme, hiperparametre optimizasyonu.
- Dördüncü öneri: Türkçe sahte haber tespiti
  - Amaç: Türkçe haberlerde sahte ve yanıltıcı haberlerin yayılmasını önlemek; %50 doğru ve %50 sahte haberden oluşan yaklaşık 5000 haberlik bir veri seti.
  - Modeller (ekrandan, 01:10:00): ConvBERT, BERTurk, mBERT ve DistilBERT ayrı ayrı eğitilip karşılaştırılacaktır.
  - Yöntem başlıkları (ekrandan, 01:15:00): araştırma tasarımı, veri toplama, etiketleme, ön işleme, modelleme, bağımlı ve bağımsız değişkenler, analiz yöntemleri, karşılaştırmalı değerlendirme, yöntem seçiminin gerekçesi ve literatür dayanağı, ön çalışmalar, akış şeması.
  - Ön işleme: tokenizasyon, küçük harfe çevirme, durak kelimelerin ve noktalama işaretlerinin atılması, lemmatizasyon. Bağımsız değişken haber metni, bağımlı değişken sahte/doğru etiketi.
  - Metrikler (ekrandan, 01:20:00): accuracy, precision, recall, F1; dengesiz veri kümelerinde başarımı daha adil değerlendirir (slaytta Sasaki, 2007'ye atıf). Modeller arası karşılaştırma eşleştirilmiş t testi ve Wilcoxon işaretli sıralar testiyle yapılacaktır.
    <!-- BELİRSİZ: Test adları altyazıda bozuk (01:20:03); bağlama göre eşleştirilmiş t testi ve Wilcoxon işaretli sıralar testi. -->
  - İş-zaman çizelgesi (ekrandan, 01:25:00): veri toplama ve etiketleme (1-3. ay), model eğitimi ve optimizasyon (4-7. ay), sistem entegrasyonu (8-9. ay), yaygınlaştırma (10-12. ay).
- Beşinci öneri: market stok optimizasyonuyla gıda israfının azaltılması
  - Araştırma sorusu: perakende satış noktalarında gıda israfı makine öğrenmesi ve veri analitiğiyle nasıl azaltılabilir?
  - Özgün değer: her satış noktası için birden fazla kriterin farklı algoritmalarla değerlendirildiği dinamik bir stok yönetimi.
  - Yöntemler (ekrandan, 01:35:00): bağımsız değişkenler satış verileri, fiyatlandırma, promosyonlar, son kullanma tarihleri, sezonluk değişimler; bağımlı değişkenler talep tahmini, stok seviyesi, gıda israfı oranı; istatistiksel yöntemler ARIMA, üstel düzleştirme (exponential smoothing) ve çapraz doğrulama.
  - İş paketi örneği (ekrandan, 01:40:00): talep tahmini modeli geliştirme; başarı ölçütü modelin gerçek satış verileriyle %90'ın üzerinde uyumlu olması ve gıda israfını %15 azaltması; riskler ve B planları.
  - Hedef kitle ve yayılım (ekrandan, 01:45:00): akademisyenler, politika yapıcılar, özel sektör, bireyler, sivil toplum kuruluşları.

## Hocanın Özellikle Vurguladığı Kısımlar

- Model önerisinde girdi, çıktı ve başarı ölçümü net olmalı
  - Hoca müzik önerisinde "girdi ne, çıktı ne, nasıl bir model?" ve "başarı nasıl ölçülecek, neyi ölçecek?" diye sorar.
  - F1, ROC-AUC, doğruluk gibi metrikler sınıflandırma metrikleridir. Bunları sıralamak yetmez: çıktının hangi kategoriler olacağı, neyin sınıflandırılacağı ve o sınıflandırmanın doğruluğunun bu metriklerle ölçüleceği açıkça söylenmelidir.
- Fikrin uygulanabilirliği ve somut işleyiş
  - Akıllı sınıf önerisinde hoca sistemin "yapılabilir" olup olmadığını ve adım adım ne yapacağını (yüz tanıma, ardından ne?) sorar.
- Slayt tasarımı
  - Slaytta büyük paragraflar olmamalı, yazı büyük puntolu olmalı; birkaç kelimelik 3-4 madde yeterlidir.
  - Ayrıntı slayta yazılmaz, konuşmacı tarafından anlatılır; şekiller dinleyiciye yardımcı olur.
- Sunuş
  - Hoca slaytı okumadan, düzgün anlatan grupları över; az metinli slaytı iyi örnek olarak gösterir.

## Kısa Tekrar Notları

- Bir model önerisinde girdi, çıktı, sınıflar ve başarı ölçütü tek cümleyle söylenebilmeli.
- Sınıflandırma metrikleri: accuracy, precision, recall, F1, ROC-AUC; dengesiz veride accuracy tek başına yanıltıcı olabilir.
- Slayt: az metin, büyük punto, kısa maddeler; ayrıntı sözlü anlatılır.
- Önerilerde ortak TÜBİTAK 1001 yapısı: problem, özgün değer, amaç ve hedefler, yöntem, iş paketleri ve iş-zaman çizelgesi, riskler ve B planı, yaygın etki, çıktılar.
- Sığır topallığı: YOLOv5 tespit, OpenPifPaf iskelet, CatBoost skor, Cohen kappa ile veteriner uyumu.
- Müzik ve duygu: Spotify API, çalma listesi temalı doğal etiketleme, LSTM/GRU/Transformer.
- Sahte haber: ConvBERT, BERTurk, mBERT, DistilBERT; t testi ve Wilcoxon testiyle karşılaştırma.
- Gıda israfı: ARIMA ve üstel düzleştirme ile talep tahmini, stok optimizasyonu, pilot uygulama.

## Detaylı Açıklamalar

- **Girdi-çıktı ve metrik ilişkisi.** Müzik önerisini sunan grup, performans değerlendirmesinde F1 skoru ve doğruluk kullanacaklarını söylemiştir. Hoca bunun neyin performansı olduğunu sorar ve şu açıklamayı bekler: model şu kategorileri üretecek (ör. üzgün, mutlu gibi duygu sınıfları), bu sınıflandırmanın doğruluğu şu metriklerle ölçülecek. Grup sonunda, üzgün ve mutlu olunan durumlarda dinlenen müziklerin belirlenip sınıflandırılacağını, o an dinlenen müziğin bu sınıflarla eşleştirileceğini ve doğruluğun bu şekilde ölçüleceğini söyler. Hoca cevabın geliştirilebileceğini belirtir. Buradan çıkan ilke, metrik adının değil, metrikle neyin ölçüldüğünün önerinin parçası olmasıdır.
- **Metriklerin seçimi.** Sahte haber grubu dört metriği kullanır ve sahte haberlerin az olduğu dengesiz veri kümelerinde bu metriklerin başarımı daha adil değerlendirdiğini slaytta bir kaynağa dayandırır (ekrandan, 01:20:00). Modelleri karşılaştırmak için hem ortalama farkına bakan eşleştirilmiş t testini hem de medyana dayalı Wilcoxon işaretli sıralar testini kullanacaklarını söylerler.
- **Topallık önerisinde iş akışı.** Videolar karelere ayrılır; her karede inek YOLOv5 ile bir sınırlayıcı kutu içinde bulunur; OpenPifPaf ile bacak eklemleri, kalça, diz, sırt gibi kilit noktalar çıkarılarak bir "çöp adam" iskelet elde edilir. Bu iskeletten adım uzunluğu, bacak kaldırma yüksekliği, sırt eğimi gibi nicel özellikler hesaplanır ve CatBoost ile her hayvan için topallık risk skoru üretilir. Veteriner gözlemleri hem doğrulama hem sürekli öğrenme için kullanılır.
- **Ders sonrası notlar.**
  - Sahte haber sunumunda transformer yapısı "encoder ve decoder" diye anlatılır. Seçilen BERT ailesi modelleri (ConvBERT, BERTurk, mBERT, DistilBERT) yalnız kodlayıcı (encoder) kullanan modellerdir; kod çözücü (decoder) içermezler.
  - Gıda israfı sunumunda ARIMA "geniş zaman aralığını kapsayan, sezonluk değişimleri öngörmeyen", üstel düzleştirme "daha güncel verileri kapsayan" yöntem olarak anlatılır. Daha doğru ifade: üstel düzleştirme yakın gözlemlere daha büyük ağırlık verir; mevsimsellik ise ARIMA'nın mevsimsel türü (SARIMA) ya da mevsimsel üstel düzleştirme (Holt-Winters) ile modellenir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
