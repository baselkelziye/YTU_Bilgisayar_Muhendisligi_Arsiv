# Ders 6 Genişletilmiş Notu: Alan Etkili Transistörler (FET): JFET, D-MOSFET ve E-MOSFET

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. BJT'den FET'e Geçiş
- 2. FET ile BJT'nin Karşılaştırılması
- 3. FET Türleri
- 4. JFET'in Yapısı ve Uçları
- 5. JFET'in Çalışması: Depletion Bölgesi ve Pinch-off
- 6. JFET Karakteristikleri ve Shockley Denklemi
- 7. p Kanallı JFET ve JFET Sembolleri
- 8. D-MOSFET (Kanal Ayarlamalı MOSFET)
- 9. E-MOSFET (Kanal Oluşturmalı MOSFET)
- 10. Diğer MOS Yapıları ve Özet Tablo
- Örnek Sorular
- Dersin Toparlaması

## 1. BJT'den FET'e Geçiş

Önceki derslerde bipolar jonksiyon transistör (BJT) görülmüştü. BJT'ler NPN ya da PNP biçiminde iki eklemli (jonksiyonlu) yapılardır. BJT'de bir baz akımı $I_B$ vardır ve transistörün akım geçirmesi, yani iletime (on) ya da kesime (off) geçmesi bu baz akımıyla ayarlanır.

Bu derste farklı bir transistör ailesine geçildi: FET, yani Field Effect Transistor (alan etkili transistör). FET de bir transistördür ve temelde aynı işler için kullanılır: işareti güçlendirmek (yükselteç), 1-0 gibi lojik işlemler için anahtarlama elemanı (switching device) olmak ve empedans uydurma devrelerinde görev almak. Hoca, FET'lere neden "alan etkili" denildiğini yapılarını inceleyerek anlatacağını belirtti.

## 2. FET ile BJT'nin Karşılaştırılması

Slayttaki karşılaştırma şöyledir (ekrandan, 00:05:00):

| | FET | BJT |
|---|---|---|
| Benzerlik | Yükselteç, anahtarlama elemanı, empedans uydurma devreleri | Aynı |
| Kontrol | Gerilim kontrollü | Akım kontrollü |
| Öne çıkan özellik | Daha yüksek giriş empedansı | Daha yüksek kazanç |
| Sıcaklık | Sıcaklık değişimlerine daha az duyarlı | Daha duyarlı |
| Entegre devre | Entegre devrelere daha kolay yerleştirilir | |
| Statik elektrik | Statik elektriğe daha duyarlı | Daha az duyarlı |

> **Hocanın vurgusu:** En çok bilinmesi gereken fark şudur: BJT'ler akım kontrollü, FET'ler gerilim kontrollü elemanlardır.

BJT'de $I_C = \beta I_B$ ilişkisi vardı; $I_B$ akımı yoksa $I_C$ de akmıyordu. Yani bir giriş akımı, $\beta$ katsayısıyla yükseltilmiş bir çıkış akımını kontrol ediyordu. FET'te ise kontrol bir gerilimle, gate ile source arasındaki $V_{GS}$ ile yapılır.

Giriş direncinin (giriş empedansının) yüksek olması, FET'in kendisini besleyen önceki devreden daha iyi "soyutlayabilmesi", onu yüklememesi demektir. BJT ise yükseltme yaparken daha büyük kazanç katsayılarına sahiptir. FET'in sıcaklık değişimlerinden az etkilenmesi, daha kararlı devreler kurmayı sağlar.

> **Ders sonrası not:** Hoca anlatırken BJT'lerin entegre devrelere daha rahat uyarlanabildiğini söyledi. Slayttaki madde ise "FETs ... are more easily integrated on ICs", yani FET'lerin entegre devrelere daha kolay yerleştirildiğini söyler. Doğrusu slayttaki ifadedir; bugünkü entegre devrelerin büyük kısmı MOSFET tabanlıdır.

## 3. FET Türleri

FET'ler önce ikiye ayrılır (ekrandan, 00:15:00):

- **JFET (Junction FET):** eklemli FET.
- **MOSFET (Metal-Oxide-Semiconductor FET):** metal oksit yarı iletken FET. Adından anlaşıldığı gibi alan etkisinin oluştuğu kısımda bir metal oksit yapı vardır. MOSFET'ler de kendi içinde ikiye ayrılır:
  - **D-MOSFET (Depletion MOSFET):** kanal ayarlamalı MOSFET.
  - **E-MOSFET (Enhancement MOSFET):** kanal oluşturmalı MOSFET.

Hoca slaydın üstüne D-MOSFET için "kanal ayarlamalı", E-MOSFET için "kanal oluşturmalı" karşılıklarını yazdı. BJT'de olduğu gibi her FET türünün n tipi ve p tipi olmak üzere iki yapısı vardır: n-JFET ve p-JFET, n kanallı ve p kanallı D-MOSFET, n kanallı ve p kanallı E-MOSFET. Derste önce en basit yapı olan JFET, sonra D-MOSFET ve E-MOSFET işlendi.

## 4. JFET'in Yapısı ve Uçları

### 4.1 Silindir benzetmesi

Hoca JFET yapısını bir silindir üzerinden anlattı. n kanallı JFET'te silindirin kendisi (ana gövde) n tipi malzemedir. Bu silindirin etrafına belli bir derinliğe kadar bir kuşak gibi p tipi malzeme geçirilmiştir. Ana malzemenin tipi neyse JFET'in tipi de odur: ana malzeme n tipiyse n-JFET, p tipiyse (ve kuşak n tipiyse) p-JFET olur.

Slayttaki kesit şöyledir (ekrandan, 00:20:00):

```text
                 Drain (D)
                    |
          +---------=---------+   <- ohmik kontak
          |                   |
  Gate ---+--[p]    n    [p]--+
  (G)     |   (iki yanda p bölgesi, çevresinde
          |    depletion bölgesi)  |
          +---------=---------+   <- ohmik kontak
                    |
                 Source (S)
```

- Drain (D) ve source (S) n kanala ohmik kontaklarla bağlıdır.
- Gate (G), iki yandaki p tipi malzemeye bağlıdır (iki p bölgesi birbirine bağlı).
- p bölgelerinin çevresindeki gri alan depletion (fakirleşmiş) bölgedir.

### 4.2 Uç adları

FET'ler de üç bacaklı elemanlardır, ama uç adları BJT'ye göre değişir:

| BJT | FET | Anlamı |
|---|---|---|
| Baz | Gate (G) | Kapı |
| Kolektör | Drain (D) | Akaç / gider |
| Emetör | Source (S) | Kaynak |

Hoca bu adları bir su benzetmesiyle açıkladı: source, suyun (elektronların) geldiği kaynaktır; BJT'deki karşılığı "yayıcı" anlamındaki emetördür. Drain, gider anlamındadır; BJT'deki karşılığı "toplayıcı" anlamındaki kolektördür. Gate kapıdır; kaynaktan gelen akışın debisini ayarlar. Yani devrede elektronların akışı gate ile source arasındaki gerilimle ayarlanır.

### 4.3 Akımlar

FET'te kontrol gate-source gerilimi $V_{GS}$ ile yapılır ve bu gerilim drain'den source'a giden $I_D$ akımını belirler. BJT'de $I_C \approx I_E$ diye yaklaşık bir eşitlik vardı. FET'te ise gate'ten akım akmadığı için ana koldaki akım tektir:

$$I_D = I_S$$

Bu eşitlik yaklaşık değil, tamdır.

## 5. JFET'in Çalışması: Depletion Bölgesi ve Pinch-off

### 5.1 Üç durum

Hoca JFET'in çalışmasını üç durum üzerinden ele aldı: $V_{GS} = 0$, $V_{GS} < 0$ ve $V_{GS} > 0$.

### 5.2 $V_{GS} = 0$: kanal açık

p ve n tipi malzeme birleştiğinde aralarında mutlaka bir depletion bölgesi oluşur (diyot konusundan hatırlanan geçiş bölgesi). Slayttaki gri alanlar bu bölgedir. $V_{GS} = 0$ iken gate ile source arasında gerilim farkı yoktur; depletion bölgeleri arasında açık bir n kanalı kalır ve akım drain'den source'a rahatça akar. Elektronlar source'tan drain'e doğru hareket eder; akımın yönü elektronların tersi olduğundan akım drain'den source'a akar. Source adının "kaynak" olması da elektronların buradan çıkmasındandır. Bu durumda en büyük akım akar; bu akıma $I_{DSS}$ denir.

### 5.3 Gerilimle depletion bölgesinin ayarlanması

Gate-source arasına gerilim uygulandıkça depletion bölgesi büyür ve kanaldan akım geçmesi zorlaşır. Sonunda iki taraftaki depletion bölgeleri birbirine yapışır ve akım tamamen kesilir. Yani depletion bölgesi genişletilip daraltılarak $I_D$ (ya da $I_S$) miktarı ayarlanır.

> **Hocanın vurgusu:** Bu elemana "alan etkili" denmesinin nedeni şudur: gate'ten herhangi bir akım gönderilmez. Yalnızca gate ile source arasına bir gerilim uygulanarak, yani bir elektrik alanı oluşturularak depletion bölgesi değiştirilir ve akımın miktarı böyle belirlenir. BJT'de ise akım, $I_B$'nin $\beta$ katı olarak, bir akımla kontrol ediliyordu.

### 5.4 Negatif $V_{GS}$ ve pinch-off

n kanallı JFET'te gate'e source'a göre negatif gerilim verildikçe depletion bölgesi genişler, kanal daralır ve $I_D$ azalır. Belli bir negatif gerilimde iki depletion bölgesi tam olarak birleşir; kanal kapanır ve $I_D$ sıfıra iner.

Hoca "pinch off" kavramını bir benzetmeyle anlattı: başparmakla işaret parmağının uçlarını birbirine değdirmek, bir tutam ya da bir çimdik almak gibi. İngilizcede bu harekete "pinch" denir. Depletion bölgeleri birbirine değip kanal kapandığında oluşan gerilime **pinch-off gerilimi** $V_P$ denir. Slaytta bu gerilim $V_{GS(\text{off})}$ diye de anılır (ekrandan, 00:30:00).

n-JFET pozitif $V_{GS}$ bölgesinde çalıştırılmaz. Çalışma aralığı $V_P \le V_{GS} \le 0$'dır; bu aralıkta istenilen miktarda akım elde edilir.

> **Ders sonrası not:** Hoca anlatımın bir yerinde n-JFET'e pozitif $V_{GS}$ uygulanırsa depletion bölgesinin genişleyip kanalı kapatacağını, negatif $V_{GS}$'de ise depletion bölgesinin daralıp kanalın açılacağını söyledi; hemen ardından doğru biçimde negatif gerilim arttıkça kanalın kapandığını ve pinch-off'a gelindiğini anlattı. Doğrusu: n-JFET'te negatif $V_{GS}$ gate (p) ile kanal (n) arasındaki eklemi ters kutuplar, depletion bölgesini genişletir ve kanalı daraltır. Pozitif $V_{GS}$ bu eklemi doğru kutuplar ve gate akımına yol açacağından kullanılmaz.

## 6. JFET Karakteristikleri ve Shockley Denklemi

### 6.1 Transfer eğrisi

BJT'de $V_{CE}$-$I_C$ grafiği çiziliyordu. JFET'te ana değişken $V_{GS}$'dir ve $I_D$-$V_{GS}$ grafiği (transfer, aktarım eğrisi) çizilir. n-JFET için hocanın çizdiği eğri şöyledir (ekrandan, 00:35:00 karesindeki çizimin n kanal karşılığı):

- $V_{GS} = 0$'da eğri en yüksek değerine, $I_{DSS}$'ye ulaşır.
- $V_{GS}$ negatife gittikçe $I_D$ azalır.
- $V_{GS} = V_P$'de $I_D = 0$ olur.
- Pozitif $V_{GS}$ tarafı kullanılmaz.

Eğrideki her nokta Shockley denklemiyle hesaplanır:

$$I_D = I_{DSS}\left(1 - \frac{V_{GS}}{V_P}\right)^2$$

Burada $I_{DSS}$ ve $V_P$ transistöre özgü sabitlerdir (katalogda verilir), $V_{GS}$ ise gate ile source arasına uygulanan gerilimdir. İki uç nokta denklemden hemen görülür:

- $V_{GS} = 0 \Rightarrow I_D = I_{DSS}$.
- $V_{GS} = V_P \Rightarrow \left(1 - 1\right)^2 = 0 \Rightarrow I_D = 0$.

Ana koldan, yani drain'den source'a geçen akım, transistörü iletimde tuttuğumuz çalışma akımıdır ve $V_{GS}$ ile belirlenir. FET'lere bu yüzden gerilim kontrollü eleman denir.

> **Ders sonrası not:** Hoca transfer eğrisindeki azalmayı "eksponansiyel" diye nitelendirdi. Shockley denklemi $V_{GS}$'ye göre karesel (parabolik) bir ilişkidir, üstel değildir.

### 6.2 Çıkış karakteristiği

Slaytta n-JFET'in $I_D$-$V_{DS}$ eğrileri farklı $V_{GS}$ değerleri için verilmiştir (ekrandan, 00:30:00). Eğriden okunan değerler:

- $I_{DSS} = 8$ mA ($V_{GS} = 0$ V eğrisi).
- $V_{GS} = -1$ V eğrisi yaklaşık $4{,}5$ mA'da, $V_{GS} = -2$ V eğrisi $2$ mA'da, $V_{GS} = -3$ V eğrisi yaklaşık $0{,}5$ mA'da doyar.
- $V_{GS} = -4\text{ V} = V_P$ çizgisi sıfıra yakındır.
- Eğrilerin solunda ohmik bölge, pinch-off değerlerinin geometrik yerinin (kesikli çizgi) sağında doyma bölgesi vardır. $V_{GS} = 0$ için pinch-off, $V_{DS}$ ekseninde $|V_P|$ civarındadır.

Slayttaki maddeler: $V_{GS}$ negatifleştikçe JFET daha düşük bir gerilimde pinch-off'a girer; $V_{DS}$ artsa bile $I_D < I_{DSS}$ kalır; sonunda $I_D$ sıfıra iner ve bu andaki $V_{GS}$ değerine $V_P$ ya da $V_{GS(\text{off})}$ denir. Ayrıca çok yüksek $V_{DS}$ değerlerinde ($V_{DS} > V_{DS\max}$) JFET kırılmaya girer ve $I_D$ kontrolsüz artar.

Bu doyma değerleri Shockley denklemiyle tutarlıdır ($I_{DSS} = 8$ mA, $V_P = -4$ V; python ile kontrol edildi):

| $V_{GS}$ (V) | $1 - V_{GS}/V_P$ | $I_D$ (mA) |
|---|---|---|
| 0 | 1 | 8 |
| −1 | 0,75 | 4,5 |
| −2 | 0,5 | 2 |
| −3 | 0,25 | 0,5 |
| −4 | 0 | 0 |

### 6.3 Eğri çizimi için yardımcı noktalar

Dersin sonundaki özet slaytta transfer eğrisi üzerinde iki yardımcı nokta işaretlidir (ekrandan, 01:05:00):

- $V_{GS} = V_P/2 \Rightarrow I_D = I_{DSS}(1 - 0{,}5)^2 = I_{DSS}/4$.
- $V_{GS} = 0{,}3V_P \Rightarrow I_D = I_{DSS}(0{,}7)^2 = 0{,}49\,I_{DSS} \approx I_{DSS}/2$.

Bu iki nokta ve uç noktalar ($V_P$'de sıfır, $0$'da $I_{DSS}$) bilindiğinde eğri elle kolayca çizilebilir.

## 7. p Kanallı JFET ve JFET Sembolleri

### 7.1 p kanallı JFET

p kanallı JFET'te ana malzeme p tipi, etrafındaki kuşak n tipidir. Slayttaki ifadeye göre p kanallı JFET, gerilim polariteleri ve akım yönleri ters olmak dışında n kanallı JFET gibi davranır (ekrandan, 00:35:00). Slayttaki devrede gate akımı $I_G = 0$ A'dır ve $V_{GS} = +V_{GG}$ olarak pozitif bir gate gerilimi uygulanır; $V_{DD}$ kaynağı ters kutupludur.

Hocanın slayta çizdiği p-JFET transfer eğrisinde (ekrandan, 00:35:00):

- $V_{GS} = 0$'da akım en büyük değeri $I_{DSS}$'dedir.
- $V_{GS}$ pozitif yönde arttıkça akım azalır ve pozitif $V_P$ değerinde sıfırlanır.
- Negatif $V_{GS}$ bölgesinde bu eleman çalıştırılmaz.

Her iki tipte de $V_{GS} = 0$'da en büyük akım akar, çünkü o anda kanal açıktır. n tipinde negatif, p tipinde pozitif gerilim uygulandıkça kanal kapanmaya başlar ve $V_P$'de depletion bölgeleri birleşince drain'den source'a akım akmaz.

### 7.2 Semboller

JFET sembolünde üç uç vardır: drain, gate, source. Gate ucundaki ok kanalın tipini gösterir:

- Ok kanala doğru (içeri) ise kanal n tipidir: n kanallı JFET (n-JFET).
- Ok dışarı doğru ise kanal p tipidir, kuşak n tipidir: p kanallı JFET (p-JFET).

Hoca bunu NPN sembolündeki ok mantığına benzetti: okun yönü, oku gösteren malzemenin tipine dair bilgi verir.

## 8. D-MOSFET (Kanal Ayarlamalı MOSFET)

### 8.1 MOSFET'lere giriş

Slayta göre MOSFET'ler JFET'lere benzer karakteristiklere ve onları çok kullanışlı yapan ek özelliklere sahiptir. İki tür MOSFET vardır: depletion-type (D-MOSFET) ve enhancement-type (E-MOSFET) (ekrandan, 00:40:00). Önce D-MOSFET işlendi.

### 8.2 Yapı

Slayttaki n kanallı D-MOSFET kesiti şöyledir (ekrandan, 00:45:00):

```text
 Drain (D) --[metal]--[ n bölge  ]--+
                                    |
 Gate (G) --[metal]|SiO2|   n kanal | p tipi taban  --[ ]-- Substrate (SS)
                                    |  (substrate)
 Source (S)--[metal]--[ n bölge  ]--+
```

- p tipi bir taban (substrate) vardır.
- Üzerinde iki n katkılı bölge bulunur; drain ve source metal kontaklarla bu bölgelere bağlıdır.
- İki n bölgesi bir koridor gibi bir n kanalıyla birbirine bağlıdır.
- Gate, kanala ince bir yalıtkan SiO$_2$ (silisyum dioksit) tabakası üzerinden bağlıdır; malzemeye doğrudan değmez.
- p tabanın ayrıca substrate (SS) adlı bir ek ucu olabilir.

Drain ve source'un malzemeyle doğrudan teması vardır; gate'in ise yoktur, çünkü arada yalıtkan tabaka bulunur. Gate kanala değmeden, yalnız alan etkisiyle onu etkiler. Hoca slayta "kanal ayarlamalı MOSFET = n D-MOSFET" ve "$I_S = I_D$" notlarını düştü.

p kanallı D-MOSFET'te yapı terstir: n tipi taban, p tipi bölgeler ve p kanalı vardır; drain ve source p bölgelerine bağlanır.

### 8.3 Neden "kanal ayarlamalı"?

D-MOSFET'te kanal üretim sırasında hazır olarak bulunur; n tipi malzeme oraya zaten yerleştirilmiştir. Gerilimle yeni bir kanal oluşturulmaz, yalnızca var olan kanalın genişliği ayarlanır. Gate-source gerilimi kanalı daraltıp genişleterek kanaldan geçen akımı belirler. Akım drain'den kanal üzerinden source'a akar ve yine $I_D = I_S$'dir.

### 8.4 Gerilime göre davranış

- **$V_{GS} = 0$:** hazır kanal üzerinden en büyük "nominal" akım, $I_{DSS}$ akar.
- **$V_{GS} < 0$:** gate'teki negatif gerilim kanaldaki elektronları iter; kanal giderek daralır. Örneğin önce $-1$ V, sonra $-2$ V uygulandığında kanal adım adım incelir. Sonunda kanal kopar; bu gerilime yine pinch-off gerilimi $V_P$ denir. Bu kısım JFET ile aynıdır.
- **$V_{GS} > 0$:** pozitif gerilim kanala daha çok elektron çeker; n bölgesi kalınlaşır ve kanaldan geçen akım artar. JFET'te $V_{GS} = 0$'dan sonra işlem yapılmıyordu, $I_{DSS}$ en büyük akımdı. D-MOSFET'te ise $I_{DSS}$'nin üzerindeki akımlara da çıkılabilir.

### 8.5 Depletion mode ve enhancement mode

Slayta göre bir D-MOSFET iki modda çalışabilir: depletion mode ve enhancement mode (ekrandan, 00:50:00).

- $V_{GS} < 0$ bölgesi: **depletion mode**.
- $V_{GS} > 0$ bölgesi: **enhancement mode** (zenginleştirme modu); $V_{GS} = 0$ sınırı aşılır ve var olan kanal genişlemeye devam eder.

> **Hocanın vurgusu:** Burası kafa karıştırabilir. D-type ve E-type MOSFET iki ayrı transistör türüdür. D-MOSFET'in eğrisindeki "depletion mode" ve "enhancement mode" ise aynı D-MOSFET'in iki çalışma bölgesine verilen adlardır; transistör türüyle karıştırılmamalıdır. D-MOSFET denince "kanal ayarlamalı" diye düşünülmeli.

Her iki modda da aynı Shockley denklemi kullanılır:

$$I_D = I_{DSS}\left(1 - \frac{V_{GS}}{V_P}\right)^2$$

JFET'ten tek farkı, $V_{GS}$'nin pozitife geçebilmesidir.

### 8.6 Slayttaki D-MOSFET eğrisi

Slayttaki n kanallı D-MOSFET transfer ve çıkış eğrilerinden okunanlar (ekrandan, 00:50:00):

- $V_P = -6$ V.
- Transfer eğrisinde $I_{DSS}/2$ çizgisi $4$ mA'da, $I_{DSS}/4$ çizgisi $2$ mA'dadır; buna göre $I_{DSS} = 8$ mA.
- $V_{GS} = +1$ V iken $I_D = 10{,}9$ mA (enhancement mode).
- Çıkış eğrileri $V_{GS} = +1, 0, -1, -2$ V, $V_{GS} = V_P/2 = -3$ V, $-4$, $-5$ V ve $V_{GS} = V_P = -6$ V için çizilmiştir.

Doğrulama ($I_{DSS} = 8$ mA, $V_P = -6$ V; python ile kontrol edildi):

- $V_{GS} = +1$ V: $I_D = 8\,(1 + 1/6)^2 = 8 \cdot 1{,}361 \approx 10{,}9$ mA. Slayttaki değerle uyumludur.
- $V_{GS} = V_P/2 = -3$ V: $I_D = 8\,(0{,}5)^2 = 2$ mA $= I_{DSS}/4$.
- $V_{GS} = 0{,}3V_P = -1{,}8$ V: $I_D = 8\,(0{,}7)^2 \approx 3{,}92$ mA $\approx I_{DSS}/2$.

### 8.7 p kanallı D-MOSFET

p kanallı JFET'in transfer eğrisi $V_{GS} = 0$'da bitiyordu. p kanallı D-MOSFET'te bu sınır aşılabilir: eğri negatif $V_{GS}$ tarafına (p kanal için enhancement mode) devam eder. Aynı formül kullanılır; grafik n kanallının ayna simetriğidir.

### 8.8 Substrate ucu

Slayttaki kesitte sağda görülen ek uç (substrate, SS) derste soru olarak geldi (bkz. Örnek Sorular). Hoca bu ucun genellikle toprağa bağlanan, p tipi tabanın bağlandığı gerilim ucu olduğunu ve ayrı bir çalışma ucu gibi düşünülmemesi gerektiğini söyledi; temel uçlar yine drain, gate ve source'tur. Sembollerde substrate çoğu zaman source'a bağlı çizilir (ekrandan, 00:55:00).

### 8.9 D-MOSFET sembolü

Slayttaki semboller (ekrandan, 00:55:00):

- n kanallı D-MOSFET: gate, kanaldan ayrı bir dikey çizgi olarak çizilir (araya yalıtkan tabaka girdiğini gösterir). Kanal çizgisi süreklidir (hazır kanal). Substrate ucundaki ok kanala doğrudur.
- Aynı elemanın ikinci gösteriminde substrate source'a bağlıdır ve üç uç (G, D, S) kalır.
- p kanallı D-MOSFET'te ok kanaldan dışarı doğrudur.

Kural JFET'teki gibidir: ok kanala doğruysa n kanal, kanaldan uzaklaşıyorsa p kanal.

## 9. E-MOSFET (Kanal Oluşturmalı MOSFET)

### 9.1 Yapı ve kanalın oluşması

E-MOSFET'in D-MOSFET'ten farkı, gate karşısındaki bölgede hazır bir kanalın olmamasıdır. Kanal, uygulanan gerilimle oluşturulur ve sonra genişletilir; "kanal oluşturmalı" adı buradan gelir.

n kanallı E-MOSFET'te $V_{GS}$'ye pozitif gerilim uygulandığında gate'in altına, iki n bölgesi arasına n tipi taşıyıcılar (elektronlar) birikmeye başlar. $V_{GS}$ pozitif yönde artırıldıkça daha çok elektron birikir. Ancak kanalın ilk kez oluşup akımın akması için $V_{GS}$'nin belli bir eşik geriliminin, **threshold** gerilimi $V_T$'nin üzerine çıkması gerekir. $V_{GS} > V_T$ olunca kanal oluşur ve $V_{GS}$ arttıkça genişler; akım hızla artar. Oluşan kanal n tipi olduğu için bu elemana n kanallı E-MOSFET (n kanallı kanal oluşturmalı MOSFET) denir.

> **Ek bilgi (derste anlatılmadı):** E-MOSFET'te pozitif gate geriliminin p tabanda gate altında oluşturduğu ince elektron tabakasına "inversiyon (evirtim) tabakası" denir; p tipi malzemenin yüzeyi yerel olarak n tipi gibi davranır. Hoca anlatımda bu bölgeden yer yer "depletion bölgesi" diye söz etti; akımı taşıyan kanal aslında bu inversiyon tabakasıdır.

### 9.2 Transfer eğrisi

Slayttaki eğriye göre (ekrandan, 01:00:00) $V_{GS} < V_T$ iken akım yoktur; $V_T$'den sonra akım artar. Eğrinin denklemi:

$$I_D = k\,(V_{GS} - V_T)^2$$

Burada $V_T$ eşik gerilimi, yani MOSFET'in iletime geçtiği gerilimdir. $k$ transistöre özgü bir sabittir ve eğri üzerindeki belirli bir noktadan bulunur:

$$k = \frac{I_{D(\text{on})}}{\left(V_{GS(\text{on})} - V_T\right)^2}$$

Doyma sınırındaki drain-source gerilimi:

$$V_{DS(\text{sat})} = V_{GS} - V_T$$

Hoca bu denklemi matematikteki $y = k(x - b)^2$ biçimine benzetti: $V_{GS}$'nin $V_T$ kadar kaydırılmış bir parabolü.

> **Ders sonrası not:** Hoca bu eğri için de "eksponansiyel artış" ifadesini kullandı. Denklem karesel olduğundan eğri bir paraboldür, üstel değildir.

### 9.3 Slayttaki E-MOSFET örnek eğrisi

Slaytta $V_T = 2$ V olan bir n kanallı E-MOSFET'in transfer ve çıkış eğrileri vardır (ekrandan, 01:00:00). Çıkış eğrileri $V_{GS} = +3, +4, +5, +6, +7, +8$ V için çizilmiştir ve $V_{GS} = V_T = 2$ V'ta akım sıfırdır. $V_{GS} = +8$ V eğrisi $10$ mA'da doyar.

Bu noktadan $k$ (ara adım eklendi; python ile kontrol edildi):

$$k = \frac{10\text{ mA}}{(8 - 2)^2\ \text{V}^2} = \frac{10}{36} \approx 0{,}278\ \text{mA/V}^2$$

Diğer eğrilerin doyma akımları bu $k$ ile hesaplandığında grafikteki değerlerle uyumludur:

| $V_{GS}$ (V) | $V_{GS} - V_T$ (V) | $I_D = k(V_{GS}-V_T)^2$ (mA) |
|---|---|---|
| 3 | 1 | 0,28 |
| 4 | 2 | 1,11 |
| 5 | 3 | 2,5 |
| 6 | 4 | 4,44 |
| 7 | 5 | 6,94 |
| 8 | 6 | 10 |

### 9.4 p kanallı E-MOSFET

p kanallı E-MOSFET'te gate-source arasına negatif gerilim uygulandığında p tipi bir kanal oluşur. Kanal ilk kez belli bir (negatif) eşik geriliminde oluşur; negatif gerilim büyüdükçe genişler. Transfer eğrisi n kanallının ayna simetriğidir: negatif $V_{GS}$ tarafında, eşik geriliminden sonra parabolik olarak artar.

### 9.5 E-MOSFET sembolü

E-MOSFET sembolünde kanal çizgisi kesikli (delikli) çizilir. Bunun anlamı, $V_{GS} = 0$ iken kanalın olmaması, yani akım akmamasıdır; kanal gerilimle oluşturulur. n kanallıda kanal pozitif, p kanallıda negatif gate geriliminde oluşur ve devrede akım akmaya başlar.

## 10. Diğer MOS Yapıları ve Özet Tablo

### 10.1 MOSFET teknolojisi ve CMOS

Hoca MOSFET teknolojisinin bugün transistör sektöründe en çok kullanılan yapı olduğunu, akım ve sıcaklık kararlılığı gibi avantajlar sunduğunu belirtti. Daha karmaşık yapılar da geliştirilmiştir:

- **VMOS (Vertical MOSFET):** dikey yapılı MOSFET.
- **CMOS:** aynı yonga üzerinde p tipi ve n tipi malzemelerle farklı kanalların oluşturulduğu yapı.

CMOS'un lojik devre tasarımında tercih edilmesinin nedenleri:

- Yüksek giriş empedansı (direnci): eleman kendini önceki devreden soyutlayabilir.
- Hızlı 0-1 geçişleri: sayısal bilgi iletirken 0 ve 1'leri ne kadar sık iletip elektronik olarak ayrıştırabilirsek o kadar iyidir.
- Düşük güç harcaması: veriyi daha az güçle iletmek ya da işlemek önemlidir.

### 10.2 n kanallı elemanlar için özet tablo

Dersin sonunda n kanallı üç eleman için bir özet tablo gösterildi (ekrandan, 01:05:00). Üçünde de $I_G = 0$ A ve $I_D = I_S$'dir.

| Eleman | Türkçe adı | Parametreler | Denklem | Transfer eğrisi |
|---|---|---|---|---|
| n kanallı JFET | | $I_{DSS}$, $V_P$ | $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$ | $V_P$'den başlar, $V_{GS} = 0$'da $I_{DSS}$'de biter |
| n kanallı D-MOSFET | Kanal ayarlamalı | $I_{DSS}$, $V_P$ | $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$ | JFET ile aynı, ama pozitif $V_{GS}$'ye devam eder ($I_D > I_{DSS}$) |
| n kanallı E-MOSFET | Kanal oluşturmalı | $V_T$, $I_{D(\text{on})}$, $V_{GS(\text{on})}$ | $I_D = k(V_{GS} - V_{GS(\text{Th})})^2$, $k = I_{D(\text{on})}/(V_{GS(\text{on})} - V_{GS(\text{Th})})^2$ | $V_{GS(\text{Th})}$'ye kadar sıfır, sonra parabolik artar |

Hoca tablonun yanına p kanallı karşılıkların eğrilerini de çizdi: her biri n kanallı eğrinin $I_D$ eksenine göre ayna simetriğidir. p-JFET eğrisi $V_{GS} = 0$'da $I_{DSS}$'den başlayıp pozitif $V_P$'de sıfırlanır; p kanallı D-MOSFET eğrisi negatif $V_{GS}$ tarafına da uzanır; p kanallı E-MOSFET eğrisi negatif eşik geriliminden sonra artar.

Hoca bu haftanın teorik bir anlatım olduğunu, bu yapıların nasıl çalıştığının sonraki derslerde çözülecek sorularla daha iyi kavranacağını belirtti.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:24:33): Bu elemana neden "alan etkili" transistör denir?

> **Cevap (derste verildi):** Gate'ten herhangi bir akım gönderilmez. Yalnızca gate ile source arasına gerilim uygulanır; bu gerilimin oluşturduğu elektrik alanı depletion bölgesini genişletir ya da daraltır, böylece kanaldan geçen $I_D$ akımının miktarı ayarlanır. BJT'deki gibi bir giriş akımıyla ($I_C = \beta I_B$) değil, gerilimle (alanla) kontrol yapılır.

**Soru 2** (derste sözlü, 00:26:10): n kanallı JFET'te drain akımı ne zaman durur?

> **Cevap (derste verildi):** $V_{GS} = 0$ iken kanal açıktır ve en büyük akım $I_{DSS}$ akar. $V_{GS}$ negatife gittikçe depletion bölgeleri genişler; $V_{GS} = V_P$ (pinch-off gerilimi) olduğunda iki depletion bölgesi birbirine değer, kanal kapanır ve $I_D = 0$ olur.

**Soru 3** (derste sözlü, 00:50:43): Depletion tipindeki MOSFET'in kesitinde sağ tarafta bir uç daha vardı. Bu uç ne işe yarıyor?

> **Cevap (derste verildi):** Bu uç substrate (SS) ucudur. p tipi taban malzemesinin bağlandığı, genellikle toprağa (ya da sembollerde çoğu zaman source'a) bağlanan uçtur. Ayrı bir çalışma ucu gibi düşünülmez; elemanın temel uçları drain, gate ve source'tur.

**Soru 4** (ekrandan, 00:50:00): Slayttaki n kanallı D-MOSFET'te $V_P = -6$ V'tur; eksendeki $I_{DSS}/2 = 4$ mA işaretinden $I_{DSS} = 8$ mA'dır. $V_{GS} = +1$ V iken $I_D$ kaç mA olur?

> **Çözüm (derste verilmedi):** Slaytta sonuç $10{,}9$ mA olarak işaretlidir. Shockley denklemiyle: $I_D = 8\,(1 - (+1)/(-6))^2 = 8\,(1 + 1/6)^2 = 8 \cdot (7/6)^2 \approx 10{,}9$ mA (python ile kontrol edildi). Sonuç $I_{DSS}$'den büyüktür; D-MOSFET enhancement mode'da çalışmaktadır.

**Soru 5** (ekrandan, 01:00:00): Slayttaki n kanallı E-MOSFET'te $V_T = 2$ V, $V_{GS} = 8$ V iken $I_D = 10$ mA'dır. $k$ sabitini ve $V_{GS} = 5$ V için $I_D$'yi bulun.

> **Çözüm (derste verilmedi):** $k = I_{D(\text{on})}/(V_{GS(\text{on})} - V_T)^2 = 10/(8-2)^2 \approx 0{,}278$ mA/V$^2$. $V_{GS} = 5$ V için $I_D = 0{,}278 \cdot (5 - 2)^2 = 2{,}5$ mA. Bu değer slayttaki $V_{GS} = +5$ V çıkış eğrisinin doyma düzeyiyle uyumludur (python ile kontrol edildi).

## Dersin Toparlaması

Bu derste BJT'den sonra ikinci büyük transistör ailesi olan FET'lere giriş yapıldı. FET'in BJT'den temel farkı gerilim kontrollü olmasıdır: gate'ten akım akmaz ($I_G = 0$, $I_D = I_S$), drain akımı yalnızca $V_{GS}$ geriliminin oluşturduğu alanla kanalın genişliği değiştirilerek ayarlanır. JFET'te p-n ekleminin depletion bölgesi kanalı daraltır ve $V_P$'de kanal tamamen kapanır; akım Shockley denklemi $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$ ile hesaplanır. D-MOSFET'te kanal hazırdır ve yalıtkan SiO$_2$ üzerinden ayarlanır; aynı denklem geçerlidir, ama eleman pozitif $V_{GS}$'de (enhancement mode) $I_{DSS}$'nin üzerine çıkabilir. E-MOSFET'te ise kanal yoktur, $V_T$ eşiği aşılınca oluşur ve akım $I_D = k(V_{GS} - V_T)^2$ ile artar. p kanallı türlerin hepsinde polariteler ve akım yönleri terstir; sembollerde ok kanala doğruysa n, dışarı doğruysa p kanal anlaşılır.

Bu hafta teorik bir anlatım yapıldı; hoca bu yapılarla ilgili soruların sonraki derslerde çözüleceğini ve konunun sorularla daha iyi kavranacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
