# Ders 4 Genişletilmiş Notu: 8255 Tekrarı, Mod 0 Örnekleri, BSR Modu ve Mod 1'e Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Arayüzler belgesi
- 2. 16 bitlik veri yolunda 8 bitlik çevre birimi: F8H örneği
- 3. Aynı seçimi kapılarla kurmak
- 4. Tek adresli ve sıra düzen yerleştirme
- 5. 8255 modları ve kontrol kelimesi
- 6. Tuş takımı taraması: pull-up ve pull-down
- 7. 7 segment gösterge: ortak anot ve ortak katot
- 8. Proteus örneği: 8255 ile 7 segment göstergeye yazmak
- 9. Proteus örneği: 4 düğme ve 4 LED
- 10. BSR modu örneği
- 11. Mod 1'e giriş: el sıkışma
- Örnek Sorular
- Dersin Toparlaması

## 1. Arayüzler belgesi

Ders, sınavlarda da kullanılacak dört sayfalık "arayüzler" belgesinin tanıtımıyla başladı. Önceki derste 8255'e giriş yapılmış, bir entegreyi kodlamanın ve kontrol kelimesinin ne demek olduğu konuşulmuştu. Ders boyunca bunun gibi pek çok özel amaçlı entegre işlenecek ve onlarla devreler tasarlanacak. Her entegrenin kontrol kelimesinde hangi bitin neye karşılık geldiğini ezberlemek beklenmiyor; bunun yerine bütün kontrol kelimesi yapıları, port yön tabloları ve gerekirse akış diyagramları bu belgede toplanmış durumda.

Belgenin 8255 kısmında şunlar yer alıyor (ekrandan, 00:10:00):

- **Adresleme tablosu:** 8255'in kendi $A_1A_0$ uçlarına 00 gelirse Port A, 01 gelirse Port B, 10 gelirse Port C (Mod 1'de "status" anlamı da kazanır), 11 gelirse kontrol yazmacı seçilir.
- **BSR kontrol yazmacı:** $D_7 = 0$, $D_6D_5D_4$ önemsiz, $D_3D_2D_1 = B_2B_1B_0$ Port C'nin kaçıncı pininin seçileceği, $D_0 = S/\overline{R}$ seçilen pinin 1 (set) mi 0 (reset) mı yapılacağı.
- **Mod 0 kontrol yazmacı:** $D_7D_6D_5 = 100$, $D_4$ = PA, $D_3$ = PC üst, $D_2 = 0$, $D_1$ = PB, $D_0$ = PC alt; 0 çıkış, 1 giriş.
- Mod 1 giriş ve çıkış blok şemaları, Mod 1 giriş/çıkış status kelimeleri, Mod 2 (Grup A) kontrol yazmacı ve Mod 2 status kelimesi.
- 8086'nın bacakları ve bayrak yazmacı; bunlar ilerleyen haftalarda kullanılacak.

Hoca, bu belgeden okunacak bilgiler için ezber yerine diyagram okumayı öğrenmenin önemli olduğunu birkaç kez tekrarladı.

## 2. 16 bitlik veri yolunda 8 bitlik çevre birimi: F8H örneği

### 2.1 Neden çift adresler?

8255'in işlemciye bakan tarafında 8 veri ucu vardır, ama 8086'nın veri yolu 16 bittir. İleride sık kullanılacak çözüm şudur: çift adreslere bir 8 bitlik entegre, tek adreslere başka bir 8 bitlik entegre yerleştirilir; ikisi birlikte 16 bitlik veri yolunu doldurur. Çift/tek ayrımı adresin en düşük biti $A_0$ ile yapılır, alt ve üst yarıyı birleştiren işaret ise $\overline{BHE}$ (Bus High Enable) ucudur. Bu örnek, o mantığa şimdiden alışmak için yalnız çift adreslere yerleşen bir 8255 ister.

### 2.2 Adreslerin çıkarılması

Soru: F8H başlangıç G/Ç adresli, yalnız çift adresleri kullanan bir 8255 yerleştirin (ekrandan, 00:15:00).

Port A F8H ise Port B F9H olamaz, çünkü entegre yalnız çift adreslerdedir. Bir sonraki çift adres FAH'dir. Böylece:

| Adres | $A_7$ | $A_6$ | $A_5$ | $A_4$ | $A_3$ | $A_2$ | $A_1$ | $A_0$ | Yazmaç |
|---|---|---|---|---|---|---|---|---|---|
| F8H | 1 | 1 | 1 | 1 | 1 | 0 | 0 | 0 | Port A |
| FAH | 1 | 1 | 1 | 1 | 1 | 0 | 1 | 0 | Port B |
| FCH | 1 | 1 | 1 | 1 | 1 | 1 | 0 | 0 | Port C |
| FEH | 1 | 1 | 1 | 1 | 1 | 1 | 1 | 0 | Kontrol |

> **Ders sonrası not:** Hoca Port B adresini söylerken bir an "F10H" dedi, sonra "A olduğunu biliyoruz" diye düzeltti; doğrusu FAH'dir. Port seçimini sayarken de bir yerde "11'deyken port A" dedi; tablodaki gibi 11 kontrol yazmacıdır.

### 2.3 Port seçim bitleri

8255'in Port A, B, C ve kontrol yazmacını seçmesi için kendi $A_1$ ve $A_0$ uçlarına işlemcinin iki adres bitinin bağlanması gerekir. Bu iki bit, tablodaki dört adreste 00, 01, 10, 11 diye değişen bitler olmalıdır. İşlemcinin $A_1A_0$'ını kullanmak olmaz: $A_0$ hep 0'dır, Port B'yi (FAH) seçmek mümkün olmaz. Doğru seçim işlemcinin $A_2$'sini 8255'in $A_1$'ine, işlemcinin $A_1$'ini 8255'in $A_0$'ına bağlamaktır. Geri kalan bitler ($A_7$-$A_3$ = 11111, $A_0$ = 0) entegrenin bu adreslere yerleşmesini, yani chip select ucunun yalnız bu adreslerde aktif olmasını sağlar. Hoca bunu "adrese yerleştirmek, istenen adreste chip select'in aktif olmasına bakmaktır" diye özetledi.

### 2.4 Dekoderli chip select

Slayttaki çözümde 3'e 8 dekoder ('138) kullanılmıştır (ekrandan, 00:20:00):

- Seçim girişleri: dekoderin A0, A1, A2 girişlerine işlemcinin $A_3$, $A_4$, $A_5$'i bağlıdır. 111 geldiğinde 7 numaralı çıkış 0 olur ve 8255'in $\overline{CS}$ ucuna gider.
- $\overline{E1}$ (aktif düşük) $\leftarrow M/\overline{IO}$: G/Ç çevriminde 0 olur.
- $\overline{E2}$ (aktif düşük) $\leftarrow A_0$: çift adres şartı.
- $E3$ (aktif yüksek) $\leftarrow A_7 \cdot A_6$: iki bit bir AND kapısında birleşir.
- $\overline{RD}$, $\overline{WR}$ doğrudan 8255'e gider; $A_2 \to A_1$, $A_1 \to A_0$.

Böylece toplam yedi koşul ($A_7$-$A_3$, $A_0$, $M/\overline{IO}$) dekoderle kontrol edilir. Hoca dekoderin "elzem" olmadığını, ama üç biti aynı anda kontrol edebildiği ve etkinleştirme uçları koşulu sağlamazsa hiç çalışmadığı için pratik olduğunu söyledi.

## 3. Aynı seçimi kapılarla kurmak

### 3.1 Çalışmayan NAND zinciri

Hoca önce dekoder yerine art arda NAND kapılarıyla bir zincir kurdu: $A_3$ ile $A_4$ bir NAND'e, çıkışı $A_5$ ile bir sonraki NAND'e, sonra $A_6$, sonra $A_7$ ile yine NAND'e girdi (ekrandan, 00:25:00). Bir öğrencinin sorusu üzerine zincir giriş giriş test edildi.

**Soru:** Zincirdeki ara kapıların NAND değil AND olması, yalnız sonuncunun NAND olması gerekmiyor mu? Hepsi 1 olunca çalışmasını istiyoruz.

**Cevap:** Test sırasında $A_3 = A_4 = 1$ için ilk NAND 0 verir; 0 ile $A_5 = 1$ girişindeki ikinci NAND 1 verir; 1 ile $A_6 = 1$ girişindeki üçüncü NAND 0 verir; 0 ile $A_7 = 1$ girişindeki dördüncü NAND 1 verir. Bu ara değerler sonraki kapıda 1-0 kombinasyonları oluşturduğunda da 1 üretildiği için zincir, yalnız istenen adreste değil başka girişlerde de aynı çıkışı verebiliyor. Hoca "bu tasarım çalışmadı" dedi ve "en azından çalışmayan bir tasarımı nasıl düzeltiriz, onun örneğini vermiş olduk" diyerek öğrencinin önerisine geçti.

### 3.2 Öğrencinin çözümü

Öğrencinin tarif ettiği yapı şu oldu (ekrandan, 00:30:00 ve 00:35:00):

```text
A3 ─┐
A4 ─┴ AND ─┐
A5 ────────┴ AND ─┐
A6 ───────────────┴ AND ─┐
A7 ──────────────────────┴ AND ──(X)──┐
                                       NAND ── CS# 
M/IO# ─┐                              │
A0 ────┴ NOR ────────────(Y)──────────┘
```

- AND zinciri yalnız $A_3..A_7$'nin hepsi 1 iken $X = 1$ verir.
- $M/\overline{IO}$ ve $A_0$ için ilk akla gelen OR ve NAND denendi. NAND, 00 girişinde 1 verir ama 01 ve 10 girişlerinde de 1 verir; bu yüzden yanlış seçim yapar. Bir öğrencinin önerisiyle NOR kullanıldı: NOR yalnız 00 girişinde 1, diğer bütün girişlerde 0 verir. Böylece $Y = 1$ ancak $M/\overline{IO} = 0$ ve $A_0 = 0$ iken olur.
- Son NAND yalnız $X = Y = 1$ iken 0 verir, yani $\overline{CS} = 0$ ancak tam istenen adreslerde ve G/Ç çevriminde oluşur.

Hoca bu çözümün çalıştığını kabul etti ve kombinasyonların çok fazla olduğunu, farklı kapılarla başka doğru çözümler de kurulabileceğini söyledi.

### 3.3 Tek büyük NAND

**Soru:** Tek bir NAND kapısı kullansak, 1 olması gerekenleri doğrudan, 0 olması gerekenleri tersleyerek bağlasak sonuç 0 olur mu?

**Cevap:** Teoride evet. Çıkışın 0 olması için bütün girişlerin 1 olması gerekir; 1 beklenen bitler ($A_7$-$A_3$) doğrudan, 0 beklenenler ($A_0$, $M/\overline{IO}$) terslenerek bağlanırsa bu sağlanır. Ama gerçekte bu kadar girişli bir NAND kapısı yoktur (hocaya göre genelde en fazla 3 girişli bulunur); çözümlerde yalnız gösterim için kullanılır. Pratikte ya kapı diyagramı kurulur ya da dekoder kullanılır.

> **Hocanın vurgusu:** Kapılarla kurulan çözümlerde gözden kaçan bir senaryo olabilir. Hocanın önerisi dekoder kullanmaktır; sorularda "dekoderle yapın" ya da "iki dekoder kullanın" gibi kısıtlar da verilebilir.

## 4. Tek adresli ve sıra düzen yerleştirme

Önceki derste tek adreslere yerleştirme de çözülmüştü. Bu durumda bütün adreslerde $A_0 = 1$ olduğu için $A_0$ seçim lojiğine terslenerek (NOT ile) girer; port seçimini yine işlemcinin $A_2$ ve $A_1$'i yapar. <!-- BELİRSİZ: tek adresli ve sıra düzen örneklerinin başlangıç adresleri ekranda ve altyazıda net değil. -->

Sıra düzen (sequential, ardışık) yerleştirmede çift/tek ayrımı yoktur; dört yazmaç arka arkaya gelen dört adrestedir. Bu kez değişen bitler $A_1A_0$'dır ve devre buna göre kurulur. Ama bu durumda yazılan verinin 16 bitlik veri yolunun yüksek anlamlı 8 bitine mi (D8-D15) yoksa düşük anlamlı 8 bitine mi (D0-D7) gideceği $\overline{BHE}$ ile belirlenmelidir. Tek ve çift adresleri ayrı iki 8255'e verdiğimizde ise 16 bitlik veri yolu kendiliğinden elde edilir. Hoca bu çözümlemenin önemli olduğunu vurguladı.

## 5. 8255 modları ve kontrol kelimesi

### 5.1 Modlar

- **Mod 0 (basit G/Ç):** Porta veri yaz, porttan veri oku. Yazarken karşı tarafın hazır olmasını ya da okurken verinin güncel olup olmadığını kontrol etmeye gerek yoktur. İki adet 8 bitlik (A, B) ve iki adet 4 bitlik (C üst, C alt) port doğrudan kullanılır.
- **BSR (Bit Set/Reset):** Yalnız Port C için geçerlidir; Port C'nin istenen bir pinini 1 ya da 0 yapar. Önemi şuradadır: Mod 1'de Port C'nin bazı pinleri, işlemcideki bayraklar gibi bazı durumların kontrolünde kullanılacak ve bu pinleri dışarıdan tek tek 1 ya da 0 yapmak gerekecek.
- **Mod 1 (el sıkışma):** Ağ derslerinden bilinen karşılıklı onay (acknowledgement) mantığıyla çalışan okuma/yazma modu. Hoca bir hesap makinesi örneği verdi: bir porta tuş takımı, diğerine ekran bağlı olsun. Bir veri gönderilir, ekrana yazılır, sonra "yazdım, yeni veri gönderebilirsin" bilgisi gider ve ikinci veri ancak o zaman gelir. Bu bekleme ve haberleşme el sıkışmanın konusudur.
- **Mod 2:** Mod 1'deki el sıkışma burada da vardır ama çift yönlüdür: Port A üzerinden hem okuma hem yazma yapılabilir.

### 5.2 Kontrol kelimesi

Modlar arası seçim, 8255'in $A_1A_0 = 11$ ile seçilen kontrol yazmacına yazılan kelimeyle yapılır (ekrandan, 00:40:00):

| Bit | Anlamı |
|---|---|
| $D_7$ | 1: mod seçimi (Mod 0/1/2), 0: BSR |
| $D_6D_5$ | Grup A modu: 00 Mod 0, 01 Mod 1, 1X Mod 2 |
| $D_4$ | Port A: 1 giriş, 0 çıkış |
| $D_3$ | Port C üst (PC7-PC4): 1 giriş, 0 çıkış |
| $D_2$ | Grup B modu: 0 Mod 0, 1 Mod 1 |
| $D_1$ | Port B: 1 giriş, 0 çıkış |
| $D_0$ | Port C alt (PC3-PC0): 1 giriş, 0 çıkış |

Grup A ve Grup B farklı modlara alınabilir; örneğin Port A Mod 0'da, Port B Mod 1'de çalışabilir. Ancak Port B'nin yalnız Mod 0 ve Mod 1'i vardır, Mod 2'ye alınamaz. Nedeni, Mod 2'de Port C'nin bazı önemli bitlerinin Port A'nın el sıkışması için kullanılmasıdır; bu konu Mod 2 anlatılırken açılacak.

BSR'de $D_7 = 0$'dır. $D_3D_2D_1$ normal ikili kod gibi çalışır: 000 PC0, 001 PC1, ..., 111 PC7. En sağdaki $D_0$ biti seçilen pinin 1 mi 0 mı yapılacağını söyler.

> **Ders sonrası not:** Hoca "C portunun 7 portu olduğu için 7'ye kadar" dedi; Port C'nin PC0-PC7 olmak üzere 8 pini vardır ve 3 bitlik kod (000-111) bu 8 pini seçer.

## 6. Tuş takımı taraması: pull-up ve pull-down

Hoca önceki derste hızlı geçildiği için bu kısmı yeniden anlattı. "Sütundan sürülen" bir tuş takımı demek, sütun vektörünün (1, 2, 3 sütunları) baştan sona sırayla taranması, yani bu hatlara belli bir sırayla 1 ya da 0 verilmesi demektir. Satırlar ise okunur (ekrandan, 00:45:00). Ekrandaki iki Proteus devresinden biri satırları pull-up dirençli, diğeri pull-down dirençli tuş takımıydı.

Taramanın 0 ile mi 1 ile mi yapılacağını direnç türü belirler:

- **Pull-up:** Satırlar dirençle 1'e çekilidir. Sütunlar sırayla 0 ile taranır; basılan tuşun satırında 0 okunur. Kontrol edilen değer 0'dır. Örneğin ortadaki sütun taranırken 7, 8, 9 satırında yalnız 8'e basılmışsa 0 görülür.
- **Pull-down:** Satırlar dirençle 0'a çekilidir. Sütunlar 1 ile taranır; basılan tuşun satırında 1 okunur. Kontrol edilen değer 1'dir.

> **Hocanın vurgusu:** Pull-up istenen bir soruda pull-down varsayımıyla tasarım yapılırsa yazılan kodda yanlış değer kontrol edilir ve bütün soru yanlışa gider. Hoca, pull-up dirençli giriş sorulan sınavlarda her seferinde birkaç kişinin bu hatayı yaptığını söyledi.

## 7. 7 segment gösterge: ortak anot ve ortak katot

LED bir diyottur ve anot ile katot uçları vardır (ekrandan, 00:50:00).

- **Ortak katot:** İçerideki bütün LED'lerin katotları birleştirilir ve GND'ye (0) bağlanır. Bu uca 1 verilirse hiçbir segment çalışmaz. Segment uçlarına (anotlara) 1 verilince ilgili segment yanar.
- **Ortak anot:** Bütün anotlar birleştirilir ve 1'e bağlanır. Katot tarafına 0 verilen segment yanar; segmenti söndürmek için 1 verilir. Mantık terstir.

"0" rakamını yazmak için a, b, c, d, e, f yanmalı, g ve nokta (h) sönük kalmalıdır. Hoca H'yi en yüksek anlamlı bit, A'yı en düşük anlamlı bit kabul ederek iki kodu çıkardı (bağlantıya göre sıra değişebilir):

- Ortak katot: $hgfedcba = 0011\,1111 = 3FH$
- Ortak anot: $hgfedcba = 1100\,0000 = C0H$

İkisi de "0" yazar ama porta gönderilen değerler birbirinin tümleyenidir. Hoca ilk yazarken bit sırasını ters yazdığını fark edip düzeltti: en yüksek anlamlı bit aşağıdaki segmenttir.

> **Hocanın vurgusu:** "Bu diyagramlar önemli, ince nüansları var." Ortak anotlu bir gösterge isteniyorsa tasarım ve kod ona göre yapılmalıdır; aksi halde ters veri gönderilir ve ekranda bir şey çıkmaz. Hocaya göre en çok hata yapılan yerlerden biri budur.

## 8. Proteus örneği: 8255 ile 7 segment göstergeye yazmak

### 8.1 Devrenin analizi

Örnekte bir 8255'in Port B'sine 7 segment gösterge bağlıdır ve "0" yazılmak isteniyor. Hoca önce devreyi okuyarak gerekenleri çıkardı:

- Gösterge Port B'de olduğu için Port B çıkış olmalıdır. Port A ve Port C'nin önemi yoktur.
- El sıkışma gerekmediği için Mod 0 yeterlidir.

Sonra 8255'in G/Ç adres uzayında nereye yerleştiğine bakıldı (ekrandan, 00:55:00). Chip select 74LS137 dekoderin Y3 çıkışından gelir:

- Y3'ün 0 olması için C B A girişlerine 011 gelmelidir. A, B, C girişlerine $A_5$, $A_6$, $A_7$ bağlıdır; yani $A_7 = 0$, $A_6 = 1$, $A_5 = 1$.
- $A_0$ bir NOT kapısından geçerek E1'e gider; balon (bubble) yoksa uç 1'de aktiftir, NOT olduğu için $A_0 = 0$ olmalıdır.
- $M/\overline{IO}$ aktif düşük E2'ye gider; G/Ç çevriminde 0'dır.
- $A_4$ ve $A_3$ bir OR kapısından LE (latch enable) ucuna gider. Bu uç 0'da etkindir; OR kapısının 0 verebildiği tek durum 00 olduğu için $A_4A_3 = 00$.
- $A_2A_1$ 8255'in port seçim uçlarına bağlıdır.

Böylece (ekrandan, 01:00:00):

| $A_7A_6A_5A_4A_3$ | $A_2A_1$ | $A_0$ | Adres | Yazmaç |
|---|---|---|---|---|
| 01100 | 00 | 0 | 60H | Port A |
| 01100 | 01 | 0 | 62H | Port B |
| 01100 | 10 | 0 | 64H | Port C |
| 01100 | 11 | 0 | 66H | Kontrol |

Hoca adresleri çıkarmanın asıl amacının kontrol kelimesinin gönderileceği 66H adresini bulmak olduğunu söyledi; entegre önce programlanmalıdır. Soru tersinden de sorulabilir: "60H adresinden başlayarak yerleştirin" denip diyagramı kurmak öğrenciye bırakılabilir.

### 8.2 Kaynak kod

Ekrandaki kod (ekrandan, 01:05:00):

```asm
STAK    SEGMENT PARA STACK 'STACK'
        DW 20 DUP(?)
STAK    ENDS

DATA    SEGMENT PARA 'DATA'
DIGITS  DB 0C0H
DATA    ENDS

CODE    SEGMENT PARA 'CODE'
        ASSUME CS:CODE, DS:DATA, SS:STAK
START:
        MOV AX, DATA
        MOV DS, AX
        MOV AL, 80H
        OUT 66H, AL
        MOV AL, 0FFH
        OUT 62H, AL
        MOV AL, 0FFH
        OUT 64H, AL
        MOV AL, DIGITS
        OUT 62H, AL
ENDLESS:
        JMP ENDLESS
CODE    ENDS
        END START
```

Adım adım:

1. `DIGITS DB 0C0H`: veri kesiminde gösterilecek rakamın kodu tutulur. Değerin neden 0C0H olduğu göstergenin türüne bağlıdır.
2. **Soru (sohbete):** Bu gösterge ortak anot mu, ortak katot mu? **Cevap:** Ortak anot; ortak uç 1 (artı) ile beslenir. Bu yüzden yanacak segmentlere 0 verilir ve "0" için C0H gönderilir. Ortak katot olsaydı 3FH gönderilecekti.
3. `MOV AX, DATA` / `MOV DS, AX`: veri kesimi DS'ye alınır.
4. Kontrol kelimesi: $D_7 = 1$ (BSR değil, mod seçimi), $D_6D_5 = 00$ (Mod 0), $D_4$ Port A (önemsiz, 0), $D_3$ Port C üst (önemsiz, 0), $D_2 = 0$ (Grup B Mod 0), $D_1 = 0$ (Port B kesin çıkış), $D_0$ Port C alt (önemsiz, 0). Sonuç $1000\,0000 = 80H$, 66H'ye yazılır.
5. Port B'ye (62H) 0FFH yazılır. Ortak anotta 1 segmenti söndürdüğü için bu, göstergede önceden ne varsa temizler.
6. Port C'ye (64H) 0FFH yazılır; bu örnekte Port C kullanılmadığı için önemli değildir.
7. `DIGITS` AL'ye alınıp Port B'ye yazılır; göstergede "0" görünür.

### 8.3 Rakam dizisi ve dört gösterge

Aynı yapı dört gösterge ile de kurulabilir. Adresleme aynıdır; fark, Port C'nin göstergeleri seçmek (çoğullamak) için kullanılmasıdır. Önceden ortak anot doğrudan artı 5 V'a bağlanıyordu; burada her göstergenin ortak ucu Port C'nin bir pininden sürülür. Birinci adımda Port C'ye birinci göstergeyi seçen değer gönderilir; o gösterge etkinken Port B'ye ne yazılırsa yalnız onda görünür. İkinci adımda ikinci gösterge seçilir, ve böyle devam eder. Bu, göstergelerin etkinleştirme uçlarını seçmek gibi düşünülebilir.

Bu örneğin kodunda 0'dan 9'a kadar rakamların ortak anot kodları bir dizi olarak tanımlanır (ekrandan, 01:10:00):

```asm
DIGITS  DB 0C0H, 0F9H, 0A4H, 0B0H, 99H, 92H, 82H, 0F8H, 80H, 98H
```

Kontrol kelimesi yine 80H'dir (yalnız Port B'nin çıkış olması önemlidir). Port B'ye 0FFH yazılıp gösterge silinir. Port C'ye 0FFH yazılması bu kez önemlidir: ortak anot olduğu için bütün göstergeler etkin olur. Ortak katotlu bir yapıda etkinleştirme 0 ile yapılacaktı. Sonra `MOV AL, DIGITS[1]` gibi bir indisle dizinin istenen elemanı alınıp Port B'ye yazılır.

Dizideki kodlar python ile kontrol edildi: H en anlamlı, A en düşük anlamlı bit olmak üzere her kodun 0 olan bitleri sırasıyla 0, 1, ..., 9 rakamlarının segmentlerini verir. 98H'de d segmenti sönüktür, yani 9 alt çizgisiz yazılır.

Hoca, dört göstergede "1234" yazdırmayı evde denemeyi önerdi (bkz. Örnek Sorular).

## 9. Proteus örneği: 4 düğme ve 4 LED

### 9.1 Devre ve problem

Bu örnekte dört düğme pull-up dirençlerle Port C'nin alt yarısına (PC0-PC3), dört LED Port C'nin üst yarısına (PC4-PC7) bağlıdır (ekrandan, 01:15:00). Düğmeler basılmadığında 1, basıldığında 0 okunur. Pull-down olsaydı basılan düğme 1 okunacak ve 1 kontrol edilecekti.

İstenen davranış: bir düğmeye basılınca aynı sıradaki LED sönsün, düğme bırakılınca da sönük kalsın; başka bir düğmeye basılınca önceki LED yeniden yansın, yeni düğmenin LED'i sönsün. Yani aynı anda iki LED sönmez. Hoca bu tür bir problemin sözle anlatılınca zor göründüğünü, ama diyagram çizildikten sonra adım adım mantıkla çözüldüğünü söyledi. Sınavda daha karışık bir eşleme de sorulabilir (örneğin 2. düğmeye basınca 2. LED, 3. düğmeye basınca 1. LED gibi); amaç pull-up'ta 0, pull-down'da 1 kontrol edileceğini bilmektir.

### 9.2 Basılma kontrolü

Düğmeye basılıp basılmadığı bir koşul yapısıyla da, doğrudan `CMP` komutuyla da anlaşılabilir. Pull-up nedeniyle basılmadığında okunan bütün bitler 1'dir; okunan değer FFH ile karşılaştırılırsa eşitlikte (`JZ`) döngü başa döner. Bir düğmeye basıldığında eşitlik bozulur ve program devam eder.

### 9.3 Kontrol kelimesi

Port C'nin alt ve üst yarısı ayrı ayarlanabildiği için alt yarı giriş, üst yarı çıkış yapılır. Hocanın kurduğu kelime: $D_7 = 1$, $D_6D_5 = 00$, $D_4 = 0$ (Port A önemsiz), $D_3 = 0$ (PC üst çıkış), $D_2 = 0$, $D_1 = 0$ (Port B önemsiz), $D_0 = 1$ (PC alt giriş). Sonuç $1000\,0001 = 81H$ (ekrandan, 01:35:00).

### 9.4 Kaynak kod

Ekrandaki kod (ekrandan, 01:35:00):

```asm
CODE    SEGMENT PUBLIC 'CODE'
        ASSUME CS:CODE
START:
        MOV AL, 81H
        OUT 66H, AL
        MOV AL, 0FFH
        OUT 64H, AL
ENDLESS:
        IN  AL, 64H
        OR  AL, 0F0H
        CMP AL, 0FFH
        JZ  ENDLESS
        MOV CL, 4
        SHL AL, CL
        OUT 64H, AL
        JMP ENDLESS
CODE    ENDS
        END START
```

Adım adım:

1. 81H kontrol kelimesi 66H'ye yazılır.
2. Port C'ye 0FFH yazılır: başlangıçta bütün LED'ler yanar.
3. Döngüde Port C okunur. `OR AL, 0F0H` ile üst yarı 1'e çekilir, alt yarı (düğmeler) aynen geçer.
4. `CMP AL, 0FFH`: hiç basılmadıysa eşitlik olur ve `JZ` başa döner. Bu durumda porta yeniden yazılmadığı için LED'lerin son hali korunur; basılıp bırakılan düğmenin LED'i bu yüzden sönük kalır. Hoca `OR` satırı yazılmazsa bırakınca LED'in yeniden yanma durumunun oluşacağını söyledi.
5. Basıldıysa alt yarıdaki 0, `SHL AL, CL` ile 4 bit sola kaydırılır ve üst yarıda aynı sıradaki LED'in bitine gelir. Örneğin PC2'deki düğmeye basılırsa:
   - Okunan alt yarı: 1011, `OR` sonrası AL = 1111 1011 = FBH (ara adım eklendi).
   - 4 bit sola kaydırma: AL = 1011 0000 = B0H.
   - `OUT 64H, AL`: PC6 = 0, diğer LED'ler 1; yalnız PC6'daki LED söner.
6. Hoca sağa kaydırmanın ya da döndürme komutlarının da kullanılabileceğini söyledi; önemli olan 0'ın aynı indise gelmesidir.

## 10. BSR modu örneği

Mod 1'e geçmeden önce Mod 0 slaytlarının üstünden hızlıca geçildi ve bir BSR örneği çözüldü (ekrandan, 01:40:00).

Soru: 80H adresinden itibaren ardışık çift adreslere yerleştirilmiş bir 8255'te PC2'yi lojik 1 yapacak, PC6'da ise doluluk oranı (duty cycle) %66 olan bir kare dalga üretecek şekilde programlayın.

Adresler 80H, 82H, 84H, 86H olduğundan kontrol yazmacı 86H'dir.

**PC2 = 1:** $D_7 = 0$ (BSR), $D_6D_5D_4$ önemsiz (0), $D_3D_2D_1 = 010$ (PC2), $D_0 = 1$ (set). Kelime $0000\,0101 = 05H$.

**PC6'da %66 kare dalga:** %66 doluluk, periyodun üçte ikisi yüksek, üçte biri düşük demektir; örneğin $2T$ yüksek, $T$ düşük. Hoca ilk çizimde tersini (%33) çizdiğini sonra düzeltti. PC6'yı set etmek için $0xxx\,1101$ (x = 0 ile 0DH), reset etmek için $0xxx\,1100$ (0CH) yazılır. Slayttaki program:

```asm
        MOV AL, 00000101B
        OUT 86H, AL
AGAIN:  MOV AL, 0xxx1101B   ; PC6 = 1
        OUT 86H, AL
        CALL Delay
        CALL Delay
        MOV AL, 0xxx1100B   ; PC6 = 0
        OUT 86H, AL
        CALL Delay
        JMP AGAIN
```

İki gecikme boyunca yüksek, bir gecikme boyunca düşük kalan bir sinyal üretildiği için bu küçük bir sinyal üreteci olur. Slaytta `x` bitleri önemsiz bit olarak bırakılmıştır; derlenecek kodda bunlara 0 ya da 1 verilmelidir.

## 11. Mod 1'e giriş: el sıkışma

### 11.1 Genel yapı

Mod 1'de çok önemli bir etken vardır: el sıkışma (handshake). İki port arasındaki iletişimde ya da Port A'ya bir veri geldiğinde işlemci portu boşuna sürekli kontrol etmez; veri geldiğinde el sıkışma işaretiyle haber alır ve o zaman okur, karşı taraf hazır olduğunda yazar. Slayta göre Mod 1, el sıkışma işaretleriyle kontrollü tek yönlü veri gönderme ya da alma sağlar (Mod 2'de çift yönlü) (ekrandan, 01:45:00).

- Mod 1'de Port A ve Port B veri taşır, tek yönlüdür: kontrol kelimesinde Port A giriş, Port B çıkış dendiyse öyle çalışırlar.
- Port C'nin pinleri el sıkışma işaretleri için ayrılır. Her grup için 8 bit veri ve 4 bit kontrol işareti vardır; Port C'nin kalan pinlerinden ikisi her grup için serbest G/Ç olarak kalır.
- Grup A ve Grup B ayrı ayrı Mod 1 için programlanabilir.

### 11.2 Pin atamaları ve kontrol kelimeleri

Ekrandaki Mod 1 şemalarından (ekrandan, 01:45:00):

| Durum | Kontrol kelimesi | El sıkışma pinleri | Serbest |
|---|---|---|---|
| Port A giriş | $D_7D_6D_5D_4 = 1011$, $D_3$ = PC6,7 yönü | $\overline{STB_A}$ = PC4, $IBF_A$ = PC5, $INTR_A$ = PC3 | PC6, PC7 |
| Port A çıkış | $D_7D_6D_5D_4 = 1010$, $D_3$ = PC4,5 yönü | $\overline{OBF_A}$ = PC7, $\overline{ACK_A}$ = PC6, $INTR_A$ = PC3 | PC4, PC5 |
| Port B giriş | $D_7 = 1$, $D_2D_1 = 11$ | $\overline{STB_B}$ = PC2, $IBF_B$ = PC1, $INTR_B$ = PC0 | - |
| Port B çıkış | $D_7 = 1$, $D_2D_1 = 10$ | $\overline{OBF_B}$ = PC1, $\overline{ACK_B}$ = PC2, $INTR_B$ = PC0 | - |

İşaretlerin anlamları:

- $\overline{STB}$ (strobe): karşı tarafın "veriyi gönderdim, veri yolumda, al" işareti. 8255 bunu Port C'yi (status) okuyarak izler; geldiyse veri tutulur ve okunur.
- $IBF$ (input buffer full): 8255 veriyi aldığında üretir ve karşı tarafa "veriyi aldım, yeni veri gönderebilirsin" der. Hocaya göre bu bir anlamda onaydır.
- $\overline{OBF}$ (output buffer full): "veri yoluna veriyi koydum" işareti; karşı taraf için strobe'a karşılık gelir.
- $\overline{ACK}$ (acknowledge): karşı tarafın "veriyi aldım" yanıtı; bunu gören taraf yeni veri gönderebilir.
- $INTR$: işlemciyi bilgilendiren kesme çıkışı. INTE A ve INTE B iç kesme izin bitleridir; slayta göre giriş modunda PC4 ve PC2'nin BSR ile set/reset edilmesiyle kontrol edilir. Bu, BSR modunun Mod 1'deki kullanım yerlerinden biridir.

Okuma yapılırken $\overline{RD}$'nin, yazma yapılırken $\overline{WR}$'nin 0 olması gerektiği de bilinmelidir. Hoca pin numaralarının ezberlenmeyeceğini, bu diyagramın okunmasının bilinmesi gerektiğini söyledi; şemanın daha okunaklı bir çizimi de slaytlarda var.

> **Ders sonrası not:** Hoca ACK'yi bir yerde "karşı taraf hazır mı sinyali" diye tanıttı; slayttaki tanıma göre $\overline{ACK}$ = 0, Port A ya da Port B'deki verinin karşı tarafça kabul edildiğini bildirir. Hemen ardından hocanın kendisi de "karşı taraf bu veriyi almış, ben yeni veri gönderebilirim" diye aynı anlamı verdi.

### 11.3 Giriş zamanlaması

Mod 1 giriş zamanlama diyagramı adım adım şöyle okundu (ekrandan, 01:50:00):

1. Çevre birimi veriyi yola koyar ve $\overline{STB}$'yi düşürür ("veriyi yolladım"; strobe 0'da aktiftir).
2. Belli bir gecikmeden ($t_{SIB}$) sonra 8255 IBF'yi 1 yapar: "veriyi okuyorum".
3. $\overline{STB}$ yeniden 1'e çıktığında veri yoldan alınmıştır. IBF = 1 iken bu yükselen kenardan sonra ($t_{SIT}$) INTR 1 olur.
4. Kesme gelince işlemci $\overline{RD}$'yi 0'a düşürüp okur. Kesmeden önce okumanın anlamı yoktur, çünkü el sıkışma daha bitmemiştir.
5. Okuma bitince $\overline{RD}$ yeniden 1'e çıkar; yeni bir şey olmadığı için tekrar okunmaz. IBF de düşerek karşı tarafı bilgilendirir.

> **Ders sonrası not:** Hoca kesmenin "strobe bittikten bir süre sonra" bittiğini söyledi. Slayttaki tanıma göre INTR, $\overline{STB}$ = 1, IBF = 1 ve INTE = 1 iken kurulur ve $\overline{RD}$'nin düşen kenarıyla sıfırlanır ($t_{RIT}$). IBF ise $\overline{STB}$'nin düşmesiyle kurulur ve $\overline{RD}$'nin yükselen kenarıyla sıfırlanır ($t_{RIB}$).

### 11.4 Çıkış zamanlaması

Çıkışta işlemci bir $\overline{WR}$ işaretiyle porta yazar. Bunu karşı tarafa bildirmek için 8255 $\overline{OBF}$'yi düşürür: "bir veri var, al". Karşı taraf veriyi almayı bitirince $\overline{ACK}$ gönderir: "veriyi aldım". Bunun üzerine $\overline{OBF}$ kalkar. Hoca Mod 1'e bu derste yalnız hızlı bir giriş yapıldığını, diyagramların ve örneklerin sonraki derste ayrıntılı işleneceğini söyledi.

## Örnek Sorular

### Soru 1: F8H'den başlayan çift adresli 8255

(ekrandan, 00:15:00 ve 00:20:00)

Başlangıç G/Ç adresi F8H olan ve yalnız çift adresleri kullanan bir 8255 yerleştirin.

**Çözüm (derste verildi):**

- Adresler: Port A F8H, Port B FAH, Port C FCH, kontrol FEH.
- Port seçimi: işlemcinin $A_2 \to$ 8255 $A_1$, işlemcinin $A_1 \to$ 8255 $A_0$.
- Chip select: '138 dekoderin girişlerine $A_3A_4A_5$; 111'de Y7 = 0 $\to \overline{CS}$. $\overline{E1} = M/\overline{IO}$, $\overline{E2} = A_0$, $E3 = A_7 \cdot A_6$.

### Soru 2: Aynı seçimi kapılarla kurmak

(derste sözlü, 00:22:20 ve 00:33:02)

Dekoder kullanmadan, kapılarla aynı $\overline{CS}$'yi kurun.

**Çözüm (derste verildi):** $A_3$-$A_7$ art arda AND kapılarıyla birleştirilir ($X$). $M/\overline{IO}$ ve $A_0$ NOR kapısına girer ($Y$, yalnız 00'da 1). $\overline{CS} = \overline{X \cdot Y}$ (NAND). Teoride tek büyük NAND (1 beklenenler doğrudan, 0 beklenenler terslenmiş) da olur, ama o kadar girişli kapı pratikte yoktur.

### Soru 3: Gösterge türü

(derste sözlü, 00:58:43)

Port B'ye bağlı göstergeye "0" yazmak için 0C0H gönderiliyor. Bu gösterge ortak anot mu, ortak katot mu?

**Cevap (derste verildi):** Ortak anot. Ortak uç 1 ile beslenir, yanacak segmentlere 0 verilir: $hgfedcba = 1100\,0000$. Ortak katotta aynı rakam için 3FH gönderilirdi.

### Soru 4: 60H adresli 8255 ile göstergeye "0" yazmak

(ekrandan, 01:00:00 ve 01:05:00)

Ekrandaki 74LS137 bağlantılı devrede 8255'in adreslerini bulun ve Port B'deki ortak anotlu göstergeye "0" yazan programı yazın.

**Çözüm (derste verildi):** $A_7A_6A_5 = 011$, $A_4A_3 = 00$, $A_0 = 0$; Port A 60H, Port B 62H, Port C 64H, kontrol 66H. Kontrol kelimesi 80H. Program: `MOV AL,80H / OUT 66H,AL / MOV AL,0FFH / OUT 62H,AL / MOV AL,0C0H / OUT 62H,AL`. Ayrıntılı kod 8.2'de.

### Soru 5: Dört göstergede "1234"

(derste sözlü, 01:11:16)

Dört ortak anotlu göstergenin ortak uçlarını Port C ile, segmentlerini Port B ile sürerek hepsinde aynı anda "1 2 3 4" görünecek şekilde programı genişletin.

> **Çözüm (derste verilmedi, yalnız yöntem söylendi):** Port C bir döngü içinde durmadan taranır; her adımda tek gösterge seçilir ve Port B'ye o göstergenin rakam kodu (DIGITS dizisinden 0F9H, 0A4H, 0B0H, 99H) yazılır. Tarama yeterince hızlı olursa dört rakam aynı anda yanıyor görünür. <!-- BELİRSİZ: Port C'nin hangi pinlerinin hangi göstergeye bağlı olduğu ve seçimin hangi değerle yapıldığı ekranda okunamadı; bu yüzden kod yazılmadı. -->

### Soru 6: 4 düğme, 4 LED

(ekrandan, 01:15:00 ve 01:35:00)

Port C'nin alt yarısına pull-up dirençli dört düğme, üst yarısına dört LED bağlıdır. Bir düğmeye basılınca aynı sıradaki LED sönsün ve düğme bırakılınca sönük kalsın; başka düğmeye basılınca önceki LED yeniden yansın.

**Çözüm (derste verildi):** Kontrol kelimesi 81H. Döngü: `IN AL,64H / OR AL,0F0H / CMP AL,0FFH / JZ ENDLESS / MOV CL,4 / SHL AL,CL / OUT 64H,AL`. PC2'deki düğme için AL: FBH $\to$ B0H, PC6'daki LED söner. Ayrıntılı kod 9.4'te.

### Soru 7: BSR ile PC2 ve PC6

(ekrandan, 01:40:00)

80H adresinden itibaren ardışık çift adreslere yerleştirilmiş bir 8255'te PC2'yi lojik 1 yapacak ve PC6'da %66 doluluk oranlı kare dalga üretecek şekilde programlayın.

**Çözüm (derste verildi):** Kontrol adresi 86H. PC2 = 1 için 05H. Döngüde PC6 set (0xxx1101), iki gecikme; PC6 reset (0xxx1100), bir gecikme; başa dön. Kod 10. bölümde.

## Dersin Toparlaması

Bu derste önceki haftada hızlı geçilen 8255 konuları pekiştirildi. Çift adreslere yerleşen bir 8255'te port seçiminin işlemcinin $A_2A_1$ bitleriyle yapıldığı, chip select'in dekoderle ya da kapılarla kurulabileceği, kapılı çözümlerin her giriş kombinasyonu için test edilmesi gerektiği görüldü. Sıra düzen yerleştirmede $\overline{BHE}$'nin gerekliliği hatırlatıldı. Kontrol kelimesi bit bit yeniden okundu; pull-up/pull-down farkının tuş takımı taramasını, ortak anot/ortak katot farkının göstergeye gönderilen değeri nasıl ters çevirdiği vurgulandı. Proteus'ta 60H adresli 8255 ile göstergeye rakam yazma ve Port C'nin iki yarısıyla düğme-LED uygulaması adım adım incelendi.

Dersin son kısmında BSR modu bir kare dalga üreteci örneğiyle uygulandı ve Mod 1'e giriş yapıldı: Port A ve Port B tek yönlü veri taşırken Port C'nin pinleri STB, IBF, OBF, ACK ve INTR gibi el sıkışma işaretlerine ayrılır. Mod 1 zamanlama diyagramları ve örnekleri sonraki derste ayrıntılı işlenecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
