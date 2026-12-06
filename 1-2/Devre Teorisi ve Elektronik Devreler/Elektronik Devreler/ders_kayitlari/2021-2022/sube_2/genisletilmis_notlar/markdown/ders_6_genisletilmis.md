# Ders 6 Genişletilmiş Notu: JFET ve MOSFET Tekrarı ve FET Kutuplama Devreleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. FET ile BJT Karşılaştırması
- 2. FET Türleri ve JFET Yapısı
- 3. JFET'in Çalışma Durumları ve Pinch-off
- 4. JFET Sembolü, Shockley Denklemi ve Transfer Eğrisi
- 5. D-Tipi MOSFET
- 6. E-Tipi MOSFET
- 7. VMOS ve CMOS
- 8. FET Kutuplama Devreleri
- 9. D-Tipi MOSFET Kutuplama Örneği
- 10. E-Tipi MOSFET Kutuplama Devreleri
- Örnek Sorular
- Dersin Toparlaması

## 1. FET ile BJT Karşılaştırması

Ders, FET'ler üzerine bir tekrar ile başladı. Hoca, FET'lerin yapısının daha önce gösterildiğini ve araya bir işlemsel yükselteç haftası girdiğini hatırlatarak, MOSFET soru çözümlerine geçmeden önce JFET, D-MOSFET ve E-MOSFET konularının üzerinden hızlıca geçeceğini söyledi. Anlatım, bu konuların daha önce görüldüğü varsayılarak yapıldı.

Slaytta BJT (bipolar junction transistor, iki kutuplu eklemli transistör) ile FET (field effect transistor, alan etkili transistör) arasındaki benzerlikler ve farklar listelenir (ekrandan, 00:10:00):

| | Madde |
|---|---|
| Benzerlik | Yükselteç (amplifier) |
| Benzerlik | Anahtarlama elemanı (switching device) |
| Benzerlik | Empedans uydurma devreleri |
| Fark | FET'ler gerilim kontrollü, BJT'ler akım kontrollü elemanlardır |
| Fark | FET'lerin giriş empedansı daha yüksektir, BJT'lerin kazancı daha yüksektir |
| Fark | FET'ler sıcaklık değişimlerine daha az duyarlıdır ve tümleşik devrelere daha kolay yerleştirilir |
| Fark | FET'ler genelde statik elektriğe BJT'lerden daha duyarlıdır |

Hoca, iki elemanın endüstride en yaygın ortak kullanımının anahtarlama olduğunu, yükselteç devrelerinde ise daha çok BJT'nin tercih edildiğini belirtti.

> **Hocanın vurgusu:** En büyük ve kesinlikle bilinmesi gereken fark, FET'lerin gerilim kontrollü, BJT'lerin akım kontrollü olmasıdır.

BJT'de kolektör-emetör akımını belirleyen şey baz akımı $I_B$ ile $\beta$ parametresinin çarpımıydı ($I_C = \beta I_B$); yani transistör bir akım kontrol devresi oluşturur. Hoca bunu slayttaki "current" kelimesinin yanına $I_B$, $\beta$ ve $I_{C\text{-}E}$ yazarak gösterdi (ekrandan, 00:10:00). FET'te ise kontrol ucuna (gate) verilen akımın, drain ile source arasındaki kanaldan geçen akım üzerinde etkisi yoktur. Kanal akımını gate ile source arasındaki gerilim farkı ($V_{GS}$) belirler.

Sıcaklık konusunda hoca şunu açıkladı: sıcaklık, malzemenin direncini değiştiren fiziksel bir etkendir ve direnç değişimi akımı artırıp azaltır. Akım kontrollü çalışan BJT bu yüzden sıcaklıktan daha çok etkilenir; gerilim kontrollü FET daha az etkilenir.

FET'lerin daha çok etkilendiği konu ise statik elektriktir. Devre üzerinde oluşan statik yük, gerilim seviyesinde dalgalanmalara yol açar; gerilimle kontrol edilen FET bu yüzden statik gerilime daha hassastır. Son olarak FET'ler, işlemsel yükselteçlerde olduğu gibi yüksek giriş empedansına sahip elemanlardır.

> **Ders sonrası not:** Hoca statik elektrik etkisini "devre üzerinde bir manyetik alanın oluşması" diye anlattı; statik elektrik manyetik değil, elektrik yük birikimidir. FET'lerin (özellikle MOSFET'lerin) hassasiyeti, büyük olasılıkla gate altındaki çok ince yalıtkan katmanın statik boşalmayla kolayca delinebilmesinden kaynaklanır.

## 2. FET Türleri ve JFET Yapısı

FET'in en temel türü JFET'tir (junction FET, eklem FET). "FET" denince genellikle JFET kastedilir. MOSFET (metal oxide semiconductor FET, metal oksit yarı iletken FET) farklı bir türdür ve kendi içinde ikiye ayrılır: D-tipi (depletion, boşaltmalı) MOSFET ve E-tipi (enhancement, zenginleştirmeli) MOSFET.

### 2.1 JFET'in yapısı

Diyotta ve transistörde olduğu gibi JFET'te de n ve p malzemeler iç içe yerleştirilir. Amaç yine boşluk bölgesi (depletion region) üzerinde oynamaktır: drain, source ve gate arasındaki bütün etkiler, ortadaki kanalın genişliğini, yani kanalın direncini değiştirmeye yöneliktir.

### 2.2 Uçlar

JFET'in üç ucu, BJT uçlarına şöyle benzetilebilir:

| JFET ucu | BJT karşılığı |
|---|---|
| Drain (D) | Kolektör |
| Source (S) | Emetör |
| Gate (G) | Baz (ana tetikleme ucu) |

### 2.3 n-kanal ve p-kanal

Kanalın tipi drain ile source arasındaki malzemeye göre belirlenir. Gate her zaman kanalın tersi tipte malzemeye bağlıdır. n-kanallı JFET'te drain-source arasındaki kanalda elektronlar (n tipi) çoğunluktadır, gate'in bağlı olduğu bölgelerde ise holler (p tipi) çoğunluktadır.

### 2.4 Musluk benzetmesi

Hoca JFET'i bir musluğa benzetti: gate musluğun vanasıdır, source suyun geldiği kaynaktır, drain de suyun aktığı yerdir. Vana açılıp kapanarak ya da kısılarak akış kontrol edilir; JFET'te bu kısma işlemi tamamen gate gerilimiyle yapılır ve böylece kanaldan geçen akım kontrol edilir.

## 3. JFET'in Çalışma Durumları ve Pinch-off

Slayta göre bir JFET için üç temel çalışma durumu vardır (ekrandan, 00:15:00):

- $V_{GS} = 0$ iken $V_{DS}$'nin pozitif bir değere doğru artırılması.
- $V_{GS} < 0$ iken $V_{DS}$'nin belli bir pozitif değerde tutulması.
- Gerilim kontrollü direnç olarak kullanım.

### 3.1 $V_{GS} = 0$, $V_{DS}$ artıyor

İlk durumda gate ile source arasına bir gerilim kaynağı bağlanmamıştır; gate ile source arasında potansiyel farkı yoktur. Drain'e ise pozitif bir gerilim verilir ve bu gerilim artırılır.

Hoca derse bir soru yöneltti: Boşluk bölgesinin genişlemesi ya da daralması neden istenir; yol genişken ne olur, darken ne olur? Cevabı kendisi verdi: amaç akımı kontrol etmektir. Kanalın direnci değiştikçe drain'den source'a akan $I_D$ akımı değişir; geniş bir yoldan rahat geçer, dar bir yolda daha büyük dirençle karşılaşır.

n-kanallı JFET'te drain'e artı gerilim verildiğinde kanaldaki elektronlar artı uca doğru çekilir. Gate-source arasında kutuplama olmadığı için p bölgelerini çeken ya da iten bir etki yoktur, ama elektronların çekilmesiyle kanal ile p bölgeleri arasındaki boşluk bölgesi genişler, kanal daralır ve direnç artar.

> **Ders sonrası not:** Hoca bu bölümde, kanal direnci arttıkça akımın da arttığını söyledi. Bu ifade yanlıştır: direnç artışı tek başına akımı azaltır. $V_{DS}$ artarken $I_D$'nin artmasının nedeni uygulanan gerilimin artmasıdır; kanal direnci de bu sırada arttığı için akımın artış hızı giderek azalır ve pinch-off'ta akım doyuma ulaşır.

### 3.2 Pinch-off noktası

$V_{DS}$ artırılmaya devam edildikçe kanal bir noktada neredeyse tamamen kapanır. Bu noktaya pinch-off (kısılma) noktası, bu gerilime de pinch-off gerilimi $V_P$ denir. Slaytta n-kanallı JFET'in kesiti gösterilir: gate iki yandaki p bölgelerine bağlıdır, $V_{GS} = 0$ V'tur, drain-source arasına $V_{DS} = V_P$ uygulanmıştır ve iki boşluk bölgesi drain'e yakın kısımda birbirine değmek üzeredir (ekrandan, 00:20:00).

Slayttaki açıklama: $V_{GS} = 0$ iken $V_{DS}$ daha da pozitif bir değere çıkarılırsa boşluk bölgesi n kanalını "kısacak" kadar büyür. Bu, kanal akımının ($I_D$) 0 A'e düşeceğini düşündürür; ama tam tersi olur: $V_{DS}$ arttıkça $I_D$ de artar (ekrandan, 00:20:00).

Hoca bunu şöyle açıkladı: pratikte boşluk bölgeleri birbirini yüzde yüz örtemez. Çok küçük bir açıklık kalır ve bu açıklık, JFET'in en yüksek akımı geçirdiği durumdur. Bu yüzden pinch-off noktasında $I_D$ sıfıra düşmez, JFET'in alabileceği en büyük değer olan $I_{DSS}$'e eşit olur. Hoca bu durumu $V_{GS} = 0$ için $I_D$-$V_{DS}$ grafiği üzerinde gösterdi: $V_{DS}$ arttıkça $I_D$ artar ve $V_{DS} = V_P$ noktasında $I_D = I_{DSS}$'e ulaşır.

p-kanallı JFET'te aynı davranış için $V_{DS}$ pozitif değil, negatif verilir.

> **Ek bilgi (derste anlatılmadı):** Pinch-off'tan sonra $V_{DS}$ artırılsa da $I_D$ yaklaşık $I_{DSS}$ değerinde sabit kalır; bu bölgeye doyma (saturation) bölgesi denir. Pinch-off'tan önceki bölgede eleman bir direnç gibi davranır (ohmik bölge).

### 3.3 $V_{GS} < 0$

İkinci kullanımda gate ile source arasına bir gerilim bağlanır. Amaç boşluk bölgesini daha hızlı büyütmektir. Slaytta n-kanallı JFET'te gate'e source'a göre $-1$ V verilmiştir ($V_{GS} = -1$ V), $V_{DS} > 0$ V'tur ve gate akımı $I_G = 0$ A'dir; slayttaki ifade "$V_{GS}$ daha negatif oldukça boşluk bölgesi büyür" şeklindedir (ekrandan, 00:25:00).

n-kanallı JFET'te gate p tipi olduğu için gate'e negatif gerilim verildiğinde p bölgesindeki holler de kanal sınırından uzaklaşır; elektronların drain tarafından çekilmesiyle birlikte boşluk bölgesi, $V_{GS} = 0$ durumuna göre daha erken oluşur. Bunun sonucu, $I_D$'nin doyma değerine daha düşük gerilim ve akım seviyelerinde ulaşmasıdır. Pinch-off gerilimi de bir miktar düşer; hoca bunun ayrıntısının çok önemli olmadığını söyledi.

> **Hocanın vurgusu:** n-kanalda $V_{GS}$ negatif yönde, p-kanalda pozitif yönde artırıldıkça $I_D$ doymaya daha düşük seviyelerde ulaşır. FET'in gerilim kontrolü tam olarak budur: $V_{GS}$ ile boşluk bölgesi değiştirilerek akım kontrol edilir.

### 3.4 İki taraflı pinch-off

$V_{DS}$ sabit bırakılıp $V_{GS}$ negatif yönde artırılmaya devam edilirse, $V_{DS}$'ye bağlı olmaksızın bir noktada kanal tamamen kapanır. Bu noktada $I_D = 0$ olur. Hoca bu ayrımı şöyle özetledi:

- $V_{GS}$ tarafındaki pinch-off kanalı tamamen kapatır: $I_D = 0$ (bu, $V_{GS} = V_P$ durumudur).
- $V_{DS}$ tarafındaki pinch-off akımı doyuma götürür: $I_D = I_{DSS}$.

### 3.5 Kırılma

$V_{DS}$ sonsuza kadar artırılamaz. Belli bir değerden sonra JFET kırılmaya (breakdown) girer ve bozulur; bu sınır elemanın veri sayfasında (data sheet) verilir. Kırılma bölgesi karakteristik eğrilerde de görülebilir.

### 3.6 Gerilim kontrollü direnç

JFET gerilim kontrollü direnç olarak da kullanılabilir. Çalışma karakteristiği aynıdır; bu kullanımda bir formülle, iç direnç $r_o$'dan istenen direnç değeri $V_{GS}$'ye bağlı olarak ayarlanır. Hoca, $V_{GS} = V_P$ durumunda ifadenin tanımsız olduğunu, çünkü akım oluşmadığı için elemanın bu durumda direnç olarak çalışmadığını belirtti.

<!-- BELİRSİZ: formülün yazılı olduğu slayt karelerde yok. Hocanın tarifi, büyük olasılıkla r_d = r_o / (1 - V_GS/V_P)^2 formülüdür. -->

### 3.7 p-kanallı JFET

p-kanallı JFET'te yapı aynıdır, yalnız polariteler ters çevrilir: $V_{DS}$ negatif verilerek p kanalındaki holler çekilir, $V_{GS}$ pozitif verilerek gate'in n bölgesindeki elektronlar uzaklaştırılır. Karakteristikte $I_D$'nin doyum seviyesi, artan pozitif $V_{GS}$ değerleriyle düşer.

## 4. JFET Sembolü, Shockley Denklemi ve Transfer Eğrisi

### 4.1 Sembol

Transistörde olduğu gibi FET sembolünde de bir ok vardır. JFET'te ok gate ucundadır ve kanalın tipini gösterir: n-kanallı JFET'te ok gate'ten kanala doğru, yani içeri bakar. Slayttaki n-kanallı JFET sembolünde drain üstte, source altta, gate soldadır; $I_D$ drain'e girip aşağı akar, $V_{DS}$ drain (+) ile source (−) arasında, $V_{GS}$ gate (+) ile source (−) arasında tanımlanır (ekrandan, 00:30:00). p-kanallı JFET'te ok dışarı bakar.

Ticari JFET'lerde bacaklar 1-2-3 diye numaralandırılır, ama hangi numaranın drain, source ya da gate olduğu üreticiye göre değişir (bazı yapılarda ortadaki bacak gate olabilir). Bacak bağlantısı mutlaka veri sayfasından okunmalıdır.

### 4.2 Shockley denklemi

BJT'de $I_B$ ile $\beta$'nın çarpımından $I_C$ ve $I_E$'ye geçiliyordu. JFET'te $I_D$'ye gerilimler üzerinden geçilir. Bütün hesapların yapılacağı tek formül şudur (ekrandan, 00:45:00):

$$I_D = I_{DSS}\left(1 - \frac{V_{GS}}{V_P}\right)^2$$

Gate-source geriliminin pinch-off gerilimine oranı, ana koldaki akımı $I_{DSS}$'e göre ölçekler:

- $V_{GS} = V_P$ ise $I_D = 0$.
- $V_{GS} = 0$ ise (gate'e gerilim verilmemişse) $I_D = I_{DSS}$.

### 4.3 Transfer eğrisi

Shockley denkleminden çizilen $I_D$-$V_{GS}$ grafiğine transfer eğrisi denir; bu, elemanın karakteristik eğrisidir ve soruların hepsi bu eğri üzerinde bir nokta bulunarak çözülür. Slaytta transfer eğrisi ile $I_D$-$V_{DS}$ çıkış karakteristiği yan yana gösterilir; soldaki eğri, sağdaki ailenin $V_{GS}$'ye göre özetidir.

Eğrinin iki uç noktası doğrudan bilinir: $V_{GS} = V_P$'de $I_D = 0$, $V_{GS} = 0$'da $I_D = I_{DSS}$. Ancak eğri doğrusal olmadığından iki nokta arasına düz çizgi çekilemez; birkaç ara nokta daha hesaplanarak elle çizilir.

Ezberlenebilecek pratik noktalar slayttaki özet tablosunda işaretlidir (ekrandan, 00:45:00):

| $V_{GS}$ | $I_D$ |
|---|---|
| $0$ | $I_{DSS}$ |
| $0{,}3V_P$ | $I_{DSS}/2$ |
| $V_P/2$ | $I_{DSS}/4$ |
| $V_P$ | $0$ |

Formülde $I_D = I_{DSS}/2$ konursa $V_{GS} \approx 0{,}3V_P$ çıkar; $V_{GS} = V_P/2$ konursa $I_D = I_{DSS}(1/2)^2 = I_{DSS}/4$ çıkar.

> **Ek bilgi (derste anlatılmadı):** $0{,}3V_P$ değeri yaklaşıktır: $I_D = I_{DSS}/2$ için tam çözüm $V_{GS} = V_P(1 - 1/\sqrt{2}) \approx 0{,}293V_P$'dir. $0{,}3V_P$ konursa $I_D = 0{,}49\,I_{DSS}$ çıkar.

## 5. D-Tipi MOSFET

MOSFET'ler, JFET'in ek özellikler kazandırılmış hâlidir. İki türü vardır: D-tipi (depletion) ve E-tipi (enhancement).

### 5.1 Yapı

Slayttaki D-tipi MOSFET yapısı (ekrandan, 00:35:00):

| Bölge | Açıklama |
|---|---|
| Drain (D) ve Source (S) | Metal kontaklarla n katkılı bölgelere bağlıdır |
| n kanalı | İki n bölgesini birleştirir |
| Gate (G) | Kanala ince bir $\mathrm{SiO_2}$ yalıtkan katmanla bağlıdır |
| Alttaş (substrate) | n bölgeleri p katkılı alttaş üzerindedir; alttaşın ayrı bir ucu (SS) olabilir |

Kanal yine MOSFET'in n-kanallı ya da p-kanallı olduğunu belirler. Hoca alttaş ucunun (besleme bacağı) çok önemli olmadığını, burada da hedefin boşluk bölgesini değiştirmek olduğunu söyledi.

### 5.2 Boşaltma ve zenginleştirme modu

D-tipi MOSFET'in boşaltma modu (negatif $V_{GS}$ tarafı) JFET'in yaptığı işin aynısıdır ve aynı formülle hesaplanır:

$$I_D = I_{DSS}\left(1 - \frac{V_{GS}}{V_P}\right)^2$$

D-tipi MOSFET'in kattığı şey zenginleştirme (enhancement) modudur. n-kanallı elemanda gate tarafı p tipi olduğu için boşaltma modunda $V_{GS}$ negatif verilir. D-tipi MOSFET ayrıca pozitif $V_{GS}$ ile de çalışır; bu bölgede $I_D$ akımı $I_{DSS}$'in üstüne çıkar. Formül aynıdır: $V_{GS}/V_P$ negatif olacağından parantez 1'den büyük olur ve $I_D > I_{DSS}$ çıkar. Slayttaki özet tablosunda D-tipi MOSFET'in transfer eğrisi $V_P$'den başlar, $V_{GS} = 0$'da $I_{DSS}$'ten geçer ve pozitif $V'_{GS}$ değerinde $I'_D > I_{DSS}$ noktasına uzanır (ekrandan, 00:45:00).

> **Hocanın vurgusu:** JFET pozitif $V_{GS}$ bölgesinde çalışmaz; bu bölge yalnız D-tipi MOSFET'e özgüdür.

p-kanallı D-MOSFET'te aynı yapı ters polaritelerle kurulur.

### 5.3 Sembol

MOSFET sembolü JFET sembolünden iki noktada ayrılır: gate ucu kanaldan ayrık (aradaki yalıtkanı temsil eden boşlukla) çizilir ve bir alttaş ucu vardır. Alttaş ucundaki okun yönü kanal tipini gösterir. Alttaş bazen sembol içinde source'a doğrudan bağlı çizilir, bazen ayrı bir uç olarak gösterilir. Bacak bağlantıları yine veri sayfasından okunur.

## 6. E-Tipi MOSFET

### 6.1 Yapı

Slayttaki E-tipi MOSFET yapısı (ekrandan, 00:40:00):

- Drain ve source n katkılı bölgelere bağlıdır.
- Gate, p katkılı alttaşa ince bir $\mathrm{SiO_2}$ yalıtkan katmanla bağlıdır.
- İki n bölgesi arasında kanal yoktur.
- n katkılı malzeme p katkılı alttaş üzerindedir; alttaşın ayrı bir ucu (SS) olabilir.

Fiziksel olarak kanal olmamasına rağmen eleman, drain ve source bölgelerinin tipine göre "n-kanallı E-tipi MOSFET" diye adlandırılır.

### 6.2 Yalnız zenginleştirme modu

E-tipi MOSFET'in boşaltma modu yoktur; çünkü boşaltma modu hazır bir kanal gerektirir. n-kanallı E-MOSFET'te $V_{GS}$ negatif verilirse hiçbir şey olmaz, akım sıfırda kalır. $V_{GS}$ pozitif bir eşik değerini (threshold, $V_{GS(Th)}$ ya da $V_T$) geçtiğinde eleman zenginleştirme moduna girer ve $I_D$'yi doğrusal olmayan biçimde kontrol etmeye başlar.

E-tipi MOSFET için kullanılan, diğerlerinden farklı tek formül şudur (ekrandan, 00:45:00):

$$I_D = k\,(V_{GS} - V_{GS(Th)})^2, \qquad k = \frac{I_{D(on)}}{(V_{GS(on)} - V_{GS(Th)})^2}$$

$k$, BJT'deki $\beta$ gibi elemanın özelliklerinden çıkarılan bir katsayıdır. Veri sayfasında $I_{D(on)}$, $V_{GS(on)}$ ve $V_{GS(Th)}$ değerleri verilir; bunlardan $k$ hesaplanır, sonra herhangi bir $V_{GS}$ için eşik gerilimi çıkarılıp farkın karesi $k$ ile çarpılarak $I_D$ bulunur. Özet tablosundaki E-MOSFET transfer eğrisi $V_{GS(Th)}$'ye kadar sıfırdır, sonra yükselir ve $V_{GS(on)}$'da $I_{D(on)}$ noktasından geçer (ekrandan, 00:45:00).

Hoca, E-tipinin akımı D-tipine göre çok daha "dramatik", yüksek seviyelere çıkarabildiğini söyledi.

p-kanallı E-MOSFET'te gate tarafı n tipidir ve zenginleştirme için $V_{GS}$ negatif verilir.

### 6.3 Sembol

E-tipi MOSFET sembolünün D-tipinden tek farkı, kanalın sürekli çizgi yerine kesikli (tireli) çizgiyle gösterilmesidir; bu, hazır bir kanal olmadığını anlatır.

## 7. VMOS ve CMOS

Hoca bu kısmın genel kültür olduğunu söyledi.

- **VMOS:** daha düzlemsel bir yapı üzerine kurulmuş, arkasında çoğunlukla metal bir soğutma plakası bulunan, soğutma kapasitesi yüksek MOSFET'lerdir. İçinde yine gate, source ve drain yapıları vardır; n-kanallı ve p-kanallı türleri bulunur.
- **CMOS:** daha yaygın kullanılan mimaridir. Birden fazla MOSFET (n ve p kanallı) tek bir plaka üzerinde tanımlanır ve iki kanal ayrı ayrı kutuplanır. Bilgisayar mimarilerinde, lojik devrelerde ve bellek birimlerinde çok kullanılır; çok hızlı anahtarlama imkânı sunar.

Bölümün sonunda hoca üç elemanın transfer eğrilerini bir kez daha özetledi: JFET ve D-MOSFET'in boşaltma kısmı Shockley denklemiyle, D-MOSFET'in zenginleştirme kısmı aynı denklemin pozitif $V_{GS}$ tarafıyla, E-MOSFET ise $k$'li denklemle çizilir.

## 8. FET Kutuplama Devreleri

Transistörlerde olduğu gibi FET'lerde de genel kutuplama devrelerine bakıldı: sabit kutuplama (fixed bias), kendi kendine kutuplama (self-bias) ve gerilim bölücülü kutuplama (voltage divider).

### 8.1 Temel varsayım: $I_G = 0$

FET'in giriş empedansı çok yüksek olduğundan (işlemsel yükselteçte olduğu gibi) gate akımı sıfır alınır: $I_G = 0$ A. Bu, transistörden temel bir farktır: BJT'de $I_B$ sıfır alınmaz, çünkü kontrolü sağlayan akım odur. FET'te düğüm analizi yapıldığında $I_G = 0$ olduğu için $I_D = I_S$ çıkar; bütün FET hesaplarında bu eşitlik kullanılır.

JFET ve D-tipi MOSFET'te transfer eğrisi Shockley denklemiyle çizilir.

### 8.2 Sabit kutuplama

Sabit kutuplamada gate'e sabit bir $V_{GG}$ gerilimi ters yönde uygulanır, source doğrudan toprağa bağlıdır. Drain devresinde KVL yazılırsa:

$$V_{DS} = V_{DD} - I_D R_D$$

Source'ta direnç olmadığı için $V_S = 0$'dır; dolayısıyla $V_D = V_{DS}$ ve $V_G = V_{GS}$ olur. $V_{GG}$ ters bağlandığı için $V_{GS} = -V_{GG}$'dir. Source'ta bir direnç olsaydı, onun gerilimi de KVL'ye eklenecekti.

Hoca, slayttaki ifadede drain gerilimi için kolektörden kalma "$V_C$" yazıldığını, bunun aslında $V_D$ olması gerektiğini belirtti.

<!-- BELİRSİZ: sabit kutuplama slaytı karelerde yok; denklemler altyazıdaki anlatımdan kuruldu. -->

### 8.3 Kendi kendine kutuplama (self-bias)

Slayttaki devre (ekrandan, 00:50:00):

| Eleman | Bağlantı |
|---|---|
| $V_{DD}$ | Üstte besleme |
| $R_D$ | $V_{DD}$ ile drain (D) arasında; $I_D$ aşağı doğru akar |
| n-kanallı JFET | Drain üstte, source altta |
| $R_S$ | Source (S) ile toprak arasında |
| $R_G$ | Gate (G) ile toprak arasında |
| $C_1$ | Giriş $V_i$ ile gate arasında kuplaj kapasitörü |
| $C_2$ | Drain ile çıkış $V_o$ arasında kuplaj kapasitörü |

$I_D = I_S$ olduğundan drain-source gerilimi:

$$V_{DS} = V_{DD} - I_D(R_D + R_S)$$

Gate akımı sıfır olduğu için $R_G$ üzerinde gerilim düşmez ve $V_G = 0$'dır. $R_S$ üzerindeki gerilim source'u gate'e göre pozitif yapar; gate-source gerilimi ters yönde oluşur:

$$V_{GS} = -I_D R_S$$

Çözüm yolu: önce Shockley denkleminden transfer eğrisi çizilir. Sonra $V_{GS} = -I_D R_S$ doğrusu çizilir; bu doğru orijinden geçer. Doğrunun eğriyi kestiği noktadaki akım $I_{DQ}$'dur (Q noktasındaki drain akımı). Bütün soru bu akımla çözülür.

### 8.4 Gerilim bölücülü kutuplama

Slayttaki devre ve denklemler (ekrandan, 00:55:00):

| Eleman | Bağlantı |
|---|---|
| $R_1$ | $V_{DD}$ ile gate düğümü arasında |
| $R_2$ | Gate düğümü ile toprak arasında |
| $R_D$ | $V_{DD}$ ile drain arasında |
| n-kanallı JFET | Gate, $R_1$-$R_2$ ortak düğümüne bağlı; $I_G \cong 0$ A |
| $R_S$ | Source ile toprak arasında |

Gate akımı sıfır olduğu için gate gerilimi, gerilim bölücüdeki $R_2$ üzerindeki gerilime eşittir:

$$V_G = \frac{R_2 V_{DD}}{R_1 + R_2}$$

Gate-source çevresinde Kirchhoff gerilim yasası:

$$V_{GS} = V_G - I_D R_S$$

Drain-source gerilimi:

$$V_{DS} = V_{DD} - I_D(R_D + R_S)$$

Slayttaki son cümle: Q noktası, transfer eğrisini kesen bir doğru çizilerek bulunur (ekrandan, 00:55:00).

### 8.5 Q noktasının bulunması

Hoca devreyi tahtaya yeniden çizdi ve önce yukarıdaki iki denklemi yazdı (ekrandan, 01:00:00). Kutuplama doğrusunu çizmek için iki nokta gerekir; bunlar denklemde sırasıyla $I_D$ ve $V_{GS}$ sıfır alınarak bulunur:

- $I_D = 0$ ise $V_{GS} = V_G$.
- $V_{GS} = 0$ ise $0 = V_G - I_D R_S$, yani $I_D = V_G / R_S$.

Hoca önce $V_{GS} = 0$ durumunu karıştırdı ("bunun için $V_{DD}$ sıfır olmalı" dedi), sonra gerilim bölücü ifadesinin aslında $V_G$ olduğunu yazarak düzeltti: $V_{GS} = V_G - I_D R_S$ ve $V_{GS} = 0$ için $I_D = V_G/R_S$ (ekrandan, 01:00:00).

Slayttaki adımlar (ekrandan, 01:00:00):

1. Doğruyu iki noktayla çiz: $V_{GS} = V_G,\ I_D = 0$ A ve $V_{GS} = 0$ V, $I_D = V_G/R_S$.
2. Transfer eğrisini $I_{DSS}$, $V_P$ ve hesaplanan $I_D$ değerleriyle çiz.
3. Q noktası, doğrunun transfer eğrisini kestiği yerdir.

Slayttaki grafikte transfer eğrisi $V_P$'den $I_{DSS}$'e yükselir; kutuplama doğrusu $+V_G$'deki yatay eksen kesiminden başlayıp $I_D$ eksenini $V_G/R_S$'de keserek sola doğru uzanır ve eğriyi negatif $V_{GS}$ bölgesinde Q noktasında keser.

Transfer eğrisi, elemanın veri sayfasındaki $V_P$ ve $I_{DSS}$ değerleriyle çizilen, elemana özgü eğridir. Doğru ise devrenin direnç yapısından gelir. Q noktasındaki $I_{DQ}$ bulunduktan sonra $V_{DS}$, $V_{DS} = V_{DD} - I_{DQ}(R_D + R_S)$ ile hesaplanır.

## 9. D-Tipi MOSFET Kutuplama Örneği

D-tipi MOSFET kutuplama devreleri JFET'inkilere benzer; slayttaki tek fark notu, D-tipi MOSFET'in pozitif $V_{GS}$ değerleriyle ve $I_{DSS}$'i aşan $I_D$ değerleriyle de çalışabilmesidir (ekrandan, 01:05:00).

### 9.1 Devre

Slayttaki devre (ekrandan, 01:05:00):

| Eleman | Değer ve bağlantı |
|---|---|
| Besleme | $V_{DD} = 18$ V |
| $R_1$ | $110\ \text{MΩ}$, 18 V ile gate düğümü arasında |
| $R_2$ | $10\ \text{MΩ}$, gate düğümü ile toprak arasında |
| $R_D$ | $1{,}8\ \text{kΩ}$, 18 V ile drain arasında |
| $R_S$ | $750\ \text{Ω}$, source ile toprak arasında |
| Eleman | n-kanallı D-tipi MOSFET, $I_{DSS} = 6$ mA, $V_P = -3$ V |
| Giriş/çıkış | $V_i$ kapasitörle gate'e, $V_o$ kapasitörle drain'den |

### 9.2 Gate gerilimi

Hoca derse $V_G$'nin kaç çıktığını sordu, cevap gelmeyince kendisi hesapladı (ekrandan, 01:05:00):

$$V_G = \frac{18 \cdot 10 \times 10^6}{120 \times 10^6} = \frac{180}{120} = 1{,}5\ \text{V}$$

### 9.3 Transfer eğrisi

Eğri $I_{DSS} = 6$ mA ve $V_P = -3$ V ile çizilir:

$$I_D = 6\ \text{mA}\left(1 - \frac{V_{GS}}{-3}\right)^2$$

Hoca pratik noktaları kullandı: $I_{DSS}/2 = 3$ mA için $V_{GS} = 0{,}3V_P = -0{,}9$ V; $I_{DSS}/4 = 1{,}5$ mA için $V_{GS} = V_P/2 = -1{,}5$ V. Ayrıca $V_{GS} = -1$ V için denklemi çözdü:

$$I_D = 6\left(1 - \frac{-1}{-3}\right)^2 = 6\left(\frac{2}{3}\right)^2 = 6 \cdot \frac{4}{9} = \frac{24}{9} \approx 2{,}67\ \text{mA}$$

> **Ders sonrası not:** Hoca $24/9$'u "2,5 diyelim" diye yuvarladı; doğrusu yaklaşık $2{,}67$ mA'dir.

Hesaplanan noktalar (python ile kontrol edildi):

| $V_{GS}$ (V) | $I_D$ (mA) |
|---|---|
| $0$ | $6$ |
| $-0{,}9$ | $2{,}94 \approx 3$ |
| $-1$ | $2{,}67$ |
| $-1{,}5$ | $1{,}5$ |
| $-3$ | $0$ |

Hoca ilk çiziminde eğriyi fazla dik çizdiğini, eğrinin 6 mA'den başlayıp $-3$ V'a giden daha yatık bir eğri olması gerektiğini belirtti.

### 9.4 Kutuplama doğrusu

$V_{GS} = V_G - I_D R_S = 1{,}5 - 750\,I_D$:

- $I_D = 0$ ise $V_{GS} = V_G = 1{,}5$ V.
- $V_{GS} = 0$ ise $I_D = V_G / R_S = 1{,}5 / 750 = 2$ mA.

Hoca bu iki noktayı tahtadaki grafiğe işaretleyip ($V_{GS}$ ekseninde $1{,}5$, $I_D$ ekseninde $2$) aralarından bir doğru çekti; doğrunun eğriyi kestiği noktayı $I_{DQ}$ olarak gösterdi (ekrandan, 01:10:00).

### 9.5 Q noktası ve $V_{DS}$

Hoca kesişim akımını yaklaşık $3{,}1$ mA olarak okudu ve $V_{DS}$ için $18$ V'tan $3{,}1$ mA ile $(1{,}8 + 0{,}75)\ \text{kΩ} = 2{,}55\ \text{kΩ}$'un çarpımının çıkarılacağını söyledi. İşlem (ara adım eklendi):

$$V_{DS} = V_{DD} - I_{DQ}(R_D + R_S) = 18 - 3{,}1\ \text{mA} \cdot 2{,}55\ \text{kΩ} \approx 18 - 7{,}9 = 10{,}1\ \text{V}$$

Python ile denklem sayısal olarak çözüldüğünde $I_{DQ} \approx 3{,}12$ mA, $V_{GSQ} \approx -0{,}84$ V ve $V_{DS} \approx 10{,}05$ V bulunur. İkinci kökün ($I_D \approx 11{,}5$ mA) $V_{GS} \approx -7{,}2$ V'a karşılık geldiği, bunun $V_P = -3$ V'un altında kaldığı ve fiziksel olmadığı görülür (ara adım eklendi).

Hoca, bu slaytın başka bir soruya ait farklı bir diyagramı olabileceğini, devreyi tam hatırlamadığını da söyledi; karedeki devre gerilim bölücülü kutuplamadır.

## 10. E-Tipi MOSFET Kutuplama Devreleri

E-tipinde gate-source geriliminin önce eşik değerini geçmesi ve kanal tipine uygun yönde kutuplanması gerekir. Eşik geçildikten sonra $I_D = k(V_{GS} - V_{GS(Th)})^2$ formülüyle transfer eğrisi çizilir.

> **Hocanın vurgusu:** JFET, D-MOSFET ve E-MOSFET sorularının hepsinde önce elemanın formülünden transfer eğrisi çizilir. Sonra devrenin o anki direnç yapısından iki nokta bulunarak bir doğru çizilir ve kesişimdeki $I_{DQ}$ bulunur.

### 10.1 Geri beslemeli kutuplama

Geri besleme direnciyle gate'in beslendiği yapıda gerilim bölücü yoktur. Gate akımı sıfır olduğu için geri besleme direnci üzerinde gerilim düşmez ve gate ile drain aynı potansiyeldedir:

$$V_{GS} = V_{DS} = V_{DD} - I_D R_D$$

Doğrunun iki noktası:

- $I_D = 0$ ise $V_{GS} = V_{DD}$.
- $V_{GS} = 0$ ise $I_D = V_{DD} / R_D$.

Bu doğru, mavi renkle çizilmiş E-MOSFET transfer eğrisiyle kesiştirilerek Q noktası bulunur; $I_{DQ}$'dan $V_{DS}$ hesaplanır.

<!-- BELİRSİZ: geri beslemeli kutuplama slaytı karelerde yok; devre ve denklemler altyazıdan kuruldu. -->

### 10.2 Gerilim bölücülü kutuplama

Slayttaki devre ve denklemler (ekrandan, 01:15:00): $R_1$ $V_{DD}$ ile gate arasında, $R_2$ gate ile toprak arasında, $R_D$ $V_{DD}$ ile drain arasında, $R_S$ source ile toprak arasındadır; eleman n-kanallı E-tipi MOSFET'tir ve $I_G = 0$ A'dir.

$$V_G = \frac{R_2 V_{DD}}{R_1 + R_2}, \qquad V_{GS} = V_G - I_D R_S, \qquad V_{DS} = V_{DD} - I_D(R_S + R_D)$$

Hoca transfer eğrisini tahtaya çizdi: eğri $V_{TH}$'ye kadar sıfırdır, sonra $k(V_{GS} - V_{TH})^2$ biçiminde yükselir (ekrandan, 01:15:00). Doğrunun iki noktası JFET'teki gibidir: $V_{GS} = 0$ için $I_D = V_G / R_S$, $I_D = 0$ için $V_{GS} = V_G$. Kesişimden bulunan $I_{DQ}$, $(R_D + R_S)$ ile çarpılıp $V_{DD}$'den çıkarılınca $V_{DS}$ elde edilir.

### 10.3 p-kanallı elemanlar

p-kanallı elemanlarda yöntem değişmez. Yalnız transfer eğrisinin yönü değişir ve eksenlerin kesildiği noktalar ters taraflara düşer; Q noktası da buna göre tam ters biçimde çıkar.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:16:26): JFET'te boşluk bölgesinin genişletilmesi ya da daraltılması neden istenir? Kanal genişken ve darken ne olur?

> **Cevap (derste verildi):** Amaç kanaldan geçen akımı kontrol etmektir. Kanal genişken akım rahat geçer, kanal daraldıkça direnç artar. Boşluk bölgesini değiştirmek kanalın direncini, dolayısıyla $I_D$'yi değiştirir; FET'te bu kontrol $V_{GS}$ (ve $V_{DS}$) gerilimiyle yapılır.

**Soru 2** (ekrandan, 01:05:00; derste sözlü, 01:01:59): Şekildeki n-kanallı D-tipi MOSFET devresinde $V_{DD} = 18$ V, $R_1 = 110\ \text{MΩ}$, $R_2 = 10\ \text{MΩ}$, $R_D = 1{,}8\ \text{kΩ}$, $R_S = 750\ \text{Ω}$, $I_{DSS} = 6$ mA, $V_P = -3$ V'tur. $V_G$'yi, Q noktasını ve $V_{DS}$'yi bulun.

> **Çözüm (derste verildi, sonuç python ile kontrol edildi):**
> - $V_G = 18 \cdot 10 / 120 = 1{,}5$ V.
> - Transfer eğrisi: $(0;\ 6)$, $(-0{,}9;\ 3)$, $(-1;\ 2{,}67)$, $(-1{,}5;\ 1{,}5)$, $(-3;\ 0)$ [V; mA].
> - Kutuplama doğrusu $V_{GS} = 1{,}5 - 750\,I_D$: $(1{,}5\ \text{V};\ 0)$ ve $(0;\ 2\ \text{mA})$.
> - Kesişim: $I_{DQ} \approx 3{,}1$ mA, $V_{GSQ} \approx -0{,}84$ V.
> - $V_{DS} = 18 - 3{,}1\ \text{mA} \cdot 2{,}55\ \text{kΩ} \approx 10{,}1$ V (son sayısal sonuç derste söylenmedi, ara adım eklendi).

## Dersin Toparlaması

Bu derste FET'lerin temel fikri tekrar edildi: FET, gate-source gerilimiyle boşluk bölgesini ve dolayısıyla kanal direncini değiştirerek drain akımını kontrol eden gerilim kontrollü bir elemandır. JFET'te $V_{GS} = 0$ iken $V_{DS} = V_P$'de akım $I_{DSS}$'te doyuma ulaşır, $V_{GS} = V_P$'de ise kanal tamamen kapanır. JFET ve D-tipi MOSFET Shockley denklemiyle, E-tipi MOSFET ise eşik gerilimine dayanan $k(V_{GS} - V_{GS(Th)})^2$ denklemiyle tanımlanır; D-tipi MOSFET pozitif $V_{GS}$ ile $I_{DSS}$'in üstüne çıkabilir, E-tipi yalnız eşiğin üstünde iletir.

Kutuplama analizinde bütün FET'ler için aynı yol izlenir: $I_G = 0$ ve $I_D = I_S$ kabul edilir, elemanın transfer eğrisi çizilir, devrenin direnç yapısından KVL ile iki noktalı kutuplama doğrusu çıkarılır, kesişimdeki $I_{DQ}$ ile $V_{DS}$ hesaplanır. Hoca bir sonraki aşamada bu yöntemle sayısal soruların çözüleceğini ve bu tür soruları çözebilmek için devre teorisindeki KCL ve KVL'nin iyi bilinmesi gerektiğini vurguladı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
