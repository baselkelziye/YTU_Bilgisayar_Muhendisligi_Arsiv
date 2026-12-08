# Ders 5 Genişletilmiş Notu: 8255 Mod 1 ve Mod 2, BSR Örneği ve Handshake Uygulaması

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. 8255 modlarına genel bakış
- 2. Kontrol kelimesinin tekrarı ve mod seçimi
- 3. Bit set/reset (BSR) modu ve kare dalga örneği
- 4. Mod 1: el sıkışmalı (handshake) giriş/çıkış
- 5. Mod 1 zamanlama diyagramları
- 6. Mod 1 durum kelimesi ve iki portun birbirine bağlanması
- 7. Mod 2: çift yönlü veri yolu
- 8. Proteus örneği: tuş takımı, yedi parçalı gösterge ve adres çözümü
- Örnek Sorular

## 1. 8255 modlarına genel bakış

Önceki derslerde 8255'in mod 0'ı işlenmişti. Bu derste mod 1, mod 2 ve bit set/reset modu ele alındı. 8255, işlemci (8086) ile çevre birimleri (LED, buton, tuş takımı, gösterge) arasında arayüz sağlayan programlanabilir bir entegredir. A, B ve C olmak üzere üç adet 8 bitlik portu vardır; C portu ayrıca üst 4 bit (PC7–PC4) ve alt 4 bit (PC3–PC0) olarak ayrı ayrı programlanabilir.

Slayttaki özet şöyledir (ekrandan, 00:15:00):

| Mod | Açıklama |
|---|---|
| Mode 0 | Simple I/O for all the three ports A, B and C |
| Mode 1 | Handshake I/O for ports A and B. Port C bits are used for handshake signals |
| Mode 2 | Bidirectional data bus only for Port A. Port B can be used in either mode 0 or mode 1. Handshake signals derived from bits of Port C |

### 1.1 Mod 0: basit giriş/çıkış

"Basit" (simple) sözünden kastedilen, arada hiçbir iletişim protokolünün bulunmamasıdır. Kodda porta yaz denildiği anda `OUT` ile yazılır, oku denildiği anda `IN` ile okunur; bir bekleme ya da tetikleme mekanizması yoktur. Önceki örneklerde "LED'leri yak" dendiğinde değer porta basılıyor ve LED'ler hemen yanıyordu. Kontrol kelimesi yalnız portların yönünü belirliyor, sonra doğrudan veri gönderilip okunuyordu.

### 1.2 Mod 1: handshake

Mod 1'de porta doğrudan yazmak ya da portu sürekli denetlemek yerine 8255'in ürettiği bir kesme (interrupt) sinyali kullanılır. Okuma yapılacaksa veri geldiğinde 8255 bir sinyal üretir, işlemci o sinyale göre okur. Yazma yapılacaksa portun (ve karşı tarafın) müsait olmasına göre yazılır. İki 8255'in ya da 8255 ile başka bir entegrenin eşzamanlı çalışması isteniyorsa bu senkronizasyon handshake ile sağlanmalıdır.

Mod 1'de işlevsel olarak A ve B portları kullanılır. İstenirse A ve B aynı entegre içinde biri gönderen, biri alan olacak şekilde birbirine bağlanabilir; istenirse başka bir entegrenin portuyla handshake kurulabilir. C portu bu modda veri portu olarak değil, "veri yazıldı mı", "karşı taraf hazır mı" gibi iletişim işaretlerinin üretildiği ya da okunduğu port olarak kullanılır.

Hoca slayttaki "for ports A and B" ifadesinin yanına bir ok çizerek A'nın ve B'nin her birinin tek yönlü olduğunu gösterdi (ekrandan, 00:20:00): A giriş ise B çıkış, B çıkış ise A giriş gibi bir kullanım vardır; ama mod 1'de bir portun kendisi hem giriş hem çıkış olamaz. Örneğin A portunun ilk 4 bitine buton, son 4 bitine LED bağlayıp önce butonları okuyup sonra aynı portu çıkışa çevirmek mod 1'de mümkün değildir.

### 1.3 Mod 2: çift yönlü

Mod 2 tam olarak bu ihtiyaç için vardır: A portu çift yönlü (bidirectional) veri yolu olarak kullanılır, yani hem okunur hem yazılır. Bu yalnız A portuna özgüdür. B portu ya giriş ya çıkıştır; mod 0'da basit I/O ya da mod 1'de başka bir portla handshake için kullanılabilir.

> **Hocanın vurgusu:** Örneklerde mod 2 yapılmadı ve laboratuvarda sorulması beklenmiyor; ama teoride mod 1 ile mod 2 arasındaki fark bilinmeli.

## 2. Kontrol kelimesinin tekrarı ve mod seçimi

8255'in A1 ve A0 adres uçları iç yazmacı seçer. Hoca bunu slayta şöyle yazdı (ekrandan, 00:25:00):

| A1 | A0 | Seçilen |
|---|---|---|
| 0 | 0 | A portu |
| 0 | 1 | B portu |
| 1 | 0 | C portu |
| 1 | 1 | Kontrol yazmacı |

Kontrol yazmacına gönderilen kelime 8255'in nasıl davranacağını belirler: önce mod, sonra A ve B portlarının yönü. Slayttaki kontrol kelimesi şeması (ekrandan, 00:25:00):

| Bit | Grup | Anlamı |
|---|---|---|
| D7 | — | Mode set flag, 1 = aktif |
| D6 D5 | Grup A | Mod seçimi: 00 = Mod 0, 01 = Mod 1, 1X = Mod 2 |
| D4 | Grup A | A portu: 1 = giriş, 0 = çıkış |
| D3 | Grup A | C üst yarısı: 1 = giriş, 0 = çıkış |
| D2 | Grup B | Mod seçimi: 0 = Mod 0, 1 = Mod 1 |
| D1 | Grup B | B portu: 1 = giriş, 0 = çıkış |
| D0 | Grup B | C alt yarısı: 1 = giriş, 0 = çıkış |

Mod 1 ve mod 2'de değişen yer aslında D6 D5 bitleridir: mod 0 için 00, mod 1 için 01, mod 2 için 1X (10 ya da 11 fark etmez). D4 ve D1 ile port yönü mod 0'daki gibi belirlenir. Değişen bir şey C portudur: mod 1'de C'nin bazı bitleri handshake işaretleri olduğundan D3 ve D0'ın anlamı daralır. C portunun 8 bitinin 6'sı handshake için kullanılır, 2'si genel amaçlı kalır. Hangi ikisinin kalacağı A portunun giriş mi çıkış mı olduğuna bağlıdır (bölüm 4).

B portunun mod seçimi için yalnız D2 ayrılmıştır: 0 mod 0, 1 mod 1 demektir. B portunun mod 2'si olmadığı için ikinci bite gerek yoktur. Yani D6 D5'e 01 yazmak A'yı mod 1'e, D2'ye 1 yazmak B'yi mod 1'e, D6 D5'e 1X yazmak A'yı mod 2'ye sokar.

Bit set/reset modunun tek farkı en anlamlı bitin (D7) 0 olmasıdır. D7 = 1 olduğu anda kelime mod seçme kelimesi olarak yorumlanır.

> **Hocanın vurgusu:** Bir entegreyi kontrol kelimesiyle programlama mantığı dersin bütününde geçerlidir. Kesme entegresi, ADC ve DAC entegreleri gibi ileride işlenecek entegrelerin hepsinde de bir kontrol kelimesi olacak.

## 3. Bit set/reset (BSR) modu ve kare dalga örneği

BSR modu yalnız C portu için tanımlıdır. Kelimenin yapısı şöyledir: D7 = 0, D6–D4 önemsiz, D3 D2 D1 değiştirilecek C bitinin numarası (ikilik olarak), D0 ise o bitin 1 (set) mi 0 (reset) mi yapılacağı. Bu mod, handshake mekanizmalarında C portuna atanmış bazı işaretleri (örneğin kesme izin bitlerini) elle 1 ya da 0 yapmak için gerekir.

### 3.1 Örnek (ekrandan, 00:30:00)

Örnekte 8255, 80H adresinden başlayarak ardışık çift adreslere yerleştirilmiştir: A portu 80H, B portu 82H, C portu 84H, kontrol yazmacı 86H. Adreslerin bilinmesi kontrol yazmacının 86H olduğunu bulmak için önemlidir; BSR kelimesi de kontrol yazmacına yazılır.

İstenenler: (a) PC2 lojik 1 yapılsın; (b) PC6'dan görev oranı (duty cycle) %66 olan bir kare dalga üretilsin. Slayttaki kod:

```asm
MOV AL, 00000101B
OUT 86H, AL

AGAIN   MOV AL, 0xxx1101
        OUT 86H, AL
        CALL Delay
        CALL Delay
        MOV AL, 0xxx1100
        OUT 86H, AL
        CALL Delay
        JMP AGAIN
```

(a) şıkkının çözümü: D7 = 0 ile BSR seçilir. D3 D2 D1 = 010, yani 2 numaralı bit (PC2) seçilir. D0 = 1 ile bit set edilir. Sonuç 00000101B = 05H'dir. Bu değer 86H adresine gönderilince PC2 = 1 olur.

(b) şıkkının çözümü: D3 D2 D1 = 110 = 6, yani PC6 seçilir. `0xxx1101` PC6'yı 1, `0xxx1100` 0 yapar (x bitleri önemsizdir).

- PC6 = 1 yapılır, sonra `Delay` iki kez çağrılır. Bu sürede çıkışta değişiklik olmaz, PC6 iki gecikme süresince 1 kalır.
- PC6 = 0 yapılır, `Delay` bir kez çağrılır; PC6 bir gecikme süresince 0 kalır.
- `JMP AGAIN` ile başa dönülür.

Böylece periyot üç gecikme süresidir; bunun ikisi yüksek, biri alçaktır. Görev oranı $2/3 \approx \%66$'dır. Hoca slayta iki yüksek, bir alçak bölmeli bir dalga çizdi (ekrandan, 00:30:00). `Delay`, işlemcide bir zaman gecikmesi oluşturan bir alt programdır; içeriği gösterilmedi.

Hoca, C portuna doğrudan veri yazmanın da mümkün olduğunu, ama BSR'nin asıl ileride C portundaki handshake işaretlerini tek tek 1 ya da 0 yapmak için kullanılacağını söyledi.

## 4. Mod 1: el sıkışmalı (handshake) giriş/çıkış

Mod 1'de iletişim tek yönlüdür: bir port gönderirken öteki alır. A ve B portları ayrı ayrı mod 1 için programlanır. 8 bitlik veri, C portundan gelen kontrol işaretleriyle birlikte aktarılır.

### 4.1 Blok diyagramı ve kontrol kelimeleri (ekrandan, 00:35:00)

Slayttaki dört durum, ilgili kontrol kelimesi ve C portu uçları:

| Durum | Kontrol kelimesi (D7…D0) | C uçları |
|---|---|---|
| A giriş, mod 1 | `1 0 1 1 1/0 x x x` | PC4 = $\overline{STB_A}$ (giriş), PC5 = $IBF_A$ (çıkış), PC3 = $INTR_A$; PC6, PC7 = I/O (D3: 1 giriş, 0 çıkış) |
| A çıkış, mod 1 | `1 0 1 0 1/0 x x x` | PC6 = $\overline{ACK_A}$ (giriş), PC7 = $\overline{OBF_A}$ (çıkış), PC3 = $INTR_A$; PC4, PC5 = I/O (D3: 1 giriş, 0 çıkış) |
| B giriş, mod 1 | `1 x x x x 1 1 x` | PC2 = $\overline{STB_B}$, PC1 = $IBF_B$, PC0 = $INTR_B$ |
| B çıkış, mod 1 | `1 x x x x 1 0 x` | PC2 = $\overline{ACK_B}$, PC1 = $\overline{OBF_B}$, PC0 = $INTR_B$ |

Her blokta bir INTE (kesme izni) bayrağı vardır: A tarafında INTE A, B tarafında INTE B. INTE ile handshake bayrağı (girişte IBF, çıkışta OBF) bir VE kapısına girer, çıkışı INTR ucudur. Girişte işlemcinin $\overline{RD}$, çıkışta $\overline{WR}$ işareti bloğa bağlıdır.

Hoca slayttaki bir hatayı düzeltti: B girişinin strobe ucu slaytta $\overline{STB_A}$ yazıyordu; doğrusu $\overline{STB_B}$'dir.

Kontrol kelimesi şöyle okunur: D7 her durumda 1'dir, çünkü 0 olsa BSR'ye girilir. A için D6 D5 = 01 mod 1'i seçer; D4 = 1 A'nın giriş, D4 = 0 çıkış olduğunu söyler. B için D2 = 1 mod 1'i seçer; D1 = 1 giriş, 0 çıkıştır.

### 4.2 C portunun hangi bitleri serbest kalır?

Mod 0'da D3, C'nin üst dört bitinin (PC7–PC4) yönünü belirliyordu. Mod 1'de A giriş iken PC4 ve PC5 handshake işaretidir, bu yüzden D3 yalnız PC6 ve PC7'nin yönünü belirler. A çıkış iken PC6 ve PC7 handshake işaretidir, D3 yalnız PC4 ve PC5'in yönünü belirler. PC3 her iki durumda da $INTR_A$'dır. PC0, PC1, PC2 ise B portuna ayrılmıştır; B tarafında genel amaçlı kullanılabilecek bir C biti kalmaz. Sonuç olarak C portundan genel amaçlı yalnız iki bit kullanılabilir ve bunların hangileri olduğu A'nın yönüne bağlıdır.

**Soru:** Sol üstteki (A giriş) blokta görülen PC6, PC7 ve öbür bloktaki PC4, PC5'in handshake ile ilgisi var mı?

**Cevap:** Yok. Bunlar "şu iki pin boşta, istediğin gibi kullan" demektir; örneğin buraya bir buton bağlanabilir. Ama hangi ikilinin boşta olduğu A'nın yönüne bağlıdır. A giriş iken PC4 ya da PC5 genel amaçlı kullanılırsa handshake sinyalleri yanlış algılanır ya da yanlış üretilir.

Hoca bunu bir senaryoyla açıkladı. A portundan handshake ile okuma yapılıyor ve C portuna bir buton bağlanacak. Buton yanlışlıkla PC4'e bağlanırsa, butona basıldığında gelen 0, karşı taraftan beklenen $\overline{STB_A}$ işaretinin yerine geçer. Karşı taraftan haber beklenirken dışarıdan sahte bir strobe gönderilmiş olur; 8255 "veri geldi" sanar ve iletişim karışır.

> **Hocanın vurgusu:** Bu, çok yapılan bir hatadır. A giriş ise butonu yalnız PC6 veya PC7'ye, A çıkış ise yalnız PC4 veya PC5'e bağlayın; diğer uçlar görevlidir. A ile B arasında handshake kurarken de alıcının IBF'i gönderenin ACK'ına, gönderenin OBF'i alıcının STB'sine karşılıklı gelmelidir.

### 4.3 İşaretlerin anlamı

Hoca işaretleri bir konuşma gibi anlattı:

- $\overline{STB}$ (strobe, giriş): karşı taraftan gelir; "sana bir veri gönderdim, tamponuna (latch) aldın mı?" demektir.
- IBF (input buffer full, çıkış): 8255'in cevabıdır; "evet, veriyi aldım" demektir.
- $\overline{OBF}$ (output buffer full, çıkış): "veriyi yola koydum, aldın mı?" demektir.
- $\overline{ACK}$ (acknowledge, giriş): karşı tarafın "veriyi aldım, yol açık" cevabıdır.

Girişte STB ve IBF birlikte, INTE de açıksa (1), VE kapısından kesme oluşur. İşlemci kesmeyi alınca okuma yapar. Çıkışta ise karşı taraftan ACK gelmeden yeni veri gönderilmez. Böyle olmasaydı karşı taraf hazır değilken de yazılır ve veriler üst üste binerdi; handshake eşzamanlılığı sağlar.

A ve B'nin farkı: A, giriş ve çıkış için farklı C uçları kullanır (girişte PC4, PC5; çıkışta PC6, PC7). Bu yüzden ikisi birleştirilince A portu çift yönlü çalışabilir; mod 2 bu fikre dayanır. B ise giriş ve çıkışta aynı uçları (PC1, PC2) kullanır; bu yüzden B çift yönlü olamaz.

## 5. Mod 1 zamanlama diyagramları

### 5.1 Giriş zamanlaması (ekrandan, 00:50:00)

Diyagramdaki işaretler: $\overline{STB}$, IBF, INTR, $\overline{RD}$ ve "input from peripheral" (çevre biriminden gelen veri). Amaç, porta veri geldiğinde bir kesme üretip işlemcinin okumasını tetiklemektir; böylece işlemci portu sürekli denetlemez, veri geldiğinde okur.

1. Çevre birimi veriyi giriş hattına koyar ($t_{PS}$: verinin strobe'dan önce hazır olma süresi).
2. $\overline{STB}$ 0'a düşer ("sana veri gönderdim"). $t_{SIB}$ sonra IBF 1 olur ("aldım"). Buradaki gecikme 8255'in o portunun müsait olmasına bağlıdır; müsait değilse biraz bekletir.
3. $\overline{STB}$ kısa bir darbedir ($t_{ST}$), sonra tekrar 1'e çıkar. Veri $t_{PH}$ kadar daha hatta tutulur.
4. $\overline{STB}$ = 1, IBF = 1 ve INTE = 1 olunca, $t_{SIT}$ sonra INTR 1 olur.
5. İşlemci kesmeyle okumaya başlar, $\overline{RD}$ 0 olur. $t_{RIT}$ sonra INTR 0'a iner.
6. Okuma bitip $\overline{RD}$ 1'e dönünce $t_{RIB}$ sonra IBF 0 olur. Böylece yeni bir strobe ile süreç tekrarlanabilir.

> **Hocanın vurgusu:** Kesme, strobe yeniden yükseldikten sonra IBF = 1 iken oluşur; strobe düşükken oluşmaz. İçeride A portu için INTE A'nın da 1 yapılmış olması gerekir; üçü birden 1 olunca kesme oluşur.

**Soru:** En alttaki kısımda, STB, IBF ve kesmeden önce veri gönderilmeye çalışılıyor gibi görünüyor; öyle mi?

**Cevap:** Evet, veri girişe konmuş ve tamponda (latch) bekliyor. Henüz okunmadı, çünkü okuma sinyali gelmedi. Giriş verisi hemen alınsaydı bu basit I/O olurdu. Burada bakılan, karşı taraftan gelen STB ucudur (karşı tarafın OBF'i buraya bağlanır). STB ile IBF üretilir, ardından STB yükselir; ikisi 1 iken kesme oluşur, kesme okumayı tetikler, okuma bitince IBF sıfırlanır.

### 5.2 Çıkış zamanlaması (ekrandan, 00:55:00)

Diyagramdaki işaretler: $\overline{WR}$, $\overline{OBF}$, INTR, $\overline{ACK}$ ve OUTPUT.

1. İşlemci $\overline{WR}$ ile veriyi porta yazar; çıkış hattında yeni veri belirir. $\overline{WR}$'nin düşmesinden $t_{WIT}$ sonra INTR 0'a iner.
2. $\overline{WR}$ yükseldikten $t_{WOB}$ sonra $\overline{OBF}$ 0 olur: "karşıya veri var, alabilecek misin?"
3. Karşı taraf veriyi alınca $\overline{ACK}$'yı 0 yapar. $t_{AOB}$ sonra $\overline{OBF}$ 1'e döner.
4. $\overline{ACK}$ 1'e döndükten $t_{AIT}$ sonra INTR 1 olur; işlemciye "veri karşıya aktarıldı" bilgisi gider ve yeni yazma yapılabilir.

Hoca bunun anlamını şöyle açıkladı: işlemci saniyede çok sayıda veri gönderebilir ama karşı taraf o hızda alamayabilir. Handshake yoksa işlemciye "dur, daha yazma" denemez ve bazı veriler kaybolur. Handshake'te ACK ne kadar geç gelirse veri hatta o kadar uzun kalır ve yeni yazma komutu o kadar bekler.

## 6. Mod 1 durum kelimesi ve iki portun birbirine bağlanması

### 6.1 Durum kelimesi (ekrandan, 01:00:00)

Mod 1'de C portu okunduğunda elde edilen değer, handshake işaretlerinin durumunu gösterir. Hoca bunu kontrol kelimesinden ayırmak için "durum kelimesi" (status word) diye adlandırdı. Bu bitlere bakarak karşı tarafın veriyi alıp alamayacağı, beklemek gerekip gerekmediği anlaşılır.

| Bit | D7 | D6 | D5 | D4 | D3 | D2 | D1 | D0 |
|---|---|---|---|---|---|---|---|---|
| Giriş | I/O | I/O | $IBF_A$ | $INTE_A$ | $INTR_A$ | $INTE_B$ | $IBF_B$ | $INTR_B$ |
| Çıkış | $OBF_A$ | $INTE_A$ | I/O | I/O | $INTR_A$ | $INTE_B$ | $OBF_B$ | $INTR_B$ |

D7–D3 Grup A'ya, D2–D0 Grup B'ye aittir. I/O yazan yerler bölüm 4.2'deki serbest C bitleridir: girişte PC6, PC7; çıkışta PC4, PC5. Bunlar A'nın yönüne göre değişir. Hoca, durum kelimelerinin ders sunumunda bulunduğunu ve ezberlenmesine gerek olmadığını söyledi. Örneğin A girişte IBF 1 olmadan veri gönderilmemesi için durum kelimesinin D5 biti (PC5) okunur.

### 6.2 Yazıcı benzetmesi

Hoca bu tür iletişimin bilgisayar sistemlerinde çok kullanıldığını söyledi ve bilgisayar ile yazıcı arasındaki iletişimi örnek verdi: bir taraf "hazır mısın" diye strobe gönderir, karşı taraf hazır olunca acknowledge gelir ve yazdırma gerçekleşir. Yazıcı meşgulken de "şu an meşgulüm" anlamında bir busy sinyali gönderebilir. Slayttaki okun yönünün ters çizilmiş olabileceğini, verinin CPU'dan yazıcıya gittiğini belirtti.

### 6.3 A ve B portlarının handshake ile bağlanması

Amaç, A portunu mod 1 giriş, B portunu mod 1 çıkış yapıp ikisini birbirine bağlamaktır.

- B'nin "bende veri var, hazır mısın?" işareti olan $\overline{OBF_B}$ (PC1), A'nın strobe girişine, $\overline{STB_A}$ (PC4) ucuna bağlanır. B'de veri olunca OBF 0 olur ve A bunu strobe olarak alır.
- A'nın "veriyi okuyabilirim/aldım" işareti olan $IBF_A$ (PC5), B'nin $\overline{ACK_B}$ (PC2) ucuna bağlanır.

Yazılım tarafında iki kontrol yapılır:

- A tarafında $IBF_A$ denetlenir. IBF henüz uygun durumda değilse B'ye yeni veri yazılsa bile A okuyamaz; bu yüzden işlemciye B'yi bekletmesi söylenir.
- B tarafında ikinci veri gönderilmeden önce durum kelimesinin D1 biti ($OBF_B$) okunur. $\overline{OBF_B}$ tekrar 1 olmadan, yani önceki veri alınmadan yeni veri B portuna yazılmaz.

A'nın ve B'nin giriş/çıkış rolleri değiştirilirse aynı mantık geçerlidir. Hoca bu kontrollerin ilerideki örneklerde yapılacağını söyledi.

> **Ek bilgi (derste anlatılmadı):** Bu bağlantıda B çıkış olduğu için C'nin alt yarısındaki PC0–PC2 B'nin handshake uçlarıdır; A giriş olduğu için PC3–PC5 A'nındır. Böylece aynı 8255 içinde bir port diğerine veri gönderebilir ve her iki taraf da kesmeyle ya da durum kelimesini yoklayarak çalışabilir.

## 7. Mod 2: çift yönlü veri yolu

Slayttaki tanım (ekrandan, 01:05:00):

- Strobed bidirectional bus I/O
- Sadece Grup A mod 2 destekler
- 1 adet 8 bit çift yönlü port (PORTA) ve 5 handshaking kontrol işareti mevcuttur

Mod 2, A portunun kendi üzerinde handshake yapmasıdır. A portundan hem okunur hem yazılır; örneğin önce A'daki değerler okunur, üzerinde işlem yapılır, sonra sonuç yine A'ya yazılır ve okumadan yazılmaması istenir. Bunun için A portunun kendi pinleri arasında handshake gerekir. "Bidirectional bus" buradan gelir.

### 7.1 Mod 2'de kontrol kelimesi

- D7 = 1: mod seçimi.
- D6 D5 = 1X: mod 2 (10 ya da 11 fark etmez).
- D4: A'nın yönünü yazmanın anlamı yoktur, çünkü mod 2 her ikisini de kabul eder; A'nın giriş mi çıkış mı olduğu ayrıca tanımlanmaz.
- D3: hiç kullanılmaz. Mod 1'de A'nın giriş handshake'i PC4, PC5, çıkış handshake'i PC6, PC7 kullanıyordu; mod 2'de ikisi birleştiği için PC3–PC7 handshake'e ayrılır ve C'nin üst yarısı genel amaçlı kullanılamaz.
- D2, D1, D0: B portu mod 2'den etkilenmez. B, mod 0 ya da mod 1 olarak, giriş ya da çıkış biçiminde kullanılabilir. Örneğin B'yi mod 1'de başka bir 8255'in A portuyla handshake yapacak biçimde tasarlamak mümkündür. C'nin alt yarısındaki bitler B'nin moduna göre kullanılabilir.

Hoca, A'yı mod 2 yapınca C'nin bir kısmının durum kelimesi yüzünden kullanılamadığını, ama B portunun iptal olmadığını vurguladı.

### 7.2 Mod 2'de işaretler ve kesme izinleri

İşaretlerin anlamı mod 1'dekilerle aynıdır: strobe "bir veri gönderdim, alabilecek misin?", IBF "alabilirim", ACK karşı tarafın aldığını bildirir, OBF "veri yolda" demektir. Bu işaretlerle okuma mı yazma mı yapılacağı belirlenir ve kesme oluşur.

Mod 2'de iki kesme izni vardır (ekrandan, 01:10:00):

- INTE 1: PC6'nın bit set/reset işlemiyle denetlenir.
- INTE 2: PC4'ün bit set/reset işlemiyle denetlenir.

Bölüm 3'te anlatılan BSR, bu izin bitlerini 1 yapmak için kullanılır; kesmenin çalışması için ilgili bitlerin set edilmesi gerekir. Hoca aynı şeyin mod 1 için de geçerli olduğunu hatırlattı: mod 1'de A giriş için INTE A PC4'tür, B için INTE B PC2'dir; kesme üretebilmek için bunlar BSR ile 1 yapılmalıdır.

> **Ders sonrası not:** Hoca bir yerde mod 2 kesme izinlerini "PC6 ve PC7" diye söyledi; slayta göre doğrusu INTE 1 için PC6, INTE 2 için PC4'tür.

> **Ek bilgi (derste anlatılmadı):** Mod 2'de A portunun beş handshake işareti büyük olasılıkla şöyledir: PC3 = INTR_A, PC4 = $\overline{STB_A}$, PC5 = IBF_A, PC6 = $\overline{ACK_A}$, PC7 = $\overline{OBF_A}$. Yani mod 1'deki giriş ve çıkış uçlarının birleşimidir; slayttaki "5 handshaking kontrol işareti" bunlardır.

## 8. Proteus örneği: tuş takımı, yedi parçalı gösterge ve adres çözümü

Hoca dersin sonunda bir Proteus örneğini (8086 Demo Board) açtı. Kodun ayrıntılı izahı sonraki derse bırakıldı; bu derste devre, çalışma ve adres çözümü ele alındı (ekrandan, 01:15:00).

### 8.1 Devrenin işlevi

Devrede bir tuş takımı (keypad) ve yedi parçalı bir gösterge (seven segment display) vardır. Tuş takımında basılan tuşun indisi (0, 1, 2, … gibi) göstergede görünür. Tuş takımı ile 8255 arasında bir sürücü/kodlayıcı entegre (MM74C922) bulunur: tuş takımı satırlarını sürüp sütunlarını okur, basılan tuşa karşılık 4 bitlik bir ikilik sayı üretir. Bu değer A portundan okunur, B portundan da göstergeye hangi indis olduğu yazılır.

Bu iş handshake'siz de yapılabilirdi: basılan tuş tespit edilip doğrudan göstergeye yazılabilirdi. O zaman bir `for` döngüsüyle port sürekli okunacak, kesme tabanlı bir yapı olmayacaktı. Örnek, kesme yapısını göstermek için handshake ile kurulmuştur.

Simülasyon çalıştırıldığında tuşa basıldıktan sonra değer göstergeye biraz geç gelir. Bunun nedeni hem devrenin çalışma frekansının, iletişim hatları rahat izlensin diye düşürülmüş olması hem de handshake sürecidir: bir taraf strobe yapar, öteki ACK gönderir, IBF tetiklenir, sonra kesme oluşur ve işlemci ilgili sayıyı porta yazar. Tuş takımının bazı tuşları (9'un üstü) bu örnekte kullanılmamıştır.

Hoca handshake'in neden gerekli olabileceğini bir hesap makinesi örneğiyle anlattı: 3 + 5 gibi bir işlem için önce ilk sayı okunup bir değişkene atanır, sonra operatör, sonra ikinci sayı okunur ve "=" gelince toplam ekrana yazılır. "Biri geldi, ikincisi geldi, operatör geldi, sonra toplamı yazdım" sırası bir handshake mekanizması gerektirir. Örnek buna hazırlık olarak kurulmuştur.

### 8.2 Adres çözümü (ekrandan, 01:20:00)

- 8255'in $\overline{CS}$ ucu, 74154 (4'ten 16'ya kod çözücü) entegresinin IO1 çıkışına bağlıdır.
- 74154'ün A, B, C, D girişlerine A9, A10, A11, A12 adres bitleri bağlıdır. IO1'in 0 olması için girişlerin 0001 olması gerekir; yani A9 = 1, A10 = A11 = A12 = 0.
- Kod çözücünün iki etkinleştirme ucu (E1, E2) evrik etkindir. Biri M/$\overline{IO}$ işaretinin evriğine bağlıdır (G/Ç erişimi). Diğerine A13, A14, A15'in NOR'u (7427) bağlıdır; hoca bunun A13–A15'in üçünün de 0 olmasını gerektirdiğini söyledi. <!-- BELİRSİZ: Hoca NOR çıkışının ayrıca evrildiğini söyledi; karede 7427 çıkışının E2'ye doğrudan mı bir evirici üzerinden mi gittiği net okunmuyor. -->
- 8255'in A0 ve A1 uçlarına işlemcinin A1 ve A2 adres bitleri bağlıdır. A0 kullanılmadığı için portlar çift adreslerdedir.
- A3–A8 bağlı değildir; 0 kabul edilir.

Hoca adres bitlerini slayta `0000 0000 0010 0000 0110` diye yazdı ve A9'u işaretledi (ekrandan, 01:20:00). Buna göre adresler:

| Yazmaç | A2 A1 | Adres |
|---|---|---|
| A portu | 00 | 200H |
| B portu | 01 | 202H |
| C portu | 10 | 204H |
| Kontrol yazmacı | 11 | 206H |

Hoca önce kod çözücünün çıkışını IO0 sanıp adresi bulamadı; sonra 8255'in IO1'e bağlı olduğunu, bunun için A9'un 1 olması gerektiğini fark edip düzeltti.

> **Hocanın vurgusu:** Adres çözümlemesinde dikkatli olun; çıkışı yanlış okumak adresi tamamen değiştirir.

### 8.3 Kontrol kelimesi

Devrede A portu mod 1 giriş, B portu mod 1 çıkıştır. Kelime adım adım kurulur:

- D7 = 1 (mod seçimi).
- D6 D5 = 01 (A mod 1).
- D4 = 1 (A giriş).
- D3: C'nin serbest üst bitleri kullanılmamış, önemsiz.
- D2 = 1 (B mod 1; handshake yapılacak).
- D1 = 0 (B çıkış).
- D0: önemsiz.

Önemsiz bitler 0 alınırsa kelime $10110100_2 = \text{B4H}$ olur ve 206H adresine gönderilir. Bu, handshake'i başlatan kısımdır. <!-- BELİRSİZ: Altyazıda sonuç "11 oldu" diye geçiyor; hocanın söylediği değer karede görünmüyor. B4H hesapla bulundu. -->

Programda bundan sonra gönderilen 09H, 05H gibi değerlerin anlamı ve kodun geri kalanı sonraki derse bırakıldı. Programın sonunda A portu okunur.

> **Ek bilgi (derste anlatılmadı):** BSR kelimesi olarak 09H = 00001001B, PC4'ü set eder; 05H = 00000101B, PC2'yi set eder. Bölüm 7.2'ye göre bunlar büyük olasılıkla mod 1'de A girişinin INTE A (PC4) ve B'nin INTE B (PC2) kesme izinlerini açmak için gönderilmiştir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00): 8255, 80H adresinden başlayarak ardışık çift adreslere yerleştirilmiştir. BSR modunu kullanarak (a) PC2'yi lojik 1 yapın; (b) PC6'dan görev oranı %66 olan bir kare dalga üretin.

> **Çözüm (derste verildi):** Kontrol yazmacı 86H'dir. (a) `MOV AL, 00000101B` / `OUT 86H, AL`: D7 = 0 BSR, D3–D1 = 010 PC2, D0 = 1 set. (b) `AGAIN: MOV AL, 0xxx1101` / `OUT 86H, AL` / `CALL Delay` / `CALL Delay` / `MOV AL, 0xxx1100` / `OUT 86H, AL` / `CALL Delay` / `JMP AGAIN`. PC6 iki gecikme 1, bir gecikme 0 kalır; görev oranı $2/3 \approx \%66$.

**Soru 2** (derste sözlü, 00:45:25): A portundan port C üzerinden gelen bir butonla tetiklenen handshake ile okuma yapılacak. A portu giriş iken C portunun hangi uçlarına buton bağlanabilir?

> **Çözüm (derste verildi):** Yalnız PC6 ve PC7. PC4 ($\overline{STB_A}$) ve PC5 ($IBF_A$) handshake için görevlidir; PC4'e bağlanan buton sahte bir strobe üretir. A çıkış olsaydı yalnız PC4 ve PC5 kullanılabilirdi.

**Soru 3** (ekrandan, 01:20:00): Proteus devresinde 8255'in $\overline{CS}$ ucu 74154'ün IO1 çıkışına, 74154'ün girişleri A9–A12'ye bağlı; A13–A15 0 olmalı; 8255'in A0, A1 uçları işlemcinin A1, A2 bitlerine bağlı. Port ve kontrol yazmacı adresleri nedir? A portu mod 1 giriş, B portu mod 1 çıkış için kontrol kelimesi nedir?

> **Çözüm (derste verildi; kontrol kelimesinin sayısal değeri hesapla bulundu):** IO1 için A12 A11 A10 A9 = 0001, yani A9 = 1. Adresler A = 200H, B = 202H, C = 204H, kontrol = 206H. Kontrol kelimesi `1 01 1 x 1 0 x`; önemsiz bitler 0 alınırsa 10110100B = B4H.

## Dersin Toparlaması

Bu derste 8255'in mod 0 dışındaki çalışma biçimleri işlendi. Mod 1'de A ve B portları tek yönlü olarak handshake ile çalışır; C portunun bitleri STB, IBF, OBF, ACK ve INTR işaretlerine ayrılır, genel amaçlı yalnız iki C biti kalır ve bunlar A'nın yönüne bağlıdır. Zamanlama diyagramları, girişte strobe ve IBF ile, çıkışta OBF ve ACK ile kesmenin ne zaman oluştuğunu gösterir. Kesmenin çalışması için INTE bitleri BSR ile set edilmelidir; BSR, D7 = 0 olan ve C portunun tek bir bitini değiştiren kelimedir. Mod 1 durum kelimesi, yazılımın karşı tarafın hazır olup olmadığını denetlemesini sağlar. Mod 2 ise yalnız A portunu çift yönlü yapar ve PC3–PC7'yi handshake için kullanır.

Proteus örneğinde tuş takımı ile yedi parçalı gösterge arasında mod 1 handshake kuruldu, 8255'in adresleri 74154 kod çözücüsünden 200H–206H olarak bulundu ve kontrol kelimesi oluşturuldu. Programın geri kalanının ve gönderilen BSR kelimelerinin izahı sonraki derse bırakıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
