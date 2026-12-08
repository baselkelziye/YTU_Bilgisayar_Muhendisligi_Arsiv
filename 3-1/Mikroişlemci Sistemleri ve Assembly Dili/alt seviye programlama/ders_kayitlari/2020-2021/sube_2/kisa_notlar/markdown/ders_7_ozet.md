# Ders 7 Çalışma Özeti: EXE Programlarının Derlenmesi ve DEBUG ile İzlenmesi

## Genel Konular

- EXE tipi programın iskeleti (üçgen tipi örneği üzerinden)
  - Programda üç segment vardır: data, stack ve code. Sıraları serbesttir, ama genelde data ve stack üste yazılır, çünkü kod segmenti uzar.
  - Data segmentinde kenarlar `a DB 12`, `b DB 17`, `c DB 12`, sonuç için `tip DB ?` tanımlanır (ekrandan, 00:15:00). Başlangıç değeri önemsiz olan değişkene `?` yazılır.
  - Stack segmenti `SEGMENT PARA STACK 'yigin'` ile tanımlanır, içine `DW 12 DUP(?)` konur. Bu 12 word, yani 12 PUSH'luk yerdir. Kesme mekanizması ve işletim sistemi de yığını kullandığı için ihtiyaçtan en az 4-5 word büyük yığın ayrılması önerilir.
  - `ASSUME CS:codesg, DS:datasg, SS:stacksg` ile hangi segment adının hangi segment yazmacına bağlanacağı söylenir. Ana yordam `ANA PROC FAR` ile açılır. Adı `main` olmak zorunda değildir. `END ANA` satırı programın hangi yordamdan başlayacağını gösterir.
- Her EXE programında bulunan beş satır
  - `PUSH DS`, `XOR AX, AX`, `PUSH AX`: geri dönüş adreslerinin ayarlanması. Program bitince dönülecek yerin segment değeri (eski DS) ve offset değeri (0) yığına konur.
  - `MOV AX, datasg`, `MOV DS, AX`: data segment değerinin ayarlanması. Komut kümesinde segment yazmacına doğrudan sabit atayan bir komut yoktur, bu yüzden değer AX üzerinden taşınır.
  - Bu beş satır bütün EXE programlarında aynıdır. Değişen tek şey data segmentinin adıdır.
- Üçgen tipini bulan kod
  - Kenarlar AL, BL, CL'ye alınır. `CMP AL, BL` / `JE J1`, `CMP AL, CL` / `JE J2`, `CMP BL, CL` / `JE J2` ile karşılaştırılır. Hiçbiri eşit değilse `tip = 3` (çeşitkenar).
  - `J1`'de AL ile CL de eşitse `tip = 1` (eşkenar), değilse `J2`'ye gidilir ve `tip = 2` (ikizkenar) yazılır. Sonunda `SON: RETF` çalışır.
- MASM, LINK ve DOSBox
  - DOSBox'ta önce `mount C C:\` ile disk bağlanır, sonra `C:` ve `cd asm` ile klasöre girilir (ekrandan, 00:20:00).
  - `masm dosya.asm` derler ve OBJ dosyası üretir. Sonda `;` yoksa OBJ, LST ve CRF dosyalarının adını sorar. `;` konursa soru sormadan yalnız OBJ üretir.
  - `link dosya.obj` bağlar ve EXE üretir. `;` yoksa EXE ve MAP dosyalarının adını sorar.
  - Yazım hatasını derleyici satır numarasıyla bildirir (örnekte "15. satırda X diye bir sembol tanımıyorum"). Mantık hatası ise ancak DEBUG'da izlenerek bulunur.
  - Dosya adı kısa olmalı, Türkçe karakter, boşluk ve alt çizgi içermemelidir. Kayıt klasörünün yolunda da Türkçe karakter ve boşluk olmamalıdır.
- Yardımcı dosyalar: LST, CRF ve MAP
  - LST dosyası kaynak kodu, her komutun makine kodu karşılığını ve offsetini, segmentlerin boyutlarını gösterir. Bellek adresine atıf yapan yerlerde adres henüz verilmemiştir. Bu yerler `R` ile işaretlenir.
  - CRF (cross reference) dosyası sembollerin ve yordamların birbirine nasıl bağlandığını tutar.
  - MAP dosyası segmentlerin başlangıç, bitiş ve uzunluklarını verir: DATASG `00000H-00003H`, uzunluk `00004H`; STACKSG `00010H-00027H`, `00018H`; CODESG `00030H-00069H`, `0003AH` (ekrandan, 00:30:00).
- Kod segmentinin boyutu ve EXE dosyasının boyutu
  - Kod segmentinin boyutu LST'deki makine kodu byte'ları sayılarak, komut kümesinden her komutun boyuna bakılarak ya da son komutun offsetinden bulunur. Örnekte son komut `RETF` `0039h` offsetinde, 1 byte'tır. Boyut `3Ah` = 58 byte'tır.
  - 58 byte'lık kod 618 byte'lık EXE dosyası olmuştur. Fark, EXE dosyasının başına eklenen 512 byte'lık başlık (header) bilgisinden gelir. Bu başlıkta programın nasıl yükleneceği ve çalıştırılacağı bilgisi vardır.
- DEBUG komutları
  - `U` (unassemble): kod segmentinin başından itibaren komutları makine kodlarıyla gösterir. `RETF`'ten sonrası bellekte rastgele duran baytlardır, programa ait değildir.
  - `R`: yazmaçları, bayrakları ve sıradaki komutu gösterir. `T` (trace): tek komut çalıştırır. `G` (go): programı sonuna kadar çalıştırır. `D ds:0` (display): data segmentini gösterir. `L` (load): programı yeniden yükler. `Q` (quit): çıkar.
  - DEBUG'da görülen bütün sayılar sonlarında `H` olmasa da onaltılıktır.
- Tek adım izleme gözlemleri
  - Başta `SP = 0018h` (12 word = 24 byte). `PUSH DS` sonrası `SP = 0016h`, `IP` 1 artar (ekrandan, 00:40:00). Yığına her zaman word konduğu için SP 2 azalır.
  - `XOR AX, AX` 2 byte'tır, IP 3 olur, AX sıfırlanır. PUSH bayrakları etkilemez, XOR etkiler: NZ → ZR, PO → PE.
  - `MOV DS, AX` sonrası `D ds:0` ile `0C 11 0C 00` görülür: 12 = `0Ch`, 17 = `11h`, `tip` için ayrılan yerde o anda 0 vardır.
  - DEBUG, `JE` yerine `JZ` gösterir. İkisi aynı komuttur.
  - Sonuç yazılırken iki operand da boyut belirtmediği için DEBUG komutu `MOV BYTE PTR [0003], 02` olarak gösterir.
  - Programı farklı değerlerle (ikizkenar, çeşitkenar, eşkenar) ayrı ayrı derleyip çalıştırarak bütün kolların denenmesi istenir.
- Visual Studio'da satır içi assembly
  - Visual Studio'da C dosyasındaki `__asm` bloğunda yalnız kod kesimi yazılır. Data ve stack segmenti tanımlanamaz, değişkenler C tarafında tanımlanır.
- Örnek 2: byte dizisinin küçükten büyüğe sıralı olup olmadığı
  - Akış diyagramı: `knt = 0`, `i = 0`; `knt == 0 && i < n-1` olduğu sürece `dizi[i] > dizi[i+1]` ise `knt = 1`; `i++`. Döngü bitince `knt == 0` ise `s = 1` (sıralı), değilse `s = 0` (sırasız) (ekrandan, 01:30:00).
  - Sıralı olmadığı anlaşılınca dizinin sonuna kadar gitmemek için `for` yerine `while` yapısı kullanılır.
  - Yazmaçlar: `knt` için BX, `n` için CX, `i` için SI. `n` DW tanımlanır ki CX'e tek komutla alınabilsin. `s` yalnız bir kez yazıldığı için yazmaca alınmaz.
  - Bellekten belleğe karşılaştırma yoktur. `dizi[SI]` önce AL'ye alınır, sonra `dizi[SI+1]` ile karşılaştırılır.
  - Örnekte işaretli koşullu sıçramalar (JGE, JLE) kullanıldı. Soru işaretsiz sayılar dese JAE/JBE kullanılır.
  - `1, 2, 3, 4, 5` için `s = 1`, bir eleman 6 yapılınca `s = 0` bulundu. Kod segmenti `0037h` = 55 byte'tır.
- Örnek 3: yıl sonu notlarına göre başarılı, başarısız ve bütünlemeye kalan sayısı
  - 280 öğrencinin notlarında eşiğin altı başarısızdır. Eşiğin üstündekilerin ortalaması alınır; ortalamanın altında kalanlar bütünlemeye girer, üstündekiler başarılıdır (ekrandan, 02:25:00).
  - Akış diyagramı iki döngüdür: ilkinde kalanlar sayılır ve eşik üstü notlar toplanır; sonra `esikustu = n - kalan`, `ort = topNot / esikustu` hesaplanır; ikinci döngüde başarılılar ve bütünlemeye kalanlar sayılır.
  - Altyazı bu örneğin yazmaç seçimi sırasında biter. Assembly kodu yalnız ekranda görülür (ekrandan, 02:55:00). <!-- BELİRSİZ: kodun anlatımı altyazıda yok -->

## Hocanın Özellikle Vurguladığı Kısımlar

- Beş satırlık başlangıç bloğu
  - Her EXE programında olmak zorundadır. Program bitince bırakılan yere dönebilmek için eski DS ve 0 offseti yığına konur.
- Warning de hatadır
  - Assembly tarafında birkaç durum dışında uyarı ile hata aynı sayılır. Programda uyarı bile kalmamalıdır.
- Kod segmentinin boyutunu bulma
  - LST'den, MAP'ten ya da DEBUG'da son komutun offsetinden bulunur. Komutları tek tek komut kümesinden saymak en yavaş yoldur.
- DEBUG'daki sayılar onaltılıktır
  - SP'nin `0018h`'den `0016h`'ye düşmesi 2 byte'lık bir PUSH'tur.
- Data segmenti ayarlanmadan `D ds:0` anlamsızdır
  - İlk beş satır çalışmadan DS programın verisini göstermez. `G` ile program biter ama DEBUG başka bir DS'de bırakır. Önce `T` ile DS ayarlanır, sonra `G` ve `D ds:0` kullanılır.
- Döngü sayacı CX'te tutulur
  - Programı okuyan kişi CX'i döngü sayacı olarak bekler. Bu yüzden `n` DW tanımlanıp CX'e alınır.
- İki bellek operandı karşılaştırılamaz
  - `CMP dizi[SI], dizi[SI+1]` komut kümesinde yoktur.
- İşaretli ve işaretsiz sıçramalar
  - İşaretli sayılarda greater/less (JG, JL ...), işaretsiz sayılarda above/below (JA, JB ...) kullanılır.
- Yazmaç seçimi
  - Sık kullanılan değer yazmaçta tutulur. Yalnız bir kez yazılan bir değeri yazmaca almak gereksizdir.
- Pratik
  - Önceki programlama derslerinde görülen akış diyagramlarının ve örneklerin hepsi assembly'de baştan sona yazılmalıdır. Hazır kodu okumak yeterli değildir.

## Kısa Tekrar Notları

- EXE programında data, stack ve code segmenti vardır. Stack segmenti `STACK` birleşim tipiyle tanımlanır.
- Başlangıç: `PUSH DS`, `XOR AX,AX`, `PUSH AX`, `MOV AX,datasg`, `MOV DS,AX`.
- Bitiş: `RETF` (FAR yordam). RET yığından 1 word, RETF 2 word çeker.
- Akış: `masm x.asm;` → `link x.obj;` → `debug x.exe`.
- LST: makine kodu ve offsetler. MAP: segment başlangıç, bitiş ve boyları. CRF: çapraz referans.
- EXE dosyası = 512 byte başlık + program. Örnek: 512 + 106 = 618 byte.
- DEBUG: `U`, `R`, `T`, `G`, `D`, `L`, `Q`. Sayılar onaltılık.
- PUSH: SP − 2. POP: SP + 2. PUSH bayrakları etkilemez, XOR etkiler.
- JE = JZ, JNE = JNZ.
- Segment–yazmaç eşleşmesi: CS–IP, DS–SI, DI, BX, SS–SP.
- Bellekten belleğe CMP/MOV yoktur. Biri önce yazmaca alınır.
- İşaretli: JG/JGE/JL/JLE. İşaretsiz: JA/JAE/JB/JBE.

## Detaylı Açıklamalar

Derste bir önceki haftanın üçgen tipi örneği Notepad++'ta yeniden yazıldı ve ilk kez DOSBox içinde derlenip çalıştırıldı. Program `datasg` (a, b, c, tip), `stacksg` (`DW 12 DUP(?)`) ve `codesg` segmentlerinden oluşur. Kod segmentinin başındaki beş satır iki iş yapar. İlk üç satır, program bittiğinde `RETF` ile dönülecek adresi hazırlar. Eski DS değeri segment kısmı, 0 ise offset kısmı olarak yığına konur. Son iki satır programın kendi veri segmentinin adresini DS'ye yükler. `MOV DS, datasg` gibi bir komut olmadığı için değer AX üzerinden taşınır.

Derleme `masm 191120a.asm` ile yapıldı. Sonda `;` olmadığında MASM sırayla OBJ, LST ve CRF dosyalarının adını sordu. Sonuçta "0 Warning Errors, 0 Severe Errors" görüldü. `link 191120a.obj` EXE dosyasını, istenirse MAP dosyasını üretti. MAP dosyasında veri segmenti 4 byte, yığın `18h` = 24 byte (12 word), kod segmenti `3Ah` = 58 byte görüldü. Kod segmentinin boyu LST dosyasındaki offsetlerden de bulunur. `PUSH DS` 1 byte'tır ve 0'dan başlar. `XOR AX,AX` 2 byte'tır ve 1'den başlar. Sıradaki komutlar 3, 4, 7, 9, `0Ch`, `10h` offsetlerinden başlar. Son komut `RETF` `39h` offsetindedir ve 1 byte'tır. Buradan boyut `3Ah` = 3·16 + 10 = 58 byte çıkar. Aynı program diskte 618 byte tutar, çünkü EXE dosyasının başında 512 byte'lık bir başlık vardır. MAP'e göre programın bellek görüntüsü `00000h`–`00069h` arasıdır, yani `6Ah` = 106 byte'tır. 512 + 106 = 618 eder (ara adım eklendi).

Ekrana bir şey yazmayan program doğrudan çalıştırılınca hiçbir şey görülmeden biter. Bu yüzden program DEBUG ile izlenir. `R` komutu başlangıçta `SP = 0018`, `IP = 0000` gösterir. `T` ile `PUSH DS` çalışınca SP `0016`'ya, IP 1'e geçer. `XOR AX,AX` AX'i sıfırlar ve sıfır ile eşlik bayraklarını değiştirir (NZ→ZR, PO→PE). DS ayarlandıktan sonra `D ds:0` veri segmentinde `0C 11 0C 00` gösterir. `CMP AL, BL` eşit olmadığı için `JZ` sıçramaz, IP `16h`'den `18h`'ye geçer. `CMP AL, CL` eşit olduğu için `JZ` `0034h`'ye, yani `J2`'ye sıçrar. Orada `MOV BYTE PTR [0003], 02` çalışır ve veri segmenti `0C 11 0C 02` olur. Sonra kenarlar değiştirilerek ikizkenar, çeşitkenar (3) ve eşkenar (1) durumları `G` ile denendi.

İkinci örnekte bir byte dizisinin küçükten büyüğe sıralı olup olmadığı bulundu. Önce akış diyagramı çizildi, sonra değişkenler yazmaçlara dağıtıldı: kontrol BX, eleman sayısı CX, indis SI. Döngü sayısı `n - 1`'dir, çünkü son elemandan sonra karşılaştırılacak eleman yoktur. Bu yüzden `DEC CX` yapılır. `s` başlangıçta 0 verildiği için yalnız sıralı durumda `MOV s, 1` yazmak yeter. `s` `?` ile tanımlansaydı sırasız kol için ayrıca `MOV s, 0` gerekirdi. Program `1, 2, 3, 4, 5` için `s = 1`, bir eleman 6 yapılınca `s = 0` verdi.

Üçüncü örnekte 280 öğrencinin notlarından başarısız, bütünlemeye kalan ve başarılı öğrenci sayısını bulan programın akış diyagramı çizildi. Assembly kodu altyazının bittiği yerden sonra ekranda yazıldı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
