# Ders 6 Çalışma Özeti: Adresleme Kipleri ve Sözde Komutlar

## Genel Konular

- 8086 adresleme kipleri
  - Dersin ilk yarısında 8086'nın sekiz adresleme kipinden altısı işlenir: immediate, yazmaç (register), doğrudan (direct), yazmaç dolaylı (register indirect), baz göreli (base relative) ve doğrudan indisli (direct index).
  - Katar (string) adresleme önceki derste MOVSB, SCASB, CMPSB gibi komutlarla görüldüğü için, port adresleme de mikroişlemci dersinde ayrıntılı işleneceği için geçilir.
- Bellekte word yerleşimi
  - Bir word iki byte'tan oluşur: yüksek anlamlı byte yüksek adrese, düşük anlamlı byte düşük adrese yazılır.
  - Bellek çiziminde adreslerin yukarı mı aşağı mı arttığına bakılmalıdır.
- Dizi erişimi ve dizinin tipi
  - İndis yazmacı, dizinin eleman boyutu kadar artırılır: DB dizide 1, DW dizide 2, DD dizide 4.
- İki çözümlü örnek
  - İki byte dizinin elemanlarını farklı adresleme kipleriyle takas etmek (XCHG).
  - Word dizisi ile byte dizisini art arda üçüncü bir word dizisine kopyalamak (CBW ile genişletme).
- Assembly programının derlenmesi ve çalıştırılması
  - .asm dosyası assembler'dan geçer, .obj ve .lst oluşur. Linker .exe ve .map üretir. Exe2Com ile .com elde edilebilir. Debugger ile mantıksal hatalar aranır (ekrandan, 01:30:00).
- Sözde (pseudo) komutlar
  - SEGMENT/ENDS ve seçenekleri (hizalama, birleştirme, sınıf), ASSUME, DB/DW/DD/DQ/DT, DUP, PTR, LABEL, PROC/ENDP, OFFSET, SEG, END, LENGTH, TYPE, SIZE.
- EXE tipi ilk tam program
  - Kenar uzunlukları verilen üçgenin tipini (eşkenar, ikizkenar, çeşitkenar) bulan program: önce akış diyagramı, sonra veri, yığın ve kod kesimleriyle tam kod yazılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Word yerleşim kuralı
  - Yüksek adresteki byte yüksek anlamlı kısma, düşük adresteki byte düşük anlamlı kısma gelir. Sınavda adresler ters yönde artan çizimlerle sorulabilir. Alışkanlıkla "üstteki byte yüksek anlamlıdır" demek hataya götürür.
- Köşeli parantez içinde kullanılabilecek yazmaçlar
  - Hoca köşeli parantez içinde yalnız BX, SI ve DI kullanılabileceğini söyledi. BH gibi 8 bitlik yazmaç olmaz, adres bir word olmalıdır.
  - Ders sonrası not: Hoca yalnız BX, SI ve DI dedi. 8086'da büyük olasılıkla BP de köşeli parantez içinde kullanılabilir; [BP] varsayılan olarak SS kesimine göre adresler.
- İki tarafı bellek olan komut yoktur
  - `MOV d3[BX],[DI]`, `XCHG [DI],d1[SI]`, `CMP a,b` gibi DADDR,DADDR biçimli komutlar komut kümesinde yoktur. Değerlerden biri önce bir yazmaca alınır.
- Dizi tipine göre artırma
  - Word dizide indisi 1 artırmak, iki ayrı elemanın birer byte'ını birleştiren anlamsız bir word okur. Word dizide 2 artırılmalıdır.
- Yanlış kullanımlar
  - `XOR SI,SI` ardından `MOV AL,[SI]` dizinin değil belleğin 0 adresindeki byte'ı okur.
  - `LEA DI,dizi` ardından `MOV AL,dizi[DI]` dizinin adresini iki kez ekler.
- Genişletme için özel komut
  - Byte değeri word'e taşırken bu iş için tasarlanmış CBW komutu kullanılmalıdır. Kodu okuyan kişi amacı hemen anlar.
- DUP ile tanımlanan dizinin boyutu
  - DUP'un önündeki sayı tekrar sayısı, parantez içindeki değer ilk değerdir. `3 DUP(4 DUP(8))` 12 byte'tır, 3·4·8 değildir. Bu soru sınavda sık sorulur.
- Tanımda sayının yazılışı
  - Harfle başlayan onaltılık sayının başına 0 konur (0ABCDh), yoksa derleyici onu değişken adı sanar. Sonek: ikilik B, onaltılık H, sekizlik O; soneksiz sayı onluktur.

## Kısa Tekrar Notları

- Immediate: yazmaca ya da değişkene sabit atanır (`MOV reg,data`, `MOV mem,data`).
- Yazmaç adresleme: iki taraf da yazmaçtır (`MOV DS,AX`, `MOV DL,CH`).
- Doğrudan adresleme: değişken adıyla erişilir (`MOV AX,sayi`).
- Yazmaç dolaylı: `LEA SI,sayi` ya da `MOV DI,OFFSET sayi` sonra `MOV AX,[SI]`.
- Baz göreli: `MOV AL,[BX+4]`, `MOV AX,[BX+5]`.
- Doğrudan indisli: `MOV AL,dizi[SI]`; dizinin tipi çok önemlidir.
- Hedef byte ise bir byte, word ise iki byte okunur.
- Word değişkenden byte okumak ya da byte değişkenden word okumak için `BYTE PTR` / `WORD PTR` ile tip dönüşümü yapılır.
- Sözde komutların makine kodu yoktur, bayrakları etkilemez, debug ortamında görünmez, derleyici tarafından anlamlandırılır.
- Hizalama: BYTE /1, WORD /2, PARA /16, PAGE /256 sınırından başlatır.
- Birleştirme: PUBLIC (art arda), COMMON (üst üste), STACK (LIFO), AT (verilen fiziksel adres).
- EXE programında üç kesim (kod, veri, yığın) vardır; COM programında tek kesim vardır.
- DB/DW/DD/DQ/DT: 1/2/4/8/10 byte.
- `?` ilk değerin önemsiz olduğunu gösterir.
- LENGTH: DUP önündeki sayı. TYPE: eleman boyutu. SIZE: LENGTH·TYPE.
- PROC NEAR için RET, PROC FAR için RETF.
- `END ana`: program bu yordamdan başlar.

## Detaylı Açıklamalar

**Adresleme kipleri.** Immediate adreslemede bir yazmaca ya da değişkene doğrudan sayısal değer atanır. Yazmaç adreslemede iki operand da yazmaçtır; örneğin `MOV DS,AX` iki 16 bitlik, `MOV DL,CH` iki 8 bitlik yazmaç kullanır (ekrandan, 00:10:00). Doğrudan adreslemede operand bir değişkendir. Byte düzenli bir bellekte `sayi` 0002h adresini gösteriyorsa `MOV AX,sayi` 0002h ve 0003h adreslerindeki iki byte'ı alır, 0003h'teki byte AH'ye, 0002h'deki byte AL'ye yazılır. Altyazıya göre sonuç AX = 2F00h'dir. <!-- BELİRSİZ: doğrudan adresleme slaytındaki bellek değerleri karede görülmedi, AX = 2F00h altyazıdan alındı. --> `MOV AL,sayi` ise yalnız 0002h'deki byte'ı alır.

**Yazmaç dolaylı adresleme.** Bellekte 0002h: 13h, 0003h: 4Ah olsun ve `sayi` 0002h'yi göstersin. `LEA SI,sayi` SI'ya 0002h yazar. `MOV AX,[SI]` SI'nın gösterdiği yerden bir word okur: AX = 4A13h. Hedef AL olsaydı yalnız 13h okunurdu (ekrandan, 00:15:00). Aynı iş `MOV DI,OFFSET sayi` ile de yapılır; slayttaki 0003h değeri bir yazım hatasıydı ve hoca düzeltti, DI = 0002h olur.

**Baz göreli adresleme.** `msg DB 'ASSEMBLY'` 0010h adresinden başlayarak 41h, 53h, 53h, 45h, 4Dh, 42h, 4Ch, 59h byte'ları olarak yerleşir. `LEA BX,msg` ile BX = 0010h olur. `MOV AL,[BX+4]` 0014h'teki 4Dh'yi, `MOV AX,[BX+5]` 0015h ve 0016h'yı birleştirerek AX = 4C42h'yi verir (ekrandan, 00:20:00).

**Doğrudan indisli adresleme.** Yüksek seviyeli dillerdeki dizi erişimine benzer. Aradaki fark şudur: C ya da Python'da indis 1 artınca bir sonraki elemana geçilir; assembly'de ise artış miktarı programcıya bırakılmıştır. `dizi DB 41h,53h,53h,45h,4Dh,42h,4Ch,59h` için `XOR SI,SI`, `MOV AL,dizi[SI]` ile AL = 41h olur; `INC SI` sonrasında AL = 53h olur. Aynı byte'lar `dizi2 DW 5341h,4553h,424Dh,594Ch` olarak tanımlandığında `MOV AX,dizi2[SI]` ile AX = 5341h olur. Ardından `INC SI` ile yalnız 1 artırılırsa AX = 5353h okunur. Bu değer dizinin hiçbir elemanı değildir; word dizide `ADD SI,2` gerekir (ekrandan, 00:25:00). Word dizisinden tek byte okumak için `MOV AL,BYTE PTR dizi2[SI]` yazılır.

**Örnek: iki dizinin takası.** d1 ve d2 byte tanımlı, n elemanlıdır. d1'e SI indisiyle, d2'ye LEA ile alınan adres üzerinden erişilir (ekrandan, 00:40:00):

```text
        MOV  CX, n
        XOR  SI, SI          ; d1 için indis = 0
        LEA  DI, d2          ; DI = d2'nin adresi (ör. 1FA2h)
DON:    MOV  AL, d1[SI]
        XCHG AL, [DI]
        MOV  d1[SI], AL
        INC  DI
        INC  SI
        LOOP DON
```

`XCHG [DI],d1[SI]` yazılamaz, çünkü iki tarafı bellek olan XCHG yoktur. Hoca akümülatörün (AL/AX) bu tür komutlarda daha hızlı çalıştığını söyledi.

- Ders sonrası not: Komut kümesinde ayrı ve kısa kodlanmış XCHG biçimi büyük olasılıkla yalnız `XCHG AX,reg16` içindir. `XCHG AL,[DI]` için akümülatöre özel bir kodlama yoktur.

**Örnek: word ve byte dizisini birleştirme.** A şirketi çalışanlarının doğum yılları d1'de, B şirketi çalışanlarının yaşları d2'de tutulur. Önce a1 kişinin, sonra b1 kişinin bilgisi a1+b1 boyutlu d3 dizisine aktarılır (ekrandan, 00:45:00). Doğum yılları 255'ten büyük olduğu için d1 word, yaşlar 0-255 arasında olduğu için d2 byte tanımlanır. d3 ise word olur. Kod (ekrandan, 01:20:00):

```text
        LEA  DI, d1
        LEA  SI, d2
        XOR  BX, BX
        MOV  CX, a1
L1:     MOV  AX, [DI]
        MOV  d3[BX], AX
        ADD  DI, 2
        ADD  BX, 2
        LOOP L1
        MOV  CX, b1
L2:     MOV  AL, [SI]
        CBW
        MOV  d3[BX], AX
        ADD  BX, 2
        INC  SI
        LOOP L2
```

L1 etiketi `MOV CX,a1` satırına değil, sonraki satıra konur; aksi halde CX her turda yeniden yüklenir. Bu yanlışı bir öğrenci fark etti. `MOV d3[BX],[DI]` yazılamaz; değer önce AX'e alınır. Byte değeri word diziye yazmak için AL'nin AX'e genişletilmesi gerekir. Bir öğrencinin önerdiği `XOR AH,AH` de iş görür, ancak hoca genişletme için özel tasarlanmış CBW'yi önerdi.

- Ders sonrası not: CBW işaret genişletmesi yapar; AL'nin en anlamlı biti 1 ise AH = FFh olur. Yaşlar işaretsiz değerler olduğundan 128-255 aralığında CBW yanlış (negatif) bir word üretir. İşaretsiz değerler için büyük olasılıkla `XOR AH,AH` (sıfırla genişletme) doğrudur. 0-127 aralığında iki yöntem aynı sonucu verir.

**İşaret genişletme.** 4 bitlik 1011 sayısı işaretli olarak -5'tir. Bunu 8 bite taşırken en anlamlı bit bütün yeni bitlere kopyalanır: 1111 1011 yine -5'tir. Yalnız en üst bit 1 yapılırsa 1000 1011 elde edilir. Bunun iki'ye tümleyeni 0111 0101 = 75h olduğundan değer -75h (-117) olur (ekrandan, 01:25:00). Aynı bit dizisi işaretsiz yorumlanırsa 1011 = 11'dir. Hangi yorumun geçerli olduğu kullanılan komutlara bağlıdır: işaretli karşılaştırmada greater/less, işaretsiz karşılaştırmada above/below komutları kullanılır.

**Derleme süreci.** Program metin düzenleyicide Dene.asm olarak yazılır. Assembler Dene.obj ve Dene.lst üretir, linker Dene.exe ve Dene.map üretir. COM programı için Exe2Com ile Dene.com elde edilir. Her aşamada hata çıkarsa .asm dosyasına dönülür. Başarılı derleme yalnız sözdizimi hatası olmadığını gösterir, mantıksal hatalar debugger ile aranır (ekrandan, 01:30:00). Birden çok dosya ayrı ayrı nesne koduna çevrilip tek bir linker adımıyla tek bir çalıştırılabilir dosyaya bağlanabilir.

**Sözde komutlar.** Komut kümesinde yer almazlar, makine kodu karşılıkları yoktur ve bayrakları etkilemezler. Debug ortamında görünmezler; .lst dosyasında programın kesim düzeni görülür. Veri tanımlamada kullanılırlar ve derleyici tarafından anlamlandırılırlar (ekrandan, 01:35:00). C'den bir benzetme: `if` bir komut (mnemonic) gibi, `int` ise bir sözde komut gibi düşünülebilir.

**SEGMENT/ENDS.** `kesim_ismi SEGMENT {seçenekler}` ... `kesim_ismi ENDS` biçimindedir (ekrandan, 01:45:00). Kod, veri ve yığın kesimlerinin hepsi bellektedir. Seçenekler:

- Hizalama tipi: Kesimin hangi sınırdan başlayacağını belirler. Önceki kesim 1234h'te bitiyorsa yeni kesim BYTE ile 1235h'ten, WORD ile 1236h'den, PARA ile 1240h'ten başlar; arada kalan byte'lar boş kalır (ekrandan, 01:40:00). PAGE 256'nın katından başlatır, yani adresin son iki onaltılık hanesi 00 olur.
- Birleştirme tipi: Link sonrasında aynı isimli kesimleri birleştirir. Örneğin 256 byte ve 112 byte tutan iki kod kesimi tek bir 64 KB kesime sığdırılabilir. PUBLIC art arda ekler, COMMON üst üste yazar, STACK LIFO düzeninde çalışır, AT verilen fiziksel adresten başlatır (8086'da fiziksel adres 20 bittir).
- Sınıf tipi: Tırnak içinde serbestçe verilen bir addır (`'veri'`, `'kod'`). PUBLIC kesimlerin link sırasında peş peşe gelmesini sağlar.

**ASSUME.** Tanımlanan kesim adlarını CS, DS, SS yazmaçlarıyla eşleştirir: `ASSUME SS:stacksg, DS:datasg, CS:codesg`. EXE tipi programda üç ayrı kesim vardır. COM tipi programda tek kesim vardır: `ASSUME SS:mysg, CS:mysg, DS:mysg` (ekrandan, 01:50:00). Hoca EXE'nin executable, COM'un compact (küçük program) anlamına geldiğini söyledi.

- Ders sonrası not: .COM uzantısının adı büyük olasılıkla "command" sözcüğünden gelir; "compact" açıklaması büyük olasılıkla bir hatırlatma amaçlıdır. Küçük program olma özelliği (tek kesim, en fazla 64 KB) doğrudur.

**Veri tanımları.** `sayi1 DB 25`, `sayi2 DB 1Eh`, `sayi3 DB ?` (ilk değer önemsiz), `sayi4 DB 1, 2, 3Fh, 0A4h, 5` (beş elemanlı dizi), `strb DB 'Assembly Dersi'` (her karakteri bir byte olan dizi) (ekrandan, 01:50:00). DW 2, DD 4, DQ 8, DT 10 byte'lık değer tanımlar.

- `sayiW1 DW 0ABCDh` 0252h'yi gösteriyorsa ve adresler aşağı doğru artıyorsa 0252h: CDh, 0253h: ABh olur; 0251h'deki değer önemsizdir (ekrandan, 01:55:00).
- `diziW DW 5, 10, 20` 0511h'den başlıyorsa 0511h: 05, 0512h: 00, 0513h: 0A, 0514h: 00, 0515h: 14, 0516h: 00 olur (ekrandan, 02:00:00). Üst byte'lar boş bırakılmaz, 00 yazılır; aksi halde oradaki eski değer kullanılır.

**DUP.** `Dizib2 DB 15 DUP(0)` 15 elemanlı ve her elemanı 0 olan bir byte dizisidir. `Mb1 DB 3 DUP(4 DUP(8))` her elemanı 8 olan 3x4'lük bir byte matrisidir (12 byte). `Diziw DW 10 DUP(?)` 20 byte yer kaplar (ekrandan, 02:10:00).

**PTR.** Tip dönüşümü (casting) içindir. `sayiw DW 3545h` 0000h'de (0000h: 45h, 0001h: 35h), `sayib DB 15h` 0002h'de, 0003h'te 25h vardır. Bu durumda `MOV AX,WORD PTR sayib` ile AX = 2515h, `MOV AH,BYTE PTR sayiw` ile AH = 45h, `MOV AL,BYTE PTR sayiw+1` ile AL = 35h olur (ekrandan, 02:10:00).

**LABEL.** Var olan değişkenlerin üstüne yazılıp onlara başka bir tiple erişim sağlayan etikettir. Altyazıya göre örnek şudur: `yeniB LABEL BYTE` ile `sayiW DW 2535h` birlikte, `yeniW LABEL WORD` ile `sayiB DB 45h`, `sayiBC DB 55h` birlikte tanımlanır. Bu durumda `MOV BL,yeniB` ile BL = 35h, `MOV AX,yeniW` ile AX = 5545h olur. <!-- BELİRSİZ: LABEL slaytı karede görülmedi; değişken adları ve değerler altyazıdan alındı. --> Etiketin altındaki değişkenler data kesiminde tanımlı olmalıdır. Assembly büyük/küçük harf ayırmaz.

**PROC/ENDP, OFFSET, SEG, END.** `yordam_ismi PROC {NEAR/FAR}` ... `RET/RETF` ... `yordam_ismi ENDP`. Aynı kesimde çağrılan yordam NEAR, kesimler arası çağrılan FAR olur. Derleyiciler FAR yordamdaki RET'i RETF'e çevirir (ekrandan, 02:25:00). `MOV AX,OFFSET Tablo` LEA ile aynı işi görür; Tablo 0713h'de ise AX = 0713h olur. `MOV ES,SEG sayiw` değişkenin bulunduğu veri kesiminin değerini, `MOV AX,SEG AramaProc` yordamın bulunduğu kod kesiminin değerini verir. `END baslangic_noktasi` programın son satırıdır ve çalışmanın hangi yordamdan başlayacağını belirtir (ekrandan, 02:30:00).

**LENGTH, TYPE, SIZE.** `tablo DW 15 DUP(?)` için LENGTH tablo = 15 (000Fh) olur, yani DUP'un önündeki sayı. TYPE tablo = 2 olur, yani eleman boyutu (sizeof gibi); DD tanımlı bir değişken için 4 olur. SIZE = LENGTH·TYPE'tır; `DW 20 DUP(?)` için 40 = 0028h olur.

**Üçgen tipi programı.** a, b, c kenarları için tip = 1 eşkenar, 2 ikizkenar, 3 çeşitkenar olarak bulunur. Akış: a == b ise a == c kontrol edilir; doğruysa tip = 1, değilse tip = 2 olur. a ≠ b ise b == c kontrol edilir; doğruysa tip = 2 olur. Değilse a == c kontrol edilir; doğruysa tip = 2, değilse tip = 3 olur (ekrandan, 02:50:00).

```text
datasg  SEGMENT PARA 'veri'
tip     DB ?
a       DB 12
b       DB 13
c       DB 12
datasg  ENDS
stacksg SEGMENT PARA STACK 's'
        DW 15 DUP(?)
stacksg ENDS
codesg  SEGMENT PARA 'kod'
        ASSUME CS:codesg, DS:datasg, SS:stacksg
ANA     PROC FAR
        PUSH DS
        XOR  AX, AX
        PUSH AX
        MOV  AX, datasg
        MOV  DS, AX
        MOV  AL, a
        MOV  BL, b
        MOV  CL, c
        CMP  AL, BL
        JE   J1
        CMP  BL, CL
        JE   J2
        CMP  AL, CL
        JE   J2
        MOV  tip, 3
        JMP  JSON
J1:     CMP  AL, CL
        JNE  J2
        MOV  tip, 1
        JMP  JSON
J2:     MOV  tip, 2
JSON:   RETF
ANA     ENDP
codesg  ENDS
        END ANA
```

PUSH DS ile başlayıp MOV DS,AX ile biten beş satır her EXE programında yazılması gereken standart satırlardır; anlamları sonraki derste açıklanacaktır. Karşılaştırmada iki taraf birden bellek olamadığı için kenarlar önce AL, BL, CL yazmaçlarına alınır. Yığın kesiminin boyutu DUP önündeki sayıyla verilir; kesmeler de yığını kullandığı için kullanıcıya bundan daha az yer kalır. Yığın düzeni her zaman word'dür: `DD 10 DUP(?)` ile `DW 20 DUP(?)` aynı boyutta yer ayırır. Segmentin hizalama tipi (PARA, WORD, BYTE, PAGE) bu programın akışını etkilemez, yalnız kesimler arasındaki boşluğu belirler.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
