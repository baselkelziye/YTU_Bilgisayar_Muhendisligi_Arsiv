# Ders 7 Genişletilmiş Notu: Seri İletişim ve 8251 USART

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin planı
- 2. Seri ve paralel iletişim
- 3. Senkron ve asenkron seri iletişim
- 4. Asenkron çerçeve ve baud rate
- 5. Simplex, half duplex ve full duplex
- 6. Veri iletim hızı ve örnek hesaplar
- 7. Hata denetimi: parity, checksum, CRC
- 8. Yazılımsal seri iletişim
- 9. 8251 USART: bacaklar ve yazmaçlara erişim
- 10. 8251'in ilk ayarlanması: mod, kontrol ve durum yazmaçları
- 11. Proteus örneği: terminale sürekli "A" yazmak
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin planı

Bu derste mikroişlemciye bağlanan bir başka çevre birimi olan 8251 entegresi ele alınır. 8251, 8255 gibi 8086'nın adres uzayına yerleştirilen ve özellikle asenkron seri haberleşmede kullanılan bir entegredir. 8251'e geçmeden önce genel kültür niteliğinde temel kavramlar anlatılır: haberleşmenin iki yöntemi (paralel ve seri), seri haberleşmenin iki türü (senkron ve asenkron), asenkron çerçeve yapısı, baud rate ve hata denetimi. Hocanın belirttiği gibi dersin asıl odağı seri haberleşmenin asenkron türüdür; senkron iletişim yalnız bilgi olarak anlatılır.

## 2. Seri ve paralel iletişim

Slaytta veri iletimi (data transmission) önce paralel ve seri olarak ikiye, seri iletişim de senkron ve asenkron olarak ikiye ayrılır (ekrandan, 00:15:00).

Seri iletişimde 8 bitlik ya da 16 bitlik bir veri tek bir hat üzerinden, bitler sırayla gönderilerek (stream edilerek) karşı tarafa ulaştırılır. Bir baytlık veri bu yüzden en az 8 çevrimde gider. Tek hat kullanıldığı için daha az kablo ve daha az donanım gerekir; bu da seri iletişimi ucuz yapar. Buna karşılık yavaştır.

Paralel iletişimde 8 bitlik verinin bitleri aynı anda, ayrı hatlardan gönderilir; alıcı da 8 biti birden okur. Teorik olarak tek bir saat çevriminde bütün bayt gönderilebildiği için daha hızlıdır. Ancak 8 ayrı veri yolu tasarlamak, bu hatlardaki elektriksel sinyallerin birbirini etkilemesini yönetmek gerekir; devre daha karmaşık ve pahalıdır. Uzun mesafede 8 ayrı sinyali aynı anda doğru göndermek zorlaştığı ve kablo maliyeti arttığı için paralel hatlar genelde kısa mesafeler için tasarlanır.

Hoca güncel bir örnek verdi: sabit diskler eskiden anakarta paralel IDE kablolarıyla bağlanırdı. Bu yöntem pahalıydı ve gürültüden etkileniyordu. Bugün sabit diskler seri SATA arayüzüyle bağlanır. Maliyet, gürültüden az etkilenme ve daha basit devre tasarımı nedeniyle günümüzde genelde seri iletişim tercih edilir.

## 3. Senkron ve asenkron seri iletişim

### 3.1 Senkron iletişim

Senkron iletişimde alıcı (receiver) ve verici (transmitter) aynı saat darbesiyle (clock pulse) tetiklenir. Slayta göre gönderici ve alıcı senkronize olmak zorundadır; bu donanımda faz kilitlemeli döngülerle (PLL) yapılır. Veri bloklar halinde gönderilebilir, asenkron iletime göre ek yükü (overhead) azdır ve daha verimlidir, ama pahalıdır (ekrandan, 00:20:00).

Avantajı şudur: paketin ne zaman gönderileceği ve alıcının ne zaman alacağı aynı saat darbesine bağlı olduğundan kontrol çok daha kolaydır. Dezavantajı, fazladan bir ortak saat yolu, yani ortak senkronizasyonu sağlayan ek bir sinyal hattı tasarlama zorunluluğudur.

Slayttaki senkron iletişim şemasında iki sistem arasında dört hat vardır: veri gönderme (transmit data), veri alma (receive data), saat (clk) ve ortak toprak (signal common) (ekrandan, 00:25:00). Aynı slaytta senkron çerçeve örnekleri de yer alır:

- BISYNC: her veri bloğunun başında senkron karakterleri vardır. Çerçeve SYN, SYN, STX, veri alanı, ETX, BCC, PAD alanlarından oluşur. Blok verisi 100 bayt ya da daha büyük olabilir; BCC hata denetimi yapar.
- Serial Data Link Control (SDLC): IBM tarafından bilgisayar ağları (Token Ring) için geliştirilmiştir. Çerçeve 01111110 başlangıç bayrağı, 8 bitlik adres alanı, 8 bitlik kontrol alanı, bilgi alanı, 16 bitlik çerçeve denetimi ve 01111110 bitiş bayrağından oluşur.

Hoca bu çerçevelere ayrıntılı girmedi; senkron iletişimin daha pahalı ama hatalara karşı daha sağlam (robust) bir yöntem olduğunu bilmenin yeterli olduğunu söyledi.

### 3.2 Asenkron iletişim

Asenkron iletişimde ortak bir saat yoktur. Bu yüzden "belli bir T anında gönderdim, alıcı da aynı T anında almaya başladı" denemez. Bunun yerine her paketin başına ve sonuna, paketin başladığını ve bittiğini bildiren ek bitler (start ve stop bitleri) konur. Böylece ayrı bir senkronizasyon modülüne gerek kalmaz; yalnız start ve stop bitlerinin alıcı tarafından doğru algılanması gerekir. Slayta göre her bayt iletim için kodlanır (start ve stop bitleri) ve gönderici ile alıcının senkronize olmasına gerek yoktur (ekrandan, 00:20:00).

Senkron sistemde bütün veri akışının başında ve sonunda başlangıç ve bitiş sinyalleri vardır, ama her alt paketin (her baytın) başına ve sonuna ayrıca bit koymak gerekmez. Asenkron sistemde ise her paketin başına ve sonuna ek bitler konur; akış böylece alt akışlara bölünür.

Asenkron iletimin ek bir özelliği, hata denetimi için parity bitlerinin de eklenebilmesidir. Bu durumda 8 bitlik veri için gönderilen paket 10, 11, hatta 12 bite çıkar. Asıl verinin dışında başka bitlerle de hattın meşgul edilmesi asenkronun dezavantajıdır; buna karşılık saat hattının maliyeti yoktur.

Asenkron tasarımda gönderen ve alan iki taraf arasında bir gönderim hattı, bir alım hattı ve ortak toprak (GND) hattı bulunur. Hoca burada ortak hattın saat değil, toprak olduğunu özellikle belirtti. Senkron tasarımda bunlara ek olarak iki sistemin aynı saatte çalışmasını sağlayan bir hat daha gerekir.

## 4. Asenkron çerçeve ve baud rate

### 4.1 Çerçeve yapısı

Slayttaki ilkeler şunlardır (ekrandan, 00:30:00):

- Veri bitler halinde gönderilir.
- Alıcı taraf iletişimin başladığını ve bittiğini baştaki ve sondaki START ve STOP bitleriyle anlar.
- Hat boştayken lojik 1 değerindedir.

Hat boştayken (idle) 1'dedir. Verici ilk 0 bitini gönderdiğinde alıcı bunun start biti olduğunu ve bir paketin geldiğini anlar. Ardından veri bitleri gelir; ilk gelen bit en düşük anlamlı bittir (LSB). Slayttaki zamanlama şemasında start bitinden sonra gelen 8 veri biti sırasıyla şöyledir (ekrandan, 00:30:00):

```text
idle(1) | start(0) | 1 1 0 1 1 1 1 0 | stop(1) stop(1)
```

Veri bittikten sonra hat yeniden 1'e çekilir. Bu örnekte iki stop biti tanımlıdır. Stop biti 1 bit, 1,5 bit ya da 2 bit olarak tanımlanabilir; hoca bunları slayta el yazısıyla ekledi. İki stop bitli bir sistemde verici iki bit süresi boyunca 1 gönderdikten sonra alıcı yeni veri alabileceğini anlar.

### 4.2 Baud rate

Baud rate, seri iletişim hattında saniyede kaç bit gönderildiğini söyleyen hız parametresidir. Örneğin 9600 baud, saniyede 9600 bitin karşıya aktarılması demektir. Bir bitin süresi $1/9600$ saniyedir:

$$T_{bit} = \frac{1}{9600}\ \text{s} \approx 104\ \mu s$$

Bir start ve iki stop bitiyle haberleşen bir sistemde bir paket $1 + 8 + 2 = 11$ bittir. Her bit, 104 µs boyunca hatta tutulmalıdır. Önce start biti için hat en az bir bit süresi boyunca 0'da tutulur, sonra veri bitleri için $8 \times 104\ \mu s$ beklenir.

> **Ders sonrası not:** Hoca ve slayttaki el yazısı bit süresini "104 milisaniye" (104 msn) olarak verdi (ekrandan, 00:30:00). Doğrusu $1/9600\ \text{s} \approx 104{,}2\ \mu s$, yani mikrosaniyedir. Python ile kontrol edildi.

Hoca bunun neden önemli olduğunu 8251 ve yazılımsal gönderimle ilişkilendirdi: yazılımla seri veri gönderirken her bitten sonra bir `DELAY` çağrısı yapılır. Bu gecikme, özellikle ilk 0'ın (start bitinin) alıcı tarafından yakalanabilmesi için gereklidir. Alıcı, hattın 0'a düştüğü noktayı 9600 baud'a karşılık gelen süre boyunca göremezse start bitini algılayamaz. Bu durumda bir sonraki paketin start biti yakalanabilir ve paketler birbirine karışır. Her paket bir çerçevedir (frame); çerçevenin bu şekilde kaymasına framing error denir. Hoca burada, daha önceki bir derste görülen görev çevrimi (duty cycle) %66 olan sinyal örneğindeki gecikmeye de atıf yaptı.

## 5. Simplex, half duplex ve full duplex

Seri iletişim hattında verinin yönüne göre üç yapı vardır (ekrandan, 00:35:00):

- **Simplex:** tek yönlüdür. Bir verici ve bir alıcı vardır; verici hiçbir zaman alıcı olarak çalışmaz. Verici gönderir, alıcı alır; alıcı "veriyi aldım" bilgisini bile geri göndermez.
- **Half duplex:** iki yönlüdür, ama verici bir T anında gönderiyorsa aynı anda veri alamaz. T anında gönderen taraf, başka bir anda (T+2, T+5 gibi) alıcı olabilir.
- **Full duplex:** aynı T anında hem gönderim hem alım yapılır.

Hoca güncel hayattan örnek istedi.

**Soru:** Simplex için fare (mouse) örnek verilebilir mi?
**Cevap:** Tam olmaz. Fare oynatılınca ekranda bir hareket oluşur, yani bir yönde veri gider; ama sistem de farenin nerede olduğu bilgisini kullanır. Kısmen kabul edilebilir, ama simplex için en iyi örnek karasal televizyon ve radyo yayınlarıdır. Burada isteğe bağlı yayınlar (Netflix gibi) değil, izleyicinin müdahale edemediği eski tip karasal yayınlar kastedilir.

Half duplex için sık verilen örnek telsizdir: düğmeye basıldığında ses karşıya gider ama karşı taraf duyulmaz; düğme bırakılınca karşı taraf konuşabilir ve duyulur. Full duplex için örnek cep telefonudur: aynı anda hem konuşulur hem duyulur.

## 6. Veri iletim hızı ve örnek hesaplar

### 6.1 Baud rate ve veri iletim hızı

İletişimde iki performans ölçüsü vardır. Birincisi baud rate'tir (9600 gibi): saniyede aktarılan bit sayısıdır ve start, stop, parity gibi denetim bitlerini de kapsar. Örneğin 1 start biti (0), 2 stop biti (1) ve 1 parity biti tanımlanmış, 8 bitlik veri taşıyan bir pakette toplam $1 + 8 + 2 + 1 = 12$ bit vardır. 9600 baud dendiğinde bu 12 bitin hepsi sayılır; baud rate yalnız 8 bitlik veriyi kastetmez.

İkincisi veri iletim hızıdır (data transmission rate). Bu, yalnız veri bitlerinin karşıya gitme hızıdır; start, stop ve parity bitleri çıkarıldığında kalan hızdır.

### 6.2 Bit süresinden bit ve karakter hızı

Slayttaki ilk örnek (ekrandan, 00:40:00): bit süresi 3,33 ms ise (1 start, 8 veri, 2 stop) bit hızı ve karakter hızı nedir?

- Bit hızı: $1 / 3{,}33\ \text{ms} \approx 300$ bit/s.
- Bir karakter $1 + 8 + 2 = 11$ bittir: $11 \times 3{,}33\ \text{ms} = 36{,}63\ \text{ms}$.
- Karakter hızı: $1 / 36{,}63\ \text{ms} \approx 27{,}3$ karakter/s.

Hoca, baud rate belirtilirken bütün paketin (karakterin) hesaba katılması gerektiğini tekrarladı.

### 6.3 Modem ile 1 MB dosya gönderimi

Modemler telefon şebekesi üzerinden genellikle 9600, 14400, 28800 ya da 56K bps hızında veri iletir. Hoca, eskiden telefon hattına bağlanan ve en fazla 56K hıza çıkan yavaş modemleri hatırlattı. Slayttaki soru (ekrandan, 00:40:00): 1 MB'lık bir dosya modem üzerinden başka bir bilgisayara gönderilecektir; çerçeve 1 start, 7 veri, 1 parity, 1 stop bitinden oluşur. İletim süresi nedir?

- Çerçeve uzunluğu: $1 + 7 + 1 + 1 = 10$ bit.
- Toplam bit: $1048576 \times 10 = 10485760$ bit.
- 9600 bps: $10485760 / 9600 \approx 1092\ \text{s} = 18$ dakika 12 saniye.
- 28800 bps: $10485760 / 28800 \approx 364\ \text{s} = 6$ dakika 4 saniye.

Hoca 10 ile çarpmanın nedenini şöyle açıkladı: veri 7 bittir, ama asenkron iletişimde start ve stop bitleri, bu örnekte ayrıca parity biti de gönderilir. Yani dosyadaki her karakter hatta 8 bit değil 10 bit olarak gider. Elde 50 paket varsa ve her biri 10 bitse toplam 500 bit vardır; aynı mantıkla bit sayısı bulunur ve bit/s cinsinden hıza bölünerek süre elde edilir.

**Soru:** Daha doğrusu, 1 MB'lık dosyadaki her 7 bitlik veri için 3 bit ekleniyor, bu yüzden mi 10 ile çarpıyoruz?
**Cevap:** Evet. Her 7 bitlik verinin 3 ek biti vardır; 1 MB'lık dosyada çok sayıda 7 bitlik veri olduğundan, eklenen bitlerle her biri 10 bit olur ve $10 \times 1\ \text{MB}$ bütün bitleri verir.

## 7. Hata denetimi: parity, checksum, CRC

### 7.1 Parity biti

Parity biti, gönderilen verinin içindeki 1'lerin sayısıyla ilgili bir denetim bitidir. Seri iletişimde önemlidir: örneğin start biti algılandı ama ardından çok kısa süreli bir 0 geldi ve bu 0, 9600 baud için gereken süre boyunca hatta kalmadığı için alıcı tarafından 1 olarak algılandı. Alıcının bu tür bir hatayı fark edebilmesi için parity kullanılır.

Hoca, çerçeveye bir parity biti eklenmiş haliyle örnek verdi. Taraflar çift parity (even parity) üzerinde anlaşmış olsun. Verici, parity biti alanına verinin 1 sayısını çift yapacak değeri yazar:

- Veride 6 tane 1 varsa veri zaten çifttir; parity biti 0 yazılır.
- Veride 5 tane 1 olsaydı parity biti 1 yazılırdı; toplam 6 olur.

Alıcı önce parity bitine bakar. Çift parity anlaşmasında parity biti 0 ise verinin çift sayıda 1 içermesi, 1 ise tek sayıda 1 içermesi gerekir. Örneğin veride 6 tane 1 varken parity biti 1 geldiyse alıcı hatalı veri aldığına karar verir ve veri yeniden istenir.

Tek parity (odd parity) bunun tersidir: verici toplam 1 sayısını tek yapar. Örnekteki 6 tane 1 içeren veri için tek parity biti 1 olur. Alıcı tek parity ile gelen pakette parity bitini 1 görürse verinin çift sayıda 1 içermesi gerektiğini anlar.

> **Hocanın vurgusu:** Parity yalnız hata tespiti içindir. Hatanın olup olmadığını söyler; hatanın nerede olduğunu söylemez ve hatayı düzeltmez.

8251'de parity bir ayardır; gerekirse açılır, gerekirse kapatılır.

### 7.2 Diğer yöntemler

Slaytta üç teknik vardır (ekrandan, 00:50:00):

- **Parity check:** even parity'de 1'lerin sayısı tekse D7 = 1 yapılır ve çift sayıda 1 gönderilir; odd parity'de 1'lerin sayısı çiftse D7 = 1 yapılır ve tek sayıda 1 gönderilir.
- **Check sum:** blok veri için kullanılır. Bütün baytların eldesiz toplamı ve ikiye tümleyeni alınır; toplam sonuç sıfır olmalıdır. Hoca bu yönteme ayrıntılı girmedi.
- **Cyclic Redundancy Code (CRC):** senkron iletişimde kullanılır. Veri akışı, sabit bir polinoma bölünen döngüsel bir polinom gibi temsil edilir; kalan, hata denetim bitleri olarak gönderilir. Hoca bunun ağ derslerinde de görülebileceğini söyledi.

İlk ikisi hatanın varlığını denetler. Hoca CRC'nin hatanın hangi bitte olduğunu da söyleyebilen bir mekanizma olduğunu belirtti ve ayrıntıya girmedi.

> **Ek bilgi (derste anlatılmadı):** CRC'nin asıl görevi hata tespitidir ve özellikle ardışık bit hatalarını (burst error) yakalamada güçlüdür. Hatanın yerini bulup düzeltmek için genellikle Hamming gibi hata düzelten kodlar kullanılır; CRC ile hata düzeltme büyük olasılıkla yalnız özel durumlarda yapılır.

## 8. Yazılımsal seri iletişim

### 8.1 Problem

Hoca seri iletişimin entegre olmadan, yazılımla nasıl yapılabileceğini tartışmaya açtı. 8086'ya bir 8255 bağlandığını ve bir portun en düşük anlamlı bitinden (D0) seri veri gönderileceğini düşünelim. (Hoca önce "8251'in D0 portu" dedi, sonra 8255 olarak düzeltti.) 8255'in Port A, Port B ve Port C olmak üzere üç portu vardır ve her biri 8 bittir.

8 bitlik veriyi tek tek, D0 üzerinden göndermek sorun değildir. Sorun, asenkron iletişimde veriye en az 1 start ve 1 stop biti eklenmesi gerektiğidir. Yani 10 bit gönderilmelidir, ama AL 8 bittir. Start ve stop bitleri 8 bitlik AL'ye nasıl eklenecektir?

**Soru:** İlk 8 biti gönderip sonra kalan 2 biti sırayla mı göndereceğiz?
**Cevap:** Sırayla gönderim için bir sayaç gerekir, bu doğru. Ama asıl soru, AL'nin içeriğine start ve stop bitlerinin nasıl ekleneceğidir. Bunun için elde bayrağı (CF) ve eldeli döndürme komutları kullanılır: `RCL` (rotate through carry left, sola döndür) ve `RCR` (rotate through carry right, sağa döndür). (Hoca önce yönleri karıştırdı, sonra düzeltti.)

### 8.2 Gönderme kodu

Slayttaki kod (ekrandan, 00:55:00). Gönderilecek karakter AL'de gelir; seri veri `DPORT` portunun bit 0'ından çıkar. Bit hızını `DELAY` yordamı belirler. AL, CX ve bayraklar bozulur.

```asm
;Function: Serial data transmitter. DELAY
;          procedure determines data rate.
;Inputs:   Character to be transmitted assumed
;          passed in AL.
;Ouputs:   Serial data on bit 0 of DPORT.
;Destroys: AL,CX,flags.

        EXTRN   DELAY:NEAR
DPORT   EQU     00H

CODE    SEGMENT
        ASSUME  CS:CODE

FIG10_3 PROC    NEAR
        MOV     CX,10       ;10 bits/char
        CLC                 ;Start bit
        RCL     AL,1        ;Move to position 0
TRANS:  OUT     DPORT,AL    ;Transmit bit
        CALL    DELAY       ;Wait
        RCR     AL,1        ;Next bit
        STC                 ;Stop bit
        LOOP    TRANS       ;Do 10 times
        RET
FIG10_3 ENDP
CODE    ENDS
        END
```

Slayttaki donanım şemasında D0 hattı bir yandan D tipi flip-flop'un D girişine gider (çıkışı "Serial out", saat girişi OUT0̅ sinyali), bir yandan da IN0̅ ile etkinleşen üç durumlu bir tampon üzerinden "Serial in" girişinden okunur.

Kodun adım adım çalışması (hocanın anlatımı):

1. `MOV CX,10`: çerçeve 8 veri, 1 start ve 1 stop olmak üzere 10 bittir. CX sayaçtır ve 10'dan geriye sayılır.
2. `CLC`: elde 0 yapılır. Hat boşta 1'dir; veri gönderileceği zaman 0'a çekilir, bu 0 start bitidir.
3. `RCL AL,1`: AL elde dahil bir kez sola döndürülür. CF'deki 0, AL'nin bit 0'ına (A0) gelir; AL'nin bit 7'si (A7) CF'ye gider. Veri kaybı yoktur.
4. `TRANS: OUT DPORT,AL`: bit 0, yani 0 olan start biti porta yazılır. Asenkron iletişim başlar.
5. `CALL DELAY`: bit süresi kadar beklenir (9600 baud için yaklaşık 104 µs). Hoca burayı özellikle vurguladı: bu gecikme atılmazsa alıcı start bitini algılayamaz.
6. `RCR AL,1`: AL eldeyle sağa döndürülür. İlk turda CF'deki A7 geri yerine gelir, AL eski haline döner.
7. `STC`: elde 1 yapılır. Bu 1, sonunda stop biti olarak kullanılacaktır.
8. `LOOP TRANS`: CX azaltılır, sıfır değilse başa dönülür. Sonraki her turda `OUT` sıradaki veri bitini gönderir; `RCR` bir sonraki biti bit 0'a getirirken soldan CF'deki 1'i içeri alır.

10. turda bit 0'a CF'den gelen 1 ulaşmıştır; bu 1 gönderilerek stop biti oluşturulur. Hoca örnek olarak 8 bitlik bir veriyi idle, start, veri ve stop bitleriyle tahtada çizdi (ekrandan, 01:00:00).

> **Ek bilgi (derste anlatılmadı):** Bit sırasını python ile simüle edince gönderilen 10 bit şöyledir: önce 0 (start), sonra AL'nin bit 0'dan bit 7'ye kadar bitleri (LSB önce), en sonda 1 (stop). Her `RCR` soldan 1 aldığı için döngü daha uzun sürseydi ek stop bitleri de 1 olarak çıkardı.

### 8.3 Akış diyagramları

Gönderme akışı: önce karakter bit sayacı ayarlanır (veri, start, stop ve gerekirse parity ile bir karakterin kaç bit olduğu; önceki örnekte 10). Sonra elde sıfırlanıp döndürme ile start biti A0'a alınır ve gönderilir, bir süre beklenir. Tekrar döndürülerek akümülatör eski haline gelir. Bitler sırayla D0'a gönderilir, her seferde beklenir ve döndürülür. Son bit gönderildiyse süreç biter.

Alma akışı: port okunur. Başlangıç biti (0) yoksa port okunmaya devam edilir. 0 görülürse bir süre beklenir ve hâlâ 0 olup olmadığına bakılır; değilse port okumaya dönülür. Start biti doğrulanınca bit sayacına göre veri bitleri tek tek alınır ve stop bitiyle okuma bitirilir.

## 9. 8251 USART: bacaklar ve yazmaçlara erişim

### 9.1 Genel tanım

8251 bir USART'tır: universal synchronous/asynchronous receiver/transmitter, yani evrensel senkron/asenkron alıcı-verici (ekrandan, 01:05:00). 8255 gibi bir çevre birimidir ve 8086'nın adres uzayına yerleştirilir. Hoca, dersin ilgi alanının asenkron kullanım olduğunu ve senkron kısımla ilgilenilmeyeceğini birkaç kez tekrarladı.

### 9.2 Bacak bağlantıları

Slayttaki şemada sol tarafta 8086'nın adres, veri ve kontrol yolları, sağ tarafta 8251A'nın bacakları vardır (ekrandan, 01:15:00). 8251 8 bitlik bir entegredir; D7-D0 veri hattı (isteğe bağlı bir 8286 tamponu üzerinden) veri yoluna bağlanır.

**C/D̅ ucu.** C kontrol, D veri anlamına gelir. 8255'te A0 ve A1 olmak üzere iki adres ucu vardı; bunlarla Port A, Port B, Port C ve kontrol kelimesi seçiliyordu. İki uç $2^2 = 4$ baytlık adres alanı demekti; örneğin Port A 200H, Port B 202H, Port C 204H, kontrol kelimesi 206H gibi çift adreslere yerleşebiliyordu. 8251'de ise tek bir uç vardır: C/D̅ = 1 iken kontrol (ve durum), C/D̅ = 0 iken veri seçilir. Bu yüzden 8251, $2^1 = 2$ baytlık adres alanına yerleşir. Şemada C/D̅ ucu A0'a bağlıdır; çift adreslere yerleştirmek için A1'e bağlanır ve adresler buna göre değişir.

**CS̅ (chip select).** 8255'te olduğu gibi entegreyi ilgili adrese yerleştirmek için kullanılır; adres çözme devresinin çıkışına bağlanır.

**RD̅ ve WR̅.** Okuma ve yazma sinyalleridir. C/D̅ ile birlikte hangi iç yazmaca erişildiğini belirler:

| CS̅ | C/D̅ | RD̅ | WR̅ | İşlem |
|----|-----|----|----|-------|
| 1 | x | x | x | Entegre çalışmaz |
| 0 | x | 1 | 1 | İşlem yok |
| 0 | 1 | 0 | 1 | Durum yazmacı CPU'ya okunur (`IN`) |
| 0 | 1 | 1 | 0 | Mod, kontrol ya da senkron karakter yazmacına yazılır (`OUT`) |
| 0 | 0 | 0 | 1 | Alınan seri veri CPU'ya okunur (alıcı tamponu) |
| 0 | 0 | 1 | 0 | CPU'daki veri seri çıkışa gönderilir (verici tamponu) |

Hoca, C seçilip yazma yapıldığında bir akış diyagramına göre sırayla mod yazmacına, kontrol yazmacına ya da senkronizasyon yazmacına erişildiğini, bu yazmaçların belli bir sırayla programlandığını vurguladı. D seçilip okuma yapıldığında seri girişteki (RxD) veri alıcı kaydırma yazmacından alınır ve mikroişlemciye RxRDY bildirilir. D seçilip yazma yapıldığında D7-D0'daki veri seri çıkışa (TxD) gönderilir ve iletim bitince TxRDY oluşur.

**İç yazmaçlar.** Şemada mod yazmacı, senkron karakter 1, senkron karakter 2, kontrol yazmacı, alıcı kaydırma yazmacı, veri giriş ve veri çıkış tamponları, verici kaydırma yazmacı ve durum yazmacı vardır (ekrandan, 01:20:00).

**RxC̅ ve TxC̅.** Alma ve gönderme saatleridir. Hoca bunların senkron iletişimdeki ortak saatle karıştırılmaması gerektiğini söyledi: bunlar verinin yazılma ve okunma hızını belirleyen saatlerdir. Buraya bağlanan saat, mod yazmacındaki faktörle (1, 1/16, 1/64) baud hızını ayarlamak için kullanılır. Hoca slayta mod yazmacının yanına "1/64" ve saat uçlarının yanına "Baud Rate 9600" yazdı (ekrandan, 01:25:00).

**CLK.** Entegrenin iç zamanlaması içindir. Slayttaki açıklamaya göre bu frekans alıcı ya da vericinin veri bit hızının en az 30 katı olmalıdır (ekrandan, 01:15:00). Hoca bunun, ikinci haftada anlatılan 8086 saat üreteci entegresine bağlanabileceğini hatırlattı.

**TxRDY ve RxRDY.** Hoca bunları çok önemli iki uç olarak işaretledi. Ayarlar yapılıp veri seçildikten ve veri yazıldıktan sonra, veri seri porta aktarılınca TxRDY oluşur; yeni veri gönderilebilir. Alım tarafında veri okunup tampondan veri yoluna geçince RxRDY oluşur. Bunlar fiziksel uçtur (şemada kesme isteği girişlerine, IRn ve IR(n+1), bağlıdır), ayrıca durum yazmacından da okunur. Hoca bunu 8255 mod 1'deki durum okumasına benzetti.

**RESET.** Fiziksel bir uçtur; ayrıca kontrol yazmacında da bir reset biti vardır. 8251 kullanılmadan önce mutlaka resetlenmelidir; böylece durum yazmacındaki hata bitleri ve önceki durumdan kalan bilgiler temizlenir.

Modem kontrol uçları (DSR̅, DTR̅, CTS̅, RTS̅) ve SYNDET derste işlenmedi; hoca bunları şemada çizdi.

> **Hocanın vurgusu:** RxRDY ve TxRDY önemli iki uçtur. RD̅ ve WR̅, durum yazmacına mı yoksa kontrol yazmacına mı erişildiğini belirleyen önemli uçlardır. CS̅ adres çözme kısmıdır. C/D̅ çok önemlidir. RxC̅ ve TxC̅ baud hızını ayarlamayı sağladığı için önemlidir.

## 10. 8251'in ilk ayarlanması: mod, kontrol ve durum yazmaçları

### 10.1 Akış diyagramı

Slayttaki "8251 İlk Ayarlama" akışı şöyledir (ekrandan, 01:30:00):

```text
Reset operation
  -> Put output in mode register
  -> Asynchronous?
       F -> Put output in sync character 1
            -> Two sync characters? T -> Put output in sync character 2
       T -> (senkron kısım atlanır)
  -> A0 = 1 ?
       F -> Put output in data-out buffer reg. -> (A0 = 1 ? sorusuna dön)
       T -> Reset ?
              T -> Reset operation (başa dön)
              F -> Put output in control reg. -> (A0 = 1 ? sorusuna dön)
```

CS̅ = 0 iken yazma yapılır ve C/D̅ = 1 olduğu için ilk gönderilen bayt mod yazmacına gider. Mod yazmacında asenkron ya da senkron seçilir. Senkron seçilirse senkron karakter yazmaçlarına gidilir; hoca bu kısmı slaytta üstünü çizerek atladı (senkron iletişim).

Asenkron seçildikten sonra A0'ın (yani C/D̅'nin) hâlâ 1 olup olmadığına bakılır, yani kontrol hâlâ seçili mi diye sorulur. 1 ise yazılan bayt kontrol yazmacına gider. Burada yazılımsal reset yapılır ve akış başa döner; mod yeniden seçilir. Reset yapıldıktan sonraki kontrol yazmacı yazımıyla ayarlar tamamlanır. C/D̅ = 0 olduğunda ise veri porta yazılır ya da porttan okunur.

> **Hocanın vurgusu:** Yazılımsal reset çok önemlidir. Resetlenmezse 8251'de önceki durumdan kalan veriler (hata bitleri) kalır.

### 10.2 Mod yazmacı

Mod yazmacı ilk yazılan yazmaçtır; asenkron ya da senkron seçimi burada yapılır. Hoca yalnız asenkron kısmı anlattı. Bit alanları (kodun üzerindeki el yazısı açıklamalar ekrandan, 01:45:00; bit anlamları anlatımdan):

| Bitler | Alan | Değerler |
|--------|------|----------|
| D1 D0 | Baud faktörü | 00 senkron, 01 asenkron ×1, 10 asenkron ×16, 11 asenkron ×64 |
| D3 D2 | Karakter (veri) uzunluğu | 00 → 5 bit, 01 → 6 bit, 10 → 7 bit, 11 → 8 bit |
| D5 D4 | Parity | parity kullanılıp kullanılmayacağı ve türü (çift/tek) |
| D7 D6 | Stop biti sayısı | 01 → 1, 10 → 1,5, 11 → 2 stop biti |

<!-- BELİRSİZ: Mod yazmacı bit düzeni slaytının karesi yok. D5 D4 alanında hangi bitin parity etkinleştirme, hangisinin parity türü olduğu altyazıdan net çıkmıyor. -->

> **Ders sonrası not:** Hoca stop bit alanında 00 için "hiç stop bitinin olmadığı" durum dedi. 8251 veri sayfasında bu değer büyük olasılıkla geçersiz (tanımsız) olarak verilir; asenkron çerçevede en az bir stop biti bulunur.

Start biti her zaman bir tanedir; hattın 0'a düştüğü noktayı belirler. Stop biti sayısı bekleme süresini değiştirir: 9600 baud'da 2 stop biti hattın yaklaşık 208, 1,5 stop biti yaklaşık 156 birim süre 1'de kalması demektir. Hoca burada da milisaniye dedi; doğrusu mikrosaniyedir ($1{,}5/9600\ \text{s} \approx 156\ \mu s$, $2/9600\ \text{s} \approx 208\ \mu s$).

**Baud faktörü.** Faktör 01 seçilirse RxC̅/TxC̅'ye bağlanan saat doğrudan kullanılır; 9600 Hz saatle 9600 baud elde edilir. 10 seçilirse bu hızın 1/16'sı, 11 seçilirse 1/64'ü kullanılır.

### 10.3 Kontrol yazmacı

Mod yazmacından sonra kontrol yazmacı yazılır. Bitler soldan sağa (D7'den D0'a) şöyledir (ekrandan, 01:35:00):

| Bit | Ad | Anlam (bit 1 iken) |
|-----|----|--------------------|
| D7 | EH | Hunt moduna gir |
| D6 | IR | İç reset (indicates internal reset) |
| D5 | RTS | RTS̅ çıkışını etkin yapar |
| D4 | ER | Durumdaki üç hata bitini siler |
| D3 | SBRK | TxD'yi 0'a zorlayarak break gönderir |
| D2 | RxE | Alıcı etkin |
| D1 | DTR | DTR̅ çıkışını 0'a zorlar |
| D0 | TxEN | Verici etkin |

Slayttaki nota göre bütün durumlarda işlem bit 1 yapılınca gerçekleşir. Hoca EH, SBRK ve DTR'nin üstünü çizdi, IR'yi daire içine aldı, RxE ve TxEN'in üstüne 1 yazdı. Derste önemli olan, IR ile entegrenin sıfırlanması, ER ile durum yazmacındaki hata bitlerinin silinmesi, RxE ve TxEN ile alıcı ve vericinin etkinleştirilmesidir.

### 10.4 Durum yazmacı

C/D̅ = 1 iken okuma yapılırsa durum yazmacı okunur. Bu yazmaç özellikle TxRDY ve RxRDY için okunur: "veri gönderildi, yeni veri gönderebilirsin" ve "veri alındı, yeni veri okunabilir" bilgileri buradan alınır. Durum yazmacında ayrıca şu hata bitleri vardır:

- Parity error: mod yazmacında parity belirlendiyse, alınan veride parity hatası olup olmadığını gösterir.
- Overrun error: çerçeveler arasında çakışma olup olmadığını gösterir.
- Framing error: çerçeve hatasını gösterir.

Bu hata bitleri kontrol yazmacıyla silinmezse kalır; bu yüzden mod yazmacından sonra kontrol yazmacında reset ve hata silme yapılmalıdır.

> **Ek bilgi (derste anlatılmadı):** Overrun error, büyük olasılıkla alıcı tamponundaki karakter CPU tarafından okunmadan yeni bir karakterin gelip öncekinin üzerine yazılması durumunu gösterir. Framing error ise geçerli bir stop biti görülmediğinde oluşur.

Akışın özeti: C/D̅ = 1 yapılıp `OUT` ile önce mod yazmacından asenkron seçilir; sonra 8251 resetlenir; sonra mod yazmacı yeniden yazılır ve bu kez parity, veri uzunluğu ve stop biti gibi bilgiler verilir; ardından kontrol yazmacında TxEN/RxE etkinleştirilir; son olarak durum yazmacı denetlenir.

## 11. Proteus örneği: terminale sürekli "A" yazmak

### 11.1 Devre

Proteus'taki devrede (ekrandan, 01:40:00) 8251A'nın CS̅ ucu, 4'e 16 kod çözücü (74HC154) ile kurulan adres çözme devresine bağlıdır. RD̅ ve WR̅ sinyalleri RD̅ ve WR̅ uçlarına, C/D̅ ucu ise A1 adres bitine bağlanmıştır. RxC̅ ve TxC̅ bir saat kaynağına (9600 Hz) bağlıdır. TxD ve RxD uçları sanal terminalin (Virtual Terminal) RXD ve TXD girişlerine gider. Sanal terminal, Windows'taki HyperTerminal benzeri bir terminal ekranıdır; Proteus'ta bileşen modundan sürüklenip bırakılır, çift tıklanarak ayarları (baud, veri biti, stop biti) yapılır.

Adresler kodda 20AH ve 208H'dir. Hoca 20AH'yi ikilik olarak `0010 0000 1010` diye yazdı. C/D̅ = A1 olduğundan:

- 20AH = `0010 0000 1010`: A1 = 1 → kontrol/durum (C).
- 208H = `0010 0000 1000`: A1 = 0 → veri (D).

8251 böylece çift adreslere yerleşmiştir (python ile kontrol edildi). 20AH'ye yazmak mod ya da kontrol yazmacına, 20AH'den okumak durum yazmacına, 208H'ye yazmak veri gönderimine karşılık gelir.

Program çalıştırıldığında terminal ekranına durmadan "A" yazılır. Buradaki incelik, her "A"nın ancak öncekinin gönderildiği bilgisi geldikten sonra gönderilmesidir.

### 11.2 Kod

Kodun üst kısmında yürütülebilir program için yığın ve veri kesimi tanımları vardır. Ekranda görünen kısım (ekrandan, 01:45:00, 01:50:00 ve 01:55:00):

```asm
CODE    SEGMENT PARA 'CODE'
        ASSUME CS:CODE, DS:DATA, SS:STAK
START:
        MOV AX, DATA
        MOV DS, AX

        MOV DX, 020Ah
        MOV AL, 01001101B
        OUT DX, AL

        MOV AL, 40H
        OUT DX, AL

        MOV AL, 01001101B
        OUT DX, AL

        MOV AL, 00010001B
        OUT DX, AL
        ...
        MOV DX, 020AH
TEKRAR:
        IN  AL, DX
        AND AL, 01H
        JZ  TEKRAR

        MOV DX, 0208H
        MOV AL, 41H
        OUT DX, AL

        JMP ENDLESS
CODE    ENDS
        END START
```

<!-- BELİRSİZ: Kodun 38-41. satırları karelerde görünmüyor; ENDLESS etiketi büyük olasılıkla MOV DX, 020AH satırının hemen üstündedir. Veri kesiminde hocanın sözünü ettiği DB 00H tanımı da karelerde görünmüyor. -->

**Birinci yazım, mod yazmacı: `01001101B` → 20AH.** Bit alanları (hoca kod üzerinde işaretledi):

- D1 D0 = `01`: asenkron, faktör 1.
- D3 D2 = `11`: 8 bitlik veri. Terminal de 8 veri bitine ayarlanmıştır.
- D5 D4 = `00`: parity kullanılmıyor.
- D7 D6 = `01`: 1 stop biti. Terminalde de 1 stop biti ayarlanmıştır.

**Soru:** Faktör 1, 16, 64 tam olarak ne demekti?
**Cevap:** 8251'in RxC̅ ve TxC̅ saat uçlarına bağlanan saat iletim hızını belirler; bu devrede 9600 Hz'lik saat iki uca da bağlıdır. Faktör 1 seçilerek 9600 Hz bire bir kullanılır. Sanal terminal 9600 baud'da çalışacak şekilde ayarlandığı için entegre de 9600 baud'a göre ayarlanmıştır. Faktör 1 seçilmezse, örneğin 16 seçilirse 9600/16 hızında örnekleme yapılır ve veri kesintili (bozuk) gider. Seri iletişimdeki temel kural, gönderenin ve alanın aynı hızla haberleşmesidir: gönderen ne hızla gönderiyorsa alan da o hızla örneklemelidir.

> **Ek bilgi (derste anlatılmadı):** Faktör ×16 ya da ×64 seçildiğinde RxC̅/TxC̅'ye baud hızının 16 ya da 64 katı frekansta saat verilir; alıcı her biti bu fazla örneklemeyle bitin ortasından okuyarak gürültüye karşı daha güvenilir çalışır. Örneğin 9600 baud için ×16 faktörle büyük olasılıkla 153,6 kHz saat gerekir.

**İkinci yazım, kontrol yazmacı: `40H` → 20AH.** Adres değiştirilmeden ikinci bayt gönderilir; akışa göre bu kontrol yazmacına gider. $40H = 0100\ 0000_2$, yani yalnız D6 = IR biti 1'dir: iç reset yapılır.

**Üçüncü yazım, mod yazmacı yeniden: `01001101B` → 20AH.** Reset sonrası akış başa döndüğü için mod yazmacı yeniden yazılır: faktör 1, 8 bit, parity yok, 1 stop biti.

> **Hocanın vurgusu:** Bu akış atlanamaz. "Önce kontrol yazmacını resetleyeyim" denemez. Önce asenkron mod seçilir, sonra kontrol yazmacıyla resetlenir, sonra yeniden asenkron mod seçilir.

**Dördüncü yazım, kontrol yazmacı: `00010001B` → 20AH.** D4 = ER (hata bitlerini sil) ve D0 = TxEN (verici etkin) 1'dir. Bu örnekte yalnız gönderim yapıldığı için verici etkinleştirilmiş, alıcı (RxE) 0 bırakılmıştır. Hoca bit anlamlarının ezberlenmesine gerek olmadığını, "arayüzler" adlı PDF'te bulunduğunu söyledi.

**Döngü.** Ayarlar bittikten sonra veri gönderen döngüye girilir:

1. `MOV DX, 020AH`: kontrol/durum adresi seçilir, çünkü durum okunacaktır.
2. `IN AL, DX`: C/D̅ = 1 iken okuma yapıldığından durum yazmacı AL'ye alınır.
3. `AND AL, 01H`: durum yazmacının en sağdaki biti (bit 0, TxRDY) test edilir.
4. `JZ TEKRAR`: sonuç 0 ise TxRDY etkin değildir, yani önceki veri henüz tam gönderilmemiştir; durum yeniden okunur.
5. TxRDY 1 olunca atlama olmaz: `MOV DX, 0208H` ile veri adresi seçilir, `MOV AL, 41H` ile büyük 'A' harfinin ASCII kodu AL'ye alınır, `OUT DX, AL` ile porta gönderilir.
6. `JMP ENDLESS` ile döngü sürer.

Böylece veriler çakışmaz; hoca bunu "danışıklı" (el sıkışmalı) bir veri gönderme süreci olarak niteledi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:40:00): Bit süresi 3,33 ms ise (1 start, 8 veri, 2 stop) bit/s cinsinden veri hızı ve karakter hızı nedir?

> **Çözüm (derste verildi):** Bit hızı $= 1/3{,}33\ \text{ms} \approx 300$ bit/s. Bir karakter 11 bittir: $11 \times 3{,}33 = 36{,}63$ ms; karakter hızı $= 1/36{,}63\ \text{ms} \approx 27{,}3$ karakter/s.

**Soru 2** (ekrandan, 00:40:00): 1 MB'lık bir dosya modem kullanılarak başka bir bilgisayara gönderilecektir (1 start, 7 veri, 1 parity, 1 stop). 9600 bps ve 28800 bps için iletim süresini hesaplayın.

> **Çözüm (derste verildi):** Karakter başına 10 bit. 9600 bps: $1048576 \times 10 / 9600 \approx 1092$ s = 18 dk 12 s. 28800 bps: $1048576 \times 10 / 28800 \approx 364$ s = 6 dk 4 s.

**Soru 3** (derste sözlü, 00:29:15): 9600 baud'da bir bitin süresi nedir? 1 start, 8 veri ve 2 stop bitli bir pakette kaç bit vardır?

> **Çözüm (derste verildi):** $1/9600\ \text{s} \approx 104\ \mu s$ (hoca "104 milisaniye" dedi; doğrusu mikrosaniye). Paket $1 + 8 + 2 = 11$ bittir.

**Soru 4** (derste sözlü, 00:34:20): Simplex, half duplex ve full duplex için güncel hayattan birer örnek verin.

> **Çözüm (derste verildi):** Simplex: karasal TV ve radyo yayını. Half duplex: telsiz. Full duplex: cep telefonu.

**Soru 5** (derste sözlü, 00:46:07): Çift parity anlaşmasıyla, veri kısmında 6 tane 1 bulunan bir paket gönderiliyor. Parity biti ne olmalıdır? Tek parity olsaydı ne olurdu?

> **Çözüm (derste verildi):** Veri zaten çift sayıda 1 içerdiğinden çift parity biti 0'dır. Tek parity'de toplamı tek yapmak için parity biti 1 olur. Veri 5 tane 1 içerseydi çift parity biti 1 olurdu.

**Soru 6** (derste sözlü, 00:53:14): 8255'in bir portunun D0 bitinden yazılımla asenkron seri veri gönderilecektir. Port ve AL 8 bitlik olduğu halde start ve stop bitleriyle birlikte 10 bit nasıl gönderilir?

> **Çözüm (derste verildi):** CX = 10 sayaç olarak kullanılır. `CLC` ile CF = 0 (start biti) yapılır ve `RCL AL,1` ile bu 0 bit 0'a alınır. Döngüde `OUT` ile bit 0 gönderilir, `DELAY` ile bit süresi beklenir, `RCR AL,1` ile sıradaki bit bit 0'a getirilir, `STC` ile CF = 1 yapılır (stop biti için), `LOOP` ile 10 kez tekrarlanır.

**Soru 7** (derste sözlü, 01:14:54): 8255 iki adres ucuyla 4 baytlık adres alanına yerleşiyordu. Tek C/D̅ ucu olan 8251 kaç baytlık adres alanına yerleşir?

> **Çözüm (derste verildi):** $2^1 = 2$ bayt: bir adres kontrol/durum (C/D̅ = 1), bir adres veri (C/D̅ = 0) içindir. Proteus örneğinde C/D̅ = A1 olduğundan bu adresler 20AH ve 208H'dir.

**Soru 8** (ekrandan, 01:45:00): Mod yazmacına yazılan `01001101B` değeri 8251'i nasıl ayarlar?

> **Çözüm (derste verildi):** D1 D0 = 01 asenkron, faktör 1; D3 D2 = 11 8 bit veri; D5 D4 = 00 parity yok; D7 D6 = 01 1 stop biti.

## Dersin Toparlaması

Bu derste önce seri ve paralel iletişim karşılaştırıldı: seri iletişim ucuz ve yavaş, paralel iletişim hızlı ama pahalı ve kısa mesafelidir. Seri iletişimin senkron (ortak saatli, verimli, pahalı) ve asenkron (start/stop bitli, saatsiz, ucuz) türleri anlatıldı; derste asenkron türe odaklanıldı. Asenkron çerçevede hattın boşta 1 olduğu, 0'a düşen start bitiyle paketin başladığı, verinin LSB'den gönderildiği ve 1, 1,5 ya da 2 stop bitiyle bittiği gösterildi. Baud rate'in bütün paket bitlerini saydığı, bit süresinin $1/\text{baud}$ olduğu ve start bitinin bir bit süresi boyunca yakalanması gerektiği vurgulandı. Simplex, half duplex ve full duplex, parity, checksum ve CRC de ele alındı.

Ardından seri iletişimin yazılımla, eldeli döndürme komutlarıyla tek bir port biti üzerinden nasıl yapılabileceği gösterildi. Son bölümde 8251 USART'ın bacakları, C/D̅ ile 2 baytlık adres alanı, mod, kontrol ve durum yazmaçları ve ilk ayarlama akışı (mod, reset, yeniden mod, etkinleştirme) anlatıldı; Proteus'ta 20AH/208H adreslerindeki bir 8251 ile TxRDY yoklanarak sanal terminale sürekli "A" gönderen örnek incelendi. Hoca, bu konunun bir sonraki derste yeniden üzerinden geçileceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
