# Ders 9 Genişletilmiş Notu: Diyot Uygulamaları: Doğrultucular, Kırpıcılar, Kenetleyiciler ve Zener Diyot

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. İdeal ve ideal olmayan diyot: seri devre
- 2. Paralel diyot yapıları
- 3. Doğrultma devreleri
- 4. Kırpıcı (clipper) devreler
- 5. Kenetleyici (clamper) devreler
- 6. Zener diyot
- 7. Gerilim çoğaltıcılar ve pratik uygulamalar
- Örnek Sorular

## 1. İdeal ve ideal olmayan diyot: seri devre

Ders, önceki derste anlatılan iki diyot modelinin hatırlatılmasıyla başladı. Diyotun anot ve katot olmak üzere iki ucu vardır. Anoda pozitif, katoda negatif uç bağlandığında diyot **doğru polarmadadır** (forward bias).

**İdeal diyot** doğru polarmada sıfırın hemen üstündeki bir gerilimde, örneğin 0,1 V'ta bile iletime geçer ve üzerinde gerilim düşümü olmaz. Bu durumda devre akımı yalnız giriş geriliminin eşdeğer devre direncine bölümüyle bulunur: $I = E/R_{eş}$. Eşdeğer direnç seri ya da paralel bağlantılardan oluşabilir; bu sonucu değiştirmez.

**İdeal olmayan (gerçek) diyotta** malzemeye göre bir eşik gerilimi vardır. Bunun nedeni, geçen hafta incelenen p-n ekleminin potansiyel engelidir: diyot doğru polarmada bile bu engel aşılmadan iletmez. Slayttaki sabitler silisyum için $V_D = 0{,}7$ V, germanyum için $V_D = 0{,}3$ V'tur (ekrandan, 00:05:00). Hoca galyum arsenit için 1,2 V değerini de söyledi.

### 1.1 Gerçek diyotun modeli

Pratikte kullanılan diyotlarda diyotun yerine, akım yönüne **ters** bağlanmış bir gerilim kaynağı varmış gibi düşünülür. Böylece ana kol akımını belirleyen gerilim $E - 0{,}7$ olur, çünkü 0,7 V diyotun üzerinde "sönümlenir". Germanyumda bu $E - 0{,}3$, galyum arsenitte $E - 1{,}2$ olur. Seri devre için slayttaki çözüm adımları (ekrandan, 00:05:00):

Devre: $E$ kaynağının + ucundan Si diyotun anoduna, katottan $R$ direncine, $R$'nin alt ucundan toprağa ve kaynağın − ucuna giden tek bir göz. Çıkış $V_R$, $R$ üzerindedir.

- $V_D = 0{,}7$ V (eğer $E < 0{,}7$ V ise diyot iletmez ve $V_D = E$ olur)
- $V_R = E - V_D$
- $I_D = I_R = I_T = V_R / R$

Başka bir kaynak ya da gerilim düşüren eleman yoksa $V_R = E - 0{,}7$ ifadesi doğrudan Kirchhoff'un gerilim yasasından (KVL) çıkar.

> **Hocanın vurgusu:** Soruda diyotun ideal olduğu söylenmiyorsa bu 0,7 V'luk modeli mutlaka hesaba katmak gerekir.

### 1.2 Ters polarma

Diyotun anoduna negatif, katoduna pozitif uç gelirse diyot **ters polarmadadır** (reverse bias) ve açık devre gibi davranır. Akım akmadığı için direnç üzerinde gerilim oluşmaz. KVL'ye göre kaynağın gerilimi bir yerde tüketilmelidir. Tüketecek akım yolu olmadığından gerilimin tamamı açık devrenin, yani diyotun iki ucu arasında görülür: $V_D = E$, $V_R = 0$.

## 2. Paralel diyot yapıları

Paralel kollardaki gerilim düşümleri eşit olmak zorundadır. Hoca bu nedenle paralel bağlanan diyotların aynı malzemeden, yani hepsi silisyum ya da hepsi germanyum olması gerektiğini vurguladı. Aksi hâlde devrenin "tutarsız" olacağını söyledi.

Slayttaki örnek devre (ekrandan, 00:10:00):

- $E = 10$ V kaynak, seri $R = 0{,}33$ kΩ direnç (akım $I_1$)
- Direncin ucundan toprağa paralel iki Si diyot, $D_1$ ve $D_2$ (akımlar $I_{D1}$, $I_{D2}$)
- Çıkış $V_o$ diyotların uçlarından alınır

Çözüm:

- İki diyot da doğru polarmada iletir: $V_{D1} = V_{D2} = V_o = 0{,}7$ V.
- Direnç gerilimi: $V_R = E - V_D = 10 - 0{,}7 = 9{,}3$ V.
- Ana kol akımı: $I_R = \dfrac{E - V_D}{R} = \dfrac{10\text{ V} - 0{,}7\text{ V}}{0{,}33\text{ k}\Omega} \approx 28$ mA (tam değer 28,18 mA).
- Diyotlar özdeş olduğu için akım eşit bölünür: $I_{D1} = I_{D2} = \dfrac{28\text{ mA}}{2} = 14$ mA.

> **Ders sonrası not:** Hoca, malzemeleri farklı paralel diyotlarda devrenin tutarsız olacağını söyledi. Büyük olasılıkla daha doğru açıklama şudur: eşiği düşük olan diyot (ör. Ge, 0,3 V) önce iletir ve paralel gerilimi kendi eşiğinde tutar. Bu durumda Si diyot hiç iletime geçmez ve akımın tamamı Ge diyottan akar.

## 3. Doğrultma devreleri

Hoca diyotun üç kullanım alanını sıraladı: doğrultucular (rectifier), kırpıcılar (clipper) ve kenetleyiciler (clamper). İngilizce adların bilinmesinin de önemli olduğunu söyledi.

### 3.1 Doğrultmanın amacı

Alternatif gerilimin pozitif ve negatif kısımları vardır. Doğrultmanın amacı, bu iki kısımdan birini ortadan kaldırarak ya da ters çevirerek tek yönlü bir gerilim elde etmektir. DC ile çalışan devre elemanlarına bir sinüs verilirse eleman bu sinyalin ortalamasını "hisseder". Sinüsün ortalaması sıfır olduğu için bu etkisiz bir sıfır DC seviyesi demektir. Doğrultulmuş sinyalin ise sıfırdan farklı, tanımlı bir ortalaması vardır.

### 3.2 Yarım dalga doğrultucu

Devre: $v_i$ kaynağı, seri bir diyot (anot kaynak tarafında) ve çıkışın alındığı yük direnci $R$. Diyot yalnız doğru polarmada iletir. Bu yüzden AC periyodunun yalnız yarısı çıkışa geçer (ekrandan, 00:15:00):

- Pozitif yarım periyotta ($0$ – $T/2$): diyot kısa devre gibidir, $v_o = v_i$ ve tepe değer $V_m$'dir.
- Negatif yarım periyotta ($T/2$ – $T$): diyot açık devredir, akım yoktur, $v_o = 0$ V.

Çıkışın DC değeri $V_{DC} = 0{,}318\,V_m$'dir; burada $V_m$ AC geriliminin tepe değeridir. Hocanın örneğinde $V_m = 10$ V için sinüsün ortalaması 0 V iken yarım dalga doğrultulmuş çıkışın ortalaması $0{,}318 \times 10 = 3{,}18$ V'tur.

Diyot ters bağlanırsa yalnız negatif yarım periyotlar geçer. Çıkışın ortalaması bu kez negatif bir doğru gerilim olur.

> **Ek bilgi (derste anlatılmadı):** $0{,}318 \approx 1/\pi$ ve $0{,}636 \approx 2/\pi$'dir. Bu katsayılar, yarım ve tam dalga doğrultulmuş sinüsün bir periyot üzerindeki ortalamasından gelir: $\frac{1}{T}\int_0^{T/2} V_m \sin(\omega t)\,dt = V_m/\pi$.

### 3.3 Tepe ters gerilim (PIV)

Yarım dalga doğrultucuda negatif yarım periyot geldiğinde diyot kesimdedir ve girişin ters gerilimini taşır. Diyotun dayanabileceği ters gerilimin bir sınırı vardır. Hoca buna tepe ters gerilim dedi ve PIV, PRV kısaltmalarını da verdi. Girişin tepe değeri bu sınırı aşmamalıdır. Aşarsa diyot bozulur (yanar), sonraki periyotlarda düzgün çalışmaz ve anlamlı bir doğrultma yapılamaz.

<!-- BELİRSİZ: Altyazıda bu kavram "Zenel'in pik voltajı" diye geçiyor (00:17:34). Bağlam ve verilen PIV/PRV kısaltmaları tepe ters gerilimi gösteriyor; "Zener" büyük olasılıkla Whisper bozması ya da sürçme. -->

### 3.4 Tam dalga doğrultucu

Tam dalga doğrultucuda negatif yarım periyot atılmaz, ters çevrilerek çıkışa geçirilir. Çıkışta yarım periyotlar arasında boşluk kalmaz. Bu yüzden ortalama yarım dalganın iki katıdır: $V_{DC} = 0{,}636\,V_m$. Böylece daha yüksek bir DC seviye elde edilir.

#### Köprü doğrultucu (bridge rectifier)

Dört diyot köprü biçiminde bağlanır. Giriş köprünün üst ve alt düğümlerine, yük direnci $R$ ortadaki sol ve sağ düğümlere bağlanır. Çıkış $v_o$, $R$'nin uçlarından alınır (ekrandan, 00:20:00). Hoca bunu, devreyi bir board üzerine kurup multimetrenin kırmızı probunu direncin bir ucuna, siyah probunu öbür ucuna tutmaya benzetti.

- Pozitif yarım periyot: akım üst uçtan girer, bir diyottan (ideal diyot kısa devre gibi) geçer, $R$'yi soldan sağa (− uçtan + uca) dolaşır ve karşı köşedeki diyottan dönüş ucuna gider. Diğer iki diyot açık devredir.
- Negatif yarım periyot: bu kez alt uç pozitiftir. Akım öteki diyot çiftinden geçer ama $R$'yi **yine aynı yönde** dolaşır.

Böylece multimetre iki yarım periyotta da aynı işaretli, pozitif gerilim görür. Hoca bunu trafik ışıklarına benzetti: diyotlar akımı her seferinde doğru şeride yönlendirir. Çıkışın zaman ortalaması $0{,}636\,V_m$'dir.

**Soru (hocanın sınıfa sorusu):** Köprüdeki diyotlar Si, Si, Ge, Si olursa devre çalışır mı? **Cevap (hoca):** Çalışmaz. Hocaya göre köprü yapısında dört kolun aynı direnç değerini göstermesi gerekir; diyotların iç yapısı farklı olursa bu denge bozulur.

> **Ders sonrası not:** Büyük olasılıkla devre yine doğrultma yapar. Yalnız iki yarım periyottaki diyot düşümleri farklı olur (Si+Si için 1,4 V, Ge diyotun bulunduğu yolda 1,0 V) ve çıkışın iki yarısının tepeleri biraz farklı çıkar. Pratikte bu yüzden özdeş diyotlar kullanılır.

#### Orta uçlu transformatörlü doğrultucu

İkinci tam dalga yapısında transformatör ve iki diyot kullanılır. Hoca transformatörün girişi yükseltmek için kullanıldığını ve burada 1'e 2 oranlı bir transformatör bulunduğunu söyledi. Sekonderin iki yarısı ayrı kanallar gibi davranır:

- Pozitif yarıda üst sargıdaki diyot iletir, alttaki kesimdedir. Akım $R$'den bir yönde geçer.
- Negatif yarıda alttaki diyot iletir, üstteki kesimdedir. Akım $R$'den yine aynı yönde geçer.

Çıkış köprüdekiyle aynı biçimdedir: $V_{DC} = 0{,}636\,V_m$. Slayta göre burada $V_m$, transformatör sekonderinin orta uca göre tepe gerilimidir (ekrandan, 00:25:00).

### 3.5 Gerçek diyotlarda kayıplar ve özet tablo

Gerçek diyotta akım geçtiği her diyotta 0,7 V (Si) kalır:

- Yarım dalgada akım her periyotta bir diyottan geçer: bir düşüm.
- Köprüde her yarım periyotta iki diyottan geçer: $2 \times 0{,}7 = 1{,}4$ V.
- Orta uçlu transformatörlüde her yarım periyotta bir diyottan geçer: bir düşüm.

Hocaya göre köprü ve transformatörlü devrenin çıkışları biçimce aynıdır. Aralarındaki fark bu kayıp farkıdır. Slayttaki tablo (ekrandan, 00:25:00):

| Doğrultucu | İdeal $V_{DC}$ | Gerçek $V_{DC}$ |
|---|---|---|
| Yarım dalga | $0{,}318\,V_m$ | $0{,}318\,V_m - 0{,}7$ |
| Köprü | $0{,}636\,V_m$ | $0{,}636\,V_m - 2(0{,}7\text{ V})$ |
| Orta uçlu transformatörlü | $0{,}636\,V_m$ | $0{,}636\,V_m - 0{,}7\text{ V}$ |

> **Ders sonrası not:** Hoca 0,7 V'u "iç direnç" diye andı; bu bir direnç değil, diyotun eşik (iletim) gerilimidir. Tablodaki gerçek değerler de yaklaşık kalıplardır. Düşüm tepe değerden çıktığı için büyük olasılıkla daha doğru yazım şudur: yarım dalgada $0{,}318(V_m - 0{,}7)$, köprüde $0{,}636(V_m - 1{,}4)$, transformatörlüde $0{,}636(V_m - 0{,}7)$.

## 4. Kırpıcı (clipper) devreler

Kırpıcılar sinyalin bir kısmını (bir yarım periyodunu ya da belli bir seviyenin ötesini) kırpar. İki türü vardır: beslemesiz (basit) ve DC kaynakla beslenen (biased) kırpıcılar. Ayrıca diyotun kaynağa göre bağlanışına göre **seri** ve **paralel** kırpıcılar ayrılır.

### 4.1 Basit seri kırpıcı

Seri kırpıcıda diyot kaynağa seri bağlanır, çıkış yük direncinden alınır. Basit seri kırpıcı yapı olarak yarım dalga doğrultucuyla aynıdır. Gerçek diyotta giriş 0,7 V'un altındaysa (ör. 0,5 V) diyot iletmez ve çıkış oluşmaz. Bu yüzden ideal olmayan diyotlu sorularda 0,7 V mutlaka ters yönlü kaynak olarak modellenmelidir. Diyot ters bağlanırsa öbür yarım periyot silinir.

### 4.2 Beslemeli seri kırpıcı

Slayttaki ifadeye göre kırpma diyotuna seri bir DC kaynak eklemek, diyotun etkin doğru polarmasını değiştirir (ekrandan, 00:30:00).

Devre: $v_i$ girişi, seri $V = 5$ V kaynak (− ucu girişe, + ucu diyotun anoduna dönük), ideal diyot ve çıkışın alındığı $R$. Giriş tepe değeri 20 V olan sinüstür.

Hoca bu tür devrelerde analize $t = 0$ anından başladı:

- $t = 0$, $v_i = 0$: Hiç giriş olmasa da 5 V kaynak diyotun anoduna pozitif uç verir. Diyot iletimdedir ve $v_o = 5$ V olur.
- Gerçek Si diyotta KVL ile: $5 - V_D = v_o$, yani $v_o = 5 - 0{,}7 = 4{,}3$ V (ekrandaki el yazısı: "KVL, $5\text{ V} - V_D - V_o = 0$").
- $v_i > 0$: Diyot iletimde kalır ve kısa devre gibidir; $v_o = v_i + 5$. Tepede $v_o = 20 + 5 = 25$ V.
- $v_i$ negatife düşerken: $-1$, $-2$, $-3$ V gibi değerlerde 5 V kaynak diyotu hâlâ doğru polarmada tutar.
- $v_i = -5$ V (geçiş gerilimi): $v_o = -5 + 5 = 0$ V. Bunun altında diyot kesime girer, akım akmaz, $v_o = 0$.
- $v_i$ tekrar $-5$ V'un üstüne çıkınca (ör. $-4{,}9$ V) diyot yeniden iletir ve çıkış geri gelir.

Slayttaki çıkış dalga biçimi: $v_o$, 5 V'tan başlar, tepe $v_i + 5\text{ V} = 25$ V'a çıkar, $v_i = -5$ V noktasında $v_o = -5 + 5 = 0$ V olur ve negatif yarının büyük kısmında 0'da kalır (ekrandan, 00:30:00).

Hocaya göre beslemeli kırpıcı sinyalin yalnız bir kısmını kırpmaz, kalan kısmı da DC kaynak kadar gerilim ekseninde taşır.

> **Ders sonrası not:** Hoca gerçek diyotta kesimin $v_i$ yaklaşık $-5{,}7$ ile $-5{,}8$ V'u geçince olacağını söyledi. KVL'ye göre Si diyot $v_i + 5 - 0{,}7 > 0$ iken iletir. Büyük olasılıkla doğrusu, kesimin $v_i < -4{,}3$ V'ta başlamasıdır.

> **Hocanın vurgusu:** Bu çıktıları kesinlikle ezberlemeyin, mantığını anlayın. Diyot ya da kaynak ters çevrilince bütün çıkış dalga biçimi değişir.

### 4.3 Seri kırpıcılar özeti

Slayttaki özet (ideal diyot, giriş $\pm V_m$ sinüs) (ekrandan, 00:35:00):

| Devre | Çıkış |
|---|---|
| Basit seri, diyot negatif yarıda iletir | Yalnız negatif yarım periyot, dip $-V_m$ |
| Basit seri, diyot pozitif yarıda iletir | Yalnız pozitif yarım periyot, tepe $V_m$ |
| Beslemeli, diyot katot girişe dönük, kaynak diyotu iletimde tutar | $t = 0$'da $-V$; çıkış $-V$'tan $-(V_m + V)$'ye iner, pozitif yarıda $v_i > V$ olunca 0 |
| Beslemeli, kaynak diyotu kesimde tutar | Yalnız tepe $V_m - V$ olan küçük pozitif darbeler |
| Beslemeli, kaynak diyotu kesimde tutar (ters yön) | Yalnız dip $-(V_m - V)$ olan küçük negatif darbeler |
| Beslemeli, kaynak diyotu iletimde tutar (ters yön) | $t = 0$'da $V$; tepe $V_m + V$; negatif yarıda $v_i < -V$ olunca 0 |

Hoca listedeki devreleri tek tek inceledi:

- **Kaynak diyotu iletimde tutan, çıkış negatif olan devre:** $t = 0$'da diyot iletimdedir. Çıkışın + ucu kaynağın − tarafına baktığı için $v_o = -V$ okunur. Pozitif giriş, diyotu girişin $V$ değerine ulaşmasına kadar iletimde bırakır, ama çıkış küçülür. Giriş $V$'yi aşınca diyot açık devre olur ve $v_o = 0$ olur. Pozitif yarının sonunda giriş $V$'nin altına inince diyot erkenden yeniden iletir. Negatif yarı boyunca diyot iletimdedir ve çıkış $-(V_m + V)$'ye iner.
- **Negatif kaynaklı, diyot ters yönlü devre:** $t = 0$'da diyot kesimdedir, $v_o = 0$. Giriş $V$'yi geçtiği aralıkta diyot iletir ve çıkış en fazla $V_m - V$ olur. Geri kalan her yerde diyot kesimdedir.
- **Ters yönlü diyotun negatif yarıda iletmesi:** Diyot $t = 0$'da kesimdedir. Ancak negatif yarıda ve girişin büyüklüğü $V$'yi aşınca iletir. Çıkış en fazla $V_m - V$ büyüklüğünde (negatif) olur.
- **Kaynak diyotu iletimde tutan, çıkış pozitif olan devre:** Önceki 5 V örneğiyle aynıdır, $t = 0$'da $v_o = V$.

### 4.4 Paralel kırpıcılar

Paralel kırpıcıda diyot çıkışa paralel bağlanır ve hocaya göre mantık tam tersidir. Seri kırpıcıda çıkış diyot iletimdeyken dirençte oluşuyordu. Paralel kırpıcıda ise çıkış **diyotun uçlarından** alınır:

- Diyot iletimdeyken çıkış diyot gerilimine eşittir: ideal diyotta 0, Si diyotta 0,7 V. Seri kaynak varsa çıkış diyot gerilimi artı kaynak gerilimidir. Yani kırpma diyot iletimdeyken yapılır.
- Diyot kesimdeyken açık devredir ve iki nokta arasındaki potansiyel fark girişe eşittir: $v_o = v_i$. Seri kaynak varsa ona göre değişir.

Slayttaki paralel kırpıcı özeti (ideal diyot) (ekrandan, 00:40:00):

| Paralel kırpıcı (seri $R$, çıkış diyot kolundan) | Çıkış |
|---|---|
| Basit, diyot pozitif yarıda iletir | Pozitif yarı kırpılır (0), negatif yarı $-V_m$'e kadar geçer |
| Basit, diyot negatif yarıda iletir | Pozitif yarı $V_m$'e kadar geçer, negatif yarı kırpılır (0) |
| Beslemeli: diyot + $V$, pozitif tarafta kırpar | Pozitif kısım $V$'ta kırpılır, negatif yarı tam ($-V_m$) |
| Beslemeli: diyot + $V$, negatif tarafta kırpar | Pozitif yarı tam ($V_m$), negatif kısım $-V$'ta kırpılır |
| Beslemeli: diyot + $V$, $t = 0$'da iletimde (çıkış $-V$) | Çıkış $-V$'ta durur, yalnız $-V$'un altına inen kısım ($-V_m$'e kadar) görünür |
| Beslemeli: diyot + $V$, $t = 0$'da iletimde (çıkış $V$) | Çıkış $V$'ta durur, yalnız $V$'nin üstüne çıkan kısım ($V_m$'e kadar) görünür |
| İki diyot ve iki kaynak ($V_1$, $V_2$) | Çıkış $V_1$ ile $-V_2$ arasında sınırlanır ($|V_1| > |V_2|$ örneği) |

Hocanın paralel beslemeli devrelerdeki anlatımı şöyleydi:

- **Pozitif tarafta $V$'ta kırpan devre:** $t = 0$'da diyot, $V$ kaynağı nedeniyle ters polarmadadır ve kesimdedir; çıkış girişi izler. Giriş $V$'yi aşınca diyot kısa devre olur, kol tamamlanır ve çıkış $V$'ta kilitlenir. "Diyot iletimdeyse kırpar" kuralı burada geçerlidir. Negatif yarıda diyot hiç iletmez ve çıkış girişi izler.
- **Negatif tarafta $-V$'ta kırpan devre:** Pozitif yarıda diyot kesimdedir ve pozitif kısım olduğu gibi geçer. Negatif yarıda giriş $-V$'yi aşınca diyot iletir ve çıkış $-V$'ta kalır.
- **$t = 0$'da iletimde olan devre:** Kaynağın − ucu diyotun katoduna bağlı olduğu için diyot $t = 0$'da iletimdedir ve çıkış $-V$ okunur. Pozitif giriş diyotu daha da doğru polarmaya iter, çıkış $-V$'ta kalır. Negatif yarıda giriş, diyotu iletimde tutan $V$'yi aşınca diyot kesime girer ve çıkış girişin negatif kısmını izler. Giriş tekrar $-V$'nin üstüne çıkınca diyot yeniden iletir.
- **İki diyotlu devre:** Pozitif yarıda $D_1$, giriş $V_1$'i geçince iletir ve çıkış $V_1$'de kilitlenir. Negatif yarıda $D_2$, giriş $-V_2$'yi geçince iletir ve çıkış $-V_2$'de kalır.

## 5. Kenetleyici (clamper) devreler

### 5.1 Kondansatörün rolü

Kenetleyicilerde diyot ve direncin yanında bir kondansatör bulunur. Kondansatör, akım direnç üzerinden değil, kısa devre gibi davranan iletimdeki diyot üzerinden geçtiğinde giriş gerilimine dolar. Dolma polaritesi, kaynağın o andaki polaritesiyle karşılaştırıldığında hocanın deyişiyle "işaretinin tam tersi" yöndedir.

Kondansatörün dolma süresi zaman sabiti $\tau = R \cdot C$'ye bağlıdır. Hoca yarım periyodun $\tau$'nun yaklaşık 10 katı olduğunu, yani kondansatörün tam dolmaya yetecek süre bulduğunu varsaydı. Süre çok kısa olursa kondansatör dolmaz, ama bu konunun dışında tutuldu.

### 5.2 Basit kenetleyici

Devre: giriş, seri kondansatör $C$, çıkışa paralel diyot ve çıkışın alındığı $R$. Giriş $\pm V$ kare dalgadır (ekrandan, 01:00:00).

- Pozitif yarı: diyotun anoduna + geldiği için diyot iletimdedir ve kısa devre gibidir. $R$ üzerinden akım geçmez, çıkış $v_o = 0$ olur. Bu sırada kondansatör $V$'ye dolar.
- Negatif yarı: kaynak ve kondansatör iki seri pil gibi toplanır. Diyot kesime girer (açık devre) ve $R$ üzerinde $2V$ büyüklüğünde gerilim görülür. Çıkışın + ucu toplam gerilimin − tarafına bağlı olduğu için $v_o = -2V$ olur.

Diyot ters çevrilirse çıkış 0 ile $+2V$ arasında olur. Kenetleyicide dalga biçiminin tepeden tepeye genliği ($2V$) korunur; değişen, sinyalin DC seviyesidir.

### 5.3 Beslemeli kenetleyici

Slayttaki ifadeye göre giriş sinüs, kare ya da üçgen olabilir; DC kaynak kenetleme seviyesini ayarlamaya yarar (ekrandan, 00:50:00).

Devre:

- Girişte seri kondansatör $C$
- Çıkışa paralel: diyot ve onunla seri 10 V kaynak (kaynağın + ucu toprak tarafında, − ucu diyota dönük)
- Çıkışa paralel yük direnci $R$
- Giriş: tepe değeri 20 V olan sinüs ($+20$ V / $-20$ V)

> **Hocanın vurgusu:** Beslemeli kenetleyicide $t = 0$ anından başlamak kafa karıştırır. Önce diyotu iletime geçiren yarım periyot bulunur, çünkü kondansatör o yarıda dolar.

Hocanın analizi:

1. Diyot ters yönlü bağlı olduğu için yalnız negatif yarıda ve giriş belli bir büyüklüğü aşınca iletime geçebilir (hocanın örneğiyle yaklaşık $-11$, $-12$, $-13$ V ve ötesi). Kondansatör 20 V'ye değil, diyotu iletime geçiren seviyeye göre dolar.
2. Diyot iletimdeyken çıkış $-10$ V'ta kalır. Giriş $-20$ V'a indiğinde kondansatörde $-20 - (-10) = -10$ V, yani 10 V'luk gerilim birikir. Hoca işaretleri yazarken bir kez düzeltme yaptı ve "eksi on'a" dolduğunu söyledi.
3. Pozitif yarıda diyot kesimdedir ve kondansatör gerilimi girişe eklenir: $v_o = v_i + 10$. Kararlı durumda $t = 0$ anında ($v_i = 0$) çıkış 10 V'tur (ekrandaki el yazısı işareti, 00:55:00). Tepe $20 + 10 = 30$ V olur.
4. Giriş azalıp negatife geçtiğinde çıkış, kondansatörün iç gerilimiyle birlikte hâlâ görülür. Giriş $-20$ V'a yaklaştığında, kondansatördeki 10 V'la birlikte çıkış $-10$ V'a ulaşır. Diyot yeniden iletir ve kondansatör tekrar 10 V'ye tamamlanır.

Sonuç: çıkış $+30$ V ile $-10$ V arasında salınan, 10 V yukarı kaydırılmış bir sinüstür (ekrandan, 00:50:00). Hocaya göre soru aslında "sonsuza giden" bir sinyalde kararlı durumdaki çıkışı sorar. Kondansatör "zamanın çok öncesinde" ilk negatif yarıda dolmuş kabul edilir. Bu yüzden çıkış doğrudan bu kararlı biçimde çizilebilir.

### 5.4 Kenetleyiciler özeti

Slayttaki özet (giriş $\pm V$ kare dalga, ideal diyot) (ekrandan, 01:00:00):

| Kenetleyici | Çıkış seviyeleri |
|---|---|
| Basit, diyot pozitif yarıda iletir | 0 ve $-2V$ |
| Basit, diyot negatif yarıda iletir | $2V$ ve 0 |
| Diyot + $V_1$, pozitif yarıda iletir | Üst seviye $V_1$, alt seviye $V_1 - 2V$ |
| Diyot + $V_1$, negatif yarıda iletir | Alt seviye $V_1$, üst seviye $V_1 + 2V$ |
| Diyot + $V_1$ (ters kutup), pozitif yarıda iletir | Üst seviye $-V_1$, alt seviye $-V_1 - 2V$ |
| Diyot + $V_1$ (ters kutup), negatif yarıda iletir | Alt seviye $-V_1$, üst seviye $-V_1 + 2V$ |

Hoca ilk iki beslemeli satırı çözdü:

- **Pozitif yarıda ileten, $V_1$ beslemeli devre:** Giriş $V$, $V_1$'den büyük olduğu için pozitif yarıda diyot iletir ve çıkış $V_1$ olur; bu kol kısa devre gibi kaynağın gerilimini gösterir. Kondansatör ters yönde $V - V_1$'e dolar. Negatif yarıda kondansatörün $V - V_1$'i ve girişin $V$'si toplanır. Çıkış $2V - V_1$ büyüklüğünde negatif olur, yani alt seviye $V_1 - 2V$'dir.
- **Negatif yarıda ileten, $V_1$ beslemeli devre:** Pozitif yarıda $V$, $V_1$'den büyük olduğu için ters polarma baskındır, diyot kesimdedir ve kondansatör dolmaz. Negatif yarıda hem giriş hem $V_1$ diyotu doğru polarmaya iter. Kondansatör $V + V_1$'e dolar (ekrandaki el yazısı: $C = V_i + V_1$). Bu sırada çıkış $V_1$'dir. Sonraki pozitif yarıda girişin $V$'si kondansatöre eklenir ve çıkış $2V + V_1$ olur (ekrandaki el yazısı: $2V_{in} + V_1$) (ekrandan, 01:10:00).

> **Hocanın vurgusu:** Kırpıcı, kenetleyici ve doğrultucu soruları sınavda kesinlikle, finalde bile sorulan bir soru tipidir. Bu devreleri bir simülasyon programında (LTspice, PSpice, Proteus ya da çevrim içi devre tasarım araçları) **ideal olmayan diyotla** kurup giriş ve çıkış dalga biçimlerini gözlemlemek önerildi. Girişe sinüs ya da kare verilebilir. Programda gerçek diyot modeli yoksa, diyot üzerinde yaklaşık 0,7 V düşecek biçimde model parametreleri ayarlanabilir.

Hoca clamper'ın Türkçe karşılığını o an hatırlamadığını söyledi. Türkçe kaynaklarda "kenetleyici" terimi kullanılır.

## 6. Zener diyot

Zener, diyotun bir alt türüdür. Teoride sıradan diyot ters polarmada, yüksek gerilim verilse de açık devre kabul edilir. Zener diyotun özelliği şudur: ters polarmada uçlarındaki gerilim **Zener gerilimi** $V_Z$'yi aşınca iletime geçer ve ters yönde akım akar. Bu sırada üzerinde $V_Z$ değerinde bir kaynak varmış gibi sabit bir gerilim düşümü görülür. $V_Z$ değeri üretici kataloglarında verilir.

Tipik devrede giriş $V_i$, seri direnç $R$ ve bunun ucunda birbirine paralel Zener ile yük direnci $R_L$ bulunur. Zener'in katodu üstte olduğundan ters polarmadadır. Düğümde KCL yazılırsa:

$$I_R = I_Z + I_{R_L}$$

Hocanın sözlü örneği şöyleydi: $V_Z = 50$ V ve giriş 100 V ise Zener iletimdedir ve uçlarında 50 V vardır. Yük paralel olduğu için o da 50 V görür. $R_L$ biliniyorsa $I_{R_L} = 50/R_L$ bulunur. Seri dirençteki gerilim $100 - 50 = 50$ V olduğundan ana kol akımı $I_R = 50/R$'dir. Zener akımı $I_Z = I_R - I_{R_L}$ olur (ara adım eklendi). Giriş $V_Z$'nin altındaysa Zener çalışmaz ve sıradan ters polarmalı diyot gibi açık devredir. O durumda devre bilinen gerilim bölücü olarak çözülür.

## 7. Gerilim çoğaltıcılar ve pratik uygulamalar

### 7.1 Gerilim çoğaltıcılar

Slayta göre gerilim çoğaltıcılar, diyot ve kondansatörleri birlikte kullanarak doğrultucu çıkışını yükseltir. Türleri gerilim ikileyici (doubler), üçleyici (tripler) ve dörtleyicidir (quadrupler) (ekrandan, 01:05:00).

Gerilim ikileyicide iki diyot ve iki kondansatör vardır:

- Pozitif yarıda birinci diyot iletir, ikinci kesimdedir. Birinci kondansatör girişin tepe değeri $V_m$'ye dolar.
- Negatif yarıda birinci diyot kesime, ikinci iletime geçer. Kaynak ve dolu birinci kondansatör aynı yönde seri toplanır ($V_m + V_m$). İkinci kondansatör $2V_m$'ye dolar ve çıkışta girişin iki katı görülür.

Bir diyot ve bir kondansatör daha eklenerek üç katı, dört diyot ve dört kondansatörle dört katı elde edilir.

### 7.2 Pratik uygulamalar

- AC-DC dönüşüm: doğrultucular bu amaçla çok kullanılır (batarya şarj üniteleri, adaptörler). Hoca bir telefon adaptörünün bu kadar basit olmadığını, daha yüksek kapasiteli diyot sürümleri ve ek yapılar içerdiğini belirtti.
- Diyot tek yönlü akım geçirdiği için koruma (hocanın deyişiyle "sigorta") amacıyla kullanılır.
- Zener, gerilim belli bir seviyeyi aşınca akımı üzerine çeker. Böylece yük direncindeki akımı düşürür ve yüke bağlı elektronik devreyi korur.

## Örnek Sorular

**Soru 1** (ekrandan, 00:10:00): $E = 10$ V, $R = 0{,}33$ kΩ ve ona bağlı iki paralel Si diyottan ($D_1$, $D_2$) oluşan devrede $V_o$, $V_R$, $I_R$, $I_{D1}$ ve $I_{D2}$'yi bulun.

> **Çözüm (derste verildi):** $V_{D1} = V_{D2} = V_o = 0{,}7$ V; $V_R = 10 - 0{,}7 = 9{,}3$ V; $I_R = 9{,}3/0{,}33\text{ k}\Omega \approx 28$ mA; $I_{D1} = I_{D2} = 28/2 = 14$ mA (python ile doğrulandı: 28,18 mA ve 14,09 mA).

**Soru 2** (ekrandan, 00:15:00 ve derste sözlü, 00:15:43): Tepe değeri $V_m = 10$ V olan sinüs yarım dalga doğrultulursa çıkışın DC değeri nedir?

> **Çözüm (derste verildi):** $V_{DC} = 0{,}318 \times 10 = 3{,}18$ V (ideal diyot). Tam dalga doğrultucuda bu değer $0{,}636 \times 10 = 6{,}36$ V olurdu (ara adım eklendi).

**Soru 3** (derste sözlü, 00:21:46): Köprü doğrultucudaki dört diyot Si, Si, Ge, Si olursa devre çalışır mı?

> **Cevap (hoca):** Çalışmaz; köprü kollarının dengeli olması gerekir. Ders sonrası notta belirtildiği gibi devre büyük olasılıkla yine doğrultur, ancak iki yarım periyottaki diyot düşümleri farklı olur.

**Soru 4** (ekrandan, 00:30:00): $v_i$ tepe değeri 20 V olan sinüs; ona seri 5 V kaynak (+ ucu diyota dönük), seri ideal diyot ve çıkışın alındığı $R$ direnci var. Çıkış dalga biçimini çizin.

> **Çözüm (derste verildi):** Diyot $v_i > -5$ V iken iletir ve $v_o = v_i + 5$ olur. $t = 0$'da $v_o = 5$ V, tepede $v_o = 25$ V'tur. $v_i = -5$ V geçiş geriliminde $v_o = 0$ olur; bunun altında $v_o = 0$'dır. Gerçek Si diyotta $t = 0$ değeri $4{,}3$ V'tur.

**Soru 5** (ekrandan, 00:50:00): Seri kondansatör, çıkışa paralel diyot ve onunla seri 10 V kaynak (+ ucu toprak tarafında) ile yük direnci $R$'den oluşan kenetleyicinin girişine $\pm 20$ V sinüs uygulanıyor. Kararlı durumdaki çıkışı bulun.

> **Çözüm (derste verildi):** Diyot negatif yarıda iletir ve çıkışı $-10$ V'ta tutar; kondansatör $20 - 10 = 10$ V'ye dolar. Sonrasında $v_o = v_i + 10$ olur: tepe $+30$ V, dip $-10$ V, $t = 0$'da 10 V.

**Soru 6** (ekrandan, 01:00:00): $\pm V$ kare dalga girişli basit kenetleyicide (seri $C$, çıkışa paralel diyot, $R$) diyot pozitif yarıda iletiyorsa çıkış seviyeleri nedir? Diyota seri $V_1$ kaynağı eklenirse ne olur?

> **Çözüm (derste verildi):** Basit devrede pozitif yarıda $v_o = 0$ olur ve $C$, $V$'ye dolar; negatif yarıda $v_o = -2V$ olur. $V_1$ eklenirse pozitif yarıda $v_o = V_1$ olur ve $C$, $V - V_1$'e dolar; negatif yarıda $v_o = -(2V - V_1) = V_1 - 2V$ olur. İki durumda da tepeden tepeye genlik $2V$'dir.

## Dersin Toparlaması

Bu derste önce gerçek diyotun ters yönlü bir eşik kaynağı (Si 0,7 V, Ge 0,3 V) olarak modellenmesi seri ve paralel devrelerde uygulandı. Ardından diyotun üç temel kullanım alanı incelendi. Doğrultucular AC'yi tek yönlü hâle getirir: yarım dalgada ortalama $0{,}318\,V_m$, köprü ve orta uçlu transformatörlü tam dalgada $0{,}636\,V_m$'dir. Gerçek diyotta her iletim yolundaki diyot sayısı kadar 0,7 V kaybedilir. Kırpıcılar sinyalin bir kısmını keser: seri kırpıcıda çıkış diyot iletimdeyken, paralel kırpıcıda diyot kesimdeyken oluşur, ve seri DC kaynak kırpma seviyesini kaydırır. Kenetleyiciler bir kondansatörün dolmasıyla dalga biçimini genliğini koruyarak kaydırır. Beslemeli kenetleyicide analize, kondansatörü dolduran yarım periyottan başlanmalıdır.

Son olarak Zener diyotun ters yönde $V_Z$'de sabit gerilim tutarak iletmesi, KCL ile Zener akımının bulunması ve diyot-kondansatör merdiveniyle çalışan gerilim çoğaltıcılar anlatıldı. Hoca bir sonraki derste büyük olasılıkla transistörlere giriş yapılacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
