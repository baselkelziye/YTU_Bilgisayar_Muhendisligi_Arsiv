# Ders 11 Genişletilmiş Notu: Yığın Üzerinden Parametre Aktarma ve EXTRN/PUBLIC ile Değişken Paylaşımı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Parametre aktarma yöntemlerine genel bakış
- 2. Yığın üzerinden aktarma: problem ve fikir
- 3. Ana yordamın yazılması
- 4. Harici yordam ve yığın çerçevesi
- 5. Yığının temizlenmesi: RETF ve RETF n
- 6. Ders içi sorular: register saklama ve yığından dönüş
- 7. Derleme, bağlama ve hata ayıklayıcıda izleme
- 8. EXTRN/PUBLIC ile değişken paylaşma: sıralılık kontrolü
- 9. Bayrakların korunması
- Örnek Sorular

## 1. Parametre aktarma yöntemlerine genel bakış

Önceki derste makro örneğiyle bitirilmiş ve yordamlar arasında parametre aktarmanın ilk yolu görülmüştü: **register (yazmaç) üzerinden aktarma**. İki yordam düşünülür: biri ana yordam, biri yardımcı yordam. Ana yordam register'lara yazdığı değerleri gittiği yordamda aynı register'larda bulur; yardımcı yordam da dönüşte ayarladığı register'ları ana yordama bırakır.

Bu derste iki yöntem daha işlendi:

- **Yığın (stack) üzerinden aktarma.** Toplamda 10-12 civarı register vardır; bundan daha fazla veri göndermek gerekebilir. Bu durumda değerler yığına konur ve karşı tarafta yığından okunur. Bunun mümkün olmasının sebebi, programın tek bir yığını olmasıdır: her yordamın ayrı bir yığını yoktur, bütün yordamlar aynı yığını kullanır.
- **Ortak değişken üzerinden aktarma.** Yüksek seviyeli dillerde global değişken tanımlamaya benzer biçimde, veri segmentindeki değişkenlerin başka yordamlarca kullanılmasına izin verilir (`PUBLIC`/`EXTRN`).

Hoca konuyu örnek üzerinden anlatmayı tercih etti; her iki yöntem için birer program yazılıp hata ayıklayıcıda adım adım çalıştırıldı.

## 2. Yığın üzerinden aktarma: problem ve fikir

### 2.1 Soru

Ekrandaki soru şöyledir (ekrandan, 00:15:00):

> Ardışık 3 elemanı üçgen kenarı olan bir dizide n tane üçgenin kenarları tutulmaktadır. Üçgen kenarlarını stack üzerinden alan ve bu üçgenin alanının karesini AX register'ı üzerinden döndüren bir harici yordam yardımıyla en büyük üçgenin alanının karesini bulan EXE tipi ASM programını yazınız.

Dizide üçerli gruplar bir üçgeni belirtir: örneğin 8, 15, 17 birinci üçgen, sonraki üç eleman ikinci üçgen, sonraki üç eleman üçüncü üçgen. Verilen üç kenarın mutlaka bir üçgen oluşturduğu varsayılır (1, 2, 3 gibi üçgen olmayan durumlar düşünülmez).

Register üzerinden gönderilseydi üç register gerekirdi ve üç register her zaman boş bulunmayabilir. Bu yüzden kenarlar yığına atılır: önce 8, sonra 15, sonra 17. Karşı tarafta da önce 8'in, sonra 15'in, sonra 17'nin alınması beklenir; atma sırası karşı taraftaki okuma sırasını belirler.

### 2.2 SP ve BP

Yığında o an nerede olunduğunu **SP (stack pointer)** gösterir. SP'nin değeri yığına bir şey atıldığında ya da yığından bir şey çekildiğinde işlemci tarafından otomatik değiştirilir; programcı onu doğrudan kontrol etmez. Şimdiye kadar kullanılmayan **BP (base pointer)** ise yığından okuma ve yığına yazma için kullanılır. `MOV BP, SP` ile BP, SP'ye eşitlendikten sonra BP üzerinden yığının içine istenildiği gibi erişilebilir.

Yığın word düzenindedir. Basit çizimde (ekrandan, 00:15:00) SP en son atılan 17'yi gösterir; BP = SP yapıldıktan sonra `[BP]` 17'yi, `[BP+2]` 15'i, `[BP+4]` 8'i gösterir. Yani gönderilen veriye göreceli (relative) olarak erişilebilir. Bu, yöntemin güzel yönlerinden biridir.

### 2.3 Üçgenin alanının karesi: U'lu alan formülü

Hoca sınıfa "üç kenarı bilinen üçgenin alanı nasıl bulunur?" diye sordu ve U'lu alan formülünü (Heron formülü) hatırlattı (ekrandan, 00:35:00):

$$u = \frac{a+b+c}{2}, \qquad A(ABC) = \sqrt{u\,(u-a)\,(u-b)\,(u-c)}$$

Soruda alanın kendisi değil karesi istenmiştir. Sebebi karekökle uğraşmamaktır: alanın karesi doğrudan $u(u-a)(u-b)(u-c)$'dir. Yordam üç kenarı toplayıp ikiye böler, $u$'yu bulur; sonra $u$'dan her kenarı çıkarıp dört değeri çarpar.

> **Hocanın vurgusu:** Sınavda böyle bir soru gelirse geometrisi öğrenciden beklenir; formül ayrıca verilmez.

## 3. Ana yordamın yazılması

### 3.1 Segmentler ve veriler

Program EXE tipindedir; önce ana yordam yazılır, sonra alanın karesini bulan yardımcı yordam. Dosya `171220a.asm` adıyla kaydedildi. Ekrandaki ilk dosyanın segment ve veri tanımları (ekrandan, 00:30:00):

```asm
myss    SEGMENT PARA STACK 's'
        DW 20 DUP(?)
myss    ENDS

myds    SEGMENT PARA 'd'
kenarlar DW 6, 8, 5, 9, 4, 8, 2, 2, 3
n       DW 3
enbykalan DW 0
myds    ENDS
```

Yığın üzerinden veri gönderilecekse sıkıntı yığın boyutunda başlar: burada yığına üç veri konuyor gibi görünse de başka değerler de gider ve daha fazla veri koymak gereken durumlar olabilir. Yığının en çok ne kadar dolacağını bilmek gerekir; bunun hesabı derste harici yordam yazılırken yapıldı (Bölüm 4.4).

Kenarlar word tanımlandı ki doğrudan yığına atılabilsin. Byte tanımlı olsaydı her eleman AL'ye alınıp `CBW` (convert byte to word) ile word'e çevrildikten sonra yığına konulabilirdi. Dizide tam üç üçgen olduğu için `n DW 3` yazıldı. `enbykalan`'ın başlangıç değeri yapılacak işleme göre seçilir; burada 0'dır.

### 3.2 Ana yordamın gövdesi

Standart başlangıç (`PUSH DS`, `XOR AX, AX`, `PUSH AX`, `MOV AX, myds`, `MOV DS, AX`) artık bilinen bir kalıp olarak geçildi. Gövde şöyledir (ekrandan, 00:30:00):

```asm
mycs    SEGMENT PARA 'k'
        ASSUME CS:mycs, DS:myds, SS:myss
ANA     PROC FAR
        PUSH DS
        XOR AX, AX
        PUSH AX
        MOV AX, myds
        MOV DS, AX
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
        RETF
ANA     ENDP
mycs    ENDS
        END ANA
```

İşlem üç kez yapılacağı için `CX` = `n` = 3'tür. Birinci üçgen için dizinin 0., 1., 2. elemanı, ikinci üçgen için 3., 4., 5. elemanı gönderilir; bu yüzden bir indis register'ı (SI) kullanılır ve başta sıfırlanır.

**Soru:** Bir sonraki eleman neden `SI+1` değil de `SI+2`? **Cevap:** Dizi word tanımlıdır; her eleman 2 bayt olduğu için bir sonraki elemana `+2` ile erişilir.

Yordam alanın karesini AX'te döndürür. Soruda en büyük alan istendiği için her dönüşte AX, `enbykalan` ile karşılaştırılır. Hoca bunu sayılarla anlattı: üç üçgen gönderilip sırasıyla 12, 17 ve 4 dönerse 17 bulunmalıdır. Hiçbir üçgenin alanı sıfırdan küçük olamayacağı için `enbykalan` başta 0'dır; ilk gelen değer 0'dan büyükse en büyük alan o olur. `JB` (below, küçükse) ile küçük değerlerde atama atlanır.

Eşitlik durumu da düşünülebilir: `JB` ile eşit değerde de atama yapıldığı için, alanları eşit üçgenlerden dizide sonra geleni bulunur; eşitlikte de atlanırsa ilk geleni bulunur.

**Soru (hocadan):** SI kaç arttırılmalı? **Cevap:** 6. Bir üçgen `SI`, `SI+2`, `SI+4` adreslerindedir; sonraki üçgen `SI+6`'dan başlar.

## 4. Harici yordam ve yığın çerçevesi

### 4.1 Harici yordamın iskeleti

Harici yordam ayrı bir dosyaya (`171220b.asm`) yazıldı. Önceki dersten hatırlandığı gibi tek kod segmenti olan dosyada veri ve yığın segmenti tanımlamak gerekmez. Kod segmentinin adı ve sınıfı değiştirildi: `mycode SEGMENT PARA 'kod'`. Yordamın kod segmenti `mycode`, ana yordamınki `mycs` olduğu için yordam **segmentler arası (intersegment)** bir yordamdır ve tipi `FAR` olmalıdır. Dosyanın sonundaki `END`'den sonra bir etiket yazılmaz.

### 4.2 Kullanılan register'ları saklama

Harici yordamı yazan kişi, ana yordamda hangi register'ların kullanıldığını ve hangilerine dokunmaması gerektiğini bilemez.

> **Hocanın vurgusu:** Harici yordamda kullanılacak register'lar, kullanılmaya başlanmadan önce yığına atılmalı ve yordam bitmeden hemen önce yığından geri çekilmelidir. Bu hiçbir zaman unutulmamalıdır.

Normalde önce kod yazılıp sonra hangi register'ların kullanıldığına bakılır; hoca yığın hesabını göstermek için önce kullanılacak register'ları yazdı: BX, CX, DI ve BP.

### 4.3 Yığının görünümü

Hoca yığını çizdi (ekrandan, 00:35:00 ve 00:45:00). Alttan (yüksek adresten) yukarı doğru yığında şunlar vardır:

- Ana yordamın başında atılan DS ve 0.
- Üçgenin birinci kenarı (K1), ikinci kenarı (K2), üçüncü kenarı (K3).
- `CALL` far olduğu için önce CS, sonra dönüş ofseti (IP). Bunları `CALL` komutu kendiliğinden atar.
- Harici yordamın sakladığı register'lar: BX, CX, DI, BP (sonradan DX de eklendi, Bölüm 6.1).

> **Hocanın vurgusu:** Basit bir program için bile yığına bir hayli veri atıldı. Hoca saydı: 11 word, buna kesme gelirse kesmenin atacağı birkaç word ve işletim sisteminin kullanabileceği birkaç word daha eklenir. Yığın 20 word tanımlanmıştı; hesaplanandan fazla yığın kullanılırsa yığın dolar ve 20 yetmez.

Harici yordamda ilk iş `MOV BP, SP`'dir. Kenarlara erişmek için `POP` yapılamaz: üstlerinde başka değerler vardır ve `POP` değeri yerinden kaldırır. Erişim BP üzerinden yapılır. DX eklenmeden önceki hesapta `[BP]` saklanan BP, `+2` DI, `+4` CX, `+6` BX, `+8` IP, `+10` CS, `+12` K3, `+14` K2, `+16` K1'dir. DX de saklandıktan sonra hepsi 2 kayar (ekrandan, 00:45:00):

| BP'ye göre | İçerik |
|---|---|
| `[BP+0]` | DX |
| `[BP+2]` | BP (saklanan) |
| `[BP+4]` | DI |
| `[BP+6]` | CX |
| `[BP+8]` | BX |
| `[BP+10]` | IP (dönüş ofseti) |
| `[BP+12]` | CS |
| `[BP+14]` | K3 (son atılan kenar) |
| `[BP+16]` | K2 |
| `[BP+18]` | K1 (ilk atılan kenar) |

### 4.4 Alanın karesinin hesaplanması

Yordamın gövdesi (ekrandan, 00:40:00; DX eklenmiş son hali 01:30:00 ve 01:35:00 karelerindeki makine kodundan çözüldü):

```asm
mycode  SEGMENT PARA 'kod'
        ASSUME CS:mycode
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
        SUB BX, [BP+14]    ; BX = u - K3
        MOV CX, AX
        SUB CX, [BP+16]    ; CX = u - K2
        MOV DI, AX
        SUB DI, [BP+18]    ; DI = u - K1
        MUL BX             ; AX * BX -> DX:AX
        MUL CX
        MUL DI             ; AX = alanın karesi
        POP DX
        POP BP
        POP DI
        POP CX
        POP BX
        RETF 6
ALAN_BUL ENDP
mycode  ENDS
        END
```

Adımlar:

- $u$ AX'te toplanır, çünkü sonuç da AX'ten dönecektir. Verilerin küçük olduğu ve taşma olmadığı varsayıldı; taşma olursa ne yapılacağı öğrencilere düşünmeleri için bırakıldı.
- Toplam $2u$'dur; ikiye bölmek için sağa kaydırma kullanılır. Değerler kesinlikle pozitif olduğu için mantıksal kaydırma (`SHR`) yeterlidir, aritmetik kaydırmaya (`SAR`) gerek yoktur.
- $u$ en sonda çarpılacağı için AX'te korunur; farklar BX, CX ve DI'ye alınır. Register sayısı az olduğu için DI gibi indis register'ları da bu tür hesaplarda kullanılabilir.
- `MUL BX`, AX ile BX'i çarpıp sonucu DX:AX ikilisine yazar. Örnekteki üçgenlerde sonuç AX'i hiç aşmadığı için sonuç hep AX'te kalır; ardından `MUL CX` ve `MUL DI` ile çarpım tamamlanır ve alanın karesi AX'te olur.
- Saklanan register'lar, atıldıkları sıranın tersiyle çekilir (son giren ilk çıkar).

## 5. Yığının temizlenmesi: RETF ve RETF n

Yordamdan dönüldüğünde yığında hâlâ dönüş adresi (CS ve IP) ile üç kenar vardır.

**Soru:** `CALL` komutu bunları kendisi koyuyordu; kaldırmayı da kendisi yapmıyor mu? **Cevap:** Kaldıran `CALL` değil, dönüş komutudur. `RETF` (far dönüş) yığından dönülecek kod segmentini ve ofseti alır ve oraya gider. Yordam near tipinde olsaydı yığında yalnız ofset olurdu ve `RET` yalnız onu kaldırırdı.

Geriye üç kenar kalır. Bunlar temizlenmezse program sonlandığında doğru yere (başta atılan DS ve 0 değerlerine) dönülemez. İki yaklaşım vardır:

- **Çağıran yordam temizler.** Ana yordamı yazan kişi, harici yordamı yazana "yığındakileri dert etme, ben temizlerim" der. Dönüşten sonra kullanılmayan bir register'a (ya da bir değişkene) üç kez `POP` yapılır. Amaç değeri almak değil, yığından boşa çekmektir.
- **Çağrılan yordam temizler.** Harici yordam `RETF`'ten sonra temizlenecek bayt sayısını yazar: `RETF 6`, dönüş adresini aldıktan sonra yığından 6 bayt daha atar.

**Soru:** Parametreler harici yordamda, `RETF`'ten önce bir değişkene `POP` yapılarak temizlenemez mi? **Cevap:** Hayır. Önce `RETF` çalışıp dönüş adresini almalıdır; adresin altındaki üç değer ondan önce çekilmek istenirse yanlış değerler çekilir ve doğru yere dönülemez. Bu yüzden iki seçenek vardır: ya çağıran yordamda dönüşten sonra, ya da `RETF n` ile harici yordamda.

## 6. Ders içi sorular: register saklama ve yığından dönüş

### 6.1 AX neden saklanmadı, DX saklanmalı mı?

**Soru:** Kullanılan register'ları yığına koyduk ama AX'i koymadık; nasıl oldu? **Cevap:** Sonucun AX ile döneceği soruda söylenmiştir. Ana yordam bunu bildiği için AX'e önemli bir şey koymaz; "sen bana AX'le veri döndüreceksin, AX'i kullanabilirsin" demiş olur.

**Soru:** AX'in değişeceğini çağıran biliyor. Ama çarpma DX'i de değiştiriyor; DX'i de korumamız gerekmiyor mu? **Cevap:** Evet. Hoca bunu programı çalıştırınca fark ettirmeyi planlıyordu; soru erken geldi. `PUSH DX` ve `POP DX` eklenir.

> **Hocanın vurgusu:** Sonradan yığına bir register daha eklenirse BP'ye göre bütün ofsetler değişir (burada 12, 14, 16 yerine 14, 16, 18). Yeni register'ı ekleyip doğrudan kullanmak yetmez; bütün yığın hesapları yeniden yapılmalıdır. Bu, fark edilmesi gereken en önemli kısımdır.

**Soru (sohbetten):** Ana yordamda DX kullanılmıyorsa neden yığına atıp yeniden çekelim? **Cevap:** Ana yordamın neyi kullandığı bilinmez. Hoca bunu bir iş ortamıyla benzetti: bir şirkette "alanın karesini bulan, yığından üç veri alan, sonucu AX'le döndüren bir yordam yaz" denir; ana yordamı başka bir ekip yazar (biri frontend, öbürü backend gibi). Onların ne yaptığı hiçbir zaman bilinemez.

### 6.2 Register'ları neden saklıyoruz?

**Soru:** Kullanacağımız register'ları neden başta yığına atmamız gerekiyor? **Cevap:** Hoca uydurma iki satırla açıkladı: ana yordam `CALL`'dan önce `MOV BX, 7` yapsın, dönüşte de `ADD BX, AX` ile dönen sonucu BX'e eklemek istesin. Harici yordam BX'i yığına atmadan kullanırsa BX'in değeri artık bilinmez ve 7 kaybolur. Harici yordamda kullanılan register'lar, ana yordamın onları kullanıp kullanmadığı hiçbir zaman bilinemeyeceği için saklanmalıdır (ekrandan, 00:50:00, `MOV BX, 7` ana yordamda geçici olarak yazılmıştı).

### 6.3 Yığından değer döndürmek

**Soru:** Yığın üzerinden bir şey döndürmek mümkün mü? `RETF` en sonda hepsini çekiyor. **Cevap:** Mümkündür. Örneğin yordam `RETF 4` ile biter ve sonucu dönmeden önce yığına yazar: `MOV [BP+18], 7` gibi (DX eklendiği için ilk kenarın yeri artık 16 değil 18'dir). `RETF 4` dönüş adresini ve iki word'ü çeker; yığında yalnız sonucun yazıldığı word kalır ve ana yordam onu `POP` ile bir register'a alır. Ne kadar temizlendiği ve ne kadar alındığı iyi düzenlenmelidir: bir değer döndürülüyorsa `RETF 4` yazılıp dönüşte bir `POP` yapılır; ya da hiçbir şey yazılmaz, dönüşte ilk iki değer boşa çekilip üçüncüsü alınır. Sonuç harici yordamda yığına konacaksa temizliği çağıran tarafın bu şekilde yapması tek seçenektir.

### 6.4 Sonucu başka register'la döndürmek

**Soru:** Sonucu başka register'larla da döndürebilir miyiz? **Cevap:** Evet, örneğin BX kullanılabilir. Mümkünse sonuçların AX üzerinden dönmesi tercih edilir (hocaya göre bunun sebebi dersin son haftasında anlaşılacaktır); mümkün değilse başka bir register kullanılabilir. O zaman ana yordam da ona göre yazılmalıdır: `CMP AX, enbykalan` yerine `CMP BX, enbykalan`, atamada da BX.

## 7. Derleme, bağlama ve hata ayıklayıcıda izleme

### 7.1 Derleme hataları

DOSBox'ta iki dosya ayrı ayrı derlenir (ekrandan, 01:25:00). İlk derlemede "ALAN_BUL not defined" hatası alındı: önceki derste olduğu gibi ana dosyada yordamın orada olmadığı (`EXTRN ALAN_BUL:FAR`), harici dosyada ise yordamın dışa açık olduğu (`PUBLIC ALAN_BUL`) bildirilmelidir. `EXTRN` satırına tip yazılmayınca sözdizimi hatası alındı; tip olarak `FAR` yazılır. <!-- BELİRSİZ: Bir öğrencinin "EXTRN'de E olacak mı" sorusuna hoca "olmayacak" dedi; sorunun neyle ilgili olduğu altyazıdan net değil (01:26:35). -->

Bağlarken iki nesne dosyası birlikte verilir: `link 171220a.obj + 171220b.obj`. Ayrıca ad verilmediği için çalıştırılabilir dosya ilk dosyanın adını alır (`171220a.exe`).

### 7.2 Adım adım izleme (ilk üçgen)

Hata ayıklayıcıda program izlendi (ekrandan, 01:30:00 ve 01:35:00):

- Başta SP = 28h'dir (20 word = 40 bayt). DS ve 0 atılınca 24h olur; yığına her atmada SP 2 azalır.
- Veri segmentinde ilk satırda 6, 8, 5, 9, 4, 8, 2, 2 ve ikinci satırda 3, `n` = 3 ve `enbykalan` = 0 görülür.
- Üç kenar atılınca yığında en üstte 5, altında 8, altında 6 görülür (SP = 1Eh).
- `CALL 0772:0000` ile yeni kod segmentine geçilir. Yığına önce CS (076Fh), sonra dönüş ofseti (0020h) atılır.
- BX, CX, DI, BP, DX atılınca SP 10h'ye düşer. Hoca bunu yorumladı: 10h = 16 bayt yer kaldı, yani yığına en çok 8 word daha konabilir.
- `MOV BP, SP` öncesi BP = 0000h, SP = 0010h'dir; sonra BP de 0010h olur.
- `[BP+0E]` (14) 5'i, `[BP+10]` 8'i, `[BP+12]` 6'yı getirir. Toplam 13h (19), `SHR` ile 9 olur: $u = 9$.
- BX = 9 - 5 = 4, CX = 9 - 8 = 1, DI = 9 - 6 = 3.
- Çarpım: $9 \cdot 4 \cdot 1 \cdot 3 = 108 = 6Ch$; AX = 006Ch.

İzleme sırasında CX'in önemine dikkat çekildi: harici yordama girerken CX = 3'tür ve ana yordamda `LOOP` sayacıdır. Harici yordam CX'i bozarsa döngü istenen sayıda dönmez. CX başta yığına atılıp sonda geri alındığı için bu sorun olmaz.

**Soru (hocadan, sınavlarda genelde sorulduğu söylendi):** `RETF 6` çalışınca yığından kaç word çekilir? **Cevap:** 5. Far dönüş olduğu için 2 word'ü (IP ve CS) kendisi çeker; yanına 6 yazıldığı için 3 word daha çekilir.

Dönüşte `CMP AX, enbykalan` ile 6Ch ve 0 karşılaştırılır; `JB` sağlanmadığı için `enbykalan` = 6Ch olur ve SI 6 artar (ekrandan, 01:35:00).

### 7.3 Diğer üçgenler ve sonuç

İkinci üçgen (9, 4, 8) için $u = 10$ ve sonuç $10 \cdot 2 \cdot 6 \cdot 1 = 120 = 78h$ çıktı; 6Ch'den büyük olduğu için `enbykalan` 78h oldu. Üçüncü üçgen (2, 2, 3) için sonuç 0 çıktı; 78h'den küçük olduğu için `JB` ile atamanın üstünden atlandı. `LOOP` CX'i sıfırlayınca döngü bitti ve veri segmentinde ikinci satırda, iki 3'ün yanında 78h görüldü. Bu değerler python ile yeniden hesaplanıp doğrulandı.

> **Ders sonrası not:** Hoca üçüncü üçgende 0 çıkmasını "alanı sıfırla bir arasında" diye açıkladı, bölmeden kaynaklanabileceğini de ekledi. Doğru açıklama bölmedir: $(2+2+3)/2 = 3{,}5$ değeri `SHR` ile 3'e kesilir ve $u - c = 3 - 3 = 0$ olur. Bu üçgenin gerçek alanının karesi $3{,}5 \cdot 0{,}5 \cdot 1{,}5 \cdot 1{,}5 = 3{,}9375$'tir (alan yaklaşık 1,98). Aynı kesme birinci üçgeni de etkiler: gerçek değer 108 değil $224{,}4375$'tir. Kenar toplamı tek olan üçgenlerde program kesilmiş (yaklaşık) değerler üretir.

## 8. EXTRN/PUBLIC ile değişken paylaşma: sıralılık kontrolü

### 8.1 Neden ortak değişken?

Gönderilecek dizi bin elemanlı olabilir. Bin elemanlı bir dizi register üzerinden gönderilemez. Yığına atıp çekmek de zahmetlidir (yığın o boyutta tanımlanıp bin eleman yığından okunabilir). Dizinin bir adresi olduğu için adresi tek değer olarak göndermek de mümkündür; hoca bunun ilerleyen haftalarda görüleceğini söyledi. Bu derste görülen yol şudur: yordamlar için kullanılan `EXTRN`/`PUBLIC` komutları veri segmentindeki değişkenler için de kullanılabilir.

### 8.2 Soru ve akış

Ekrandaki soru (ekrandan, 01:40:00):

> Verilen bir dizinin küçükten büyüğe sıralı olup olmadığını bulan harici yordamı yazınız. Harici EXTRN ve PUBLIC komutları ile erişmelidir.

Akış çizimi: START, giriş `n, dizi[i]`, `SIRALIMI(dizi, n)` yordamı ve çıkış `s`. Yordam iki parametre (dizi ve n) alır, sıralıysa 0, sırasızsa 1 gibi bir değer döndürür.

Hoca algoritmayı önce C benzeri biçimde anlattı. Kontrol `for` ile değil `while` ile yapılır: dizi sıralı değilse bu ilk iki elemanda bile anlaşılabilir ve dizinin sonuna kadar gitmeye gerek kalmaz; sırasızlık anlaşılınca hemen çıkılmalıdır. Döngü indisi `while`'dan önce ayarlanır. Dizi sıralıysa sona kadar gidilir; son karşılaştırma sondan bir önceki elemanla son eleman arasındadır, bu yüzden üst sınır $n-1$'dir. Koşul `dizi[i] <= dizi[i+1]` sağlandıkça `i` artar. Döngüden iki yolla çıkılır: `i == n-1` ise dizi sıralıdır ($s = 0$), aksi halde karşılaştırma bozulmuştur ve dizi sırasızdır ($s = 1$).

> **Hocanın vurgusu:** Önemli nokta, harici yordamın ana yordamın veri segmentindeki değişkenleri kullanabilmesini sağlamaktır.

### 8.3 Ana dosya

Dosya `171220c.asm` olarak kaydedildi. Veri tanımları (ekrandan, 01:45:00):

```asm
myss    SEGMENT PARA STACK 's'
        DW 20 DUP(?)
myss    ENDS
myds    SEGMENT PARA 'd'
n       DW 7
s       DB 0
dizi    DB 12, 14, 16, 18, 20, 22, 24
myds    ENDS
```

`s` başta 0'dır; 1 olması gerekirse doğrudan atanır. Dizi önce sıralı haliyle, sonra bir elemanı değiştirilerek sırasız haliyle test edilecektir. Hoca segment tanımlarını kopyalayıp yapıştırmadan yazdığını, yazılmadıkça öğrenilmediğini ve kopyala-yapıştırla çalışanların sınavda zorlandığını söyledi. `PARA` dışındaki hizalama seçeneklerinin ilerleyen haftalarda görüleceğini de belirtti.

Kod segmentinde standart başlangıçtan sonra yığına hiçbir şey atılmaz, çünkü veriler ortak değişkenlerle paylaşılır; doğrudan `CALL SIRALIMI` yapılır. Sonuç AL'de döner: `CMP AL, 0`; sıfırsa dizi sıralıdır ve `s` zaten 0 olduğu için ek bir şey yapmadan programın sonuna atlanır; sıfır değilse sonuç 1'dir ve `MOV s, 1` yapılır. <!-- BELİRSİZ: Ana dosyanın kod kısmı ve EXTRN/PUBLIC satırları ekranda okunamadı; altyazıdan `PUBLIC n, dizi`, `EXTRN SIRALIMI:FAR`, `CMP AL, 0`, `JZ` ve `MOV s, 1` olduğu anlaşılıyor. -->

### 8.4 Harici yordam

Harici dosya `171220d.asm` olarak kaydedildi ve kod segmenti `mycode SEGMENT PARA 'test'` diye tanımlandı. Yordam önce `RET` ile yazıldı: far yordamda `RET` yazılsa da çevirici onu düzenler; hata ayıklayıcıda bu satırın `RETF` olarak üretildiği görüldü.

Yazılış adımları:

- Sonuç AL'den döneceği için AL başta sıfırlanır; `XOR AL, AL` yerine `XOR AX, AX` tercih edildi. <!-- BELİRSİZ: Hocanın bu tercihe verdiği gerekçe altyazıda anlaşılmıyor (01:49:07). -->
- Döngü için SI kullanılır ve sıfırlanır. `n` CX'e alınır ve `DEC CX` ile bir azaltılır, çünkü sondan bir önceki elemana kadar gidilir.
- `CMP SI, CX`: SI ve CX'in negatif olma ihtimali yoktur, bu yüzden işaretsiz atlamalar (above/below) kullanılır. `JAE sirali`: SI, CX'e ulaştıysa dizinin sonuna gelinmiştir ve sorun bulunmamıştır.
- İki bellek işleneni tek komutta kullanılamaz; `dizi[SI]` önce bir register'a alınır. Dizi byte tanımlı olduğu için AH kullanıldı ve bir sonraki elemana `SI+1` ile erişildi.
- Dizi elemanları negatif de olabileceği için bu karşılaştırmadan sonra işaretli atlamalar (greater/less) uygundur. `JG sirasiz`: eleman bir sonrakinden büyükse dizi sırasızdır. Küçük ya da eşitse sıralı kabul edilir, `INC SI` ile sonraki elemana geçilir ve `JMP don` ile karşılaştırmaya dönülür.
- `sirasiz` etiketinde `MOV AL, 1` yapılır. Sıralı durumda AL zaten 0'dır.
- Kullanılan SI ve CX başta `PUSH`, sonda `POP` ile saklanır (AX'in durumu Bölüm 8.5'te).

Bağlantı satırları: ana dosyada değişkenler `PUBLIC` ilan edilir; harici dosyada ise "bu değişkenleri burada arama, bağlama aşamasında hangi nesne dosyasıyla bağlandıysan onun veri segmentinde bulacaksın" anlamında `EXTRN` yazılır. Değişkenler için tip (`BYTE` ya da `WORD`) belirtilmelidir. Bağlayıcı, dizinin ve `n`'nin veri segmentindeki adreslerini harici yordamdaki kullanımlarla eşler; yani bağlamada asıl yapılan, adreslerin birbirine eşlenmesidir.

**Soru:** `POP CX` ve `POP SI` satırları hiçbir koşulda çalışmıyor gibi; sıralı etiketinin altına koymamız gerekmiyor mu? **Cevap:** Hoca doğru olduğunu söyleyip teşekkür etti. Bu satırlar `JMP don`'dan sonra kalmıştı; döngü hep geri döndüğü ve çıkışlar etiketlere atladığı için hiç çalışmazdı. Satırlar etiketin altına taşındı. Hoca bunun kendi dikkatsizliği olduğunu, program çalıştırılınca hatanın ortaya çıkacağını söyledi.

Derste yazılan son hal (ekrandan, 02:00:00):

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

### 8.5 AX saklanmalı mı? (cevabı verilmeyen soru)

**Soru:** AX'i burada `PUSH`/`POP` etmemize gerek var mı? **Cevap:** Sonuç AL'den döndüğü için AX yordamın sonunda doğrudan `POP` edilemez; aksi halde AL'ye yazılan sonuç kaybolur. Ama AH da kullanıldığı için ana yordamın AH'sini korumak istenebilir. Hoca bir yol gösterdi: başta `PUSH AX`, `sirasiz` etiketinde önce `POP AX` ile AH geri alınır, sonra `MOV AL, 1` ile sonuç yazılır. Ardından "peki `sirali`'ye zıplandığında ne olacak?" diye sordu ve bunun güzel bir hile içerdiğini, cevabı öğrencilerin düşünmesi gerektiğini söyledi. Ders sonunda bir öğrenci cevabı sorduğunda da hoca vermedi ve bunu öğrencilere ödev olarak bıraktı.

> **Ders sonrası not:** Ekrandaki son halde `sirali` yolunda `POP AX` yoktur; bu yolda `POP CX` aslında saklanan AX'i alır ve yığın kayar. Hata ayıklayıcıda çalıştırılan sürümde yordamın başında yalnız `PUSH SI` ve `PUSH CX` vardı (ekrandan, 02:05:00; ilk komut 6. bayttan başlıyor), yani `PUSH AX` çalıştırmadan önce kaldırılmış olmalıdır. Bir çözüm Örnek Sorular bölümündedir.

### 8.6 Hata ayıklayıcıda sıralı ve sırasız dizi

Hata ayıklayıcıda harici yordamın içinde `MOV CX, [0000]` ile CX = 7, `DEC CX` ile 6 oldu; `CMP SI, CX` ve `JNB` (JAE) ile devam edildi (ekrandan, 02:05:00). AH'ye 12 (0Ch) alındı ve bir sonraki eleman 14 ile karşılaştırıldı; büyük olmadığı için `INC SI` ile devam edildi. SI = 6 ve CX = 6 olduğunda eşit oldukları için `sirali`'ye atlandı, CX ve SI geri alındı ve dönüldü. Dönüşte SP 24h oldu, AL = 0'dı; `CMP AL, 0` ile programın sonuna atlandı ve `s` = 0 görüldü.

Ardından sırayı bozmak için dizinin ikinci elemanı 17 yapıldı (dizi 12, 17, 16, 18, ...); dosya yeniden derlenip bağlandı ve çalıştırıldı. Veri segmentinde ilk iki bayt `n` (0007h), üçüncü bayt `s` idi; program bitince `s` = 1 olduğu görüldü. Böylece veri segmentindeki değerler `PUBLIC` ve `EXTRN` üzerinden harici yordamla paylaşılmış oldu.

## 9. Bayrakların korunması

**Soru:** Uygulamada bayrakları (flags) da korumamız gereken durumlar olabiliyor mu? Yordama girdikten sonra bayrakları kullanmak isteyebilirim; anladığım kadarıyla bu yordamlar için ayrıntılı belgeleme gerekiyor. **Cevap:** Harici yordamı yazan kişiden beklenen, mümkün olduğunca her şeyi korumaktır. Bayraklar `PUSHF` ve `POPF` komutlarıyla yığına atılıp geri alınabilir. Program bir kesme alırsa bayraklar zaten otomatik olarak yığına konur (kesmeler sondan bir önceki hafta işlenecektir). Ancak genel yaklaşım şudur: programcılar harici yordamdan döndükten sonra bayrakların durumunun bilinemeyeceğini varsayar. Register'ların korunması harici yordama bırakılır; bayrakların korunması ise ana yordamın işidir. Çağrıdan önce ayarlanan bayraklara dönüşte de ulaşmak isteniyorsa, bayraklar çağrıdan önce yığına atılmalı ve dönüşten sonra geri alınmalıdır, çünkü bayraklar mutlaka değişir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Ardışık 3 elemanı üçgen kenarı olan bir dizide n tane üçgenin kenarları tutulmaktadır. Üçgen kenarlarını stack üzerinden alan ve bu üçgenin alanının karesini AX register'ı üzerinden döndüren bir harici yordam yardımıyla en büyük üçgenin alanının karesini bulan EXE tipi ASM programını yazınız.

> **Çözüm (derste verildi):** Ana yordam Bölüm 3.2'de, harici yordam (`RETF 6` ile) Bölüm 4.4'tedir. `kenarlar DW 6, 8, 5, 9, 4, 8, 2, 2, 3` için sonuçlar 6Ch (108), 78h (120) ve 0'dır; program sonunda `enbykalan` = 78h olur (ekrandan, 01:35:00).

**Soru 2** (derste sözlü, 00:14:30): Üç kenarı bilinen bir üçgenin alanı nasıl bulunur?

> **Çözüm (derste verildi):** U'lu alan (Heron) formülü: $u = (a+b+c)/2$, $A = \sqrt{u(u-a)(u-b)(u-c)}$. Alanın karesi $u(u-a)(u-b)(u-c)$'dir. Örneğin 8, 15, 17 için $u = 20$ ve $A^2 = 20 \cdot 12 \cdot 5 \cdot 3 = 3600$ (ara adım eklendi; python ile doğrulandı).

**Soru 3** (derste sözlü, 00:26:55): Ana yordamda bir sonraki üçgene geçmek için SI kaç arttırılmalıdır?

> **Çözüm (derste verildi):** 6. Bir üçgenin kenarları `SI`, `SI+2`, `SI+4`'tedir (word dizi); sonraki üçgen `SI+6`'dan başlar.

**Soru 4** (derste sözlü, 01:33:40): `RETF 6` çalıştığında yığından kaç word çekilir?

> **Çözüm (derste verildi):** 5 word: far dönüş olduğu için IP ve CS (2 word) ve 6 bayt (3 word).

**Soru 5** (ekrandan, 01:40:00): Verilen bir dizinin küçükten büyüğe sıralı olup olmadığını bulan harici yordamı yazınız. Harici yordam EXTRN ve PUBLIC komutları ile erişmelidir.

> **Çözüm (derste verildi):** Bölüm 8.3 ve 8.4. Ana dosyada `PUBLIC n, dizi`, harici dosyada `EXTRN dizi:BYTE, n:WORD`; yordam sonucu AL'de döndürür (sıralı 0, sırasız 1) ve ana yordam sırasızsa `s`'ye 1 yazar.

**Soru 6** (derste sözlü, 01:59:36): Sıralılık yordamında ana yordamın AH değeri korunmak, sonuç da AL'de döndürülmek isteniyor. Başta `PUSH AX` yapıldıysa `POP AX` nereye ve nasıl yazılmalıdır? `sirali` etiketine atlandığında ne olur?

> **Çözüm (derste verilmedi):** Sorun, `PUSH AX` yapılan her yolda bir `POP AX` olması gerektiği ve `POP AX`'in AL'ye sonuç yazılmadan önce yapılması gerektiğidir. Ekrandaki son halde `sirali` yolunda `POP AX` yoktur, bu yüzden `POP CX` saklanan AX'i alır ve yığın kayar. Her iki çıkışta da önce `POP AX`, sonra sonucun AL'ye yazılması yeterlidir:
>
> ```asm
> sirasiz: POP AX
>         MOV AL, 1
>         JMP son
> sirali: POP AX
>         MOV AL, 0
> son:    POP CX
>         POP SI
>         RET
> ```
>
> Böylece AH ana yordamdaki değerine döner, AL sonucu taşır ve `PUSH`/`POP` sayıları her yolda eşit olur. Bu kod derste yazılmadı ve çalıştırılarak test edilmedi; mantığı elle izlendi.

## Dersin Toparlaması

Bu derste parametre aktarmanın register dışındaki iki yolu işlendi. Yığın üzerinden aktarmada çağıran yordam parametreleri yığına atar ve far `CALL` dönüş adresini (CS ve IP) üstlerine koyar. Harici yordam kullandığı register'ları saklar, `MOV BP, SP` ile yığın çerçevesini kurar ve parametrelere `[BP+k]` ile erişir. Burada k, saklanan register sayısına göre değişir; yeni bir register eklenirse bütün ofsetler yeniden hesaplanmalıdır. Yığını ya çağıran yordam dönüşten sonra `POP` ile ya da çağrılan yordam `RETF n` ile temizler; `RETF n`'in kaç word çektiği sınav için önemlidir. Dönüş register'ı saklanmaz, ama `MUL` gibi komutların dolaylı değiştirdiği DX gibi register'lar saklanmalıdır. Yığının boyutu, en çok ne kadar dolacağı hesaplanarak seçilmelidir.

İkinci yolda veri segmentindeki değişkenler ana dosyada `PUBLIC`, harici dosyada tipiyle birlikte `EXTRN` ilan edilerek paylaşıldı; bağlayıcı adresleri eşledi. Sıralılık kontrolünde `while` mantığı, işaretsiz indis karşılaştırması ve işaretli eleman karşılaştırması bir arada kullanıldı. Ders, AX'in AH kısmının korunup AL'de sonuç döndürülmesine dair öğrencilere bırakılan soru ve bayrakların korunmasının çağıran yordamın sorumluluğu olduğu bilgisiyle kapandı. Kesmelerin ve büyük verilerin adresle gönderilmesinin ilerleyen haftalarda işleneceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
