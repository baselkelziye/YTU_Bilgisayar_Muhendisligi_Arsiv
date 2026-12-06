# Ders 12 Çalışma Özeti

## Genel Konular

- Oturumun biçimi: TÜBİTAK 1512 proje önerisi sunumları
  - Bu kayıt konu anlatımı değil, dönem projesi olarak hazırlanan TÜBİTAK 1512 (girişimcilik destek programı) proje önerilerinin sunulduğu bir sunum oturumudur. Kayıt Zoom kaydıdır; gruplar sırayla ekran paylaşıp önerilerini sunar, sonunda hoca kısa bir genel uyarı yapar.
  - Altı öneri sunulur. Her birinde bir 1512 başvurusunun tipik bölümleri yer alır: problem, çözüm ve yenilikçi yön, teknoloji, pazar ve rakip analizi, iş modeli, iş paketleri ve zaman çizelgesi, başarı ölçütleri, bütçe.
- Öneri 1: Genetik algoritma ile montaj hattı dengeleme
  - Montaj hattı: iş gücü ya da robotlarla, hareketli bir bant üzerinde sıralı işlemlerin yapıldığı sistemler bütünüdür. Amaç en kısa sürede en verimli üretim ve maliyet optimizasyonudur.
  - Montaj hattı dengeleme problemi (MHDP) iki ölçüte göre sınıflanır (ekrandan, 00:05:00): operasyon süresine göre deterministik (süreler belli), stokastik (süreler olasılıklı) ve bulanık MHDP; hattın yapısına göre tek modelli, çok modelli ve karışık modelli hat. Çalışma tek modelli hatta, yani basit montaj hattı dengeleme (SALB) problemine odaklanır.
  - Genetik algoritma: "en iyinin hayatta kalması" ilkesine dayanan, zor optimizasyon problemleri için kullanılan evrimsel bir yöntem. Uygunluk (fitness) fonksiyonu, seçim, çaprazlama (kromozomlar arası parça değişimi) ve mutasyon (tek bir geni değiştirerek çeşitlilik sağlama) operatörleriyle çalışır.
  - Planlanan adımlar: iş etüdü (zaman ölçümü) ile her işin ortalama süresinin tutulması; operasyonların öncelik ilişkilerinin çıkarılması, öncülük matrisi ve ağ diyagramı (ekrandan, 00:10:00); işlerin permütasyon kodlamasıyla genetik algoritmaya verilmesi; Python ile algoritma, Django ile parametreleri (popülasyon büyüklüğü vb.) değiştirilebilen bir arayüz.
  - Öncül kavramı: bir iş bitmeden başka bir iş başlayamıyorsa birincisi ikincinin öncülüdür. Örneğin bir işin 10 öncülü varsa, o iş başlamadan bu 10 işin bitmiş olması gerekir.
- Öneri 2: 0-4 yaş ebeveynleri için yapay zeka destekli karar destek uygulaması
  - Problem (ekrandan, 00:15:00): bilgi kirliliği (çelişkili ebeveynlik tavsiyeleri), kriz anlarında uzmana ulaşamama, yalnız veri tutan statik uygulamalar, kişiselleştirme eksikliği.
  - Çözüm: ebeveynin serbest metinle girdiği gözlemleri doğal dil işleme (NLP) ve duygu analiziyle işleyen, yaşa ve duruma uygun öneri veren mobil bir asistan. Makine öğrenmesiyle zamanla kişiselleşme; arka uçta Python, mobilde Flutter, bulut altyapısı.
  - Etik tasarım: kamera ve sensör gibi mahremiyet riski taşıyan teknolojiler kullanılmaz; yalnız ebeveyn girdisine dayalı, açıklanabilir bir model hedeflenir. Veriler anonimleştirilir, açık rıza alınır, KVKK'ya uyulur.
  - Pazar (ekrandan, 00:20:00): 5 milyonun üzerinde hedef çocuk nüfusu, yılda 950.000'in üzerinde yeni doğum. İş modeli: freemium abonelik (hizmet olarak yazılım, SaaS).
  - Zaman çizelgesi (ekrandan, 00:25:00): 12 ay, 5 iş paketi; yapay zeka modeli ve mobil uygulama paketleri paralel yürür.
  - Başarı ölçütleri: duygu durumu ve kriz tespitinde %85'in üzerinde doğruluk, 50-100 ebeveynle pilot, önerilerin uzman görüşüyle %95 uyumu.
- Öneri 3: Enerji uyarlamalı mikro veri merkezi yönetim sistemi (E-MDC)
  - Mikro veri merkezi: güç (UPS, PDU), ağ (switch, router), depolama ve sunucu bileşenlerini bir ya da birkaç kabinde toplayan küçük veri merkezi. Düşük gecikme, modülerlik ve hızlı kurulum için tercih edilir.
  - Sistem, sensör verilerini pekiştirmeli öğrenme (RL) ajanına verir. Ajan keşif (exploration) ve sömürü (exploitation) arasında denge kurar; eylemleri fan hızı, UPS modu, soğutma yoğunluğu ve sunucuları düşük güç moduna alma gibi kararlardır. Enerji tasarrufu pozitif ödül, kritik sıcaklık ve yüksek tüketim negatif ödül (ceza) getirir.
  - PUE (Power Usage Effectiveness) = toplam tesis enerjisi / BT ekipmanı enerjisi. Örnek: BT 6 kW, destek sistemleri 4 kW ise PUE $= 10/6 \approx 1{,}67$; destek 3 kW'a inerse PUE $= 9/6 = 1{,}5$.
  - 1 kW tasarruf yılda $24 \times 365 = 8760$ kWh, kWh başına 5 TL ile 43.800 TL eder; kWh başına 0,492 kg CO$_2$ ile yılda yaklaşık 4,31 ton CO$_2$ salımı önlenir.
  - Mimari: sensörler, ESP32 tabanlı kontrolcü, bulut ya da yerel sunucuda optimizasyon motoru (RL ajanı), izleme ve kontrol paneli. Rakip karşılaştırması tablosu (ekrandan, 00:45:00) ve bütçe dağılımı (ekrandan, 00:50:00).
- Öneri 4: Ev yemeği üreticilerini bir araya getiren sanal restoran platformu
  - Dört sorun (ekrandan, 00:55:00): fırsat eşitsizliği, sosyal eşitsizlik, sağlıksız beslenme (Türkiye'de obezite oranı yaklaşık %30), uzman iş gücünün dijital alana erişememesi.
  - Çözüm: evde üretim yapan bireylerin sanal restoranları, abonelik usulü yemek paketleri, çevrim içi diyetisyen desteği. Gelir modeli: reklam ve premium hizmetler, sipariş başına kâr payı, sanal restoran sahiplerinden alınan ücretler.
  - Pazar (ekrandan, 01:00:00): Türkiye'de yaklaşık 15 milyon kişi çevrim içi yemek siparişi verir, yılda yaklaşık 250 milyon porsiyon; siparişlerin %75'i çevrim içi.
- Öneri 5: Kampüs içi araç paylaşım platformu
  - Problem: kampüslerde trafik ve park sorunu, araçların tek kişiyle kullanılması, kampüse özel güvenli bir paylaşım sisteminin olmaması.
  - Çözüm: üniversite e-posta doğrulamasıyla kapalı bir ekosistem, sürücü ve yolcu rolleri, ilan tabanlı eşleştirme, mesafeye dayalı ücret paylaşımı, puanlama. İstemci-sunucu mimarisi; iş mantığı arka uç servislerinde.
  - Etik: KVKK'ya uygunluk, konum verisinin en az düzeyde işlenmesi, veri saklama süresinin sınırlanması. Bütçe 360.000 TL.
- Öneri 6: Banka uygulamasına gömülü su tüketimi takip modülü
  - Arka plan: küresel eğilimler raporlarında su kıtlığı ve su kaynakları üzerine çatışma riski vurgulanır; Türkiye su stresi altındaki ülkelere yaklaşmaktadır.
  - Çözüm (ekrandan, 01:25:00): kamu kurumlarıyla entegre veri akışı (fatura tüketim verisinin API ile alınması), makine öğrenmesiyle gelecek ay tüketim tahmini (zaman serisi), anomali tespiti, benzer tüketim profillerinin gruplanması; mobil bankacılık içinde kullanıcı arayüzü ve kurumsal panel (ekrandan, 01:30:00).
  - "Ölçemediğimiz şeyi yönetemeyiz" ilkesiyle tüketimin görünür kılınması ve tasarruf davranışının desteklenmesi hedeflenir.
- Hocanın kapanış uyarısı
  - Sunumlar bir ders projesi anlatımı ya da öğrencilere yapılan bir sunum gibi değil, gerçek bir 1512 başvurusunun değerlendirme aşamasındaki sunumu gibi organize edilmelidir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sunum başvurunun bir parçasıdır
  - 1512 başvurusunda sunum, değerlendirme sürecinin bir aşamasıdır. Bu yüzden içerik ve üslup ders projesi anlatımına değil, değerlendirme kuruluna göre kurulmalıdır.
- Gerçek başvuruya dönüştürülebilirlik
  - Hoca, iyi hazırlanmış bir öneriyi biraz daha derleyip toparlayarak gerçek bir başvuruya dönüştürmenin önünde büyük bir engel olmadığını söyler; yani ders ödevi gerçek bir başvuru kalitesinde düşünülmelidir.
- Güvenilirlik sorusu (soru-cevaptan)
  - Ev yemeği platformuna sorulan "satıcıların güvenilirliği nasıl sağlanacak?" sorusu, platform tipi önerilerde kalite ve denetim mekanizmasının açıkça anlatılması gerektiğini gösterir.

## Kısa Tekrar Notları

- 1512 önerisinin bölümleri: problem, çözüm, yenilikçi yön, teknoloji, pazar, rakip, iş modeli, iş paketleri, başarı ölçütleri, bütçe, ekip.
- MHDP sınıfları: süreye göre deterministik / stokastik / bulanık; hat yapısına göre tek / çok / karışık modelli.
- Genetik algoritma operatörleri: seçim, çaprazlama, mutasyon; ölçüt: uygunluk (fitness) fonksiyonu.
- Öncülük matrisi ve ağ diyagramı, işlerin hangi sırayla yapılabileceğini gösterir.
- Pekiştirmeli öğrenme: ajan, durum, eylem, ödül/ceza; keşif ve sömürü dengesi.
- PUE = toplam enerji / BT enerjisi; 1'e yaklaştıkça verimlilik artar.
- Hassas veri (çocuk, konum) içeren projelerde anonimleştirme, açık rıza, en az veri ilkesi ve KVKK uyumu önerinin parçasıdır.
- Başarı ölçütleri somut ve ölçülebilir yazılır (doğruluk yüzdesi, pilot kullanıcı sayısı, tasarruf oranı).
- Sunum, değerlendirme kuruluna yapılan bir başvuru sunumudur.

## Detaylı Açıklamalar

- Montaj hattı dengeleme ve genetik algoritma
  - Montaj hattında işlerin sırası önemlidir; tasarımcılar önce işlerin öncelik sırasını belirler, sonra işleri istasyonlara atar. Bir işin bitmeden başlayamayacağı işler onun ardılıdır; bu ilişkiler öncülük matrisiyle tutulur ve ağ diyagramıyla görselleştirilir. Karede, birkaç paralel kolun tek bir düğümde birleşip sonra tek bir sıra halinde devam ettiği bir ağ diyagramı görülür (ekrandan, 00:10:00).
  - Ekrandaki sınıflandırma şemasında (ekrandan, 00:05:00) montaj hattı dengeleme problemleri model sayısına (tek, çoklu, karışık model), hat düzenine (düz hat: tek taraflı, iki taraflı, çok taraflı, paralel; U tipi hat: tek, paralel), görev sürelerinin belirliliğine (deterministik; olasılıklı: stokastik, bulanık) ve amaç fonksiyonuna (Type 1, 2, 3, 4, 5, E, F) göre ayrılır; SALB problemleri tek model, düz hat ve deterministik süreler bölgesindedir.
  - Planlanan çözümde işler bir permütasyon olarak kodlanır, genetik algoritma seçim, çaprazlama ve mutasyonla yeni sıralamalar üretir, uygunluk değerine göre istasyon sayısı ve iş dağılımı hesaplanır. Sonuç, hangi istasyonda kaç işçinin hangi işi ne kadar sürede yapacağını gösterir.
  > Ders sonrası not: Sunumda genetik algoritmanın 2000'li yıllardan sonra ortaya çıktığı söylendi; genetik algoritmalar büyük olasılıkla 1970'lerde (John Holland'ın çalışmalarıyla) ortaya çıkmıştır; 2000'ler daha çok yaygınlaşma dönemidir.
- Ebeveyn destek uygulaması ve etik
  - Önerinin dikkat çeken yanı, etik ilkelerin tasarıma baştan yerleştirilmesidir: mahremiyet riski taşıyan kamera ve sensör verisi yerine yalnız ebeveynin kendi girdisi kullanılır; model açıklanabilir olacak, veriler anonimleştirilecek ve açık rıza alınacaktır. Çocuk verisinin hassas olduğu ve KVKK ile bilimsel etik kurallarına uyumun temel öncelik olduğu vurgulanır.
  - İş paketleri tablosu (ekrandan, 00:25:00): İP1 analiz, gereksinim ve veri seti oluşturma (2 ay); İP2 yapay zeka modeli geliştirme (5 ay); İP3 mobil uygulama ve arka uç geliştirme (7 ay, İP2 ile paralel); İP4 test, entegrasyon ve pilot uygulama (2 ay); İP5 final raporlama ve ticarileşme hazırlığı (1 ay).
- Mikro veri merkezi ve PUE hesabı
  - PUE örneğinde BT ekipmanı 6 kW, destek sistemleri (soğutma, UPS, PDU, aydınlatma) 4 kW çeker. Toplam 10 kW olduğundan PUE $= 10/6 \approx 1{,}67$; yani her 1 birim BT enerjisi için yaklaşık 0,67 birim destek enerjisi harcanır ve toplam enerjinin %60'ını BT kullanır. Destek tüketimi 3 kW'a düşerse PUE $= 9/6 = 1{,}5$ olur, birim BT enerjisi başına destek enerjisi 0,50'ye, destek payı %33'e iner.
  - 1 kW'lık sürekli tasarruf yılda $24 \times 365 = 8760$ kWh demektir; 5 TL/kWh ile $5 \times 8760 = 43.800$ TL, 0,492 kg CO$_2$/kWh ile $8760 \times 0{,}492 \approx 4310$ kg yani yaklaşık 4,31 ton CO$_2$ eder (python ile doğrulandı). Ayrıca daha az destek enerjisi daha az ısı, daha az ısı daha az soğutma ihtiyacı demektir; düşük sıcaklık donanım ömrünü uzatır.
  > Ders sonrası not: Sunumda salım değeri "1 kW elektrik üretiminde" diye söylendi; doğrusu enerji birimiyle, kWh başınadır. Ayrıca RL ajanının PUE'yu "maksimize ettiği" söylendi; amaç PUE'yu düşürmektir (1'e yaklaştırmak).
- Hocanın kapanış uyarısı
  - Hoca, 1512 başvurusu konsepti gereği sunumların da başvurunun sunumu gibi olması gerektiğini hatırlatır: dinleyici bir öğrenci grubu ya da ders hocası değil, başvuruyu değerlendiren kuruldur. Sunumlar bu bakışla organize edilmelidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
