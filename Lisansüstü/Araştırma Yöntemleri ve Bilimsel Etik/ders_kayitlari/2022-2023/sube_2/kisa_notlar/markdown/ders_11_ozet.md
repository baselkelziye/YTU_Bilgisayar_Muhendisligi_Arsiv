# Ders 11 Çalışma Özeti

## Genel Konular

- Proje önerisi sunumları (TÜBİTAK 1001 formatı)
  - Bu derste öğrenci grupları, dönem boyunca hazırladıkları araştırma projesi önerilerini TÜBİTAK 1001 başvurusu biçiminde sundu. Hoca her sunumdan sonra soru sordu ve proje önerisinin bilimsel niteliği ile sunum tekniği üzerine geri bildirim verdi.
  - Dört öneri sunuldu: karanlıkta çekilmiş görüntülerin aydınlatılması, IoT tabanlı hava temizleyici ve verilerinin analizi, geleneksel ve veri güdümlü yol planlama algoritmalarından hibrit model, makine öğrenmesi destekli risk tabanlı erişim kontrolü.
- Düşük ışıklı görüntülerin derin öğrenme ile iyileştirilmesi
  - Sorun: kamera sensörü zayıf ışıkta ya da ani parlaklık değişiminde kalitesiz görüntü üretir; bu da görüntü işleme modellerinin öğrenmesini zorlaştırır. Kullanım alanları: tıbbi görüntüler (endoskopi, X-ray), güvenlik kameraları, askeri hedef işaretleme, telefonlarda gece çekimi (ekrandan, 00:10:00).
  - Zorluklar: aydınlatılan görüntüde renk uyumsuzluğu ve görüntüde bozulma.
  - Literatür: RetinexNet (Decomposition, Adjustment, Reconstruction aşamaları; ekrandan, 00:15:00), Deep Lightening Network (LBP blokları), LLNet (autoencoder), LLCNN (özel konvolüsyon modülü; ekrandan, 00:20:00), geleneksel yöntem olarak histogram eşitleme (ekrandan, 00:25:00).
  - Önerilen yöntem: histogram eşitlenmiş görüntü ile orijinal görüntüyü birlikte bir öz nitelik birleştirici operatöre verip ardından CNN katmanlarından geçiren hibrit yapı.
  - Değerlendirme metrikleri: PSNR (tepe sinyal-gürültü oranı), SSIM (yapısal benzerlik indeksi), MOS (ortalama görüş puanı).
- IoT tabanlı hava temizleyici sistemi ve verilerinin makine öğrenmesiyle analizi
  - Amaç: uzaktan izlenebilen, uydu üzerinden güncellenebilen, sensörlerle veri toplayan ve bu verileri analiz eden bir hava temizleyici (ekrandan, 00:30:00).
  - Bileşenler: hava kalitesi sensörleri (toz, CO2, zehirli gazlar), bulutta cihaz durumunu tutan "device shadow" hizmeti, OTA (havadan güncelleme) servisi (ekrandan, 00:35:00), anomali ve yetkisiz erişim tespit eden güvenlik servisi, web tabanlı izleme ekranı, API Gateway (ekrandan, 00:40:00).
  - Veri analizi: korelasyon, dağılım grafikleri, standart sapma gibi klasik istatistik yöntemler ve makine öğrenmesiyle tahmin.
- Geleneksel ve veri güdümlü yol planlama algoritmalarından hibrit model
  - Geleneksel yöntemler: graf tabanlı (Dijkstra, A*), potansiyel alan tabanlı, örnekleme tabanlı (RRT, RRT*).
  - Veri güdümlü yöntemler: sensör ve coğrafi bilgi sistemi verileriyle karar veren küresel ve yerel rota planlama (ekrandan, 01:00:00).
  - Özgün değer: otonom araç için yedi maliyet bileşenini birleştiren kapsamlı bir maliyet fonksiyonu (ekrandan, 00:55:00).
  - Uygulama planı: gerçekleme dili seçimi (Python, C, C++ karşılaştırması), PID kontrolcü, ROS Gazebo simülasyon ortamı (ekrandan, 01:05:00), 24 aylık iş planı, risk yönetimi (ekrandan, 01:15:00), yaygın etki.
- Makine öğrenmesi destekli risk tabanlı erişim kontrolü
  - Zero Trust mimarisi bağlamında, sabit kural setleri yerine her çalışanın davranışını öğrenen ve anomaliyi buna göre değerlendiren bir erişim kontrol ürünü (ekrandan, 01:20:00).
  - Sekiz adımlı yöntem: problem alanını belirleme, veri toplama, veri ön işleme, model oluşturma, model eğitimi, model testi ve doğrulama, ürün geliştirme, ürün yayını ve bakım (ekrandan, 01:25:00).
  - 27 aylık iş-zaman çizelgesi ve iş paketleri (ekrandan, 01:30:00); başarı ölçütleri doğruluk, kesinlik, duyarlılık (recall) ve F1.
  - Riskler: yorumlanabilirlik eksikliği, eğitim verisinde yanlılık, düşman (adversarial) saldırılar, veri gizliliği (ekrandan, 01:35:00).
  - Etkiler ve bütçe tablosu (ekrandan, 01:40:00, 01:45:00, 01:50:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Özgün değer
  - Bir TÜBİTAK 1001 önerisinde en önemli ölçüt özgün değerdir. Literatürde ne yapıldığı gösterilmeli, eksik nokta belirtilmeli ve önerinin buna katkısı açıkça yazılmalıdır. Literatür özeti olmayan bir sunumda katkı görünmez.
  - Var olan yöntemlerin birlikte kullanılması tek başına yenilik sayılmayabilir; proje kapsamında ne kadar özgün olduğu tartışılmalıdır.
- Girdi ve çıktının somut olması
  - Bir makine öğrenmesi projesinde girdi verisinin ne olduğu, nereden ve nasıl toplanacağı ve çıktının ne olacağı (kategorik ise sınıflandırma, sayısal ise regresyon) açıkça yazılmalıdır. Girdi-çıktı tasarımı slaytta görsel olarak gösterilmelidir.
- Metriklerin formülleri ve yorumu
  - Kullanılan metriklerin formülleri verilmeli, hangi değer aralığının iyi sayıldığı açıklanmalı ve literatürdeki çalışmaların bu metriklerde elde ettiği sonuçlar karşılaştırma için sunulmalıdır.
- Şekillerde doğru terim
  - Bir CNN'i "konvolüsyon katmanı" diye adlandırmak yanıltıcıdır; tek bir filtreyle yapılan iki boyutlu konvolüsyon ile bir CNN farklı şeylerdir. Şekil buna göre çizilmelidir.
- Risk yönetiminin gerekçeli olması
  - Bir riskin neden ortaya çıkabileceği somut olarak açıklanmalıdır. "Algoritmayı gerçekleyememe" gibi bir risk, nedeni (zaman, hesaplama karmaşıklığı vb.) belirtilmeden yazılmamalıdır.
- Kaynaksız iddia ve üslup
  - Sayısal bir iddia (örneğin bir oran) bilimsel bir kaynağa dayanmalıdır. "İnanır mısınız" gibi bir girişle verilen bilgi inandırıcılığını yitirir; hakem karşısında bu üsluptan kaçınılmalıdır.
- Hakem bakışı
  - Slayt, hakemin aklında soru bırakmayacak kadar açık olmalıdır; muğlak ve yuvarlak ifadeler kullanılmamalıdır.

## Kısa Tekrar Notları

- TÜBİTAK 1001 önerisinin temel bölümleri: özgün değer, amaç ve hedefler, yöntem, proje yönetimi (iş paketleri ve iş-zaman çizelgesi), risk yönetimi (B planı), yaygın etki, bütçe.
- Özgün değer = literatürdeki eksik + önerinin katkısı. Literatür taraması olmadan özgün değer savunulamaz.
- Yöntem bölümünde girdi, çıktı ve veri kaynağı somut olarak yazılır.
- Metrik kullanılıyorsa formülü, iyi değer aralığı ve literatürdeki karşılaştırma değerleri verilir.
- PSNR yükseldikçe kalite artar; SSIM 0 ile 1 arasındadır ve 1'e yaklaştıkça benzerlik artar; MOS kullanıcı grubunun öznel puanlarının ortalamasıdır.
- Risk yönetiminde her risk için neden ve alternatif çözüm yazılır.
- Sayısal iddialar kaynaklı verilir; slaytta CNN ile tek konvolüsyon karıştırılmaz.

## Detaylı Açıklamalar

- Düşük ışıklı görüntü iyileştirme önerisi
  - RetinexNet, Retinex kuramına dayanır: görüntü, aydınlatma (illumination, I) ve yansıma (reflectance, R) bileşenlerine ayrılır. Decomposition aşamasında ağırlık paylaşan iki Decom-Net, normal ışıklı ve düşük ışıklı görüntülerden R ve I bileşenlerini çıkarır; iki görüntüde R bileşenleri benzer, I bileşenleri farklıdır. Adjustment aşamasında R üzerinde gürültü giderme, I üzerinde Enhance-Net (atlamalı bağlantılı konvolüsyon katmanları) çalışır; Reconstruction aşamasında iki bileşen birleştirilerek aydınlatılmış görüntü elde edilir (ekrandan, 00:15:00).
  - Deep Lightening Network, iki konvolüsyondan geçen öz nitelikleri ardışık LBP (Lightening Back-Projection) bloklarına ve öz nitelik birleştirme (feature aggregation) operatörlerine verir; son çıktı bir gama çarpanıyla ölçeklenip düşük ışıklı girişle birleştirilir. Gama bir parlaklık ayarı gibi çalışır: 1 ideal, büyük değer aşırı parlak, küçük değer karanlık sonuç verir.
  - LLNet, normal görüntülerin yapay olarak karartılıp gürültü eklendiği verilerle eğitilen bir autoencoder'dır; aynı çalışmada aydınlatma ve gürültü giderme kısımlarının ayrı eğitildiği ikinci bir yapı da önerilmiştir.
  - LLCNN, giriş iki kola ayrılıp konvolüsyonlardan geçtikten sonra toplanan ve ikinci aşamada artık (residual) bağlantı kullanan özel konvolüsyon modüllerinin art arda dizilmesinden oluşur (ekrandan, 00:20:00).
  - Sunumda verilen PSNR değerleri: RetinexNet 14,5, DLN 23,8, LLNet yaklaşık 18, LLCNN 29; sunucuya göre dört model içinde en başarılısı LLCNN'dir. <!-- BELİRSİZ: değerler altyazıdan alındı, slaytta görülmedi; aynı veri kümesinde mi ölçüldüğü söylenmedi -->
  - Histogram eşitleme, belli bir aralıkta yığılmış piksel yoğunluklarını tüm aralığa yayarak kontrastı artırır. Slayttaki grafikte eşitleme öncesi kümülatif dağılım (CDF) S biçimli, eşitleme sonrası doğrusala yakındır (ekrandan, 00:25:00). Yöntem her zaman olumlu sonuç vermez; aşırı parlak ya da koyu bölgeler oluşturabilir.
- Yol planlama önerisi
  - A* algoritması, komşu noktalar için başlangıca olan maliyet ile hedefe olan tahmini uzaklığı toplayarak bir maliyet fonksiyonu kurar ve en düşük maliyetli düğümden genişler; büyük ve engelli ortamlarda hesaplama maliyeti artar. Potansiyel alan yöntemleri hedefi çekici, engelleri itici vektör olarak alır ve bileşke vektörü izler. RRT*, rastgele örneklenen noktalarla ağacı büyütür ve sonsuz zamanda optimal yola yakınsadığı kabul edilir; pratikte zaman ya da enerji sınırıyla çalıştırılır.
  - Önerilen maliyet fonksiyonu yedi bileşenin ağırlıklı ortalamasıdır (ekrandan, 00:55:00):
    - $C_{total} = \dfrac{\sum_{1}^{N} (w_T J_T + w_A J_A + w_J J_J + w_Y J_Y + w_{LC} J_{LC} + w_V J_V + w_D J_D)}{N}$
    - Bileşenler: zaman, ivme, sarsım (ivmenin türevi), savrulma oranı, yol merkezine mesafe, hız farkı ve engele yakınlık maliyetleri.
  - Veri güdümlü küresel rota planlamada örnek maliyet $C(s, s_a) = \alpha_m \bar{m}_{s,s_a} + \alpha_d d_{s,s_a}$ biçimindedir (ekrandan, 01:00:00); katsayılardan biri yapay sinir ağıyla öğrenilen ölçek katsayısı, $\bar{m}$ ise eğime bağlı arazi geçiş zorluğudur.
- Erişim kontrolü önerisi
  - Ürünün girdisi olarak hocanın sorusu üzerine sunucu kayıtları (syslog) verildi: bağlantı zamanı, bağlanılan sunucu, kullanıcı adı, kaynak IP adresi gibi alanlar. Çıktı olarak kullanıcının risk skoru düşünüldü. Hoca bu bilgilerin raporda ve yöntem bölümünde yazılması gerektiğini belirtti.
  - İş-zaman çizelgesinde yedi iş paketinin başarıya katkı oranları %22, %15, %13, %12, %11, %17 ve %10'dur; toplam %100 eder (ekrandan, 01:30:00).
  - Bütçe tablosunda TÜBİTAK'tan talep edilen katkı: makine ve teçhizat 167.996 TL, sarf 360 TL, hizmet alımı 91.870,24 TL, seyahat 15.680 TL, toplam 275.906,24 TL (ekrandan, 01:50:00; toplam python ile doğrulandı).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
