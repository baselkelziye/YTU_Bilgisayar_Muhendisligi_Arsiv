# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin kaynağı ve kapsamı
  - Ana kaynak Robert L. Boylestad ve Louis Nashelsky'nin *Electronic Devices and Circuit Theory* kitabıdır; ders slaytları bu kitaptan hazırlanmıştır (ekrandan, 00:05:00).
  - Slaytta önerilen diğer kitaplar arasında Neil Storey (*Electronics - A Systems Approach*), Horowitz ve Hill (*The Art of Electronics*), Floyd ve Buchla (*Electronics Fundamentals*), Sedra ve Smith (*Microelectronic Circuits*) gibi eserler vardır (ekrandan, 00:05:00).
  - Konu sırası: yarı iletken teknolojisine giriş, P ve N tipi malzemeler, diyotlar (DC ve AC davranışı), transistörler, işlemsel yükselteçler (op-amp).
  - Devre denemeleri için Multisim, Proteus gibi basit devre simülasyon programları kullanılabilir.
- Bilgisayar mühendisliği ile elektronik arasındaki bağ
  - Mesleğin başlangıcı 1950'lerde yarı iletken transistörün bulunuşudur. Transistör, çıkışında 1 ve 0 üreten yarı iletken yapıdır.
  - Transistörden önce vakum tüpleri kullanılıyordu; cam gövdeli ve kırılgan oldukları için taşınması ve sıcak-soğuk ortamda kullanılması zordu.
  - Yarı iletken teknolojisiyle cihazlar küçüldü; ardından hesap makineleri, mikrodenetleyiciler (MC), mikroişlemciler (MP) ve işletim sistemleri geldi.
  - "Computer" kelimesi aslında "hesaplayıcı" demektir: hafızadaki bilgiyi alıp üzerinde aritmetik, mantıksal, sıralama gibi hesaplamalar yapan her yapı (telefon, tablet, modem) bir bilgisayardır.
- Analog (sürekli) dünya ve sayısal (ayrık) dünya
  - Dış dünya analogdur: sıcaklık, ses, EKG gibi veriler zamana göre süreklidir. Bilgisayar tarafı ise 1 ve 0 ile çalışan ayrık (discrete) taraftır (ekrandan, 00:30:00).
  - Bir boyutlu işaret $x(t)$ dizi (array) olarak, gri seviyeli görüntü $x$ ve $y$ yönlü bir matris olarak saklanır; renkli görüntü ve MR gibi veriler çok boyutludur (ekrandan, 00:25:00).
  - Bilgisayarda iki temel kısıt vardır: işlem gücü (computational complexity) ve hafıza (memory/storage complexity).
- Sinüzoidal işaret ve Fourier analizi
  - Sinüzoidal işaret: $x(t) = A\sin(\omega t + \phi) = A\sin(2\pi f t + \phi)$ (ekrandan, 00:35:00 ve 01:05:00).
  - Üç ayırt edici özelliği vardır: genlik $A$, periyot/frekans ($T = 1/f$, birimi Hz) ve faz $\phi$ (ekrandan, 00:40:00).
  - Bir çevrim $360^\circ$ ya da $2\pi$ radyandır. Kosinüs ile sinüs arasındaki fark $90^\circ$ ($\pi/2$) faz farkıdır.
  - Fourier'e göre keyfi (arbitrary) bir işaret, farklı genlik, frekans ve fazdaki sinüzoidallerin toplamı olarak yazılabilir; frekans ideal olarak $0$'dan $\infty$'a gider.
  - $f = 0$ bileşeni DC (sabit, pil gibi), $f > 0$ bileşenleri AC (salınımlı, şebeke gerilimi gibi) bileşendir (ekrandan, 01:05:00).
  - Gerçek işaretlerde bir en yüksek frekans $F_{max}$ vardır; bunun üstündeki bileşenlerin genliği sıfırdır.
- Örnekleme (sampling)
  - Analog işareti hafızaya koymak için zaman ekseninde belli aralıklarla örnek alınır. Örnekler arası süre örnekleme periyodu $T_s$, tersi örnekleme frekansı $F_s = 1/T_s$'dir.
  - Çok sık örnek almak gerçek işarete yaklaştırır ama hafıza ve işlem gücü tüketir; seyrek örnek almak yer kazandırır ama hızlı değişimler ve tepe noktaları kaçırılır.
  - En kötü durumda en yüksek frekanslı bileşenin yalnız tepe noktaları alınır: $T_{max} = 2T_s \Rightarrow F_s \geq 2F_{max}$ (ekrandan, 00:50:00).
- Nicemleme (quantization)
  - Zaman ekseni ayrıklaştırılsa da genlik değerleri sonsuz hassasiyettedir; bunları da sınırlı sayıda bitle temsil etmek için genlik ekseni ayrıklaştırılır.
  - $n$ bit ile $2^n$ seviye (kuanta seviyesi) kodlanır: 1 bit 2, 2 bit 4, 3 bit 8 seviye (ekrandan, 01:00:00 ve 01:10:00).
  - Hem örnekleme hem nicemleme bilgi kaybı içerir. Örneklenmiş işaret ayrık (discrete) işaret, bitlere çevrilmiş hali sayısal (digital) işarettir.
- Elektronik sistemler, sensörler ve eyleyiciler
  - Sensör dış dünyadaki büyüklüğü (sıcaklık, ses, ışık, basınç) elektriksel işarete çevirir; eyleyici (actuator) elektriksel/sayısal bilgiyi mekanik, ışık ya da ses gibi fiziksel etkiye çevirir.
  - Analog sistemlerde bozulma (clipping, crossover ve harmonik bozulma) ve gürültü önemli sorundur; sayısal sistemlerde eşik (threshold) ile gürültü daha kolay temizlenir (ekrandan, 01:25:00).
  - Hata (error), doğruluk (accuracy) ve kesinlik/netlik (precision) kavramları sensör performansını tanımlar (ekrandan, 01:30:00).
  - Ölçüm araçları: analog ve sayısal osiloskoplar, sayısal multimetreler.

## Hocanın Özellikle Vurguladığı Kısımlar

- "Bu dersi neden görüyoruz?" sorusu
  - Bilgisayar mühendisliği, yarı iletken transistörle 1 ve 0'ın elektronik olarak üretilebilmesiyle başladı. Diyot ve transistörlerin nasıl iletim yaptığını, 1 ve 0'ın nasıl tutulduğunu anlamak bu dersin amacıdır.
- Örnekleme frekansının seçimi bir mühendislik sorusudur
  - Örnekler arası aralık mümkün olduğunca geniş tutulmalı, ama işaretin önemli bilgisi kaçırılmamalıdır. Bu dengeyi kuran kural $F_s \geq 2F_{max}$'tır.
  - $F_s$ yükseltildikçe (4, 8, 16 $F_{max}$) işaret daha iyi temsil edilir ama hafıza ve iletim maliyeti artar.
- Sinüzoidalin üç parametresi
  - Genlik, frekans ve faz; sinüs ile kosinüs ayrı işaretler değil, $90^\circ$ faz farklı aynı sinüzoidaldir.
- Sayısallaştırma kayıplıdır
  - Ne kadar sık örnek alınırsa ve ne kadar çok bit kullanılırsa alınsın, örnekleme ve nicemlemede kayıp her zaman vardır.
- P ve N tipi malzemeler
  - Bir sonraki konu olan diyotlar için yarı iletkenlerin atomik yapısı ve P/N tipi malzemelerin nasıl oluşturulduğu iyi anlaşılmalıdır.

## Kısa Tekrar Notları

- $T = 1/f$; frekans birim zamandaki çevrim sayısıdır (Hz).
- $T = 1$ s ise $f = 1$ Hz; $T = 0{,}5$ s ise $f = 2$ Hz; $T = 0{,}25$ s ise $f = 4$ Hz (ekrandan, 00:40:00).
- $x(t) = A\sin(2\pi f t + \phi)$: genlik, frekans, faz.
- Bir çevrim $= 360^\circ = 2\pi$ rad; çeyrek çevrim kayma $= 90^\circ = \pi/2$ rad.
- DC bileşen $f = 0$, AC bileşenler $f > 0$.
- Şebeke: Türkiye'de 220 V, 50 Hz; ABD'de 110 V, 60 Hz.
- Örnekleme kuralı: $F_s \geq 2F_{max}$.
- İnsan sesi için $F_{max} \approx 4$ kHz $\Rightarrow F_s \geq 8$ kHz; $T_s = 1/8000 = 125\ \mu$s (telefon kalitesi).
- $n$ bit $\Rightarrow 2^n$ nicemleme seviyesi.
- Örnekleme: zamanın ayrıklaştırılması; nicemleme: genliğin ayrıklaştırılması.
- Ayrık işaret: örneklenmiş; sayısal işaret: örnekleri bitlere çevrilmiş.
- Sensör: fiziksel büyüklük $\to$ elektrik; eyleyici: elektrik $\to$ fiziksel etki.
- Accuracy: gerçek değere yakınlık; precision: ölçümlerin tekrarlanabilirliği.

## Detaylı Açıklamalar

- Analogdan sayısala geçişin mantığı
  - Bilgisayar dış dünyadaki veriyi doğrudan işleyemez; veri önce hafıza hücrelerine sığacak biçime getirilmelidir. Bu, iki ayrıklaştırmayla yapılır: zaman ekseninde örnekleme, genlik ekseninde nicemleme. Hoca bunu ses kaydı örneğiyle anlattı: sınıftaki bir mühendis mikrofon ve kayıt cihazıyla hocanın sesini kaydetmek istiyor. İnsan sesi yaklaşık $0$–$4$ kHz arasında olduğu için $F_{max} = 4$ kHz alınır; örnekleme frekansı en az $8$ kHz olmalıdır. Bu, saniyede 8000 örnek ve örnekler arası $125\ \mu$s demektir. GSM telefon görüşmeleri de bu "telefon kalitesi" ile örneklenir.
- $F_s \geq 2F_{max}$ kuralının çıkarılışı
  - Hoca işaretin en yüksek frekanslı bileşeninin bir çevrimini büyüterek çizdi. Bu bileşenin periyodu $T_{max} = 1/F_{max}$'tır. En kötü durumda yalnız tepe ve çukur noktalarından örnek alınır; bu durumda bir çevrimde iki örnek vardır, yani $T_{max} = 2T_s$. Buradan $1/F_{max} = 2 \cdot 1/F_s$, yani $F_s = 2F_{max}$ çıkar (ekrandan, 00:50:00). Tepe ve çukurların yanında sıfır geçişleri de alınırsa $T_{max} = 4T_s$ ve $F_s = 4F_{max}$ olur. Daha düşük frekanslı bileşenler bu örnekleme hızında bir çevrimde zaten daha çok örnekle temsil edilir; bu yüzden sınırı en yüksek frekans belirler.
- Nicemleme seviyeleri
  - 1 bitlik hücrede yalnız iki seviye vardır: işaretin yalnız pozitif mi negatif mi olduğu tutulabilir. 2 bit ile genlik ekseni dört bölgeye (00, 01, 10, 11) ayrılır; daha önce aynı kodla tutulan iki farklı değer artık ayrılabilir. 3 bit ile bölgeler tekrar ikiye bölünür ve 8 seviye elde edilir (ekrandan, 01:10:00). Hafıza hücresinin genişliği (8 bit = 1 bayt, 16 bit = 2 bayt) sınırlı olduğundan aynı kuanta aralığına düşen farklı değerler aynı kodu alır; bu kayıp hiçbir zaman sıfırlanamaz.
- Sinüs, kosinüs ve faz
  - Sinüs sıfırdan başlamak zorunda değildir; zaman ekseninde kaydırılabilir ve bu kaymaya faz denir. Bir çevrimin dörtte biri kadar kaymış sinüs, kosinüstür; yani kosinüs sinüse göre $\pi/2$ ileridedir. Bu yüzden ikisi de aynı "sinüzoidal işaret" ailesindendir.
- Sensör ve eyleyici örnekleri
  - Sensörler: dirençli termometre ve termistör (direnci sıcaklıkla değişir), fotovoltaik/ışığa duyarlı yarı iletken sensörler (telefonun yüze yaklaşınca ekranı kapatması), basınç sensörleri, potansiyometre, endüktif yakınlık sensörleri, anahtarlar, opto-anahtarlar (eski farelerde yarıklı diskten geçen ışıkla dönme hızı ölçümü), mikrofon.
  - Eyleyiciler: dirençli ısıtıcılar, LED'ler ve yedi parçalı göstergeler, LCD'ler, solenoidler, ölçü aletleri, step/AC/DC motorlar (ekrandan, 01:35:00).
  - Analog yükselteçlerdeki bozulma her zaman istenmeyen bir şey değildir: elektro gitarın karakteristik tonu yükselteç bozulmasından yararlanır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
