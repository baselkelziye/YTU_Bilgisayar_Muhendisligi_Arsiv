# Ders 2 Çalışma Özeti: 8086 Uç Tanımları, Veri Yolu Mandallama-Tamponlama ve Giriş-Çıkış Arayüzleri

## Genel Konular

- Bir mikroişlemciyi değerlendirme ölçütlerinin tekrarı
  - İşlemcinin "kaç bitlik" olduğu yazmaçlarının genişliğiyle belirlenir. 8086'da AX yazmacı AH ve AL diye ikiye ayrılabilen 16 bitlik bir yazmaçtır; bu yüzden 8086 16 bitlik bir işlemcidir.
  - Adres ucu sayısı $n$ ise $2^n$ hücre adreslenebilir. 8086'nın 20 adres ucu vardır: $2^{20}$ = 1 MB adres alanı.
  - Veri yolu genişliği de bir ölçüttür. 8086'nın 16 veri ucu vardır; bir yazmaca aynı anda 16 bit yüklenebilir.
- 8086'nın 40 uçlu yapısı ve en önemli uçları (ekrandan, 00:10:00)
  - AD0-AD15: adres ve veri için ortak (çoklanmış, multiplexed) uçlar. 40 uç sınırı yüzünden ayrı bir veri yolu yapılmamış, adres yolunun ilk 16 ucu veri yoluyla paylaştırılmıştır.
  - A16/S3-A19/S6: yalnız adres için ayrılmış uçlar; S3-S6 durum bitleriyle bu derste ilgilenilmez.
  - ALE (Address Latch Enable): ortak hattaki bilginin adres mi veri mi olduğunu karşı tarafa bildirir. ALE = 1 iken AD hatlarında adres, ALE = 0 iken veri vardır.
  - $\overline{RD}$ ve $\overline{WR}$: okuma ya da yazma yapılacağını bildirir, bellek veya çevre biriminin etkinleştirme ucunu tetikler. İkisi de 0'da etkindir.
  - IO/M (8086'da $M/\overline{IO}$): erişimin belleğe mi giriş-çıkışa mı olduğunu bildirir. Hocanın anlatımında 0 giriş-çıkış, 1 bellek demektir.
  - $DT/\overline{R}$: veri yönü. 1 ise veri gönderme (transmit), 0 ise veri alma (receive).
  - $\overline{DEN}$: veri yolu etkinleştirme; dıştaki veri yolu tamponlarını etkinleştirir (ekrandan, 00:25:00).
  - $\overline{BHE}$ (Bus High Enable): 0 olduğunda veri yolunun üst baytı (D8-D15) seçilir.
  - $MN/\overline{MX}$: çalışma modu. Derste minimum modda ($MN/\overline{MX}$ = 1) çalışılacak.
  - NMI: maskelenemeyen kesme; kesme bayrağına bakılmaksızın kabul edilir. INTR: maskelenebilen kesme isteği. $\overline{INTA}$: kesme onayı (karşılıklı el sıkışma).
  - READY: 1'de işlemci hazırdır; 0 gelirse işlemci bekleme durumuna geçer. $\overline{TEST}$: 0'da etkin, bir girişin gelip gelmediğini denetlemeye yarar.
  - RESET: işlemciyi sıfırlar ve kesme bayrağını da temizler. HOLD: işlemciyi bekletip yolları yüksek empedansa alan istek ucu.
- Uç adlarının başındaki "/" işareti
  - Uç adının üstündeki çizginin (değil işareti) sunumda başa kaymış hâlidir. O ucun 0'da etkin (aktif düşük) olduğunu gösterir.
- Senkron çalışma ve saat üreteci
  - 8086 senkron bir işlemcidir; bütün işlemler bir saat darbesiyle tetiklenir. Saat, 8284 saat üreteci entegresiyle üretilir (derste 5 MHz).
  - 5 MHz'lik saatin periyodu $1/(5\cdot10^6)$ s = 200 ns'dir.
  - Saat üreteci yalnız işlemciyi değil, sistemdeki bellek ve diğer entegreleri de senkronlar. Proteus'taki 8086 modeli saat devresini içinde barındırır.
- Veri yolu mandallama (latching) ve tamponlama (buffering) (ekrandan, 00:30:00)
  - Adres ve veri aynı hattan geçtiği için gönderilen adresin okuma/yazma çevrimi boyunca sabit tutulması gerekir. Bunun için mandal (latch) devresi kullanılır.
  - 74LS373 mandal: LE = 1 iken girişler doğrudan çıkışa geçer; LE = 0 olunca önceki değer tutulur; $\overline{OE}$ = 1 olursa çıkış yüksek empedanstadır. ALE bu entegrenin LE (şemada G) ucuna bağlanır.
  - 74LS245 çift yönlü yol alıcı-vericisi (octal bus transceiver): DIR = 1 ise A'dan B'ye, DIR = 0 ise B'den A'ya veri geçer; $\overline{G}$ (enable) 0'da etkindir.
  - 74LS244 sekizli tampon: 1G ve 2G düşükken çıkış girişi izler, yüksekken çıkış yüksek empedanstır (Z) (ekrandan, 00:35:00).
- Tamponlanmış 8086 sistem şeması (ekrandan, 00:55:00 ve 01:00:00)
  - Üç adet 74373: biri $\overline{BHE}$ ve A16-A19'u, ikisi AD0-AD15'in adres kısmını tutar. G uçları ALE'ye, $\overline{OE}$ uçları toprağa bağlıdır. Çıkışlar tamponlanmış adres yolunu oluşturur.
  - İki adet 74245: D0-D7 ve D8-D15 için. DIR uçları $DT/\overline{R}$'ye, G uçları $\overline{DEN}$'e bağlıdır. Çıkışlar veri yolunu oluşturur.
  - Bir adet 74244: $M/\overline{IO}$, $\overline{RD}$ ve $\overline{WR}$ sinyallerini tamponlayarak denetim yolunu oluşturur.
- Bellek ve çevre birimi içeren örnek sistem (ekrandan, 01:05:00)
  - 8284A saat üreteci CLK, READY ve RESET'i verir. ALE mandalı, $DT/\overline{R}$ ve $\overline{DEN}$ alıcı-vericiyi sürer.
  - 2142 RAM (1K×8, iki banka), 2716-2 PROM (2K×8) ve bir çevre birimi aynı adres, veri ve denetim yollarına bağlıdır. RAM'in iki bankası $\overline{BHE}$ ve A0 ile seçilir; böylece 8 bitlik parçalardan 16 bitlik veri yolu kurulur.
- Okuma ve yazma zamanlaması (basitleştirilmiş)
  - Okuma: ALE 1 olur ve adres AD hattına konur; ALE 0'a iner, $\overline{RD}$ 0'a çekilir. Bir gecikmeden sonra bellek veriyi aynı hatta koyar ve işlemci okur. Okuma $\overline{RD}$ tekrar 1 olana kadar sürer.
  - Yazma: adres gönderilir, sonra $\overline{WR}$ ile birlikte veri hemen hatta konur. Veri işlemcinin içinden geldiği için okumadaki bekleme olmaz.
- Yazmaç, segment ve bayrak tekrarı
  - Genel amaçlı yazmaçlar: AX (16 bit akümülatör, çarpma ve bölmede gizli işlenen), BX (dizi başlangıç adresi), CX (döngü ve kaydırma sayacı), DX (veri yazmacı). SI, DI, SP, BP indisleme için kullanılır.
  - Segment yazmaçları (ekrandan, 01:15:00): CS - IP ile; DS - BX, SI, DI ile; ES - DS gibi; SS - BP ve SP ile.
  - Fiziksel adres: segment değeri 16 ile çarpılır (bir onaltılık basamak sola kaydırılır) ve ofset eklenir: DS = 1230H, SI = 0045H için 12300H + 0045H = 12345H.
  - Bayraklar: CF elde, PF eşlik (birlerin sayısı çiftse 1), AF 4 bitlik yarım elde, ZF ve SF karşılaştırma/çıkarma sonrası denetlenir, IF kesmeleri açar/kapatır, DF dizi işlemlerinde yön, OF taşma.
- Çevre birimleri ve IN/OUT komutları
  - Çevre birimi bellekten farklıdır: buton bilgi giren, LED bilgi çıkaran bir çevre birimidir. Çevre birimi de bir adres bölgesine yerleştirilir.
  - LED yakmak için OUT, buton okumak için IN komutu kullanılır. Port numarası doğrudan verilebilir (ör. 8. porttan AL'ye ya da AX'e okuma, AL'den 8. porta yazma) ya da port adresi DX ile verilebilir.
- Isolated I/O ve memory mapped I/O (ekrandan, 01:20:00)
  - Isolated (ayrık) I/O: 1 MB bellek (00000H-FFFFFH) ile 64 KB giriş-çıkış alanı (0000H-FFFFH) ayrıdır. Adresler çakışabileceği için $M/\overline{IO}$ ucu hangisine erişildiğini seçer. Giriş-çıkışa IN/OUT ile erişilir.
  - Memory mapped (bellek eşlemeli) I/O: giriş-çıkış birimleri bellek alanının bir bölgesine yerleştirilir; o bölge belleğe kullanılamaz. Ayrı bir seçme ucuna gerek kalmaz ve MOV gibi sıradan bellek komutlarıyla erişilir.
- Düğme arayüzü (ekrandan, 01:25:00)
  - Kural: düğmeye basılmadığında işlemci ucunda geçerli bir lojik 1 seviyesi olmalı, basıldığında uç 0'a inmelidir.
  - Doğru bağlantı, +5 V'a 10 kΩ'luk direnç (pull-up) ile bağlı uç ve bu ucu toprağa çeken düğmedir.
  - Kontak sıçraması (bouncing): basma anında sinyal titreşir. Yazılımda gecikme (delay) ile ya da donanımda çapraz bağlı NAND kapılarından oluşan bir flip-flop ile (hardware debounce switch) giderilir (ekrandan, 01:35:00).
- LED arayüzü
  - LED doğrudan işlemci ucuyla sürülmemelidir; işlemcinin verebileceği akım küçüktür. LED bir transistör üzerinden sürülür, işlemci yalnız transistörün baz akımını tetikler.

## Hocanın Özellikle Vurguladığı Kısımlar

- Çevre birimi entegrelerinin (port, sayıcı, kesme entegreleri) programlanması doğrudan uç bağlantılarını bilmeye dayanır; bu yüzden uç tanımları önemlidir.
  - Hoca ALE'yi "çok önemli" diye ayırdı: çoklanmış yolda karşı taraf hattaki bilginin adres mi veri mi olduğunu ancak ALE ile anlar.
- Mandallamanın neden yapıldığı ve ALE'nin nasıl denetlendiği anlaşılmalıdır.
  - Sonraki laboratuvarlarda bu devre hazır verilecek, ama mantığını bilmek gerekir.
- Isolated ve memory mapped I/O ayrımında $M/\overline{IO}$ ucunun rolü önemlidir.
- Düğme bağlama kuralı unutulmamalıdır: basılmadığında 1, basıldığında 0.
  - Hoca bu kuralın devre tasarımı sorularında istenebileceğini belirtti.
- Uç adlarının önündeki "/" işareti ucun 0'da etkin olduğunu gösterir; uçlar tanımlanırken buna dikkat edilmelidir.

## Kısa Tekrar Notları

- 8086: 16 bit yazmaç, 16 bit veri yolu, 20 bit adres yolu, 1 MB adres alanı, 40 uç.
- AD0-AD15 adres/veri ortak; A16-A19 yalnız adres.
- ALE = 1 adres, ALE = 0 veri; adres 74373 mandalında tutulur.
- 74245: DIR = 1 A→B, DIR = 0 B→A; DIR ← $DT/\overline{R}$, $\overline{G}$ ← $\overline{DEN}$.
- 74244: $\overline{G}$ düşük → geçir, yüksek → Z.
- $\overline{BHE}$ = 0 → üst bayt (D8-D15) seçili.
- $M/\overline{IO}$: 1 bellek, 0 giriş-çıkış.
- $DT/\overline{R}$: 1 gönder, 0 al.
- NMI maskelenemez, INTR IF'e bağlıdır.
- 5 MHz saat → 200 ns periyot.
- Fiziksel adres = segment × 10H + ofset (1230H:0045H → 12345H).
- Isolated I/O: ayrı 64 KB alan, IN/OUT. Memory mapped I/O: bellekte ayrılmış alan, MOV.
- Düğme: pull-up dirençli bağlantı; basılı = 0. Kontak sıçraması delay ya da NAND flip-flop ile giderilir.
- LED: transistör üzerinden sürülür.

## Detaylı Açıklamalar

- Çoklanmış yolun sıralı kullanımı
  - Bir bellek hücresine veri yazmak için önce hangi hücrenin seçileceği (adres), sonra yazılacak veri gönderilmelidir. 8086'da ikisi aynı AD0-AD15 hatlarından gittiği için işlem sıralıdır. ALE 1'e çıktığında hatta adres vardır ve 74373 mandalı şeffaftır, adres doğrudan çıkışa geçer. ALE 0'a indiğinde mandal son adresi tutar; artık hat veri için serbesttir. Böylece adres bellek tarafında sabit kalırken veri aynı hattan aktarılır.
  - Slaytta (ekrandan, 00:30:00) da belirtildiği gibi bellek ve giriş-çıkış birimleri adresin bütün okuma/yazma çevrimi boyunca geçerli ve sabit kalmasını ister. Mandallama yapılmazsa adres değişir ve veri yanlış yere yazılır ya da yanlış yerden okunur.
  - Şemadaki mandalın ucunun "G" yazılması bir öğrencinin "toprak (ground) olduğu için mi" sorusuna yol açtı; hoca bunun toprak değil, doğruluk tablosundaki LE (latch enable) ucu olduğunu söyledi.
- Yön denetimi
  - 74245 veri yolunun hangi yönde aktığını belirler. $DT/\overline{R}$ doğrudan DIR ucuna bağlıdır: işlemci veri gönderirken (yazma) $DT/\overline{R}$ = 1 olur ve veri A tarafından (işlemci) B tarafına (sistem veri yolu) geçer; okumada $DT/\overline{R}$ = 0 olur ve veri ters yönde akar. $\overline{DEN}$ ise alıcı-vericinin etkinleştirme ucunu 0'da etkinleştirir.
- Örnek bellek sistemi
  - Şemada (ekrandan, 01:05:00) 2142 RAM'in iki bankasının seçme uçları $\overline{BHE}$ ve A0'dan gelir. Bellek parçaları 8 bit genişliğindedir; 16 bitlik veri yolu, biri üst biri alt baytı taşıyan iki parçanın birlikte seçilmesiyle elde edilir. PROM yalnız okunur; bu yüzden üzerinde yazma ucu yoktur, yalnız OE ucu vardır.
- Isolated ve memory mapped I/O karşılaştırması
  - Ayrık yapıda giriş-çıkış için ayrı bir adres alanı vardır ve bellek alanından hiçbir yer harcanmaz; ama $M/\overline{IO}$ ucunun denetlenmesi ve IN/OUT komutlarının kullanılması gerekir. Bellek eşlemeli yapıda bu uca gerek yoktur, giriş-çıkış birimine sıradan bir bellek hücresi gibi (MOV AL, [adres]) erişilir; buna karşılık bellek alanının bir bölümü giriş-çıkışa ayrılır.
- Düğme bağlantılarının çözümlemesi
  - Derste altı bağlantı (a-f) karşılaştırıldı. Doğrudan +5 V'a bağlı düğme (a) ya da toprağa doğrudan bağlı uç (b) basılmadığında 0 verir; pull-down dirençli bağlantı (c) basılınca 1 verir; toprağa bağlı tek düğme (d) hiç 1 üretmez. Ucu doğrudan +5 V'a bağlı bağlantı (e) basılmadığında 1, basılınca 0 verir ama girişe doğrudan 5 V vermek risklidir. 10 kΩ'luk pull-up dirençli bağlantı (f) hem kurala uyar hem de girişi korur; doğru cevap budur.
- Kontak sıçraması
  - Mekanik düğme kapanırken birkaç kez açılıp kapanır. Bu titreşim yazılımda port belirli bir gecikmeden sonra yeniden okunarak, donanımda ise iki konumlu bir anahtar ve çapraz bağlı iki NAND kapısıyla kurulan bir SR mandalıyla giderilir. Proteus benzetiminde bu etki görülmez, gerçek devrede görülür.
- Ders sonrası notlar
  - Hoca 5 MHz'lik periyodu önce "0,02 mikrosaniye" dedi, sonra 200 ns'ye düzeltti; doğrusu 0,2 µs = 200 ns'dir.
  - Hoca 74244'ün 1G/2G yüksekken "mandalladığını" söyledi; slayttaki doğruluk tablosuna göre bu durumda çıkış yüksek empedanstır (Z). 74244 bir tampondur, mandal değildir.
  - Hoca NMI anlatırken IF'i "instruction flag" diye andı; IF, kesme (interrupt) bayrağıdır.
  - Hoca trap bayrağını "kesme oluşmasını engelleyen bit" diye tanıttı; TF büyük olasılıkla tek adım (single-step) çalışmayı açan iz bayrağıdır, maskelenebilir kesmeleri kapatan IF'tir.
  - Uç şemasında ilgili uç IO/M diye yazılıdır; 8086'da bu uç büyük olasılıkla $M/\overline{IO}$'dur (8088'de $IO/\overline{M}$). Hocanın verdiği anlam (1 bellek, 0 giriş-çıkış) $M/\overline{IO}$ ile uyumludur ve tamponlama şemasında da $M/\overline{IO}$ yazar.
  - Örnek sistem şemasındaki bellekler 1K×8 (RAM) ve 2K×8 (PROM) olarak yazılıdır; hoca bunu "8 kilobaytlık parçalar" diye okudu, oradaki 8 bit genişliği gösterir.
  - Hoca segment örneğinde sözlü olarak "1238" dedi; slayttaki değer DS = 1230H'dir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
