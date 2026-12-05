# Ders 13 Çalışma Özeti

## Genel Konular

- Dersin yapısı
  - Ders, öğrenci gruplarının TÜBİTAK proje önerisi biçiminde hazırladıkları araştırma projelerini sunduğu çevrim içi (Zoom) bir oturumdur. Üç grup sunum yaptı; oturumu yürüten hoca ilk iki sunumun sonunda kısa sorular sordu.
  - Sunumlar proje önerisinin standart bölümlerini izledi: özet ve problem, özgün değer, amaç ve hedefler, yöntem, iş paketleri ve iş-zaman çizelgesi, risk yönetimi, araştırma olanakları ve yaygın etki.
- Birinci proje: yapay zekâ ve çoklu sensörle atık ayrıştırma ve geri dönüşüm süreçlerinin iyileştirilmesi
  - Problem: Atık ayrıştırma büyük ölçüde el emeğiyle yapılıyor; bu hem verimi hem sınıflandırma doğruluğunu sınırlıyor, çalışanları toksik gaz ve kimyasallara maruz bırakıyor. Grup, Türkiye'de geri kazanım oranının yaklaşık %30, AB ortalamasının yaklaşık %59 olduğunu ve Türkiye'de atığın yaklaşık %67'sinin depolama (gömme) yoluyla bertaraf edildiğini aktardı.
  - Özgün değer (ekrandan, 00:15:00): entegrasyon (farklı teknolojilerin uyum içinde çalışması), yenilikçi algılama sistemleri (gelişmiş sensör ve görüntü işleme ile hızlı ve doğru sınıflandırma), süreç iyileştirme (manuel yöntemlere göre daha verimli ve sürdürülebilir). Kamera yanında kızılötesi, optik ve manyetik sensörlerin birlikte kullanılması ve modüler, ölçeklenebilir tesis tasarımı öne çıkarıldı.
  - Görüntü işleme ve makine öğrenmesi (ekrandan, 00:20:00): kütüphaneler TensorFlow ve PyTorch; model mimarileri EfficientNet (öncelikli), MobileNetV2, ResNet, VGG; ImageNet üzerinde ön eğitim ve atık veri setleriyle transfer öğrenme. Süreç beş aşamalı ve geri beslemeli bir döngüdür: veri seti toplama, veri seti işleme, model oluşturma, model değerlendirme, sonuçlar.
  - İstatistiksel ve analitik yöntemler (ekrandan, 00:25:00): sensör verilerini yorumlamak ve süreci optimize etmek için regresyon, faktör ve varyans analizi; farklı modellerin çıktıları topluluk (ensemble) yöntemiyle birleştirilecek.
  - Tesiste kullanılacak makineler (ekrandan, 00:25:00): poşet açma makinesi, trommel elek, Eddy akım ayrıştırıcısı, balistik ayrıştırıcı, optik ayrıştırıcı, presleme makinesi.
  - Proje yönetimi (ekrandan, 00:30:00): 24 ay, 8 iş paketi (proje yönetimi; görüntü işleme ile algılama; elektrik, sensör ve otomasyon; yazılım-donanım entegrasyonu; fabrika düzeni; verimlilik analizi; izleme arayüzü; enerji verimliliği) ve 6 risk.
  - Yaygın etki (ekrandan, 00:35:00 ve 00:40:00): 2 makale ve 1 bildiri hedefi; ekonomik, sosyal ve araştırmacı yetiştirme etkileri; çıktıların toplantı, konferans, yayın, araştırma raporu ve web/sosyal medya ile paylaşılması.
- İkinci proje: yapay zekâ ve büyük veri destekli gerçek zamanlı iş güvenliği izleme sistemi
  - Amaç (ekrandan, 00:45:00): iş yerlerinde iş güvenliği ihlallerini, koruyucu ekipman eksikliklerini ve ekipman arızalarını kamera ve sensör verilerinden gerçek zamanlı tespit etmek; YOLOv5 ve YOLOv8 ile nesne algılama, Transformer tabanlı mimariyle zaman serisi verilerinde örüntü (anomali) analizi, Apache Kafka ile veri akışı, dashboard ile görselleştirme.
  - Veri yönetimi (ekrandan, 00:50:00): Kafka ve Zookeeper tabanlı ölçeklenebilir sistem, topic ve partition mekanizmaları (yayınla-abone ol modeli); kendi kurulan sunucular (bulut yerine), sanallaştırma için Proxmox VE, RAID-10 yapılandırmalı 7.68 TB SSD tabanlı depolama.
  - Model eğitimi: etiketsiz ilk veri zero-shot detection ile etiketlenecek, model active learning ile sürekli iyileştirilecek; başarım precision, recall ve F1 skoru ile ölçülecek.
  - Erken uyarı ve güvenlik: ihlalde SMS, e-posta ve dashboard bildirimi; fiziksel güvenlik (biyometrik erişim, 24 saat gözetim) ve siber güvenlik (SSL/TLS, güvenlik duvarı, IDS/IPS).
  - İş-zaman çizelgesi (ekrandan, 00:55:00): 5 iş paketi, 36 aylık çizelge, her iş paketi 14 ay; projenin başarısındaki önem yüzdeleri 30, 10, 30, 10, 20 (toplam 100).
- Üçüncü proje: görüntü işleme ve derin öğrenmeyle öğrenci dikkat ve duygu durumu takibi
  - Amaç: derste öğrencilerin dikkatinin hangi bölümlerde dağıldığını tespit etmek, öğretmenin anlatım tekniğini iyileştirmesine yardımcı olmak, sınıftaki dikkat dağıtıcı unsurları belirlemek.
  - Yöntem (ekrandan, 01:05:00): görüntü toplama modülü, veri seti oluşturma, duygu tespit sistemi (yüz bulma ve yüz ifadesiyle eğitilmiş model), bakış takibi sistemi (yüz özelliklerinden regresyon modeliyle bakış yönü), ikisinin çıktısından dikkatsizlik tahmini; testler önce dersten bağımsız görüntülerle, sonra gerçek ders kayıtları ve canlı görüntüyle.

## Hocanın Özellikle Vurguladığı Kısımlar

- Hedef başarım değerinin gerekçesi
  - Birinci gruba %95 doğruluk hedefini nasıl belirledikleri ve bunun proje metninde yer alıp almadığı soruldu. Grup, açık kaynak çalışmalarda ulaşılan en yüksek değerlerden biri olduğu için bu eşiği seçtiklerini ve proje belgesinde ayrıntısıyla verdiklerini söyledi.
- Bilimsel yayın planı
  - İkinci gruba bilimsel makale planlarının olup olmadığı soruldu. Grup, literatürde büyük veri kullanmayan ya da yalnız tek sektöre yönelik çalışmalar gördüklerini, kendi katkılarını büyük veri, zero-shot ve active learning birleşimi ile siber güvenlik ve altyapı tarafındaki eksiklik üzerine kurduklarını anlattı. Grup yayın planının raporda yer aldığını, sunuma eklenmediğini belirtti.

## Kısa Tekrar Notları

- Proje önerisi bölümleri: özet, problem, özgün değer, amaç-hedef, yöntem, iş paketleri, iş-zaman çizelgesi, risk yönetimi, araştırma olanakları, yaygın etki.
- Özgün değer, mevcut çözümlerle karşılaştırılarak (sensör kullanımı, algoritma, uyarlanabilirlik, maliyet) gösterilir.
- Yöntem bölümünde araçlar (kütüphane, model mimarisi), veri kaynağı ve değerlendirme ölçütü açıkça yazılır.
- Transfer öğrenme: geniş bir veri setinde (ImageNet) ön eğitim, sonra alana özgü veriyle ince ayar.
- Topluluk (ensemble) yöntemi farklı modellerin çıktılarını birleştirerek doğruluğu artırır.
- Zero-shot detection ilk etiketlemeyi, active learning sürekli iyileştirmeyi sağlar.
- Kafka yayınla-abone ol modeliyle çalışır: veri topic'lere yazılır, aboneler ilgili topic'i izler.
- IDS saldırıyı tespit edip uyarır, IPS ayrıca trafiği durdurarak önlem alır.
- Risk tablosunda her risk için B planı yazılır (ör. yetersiz model başarımında farklı model ya da parametre, sensör uyumsuzluğunda yedek sensör, veri kaybına karşı düzenli yedekleme).
- Yaygın etki: yayın/bildiri hedefleri, ekonomik ve toplumsal etkiler, çıktıların kime ve ne zaman paylaşılacağı.

## Detaylı Açıklamalar

- Birinci projede problem, sayısal göstergelerle ortaya konuyor: el ile ayrıştırmada tek tür atıkta yaklaşık %90 başarı, yapay zekâ destekli karma atık ayrıştırmada %95-99'a varan oranlar ve otomatik sistemlerde bile insan müdahalesi gereksinimi anlatıldı. Grup, kamerayla ayırt edilemeyen durumlar için ek sensörleri öne çıkardı: kızılötesi sensörle içinde sıvı (özellikle yanıcı sıvı) olan atıkların ayırt edilmesi, manyetik sensör ve Eddy akım ayrıştırıcısıyla farklı metal türlerinin ayrılması, balistik ayrıştırıcıyla farklı atalet ve dönme davranışı gösteren plastiklerin farklı hatlara yönlendirilmesi. Sensörler doğrudan "bu plastiktir" demediği için sensör verileri regresyon, faktör ve varyans analiziyle yorumlanacak; görüntü modeli ve sensör tabanlı modeller ensemble ile birleştirilecek. Tesis, ihtiyaç olmayan makinenin çıkarılabildiği modüler bir hat olarak tasarlandı (ör. yalnız plastik ve metal ayıran küçük bir tesiste trommel eleğe gerek yok); hatlar paralelleştirilerek kapasite artırılabilir. Risk tablosunda altı risk ve B planları yer aldı: algoritmanın hız ve doğruluğunun yetersiz kalması (parametre iyileştirme), model veriminin düşük olması (farklı model), sensör hatası ya da uyumsuzluğu (entegrasyon testi ve yedek sensör), elektrik kesintisi ve güç dalgalanması (regülatör), ekipman arızası ve onarım gecikmesi (düzenli bakım ve takip), veri kaybı ve güvenlik açıkları (düzenli yedekleme).
- İkinci projede büyük veri altyapısının gerekçesi, çok sayıda firmadan gelen anlık verinin işlenmesidir. Grup bulut hizmeti yerine kendi sunucularını kurmayı maliyet ve güvenilirlik açısından tercih etti; Proxmox VE ile büyük bellekli sunucular küçük sanal makinelere bölünecek (ör. 256 GB bellekli sunucudan 16 GB'lık sanal makineler). Kafka'da veri topic'lere gönderilir; ilgili topic'i izleyen firma, örneğin baretsiz çalışan bir işçi tespit edildiğinde sinyali hemen alır. YOLOv5 başarısı kanıtlanmış olduğu, YOLOv8 daha yeni ve daha başarılı olduğu için birlikte seçildi; v8'de sorun çıkarsa v5 ile devam edilecek. <!-- BELİRSİZ: Bir öğrenci görüntü verilerinin Hadoop HDFS ile depolanacağını söyledi; ekrandaki slaytta ise "Hadoop HDFS yerine SSD tabanlı bir yapı tercih edilerek" yazıyor (ekrandan, 00:50:00). Sunumdaki bu çelişki kayıttan çözülemiyor. -->
- Üçüncü projede dikkat tahmini iki alt sistemin birleşimidir: duygu tespit sistemi yüzü bulup yüz ifadesinden duyguyu sınıflandırır; bakış takibi sistemi yüz özelliklerini bir regresyon modeline vererek kişinin hangi yöne baktığını tahmin eder. Kişinin hangi yöne, hangi duyguyla ve ne kadar süre baktığı birleştirilerek bir ders kaydında dikkatin dağıldığı zaman aralıkları belirlenir. Değerlendirme kademeli yapılacak: önce dersten bağımsız görüntüler, sonra gerçek ders video kayıtları, en son canlı görüntü akışı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
