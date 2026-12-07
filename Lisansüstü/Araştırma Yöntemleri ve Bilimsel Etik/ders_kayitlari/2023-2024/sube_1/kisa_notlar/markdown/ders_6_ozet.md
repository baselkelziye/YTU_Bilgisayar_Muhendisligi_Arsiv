# Ders 6 Çalışma Özeti

## Genel Konular

- Ders biçimi: araştırma projesi önerisi sunumları
  - Bu derste konu anlatımı yapılmaz. Gruplar, TÜBİTAK proje başvuru formu biçiminde hazırladıkları araştırma projesi önerilerini Zoom üzerinden ekran paylaşarak sunar.
  - Sunumlarda ortak başlıklar: projenin amacı ve özgün değeri, literatür taraması, yöntem, iş paketleri ve iş-zaman çizelgesi, risk yönetimi (B planı), araştırma olanakları, bütçe, projeden beklenen çıktılar, öngörülen etkiler (toplumsal/kültürel, ekonomik, ulusal güvenlik) ve yaygınlaştırma.
  - Bu derste yedi sunum yapılır; hoca sunumların sonunda yöntem, literatür ve slayt düzeni üzerine geri bildirim verir.
- Sunum 1: Yapay zekâ destekli görüntü işleme platformu
  - Amaç (ekrandan, 00:05:00): fabrika, havalimanı, hastane, AVM, otopark gibi yoğun alanlarda işletmelerin mevcut donanımına (CCTV, DVR) tam uyumlu, obje analizi (insan, araç) yapan, anlık görüntü işleme, uyarı ve yapay zekâ çözümleri sunan bir framework.
  - Amatör kullanıcılar sürükle-bırak mantığıyla kendi senaryolarını kurabilir; profesyoneller kendi modellerini optimize edip özel kod (SDK, Python, Java, C++) entegre edebilir. Çekirdek C++ ve Java üzerine kurulur.
  - Dört iş paketi, 18 ay: sistem analizi ve veri toplama (%20), dinamik çekirdek yazılım ve kullanıcı arayüzü (%30), yapay zekâ modelleri ve optimizasyon (%30), saha performans ve fonksiyon testleri (%20).
  - İkinci iş paketinin adımları (ekrandan, 00:10:00): dinamik çekirdek yazılımı, sürükle-bırak web uygulaması ve kullanıcı ekranı, uyarı ve alarm fonksiyonları, raporlama modülü, API entegrasyonu.
  - Riskler: düşük kaliteli CCTV görüntüsü (çözünürlük artırma yöntemleriyle tedbir), çok sayıda kamera nedeniyle aşırı yük (gerekirse görüntü kalitesini düşürme).
  - Bütçe yaklaşık 402 bin TL; 312 bin TL makine-teçhizat (NVIDIA Titan RTX/Tesla V100, Jetson Nano, Jetson Xavier NX, Intel Neural Compute Stick 2, Edge TPU Dev Board; ekrandan, 00:15:00), kalanı hizmet alımı (akademik danışmanlık, mali müşavir).
- Sunum 2: Finansal işlemlerde akıllı dolandırıcılık tespit sistemi
  - Kural motoru ve davranış motorundan oluşan, gerçek zamanlı, dağıtık veritabanı temelli, öğrenebilen bir sistem.
  - Amaç ve hedefler (ekrandan, 00:20:00): dolandırıcılığın tespiti ve önlenmesi, kullanıcı alışkanlıklarının öğrenilmesi, yüksek doğruluk, hatalı alarmların en aza indirilmesi, kurumların kendi kurallarını tanımlayabilmesi, değişikliklerin etkisinin önceden görülmesi, istatistiksel raporlama.
  - Literatür: DBSCAN kümeleme (1996), graf tabanlı bir kümeleme algoritması, işlem saatleri için von Mises (dairesel) dağılımı, sosyal ağ teorisi, genetik algoritma + karar ağacı/rastgele orman ile öznitelik seçimi, KNN, LDA ve lojistik regresyon.
  - Kural motoru senaryosu (ekrandan, 00:25:00): günlük toplam tutar, günlük en yüksek tutar, günlük işlem sayısı ve aynı hedef hesaba günlük transfer sayısı için eşikler; eşik aşılırsa vaka (case) açılır. Kural, geçmiş işlemler üzerinde simüle edilebilir.
  - Örnek veri seti (ekrandan, 00:30:00): işlem tarihi, müşteri ID, işlem miktarı, işlem türü ve 0/1 dolandırıcılık etiketi; 8.000.000 TL'lik kredi kartı işlemi 1 olarak etiketlenir.
  - Model süreci: ön işleme (kategorik değerleri sayıya çevirme), eğitim/test ayrımı, birden çok algoritmanın eğitilmesi, en iyi modelin seçilmesi, önce sentetik sonra gerçek veriyle test. Banka sorgusuna en fazla 500 ms içinde cevap hedeflenir.
- Sunum 3: IoT cihazları için güvenlik test sistemi
  - Gerekçe (ekrandan, 00:40:00): IoT cihaz sayısının 2030'a kadar 29 milyarı aşması beklenir; iletişim arayüzleri ve saldırı noktaları artar; DDoS, trafiği kamufle etme, web kameralarıyla gözetleme, dark web pazarı, varsayılan şifreler; 2023 SonicWall raporuna göre IoT saldırıları yılın ilk yarısında %37 artmıştır.
  - Yöntem: IoT cihazları ayrı, izole bir ağ segmentinde tutulur (yatay hareketi önlemek için). Yazılım (ekrandan, 00:45:00) varsayılan şifreleri değiştirip şifre yöneticisinde tutar, sensörlerle (ısı, ışık, gaz) anomali arar, ağın normal akışını derin öğrenmeyle öğrenir, anomali görünce alarm üretir ve zafiyetli cihazı durdurur.
  - Sekiz maddelik iş planında en önemli adım tespit mekanizmalarının geliştirilmesidir; saldırgan bakış açısıyla tehdit ortamı analizi yapılır; CNN, LSTM, GAN ve genetik algoritma kullanılması düşünülür.
- Sunum 4: Termal görüntüleme ile meyve-sebze çürümesinin erken tespiti
  - Gözle inceleme ve koklama öznel ve hataya açıktır, laboratuvar analizi pahalıdır. Çürüyen bölge farklı sıcaklık gösterdiği için termal kamerayla gözle görülmeden tespit hedeflenir; doğruluk hedefi %90.
  - Mimari (ekrandan, 01:10:00): termal kamera → Raspberry Pi 4 → bilgisayar/sunucu; ön işleme, model, uyarı sistemi.
  - Literatür: AlexNet, LeNet-5, VGG16/19, MobileNet, Xception karşılaştırmaları; MobileNetV2 ile max ve average pooling karşılaştırması (ekrandan, 01:15:00). Grup MobileNetV2 + max pooling ve daha çok meyve-sebze türü kullanmayı planlar.
- Sunum 5: Zihinsel gelişim bozuklukları için soru-cevap botu
  - Okul öncesi çağda erken teşhis ve müdahaleyi özendirmek; 36 ay, 5 iş paketi.
  - Veri: yaş, cinsiyet, aile öyküsü, sosyoekonomik durum, motor ve dil becerileri, öğrenme güçlüğü, duygusal durum, sağlık geçmişi.
  - Yöntem: ön işleme (temizleme, eksik değer, kategorik → sayısal, öznitelik seçimi), RBF çekirdekli SVM, %80/%20 ayrım, F1 skoru ile değerlendirme; NLP adımları: cümle bölümlendirme, tokenizasyon, kök bulma, lemmatizasyon, durak kelimeler, bağımlılık ayrıştırma, POS etiketleme, öznitelik çıkarma.
- Sunum 6: Olası İstanbul depreminde afet koordinasyonu
  - Kandilli, IRIS, Kaggle ve İBB verileriyle veritabanı; lojistik regresyonla İstanbul'da yüksek riskli bölgelerin sınıflandırılması; çıktıların kurumlarla paylaşılması ve koordinasyon planı (ekrandan, 01:55:00).
  - 18 ay, 7 iş paketi; en önemli üç paket: veritabanı (3 ay), lojistik regresyon modeli (2 ay), koordinasyon planı (2 ay).
- Sunum 7: WFAS veri seti ve CLIP modeliyle yüz sahteciliği tespiti
  - Yüz tanıma sistemleri 2B baskılar, 3B maskeler, ekranlar ve heykellerle aldatılabilir.
  - WFAS (Wild Face Anti-Spoofing) veri seti: 2023, 17 saldırı türü, yaklaşık 321 bin sahte özne ile 853 bin görüntü ve 148 bin gerçek özne ile 529 bin görüntü.
  - CLIP (Contrastive Language-Image Pre-training, OpenAI): metin ve görüntü kodlayıcılarını birlikte eğiten, sıfır atış (zero-shot) tahmin yapabilen çok kipli model.
  - 9 iş paketi, 36 ay; GPU için saatlik kiralanan bulut sunucu (ekrandan, 02:20:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Slaytlarda metin az olmalı
  - Slayta uzun paragraf yazılmaz; önemli noktalar madde olarak yazılır, ayrıntıyı sunan kişi sözlü anlatır.
- Kısaltma ve terim çevirileri doğru olmalı
  - Hoca bir sunumdaki LDA çevirisini eleştirir: konu modellemesinde kullanılan Latent Dirichlet Allocation'da "latent" gizli anlamına gelir ve bu modeller F1 gibi sınıflandırma metrikleriyle değil, perplexity gibi kendine özgü metriklerle değerlendirilir.
- Literatür taraması açıkça sunulmalı
  - Literatürün "yapılacak" denip geçilmesi yetmez; hangi çalışmaların incelendiği ve hangi yöntemlerin kullanıldığı gösterilmelidir.
- Yöntem somut olmalı
  - Genel NLP adımlarını tanımlamak yetmez; projede tam olarak hangi adımların uygulanacağı ve sistemin çıktısının ne olacağı açıkça söylenmelidir.
- İyi sunum örneği
  - Hoca, yöntemi, adımları ve literatürü net olan sunumları örnek gösterir.

## Kısa Tekrar Notları

- Proje önerisinin ana bölümleri: amaç, özgün değer, literatür, yöntem, iş paketleri ve zaman çizelgesi, risk ve B planı, araştırma olanakları, bütçe, çıktılar, etkiler, yaygınlaştırma.
- İş paketlerine projenin başarısındaki önem yüzdesi verilir; toplam %100 olmalıdır.
- Risk tablosunda her riske bir tedbir (B planı) yazılır.
- Etkiler toplumsal/kültürel, ekonomik ve ulusal güvenlik başlıklarında ve oluşma zamanıyla verilir; bazı gruplar etkileri 12. Kalkınma Planı hedefleriyle eşleştirir.
- DBSCAN yoğunluğa dayalı kümelemedir; von Mises dağılımı saat gibi döngüsel veriler için kullanılır.
- SVM'de çekirdek seçimi (doğrusal, polinom, RBF) ve C ile gamma hiperparametreleri başarıyı belirler.
- CLIP, metin ve görüntüyü aynı uzayda eşleyen çok kipli bir modeldir; sıfır atış sınıflandırma yapabilir.
- Slaytlar kısa, yöntem somut, literatür açık olmalıdır.

## Detaylı Açıklamalar

- Bu ders, dönem boyunca hazırlanan araştırma projesi önerilerinin sunulduğu oturumlardan biridir. Her grup önerisini TÜBİTAK başvuru formunun bölümlerine göre düzenler. Bu yüzden sunumlar, proje önerisi yazımının pratik bir tekrarıdır: amaç ve özgün değer neden önemli, literatürde ne yapılmış, önerilen yöntem bunun üzerine ne ekliyor, iş nasıl paketlere bölünüyor, neyin ters gidebileceği ve bunun B planı ne, hangi kaynaklarla yapılacak ve sonunda ne elde edilecek.
- İş paketlerinde her paketin projenin başarısındaki önemi yüzde olarak verilir. Görüntü işleme platformu grubunda sistem analizi ve saha testleri %20'şer, çekirdek yazılım ve yapay zekâ modelleri %30'ar ağırlık alır; toplam %100'dür. Yüz sahteciliği grubunda dokuz paketin yedisi %10, ikisi %15'tir (toplam %100). İş-zaman çizelgesi ay sütunlarıyla gösterilir ve her pakette kimlerin görev alacağı yazılır.
- Dolandırıcılık tespit sunumu, bir kural motorunun nasıl tasarlanabileceğini somut bir senaryoyla gösterir. İnternetten para transferi olayı önce doğrulanır, kural defterinden kontrol değişkenleri yüklenir, olay kaydedilir, müşterinin o günkü transfer istatistikleri hesaplanır ve sırayla günlük toplam tutar, günlük en yüksek tutar, günlük işlem sayısı ve aynı hedef hesaba yapılan transfer sayısı kontrol edilir. Eşiklerden biri aşılırsa vaka açılır. Kurumlar bu eşikleri çalışma anında değiştirebilir ve yeni kuralı geçmiş veri üzerinde çalıştırıp kaç şüpheli işlemi yakalayacağını önceden görebilir.
- Meyve çürümesi sunumunda literatürdeki bir çalışmanın tablosu (ekrandan, 01:15:00) gösterilir: 13 epokta max pooling %94,97, average pooling %93,72, MobileNetV2 %99,61 doğrulama doğruluğu verir. Grup, hafif mimarisi ve düşük donanım gereksinimi nedeniyle MobileNetV2'yi seçer ve termal görüntüde en sıcak (en yoğun) bölge önemli olduğu için max pooling kullanmayı önerir.
- SVM kullanan chatbot sunumunda doğrusal olarak ayrılamayan veri için çekirdek fonksiyonu seçilir. RBF en esnek seçenek olarak sunulur, polinom çekirdeğin öznitelik sayısı arttıkça performansının düştüğü söylenir. Hiperparametre slaytında (ekrandan, 01:30:00) C parametresinin sınıflandırma hatasına verilen cezayı kontrol ettiği yazılıdır.
  - Ders sonrası not: Slaytta "daha yüksek C değerleri aşırı öğrenmeyi önler" yazar; doğrusu tersidir. Yüksek C, eğitim hatalarına daha çok ceza verir, düzenlileştirmeyi azaltır ve aşırı öğrenme riskini büyük olasılıkla artırır. Gamma da özniteliklerin önemini değil, RBF çekirdeğinde tek bir eğitim örneğinin etki alanının genişliğini belirler.
- Hocanın LDA yorumu, kısaltmaların bağlama göre farklı yöntemleri gösterebileceğini hatırlatır.
  - Ders sonrası not: Hoca LDA'yı konu modellemesindeki Latent Dirichlet Allocation olarak yorumlar. Grubun LDA'yı KNN ve lojistik regresyonla birlikte sınıflandırma için saydığı göz önüne alınırsa, kastedilen büyük olasılıkla Linear Discriminant Analysis'tir. Proje metninde kısaltmanın açılımı yazılmalıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
