# Ders 1 Çalışma Özeti: Mikroişlemcilerin Tarihsel Gelişimi ve 8086 Mimarisine Giriş

## Genel Konular

- Bilgisayar mimarilerinin üç çağı
  - Mekanik çağ: abaküs ve Pascal'ın çarklı hesap makinesi gibi elle çalışan hesaplama araçları. Pascal makinesinde sağdaki çark 10 adım döndüğünde soldaki çark otomatik olarak bir adım ilerler; elde bu mekanizmayla taşınır.
  - Elektriksel çağ: çarkların elektrik motoruyla döndürülmesi ve delikli kartların kullanılması. 1896'da Hollerith nüfus sayımı makineleri için Tabulating Machine firmasını kurdu; firma birleşmeler sonunda International Business Machines Corporation (IBM) adını aldı (ekrandan, 00:35:00). Bu çağın sonunda röle tabanlı Z3 makinesi 5 Hz frekansla çalışıyordu.
  - Elektronik çağ: önce vakum tüpleri (Colossus, ENIAC), sonra transistör (1947) ve entegre devre (1958, 1960'larda sayısal entegre devreler).
- Vakum tüplü bilgisayarlar
  - Programlama donanımsaldı: ENIAC'ın programlanması kablo bağlantılarının değiştirilmesiyle yapılıyordu ve pek çok işçinin birkaç günlük çabasını gerektiriyordu (ekrandan, 00:40:00). Bu yüzden bu makineler tek bir probleme özeldi.
  - ENIAC yaklaşık 17 bin vakum tüpü, 30 ton ağırlık ve saniyede 100 bin işlem (yaklaşık 100 kHz) değerlerine sahipti. Vakum tüplerinin ömrü kısa olduğundan sık bakım gerekiyordu.
- Bir mikroişlemciyi değerlendirme ölçütleri (ekrandan, 00:45:00)
  - Kaç bitlik olduğu (iç yazmaç/register boyutu).
  - Adresleme kapasitesi (adres ucu sayısı).
  - Yazmaç (register) sayısı.
  - Komut sayısı (komut seti, instruction set).
  - İşlem frekansı (saniyedeki işlem sayısı).
- Intel mikroişlemcilerin gelişimi
  - 4004 (1971): ilk mikroişlemci; 4 bitlik, adresleme kapasitesi 4096 x 4 bit, 45 komut, 30 gram, saniyede 50.000 işlem, RTL (direnç-transistör lojiği) ile tasarlanmış; oyun ve küçük kontrol sistemlerinde kullanıldı. Ardından daha yüksek frekanslı 4040 geliştirildi (ekrandan, 00:45:00).
  - 8008: 8 bitlik, 16 KB adresleme, 4004'e göre birkaç komut fazlası.
  - 8080 (1973): ilk modern 8 bitlik mikroişlemci; 64 KB adresleme, 8008'e göre yaklaşık 10 kat hızlı, TTL (transistör-transistör lojiği) ile tasarlanmış (ekrandan, 00:50:00).
  - 8085 (1977): 8 bitlik; hocanın aktarımına göre saniyede yaklaşık 769 bin işlem. <!-- BELİRSİZ: altyazıda "769 kHz ... saniyede 769-1230 işlem" geçiyor; slayt karesi yok. -->
  - 8086 (1978) ve 8088 (1979): 16 bitlik; komut yürütme süresi 400 ns (saniyede 2,5 milyon işlem), 1 MB adresleme, 4 veya 6 byte'lık komut kuyruğu, çarpma/bölme komutları, varyasyonlarıyla 20.000'i bulan komut sayısı (ekrandan, 00:55:00). Bugünkü "x86" adı 8086'nın "86"sından gelir.
  - 80286 (1983): 16 MB adresleme, 8086'ya benzer komutlar, 8 MHz saat, saniyede 4 milyon işlem (ekrandan, 01:05:00).
  - 80386 (1986): 32 bit adres yolu, 32 bit veri yolu, 4 GB adresleme (ekrandan, 01:15:00).
- RISC ve CISC
  - RISC (azaltılmış komut seti): az komut, komutları tutmak için az bellek; ama örneğin MUL yoksa çarpma ardışık ADD ile yazılmak zorunda, program uzar.
  - CISC (karmaşık komut seti): çok sayıda komut, karmaşık işler tek satırda; komutların tutulması için ayrı bellek bölgesi gerekir (kod segmenti ve IP). 8086/8088 CISC mimarisindedir (ekrandan, 01:00:00).
- Bit sayısı, veri yolu ve adres yolu
  - İşlemcinin "n bitlik" olması iç yazmaçlarının n bit olması demektir. 16 bitlik yazmaç 0–65535, 8 bitlik 0–255, 4 bitlik 0–15 aralığındaki sayıları tek seferde tutar.
  - Adres ucu sayısı $n$ ise $2^n$ farklı bellek gözü adreslenir. 8086'nın 20 adres ucu vardır: $2^{20} \approx 1$ milyon göz, her göz 1 byte olduğundan 1 MB.
  - Veri ucu sayısı, bir çevrimde (cycle) kaç bitin aktarılacağını belirler. 8086: 16 veri ucu, 16 bit yazmaç, tek çevrimde dolar. 8088: 8 veri ucu, 16 bit yazmaç, iki çevrimde dolar.
  - Karşılaştırma tablosu (ekrandan, 01:20:00):

    | İşlemci | Veri yolu | Register | Adres yolu |
    |---|---|---|---|
    | 8086 (1978) | 16 bit | 16 bit | 20 bit |
    | 8088 (1979) | 8 bit | 16 bit | 20 bit |
    | 80286 (1982) | 16 bit | 16 bit | 24 bit |
    | 80386 (1985) | 32 bit | 32 bit | 32 bit |

- Temel kavramlar
  - CPU: aritmetik-lojik birim (ALU), kontrol birimi ve yazmaçlar.
  - Mikroişlemci farklı işler için programlanabilir; mikrodenetleyici belirli bir iş için programlanmış yapıdır. SoC: işlemci ve çevre birimlerinin tek yonga içinde toplanması.
  - Von Neumann mimarisinde bellek ve işlemci tek bir yol ile bağlanır; Harvard mimarisinde bunlar ayrı yollarla bağlanır.
  - Little-endian/big-endian: çok byte'lık bir sayının (ör. 1234H) belleğe hangi byte'ı önce yazılarak saklanacağı.
  - Veri yolu, adres yolu, kontrol yolu; akümülatör (işlemlerin üzerinden yapıldığı yazmaç).
- 8086 iç yapısı ve yazmaçları (ekrandan, 01:25:00)
  - Blok şemada iki birim vardır: EU (yürütme birimi: AH/AL, BH/BL, CH/CL, DH/DL, SP, BP, DI, SI, geçici yazmaçlar, ALU, bayraklar, EU kontrol) ve BIU (veri yolu arabirim birimi: CS, DS, SS, ES, IP, toplama birimi, 20 bitlik adres yolu, veri yolu, 6 elemanlı komut kuyruğu, yol kontrolü).
  - AX (akümülatör; AH/AL), BX (taban yazmacı, dizi erişimi), CX (sayaç; tekrarlı işlemlerde CX, öteleme/kaydırmada CL tekrar sayısını tutar (ekrandan, 01:30:00)), DX (veri; port numarası).
  - 8 bitlik işlemlerde yarım yazmaç kullanılır: `MOV AL, 128d` (128 = 10000000b).
  - SP (yığın göstergesi, LIFO), BP (taban göstergesi, yığınla), SI/DI (kaynak/hedef indisi, dizi işlemleri).
- Segment yazmaçları ve fiziksel adres (ekrandan, 01:35:00)
  - CS: IP ile; DS: BX, SI, DI ile; ES: DS gibi; SS: BP ve SP ile kullanılır.
  - Fiziksel adres = segment × 10H + ofset. Örnek: DS=1230H, SI=0045H → 12300H + 0045H = 12345H.
  - Segment yazmacı 16 bit olduğundan bir segment $2^{16}$ = 64 KB'lık alan gösterir.
- Bayrak yazmacı
  - CF (işaretsiz taşma), PF (sonuçtaki 1'lerin sayısı çiftse 1), AF (4 bitlik nibble'dan elde), ZF (sonuç sıfırsa 1), SF (sonuç negatifse 1), TF, IF (kesmelere izin), DF (dizi işlemlerinde yön), OF (işaretli taşma).
- Adresleme modları
  - Yazmaç (`MOV BX, AX`), anlık (immediate; onaltılık, ondalık, ikilik sayı ya da karakter), doğrudan (`MOV BX, [1234H]`), yazmaç dolaylı, taban-indis, göreli adresleme; program belleğinde JMP/CALL ile CS:IP; yığın adreslemede PUSH/POP.
- 8086 uç tanımlarına giriş
  - 40 bacaklı bir entegre. 16 veri ve 20 adres ucu ayrı olsaydı 36 bacak gerekirdi; bu yüzden adres ve veri uçları ortak kullanılır. Adres önce gönderilir ve bir tutucu (latch) devrede saklanır, sonra aynı uçlardan veri aktarılır. 16–19 numaralı uçlar yalnız adres içindir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bu derste anlaşılması gereken temel şey: bir işlemcinin kaç bitlik olmasının anlamı ve adres ucu sayısından ne kadar belleğin adreslenebileceği.
  - "n bitlik işlemci" yazmaç boyutunu, adres ucu sayısı $2^n$ ile bellek boyutunu, veri ucu sayısı tek çevrimde aktarılan bit sayısını belirler.
- Ders 8086 üzerinden yürür ve assembly bilgisi gerektirir.
  - Mikroişlemcinin iç yapısını kodlamak için assembly komutlarına (MOV, ADD, SUB, JMP, PUSH, POP) hâkim olmak gerekir.
- 32 bitlik Windows ve 4 GB sınırı
  - 32 adres yolu $2^{32}$ = 4 GB adresler. 64 bitlik işlemci olsa bile 32 bitlik işletim sistemi kurulursa 4 GB'tan fazla bellek kullanılamaz.
- Bayraklar program yazarken sürekli kontrol edilecek.
  - Koşullu atlamalar ve port okuması gibi uygulamalar (ör. sıcaklık belli bir değerin altına inince çıkışı değiştirmek) bayraklara dayanır.
- Komut setinin zenginliği işlemcinin gücünü gösterir.
  - MUL yoksa çarpma tekrarlı toplamayla yapılmak zorundadır.
- 8086 kursta gerçek modda (real mode) kullanılacaktır; 20 adres ucuyla 1 MB doğrudan adreslenir.

## Kısa Tekrar Notları

- Üç çağ: mekanik (abaküs, Pascal), elektriksel (delikli kart, Hollerith, IBM, Z3), elektronik (vakum tüpü → transistör → entegre devre).
- Değerlendirme ölçütleri: bit sayısı, adres kapasitesi, yazmaç sayısı, komut sayısı, işlem frekansı.
- 4004: 4 bit, 4096 x 4 bit ($2^{12}$, 12 adres ucu), 45 komut, RTL.
- 8008: 8 bit, 16 KB. 8080: 8 bit, 64 KB, TTL, 10 kat hızlı.
- 8086: 16 bit veri yolu, 16 bit register, 20 bit adres yolu, 1 MB, 400 ns komut süresi, komut kuyruğu, CISC.
- 8088: 8 bit veri yolu; 16 bit yazmacı iki çevrimde doldurur.
- 80286: 24 bit adres, 16 MB. 80386: 32 bit adres ve veri, 4 GB.
- RISC: az komut, az bellek, uzun program. CISC: çok komut, kısa program, komutlar için bellek.
- Genel amaçlı yazmaçlar: AX, BX, CX, DX (her biri H/L olarak 8 bitlik iki parçaya bölünür).
- Diğerleri: SP, BP, SI, DI; CS, DS, SS, ES; IP; bayraklar.
- Fiziksel adres = segment × 10H + ofset; 1230H:0045H → 12345H.
- Segment 16 bit → 64 KB.
- 8086: 40 bacak; adres ve veri uçları ortak, adres latch ile tutulur.

## Detaylı Açıklamalar

- Adres ucu ve kod çözücü
  - Hoca adres ucunu mantık dersindeki kod çözücü (decoder) ile anlattı. 3 girişli bir kod çözücünün $2^3 = 8$ çıkışı vardır; girişe 110₂ uygulanırsa 6 numaralı çıkış 1 olur ve o çıkışa bağlı bellek bloğu seçilir. 20 adres ucu aynı mantıkla $2^{20} = 1.048.576$ farklı bellek gözünden birini seçebilir. 8086'da her göz 1 byte olduğu için adresleme kapasitesi 1 MB'tır.
  - Aynı hesap geriye de yapılır: 4004'ün kapasitesi 4096 olduğuna göre $2^{12} = 4096$ ile 12 adres ucu vardır.
- Bit sayısının anlamı
  - 16 bitlik bir yazmaç 0'dan 15'e kadar 16 biti tek seferde saklar. Hoca bunu basamaklı toplamaya benzetti: tek basamak tutabilen bir sistem iki basamaklı sayıları basamak basamak toplamak zorundadır; iki basamak tutabilen sistem ikisini birlikte toplar. Bu yüzden 16 bitlik işlemci 65535'e kadar, 8 bitlik işlemci 255'e kadar olan sayılarla tek seferde işlem yapar.
- Veri ucunun anlamı: kendi tasarladığımız X işlemcisi örneği
  - X işlemcisi 8 bitlik (yazmaçları 8 bit), 4 veri ucu ve 10 adres ucu olsun. Yanında her gözü 1 byte olan bir bellek bulunsun.
  - 4 veri ucu olduğu için 1 byte'lık bir gözü okumak ya da yazmak 2 çevrim sürer (önce 4 bit, sonra kalan 4 bit). 8 veri ucu olsaydı 1 çevrim yeterdi.
  - 10 adres ucu $2^{10} = 1024$ bellek gözü adresler.
- 8086 ile 8088 farkı
  - İkisinin de yazmaçları 16 bit, adres yolu 20 bittir. 8088'in 8 veri ucu olduğundan 16 bitlik bir yazmacı doldurmak iki çevrim alır; 8086 tek çevrimde yapar. Bu nedenle 8086 daha çok kullanılmıştır. Veri ucu sayısı artınca bacak sayısı ve kılıf büyür; 8088'deki seçim büyük olasılıkla daha küçük bir tasarım için yapılmıştır.
- Segment mantığı
  - Segment yazmacı, bellekte bir bloğun başlangıcını; ofset (IP, SI, DI, BX, SP, BP) bloğun içindeki yeri verir. Segment 16 bitlik olduğu için 20 bitlik adresi doğrudan tutamaz; 10H ile çarpılıp (bir onaltılık basamak sola kaydırılıp) ofsetle toplanır.
  - Örnekler: DS=1230H, SI=0045H → 12345H (ekrandan, 01:35:00); segment 1000H, ofset 2000H → 12000H; DS=0100H, BX=1000H → 01000H + 1000H = 02000H adresindeki veri AX'e yazılır.
- Bayraklar
  - PF örneği: sonuçta iki tane 1 varsa (çift) PF=1, 1'lerin sayısı tekse PF=0. Bu, karşıya gönderilen verinin bozulup bozulmadığını anlamakta da kullanılabilir.
  - AF yalnız alt 4 bitlik (nibble) kısımdaki eldeyi tutar; CF ise 8 ya da 16 bitlik işlemin taşmasını.
- Yığın ve PUSH/POP
  - Yığın son giren ilk çıkar (LIFO) mantığıyla çalışır. PUSH ve POP 16 bitlik (word, 2 byte) veriyle çalışır; bu yüzden yığın göstergesi her işlemde 2 azalır ya da artar.
- Adres ve veri uçlarının ortak kullanılması
  - 8086'da adres önce ortak uçlardan gönderilir, latch devresi bu adresi tutar, ardından aynı uçlardan veri aktarılır. AD0–AD15 hem adres hem veri taşır; 16–19 numaralı uçlar yalnız adres içindir.
- Ders sonrası notlar
  - Hoca Z3'ün 5 Hz frekansını saniyenin 1/12'si gibi anlattı; doğrusu periyot $T = 1/f = 1/5 = 0{,}2$ s, yani saniyede 5 işlemdir.
  - Hoca Colossus'u Alan Turing'e bağladı; Colossus büyük olasılıkla Tommy Flowers tarafından tasarlandı, Turing'in Enigma çalışması Bombe makinesiyle ilgilidir.
  - Hoca 8086'yı TTL işlemci olarak andı; 8086 büyük olasılıkla NMOS (HMOS) teknolojisiyle üretilmiş, giriş/çıkış seviyeleri TTL uyumlu bir işlemcidir.
  - Hoca 8086'da "virtual mode ve real mode" olduğunu söyledi; 8086'nın yalnız gerçek modu vardır, korumalı ve sanal modlar 80286/80386 ile gelmiştir.
  - Hoca 1 MB, 16 MB ve 4 GB kapasiteleri bir yerde "megabit/gigabit" diye söyledi; doğrusu byte'tır.
  - 8086'da PUSH ve POP yalnız 16 bitlik işlenen alır; `PUSH BL` de `POP BL` de geçersizdir.
  - Slaytlarda 80286 için 1983 ve 1982, 80386 için 1986 ve 1985 yılları geçiyor; büyük olasılıkla doğrusu 80286 için 1982, 80386 için 1985'tir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
