# Ders 14 Çalışma Özeti

## Genel Konular

- Oturumun biçimi: proje önerisi sunumları (son oturum)
  - Bu kayıt konu anlatımı değil, dönem projesi olarak hazırlanan girişimcilik destek (TÜBİTAK 1512 tarzı) proje önerilerinin sunulduğu bir Zoom oturumudur. Slaytlar öğrencilerin ekran paylaşımından gelir. Üç grup sırayla sunum yapar; sunumlardan sonra soru gelmez, hoca değerlendirme yapmaz.
  - Sunumlar önceki oturumlardaki iskeleti izler: problem ve gerekçe, önerilen çözüm, kullanıcı senaryosu, teknik mimari, iş paketleri ve zaman planı, bütçe, rakip analizi, iş modeli, beklenen sonuçlar ve yaygın etki.
- Sunum 1: Akıllı ve proaktif evde yaşlı takip ve bakım asistanı
  - Problem: yaşlı bireylerin evde ya da huzurevinde tek başına kaldığı durumlar; mevcut kontrol yapıları sınırlı ve reaktiftir (olay olduktan sonra haber verir).
  - Çözüm: ev içi sensörler ve giyilebilir cihazlardan (akıllı yüzük gibi) gelen veriler yapay zekayla birleştirilir; kişinin normal rutini öğrenilir, rutin dışı durum ve düşme erken tespit edilir, mobil uygulama ve panel üzerinden gerçek zamanlı bildirim gider. Dijital çerçeve, aile fotoğraflarını akış halinde göstererek duygusal destek sağlar.
  - Kullanıcı senaryosu akışı (ekrandan, 00:15:00): sensörler veri toplar, buluta aktarılır, yapay zeka analiz eder, anomali/düşme tespit edilir, mobil bildirim gider, panelde görüntülenir.
  - Katmanlı mimari: sensör katmanı (veri toplama), ağ geçidi (ön işleme ve buluta güvenli gönderim), bulut altyapısı (API, veritabanı, veri işleme hattı), yapay zeka motoru (rutin analizi, anomali tespiti, düşme algılama), uygulama katmanı (mobil uygulama, dijital panel, bildirimler, dijital çerçeve).
  - Plan: 12 ay, 5 iş paketi (sensör ve donanım, veri toplama ve bulut, yapay zeka modelleri, mobil uygulama ve panel, entegrasyon ve pilot test). Bütçe 483.722 TL, bunun 360 bin TL'si (yaklaşık %74) personel gideri.
  - Rakiplerden farkı (ekrandan, 00:20:00): çoklu sensör füzyonu, giyilebilir ve sabit sensör birleşimi, kişiye özel yapay zeka modelleri, rutin analizi ve anomali tespiti, dijital çerçeve ve mobil uygulama, gerçek zamanlı bildirim.
- Sunum 2: Tıbbi görüntüleme için yapay zeka tabanlı API servisi (akıllı radyoloji kopilotu)
  - Problem: radyoloji raporlarının gecikmesi, uzman sayısının talebe yetişmemesi, yorgunluğa bağlı hata; hastanelerin pahalı, kapalı ve markaya bağımlı (vendor lock-in) sistemlere mahkum olması.
  - Çözüm (ekrandan, 00:30:00): girdi tıbbi görüntü (DICOM); çıktı üç parçadır: skorlama (anomali olasılığı yüzdesi), sınıflandırma ve haritalandırma (anomalinin yerini ve türünü gösteren ısı haritası), ön tanı raporu (bulguları özetleyen yapılandırılmış metin). Tüm çıktılar DICOM, HL7 ve FHIR ile uyumludur. Modeller EfficientNet ve U-Net.
  - Yazılım satışı yerine API hizmeti ve kullandıkça öde modeli (istek başına yaklaşık 10-15 TL); hastane bilgi yönetim sistemi (HBYS) ve PACS üreticileriyle B2B ortaklık.
  - Konumlandırma haritası (ekrandan, 00:35:00): eksenler kurulum maliyeti ve karmaşıklığı ile entegrasyon esnekliğidir; yabancı rakipler yüksek maliyet-düşük esneklik, yerli rakipler düşük maliyet-düşük esneklik, öneri düşük maliyet-yüksek esneklik bölgesindedir.
  - Engeller ve çözüm (ekrandan, 00:40:00): tıbbi cihaz yazılımı (SaMD) için TİTCK kaydı ve CE belgelendirme; KVKK için sunucuların Türkiye'de olması ve verinin anonimleştirilmesi; teknik hedef duyarlılık %90'ın, özgüllük %85'in üzerinde, K-katlı çapraz doğrulama ile.
  - Plan ve bütçe: 18 aylık Ar-Ge takvimi, 900 bin TL destek, bunun yaklaşık %80'i nitelikli personel.
- Sunum 3: Endüstri 4.0 için yapay zeka destekli kestirimci bakım platformu (PreMainTech)
  - Problem: sanayide "arıza çıkınca onar" yaklaşımı ve plansız duruşların maliyeti (teslim tarihinin kayması, müşteri ilişkisinin zedelenmesi). Yaklaşım: "arıza çıkmadan tahmin et".
  - Çözüm (ekrandan, 00:45:00): bulut tabanlı SaaS; IoT sensör verisi ve hibrit yapay zeka (LSTM ve Random Forest); titreşim ve sıcaklık verisinden arızayı 24 saat önceden, %90 başarıyla tahmin hedefi.
  - Yenilikçi yönler: derin öğrenme ve makine öğrenmesinin birlikte kullanılması, modeli MLOps/DevOps ile yaşayan bir döngü olarak ele alma, düzensiz ve eksik veriyle çalışabilme.
  - Doğrulama: NASA rulman veri seti ve pilot müşteri verisi; Python, InfluxDB, React-TS; başarı ölçütleri anomali tespitinde %90 doğruluk, arıza zamanı tahmininde %85 başarı.
  - Pazar (ekrandan, 00:50:00): küresel kestirimci bakım pazarı yılda %25-30 büyür; hedef otomotiv yan sanayi, metal işleme ve gıda KOBİ'leri; pilot bölge Marmara OSB'leri.
  - İş modeli: B2B aylık/yıllık abonelik, üç paket (standart, kurumsal, danışmanlık ve kurulum); ilk yıl 5 pilot müşteri, üçüncü yıl 60 müşteri ve yaklaşık 2,7 milyon TL ciro. Pazarlama faaliyetleri (ekrandan, 00:55:00), gider kalemleri, üç yıllık gelir-gider tablosu ve nakit akış projeksiyonu.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bu oturumda hoca sunumları yönetir ve soru olup olmadığını sorar; akademik bir yorum ya da vurgu yapmaz. Sunumların ortak dersleri aşağıdaki tekrar notlarında toplanmıştır.

## Kısa Tekrar Notları

- Proje önerisi iskeleti: problem, çözüm, senaryo, mimari, iş paketleri ve takvim, bütçe, rakip analizi, iş modeli, başarı ölçütleri, yaygın etki.
- Reaktif ve proaktif ayrımı iki sunumun merkezindedir: olay olduktan sonra bildirmek yerine rutin dışılığı ya da arızayı önceden tahmin etmek.
- Rakiplerden farkı göstermek için iki eksenli konumlandırma haritası kullanılır (Sunum 2).
- Başarı ölçütleri sayısal verilir: duyarlılık/özgüllük, doğruluk yüzdesi, önceden tahmin süresi.
- Bütçede en büyük kalem genelde personeldir (Sunum 1'de yaklaşık %74, Sunum 2'de yaklaşık %80).
- Sağlık verisiyle çalışan önerilerde düzenleyici süreç (tıbbi cihaz sınıfı, CE, TİTCK) ve KVKK (anonimleştirme, sunucu yeri) açıkça ele alınmalıdır.
- İş modeli seçenekleri: tek seferlik ödeme (Sunum 1), kullandıkça öde/API (Sunum 2), kademeli abonelik (Sunum 3).

## Detaylı Açıklamalar

- Sunumların ortak mantığı
  - Bu oturum, önceki derslerde işlenen proje önerisi hazırlama konusunun uygulamasının son bölümüdür. Her grup önce sorunu sayısal verilerle gerekçelendirir, sonra çözümü bileşenlere ayırır, nasıl yapılacağını (mimari, iş paketleri), kime satılacağını (hedef kitle, pazar) ve neye mal olacağını (bütçe) gösterir.
- Sunum 1 (yaşlı takip asistanı)
  - Çoklu sensör füzyonu neden gerekir: tek bir sensörün doğruluğu yetmeyebilir; farklı sensörlerin verisi birleştirilince daha doğru ve güvenilir sonuç elde edilir. Kişiye özel model, genel bir eşik yerine bireyin kendi rutinine göre anomali tanımlar.
  - Giyilebilir cihaz seçimi bir kullanılabilirlik kararıdır: yaşlı bireyin takmayı unutması ya da istememesi riskine karşı acil durum butonu yerine akıllı yüzük gibi rahat bir cihaz önerilir.
  - Grup, ürünün tıbbi cihaz sınıfına girmediğini, bu yüzden ruhsat gerekmediğini savunur (ekrandan, 00:20:00); tek seferlik ödeme ve teknokentte kuruluşla maliyetin düşük tutulacağını belirtir.
  <!-- BELİRSİZ: sensör katmanında toplanan büyüklüklerin altyazıdaki adı bozuk ("iğme, hareket ve ortamın hassasiyetleri"); hangi sensörlerin sayıldığı net değil. -->
- Sunum 2 (radyoloji API'si)
  - Gerekçe: Türkiye'nin MR ve BT çekim sayısında OECD içinde en üst sıralarda olduğu, her bin kişiden yaklaşık iki yüzünün bu çekimlerden birini yaptırdığı söylenir; bu hem iş yükü sorunu hem de model eğitimi için veri fırsatı olarak sunulur.
  - Geriye dönük radyoloji hata oranı %3-5, yorgunlukta %30'a kadar çıkabildiği belirtilir; hedef duyarlılık %90'ın üzerindedir.
  - Strateji: hastane hastane satış yerine pazarın büyük kısmına hakim beş büyük HBYS firmasıyla entegrasyon; böylece kamu ihalesi süreçleri dolaylı yoldan aşılır. Kod, model ve algoritma sunucuda kaldığı için lisans satılmaz, fikri mülkiyet API ile korunur.
  - Gelir hedefi: ilk yıl 12 pilot müşteri ve 1,8 milyon TL ciro, dördüncü yıl sonunda 65 müşteri ve 8 milyon TL ciro.
  <!-- BELİRSİZ: Ar-Ge takviminin evreleri altyazıda tutarsız ("ilk 5 ay", "6. ve 18. aylar arası", "son 4 ay" toplamı 18'i aşıyor); pazar büyüklüğü rakamları da bozuk. -->
- Sunum 3 (kestirimci bakım)
  - Örnek senaryo: kısa teslim süreli büyük bir siparişi olan bir fabrikada bant arızası teslimi geciktirir; kestirimci bakım arızayı önceden haber vererek bu duruşu önlemeyi amaçlar.
  - Marmara OSB'lerinin seçilme nedeni: otomotiv yan sanayinin bu bölgede yoğunlaşması ve sık saha ziyaretinin maliyetini düşük tutmak.
  - 12 aylık planın 5 iş paketinden en kritikleri yapay zeka modeli ve panel geliştirmedir (her biri yaklaşık 5 ay).
  - Finansal plan: kuruluş giderleri, demirbaş ve donanım, yazılım ve lisanslar ve diğer giderler; ilk yıl kâr hedeflenmez, üçüncü yıl yaklaşık 1,1 milyon TL kâr öngörülür; başlangıçtaki ana nakit girişi destek programının ön ödemesidir.
  - Ders sonrası not: sunumda aşırı örnekleme (oversampling) ve alt örneklemenin (undersampling) "eksik veriyi" tamamladığı söylendi; bu yöntemler büyük olasılıkla sınıf dengesizliği için kullanılır, eksik değerler için ayrı yöntemler (atama/imputation) gerekir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
