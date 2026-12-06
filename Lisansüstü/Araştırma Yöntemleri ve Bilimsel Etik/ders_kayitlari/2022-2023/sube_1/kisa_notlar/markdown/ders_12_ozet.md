# Ders 12 Çalışma Özeti

## Genel Konular

- Dersin biçimi: grup proje önerisi sunumları ve hocanın geri bildirimi
  - Kayıt bir Zoom oturumudur. Gruplar dönem boyunca hazırladıkları TÜBİTAK 1001 tipi araştırma projesi önerilerini ekran paylaşarak sunar, ardından hoca ve diğer öğrenciler soru sorar, hoca değerlendirme yapar.
  - Bu kayıtta dört proje sunulur: mobil RF verisi toplama, Linux çekirdeğinde sistem çağrısı tabanlı saldırı tespiti, İstanbul Havalimanı'nda uçak kaynaklı karbon ayak izi, uzaktan algılamayla av sahası tahmini.
- Birinci proje: Mobil RF veri madenciliği (ekrandan, 00:05:00)
  - Amaç: mobil operatörlerin ağ performansını ölçmek, sorunları tespit etmek ve ağ optimizasyonu yapmak için ihtiyaç duyduğu RF verilerini doğrudan kullanıcıların telefonundaki bir uygulamadan toplamak ve operatörlere sunmak (ekrandan, 00:10:00).
  - RF optimizasyonunun amaçları: kapsama alanını genişletmek, kapasiteyi artırmak (örneğin stadyum gibi kalabalık yerlerde), iletişim kalitesini artırmak, enerji tasarrufu ve bant genişliği gibi kaynakların iyi yönetimi.
  - Temel mobil RF parametreleri (ekrandan, 00:15:00):
    - RSCP (Received Signal Code Power): 3G kapsamasını ölçer.
    - RSRP (Reference Signal Received Power): LTE kapsamasını ölçer.
    - SINR (Signal-to-Interference-plus-Noise Ratio): LTE'de sinyal kalitesini gösterir.
    - EC/IO: slaytta "downlink carrier-to-interference ratio" diye tanımlanmış, sinyal kalitesiyle ilgili.
    - RSSI (Received Signal Strength Indication): 2G, 3G ve LTE'de ortak, sinyal gücüyle ilgili.
    - RSRQ (Reference Signal Received Quality): LTE'de sinyal kalitesini ölçer.
  - RF verisi toplama yöntemleri: SIM kart üzerinden, cihaz kayıtları üzerinden <!-- BELİRSİZ: ikinci yöntemin adı altyazıda kesik --> , mobil uygulamalar üzerinden (projenin seçtiği yöntem), ağ cihazları üzerinden.
  - Kıyaslama (benchmarking): operatörler kendi ağını rakiplerle karşılaştırmak için drive test (araçla bir rota boyunca ölçüm) ve walk test (yürüyerek ya da ofis gibi sınırlı alanda ölçüm) yapar. Walk test dar alanla sınırlıdır; drive test geniş alan kapsar ama yalnız yolları ölçer, araç, ekipman ve personel gerektirdiği için pahalıdır ve sık yapılamaz.
  - Drive test türleri (ekrandan, 00:20:00): SSV/SCFT (tek baz istasyonu doğrulaması), dinamik drive test (otoyolda birden çok istasyon ve aralarındaki geçişler), MSV/Cluster drive test (bir bölgedeki istasyon kümesi).
  - Drive test yaşam döngüsü: araçtaki özel telefonlarla log toplama, logların yazılımla açılıp analiz edilmesi, parametrelerin çıkarılması, sorunlu istasyonların ve kök nedenin bulunması, aksiyon, yeniden test.
  - Proje mimarisi (ekrandan, 00:25:00): telefonlar RF verisini toplar, REST API ile uygulama sunucusuna gönderir; veri kaybını önlemek için bir mesaj kuyruğuna (Kafka ya da RabbitMQ) yazılır; akış işleme (stream processing) ham veriden performans metrikleri üretir; sonuçlar zaman serisi veritabanında saklanır; operatörün web yönetim arayüzü veriyi yine REST API ile çekip görselleştirir.
  - Kullanıcı kazanımı (ekrandan, 00:30:00): kapsama haritalarını görme, periyodik test karşılığında hediye mobil servis (örneğin ücretsiz internet).
- Hocanın birinci projeye eleştirisi: 1001'lik tarafı nerede?
  - 1001 bir araştırma projesi programıdır; anlatılan haliyle proje ticari bir uygulamaya benzer. Ticari bir girişim olarak (örneğin 1512) sunulsaydı rakipler, gelir-gider ve başa baş noktası sorulurdu.
  - 1001 başvuru formundaki alanlar (amaç, hedef, özgün değer, literatür/"state of the art") bilinmeli ve proje bunlara göre kurgulanmalıdır.
- İkinci proje: Linux çekirdeğinde ADFA-LD ile host tabanlı saldırı tespit sistemi (ekrandan, 00:40:00)
  - Güvenlik duvarları gelişmiş saldırıları durdurmak için tasarlanmamıştır; bunun için saldırı tespit/önleme sistemleri (IDS/IPS) vardır.
  - Konuma göre IDS: ağ tabanlı (paketleri ve akışları izler) ve host tabanlı (log, sistem çağrısı vb. izler).
  - Veri işleme biçimine göre IDS: imza tabanlı (önceden bilinen kalıp, kural, imza gerekir) ve anomali tabanlı (normal davranış tanımlanır, dışına çıkan işaretlenir). Sıfırıncı gün (0-day) saldırılarının imzası olmadığı için yalnız anomali tabanlı yöntem bunları yakalayabilir (ekrandan, 00:45:00).
  - Veri seti: ADFA-LD sistem çağrısı veri seti; eğitim, doğrulama ve saldırı izlerinden (trace) oluşur. Öğrenci izleri birim aldı, çünkü bir programın başından sonuna yaptığı çağrı dizisi davranışı gösterir.
  - İş paketleri: (1) veri setiyle LSTM modeli; (2) kullanıcı alanında bir programın sistem çağrılarını strace ile izleyip tamsayı dizisine çevirme (ekrandan, 00:55:00); (3) çekirdekte `do_syscall_64` rutinine kprobe ile müdahale edip süreç ve çağrı kimliğini toplama; (4) kullanıcı alanında modelden karar alma; (5) bunların çekirdek alanında çalışan bir modül olarak birleştirilmesi (ekrandan, 00:50:00).
  - Riskler: model başarısının %80'in altında kalması; sahada yanlış pozitif/negatif oranının yüksek çıkması.
- Soru: "trace" nedir?
  - Kısa ve doğru cevap: bir programın gerçekleştirdiği sistem çağrılarının art arda dizisi.
  - Sistem çağrısı, kullanıcı alanından (ring 3) çekirdek alanına (ring 0) geçişi sağlayan mekanizmadır; örneğin `printf` arka planda `write` çağrısını kullanır, `malloc` `brk`'yı kullanır.
- Üçüncü proje: İstanbul Havalimanı'nda uçaklardan kaynaklanan karbon ayak izinin belirlenmesi (ekrandan, 01:20:00)
  - Motivasyon: havayolu taşımacılığı yolcu-km başına en çok CO2 salan ulaşım türlerindendir (ekrandan, 01:00:00); grup, ek önlem alınmazsa havacılık kaynaklı emisyonun 2050'ye kadar %300'ün üzerinde artabileceği tahminini aktardı.
  - Altı iş paketi: veri toplama (12 ay; elenen kirli veri %5'in altında olmalı), karbon ayak izi hesaplama, karşılaştırmalı analiz, istatistiksel analiz (her biri 3 ay), strateji ve politika önerileri geliştirme, sonuçların paylaşımı ve raporlama (her biri 4 ay).
  - İP 5 tablosu (ekrandan, 01:05:00): öneriler geliştirilir, paydaşlarla paylaşılır, nihai raporda sunulur; başarı ölçütü: en az 2 önerinin saha testi.
  - Veri kaynakları: IPCC emisyon faktörü veritabanı, Bakanlığın sürekli izleme merkezi, ICAO yakıt tüketim tablosu, DHMİ istatistikleri; araçlar SPSS, R, Python.
  - Öngörülen etkiler tablosu (ekrandan, 01:10:00): toplumsal/kültürel, ekonomik ve ulusal güvenlik etkileri; ilk ikisi proje sonrası 18-24 ayda.
  - Bütçe (ekrandan, 01:30:00): 4 yüksek lisans bursiyeri × 12 ay × 7.000 TL = 336.000 TL; temsil-tanıtma 8.500 TL; makine-teçhizat 41.250 TL; toplam 385.750 TL.
- Hocanın üçüncü projeye eleştirisi
  - Karbon ayak izi ölçümünün önemi, iklim anlaşmaları ve Avrupa Yeşil Mutabakatı üzerinden dolaylı bir yükümlülüğe bağlanır; ama mevcut sistemleri bir araya getirip kullanmak 1001 olmaz, Ar-Ge niteliği gerekir.
  - Ar-Ge'ye örnek fikirler: algılayıcı tasarımı, uzaktan algılama, havalimanının dijital ikizi üzerinde uçuş sayısı ve yönetimi değiştikçe salımın nasıl değiştiğinin incelenmesi.
  - "Yöntem" araç demek değildir: SPSS, R ya da Python değil, problemi çözmek için kullanılacak tekniğin adı, mevcutta hangi yöntemlerin kullanıldığı ve önerilenin farkı söylenmelidir.
  - Bütçede tanıtım gideri anlatılırken seyahat dahil denmiş ama genel bütçe tablosunda seyahat kalemi boş kalmış; tablolar tutarlı olmalıdır.
- Dördüncü proje: Uzaktan algılama ile av balıklarının anlık bölgesel tahmini
  - Amaç: uydu, oşinografik, meteorolojik ve biyolojik verileri birleştirip yapay zekâyla av sahası öneren bir karar destek sistemi.
  - Mevcut uygulamalarda tuzluluk, plankton gibi parametrelerin grafikleri ayrı ayrı çizilip uzman tarafından yorumlanır; doğru ama pratik değildir.
  - Literatür akışı (ekrandan, 01:35:00): balık stokları baskı altındadır; avlanma yerleri çoğunlukla balıkçının deneyimiyle seçilir; klorofil-a ve deniz yüzey sıcaklığı pelajik balıkların dağılımını büyük ölçüde etkiler; bu parametreler uydu verisinden belirlenebilir.
  - Okyanus parametreleri ve uydular tablosu (ekrandan, 01:45:00).
  - Yöntem (ekrandan, 01:50:00): MODIS verisiyle klorofil-a, balık dağılımı ve deniz yüzey sıcaklığı arasındaki ilişki doğrusal olmayan bir istatistiksel yöntem olan GAM ile belirlenecek, yer gerçekliği verileriyle doğrulanacak ve derin öğrenme modelleriyle karşılaştırılacak; hedef doğruluk %90.

## Hocanın Özellikle Vurguladığı Kısımlar

- Destek programının kapsamına uygun proje
  - Her destek programının kapsamı, istenenleri ve değerlendirme yöntemi bellidir. 1001 bir araştırma programıdır; araştırma tarafı olmayan bir proje 1001 olamaz.
- Ar-Ge'nin ne olduğu
  - Hazır bileşenleri birleştirmek Ar-Ge değildir. Var olmayan, üzerinde çalışılması gereken ve çalışma sırasında problemleri çözülecek bir şey varsa Ar-Ge vardır. Hoca bunu bilgisayar örneğiyle anlattı: başka yerde üretilen bilgisayara etiket basmak Ar-Ge değildir; sekizinci kattan düşse de çalışan ya da dörde katlanabilen bir bilgisayar yapmak Ar-Ge olabilir.
  - Ar-Ge unsuru varsa sunumda ve raporda öne çıkarılmalıdır; motivasyonu uzun uzun anlatmak yerine Ar-Ge kısmı anlatılmalıdır.
- Yöntem ile araç farkı
  - Önemli olan aracın adı değil, kullanılacak yöntemin adı, neden seçildiği, mevcut yöntemler ve önerinin katkısıdır. Araç ancak yanlış seçildiğinde önem kazanır (hocanın benzetmesi: çorbayı çatalla içmeye kalkmak).
  - "Bu şöyle yapılmalı" deyip altını doldurmamak yetmez; nasıl yapılacağı adım adım anlatılmalıdır.
- İş paketlerinde "nasıl"
  - İş paketinde ne yapılacağı kadar nasıl yapılacağı (hangi teknik, hangi araç) da yazılmalıdır; literatürde neyin denendiği, en başarılı yöntemin hangisi olduğu ve projenin farkı anahtar kelimelerle gösterilmelidir.
- Soruya net cevap
  - Bir soruya cevap kısa, net ve hedefe yönelik olmalıdır; ek açıklama sonra gelebilir ama hedefin etrafında dolanmak olmaz.
- Sunum teknikleri
  - Slayttaki yazıyı okumak, düz fon üzerine yoğun metin, şablon görünümünde sunum, okunmayan ekran görüntüleri ve süreyi kötü kullanmak sık yapılan hatalardır.

## Kısa Tekrar Notları

- TÜBİTAK 1001: bilimsel ve teknolojik araştırma projesi; araştırma/Ar-Ge tarafı ve özgün değer şart. Ticari ürün fikri başka programların konusudur.
- Başvuru formunu tanı: amaç, hedef, özgün değer, literatür durumu (state of the art), yöntem, iş paketleri, riskler, etkiler, bütçe.
- Yöntem = teknik adı (ör. GAM, LSTM, otoregresyon); araç = SPSS, R, Python. Raporda yöntem yazılır.
- Mobil RF parametreleri: RSCP (3G kapsama), RSRP (LTE kapsama), SINR, RSRQ (LTE kalite), RSSI (güç), Ec/Io (3G kalite).
- Drive test türleri: SSV/SCFT, dinamik, MSV/cluster. Walk test sınırlı alan.
- IDS: ağ tabanlı / host tabanlı; imza tabanlı / anomali tabanlı. 0-day saldırılar için anomali tabanlı.
- Trace: bir programın sistem çağrılarının art arda dizisi.
- Bütçe tabloları kendi içinde tutarlı olmalı; anlatılan kalem tabloda boş kalmamalı.
- GAM (Generalized Additive Model): doğrusal olmayan ilişkileri modellemek için istatistiksel yöntem.

## Detaylı Açıklamalar

- Birinci projenin teknik içeriği iyi bir arka plan sunar. Operatörler RF optimizasyonu için ağdan ölçüm verisi toplar; kendi verilerine ağ cihazları ya da SIM kart üzerinden erişebilirler ama rakip operatörün verisini elde edemezler. Bu yüzden drive test ile kıyaslama (benchmarking) yaparlar: araçtaki özel telefonlar bir rota boyunca log toplar, loglar yazılımla analiz edilir, RSRP gibi parametreler haritaya dökülür (yeşil iyi, kırmızı zayıf kapsama), sorunlu istasyon ve kök neden bulunur, düzeltme yapılıp test tekrarlanır. Drive test pahalıdır, genelde taşeron firmalara verilir ve yalnız araçların girebildiği yolları ölçer. Grup, kullanıcı telefonlarından kitle kaynaklı veri toplayarak bu eksikleri gidermeyi önerdi; mimaride REST API, mesaj kuyruğu, akış işleme ve zaman serisi veritabanı kullanılır.
- Hocanın bu projeye eleştirisi dersin ana mesajını taşır: bir proje önerisi hangi destek programına yazılıyorsa o programın kapsamına ve değerlendirme ölçütlerine uymalıdır. 1001 için araştırma sorusu, literatürdeki son durum ve projenin bilimsel katkısı gerekir. Aynı fikir ticari bir girişim olarak sunulsaydı soru başka olurdu: rakipler kim, ne kadar ödüyorlar, gelir ve gider ne, başa baş noktası nerede.
- İkinci projede sistem çağrısı dizileriyle anomali tespiti anlatıldı. strace çıktısı örneği slaytta görülür (ekrandan, 00:55:00): `ls` komutu çalışırken `execve("/bin/ls", ...)`, `brk(0)`, `access("/etc/ld.so.nohwcap", F_OK) = -1 ENOENT`, `mmap2(...)`, `access("/etc/ld.so.preload", R_OK) = -1 ENOENT`, `open("/etc/ld.so.cache", O_RDONLY) = 3`, `fstat64(3, ...)` çağrıları sırayla yapılır. Veri setinde her çağrı bir tamsayıyla gösterildiği için strace çıktısı tamsayı dizisine çevrilip modele verilebilir. Çekirdek tarafında 64 bit sistem çağrılarını işleyen `do_syscall_64` rutinine kprobe ile müdahale edilerek süreç ve çağrı kimliği toplanabilir. Hocanın geri bildirimi: iş paketlerinde ne yapılacağı var ama nasıl yapılacağı yok; mevcut çalışmalarda hangi yöntemlerin başarılı olduğu ve projenin farkı anahtar kelimelerle verilmeli.
- "Trace nedir?" sorusu, cevabın net olması gerektiğini göstermek için kullanıldı. Öğrenci sistem çağrısı kavramını, ring 0/ring 3 ayrımını ve `printf`'in `write` çağrısını kullanmasını uzun uzun anlattı; hoca araya girip cevabın tek cümle olduğunu hatırlattı: trace, bir programın gerçekleştirdiği sistem çağrılarının dizisidir.
- Üçüncü projede bir 1001 başvurusunun bütün bölümleri (iş paketleri, başarı ölçütleri, veri kaynakları, risk yönetimi, çıktılar, yaygınlaştırma, etkiler, bütçe) gösterildi. Hoca, karbon ayak izi ölçümünün önemini kabul etti ve bunu iklim anlaşmaları ile Avrupa Yeşil Mutabakatı'na bağladı: ticari faaliyet gösteren firmalardan karbon ayak izini belirlemeleri ve azaltma hedefleri koymaları beklenir, sınırın üstünde kalanlar yaptırımla karşılaşabilir. Ancak projenin Ar-Ge kısmı görünmüyordu. Öğrencilerden biri araştırma kısmının önerilerin simülasyonla test edilmesi olduğunu söyledi; hoca bunun o zaman sunumda vurgulanması gerektiğini, ayrıca "analiz yapacağız" denirken hangi yöntemle yapılacağının, mevcut yöntemlerin ve farkın anlatılması gerektiğini söyledi.
- Bütçe hesabı tutarlıdır: $4 \times 12 \times 7000 = 336.000$ TL bursiyer, $8000 + 500 = 8.500$ TL temsil-tanıtma, $2 \times 16.000 + 9.250 = 41.250$ TL makine-teçhizat, toplam $385.750$ TL (python ile doğrulandı). Hocanın işaret ettiği sorun toplamda değil, seyahatin genel bütçe tablosunda ayrı kalem olarak boş bırakılmasıdır.
- Dördüncü projede uzaktan algılama verileriyle av sahası tahmini anlatıldı. Klorofil-a plankton varlığını, deniz yüzey sıcaklığı pelajik balık dağılımını etkiler; bunlar MODIS, SeaWiFS, IRS-P4 OCM gibi uydu verilerinden elde edilir. Grup GAM ile çok sayıda parametre (klorofil, sıcaklık, tuzluluk, akıntı, meteorolojik veriler, göç yolları) arasında ilişki kurmayı, sonuçları şamandıra ölçümleriyle (yer gerçekliği) doğrulamayı ve derin öğrenme modelleriyle karşılaştırmayı önerdi. Farkı olarak çok parametreli model ve Marmara ile Karadeniz'de uygulanmasını gösterdi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
