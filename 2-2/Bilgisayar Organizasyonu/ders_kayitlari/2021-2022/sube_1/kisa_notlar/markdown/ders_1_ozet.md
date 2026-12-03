# Ders 1 Çalışma Özeti

## Genel Konular

- Ders, bilgisayar organizasyonu konularına geçmeden önce lojik devreler dersinden gereken yapı taşlarının tekrarıdır. Anlatım İngilizce "Digital Logic Review" slaytları ve dijital beyaz tahta üzerinde el çizimiyle yürür.
- MUX ile fonksiyon gerçekleme (önceki dersin hatırlatması)
  - 3 değişkenli bir fonksiyon 8'e 1 MUX ile doğrudan gerçeklenir: seçim uçlarına anlam sırasıyla A, B, C bağlanır, girişlere doğruluk tablosunun çıkış sütunu sırayla yazılır.
  - Aynı fonksiyon 4'e 1 MUX ile de gerçeklenebilir: seçim uçlarına A ve B bağlanır, tablonun her iki satırı bir girişe karşılık gelir ve girişe $0$, $1$, $C$ ya da $\bar C$ bağlanır.
  - MUX ile fonksiyon gerçekleme, ALU tasarımı ve register seviyesinde veri aktarımında seçim yapmak için gerekli olduğundan bu ders açısından önemlidir.
- Dekoder
  - $n$ giriş, $2^n$ çıkış ve bir (ya da birden fazla) enable ucu vardır. Girişteki ikili sayı hangi çıkışı gösteriyorsa o çıkış aktif olur; yani dekoder ikili sayıyı "çözümler".
  - Enable ve çıkışlar aktif 1 ya da aktif 0 olabilir; dört farklı birleşim vardır.
  - Kullanım alanları: RAM/ROM kapasite genişletme, RAM/ROM bloklarının iç yapısı, fonksiyon gerçekleme, adres çözümleme ve entegre seçimi (chip select).
  - Aktif 1 çıkışlı dekoderin her çıkışı bir mintermdir: $F_0 = \bar C \bar B \bar A$, ..., $F_7 = CBA$. Aktif 1 enable eklenince her terim $E$ ile çarpılır, aktif 0 enable eklenince $\bar E$ ile çarpılır.
  - Aktif 0 çıkışlı dekoderin her çıkışı bir maxtermdir: $F_0 = C+B+A$, $F_1 = C+B+\bar A$, ..., $F_7 = \bar C+\bar B+\bar A$. Aktif 0 enable eklenince her terime $+E$, aktif 1 enable eklenince $+\bar E$ eklenir.
- Dekoderle fonksiyon gerçekleme
  - Aktif 1 çıkışlı dekoderde, fonksiyonun doğru mintermlerine karşılık gelen çıkışlar OR kapısında birleştirilir.
  - Aktif 0 çıkışlı dekoderde, fonksiyonun yanlış maxtermlerine karşılık gelen çıkışlar AND kapısında birleştirilir.
  - Seçim uçlarına değişkenler tablodaki anlam sırasıyla bağlanır; yoksa satırların sırası değişir.
- Küçük dekoderlerden büyük dekoder: beş tane 2x4 dekoderle 4x16 dekoder kurulur. Birinci kattaki dekoder en anlamlı iki girişle (D, C) ikinci kattaki dört dekoderden birini seçer; ikinci kattakilerin girişleri (B, A) ortaktır.
- DEMUX
  - MUX'un tersidir: tek girişi seçim uçlarındaki değere göre $n$ çıkıştan birine aktarır. $n$ çıkış için $\log_2 n$ seçim ucu gerekir.
  - 1x4 DEMUX: $F_0 = \bar B \bar A G$, $F_1 = \bar B A G$, $F_2 = B \bar A G$, $F_3 = BAG$.
  - MUX'un eşdeğeri/tersi DEMUX'tur, dekoderin tersi enkoderdir; MUX ile dekoder birbirinin tersi değildir.
- Enkoder ve öncelik enkoderi
  - Enkoderin $2^n$ girişi, $n$ çıkışı vardır; girişlerden yalnız biri 1 olabilir, çıkışta o girişin numarasının ikili karşılığı üretilir.
  - 4'e 2 enkoderde 16 satırın yalnız 4'ü tanımlıdır, kalan 12 satır don't care'dir. Karnaugh haritasıyla $B = g_3 + g_2$, $A = g_3 + g_1$ bulunur; $g_0$ çıkışları etkilemez.
  - Öncelik enkoderi birden fazla girişin 1 olmasına izin verir ve en anlamlı 1'i kodlar. Hiçbir giriş 1 değilse valid çıkışı 0 olur ve çıkışlar anlamsızdır. Kesme önceliklendirmede kullanılır.
- Toplayıcılar
  - Yarım toplayıcı (half adder): iki bitlik girişin toplamı; $C = AB$, $S = A \oplus B$.
  - Tam toplayıcı (full adder): $A$, $B$ ve $C_{in}$ toplanır; $S = A \oplus B \oplus C_{in}$, $C_{out} = AB + C_{in}(A \oplus B)$.
  - Ortak kapı ($A \oplus B$) kullanımı sayesinde tam toplayıcı iki yarım toplayıcı ve bir OR kapısıyla kurulur.
- $n$ bitlik bloklar
  - Bus gösterimi: çizginin üstündeki eğik çizgi ve yanındaki sayı hattın bit sayısını gösterir.
  - 8 bitlik 4'e 1 MUX, seçim uçları ortak sekiz tane 1 bitlik 4'e 1 MUX ile kurulur.
  - $n$ bitlik toplayıcı: $(C_{out}S)_2 = X + Y + C_{in}$. İç yapısı $n$ tam toplayıcının eldeleri zincirlenerek bağlanmasıdır (ripple carry adder). İki $n$ bitlik toplayıcıyla $2n$ bitlik toplayıcı kurulur.
  - Ripple carry toplayıcıda elde basamaktan basamağa taşındığı için en anlamlı bitin doğru değeri gecikir; bu yüzden look-ahead toplayıcılar kullanılır.
- Toplayıcı-çıkarıcı devresi: kontrol işareti $S$ hem $C_{in}$'e hem de her $B_i$ ile XOR kapısına bağlanır. $S=0$ iken $A+B$, $S=1$ iken $A+\bar B+1 = A-B$ hesaplanır.
- Karşılaştırıcı: 4 bitlik eşitlik karşılaştırıcı, her bit çiftinin XOR'u ve bunların NOR'u ile kurulur; tüm basamaklar eşitse çıkış 1'dir.
- Buffer ve üç durumlu tampon (tri-state buffer)
  - Buffer, uzun hatlarda düşen gerilim seviyesini yeniler.
  - Tri-state buffer, enable ucuyla giriş-çıkış bağlantısını açıp kapatır; bağlantı kesikken çıkış yüksek empedanstadır ($Z$).
- Ardışıl devreler
  - Ardışıl devre, kombinasyonel lojiğe geri besleme ve hafıza elemanları eklenmesiyle oluşur. $n$ durum için $\lceil \log_2 n \rceil$ hafıza elemanı gerekir; kullanılmayan durumlar don't care olur.
  - Latch seviye ile (enable aktifken giriş çıkışa geçer), flip-flop kenar ile tetiklenir.
  - Asenkron preset/clear uçları clock'u beklemeden etki eder; senkron clear yalnız clock kenarında etki eder.
  - D, T ve JK flip-flopların tanım bağıntıları ve ters tanım (uyarma) tabloları.
  - Senkron ardışıl devrede bütün hafıza elemanları ortak clock'a sahiptir; asenkron devrede (ör. ripple counter) clock'lar farklı kaynaklardan gelebilir.
  - Moore makinesinde çıkış yalnız duruma, Mealy makinesinde hem duruma hem girişe bağlıdır.
  - Senkron ardışıl devre analizi örneği ve T flip-flop ile D flip-flop gerçekleme tasarım örneği.

## Hocanın Özellikle Vurguladığı Kısımlar

- MUX ile lojik fonksiyon gerçekleme
  - Hoca bu konunun ders kapsamında önemli olduğunu iki kez tekrarladı: ALU tasarımı ve register transferlerinde (ör. bir register'a başka bir register'ın değilini, bir başkasına bire tümleyenini aktarmak) seçim yapmak MUX ile olur.
- MUX ile dekoder birbirinin tersi değildir
  - Bir öğrenci sorusu üzerine: MUX'un tersi DEMUX, dekoderin tersi enkoderdir.
- Dekoder seçim uçlarının bağlanma sırası
  - Değişkenler tablodaki anlam sırasıyla bağlanmazsa satır sırası değişir; tabloyu olduğu gibi okumak için anlam sırası korunmalıdır.
- Enkoderdeki don't care satırları
  - Tanımsız 12 satır don't care alınınca devre çok basitleşir; bu, girişlerden yalnız birinin 1 olabileceği kısıtından gelir.
- Ripple carry toplayıcının gecikmesi
  - Girişler aynı anda uygulansa bile elde basamaktan basamağa taşındığı için doğru çıkış görülene kadar ara hatalı çıkışlar görülebilir.
- Zorunlu olmayan alıştırma
  - $A > B$ karşılaştırıcısını öncelik enkoderleri ve lojik kapılarla gerçeklemeye çalışın.

## Kısa Tekrar Notları

- Dekoder: $n$ giriş, $2^n$ çıkış. Aktif 1 çıkış = minterm, aktif 0 çıkış = maxterm.
- Aktif 1 çıkışlı dekoder + OR: doğru mintermler. Aktif 0 çıkışlı dekoder + AND: yanlış maxtermler.
- Enable eklemek: aktif 1 çıkışta çarpım terimine $E$ ya da $\bar E$, aktif 0 çıkışta toplam terimine $+E$ ya da $+\bar E$.
- 4x16 dekoder = 5 tane 2x4 dekoder; üst kat en anlamlı iki biti alır.
- DEMUX 1x4: $F_i$ = ilgili minterm $\cdot G$.
- 4'e 2 enkoder: $B = g_3 + g_2$, $A = g_3 + g_1$. Öncelik enkoderinde en anlamlı 1 kazanır, valid biti hiç 1 yoksa 0'dır.
- HA: $C = AB$, $S = A \oplus B$. FA: $S = A \oplus B \oplus C_{in}$, $C_{out} = AB + C_{in}(A \oplus B)$. FA = 2 HA + OR.
- $n$ bitlik toplayıcı: $(C_{out}S)_2 = X + Y + C_{in}$; ripple carry yavaştır, look-ahead hızlıdır.
- Toplayıcı-çıkarıcı: $C_{in} = S$, $Y_i = B_i \oplus S$.
- Eşitlik karşılaştırıcı: XOR'lar + NOR.
- Tri-state buffer: enable pasifken çıkış $Z$ (yüksek empedans).
- Latch seviye, flip-flop kenar tetiklemelidir.
- Ters tanım tabloları: D: $D = Q$. T: $T = q \oplus Q$. JK: $00 \to 0X$, $01 \to 1X$, $10 \to X1$, $11 \to X0$.
- Moore: çıkış yalnız duruma bağlı. Mealy: çıkış duruma ve girişe bağlı.
- T flip-flop ile D flip-flop: $T = q \oplus D$.

## Detaylı Açıklamalar

- **Dekoderin tanım tablosu.** 3x8 dekoderde girişler en anlamlıdan başlayarak $C, B, A$'dır. Aktif 0 enable ve aktif 0 çıkışlı entegrede $E=1$ ise entegre seçilmemiştir ve girişlerden bağımsız olarak bütün çıkışlar 1'dir. $E=0$ iken $CBA = 000$ ise yalnız 0 numaralı çıkış 0, diğerleri 1 olur; $CBA = 111$ ise yalnız 7 numaralı çıkış 0'dır (ekrandan, 00:15:00). Aktif 1 çıkışlı sürümde aynı tabloda 0 ve 1'ler yer değiştirir: seçilmemişken bütün çıkışlar 0, seçilmişken yalnız ilgili çıkış 1'dir.
- **Dekoderin iç yapısı.** Her çıkış ayrı bir fonksiyondur, yani 3x8 dekoder için 8 fonksiyon yazılır. Aktif 0 çıkışlı dekoderde bir çıkışın sütununda yalnız bir tane 0 bulunduğu için o fonksiyon tek bir maxtermdir: $F_0 = C+B+A$, $F_1 = C+B+\bar A$, $F_7 = \bar C+\bar B+\bar A$. Aktif 0 enable eklemek için her terime $+E$ eklenir, çünkü $E=1$ iken bütün çıkışlar 1 olmalı, $E=0$ iken $E$ OR işleminde etkisiz elemandır (ekrandan, 00:20:00). Aktif 1 çıkışlı dekoderde ise her sütunda tek bir 1 vardır ve fonksiyon tek bir mintermdir: $F_0 = \bar C \bar B \bar A$, $F_1 = \bar C \bar B A$, $F_7 = CBA$. Aktif 1 enable için terimler $E$ ile, aktif 0 enable için $\bar E$ ile çarpılır. Aktif 1 enable ve aktif 0 çıkış birleşiminde terimlere $+\bar E$ eklenir: $F_0 = C+B+A+\bar E$ (ekrandan, 00:30:00).
- **Dekoderle fonksiyon gerçekleme örneği.** Doğruluk tablosu verilen $F(x,y,z)$ fonksiyonu 3x8 dekoderle gerçeklenir (ekrandan, 00:30:00). Tablo $xyz = 000 \ldots 111$ için $F = 1,0,1,1,1,0,0,1$'dir. Aktif 1 çıkışlı ve enable'ı 1'e bağlı dekoderde $x, y, z$ sırasıyla $C, B, A$ uçlarına bağlanır ve 0, 2, 3, 4, 7 numaralı çıkışlar OR kapısına verilir: $F = \bar x \bar y \bar z + \bar x y \bar z + \bar x y z + x \bar y \bar z + xyz$ (ekrandan, 00:35:00). Aktif 0 çıkışlı ve aktif 0 enable'lı dekoderde enable 0'a bağlanır ve yanlış maxtermlere karşılık gelen çıkışlar AND kapısına verilir: $F = (x+y+\bar z)(\bar x+y+\bar z)(\bar x+\bar y+z)$.
  - Ders sonrası not: Hoca bu üç maxtermi derste "birinci, beşinci ve yedinci" diye adlandırdı (tahtada da 1, 5, 7 yazıldı). Tablodaki 0'lar 1, 5 ve 6 numaralı satırlardadır; $\bar x+\bar y+z$ terimi 6 numaralı maxtermdir. Bu yüzden aktif 0 çıkışlı dekoderin 1, 5 ve 6 numaralı çıkışları AND'lenmelidir. Yazılan çarpım ifadesi doğrudur (python ile kontrol edildi).
- **4x16 dekoder.** İki katlı (kaskat) yapıda üst kattaki 2x4 dekoderin girişleri değişince alt kattaki dekoderlerden biri seçilir ve çıkış dörder dörder kayar ($Y_0 \to Y_4$); bu yüzden üst kattaki girişler en anlamlı $D, C$ bitleridir. Alt kattaki ortak girişlerdeki bir birimlik değişim çıkışı bir kaydırır ($0 \to 1$, $4 \to 5$, $8 \to 9$, $12 \to 13$); bunlar düşük anlamlı $B, A$ bitleridir. Her iki katta $w_1$ daha anlamlı uçtur.
- **4'e 2 enkoderin iç yapısı.** Girişler $g_0 \ldots g_3$, çıkışlar $B A$'dır. Yalnız 4 tanımlı satır vardır: $1000 \to 00$, $0100 \to 01$, $0010 \to 10$, $0001 \to 11$. 16 satırlık Karnaugh haritasında kalan 12 hücre don't care alınır. $B$ için iki tane 8'li grup $B = g_3 + g_2$, $A$ için $A = g_3 + g_1$ verir (ekrandan, 00:50:00). $g_0$ hiçbir çıkışı etkilemez.
- **Öncelik enkoderi.** 4 girişli öncelik enkoderinde $w_3 = 1$ ise diğerlerine bakılmadan $11$ üretilir; $w_3 = 0$, $w_2 = 1$ ise $10$; $w_3 = w_2 = 0$, $w_1 = 1$ ise $01$; yalnız $w_0 = 1$ ise $00$ üretilir ve bu durumların hepsinde valid biti 1'dir. Hiçbir giriş 1 değilse valid biti 0 olur. Kesme kaynakları önceliğe göre girişlere bağlanarak hangi kesmenin yürütüleceği belirlenir.
- **Yarım ve tam toplayıcı.** Ondalık toplama örneğindeki (1297 + 3563) gibi en düşük basamakta iki sayı toplanır, sonraki basamaklarda iki sayıya bir de önceki basamaktan gelen elde eklenir (ekrandan, 01:05:00); ilki yarım, ikincisi tam toplayıcıya karşılık gelir. Yarım toplayıcının doğruluk tablosundan $C = AB$ ve $S = A \oplus B$ çıkar. Tam toplayıcıda $S$'nin Karnaugh haritası dama tahtası biçimindedir; bu, $S = A \oplus B \oplus C_{in}$ olduğunu gösterir ve harita sadeleştirmede işe yaramaz. $C_{out}$ için mintermler gruplanıp ortak paranteze alınınca $C_{out} = A C_{in} + B(A \oplus C_{in})$ ya da eşdeğer olarak $C_{out} = AB + C_{in}(A \oplus B)$ bulunur (ekrandan, 01:15:00). İkinci biçimde $A \oplus B$ hem $S$ hem $C_{out}$ için ortak kapıdır: ilk yarım toplayıcı $A \oplus B$ ve $AB$'yi, ikinci yarım toplayıcı $(A \oplus B) \oplus C_{in}$ ve $(A \oplus B)C_{in}$'i üretir, iki elde OR'lanır.
- **$n$ bitlik toplayıcı ve $2n$ bitlik toplayıcı.** $n$ tam toplayıcıda $FA_0$'ın $C_{in}$'i dışarıdan gelir, girişleri $X_0, Y_0$'dır; her katın $C_{out}$'u bir sonrakinin $C_{in}$'ine bağlanır ve $FA_{n-1}$'in eldesi $C_{out}$ olur (ekrandan, 01:30:00). İki $n$ bitlik toplayıcıyla $2n$ bitlik toplayıcıda düşük anlamlı blok $X_{0..n-1}$, $Y_{0..n-1}$ alır ve $S_{0..n-1}$ üretir; eldesi yüksek anlamlı bloğun $C_{in}$'ine bağlanır; yüksek anlamlı blok $X_{n..2n-1}$, $Y_{n..2n-1}$ alır ve $S_{n..2n-1}$ ile $C_{out}$ üretir.
- **Toplayıcı-çıkarıcı.** Toplama işaretsiz, çıkarma ikiye tümleyen aritmetiğinde yapılır: $A - B = A + \bar B + 1$. Toplayıcının fonksiyonu $X + Y + C_{in}$ olduğundan $X = A$, $C_{in} = S$ ve $Y_i = B_i \oplus S$ seçilir (ekrandan, 01:40:00). $A \oplus 0 = A$, $A \oplus 1 = \bar A$ olduğu için $S=0$ iken $A+B+0$, $S=1$ iken $A+\bar B+1 = A-B$ hesaplanır (4 bit için bütün girişlerde python ile kontrol edildi).
- **4 bitlik eşitlik karşılaştırıcı.** $2^8$ satırlık tablo yerine bit bit düşünülür: 1 bitlik eşitlik XNOR'dur, farklılık XOR'dur. Her bit çifti XOR'a girer, dört XOR çıkışı NOR kapısına verilir. Herhangi bir basamak farklıysa NOR girişine 1 gelir ve çıkış 0 olur; ancak bütün basamaklar eşitse çıkış 1 olur (ekrandan, 01:45:00).
- **Tri-state buffer.** Slayttaki aktif 1 enable'lı tamponda $e=0$ iken $f = Z$, $e=1$ iken $f = x$'tir (ekrandan, 01:50:00). Yüksek empedans, DC analizdeki direncin AC analizdeki karşılığı olan empedansın çok büyük olmasıdır; pratikte hat kopmuş gibi davranır.
- **Latch ve flip-flop.** D latch'te clock (enable) yüksekken $Q$, $D$'yi izler; D flip-flop ise $D$'yi yalnız clock'un yükselen kenarında örnekler ve bir sonraki yükselen kenara kadar tutar (ekrandan, 02:10:00). Yükselen kenar tetiklemeli flip-flopta clock girişinde üçgen, düşen kenarlıda üçgenin önünde ayrıca bir halka vardır.
- **Flip-flop tabloları.** D: yükselen kenarda $Q = D$, diğer durumlarda $Q = q$. T: yükselen kenarda $T=0 \Rightarrow Q=q$, $T=1 \Rightarrow Q=\bar q$. JK: yükselen kenarda $00 \Rightarrow q$, $01 \Rightarrow 0$, $10 \Rightarrow 1$, $11 \Rightarrow \bar q$ (ekrandan, 02:25:00). Ters tanım tabloları ($q \to Q$): D için $D = Q$; T için $00 \to 0$, $01 \to 1$, $10 \to 1$, $11 \to 0$; JK için $00 \to 0X$, $01 \to 1X$, $10 \to X1$, $11 \to X0$ (ekrandan, 02:30:00).
- **Senkron ardışıl devre analizi örneği.** Hocanın uydurduğu devrede iki D flip-flop ortak clock'a bağlıdır: $D_1 = x$, $D_2 = q_1$, çıkış $y = q_1 + \bar q_2$ (ekrandan, 02:35:00). Çıkış yalnız durumlara bağlı olduğu için devre bir Moore makinesidir. Durum tablosundan $Q_1 = x$, $Q_2 = q_1$ ve durumların çıkışları $00/1$, $01/0$, $10/1$, $11/1$ bulunur. Geçişler: $x=0$ iken $00 \to 00$, $01 \to 00$, $10 \to 01$, $11 \to 01$; $x=1$ iken $00 \to 10$, $01 \to 10$, $10 \to 11$, $11 \to 11$ (ekrandan, 02:40:00).
- **T flip-flop ile D flip-flop tasarımı.** D flip-flobun davranışı ($Q = D$) ile T'nin ters tanım tablosu birleştirilir: $q D = 00 \to T=0$, $01 \to 1$, $10 \to 1$, $11 \to 0$; yani $T = q \oplus D$ (ekrandan, 02:45:00). T flip-flobun girişine $D$ ile kendi $Q$ çıkışının XOR'u bağlanınca dışarıdan bakıldığında bir D flip-flop elde edilir (dört durumun hepsi python ile kontrol edildi).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
