# Ders 9 Çalışma Özeti: EXE Tipi Program Örnekleri ve COM Tipi Program Yapısı

## Genel Konular

- EXE tipi örnek 1: word dizide çiftlerin ve teklerin ortalaması
  - Soru (ekrandan, 00:25:00): "Word tanımlı bir dizideki çiftlerin ve teklerin ortalamasını bulan EXE tipi ASM programını yazınız."
  - Akış diyagramı: `cift_top`, `cift_say`, `tek_top`, `tek_say` sıfırlanır; `i = 0 .. n-1` döngüsünde `dizi[i] % 2 == 0` ise çift toplamına eklenir ve çift sayacı artar, değilse aynısı tekler için yapılır; sonunda `tek_ort = tek_top / tek_say`, `cift_ort = cift_top / cift_say`.
  - Veri kesimi (ekrandan, 00:45:00): `dizi DW 7FFFh, 7AB2h, 70ABh, 7111h, 71FAh, 7232h, 7AF8h, 78C5h, 753Dh, 70E0h`, `n DW 10`, `tek_top DD 0`, `tek_say DW 0`, `cift_top DD 0`, `cift_say DW 0`, `tek_ort DW ?`, `cift_ort DW ?`.
  - Word'ler toplandıkça sonuç word'e sığmaz. Bu yüzden toplamlar double word (`DD`) tanımlanır. Sorunun asıl ölçtüğü nokta budur.
  - `n` word tanımlanır, çünkü `MOV CX, n` yapılacaktır. Byte tanımlı bir değişken word yazmaca doğrudan konamaz.
- Tek/çift ayrımı: `TEST AX, 0001h`
  - Sayının ikilik gösteriminde en düşük biti 1 ise sayı tektir. `TEST` mantıksal AND yapar, sonucu yazmaz, yalnız bayrakları etkiler. Sonuç 0 ise (`JZ`) sayı çifttir.
  - Kaydırma (`SHR`) ile de yapılabilir, ama sayı bozulur; geri almak için ek işlem gerekir. `TEST` daha temizdir.
- Double word değişkene word eklemek
  - `ADD WORD PTR [tek_top], AX` düşük anlamlı word'e ekler, `ADC WORD PTR [tek_top+2], 0` oluşan eldeyi yüksek anlamlı word'e taşır (ekrandan, 00:50:00).
  - `WORD PTR` ile tür dönüştürme (cast) yapılır, çünkü `tek_top` DD tanımlıdır ve AX word'dür. Cast her zaman bellek (değişken) tarafındaki operanda yazılır.
  - Köşeli parantez "adresindeki değer" demektir; içine değişken adı ya da yalnız BX, SI, DI yazılabilir.
- Bölme: `DIV` ile ortalama
  - `DIV op`, DX:AX'teki 32 bitlik sayıyı operanda böler, bölüm AX'te oluşur. Bu yüzden `MOV DX, WORD PTR [cift_top+2]`, `MOV AX, WORD PTR [cift_top]`, `DIV cift_say`, `MOV cift_ort, AX` yazılır. Aynısı tekler için yapılır.
- EXE tipi örnek 2: iki sıralı diziyi tek sıralı dizide birleştirme
  - Soru (ekrandan, 01:25:00): "Verilen 2 tane küçükten büyüğe sıralı dizileri tek bir küçükten büyüğe sıralı diziye aktaran EXE tipi program."
  - Her diziye bir gösterge (i, j) verilir. Küçük olan eleman `d3[n3]`'e yazılır, onun göstergesi ilerler, `n3` artar. Eşitlikte `d2` tarafı alınır. Döngü `i < n1 && j < n2` iken sürer; biri bitince kalan elemanlar for (LOOP) ile aktarılır.
  - Veriler (ekrandan, 01:45:00): `n1 DW 7`, `n2 DW 6`, `d1 DB 7, 12, 64, 98, 104, 105, 125`, `d2 DB -70, -10, 9, 17, 68, 90`, `d3 DB 13 DUP(?)`. İndisler: d1 için BX, d2 için SI, d3 için DI.
  - Sayı (indis, eleman sayısı) karşılaştırmalarında işaretsiz `JAE`, negatif olabilen eleman karşılaştırmalarında işaretli `JL` kullanılır.
  - İki bellek operandı aynı komutta kullanılamaz. Elemanlar önce AL ve AH'ye alınır, `CMP AL, AH` yapılır.
- COM tipi program yapısı
  - COM, "compact" (sıkışık) programdır. EXE'nin başına eklenen 512 byte'lık başlık yoktur. Küçük programlar ve küçük bellekli sistemler için uygundur.
  - Tek bir 64K kesim vardır; CS, DS ve SS aynı kesimi gösterir (ekrandan, 02:15:00).
  - Kesimin 0000h-0100h arası PSP (Program Segment Prefix) alanıdır: programın parametreleri ve sonlanınca dönülecek adres gibi bilgiler burada tutulur. Kod ve veri 0100h'den başlar ve yukarı doğru büyür (IP). SP 0FFFEh'den aşağı doğru iner; kesimin en üst word'üne (0FFFEh-0FFFFh) otomatik olarak 0000h konur.
  - Ana yordam `NEAR` tanımlanır ve `RET` ile biter. Geri dönüş adresi yığına programcı tarafından konmaz; EXE'deki beş satırlık hazırlık yoktur.
  - Ayrı yığın tanımı yapılmaz. Kod ve veriden kalan bütün alan yığındır. Kod/veri ile yığın birbirine yetişirse COM yerine EXE yazılmalıdır.
- COM tipi Sintaks 1 (ekrandan, 02:20:00)
  - `codesg SEGMENT PARA 'kod'`, `ORG 100h`, `ASSUME CS:codesg, DS:codesg, SS:codesg`, `Bilgi: JMP Basla`, ardından veriler, `BASLA PROC NEAR ... RET`, `BASLA ENDP`, `codesg ENDS`, `END Bilgi`.
  - `ORG 100h` kodun 100h ofsetinden başlamasını sağlar, PSP alanına girilmez. Veri kodun üstüne yazıldığı için program başında `JMP` ile yordama atlanır. `END` satırı yordamı değil, `JMP`'nin bulunduğu etiketi gösterir.
- COM tipi örnek: -20'nin altında sıcaklık var mı?
  - Soru (ekrandan, 02:40:00): "1 yıl süresince günlük en düşük hava sıcaklığı bilgileri bulunan bir dizide -20'nin altında sıcaklık değeri olup olmadığını bulan COM tipi ASM programını yazınız."
  - Akış: `n = 365`, `i = 0`, `esik = -20`; `i < n && dizi[i] > esik` iken `i++`. Çıkışta `i == n` ise `sonuc = 0`, değilse `sonuc = 1`.
  - Bulunduğu anda çıkılması gerekir; bütün diziyi for ile dolaşmak yanlış tasarımdır.
  - Kod (ekrandan, 02:55:00): `XOR SI, SI`, `MOV CX, n`, `MOV AL, esik`, `don: CMP SI, CX`, `JAE SON`, `CMP AL, dizi[SI]`, `JG L2`, `INC SI`, `JMP don`, `L2: MOV sonuc, 1`, `SON: RET`. `sonuc DB 0` ile başlatıldığı için `sonuc = 0` dalına gerek kalmaz.
- COM programını derleme ve izleme
  - `masm` ile derlenir, OBJ dosyası `link` edilir. Link aşamasında "No stack segment" uyarısı çıkar; COM için kabul edilebilir tek uyarıdır.
  - Oluşan EXE çalıştırılmaz, `exe2com` ile COM'a çevrilir. Örnekte COM dosyası 40 byte'tır, aynı programın EXE'si 808 byte'tır.
  - Aynı adlı EXE ve COM varsa DOS önce COM'u çalıştırır.
  - DEBUG'da IP 0100h'den, SP 0FFFEh'den başlar. `u` ile 0100h'de `JMP 010C` görülür; aradaki veri byte'ları anlamsız komutlar gibi görünür, kodu görmek için `u 010C` yazılır. `d ds:102` ile veri görülür (ekrandan, 02:50:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Toplamın boyutu
  - Word'ler toplanınca sonuç double word olur; toplam değişkeni DD tanımlanmalı ve `ADD` + `ADC` ile toplanmalıdır.
- Cast operand tarafı
  - `WORD PTR`, `BYTE PTR` her zaman değişken (bellek) operandının önüne yazılır, yazmacın önüne yazılmaz.
- İşaretli ve işaretsiz atlama
  - Negatif olabilecek değerlerde (sıcaklık, işaretli dizi elemanları) `JG/JL`, indis ve eleman sayısında `JA/JB/JAE` kullanılır. Sıcaklık örneğinde `JA` kullanmak hatadır.
- Erken çıkış
  - "Var mı?" türü sorularda bulunur bulunmaz döngüden çıkılmalıdır; 365 elemanı her durumda dolaşan for çözümü yanlış kabul edilir.
- İki bellek operandı olmaz
  - `CMP d1[BX], d2[SI]` gibi iki bellek alanını aynı komutta kullanmak hatadır; biri yazmaca alınmalıdır.
- Akış diyagramı
  - Her programa akış diyagramıyla başlanmalı; başı, sonu ve kolları birbirine bağlı, düzgün çizilmelidir.
- EXE iskeleti ezbere bilinmeli
  - Yığın, veri ve kod kesimi tanımları ile EXE'nin beş hazırlık satırı her programda aynıdır; hızlı yazılabilmelidir.
- COM'da `ORG 100h` ve `ASSUME` zorunludur
  - Üç segment yazmacı da aynı kesime bağlanır; `ORG 100h` olmadan PSP alanına girilir.

## Kısa Tekrar Notları

- Tek/çift: `TEST AX, 0001h` + `JZ` (sıfırsa çift).
- DD toplam: `ADD WORD PTR [x], AX` + `ADC WORD PTR [x+2], 0`.
- `DIV op`: DX:AX / op, bölüm AX'te.
- `[değişken]` = değişkenin adresindeki değer; köşeli parantez içine yazmac olarak yalnız BX, SI, DI.
- Word dizide indis 2'şer, byte dizide 1'er artar.
- Merge: iki gösterge, küçük olan alınır, biri bitince kalan elemanlar LOOP ile aktarılır.
- COM: tek kesim, CS = DS = SS, `ORG 100h`, PSP 0000h-00FFh, SP 0FFFEh'den aşağı, IP 0100h'den yukarı.
- COM ana yordamı `PROC NEAR` + `RET`; EXE'deki beş hazırlık satırı yok.
- Sintaks 1: `Bilgi: JMP Basla`, veriler, yordam, `END Bilgi`.
- Derleme: `masm` → `link` (No stack segment uyarısı normal) → `exe2com` → `debug`.
- Aynı adlı COM ve EXE varsa COM önce çalışır.
- `JAE` ile `JNB` aynı komuttur; DEBUG `JNB` gösterir.

## Detaylı Açıklamalar

Dersin ilk yarısı EXE tipi programlarla pratik yapmaya ayrıldı. İlk örnekte word tanımlı on elemanlı bir dizinin tek ve çift elemanlarının ayrı ayrı ortalaması bulunur. Dizi elemanları 7FFFh, 7AB2h gibi büyük değerler seçilmiştir, böylece iki word toplandığında bile sonuç 16 bite sığmaz. Bu yüzden `tek_top` ve `cift_top` `DD` (double word) tanımlanır, sayaçlar ve ortalamalar `DW` kalır. Döngü sayısı `MOV CX, n` ile CX'e, dizinin adresi `LEA SI, dizi` ile SI'ya alınır. Her adımda `MOV AX, [SI]` ile eleman AX'e alınır ve `TEST AX, 0001h` ile en düşük bit sınanır. Sonuç sıfırsa `JZ c_label` ile çift koluna gidilir. Tek kolda `INC tek_say`, `ADD WORD PTR [tek_top], AX` ve `ADC WORD PTR [tek_top+2], 0` çalışır, ardından `JMP artir` yapılır. Çift kolda aynı işlemler `cift_top` ve `cift_say` için yapılır. `artir` etiketinde `ADD SI, 2` ile bir sonraki word'e geçilir ve `LOOP don` ile döngü tamamlanır. Döngüden sonra `MOV DX, WORD PTR [cift_top+2]`, `MOV AX, WORD PTR [cift_top]`, `DIV cift_say`, `MOV cift_ort, AX` satırları ile çift ortalaması, aynı dört satırın `tek` sürümü ile tek ortalaması bulunur ve program `RETF` ile biter (ekrandan, 00:50:00).

Hoca, double word değişkenin byte'larına nasıl erişildiğini de gösterdi. Bellekte sırasıyla 12h, 34h, 56h, 78h byte'ları bulunan dört byte'lık bir değişken düşünülürse `MOV AL, BYTE PTR [x]` 12h'yi, `MOV AL, BYTE PTR [x+1]` 34h'yi, `MOV AX, WORD PTR [x+1]` 5634h'yi (AL = 34h, AH = 56h), `MOV AL, BYTE PTR [x+3]` 78h'yi verir (ekrandan, 00:55:00). Adres, değişkenin ilk byte'ını gösterir; `+k` k byte ilerisi demektir. `[x+2]` bu yüzden yüksek anlamlı word'dür.

İkinci örnek iki sıralı diziyi birleştirir. `d1` için BX, `d2` için SI, `d3` için DI kullanılır ve üçü de `XOR` ile sıfırlanır. `don` etiketinde `CMP BX, n1` / `JAE atla` ve `CMP SI, n2` / `JAE atla` ile iki koşullu while kurulur. Ardından `MOV AL, d1[BX]`, `MOV AH, d2[SI]`, `CMP AL, AH`, `JL jd1` gelir. `d1` elemanı küçük değilse `MOV d3[DI], AH`, `INC SI`, `JMP ortak`; küçükse `jd1: MOV d3[DI], AL`, `INC BX`. `ortak` etiketinde `INC DI` ve `JMP don` vardır. `atla` etiketinde `CMP SI, n2` / `JE Ld1` ile hangi dizinin bittiği anlaşılır. d2'de eleman kaldıysa `MOV CX, n2`, `SUB CX, SI` ile kalan sayı CX'e konur ve `L1` döngüsünde `d2[SI]` AL üzerinden `d3[DI]`'ye aktarılır; ardından `JMP Son`. d1'de kaldıysa `Ld1`'de `MOV CX, n1`, `SUB CX, BX` ve `L2` döngüsü aynı işi d1 için yapar. Program `Son: RETF` ile biter (ekrandan, 01:50:00). Bu verilerle sonuç dizisi -70, -10, 7, 9, 12, 17, 64, 68, 90, 98, 104, 105, 125 olur (python ile doğrulandı).

Dersin son bölümünde COM tipi program anlatıldı. EXE'de üç ayrı segment varken COM'da tek bir 64K kesim vardır ve CS, DS, SS aynı yeri gösterir. Kesimin ilk 100h (256) byte'ı PSP'dir; kod ve veri 0100h'den başlar. Yığın kesimin sonundan, 0FFFEh'den aşağı doğru büyür; en üstteki word'e geri dönüş ofseti olarak otomatik 0000h konur. Bu yüzden ana yordam `NEAR`'dır ve EXE'deki `PUSH DS`, `XOR AX, AX`, `PUSH AX`, `MOV AX, ...`, `MOV DS, AX` satırları yazılmaz. Sintaks 1'de veriler kodun önüne konur ve programın ilk komutu `JMP` ile yordama atlar.

Sıcaklık örneğinde dizi byte tanımlıdır, çünkü ölçülmüş en düşük ve en yüksek sıcaklıklar (-90 ile 57) byte aralığına sığar. `n DW 365` CX'e, eşik AL'ye alınır. `CMP SI, CX` / `JAE SON` dizinin bittiğini, `CMP AL, dizi[SI]` / `JG L2` ise eşiğin elemandan büyük olduğunu, yani -20'nin altında bir sıcaklık bulunduğunu sınar. İndis ve eleman sayısı negatif olamayacağından ilkinde işaretsiz `JAE`, sıcaklık negatif olabildiğinden ikincisinde işaretli `JG` kullanılır. Hoca karşılaştırmada akümülatörün (AL) ilk operand olmasını tercih etti. <!-- BELİRSİZ: 02:34-02:36 arasında `CMP dizi[SI], AL` ile `CMP AL, dizi[SI]` biçimlerinin komut kümesinde nasıl karşılaştırıldığı altyazıda net değil; hoca ikisinin de işe yaradığını, AL'nin ilk operand olmasının daha elverişli olduğunu söylüyor. -->

Program `masm` ile derlenip `link` edildiğinde "No stack segment" uyarısı verir; bu COM için normaldir. `exe2com` ile 40 byte'lık COM dosyası elde edilir. DEBUG'da `JMP 010C`'den sonraki veri byte'ları komut gibi çözümlenir; kodu görmek için `u 010C`, veriyi görmek için `d ds:102` kullanılır. Örnek dizide -25 bulunduğunda `sonuc` 1, dizide -20'nin altında değer olmadığında 0 kalır (ekrandan, 02:55:00). Dizi `DUP(?)` ile tanımlanırsa rastgele değer atanmaz, bellekte ne varsa o kalır; DOSBox'ta genelde sıfır görülür. Bu yüzden deneme yaparken elemanlar elle yazılmalıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
