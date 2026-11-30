# Ders 23 Genişletilmiş Notu: FET Kutuplama Devreleri: Sabit, Öz ve Gerilim Bölücülü Kutuplama, D-tipi ve E-tipi MOSFET

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. FET'lerin tekrarı ve dersin planı
- 2. Temel akım bağıntıları
- 3. Transfer eğrisi
- 4. Sabit kutuplama (fixed-bias)
- 5. Öz kutuplama (self-bias)
- 6. Gerilim bölücülü kutuplama
- 7. D-tipi MOSFET kutuplama örneği
- 8. E-tipi MOSFET kutuplama devreleri
- 9. P kanallı FET'ler
- 10. Özet tablo ve uygulamalar
- 11. Dönem konularının toparlanması
- Örnek Sorular
- Dersin Toparlaması

## 1. FET'lerin tekrarı ve dersin planı

Bu ders, bir önceki derste anlatılan alan etkili transistörlerin (FET, field effect transistor) bağlantı ve kutuplama şemalarına ayrıldı. Hoca önce BJT ile FET arasındaki temel farkı hatırlattı. BJT'de taban akımı $I_B$ değiştirilerek kolektör ile emetör arasındaki akım kontrol edilir; yani BJT akım kontrollü bir elemandır. FET'te ise kontrol büyüklüğü akım değil gerilimdir: kapı (gate) ile kaynak (source) arasındaki potansiyel farkı $V_{GS}$, savak (drain) ile kaynak arasından akan $I_D$ akımını belirler.

Önceki derste FET'in iç yapısı ile JFET, D-tipi (azaltmalı, depletion) MOSFET ve E-tipi (artırmalı, enhancement) MOSFET türleri işlenmişti. Hoca, N kanallı bir JFET'te kapının P tipi olduğunu, bu yüzden kapı-kaynak birleşiminin ters kutuplanması, yani $V_{GS}$'nin negatif verilmesi gerektiğini tekrarladı. JFET ve D-tipi için bu ters kutuplama gereklidir; D-tipi MOSFET pozitif $V_{GS}$ ile de çalışabilir, E-tipi ise yalnız "doğru" yönlü $V_{GS}$ ile iletime geçer.

> **Ders sonrası not:** Hoca kısıklama (pinch-off) noktasını "$V_{GS}$'nin, $I_D$'nin $I_{DSS}$'ye eşit olduğu değeri" diye hatırlattı. Doğrusu: $V_{GS} = V_P$ (kısıklama gerilimi) olduğunda $I_D = 0$ olur; $I_D = I_{DSS}$ ise $V_{GS} = 0$ noktasında görülür.

Dersin planı slayttaki listeyle verildi (ekrandan, 00:05:00):

- JFET kutuplama devreleri: sabit kutuplama (fixed-bias), öz kutuplama (self-bias), gerilim bölücülü kutuplama (voltage-divider bias).
- D-tipi MOSFET kutuplama devreleri: öz kutuplama, gerilim bölücülü kutuplama.
- E-tipi MOSFET kutuplama devreleri: geri beslemeli yapı (feedback configuration), gerilim bölücülü kutuplama.

Hoca sabit kutuplamanın yalnız JFET için geçerli olduğunu, öz kutuplamanın JFET ile D-tipi için ortak bir çözüm sunduğunu, E-tipi MOSFET'te ise kapıya savaktan geri besleme yapılan ayrı bir yapı bulunduğunu söyledi.

## 2. Temel akım bağıntıları

Slayttaki temel bağıntılar şunlardır (ekrandan, 00:15:00):

- Bütün FET'ler için: $I_G \cong 0\ \text{A}$ ve $I_D = I_S$.
- JFET ve D-tipi MOSFET için: $I_D = I_{DSS}\left(1 - \dfrac{V_{GS}}{V_P}\right)^2$.
- E-tipi MOSFET için: $I_D = k\,(V_{GS} - V_T)^2$.

Hoca kapı akımının sıfır kabul edilmesini bir örnekle açıkladı. Kapıya bir direnç üzerinden bağlanan bir düğümde, dirence gelen akım $I_1$ ve devam eden akım $I_2$ ise, kapıya hiç akım kaçmadığı için $I_1 = I_2$ yazılır. Bu, op-amp girişine akım girmediği kabulüne benzer. BJT'de $I_B$ mikroamper düzeyinde küçük olsa da $I_C = \beta I_B$ bağıntısı nedeniyle hesaba katılıyordu; FET'te ise kapı akımından hiç söz edilmez, çünkü eleman gerilimle çalışır. Bunun sonucu olarak soru çözümlerinde $I_D = I_S$ alınır.

> **Hocanın vurgusu:** Kapı akımı her zaman sıfırdır; bunu hiçbir zaman unutmayın. Soru çözümünde $I_D$ doğrudan $I_S$'ye eşit alınır.

## 3. Transfer eğrisi

$I_{DSS}$, $V_{GS} = 0$ iken akan savak akımıdır. $I_{DSS}$ ile $V_P$ elemanın karakteristiğinden (veri sayfasından) gelir; o JFET'i ya da MOSFET'i tanımlayan iki parametredir. Bu iki değerle Shockley denkleminde birkaç $V_{GS}$ denenerek elemanın transfer eğrisi ($I_D$-$V_{GS}$ eğrisi) çizilir.

### 3.1 Sözlü örnek

Hoca, $I_{DSS} = 8$ mA ve $V_P = -3$ V olan N kanallı bir JFET'i örnek verdi. $V_P$'nin negatif olmasının nedeni, N kanallıda kapının P tipi olması ve $V_{GS}$'nin negatif verilmesidir. $V_{GS} = V_P/2 = -1{,}5$ V seçilirse:

$$I_D = 8\left(1 - \frac{-1{,}5}{-3}\right)^2 = 8\cdot\left(\frac{1}{2}\right)^2 = \frac{8}{4} = 2\ \text{mA}$$

Yani $V_{GS}$, $V_P$'nin yarısı olduğunda akım $I_{DSS}$'nin dörtte biri olur; hoca bunun standart bir sonuç olduğunu söyledi.

> **Ders sonrası not:** Hoca $V_{GS} = V_P/4$ için oranın "herhalde yüzde 33" olduğunu tahmin etti. Doğrusu $\left(1 - \tfrac{1}{4}\right)^2 = \tfrac{9}{16} \approx 0{,}56$'dır; bu örnekte $I_D = 8 \cdot 9/16 = 4{,}5$ mA olur (python ile doğrulandı).

### 3.2 D-tipi ve E-tipi eğrileri

JFET'in eğrisi $V_{GS} = V_P$'de sıfırdan başlar ve $V_{GS} = 0$'da $I_{DSS}$'ye ulaşır. D-tipi MOSFET'te eğri pozitif $V_{GS}$ bölgesine de devam eder ve $I_D$, $I_{DSS}$'yi aşar. Negatif $V_{GS}$ kısmı azaltma (depletion) modu, pozitif kısmı artırma (enhancement) modudur.

E-tipi MOSFET yalnız artırma modunda çalışır. $V_{GS}$, eşik gerilimi $V_T$'yi (threshold) geçene kadar $I_D = 0$'dır; geçtikten sonra $I_D = k(V_{GS} - V_T)^2$ olur. $V_T$ de veri sayfasında verilir.

Hoca önemli bir ayrımın altını çizdi: bu eğri elemanın "boş" haldeki karakteristiğidir. Devreye dirençler ve kaynaklar bağlandığında oluşan $I_D$ akımı bu eğri üzerinde herhangi bir nokta değildir; devrenin bağlantısından çıkan bir doğrunun eğriyi kestiği noktadır. Bütün kutuplama analizleri bu iki çizginin kesişimi üzerinden yapılır.

## 4. Sabit kutuplama (fixed-bias)

### 4.1 Devre

Slayttaki devre (ekrandan, 00:20:00):

| Eleman | Bağlantı |
|---|---|
| $V_{DD}$ | Üst besleme; $R_D$ üzerinden savağa (D) |
| $R_D$ | $V_{DD}$ ile savak arasında, üzerinden $I_D$ aşağı akar |
| N kanallı JFET | Savak üstte, kaynak (S) altta, kapı (G) solda |
| Kaynak (S) | Doğrudan toprakta |
| $V_{GG}$ | Kapı ile toprak arasında; eksi ucu kapı tarafında, artı ucu toprak tarafında |

Slayttaki denklemler:

- $V_{DS} = V_{DD} - I_D R_D$
- $V_S = 0\ \text{V}$
- $V_C = V_{DS}$ (slaytta böyle yazılı)
- $V_{GS} = -V_{GG}$

Hoca, okun her zaman N tarafını gösterdiğini, bu sembolde kanalın N, kapının P olduğunu, bu yüzden elemanı çalıştırmak için kapı-kaynak arasının ters kutuplandığını anlattı. Kapı devresinde direnç olmadığı için kapı-kaynak çevresinde KVL yazıldığında $V_{GG}$, $V_{GS}$ üzerine eksi işaretle yansır: $V_{GS} = -V_{GG}$. Kapı tarafında bir direnç olsaydı, $I_G = 0$ olduğu için o dirençte de gerilim düşmeyecekti.

Kaynak toprağa bağlı olduğundan $V_S = 0$'dır; savak gerilimi $V_D = V_{DD} - I_D R_D$ ve $V_S = 0$ olduğundan $V_D = V_{DS}$'dir. Hoca slayttaki "$V_C$" ifadesinin bir karışıklık olduğunu, kolektör değil savak (drain) olması gerektiğini, yani $V_D = V_{DS}$ yazılması gerektiğini belirtti.

### 4.2 Grafik yorum

Sabit kutuplamada $V_{GS}$ akımdan bağımsızdır, $-V_{GG}$'ye sabitlenir. Grafikte bu, $V_{GS} = -V_{GG}$ noktasından geçen dikey bir doğrudur; transfer eğrisini kestiği yer $I_{DQ}$'dur.

## 5. Öz kutuplama (self-bias)

### 5.1 Devre ve denklem

Öz kutuplamada kapı devresinde sabit bir kaynak yoktur; fark budur (ekrandan, 00:25:00). Devrede $V_{DD}$, $R_D$ üzerinden savağa bağlıdır; kaynak ile toprak arasında $R_S$ vardır; kapı $R_G$ üzerinden toprağa bağlıdır; giriş $V_i$, $C_1$ ile kapıya, çıkış $V_o$, $C_2$ ile savaktan alınır.

Kapı akımı sıfır olduğu için $R_G$ üzerinde gerilim düşmez ve kapı 0 V'tadır. Savaktan gelen $I_D$, $I_S$ olarak $R_S$'den geçer ve kaynak ucunu $I_D R_S$ kadar yükseltir. Toprak, kapı ve kaynak arasında KVL yazılırsa:

$$0 + V_{GS} + I_D R_S = 0 \quad\Rightarrow\quad V_{GS} = -I_D R_S$$

### 5.2 Q noktasının bulunması

Slayttaki adımlar:

- $I_{DSS}$'den küçük bir $I_D$ seçip $R_S$ değeriyle $V_{GS}$'yi hesapla.
- $I_D$ ve $V_{GS}$ ile belirlenen noktayı işaretle; eksenlerin orijininden bu noktaya bir doğru çiz.
- Transfer eğrisini $I_{DSS}$, $V_P$ ($V_P = V_{GS(off)}$, veri sayfasında) ve $I_D = I_{DSS}/4$, $I_D = I_{DSS}/2$ gibi birkaç noktayla çiz.

$V_{GS} = -I_D R_S$ denkleminde $I_D = 0$ iken $V_{GS} = 0$ olduğu için doğru orijinden başlar. Doğrunun transfer eğrisini kestiği nokta Q noktasıdır. Hoca burada bir kez daha $R_S$'nin elemanın karakteristiğinde bulunmayan, devre tasarımına ait bir parametre olduğunu vurguladı.

Q noktasındaki akım $I_{DQ}$ bulunduktan sonra diğer gerilimler hesaplanır (ekrandan, 00:25:00):

$$V_{DS} = V_{DD} - I_D(R_S + R_D), \qquad V_S = I_D R_S, \qquad V_D = V_{DS} + V_S = V_{DD} - V_{R_D}$$

$V_{DS}$ hesabında $R_S$ ve $R_D$ toplanır, çünkü $I_S = I_D$'dir ve aynı akım iki dirençten de geçer.

> **Hocanın vurgusu:** Bu hesaplarda transfer eğrisi üzerindeki herhangi bir $I_D$ değil, devre doğrusunun eğriyi kestiği $I_{DQ}$ kullanılır.

## 6. Gerilim bölücülü kutuplama

### 6.1 Devre

Slayttaki devrede (ekrandan, 00:30:00) $R_1$, $V_{DD}$ ile kapı düğümü arasında, $R_2$ kapı düğümü ile toprak arasındadır. $R_D$ savak tarafında, $R_S$ kaynak ile toprak arasındadır. Slaytın sol tarafında kapı devresi ayrıca çizilmiştir: $V_G$, $R_2$ üzerindeki gerilimdir.

### 6.2 Denklemler

Kapıdan akım geçmediği için $R_1$ ile $R_2$ yüksüz bir gerilim bölücüdür:

$$V_G = \frac{R_2 V_{DD}}{R_1 + R_2}$$

Aynı nedenle iki dirençten aynı akım geçer: $I_1 = I_2 = \dfrac{V_{DD}}{R_1 + R_2}$. Hoca sınavda $R_1$, $R_2$ üzerindeki gerilimlerin ya da bu akımların da sorulabileceğini söyledi.

Kapı-kaynak çevresinde KVL yazılır (hoca slayta $V_G + V_{GS} + I_D R_S = 0$ biçiminde yazdı ve $V_G$'nin yönünü işaretleyip sonuca geçti):

$$V_{GS} = V_G - I_D R_S$$

> **Ders sonrası not:** Hoca N kanallı devrede "$V_G$'nin zaten negatif" olduğunu söyledi. Oysa $V_G$, pozitif $V_{DD}$'den bölücüyle elde edildiği için pozitiftir. Negatif olabilen büyüklük $V_{GS}$'dir: $I_D R_S$ terimi $V_G$'den büyük olduğunda $V_{GS}$ negatife geçer. Doğru denklem slayttaki gibi $V_{GS} = V_G - I_D R_S$'dir.

### 6.3 Doğrunun çizimi

Öz kutuplamada doğru orijinden geçiyordu. Burada doğrunun iki noktası şöyle bulunur:

- $I_D = 0$ iken $V_{GS} = V_G$ (yatay eksende $V_G$ noktası).
- $V_{GS} = 0$ iken $I_D = V_G / R_S$ (dikey eksende).

Bu iki nokta birleştirilir; doğrunun transfer eğrisini kestiği nokta $I_{DQ}$'dur. Hoca bunu "doğru, $V_G$ kadar ileriye ötelenmiş olur" diye özetledi. Sonra $V_D$, $V_S$ ve $V_{DS}$ yine $I_{DQ}$ ile hesaplanır.

## 7. D-tipi MOSFET kutuplama örneği

D-tipi MOSFET kutuplama devreleri JFET'tekilere benzer; tek fark D-tipinin pozitif $V_{GS}$ ile de çalışabilmesi ve $I_D$'nin $I_{DSS}$'yi aşabilmesidir (ekrandan, 00:35:00). Analizde hiçbir şey değişmez: transfer eğrisi yine Shockley denklemiyle çizilir.

Hoca slayttaki gerilim bölücülü örneği tahtada çözdü. Devre ve sayısal çözüm Örnek Sorular bölümünde adım adım verilmiştir. Özetle: $V_G = 1{,}5$ V, devre doğrusu $V_{GS} = 1{,}5 - 750\,I_D$, doğrunun uçları $(1{,}5\ \text{V};\ 0)$ ve $(0;\ 2\ \text{mA})$. Hoca kaba çizimde kesişimi yaklaşık 2,7 mA okudu, sonra slayttaki düzgün grafikte değerin 3,1 mA olduğunu gösterdi ve hesapların 3,1 mA ile yapılacağını söyledi.

> **Hocanın vurgusu:** Transfer eğrisi ne kadar çok nokta denenerek çizilirse o kadar net olur; sınavda birkaç nokta bularak düzgün çizmeye çalışın.

## 8. E-tipi MOSFET kutuplama devreleri

### 8.1 Geri beslemeli yapı (drain-feedback)

E-tipi MOSFET'te azaltma bölgesi yoktur; eleman artırma bölgesinde çalışır. $V_{GS} < V_T$ iken savak-kaynak arasında akım oluşmaz; N kanallıda $V_T$ pozitiftir. $V_{GS} > V_T$ olduğunda $I_D = k(V_{GS} - V_T)^2$ olur.

Özet tablodaki geri beslemeli yapıda (ekrandan, 00:50:00) $V_{DD}$, $R_D$ üzerinden savağa bağlıdır; $R_F$ savak ile kapı arasındadır; kaynak topraktadır; giriş $C_1$ ile kapıya, çıkış $C_2$ ile savaktan alınır. $R_F$'den akım geçmediği için kapı gerilimi savak gerilimine eşittir:

$$V_{GS} = V_{DS} = V_{DD} - I_D R_D$$

Doğrunun noktaları:

- $I_D = 0$ iken $V_{GS} = V_{DD}$.
- $V_{GS} = 0$ iken $I_D = V_{DD}/R_D$.

Doğrunun $k(V_{GS}-V_T)^2$ eğrisini kestiği nokta $I_{DQ}$'dur. Ardından $V_D = V_{DS} = V_{DD} - I_{DQ} R_D$ bulunur; $V_S = 0$'dır.

### 8.2 Gerilim bölücülü E-MOSFET

Gerilim bölücülü yapıda (ekrandan, 00:50:00) da bir şey değişmez; yalnız transfer eğrisi farklıdır, dolayısıyla kesişim noktası değişir. Önce $V_G = R_2 V_{DD}/(R_1+R_2)$ bulunur, sonra $V_{GS} = V_G - I_D R_S$ doğrusu çizilir. Kesişimden $I_{DQ}$ okunur; $V_{DS} = V_{DD} - I_{DQ}(R_D + R_S)$ ve $V_S = I_{DQ} R_S$ hesaplanır.

Hoca bu denklemlerin ezberlenmemesi gerektiğini söyledi: kapıya bir direnç ya da bir gerilim kaynağı daha bağlanırsa $V_{GS}$ ifadesi değişir. Önemli olan, $I_D = 0$ ve $V_{GS} = 0$ durumlarından iki nokta bulup devre doğrusunu çizebilmektir. Elemanın eğrisi o MOSFET'in karakteristiği, denklemden bulunan noktalar ise o devre bağlantısının karakteristiğidir; kesişim de devrenin çalışma noktasıdır.

> **Ders sonrası not:** Hoca Q noktasını "etkin nokta, coefficient (efficient) noktası" diye adlandırdı. Q, büyük olasılıkla İngilizce *quiescent* (sükunet, DC çalışma) noktasının kısaltmasıdır.

## 9. P kanallı FET'ler

P kanallı elemanlarda tek değişen gerilim yönleridir. N kanallıda kapı P tipi olduğundan negatif $V_{GS}$ ile beslenirken, P kanallıda pozitif $V_{GS}$ ile beslenir. Transfer eğrileri buna göre ters yönde (yatay eksene göre ayna görüntüsü gibi) çizilir; doğru-eğri kesişimi analizi aynen yapılır.

## 10. Özet tablo ve uygulamalar

### 10.1 Özet tablo

Slayttaki özet tablo şu yapıları içerir (ekrandan, 00:45:00 ve 00:50:00):

| Yapı | Eleman | Kapı-kaynak denklemi |
|---|---|---|
| Sabit kutuplama | JFET ya da D-MOSFET | $V_{GS} = -V_{GG}$ |
| Öz kutuplama, $R_S$ köprülenmemiş | JFET ya da D-MOSFET | $V_{GS} = -I_D R_S$ |
| Öz kutuplama, $R_S$ köprülenmiş ($C_S$) | JFET ya da D-MOSFET | $V_{GS} = -I_D R_S$ |
| Gerilim bölücülü kutuplama | JFET ya da D-MOSFET | $V_{GS} = V_G - I_D R_S$ |
| Kaynak izleyici (source-follower) | JFET ya da D-MOSFET | tabloda gösterildi, derste işlenmedi |
| Ortak kapı (common-gate) | JFET ya da D-MOSFET | tabloda gösterildi, derste işlenmedi |
| Savak geri beslemeli (drain-feedback) | E-MOSFET | $V_{GS} = V_{DD} - I_D R_D$ |
| Gerilim bölücülü kutuplama | E-MOSFET | $V_{GS} = V_G - I_D R_S$ |

Sabit kutuplamada tablodaki devrede kapıya $R_G$ de konmuştur; hoca bu dirençten akım geçmediğini, $V_{GS} = -V_{GG}$ olduğunu hatırlattı.

> **Ders sonrası not:** Hoca bu sırada "terslemesine yaptığımız için $V_{GG}$ eşittir $V_{GS}$" dedi. İşaretle birlikte doğrusu $V_{GS} = -V_{GG}$'dir; eşit olan büyüklükleridir.

$R_S$'nin $C_S$ ile köprülenip köprülenmemesi DC analizde fark etmez; hoca bunun AC (küçük işaret) analizde önem kazanacağını belirtti. Öz kutuplama ve sabit kutuplamada doğru orijinden (sabit kutuplamada dikey olarak) başlarken, gerilim bölücülü yapıda $V_G$ kadar ötelenmiş bir noktadan başlar; iki grup arasındaki tek fark budur.

### 10.2 Uygulamalar

Hoca JFET'lerin kullanım alanlarından şunları saydı: voltmetreler, gerilim kontrollü olmalarından dolayı fiber optik devreler ve gecikme röleleri.

## 11. Dönem konularının toparlanması

Dersin sonunda hoca dönem boyunca işlenen konuları tahtaya yazdı (ekrandan, 00:55:00):

- Diyot: tam dalga doğrultucu, kırpıcı (clipper), kenetleyici (clamper); bunların giriş işaretini nasıl değiştirdiği.
- BJT: ortak emetör, ortak kolektör, ortak taban bağlantıları.
- JFET: öz kutuplama, sabit kutuplama, gerilim bölücülü kutuplama.
- D-tipi MOSFET: öz kutuplama, gerilim bölücülü kutuplama.
- E-tipi MOSFET: geri beslemeli yapı, gerilim bölücülü kutuplama.

Hoca, BJT ve JFET çözümlerinin birbirine çok benzediğini, BJT'de yalnız $\beta$ ve $\alpha$ parametreleriyle bir iki formülün eklendiğini, konfigürasyon analizinin ise hepsinde aynı olduğunu söyledi. Sevdiği soru tiplerinden biri, FET ile BJT'nin birleştirildiği devrelerdir: FET'in kontrol ettiği $I_D$ akımı bir BJT'nin taban akımını sürer. Diyot soruları da (doğrultucu, kırpıcı, kenetleyici, zener) sık sorulan konulardandır.

> **Hocanın vurgusu:** Bu kutuplama devrelerini bir simülasyon ortamında kurun; farklı direnç ve gerilim değerleriyle $V_{GS}$'yi ve $I_{DQ}$'yu gözlemleyin, sonra elle hesaplayın. Formülü ezberlemek yerine nasıl çıktığını anlamak daha önemlidir; örneğin sabit kutuplamaya bir direnç eklenirse denklemin nasıl değişeceğini deneyin.

## Örnek Sorular

### Soru 1: D-tipi MOSFET, gerilim bölücülü kutuplama

(ekrandan, 00:35:00 ve 00:40:00)

Devre:

| Eleman | Değer ve bağlantı |
|---|---|
| $V_{DD}$ | 18 V |
| $R_1$ | 110 M$\Omega$; $V_{DD}$ ile kapı düğümü arasında |
| $R_2$ | 10 M$\Omega$; kapı düğümü ile toprak arasında |
| $R_D$ | 1,8 k$\Omega$; $V_{DD}$ ile savak arasında |
| $R_S$ | 750 $\Omega$; kaynak ile toprak arasında |
| N kanallı D-MOSFET | $I_{DSS} = 6$ mA, $V_P = -3$ V |
| Giriş/çıkış | $V_i$ kondansatörle kapıya, $V_o$ kondansatörle savaktan |

İstenen: $V_G$, Q noktası ($I_{DQ}$, $V_{GSQ}$) ve $V_{DS}$.

**Derste verilen çözüm:**

1. Kapı gerilimi (ekranda $18 \times 10 / 120 = 3/2 = 1{,}5$ V):
$$V_G = \frac{10}{110 + 10}\cdot 18 = \frac{180}{120} = 1{,}5\ \text{V}$$
Megaohm birimleri oranda sadeleşir.

2. Devre doğrusu: $V_{GS} = 1{,}5 - I_D \cdot 750$.
   - $I_D = 0$ iken $V_{GS} = 1{,}5$ V.
   - $V_{GS} = 0$ iken $I_D = 1{,}5/750 = 2 \cdot 10^{-3}$ A $= 2$ mA.

3. Transfer eğrisi noktaları ($I_D = 6(1 - V_{GS}/(-3))^2$ mA):
   - $V_{GS} = -3$ V: $I_D = 0$.
   - $V_{GS} = -1$ V: $I_D = 6 \cdot (2/3)^2 = 6 \cdot 4/9 = 8/3 \approx 2{,}67$ mA (ekranda $8/3 = 2{,}6$ yazıldı).
   - $V_{GS} = 0$: $I_D = 6$ mA.

4. Hoca kaba çizimde kesişimi yaklaşık $2{,}7$ mA okudu; slayttaki düzgün grafikte doğrunun eğriyi kestiği nokta $I_{DQ} = 3{,}1$ mA'dir ve hesaplar bu değerle yapılır.

5. $V_{DS} = V_{DD} - I_{DQ}(R_D + R_S) = 18 - 3{,}1\ \text{mA}\cdot(1{,}8\ \text{k}\Omega + 0{,}75\ \text{k}\Omega)$.

> **Ders sonrası not:** Hoca $V_{GS} = -1{,}5$ V ($V_P/2$) için akımı "üçte ikisi, 2 mA" diye işaretledi. Doğrusu $I_D = I_{DSS}/4 = 6/4 = 1{,}5$ mA'dir. Bu kaba çizim, kesişimin 2,7 mA gibi düşük okunmasına yol açmıştır.

> **Çözüm (derste verilmedi):** Doğru ile eğrinin kesişimi python ile sayısal olarak çözüldü: $V_{GSQ} \approx -0{,}84$ V, $I_{DQ} \approx 3{,}12$ mA (slayttaki 3,1 mA ile uyumlu). Buradan $V_{DS} = 18 - 3{,}1 \cdot 2{,}55 \approx 10{,}1$ V, $V_D = 18 - 3{,}1 \cdot 1{,}8 \approx 12{,}4$ V, $V_S = 3{,}1 \cdot 0{,}75 \approx 2{,}3$ V. $V_{GS}$ negatif çıktığı için eleman bu noktada azaltma modunda çalışmaktadır.

### Soru 2: JFET transfer eğrisi noktaları

(derste sözlü, 00:14:53)

$I_{DSS} = 8$ mA, $V_P = -3$ V olan N kanallı bir JFET için $V_{GS} = V_P/2$ ve $V_{GS} = V_P/4$ değerlerinde $I_D$ nedir?

**Derste verilen çözüm:** $V_{GS} = V_P/2 = -1{,}5$ V için $I_D = 8 \cdot (1/2)^2 = 2$ mA.

> **Çözüm (derste verilmedi):** $V_{GS} = V_P/4 = -0{,}75$ V için $I_D = 8 \cdot (3/4)^2 = 8 \cdot 9/16 = 4{,}5$ mA (python ile doğrulandı). Derste bu oran yanlışlıkla yaklaşık yüzde 33 diye tahmin edildi.

### Soru 3: Transistör konfigürasyonu (ara sınav sorusu)

(derste sözlü, 00:57:22)

Ara sınavdaki bir soruda şekildeki transistörün ne tür bir konfigürasyona sahip olduğu soruldu. Devrede 25 V besleme ve tabana bağlı iki direnç bulunuyordu.

<!-- BELİRSİZ: Devre şekli ekranda görünmedi; direnç değerleri altyazıda "4 ve 10, 40 k" diye geçiyor, kesin değerler okunamadı. -->

**Derste verilen cevap:** Gerilim bölücülü kutuplama (voltage-divider) devresidir. Hoca taban gerilimi $V_B$'nin bölücüden bulunacağını söyledi, sayısal çözümü sonraki derse bıraktı.

## Dersin Toparlaması

Bu derste FET'lerin DC kutuplaması grafik yöntemle ele alındı. Her durumda iki çizgi kullanılır: elemanın veri sayfası değerlerinden (JFET ve D-MOSFET için $I_{DSS}$, $V_P$; E-MOSFET için $k$, $V_T$) çizilen transfer eğrisi ve kapı-kaynak çevresindeki KVL'den çıkan devre doğrusu. Sabit kutuplamada doğru $V_{GS} = -V_{GG}$'de dikeydir; öz kutuplamada $V_{GS} = -I_D R_S$ ile orijinden geçer; gerilim bölücülü yapıda $V_{GS} = V_G - I_D R_S$ ile $V_G$ kadar ötelenmiş bir noktadan başlar; E-MOSFET geri beslemeli yapıda $V_{GS} = V_{DD} - I_D R_D$'dir. Kesişim noktası Q noktasıdır ve savak, kaynak ve savak-kaynak gerilimleri bu noktadaki $I_{DQ}$ ile hesaplanır. Bütün bu analizlerin temelinde kapı akımının sıfır olması ve buna bağlı olarak $I_D = I_S$ kabulü vardır.

Dersin sonunda dönem boyunca işlenen konular (diyot devreleri, BJT bağlantıları, JFET ve MOSFET kutuplama devreleri) toparlandı. Bir sonraki derste BJT, JFET ve MOSFET devreleriyle ilgili sayısal soru çözümleri yapılacağı söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
