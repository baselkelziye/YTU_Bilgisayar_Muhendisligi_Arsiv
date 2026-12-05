# Ders 5 Çalışma Özeti

## Genel Konular

- Kombinasyonel devrelerin tekrarı
  - Kombinasyonel devre, farklı lojik kapılardan oluşan ve bellek ya da saklama elemanı kullanmayan devredir. Çıkış yalnız o andaki girişlere bağlıdır: Output $= f(\text{input})$ (ekrandan, 00:05:00).
  - Birden fazla giriş ($A, B, C$) ve bir ya da daha fazla çıkış ($X, Y$) olabilir. Önceki ya da sonraki durumdan söz edilmez; çıkış, $t$ anındaki girişlerle belirlenir.
- Aritmetik devrelerin kısa tekrarı
  - Yarı toplayıcı: iki tane birer bitlik sayıyı ($A$, $B$) toplar; toplam $S$ ve elde $C$ çıkışı vardır. Blok diyagramda bir kutu olarak gösterilir.
  - Tam toplayıcı: $A$, $B$ ve önceki basamaktan gelen elde $C_i$ girişlerini alır, $S$ ve bir sonraki basamağa aktarılan $C_{out}$ çıkışlarını üretir. Onluk sistemde birler basamağından onlar basamağına elde aktarılması gibi düşünülür.
  - Yarı çıkarıcı ve tam çıkarıcı: fark çıkışı $D$ ve ödünç (borrow) çıkışı $B$ vardır.
  - Paralel tam çıkarıcı: dört tam çıkarıcı kutusu zincirlenir; her kutunun girişleri $a_i$, $b_i$ ve ödünç girişi $B_{gi}$, çıkışları $B_i$ (ödünç) ve $F_i$ (fark) olur. En sağdaki kutuda $B_{g0} = 0$'dır ve her $B_i$ bir soldaki kutunun ödünç girişine bağlanır (ekrandan, 00:10:00).
  - Toplayıcı-çıkarıcı: tam toplayıcılar ve $M$ bitine bağlı XOR kapıları kullanılır. Çıkarma için ikinci sayının tümleyeni alınır, ilk sayıyla toplanır ve elde girişinden $+1$ verilir; böylece $A + \bar B + 1 = A - B$ elde edilir.
- Enable (etkinleştirme) ucu
  - Enabling, giriş sinyalinin çıkışa geçmesine izin verir; disabling, girişin geçmesini engeller ve çıkışa sabit bir değer koyar. Disable durumunda çıkış Hi-Z (üç durumlu tamponlar ve iletim kapılarında), 0 ya da 1 olabilir (ekrandan, 00:15:00).
  - (a) VE kapısıyla: $F = X \cdot EN$. $EN = 0$ iken $F = 0$ (disable), $EN = 1$ iken $F = X$.
  - (b) VEYA kapısıyla: $EN$ önce bir değilden geçer, $F = X + \overline{EN}$. $EN = 0$ iken $F = 1$ (disable), $EN = 1$ iken $F = X$.
  - Yani VE kapısında maskeleme değeri 0, VEYA kapısında 1'dir. Bazı entegreler enable 0 iken çalışır (sıfırda aktif); bu yüzden "enable her zaman 1'de çalışır" diye düşünülmemelidir.
- Kod çözücü (decoder)
  - Girişteki $n$ bitlik ikilik sayının onluk karşılığı olan çıkış ucundan 1 (ters çalışan türde 0), diğer uçlardan 0 (ters türde 1) alınmasını sağlar.
  - $n$ girişli bir kod çözücünün $2^n$ çıkışı olur; "$n$'ye $2^n$" ya da "$n \times 2^n$" kod çözücü diye anılır (örn. 3'e 8, 1'e 2).
  - 1'e 2 kod çözücü: $D_0 = \bar A$, $D_1 = A$; içinde yalnız bir değil kapısı vardır (ekrandan, 00:20:00).
  - 2'ye 4 kod çözücü: $D_0 = \bar A_1 \bar A_0$, $D_1 = \bar A_1 A_0$, $D_2 = A_1 \bar A_0$, $D_3 = A_1 A_0$. Slayta göre iki tane 1'e 2 kod çözücü ve dört VE kapısından oluşur (ekrandan, 00:25:00).
  - Genişletme: 2'ye 4 kod çözücünün dört çıkışı, en anlamlı bit $A_2$ ve onun tümleyeniyle sürülen sekiz VE kapısına bağlanarak 3'e 8 kod çözücü elde edilir. $A_2 = 0$ iken üst dört çıkış ($D_0$-$D_3$), $A_2 = 1$ iken alt dört çıkış ($D_4$-$D_7$) çalışır. <!-- BELİRSİZ: 3'e 8 genişletme slaytı karelerde yok; yapı altyazıdaki anlatımdan kuruldu ve python ile doğrulandı -->
- Enable uçlu kod çözücü
  - Kod çözücünün çıkışlarına enable devreleri eklenir. 2'ye 4 kod çözücüde $EN = 0$ iken girişler ne olursa olsun ($X$) bütün çıkışlar 0'dır; $EN = 1$ iken normal tablo geçerlidir (ekrandan, 00:30:00).
  - Blok diyagramda enable ucunda ya da çıkışlarda bulunan yuvarlak (bubble) "sıfırda aktif" anlamına gelir. Enable ucundaki bubble entegrenin 0'da mı 1'de mi etkinleşeceğini, çıkışlardaki bubble seçilen çıkıştan 0 mı 1 mi alınacağını gösterir.
- Kodlayıcı (encoder)
  - Kod çözücünün tersidir. Hazır bir "n'ye m" entegresi gibi değil, adım adım doğruluk tablosu çıkarılıp her çıkış biti için kapı devresi kurularak tasarlanır.
  - Onluktan BCD'ye kodlayıcı: 0-9 arası onluk girişler ($D_0$-$D_9$) dört bitlik BCD çıkışına ($A_3A_2A_1A_0$) çevrilir. $D_i$ girişi, $i$'nin ikilik değerinde $A_j$ biti 1 ise $A_j$ denkleminde yer alır (ekrandan, 00:35:00).
  - Öncelikli kodlayıcı (priority encoder) adı geçti, ayrıntısı sonraya bırakıldı.
- Çoğullayıcı (multiplexer)
  - Seçici entegredir: birden fazla girişten (2, 4, 8, 16) seçme uçlarıyla seçilen birini doğrudan tek çıkışa aktarır. "2'ye 1", "4'e 1", "8'e 1", "16'ya 1" çoğullayıcı diye anılır.
  - 2'ye 1 çoğullayıcı: $Y = \bar S I_0 + S I_1$.
  - 4'e 1 çoğullayıcı: seçme uçları $S_1, S_0$ bir 2'ye 4 kod çözücüyü sürer; kod çözücü çıkışları $I_0$-$I_3$ ile VE'lenir ve dört VE kapısının çıkışı bir VEYA kapısında birleşir ("4 x 2 AND-OR") (ekrandan, 00:40:00).
  - 8 girişte 3 seçme ucu, dolayısıyla içerde 3'e 8 kod çözücü bulunur.
- Demultiplexer: çoğullayıcının tersi olduğu söylendi, ayrıntısı sonraya bırakıldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Enable ucu bu entegrelerde çok kullanılacak
  - Enable, entegrenin çalışıp çalışmayacağını belirleyen uçtur. Hangi değerde aktif olduğu (0 ya da 1) devreye göre değişir; ezberlenmemeli, şemadan okunmalıdır.
- Bubble'lar kod çözücüde çok önemli
  - Çıkıştaki bubble doğruluk tablosunda seçilen çıkışın 0 mı 1 mi üreteceğini, enable'daki bubble entegrenin 0'da mı 1'de mi etkin olacağını gösterir. En çok karıştırılan noktalardan biridir.
- Kod çözücü ile çoğullayıcı farkı
  - Kod çözücüde çıkışta seçilen uçtan sabit 0 ya da 1 alınır (girişteki ikilik sayı "çözülür"). Çoğullayıcıda ise seçilen girişteki veri, ne ise o, çıkışa aktarılır. Çoğullayıcının içinde bir kod çözücü vardır; fazlası, seçilen girişin verisini çıkarmasıdır.
- Kod çözücü ve çoğullayıcı mutlaka öğrenilmeli
  - Bu iki hazır entegre üzerinde ileride örneklerle durulacağı söylendi.

## Kısa Tekrar Notları

- Kombinasyonel devre: bellek yok, çıkış yalnız o anki girişe bağlı.
- Çıkarma: $A - B = A + \bar B + 1$ (XOR ile tümleme, elde girişinden $+1$).
- VE ile enable: disable çıkışı 0; VEYA ile enable ($\overline{EN}$ girişli): disable çıkışı 1.
- $n$ girişli kod çözücü: $2^n$ çıkış; 2'ye 4: $D_i$ = girişlerin minterm'i.
- 3'e 8 = 2'ye 4 kod çözücü + $A_2$ / $\bar A_2$ ile sürülen sekiz VE kapısı.
- Enable'lı 2'ye 4 kod çözücü: $EN = 0$ ise bütün çıkışlar 0.
- Bubble = sıfırda aktif (enable'da ya da çıkışta).
- BCD kodlayıcı: $A_3 = D_8 + D_9$, $A_2 = D_4 + D_5 + D_6 + D_7$, $A_1 = D_2 + D_3 + D_6 + D_7$, $A_0 = D_1 + D_3 + D_5 + D_7 + D_9$.
- 2'ye 1 çoğullayıcı: $Y = \bar S I_0 + S I_1$; $2^k$ girişli çoğullayıcıda $k$ seçme ucu.

## Detaylı Açıklamalar

- Enable mantığı. VE kapısının bir girişine $X$, diğerine $EN$ verildiğinde $EN = 0$ ise çıkış $X$'ten bağımsız olarak 0 olur; $X$ "maskelenir". $EN = 1$ iken $1 \cdot 0 = 0$, $1 \cdot 1 = 1$ olduğundan $F = X$ olur. VEYA kapısında ise bir girişin 1 olması çıkışı doğrudan 1 yapar; bu yüzden $X$'in geçmesi için diğer girişin 0 olması gerekir. Slayttaki (b) devresinde $EN$ bir değilden geçtiği için $EN = 1$ iken VEYA'ya 0 gelir ve $F = X$ olur; $EN = 0$ iken VEYA'ya 1 gelir ve $F = 1$ olur (ekrandan, 00:15:00). İki devre de $EN = 1$'de etkindir; fark, disable iken çıkışın VE'de 0, VEYA'da 1 olmasıdır.
- Kod çözücünün iç yapısı. 1'e 2 kod çözücüde $A = 0$ iken değil kapısının çıkışı $D_0 = 1$, $D_1 = 0$; $A = 1$ iken $D_0 = 0$, $D_1 = 1$ olur. 2'ye 4 kod çözücüde $A_1$ ve $A_0$ ile tümleyenleri dört VE kapısına dağıtılır. Örneğin $D_0$'ın 1 olması için girişin $00$ olması gerekir; iki giriş de tümlenip VE'lenir. $D_1$ için $A_1$'in tümleyeni ve $A_0$'ın kendisi kullanılır; yalnız $01$ girişinde $D_1 = 1$ olur, diğer çıkışlar 0 kalır (ekrandan, 00:25:00).
- 3'e 8 genişletme. Girişte $011$ verilirse yalnız $D_3$'ten 1 alınmalıdır. 2'ye 4 kod çözücünün çıkışları iki ayrı dörtlü VE grubuna gider; üst gruba $\bar A_2$, alt gruba $A_2$ bağlanır. $A_2 = 0$ olduğu sürece 2'ye 4 kod çözücünün çıkışları üst dörtlüye ($D_0$-$D_3$) yansır; $A_2 = 1$ olunca üst grup disable, alt grup enable olur. Örneğin $100$ girişinde 2'ye 4 kod çözücü "$00$" çıkışını seçer; enable olmasaydı hem $D_0$ hem $D_4$ 1 olurdu, ama $A_2 = 1$ olduğu için yalnız $D_4 = 1$ olur.
- Bubble'lı kod çözücüler. Enable ucunda bubble yoksa entegre $EN = 1$'de, varsa $EN = 0$'da çalışır. Çıkışlarda da bubble varsa seçilen çıkış 0, diğerleri 1 olur. Derste verilen örnekte enable'ı sıfırda aktif ve çıkışları bubble'lı bir 2'ye 4 kod çözücüye $A_1A_0 = 10$ verildiğinde normalde $D_2 = 1$ beklenirken bu türde $D_2 = 0$, diğer çıkışlar 1 olur.
- BCD kodlayıcı. Onluk 1 ($0001$) yalnız $A_0$'da, 2 ($0010$) yalnız $A_1$'de, 3 ($0011$) hem $A_1$ hem $A_0$'da yer alır. Her çıkış biti için, o biti 1 olan onluk girişler VEYA'lanır (ekrandan, 00:35:00). Denklemler 0-9 için python ile kontrol edildi.
- Çoğullayıcı. 2'ye 1 çoğullayıcıda $S = 0$ iken $\bar S I_0$ terimi $I_0$'ı, $S = 1$ iken $S I_1$ terimi $I_1$'i çıkışa taşır; giriş verisi 0 da olabilir 1 de, çoğullayıcı onu olduğu gibi aktarır. 4'e 1 çoğullayıcıda $S_1S_0 = 00$ verildiğinde kod çözücünün yalnız ilk çıkışı 1 olur; diğer VE kapıları 0 verdiği için maskelenir ve $Y = I_0$ olur (ekrandan, 00:40:00).
- Kodlayıcı tasarımı, kombinasyonel devrelerde izlenen adımlarla yapılır: değişkenleri belirleme, doğruluk tablosu, $F$ fonksiyonunu çıkarma, Karnaugh ile sadeleştirme ve lojik diyagrama dökme. Kod çözücü ve çoğullayıcı ise hazır entegre olarak kullanılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
