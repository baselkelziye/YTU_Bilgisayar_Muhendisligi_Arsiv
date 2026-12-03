# Ders 3 Genişletilmiş Notu: Tek Çevrimli Bilgisayar: Kontrol Kelimesi, Komut Kümesi, Komut Çözücü ve Boru Hattına Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Veri yolunun tekrarı
- 2. Veri yolu kontrol işaretleri
- 3. MB ile MD farkı
- 4. Kontrol kelimesi ve kodlaması
- 5. RTL mikroişlemlerinden kontrol kelimesine
- 6. Tek çevrimli bilgisayarın bellek birimleri ve komut formatları
- 7. Kontrol birimi, dallanma ve dalsız programlama
- 8. Tek çevrim, çok çevrim ve boru hattına giriş
- 9. Komut kümesi
- 10. Komutların bellekte ikili gösterimi
- 11. Komut çözücü ve kontrol bitleri
- Örnek Sorular

Ders, merkezi işlem birimi (CPU) tasarımının devamıdır. Anlatım Mano ve Kime'nin "Logic and Computer Design Fundamentals" (4. baskı) kitabının 9. bölüm slaytları üzerinden yürür; hoca slaytların üzerine metin kutuları ve el çizimleriyle örnekler ekler. Önce geçen haftaki veri yolu (datapath) hatırlanır, ardından kontrol işaretleri tek tek tanımlanır ve RTL (register transfer language) ile verilen işlemler elle kontrol kelimesine çevrilir. Aradan sonra veri yoluna komut belleği, program sayacı ve kontrol birimi eklenerek tek çevrimli donanımlı (single-cycle hardwired) bilgisayar tamamlanır; arada boru hattı (pipeline) mantığına kısa bir giriş yapılır.

## 1. Veri yolunun tekrarı

### 1.1 Yazmaç dosyası

Genel resimde mavi ile işaretli yazmaç dosyası (register file) sistemin senkron ardışıl kısmıdır: durum değişimleri, yani yazmaçlara veri yazılması saat kenarıyla olur. Hoca yazmaç dosyasını bir kara kutu gibi düşünmeyi önerir. İçinde 4, 8 ya da daha fazla yazmaç bulunur. İstenen bir yazmaç A çıkış kanalına, istenen başka bir yazmaç (ya da aynısı) B çıkış kanalına aktarılabilmeli, kombinasyonel blokların ürettiği sonuç da herhangi bir yazmaca yazılabilmelidir.

İçeride $2^m$ adet $n$ bitlik yazmaç varsa A kanalı için $m$ bitlik A adresi, B kanalı için $m$ bitlik B adresi ve sonucun yazılacağı yazmaç için $m$ bitlik hedef (destination) adresi gerekir. A ve B çıkışları $n$ bittir (ekrandan, 00:30:00). A ve B kanalları birbirinden bağımsızdır; aynı yazmaç iki kanala birden de verilebilir.

Sonucun yazmaca yazılıp yazılmayacağını ayrı bir kontrol ucu, yazma (write) ucu belirler. Kombinasyonel devre hangi işlem seçilirse seçilsin bir çıkış üretir ve bu değer D veri girişine kadar gelir. Örneğin amaç belleğe yazmaksa yazmaç dosyasının yazma ucuna 0, belleğin yazma ucuna 1 verilir.

### 1.2 Sabit girişi ve MUX B

Komutun içine gömülü gelen sabit değerler (constant in), yazmaç dosyasının B çıkışıyla birlikte MUX B üzerinden fonksiyon biriminin B girişine verilir. İki seçenek olduğu için seçim tek bitle yapılır.

Hoca ödevdeki ikinci soruyu hatırlatır: orada A ve B yazmaçlarına dışarıdan sabit atanabilmesi isteniyordu ve bazı çözümler hem A hem B kanalına birer MUX koymuştu. Bu çözüm de doğru kabul edildi, ama iki MUX ek maliyettir. Sabit içeren bütün işlemler B kanalı üzerinden yapılabildiği için tek MUX ile işlem kaybı olmaz.

### 1.3 Veri belleği ve MUX D

Sistemde bir veri belleği (data memory) de bulunabilir. Bu tasarımda bellek adresi yalnız A kanalından, belleğe yazılacak veri yalnız B kanalından gelir. Adres $n$ bit, veri $n$ bit olduğundan bellek kapasitesi $2^n \times n$ bittir. Yazma için 1 bitlik memory write (MW) ucu aktif edilir.

MW aktif edilmese bile A kanalındaki değer her durumda bellek için bir adres sayılır ve o adresin içeriği bellek çıkışından MUX D'ye kadar gelir. Yani bilinçli bir bellek işlemi yapılmasa da bellekten bir veri MUX D'ye ulaşmış olabilir. MUX D, yazmaç dosyasına geri gidecek veriyi fonksiyon biriminden mi bellekten mi alacağını seçer.

### 1.4 Fonksiyon birimi: öteleyici ve ALU

Fonksiyon birimi (function unit) içinde öteleyici (shifter) ve aritmetik-lojik birim (ALU) iki ayrı blok olarak tasarlanmıştır; çıkışları içteki MUX F ile seçilir (ekrandan, 00:15:00). Fonksiyon seçme (function select, FS) bitlerinin sayısı toplam işlem sayısıyla belirlenir.

Öteleyici kombinasyonel bir devredir. Ödevdeki ötelemeli ve paralel yüklemeli yazmaçta her bit katmanı için hem bir flip-flop hem bir MUX vardı. Burada flip-floplar yazmaç dosyasındaki yazmaçlardır; öteleyici yalnız o tasarımın MUX katına karşılık gelir. Sağa/sola bir birim öteleme, doğrudan aktarma ya da bir, iki, üç birim sağa veya sola döndürme gibi işlemler MUX'larla kurulabilir.

Öteleme ile döndürme farkı şöyledir:

- Sağa ötelemede en düşük anlamlı bit kaybolur, soldan 0 girer; sola ötelemede en yüksek anlamlı bit kaybolur, sağdan 0 girer. Bu yüzden öteleme aritmetik olarak ikiyle bölme ya da ikiyle çarpmaya denk gelir.
- Sağa döndürmede çıkan en düşük anlamlı bit en yüksek anlamlı bitten geri girer; sola döndürmede tersi olur. Bit kaybı yoktur.

Lojik birimde her bit dilimi (bit slice) için AND, OR, XOR, NOT işlemleri yapılıp bir MUX katıyla seçilir. Aritmetik birimde ise $n$ bitlik paralel toplayıcı kullanılır, çünkü istenen işlemler (artırma, azaltma, toplama, çıkarma, doğrudan aktarma) toplayıcıyla yapılabilir. En genel yapıda toplayıcının X girişine bir A giriş lojiği, Y girişine bir B giriş lojiği, elde girişine bir elde lojiği bağlanır ve hepsi S kontrol bitleriyle sürülür; toplayıcı $G = X + Y + C_{in}$ üretir, taşma varsa $C_{out}$ 1 olur (ekrandan, 00:20:00). Geçen haftaki örnek bunun basitleştirilmiş hâliydi: A giriş lojiği yalnız bir tel, elde girişi doğrudan S2 bitiydi ve 8 işlem için S0, S1, S2 olmak üzere 3 kontrol biti yetiyordu.

> **Hocanın vurgusu:** Paralel toplayıcı arka arkaya bağlı tam toplayıcılardan oluşur. Dışarıdan verilen elde (ya da S2) yalnız en düşük anlamlı tam toplayıcının elde girişine bağlıdır; diğer tam toplayıcıların elde girişine bir önceki katın elde çıkışı bağlanır. Kontrol işaretini her kata bağlamak hatalı bir yaklaşımdır.

## 2. Veri yolu kontrol işaretleri

Hoca, bu noktaya kadarki kontrol işaretlerini ekranda listeler (ekrandan, 00:30:00):

- RW (register file write): sonucun yazmaç dosyasına yazılıp yazılmayacağı.
- DA (destination address): sonucun yazılacağı yazmaç.
- AA (A address): yazmaç dosyasının A çıkışına hangi yazmacın verileceği.
- BA (B address): B çıkışına hangi yazmacın verileceği.
- MB (MUX B select): fonksiyon biriminin B girişine sabit mi, yazmaç dosyasının B çıkışı mı gideceği.
- FS (function select): fonksiyon biriminin yapacağı işlem.
- MD (MUX D select): hedef veriye fonksiyon birimi çıkışı mı, bellek verisi mi gideceği.
- MW (memory write): A kanalındaki adrese B kanalındaki verinin yazılıp yazılmayacağı.

Fonksiyon biriminin işlemleri şunlardır: aritmetik birimde 8 işlem (A'yı aktarma, artırma, A+B, A+B+1, A+B̄, A+B̄+1 yani A−B, A−1 ve ikinci bir A aktarma), lojik birimde 4 işlem (bit düzeyinde AND, OR, XOR ve NOT A), öteleyicide 3 işlem (B'yi aktarma, B'yi sağa öteleme, B'yi sola öteleme). B aktarma öteleyicinin içine gömülüdür, çünkü önceki bütün aktarmalar yalnız A kanalınındır. Toplam 15 işlem olduğu için FS 4 bittir; 1111 kodu kullanılmaz (ekrandan, 00:25:00).

İçeride 8 yazmaç varsa genişlikler: RW 1, DA 3, AA 3, BA 3, MB 1, FS 4, MD 1, MW 1 bit. Bunlar şimdilik yalnız veri yolunu kapsar; kontrol birimine geçildiğinde başka işaretler de eklenir.

## 3. MB ile MD farkı

**Soru:** MD ile MB aynı işi yapmıyor mu?

**Cevap:** Hoca bunu D veri girişine üç farklı değer getirme örneğiyle cevaplar (ekrandan, 00:30:00):

- D verisine R1'i A kanalından getirmek: AA = R1, FS = A aktarma, MD = 0. MB'ye ne verildiği önemli değildir (X).
- D verisine bellek verisini getirmek: MD = 1. Fonksiyon birimi kullanılmadığı için MB yine X'tir.
- D verisine komuttaki sabiti getirmek: sabit yalnız B kanalından gelebildiği için MB = 1, FS = B aktarma (1100), MD = 0.
- D verisine R1'i B kanalından getirmek: BA = R1, MB = 0, FS = B aktarma, MD = 0.

Sonuç olarak MB fonksiyon biriminin girişindeki seçimi, MD ise yazmaç dosyasına giden verinin seçimini yapar. Hangi kanalın kullanıldığına ve istenen işleme göre farklı değerler alırlar; aynı işi yapmazlar.

## 4. Kontrol kelimesi ve kodlaması

Komut kümesi mimarisinde (ISA) bir komut, yapılacak işlemi (opcode) ve işlenenleri sıkıştırılmış biçimde kodlar. Kontrol işaretleri ise bu komuta karşılık donanıma verilmesi gereken bitlerdir ve genişlikleri komut genişliğinden farklıdır. Komutlar, örneğin 10 ya da 15 bit gibi, daha paketlenmiş tutulur ki program daha az yer kaplasın. Dersin amacı komuttan kontrol işaretine nasıl geçildiğini görmektir.

Veri yolunun kontrol kelimesi 16 bittir (ekrandan, 00:45:00):

| Bitler | 15-13 | 12-10 | 9-7 | 6 | 5-2 | 1 | 0 |
|---|---|---|---|---|---|---|---|
| Alan | DA | AA | BA | MB | FS | MD | RW |

Kodlama (Tablo 9-5, ekrandan, 00:40:00):

- DA, AA, BA: R0 = 000, R1 = 001, ..., R7 = 111.
- MB: yazmaç 0, sabit 1.
- MD: fonksiyon 0, bellek verisi (data in) 1.
- RW: yazma yok 0, yazma 1.
- FS:

| FS | İşlem | FS | İşlem |
|---|---|---|---|
| 0000 | F = A | 1000 | F = A ∧ B |
| 0001 | F = A + 1 | 1001 | F = A ∨ B |
| 0010 | F = A + B | 1010 | F = A ⊕ B |
| 0011 | F = A + B + 1 | 1011 | F = Ā |
| 0100 | F = A + B̄ | 1100 | F = B |
| 0101 | F = A + B̄ + 1 | 1101 | F = sr B |
| 0110 | F = A − 1 | 1110 | F = sl B |
| 0111 | F = A | | |

FS'nin iç karşılığı Tablo 9-4'te verilir (ekrandan, 00:25:00 ve 00:35:00): ilk 12 kodda MF = 0 ve G select FS ile aynıdır (lojik işlemlerde 1X00, 1X01, 1X10, 1X11); son üç kodda MF = 1 ve H select 00, 01, 10 olur. MF biti öteleyicinin mi ALU'nun mu çıkışının alınacağını seçer.

RW'nin anlamı şudur: işlem sonucu yazılacaksa 1, yazılmayacaksa 0. Belki önceki adımda A kanalındaki değer bir bellek adresi, B kanalındaki değer de oraya yazılacak veri olarak hazırlanmıştır; fonksiyon birimi yine de istenmeyen bir çıkış üretir ve RW = 0 bu çıkışın yazmaca yazılmasını engeller.

## 5. RTL mikroişlemlerinden kontrol kelimesine

Bu bölümde komutlar henüz bilinmiyormuş gibi davranılır; işlemler RTL ile verilir ve veri yolu elle kontrol ediliyormuş gibi kontrol bitleri bulunur. Hoca baştan bir uyarı yapar: komut kümesi fonksiyon tablosundaki 15 işlemle sınırlı kalmaz. Örneğin bir yazmacı sıfırlamanın bir yolu onu kendisiyle XOR'lamaktır; aynı XOR fonksiyonu hem "yazmacı sıfırla" komutuna hem "iki işlenenin XOR'u" komutuna karşılık gelebilir.

Her örnekte önce fonksiyon tablosuna bakılır, çünkü tablo sınırlıdır ve bir işlemin hangi kanalla yapılabildiği yazmacın A'ya mı B'ye mi konacağını belirler.

### 5.1 R1 ← R2 − R3

Tabloda doğrudan "çıkarma" satırı görünmez, ama $A + \bar{B} + 1 = A - B$ işlemi (FS = 0101) çıkarmadır; bir öğrenci de bu cevabı verir. Çıkarılan değer B kanalından gelmelidir; o hâlde R2 A kanalında, R3 B kanalındadır (ekrandan, 00:45:00).

- AA = 010 (R2), BA = 011 (R3).
- MB = 0: B girişine sabit değil yazmaç gitmeli.
- FS = 0101.
- MD = 0: fonksiyon biriminin çıkışı yazılacak.
- DA = 001 (R1), RW = 1.

### 5.2 R4 ← sl R6

Sola öteleme tabloda yalnız B kanalı için vardır. Bu yüzden R6 B kanalına konur (ekrandan, 00:50:00).

- AA = XXX: A kanalı kullanılmaz.
- BA = 110 (R6), DA = 100 (R4), RW = 1.
- MB = 0, FS = 1110, MD = 0.

**Soru:** A adresine de 4 ya da 6 verilirse ne olur?

**Cevap:** ALU o değerle bir sonuç üretir, ama FS'nin bitlerinden biri fonksiyon biriminin içinde ALU mu öteleyici mi seçileceğini belirler ve dışarı yalnız öteleyicinin çıkışı aktarılır. AA ile BA aynı olsa bile fark etmez, çünkü yazmaç dosyasının A ve B çıkışları birbirinden bağımsızdır.

### 5.3 R7 ← R7 + 1

Artırma (A + 1) yalnız A kanalında vardır; R7 A kanalına konur (FS = 0001).

- AA = 111, BA = XXX, DA = 111, RW = 1.
- MB = X: fonksiyon birimi B girişini dışarı aktarmayacak.
- FS = 0001, MD = 0.

A + B + 1 gibi başka bir satır da kullanılabilirdi, ama önce B'ye 0 atamak gerekir ve işlem iki çevrime çıkar. Tek çevrimde biten A + 1 tercih edilir.

### 5.4 R1 ← R0 + 2

Burada artırma değil, sabit bir değerle toplama vardır (ekrandan, 00:55:00). Öğrencilerden gelen öneriler, B'ye önce bir sabit atayıp A + B (+1) yapmak ya da iki kez artırmaktır; ikisi de iki çevrimdir. Hoca tek çevrimlik çözümü arar: işlem bir toplamadır (FS = 0010), bir işlenen R0, diğeri 2 sabitidir. Sohbetten gelen "maskeleme" cevabı doğru değildir.

Sabit 2, komutun kendisiyle gelir. 8086'da `ADD AL, 2` yazıldığında makine kodunda toplama opcode'u, yazmaç alanı ve 8 bitlik bir sabit alanı vardır; 2 bu alana yazılır. Komut çözülürken sabit alanındaki bitler sabit girişine (constant in) bağlanır. Sabit yalnız B kanalından gelebildiği için R0 A kanalına konur.

- AA = 000, BA = XXX (B çıkışındaki yazmaç kullanılmaz).
- DA = 001, RW = 1.
- MB = 1: sabit fonksiyon birimine gitmeli.
- FS = 0010, MD = 0.

### 5.5 M[R1] ← R3 (veri çıkışı)

Kitaptaki "Data out ← R3" satırı, R3'teki verinin R1'in gösterdiği bellek adresine yazılması olarak genişletilir. Fonksiyon birimi ve yazmaca geri yazma kullanılmaz; yalnız adres çıkışı, veri çıkışı ve MW gerekir (ekrandan, 01:00:00).

- AA = 001 (adres R1'den), BA = 011 (veri R3'ten).
- MB = 0: R3 yazmaç olarak veri çıkışına gitmeli.
- DA = XXX, RW = 0: yazmaca yazılmaz.
- FS = XXXX, MD = X.
- MW = 1.

> **Ders sonrası not:** Hoca bu satırda RW için önce "don't care" dedi, hemen ardından "yazmayacağız" diye 0'ı kastetti. Kitap tablosunda (Tablo 9-7) RW = 0'dır. RW = 1 olursa istenmeyen bir değer DA'nın gösterdiği yazmaca yazılabilir; bu yüzden 0 olmalıdır.

### 5.6 R4 ← M[R7] (veri girişi)

"R4 ← Data in" satırı, R7'deki adresin içeriğinin R4'e alınması olarak genişletilir; bu bir dolaylı adreslemedir (ekrandan, 01:05:00). Fonksiyon birimi atlanır (bypass).

- AA = 111: adres R7'den gelir.
- BA = XXX: belleğe yazılmayacağı için veri çıkışı önemsizdir (bir öğrenci de "don't care" cevabını verir).
- DA = 100, RW = 1.
- MB = X, FS = XXXX.
- MD = 1, MW = 0.

### 5.7 R5 ← 0

Fonksiyon tablosunda "sıfır ata" işlemi yoktur ve R5'in içindeki değer bilinmez. Tek çevrimlik çözüm XOR'dur. 8086'da `XOR AL, AL` sonucu AL sıfır olur, çünkü $0 \oplus 0 = 0$ ve $1 \oplus 1 = 0$; bir yazmacın her biti kendisiyle XOR'lanınca hepsi sıfırlanır (ekrandan, 01:10:00). XOR A ve B kanalları arasında yapıldığından R5 iki kanala birden verilir.

- AA = 101, BA = 101, DA = 101, RW = 1.
- MB = 0, FS = 1010, MD = 0.
- MW = 0: hoca, bu sırada adres ve veri çıkışlarına değer çıktığını, istenmeyen bir bellek yazması olmaması için MW'nin 0 olması gerektiğini hatırlatır.

### 5.8 Kitap tablosuyla karşılaştırma

Kitaptaki Tablo 9-6 ve 9-7 (ekrandan, 01:00:00) aynı yedi mikroişlemi verir:

| Mikroişlem | DA | AA | BA | MB | FS | MD | RW |
|---|---|---|---|---|---|---|---|
| R1 ← R2 − R3 | 001 | 010 | 011 | 0 | 0101 | 0 | 1 |
| R4 ← sl R6 | 100 | XXX | 110 | 0 | 1110 | 0 | 1 |
| R7 ← R7 + 1 | 111 | 111 | XXX | X | 0001 | 0 | 1 |
| R1 ← R0 + 2 | 001 | 000 | XXX | 1 | 0010 | 0 | 1 |
| Data out ← R3 | XXX | XXX | 011 | 0 | XXXX | X | 0 |
| R4 ← Data in | 100 | XXX | XXX | X | XXXX | 1 | 1 |
| R5 ← 0 | 101 | 000 | 000 | 0 | 1010 | 0 | 1 |

Kitapta R5 ← 0 için AA ve BA 000 (R0 ⊕ R0) seçilmiştir; hoca R5 ⊕ R5 kullanır. Bir yazmacın kendisiyle XOR'u her zaman 0 olduğu için iki seçim de doğrudur. Kitaptaki veri çıkışı ve veri girişi satırlarında AA "XXX"tir, çünkü orada bellek adresi ayrıca ele alınmaz; derste bu satırlar R1 ve R7 adresleriyle genişletildi.

## 6. Tek çevrimli bilgisayarın bellek birimleri ve komut formatları

### 6.1 Bellek birimleri

Sistemdeki bellek birimleri yazmaç dosyası, program sayacı (PC), komut belleği (instruction memory) ve veri belleğidir (ekrandan, 01:35:00):

- Komut belleği $2^{15} \times 16$, veri belleği $2^{15} \times 16$, yazmaç dosyası $8 \times 16$.
- Veri belleği RAM gibi kullanılır; adres A kanalından, yazılacak veri B kanalından gelir. Yalnız okuma yapılacaksa MW = 0 verilir ve adresin içeriği çıkışa gelir.
- PC komut belleğinin adres göstergesidir. Sistem resetlendiğinde reset vektörünün adresi PC'ye yüklenir. Güncel bilgisayarlarda bu adreste BIOS ROM'u bulunur; BIOS ana bellek ve diğer birimlerin yerinde olup olmadığını denetler, sonra açılışı işletim sistemine devreder.
- Bir program çalıştırılırken PC programın ilk adresini gösterir. Sıralı komutlarda PC her seferinde komut boyu kadar artar; örneğin her komut iki baytsa ikişer artar. Koşullu bir dallanmada koşula göre ya bir sonraki komuta (örneğin +2) ya da uzaktaki bir komuta (örneğin +100) gidilir. Bunu yönetmek için ek kontrol uçları gerekir.

Komut belleğinde derlenmiş programın ikili (binary) karşılıkları saklanır; örneğin bir 8086 assembly kodu makine koduna çevrilip ROM'a yazılır. Geçici veriler için veri belleği kullanılır.

### 6.2 Komut formatları

Komutlar 16 bittir ve üç formattan biriyle verilir (ekrandan, 01:40:00):

| Format | 15-9 | 8-6 | 5-3 | 2-0 |
|---|---|---|---|---|
| Yazmaç | Opcode | DR | SA | SB |
| Anlık (immediate) | Opcode | DR | SA | OP |
| Atlama ve dallanma | Opcode | AD (sol) | SA | AD (sağ) |

- Yazmaç formatı: MIPS'teki gibi üç yazmaçlı bir örnek `ADD R1, R2, R3`: R2 ve R3 kaynak, R1 hedeftir.
- Anlık format: `ADD R7, R6, 3`: R6 ile 3 sabiti toplanıp R7'ye yazılır. Sabit alanı 3 bit olduğu için bu tasarımda verilebilecek sabit 0 ile 7 arasındadır.
- Atlama ve dallanma formatı: `BZ R1, Label` (branch if zero) R1 sıfırsa etikete dallanır. Etiketin göreli adresi ikiye bölünerek 3 bit sol, 3 bit sağ alana yazılır; toplam 6 bitlik göreli adres verilir.

> **Ek bilgi (derste anlatılmadı):** 6 bitlik ikiye tümleyen bir sayı $-32$ ile $+31$ arasındadır; bu yüzden göreli dallanma PC'den en fazla 32 adres geriye ya da 31 adres ileriye gidebilir.

## 7. Kontrol birimi, dallanma ve dalsız programlama

### 7.1 Kontrol kısmı

Genişletilmiş mimaride (ekrandan, 00:05:00 ve 01:45:00) gri ile gösterilen veri yolu ve veri belleği görülmüştür; açık mavi kontrol kısmı yenidir. Kontrol kısmı, az önce elle hesaplanan kontrol işaretlerini otomatik üretir. Elle görülen DA, BA, AA, MB, FS, MD, RW, MW işaretlerine PL (program counter load), JB (jump/branch) ve BC (branch control) eklenir.

Yazılan program, assembly ya da yüksek seviyeli dilde olsun, derlenip makine koduna çevrilir ve komut belleğine yüklenir. Bu, BIOS ROM'u da olabilir, ikincil bellekten ana belleğe yüklenmiş bir program da. PC o anda yürütülecek komutun adresini tutar. Program hiç dallanma ve fonksiyon çağrısı içermeseydi tasarım kolay olurdu, çünkü PC her seferinde bir komut boyu artardı; ama pratikte bu neredeyse hiç karşılaşılmayan bir durumdur.

### 7.2 Dalsız programlama

Hoca dallanmasız programlama (branchless programming) yaklaşımını örnekler. İki sayıdan büyüğünü döndüren bir fonksiyon `if (a > b) return a; else return b;` biçiminde yazılırsa koşullu bir dallanma oluşur. Bunun yerine karşılaştırmanın sonucu (doğruysa 1, yanlışsa 0) çarpan olarak kullanılabilir:

```c
return (a > b) * a + (a <= b) * b;
```

<!-- BELİRSİZ: Kodun ekrandaki tam biçimi karelerde görülmedi; altyazıdan kuruldu. -->

Bu ifadede yalnız lojik ve aritmetik işlem vardır, koşullu dallanma yoktur. Hoca, aynı işlem çok sayıda tekrarlanınca iki yazım arasında zaman farkı oluştuğunu söyler. Yine de dallanma içermeyen bir programla karşılaşmak çok nadirdir; bu yüzden koşullu dallanmaları denetleyen ve PC'yi uygun biçimde değiştiren kontrol uçlarına ihtiyaç vardır.

### 7.3 Dallanma kontrolü

Koşullu ve koşulsuz dallanmalar PL, JB ve BC ile yönetilir. Dallanma kontrol (branch control) bloğu V, C, N, Z bayraklarını da girdi olarak alır. Koşul sağlanmazsa PC bir sonraki komutu gösterecek şekilde artar; sağlanırsa göreli bir miktar kadar değişir. Göreli adres komuttaki iki 3 bitlik alandan alınır, IR(8:6) ‖ IR(2:0) ile 6 bit yapılır, PC boyutuna genişletilip (extend) PC'ye eklenir. Bu genişletme işaret genişletmedir (sign extend), çünkü programın gerisindeki ya da ilerisindeki bir adrese gidilebilmelidir.

Anlık komutlarda ise komutun en düşük anlamlı 3 biti, IR(2:0), sıfırla doldurulup (zero fill) sabit girişine verilir; bu yüzden sabit 0-7 arasındadır. Atlama (jump) adresi ise doğrudan bir yazmaçtan, A kanalından gelir.

Bayraklar fonksiyon biriminde, aritmetik işlemlere bağlı olarak üretilir. Büyüklük-küçüklük karşılaştırmaları için taşma (overflow) ve elde (carry), sonucun sıfır ya da negatif olup olmadığı için Z ve N bayrakları gerekir. Lojik işlemlerde aritmetik bir anlam aranmadığından bayraklar temelde aritmetik işlemlerde anlamlıdır; aritmetik öteleme tanımlanmışsa onlar için de üretilebilir.

## 8. Tek çevrim, çok çevrim ve boru hattına giriş

### 8.1 Tek çevrimli ve çok çevrimli yapı

Bu tasarım tek çevrimli donanımlı bilgisayardır: her komut bir saat çevriminde biter. Bir komut sırasında PC okunur ve güncellenir, komut belleğinden komut gelir, yazmaçlar okunur, MUX B seçim yapar, fonksiyon birimi işlem yapar ya da veri belleğine erişilir, MUX D seçim yapar ve sonuç yazmaca yazılır. Bu adımlar daha önceki derslerdeki komut getirme, çözme, işlenen getirme, yürütme ve geri yazma aşamalarının daha ayrıntılı hâlidir.

Tek çevrimli yapıda bir komutun verisi blokları sırayla dolaşır ve bir blok çalışırken diğerleri boşta bekler. Çok çevrimli (multi-cycle) yapıda her işlem alt çevrimlere bölünür ve farklı bloklar farklı zamanlarda aktif edilir; bunun için blokların arasına yazmaçlar konur. Hoca çok çevrimli mimarinin ders kapsamında olmadığını belirtir.

### 8.2 Blok gecikmeleri ve seri akış

Slayttaki blok gecikmeleri (ekrandan, 01:55:00):

| Blok | Gecikme |
|---|---|
| PC | 0,2 ns |
| Komut belleği | 4 ns |
| Yazmaç dosyası (okuma) | 0,6 ns |
| MUX B | 0,2 ns |
| Fonksiyon birimi ya da veri belleği | 4 ns |
| MUX D | 0,2 ns |
| Yazmaç dosyası (yazma) | 0,6 ns |

Seri akışta bir komut $0{,}2 + 4 + 0{,}6 + 0{,}2 + 4 + 0{,}2 + 0{,}6 = 9{,}8$ ns sürer. Bir komut blokları terk etmeden yenisi başlayamaz; 1000 komut $1000 \times 9{,}8 = 9800$ ns sürer.

### 8.3 Boru hattıyla aynı hesap

Boru hattında bütün bloklar aynı senkron saatle çalışmalıdır; bu yüzden saat periyodu en yavaş blok olan 4 ns'ye göre seçilir ("blok senkron süresi 4 ns"). Ama bloklar artık boşta beklemez: ilk komut ikinci bloğa geçtiğinde ikinci komut birinci bloğa girer. Hoca bunu ekrana çizdiği bir zaman tablosuyla gösterir (ekrandan, 02:00:00):

- $t = 1$: 1. komut 1. blokta.
- $t = 2$: 1. komut 2. blokta, 2. komut 1. blokta.
- $t = 3$: 1. komut 3. blokta, 2. komut 2. blokta, 3. komut 1. blokta.
- $t = 7$: 1. komut 7. blokta, 2. komut 6. blokta, ..., 7. komut 1. blokta.

İlk komut 7. çevrimin sonunda biter; bundan sonra her çevrimde bir komut tamamlanır. 1000 komut için çevrim sayısı $1000 + 7 - 1 = 1006$, toplam süre $1006 \times 4 = 4024$ ns olur. Seri akıştaki 9800 ns ile karşılaştırınca süre yarının altına iner (python ile hızlanma yaklaşık 2,44 kat).

> **Ders sonrası not:** Hoca seri akışın toplamını bir yerde "9.000 nanosaniye" dedi; doğrusu, kendi hesabındaki gibi 9800 ns'dir.

Bu, aradaki yazmaçların sayesinde mümkündür: her bloğun çıkışı bir yazmaçta tutulur, böylece bloğun kombinasyonel devresi sonraki komut için değişse de önceki sonuç bozulmadan sonraki bloğa aktarılır. Boru hattı, işlem hacmini (throughput) artırmanın önemli yollarından biridir.

### 8.4 Boru hattını bozan durumlar

Bu hesapta komutların birbirinden bağımsız olduğu ve dallanma olmadığı varsayıldı. Bir öğrenci, birbirine bağlı komutlarda blokların beklemesi gerektiğini sorar; hoca bunun doğru olduğunu ve tehlikelerin (hazard) sonra konuşulacağını söyler.

- Koşullu ve koşulsuz dallanmalar: PC'ye yüklenecek ikinci adres birinci komuttan hemen sonraki adres olmayabilir. Sıradaki komut belli olana kadar bloklar boşta beklemelidir (stall).
- Veri bağımlılığı: bir komut A değerini güncelliyor, sonraki komut A'yı kullanıyorsa, güncel değer yazılmadan kullanılamaz. Bu veri tehlikesidir (data hazard) ve boru hattının beklemesine yol açar.

## 9. Komut kümesi

### 9.1 Komut çözücüye giden yol

Komutlar 16 bittir; komut belleğinin kelime boyu 16 bit, göz sayısı $2^{15}$'tir. Demek ki adres ucu sayısı 15'tir ve bu adresi sağlayan PC de 15 bit kabul edilebilir. Komut belleğinden çıkan 16 bitlik komut, komut çözücüye (instruction decoder) girer ve 20 bitlik kontrol kelimesi üretilir: DA 3, AA 3, BA 3, MB 1, FS 4, MD 1, RW 1, MW 1, PL 1, JB 1, BC 1 bit. Komut çözücü, gelen komutu kontrol kelimesine çeviren basit bir lojik devredir.

Fonksiyon tablosu, kontrol kelimesi ve komutlar farklı şeylerdir. Aynı FS işlemini kullanan farklı komutlar olabilir; örneğin yazmaç sıfırlama ve iki yazmacın XOR'u arka planda aynı XOR işlemini kullanabilir. Komut kümesi daha geniş bir uzayı kapsar.

### 9.2 Komut tablosu

Komut kümesi (Tablo 9-8, ekrandan, 02:15:00):

| Komut | Opcode | Anımsatıcı | Format | Açıklama | Bayrak |
|---|---|---|---|---|---|
| Move A | 0000000 | MOVA | RD, RA | R[DR] ← R[SA] | N, Z |
| Increment | 0000001 | INC | RD, RA | R[DR] ← R[SA] + 1 | N, Z |
| Add | 0000010 | ADD | RD, RA, RB | R[DR] ← R[SA] + R[SB] | N, Z |
| Subtract | 0000101 | SUB | RD, RA, RB | R[DR] ← R[SA] − R[SB] | N, Z |
| Decrement | 0000110 | DEC | RD, RA | R[DR] ← R[SA] − 1 | N, Z |
| AND | 0001000 | AND | RD, RA, RB | R[DR] ← R[SA] ∧ R[SB] | N, Z |
| OR | 0001001 | OR | RD, RA, RB | R[DR] ← R[SA] ∨ R[SB] | N, Z |
| Exclusive OR | 0001010 | XOR | RD, RA, RB | R[DR] ← R[SA] ⊕ R[SB] | N, Z |
| NOT | 0001011 | NOT | RD, RA | R[DR] ← NOT R[SA] | N, Z |
| Move B | 0001100 | MOVB | RD, RB | R[DR] ← R[SB] | |
| Shift Right | 0001101 | SHR | RD, RB | R[DR] ← sr R[SB] | |
| Shift Left | 0001110 | SHL | RD, RB | R[DR] ← sl R[SB] | |
| Load Immediate | 1001100 | LDI | RD, OP | R[DR] ← zf OP | |
| Add Immediate | 1000010 | ADI | RD, RA, OP | R[DR] ← R[SA] + zf OP | N, Z |
| Load | 0010000 | LD | RD, RA | R[DR] ← M[R[SA]] | |
| Store | 0100000 | ST | RA, RB | M[R[SA]] ← R[SB] | |
| Branch on Zero | 1100000 | BRZ | RA, AD | R[SA] = 0 ise PC ← PC + se AD, değilse PC ← PC + 1 | N, Z |
| Branch on Negative | 1100001 | BRN | RA, AD | R[SA] < 0 ise PC ← PC + se AD, değilse PC ← PC + 1 | N, Z |
| Jump | 1110000 | JMP | RA | PC ← R[SA] | |

Tablonun dipnotuna göre dallanma ve atlama dışındaki bütün komutlarda bir sonraki komut için PC ← PC + 1 de yürütülür; her komut bir kelime yer kapladığı için PC birer artar.

### 9.3 Komutların anlatımı

- MOVA: SA ile verilen yazmacı DR'ye atar; fonksiyon birimindeki karşılığı A aktarmadır. MOVB aynı işi B kanalıyla yapar; aralarındaki fark, MOVA'da SA alanına, MOVB'de SB alanına anlamlı bir adres yazılmasıdır.
- INC ve DEC: iki işlenen (RD ve RA) alır, RB "don't care"dir. RA'daki değer bir artırılır ya da azaltılır ve DR'ye yazılır.
- ADD, SUB, AND, OR, XOR: üç yazmaç alanını da kullanır. SUB'da SA'dan SB çıkarılır.
- Komuttaki SA, SB ve DR alanları kontrol kelimesindeki AA, BA ve DA'ya birebir eşlenir; slayttaki kalın 3 bitlik yollar bunu gösterir.
- NOT: A kanalında desteklendiği için RA kullanılır, RB kullanılmaz.
- SHR ve SHL: öteleme yalnız B kanalında olduğu ve SB alanı BA'ya eşlendiği için RB kullanılır.
- LDI ve ADI: anlık formatı kullanır. Sabit, yazmaç genişliğine başı sıfırla doldurularak (zero fill) tamamlanır. LDI sabiti doğrudan yazmaca yükler; ADI SA'daki değerle sabiti toplayıp DR'ye yazar.
- LD ve ST: veri belleğini kullanır. LD bellekten okur: adres yalnız A kanalından çıkabildiği için SA kullanılır, okunan değer DR'ye yazılır. ST belleğe yazar: adres SA'dan (A kanalı), veri SB'den (B kanalı) gelir ve MW = 1 yapılır; iki işlenen kullanılır.
- JMP: tek parametre alır, SA'daki yazmaç değerini PC'ye yükler; yani bir yazmaçta saklı mutlak adrese gidilir.
- BRZ ve BRN: bir yazmaç ve bir göreli adres alır. Yazmaç koşulu oluşturmak için kullanılır: BRZ yazmaç sıfırsa, BRN yazmacın işaret biti 1 ise dallanır. Koşul sağlanırsa 6 bitlik işaretli adres PC boyutuna (15 bit) işaret genişletilir: 6. bit 1 ise bütün üst bitler 1 yapılır, sayının değeri değişmez. Böylece PC'den geriye ya da ileriye gidilebilir. Koşul sağlanmazsa bir sonraki komuta geçilir.

Hoca buraya kadarki akışı şöyle toparlar: önce yazmaç dosyası ve fonksiyon birimiyle (ALU, öteleyici) bir veri yolu tasarlandı, veri belleği eklendi, kontrol işaretleri RTL düzeyinde elle verilerek sistem incelendi. Sonra komut belleği ve bir komut kümesi tanımlandı; komutların kontrol kelimesi karşılıkları otomatik üretilecek. Böylece komut belleğine yüklenen bir program, gerektiğinde koşullu dallanmalarla, sırayla yürütülebilir.

## 10. Komutların bellekte ikili gösterimi

Her komut 16 bittir: 7 bit opcode ve her biri 3 bit olan üç alan. Yazmaç işleminde bazı alanlar "don't care" olsa da yer ayrılır. Hoca Tablo 9-9'daki örnekleri çözer (ekrandan, 02:25:00); ikili karşılıklar python ile doğrulandı.

- R1 ← R2 − R3 (SUB, opcode 5): SA = R2 = 010, SB = R3 = 011, DR = R1 = 001. Komut: `0000101 001 010 011`.
- M[R4] ← R5 (ST, opcode 32): adres A kanalından çıkacağı için R4 SA'da, veri R5 SB'de olmalıdır. DR anlamsızdır ama sıfırla doldurulur. Komut: `0100000 000 100 101`.
- R2 ← R7 + 3 (ADI, opcode 1000010 = 66): SA = 111, OP = 011, DR = 010. Komut: `1000010 010 111 011`.
- R6 = 0 ise PC ← PC − 20 (BRZ, opcode 1100000 = 64 + 32 = 96): SA = 110. Göreli adres $-20$ 6 bitle yazılır (ekrandan, 02:40:00):
  - $20 = (010\,100)_2$.
  - İkiye tümleyen: sağdan ilk 1'e kadar (100) olduğu gibi bırakılır, kalan bitler tersine çevrilir: $-20 = (101\,100)_2$.
  - Üst üçlü 101 ilk alana (DR yerine), alt üçlü 100 son alana (SB yerine) yazılır. Komut: `1100000 101 110 100`.

Tablo 9-9'da ayrıca 70 adresinde bir veri bulunur: `0000000011000000` (192); 35 adresindeki ST komutundan sonra bu değer 80 olur. Hoca bu satırı atlar.

Hoca burada soyutlama seviyelerini yeniden ayırır: RTL ile verilen bir işleme karşılık önce kontrol kelimeleri elle bulundu, şimdi ise komutların ikili karşılıkları bulundu. Komut, kontrol kelimesi ve fonksiyon tablosu farklı seviyelerdir.

## 11. Komut çözücü ve kontrol bitleri

### 11.1 Opcode üst bitlerine göre gruplar

Komut kümesinde opcode'un en yüksek anlamlı üç biti komut türünü belirler:

- 000: fonksiyon birimiyle yazmaç işlemleri (SHL'ye kadar olanlar).
- 001: bellek okuma (LD), 010: bellek yazma (ST).
- 100: yazmaç ve sabitle işlemler (LDI, ADI).
- 110: koşullu dallanma. Bu grupta 9. bit 0 ise sıfıra göre (BRZ), 1 ise negatife göre (BRN) dallanılır.
- 111: koşulsuz atlama (JMP).

DA, AA ve BA zaten komuttaki son üç alanla eşleştiğinden, komut çözücünün kalan kontrol bitlerini üretmesi için 15, 14, 13 ve 9 numaralı bitlere bakması yeter (ekrandan, 02:30:00).

### 11.2 Doğruluk tablosu

| Komut türü | 15 | 14 | 13 | 9 | MB | MD | RW | MW | PL | JB | BC |
|---|---|---|---|---|---|---|---|---|---|---|---|
| Yazmaçlarla fonksiyon birimi işlemi | 0 | 0 | 0 | X | 0 | 0 | 1 | 0 | 0 | X | X |
| Bellek okuma | 0 | 0 | 1 | X | 0 | 1 | 1 | 0 | 0 | X | X |
| Bellek yazma | 0 | 1 | 0 | X | 0 | X | 0 | 1 | 0 | X | X |
| Yazmaç ve sabitle fonksiyon birimi işlemi | 1 | 0 | 0 | X | 1 | 0 | 1 | 0 | 0 | X | X |
| Sıfırsa koşullu dallanma (Z) | 1 | 1 | 0 | 0 | X | X | 0 | 0 | 1 | 0 | 0 |
| Negatifse koşullu dallanma (N) | 1 | 1 | 0 | 1 | X | X | 0 | 0 | 1 | 0 | 1 |
| Koşulsuz atlama | 1 | 1 | 1 | X | X | X | 0 | 0 | 1 | 1 | X |

Satırların gerekçesi:

- Yazmaç işlemleri: sabit kullanılmadığı için MB = 0; fonksiyon biriminin sonucu yazmaca gideceği için MD = 0, RW = 1; belleğe yazılmadığı için MW = 0. PC yalnız bir artar, PL = 0; bu durumda JB ve BC anlamsızdır.
- Bellek okuma: fonksiyon birimi kullanılmaz; adres A kanalından çıkar, okunan değer MUX D üzerinden (MD = 1) yazmaca yazılır (RW = 1). MW = 0, PL = 0.
- Bellek yazma: veri yazmaçtan geldiği için MB = 0. MUX D kullanılmaz (X). Yazmaca yazılmaz, RW = 0; hoca, DA ne olursa olsun devrenin oraya bir değer çıkaracağını, yazmayı ancak RW = 0'ın engelleyeceğini vurgular. MW = 1, PL = 0.
- Sabitle işlemler: sabit B girişine gideceği için MB = 1; sonuç fonksiyon biriminden yazmaca gider, MD = 0, RW = 1. MW = 0, PL = 0.
- Koşulsuz atlama: MUX B ve MUX D kullanılmaz; yazmaca da belleğe de yazılmaz. PC'ye yeni değer yüklendiği için PL = 1; işlem atlama olduğu için JB = 1 ve BC'ye bakmaya gerek yoktur. Atlamada PC'ye yazmaç değeri doğrudan yüklenir; dallanmada ise göreli adres PC'ye eklenir.
- Koşullu dallanma: PL = 1, dallanma olduğu için JB = 0. Sıfıra göre dallanmada BC = 0, negatife göre BC = 1.

### 11.3 Altı komutun kontrol bitleri

Tablo 9-11'de altı komutun çözücü devresinin ürettiği gerçek bitler verilir (ekrandan, 02:45:00):

| Opcode | Komut | Format | İşlev | MB | MD | RW | MW | PL | JB | BC |
|---|---|---|---|---|---|---|---|---|---|---|
| 1000010 | ADI | Anlık | R[DR] ← R[SA] + zf I(2:0) | 1 | 0 | 1 | 0 | 0 | 0 | 0 |
| 0010000 | LD | Yazmaç | R[DR] ← M[R[SA]] | 0 | 1 | 1 | 0 | 0 | 1 | 0 |
| 0100000 | ST | Yazmaç | M[R[SA]] ← R[SB] | 0 | 1 | 0 | 1 | 0 | 0 | 0 |
| 0001110 | SL | Yazmaç | R[DR] ← sl R[SB] | 0 | 0 | 1 | 0 | 0 | 1 | 0 |
| 0001011 | NOT | Yazmaç | R[DR] ← NOT R[SA] | 0 | 0 | 1 | 0 | 0 | 0 | 1 |
| 1100000 | BRZ | Atlama/Dallanma | R[SA] = 0 ise PC ← PC + se AD, değilse PC ← PC + 1 | 1 | 0 | 0 | 0 | 1 | 0 | 0 |

Hoca her satırda anlamca "don't care" olan bitleri ayırır:

- ADI: MB = 1 (sabit), MD = 0, RW = 1, MW = 0, PL = 0. JB ve BC anlamca önemsizdir; devre 0 üretmiştir.
- LD: bellekten okunduğu için B kanalının verisi kullanılmaz, MB anlamca X'tir (devre 0 üretmiş). MD = 1, RW = 1, MW = 0, PL = 0; JB ve BC'nin 1 ve 0 değerleri devreden gelir.
- ST: MB = 0 (veri yazmaçtan); MD anlamca X'tir (devre 1 üretmiş). RW = 0, MW = 1, PL = 0.
- SL: B kanalı yazmaçtan gelmeli, MB = 0; MD = 0, RW = 1, MW = 0, PL = 0.
- NOT: lojik işlem A kanalında olduğu için MB anlamca X'tir; MD = 0, RW = 1, MW = 0, PL = 0.
- BRZ: MB ve MD anlamca X'tir; RW = 0, MW = 0 olmalıdır. PL = 1, JB = 0 (dallanma), BC = 0 (sıfıra göre).

> **Hocanın vurgusu:** Tablodaki bazı "don't care" bitler 0 ya da 1 değer almıştır, çünkü çözücü devre indirgenirken bu bitlere değer atanmıştır. Devre gerçekleştirildiğinde "don't care" çıkışlarda da bir değer oluşur.

Ders bu noktada tek çevrimli donanımlı bilgisayarın veri yolu, veri belleği, kontrol birimi, dallanma kontrolü, komut çözücü ve kontrol kelimeleriyle tamamlandığını söyler. Komutların donanımla sıkı bir ilişkisi vardır: donanım komutları kısıtlar ve tanımlar, komutlar da donanımı.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00): D veri girişine (a) komuttaki sabiti, (b) bellekteki bir değeri, (c) R1 yazmacını aktarmak için MB ve MD ne olmalıdır?

> **Çözüm:** (a) Sabit yalnız B kanalından gelebilir: MB = 1, FS = B aktarma (1100), MD = 0. (b) MB = X, MD = 1. (c) R1 A kanalından getirilirse AA = 001, MB = X, FS = A aktarma, MD = 0; B kanalından getirilirse BA = 001, MB = 0, FS = 1100, MD = 0.

**Soru 2** (ekrandan, 00:45:00 - 01:10:00): Aşağıdaki mikroişlemler için veri yolunun kontrol kelimesini (DA, AA, BA, MB, FS, MD, RW, MW) bulun: R1 ← R2 − R3; R4 ← sl R6; R7 ← R7 + 1; R1 ← R0 + 2; M[R1] ← R3; R4 ← M[R7]; R5 ← 0.

> **Çözüm:**
>
> | Mikroişlem | DA | AA | BA | MB | FS | MD | RW | MW |
> |---|---|---|---|---|---|---|---|---|
> | R1 ← R2 − R3 | 001 | 010 | 011 | 0 | 0101 | 0 | 1 | 0 |
> | R4 ← sl R6 | 100 | XXX | 110 | 0 | 1110 | 0 | 1 | 0 |
> | R7 ← R7 + 1 | 111 | 111 | XXX | X | 0001 | 0 | 1 | 0 |
> | R1 ← R0 + 2 | 001 | 000 | XXX | 1 | 0010 | 0 | 1 | 0 |
> | M[R1] ← R3 | XXX | 001 | 011 | 0 | XXXX | X | 0 | 1 |
> | R4 ← M[R7] | 100 | 111 | XXX | X | XXXX | 1 | 1 | 0 |
> | R5 ← 0 | 101 | 101 | 101 | 0 | 1010 | 0 | 1 | 0 |
>
> MW sütunu derste yalnız bellek örneklerinde ve R5 ← 0'da açıkça konuşuldu; diğer satırlarda belleğe yazılmadığı için 0'dır.

**Soru 3** (derste sözlü, 00:53:09): R1 ← R0 + 2 işlemi tek çevrimde nasıl yapılır?

> **Çözüm:** İşlem toplamadır (FS = 0010). 2 sabiti komutun içine gömülü gelir (8086'daki `ADD AL, 2` gibi), sabit girişinden MUX B'ye verilir (MB = 1); R0 A kanalından gelir. B'ye önce sabit yüklemek ya da iki kez artırmak iki çevrim sürer.

**Soru 4** (derste sözlü, 01:07:41): Fonksiyon biriminde "sıfır ata" işlemi yokken R5 tek çevrimde nasıl sıfırlanır?

> **Çözüm:** R5 kendisiyle XOR'lanır (FS = 1010): $0 \oplus 0 = 0$, $1 \oplus 1 = 0$; 8086'daki `XOR AL, AL` gibi.

**Soru 5** (ekrandan, 01:55:00 - 02:00:00): Blok gecikmeleri 0,2, 4, 0,6, 0,2, 4, 0,2, 0,6 ns olan tek çevrimli bilgisayarda 1000 bağımsız komutun seri akışta ve 7 aşamalı boru hattında yürütülme süresi nedir?

> **Çözüm:** Seri akış: $9{,}8 \times 1000 = 9800$ ns. Boru hattı: periyot en yavaş blok, 4 ns; çevrim sayısı $1000 + 7 - 1 = 1006$; süre $1006 \times 4 = 4024$ ns (python ile doğrulandı, hızlanma yaklaşık 2,44).

**Soru 6** (ekrandan, 02:25:00): Şu işlemlerin 16 bitlik komut kodlarını yazın: R1 ← R2 − R3; M[R4] ← R5; R2 ← R7 + 3; R6 = 0 ise PC ← PC − 20.

> **Çözüm:** `0000101 001 010 011` (SUB); `0100000 000 100 101` (ST); `1000010 010 111 011` (ADI); $-20 = (101100)_2$ olduğundan `1100000 101 110 100` (BRZ). Python ile doğrulandı.

## Dersin Toparlaması

Ders, geçen haftaki veri yolunu kontrol işaretleri üzerinden yeniden okuyarak başladı. Yazmaç dosyası, MUX B, fonksiyon birimi, MUX D ve veri belleğinin her biri bir kontrol alanına karşılık gelir; RTL ile verilen bir işlemin kontrol kelimesini bulmak için önce fonksiyon tablosunda işlemin hangi kanalla yapılabildiğine bakmak gerekir. Sabitin yalnız B'den gelmesi, ötelemenin yalnız B'de, artırmanın yalnız A'da olması ve bellek adresinin A'dan, verinin B'den gelmesi bu seçimleri belirler. Yazmaç sıfırlama gibi tabloda olmayan işlemler XOR gibi mevcut fonksiyonlarla kurulur.

İkinci yarıda veri yoluna komut belleği, PC ve kontrol birimi eklendi. 16 bitlik komutlar üç formattan biriyle kodlanır; komut çözücü opcode'un 15, 14, 13 ve 9 numaralı bitlerine bakarak MB, MD, RW, MW, PL, JB, BC'yi üretir, DA/AA/BA ise komut alanlarından doğrudan gelir. Dallanmalar 6 bitlik işaretli göreli adresle, atlama ise yazmaçtaki mutlak adresle yapılır. Arada boru hattı mantığı görüldü: aşamalar arasına yazmaç konup saat en yavaş aşamaya göre seçildiğinde, bağımsız komutlarda işlem hacmi belirgin artar; dallanmalar ve veri bağımlılıkları ise boru hattını bekletir. Çok çevrimli mimari kapsam dışında bırakıldı; sonraki konu giriş/çıkış birimleridir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
