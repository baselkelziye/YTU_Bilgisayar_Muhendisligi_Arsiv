# Ders 1 Çalışma Özeti

## Genel Konular

- Sistem kavramı
  - Sistem, tanımlanmış bir amacı gerçekleştirmek için bir araya getirilmiş, birbiriyle organize biçimde bağlı bileşenlerin bütünüdür. Bileşenler rastgele değil, amaca hizmet edecek şekilde tasarlanır.
  - Slayttaki tanım: bileşenler düzenli biçimde birbirine bağlıdır, sistemde bulunmaktan etkilenir, topluluk bir iş yapar ve biri tarafından özel ilgi alanı olarak tanımlanmıştır (ekrandan, 00:10:00).
  - Hangi türde olursa olsun kaynakların işlenmesini ve manipülasyonunu (handling, processing, manipulation) içeren her düzenleme bir sistem olarak gösterilebilir.
  - Farklı mühendislik alanları sistemi kendi açısından tanımlar: yazılımcı için birlikte çalışan programlar, elektrikçi için bütünleşik devreler (integrated circuits).
  - Büyük sistem örnekleri: hava trafik kontrol sistemi, telekomünikasyon ağları. Küçük sistem örnekleri: hesap makinesi, alarm saati (gömülü sistemler).
- Sistem modeli ve geri besleme
  - Sistemlerin girişleri (input), işlemleri (process) ve çıkışları (output) vardır. Ana öğeleri ve ilişkilerini göstermek için model (blok şema) kullanılır (ekrandan, 00:15:00).
  - Geri besleme (feedback): çıkışın istendiği gibi olup olmadığını anlamak için çıkıştan girişe bilgi verilir. Özellikle kontrol sistemlerinde yaygındır.
- Arabalardaki hız sabitleme sistemi (ekrandan, 00:20:00)
  - Giriş işaretleri: referans hız, rüzgar ve yokuş (tepe) olma durumu. Çıkış işareti: arabanın hızı.
  - Blok şema: kullanıcı arayüzü (aç/kapa, hız ayarla, artır/azalt) → referans hız → toplama noktası (hata) → kontrolör → gaz (throttle) → araç (plant) → hız; hız sensörü çıkıştaki hızı ölçüp toplama noktasına geri besler. Rüzgar ve tepe araca dışarıdan etki eder.
  - Sayısal örnek: referans 100 km/sa, ölçülen hız 50 km/sa ise hata 50'dir; kontrolör motoru hızlandırır. Hız 70'e çıkınca hata 30'a iner ve kontrolör daha az gaz verir. Hız referansı aşarsa ters yönde etki üretilir.
- Enformasyon (information) sistemleri
  - Önceki derste veri, enformasyon ve bilgi (knowledge) ayrıldığı için "information" karşılığı olarak "enformasyon" kullanılır.
  - Enformasyon sistemi, organizasyonların enformasyonu depolama (store), taşıma (move), düzenleme (organize) ve işleme (process) yollarıdır (ekrandan, 00:25:00).
  - Derste sorulan örnekler: telefonla haberleşme (evet, enformasyonu taşır), bilgisayar (evet, dört işlevin hepsini yapar), fotokopi makinesi (bir sistemdir ama dijital enformasyon işlemediği için enformasyon sistemi değildir).
  - Enformasyon teknolojisi (IT): donanım, yazılım, insanlar (yazılım geliştirici, sistem analisti vb.) ve veriden oluşur. Her türlü elektronik veriyi işlemek, sorgulamak, üretmek ve iletmek için bilgisayar kullanmaktır.
- Dijital sistem
  - Tanım: ayrık enformasyon kümesini (girişler) ve ayrık iç enformasyonu (sistem durumu, system state) alıp ayrık enformasyon kümesi (çıkışlar) üreten sistemdir (ekrandan, 00:40:00).
  - Analog fotoğraf makinesi (mercek, perde/shutter, film; tamamen mekanik ve kimyasal) ile dijital fotoğraf makinesi (film yerine sensör, doğrudan dijital çıkış) karşılaştırıldı.
  - Dijital sistem örneği: telefonda çekilen fotoğrafa filtre uygulamak (giriş de çıkış da sayısal görüntü).
  - Dijital bilgisayar: CPU (kontrol birimi ve veri yolu, datapath), bellek (RAM, disk, SSD), giriş aygıtları (klavye, fare, modem, mikrofon) ve çıkış aygıtları (hoparlör, LCD).
- Analog ve sayısal işaret
  - Analog işaret hem zamanda hem genlikte süreklidir: her anda tanımlıdır ve sonsuz sayıda genlik değeri alabilir. Doğadaki işaretlerin büyük kısmı analogdur.
  - Sonsuz haneli değerler bilgisayara taşınamaz. Önce belirli aralıklarla örnekleme (zamanda ayrıklaştırma), sonra belirli seviyelere çekme (genlikte ayrıklaştırma) gerekir. Sonuç hem zamanda hem genlikte ayrık olan sayısal (dijital) işarettir.
  - Gösterim: sürekli işaret $x(t)$ (yuvarlak parantez, sürekli değişken $t$), ayrık işaret $x[n]$ (köşeli parantez, örnek numarası $n$). Örneğin $x[3]$ üçüncü örnektir.
- Sinyal (işaret)
  - Fiziksel bir büyüklükle temsil edilen enformasyon değişkenidir (ekrandan, 00:45:00); başka bir deyişle fiziksel bir büyüklük hakkında bilgi taşıyan matematiksel fonksiyondur.
  - Ses işareti zamana göre, görüntü işareti konuma göre değişir. Oda sıcaklığının zamana göre değişimi de bir işarettir.
  - Dijital sistemlerde işaretler ikili (binary) değerler alır: 0/1, false/true, low/high.
- Tipik ölçüm sistemi (ekrandan, 00:50:00)
  - Zincir: fizyolojik ya da dış enerji → dönüştürücü (transducer) → yükseltici/algılayıcı → analog işaret işleme → bilgisayar içinde [ADC → işaret saklama/tamponlama → işaret işleme → ekran].
  - Dönüştürücü bir enerji biçimini başka bir biçime çevirir. Giriş dönüştürücüleri sensörlerdir (elektriksel olmayan enerjiyi elektriksel işarete çevirir, örn. mikrofon). Çıkış dönüştürücüleri aktüatörlerdir (elektriksel işareti elektriksel olmayan enerjiye çevirir, örn. hoparlör).
  - Radyo örneği: alıcı → zayıf işaret için yükseltici → gürültü süzme (analog işaret işleme; direnç, bobin, kondansatör ile) → ADC → depolama ve işleme.
  - İşaret işleme ile ses tonu/genliği değiştirilebilir, görüntüde yüz tespiti yapılabilir, EEG verisi işlenebilir; yapay zeka da bu kısma girmektedir.
- Analog-sayısal dönüşüm (ADC)
  - Dört adım: filtreleme, örnekleme, nicemleme (kuantalama), ikili kodlama (ekrandan, 00:10:00 ve 01:10:00). Kitaplarda kesin bulunanlar son üçüdür: "örnekle, kuantala, kodla".
  - Filtreleme: örneklemeden önce işaretin en yüksek frekansını sınırlar ve işaretin şeklini bozan yüksek frekans bileşenlerini atar.
  - Örnekle-tut mantığı: ADC bir saat (clock) işaretiyle çalışır; her yükselen kenarda ölçüm alıp bir sonraki kenara kadar tutar (ekrandan, 01:05:00). Örnekleme sıklığı saat frekansına bağlıdır.
  - PCM kodlayıcı şeması: analog işaret → örnekleme (PAM işareti) → nicemleme (nicemlenmiş işaret) → kodlama → sayısal veri (ekrandan, 01:15:00).
  - Kodlama örneği: seviyeler 2, 4, 6 için 3 bitlik kodlar 010, 100, 110; art arda gönderilir, alıcı her kodun 3 bit olduğunu bildiği için çözebilir.
- Örnekleme
  - Analog işaret her $T_s$ saniyede bir örneklenir; $T_s$ örnekleme periyodu, $f_s = 1/T_s$ örnekleme frekansıdır (ekrandan, 01:20:00). Örnek: $T_s = 1$ ms ise $f_s = 1$ kHz.
  - Örnekler $nT_s$ anlarında alınır ($T_s, 2T_s, 3T_s, \dots$). Örnekleme eşit aralıklarla yapılmalıdır.
  - Örnekle-tut devresi: anahtar ve kondansatör; anahtar $nT_s$ anlarında kapanır, kondansatör o anki değere şarj olur.
  - Üç yöntem: ideal örnekleme (yalnız elle çözümlerde ve ispatlarda), doğal örnekleme (anahtar belli bir süre kapalı kalır, örneğin $T_s$ ile $T_s + 2$ ms arası) ve düz tepeli (flat-top, sample and hold) örnekleme (anahtar çok kısa kapanır; pratikte en çok bu kullanılır).
  - Çok sık örnekleme: depolama, işleme ve güç sorunu. Çok seyrek örnekleme: bilgi kaybı, veri işe yaramaz hale gelir.
  - Örnekleme sıklığı işaretin değişim hızına, yani frekansına bağlıdır. Oda sıcaklığı yavaş değiştiği için yarım saatte bir ölçüm yeterlidir; ses ise çok hızlı değişir.
- Nyquist oranı
  - Örnekleme frekansı en az işaretin en yüksek frekansının iki katı olmalıdır: $f_s \ge 2 f_{max}$.
  - Slayttaki üç durum (ekrandan, 01:25:00): Nyquist hızında örnekleme $f_s = 2f$ (tepeler yakalanır), aşırı örnekleme $f_s = 4f$ (çok örnek), eksik örnekleme $f_s = f$ (geri çatılan işaret başka bir işarete benzer).
  - Alçak geçiren ve bant geçiren işaretlerde Nyquist oranı $2 \times f_{max}$'tır; $f_{min}$ önemli değildir (ekrandan, 01:30:00). Örnek: 0–20 kHz ses ile 15–20 kHz işaret aynı örnekleme oranını gerektirir.
  - İnsan sesi için yaklaşık 20–22 kHz üst sınırla en az 44 kHz örnekleme gerekir.
- Nicemleme (kuantalama)
  - Genliği sonlu sayıda seviyeye indirger. Seviye sayısı arttıkça daha çok bilgi korunur (siyah-beyaz ile gri tonları benzetmesi).
  - Bölge genişliği: $\Delta = \dfrac{V_{max} - V_{min}}{L}$.
  - Örnek (ekrandan, 01:35:00): $V_{min} = -20$ V, $V_{max} = +20$ V, $L = 8$ ⇒ $\Delta = 5$ V. Bölgeler $[-20,-15), [-15,-10), \dots$; her bölgenin orta noktası seviye olarak alınır ($-17{,}5; -12{,}5; \dots; 17{,}5$). Örneğin $-18{,}5$ değeri $-17{,}5$'e çekilir.
  - Seviyeler 0–7 ile numaralanır ve $2^3 = 8$ olduğu için 3 bitle kodlanır: $-17{,}5 \to 000$, $-12{,}5 \to 001$, …, $17{,}5 \to 111$.
- Nicemleme hatası
  - Gerçek değer ile kodlanan değer (bölge orta noktası) arasındaki farktır. Bölge sayısı arttıkça $\Delta$ küçülür ve hata azalır (ekrandan, 01:40:00).
  - Aynı $\pm 20$ V aralığı 5 bölgeye bölünürse $\Delta = 8$ V, 100 bölgeye bölünürse $\Delta = 0{,}4$ V olur.
  - 12 bitlik ADC ve 0–10 V aralığında $\Delta = 10/2^{12} \approx 0{,}0024$ V. Ucuz ya da eski telefonlarda 8 bitlik ADC'ler düşük ses kalitesine yol açabilir.
- Örtüşme (aliasing)
  - Yüksek frekanslı bir olay yetersiz sıklıkta örneklenince ortaya çıkar. Günlük örnekler: hızlı giden aracın tekerleğinin geriye dönüyor gibi görünmesi, helikopter pervanesi, fabrikalarda makinenin yavaş ya da ters dönüyor gibi algılanması.
  - Oyunlardaki anti-aliasing (örtüşme önleme) pikselli görüntüyü pürüzsüzleştirir.
  - İlgili kavramlar slaytta listelendi: aşırı/tam/eksik örnekleme, düzenli/düzensiz örnekleme, doğrusal/logaritmik örnekleme, örtüşme, örtüşme önleme filtresi, imge ve imge önleme filtresi (ekrandan, 01:45:00).
- Tam zincir: mikrofon → ADC → DSP (sayısal işaret işleme) → DAC (sayısal-analog dönüştürücü) → hoparlör.
- Sayı sistemleri ve sayıların gösterimi
  - $r$ tabanlı sayı: $A_{n-1}A_{n-2}\dots A_1A_0 . A_{-1}A_{-2}\dots A_{-m}$, $0 \le A_i < r$ (ekrandan, 01:50:00). Değeri tam kısım $\sum_{i=0}^{n-1} A_i r^i$ ile kesir kısmının ($A_{-j}r^{-j}$ terimleri) toplamıdır.
  - Örnek: $128{,}12 = 1\cdot 10^2 + 2\cdot 10^1 + 8 \cdot 10^0 + 1 \cdot 10^{-1} + 2 \cdot 10^{-2}$.
  - İşaretsiz ikilik sayılarda 0–15 için 4 bit yeter; işaretli sayılarda (ikiye tümleyen) bir bit daha gerekir. İkiye tümleyen: bütün bitler ters çevrilir, 1 eklenir (ekrandan, 01:55:00).
- Kayan noktalı sayılar ve IEEE 754
  - Sabit noktalı gösterim: $00011001.110_2 = 2^4 + 2^3 + 2^0 + 2^{-1} + 2^{-2} = 25{,}75$ (ekrandan, 02:00:00).
  - Nokta kaydırılarak normalize edilir: $1.1001110 \times 2^4$. Onluk benzeri: $128{,}12 = 1{,}2812 \times 10^2$.
  - Tek duyarlıklı (32 bit): 1 işaret biti, 8 bit ötelenmiş üs (biased exponent, öteleme 127), 23 bit kesir (fraction).
  - Çift duyarlıklı (64 bit): 1 işaret biti, 11 bit üs (öteleme 1023), 52 bit kesir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Gösterim farkı dersin geri kalanında hep kullanılacak
  - Sürekli işaret $x(t)$ ile, ayrık işaret $x[n]$ ile yazılır. Köşeli parantez ve $n$ ayrık olduğunu gösterir.
- Analog işaret hem zamanda hem genlikte süreklidir
  - Örnekleme yalnız zamanı ayrıklaştırır; örneklenmiş işaret genlikte hâlâ sonsuz değer alabilir. Genliği ayrıklaştıran nicemlemedir.
- ADC adımlarının sırası akılda tutulmalı
  - "Örnekle, kuantala, kodla." Başına filtreleme eklenebilir.
- Nyquist oranı çok önemli bir orandır
  - $f_s \ge 2 f_{max}$. Belirleyici olan $f_{max}$'tır, $f_{min}$ değildir.
- Nicemlemede bölgenin orta noktası seçilir
  - Seviyeler çizgiler değil bölgelerdir; orta nokta seçmek hatayı en aza indirir.
- IEEE 754'te başta gelen "1." yazılmaz
  - Format gereği her zaman var kabul edildiği için yalnız noktadan sonraki kesir kısmı saklanır. Üs ise 127 eklenerek (ötelenerek) yazılır.

## Kısa Tekrar Notları

- Sistem: belirli bir amaç için birlikte çalışan, düzenli bağlı bileşenler; giriş, işlem, çıkış ve gerekirse geri besleme.
- Hız sabitleyici: girişler referans hız, rüzgar, yokuş; çıkış hız; hız sensörüyle geri besleme; hata = referans − ölçülen.
- Enformasyon sistemi: depola, taşı, düzenle, işle. Fotokopi makinesi bir sistemdir ama enformasyon sistemi değildir.
- Dijital sistem: ayrık giriş + ayrık sistem durumu → ayrık çıkış.
- Analog: zamanda ve genlikte sürekli. Sayısal: ikisinde de ayrık.
- Ölçüm zinciri: enerji → dönüştürücü → yükseltici → analog işleme → ADC → saklama → işleme → ekran.
- Sensör = giriş dönüştürücüsü (mikrofon), aktüatör = çıkış dönüştürücüsü (hoparlör).
- ADC: filtreleme → örnekleme → nicemleme → kodlama.
- $f_s = 1/T_s$; $T_s = 1$ ms ⇒ $f_s = 1$ kHz.
- Örnekleme yöntemleri: ideal, doğal, düz tepeli (sample and hold).
- Nyquist: $f_s \ge 2f_{max}$; ses için en az 44 kHz.
- $\Delta = (V_{max}-V_{min})/L$; $\pm 20$ V, $L = 8$ ⇒ $\Delta = 5$ V; seviyeler bölge ortaları, 3 bitle kodlanır.
- Daha çok seviye ⇒ daha küçük $\Delta$ ⇒ daha küçük nicemleme hatası.
- Örtüşme: yetersiz örneklemede yüksek frekansın başka bir frekans gibi görünmesi.
- IEEE 754 tek duyarlık: 1 + 8 + 23 bit, öteleme 127; çift duyarlık: 1 + 11 + 52 bit, öteleme 1023.
- $25{,}75 \to 0\;10000011\;10011100000000000000000$.

## Detaylı Açıklamalar

- **Sistem ve geri besleme.** Sistem tanımı alana göre değişse de ortak nokta, bileşenlerin rastgele değil belirli bir amaç için düzenlenmiş olmasıdır. Örneğin girişe bir işaret verildiğinde çıkışta lamba yakan bir elektrik devresinin bağlantıları bu amaca göre tasarlanır. Sistemler bir model üzerinde giriş, işlem ve çıkış kutularıyla gösterilir. Kontrol sistemlerinde çıkışın istenen değere ulaşıp ulaşmadığını anlamak için çıkıştan girişe geri besleme yapılır; işlem bir sonraki adımda bu bilgiyi de hesaba katar.

- **Hız sabitleme sistemi örneği.** Sürücü arayüzden bir referans hız girer. Toplama noktası referans hız ile hız sensörünün ölçtüğü hız arasındaki farkı (hata) hesaplar. Kontrolör bu hataya ve dış etkilere göre gaz kelebeğini ayarlar, araç (plant) buna göre hızlanır ya da yavaşlar. Rüzgar ve yokuş araca dışarıdan etki eden girdilerdir. Referans 100 km/sa iken ölçülen hız 50 ise hata 50'dir ve kontrolör motoru hızlandırır; hız 70'e çıkınca hata 30'a düşer ve daha az gaz verilir. Böylece hız referansa yaklaşır, aşılırsa ters yönde düzeltme yapılır.

- **Analog işaretten sayısal işarete.** Bir saniyelik konuşma kaydı mikrofonla alındığında elde edilen $s(t)$ işareti her anda tanımlıdır ve genliği sonsuz basamaklı bir sayı olabilir. Bu işareti bilgisayara taşımak için önce belirli aralıklarla (örneğin 5 ms'de bir) örnek alınır; bu, işareti zamanda ayrık yapar. Örneklerin genliği hâlâ sonsuz hanelidir. Bu yüzden genlik ekseni belirli seviyelere bölünür ve her örnek en yakın seviyeye çekilir. Sonuçta yalnız belirli anlarda tanımlı ve yalnız belirli değerleri alan sayısal işaret elde edilir. Seviyeler ikilik sayılarla kodlanarak bilgisayarda saklanır.

- **Örnekle-tut devresi ve örnekleme yöntemleri.** Devre bir anahtar ve bir kondansatörden oluşur. Anahtar $nT_s$ anlarında kapanınca kondansatör o anki gerilime şarj olur ve bu değer bir sonraki örneğe kadar tutulur. İdeal örneklemede değer tam o anda, sıfır sürede alınır; bu pratikte mümkün değildir çünkü kondansatörün şarj olması zaman alır, bu yüzden ideal örnekleme yalnız kâğıt üzerindeki çözümlerde kullanılır. Doğal örneklemede anahtar bir süre (örneğin 2 ms) kapalı kalır ve bu sürede işaretin biçimi örneğe taşınır. Düz tepeli örneklemede anahtar çok kısa kapanıp açılır ve tek bir değer tutulur; pratikte en çok bu yöntem kullanılır.

- **Örnekleme oranının seçimi.** Gereğinden sık örnekleme depolama, işlem ve güç maliyetini artırır. Gereğinden seyrek örnekleme ise işaretin ayrıntılarını kaybettirir. Doğru oran işaretin ne kadar hızlı değiştiğine, yani frekansına bağlıdır. Nyquist'e göre örnekleme frekansı işaretin en yüksek frekansının en az iki katı olmalıdır. Slayttaki sinüs örneğinde $f_s = 2f$ ile tepeler yakalanır, $f_s = 4f$ ile çok sayıda örnek alınır, $f_s = f$ ile ise örnekler birleştirildiğinde bambaşka bir dalga ortaya çıkar. Bant geçiren bir işarette de oran $f_{max}$'a göre belirlenir.

- **Nicemleme örneği.** $\pm 20$ V arasında değişen bir sinüs işareti 8 seviyeye bölünecek olsun. $\Delta = (20-(-20))/8 = 5$ V olur. Bölgeler $-20$ ile $-15$, $-15$ ile $-10$ arası diye devam eder. Bir bölgeye düşen her değer, bölgenin orta noktasına çekilir; böylece en büyük hata $\Delta/2$ ile sınırlı kalır. $-18{,}5$ V değeri $-17{,}5$ V olur. Orta noktalar küçükten büyüğe 0'dan 7'ye numaralanır ve 8 seviye $2^3$ olduğu için her biri 3 bitle kodlanır.

  | Bölge (V) | Seviye (V) | Numara | Kod |
  |---|---|---|---|
  | $[-20,-15)$ | $-17{,}5$ | 0 | 000 |
  | $[-15,-10)$ | $-12{,}5$ | 1 | 001 |
  | $[-10,-5)$ | $-7{,}5$ | 2 | 010 |
  | $[-5,0)$ | $-2{,}5$ | 3 | 011 |
  | $[0,5)$ | $2{,}5$ | 4 | 100 |
  | $[5,10)$ | $7{,}5$ | 5 | 101 |
  | $[10,15)$ | $12{,}5$ | 6 | 110 |
  | $[15,20]$ | $17{,}5$ | 7 | 111 |

  Derste tablonun ilk iki satırı söylendi, gerisi aynı kurala göre dolduruldu.

- **IEEE 754 örneği: 25,75.** Tam kısım ikiye bölme ile bulunur: $25 = 11001_2$. Kesir kısmı ikiyle çarpma ile bulunur: $0{,}75 \times 2 = 1{,}5$ (1), $0{,}5 \times 2 = 1{,}0$ (1), yani $0{,}75 = 0{,}11_2$. Böylece $25{,}75 = 11001{,}11_2$. Nokta 4 basamak sola kaydırılınca $1{,}100111 \times 2^4$ olur. Sayı pozitif olduğu için işaret biti 0'dır. Üs $4 + 127 = 131 = 10000011_2$. Kesir alanına baştaki "1." yazılmadan $1001110$ ve arkasına 23 bite tamamlayan sıfırlar yazılır (ekrandan, 02:10:00). Sonuç: $0\;10000011\;10011100000000000000000$. Bu sonuç Python `struct` ile doğrulandı (onaltılık karşılığı `0x41CE0000`).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
