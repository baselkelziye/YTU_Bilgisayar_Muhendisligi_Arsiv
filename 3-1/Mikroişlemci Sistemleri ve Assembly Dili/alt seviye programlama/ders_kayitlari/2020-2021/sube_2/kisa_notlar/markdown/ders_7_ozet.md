# Ders 7 Çalışma Özeti: EXE Programlarının Derlenmesi, DEBUG ile İzlenmesi ve Örnek Programlar

## Genel Konular

- EXE tipi programın iskeleti (üçgen tipi örneği üzerinden)
  - Programda üç segment bulunur: data segment, stack segment ve code segment. Sıraları serbesttir; alışkanlık olarak data ve stack segment üstte yazılır, çünkü code segment uzar.
  - Segment tanımında hizalama (`PARA`, `BYTE`) ve sınıf adı (`'veri'`, `'yigin'`, `'kod'`) verilir. Stack segmentin birleştirme tipi mutlaka `STACK` yazılır.
  - `ASSUME` ile hangi segment yazmacının hangi segment adına karşılık geldiği bildirilir. Segment adları serbestçe seçilebilir.
  - Ana yordam `PROC FAR` olarak tanımlanır. Adı `main` olmak zorunda değildir (`ANA`, `MAIN`, `CAN` gibi). `END <ana yordam adı>` hangi yordamın ilk çalışacağını söyler.
- Her EXE programında bulunan beş satır
  - `PUSH DS`, `XOR AX, AX`, `PUSH AX`: geri dönüş adreslerinin ayarlanması (eski DS değeri ve 0 ofseti yığına atılır).
  - `MOV AX, <data segment adı>`, `MOV DS, AX`: data segment değerinin ayarlanması. `MOV DS, datasg` diye doğrudan bir komut komut setinde yoktur, bu yüzden değer AX üzerinden taşınır.
  - Bu beş satır bütün EXE programlarında aynıdır; değişen tek şey data segmentin adıdır.
- Derleme ve bağlama adımları (DOSBox)
  - `mount C C:\`, `C:`, `cd asm` ile çalışma klasörüne geçilir. `dir 19*` gibi yıldızlı arama ile dosyalar listelenir.
  - `masm dosya.asm` OBJ dosyasını üretir. Noktalı virgülsüz çalıştırılırsa OBJ, LST ve CRF dosyalarının adlarını sorar; sonuna `;` konursa sormadan yalnız OBJ üretir.
  - `link dosya.obj` EXE dosyasını üretir. Noktalı virgülsüz çalıştırılırsa EXE, MAP ve LIB adlarını sorar.
  - Assembly tarafında uyarı (warning) ile hata (severe error) arasında fark gözetilmez; uyarı bile kalmamalıdır.
- Yardımcı dosyalar
  - LST dosyası: kaynak kodun yanında her komutun makine kodunu, segment boyutlarını, sembolleri ve hataları gösterir. Bellekteki değişkene başvuran komutların adres alanı henüz belli olmadığından `R` ile işaretlenir.
  - CRF dosyası: çapraz başvuru (cross-reference) bilgisi; yordamların birbirine nasıl bağlandığını izlemek için kullanılır.
  - MAP dosyası: her segmentin başlangıç, bitiş, uzunluk ve sınıf bilgisi ile programın giriş noktası (ekrandan, 00:30:00).
- Kod segment boyutunun bulunması
  - LST dosyasında son komutun (`RETF`, makine kodu `CB`) ofseti `0039h` olduğundan kod segment `3Ah` = 58 bayttır.
  - DEBUG'da `U` ile kod listelenir; `RETF`'ten sonraki ilk ofset kod segment boyutunu verir.
- EXE dosyasının boyutu
  - 58 baytlık koda karşın EXE dosyası 600 baytın üzerindedir (ekranda 619 bayt, 00:35:00). Bunun 512 baytı EXE başlık (header) bilgisidir.
- DEBUG komutları
  - `U` (unassemble), `R` (register durumu), `T` (trace, tek komut çalıştırır), `D` (display, örn. `d ds:0`), `G` (go, programı sonuna kadar çalıştırır), `L` (load, yeniden yükler), `Q` (quit).
  - DEBUG'da görülen bütün değerler, sonunda `h` olmasa da onaltılıktır.
  - Kendi data segmentimizi görmek için önce baştaki beş satır çalıştırılmalıdır; yoksa `d ds:0` başka bir segmenti gösterir.
- Örnek 2: byte tanımlı bir dizinin küçükten büyüğe sıralı olup olmadığının bulunması (akış diyagramı ve kod).
- Örnek 3: eşik değere göre başarısız, bütünlemeye kalan ve başarılı öğrenci sayısının bulunması (akış diyagramı, `CBW`, `DIV`, `LOOP`).
- Visual Studio satır içi assembly (`__asm`) ile tam EXE programı arasındaki fark.

## Hocanın Özellikle Vurguladığı Kısımlar

- Stack segment ihtiyaçtan 4-5 word büyük tanımlanmalıdır
  - Kesme mekanizması ve işletim sistemi programın yığınını zaman zaman kullanır.
- Kod segment boyutu sınavda sorulabilir
  - Komutlar tek tek sayılabilir, komut setinden her komutun boyu bulunabilir ya da LST dosyasına bakılabilir.
- Uyarılar da hatadır
  - Yüksek seviyeli dillerdeki gibi uyarılara aldanmamak gerekir.
- Segment yazmaçları ve birlikte kullanılan yazmaçlar
  - CS ile IP; DS ile SI, DI ve BX; SS ile SP birlikte düşünülmelidir.
- Önce akış diyagramı çizilmeli
  - Algoritma akış diyagramında tasarlanır, sonra yazmaç ataması yapılır, en son kod yazılır. Akış diyagramı olmadan kod yazmak zorlaşır.
- İşaretli ve işaretsiz karşılaştırma
  - Soru "işaretli sayılardan oluşan dizi" diyorsa `JG/JL/JGE/JLE`, "işaretsiz sayılar" diyorsa `JA/JB/JAE/JBE` kullanılır. Notlar negatif olamayacağı için işaretsiz kabul edilir.
- Operand boyutları her iki tarafta aynı olmalıdır
  - "Küçük büyüğün içine sığar" yaklaşımı assembly'de geçerli değildir. Byte değeri word ile toplamak için önce `CBW` ile AL, AX'e genişletilir.
- Değişken türleri en kötü duruma göre seçilmelidir
  - 280 öğrencinin not toplamı en fazla 28000 olduğundan word yeter; 780 öğrenci olsaydı (78000 > 65535) double word gerekirdi.
- Döngü sayacı her zaman CX'te tutulmalıdır
  - Okuyan programcı CX'i görünce döngü sayısını anlar. Bu yüzden `n` baştan word tanımlanır.
- Sıralılık kontrolünde `for` değil `while` mantığı
  - Sırasızlık erken bulunursa dizinin geri kalanını dolaşmaya gerek yoktur.

## Kısa Tekrar Notları

- EXE programı: data, stack ve code segment; `ASSUME`; `PROC FAR`; `RETF`; `ENDP`; `ENDS`; `END <ana yordam>`.
- Beş standart satır: `PUSH DS`, `XOR AX,AX`, `PUSH AX`, `MOV AX,datasg`, `MOV DS,AX`.
- Derleme: `masm x.asm;` → `link x.obj;` → `debug x.exe`.
- LST: makine kodu ve segment boyutları; MAP: segment başlangıç/bitiş/uzunluk; CRF: çapraz başvuru.
- EXE başlığı 512 bayttır.
- `PUSH` sonrası SP 2 azalır, `POP` sonrası 2 artar. 12 word'lük yığında başlangıç SP'si `0018h` olur.
- `PUSH` bayrakları etkilemez; `XOR AX,AX` sonrası bayraklar `ZR` ve `PE` olur.
- DEBUG çeviride `JE` yerine `JZ`, `JNE` yerine `JNZ` gösterir; ikisi aynı komuttur.
- `MOV tip, 2` derlendiğinde `MOV BYTE PTR [0003], 02` olur; bellek-sayı işlemlerinde boyut `BYTE PTR` ile belirtilir.
- İki bellek operandı doğrudan karşılaştırılamaz; biri önce yazmaca alınır.
- Etiket adı değişken adıyla aynı olamaz; `NOT` gibi ayrılmış sözcükler değişken adı olamaz.
- `LOOP` CX'i kendisi azaltır; döngüden çıkınca CX = 0 olur, ikinci döngü için CX yeniden yüklenir.
- `DIV CX`: DX:AX / CX; bölüm AX'te, kalan DX'tedir. Öncesinde DX sıfırlanır.
- `CBW`: operandsız; AL'yi işaretini koruyarak AX'e genişletir.
- DOSBox'ta dosya adları kısa olmalı, Türkçe karakter, boşluk ve alt çizgi içermemelidir; dosyanın bulunduğu klasör yolu için de aynısı geçerlidir.

## Detaylı Açıklamalar

- **Üçgen tipi programı ve EXE iskeleti.** Geçen haftaki örnek tam EXE olarak yeniden yazıldı (ekrandan, 00:45:00):

  ```asm
  datasg   SEGMENT BYTE 'veri'
  a        DB 12
  b        DB 17
  c        DB 12
  tip      DB ?
  datasg   ENDS
  stacksg  SEGMENT BYTE STACK 'yigin'
           DW 12 DUP(?)
  stacksg  ENDS
  codesg   SEGMENT PARA 'kod'
           ASSUME CS:codesg, DS:datasg, SS:stacksg
  ANA      PROC FAR
           PUSH DS          ; geri donus adreslerinin ayarlanmasi
           XOR AX, AX
           PUSH AX
           MOV AX, datasg   ; data segment degerinin ayarlanmasi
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

  - `tip` için 1 eşkenar, 2 ikizkenar, 3 çeşitkenar anlamına gelir. Başlangıç değeri önemsiz olan değişkenler `?` ile tanımlanır.
  - Hoca ilk yazımda data ve stack segmenti `PARA` hizalamalı yazdı, sonra hizalamanın etkisini göstermek için `BYTE` yaptı.
  - `RETF` uzak (far) yordamdan, `RET` yakın (near) yordamdan dönüş içindir.
- **MAP dosyası.** `PARA` hizalamalı ilk sürümde MAP dosyası şunu gösterdi (ekrandan, 00:30:00): DATASG `00000H`–`00003H` (uzunluk `4H`), STACKSG `00010H`–`00027H` (uzunluk `18H`), CODESG `00030H`–`00069H` (uzunluk `3AH`), giriş noktası `0003:0000`. 12 word = 24 bayt = `18h` baytlık yığın burada görülür.
- **Kod segment boyutunun sayılması.** LST dosyasında ofsetler komut boylarına göre ilerler: `PUSH DS` 1 bayt (0 → 1), `XOR AX,AX` 2 bayt (1 → 3), `PUSH AX` 1 bayt (3 → 4), `MOV AX,datasg` 3 bayt (4 → 7) ve böyle devam eder. Son komut `RETF` (`CB`) `0039h` ofsetinde olduğundan boyut `3Ah` = 3·16 + 10 = 58 bayttır.
- **EXE başlığı.** Kod 58 bayt olmasına karşın EXE dosyası ekranda 619 bayt görünüyor (ekrandan, 00:35:00; hoca 618 diye okudu). Programın nasıl yükleneceği ve belleğin nasıl yönetileceği bilgisini tutan 512 baytlık başlık her EXE dosyasının başına eklenir.
- **DEBUG ile adım adım izleme.**
  - `R` çıktısında AX, BX, CX, DX, SP, BP, SI, DI, DS, ES, SS, CS, IP ve sekiz bayrağın durumu (örn. `NV UP EI PL NZ NA PO NC`) görülür. Altında sıradaki komut ve makine kodu yazar.
  - Başlangıçta `SP=0018` görüldü (ekrandan, 00:40:00). `PUSH DS` sonrası SP `0016`, `PUSH AX` sonrası `0014` oldu; IP ise komut boyu kadar ilerledi (0 → 1 → 3 → 4).
  - `XOR AX,AX` sonrası AX = 0, bayraklarda `NZ` → `ZR` ve `PO` → `PE` oldu; `PUSH` bayrakları değiştirmedi.
  - `MOV DS,AX` sonrası DS `075A`'dan `076A`'ya geçti; `d ds:0` ile `0C 11 0C 00` (12, 17, 12 ve `tip`) görüldü (ekrandan, 00:45:00).
  - `MOV AL,[0000]` satırında DEBUG adresteki değeri de gösterir (`DS:0000=0C`). Hedef AL bayt olduğu için kaynak da bayt kabul edilir.
  - AL ≠ BL olduğu için `JZ` dallanmadı (IP 16h → 18h); AL = CL olduğu için `0034h`'e dallandı ve `tip` = 2 (ikizkenar) oldu.
  - Değerler değiştirilerek (12, 17, 17 → 2; üçü farklı → 3; üçü eşit → 1) bütün dallar test edildi. Hoca programların bu şekilde her olası durum için denenmesini istedi.
- **Dönüş mekanizması (soru üzerine).** Başta `PUSH DS` yapılıp sonunda `POP DS` yazılmaması sorun değildir. `RET` yığından bir word, `RETF` iki word çeker; `RETF` baştaki itilen 0 ofsetini ve eski DS değerini alarak programı çağıran yere döndürür. Ekranda dönüşten sonra `INT 20` komutuna gelindiği görülüyor (ekrandan, 00:50:00).
- **Visual Studio satır içi assembly.** `.c` dosyasındaki `__asm { }` bloğunda yalnız kod yazılabilir; `SEGMENT`, `ASSUME`, yığın ve data segment tanımları yazılamaz, değişkenler C tarafında tanımlanır. Tam EXE programı MASM, LINK ve DEBUG ile çalıştırılır.
- **Örnek 2: dizinin küçükten büyüğe sıralılığı.** Soru: "Byte tanımlı bir dizinin küçükten büyüğe sıralı olup olmadığını bulunuz." (ekrandan, 01:30:00)
  - Akış diyagramı: `knt ← 0`, `i ← 0`; `knt == 0 && i < n-1` olduğu sürece `dizi[i] > dizi[i+1]` ise `knt ← 1`, her turda `i ← i+1`. Döngü bitince `knt == 0` ise `S = 1` (sıralı), değilse `S = 0` (sırasız).
  - Karşılaştırma en çok n-1 kez yapılır, çünkü son elemanın karşılaştırılacağı bir sonraki eleman yoktur.
  - Yazmaç seçimi: kontrol için BX, n için CX, i için SI. S yalnız bir kez atandığı için yazmaca alınmadı.
  - Kod (ekrandan, 01:55:00 ve 02:15:00):

  ```asm
  myds   SEGMENT PARA 'veri'
  dizi   DB 1, 2, 3, 4, 5
  n      DW 5
  s      DB 0
  myds   ENDS
  myss   SEGMENT PARA STACK 'yigin'
         DW 20 DUP(?)
  myss   ENDS
  mycs   SEGMENT PARA 'kod'
         ASSUME CS:mycs, SS:myss, DS:myds
  MAIN   PROC FAR
         PUSH DS
         XOR AX, AX
         PUSH AX
         MOV AX, myds
         MOV DS, AX
         XOR SI, SI
         MOV BX, 0
         MOV CX, n
         DEC CX
  don:   CMP BX, 0
         JNE son_if
         CMP SI, CX
         JGE son_if
         MOV AL, dizi[SI]
         CMP AL, dizi[SI+1]
         JLE artir
         MOV BX, 1
  artir: INC SI
         JMP don
  son_if: CMP BX, 0
         JNE SON
         MOV s, 1
  SON:   RETF
  MAIN   ENDP
  mycs   ENDS
         END MAIN
  ```

  - `s` başlangıçta 0 verildiği için yalnız sıralı durumda 1 yapılır; `s DB ?` olsaydı sırasız dal için ayrıca `MOV s, 0` yazmak gerekirdi.
  - `1, 2, 3, 4, 5` için `s` = 1, dördüncü eleman 6 yapılınca (`1, 2, 3, 6, 5`) `s` = 0 bulundu (ekrandan, 02:15:00).
  - `n` word tanımlıdır, çünkü CX'e yüklenir. Byte olsaydı `XOR CX,CX` + `MOV CL,n` (veya `XOR CH,CH` + `MOV CL,n`) gerekirdi. `LENGTH`, `SIZE` ve `TYPE` sözde komutlarıyla da eleman sayısı bulunabilir.
  - Hoca burada işaretli karşılaştırma (`JGE`, `JLE`) kullandı; soru işaretsiz sayılar deseydi `JAE`/`JBE` gelirdi.
  - Bu programda kod segment `37h` = 55 bayttır (`RETF` `0036h` ofsetinde).
- **Örnek 3: öğrenci notları.** Soru (ekrandan, 02:25:00): "Alt Seviye Programlama dersinin yıl sonu notları hesaplanmaktadır. Eşik değerin altında notu olan öğrenciler başarısız, eşik değerin üstünde notu olan öğrencilerin not ortalaması hesaplanır ve ortalamanın altında kalan öğrenciler bütünlemeye girmeye hak kazanır. Ortalamanın üstündeki öğrenciler ise dersten başarılı sayılır. 280 kişinin aldığı dersten başarılı, başarısız ve bütünlemeye kalan öğrenci sayısını bulunuz." <!-- BELİRSİZ: sorunun sağ kenarı karede kesik; "olan ö[ğrenciler]", "altında [kalan]", "başarılı[dır]" kısımları tamamlandı -->
  - Birinci döngü: `not[i] >= esik` ise `topNot += not[i]`, değilse `kalan++`.
  - Sonra `esikustu = n - kalan`, `ort = topNot / esikustu`.
  - İkinci döngü: `ort <= not[i]` ise `basarili++`; değilse `not[i] >= esik` ise `but++`.
  - Kod (ekrandan, 02:40:00 ve 02:55:00):

  ```asm
  mystack SEGMENT PARA STACK 'y'
          DW 20 DUP(?)
  mystack ENDS
  myds    SEGMENT PARA 'v'
  n       DW 280
  kalan   DW 0
  but     DW 0
  basarili DW 0
  topNot  DW 0
  esik    DB 40
  notlar  DB 280 DUP(?)
  myds    ENDS
  mycs    SEGMENT PARA 'k'
          ASSUME CS:mycs, SS:mystack, DS:myds
  CAN     PROC FAR
          PUSH DS
          XOR AX, AX
          PUSH AX
          MOV AX, myds
          MOV DS, AX
          XOR SI, SI
          MOV CX, n
  L1:     MOV AL, notlar[SI]
          CMP AL, esik
          JAE esikustu
          INC kalan
          JMP d1
  esikustu: CBW            ; AL -> AX
          ADD topNot, AX
  d1:     INC SI
          LOOP L1
          MOV CX, n
          SUB CX, kalan
          XOR DX, DX
          MOV AX, topNot
          DIV CX           ; DX:AX / CX -> Bolum: AX, Kalan: DX
          XOR SI, SI
          MOV CX, n
  L2:     MOV AH, notlar[SI]
          CMP AL, AH
          JBE gecti
          CMP AH, esik
          JB kaldi
          INC but
          JMP kaldi
  gecti:  INC basarili
  kaldi:  INC SI
          LOOP L2
          RETF
  CAN     ENDP
  mycs    ENDS
          END CAN
  ```

  - Notlar 0–100 arasındadır, negatif olamaz; bu yüzden işaretsiz atlamalar (`JAE`, `JB`, `JBE`) kullanıldı.
  - `kalan`, `but` ve `basarili` word tanımlıdır, çünkü 255'i aşabilirler. `topNot` için 280 · 100 = 28000 < 65535 olduğundan word yeter.
  - `NOT` bir komut olduğu için dizi `notlar` adını aldı; `kalan` bir değişken olduğu için etiket `kaldi` oldu.
  - Bir öğrencinin önerdiği `MOV AX, topNot` / `ADD AX, notlar[SI]` / `MOV topNot, AX` çözümü boyut uyuşmazlığı verir (word ile byte). Doğru çözüm `CBW` ile AL'yi AX'e genişletip `ADD topNot, AX` yazmaktır.
  - `CBW` olmadan `ADD topNot, AL` yazılınca MASM "operand types must match" hatası verdi.
  - Ortalama en fazla 100 olduğundan bölüm AL'ye sığar, AH 0 kalır; ortalama AL'de kullanılır, notlar AH'ye alınır.
  - Bir öğrencinin önerisiyle `but` sayacını döngü boyunca kullanılmayan bir yazmaçta (BX ya da DI) tutup döngü sonunda belleğe yazmanın daha hızlı ama daha uzun kod olacağı konuşuldu.
  - Ders sonrası not: kodda `topNot` satırındaki açıklama `;100*80 = 28000` diye yazılmış; hocanın anlattığı hesap 280 · 100 = 28000'dir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
