# Ders 10 Çalışma Özeti: COM Tipi Program Örneği, Yordamlar ve Makrolar

## Genel Konular

- Alt seviye programlamanın yeri
  - Bu derste öğretilen şey işlemciye doğrudan hükmetmektir: değişkenin yazmaçta mı bellekte mi duracağına programcı karar verir. Yüksek seviyeli dillerde bu kararı derleyici ve işletim sistemi verir.
  - Hız ve yer kazancı ancak dil iyi bilindiğinde ortaya çıkar. C ile yazılan kodun Assembly koddan hızlı çalışması, Assembly'nin iyi kullanılmadığını gösterir.
- Komut kümesi ve işlemci uyumu
  - `MOVSX` ve `MOVZX` 8086 komut kümesinde yoktur; 80386 ile gelmiştir. Kitaptaki komut tablosunun en sağ sütunu, komutun hangi işlemciden itibaren var olduğunu gösterir.
- COM tipi programda ikinci sözdizimi (Syntax 2)
  - Bütün segmentler tek segmenttir, `ORG 100h` zorunludur. Syntax 1'de veriler kodun önüne yazılır ve üstüne `JMP` konur; Syntax 2'de önce yordam yazılır, değişkenler `ENDP` ile `ENDS` arasına yerleştirilir, `JMP` gerekmez.
  - Syntax 2'de koda satır eklemek değişkenlerin adreslerini kaydırır; Syntax 1'de değişken eklemek kodun adreslerini kaydırır. Seçim buna göre yapılır.
- Örnek 2 (COM): yaş koşulunu bozan kişinin sırası
  - `OR` ile bağlı iki koşullu while döngüsü: `dizi[i] > b_esik OR dizi[i] < k_esik` doğru oldukça `i` artar. Koşul bozulduğunda sonuç `i`'dir.
  - Döngü `for` ile değil `while` ile kurulur; aranan kişi bulununca dizinin geri kalanını gezmenin anlamı yoktur.
  - Yaşlar işaretsiz olduğundan `JB`/`JBE` (below/above ailesi) kullanılır.
- EXE ve COM tipi programların karşılaştırması
  - Bellek miktarı, CS/IP/DS başlangıç değerleri, değişkenlerin yeri, programı bitirme yolu, diskteki boyut ve çalışma önceliği karşılaştırıldı.
- Yordamlar (PROC)
  - Sözdizimi: `ad PROC NEAR|FAR`, gövde, `RET` (far ise `RETF`), `ad ENDP`.
  - `CALL`, kendisinden sonraki komutun adresini yığına atar ve yordama dallanır; `RET` bu adresi yığından alıp oraya döner. İç içe çağrılarda dönüş adresleri yığında üst üste birikir.
  - Segment içi (intrasegment, NEAR) yordam: yığına yalnız offset (2 bayt) atılır.
  - Segmentler arası (intersegment, FAR) yordam: yığına CS ve offset (4 bayt) atılır. Ayrı dosyadaki yordam için `EXTRN ad:FAR` ve `PUBLIC ad` gerekir, iki `.obj` dosyası birlikte bağlanır.
  - Parametreler ve dönüş değeri yazmaçlar üzerinden aktarıldı; hangi yazmacın ne taşıdığını programcı belirler.
- Makrolar (MACRO)
  - Sözdizimi: `ad MACRO parametreler`, `LOCAL etiketler`, gövde, `ENDM` (ENDM'den önce ad yazılmaz).
  - Makro derleme aşamasında çağrıldığı yere kopyalanır; yordam ise çalışma anında dallanma ile çağrılır.
  - Makrolar kullanılmadan önce tanımlanmalıdır. Makro içindeki etiketler `LOCAL` ile yerel yapılmazsa her kopyada aynı etiket tekrar eder.

## Hocanın Özellikle Vurguladığı Kısımlar

- İki bellek işlenenli `CMP` yoktur
  - `CMP dizi[BX], k_esik` gibi iki tarafı da bellek olan karşılaştırma komut kümesinde yoktur; taraflardan biri yazmaç olmalıdır. Bu yüzden eşikler döngüden önce `AL` ve `AH`'ye alındı.
- `OR` koşulunun atlama mantığı
  - `OR` bağlı koşulda döngüden çıkmak için iki koşulun da bozulması gerekir. Birinci koşul sağlanırsa doğrudan bir sonraki elemana geçilir; sağlanmazsa ikinci koşula bakılır, o da sağlanmazsa (koşulun tersi, `JBE`) kişi bulunmuştur.
- Bölme için `SHR` değil `SAR`
  - İşaretli dizide ikiye bölme aritmetik sağa kaydırma (`SAR`) ile yapılır. `SHR` negatif sayının işaret bitini sıfırlar; örnekte `-2` yanlış bölünür ve en küçük eleman yanlış bulunur.
- Makro ile yordamın farkı
  - Yordam 300 kez çağrılırsa 300 kez dallanılır ve her seferinde yığına adres atılır; makro 300 kez çağrılırsa kodu 300 kez kopyalanır, kod boyutu büyür.
  - Yer bolsa ve hız gerekiyorsa makro, yer kısıtlıysa ve işlem gücü sorun değilse yordam seçilir.
- Hata ayıklama
  - Derleyicinin verdiği hata (ör. tür uyuşmazlığı, tanımsız sembol) okunarak çözülür; `byte` sonuç için `BX` yerine `BL` yazılmalıdır.

## Kısa Tekrar Notları

- COM: tek segment, `ORG 100h`, yordam `NEAR`, bitiş `RET` ya da `INT 21h` fonksiyon `4Ch`.
- EXE: ayrı segmentler, ana yordam `FAR`, standart 5 satır (`PUSH DS`, `XOR AX,AX`, `PUSH AX`, `MOV AX,veri`, `MOV DS,AX`), bitiş `RETF`.
- EXE dosyası diskte program boyutu + 512 baytlık başlık kadar yer tutar; COM yalnız program boyutu kadar.
- Uzantısız çağrıda önce COM, yoksa EXE çalışır.
- `CALL` (NEAR): yığına offset; `CALL` (FAR): yığına CS ve offset.
- `MUL BX`: `AX * BX` sonucu `DX:AX`'te.
- `ADD AL,BH` taşarsa `ADC AH,0` ile elde `AH`'ye eklenir.
- Ayrı dosyadaki yordam: çağıran dosyada `EXTRN TOPLAMA:FAR`, tanımlayan dosyada `PUBLIC TOPLAMA`, bağlama `link a.obj + b.obj`.
- Makro adıyla çağrılır (`CALL` yok), `ENDM` ile biter, etiketleri `LOCAL` ile yereldir.
- `SAR` işaretli bölme, `SHR` işaretsiz bölme; sola kaydırma ikiyle çarpmadır.

## Detaylı Açıklamalar

**COM tipi örnek.** Problem: 15 yaşından küçük ve 50 yaşından büyük 10 kişinin bulunduğu sıraya koşulu bozan 11. bir kişi karışmıştır; bu kişinin sırasını bulan COM programı yazılacak (ekrandan, 01:15:00). Akış diyagramında `i = 0`, `k_esik = 15`, `b_esik = 50` atanır; `dizi[i] > b_esik OR dizi[i] < k_esik` doğru olduğu sürece `i++` yapılır; çıkınca `sonuc = i`. `i` için `BX`, küçük eşik için `AL`, büyük eşik için `AH` seçildi. Kod (ekrandan, 01:25:00; DEBUG çıktısından tamamlandı):

```asm
mys     SEGMENT PARA 'kod'
        ORG 100h
        ASSUME CS:mys, DS:mys, SS:mys
kaynak  PROC NEAR
        XOR BX, BX
        MOV AL, k_esik
        MOV AH, b_esik
don:    CMP dizi[BX], AL
        JB sonraki          ; 15'ten küçük: kural bozulmadı
        CMP dizi[BX], AH
        JBE bulduk          ; 15 <= yaş <= 50: aranan kişi
sonraki: INC BX
        JMP don
bulduk: MOV sonuc, BL
        RET
kaynak  ENDP
dizi    DB ...              ; 11 yaş
k_esik  DB 15
b_esik  DB 50
sonuc   DB ?
mys     ENDS
        END kaynak
```

<!-- BELİRSİZ: dizinin bütün değerleri karede okunmuyor; altyazıda ilk değerler 14, 11, 54, 62, 11 olarak geçiyor. -->

Program `masm`, `link`, `exe2bin` ile 43 baytlık COM dosyasına çevrildi. COM dosyasında DEBUG `u` komutuyla önce kodlar görülür (Syntax 2), veriler kodun hemen ardından başlar (`011D`). İlk çalıştırmada sonuç `0A` (10. indis) bulundu; dizi değiştirilince 3. indis bulundu. Sonuç 0 tabanlı indistir.

**EXE ve COM karşılaştırması.** COM tek segmentte en çok 64 KB kullanır; EXE, FAR yordamlarla birçok segmente dallanabildiği için boş bellek kadar büyüyebilir. COM'da CS, DS ve SS PSP'nin bulunduğu kesim adresinden başlar, IP `ORG 100h` nedeniyle `0100h`'dir. EXE'de CS ve IP `END` ile belirtilen yordamın başından başlar; DS başlangıçta programın kendi veri segmentini göstermez, standart 5 satırın ikisi DS'yi ayarlar. EXE'de değişkenler veri segmentindedir; COM'da Syntax 1 ya da Syntax 2 ile kod segmentindedir. COM `RET` ya da `INT 21h` fonksiyon `4Ch` ile, EXE ise dönüş adresleri ana yordamda yığına atılmışsa `RETF`, aksi halde `INT 21h` fonksiyon `4Ch` ile biter (ekrandan, 01:50:00).

**Yordam örneği (NEAR, EXE).** `sayi DW 2` ve `ust DW 10` ana yordamda `BX` ve `CX`'e konur, `CALL USTAL` ile üs alma yordamı çağrılır, sonuç `AX`'ten `sonuc`'a yazılır (ekrandan, 02:05:00 ve 02:10:00). Yordamda `MOV AX,1`, ardından `L1: MUL BX` ve `LOOP L1` çalışır. DEBUG'da `CALL 0018` ile `IP` `0018` oldu, yığına dönüş offseti `0014` atıldı ve `SP` `0024`'ten `0022`'ye indi. On çarpmadan sonra `AX = 0400h = 1024` oldu (ekrandan, 02:15:00).

**Segmentler arası yordam örneği (FAR, iki dosya).** `BL` ve `BH` üzerinden gelen iki baytı toplayıp sonucu `AX`'te döndüren `TOPLAMA` yordamı ayrı bir dosyada yalnız kod segmentiyle yazıldı (ekrandan, 02:30:00):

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

Ana programda `EXTRN TOPLAMA:FAR` yazılmazsa derleyici "symbol not defined" hatası verir; `PUBLIC` yazılmazsa bağlayıcı yordamı bulamaz. Yordam dosyasının kendi yığını olmadığından ana programın yığınını kullanır. `250 + 150` toplamında `AL = 90h` olur ve elde bayrağı kurulur; `ADC AH,0` ile `AX = 0190h = 400` elde edilir. FAR çağrıda yığına CS (`076E`) ve offset atıldığından `SP` 4 azaldı.

**Makro örneği (COM).** `n` elemanlı dizinin elemanlarını ana yordamda `SAR dizi[SI],1` ile ikiye bölüp en küçük elemanı `ENKCK` makrosuyla bulan program yazıldı (ekrandan, 02:35:00 ve 02:50:00). `dizi DB 10,-2,4,6,10,3,5,17`, `n DW 8`. Makro ilk elemanı `AL`'ye alır, kalan `n-1` elemanı `CMP AL,dizi[SI]` ve `JL` ile karşılaştırır, küçük olanı `AL`'de tutar. Bölmeden sonra dizi `05 FF 02 03 05 01 02 08` olur ve `kck = FFh = -1` bulunur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
