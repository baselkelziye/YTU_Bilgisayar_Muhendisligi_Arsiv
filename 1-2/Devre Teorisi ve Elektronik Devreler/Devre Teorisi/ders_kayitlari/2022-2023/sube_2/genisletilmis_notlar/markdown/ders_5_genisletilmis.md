# Ders 5 Genişletilmiş Notu: Doğrusallık, Süperpozisyon ve Kaynak Dönüşümüne Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Planı
- 2. Doğrusallık (Linearity)
- 3. Çevre Analizi de Doğrusallığa Dayanır
- 4. Doğrusal Olmayan Büyüklükler ve Elemanlar
- 5. Süperpozisyona İlk Bakış: İki Kaynaklı Basit Devre
- 6. Bağımlı Kaynaklı Çevre Analizi Örneği
- 7. Doğrusallıkla Gerçek Değeri Bulma (Orantı Yöntemi)
- 8. Süperpozisyon Yöntemi
- 9. Üç Kaynaklı Süperpozisyon Örneği
- 10. Basit Süperpozisyon Örneği: 6 V ve 3 A
- 11. Bağımlı Kaynaklı Süperpozisyon Örneği
- 12. Kaynak Dönüşümü (Source Transformation)
- Örnek Sorular

## 1. Dersin Planı

Ders, doğrusallık (linearity) kavramıyla başladı. Doğrusallık, ardından işlenen süperpozisyon yönteminin ön koşuludur: bir devreyi süperpozisyonla çözebilmek için devrenin doğrusal olarak analiz edilebilir olması gerekir. Süperpozisyondan sonra kaynak dönüşümüne (source transformation) giriş yapıldı. Kaynak dönüşümü, ileride işlenecek Thevenin ve Norton eşdeğerlerinin temelidir: karmaşık bir devreyi tek bir direnç ve tek bir kaynakla gösterme fikrine dayanır. Thevenin ve Norton bir sonraki derse bırakıldı.

> **Hocanın vurgusu:** Süperpozisyon konusu ara sınavlarda da sorulan, çok önemli bir konudur.

## 2. Doğrusallık (Linearity)

### 2.1 Tanım

Bir $f$ fonksiyonunun içine verilen $x$ değeri bir katsayıyla çarpıldığında sonuç da aynı katsayıyla çarpılıyorsa, yani katsayıyla çarpmanın fonksiyondan önce ya da sonra yapılması sonucu değiştirmiyorsa, bu fonksiyon doğrusaldır:

$$f(kx) = k\,f(x)$$

Buna ölçekleme ya da homojenlik özelliği denir. İkinci özellik toplamsallıktır: $x$ değeri $x_1$ ve $x_2$ diye iki parçaya ayrılıp her parça ayrı ayrı fonksiyona verildiğinde elde edilen $y_1$ ve $y_2$ toplanınca yine $x$'in kendisiyle elde edilen $y$ bulunuyorsa:

$$f(x_1 + x_2) = f(x_1) + f(x_2)$$

Süperpozisyonda kullanılacak olan özellik bu toplamsallıktır: devre parçalara ayrılıp her parça ayrı çözülür, sonuçlar toplanır.

### 2.2 Ohm yasası doğrusal bir fonksiyondur

En temel doğrusal bağıntı Ohm yasasıdır (ekrandan, 00:15:00):

$$V = I \times R$$

Akım sabit bir $k$ katsayısıyla artırılırsa gerilim de aynı oranda artar:

$$k \times I \times R = k \times V$$

Direnç sabit tutulup gerilim $k$ katına çıkarılırsa akım da $k$ katına çıkar. Slaytta bunun bir benzetim örneği vardı: $V_1$ kaynağına bağlı 1 kΩ'luk bir $R_1$ direncinde $V_1$ gerilimi yaklaşık $-3$ V ile $+3$ V arasında taranmış (DC sweep) ve direnç akımı çizdirilmiş. Eğri, orijinden geçen düz bir doğrudur; gerilim ne kadar artarsa akım da aynı oranda artar.

### 2.3 Toplamsallığın devredeki karşılığı

Aynı $R$ direncini içeren iki ayrı devre düşünülsün. Birinci devrede $V_1$ gerilimi $R$ üzerinden $I_1$ akımını, ikinci devrede $V_2$ gerilimi aynı $R$ üzerinden $I_2$ akımını oluşturuyor:

$$V_1 = I_1 R, \qquad V_2 = I_2 R$$

İki denklem de doğrusaldır. İki akım toplanıp aynı dirençle çarpılırsa:

$$(I_1 + I_2)\,R = V_1 + V_2$$

Yani iki ayrı devrede bulunan iki doğrusal çıktı toplanarak toplam gerilim bulunabilir. Doğrusal devrelerdeki bütün kurgu bunun üzerine kuruludur.

## 3. Çevre Analizi de Doğrusallığa Dayanır

Hoca, doğrusallığın aslında önceki derste işlenen çevre (mesh) analizinde farkında olmadan kullanıldığını bir örnekle gösterdi (ekrandan, 00:20:00 - 00:25:00).

Devre şöyledir:

- Sol kolda 12 V kaynak (üstte $+$) ve onun üstünde 4 kΩ ($V_1$).
- Üst kolda 8 kΩ ($V_2$).
- Ortadaki dikey kolda 5 kΩ ($V_3$); bu kol sağdaki küçük çevreyle ortaktır.
- Sağdaki küçük çevrede üstte 6 kΩ ($V_4$) ve sağ kolda 3 kΩ ($V_5$).
- Alttaki kolda 1 kΩ ($V_6$).
- Büyük çevrede $i_1$, küçük çevrede $i_2$ saat yönünde tanımlı.

12 V'luk kaynağın bulunduğu büyük çevre için KVL:

$$12 = V_1 + V_2 + V_3 + V_6$$

5 kΩ, 6 kΩ ve 3 kΩ'luk kolların oluşturduğu yapıda $V_3 = V_4 + V_5$ olduğundan büyük çevre denkleminde yalnız $V_3$ yazmak yeterlidir. Her gerilim çevre akımları cinsinden yazılınca (dirençler kΩ, akımlar mA):

$$12 = 4i_1 + 8i_1 + 1i_1 + 5(i_1 - i_2)$$

5 kΩ'luk dirençten $i_1$ bir yönde, $i_2$ ters yönde geçer. Bu yüzden üzerindeki gerilim iki akımın farkıyla yazılır ve açılabilir:

$$V_3 = 5\,\text{k}\Omega\,(i_1 - i_2) = 5\,\text{k}\Omega\, i_1 - 5\,\text{k}\Omega\, i_2$$

Bu açılım, her akımın etkisinin ayrı ayrı yazılıp toplanması demektir; yani doğrusallığın toplamsallık özelliği zaten kullanılmaktadır. Küçük çevrenin denklemi de benzer biçimde kurulur (6 kΩ + 3 kΩ = 9 kΩ):

$$9i_2 - 5(i_1 - i_2) = 0$$

**Soru:** $i_1 - i_2$ ifadesi nereden geliyor; iki akımın ters yönde geldiği nasıl anlaşılıyor?
**Cevap:** Çevre analizinde bütün çevrelerde akım yönü aynı (örneğin saat yönünde) seçilir. Ortak koldaki 5 kΩ'luk dirençten $i_1$ bir yönde, $i_2$ ise ters yönde geçer; bu yüzden direncin gerilimi $5\,\text{k}\Omega \times (i_1 - i_2)$ olur. Seçilen yön bir kabuldür. Çözümde örneğin $i_2 = -5$ A gibi negatif bir değer çıkarsa akımın gerçek yönünün seçilenin tersi olduğu anlaşılır. Yön ters de seçilebilir, ama gerilim kaynağının $+$ ucundan çıkan yönde seçmek denklemi kurmayı kolaylaştırır.

**Soru:** Süper çevre olmasa bile 5 kΩ'luk kol yok sayılıp kalan dirençlerle tek bir büyük çevre yazılabilir mi?
**Cevap:** Hayır. Bir kolu bu şekilde iptal edebilmek için süper çevre (supermesh) durumu olması gerekir.

**Soru:** Slaytta 4 kΩ'luk direncin işareti öbürlerinin tersine (alttan $+$) görünüyor; bu bir şey değiştirir mi?
**Cevap:** Hoca slayttaki bu işaretin hatalı çizildiğini kabul etti; denklem akım yönüne göre kurulmuştur. Soruda polarite önceden verilmişse denklem verilen polariteye göre yazılır: direnç ters işaretliyse onun gerilimi eksi işaretle girer.

> **Ders sonrası not:** Slayttaki işaretle ($V_1$ alttan $+$) $V_1 = -4\,\text{k}\Omega\, i_1$ olur. Akım yönüne uyan fiziksel denklem ise her durumda $12 = 4i_1 + 8i_1 + 1i_1 + 5(i_1 - i_2)$ biçimindedir.

## 4. Doğrusal Olmayan Büyüklükler ve Elemanlar

### 4.1 Güç doğrusal değildir

Güç $P = I \times V$ ile hesaplanır. $V = IR$ yerine konunca $P = I^2 R$ olur. Akım $k$ katına çıkarsa güç $k$ katına değil, $k^2$ katına çıkar. Aynı şekilde $P = V^2/R$ olduğundan gerilim $k$ katına çıkınca güç de $k^2$ katına çıkar. Bu yüzden güç doğrusal olmayan bir bağıntıdır.

> **Ders sonrası not:** Altyazıda hocanın gerilim için "gücü de K kadar artırır" dediği duyuluyor; $P = V^2/R$ olduğundan doğrusu $k^2$ katıdır.

### 4.2 Doğrusal ve doğrusal olmayan elemanlar

Doğrusal elemanlar:

- Dirençler.
- Kondansatörler ve bobinler.
- Bağımsız gerilim ve akım kaynakları.
- Doğrusal bir büyüklükle kontrol edilen bağımlı kaynaklar.

Doğrusal olmayan elemanlar:

- Diyotlar.
- Transistörler.
- Doğrusal olmayan bir büyüklükle kontrol edilen bağımlı kaynaklar.

### 4.3 Diyot karakteristiği

Diyot, iki farklı (N ve P tipi) yarı iletken malzemenin birleşiminden oluşur. İçinde bir bariyer vardır; tam iletken değildir. Uygulanan gerilim belli bir eşik değerinin altındayken diyottan akım geçmez. Eşik aşılınca akım çok hızlı, üstel biçimde artar. Slayttaki benzetimde $V_1$ kaynağına bağlı $D_1$ diyodunun akımı $-3$ V ile yaklaşık $0{,}9$ V arasında sıfırdır, sonra hızla yükselir (ekrandan, 00:30:00). Slayttaki ifade şudur: akımı gerilimin fonksiyonu olarak göstermek için bir doğru denklemi kullanılamaz. "5 V'ta şu kadar akım geçiyorsa 10 V'ta iki katı geçer" gibi bir ilişki kurulamaz. Diyotların ayrıntısı ikinci sınıftaki elektronik devreler dersinde işlenecek.

## 5. Süperpozisyona İlk Bakış: İki Kaynaklı Basit Devre

Slayttaki örnekte (ekrandan, 00:35:00) üç kol paralel bağlıdır: 10 Ω'luk direnç (akımı $I$, aşağı doğru), 5 V'luk gerilim kaynağı (üstte $+$) ve aşağı yönlü 2 A'lik akım kaynağı. Devrede doğrusallığı bozan bir eleman yoktur; iki kaynak da doğrusaldır. Bu yüzden devre "ayrık" biçimde, her kaynak ayrı ayrı ele alınarak çözülebilir. Bunun iki kuralı vardır:

- Gerilim kaynağı tek başına bırakılırken akım kaynakları devreden çıkarılır ve yerleri **açık devre** yapılır.
- Akım kaynağı tek başına bırakılırken gerilim kaynakları devreden çıkarılır ve yerleri **kısa devre** yapılır.

İki alt devre çizilir ve sonuç $I = I_1 + I_2$ olur:

- Alt devre 1 (yalnız 5 V, akım kaynağı açık devre): 10 Ω doğrudan 5 V'a bağlıdır, $I_1 = 5/10 = 0{,}5$ A.
- Alt devre 2 (yalnız 2 A, gerilim kaynağı kısa devre): Kısa devre 10 Ω'u köprüler, akımın tamamı kısa devreden geçer. $I_2 = 0$.
- Toplam: $I = 0{,}5 + 0 = 0{,}5$ A.

Hoca sonucu bir de KCL ile yorumladı: 10 Ω'dan 0,5 A, akım kaynağından 2 A geçtiğine göre gerilim kaynağının kolundan 2,5 A gelmektedir. Devre bir benzetim programında kurulduğunda da aynı değerler görülür.

## 6. Bağımlı Kaynaklı Çevre Analizi Örneği

Süperpozisyona geçmeden önce çevre analizi tekrarı olarak bir örnek çözüldü (ekrandan, 00:40:00 - 00:50:00). Hoca bunun bir süperpozisyon sorusu olmadığını, bağımlı kaynak bulunduğunu ve bağımlı kaynaklı devrelerde kaynakların devreden çıkarılamadığını vurguladı.

Devre:

- Sol çevre ($i_1$, saat yönü): sol kolda 6 Ω, üstte 2 Ω (üzerindeki gerilim $v_x$, solda $+$), ortak kolda 4 Ω ve altında $v_s$ kaynağı (üstte $+$).
- Sağ çevre ($i_2$, saat yönü): ortak kol, üstte 8 Ω, sağ kolda 4 Ω ve altında $3v_x$ değerli bağımlı gerilim kaynağı (üstte $-$, altta $+$).
- $I_o$, sağ koldaki 4 Ω'dan aşağı doğru akar.
- İstenen: $v_s = 12$ V ve $v_s = 24$ V için $I_o$.

**Soru:** Bu kaynak ne tür bir kaynaktır?
**Cevap:** Baklava (karo) biçimli simge bağımlı kaynağı, yuvarlak simge bağımsız kaynağı gösterir. İçinde $+/-$ işareti olduğu için gerilim kaynağıdır (akım kaynağı ok ile gösterilir). Değeri, 2 Ω üzerindeki $v_x$ geriliminin 3 katıdır. Bu kaynak doğrusaldır: kontrol eden akım iki katına çıkınca çıkışı da iki katına çıkar. Yine de süperpozisyonda bağımlı kaynak kısa devre ya da açık devre yapılamaz.

### 6.1 Denklemler

Sol çevre (ekrandan, 00:45:00):

$$6i_1 + 2i_1 + 4(i_1 - i_2) + v_s = 0 \;\Rightarrow\; 12i_1 - 4i_2 + v_s = 0$$

Sağ çevre:

$$-v_s + 4(i_2 - i_1) + 8i_2 + 4i_2 - 3v_x = 0 \;\Rightarrow\; -4i_1 + 16i_2 - 3v_x - v_s = 0$$

Kontrol büyüklüğü: $v_x = 2i_1$. Yerine konunca:

$$-10i_1 + 16i_2 - v_s = 0$$

**Soru:** Sağ çevrede ortak 4 Ω'luk direncin terimi $+4(i_1 - i_2)$ mi yazılmalı, $-4(i_1 - i_2)$ mi?
**Cevap:** Ortak koldaki polarite sol çevreye göre ($i_1$ ağırlıklı) konmuşsa, sağ çevreden bakıldığında bu direnç üreteç gibi davranır ve terim $-4(i_1 - i_2)$ olarak yazılır. Bu da $+4(i_2 - i_1)$ ile aynıdır. Terim $i_2 - i_1$ biçiminde yazılmak istenirse polarite $i_2$'ye göre yeniden konur; o zaman direnç tüketici olur ve terim artı işaretle girer. Önemli olan, yazılan işaretin seçilen polariteyle tutarlı olmasıdır.

### 6.2 Çözüm

İki denklem toplanınca $v_s$ yok olur (ekrandan, 00:50:00):

$$2i_1 + 12i_2 = 0 \;\Rightarrow\; i_1 = -6i_2$$

Bu, ikinci denklemde yerine konur:

$$-10(-6i_2) + 16i_2 - v_s = 0 \;\Rightarrow\; 76i_2 = v_s \;\Rightarrow\; i_2 = \frac{v_s}{76}$$

$I_o$ ile $i_2$ aynı yöndedir, bu yüzden $I_o = i_2$:

- $v_s = 12$ V: $I_o = 12/76 \approx 0{,}158$ A.
- $v_s = 24$ V: $I_o = 24/76 \approx 0{,}316$ A.

Sonuçlar python ile doğrulandı. $v_s$ iki katına çıkınca $I_o$ da iki katına çıkar; bu da devrenin doğrusal olduğunu gösterir.

> **Hocanın vurgusu:** Sorulan akımın yönüne dikkat edin. $I_o$ yukarı doğru tanımlanmış olsaydı $i_2$'nin tersi olurdu ve bulunan değer ters işaretle alınırdı.

## 7. Doğrusallıkla Gerçek Değeri Bulma (Orantı Yöntemi)

Doğrusallığın bir başka kullanımı şudur: çıkıştaki bir akım ya da gerilim için kolay bir değer varsayılır, devre geriye doğru çözülerek bu varsayıma karşılık gelen kaynak değeri bulunur. Bulunan kaynak değeri gerçek kaynak değeriyle karşılaştırılır. Aradaki katsayı, bütün akım ve gerilimlerin gerçek değerlerini verir.

### 7.1 Akım kaynaklı merdiven devresi

Devre (ekrandan, 00:55:00): solda yukarı yönlü $I_s = 15$ A kaynak; üst hatta sırayla 6 Ω, 2 Ω, 3 Ω; düğümlerden toprağa 7 Ω, 4 Ω ve en sağda 5 Ω. $I_o$, 5 Ω'dan aşağı akan akımdır. Varsayım: $I_o = 1$ A.

Adım adım çözüm:

- 3 Ω ile 5 Ω seridir ve 1 A taşır: üzerlerindeki toplam gerilim $1 \times 8 = 8$ V. Bu kol 4 Ω'a paraleldir, dolayısıyla $V_1 = 8$ V.
- 4 Ω'luk dirençten $I_1 = 8/4 = 2$ A geçer.
- KCL: 2 Ω'dan gelen akım $I_2 = I_1 + I_o = 2 + 1 = 3$ A.
- 2 Ω üzerinde $3 \times 2 = 6$ V düşer: $V_2 = V_1 + I_2 R_2 = 8 + 6 = 14$ V. Aynı sonuç $\dfrac{V_2 - V_1}{2} = I_2 = 3$ A bağıntısından da çıkar.
- 7 Ω'luk dirençten $I_3 = 14/7 = 2$ A geçer.
- KCL: 6 Ω'dan gelen akım $I_4 = I_3 + I_2 = 2 + 3 = 5$ A. Bu akım doğrudan kaynak akımıdır.

Varsayımla kaynak akımı 5 A bulundu, gerçekte ise 15 A'dir. Gerçek değer 3 kat fazladır; devre doğrusal olduğundan bütün akımlar da 3 kat büyük olmalıdır. Sonuç: $I_o = 3$ A (python ile doğrulandı).

### 7.2 Gerilim kaynaklı örnek

İkinci örnekte bir gerilim kaynaklı devrede 8 Ω üzerindeki $V_o = 1$ V varsayıldı. Hoca orantıyla şöyle ilerledi: 8 Ω'a seri 12 Ω vardır; seri dirençlerde gerilim dirençle orantılı paylaşıldığı için 12 Ω üzerinde $1 \times 12/8 = 1{,}5$ V oluşur. Bu seri kolun toplam gerilimi $1 + 1{,}5 = 2{,}5$ V'tur ve ona paralel kollar da 2,5 V görmelidir. Oysa kaynak 40 V'tur; $40/2{,}5 = 16$ kat fazladır. O halde gerçek $V_o = 16$ V, 12 Ω üzerindeki gerilim ise $1{,}5 \times 16 = 24$ V'tur.

<!-- BELİRSİZ: Bu örneğin devresi (00:55:55 - 00:57:26) karelerde yok; devrenin tam yapısı (40 V kaynağın hangi kola paralel olduğu, öbür dirençler) altyazıdan çıkarılamadı. Yalnız hocanın söylediği oranlar aktarıldı. -->

## 8. Süperpozisyon Yöntemi

Süperpozisyon ilkesi: birden fazla bağımsız kaynak içeren doğrusal bir devrede bir elemanın akımı ya da gerilimi, her bağımsız kaynağın tek başına oluşturduğu akım ya da gerilimlerin cebirsel toplamıdır. Adımlar:

- Bir kaynak (ya da aynı türden bir grup) bırakılır, öbür bağımsız kaynaklar devreden çıkarılır. Çıkarılan bütün gerilim kaynaklarının yeri kısa devre (short circuit), bütün akım kaynaklarının yeri açık devre (open circuit) yapılır. Örneğin iki gerilim kaynağı ve bir akım kaynağı varsa, akım kaynağı tek başına bırakılırken iki gerilim kaynağı birden kısa devre edilir.
- Bağımlı kaynak varsa asla çıkarılmaz.
- Bırakılan kaynakla devre çözülür; istenen akım ve gerilimler not alınır.
- Sıradaki kaynak devreye alınır, öbürleri çıkarılır ve aynı işlem tekrarlanır.
- Bütün kaynaklar için analiz bitince her alt devrede bulunan değerler toplanır; bu toplam, bütün kaynakların birlikte bulunduğu devrenin çözümüdür.

> **Hocanın vurgusu:** Akım yönleri bir kez belirlendiyse, kaynaklar çıkarılsa bile dirençlerin üzerindeki $+/-$ işaretleri değiştirilmez. Polarite bütün alt devrelerde aynı kalmak zorundadır; aksi halde sonuçlar ortak bir toplamda birleştirilemez.

## 9. Üç Kaynaklı Süperpozisyon Örneği

Devre (ekrandan, 01:00:00):

- Solda $V_1 = 3$ V kaynak (üstte $+$), ona seri $R_1 = 50$ Ω.
- $R_1$'in sağ ucundaki düğümden (A) toprağa $R_3 = 20$ Ω.
- A düğümünden sağdaki düğüme (B) doğru $I_2 = 2$ A akım kaynağı; A ile B arasında, bu kaynağa paralel üst kolda $R_2 = 30$ Ω.
- B düğümünden toprağa aşağı yönlü $I_1 = 1$ A akım kaynağı.

Bir gerilim, iki akım kaynağı olduğu için üç alt devre çözülür. Hoca ayrıca slaytlarda direnç birimlerinin yanlışlıkla "W" (watt) yazıldığını, bunların Ω olduğunu belirtti.

### 9.1 Alt devre 1: yalnız 3 V

İki akım kaynağı açık devre yapılır. Geriye 3 V, $R_1$ ve $R_3$'ün oluşturduğu tek bir seri çevre kalır ($R_2$'den akım geçecek bir yol yoktur). Akım yönü kaynağın $+$ ucundan çıkacak biçimde seçilir ve dirençlerin polariteleri buna göre konur; bu polariteler sonraki alt devrelerde değişmeyecektir.

- $I_1 = I_3 = \dfrac{3}{50 + 20} = \dfrac{3}{70} \approx 0{,}0429$ A.
- Gerilim bölücü: $V_1 = 50 \times \dfrac{3}{70} \approx 2{,}14$ V, $V_3 = 20 \times \dfrac{3}{70} \approx 0{,}857$ V. Gerilim 5'e 2 oranında bölünür.

### 9.2 Alt devre 2: yalnız 1 A

3 V kısa devre, 2 A açık devre yapılır (ekrandan, 01:05:00). Devre yeniden çizildiğinde $R_1$ ve $R_3$ birbirine paralel, bu ikili de $R_2$ ile seridir ve hepsi 1 A'lik kaynakla bir çevre oluşturur. $R_1$ ve $R_3$'ün polariteleri alt devre 1'deki gibi kalır; yeni çizimde bu ikisi birbirine ters polariteli görünür. $R_2$'nin polaritesi ilk alt devrede belirlenmemişti, burada belirlenir.

- $R_2$ akımı kaynağın verdiği yönün tersine seçildiği için $I_2 = -1$ A.
- KCL: $I_1 + I_2 = I_3$. Paralel bağlantı nedeniyle $V_1 = -V_3$.
- Eşdeğer direnç: $R_{eq} = R_2 + R_1 \parallel R_3 = 30 + \dfrac{50 \times 20}{70} \approx 44{,}3$ Ω.
- $V_2 + V_3 = R_{eq} I_2 = -44{,}3$ V.
- Gerilim bölücü: $V_3 = \dfrac{R_1 \parallel R_3}{R_{eq}}(-44{,}3) = -14{,}3$ V.
- $I_3 = -14{,}3/20 = -0{,}714$ A.
- $V_1 = 14{,}3$ V, $V_2 = -44{,}3 - (-14{,}3) = -30$ V, $I_1 = 14{,}3/50 = +0{,}286$ A.

Eksi işaretli değerler değiştirilmeden, işaretleriyle not edilir; gerçek yön en sondaki toplamda ortaya çıkar.

### 9.3 Alt devre 3: yalnız 2 A

3 V kısa devre, 1 A açık devre yapılır (ekrandan, 01:10:00). Slayttaki başlık: "$R_2$ ve $I_2$, $R_3$'e paralel değildir."

- B düğümünde KCL: 2 A kaynağının akımının tamamı $R_2$ üzerinden A'ya geri döner. $I_2 = 2$ A.
- A düğümünde KCL: $I_1 + I_2 = I_3 + 2$ A, dolayısıyla $I_1 = I_3$.
- $V_2 = I_2 R_2 = 2 \times 30 = 60$ V.
- $R_1$ ve $R_3$ bir çevre oluşturur; KVL: $0 = V_1 + V_3 = R_1 I_1 + R_3 I_3$. $I_1 = I_3$ iken farklı iki dirençle bu eşitliği sağlayan tek akım sıfırdır: $I_1 = I_3 = 0$ A, $V_1 = V_3 = 0$ V.

### 9.4 Sonuçların toplanması

Her alt devrede bulunan $I_1, I_2, I_3, V_1, V_2, V_3$ değerleri kendi aralarında toplanır. Bu toplamlar, üç kaynağın birlikte bulunduğu devrede ölçülecek değerlerdir; benzetimle ölçüldüğünde de aynı sonuç çıkar. Örneğin:

- $V_3 = 0{,}857 + (-14{,}3) + 0 \approx -13{,}4$ V.
- $I_3 = 0{,}0429 + (-0{,}714) + 0 \approx -0{,}671$ A.
- $V_2 = 0 + (-30) + 60 = 30$ V.

$I_3$'ün negatif çıkması, bu akımın tam devredeki gerçek yönünün başta seçilen yönün tersi olduğunu gösterir. Bu toplamlar, aynı devre düğüm analiziyle doğrudan çözülerek python'da doğrulandı.

> **Hocanın vurgusu:** Her alt devrede farklı bir akım yönü çizilseydi sonuçlar ortak bir toplamda birleştirilemezdi. Başta kabul edilen polariteyi değiştirmemenin nedeni budur.

## 10. Basit Süperpozisyon Örneği: 6 V ve 3 A

Devre (ekrandan, 01:15:00): solda 6 V kaynak, üstte seri 8 Ω, ortada 4 Ω (üzerindeki gerilim $v$, üstte $+$), sağda yukarı yönlü 3 A akım kaynağı. İstenen: süperpozisyonla $v$.

- Alt devre 1 (yalnız 3 A, 6 V kısa devre): 8 Ω ile 4 Ω paralel olur. 3 A akım bölücüyle dağılır: 8 Ω'a 1 A, 4 Ω'a 2 A. $v_1 = 2 \times 4 = 8$ V.
- Alt devre 2 (yalnız 6 V, 3 A açık devre): 8 Ω ile 4 Ω seridir. Gerilim bölücü: $v_2 = 6 \times \dfrac{4}{8 + 4} = 2$ V. Polarite alt devre 1'deki gibi korunur.
- Toplam: $v = v_1 + v_2 = 8 + 2 = 10$ V.

Bu örneğin ardından slaytta bir alıştırma daha vardı; hoca onu evde çözülmek üzere bıraktı.

## 11. Bağımlı Kaynaklı Süperpozisyon Örneği

Devre (ekrandan, 01:20:00 - 01:25:00):

- En sol kolda yukarı yönlü 4 A akım kaynağı (çevre $i_1$).
- 4 A'nın sağındaki dikey kolda üstte 3 Ω, altta 5 Ω; $i_o$, 5 Ω'dan aşağı akan akımdır.
- Üst hatta 2 Ω.
- Ortadaki yatay kolda 1 Ω ve ona seri $5i_o$ değerli bağımlı gerilim kaynağı (solda $+$).
- Sağ dikey kolda 4 Ω.
- Alt hatta 20 V gerilim kaynağı.
- Çevreler: $i_1$ (sol, 4 A'lik kol), $i_2$ (üst sağ: 3 Ω, 2 Ω, bağımlı kaynak, 1 Ω), $i_3$ (alt sağ: 5 Ω, 1 Ω, bağımlı kaynak, 4 Ω, 20 V).

İki bağımsız kaynak (4 A ve 20 V) olduğu için iki alt devre çizilir. Bağımlı kaynak her ikisinde de kalır. Alt devre 1'deki $i_o$ tek üssüyle ($i_o'$), alt devre 2'deki çift üssüyle ($i_o''$) gösterilir; $i_o = i_o' + i_o''$. Bağımlı kaynak her alt devrede kendi alt devresinin kontrol akımına bağlıdır ($5i_o'$, $5i_o''$), bu yüzden ek bir denklem oluşmaz.

Çevre analizinin seçilmesinin nedeni bağımlı kaynağın bir gerilim kaynağı olmasıdır: çevre analizinde her elemanın gerilimi denkleme yazılır ve bağımlı gerilim kaynağı denkleme doğrudan girer. Düğüm analizi yapılsaydı bu kolu bir akım cinsinden ifade etmek gerekirdi.

### 11.1 Alt devre 1: yalnız 4 A (20 V kısa devre)

$$i_1 = 4 \text{ A}$$

$i_2$ çevresi (3 Ω ile 1 Ω ortak kollar; bağımlı kaynağa $-$ ucundan girildiği için üreteç):

$$-3i_1 + 6i_2 - 1i_3 - 5i_o' = 0$$

Bu denklem adım adım şöyle kurulur: $3(i_2 - i_1) + 2i_2 + 1(i_2 - i_3) - 5i_o' = 0$; düzenlenince $6i_2 - 3i_1 - i_3 - 5i_o' = 0$.

$i_3$ çevresi (5 Ω ile 1 Ω ortak kollar; bağımlı kaynağa $+$ ucundan girildiği için tüketici):

$$-5i_1 - 1i_2 + 10i_3 + 5i_o' = 0$$

Adım adım: $5(i_3 - i_1) + 1(i_3 - i_2) + 4i_3 + 5i_o' = 0$, yani $10i_3 - 5i_1 - i_2 + 5i_o' = 0$.

5 Ω'dan aşağı akan akım: $i_3 = i_1 - i_o' = 4 - i_o'$. Bu yerine konunca slayttaki iki denklem çıkar:

$$3i_2 - 2i_o' = 8, \qquad i_2 + 5i_o' = 20$$

Çözüm: $i_o' = \dfrac{52}{17}$ A.

### 11.2 Alt devre 2: yalnız 20 V (4 A açık devre)

Sol kol açık devre olduğu için orada çevre akımı tanımlanmaz. $i_4$ (üst) ve $i_5$ (alt) çevreleri:

$$6i_4 - i_5 - 5i_o'' = 0$$
$$-i_4 + 10i_5 - 20 + 5i_o'' = 0$$

20 V'a $-$ ucundan girilip $+$ ucundan çıkıldığı için kaynak üreteçtir ve $-20$ olarak yazılır. 4 A'nın kolu açık olduğundan 5 Ω'dan yalnız $i_5$ geçer ve $i_o''$ bunun tersidir: $i_5 = -i_o''$. Yerine konunca:

$$6i_4 - 4i_o'' = 0, \qquad i_4 + 5i_o'' = -20$$

Çözüm: $i_o'' = -\dfrac{60}{17}$ A.

### 11.3 Toplam

$$i_o = i_o' + i_o'' = \frac{52}{17} - \frac{60}{17} = -\frac{8}{17} \approx -0{,}4706 \text{ A}$$

Alt devre değerleri ve toplam, tam devre üç çevre denklemiyle doğrudan çözülerek python ile doğrulandı.

**Soru:** Bu alt devrelerde polarite nasıl kondu?
**Cevap:** Her çevrede dirençlerin $+/-$ işaretleri o çevrenin akım yönüne göre kondu. Burada yalnız $i_o$ arandığı için direnç gerilimlerinin polaritesinin alt devreler arasında aynı tutulmasına özel olarak dikkat edilmedi. Bir direncin gerilimi (örneğin 5 Ω üzerindeki gerilim) aransaydı, o direncin $+/-$ işaretini iki alt devrede de sabit tutarak denklemleri yazmak gerekirdi. Bulunan akım dirençle çarpılarak o direncin gerilimi de hesaplanabilir.

## 12. Kaynak Dönüşümü (Source Transformation)

### 12.1 Fikir

Seri-paralel birleştirme ve Y-Δ dönüşümü devreleri sadeleştirmeye yarıyordu. Kaynak dönüşümü de bir sadeleştirme aracıdır: akım kaynağını gerilim kaynağına, gerilim kaynağını akım kaynağına çevirerek devre daha sade bir biçime getirilir. Bu araçların temelinde eşdeğerlik kavramı vardır: eşdeğer devre, $v$-$i$ karakteristiği asıl devreyle aynı olan devredir (ekrandan, 01:30:00). Sadeleştirmenin sonunda elde bir direnç ve bir gerilim ya da akım kaynağından oluşan basit bir devre kalır; bu basit devrenin çıkışları karmaşık devrenin çıkışlarıyla aynı olmak zorundadır.

Bir gerilim kaynağı ve ona seri bir direnç, $I = V/R$ akımını verir. Aynı şey, bu akımı veren bir akım kaynağı ve ona paralel aynı değerde bir direnç olarak da gösterilebilir; paralel direnç üzerinde oluşan gerilim, gerilim kaynağının gerilimidir. Yani:

$$v_s = i_s R$$

Seri dirençli gerilim kaynağı ile aynı değerde paralel dirençli akım kaynağı birbirine dönüştürülebilir. Bağımlı kaynaklarda da dönüşüm yapılabilir, ama bu kısım ileride ele alınacak.

### 12.2 İdeal ve gerçek kaynaklar

İdeal gerilim kaynağının iç direnci yoktur. Gerçek gerilim kaynağının içinde bir $R_s$ iç direnci vardır; bu direnç kaynağa seri bir direnç gibi modellenir. Kaynağa bir $R_L$ yükü bağlandığında $R_s$ ile $R_L$ bir gerilim bölücü oluşturur ve yüke düşen gerilim

$$V_L = V_s \frac{R_L}{R_L + R_s}$$

olur. Bu yüzden örneğin 10 V'luk gerçek bir kaynak yükü tam 10 V ile beslemez; iç direnç ne kadar küçük olursa olsun, gerilimin bir kısmı $R_s$ üzerinde kalır.

İdeal akım kaynağının da iç direnci yoktur ve devrenin geri kalanını beslemek için gereken her gerilimi üretebilir. Gerçek akım kaynağı, ideal akım kaynağı ile ona paralel bir direnç olarak modellenir; bu da üretebileceği en büyük gerilimi ve akımı sınırlar (ekrandan, 01:35:00). Bir yük bağlandığında kaynak akımının tamamı yüke gitmez; bir kısmı paralel iç direnç üzerinden geçer. Bu, bir akım bölücü gibi çalışır.

Hoca ideal ve gerçek kaynaklarla ilgili slaytların ayrıntısını bir sonraki derse bıraktı ve yalnız bir kaynak dönüşümü örneğini çözdü.

### 12.3 Kaynak dönüşümü örneği

Devre (ekrandan, 01:40:00): sol kolda 4 Ω, yanında aşağı yönlü 3 A akım kaynağı; üst hatta 2 Ω ve 3 Ω; ortada 8 Ω (üzerindeki gerilim $v_o$, üstte $+$); en sağda 12 V gerilim kaynağı (üstte $+$). İstenen: kaynak dönüşümüyle $v_o$.

Kural: bir akım kaynağına paralel bir direnç varsa ve aradaki paralelliği bozan bir eleman yoksa, bu ikili bir gerilim kaynağı ile seri dirence çevrilebilir.

- 3 A ‖ 4 Ω → $3 \times 4 = 12$ V gerilim kaynağı ile seri 4 Ω. Akım kaynağının oku aşağı doğru olduğu için yeni gerilim kaynağının $+$ ucu altta yazılır.
- 4 Ω ile üst hattaki 2 Ω seri olur: 6 Ω.
- 12 V ile seri 6 Ω → $12/6 = 2$ A akım kaynağı (aşağı yönlü) ile paralel 6 Ω.
- Sağdaki 12 V ile seri 3 Ω → $12/3 = 4$ A akım kaynağı (yukarı yönlü) ile paralel 3 Ω.
- 2 A aşağı ve 4 A yukarı yönlü kaynaklar paraleldir; tek bir 2 A yukarı yönlü kaynak olarak yazılabilir.
- 6 Ω ‖ 3 Ω: $\dfrac{1}{1/6 + 1/3} = 2$ Ω.

Sonuçta 2 A'lik kaynak 2 Ω ile 8 Ω arasında paylaşılır. Akım bölücü:

$$i = \frac{2}{2 + 8}(2) = 0{,}4 \text{ A}$$

$$v_o = 8i = 8 \times 0{,}4 = 3{,}2 \text{ V}$$

Sonuç, asıl devre düğüm analiziyle çözülerek python ile doğrulandı.

> **Ek bilgi (derste anlatılmadı):** Kaynak dönüşümü yalnız dönüştürülen ikilinin uçlarından bakan dış devre için eşdeğerdir. Dönüştürülen direncin kendi akımı ya da gücü dönüşümden sonra genellikle aynı değildir; bu yüzden aranan büyüklük ($v_o$ gibi) dönüştürülen parçanın içinde olmamalıdır.

## Örnek Sorular

**1. (ekrandan, 00:40:00)** Sol çevrede 6 Ω, 2 Ω ($v_x$) ve ortak kolda 4 Ω ile $v_s$; sağ çevrede 8 Ω, 4 Ω ve $3v_x$ bağımlı gerilim kaynağı bulunan devrede $v_s = 12$ V ve $v_s = 24$ V için $I_o$'yu bulun.

> **Çözüm:** $12i_1 - 4i_2 + v_s = 0$, $-10i_1 + 16i_2 - v_s = 0$ ($v_x = 2i_1$). Toplanınca $i_1 = -6i_2$, yerine konunca $i_2 = v_s/76$. $I_o = i_2$: 12 V için $\approx 0{,}158$ A, 24 V için $\approx 0{,}316$ A.

**2. (ekrandan, 00:55:00)** $I_s = 15$ A kaynaklı merdiven devresinde (üst hatta 6 Ω, 2 Ω, 3 Ω; toprağa 7 Ω, 4 Ω, 5 Ω) $I_o = 1$ A varsayıp doğrusallıkla $I_o$'nun gerçek değerini bulun.

> **Çözüm:** Varsayımla $V_1 = 8$ V, $I_1 = 2$ A, $I_2 = 3$ A, $V_2 = 14$ V, $I_3 = 2$ A, $I_4 = 5$ A. Gerçek kaynak 15 A, yani 3 kat. $I_o = 3$ A.

**3. (ekrandan, 00:35:00)** 10 Ω, 5 V gerilim kaynağı ve 2 A akım kaynağının paralel bağlandığı devrede 10 Ω'dan geçen $I$'yı süperpozisyonla bulun.

> **Çözüm:** Yalnız 5 V: $I_1 = 0{,}5$ A. Yalnız 2 A (5 V kısa devre): $I_2 = 0$. $I = 0{,}5$ A.

**4. (ekrandan, 01:00:00)** 3 V, $R_1 = 50$ Ω, $R_3 = 20$ Ω, $R_2 = 30$ Ω, 2 A ve 1 A kaynaklı devrede süperpozisyonla direnç akım ve gerilimlerini bulun.

> **Çözüm:** Alt devre 1: $I_1 = I_3 = 0{,}0429$ A, $V_1 = 2{,}14$ V, $V_3 = 0{,}857$ V. Alt devre 2: $V_3 = -14{,}3$ V, $I_3 = -0{,}714$ A, $V_1 = 14{,}3$ V, $V_2 = -30$ V, $I_1 = 0{,}286$ A. Alt devre 3: $V_2 = 60$ V, $I_1 = I_3 = 0$. Toplam örneğin $V_3 \approx -13{,}4$ V, $I_3 \approx -0{,}671$ A, $V_2 = 30$ V.

**5. (ekrandan, 01:15:00)** 6 V kaynak, seri 8 Ω, ortada 4 Ω ve 3 A akım kaynağından oluşan devrede süperpozisyonla $v$'yi bulun.

> **Çözüm:** Yalnız 3 A: $v_1 = 8$ V. Yalnız 6 V: $v_2 = 2$ V. $v = 10$ V.

**6. (ekrandan, 01:20:00)** 4 A ve 20 V bağımsız kaynakları ile $5i_o$ bağımlı gerilim kaynağı bulunan devrede süperpozisyonla $i_o$'yu bulun.

> **Çözüm:** $i_o' = 52/17$ A (20 V kısa devre), $i_o'' = -60/17$ A (4 A açık devre). $i_o = -8/17 \approx -0{,}4706$ A.

**7. (ekrandan, 01:40:00)** 4 Ω ‖ 3 A, üst hatta 2 Ω ve 3 Ω, ortada 8 Ω ($v_o$) ve sağda 12 V bulunan devrede kaynak dönüşümüyle $v_o$'yu bulun.

> **Çözüm:** Dönüşümlerle net 2 A kaynak, 2 Ω ‖ 8 Ω kalır. $i = 0{,}4$ A, $v_o = 3{,}2$ V.

## Dersin Toparlaması

Bu derste doğrusallığın iki özelliği, ölçekleme ve toplamsallık, devre analizi açısından ele alındı. Ohm yasasının doğrusal, gücün ise doğrusal olmadığı; direnç, kondansatör, bobin ve bağımsız kaynakların doğrusal, diyot ve transistörün doğrusal olmadığı görüldü. Doğrusallık iki biçimde kullanıldı: çıkış için bir değer varsayıp kaynakla oranlayarak gerçek değeri bulma (orantı yöntemi) ve süperpozisyon. Süperpozisyonda her bağımsız kaynak için ayrı bir alt devre çözülür; gerilim kaynakları kısa devre, akım kaynakları açık devre yapılır, bağımlı kaynaklar devrede kalır ve polariteler bütün alt devrelerde sabit tutulur. Sonuçlar cebirsel olarak toplanır.

Dersin sonunda kaynak dönüşümüne giriş yapıldı: seri dirençli gerilim kaynağı ile paralel dirençli akım kaynağının birbirine eşdeğer olduğu ve bu dönüşümle devrenin adım adım sadeleştirilebildiği bir örnekle gösterildi. İdeal ve gerçek kaynaklar ile kaynak dönüşümünün ayrıntıları, ardından da bu fikre dayanan Thevenin ve Norton eşdeğerleri bir sonraki derste işlenecek. Hoca, ilerideki bütün konularda KVL ve KCL denklemlerinin kurulacağını, bu yüzden slaytlardaki soruların kâğıt üzerinde çözülerek çalışılması gerektiğini vurguladı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
