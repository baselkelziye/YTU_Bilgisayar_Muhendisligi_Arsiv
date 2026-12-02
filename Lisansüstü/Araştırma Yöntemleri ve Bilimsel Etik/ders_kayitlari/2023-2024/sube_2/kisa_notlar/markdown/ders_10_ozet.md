# Ders 10 Çalışma Özeti

## Genel Konular

- Dersin yapısı: TÜBİTAK 1001 formatında proje önerisi sunumları
  - Bu derste konu anlatımı yoktur. Kayıt bir Zoom oturumudur; dört grup dönem projesi olarak hazırladıkları araştırma projesi önerilerini ekran paylaşarak sunar, hoca her sunumdan sonra slaytlara yeniden bakıp soru sorar ve geri bildirim verir.
  - Sunumlar TÜBİTAK 1001 başvuru formunun ana başlıklarını izler: konu ve önemi, özgün değer, araştırma sorusu ve hipotez, amaç ve hedefler, yöntem, iş paketleri ve iş-zaman planı, risk yönetimi (B planı), araştırma olanakları, öngörülen etkiler ve kalkınma planıyla ilişkisi, yaygınlaştırma etkinlikleri, bütçe.
  - Sunulan dört öneri: derin sinir ağlarıyla mobil uygulama sızma testlerinin otomatikleştirilmesi, yapay zekâ tabanlı akıllı ev sistemleriyle enerji verimliliği, kapalı alanlarda konum tespit sistemi ve kanser teşhisinde görüntü işleme ile yapay zekâ destekli lezyon tespiti.
- Mobil uygulamalarda yapay zekâ destekli sızma testi önerisi
  - Sızma testi, bir bilgisayar sistemini ya da ağı sistematik olarak değerlendirip güvenlik açıklarını kötü niyetli saldırganlardan önce bulmayı amaçlayan güvenlik testidir (ekrandan, 00:05:00). Öneri, geleneksel sızma testlerinin yerine mobil uygulama kodunu derin sinir ağlarıyla analiz eden otomatik bir yaklaşım koyar.
  - Yöntem: ticari ve açık kaynaklı mobil uygulamalardan veri toplama, verinin temizlenip model eğitimine uygun hâle getirilmesi, derin öğrenme modelinin eğitimi ve test edilmesi. Grup, benzer saldırıların yaklaşık %90 oranında tespit edilebileceğini öngörür.
  - Beş iş paketi (ekrandan, 00:10:00): altyapı sistemlerinin kurulması, veri toplama ve analizi, modelin eğitilmesi, test edilmesi ve model kontrollerinin sağlanması, test senaryolarının çıkarılması, canlı geçişin sağlanması. Her paket için hedef, yapılacak işler, başarı ölçütü ve ara çıktılar tanımlanır.
  - Risk tablosu (ekrandan, 00:15:00): yapay zekânın hatalı sonuç üretmesi, saldırganlarca kötüye kullanılması, altyapı sorunları ve verinin kalitesiz ya da yetersiz olması; son risk için veri temizleme ve ön işleme, veri zenginleştirme ve veri kalite kontrolü önerilir.
  - Öngörülen etkiler 6, 12, 24 ve 36 aylık bir zaman çizelgesiyle verilir (ekrandan, 00:20:00); bütçe yaklaşık 4 milyon TL olarak öngörülür.
- Yapay zekâ tabanlı akıllı ev sistemleriyle enerji verimliliği önerisi
  - Araştırma sorusu: akıllı ev sistemleri kullanıcı alışkanlıklarını analiz ederek enerji tüketimini nasıl optimize edebilir? Hipotez: yapay zekâ destekli algoritmalar kullanıcı alışkanlıklarına dayalı enerji yönetimiyle %20'ye kadar enerji tasarrufu sağlayabilir (ekrandan, 00:30:00).
  - Yöntem: akıllı ev cihazlarından ve mobil uygulamadan veri toplama, regresyon ve sınıflandırma ile modelleme, istatistiksel testlerle yöntemlerin karşılaştırılması ve bir evde altı aylık pilot uygulama. Bağımsız değişkenler günün saati, hava durumu ve evdeki kişi sayısıdır; bağımlı değişken enerji tüketimidir.
  - İş-zaman planı 36 ay ve altı aşamadır (ekrandan, 00:35:00); risk yönetimi tablosu her iş paketine bir risk ve B planı eşler (ekrandan, 00:40:00).
  - Toplam bütçe 10,7 milyon TL: 7,2 milyon TL TÜBİTAK katkısı, 2,1 milyon TL öneren kuruluş katkısı, 1,4 milyon TL diğer kuruluşların katkısı.
- Kapalı alanlarda konum tespit sistemi önerisi
  - GPS açık alanda iyi çalışır, ama bina, tünel ve kapalı alanlarda sinyal zayıfladığı ve yansıdığı için yetersiz kalır. Bu yüzden iç mekân konumlama (IPS) için RFID, pasif kızılötesi, WLAN (Wi-Fi), ultra geniş bant (UWB) ve Bluetooth gibi yerel çözümler kullanılır.
  - Grup bu teknolojileri literatüre dayanarak bir tabloda avantaj, dezavantaj ve doğrulukları açısından karşılaştırır (ekrandan, 01:00:00) ve hibrit bir sistem önerir: bina girişinde RFID kart, bina içinde Bluetooth Low Energy (BLE) sensörleri, MQTT ve TCP/IP tabanlı haberleşme, sinyal gücü ve geliş açısıyla konum hesabı.
  - Kullanım alanları: alışveriş merkezlerinde konum tabanlı kampanya bildirimi, hastanede poliklinik yol tarifi, otel, fuar ve kongre merkezlerinde yer bulma (ekrandan, 01:05:00).
- Kanser teşhisinde görüntü işleme ve yapay zekâ önerisi
  - Erken teşhisin ölüm oranını düşürmedeki rolü istatistiklerle anlatılır; MR, PET ve BT gibi görüntüleme tetkiklerinin hızlı ve doğru yorumlanması hedeflenir.
  - Literatür (ekrandan, 01:15:00): yumurtalık kanserinde U-Net türevleriyle segmentasyon (CE-Net ile 0,89 Pearson korelasyonu), rahim ağzı kanserinde kolposkopik fotoğraflarla CNN sınıflandırması (%78 doğruluk), yumurtalık kanseri ultrason görüntülerinde iyi/kötü huylu sınıflandırma (ön işleme sonrası %77 doğruluk).
  - Hipotez: farklı derin öğrenme algoritmalarının birlikte kullanıldığı ve görüntüleme sonuçlarının biyomedikal verilerle birleştirildiği bir veri tabanıyla eğitilen model yüksek doğrulukla sınıflandırma yapabilir (ekrandan, 01:20:00).
  - Araştırma tasarımı (ekrandan, 01:25:00): bağımsız değişkenler görüntüleme tetkikleri (MR, PET, BT), biyomedikal veriler ve otokodlayıcıyla çıkarılan özelliklerdir; bağımlı değişken kanser teşhisinin doğruluğu ve sınıflandırılmasıdır.
  - Yöntem: üç hastaneden toplanan görüntüler, TCIA ve NCBI veri kümelerinin birleştirilmesi (ekrandan, 01:30:00), çok girdili modeller ve veri füzyonu, otokodlayıcı ile özellik çıkarımı, transfer öğrenme ve CNN ile sınıflandırma; değerlendirme doğruluk ve F1 skoruyla yapılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Yöntem somut olmalıdır
  - Hoca ilk gruba "bunlar yine çok çok genel şeyler" der. Hangi mobil uygulamalardan veri toplanacağı, hangi derin öğrenme modelinin kullanılacağı ve modelin çıktısının ne olacağı (sınıflandırma mı, başka bir görev mi) açıkça yazılmalıdır.
- Slayt yalnız yol gösterir, okunmaz
  - Slaytlarda çok fazla metin olması ve hiç şekil ya da grafik olmaması eleştirilir. Bir slayta iki üç madde ve her maddeye dört beş kelime konmalı, konu okunmadan anlatılmalıdır.
- Sunum becerisi değerlendirmenin parçasıdır
  - Sunumda konuşanın mimikleri, ses tonu ve anlatımı da önemlidir; bu yüzden konuşanın kamerasının açık olması beklenir.
- İyi örnek
  - Son grubun literatür taraması dolu, slaytları ve anlatımı iyi bulunur.

## Kısa Tekrar Notları

- TÜBİTAK 1001 önerisinin iskeleti: özgün değer (araştırma sorusu, hipotez), yöntem, proje yönetimi (iş paketleri, zaman planı, risk ve B planı, araştırma olanakları), yaygın etki, bütçe.
- İş paketi tanımında hedef, yapılacak işler, başarı ölçütü ve ara çıktılar bulunur.
- Hipotez ölçülebilir olmalıdır: "%20'ye kadar tasarruf", "%90 tespit" gibi.
- Bağımsız değişken değiştirilen ya da gözlenen girdidir; bağımlı değişken ondan etkilenen sonuçtur (ör. hava durumu ve kişi sayısı → enerji tüketimi).
- Risk tablosu her riske bir B planı eşler.
- Yöntem bölümünde veri kaynağı, model ve modelin çıktısı somut olarak yazılır.
- Slaytta az metin, çok şekil; slayt okunmaz.
- İç mekânda GPS yetersizdir; RFID, BLE, Wi-Fi, UWB ve kızılötesi kullanılır, UWB en hassas ama en pahalıdır.
- Otokodlayıcı: kodlayıcı veriyi düşük boyutlu bir temsile sıkıştırır, kod çözücü bu temsilden girdiyi yeniden kurar.

## Detaylı Açıklamalar

- Bu ders, araştırma yöntemleri dersinde anlatılan proje önerisi yazımının uygulamasıdır. Her grup, bir araştırma problemini tanımlayıp bunu bir araştırma sorusuna ve sınanabilir bir hipoteze dönüştürür, ardından yöntem, iş planı, riskler ve beklenen etkilerle bir başvuru metni hazırlar. Sunumlar bu metnin özetidir. İyi bir öneride özgün değer literatüre dayanır, hipotez sayısal bir hedef içerir, yöntem hangi verinin hangi modelle hangi çıktıya dönüşeceğini açıkça söyler.
- Mobil sızma testi önerisinde grup, mobil uygulama sayısının ve saldırıların artmasıyla geleneksel, insan emeğine dayalı sızma testlerinin yavaş kaldığını savunur. Önerdikleri sistem ticari ve açık kaynaklı uygulamalardan, mevcut sızma testi araçları ve özel araçlarla veri toplar, bu veriyi temizleyip özellik seçimi yapar ve derin sinir ağına verir. Hoca, yöntemin genel kaldığını, hangi uygulamaların kullanılacağının, hangi modelin seçileceğinin ve modelin görevinin belirsiz olduğunu söyler. Grubun cevabı, bazı firmaların düzenli paylaştığı güvenlik verilerinin ve anlaşmalı uygulamaların API'leri üzerinden önceki sızma testi kayıtlarının kullanılacağı, modelin de bir tür öngörü (forecast) yaparak "şu oranda, şu yönden saldırı olabilir" biçiminde çıktı vereceğidir.
- Akıllı ev önerisi, araştırma sorusu ile hipotezin ayrı yazıldığı açık bir örnektir. Hipotez sayısal bir hedef verir (%20'ye kadar tasarruf) ve pilot uygulamayla sınanacaktır. Bağımsız değişkenler (günün saati, hava durumu, evdeki kişi sayısı) ile bağımlı değişken (enerji tüketimi) açıkça ayrılır; regresyon ve sınıflandırma modelleri kurulur, hangi yöntemin gerçekten tasarruf sağladığı istatistiksel testlerle belirlenir. Risk tablosunda örneğin pilot evlerden yetersiz ya da kalitesiz veri gelmesine karşı yedek teknik ekipman, veri toplama yönteminin yeniden değerlendirilmesi ve pilot sürenin uzatılması öngörülür (ekrandan, 00:40:00).
- Kapalı alan konumlama önerisinde grup literatür taramasını bir karşılaştırma tablosuyla özetler. RFID'de okuyucu, antenle taşıyıcıyı (etiket) radyo sinyaliyle uyarır ve etiket belleğindeki veriyi gönderir; aktif etiketlerin pili vardır, pasif etiketler gücü okuyucu sinyalinden alır. Pasif kızılötesi sensörler ortamın termal arka planını öğrenip insan vücudunun yaydığı kızılötesi enerjideki değişimi algılar. WLAN tabanlı sistemler var olan Wi-Fi altyapısını kullanır, kolay genişler, ama eşya düzeninin değişmesinden ve başka sinyallerle girişimden etkilenir. UWB çok kısa radyo darbeleri kullanır, açık görüş hattı gerektirmez, çok yolluluğa dayanıklıdır ve yaklaşık 15 cm hassasiyete ulaşır, ama kapsamlı ve pahalı bir altyapı ister (ekrandan, 00:55:00). Grup bunları birleştiren hibrit bir sistem önerir. Hoca bu grubun slaytlarını çok metinli ve şekilsiz bulur; grup, proje formundaki bilgileri tekrarlamamak için araştırdıkları yöntemleri anlatmayı seçtiklerini söyler.
- Kanser teşhisi önerisi, literatürdeki boşluktan hipoteze geçişin iyi bir örneğidir. Grup üç çalışmayı inceler ve üç eksik görür: farklı derin öğrenme modellerinin birlikte kullanılmaması, eğitimin tek bir veri kümesi üzerinde az gözlemle yapılması ve biyomedikal verilerle görüntü verilerinin ayrı kullanılması. Önerilen çözüm, birden çok modelin birleştirildiği (topluluk) bir model ve farklı veri kaynaklarının birleştirildiği yeni bir veri kümesidir. Otokodlayıcı büyük ve çok kaynaklı veriyi düşük boyutlu bir temsile indirerek sınıflandırıcıyı hızlandırır; transfer öğrenme bu özellikleri başka görevlere aktarır; son sınıflandırıcı CNN'dir. Sonuçlar literatürle karşılaştırılabilsin diye doğruluk ve F1 skoru raporlanır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
