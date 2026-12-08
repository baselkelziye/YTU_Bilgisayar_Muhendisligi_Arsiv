# Ders 2 Genişletilmiş Notu: 8086 Uç Tanımları, Veri Yolu Mandallama-Tamponlama ve Giriş-Çıkış Arayüzleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Dersin Tekrarı: Bir Mikroişlemciyi Değerlendirme Ölçütleri
- 2. 8086 Uç Tanımları
- 3. Senkron Çalışma ve Saat Üreteci
- 4. Veri Yolu Mandallama ve Tamponlama
- 5. Tamponlanmış 8086 Sistemi
- 6. Okuma ve Yazma Zamanlaması
- 7. Yazmaç, Segment ve Bayrak Tekrarı
- 8. Çevre Birimleri ve IN/OUT Komutları
- 9. Isolated I/O ve Memory Mapped I/O
- 10. Düğme Arayüzü ve Kontak Sıçraması
- 11. LED Arayüzü
- Örnek Sorular

## 1. Önceki Dersin Tekrarı: Bir Mikroişlemciyi Değerlendirme Ölçütleri

Ders, önceki haftada mikroişlemcinin gelişmişlik düzeyini belirlemek için sayılan ölçütlerin tekrarıyla başladı. Hoca dört ölçütten üçünü hatırlattı; dördüncüsünü o an hatırlayamadı ve sunuma bakılmasını söyledi.

- **Yazmaç genişliği.** İşlemcinin "kaç bitlik" olduğu yazmaçlarının kaç bit tuttuğuyla belirlenir. 8086'da AX yazmacı 8'er bitlik AH ve AL parçalarına ayrılabilir, ama birleşik hâlde 16 bit saklar. Bu yüzden 8086 16 bitlik bir işlemcidir.
- **Adres ucu sayısı.** $n$ adres ucu $2^n$ farklı hücrenin adreslenmesini sağlar. 8086'nın 20 adres ucu vardır; $2^{20} = 1\,048\,576$, yani 1 MB adres alanı.
- **Veri yolu genişliği.** 8086'nın 16 veri ucu vardır; 16 bitlik bir yazmaca aynı anda 16 bitin hepsi yüklenebilir.

Hoca tahtaya (ekrandan, 00:10:00) "8086: 1 MB → 20 → $2^{20}$; 16 bit → register, AX → AH AL, 16 ← 8 8; 16 adet D bus" notlarını düştü. Sonuç olarak 8086, 16 veri ucu, 20 adres ucu, 1 MB adres alanı ve 16 bitlik yazmaçları olan bir işlemcidir.

## 2. 8086 Uç Tanımları

Bu haftanın asıl konusu 8086'nın uçlarıdır. Hoca her ucun ayrıntısını bilmenin gerekmediğini, en önemlilerini anlatacağını söyledi. 8086 40 uçlu bir entegredir. Slayttaki uç şemasında (ekrandan, 00:10:00) sol tarafta 1-20 numaralı uçlar (GND, AD14...AD0, NMI, INTR, CLK, GND), sağ tarafta 40-21 numaralı uçlar yer alır. Sağ taraftaki bazı uçların iki adı vardır: kırmızıyla maksimum mod adı, maviyle minimum mod adı.

| Uç | Maksimum mod | Minimum mod |
|---|---|---|
| 31 | $\overline{RQ}$, $\overline{GT0}$ | HOLD |
| 30 | $\overline{RQ}$, $\overline{GT1}$ | HLDA |
| 29 | $\overline{LOCK}$ | $\overline{WR}$ |
| 28 | $\overline{S2}$ | IO/M |
| 27 | $\overline{S1}$ | DT/R |
| 26 | $\overline{S0}$ | $\overline{DEN}$ |
| 25 | QS0 | ALE |
| 24 | QS1 | $\overline{INTA}$ |

Diğer sağ uçlar: 40 Vcc, 39 AD15, 38-35 A16/S3 ... A19/S6, 34 $\overline{BHE}$/S7, 33 $MN/\overline{MX}$, 32 $\overline{RD}$, 23 $\overline{TEST}$, 22 READY, 21 RESET (ekrandan, 00:10:00).

> **Hocanın vurgusu:** Çevre birimi entegrelerinin (port entegresi, sayıcı entegresi, kesme entegresi) kodlanması aslında bu uç bağlantılarıyla ilgilidir. Bu derste yapılan programlama donanıma bağlı bir programlamadır.

### 2.1 Adres ve veri uçları: AD0-AD15, A16-A19

Adres uçları A harfiyle gösterilir ve A0'dan A19'a kadar 20 tanedir. Ama şemada A19-A16 yalnız "A" ile gösterilirken ilk 16 uç "AD" ile gösterilir. Bunun nedeni çoklanmış (multiplexed, paylaşılan) yapıdır: entegrenin yalnız 40 ucu olduğu için ayrı bir veri yolu yapılmamış, 16 veri ucu adres yolunun ilk 16 ucuyla ortak kullanılmıştır. Böylece örneğin 0. adres ucu, kullanımına göre aynı zamanda 0. veri ucudur.

A16/S3-A19/S6 uçları yalnız adrese ayrılmıştır. Bu uçlar adres çevrimi dışında S3-S6 durum bitlerini taşır; derste bunlarla ilgilenilmeyecek, yalnız adres uçları olarak kullanılacaklar.

### 2.2 ALE (Address Latch Enable)

Hoca ALE'yi "çok önemli" diye ayırdı. Bir bellek bloğunun X adresine veri yazmak istediğimizi düşünelim. Mantıklı sıra önce adresi göndermek (bloklardan X'i seçmek), sonra veriyi göndermektir; veri yalnız seçilen hücreye yazılır. Adres ve veri aynı AD hatlarından gittiği için bu sıralı (sequential) bir işlemdir ve karşı tarafın o an hatta ne olduğunu anlaması gerekir. Bunu ALE ucu sağlar:

- ALE = 1: AD hatlarında adres vardır.
- ALE = 0: AD hatlarında veri vardır.

Hoca bunu tahtada (ekrandan, 00:20:00) "ALE = 1 → AD ⇒ Adres, 0 → AD ⇒ Data" diye yazdı.

### 2.3 $\overline{RD}$ ve $\overline{WR}$

Okuma ve yazma uçları, bir bellekten ya da dıştaki bir çevre biriminden okuma mı yapılacağını, oraya bilgi mi yazılacağını bildirir. Bu sinyaller hedef birimin etkinleştirme (enable) ucunu tetikler. İkisinin de adının üstünde çizgi vardır, yani 0'da etkindirler: $\overline{RD}$ = 0 okuma, $\overline{WR}$ = 0 yazma anlamına gelir.

### 2.4 Uç adlarındaki "/" işareti

**Soru:** Bazı uç adlarının (RD, RQ, S1, S2 gibi) başında neden "/" var? **Cevap:** Hoca önce bunu araştırmayı önerdi, sonra açıkladı: sunum hazırlanırken adın üstüne konmak istenen değil işareti (çizgi) programda başa kaymıştır. Bu işaret, o ucun 0'da etkin (aktif düşük) olduğunu gösterir; 1'de değil 0'da "set" olur. Örneğin $MN/\overline{MX}$'te MX kısmı 0'da etkindir.

### 2.5 $M/\overline{IO}$

Mikroişlemcinin dıştaki bir birimle iletişim kurmasının iki yolu vardır: giriş-çıkış birimi (buton, LED gibi bir çevre birimi) ya da bellek bloğu. Bu uç, erişilen birimin hangisi olduğunu bildirir. Hoca uç şemasında çizginin hangi adın üstünde olduğunu sunumda kontrol etti ve giriş-çıkış (IO) kısmının üstünde olduğunu söyledi: 0 verilirse giriş-çıkış, 1 verilirse bellek adreslenir.

Giriş-çıkış denince akla şu gelmelidir: işlemcinin ucuna bir buton ya da LED bağlanır. Bu bir bellek değildir; birimin içinde ayrıca bir adres aramaya gerek yoktur, yalnız bağlanan LED'in adresi önemlidir. Bellek ise içindeki hücrelerin de adreslenmesi gereken bir yapıdır. İşlemcinin hangisiyle konuştuğunu bilmesi bu yüzden gerekir.

> **Ders sonrası not:** Slayttaki uç şemasında bu uç "IO/M" diye yazılıdır. 8086'da 28. uç büyük olasılıkla $M/\overline{IO}$'dur (IO/$\overline{M}$ biçimi 8088'e aittir). Hocanın verdiği anlam (1 bellek, 0 giriş-çıkış) $M/\overline{IO}$ ile uyumludur; tamponlama şemasında da $M/\overline{IO}$ yazar (ekrandan, 00:55:00).

### 2.6 $DT/\overline{R}$ ve $\overline{DEN}$

DT/R (Data Transmit/Receive), veri yolunun veri gönderip göndermediğini (transmit) ya da veri alıp almadığını (receive) gösterir; yani çıkışın "out" mu "in" mi olduğuna karar verir. $\overline{DEN}$ (Data Enable) ise dıştaki veri yolu tamponlarını etkinleştirir. Slayttaki tanımlar (ekrandan, 00:25:00):

- DT/R (O-3): "The data transmit/receive signal shows that the microprocessor data bus is transmitting or receiving data."
- $\overline{DEN}$ (O-3): "Data bus enable activates external data bus buffers."

Hoca, bu iki ucun şematik üzerinde daha net anlaşılacağını söyledi (Bölüm 5).

### 2.7 $\overline{BHE}$ (Bus High Enable)

8086'nın 16 veri ucu vardır ve yazmaca tek seferde 16 bit yazılabilir. Ama dışarıda genişliği 8 bit (1 bayt) olan bir bellek bloğu düşünelim; tek seferde 8 bit gelir. İki 8 bitlik parçadan 16 bitlik veri elde etmek için $\overline{BHE}$ kullanılır: bir parça alt bayta (low), diğeri üst bayta (high) yerleştirilir. Hoca slayt üzerinde şunu belirtti: $\overline{BHE}$'ye 0 gönderilirse D8-D15 (üst, en anlamlı 8 bit) seçilir; D0-D7 tarafı ayrıca seçilir.

Hoca, sonraki konularda çevre birimlerinin 8 bitlik olacağını, bu yüzden $\overline{BHE}$'nin kullanılacağını söyledi.

> **Ek bilgi (derste anlatılmadı):** 8086'da alt bayt bankası A0 = 0 ile, üst bayt bankası $\overline{BHE}$ = 0 ile seçilir. $\overline{BHE}$ = 0 ve A0 = 0 ise 16 bitlik bir kelime, $\overline{BHE}$ = 1 ve A0 = 0 ise yalnız alt bayt, $\overline{BHE}$ = 0 ve A0 = 1 ise yalnız üst bayt aktarılır. Bölüm 5.2'deki RAM bankalarının $\overline{BHE}$ ve A0 ile seçilmesi bu yüzdendir.

### 2.8 Kesme uçları: NMI, INTR, $\overline{INTA}$

Hoca kesme uçlarının ayrıntısının kesme haftasında anlatılacağını söyledi ve kısaca şunları verdi:

- **INTR:** Maskelenebilir kesme isteği. Durum bayrakları (status flag) yapısında kesme bayrağı ile kesme almamak seçilirse, bu uçtan gelen kesme göz ardı edilir.
- **NMI (Non-Maskable Interrupt):** Bayrağa hiç bakılmadan kesme alınabilen uçtur. Örneğin bir port okuma işlemi sürerken bu uca bir düğme bağlanırsa, düğmeye basıldığı anda port okuma durdurulabilir.
- **$\overline{INTA}$ (Interrupt Acknowledge):** Kesme entegresiyle iletişimde karşı taraf onay (acknowledge) gönderir, alındığı bildirilir; karşılıklı bir el sıkışma (handshake) mekanizmasıdır.

> **Ders sonrası not:** Hoca NMI'ı anlatırken bayrağı "instruction flag" diye andı; söz konusu bayrak IF, yani kesme (interrupt) bayrağıdır.

### 2.9 $MN/\overline{MX}$ (mod seçimi)

Bu uç minimum ve maksimum mod arasında seçim yapar. MX kısmının üstünde çizgi vardır; minimum mod için ucun 1 olması gerekir. Derste en azından ilk aşamada minimum modda çalışılacak, yani uç şemasındaki mavi (minimum mod) adlarla iş yapılacak.

### 2.10 READY, $\overline{TEST}$, RESET, HOLD

- **READY:** 1'de etkindir ve işlemcinin hazır olduğunu gösterir. Bu uca 0 gelirse işlemci bekleme (idle) durumuna geçer, işlem yapmaz.
- **$\overline{TEST}$:** 0'da etkindir. Bir girişin gelip gelmediğini denetlemeye yarayan bir uçtur.
- **RESET:** Bütün işlemciyi sıfırlar ve kesme bayrağını (IF) da temizler.
- **HOLD:** İşlemciyi bekleme durumuna, yani yolları yüksek empedansa sokan istek ucudur.

Hoca bu son uçların çok önemli olmadığını, asıl önemlilerini (AD, ALE, RD/WR, M/IO, BHE) vurguladığını söyledi.

## 3. Senkron Çalışma ve Saat Üreteci

Mantık devrelerinden hatırlanacağı gibi asenkron devrelerde bir senkronizasyon yoktur; senkron devrelerde ise bütün sistem bir saat darbesiyle tetiklenerek çalışır. Normal PC'lerdeki CPU'lar senkrondur ve bir saat frekansları vardır. Örneğin 3 GHz'lik bir işlemcide saat darbesi saniyenin üç milyarda birinde, yani nanosaniye düzeyinde gelir.

8086 da senkron bir işlemcidir. Saat darbesi bir osilasyon devresi olan 8284 entegresiyle üretilir; derste örnek 5 MHz'lik saatti. Periyot:

$$T = \frac{1}{f} = \frac{1}{5\cdot 10^6\ \text{Hz}} = 2\cdot 10^{-7}\ \text{s} = 0{,}2\ \mu\text{s} = 200\ \text{ns}$$

Yani her 200 ns'de bir saat darbesi gelir.

> **Ders sonrası not:** Hoca hesap sırasında önce "0,02 mikrosaniye" dedi, ardından sonucu 200 ns olarak düzeltti. Doğrusu 0,2 µs = 200 ns'dir (python ile doğrulandı).

Devrelerde bu saat devresiyle uğraşılmayacak: Proteus'taki 8086 modeli kendisini tetikleyen osilasyon devresini içinde barındırır. Bilinmesi gereken, 8086, 8088, 8008 ve hatta 4004'ün hepsinin saat darbesiyle çalışan senkron işlemciler olduğudur.

Saat üreteci yalnız 8086 için değildir. Sistemde bir bellek bloğu olduğunu ve okuma-yazma sinyallerinin oraya gittiğini düşünelim; saat üreteci bellekle yapılan işlemin de senkron tamamlanmasını sağlar. Hoca bu konuda gösterdiği zamanlama diyagramının yalnız bilgi amaçlı olduğunu, üzerinde durulmayacağını söyledi. Özetle saat üreteci, sistemin bütün iletişiminin senkronizasyonunu sağlar ve sonradan eklenecek entegreleri de tetikler.

## 4. Veri Yolu Mandallama ve Tamponlama

### 4.1 Neden gerekli?

Slayttaki gerekçe (ekrandan, 00:30:00):

- 8086/8088'in adres/veri yolu, entegre için gereken uç sayısını azaltmak amacıyla çoklanmıştır (paylaşılmıştır).
- Bellek ve giriş-çıkış birimleri, adresin okuma/yazma çevrimi boyunca geçerli ve sabit kalmasını ister.
- Yollar çoklanmışsa adres bellekte ve giriş-çıkışta değişir; bu da verinin yanlış yerlere yazılmasına ya da yanlış yerlerden okunmasına yol açar.

AD0-AD15 arasındaki 16 bit adres ve veri için ortak olduğundan, gönderilen adres bir yerde tutulmalıdır ki adres gittiği yeri belirlerken veri de hemen o yere yazılsın. Bunun için mandallama (latching, bekletme) ya da tamponlama (buffering) mekanizması kurulur. "Latch" kelimesi Türkçede "tutma" anlamına gelir.

### 4.2 74LS373 mandal entegresi

Hoca mandal devresini girişleri D0-D7 olan 8 bitlik bir yapı olarak çizdi. İki denetim ucu vardır:

- **$\overline{OE}$ (Output Enable):** 0'da etkindir. 1 olursa çıkışta ne önceki durum ne de giriş görülür; çıkış yüksek empedanstır.
- **LE (Latch Enable, şemalarda G):** $\overline{OE}$ = 0 ve LE = 1 iken D0-D7 girişleri, düşük ya da yüksek fark etmeksizin doğrudan çıkışa geçer; bu durumda mandallama yapılmaz. LE 0 yapılınca giriş ne olursa olsun çıkış önceki durumu korur; devre "tutar". LE yeniden 1 olunca güncel giriş yine çıkışa yansır.

Çoklanmış bir yolda adresi tutmak için bu devre kurulacaktır.

<!-- BELİRSİZ: 74LS373 ve 74LS245 doğruluk tablolarının gösterildiği slaytlar kareler arasında yok; bu iki alt bölüm hocanın sözlü anlatımından yazıldı. -->

### 4.3 74LS245 çift yönlü alıcı-verici

Veri yolu üzerinde, okuma ya da yazmaya göre verinin soldan sağa mı sağdan sola mı aktığını belirleyen bir entegre kullanılır: 74LS245. Bu entegrenin DIR (direction) ucu vardır:

- DIR = 0: veri B tarafındaki portlardan A tarafına gider.
- DIR = 1: veri A tarafından B tarafına gider.

Ayrıca 0'da etkin bir etkinleştirme ucu vardır. Okuma ve yazma sinyallerine bağlı olarak bu entegreyle verinin okunduğu mu yazıldığı mı belirlenecektir.

**Soru:** 245 yazan devre elemanı da bir tampon mu? **Cevap:** 245, octal bus transceiver (sekizli yol alıcı-vericisi) olarak geçer; yolun giriş mi çıkış mı olacağını, yani yönünü DIR ile belirler.

### 4.4 74LS244 sekizli tampon

Slaytta 74LS244'ün uç şeması ve doğruluk tablosu gösterildi (ekrandan, 00:35:00):

| 1G, 2G | D | Çıkış |
|---|---|---|
| L | L | L |
| L | H | H |
| H | X | (Z) |

Mantık aynıdır: giriş düşükse çıkış düşük, giriş yüksekse çıkış yüksektir; ama bu yalnız 1G ve 2G uçlarının ikisi de düşükken olur. Hoca bu entegrenin çok kullanılmayacağını söyledi.

> **Ders sonrası not:** Hoca 1G ve 2G yüksekken entegrenin "mandalladığını, dışarı yansıtmadığını" söyledi; daha sonra 244'ü bir kez de "mandal entegresi" diye andı. Doğruluk tablosuna göre bu durumda çıkış yüksek empedanstır (Z); 74LS244 bir tampondur, değer tutmaz.

## 5. Tamponlanmış 8086 Sistemi

### 5.1 Mandal, alıcı-verici ve tampon birlikte

Şemada (ekrandan, 00:55:00 ve 01:00:00) solda 8086 vardır; AD0-AD15 uçları ortak, A16-A19 ayrı gösterilmiştir. Bağlantılar şöyledir:

```text
8086 uçları             Entegre         Denetim uçları            Çıkış
M/IO, RD, WR        ->  74244           OE -> toprak              Tamponlu denetim yolu (M/IO, RD, WR)
BHE/S7, A19..A16    ->  74373           G -> ALE, OE -> toprak    BHE, A19..A16
AD15..AD8           ->  74373           G -> ALE, OE -> toprak    A15..A8   (tamponlu adres yolu)
AD7..AD0            ->  74373           G -> ALE, OE -> toprak    A7..A0
AD15..AD8           ->  74245           G -> DEN, DIR -> DT/R     D15..D8   (veri yolu)
AD7..AD0            ->  74245           G -> DEN, DIR -> DT/R     D7..D0
```

İşleyiş şöyledir:

1. ALE 0'dan 1'e çıkar. 373'lerin LE (şemada G) ucu yüksek olduğu için AD hatlarındaki adres bekletilmeden çıkışa, yani A0-A15'e yazılır.
2. ALE 1'den 0'a iner. Mandal özelliği devreye girer; giriş ne olursa olsun önceki adres çıkışta kalmaya devam eder.
3. Artık AD hatlarına konan bilgi veridir. 245'ler veriyi yön bilgisine göre geçirir: DT/R = 1 (transmit) iken veri işlemciden veri yoluna (A'dan B'ye), DT/R = 0 (receive) iken veri yolundan işlemciye (B'den A'ya) akar. 245'lerin G uçları $\overline{DEN}$'e bağlıdır; 0'da etkin olduğu için $\overline{DEN}$ = 0 ile etkinleşir.
4. 373'lerin $\overline{OE}$ uçları her zaman 0'dır (toprağa bağlı).

Özetle 245 entegresi okuma mı yazma mı yapılacağını (yönü), 373 entegresi ise o an seçilen adresi tutmayı sağlar.

**Soru:** Mandal üzerindeki "G" ucu toprak (ground) ucu olduğu için mi G diye yazılmış? **Cevap:** Hayır, toprak ucu değildir. Bu, doğruluk tablosunda L/LE olarak geçen mandal etkinleştirme ucudur; ALE bu uca verilir. Tabloda L yerine G yazsaydı karışıklık olmazdı.

> **Hocanın vurgusu:** Burada neden mandallama yapıldığı ve ALE'nin nasıl denetlendiği anlaşılmalıdır. İlk laboratuvarda olmasa da sonraki laboratuvarlarda bu devre hazır verilecek, ama mantığını bilmek gerekir.

Hoca sözlü bir örnekle de bağladı: etkinleştirme ucu genelde 0'da etkin olan, içinde hücreler bulunan bir bellek düşünelim. Adres hatları bu bellekte bir alanı seçer; ardından aynı 16 bitlik yoldan o alana veri yazılır ya da oradan veri okunur. Bir RAM'in okuma-yazma ucu da işlemcinin $\overline{RD}$-$\overline{WR}$ uçlarına bağlanır; okuma yapılıyorsa alıcı-vericinin de "receive" yönünde olması gerekir, bu kombinasyon sağlanmalıdır. Belleğin etkinleştirme ucu M/IO'ya doğrudan, giriş-çıkış biriminin etkinleştirme ucu değil kapısı üzerinden bağlanırsa, M/IO sinyali ikisinden birini seçer; bu, mantık devrelerindeki kod çözücü seçimine benzer.

### 5.2 Bellek ve çevre birimi içeren örnek sistem

Daha açık bir diyagram üzerinden (ekrandan, 01:05:00) aynı yapı tekrar anlatıldı:

- **8284A saat üreteci:** CLK, READY ve RESET sinyallerini 8086'ya verir. Bir kristal ve RC devresi bağlıdır; isteğe bağlı bir bekleme durumu üreteci (wait state generator) READY'yi besleyebilir.
- **8086 CPU:** $MN/\overline{MX}$ ucu Vcc'ye bağlıdır (minimum mod). $M/\overline{IO}$, $\overline{INTA}$, $\overline{RD}$, $\overline{WR}$ denetim hatlarına gider.
- **Mandal (2 ya da 3 adet):** CLK ucu ALE'ye, $\overline{G}$ ucu toprağa bağlıdır; ADDR/DATA hatlarından adres yolunu (ADDR) üretir. Kullanılacak mandal sayısı adresleme ihtiyacına göre değişir.
- **Alıcı-verici (2 adet, isteğe bağlı, veri yolu sürme gücünü artırmak için):** DIR ucu $DT/\overline{R}$'ye, $\overline{G}$ ucu $\overline{DEN}$'e bağlıdır; veri yolunu (DATA) üretir.
- **2142 RAM (4 adet, 1K×8):** seçme uçları CSO_H ve CSO_L, ayrıca WE ve OD uçları vardır. Bankalar $\overline{BHE}$ ve A0 ile seçilir.
- **2716-2 PROM (2 adet, 2K×8):** CE ve OE uçları vardır.
- **MCS-80 çevre birimi:** CS, $\overline{RD}$, $\overline{WR}$ uçları vardır.

Mandala inen bilgi adres, alıcı-vericiden geçen bilgi veridir. Okuma-yazma sinyalleri RAM gibi bir bellek bloğunun ya da okunup yazılabilen bir çevre biriminin etkinleştirmesini sağlar. Hoca, RAM'deki yazma ucunun yanında okuma ucunun da "read enable" gibi yazılabileceğini, şemada küçük tutarsızlıklar olabileceğini belirtti. EPROM'dan yalnız okunur; ona yazmak mikroişlemci yapısıyla değil, donanımsal olarak yapılır. Bu yüzden PROM üzerinde yalnız OE (output enable) ucu vardır.

> **Hocanın vurgusu:** Şemada $\overline{BHE}$'nin kullanıldığına dikkat edin. Bellek parçaları 8 bit genişliğindedir; $\overline{BHE}$ ile ilk 8 bit bir parçadan, sonraki 8 bit diğer parçadan alınacak şekilde koordine edilerek veri yoluna 16 bit yazılabilir.

> **Ders sonrası not:** Hoca bellek parçalarını "8 kilobaytlık parçalar" diye okudu; şemada RAM 1K×8, PROM 2K×8 yazar. "×8" her hücrenin 8 bit genişliğinde olduğunu gösterir.

## 6. Okuma ve Yazma Zamanlaması

Zamanlama diyagramları sinyallerin zaman içindeki değişimini gösterir.

**Basitleştirilmiş okuma:**

1. İlk saat darbesinden sonra AD0-AD15 hattından bir bilgi gönderilir; bu ilk başta adrestir. ALE 0'dan 1'e çıkar.
2. Adres geçerli olunca karşı tarafta ilgili hücre seçilir. ALE 1'den 0'a iner.
3. $\overline{RD}$ sinyali 0'a çekilir (0'da etkin olduğu için, normalde 1'dedir): adresin seçtiği bellekten veri okunacaktır.
4. Okuma hemen olmaz, bir gecikme yaşanır. Bir süre sonra bellek veriyi yola koyar. Yol paylaşıldığı için veri, adresin gönderildiği aynı hattan gelir ve işlemciye okunur.
5. Okuma, $\overline{RD}$ sinyali yeniden 1'e çıkana kadar sürer.

Hoca daha ayrıntılı okuma diyagramının (M/IO değişiminin etkisi gibi) şu aşamada ağır gelebileceğini, ileride ele alınacağını söyledi.

**Basitleştirilmiş yazma:** Yine önce adres yoluna adres konur. Bu kez $\overline{WR}$ sinyali gönderilirken verinin de gönderilmesi gerekir ki $\overline{WR}$ boyunca veri ilgili bölüme yazılsın. Bu yüzden adresten sonra $\overline{WR}$ ile birlikte veri hemen yola konur ve belleğe yazılır. Okumada belleğin veriyi yola koyması için bir iki çevrim beklenir; yazmada veri zaten işlemcinin içinde olduğu için gecikme olmaz.

## 7. Yazmaç, Segment ve Bayrak Tekrarı

Ders yeni bir sunuma geçerken ilk derste anlatılan temel kavramlar hızlıca hatırlatıldı.

### 7.1 Temel birimler

- **Yazmaç (kaydedici):** İşlemci içinde bütün işlemlerin yapıldığı ve ara sonuçların saklandığı geçici yerler.
- **ALU:** XOR, NOT, OR, AND gibi kapılarla işlemlerin yapıldığı birim.
- **Zamanlama ve denetim birimi:** Veri ve adres yolunun zamanlamasını yapan, kod çözücüyü içeren kısım.
- **Yürütme birimi (EU) ve yol arabirim birimi (BIU):** EU, işlemcinin bütün işlemleri yaparken sık kullandığı yazmaçları barındırır. BIU ise bellek adreslemeyle ilgili kısımdır; segment yazmaçları burada bulunur.

### 7.2 Genel amaçlı yazmaçlar

- **AX:** 16 bitlik akümülatör; 8 bit olarak da (AH, AL) kullanılabilir. Çarpma ve bölmede gizli işlenen olarak kullanılır.
- **BX:** Genelde dizi biçimindeki veriler için kullanılır. Örneğin 32 bitlik bir veri 8 bitlik dört hücreye yerleştirilecekse, başlangıç adresi BX ile verilir; adres artırılarak elemanlara ulaşılır.
- **CX:** İki amaçla sıkça kullanılır: bir for döngüsünün tekrar sayısı ve döndürme/kaydırma işlemlerinde sayaç. Hoca "5 kez kaydır" demenin aslında 5 kez dönen bir döngü içinde sağa kaydırmak olduğunu, CX'in yine sayaç rolünde olduğunu söyledi.
- **DX:** Veri yazmacı.
- **SI, DI, SP, BP:** Kaynak indisi, hedef indisi, yığın göstergesi ve taban göstergesi; +5, +10 gibi indisleme amaçlarıyla kullanılır.

### 7.3 Segment yazmaçları ve fiziksel adres

Slayttaki eşleşmeler (ekrandan, 01:15:00):

- CS: Kod segment, IP ile kullanılır. Kod segmentinde ilgili satırdaki komutu getirmek için her zaman komut göstergesi kullanılır.
- DS: Data segment, BX, SI, DI ile kullanılır.
- ES: Extra segment, DS gibi.
- SS: Stack segment, BP ve SP ile kullanılır.

İşlemcinin 20 bitlik adres yolu vardır ama yazmaçları 16 bittir; içerideki adres bilgisi 16 bit tutulabilir. 20 bitlik adres, segment değerinin 16 ile çarpılıp (onaltılık tabanda bir basamak, yani 4 bit sola kaydırılıp) ofsetin eklenmesiyle elde edilir.

Slayttaki örnek: DS = 1230H, SI = 0045H ikilisiyle erişilen fiziksel adres (ekrandan, 01:15:00):

$$\text{Fiziksel adres} = 1230\text{H} \times 10\text{H} + 0045\text{H} = 12300\text{H} + 0045\text{H} = 12345\text{H}$$

Sonuç python ile doğrulandı. Hoca segment değerinin 16 bit olduğunu (slayta "16 bit" notu düştü), toplam sonucun 20 bit olduğunu vurguladı.

> **Ders sonrası not:** Hoca sözlü anlatımda segment değerini "1238", kaydırmayı "10 katı artı 4 bit" diye söyledi. Slayttaki değer DS = 1230H'dir ve işlem 10H (onaltılık 10, yani 16) ile çarpmadır. Ayrıca hoca DS ile kullanılan yazmaçları sayarken "DX" dedi; slaytta BX yazar.

### 7.4 Bayraklar

- **CF (carry):** Elde biti.
- **PF (parity):** İşlem sonucundaki birlerin sayısı çiftse 1, tekse 0 olur.
- **AF (auxiliary):** Toplama ve çıkarmada 4 bitlik kısmın eldesini tutar.
- **ZF (zero) ve SF (sign):** Çıkarma (karşılaştırma) işlemlerinde denetlenen bayraklar.
- **IF (interrupt enable):** Kesme kaynaklarının kesme oluşturmasını açar ya da engeller.
- **DF (direction):** Dizi işlemlerinde işlemin aşağıdan yukarı mı yukarıdan aşağı mı ilerleyeceğini denetler.
- **OF (overflow):** Taşma.

Hoca bu bayrakların komutlarını öğrencilerin sistem programlama dersinden bildiğini, ödünç (borrow) içeren komut türünün ise genelde kullanılmadığını söyledi.

> **Ders sonrası not:** Hoca TF'yi (trap) "kesme oluşmasını engelleyebileceğimiz bayrak" diye tanıttı. TF büyük olasılıkla tek adım (single-step) çalışmayı açan iz bayrağıdır; maskelenebilir kesmeleri engelleyen IF'tir.

## 8. Çevre Birimleri ve IN/OUT Komutları

Çevre birimi ile bellek birimi sık karıştırılır. Çevre birimi denince akla şunlar gelmelidir:

- **Buton:** Bilgi girişi yapan bir çevre birimi.
- **LED:** Bilgiyi dışarı yansıtan (çıkış yapan) bir çevre birimi.

Çevre birimi de bir bellek gibi bir adres bölgesine yerleştirilmelidir. İşlemcinin çevre birimiyle iletişiminde iki komut kullanılır. En basit hâliyle, işlemcinin bir ucuna bağlı LED yakılmak isteniyorsa OUT komutu, bağlı bir butona basılıp basılmadığı denetlenecekse IN komutu ile o port okunur.

Hoca port adresinin iki biçimde verilebileceğini anlattı:

- **Doğrudan port numarası:** "8. porttan AL'ye veri oku", "8. porttan AX'e veri oku", "AL'deki (ya da AX'teki) veriyi 8. porta yaz" gibi.
- **DX ile:** Port adresi DX yazmacında verilir; bu adrese bağlı bir buton da olabilir.

<!-- BELİRSİZ: IN/OUT komutlarının slayttaki yazımı karelerde görünmüyor; komutlar sözlü anlatımdan aktarıldı. -->

> **Ek bilgi (derste anlatılmadı):** Bu kullanımlar assembly'de `IN AL, 08H`, `IN AX, 08H`, `OUT 08H, AL` ve `IN AL, DX`, `OUT DX, AL` biçiminde yazılır. Doğrudan port numarası 8 bitlik (0-255) olmalıdır; daha büyük port adresleri (0000H-FFFFH) DX ile verilir.

## 9. Isolated I/O ve Memory Mapped I/O

Çevre birimlerinin adres alanına yerleştirilmesinde iki teknik vardır. Slayttaki şekil (ekrandan, 01:20:00):

- **Isolated I/O (solda):** 00000H-FFFFFH arasında 1 MB'lık bellek ve ondan ayrı, 0000H-FFFFH arasında 64 KB'lık giriş-çıkış alanı. Hoca iki alanın arasına "M/IO" yazdı.
- **Memory mapped I/O (sağda):** 00000H-FFFFFH arasındaki tek bellek alanının alt kısmındaki 64K'lık bir bölgenin içinde giriş-çıkış (I/O) için ayrılmış bir dilim.

Bellek 20 bitlik adresle yaklaşık bir milyon hücreyi indeksler. Belleğin yanına bir giriş-çıkış birimi bağlanabilir, ama onun adresi bellekle çakışacaktır. Bu yüzden M/IO ucu burada çok önemlidir: sistemde ikisi birden varsa bu uçla aralarında geçiş yapılır. Buna isolated mapping, yani ayrık eşleme denir; işlemcinin bu ucu denetlemesi sağlanmalıdır.

Memory mapped yapıda ise dıştaki giriş-çıkış birimi belleğin içindeki bir adres alanına "sıkıştırılır" (bir izdüşüm gibi). O adresler artık giriş-çıkış biriminindir ve belleğin bu bloğuna erişilemez.

Hocanın anlattığı farklar:

- Ayrık yapıda adreslemede o adresin bellek mi giriş-çıkış mı olduğunu ayrıca düşünmek gerekmez; M/IO ile geçiş yapılır. Ama giriş-çıkışa erişmek için IN/OUT komutları kullanılmalıdır.
- Bellek eşlemeli yapıda M/IO ucunu denetlemeye gerek kalmaz. Giriş-çıkış birimi sıradan bir bellek hücresi gibi okunur; örneğin MOV ile AL'ye doğrudan bir adres (xxxxH) verilerek okunabilir, ek komut gerekmez.

## 10. Düğme Arayüzü ve Kontak Sıçraması

### 10.1 Temel kural

Düğme arayüzü, bir düğmenin giriş birimi olarak nasıl bağlanacağıdır. Laboratuvarlarda ya da sorularda bir ya da birden çok düğme bağlanması, hangisine basıldığının bulunması istenebilir.

> **Hocanın vurgusu:** Bu kural hiçbir zaman unutulmamalıdır: düğmeye basılmadığı durumda geçerli bir lojik 1 seviyesi üretilmelidir. Basılmıyorsa işlemcinin düğme bağlı ucuna hep 1 gelmeli, basıldığında uç 0'a gitmelidir; işlemci içinde 0 denetlenir.

Hoca bunun gerekçesini, işlemcinin 1'i tespit etmesinin 0'ı tespit etmesinden çok daha zor olması diye açıkladı. Tahtaya da "kaide: mcu → on: 0, off: 1" yazdı (ekrandan, 01:25:00).

### 10.2 Altı bağlantının çözümlemesi

Bu bölümdeki soru derste anket olarak soruldu; çözümü Örnek Sorular bölümündedir (Soru 1). Hoca ayrıca düğmeye basma anındaki titreşime (gürültüye) değineceğini söyleyerek konuyu sürdürdü.

### 10.3 Kontak sıçraması (bouncing)

Düğmeye basarken kontaklar bir süre titreşir (bouncing effect, kıpırdaşma). Bu, yazılımsal ya da donanımsal olarak engellenmelidir:

- **Yazılımsal:** Bir gecikme (delay) konur; port biraz daha geç okunur ve titreşim bitmiş olur.
- **Donanımsal:** Flip-flop kapılarıyla bir "debounce switch" kurulur.

Slayttaki donanımsal çözüm (ekrandan, 01:35:00): Solda, A'dan B'ye geçen bir anahtarın çıkışında (Vo) +5 V'a çıkarken oluşan çok sayıda sıçrama görülür. Sağda iki konumlu bir anahtarın A ve B uçları ayrı dirençlerle +5 V'a bağlıdır ve ikisi çapraz bağlı iki NAND kapısının girişlerine gider; çıkış Q'dur. Zamanlama diyagramında B ve A sinyallerinde sıçramalar olduğu hâlde Q tek ve temiz bir geçiş yapar. Bu devre düğmeye basıldığındaki titreşimleri bastırır ve düzgün bir sonuç verir. Proteus'ta bu etki hissedilmez, ama gerçek devrede vardır.

> **Ek bilgi (derste anlatılmadı):** Çapraz bağlı iki NAND kapısı bir $\overline{S}\,\overline{R}$ mandalıdır. Anahtar bir uçtan ayrılınca o uç pull-up ile 1 olur ve mandal durumunu korur; diğer uca ilk değmeyle mandal yeni duruma geçer. Sonraki sıçramalar mandalı yalnız aynı duruma "kurmaya" çalıştığı için çıkış değişmez.

## 11. LED Arayüzü

LED arayüzünde de birkaç bağlantı gösterildi ve hoca hangisinin doğru olduğunu sordu. Amaç yine aynıdır: işlemciden dış dünyaya veri gönderme (LED yakıp söndürme) işi hiçbir zaman doğrudan yapılmamalıdır. Bir işlemci ucuna LED bağlayıp uca 1 göndermek LED'i yakabilir ve laboratuvarda bu kullanıma izin verilebilir, ama doğru yöntem LED'i bir transistörle sürmektir.

Neden? İşlemci çok küçük bir akım üretir. Elektronikten hatırlanacağı gibi transistörler akım denetim elemanlarıdır: kolektörden geçen akım baz akımıyla ($I_B$) denetlenir. İşlemciden tetikleme sinyali geldiğinde transistör iletime geçer, +5 V'tan GND'ye akım yolu açılır ve LED yanar. Yani işlemci yalnız bir tetikleme elemanını sürer; istenen yapı budur. Diğer bağlantılar için hocanın yorumları Örnek Sorular bölümündedir (Soru 2).

Hoca adres çözümleme (address decoding) konusunun ve onunla ilgili basit örneğin sonraki derse bırakıldığını söyledi.

## Örnek Sorular

### Soru 1: Düğme bağlantısı (ekrandan, 01:25:00; derste anket olarak soruldu)

Slaytta altı düğme bağlantısı (a-f) gösterildi. Her bağlantıda serbest uç işlemcinin bir portuna (mcu) gider. "Bu bağlantılardan hangisi istenen bağlantıdır?" Kural: basılmadığında işlemci ucu 1, basıldığında 0 olmalı.

- a: +5 V — düğme — mcu ucu.
- b: +5 V — düğme — mcu ucu; mcu ucu doğrudan toprağa bağlı.
- c: +5 V — düğme — mcu ucu; mcu ucu R2 = 10 kΩ ile toprağa bağlı.
- d: Toprak — düğme — mcu ucu.
- e: Toprak — düğme — mcu ucu; mcu ucu doğrudan +5 V'a bağlı.
- f: Toprak — düğme — mcu ucu; mcu ucu R1 = 10 kΩ ile +5 V'a bağlı.

**Çözüm (derste verildi, 01:32:37-01:34:29):** Ankette oyların %11'i c, %12'si e, %77'si f şıkkını seçti. Hoca şıkları tek tek inceledi:

- a: Basılmadığında 0 (hocanın değerlendirmesiyle), basıldığında 1 vardır. Basılınca 1 olma durumunu denetlemek zordur; uygun değil.
- b: Basılmadığında da basıldığında da uçta 0 vardır; basma tespit edilemez.
- c: Normalde 0, basıldığında direnç sayesinde 1 gelir. Ama istenen, ucun her zaman 1 olup 0'ın denetlenmesidir; uygun değil.
- d: Uçta hiç 1 oluşmaz; hep 0'dır.
- e ve f: Basılmadığında uçta 1, basıldığında 0 vardır. Ancak e'de işlemci girişine doğrudan 5 V verilir; bu risklidir.
- **f doğrudur:** Koruma (pull-up) direnci üzerinden giriş her zaman 1'de tutulur. Düğmeye basılınca akım toprağa akar ve giriş 0'a çekilir. Böylece işlemci çevre biriminden (butondan) bilgi okuyabilir.

> **Ders sonrası not:** b ve e bağlantılarında düğmeye basmak, +5 V'u büyük olasılıkla doğrudan toprağa kısa devre eder. a ve d'de ise düğme açıkken giriş hiçbir yere bağlı değildir (boşta kalır); hocanın a için söylediği "0" kesin bir seviye değildir.

### Soru 2: LED bağlantısı (derste sözlü, 01:35:13)

Hoca LED arayüzü slaytındaki bağlantılardan hangisinin doğru olduğunu sordu ve "herhâlde hepiniz sağdakini seçersiniz" dedi.

<!-- BELİRSİZ: LED arayüzü slaytı kareler arasında yok; bağlantıların çizimi ve sayısı (hoca "3 tane, kaç tane var" dedi) doğrulanamadı. -->

**Çözüm (derste verildi):** Doğru bağlantı, LED'in bir transistör üzerinden sürüldüğü sağdaki bağlantıdır; işlemci yalnız transistörün bazını tetikler. Diğerleri için hoca şunları söyledi: birinde LED ters bağlı olduğu için çalışmaz; birinde LED doğrudan işlemci ucundan sürülür ve çalışabilir, ama işlemci büyük akım üretmediği için LED zayıf yanar; bir diğerinde de işlemci LED'i sürecek akımı üretemeyebilir.

### Soru 3: Saat periyodu (derste sözlü, 00:26:39)

8284 saat üreteciyle üretilen 5 MHz'lik saat darbesinin periyodu nedir?

**Çözüm (derste verildi):** $T = 1/f = 1/(5\cdot10^6) = 2\cdot10^{-7}$ s $= 200$ ns. İşlemci her 200 ns'de bir saat darbesi alır.

### Soru 4: Fiziksel adres (ekrandan, 01:15:00)

DS = 1230H ve SI = 0045H ikilisiyle erişilen fiziksel adres nedir?

**Çözüm (slaytta verildi):** Segment değeri 4 bit sola kaydırılır (10H ile çarpılır): 12300H. Ofset eklenir: 12300H + 0045H = 12345H.

## Dersin Toparlaması

Bu derste 8086'nın 40 ucu tanındı ve en önemlileri ayrıntılandırıldı: adres ve verinin AD0-AD15 üzerinde çoklanması, bu yolda adresi veriden ayıran ALE, okuma-yazmayı bildiren $\overline{RD}$-$\overline{WR}$, bellek ile giriş-çıkışı ayıran M/IO, veri yönünü belirleyen DT/R ve $\overline{DEN}$, üst baytı seçen $\overline{BHE}$, kesme uçları ve mod seçimi. Çoklanmış yol yüzünden adresin 74373 mandallarında tutulması, verinin 74245 alıcı-vericileriyle yönlendirilmesi ve denetim sinyallerinin 74244 ile tamponlanması tek bir sistem şeması üzerinde bağlandı. Okuma ve yazma çevrimlerinin basit zamanlaması, segment ve bayrak tekrarı bu şemanın nasıl çalıştığını tamamladı.

Dersin son kısmında çevre birimlerine giriş yapıldı: IN/OUT komutları, isolated ve memory mapped I/O ayrımı, pull-up dirençli düğme bağlantısı, kontak sıçramasının giderilmesi ve LED'in transistörle sürülmesi. Bir sonraki derste adres çözümleme konusuna ve onunla ilgili örneğe geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
