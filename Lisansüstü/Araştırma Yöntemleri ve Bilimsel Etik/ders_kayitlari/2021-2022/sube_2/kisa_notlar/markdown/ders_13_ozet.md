# Ders 13 Çalışma Özeti

## Genel Konular

- Ders biçimi: öğrenci girişim projesi sunumları
  - Bu derste konu anlatımı yapılmaz. Gruplar, TÜBİTAK girişimcilik destek başvurusu biçiminde hazırladıkları iş planlarını sunar (Zoom kaydı, slaytlar öğrencilerin ekran paylaşımından). Bir grubun kapak slaytında "Teknogirişim Sermaye Desteği Programı İş Planı Sunu" başlığı görünür (ekrandan, 00:15:00).
  - Sunumlarda ortak başlıklar: iş fikri ve çözdüğü sorun, yöntem ve teknoloji, iş-zaman grafiği, ekip ve roller, rakip karşılaştırması, pazarlama ve gelir modeli, maliyet ve finansman yapısı.
  - Bu derste beş grup sunum yapar; her sunumdan sonra soru istenir, ama soru gelmez.
- Sunum 1: Dijital sanat eğitimi ve eser satışı mobil uygulaması
  - Sanatseverler bir eğitmen rehberliğinde resim tekniklerini video eğitimlerle adım adım öğrenir; ortaya çıkan eserler dijital ortama aktarılıp satışa (isteğe bağlı açık artırmayla) sunulur (ekrandan, 00:05:00).
  - Eğitim videolarına erişim kademelidir: her eğitim tamamlandıkça kullanıcı bir kademe ilerler.
  - Yüklenen görsellerde piksel, renk uyumu ve geçişler kontrol edilerek orijinallik denetimi yapılması, bunun için yapay zekâ/makine öğrenmesi kullanılması planlanır.
  - Teknolojiler: iOS için Xcode ortamında SwiftUI, Android için Kotlin ile Android Studio; veri saklama için SQL tabanlı bir çözüm ya da Realm, UserDefaults gibi yerel depolama. <!-- BELİRSİZ: Altyazıda "kod dindiliyle" ve "Ryan" geçiyor; Kotlin ve Realm olarak yorumlandı. -->
  - İş-zaman grafiği 4 aylıktır (Mayıs-Ağustos 2022): video ve uygulama hazırlığı (1 ay), hazırlıkların ve analizin bitirilmesi (2 ay), sanat uzmanları ile yazılımcıların ortak çalışmasıyla uygulama ve testler (1 ay) (ekrandan, 00:10:00).
  - Rakip karşılaştırması: Coursera ve Udemy'de eğitim videosu vardır, ama eserin doğrulanması ya da orijinallik kontrolü yoktur.
- Sunum 2: Teknelerde jeneratör yerine solar panel ("Denizde Yeşil Enerji")
  - Fikir: teknelerde enerji için kullanılan jeneratörün yerine solar panel; avantajlar maliyet tasarrufu, bakım gerektirmemesi, sessiz çalışması ve çevreye daha az zarar vermesi.
  - Yenilik: panelin taşıyıcı iskeleti (rollbar) her tekne için ayrı tasarlanıp üretilmek yerine 205, 330 ve 450 W'lık panellere göre önceden üretilmiş üç tip (A, B, C) olarak hazırlanır ve kurulum kılavuzuyla müşteriye kargolanır; müşteri montajı kendisi yapar.
  - Gerekli malzeme: solar panel, solar kablo, MPPT regülatör, su geçirmez konnektör, sigorta, rollbar.
  - Karşılaştırma: 3,5 kW'lık bir jeneratör düzenli bakım ister ve 7 m çevresinde yaklaşık 54 dB gürültü yapar; sunuma göre jeneratörün maliyeti solar panel sisteminin yaklaşık 6 katıdır.
  - Enerji hesabı formülü (ekrandan, 00:20:00): $E = A \cdot r \cdot H \cdot PR$.
  - Rollbar tasarımında kullanılacak bölgenin koşullarına (rüzgâr, güneş) göre mukavemet hesabı yapılır; üretim teknik resimle fason yaptırılır.
- Sunum 3: Doğa tatili rezervasyon uygulaması ("Tatilim Doğada")
  - Çıkış noktası güvenli rezervasyon: kart bilgilerinin güvenliği, tarih değişikliği, ek ücret, iptal hakkı, aracının güvenilirliği gibi kullanıcı kaygılarını gidermek.
  - Fark: yalnız konaklama değil, çevredeki turistik yerlere harita üzerinden seçilebilen transfer ve gezi hizmeti.
  - Teknolojiler: Flutter (Android ve iOS için tek kod tabanı), React.js (web ön yüz), Oracle (veritabanı), Spring Boot (arka uç servisleri) (ekrandan, 00:30:00).
  - Plan yaklaşık 9 ay (ilk 3 ay kurulum ve analiz); maliyet birinci çeyrek 124.250 TL, ikinci çeyrek 157.250 TL, toplam 281.500 TL.
- Sunum 4: Ziyaretçi yönetim sistemi
  - Sorun: plazaya gelen ziyaretçi resepsiyon, şirket sekreteri ve ziyaret edilecek çalışan arasında 6 adımlı bir onay zinciriyle içeri alınır (ekrandan, 00:35:00); bu zincir zaman kaybı, verimsizlik, dikkat dağınıklığı ve önemli ziyaretlerde prestij kaybı yaratır.
  - Çözüm üç bileşenlidir: resepsiyondaki tablet uygulaması ve giriş kartı yazıcısı (ziyaretçi tarafı), çalışanların iOS/Android uygulaması (çalışan tarafı), şirket yönetim paneli (raporlama, istatistik, çalışan ekleme/silme).
  - Ziyaretçi akışı: tablette kayıt (bir kez kaydolan kişinin bilgileri başka firmada otomatik dolar), gizlilik sözleşmesi imzalama, fotoğraf çekme, ziyaret edilecek kişiye bildirim, onay, giriş kartının yazdırılması (ekrandan, 00:40:00).
  - Çalışan tarafı: ziyaretçi ön kaydı ve davetiye gönderme; bildirim tercihleri (SMS, push, web push, Slack, arama) (ekrandan, 00:45:00).
  - Gelir modeli üç kademelidir: ücretsiz basit (en çok 20 çalışan, yalnız e-posta bildirimi), aylık ücretli standart (gizlilik sözleşmesi, kart yazdırma, tüm bildirim türleri, sınırsız çalışan), premium (özel istekler, ayrıntılı raporlama, öncelikli destek).
  - Rakipler: resepsiyon görevlisinin kullandığı daha pahalı ve hantal sistemler; yurt dışında benzer bir ürünün (Envoy) yatırım aldığı belirtilir (ekrandan, 00:50:00).
- Sunum 5: Akıllı trafik ışıkları
  - Sorun: süreye dayalı sabit sinyalizasyon, karşı yol doluyken de yeşil yaktığı için kavşak ortasında araç yığılmasına ve yayaların geçememesine yol açar (ekrandan, 00:55:00).
  - Çözüm: kavşak kameralarından gerçek zamanlı nesne algılama; karşı yol doluysa sinyalizasyona müdahale edilip araçların kavşağa girmesi engellenir (trafik polisinin yaptığı işin otomatikleştirilmesi).
  - Algoritma: YOLO (You Only Look Once) (ekrandan, 01:00:00).
  - Donanım: IP kamera, muhafaza kutusu, Raspberry Pi; plan 1 yıl (4 ay yazılım, 3 ay tedarik, 3 ay uygulama, 2 ay denetim); ilk yıl 78, ikinci yıl 156 nokta hedeflenir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bu derste hoca konu anlatmaz; yalnız grupları sırayla çağırır ve her sunumdan sonra soru olup olmadığını sorar.
- Sunumlar, önceki derslerde işlenen proje önerisi/iş planı bölümlerinin (sorun tanımı, yöntem, iş-zaman çizelgesi, maliyet ve finansman, rakip analizi) uygulamalı örnekleridir.

## Kısa Tekrar Notları

- Girişim destek başvurusunun tipik bölümleri: iş fikri ve sorun, yöntem ve teknoloji, iş-zaman grafiği, ekip, rakipler, pazarlama/gelir modeli, maliyet ve finansman.
- Solar panel enerji formülü: $E = A \cdot r \cdot H \cdot PR$; $PR$ kayıp katsayısıdır, 0,5-0,9 arası, varsayılan 0,75.
- Kademeli (freemium) gelir modeli: ücretsiz temel paket + ücretli standart + premium.
- YOLO tek aşamalı bir nesne algılayıcıdır: algılama ve sınıflandırma tek ağ geçişinde yapıldığı için gerçek zamanlı çalışabilir.
- İki aşamalı algılayıcılarda önce bölge bulunur, sonra sınıflandırılır; bu yüzden daha yavaştır.
- Finansman tablosu: toplam ihtiyaç = başlangıç yatırımı + işletme sermayesi; karşılama = hibe + öz kaynak + kredi.

## Detaylı Açıklamalar

- **Solar panelle enerji hesabı.** Sunumda tekneye uygun panelin seçimi için örnek hesap yöntemi verilir (ekrandan, 00:20:00):
  - $E = A \cdot r \cdot H \cdot PR$
  - $E$: enerji (kWh); $A$: toplam panel alanı (m²); $r$: panel verimi (%); $H$: eğimli panellere düşen yıllık ortalama güneş ışınımı (gölgelenme dahil değil); $PR$: performans oranı, kayıplar için katsayı (0,5 ile 0,9 arası, varsayılan 0,75).
  - Kullanılacak panel türü kristal silisyumdur (crystalline silicon) ve panel açısı optimize eğimdir (optimize slope). Paneller, satış yapılacak bölgelerin aylara göre güneş potansiyeline (1 kW başına düşen ışınım) göre seçilir; hesap sonunda aylara göre toplam üretilecek elektrik enerjisi bulunur.
  - Müşterinin ihtiyacı belirlenirken teknedeki cihazlar (buzdolabı, çamaşır makinesi vb.) ve ne sıklıkla çalıştıkları ile mevcut akü bilinmelidir; ihtiyaç ve panel bilinince uygun rollbar grubu seçilir.
- **Sunum 2'nin maliyet ve finansmanı.** Dönemsel tahmini maliyet (personel, malzeme, teçhizat, hizmet, genel gider) toplamı 339.780 TL olarak verilir. Şirket kurulumu için toplam ihtiyaç 586.330 TL, başlangıç yatırımı 250.460 TL söylenir; destek programının verebileceği en yüksek tutarın 336.330 TL olduğu, kalanının (250.000 TL) birikim ve krediyle karşılanacağı belirtilir. İlk iki yıl kâr edilemeyeceği, üçüncü yıl kâra geçileceği öngörülür.
  - <!-- BELİRSİZ: İşletme sermayesi altyazıda "252.344.000 TL" diye geçiyor; bu, Whisper bozması olmalı. 586.330 − 250.460 = 335.870 TL olurdu; doğru değer kareden doğrulanamadı. -->
- **Ziyaretçi yönetim sistemi.** Mevcut süreçte (ekrandan, 00:35:00) ziyaretçi resepsiyona gelir (1), resepsiyon şirket sekreterini arar (2), sekreter ilgili çalışana sorar (3), çalışan onaylar (4), sekreter resepsiyona bildirir (5), resepsiyon ziyaretçiye kartını verip yönlendirir (6). Önerilen sistemde ziyaretçi doğrudan ziyaret edeceği kişiyi seçip bildirim gönderdiği için aradaki iki halka kalkar. Gizlilik sözleşmesi seçeneği, şirket içinde görüntülenmesi istenmeyen cihaz ya da belgeler olduğunda ziyaretçiye fotoğraf/video çekmeyeceğine dair onay verdirmek için düşünülmüştür. Finansman: başlangıç yatırımı ve işletme sermayesi toplam 476.338 TL; 200.000 TL hibe, 50.000 TL öz kaynak, 250.000 TL kredi planlanır. İş-zaman grafiği: kuruluş 1 ay, gereksinim analizi 1 ay, arka uç 3 ay, mobil uygulama ve yönetim paneli 5 ay, son aşama 3 ay; toplam 15 ay söylenir.
  - Ders sonrası not: Söylenen kaynakların toplamı 500.000 TL'dir, belirtilen ihtiyaçtan (476.338 TL) büyüktür; aradaki fark büyük olasılıkla yedek pay ya da yuvarlamadır. Söylenen sürelerin toplamı da 13 aydır; 15 aya tamamlayan bir aşama altyazıda büyük olasılıkla kesilmiştir.
- **YOLO ile gerçek zamanlı nesne algılama.** Sunumdaki açıklamaya göre diğer nesne algılama yöntemlerinde görüntü önce işlenir, sonra sınıflandırma için ayrı bir aşamaya girer; bu iki aşamalı yapı gerçek zamanlı çalışmayı zorlaştırır. YOLO'da tek bir ağ, görüntüyü tek seferde işleyerek hem nesnenin yerini hem sınıfını verir. Görüntü ızgaralara bölünür; her ızgara kendi alanında nesne olup olmadığını ve nesnenin merkez noktasının kendi alanına düşüp düşmediğini kontrol eder. Merkez noktası kendisine düşen ızgara nesnenin sınıfını, yüksekliğini ve genişliğini bulup çevresine sınırlayıcı kutu (bounding box) çizer (ekrandan, 01:00:00). Slayttaki grafiklerde MS COCO veri setinde YOLOv4'ün, YOLOv3 ve EfficientDet gibi yöntemlere göre aynı FPS'te daha yüksek AP verdiği gösterilir; sunuma göre sürüm 2'den sonra çıkan YOLOv3 ve YOLOv4 bu alanda çok başarılıdır. Sunumda tanıtım amaçlı kısa bir video demo da gösterilir.
- **Akıllı trafik ışığının uygulama planı.** Mevcut kameraların açısı uygunsa yazılım onlara entegre edilecek, değilse İstanbul'un 39 ilçesine ikişer olmak üzere 78 yeni kamera alınacaktır. Hazır nesne algılama yazılımı gömülü kameralar da piyasada vardır; ya böyle bir kamera alınır ya da sıradan bir kameranın görüntüsü işlenir. Denetim aşamasında belediye ekipleriyle kavşaklar analiz edilir; yoğun saatlerde (iş çıkışı, hafta sonu, büyük etkinlikler) test için ek personel istenir. Birim maliyet IP kamera 27 dolar, muhafaza kutusu 10 dolar, Raspberry Pi 35 dolar (toplam 72 dolar) olarak verilir; ilk yıl sonunda 78 sistemle 156.000 TL ciro hedeflenir (sistem başına 2.000 TL).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
