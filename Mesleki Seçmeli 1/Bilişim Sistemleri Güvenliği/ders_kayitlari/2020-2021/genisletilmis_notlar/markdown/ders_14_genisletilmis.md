# Ders 14 Genişletilmiş Notu: İşlemci Güvenliği (Intel SGX ve Spectre Saldırısı)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Giriş: İşlemci, Performans ve Güvenlik
- 2. Güvenilir Hesaplama Tabanı (TCB)
- 3. Performans Özellikleri: Transactional Memory ve Spekülatif Yürütme
- 4. Intel SGX (Software Guard Extensions)
- 5. SGX'in Zayıf Noktaları
- 6. Spectre Saldırısı
- 7. Spectre'ye Karşı Önlemler
- 8. İşlemci Nasıl Değerlendirilmeli?
- Örnek Sorular
- Dersin Toparlaması

## 1. Giriş: İşlemci, Performans ve Güvenlik

Dönemin kapanış dersinde işlemci güvenliği ele alınır. Konunun donanım ve işlemci mimarisi ağırlığı vardır, ama son yılların güncel konularından olduğu için gözden geçirilir. Son zamanlarda özellikle Intel işlemcilerinde, işlemcinin mimarisinden ve tasarımından kaynaklanan arka arkaya güvenlik zafiyetleri ve bunların üzerine kurulu saldırılar ortaya çıkmıştır. Ders, işlemcilerde güvenlik için hangi tedbirlerin alındığını ve hangi zafiyetlerin bulunduğunu inceler. Hoca, konunun çok derin ve aktif bir araştırma alanı olduğunu, bazı noktalarda yalnız kavramlardan haberdar olmanın yeterli olduğunu belirtir.

Slaytın ana mesajı şudur (ekrandan, 00:10:00): İşlemci güvenilir hesaplama tabanının (TCB) parçasıdır, ama performans için optimize edilmiştir; güvenlik ikinci planda kalabilir. İşlemci tasarımında donanım enclave'leri gibi önemli güvenlik özellikleri vardır, ancak bazı özellikler (spekülatif yürütme, transactional memory gibi) saldırılar için kullanılabilir. Bu aktif bir araştırma alanıdır.

İlk işlemcilerden bu yana temel hedef hep daha hızlı işlemci, bir seferde daha büyük veri üzerinde işlem yapan, daha çok bellek adresleyebilen ve daha çok çekirdek içeren işlemci olmuştur. Oysa dönem boyunca vurgulandığı gibi güvenlik de tasarımda baştan göz önünde bulundurulmalıdır. Güvenlik unsurları, tasarım bitip kullanıma girdikten ve zafiyetler ortaya çıktıktan sonra eklenmeye çalışılırsa hem zafiyetler açık kalır hem de zaman ve para kaybı büyür. Bu yüzden son dönemde işlemcilerde güvenlikle ilgili tasarım değişiklikleri ve ek özellikler gelmiştir. Daha önce görülen, yığın (stack) alanından kod çalıştırılamaması da tasarımsal bir önlemdir; bu derste anlatılanlar bunun ötesindedir.

## 2. Güvenilir Hesaplama Tabanı (TCB)

Temel kavram güvenilir hesaplama tabanıdır (Trusted Computing Base). Anlamı, çalıştırılacağına güvenilen kodun çalıştırılmasıdır. Bu, kod parçalarının dijital sertifikalarla imzalanmış olması demektir. Bir programı, örneğin bir exe dosyasındaki komutları düşünün: işlemci herhangi bir komut grubunu değil, sertifikası gelmiş ve bu sertifikanın doğruluğu garanti edilmiş bir kod parçasını çalıştırır.

Bunun önemi açılış sürecinde ortaya çıkar. İşletim sistemi dersinde de konuşulduğu gibi, bir bilgisayar sistemi çalışmaya başladığında doğal varsayım, ilk yüklenen programın işletim sistemi olacağı ve sistemin onunla ilklendirileceğidir. Ancak dönem içinde Master Boot Record üzerinden yapılan saldırılar ve "kırmızı hap, mavi hap" (Matrix) örneği konuşulmuştu. Açılış anında işlemciye doğru program yüklenmez de saldırganın öngördüğü bir şey yüklenirse, yani işletim sistemi ya da onun altındaki sanallaştırma katmanındaki hypervisor ele geçirilirse, sonrasında alınan bütün tedbirler boş ve anlamsız olur. <!-- BELİRSİZ: Altyazıda "NBR virüsü" ve "Microsoft'un sanallaştırma ortamında" deniyor; büyük olasılıkla dönem içinde anlatılan hypervisor tabanlı (mavi hap) rootkit örneği kastediliyor. -->

Bu nedenle işlemcinin çalıştıracağı kodun sertifikası olması ve işlemcinin buna göre kodu çalıştırıp çalıştırmamaya karar vermesi gündeme gelir. Sertifikanın geçerliliğini kontrol etmek için anahtar değerleri gerekir. Açık anahtar sertifika sistemlerinde ne kadar "açık anahtar" (public key) desek de işin içinde bir de özel anahtar (private key) vardır. Bu anahtarların zarar görmemesi, değiştirilmemesi ve sisteme yeni (sahte) anahtarların konmaması gerekir. Böylece işlemci, çalıştıracağı komutların kabul edilebilir, doğruluğu ve güvenliği ispat edilmiş bir kaynaktan geldiğinden emin olduktan sonra onları çalıştırır.

Bunun bir bedeli vardır: çok tedbir alınıp çok kontrol yapıldığında performans kötü etkilenir. Oysa performansın da artması gerekir.

## 3. Performans Özellikleri: Transactional Memory ve Spekülatif Yürütme

İşlemciler sürekli daha büyük veriyle çalışmak zorunda olduğu için, sık yapılan işlemleri daha verimli kılmak adına yeni komutlar ve yeni donanım özellikleri içerir.

### 3.1 Transactional Memory

Transaction kavramında ya öncesi ya sonrası vardır, ara durum gözlemlenemez. Transactional memory'de de bellekte işlem başlamadan önceki ve bittikten sonraki durum vardır (stable memory olarak da geçer). İşlem süresince o bellek gözlemlenemez; ya öncesi ya sonrası görülür. Bu tutarlılık (consistency, coherence) getirir, ama bunun da bir bedeli vardır.

### 3.2 Spekülatif Yürütme

Spekülasyon, doğruluğu tam kesinleşmemiş bir şeydir; hocanın deyişiyle "bilimsel ya da teknik bir dedikodu". İşlemci, çalıştırıp çalıştırmayacağını bilmediği bir kodu önceden çalıştırır; gerçekten o noktaya gelinirse iş zaten yapılmış olacağı için performans kazanılır.

Hoca bunu günlük hayattan şu benzetmeyle anlatır: yarı pişirilmiş ya da yalnız ısıtılıp yenebilecek hazır yemekler, marketlerde satılan ve sıcak suya atınca hazır olan çorbalar gibi. İşlemci G/Ç ya da başka bir donanım parçası için beklediği boş zamanlarda saat çevrimleri boşa geçmesin diye, gerçekte çalıştırılıp çalıştırılmayacağı belli olmayan komutları da çalıştırır ve sonuçlarını kenarda not eder.

Bu özellikler işi hızlandırır ama saldırılara da davetiye çıkarır. Bu, günümüzde güvenlik açısından çok ciddi bir araştırma alanıdır. Bu tür açıkları bulmak çok daha zordur; olayı donanım ve işlemci mimarisi düzeyinde kavramak, öyle düşünmek ve canlandırmak gerekir.

## 4. Intel SGX (Software Guard Extensions)

Ders Intel işlemcisi örneğinden gider, çünkü en yaygın kullanılan işlemcilerden biridir. Ancak ARM, PowerPC ve başka işlemcilerde de son yıllarda güvenlik için geliştirilmiş ek özellikler vardır.

Software Guard Extensions, yazılımlara koruma sağlamak için eklenen donanım ve mimari düzeyindeki eklentilerdir. Hoca bir karşılaştırma yapar: işletim sisteminde proseslerin belleklerinin birbirinden yalıtılması, yani bir prosesin diğerinin belleğine erişememesi de işlemcinin donanım düzeyinde sağladığı bir şeydir. Ama bu 70'lerden beri kullanıldığı için artık özel bir eklenti olarak değil, işin doğası olarak görülür. SGX ise bilişim sistemlerine yapılan saldırılar incelendikçe gerekliliği ortaya çıkan yeni değişikliklerdendir.

### 4.1 SGX'in Hedefleri

Slayttaki hedefler (ekrandan, 00:20:00):

- **Enclaves:** sistemin geri kalanından yalıtılmış olarak çalışan kod ve bellek.
- **Attestation:** yerel ya da uzak bir sisteme enclave içinde hangi kodun çalıştığını kanıtlamak.
- **Minimum TCB:** yalnız işlemciye güvenilir; başka hiçbir şeye güvenilmez, DRAM ve çevre birimleri güvenilmezdir; bu yüzden belleğe yapılan bütün yazmalar şifrelenir.

Enclave terimi için hoca şunu açıklar: akademik dünyada aynı kavram "jail" (hücre) ya da "compartment" diye geçer. Bazı terimler çok akademik olduğu için ticari ürünlerde doğrudan kullanılmaz; üreticiler bilimsel kavramı kendi ürünlerinde en iyi ifade edecek terimi bulur. Enclave, bir kılıf ya da hücre gibi düşünülebilir. Bugüne kadar bilinen şey, prosesin kendi bellek alanına serbestçe erişebildiğiydi. Enclave'de ise prosese ait bellek içindeki bir bölge, prosesin diğer bellek alanlarından donanım düzeyinde ayrılır.

Attestation "şahitlik etmek" demektir. Enclave bir sandbox gibi düşünülürse, attestation o sandbox içinde çalışan kod parçasının gerçekten orada çalışması gereken kod olduğuna şahitlik edilmesidir. Bu, güvenilir hesaplama tabanı fikrinin başka bir biçimde karşımıza çıkmasıdır.

Minimum TCB'de donanım düzeyinde yalnız işlemciye güvenilir: yazmaçlara ve içeriklerine, işlemcinin içinde olduğu için önbelleğe güvenilir. İşlemcinin fiziksel sınırları dışındaki hiçbir şeye, belleğe ve çevre birimlerine güvenilmez; oradan okunan ya da oraya yazılan şey değiştirilmiş olabilir. Bu yüzden son dönemde verinin belleğe şifreli yazılması bile söz konusudur. Hoca, bunun sıradan dizüstü ya da masaüstü bilgisayarlarda bulunmak zorunda olmadığını, bu özellikli işlemcilerin maliyetinin daha yüksek ve üretiminin şimdilik daha az olduğunu, kullanımın uygulamanın ihtiyacına bağlı olduğunu söyler. Burada da temel bir şart vardır: şifreleme ve çözmede kullanılan anahtarın güvenli saklanması, açıkta tutulmayıp bir enclave içinde tutulması gerekir.

### 4.2 Kullanım Alanları

**Sunucu tarafı:** Bir web sunucusunun HTTPS gizli anahtarı ele geçmemelidir, çünkü alınan trafiğin çözülmesi ve gönderilecek trafiğin şifrelenmesi tamamen bu anahtarlar üzerinden yapılır. Anahtar bir enclave içinde saklanırsa, kötü amaçlı kod enclave'e donanımsal olarak giremeyeceği için anahtara erişemez, onu bozamaz ya da çalamaz (en azından yerel senaryo düşünüldüğünde).

**Bulutta özel iş çalıştırma:** Bir bulut servis sağlayıcısında program çalıştırıldığında sağlayıcı bir sanal ortam verir. Dönem içinde görüldüğü gibi hypervisor üzerinden sanal makinenin belleğine introspection tekniğiyle doğrudan erişilebilir; yani orada bir şeyi gizli tutmak zordur. Sanal ortam bir enclave içinde çalışırsa, oranın yönetici düzeyindeki kişisi bile ne çalıştırıldığını göremez ve veriye erişemez. Belleğe yazılan verinin ve diske ya da çevre birimlerine saklanmak üzere çıkarılan verinin şifrelenmesiyle birlikte saldırı çok zorlaşır.

**İstemci tarafı:** Antivirüs ve anti-malware yazılımları virüsleri her zaman yapay zekâ ya da davranış tespitiyle bulmaz; çoğu zaman bazı özetler çıkarıp bu özetlerin hash değerleri (imzalar) üzerinden bulur. Bu imzaların açığa çıkmaması ve değiştirilmemesi gerekir; imzalar enclave içinde açılırsa saldırgana açıkta gösterilmez.

### 4.3 Enclave Nasıl Çalışır?

Slayttaki şekilde (ekrandan, 00:25:00) dış çerçeve proses belleğidir (mor). İçinde güvenilmeyen kısım (untrusted part, mavi) vardır; bu kısım illa kötü bir şey yapacak değildir, ama ele geçirilebilir. Bu kısım özel bir komutla "create enclave" der, yani bir sandbox oluşturur. Böylece yine prosesin belleği içinde, ama yalıtılmış ayrı bir bellek alanı oluşur: "proses bellek alanı içinde yalıtılmış bellek". Bu alan prosese aittir ama dışarıdan erişilemez.

Güvenilmeyen kısımdan enclave'e yalnız çağrı yapılabilir ve yalnız enclave'in çağrılabilir ilan ettiği fonksiyonlar çağrılabilir. Veriye doğrudan erişilemez; enclave içindeki her şey yalnız enclave içinden erişilebilir. Tam bir sandbox, tam bir hücre yapısıdır.

Hoca bunu banka kartlarındaki akıllı kart ve SIM kartlarla açıklar. Bu kartların içinde anahtar değerleri tutulur ve donanım yapısı sayesinde anahtarın dışarı çıkması engellenir. Şifreleme ya da çözme yapılacağı zaman veri karta gönderilir; içerideki anahtar şifreler ya da çözer ve sonucu döndürür. Arayüz bellidir, işlem içeride yapılır, sonuç dışarı döner. Enclave de böyledir: içinde fonksiyonlar ve veri vardır, doğrudan erişilemez, yalnız arayüzde tanımlı yollarla erişilir. Böylece prosesin içindeki bir bellek alanı prosesin geri kalanından korunur.

Bu, dönem içinde görülen yazılım hata yalıtımına (Software Fault Isolation) benzer: orada aynı prosesin içindeki parçaları birbirinden korumak için bellek segmentlere bölünür ve her parçanın kendisine atanmış segmente mi yoksa dışına mı eriştiği kontrol edilirdi. Enclave, benzer fikrin donanım düzeyinde ve daha güvenilir biçimde gerçekleştirilmesidir. <!-- BELİRSİZ: Altyazıda SFI'da korunan parçalar "trap" diye geçiyor; büyük olasılıkla Whisper bozması. -->

Enclave'in kodu ve verisi belleğe şifreli yazılır ve işlemci önbelleğe alınmış enclave verisine enclave dışından erişilmesini engeller. Bunun nedeni şudur: önbellek içeriği sorgulanabilir. Enclave kodu çalışırken kesintiye (preempt) uğrar ve yerine başka bir kod gelirse, bu kod önbellek içeriğini inceleyerek enclave'in üzerinde çalıştığı veriyi öğrenebilir. Bu yüzden enclave çalışmasıyla önbelleğe alınan verinin normal prosesler tarafından, hatta enclave'in ait olduğu prosesin diğer kodları tarafından erişilmemesi garanti edilmelidir. Bu da işlemciye karmaşıklık ve maliyet getirir.

### 4.4 Yeni Komutlar

Intel'de enclave için yeni komutlar vardır: ECREATE, EADD, EEXTEND, EINIT, EENTER, EEXIT (oluşturma, sayfa ekleme, içeriğin hash'ini genişletme, ilklendirme, enclave fonksiyonuna girme ve çıkma). <!-- BELİRSİZ: Komutların ayrıntılı açıklamaları slaytta (slayt 11) yazılı ama karede okunacak çözünürlükte değil; burada yalnız adları ve altyazıdaki genel anlam verildi. -->

Hoca burada bir soruya dikkat çeker: enclave'i ilklendiren adım (create enclave) güvenilmeyen kısımdadır, çünkü enclave'den itibaren her şey güvenilir, onun dışı güvenilmezdir. Enclave'i ilklendiren kötü niyetliyse ne olur? Bu, dersin başında konuşulan "işletim sistemi yerine başka bir şey yüklenirse sanal bir Matrix ortamı mı oluşur" sorusuna benzer. Bunun için tamamen açık anahtar kriptografisine dayalı yapılar vardır.

### 4.5 Gizli Bilgiyi Enclave'e Koymak: Uzak Attestation

Slaytta sorun şöyle konur (ekrandan, 00:30:00): enclave belleği etkinleştirilmeden (EINIT) önce açıktır; gizli bilgi enclave'e nasıl konur? Basitleştirilmiş uzak attestation şeması şöyledir:

- Enclave bir anahtar çifti (`pk`, `sk`) tutar ve uygulama enclave'i üzerinden `pk` ile bir rapor (report) üretilir; rapor çalışan kodun hash'ini içerir.
- Intel'in quoting enclave'i kendi gizli anahtarıyla (`sk`) bunu imzalar: `cert = [pk, report]`.
- Uzak sunucu sertifikayı doğrular (validate cert) ve gizli veriyi `E(pk, data)` olarak, yani enclave'in açık anahtarıyla şifreli gönderir.

Hocanın anlatımıyla bir Quoting Agent (quoting enclave) vardır ve enclave'de çalışacak kod parçasının ve oraya yüklenecek verinin gerçekten o kod ve o veri olduğunu garanti eder. Buna attestation, şahitlik etme denir; bir nevi noter mekanizmasıdır ve sertifikalar ile açık anahtar kriptografisine dayanır.

### 4.6 SGX'in Özeti

SGX gizli ve hassas verinin işlenmesi ve yönetilmesi için oluşturulmuş bir mimaridir. Veri, prosesin içindeki özel parçalar dışında ne prosesin kendisi ne de başka hiçbir proses tarafından okunamayacak ve değiştirilemeyecek biçimde işlenir. Attestation enclave'de çalışan kodun gerçekten çalışması gereken kod olduğunu söyler. Minimal TCB yalnız işlemciye (burada x86 işlemcisi) güvenilebileceğini, donanım birimlerine, belleğe ve denetleyicilere güvenilemeyeceğini söyler.

Ancak bu yapıyı bütün uygulamalar için kurmanın maliyeti çok yüksektir; ciddi bir güvenlik riski yoksa böyle bir yapıya gerek yoktur. Ayrıca eski (legacy) uygulamalar vardır: kaynak kodu yoktur ya da olsa bile yeniden derlemek neredeyse mümkün değildir; bunları olduğu gibi çalıştırmak gerekir. Bunlar için yalıtım ve sandbox teknikleri kullanılır; bu tür bir enclave yapısının onlar için kurulup kurulamayacağı da sorgulanması gereken bir konudur.

### 4.7 Örnek Uygulama: Birleşik Veri Üzerinde Veri Bilimi

Bu yapı hem bulut bilişim mimarilerinde hem de çok taraflı hesaplamada (multi-party computation) önemlidir. Slayttaki örnekte iki hastane vardır (ekrandan, 00:35:00). Birinci hastaneden `dataset1`, ikinci hastaneden `dataset2` gelir ve bunların birleşimi (union) üzerinde bir analiz yapılarak sonuç alınması gerekir. İki taraf da veriyi doğru kişiyle, doğru tarafla paylaştığından emin olmak ister.

Çözüm, güvenilmeyen bir ortamda (örneğin bir bulutta) hesaplamayı yapacak bir enclave kurmaktır:

- Enclave her iki hastaneye `pk, cert` gönderir. Hastaneler bunlar üzerinden enclave'in gerçekten muhatap oldukları ve bu analiz için hazırlanmış kod olduğunu anlar.
- Birinci hastane `E(pk, data1)`, ikinci hastane `E(pk, data2)` gönderir. Veri, internet üzerinde birinin eline geçse bile anlaşılmaz olsun diye şifreli yollanır.
- Enclave `data1` ve `data2` üzerinde işlemi yapar ve sonucu (result) üretir.

Slayttaki nota göre basit hesaplamalar için çok taraflı hesaplama (MPC) protokolleri kullanılabilir; daha karmaşık analizler için (güvenli) donanım enclave'i kullanılabilir. Hoca, şifreli gönderme kısmının enclave olmadan da zaten yapılan bir şey olduğunu, enclave'in farkının şu olduğunu vurgular: herkesin erişebildiği açık bir altyapıda bile işlemcinin donanımsal ve mimari özellikleriyle işlenen verinin başkaları tarafından görülmesi, elde edilmesi ve değiştirilmesi engellenir. Servisin kurulup çalıştırılacağı yer böyle bir enclave ortamı olmalı ve işlemcisi bu özellikleri desteklemelidir.

## 5. SGX'in Zayıf Noktaları

Hocanın ifadesiyle her mimarinin, her tasarımın maalesef bir kaçak noktası vardır.

### 5.1 Yan Kanallar

Derste daha önce örtülü kanal (covert channel), yani verinin fark edilmeden başka bir ortamla paylaşılması konuşulmuştu. Bir yerde hangi işlerin gerçekleştiğini, hangi işlerin çalıştırıldığını analiz etmeyi sağlayan hale ise yan kanal (side channel) denir.

Düzen şöyledir: işlemci, işletim sistemi, bir proses ve onun içinde enclave vardır; enclave belleğe tamamen şifreli erişir. Saldırgan enclave'e saldırmaz, işletim sistemine saldırır ve onu ele geçirir. Enclave'e doğrudan erişim yoktur, ama işletim sisteminde enclave'in çalışmasıyla ilgili bilgi verecek bir sürü veri vardır:

- bellek erişim desenleri, hangi adreslere erişildiği,
- işlemci önbelleklerinin durumu, enclave çalışırken ve çalışmazken ne olduğu,
- dallanmalar, sıçramalar (jump ve branch komutları), yani dal tahmincisinin durumu.

Bunlar kodun yapısı hakkında fikir verir. İşletim sistemi ele geçirilirse verinin kendisine erişilmese bile bu bilgilere erişilir; buna yan kanal analizi denir. Hocaya göre bunu engellemenin imkânı yok gibidir: kod çalıştığına, belleğe eriştiğine, okuma yazma yaptığına ve işlemcide değişikliklere yol açtığına göre bunlar gözlemlenebilir ve gözlemlendikçe fikir edinilebilir.

### 5.2 Quoting Anahtarının Çıkarılması

Attestation için kullanılan quoting enclave, üçüncü bir tarafa (önceki örnekteki hastanelere) hangi kod parçasının, örneğin hangi analizin çalıştığını kanıtlar. Bu quoting enclave de güvenilmeyen ortamdaki bir enclave içinde saklanır. Burada `PK` açık anahtar, `SK` gizli anahtardır (secret key). Soru şudur: buradaki gizli anahtar bir şekilde dışarı çıkarılabilir mi? Hocanın cevabı: neden olmasın, bunun imkânsız olduğunun bir garantisi yoktur. Bugün bilinmese bile ileride bunu mümkün kılan bir saldırı gerçekleşip `SK` elde edilirse bütün attestation mekanizması çöker. Bu yönde saldırılar da vardır; Foreshadow saldırısı bunlardan biridir.

## 6. Spectre Saldırısı

Son dönemde Foreshadow dahil pek çok saldırı çıkmıştır. Bunlardan en çok konuşulan ve bütün dünyada duyulanlardan biri Spectre saldırısıdır. Spectre kelime anlamıyla "hayalet" demektir; burada hem Speculative Execution'dan türetilmiş hem de dikkat çeksin diye seçilmiş bir terimdir.

Slaytın alt başlığı zayıf noktayı söyler: "Speed vs. security in HW" (ekrandan, 00:40:00), yani donanımda hız mı güvenlik mi. Tasarımda birden fazla hedef vardır ve bunlar çoğu zaman çelişir; biri artarken öbürü azalır. Güvenlik çok arttırılırsa hızdan, hız çok arttırılırsa güvenlikten feragat edilir. Spectre tam olarak bunun üzerine kuruludur.

Hoca, saldırının bütün teknik ayrıntılarını değil genel yapısını anlattığını, slaytların çok basitleştirilmiş olduğunu belirtir. Amaç farklı bir bakış açısı kazandırmaktır: "Bu donanımda, işlemcinin içinde oluyor, oradan nasıl bilgi çıkarılabilir ki" diye bir önyargıya sahip olmamak gerekir; bilgi çıkarılabiliyor ve Spectre bunun örneğidir.

### 6.1 Performans İşlemci Tasarımını Yönlendiriyor

Intel mimarisi bir CISC (Complex Instruction Set) mimarisidir; komutlar karmaşık olduğu için hızı belli bir noktanın üzerine çıkarmak zorlaşır. RISC mimarisinde komutlar ve yapı daha basit olduğu için hız CISC'e göre daha yukarı taşınabilir. Ancak 2004'te bile Pentium 4 3.8 GHz'e ulaşmıştı. Aradan geçen yaklaşık 16 yılda 10 ya da 15 GHz işlemci çıkmadı; yalnız saat hızını arttırma yolu tıkanmıştır.

Öte yandan işlemci hızı ciddi biçimde artsa da bellek hızını arttırmada sorun vardır. Bellekte bir gecikme vardır; bellek ne kadar hızlı olursa olsun işlemcinin hızına yetişemez ve programın çalışmasını yavaşlatan unsur olur. Bu şartlarda iki çare vardır:

- Araya bol miktarda önbellek (cache) koymak. Ama önbellek boyutu arttıkça karmaşıklık, üretim zorluğu ve maliyet artar; önbellek ancak bir yere kadar belleği işlemci hızına yaklaştırır.
- İşlemci bekleyecekse o sırada başka iş yapmak: spekülatif yürütme. İşlemci o anki işlemi hemen yapamıyorsa ve tamamlanması için bir verinin gelmesini, örneğin bir bellek erişiminin bitmesini bekliyorsa, o boş zamanı başka şeyleri çalıştırmak için harcar. Bir komutun ortasında belleğe erişilir ve erişilecek şey önbellekte değilse beklemek gerekir; işlemci ile bellek arasındaki hız uçurumu düşünüldüğünde bu sürede başka komutlar çalıştırılabilir.

### 6.2 Bellek Önbellekleri

Slaytta 4 yollu (4-way associative) bir önbellek gösterilir (ekrandan, 00:45:00). Önbellek, yakın zamanda erişilmiş 64 baytlık bellek parçalarının yerel (hızlı) kopyasını tutar. CPU adres gönderir, veri alır ya da yazar; arada önbellek, arkada büyük ve yavaş ana bellek (örneğin 16 GB SDRAM) vardır. Adres bir hash fonksiyonuyla bir kümeye (set) eşlenir; ekranda 0'dan 4'e kadar 5 küme ve her kümede 4 satır görünür, bu 4 satıra aynı anda bakılabilir.

Slayttaki örnekler:

- `2A1C0700` adresi 1 numaralı kümede bulunur ve önbellekteki verisi `9E C3 DA EE B7 D9..` olarak hızlı döner.
- `132E1340` adresi ilk istekte önbellekte değildir; ana bellekten `AC 99 17 8F 44 09..` verisi yavaş getirilir ve 3 numaralı kümeye yerleşir. Aynı adrese ikinci istek önbellekten hızlı döner.

Önbellekte olmayan veri ana bellekten önbelleğe getirilir ve çıkarılana kadar orada kalır. Önbelleğin boyutu sınırlı olduğu için yakın zamanda erişilmeyen veri, diğer verilere hızlı erişim sağlamak için önbellekten çıkarılır. Önbelleğe alma ve çıkarmanın da maliyeti vardır; bu işlem 64 baytlık bloklarla yapılır: 1 bayta, 4 bayta ya da 64 bayta ihtiyaç duyulsa da 64 bayt birden alınır ya da yazılır. Slaytın kritik notu: okumalar sistem durumunu değiştirir; yeni önbelleğe alınmış yere okuma hızlı, önbellekten atılmış yere okuma yavaştır.

> **Ders sonrası not:** Hoca 4 yollu önbelleği "aynı yapıdan 4 kopya, X ve Y dışında Z yönünde de arama" diye anlattı. Daha doğru ifadeyle, 4 yollu küme ilişkili önbellekte adres bir kümeye eşlenir ve veri o kümedeki 4 satırdan (yoldan) herhangi birine yerleşebilir; arama yalnız o kümenin 4 satırında yapılır.

### 6.3 Spekülatif Yürütme ve Dal Tahmini

Spekülatif yürütme özellikle dal (branch) noktalarında ortaya çıkar. Bir dallanmanın gerçekleşip gerçekleşmeyeceği, yani `if`'in doğru mu yanlış mı olduğu hesaplanana kadar gecikme vardır. Bu yüzden işlemcilerde bir dal tahmincisi (branch predictor) bulunur. Jump equal, jump not equal, jump zero gibi komutlar henüz yürütülmeden, işlemci komutu gördüğünde "bu yüzde 98 doğru" der ve hemen doğru kolundaki komutları yürütmeye başlar. Sonuç doğruysa hiç beklenmemiş olur; o komutları bellekten getirme süresi de kazanılmıştır. Sonuç yanlışsa işlemci "yanıldım" der ve yaptığı işi çöpe atar. Hocaya göre bu aslında boşa iş değildir, çünkü saat zaten ilerliyordu ve donanım boşta duruyordu. Sonuçta işlemci spekülatif yürütme mantığıyla, sonradan "bu dal yanlışmış" deyip çöpe attığı ve yapılmamış saydığı pek çok işlem yapar.

Slaytta iki durum karşılaştırılır (ekrandan, 00:50:00):

- **Mimari garanti (spekülasyon yokken):** Yazmaç değerleri sonunda sıralı (in-order) yürütmenin sonucuyla eşleşir. Bir komut başlar, biter, sonra diğeri başlar.
- **Spekülatif yürütme:** İşlemci düzenli olarak yanlış hesaplar yapar, sonra hataları siler. Burada sırasız (out-of-order) yürütme vardır ve sonuçlar sonradan sıraya konur; hepsi performans içindir.

Soru şudur: hata yapıp sonra hatayı silmek, sıralı yürütmeyle aynı mıdır? Cevap hayırdır. İşlemci çalışmaması gereken komutları çalıştırmıştır ve sorun, komutların gözlemlenebilir yan etkileri olabilmesidir. Dışarıdan gözlemlenebilen durum değişiklikleri oluşur; sonradan silinse bile birileri bunları gözlemleyerek elde etmemesi gereken veriyi elde edebilir. Spekülatif yürütme, yan kanal analiziyle ortaya konabilecek değişiklikler bırakır.

### 6.4 Varyant 1: Koşullu Dal Saldırısı

Spectre'nin varyantları vardır; derste Varyant 1 (conditional branch) üzerinden gidilir. Kurban kodu (ekrandan, 00:55:00):

```c
if (x < array1_size)
    y = array2[array1[x]*4096];
```

`x`'in `array1` boyutundan küçük olması gerekir ki `array1`'e düzgün erişilsin. Spekülasyon yoksa bu kod her koşulda doğru çalışır: önce `x < array1_size` kontrol edilir, doğru ya da yanlış sonucu çıkar, doğruysa `y` hesaplanır. Spekülatif yürütmede ise işlemci bir yandan `if`'i hesaplarken bir yandan da `y = ...` satırını, gelen `x` ile, `x`'in geçerli olup olmadığını bilmeden çalıştırır.

Slayttaki bellek ve önbellek durumu:

- `array1_size = 00000008`
- `array1` tabanında 8 bayt veri (değeri önemsiz).
- `array1` tabanı + 1000 adresinde gizli veri: `09 F1 98 CC 90...`
- `array2[0*4096]`, `array2[1*4096]`, ... satırlarının içeriği önemsizdir; yalnız önbellekte olup olmadıkları (cached / uncached) önemlidir.

Saldırı adımları:

1. **Dal tahmincisini eğitmek:** İşlemcinin `if` ile birlikte `y`'yi hesaplaması için dal tahmincisine bu dallanmanın doğru sonuçlandığı "enjekte edilir". Tahminci önceki durumlara bakarak olasılık hesabı yapan bir durum makinesi olduğu için, arka arkaya doğru sonuçlanan çağrılar (`x < array1_size` hep doğru) yapılır. Artık tahminci kontrolün doğru çıkacağını düşünür.
2. **Önbellekten atmak:** Hemen öncesinde `array2` ve `array1_size` önbellekten uzaklaştırılır. Bu kolaydır: çok sayıda alakasız ya da çok büyük değişkene sık erişilerek önbellekte onlar için yer açılması sağlanır.
3. **Spekülatif çalıştırmak:** Saldırgan kurbanı `x=1000` ile çağırır. `array1_size` önbellekte olmadığı için koşulun sonucu gecikir; tahminci koşulun doğru olacağını düşündüğü için işlemci `y = array2[array1[1000]*4096]` satırını yürütür. `array1[1000]` sınırların dışındadır ve değeri gizli bayt `09`'dur. İşlemci `array2[09*4096]` adresini okur ve bu satır önbelleğe gelir (yalnız o değer değil, 64 baytlık blok birden). Normalde erişilmemesi gereken bir değer spekülatif yürütme yüzünden önbelleğe alınmıştır.
4. **Hatayı fark etmek:** Sonra işlemci `x`'in `array1_size`'dan büyük olduğunu anlar, hata yaptığını görür ve sonucu yok eder. Ama sonucu yok ederken önbellekten o veriyi çıkarmaz; erişilmemesi gereken verinin izi hâlâ önbellektedir.
5. **Okuma süresini ölçmek:** Saldırgan `array2[i*4096]` için okuma sürelerini tek tek ölçer. Önbellekten okuma bellekten okumaya göre çok hızlıdır. Bir bayt için 256 olası değer denenir; `i=09` için okuma hızlıdır, diğerleri uzun sürer. Böylece gizli bayt `09` olarak ortaya çıkar.
6. **Tekrarlamak:** Bu işlem çok sayıda `x` için tekrarlanır ve bellekten saniyede yaklaşık 10 KB veri çıkarılabilir.

Hesap kontrolü (ara adım eklendi): gizli bayt `09` için erişilen konum `9 * 4096 = 36864` bayt (`0x9000`) ofsettir. 4096'lık çarpan, olası her bayt değerinin `array2` içinde birbirinden 4096 bayt, yani 64 baytlık satırlarla 64 satır uzak ayrı bir önbellek satırına düşmesini sağlar.

Hoca, bunun pek çok uç noktanın bir araya getirilmesiyle yapılan ama yapılabilen bir saldırı olduğunu vurgular.

> **Ders sonrası not:** Altyazıda hız "saniyede birkaç 10 kW" diye geçiyor; slayttaki değer "Repeat with many x (10KB/s)", yani saniyede yaklaşık 10 KB'dir.

### 6.5 JavaScript Sandbox'ını Aşmak

Aynı yöntemle bir JavaScript sandbox'ı da devre dışı bırakılabilir. Tarayıcıdaki sandbox da arka planda işlemcide çalışır ve içinde dallar vardır. Sandbox içinde çalışan kod önce dal tahmincisini dalın sonucu doğru çıkacak şekilde eğitir. Tahminci artık sonucun doğru olacağına inandığında, bir alt satırda aslında gidilmemesi gereken bir indekse gidilip oradan veri alınır ve dışarıya bilgi çıkarılabilir.

### 6.6 Varyant 2: Dolaylı Dal

Birinci varyant koşullu daldadır; ikinci varyant dolaylı daldadır (indirect branch), örneğin `jmp [rax]` gibi bir yazmacın gösterdiği adrese atlama. Burada da benzer adımlar vardır ve aslında her iki varyantta da Spectre dört aşamadan oluşur:

- **Mistrain:** dal tahmincisini kötü niyetli biçimde eğitmek.
- **Evict:** ilgili veriyi önbellekten çıkarmak.
- **Execute:** kurbanın kodunu spekülatif olarak çalıştırmak.
- **Detect:** önbellek durumundaki değişiklikten değerin ne olduğunu bulmak.

## 7. Spectre'ye Karşı Önlemler

### 7.1 Önbelleği Geri Yüklemek Yetmez

Spectre büyük bir performans kaybı olmadan engellenebilir mi? Sorun, verinin önbelleğe gelmesiydi: komutun yürütülmesi iptal edildi ama yarattığı değişiklikler iptal edilmedi ve en önemli değişiklik önbellekteydi. O zaman önbellek geri yüklenebilir (restore). Ancak spekülatif yürütmenin yan kanal analiziyle gözlemlenebilir biçimde etrafa bıraktığı değişiklikler yalnız önbellekte değildir.

Her şeyden önce bütün işlemciler çalışırken elektromanyetik radyasyon yayar. Komutlar getirilip çözülürken, komutun basitliğine ya da karmaşıklığına göre daha çok ya da daha az devre elemanı devreye girer; çekilen akım ve oluşan sıcaklık değişir. Bunlar üzerinden hangi komutun çalıştırıldığını anlamaya çalışan ve bunu büyük başarıyla yapan modeller vardır. Gelişmiş düzeneklerle işlemcinin o anda hangi komutları nasıl çalıştırdığı, hatta sonuçları bile tahmin edilebilir. Dolayısıyla asıl sorun kodun o şekilde çalışıyor olmasıdır; işlemi geri almak "olmamış gibi" göstermek anlamına gelmez ve çözüm değildir.

### 7.2 LFENCE

Intel'in hemen çıkardığı çözüm LFENCE komutudur (ekrandan, 01:00:00). Fikir, savunmasız bütün kod yollarına LFENCE koymaktır:

```c
if (x < array1_size)
    LFENCE        // processor instruction
    y = array2[ array1[x]*4096 ];
```

`if`'in hemen altına LFENCE konursa işlemci bunu gördüğünde spekülatif yürütmeyi durdurur ve sonucun tamamlanmasını bekler; bir nevi kontrol noktası konmuş olur. Bu bir işlemci komutudur ve spekülasyonu durdurduğu için sorunu çözer. Benchmark'lara göre işlemciyi çok yavaşlatmaz. Sorun şudur: bu komut elle mi yerleştirilecek, her `if`'in altına mı konacak? Hoca, spekülatif yürütme kapsamında yürütülebilen yaklaşık 188 komut olduğunu ve LFENCE'in her biri için öncesine yerleştirilmesi gerektiğini, bunu elle yapmanın imkânsız olduğunu söyler. <!-- BELİRSİZ: "yaklaşık 188 tane instruction" sayısı yalnız altyazıda geçiyor; ilgili slayt (slayt 33) karede okunacak çözünürlükte değil. --> Öte yandan her yere LFENCE koymak da çözüm değildir: benchmark yazılımlarında sonuç ne çıkarsa çıksın, gerçek hayattaki yazılımlarda durum farklı olabilir ve inanılmaz bir yavaşlık oluşur.

Bu durumda LFENCE'i derleyicinin yerleştirmesi gerekir. Ancak Microsoft'un Visual C/C++ için çıkardığı Spectre seçeneği test edildiğinde 15 durumun 13'ünde sorunun devam ettiği görülmüştür; her yeri korumak için çok daha fazla yere bu komutun konması gerekir. Hoca sonucu şöyle özetler: donanım üreticisi "Ben LFENCE ile bunu çözdüm, sen yazılımında düzgün kullanamadın, 15 durumun 13'ünde zafiyet yaşıyorsun, senin problemin benim problemim değil" der. Ama sonuçta bu hepimizin problemidir.

### 7.3 Dolaylı Dal Varyantı İçin: Bütün Dalları Kaldırmak?

İşin komik tarafı, bütün dallar kaldırılsa ne olur sorusudur. Slaytta DOOM oyunundan örnek verilir: DOOM'da sürekli sağa sola gidilir; dallar kaldırılırsa aynı mekâna bakıp önümüzden bir şeylerin kendiliğinden geçmesini beklemek gerekir. Yani dal komutlarını kaldırma şansı yoktur. Hoca tekrar vurgular: spekülatif yürütmenin özellikle devreye girdiği yer, bir karar verilip ona göre ilerlenmesi gereken dal komutlarıdır.

### 7.4 Önlemlerin Özeti ve Diğer Saldırılar

Spectre'yi hafifletmek ya da ortadan kaldırmak için alınan tedbirlerin tamamı sıkıntılı ve sorunludur. Spectre'nin aynı mantığa dayanan pek çok varyantı vardır; derste koşullu dal ve dolaylı dal halleri görüldü. Bu yüzden işlemci modelinin formal olarak ortaya konduğu ve test edildiği yaklaşımlara geçilmesi gerekir. Hoca bu alanın gerçekten açık olduğunu, güvenlikte önümüzdeki birkaç yılı zorlayacak güzel çalışmaların yapılacağı bir alan olduğunu ve lisansüstünde bilgisayar güvenliğiyle ilgilenecekler için uygun bir konu olduğunu belirtir.

Üstelik konu bitmiş değildir. Spekülatif yürütmeye dayalı başka saldırılar da vardır: Meltdown, RIDL (Rogue In-flight Data Load), Fallout, ZombieLoad, Store-to-leak forwarding. Bir yanda çok iyi görünen Software Guard Extension vardır; öbür yanda spekülatif yürütmede bir açık bulunduğunda arka arkaya kaç tane saldırının ortaya çıktığı görülür.

> **Ek bilgi (derste anlatılmadı):** Meltdown, Spectre ile aynı dönemde (büyük olasılıkla 2018 başında) duyurulan ve spekülatif yürütme sırasında kullanıcı modundaki kodun çekirdek belleğini okumasına dayanan bir saldırıdır. RIDL, Fallout ve ZombieLoad, işlemci içindeki ara tamponlardan veri sızdıran "mikromimari veri örnekleme" (MDS) ailesindendir.

## 8. İşlemci Nasıl Değerlendirilmeli?

Slayttaki son mesaj şudur (ekrandan, 01:05:00): İşlemciler benchmark'lardaki performanslarıyla ölçülür. İşlemci üreticileri benchmark'ları hızlandırmak için çok sayıda mimari özellik ekler. Yakın zamana kadar güvenlik etkileri ikinci planda kaldı; bu yüzden son üç yılda pek çok güvenlik sorunu bulundu ve önümüzdeki yıllarda büyük olasılıkla daha fazlası bulunacak.

Hoca, işlemcilerin bugüne kadar çoğunlukla mimari özellikleri ve hızlarıyla değerlendirildiğini söyler. Bellek koruma özellikleri 70'lerden beri tasarımda olduğu için zaten standart hale geldi. Ama son 3-4 yılda, özellikle Intel işlemcilerinde mimari düzeyde güvenlik açıkları ortaya çıktı. Hocaya göre ARM ve PowerPC gibi diğer işlemcilerde bu tür açıklar aynı biçimde raporlanmış değildir; anlatılanlar Intel işlemcileri için geçerlidir. Bunlara daha metodik ve daha formal çözümler gerekir.

> **Ders sonrası not:** Hoca ARM ve PowerPC'de bu tarz açıkların aynı şekilde raporlanmadığını söyledi. Büyük olasılıkla Spectre'nin bazı varyantları ARM ve IBM POWER gibi başka mimarileri de etkilediği için raporlanmıştı; Meltdown ise ağırlıklı olarak Intel işlemcilerini etkiliyordu.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00): Enclave belleği etkinleştirilmeden (EINIT) önce açıktır. Gizli bilgi enclave'e nasıl konur?

> **Cevap (derste verildi):** Uzak attestation ile. Enclave'in `pk`'si ve çalışan kodun hash'ini içeren rapor, Intel'in quoting enclave'i tarafından kendi gizli anahtarıyla imzalanır: `cert = [pk, report]`. Uzak taraf sertifikayı doğrular ve gizli veriyi `E(pk, data)` olarak şifreli gönderir. Böylece veri yalnız doğrulanmış koda sahip enclave tarafından açılabilir.

**Soru 2** (derste sözlü, 00:33:00; ekranda "Can we run analysis on union(dataset1, dataset2)?"): İki hastane, verilerini birbirine açmadan, birleşik veri üzerinde nasıl analiz yaptırabilir?

> **Cevap (derste verildi):** Güvenilmeyen bir ortamda (bulut) bir enclave kurulur. Enclave her iki tarafa `pk, cert` gönderir; taraflar sertifikadan enclave'deki kodun beklenen analiz kodu olduğunu doğrular ve verilerini `E(pk, data1)`, `E(pk, data2)` olarak gönderir. Enclave birleşim üzerinde analizi yapıp yalnız sonucu verir. Basit hesaplamalarda MPC protokolleri de kullanılabilir.

**Soru 3** (derste sözlü, 00:38:45): Quoting enclave'deki gizli anahtar (`SK`) bir şekilde dışarı çıkarılabilir mi? Çıkarılırsa ne olur?

> **Cevap (derste verildi):** İmkânsız olduğunun bir garantisi yoktur. Bir saldırıyla `SK` elde edilirse saldırgan istediği koda sahte attestation verebilir ve bütün attestation mekanizması çöker. Foreshadow bu yönde bir saldırıdır.

**Soru 4** (ekrandan, 00:50:00): Hata yapıp sonra hataları silmek (spekülatif yürütme), sıralı yürütmeyle aynı mıdır?

> **Cevap (derste verildi):** Hayır. İşlemci çalışmaması gereken komutları çalıştırmıştır ve bu komutların, örneğin önbellek durumunda, gözlemlenebilir yan etkileri kalır. Sonuçlar silinse bile yan kanal analiziyle bu izlerden gizli veri elde edilebilir.

**Soru 5** (derste sözlü, 00:55:03): Spectre Varyant 1'de işlemci hatalı spekülasyonun sonucunu yok ederken önbellekten o veriyi de çıkarır mı? Saldırgan gizli baytı nasıl bulur?

> **Cevap (derste verildi):** Çıkarmaz. `x=1000` için spekülatif olarak okunan gizli bayt `09`, `array2[09*4096]` satırını önbelleğe getirmiştir ve bu satır önbellekte kalır. Saldırgan `array2[i*4096]` için 256 olası `i` değerinin okuma süresini ölçer; yalnız `i=09` hızlı okunur (önbellekte), diğerleri yavaştır. Böylece gizli bayt `09` bulunur.

**Soru 6** (derste sözlü, 00:57:53): Spectre büyük bir performans kaybı olmadan engellenebilir mi?

> **Cevap (derste verildi):** Kolay değil. Önbelleği geri yüklemek yetmez, çünkü elektromanyetik yayılım, akım ve sıcaklık gibi başka yan etkiler de kalır. LFENCE spekülasyonu durdurur ama elle her yere konamaz, her yere konursa gerçek yazılımlar çok yavaşlar; derleyici seçeneği de testlerde 15 durumun 13'ünde yetersiz kalmıştır. Bütün dalları kaldırmak da mümkün değildir. Formal işlemci modellerine dayalı çözümler gerekir.

## Dersin Toparlaması

Bu kapanış dersinde işlemcinin güvenilir hesaplama tabanının merkezi olduğu, ama tasarımda hep performansın öne çıktığı görüldü. Bir yanda Intel SGX gibi güvenlik özellikleri var: enclave'ler proses belleği içinde donanımla yalıtılmış, belleğe şifreli yazılan bölgeler sağlar; attestation enclave'de hangi kodun çalıştığını açık anahtar kriptografisiyle kanıtlar; minimum TCB yalnız işlemciye güvenir. Bu sayede HTTPS anahtarı saklama, bulutta gizli iş çalıştırma ve birden fazla kurumun verisi üzerinde güvenli analiz gibi uygulamalar mümkün olur. Öte yandan SGX, işletim sistemi üzerinden yapılan yan kanal analizine ve quoting anahtarının çalınması gibi saldırılara karşı savunmasızdır.

Diğer yanda performans için eklenen spekülatif yürütme ve önbellekler, Spectre gibi saldırılara kapı açar. Spectre dal tahmincisini yanlış eğitme, önbellekten atma, spekülatif çalıştırma ve önbellek durumundan veriyi bulma adımlarıyla işlemcinin "silinen" hatalarından gizli veriyi sızdırır. LFENCE, derleyici seçenekleri ya da dalları kaldırmak gibi önlemlerin hepsi sorunludur; Meltdown, RIDL, Fallout ve ZombieLoad gibi yeni saldırılar da gösteriyor ki işlemcileri yalnız hızlarıyla değerlendirmek yetmez, daha formal ve metodik güvenlik çözümleri gerekir. Hoca bu alanı önümüzdeki yılların açık bir araştırma alanı olarak gösterdi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
