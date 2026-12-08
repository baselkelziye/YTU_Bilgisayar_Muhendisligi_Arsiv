# Ders 2 Genişletilmiş Notu: Yığın, Bayraklar, Komut Çevrimi, Veri Aktarım ve Temel Aritmetik Komutlar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Segmentler ve yazmaç ikilileri
- 2. Yığın segmenti, PUSH ve POP
- 3. Veri segmenti ve indeks yazmaçları
- 4. Bayraklar (PSW)
- 5. Belleğe erişim: gerçek kip ve korumalı kip
- 6. İşlemcinin komutları adım adım çalıştırması
- 7. Mnemonic yazımı
- 8. Instruction set okuma: MOV RW,DADDR
- 9. MOV komutunun bellek ve etiket biçimleri
- 10. Anlık veri ve yazmaçtan yazmaca MOV
- 11. LDS, LEA ve LES
- 12. XCHG komutu
- 13. ADD komutu
- 14. ADC komutu ve taşan toplamanın kurtarılması
- 15. SUB ve SBB komutları
- 16. INC ve DEC komutları
- 17. NEG komutu ve sayı yazım biçimleri
- 18. CMP komutu
- Örnek Sorular

## 1. Segmentler ve yazmaç ikilileri

Dersin ilk saati, önceki haftanın slaytının kalan kısmıyla geçti. Önceki derste fiziksel adres hesabına gelinmişti; bu derste segmentlerin göreli konumlarla (offset) nasıl eşlendiği anlatıldı.

8086'da bellek segmentli olarak yönetilir (segmented memory management). Bellek segmentlere ayrılır ve bir segment en fazla 64K boyutunda olabilir. Bir programı oluşturan üç temel segment vardır: kod segmenti (code segment), veri segmenti (data segment) ve yığın segmenti (stack segment). Her segment türünün kendisiyle birlikte kullanılan yazmaçları vardır; hoca bunlara "ikili" dedi.

Kod segmenti için örnek: 1 MB'lık belleğin içinde bir yerde kod segmenti bulunur. Segmentin numarası 4 haneli onaltılık bir sayıdır, örneğin `0A12BH` (ekrandan, 00:15:00). Kodda o an nerede olunduğunu gösteren yazmaç instruction pointer'dır (IP). `CS` ile `IP` birlikte kullanılınca RAM'de tam olarak nerede olunduğu bulunur. Fiziksel adres önceki derste anlatıldığı gibi hesaplanır:

$$\text{Fiziksel adres} = CS \times 16 + IP$$

Onaltılık sayı yazımıyla ilgili bir hatırlatma yapıldı: onaltılık bir sayı rakamla değil harfle başlıyorsa başına 0 konur. Başa 0 koymak sayının değerini değiştirmez. Konmazsa `A12BH` bir sayı değil, bu adda bir değişken gibi görülür. Değişken adları rakamla başlayamadığı için baştaki 0, sayıyı değişkenden ayırır.

Yazılacak programlar iki tiptir: EXE tipi ve COM tipi. COM tipinde bütün segmentler bir aradadır; EXE tipinde ayrı ayrıdır. Bu derste segmentlerin ayrı olduğu EXE tipi düşünüldü. Kod segmentinin dışında bellekte bir yerde de yığın segmenti bulunur.

## 2. Yığın segmenti, PUSH ve POP

Yığın segmentiyle birlikte iki yazmaç kullanılır: stack pointer (SP) ve base pointer (BP). SP, yığın segmentinin o anki offset'ini gösterir. Yığın son giren ilk çıkar (Last In First Out, LIFO) mantığıyla çalışır. Slaytta "LIPO" diye yazılmış olan ifade LIFO'dur.

Yığın word (2 byte) olarak düzenlenmiştir; 8086 16 bitlik bir mimaridir ve bütün yazmaçlar 16 bittir. Yığına `PUSH` ile değer atılır, `POP` ile değer alınır.

### 2.1 Yığın örneği

Hoca yığının boyutunu başlangıçta `28h` olarak belirledi (ekrandan, 00:20:00). Bu onluk 28 değildir:

$$28h = 2 \times 16 + 8 = 40 \text{ byte}$$

Her değer 2 byte olduğu için yığına en çok $40 / 2 = 20$ değer atılabilir. Hoca "28h boyutundaki bir yığına en fazla kaç değer atılabilir?" sorusunun cevabının böyle hesaplanacağını söyledi.

Sonra sırasıyla şu değerler atıldı: AX yazmacı, word tipinde tanımlı bir değişken, `0ABCDh` sayısı, BX yazmacı ve CX yazmacı. Bu örnek yığına yazmaç, değişken ya da sayı gibi farklı türde şeylerin atılabileceğini göstermek için seçildi. SP'nin değişimi:

| Atılan | SP |
|---|---|
| (başlangıç) | `28h` |
| AX | `26h` |
| word değişken | `24h` |
| `0ABCDh` | `22h` |
| BX | `20h` |
| CX | `1Eh` |

SP her seferinde 2 azalır, çünkü yığın word tipinde düzenlenmiştir. Son adımda onaltılık olarak $20h - 2$ yapılır: $20h = 32$, $32 - 2 = 30 = 1 \times 16 + 14$, yani `1Eh`.

Yığında şimdi 5 değer vardır. `POP` ile çekilirken en üstteki, yani en son atılan CX alınır; sonra BX, sonra diğerleri. Hoca bunu kitaplarla dolu bir kutuya benzetti: en alttaki AX kitabını almak için üstündeki bütün kitapları çıkarmak gerekir. Son giren ilk çıkar (LIFO), ya da ilk giren son çıkar (FILO).

Hoca C'de yığın yapısını kendi kodlamış olabileceklerini, ama burada yığının programın hazır bir segmenti olduğunu söyledi. İçine veri atıp almak için PUSH ve POP'un yanında başka komutlar da görülecek. SP word tipinde bir pointer olduğundan hep adres tutar ve değeri ikişer ikişer değişir. BP'nin nasıl kullanıldığı ileride anlatılacak.

## 3. Veri segmenti ve indeks yazmaçları

Üçüncü segment veri segmentidir. Programın segmentleri kod, yığın ve veri segmentidir; ekstra segment de veri segmentiyle aynı amaçla kullanılır. Veri segmenti en fazla 64K'dır; değişkenler sığmazsa ekstra segment (ES) kullanılır.

Kod segmenti için IP, yığın segmenti için SP ve BP kullanılıyordu. Veri segmenti için üç yazmaç vardır: source index (SI), destination index (DI) ve base register (BX). Yüksek seviyeli dillerde dizi bir değişkendir ve veri segmentinde tutulur. Dizinin elemanlarına indisle erişmenin karşılığı bu yazmaçlardır.

> **Hocanın vurgusu:** Köşeli parantez içinde veri segmentini adreslemek için kullanılabilecek yazmaçlar yalnız SI, DI ve BX'tir. CX, AX gibi yazmaçlar bu amaçla kullanılamaz. Hoca bu hatanın çok yapıldığını, yapılmaması gerektiğini söyledi.

> **Ders sonrası not:** 8086'da BP de köşeli parantez içinde taban yazmacı olarak kullanılabilir (`[BP]`, `[BP+SI]` gibi). BP ile yapılan adreslemede varsayılan segment SS'tir. Veri segmenti için yazmaç listesi hocanın söylediği gibidir.

Slaytta kesim ve göreli konum ikilileri bir tabloyla verildi: komut adresleme (CS ile IP), yığın adresleme (SS ile SP/BP) ve veri adresleme (DS ile SI, DI, BX).

## 4. Bayraklar (PSW)

Program status word (PSW) bayrakların tutulduğu yerdir. Word olduğu için 16 bit, yani 2 byte'tır (ekrandan, 00:30:00). Bitler 0'dan 15'e numaralanır. 8086'da 16 bayrak yoktur, 9 bayrak vardır. 9 bayrak 1 byte'a sığmadığı için bir büyük boyut olan 2 byte'lık bir alan kullanılır.

Slayttaki yerleşim:

| Bit | 15–12 | 11 | 10 | 9 | 8 | 7 | 6 | 5 | 4 | 3 | 2 | 1 | 0 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Bayrak | — | OF | DF | IF | TF | SF | ZF | — | AF | — | PF | — | CF |

Hoca bayrakların PSW'nin tam olarak hangi bitinde olduğunu ezberlemeye gerek olmadığını, kendisinin de gerektiğinde açıp baktığını söyledi.

Bayrakların büyük çoğunluğuna programcı doğrudan erişmez ve değerini kendisi değiştirmez. Bunlar komutlar çalışırken kendiliğinden etkilenen değerlerdir. Set 1, clear (reset) 0 demektir.

### 4.1 Carry Flag (CF)

Elde ve ödünç durumlarında set olur. Bir byte'ın alabileceği en büyük onluk değer 255'tir. İki tane 200 toplanırsa sonuç bir byte'a sığmaz; bunu CF söyler. Çıkarmada da örneğin 100'den 120 çıkarılırsa ödünç (borrow) oluşur ve yine CF ile anlaşılır.

### 4.2 Parity Flag (PF)

Slaytta "Even parity → Set, Odd parity → Clear (Even: Çift)" yazar. Hoca bu bayrağı işlem sonucunun tek mi çift mi olduğunu gösteren bayrak olarak anlattı ve "bir sayının çift olup olmadığı PF'ye bakılarak anlaşılır" dedi.

> **Ders sonrası not:** Hoca PF'yi sonucun tek ya da çift sayı olmasıyla açıkladı. Doğrusu: PF, sonucun düşük byte'ındaki 1 bitlerinin sayısına bakar; bu sayı çift ise PF = 1, tek ise PF = 0 olur. Bir sayının çift olup olmadığı en düşük anlamlı bitinin 0 olmasından anlaşılır. Örneğin 3 (`00000011b`) tek sayıdır ama iki tane 1 biti olduğu için PF = 1 olur.

### 4.3 Auxiliary Carry Flag (AF)

CF, byte tabanlı toplamada byte'tan, word tabanlı toplamada word'den taşmayı gösterir. AF ise byte tabanlı işlemde nibble'dan taşmayı gösterir. Nibble 4 bittir ve bir byte iki nibble'dan oluşur. Slayta göre 8 bitlik işlemde 4. bitten 5. bite, 16 bitlik işlemde 8. bitten 9. bite elde ya da ödünç aktarımı olunca AF set olur.

> **Ders sonrası not:** 8086'da AF işlem boyutundan bağımsızdır: 8 bitlik ya da 16 bitlik işlemde, düşük nibble'dan (bit 3'ten bit 4'e) elde ya da ödünç olunca set olur. Slayttaki "16 bitlik işlemde 8'den 9'a" ifadesi doğru değildir. AF, BCD düzeltme komutları için kullanılır.

### 4.4 Zero Flag (ZF)

İşlem sonucunun 0 olup olmadığını söyler. Bir sayı 0 ile çarpılır ya da kendinden çıkarılırsa sonuç 0 olur ve ZF set olur. Hoca bunu bir döngü örneğiyle bağladı: "sayı 0'dan farklı olduğu sürece bu işlemi yap" gibi bir koşul ZF kontrol edilerek yazılır.

Slaytta "İşlem sonucu 0 ise Set, 1 ise Clear" yazar. Buradaki "1 ise" ifadesi "0'dan farklı ise" diye okunmalıdır.

### 4.5 Sign Flag (SF)

İşlem sonucunun negatif mi pozitif mi olduğunu gösteren işaret bayrağıdır. 100'den 120 çıkarılırsa sonuç negatif olur ve SF = 1 (set) olur; tersi yapılırsa sonuç pozitiftir, SF = 0 (clear) olur.

### 4.6 Trap Flag (TF)

Adım bayrağıdır. Set olunca her komuttan sonra kesme üretilir ve program adım adım izlenir. Bu bayrak daha çok kesmeler (interrupt) konusunda işlenecek ve programcının kendisinin set ettiği bir bayraktır.

### 4.7 Interrupt Flag (IF)

Maskelenebilir kesmelerin kontrolü için kullanılır; 1 ise kesmeye izin verilir. Kesme, programın akışı sırasında başka programların araya girip çalışma isteği göndermesidir. Hocanın örneğinde 100 satırlık bir programda işlemci her 10 satırda bir başka işlerle uğraşabilir. IF clear edilirse "programım başlayıp bitene kadar bölünmesin" denmiş olur.

### 4.8 Direction Flag (DF)

String işlemlerinde stringin bellekte hangi yönde (düşük adresten yükseğe ya da yüksekten düşüğe) yazılacağına karar verir.

### 4.9 Overflow Flag (OF)

Aritmetik işlemde taşma olursa set, olmazsa clear olur. Hoca bunu iki byte toplanırken sonucun byte'a sığmaması olarak anlattı.

> **Ders sonrası not:** OF işaretli taşmayı gösterir: iki işaretli sayının işlem sonucu, operant boyutunda gösterilebilen aralığın (byte için −128..127) dışına çıkarsa set olur. İşaretsiz sayılarda sonucun byte'a sığmaması CF ile anlaşılır. Bu ayrım bölüm 14'teki örnekte önemlidir.

### 4.10 Soru-cevap: CF ile AF farkı

**Soru:** CF ile AF arasında ne fark var?

**Cevap:** Hoca iki 8 bitlik ikili sayıyı alt alta yazarak bit bit topladı. Her bit toplamında oluşan eldeyi bir üst bitin üstüne nokta olarak koydu. İlk dört bitte oluşan eldeler henüz ne CF'yi ne AF'yi etkiler. Dördüncü bitten beşinci bite bir elde geçerse AF set olur. En sonunda sekizinci bitten dokuzuncu bite, yani byte'ın dışına elde çıkarsa CF set olur. Word işlemlerinde CF, 16. bitten dışarı taşmada set olur. Hoca aynı durumda taşma olduğu için OF'nin de set olacağını ekledi.

<!-- BELİRSİZ: Hocanın toplamada kullandığı iki ikili sayı altyazıda tam okunmuyor ve o anın karesi yok; bu yüzden örnek sayılar nota alınmadı. -->

> **Ders sonrası not:** Byte'ın dışına elde çıkması (CF = 1) her zaman OF = 1 demek değildir. OF yalnız işaretli taşmada set olur (bkz. 4.9).

### 4.11 Soru-cevap: SF boolean olarak kullanılabilir mi?

**Soru:** Sign flag true/false gibi boolean kontrollerde mi kullanılıyor, yoksa negatif sayılarda mı?

**Cevap:** SF bir true/false değişkeni gibi kullanılamaz. Bir işlem yapılır; sonucu negatifse SF set olur. Programcı SF'yi istediği gibi set edip kontrol edemez. Ancak tasarlanan işlemin sonucu bir koşulda negatif, diğerinde pozitif oluyorsa SF bu ayrım için kullanılabilir.

## 5. Belleğe erişim: gerçek kip ve korumalı kip

Bilgisayarın çalışmasında işlemci ve bellek olmazsa olmaz iki birimdir. Kod, veri, ekstra ve yığın segmentlerinin hepsi belleğin içindedir.

İşlemcinin adresleyebileceği bellek miktarı adres bacağı sayısıyla değişir. 20 adres bacağı varsa $2^{20}$ = 1 MB adreslenebilir (ekrandan, 00:45:00). Bu derste RAM 1 MB'tır ve daha büyük değildir. Hoca 1 MB'ın küçük göründüğünü, ama bu boyuttaki belleklerle uzaya araç gönderildiğini hatırlattı.

> **Ders sonrası not:** Hoca "1 MB RAM'le Ay'a adam gönderildi" dedi. Apollo rehber bilgisayarının silinebilir belleği büyük olasılıkla yaklaşık 2048 word (4 KB kadar) idi, yani 1 MB'tan çok daha küçüktü. Hocanın vurgusu, küçük bellekle de çok iş yapılabileceğidir.

Fiziksel adres hesabında farklı segment:offset çiftleri aynı fiziksel adrese düşebilir, yani çakışabilir. Bu yüzden belleğe erişimde iki kip vardır. Slayttaki karşılaştırma (ekrandan, 00:45:00):

| Gerçek kip | Korumalı kip |
|---|---|
| 16 bitlik kesim yazmaçlarıyla 64K'lık bloklara erişilir; toplam alan 1 MB'tır. | Bellek koruması vardır; programlar birbirinin alanına giremez. Çoklu görev desteklenir. |
| Programlar birbirinin bellek alanına erişebilir. Çoklu görev yoktur. | Donanımın programların çalışma sırasını değiştirme hakkı vardır (preemptive multitasking). |
| Yazılımla BIOS kodlarına ya da donanıma doğrudan erişmek mümkündür. | Korumalı kipte yazmaçlar 32 bitliktir. |
| | Günümüz işletim sistemleri açılışta işlemciyi korumalı kipe geçirerek çalışır. |

Gerçek kipte çakışma kontrolünü tamamen programcı yapar. Programlar birbirinin alanına hem erişip hem de değiştirebilir. Korumalı kipte işletim sistemi bu alanları fiziksel olarak korur. Hocanın örneği: bilgisayarda aynı anda bir kelime işlemci ve bir görüntülü görüşme programı açıktır. İşletim sistemi bir programa, görüşme programının kullandığı bellek alanına doğrudan erişecek segment ve offset değerlerini vermez.

BIOS, anakart üzerindeki donanımların nasıl tanınacağını ve işletim sistemi kurulunca o donanımlara BIOS komutları üzerinden nasıl hükmedileceğini söyleyen yazılımdır. Gerçek kipte BIOS kodlarına erişilip müdahale bile edilebilir; bu ileriki haftalarda görülecek. Korumalı kipte bu mümkün değildir. Günümüzde kullanılan kişisel bilgisayarlar (çoğu 64 bit) korumalı kipte çalışır.

> **Ders sonrası not:** Korumalı kip ilk kez 80286 işlemcisinde 16 bitlik yazmaçlarla geldi. 32 bitlik korumalı kip 80386 ile gelmiştir. Slayttaki "32 bit" ifadesi 80386 ve sonrası için doğrudur.

Özetle: gerçek kipte fiziksel adres hesabıyla belleğin istenen yerine erişilir, o alanı başka bir programın kullanıp kullanmadığına bakılmaz. O dönemin imkanlarında çoklu görev olmadığı için aynı anda birden fazla program çalışmaz. Korumalı kipte programlar birbirinin alanına erişemez, bir program kendi alanına erişirken de çakışma olmaz ve çoklu görev yapılabilir.

### 5.1 Soru-cevap: Eriştiğimiz adresler gerçek mi, sanal mı?

**Soru:** Bir makalede eriştiğimiz adreslerin gerçek adres olmadığını, sistemin ürettiği sanal adresler olduğunu okudum. Bu derste sanal adresleri mi kullanacağız, gerçek adresleri mi? Adresler nerede saklanıyor, bunun bir maliyeti yok mu? CPU bir adresin nereye gideceğini nasıl anlıyor?

**Cevap:** Bu derste 8086 ile gerçek kipte çalışılıyor, korumalı kipte değil. Gerçek kipte adresler yazmaçlarda saklanır; yazmaçlar işlemcinin içindeki bellek birimleridir. Adamlar bu soruyu düşünüp adresleri saklamak için özel yazmaçlar üretmişler. Kod segmentinin değeri 16 ile çarpılıp IP eklenince 20 bitlik fiziksel adres elde edilir; bu adres 1 MB'lık belleğin neresine denk geliyorsa oraya erişilir. Yığın için $SS \times 16 + SP$, veri için $DS \times 16 +$ (SI, DI ya da BX) kullanılır. Sanal adresleme korumalı kiple ilgilidir ve bilgisayar donanımı dersinin konusudur. Gerçek kipte sanal adresleme yoktur; her şeye fiziksel olarak erişilir.

## 6. İşlemcinin komutları adım adım çalıştırması

Program instruction set'teki komutlarla yazılır. Çalıştırma sırası gelen komutlar işlemcinin içindeki komut kuyruğuna alınır ve sonra çalıştırılır. Bir komutun çalıştırılma adımları şunlardır (ilk üç adım ekrandan, 00:55:00; diğerleri altyazıdan):

1. **Instruction fetch:** Komutu belirleyen byte bellekteki kod alanından alınır. Her komut aslında bir veridir; object code olarak saklanır ve işlemci bu veriyi işler.
2. **IP yazmacının bir sonraki byte'ı göstermesi:** Komut alınmaya başlanınca IP bir byte ilerler.
3. **Instruction decode:** Alınan komutun ne komutu olduğu (toplama, çıkarma, dallanma, karşılaştırma) ve hangi parametrelerle çalışacağı belirlenir. Örneğin toplama yazmaçtan yazmaca, yazmaçla değişken arasında ya da yazmaca bir sayı (immediate data) eklenerek yapılabilir.
4. **Operand fetch:** Parametrelerden biri bellekteyse gidip getirilir. Hocanın örneği: AX'in değeri 3, bir değişkenin değeri 17 olsun ve ikisi toplansın. 17 bir değişken olduğu için bellektedir; decode aşamasında bu fark edilir ve değişken bellekten getirilir. Bellek gerekmiyorsa bu adım yoktur ve komut bir tık daha hızlı çalışır.
5. **IP yazmacının bir sonraki komutu göstermesi:** IP, komutun byte olarak uzunluğu kadar ilerler. Hoca farkı şöyle anlattı: 2. adımda IP yalnız bir byte ilerler; 5. adımda ise komut örneğin 16 byte olsaydı 16 birden artarak yeni değerine kavuşur. Bu adımdan sonra "şimdi çalıştırılacak komut nedir?" sorusunun cevabı alınabilir.
6. **Execute:** Komut çalıştırılır. Sonuç (örneğin 3 ile 7'nin toplamı 10) decode aşamasında belirlenen operantta saklanır.

IP'nin ayarlandığı adımlar çıkarılırsa bir komutun çalışması fetch, decode, operand fetch ve execute adımlarından oluşur.

## 7. Mnemonic yazımı

Molanın ardından ikinci haftanın slaytına geçildi. Önceki konular 8086 ailesi, sayı ve kodlama sistemleri, yazmaçlar, segmentler, bayraklar ve kesim organizasyonuydu. Bu dersten itibaren üç hafta boyunca komutlar anlatılacak. İlk grup veri aktarım, aritmetik ve dallanma komutlarıdır.

Assembly komutlarına mnemonic denir. 8086'nın bir instruction set'i vardır ve içindeki her komut bir mnemonic'tir. Yazım biçimi (ekrandan, 01:20:00):

```text
{Etiket:} Mnemonic {{işlenen1,}, işlenen2}     ;açıklamalar
```

- Süslü parantez içindekiler isteğe bağlıdır. Mnemonic'ler hiç, bir ya da iki işlenenle (operand) çalışır.
- `;` işaretinden sonrası açıklamadır (C'deki `//` gibi).
- Etiket, bir satıra verilen addır; sonuna `:` konur. Hoca şimdilik bunu satır numarası gibi düşünmeyi önerdi.

Ekranda yazılan örnekler:

```text
MOV AX, 2     ; birinci işlenen AX, ikinci işlenen 2
ADD AX, BX
SUB CX, 7
INC BP        ; tek işlenenli
NOP           ; işlenensiz
```

`NOP` (no operation) hiçbir iş yapmaz; işlemciyi bir süre boş bekletir ve 1 byte yer kaplar. Hocanın örneği: bir programın başka bir programla senkron çalışması için 12 saniyede bitmesi gerekiyor, ama kod 11 saniyede bitiyor. Bu durumda NOP gibi komutlarla işlemci biraz oyalanır.

Veri aktarım komutları 5 tanedir: MOV, LEA, LDS, LES ve XCHG. Hoca anlatırken instruction set'in PDF'inin açık tutulmasını istedi.

## 8. Instruction set okuma: MOV RW,DADDR

Instruction set'te MOV adıyla geçen bütün satırlar MOV komutudur; farklı operantlar alarak farklı işler yaparlar. Tablonun sütunları: mnemonic, operantlar, object code, clock cycle, durum (status) bayrakları ve yapılan işlem.

İlk satır (ekrandan, 01:25:00):

```text
MOV   RW,DADDR   8B aadddbbb [DISP][DISP]   8+EA   [RW] <- [EA]
```

Object code okunurken:

- Büyük harfle ya da rakamla yazılmış bir ikili (`8B`) bir byte'tır.
- Küçük harflerin her biri bir bittir; `aadddbbb` 8 bit, yani bir byte'tır.

Kısaltmalar instruction set'in kısaltma listesinde (5-57 ve 5-58 sayfaları) açıklanır:

- **RW (register word):** 8 tane 16 bitlik yazmaçtan biri: AX, BX, CX, DX, SP, BP, SI, DI.
- **DADDR (data memory address):** bellekten alınan bir değişken. Örneğin `MOV AX, sayi` yazılınca `sayi` instruction set'te olan bir yazmaç değil, programcının tanımladığı bir değişkendir.
- **aa:** adresin nasıl seçileceğini ve uzunluğunu gösteren iki bit. 00, 01, 10, 11 olmak üzere dört değer alabilir. 00 ise yer değiştirme (displacement) için ek işlem yoktur, 01 ise bir byte'lık yer değiştirme vardır, 11 ise üç bitlik bir kodla bir yazmaç seçilir.
- **ddd:** hedef (destination) yazmacı gösteren üç bit. RW 8 tane olduğu için $2^3 = 8$ değer yeter.
- **bbb:** adresleme kipini seçen üç bit; $2^3 = 8$ farklı adresleme tipi vardır.

`MOV AX, sayi` C'deki `AX = sayi` atamasıyla aynıdır: ikinci operantın içeriği birinci operantta oluşturulur.

> **Ek bilgi (derste anlatılmadı):** 8086'nın kodlamasında `aa` (mod) alanı 00 ise yer değiştirme yoktur (bir istisna dışında), 01 ise 1 byte, 10 ise 2 byte yer değiştirme vardır; 11 ise ikinci operant bellek değil yazmaçtır. Bu yüzden bu satırdaki komut 2 ile 4 byte arasında yer kaplar.

### 8.1 Kaç byte yer kaplar, kaç clock cycle sürer?

Hoca şu soruyu sordu: `MOV BX, sayi` bellekte kaç byte yer kaplar (ekrandan, 01:30:00)? Önce BX'in bir RW, `sayi`'nın bir DADDR olduğu görülür ve `MOV RW,DADDR` satırı bulunur. Bu satırda `8B` bir byte, `aadddbbb` ikinci byte'tır; ayrıca iki tane DISP vardır. Hocanın cevabı "2 byte artı iki DISP"tir.

Clock cycle, işlemci için en küçük zaman birimidir. Bu komut `8+EA` clock cycle sürer. EA (effective address), kısaltma listesine göre etkin bellek adresinin hesaplanmasıdır. Belleğe erişmek zaman alır ve bu süre bilinemez: aynı işlemciyle farklı hızda bellekler kullanılabilir, biri daha pahalı ve hızlı bir bellek alabilir. Belleğe bir kez erişiliyorsa süreye bir EA, iki kez erişiliyorsa iki EA eklenir. Bazı komutların süresi ise doğrudan bellidir (örneğin 10 clock cycle).

### 8.2 Soru-cevap: 8B nedir?

**Soru:** `88`'i nasıl doğrudan bir byte olarak aldık? Instruction set'te karşılığını bulamadım.

**Cevap:** O `88` değil, `8B`'dir ve bir object code'dur. B, D, A, F, E, C gibi harfler görülünce onaltılık sayıdan şüphelenilmelidir. $8B = 8 \times 16 + 11 = 139$. İkilik karşılığı: 8 → `1000`, B (11) → `1011`, yani `10001011`. İki onaltılık hane yan yana gelince bir byte olur. `8B`'nin ayrı bir açıklaması aranmaz; açıklaması aranacak olanlar küçük harfle kodlanmış alanlardır (`ss`, `rr` gibi).

Hoca, instruction set'in taranmış bir PDF olduğu için içinde arama yapılamadığını, kısaltmaların gözle aranması gerektiğini söyledi.

### 8.3 Soru-cevap: Boyutta küçük harfli bitler neden ayrıca sayılmadı?

**Soru:** Boyutu "2 artı 2 çarpı DISP" diye hesaplarken o 8 tane biti neden ayrıca yazmadık?

**Cevap:** `8B` birinci byte'tır, küçük harfli 8 bit (`aadddbbb`) ikinci byte'tır. Hesaptaki 2 oradan gelir. Küçük harflerin her biri bir bittir; 8 bit yan yana gelince bir byte olur.

### 8.4 Soru-cevap: MOV komutunun kendisi yer kaplamıyor mu?

**Soru:** `MOV BX, sayi`'nın uzunluğunu hesaplarken MOV'un da bellekte yer kaplaması gerekmiyor mu?

**Cevap:** Komutun tamamı budur. `8B`, bunun bir MOV olduğunu ve bu operantları alacağını söyleyen koddur. Komut ADD olsaydı `8B` ile başlamazdı; başka MOV biçimleri de başka kodlarla başlar.

## 9. MOV komutunun bellek ve etiket biçimleri

Aynı sayfadaki diğer satırlar (ekrandan, 01:40:00):

```text
MOV  DADDR,RB   88 aasssbbb [DISP][DISP]   9+EA   [EA] <- [RB]
MOV  DADDR,RW   89 aasssbbb [DISP][DISP]   9+EA   [EA] <- [RW]
MOV  AL,LABEL   A0 PPQQ                    10     [AL] <- [EA]
MOV  AX,LABEL   A1 PPQQ                    10     [AX] <- [EA]
MOV  LABEL,AL   A2 PPQQ                    10     [EA] <- [AL]
MOV  LABEL,AX   A3 PPQQ                    10     [EA] <- [AX]
MOV  SR,DADDR   8E aa0rrbbb [DISP][DISP]   8+EA   [SR] <- [EA]
MOV  DADDR,SR   8C aa0rrbbb [DISP][DISP]   9+EA   [EA] <- [SR]
```

- **RB (register byte):** 8 tane 8 bitlik yazmaçtan biri. AX, BX, CX ve DX ikiye bölünür: yüksek anlamlı yarı `AH` (high), düşük anlamlı yarı `AL` (low); diğer üçü de BH/BL, CH/CL, DH/DL. `MOV DADDR,RB` için örnek `MOV tmp, DL`dir.
- `MOV DADDR,RW` için bir öğrencinin örneği `MOV sayi2, AX`tir: bir tarafı bellek, bir tarafı register word.
- **Etiketli MOV:** Ekranda `L1: MOV tmp, DL` gibi bir satıra `L1` etiketi verildi. `MOV AL, L1` satırında RB değil doğrudan `AL` yazdığı için ilk operant mutlaka AL olmalıdır. `MOV AX, L1`, `MOV L1, AL` ve `MOV L1, AX` de vardır; yani etikete hem byte hem word değer konabilir.
- `A0` bir byte'tır: $A0h = 10 \times 16 + 0 = 160$. **PP** ve **QQ** kısaltma listesine (5-59) göre her biri iki onaltılık haneden oluşan bellek adresi parçalarıdır. Bu harflerin seçilmesi, onaltılık sayılarda olmayan harfler olmalarındandır. Böylece `MOV AL, L1` toplam 3 byte yer kaplar ve 10 clock cycle sürer.

> **Ders sonrası not:** Hoca `MOV AL, L1` için "L1 etiketinin satır numarasını, aslında adresini AL'ye koyar" dedi ve bunun basitleştirme olduğunu belirtti. Tablodaki açıklamaya göre bu satır "LABEL ile doğrudan adreslenen bellekteki byte'ı AL'ye yükler" (`[AL] ← [EA]`). Yani AL'ye adres değil, o adresteki içerik konur.

### 9.1 Segment yazmacı biçimleri

Hoca SR'nin ne olduğunu instruction set'ten bulup bir örnek yazdırmak istedi. SR segment yazmacıdır: CS, DS, SS ve ES; toplam dört tanedir. Bir öğrenci `MOV CS, temp` örneğini verdi. `MOV DADDR,SR` bunun tersidir.

> **Ders sonrası not:** Öğrencinin örneği tablodaki biçime uyar, ama pratikte CS'ye MOV ile değer yüklenmez; assembler'lar büyük olasılıkla bunu kabul etmez. CS yalnız uzak dallanma ve çağrı komutlarıyla değişir. Bu biçim için `MOV DS, temp` gibi bir örnek daha uygundur.

### 9.2 Soru-cevap: Etiket neden yalnız AL/AX ile kullanılıyor?

**Soru:** Etiketli biçimlerde neden belirli bir yazmaç (AL, AX) kullanılıyor? Etiket bir adres mi döndürüyor?

**Cevap:** Etiket bir adres döndürür; şimdilik programdaki satırın kaçıncı satır olduğu gibi düşünülebilir. Neden RB ya da RW değil de AL ve AX yazdığı sorusunun cevabı işlemciyi tasarlayanlardadır. Tasarlayanlar etiketin pek çok yazmaca alınmasına gerek görmemiş; bu tür işler genelde akümülatör yazmacı üzerinden yapılır. Hoca bu tür "neden" sorularının cevabı olmadığını, instruction set'te ne yazıyorsa onun geçerli olduğunu söyledi. C'de neden `if` denip başka bir şey denmediği de tasarlayanın tercihidir.

> **Hocanın vurgusu:** Instruction set "kutsal bilgi kaynağı"dır. Kod yazarken orada ne görülüyorsa o geçerlidir. Burada anlatılan 8086'nın instruction set'idir; yeni nesil işlemcilerin instruction set'leri daha büyüktür ve örneğin çok daha fazla MOV biçimi içerir.

### 9.3 Soru-cevap: Etiket ile değişken nasıl ayırt edilir?

**Soru:** Bir etikete `b7` adını verirsem, programın akışında bunun DADDR değil de etiket olduğunu nasıl anlıyor?

**Cevap:** Değişkenler veri segmentinde tanımlanır (`sayi`, `tmp` gibi); etiketler kod segmentinde bulunur. Segmentler farklıdır: etiket yazılınca kod segmentinden, değişken adı yazılınca veri segmentinden bir şey alınır. Aynı adla hem değişken hem etiket tanımlanırsa derleyici "kafam karıştı" der ve buna göre ad verilmesini ister.

## 10. Anlık veri ve yazmaçtan yazmaca MOV

İkinci MOV sayfası (ekrandan, 01:55:00):

```text
MOV  DADDR,DATA8    C6 aa000bbb [DISP][DISP] YY      10+EA   [EA] <- DATA8
MOV  DADDR,DATA16   C7 aa000bbb [DISP][DISP] YYYY    10+EA   [EA] <- DATA16
MOV  RB,DATA8       10110ddd YY                      4*      [RB] <- DATA8
MOV  RW,DATA16      10111ddd YYYY                    4*      [RW] <- DATA16
MOV  RBD,RBS        8A 11dddsss                      2*      [RBD] <- [RBS]
MOV  RWD,RWS        8B 11dddsss                      2*      [RWD] <- [RWS]
MOV  SR,RW          8E 110rrsss                      2*      [SR] <- [RWS]
MOV  RW,SR          8C 110rrddd                      2*      [RWD] <- [SR]
```

### 10.1 DATA8 ve DATA16

`MOV sayi, DATA8` biçiminde DATA8 bir byte'lık, yani 8 bitlik bir sayıdır: 5, 17 ya da −40 gibi. Hoca 16 bitlik bir sayı örneği istedi; bir öğrenci "1" dedi. Hoca tam olarak bu cevabı beklediğini söyledi: 16 bit denince büyük sayılar düşünülmemeli; 16 bite sığan her sayı olur.

Buraya gelecek değerin aralığı, değişkenin veri segmentinde nasıl tanımlandığına bağlıdır (ekrandan, 01:50:00):

| Tanım | İşaretsiz | İşaretli |
|---|---|---|
| byte | 0 – 255 | −128 – 127 |
| word | 0 – 65535 | −32768 – 32767 |

Hoca bunu C'deki `short a;` ile `int b;` arasındaki boyut farkına benzetti.

`MOV RB,DATA8` için örnek: `MOV CL, 3`. **YY** kısaltma listesine göre iki onaltılık veri hanesidir; buraya 3 yerine `03` yazılır. Satır `10110ddd YY` olduğu için iki byte'tır ve 4 clock cycle sürer.

Hoca burada bir tasarım tercihine dikkat çekti: byte yazmacıyla word yazmacına anlık değer atamak aynı sürede çalışır. Küçük yazmaç daha hızlı çalışır diye byte yazmacı seçmenin bir faydası yoktur.

### 10.2 Yazmaçtan yazmaca MOV

`MOV RBD,RBS`'de hedef ve kaynak karışmasın diye D (destination) ve S (source) ayrı yazılmıştır. Bir öğrencinin örneği `MOV AH, AL`dir; iki taraf da register byte olmalıdır. `MOV RWD,RWS` için örnek `MOV AX, DX`tir. `MOV AX, AX` da geçerli bir komuttur; C'de `a = a` yazmak gibidir.

`MOV SR,RW` biçiminde ilk operant dört segment yazmacından (CS, DS, ES, SS) biri, ikinci operant sekiz RW'den (AX, BX, CX, DX, SI, DI, SP, BP) biridir. `MOV RW,SR` tersidir.

### 10.3 Yazmaç ile bellek arasındaki hız farkı

Bellekle çalışan MOV'lar `8+EA`, `9+EA`, `10+EA` clock cycle sürer; anlık veri yazmaca 4, yazmaçtan yazmaca 2 clock cycle'dır. Hoca belleğe gidip gelmenin pahalı olduğunu anlatmak için kafadan bir sayı verdi: belleğe gidip gelmek 100 clock cycle sürse, bellekli komut 110, yazmaçlı komut 2 clock cycle olur. Program hızlı çalışsın diye değişkenlerin yazmaçta tutulması tercih edilir.

> **Hocanın vurgusu:** Byte ve word yazmaçlarla yapılan atamalar aynı boyutta ve aynı sürededir. Az değişkenle iş görülüyorsa büyük (word) yazmaçlar kullanılabilir. Çok değişken gerekiyorsa AX, BX, CX, DX dört değişken verirken AH, AL, BH, BL ... sekiz değişken verir. Bu tasarım programcıya kalmıştır.

### 10.4 Soru-cevap: Sayıların üstündeki yıldız ne demek?

**Soru:** Clock cycle sayılarının üstündeki yıldız işareti ne anlama geliyor?

**Cevap:** Instruction set'in 5-59 sayfasında açıklanır: "Execution time is less than or equal to instruction fetch time", yani çalışma süresi komut getirme süresine eşit ya da ondan küçüktür. Örneğin 4 en fazla 4 clock demektir. Hoca bu tür soruların cevabının hep instruction set'te olduğunu, kendisinin de açıp baktığını söyledi.

### 10.5 Soru-cevap: Segment yazmacına değer atama ne zaman kullanılır?

**Soru:** Segment yazmacına değer atamayı ne zaman ve neden kullanırız?

**Cevap:** Örneğin 64K'lık iki ayrı veri alanı olsun ve veri segmenti üzerinden ikisinin değerleri değiştirilmek istensin. Bunun için segment yazmacının değeri bir yazmaca alınıp değiştirilir. Böyle bir ihtiyaç olduğu için bu komut konmuştur. Ayrıca EXE tipi program yazarken mutlaka yazılması gereken 5 satırdan biri bu komuttur; ileride görülecek.

## 11. LDS, LEA ve LES

Hoca LDS'nin açılımını hatırlamadığını söyledi; komutun ne yaptığı tablodaki açıklamadan okunur (ekrandan, 02:00:00):

```text
LDS  RW,DADDR   C5 aasssbbb [DISP][DISP]   16+EA   [RW] <- [EA], [DS] <- [EA+2]
LEA  RW,DADDR   8D aasssbbb [DISP][DISP]   2+EA    [RW] <- OEA
LES  RW,DADDR   C4 aasssbbb [DISP][DISP]   16+EA   [RW] <- [EA], [ES] <- [EA+2]
```

Oklar atama yönünü gösterir: sağdan sola atanır.

> **Ek bilgi (derste anlatılmadı):** LDS "Load pointer using DS", LES "Load pointer using ES", LEA "Load Effective Address" demektir. LDS ve LES bellekteki 32 bitlik bir uzak işaretçiyi (offset ve segment) tek komutla yüklemek için kullanılır.

### 11.1 LEA: adresi yükler

LEA en çok kullanılacak komutlardan biridir. `dizi` bir değişken olsun (birden fazla elemanlı bir dizi ya da tek bir değer). Değeri 7, adresi `0ABCDh` olsun (ekrandan, 02:05:00):

```text
LEA SI, dizi     ; SI <- ABCDh  (dizinin adresi)
MOV SI, dizi     ; SI <- 7      (dizinin değeri)
```

LEA dizinin adresini, MOV değerini SI'ya koyar. LEA'nın süresi `2+EA` clock cycle'dır, yani çok düşüktür.

### 11.2 LDS ve LES: bellekteki iki word'ü yükler

Molanın öncesinde LDS önce şöyle anlatılmıştı: `LDS AX, temp` (temp'in değeri 7, adresi `1AF4h`) etkin adresi AX'e, etkin adres artı 2'yi DS'ye koyar. Moladan sonra hoca bu anlatımın eksik olduğunu, tablodaki köşeli parantezlerin farklı anlam taşıdığını söyleyip düzeltti.

Düzeltilmiş anlatım: Bellek byte olarak düzenlenmiş olsun ve adresler `0000`'dan başlayarak birer birer artsın. Bellekte onaltılık değerler yazılır. `myvar` adlı değişken `0000` adresinde olsun ve `LDS AX, myvar` çalıştırılsın.

- `[EA]` köşeli parantezi "bu adresin içindeki değer" demektir. AX iki byte olduğu için `myvar`'ın adresinden başlayan iki byte AX'e konur.
- Bellekte yüksek adresteki byte daha anlamlı, düşük adresteki byte daha az anlamlıdır. Bu yüzden `myvar`'ın word değeri hocanın örneğinde `3412h`'dir ve AX = `3412h` olur.
- Ardından `myvar+2` adresindeki word DS'ye konur. Önce yüksek adresli byte (`78h`), sonra düşük adresli byte (`56h`) alınarak DS = `7856h` olur.

<!-- BELİRSİZ: Hocanın belleğe yazdığı byte değerlerinin tam dizilişi altyazıda tam okunmuyor ve o anın karesi yok. Sonuçlar (AX = 3412h, DS = 7856h) altyazıdan alındı. Bu sonuçlara göre 0000–0003 adreslerinde sırasıyla 12h, 34h, 56h, 78h bulunmalıdır (ara adım eklendi). -->

LES aynı şekilde çalışır; tek fark, ikinci word'ün DS'ye değil ES'ye konmasıdır. Bu komutların komut satırında görünmeyen bir operandı (DS ya da ES) vardır. Üçünün de boyutu 2 byte artı DISP byte'larıdır.

## 12. XCHG komutu

XCHG iki değişkenin yerini değiştirir (swap). A = 7 ve B = 15 ise işlemden sonra A = 15, B = 7 olur. C'de bu bir geçici değişkenle yapılır (ekrandan, 02:25:00):

```c
int a = 7, b = 15;
int tmp;
tmp = a;
a = b;
b = tmp;
```

Assembly'de bu iş `XCHG a, b` gibi tek komutla yapılmak istenir. Ama a ve b değişkense ikisi de DADDR olmalıdır. Instruction set'te iki operandı da DADDR olan bir XCHG yoktur; demek ki bu yazılamaz. Bir taraf mutlaka RB ya da RW olmalıdır. XCHG'nin biçimleri instruction set'in farklı sayfalarındadır; hoca bunları farklı sayfalardan kesip slayta koyduğunu, bütün sayfaların dolaşılması gerektiğini söyledi.

```text
XCHG  RB,DADDR   86 aaregbbb [DISP][DISP]   17+EA   [RB] <-> [EA]
XCHG  RW,DADDR   87 aaregbbb [DISP][DISP]   17+EA   [RW] <-> [EA]
XCHG  AX,RW      10010reg                   3*      [AX] <-> [RW]
XCHG  RB,RB      86 11regreg                4*      [RB] <-> [RB]
XCHG  RW,RW      87 11regreg                4*      [RW] <-> [RW]
```

### 12.1 Soru-cevap: XCHG AX,RW ile XCHG RW,RW farkı

**Soru (hocadan):** `XCHG AX,RW` ile `XCHG RW,RW` arasında nasıl bir fark var?

**Cevap (bir öğrenciden):** Biri yalnız AX'i alıyor, diğeri bütün RW'leri kapsıyor; AX'i ayrıca almasının sebebi clock cycle'ın az olması. Hoca cevabın çok yaklaştığını söyleyip tamamladı: bazı komutlar akümülatör yazmacı üzerinden daha etkili çalışır. İki satır işlem olarak aynıdır, ama `XCHG AX,RW` 1 byte yer kaplar ve 3 clock cycle sürer; `XCHG RW,RW` 2 byte yer kaplar ve 4 clock cycle sürer.

`MOV AX,5` ve `MOV BX,6` sonrası AX ile BX'in yeri değiştirilmek istenirse iki taraf da RW olduğu için `XCHG RW,RW` biçimiyle yazılabilir ve değerler değişir. Hoca ödevlerde ve sınavlarda bu sıralamaya dikkat ettiğini söyledi.

> **Hocanın vurgusu:** XCHG komutu AX ilk operant olunca çok daha etkili çalışır; bu unutulmamalıdır. Tasarımcılar işlemciyi, byte yazmaçlar (örneğin `XCHG BH, DL`) daha küçük olsa bile, AX üzerinden yapılan değişim daha hızlı olacak şekilde tasarlamıştır.

> **Ders sonrası not:** Tablodaki kısa biçim `XCHG AX,RW` yalnız word işlemler içindir; `XCHG BH, DL` gibi byte değişimi `XCHG RB,RB` (2 byte, 4 cycle) ile kodlanır. Assembler'lar `XCHG BX, AX` yazıldığında da büyük olasılıkla kısa biçimi seçer, çünkü değişim simetriktir.

## 13. ADD komutu

Aritmetik komutlar slaytta şöyle gruplandı (ekrandan, 02:50:00): ADD, ADC, SUB, SBB, INC, DEC, NEG, CMP, MUL, IMUL, DIV, IDIV. Bu derste ilk sekizi anlatıldı.

`ADD op1, op2` iki operant alır. op1 ile op2'nin değerini toplar ve sonucu op1'e yazar (ekrandan, 02:30:00):

$$op_1 \leftarrow op_1 + op_2$$

Örnek:

```text
MOV AX, 2
MOV sayi, 3
ADD AX, sayi    ; AX = 5
```

Hoca `MOV sayi, 3` gibi bir komutun var olup olmadığını sordu. Bir öğrenci bunun `MOV DADDR,DATA8` olduğunu söyledi. Hoca bunu onayladı ve bir kod yazınca "böyle bir biçim var mı?" diye her an şüphelenip instruction set'e bakılması gerektiğini söyledi. AX ile `sayi`'nın yeri değişseydi sonuç `sayi`'da oluşurdu.

ADD tablosundan iki satır (ekrandan, 02:30:00):

```text
ADD  AL,DATA8    04 YY             4*
ADD  RB,DATA8    80 11000ddd YY    4*
```

İşlev ve süre aynıdır, ama AL ilk operant olunca komut 2 byte, genel RB biçiminde 3 byte yer kaplar. Akümülatörün ilk operant olması yer kazandırır.

Tablonun durum sütunları bayrakları gösterir: O (overflow), D (direction), I (interrupt), T (trap), S (sign), Z (zero), A (auxiliary carry), P (parity), C (carry). Bir sütunda X olması o bayrağın komuttan etkilendiğini gösterir. ADD'de O, S, Z, A, P, C sütunlarında X vardır. X dışındaki sembollerin anlamı instruction set'te yazar; hoca bunların öğrenilmesini istedi.

## 14. ADC komutu ve taşan toplamanın kurtarılması

ADC (add with carry) toplamaya CF'yi de ekler:

$$op_1 \leftarrow op_1 + op_2 + CF$$

Örneğin AX = 17, BX = 4 ve CF set olsun. `ADC AX, BX` sonrası AX = 17 + 4 + 1 olur.

### 14.1 Ekrandaki örnek

```text
MOV BL, 250
MOV AL, 100
ADD BL, AL
```

(ekrandan, 02:35:00) Hoca burada ne olacağını sordu. Bir öğrenci CF'nin 1 olacağını ve aynı zamanda overflow olacağını söyledi. Hoca "overflow hata değildir" diyerek cevabı kabul etti.

250 + 100 = 350'dir, ama bir byte'a en çok 255 yazılabilir. Hesabın iyi anlaşılması için sayılar onaltılığa çevrildi (ekrandan, 02:40:00):

- 255 = `FFh`; geriye doğru sayılınca 254 = `FEh`, ..., 250 = `FAh`. Harfle başladığı için `0FAh` yazılır.
- 100 = 64 + 36 = `64h` (6 × 16 + 4).

Toplama:

```text
   F A
 + 6 4
 -----
 1 5 E
```

- $A + 4 = 10 + 4 = 14 = E$.
- $F + 6 = 15 + 6 = 21 = 16 + 5$: 5 yazılır, elde 1.
- Elde hiçbir zaman 2 olamaz, en çok 1'dir. Elde 1 olduğu için CF set olur.
- BL = `5Eh` olur.

Bu tek başına yeterli değildir; iki sayı toplanmış ama sonucun bir kısmı kaybolmuştur. Kalan kısım BH'ye toplanır:

```text
MOV BH, 0
ADC BH, 0      ; BH = BH + 0 + CF = 0 + 0 + 1 = 1
```

BX, BH ve BL'den oluşur: BH = `01h`, BL = `5Eh`, yani BX = `015Eh` = 350. Sonuç ADC ile bir büyük yazmaçta başarıyla oluşturulmuştur.

> **Hocanın vurgusu:** BL ile AL toplanınca taşacağı biliniyorsa sonuç bir büyük boyutlu yazmaçta oluşturulmalıdır.

> **Ders sonrası not:** Hoca toplamada "95 kadarı taştı" dedi ve OF'nin de set olacağını kabul etti. Byte'ta kalan değer $350 - 256 = 94$'tür (`5Eh`). OF ise işaretli taşmayı gösterir: `FAh` işaretli olarak −6, `64h` +100'dür; $-6 + 100 = 94$ byte aralığındadır. Bu yüzden bu toplamada OF = 0, CF = 1 olur.

### 14.2 Soru-cevap: Word yazmaçlarda elde nereye eklenir?

**Soru:** Byte yazmaçta BL'nin başına BH ekleyebildik. Word yazmaçta, örneğin BX'in başına, CF'yi eklemek için ne ekliyoruz?

**Cevap:** Word yazmaçtan taşınca da CF set olur. Ama yazmaçlar en fazla 16 bit olduğuna göre iki 16 bitlik yazmaç toplanınca ne yapılacağı sorusunu hoca öğrencilere bıraktı; ileriki haftalarda örneklerle cevaplanacak. Çözüm "Örnek Sorular" bölümündedir.

## 15. SUB ve SBB komutları

`SUB op1, op2` op1'den op2'yi çıkarır ve sonucu op1'e yazar (subtraction):

$$op_1 \leftarrow op_1 - op_2$$

```text
MOV AX, 7
MOV sayi, 9
SUB AX, sayi    ; AX = -2 (onluk)
```

SUB'ın da pek çok biçimi vardır; yalnız tabloda olanlar kullanılabilir.

ADC'nin çıkarmadaki karşılığı SBB'dir (subtract with borrow):

$$op_1 \leftarrow op_1 - op_2 - CF$$

İlk haftada çıkarmanın ikiye tümleyenle toplama olarak yapıldığı görülmüştü. Çıkarmada ödünç oluşursa bu ödünç diğer taraftan gelir. Hocanın örneği AL ile yapıldı:

```text
MOV AL, 7
MOV sayi, 9
SUB AL, sayi    ; ödünç oluşur, CF = 1
SBB AH, 0       ; AH = AH - 0 - CF
```

`SBB AH, 0` AH'den 0'ı ve CF'yi çıkarır. CF 0 da olabilir; o zaman AH'den hiçbir şey çıkmaz. Kullanıcı komut satırından iki sayı girip çıkarıyorsa sonucun ödünç doğurup doğurmayacağı bilinmez; bu yüzden her durumda SBB kullanılabilir.

## 16. INC ve DEC komutları

INC tek operantla çalışır ve operandı 1 artırır (ekrandan, 02:45:00):

```text
MOV AX, 17h
INC AX          ; AX = 17h + 1 = 18h
```

DEC 1 azaltır: aynı başlangıçla `DEC AX` sonrası AX = `16h` olur.

Hoca "`INC AX` yerine `ADD AX, 1` yazılamaz mıydı, ikisi arasında ne fark var?" diye sordu ve cevabın instruction set'te olduğunu, öğrencilerin bunu öğrenmesi gerektiğini söyledi. Bütün üst seviye diller çalıştırılmadan önce alt seviye dile dönüştürülür ve her üst seviye ifadenin bir alt seviye karşılığı vardır; bu yüzden bu farkı bilmek yüksek seviyeli dillerde de işe yarar. Çözüm "Örnek Sorular" bölümündedir.

Hoca bu slayttan sonra komutların instruction set tablolarını bilerek koymadığını söyledi. Bir değişkenin INC yapılıp yapılamayacağı, byte yazmacın INC yapılıp yapılamayacağı, AX ile daha hızlı olup olmadığı gibi soruların cevaplarını öğrencilerin instruction set'ten bulmasını istedi.

## 17. NEG komutu ve sayı yazım biçimleri

NEG operandın ikiye tümleyenini alır: sayı pozitifse negatifini, negatifse pozitifini verir. Tek operant alır.

Hocanın örneği (derste sözlü, 02:47:00):

```text
MOV DH, 01101110b    ; DH = 6Eh
NEG DH               ; DH = 10010010b = 92h
```

Adımlar:

- Birlere tümleyen: 0'lar 1, 1'ler 0 yapılır: `01101110` → `10010001`.
- 1 eklenir: `10010001 + 1 = 10010010`.
- Onaltılığa çevrilir: `1001` = 9, `0010` = 2, yani `92h`.
- Başlangıç değeri: `0110` = 6, `1110` = 8 + 4 + 2 = 14 = E, yani `6Eh`.

NEG bir kez daha uygulanırsa değer yeniden `6Eh` olur.

### 17.1 Soru-cevap: Sayılar hangi tabanda yazılabilir?

**Soru:** Assembly'de sayıları ikilik, onaltılık ya da onluk olarak istediğimiz gibi kullanabilir miyiz?

**Cevap:** Evet. Sayının sonuna hiçbir şey yazılmazsa onluktur, `B` yazılırsa ikiliktir, `H` yazılırsa onaltılıktır:

```text
MOV AX, 11       ; onluk 11
MOV AX, 11b      ; ikilik 11 = 3
MOV AX, 11h      ; onaltılık 11 = 17
```

Assembly büyük/küçük harfe duyarlı bir dil değildir; `AX` ile `ax`, `H` ile `h` aynıdır.

## 18. CMP komutu

CMP karşılaştırma demektir, ama aritmetik komutlar arasında incelenir (ekrandan, 02:55:00). `SUB AX, BX` sonucunda AX'te $AX - BX$ oluşuyordu. `CMP AX, BX` de AX'ten BX'i çıkarır, ama sonuç AX'te oluşmaz; ne AX ne BX değişir. Sonuç yalnız bayraklarda oluşur.

CMP'den sonra genellikle bir dallanma komutu gelir: J ile başlayan koşullu dallanmalar (`Jxxx`) ya da koşulsuz dallanma (`JMP`). Örnekler:

- AX = 3, BX = 5 ise $3 - 5$ negatiftir; SF "negatif oldum" der. Bu AX'in BX'ten küçük olduğu anlamına gelir.
- ZF set olursa (1) sonuç 0'dır, yani iki değer eşittir.

CMP tek bir bayrağa bakarak cevap vermez; birden fazla bayrağı değiştirebilir. Dallanma komutları bu bayrakların farklı kombinasyonlarına aynı anda bakar; bu, dallanma komutlarında anlatılacak.

### 18.1 Soru-cevap: Tablodaki "Statuses" kısmı ne işe yarıyor?

**Soru:** CMP komutunda verdiğiniz belgedeki status kısmı ne işe yarıyor?

**Cevap:** O kısım komutun bayraklar üzerinde nasıl bir değişiklik yaptığını, hangi bayrağı değiştirip hangisini değiştirmediğini söyler. Hoca ilk CMP satırını instruction set'in 5-62 sayfasında buldu. Orada bazı sütunlarda X, bazılarında U, bazılarında 0 ya da 1 vardır. Bunların anlamını öğrencilerin instruction set'ten öğrenmesini istedi.

### 18.2 Soru-cevap: ZF düzeltmesi

**Soru:** Az önce "zero flag 0 ise eşitler" dediniz. ZF 1 olunca mı eşit olmuyorlar?

**Cevap:** Evet, ZF set olmuşsa (1) iki değer eşittir. Hoca bu düzeltmeyi onayladı.

## Örnek Sorular

**1.** (derste sözlü, 00:17:13) Boyutu `28h` olan bir yığına en fazla kaç değer atılabilir?

> **Çözüm:** $28h = 2 \times 16 + 8 = 40$ byte. Yığın word (2 byte) düzenli olduğu için $40 / 2 = 20$ değer atılabilir.

**2.** (ekrandan, 00:20:00) Boyutu `28h` olan yığına sırasıyla AX, bir word değişken, `0ABCDh`, BX ve CX atılıyor. Her adımda SP ne olur?

> **Çözüm:** SP her PUSH'ta 2 azalır: `28h → 26h → 24h → 22h → 20h → 1Eh`. Son adım: $20h - 2 = 32 - 2 = 30 = 1Eh$. İlk POP CX'i verir.

**3.** (ekrandan, 01:30:00) `MOV BX, sayi` bellekte kaç byte yer kaplar ve kaç clock cycle sürer?

> **Çözüm:** BX bir RW, `sayi` bir DADDR'dır; `MOV RW,DADDR` satırı `8B aadddbbb [DISP][DISP]`'tir. `8B` ve `aadddbbb` 2 byte'tır; buna DISP byte'ları eklenir. Süre `8+EA` clock cycle'dır; EA belleğe erişim süresine bağlı olduğu için tam sayı verilemez.

**4.** (derste sözlü, 01:42:00) `MOV AL, L1` (L1 bir etiket) bellekte kaç byte yer kaplar ve kaç clock cycle sürer?

> **Çözüm:** `MOV AL,LABEL` satırı `A0 PPQQ`'dur. `A0` bir byte, PP bir byte, QQ bir byte: toplam 3 byte. Süre 10 clock cycle'dır.

**5.** (derste sözlü, 01:38:50) `MOV DADDR,RW` biçimine uyan bir komut yazınız.

> **Çözüm (derste bir öğrenci verdi):** `MOV sayi2, AX` (bir taraf bellek, bir taraf register word).

**6.** (derste sözlü, 01:43:00) `MOV SR,DADDR` biçimine uyan bir komut yazınız.

> **Çözüm:** SR dört segment yazmacından (CS, DS, SS, ES) biridir. Derste `MOV CS, temp` cevabı verildi. CS'ye MOV ile yükleme pratikte kullanılmadığı için `MOV DS, temp` daha uygun bir örnektir (bkz. 9.1).

**7.** (derste sözlü, 01:48:52) `MOV sayi, DATA16` için 16 bitlik bir sayı söyleyiniz.

> **Çözüm:** Örneğin 1. 16 bitlik sayı büyük olmak zorunda değildir; 16 bite sığan her değer olur. Word tanımlı değişken için işaretsiz 0–65535, işaretli −32768..32767 aralığındadır.

**8.** (derste sözlü, 01:51:23) `MOV CL, 3` komutunda `10110ddd YY` kodundaki YY yerine ne yazılır? Komut kaç byte ve kaç clock cycle'dır?

> **Çözüm:** YY iki onaltılık veri hanesidir: `03`. Komut 2 byte'tır ve 4 clock cycle sürer.

**9.** (derste sözlü, 01:52:48) `MOV RBD,RBS` ve `MOV RWD,RWS` biçimlerine örnek veriniz.

> **Çözüm:** `MOV AH, AL` ve `MOV AX, DX`. İki tarafın boyutu aynı olmalıdır.

**10.** (ekrandan, 02:25:00) `XCHG AX,RW` ile `XCHG RW,RW` arasında ne fark vardır?

> **Çözüm:** İşlev aynıdır. `XCHG AX,RW` (`10010reg`) 1 byte ve 3 clock cycle; `XCHG RW,RW` (`87 11regreg`) 2 byte ve 4 clock cycle'dır. AX ilk operant olunca komut daha kısa ve hızlıdır.

**11.** (derste sözlü, 02:29:37) `MOV sayi, 3` diye bir komut yazılabilir mi?

> **Çözüm:** Evet; `MOV DADDR,DATA8` biçimidir (`C6 aa000bbb [DISP][DISP] YY`, `10+EA`).

**12.** (ekrandan, 02:35:00) `MOV BL,250`, `MOV AL,100`, `ADD BL,AL` çalışınca ne olur? Sonuç nasıl kurtarılır?

> **Çözüm:** $FAh + 64h = 15Eh$. BL = `5Eh` olur ve elde CF'ye gider (CF = 1). `MOV BH,0` ve `ADC BH,0` ile BH = 1 olur; BX = `015Eh` = 350. İşaretli yorumda $-6 + 100 = 94$ olduğu için OF = 0'dır.

**13.** (derste sözlü, 02:40:22; hoca öğrencilere bıraktı) İki 16 bitlik yazmaç toplanınca taşan elde nasıl saklanır?

> **Çözüm (derste verilmedi):** Byte örneğindeki fikir bir üst boyuta taşınır: sonucun yüksek word'ü için ikinci bir 16 bitlik yazmaç kullanılır ve elde ADC ile ona eklenir. Örneğin AX ile BX toplanacaksa:
>
> ```text
> MOV DX, 0
> ADD AX, BX     ; düşük word, taşarsa CF = 1
> ADC DX, 0      ; yüksek word: DX = 0 + 0 + CF
> ```
>
> Sonuç 32 bitlik `DX:AX` çiftinde olur. Örneğin `FFFFh + 0002h` için AX = `0001h`, DX = `0001h`, yani `DX:AX = 00010001h` = 65537.

**14.** (derste sözlü, 02:45:01; hoca öğrencilere bıraktı) `INC AX` ile `ADD AX, 1` arasında ne fark vardır?

> **Çözüm (derste verilmedi):** İkisi de AX'i 1 artırır, ama 8086'da `INC AX` tek byte'lık bir komuttur (`01000reg`) ve 2 clock cycle sürer. `ADD AX, 1` ise `ADD AX,DATA16` biçimiyle (`05 YYYY`) 3 byte ve 4 clock cycle'dır. Ayrıca INC CF'yi etkilemez, ADD etkiler. Bu yüzden döngü sayaçlarında INC/DEC tercih edilir, taşmanın CF ile izlenmesi gerekiyorsa ADD kullanılır.

**15.** (derste sözlü, 02:50:12; hoca öğrencilere bıraktı) Bir değişken INC yapılabilir mi? Byte yazmacı INC yapılabilir mi? INC AX ile daha mı hızlıdır?

> **Çözüm (derste verilmedi):** 8086 instruction set'inde üç biçim vardır: `INC RW` (1 byte, 2 cycle), `INC RB` (`FE 11000reg`, 2 byte, 3 cycle) ve `INC DADDR` (`FE`/`FF` ile, 2 byte artı DISP, `15+EA` cycle). Yani değişken ve byte yazmacı da artırılabilir. INC için AX'e özel bir kısa biçim yoktur; her 16 bitlik yazmaç aynı 1 byte'lık biçimi kullanır.

**16.** (derste sözlü, 02:47:00) DH = `01101110b` iken `NEG DH` sonrası DH ne olur?

> **Çözüm:** Birlere tümleyen `10010001b`, 1 eklenince `10010010b` = `92h`. Başlangıç değeri `6Eh`'dir; yeniden NEG yapılırsa `6Eh` olur.

**17.** (ekrandan, 02:55:00) AX = 3, BX = 5 iken `CMP AX, BX` sonrası AX, BX ve bayraklar ne olur?

> **Çözüm:** $3 - 5 = -2$ yalnız bayraklara yansır; AX = 3 ve BX = 5 kalır. Sonuç negatif olduğu için SF = 1, sıfır olmadığı için ZF = 0'dır. Ayrıca ödünç oluştuğu için CF = 1 olur (ara adım eklendi). Değerler eşit olsaydı ZF = 1 olurdu.

## Dersin Toparlaması

Dersin ilk bölümünde önceki haftanın konuları tamamlandı: segmentlerin yazmaç ikilileri (CS:IP, SS:SP/BP, DS ile SI/DI/BX), yığının LIFO çalışması ve SP'nin ikişer ikişer azalması, PSW'deki 9 bayrağın görevi, gerçek kip ile korumalı kip farkı ve bir komutun fetch, decode, operand fetch ve execute adımlarıyla çalıştırılması. Bu bölümde bazı bayrak tanımlarında (PF, AF, OF) ders sonrası düzeltmeler gerekti.

İkinci bölümde komutlara geçildi. Asıl kazanım instruction set tablosunun okunmasıdır: bir komutun hangi operant türleriyle yazılabildiği, object code'dan kaç byte tuttuğu ve kaç clock cycle sürdüğü bu tablodan çıkarılır. Veri aktarım komutlarından MOV, LEA, LDS, LES ve XCHG; aritmetik komutlardan ADD, ADC, SUB, SBB, INC, DEC, NEG ve CMP görüldü. Yazmaçla çalışmanın bellekle çalışmaktan çok daha hızlı olduğu ve akümülatörün ilk operant olduğu biçimlerin daha kısa ve hızlı olduğu vurgulandı. Sonraki derste çarpma ve bölme komutlarıyla (MUL, IMUL, DIV, IDIV) devam edilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
