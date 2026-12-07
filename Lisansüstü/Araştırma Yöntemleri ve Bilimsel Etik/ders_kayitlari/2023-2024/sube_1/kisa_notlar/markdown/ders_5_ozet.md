# Ders 5 Çalışma Özeti

## Genel Konular

- Ders biçimi: öğrenci TÜBİTAK 1001 proje önerisi sunumları
  - Bu derste konu anlatımı yapılmaz. Gruplar, dönem boyunca hazırladıkları araştırma projesi önerilerini TÜBİTAK 1001 başvurusu biçiminde sunar (Zoom kaydı; slaytlar öğrencilerin ekran paylaşımından).
  - Dört sunum yapılır: GNSS'siz ortamda hava araçları için yapay zekâ destekli seyrüsefer, akıllı telefonlarla insan aktivitesi tanıma, sanal gerçeklikte sesli komutlarla 3B obje üretimi, histopatolojik görüntülerde kanser tespiti ve sınıflandırma.
  - Sunumlarda ortak başlıklar: problem ve motivasyon, özgün değer, amaç ve hedefler, araştırma soruları, yöntem, iş paketleri, risk yönetimi, bütçe ve ihtiyaçlar, beklenen çıktılar ve yaygın etki, kaynakça.
  - Hoca her sunumdan sonra yöntem, çıktı ve slayt tasarımı üzerine geri bildirim verir.
- Sunum 1: GNSS'siz ortamda hava aracı için yapay zekâ destekli seyrüsefer
  - Problem: GNSS sinyali karıştırma (jamming) ya da aldatma (spoofing) ile bozulduğunda hava aracı mutlak konumunu bilemez; bu, uçuş güvenliğini tehdit eder.
  - Fikir: hava aracının daha önce görüntülerle eğitilmiş bir yapay zekâ modeliyle, kameradan anlık gelen görüntüyü öğrenilmiş görüntülerle eşleştirip mutlak konum ve irtifa kestirmesi; bu kestirim ivmeölçer ve jiroskop verileriyle füzyona sokulur.
  - İş paketleri (ekrandan, 00:10:00): yapay zekâ algoritmalarının geliştirilmesi, veri seti hazırlama, toplanan verilerin incelenerek uygun seyrüsefer algoritmasının seçimi, yapay zekâ algoritmasının optimizasyonu ve testleri, simülasyon ortamının hazırlanması, pilot testleri, analiz.
  - Filtre seçimi: verinin yapısına göre genişletilmiş Kalman filtresi, unscented Kalman filtresi ya da tamamlayıcı (complementary) filtre arasından seçim yapılacak.
  - Analiz yöntemleri (ekrandan, 00:20:00): veri madenciliği, makine öğrenmesi algoritmaları (derin öğrenme, destek vektör makineleri, karar ağaçları), simülasyon. Simülasyon MATLAB/Simulink'te yapılacak; sonuçlar yeterliyse gerçek pilotla test.
  - Model tercihi olarak GAN (üretici çekişmeli ağ) önerilir; ayırıcının (discriminator) gördüğü veri ne kadar gerçekçiyse üreticinin çıktısı da o kadar gerçekçi olur.
- Sunum 2: Akıllı telefonlarla insan aktivitesi tanıma
  - İnsan aktivitesi tanıma çevresel ya da giyilebilir sensörlerle yapılır; video sensörleri gizlilik sorunu nedeniyle ticari olarak az tercih edilir. Literatür tek ivmeölçerden çoklu ivmeölçere, sonra jiroskop eklenmesine doğru gelişmiştir.
  - Aktiviteler üç gruba ayrılır: kısa süreli geçişler (oturmadan kalkma), temel aktiviteler (yürüme, koşma), nesneyle etkileşimli aktiviteler. Proje temel aktiviteleri hedefler.
  - Araştırma soruları: sensörlerle aktivite etkili tanınabilir mi, hangi makine öğrenmesi yöntemleri uygundur, farklı telefon modelleri ve işletim sistemlerinde performans nasıl değişir, sensör gürültüsünün etkisi nasıl azaltılır, derin öğrenme ve tekrarlayan ağlar doğruluğu artırır mı, gizlilik nasıl korunur.
  - Yöntem (ekrandan, 00:30:00): hızlandırıcı (ivmeölçer) ve jiroskop verisi saniyede 50 kez örneklenir; Butterworth filtresiyle gürültü azaltılır; karar ağacı, SVM ve KNN kullanılır; model K-katlı çapraz doğrulama ile sınanır; doğruluk, duyarlılık (recall) ve F1 skoru ile değerlendirilir.
  - İş paketleri: literatür taraması, sensör kalibrasyonu ve doğrulama, en az 20 kişiden 20 farklı telefonla veri toplama, sentetik veriyle veri artırma, öznitelik çıkarma, model geliştirme, optimizasyon (model boyutu ve enerji verimi), gizlilik ve etik, arayüz, test ve dağıtım, dokümantasyon.
  - Riskler: yanlış tanıma, pil tüketimi, kişisel verinin gizliliği (güçlü şifreleme ve veri koruma düzenlemelerine uyum).
  - Öngörülen etki (ekrandan, 00:35:00): toplumsal/kültürel, ekonomik ve ulusal güvenlik etkisi.
- Sunum 3: Sanal gerçeklik ortamında sesli komutlarla 3B obje üretimi
  - Motivasyon: eğitimde VR kullanımı; sürükleyicilik (immersiveness), etkileşim ve tepkisellik VR'yi diğer bilgisayar destekli sistemlerden etkili kılar; ama yetersiz obje kütüphaneleri gibi teknik eksikler vardır.
  - VR: gerçekçi bir ortamı simüle eden insan-bilgisayar arayüzü; veri giriş cihazları ve hareket takibi içerir (ekrandan, 00:45:00). Takip yöntemleri: manyetik, optik, ivmeölçer-jiroskop, ultrasonik ve hibrit.
  - Araçlar: Unity (Blender yerine; ekosistem ve kütüphane zenginliği), XR Interaction Toolkit ve OpenXR, Meta Quest 3 gözlük.
  - İki aşamalı yaklaşım: ses → metin/gömme (wav2vec), metin → görsel (AttnGAN; ekrandan, 00:50:00). Önerilen yenilik: wav2vec gömmesini doğrudan AttnGAN üreticisine vererek metin aşamasını atlamak (duygu ve tonlamanın korunması için).
  - Segmentasyon: EdgeSAM (SAM'in uç cihazlar için CNN tabanlı varyantı); kutu, nokta ya da metin istemiyle nesne bölütleme.
  - 3B üretim: LRM (Large Reconstruction Model; ekrandan, 00:55:00) ve daha hızlı TripoSR; A100 üzerinde yaklaşık 5 saniyeden 0,5 saniyeye inen süre.
- Sunum 4: Histopatolojik görüntülerde kanser tespiti ve sınıflandırma
  - Histopatoloji: histo (doku), pato (hastalık), logos (bilim). Amaç, tüm slayt görüntülerinde (TSG, whole slide image) kanserin metastazdan önce erken tespitini otomatikleştirmek ve patoloğa yardımcı olmak.
  - TSG'lerin yapay zekâ ile incelenmesi dört kategoride değerlendirilir (ekrandan, 01:05:00): eğitim, kalite güvencesi, teşhis alanı (odaklanma, DeepFocus, renk normalizasyonu), görüntü inceleme (östrojen, progesteron, HER2/neu gibi bioreseptörlerin tespiti).
  - Literatür: klasik yöntemlerde SVM, renk normalizasyonu; 2017 sonrası GPU ile derin öğrenme; transfer öğrenme; birden çok modelin sert oylama (hard voting) ile birleştirilmesi.
  - Yöntem adımları (ekrandan, 01:25:00): yüksek çözünürlüklü veri seti sağlama, derin öğrenme uygulamalarını inceleme, yöntem ve çerçeve geliştirme, bunları veri setine uygulama, farklı sınıflandırıcıları entegre etme (transfer öğrenme), en iyi birleşim ve mevcut çalışmalarla karşılaştırma.
  - İş paketi 5 (ekrandan, 01:15:00): EfficientNet, DenseNet, ResNet ile transfer öğrenme, yeni varyasyonlar, hard voting ile birleşik mimari.
  - Riskler: veri kaybı (yedekleme), veri kalitesi, aşırı uyum (K-katlı doğrulama), uygun veri kümesi bulamama, ekip bilgisi eksikliği, zaman kısıtı (donanım kiralama), düşük model başarısı.
  - Çıktılar ve yaygın etki: kitap bölümü, iki makale, patent/faydalı model; kalkınma planı maddeleriyle ilişkilendirme (ekrandan, 01:20:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Sunum yaparken kamera açık olmalı
  - Mimikler, konuşma süresi, konuşma hızı ve akıcılık sunum değerlendirmesinin parçasıdır; bu yüzden konuşan kişinin kamerası açık olmalıdır.
- Slaytta az metin
  - Slayt tam cümlelerle dolu olmamalı; her noktada birkaç anahtar kelime yer almalıdır. Slayt sunucuya yalnız yol gösterir ve hatırlatır; sunucu içeriği slaytı okumadan kendi cümleleriyle anlatmalıdır.
- Yöntem spesifik olmalı
  - Çok sayıda yöntemi bir arada saymak konuyu dağınık gösterir. Bir proje önerisinde bile hangi yöntemin, hangi veri setinin kullanılacağı daha net yazılmalı; bir iki model seçilerek daha spesifik olunabilir.
- Çıktı (outcome) ve önemi
  - Bir proje önerisinde çıktının ne olacağı ve neden önemli olduğu açıkça gösterilmelidir; hoca bunu ilk gruba ayrıca sorar.
- Transfer öğrenme genel bir kavramdır
  - Önceden eğitilmiş bir model alınıp ince ayar (fine-tuning) yapılmasıdır; tek başına bir "yöntem" seçimi kadar spesifik değildir.

## Kısa Tekrar Notları

- Bir TÜBİTAK 1001 tarzı öneride beklenen başlıklar: problem, özgün değer, amaç-hedef, araştırma soruları, yöntem, iş paketleri, risk yönetimi, bütçe, çıktı ve yaygın etki, kaynakça.
- İyi bir yöntem bölümü: hangi veri, hangi model, hangi doğrulama (ör. K-katlı çapraz doğrulama), hangi metrikler (doğruluk, duyarlılık, F1).
- Risk tablosu: her riske bir B planı (yedekleme, ek veri, ek eğitim, donanım kiralama vb.).
- Slayt: kısa maddeler, kendi cümlelerinle anlatım, kamera açık.
- GNSS kaybında konum: görüntü eşleştirme + IMU füzyonu, Kalman türevi filtreler.
- Aktivite tanıma: ivmeölçer + jiroskop, 50 Hz, Butterworth filtresi, karar ağacı/SVM/KNN.
- VR'de sesten 3B obje: wav2vec → AttnGAN → EdgeSAM → TripoSR.
- Histopatoloji: TSG, renk normalizasyonu, transfer öğrenme (EfficientNet, DenseNet, ResNet), hard voting.

## Detaylı Açıklamalar

- Bu derste dört grup, araştırma yöntemleri dersinin dönem projesi olarak hazırladıkları TÜBİTAK 1001 biçimli araştırma önerilerini sunmuştur. Sunumların ortak omurgası, bir araştırma önerisinin nasıl kurgulanacağını gösterir: önce problem ve literatürdeki boşluk (ör. GNSS kaybında konum bulmanın zorluğu, VR eğitim ortamlarında obje eksikliği, yüksek çözünürlüklü patoloji görüntülerinde insan hatası), sonra özgün değer ve amaç, ardından araştırma soruları ve yöntem, en sonda iş paketleri, risk yönetimi, bütçe ve beklenen etkiler.
- Birinci grup, GNSS sinyali karıştırıldığında ya da aldatıldığında hava aracının mutlak konumunu bulmak için kamera görüntüsünü önceden öğrenilmiş görüntülerle eşleştiren bir yapay zekâ modeli ile ivmeölçer/jiroskop verilerinin füzyonunu önerdi. Hoca yöntemin daha ayrıntılı açılmasını ve çıktının neden önemli olduğunu sordu; grup, amacın uçuşun tamamında değil, GNSS'in geçici kaybolduğu tehlikeli bölgede uçağın irtifa ve konumunu koruyarak sinyal geri gelene kadar güvenli kalmasını sağlamak olduğunu açıkladı.
- İkinci grup, akıllı telefon sensörleriyle temel aktivitelerin tanınmasını önerdi. Yöntem bölümü bir araştırma tasarımı örneği olarak açıktır: veri kaynağı (ivmeölçer ve jiroskop, saniyede 50 örnek), ön işleme (Butterworth filtresi), modeller (karar ağacı, SVM, KNN), doğrulama (K-katlı çapraz doğrulama) ve metrikler (doğruluk, duyarlılık, F1). Hoca bu sunumu yöntemi ve analizi net olduğu için beğendi.
- Üçüncü grup, eğitim amaçlı VR ortamında sesli komutla anlık 3B obje üretimini önerdi. Zincir: ses wav2vec ile gömmeye çevrilir, AttnGAN ile görsel üretilir, EdgeSAM ile nesne bölütlenir, TripoSR ile tek görüntüden 3B model elde edilir. Önerilen yenilik, metin aşamasını atlayıp ses gömmesini doğrudan görsel üreticiye vermektir. Hoca slaytlarda çok metin olduğunu, yalnız ana noktaların yazılması gerektiğini önerdi.
- Dördüncü grup, tüm slayt görüntülerinde kanser tespiti ve sınıflandırma önerdi. Hoca slaytlardaki metin yoğunluğuna ek olarak çok fazla yöntemin sayılmasının konuyu dağıttığını, bir öneride bile bir iki model ve belirli veri setiyle daha spesifik olunması gerektiğini söyledi. Grup, sağlık alanında küçük başarı artışlarının bile değerli olduğunu, bu yüzden birden çok modeli denemek istediklerini; asıl odaklarının Transformer ve GAN olduğunu, transfer öğrenmeyi karşılaştırma için kullanacaklarını belirtti. Hoca transfer öğrenmenin çok genel bir kavram olduğunu (önceden eğitilmiş model + ince ayar) hatırlattı.
- Ders sonrası not: Dördüncü grubun sunumunda "2022 verilerine göre 28 milyon kişi kanserden hayatını kaybediyor" denir; büyük olasılıkla doğrusu, 2022 için dünya genelinde yaklaşık 20 milyon yeni vaka ve yaklaşık 9,7 milyon ölümdür (GLOBOCAN 2022).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
