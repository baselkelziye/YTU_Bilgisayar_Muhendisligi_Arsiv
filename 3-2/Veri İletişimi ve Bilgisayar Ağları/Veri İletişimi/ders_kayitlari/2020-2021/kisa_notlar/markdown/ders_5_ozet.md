# Ders 5 Çalışma Özeti: Veri Bağı Protokolleri, Byte Yönelimli Protokoller ve HDLC Çerçeve Yapısı

## Genel Konular

- Veri bağı protokolleri ve veri bağı denetiminin görevleri
  - Protokol, veri akışı sırasında gereken işlemleri yapmak için konmuş kurallar bütünüdür (ekrandan, 00:20:00). İki taraf aynı protokolü bilmezse iletişim kurulamaz; hoca bunu iki kişinin tokalaşmasına ve farklı kültürlerdeki selamlaşmaya benzetti.
  - Veri bağı denetiminin bileşenleri yazılım ve donanımdır (UART/USART) (ekrandan, 00:25:00).
  - Görevleri: senkron iletim (fiziksel düzeyde ortak saat sinyali, mantıksal düzeyde özel bit ya da bit dizileri), akış kontrolü, hata kontrolü ve iletim kuralları (kim gönderici, kim alıcı; çerçeve veri için mi kontrol için mi).
  - Kontrol amaçlı bit dizisi, verinin içinde de aynen geçebilir. Bunun karışmaması sorununa **veri saydamlığı (data transparency)** denir.
- Protokollerin sınıflandırılması
  - Protokoller asenkron ve senkron olarak ikiye ayrılır. Senkron protokoller byte yönelimli (karakter yönelimli) ve bit yönelimli olarak ikiye ayrılır.
  - Asenkron protokoller daha eskidir; genellikle evdeki modemle haberleşmede kullanılır. Başlangıç ve bitiş bitleriyle mantıksal senkronizasyon sağlanır. Bloklar arasındaki boşluklar değişkendir; senkronizasyon için eklenen bitler ve boşluklar iletimi yavaşlatır. <!-- BELİRSİZ: slayttaki asenkron protokol listesinin kareye bakılamadı, adları altyazıdan çıkmıyor. -->
  - Senkron protokollerde başlangıç ve bitiş bitleri yerine bayraklar (FLAG) kullanılır: senkronizasyon öncülü (SYN) ve senkronizasyon ardılı (EOT) bit dizileri. Daha hızlı oldukları için LAN, MAN ve WAN teknolojilerinde kullanılırlar (ekrandan, 00:30:00).
- Byte (karakter) yönelimli senkron protokoller
  - Veri ASCII ya da EBCDIC gibi bir kodla karakter karakter gönderilir; bu yüzden karakter yönelimli de denir (ekrandan, 00:35:00).
  - Kontrol karakterleri: SYN, PAD, DLE, ENQ, SOH, STX, ITB, ETB, ETX, EOT, BCC, ACK0, ACK1, WACK, TTD, RVI, NUL (tablo aşağıda).
  - Veri çerçevesi: SYN SYN SOH Header STX Data ETX BCC. BCC, LRC ise 1 byte, CRC ise 2 byte'tır.
  - Veri saydamlığı için kontrol karakterlerinin önüne DLE (Data Link Escape) konur. Verinin içinde DLE geçerse önüne bir DLE daha eklenir; alıcı baştaki DLE'yi atar.
  - Çok bloklu çerçevede bloklar arasında ITB, son blokta ETX kullanılır; her bloğun arkasında BCC vardır. ACK blok başına değil çerçeve başına gelir.
  - Kontrol çerçevesi: SYN SYN, diğer kontrol bilgileri, BCC.
  - BSC (Binary Synchronous Communication): IBM'in geliştirdiği, byte yönelimli yapının kullanıldığı yöntem. Noktadan noktaya ve çok noktalı bağlantılara uygundur, yarı çift yönlü çalışır, dur-bekle ARQ ve akış kontrolü kullanır, koda bağımlıdır.
- Bit yönelimli senkron protokoller
  - Günümüzde kullanılan yaklaşımdır. Küçük çerçeveye daha çok bilgi sığar, veri saydamlığı sorunu daha azdır.
  - Ailesi: SDLC, HDLC, LAPB, LAPD, LAPM (ekrandan, 01:20:00). Çoğu ISO'nun standartlaştırdığı HDLC'yi temel alır.
  - Noktadan noktaya ve çok noktalı bağlantıya uygundur; yarı ve tam çift yönlü çalışır; kayan pencere kullanır; koddan bağımsızdır.
- HDLC kavramları
  - İstasyon tipleri: birincil (primary), ikincil (secondary), birleşik (combined).
  - Yapılandırma: dengeli (balanced) ve dengesiz (unbalanced). Dengesizde bir birincile birden çok ikincil bağlıdır.
  - İletişim modları: NRM (Normal Response Mode), ARM (Asynchronous Response Mode), ABM (Asynchronous Balanced Mode).
- HDLC çerçeve yapısı
  - Üç çerçeve tipi: I-Frame (kullanıcı verisi ve ilgili kontrol bilgisi), S-Frame (hata ve akış kontrolü), U-Frame (sistem yönetimi) (ekrandan, 01:25:00).
  - Alanlar: Flag, Address, Control, Information, FCS, Flag.
  - Flag 8 bittir: `01111110`. Çerçevenin başını ve sonunu belirler, senkronizasyonu sağlar (ekrandan, 01:30:00).
  - Bit doldurma (bit stuffing): gönderici art arda beş 1'den sonra araya bir 0 koyar; escape karakterine benzer.
  - Adres alanı ikincil istasyonun numarasıdır, ağ katmanındaki adres değildir. Tek byte adreslemede 7 bit ($2^7$), çok byte adreslemede 14 bit ($2^{14}$) adres alanı vardır. Adres alanı çerçevenin komut mu cevap mı olduğunu da taşır.
  - Kontrol alanı $w=7$ iken 1 byte, $w=127$ iken 2 byte'tır. 127'lik pencere WAN gibi hat gecikmesi yüksek uygulamalarda kullanılır (ekrandan, 01:35:00).
  - Kontrol alanının ilk bitleri çerçeve tipini gösterir: `0` I-Frame, `10` S-Frame, `11` U-Frame.
- I-Frame
  - Yapı: `0 | N(S) (3 bit) | P/F | N(R) (3 bit)`.
  - N(S) gönderilen çerçevenin sıra numarasıdır. N(R) hatasız alımda bir sonraki beklenen çerçevenin numarasıdır (dur-bekle ve kayan pencerede gönderilen "ACK 3" burada taşınır).
- S-Frame
  - Yapı: `1 0 | Code (2 bit) | P/F | N(R)`. Veri taşımaz (ekrandan, 01:40:00).
  - Kodlar: `00` RR (Receive Ready), `01` REJ (Reject, geri dön N), `10` RNR (Receive Not Ready), `11` SREJ (Selective Reject).
  - RR'nin dört kullanımı: ACK, POLL (P=1), REJECT POLL (F=1), ACCEPT SELECT (F=1) (ekrandan, 01:45:00).
  - RNR'nin üç kullanımı: ACK, SELECT (P=1), REJECT SELECT (F=1) (ekrandan, 01:55:00).
  - REJ'de N(R) ve sonrası, SREJ'de yalnız N(R) numaralı çerçeve yeniden istenir.
- U-Frame
  - Yapı: `1 1 | Code (2 bit) | P/F | Code (3 bit)`; $2^5 = 32$ farklı durum (ekrandan, 02:15:00). Oturum denetimi için kullanılır.
  - Beş kategori: mod ayarlama (SNRM, SARM, SABM ve 127'lik uzatılmış sürümleri), numarasız değişim (UP, UI), bağlantı kesme (DISC, RD, DM), başlatma (SIM, RIM) ve diğerleri (FRMR, RSET, XID).
- P/F biti
  - Anlamlı mesajda her zaman 1'dir. Birincil gönderirse Poll (P), ikincil gönderirse Final (F) adını alır (ekrandan, 02:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Byte yönelimli kontrol karakterleri
  - Hoca, karakterlerin anlamlarını açıklatan bir sorunun sınavda sorulabileceğini söyledi. Her karakterin görevi (SOH, STX, ITB, ETB, ETX, EOT, BCC, ACK0/ACK1, WACK, TTD, RVI) bilinmelidir.
- Veri saydamlığı
  - Kontrol karakteri ya da bayrak verinin içinde geçerse alıcı çerçeveyi yanlış böler. Byte yönelimlide DLE, bit yönelimlide bit doldurma bu sorunu çözer.
- Blok ve çerçeve ayrımı
  - Çok bloklu gönderimde her bloğa değil, her çerçeveye bir ACK gelir. Bloklardan biri hatalıysa çerçeve için NAK döner.
- Bit yönelimli protokollerin önemi
  - IEEE 802 ile başlayan standartların hepsi bit yönelimli tarafta olduğu için hoca bu konunun iyi kavranmasını istedi.
- Aynı bit dizisinin farklı anlamları
  - RR ve RNR'nin anlamı, önce hangi sorunun sorulduğuna (poll mu select mi) ve gönderenin birincil mi ikincil mi olduğuna göre değişir. SIM/RIM ve DISC/RD için de aynı durum geçerlidir: kodu kimin, hangi bağlamda gönderdiği önemlidir.
- N(R) alanının yeri
  - "ACK 3 HDLC'de nereye girer?" sorusunun cevabı: I-Frame'in N(R) alanına.
- U-Frame kodunun çözümü
  - Hoca sınavda bir U-Frame bit dizisi verip anlamının sorulabileceğini söyledi.

## Kısa Tekrar Notları

- Protokol: veri akışı sırasında gereken işlemlerin kuralları.
- Veri bağı denetiminin görevleri: senkronizasyon, akış kontrolü, hata kontrolü, iletim kuralları.
- Asenkron: başlangıç/bitiş biti, yavaş. Senkron: bayrak, hızlı; byte ve bit yönelimli.
- Byte yönelimli veri çerçevesi: SYN SYN SOH Header STX Data ETX BCC.
- BCC: LRC 1 byte, CRC 2 byte.
- DLE kontrol karakterinden önce; veride DLE varsa DLE DLE.
- Bloklar arası ITB, çerçeve sonu ETB, son çerçeve ETX, iletim sonu EOT.
- BSC: IBM, yarı çift yönlü, dur-bekle, koda bağımlı.
- Bit yönelimli: HDLC temelli, tam çift yönlü olabilir, kayan pencere, koddan bağımsız.
- Modlar: NRM (birincil başlatır), ARM (hat boşsa ikincil de başlatabilir), ABM (birleşik istasyonlardan herhangi biri).
- Flag `01111110`; beş 1'den sonra 0 doldurulur.
- Kontrol alanı başı: `0` I, `10` S, `11` U.
- S kodları: RR `00`, REJ `01`, RNR `10`, SREJ `11`.
- RR: ACK, POLL, REJECT POLL, ACCEPT SELECT. RNR: ACK, SELECT, REJECT SELECT.
- U-Frame: 5 bit kod, 32 durum. SNRM `00-001`, UP `00-100`, UI `00-000`, SIM/RIM `10-000`.
- P/F her zaman 1: birincilden P, ikincilden F.

## Detaylı Açıklamalar

### Byte yönelimli kontrol karakterleri (ekrandan, 00:35:00)

| Karakter | Açıklama |
|---|---|
| SYN | Synchronous idle: kanalı etkin kılar |
| PAD | Frame PAD: tamamlamak için kullanılır |
| DLE | Data Link Escape: kontrol karakterleri için kaçış karakteri |
| ENQ | Enquiry: istek |
| SOH | Start of Heading: başlığın başlangıcı |
| STX | Start of Text: verinin başlangıcı |
| ITB | End of Intermediate Block: ara bloğun sonu |
| ETB | End of Transmission Block: iletim bloğunun sonu |
| ETX | End of Text: verinin sonu |
| EOT | End of Transmission: iletimin sonu |
| BCC | Block Check Count (LRC 1 byte, CRC 2 byte) |
| ACK0 | Çift numaralı blokların onayı |
| ACK1 | Tek numaralı blokların onayı |
| WACK | Wait Before Transmitting: göndermeden önce bekle |
| TTD | Temporary Text Delay: gönderici tamponunu doldururken geçici bekleme |
| RVI | Reverse Interrupt: acil cevap isteği |
| NUL | Boşlukları doldurma |

- PAD, son parçayı çerçeve boyuna tamamlar. Hoca bunu 107'yi 10'a bölünce 7 kalmasına benzetti: veri parçalara bölününce son parça kısa kalır.
- ACK0 ve ACK1, dur-bekle yöntemindeki data 0 / data 1 sırasının onaylarıdır.
- TTD karşı tarafa "iletim kesilmedi, biraz bekliyorum" der. RVI ise hocanın deyişiyle masaya yumruk vurup "artık cevap ver" demektir.

> **Ders sonrası not:** Hoca bir yerde SYN byte'ını örnek olarak `0100 11111` diye okudu. ASCII'de SYN büyük olasılıkla `0x16 = 00010110` değerindedir; söylenen dizi Whisper ya da sözlü bir hata olabilir.

> **Ders sonrası not:** Hoca anlatımda ara blok sonunu bir yerde "ETB, end of intermediate block" diye söyledi. Slaytta ara bloğun sonu ITB, iletim bloğunun sonu ETB'dir; çok bloklu çerçeve şemasında bloklar arasında ITB kullanılır.

### Veri saydamlığı ve DLE

Veri çerçevesi şöyledir (ekrandan, 00:45:00):

```text
SYN SYN DLE SOH Header DLE STX [ saydam veri ] DLE ETX BCC
```

DLE, kontrol karakterlerini veri içeriğinden ayırmak için STX, ETX, ETB, ITB ve SOH'nin önüne konur. Önünde DLE olmayan bir ETX veri sayılır. Ancak veri, içinde DLE ETX dizisini de taşıyabilir. Hoca bunun olasılığı azalttığını söyledi: ETX'in veride geçme olasılığı %5, önünde DLE bulunma olasılığı da %5 ise ikisinin birlikte görülme olasılığı $0{,}05 \times 0{,}05 = 0{,}0025$, yani %0,25 olur. Çözüm, verideki DLE'nin önüne bir DLE daha koymaktır. Alıcı bir DLE gördüğünde onu atar, ardından gelen karakteri veri olarak alır. Gönderici bunu veriyi gönderilmeden önce tarayarak (hata kontrolü hesaplanırken, sıralı ya da eşzamanlı) yapar.

### Çok bloklu çerçeve (ekrandan, 00:50:00)

```text
SYN SYN SOH Header | STX Data ITB BCC | STX Data ETX BCC
                     Blok 1             Blok 2
```

Büyük veri bloklara bölünür, çünkü veri büyüdükçe hata olasılığı artar. Her bloğun ardından o bloğun BCC'si gelir. Son blokta ITB yerine ETX kullanılır. Alıcı, çerçevedeki bütün bloklar gelince tek bir ACK gönderir; bir blok bile hatalıysa çerçeve için NAK gönderir. Bütün iletim bitince EOT gönderilir. Kontrol çerçevesi ise yalnız SYN SYN, diğer kontrol bilgileri ve BCC'den oluşur (ekrandan, 00:55:00).

### HDLC iletişim modları

| Özellik | NRM | ARM | ABM |
|---|---|---|---|
| Yapılandırma | Dengesiz | Dengesiz | Dengeli (noktadan noktaya) |
| İstasyon tipi | Birincil, ikincil | Birincil, ikincil | Birleşik |
| İletimi başlatan | Yalnız birincil (poll ile) | Birincil ya da hat boşsa ikincil | Herhangi bir birleşik istasyon |

ARM'de ikincil izin beklemeden gönderebilir ama denetim yine birincildedir.

### Bit doldurma ve alıcının kararı

Gönderici veri içinde art arda beş 1 görünce araya bir 0 ekler; böylece veri hiçbir zaman `01111110` bayrağını taşımaz. Alıcı beş 1'den sonra gelen bite bakar: 0 ise bu doldurma bitidir ve atılır. 1 gelirse sonraki bite bakar: 0 ise dizi bayraktır. Daha uzun 1 dizileri hattın kesildiğini (abort) ya da boşta beklediğini (idle) gösterir.

> **Ders sonrası not:** Hoca 15'ten fazla 1 sayılırsa iletimin kesildiğini (abort), daha azsa hattın boşta olduğunu söyledi. Yaygın HDLC tanımında büyük olasılıkla tersi geçerlidir: 7-14 art arda 1 abort, 15 ve daha fazla 1 ise hattın boşta (idle) olduğunu gösterir.

### S-Frame'de RR ve RNR

RR, N(R)'ye kadar olan çerçeveleri onaylar: RR 5, 0-4 numaralı çerçevelerin alındığını ve sıradakinin 5 olduğunu söyler. Birincil RR'yi P=1 ile gönderirse bu bir **poll**dur ("göndereceğin bir şey var mı?"). İkincil gönderecek veri varsa I-Frame'leri F=0 ile gönderir, sonuncusunda F=1 yapar; bu poll'un kabulüdür. Gönderecek bir şeyi yoksa doğrudan RR, F=1 ile cevap verir; bu **reject poll**dur. Birincil RNR'yi P=1 ile gönderirse bu **select**tir ("sana veri göndereceğim"). İkincil RR, F=1 ile cevap verirse **accept select**, RNR, F=1 ile cevap verirse **reject select** olur (ekrandan, 01:55:00). İkincil, birincile karşı geldiği için değil, örneğin tamponu henüz boşalmadığı için reddedebilir.

### U-Frame kodları (ekrandan, 02:20:00 ve 02:30:00)

| Kod | Ad | Anlam |
|---|---|---|
| 00-001 | SNRM | Normal cevap moduna geç (hocanın anlatımıyla) |
| 00-100 | UP (Unnumbered Poll) | Poll isteği |
| 00-000 | UI (Unnumbered Info) | Senkronizasyon için tarih/saat bilgisi değişimi |
| 10-000, P ile | SIM (Set Initialization Mode) | Birinci istasyondan ikinciye başlatma komutu; cevabı UI ile verilir |
| 10-000, F ile | RIM (Request Initialization Mode) | "SIM komutu bekliyorum"; ikinci istasyon SIM almadan mod ayarlama komutuna cevap veremiyorsa kullanılır |

- DISC bağlantıyı başlatan tarafın, RD karşı tarafın bağlantıyı kesme isteğidir; hocaya göre bit dizileri aynıdır, anlamı gönderene göre değişir. DM, mod ayarlamaya olumsuz cevaptır.
- FRMR alınan çerçevede sözdizimsel bir hata olduğunu bildirir; RSET buna karşılık her şeyi baştan başlatır. XID, ikincil istasyonların kendini (adresini) tanıtması içindir; hoca bir alana dağıtılan ve sonradan ağa katılan kablosuz algılayıcıları örnek verdi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
