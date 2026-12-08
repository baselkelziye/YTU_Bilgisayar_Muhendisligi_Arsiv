# Ders 3 Genişletilmiş Notu: Çarpma ve Bölme, Dallanma, LOOP ve Mantıksal Komutlar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki dersin hatırlatması
- 2. Çarpma komutları: MUL ve IMUL
- 3. Bölme komutları: DIV ve IDIV
- 4. Dallanma komutları
- 5. Koşullu dallanma komutlarının sınıflandırılması
- 6. Dallanma örnekleri: if yapısının Assembly karşılığı
- 7. LOOP komutu
- 8. LOOP örneği: seri toplamı
- 9. Visual Studio'da satır içi Assembly ile çalıştırma
- 10. while örneği: EBOB hesabı
- 11. Bayraklarla ilgili komutlar
- 12. Mantıksal komutlar: NOT, OR, AND, XOR, TEST
- 13. Komut ve yazmaç seçimi üzerine son sorular
- Örnek Sorular

## 1. Önceki dersin hatırlatması

Ders, önceki derste görülen komut gruplarının kısa bir özetiyle başladı. Önce veri aktarım komutları (MOV türü komutlar), ardından aritmetik komutların ilk kısmı (toplama, çıkarma, bir artırma, karşılaştırma, negatifini alma) görülmüştü. Önceki dersin en önemli kazanımı instruction set'in nasıl okunacağının öğrenilmesiydi. Bundan sonra bir komutun nasıl çalıştığına bakmak için instruction set açılacak ve oradaki uyarılar dikkate alınacak. Bu derste aritmetik komutların daha karmaşık olanlarıyla, yani çarpma, işaretli çarpma, bölme ve işaretli bölmeyle devam edildi.

## 2. Çarpma komutları: MUL ve IMUL

### 2.1 MUL komutunun çalışması

MUL komutu her zaman tek bir operant alır. Diğer çarpan komutun kendi seçtiği gizli (örtük) operanttır. Operantın boyutuna göre iki durum vardır (ekrandan, 00:10:00):

- Operant byte ise: $AX \leftarrow AL \times Op$. Operant AL ile çarpılır, sonuç AX'te oluşur.
- Operant word ise: $DX:AX \leftarrow AX \times Op$. Operant AX ile çarpılır, sonucun düşük anlamlı kısmı AX'te, yüksek anlamlı kısmı DX'te oluşur.

Byte örneği şöyledir:

```text
MOV AL, 3
MOV DL, 5
MUL DL        ; AL * DL -> AX
              ; AX <- 15
```

Verilen: AL = 3, DL = 5. İşlem: AL ile DL çarpılır. Sonuç: AX = 15 (onluk). AL'deki 3 artık kaybolmuştur, çünkü sonuç AX'e, dolayısıyla AL'ye de yazılmıştır.

Word örneğinde amaç AX ile BX'i çarpıp 10 elde etmektir:

```text
MOV DX, 17h
MOV AX, 5
MOV BX, 2
MUL BX
```

Bu çarpımda AX gizli operanttır, bu yüzden yazılan komut yalnız `MUL BX`'tir. Hoca, `MUL AX, BX` diye bir komutun olmadığını, böyle yazılmaması gerektiğini özellikle söyledi. İşlem sonunda BX = 2 olarak kalır, çünkü operant bozulmaz. AX = 5 × 2 = 10 olur. En çok atlanan nokta ise DX'tir: DX = 0 olur. Sonucun yüksek anlamlı kısmı sıfır olduğu için DX'teki 17h kaybolur. DX 17h olarak kalsaydı bu, çarpım sonucunun yüksek kısmının 17h olduğu anlamına gelirdi.

Sonucun neden DX'e taşabileceğini görmek için AX = FFFFh ve BX = FF00h gibi büyük iki sayı düşünülebilir. Bunların çarpımı AX'e sığmaz, yüksek kısmı DX'e yazılır.

> **Hocanın vurgusu:** Word çarpmada DX'in eski değerinin kaybolduğunu genelde atlıyorsunuz. DX'te gerekli bir değer varsa çarpmadan önce yığına atın, çarpmadan sonra geri alın.

DX'teki 17h değerini korumak için `MOV DX,17h` satırından sonra ve MUL'den önce `PUSH DX`, MUL'den sonra `POP DX` yazılır. PUSH, DX'e değer atanmadan önce yazılırsa anlamsız olur. Önemli olan PUSH'un atamadan sonra, MUL'den önce yapılması ve işlem bitince mutlaka POP yapılmasıdır.

### 2.2 IMUL ve işaretli sayılar

IMUL, MUL'ün işaretli sayılar için olan biçimidir ve çalışması birebir aynıdır. Hoca burada sınıfa şu soruyu sordu: `MOV AX,0FFFFh` ve `MOV BX,1000h` için hangi sayı işaretlidir? Bir öğrenci önce BX dedi. Bunun üzerine hoca, onaltılık sayının başındaki 0'ın yalnız bir belirteç olduğunu hatırlattı: harfle başlayan onaltılık sayıların başına, değişken adıyla karışmasın diye 0 konur. Doğru karar ikilik karşılığa bakarak verilir. 0FFFFh'nin ikilik karşılığı 1111 1111 1111 1111'dir, en anlamlı biti 1'dir. 1000h ise 0001 0000 0000 0000'dır, en anlamlı biti 0'dır. Bu yüzden işaretli olan AX'tir. Önemli olan onaltılık ya da onluk gösterimin başı değil, ikilik gösterimin en anlamlı bitidir.

Sayılardan birinin negatif olma ihtimali varsa IMUL kullanılır. Bunun kararı problemin metninden çıkarılır. Hocanın örneklerinde bir gruptaki çocukların yaşlarının çarpımı negatif olamayacağı için MUL ile, bir şehirde bir yıl boyunca ölçülen sıcaklıklar negatif olabileceği için IMUL ile hesaplanır.

**Soru:** İşaretsiz sayılarda IMUL kullanırsak ne sorun olur? **Cevap:** IMUL sayıları işaretli kabul eder, en anlamlı biti işaret biti sayar. Bu yüzden pozitif yönde 65 bin yerine 32 bin farklı sayı yazılabilir, yani sayı aralığı daralır. Ayrıca instruction set'e bakılırsa IMUL'ün daha fazla clock cycle sürdüğü, yani daha yavaş çalıştığı görülür. Sayıların işaretsiz olduğu biliniyorsa MUL varken IMUL kullanmanın anlamı yoktur.

## 3. Bölme komutları: DIV ve IDIV

### 3.1 Byte boyutlu bölme

DIV de tek operant alır. Operantın ne olabileceği (yazmaç, değişken adresi, sabit) instruction set'ten okunmalıdır. Hoca bunun için `MUL 2` ya da değişken adresiyle çarpma yazılıp yazılamayacağını öğrencilere instruction set'ten bakmaları için bıraktı. Operant byte ise (ekrandan, 00:25:00):

- Bölünen: AX
- Bölen: operant
- Bölüm: AL
- Kalan: AH

8086'da virgüllü işlem olmadığı için bölme tam sayı bölmesidir ve her zaman bir kalan oluşur. Hocanın byte örneği şuydu:

```text
MOV AH, 11h
MOV AL, 0AAh
MOV CL, 2h
DIV CL        ; AX = 11AAh, 2'ye bölünür
              ; bölüm -> AL, kalan -> AH
```

AH ve AL birlikte AX'i, yani 11AAh'yi oluşturur. Bu sayı 2'ye bölünür; bölüm AL'ye, kalan AH'ye yazılır. AL'deki AAh ve AH'deki 11h artık kaybolmuştur. Örneğin AX önce 3'e, sonra 2'ye bölünecekse, ilk bölmeden sonra AX artık ortada olmadığı için ikinci bölme yapılamaz. Bunların kontrolü tamamen programcıdadır.

> **Ders sonrası not:** Bu örneğin sonucu derste hesaplanmadı. AX = 11AAh = 4522'dir ve 4522 / 2 = 2261 = 8D5h olur. Bu bölüm AL'ye (en çok 255) sığmadığı için 8086 büyük olasılıkla bölme taşması (divide overflow) kesmesi üretir. Byte bölmede bölümün 255'i aşmaması gerekir.

### 3.2 Word boyutlu bölme

Operant word ise sayının yüksek anlamlı kısmı DX'ten, düşük anlamlı kısmı AX'ten alınır. DX:AX operanta bölünür; bölüm AX'te, kalan DX'te oluşur. Burada belirleyici olan bölünenin değil operantın boyutudur. Bir byte'tan büyük her sayı word'dür. Hoca örnek olarak 0100h'nin onluk karşılığını sordu; öğrenciler 256 dedi. Bu, 255'ten büyük olduğu için word'dür.

Ardından şu örnek yapıldı:

```text
MOV CX, 0100h   ; 256
SUB DX, DX      ; DX = 0
MOV AX, 1000h   ; 4096
DIV CX
```

<!-- BELİRSİZ: Bu örneğin yazıldığı an karelerde yok. Değerler altyazıdan (CX = 256, AX = 1000h = 4096, sonuç 16) kuruldu. -->

DX'i sıfırlamanın bir yolu olarak, önceki derste görülen `SUB DX,DX` kullanıldı. Hoca, kodlarda bu tür farklı gösterimlerle karşılaşılacağını söyledi. Verilen: DX = 0, AX = 4096, CX = 256. İşlem: DX:AX / CX = 4096 / 256. Sonuç: AX = 16, DX = 0. Kalan olmadığı için DX şans eseri aynı kaldı, ama genelde değişir.

> **Hocanın vurgusu:** Word bölmede DX'in değeri mutlaka önceden ayarlanmalıdır. Operant byte ise AX, word ise DX:AX bölünür; burada bakılan şey operantın boyutudur.

**Soru:** Instruction set'te DIV iki operantla gösteriliyor, ama siz iki operantla kullanmayın dediniz. **Cevap:** Instruction set'teki açıklamaları inceleyip nasıl kullanıldığına tekrar bakın; oradaki açıklamalar önemlidir.

### 3.3 İki word'lük bir sayının bölünmesi

**Soru:** Daha büyük sayılarda bölünen olarak DX ve AX'i kullanıyoruz. Bu değerleri nasıl atıyoruz, sayıyı ortadan bölüp ayrı ayrı mı? **Cevap:** Hoca bu soruyu bir örnekle cevapladı. Bir değişkende iki word'lük bir sayı olsun: 1234ABCDh. Bu sayıyı alabilecek tek bir yazmaç yoktur, ama büyük boyutlu bir değişkene konabilir (değişken tanımlama sonra görülecek). Bölmenin gizli operantı DX:AX olduğu için sayının yüksek kısmı DX'e, düşük kısmı AX'e gelmelidir:

```text
MOV AX, WORD PTR sayi      ; düşük anlamlı word: ABCDh
MOV DX, WORD PTR sayi+2    ; yüksek anlamlı word: 1234h
```

`sayi` değişkenin 0. byte'ını gösterir, `sayi+2` ise 2. byte'ın başını gösterir. Bu iki satırdan sonra AX = 0ABCDh, DX = 1234h olur ve sayı istenen operanta bölünebilir.

### 3.4 IDIV ve sıfıra bölme

IDIV, işaretli sayılar için bölmedir. İşaretli bölme işaretsiz bölmeden belirgin şekilde yavaş çalışır. Bu yüzden sayı işaretsizse mutlaka DIV kullanılır; sayı işaretliyse zaten DIV kullanma imkanı yoktur.

**Soru:** Bir sayıyı sıfıra bölünce hata alıyoruz, değil mi? **Cevap:** Evet, sıfıra bölmede "divide by zero" hatası alınır. Program istisna (exception) üretip yarıda kesilir. 8086 mimarisinde bunu ele alacak bir mekanizma olmadığından büyük olasılıkla işletim sistemi programı kapatır.

## 4. Dallanma komutları

### 4.1 Dallanma ne işe yarar

Komut gruplarının üçüncüsü dallanma komutlarıdır. Programın akışını değiştiren komutlardır (ekrandan, 00:35:00). Önceki derste görülen CMP iki operantı birbirinden çıkarır ve sonuç bayraklarda oluşur. CMP'den sonra bayraklardaki sonuca göre dallanmalar yapılır.

C'deki if'in de aslında bir dallanma olduğu hatırlatıldı: koşul doğruysa bir kola, yanlışsa else koluna gidilir. if'te yalnız doğru/yanlış vardır, burada ise çok çeşitli karşılaştırmalar yapılabilir: sonuç sıfır mı, küçük mü büyük mü, gibi. Bunlar hem işaretli hem işaretsiz sayılar için vardır.

Programın kodu kod segmentinde durur ve hangi satırın çalıştığı IP (instruction pointer) yazmacıyla tutulur. Dallanma komutlarıyla yukarı ya da aşağı zıplanınca IP'nin değeri de değişir. C'de kullanılmaması öğütlenen goto komutunun tam karşılığı alt seviyede vardır ve burada kullanılmadan iş çözülemez. C'deki while gibi hazır yapılar burada yoktur; while benzeri bir yapı kurmak için dallanma komutlarıyla kendi yapınızı oluşturmanız gerekir.

Koşullu dallanma bir koşula bağlıdır (A, B'den küçükse, A'dan B çıkınca sıfır oluyorsa gibi). Bu koşulu oluşturmak için önce CMP kullanılır, sonra dallanılır. Koşulsuz dallanma ise goto gibidir, koşul olsa da olmasa da zıplar; öncesinde CMP gerekmez.

### 4.2 Aynı makine koduna sahip komutlar

Bazı komutların mnemonic'leri farklı olsa da arkadaki object kodları aynıdır. Örneğin:

```text
MOV AX, 2
MOV BX, 2
CMP AX, BX     ; AX - BX = 0, sonuç bayraklarda
```

Çıkarma sonucu sıfır olduğu için zero bayrağına bağlı dallanma (JZ) da, eşitlik dallanması (JE) da kullanılabilir. İkisi aynı anlama gelir.

### 4.3 Koşullu dallanmanın menzili

Koşullu dallanma komutuyla yukarı doğru 128 byte, aşağı doğru 127 byte'lık bir alana zıplanabilir (ekrandan, 00:40:00). Bu byte'lar, aradaki komutların (MOV, ADD, SUB, INC gibi) object kod karşılıklarının kapladığı byte'lardır. Hoca örnek olarak MOV'un 5, ADD'in 2, SUB'ın 7, INC'in 3 byte tuttuğunu varsaydı (değerleri gerçek değil, örnek olsun diye uydurduğunu söyledi).

**Soru (hocanın sorusu):** Bir while bloğu içinde yazdığım kod 128 byte'a sığmıyorsa ne yaparım? **Cevap:** Bir öğrenci optimizasyon önerdi, bu da doğru cevaptır. Optimizasyon yeterli değilse koşullu dallanma ile önce yakındaki bir JMP'nin üzerine zıplanır, sonra o JMP ile istenen yere gidilir. JMP de yetmezse daha yukarıya bir JMP daha konur. Bunlar programcının becerisine kalmıştır.

## 5. Koşullu dallanma komutlarının sınıflandırılması

Dallanma komutları iki gruba ayrılır (ekrandan, 00:45:00):

- Koşulsuz dallanma: JMP.
- Koşullu dallanma:
  - Basit koşullu dallanma komutları (tek bir bayrağa bakar).
  - Birden fazla bayrağın durumuna göre dallanan komutlar:
    - İşaretsiz sayılar için (Above/Below).
    - İşaretli sayılar için (Greater/Less).

Ekrandaki tablo şöyledir:

| Grup | Komutlar |
|---|---|
| Basit koşullu | JZ/JE, JNZ/JNE, JS, JNS, JO, JNO, JP/JPE, JNP/JPO |
| İşaretsiz (Above/Below) | JB/JNAE/JC, JA/JNBE, JAE/JNB/JNC, JBE/JNA |
| İşaretli (Greater/Less) | JL/JNGE, JNL/JGE, JLE/JNG, JG/JNLE |

Aynı hücrede `/` ile ayrılan komutlar aynı anlama gelir.

### 5.1 Basit koşullu dallanma komutları

Bu komutların hepsinden önce bir `CMP op1, op2` vardır ve op1'den op2 çıkarılır.

- JZ / JE: sonuç sıfırsa, yani operantlar eşitse dallanır.
- JNZ / JNE: sonuç sıfır değilse, yani eşit değillerse dallanır.
- JS: sign (işaret) bayrağı 1 ise, yani sonuç negatifse dallanır. Hoca bunu "op1, op2'den küçük mü?" diye kullanılabilecek bir komut olarak anlattı.
- JNS: sonuç negatif değilse dallanır; hocaya göre op1 ≥ op2 durumunun karşılığıdır.
- JO / JNO: overflow (taşma) bayrağına göre dallanır.
- JP / JPE ve JNP / JPO: parity bayrağına göre dallanır. JP ile JPE (parity even) aynı, JNP ile JPO (parity odd) aynıdır.

> **Ders sonrası not:** Hoca parity komutlarını "çıkarma sonucu çift mi tek mi" diye anlattı (CMP 5,3 örneği). Parity bayrağı (PF) sonucun çift ya da tek sayı olmasını değil, sonucun düşük anlamlı byte'ındaki 1 bitlerinin sayısının çift olup olmadığını gösterir. Bir sayının çift olup olmadığı en düşük bitine bakılarak anlaşılır. Ayrıca JS ile "op1 < op2" kararı yalnız taşma olmadığında doğrudur; işaretli karşılaştırma için JL, işaretsiz için JB kullanılması büyük olasılıkla daha güvenlidir.

### 5.2 Birden fazla bayrağa bakan komutlar

Bu komutlar birden fazla bayrağın durumuna göre karar verir.

> **Hocanın vurgusu:** Her yıl sınavda "şu komut (ör. JNA) hangi bayrakların ne şekilde değişmesine göre hareket eder?" gibi sorular soruluyor. Cevap instruction set açılıp bakılarak verilir ve tek bir bayrak söylemek yetmez, çünkü bu komutlar birden fazla bayrağa bakar.

İşaretsiz sayılar (en küçük değeri sıfır olan sayılar) için Above/Below komutları kullanılır. Below "aşağısında", yani küçük demektir. JB (op1, op2'den küçükse), JNAE (büyük ya da eşit değilse) ve JC (carry varsa) aynı anlama gelir. JA (yukarısındaysa) ile JNBE (aşağısında ya da eşit değilse) aynıdır.

İşaretli sayılar (negatif de pozitif de olabilen) için Greater/Less komutları kullanılır:

- JL: küçükse; JNGE: büyük ya da eşit değilse. İkisi aynıdır.
- JNL: küçük değilse; JGE: büyük ya da eşitse.
- JLE: küçük ya da eşitse; JNG: büyük değilse.
- JG: büyükse; JNLE: küçük ya da eşit değilse.

Hoca ayrıca JMP'nin "JUMP" diye yazılmaması gerektiğini, MOV'un da "MOVE" olmadığını hatırlattı; mnemonic'lerde U ve E yoktur.

**Soru:** JG ile JNLE arasında hiç fark yok mu? **Cevap:** Yok, birebir aynı komutlardır, object kod karşılıkları da aynıdır. Derleyici ikisinin de aynı kapıya çıktığını bilir. İki ad, programı okuyan kişinin CMP'yi daha iyi anlamlandırabilmesi için vardır: bazen "büyüktür" diye, bazen "küçük ya da eşit değildir" diye kontrol etmek akışa daha uygundur. Bunun neden böyle tasarlandığı sorusunun cevabı yoktur; tasarımcılar böyle yapmıştır.

**Soru:** Bu jump komutlarını label ile mi kullanıyoruz? **Cevap:** Evet, label (etiket) ile kullanılır; nasıl kullanıldığı örneklerle gösterildi.

## 6. Dallanma örnekleri: if yapısının Assembly karşılığı

Dallanma denince akla bir if gelmelidir ve her zaman önce akış diyagramı çizilir. Hoca üç örnek yaptı ve üçünün de kritik olduğunu, bunlar anlaşılmazsa sonrasının havada kalacağını söyledi.

> **Hocanın vurgusu:** Bu üç dallanma örneğini çok iyi anlayın; dallanma komutları anlaşılmazsa her şey havada kalır.

### 6.1 İki kolu dolu if

Akış diyagramı (ekrandan, 00:55:00):

```text
            AX == 0 ?
     T /             \ F
   [BX = 1]        [BX = 2]
        \             /
         +-----+-----+
               |
           [CX = 5]
               |
```

Bu, daha uzun bir programın küçük bir kesitidir. Koşul doğruysa BX = 1, yanlışsa BX = 2 yapılır; iki kol orta noktada birleşir ve her durumda CX = 5 yapılır. Hoca ilk komutun ne olması gerektiğini sordu; bir öğrenci CMP dedi. Akışa üç etiket verildi: true kolu L1, false kolu L2 ve birleşme noktası Son. Kod şöyledir (ekrandan, 01:00:00):

```text
      CMP AX, 0
      JE  L1
      MOV BX, 2
      JMP Son
L1:   MOV BX, 1
Son:  MOV CX, 5
```

`JE` yerine `JZ` de yazılabilir; sonuç sıfırsa da operantlar eşitse de aynı kapıya çıkar. AX sıfıra eşitse L1'e zıplanır. Eşit değilse hemen alttaki satırdan devam edilir. C'deki if'te then kolu if'in hemen altındadır, else kolu başka yerdedir; burada ise eşitse zıplanır, eşit değilse alttan devam edilir. False kolunda BX'e 2 atandıktan sonra hemen CX'e 5 yazılamaz, çünkü true kolu da CX'e 5 atayacaktır. Bu yüzden `JMP Son` ile birleşme noktasına zıplanır. Etiketlerden sonra mutlaka iki nokta konur.

İzleme 1 (AX = 2): `CMP AX,0` çalışır, eşit olmadığı için `JE` zıplamaz, `MOV BX,2` çalışır, `JMP Son` ile Son'a zıplanır ve `MOV CX,5` çalışır. Sonuç: BX = 2, CX = 5.

İzleme 2 (AX = 0): `CMP AX,0` çalışır, eşit olduğu için L1'e zıplanır, `MOV BX,1` çalışır. Altta bir etiket olması önemli değildir; oraya zıplanmadığı sürece program yukarıdan aşağıya akar. `MOV CX,5` çalışır. Sonuç: BX = 1, CX = 5.

**Soru:** Koşul yanlış olduğunda yalnız hemen alttaki tek satır mı çalışıyor, yoksa bir sonraki JMP'ye kadar mı? **Cevap:** Alttaki satır çalışır, sonra onun altındaki satıra geçilir ve böyle devam eder. Bu satırlardan biri JMP ise onun gösterdiği yere zıplanır. C'deki süslü parantezler ya da Python'daki girinti gibi bir blok yapısı yoktur.

**Soru:** CMP'nin altında koşul yanlışsa alttan devam edilmesi bir standart mı? **Cevap:** Evet. Koşul gerçekleşiyorsa zıplar, gerçekleşmiyorsa alttan devam eder. Bu bütün jump komutları için geçerlidir.

**Soru:** False kolunda birden fazla satır varsa program bunu nasıl anlar? **Cevap:** Örneğin `MOV BX,2` altına `MOV DX,2` eklenirse akış önce birini, sonra diğerini çalıştırır, sonra JMP ile sona zıplar. Zıplamasa aşağı doğru akmaya devam ederdi. Kolda çok satır olması sorun değildir.

**Soru:** if içinde iki farklı kontrol (and / or) yapabilir miyiz? **Cevap:** Evet, bunlar ileride yapılacak; şimdilik basit örneklerle başlanıyor.

### 6.2 False kolu boş if

İkinci örnekte AX sıfırsa BX = 1 yapılır, değilse hiçbir şey yapılmaz; her durumda sonunda CX = 5 olur. İlk akla gelen çözüm şudur (ekrandan, 01:05:00):

```text
      CMP AX, 0
      JE  A1
      JMP A2
A1:   MOV BX, 1
A2:   MOV CX, 5
```

Aynı işi daha kısa yapan çözüm koşulu ters çevirmektir:

```text
      CMP AX, 0
      JNE A2
      MOV BX, 1
A2:   MOV CX, 5
```

Eşit değilse A2'ye zıplanır; eşitse alttan devam edilip BX'e 1 atanır. JE ve JNE istenildiği gibi kullanılabilir, ama biri 5 satır, diğeri 4 satırdır.

> **Hocanın vurgusu:** Bir kol boşsa önce boş kolun üzerinden zıplayıp dolu kolun işini yapın. Aynı işi gören 4 satırlık kod varken 5 satır yazmayın.

**Soru:** Son örnekte `MOV BX,1`'den sonra `JMP A2` dememiz gerekmiyor mu? **Cevap:** Gerekmiyor. `JMP A2` bir sonraki satıra zıplar; bu satır olmasa da program zaten alttaki satırı (A2) çalıştırır. Akış hep aşağıya doğrudur. C'deki gibi bloklar yoktur; burada CMP bir if değil, bir çıkarma işlemidir ve if yapısı mevcut jump komutlarıyla programcı tarafından kurulur.

**Soru:** Sonda CX'e 5 atamak yerine bir CMP daha olsaydı ona da label verip jump mu yapmamız gerekir? **Cevap:** Evet; if içinde if gibi iç içe yapılar da yapılacak. Sınavlarda while içinde if, while içinde while ve for gibi iç içe yapılar sıkça istenir. Önce temel mantık kavranmalıdır.

### 6.3 True kolu boş if

Üçüncü örnekte true kolu boştur: AX sıfırsa bir şey yapılmaz, değilse BX = 1 yapılır; sonunda CX = 5 olur (ekrandan, 01:10:00). Hoca C'de true kolunu boş bırakmayı deneyen olup olmadığını sordu ve bunun derleyicinin Assembly'ye çevirme biçimiyle ilgili olduğunu söyledi. Kural yine aynıdır: boş kolun üzerinden atlanır, dolu kol yazılır (ekrandan, 01:15:00):

```text
         CMP AX, 0
         JE  Label1
         MOV BX, 1
Label1:  MOV CX, 5
```

İzleme 1 (AX = 5): CMP çalışır, eşit olmadığı için JE zıplamaz, `MOV BX,1` ve ardından `MOV CX,5` çalışır; dört satırın hepsi çalışmış olur. Label1 adlı satıra zıplamadan alttan gelindiği halde o satırın çalışması sorun değildir. Etiketin yalnız zıplamalarda bir önemi vardır. Akış programcı tarafından tasarlanır; istenirse false kolunun yarısından true koluna, oradan geri false koluna bile zıplanabilir.

İzleme 2 (AX = 0): eşit olduğu için `MOV BX,1` atlanır, doğrudan `MOV CX,5` çalışır.

Hocanın görmek istemediği yazım şudur:

```text
      CMP AX, 0
      JE  L1
      JNE L2
L2:   MOV AX, 2
```

Bu yazımda sanki iki kol varmış gibi hem true hem false durumuna ayrı ayrı zıplatılır. Oysa `JNE L2`'nin hedefi zaten bir alt satırdır; bu satır olmasa da program oradan devam eder. Birine zıplatın, diğeri zaten alttan devam eder.

**Soru:** C'de true kolunu neden boş bırakmamamız gerektiğini anlamadım. **Cevap:** Alt seviye programlamada true kolunu boş bırakmakta bir sorun yoktur. Hocanın açıklamasına göre derleyici bu durumu 5 satırlık biçimle derlediği için sizi karşılaştırmayı değiştirmeye yönlendirir. Aynı iş 4 satırla da 5 satırla da yapılabilir; 5 satırlık biçim daha uzun sürer ve daha çok bellek kaplar.

## 7. LOOP komutu

Molanın ardından çevrim komutlarıyla devam edildi. LOOP komutu yüksek seviyedeki for komutunun tam karşılığıdır. Çalışması için döngünün kaç kez döneceği önemlidir. Bu sayı count register'da, yani CX'te tutulur. CX 10 ise döngü 10 kez, 20 ise 20 kez döner.

Örnek: 1'den 5'e kadar sayıların toplamı. Akış diyagramında toplam = 0 yapılır, i = 1'den 5'e kadar birer artırılarak toplam = toplam + i hesaplanır. Döngünün kaç kez döneceği bellidir: 1, 2, 3, 4, 5, yani 5 kez. Bu 5, CX'e konur. i 2'den başlayıp 5'e gitseydi tekrar sayısı programcı tarafından hesaplanırdı (5 − 2 + 1). Kod şöyledir (ekrandan, 01:40:00):

```text
      MOV toplam, 0
      MOV CX, 5
      MOV SI, 1
L1:   ADD toplam, SI
      INC SI
      LOOP L1
```

`toplam` diye bir değişken olduğu varsayılır. `MOV toplam,0` gibi bir komutun var olup olmadığını öğrenmek için instruction set'te `MOV daddr, idata` (değişken adresine 8 ya da 16 bitlik sabit) biçimi aranır.

Çevrim değişkeni i için bir yazmaç seçilir. Köşeli parantez içinde kullanılabilen yazmaçlar SI, DI ve BX'tir (öğrenciler SI ve DI'yi, bir öğrenci de BX'i söyledi). Köşeli parantez yoksa herhangi bir yazmaç kullanılabilir, ama çevrim değişkenleri için genelde bu üçünden biri seçilir. Burada i yerine SI kullanıldı. ADD birinci ve ikinci operantı toplayıp sonucu birinci operanta yazar. Assembly'de i'yi otomatik artıran bir yapı olmadığı için `INC SI` ile artırılır.

LOOP'un çalışması şöyle izlendi: LOOP çalışınca CX'e bakar, zıplamadan önce CX'i bir azaltır. CX 5'ten 4'e iner ve zıplar; sonra 3, 2, 1 olur. CX 1 iken LOOP onu 0 yapar; CX sıfır olduğunda artık zıplamaz ve alttan devam eder.

**Soru:** C'deki döngüden farkı var mı? C'de i'yi 2'şer artırabiliyoruz, burada SI'dan bağımsız olarak CX'te ne varsa o kadar mı döner? **Cevap:** Evet, döngünün kaç kez döneceği önceden hesaplanıp CX'e konmalıdır. i'nin 2'şer artması isteniyorsa `ADD SI,2` yazılır, ama bu LOOP'un CX'i 2'şer azaltacağı anlamına gelmez. Döngü sayısını, döngüye girmeden önce programcı belirler.

## 8. LOOP örneği: seri toplamı

### 8.1 Problem ve akış diyagramı

Problem (ekrandan, 01:55:00): $x \in [1,5]$ ve $n \in [1,6]$ olmak üzere

$$T = 1 + x + \frac{x^2}{2} + \frac{x^3}{3} + \dots + \frac{x^n}{n}$$

T kaçtır? Bir öğrenci slayttaki ikinci terimin paydasının yanlış yazıldığını fark etti; $\frac{x^2}{2}$ olması gerekiyordu ve hoca düzeltti.

> **Hocanın vurgusu:** Her zaman önce akış diyagramı çizilir. Sonra akış diyagramındaki her değişken için hangi yazmacın kullanılacağı belirlenir.

Akış diyagramı şöyledir: START, n = 6 ve x = 5 okunur; T = 1, xk = x yapılır; i = 1'den n'ye kadar döngüde T = T + xk / i ve xk = xk × x hesaplanır; döngü bitince STOP. Hoca algoritmanın kendisinin BBG dersinde öğrenildiğini varsayarak hızlı geçti. Bu sebeple BBG ile bu dersin çakışmasının doğal olduğunu, algoritması kurulamayan bir problemin Assembly karşılığının da yazılamayacağını söyledi.

Yazmaç seçimi:

- n → CX (döngü sayısı)
- x → SI
- xk → AX (sürekli çarpma yapılacak ve çarpmanın gizli operantı AX'tir)
- T → BX
- i → DI

Bu küçük programda bile beş yazmaç kullanılmış olur.

### 8.2 Değer aralığının anlamı

Aralıkların (1-5, 1-6) bir amacı vardır: T'nin alabileceği en büyük değere göre T'nin tipi seçilir ki taşma olmasın. n = 6, x = 5 için T = 3444 bulunur (ekrandan, 01:55:00). Hoca bunun kaç byte'ta tutulabileceğini sordu. 1 byte'ın en büyük değeri 255, 2 byte'ın en büyük değeri 65535'tir. 3444 < 65535 olduğu ve değerler negatif olamadığı için T 2 byte'lık bir yazmaca sığar.

> **Hocanın vurgusu:** 2 byte'ın alabileceği en büyük değer olan 65535'i ezberleyin.

### 8.3 Kodun kurulması

Kod adım adım şöyle kuruldu (ekrandan, 01:55:00; DI'nin ilk değeri ekrandaki tahtada yok, Visual Studio'daki kodda var, ekrandan, 02:05:00):

```text
      MOV CX, 6       ; n
      MOV SI, 5       ; x
      MOV BX, 1       ; T = 1
      MOV AX, SI      ; xk = x
      MOV DI, 1       ; i = 1
      MOV DX, 0
L1:   PUSH AX         ; xk korunur
      DIV  DI         ; AX = xk / i
      ADD  BX, AX     ; T = T + xk / i
      POP  AX         ; xk geri alınır
      MUL  SI         ; xk = xk * x
      INC  DI         ; i = i + 1
      LOOP L1
```

Adımların gerekçeleri:

- Önce bölme yapılır, sonra toplanır (işlem önceliği). `DIV DI` word bölme olduğu için DX:AX ikilisi DI'ye bölünür. Amaç yalnız AX'i (xk) bölmektir, bu yüzden DX önceden sıfırlanır. DX sıfır değilse AX'ten taşmış, iki word'lük daha büyük bir sayı bölünmüş olur.
- Bölme sonucu AX'e yazılır ve xk kaybolur. Ama xk sonraki adımda x ile çarpılacaktır. Bu yüzden bölmeden önce `PUSH AX` ile yığına atılır.
- `ADD BX,AX` ile T güncellenir. Hoca önce yanlışlıkla MOV yazdı, sonra ADD olarak düzeltti. Hoca, toplamda taşma olup olmayacağını sordu; öğrenciler taşmayacağını söyledi. T en çok 3444 olduğu için BX taşmaz, bu yüzden elde ile toplama (ADC) gerekmez.
- `POP AX` ile xk yığından geri alınır; yığın yeniden boşalır.
- `MUL SI` ile AX ve SI çarpılır, sonuç DX:AX'te oluşur. Bu aralıkta sonuç AX'e sığdığı için DX'in önemi yoktur ve xk güncellenmiş olur.
- `INC DI` ile i bir artırılır ve `LOOP L1` ile döngü tekrarlanır. L1 etiketi, AX'in değeri hazırlandıktan sonraki satıra, yani PUSH'a konur.

### 8.4 Örnekle ilgili sorular

**Soru:** Bu algoritmada PUSH ve POP'u neden kullandık? **Cevap:** Bölmede DX:AX bölünür; sonuç AX'e yazılır. Örneğin AX = 15, DI = 3 ise 15 / 3 = 5 bulunur ve AX = 5 olur. Akış diyagramındaki işlem "xk = xk / i" değildir; bölüm T'ye eklenecek, xk ise sonraki adımda tekrar kullanılacaktır. Bu yüzden AX'teki 15 korunmalıdır. PUSH ile yığına atılır, bölüm (5) T'ye eklenir (T = 1 ise 6 olur), sonra POP ile 15 geri alınır ve x ile çarpılır. Yığın, değeri atıp geri almak için korumalı ve uygun bir yerdir.

**Soru:** Etiketi bir üst satıra (MOV DX,0'ın üstüne) taşımak daha güvenli olmaz mıydı? **Cevap:** Mantıksal olarak programın akışını etkilemez, ama gereksizdir. Örneğin 15 / 4 = 3, kalan 3 olur ve DX = 3 olur; DX sıfırlanmadan bölmeye dönülse sorun çıkar. Ancak bölmeden sonra MUL yapılır ve SI ile AX'in çarpımı bu aralıkta AX'e sığdığı için MUL DX'i her seferinde sıfırlar. Bu yüzden döngünün başına dönüldüğünde DX zaten sıfırdır. Döngü 250 milyon kez dönse, her turda fazladan bir sıfırlama boşuna iş olurdu.

> **Ders sonrası not:** n = 6 için son turda (i = 6) yapılan `MUL SI` ile xk = 15625 × 5 = 78125 olur ve bu değer AX'e sığmaz (DX = 1 olur). Bu, döngü bittiği ve bu değer bir daha kullanılmadığı için sonucu etkilemez. Python ile tam sayı bölmesiyle yapılan hesap da n = 6 için 3444, n = 5 için 840 verdi.

## 9. Visual Studio'da satır içi Assembly ile çalıştırma

Hoca, yazılan kodların "farazi bir dil" gibi algılanmaması için örneği Visual Studio'da bir C++ projesinde satır içi (inline) Assembly olarak yazıp çalıştırdı (ekrandan, 02:05:00). Henüz veri ve yığın segmentleri ayrıca görülmediği için tam bir Assembly programı yerine C dosyası içinde `__asm` bloğu kullanıldı:

```c
int main() {
    short n = 6, x = 5, T;
    __asm {
        MOV CX, n
        MOV SI, 5
        MOV BX, 1
        MOV AX, SI
        MOV DI, 1
        MOV DX, 0
    L1: PUSH AX
        DIV DI
        ADD BX, AX
        POP AX
        MUL SI
        INC DI
        LOOP L1
        MOV T, BX
    }
    printf("Toplam %d", T);
}
```

<!-- BELİRSİZ: Kodun ilk satırları ekrandan alındı; PUSH sonrası satırlar karede tam görünmüyor ve altyazıdaki yazım sırasına göre tamamlandı. include satırı karede görünmüyor. -->

Bu kod derste yazıldı ve çalıştırıldı, ama ajan tarafından derlenmedi: `__asm` bloğu yalnız 32 bitlik MSVC derleyicisinde çalışır.

Hoca, CX'e 16 bitlik bir değer koyacağı için n'yi int yerine short tanımladı. C değişkenleri (n, T) Assembly bloğunun içinde doğrudan kullanılabilir. Sonuç BX'te oluşur ve `MOV T,BX` ile C değişkenine aktarılıp printf ile yazdırılır. Program çalıştırılınca 3444 yazdırıldı; n = 5 yapılınca 840 bulundu.

> **Ders sonrası not:** Hoca "8086 mimarisinde int'in boyutu 4 byte" dedi. Ekranda proje Win32 (x86) olarak derleniyordu; int'in 4 byte olması bu 32 bitlik ortamdan kaynaklanır. 8086 için yazılmış 16 bitlik derleyicilerde int büyük olasılıkla 2 byte'tır.

Hoca, derleyicinin Assembly kısmını da denetlediğini göstermek için ilk satırı bilerek bozdu (`MOV Ctt, n`); derleme "işlenen türü uygun değil" hatasıyla başarısız oldu (ekrandan, 02:05:00). Ayrıca bir satıra breakpoint konup debug modunda çalıştırılınca program orada durur. Pencereler menüsünden ayrıştırılmış koda (disassembly) geçilip adım adım ilerlenebilir ve her adımda yazmaçların nasıl değiştiği yazmaç penceresinden izlenebilir.

**Soru:** Bölmede bölüm AX'e, kalan DX'e yazılıyor, ama kalanı hiç kullanmadık. **Cevap:** 8086'da tam sayı bölmesi yapılır; 5 / 2'nin sonucu 2'dir. Bu örnekte kalanla işimiz yoktur.

**Soru:** Kodu anlıyorum ama kendim yazmaya çalışsam yazamam gibi geliyor. Deneyebileceğimiz bir ortam var mı? **Cevap:** Gösterilen ortam kullanılabilir. C dosyasında `__asm` yazıldıktan sonra süslü parantezler içine yazılan her şey Assembly kodu olabilir. Henüz EXE ve COM program tipleri ve veri/yığın segmentleri görülmediği için şu aşamada emülatör ya da DOSBox ile uğraşmak yerine Visual Studio gibi bir ortamda satır içi Assembly yazılması önerildi. Debug ederken kullanılan yazmaçların değerleri görülebilir.

**Soru:** C'de bir işlemi satır içi Assembly ile yaparsak daha hızlı mı çalışır? **Cevap:** Yazmaçlara ve Assembly'ye hakimseniz evet. İleride selection sort hem C'de hem Assembly'de yazılıp aradaki hız farkı karşılaştırılacak. C'de time kütüphanesiyle bir kod parçasının süresi ölçülerek bu kendiniz de denenebilir.

**Soru:** CX'i hesaplayamazsak ne olur? Örneğin döngü içindeki bir if'e göre i değişiyorsa CX'i başta nasıl atarız? **Cevap:** CX'in i ile doğrudan bir ilgisi yoktur. Yüksek seviyeli dillerde de çevrim değişkeninin döngü içinde keyfi değiştirilmemesi öğütlenir. Döngüden çıkmak için bir if içinde i'yi n'ye eşitlemek gibi bir yapı for değildir; bu yapı while ile tasarlanmalıdır. for'un alt seviyede tam karşılığı LOOP'tur, ama çevrim değişkeni keyfi değiştirilince derleyici Assembly'ye çevirirken birçok ek satır koyar. Bu dersin amaçlarından biri de yüksek seviyede söylenen bu kuralların nedenini görmektir.

**Soru:** Her algoritmanın başında CX'i hesaplayabileceğime kendimi ikna edemiyorum. **Cevap:** Hesaplayabilmek gerekir; bu pratikle gelir. Hocanın önerisi: ders videosunda akış diyagramı çizildikten sonra video durdurulup kod önce kendiniz tarafından yazılmalıdır.

## 10. while örneği: EBOB hesabı

### 10.1 Problem ve akış diyagramı

İkinci döngü örneği aslında LOOP ile değil while ile çözüldü. Problem (ekrandan, 02:40:00): A ve B, 0 ile 500 arasında sayılar olmak üzere EBOB(A, B) kaçtır? Hoca, bu tür sorularda "EBOB algoritmasını çizemiyorum, Assembly'sini nasıl yazayım" diyen öğrencilere, bu dersin temel seviyede algoritma tasarlama becerisini varsaydığını hatırlattı. Bu derste amaç, verilen akış diyagramının birebir Assembly kodunu yazmaktır.

Akış diyagramı şöyledir: START, A = 4 ve B = 32 atanır. A < B ise yer değiştirilir (tmp = A, A = B, B = tmp). Ardından A mod B ≠ 0 olduğu sürece C = A mod B, A = B, B = C yapılır. Döngü bitince sonuç B'dedir ve STOP.

Yazmaç seçimi: A → AX, B → BX, C → DX. Yer değiştirmenin üç satırı Assembly'de tek bir komutla, XCHG ile yapılır (bunu bir öğrenci söyledi). Hoca bunu "C'de 3 satırda yazdığınızı Assembly'de tek satırda ve daha hızlı yazıyorsunuz" diye örnekledi.

### 10.2 Aralığın ve işaretin belirlenmesi

A ve B 400 gibi değerler alabildiği için byte'lık bir yazmaca sığmaz; bu yüzden AX ve BX kullanılır. Aralık, hangi boyutta yazmaç kullanılacağını, hangi boyutta çarpma, bölme ve toplama yapılacağını ve toplamada taşma olup olmayacağını gösterir.

A < B karşılaştırması için iki tip komut vardır: işaretsiz sayılar için Above/Below, işaretli sayılar için Greater/Less. A ve B 0 ile 500 arasında olduğu için işaretli olma ihtimalleri yoktur, bu yüzden Above/Below komutları kullanılır. False kolu boş olduğu için yine false kolunun üzerinden zıplanır. A < B koşulu JB'dir; onun tersi, yani "büyük ya da eşitse" JAE'dir. Böylece JAE ile L1'e zıplanır.

### 10.3 Kod

Kod şöyle kuruldu (ekrandan, 02:40:00):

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

A mod B için ayrı bir mod komutu yoktur; bir öğrencinin dediği gibi bölüp kalanı alırız. Bölümün kalanı moddur, bu yüzden bu örnekte kalan da değerlidir. `DIV BX` ile DX:AX, BX'e bölünür; bölüm AX'e, kalan (mod) DX'e yazılır. Bunun için DX başlangıçta sıfır olmalıdır, bu yüzden `MOV DX,0` döngünün başına, L1 etiketinin olduğu satıra konur.

Ardından kalanın sıfır olup olmadığı `CMP DX,0` ile kontrol edilir. Hoca, akış diyagramının sonunu tamamlamadığını burada fark edip ekledi: kalan sıfırsa döngüden çıkılır (L2). Kalan sıfır değilse alttan devam edilir. C = A mod B ataması için ayrı bir işlem gerekmez, çünkü mod zaten DX'tedir. Sonra `MOV AX,BX` (A = B) ve `MOV BX,DX` (B = C) yapılır, `JMP L1` ile döngünün başına dönülür. JMP koşulsuz olduğu halde döngü sonsuza kadar dönmez, çünkü DX bir gün sıfır olur ve `JE L2` ile döngüden çıkılır. Sonuç BX'tedir. Hoca bu kodun da Visual Studio'da yazılıp çalıştırılmasını önerdi.

İzleme (ara adım eklendi): AX = 4, BX = 32. 4 < 32 olduğu için JAE zıplamaz, XCHG ile AX = 32, BX = 4 olur. DX = 0, 32 / 4 = 8, kalan 0. DX = 0 olduğu için L2'ye zıplanır. Sonuç: BX = 4 = EBOB(4, 32).

> **Ders sonrası not:** Aralık 0'ı da içerdiği için B'nin (ya da yer değiştirmeden sonra BX'in) 0 olduğu durumda `DIV BX` sıfıra bölme hatası verir. Bu durum derste ele alınmadı; büyük olasılıkla bölmeden önce ayrıca kontrol edilmesi gerekir.

### 10.4 XCHG'de operant sırası

**Soru (hocanın sorusu):** `XCHG BX,AX` yerine `XCHG AX,BX` yazsak bir fark olur mu? **Cevap:** Bir öğrenci fark olmadığını, başka bir öğrenci ise AX'in ilk operant olduğu durumda daha hızlı çalışan bir komut biçimi olduğunu söyledi (MOV ve XCHG'de AX, reg biçimi). Hoca ikinci öğrenciye katıldı. Sonuç aynıdır, ama ilk operantın AX olduğu biçim daha hızlı çalışır; ne kadar hızlı olduğu instruction set'ten bakılmalıdır. Instruction set'e bakmaya üşenilse bile bu tür işlemlerde ilk operantın AX ya da AL olması önerildi.

**Soru:** L1'de DX'e 0 atıyoruz, ama DIV BX zaten DX'e bir değer yazıyor. Neden başta 0 atıyoruz? **Cevap:** Bölmede DX bölünenin yüksek anlamlı kısmıdır; bölmenin başında 0 olmalıdır. Sıfırlanmazsa yazmaçta ne olduğu bilinemez, önceki bir programdan kalmış bir değer olabilir. Değişkenlerin kullanılmadan önce sıfırlanması öğütlenmesinin sebebi de budur. Bölmeden sonra kalanın DX'e yazılması ise sorun değildir.

## 11. Bayraklarla ilgili komutlar

8086'da 9 bayrak vardır ve bunların bir kısmı programcı tarafından değiştirilebilir (set edilebilir ya da temizlenebilir):

- Carry bayrağı: Önceki carry'nin bir önemi yoksa ve program carry sıfırken başlamak istiyorsa CLC (clear carry flag) ile sıfırlanır. STC (set carry flag) ile 1 yapılır. CMC (complement carry flag) ile tersine çevrilir: 0 ise 1, 1 ise 0 olur.
- Direction bayrağı: Katar (string) işlemlerinde, yani bellekte bir yerdeki bir katarı başka bir yere kopyalarken ya da karşılaştırırken yön önemlidir. CLD (clear direction flag) ile 0, STD (set direction flag) ile 1 yapılır. Bazı komutlar bu bayrağın değerine göre farklı davranır; bunlar ileride görülecek. Hoca hangi değerin hangi yöne karşılık geldiğini tam hatırlamadığını söyledi.
- Interrupt bayrağı: Kesmeler son haftalarda görülecek. Programın kesme alıp almayacağına bu bayrakla karar verilir. STI ile 1, CLI ile 0 yapılır.
- LAHF (Load AH with Flags): Bayrakların değerlerini AH'ye yükler. 9 bayrak 8 bitlik AH'ye sığmayacağı için hepsi değil, yalnız bazıları yüklenir; hangileri olduğu instruction set'te yazar. SAHF tersini yapar: AH'deki değerleri bayraklara yazar.

> **Ek bilgi (derste anlatılmadı):** CLD ile DF = 0 yapıldığında katar komutları SI ve DI'yi artırarak, yani düşük adresten yüksek adrese doğru çalışır; STD ile DF = 1 yapıldığında azaltarak çalışır. LAHF, AH'nin bitlerine SF, ZF, AF, PF ve CF bayraklarını yükler; OF, DF, IF ve TF yüklenmez.

## 12. Mantıksal komutlar: NOT, OR, AND, XOR, TEST

Öteleme ve döndürme komutları sonraki derse bırakıldı; bu derste mantıksal komutlarla bitirildi.

### 12.1 NOT

NOT tek operant alır ve operantın birin tümleyenini (first complement) alır: 1'leri 0, 0'ları 1 yapar (ekrandan, 02:45:00).

```text
MOV AX, 00FFh
NOT AX          ; AX <- 0FF00h
```

Baştaki 0 yalnız F ile başlayan sayının değişkenle karışmaması için yazılır; `FF00h` diye yazılırsa bu bir değişken adı olarak algılanır. Assembly büyük/küçük harfe duyarlı değildir; hoca anlaşılır olsun diye büyük harf kullanıyor, ama `ff00h` gibi küçük harf de yazılabilir.

### 12.2 OR, AND ve XOR doğruluk tabloları

Ekrandaki doğruluk tablosu (ekrandan, 02:50:00):

| A | B | OR | AND | XOR |
|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 |
| 0 | 1 | 1 | 0 | 1 |
| 1 | 0 | 1 | 0 | 1 |
| 1 | 1 | 1 | 1 | 0 |

OR toplamaya, AND çarpmaya benzer: OR'da biri bile 1 ise sonuç 1'dir; AND'de biri bile 0 ise sonuç 0'dır. XOR'da iki değer aynıysa 0, farklıysa 1 olur. Bu üç komut birinci ve ikinci operantı bit bit işleyip sonucu birinci operanta yazar.

### 12.3 OR örneği

```text
MOV AL, 12h
OR  AL, 80h
```

Verilen: AL = 12h = 0001 0010b, 80h = 1000 0000b. İşlem: bit bit OR. Sonuç: 1001 0010b. Dörtlü gruplar 1001 = 9 ve 0010 = 2 olduğu için AL = 92h olur (ekrandan, 02:50:00). Bu iki sayının ortak 1 biti olmadığı için sonuç, sayıları toplamakla aynıdır.

### 12.4 AND örneği

```text
MOV AL, 12h
AND AL, 80h
```

0001 0010b AND 1000 0000b: iki sayının aynı konumda 1 olan biti olmadığı için sonuç 0000 0000b, yani AL = 0 olur (ekrandan, 02:50:00).

### 12.5 XOR örneği

12h ile 80h'nin XOR'u alınınca 0001 0010b XOR 1000 0000b = 1001 0010b, yani yine 92h bulunur. OR ile XOR burada aynı sonucu verdi, çünkü iki sayının aynı konumda 1 olan biti yoktur. İki bit de 1 olsaydı OR'da sonuç 1, XOR'da 0 olurdu.

> **Ders sonrası not:** Hoca sonucu sözlü olarak "92 binary" diye söyledi; doğrusu ekranda da yazdığı gibi 92h'dir (onaltılık), ikilik karşılığı 1001 0010b'dir.

### 12.6 Bir yazmacı sıfırlamanın üç yolu

```text
MOV AX, 0
SUB AX, AX
XOR AX, AX
```

Bu üç komutun her biri AX'i sıfırlar. Hoca, bunlardan birinin diğerlerinden daha hızlı çalıştığını, birinin daha az yer kapladığını söyledi ve hangisinin seçilmesi gerektiğini öğrencilerin instruction set'ten bakmasını istedi.

> **Hocanın vurgusu:** Hepsi aynı işi yapıyor ama nasıl yaptıkları farklı. Optimum kod için instruction set'i kullanmayı alışkanlık edinin.

### 12.7 TEST

`TEST op1, op2`, AND ile birebir aynı işlemi yapar. Fark, sonucun nereye yazıldığıdır (ekrandan, 02:55:00):

- `AND op1, op2`: $op1 \leftarrow op1 \land op2$
- `TEST op1, op2`: $Flags\ (PSW) \leftarrow op1 \land op2$

Yani TEST, iki operantı AND'ler ama sonucu birinci operanta değil bayraklara (program status word) yazar. Birinci operantın değerini kaybetmeden yalnız AND durumunu test etmek için kullanılır. Bayrakların durumuna göre ardından bir koşullu dallanma komutu kullanılabilir. Derse geç katılan bir öğrencinin isteği üzerine hoca TEST'i bu şekilde bir kez daha anlattı.

## 13. Komut ve yazmaç seçimi üzerine son sorular

**Soru:** Instruction set'te INC ve DEC komutlarının 8 bitlik biçimi 16 bitlik biçiminden daha yavaş ve daha çok yer kaplıyor görünüyor. **Cevap:** Evet. Örneğin değerler 0 ile 255 arasındaysa AL'ye sığar diye AL kullanılabilir, ama instruction set'e bakınca `INC AL`'nin `INC AX`'ten daha çok clock cycle sürdüğü görülebilir. Değer AL'ye sığsa bile AX kullanmak işi daha hızlı çözebilir. Instruction set bu şekilde kullanılmalıdır.

**Soru:** O halde `INC AL`'nin `INC AX`'e göre bir avantajı var mı? **Cevap:** Var. Programda çok sayıda değişken için yazmaç gerekiyorsa büyük yazmaçlardan az sayıda vardır, ama AL, AH, BL, BH gibi küçük yazmaçlarla 8 tane küçük değişken tutulabilir. Akış diyagramı çizildikten sonra hangi değişken için hangi yazmacın kullanılacağına ihtiyaca göre karar verilir. Ayrıca o yazmaç üzerinde artırma gibi bir işlem gerekmiyorsa ya da kullanılacak komut AL üzerinde daha hızlı çalışıyorsa küçük yazmaç tercih edilebilir. Karar, kullanılacak komuta göre instruction set'e bakılarak verilir. Hoca, bu kadar az yazmaçla bile uzaya roket gönderen programlar yazıldığını hatırlattı.

Hoca ayrıca konuların hızla ilerleyeceğini, bu yüzden şimdiden oturtarak gitmek gerektiğini söyledi. BBG'de yapılan akış diyagramı örneklerinin Assembly karşılıkları yazılmalı ve Visual Studio'da çalıştırılarak pratik yapılmalıdır.

## Örnek Sorular

### Soru 1

(derste sözlü, 00:14:24) `MOV AX,0FFFFh` ve `MOV BX,1000h` için hangi sayı işaretlidir?

> **Çözüm:** İkilik karşılıklara bakılır. 0FFFFh = 1111 1111 1111 1111b, en anlamlı bit 1. 1000h = 0001 0000 0000 0000b, en anlamlı bit 0. İşaretli (negatif) olan AX'tir. Baştaki 0 yalnız harfle başlayan sayıyı değişkenden ayırmak için yazılır.

### Soru 2

(derste sözlü, 00:24:43) 0100h'nin onluk karşılığı kaçtır ve byte mı word mü?

> **Çözüm:** $1 \times 16^2 = 256$. 255'ten büyük olduğu için word'dür.

### Soru 3

(derste sözlü, 00:27:26) DX = 0, AX = 1000h, CX = 0100h iken `DIV CX` sonrasında AX ve DX kaç olur?

> **Çözüm:** DX:AX = 4096, CX = 256. 4096 / 256 = 16, kalan 0. AX = 16, DX = 0.

### Soru 4

(derste sözlü, 00:40:29) Koşullu dallanmanın zıplayacağı yer 128 byte'lık menzile sığmıyorsa ne yapılır?

> **Çözüm:** Önce kod optimize edilir. Yetmezse koşullu dallanma ile yakındaki bir JMP'ye zıplanır ve hedefe JMP ile gidilir; gerekirse araya bir JMP daha konur.

### Soru 5

(derste sözlü, 00:44:24) JNA komutu hangi bayrakların ne şekilde değişmesine göre dallanır?

> **Çözüm (derste verilmedi):** JNA (= JBE) işaretsiz karşılaştırmada "büyük değilse" dallanır. CF = 1 ya da ZF = 1 ise dallanma olur. Tek bir bayrak söylemek yetmez.

### Soru 6

(derste sözlü, 01:47:48) $T = 1 + x + \frac{x^2}{2} + \dots + \frac{x^n}{n}$ için $x \in [1,5]$, $n \in [1,6]$ ise T 1, 2 ya da 4 byte'tan hangisinde tutulmalıdır?

> **Çözüm:** En büyük değer n = 6, x = 5 için T = 1 + 5 + 12 + 41 + 156 + 625 + 2604 = 3444'tür (tam sayı bölmesiyle). 255 < 3444 < 65535 ve T negatif olamaz; bu yüzden 2 byte yeterlidir.

### Soru 7

(ekrandan, 01:55:00) Yukarıdaki T serisini hesaplayan Assembly kodunu yazınız.

> **Çözüm:** Bölüm 8.3'teki kod. n = 6, x = 5 için BX = 3444; n = 5 için 840 (derste Visual Studio'da çalıştırıldı, Python ile doğrulandı).

### Soru 8

(ekrandan, 02:40:00) A ve B, 0 ile 500 arasında olmak üzere EBOB(A, B)'yi bulan programın akış diyagramını çizip Assembly kodunu yazınız (A = 4, B = 32).

> **Çözüm:** Bölüm 10.3'teki kod. Değerler işaretsiz olduğu için JAE kullanılır; sonuç BX = 4.

### Soru 9

(derste sözlü, 02:32:09) `XCHG AX,BX` ile `XCHG BX,AX` arasında fark var mıdır?

> **Çözüm:** Sonuç aynıdır. Derste, ilk operantın AX olduğu biçimin daha hızlı çalıştığı söylendi; hız farkının instruction set'ten okunması istendi.

### Soru 10

(ekrandan, 02:50:00) AL = 12h iken `OR AL,80h`, `AND AL,80h` ve `XOR AL,80h` sonuçları nedir?

> **Çözüm:** 0001 0010b ile 1000 0000b: OR = 1001 0010b = 92h; AND = 0000 0000b = 0; XOR = 1001 0010b = 92h.

### Soru 11

(derste sözlü, 02:50:26) `MOV AX,0`, `SUB AX,AX` ve `XOR AX,AX` komutlarından hangisi daha hızlı, hangisi daha az yer kaplar?

> **Çözüm (derste verilmedi):** 8086 instruction set'ine göre `SUB AX,AX` ve `XOR AX,AX` büyük olasılıkla 2 byte ve 3 clock cycle, `MOV AX,0` ise 3 byte ve 4 clock cycle'dır. Bu yüzden sıfırlama için genelde `XOR AX,AX` tercih edilir. SUB ve XOR bayrakları da etkiler, MOV etkilemez.

## Dersin Toparlaması

Bu derste aritmetik komutların kalan kısmı olan MUL, IMUL, DIV ve IDIV'in gizli operantlarla nasıl çalıştığı görüldü. Operant byte ise AL/AX, word ise AX ve DX:AX kullanılır. Bu yüzden DX'in değeri çarpmada kaybolur, bölmede önceden sıfırlanmalıdır. Ardından programın akışını değiştiren dallanma komutları ele alındı: CMP ile bayrakların ayarlanması, tek bayrağa bakan basit koşullu komutlar ve işaretsiz (Above/Below) ile işaretli (Greater/Less) sayılar için birden fazla bayrağa bakan komutlar. if yapısının Assembly karşılığı üç örnekle kuruldu. Boş kolun üzerinden zıplamak ve gereksiz dallanma yazmamak vurgulandı.

Döngüler için LOOP komutu, CX'e konan tekrar sayısıyla birlikte anlatıldı. Bir seri toplamı örneğinde yazmaç seçimi, değer aralığına göre boyut kararı ve PUSH/POP ile değer korumanın kullanımı gösterildi. Kod Visual Studio'da satır içi Assembly ile çalıştırıldı. EBOB örneğinde while yapısı JMP ve koşullu dallanmayla kuruldu, kalan (mod) DIV ile elde edildi. Son olarak bayrak komutları ve NOT, OR, AND, XOR, TEST mantıksal komutları işlendi. Öteleme ve döndürme komutları sonraki derse bırakıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
