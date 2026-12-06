# Ders 11 Çalışma Özeti

## Genel Konular

- Ders biçimi: öğrenci girişim projesi sunumları
  - Bu derste konu anlatımı yapılmaz. Gruplar, TÜBİTAK 1512 girişimcilik destek başvurusu biçiminde hazırladıkları iş fikirlerini sunar (Zoom kaydı, slaytlar öğrencilerin ekran paylaşımından).
  - Sunumlarda ortak başlıklar: iş fikri ve çözdüğü sorun, mevcut çözümler ve rakipler, kullanılacak teknolojiler, iş paketleri ve zaman planı, hedef kitle ve pazarlama, maliyet ve finansman yapısı.
  - Bu derste beş sunum yapılır; sıradaki bir grup derse katılmadığı için atlanır.
- Sunum 1: İkinci el ürün alım-satım mobil uygulaması
  - Alıcıyla satıcıyı dijital bir platformda buluşturan, güvenli ödeme altyapısı olan bir Android/iOS uygulaması (ekrandan, 00:10:00).
  - Temel fikir emanet (bloke) ödeme: alıcının kartından ürün bedeli kadar bloke konur, para ürün teslim alınıp onaylanınca satıcıya geçer.
  - Satıcı ve alıcı akışları ayrı ayrı adımlandırılmıştır (ekrandan, 00:15:00 ve 00:20:00); iade durumunda ürün satıcıya geri gönderilir ve bloke kaldırılır.
  - Fikir olgunlaştırılırken rakip platformların ürün yöneticileriyle, bir ödeme altyapısı firmasıyla, UX/UI ve yazılım danışmanlarıyla görüşülerek kıyaslama (benchmarking) yapılmıştır.
  - Teknolojiler: Web API, Xamarin (tek kod tabanıyla iOS ve Android), Visual Studio 2019, SQL Server 2014, Entity Framework.
  - Proje planı beş ana bölümden oluşur (her biri yaklaşık 1-2 ay); toplam maliyet 334.405 TL olarak verilir.
- Sunum 2: Avatar üzerinde kıyafet deneme uygulaması
  - Kullanıcı beden ölçülerini girerek kendi avatarını oluşturur, ürünleri satın almadan önce avatarı üzerinde dener, kombin olarak tek tuşla satın alabilir.
  - Çözülen sorunlar: yanlış beden ve iadeler, ürünün mankende durduğu gibi durmaması, parçaların birbirine uyumunun ancak ürün eldeyken görülebilmesi.
  - Teknolojiler: Figma (arayüz), Swift (Apple platformu), Apple'ın artırılmış gerçeklik teknolojisi.
  - İş zaman grafiği: 10 iş paketi, Haziran 2022 - Ocak 2024 arası yaklaşık 20 ay (ekrandan, 00:30:00).
  - Yerli rakiplerde 3B karakter ve artırılmış gerçeklik özelliği olmadığı, pazarlamanın sosyal medya ağırlıklı yürütüleceği belirtilir.
- Sunum 3: Sensör ağı ve İHA ile orman yangınına otomatik müdahale
  - Mevcut yangın tespit yöntemleri: gözetleyici kuleleri, optik/termal kameralar, uydudan görüntüleme (ekrandan, 00:35:00). Ortak dezavantaj kör noktalar ve geç tespit.
  - Önerilen erken uyarı sistemi: ısı, nem ve CO ölçen sensör düğümleri; dört düğüm ve bir analiz makinesi bir küme (cluster) oluşturur; analiz makinesi eşik değerini kontrol eder ve en kısa yol üzerinden merkeze (sink) haber verir (ekrandan, 00:40:00).
  - Sensörlerin veri gönderme sıklığı mevsime göre ayarlanır (çevreye duyarlı model): enerji tüketimi yazın artar, kışın düşer; çevreyi dikkate almayan model ise yıl boyu sabittir.
  - Müdahale: termal kameralı ve yangın söndürme bombası taşıyan İHA'lar; hedef, müdahale süresini 12 dakikadan 6 dakikaya indirmek.
  - Plan: 9 ay, 6 iş paketi; hedef müşteri orman genel müdürlükleri; düzenek maliyeti 993 TL, satış fiyatı 5000 TL olarak planlanır.
- Sunum 4: Endüstri 4.0 ve akıllı tişörtle hasta takibi
  - Endüstri 1.0'dan 4.0'a geçiş özetlenir (ekrandan, 00:50:00); Endüstri 4.0 siber-fiziksel sistemler, nesnelerin interneti (IoT) ve ağlarla tanımlanır.
  - Giyilebilir teknoloji tanımı (ekrandan, 00:55:00); tişörtteki sensörlerden (sıcaklık, nem, kalp ritmi) gelen veri mikroişlemcide işlenir, IoT cihazıyla buluta ve veritabanına aktarılır.
  - Referans dışı değerler alarm üretir ve hemşire/doktora bildirim gider. Öne çıkan özellikler: farklı yerlerden izlenebilirlik, sağlık sorunlarının öngörülebilirliği, platform bağımsızlık (ekrandan, 01:00:00).
- Sunum 5: Otobüs firmaları için ek sefer planlama karar destek hizmeti
  - Karayolu yolcu taşımacılığında ek sefer planlaması bugün elle, birkaç gün önceden yapılır; önerilen sistem kapasite, geçmiş yolcu ve doluluk verilerini işleyerek bir ay sonrasını bile planlayabilir.
  - Ürün değil entegrasyon hizmeti: .NET Core, RESTful servisler, container/Docker, DevSecOps, OAuth, mesaj kuyruğu (ekrandan, 01:05:00).
  - Kişisel veri işlenmez; yalnız kapasite ve toplam yolcu bilgileri kullanılır.
  - Finansman: ihtiyaç 575.191 TL = başlangıç yatırımı 75.191 TL + kuruluş sermayesi 500.000 TL; karşılanması 340.000 TL 1512 hibesi + 235.191 TL özsermaye (ekrandan, 01:15:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Bu derste hoca konu anlatmaz; yalnız sunumları sırayla çağırır.
- Proje adının anlaşılır olması
  - Hoca ilk sunumdan sonra uygulamanın adındaki "sözde" kelimesinin neden seçildiğini sorar ve adı tuhaf bulduğunu söyler; adın, projenin "farazi" olduğu gibi yanlış bir anlam taşıyıp taşımadığını anlamaya çalışır (00:23:43).
  - Grup, "sözde ikinci el" ifadesinin "ikinci el ama birinci el kalitesinde" anlamında mecazi kullanıldığını açıklar.
  - Çıkarılacak ders: bir girişim projesinin adı dinleyiciye açıklama gerektirmeden doğru anlamı vermelidir.

## Kısa Tekrar Notları

- Girişim (1512 türü) sunumunun tipik bölümleri: sorun ve iş fikri, mevcut çözümler ve rakipler, teknoloji, iş paketleri ve zaman planı, ekip, hedef pazar ve pazarlama, maliyet ve finansman.
- Emanet ödeme: ürün bedeli alıcı onaylayana kadar bloke tutulur; iade olursa bloke kaldırılır.
- Kümeli sensör ağı: düğümler yalnız ölçer, küme başı (analiz makinesi) eşik kontrolü ve haberleşmeyi yapar; bu, ağ trafiğini azaltır ve görevleri soyutlar.
- Çevreye duyarlı veri gönderme sıklığı enerji tasarrufu sağlar.
- Endüstri 4.0: siber-fiziksel sistemler, IoT, ağlar; giyilebilir teknoloji: kablosuz veri gönderen akıllı giysi ve cihazlar.
- Finansman tablosunda ihtiyaç = başlangıç yatırımı + kuruluş sermayesi; karşılama = hibe + özsermaye.

## Detaylı Açıklamalar

- **İkinci el uygulamasının iş akışı.** Satıcı uygulamayı yükleyip kayıt olur, ürününü özellikleriyle girer ve önizledikten sonra yayınlar. Bir alıcı satın alma başlattığında satıcıya SMS/e-posta bildirimi gider; satıcı ürünün hâlâ elinde olup olmadığını onaylar. Onaylarsa anlaşmalı kargo firmasına teslim eder, onaylamazsa alıcı bilgilendirilir ve bloke kaldırılır. Alıcı ürünü aldıktan sonra 7 gün içinde onay verir; 7 gün içinde onay vermezse otomatik onay verilir ve para satıcıya geçer. Alıcı reddederse sebebiyle birlikte satıcıya bildirim gider, ürün satıcıya kargolanır ve satıcı teslim aldığını onaylayınca bloke kaldırılır (ekrandan, 00:15:00 ve 00:20:00).
- **İkinci el uygulamasının maliyet dağılımı.** Toplam maliyet 334.405 TL; payları personel %45,6, alet-teçhizat-yazılım-yayın %23,4, malzeme %16,1, genel giderler %14,4 olarak söylenir.
  - Ders sonrası not: Söylenen yüzdelerin toplamı %99,5'tir; aradaki fark büyük olasılıkla yuvarlamadan kaynaklanır.
- **Avatar uygulamasının iş planı.** Uygulama iki girişimci ile bir yazılım firmasının iş birliğiyle (iki tasarımcı, üç yazılım geliştirici, iki test uzmanı) yürütülecektir. İş paketleri sırasıyla proje dokümantasyonu, görsel ve arayüz tasarımı, kodlama ve artırılmış gerçeklik entegrasyonu, demo uygulama, testler, test sonuçlarına göre revizyon, tedarikçi/üretici/marka görüşmeleri, son kullanıcı testleri, reklam kampanyaları ve App Store'da yayın şeklindedir (ekrandan, 00:30:00).
- **Yangın erken uyarı sisteminin yapısı.** Mavi noktalar sensör düğümleri, kırmızı noktalar küme başı olan analiz makineleridir. Yangını algılayan düğüm kendi küme başına haber verir; küme başları arasında en kısa yol algoritmasıyla merkeze ulaşılır. Düğümler doğrudan merkeze de gönderebilirdi; kümeleme ağ trafiğini azaltır ve ölçme ile karar verme görevlerini ayırır (soyutlama). Prototipte sensör değerleri bir LCD ekranda gösterilir; CO sensörü sonradan eklenecektir. Enerji grafiğinde çevreye duyarlı modelin tüketimi Ağustos civarında tepe yapar, kış aylarında düşer; çevreyi dikkate almayan modelde ise yıl boyunca yaklaşık sabittir (ekrandan, 00:40:00).
- **Yangın projesinin iş paketleri.** Sensör düğümlerinin kurulması ve tedarikçi ilişkileri (ilk 2 ay), sensörlerle analiz makinesinin haberleşmesi, analiz makinesiyle merkezin haberleşmesi, yangın konum bilgisinin merkeze iletilmesi, İHA'lara konum ve söndürme emri verilmesi, son 3 ay pazarlama. Gelir modeli ürün satışı; hedef pazar küresel ısınmayla artan yangınlar; İHA'lar şirket bünyesinde üretilmeyip dışarıdan alınacaktır (ekrandan, 00:45:00).
- **Akıllı tişört sisteminin işleyişi.** Sensörlerden gelen analog/dijital veriler mikroişlemcideki yazılımla değerlendirilir; her hastaya farklı tanı ve eşikler uygulanabildiği için yazılımın önemi artar. Veriler IoT cihazıyla buluta ve veritabanına anlık ya da belirli aralıklarla (ör. günde üç kez tansiyon) kaydedilir. Kritik seviyede (sunumda örnek eşik olarak 36 derecenin üstü verilir) ilgili hemşire ya da doktora bildirim gider. Kayıtlı geçmiş veriler bir hastalığın erken fark edilmesine yardım eder.
  - Ders sonrası not: Sunumda 36 derecenin üstü kritik seviye olarak örneklenir; normal vücut sıcaklığı yaklaşık 36,5-37,5 °C olduğu için ateş eşiği büyük olasılıkla daha yüksek (ör. 38 °C) seçilmelidir.
- **Ek sefer karar destek hizmeti.** Müşteri firmadan alınan kapasite, geçmiş yolcu ve doluluk verileri, hafta sonu ve bayram gibi özel günlerle birlikte servis katmanındaki karar destek algoritmasına alınır; sunumdaki örnekte doluluk %65 ve üzerindeyse ek sefer önerisi üretilir ve bildirim, SMS, e-posta ya da raporla müşteriye iletilir. Mesaj kuyruğuyla asenkron çalışma, bir servis kapalıyken bile işlemin kaybolmamasını sağlar. Maliyeti düşük tutmak için sanal ofis ve açık kaynak yazılım kullanılacak, gelir modeli olarak hizmet tabanlı (service oriented) yaklaşım seçilmiştir. Finansal grafikte ikinci yıl nakit azalır, üçüncü yılda dört firmayla anlaşılarak yaklaşık 2,73 milyon TL kâr öngörülür.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
