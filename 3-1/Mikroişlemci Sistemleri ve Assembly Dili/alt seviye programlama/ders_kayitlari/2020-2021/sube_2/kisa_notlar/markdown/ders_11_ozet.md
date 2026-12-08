# Ders 11 Çalışma Özeti: Yığın Üzerinden Parametre Aktarma ve EXTRN/PUBLIC ile Değişken Paylaşımı

## Genel Konular

- Yordamlar arasında parametre aktarma yöntemleri
  - Önceki derste register (yazmaç) üzerinden aktarma görülmüştü: çağıran yordam değerleri register'lara yazar, çağrılan yordam aynı register'larda bulur; dönüş değeri de register'la gelir.
  - Bu derste iki yöntem daha işlendi: yığın (stack) üzerinden aktarma ve veri segmentindeki değişkenleri `PUBLIC`/`EXTRN` ile paylaşma (yüksek seviyeli dillerdeki global değişkene benzer).
  - Register sayısı sınırlıdır (10-12 civarı); daha çok veri gönderilecekse yığın elverişlidir. Programın tek bir yığını vardır, her yordamın ayrı yığını yoktur.
- Örnek 1: Yığından üçgen kenarı alan harici yordam (ekrandan, 00:15:00)
  - Soru: Ardışık 3 elemanı üçgen kenarı olan bir dizide n üçgenin kenarları tutulur. Kenarları yığından alıp alanın karesini AX üzerinden döndüren harici yordamla en büyük üçgenin alanının karesini bulan EXE tipi programı yazınız.
  - Alan için U'lu (Heron) formül kullanılır: $u = (a+b+c)/2$, $A^2 = u(u-a)(u-b)(u-c)$. Alanın karesi istendiği için karekök almaya gerek kalmaz.
  - Ana yordam her üçgen için `PUSH kenarlar[SI]`, `PUSH kenarlar[SI+2]`, `PUSH kenarlar[SI+4]` yapar, `CALL ALAN_BUL` ile harici yordamı çağırır, dönen AX'i `enbykalan` ile `CMP`/`JB` ile karşılaştırır, `SI`'yı 6 artırıp `LOOP` ile döner (ekrandan, 00:30:00).
  - Harici yordam kullandığı register'ları (BX, CX, DI, BP ve sonradan DX) yığına atar, `MOV BP, SP` ile yığın çerçevesini kurar, kenarlara `[BP+14]`, `[BP+16]`, `[BP+18]` ile erişir, `SHR AX, 1` ile $u$'yu bulur, `MUL` ile çarpar ve `RETF 6` ile döner (ekrandan, 01:30:00 makine kodu).
- Yığın çerçevesi ve BP (base pointer)
  - SP, `PUSH`/`POP` ile otomatik değişir; programcı doğrudan kontrol etmez.
  - `MOV BP, SP` sonrasında BP'ye göre göreceli adreslemeyle yığının içindeki herhangi bir veriye `POP` yapmadan erişilir. Yığın word düzenli olduğu için ofsetler 2'şer artar.
  - Far `CALL` yığına önce CS'yi, sonra dönüş ofsetini (IP) atar; dönüş adresi parametrelerin üstündedir.
- Yığının temizlenmesi
  - `RETF` (far dönüş) CS ve IP'yi yığından alır; near yordamda yalnız ofset alınır.
  - Parametreleri iki yoldan biri temizler: çağıran yordam dönüşten sonra gereksiz bir register'a `POP` yaparak ya da çağrılan yordam `RETF n` (n bayt) ile.
- Yığın boyutunun hesabı
  - Basit bir programda bile yığına çok veri gider: DS ve 0, üç kenar, CS ve IP, beş saklanan register. Kesme gelirse ek değerler de gider; yığın en çok ne kadar dolacağı hesaplanarak tanımlanmalıdır.
- Örnek 2: `EXTRN`/`PUBLIC` ile değişken paylaşma (ekrandan, 01:40:00)
  - Soru: Verilen bir dizinin küçükten büyüğe sıralı olup olmadığını bulan harici yordamı yazınız. Harici yordam `EXTRN` ve `PUBLIC` komutları ile erişmelidir.
  - Ana dosyada `PUBLIC n, dizi`, harici dosyada `EXTRN dizi:BYTE, n:WORD` yazılır (ekrandan, 02:00:00). Değişkenler için tip belirtmek zorunludur. Bağlayıcı (linker) adresleri birbirine eşler.
  - Yordam için ana dosyada `EXTRN SIRALIMI:FAR`, harici dosyada `PUBLIC SIRALIMI` yazılır.
  - Sonuç AL'de döner: sıralıysa 0, sırasızsa 1. Ana yordam `CMP AL, 0` ile bakar, sıfır değilse `s` değişkenine 1 yazar.

## Hocanın Özellikle Vurguladığı Kısımlar

- Harici yordamda kullanılan register'lar saklanmalı
  - Harici yordamı yazan kişi ana yordamın hangi register'ları kullandığını bilemez. Kullanacağı her register'ı başta yığına atmalı, dönmeden önce ters sırayla çekmelidir (son giren ilk çıkar).
  - Örnek: Ana yordam `MOV BX, 7` yapıp dönüşte `ADD BX, AX` yapacaksa, harici yordam BX'i saklamazsa 7 kaybolur.
  - CX saklanmazsa ana yordamdaki `LOOP` sayacı bozulur.
- Dönüş register'ı saklanmaz, ama dolaylı değişenler saklanır
  - Sonuç AX ile döneceği için AX saklanmaz; ancak `MUL` sonucu DX:AX'e yazdığı için DX de değişir ve saklanmalıdır.
  - Yeni bir register yığına eklenirse BP'ye göre bütün ofsetler değişir; bütün yığın hesapları yeniden yapılmalıdır.
- `RETF 6` kaç word çeker? (sınavlarda sorulduğu söylendi)
  - Far dönüş olduğu için 2 word (IP ve CS) ve 6 bayt için 3 word daha: toplam 5 word.
- Parametreler `RETF`'ten önce ana yordamda çekilemez
  - Önce `RETF` dönüş adresini almalıdır; çağıran yordam parametreleri ancak dönüşten sonra temizleyebilir.
- Yığından da değer döndürülebilir
  - Örneğin `RETF 4` ile yalnız iki parametre temizlenir, sonuç `[BP+18]`'e yazılır ve ana yordam onu `POP` ile alır. Ne kadar temizlenip ne kadar alınacağı iyi düzenlenmelidir.
  - Mümkünse sonuç AX üzerinden döndürülmelidir; başka register da kullanılabilir, ama ana yordam da ona göre yazılmalıdır.
- Bayraklar (flags)
  - `PUSHF`/`POPF` ile saklanabilir. Genelde register'ları harici yordam korur; bayrakların korunması ise çağıran yordama bırakılır: gerekiyorsa çağrıdan önce saklanıp dönüşte geri alınır.

## Kısa Tekrar Notları

- Parametre aktarma yolları: register, yığın, `PUBLIC`/`EXTRN` ile ortak değişken.
- Yığın word düzenlidir; `PUSH` SP'yi 2 azaltır, `POP` 2 artırır.
- Far `CALL`: yığına CS sonra IP atılır. `RETF`: IP ve CS alınır. `RETF n`: ayrıca n bayt atılır.
- `MOV BP, SP` sonrası parametrelere `[BP+k]` ile erişilir; k, yordamın başta sakladığı register sayısına bağlıdır.
- Örnekteki çerçeve (5 register saklanmış): `[BP+0]` DX, `+2` BP, `+4` DI, `+6` CX, `+8` BX, `+10` IP, `+12` CS, `+14` son kenar, `+16` orta kenar, `+18` ilk kenar.
- İkiye bölme `SHR AX, 1` ile yapılır; değerler pozitif olduğu için mantıksal kaydırma yeterlidir.
- `MUL` sonucu DX:AX'e yazar; DX saklanmalıdır.
- Word dizide bir sonraki üçgene geçmek için `SI` 6 artırılır (3 eleman × 2 bayt).
- Değişken paylaşırken `EXTRN` satırında tip (`BYTE`/`WORD`) yazılır; yordam paylaşırken `FAR`/`NEAR` yazılır.
- Far yordamda `RET` yazılsa da çevirici onu `RETF` olarak üretir (hata ayıklayıcıda görüldü).
- Sıralılık kontrolünde dizi işaretli olabileceği için `JG` (işaretli), indis karşılaştırmasında `JAE` (işaretsiz) kullanıldı.

## Detaylı Açıklamalar

**Yığın üzerinden aktarma, ana yordam.** Veri segmentinde `kenarlar DW 6, 8, 5, 9, 4, 8, 2, 2, 3`, `n DW 3` ve `enbykalan DW 0` tanımlıdır; yığın `DW 20 DUP(?)` ile 40 bayttır (ekrandan, 00:30:00). Kenarlar word tanımlandı, böylece doğrudan yığına atılabilir; byte olsaydı `CBW` ile word'e çevirmek gerekirdi. Ana yordamın gövdesi şöyledir (ekrandan, 00:30:00; son hali 01:30:00 makine kodundan doğrulandı):

```asm
        MOV CX, n
        XOR SI, SI
L1:     PUSH kenarlar[SI]
        PUSH kenarlar[SI+2]
        PUSH kenarlar[SI+4]
        CALL ALAN_BUL
        CMP AX, enbykalan
        JB kucuk
        MOV enbykalan, AX
kucuk:  ADD SI, 6
        LOOP L1
```

`enbykalan` başta 0'dır, çünkü hiçbir alanın karesi sıfırdan küçük olamaz. `JB` kullanıldığında eşit alanlardan dizide sonra geleni bulunur; eşitlik de atlanırsa (`JBE`) ilk geleni bulunur.

**Harici yordam.** Ayrı dosyada tek kod segmenti vardır (`mycode SEGMENT PARA 'kod'`); yordam başka segmentte olduğu için (intersegment) `FAR` tanımlanır. Ana dosyada `EXTRN ALAN_BUL:FAR`, harici dosyada `PUBLIC ALAN_BUL` yazılır; `EXTRN` satırında tip `FAR`'dır. İlk derlemede bu satırlar eksik olduğu için "not defined" hatası, ardından tip eksikliğinden sözdizimi hatası alındı. <!-- BELİRSİZ: Bir öğrencinin "EXTRN'de E olacak mı" sorusuna hoca "olmayacak" dedi; sorulan şeyin ne olduğu altyazıdan net değil (01:26:35). --> Son hali şöyledir (ekrandan, 00:40:00; DX eklenmiş son hali 01:30:00 karesindeki makine kodundan çözüldü):

```asm
ALAN_BUL PROC FAR
        PUSH BX
        PUSH CX
        PUSH DI
        PUSH BP
        PUSH DX
        MOV BP, SP
        XOR AX, AX
        ADD AX, [BP+14]
        ADD AX, [BP+16]
        ADD AX, [BP+18]
        SHR AX, 1          ; AX = u
        MOV BX, AX
        SUB BX, [BP+14]    ; BX = u - k3
        MOV CX, AX
        SUB CX, [BP+16]    ; CX = u - k2
        MOV DI, AX
        SUB DI, [BP+18]    ; DI = u - k1
        MUL BX
        MUL CX
        MUL DI             ; AX = alanın karesi
        POP DX
        POP BP
        POP DI
        POP CX
        POP BX
        RETF 6
ALAN_BUL ENDP
```

Taşma olmadığı varsayıldı; taşma durumu öğrenciye düşünmesi için bırakıldı. Hata ayıklayıcıda ilk üçgen (6, 8, 5) için toplam 13h, $u = 9$, farklar 4, 1, 3 ve sonuç $9 \cdot 4 \cdot 1 \cdot 3 = 108 = 6Ch$ görüldü. İkinci üçgen (9, 4, 8) $u = 10$ ile $120 = 78h$ verdi ve `enbykalan` 78h oldu. Üçüncü üçgen (2, 2, 3) 0 verdi. Program sonunda `enbykalan` = 78h (ekrandan, 01:35:00).

- Ders sonrası not: Hoca üçüncü üçgende 0 çıkmasını "alan sıfırla bir arasında" diye ya da bölmeden kaynaklanabileceğini söyleyerek açıkladı. Doğrusu bölmedir: $(2+2+3)/2 = 3{,}5$ değeri `SHR` ile 3'e kesilir, $u - c = 0$ olur. Gerçek alanın karesi $3{,}9375$'tir. Kenar toplamı tek olan üçgenlerde bu program kesilmiş (yaklaşık) değer üretir; ilk üçgenin gerçek değeri de 108 değil $224{,}44$'tür.

**Yığın hesabı.** Yığın başta SP = 28h'dir (20 word). DS ve 0 ile 24h, üç kenarla 1Eh, far `CALL` ile 1Ah, beş register ile 10h olur. Geriye 16 bayt, yani 8 word yer kalır (ekrandan, 01:30:00; hesap python ile doğrulandı). Kesme gibi durumlarda yığına daha çok veri gideceği için 20 word sınırda kalabilir.

**EXTRN/PUBLIC ile değişken paylaşma.** Büyük bir diziyi (örneğin 1000 eleman) register'la göndermek mümkün değildir; yığınla göndermek zahmetlidir. Yordamlar için kullanılan `PUBLIC`/`EXTRN`, veri segmentindeki değişkenler için de kullanılabilir. Ana dosyada `n DW 7`, `s DB 0`, `dizi DB 12, 14, 16, 18, 20, 22, 24` tanımlıdır (ekrandan, 01:45:00). Yığına hiçbir şey atılmadan `CALL SIRALIMI` yapılır. Akış çiziminde (ekrandan, 01:40:00) giriş `n, dizi[i]`, işlem `SIRALIMI(dizi, n)`, çıkış `s`'dir. C düşüncesiyle döngü `for` değil `while` olmalıdır: sırasız bir çift bulunur bulunmaz çıkılır; sıralıysa sondan bir önceki elemana ($n-1$) kadar gidilir. Harici yordamın derste yazılan son hali (ekrandan, 02:00:00):

```asm
        PUBLIC SIRALIMI
        EXTRN dizi:BYTE, n:WORD
mycode  SEGMENT PARA 'test'
        ASSUME CS:mycode
SIRALIMI PROC FAR
        PUSH SI
        PUSH CX
        PUSH AX
        XOR AX, AX
        XOR SI, SI
        MOV CX, n
        DEC CX
don:    CMP SI, CX
        JAE sirali
        MOV AH, dizi[SI]
        CMP AH, dizi[SI+1]
        JG sirasiz
        INC SI
        JMP don
sirasiz: POP AX
        MOV AL, 1
sirali: POP CX
        POP SI
        RET
SIRALIMI ENDP
mycode  ENDS
        END
```

İki bellek işleneni aynı komutta olamayacağı için eleman önce AH'ye alınır. Bir öğrenci, `POP CX`/`POP SI` satırlarının ilk taslakta `JMP don`'dan sonra kaldığını ve hiç çalışmayacağını fark etti; satırlar etiketin altına taşındı. AX'in saklanması (AH korunup AL'ye sonuç yazılması) sorusu öğrencilere düşünmeleri için bırakıldı. Hata ayıklayıcıda çalışan sürümde `PUSH AX` yoktu; sıralı dizide `s` = 0 kaldı (ekrandan, 02:05:00), dizi 12, 17, 16, 18, ... yapılınca `s` = 1 oldu.

- Ders sonrası not: Ekrandaki son halde `PUSH AX` vardır ama `sirali` yolunda `POP AX` yoktur; bu yolda `POP CX` aslında saklanan AX'i alır ve yığın kayar. Hoca bu sorunun çözümünü bilerek vermedi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
