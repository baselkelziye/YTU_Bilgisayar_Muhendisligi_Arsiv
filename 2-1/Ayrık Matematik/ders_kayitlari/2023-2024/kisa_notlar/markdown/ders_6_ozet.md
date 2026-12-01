# Ders 6 Çalışma Özeti

## Genel Konular

- Karar ağaçları (decision trees) (ekrandan, 00:05:00)
  - Karar ağacı, bir olayın sonuçlandırılmasında her düğümdeki sorunun cevabına göre dallanan bir ağaçtır; ikili arama (binary search) ve hileli paranın bulunması örnek verilebilir.
  - Temelde iç içe geçmiş `if / else if` şartlarının ağaç şeklinde gösterimidir. Bir kurallar kümesinden yola çıkarak karara varılır (tümevarımsal çıkarım, inductive inference).
  - Veri madenciliği ve makine öğrenmesinde sınıflandırma için kullanılır: bir gözlemin hangi sınıfa ait olduğu tahmin edilir.
- Beş para bulmacası (five-coins puzzle) (ekrandan, 00:10:00)
  - Görünüşü aynı 5 paradan biri sahtedir; sahte para diğerlerinden daha ağır ya da daha hafif olabilir. Karar ağacıyla hangi paranın sahte olduğu ve hafif mi ağır mı olduğu bulunur.
  - Her gözlem $\langle f_1, f_2, \dots, f_n \rangle \to \text{output}$ biçiminde bir özellik vektörü ve bir çıktı olarak düşünülür. Özelliklerden yalnız bazıları sonucu etkiler (ayırt edici, distinctive özellikler); bu örnekte ayırt edici özellik ağırlıktır.
  - Eşit kollu terazide paralar ikişer kıyaslanır; ağaç bütün durumları kapsadığında sahte para kesin bulunur. Ağaç derinleştikçe `if/else` kollarının sayısı artar.
- Play Tennis veri kümesi (ekrandan, 00:15:00)
  - 14 günlük gözlem: Outlook (sunny, overcast, rain), Temperature (hot, mild, cool), Humidity (high, normal), Wind (weak, strong) ve sınıf PlayTennis (yes/no). 9 yes, 5 no vardır.
  - Tek bir özellikle karar vermek çoğu zaman yetmez: Outlook = overcast olan her gün yes'tir, ama her yes günü overcast değildir.
- Entropi ve bilgi kazancı (information gain) (ekrandan, 00:20:00 ve 00:25:00)
  - İki sınıf için $\text{Entropy}(S) = -p_{\oplus}\log_2 p_{\oplus} - p_{\ominus}\log_2 p_{\ominus}$.
  - Bütün örnekler aynı sınıfta ise $E(S)=0$ (homojen); örnekler sınıflara eşit dağılmışsa $E(S)=1$ (heterojen).
  - $\text{Entropy}([9+,5-]) = 0.940$, $\text{Entropy}([7+,7-]) = 1$.
  - $\text{Gain}(S,A) = \text{Entropy}(S) - \sum_v \frac{|S_v|}{|S|}\,\text{Entropy}(S_v)$. Kazancı en büyük özellik ağacın köküne konur.
  - $\text{Gain}(S,\text{wind}) = 0.940 - \frac{8}{14}(0.811) - \frac{6}{14}(1.0) = 0.048$.
- Elde edilen karar ağacı (ekrandan, 00:30:00)
  - Kök: outlook. sunny (1,2,8,9,11) $[+2,-3]$ $\to$ humidity; overcast (3,7,12,13) $[+4,-0]$ $\to$ YES; rainy (4,5,6,10,14) $[+3,-2]$ $\to$ wind.
  - humidity: high (1,2,8) $[+0,-3]$ $\to$ NO; normal (9,11) $[+2,-0]$ $\to$ YES.
  - wind: strong (6,14) $[+0,-2]$ $\to$ NO; weak (4,5,10) $[+3,-0]$ $\to$ YES.
- Başarı ölçütü: doğruluk (accuracy)
  - Veri eğitim ve test olarak ayrılır (örneğin 1000 veriden %80 holdout: 800 eğitim, 200 test).
  - Gerçek (actual) ve tahmin (predicted) değerleri karışıklık matrisine yerleştirilir: true positive, true negative, false positive, false negative.
  - $\text{Accuracy} = \dfrac{TP + TN}{TP + TN + FP + FN}$.
- Ağaçlarda benzerlik: izomorfizm (ekrandan, 00:35:00)
  - $T_1$ ve $T_2$ ağaçlarının izomorfik olması için $f: T_1 \to T_2$ birebir ve örten bir fonksiyon bulunmalı ve komşuluk korunmalıdır.
  - Köklü ağaçlarda ek olarak kök köke eşlenmelidir. İkili ağaçlarda ayrıca sol/sağ çocuk konumları da eşlenmelidir.
  - Hiyerarşi: graf izomorfizmi $\supset$ ağaç izomorfizmi $\supset$ köklü ağaç izomorfizmi $\supset$ ikili ağaç izomorfizmi.
- Non-izomorfizm ve sayma teoremi (ekrandan, 00:40:00)
  - İzomorfizmi göstermek zor, non-izomorfizmi göstermek (karşı örnek) kolaydır. Sırayla düğüm sayısı, kenar sayısı, derece dizisi, kökten köke eşleme ve (ikili ağaçta) çocuk konumları kontrol edilir; ilk sağlanmayan şartta iş biter.
  - $n$ düğümlü, birbiriyle izomorfik olmayan ikili ağaç sayısı $\dfrac{1}{n+1}\dbinom{2n}{n}$'dir. $n=3$ için $\binom{6}{3}/4 = 5$.
- Sonlu durum makineleri (finite state machines, SDM/FSM) (ekrandan, 00:45:00 ve 01:00:00)
  - Sonlu sayıda duruma sahip, verilen girişi bir durumdan diğerine ileten ve çıkış üretebilen bir ağdır; durumlar graf düğümleri, geçişler yönlü kenarlardır.
  - RAM modelinden farkı: girdiler bellekte saklanmaz, "bellek" yerine durumlar kullanılır. Turnike, kahve/otomat makinesi gibi sistemler örnektir.
  - Belleksiz modeller: DFA, NFA (düzenli/regular dilleri tanır). Bellekli modeller: pushdown otomat (yığın), Turing makinesi. Güç sırası DFA $\subseteq$ NFA $\subseteq$ PDA $\subseteq$ Turing makinesi.
  - Kullanım alanları: konuşma tanıma, dil modelleme, derleyicilerde sözcüksel çözümleme, simülasyon ve animasyon.
- Sonlu durum makinesi altılısı (ekrandan, 01:25:00)
  - $M = (I, O, S, f, g, \sigma)$: $I$ giriş sembolleri, $O$ çıkış sembolleri, $S$ sonlu durumlar kümesi, $f: S \times I \to S$ gelecek durum fonksiyonu, $g: S \times I \to O$ çıkış fonksiyonu, $\sigma$ başlangıç durumu.
- Örnek makineler (ekrandan, 01:05:00, 01:10:00, 01:20:00)
  - $I=\{a,b\}$, $O=\{0,1\}$, $S=\{\sigma_0,\sigma_1\}$ olan tablo ve geçiş diyagramı.
  - Üç durumlu bir makinenin bir bitlik sağa öteleme (gecikme) yaptığının bulunması.
  - Arka arkaya üç 1 geldiğinde 1 çıkışı veren makinenin tasarımı.
- Deterministik ve deterministik olmayan makineler
  - Her durum ve her giriş sembolü için gidilecek durum ve çıkış tanımlıysa makine deterministiktir. Bir durumda bir girişin tanımsız olması ya da birden fazla geçişe gitmesi deterministik olmayan durumdur.
  - $a^k b^m c^{k+m}$ gibi sayma gerektiren diller belleksiz makinelerle tanınamaz; bunlar için bellekli modeller (Turing makinesi gibi) gerekir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Karar ağacında en tepeye sonucu en fazla etkileyen özellik konur
  - Bir öğrenci "en az dallanan özellik" önerdi; hoca bunun ters yaklaşım olduğunu, en saf ayrımı sağlayan, yani bilgi kazancı en yüksek özelliğin kök olacağını söyledi.
- Karar ağacının dengeli olması gerekmez
  - Önemli olan iki şey vardır: doğruluk (accuracy) yüksek olmalı ve ağaç olabildiğince basit (az karmaşık) olmalıdır.
- Non-izomorfizmi göstermek izomorfizmi göstermekten kolaydır
  - Şartlar sırayla denenir; ilk şartta takılınca "non-izomorfiktir" denip iş biter.
- Köklü ve ikili ağaçta ek şartlar vardır
  - Köksüz ağaçta izomorfik olan iki ağaç, köklü ağaç olarak izomorfik olmayabilir; köklü olarak izomorfik olan iki ağaç ikili ağaç olarak izomorfik olmayabilir, çünkü ikili ağaçta sol ve sağ çocuğun anlamı vardır.
- Bu ders adına bilinmesi gerekenler
  - Durum, girdi, çıktı, durum geçişi ve başlangıç durumu kavramları; tablo verildiğinde diyagramı, diyagram verildiğinde tabloyu çizebilmek.
- Belleksiz makinede bellek yerine durumlar kullanılır
  - Üç 1'i saymak için sayaç değişkeni yoktur; kaç tane ardışık 1 görüldüğü durumların kendisinde tutulur.

## Kısa Tekrar Notları

- Karar ağacı = iç içe `if/else` kurallarının ağaç gösterimi; yapraklar karardır.
- $E(S) = -\sum_i p_i \log_2 p_i$; homojen veri $0$, iki sınıfa eşit dağılım $1$.
- $\text{Gain}(S,A) = E(S) - \sum_v \frac{|S_v|}{|S|}E(S_v)$; en yüksek kazanç köke.
- Play Tennis: $E(S)=0.940$, $\text{Gain}(S,\text{wind})=0.048$; kök outlook olur.
- Accuracy $= (TP+TN)/\text{toplam}$.
- İzomorfizm: birebir + örten eşleme ve komşuluk korunur; köklüde kök köke, ikilide sol/sağ konumları da korunur.
- Non-izomorfizm için sıra: düğüm sayısı, kenar sayısı, derece dizisi, kök, çocuk konumları.
- $n$ düğümlü non-izomorfik ikili ağaç sayısı $\binom{2n}{n}/(n+1)$; $n=3 \Rightarrow 5$.
- SDM: $M=(I,O,S,f,g,\sigma)$; $f$ sonraki durum, $g$ çıkış.
- DFA/NFA belleksiz, PDA ve Turing makinesi bellekli.
- Deterministik: her (durum, giriş) çifti için tek ve tanımlı geçiş.

## Detaylı Açıklamalar

Karar ağaçları ağaçların en yaygın uygulamalarından biridir. Bir karar ağacının her iç düğümü bir soruyu (bir özelliğin değerini), her dal bu sorunun bir cevabını, her yaprak da bir kararı gösterir. Kodla yazıldığında iç içe `if / else if` yapısına karşılık gelir. Ağaç derinleştikçe yazılacak şart sayısı artar; bu yüzden aynı sonuca daha az kuralla götüren, daha sığ bir ağaç tercih edilir. Beş para bulmacasında görünüşü aynı beş paradan biri sahtedir ve diğerlerinden ağır ya da hafiftir. Paralar terazide ikişer kıyaslanır: örneğin 1. ve 2. para kıyaslanır; 1. para ağır basarsa sahte para bu ikisinden biridir ve 1. para normal olduğu bilinen 5. parayla kıyaslanır. Bütün olası sonuçlar ağaçta gösterildiğinde sahte para kesin olarak bulunur.

Makine öğrenmesindeki klasik Play Tennis örneğinde 14 günün hava durumu (Outlook, Temperature, Humidity, Wind) ve o gün tenis oynanıp oynanmadığı (PlayTennis) verilmiştir (ekrandan, 00:15:00). Amaç, yeni bir günün hava durumuna bakarak tenis oynanıp oynanmayacağını tahmin eden bir ağaç kurmaktır. Hangi özelliğin köke konacağına entropi ile karar verilir. Veri kümesinde 9 yes, 5 no olduğundan

$$E(S) = -\tfrac{9}{14}\log_2\tfrac{9}{14} - \tfrac{5}{14}\log_2\tfrac{5}{14} = 0.940.$$

Wind özelliği için weak olan 8 günde $[6+,2-]$, strong olan 6 günde $[3+,3-]$ dağılımı vardır; entropileri $0.811$ ve $1.0$'dır. Buradan (ekrandan, 00:25:00)

$$\text{Gain}(S,\text{wind}) = 0.940 - \tfrac{8}{14}\left[-\tfrac{6}{8}\log_2\tfrac{6}{8} - \tfrac{2}{8}\log_2\tfrac{2}{8}\right] - \tfrac{6}{14}\left[-\tfrac{3}{6}\log_2\tfrac{3}{6} - \tfrac{3}{6}\log_2\tfrac{3}{6}\right] = 0.048.$$

Aynı hesap humidity, temperature ve outlook için yapıldığında en büyük kazanç outlook'ta çıkar ve outlook köke konur. Overcast dalında bütün örnekler yes olduğundan doğrudan YES yaprağına gidilir. Sunny dalı ($[+2,-3]$, entropi yaklaşık $0.97$) için kazanç yeniden hesaplanır ve humidity seçilir; rainy dalında ise wind seçilir. Sonuçta derinliği iki olan, az kurallı bir ağaç elde edilir (ekrandan, 00:30:00).

Ağacın ne kadar iyi olduğu test verisiyle ölçülür. Veri eğitim ve test kümelerine ayrılır; test kümesindeki her örneğin gerçek sınıfı ile ağacın tahmini karşılaştırılarak karışıklık matrisi doldurulur. Doğruluk, köşegendeki doğru tahminlerin (TP ve TN) toplam örnek sayısına oranıdır. Precision ve recall gibi diğer ölçütler bu dersin kapsamı dışında bırakıldı.

Ağaçlarda izomorfizm, graflardaki izomorfizmin özel hâlidir. İki ağaç arasında birebir ve örten bir düğüm eşlemesi bulunmalı, yani bir ağaçtaki her düğüm diğerindeki tam bir düğümle eşleşmeli ve boşta düğüm kalmamalıdır. Köklü ağaçlarda kökün köke eşlenmesi, ikili ağaçlarda ayrıca sol çocuğun sol çocuğa, sağ çocuğun sağ çocuğa eşlenmesi gerekir. İzomorfizmi doğrudan göstermek zordur; non-izomorfizm için bir şartın bozulduğunu göstermek yeterlidir. Örneğin derece dizileri (1,1,1,3) olan iki ağaç ile (1,1,2,2) olan iki ağaç köksüz olarak kendi aralarında izomorfiktir, ama en tepedeki düğüm kök kabul edildiğinde kökün çocuk sayısı farklı olduğu için non-izomorfik olurlar (ekrandan, 00:40:00). $n$ düğümlü non-izomorfik ikili ağaç sayısı $\binom{2n}{n}/(n+1)$'dir; $n=3$ için $\frac{1}{4}\cdot\frac{6\cdot5\cdot4}{3\cdot2\cdot1} = 5$ farklı ikili ağaç vardır.

Sonlu durum makineleri, belleği olmayan ya da çok kısıtlı olan hesaplama modelleridir. İki sayıyı toplayan sıradan bir programda girilen değerler RAM'de saklanır (RAM modeli). Turnike ya da madeni paralı otomat gibi cihazlarda ise girdi saklanmaz; makine yalnızca hangi durumda olduğunu bilir. Turnike kart okutulana kadar kapalı durumdadır; kart okutulunca açık duruma geçer, kişi geçince yeniden kapalı duruma döner. Bir sonlu durum makinesi $M=(I,O,S,f,g,\sigma)$ altılısıyla tanımlanır (ekrandan, 01:25:00). Graf gösteriminde durumlar düğümler, geçişler yönlü kenarlardır ve kenarlar "giriş/çıkış" (ya da "giriş,çıkış") biçiminde etiketlenir. Kabul durumu çift çemberle gösterilir.

Derste çözülen ilk örnekte $I=\{a,b\}$, $O=\{0,1\}$, $S=\{\sigma_0,\sigma_1\}$ ve $f$, $g$ tablosu verilmiştir: $f(\sigma_0,a)=\sigma_0$, $f(\sigma_0,b)=\sigma_1$, $f(\sigma_1,a)=\sigma_1$, $f(\sigma_1,b)=\sigma_1$; $g(\sigma_0,a)=0$, $g(\sigma_0,b)=1$, $g(\sigma_1,a)=1$, $g(\sigma_1,b)=0$ (ekrandan, 01:05:00). Tablodaki her hücre dolu olduğu için makine deterministiktir. İkinci örnekte üç durumlu bir makinenin ne yaptığı sorulur; makine her adımda bir önceki girişi çıkışa verir, yani bir bitlik sağa öteleme yapar: $010$ girişi $001$ çıkışını üretir (ekrandan, 01:10:00). Üçüncü örnekte arka arkaya üç 1 geldiğinde 1 çıkışı veren makine tasarlanır: $S_0$ (hiç 1 yok), $S_1$ (bir 1 görüldü), $S_2$ (iki ya da daha fazla ardışık 1 görüldü); herhangi bir durumda 0 gelirse $S_0$'a dönülür ve çıkış 0 olur; $S_2$'de 1 gelirse $S_2$'de kalınır ve çıkış 1 olur (ekrandan, 01:20:00).

Deterministik makinede her durum ve her giriş için tek bir geçiş tanımlıdır. Bir durumda bazı girişler tanımsızsa ya da aynı giriş birden fazla duruma götürüyorsa makine deterministik değildir; bu kötü bir şey değildir ve NFA, DFA'nın tanıdığı her dili tanır. $a^k b^m c^{k+m}$ gibi, sembol saymayı gerektiren diller ise belleksiz makinelerle tanınamaz; bunlar için bellekli modeller gerekir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
