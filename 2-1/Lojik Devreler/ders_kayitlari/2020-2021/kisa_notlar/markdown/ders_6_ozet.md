# Ders 6 Çalışma Özeti: Kombinezonsal Devre Tasarımı, Toplayıcı ve Çıkarıcı Devreler, Seçiciler ve Dağıtıcılar

## Genel Konular

- Kombinezonsal ve ardışıl devreler
  - Kombinezonsal devrede $t$ anındaki çıkış yalnız $t$ anındaki girişlere bağlıdır, bellek yoktur. Bu yüzden bu devrelere statik ya da belleksiz devre de denir. Örnek: $z(t) = a(t)\cdot b(t)$ (ekrandan, 00:15:00).
  - Ardışıl (sequential) devrede çıkış, girişlerle birlikte saklanan geçmiş durumlara da bağlıdır; devrede bir hafıza vardır.
  - Kombinezonsal devreler AND, OR, NAND, NOR, XOR, XNOR gibi standart kapılarla kurulur.
- Kombinezonsal devre tasarım adımları (ekrandan, 00:15:00)
  - 1) Problem tanıtımı: kara kutunun ne yapacağı söylenir (örneğin iki sayıyı karşılaştır).
  - 2) Giriş ve çıkış değişkenlerinin ($x_i(t)$, $y_i(t)$) sayısı belirlenir ve adlandırılır.
  - 3) Doğruluk tablosu kurulur.
  - 4) Her çıkışın lojik fonksiyonu indirgenir (Karnaugh, Quine-McCluskey ya da Boole cebri); amaç en ucuz (cost-effective) çözümdür.
  - 5) Kapı seçimi yapılır; tek tip kapı kullanılacaksa ifade yeniden düzenlenir.
  - 6) Devrenin lojik şeması çizilir.
- Örnek 1: iki girişli eşitlik devresi
  - Girişler eşitse çıkış 1, farklıysa 0. $Z = \bar{x}_1\bar{x}_2 + x_1x_2$, yani tek bir XNOR kapısı.
  - İki NOT, iki AND ve bir OR ile ya da tek XNOR ile kurulabilir; hangisi ucuzsa o seçilir.
- Örnek 2: iki bitlik genlik karşılaştırıcı (ekrandan, 00:30:00 ve 00:35:00)
  - Girişler $A = a_1a_0$ ve $B = b_1b_0$; $a_1$, $b_1$ en anlamlı bit. Çıkışlar: $A>B$ ise $Z_1=1$, $A=B$ ise $Z_2=1$, $A<B$ ise $Z_3=1$.
  - $Z_1 = a_1\bar{b}_1 + a_0\bar{b}_1\bar{b}_0 + a_1a_0\bar{b}_0$
  - $Z_2 = \bar{a}_1\bar{a}_0\bar{b}_1\bar{b}_0 + \bar{a}_1a_0\bar{b}_1b_0 + a_1a_0b_1b_0 + a_1\bar{a}_0b_1\bar{b}_0$
  - $Z_3 = \bar{a}_1b_1 + \bar{a}_1\bar{a}_0b_0 + \bar{a}_0b_1b_0$
- Kombinezonsal tümleşik devreler (hazır bloklar)
  - Hazır çipler bir programlama dilindeki kütüphane fonksiyonları gibi düşünülebilir.
  - Ders kapsamında sayılanlar: aritmetik toplama ve çıkarma devreleri (yarı/tam toplayıcı, yarı/tam çıkarıcı, toplama-çıkarma devresi), seçiciler (MUX), dağıtıcılar (DEMUX), kod çözücü ve kodlayıcılar (decoder/encoder), aritmetik lojik birim (ALU) ve yedi parçalı gösterge (seven segment display).
- Yarı toplayıcı (half adder)
  - İki tek bitlik sayıyı toplar, elde girişi yoktur. $T = a \oplus b$, $E = ab$ (ekrandan, 00:45:00).
- Tam toplayıcı (full adder)
  - Elde girişi $E_g$ de toplanır. $T = a \oplus b \oplus E_g$, $E = ab + E_g(a+b)$ (ekrandan, 00:55:00).
  - İki yarı toplayıcı ve bir OR kapısıyla da kurulur: birinci yarı toplayıcı $a+b$'yi, ikincisi bu toplamla $E_g$'yi toplar; iki elde OR ile birleşip sistem eldesini verir.
- Dört bitlik paralel toplayıcı (ekrandan, 01:00:00)
  - Dört tam toplayıcı zincirlenir; en düşük basamağın elde girişi $E_{g0}=0$'dır. Her basamağın elde çıkışı bir üst basamağın elde girişine gider, son elde $E_3$ genel eldedir.
- Yarı çıkarıcı ve tam çıkarıcı
  - Yarı çıkarıcı: $F = a \oplus b$, borç $B = \bar{a}b$. $\bar{a}b$, girişi küçük daireli (tümlenmiş) bir AND kapısıyla gösterilir.
  - Tam çıkarıcı: borç girişi $B_g$ de hesaba katılır. $F = a \oplus b \oplus B_g$, $B = \bar{a}b + \bar{a}B_g + bB_g$ (ekrandan, 01:30:00).
  - Dört bitlik çıkarıcı: dört tam çıkarıcı zincirlenir, $B_{g0}=0$; her basamağın borç çıkışı bir üst basamağın borç girişine gider (ekrandan, 01:35:00).
- Dört bitlik toplama-çıkarma devresi (ekrandan, 01:50:00)
  - Çıkarma, ikinci sayının ikiye tümleyeniyle toplama yapılarak gerçekleştirilir: $A - B = A + \bar{B} + 1$.
  - Her $b_i$ bir XOR kapısından geçirilir. XOR'ların diğer girişleri ve en düşük basamağın elde girişi $E_{g0}$ seçim ucu $M$'ye bağlanır.
  - $M=0$: XOR'lar $b_i$'yi aynen geçirir, $E_{g0}=0$, devre toplar. $M=1$: XOR'lar $\bar{b}_i$ verir, $E_{g0}=1$ olur ve $+1$ eklenir; devre çıkarır.
- Seçiciler (multiplexer, MUX)
  - $2^n$ veri girişinden ($I_0 \ldots I_{2^n-1}$) birini, $n$ seçme ucundaki ($S_{n-1}\ldots S_0$) sayıya göre tek çıkışa ($Z$) aktarır. $2^n \times 1$ MUX diye adlandırılır (ekrandan, 01:55:00).
  - Örneğin $n=3$ ile $8\times1$ MUX: seçme 000 iken $I_0$, 011 iken $I_3$ çıkışa gider.
- MUX ile fonksiyon gerçekleme örneği (ekrandan, 02:00:00 ve 02:15:00)
  - $f(x_1,x_2,x_3,x_4) = \sum m(2,3,5,7,8,9,10,11)$, $4\times1$ MUX ile ve $x_3$, $x_4$ seçme girişleri olacak şekilde gerçeklenir.
  - Yöntem: fonksiyon minterm kanonik biçimde yazılır, terimler $x_3x_4$ çarpanlarına göre gruplanır, parantez içleri sadeleştirilip veri girişlerine bağlanır.
  - Sonuç: $I_0 = x_1\bar{x}_2$, $I_1 = x_1 \oplus x_2$, $I_2 = \bar{x}_2$, $I_3 = \bar{x}_1 + \bar{x}_2$; $S_1 = x_3$, $S_0 = x_4$.
  - Doğrudan Karnaugh çözümü $f = x_1\bar{x}_2 + \bar{x}_2x_3 + \bar{x}_1x_2x_4$ daha ucuzdur, ama soru MUX istiyorsa MUX çözümü kurulur.
- Dağıtıcılar (demultiplexer, DEMUX)
  - MUX'un tersidir: tek giriş $I$, $n$ seçme ucuyla seçilen $2^n$ çıkıştan birine ($Z_0 \ldots Z_{2^n-1}$) aktarılır. Seçme 101 ise $I$, $Z_5$'e gider.
  - Sayısal haberleşme: bir $2^n\times1$ MUX ve bir $1\times2^n$ DEMUX tek iletim ortamıyla bağlanır; ortak seçici denetim her iki tarafın seçme uçlarını hızla tarayarak birçok kaynağı birçok alıcıyla tek hat üzerinden haberleştirir.
  - Örnek: üç bitlik bir ifade ($e_2e_1e_0$) dört kullanıcıya üç tane $1\times4$ DEMUX ile aktarılır. Üç DEMUX'un seçme uçları ($S_1S_0$) ortaktır; her bit kendi DEMUX'una girer, her DEMUX'un aynı numaralı çıkışı aynı kullanıcıya gider (ekrandan, 02:30:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Tasarım her zaman problem tanımı, giriş/çıkış belirleme ve doğruluk tablosuyla başlar.
  - Doğruluk tablosu yazılırken girişler sıralı ikili sayılar olarak dizilir; bu, tabloyu dörtlü gruplara ayırıp hızlı doldurmayı sağlar.
- Maliyet karşılaştırması
  - Aynı fonksiyon farklı kapı kümeleriyle kurulabilir; kapıların toplam maliyetine bakılıp en ucuzu seçilir.
  - Tek tip kapıya indirgeme, bir çipteki bütün kapılardan yararlanmayı sağlar.
- Toplama-çıkarma devresindeki "bir taşla iki kuş"
  - $M$ ucu hem XOR'lar üzerinden $B$'nin tersini almayı hem de $E_{g0}$ üzerinden $+1$ eklemeyi aynı anda sağlar; böylece yalnız tam toplayıcılarla çıkarma yapılır.
- MUX ile gerçekleme pahalı olabilir
  - Karnaugh çözümü daha ucuz olsa bile soru MUX ve belirli seçme girişleri istiyorsa tasarım ona göre yapılır.
- Hazır blokların iç yapısı
  - Yarı toplayıcı kutu olarak gösterilse de içinde bir XOR ve bir AND vardır; bloklar kapı düzeyinde bilinmelidir.

## Kısa Tekrar Notları

- Kombinezonsal devre: bellek yok, çıkış yalnız anlık girişe bağlı. Ardışıl devre: hafıza var.
- Tasarım adımları: problem → giriş/çıkış → doğruluk tablosu → indirgeme → kapı seçimi → lojik şema.
- Eşitlik devresi: $Z = x_1 \odot x_2$ (XNOR).
- Yarı toplayıcı: $T = a\oplus b$, $E = ab$.
- Tam toplayıcı: $T = a\oplus b\oplus E_g$, $E = ab + E_g(a+b)$.
- Tam toplayıcı = 2 yarı toplayıcı + 1 OR.
- Yarı çıkarıcı: $F = a\oplus b$, $B = \bar{a}b$.
- Tam çıkarıcı: $F = a\oplus b\oplus B_g$, $B = \bar{a}b + \bar{a}B_g + bB_g$.
- $n$ bitlik toplayıcı/çıkarıcı: $n$ tam blok zincirlenir, ilk elde/borç girişi 0.
- Toplama-çıkarma devresi: $b_i \oplus M$ ve $E_{g0} = M$; $M=0$ toplama, $M=1$ çıkarma.
- MUX: $n$ seçme ucu, $2^n$ giriş, 1 çıkış. DEMUX: 1 giriş, $n$ seçme ucu, $2^n$ çıkış.
- MUX ile fonksiyon: minterm açılımı, seçme değişkenlerine göre gruplama, parantez içlerini sadeleştirip veri girişlerine bağlama.

## Detaylı Açıklamalar

- **Kombinezonsal devre tasarımı.** Kombinezonsal devre, girişleri $x_1\ldots x_n$ ve çıkışları $y_1\ldots y_m$ olan bir kara kutu olarak düşünülür. Görev (karşılaştırma, toplama vb.) tanımlandıktan sonra kutunun içi kapılarla tasarlanır. İlk örnekte iki girişin eşit olup olmadığı soruldu. Doğruluk tablosunda 00 ve 11 satırları 1, 01 ve 10 satırları 0'dır. Karnaugh haritasında 1'ler komşu olmadığı için $Z = \bar{x}_1\bar{x}_2 + x_1x_2$ elde edilir. Bu ifade iki NOT, iki AND ve bir OR ile ya da tek bir XNOR ile gerçeklenebilir; seçim maliyete göre yapılır.

- **İki bitlik genlik karşılaştırıcı.** "Genlik", iki bitlik sayının sayısal değeridir (00→0, 01→1, 10→2, 11→3). On altı satırlık doğruluk tablosunda $a_1a_0$ sabitken $b_1b_0$ 00'dan 11'e değişir; bu yüzden tablo dörtlü bloklara ayrılır. Eşit olan satırlarda (0000, 0101, 1010, 1111) $Z_2=1$'dir. Her çıkış için ayrı Karnaugh haritası kurulur. $Z_1$ ($A>B$) için en büyük komşuluk $a_1\bar{b}_1$ dörtlüsüdür; kalan 1'ler $a_0\bar{b}_1\bar{b}_0$ ve $a_1a_0\bar{b}_0$ ikilileriyle kapatılır. $Z_2$'nin 1'leri haritada köşegen üzerinde dağınık durduğu için dört mintermin toplamı olarak kalır. $Z_3$, $Z_1$'in simetriğidir: $\bar{a}_1b_1 + \bar{a}_1\bar{a}_0b_0 + \bar{a}_0b_1b_0$. Bu ifadeler sonra AND-OR yapısıyla kutunun içine çizilir.
<!-- BELİRSİZ: Z2 ve Z3 haritalarının anlatıldığı 00:32-00:35 arası altyazıda Whisper tekrarıyla kayboldu; ifadeler yalnız ekrandan (00:35:00) alındı. -->

- **Yarı ve tam toplayıcı.** Yarı toplayıcı iki tek bitlik sayıyı toplar, toplam ($T$) ve elde ($E$) olmak üzere iki çıkış verir; önceki basamaktan elde almadığı için "yarı" denir. Doğruluk tablosundan $T$'nin XOR, $E$'nin AND olduğu görülür. Tam toplayıcıda önceki basamaktan gelen elde girişi $E_g$ de toplanır, yani üç bit toplanır. Tablo $E_g=0$ ve $E_g=1$ diye ikiye ayrılır. $T$ haritasında 1'ler dama tahtası gibi dağılır, sonuç üç girişli XOR'dur. $E$ haritasında üç ikili komşuluk alınır ve $E = ab + E_g(a+b)$ bulunur. Aynı devre iki yarı toplayıcıyla da kurulur: birincisi $a$ ile $b$'yi toplar, ikincisi bu toplamı $E_g$ ile toplar ve sistemin toplamını verir; iki yarı toplayıcının eldeleri bir OR kapısında birleşerek sistem eldesini oluşturur.

- **Paralel toplayıcı ve çıkarıcı.** Dört bitlik iki sayıyı toplamak için dört tam toplayıcı yan yana dizilir. En düşük basamağın elde girişi 0'dır; $TT_0$'ın eldesi $TT_1$'in elde girişine, onunki $TT_2$'ye gider. Toplam bitleri $T_0\ldots T_3$, son elde $E_3$'tür. Çıkarmada da aynı yapı tam çıkarıcılarla kurulur: yarı çıkarıcıda $F = a\oplus b$ ve borç $B = \bar{a}b$'dir. Hoca borcu ondalık örnekle anlattı: $25-17$'de 5'ten 7 çıkmaz, yandan borç alınır, 15'ten 7 çıkar, 8 kalır. İkilik tabanda alınan borç 2 değerindedir; $0-1$ işleminde borç alınır, $2-1=1$ kalır. Tam çıkarıcıda önceki basamağa verilmiş borç ($B_g$) de çıkarılır; fark yine üç girişli XOR, borç $\bar{a}b + \bar{a}B_g + bB_g$'dir.

- **Toplama-çıkarma devresi.** XOR'un bir girişi 0 iken diğer girişi aynen, 1 iken tersini çıkışa verdiği hatırlatıldı. Bu özellik kullanılarak $B$'nin her biti, diğer girişi ortak $M$ ucuna bağlı bir XOR'dan geçirilir. $M$ ucu aynı zamanda $TT_0$'ın elde girişine bağlanır. $M=0$ iken $B$ aynen geçer ve elde girişi 0 olduğu için devre düz toplama yapar. $M=1$ iken $B$'nin bütün bitleri terslenir ve elde girişinden 1 girer; bu da $B$'nin ikiye tümleyenini ekleyerek $A-B$'yi hesaplar.

- **Seçici (MUX) ile fonksiyon gerçekleme.** Örnekte $f = \sum m(2,3,5,7,8,9,10,11)$ fonksiyonu $x_3$, $x_4$ seçme girişli $4\times1$ MUX ile kuruldu. Önce fonksiyon minterm biçiminde yazıldı, sonra terimler $\bar{x}_3\bar{x}_4$, $\bar{x}_3x_4$, $x_3\bar{x}_4$, $x_3x_4$ ortak çarpanlarına göre gruplandı:
  $f = \bar{x}_3\bar{x}_4(x_1\bar{x}_2) + \bar{x}_3x_4(\bar{x}_1x_2 + x_1\bar{x}_2) + x_3\bar{x}_4(\bar{x}_1\bar{x}_2 + x_1\bar{x}_2) + x_3x_4(\bar{x}_1\bar{x}_2 + \bar{x}_1x_2 + x_1\bar{x}_2)$.
  Parantez içleri sadeleşince $I_0 = x_1\bar{x}_2$, $I_1 = x_1\oplus x_2$, $I_2 = \bar{x}_2$, $I_3 = \bar{x}_1+\bar{x}_2$ olur ve bunlar sırasıyla MUX'un veri girişlerine bağlanır (ekrandan, 02:15:00).

- **Dağıtıcı (DEMUX) ve haberleşme.** DEMUX tek girişi seçilen çıkışa yönlendirir. Bir MUX ile bir DEMUX tek bir iletim ortamıyla bağlanıp ortak bir seçici denetimle hızla taranırsa, her kaynak sırayla ilgili alıcıya ulaşır; birçok hat yerine tek hat kullanılmış olur. Son örnekte üç bitlik ifadenin her biti ayrı bir $1\times4$ DEMUX'a girer; ortak $S_1S_0$ değeri hangi kullanıcının üç biti birden alacağını belirler.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
