# Ders 17 Genişletilmiş Notu: İşlemsel Kuvvetlendiriciler (Op-Amp): İdeal ve Gerçek Op-Amp, Karşılaştırıcı ve Temel Yükselteç Devreleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Op-amp nedir, nerede kullanılır
- 2. Kazanç kavramı
- 3. Op-amp uçları
- 4. Op-amp eşdeğer devresi ve ideallik
- 5. İdeal op-amp kuralları
- 6. Pratik değerler, besleme sınırı ve doyum
- 7. Açık çevrim kullanım: gerilim karşılaştırıcı
- 8. Kapalı çevrim kazancı ve eviren yükseltecin çıkarılışı
- 9. Diğer kazanç türleri
- 10. İdeal olmayan op-amp ile kapalı çevrim kazancı
- 11. Op-amp devre yapıları
- Örnek Sorular
- Dersin Toparlaması

## 1. Op-amp nedir, nerede kullanılır

Bu derste işlemsel kuvvetlendirici (Türkçe adıyla), İngilizce adıyla operational amplifier, kısaca op-amp konusu işlenir. Hoca konuya diyotla bir benzetme kurarak girer: diyotu anlatırken ideal ve ideal olmayan diyot ayrımı yapılmıştı; gerçek diyotun 0,7 V bariyer gerilimi gibi, eşiği geçmeden iletime geçmeme gibi kısıtları vardı. Op-amp'ta da aynı biçimde ideal ve ideal olmayan yapı ayrı ayrı incelenir ve aralarındaki fark gösterilir. Uygulamalarda kullanılan op-amp'lar tam olarak ideal değildir, "neredeyse ideal" (almost ideal) op-amp'lardır; uygulamalar ideal op-amp'ın davranışını modelliyormuş gibi çözülür.

Op-amp'ın genel tanımı şudur: girişteki gerilime karşılık çıkışta yüksek kazançlı bir gerilim veren devre elemanı. İç yapısına bakıldığında transistörler, daha ileri op-amp'larda FET ve MOSFET'ler (sonraki haftaların konuları) ve dirençler bulunur; derste op-amp kılıf düzeyinde ele alınır. Hocanın özet tanımı: teoride sonsuz kazanç sunabilen, pratikte belli kriterlere bağlı bir kazanç sunabilen elektronik devre elemanı.

Kullanım alanları "Op Amps Applications" slaytında listelenmiştir (ekrandan, 00:10:00):

- Ses yükselteçleri (audio amplifiers): cep telefonu, bilgisayar, müzik çalar ve benzeri cihazlardaki hoparlör ve mikrofon devreleri. Hoca günlük hayattaki "amfi" devrelerini örnek verir.
- Enstrümantasyon yükselteçleri: kalp monitörleri ve oksijen sensörleri dahil biyomedikal sistemler. Hoca EKG ve EEG gibi çok küçük genlikli sinyallerin filtrelendikten sonra daha fazla sönümlenmemesi için op-amp ile yükseltildiğini anlatır.
- Güç yükselteçleri: güç elektroniğiyle ilgili, elektrik-elektronik mühendisliğinin ciddi bir konusudur.
- Analog bilgisayarlar: integral alıcı, türev alıcı, toplayıcı ve çarpıcıların birleşimi. Hoca burada 0 ve 1 yerine aradaki gerilim farklarının hesaplamada kullanıldığını, bu hassasiyetin artırılması için yükseltme gerektiğini söyler.

Hoca bir uyarı da ekler: op-amp girişteki gürültüyü de çıkışta yükseltir. Filtre devresi iyi değilse op-amp dikkatli kullanılmalıdır.

## 2. Kazanç kavramı

Yükseltme denince akla genelde 2 V'u 5 V yapmak gelir. Hoca 2 V'u $-5$ V yapmanın da yükseltme olduğunu vurgular. Devre teorisinde olduğu gibi eksi işaret büyüklüğün küçük olduğunu değil, yönünü gösterir; bu durumda sinyalin fazı ya da yönü değişmiştir.

Bir sinyali 0,3 katına indirmek de bu anlamda bir "yükselteç" işlemi sayılır: örneğin 1 V girişe karşılık çıkışta 0,3 V alınabilir. Kazanç (gain) çıkışın girişe oranıdır:

$$A = \frac{V_o}{V_{in}}$$

Bu oran 0,3 bile olsa bir yükseltme katsayısı olarak adlandırılır. Hoca, çok yüksek güçlü sistemlerde birden küçük bir katsayıyla çarpmanın gerekebileceğini örnek verir.

## 3. Op-amp uçları

Op-amp'ın veri sayfalarında farklı kılıf yapıları görülebilir, ama ideal anlatımda kullanılan sembol iki giriş ve bir çıkışı olan üçgendir. Daha ayrıntılı gösterimlerde besleme uçları da çizilir. Temelde beş uç önemlidir ("Terminals on an Op Amp", ekrandan, 00:15:00):

| Uç | Açıklama | Pin (slayttaki örnek) |
|---|---|---|
| $+$ giriş | Evirmeyen giriş (non-inverting input) | 3 |
| $-$ giriş | Eviren giriş (inverting input) | 2 |
| $V+$ | Pozitif besleme (positive rail) | 4 |
| $V-$ | Negatif besleme (negative rail) | 11 |
| Çıkış | Output terminal | 1 |

Negatif besleme ucuna illa negatif bir gerilim verilmesi gerekmez. Bu uç, yapılacak işlemde çıkışın alabileceği en düşük değeri gösterir; örneğin buraya 0 V da verilebilir ve karşılaştırıcı devrede çıkış en düşük 0 V olur. Besleme uçları aslında çıkışın referans aralığıdır.

## 4. Op-amp eşdeğer devresi ve ideallik

Kılıfın içine bakıldığında iki direnç görülür: giriş direnci ve çıkış direnci. "Op Amp Equivalent Circuit" slaytındaki eşdeğer devre şöyledir (ekrandan, 00:20:00):

```text
 V2 o----(+)----+
                |
               Ri      v_d = v2 - v1  (Ri üzerinde)
                |
 V1 o----(-)----+

           +---[ Ro ]----o Vo
           |
       (+ A·v_d -)   gerilim kontrollü gerilim kaynağı
           |
          GND
```

Slayttaki ifadeler: $v_d = v_2 - v_1$; "A is the open-loop voltage gain" ($A$ açık çevrim gerilim kazancıdır); bağımlı kaynak "voltage controlled voltage source" olarak işaretlenmiştir.

Kazanç şöyle oluşur: $V_2$ ile $V_1$ arasındaki potansiyel farka $v_d$ denir. İçeride $v_d$'nin $A$ katı kadar gerilim üreten bir kaynak vardır. Hocanın örneği: aradaki fark 5 V ve kazanç 3 ise kaynak $3 \times 5 = 15$ V üretir. Kazanç böylece $v_d$'nin $A$ katı olarak $V_o$'ya yansır.

Burada iki parametre öne çıkar:

- $A$: kullanılan malzemenin, üretimin spesifikasyonundan gelir; ona dokunulamaz.
- $v_d$: kazancı asıl etkileyen büyüklüktür. $v_d$ $R_i$ üzerinde oluşur; $v_d$'yi en büyük yapmak için $R_i$'nin sonsuz büyük olması gerekir.

Kazancı en büyük yapmanın ikinci yolu $R_o$'yu en küçük yapmaktır. Çıkış tarafında KVL yazılırsa (hocanın tahtaya yazdığı biçim):

$$A v_d - R_o\, i = v_o$$

$R_o$ büyüdükçe $R_o i$ düşümü artar ve çıkışa yansıyan gerilim azalır.

Gerçek op-amp'ta bunlar sonlu değerlerdir: $R_i$ birkaç megaohm, $R_o$ çok küçük bir direnç. <!-- BELİRSİZ: altyazıda R_o için "birkaç mil ohmluk" geçiyor; ohm mu miliohm mu olduğu net değil. --> İdeal op-amp'ta ise $R_i = \infty$ (açık devre) ve $R_o = 0$ (kısa devre) kabul edilir. Hoca bunu ideal diyot kabulüne benzetir: ideal diyotta sıfırın üstündeki her gerilimde iletim varsayılıyor, 0,7 V bariyeri yok sayılıyordu.

## 5. İdeal op-amp kuralları

$R_i$ açık devre kabul edildiğinden op-amp'ın içine akım sızmaz. Girişe bir direnç bağlansa bile o dirençten geçen akım op-amp'ın içine girmez; iki giriş kolundaki akımlar birbirine eşit ve sıfırdır. Gerçekte sonsuz direnç yapılsa da çok küçük bir sızıntı akımı olabilir, ama ideal kabulde yok sayılır.

İkinci kural, op-amp giriş terminallerindeki gerilimlerin birbirine eşit olmasıdır. Hoca, burada devrenin sol tarafındaki gerilimlerin değil, tam op-amp giriş uçlarındaki gerilimlerin kastedildiğini belirtir.

- **Kural 1:** $i_1 = i_2 = 0$ (op-amp girişlerine akım girmez).
- **Kural 2:** $v_1 = v_2$, yani $V_N = V_P$ (giriş uçları arasında gerilim farkı yoktur).

> **Hocanın vurgusu:** Bu iki kural sorular çözülürken kesinlikle göz önünde bulundurulacaktır. Hassasiyetin önemli olmadığı durumlarda, aksi belirtilmedikçe sorular ideal op-amp varsayılarak çözülür.

## 6. Pratik değerler, besleme sınırı ve doyum

İdeal op-amp'ta sonsuz giriş direnci sonsuz kazanca karşılık gelir; çıkışta $R_o = 0$ alınır ki kazanç çıkışta sönümlenmesin. Hocanın verdiği pratik değerler:

- Açık çevrim kazanç: yüz binlerden çok daha büyük değerlere; bazı op-amp'larda bin katından başlayan kazançlar.
- Giriş direnci: megaohm, hatta gigaohm mertebesi.
- Çıkış direnci: girişe göre çok düşük.
- Besleme: değişebilir, genelde en çok $\pm 30$ V.

> **Ek bilgi (derste anlatılmadı):** Ekranda bu sırada gösterilen "dB" slaytında desibel tanımı $10\log(P/P_{ref})$ ya da $20\log(V/V_{ref})$ olarak verilmiş, $20\log(V_o/V_{in}) = 20\log A = 100$ için $A = 10^5 = 100000$ hesaplanmıştır (ekrandan, 00:25:00). $P = V^2/R$ olduğundan gerilim oranında katsayı 20'dir. Hoca bu slaytı ve veri sayfası okumayı ayrıntılı anlatmadan geçti.

Besleme gerilimlerinin önemi şudur: op-amp yoktan var eden bir cihaz değildir. Girişte 5 mV verip çıkışta 500 V almak mümkün değildir. Beslemeye $+30$ V ve $-30$ V verildiyse kazanç ne olursa olsun çıkış en çok 30 V olabilir; giriş, besleme referans aralığı içinde çıkışa yükseltilir.

"Voltage Transfer Characteristic" slaytındaki grafik bunu gösterir (ekrandan, 00:30:00): yatay eksen $v_d$, dikey eksen $v_o$. Ortada eğimi $A v_d$ olarak işaretlenmiş doğrusal bir bölge ("Range where we operate the op amp as an amplifier") vardır; bu bölgenin sağında çıkış $V_{CC}$'de, solunda $-V_{CC}$'de yatay olarak sabitlenir. Hoca bunları pozitif doyum, negatif doyum ve doğrusal bölge diye adlandırır. Kazanç çarpımı beslemeyi aşarsa çıkış besleme değerine sabitlenir; doğrusal bölgedeki istenen değerler kapalı çevrim tasarımıyla elde edilir.

## 7. Açık çevrim kullanım: gerilim karşılaştırıcı

Op-amp iki biçimde kullanılır: açık çevrim (open loop) ve kapalı çevrim (closed loop). Çıkış girişlerden birine ya da ikisine geri beslenmişse kapalı çevrim söz konusudur. Kapalı çevrimin avantajı, kullanılan dirençlerin değerleriyle farklı kazanç katsayıları elde edilebilmesidir. Açık çevrimde ise çıkış besleme değerleri arasında kalır ve ayarlanabilir bir katsayı yoktur.

### 7.1 İlk örnek: evirmeyen uç topraklı

Slayttaki devrede geri besleme ve direnç yoktur: eviren uca $V_s$ bağlı, evirmeyen uç 0 V'a (toprağa) bağlıdır. Hoca beslemeleri $+18$ V ve $-18$ V seçer. Kural şudur: hangi girişin gerilimi büyükse, o uca karşılık gelen besleme çıkışta görülür.

- $V_s > 0$: eviren taraf büyük, $v_o = -18$ V.
- $V_s = -2$ V (kaynak ters bağlanmış gibi): evirmeyen taraf büyük, $v_o = +18$ V.
- $V_s = 0$: iki taraf eşit, $v_o = 0$.

Gerilim karşılaştırıcı devreler yalnız açık çevrim, yani geri beslemesiz tasarımlarla mümkündür.

### 7.2 İkinci örnek: evirmeyen uçta 5 V

İki gerilim kaynağı vardır: evirmeyen uçta $V_2 = 5$ V, eviren uçta $V_s$. Slaytta besleme verilmemiştir; hoca $V+ = 30$ V ve $V- = -30$ V seçer. Sonuçlar "Örnek Sorular" bölümünde verilmiştir.

## 8. Kapalı çevrim kazancı ve eviren yükseltecin çıkarılışı

Kapalı çevrimde çıkış girişe geri beslenir. Bu tasarımın amacı, deminki gibi gerilimleri karşılaştırıp çıkışa beslemeyi vermek değil, ayarlanabilir bir katsayı elde etmektir.

"Example 02: Closed Loop Gain" slaytındaki devre şöyledir (ekrandan, 00:35:00):

```text
            i_f -->
        +----[ Rf ]-----+
        |               |
 Vs(+)--[ R1 ]--+--(-)  |
  i_s -->      v1       >---+---o Vo
           +-------(+)      |
           |      v2        |
 Vs(-)-----+---- GND -------+ (Vo'nun - ucu)
```

$V_s$ kaynağı $R_1$ üzerinden eviren uca bağlıdır; $R_f$ çıkıştan eviren uca geri besleme yapar; evirmeyen uç topraklıdır. Hocanın tahtaya kutu içinde yazdığı iki kural: $i_s = i_f$ ve $v_1 = v_2$.

Çözüm adımları:

1. Op-amp ideal kabul edilir: giriş içi açık devredir, $i_1 = 0$. KCL ile normalde $i_s = i_1 + i_f$ yazılırdı; ideal kabulde $i_s = i_f$ olur.
2. $v_2$ doğrudan toprağa bağlıdır, $v_2 = 0$; ikinci kural gereği $v_1 = 0$.
3. $i_s = \dfrac{V_s - 0}{R_1}$.
4. $i_f = \dfrac{0 - V_o}{R_f}$.
5. Eşitlenir: $\dfrac{V_s}{R_1} = -\dfrac{V_o}{R_f}$.
6. Kazanç çıkış bölü giriş olarak düzenlenir:

$$A = \frac{V_o}{V_s} = -\frac{R_f}{R_1}$$

Sayısal değerler olsaydı, $V_s$'nin $R_f/R_1$ katı çıkışta görülecekti. Eksi işaret yönün değiştiğini gösterir; bunun nedeni girişin eviren uca bağlı olması ve eviren ucun evirmeyen uçtan (0 V) daha yüksek gerilimde olmasıdır.

> **Hocanın vurgusu:** Bu formüller kesinlikle ezberlenmemeli. Diyotta olduğu gibi farklı yapılar karşınıza çıkabilir; önemli olan formülün çıkarılış mantığını, yani girişteki $i_1$, $i_2$ akımlarının sıfır olduğunu ve uç gerilimlerinin eşit olduğunu kullanabilmektir.

## 9. Diğer kazanç türleri

Yukarıda bulunan çıkış gerilimi bölü giriş gerilimi oranı gerilim kazancıdır ve op-amp'ta genelde buna bakılır. Başka kazançlar da tanımlanabilir:

- Akım kazancı: çıkış akımının giriş akımına oranı.
- Geçiş direnci (transresistance) kazancı: çıkış geriliminin giriş akımına oranı.
- Geçiş iletkenliği (transconductance) kazancı: çıkış akımının giriş gerilimine oranı.

## 10. İdeal olmayan op-amp ile kapalı çevrim kazancı

Aynı eviren yapı, $R_i$ ve $R_o$ hesaba katılarak çözülebilir ("Example 03: Closed Loop Gain with Real Op-Amp", ekrandan, 00:40:00). Devrede op-amp'ın yerine eşdeğer devresi konmuştur: girişler arasında $R_i$, çıkışta $R_o$ ve $A v_d$ kaynağı; $i_1$ eviren uca giren, $i_2$ evirmeyen uca giren akım, $i$ çıkış ucundan op-amp'ın içine doğru işaretlenmiş akımdır.

Slayttaki denklemler (hocanın numaralandırmasıyla):

1. $i_s = i_1 + i_f$ — düğümde giren akımlar çıkanlara eşittir; içeride $R_i$ olduğu için $i_1$ sıfırlanmaz.
2. $i = i_f$ — çıkış düğümünde (yük yok), geri besleme akımı op-amp'ın çıkışına girer.
3. $-i_1 = i_2$ — $R_i$ üzerinden geçen akım aynıdır, yönler ters işaretlenmiştir.
4. $v_d = v_2 - v_1 = R_i(-i_1) = R_i(i_2)$.
5. $V_o = A v_d - R_o(-i)$.
6. $V_s = R_1(i_s) - v_d$ — $v_2 = 0$ olduğundan $v_1 = -v_d$.
7. $V_s = R_1(i_s) + R_f(i_f) + V_o$.

Hoca 5. denklemi kendi polaritesiyle $A v_d + R_o i = V_o$ diye de yazar ve slayttakinin $i$'nin yönünü ters aldığı için farklı göründüğünü, ama aynı sonuca çıktığını söyler. Altı denklem iç içe konup $V_o/V_s$ biçiminde düzenlenince slayttaki sonuç elde edilir:

$$\frac{V_o}{V_s} = \left(-\frac{R_f}{R_1}\right)\frac{Ab}{1+Ab}, \qquad b = \frac{R_1}{R_1 + R_f}$$

> **Ek bilgi (derste anlatılmadı):** Bu kapalı formül, $R_i \to \infty$ ve $R_o \to 0$ alınıp yalnız $A$ sonlu bırakıldığında tam olarak elde edilir (ajan tarafından python ile sayısal olarak kontrol edildi). $A \to \infty$ için $Ab/(1+Ab) \to 1$ olur ve ideal sonuç $-R_f/R_1$'e dönülür. Örneğin $R_f/R_1 = 4$ ve $A = 10^5$ ile kazanç yaklaşık $-3{,}9998$ çıkar.

Hoca bu çıkarımın sayısal değerlerle yapılabileceğini, ama kaçak akımlar $R_i$ çok büyük olduğu için çok küçük kaldığından genelde ideal kabulle çalışıldığını söyler. İdeal ve ideal olmayan çözüm karşılaştırılsa kazanç birinde 4, ötekinde 3,95 gibi çıkabilir. Fark küçüktür, ama girişte 100 V verilirse birinde 400 V, ötekinde 395 V elde edilir; bu 5 V'luk fark hassas sistemlerde önemli olabilir ve o durumda modelleme ideal olmayan denklemlerle yapılmalıdır.

> **Hocanın vurgusu:** Sorular aksi belirtilmedikçe ideal op-amp ile çözülür, ama ideal olmayan durumdaki altı denklemin nereden geldiği bilinmelidir. İdeal op-amp formülleri de aynı bağıntılardan, yalnız bazı kabuller kullanılarak çıkarılır.

## 11. Op-amp devre yapıları

Aradan sonra op-amp'ın kullanıldığı devre yapılarına geçilir. Açık çevrimli karşılaştırıcı daha önce anlatılmıştı; burada hangi girişin gerilimi büyükse o uca ait beslemenin çıkışta görüldüğü hatırlatılır. Kapalı çevrimdeki kullanımlar aşağıdadır.

### 11.1 Eviren yükselteç

Giriş eviren uçtan verilir ve geri besleme direnci eviren uca bağlıdır. Çıkarım aynıdır: $i_1 = i_2 = 0$, $v_1 = v_2 = 0$; $\dfrac{V_s - 0}{R_1} = \dfrac{0 - V_o}{R_f}$.

"Example 04: Inverting Amplifier" slaytında (ekrandan, 01:05:00) $R_1 = 1$ kΩ, $R_f = 10$ kΩ, $V+ = 15$ V, $V- = -10$ V'tur. Kazanç:

$$A = -\frac{10\text{ k}\Omega}{1\text{ k}\Omega} = -10$$

$V_s$'ye verilen değerin $-10$ katı çıkışta görülür; ta ki besleme sınırları aşılana kadar. Sayısal sonuçlar "Örnek Sorular" bölümündedir. Grafik çizilirse yatay eksen giriş, dikey eksen çıkış gerilimidir ve çıkış $-10$ V ile $+15$ V arasında sabitlenir.

### 11.2 Evirmeyen yükselteç

Giriş evirmeyen uçtan verilir, geri besleme yine eviren uca bağlıdır. Çıkarım:

1. $i_1 = i_2 = 0$ olduğundan $i_s = i_f$.
2. Evirmeyen uçta $V_s$ var; ikinci kural gereği eviren uçta da $V_s$ vardır. $R_1$'in öbür ucu topraktadır.
3. $i_s = \dfrac{0 - V_s}{R_1}$, $i_f = \dfrac{V_s - V_o}{R_f}$.
4. Eşitlik düzenlenir: $-\dfrac{R_f}{R_1} = \dfrac{V_s - V_o}{V_s} = 1 - \dfrac{V_o}{V_s}$ (ara adım eklendi).

$$A = \frac{V_o}{V_s} = 1 + \frac{R_f}{R_1}$$

Aynı 1 kΩ ve 10 kΩ değerleriyle $A = 10/1 + 1 = 11$ olur (ekrandan, 01:10:00: "$A_V = +11$"). Besleme yine $+15$ V ve $-10$ V'tur; sayısal sonuçlar "Örnek Sorular" bölümündedir.

### 11.3 Gerilim izleyici

Bu devrede direnç yoktur; çıkış doğrudan eviren uca bağlıdır ve giriş evirmeyen uçtan verilir. Evirmeyen uçta $V_s$ varsa eviren uçta da $V_s$ vardır ve eviren uç çıkışa bağlı olduğundan KVL ile:

$$V_s = V_o, \qquad A = 1$$

Bu sonuç ideal op-amp içindir. Hoca bu devrenin genelde filtre devrelerinde, gürültüden arındırma amacıyla kullanıldığını söyler.

> **Ek bilgi (derste anlatılmadı):** Gerilim izleyicinin asıl kullanım nedeni genellikle tampon (buffer) olmasıdır: giriş direnci çok yüksek, çıkış direnci çok düşük olduğundan kaynağı yüklemeden sinyali yüke aktarır. Bu yüzden büyük olasılıkla filtre katları arasında da bu amaçla kullanılır.

### 11.4 Toplayıcı devre

Hoca, toplayıcıda gerilimlerin doğrudan toplanmadığını, gerilimlerin kazanç katsayılarıyla katkılarının toplandığını vurgular. Evirmeyen uç topraklıdır, dolayısıyla eviren uç da 0 V'tadır ve op-amp'a akım girmez. Girişlerden gelen akımlara $i_A$, $i_B$, $i_C$, geri besleme akımına $i_f$ denirse:

$$i_A + i_B + i_C = i_f \quad\Rightarrow\quad \frac{V_A}{R_A} + \frac{V_B}{R_B} + \frac{V_C}{R_C} = \frac{0 - V_o}{R_f}$$

Sayısal örnek "Örnek Sorular" bölümündedir. Hoca, girişlerin doğrudan toplanmadığını ama akımların toplamı üzerinden dolaylı yoldan bir toplama yapıldığını söyler. Bu örnekte toplayıcı eviren uçta kurulduğu için çıkış eksi işaretlidir; toplayıcı evirmeyen uç tarafında da kurulabilir.

### 11.5 Fark alıcı (çıkarıcı) devre

Fark alıcıda bir giriş eviren uçtan, bir giriş evirmeyen uçtan verilir. "Example 08" slaytındaki devre (ekrandan, 01:15:00):

| Eleman | Bağlantı | Değer |
|---|---|---|
| $V_A$ | $R_A$ üzerinden eviren uca | 2 V |
| $R_A$ | $V_A$ ile eviren uç arasında | 6 kΩ |
| $R_f$ | Çıkış ile eviren uç arasında | 30 kΩ |
| $V_B$ | $R_B$ üzerinden evirmeyen uca | 3 V |
| $R_B$ | $V_B$ ile evirmeyen uç arasında | 8 kΩ |
| $R_C$ | Evirmeyen uç ile toprak arasında | 4 kΩ |

Slayttaki genel formül:

$$V_o = \frac{R_f}{R_A}\,\frac{1 + R_A/R_f}{1 + R_B/R_C}\,V_B - \frac{R_f}{R_A}\,V_A$$

Hocanın dikkat çektiği nokta: iki giriş ucunun gerilimi eşittir, ama evirmeyen uçtaki gerilim 3 V değil, 4 kΩ üzerindeki gerilimdir. Burada bir gerilim bölücü vardır; op-amp'a akım girmediği için akım $R_B$ ve $R_C$ üzerinden akar. Çözüm sayısal olarak "Örnek Sorular" bölümündedir.

### 11.6 Ardışık (kaskad) bağlantı

Op-amp'lar art arda bağlanabilir. Bu durumda her katın kazancı ayrı bulunur ve çarpılır; ya da kademe kademe her katın çıkış gerilimi hesaplanır. Hocanın örneğinde birinci kat evirmeyen yükselteçtir ($A_1 = 1 + R_{f1}/R_1$), ikinci kat eviren yükselteçtir ($A_2 = -R_{f2}/R_2$); genel kazanç $A_{genel} = A_1 A_2$ olur. Sayısal örnek "Örnek Sorular" bölümündedir.

### 11.7 Özet

Hocanın özet slaytına göre op-amp'ın kullanım alanları: eviren yükselteç ($-R_f/R_1$), evirmeyen yükselteç ($1 + R_f/R_1$), gerilim izleyici, toplayıcı ve çıkarıcı devreler.

> **Hocanın vurgusu:** Eviren yükseltecin $-R_f/R_1$ formülü de ezberlenmemeli, ama nasıl çıktığı kesinlikle bilinmelidir. Op-amp'ın iki tarafına da geri besleme yapılabilir; akımların nasıl eşitlendiği kendi başınıza çözerek çalışılmalıdır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:30:51; besleme hocanın seçimi): Evirmeyen uçta $V_2 = 5$ V, eviren uçta $V_s$ olan açık çevrim op-amp, besleme $\pm 30$ V. $V_s = 0$, $5$ ve $6$ V için çıkış nedir?

> **Çözüm (derste verildi):** $V_s = 0$: evirmeyen uç (5 V) büyük, $v_o = +30$ V. $V_s = 5$ V: iki uç eşit, $v_o = 0$ V. $V_s = 6$ V: eviren uç büyük, $v_o = -30$ V.

**Soru 2** (ekrandan, 00:35:00): Example 02 devresinde (eviren yapı, $R_1$, $R_f$, evirmeyen uç topraklı) ideal op-amp için kapalı çevrim kazancı $V_o/V_s$ nedir?

> **Çözüm (derste verildi):** $v_1 = v_2 = 0$, $i_s = V_s/R_1$, $i_f = -V_o/R_f$, $i_s = i_f$; $V_o/V_s = -R_f/R_1$.

**Soru 3** (ekrandan, 01:05:00): Example 04 eviren yükselteç: $R_1 = 1$ kΩ, $R_f = 10$ kΩ, $V+ = 15$ V, $V- = -10$ V. Farklı $V_s$ değerleri için çıkış nedir?

> **Çözüm (derste verildi):** $A = -10$. $V_s = 0$ → $V_o = 0$. $V_s = 1$ V → $V_o = -10$ V. $V_s = 1{,}1$ V → $-11$ V olamaz, $V_o = -10$ V'ta sabit kalır. $V_s = -1{,}2$ V → $V_o = +12$ V. $V_s < -1{,}5$ V için çıkış $+15$ V'ta sabit kalır (ara adım eklendi).

> **Ders sonrası not:** Hoca $V_s = 0{,}5$ V için çıkışı "5 volt" dedi; bu devrede kazanç $-10$ olduğundan doğrusu $V_o = -5$ V'tur (python ile kontrol edildi).

**Soru 4** (ekrandan, 01:10:00): Example 05 evirmeyen yükselteç: $R_1 = 1$ kΩ, $R_f = 10$ kΩ, $V+ = 15$ V, $V- = -10$ V. $V_s = 0$; $0{,}5$; $1{,}6$; $-0{,}9$; $-1{,}01$ V için çıkış nedir?

> **Çözüm (derste verildi):** $A_V = +11$.
>
> - $V_s = 0$ V: $V_o = 11(0) = 0$ V.
> - $V_s = 0{,}5$ V: $V_o = 11(0{,}5) = +5{,}5$ V.
> - $V_s = 1{,}6$ V: $11(1{,}6) = 17{,}6$ V $> V^+$, dolayısıyla $V_o = +15$ V.
> - $V_s = -0{,}9$ V: $V_o = 11(-0{,}9) = -9{,}9$ V.
> - $V_s = -1{,}01$ V: $11(-1{,}01) = -11{,}11$ V $< V^-$, dolayısıyla $V_o = -10$ V.

> **Ders sonrası not:** Slaytta son satır "$V_o = 11(-1{,}01) > V^+$, $V_o = +15$ V" diye yazılıydı. Hoca derste bunun yanlış olduğunu belirtip negatif girişte sınırın $-10$ V olduğunu söyledi; doğrusu $V_o = -10$ V'tur (python ile kontrol edildi). Ayrıca altyazıda 1,6 V için geçen "16,1" değeri ses tanıma hatasıdır; hesap $17{,}6$ V'tur.

**Soru 5** (derste sözlü, 01:12:15): Eviren toplayıcıda $R_f = 10$ kΩ; girişler 1 V / 5 kΩ, 3 V / 2 kΩ ve $-2$ V / 4 kΩ. Çıkış gerilimi nedir? <!-- BELİRSİZ: bu devrenin karesi yok; gerilim/direnç eşleşmesi altyazıdaki "1-0 bölü 5", "üç bölü iki", "eksi 2 bölü 4K" ifadelerinden çıkarıldı. -->

> **Çözüm (derste verildi):** $-\dfrac{V_o}{10\text{k}} = \dfrac{1}{5\text{k}} + \dfrac{3}{2\text{k}} + \dfrac{-2}{4\text{k}} = (0{,}2 + 1{,}5 - 0{,}5)\text{ mA} = 1{,}2$ mA, dolayısıyla $V_o = -12$ V (python ile kontrol edildi).

**Soru 6** (ekrandan, 01:15:00): Example 08 fark alıcı: $V_A = 2$ V, $R_A = 6$ kΩ, $R_f = 30$ kΩ, $V_B = 3$ V, $R_B = 8$ kΩ, $R_C = 4$ kΩ. $V_o$ nedir?

> **Çözüm (derste verildi):** Evirmeyen uç: $v_2 = 3 \cdot \dfrac{4}{8+4} = 1$ V (4 kΩ'da 1 V, 8 kΩ'da 2 V). Kural 2: $v_1 = 1$ V. KCL: $\dfrac{2 - 1}{6\text{k}} = \dfrac{1 - V_o}{30\text{k}}$, buradan $1 - V_o = 5$, $V_o = -4$ V. Slayttaki formülle: $V_o = \dfrac{30}{6}\cdot\dfrac{1 + 6/30}{1 + 8/4}(3) - \dfrac{30}{6}(2) = 6 - 10 = -4$ V (python ile kontrol edildi).

**Soru 7** (derste sözlü, 01:15:13): İki katlı kaskad devrede birinci kat evirmeyen ($R_1 = 5$, $R_{f1} = 15$), ikinci kat eviren ($R_2 = 2$ kΩ, $R_{f2} = 8$ kΩ). Giriş 2 V ise çıkış ve genel kazanç nedir? <!-- BELİRSİZ: bu devrenin karesi yok; direnç değerleri altyazıdaki denklemlerden çıkarıldı, birinci kattaki birimler (kΩ) altyazıda söylenmedi. -->

> **Çözüm (derste verildi):** Birinci kat: eviren uç da 2 V; $\dfrac{0 - 2}{5} = \dfrac{2 - V_{o1}}{15}$, $-6 = 2 - V_{o1}$, $V_{o1} = 8$ V ($A_1 = 1 + 15/5 = 4$). İkinci kat: $\dfrac{8 - 0}{2\text{k}} = \dfrac{0 - V_o}{8\text{k}}$, $V_o = -32$ V ($A_2 = -4$). Genel kazanç $A_{genel} = -32/2 = A_1 A_2 = -16$ (python ile kontrol edildi).

## Dersin Toparlaması

Bu derste op-amp'ın tanımı, kullanım alanları, uçları ve iç eşdeğer devresi ele alındı. Eşdeğer devredeki $R_i$, $R_o$ ve $A v_d$ kaynağı üzerinden ideal op-amp kabulüne ($R_i = \infty$, $R_o = 0$) ve bundan çıkan iki temel kurala ($i_1 = i_2 = 0$, $v_1 = v_2$) ulaşıldı. Çıkışın besleme gerilimleriyle sınırlı olduğu, açık çevrimde op-amp'ın gerilim karşılaştırıcı olarak çalıştığı, kapalı çevrimde ise dirençlerle ayarlanabilir kazanç elde edildiği gösterildi. Eviren yükseltecin kazancı hem ideal kabulle ($-R_f/R_1$) hem de gerçek op-amp modeliyle ($(-R_f/R_1)\,Ab/(1+Ab)$) çıkarıldı.

İkinci bölümde eviren ve evirmeyen yükselteç, gerilim izleyici, toplayıcı, fark alıcı ve kaskad yapılar sayısal örneklerle, doyum sınırları da gözetilerek çözüldü. Hocanın ana mesajı formül ezberlemek yerine her yeni yapıda iki kuralla KCL yazarak kazancı çıkarabilmektir. Sonraki haftalarda FET ve MOSFET konularına geçileceği belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
