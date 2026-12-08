# Ders 10 Genişletilmiş Notu: COM Tipi Program Örneği, Yordamlar ve Makrolar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Alt seviye programlamanın yeri ve komut kümesi uyumu
- 2. COM tipi programda ikinci sözdizimi
- 3. COM örneği: yaş koşulunu bozan kişinin sırası
- 4. EXE ve COM tipi programların karşılaştırması
- 5. Yordamlar: tanım ve CALL/RET mekanizması
- 6. Segment içi (NEAR) yordam örneği: üs alma
- 7. Segmentler arası (FAR) yordam örneği: ayrı dosyada toplama
- 8. Makrolar
- 9. Yordam ile makronun karşılaştırması
- Örnek Sorular

## 1. Alt seviye programlamanın yeri ve komut kümesi uyumu

### 1.1 Neden Assembly?

Hoca derse geçmeden önce bu dersin neden "meşakkatli" olduğunu ve neye yaradığını anlattı. Web programlama gibi işlerde alt seviye bilgiye pek gerek yoktur. Ama niş bir alanda çalışıldığında (ör. makine öğrenmesi, derin öğrenme uzmanlığı) zaman zaman hıza ihtiyaç duyulur ve o hızı sağlayabilecek yetiye sahip olmak gerekir.

Bu derste anlatılan şey, işlemciye doğrudan hükmetmektir. İşlemcinin içinde yazmaç (register) denen donanım birimleri vardır ve Assembly ile bunlar doğrudan kullanılır. Yüksek seviyeli bir dilde hangi değişkenin yazmaçta tutulacağına programcı karar veremez; bunu derleyici ve işletim sistemi belirler. Alt seviyede ise yazmaçlar doğrudan kullanıldığı için hız ve yer bakımından avantaj elde edilir.

**Soru:** Aynı kodu C'de ve Assembly'de yazdım, C'deki daha hızlı çalışıyor. Neden? **Cevap:** Büyük olasılıkla Assembly yeterince iyi kullanılmamıştır. Aynı şekilde Java ile yazılan bir kod da kötü yazılmış bir C kodundan hızlı çalışabilir. İki dili de eşit düzeyde bilen biri yazdığında alt seviye kodla daha etkili sonuçlar elde edilebilir.

Hoca hata ayıklama konusunda da bir uyarıda bulundu: hatanın yerini derleyici söyler. Derleyicinin verdiği mesaj okunarak hata anlaşılmalı ve düzeltilmelidir.

### 1.2 MOVSX ve MOVZX 8086'da yok

**Soru:** Kitapta (s. 92) geçen `MOVSX CX, DL` / `MOVZX CX, DL` gibi komutlar DOSBox'ta hata veriyor. 8 bitlik bir değeri işaretiyle ya da sıfırla 16 bite genişlettiği için kullanışlı görünüyordu. Neden çalışmıyor? **Cevap:** Kitaptaki tabloda o satırın en sağ sütununda komutun hangi işlemciden itibaren var olduğu yazar. `MOVSX` ve `MOVZX` 80386 ile gelmiştir, 8086 komut kümesinde yoktur. Hata DOSBox'tan değil işlemci farkından kaynaklanır.

> **Hocanın vurgusu:** Kitaptaki komutlara bakarken 8086 dışındaki işlemciler için olan komutlara dikkat edilmelidir; tablonun sağ sütunu bunu gösterir.

> **Ek bilgi (derste anlatılmadı):** 8086'da 8 bitlik işaretli bir değeri 16 bite genişletmek için büyük olasılıkla `CBW` (AL'yi AX'e) komutu kullanılır. Sıfırla genişletmek için ise üst bayt elle sıfırlanır (ör. `MOV CL, DL` ve `XOR CH, CH`).

## 2. COM tipi programda ikinci sözdizimi

Bir önceki derste COM tipi programla ilgili bir örnek yapılmıştı. COM programının asıl amacı her şeyin tek bir segment içinde, kompakt biçimde yazılmasıdır. Bu hem daha az yer kaplar hem de küçük bir program gerektiğinde daha verimli bir çözümdür.

İki sözdizimi vardır. İkisinde de `ORG 100h` her zaman bulunur ve `ASSUME` ile bütün segmentler aynı segmenti gösterir.

- **Syntax 1:** Önce veri tanımları yazılır, ardından kod. Verilerin üzerinden atlamak için verilerin önüne bir `JMP` konur ve ana yordama zıplanır.
- **Syntax 2:** Önce yordam yazılır (`RET` ile döner), değişkenler `ENDP` ile `ENDS` arasına yerleştirilir. Ek bir `JMP` gerekmez.

İkisinin de bir yan etkisi vardır. Aynı segmentte oldukları için Syntax 2'de koda yeni bir satır eklenirse, ardından gelen bütün değişkenlerin adresi kayar. Syntax 1'de yeni bir değişken eklenirse bu kez bütün kodun adresi kayar. Adreslerle ilgili işlem yapılıyorsa bu durum göz önünde bulundurularak sözdizimi seçilmelidir.

## 3. COM örneği: yaş koşulunu bozan kişinin sırası

### 3.1 Problem ve akış diyagramı

Problem (ekrandan, 01:15:00): "15 yaşından küçük ve 50 yaşından büyük 10 tane kişinin olduğu sıraya yaş koşulunu bozan 11. kişi karışmıştır. Sıradaki tüm kişilerin yaşları bilindiğine göre, sıraya sonradan karışan kişinin baştan kaçıncı sırada olduğunu bulan COM tipi ASM programını yazınız."

Yani sıradakilerin hepsi ya 15'ten küçük ya 50'den büyüktür; sonradan gelen kişi (ör. 36 yaşında) bu kuralı bozar ve onun sırası aranır.

Hoca her zaman akış diyagramıyla başlanması gerektiğini hatırlattı. Önemli bir tasarım sorusu, döngünün `for` mu `while` mı olacağıdır. `for` ile de cevap bulunur ama doğru seçim `while`'dır: karışan kişi ilk sırada da olabilir. 15 milyonluk bir dizide ilk sırada doğru cevap bulunduktan sonra kalan kişileri gezmenin anlamı yoktur. Bu nedenle indis döngünün içinde değil, öncesinde sıfırlanır.

Akış diyagramı (ekrandan, 01:15:00):

```text
START
  |
i = 0, k_esik = 15, b_esik = 50
  |
+--> dizi[i] > b_esik  OR  dizi[i] < k_esik ?
|        | evet                     | hayır
|      i++                          |
|        |                       sonuc = i
+--------+                          |
                                   STOP
```

Diyagramda `i` için `BX`, `b_esik` için `AH`, `k_esik` için `AL` notu düşülmüştür. Hoca ayrıca `CMP DADDR, DADDR` yazıp üstünü çizdi: iki tarafı da bellek olan karşılaştırma yoktur.

**Soru:** Döngüden dizinin sonuna gelindiği için de çıkılabilir, değil mi? **Cevap:** Soruda kişinin kesinlikle karıştığı söyleniyor. Bu yüzden koşul bozulduğu anda çıkılır ve aranan sıra `i`'nin içindedir; dizi sonu kontrolüne gerek yoktur.

### 3.2 Yazmaç seçimi ve iki bellek işlenenli CMP

`i` için `SI`, `DI` ya da `BX` kullanılabilir; hoca `BX`'i seçti. Koşuldaki `dizi[i]` de `b_esik` de bellekteki değişkenlerdir. `CMP` komutunun iki işleneni de bellek (DADDR, DADDR) olamaz; en az biri yazmaç olmalıdır. Eşiklerden birini her yeni `i` değerinde yazmaca almak yerine, eşikleri döngüden önce bir kez yazmaçlara almak daha verimlidir: `k_esik` `AL`'ye, `b_esik` `AH`'ye.

Yaşlar işaretsiz sayılar olarak ele alındığı için değişkenler `DB` (byte) tanımlandı: işaretsiz bir bayt en çok 255 olabilir. Hoca, ileride insanlar 255 yaşına kadar yaşarsa `DW` gerekeceğini espriyle ekledi. Sonuç da `DB` tanımlandı, çünkü dizide en çok 11 kişi vardır.

İşaretsiz karşılaştırma yapıldığı için akla hemen `above`/`below` ailesinden atlamalar (`JA`, `JB`, `JBE` ...) gelmelidir. İşaretli sayılarda ise `greater`/`less` ailesi (`JG`, `JL` ...) kullanılır.

### 3.3 OR koşulunun atlamalara çevrilmesi

Önceki derslerde çok koşullu döngüler hep `AND` ile bağlanmıştı; bu örnekte `OR` ile bağlı koşulun koda nasıl çevrildiği gösterildi. Hoca OR doğruluk tablosunu çizdi (ekrandan, 01:20:00):

| x | y | Sonuç |
|---|---|---|
| 0 | 0 | çık |
| 0 | 1 | dön |
| 1 | 0 | dön |
| 1 | 1 | dön (bu soruda mümkün değil) |

`AND` koşulunda tek bir koşulun bozulması döngüden çıkmak için yeterlidir. `OR`'da ise ancak iki koşul da bozulduğunda çıkılır. Bir kişi hem 50'den büyük hem 15'ten küçük olamayacağı için tablonun son satırı bu soruda oluşmaz (hoca "Benjamin Button değilse" diye espri yaptı).

Koda çevirirken:

1. Önce `dizi[i] < k_esik` kontrol edilir. Doğruysa (ör. kişi 10, 8, 5 yaşında) kural bozulmamıştır; doğrudan bir sonraki elemana geçilir: `JB sonraki`.
2. Doğru değilse kişi en az 15 yaşındadır. Bu kez `dizi[i] > b_esik` kontrol edilir. Bu koşulun tersi (küçük ya da eşit) sağlanıyorsa iki koşul da bozulmuştur, kişi bulunmuştur: `JBE bulduk`.
3. İkisi de olmadıysa (yani `JA` durumu, kişi 50'den büyük) alttaki satıra düşülür, `BX` artırılır ve `JMP` ile karşılaştırmaya dönülür.

**Soru:** `JBE` kısmını anlamadım, neden `JA` değil? **Cevap:** Birinci karşılaştırmada koşul sağlandığı için zıplıyoruz (`JB`). İkinci karşılaştırmada ise koşul sağlanmadığı için zıplamamız gerekiyor, çünkü artık çıkmamız lazım. Koşul "büyüktür" olduğundan tersi "küçük eşittir", yani `JBE`. `JBE` olmayan durum `JA`'dır; o durumda da kişi bulunamamıştır ve hemen alttaki satırdan devam edilir.

### 3.4 Kod

Hoca kodu önce kendi ekranında yazdı, sonra uzak bilgisayardaki Notepad++'a aktarıp DOSBox'ta derledi. Kodun kaynağı (ekrandan, 01:25:00); karede kısmen kapalı satırlar aynı karedeki DEBUG `u` çıktısıyla tamamlandı:

```asm
mys     SEGMENT PARA 'kod'
        ORG 100h
        ASSUME CS:mys, DS:mys, SS:mys
kaynak  PROC NEAR
        XOR BX, BX            ; i = 0
        MOV AL, k_esik
        MOV AH, b_esik
don:    CMP dizi[BX], AL
        JB sonraki            ; yas < 15: kural bozulmadi
        CMP dizi[BX], AH
        JBE bulduk            ; 15 <= yas <= 50: aranan kisi
sonraki: INC BX
        JMP don
bulduk: MOV sonuc, BL
        RET
kaynak  ENDP
dizi    DB ...                ; 11 yas degeri
k_esik  DB 15
b_esik  DB 50
sonuc   DB ?
mys     ENDS
        END kaynak
```

<!-- BELİRSİZ: dizinin 11 değeri karede okunmuyor; altyazıda ilk değerler 14, 11, 54, 62, 11 olarak geçiyor ve koşulu bozan değer 10. indiste. -->

Hoca ilk yazımda `MOV sonuc, BX` yazdı; bir öğrenci sonucun bayt olduğunu hatırlattı ve `BL` olarak düzeltildi. Hoca, bu tür hataların dikkatten kaçabileceğini ama derleyicinin "tür uyuşmazlığı" diye uyaracağını söyledi.

> **Ek bilgi (derste anlatılmadı):** Sonuç 0 tabanlı indistir. Problem "baştan kaçıncı sırada" diye sorduğu için, 1 tabanlı sıra numarası istenirse büyük olasılıkla sonuca 1 eklenmesi gerekir.

### 3.5 Derleme ve DEBUG ile inceleme

Adımlar: `masm 101220a.asm` (hata yok), `link 101220a.obj` (yalnız "stack segment yok" uyarısı; COM programında kabul edilebilecek tek uyarı budur), `exe2bin 101220a.exe 101220a.com`. İlk denemede `exe2bin`'e çıktı adı verilmediği için hata alındı. `dir` ile bakıldığında ASM, OBJ, EXE ve COM dosyaları görülür; COM dosyası 43 bayttır (ekrandan, 01:25:00).

DEBUG'da `u` (unassemble) yapıldığında, Syntax 2 kullanıldığı için önce doğrudan kodlar görülür (`XOR BX,BX`'ten `RET`'e kadar). Önceki derste Syntax 1 ile yazılan programda önce veriler geldiği için kod hemen görünmüyordu. `RET`'ten sonraki satırlar (`PUSH CS` gibi) aslında verilerin komut gibi çözülmüş hâlidir; anlamlı değildir. Ör. 14 onaltılıkta `0E`'dir, 11 `0B`'dir. DEBUG çıktısında `CMP [BX+011D],AL` görüldüğü için dizi `011Dh` adresinden başlar; `d 011D` ile veriler, 15 ve 50 eşikleri ve sonuç alanı görülür. `g` ile çalıştırıldıktan sonra sonuç `0A` (10. indis) bulundu. Dizi değiştirilip yeniden derlenince (`masm`, `link`, `exe2bin`, `debug`) sonuç 3. indis oldu.

Hesap kontrolü (ara adım eklendi): kod `0100h`–`011Ch` arası 29 bayt, dizi 11 bayt (`011Dh`–`0127h`), eşikler `0128h` ve `0129h`, sonuç `012Ah`; toplam `012Bh - 0100h = 43` bayt, `dir` çıktısıyla aynı.

## 4. EXE ve COM tipi programların karşılaştırması

Aradan sonra önceki haftadan kalan karşılaştırma slaytı anlatıldı.

| Özellik | COM program | EXE program |
|---|---|---|
| Kullanılabilen bellek | Tek segment, 64 KB | FAR yordamlarla birçok segment; boş bellek kadar |
| Başlangıçta CS | PSP'nin bulunduğu kesim adresi | `END` ile belirtilen yordamın segmenti |
| Başlangıçta IP | `ORG 100h` nedeniyle `0100h` | `END` ile belirtilen yordamın başı |
| Başlangıçta DS | PSP'nin kesim adresi (CS ile aynı) | Programın kendi veri segmenti değil; programcı ayarlar |
| Değişkenlere erişim | Ek çaba gerekmez | DS, standart 5 satırın ikisiyle ayarlanır |
| Değişkenlerin yeri | Syntax 1: koddan önce (`JMP` ile); Syntax 2: `ENDP` ile `ENDS` arası | Veri segmenti |
| Programı bitirmek için | `RET` veya `INT 21h` fonksiyon `4Ch` | Dönüş adresleri ana yordamda yığına atılmışsa `RETF`, aksi hâlde `INT 21h` fonksiyon `4Ch` |
| İkincil bellekteki boyut | Programın bayt karşılığı kadar | Program boyutu + 512 bayt EXE başlığı |
| Çalışma önceliği | EXE'den önce | COM'dan sonra |

Son üç satır ekrandan alındı (ekrandan, 01:50:00); diğerleri hocanın anlatımından kuruldu.

Açıklamalar:

- COM programında kod `100h`'den başlar ama CS'nin oradan başlaması kodun hemen orada olduğunu göstermez; Syntax 1 kullanılırsa üstte veriler bulunur.
- EXE'de kod segmentinde yalnız kod bulunur, yığın ve veri ayrı segmentlerdedir. Birden fazla yordam olabilir; hangi yordam `END` ile etiketlenmişse program oradan başlar.
- COM'da yordam `NEAR` olmak zorundadır. Yalnız `RET` yazıldığında bu `NEAR` dönüş anlamına gelir. Yığında `0000` değeri bulunduğu için `RET` yalnız offseti alarak PSP başına döner.
- EXE'de `RETF` ile yığından hem DS'nin (PSP segmenti) hem de sıfırlanıp yığına atılan AX'in değeri alınır.
- `INT 21h` kesmelerin ayrıntısı ilerleyen haftalarda anlatılacak.
- COM programı üretilirken aynı adla bir EXE dosyası da oluşur. Uzantı yazılmadan yalnız ad verildiğinde önce COM çalışır; COM yoksa aynı adlı EXE çalışır.

## 5. Yordamlar: tanım ve CALL/RET mekanizması

### 5.1 Neden yordam?

C'de bir `main` fonksiyonu ve ondan çağrılan başka fonksiyonlar olduğu gibi, Assembly'de de birden fazla yordam yazılabilir. Fonksiyonlara parametre aktarmak ve dönüş değeri almak önemli konulardır. Akış diyagramında bu kavrama yordam denir; C'de fonksiyon, Java'da metod adını alır.

### 5.2 Sözdizimi

Ana yordamdan farkı yoktur:

```asm
ad      PROC NEAR        ; ya da FAR
        ...              ; yordamın kodu
        RET              ; FAR ise RETF
ad      ENDP
```

Yordam `FAR` tanımlandığında `RET` yazılsa bile derleyici onu `RETF`'e çevirir.

### 5.3 CALL ve RET nasıl çalışır?

Slayttaki örnek (ekrandan, 01:55:00):

```text
codesg  SEGMENT PARA 'kod'
USTAL   PROC NEAR   <-----------+
        ...                     |
        RET                     |
USTAL   ENDP                    |
ANA     PROC FAR                |
        ...                     |
        CALL USTAL  ------------+
        NOP         <-- RET buraya döner
        ...
        RETF
ANA     ENDP
codesg  ENDS
        END ANA
```

`CALL` bir mnemonik komuttur (komut kümesinde vardır; hoca "fonksiyon" demenin yanlış olacağını belirtti). Çağrılacak yordamın adı yazılır ve oraya dallanılır. Dallanırken `CALL`'dan sonra gelen satırın (örnekte `NOP`) offset adresi yığına atılır. Yordam `RET`'e geldiğinde bu değer yığından çekilir ve oraya zıplanır; program kaldığı yerden devam eder.

Çağrılan yordam da başka bir yordamı çağırabilir; her çağrıda yığına yeni bir dönüş adresi atılır. Dönüşte bu adresler sırayla yığından çekilir ve en son gidilmesi gereken nokta böylece bulunur. Hoca, bundan sonra merak edilmesi gereken şeyin Assembly'de özyinelemeli (recursive) fonksiyonun nasıl yazılacağı olduğunu, bunun sınavdan önce denenmesinin faydalı olacağını söyledi.

Önce segment içi (intrasegment, aynı kod segmentinde) yordam, ardından segmentler arası (intersegment) yordam örneği yapıldı. Yordamlar arası parametre aktarma yöntemleri ilerleyen bir haftada ayrıntılı işlenecek; bu derste yazmaçlarla aktarma kullanıldı.

## 6. Segment içi (NEAR) yordam örneği: üs alma

### 6.1 Problem ve tasarım

Problem (derste sözlü, 01:56:22): sayı ve üs değerini ana yordamdan alıp `USTAL` yordamına yollayan ana yordamı ve üs alma işlemini gerçekleştiren `USTAL` yordamını EXE tipinde yazınız. Örneğin sayı 3 ve üs 5 gönderilirse yordam $3^5$'i döndürmelidir.

Akış diyagramında `ustal(sayi)` biçiminde bir yordam kutusu ve `sonuc` çıktısı çizildi. Amaç üs almanın kendisi değil, parametrelerin karşıya nasıl gönderildiği ve sonucun nasıl alındığıdır.

Parametre aktarımı yazmaçlarla yapıldı: işlemcinin yazmaçları ortaktır; yordama gitmeden önce yazmaçlara konan değerler yordamda aynen bulunur. Sayı `BX`'e, üs `CX`'e konur (`LOOP` kullanılacağı için). Sonuç `AX`'te döner.

Değişkenler `DW` tanımlandı. Hoca, gerçek bir uygulamada sayı ve üs bayta sığsa bile sonucun word'e bile sığmayabileceğini, o zaman `DD` (double word) gerekeceğini belirtti; burada amaç yordam mekanizmasını göstermek olduğu için basit tutuldu.

### 6.2 Kod

(ekrandan, 02:05:00 ve 02:10:00)

```asm
myss    SEGMENT PARA STACK 'yigin'
        DW 20 DUP(?)
myss    ENDS
myds    SEGMENT PARA 'veri'
sayi    DW 2
ust     DW 10
sonuc   DW ?
myds    ENDS
mycs    SEGMENT PARA 'kod'
        ASSUME CS:mycs, DS:myds, SS:myss
ANA     PROC FAR
        PUSH DS
        XOR AX, AX
        PUSH AX
        MOV AX, myds
        MOV DS, AX
        MOV BX, sayi
        MOV CX, ust
        CALL USTAL
        MOV sonuc, AX
        RETF
ANA     ENDP
USTAL   PROC NEAR
        MOV AX, 1
L1:     MUL BX          ; AX*BX -> DX:AX
        LOOP L1
        RET
USTAL   ENDP
mycs    ENDS
        END ANA
```

İlk beş satır EXE programının standart başlangıcıdır. `USTAL` aynı segmentte olduğu için `NEAR` tanımlanabilir; segmentler arası örnekte `FAR` gerektiği görülecek.

Yordamda: çarpmanın etkisiz elemanı 1 olduğu için önce `AX = 1` yapılır. `MUL BX`, `AX` ile `BX`'i çarpar ve sonucu `DX:AX` ikilisine yazar. $2^{10}$ `AX`'e sığdığı için `DX` bu örnekte önemsizdir; önemli olsaydı ayrıca ele alınması gerekirdi. `LOOP L1` çarpmayı `CX` kez yapar. `CX` yordamda set edilmez, ana yordamda yazmaç üzerinden aktarılmıştır.

**Soru:** `USTAL PROC NEAR` dedik; `ENDS` değil `ENDP` ile bitirmemiz gerekmiyor mu? **Cevap:** Evet, doğrusu `USTAL ENDP`. (Hoca yazarken `ENDS` yazmıştı, öğrencinin uyarısıyla düzeltti.)

### 6.3 DEBUG ile adım adım

Derleme ve bağlama sorunsuz geçti (`masm 101220b.asm`, `link 101220b.obj`). EXE olduğu için DEBUG'da doğrudan komutlar görülür.

- `u` çıktısında `CALL 0018` görülür. Segment içi çağrı olduğu için yalnız kod segmentindeki offset (`0018h`) yazılır; bu offsetteki komut `USTAL`'ın ilk komutu `MOV AX,0001`'dir.
- Beş standart satır çalıştıktan sonra `MOV BX,[0000]` ile `BX = 0002`, `MOV CX,[0002]` ile `CX = 000A` olur (ekrandan, 02:10:00).
- Yığın `DW 20 DUP(?)` ile 40 bayttır; başta `SP = 0028h`'dir. İki `PUSH`'tan sonra `SP = 0024h`'tür.
- `CALL` çalışınca `IP = 0018`, `SP = 0022` olur ve yığına dönüş offseti `0014h` (`CALL`'dan sonraki `MOV sonuc,AX` satırı) atılır. `d ss:0022` ile görülebilir.
- Döngüde `AX` sırasıyla `1, 2, 4, 8, 10h, 20h, 40h, 80h, 100h, 200h, 400h` olur; `CX` her turda bir azalır ve 0 olunca döngüden çıkılır.
- `RET` ile yığının üstündeki `0014h` alınır, `IP = 0014`, `SP = 0024` olur. `MOV [0004],AX` ile `AX = 0400h` sonuç alanına yazılır, `RETF` ile program sonlanır (ekrandan, 02:15:00).
- `d ds:0` çıktısı: `02 00 0A 00 00 04`. Küçük anlamlı bayt düşük adreste, büyük anlamlı bayt yüksek adreste: `sayi = 0002h`, `ust = 000Ah`, `sonuc = 0400h`.

Hesap: $2^{10} = 1024 = 0400_{16}$.

> **Ders sonrası not:** Hoca `RET` sonrasında "stack pointer'ın değeri 1 arttı" dedi; NEAR dönüşte yığından bir word alındığı için `SP` 2 artar (`0022h` → `0024h`), karedeki değerler de bunu gösteriyor.

**Soru:** `USTAL`'ı çağırırken ona bir şey göndermiyoruz, değil mi? Ana yordamdaki yazmaçları kullanabiliyor mu? **Cevap:** Yazmaçlar ortaktır; ana yordamda atanan değerler yordamda kullanılır. Ama yordam bunu "kafasına göre" bilmez: `AX`'ten sonuç döneceğini, `BX` ve `CX`'te parametreler olduğunu programcı tanımlar.

## 7. Segmentler arası (FAR) yordam örneği: ayrı dosyada toplama

### 7.1 Problem

Problem (derste sözlü, 02:15:09): `BL` ve `BH` üzerinden aldığı iki değeri toplayan ve `AX` üzerinden sonucu döndüren bir yordam (TOPLAMA) ve bu harici yordamı çağıran EXE tipi programı yazınız. İki bayt toplanınca taşma olabileceği için sonuç word tipindeki `AX`'te döndürülür.

### 7.2 Ana program

Ana programda yığın (`DW 20 DUP(?)`), veri segmenti (`sayi1` ve `sayi2` bayt, `sonuc` word) ve kod segmenti tanımlandı. `ANA PROC FAR` standart beş satırla başlar, `sayi1` `BL`'ye, `sayi2` `BH`'ye alınır, `CALL TOPLAMA` yapılır, `AX` `sonuc`'a yazılır ve `RETF` ile dönülür. Program `END ANA` ile biter. Değerler DEBUG'da `BX = 96FA` olarak görüldüğünden `sayi1 = 250 (FAh)` ve `sayi2 = 150 (96h)`'dır (ekrandan, 02:30:00).

`TOPLAMA` bu dosyada yoktur. Derleyici bunu görünce "tanımsız sembol" hatası verir. Bu yüzden dosyanın en üstünde derleyiciye "bu yordam başka yerde, yeri bağlama aşamasında söylenecek" denir; tipi de belirtilmelidir:

```asm
        EXTRN TOPLAMA:FAR
```

<!-- BELİRSİZ: ana program dosyasının tam metni karede görünmüyor; yukarıdaki anlatım altyazıdan ve DEBUG çıktısından kuruldu, segment adları doğrulanamadı. -->

Hoca bu satırı silip derleyince `Symbol not defined: TOPLAMA` hatası alındığını gösterdi: TOPLAMA değişken mi, etiket mi, fonksiyon mu, hiçbir şekilde tanımlı değildir.

### 7.3 Harici yordam dosyası

(ekrandan, 02:25:00 ve 02:30:00)

```asm
        PUBLIC TOPLAMA
codes   SEGMENT PARA 'kod'
        ASSUME CS:codes
TOPLAMA PROC FAR
        XOR AX, AX
        MOV AL, BL
        ADD AL, BH
        ADC AH, 0
        RETF
TOPLAMA ENDP
codes   ENDS
        END
```

- Yordam ayrı bir segmentte olduğu için segmentler arası çağrı gerekir ve `FAR` tanımlanır.
- Bu dosyanın kendi veri ve yığın segmentine ihtiyacı yoktur; yalnız kod segmenti tanımlanır.
- Toplamanın etkisiz elemanı 0 olduğu için önce `AX` sıfırlanır. `AL = BL`, sonra `AL = AL + BH`; taşma olursa elde `ADC AH,0` ile `AH`'ye eklenir.
- `END`'den sonra yordam adı yazılmaz, çünkü bu dosyada programın başlangıç yordamı yoktur. Bir "yordamlar" dosyası yazıp birçok yordamı orada toplamak ve başka programlarda kullanmak mümkündür.
- `PUBLIC TOPLAMA` satırı, yordamın başka dosyalardan kullanılabilmesini sağlar. Bir dosyada birçok yordam olabilir; bazıları public olur, bazıları olmaz. Hoca bu satırı başta unuttu ve bağlamada hata alındı.

**Soru:** TOPLAMA yordamında başta elde bayrağını (carry) temizlemek gerekir mi? **Cevap:** Gerekmez. Elde bayrağı `ADD AL,BH` işleminin sonucunda oluşur; işlemden önce 1 olsa bile, toplamada elde oluşmazsa bu işlem bayrağı sıfırlar.

### 7.4 Bağlama ve DEBUG

İki dosya ayrı ayrı derlendi (`masm 101220c.asm`, `masm 101220d.asm`), sonra iki `.obj` birlikte bağlandı:

```text
link 101220c.obj + 101220d.obj
```

`+` ile istenen sayıda obj dosyası birlikte bağlanabilir. Komut sonunda noktalı virgül konursa çıktı dosyası ilk verilen obj dosyasının adını alır (burada `101220c.exe`).

DEBUG'da adım adım:

- `CALL` çalışmadan önce kod segmenti `076E`, offset `0011`'dir; `SP = 0024`.
- Çağrılan yordamın segmenti `0770`'tir; `CALL` bu segmentin sıfırıncı offsetine gider. Segment de offset de değiştiği için yığına iki değer atılır: dönüşteki kod segmenti (`076E`) ve `CALL`'dan sonraki satırın offseti (`0016`).
- `CALL` sonrası `CS = 0770`, `IP = 0000`, `SP = 0020`: yığın 4 bayt büyüdü. `d ss:20` ile atılan değerler görülür.
- `XOR AX,AX` ile `AX = 0000`, `MOV AL,BL` ile `AX = 00FA`, `ADD AL,BH` ile `AX = 0090` ve elde bayrağı kurulur (`CY`), `ADC AH,00` ile `AX = 0190` olur (ekrandan, 02:30:00).
- `RETF` yığından iki değer çeker; `SP` 4 artar, `CS` ve `IP` eski değerlerine döner. `AX = 0190h` `sonuc`'a yazılır. `d ds:0` ile önce 250 ve 150, ardından `sonuc` alanında `0190h` görülür.

Hesap: $250 + 150 = 400 = 0190_{16}$; düşük bayt `90h` (144), yüksek bayt `01h`.

> **Ders sonrası not:** Hoca `RETF` için önce "stack pointer'ım 2'ye artacak" dedi, sonra "4 attı" diye düzeltti; FAR dönüşte iki word çekildiği için `SP` 4 artar.

**Soru:** COM tipi programda yığın segmenti yok diye uyarı alıyorduk; toplama dosyasını derlerken yığın segmenti olmadığı hâlde hata almadık. Bu dosyanın yalnız bir yordam olduğunu nasıl anlıyor? **Cevap:** Yığın kontrolü derleme aşamasında değil bağlama aşamasında yapılır. Bağlanan dosyalardan birinde (ana yordamın bulunduğu EXE dosyasında) yığın segmenti vardır ve tek bir yığın vardır; TOPLAMA'da `PUSH` yapılsa bile o yığın kullanılır. Bağlayıcı ayrıca `EXTRN` ile söz verilen TOPLAMA'nın gerçekten verilip verilmediğini kontrol eder; `PUBLIC` ile bu sağlanır.

## 8. Makrolar

### 8.1 Tanım ve sözdizimi

C'deki fonksiyon ve makro farkı gibi: fonksiyon kaç kez kullanılırsa kullanılsın tek bir yer kaplar; makro ise her yazıldığı yere kopyalanıp yapıştırılır.

```asm
ad      MACRO parametre1, parametre2, ...
        LOCAL etiket1, etiket2
        ...              ; makro kodu
        ENDM
```

- Önce makronun adı, ardından `MACRO` sözde komutu (pseudo-op), sonra makronun alacağı parametreler yazılır.
- Makro içinde kullanılan etiketler ana yordamdakilerle aynı adda olacaksa ya da makro birden çok kez kullanılıp her seferinde aynı etikete zıplanmaması isteniyorsa etiketler `LOCAL` ile tanımlanır.
- Makro `ENDM` ile biter. `ENDP` ve `ENDS`'ten önce ad yazılırken `ENDM`'den önce ad yazılmaz.
- Makrolar kullanılmadan önce tanımlanmalıdır; bu yüzden makro kodun üst kısmına yazılır.

### 8.2 Örnek: diziyi ikiye bölüp en küçük elemanı bulma

Problem (ekrandan, 02:35:00): "n elemanlı bir dizinin elemanlarını 2'ye bölen MAIN yordamın içinde dizinin en küçük elemanını bulan MACRO'yu COM tipi program için yazınız."

Program COM tipinde ve Syntax 2 ile yazıldı. Hoca ana yordamı önce `PROC FAR` yazdı; bir öğrenci COM olduğu için `NEAR` olması gerektiğini hatırlattı.

Ana yordamda bölme: `SI` indis olarak sıfırlanır, `CX = n` yapılır ve her eleman ikiye bölünür. Hoca sınıfa "dizinin elemanlarını ikiye nasıl bölerim?" diye sordu. Bir öğrenci `SHR` dedi. Sağa kaydırma ikiye bölmek, sola kaydırma ikiyle çarpmaktır; fikir doğrudur ama dizide `-2` vardır. Doğrusu aritmetik sağa kaydırma `SAR`'dır.

> **Hocanın vurgusu:** Burada `SHR` kullanan herkes hata yapmış olur. İşaretli dizide mantıksal değil aritmetik sağa kaydırma (`SAR`) yapılmalıdır; bu çok önemlidir.

Neden: bölmeden sonra en küçük eleman `-2/2 = -1` olmalıdır. `SHR` ile `-2` (`FEh`) `7Fh = 127` olur ve en küçük eleman yanlışlıkla 3'ün yarısı olan 1 bulunur.

Python ile kontrol: `SAR` ile dizi `5, -1, 2, 3, 5, 1, 2, 8` olur, en küçük `-1`. `SHR` ile `5, 127, 2, 3, 5, 1, 2, 8` olur, en küçük `1`.

Makro (`ENKCK`) ilk elemanı en küçük kabul edip `AL`'ye alır, sonra kalan elemanları karşılaştırır; daha küçüğünü bulursa `AL`'yi günceller. `SI` ana yordamda da kullanıldığı için makroda yeniden sıfırlanır; makro bittikten sonra ana yordam `SI` ile başka işlem yapmadığı için sorun çıkmaz. İlk eleman zaten `AL`'ye alındığı için `CX` bir azaltılır. Sayılar işaretli olduğu için `less`/`greater` ailesi kullanılır: `AL` zaten daha küçükse (`JL`) hiçbir şey yapmadan sonraki elemana geçilir (yanlış dal atlanır); değilse `AL` güncellenir.

Kod (ekrandan, 02:45:00 ve 02:50:00):

```asm
cseg    SEGMENT PARA 'ortak'
        ORG 100h
        ASSUME CS:cseg, SS:cseg, DS:cseg
ENKCK   MACRO dizi, n
        LOCAL L1
        XOR SI, SI
        MOV AL, dizi[SI]
        INC SI
        MOV CX, n
        DEC CX
L1:     CMP AL, dizi[SI]
        JL don
        MOV AL, dizi[SI]
don:    INC SI
        LOOP L1
        ENDM
ANA     PROC NEAR
        XOR SI, SI
        MOV CX, n
L1:     SAR dizi[SI], 1
        INC SI
        LOOP L1
        ENKCK dizi, n
        MOV kck, AL
        RET
ANA     ENDP
dizi    DB 10, -2, 4, 6, 10, 3, 5, 17
n       DW 8
kck     DB ?
cseg    ENDS
        END ANA
```

Makro, yordam gibi `CALL` ile değil doğrudan adıyla çağrılır ve parametre alır (`ENKCK dizi, n`). Sonuç bu örnekte `AL` üzerinden alınır.

### 8.3 Makro açılımı ve LOCAL

Derleyicinin yaptığı iş birebir şudur: makronun içindeki kodu kopyalar ve makronun çağrıldığı yere yapıştırır. Makro n kez çağrılırsa n kez kopyalanır. Yordamda her çağrıda dallanma ve yığına adres atma olurken, makro derleme aşamasında kopyalanır.

Bu örnekte ana yordamda da makroda da `L1` etiketi kullanıldı. Kopyalama sonrası aynı adda iki etiket olur. Bunu önlemek için makroda `LOCAL L1` yazılır; böylece derleyici bu etiketi yalnız makro içinde geçerli sayar ve her açılımda yeniden adlandırır. Ana yordamda `L1` olmasa bile makro art arda 2-3 kez çağrılırsa `L1`'ler yine çakışacaktır.

> **Ders sonrası not:** Makrodaki `don` etiketi `LOCAL` yapılmadı. Bu örnekte makro bir kez çağrıldığı için sorun çıkmaz; makro birden fazla çağrılırsa büyük olasılıkla `don` için de yeniden tanımlama hatası alınır, bu yüzden `LOCAL L1, don` yazılmalıdır.

### 8.4 Derleme ve DEBUG

`masm 101220e.asm` (hata yok), `link` (COM olduğu için beklenen "stack segment yok" uyarısı), `exe2bin`. `dir` ile hem COM hem EXE görülür; COM dosyası 53 bayttır.

DEBUG'da `u` ile ilk görülen şey ana yordamın kodlarıdır (`XOR SI,SI`, `MOV CX,...`, `SAR`, `INC`, `LOOP`). `LOOP`'un karşısında etiket yerine `0106` offseti yazar. Ardından makronun kopyalanmış kodları gelir: makro çağrısı yerine kodun kendisi görülür. Veriler `012Ah` adresinden başlar (53 baytlık dosyanın son 11 baytı).

Çalıştırmadan önce `d ds:012A` çıktısında dizi `0A FE 04 06 0A 03 05 11` (10, -2, 4, 6, 10, 3, 5, 17) görülür. `g` ile çalıştırıldıktan sonra dizi `05 FF 02 03 05 01 02 08`, `n` `08 00`, `kck` `FF` olur (ekrandan, 02:50:00). `FFh` işaretli sayılarda `-1`'dir: `-2`'nin yarısı.

**Soru:** Makro içinde birden fazla etiket olursa ne yapılır? **Cevap:** `LOCAL L1, L2` gibi virgülle ayrılarak hepsi yazılır.

**Soru:** Aynı adlı etiketlerde zaten en yakındakine zıplanmıyor mu, `LOCAL` gerekli mi? **Cevap:** Hoca büyük olasılıkla "aynı etiket iki kez tanımlandı" türünden bir hata alınacağını söyledi ama denemediğini, derleyip bakmak gerektiğini belirtti.

> **Ek bilgi (derste anlatılmadı):** MASM'de bir etiketin aynı modülde iki kez tanımlanması büyük olasılıkla "symbol is multiply defined" (yeniden tanımlama) hatası verir; assembler en yakın etiketi seçmez. Makro içindeki etiketler bu yüzden `LOCAL` ile tanımlanır.

## 9. Yordam ile makronun karşılaştırması

- Yordam derleme aşamasında değil çalışma aşamasında çağrılır. `NEAR` yordamda yığına bir offset, `FAR` yordamda hem segment hem offset atılır ve dallanılır. Yordam 300 kez çağrılırsa 300 kez dallanma olur.
- Makro 300 kez çağrılırsa kodu derleme aşamasında 300 kez kopyalanır; kod segmentinin boyutu büyür.
- Yordamda yığına değer koyma, `CALL` ile segment ve offset değiştirme gibi ek iş yükü vardır. Birkaç saat çevrimi (clock cycle) bile önemli sonuçlar doğurabilir.
- Yer çoksa ve daha hızlı çalışma isteniyorsa makro; yer kısıtlıysa ama işlem gücü sorun değilse yordam tercih edilir. Biri varken diğeri kullanılmaz diye düşünülmemeli; avantaj ve dezavantajlar bilinerek ihtiyaca göre seçilmelidir.

## Örnek Sorular

**Soru 1** (ekrandan, 01:15:00): 15 yaşından küçük ve 50 yaşından büyük 10 tane kişinin olduğu sıraya yaş koşulunu bozan 11. kişi karışmıştır. Sıradaki tüm kişilerin yaşları bilindiğine göre, sıraya sonradan karışan kişinin baştan kaçıncı sırada olduğunu bulan COM tipi ASM programını yazınız.

> **Çözüm (derste verildi):** Bölüm 3.4'teki kod. `BX` indis, `AL = 15`, `AH = 50`; `CMP dizi[BX],AL` / `JB sonraki`, `CMP dizi[BX],AH` / `JBE bulduk`, aksi hâlde `INC BX` ve `JMP don`. Bulununca `MOV sonuc, BL`. Sonuç 0 tabanlı indistir.

**Soru 2** (derste sözlü, 01:56:22): Sayı ve üs değerini ana yordamdan alıp `USTAL` yordamına yollayan ana yordamı ve üs alma işlemini gerçekleştiren `USTAL` yordamını EXE tipinde yazınız.

> **Çözüm (derste verildi):** Bölüm 6.2'deki kod. Sayı `BX`'te, üs `CX`'te gönderilir; yordam `AX = 1` yapıp `MUL BX`'i `LOOP` ile `CX` kez tekrarlar, sonuç `AX`'te döner. `sayi = 2`, `ust = 10` için `sonuc = 0400h = 1024`.

**Soru 3** (derste sözlü, 02:15:09): `BL` ve `BH` üzerinden aldığı iki değeri toplayan ve `AX` üzerinden sonucu döndüren yordamı ve bu harici yordamı çağıran EXE tipi programı yazınız.

> **Çözüm (derste verildi):** Bölüm 7.3'teki `TOPLAMA PROC FAR` (`XOR AX,AX`, `MOV AL,BL`, `ADD AL,BH`, `ADC AH,0`, `RETF`) ayrı dosyada `PUBLIC` ile yazılır; ana programda `EXTRN TOPLAMA:FAR` ile bildirilir, iki obj `link c.obj + d.obj` ile bağlanır. 250 ve 150 için `AX = 0190h = 400`.

**Soru 4** (ekrandan, 02:35:00): n elemanlı bir dizinin elemanlarını 2'ye bölen MAIN yordamın içinde dizinin en küçük elemanını bulan MACRO'yu COM tipi program için yazınız.

> **Çözüm (derste verildi):** Bölüm 8.2'deki kod. Bölme `SAR dizi[SI],1` ile yapılır; `ENKCK` makrosu `LOCAL L1` ile yerel etiket kullanır, işaretli karşılaştırma için `JL` kullanır. `10, -2, 4, 6, 10, 3, 5, 17` için sonuç `FFh = -1`.

**Soru 5** (derste sözlü, 02:38:28): İşaretli sayılardan oluşan bir dizinin elemanlarını ikiye bölmek için hangi komut kullanılmalıdır?

> **Çözüm (derste verildi):** `SAR` (aritmetik sağa kaydırma). `SHR` işaret bitini sıfırladığı için `-2` (`FEh`) `127` olur; `SAR` ile `-1` (`FFh`) elde edilir.

## Dersin Toparlaması

Ders, COM tipi programın ikinci sözdizimiyle yazılmış bir örnekle başladı. Bu örnekte `OR` ile bağlı iki koşullu bir `while` döngüsünün `JB` ve `JBE` atlamalarına nasıl çevrildiği, iki bellek işlenenli `CMP` olmadığı için eşiklerin yazmaçlara alınması ve DEBUG'da COM dosyasının kod-veri yerleşimi görüldü. Ardından EXE ve COM programları bellek, başlangıç yazmaçları, değişkenlerin yeri, bitiş yolu, dosya boyutu ve çalışma önceliği açısından karşılaştırıldı.

Dersin ikinci yarısında yordamlar işlendi: `CALL`'un dönüş adresini yığına atması, `RET`/`RETF`'in onu geri alması, `NEAR` çağrıda yalnız offset, `FAR` çağrıda segment ve offset atılması DEBUG'da adım adım izlendi. Ayrı dosyadaki yordam için `EXTRN`/`PUBLIC` ve çoklu obj bağlama gösterildi. Son olarak makroların derleme anında kopyalandığı, `LOCAL` etiket gereği ve `SAR`/`SHR` farkı bir örnekle anlatıldı; yordam ile makro arasındaki hız-yer dengesi vurgulandı. Yordamlar arası parametre aktarma yöntemleri ve segmentler arası örnekler sonraki derslerde ayrıntılandırılacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
