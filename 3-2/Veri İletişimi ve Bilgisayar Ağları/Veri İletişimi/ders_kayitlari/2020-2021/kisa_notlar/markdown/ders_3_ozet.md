# Ders 3 Çalışma Özeti: Çoğullama (FDM, WDM, TDM), Hata Tespit ve Hata Düzeltme Teknikleri

## Genel Konular

- Çoğullama (multiplexing) ihtiyacı (ekrandan, 00:15:00)
  - Her iletişim çifti arasına ayrı hat çekmek hem imkânsız hem çok pahalıdır. Bunun yerine bir grup makinenin trafiği MUX cihazında tek sinyal gibi birleştirilir, yüksek kapasiteli tek hattan gönderilir, karşı tarafta DEMUX ile ayrılıp alıcılara dağıtılır.
  - Kullanıcılar hattı sürekli tam kapasiteyle kullanmaz; çoğullama bu boş kapasiteyi paylaştırır.
  - Kablosuz tarafta da aynı fikir geçerlidir: baz istasyonu tek frekans bandında zamanını bölerek birçok telefona hizmet verir.
  - Baz istasyonları "bağlı cihaz çok, aynı anda konuşan az" varsayımıyla boyutlandırılır. Herkes aynı anda iletişim kurmaya çalışınca (örneğin bir afet sonrasında) kimseye hizmet verilemeyebilir.
  - Üç temel teknik: FDM, WDM, TDM.
- FDM (Frequency Division Multiplexing) (ekrandan, 00:20:00 ve 00:25:00)
  - Koşul: $\sum (\text{p2p } BW) < \text{toplam } BW$. Örnek: her biri 10 kbps olan 10 cihaz için hat 100 kbps'den büyük olmalıdır.
  - Her kaynağın verisi farklı bir taşıyıcı sinyale bindirilir; gönderilen sinyal taşıyıcıların toplamıdır. Alıcı taraf (Fourier dönüşümü gibi yöntemlerle) sinyalleri yeniden ayırır.
  - İnsan sesi için bant: 300–3300 Hz.
  - Kanallar arasına koruma bandı (guard band) konur; çünkü her sinyal kendi frekansının biraz altına ve üstüne taşar.
  - Kullanım alanı: televizyon ve radyo yayınları. Frekans–zaman grafiğinde kanallar frekans ekseninde üst üste, zaman ekseninde ise sürekli yer alır.
- WDM (Wavelength Division Multiplexing)
  - Fiber optikle gelen, yapı olarak FDM'ye çok benzeyen bir tekniktir. Kanallar ışığın farklı dalga boylarıdır.
  - Gönderici tarafta farklı dalga boyları bir prizmayla birleştirilir, hatta beyaz ışık olarak gider; alıcıda yine bir prizmayla dalga boylarına ayrılır.
- TDM (Time Division Multiplexing) (ekrandan, 00:30:00)
  - Slayttaki koşul: $\max(\text{p2p } BW) < BW$. Bütün kanallar aynı frekans bandını kullanır, zaman dilimlere (kanallara) bölünür.
  - Senkron TDM: çerçeve uzunluğu gönderici sayısına eşittir, her göndericinin çerçevede sabit bir yuvası vardır. Verisi olmayan göndericinin yuvası boş gider.
  - Asenkron TDM: yuvalar yalnız verisi olan göndericilere verilir, boş yuva azalır; ama her parçaya hangi kaynağa ait olduğunu gösteren adres bilgisi eklenir.
- Hata kaynakları (ekrandan, 01:10:00)
  - Hata kontrolü OSI modelinde veri bağı katmanında yapılır.
  - Zayıflama (attenuation), gecikme bozulması (delay distortion: ses ve görüntünün eş zamanlı ulaşamaması), ortam gürültüsü (ısıl gürültü, intermodülasyon gürültüsü), kablolar arası elektromanyetik etki ve titreşim gibi dış etkenler.
- Hata türleri
  - Tek bit hatası (single bit error): bir veri biriminde yalnız bir bit bozulur.
  - Çoklu bit hatası (multi bit error): ardışık olmayan iki ya da daha fazla bit bozulur.
  - Hata patlaması (burst error): ardışık bitlerde birden fazla bit bozulur.
- Hata tespiti için kontrol bloğu
  - Verinin karşı tarafta da bulunması ya da verinin iki kez gönderilmesi çözüm değildir (ekrandan, 01:15:00).
  - Kontrol bloğu verinin kendisinden hesaplanır ve veriye eklenir. Alıcı aynı protokolü bildiği için hesabı tekrarlar ve hata olup olmadığına karar verir.
- VRC (Vertical Redundancy Code) (ekrandan, 01:20:00)
  - Eşlik (parity) kontrolüdür ve en basit yöntemdir. Bitlerdeki 1 sayısı çift olacak şekilde bir eşlik biti eklenir; XOR ile hesaplanır.
  - Tek sayıda bit hatasını yakalar, çift sayıda hatayı kaçırır.
- LRC (Longitudinal Redundancy Code) (ekrandan, 01:25:00 ve 01:30:00)
  - İki boyutlu VRC'dir: her byte için VRC biti, byte'ların aynı sıradaki bitleri için de LRC biti hesaplanır.
  - VRC'den biraz daha güçlüdür, ama aynı satır ve sütunlarda çift sayıda hata olursa hatayı göremez.
- CRC (Cyclic Redundancy Check) (ekrandan, 01:40:00)
  - Veri önceden belirlenmiş üreteç polinomuna (mod 2) bölünür. Kalan, hata kontrol kodu olarak verinin sonuna eklenir. Alıcıda kalan sıfırsa iletim hatasızdır.
  - Polinom $M$ bitse verinin sonuna $M-1$ tane sıfır eklenerek bölünür; kalan $M-1$ bittir.
- Checksum (ekrandan, 02:15:00)
  - Veri $N$ bitlik parçalara bölünür (genelde 16 bit). Parçalar bir tümleyen (one's complement) aritmetiğiyle toplanır, toplamdan kontrol değeri hesaplanıp verinin sonuna eklenir.
  - Alıcı aynı işlemi kontrol değeriyle birlikte yapar. Sonuç sıfırsa veri doğrudur.
  - Farklı parçalarda aynı hizada ters yönlü hatalar sütun toplamını değiştirmez, bu yüzden yakalanmaz.
- Hamming kodu (hata düzeltme) (ekrandan, 02:20:00 ve 02:30:00)
  - $m$ bitlik veride tek bit hatası $m$ farklı yerde olabilir, bir de hatasız durum vardır: $m+1$ durum.
  - Kontrol bitleri 2'nin kuvveti olan konumlara (1, 2, 4, 8, ...) yerleştirilir. Her kontrol biti belirli konumların XOR'udur.
  - Alıcı kontrol bitlerini yeniden hesaplar. Çıkan $R_4R_3R_2R_1$ değeri tablodan okunarak hatalı bitin konumu bulunur ve bit ters çevrilerek düzeltilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- FDM'de koruma bantları
  - Hattın bant genişliği yalnız kanalların toplamından değil, koruma bantlarıyla birlikte toplamdan büyük olmalıdır. Hoca bunu radyoda iki istasyonun arasındaki frekansa ayarlanınca iki yayının birden duyulması örneğiyle anlattı.
- Senkron mu, asenkron mu TDM?
  - Göndericiler aşağı yukarı eşit yük üretiyorsa (ses, güvenlik kameraları) senkron TDM uygundur.
  - Yük dengesizse (bir makine çok, diğerleri az gönderiyorsa) senkron TDM'de yuvaların çoğu boş gider; bu durumda adres bilgisi eklenerek asenkron TDM kullanılır.
- Veri iletişiminde hata her zaman vardır.
  - Alıcının gelen verinin hatalı olduğunu anlayabilmesi gerekir. Yeniden göndermek de hatayı garanti çözmez; ikinci gönderimde de hata olabilir.
  - Bilgisayar insan gibi "yalnız kaçırdığı kısmı" istemez; bir bit bozulsa bile o çerçevenin tamamı yeniden istenir.
- Hangi yöntemin seçileceği ortama bağlıdır.
  - Ortamın hata olasılığı stres testleriyle ölçülür. Hata olasılığı çok düşükse VRC ve LRC gibi basit yöntemler de kullanılabilir.
- Kontrol bitleri de bozulabilir.
  - Kontrol bloğu ayrı ve hatasız bir kanaldan gitmez; verinin her yeri gibi o da bozulabilir.
- Hata tespiti (CRC, checksum) ile hata düzeltme (Hamming) ayrı başlıklardır.
  - Hamming kodu checksum'ın alt dalı değildir. Tespit yöntemleri yalnız "hata var" der, yerini göstermez.
- Hamming kodu tek bit hatası içindir.
  - Birden fazla bit hatasının yerini bulan karmaşık sürümler vardır, ama hesap yükü o kadar artar ki genelde veriyi yeniden istemek daha uygundur. Yeniden göndermenin çok pahalı olduğu durumlarda (örneğin saatler süren bir uzay iletişiminde) düzeltme tercih edilebilir.
- Büyük dosyalarda yeniden gönderim parça bazındadır.
  - Örneğin 1 GB'lık bir indirmede bir bit hatası tüm dosyanın değil, yalnız hatalı parçanın yeniden istenmesine yol açar.

## Kısa Tekrar Notları

- Çoğullama: aynı hattı birden çok akışa paylaştırma; MUX birleştirir, DEMUX ayırır.
- FDM: frekansı böler; $\sum (\text{p2p } BW) < BW$; kanallar arasında koruma bandı vardır; radyo ve TV.
- WDM: fiber optikte dalga boyunu böler; prizmayla birleştirme ve ayırma.
- TDM: zamanı böler; senkron TDM'de sabit yuvalar, asenkron TDM'de adresli yuvalar.
- Senkron TDM örneği: 4 birim × 250 karakter/s × 8 bit + 250 çerçeve biti = 8250 bit/s.
- Hata türleri: tek bit, çoklu bit, patlama (burst).
- VRC: çift eşlik; tek sayıda hatayı yakalar.
- LRC: iki boyutlu eşlik; aynı satır ve sütunlardaki çift hatalar kaçar.
- CRC: mod 2 polinom bölmesi; $M$ bitlik polinomda $M-1$ bitlik kalan eklenir; alıcıda kalan 0 ise hata yoktur.
- CRC örneği: veri 100100, polinom $x^3+x^2+1$ (1101), CRC = 001, gönderilen 100100001.
- Checksum: 16 bitlik parçalar, bir tümleyen toplamı, sonuca göre kontrol değeri; alıcıda 0 çıkarsa doğru.
- Hamming: kontrol bitleri 1, 2, 4, 8 konumlarında; 7 bit veri için 4 kontrol biti, toplam 11 bit; sendrom tablosu hatalı biti gösterir.

## Detaylı Açıklamalar

- Senkron ve asenkron TDM (ekrandan, 00:35:00 ve 00:40:00)
  - Senkron TDM örneğinde A göndericisinde 4, B'de 2, C'de 3, D'de 1 veri birimi vardır. Her çerçeve bir çerçeve biti (synch) ve dört yuvadan oluşur. Çerçeveler sırasıyla A1 B1 C1 D1; A2 B2 C2 boş; A3 boş C3 boş; A4 boş boş boş biçimindedir. Toplam 4 çerçeve gider ve birçok yuva boştur. Alıcı yuvanın yerine bakarak hangi göndericinin veri gönderip göndermediğini doğrudan anlar.
  - Boş yuva da gönderilir, çünkü çerçeve boyutu sabittir ve alıcı çerçeveyi bu boyuta göre açar. Boş yuva sinyalsiz bir zaman aralığıdır.
  - Asenkron TDM örneğinde A'da 4, B'de 2, C'de 3, D'de 1 veri vardır. Çerçeveler yalnız bekleyen verilerle doldurulur: A B C D; A B C A; A C ve iki boş yuva. Aynı veri 3 çerçeveye sığar. Ancak yuvanın sırası artık kaynağı göstermediği için her parçaya kaynak adresi eklenir; bu ek bilgi yüzünden kazanç bazen kaybolabilir.
- Senkron TDM hız hesabı
  - 4 birimin her biri saniyede 250 karakter gönderir, karakter 8 bittir ve her çerçevenin başında 1 çerçeve biti vardır. Saniyede 250 çerçeve gider.
  - Gerekli hız: $250 \times 4 \times 8 + 250 = 8250$ bit/s.
- VRC örneği
  - 7 bitlik veride üç tane 1 varsa eşlik biti 1 olur ve 1'lerin sayısı çifte tamamlanır. Dört tane 1 olsaydı eşlik biti 0 olurdu.
  - Tek bit bozulursa alıcı tek sayıda 1 sayar ve hatayı yakalar. İki bit bozulursa (biri 0'dan 1'e, biri 1'den 0'a) 1'lerin sayısı yine çift kalır ve veri doğru sanılır. <!-- BELİRSİZ: slayttaki 7 bitlik veri ve bozulmuş hâllerinin bit dizileri karelerde yok, altyazıdan da tam çıkmıyor. -->
- LRC örneği (ekrandan, 01:30:00)
  - Dört byte (7'şer bit) sütun olarak yazılır: Byte 1 = 1001101, Byte 2 = 0011010, Byte 3 = 1100110, Byte 4 = 1111000.
  - Her sütunun VRC biti: 0, 1, 0, 0. Her satırın LRC biti (yukarıdan aşağı): 1, 0, 0, 1, 0, 0, 1. Sağ alt köşe biti 1'dir; hem VRC satırını hem LRC sütununu çifte tamamlar, bu yüzden çelişki çıkmaz.
  - Gönderilen dizi (sütun sütun): 10011010, 00110101, 11001100, 11110000 ve LRC bloğu 10010011.
  - Hatalı alım örneğinde Byte 2 01110111, Byte 4 10110010 olarak gelir. Her iki byte'ta da 2. ve 7. bitler değişmiştir. Her sütunda ve her satırda çift sayıda değişiklik olduğu için bütün eşlikler doğru çıkar ve hata yakalanmaz.
- CRC örneği (ekrandan, 01:50:00)
  - Veri 100100, polinom $x^3 + x^2 + 1$. Katsayılar 1101 olur ($x^1$ terimi olmadığı için o basamak 0). Polinom 4 bit olduğundan verinin sonuna 3 sıfır eklenir: 100100000.
  - Bölme XOR ile yapılır: 1001⊕1101 = 0100; 1000⊕1101 = 0101; 1010⊕1101 = 0111; 1110⊕1101 = 0011; 0110⊕0000 = 0110; 1100⊕1101 = 0001. Bölüm 111101'dir ve bir anlamı yoktur.
  - Kalan 001 CRC kodudur. Eklenen sıfırların yerine yazılır: gönderilen 100100001. Alıcı aynı polinomla bölünce kalan 000 çıkar.
- Hamming kodu örneği (ekrandan, 02:25:00 ve 02:30:00)
  - Konum düzeni (B11 … B1): D7 D6 D5 R4 D4 D3 D2 R3 D1 R2 R1.
  - Veri D1…D7 = 1, 0, 1, 1, 0, 0, 1 olduğunda B3 = 1, B5 = 0, B6 = 1, B7 = 1, B9 = 0, B10 = 0, B11 = 1 olur.
  - Gönderici kontrol bitlerinin yerini boş bırakıp şunları hesaplar: $R_1 = B_3 \oplus B_5 \oplus B_7 \oplus B_9 \oplus B_{11} = 1$, $R_2 = B_3 \oplus B_6 \oplus B_7 \oplus B_{10} \oplus B_{11} = 0$, $R_3 = B_5 \oplus B_6 \oplus B_7 = 0$, $R_4 = B_9 \oplus B_{10} \oplus B_{11} = 1$.
  - Gönderilen kod sözcüğü (B11 … B1): 10011100101.
  - Alıcı her kontrol bitini, kendi konumunu da katarak yeniden hesaplar ($R_1 = B_1 \oplus B_3 \oplus \dots$). Sonuç 0000 ise hata yoktur; değilse tablodaki satır hatalı bitin numarasını verir.

> **Ders sonrası not:** Slayttaki Hamming koşulu $\log_2(m+1) \le r$ biçimindedir; bu, kontrol bitlerinin kendisinde oluşabilecek hataları hesaba katmaz. Doğru koşul $2^r \ge m + r + 1$'dir. $m = 7$ için $r = 4$ çıkar. Hoca da 7 + 3 + 1 = 11 hesabıyla 4 kontrol bitine ulaştı.

> **Ders sonrası not:** LRC örneğinde hoca verinin 32 bit, ek bitlerin 13 bit olduğunu söyledi. Tablodaki veri 4 × 7 = 28 bittir; ek bitler 4 VRC + 7 LRC + 1 köşe = 12 bittir (toplam 40 bit).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
