# Ders 12 Çalışma Özeti

## Genel Konular

- Ders biçimi: öğrenci girişim projesi sunumları
  - Bu derste konu anlatımı yapılmaz. Gruplar, TÜBİTAK destek başvurusu biçiminde hazırladıkları iş fikirlerini sunar (Zoom kaydı; slaytlar öğrencilerin ekran paylaşımından, bazı slaytlarda TÜBİTAK logosu yer alır).
  - Bu derste beş sunum yapılır. Her sunumun ardından soru sorulup sorulmayacağı sorulur; bu derste soru gelmez.
  - Sunumlarda ortak başlıklar: sorun ve ihtiyaç, iş fikri ve teknolojik doğrulama, kullanım alanları ve hedef kitle, rakip analizi, kullanılacak teknolojiler, iş paketleri ve zaman planı, gelir modeli, bütçe ve getiri tahmini.
- Sunum 1: Yapay zekâ destekli akıllı priz (IoT, akıllı ev)
  - Nesnelerin interneti (IoT), fiziksel nesnelerin birbirleriyle ya da daha büyük sistemlerle bağlantılı olduğu iletişim ağı olarak tanımlanır; bunun için bir nesne ve onun internete bağlanabilmesi gerekir.
  - Sorun: evde yokken açık kalan kahve makinesi, klima, ütü ya da ampul can, mal, ekonomik ve çevresel kayıplara yol açabilir; akıllı ev ürünleri ise pahalıdır.
  - Fikir: neredeyse bütün elektrikli cihazlar enerjiyi prizden aldığı için priz ile cihaz arasına konan akıllı bir aparat birçok ihtiyaca cevap verebilir.
  - Sistem (ekrandan, 00:10:00): modem üzerinden internete erişen bir akıllı priz ve bütün kural ve yapay zekâ işlemlerinin yapılacağı bulut yapısı; bulut Türkiye'deki veri merkezlerinde barındırılacak; kurallar, ayarlar, eşleştirme, veri analizi ve kural önerileri internet erişimi olan herhangi bir mobil cihazdan yönetilecek.
  - Ürün üzerinde eşleşme butonu, cihaz kimliği ve bulut bağlantı bilgisi bulunur; Wi-Fi ile eşleştirildikten sonra buluta otomatik bağlanır, arada ağ geçidine (gateway) ihtiyaç duymaz.
  - Rakip karşılaştırması (ekrandan, 00:15:00): Vestel, Arçelik, Samsung, Xiaomi ve proje çıktısı; menşei, akıllı priz olma, akım koruması, yapay zekâ, web üzerinden yönetim, doğrudan bulut bağlantısı ve maliyet ölçütleriyle karşılaştırılır.
  - Plan: toplam 12 ay; cihaz geliştirme ve prototipleme yaklaşık 10 ay, tasarım ve iyileştirme 2 ay.
- Sunum 2: Sanal gerçeklikle sanal gezinti hizmeti (sosyal girişim)
  - Fikir (ekrandan, 00:20:00): seyahat etme ya da bir yeri gezme imkânı olmayan kişilere, gönüllülerin 720 derece VR kameralarla kaydettiği görüntüleri sanal gerçeklik gözlükleriyle izletmek.
  - Hedef kitle: yatağa bağımlı hastalar, huzurevinde yaşayanlar, yetiştirme yurdundaki çocuklar, maddi ya da zaman kısıtı nedeniyle seyahat edemeyenler.
  - VR kullanım alanları: eğitim (pilotluk, kaptanlık gibi riskli becerilerin risksiz denenmesi), sağlık (cerrahi eğitim), mimarlık ve inşaat (yapılmadan önce gösterim, ön satış), kültür ve turizm (3B müze gezintisi), eğlence (oyun, film). Örnek olarak Havelsan'ın VR tabanlı paraşüt simülatörü gösterilir (ekrandan, 00:25:00).
  - Rakipler: VR oyun merkezleri (fiziksel olarak gitmek gerekir), önceden kaydedilmiş görüntü sunan bir ABD şirketi, Google'ın araçla kaydedilmiş görüntüleri (yürüme hissi vermez, kapalı alanlara giremez), sabit 3B müze gezintileri.
  - Gelir modeli (ekrandan, 00:30:00): izleme ücreti, görüntülerdeki reklam afişleri, fizik ve psikolojik tedavi gibi alanlardan başlayarak sağlık sektörüne toplu hizmet, gözlük ve kameralar üzerine reklam giydirme.
  - Sürdürülebilirlik: aynı cihazlar birçok müşteri için kullanılır, kayıtlı görüntü arşivi büyüdükçe yeni kayıt ihtiyacı azalır; maliyet yıllar içinde düşer.
- Sunum 3: IoT ile akıllı ev otomasyon sistemi kurulumu
  - Ev otomasyonu (ekrandan, 00:35:00): elektronik ve bilgi teknolojisini birleştirerek sıcaklık ayarı, garaj kapısı, merkezi kilitleme gibi günlük ev görevlerini otomatikleştirme; amaç enerji verimliliği, güvenlik ve eğlence.
  - Tanımlar: IoT, akıllı cihaz (IoT teknolojisi kullanan, uzaktan izlenip kontrol edilebilen cihaz), akıllı ev (mobil uygulamaya bağlı IoT cihazları içeren ev).
  - Avantajlar: güvenlik (hareket sensörü, akıllı kilit, duman ve karbon monoksit dedektörü), enerji verimliliği (zamanlanmış kapanma, tüketim ve su kaçağı takibi), konfor, kolaylık.
  - Müşteri gereksinimlerini belirlemek için dört toplantı: müşteriyle gereksinim görüşmesi, ekip içi sorun tanımı, müşteriyle risk ve müzakere toplantısı, ekip içi aşama planlama toplantısı.
  - Gereksinim tablosu (ekrandan, 00:40:00): cihazların uyumluluğu (çok yüksek öncelik), kolay kontrol edilebilirlik (yüksek), güvenlik ve güç (çok yüksek); her biri için tanım ve iş üzerindeki etki verilir.
  - Maliyeti düşürmek için açık kaynak yazılım ve Raspberry Pi, Arduino gibi kartlar önerilir.
- Sunum 4: "Simple" sağlıklı yaşam mobil uygulaması
  - Diyetisyen eşliğinde beslenme danışmanlığı, kişisel antrenörle spor eğitimi, psikolojik danışmanlık; ek olarak sosyal akış ve aktivite grupları.
  - Motivasyon: pandemi sonrası egzersiz, beslenme ve sosyal medya kullanım isteğindeki artışı gösteren bir anket araştırmasına dayanır.
  - Teknoloji: Android için Kotlin, iOS için Swift, SQL ve NoSQL veritabanı, Xcode ve VS Code, tasarım için Figma.
  - Başarı kriterleri (ekrandan, 00:50:00): 100K üzeri indirme, mağaza puanının 4+ olması, uygulamada en az 30 dk geçirme ve sosyal akışın aktif kullanımı, hizmetlerin periyodik yeniden alınması, danışmanlık seanslarının 30 dakikadan önce terk edilmemesi, yoğun trafikte %99 oranında erişim sıkıntısı ve veri kaybı olmaması.
  - Bütçe: personel 234.000 TL, alet-teçhizat 56.334 TL, hizmet alımı 40.000 TL, genel gider 5.000 TL; toplam 335.334 TL.
- Sunum 5: "Hezarfen" uçak bakım, onarım ve yönetim yazılımı
  - Web tabanlı bakım-onarım-yönetim yazılımının mobil platformlarda, dijital imza, e-doküman ve elektronik tahtalar (e-board) üzerinde kâğıtsız çalışması hedeflenir (ekrandan, 01:05:00).
  - Modüller: mühendislik yönetimi, risk yönetimi, hat bakım, ikmal ve envanter, bakım planlama, ekip yönetimi, kalite kontrol, mobil ve kiosk, finans.
  - Mobil bileşenler (ekrandan, 01:00:00): kâğıtsız bakım, e-doküman (dijital imza, mühür basımı), cross-platform (iOS/Android, çevrim dışı destek, anlık bildirim), envanter operasyonları.
  - Hedef pazar: ABD %35, Avrupa %26, Asya-Pasifik %17, diğerleri %22; hedef bu son dilimdeki havayolu ve kargo şirketleri.
  - Araç ve yöntemler (ekrandan, 01:10:00): Ionic Framework, RESTful web sunucusu, Apache Flume, WebSocket, e-board ile haberleşme için bir daemon, Bluetooth cihaz yöneticisi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bu derste hoca konu anlatmaz ve sunumlar hakkında yorum yapmaz; yalnız grupları sırayla çağırır ve her sunumdan sonra soru olup olmadığını sorar.

## Kısa Tekrar Notları

- Girişim sunumunun tipik akışı: sorun/ihtiyaç, iş fikri, teknolojik yapılabilirlik, kullanım alanı ve hedef kitle, rakip analizi, teknoloji ve yöntem, iş paketleri ve süre, gelir modeli, bütçe.
- Rakip analizi en okunur biçimde ölçüt × rakip tablosuyla verilir (akıllı priz sunumundaki gibi).
- Gereksinimler tanım, öncelik ve iş üzerindeki etkiyle birlikte tablolanabilir.
- Başarı kriterleri ölçülebilir olmalıdır: indirme sayısı, puan, kullanım süresi, erişilebilirlik oranı gibi.
- Bütçe kalemleri: personel, alet-teçhizat-yazılım, hizmet alımı, genel giderler; toplamın kalemlerle tutarlı olması gerekir.

## Detaylı Açıklamalar

- **Akıllı priz projesinin rakip tablosu.** Tablo (ekrandan, 00:15:00) şöyledir: menşei Vestel ve Arçelik için yerli, Samsung için Güney Kore, Xiaomi için Çin, proje çıktısı için yerli. Akıllı priz: Vestel değil, diğerleri evet. Akım koruması: Vestel ve Arçelik için bilgi yok, Samsung yok, Xiaomi ve proje var. Yapay zekâ: Vestel, Arçelik, Samsung yok; Xiaomi düşük oranda; proje yüksek. Web üzerinden yönetim ve doğrudan bulut bağlantısı yalnız Xiaomi'de (bulut bağlantısı bazı modellerde) ve projede var. Maliyet: Vestel orta, Arçelik yüksek, Samsung çok yüksek, Xiaomi yüksek, proje orta. Akım korumasının eklenme gerekçesi Türkiye'de elektriğin sık gidip gelmesidir.
- **Akıllı priz projesinin gelir modeli.** Cihaz bazlı fiyatlandırma yapılır; bulut erişimi ürün fiyatına dahildir ve 5 yıl desteklenir. İlk yıl 500 müşteri ve 99 TL satış fiyatıyla yaklaşık 49.500 TL ciro öngörülür; enflasyon ve ithal bileşenler nedeniyle fiyatın dördüncü yılın sonunda 200 TL'ye çıkması beklenir. Sunumda verilen pazar verileri: IoT pazar gelirinin 2017'de 100 milyar dolardan 2019'da 212 milyar dolara çıktığı, 2025 için 1,6 trilyon dolar beklendiği söylenir.
- **VR projesinin zaman planı.** İş fikrinin yaklaşık iki yıl içinde <!-- BELİRSİZ: süre altyazıda bozuk ("ikisinin içerisinde"); 20. ay ifadesinden iki yıl olduğu düşünüldü --> hayata geçirilmesi beklenir; marka adı ve logo, ofis, malzeme ve personel temini, bulut ortamı, mobil uygulama, kargo firması ve paketleme, partner ve yatırım araştırması ve reklam çalışmaları bu süreye dağıtılır; hizmetin 20. ay civarında kullanılmaya başlanması planlanır.
- **Akıllı ev projesinin gereksinim tablosu.** Cihazların uyumluluğu: cihazlar birbirleriyle ve piyasadaki diğer önemli ürünlerle uyumlu olmalıdır; öncelik çok yüksek; uyumluluk için aynı marka ve satıcının ürünlerini almak gerekir. Kolay kontrol: sistem merkezi uzaktan kumanda ya da akıllı telefon uygulamasıyla kolayca kontrol edilebilmelidir; öncelik yüksek; kullanılan cihazların API'si ile özel bir program tasarlamak gerekir. Güvenlik ve güç: cihazlar hasara ve teknolojik ihlallere karşı yeterince güçlü olmalıdır; öncelik çok yüksek; önceki gereksinimlerde zaten dikkate alındığı için iş üzerindeki etkisi azdır (ekrandan, 00:40:00).
- **Simple uygulamasının iş modeli ve bütçesi.** Alanında uzman kişiler (psikolog, diyetisyen, antrenör) platforma katılır ve hizmet başlıkları altında kategorilendirilir; kullanıcıya basit sorular sorularak ihtiyacına uygun uzmanla eşleştirilir. Yazılım ve UX geliştirme 4 ay, testler 3 ay, danışmanlık anlaşmaları ve pazarlama son 2 ay olarak planlanır. Bütçe kalemlerinin toplamı 234.000 + 56.334 + 40.000 + 5.000 = 335.334 TL'dir ve sunumda söylenen toplamla tutarlıdır.
- **Hezarfen'in kâğıtsız bakım ve iş akışı.** Geleneksel bakımda teknisyen iş kartlarını basılı alır, uçağın başında sırayla uygular ve yetkili mührünü kâğıda basar; bu kâğıt israfı ve adam-saat kaybı yaratır. Mobil uygulamada iş emri, ekip takibi ve malzeme talebi doğrudan tabletten yapılır; mührün onaylı dijital kopyası e-dokümana basılır. Hangarın internet çekmeyen yerlerinde uygulama çevrim dışı çalışır, bağlantı gelince yerel veriler canlı sisteme aktarılır. İş akışında planlamacı, teknisyen, depo sorumlusu ve süpervizör rolleri vardır: teknisyenin malzeme talebi depo sorumlusuna gider; malzeme yoksa satın almaya iletilir ya da alternatif malzeme önerilir. Mobil sunucu anlık bildirimleri veritabanı sunucusuna, uygulama sunucusu da aynı veritabanı üzerinden bütün rollere anlık durumu iletir; e-board'lar yöneticilere genel görünüm sağlar.
- **Hezarfen'in getiri tahmini.** Ortalama satış bedeli 2.300.000 TL, ortalama proje maliyeti 1 milyon TL varsayılır. İlk yıl bir kargo ve bir yolcu havayoluyla anlaşma ve yaklaşık 3 milyon TL ciro, üçüncü yılın sonunda 13 müşteri ve 35.750.000 TL ciro öngörülür.
  - Ders sonrası not: 2 müşteri × 2,3 milyon TL = 4,6 milyon TL eder; sunumda ilk müşterilere indirim uygulanacağı söylendiği için 3 milyon TL'lik ciro büyük olasılıkla bu indirimi yansıtır. 13 × 2,3 milyon TL = 29,9 milyon TL ettiğinden 35,75 milyon TL'lik ciro büyük olasılıkla bakım/destek gelirlerini ya da fiyat artışını da içerir; sunumda bu ayrıntı verilmez.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
