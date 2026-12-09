# Ders 9 Genişletilmiş Notu: EXE Tipi Program Örnekleri ve COM Tipi Program Yapısı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Amacı: EXE Pratiği ve COM Tipi Program
- 2. Örnek 1: Word Dizide Çiftlerin ve Teklerin Ortalaması
- 3. Double Word Değişkenin Byte ve Word'lerine Erişim
- 4. Örnek 2: İki Sıralı Diziyi Birleştirme
- 5. COM Tipi Program Yapısı
- 6. COM Tipi Sintaks 1
- 7. Örnek 3: -20'nin Altında Sıcaklık Var mı? (COM)
- 8. COM Programını Derleme, Dönüştürme ve DEBUG ile İzleme
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Amacı: EXE Pratiği ve COM Tipi Program

Bu haftanın asıl konusu COM tipi programdır. Hoca, EXE tipi program yazma pratiği artsın diye derse önce iki EXE örneğiyle başladı, COM tipini dersin son bölümünde anlattı. Her örnekte aynı yol izlendi: önce soru bir problem gibi ele alınıp akış diyagramı çizildi, sonra kod editörde baştan sona yazıldı. Hoca, örneklerin DOSBox'ta yazılıp çalıştırılmasını özellikle istedi.

Hoca dersin önemini de vurguladı. İleride öğrenilecek bütün programlama dilleri çalışmadan önce bu derste görülen makine düzeyine dönüştürülür; bilgisayarın anladığı tek dil budur. Derste 8086 komut kümesi kullanılır. Günümüz işlemcilerinde çok daha fazla komut vardır, ama bunlar aynı türden işlemleri yapan, genişletilmiş komutlardır. Bu yüzden 8086 üzerinden temeli kavramak yeterlidir.

> **Hocanın vurgusu:** Bu ders sınavdan önceki bir haftada çalışılarak öğrenilecek bir ders değildir; düzenli çalışılmalıdır. EXE programının yığın, veri ve kod kesimi tanımları ile kod kesimindeki beş hazırlık satırı hazırda tutulmalı, her programda kopyalanıp hemen asıl koda geçilmelidir.

## 2. Örnek 1: Word Dizide Çiftlerin ve Teklerin Ortalaması

### 2.1 Soru ve akış diyagramı

Soru slaytta şöyledir (ekrandan, 00:25:00):

> Word tanımlı bir dizideki çiftlerin ve teklerin ortalamasını bulan EXE tipi ASM programını yazınız.

Örneğin on elemanlı bir dizide yedi tek, üç çift sayı varsa tek sayıların ortalaması ve çift sayıların ortalaması ayrı ayrı bulunur. Bunun için çiftleri toplamak, tekleri toplamak, çiftleri saymak, tekleri saymak ve her toplamı kendi sayısına bölmek gerekir.

Akış diyagramı şöyle kurulur (ekrandan, 00:25:00):

```text
START
  -> n, dizi[n]
  -> cift_top = 0, cift_say = 0, tek_top = 0, tek_say = 0
  -> for i = 0; i <= n-1; i++
       dizi[i] % 2 == 0 ?
         T: cift_top += dizi[i]; cift_say++
         F: tek_top  += dizi[i]; tek_say++
  -> tek_ort  = tek_top / tek_say
  -> cift_ort = cift_top / cift_say
STOP
```

Bir sayının çift olup olmadığı ikiye göre modu alınarak anlaşılır: mod sıfırsa sayı çifttir. Assembly'de kayan noktalı sayı olmadığı için ortalama tam sayı olarak çıkar; bu bilinerek hareket edilir. Hoca, akış diyagramlarının başı ve sonu belli, kolları birbirine bağlı ve düzgün çizilmesini bütün dersler için istedi.

### 2.2 Değişkenlerin tanımı

Kod VS Code'da yazıldı (ekrandan, 00:30:00 ve 00:45:00). Önce yığın kesimi `DW 20 DUP(?)` ile tanımlandı. Hoca, yığın boyutuna aslında kod yazıldıktan sonra karar verilmesi gerektiğini, başlangıç için 20 word'ün makul olduğunu, daha fazlası gerekiyorsa mutlaka tanımlanması gerektiğini söyledi.

Veri kesiminde dizi on word'den oluşur: `7FFFh, 7AB2h, 70ABh, 7111h, 71FAh, 7232h, 7AF8h, 78C5h, 753Dh, 70E0h`. Değişkenlerin türleri bilerek seçilmiştir:

- `n DW 10`: Döngü sayısı CX'e konacak. CX word olduğu için `n` küçük bir sayı olsa da word tanımlanır.
- `tek_top DD 0`, `cift_top DD 0`: Dizi elemanları 7000h'nin üzerinde olduğundan iki word bile toplandığında sonuç word'e sığmaz. Toplamlar double word olmalıdır. Hoca, sorunun basit görünse de asıl ölçtüğü noktanın bu olduğunu söyledi.
- `tek_say DW 0`, `cift_say DW 0`: Sayaçlar daha küçük tanımlanabilirdi, ama bölme yapılırken sorun çıkmaması için word tanımlanır.
- `tek_ort DW ?`, `cift_ort DW ?`: Bütün sayılar word ise ortalamaları da word'e sığar. Başlangıç değeri önemsiz olduğu için `?` konur.

Kod yazılırken ek bir geçici değişken gerekirse veri kesimine sonradan eklenebilir.

> **Hocanın vurgusu:** Byte tanımlı bir değişken word bir yazmaca doğrudan konamaz (`n DB 10` olsaydı `MOV CX, n` hata verirdi). "Küçük olan büyüğün içine girer" diye düşünmek yanlıştır.

### 2.3 Kod kesimi ve döngü

`ASSUME` ile segmentler bağlanır, `YORDAM PROC FAR` ile ana yordam açılır. Hoca, yordamı ve kod kesimini önce kapatıp (`ENDP`, `ENDS`, `END YORDAM`) sonra içini doldurmayı önerdi. FAR yordam `RETF` ile biter. Kodun başında her EXE programında olan beş satır yer alır: `PUSH DS`, `XOR AX, AX`, `PUSH AX` (dönüş için DS değeri ve 0 ofseti yığına konur) ve `MOV AX, my_ds`, `MOV DS, AX` (veri kesimi ayarlanır).

Döngü 0'dan n-1'e kadar n kez döndüğü için `MOV CX, n` yapılır. Diziye erişmek için `LEA SI, dizi` ile dizinin etkin adresi SI'ya alınır; SI artık bir işaretçi gibi dizinin ilk elemanını gösterir. `MOV AX, [SI]` ile eleman AX'e alınır.

### 2.4 Tek/çift sınaması: TEST

Hoca, AX'teki sayının tek mi çift mi olduğunun nasıl anlaşılacağını sordu. Bir öğrenci `TEST` ya da sağa kaydırma (`SHR`) önerdi. Sağa kaydırma sayıyı bozar: geri sola kaydırınca tek sayının son biti kaybolur, ayrıca 1 eklemek gerekir. Bu yüzden `TEST` daha uygundur.

Bir sayının tek olması, ikilik gösterimde son basamağının 1 olması demektir. `TEST AX, 0001h` komutu AX ile 0001h'yi mantıksal AND'ler, sonucu hiçbir yere yazmaz, yalnız bayrakları etkiler. 0001h'de 15 tane 0 ve en sonda bir 1 vardır. 0 ile AND'lenen bitler 0 olur, son bit ise kendisi kalır. Sonuç 0 ise sayı çifttir ve `JZ c_label` ile çift koluna atlanır. Sonuç bayraklarda olduğu için `TEST`'ten sonra mutlaka bir koşullu atlama gelir.

**Soru:** Sağa kaydırdıktan sonra carry üzerinden döndürme ile sayı geri elde edilemez mi?
**Cevap:** Edilebilir. Sayı zaten yazmaca alındığı için orada istenen işlem yapılabilir, değişkendeki değer bozulmaz. Ama bu tür işlemlerde dikkatli olmak gerekir; `TEST` ile yapmak daha temizdir.

### 2.5 Double word toplama: ADD ve ADC

Tek kolunda önce `INC tek_say` ile sayaç artırılır. Ardından AX'in `tek_top`'a eklenmesi gerekir. Sorun şudur: `tek_top` double word, AX ise word'dür. Ya DX işe katılıp genişletme yapılır ya da cast kullanılır. Hoca cast yolunu gösterdi:

```asm
INC tek_say
ADD WORD PTR [tek_top], AX
ADC WORD PTR [tek_top+2], 0
JMP artir
```

`ADD WORD PTR [tek_top], AX`, `tek_top`'un gösterdiği adresten başlayan bir word'e, yani düşük anlamlı word'e AX'i ekler. Bu toplamda taşma olabilir. `ADC WORD PTR [tek_top+2], 0` ise iki byte (bir word) sonraki yüksek anlamlı word'e 0'ı eldeyle birlikte ekler; böylece taşma yukarı aktarılır. Çift kolu `c_label` etiketinde aynı işlemleri `cift_top` ve `cift_say` için yapar.

**Soru:** `tek_top`'un gösterdiği yer ne demek, `tek_top` bir adres mi tutuyor?
**Cevap:** `tek_top` bir değişkendir. Parantezsiz yazılırsa içindeki değer, köşeli parantezle yazılırsa gösterdiği adres anlamına gelir; C'deki işaretçi gibi düşünülebilir.

`artir` etiketinde dizi göstergesi ilerletilir. Dizi word tanımlı olduğu için bir sonraki eleman 2 byte ileridedir: `ADD SI, 2`. Ardından `LOOP don` ile döngü başa döner.

### 2.6 Ortalamanın bulunması: DIV

`DIV` komutu DX:AX'teki 32 bitlik sayıyı operanda böler, bölüm AX'te oluşur. Çift toplamın yüksek anlamlı word'ü DX'e, düşük anlamlı word'ü AX'e konur ve `cift_say`'a bölünür. Bölüm AX'te oluştuğu için `cift_ort`'a taşınır. Aynısı tekler için yapılır. `DIV cift_say` yazılabilmesi için komut kümesinde `DIV daddr` biçimi bulunmalıdır; hoca bu biçimin bulunduğunu, yoksa değerin önce bir yazmaca alınması gerektiğini söyledi.

Programın tamamı (ekrandan, 00:45:00 ve 00:50:00; son satırlar 00:55:00):

```asm
my_ss     SEGMENT PARA STACK 'yigin'
          DW 20 DUP(?)
my_ss     ENDS

my_ds     SEGMENT PARA 'veri'
dizi      DW 7FFFh, 7AB2h, 70ABh, 7111h, 71FAh, 7232h, 7AF8h, 78c5h, 753Dh, 70E0h
n         DW 10
tek_top   DD 0
tek_say   DW 0
cift_top  DD 0
cift_say  DW 0
tek_ort   DW ?
cift_ort  DW ?
my_ds     ENDS

my_cs     SEGMENT PARA 'kod'
          ASSUME CS:my_cs, DS:my_ds, SS:my_ss
YORDAM    PROC FAR
          PUSH DS
          XOR AX, AX
          PUSH AX
          MOV AX, my_ds
          MOV DS, AX

          MOV CX, n
          LEA SI, dizi
don:      MOV AX, [SI]
          TEST AX, 0001h
          JZ c_label
          INC tek_say
          ADD WORD PTR [tek_top], AX
          ADC WORD PTR [tek_top+2], 0
          JMP artir
c_label:  ADD WORD PTR [cift_top], AX
          ADC WORD PTR [cift_top+2], 0
          INC cift_say
artir:    ADD SI, 2
          LOOP don

          ;DX:AX / op -> AX
          MOV DX, WORD PTR [cift_top+2]
          MOV AX, WORD PTR [cift_top]
          DIV cift_say                 ; DIV DADDR
          MOV cift_ort, AX

          MOV DX, WORD PTR [tek_top+2]
          MOV AX, WORD PTR [tek_top]
          DIV tek_say                  ; DIV DADDR
          MOV tek_ort, AX

          RETF
YORDAM    ENDP
my_cs     ENDS
          END YORDAM
```

Hoca kodu derlemeden yazdı; yazarken bir öğrenci `ADC` satırında `+2`'nin unutulduğunu fark etti ve düzeltildi. Hoca örneklerin evde DOSBox'ta çalıştırılmasını istedi.

**Soru:** 41. satırda `MOV WORD PTR DX, ...` gibi bir yazım olmayacak mıydı?
**Cevap:** Hayır. Cast her zaman değişken (bellek) operandının önüne yazılır, yazmacın önüne yazılmaz: `MOV DX, WORD PTR [cift_top+2]`. Burada DX'in türü belli olduğu için cast yazılmasa da derleyici bir word alınacağını anlar; hoca anlaşılsın diye yazdı.

**Soru:** Köşeli parantez içine yalnız BX, SI, DI mi konabilir?
**Cevap:** Yazmaç olarak yalnız BX, SI ve DI konabilir. Veri kesiminde tanımlı değişkenler ise istenildiği gibi konabilir, çünkü her birinin bir adresi vardır. Yazmaçlar değişken değildir; işlemcinin içindeki donanım birimleridir.

> **Ek bilgi (derste anlatılmadı):** `DIV` word operandla bölmede kalan DX'te oluşur. Bölüm 16 bite sığmazsa ya da bölen 0 ise işlemci bölme hatası kesmesi üretir. Bu örnekte dizide hem tek hem çift sayı bulunduğu ve toplamlar sayılara bölündüğünde 16 bite sığdığı için sorun çıkmaz; hiç tek ya da hiç çift eleman olmayan bir dizide bölmeden önce sayacın 0 olup olmadığı denetlenmelidir.

## 3. Double Word Değişkenin Byte ve Word'lerine Erişim

Bir öğrenci, toplamın yüksek anlamlı kısmına erişirken neden `+2` yazıldığını sordu. Hoca bunu bir örnekle açıkladı (ekrandan, 00:55:00). `12h` bir byte'tır, iki byte bir word, iki word bir double word, yani 4 byte'tır. Bellekte sırasıyla `12h, 34h, 56h, 78h` byte'larının bulunduğu bir double word değişken düşünülsün. Değişkenin adresi ilk byte'ı gösterir.

- `MOV AL, BYTE PTR [cift_top]` ilk byte'ı alır: AL = 12h.
- `MOV AL, BYTE PTR [cift_top+1]` bir sonraki byte'ı alır: AL = 34h.
- `MOV AX, WORD PTR [cift_top+1]` ikinci byte'tan başlayan bir word alır: AL = 34h, AH = 56h, yani AX = 5634h.
- `MOV AL, BYTE PTR [cift_top+3]` dördüncü byte'ı alır: AL = 78h.

Buna göre `[x+2]`, iki byte ilerideki, yani yüksek anlamlı word'dür.

> **Ek bilgi (derste anlatılmadı):** 8086 little-endian çalışır: çok byte'lı bir sayının düşük anlamlı byte'ı düşük adrese yazılır. Hocanın örneğindeki `12h, 34h, 56h, 78h` bellekteki byte sırasıdır; bu dört byte'ın double word değeri 78563412h'dir. Kaynak kodda `DD 12345678h` yazılsaydı bellekte `78h, 56h, 34h, 12h` sırası oluşurdu.

Aradan dönünce hoca, bu dersi önceki yıllarda veren hocanın derste söylediği bazı sözleri okudu. Akademik açıdan akılda kalanlar şunlardır: akış diyagramları emniyet kemeri gibidir, hayat kurtarır; AX'i köşeli parantez içine koyan başını belaya sokar (köşeli parantez içinde yalnız BX, SI, DI kullanılabilir); gereğinden çok büyük yığın tanımlamak da hatadır.

## 4. Örnek 2: İki Sıralı Diziyi Birleştirme

### 4.1 Soru ve fikir

Soru (ekrandan, 01:25:00):

> Verilen 2 tane küçükten büyüğe sıralı dizileri tek bir küçükten büyüğe sıralı diziye aktaran EXE tipi program.

İki dizinin sıralı olduğu kesin bilinmektedir. Hoca fikri tahtada örnekle gösterdi: `1, 5, 7, 12, 16, 90, ...` ve `3, 6, 8, 9, 10, 11`. Her dizinin bir göstergesi vardır. İki göstergenin gösterdiği elemanlar karşılaştırılır, küçük olan sonuç dizisine yazılır ve yalnız o dizinin göstergesi bir sağa kaydırılır. 1 ile 3'ten 1, 5 ile 3'ten 3, 5 ile 6'dan 5, 6 ile 7'den 6 alınır ve böyle devam edilir. Dizilerden biri bittiğinde diğerinde eleman kalmış olabilir. Kalan elemanları tekrar karşılaştırmaya gerek yoktur; bunlar doğrudan bir for döngüsüyle aktarılır. Bu yüzden önce bir while, sonra hangi dizi bittiyse ona göre bir for gerekir.

### 4.2 Akış diyagramı

`n1` birinci dizinin, `n2` ikinci dizinin eleman sayısıdır; ikisi eşit olmak zorunda değildir. Sonuç dizisi `d3`'ün eleman sayısı `n3 = n1 + n2` olur. `n3` aynı zamanda `d3`'ün indisi olarak kullanılır; sona gelindiğinde değeri zaten eleman sayısına eşit olacağından ayrı bir `k` tutmak yerine bu daha pratiktir. Akış (ekrandan, 01:25:00; for kolları altyazıdan):

```text
START
  -> n1, d1[n1], n2, d2[n2]
  -> i = 0, j = 0, n3 = 0
  -> while (i < n1 && j < n2)
       d1[i] < d2[j] ?
         T: d3[n3] = d1[i]; i++
         F: d3[n3] = d2[j]; j++
       n3++
  -> j == n2 ?
       T (d1'de eleman kaldı): for k = i .. n1-1: d3[n3] = d1[k]; n3++
       F (d2'de eleman kaldı): for k = j .. n2-1: d3[n3] = d2[k]; n3++
STOP
```

Eşitlikte `d2` tarafı alınır. Karşılaştırma `<` yerine `>` ile de kurulabilir; o zaman doğru ve yanlış kollarına yazılanlar yer değiştirir.

**Soru:** İki dizide aynı eleman varsa (örneğin ikisinde de 3) yalnız biri mi konuyor, bir eleman eksik kalmıyor mu?
**Cevap:** Hayır. Eşitlikte `d2`'deki 3 alınır ve `j` ilerler. Sonraki adımda `d1`'deki 3, `d2`'nin yeni elemanıyla karşılaştırılır ve o da alınır. İki 3 de sonuç dizisine girer.

> **Hocanın vurgusu:** Bu akış diyagramı Bilgisayar Bilimlerine Giriş dersinin konusudur; herkesin çizebilmesi beklenir. Akış diyagramı çizmeden doğrudan kod yazmak çok daha zahmetlidir.

### 4.3 Kod

Kod bu kez Sublime Text'te yazıldı. Değişkenler: `n1 DW 7` ve `n2 DW 6` (CX üzerinden kullanılacağı için word), `d1 DB 7, 12, 64, 98, 104, 105, 125`, `d2 DB -70, -10, 9, 17, 68, 90`. Hoca negatif sayı da koydu, böylece işaretli karşılaştırma gerektiği görülür. `d3`'ün boyutu statik olarak verilmelidir: 7 + 6 = 13, `d3 DB 13 DUP(?)`. Assembly'de dinamik bellek ayırma bu derste yapılmaz.

Yazmaç seçimi: `i` için BX (`d1[BX]`), `j` için SI (`d2[SI]`), `n3` için DI (`d3[DI]`). Üçü de `XOR` ile sıfırlanır; hoca sıfırlamanın en makul yolunun `XOR` olduğunu söyledi.

While'ın iki koşulu ayrı ayrı denetlenir. İndis ve eleman sayısı negatif olamayacağı için işaretsiz (`above/below`) atlamalar kullanılır: `CMP BX, n1` / `JAE atla`, `CMP SI, n2` / `JAE atla`. İki koşul da sağlanıyorsa elemanlar karşılaştırılır. İki bellek alanı aynı komutta karşılaştırılamaz, en az biri yazmaca alınmalıdır. Hoca ikisini de aldı: `MOV AL, d1[BX]`, `MOV AH, d2[SI]`, `CMP AL, AH`. Elemanlar negatif olabildiği için işaretli atlama kullanılır: `JL jd1`.

**Soru:** `d2`'den eleman alındığında `INC DI` mi artırılacaktı?
**Cevap:** `d2`'nin indisi SI olduğu için önce `INC SI` yapılır. `DI` ise iki kolun birleştiği `ortak` etiketinde artırılır.

Hangi dizinin bittiği `atla` etiketinde `CMP SI, n2` / `JE Ld1` ile anlaşılır (eşitlik `JZ` ya da `JE` ile denetlenir). `d2`'de eleman kaldıysa kalan sayı `n2 - SI`'dır: `MOV CX, n2`, `SUB CX, SI`. Her adımda iki bellek alanı arasında aktarım gerektiği için eleman önce AL'ye alınır. Döngü bitince `JMP Son` ile sona atlanır. `d1`'de eleman kaldıysa aynı işlemler BX ve `n1` ile yapılır. Programın tamamı (ekrandan, 01:40:00 ve 01:50:00):

```asm
myss      SEGMENT PARA STACK 'sta'
          DW 20 DUP(?)
myss      ENDS

myds      SEGMENT PARA 'dat'
n1        DW 7
n2        DW 6
d1        DB 7, 12, 64, 98, 104, 105, 125    ; BX
d2        DB -70, -10, 9, 17, 68, 90         ; SI
d3        DB 13 DUP(?)                       ; DI
myds      ENDS

mycs      SEGMENT PARA 'cod'
          ASSUME CS:mycs, DS:myds, SS:myss
MAIN      PROC FAR
          PUSH DS
          XOR AX, AX
          PUSH AX
          MOV AX, myds
          MOV DS, AX

          XOR BX, BX
          XOR SI, SI
          XOR DI, DI

don:      CMP BX, n1
          JAE atla
          CMP SI, n2
          JAE atla

          MOV AL, d1[BX]
          MOV AH, d2[SI]
          CMP AL, AH
          JL jd1
          MOV d3[DI], AH
          INC SI
          JMP ortak
jd1:      MOV d3[DI], AL
          INC BX
ortak:    INC DI
          JMP don

atla:     CMP SI, n2
          JE Ld1
          MOV CX, n2
          SUB CX, SI
L1:       MOV AL, d2[SI]
          MOV d3[DI], AL
          INC DI
          INC SI
          LOOP L1
          JMP Son

Ld1:      MOV CX, n1
          SUB CX, BX
L2:       MOV AL, d1[BX]
          MOV d3[DI], AL
          INC DI
          INC BX
          LOOP L2

Son:      RETF
MAIN      ENDP
mycs      ENDS
          END MAIN
```

Bu verilerle `d3` dizisi `-70, -10, 7, 9, 12, 17, 64, 68, 90, 98, 104, 105, 125` olur. Bu sonuç derste çalıştırılmadı; algoritma python ile aynı verilerle çalıştırılarak doğrulandı.

## 5. COM Tipi Program Yapısı

### 5.1 Neden COM?

COM, "compact" (sıkışık) programın kısaltmasıdır. EXE tipi programın başına 512 byte'lık bir başlık eklenir. Birden fazla segment arasında dallanan karmaşık işler için EXE elverişlidir. Ama derste yazılan programlar gibi küçük programlar için COM tipi vardır; başlık olmadığı için hemen 512 byte tasarruf edilir.

Bugünün bilgisayarlarında gigabaytlarca bellek varken birkaç yüz byte önemsiz görünebilir. Hoca, bu tasarrufun küçük donanımlarda önemli olduğunu örneklerle anlattı: giyilebilir teknolojiler, Bluetooth kulaklıklar, kalp pili, kanda dolaşıp ölçüm yapan küçük robotlar ve savaş alanına bırakılan, en fazla bir megabayt belleği olan kablosuz algılayıcı ağları (wireless sensor network). Bu tür sistemlerde küçük bellek yönetimini bilmek gerekir.

### 5.2 Bellek yerleşimi

EXE tipi programda yığın, veri ve kod için üç ayrı segment vardır. COM tipinde ise üç segmentin tamamı aynı yeri gösterir; tek bir segment vardır. 8086'da bellek en fazla 1 MB'tır ve kesimler 64K boyutundadır. Programa 0000h'den FFFFh'ye kadar giden 64K'lık tek bir kesim verilir; CS, SS ve DS bu kesimin başını gösterir (ekrandan, 02:10:00).

Kesim büyütülüp word'ler halinde bakıldığında yerleşim şöyledir (ekrandan, 02:15:00):

| Adres aralığı | İçerik |
|---|---|
| 0FFFEh - 0FFFFh | 0000h (otomatik konur) |
| 0FFFEh'den aşağı | Yığın, SP aşağı doğru iner |
| Ortadaki boş alan | Kod/veri ile yığın arasındaki boşluk |
| 0100h'den yukarı | Kod ve veri alanı, IP yukarı doğru ilerler |
| 0000h - 00FFh | PSP (Program Segment Prefix) |

- Segmentin en üst word'üne otomatik olarak 0000h konur. COM tipi program segmentler arası değil, segment içi işlem için kullanılır. EXE'de yığına önce DS değeri, sonra 0 konuyordu. COM'da veri segmenti ayrı olmadığı için yalnız 0 gerekir ve bu otomatik olarak yığındaymış gibi yerleştirilir.
- Segmentin başındaki 100h (256) byte'lık alan PSP'dir. Programın kullanacağı parametreler, program sonlandığında dönülecek adres ve yardımcı aktarım değerleri burada tutulur.
- Yığına bir şey atıldıkça SP aşağı kayar. Kod ve veri ise aşağıdan yukarı doğru yerleşir; kodun nerede çalıştığını gösteren IP yukarı doğru ilerler.
- Veri, kod ve yığının toplamı bu alana sığmalıdır. Yığın çok dolarsa kod alanına, kod çok uzarsa yığın alanına taşılabilir. IP ile SP'nin birbirine kavuşmaması, arada her zaman boş bir alan kalması gerekir. Bu alan yetmiyorsa COM değil EXE tipi program yazılır.

### 5.3 COM tipinin özellikleri

- Ana yordam `NEAR` tanımlanır. EXE'de segmentler arası çalışıldığı için `FAR` gerekiyordu; COM'da her şey segment içi olduğu için `NEAR` yeterlidir.
- Geri dönüş adresleri yığına programcı tarafından konmaz. EXE'deki beş satırlık hazırlık COM'da yoktur; dönüş ofseti 0000h otomatik olarak yığına konur.
- Hoca slayttaki bazı yazım hatalarını derste düzeltti: segmentin en üst adresi 0FFFFh, altındaki word 0FFFEh'dir; alt alanın adı "program status word" değil "program segment prefix"tir.

**Soru:** COM'da tek segment olduğuna göre `MOVSW`, `MOVSB` gibi ekstra segment kullanan dizi komutları kullanılamaz mı?
**Cevap:** Kullanılabilir. Veri segmenti ve yığın segmenti boş değildir, yalnızca kod segmentiyle aynı yeri gösterirler. Komut kümesindeki bütün komutlar COM'da da kullanılabilir. Dizi komutlarının örnekleri zaten iki tarafın da veri segmentinde olduğu şekilde çözülmüştü.

**Soru:** Burada yığın segmenti kullanılmadı mı, yığın için yer ayrılmadı mı?
**Cevap:** Yığın segmenti vardır, ama ayrı bir yer ayrılmaz. Kod ve veri alanından kalan her yer yığındır; yığın aşağı doğru iner ve ayrıca bir sınırı yoktur.

## 6. COM Tipi Sintaks 1

COM tipinin iki sintaksı vardır; bu derste Sintaks 1 anlatıldı. Slayttaki yapı (ekrandan, 02:20:00):

```asm
codesg    SEGMENT PARA 'kod'
          ORG 100h
          ASSUME CS:codesg, DS:codesg, SS:codesg
Bilgi:    JMP Basla
sayib     DB ?
sayiw     DW ?
          ....
BASLA     PROC NEAR
          ....
          RET
BASLA     ENDP
codesg    ENDS
          END Bilgi
```

- `ORG 100h` bir mnemonik değil, sözde komuttur (pseudo-instruction). Kodun hangi ofsetten başlayacağını söyler. PSP alanına girilmemesi için COM tipinde mutlaka yazılır ve `ASSUME`'un üstünde yer alır.
- `ASSUME` ile üç segment yazmacının da aynı segmente (`codesg`) bağlandığı mutlaka söylenir.
- Veri kod segmentinin içine yerleştirilmelidir. Sintaks 1'de veri kod bloğunun üstüne yazılır. Program en baştan çalışmaya başlayacağı için ilk satırda `JMP Basla` ile yordama atlanır. Aradaki satırlara veriler yerleştirilir.
- `Bilgi` yalnızca bir etikettir; sonundaki iki nokta etiket olduğunu gösterir. Assembly büyük/küçük harf duyarlı değildir.
- `NEAR` yordamdan `RETF` değil `RET` ile dönülür.
- `END` satırında yordamın adı değil `Bilgi` etiketi yazılır. Program `JMP`'nin bulunduğu yerden başlar ve oradan yordama atlar.

**Soru:** `Bilgi` yalnız bir etiketse neden `END Bilgi` yazılıyor?
**Cevap:** Sintaks böyledir. COM tipinde veri kodun önüne yerleştirildiği için program başlatılırken bu etikete atlanır; etiketteki `JMP` de yordama geçirir.

## 7. Örnek 3: -20'nin Altında Sıcaklık Var mı? (COM)

### 7.1 Soru ve akış diyagramı

Soru (ekrandan, 02:40:00):

> 1 yıl süresince günlük en düşük hava sıcaklığı bilgileri bulunan bir dizide -20'nin altında sıcaklık değeri olup olmadığını bulan COM tipi ASM programını yazınız.

Hoca tasarım için dünyada ölçülmüş en düşük sıcaklığın yaklaşık -90, en yüksek sıcaklığın yaklaşık 57 derece olduğunu söyledi (ekranda "max(en düşük) = -90", "max(en yüksek) = 57" diye yazıldı). Bu aralık byte'a sığar.

Dizi bir yılı kapsadığı için `n = 365`'tir. Akış (ekrandan, 02:40:00):

```text
START
  -> n = 365, i = 0, dizi[n] = {...}, esik = -20
  -> while (i < n && dizi[i] > esik)
       i++
  -> i == n ?
       T: sonuc = 0   (L1)
       F: sonuc = 1   (L2)
STOP
```

> **Hocanın vurgusu:** Böyle bir soru for ile çözülmez. 365 değerin ilki bile -21 olabilir; o zaman kalan 364 değere bakmaya gerek yoktur. Bulunduğu anda çıkılmalıdır. Bu yüzden iki koşullu bir while kurulur: dizinin içinde olunduğu ve elemanın eşikten büyük olduğu sürece dönülür.

While'dan çıkılmışsa iki sebep olabilir: ya `i == n`'dir (dizi bitti, -20'nin altında değer yok, `sonuc = 0`) ya da koşul bozulmuştur (bir değer bulundu, `sonuc = 1`).

**Soru:** Dizi sıralı mı? -20'yi gördükten sonra neden çıkıyoruz?
**Cevap:** Dizi sıralı değildir. Sorulan şey -20'nin altında bir sıcaklık olup olmadığıdır. Olmadığını anlamak için dizinin tamamını dolaşmak gerekir; olduğunu anlamak için bir tane bulmak yeterlidir.

> **Ders sonrası not:** Hoca bu cevapta "-20'nin altında veya -20 sıcaklığı bulmak yeterli" dedi. Soru "-20'nin altında" diye sorulmuştur ve yazılan kod (`JG`) yalnız -20'den küçük değerleri kabul eder; -20'nin kendisi sayılmaz.

### 7.2 Kodun yazılması

Kod Notepad++'ta yazıldı. Önce Sintaks 1 iskeleti kuruldu: `codesg SEGMENT PARA 'kod'`, `ORG 100h`, `ASSUME CS:codesg, DS:codesg, SS:codesg`, `basla: JMP SICAKLIK`, veriler, `SICAKLIK PROC NEAR ... RET`, `SICAKLIK ENDP`, `codesg ENDS`, `END basla`. Veriler: `n DW 365` (başka seçenek yok, 365 byte'a sığmaz), `dizi DB 365 DUP(?)`, `esik DB -20`, `sonuc DB ?` (ekrandan, 02:35:00).

`i` için SI kullanılır ve `XOR SI, SI` ile sıfırlanır. `n` CX'e alınır. Bir öğrenci bunun bir for olmadığını, CX'e atanmasa da olacağını söyledi; hoca katıldı, ama döngüyle ilgili değerlerin CX'te tutulmasının daha elverişli olduğunu ekledi. Eşik sabittir ve sürekli bir bellek alanıyla karşılaştırılacaktır; bu yüzden `MOV AL, esik` ile AL'ye alınır.

İlk koşul: `CMP SI, CX`. Eleman sayısı ve indis negatif olamaz, bu yüzden işaretsiz atlama kullanılır: `JAE L1`. İkinci koşul için elemanla eşik karşılaştırılır. Ekranda iki biçim yazıldı: `CMP dizi[SI], AL` ve `CMP AL, dizi[SI]` (ekrandan, 02:35:00). Hoca sonuçta `CMP AL, dizi[SI]` biçimini seçti ve yanına `; CMP AL, DADDR` notunu düştü; akümülatörün ilk operand olmasının her zaman daha elverişli olduğunu söyledi. <!-- BELİRSİZ: 02:34:59-02:35:47 arasında iki biçimin komut kümesinde bulunup bulunmadığı ve hangisinin daha hızlı olduğu konuşması altyazıda karışık; hoca "ikisi de işinizi görür" diyor. -->

AL ilk operand olunca koşul ters çevrilir: "dizi[i] > eşik" yerine "eşik > dizi[i]" denetlenir. Eşik dizi elemanından büyükse eleman -20'nin altındadır, yani aranan değer bulunmuştur ve doğrudan `L2`'ye atlanır. Değerler negatif olabildiği için işaretli atlama gerekir: `JG L2`.

**Soru:** Burada `JA` (jump above) olur mu?
**Cevap:** Asla olmaz; değerler negatif olabildiği için işaretli `JG` kullanılmalıdır.

Bulunamadıysa `INC SI` ile bir sonraki elemana geçilir (dizi byte tanımlı olduğu için 1 artırılır; double word olsaydı 4 artırılırdı) ve `JMP don` ile ilk karşılaştırmaya dönülür.

Hoca önce iki etiketi de yazdı: `L1: MOV sonuc, 0` / `JMP SON` ve `L2: MOV sonuc, 1`, ardından `SON: RET`. Sonra kodu sadeleştirdi: `sonuc` başta `DB 0` ile tanımlanırsa `L1` koluna gerek kalmaz, ilk koşul bozulduğunda doğrudan `SON`'a atlanır.

`L2` etiketi bir öğrencinin isteğiyle yeniden açıklandı. C'de while içinde kaç koşul olursa olsun hepsi AND ile bağlanır ve çıkışta hangi koşulun bozulduğu ayrıca denetlenir. Assembly'de her koşul ayrı ayrı denetlendiği için hangisinin bozulduğu zaten bilinir. Akış diyagramındaki `i == n` kutusu bu yüzden yukarı yedirilebilir: `i < n` bozulduğunda `i` ancak `n`'e eşit olabilir (birer birer artıyor), bu durumda doğrudan sonuca atlanır. İkinci koşul bozulduğunda da doğrudan `L2`'ye atlanır.

Son kod (ekrandan, 02:55:00; dizi deneme verisiyle):

```asm
codesg    SEGMENT PARA 'kod'
          ORG 100h
          ASSUME CS:codesg, DS:codesg, SS:codesg
basla:    JMP SICAKLIK
n         DW 5
dizi      DB -20, 25, 10, -40, 17
esik      DB -20
sonuc     DB 0
SICAKLIK  PROC NEAR
          XOR SI, SI
          MOV CX, n
          MOV AL, esik
don:      CMP SI, CX
          JAE SON
          CMP AL, dizi[SI]          ; CMP AL, DADDR
          JG L2
          INC SI
          JMP don
L2:       MOV sonuc, 1
SON:      RET
SICAKLIK  ENDP
codesg    ENDS
          END basla
```

**Soru:** Dizi byte tanımlandığı için `DUP(?)` ile -128 ile 127 arasında rastgele değerler mi atanır? İstenen aralık -90 ile 57 arasıydı.
**Cevap:** `DUP(?)` rastgele değer atamaz; bellekte ne varsa o kalır. İşletim sistemi belleği temizliyorsa DOSBox'ta genellikle sıfır görülür. Hoca 365 değeri tek tek yazamayacağı için bu kısaltmayı kullandı. Denerken `n`'i 5 gibi küçük bir değer yapıp elemanları elle yazmak gerekir.

## 8. COM Programını Derleme, Dönüştürme ve DEBUG ile İzleme

### 8.1 Derleme ve bağlama

DOSBox'ta önce `mount` ile disk bağlanır. DOSBox bilgisayarın C diskini kendiliğinden görmez; bağlama (mount), diski sisteme tanıtmaktır. Flash disk takıldığında otomatik yapılan iş budur, güvenli kaldırma ise unmount'tur.

Dosya `masm` ile hatasız derlendi. Bağlama aşamasında `.ASM` değil `.OBJ` dosyası `link` edilmelidir; bunu derste bir öğrenci hatırlattı. `link` "No stack segment" uyarısı verir. Hoca bunun assembly programı yazarken kabul edilebilecek tek uyarı olduğunu, COM tipinde yığın segmenti zaten bulunduğu için sorun olmadığını söyledi.

### 8.2 EXE'den COM'a

`dir` ile bakıldığında ASM, OBJ ve EXE dosyaları görülür. Oluşan EXE'ye 512 byte'lık başlık eklenmiştir ve bu dosya bu haliyle çalıştırılacak durumda değildir, çünkü program COM tipinde yazılmıştır. `exe2com` ile COM dosyasına dönüştürülür. Sonuçta COM dosyası 40 byte, aynı programın EXE'si 808 byte'tır. Kodun ve verinin byte'ları toplanınca 40 byte eder.

Aynı adlı hem EXE hem COM dosyası varsa ve uzantısız ad yazılırsa önce COM çalıştırılır. Program ekrandan okuma ya da ekrana yazma yapmadığı için çalışıp biter; sonucu görmek için DEBUG gerekir.

### 8.3 DEBUG ile inceleme

`debug` ile COM dosyası açılıp `u` (unassemble) yapıldığında kod 0100h'den başlar, çünkü `ORG 100h` yazılmıştır. İlk komut `JMP 010C`'dir. Ardından gelen satırlar anlamsız komutlar gibi görünür; bunlar aslında veri byte'larıdır. Kodu görmek için `u 010C` ile atlanılan yerden itibaren çözümleme yapılır. Veri `d ds:102` ile görüntülenir (ekrandan, 02:50:00).

Ekrandaki döküm (dizi `-20, -25, 10, 40, 17` iken) şöyledir: 0100h'de `EB 0A` (`JMP 010C`), 0102h'de `90` (`NOP`), 0103h'de `05 00` (`n = 5`), 0105h'den itibaren `EC E7 0A 28 11` (dizi), 010Ah'de `EC` (eşik -20), 010Bh'de `00` (sonuç). Kod 010Ch'de `33 F6` (`XOR SI, SI`) ile başlar ve 0127h'deki `C3` (`RET`) ile biter (ekrandan, 02:50:00). Hoca karakter sütununu da açıkladı: her byte'ın ASCII tablosunda yazdırılabilir bir karşılığı varsa o karakter, yoksa nokta gösterilir; örneğin 33h '3'e, 46h 'F'ye karşılık gelir.

Yazmaçlara bakıldığında SP'nin 0FFFEh'de olduğu görülür, çünkü en üst word'e 0000h konmuştur. IP 0100h'dedir. `t` (trace) ile adım adım çalıştırıldığında `XOR SI, SI`, ardından CX'e 5, AL'ye -20 (ECh) yüklenir. `JAE` DEBUG'da `JNB` olarak görünür: "büyük eşittir" ile "küçük değildir" aynı komuttur; slaytlarda da yan yana verilmişti. -25 elemanına gelince `JG` ile `L2`'ye atlanır ve `sonuc`'a 1 yazılır; DEBUG bu komutu `MOV BYTE PTR [010B], 01` olarak gösterir.

Hoca dizideki -25'i 25 yapıp programı yeniden derledi, bağladı, COM'a çevirdi ve çalıştırdı; `sonuc` 0 kaldı. Sonra bir elemanı -40 yaptı; bu kez `sonuc` 1 oldu (ekrandan, 02:55:00). Adımlar her seferinde aynıdır: derle, OBJ'yi bağla, `exe2com` ile çevir, DEBUG ile incele.

Sintaks 1'in bir sakıncası vardır: veri kodun önünde olduğu için veri değişince (örneğin dizi 6 elemanlı olunca) kodun başladığı adres ve her şey kayar. DEBUG'da `u 010C` gibi sabit adreslerle çalışılıyorsa bunların yeniden düzenlenmesi gerekir. Bunun için Sintaks 2 vardır.

**Soru:** DEBUG'da segment değerinin hep 075A olmasının bir sebebi var mı?
**Cevap:** Segmenti program çalıştırıldığında işletim sistemi verir. DOSBox'ta arka planda başka iş olmadığı için en müsait ilk segment hep aynıdır. Gerçek DOS'ta başka programlar da çalışsaydı farklı bir segment verilebilirdi.

**Soru:** Emu8086'da DOSBox'ta almadığım hataları alıyorum (örneğin yazmaç ile değişkeni karşılaştırırken), neden?
**Cevap:** Hoca Emu8086'yı hiç kullanmadığını, DOSBox'ın referans alındığını söyledi. Emu8086 daha çok tek satır kod yazıp sonucunu görmek içindir; baştan sona EXE ve COM programı yazmak için DOSBox önerilir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:25:00): Word tanımlı bir dizideki çiftlerin ve teklerin ortalamasını bulan EXE tipi ASM programını yazınız.

> **Çözüm:** Derste verildi (bölüm 2.6'daki kod). Toplamlar `DD` tanımlanır; tek/çift ayrımı `TEST AX, 0001h` + `JZ`, toplama `ADD WORD PTR [x], AX` + `ADC WORD PTR [x+2], 0`, ortalama `DIV` ile bulunur. Derste program çalıştırılmadı; dersteki dizi için sonuçlar python ile hesaplandı: dizide 5 tek (7FFFh, 70ABh, 7111h, 78C5h, 753Dh) ve 5 çift sayı vardır. Tek toplamı 24FBDh, tek ortalaması 7659h; çift toplamı 24AB6h, çift ortalaması 7557h olur. İki toplam da 16 biti aştığı için `DD` tanımı gereklidir.

**Soru 2** (ekrandan, 01:25:00): Verilen 2 tane küçükten büyüğe sıralı dizileri tek bir küçükten büyüğe sıralı diziye aktaran EXE tipi programı yazınız.

> **Çözüm:** Derste verildi (bölüm 4.3'teki kod). `d1 = 7, 12, 64, 98, 104, 105, 125` ve `d2 = -70, -10, 9, 17, 68, 90` için sonuç `-70, -10, 7, 9, 12, 17, 64, 68, 90, 98, 104, 105, 125` olur (python ile doğrulandı). Elemanlar negatif olabildiği için `JL`, indisler için `JAE` kullanılır.

**Soru 3** (ekrandan, 02:40:00): 1 yıl süresince günlük en düşük hava sıcaklığı bilgileri bulunan bir dizide -20'nin altında sıcaklık değeri olup olmadığını bulan COM tipi ASM programını yazınız.

> **Çözüm:** Derste verildi (bölüm 7.2'deki kod). Derste DEBUG ile denenen verilerde sonuç: `-20, -25, 10, 40, 17` için 1, -25 yerine 25 yazılınca 0, ardından bir eleman -40 yapılınca (`-20, 25, 10, -40, 17`) 1 (ekrandan, 02:50:00 ve 02:55:00).

**Soru 4** (derste sözlü, 00:35:49): AX'teki sayının tek mi çift mi olduğunu hangi komutla anlarsınız?

> **Cevap:** `TEST AX, 0001h`. Sonuç 0 ise (ZF = 1) sayı çifttir, `JZ` ile çift koluna atlanır. `SHR` de kullanılabilir, ama sayı bozulur.

**Soru 5** (derste sözlü, 00:39:20): Double word tanımlı `tek_top` değişkenine AX'teki word değer nasıl toplanır?

> **Cevap:** `ADD WORD PTR [tek_top], AX` ile düşük anlamlı word'e eklenir, `ADC WORD PTR [tek_top+2], 0` ile elde yüksek anlamlı word'e aktarılır.

**Soru 6** (derste sözlü, 02:42:22): Sıcaklık örneğinde eşikle eleman karşılaştırıldıktan sonra `JA` kullanılabilir mi?

> **Cevap:** Hayır. Sıcaklıklar negatif olabildiği için işaretli `JG` kullanılmalıdır.

## Dersin Toparlaması

Derste önce iki EXE örneğiyle program yazma pratiği yapıldı. İlk örnekte word değerlerin toplamının word'e sığmadığı, bu yüzden toplamların double word tanımlanıp `ADD`/`ADC` ve `WORD PTR` ile toplanması gerektiği, tek/çift ayrımının `TEST` ile yapıldığı ve `DIV`'in DX:AX'i böldüğü görüldü. İkinci örnekte iki sıralı dizi, iki koşullu bir while ve kalan elemanlar için LOOP ile birleştirildi; indisler için işaretsiz, negatif olabilen elemanlar için işaretli atlama kullanıldı ve iki bellek operandının aynı komutta kullanılamayacağı hatırlatıldı.

Dersin son bölümünde COM tipi program anlatıldı: tek 64K kesim, CS = DS = SS, 0000h-00FFh arası PSP, 0100h'den başlayan kod ve veri, 0FFFEh'den aşağı inen yığın, `NEAR` ana yordam ve `RET`. Sintaks 1'de veri kodun önüne konup `JMP` ile atlanır. Sıcaklık örneği COM olarak yazılıp `masm`, `link`, `exe2com` ve `debug` ile çalıştırıldı. Veri değişince adreslerin kayması sorununu çözen Sintaks 2 ve yordam tanımları sonraki derse bırakıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
