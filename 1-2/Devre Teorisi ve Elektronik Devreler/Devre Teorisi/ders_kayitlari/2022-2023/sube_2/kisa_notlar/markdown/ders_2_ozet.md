# Ders 2 Çalışma Özeti

## Genel Konular

- Önceki dersin kısa tekrarı
  - Akım, gerilim ve direnç su benzetmesiyle somutlaştırılmıştı: akımın oluşması için iki nokta arasında potansiyel farkı gerekir; potansiyel farkı olmayan iki nokta arasında akım akmaz.
  - Ohm yasası $V = I \cdot R$, akımın tanımı $i = \dfrac{dq}{dt}$ (yükün zamana göre değişimi, bir tür "debi") ve güç $P = V \cdot I$ hatırlatıldı.
- Özdirenç (resistivity, $\rho$)
  - Malzemenin akımı ne kadar sönümlediğini gösteren, malzemeye bağlı bir katsayıdır. Birimi $\Omega\cdot\mathrm{cm}$.
  - Oda sıcaklığında (300 K) bazı değerler (ekrandan, 00:10:00):

    | Malzeme | Özdirenç ($\Omega\cdot$cm) | Kullanım |
    |---|---|---|
    | Gümüş | $1.64\times10^{-8}$ | İletken |
    | Bakır | $1.72\times10^{-8}$ | İletken |
    | Alüminyum | $2.8\times10^{-8}$ | İletken |
    | Altın | $2.45\times10^{-8}$ | İletken |
    | Karbon (grafit) | $4\times10^{-5}$ | İletken |
    | Germanyum | $0.47$ | Yarı iletken |
    | Silisyum | $640$ | Yarı iletken |
    | Kağıt | $10^{10}$ | Yalıtkan |
    | Mika | $5\times10^{11}$ | Yalıtkan |
    | Cam | $10^{12}$ | Yalıtkan |
    | Teflon | $3\times10^{12}$ | Yalıtkan |

  - Bakır, hem ucuz hem özdirenci düşük olduğu için iletim hatlarında kullanılır; gümüş daha iyi iletir ama pahalıdır.
  - Yarı iletken: normalde yalıtkan gibi davranan, uygun koşul (gerilim) sağlanınca iletime geçen malzeme. Diyot ve transistör bu malzemelerden (germanyum, silisyum) yapılır; ayrıntısı Elektronik Devreler dersindedir.
- Direnç ve fiziksel boyutlar
  - $R = \rho \dfrac{L}{A}$; $L$ taşıyıcıların hareket ettiği uzunluk, $A$ kesit alanı (ekrandan, 00:15:00).
  - Uzunluk arttıkça direnç doğru orantılı artar; kesit alanı büyüdükçe direnç azalır.
  - Kesit alanı sınırsız büyütülemez: kablo kanalları, manyetik alan, gürültü ve maliyet gibi etkiler yüzünden standart kalınlıklar kullanılır.
- Birimler
  - $\mathrm{mA}\times\mathrm{k}\Omega = \mathrm{V}$ (çünkü $10^{-3}\cdot10^{3} = 1$). Akım birimi amper, coulomb/saniyedir.
- Kısa devre ve açık devre
  - Kısa devre: $R = 0\ \Omega$. Ne kadar akım geçerse geçsin $v = iR = 0$ V (ekrandan, 00:20:00).
  - Açık devre: $R = \infty$. Gerilim ne olursa olsun akım sıfırdır (anahtarın açık olması gibi).
  - Kısa devrede akım olabilir ama gerilim olmaz; açık devrede gerilim olabilir ama akım olmaz.
  - İkisinde de harcanan güç sıfırdır. Slaytta $p_{sc} = v^2R = (0\,\mathrm{V})^2(0\,\Omega) = 0$ W ve $p_{oc} = i^2/R = (0\,\mathrm{A})^2/(\infty\,\Omega) = 0$ W yazılıdır (ekrandan, 00:30:00).
  - Ders sonrası not: Slayttaki iki ifade boyutça hatalıdır; doğru biçimler $p_{sc} = i^2R = i^2\cdot 0 = 0$ W ve $p_{oc} = v^2/R = v^2/\infty = 0$ W'tır. Sonuç (sıfır güç) değişmez.
  - Bir dirence paralel bağlı kısa devre, o kolu devre dışı bırakır: paralel kolların gerilimi eşit olmak zorunda olduğu için direnç üzerinde de gerilim oluşmaz ve akım kısa devre kolundan geçer.
- İletkenlik (conductance, $G$)
  - $G = R^{-1} = \dfrac{i}{v}$, birimi siemens (S) ya da mho ($\mho$) (ekrandan, 00:25:00).
  - $G = \dfrac{A\sigma}{L}$; $\sigma$ iletkenlik katsayısı (conductivity), özdirencin tersidir: $\sigma = 1/\rho$.
- Dirençte güç
  - $P = VI = I^2R = \dfrac{V^2}{R}$; iletkenlikle $P = V^2G = \dfrac{I^2}{G}$.
  - Kaynakların ürettiği güç negatif, dirençlerin tükettiği (dissipated, absorbed) güç pozitif işaretlenir.
  - Pratikte dirençte harcanan güç ısı (ve ampulde ışık) olarak dışarı verilir.
- Devre terminolojisi (ekrandan, 00:50:00)
  - Düğüm (node): iki ya da daha fazla elemanın ortak bağlantı noktası. Arada eleman olmayan iletkenle birleşen noktalar aynı düğümdür.
  - Yol (path): düğümlerin tekrar etmediği güzergah, örneğin $1\to3\to2$.
  - Döngü/çevre (loop): başladığı düğümde biten yol, örneğin $3\to1\to2\to3$.
  - Dal (branch): tek bir eleman ve iki ucundaki düğümler, örneğin $1\to2$, $1\to3$, $3\to2$.
  - Devre elemanı: direnç, akım ve gerilim kaynakları, ileride kondansatör ve bobin; düğümleri birbirinden ayıran her şey.
- Kirchhoff'un Akım Yasası (KCL)
  - Bir düğüme giren akımların toplamı çıkan akımların toplamına eşittir; denk olarak düğümdeki akımların cebirsel toplamı sıfırdır.
  - Örnek: $i_A + i_B = i_C + i_D \Rightarrow i_A + i_B - i_C - i_D = 0$.
  - Akım yönleri keyfî kabul edilir; sonuç negatif çıkarsa akım gerçekte ters yöndedir.
- Kirchhoff'un Gerilim Yasası (KVL)
  - Enerjinin korunumuna dayanır: bir döngüdeki elemanların gerilimlerinin cebirsel toplamı sıfırdır, $\sum_{m=1}^{M} v_m = 0$; ya da $\sum v_{\text{düşüm}} = \sum v_{\text{yükselme}}$ (ekrandan, 01:10:00).
  - Slayttaki örnekte $-v_1 + v_2 - v_3 = 0$ ya da ters yönde $v_1 - v_2 + v_3 = 0$; dolaşma yönü sonucu değiştirmez.
- Üreten ve tüketen eleman
  - Akım bir elemana $+$ ucundan girip $-$ ucundan çıkıyorsa eleman güç tüketir (direnç her zaman böyledir); akım $+$ ucundan çıkıyorsa eleman güç üretir.
  - Bir gerilim kaynağı da, devredeki diğer kaynaklar baskın gelirse, tüketici duruma geçebilir (telefon bataryasının şarj edilmesi gibi).

## Hocanın Özellikle Vurguladığı Kısımlar

- KCL ve KVL bütün devre analizinin temelidir
  - İleride görülecek düğüm gerilimleri ve çevre akımları yöntemleri tamamen KCL ve KVL üzerine kurulur; bu yüzden iyi anlaşılmaları gerekir.
  - KCL'deki C "current" (akım), KVL'deki V "voltage" (gerilim) kelimesinden gelir.
- Birimlere dikkat
  - mA ile k$\Omega$ çarpımının V verdiği gibi önek dönüşümleri doğru yapılmalıdır; birim hatası sınavda puan kaybettirir.
- Negatif sonuç yön demektir
  - KCL ya da KVL sonucunda bir akım ya da gerilim negatif çıkarsa, yanlış bir şey yapılmış değildir; o büyüklüğün gerçek yönü (ya da kutbu) kabul edilenin tersidir.
- Paralel kollarda gerilim eşittir
  - Bir elemana doğrudan paralel olan bir gerilim, KVL'de o elemanın gerilimi olarak kullanılabilir. Araya seri bir direnç girerse bu artık geçerli değildir; o direncin gerilimi de hesaba katılmalıdır.
- Kısa devre öbür kolu devre dışı bırakır
  - Kısa devre ile paralel bağlı bir koldan akım geçmez, o kolda gerilim oluşmaz.

## Kısa Tekrar Notları

- $V = IR$, $i = dq/dt$, $P = VI = I^2R = V^2/R$.
- $R = \rho L/A$; $G = 1/R = A\sigma/L$, $\sigma = 1/\rho$; birim S ya da $\mho$.
- Kısa devre: $R=0$, $v=0$; açık devre: $R=\infty$, $i=0$; ikisinde de $p=0$.
- Düğüm, yol, döngü, dal tanımları; arada eleman yoksa iki nokta aynı düğümdür.
- KCL: $\sum i_{\text{giren}} = \sum i_{\text{çıkan}}$.
- KVL: döngüde $\sum v = 0$.
- Akım $+$ uçtan giriyorsa eleman tüketir (pozitif güç), $+$ uçtan çıkıyorsa üretir (negatif güç).
- Negatif çıkan sonuç, kabul edilen yönün ters olduğunu gösterir.

## Detaylı Açıklamalar

- Kısa devre sezgisi
  - Bir tost makinesinin içindeki direnç, üzerinden geçen akımla ısınarak makineyi ısıtır. Bu direnç bozulup devre kısa devreye dönerse akım çok büyür; sigorta içindeki ince tel bu yüksek akımla kopar ve evin hattını keser. Teoride direnç sıfırken akım sınırsız büyür, gerilim ise sıfırdır.
  - Hoca bunu "dikenli yol ve asfalt yol" benzetmesiyle anlattı: akım direnç olmayan yolu seçer, paralel koldaki direnç devre dışı kalır.
- KCL örnekleri
  - Example-01 (ekrandan, 01:15:00): 10 V gerilim kaynağı 3 A veriyor; $R_2$'den aşağı 2 A geçiyor; sağda 5 A akım kaynağı var. Üst düğümde $3 = 2 + 1$, yani $R_1$ sonrasından sağa 1 A gider; $R_3$'ün üst düğümünde $1 + 5 = i$ olduğundan $R_3$ akımı $i = 6$ A.
  - Example-02 (ekrandan, 01:20:00): Tek düğüm, giren $i_A, i_B$, çıkan $i_C, i_D, i_E$.
    - a) $i_A = 1$ A, $i_D = -2$ A, $i_C = 3$ A, $i_E = 4$ A: $1 + i_B = 3 + (-2) + 4 \Rightarrow i_B = 4$ A.
    - b) Bütün verilenler $-1$ A: $-1 - 1 = -1 - 1 + i_E \Rightarrow i_E = 0$, yani o koldan akım geçmez.
  - Example-03 (ekrandan, 01:25:00): Düğüme $1.9$ mA ($R_3$), $0.5$ mA ($R_1$) ve kaynaktan $I$ giriyor, $R_2$'den 3 mA çıkıyor: $I = 3 - (1.9 + 0.5) = 0.6$ mA; kaynak güç üretir. Hoca $R_2$ akımını 2 mA alarak değiştirdi: $2.4 + I = 2 \Rightarrow I = -0.4$ mA; akım gerçekte kaynağa $+$ ucundan girer, kaynak tüketir.
  - Example-04 (ekrandan, 01:30:00): $R_2$ akımı (3 mA) düğüme giriyor, $R_3$ akımı (1.9 mA) çıkıyor: $3 + 0.5 + I = 1.9 \Rightarrow I = -1.6$ mA. Kaynak 1.6 mA'i $+$ ucundan alır, yani güç soğurur (absorb).
- KVL örnekleri
  - Example-06 (ekrandan, 01:35:00 ve 01:40:00): Sol devre: 5 V ve 7 V kaynak, 100 $\Omega$ direnç. $v_x = 5 + 7 = 12$ V, $i_x = 12/100 = 0.12$ A $= 120$ mA. Sağ devre: 3 V ve 1 V kaynak, 10 $\Omega$. KVL: $-3 - 1 - v_x = 0 \Rightarrow v_x = -4$ V, $i_x = -0.4$ A; yani gerçek kutup ve akım yönü kabul edilenin tersidir.
  - Example-07 (ekrandan, 02:00:00): a) $4 - 36 + v_{R2} = 0 \Rightarrow v_{R2} = 32$ V. b) $-32 + 12 + 14 + v_x = 0 \Rightarrow v_x = 6$ V.
  - Example-08 (ekrandan, 02:05:00): a) $-8 - 12 + v_{R2} = 0 \Rightarrow v_{R2} = 20$ V. b) $v_{R1} = 1$ V iken $-20 + 7 - 9 - v_2 - 3 + v_{R1} = 0 \Rightarrow v_2 = -24$ V.
    - Ders sonrası not: Hoca aynı döngüyle $v_x$ sorulsaydı sonucun 21 V olacağını söyledi; $-20 + 7 - 9 + v_x = 0$ denkleminden doğrusu $v_x = 22$ V'tur.
  - Example-09 (ekrandan, 02:10:00): 60 V kaynak, 5 A akan 8 $\Omega$, 10 $\Omega$, 4 $\Omega$, 2 $\Omega$ ve $i_x$ akım kaynağı. $v_8 = 40$ V, $v_{10} = 60 - 40 = 20$ V, $i_{10} = 2$ A, $i_4 = 5 - 2 = 3$ A, $v_4 = 12$ V, $v_x = 20 - 12 = 8$ V. Ayrıca $i_2 = 8/2 = 4$ A olduğundan $i_x = 4 - 3 = 1$ A.
  - Example-10: 5 V kaynak, $R_1$ ve 3 V'luk paralel kol içeren devrede KVL ile $v_{R1} = 2$ V bulundu. <!-- BELİRSİZ: Bu örneğin devre şeması karelerde yok; kutuplar altyazıdan tam çıkmıyor. -->
  - Example-11 (ekrandan, 02:15:00): 11.5 V kaynak, $R_1$ üzerinde $+2.4$ V$-$, $R_2 = 4.7$ k$\Omega$, $R_3 = 1.1$ k$\Omega$, 1 mA akım kaynağı (üzerinde 8 V). Sol döngü: $v_{R2} = 11.5 - 2.4 = 9.1$ V, $i_{R2} = 9.1/4.7\text{k} \approx 1.94$ mA. Sağ döngü: $v_{R3} = 9.1 - 8 = 1.1$ V, $i_{R3} = 1$ mA (akım kaynağıyla seri olduğu için aynı akım).
    - Ders sonrası not: Hoca $R_3$ akımı ile akım kaynağının akımını toplayıp 2 mA, ana kol akımını da 3.94 mA buldu. $R_3$ ile akım kaynağı seridir, aynı 1 mA akımı taşır; $R_1$'den geçen ana kol akımı $1.94 + 1 \approx 2.94$ mA'dir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
