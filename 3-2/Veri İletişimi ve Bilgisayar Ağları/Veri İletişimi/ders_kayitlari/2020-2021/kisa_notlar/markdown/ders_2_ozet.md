# Ders 2 Çalışma Özeti: Veri İletim Teknikleri ve İletim Ortamları

## Genel Konular

- İletim ortamı (medium) ve özellikleri
  - Medium, gönderilen verinin karşı tarafa ulaşana kadar içinde bulunduğu ortamdır. Bakır kablo, fiber optik kablo ya da hava olabilir.
  - Slayttaki ortam özellikleri (ekrandan, 00:10:00): mekanik bağlantıyı sağlayan konnektör tipi, hat (kablo) sayısı, sinyal tipi, amaç ve ortamın izin verdiği ölçüde frekans, genlik ve faz ayarı.
  - Bakır kablodan elektrik geçtiği için manyetik alan oluşur. Kablo hem çevresini etkiler hem de dış elektriksel etkilerden etkilenir.
- Paralel iletim
  - Birden fazla bit aynı clock darbesinde ayrı veri hatlarından gönderilir. Tipik örnekte 8 veri hattıyla bir byte tek seferde gider.
  - Eski yazıcı portlarında kullanıldı. DB-25 ve 36 pinli Centronics konnektörlerinde yalnız 8 pin veridir (Data bit 0-7). Diğer pinler Strobe, Busy, Paper out, Acknowledge, Error, Reset, Select gibi kontrol hatları ve topraktır (ekrandan, 00:15:00).
  - Standart paralel arayüz yaklaşık 155 kByte/s hıza ve 7,5 m kablo uzunluğuna ulaşır. Geliştirilmiş paralel yöntemler (EPP/ECP) yaklaşık 3 MB/s hıza çıkar. <!-- BELİRSİZ: altyazıda "EGP ve EPP" geçiyor, büyük olasılıkla EPP ve ECP kastediliyor. -->
  - Çok sayıda hat maliyeti artırır, uzun mesafede senkronizasyon ve kablo kalitesi sorun olur. Bu yüzden paralel port günümüzde pek kullanılmıyor.
- Seri iletim
  - Bitler tek bir veri hattından zaman sırasıyla gönderilir. Full-duplex iletişimde ayrı alış (RX) ve veriş (TX) hatları kullanılır, çünkü tek hatta eşzamanlı çift yön ek teknik ister ve hızı düşürür.
  - RS-232-C (ekrandan, 00:25:00): 9 tel (RX, TX, GND ve 6 akış kontrol teli), 155 kbit/s, 15 m. NRZ-L kodlamada $-15$ ile $-5$ V arası 1, $+5$ ile $+15$ V arası 0 anlamına gelir. Veri gönderilirken hatta $-5$ ile $+5$ V arası bir değer olmaz.
  - RS-422 aynı mantıkla daha uzun kablolarda (hocanın verdiği değerle yaklaşık 300 m) çalışır.
  - Kablo uzunluk sınırları, belli bir mesafeden sonra hata oranının hızla (üstel olarak) artması nedeniyle konur. Hatalı veri yeniden istendiği için etkin hız düşer.
- Asenkron (eşzamansız) seri iletim
  - Basit ve ucuzdur. İki tarafın ritmi aynı değildir, mesajın başı ve sonu ek bitler olmadan anlaşılamaz. Alıcı ve verici her bitin hatta ne kadar kalacağında anlaşmalıdır (ekrandan, 00:35:00).
  - Start biti 0 (pozitif gerilim) olur. 8-N-1 düzeninde 1 start + 8 veri + 1 stop biti gider, parity yoktur, önce en az anlamlı bit (LSB) gönderilir.
  - 7 bitlik veri, start, stop ve even parity ile gönderilen bir düzen de vardır.
  - Stop biti normal bitten uzundur (1,5-2 bit süresi).
  - Her 8 bit için 10 bit gider. Kayıp toplam içinde %20, veriye göre %25 olur.
  - Byte'lar arasında değişken süreli boşluklar (gap) vardır (ekrandan, 00:40:00). Boşluktan sonra gelen 0 start biti olarak algılanır.
  - Zaman kayması (time skew): iki tarafın işlem hızı farkı %5 ise kayma her bitte birikir, slaytta 8. bit için %45 yazıyor (ekrandan, 00:45:00). Bu yüzden bir seferde 7-8 bit gönderilir.
  - Çevirmeli (dial-up) bağlantılar asenkron seri iletişimi taşıyıcı sinyalle (carrier signal) kullanıyordu.
- Senkron (eşzamanlı) seri iletim
  - Tek gönderimde 1000 byte'tan büyük veri taşınabilir. Hatta veri yokken de senkronizasyonu korumak için özel bir bit dizisi dolaşır. Bilgi ortak bir zamanlama işaretine göre aktarılır (ekrandan, 00:50:00).
  - Bazı tekniklerde clock ayrı bir kablodan gönderilir. Bu yöntem pahalıdır ve daha çok kısa mesafede kullanılır.
  - Mantıksal senkronizasyon için verinin önüne preamble, sonuna postamble bit dizileri eklenir (en çok yaklaşık 100 bit). HDLC'de bu kontrol bitlerinin toplamı 48 bittir.
  - Kablo sayısı: hocaya göre asenkron seri iletişim 2, senkron seri iletişim 4 kabloyla kurulabilir.
- Eşzamanlı ve eşzamansız iletimin karşılaştırması (ekrandan, 01:20:00)
  - Eşzamanlı: bitler çok daha verimli kullanılır, hata kontrolü daha iyidir, iletim hızı yüksektir.
  - Eşzamansız: basit ve ucuzdur. Zamanlama için ek çaba gerekir, hız sınırlıdır, hata kontrolü parity ile sınırlıdır, start/stop bitleri yüzünden %20 kayıp vardır.
- DTE ve DCE
  - DCE (Data Circuit-terminating Equipment) modemdir. DTE (Data Terminal Equipment) modeme bağlanan bilgisayar, akıllı telefon, yazıcı, faks gibi cihazlardır.
  - İletişim DTE → DCE → (ağ) → DCE → DTE şeklinde olur. Senkronizasyon gibi işleri DCE cihazlar yapar.
  - Farklı markaların cihazları de facto ve de jure standartlar sayesinde birbirini anlar.
- İletim ortamı türleri: kablo, ışık, radyo dalgası (ekrandan, 01:35:00)
  - Radyo dalgaları: Wi-Fi (2,4 GHz ve 5 GHz), mobil şebeke, radyo ve uydu yayını.
  - Işık: fiber optik kablonun içinde ya da havada (ışık yayan modem). Işık duvardan geçmez, verici doğrudan görülmelidir. Kullanılan ışık insan gözünün göremediği türdendir.
- Ömür ve maliyet karşılaştırması (ekrandan, 01:40:00)
  - Kablolama en uzun ömürlü ve en ucuz bileşendir. Sırayla LAN teknolojisi, bilgisayar teknolojisi ve yazılım gelir. Yazılımın maliyeti en yüksek, ömrü en kısadır.
  - Moore yasasına göre bilgisayar donanımı yaklaşık 18 ayda bir iki kat iyileşir. Transistörlerde fiziksel sınıra yaklaşıldığı için bu gidişin sürmesi zorlaşmıştır.
- Guided (kılavuzlu) ortamlar
  - Koaksiyel kablo (ekrandan, 02:00:00): AUI (Attachment Unit Interface), Ethernet. Kalın (thick) türü 10 mm, ince (thin) türü 5 mm. Ortada bakır iletken, plastik yalıtım, manyetik alanı azaltan alüminyum shield ve dış plastik kılıf bulunur. Kalın kablolarda transceiver'a "vampir" bağlantı kullanılır, ince kablolar T konnektörle çoklanır.
  - Bükümlü çift (twisted pair) (ekrandan, 02:05:00): DGM (Data Grade Medium), CAT kablolar, 2-12 twist/step, farklı renkler. Bükümün amacı elektromanyetik etkiyi azaltmak ve dış etkinin çiftteki iki tele eşit dağılmasını sağlamaktır.
  - Üç tür vardır: UTP (shield yok, slaytta 100 m = 90 m + 10 m), ScTP (kablonun tamamını saran shield) ve STP (hem dışta hem de her çiftin üzerinde shield).
  - UTP kategori ölçütleri (ekrandan, 02:30:00): sinyal frekansı, tel uzunluğu, doğru bağlantı, attenuation, NEXT, PSNEXT, FEXT, ELFEXT, PSELFEXT.
  - CAT 5e: gigabit Ethernet, ikişerli 4 çift, propagation delay ve skew (en yavaş ile en hızlı çift arasındaki fark).
  - Konnektörler: RJ45 Cat 5e/6/6A için, GG45 Cat 7/7A için kullanılır (ekrandan, 02:30:00). Konnektör kalitesi de hızı etkiler.
  - AWG kodu kablonun kalınlığını belirten uluslararası bir standarttır (ör. 22 ve 24 AWG).
- Fiber optik kablolar
  - Yaklaşık 300.000 km/s ışık hızı, 100 Gbps ve üstü (500 Gbps'e ulaşılmış). Katmanlar: core (cam çekirdek), cladding (ışığı içeride tutan cam), primary buffer, secondary buffer (ekrandan, 02:35:00). Dış ortam kablolarında ek olarak zırh (armor) ve dış kılıf bulunur.
  - Single mode: dar çekirdek, ışık sekmeden düz gider, aynı anda tek ışın.
  - Multimode: geniş çekirdek, birden fazla ışın. Step index'te ışın duvarlara sık çarpar, dispersiyon yüksektir. Graded index'te ışınlar daha az kırılarak toplanır, dispersiyon azalır, bant genişliği artar.
  - Işık kaynakları: LED (odaklanamaz, bant genişliği düşük) ve ILD (Injection Laser Diode, odaklanabilir, daha verimli). Alıcı taraf photodiode'dur.
  - Avantajları: yüksek bant genişliği, elektromanyetik etkiden bağımsızlık, düşük zayıflama, daha az yer kaplama, dinlemeye karşı daha güvenli olma.
  - Dikkat edilecekler: iki uçtaki çekirdekler tam örtüşmeli (ekrandan, 02:45:00). Toz, kir, yağ ve çizik iletimi bozar. Kablo belli bir açıdan fazla bükülmemeli, kullanılmayan konnektörler kapakla korunmalı. Lazer ışığına bakılmamalı.
- Unguided (kılavuzsuz) ortamlar
  - Veri atmosfer üzerinden taşınır. Elektromanyetik spektrumda radyo dalgaları, mikrodalga, kızılötesi, görünür ışık, morötesi, X ışını ve gama ışını sıralanır (ekrandan, 02:50:00).
  - Yayılım: yer dalgası (ground propagation) yaklaşık 2 MHz'e kadar, iyonosfer üzerinden gök dalgası 2-30 MHz, görüş hattı (line of sight) 30 MHz üstü.
  - Radyo frekansları: yaklaşık 3 kHz-1 GHz. Televizyon ve radyo yayını, çok yönlü (omnidirectional), duvardan geçer. Kullanmak için yetkili kurumdan izin gerekir. Bluetooth ve Wi-Fi bantları izinsiz kullanılabilir.
  - Mikrodalga (ekrandan, 02:55:00): uydu ile yer istasyonu arasında, parabolik ve horn antenler, tek yönlü (unidirectional), görüş hattı (LOS) gerekir, duvardan geçemez, sinyal gücüne göre canlılara zararlı olabilir.
  - Kızılötesi: noktadan noktaya, kısa mesafe, kumandalar. Hoca eski telefonlarda veri aktarımı örneğini verdi. Hocaya göre en çok 8 m mesafede 75 kbps, en yüksek durumda 4 Mbps hız sağlanır.
- Alternatif veri aktarımı
  - Çok büyük veriyi hızlı bir diske koyup kuryeyle göndermek de bir veri taşıma yoludur. Hoca bunun gerçek bir iletim tekniği olmadığını belirtti.

## Hocanın Özellikle Vurguladığı Kısımlar

- Paralel iletimin temel mantığı
  - Tek clock darbesinde birden fazla bitin karşıya gönderilmesidir. Konnektördeki pinlerin çoğu veri değil kontrol hattıdır.
- Asenkron iletimde ek bitler ve boşluklar
  - Gönderici ile alıcı ortak bir saate bağlı olmadığı için mesajın başı ve sonu start/stop bitleri ve boşluklarla belirlenir. Bunun bedeli yaklaşık %20 kayıptır.
- Senkron iletimin verimliliği
  - HDLC örneğinde kontrol bitlerinin yükü yaklaşık %0,6'dır, asenkronda %20'dir. Senkron iletimde hat boşken bile senkronizasyon bit dizisi dolaşır.
- DTE/DCE ayrımı
  - Hoca, sınavda "DTE cihazlara örnek veriniz" gibi bir soru gelebileceğini söyledi.
- Wi-Fi'da frekans bandı ile kanal ayrı kavramlardır
  - 2,4 GHz ile 5 GHz arasındaki fark frekanstır. Kanal ise aynı band içinde konuşulan "borudur". Kalabalık ortamda herkes aynı kanaldaysa kanalı değiştirmek hızı artırır.
- Kablo ve konnektör kalitesi
  - Fiziksel katmanda kablonun kalitesi kadar konnektörün kalitesi de önemlidir. Elle çakılan konnektörle fabrikasyon konnektör arasında belirgin hız farkı olabilir.
- Fiber optik kabloya nazik davranılmalı
  - Bükme, toz ve çizik camı bozar. Lazer kaynaklı kablolarda ışığa bakılmamalıdır.

## Kısa Tekrar Notları

- Medium: verinin karşıya ulaşana kadar bulunduğu ortam.
- Paralel: çok hat, tek clockta çok bit. 155 kByte/s, 7,5 m.
- Seri: tek veri hattı, bitler sırayla. RS-232-C: 9 tel, 155 kbit/s, 15 m, NRZ-L.
- Asenkron: start biti 0, 8-N-1, LSB önce, stop biti uzun, byte'lar arasında gap, %20 kayıp.
- Senkron: 1000 byte'tan büyük blok, preamble/postamble, boşta da senkron bit dizisi. HDLC'de 48 kontrol biti, 1000 karakterde yük yaklaşık %0,6.
- DCE = modem, DTE = bilgisayar, telefon, yazıcı, faks.
- Ortam: kablo, ışık, radyo dalgası. Guided: koaksiyel, twisted pair, fiber. Unguided: radyo, mikrodalga, kızılötesi.
- UTP / ScTP / STP: shield yok / dış shield / dış ve çift başına shield.
- Ölçütler: attenuation, NEXT, PSNEXT, FEXT, ELFEXT, PSELFEXT, propagation delay, skew.
- Fiber: core, cladding, primary ve secondary buffer. Single mode ve multimode (step index, graded index). LED ve ILD, alıcıda photodiode.
- Radyo çok yönlü, duvardan geçer, lisans ister. Mikrodalga tek yönlü, LOS. Kızılötesi noktadan noktaya.

## Detaylı Açıklamalar

- **Paralel ve seri iletim.** Paralel iletimde iki makine örneğin 8 veri kablosuyla bağlıdır ve tek clock darbesinde 8 bit birden gider. Yazıcı portlarındaki 25 ya da 36 pinin yalnız 8'i veri taşır, geri kalanı yazıcının meşgul olması, kağıdın bitmesi, hata ve reset gibi durumların sinyalleridir. Hız byte üzerinden ifade edilir (155 kByte/s). Kablo uzadıkça hat sayısı maliyeti artırır, senkronizasyon zorlaşır. Bu yüzden paralel port yerini seri iletişime bırakmıştır. Seri iletişimde tek bir veri hattı vardır ve bitler farklı zaman dilimlerinde gider. Çift yönlü eşzamanlı iletişim için bir alış ve bir veriş hattı kullanılır.

- **RS-232-C ve uzunluk sınırı.** RS-232-C 9 telden oluşur: RX, TX, toprak ve 6 akış kontrol teli. Asenkron çalışırken akış kontrol tellerine çoğu durumda ihtiyaç yoktur. Hız 155 kbit/s, menzil 15 m'dir. NRZ-L kodlamada negatif gerilim 1'i, pozitif gerilim 0'ı temsil eder. Veri gönderilirken hatta $-5$ ile $+5$ V arasında bir değer görülmez, görülüyorsa veri gönderilmiyordur. Uzunluk sınırları keyfi değildir. Belli bir mesafeye kadar hata oranı düşüktür, sonra hızla yükselir. Hatalı veri yeniden istendiği için hız düşer.

- **Asenkron çerçeve.** Bir karakter start biti (0), 8 veri biti ve normalden uzun bir stop bitiyle gönderilir. 8 bit veri için 10 bit gittiği için toplamın %20'si ek yüktür. Çerçeveler arasında boşluk bırakılır. Boşluktan sonra gelen 0 başlangıç kabul edilir. Böylece veri ortasındaki bir 0 ile start biti karışmaz. Büyük dosyalar da bu küçük parçalara bölünerek gönderilir. Zaman kayması yüzünden bir seferde gönderilen bit sayısı küçük tutulur.

- **Senkron iletim ve HDLC örneği.** 1000 karakter (her biri 8 bit) bir blok olarak HDLC ile gönderilirse $1000 \times 8 = 8000$ veri biti ve 48 kontrol biti, toplam 8048 bit gider. Kontrol bitlerinin yükü $48/8048 \approx \%0{,}6$ olur. Asenkronda bu oran %20'dir. Hoca senkron iletimi bir otomotiv üretim hattına benzetti: hat sabit hızla ilerler ve her çalışan kendi işini kendisine ayrılan zaman aralığında yapar.

- **Wi-Fi bandı, kanal ve IP adresi.** 5 GHz daha yüksek frekanstır, veri kapasitesi büyüktür ama menzili kısadır. 2,4 GHz daha uzaktan çeker. Her bandın içinde kanallar vardır. Modemler birçok kanalı destekleyebilir, fakat her ülkede yasal olan kanal sayısı farklıdır ve firmware buna göre yüklenir. Bir öğrencinin sorusu üzerine hoca, 192.168.x.x adreslerinin kanal değil modemin yerel ağda cihazlara verdiği IP adresleri olduğunu açıkladı. Dışarıya çıkan bütün cihazlar modemin tek IP adresini kullanır.

- **Twisted pair ve ölçütler.** Bükümlü çiftlerde dış etki çiftteki iki tele dönüşümlü olarak gelir, böylece iki yönün hata oranı dengelenir. Attenuation, sinyalin kanal içinde ne ölçüde zayıfladığıdır. NEXT, bir çiftin komşu çift üzerinde oluşturduğu karışmanın (crosstalk) sinyalin girdiği uçta ölçülmesidir. PSNEXT, diğer bütün çiftlerin NEXT etkilerinin toplamıdır. FEXT aynı etkinin uzak uçta ölçülmesidir. ELFEXT, FEXT'ten zayıflamanın çıkarılmasıyla bulunur. PSELFEXT ise ELFEXT değerlerinin toplamıdır (ekrandan, 02:25:00). Dört çiftten gönderilen sinyaller 11, 15, 7 ve 17 ms'de ulaşırsa en yavaş ile en hızlı arasındaki fark $17-7=10$ ms olur. Hoca bu farka propagation delay dedi. <!-- BELİRSİZ: Slaytta bu fark "Skew" alt başlığında. Standart terim büyük olasılıkla "delay skew"dur. Gerçek kablolarda değerler ms değil ns düzeyindedir, hocanın sayıları anlatım içindir. -->

- **Fiber optik.** Işık çekirdekte ilerler, cladding ışığı dışarı kaçırmadan geri yansıtır. Bakırdaki gibi elektromanyetik koruma gerekmez. Single mode'da çekirdek ışığın dalga boyuna yakın genişlikte olduğu için ışık sekmeden düz gider. Multimode'da step index'te farklı yollar dispersiyonu artırır, graded index bunu azaltır. Kaynak olarak LED (fener gibi her yöne yayılır) ya da ILD (lazer gibi odaklanır) kullanılır.

- **Ders sonrası not:** Hoca single mode çekirdeğini 9 nanometre, ışığın dalga boyunu 1,3-1,5 nanometre olarak söyledi. Doğrusu büyük olasılıkla çekirdek yaklaşık 9 mikrometre, dalga boyu 1310-1550 nanometre (1,3-1,55 mikrometre) civarındadır.
- **Ders sonrası not:** Hoca bakır kablodaki akımın yüzeyin yaklaşık 1 mm içinden aktığını ve bu yüzden kalın kablonun daha çok veri taşıdığını anlattı. Bilinen deri etkisinde (skin effect) ise yüksek frekanslı akım büyük olasılıkla iletkenin yüzeyine yakın bölgede yoğunlaşır. Kalın kablonun daha az zayıflattığı sonucu yine geçerlidir.
- **Ders sonrası not:** Hoca bir yerde "eşzamansızda daha iyi hata kontrolleri var" dedi. Slayta ve anlatımın devamına göre doğrusu eşzamanlı (senkron) iletimde hata kontrolünün daha iyi olduğudur.
- **Ders sonrası not:** RS-422 için hoca yaklaşık 300 m söyledi. Standartta düşük hızlarda bu mesafe büyük olasılıkla 1200 m civarına kadar çıkar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
