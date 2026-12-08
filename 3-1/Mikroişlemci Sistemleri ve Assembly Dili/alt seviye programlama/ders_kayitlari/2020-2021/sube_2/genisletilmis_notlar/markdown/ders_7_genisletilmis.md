# Ders 7 Genişletilmiş Notu: EXE Programlarının Derlenmesi ve DEBUG ile İzlenmesi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Örnek 1'in Yeniden Yazılması: Üçgenin Tipi
- 2. Her EXE Programında Bulunan Beş Satır
- 3. MASM ile Derleme ve LST, CRF Dosyaları
- 4. LINK ile Bağlama ve MAP Dosyası
- 5. Kod Segmentinin ve EXE Dosyasının Boyutu
- 6. DEBUG ile Adım Adım İzleme
- 7. Programı Farklı Değerlerle Denemek
- 8. Soru-Cevap: Araçlar, Visual Studio, Yığın ve RETF
- 9. Segmentlerle Birlikte Kullanılan Yazmaçlar
- 10. Örnek 2: Dizinin Sıralı Olup Olmadığı
- 11. Örnek 2'nin Derlenmesi ve Soru-Cevap
- 12. Örnek 3: Yıl Sonu Notları
- Örnek Sorular
- Dersin Toparlaması

## 1. Örnek 1'in Yeniden Yazılması: Üçgenin Tipi

Önceki derste akış diyagramı çizilip kodu yazılan üçgen sorusu bu derste Notepad++'ta baştan yazıldı ve ilk kez DOSBox'ta derlenip çalıştırıldı. Soru slaytta şöyledir (ekrandan, 00:05:00):

> 3 kenarı bilinen üçgenin tipini bulunuz. tip = 1 ⇒ eşkenar, tip = 2 ⇒ ikizkenar, tip = 3 ⇒ çeşitkenar.

EXE tipi programda üç segment vardır: data segment, stack segment ve code segment. Sıralarının derleyici açısından önemi yoktur. Ama genelde data ve stack segmenti üste yazılır, çünkü kod segmenti uzayıp gider. Notepad++'ta "Diller" menüsünden assembly seçilince kod renklendirilir ve yazım yanlışları daha kolay fark edilir.

Data segmentinde üç kenar byte olarak tanımlanır. Sonucun yazılacağı `tip` değişkeninin başlangıç değeri önemli olmadığı için `?` konur. Stack segmenti mutlaka `STACK` birleşim tipiyle tanımlanır, böylece yığın organizasyonunda çalışır. `DW 12 DUP(?)` 12 word'lük, yani 12 kez PUSH yapılabilecek bir yer ayırır. Programa kesme geldiğinde kesme mekanizması ya da işletim sistemi de zaman zaman bu yığını kullanır. Bu yüzden ihtiyaçtan en az 4-5 word büyük yığın ayrılmalıdır.

Kod segmentine girer girmez `ASSUME` ile hangi segment adının hangi segment yazmacına karşılık geldiği söylenir. Segment adları serbesttir. Sonra ana yordam tanımlanır. C'de `main` fonksiyonu nasıl zorunluysa burada da bir ana yordam gerekir, ama adı `main` olmak zorunda değildir. Bu örnekte adı `ANA`'dır. Programın tamamı (ekrandan, 00:45:00):

```asm
datasg   SEGMENT PARA 'veri'
a        DB 12
b        DB 17
c        DB 12
tip      DB ?
datasg   ENDS
stacksg  SEGMENT PARA STACK 'yigin'
         DW 12 DUP(?)
stacksg  ENDS
codesg   SEGMENT PARA 'kod'
         ASSUME CS:codesg, DS:datasg, SS:stacksg
ANA      PROC FAR
         PUSH DS              ; geri donus adreslerinin ayarlanmasi
         XOR AX, AX
         PUSH AX
         MOV AX, datasg       ; data segment degerinin ayarlanmasi
         MOV DS, AX
         MOV AL, a
         MOV BL, b
         MOV CL, c
         CMP AL, BL
         JE J1
         CMP AL, CL
         JE J2
         CMP BL, CL
         JE J2
         MOV tip, 3
         JMP SON
J1:      CMP AL, CL
         JNE J2
         MOV tip, 1
         JMP SON
J2:      MOV tip, 2
SON:     RETF
ANA      ENDP
codesg   ENDS
         END ANA
```

> **Ders sonrası not:** 00:45:00 karesinde `datasg` ve `stacksg` satırlarında `PARA` yerine `BYTE` yazıyor. Bu, 5. bölümdeki hizalama denemesinden kalan değişikliktir. Programın ilk hali `PARA` ile yazılmıştı (ekrandan, 00:15:00).

Kodun mantığı şöyledir. Kenarlar AL, BL ve CL'ye alınır. AL ile BL eşitse `J1`'e gidilir. Orada AL CL'ye de eşitse üçgen eşkenardır (`tip = 1`), değilse ikizkenardır (`J2`, `tip = 2`). AL ile BL eşit değilse AL ile CL, sonra BL ile CL karşılaştırılır. Bunlardan biri eşitse ikizkenardır. Hiçbiri eşit değilse çeşitkenardır (`tip = 3`). Hoca kodu yazarken `CMP BL, CL` karşılaştırmasını unuttuğunu fark edip ekledi.

FAR yordamdan `RETF` ile, NEAR yordamdan `F` olmadan `RET` ile dönülür. Sonra yordam `ENDP`, kod segmenti `ENDS` ile kapatılır. Programın bittiğini gösteren `END` komutundan sonra hangi yordamın ana yordam olarak çalıştırılacağı yazılır.

Yazım (sözdizimi) hatası yapılırsa derleyici uyarır. Mantıksal bir hata, örneğin bir `if` koşulunun yanlış kurulması ise ancak DEBUG aşamasında fark edilir.

## 2. Her EXE Programında Bulunan Beş Satır

Program çalışmadan önce segment yazmaçlarında (DS, SS, CS) çeşitli değerler vardır. Kod çalışmaya başladığında hangi kod segmentinde olunduğu bellidir. Ama verinin hangi data segmentinden alınacağı programcı tarafından ayarlanmalıdır. Yapılmak istenen aslında `MOV DS, datasg`'dir. Komut kümesinde (instruction set) segment yazmacına doğrudan böyle bir değer atayan komut yoktur. Bu yüzden datasg'nin 4 haneli onaltılık değeri önce AX'e alınır, sonra AX'ten DS'ye aktarılır:

```asm
MOV AX, datasg
MOV DS, AX
```

DS'ye yeni değer yazıldığı anda eski değeri kaybolur. Oysa program bittiğinde işletim sisteminin ya da programı çağıran başka bir programın kullandığı data segmentine geri dönülebilmelidir. Bu yüzden eski DS değeri önce yığına atılır. Fiziksel adrese erişmek için segment değeri 16 ile çarpılıp offset eklendiğini hatırlayın. Bir adres için hem segment hem offset gerekir. DS'nin hangi offseti verilirse verilsin sorun olmaz. Bu nedenle segment olarak DS, offset olarak 0 yığına konur:

```asm
PUSH DS        ; geri donus adreslerinin ayarlanmasi
XOR AX, AX
PUSH AX
```

İlk üç satıra "geri dönüş adreslerinin ayarlanması", son iki satıra "data segment değerinin ayarlanması" denir. Bu beş satır istisnasız bütün EXE programlarında vardır. Tek fark data segmentine verilen addır. Hoca bunun nedeninin kesmeler (interrupt) anlatılınca daha iyi anlaşılacağını söyledi.

> **Hocanın vurgusu:** Bu beş satır ana kod bloğuna başlamadan önce yapılan, her EXE programında olması gereken standart satırlardır.

## 3. MASM ile Derleme ve LST, CRF Dosyaları

Kaynak dosya `.asm` uzantısıyla kaydedildi (`191120a.asm`). Hoca dosyaları tarih ve harfle adlandırıyor: o günün ilk örneği `a`, ikincisi `b`. DOSBox'ta yerel disk önce bağlanır, sonra dosyanın olduğu klasöre geçilir (ekrandan, 00:20:00):

```text
Z:\>mount C C:\
Z:\>C:
C:\>cd asm
C:\ASM>dir 19*
C:\ASM>masm 191120a.asm
```

`dir 19*` ile adı `19` ile başlayan dosyalar listelenir. `*` "devamı herhangi bir şey olabilir" demektir. `dir` komutu klasördeki dosyaları ve alt klasörleri gösterir.

MASM (Microsoft Macro Assembler) derleyicidir. Komut satırında C derlerken kullanılan GCC'nin karşılığı gibi düşünülebilir. Sonda `;` olmadan çalıştırılınca MASM üç soru sorar:

- OBJ dosyasının adı: derleme başarılı olursa üretilecek nesne (object) kodu dosyası. Örnekte `test` verildi.
- LST dosyasının adı: varsayılanı `NUL.LST`'dir, yani ad verilmezse oluşturulmaz. Örnekte `test` verildi.
- CRF dosyasının adı: çapraz referans (cross reference) dosyası. Bu da varsayılan olarak oluşturulmaz. Örnekte `test` verildi.

Derleme sonunda "0 Warning Errors, 0 Severe Errors" yazdı. Birine uyarı, diğerine hata denebilir.

> **Hocanın vurgusu:** Bu tarafta birkaç durum dışında uyarı ile hata aynı şeydir. Yüksek seviyeli dillerde yüzlerce uyarıyla kod çalışabilir, ama burada uyarı bile olmamalıdır.

LST dosyasında yazılan kodun birebir aynısı, yorum satırlarıyla birlikte görülür. Her satırın yanında komutun offseti ve makine kodu (OBJ kod) karşılığı vardır. Örneğin bir CMP komutu iki onaltılık byte'tır. Segmentlerin hizalama, birleşim ve sınıf tipleri ile boyutları da listelenir. Birleşim tipi verilmeyen segment için `NONE` yazar. Bellekteki bir değişkene atıf yapan komutlarda adres henüz verilmemiştir, çünkü adresi program çalıştırılırken işletim sistemi verir. Bu yerler LST dosyasında `R` ile işaretlenir.

CRF dosyası, program birden fazla yordam içerdiğinde bu yordamların ve sembollerin birbirine nasıl bağlandığını gösterir. Nasıl kullanıldığı ilerideki derslerde görülecek. Notepad++'ta açıldığında ikili (binary) bir içerik görülür (ekrandan, 00:25:00).

Bu yardımcı dosyalar istenmiyorsa komutun sonuna `;` konur: `masm 191120a.asm;` soru sormadan yalnız `191120a.obj` dosyasını üretir.

## 4. LINK ile Bağlama ve MAP Dosyası

Hatasız derlenen OBJ dosyası LINK'ten geçirilir: `link 191120a.obj`. Sonda `;` yoksa LINK de soru sorar. EXE dosyasının adı için Enter'a basılırsa `191120a.exe` üretilir. MAP dosyası için ad verilirse (örnekte `test`) MAP dosyası da üretilir. Kütüphane sorusu bu derste hiç kullanılmayacağı için Enter ile geçilir. Bağlama başarılıysa uyarı ya da hata yazılmaz.

Neden tek adımda EXE üretilmiyor sorusuna hoca birkaç ders sonra birden fazla OBJ dosyası ayrı ayrı oluşturulup birlikte bağlanacağını söyledi. Bağlama adımının ayrı olmasının nedeni budur.

MAP dosyası segmentlerin nereye yerleştiğini gösterir (ekrandan, 00:30:00):

```text
 Start  Stop   Length Name     Class
 00000H 00003H 00004H DATASG   VERI
 00010H 00027H 00018H STACKSG  YIGIN
 00030H 00069H 0003AH CODESG   KOD

 Program entry point at 0003:0000
```

Veri segmenti 4 byte'tır: üç kenar ve `tip`. Yığın `18h` byte'tır. 12 word = 24 byte = `18h` (16 + 8). Kod segmenti `3Ah` byte'tır.

Hoca ardından segment hizalamasının etkisini göstermek için data segmentinin, sonra stack segmentinin hizalamasını `PARA` yerine `BYTE` yaptı ve yeniden derleyip `test2.map` üretti. Beklediği fark o gün görünmedi ve hoca bunu sonra yeniden göstereceğini söyleyerek geçti. <!-- BELİRSİZ: hizalama denemesinde gösterilmek istenen fark altyazıda açıklanmıyor -->

## 5. Kod Segmentinin ve EXE Dosyasının Boyutu

Kod segmentinin boyutu birkaç yolla bulunabilir. Birincisi LST dosyasındaki makine kodu byte'larını tek tek saymaktır. İkincisi her komutun kaç byte olduğuna komut kümesinden bakmaktır. Hoca bunun en yavaş yol olduğunu, sınav süresinin yetmediğini söyleyenlerin genelde bu yolu seçtiğini belirtti. Üçüncüsü offsetleri izlemektir. İlk komut `PUSH DS` 0000 offsetinden başlar ve 1 byte'tır. Sonraki komutların başladığı offsetler şöyle hesaplanır:

| Komut | Boy (byte) | Başlangıç offseti |
|---|---|---|
| `PUSH DS` | 1 | 0 |
| `XOR AX, AX` | 2 | 1 |
| `PUSH AX` | 1 | 3 |
| `MOV AX, datasg` | 3 | 4 |
| `MOV DS, AX` | 2 | 7 |
| `MOV AL, a` | 3 | 9 |
| `MOV BL, b` | 4 | 12 (`0Ch`) |
| `MOV CL, c` | 4 | 16 (`10h`) |
| `CMP AL, BL` | 2 | `14h` |
| `JE J1` | 2 | `16h` |

Son komut `RETF`'in makine kodu `CB`'dir, 1 byte'tır ve `39h` offsetindedir. Kod segmenti 0'dan `39h`'ye kadar gider, boyutu `3Ah` = 3 · 16 + 10 = 58 byte'tır. LST'deki byte'lar tek tek sayılsa da 58 çıkar.

> **Hocanın vurgusu:** "Kod segmentinin boyutu ne kadardır?" türünden sorular sorulur. Cevap LST, MAP ya da DEBUG'daki son komutun offsetinden hızlıca bulunabilir.

`dir 191120a.*` ile ASM, OBJ ve EXE dosyaları listelendi. EXE dosyası 618 byte'tır. Kod yalnız 58 byte iken dosyanın bu kadar büyük olmasının nedeni, EXE dosyasının başına programın nasıl yükleneceği ve çalıştırılacağı gibi bilgileri tutan bir başlık (header) eklenmesidir. Bu başlık 512 byte'tır. Geri kalanı data, stack ve code segmentleridir. Derleyici birkaç byte'ı da başka işler için koymuş olabilir. MAP dosyasına göre programın bellek görüntüsü `00000h` ile `00069h` arasıdır, yani `6Ah` = 106 byte'tır. 512 + 106 = 618 eder (ara adım eklendi).

## 6. DEBUG ile Adım Adım İzleme

EXE dosyası `191120a.exe` ya da yalnız `191120a` yazılarak çalıştırılabilir. Program çalışır ve hemen biter. Ekrana bir şey yazmadığı için hiçbir şey görülmez. C'de sonucu printf ile yazdırmayan bir programda olduğu gibi. Bu yüzden program `debug 191120a.exe` ile adım adım incelenir. Bu derste DEBUG komutlarının bir kısmı görüldü:

- `U` (unassemble): kod segmentinin başından itibaren komutları makine kodlarıyla gösterir. Tekrar `U` denince devam eder. `RETF`'ten sonraki satırlar bellekte rastgele duran değerlerin komut karşılıklarıdır, programla ilgisi yoktur.
- `R`: yazmaçların o anki değerlerini, bayrakları ve sıradaki komutu gösterir.
- `T` (trace): sıradaki tek komutu çalıştırır.
- `G` (go): programı başarılı biçimde sonlanana kadar çalıştırır.
- `D` (display): belleği gösterir. `D ds:0` data segmentini 0 offsetinden gösterir.
- `L` (load): programı yeniden yükler.
- `Q` (quit): DEBUG'dan çıkar.

`R` çıktısında AX, BX, CX, DX, SP, BP, SI, DI, DS, ES, SS, CS, IP ve sekiz bayrağın durumu görülür. Örneğin elde yoksa `NC` (no carry), yön bayrağı yukarı doğruysa `UP` yazar. Bu kısaltmaların hepsini ezberlemek gerekmez. Bunlar komut kümesinde değil, DEBUG'a özgü gösterimlerdir. Alt satırda sıradaki komutun `CS:offset` adresi, makine kodu ve komut yer alır.

> **Hocanın vurgusu:** DEBUG ortamında görülen her sayı, sonunda `H` yazmasa da onaltılıktır.

İzleme şöyle ilerledi (ekrandan, 00:40:00):

```text
AX=FFFF BX=0000 CX=006A DX=0000 SP=0018 BP=0000 SI=0000 DI=0000
DS=075A ES=075A SS=076B CS=076D IP=0000 NV UP EI PL NZ NA PO NC
076D:0000 1E        PUSH DS
-t
AX=FFFF BX=0000 CX=006A DX=0000 SP=0016 BP=0000 SI=0000 DI=0000
DS=075A ES=075A SS=076B CS=076D IP=0001 NV UP EI PL NZ NA PO NC
076D:0001 33C0      XOR AX,AX
```

`PUSH DS` 1 byte olduğu için CS değişmez, IP 1 artar. AX, BX, CX, DX, BP, SI, DI ve segment yazmaçları değişmez. Değişen SP'dir: `0018h`'den `0016h`'ye düşer. Yığının kapasitesi `18h` = 24 byte = 12 word'tür ve yığına her zaman word konduğu için SP 2 azalır.

`XOR AX, AX` 2 byte'tır, IP 1 + 2 = 3 olur. AX `0000` olur. PUSH komutu bayrakları etkilemez, XOR etkiler. Bu adımda sıfır bayrağı `NZ`'den `ZR`'ye, eşlik bayrağı `PO`'dan (odd parity) `PE`'ye (even parity) geçer. `PUSH AX` ile 0 yığına konur, SP yine 2 azalır.

Sıradaki `MOV AX, 076A` komutunda datasg'nin değeri görülür: `076Ah`. O anki DS ise `075Ah`'dir. `T` ile bu değer AX'e, sonra `MOV DS, AX` ile DS'ye alınır. Artık `D ds:0` programın verisini gösterir (ekrandan, 00:45:00):

```text
076A:0000  0C 11 0C 00 ...
```

12 = `0Ch`, 17 = `11h`, 12 = `0Ch`. Dördüncü byte `tip` için ayrılan yerdir. `?` ile tanımlandığı için içinde ne olacağı belli değildir. O anda bellekte 0 olduğu için 0 görülür.

`MOV AL, [0000]` satırında köşeli parantez bir adres gösterir. Veri söz konusu olduğu için bu adres data segmentindedir. Komut data segmentinin 0 offsetindeki bir byte'ı AL'ye alır. Bir byte alındığı, ilk operand AL byte olduğu için bellidir. DEBUG satırın sonunda o adresteki değeri de gösterir: `DS:0000=0C`. `T` ile AL `0Ch` olur. Sonra BL'ye 0001 adresindeki `11h`, CL'ye `0Ch` gelir.

`CMP AL, BL` (IP = `14h`) çalışır. AL ile BL eşit değildir. Sıradaki `JE J1` DEBUG'da `JZ` olarak görünür. Jump equal ile jump zero aynı komuttur, derleyici `JE`'yi `JZ` olarak çevirir. Eşitlik olmadığı için sıçrama olmaz, IP 2 byte ilerleyip `16h`'den `18h`'ye geçer. `CMP AL, CL` eşittir, bu yüzden `JZ` IP'yi `0034h`'ye götürür. Bu adres `J2`'dir.

`J2`'deki komut DEBUG'da `MOV BYTE PTR [0003], 02` olarak görünür. Önceki MOV komutlarında operandlardan biri byte yazmaç olduğu için işlemin boyu belliydi. Burada operand bir sayıdır ve 2 değeri bu adrese byte, word ya da doubleword olarak yazılabilir. Bu yüzden boyut başa `BYTE PTR` ile yazılır. `RETF`'ten önce `D ds:0` ile veri yeniden gösterildi: `0C 11 0C 02`. Sonuç ikizkenardır. `RETF` ile dönüldükten sonra çeşitli işlemler, örneğin `INT 20`, çalışır ve program biter (ekrandan, 00:50:00).

> **Ek bilgi (derste anlatılmadı):** Başta yığına konan eski DS ve 0, DOS'un programın önüne koyduğu PSP (Program Segment Prefix) bölgesinin başını gösterir. PSP'nin ilk iki byte'ı `INT 20h` komutudur. `RETF` bu adrese döndüğü için `INT 20h` çalışır ve program DOS'a döner. 00:50:00 karesinde `RETF`'ten sonra `075A:0000 INT 20` satırının görülmesi bundandır.

## 7. Programı Farklı Değerlerle Denemek

Program olası bütün durumlar için ayrı ayrı denendi. Her değişiklikten sonra yeniden `masm`, `link` ve `debug` yapılması gerekir. Bu kez `T` ile yalnız ilk beş satır çalıştırıldı, sonra `G` ile program sonuna kadar götürüldü ve `D ds:0` ile sonuç okundu:

- `c` 17 yapıldı: veri `0C 11 11`, sonuç 2 (ikizkenar). Kare bu durumu gösteriyor (ekrandan, 00:50:00).
- Başka bir ikizkenar kombinasyonu daha denendi, sonuç yine 2. <!-- BELİRSİZ: hangi kenarın değiştirildiği altyazıda net değil -->
- Bir kenar 18 yapıldı: veri `0C 11 12`, sonuç 3 (çeşitkenar).
- Üç kenar da 18 yapıldı: sonuç 1 (eşkenar).

> **Hocanın vurgusu:** Yazdığınız programı bütün olası değerler için ayrı ayrı deneyerek test etmelisiniz.

Bir öğrenci ilk beş komut çalışmadan data segmentine bakılınca neden farklı şeyler göründüğünü sordu. Hoca o anda DS'nin programa ait olmadığını, programın kendi data segmentine ancak DS'yi ayarlayan iki satır çalışınca erişildiğini anlattı.

Hoca EXE programlarını DOSBox üzerinden komut satırında derleyip, oluşan makine kodlarını ve adım adım izlemeyi gözlemlemeyi önerdi.

## 8. Soru-Cevap: Araçlar, Visual Studio, Yığın ve RETF

**Soru:** DOSBox'ta MASM ile derlerken "illegal command" hatası alınıyor. Nasıl çözülür?
**Cevap:** DOSBox'ta bağlanan klasörde (`C:\ASM`) `MASM.EXE`, `LINK.EXE`, `DEBUG`, `EDIT` ve çapraz referans araçları gibi programların bulunması gerekir. Bunlar ayrı birer programdır ve klasörde yoksa komut tanınmaz.

**Soru:** Hangi programlar kullanılacak?
**Cevap:** Üç program: MASM ile derlenir, LINK ile bağlanır, DEBUG ile çalıştırılıp izlenir.

**Soru:** Visual Studio'da data segment, ENDS gibi ifadeler sözdizimi hatası veriyor. Neden?
**Cevap:** Visual Studio'da C dosyasının içindeki assembly bloğunda tam program yazılamaz. Yalnız kod kesimi yazılabilir. Data ve stack segmenti tanımlanmaz, yığına DS atma gibi başlangıç satırları da yazılmaz, doğrudan kod bloğuyla başlanır. Kullanılacak değişkenler (örnekteki a, b, c, tip) yukarıda C tarafında tanımlanır. Hoca ayrıca dosyanın C++ değil C uzantılı olması gerektiğini söyledi. Bu yol, EXE programı DOSBox'ta çalıştırmayı öğrenmeden önce kodu deneyebilmek için gösterilmişti. Artık tam EXE programı yazılıp DOSBox'ta derlenebiliyor. Bir şeyi hızlıca denemek ve sonucu C ile ekrana yazdırmak için Visual Studio yine kullanılabilir.

**Soru:** Visual Studio'da baştan sona yalnız assembly'den oluşan `.asm` dosyası yazılamıyor mu?
**Cevap:** Yazılabiliyor. Bu, dönemin son haftasının konusu.

**Soru:** DEBUG'da stack pointer neye göre değişiyor?
**Cevap:** Yığın `DW 12 DUP(?)` ile tanımlandı. 12 word = 24 byte'tır. Onaltılık karşılığı: 24'ten 16 çıkınca 8 kalır, yani bir 16 ve bir 8 vardır, `18h`. Yığına bir şey konunca, örneğin DS, bu bir word'tür. `18h`'den 2 çıkar, `16h` kalır. Yığında kalan alan azaldığı için SP azalır.

**Soru:** Yığından bir şey çekilince SP tekrar artar mı?
**Cevap:** Evet.

**Soru:** Programın sonunda `POP DS` yapılmıyor. O zaman başta yığına atmanın anlamı ne?
**Cevap:** Programın sonundaki `RET` ya da `RETF` komutu yığından değer çeker. `RET` yığından bir word, `RETF` iki word çeker. Nereye dönüleceği yığından alınır. Bu işlemler `RETF`'in içinde otomatik olarak tanımlıdır. Hoca bir sonraki programda `RETF` çalışırken yığının nasıl değiştiğinin inceleneceğini söyledi.

> **Ek bilgi (derste anlatılmadı):** `RETF` önce IP'yi, sonra CS'yi yığından çeker. Başta önce DS, sonra 0 konduğu için `RETF` IP = 0 ve CS = eski DS değerini alır. Yani eski DS yığından `POP` ile değil, CS olarak çekilir.

## 9. Segmentlerle Birlikte Kullanılan Yazmaçlar

Hoca tanım ezberi yerine kavramın sorulacağını söyleyerek bir örnek verdi: segmentlerle birlikte kullanılan yazmaç grupları.

- Kod segmenti (CS) ile instruction pointer (IP).
- Data segmenti (DS) ile source index (SI), destination index (DI) ve BX.
- Stack segmenti (SS) ile stack pointer (SP).

Hoca DS grubunu sayarken önce "base pointer" dedi, hemen BX olarak düzeltti.

Hoca ayrıca akış diyagramından program yazma, boşluk doldurma ve uzun bir problemin programını yazma gibi soruların önemli olduğunu belirtti. Örnek olarak "byte tanımlı bir dizinin küçükten büyüğe sıralı olup olmadığını bulan EXE tipi assembly programını yazınız" sorusunu verdi. Bu soru dersin ikinci örneği oldu.

Pratik için hocanın önerisi şudur: Önceki programlama derslerinde tahtada çözülen bütün programlar, akış diyagramları ve örnekler assembly'de baştan sona yazılmalıdır. Hazır akış diyagramı ve assembly karşılığına bakarak çalışmak yetmez. Kodu kendiniz yazmalısınız.

> **Hocanın vurgusu:** Bu ders çalışılmadan, pratik yapılmadan kavranamaz. Kod mutlaka baştan sona kendiniz yazılmalıdır.

## 10. Örnek 2: Dizinin Sıralı Olup Olmadığı

Soru (ekrandan, 01:15:00):

> Byte tanımlı bir dizinin küçükten büyüğe sıralı olup olmadığını bulunuz.

### 10.1 Akış diyagramı

Programda kullanıcıdan bir şey okunmaz, ama değişkenleri belirtmek için girişe `n` ve `dizi[n]` yazıldı. Diyagram şöyledir (ekrandan, 01:30:00):

```text
START
  -> n, dizi[n]
  -> knt <- 0 ; i <- 0
  -> DÖNGÜ: knt == 0 && i < n-1 ?
       T: dizi[i] > dizi[i+1] ?
            T: knt <- 1
            F: (bir şey yapılmaz)
          i = i + 1
          -> DÖNGÜ başına
       F: knt == 0 ?
            T: S = 1   (sıralı)
            F: S = 0   (sırasız)
          -> STOP
```

`knt` (kontrol) dizi sıralı olduğu sürece 0 kalır. Döngü içinde sırasızlık bulunursa 1 yapılır ve döngüden çıkılır. Döngüden çıkmanın ikinci yolu dizinin son elemanına gelmektir. O durumda dizi sıralıdır.

Hoca neden `for` değil de `while` kullanıldığını vurguladı. Dizi sırasızsa sonuna kadar gitmeye gerek yoktur. 13 milyon elemanlı bir dizide ilk iki elemanın sırasız olduğu anlaşıldıysa bütün diziyi dolaşmak gereksizdir. Bu yüzden çevrim değişkeni `i` döngünün dışında tanımlanır.

Koşulun `i < n-1` olmasının nedeni şudur: son eleman ile ondan sonraki eleman karşılaştırılamaz. Karşılaştırma son elemandan bir önceki elemanla son eleman arasında biter. Dizinin son indisi zaten `n-1`'dir.

Döngüden sonra hangi koşulun bozulduğu anlaşılmalıdır. `knt` hâlâ 0 ise hiç sırasızlık bulunmamış, ikinci koşul bozulduğu için çıkılmıştır. Dizi sıralıdır ve `S = 1` olur. Değilse `S = 0` olur.

### 10.2 Yazmaç seçimi

Kodlamaya geçmeden önce hangi değişkenin hangi yazmaçta tutulacağına karar verilir. `n` döngü sayısı olduğu için CX'e, kontrol BX'e konur. `i` dizinin indisi olacağı için SI, DI ya da BX olabilir. BX kontrol için kullanıldığından `i` için SI seçildi. Diziye zaten dizi olarak erişilir. `S` de yalnız sonuçta bir kez yazılan bir değişkendir, yazmaca alınmaz.

### 10.3 Kod

Data segmentinde `n` DW olarak tanımlandı, çünkü CX'e alınacak. `S` için iki tasarım anlatıldı. `S` `?` ile tanımlanırsa iki kolda da değer yazılmalıdır. Başlangıç değeri 0 verilirse yalnız sıralı kolda `MOV S, 1` yazmak yeter. Başlangıç 1 verilip yalnız sırasız kolda 0 yazmak da olurdu. Derste 0 ile başlatma seçildi. Stack `DW 20 DUP(?)`'dır. Kod (ekrandan, 01:45:00 ve 01:55:00):

```asm
myds     SEGMENT PARA 'veri'
dizi     DB 1, 2, 3, 4, 5
n        DW 5
s        DB 0
myds     ENDS
myss     SEGMENT PARA STACK 'yigin'
         DW 20 DUP(?)
myss     ENDS
mycs     SEGMENT PARA 'kod'
         ASSUME CS:mycs, SS:myss, DS:myds
MAIN     PROC FAR
         PUSH DS
         XOR AX, AX
         PUSH AX
         MOV AX, myds
         MOV DS, AX

         XOR SI, SI
         MOV BX, 0
         MOV CX, n
         DEC CX
don:     CMP BX, 0
         JNE son_if
         CMP SI, CX
         JGE son_if
         MOV AL, dizi[SI]
         CMP AL, dizi[SI+1]
         JLE artir
         MOV BX, 1
artir:   INC SI
         JMP don
son_if:  CMP BX, 0
         JNE SON
         MOV s, 1
SON:     RETF
MAIN     ENDP
mycs     ENDS
         END MAIN
```

> **Ders sonrası not:** 01:45:00 karesinde `s DB ?` görünüyor. Hoca anlatırken başlangıç değerini 0 yapacağını söyledi ve 01:50:00 karesinde `s DB 0` görünüyor. DEBUG'da da başlangıç değerinin 0 olduğu söylendi. Kod 0 ile yazıldı.

Kodun yapımı şöyle anlatıldı:

- `i` başlangıçta 0'dır: `XOR SI, SI`. Kontrol de 0'dır. Bunun için `XOR BX, BX` daha etkilidir, ama sıfırlamanın tek yolu bu değildir. Farkı göstermek için `MOV BX, 0` yazıldı.
- `MOV CX, n` ve `DEC CX`: n elemanlı dizide en fazla `n-1` karşılaştırma yapılır. 1 ile 2, 2 ile 3, 3 ile 4, 4 ile 5 karşılaştırılır. 5'ten sonra karşılaştırılacak eleman yoktur.
- `don:` etiketi while koşulunun başıdır. `CMP BX, 0` ve `JNE son_if`: kontrol 0 değilse döngüden çıkılır. Hoca önce `CMP CX, 0` yazdı. Bir öğrenci BX olması gerektiğini söyledi ve hoca düzeltti.
- `CMP SI, CX` ve `JGE son_if`: koşul `i < n-1`'dir. Döngüden çıkmak için zıt koşul kullanılır. Küçüğün zıttı büyük eşittir, yani `JGE`.
- `CMP dizi[SI], dizi[SI+1]` yazılamaz (aşağıdaki soru-cevaba bakın). Önce `MOV AL, dizi[SI]`, sonra `CMP AL, dizi[SI+1]` yapılır. Dizi byte tanımlı olduğu için bir sonraki eleman bir sonraki adrestedir.
- `JLE artir`: küçük ya da eşitse sırasızlık yoktur ve `artir`'a gidilir. Değilse, yani büyükse, alttaki `MOV BX, 1` çalışır. Hoca if yapısını şöyle kurduğunu anlattı: koşul sağlanmazsa bir kola dallanılır, sağlanırsa alttan devam edilir. İki durumda da sonunda `artir`'a gelinir.
- `artir:` `INC SI` ile `i` bir artar, `JMP don` ile karşılaştırmanın başına dönülür.
- `son_if:` döngüden iki koşuldan biriyle çıkılır. `CMP BX, 0`, `JNE SON`: kontrol 0 değilse dizi sırasızdır. `s` zaten 0 olduğu için doğrudan sona gidilir. Eşitse `MOV s, 1`.

`S` `?` ile tanımlansaydı `JNE L1`, ardından `MOV s, 1` ve `JMP SON`, `L1:` etiketinde de `MOV s, 0` yazmak gerekirdi. Başlangıç değeri 0 seçilerek daha az kodla aynı tasarım yapıldı.

**Soru (hoca sordu):** `CMP dizi[SI], dizi[SI+1]` yazılabilir mi?
**Cevap (bir öğrenci):** İki bellek alanı karşılaştırılamıyor olabilir. Hoca doğruladı: komut kümesinde böyle bir komut yoktur. Önce birini, hangisi olduğu fark etmez, bir yazmaca almak gerekir.

> **Hocanın vurgusu:** İki bellek operandını doğrudan karşılaştırmak, sınavda yapılmaması gereken hatalardan biridir.

**Soru:** Above/below'lu komutlar da vardı. Neden greater/less kullanıldı?
**Cevap:** Soruda dizinin işaretli ya da işaretsiz olduğu söylenmediği için burada greater'lı komut görülmek istendi. İki türlü de çözülebilir. Sorunun "işaretli sayılardan oluşan byte dizisi" demesi durumunda greater/less, "işaretsiz sayılardan oluşan" demesi durumunda above/below kullanılmalıdır. Yani `JGE` yerine `JAE` gelir.

### 10.4 Kod üzerine soru-cevap

**Soru:** `S` için neden bir yazmaç kullanılmadı? Buna nasıl karar veriliyor?
**Cevap:** Bir değer programın akışında birden çok kez kullanılıyor, üzerinde işlem yapılıyorsa yazmaçta tutmak mantıklıdır. `S` ise yalnız bir satırda, sonuç olarak bir kez yazılıyor. Onu yazmaca alıp sonra belleğe yazmak tek kez atanan bir değer için lükstür. Önceki örnekte a, b ve c sürekli birbiriyle karşılaştırıldığı için yazmaçlara alındı. Yazmaç üzerinden işlem daha hızlıdır. `tip` ise yazmaca alınmadı. Alınsaydı her kolda AH'ye değer yazılır, en sonda `MOV tip, AH` yapılırdı. Bu kod da doğru çalışır, zaman açısından da çok fark etmez, ama tek kez kullanılan bir değişkeni yazmaca atamak makul değildir. Hoca çarpma ve bölmenin özellikle uzun süren işlemler olduğunu da ekledi.

**Soru:** `n` neden DB değil de DW tanımlandı?
**Cevap:** DW tanım, DB'ye göre veri alanında 1 byte fazla yer tutar. Ama `n` döngü sayacı olarak CX'e konacaktır. DB tanımlansaydı `MOV CX, n` yazılamazdı. Bunun yerine iki satır gerekirdi: `XOR CX, CX` ve `MOV CL, n` ya da `XOR CH, CH` ve `MOV CL, n`. Bu da kod tarafında 3 byte daha fazla yer ve daha yavaş çalışma demektir. Bu yüzden `n`'yi baştan word tanımlamak daha makuldür. Hoca 01:50:00 karesinde bu iki satırlık seçeneği ekranda gösterdi.

> **Hocanın vurgusu:** Döngüsel bir iş yapılıyorsa sayaç CX'te tutulur. Programı okuyan kişi CX'e bakınca işin en fazla kaç kez yapılacağını orada tuttuğunuzu varsayar. Döngü while ya da for olsun, `n` üzerinden yapılacaksa CX'e koyun. BL ya da CL kullanmak yerine buna alışın.

**Soru:** `MOV CX, n` yerine `LENGTH dizi` kullanılabilir miydi?
**Cevap:** Kullanılabilir. Önceki derste görülen `LENGTH`, `SIZE` ve `TYPE` sözde komutlarıyla dizinin eleman sayısı bulunabilir. Ama başkalarının kodlarında genelde `n` ile yazılmış hali görülür, çünkü yüksek seviyeli dillerdeki yaklaşıma daha yakındır. Hoca ayrıca dizi word tanımlı olsaydı `INC SI` yerine `ADD SI, 2` gerektiğini ve SI'nın 0, 2, 4, 6 diye ilerleyeceğini söyledi. O durumda SI ile CX'i karşılaştırmak doğru sonuç vermez. Bu da `n` üzerinden tanımı dikkatli yapmayı gerektirir.

## 11. Örnek 2'nin Derlenmesi ve Soru-Cevap

Dosya `191120b.asm` olarak kaydedildi. DOSBox'ta `mount C C:\`, `C:` ve `cd asm` adımları yeniden gösterildi. Hoca bunun bir yapılandırma dosyasıyla DOSBox açılırken otomatik yapılabileceğini, ama adımlar görülsün diye elle yaptığını söyledi. Sonra `masm 191120b.asm;` hatasız derledi, `link 191120b.obj;` EXE üretti ve `dir 191120b.*` ile ASM, OBJ ve EXE dosyaları görüldü.

`debug 191120b.exe` ile `U` çıktısında komutlar `RETF`'e kadar görüldü (ekrandan, 01:55:00). Örneğin `CMP AL, dizi[SI+1]` DEBUG'da `CMP AL, [SI+0001]`, `MOV s, 1` ise `MOV BYTE PTR [0007], 01` olarak görünür. `s` dizi (0-4) ve `n`'den (5-6) sonra 7 offsetindedir. Başlangıçta `SP = 0028h`'dir (20 word = 40 byte = `28h`).

İlk beş satır `T` ile çalıştırıldıktan sonra `D ds:0` ile `01 02 03 04 05`, ardından `05 00` görüldü. Bu `n`'dir. Word tanımlı olduğu için düşük anlamlı byte düşük adreste, yüksek anlamlı byte yüksek adrestedir. Değer `0005h`'tir. Sonra `s` gelir, başlangıç değeri 0'dır. `G` ile program bitince `s` 1 oldu, çünkü dizi küçükten büyüğe sıralıdır. Sonra dördüncü eleman 6 yapıldı (`1, 2, 3, 6, 5`). Yeniden derleyip bağlayıp çalıştırınca `s` 0 kaldı, çünkü dizi sıralı değildir.

Aradan sonra sohbetten gelen sorular cevaplandı.

**Soru:** Kaydedilen `.asm` dosyası mount işleminden sonra bulunamadı. Neden?
**Cevap:** Dosya adı kısa olmalıdır, en fazla 5-6, hadi 10 karakter. Alt çizgi, tire gibi karakterler ve Türkçe karakter kullanılmamalıdır. O dönemde Türkçe karakter desteği yoktu diye düşünün. `ornek1.asm`, `ornek2.asm` gibi adlar sorun çıkarmaz.

**Soru:** Dosyanın kaydedildiği yer önemli mi?
**Cevap:** Evet. Dosyanın bulunduğu klasörün yolunda da Türkçe karakter ve boşluk olmamalıdır. Hoca bu yüzden masaüstü yerine `C:\asm` klasörünü kullandığını söyledi.

**Soru:** Derleme ve bağlama adımları yeniden gösterilebilir mi?
**Cevap:** `masm 191120b.asm;` ile derlenir. MASM, Microsoft Assembler'ın kısa adıdır. Hata varsa satır numarasıyla bildirilir. Hoca kasıtlı bir hata yaptı ve MASM "15. satırda X diye bir sembol tanımıyorum" dedi. AX yazılacak yere X yazılmıştı. Düzeltilip yeniden derlendi. Sonra `link 191120b.obj;` ile OBJ dosyası bağlanır. `.asm` değil `.obj` yazılır, çünkü derleme sonucunda bu adla bir OBJ dosyası zaten oluşmuştur. Hata yoksa her şey yolundadır. Ekrana bir şey yazan program doğrudan adıyla çalıştırılabilir. Bu program yazmadığı için `debug 191120b.exe` ile çalıştırılır: `U` ile kodlar görülür, `T` ile satırlar tek tek çalıştırılır, istenirse `G` ile sonuna gidilir, `D ds:0` ile sonuca bakılır. Bunun için `s`'nin data segmentinde nerede olduğu bilinmelidir. Son denemede dizi sırasız olduğu için 0 görüldü.

**Soru:** Kod segmentinin ne kadar yer kapladığı hangi dosyadan görülüyordu?
**Cevap:** LST dosyasından. DEBUG'da `U` ile de bakılabilir. Son komut `RETF` `0036h` offsetindedir, bir sonraki adres `0037h`'dir. Kod segmenti `37h` = 3 · 16 + 7 = 55 byte'tır.

**Soru:** DS ayarlanmadan `G` deyince `D ds:0` farklı sonuçlar gösteriyor. Neden?
**Cevap:** `G` programı başarıyla bitirir ve sonuç doğru hesaplanır. Ama DEBUG en son bırakılan data segmentinde kalır. `D` ile görüntülenen segment sonuçların yazıldığı segment olmaz. Bu yüzden önce ilk beş satır çalıştırılıp DS ayarlanır, sonra `G` ve `D ds:0` kullanılır.

**Soru:** `T` ile nerede durulacağı, örneğin DS'nin `076A` olduğu noktaya gelindiği nasıl anlaşılır?
**Cevap:** `L` ile program yeniden yüklenebilir. Baştaki beş komutun mutlaka çalıştırılması gerekir. `MOV AX, myds` satırı AX'e veri segmentinin değerini alır. `MOV DS, AX` çalışınca DS'nin değiştiği görülür. Bundan sonra data segmenti görüntülenebilir. Öncesinde `D ds:0` anlamsız değerler gösterir. Sonrasında `1, 2, 3, 4, 5` görülür.

## 12. Örnek 3: Yıl Sonu Notları

### 12.1 Soru

Ekrandaki soru şöyledir (ekrandan, 02:25:00):

> Alt Seviye Programlama dersinin yıl sonu notları hesaplanmaktadır. Eşik değerin altında notu olan öğrenciler başarısız, eşik değerin üstünde notu olan öğrencilerin not ortalaması hesaplanır ve ortalamanın altındaki öğrenciler bütünlemeye girmeye hak kazanır. Ortalamanın üstündeki öğrenciler ise dersten başarılı sayılır. 280 kişinin aldığı dersten başarılı, başarısız ve bütünlemeye kalan öğrenci sayısını bulunuz.

<!-- BELİRSİZ: soru metninin satır sonları kameranın altında kalıyor; "öğrenciler" ve "sayılır" sözcükleri altyazıdaki anlatımdan tamamlandı -->

Hoca eşiği örnek olarak 40 aldı: 40'ın altında kalan başarısızdır. 40'ın üstündekilerin yıl sonu not ortalaması alınır. Ortalamanın altında kalanlar bütünlemeye girer, üstünde kalanlar başarılı sayılır.

### 12.2 Akış diyagramı

Hoca assembly'ye geçmeden algoritmayı akış diyagramıyla tasarladı (ekrandan, 02:25:00 ve 02:45:00):

```text
START
  -> esik, n, not[n]
  -> kalan = 0 ; but = 0 ; basarili = 0 ; topNot = 0
  -> i <- 0 .. n-1 (adım 1) döngüsü:
       not[i] >= esik ?
         T: topNot += not[i]
         F: kalan++
     döngü bitince -> (1)
(1)
  -> esikustu = n - kalan
     ort = topNot / esikustu
  -> i <- 0 .. n-1 (adım 1) döngüsü:
       ort <= not[i] ?
         T: basarili++
         F: not[i] >= esik ?
              T: but++
              F: (bir şey yapılmaz)
     döngü bitince -> STOP
```

İlk döngüde eşiğin altındaki öğrenciler kalan sayısını bir artırır. Eşiğe eşit olanlar da geçmiş sayılır, bu yüzden koşul büyük eşittir. Eşik ve üstündeki notlar toplama eklenir. `n` öğrenciden kalanlar çıkarılınca eşik üstündeki öğrenci sayısı, toplam bu sayıya bölününce ortalama bulunur. İkinci döngüde bütün dizi yeniden dolaşılır. Hoca farklı çözümler de olabileceğini, ama kafa karıştırmamak için bu çözümü seçtiğini söyledi. Bir not ortalamadan büyükse başarılı sayısı artar. Ortalamadan küçük olan her not bütünlemeye girmez: aynı zamanda eşiğin üstünde olması gerekir. Bu durumda bütünleme sayısı artar.

Diyagram üzerinde yazmaç seçimi kırmızı kalemle işaretlendi (ekrandan, 02:45:00): `n` için CX, `i` için SI, ilk döngüde `not[i]` için AL, ortalama için AL, ikinci döngüde `not[i]` için AH. İlk döngüdeki `esikustu` ve `d1` etiketleri de diyagrama yazıldı.

### 12.3 Ekranda yazılan kod

Altyazı 02:25:32'de, hocanın yazmaç seçimine başladığı yerde biter. Kodun yazılışı yalnız karelerden izlenebiliyor. Bu yüzden aşağıdaki satırların derste nasıl anlatıldığı bilinmiyor. <!-- BELİRSİZ: 02:25:32 sonrasının altyazısı yok; kod yalnız karelerden aktarıldı --> Data ve stack kısmı (ekrandan, 02:35:00):

```asm
mystack  SEGMENT PARA STACK 'y'
         DW 20 DUP(?)
mystack  ENDS
myds     SEGMENT PARA 'v'
n        DW 280
kalan    DW 0
but      DW 0
basarili DW 0
topNot   DW 0          ;100*80 = 28000
esik     DB 40
notlar   DB 280 DUP(...)
myds     ENDS
```

<!-- BELİRSİZ: notlar dizisinin DUP içindeki değeri ve ASSUME satırının tamamı karelerde okunmuyor -->

Kod kısmı, 02:55:00 karesindeki haliyle (ekrandan, 02:55:00):

```asm
CAN      PROC FAR
         PUSH DS
         XOR AX, AX
         PUSH AX
         MOV AX, myds
         MOV DS, AX

         XOR SI, SI
         MOV CX, n
L1:      MOV AL, notlar[SI]
         CMP AL, esik
         JAE esikustu
         INC kalan
         JMP d1
esikustu: CBW                  ; AL -> AX
         ADD topNot, AX
d1:      INC SI
         LOOP L1

         MOV CX, n
         SUB CX, kalan

         XOR DX, DX
         MOV AX, topNot
         DIV CX                ;DX:AX / CX -> Bolum: AX, Kalan: DX

         XOR SI, SI
         MOV CX, n
L2:      MOV AH, notlar[SI]
         CMP AL, AH
         JBE gecti
         CMP AH, esik
         JB kaldi
         INC but
         JMP kaldi
gecti:   INC basarili
kaldi:   INC SI
         LOOP L2
         RETF
CAN      ENDP
mycs     ENDS
         END CAN
```

Kodun akış diyagramıyla ilişkisi karelerden şöyle okunur. İlk döngü `LOOP L1` ile CX = n kez döner. Eşik ve üstündeki not `CBW` ile AX'e genişletilip word tanımlı `topNot`'a eklenir. Sonra `CX = n - kalan` eşik üstü öğrenci sayısıdır. `DX:AX / CX` bölmesinde bölüm, yani ortalama, AX'e düşer. Ortalama AL'de kalır. İkinci döngüde her not AH'ye alınır ve `ort <= not[i]` ise `gecti`'ye gidilir. Değilse not eşiğin altındaysa hiçbir sayaç artmaz, eşik ve üstündeyse `but` artar. `topNot` satırındaki yorum, toplamın 16 bitte tutulabileceğini gösteren bir üst sınır hesabıdır. Son karede (03:00:00) `but` değerinin döngü içinde BX'te sayılıp sonunda `MOV but, ...` ile belleğe yazılmasına geçildiği görülüyor. Bu değişiklik kayıtta tamamlanmıyor.

> **Ek bilgi (derste anlatılmadı):** `CBW`, AL'nin işaret bitini AH'ye kopyalar. Notlar 0-100 arasında olduğu için işaret biti 0'dır ve AH = 0 olur, yani değer korunur. 127'den büyük bir byte değeri `CBW` ile negatif bir word'e dönüşürdü. İşaretsiz genişletme için `XOR AH, AH` (ya da `MOV AH, 0`) kullanılır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:05:00): 3 kenarı bilinen üçgenin tipini bulunuz. tip = 1 ⇒ eşkenar, tip = 2 ⇒ ikizkenar, tip = 3 ⇒ çeşitkenar.

> **Çözüm:** 1. bölümdeki program. Kenarlar 12, 17, 12 iken `tip = 2` bulunur. Diğer denemeler: üç kenar 18 ise 1, kenarların hepsi farklıysa 3.

**Soru 2** (derste sözlü, 00:32:32): Üçgen programının kod segmentinin boyutu ne kadardır?

> **Çözüm:** Son komut `RETF` `0039h` offsetinde ve 1 byte olduğu için boyut `3Ah` = 58 byte'tır. MAP dosyasında da `CODESG` uzunluğu `0003AH` görünür.

**Soru 3** (derste sözlü, 00:34:22): Kod 58 byte iken EXE dosyası neden 618 byte'tır?

> **Çözüm:** EXE dosyasının başında 512 byte'lık başlık vardır. Geri kalan 106 byte (`6Ah`) MAP'teki program görüntüsüdür (`00000h`–`00069h`). 512 + 106 = 618.

**Soru 4** (derste sözlü, 01:19:00): Kod segmentiyle, data segmentiyle ve stack segmentiyle birlikte kullanılan yazmaçlar nelerdir?

> **Çözüm:** CS ile IP; DS ile SI, DI ve BX; SS ile SP.

**Soru 5** (ekrandan, 01:15:00): Byte tanımlı bir dizinin küçükten büyüğe sıralı olup olmadığını bulunuz.

> **Çözüm:** 10. bölümdeki akış diyagramı ve program. `1, 2, 3, 4, 5` için `s = 1`, `1, 2, 3, 6, 5` için `s = 0`.

**Soru 6** (derste sözlü, 01:40:11): `CMP dizi[SI], dizi[SI+1]` yazılabilir mi?

> **Çözüm:** Hayır. İki bellek operandını karşılaştıran komut yoktur. Önce `MOV AL, dizi[SI]`, sonra `CMP AL, dizi[SI+1]` yazılır.

**Soru 7** (derste sözlü, 01:13:18): Yığın `DW 12 DUP(?)` ile tanımlıyken başlangıçta SP kaçtır, `PUSH DS`'den sonra kaç olur?

> **Çözüm:** 12 word = 24 byte = `18h`. Başta SP = `0018h`, bir PUSH'tan sonra `0016h`.

**Soru 8** (ekrandan, 02:25:00): 280 kişinin aldığı dersten başarılı, başarısız ve bütünlemeye kalan öğrenci sayısını bulunuz (soru metni 12.1'de).

> **Çözüm:** 12.2'deki akış diyagramı ve 12.3'te ekranda görülen kod. Kodun anlatımı altyazıda yok.

## Dersin Toparlaması

Bu derste EXE tipi bir assembly programının yazılıştan çalıştırmaya kadar bütün yolu izlendi. Program Notepad++'ta yazılıyor, DOSBox'ta `masm` ile OBJ dosyasına derleniyor, `link` ile EXE dosyasına bağlanıyor, `debug` ile adım adım izleniyor. Her EXE programının başında geri dönüş adresini ve DS'yi ayarlayan beş satır bulunur. Program `RETF` ile biter. LST, MAP ve DEBUG çıktısı kod segmentinin boyunu bulmak için kullanıldı. EXE dosyasının boyunun 512 byte'lık başlıktan geldiği gösterildi. DEBUG'da SP'nin her PUSH'ta 2 azaldığı, XOR'un bayrakları değiştirdiği, `JE`'nin `JZ` olarak göründüğü ve sayıların onaltılık olduğu görüldü.

Derste ayrıca iki örnek akış diyagramından assembly'ye çevrildi: dizinin sıralı olup olmadığını bulan program ve yıl sonu notlarından başarılı, başarısız ve bütünlemeye kalan öğrenci sayısını bulan program. Bu örneklerde yazmaç seçimi (sayaç için CX, indis için SI, tek kullanımlık değişkenler bellekte), while döngüsünün compare ve koşullu sıçramalarla kurulması, bellekten belleğe karşılaştırma yasağı ve işaretli/işaretsiz sıçrama seçimi vurgulandı. Hoca `RETF` çalışırken yığının nasıl değiştiğinin bir sonraki programda inceleneceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
