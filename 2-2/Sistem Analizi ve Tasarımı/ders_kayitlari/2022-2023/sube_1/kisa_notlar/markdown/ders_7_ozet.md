# Ders 7 Çalışma Özeti

## Genel Konular

- Analiz aşamasının tekrarı: gereksinim analizi ve bilgi toplama (ekrandan, 00:10:00 ve 00:15:00)
  - Kaynak, Satzinger, Jackson ve Burd'ün *Systems Analysis and Design in a Changing World* kitabının 4. ve 5. bölüm slaytlarıdır.
  - Analiz, yaşam döngüsünde planlamadan sonraki ilk adımdır; amaç sistemin fonksiyonel ve teknik gereksinimlerini ortaya koymaktır. Sıra: önce bilgi toplanır, sonra modellenir, sonra SRS (analiz belgesi) yazılır. İş süreçlerinde yeniden düzenleme olacaksa o da gereksinimlerde tanımlanır.
  - Analiz aşamasının alt etkinlikleri ve anahtar soruları slayttaki tabloda verilir: bilgi toplama, sistem gereksinimlerini tanımlama, gereksinimleri önceliklendirme, fizibilite ve keşif için prototip, alternatifleri üretip değerlendirme, önerileri yönetimle gözden geçirme.
  - Fonksiyonel gereksinimler sistemin yapacağı işi (süreçler, iş fonksiyonları) anlatır ve analiz modellerinde gösterilir. Teknik (fonksiyonel olmayan) gereksinimler çalışma ortamını ve performans hedeflerini tanımlar.
  - Paydaşlar: kullanıcılar (iş kullanıcıları, bilgi kullanıcıları, yönetim ve üst yönetim kullanıcıları, dış kullanıcılar), müşteriler ve teknik kişiler (yazılım geliştiriciler, ağ, veri tabanı, işletim sistemi uzmanları). Öğrenci bilgi sistemi örneğinde öğrenci işleri personeli, öğrenciler, bölüm yönetimi, öğretim üyeleri ve istatistik çıkaran kişiler sayılır.
- Bilgi toplama ve model oluşturma (ekrandan, 00:15:00)
  - Kaynaklar: anket dağıtma, kullanıcılarla görüşme, var olan belgeleri (yönetmelik, form) inceleme, iş süreçlerini yerinde gözlemleme, satıcı firmaların çözümlerini araştırma.
  - Bunlardan yeni sistemin kısıtları, süreçleri ve fonksiyonları anlaşılır; ancak bundan sonra gereksinimler, modeller ve prototip geliştirilir.
  - Görüşmede sorulanlar: hangi işler hangi sırayla yapılıyor, nasıl yapılıyor, hangi bilgi, form ve rapor kullanılıyor. Kullanıcılardan işlerini iş akış (blok) diyagramıyla çizmeleri istenir; analist bunu veri akış ya da use case diyagramına çevirir.
  - Görüşme öncesi kontrol listesi: amaç, doğru kişi, katılacak ekip üyeleri, soru listesi (açık ve kapalı uçlu), ilgili belgeler. Görüşme iş fonksiyonlarını anlamanın en etkili yoludur ama zaman ve kaynak ister, birkaç oturum gerektirebilir (ekrandan, 00:20:00).
  - Gözlem (yerinde inceleme): örneğin hastane bilgi sisteminde hastanın izlediği yol adım adım takip edilir.
- Sistem gereksinimlerinin modellenmesi: olaylar ve "şeyler" (ekrandan, 00:25:00)
  - Model, analistin gereksinimleri tanımlamak için kullandığı yapıdır. Modelleme karmaşıklığı azaltır, ayrıntıyı kademeli ekler, ekip içi ve kullanıcıyla iletişimi kolaylaştırır.
  - Model türleri: matematiksel (formüller), tanımsal (use case belgeleri), grafik (use case diyagramları). Analizde mantıksal/kavramsal, tasarımda fiziksel modeller kurulur.
  - Olaylar sistemin tepki verdiği şeylerdir; dış olay kontrol listesi slaytta verilir (ekrandan, 00:30:00).
  - "Şeyler" kullanıcının anlattığı işlerdeki isimlerden seçilir, bilgi ihtiyacına göre elenir; sonra aralarındaki ilişkiler ve her birinin nitelikleri belirlenir.
- Veri varlıkları, nesneler ve ER diyagramı (ekrandan, 00:35:00 ve 00:40:00)
  - Veri varlıkları: geleneksel yaklaşımda saklanması gereken şeyler; ER diyagramıyla modellenir, ilişkisel veri tabanı geliştirmede kullanılır.
  - Nesneler: sistemde iş yapan ve bilgi saklayan şeyler; davranış ve nitelik taşır. Sınıf: şeyin türü; nesne: belirli bir şey; metot: nesnenin davranışı.
  - Geleneksel yaklaşımda süreçler ve veri ayrı tutulur; nesneye yönelik yaklaşımda veri ve metotlar aynı sınıfta bulunur, işlemler mesajlarla tetiklenir.
  - Genişletilmiş ERD: Müşteri (Cust number*, Name, Bill address, Home phone, Office phone) – Sipariş (Order ID*, Order date, Amount) – Sipariş Kalemi (Item ID*, Quantity, Price); `*` tanımlayıcıyı gösterir. Bir müşteri sıfır ya da çok sipariş verir; her siparişin tam bir müşterisi vardır; her siparişte en az bir kalem bulunur.
  - Kardinalite işaretleri: sıfır ya da çok (isteğe bağlı), sıfır ya da bir (isteğe bağlı), tam bir ve bir ya da çok (zorunlu). Chen gösteriminde varlıklar arasına ilişkinin fiilini taşıyan eşkenar dörtgen konur.
- Sınıf diyagramı (ekrandan, 00:45:00)
  - Sınıf simgesi: ad, nitelikler (bilgi tutulacak kolonlar), metotlar (uygulanacak işlemler).
  - Genelleştirme (örnek: motorlu araç → kamyon, araba, traktör) ve bütün-parça (aggregation; örnek: bilgisayar ve parçaları) hiyerarşileri.
  - Banka hesabı sınıf diyagramı: Customer (name, address, phone) 1 — 0..* Account (accountNumber, balance, dateOpened; makeDeposit, makeWithdrawal); Account'tan genelleşen SavingsAccount (interestRate; calculateInterest) ve CheckingAccount (checkStyle, minimumBalance).
  - Analizde kavramsal sınıf diyagramı çizilir; işlemler (metotlar) eklenip son hâline gelince tasarım sınıf diyagramı olur.
- Tasarım aşaması: ön tasarım tekrarı ve HIPO (ekrandan, 01:05:00 ve 01:10:00)
  - Ön (genel) tasarım: sistem ve veri yapılarının tanımı, modüllere ayırma, altyapı (donanım, yazılım) seçimi ve kurulumu. Ayrıntılı tasarım: girdi, çıktı, veri tabanı, ara birim ve işlem (program) tasarımı.
  - Donanım ve yazılım alım adımları: var olan envanteri belirleme → iş yüklerinin tahmini → donanımı değerlendirme ve yazılımı değerlendirme → satıcı firmayı belirleme → finansal satın alma türünü belirleme.
  - HIPO (hiyerarşik girdi-işlem-çıktı): önce modül hiyerarşisi (görsel içerik tablosu), sonra genel IPO diyagramı, sonra her işlem için ayrıntılı IPO diyagramı. Envanter örneğinde "envanter güncelleme ve raporlama" modülü güncelleme (4 alt modül) ve raporlama (2 alt modül) olarak ayrılır.
  - Ayrıntılı IPO örneği: girdi olarak işlem dosyası ve bölüm numarası dosyası; işlemler olarak sıralama, işlem tipini doğrulama, bölüm numarasını doğrulama, geçersiz işlemlerin çıktısını oluşturma; çıktı olarak sıralanmış işlem dosyası ve geçersiz işlemler listesi.
- Çıktı tasarımı
  - Çıktı, bilgi sisteminin kullanıcıya verdiği bilgidir; kullanıcılarla birlikte tasarlanır. Hedefler: amaca uygunluk, anlamlılık, uygun miktar, uygun dağıtım, uygun çıktı ortamı.
  - Düzen (alfabetik, kronolojik), kabul edilebilir sınırlar, renk (eşik altı değerler kırmızı) ve grafik türü seçimi: pay oranı için pasta, grupları karşılaştırmak için çubuk grafik.
- Girdi tasarımı ve kodlama (ekrandan, 01:15:00 ve 01:20:00)
  - GIGO (Garbage In, Garbage Out): hatalı veri girilirse hatalı çıktı alınır. Hatalı giriş tasarımcının sorumluluğudur.
  - İyi girdi tasarımının amaçları: etkinlik, doğruluk, kullanım kolaylığı, uyumluluk, basitlik, çekicilik.
  - Kodlama: bilgileri bilgisayar ortamında daha rahat tutmak ve onlara erişmek için kullanılan semboller. Kısa olmalı, kolay değişmemeli, tekrarlanmamalı (tekil), karıştırılabilecek semboller (I ile 1, Z ile 2) kullanılmamalı. Sayısal kodlarda araya ekleme yapabilmek için 1, 5, 10 gibi aralıklı değerler seçilebilir.
  - Ekran tasarımı: gereksiz bilgi olmamalı, basit olmalı, bilgi toplama formlarıyla uyumlu olmalı, imleç rahat hareket etmeli; zemin ve yazı rengi doğru seçilmeli.

## Hocanın Özellikle Vurguladığı Kısımlar

- ER diyagramını okumayı bilmek gerekir
  - Kardinalite işaretleri hem sayısal ilişkiyi hem zorunluluğu gösterir; dönem projesinde de bu bilgi kullanılacaktır.
- Gereksinimlerin toplanması bütün sonraki işlemlerin temelidir
  - Bu yüzden derslerde bilgi toplama üzerinde uzun durulmuştur.
- Kodlamada tekillik (unique olma) en önemli kuraldır
  - Serbest metin (ad, cinsiyet, hastalık adı) herkes tarafından farklı yazılır ve sınıflanamaz; uluslararası ICD hastalık kodları gibi kodlar analiz yapılmasını mümkün kılar.
- Hatalı veri girişinde yalnız kullanıcıyı suçlamak doğru değildir
  - Kullanıcı düzgün ekranlar ve açıklamalarla yönlendirilmemişse kabahat tasarımcınındır.

## Kısa Tekrar Notları

- Analiz sırası: bilgi toplama → modelleme → SRS.
- Analiz alt etkinlikleri: bilgi toplama, gereksinim tanımlama, önceliklendirme, prototip, alternatifler, yönetimle gözden geçirme.
- Fonksiyonel gereksinim = ne iş yapılacak; teknik/fonksiyonel olmayan = ortam ve performans.
- Bilgi toplama: anket, görüşme, belge inceleme, gözlem, satıcı çözümlerini araştırma.
- Model türleri: matematiksel, tanımsal, grafik; analizde mantıksal, tasarımda fiziksel.
- Veri varlığı → ERD; nesne → sınıf diyagramı (nitelik + metot).
- ERD: Müşteri 1 — 0..* Sipariş 1 — 1..* Sipariş Kalemi.
- Genelleştirme (is-a) ve bütün-parça (aggregation) hiyerarşileri.
- HIPO: hiyerarşi tablosu → genel IPO → ayrıntılı IPO.
- Ayrıntılı tasarım: çıktı, girdi, veri tabanı, program, ara birim tasarımı.
- GIGO; girdi amaçları: etkinlik, doğruluk, kullanım kolaylığı, uyumluluk, basitlik, çekicilik.
- Kod: kısa, kalıcı, tekil, karışmayan semboller, aralıklı numara.

## Detaylı Açıklamalar

- Ders, analiz aşamasının bir özetiyle başlar. Analiz aşaması planlamadan sonra gelir ve sistemin ne yapması gerektiğini ortaya koyar. Önce bilgi toplanır; toplanan bilgi modellere (diyagramlar ya da prototip) aktarılır; sonunda gereksinim belirtimi (SRS) yazılır. Bilgi toplamanın kaynakları anket, görüşme, belge inceleme, yerinde gözlem ve başka firmaların çözümlerinin incelenmesidir. Bu kaynaklardan yeni sistemin kısıtları, süreç akışı ve ayrıntılı fonksiyonları anlaşılır. Veri akış ya da use case diyagramı çizebilmek için süreç akışının bilinmesi gerekir; kullanılan form ve raporlar ise veri tabanı tasarımının girdisidir.
- Görüşmeye hazırlıksız gidilmez. Amaç, kiminle görüşüleceği (kurum yöneticisiyle birlikte karar verilir), katılacak ekip üyeleri, soru listesi ve ilgili belgeler önceden kontrol edilir. Görüşmede zamanında gitmek ve not tutmak, açık ve kapalı uçlu soruları hazır bulundurmak önemlidir. Görüşmeden sonra bilgi anlaşılır ve modellere aktarılır.
- Modelleme kısmında hoca, sistemde geçen isimlerin listelenip bilgi ihtiyacına göre elenmesiyle "şeylerin" bulunduğunu anlatır. Saklanacak olanlar veri varlıklarıdır ve ER diyagramıyla gösterilir. Nesneye yönelik yaklaşımda ise nesneler hem nitelik hem davranış taşır; sınıf diyagramında ad, nitelikler ve metotlar bir arada durur. Geleneksel yaklaşımda süreçler ve veri ayrıdır, aralarında veri akışı vardır.
- ERD örneğinde (ekrandan, 00:40:00) Müşteri ile Sipariş arasındaki çizgide müşteri tarafında tek çizgi (tam bir), sipariş tarafında daire ve kaz ayağı (sıfır ya da çok) vardır. Sipariş ile Sipariş Kalemi arasında sipariş tarafında tek çizgi, kalem tarafında çizgi ve kaz ayağı (bir ya da çok) bulunur. Okunuşu: bir müşteri hiç sipariş vermemiş olabilir ya da çok sipariş vermiş olabilir; her siparişin mutlaka bir müşterisi vardır; kasadan geçen her siparişte en az bir kalem bulunur. Chen gösteriminde ilişki, varlıklar arasına konan eşkenar dörtgenin içine fiil olarak yazılır; ilişki fiilinin çizgi üzerine yazıldığı gösterimler de vardır. Ekip hangisinde daha kolay anlaşıyorsa o kullanılabilir.
- Sınıf diyagramı örneği banka hesabı sistemidir (ekrandan, 00:45:00): bir müşterinin sıfır ya da çok hesabı vardır; Account üst sınıfının niteliklerini ve metotlarını SavingsAccount ve CheckingAccount alt sınıfları devralır, kendi niteliklerini ekler.
- Aradan sonra tasarım aşamasına geçilir. Ön tasarımda yazılım tarafında modüller, altyapı tarafında yeni donanım ve yazılım ihtiyacı, var olan envanterin kullanımı ve kurulum tanımlanır. Ayrıntılı tasarımda dosyalar, ekranlar ve raporlar tek tek tanımlanır. HIPO diyagramı veri akış diyagramı gibi kademeli ayrıntı verir: önce modül hiyerarşisi, sonra genel girdi-işlem-çıktı, sonra tek bir işlemin hangi dosyalardan girdi aldığı ve hangi dosya, rapor ya da ekrana çıktı verdiği.
- Ayrıntılı tasarımın alt başlıklarından bu derste çıktı ve girdi tasarımı işlenir. Girdi tasarımında kodlama kavramı program koduyla karıştırılmamalıdır; verinin sınıflanabilmesi için kullanılan sembollerdir. Eskiden kodlar veri giren kişilere ezberletilirdi; bugün ekranda açılır menüde metin gösterilip arka planda kod saklanabilir.
- Ekran renklerinde en kolay okunan zemin/yazı çiftleri sarı üzerine siyah, beyaz üzerine yeşil, beyaz üzerine mavi, mavi üzerine beyazdır; en zor okunanlar yeşil üzerine kırmızı ve kırmızı üzerine mavidir. Çok parlak renkler gözü yorar. Ekrandan girilen veri veri tabanına aktarılmadan önce doğruluk ve geçerlilik açısından bir kontrol mekanizmasından geçirilmelidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
