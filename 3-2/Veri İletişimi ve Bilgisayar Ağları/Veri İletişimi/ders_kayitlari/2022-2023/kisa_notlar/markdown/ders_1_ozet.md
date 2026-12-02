# Ders 1 Çalışma Özeti

## Genel Konular

- Elektromanyetik işaretler: analog ve sayısal
  - Bilgisayarlar arası haberleşmede bilgi elektromanyetik işaretlerle taşınır. Sürekli (continuous) işaretlere analog, ayrık (discrete) işaretlere sayısal (digital) denir.
  - Analog işaret ne kadar büyütülürse büyütülsün kopukluk göstermez (boy ve kilo gibi). Sayısal işaret sayılabilir değerler alır (sınıfta 30 ya da 31 öğrenci olur, 30,5 olmaz).
  - Her iki tür de periyodik (kendini tekrar eden) ve periyodik olmayan diye ikiye ayrılır.
- Analog işaretin özellikleri (ekrandan, 00:20:00)
  - Basit analog işaret: $f(t) = A\sin(2\pi f t + \phi)$.
  - Karmaşık analog işaret, basit işaretlerin toplamı olarak yazılır (Fourier): $f(t) = \sum_{n=1,3,5,\dots}^{\infty} \frac{1}{n}\sin(2\pi n f t)$.
  - Genlik (amplitude): volt, amper ya da watt ile ifade edilir.
  - Frekans (sıklık): bir saniyedeki dönüş (cycle) sayısı, birimi Hz. Frekans birimleri ile periyot birimleri karşılık gelir: Hz–s, kHz–ms, MHz–µs, GHz–ns, THz–ps.
  - Faz: işaretin başlangıç noktası, derece ya da radyan ile verilir (0° ve 90° = $\pi/2$ örneği).
  - Frekans, genlik ve faz değiştirilerek bilgi taşınır; seviye sayısı arttıkça tek seferde gönderilen bit sayısı artar ama seviyelerin karışma riski de artar.
- Sayısal işaretin özellikleri
  - Genellikle 0 ve 1 için iki seviye vardır; faz gibi bir kavram yoktur.
  - Bit hızı (bit rate): saniyede aktarılan bit sayısı. Bit aralığı (bit interval): bir bitin iletimi için gereken süre.
- İletişimi olumsuz etkileyen unsurlar (ekrandan, 00:30:00)
  - Zayıflama (attenuation, dB cinsinden): kablonun ya da ortamın direnci yüzünden işaret zayıflar. Çözüm güçlendirmedir (amplifier, repeater).
  - Gürültü (noise): hat boştayken bile vardır. Isıl gürültü (atomik parçacıkların hareketi) ve darbe gürültüsü (rastgele elektromanyetik işaret).
  - Karışma (cross talk): kablodaki çiftler arasında işaretlerin birbirine geçmesi.
  - Gecikme ve yayılma: sinüzoidal bileşenlerin iletim hattındaki yayılma hızı frekansa göre değişir, karmaşık işaret bozulur.
- Veri taşıma kapasitesi (ekrandan, 00:45:00)
  - Nyquist: $\text{data}_{vel} = 2H\log_2 V$ bit/s; $H$ bant genişliği, $V$ ayrık gerilim seviyesi sayısı. Gürültüyü hesaba katmaz.
  - Sinyal/gürültü oranı: $SNR = 10\log_{10}\frac{S}{N}$ dB.
  - Shannon–Hartley gürültüyü hesaba katar: $C = H\log_2(1 + S/N)$.
- İşaretlerin kodlanması: dört dönüşüm (ekrandan, 01:00:00)
  - Sayısal–sayısal (bilgisayar–yazıcı), örneksel–sayısal (mikrofon–bilgisayar), sayısal–örneksel (bilgisayar–iletişim hattı), örneksel–örneksel (radyo).
- Sayısal–sayısal kodlama
  - Unipolar: 1 için bir gerilim, 0 için boş hat. İki sorunu var: DC bileşen ve eş zamanlama (senkronizasyon).
  - Polar: NRZ-L, NRZ-I, RZ, bifaz (Manchester, Differential Manchester).
  - Bipolar: AMI, B8ZS, HDB3.
- Örneksel–sayısal kodlama
  - PAM ile işaretin belirli anlardaki genliği alınır; örnekleme frekansı en az en yüksek frekansın iki katı olmalı ve örnekler eşit aralıklı olmalı.
  - PCM ile örnekler sayısallaştırılır: 8 bitin 7'si büyüklük, en anlamlı bit işaret.
- Sayısal–örneksel kodlama
  - Taşıyıcı (carrier) işaretin genliği (ASK), frekansı (FSK) ya da fazı (PSK) değiştirilir; genlik ve faz birlikte değiştirilirse QAM elde edilir.
  - Bit hızı ile baud hızı farkı.
- Örneksel–örneksel kodlama
  - AM, FM ve PM: taşıyıcının genliği, frekansı ya da fazı, taşınan işaretin gerilim değerine göre değiştirilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Analog işarette güçlendirme gürültüyü de güçlendirir
  - Zayıflayan analog işareti doğrudan güçlendirmek, üzerine binmiş gürültüyü de güçlendirir. Sayısal işaret daha temiz yeniden üretilebilir; bu yüzden sayısalda yenileme daha kolaydır.
- Kapasite hesabında sıra: önce Shannon, sonra Nyquist
  - SNR (dB) verilmişse önce $S/N$ bulunur, Shannon ile en yüksek hız hesaplanır, sonra bu hız Nyquist formülüne konup ayrık seviye sayısı bulunur.
- Unipolar kodlamanın iki sorunu
  - DC bileşen uzun hatlarda sorun yaratır. Ardışık aynı bitlerde iki tarafın bağımsız saatleri arasındaki küçük kayma (yaklaşık %1) fazladan ya da eksik bit görülmesine yol açar.
- Bifaz kodlama
  - Hoca bifazı sayısal–sayısal kodlamaların en iyisi olarak gösterdi (ekrandan, 01:15:00): DC bileşeni tamamen kaldırır, her bitin ortasındaki geçiş eş zamanlamayı sağlar.
- Bit hızı ile baud hızı aynı şey değildir
  - Bir sembol birden fazla bit taşıyabilir; bit hızı her zaman baud hızından büyük ya da ona eşittir.
- Yüksek dereceli modülasyon
  - 256 gibi seviyelere çıkmak mümkündür ama gereken teknoloji ve hassasiyet her ortamda yoktur.

## Kısa Tekrar Notları

- Analog = sürekli, sayısal = ayrık; ikisi de periyodik ya da periyodik olmayan olabilir.
- Karmaşık işaret Fourier ile basit sinüslerin toplamına ayrılır.
- Analog işaret: genlik, frekans, faz. Sayısal işaret: bit hızı, bit aralığı.
- Bozucu etkiler: zayıflama, gürültü (ısıl, darbe), karışma, gecikme/yayılma.
- UTP, STP ve her çifti ayrı ekranlanmış kablolar gürültüye karşı fiziksel korumadır.
- Nyquist: $2H\log_2 V$; ikili seviyede ($V=2$) $2H$ olur.
- $SNR_{dB} = 10\log_{10}(S/N)$; Shannon: $C = H\log_2(1+S/N)$.
- 3–4 kHz kanal, 24 dB: $S/N \approx 251$, $C \approx 8000$ bit/s, $V = 16$.
- Unipolar: DC + senkronizasyon sorunu. NRZ-L: 1 pozitif, 0 negatif. NRZ-I: 1'de geçiş, 0'da değişiklik yok.
- RZ: her bitin ortasında sıfıra dönüş; senkronizasyon var ama bant genişliği ihtiyacı daha fazla.
- Manchester: 1 = negatiften pozitife, 0 = pozitiften negatife geçiş (bit ortasında).
- AMI: 0 = sıfır gerilim, 1'ler sırayla + ve −. Uzun sıfır dizisi sorunu sürer.
- B8ZS: 8 sıfır yerine önceki darbe + ise `000+-0-+`, − ise `000-+0+-`.
- HDB3: 4 sıfırlık dizileri değiştirir; değişiklik son darbenin kutbuna ve son değişiklikten beri gelen 1 sayısının tek/çift olmasına bağlıdır.
- PAM → PCM: en az iki kat örnekleme, eşit aralık; 8 bit (1 işaret + 7 büyüklük).
- ASK, FSK, PSK, QAM; 4 faz = 2 bit/baud, 8 faz = 3 bit/baud; 8QAM (4 faz × 2 genlik) = 3 bit/baud.
- AM, FM, PM: taşıyıcının bir özelliği taşınan işarete göre değiştirilir.

## Detaylı Açıklamalar

- İşaretler ve Fourier yaklaşımı
  - Periyodik bir sinüs işareti genlik, frekans ve faz verilerek tek bir formülle yazılabilir; bu yüzden "basit" işarettir. Periyodik olmayan ya da karmaşık işaretler böyle yazılamaz. Fourier dönüşümüyle bu işaret, çok sayıda (teoride sonsuz) basit sinüs bileşeninin toplamı olarak ifade edilir. Ekrandaki örnekte yalnız tek $n$ değerlerinin $1/n$ katsayılı sinüsleri toplanmaktadır (ekrandan, 00:20:00).
  - Frekans önekleri her adımda $10^3$ kat büyür (kilo, mega, giga). 10 kHz saniyede 10 000 dönüş, yani milisaniyede 10 dönüş demektir.
- Bozucu etkiler ve çözümler
  - Zayıflama kablolu ve kablosuz ortamın her ikisinde de olur; işaret algılanamayacak kadar zayıflayana dek sürer. Kablolu hatlarda belirli aralıklarla güçlendirici konur. Evdeki Wi-Fi tekrarlayıcısı (repeater) da aynı işi yapar: bir yönden aldığı RF işaretini güçlendirip öbür tarafa aktarır.
  - Gürültü, ortamdaki diğer cihazların işaretlerinin hatta yansımasıdır. Masa üstünde sorun çıkarmayan bir seri hat (RS-232, RS-485), endüksiyon motorlu bir fabrika ortamında ciddi bozulur. Analogda güçlendirme gürültüyü de büyütür.
  - Fiziksel koruma: Ethernet için Cat5, Cat5e, Cat6 kablolarda burgulu çiftler (twisted pair) vardır. UTP ekransızdır; STP'de kablonun etrafı folyo ile sarılır; daha kritik işlerde her çift ayrı ve kablo toptan ekranlanır.
  - Karışma: Ethernet kablosunda dört çift vardır, ikisi bir yöne ikisi öbür yöne veri taşır. Çiftler arasında yakın ya da uzak uçta işaret geçişi olabilir; kalabalık bir odada konuşmaların karışmasına benzer.
  - Gecikme: karmaşık işaretin her bileşeni ortamda aynı hızla ilerlemez; bileşenlerden biri geride kalırsa işaret karşı tarafa bozulmuş (distorsiyonlu) ulaşır.
- Kanal kapasitesi örneği (derste çözüldü)
  - 3–4 kHz arasındaki kanalda $H = 1000$ Hz, SNR = 24 dB. $24 = 10\log_{10}(S/N)$ ⇒ $S/N = 10^{2{,}4} \approx 251$. Shannon: $C = 1000\log_2(252) \approx 7977 \approx 8000$ bit/s. Nyquist: $8000 = 2\cdot 1000\cdot \log_2 V$ ⇒ $\log_2 V = 4$ ⇒ $V = 16$ seviye. (Python ile doğrulandı: $C \approx 7978$ bit/s; hoca 8000'e yuvarladı.)
- Sayısal–sayısal kodlamaların karşılaştırılması
  - Unipolar ilk kullanılan tekniklerdendir. Hat sürekli sıfırın üstünde kaldığından ortalamada pozitif bir DC bileşen oluşur. Ardışık aynı bitlerde geçiş olmadığı için alıcı, bit sayısını yalnız bit aralığı süresinden çıkarmak zorundadır; iki tarafın saatleri arasındaki küçük farklar (100 ms yerine 99 ya da 101 ms) birikince fazladan ya da eksik bit görülür.
  - NRZ-L'de pozitif gerilim 1'i, negatif gerilim 0'ı gösterir; sabit DC bileşen ortadan kalkar. NRZ-I'de bilgi geçişlerle ifade edilir: 1 gelince seviye değişir, 0 gelince aynı kalır. Ardışık 1'lerde NRZ-L düz çizgi verirken NRZ-I sürekli değişir; ama ardışık 0'larda ikisi de düz çizgi verir ve kayma sorunu sürer.
  - RZ'de her bitin ortasında sıfıra dönülür: 1 pozitiften, 0 negatiften başlar. Senkronizasyon sağlanır, DC bileşen kalkar; ancak her bit için iki değişim gerektiğinden daha fazla bant genişliği gerekir.
  - Manchester'da 1 negatiften pozitife, 0 pozitiften negatife geçişle gösterilir (ekrandan, 01:15:00). Differential Manchester'da bitin ortasındaki geçiş her zaman vardır; bitin değeri bir önceki bite göre değişiklik olup olmamasıyla anlatılır.
  - AMI'de 0 sıfır gerilimdir, 1'ler sırayla + ve − ile gösterilir. DC bileşen ve ardışık 1 sorunu çözülür, uzun sıfır dizisi sorunu sürer. B8ZS bunu 8 sıfırlık diziyi kuralı bozan (bipolar violation) bir desenle değiştirerek çözer (ekrandan, 01:20:00). HDB3 B8ZS'nin bir çeşididir; dizi uzunluğunu 4 sıfıra indirir.
- Örneksel–sayısal kodlama
  - PAM ile işaretin belirli anlardaki genlik değerleri alınır (ekrandan, 01:25:00). Bir periyotta yalnız iki tepe noktası örneklenirse aradaki işaret düz de olabilir, birkaç kez salınmış da olabilir; bu yüzden örnekleme en az iki kat olmalı ve örnekler eşit aralıklarla alınmalıdır. PCM her örneğin hangi sayısal değere karşılık geldiğine karar verir; basit durumda 7 bit büyüklük, en anlamlı bit işaret içindir.
- Sayısal–örneksel kodlama ve bit/baud
  - Gönderici yüksek frekanslı bir taşıyıcı üretir, alıcı kendini bu frekansa ayarlar. Bilgi, taşıyıcının bir özelliğiyle oynanarak gönderilir. ADSL'deki bakır telefon hattı, sayısal verinin örneksel hatta taşınmasına örnektir.
  - Bit hızı saniyedeki bit sayısı, baud hızı saniyedeki sinyal (sembol) sayısıdır. İki fazlı PSK'da 1 baud = 1 bit; 0°, 90°, 180°, 270° kullanan dört fazlı PSK'da 1 baud = 2 bit; 45° adımlı sekiz fazda 1 baud = 3 bit.
  - 8QAM'de 4 faz ve 2 genlik birleşerek 8 farklı sembol verir; her baud 3 bit taşır. Ekrandaki örnekte 5 baudda `101`, `100`, `001`, `000`, `010` gönderilir; saniyede 5 baud için bit hızı 15 bit/s olur (ekrandan, 01:40:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
