# Ders 6 Çalışma Özeti

## Genel Konular

- FET ile BJT karşılaştırması
  - Slayttaki benzerlikler: yükselteç (amplifier), anahtarlama elemanı (switching device) ve empedans uydurma devrelerinde kullanılmaları (ekrandan, 00:10:00). Hoca, iki eleman için en yaygın ortak kullanımın anahtarlama olduğunu, yükselteçlerde ise daha çok BJT'nin tercih edildiğini söyledi.
  - En önemli fark: FET gerilim kontrollü, BJT akım kontrollü bir elemandır. BJT'de $I_C$ akımını $I_B$ ve $\beta$ belirler; FET'te ise kanal akımını gate ile source arasındaki gerilim ($V_{GS}$) belirler, gate akımı kontrolde rol oynamaz.
  - Slayttaki diğer farklar: FET'lerin giriş empedansı daha yüksektir, BJT'lerin kazancı daha yüksektir; FET'ler sıcaklık değişimlerinden daha az etkilenir ve tümleşik devrelere (IC) daha kolay yerleştirilir; FET'ler statik elektriğe BJT'lerden daha duyarlıdır (ekrandan, 00:10:00).
- FET türleri
  - JFET (junction FET, eklem FET): temel FET yapısı. MOSFET (metal oxide semiconductor FET) iki türdür: D-tipi (depletion, boşaltmalı) ve E-tipi (enhancement, zenginleştirmeli).
- JFET yapısı ve uçları
  - n ve p malzemeler iç içe yerleştirilir; amaç, drain ile source arasındaki kanalın etrafındaki boşluk (depletion) bölgesini genişletip daraltarak kanal direncini ve dolayısıyla akımı kontrol etmektir.
  - Uç benzetmesi: drain ↔ kolektör, source ↔ emetör, gate ↔ baz.
  - n-kanallı JFET'te drain-source kanalı n tipi, gate bölgeleri p tipidir. Gate her zaman kanalın tersi tipte malzemeye bağlıdır.
  - Musluk benzetmesi: gate vana, source suyun geldiği kaynak, drain suyun aktığı yerdir. Vana (gate) gerilimle kısılıp açılır.
- JFET'in üç çalışma durumu (ekrandan, 00:15:00)
  - $V_{GS} = 0$, $V_{DS}$ pozitif yönde artırılıyor.
  - $V_{GS} < 0$, $V_{DS}$ belli bir pozitif değerde.
  - Gerilim kontrollü direnç.
- Pinch-off (kanal kısılması)
  - $V_{GS} = 0$ iken $V_{DS}$ artırıldıkça boşluk bölgesi büyür; $V_{DS} = V_P$ olduğunda bölgeler neredeyse birleşir ve kanal "kısılır" (ekrandan, 00:20:00).
  - Slayttaki ifade: bu durumda $I_D$'nin 0 A'e düşmesi beklenir, ama tersine $I_D$ düşmez; kanal tamamen kapanamadığı için $I_D$ en büyük değeri olan $I_{DSS}$'e ulaşır ve orada kalır (ekrandan, 00:20:00).
  - $V_{GS}$ negatif yapıldıkça boşluk bölgesi büyür (ekrandan, 00:25:00); doyma daha küçük $V_{DS}$ ve daha küçük akım seviyesinde gerçekleşir. $V_{GS} = V_P$ olduğunda kanal tamamen kapanır ve $I_D = 0$ olur.
  - İki "pinch-off" ayrımı: $V_{DS}$ tarafındaki pinch-off $I_D = I_{DSS}$ doymasını, $V_{GS}$ tarafındaki pinch-off $I_D = 0$ kesimini verir.
  - $V_{DS}$ sonsuza kadar artırılamaz; belli bir değerden sonra kırılma (breakdown) olur, sınır veri sayfasındadır.
  - p-kanallı JFET'te bütün polariteler ters çevrilir: $V_{DS}$ negatif, $V_{GS}$ pozitif yönde artırılır.
- JFET sembolü
  - n-kanallı JFET'te gate ucundaki ok kanala doğru (içeri) bakar; p-kanallıda dışarı bakar (ekrandan, 00:30:00).
  - Bacak numaraları (1-2-3) üreticiye göre değişir; veri sayfasından okunmalıdır.
- Shockley denklemi ve transfer eğrisi
  - $I_D = I_{DSS}\left(1 - \dfrac{V_{GS}}{V_P}\right)^2$ (ekrandan, 00:45:00).
  - $V_{GS} = 0$ ise $I_D = I_{DSS}$; $V_{GS} = V_P$ ise $I_D = 0$. Eğri doğrusal olmadığı için en az iki ara nokta daha hesaplanır.
  - Pratik noktalar: $V_{GS} = 0{,}3V_P$ için $I_D \approx I_{DSS}/2$; $V_{GS} = V_P/2$ için $I_D = I_{DSS}/4$ (ekrandan, 00:45:00).
- D-tipi MOSFET
  - Yapı: drain ve source n katkılı bölgelere bağlıdır, bu bölgeler bir n kanalıyla birleşir; kanal gate'e ince bir $\mathrm{SiO_2}$ yalıtkan katmanla bağlanır; n bölgeler p katkılı bir alttaş (substrate, SS) üzerindedir (ekrandan, 00:35:00).
  - Boşaltma modunda JFET ile aynı denklemle çalışır. Ek olarak pozitif $V_{GS}$ ile zenginleştirme modunda da çalışır ve $I_D > I_{DSS}$ olabilir (ekrandan, 00:45:00). JFET bu bölgede çalışmaz.
  - MOSFET sembolünde gate kanaldan ayrık çizilir ve alttaş ucu bulunur; alttaş okunun yönü kanal tipini gösterir.
- E-tipi MOSFET
  - Yapı: drain ve source n katkılı bölgelere bağlıdır, ama aralarında fiziksel kanal yoktur; gate p tipi alttaşa ince $\mathrm{SiO_2}$ katmanla bağlanır (ekrandan, 00:40:00).
  - Yalnız zenginleştirme modunda çalışır. n-kanallıda $V_{GS}$, eşik gerilimi $V_{GS(Th)}$'yi geçene kadar $I_D = 0$'dır; sonra akım doğrusal olmayan biçimde artar.
  - $I_D = k\,(V_{GS} - V_{GS(Th)})^2$, $k = \dfrac{I_{D(on)}}{(V_{GS(on)} - V_{GS(Th)})^2}$ (ekrandan, 00:45:00). $k$, BJT'deki $\beta$ gibi elemana özgü bir katsayıdır; veri sayfasındaki $I_{D(on)}$, $V_{GS(on)}$ ve $V_{GS(Th)}$ değerlerinden hesaplanır.
  - p-kanallı E-MOSFET'te $V_{GS}$ negatif verilir.
  - Sembolde kanal kesikli (tireli) çizgiyle gösterilir.
- VMOS ve CMOS (genel kültür)
  - VMOS: düzlemsel yapıya sahip, soğutma kapasitesi yüksek güç MOSFET'leri.
  - CMOS: n ve p kanallı MOSFET'lerin tek bir plaka üzerinde birlikte kullanılması; lojik devrelerde ve bellek birimlerinde yaygın.
- FET kutuplama (DC analiz)
  - Bütün FET'lerde $I_G = 0$ A, dolayısıyla $I_D = I_S$ alınır (BJT'de $I_B$ sıfır alınmaz, çünkü kontrolü o sağlar).
  - Sabit kutuplama: $V_{GS} = -V_{GG}$, $V_{DS} = V_{DD} - I_D R_D$, $V_S = 0$.
  - Kendi kendine kutuplama (self-bias): source'a $R_S$ bağlanır (ekrandan, 00:50:00). $V_{GS} = -I_D R_S$, $V_{DS} = V_{DD} - I_D(R_D + R_S)$. Doğru orijinden geçer.
  - Gerilim bölücülü kutuplama: $V_G = \dfrac{R_2 V_{DD}}{R_1 + R_2}$, $V_{GS} = V_G - I_D R_S$, $V_{DS} = V_{DD} - I_D(R_D + R_S)$ (ekrandan, 00:55:00).
  - Q noktası bulma adımları: (1) kutuplama doğrusunu iki noktayla çiz: $I_D = 0 \Rightarrow V_{GS} = V_G$; $V_{GS} = 0 \Rightarrow I_D = V_G/R_S$. (2) Transfer eğrisini $I_{DSS}$, $V_P$ ve hesaplanan ara noktalarla çiz. (3) Q noktası doğrunun eğriyi kestiği yerdir (ekrandan, 01:00:00). Bulunan $I_{DQ}$ ile $V_{DS}$ hesaplanır.
  - D-MOSFET kutuplama devreleri JFET'inkilerle aynıdır; fark, pozitif $V_{GS}$ ve $I_D > I_{DSS}$ ile de çalışabilmesidir (ekrandan, 01:05:00).
  - E-MOSFET geri beslemeli kutuplama: $I_G = 0$ olduğundan $V_{GS} = V_{DS} = V_{DD} - I_D R_D$; doğru noktaları $I_D = 0 \Rightarrow V_{GS} = V_{DD}$ ve $V_{GS} = 0 \Rightarrow I_D = V_{DD}/R_D$.
  - E-MOSFET gerilim bölücülü kutuplama: aynı üç denklem; transfer eğrisi $V_{GS(Th)}$'den başlar (ekrandan, 01:15:00).
  - p-kanallı elemanlarda eğrinin yönü ve eksen kesim noktaları ters döner.

## Hocanın Özellikle Vurguladığı Kısımlar

- FET gerilim kontrollü, BJT akım kontrollüdür
  - Hoca bunu "kesinlikle bilmemiz gereken farklılık" olarak vurguladı; FET'te kontrolü $V_{GS}$ sağlar.
- Bütün FET sorularının ortak yöntemi
  - Önce elemanın özelliklerinden (JFET ve D-MOSFET için Shockley, E-MOSFET için $k$'li denklem) transfer eğrisi çizilir.
  - Sonra devrenin direnç yapısından iki noktayla kutuplama doğrusu çizilir; kesişim Q noktasıdır.
  - $I_{DQ}$ ile $V_{DS}$ bulunur. Sorunun asıl zor kısmı devre konfigürasyonunu analiz etmektir.
- KCL ve KVL'nin önemi
  - Hoca, devre teorisindeki KCL ve KVL'nin yalnız o derse ait olmadığını, bütün elektronik devre çözümlerinde gerektiğini vurguladı.
- Gate akımı sıfırdır
  - $I_G = 0$ olduğu için $I_D = I_S$ alınır; bu, transistörden temel farktır.

## Kısa Tekrar Notları

- FET: gerilim kontrollü; BJT: akım kontrollü.
- FET: yüksek giriş empedansı, sıcaklığa daha az duyarlı, statik elektriğe daha duyarlı.
- JFET: $I_D = I_{DSS}(1 - V_{GS}/V_P)^2$; $V_{GS}=0 \to I_{DSS}$, $V_{GS}=V_P \to 0$.
- $0{,}3V_P \to I_{DSS}/2$; $V_P/2 \to I_{DSS}/4$.
- D-MOSFET: aynı denklem, ayrıca $V_{GS} > 0$ ile $I_D > I_{DSS}$.
- E-MOSFET: $I_D = k(V_{GS} - V_{GS(Th)})^2$, eşik altında $I_D = 0$.
- Self-bias: $V_{GS} = -I_D R_S$; gerilim bölücü: $V_{GS} = V_G - I_D R_S$.
- $V_{DS} = V_{DD} - I_D(R_D + R_S)$.
- Q noktası: kutuplama doğrusu ile transfer eğrisinin kesişimi.

## Detaylı Açıklamalar

- JFET'te pinch-off ve doyma
  - n-kanallı bir JFET'te $V_{GS} = 0$ iken drain'e pozitif gerilim verilirse kanaldaki elektronlar drain'e doğru çekilir ve gate'teki p bölgeleriyle kanal arasındaki boşluk bölgesi özellikle drain tarafında genişler. $V_{DS} = V_P$ olduğunda iki boşluk bölgesi neredeyse birleşir. Kanal tamamen kapanamadığından çok dar bir geçit kalır ve akım bu noktada en büyük değeri $I_{DSS}$'e ulaşır; $V_{DS}$ daha da artırılsa da akım kırılma gerilimine kadar yaklaşık sabit kalır.
  - $V_{GS}$ negatif yapılırsa (n-kanal için) gate'teki p bölgesi ile kanal arasındaki ters kutuplama artar, boşluk bölgesi daha erken büyür. Doyma daha küçük bir akım seviyesinde olur. $V_{GS} = V_P$ olduğunda kanal tamamen kapanır.
- D-MOSFET örneği (ekrandan, 01:05:00)
  - Devre: $V_{DD} = 18$ V; gate gerilim bölücüsü $R_1 = 110\ \text{MΩ}$ (üstte), $R_2 = 10\ \text{MΩ}$ (altta); $R_D = 1{,}8\ \text{kΩ}$, $R_S = 750\ \text{Ω}$; $I_{DSS} = 6$ mA, $V_P = -3$ V.
  - $V_G = 18 \cdot 10 / 120 = 1{,}5$ V.
  - Transfer eğrisi noktaları: $(0;\ 6\ \text{mA})$, $(-0{,}9\ \text{V};\ 3\ \text{mA})$, $(-1\ \text{V};\ 2{,}67\ \text{mA})$, $(-1{,}5\ \text{V};\ 1{,}5\ \text{mA})$, $(-3\ \text{V};\ 0)$.
  - Kutuplama doğrusu: $(1{,}5\ \text{V};\ 0)$ ve $(0;\ 2\ \text{mA})$.
  - Kesişim: $I_{DQ} \approx 3{,}1$ mA, $V_{GSQ} \approx -0{,}84$ V; $V_{DS} = 18 - 3{,}1\ \text{mA} \cdot 2{,}55\ \text{kΩ} \approx 10{,}1$ V (python ile kontrol edildi).
  - Ders sonrası not: Hoca $V_{GS} = -1$ V için akımı $24/9$ mA bulup "2,5 diyelim" dedi; doğrusu $24/9 \approx 2{,}67$ mA'dir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
