# Ders 10 Çalışma Özeti

## Genel Konular

- Ders biçimi: öğrenci girişim projesi sunumları
  - Bu derste konu anlatımı yapılmaz. Gruplar, önceki derslerde üzerinde çalışılan teknogirişim proje önerisi biçiminde hazırladıkları iş fikirlerini sunar (Zoom kaydı; slaytlar öğrencilerin ekran paylaşımından).
  - Bu derste dört sunum yapılır. Her sunumun ardından soru olup olmadığı sorulur; iki sunumda soru-cevap olur.
  - Sunumlarda ortak başlıklar: iş fikrinin çıkış noktası ve ihtiyaç, sistem ya da uygulamanın işleyişi, kullanılacak yöntem ve teknolojiler, rakip analizi, hedef pazar, iş-zaman planı, gelir modeli, finansman ve kâra geçiş.
- Sunum 1: Sonlu durum makinesi ile süreç tasarımı
  - Sonlu durum makinesi (finite state machine): sınırlı sayıda durumdan, durumlar arası geçişlerden ve eylemlerden oluşan bir davranış modelidir.
  - Temel öğeler: durum (state, yaşam döngüsündeki bir adım), olay (event, iki durumu birbirine bağlayan olay), eylem (action, duruma gelindiğinde yapılan iş), koşul (condition, geçiş için gereken şart).
  - Durum geçiş diyagramı gösterimi (ekrandan, 00:05:00): iki durum arasındaki ok üzerinde `event (attrs) [cond] / action1` yazılır; hedef durumun içinde `entry/action`, `do: activity`, `event/action3`, `exit/action4` satırları bulunur.
  - İhtiyaç gerekçeleri: karmaşık iş süreçlerinin diyagramla tasarlanması (eksik ve ihtiyaç analizi daha kolay görülür), gerçek zamanlı çalışma (örneğin 18 yaş şartını sağlamayan bir kredi kartı başvurusuna anında dönüş), yüksek bakım ve lisans maliyetinin açık kaynak yazılımla düşürülmesi.
  - Ek yararlar: iş ekiplerinin yazılımcıya ihtiyaç duymadan diyagram çizerek ya da düzelterek süreç tasarlayıp değiştirebilmesi, esnek süreç tasarımı, revizyonların kolay takibi.
  - Temel yapı taşları: dağıtık ve kolay ölçeklenebilir yapı; gerçek zamanlı olay işleme için verinin bellekte (in-memory) tutulması; açık kaynak, lisanssız üçüncü taraf sistemler; geliştirme dili Java.
  - Çalışma yapısı (ekrandan, 00:10:00): süreç tasarım kullanıcı arayüzü → State Machine Manager; uç birim sistemler → entegrasyon adaptörü → Apache Kafka (kuyruk) → State Machine Manager; State Machine Manager bellek içi katman (Apache Ignite) ve PostgreSQL ile çalışır; sonuç yine uç birim sistemlere iletilir.
  - Örnek senaryo: banka, üç giyim alışverişi yapan müşteriye bonus verir. Birinci ve ikinci alışveriş olayı kaydedilir ama koşul olmadığı için eylem yapılmaz; üçüncü alışverişte koşul sağlanır ve bankaya bonus bildirimi gönderilir. Veri kaybını önlemek için bellekteki durum periyodik olarak PostgreSQL'e yazılır.
  - Plan ve bütçe: yaklaşık 7 ay (1 ay kuruluş ve analiz, 4 ay yazılım, 2 ay test ve pazarlama); geliştirici maliyeti 1., 2., 3. yılda 240, 360, 480 bin TL; donanım ilk yıl 60 bin TL, sonraki yıllar 40 bin TL; ürün fiyatı 750 bin TL'den dördüncü yılda 1,5 milyon TL'ye çıkar.
- Sunum 2: Kekeleyen bireyler için akıcı konuşma terapisi uygulaması
  - Kekemelik (ekrandan, 00:20:00): konuşmadaki akıcılık bozukluklarından biridir; genellikle 2-5 yaş arasında başlar, kendiliğinden iyileşmezse yaşam boyu sürebilir; nörofizyolojik, genetik ve psikososyal faktörlere dayanır; terapisini dil ve konuşma terapistleri yapar; sebebi tam bilinmez, kesin tedavisi yoktur ve her bireyin kekemeliği farklıdır.
  - Üç tür: hece tekrarı ("mamama...masa"), ses uzatma ("maaa...masa"), blok (".......masa"). Bloklara göz kapama, başı yana atma gibi ikincil davranışlar eşlik edebilir.
  - Modern terapi duygusal, gelişimsel, bilişsel, sosyal, motor ve dilsel faktörleri birlikte ele alır. Evreler: kabul, duyarsızlaştırma, modifikasyon, stabilizasyon, koruma. Kekemelikten kaçmaya dayanan (yavaş ve ritimli konuşma gibi) yaklaşım başarısı düşük olduğu için pek kullanılmaz.
  - Terapi başarı ölçütü (ekrandan, 00:25:00): kekemeliğin kişinin hayatındaki olumsuz etkisinin ne kadar azaldığıdır; ölçekler (WASSP, OASES-A, HADS-A) terapi başında, 6. ve 12. ayda doldurtulur. Sorun: danışan yanlış bilgi verebilir, terapist yanlış yönlendirilebilir.
  - Çözüm: tekniklerin uygulamada öğretilmesi ve doğal dil işleme ile görüntü işleme kullanılarak doğru uygulanıp uygulanmadığının denetlenmesi; sosyal terapi grupları; terapistler için takip ve test gönderme portalı; Türkçe ses ve görüntü veri tabanı oluşturulması; görüntü ve akıllı saat verisiyle (nabız, vücut sıcaklığı) kaygı düzeyinin ölçülmesi.
  - Rakip analizi tablosu (ekrandan, 00:30:00): dil ve konuşma terapistleri, bir yerli diksiyon uygulaması, iki yabancı uygulama ve proje çıktısı; kekeleyen bireylere özel pratik, konuşma doğrulama, ücret, ulaşılabilirlik, eşlik eden davranış ve kaygı tespiti, şiddet ölçümü, Türkçe destek ve raporlama ölçütleriyle karşılaştırılır.
  - Finansman: toplam ihtiyaç yaklaşık 1.733.000 TL; öz kaynak 1.200.000 TL, hibe 360.000 TL, KOSGEB girişimcilik desteği 330.000 TL, toplam 1.890.000 TL. İlk yıl gelir-gider farkı yaklaşık -933 bin TL; başa baş noktası ikinci yılın ortası. Şirketin teknoparkta kurulması kurumlar vergisi istisnası sağlar.
- Sunum 3: E-eczane yönetim sistemi
  - Pandemide büyüyen çevrimiçi alışverişe karşın sağlık alanında benzer bir hizmetin eksikliğinden yola çıkan, hızlı teslimat mantığıyla çalışacak bir eczane uygulaması.
  - Özellikler (ekrandan, 00:45:00): konum tabanlı eczane ve nöbetçi eczane arama, reçete yönetimi, eczacı tarafından reçete doğrulama, reçeteli ve reçetesiz ürünler, ilaç içerik bilgisi, "Eczacıya Sor", kurye takibi; eczacılar için stok takip arayüzü.
  - Yöntemler: mobil uygulama, veritabanı yönetimi, e-ticaret altyapısı, GPS, otomatik bildirim, yapay zekâ ve makine öğrenmesi (geçmiş siparişlere dayalı öneri), sosyal medya pazarlaması.
  - İş-zaman çubuğu (ekrandan, 00:50:00): 2023 Mayıs - 2024 Nisan; dört iş paketi (işletme kuruluşu, gereksinim analizi, yazılım ve donanım, pazarlama).
  - Pilot bölge olarak yaklaşık 160 eczanenin bulunduğu bir ilçe seçilir.
- Sunum 4: Görme engelli bireyler için sesli alışveriş uygulaması
  - Hazır giyim mağazasında ürünün etiketindeki bilgiyi (beden, kumaş, fiyat) kamerayla okuyup sese dönüştüren, ikinci aşamada ürünün kendisini (kol, yaka, renk, desen) tanıyıp anlatan mobil uygulama.
  - Yöntem: etiketteki metni sese dönüştürme; etiketlerde en sık geçen kelimeleri belirleyip modele tanıtma; ürün tanıma için bir yapay zekâ modeli; danışman yazılım firmasıyla çalışma.
  - İş-zaman grafiği (ekrandan, 01:00:00): Haziran 2023 - Kasım 2024; proje analiz ve kurulum, makine öğrenmesi modelinin kurulması, uygulama yazılımı, canlıya alma ve yaygınlaştırma.
  - Şirket yapısı (ekrandan, 01:05:00): hissedar sayısına üst sınır olmaması nedeniyle iki ortaklı anonim şirket.
  - Finansal plan (ekrandan, 01:10:00): kâra geçiş noktası tablosu; ilk yıl vergi öncesi -155.030 TL, ikinci yıl 136.810 TL, üçüncü yıl 435.794 TL.

## Hocanın Özellikle Vurguladığı Kısımlar

- Hoca sunumlar sırasında konu anlatmaz; grupları sırayla çağırır ve sonunda soru olup olmadığını sorar.
- Dinleyicilerin soru sormaması: hoca sunumlardan sonraki uzun sessizliklerin kimseye bir şey kazandırmadığını söyler.
- Finansman tutarlılığı: kekemelik projesinde öz kaynakların çok yüksek gösterilmesini ironik bir dille eleştirir ("para problem değil diyorsunuz").
- Bilimsel etik ve yasal uygunluk: e-eczane projesinde reçeteli ilacın çevrimiçi satışının yasak olduğu ortaya çıkınca, "izinleri almış gibi varsaydık" cevabına "Bilimsel Etik dersi" diye karşılık verir.
- Gider kalemlerinin gerçekçiliği: görme engelliler projesinde dinleyen bir öğrenci de yıllık işletme giderinin bu ölçekte bir uygulama için çok düşük göründüğünü, istihdam mı yoksa hizmet alımı mı yapılacağının net olmadığını sorar.
- Başarısızlık riskine cevap: daha önceki benzer girişimler duyulmadan kaybolduysa, bu projeyi neyin farklı kılacağı sorulmalıdır.

## Kısa Tekrar Notları

- Sonlu durum makinesi = durumlar + olaylar + eylemler + koşullar; durum geçiş diyagramında ok etiketi `event (attrs) [cond] / action`.
- Gerçek zamanlı olay işlemede veri bellekte tutulur, kalıcılık için periyodik olarak veritabanına yazılır.
- Kekemelik türleri: tekrar, uzatma, blok; terapi evreleri: kabul, duyarsızlaştırma, modifikasyon, stabilizasyon, koruma.
- Terapi başarısı ölçeklerle başta, 6. ve 12. ayda ölçülür; öz bildirime dayalı ölçüm yanıltıcı olabilir.
- Rakip analizi en iyi ölçüt × rakip tablosuyla verilir.
- Finansman kaynaklarının toplamı ihtiyaçla tutarlı ve gerçekçi olmalıdır.
- Yasal izin gerektiren bir iş fikrinde bu izin "alınmış varsayılarak" geçilemez; yasal ve etik uygunluk projenin parçasıdır.
- Kâra geçiş tablosu: satış gelirleri - işletme giderleri - amortisman = vergi öncesi kâr; vergi düşülüp amortisman geri eklenince net nakit akışı; işletme sermayesi ve sabit yatırım düşülünce kâra geçiş için net nakit akışı.

## Detaylı Açıklamalar

- **Süreç tasarımında sonlu durum makinesi.** Projenin fikri, iş birimlerinin (örneğin bankadaki kampanya ekiplerinin) yazılımcıya ihtiyaç duymadan bir diyagram üzerinde süreç tasarlayabilmesidir. Tasarlanan süreç State Machine Manager'a kaydedilir. Bankanın kendi sistemleri (uç birim sistemler) bir entegrasyon adaptörü üzerinden olayları gönderir; olaylar Apache Kafka'da kuyruğa alınır ve State Machine Manager'a iletilir. Her olay geldiğinde durum güncellenir; koşul sağlanırsa eylem çalışır ve sonuç yine uç birim sistemlere iletilir. Gerçek zamanlı dönüş için durum bilgisi bellekte (Apache Ignite) tutulur; bu nedenle her olayda veritabanı sorgusu beklenmez. Veri kaybını önlemek için bellek periyodik olarak PostgreSQL'e yazılır (ekrandan, 00:10:00).
- **Kekemelik terapisinde başarı ölçümü.** Slayttaki tabloda (ekrandan, 00:25:00) terapi öncesi, 6. ay ve 12. ay puanları ortalama (standart sapma) olarak verilir. Örneğin WASSP toplam puanı 99,1 (23,2) değerinden 6. ayda 77,3 (27,3), 12. ayda 79,5 (27,4) değerine iner (her iki karşılaştırmada $p < .001$); OASES-A toplam puanı 2,8 (0,6) → 2,4 (0,6) → 2,5 (0,7); HADS-A kaygı puanı 7,2 (3,9) → 5,8 (4,3) → 5,9 (3,7) ($p = .011$ ve $p = .026$). Sunum, bu ölçeklerin danışanın kendi beyanına dayandığını ve danışanın terapiden sıkılıp yanlış bilgi verebileceğini vurgular; uygulamanın amacı ölçümü daha nesnel hale getirmektir.
- **Rakip analizi tablosu.** Tablo (ekrandan, 00:30:00) beş sütundan oluşur: yerli rakip olarak dil ve konuşma terapistleri (300 TL/saat, randevulu), yerli bir diksiyon uygulaması (ücretsiz, her zaman ulaşılabilir, kekeleyenlere özel pratik yok), iki yabancı uygulama (1020 TL/yıl ve 105 TL/ay, Türkçe destek yok) ve proje çıktısı (200 TL/ay, 1200 TL/yıl, her zaman + randevulu). Proje çıktısı, kekemeliğe eşlik eden davranışların ve kaygı düzeyinin tespitinde 10/10, raporlamada 10/10 olarak kendini konumlar.
- **Görme engelliler projesinin kâra geçiş tablosu.** Tabloda (ekrandan, 01:10:00) satış gelirleri 240.000, 450.000 ve 765.000 TL; işletme giderleri 392.260, 310.420 ve 326.436 TL; amortisman her yıl 2.770 TL'dir. Vergi öncesi kâr -155.030, 136.810 ve 435.794 TL; %20 vergi sonrası kâr -155.030 (zarar yılında vergi yok), 109.448 ve 348.635,20 TL; amortisman geri eklenince net nakit akışı -152.260, 112.218 ve 351.405,20 TL olur. İşletme sermayesi ve ilk yıl 48.255 TL sabit yatırım düşüldüğünde kâra geçiş için net nakit akışı -233.203,33, 86.349,67 ve 324.202,20 TL; toplam net nakit akımı üçüncü yılda pozitife geçer (177.348,53 TL).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
