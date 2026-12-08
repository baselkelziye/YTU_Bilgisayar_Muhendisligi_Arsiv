# Ders 14 Çalışma Özeti: İşlemci Güvenliği (Intel SGX ve Spectre Saldırısı)

## Genel Konular

- İşlemci ve güvenilir hesaplama tabanı (Trusted Computing Base, TCB)
  - İşlemci TCB'nin parçasıdır, ama ilk işlemcilerden beri temel hedef performanstır; güvenlik ikinci planda kalabilir (ekrandan, 00:10:00).
  - Güvenlik tasarım bittikten sonra eklenmeye çalışılırsa hem zafiyet açık kalır hem zaman ve para kaybı olur.
  - TCB fikri: işlemci yalnız dijital sertifikayla imzalanmış, doğruluğu garanti edilmiş kaynaktan gelen kodu çalıştırır.
  - Açılışta işletim sistemi ya da hypervisor yerine saldırganın kodu yüklenirse sonraki bütün tedbirler anlamsız olur (dönem içinde konuşulan MBR saldırıları ve "kırmızı hap / mavi hap" örneği hatırlatılır).
  - Sertifika doğrulaması için anahtarlar gerekir; özel anahtarın değiştirilmemesi ve sisteme sahte anahtar konmaması gerekir.
- Performans için eklenen ama saldırıya kapı açan özellikler
  - Transactional memory: bellekte işlemin yalnız öncesi ve sonrası gözlemlenir, ara durum görülmez; tutarlılık (consistency, coherence) sağlar.
  - Spekülatif yürütme (speculative execution): işlemci boşta beklerken, çalıştırılıp çalıştırılmayacağı henüz belli olmayan komutları önceden çalıştırır ve sonucu kenarda tutar.
  - Bu özellikler hız kazandırır ama saldırılara "davetiye çıkarır"; aktif bir araştırma alanıdır (ekrandan, 00:10:00).
- Intel SGX (Software Guard Extensions) hedefleri (ekrandan, 00:20:00)
  - Enclave: sistemin geri kalanından yalıtılmış kod ve bellek.
  - Attestation: yerel ya da uzak sisteme enclave içinde hangi kodun çalıştığını kanıtlamak.
  - Minimum TCB: yalnız işlemciye güvenilir; DRAM ve çevre birimleri güvenilmezdir, bu yüzden belleğe yapılan bütün yazmalar şifrelenir.
- SGX kullanım alanları
  - Sunucu tarafı: web sunucusunun HTTPS gizli anahtarı enclave içinde tutulursa kötü amaçlı yazılım anahtara erişemez.
  - Bulutta özel iş çalıştırma: bulut yöneticisi bile enclave'deki kodu ve veriyi göremez (hypervisor üzerinden introspection ile sanal makine belleğine erişilebildiği hatırlatılır).
  - İstemci tarafı: antivirüs imzaları (hash tabanlı özetler) enclave içinde açılır, saldırgana açıkta gösterilmez.
- Enclave nasıl çalışır (ekrandan, 00:25:00)
  - Proses belleğinde güvenilmeyen kısım özel bir komutla "create enclave" der; proses bellek alanı içinde yalıtılmış ayrı bir bölge oluşur.
  - Dışarıdan yalnız enclave'in çağrılabilir ilan ettiği fonksiyonlar çağrılır; veriye doğrudan erişilemez.
  - Benzetme: banka kartı/SIM kartındaki akıllı kart anahtarı dışarı vermez, veriyi alıp içeride şifreler ya da çözer, sonucu döndürür.
  - Enclave kodu ve verisi ana belleğe şifreli yazılır; işlemci önbelleğe alınmış enclave verisine enclave dışından (aynı prosesin diğer kodu dahil) erişimi engeller.
  - Yeni komutlar: ECREATE, EADD, EEXTEND, EINIT, EENTER, EEXIT.
- Uzak attestation (basitleştirilmiş) (ekrandan, 00:30:00)
  - Sorun: enclave belleği etkinleştirilmeden (EINIT) önce açıktır; gizli bilgi enclave'e nasıl konur?
  - Enclave bir anahtar çifti (pk, sk) üretir; Intel'in quoting enclave'i kendi gizli anahtarıyla `cert = [pk, report]` imzalar; rapor kodun hash'ini içerir.
  - Uzak sunucu sertifikayı doğrular, sonra veriyi `E(pk, data)` olarak şifreli gönderir. Bu bir "noter" mekanizmasıdır.
- Örnek uygulama: birleşik (federated) veri üzerinde veri bilimi (ekrandan, 00:35:00)
  - İki hastane verilerinin birleşimi üzerinde analiz ister, ama verinin doğru tarafa gittiğinden emin olmak ister.
  - Güvenilmeyen ortamdaki (bulut) enclave her iki hastaneye `pk, cert` gönderir; hastaneler `E(pk, data1)` ve `E(pk, data2)` yollar; enclave sonucu üretir.
  - Basit hesaplamalarda çok taraflı hesaplama (MPC) da kullanılabilir; karmaşık analiz için donanım enclave'i önerilir.
- SGX'in zayıflıkları
  - Yan kanal (side channel): saldırgan işletim sistemini ele geçirir; bellek erişim desenleri, önbellek durumu ve dal tahmincisi durumu gözlemlenerek enclave verisi hakkında bilgi sızar; engellemek çok zordur.
  - Quoting enclave'in gizli anahtarı (sk) bir gün çıkarılırsa bütün attestation mekanizması çöker; Foreshadow saldırısı bu yöndedir.
- Spectre saldırısı: donanımda hız ve güvenlik çatışması
  - Saat hızı tıkandı: Pentium 4 2004'te 3.8 GHz'e ulaşmıştı, bugün 10-15 GHz işlemci yok.
  - Bellek gecikmesi işlemciye yetişemiyor; çare önbellek ve beklerken iş yapmak, yani spekülatif yürütme.
  - Önbellek 64 baytlık parçalarla çalışır; yeni önbelleğe alınmış adrese okuma hızlı, atılmış (evicted) adrese okuma yavaştır (ekrandan, 00:45:00).
  - Dal tahmincisi (branch predictor) geçmişe bakarak koşulun sonucunu tahmin eder; yanlışsa yapılan iş çöpe atılır.
  - Spekülatif yürütmede işlemci yanlış hesaplar yapıp sonra siler; ama komutların gözlemlenebilir yan etkileri kalır (ekrandan, 00:50:00).
- Spectre Varyant 1 (koşullu dal) (ekrandan, 00:55:00)
  - Kurban kodu: `if (x < array1_size) y = array2[array1[x]*4096];`
  - Saldırgan dal tahmincisini "doğru" sonucuna eğitir, `array2` ve `array1_size`'ı önbellekten atar, `x=1000` ile çağırır.
  - Spekülatif olarak sınır dışı `array1[1000]` (gizli bayt 09) okunur ve `array2[9*4096]` önbelleğe gelir; işlemci hatayı anlayıp sonucu siler ama önbellek durumu kalır.
  - Saldırgan `array2[i*4096]` için okuma süresini ölçer; `i=09` hızlıdır, gizli bayt ortaya çıkar. Çok sayıda `x` ile yaklaşık 10 KB/s okunur.
  - Aynı yolla JavaScript sandbox'ı da aşılabilir.
- Spectre Varyant 2 (dolaylı dal, örn. `jmp [rax]`)
  - Dört adım: mistrain (yanlış eğit), evict (önbellekten at), execute (spekülatif çalıştır), detect (önbellek durumundan değeri bul).
- Spectre'ye karşı önlemler ve sorunları
  - Önbelleği geri yüklemek yetmez: elektromanyetik yayılım, çekilen akım ve sıcaklık gibi başka gözlemlenebilir yan etkiler vardır.
  - LFENCE: koşulun hemen altına konan bu işlemci komutu spekülatif yürütmeyi durdurur (ekrandan, 01:00:00). Elle her yere koymak imkânsız, her yere koymak ise gerçek yazılımlarda ciddi yavaşlık getirir.
  - Derleyici seçeneği (Microsoft Visual C/C++ Spectre seçeneği) testlerde 15 durumun 13'ünde zafiyeti kapatamamış.
  - Bütün dalları kaldırmak mümkün değildir (DOOM örneği).
  - Spectre'nin birçok varyantı vardır; formal işlemci modelleri gerekir. Meltdown, RIDL, Fallout, ZombieLoad, Store-to-leak forwarding gibi başka spekülatif yürütme saldırıları da çıkmıştır.
- İşlemci nasıl değerlendirilmeli (ekrandan, 01:05:00)
  - İşlemciler benchmark performansıyla ölçülür; üreticiler hızlandırmak için çok sayıda mimari özellik ekler, güvenlik ikinci planda kalmıştır.
  - Son yıllarda çok sayıda güvenlik açığı bulundu, ileride daha fazlası bulunacak.

## Hocanın Özellikle Vurguladığı Kısımlar

- Açılışta yüklenen kodun güvenilir olması şarttır
  - İlk yüklenen işletim sistemi ya da hypervisor ele geçirilmişse sonradan alınan bütün tedbirler boşa gider.
- Hız ve güvenlik çoğu zaman çelişir
  - Güvenlik arttıkça hızdan, hız arttıkça güvenlikten feragat edilir; Spectre bu çatışmanın üzerine kuruludur.
- "Hata yapıp silmek" sıralı yürütmeyle aynı değildir
  - İşlemci iptal ettiği komutların sonucunu siler, ama önbellek gibi yerlerde bıraktığı durum değişikliği yan kanal ile gözlemlenebilir.
- Donanımdan bilgi sızdırılamaz önyargısına kapılmamak
  - Saldırı işlemcinin içinde gerçekleşse de veri dışarı çıkarılabiliyor; Spectre bunun örneğidir.
- Yan kanal analizi engellenmesi çok zor bir saldırıdır
  - Çalışan kod belleğe erişir, işlemcide değişiklik yapar; bunlar gözlemlenebilir.
- Önlemlerin tamamı sorunludur ve alan açıktır
  - Hoca konuyu lisansüstünde güvenlikle ilgilenecekler için önümüzdeki yılların araştırma alanı olarak gösterdi.

## Kısa Tekrar Notları

- TCB: işlemci yalnız güvenilir ve imzalı kodu çalıştırmalı.
- Performans özellikleri: transactional memory, spekülatif yürütme; ikisi de saldırı yüzeyi.
- SGX = enclave + attestation + minimum TCB (yalnız işlemciye güven, bellek şifreli).
- Enclave: proses belleği içinde yalıtılmış bölge; yalnız tanımlı arayüzden çağrılır; kod ve veri belleğe şifreli yazılır.
- Komutlar: ECREATE, EADD, EEXTEND, EINIT, EENTER, EEXIT.
- Remote attestation: quoting enclave `sk` ile `cert = [pk, report]` imzalar, rapor kodun hash'ini içerir; sunucu doğrular, `E(pk, data)` yollar.
- SGX zayıflıkları: işletim sistemi üzerinden yan kanal; quoting anahtarının çalınması (Foreshadow).
- Önbellek 64 baytlık bloklarla çalışır; önbellekteki adres hızlı, dışındaki yavaş okunur.
- Spectre V1 adımları: dal tahmincisini eğit, `array2` ve `array1_size`'ı önbellekten at, `x=1000` ile çağır, `array2[i*4096]` okuma süresini ölç.
- Spectre genel adımları: mistrain, evict, execute, detect.
- V1 koşullu dal, V2 dolaylı dal.
- LFENCE spekülasyonu durdurur ama yerleştirme sorunu var; derleyici seçeneği de yetersiz kaldı.
- Meltdown, RIDL, Fallout, ZombieLoad, Store-to-leak forwarding: diğer spekülatif yürütme saldırıları.

## Detaylı Açıklamalar

- **Neden işlemci güvenliği?** İşlemci, güvendiğimiz hesaplama tabanının (TCB) merkezidir. Ancak tasarımın ana hedefi hep daha hızlı, daha geniş veriyle çalışan, daha çok çekirdekli işlemci olmuştur. Yığın (stack) üzerinden kod çalıştırmayı engelleyen tasarım değişiklikleri gibi önlemler zaten vardı; bu derste bunun ötesindeki, son yıllarda eklenen güvenlik özellikleri ve mimariden doğan zafiyetler ele alınır. Proseslerin belleklerinin birbirinden yalıtılması da donanımla sağlanır, ama 70'lerden beri var olduğu için artık "özel eklenti" değil işin doğası sayılır.

- **Spekülatif yürütmenin mantığı.** İşlemci G/Ç ya da bellek beklerken saat çevrimlerini boşa harcamamak için, gerçekten gerekip gerekmeyeceğini bilmediği komutları önceden çalıştırır. Hocanın benzetmesiyle bu, ısıtıp hemen yenen yarı hazır yemek ya da sıcak suya atılan hazır çorba gibidir: gerekirse hazır olur. Dal komutlarında (jump equal, jump not equal gibi) dal tahmincisi geçmişe bakarak "bu yüzde 98 doğru" der ve o yolun komutlarını yürütmeye başlar. Tahmin doğruysa beklemeden kazanılır, yanlışsa iş çöpe atılır; zaten donanım boşta olduğu için "boşa iş" sayılmaz. Spekülasyon yoksa mimari garanti vardır: komutlar sırayla başlar ve biter, yazmaç değerleri sıralı yürütmenin sonucuyla eşleşir. Spekülasyonda ise sırasız (out-of-order) yürütme olur ve sonuçlar sonra sıraya konur.

- **SGX enclave'i ve yazılım hata yalıtımıyla (SFI) ilişkisi.** Enclave, akademik "jail" ya da "compartment" kavramının ticari üründeki karşılığıdır. Proses belleği içinde bir bölge donanım düzeyinde diğer bölgelerden ayrılır. Bu, dönem içinde görülen yazılım hata yalıtımında (Software Fault Isolation) aynı proses içindeki parçaları segmentlere bölüp segment kontrolü yapma fikrinin donanımda ve daha güvenilir biçimde yapılmasına benzer. <!-- BELİRSİZ: Altyazıda SFI'da korunan parçalar için "trap" deniyor; büyük olasılıkla Whisper bozması, kastedilen modül ya da kod parçası. --> Önbellek her proses tarafından sorgulanabildiği için, enclave kodu kesintiye uğrayıp yerine başka kod geldiğinde önbellek içeriğinden enclave verisi öğrenilebilir; bu yüzden işlemci önbelleğe alınmış enclave verisine dışarıdan erişimi engellemek zorundadır. Bu, işlemciye karmaşıklık ve maliyet getirir.

- **Attestation ve enclave'i kimin başlattığı sorusu.** Enclave'i oluşturan kod güvenilmeyen kısımdadır. Kötü niyetliyse, açılışta işletim sistemi yerine başka şey yüklenmesi senaryosuna benzer bir durum doğar. Bu yüzden açık anahtar kriptografisine dayalı attestation gerekir: quoting enclave, enclave'de çalışan kodun ve verinin gerçekten beklenen kod ve veri olduğunu bir noter gibi kanıtlar. Ancak SGX her uygulama için maliyetlidir ve kaynak kodu olmayan ya da yeniden derlenemeyen eski (legacy) uygulamalara uygun değildir; bunlar için klasik yalıtım ve sandbox teknikleri kalır.

- **Yan kanal ve örtülü kanal.** Derste daha önce örtülü kanal (covert channel), verinin fark edilmeden başka bir ortamla paylaşılması olarak görülmüştü. Yan kanal ise çalışan işler hakkında analiz yapmayı sağlayan yoldur. SGX'te saldırgan enclave'e değil işletim sistemine saldırır; işletim sistemi enclave'in bellek erişim desenlerini, önbellek durumunu, hangi adreslere eriştiğini ve dallanma davranışını görebilir. Veri şifreli olsa bile bu gözlemlerden fikir edinilir.

- **Önbellek örneği (ekrandan, 00:45:00).** Slaytta 4 yollu (4-way associative) önbellek vardır: adresin hash'i bir kümeye (set) eşlenir, her kümede 4 satır bulunur; ekranda 0-4 numaralı 5 küme görünür. `2A1C0700` adresi 1 numaralı kümede `9E C3 DA EE B7 D9..` verisiyle, `132E1340` adresi 3 numaralı kümede `AC 99 17 8F 44 09..` verisiyle önbellektedir. Önbellekte olmayan veri yavaş ana bellekten getirilir ve çıkarılana kadar önbellekte kalır. Okumalar sistem durumunu değiştirir: yeni önbelleğe alınmış yere okuma hızlı, atılmış yere okuma yavaştır.

- **Spectre Varyant 1 adım adım (ekrandan, 00:55:00).** Bellekte `array1_size = 00000008`, `array1` tabanında 8 bayt veri, `array1` tabanı+1000 adresinde ise gizli veri `09 F1 98 CC 90...` vardır. Saldırgan önce dal tahmincisini koşul hep doğru çıkacak şekilde eğitir, sonra çok sayıda alakasız veriye erişerek `array2` ve `array1_size`'ı önbellekten atar. `x=1000` ile çağrıda `array1_size` önbellekte olmadığı için koşulun sonucu gecikir; tahminci "doğru" der ve işlemci sınır dışı `array1[1000]` = `09` değerini okuyup `array2[09*4096]` adresine erişir (bayt ofseti 36864). Bu satır önbelleğe gelir. Koşul sonunda yanlış çıkınca işlemci sonucu siler ama önbelleği temizlemez. Saldırgan `array2[i*4096]` için 256 değeri tek tek dener ve okuma sürelerini ölçer; yalnız `i=09` hızlıdır, gizli bayt ortaya çıkar. 4096 çarpanı, her olası bayt değerinin ayrı bir önbellek satırına düşmesini sağlar (64 baytlık satırlarla 4096 bayt 64 satır arayla). Bu işlem çok sayıda `x` için tekrarlanarak saniyede yaklaşık 10 KB okunur.

- **Önlemlerin neden yetmediği.** Sorunun önbellekte kalan iz olduğu düşünülüp önbellek geri yüklenebilir; ama işlemciler komut getirip çözerken elektromanyetik yayılım yapar, komutun karmaşıklığına göre akım ve sıcaklık değişir ve bunlardan hangi komutun çalıştığını büyük başarıyla bulan modeller vardır. Intel'in LFENCE önerisi `if (x < array1_size)` satırının altına konduğunda spekülasyonu durdurup sonucun beklenmesini sağlar; benchmark'larda çok yavaşlatmadığı söylenir, ancak bunun hangi yerlere konacağı sorundur. Donanım üreticisi "çözdüm, yazılımcı düzgün kullanamadı" der; hocanın ifadesiyle "sonuçta hepimizin problemi". Bütün dalları kaldırmak da mümkün değildir; slayttaki DOOM örneğinde dalsız sürüm çok yavaş kalır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
