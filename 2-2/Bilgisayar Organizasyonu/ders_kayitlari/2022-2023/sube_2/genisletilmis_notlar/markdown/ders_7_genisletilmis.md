# Ders 7 Genişletilmiş Notu: Aritmetik Lojik Birim, Fonksiyon Birimi ve Kontrol Kelimesi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Tek çevrimli bilgisayarın veri yolu: tekrar
- 2. Aritmetik birim tasarımı
- 3. Giriş lojiğini MUX ile kurmak
- 4. Lojik birim ve ALU
- 5. Kaydırıcı ve döndürücü
- 6. Fonksiyon birimi ve durum bitleri
- 7. Kontrol kelimesi
- 8. Bellek, program sayacı ve komut biçimleri
- Örnek Sorular

Ders çevrim içi yürür. Hoca Mano ve Kime'nin "Logic and Computer Design Fundamentals" kitabının "Computer Design Basics" bölümünün slaytlarını (Şekil 9-1'den başlayarak) açar ve üzerlerine çizer. Ayrıntılı çözümleri dijital beyaz tahtada yapar. Bir önceki derste başlanan aritmetik birim tasarımı tekrar edilir. Ardından lojik birim, kaydırıcı, fonksiyon birimi ve kontrol kelimesi işlenir. Ders, tek çevrimli bilgisayarın bellek ve komut biçimlerine giriş yapılarak biter. Arada geçmiş yıllardan bir sınav sorusu ve bir ödev sorusu çözülür.

## 1. Tek çevrimli bilgisayarın veri yolu: tekrar

### 1.1 Yazmaç dosyası

Ekrandaki Şekil 9-1'de (ekrandan, 00:10:00) dört yazmaç (R0–R3) vardır. Her yazmacın önünde bir AND kapısı bulunur. Bu kapı, kod çözücünün (Decoder) ilgili çıkışıyla Load enable (Write) sinyalini birleştirir. Yazmacın içeriği, giriş değişti diye hemen değişmez; iki koşul gerekir: yazmaca ait yükleme sinyali etkin olmalı ve saatin yükselen kenarı gelmelidir. Slaytta mavi renkli bölge bu yüzden senkron kısımdır. Bu bölge aynı zamanda yazmaçlar arasındaki bütün bağlantı yollarını da içerir.

A select ve B select uçları iki ayrı 4'e 1 MUX'u sürer. A select hangi yazmacın A data yoluna, B select hangi yazmacın B data yoluna çıkacağını seçer. Örneğin A select'e 00 verilirse MUX'un 0. girişi seçilir ve R0 A yoluna aktarılır. Burada dört yazmaç vardır, ama yapı $n$ yazmaca genişletilebilir. Bu mavi bölge bir kutu içine alınınca kitapta "Register file" diye anılır. Dışarıdan bakıldığında A adresi, B adresi, D adresi ve yazma girişi olan, A data ve B data çıkışları veren bir bloktur.

### 1.2 Sabit girişi, bellek bağlantısı ve fonksiyon birimi

B yolunun önünde bir MUX B vardır. MB select 0 ise yazmaçtan gelen B data, 1 ise dışarıdan verilen sabit (Constant in) B yoluna konur. Sabit değerle toplama yapmak için bu yol kullanılır. Örneğin "R1 ile 3'ü topla, R2'ye yaz" denirse MUX B'ye 1 verilip sabit olarak 3 girilir.

Bus A dışarıya adres (Address out), Bus B veri (Data out) olarak çıkar. Bellek (RAM) bu şekilde bağlanırsa A yoluna adres, B yoluna veri çıkarılıp belleğe yazma sinyali verilerek belleğe yazılabilir. Bellekten okunan değer de Data in üzerinden geri gelir ve MUX D ile yazmaçlara yazılabilir.

A ve B yolları fonksiyon birimine (Function unit) girer. Bu birimde ALU ve kaydırıcı (Shifter) vardır. Hangisinin sonucunun çıkacağını MUX F seçer. Kaydırıcıya yalnız B yolu girer, A yolu girmez.

> **Hocanın vurgusu:** Bu bağlantıları iyi bilmek gerekir, çünkü assembly komutlarının ne yapabileceği mimariden doğar. Kaydırma B yolu üzerinden yapılır, bu yüzden kaydırılacak değer B yoluna çıkarılmalıdır. Sabit değer yine B yoluna konur, A yolu hiç etkilenmez. Belleğe yazarken adres A yoluna, veri B yoluna çıkarılır. Yalnız kaydırma sonucu isteniyorsa MF select'e 1 verilmelidir.

Uç bir durum olarak karşılaştırma komutu (CMP) anılır. Karşılaştırmadan sonra bayraklar değişir, ama sonuç bir yazmaca yazılmaz. Sonuç yolda bekler, ama yükleme sinyali verilmediği için yazmaca girmez. Belleğe yazma işleminde de çıkış yolunda rastgele bir değer bulunur. Yazma etkin olmadığı için bu değer yazmaçlara kaydedilmez. Yükleme sinyali bu yüzden bir avantajdır.

Hoca birkaç komutun bu yapıda yapılıp yapılamayacağını sorar. İki yazmacı toplayıp üçüncüsüne yazmak, belleğe yazmak (store), bellekten okumak (load, Data in girişi sayesinde) ve sabitle toplamak mümkündür.

### 1.3 Tek çevrim ne demek

Bu yapı tek çevrimli bilgisayarın (single cycle computer) bir parçasıdır. İleride program sayacı ve bellek de eklenerek mimari tamamlanacaktır. Tek çevrimde bir saat kenarından sonra işlem hesaplanır ve sonuç bir sonraki saat kenarına kadar hazır olur. İşlemler basit olduğu için tek saat çevriminde bitebilir.

## 2. Aritmetik birim tasarımı

### 2.1 ALU'nun dış görünüşü

Fonksiyon biriminin içindeki ALU da alt birimlere ayrılır: aritmetik birim ve lojik birim ayrı ayrı tasarlanır, çıkışları bir MUX ile seçilir. Kaydırıcı ise ayrı bir birimdir. Hoca bunu bir fonksiyonun içinden iki fonksiyon daha çıkmasına benzetir: ne kadar basite inilirse o kadar kolay anlaşılır ve tasarlanır.

$n$ bitlik ALU'nun $n$ bitlik A ve B girişleri ve 4 bitlik bir G select ucu ($S_2$, $S_1$, $S_0$, $C_{in}$) vardır. Bu uçlara verilen değerlere göre ALU'nun yaptığı işlem değişir ve sonuç G çıkışına yansır.

### 2.2 Toplayıcı tabanlı yaklaşım

Toplama, çıkarma gibi bütün aritmetik işlemler $n$ bitlik bir paralel toplayıcıyla yapılabilir. Toplayıcının iki $n$ bitlik girişi (X, Y), bir elde girişi ve bir $n$ bitlik çıkışı vardır. En genel durumda A bir A giriş lojiğinden, B bir B giriş lojiğinden geçirilip X ve Y'ye bağlanır, elde girişi de gerekirse değiştirilir. Bu derste istenen tabloda her satırda A bulunduğu için yapı basitleşir.

Ekrandaki tablo (ekrandan, 00:20:00):

| $C_{in}$ | $S_1$ | $S_0$ | G | $X_i$ | $Y_i$ | Elde |
|---|---|---|---|---|---|---|
| 0 | 0 | 0 | $A$ | $A_i$ | 0 | 0 |
| 0 | 0 | 1 | $A+B$ | $A_i$ | $B_i$ | 0 |
| 0 | 1 | 0 | $A+\overline{B}$ | $A_i$ | $\overline{B_i}$ | 0 |
| 0 | 1 | 1 | $A-1$ | $A_i$ | 1 | 0 |
| 1 | 0 | 0 | $A+1$ | $A_i$ | 0 | 1 |
| 1 | 0 | 1 | $A+B+1$ | $A_i$ | $B_i$ | 1 |
| 1 | 1 | 0 | $A+\overline{B}+1$ | $A_i$ | $\overline{B_i}$ | 1 |
| 1 | 1 | 1 | $A$ | $A_i$ | 1 | 1 |

Hoca tablonun her satırında çıkışta A bulunduğuna dikkat çeker. Öyleyse toplayıcının X girişine A doğrudan bağlanır, A giriş lojiğine gerek yoktur. Elde girişi de doğrudan $C_{in}$'e bağlanır. Asıl iş B tarafını değiştirmektir. Örneğin ilk satırda çıkışın A olması için Y'ye 0 gelmelidir. $A+\overline{B}$ satırında Y'ye $\overline{B}$ gelmelidir. Bu yüzden B tarafına bir giriş lojiği konur. Bu lojik B'yi, $\overline{B}$'yi, 0'ı ya da 1'i geçirebilir.

$A-1$ satırında Y'nin bütün bitleri 1'dir. Tahtada bu şöyle gösterilir: $(11111111)_2$ ikiye tümleyende $-1$'dir. Bu yüzden $A + 11\dots1 = A - 1$ olur. Son satırda bu değere bir de elde eklenince sonuç tekrar $A$ olur. Tahtanın kenarında ADD, DEC, INC, SUB yazılıdır. Bunlar tablodaki işlemlerin komut karşılıklarıdır.

### 2.3 Bit kesiti ve Karnaugh haritası

Toplayıcı her biti ayrı bir tam toplayıcıyla işler. Bu yüzden tasarım bir bit kesiti (bit slice) için yapılır. $Y_i$, $B_i$, $S_1$, $S_0$ ve $C_{in}$'in fonksiyonudur. Ama tabloya bakılınca $C_{in}$'in $Y_i$'yi hiç değiştirmediği görülür. Tahtadaki Karnaugh haritasında (ekrandan, 00:20:00) satırlar $S_1S_0$, sütunlar $B_i C_{in}$'dir. Gruplama şu sonucu verir:

$$Y_i = S_1\,\overline{B_i} + S_0\,B_i$$

Kontrol: $S_1 = S_0 = 0$ iken iki terim de 0 olur, yani $Y_i = 0$. Bu ilk satırla uyar. $S_1S_0 = 11$ iken $Y_i = \overline{B_i} + B_i = 1$ olur.

### 2.4 Devre

Ekrandaki Şekil 9-5 (ekrandan, 00:30:00) 4 bitlik aritmetik devreyi gösterir. A ve B 4 bitliktir. Her kesitte $A_i$ doğrudan tam toplayıcının $X_i$ girişine gider. $B_i$ bir AND kapısında $S_0$ ile, $\overline{B_i}$ (NOT kapısından) diğer AND kapısında $S_1$ ile birleşir. İki AND çıkışı bir OR kapısında toplanıp $Y_i$'ye girer. Böylece $Y_i = S_1\overline{B_i} + S_0 B_i$ gerçeklenir. $C_{in}$ ilk toplayıcının $C_0$ girişine bağlıdır. Her toplayıcının elde çıkışı bir sonrakinin elde girişine gider. Tek bir kesit tasarlanınca diğer kesitlere kopyalanır, çünkü bit kesiti için genel bir ifade çıkarılmıştır.

> **Hocanın vurgusu:** Bu konuda tasarım sorusu ya da ödev gelebilir. Sekiz bitlik bir yapıda bütün bitleri çizmek gerekmez. İlk bit, son bit ve ortadaki bir bitin bağlantılarını çizmek yeterlidir. İlk bit önemlidir, çünkü dışarıdan gelen kontrol ve elde sinyallerinin nereye ve nasıl (doğrudan mı, bir NOT kapısından mı) bağlandığını gösterir. Son bit de çıkış eldesinin nereye gittiğini gösterir. Bu yapıyı kopyala-yapıştır değil, nasıl çalıştığını anlayarak çizmek gerekir.

## 3. Giriş lojiğini MUX ile kurmak

### 3.1 Alıştırma: dört işlemli aritmetik birim

Hoca iki seçim uçlu bir aritmetik birim ister: $S_1S_0 = 00$ ise $A$, $01$ ise $B$, $10$ ise $A+B$, $11$ ise $A-B$ (ekrandan, 00:40:00). Önce genel yapı çizilir: aritmetik birimin önünde bir A giriş lojiği ve bir B giriş lojiği vardır. Ayrıca dışarıdan bir elde girişi bulunur.

Satır satır çözülür:

- $00 \to A$: $X_i = A_i$, $Y_i = 0$, elde 0. Toplayıcı $A + 0$ verir.
- $01 \to B$: $X_i = 0$, $Y_i = B_i$, elde 0. Bir öğrenci ilk olarak X'e A verilmesini önerir. Hoca B'nin tek başına çıkması için A girişinin 0 yapılması gerektiğini gösterir: $0 + B = B$.
- $10 \to A+B$: $X_i = A_i$, $Y_i = B_i$, elde 0. Toplayıcı zaten toplar.
- $11 \to A-B$: $X_i = A_i$, $Y_i = \overline{B_i}$, elde 1. Bit bit tümleyen alınır (bire tümleyen), üstüne 1 eklenince ikiye tümleyen ($-B$) elde edilir.

Hoca sonra A giriş lojiğine gerek olup olmadığını sorar. Bir öğrenci gerek olmadığını, bir başkası gerektiğini söyler. Doğru cevap: gerekir. Önceki tasarımda X her satırda $A_i$ olduğu için A doğrudan bağlanabiliyordu. Burada $01$ satırında X'in 0 olması gerekir, bu da yapıyı bozar. Bu yüzden iki girişte de giriş lojiği olmalıdır.

### 3.2 MUX ile gerçekleme

Aynı tasarım kapılar yerine MUX'larla da yapılabilir. Her bit kesitinde tam toplayıcının X girişine bir 4'e 1 MUX, Y girişine bir 4'e 1 MUX konur. Seçim uçları $S_1S_0$'dır. MUX'un $k$. girişine tablonun $k$. satırında istenen değer bağlanır:

| MUX girişi | X MUX'u | Y MUX'u |
|---|---|---|
| 0 | $A_0$ | 0 |
| 1 | 0 | $B_0$ |
| 2 | $A_0$ | $B_0$ |
| 3 | $A_0$ | $\overline{B_0}$ (NOT kapısıyla) |

Bu kesit diğer bitlere kopyalanır. Bütün MUX'ların seçim uçları ortaktır.

> **Hocanın vurgusu:** Hoca, öğrenci olsa ve seçim kendisine bırakılsa Karnaugh haritasıyla zaman kaybetmeyip MUX'lu çözümü seçeceğini söyler. MUX'la tasarım çok kolaydır.

> **Ek bilgi (derste anlatılmadı):** Bu alıştırmada elde girişi yalnız $11$ satırında 1 olduğu için $C_{in} = S_1 S_0$ yazılabilir ya da elde için de bir MUX kullanılabilir. Derste elde sütunu tabloda gösterildi, ama bağlantısı ayrıca çizilmedi.

## 4. Lojik birim ve ALU

### 4.1 Lojik birim

Aritmetik birim sekiz işlem yapabilir. Lojik birim ise dört işlem yapar (ekrandan, 00:45:00):

| $S_1$ | $S_0$ | Çıkış | İşlem |
|---|---|---|---|
| 0 | 0 | $G = A \wedge B$ | AND |
| 0 | 1 | $G = A \vee B$ | OR |
| 1 | 0 | $G = A \oplus B$ | XOR |
| 1 | 1 | $G = \overline{A}$ | NOT |

Bit kesitinde $A_i$ ve $B_i$ bir AND, bir OR ve bir XOR kapısına girer. $A_i$ ayrıca bir NOT kapısına girer. Dört çıkış 4'e 1 MUX'un 0–3 girişlerine bağlanır, MUX çıkışı $G_i$'dir. Örneğin seçim 00 ise $G_i = A_i \wedge B_i$ olur. Bütün bitleri ayrı ayrı AND'lemek, $n$ bitlik sayıları AND'lemek demektir. Hoca bu kesiti tahtada da çizer ve diğer kesitlere kopyalar. Bütün MUX'lar ortak seçim uçlarıyla çalışır.

### 4.2 İki birimi birleştirmek

İki birim nasıl birleştirilir? Cevap: bir 2'ye 1 MUX bir anahtar gibi davranır (ekrandan, 00:50:00). ALU'nun dört seçim ucu ($S_2$, $S_1$, $S_0$, $C_{in}$) vardır. Aritmetik birim $S_1$, $S_0$ ve $C_{in}$'i kullanır, $S_2$'yi kullanmaz. İki birimde de kullanılmayan $S_2$, çıkış MUX'unun seçimine verilir: $S_2 = 0$ ise aritmetik sonuç, $S_2 = 1$ ise lojik sonuç G'ye çıkar. Ekrandaki şekilde lojik kesitin iki seçim girişi $S_0$ ve $C_{in}$ hatlarına bağlıdır. Kitabın tablosunda lojik birimin satırlarında $S_1$ "don't care" verilir. Sonuçta ALU 8 + 4 = 12 işlem yapabilir.

> **Ders sonrası not:** Hoca bir yerde lojik birimin $S_1$ ve $S_0$'ı kullandığını söyler (yaklaşık 00:49:25). Ekrandaki şekilde lojik kesitin seçim girişleri $S_0$ ve $C_{in}$ hatlarına bağlıdır. Tablo da lojik işlemleri G select = 1X00, 1X01, 1X10, 1X11 ile verir ($S_2\,S_1\,S_0\,C_{in}$ sırasıyla). Yani lojik işlemi $S_0$ ve $C_{in}$ seçer, $S_1$ kullanılmaz. Hoca biraz sonra bunu kendisi de söyler.

## 5. Kaydırıcı ve döndürücü

### 5.1 Kaydırıcı

Kaydırıcının iki bitlik bir seçim ucu (H select) ve $I_R$, $I_L$ girişleri vardır (ekrandan, 01:30:00). Kaydırmada boşalan bit bu girişlerden doldurulur. Şekilde ikisine de 0 bağlıdır. Hoca seçim değerleri için tahtaya şunu yazar:

| H select | İşlem |
|---|---|
| 00 | $H = B$ (değişmeden geçer) |
| 01 | $H = \mathrm{sr}\,B$ (sağa kaydırma) |
| 10 | $H = \mathrm{sl}\,B$ (sola kaydırma) |
| 11 | kullanılmıyor |

4 bitlik kaydırıcı devresi bit başına bir MUX'tan oluşur. MUX'un 0. girişine aynı bit, 1. girişine soldaki bit, 2. girişine sağdaki bit bağlıdır. Hoca değerleri tek tek verir:

- 00: her MUX kendi bitini geçirir, $H = B$.
- 01: 3. bite $I_R$ gelir, alttaki bitler bir üstten alınır: $H_3H_2H_1H_0 = I_R\,B_3\,B_2\,B_1$. Bu sağa kaydırmadır.
- 10: her bit bir alttakinden alınır, en alttaki bite $I_L$ gelir: $H_3H_2H_1H_0 = B_2\,B_1\,B_0\,I_L$. Bu sola kaydırmadır.
- 11: MUX'un 3. girişi bağlı değildir, bu durum kullanılmaz.

### 5.2 Döndürücü (barrel shifter)

Ekranda bir de 4 bitlik döndürücü vardır (ekrandan, 01:35:00). Dört adet 4'e 1 MUX'tan oluşur, seçim uçları $S_1S_0$'dır. 00 verilince giriş aynen geçer. 10 verilince iki konum döndürülür. Hoca 11 için bakar: her MUX'un 3. girişi seçilir. $Y_3$'ün 3. girişine $D_0$, $Y_2$'ninkine $D_3$, $Y_1$'inkine $D_2$, $Y_0$'ınkine $D_1$ bağlıdır. Bu üç konum döndürmedir: $Y_3Y_2Y_1Y_0 = D_0\,D_3\,D_2\,D_1$. Hoca ayrıntılara öğrencilerin değer vererek bakabileceğini söyler.

## 6. Fonksiyon birimi ve durum bitleri

### 6.1 Fonksiyon birimi

ALU ve kaydırıcı bir MUX F ile birleştirilip tek bir kutu yapılınca buna fonksiyon birimi denir. A ve B yollarından giriş alır, F sonucunu verir, ayrıca bayrakları da dışarı çıkarabilir.

Fonksiyon birimi tablosu (ekrandan, 01:40:00):

| FS(3:0) | MF select | G select(3:0) | H select(3:0) | Mikro işlem |
|---|---|---|---|---|
| 0000 | 0 | 0000 | XX | $F = A$ |
| 0001 | 0 | 0001 | XX | $F = A + 1$ |
| 0010 | 0 | 0010 | XX | $F = A + B$ |
| 0011 | 0 | 0011 | XX | $F = A + B + 1$ |
| 0100 | 0 | 0100 | XX | $F = A + \overline{B}$ |
| 0101 | 0 | 0101 | XX | $F = A + \overline{B} + 1$ |
| 0110 | 0 | 0110 | XX | $F = A - 1$ |
| 0111 | 0 | 0111 | XX | $F = A$ |
| 1000 | 0 | 1X00 | XX | $F = A \wedge B$ |
| 1001 | 0 | 1X01 | XX | $F = A \vee B$ |
| 1010 | 0 | 1X10 | XX | $F = A \oplus B$ |
| 1011 | 0 | 1X11 | XX | $F = \overline{A}$ |
| 1100 | 1 | XXXX | 00 | $F = B$ |
| 1101 | 1 | XXXX | 01 | $F = \mathrm{sr}\,B$ |
| 1110 | 1 | XXXX | 10 | $F = \mathrm{sl}\,B$ |

İlk sekiz satırı aritmetik birim, sonraki dördünü lojik birim, son üçünü kaydırıcı yapar. 1111 boştur. İstenirse buraya bir işlem daha konabilir. Kaydırma sonucunun çıkışa yansıması için MF select 1 olmalıdır, bu yüzden MF select de tabloya alınmıştır.

Tablodaki X'ler sorulur. Bir öğrenci X'lerin anlamını sorar. Hoca açıklar: aritmetik işlem yapılırken çıkış MUX'u ALU'yu seçtiği için kaydırıcının ne yaptığı önemli değildir, H select "don't care" olur. Kaydırıcı kullanılırken de ALU'nun seçim uçları önemli değildir. Don't care'ler, Karnaugh haritasında olduğu gibi, daha sade bir tasarım yapmaya imkân verir.

### 6.2 Durum bitleri (bayraklar)

Hoca bayrakları hatırlatır:

- **V (taşma, overflow):** son iki eldenin XOR'udur. 8 bitlik ALU'da 7. ve 6. basamaklardan çıkan eldeler, 4 bitlikte 3. ve 2. basamaklardan çıkan eldeler XOR'lanır. İşaretli sayılar içindir.
- **C (elde, carry):** yalnız son elde bitidir. İşaretsiz sayılar için yeterlidir.
- **N (negatif):** doğrudan sonuca bakılır. 8 bitlik sonuçta $G_7$ 1 ise sayı negatiftir, 0 ise pozitiftir.
- **Z (sıfır, zero):** sonucun sıfır olup olmadığını gösterir. Bütün çıkış bitleri ($G_0$–$G_7$) OR'lanır. Hepsi 0 ise OR 0 verir. Bunun tümleyeni alınınca hepsi 0 olduğunda 1 elde edilir (bir NOR). Hoca bunun başka yollarla da yapılabileceğini söyler.

**Soru:** Negatif olduğunu yalnız en yüksek bite bakarak mı anlıyoruz? **Cevap:** Evet, en yüksek bite bakılır. Bu yalnız işaretli sayılarda anlamlıdır.

## 7. Kontrol kelimesi

### 7.1 Kontrol kelimesi neden gerekir

Assembly ile yazılan kod ikili biçime çevrilip işlemcinin program belleğinde saklanır. Bu ikili bilgi bir kod çözücüden geçer ve kontrol kelimesi (control word) oluşur. Kod çözücü, fonksiyon seçiminin, MUX B seçiminin ve diğer bütün uçların ne olması gerektiğini çıkarır. Tahtada `ADD R1, R2, R3` ikili karşılığının kod çözücüye girmesi olarak gösterilir (ekrandan, 01:45:00).

Kitaptaki şekil (ekrandan, 01:50:00), 8 yazmaçlı ($8 \times n$) yazmaç dosyası için 16 bitlik kontrol kelimesini gösterir:

| Alan | Bitler | Anlamı |
|---|---|---|
| DA | 15–13 | Hedef adres: sonucun yazılacağı yazmaç |
| AA | 12–10 | A yoluna çıkacak yazmaç |
| BA | 9–7 | B yoluna çıkacak yazmaç |
| MB | 6 | 0: yazmaç, 1: sabit (Constant in) |
| FS | 5–2 | Fonksiyon seçimi |
| MD | 1 | 0: fonksiyon birimi sonucu, 1: Data in |
| RW | 0 | 0: yazma yok, 1: yazma |

8 yazmaç olduğu için adres alanları 3 bittir.

### 7.2 İlk örnek: ADD R1, R2, R3

`ADD R1, R2, R3`'ün yazmaç transfer dilindeki karşılığı $R1 \leftarrow R2 + R3$'tür. Hedef en soldaki operanddır. DA = 001 (R1), AA = 010 (R2), BA = 011 (R3) yazılır. Böylece kontrol kelimesinin en yüksek anlamlı 9 biti dolar. Sabit gerekmediği için MB = 0'dır. Toplama FS = 0010'dur. Sonuç fonksiyon biriminden alınacağı için MD = 0, yazmaca yazılacağı için RW = 1'dir.

**Soru:** D adresini en başta girdik, ama sonuç nereye yazılacağını nasıl biliyor? **Cevap:** Kontrol sinyalleri işlem bitene kadar sabit tutulur. Sonuç yolda hazır olunca yazma ucu 1'dir. Yazılacak yazmacı D adresi seçer: bu adres kod çözücüye girer, kod çözücü ilgili yazmacın yükleme kapısını etkinleştirir. Örneğin adres 000 ise R0'ın yükleme sinyali 1 olur ve sonuç R0'a yüklenir.

Hoca, burada kontrol değerlerini kendileri yorumlayarak bulduklarını, ama aslında bunu bilgisayarın, yani komut kod çözücüsünün yapması gerektiğini hatırlatır. Bu daha sonra işlenecektir.

### 7.3 Tablo 9-6'daki mikro işlemler

Aradan sonra kitaptaki örnek mikro işlemlerin kontrol kelimeleri birlikte çıkarılır (ekrandan, 02:10:00). Kodlar kodlama tablosundan alınır (ekrandan, 02:25:00): R0–R7 için 000–111, MB için Register 0 / Constant 1, MD için Function 0 / Data in 1, RW için No Write 0 / Write 1, FS için yukarıdaki fonksiyon tablosu.

Önce bütün satırların DA alanına bakılır. DA, atamanın sol tarafındaki yazmaçtır: R1, R4, R7, R1, R4, R5. "Data out ← R3" satırında DA yoktur, çünkü R3 belleğe yazılır, hiçbir yazmaca yazılmaz. Bu yüzden DA don't care'dir.

**1. $R1 \leftarrow R2 - R3$.** Çıkarma $A + \overline{B} + 1$ ile yapılır. Bunun kodu FS = 0101'dir. AA = 010 (R2), BA = 011 (R3), DA = 001 (R1). B yolunda yazmaç kullanıldığı için MB = 0. Sonuç fonksiyon biriminden gelir, MD = 0. R1'e yazılacağı için RW = 1.

**2. $R4 \leftarrow \mathrm{sl}\ R6$.** Bir öğrenci DA için 100 cevabını verir. Kaydırma B yolu üzerinden yapıldığı için A yoluna ne çıktığı önemli değildir: AA don't care'dir. BA = 110 (R6). MB = 0. FS, sola kaydırmanın kodu 1110'dur. MD = 0, RW = 1. Hoca, yazdıkları değerin kitaptaki Tablo 9-7 ile aynı olduğunu söyler.

**3. $R7 \leftarrow R7 + 1$.** DA = 111. Fonksiyon tablosunda $A + 1$ vardır, A yolundan çalışır: AA = 111. B yolu kullanılmadığı için BA ve MB don't care'dir. FS = 0001, MD = 0, RW = 1.

**4. $R1 \leftarrow R0 + 2$.** Bu satır öğrencilere sorulur. Öğrenciler DA = 001, AA = 000, BA don't care ve MB = 1 cevaplarını verir. Hoca hepsini doğrular. Tabloda "A + 2" diye bir fonksiyon yoktur. Bunun yerine Constant in'e 2 verilir, MB = 1 yapılarak B yoluna sabit konur ve $A + B$ (FS = 0010) seçilir. MD = 0, RW = 1.

> **Hocanın vurgusu:** Bu değerler belirlenirken mimariye dikkat edilir. Hiçbir değer rastgele yazılmaz, her bit önemlidir.

**5. Data out $\leftarrow$ R3.** Bir yazmaçtaki değer belleğe yazılır. Veri B yoluna çıkmalıdır: BA = 011 (R3), MB = 0. Fonksiyon birimine gelmeden iş biter, bu yüzden FS ve MD don't care'dir. Geri yazma olmadığı için RW = 0. Hoca belleğe yazmak için normalde A yoluna adresin de çıkması gerektiğini, tabloda bunun belirtilmediğini söyler.

**6. $R4 \leftarrow$ Data in.** Bellekten gelen veri R4'e yazılır: DA = 100, MD = 1, RW = 1. Diğer alanlar don't care'dir.

**7. $R5 \leftarrow 0$.** Fonksiyon tablosunda $F = 0$ yoktur. Hoca bunu nasıl yapabileceklerini sorar. Bir öğrenci bir yazmacın kendisiyle XOR'lanmasını önerir. Hoca kabul eder: aynı bitler XOR'lanınca her durumda 0 çıkar ($0 \oplus 0 = 0$, $1 \oplus 1 = 0$). Bir öğrenci R5'in kullanılması gerekip gerekmediğini sorar. Hoca hangi yazmacın kullanıldığının önemli olmadığını söyler: XOR R5 R5 ya da XOR R0 R0 aynı sonucu verir. Kitap R0 ile R0'ı XOR'lar: DA = 101, AA = 000, BA = 000, MB = 0, FS = 1010, MD = 0, RW = 1.

Sonuç tablosu (değerler ekrandaki tablolardan, ikili karşılıklar kodlama tablosuyla çıkarıldı):

| Mikro işlem | DA | AA | BA | MB | FS | MD | RW |
|---|---|---|---|---|---|---|---|
| $R1 \leftarrow R2 - R3$ | 001 | 010 | 011 | 0 | 0101 | 0 | 1 |
| $R4 \leftarrow \mathrm{sl}\ R6$ | 100 | XXX | 110 | 0 | 1110 | 0 | 1 |
| $R7 \leftarrow R7 + 1$ | 111 | 111 | XXX | X | 0001 | 0 | 1 |
| $R1 \leftarrow R0 + 2$ | 001 | 000 | XXX | 1 | 0010 | 0 | 1 |
| Data out $\leftarrow R3$ | XXX | XXX | 011 | 0 | XXXX | X | 0 |
| $R4 \leftarrow$ Data in | 100 | XXX | XXX | X | XXXX | 1 | 1 |
| $R5 \leftarrow 0$ | 101 | 000 | 000 | 0 | 1010 | 0 | 1 |

### 7.4 Yeni komut türetmek

Hoca ödev sorusundan sonra şunu ekler: mimariyi siz tasarlıyorsanız fonksiyon tablosuna, örneğin, $F = 0$ satırı koyup assembly'ye bir yazmacı sıfırlayan bir komut ekleyebilirsiniz (ör. bir "set zero" komutu, `R1`'i sıfırlar). Assembly'de yazılan her kodun, özellikle aritmetik ve lojik komutların arkasında mutlaka bir donanım birimi çalışır. Bu ilişkiyi görmek önemlidir.

## 8. Bellek, program sayacı ve komut biçimleri

### 8.1 Eklenecek bileşenler

Veri yolu artık anlaşılmıştır. Sonraki adımda yapıya bir komut (program) belleği, bir veri belleği, bir program sayacı (dallanmalar için) ve komutu kontrol kelimesine çeviren bir komut kod çözücü (instruction decoder) eklenecektir.

### 8.2 Bellek ve program sayacı

Assembly ile yazılan programlar ikili biçime çevrilip komut belleğine gömülür. Program sayacı 0'dan (ya da gösterdiği yerden) başlayarak satır satır ilerler. Her komuttan sonra PC bir artar.

Ekrandaki şekilde (ekrandan, 02:30:00) komut belleği $2^{15} \times 16$'dır: $2^{15}$ satır vardır ve her satır 16 bitlik bir komuttur. Hoca program sayacının kaç bit olması gerektiğini sorar. Bir öğrenci 15 cevabını verir. Hoca doğrular: $2^{15}$ satırın her birine erişmek için 15 bitlik adres gerekir. Komut 16 bittir. İçinde opcode gibi alanlar bulunur. Yazmaç dosyası $8 \times 16$'dır: 8 yazmaç, 16 bitlik veri yolu.

Çoğu yapıda bellek ikiye ayrılır: komutlar için ayrı bir bellek, veriler için ayrı bir bellek (veri belleği de $2^{15} \times 16$). Veri belleğinde yığın ve ara değerler tutulabilir. Komut belleğinde yalnız yazılan assembly komutları durur.

### 8.3 Komut biçimleri

16 bitlik komut üç biçimde olabilir (ekrandan, 02:35:00):

```text
(a) Register:        | Opcode (15-9) | DR (8-6) | SA (5-3) | SB (2-0)      |
(b) Immediate:       | Opcode (15-9) | DR (8-6) | SA (5-3) | OP (2-0)      |
(c) Jump and Branch: | Opcode (15-9) | AD sol (8-6) | SA (5-3) | AD sag (2-0) |
```

- **Register biçimi:** `ADD R1, R2, R3`'te ADD opcode'a, R1 hedef yazmaca (DR), R2 A kaynağına (SA), R3 B kaynağına (SB) karşılık gelir.
- **Immediate biçimi:** `ADD R1, R2, #3`'te opcode ve hedef aynı kalır, son üç bit sabittir (operand). Daha önce MUX B ile "sabit yükle" denmişti. O sabitin değerini komutun kendisi söyler: en düşük anlamlı 3 bit. Örneğin bu bitler 000 ise 0 eklenir. Sabit 3 bit olduğu için 0 ile 7 arasında olabilir. 8 yazılamaz, çünkü donanım desteklemez.
- **Jump and Branch biçimi:** Hoca örnek olarak R1 ve 16 değerli bir "sıfır değilse atla" komutu yazar. Yorumuna göre PC, R1'in içeriğinin 16 sonrasına atanır. Kaynak yazmaç R1, SA alanına yazılır. 6 bitlik adres (AD) ikiye bölünmüştür: sol 3 bit 8–6'da, sağ 3 bit 2–0'dadır. 16 ikilik tabanda 010000'dır. Sağ yarısı 000 olarak 2–0'a, sol yarısı 010 olarak 8–6'ya yazılır. Hoca alanların neden bu şekilde bölündüğünü şu an bilmediğini söyler.

> **Ders sonrası not:** Hoca dallanmayı "PC ← R1 + 16" olarak yorumlar. Kitapta dallanma komutları büyük olasılıkla şöyle tanımlıdır: koşul (ör. R[SA]'nın sıfır olması) sağlanırsa $PC \leftarrow PC + \mathrm{se}\,AD$, yani 6 bitlik AD işaret genişletilip PC'ye eklenir. SA'daki yazmaç yalnız koşulu sınamak için kullanılır, adrese eklenmez. Yazmaçtaki adrese atlama ayrı bir komuttur ($PC \leftarrow R[SA]$).

> **Ek bilgi (derste anlatılmadı):** AD'nin iki parçaya bölünmesinin olası nedeni, SA alanının bütün biçimlerde aynı yerde (5–3) kalmasıdır. Böylece komut kod çözücü SA'yı her biçimde aynı bitlerden okuyabilir. AD'nin parçaları da DR ve SB/OP alanlarının boşta kalan yerlerine yerleşir.

### 8.4 Sonraki adım

Komutların opcode ve anımsatıcıları (mnemonic) alt seviye programlama dersinde görülmüştü. Bundan sonra bunların donanımla ilişkisi kurulacaktır. Hoca son olarak tek çevrimli bilgisayarın son halini gösterir: tanıdık veri yolu, bellek, program sayacı, komut belleği ve komutu çözüp kontrol kelimesine çeviren komut kod çözücü. Bu yapının ayrıntısı bir sonraki derste işlenecektir.

## Örnek Sorular

### Soru 1 (ekrandan, 00:55:00 – 01:00:00; geçmiş yıl sınav sorusu)

4 bitlik bir aritmetik devrede her tam toplayıcının $X_i$ ve $Y_i$ girişleri şu Boole fonksiyonlarıyla veriliyor:

$$X_i = A_i, \qquad Y_i = \overline{B_i}\,S + B_i\,\overline{C_{in}}$$

Burada S bir seçim değişkeni, $C_{in}$ giriş eldesi, $A_i$ ve $B_i$ $i$. kesitin veri girişleridir.

a) S ve $C_{in}$'in dört kombinasyonu (00, 01, 10, 11) için yapılan aritmetik işlemi bulun.

b) Tam toplayıcılar ve MUX'larla 4 bitlik devrenin lojik diyagramını çizin.

**Çözüm (derste verildi).** Önce yapı yorumlanır. Bir öğrenci A tarafında giriş lojiğine gerek olmadığını, B tarafında olduğunu söyler. Hoca doğrular: $X_i = A_i$ olduğu için A doğrudan bağlanır, fonksiyonun sonucunda A mutlaka yer alır. B ise S ve $C_{in}$ ile işlenir.

a)

- $S = 0$, $C_{in} = 0$: $Y_i = 0 + B_i \cdot 1 = B_i$. Elde 0. Sonuç $F = A + B$.
- $S = 0$, $C_{in} = 1$: $Y_i = 0 + 0 = 0$. Bir öğrenci önce sonucun $A$ olduğunu söyler. Hoca elde girişinin 1 olduğunu hatırlatır: toplayıcı $A + 0 + 1$ hesaplar. Sonuç $F = A + 1$.
- $S = 1$, $C_{in} = 0$: $Y_i = \overline{B_i} + B_i = 1$. Bütün bitleri 1 olan sayı $(1111)_2$, ikiye tümleyende $-1$'dir. Elde 0. Sonuç $F = A - 1$.
- $S = 1$, $C_{in} = 1$: $Y_i = \overline{B_i}$. Elde 1. Sonuç $F = A + \overline{B} + 1 = A - B$.

| S | $C_{in} = 0$ | $C_{in} = 1$ |
|---|---|---|
| 0 | $F = A + B$ | $F = A + 1$ |
| 1 | $F = A - 1$ | $F = A + \overline{B} + 1$ ($= A - B$) |

> **Hocanın vurgusu:** $C_{in}$ girişi gözden kaçabilecek bir ayrıntıdır; $Y_i = 0$ olsa bile elde 1 ise sonuç $A + 1$ olur.

b) Dört tam toplayıcı kullanılır, her biri bir çıkış biti ($F_0$–$F_3$) üretir. Her toplayıcının X girişine $A_i$ doğrudan bağlanır. Y girişi bir MUX ile seçilir. Seçim uçları S ve $C_{in}$'dir. Elde girişine de $C_{in}$ bağlanır. Bir toplayıcının elde çıkışı bir sonrakinin elde girişine gider. Y MUX'unun girişleri (seçim $S\,C_{in}$): 00 → $B_i$, 01 → 0, 10 → 1, 11 → $\overline{B_i}$. Değişen değerler ($B_i$, $\overline{B_i}$) her kesitte o kesitin bitine bağlanır. Sabit değerler (0, 1) bütün kesitlerde aynı kalır. Hoca yalnız ilk iki biti çizer.

### Soru 2 (ekrandan, 01:15:00 – 01:25:00; geçmiş yıl ödev sorusu)

Aşağıdaki fonksiyon tablosuna göre 8 bitlik bir ALU tasarlayın. ALU'yu AU (aritmetik birim) ve LU (lojik birim) olarak iki alt birimle tasarlayın. AU'yu 8 bitlik tam toplayıcıyla tasarlayın. AU'daki tam toplayıcının $C_{in}$ girişine $S_0$ fonksiyon seçim ucu doğrudan bağlıdır. AU'da A giriş lojiği ve B giriş lojiği için ve LU tasarımında gerekli büyüklükte MUX kullanın.

| $S_3$ | $S_2$ | $S_1$ | $S_0$ | F | Açıklama |
|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | $A+B$ | Addition |
| 0 | 0 | 0 | 1 | $A$ | A transfer |
| 0 | 0 | 1 | 0 | $B$ | B transfer |
| 0 | 0 | 1 | 1 | $A+1$ | Increment A |
| 0 | 1 | 0 | 0 | $A-1$ | Decrement A |
| 0 | 1 | 0 | 1 | $B+1$ | Increment B |
| 0 | 1 | 1 | 0 | $B-1$ | Decrement B |
| 0 | 1 | 1 | 1 | $A-B$ | Subtraction |
| 1 | 0 | 0 | 0 | $A$ AND $B$ | Bitwise and |
| 1 | 0 | 0 | 1 | $A$ OR $B$ | Bitwise or |
| 1 | 0 | 1 | 0 | $\overline{A}$ | Complement A |
| 1 | 0 | 1 | 1 | $A$ XOR $B$ | Bitwise xor |

**Çözüm (derste kısmen verildi).**

> **Hocanın vurgusu:** Böyle kalabalık bir tasarıma genelden özele başlanır. Önce AU ve LU kapalı kutu olarak çizilir, sonra içleri doldurulur (hiyerarşik tasarım).

*Üst seviye (ekrandan, 01:20:00).* 8 bitlik A ve B yolları hem AU'ya hem LU'ya girer (yollar 8 bit olarak işaretlenir). AU sekiz işlem yaptığı için üç seçim ucu ($S_2$, $S_1$, $S_0$) alır. LU dört işlem yaptığı için $S_1$, $S_0$ ile seçilir. Çıkışları bir 2'ye 1 MUX'a girer: 0 girişine AU, 1 girişine LU bağlanır. Hoca şekilde bu MUX'un seçim ucunun yanlış yazıldığını, MUX'un $S_3$ ile çalışması gerektiğini söyler. Daha üst seviyede ALU, 8 bitlik A ve B girişleri, $S_3$–$S_0$ seçim uçları ve 8 bitlik çıkışı olan tek bir kutudur.

*LU.* AND, OR, NOT ve XOR işlemleri ($S_1S_0$ = 00, 01, 10, 11) her bit kesitinde bir 4'e 1 MUX'un girişlerine bağlanır. Bu, daha önce tasarlanan lojik birimle hemen hemen aynıdır, yalnız XOR ile NOT'un yerleri değişmiştir.

*AU.* $C_{in} = S_0$ kısıtı yüzünden elde keyfi seçilemez. Tahtadaki tablo (ekrandan, 01:25:00) ilk dört satırı verir:

| Satır | F | $X_i$ | $Y_i$ | $C_{in} = S_0$ |
|---|---|---|---|---|
| 0 | $A+B$ | $A_i$ | $B_i$ | 0 |
| 1 | $A$ | $A_i$ | 1'ler | 1 |
| 2 | $B$ | 0 | $B_i$ | 0 |
| 3 | $A+1$ | $A_i$ | 0 | 1 |

Hoca önce elde serbestmiş gibi düşünür: $A$ transferi için $X = A$, $Y = 0$, elde 0 yeterdi. Ama 1. satırda $S_0 = 1$ olduğu için elde 1'dir ve bu düzen $A + 1$ verir. Bunu düzeltmek için Y kanalı değiştirilir: Y'nin bütün bitleri 1 yapılır. $A + (-1) + 1 = A$ olur.

*MUX'lu devre.* Her bit kesitinde X için bir 8'e 1 MUX (girişler $I_0$–$I_7$) ve Y için bir 8'e 1 MUX kullanılır, seçim uçları $S_2S_1S_0$'dır. MUX'un $k$. girişine tablonun $k$. satırındaki değer yazılır. Örnek cevapta X MUX'unun girişleri $A_0$, $A_0$, 0 (toprağa bağlı), $A_0$, ... diye gider. Y MUX'unda 1'ler bir besleme hattına, 0'lar toprağa bağlanır.

> **Çözüm (derste verilmedi):** Tablonun kalan dört satırı $C_{in} = S_0$ kısıtıyla şöyle tamamlanabilir (python ile 8 bitlik değerlerde sınandı):
>
> | Satır | F | $X_i$ | $Y_i$ | $C_{in}$ |
> |---|---|---|---|---|
> | 4 | $A-1$ | $A_i$ | 1 | 0 |
> | 5 | $B+1$ | 0 | $B_i$ | 1 |
> | 6 | $B-1$ | $B_i$ | 1 | 0 |
> | 7 | $A-B$ | $A_i$ | $\overline{B_i}$ | 1 |
>
> Buna göre X MUX'unun girişleri $I_0$–$I_7$: $A_i, A_i, 0, A_i, A_i, 0, B_i, A_i$; Y MUX'unun girişleri: $B_i, 1, B_i, 0, 1, B_i, 1, \overline{B_i}$. Satır 6'da X ve Y yer değiştirebilir ($X = 1$, $Y = B_i$).

### Soru 3 (derste sözlü, 02:29:31)

Komut belleği $2^{15} \times 16$ ise program sayacı kaç bit olmalıdır?

**Çözüm (derste verildi).** 15 bit. $2^{15}$ satırın her birini adreslemek için 15 bitlik adres gerekir.

### Soru 4 (derste sözlü, 02:24:28)

Fonksiyon tablosunda $F = 0$ yokken $R5 \leftarrow 0$ nasıl yapılır?

**Çözüm (derste verildi).** Herhangi bir yazmaç kendisiyle XOR'lanır (FS = 1010). Kitap R0 ile R0'ı kullanır: kontrol kelimesi `101 000 000 0 1010 0 1`.

## Dersin Toparlaması

Bu derste tek çevrimli bilgisayarın veri yolu tamamlandı. Aritmetik birim, her satırda A bulunan bir işlem tablosundan yola çıkılarak paralel toplayıcı ve B giriş lojiğiyle tasarlandı. B giriş lojiği Karnaugh haritasıyla $Y_i = S_1\overline{B_i} + S_0 B_i$ olarak, ya da daha kolay yoldan bit başına bir MUX ile kuruldu. Lojik birim MUX'la birleştirilmiş dört kapıdan oluştu. İkisi $S_2$ ile seçilip 12 işlemli ALU oldu. Kaydırıcı ve MUX F eklenince 15 işlemli fonksiyon birimi elde edildi. Bayraklar V, C, N, Z de bu birimden çıkar. Ardından 16 bitlik kontrol kelimesinin alanları (DA, AA, BA, MB, FS, MD, RW) tanıtıldı ve kitaptaki yedi mikro işlemin kontrol kelimeleri mimariye bakılarak tek tek çıkarıldı. Geçmiş yıllardan bir sınav sorusu ve bir ödev sorusuyla aynı yöntemin farklı kısıtlarla nasıl uygulandığı görüldü.

Ders sonunda veri yoluna bellek, program sayacı ve komut kod çözücü ekleneceği belirtildi. 16 bitlik komutların üç biçimi (Register, Immediate, Jump and Branch) tanıtıldı. Bir sonraki derste tek çevrimli bilgisayarın son hali ve komutların kontrol kelimesine nasıl çözüldüğü işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
