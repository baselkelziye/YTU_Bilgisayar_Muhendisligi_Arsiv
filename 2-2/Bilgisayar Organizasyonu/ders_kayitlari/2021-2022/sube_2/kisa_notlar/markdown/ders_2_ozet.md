# Ders 2 Çalışma Özeti

## Genel Konular

- Dersin yeri ve kaynakları
  - Ders, sayısal lojik tekrarının devamıdır: önceki derste sayı sistemleri ve çoklayıcılar (multiplexer, MUX) görülmüş, bu derste kombinasyonel inşa bloklarına devam edilir. Hoca konunun Mano ve Kime kitabının 3. bölümüne karşılık geldiğini söyler. Slaytlar "01 Digital Logic Review" dosyasındandır; bazı şekiller Brown ve Vranesic kaynaklıdır (ekrandan, 00:15:00).
  - Anlatım tablet üzerinde slayta ve boş sayfaya elle yazılarak yapılır.
- Hiyerarşik devre tasarımı
  - Tasarlanmış bir blok (ör. 2x1 MUX) kapalı bir kutu olarak düşünülür; içindeki kapılar ve transistörlerle artık ilgilenilmez, yalnız doğruluk tablosu bilinir. Küçük bloklardan büyükleri kurulur (2x1'lerden 4x1, 4x1'lerden 16x1 MUX gibi).
- Dekoder (kod çözücü)
  - $n$ girişli, $2^n$ çıkışlı bloktur ($n \times 2^n$ dekoder). Her giriş kombinasyonunda yalnız bir çıkış aktif olur. Enable (yetkilendirme) girişi 0 ise girişlerden bağımsız olarak bütün çıkışlar 0'dır.
  - RAM ve ROM'da adres çözme için, yani istenen adrese ulaşmak için kullanılır.
  - 2x4 dekoder: $y_0 = E\,w_1'w_0'$, $y_1 = E\,w_1'w_0$, $y_2 = E\,w_1w_0'$, $y_3 = E\,w_1w_0$. Her çıkış tek bir mintermdir (ekrandan, 00:25:00).
  - 3x8 dekoder, aktif 1 çıkış: $Y_i$ çıkışı $i$. minterme eşittir; doğruluk tablosu birim matrise benzer.
  - 3x8 dekoder, aktif 0 çıkış: aktif çıkış 0, diğerleri 1'dir. Her çıkışta tek bir 0 olduğu için maxterm (toplamların çarpımı) ile yazmak kolaydır: $\overline{Y_0} = C + B + A$, $\overline{Y_1} = C + B + A'$, $\overline{Y_7} = C' + B' + A'$ (ekrandan, 00:45:00). Enable kullanılıyorsa terime $E'$ eklenir.
  - Enable girişi de aktif 0 olabilir; şemada girişin üstüne çizgi ve uca yuvarlak konur.
- Dekoder ile lojik fonksiyon gerçekleme: tam toplayıcı
  - 3x8 dekoderin girişlerine en anlamlı bit en üstte olacak şekilde $A, B, C_{in}$ bağlanır; minterm çıkışları OR kapısıyla birleştirilir.
  - $S = \sum m(1,2,4,7)$, $C_{out} = \sum m(3,5,6,7)$ (ekrandan, 00:55:00).
- Dekoder ağacı: 2x4 dekoderlerle 4x16 dekoder
  - Üst bitler ($w_3 w_2$) bir 2x4 dekodere girer; bunun çıkışları dört ayrı 2x4 dekoderin enable uçlarını sürer. Alt bitler ($w_1 w_0$) dört dekodere birden girer (ekrandan, 01:00:00).
  - 0000 girişinde yalnız ilk blok çalışır ve $y_0$ aktif olur; 1000 girişinde üçüncü blok seçilir ve $y_8$ aktif olur. En anlamlı bitteki tek değişiklik çıkışı 0'dan 8'e taşır; bu yüzden bitlerin hangi dekodere bağlandığı önemlidir.
- Demultiplexer (DEMUX)
  - MUX'un tersidir: tek veri girişini seçim uçlarına göre çıkışlardan birine aktarır; diğer çıkışlar 0'dır. $1 \times N$ DEMUX'ta $\log_2 N$ seçim ucu vardır.
  - 1x4 DEMUX: $Q_0 = S_1'S_0'A$, $Q_1 = S_1'S_0A$, $Q_2 = S_1S_0'A$, $Q_3 = S_1S_0A$ (ekrandan, 01:10:00).
- Enkoder (kodlayıcı)
  - Dekoderin tersidir: $2^n \times n$. Girişlerden yalnız biri 1 olmalıdır; dekoder çıkışı bir enkodere doğrudan bağlanabilir.
  - 4x2 enkoderde tabloda yalnız 4 satır tanımlıdır, kalan 12 kombinasyon "don't care" olur. Karnaugh haritası ile $y_0 = w_1 + w_3$, $y_1 = w_2 + w_3$ bulunur; $w_0$ hiç kullanılmaz (ekrandan, 01:30:00).
- Öncelikli enkoder (priority encoder)
  - Birden fazla giriş 1 olabilir; girişler en anlamlıdan en az anlamlıya taranır ve ilk 1'in kodu verilir. Ek "valid" (geçerli) çıkışı $z$, bütün girişler 0 iken 0 olur (ekrandan, 01:35:00).
  - Mikroişlemcilerde kesme önceliklerini belirlemede kullanılır.
- Yarım ve tam toplayıcı
  - Yarım toplayıcı (HA): elde girişi yoktur; $S = A \oplus B$, $C_{out} = AB$.
  - Tam toplayıcı (FA): giriş eldesini de toplar; $S = A \oplus B \oplus C_{in}$, $C_{out} = C_{in}(A \oplus B) + AB$ (ekrandan, 01:50:00). $A \oplus B$ kapısı iki çıkışta ortak kullanılır.
  - İki HA ve bir OR kapısıyla FA kurulur; yalnız HA kullanılacaksa OR yerine üçüncü bir HA konur ve onun toplam çıkışı kullanılır (ekrandan, 01:55:00 ve 02:00:00).
- Çok bitli bloklar
  - Şemada üzerine eğik çizgi ve sayı konmuş hat, o kadar bitlik bir yolu (bus) gösterir.
  - 8 bitlik 4x1 MUX, sekiz adet tek bitlik 4x1 MUX'un aynı seçim uçlarına bağlanmasıyla kurulur; bitler paralel işlenir (ekrandan, 02:05:00).
  - 16 bitlik toplayıcı, tek bitlik FA'ların $C_{out}$ çıkışını bir sonrakinin $C_{in}$ girişine bağlayarak kurulur (ekrandan, 02:10:00).
- Ripple carry (dalgalanan elde)
  - Her FA bir gecikmeyle çalışır, elde sağdan sola sırayla yerleşir; o süre boyunca çıkışlar dalgalanır, sonra kararlı hale gelir.
- Toplayıcı/çıkarıcı
  - $A - B = A + (B$'nin ikiye tümleyeni$)$. Add/Sub kontrol biti her $y_i$ ile XOR'lanır ve $c_0$'a bağlanır. Kontrol 1 iken XOR'lar $B$'nin bitlerini tersler, $c_0 = 1$ de "+1"i ekler; kontrol 0 iken $B$ olduğu gibi geçer ve toplama yapılır (ekrandan, 02:20:00).
- Eşitlik karşılaştırıcısı
  - Her bit çifti XOR'lanır (farklıysa 1), dört XOR çıkışı NOR kapısına girer; NOR yalnız hepsi 0 iken 1 verir, yani $A = B$ (ekrandan, 02:40:00).
- Üç durumlu tampon (tri-state buffer)
  - Enable 1 iken girişi çıkışa aktarır, 0 iken çıkış yüksek empedans (Hi-Z) olur, yani açık devre gibi davranır. Böylece birden çok kaynak aynı hatta bağlanabilir. Dört türü vardır: aktif 1/aktif 0 enable ile tersleyen/terslemeyen çıkış (ekrandan, 02:45:00).
- Ardışıl devrelere giriş
  - Kombinasyonel devreye hafıza elemanı ve geri besleme eklenince ardışıl devre olur (sayıcı örneği).
  - Latch seviye tetiklemeli, flip-flop kenar tetiklemelidir (ekrandan, 02:50:00).
  - D, T ve JK flip-flop doğruluk tabloları; set/reset (preset/clear) girişleri ile başlangıç durumunun verilmesi (ekrandan, 02:55:00 ve 03:00:00).
  - Senkron ve asenkron clear farkı (ekrandan, 03:05:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Dekoderde her giriş kombinasyonunda yalnız bir çıkış aktiftir
  - Hoca bunu dekoderin "en basit çalışma stratejisi" ve kritik nokta olarak vurgular. Bu yüzden aktif 1 çıkışlar tek minterm, aktif 0 çıkışlar tek maxterm ile yazılır.
- Aktif 0 ile aktif 1 çıkış birbirinin tam tersidir
  - Aktif 0 çıkışlı dekoderde seçilen çıkış 0, diğerleri 1'dir. Şemada çıkış ucunda yuvarlak ve sembolde üst çizgi bulunur.
- Dekoder ağacında bit sırası
  - En anlamlı bitlerin seçici dekodere bağlanması gerekir; ters bağlanırsa istenen işlev elde edilmez.
- Enkoderde tek giriş şartı
  - Girişlerden birden fazlası 1 olursa düz enkoder doğru çalışmaz; bu durum için öncelikli enkoder vardır.
- Toplayıcı/çıkarıcı tasarımı
  - Hoca XOR ile tersleme ve $c_0$ ile +1 ekleme fikrini "çok akılcı bir tasarım" olarak öne çıkarır: aynı blok kontrol bitine göre hem toplar hem çıkarır.
- Soyutlama
  - HA ve FA bir kez tasarlandıktan sonra kutu (inşa bloğu) olarak kullanılır; içiyle tekrar ilgilenilmez.

## Kısa Tekrar Notları

- $n \times 2^n$ dekoder: çıkış $i$ = minterm $i$ (aktif 1); aktif 0'da çıkış $i$ = maxterm $i$.
- Enable 0 iken bütün çıkışlar 0 (aktif 1 çıkışlı dekoder).
- Dekoder + OR = her lojik fonksiyon: FA için $S = \sum m(1,2,4,7)$, $C_{out} = \sum m(3,5,6,7)$.
- 4x16 dekoder = 1 seçici 2x4 + 4 adet 2x4; üst bitler seçiciye.
- 1x4 DEMUX: $Q_i$ = seçim mintermi $\cdot$ veri.
- 4x2 enkoder: $y_0 = w_1 + w_3$, $y_1 = w_2 + w_3$ (don't care'lerle).
- Öncelikli enkoder: en yüksek anlamlı 1 kazanır; $z = 0$ ise çıkış geçersiz.
- HA: $S = A \oplus B$, $C = AB$. FA: $S = A \oplus B \oplus C_{in}$, $C_{out} = C_{in}(A \oplus B) + AB$.
- FA = 2 HA + OR (ya da 3 HA).
- Ripple carry: elde sağdan sola sırayla yerleşir, gecikme bit sayısıyla büyür.
- Çıkarma: $B$'yi XOR ile tersle, $c_0 = 1$ ver.
- Eşitlik: bit bit XOR, sonra NOR.
- Tri-state: enable 0 → Hi-Z (açık devre).
- Latch seviye, flip-flop kenar tetiklemeli. D: $Q \leftarrow D$; T: $T=1$ ise tersle; JK: 00 koru, 01 sıfırla, 10 kur, 11 tersle.
- Asenkron clear hemen, senkron clear saatin yükselen kenarında etki eder.

## Detaylı Açıklamalar

- **Dekoderin minterm yapısı.** 2x4 dekoderin doğruluk tablosunda $En = 1$ iken $w_1w_0 = 00$ için $y_0$, 01 için $y_1$, 10 için $y_2$, 11 için $y_3$ 1 olur; $En = 0$ iken bütün çıkışlar 0'dır (ekrandan, 00:25:00). Bir çıkışı mintermlerin toplamı olarak yazarken $\sum_i m_i M_i$ ifadesinde yalnız o çıkışın 1 olduğu satırın terimi kalır. Bu yüzden $y_0 = E\,w_1'w_0'$ gibi her çıkış tek bir minterm olur. Devrede $w_0$ ve $w_1$'in tersleri birer NOT kapısıyla üretilir, enable bütün AND kapılarına tersiz girer. Derste bir öğrenci hocanın ilk yazdığı ifadedeki $w_0$'ın tümleyenli olması gerektiğini düzeltti; doğrusu $y_0 = E\,w_1'w_0'$'dır.

- **Aktif 0 çıkışlı 3x8 dekoder.** Girişler $C, B, A$ ($A$ en az anlamlı bit), çıkışlar $\overline{Y_0}\ldots\overline{Y_7}$'dir. Tabloda köşegen 0, geri kalan her yer 1'dir (ekrandan, 00:40:00). $\overline{Y_0}$'ı mintermlerle yazmak yedi terim gerektirir; oysa tek 0'lı satırın maxtermi yeterlidir: $\overline{Y_0} = C + B + A$ (enable varsa $E' + C + B + A$). Benzer şekilde $\overline{Y_1} = C + B + A'$, $\overline{Y_7} = C' + B' + A'$ (ekrandan, 00:45:00). Derste $\overline{Y_1}$ önce yanlış yazıldı, bir öğrencinin uyarısıyla $A' + B + C$ olarak düzeltildi.

- **Dekoderle tam toplayıcı.** Doğruluk tablosu (A, B, Cin → Cout, S): 000→00, 001→01, 010→01, 011→10, 100→01, 101→10, 110→10, 111→11. $S$ 1, 2, 4, 7. satırlarda, $C_{out}$ 3, 5, 6, 7. satırlarda 1'dir. Dekoderin girişlerine en anlamlı bit en üstte olacak şekilde $A \to C$, $B \to B$, $C_{in} \to A$ bağlanır. $y_1, y_2, y_4, y_7$ bir OR kapısına girip $S$'yi, $y_3, y_5, y_6, y_7$ başka bir OR kapısına girip $C_{out}$'u verir (ekrandan, 00:55:00). Mintermleri tek tek yazmaya gerek yoktur; tabloda 1 olan satırların numaralarına bakmak yeterlidir.

- **4x16 dekoder ağacı.** Slayttaki "A 4-to-16 decoder built using a decoder tree" şeklinde $w_3w_2$ ve $En$ soldaki 2x4 dekodere girer; onun $y_0\ldots y_3$ çıkışları sağdaki dört 2x4 dekoderin $En$ uçlarına gider. $w_1w_0$ dört dekoderin hepsine paralel bağlıdır (ekrandan, 01:00:00). Girişe 0000 verilince seçici dekoder ilk bloğu açar, diğerlerinin enable'ı 0 olur; ilk blokta $w_1w_0 = 00$ olduğu için $y_0 = 1$ olur. Girişe 1000 verilince ($w_3 = 1$) seçici $10$ kombinasyonuyla üçüncü bloğu açar ve $y_8$ aktif olur. Bir öğrenci bunun üç kez sola kaydırmaya ($2^3 = 8$) benzediğini söyledi; hoca bunu doğruladı. Enable 0 iken seçici dekoderin bütün çıkışları 0 olduğundan dört blok da kapalıdır.

- **DEMUX.** 1x4 DEMUX tablosunda $S_1S_0 = 00$ için $Q_0 = A$, 01 için $Q_1 = A$, 10 için $Q_2 = A$, 11 için $Q_3 = A$, diğer çıkışlar 0'dır (ekrandan, 01:10:00). Bu yüzden $Q_0 = S_1'S_0'A$, $Q_1 = S_1'S_0A$ yazılır; devrede seçim uçlarının tersleri ve veri girişi dört adet üç girişli AND kapısına girer. Bir öğrencinin sorusuna cevap olarak veri girişi şimdilik tek bittir; ileride $n$ bite genişletilecektir. Veri 0 ise seçilen çıkış da 0 olur; hatta sürekli 1010 akıyorsa seçilen çıkışta da aynı dizi görülür.

- **4x2 enkoder ve Karnaugh haritası.** Tablo: $w_3w_2w_1w_0 = 0001 \to 00$, $0010 \to 01$, $0100 \to 10$, $1000 \to 11$. 16 kombinasyondan yalnız dördü tanımlı olduğu için diğerleri don't care (X) olarak haritaya yazılır. $y_0$ haritasında $w_1 = 1$ sütunları ve $w_3 = 1$ satırları büyük gruplar olarak alınır: $y_0 = w_1 + w_3$ (ekrandan, 01:30:00). Aynı yolla $y_1 = w_2 + w_3$. Mintermlerle yazılsaydı don't care'ler kullanılamayacak ve ifade çok daha karmaşık olacaktı.

- **Tam toplayıcının sadeleştirilmesi.** $C_{out} = A'BC_{in} + AB'C_{in} + ABC_{in}' + ABC_{in}$. İlk iki terimden $C_{in}$ ortak çarpan alınınca $C_{in}(A'B + AB') = C_{in}(A \oplus B)$, son iki terimden $AB(C_{in}' + C_{in}) = AB$ kalır. Sonuç $C_{out} = C_{in}(A \oplus B) + AB$. $S$ için Karnaugh haritasında 1'ler satranç tahtası gibi çapraz dizildiğinden $S = A \oplus B \oplus C_{in}$ (ekrandan, 01:50:00). Bu yazım $A \oplus B$ kapısını iki çıkışta paylaştırarak kapı sayısını azaltır.

- **Yarım toplayıcılarla tam toplayıcı.** Birinci HA $A$ ile $B$'yi toplar; ikinci HA bu toplamı $C_{in}$ ile toplar ve $S$'yi verir. İki HA'nın elde çıkışları OR'lanınca $C_{out}$ çıkar (ekrandan, 01:55:00). Yalnız HA kullanmak gerektiğinde OR kapısının yerine üçüncü bir HA konur ve onun toplam ($S$) çıkışı $C_{out}$ olarak alınır (ekrandan, 02:00:00). İki elde aynı anda 1 olamadığı için XOR ile OR burada aynı sonucu verir.

- **Ripple carry toplayıcı.** Tek bitlik FA'lar zincir halinde bağlanır, en sağdakinin $C_{in}$'i 0'dır. Bütün $A$ ve $B$ bitleri aynı anda gelir, ama her FA'nın doğru sonucu ancak sağındaki FA'nın eldesi yerleşince çıkar. Bu yüzden çıkışlar bir süre dalgalanır (ripple), sonra sağdan sola sırayla kararlı hale gelir. Hocanın verdiği "70 mikrosaniye" gibi gecikme değerleri yalnız fikri anlatmak içindir.
  <!-- BELİRSİZ: Hoca bir yerde 70 mikrosaniye, bir yerde 70 milisaniye ve 5 saniye diyor; bunlar örnek amaçlı söylenmiş, gerçek değerler değil. -->

- **Toplayıcı/çıkarıcı.** XOR'un doğruluk tablosunda bir girişi 1 iken çıkış diğer girişin tersidir, 0 iken aynısıdır. Kontrol biti 1 olunca $y_i \oplus 1 = y_i'$ olur ve $B$'nin bire tümleyeni elde edilir; aynı kontrol biti $c_0$'a da bağlı olduğundan +1 eklenir ve ikiye tümleyen tamamlanır. Örnek: $111$'in bire tümleyeni $000$, +1 ile ikiye tümleyeni $001$'dir (ekrandan, 02:20:00).

- **Flip-flop başlangıç durumu.** D flip-flop'ta yükselen kenarda $Q \leftarrow D$, diğer zamanlarda eski durum ($q$) korunur. T flip-flop'ta yükselen kenarda $T = 0$ ise $q$, $T = 1$ ise $q'$. JK'de 00 → $q$, 01 → 0, 10 → 1, 11 → $q'$ (ekrandan, 02:55:00 ve 03:00:00). Hoca, aktif 0 $\overline{S}, \overline{R}$ girişleriyle başlangıç durumunu ardışık saat çevrimlerinde $\overline{S}\overline{R} = 00, 10, 11$ vererek $q = 0$, $00, 01, 11$ vererek $q = 1$ yapmayı anlattı (ekrandan, 03:00:00).
  - Ders sonrası not: Büyük olasılıkla standart aktif 0 asenkron girişlerde tek başına $\overline{R} = 0$ ($\overline{S} = 1$) çıkışı hemen 0'a, $\overline{S} = 0$ ($\overline{R} = 1$) hemen 1'e çeker; $\overline{S}\overline{R} = 00$ genelde yasak durumdur ve saat beklenmez. Hocanın üç adımlı dizisi bu bilgiye göre okunmalıdır.

- **Senkron ve asenkron clear.** Slayttaki devrede Clear ile D bir AND kapısından geçip flip-flop'un D girişine gider (ekrandan, 03:05:00). Clear 0'a inince asenkron clear'da Q küçük bir kapı gecikmesiyle hemen 0 olur; senkron clear'da ise 0, saatin bir sonraki yükselen kenarında çıkışa yansır. Hoca devrelerin çoğunun, tek bir ortak saatle çalışan senkron yapıda tasarlanmasının istendiğini söyler.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
