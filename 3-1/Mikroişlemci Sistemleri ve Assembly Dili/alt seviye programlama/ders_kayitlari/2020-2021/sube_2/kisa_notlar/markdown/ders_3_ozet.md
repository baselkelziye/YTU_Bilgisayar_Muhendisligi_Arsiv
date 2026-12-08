# Ders 3 Çalışma Özeti: Çarpma ve Bölme, Dallanma, LOOP ve Mantıksal Komutlar

## Genel Konular

- Çarpma komutları: MUL ve IMUL
  - MUL tek operant alır; diğer çarpan gizli (örtük) operanttır.
  - Operant byte ise: $AX \leftarrow AL \times Op$ (ekrandan, 00:10:00).
  - Operant word ise: $DX:AX \leftarrow AX \times Op$; sonucun düşük anlamlı kısmı AX'te, yüksek anlamlı kısmı DX'te oluşur.
  - `MUL AX, BX` diye bir komut yoktur; iki sayıyı çarpmak için `MUL BX` yazılır.
  - IMUL işaretli sayılar için aynı şekilde çalışır.
- Bölme komutları: DIV ve IDIV
  - Operant byte ise: AX operanta bölünür, bölüm AL'de, kalan AH'de oluşur (ekrandan, 00:25:00).
  - Operant word ise: DX:AX operanta bölünür, bölüm AX'te, kalan DX'te oluşur.
  - Bölme tam sayı bölmesidir; kalan her zaman ayrı bir yazmaçta oluşur.
  - Sıfıra bölme "divide by zero" hatası üretir ve program kesilir.
  - IDIV işaretli bölmedir ve işaretsiz bölmeden yavaştır.
- Dallanma komutları
  - Programın akışını değiştirirler; dallanınca IP (instruction pointer) değişir.
  - Koşulsuz dallanma: JMP (C'deki goto'nun karşılığı).
  - Koşullu dallanma: öncesinde genellikle CMP ile bayraklar ayarlanır, sonra J ile başlayan komutla dallanılır.
  - Koşullu dallanma yukarı doğru 128, aşağı doğru 127 byte'lık alana zıplayabilir (ekrandan, 00:40:00).
- Koşullu dallanma komutlarının sınıflandırılması (ekrandan, 00:45:00)
  - Basit koşullu (tek bayrağa bakan): JZ/JE, JNZ/JNE, JS, JNS, JO, JNO, JP/JPE, JNP/JPO.
  - Birden fazla bayrağa bakan, işaretsiz sayılar için (Above/Below): JB/JNAE/JC, JA/JNBE, JAE/JNB/JNC, JBE/JNA.
  - Birden fazla bayrağa bakan, işaretli sayılar için (Greater/Less): JL/JNGE, JNL/JGE, JLE/JNG, JG/JNLE.
  - Aynı satırdaki komutlar aynı anlama gelir ve aynı makine koduna çevrilir.
- if yapısının Assembly karşılığı (üç örnek)
  - İki kolu dolu if: CMP, koşullu dallanma, else kolu, JMP ile sona atlama, etiketli true kolu.
  - Tek kolu boş if: boş kolun üzerinden zıplayıp dolu kolu yazmak yeterlidir.
- LOOP komutu
  - C'deki for döngüsünün karşılığıdır; tekrar sayısı CX'te tutulur.
  - Her LOOP'ta CX bir azaltılır; CX sıfır değilse etikete dallanılır, sıfırsa alttan devam edilir.
- LOOP örneği: $T = 1 + x + \frac{x^2}{2} + \dots + \frac{x^n}{n}$ hesabı ve Visual Studio'da satır içi Assembly ile çalıştırılması.
- while yapısıyla EBOB (A ile B'nin en büyük ortak böleni) örneği, XCHG ve mod (DIV'in kalanı) kullanımı.
- Bayraklarla ilgili komutlar: CLC, STC, CMC, CLD, STD, CLI, STI, LAHF, SAHF.
- Mantıksal komutlar: NOT, OR, AND, XOR, TEST.

## Hocanın Özellikle Vurguladığı Kısımlar

- Gizli operantlar ve DX'in durumu
  - Word çarpmada DX'in eski değeri kaybolur. DX'te korunması gereken bir değer varsa çarpmadan önce PUSH, sonra POP yapılmalıdır.
  - Word bölmede DX bölünenin yüksek anlamlı kısmıdır. Yalnız AX bölünecekse DX önceden sıfırlanmalıdır; yoksa yanlış (iki word'lük) bir sayı bölünür.
  - Bölme ve çarpmada AX/AL'deki eski değer kaybolur; sonradan gerekecekse yığına atılarak korunur.
- İşaretli/işaretsiz ayrımı problemin metninden çıkarılır
  - Yaş gibi negatif olamayacak değerlerde MUL/DIV ve Above/Below komutları, sıcaklık gibi negatif olabilecek değerlerde IMUL/IDIV ve Greater/Less komutları kullanılır.
  - IMUL ve IDIV daha yavaştır; işaretsiz sayılarda kullanmak hem yavaşlatır hem pozitif sayı aralığını yarıya indirir.
- Instruction set kullanımı
  - Bir komutun hangi operantlarla yazılabildiği, kaç byte tuttuğu, kaç clock cycle sürdüğü ve hangi bayrakları etkilediği instruction set'ten okunmalıdır.
  - Sınavda "şu komut hangi bayraklara bakar?" tarzı sorular sorulur (örneğin JNA).
- Gereksiz dallanma yazılmamalı
  - Koşul sağlanmazsa program bir alt satırdan devam eder. `JE L1` ardından `JNE L2` yazmak ya da hemen alttaki satıra JMP koymak gereksizdir.
  - Bir kol boşsa önce boş kolun üzerinden zıplanır, sonra dolu kolun işi yazılır; böylece 5 yerine 4 satır yazılır.
- Kod yazmadan önce akış diyagramı çizilir ve her değişken için hangi yazmacın kullanılacağı belirlenir.
- Verilen değer aralıkları (ör. 0-500, 1-5) yazmaç boyutunu, işaretli/işaretsiz komut seçimini ve taşma olup olmayacağını belirler.
- Değer sıfırlamanın birden fazla yolu vardır (`MOV AX,0`, `SUB AX,AX`, `XOR AX,AX`); hangisinin daha hızlı ve kısa olduğu instruction set'ten öğrenilmelidir.
- İlk operantın AX olduğu bazı komut biçimleri (ör. XCHG AX, reg) daha hızlı çalışır.

## Kısa Tekrar Notları

- `MUL op8`: $AX \leftarrow AL \times op$. `MUL op16`: $DX:AX \leftarrow AX \times op$.
- `DIV op8`: $AX / op$, bölüm AL, kalan AH. `DIV op16`: $DX:AX / op$, bölüm AX, kalan DX.
- Word bölmeden önce gerekiyorsa `MOV DX,0`.
- Bir sayının kalanı (mod) DIV sonrasında AH ya da DX'tedir.
- CMP iki operantı çıkarır, sonucu saklamaz, yalnız bayrakları günceller.
- İşaretsiz: Above/Below (JA, JB, JAE, JBE). İşaretli: Greater/Less (JG, JL, JGE, JLE).
- JE = JZ, JNE = JNZ; aynı satırdaki eş adlı komutlar aynı makine kodudur.
- Koşullu dallanma menzili: yukarı 128, aşağı 127 byte. Menzil yetmezse koşullu dallanmayla bir JMP'nin üzerine zıplanır, uzak hedefe JMP ile gidilir.
- LOOP: önce CX azaltılır, CX ≠ 0 ise dallanılır. Döngü sayısı döngüye girmeden hesaplanıp CX'e konur.
- Çevrim değişkeni döngü içinde koşula göre değişiyorsa yapı for değil while ile kurulmalıdır.
- Köşeli parantez içinde kullanılabilen yazmaçlar: SI, DI, BX.
- Bayrak komutları: CLC/STC/CMC (carry), CLD/STD (direction), CLI/STI (interrupt), LAHF/SAHF (bayraklar ↔ AH).
- NOT: birin tümleyeni. OR, AND, XOR: sonuç birinci operantta. TEST: AND gibi çalışır, sonucu yalnız bayraklara yazar.
- Assembly büyük/küçük harfe duyarlı değildir. Harfle başlayan onaltılık sayının başına 0 konur (`0FFh`).

## Detaylı Açıklamalar

### Çarpma

MUL komutu tek operant alır ve diğer çarpanı kendisi seçer. Operant byte boyutundaysa AL ile çarpılır ve sonuç AX'e yazılır. Örneğin `MOV AL,3`, `MOV DL,5`, `MUL DL` sonrasında AX = 15 olur ve AL'deki 3 kaybolur (ekrandan, 00:10:00). Operant word boyutundaysa AX ile çarpılır ve 32 bitlik sonuç DX:AX ikilisine yazılır. `MOV DX,17h`, `MOV AX,5`, `MOV BX,2`, `MUL BX` sonrasında BX = 2 kalır, AX = 10 olur ve DX = 0 olur. Yani DX'teki 17h kaybolur. Bu değer gerekiyorsa çarpmadan önce `PUSH DX`, sonra `POP DX` ile korunur. Push, DX'e değer atandıktan sonra ve MUL'den önce yapılmalıdır.

IMUL aynı şekilde çalışır ama sayıları işaretli kabul eder. Bir sayının işaretli olup olmadığı onaltılık gösteriminden değil, ikili karşılığının en anlamlı bitinden anlaşılır. `MOV AX,0FFFFh` ile `MOV BX,1000h` örneğinde işaretli olan AX'tir. Baştaki 0 yalnız harfle başlayan sayının değişken adıyla karışmaması için yazılır. Problemde değerler negatif olabiliyorsa (ör. bir şehirde ölçülen sıcaklıklar) IMUL, olamıyorsa (ör. yaş) MUL kullanılır.

### Bölme

DIV de tek operant alır. Operant byte ise AX operanta bölünür; bölüm AL'de, kalan AH'de oluşur. Operant word ise DX:AX operanta bölünür; bölüm AX'te, kalan DX'te oluşur (ekrandan, 00:25:00). Bölme sonrasında AX'in (ya da AH/AL'nin) eski değeri kaybolur. Önemli olan bölünenin değil operantın boyutudur; örneğin `0100h` (256) word boyutundadır. Hocanın word örneğinde `MOV CX,0100h`, `SUB DX,DX`, `MOV AX,1000h`, `DIV CX` ile 4096 / 256 = 16 bulunur; AX = 16, DX = 0 olur.

Bölünecek sayı iki word'lük bir değişkendeyse (ör. `1234ABCDh` gibi; yüksek word 1234h, düşük word ABCDh), düşük anlamlı word `MOV AX, WORD PTR sayi`, yüksek anlamlı word `MOV DX, WORD PTR sayi+2` ile alınır.

> **Ders sonrası not:** Hocanın byte bölme örneğinde (`MOV AH,11h`, `MOV AL,0AAh`, `MOV CL,2h`, `DIV CL`; ekrandan, 00:25:00) sonuç hesaplanmadı. AX = 11AAh = 4522 ve 4522 / 2 = 2261 = 8D5h olur. Bu değer AL'ye sığmadığı için 8086 büyük olasılıkla bölme taşması (divide overflow) kesmesi üretir. Byte bölmede bölümün 255'i aşmaması gerekir.

### Dallanma

CMP, birinci operanttan ikinciyi çıkarır, sonucu saklamaz, bayrakları günceller. Ardından gelen J ile başlayan komut bayraklara bakarak dallanır. Koşul sağlanmazsa program hemen alttaki satırdan devam eder. C'deki gibi süslü parantez ya da Python'daki gibi girinti yoktur. if yapısı tamamen dallanmalar ve etiketlerle kurulur. Etiketten sonra iki nokta konur.

İki kolu dolu if örneği (AX = 0 ise BX = 1, değilse BX = 2; her durumda sonunda CX = 5) şöyle yazılır (ekrandan, 01:00:00):

```text
      CMP AX, 0
      JE  L1
      MOV BX, 2
      JMP Son
L1:   MOV BX, 1
Son:  MOV CX, 5
```

False kolu boşsa (ekrandan, 01:05:00) `CMP AX,0`, `JNE A2`, `MOV BX,1`, `A2: MOV CX,5` yazmak yeterlidir. True kolu boşsa (ekrandan, 01:15:00) `CMP AX,0`, `JE Label1`, `MOV BX,1`, `Label1: MOV CX,5` yazılır.

> **Ders sonrası not:** Hoca JP/JPE için "çıkarma sonucunun çift olup olmadığına bakar" dedi. Parity bayrağı (PF) sonucun çift ya da tek sayı olmasını değil, sonucun düşük anlamlı byte'ındaki 1 bitlerinin sayısının çift olup olmadığını gösterir. Sayının çift olup olmadığı en düşük bitine bakılarak (ör. TEST ile) anlaşılır.

### LOOP ve örnekler

LOOP, CX'i bir azaltır; CX sıfır değilse etikete dallanır. 1'den 5'e kadar sayıların toplamı için `MOV toplam,0`, `MOV CX,5`, `MOV SI,1`, `L1: ADD toplam,SI`, `INC SI`, `LOOP L1` yazılır (ekrandan, 01:40:00). Adım 2 olsa da (`ADD SI,2`) CX'in değeri döngüden önce programcı tarafından hesaplanır.

$x \in [1,5]$, $n \in [1,6]$ için $T = 1 + x + \frac{x^2}{2} + \frac{x^3}{3} + \dots + \frac{x^n}{n}$ örneğinde n için CX, x için SI, T için BX, $x^k$ için AX, i için DI kullanıldı (ekrandan, 01:55:00 ve 02:05:00). T'nin en büyük değeri 3444 olduğu için 2 byte'lık bir yazmaç yeterlidir:

```text
      MOV CX, 6       ; n
      MOV SI, 5       ; x
      MOV BX, 1       ; T
      MOV AX, SI      ; xk = x
      MOV DI, 1       ; i
      MOV DX, 0
L1:   PUSH AX         ; xk korunur
      DIV  DI         ; AX = xk / i
      ADD  BX, AX     ; T = T + xk / i
      POP  AX
      MUL  SI         ; xk = xk * x
      INC  DI
      LOOP L1
```

Visual Studio'da satır içi Assembly ile çalıştırıldığında n = 6, x = 5 için 3444, n = 5 için 840 bulundu. Python ile tam sayı bölmeli hesap aynı sonuçları verdi.

EBOB örneğinde (A, B ∈ [0, 500], A → AX, B → BX, C → DX) A < B ise yerler XCHG ile değiştirilir, sonra kalan sıfır olana kadar bölünür (ekrandan, 02:40:00):

```text
      MOV AX, 4
      MOV BX, 32
      CMP AX, BX
      JAE L1
      XCHG AX, BX
L1:   MOV DX, 0
      DIV BX
      CMP DX, 0
      JE  L2
      MOV AX, BX
      MOV BX, DX
      JMP L1
L2:                 ; sonuç BX'te
```

Değerler negatif olamadığı için işaretsiz JAE kullanıldı. Örnekte sonuç BX = 4 olur.

### Bayrak ve mantıksal komutlar

CLC carry bayrağını sıfırlar, STC bir yapar, CMC tersine çevirir. CLD/STD direction bayrağını, CLI/STI interrupt bayrağını ayarlar. LAHF bayrakların bir kısmını AH'ye yükler, SAHF tersini yapar.

NOT birin tümleyenini alır: `MOV AX,00FFh`, `NOT AX` sonrasında AX = 0FF00h (ekrandan, 02:45:00). OR, AND ve XOR birinci operantla ikinci operant arasında bit bit işlem yapıp sonucu birinci operanta yazar. AL = 12h ile 80h için OR sonucu 92h, AND sonucu 0, XOR sonucu 92h olur (ekrandan, 02:50:00). TEST, AND ile aynı işlemi yapar ama sonucu operanta değil yalnız bayraklara yazar. Böylece operantın değeri kaybolmadan sonuca göre dallanılabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
