# Ders 21 Genişletilmiş Notu: Alan Etkili Transistörler: JFET, D-Tipi ve E-Tipi MOSFET

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Konunun yeri ve FET ailesi
- 2. FET ile BJT karşılaştırması
- 3. JFET yapısı
- 4. JFET çalışma durumları
- 5. JFET transfer karakteristiği
- 6. JFET kılıfı, veri sayfası ve testi
- 7. D-tipi MOSFET
- 8. E-tipi MOSFET
- 9. Statik elektrik, VMOS ve CMOS
- 10. Özet tablo
- Örnek Sorular
- Dersin Toparlaması

## 1. Konunun yeri ve FET ailesi

Derse kadar diyot ve bipolar eklem transistörü (BJT, Bipolar Junction Transistor) işlenmiştir. Diyotta elemanın karakteristiği ve devreye bağlandığında sinyal üzerinde kırpıcı (clipper) ya da genlik kaydırıcı (kenetleyici) olarak nasıl bir etki yaptığı incelenmiş; BJT'de çalışma bölgeleri ile ortak beyz, ortak emetör ve ortak kolektör bağlantılarının soru çözümleri yapılmıştı. Hoca ekranın kenarına bu akışı not eder: Diyot, BJT (ortak beyz, ortak emetör, ortak kolektör), sonra JFET ve MOSFET (D ve E tipi); FET'ler için de ortak gate, ortak drain ve ortak source bağlantıları (ekrandan, 00:10:00).

Bu derste FET'lere konu anlatımıyla giriş yapılır. FET, Field Effect Transistor'ün kısaltmasıdır; Türkçede alan etkili transistör denir. Hoca "FET" derken hem JFET'i hem MOSFET'i kastettiğini belirtir. Türleri şunlardır:

- JFET (Junction FET): adındaki "junction", BJT'deki eklem anlamıyla aynıdır.
- MOSFET (Metal Oxide Semiconductor FET).
  - D-MOSFET: depletion (boşaltmalı) tip.
  - E-MOSFET: enhancement (zenginleştirmeli) tip.

Daha ileri MOSFET yapıları (VMOS, CMOS) yalnız kavram olarak anılır.

## 2. FET ile BJT karşılaştırması

"FETs vs. BJTs" slaytında benzerlikler ve farklar listelenir (ekrandan, 00:05:00).

### 2.1 Benzerlikler

- **Yükselteç (amplifier):** BJT'de mikroamper düzeyindeki beyz akımı, 50-100 gibi bir $\beta$ ile çarpılarak çok daha büyük kolektör/emetör akımını kontrol ediyordu. Küçük bir büyüklükle büyük bir akımın kontrolü yükselteç davranışıdır; FET'ler de yükselteç olarak kullanılır.
- **Anahtarlama elemanı:** BJT'de beyz akımı tetiklenerek kolektör-emetör akımı açılıp kapanıyordu. FET'te de aynı biçimde anahtarlama yapılabilir.
- **Empedans uydurma devreleri:** BJT'de beyz akımının çok küçük olmasının nedeni beyz girişinin yüksek empedansıdır. FET'te de kontrol edilen büyüklüğe göre çok küçük bir büyüklükle kontrol yapılır.

### 2.2 Farklar

- **Kontrol türü:** BJT akım kontrollüdür, kontrol $I_B$ ile yapılır. FET gerilim kontrollüdür, kontrol gate ile source arasındaki gerilim farkı $V_{GS}$ ile yapılır. Hoca slayta $V_{GS}$ ve $I_B$ oklarını çizer (ekrandan, 00:10:00).

> **Hocanın vurgusu:** En büyük fark budur ve kesinlikle unutulmamalıdır: transistörler (BJT) akım kontrollü, FET'ler gerilim kontrollüdür.

- **Empedans ve kazanç:** FET'in giriş empedansı daha yüksektir, BJT daha yüksek kazanç sunar. İkisi de empedans uydurmada kullanılabilir; FET girişindeki yüksek empedans nedeniyle yüksek dirençli devrelerde tercih edilir.
- **Sıcaklık:** Hoca daha önce anlattığı LM35 sıcaklık sensörünü hatırlatır: BJT tabanlı bu sensör sıcaklıkla değişen akım üzerinden sıcaklığı ölçer, ancak çok yüksek sıcaklıklarda çalışamaz. Bunun nedeni BJT'lerin sıcaklıktan çok etkilenmesidir: malzemenin direnci sıcaklıkla değişir, akım kontrolden çıkar ve eleman bozulmaya elverişli hale gelir. Hoca bilgisayar işlemcileri üzerindeki büyük fanları ve sıvı soğutma sistemlerini örnek verir: bunların tek görevi, sıcaklıktan etkilenen transistörlerle dolu işlemciyi soğutmaktır. FET'ler sıcaklık değişimlerine daha az duyarlıdır ve bu yüzden entegre devrelere (IC) daha kolay yerleştirilir.
- **Statik elektrik:** FET'ler gerilim kontrollü olduğu için statik elektriğe BJT'lerden daha duyarlıdır. Hoca, çok sıkışık yerleştirilmiş FET'lerde oluşan statik enerjinin komşu elemanların kontrolünü bozabileceğini anlatır. Bu yüzden FET'ler IC'lerde sıcaklık açısından avantajlı olsa da çok sıkışık yapılarda statik duyarlılık ayrıca göz önüne alınmalıdır.

<!-- BELİRSİZ: hoca statik etkinin kaynağını "manyetik alan, manyetizm" diye anlatıyor; bu kısım altyazıda karışık, kesin fiziksel açıklama olarak alınmadı. -->

## 3. JFET yapısı

"JFET Construction" slaytındaki yapı şöyledir (ekrandan, 00:15:00):

```text
              Drain (D)
                 |
        +--------+--------+   <- omik kontak
        |    |   n   |    |
Gate ---+ p  |  kanal|  p +--- (iki p bölgesi birbirine bağlı)
 (G)    |    |       |    |
        |  boşluk  boşluk |   <- p ile n arasında depletion bölgesi
        +--------+--------+   <- omik kontak
                 |
              Source (S)
```

- İki tipi vardır: n-kanallı ve p-kanallı; n-kanallı daha yaygın kullanılır.
- Üç uç vardır: drain (D) ve source (S) n-kanala, gate (G) p-tipi malzemeye bağlıdır.
- BJT ile eşleme: beyzin yerinde gate, kolektör ve emetörün yerinde drain ve source bulunur.

Kanalın adı, drain ile source'u birbirine bağlayan kanalın katkılama tipinden gelir: elektronların çoğunlukta olduğu kanal n-kanal, deliklerin (pozitif yüklerin) çoğunlukta olduğu kanal p-kanaldır. p-gate ile n-kanal arasında, BJT'de anlatılana benzer bir denge durumu ve bu dengede oluşan boşluk (depletion) bölgesi vardır. JFET'teki bütün anahtarlama ve kontrol, bu boşluk bölgesinin genişliğinin değişmesiyle olur. Omik kontaklar, uçları yarı iletkene bağlayan iletken temaslardır; hoca bunların konu açısından çok önemli olmadığını söyler.

### 3.1 Su musluğu benzetmesi

Hoca uçları bir su musluğuna benzetir. Source "kaynak" demektir, suyun geldiği yerdir. Drain, suyun akıp gittiği yerdir; lavabo giderine de İngilizcede drain denir. Gate ise musluğun koludur: BJT'deki $I_B$'nin yerini burada gate gerilimi alır ve source'tan drain'e akan akımın debisini, yani miktarını değiştirir.

## 4. JFET çalışma durumları

Hoca JFET için üç çalışma durumu sayar:

- $V_{GS} = 0$ durumu.
- $V_{GS} \neq 0$ durumu: n-kanallı JFET'te $V_{GS} < 0$, p-kanallı JFET'te $V_{GS} > 0$. Hangisinin inceleneceği kanal tipine bağlıdır.
- Gerilim kontrollü direnç olarak kullanım.

### 4.1 $V_{GS} = 0$, $V_{DS}$ artırılıyor

"JFET Operating Characteristics: $V_{GS} = 0$ V" slaytındaki devre şöyledir (ekrandan, 00:20:00):

- Gate doğrudan source'a bağlıdır, yani $V_{GS} = 0$ V; gate'e herhangi bir kutuplama verilmez.
- Drain ile source arasına ayarlı bir $V_{DD}$ kaynağı bağlanır; artı uç drain'e, eksi uç source'a gelir ve source topraklıdır. Böylece $V_{DS}$ pozitiftir.
- Akım $I_D$ drain'e girer, $I_S$ olarak source'tan çıkar.

Drain'e artı uç bağlanınca n-kanaldaki elektronlar drain'deki pozitif potansiyele doğru hareket eder. Akımın yönü elektronların hareketinin tersidir; bu yüzden $I_D$ drain'den source'a doğru gösterilir. Slayttaki maddeler şunlardır:

- Kanaldaki elektronlar p-gate'teki deliklerle birleştikçe p-gate ile n-kanal arasındaki boşluk bölgesi büyür.
- Boşluk bölgesi büyüdükçe n-kanalın genişliği azalır, kanalın direnci artar.
- Kanal direnci artsa da $V_{DS}$ arttığı için kanaldan geçen $I_D$ akımı artar.

> **Ders sonrası not:** Hoca anlatımda $I_D$'nin "kanalın direnci arttığı için" arttığını söyler. Slayttaki ifade doğrudur: direnç artmasına rağmen $V_{DS}$ arttığı için $I_D$ artar. Direnç artışı akımı artırmaz, artışın hızını yavaşlatır.

Bu süreç bir yere kadar sürer. $V_{DS}$ öyle bir değere gelir ki iki taraftaki boşluk bölgeleri "burun buruna" gelir ve kanal sıkışır. Bu duruma kısılma (pinch-off) denir. Bu andaki gerilim kısılma gerilimi $V_P$'dir ve bu anda geçen akıma $I_{DSS}$ denir. Hocanın açıklamasına göre $I_{DSS}$'deki "S" doyumu (saturation) belirtir: $I_D = I_{DSS}$ olduğunda eleman doyum noktasına gelmiştir. Bundan sonra $V_{DS}$ artırılsa da kanal daha fazla kısılamadığı için $I_D$ artmaz.

Bu durumun $I_D$-$V_{DS}$ grafiği şöyle okunur: $V_{GS} = 0$ eğrisi sıfırdan başlar, $V_P$'ye kadar hızla yükselir, $V_P$'den sonra $I_{DSS}$ seviyesinde yatay gider. Hoca durumu şöyle özetler: $V_{GS}$ sıfırda tutularak gate gerilimi kontrolden çıkarılmış ve $I_D$ yalnız $V_{DS}$ ile kontrol edilmiştir.

### 4.2 $V_{GS} < 0$ (n-kanallı JFET)

Negatif kutuplamayı hoca ölçü aletiyle anlatır: ölçü aletinin artı probu gate'e, eksi probu source'a bağlandığında negatif bir gerilim okunuyorsa $V_{GS}$ negatiftir. Slaytta gate ile source arasına 1 V'luk bir pil ters yönde bağlanmıştır: $V_{GS} = -1$ V, $I_G = 0$ A, $V_{DS} > 0$ V. Slayttaki ifade: "$V_{GS}$ daha negatif oldukça boşluk bölgesi büyür" (ekrandan, 00:25:00).

n-kanallı JFET'te gate p-tipidir. Gate'e source'a göre negatif gerilim verilince, $V_{DS}$ hiç düşünülmese bile p-n eklemi ters kutuplanır ve boşluk bölgesi genişler; $V_{GS}$ $-1$, $-2$, $-3$ V diye negatif yönde büyüdükçe boşluk bölgesi de büyür. Üstüne bir de pozitif $V_{DS}$ verildiğinde kanal, $V_{GS} = 0$ durumuna göre daha çabuk kısılır. Hoca bunu "$V_{GS}$ boşluk bölgesinin kısılma noktasına daha hızlı ulaşmasını körüklüyor" diye anlatır: boşluk bölgesi iki taraftan baskılanmış olur.

p-kanallı JFET'te gate n-tipi olduğundan aynı etki için gate'e pozitif gerilim verilir. Hoca bu yüzden ikinci durum incelenirken kanal tipinin önemli olduğunu vurgular; p-kanallı JFET'in grafikleri n-kanallınınkinin ters işaretli tarafında oluşur.

"JFET Operating Characteristics" çıkış karakteristiği slaytındaki değerler şöyledir (ekrandan, 00:30:00):

| $V_{GS}$ | Doyumdaki $I_D$ (grafikten) |
|---|---|
| 0 V | 8 mA ($I_{DSS}$) |
| $-1$ V | yaklaşık 4,5 mA |
| $-2$ V | yaklaşık 2 mA |
| $-3$ V | yaklaşık 0,5 mA |
| $-4$ V | 0 mA ($V_{GS} = V_P$) |

- Yatay eksen $V_{DS}$ (0-25 V), dikey eksen $I_D$ (mA).
- Kesikli "kısılma değerlerinin yeri" (locus of pinch-off values) çizgisinin solu omik bölge, sağı doyum bölgesidir.
- $V_{GS} = 0$ eğrisinin kısılması yaklaşık $V_{DS} = 4$ V civarında olur ve bu değer slaytta "$V_P$ ($V_{GS} = 0$ V için)" diye işaretlenmiştir.

Slayttaki maddeler:

- $V_{GS}$ negatifleştikçe JFET daha düşük bir gerilimde kısılmaya girer.
- $V_{DS}$ artırılsa bile $I_D$ azalır ($I_D < I_{DSS}$).
- Sonunda $I_D$ 0 A'e ulaşır. Bu noktadaki $V_{GS}$ değerine $V_P$ ya da $V_{GS(off)}$ denir.

Hoca $V_{GS} = -4$ V'ta $I_D$'nin sıfır olduğu noktayı da kısılma noktası olarak adlandırır: $V_{GS}$'nin akımı tamamen kestiği nokta. Bu değer de bir JFET parametresidir. Hoca soruların genellikle bu grafiği oluşturmak ya da grafik üzerinden yorum yapmak şeklinde geleceğini söyler.

> **Ek bilgi (derste anlatılmadı):** Kanalı $V_{GS} = 0$ iken $V_{DS}$ ile kısan gerilimin büyüklüğü ile akımı $V_{GS}$ ile tamamen kesen gerilimin büyüklüğü aynıdır; bu yüzden ikisi de $V_P$ ile gösterilir. n-kanallı JFET'te $V_P$ negatif bir sayıdır (burada $-4$ V); grafikteki "$V_{DS} \approx 4$ V'ta kısılma" bunun büyüklüğüne karşılık gelir.

### 4.3 Kırılma (breakdown)

Drain-source gerilimi $V_{GS}$'ye göre çok daha büyük değerler alır. $V_{DS}$ çok artırılırsa (örneğin 100 V gibi) eleman kırılmaya girer. JFET'in veri sayfasında $V_{DS}$'nin alabileceği en büyük değer ($V_{DS\max}$) yazar. Slayttaki ifade: yüksek $V_{DS}$ değerlerinde JFET kırılmaya ulaşır; $V_{DS} > V_{DS\max}$ olursa $I_D$ kontrolsüz biçimde artar (ekrandan, 00:30:00). Hoca bu durumda elemanın bozulacağını, buna dikkat edilmesi gerektiğini söyler.

### 4.4 Omik bölge ve gerilim kontrollü direnç

Kısılmaya ulaşmadan önceki bölgeye omik bölge denir; burada eleman bir direnç gibi davranır. Kısılmadan sonraki bölge doyum bölgesidir ve orada $I_D = I_{DSS}$ (ya da ilgili $V_{GS}$ için doyum akımı) alınır.

Omik bölgede drain-source direncinin $V_{GS}$ ile değişmesi, JFET'in üçüncü kullanım biçimini, yani gerilim kontrollü direnci (voltage controlled resistor) oluşturur. Hocanın anlattığı ilişki, $V_{GS} = 0$ iken elemanın direnci $r_o$ (soruda verilir) olmak üzere şöyledir:

$$
r_d = \frac{r_o}{\left(1 - \dfrac{V_{GS}}{V_P}\right)^2}
$$

<!-- BELİRSİZ: bu slaytın karesi yok; formül hocanın anlatımından ("1 eksi VGS bölü VP'nin karesi, 1 bölü şeklinde gelecek, R0'ı çarpacak") ve standart kaynaktaki biçiminden kuruldu. -->

Hoca örnek olarak $V_{GS} = -1$ V ve $V_P = -4$ V alır: $(1 - 1/4)^2$ paydada olduğu için $r_d$, $r_o$'dan büyük çıkar. Yani $V_{GS}$ negatifleştikçe omik bölgedeki direnç artar. $V_P$ her JFET için tanımlı bir değerdir ve veri sayfasında yer alır.

> **Ders sonrası not:** Hoca bu kısımda "$r_d$'nin artması $I_D$'nin artmasına neden olur" der. Doğrusu, aynı $V_{DS}$ için $r_d$ arttıkça $I_D$ azalır; omik bölgede eğrilerin eğimi ($1/r_d$) $V_{GS}$ negatifleştikçe düşer.

> **Ek bilgi (derste anlatılmadı):** Örnekteki değerlerle $(1 - 0{,}25)^2 = 0{,}5625$ olduğundan $r_d = r_o / 0{,}5625 \approx 1{,}78\,r_o$ olur.

### 4.5 p-kanallı JFET

p-kanallı JFET'te drain ile source arasındaki kanal p-tipidir, gate n-tipidir. Akım yönleri ve gerilim polariteleri n-kanallının tersidir. Kanalı kısmak için gate'e pozitif $V_{GS}$ verilir; bu, boşluk bölgesini daha da büyütür ve $I_D$'nin doyuma daha düşük akım değerlerinde ulaşmasını sağlar. Çıkış karakteristiğinde $V_{DS}$ eksi değerler alır, $V_{GS}$ değerleri pozitiftir; hoca slayttaki grafikte kısılmanın yaklaşık $-5$ V civarında oluştuğunu okur. Burada da $V_{DS}$ veri sayfasındaki sınırı aşarsa kırılma olur.

<!-- BELİRSİZ: p-kanallı JFET karakteristik slaytının karesi yok; hocanın okuduğu "-5", "5,5" değerleri doğrulanamadı. -->

### 4.6 JFET sembolü

BJT'de olduğu gibi sembolde ok n-tipi tarafı gösterir. n-kanallı JFET'te gate okunun ucu kanala doğru (içe) bakar; p-kanallı JFET'te ok ters yönde, dışa doğrudur.

## 5. JFET transfer karakteristiği

### 5.1 Shockley denklemi

"JFET Transfer Characteristics" slaytı şu karşılaştırmayı yapar (ekrandan, 00:35:00): JFET'te giriş-çıkış transfer karakteristiği BJT'deki kadar basit değildir. BJT'de $\beta$, $I_B$ (giriş) ile $I_C$ (çıkış) arasındaki ilişkiyi verir. JFET'te $V_{GS}$ (giriş) ile $I_D$ (çıkış) arasındaki ilişki biraz daha karmaşıktır:

$$
I_D = I_{DSS}\left(1 - \frac{V_{GS}}{V_P}\right)^2
$$

Hoca bunun JFET'te en çok kullanılacak formül olduğunu söyler. $I_{DSS}$ ve $V_P$ katalogda (veri sayfasında) bulunan sabitlerdir; devreye bağlandığında oluşan $V_{GS}$ değerine göre $I_D$ hesaplanır. Bu, gerilim kontrolünün matematiksel ifadesidir. BJT'de $\beta$ ile doğrudan çarpmak yetiyordu; burada iki parametre ve karesel bir ilişki vardır, bu yüzden bu formül bir $\beta$ gibi tek bir çarpan değildir.

### 5.2 Transfer eğrisinin çizimi

"JFET Transfer Curve" slaytında sağda çıkış karakteristikleri ($I_D$-$V_{DS}$), solda transfer eğrisi ($I_D$-$V_{GS}$) yan yana verilmiştir (ekrandan, 00:40:00). Her $V_{GS}$ eğrisinin doyum seviyesi yatay olarak sola taşınır ve ilgili $V_{GS}$ değerinin üstüne işaretlenir. Böylece işaretleme yoluyla transfer eğrisi elde edilir. Bu örnekte $I_{DSS} = 8$ mA, $V_P = -4$ V'tur. Hoca ekrana formülü ve $V_{GS} = -1$ V için yerine koymayı yazar: $8\left(1 - \dfrac{-1}{-4}\right)^2$.

Adım adım:

- $V_{GS} = 0$ konursa parantez 1 olur ve $I_D = I_{DSS}$ bulunur. Bu, eğrinin dikey eksendeki noktasıdır (8 mA).
- $V_{GS} = V_P$ konursa parantez $1 - 1 = 0$ olur ve $I_D = 0$ bulunur. Bu, eğrinin yatay eksendeki noktasıdır ($-4$ V; slaytta "$I_D = 0$ mA, $V_{GS} = V_P$").
- Aradaki noktalar başka $V_{GS}$ değerleri için formülden bulunur.

Hoca genel durumu tahtaya çizer: veri sayfasında $V_P = x$, $I_{DSS} = y$ verilmiş olsun. JFET'te akım $y$'nin üstüne çıkamaz; $V_{GS}$ de $x$'in ötesine indirilirse akım sıfırda kalır, yani $I_D$ oluşmaz. Eğri bu iki uç arasında çizilir ve elemanın nasıl çalıştığını gösterir; ileride çalışma noktası analizlerinde kullanılacaktır.

### 5.3 Kestirme noktalar

Hoca ara noktalar için kestirmeler gösterir. $V_{GS} = V_P/2$ konursa:

$$
I_D = I_{DSS}\left(1 - \frac{V_P/2}{V_P}\right)^2 = I_{DSS}\left(\frac{1}{2}\right)^2 = \frac{I_{DSS}}{4}
$$

Genel gösterimle $V_{GS} = x/2$ iken $I_D = y/4$ olur. Hoca bir de $I_D$'nin $I_{DSS}/2$ olduğu noktayı arar ve bunun yaklaşık $V_P$'nin üçte biri civarında olduğunu, tam oturmadığını söyler. Slaytlarda bu nokta $0{,}3V_P$ olarak işaretlidir (ekrandan, 00:50:00 ve 01:00:00). Hoca bu oranları ezberlemeye gerek olmadığını, formülün bilinmesinin yeterli olduğunu ekler.

> **Ders sonrası not:** Hoca $V_{GS} = V_P/4$ için sonucun "yaklaşık %33" olacağını söyler; doğrusu $(1 - 1/4)^2 = 9/16 \approx 0{,}56$, yani $I_D \approx 0{,}56\,I_{DSS}$'dir. $V_{GS} = V_P/3$ için $(2/3)^2 = 4/9 \approx 0{,}44\,I_{DSS}$ çıkar; $I_{DSS}/2$'ye en yakın kestirme $V_{GS} = 0{,}3V_P$'dir ($0{,}7^2 = 0{,}49$). Değerler python ile kontrol edildi.

Slayttaki örnekte $V_{GS} = -2$ V ($V_P/2$) için $I_D = 8/4 = 2$ mA olur ve bu, grafikteki $V_{GS} = -2$ V seviyesiyle aynıdır.

## 6. JFET kılıfı, veri sayfası ve testi

Hoca bir JFET'in veri sayfası özelliklerini gösterir: örneğin belirli bir $V_{DS}$ (15 V gibi) için ölçülmüş akım değerleri ve $I_{DSS}$'nin en küçük ve en büyük değerleri. Bu değerler katalogda bulunur.

<!-- BELİRSİZ: veri sayfası slaytının karesi yok; altyazıdaki "VDS 15 iken ÖD 10 ölçülmüş", "IDSS'nin min ve max'ı ... 5 mA" değerleri doğrulanamadı. -->

Kılıfta BJT'deki gibi üstten bakıldığında çentikli taraf bacak sırasını belirler. Hoca slayttaki bacak sırasında hata olabileceğini, normalde orta bacağın gate olması gerektiğini düşündüğünü, ancak bacak numaraları veri sayfasında verilmişse kesinlikle ona göre hareket edilmesi gerektiğini söyler.

<!-- BELİRSİZ: hocanın verilmediği durum için söylediği bacak sırası ("soldaki source 2, gate 3 ortadaki") altyazıda tutarsız; aktarılmadı. -->

JFET'lerin de BJT'ler gibi arızalı olma durumu vardır. "Testing JFETs" slaytında iki yöntem verilir (ekrandan, 00:45:00):

- **Eğri izleyici (curve tracer):** Çeşitli $V_{GS}$ seviyeleri için $I_D$-$V_{DS}$ grafiğini gösterir. Eğrilerde bir anormallik varsa elemanın sağlıklı çalışmadığı anlaşılır.
- **Özel FET test cihazları:** Test edilen JFET'in $I_{DSS}$ değerini gösterir. Ölçülen değer katalogdaki $I_{DSS}$'den farklıysa elemanda sorun vardır.

## 7. D-tipi MOSFET

### 7.1 Yapı

MOSFET'in iki tipi vardır: D-tipi (depletion, boşaltma) ve E-tipi (enhancement, zenginleştirme). n-kanallı D-MOSFET'te yine drain ile source arasında n-tipi bir kanal vardır; ancak kanalın etrafındaki kontrol, JFET'teki gibi gate ile kanal arasındaki bir p-n eklemiyle değil, gate ile kanal arasındaki silisyum dioksit (oksit) katman ve p-tipi alt taban (substrate) üzerinden olur. Hoca iç yapının ayrıntısının çok önemli olmadığını, adlandırmanın yine drain ile source arasındaki kanalın tipinden geldiğini söyler. Ek bir uç olarak substrate (SS) vardır; bu uç p-tipi alt tabanı besler. Bazı devrelerde bu uç ayrıca kullanılmaz, doğrudan source'a bağlanır.

### 7.2 Boşaltma modu

D-MOSFET'in boşaltma modunda çalışması JFET ile aynıdır. n-kanallı elemanda $V_{GS} = 0$ iken $I_D = I_{DSS}$ akar. $V_{GS} < 0$ olduğunda akım $I_{DSS}$'nin altına düşer ve $V_{GS} = V_P$ olduğunda $I_D = 0$ olur; bu nokta yine kısılma noktasıdır. Boşaltma bölgesindeki eğri yine Shockley denklemiyle çizilir.

### 7.3 Zenginleştirme modu

MOSFET'in JFET'e göre avantajı, n-kanallı elemanda $V_{GS}$ pozitif yapıldığında da çalışabilmesidir. JFET bu bölgede çalışmaz. Pozitif $V_{GS}$ ile eleman zenginleştirme moduna girer ve akım hızla artar. "D-Type MOSFET in Enhancement Mode" slaytındaki maddeler (ekrandan, 00:50:00):

- $V_{GS} > 0$ V.
- $I_D$, $I_{DSS}$'nin üstüne çıkar.
- Transfer eğrisini çizmek için kullanılan formül hâlâ geçerlidir: $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$.
- $V_{GS}$'nin artık pozitif polariteli olduğuna dikkat edilmelidir.

Slayttaki eleman için $I_{DSS} = 8$ mA, $V_P = -6$ V'tur. Transfer eğrisinde $V_{GS} = V_P/2 = -3$ V'ta $I_{DSS}/4 = 2$ mA, $0{,}3V_P$ civarında $I_{DSS}/2 = 4$ mA işaretlidir; $V_{GS} = +1$ V'ta ise $I_D = 10{,}9$ mA'dır. Hoca $+1$ V'un bu örnekte akımı belirgin biçimde artırdığını, gerilim bir volt daha artırılırsa akımın çok daha yükseleceğini söyler: boşluk bölgesi daraltılarak eleman direnç etkisinin baskın olduğu aralıktan kurtarılmış olur.

> **Ek bilgi (derste anlatılmadı):** Slayttaki $10{,}9$ mA değeri formülle doğrulanabilir: $8\left(1 - \dfrac{+1}{-6}\right)^2 = 8\left(\dfrac{7}{6}\right)^2 \approx 10{,}89$ mA (python ile kontrol edildi).

p-kanallı D-MOSFET'te drain ile source arasındaki malzeme p-tipidir. Pozitif $V_{GS}$ akımı azaltır (boşaltma), negatif $V_{GS}$ akımı artırır (zenginleştirme).

### 7.4 Sembol

D-tipi MOSFET sembolünde kanal düz bir çizgiyle gösterilir. n-kanallı elemanda ok içe doğrudur; substrate ucu ayrı gösterilebilir ya da doğrudan source'a bağlı çizilebilir. p-kanallı elemanda ok dışa doğrudur. $I_D$, $V_{DS}$, $V_{GS}$ gibi büyüklüklerin alabileceği en büyük değerler yine veri sayfasından öğrenilir.

## 8. E-tipi MOSFET

### 8.1 Yapı ve eşik gerilimi

E-tipi MOSFET'te drain ile source arasında önceden oluşturulmuş bir kanal yoktur; alt taban malzemesi doğrudan gate bölgesinin altına uzanır. Kanal olmadığı için "n-kanallı" demek yerine n-tipi ya da p-tipi E-MOSFET de denebilir.

Bu elemanda da bir kısılma geriliminin benzeri vardır, ancak buna eşik gerilimi (threshold, $V_T$) denir. $V_{GS}$ eşiğin altındayken hiç $I_D$ akmaz. Gate-source gerilimi eşiği geçtiğinde akım akmaya başlar ve elemanın veri sayfasındaki karakteristiğe göre artmaya devam eder. Bunun için $V_{DS}$'nin de (n-tipi elemanda) pozitif olması gerekir.

### 8.2 Transfer eğrisi formülü

> **Hocanın vurgusu:** $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$ formülü E-tipi için kullanılmaz.

"E-Type MOSFET Transfer Curve" slaytındaki formüller (ekrandan, 00:55:00):

$$
I_D = k\,(V_{GS} - V_T)^2
$$

$$
k = \frac{I_{D(on)}}{\left(V_{GS(on)} - V_T\right)^2}
$$

$$
V_{DS(sat)} = V_{GS} - V_T
$$

Burada $V_T$ eşik gerilimi, yani MOSFET'in iletime geçtiği gerilimdir. $k$ bir sabittir ve belirli bir çalışma noktasındaki ($I_{D(on)}$, $V_{GS(on)}$) değerlerden hesaplanır; bu nokta veri sayfasından öğrenilir.

Hesapta ilk kontrol, $V_{GS}$'nin eşiği geçip geçmediğidir. $V_{GS} < V_T$ ise eleman çalışmaz ve $I_D = 0$ alınır. Hoca bunu ayrıca şöyle yorumlar: eşiğin altında parantez içi negatif olur ve fiziksel anlamı olmayan bir sonuç verir, bu yüzden bu bölge hesaba katılmaz. $V_{GS}$ eşiği geçince parantez pozitif olur ve formül kullanılır.

<!-- BELİRSİZ: hoca bu yorumu "negatifin karekökü karmaşık sayıya gider" diye yapıyor; formülde karekök değil kare olduğu için ifade tam oturmuyor, yalnız "eşiğin altında formül kullanılmaz" sonucu alındı. -->

### 8.3 Eşiğin grafikten bulunması

Slaytın sağındaki çıkış karakteristiklerinde $V_{GS}$ değerleri $+8$, $+7$, $+6$, $+5$, $+4$, $+3$ V'tur ve $V_{GS} = V_T = 2$ V eğrisi sıfırdadır. Akımın oluşmadığı $V_{GS}$ değeri eşik gerilimidir; bu örnekte 2 V'ta hiç $I_D$ oluşmadığı için $V_T = 2$ V'tur. 2 V'un üstündeki noktalar formülde yerine konarak bulunur ve birkaç nokta ile transfer eğrisi çizilir. Slayttaki eğride $V_{GS} = 8$ V için $I_D = 10$ mA okunur (ekrandan, 00:55:00).

> **Ek bilgi (derste anlatılmadı):** Slayttaki iki değerle $k = 10 / (8 - 2)^2 \approx 0{,}278$ mA/V² bulunur; bu $k$ ile $V_{GS} = 7, 6, 5, 4$ V için $I_D \approx 6{,}9;\ 4{,}4;\ 2{,}5;\ 1{,}1$ mA çıkar ve slayttaki eğri seviyeleriyle (7, 4,5, 2,5, 1 mA civarı) uyumludur (python ile kontrol edildi).

### 8.4 p-tipi E-MOSFET ve sembol

p-tipi E-MOSFET'te drain ve source p-tipidir, alt taban n-tipidir. Bu elemanda $V_{GS}$ negatif yönde belirli bir seviyeyi aşınca akım geçmeye başlar; bu seviye yine akımın sıfır olduğu durumdan bulunur.

Sembolde D-tipi ile E-tipi arasındaki tek fark kanal çizgisidir: E-tipinde kanal kesikli çizgiyle, D-tipinde düz çizgiyle gösterilir. Oklar yine n-tipinde içe, p-tipinde dışa bakar.

## 9. Statik elektrik, VMOS ve CMOS

### 9.1 Statik elektrik

MOSFET'lerin temel sorunu statik elektrikle yüklenmedir. Bu yüzden genellikle statik olmayan ortamlarda çalışılması gerekir. Hoca insan vücudundaki statik elektrik nedeniyle bile ölçümlerin yanlış çıkabildiğini söyler. Gerilim kontrollü bir elemanla çalışıldığı ve eleman statik yüklenmeye çok hassas olduğu için ek önlemler almak gerekir.

### 9.2 VMOS

VMOS (Vertical MOSFET), yapının yüzey alanını büyüten dikey bir MOSFET türüdür. Gate ve iki source üstte, drain altta yer alır; boşluk bölgesi mantığı aynıdır. Yüzey alanının büyük olması sayesinde yüksek akımları daha rahat kontrol edebilir.

### 9.3 CMOS

CMOS, hocanın anlatımıyla VMOS'tan bir adım daha ileri bir yapıdır. Birçok yatay MOSFET birlikte kullanılır: bir taraf n-kanallı, bir taraf p-kanallıdır ve bunların ortak gate, ortak drain ve ortak source uçları olabilir. Tetikleme yapıldığında tek bir MOSFET değil, belki bin tane MOSFET birlikte tetiklenir; gate gerilimi uygulandığında potansiyel farkı pek çok MOSFET için birden oluşur ve çok sayıda eleman tek bir giriş gerilimiyle kontrol edilir. Hoca belleklerin (RAM) CMOS mimarisiyle yapıldığını söyler.

<!-- BELİRSİZ: CMOS yapısının anlatımı altyazıda karışık (VSS, "V1 geylemi" gibi ifadeler); yalnız ortak gate ile n ve p kanallı MOSFET'lerin birlikte kontrol edildiği fikri alındı. -->

## 10. Özet tablo

Ders, "Summary Table" slaytıyla toparlanır (ekrandan, 01:00:00). Hoca satırların yanına JFET, MOSFET D-type ve MOSFET E-type yazar.

| Eleman | Temel ilişkiler | Parametreler | Transfer eğrisi |
|---|---|---|---|
| JFET (n-kanal) | $I_G = 0$, $I_D = I_S$, $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$ | $I_{DSS}$, $V_P$ | $V_P$ ile $0$ arasında; $V_P/2$'de $I_{DSS}/4$, $0{,}3V_P$'de $I_{DSS}/2$ |
| D-MOSFET (n-kanal) | $I_G = 0$, $I_D = I_S$, $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$ | $I_{DSS}$, $V_P$ | $V_P$'den başlar, $V_{GS} > 0$ tarafında $I_{DSS}$'nin üstüne ($I'_D$, $V'_{GS}$) devam eder |
| E-MOSFET (n-kanal) | $I_G = 0$, $I_D = I_S$, $I_D = k(V_{GS} - V_{GS(Th)})^2$, $k = I_{D(on)}/(V_{GS(on)} - V_{GS(Th)})^2$ | $V_T$, $I_{D(on)}$, $V_{GS(on)}$ | $V_{GS(Th)}$'ye kadar sıfır, sonra karesel artar; $V_{GS(on)}$'da $I_{D(on)}$ |

Hocanın sözlü özeti şöyledir: n-kanallı JFET'te gate p-tipidir, bu yüzden $V_{GS}$ negatif verilir ve negatifleştikçe $I_D$, $I_{DSS}$'den daha düşük olur. D-tipi MOSFET'te $V_{GS}$ hem negatif hem pozitif olabilir; n-kanallı elemanda negatif $V_{GS}$ akımı düşürür, pozitif $V_{GS}$ akımı çok yükseltebilir. E-tipi MOSFET'te formül değişir: $k$ parametresi ve eşik gerilimi vardır; n-tipi elemanda $V_{GS}$ pozitif verilir ve eşikten sonra eleman iletime geçer.

## Örnek Sorular

**Soru 1** (ekrandan, 00:40:00): Transfer eğrisi slaytındaki n-kanallı JFET için $I_{DSS} = 8$ mA ve $V_P = -4$ V'tur. $V_{GS} = -1$ V iken $I_D$ nedir? Transfer eğrisinin uç noktaları nelerdir?

> **Çözüm:** Hocanın ekrana yazdığı yerine koyma: $I_D = 8\left(1 - \dfrac{-1}{-4}\right)^2 = 8\,(0{,}75)^2 = 4{,}5$ mA. Bu değer sağdaki çıkış karakteristiğinde $V_{GS} = -1$ V eğrisinin doyum seviyesiyle aynıdır. Uç noktalar: $V_{GS} = 0$ iken $I_D = I_{DSS} = 8$ mA; $V_{GS} = V_P = -4$ V iken $I_D = 0$. Aynı formülle $V_{GS} = -2$ V için 2 mA, $-3$ V için 0,5 mA bulunur (python ile kontrol edildi).

**Soru 2** (derste sözlü, 00:38:22): Veri sayfasında $V_P = x$ ve $I_{DSS} = y$ verilmiş bir JFET'te $V_{GS} = V_P/2$ alınırsa $I_D$ ne olur?

> **Çözüm:** $I_D = y\left(1 - \dfrac{x/2}{x}\right)^2 = y\left(\dfrac{1}{2}\right)^2 = \dfrac{y}{4}$. Yani $V_{GS} = V_P/2$ noktasında akım $I_{DSS}/4$'tür. Slayttaki örnekte $V_{GS} = -2$ V için $I_D = 8/4 = 2$ mA olur.

## Dersin Toparlaması

Bu derste alan etkili transistörlere giriş yapıldı. FET'in BJT'den temel farkı gerilim kontrollü olmasıdır: kontrol, beyz akımı yerine gate-source gerilimi $V_{GS}$ ile yapılır. FET'ler yüksek giriş empedansına sahiptir, sıcaklığa daha az duyarlıdır ve IC'lere kolay yerleşir, ancak statik elektriğe çok hassastır. JFET'te kanal genişliği p-n eklemlerindeki boşluk bölgeleriyle ayarlanır. $V_{GS} = 0$ iken $V_{DS} = V_P$'de kısılma olur ve akım $I_{DSS}$'de sabitlenir; n-kanalda $V_{GS}$ negatifleştikçe doyum akımı düşer ve $V_{GS} = V_P$'de sıfırlanır. Giriş-çıkış ilişkisi Shockley denklemi $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$ ile verilir ve transfer eğrisi uç noktalar ile $V_P/2$ gibi kestirme noktalardan çizilir.

D-tipi MOSFET boşaltma modunda JFET gibi çalışır, pozitif $V_{GS}$ ile zenginleştirme moduna girip $I_{DSS}$'nin üstünde akım verebilir ve aynı denklemi kullanır. E-tipi MOSFET'te kanal yoktur; akım ancak eşik gerilimi $V_T$ aşılınca akar ve $I_D = k(V_{GS} - V_T)^2$ ile hesaplanır. Sonraki derste bu elemanların bağlantı biçimleri ve devre örnekleri üzerine sorular çözüleceği belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
