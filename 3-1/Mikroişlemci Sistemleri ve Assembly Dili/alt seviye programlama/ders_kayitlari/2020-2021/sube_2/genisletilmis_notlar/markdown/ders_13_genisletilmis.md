# Ders 13 Genişletilmiş Notu: Kesim Birleştirme (Ortak Kod Kesimi) ve MAP Dosyası

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kesmeler ve bölme üzerine tekrar soruları
- 2. Kesim birleştirme: amaç ve koşullar
- 3. Örnek 1: Word dizide byte bir değeri sayan program (SAYAC)
- 4. MAP dosyası ve hizalama tipleri
- 5. Kod kesimlerinin birleştirilmesi ve programın çalıştırılması
- 6. Örnek 2: 1 bitlerini sayıp bölen program (SAYveBOL)
- 7. RCR hatasının DEBUG ile bulunması
- 8. Son sorular: MOV ile kesim yazmacı, ROL/ROR
- Örnek Sorular
- Dersin Toparlaması

## 1. Kesmeler ve bölme üzerine tekrar soruları

### 1.1 Kesmelerin öncelikleri ve iç içe kesmeler

Ders, önceki haftanın kesme konusuyla ilgili sorularla başladı.

**Soru:** Bir program hiç kesilmeyecek biçimde ayarlanırsa kritik işler (örneğin saat güncelleme) yine programı durdurur mu? Bir kesme hizmet programı da kesme alabilir mi?

**Cevap:** Kesmeler bir öncelik sıralamasına göre çalışır. "Programım kesme almasın" isteği de bu sıralamada bir yere karşılık gelir. Bu istek örneğin 5. sıraya karşılık geliyorsa 5. ve sonrasındaki kesmeler alınmaz, ondan daha öncelikli olanlar yine alınır. Hoca, belleğin yerinden sökülmesini donanım kesmesine örnek verdi: böyle bir durumda program ya da saat sayımı sürdürülemez, bu yüzden sıralama önemlidir. Sıralamanın başında sıfıra bölme kesmesinin geldiği hatırlatıldı. Bir kesme hizmet programı da kendisinden daha öncelikli bir kesme gelirse kesilir. Mavi ekranın her şeyi keserek gelmesi buna örnek verildi.

**Soru:** Kesme yığına değer yazıyor. Bizim tanımladığımız yığın buna yetmeyebilir mi, bunu nasıl öngörebiliriz?

**Cevap:** Kesme de başlı başına bir programdır: kod kesimi, veri kesimi ve yığın kullanımı olan, EXE tipi bir program gibidir. Kesme hizmet programları yazılmış, optimize edilmiş, belleğe yerleşik (resident) olarak konmuş ve boyutu byte olarak bilinen programlardır. Kesme aldığında değerleri kendi yığın kullanımıyla yazar.

### 1.2 Bölmede DX'in rolü

**Soru:** Word bölmede DX sıfır değilse bölmeye katılıyor. Büyük bir sayı DX:AX içindeyken 1'e bölünürse sonucun aynen kalması beklenir, ama kalan DX'e, bölüm AX'e yazılacağı için eksik bir sonuç çıkıyor. Bu dilin bir hatası mı?

**Cevap:** Hoca, komutların nasıl çalıştığının tek tek anlatılmasının sebebinin bu olduğunu söyledi: bütün kontrol programcıdadır. Fiziksel adres hesabında iki kesimin aynı yeri göstermesi gibi, bu tür sınırları da programcı düşünmelidir. Hoca, AX'te bölümün düşük anlamlı kısmının kalacağını söyledi. Double word bir sayıyı küçük bir sayıya bölüp yine double word bir sonuç elde etmek için ayrı bir algoritma kurulması gerekir.

> **Ders sonrası not:** Hoca bölümün düşük anlamlı kısmının AX'te kalacağını söyledi. Doğrusu: 8086'da `DIV`/`IDIV` sonucunda bölüm AX'e sığmıyorsa (örneğin DX sıfırdan farklıyken 1'e bölmede) işlemci sonucu yazmaz, tip 0 kesmesi (bölme hatası) oluşur. Bu yüzden böyle bir bölme, sayı parçalara ayrılarak iki ayrı bölmeyle yapılmalıdır.

> **Ek bilgi (derste anlatılmadı):** Double word bir sayıyı word bir sayıya bölüp double word bölüm elde etmek için önce yüksek word (DX'i sıfırlayıp) bölünür; bölüm yüksek sonuç olur, kalan DX'te kalır. Sonra düşük word AX'e konup ikinci bölme yapılır; bu bölüm düşük sonuçtur. Kalan ilk bölmeden geldiği için ikinci bölmenin bölümü her zaman AX'e sığar.

Hoca aynı sorunun çarpmada da olduğunu söyledi. Sınavdan önce iki tane 64 bitlik sayıyı çarpıp 128 bitlik sonucu elde eden bir program yazmayı alıştırma olarak önerdi (16 bitlik yazmaçlarla her sayı dört yazmaç tutar). Yüksek seviyeli dillerde bir değerin `int`'e sığıp sığmadığı nadiren düşünülür; taşma hata vermez, yalnız yanlış sonuç üretir. Assembly'de bu sınırları programcı düşünmek zorundadır.

## 2. Kesim birleştirme: amaç ve koşullar

Önceki derslerde alt yordamlar arası parametre aktarımı yığınla ve ortak veri kesimiyle yapılmıştı. Bu derste veri kesimi dışındaki kesimlerin, özellikle kod kesiminin ortak kullanımı ele alındı. Ayrı kaynak dosyalarda yazılan yordamların kod kesimleri bağlayıcı (linker) tarafından tek bir kesimde birleştirilebilir. Bunu sağlayan, kesim tanımındaki anahtar sözcüklerdir.

Derste gösterilen koşullar:

- Kesim adları aynı olmalı.
- Sınıf (class) adları aynı olmalı.
- Kesimler `PUBLIC` birleştirme tipiyle tanımlanmalı.

Hoca hizalama tipinin de (alignment) yerleşimde önemli olduğunu söyledi ve bunu MAP dosyası üzerinde gösterdi.

> **Ek bilgi (derste anlatılmadı):** Kesim tanımının genel biçimi `ad SEGMENT [hizalama] [birleştirme] ['sınıf']` şeklindedir. Hizalama `BYTE`, `WORD`, `PARA`, `PAGE`; birleştirme `PUBLIC`, `STACK`, `COMMON` gibi değerler alır. Bir dosyada tanımlanıp başka dosyadan çağrılan yordam tanımlandığı dosyada `PUBLIC ad`, çağıran dosyada `EXTRN ad:FAR` ile bildirilir.

## 3. Örnek 1: Word dizide byte bir değeri sayan program (SAYAC)

### 3.1 Soru ve akış diyagramı

Ekrandaki soru (ekrandan, 00:35:00): 300 elemanlı word tanımlı bir dizi içinde, verilen byte tanımlı bir değerin kaç kere geçtiğini bulan EXE tipi program yazılacaktır. Dizinin adresini, eleman sayısını ve aranan sayıyı ANA yordam yığına atacak ve SAY isimli yardımcı yordamı çağıracaktır. Yardımcı yordam sonucu AX üzerinden döndürecektir. Not: her iki yordamın kodu aynı kod kesiminde bulunmalıdır.

Akış diyagramı (ekrandan, 00:35:00) metin olarak:

```text
Ana yordam:
  START -> n, aranan, dizi[n] (tanımlı değişkenler)
        -> SAY(n, aranan, dizi) -> sonuc
        -> sonuc yazdır -> STOP

SAY yordamı:
  say = 0
  i = 0'dan n-1'e kadar, 1'er artarak (sayaç CX)
    aranan == dizi[i] ?  (aranan BX'te, dizi[i] = [DI])
      evet: say++ (AX)
  döngü bitince: return say -> STOP
```

Hoca derste dizinin 300 elemanını yazmak yerine 11 elemanlı bir dizi kullandı. Sınavda `dizi DW 300 DUP(?)` gibi bir tanım yazmanın yeterli olacağını söyledi. Sonuç değişkeni word tanımlandı, çünkü 300 elemanın hepsi aranan değer olabilir; sonuç 300'ü tutabilmelidir.

### 3.2 Ana yordam

Ana yordamın son hali (ekrandan, 01:05:00):

```asm
        EXTRN SAYAC: FAR
myss    SEGMENT PARA STACK 's'
        DW 20 DUP(?)
myss    ENDS
myds    SEGMENT PARA 'd'
dizi    DW 12, 12, 12, 12, 12, 12, 13, 14, 15, 16, 17
n       DW 11
aranan  DB 12
sonuc   DW ?
myds    ENDS
mycs    SEGMENT PARA PUBLIC 'code'
        ASSUME CS:mycs, DS:myds, SS:myss
MAIN    PROC FAR
        PUSH DS
        XOR AX, AX
        PUSH AX
        MOV AX, myds
        MOV DS, AX

        MOV AL, aranan
        CBW
        PUSH AX
        LEA AX, dizi
        PUSH AX
        PUSH n

        CALL SAYAC

        MOV sonuc, AX

        RETF
MAIN    ENDP
mycs    ENDS
        END MAIN
```

Parametreler yığına herhangi bir sırada atılabilir. Önemli olan, yardımcı yordamda yığından alırken bu sırayı bilmektir.

**Soru:** Aranan değer doğrudan `PUSH aranan` ile atılamaz mı? Byte, word'den küçük olduğu için yığına sığar.

**Cevap:** Hayır. Yığın word ile çalışır; byte tanımlı bir değişken doğrudan `PUSH` edilemez, hata oluşur. Değer önce AL'ye alınır ve word boyutuna getirilir. Bunun için `XOR AX, AX` ile AH sıfırlanıp AL'ye yükleme yapılabilir ya da `CBW` kullanılabilir. Hoca, `CBW`'nin AL'yi AX'e işaretini koruyarak genişlettiğini, sayı negatif olsa bile doğru sonuç vereceğini söyleyip `CBW`'yi tercih etti.

Dizinin bütün elemanlarını yığına atmak makul değildir (300 eleman için yığın o kadar büyük tanımlanmalıdır). Bu yüzden dizinin adresi `LEA` ile alınıp yığına atılır. Eleman sayısı bir değişken olduğu için doğrudan `PUSH n` ile atılabilir.

### 3.3 Yığın hesabı ve SAYAC yordamı

`CALL SAYAC` far bir çağrı olduğu için yığına önce CS, sonra IP (offset) atılır. Yordamda döngü için CX, dizi indisi için DI, karşılaştırmada aranan değeri tutmak için BX ve parametre erişimi için BP kullanılır; bunların hepsi yığında saklanır. AX sonuç döndürdüğü için saklanmaz: çağıran taraf AX'in değişeceğini bilir. Aranan değerin bir yazmaçta durması gerekir, çünkü `CMP` komutunda iki işlenen birden bellek adresi olamaz; dizi elemanına `[DI]` ile bellekten erişilir.

Yığının dolu hali (üstten alta, BP = SP olduktan sonra):

| BP'ye göre uzaklık | İçerik |
|---|---|
| +0 | BP |
| +2 | DI |
| +4 | BX |
| +6 | CX |
| +8 | IP (offset) |
| +10 | CS |
| +12 | n |
| +14 | dizinin adresi |
| +16 | aranan |
| +18 | 0 (AX) |
| +20 | DS |

Yığında en çok 11 word, yani 22 byte bulunur.

SAYAC yordamının ilk hali (ekrandan, 00:40:00; birleştirme için kesim adı ve sınıfı sonradan değiştirildi):

```asm
        PUBLIC SAYAC
mycs1   SEGMENT PARA PUBLIC 'code2'
        ASSUME CS:mycs1
SAYAC   PROC FAR
        PUSH CX
        PUSH BX
        PUSH DI
        PUSH BP

        MOV BP, SP
        MOV CX, [BP+12]
        MOV DI, [BP+14]
        MOV BX, [BP+16]

        XOR AX, AX
L1:     CMP BX, [DI]
        JNE atla
        INC AX
atla:   ADD DI, 2
        LOOP L1

        POP BP
        POP DI
        POP BX
        POP CX
        RETF 6
SAYAC   ENDP
mycs1   ENDS
        END
```

**Soru:** Gelen dizi adresi `MOV` yerine `LEA` ile mi alınmalı?

**Cevap:** Hayır. Ana yordamda adres zaten `LEA` ile alınıp yığına atıldı. Yordamda `LEA` kullanılırsa adresin adresi alınmış olur. Burada `MOV` kullanılır.

> **Hocanın vurgusu:** Dizi word tanımlı olduğu için DI muhakkak 2 artırılmalıdır. Yığına 3 parametre atıldığı için `RETF 6` ile dönülmelidir; aksi halde çağıran tarafta 3 kez `POP` yapmak gerekir. Yığın hesabı da tam yapılmalıdır: +12, +14, +16 yerine +10, +12, +14 yazmak üçten ikisini doğru bulmak demektir ve program çalışmaz. Yığın çizilip içine ne atıldığı tek tek yazılmalıdır.

Derste kesim sonunda `ENDS` satırının unutulduğu bir öğrenci tarafından fark edildi; `ENDS` olmazsa uyarı alınır.

## 4. MAP dosyası ve hizalama tipleri

### 4.1 Derleme ve bağlama

Program DOSBox'ta iki dosya ayrı ayrı `MASM` ile derlendi, sonra iki `.obj` dosyası `LINK` ile tek bir `.exe` dosyasına bağlandı. Bağlama sırasında bir MAP dosyası da oluşturuldu. MAP dosyasında programdaki kesimlerin başlangıç ve bitiş adresleri, uzunlukları, adları ve sınıfları görülür.

### 4.2 Yığın ve veri kesimi uzunlukları

Kesimler henüz birleştirilmemişken MAP dosyası (ekrandan, 00:45:00):

| Start | Stop | Length | Name | Class |
|---|---|---|---|---|
| 00000H | 00027H | 00028H | MYSS | S |
| 00030H | 0004AH | 0001BH | MYDS | D |
| 00050H | 0006FH | 00020H | MYCS | CODE |
| 00070H | 00091H | 00022H | MYCS1 | CODE2 |

Program giriş noktası: 0005:0000.

**Soru:** Yığına 20 tanımladık, uzunluk neden 28h?

**Cevap (bir öğrenci, hoca onayladı):** Yığın word tanımlıdır. `DW 20 DUP(?)` 20 × 2 = 40 byte yer tutar. MAP dosyasındaki değerler byte cinsindendir ve 40 = 28h'dir.

Veri kesiminin uzunluğu 1Bh = 16 + 11 = 27 byte'tır. Hesap: 11 elemanlı word dizi 22 byte, `n` 2 byte (24), `aranan` 1 byte (25), `sonuc` 2 byte (27).

### 4.3 Hizalama tipine göre başlangıç adresi

Veri kesimi `PARA` hizalı olduğu için 27h'den sonraki ilk paragraf adresinden, yani 30h'den başlar. Kod kesimleri de aynı mantıkla yerleşir: 4Ah'den sonra 50h, 6Fh'den sonra 70h.

Hoca veri kesimi `BYTE` olsaydı başlangıcın ne olacağını sordu. Cevap 28h'dir: `BYTE` hizalamada kesim önceki kesimin bittiği yerden hemen sonraki byte'tan başlar. `WORD` hizalamada 2'ye tam bölünen ilk adresten başlar; 27h'den sonra bu da 28h'dir. Derste ikisi de derlenip MAP dosyasında 28h görüldü.

`PAGE` hizalamada adres 256'ya tam bölünebilmelidir. MAP dosyası (ekrandan, 00:50:00):

| Start | Stop | Length | Name | Class |
|---|---|---|---|---|
| 00000H | 00027H | 00028H | MYSS | S |
| 00100H | 0011AH | 0001BH | MYDS | D |
| 00120H | 0013FH | 00020H | MYCS | CODE1 |
| 00140H | 00161H | 00022H | MYCS1 | CODE2 |

Veri kesimi 100h'den başladı. Sonraki `PARA` kesim 11Ah'den sonraki ilk paragraf olan 120h'den, ondan sonraki 13Fh'den sonraki 140h'den başladı.

> **Hocanın vurgusu:** Bir kesim `PARA` ise başlangıç adresinin son hex hanesi muhakkak 0'dır. `PAGE` ise son iki hanesi 0'dır. `BYTE` her adrese yerleşebilir, `WORD` 2'ye bölünen adrese yerleşir.

## 5. Kod kesimlerinin birleştirilmesi ve programın çalıştırılması

### 5.1 Birleştirme adımları

Hoca önce yalnız kesim adlarını aynı yaptı. MAP dosyasında yine iki ayrı kod kesimi görüldü, çünkü sınıf adları farklıydı. Sonra sınıf adları da aynı yapıldı. SAYAC dosyasının son hali (ekrandan, 00:55:00) şöyledir; yordam gövdesi bölüm 3.3'teki ile aynıdır:

```asm
        PUBLIC SAYAC
mycs    SEGMENT PARA PUBLIC 'code'
        ASSUME CS:mycs
SAYAC   PROC FAR
        ...
SAYAC   ENDP
mycs    ENDS
        END
```

Hoca birleşmeden önce sordu: biri 20h, diğeri 22h olan iki kod kesimi birleşince boyut ne olur? Cevap $20h + 22h = 42h$'dir. MAP dosyasında önceki dört kesim yerine üç kesim kaldı ve kod kesiminin uzunluğu 42h olarak görüldü. İki parça birbirinin ardına yerleştirilir.

> **Hocanın vurgusu:** Kod kesimlerinin birleşmesi için kesim adları aynı, sınıf tipleri aynı ve kesimler `PUBLIC` tanımlı olmalıdır.

### 5.2 DEBUG ile çalıştırma

Veri kesiminin dökümünde önce dizinin elemanları (altı tane 0Ch, sonra 0Dh, 0Eh, 0Fh, 10h, 11h), ardından `n` için 000Bh (11), `aranan` için 0Ch görüldü. Ondan sonraki word alan `sonuc` içindir. Program `g` ile sonuna kadar çalıştırıldığında `sonuc` alanında 6 görüldü: dizide 12 altı kez geçer. Aranan 13 yapılınca sonuç 1, 18 yapılınca 0 oldu. Python ile kontrol: 11 elemanlı dizide 12 altı kez, 13 bir kez, 18 hiç geçmez.

Adım adım izlemede (ekrandan, 01:00:00):

- `MOV AL, aranan` ile AL'ye 0Ch alındı, `CBW` ile AH sıfırlandı ve AX = 000Ch oldu. `PUSH AX` ile SP 0024h'den 0022h'ye indi.
- `LEA AX, [0000]` ile dizinin adresi (0) AX'e alındı ve yığına atıldı (SP = 0020h).
- `PUSH [0016]` ile DS:0016'daki 000Bh (n) yığına atıldı (SP = 001Eh).
- Çağrı `CALL 076F:0020` biçimindeydi. Çağıran kodun CS değeri de 076Fh idi: iki yordam aynı kesimdedir, SAYAC birleşik kesimin 0020h offsetinden başlar.

Yordam içinde CX = 11, DI = 0, BX = 12 oldu, AX sıfırlandı. İlk karşılaştırmada eşitlik bulundu, `JNE` atlamadı, AX 1 oldu ve DI 2 arttı. İkinci elemanda da aynı oldu. Döngü bitince CX 0'a, AX 6'ya ulaştı.

**Soru (hocanın sorusu):** `RETF 6` yığından kaç byte değer çeker?

**Cevap:** 10 byte. 4 byte dönüş adresi (IP ve CS) ve 6 byte parametre. Kesimler birleştirilmiş olsa bile yordam far olduğu için CS de çekilir.

> **Hocanın vurgusu:** "Kesim birleştirildiği durumda `RETF 6` kaç byte çeker?" gibi bir soruda şıklarda 8 de olabilir. Yanılgıya düşmeyin; cevap 10'dur.

### 5.3 Birleştirme üzerine sorular

**Soru:** Kesimleri birleştirmenin faydası nedir?

**Cevap:** Her kesim ayrı ayrı 64K'ya kadar yer tutabilir ve kullanılabilecek kesim sayısı ile boyutu sınırlıdır. Kesimleri bir araya toplamak yer tasarrufu sağlar ve yönetimi kolaylaştırır. Hoca Java'da 17 import yapan bir programı örnek verdi: her biri ayrı kod demektir ve hepsi ayrı kesim olursa hem yer israfı olur hem yönetim zorlaşır. Ayrıca birleşik kesimde A dosyasının kodu ile B dosyasının kodu ardışık yerleştiği için adresler bellidir; A'dan B'nin bir satırına etiket üzerinden doğrudan atlanabilir.

**Soru:** Bunun önceden gördüğümüz yordamlardan farkı yalnız aynı bölgeyi (aynı kesimi) kullanması mı?

**Cevap:** Evet, aynı kesimi kullanması. Ayrıca pratik için farklı bir soru da çözülmüş oldu.

**Soru:** Yığın kesiminin yanına yazılan 22 byte neyi gösteriyor?

**Cevap:** Yığın en dolu olduğu anda içinde 11 word, yani 11 × 2 = 22 byte veri vardır. "Yığının en dolu anında içinde kaç byte veri vardır?" sorusunun cevabıdır. Kesmelerin kullandığı 6 byte bu hesaba karıştırılmaz.

## 6. Örnek 2: 1 bitlerini sayıp bölen program (SAYveBOL)

### 6.1 Soru

Ekrandaki soru (ekrandan, 02:00:00): Pozitif ve negatif sayılardan oluşan 5 elemanlı WORD tanımlı bir dizinin elemanlarının binary gösterimindeki 1'lerin sayısını bulan ve dizinin o elemanını bulunan 1'lerin sayısına bölen EXE tipi program yazılacaktır. ANA yordam sırasıyla dizinin her bir elemanını STACK'e atmakta ve SAYveBOL yordamını çağırmaktadır. Bu yordam STACK'ten aldığı WORD tipindeki değerin 1'lerini sayar ve o değeri bulduğu 1'lerin sayısına böldükten sonra sonucu AX üzerinden döndürür.

Word bir sayının ikili gösteriminde 16 bit vardır, en çok 16 tane 1 bulunabilir. Örneğin bir elemanda 4 tane 1 varsa eleman 4'e bölünür. Sonuç dizinin aynı elemanının üzerine yazılır.

**Soru (hocanın sorusu):** Bu işlemde dikkat edilmesi gereken bir problem var mı?

**Cevap:** Sıfıra bölme. İkili gösteriminde hiç 1 olmayan sayı 0'dır; bu durumda 1'lerin sayısı da 0 olur ve 0'a bölme yapılmamalıdır. Bir öğrenci soruda "negatif ve pozitif" dendiği için 0'ın dahil olmadığını öne sürdü. Hoca 0'ı bu soruda pozitif kabul ettiklerini, "negatif sayılar da var" vurgusunun karşılaştırmalarda işaretli komutların gerektiğini anlatmak için yazıldığını, 0 durumunun ayrıca ele alınması gerektiğini söyledi.

### 6.2 Ana yordam

Veri kesimi (ekrandan, 01:35:00):

```asm
myss    SEGMENT PARA STACK 's'
        DW 20 DUP(?)
myss    ENDS
myds    SEGMENT PARA 'd'
dizi    DW 0FEh, 0A7h, 0B3h, 72h, 6Bh
n       DW 5
myds    ENDS
```

Ana yordam her eleman için aynı işi yapacağından CX'e eleman sayısı, indis yazmacı olarak SI'ya 0 konur. Her turda dizinin o elemanı yığına atılır, `SAYveBOL` çağrılır, AX'te dönen sonuç dizinin aynı elemanına yazılır ve SI 2 artırılır. Derste SI önce yanlışlıkla 20 artırıldı; bir öğrenci uyardı ve 2 olarak düzeltildi.

Ana yordamın kod kısmı ekranda tam görünmedi. Aşağıdaki hali, çalıştırma sırasında DEBUG'ın `u` komutuyla gösterdiği makine kodundan (ekrandan, 02:05:00) ve anlatımdan kurulmuştur:

```asm
        EXTRN SAYveBOL: FAR
mycs    SEGMENT PARA PUBLIC 'birles'
        ASSUME CS:mycs, DS:myds, SS:myss
MAIN    PROC FAR
        PUSH DS
        XOR AX, AX
        PUSH AX
        MOV AX, myds
        MOV DS, AX

        MOV CX, n
        XOR SI, SI
L1:     PUSH dizi[SI]
        CALL SAYveBOL
        MOV dizi[SI], AX
        ADD SI, 2
        LOOP L1

        RETF
MAIN    ENDP
mycs    ENDS
        END MAIN
```

<!-- BELİRSİZ: Ana yordam dosyasındaki kesim adı ve sınıf adı ekranda görülmedi. MAP dosyasında tek bir 'birles' sınıflı kod kesimi görüldüğü söylendiği için yordam dosyasıyla aynı (mycs, 'birles') yazıldı. -->

### 6.3 SAYveBOL yordamı ve yığın uzaklığı

Yordam yazılırken parametrenin uzaklığı önce `[BP+X]` diye bırakıldı, kullanılan her yazmaç yığına atıldıkça hesap sona bırakıldı. Yordamda 1'leri saymak için 16 kez dönülecektir (bütün bitler 1 olabilir), bu yüzden CX = 16 yapılır. 1'lerin sayısı BX'te tutulur ve başta sıfırlanır.

**Soru (hocanın sorusu):** 1'ler nasıl sayılır?

**Cevap (bir öğrenci):** Elde bayrağı üzerinden döndürme komutu kullanılır: `RCR AX, 1` ile her seferinde bir bit sağa döndürülür, en düşük bit CF'ye düşer. CF 1 değilse (`JNC`) artırma atlanır, 1 ise `INC BX` yapılır, `LOOP` ile devam edilir.

**Soru (hocanın sorusu):** `RCR` yerine kaydırma (shift) kullanılamaz mı?

**Cevap:** Kullanılabilir. Ancak `SHR` sayının kendisini bozar; bölme için asıl değer gerektiğinden döngüden sonra değer yığından yeniden okunmalıdır (`MOV AX, [BP+X]`). Hoca bu satırın sorun çıkarmayacağını açıkladı: bütün `PUSH` komutları bu satırdan önce olduğu için aynı uzaklık yine aynı değeri gösterir. Bu satırdan sonra bir `PUSH` olsaydı sorun olurdu. Ekranda iki çözüm yan yana yazıldı (ekrandan, 01:45:00):

```asm
; SHR ile
L1:      SHR AX, 1
         JNC artirma
         INC BX
artirma: LOOP L1
         MOV AX, [BP+X]

; RCR ile
L1:      RCR AX, 1
         JNC artirma
         INC BX
artirma: LOOP L1
```

**Soru:** Neden sola değil de sağa döndürüyoruz?

**Cevap:** Sola ya da sağa döndürmek fark etmez; kaydırmada da sola ya da sağa kaydırılabilir. Önemli olan tur sayısıdır.

Bir öğrenci `RCR` ile değerin korunduğunu, yeniden okumaya gerek kalmadığı için daha şık durduğunu söyledi. Hoca bunu onayladı, ama komutların saat çevrimi sürelerinin komut setinde yazdığını, hangisinin daha hızlı olduğuna ihtiyaca göre bakmak gerektiğini ekledi.

**Soru:** `RCR` komutundan önce CF'nin içi kontrol edilmeli mi?

**Cevap (hocanın o anki cevabı):** Hayır; `JNC`, `RCR`'den sonra kullanıldığı için CF'nin önceki değerinin bir önemi yok. (Bölüm 7'de bu durumun döngü sonunda AX'i bozduğu görüldü.)

### 6.4 Sıfır kontrolü ve işaretli bölme

Sıfıra bölmeyi önlemek için `CMP AX, 0` ve `JE next` eklendi. AX sıfırsa içinde hiç 1 yoktur; doğrudan yazmaçların geri alındığı `next` etiketine atlanır ve AX'teki 0 sonuç olarak döner. AX sıfırdan farklıysa (negatif ya da pozitif) içinde en az bir tane 1 vardır. Hoca kontrolün döngüden sonra da yapılabileceğini, ama döngüden önce yapılırsa boşuna işlem yapılmayacağını söyledi; kontrol döngünün önüne alındı.

Bölme için hoca önce DX'i sıfırlayıp `DIV BX` yazdı. Bir öğrenci sayıların pozitif ve negatif olabileceğini hatırlatınca `IDIV BX` yapıldı. Başka bir öğrenci, DX sıfırlanırsa negatif bir sayının işaretinin bozulacağını söyledi. Doğrusu `CWD` (word'ü double word'e çevir) kullanmaktır: AX negatifse işaret biti DX'e de taşınır.

> **Hocanın vurgusu:** `CWD` DX'i gizlice değiştirir. Bu gizli bir DX kullanımıdır, ama yine de DX muhakkak yığına atılıp sonra geri alınmalıdır.

**Soru:** Double word bir sayıyı BX'e, yani word bir değere bölmeye çalışıyoruz. Uyumsuzluk çıkmaz mı?

**Cevap:** Komut zaten böyle çalışır: `IDIV BX`, DX:AX ikilisini BX'e böler; bölüm AX'te, kalan DX'tedir. Bölen BL olsaydı AX, BL'ye bölünürdü. Kalanla ilgilenilmez; AX'teki bölüm döndürülecek sonuçtur.

**Soru:** Dersin başında sorulan durum: BX 1 ise sorun çıkmaz mı?

**Cevap:** Hoca, bu örnekte sayının AX'e sığdığını, DX'in yalnız işaret genişletmesi taşıdığını, sonucun da AX'te olacağını söyledi. Dersin başındaki soru ise DX'in anlamlı bir değer taşıdığı durumdu; hoca bunu `MOV DX, 0F12h`, `MOV AX, 0ABCDh`, `MOV BX, 1`, `DIV BX` örneğiyle anlattı ve böyle bir durum için farklı işlemler gerektiğini söyledi. <!-- BELİRSİZ: DX değeri altyazıda "sıfır f'e 1,2 heks" diye geçiyor; 0F12h olarak okundu. -->

> **Ders sonrası not:** Hoca bu örnekte DX'teki anlamlı kısmın kaybolacağını söyledi. Doğrusu: 0F12ABCDh / 1 bölümü 16 bite sığmadığı için 8086'da sonuç yazılmaz, bölme hatası (tip 0 kesmesi) oluşur.

**Soru:** Ana yordamda sonuç dizinin elemanına yazılıyor. AX'in de yığına atılması gerekmez mi?

**Cevap:** Hayır. Soruda sonucun AX üzerinden döndürüleceği söylenmiştir; ana yordam yordamı çağırdıktan sonra AX'teki değeri dizinin o elemanına yazar.

Yığın çizimi (ekrandan, 02:00:00): DS, 0 (AX), dizi[i], CS, IP, ardından yordamın sakladığı BP, CX, BX, DX. `MOV BP, SP` sonrası uzaklıklar:

| BP'ye göre uzaklık | İçerik |
|---|---|
| +0 | DX |
| +2 | BX |
| +4 | CX |
| +6 | BP |
| +8 | IP |
| +10 | CS |
| +12 | dizi[i] |

Buna göre X = 12'dir. Yordam yığına tek bir parametre (2 byte) atıldığı için `RETF 2` ile döner.

**Soru (hocanın sorusu):** Yordam near olsaydı bu değer değişir miydi?

**Cevap:** Değişirdi. Near çağrıda CS yığına atılmaz, yalnız offset atılır; X = 10 olurdu. Yordam far olduğu için 12'dir.

## 7. RCR hatasının DEBUG ile bulunması

### 7.1 Beklenen ve bulunan sonuç

Program derlenip bağlandı. MAP dosyasında tek bir `birles` sınıflı kod kesimi, bir veri ve bir yığın kesimi görüldü. Çalıştırmadan önce beklenen sonuç elle hesaplandı: FEh = 254'tür ve içinde 7 tane 1 vardır (FFh'de 8 tane olurdu). 254 / 7 = 36 (tam kısım), 36 = 24h. Oysa çalıştırınca 48h görüldü; beklenenin iki katı. İkinci eleman için de A7h = 167, içinde 5 tane 1 vardır, 167 / 5 = 33 = 21h beklenirken 42h çıktı.

> **Ders sonrası not:** Altyazıda bu yerde "3 katı" geçiyor; ekrandaki değerlere göre ikinci elemanda da sonuç beklenenin 2 katıdır (42h = 2 × 21h).

**Soru (hocanın sorusu):** Sorun nedir?

**Cevap (bir öğrencinin ilk tahmini):** AX'in en anlamlı biti 1 olduğu için sayı negatif sayılıyor olabilir. Hoca bunu reddetti: AX'te 00FEh vardır, en anlamlı biti 0'dır ve sayı pozitiftir; `CWD` sonrası DX 0 olmalıdır. Hoca, böyle bir durumda beklenen cevabın "DEBUG edip görelim" olduğunu söyledi.

### 7.2 Adım adım izleme

İzleme (ekrandan, 02:10:00):

- CX'e 5 alındı, SI sıfırlandı, ilk eleman 00FEh yığına atıldı ve yordam çağrıldı.
- Yordamda AX = 00FEh, CX = 0010h (16) yüklendi, `XOR BX, BX` ile sayaç sıfırlandı.
- `CMP AX, 0000` sonrası ZF temizlendi, `JZ` atlamadı.
- İlk `RCR AX, 1` sonrası AX = 007Fh oldu, CF = 0 (NC); FEh çift sayı olduğu için en düşük biti 0'dır. `JNB` (JNC) ile artırma atlandı.
- Sonraki turlarda 7 kez CF = 1 oldu, BX = 7'de kaldı ve sonraki turlarda değişmedi.

Döngü bitince AX'in 00FEh yerine 01FCh olduğu görüldü.

**Cevap (bir öğrenci):** `RCR` elde bayrağı üzerinden döndürür; CF'deki bit de sayının içine girer. Bu yüzden 16 değil 17 kez döndürmek gerekir. Başka bir öğrenci ilk turdaki CF değerinin de sayılmaması için başta CF'nin temizlenmesi gerektiğini (`CLC`) ekledi. Hoca, sorunun ilk turda değil, son durumda AX'in içinde istenmeyen bir değerin kalmasında olduğunu açıkladı. `SHR` ile yapılsaydı böyle bir sorun olmazdı.

> **Ek bilgi (derste anlatılmadı):** `RCR` AX ile CF'yi 17 bitlik bir halka gibi döndürür. 16 tur sonra halka 1 bit eksik dönmüş olur; bu, AX'in 1 bit sola kaymasına ve eski CF'nin en düşük bite girmesine denk gelir ($00FEh \to 01FCh$, yani değerin iki katı). 17 tur halkayı başa döndürür. Başta `CLC` yapılırsa 17. turda CF'ye 0 düşer, sayaç artmaz ve AX ile CF ilk hallerine döner.

Python ile kontrol: CF = 0 iken 16 tur sonra AX = 01FCh ve 1 sayısı 7; 17 tur sonra AX = 00FEh ve 1 sayısı yine 7. CF = 1 iken 17 tur yapılsaydı sayı 8 çıkardı; bu yüzden `CLC` gerekir.

### 7.3 Düzeltilmiş yordam ve sonuç

Düzeltilmiş yordam, son çalıştırmadaki makine kodundan doğrulanmıştır (ekrandan, 02:15:00; önceki hali ekrandan, 01:55:00):

```asm
        PUBLIC SAYveBOL
mycs    SEGMENT PARA PUBLIC 'birles'
        ASSUME CS:mycs
SAYveBOL PROC FAR
        PUSH BP
        PUSH CX
        PUSH BX
        PUSH DX

        MOV BP, SP
        MOV AX, [BP+12]
        MOV CX, 17
        XOR BX, BX

        CMP AX, 0
        JE next

        CLC
L1:     RCR AX, 1
        JNC artirma
        INC BX
artirma: LOOP L1

        CWD
        IDIV BX          ; DX:AX/BX -> Bolum: AX, Kalan: DX

next:   POP DX
        POP BX
        POP CX
        POP BP
        RETF 2
SAYveBOL ENDP
mycs    ENDS
        END
```

Program yeniden çalıştırılınca veri kesimi şöyle oldu (ekrandan, 02:15:00):

| Eleman | Ondalık | 1 sayısı | Bölüm (ondalık) | Bölüm (hex) |
|---|---|---|---|---|
| 00FEh | 254 | 7 | 36 | 24h |
| 00A7h | 167 | 5 | 33 | 21h |
| 00B3h | 179 | 5 | 35 | 23h |
| 0072h | 114 | 4 | 28 | 1Ch |
| 006Bh | 107 | 5 | 21 | 15h |

Değerler python ile doğrulandı. Hoca, döndürme ile yapılınca bu tür bir sorunun da olduğunun birlikte görüldüğünü söyledi.

## 8. Son sorular: MOV ile kesim yazmacı, ROL/ROR

**Soru:** Komut setinde `MOV sr, reg word` diye bir komut yok, ama `MOV DS, AX` yapıyoruz. Nasıl oluyor?

**Cevap:** Öyle bir komut vardır; olmasa program derlenmezdi. `MOV` komutlarında kesim yazmacına genel amaçlı bir word yazmaçtan (ör. AX) ya da bellekten değer aktarılabilir. Komut, derste paylaşılan komut seti belgesinde bulunmaktadır.

**Soru:** `ROL` komutu kullanılsa daha iyi olmaz mıydı? Hem CF'ye atıyor hem de biti sayının öbür ucuna ekliyor.

**Cevap:** `ROR` da bunu yapar. Sola ya da sağa döndürmenin bir farkı yoktur, önemli olan tur sayısıdır. `ROL`/`ROR` kullanılırsa tur sayısı 16 olur, `CLC`'ye gerek kalmaz. Hoca döndürme komutlarının kaydırmalardan daha yavaş çalışacağını, bu yüzden başta önerdiği `SHR` ile sayıp değeri yeniden yükleme yönteminin daha hızlı çalışacağını söyledi.

> **Ders sonrası not:** Büyük olasılıkla 8086'da yazmaç üzerinde tek bitlik `SHR`, `ROR` ve `RCR` aynı sürede (2 saat çevrimi) çalışır. `SHR` çözümü ayrıca bellekten yeniden okuma (`MOV AX, [BP+X]`) gerektirir. Hangisinin hızlı olduğu komut setindeki sürelerden hesaplanmalıdır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00): 300 elemanlı word tanımlı bir dizi içinde verilen byte tanımlı bir değerin kaç kere geçtiğini bulan EXE tipi program yazınız. Dizinin adresini, eleman sayısını ve aranan sayıyı ANA yordam STACK'e atacak ve SAY isimli yardımcı yordamı çağıracaktır. Yardımcı yordam AX register'ı üzerinden sonucu döndürecektir. NOT: Her iki yordam kodunun aynı kod kesiminde bulunmasını sağlayınız.

> **Çözüm:** Derste verildi; bölüm 3.2'deki ana yordam ve bölüm 5.1'deki son haliyle bölüm 3.3'teki SAYAC yordamı. Kod kesimleri aynı ad (`mycs`), aynı sınıf (`'code'`) ve `PUBLIC` tipiyle birleşir. 11 elemanlı deneme dizisinde 12 için 6, 13 için 1, 18 için 0 bulunur.

**Soru 2** (derste sözlü, 00:44:36): MAP dosyasında yığın kesimi (`DW 20 DUP(?)`) 00000h'den 00027h'ye kadar gidiyor ve uzunluğu 28h. Bu nasıl oluyor?

> **Çözüm:** 20 word = 40 byte; 40 = 28h. MAP dosyasındaki değerler byte cinsindendir.

**Soru 3** (derste sözlü, 00:47:07): Veri kesimi (uzunluk 1Bh) yığın kesiminden (00000h–00027h) sonra yerleşiyor. `PARA` yerine `BYTE`, `WORD` ya da `PAGE` olsaydı hangi adresten başlardı?

> **Çözüm:** `PARA`: 30h. `BYTE`: 28h (hemen sonraki byte). `WORD`: 28h (2'ye bölünen ilk adres). `PAGE`: 100h (256'ya bölünen ilk adres). Derste MAP dosyalarıyla doğrulandı.

**Soru 4** (derste sözlü, 00:53:13): Biri 20h, diğeri 22h uzunluğunda iki kod kesimi birleştirilirse yeni kesimin boyu ne olur?

> **Çözüm:** $20h + 22h = 42h$. MAP dosyasında 42h görüldü.

**Soru 5** (derste sözlü, 01:02:26): Far bir yordamın sonundaki `RETF 6` komutu yığından kaç byte değer çeker? Kesimler birleştirilmiş olsa değişir mi?

> **Çözüm:** 10 byte: 4 byte dönüş adresi (IP ve CS) ve 6 byte parametre. Yordam far olduğu sürece kesim birleştirme bunu değiştirmez.

**Soru 6** (derste sözlü, 01:07:25): Örnek 1'de yığın en dolu olduğu anda içinde kaç byte veri vardır?

> **Çözüm:** DS, 0, aranan, dizi adresi, n, CS, IP, CX, BX, DI, BP: 11 word = 22 byte.

**Soru 7** (ekrandan, 02:00:00): Pozitif ve negatif sayılardan oluşan 5 elemanlı WORD tanımlı bir dizinin elemanlarının binary gösterimindeki 1'lerin sayısını bulan ve dizinin o elemanını bulunan 1'lerin sayısına bölen EXE tipi program yazınız. ANA yordam sırasıyla dizinin her bir elemanını STACK'e atmakta ve SAYveBOL yordamını çağırmaktadır. Bu yordam STACK'ten aldığı WORD tipindeki değerin 1'lerini sayar ve o değeri bulduğu 1'lerin sayısına böldükten sonra sonucu AX üzerinden döndürür.

> **Çözüm:** Derste verildi; bölüm 6.2'deki ana yordam ve bölüm 7.3'teki SAYveBOL yordamı. Dikkat edilecekler: 0 için bölme yapılmaz, işaretli bölme `CWD` + `IDIV` ile yapılır, `RCR` kullanılıyorsa `CLC` ve 17 tur gerekir. Dizi 0FEh, 0A7h, 0B3h, 72h, 6Bh için sonuç 24h, 21h, 23h, 1Ch, 15h'dir.

**Soru 8** (derste sözlü, 01:30:53): Örnek 2'de bölme sırasında hangi problem oluşabilir?

> **Çözüm:** Sıfıra bölme. Eleman 0 ise içinde hiç 1 yoktur; bölme yapılmadan 0 döndürülmelidir (`CMP AX, 0` / `JE next`).

**Soru 9** (derste sözlü, 02:01:31): Örnek 2'de parametreye `[BP+12]` ile erişiliyor. `SAYveBOL` near tanımlı olsaydı bu uzaklık ne olurdu?

> **Çözüm:** Near çağrıda yalnız IP yığına atılır; uzaklık 2 azalır ve `[BP+10]` olur.

**Soru 10** (derste sözlü, 02:04:17): FEh değerinin içinde kaç tane 1 vardır? FEh bu sayıya bölünürse sonuç ne olur?

> **Çözüm:** FEh = 254 = 11111110b, 7 tane 1 vardır. 254 / 7 = 36 (kalan 2), 36 = 24h.

**Soru 11** (derste sözlü, 00:11:24): İki tane 64 bitlik sayıyı çarpıp 128 bitlik bir sonuç elde eden bir program yazınız (hocanın sınav öncesi önerdiği alıştırma).

> **Çözüm (derste verilmedi):** Her sayı dört word'e bölünür: $A = a_3 a_2 a_1 a_0$, $B = b_3 b_2 b_1 b_0$ (her $a_i, b_j$ 16 bit). Sonuç için 8 word'lük, başta sıfır bir alan ayrılır. Her $i, j$ çifti için `MUL` ile $a_i \times b_j$ hesaplanır; 32 bitlik sonuç (DX:AX) sonucun $i + j$ numaralı word'üne `ADD` (AX) ve $i + j + 1$ numaralı word'üne `ADC` (DX) ile eklenir, oluşan elde daha üst word'lere `ADC` ile taşınır. Bu yöntem okul usulü çarpmanın 16 bitlik basamaklarla yapılmasıdır; derste kodu yazılmadı.

## Dersin Toparlaması

Bu derste ayrı dosyalarda yazılan yordamların kod kesimlerinin tek kesimde birleştirilmesi işlendi. Birleşme için kesim adlarının ve sınıf adlarının aynı, birleştirme tipinin `PUBLIC` olması gerekir. Bağlayıcının ürettiği MAP dosyasında kesimlerin uzunlukları, başlangıç adresleri ve hizalama tiplerinin (`BYTE`, `WORD`, `PARA`, `PAGE`) yerleşime etkisi incelendi. Birleşen kod kesiminin boyunun parçaların toplamı olduğu ve DEBUG'da çağıran ile çağrılan yordamın aynı CS'yi kullandığı görüldü. İki örnekte yığın üzerinden parametre aktarımı, BP'ye göre uzaklık hesabı, far/near farkı ve `RETF n` tekrar edildi. İkinci örnekte `RCR`'nin elde bayrağını da döndürmesinden kaynaklanan hata DEBUG ile adım adım bulundu ve `CLC` ile 17 tur kullanılarak düzeltildi. İşaretli bölmede `CWD` ile `IDIV` kullanımı ve sıfıra bölme kontrolü de gösterildi.

Bir sonraki ve dönemin son dersinde assembly dilinin yüksek seviyeli dillerle birlikte nasıl kullanılabileceği ele alınacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
