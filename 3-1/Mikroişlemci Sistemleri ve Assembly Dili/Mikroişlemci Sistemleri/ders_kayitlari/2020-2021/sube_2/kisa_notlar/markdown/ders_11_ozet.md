# Ders 11 Çalışma Özeti: DAC ve ADC Dönüştürücüler (DAC0830, ADC0804) ve Kesmelere Giriş

## Genel Konular

- Analog ve dijital sinyaller, dönüşüm ihtiyacı
  - Fiziksel dünyada ölçülen büyüklükler (sıcaklık gibi) analogdur: zamanda sürekli değişir. "23 derece" dediğimiz değer aslında o anda 23,332 gibi bir değerdir ve bir milisaniye sonra değişir.
  - Mikroişlemci dijital bir sistemdir. Analog sinyali işlemek için önce ayrık (discrete) hale getirmek, yani örneklemek ve kuantalamak gerekir.
  - Zamanda sürekli / zamanda ayrık (continuous in time / discrete in time) ve genlikte sürekli / genlikte ayrık sinyal türleri ayrılır. Mikroişlemcinin kullanabilmesi için sinyal bir şekilde ayrık biçime getirilmelidir.
  - Örnek akış (ekrandan, 00:10:00): Fiziki dünya → sıcaklık (analog) → transducer → elektriksel (analog) → ADC → elektriksel (dijital) → µP → işlenmiş veri (elektriksel-dijital) → DAC → elektriksel (analog) → transducer → fan hızı (analog) → fiziki dünya.
    - Sera örneği: ürün 15-18 °C arasında yetişiyor. Sıcaklık 18'i aşarsa mikroişlemci fanı çalıştırır; sıcaklık ne kadar yüksekse DAC çıkışı o kadar yüksek ayarlanır ve DC motor daha hızlı döner.
- DAC (digital to analog converter) devreleri
  - Binary weighted DAC: op-amp'lı toplayıcı devre. MSB girişi R, ortadaki 2R, LSB 4R üzerinden bağlanır; geri besleme direnci $4R/7$'dir (ekrandan, 00:15:00).
    - $V_{out} = -R_f\left(\dfrac{V_{MSB}}{R} + \dfrac{V_{2}}{2R} + \dfrac{V_{LSB}}{4R}\right)$, $R_f = 4R/7$.
    - Dezavantaj: bit sayısı arttıkça dirençler katlanarak büyür; 16 bit için R'den $2^{15}R$'ye kadar direnç gerekir.
  - R/2R ladder DAC: yalnız R ve 2R değerleri kullanılır; gerilim bölücü (merdiven) mantığıyla MSB'den LSB'ye doğru etkisi yarıya inen gerilimler üretilir (ekrandan, 00:20:00).
- DAC0830 entegresi
  - İçinde R/2R ağı hazırdır; dışarıya yalnız op-amp bağlanır.
  - Pinler: $\overline{CS}$, $\overline{WR1}$, ILE, $\overline{WR2}$, $\overline{XFER}$, DI0-DI7, VREF, RFB, IOUT1, IOUT2 (ekrandan, 00:30:00).
  - Çalışma sırası: $\overline{CS}=0$ ve ILE=1 iken $\overline{WR1}$ sıfıra çekilerek veri giriş latch'ine alınır, $\overline{WR1}$ tekrar 1 olunca veri latch'lenir. Sonra $\overline{WR2}$ ve $\overline{XFER}$ sıfırken latch'teki veri DAC register'ına geçer.
  - Örnek devrede ILE VCC'ye, $\overline{XFER}$ GND'ye bağlı; $\overline{WR1}$ ve $\overline{WR2}$ aynı $\overline{WR}$ sinyaline bağlı, VREF'e −5 V verilmiş.
- DAC örneği: testere dişi sinyal
  - AL sıfırdan başlatılıp her döngüde artırılır, gecikme sonrası DAC portuna (1000H) yazılır. FFH'dan sonra AL tekrar sıfıra döner. Çıkışta testere dişi sinyal görülür.
- ADC (analog to digital converter) devreleri
  - Parallel (flash) ADC: gerilim bölücüyle oluşturulan referans gerilimleri karşılaştırıcılara (comparator) verilir. Girişten küçük referanslı karşılaştırıcılar 1 verir. Priority encoder en yüksek 1'in indisini ikilik koda çevirir.
  - Ramp (sayıcılı) converter ADC: sayıcı değeri bir DAC ile analog gerilime çevrilir ve girişle karşılaştırılır. Karşılaştırıcı durum değiştirdiği anda sayıcıdaki değer girişin dijital karşılığıdır.
- ADC0804 entegresi
  - Pinler: $\overline{CS}$, $\overline{RD}$, $\overline{WR}$, CLK IN, $\overline{INTR}$, A GND, D GND, VREF/2, CLK R, VIN+, VIN−, DB0 (LSB)-DB7 (MSB) (ekrandan, 00:35:00).
  - Dönüşüm bitince $\overline{INTR}$ sıfıra düşer. Bu uç 74125 üç durumlu tamponla AD7 hattına bağlanır; tamponun yetki ucu $\overline{IO2}$'dir.
  - Adresler: $\overline{IO1}$ (CS) 0200H, $\overline{IO2}$ (INTR kontrolü) 0400H.
- Kesmelere giriş
  - Polling ile kesme farkı; yazılımsal (INT, INT 0, INT 3) ve donanımsal (INTR, NMI) kesmeler, INTA onay sinyali, IF ve TF bayrakları, IRET.
  - Kesme vektör tablosu: 1024 byte, 256 kesme, her kesmeye 4 byte (2 byte offset/IP, 2 byte segment/CS).
  - Kesme işlemi: PUSHF, IF←0 ve TF←0, PUSH CS, PUSH IP, IP ve CS'ye vektör tablosundaki adres yüklenir (ekrandan, 01:00:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- DAC'de tek, ADC'de iki çevrim
  - DAC'ye veri tek bir yazma işlemiyle gönderilir. ADC'de önce $\overline{CS}$ ile dönüşüm başlatılır, sonra $\overline{INTR}$ kontrol edilip veri ayrı bir okumayla alınır.
- DAC0830'da sinyal sırası
  - $\overline{CS}$ ve ILE uygun olmadan $\overline{WR1}$ kabul edilmez. Veri önce giriş latch'inde tutulur, sonra DAC register'ına aktarılır; tutma yapılmazsa çıkış değişken girişle oynar.
- Gecikme (delay) gerekliliği
  - Analog çıkış üretilirken her değer arasında gecikme konur; DAC çıkışı oturmadan (ekrandaki zamanlama diyagramında $t_S$, ±½ LSB'ye oturma) yeni değer gönderilmez.
- Kesme vektör tablosu yalnız adres tutar
  - Kesme alt programının kendisi tabloya yazılmaz; tabloda alt programın segment ve offset adresi (bir pointer) bulunur.
- Kesmeden dönüşte sıra
  - IRET önce IP'yi, sonra CS'yi, en son bayrak register'ını stack'ten çeker. Bayraklar sıfırlanmadan önce push edildiği için dönüşte IF ve TF eski değerine gelir.

## Kısa Tekrar Notları

- Analog: zamanda sürekli değişen; mikroişlemci için örneklenip kuantalanmalı.
- Transducer fiziksel büyüklüğü elektriksel analog sinyale (ya da tersine) çevirir.
- Binary weighted DAC: R, 2R, 4R girişleri, $R_f=4R/7$; 100 → $-\tfrac{4}{7}V_{in}$, 111 → $-V_{in}$.
- Binary weighted DAC'nin sorunu çok bitte çok büyük direnç oranları; R/2R ladder bunu çözer.
- DAC0830: $\overline{CS}$=0, ILE=1, $\overline{WR1}$ ile latch; $\overline{WR2}$ ve $\overline{XFER}$ ile DAC register'ı.
- 0'dan FFH'a artan sayı → testere dişi; artıp sonra azalan sayı → üçgen dalga.
- Flash ADC: karşılaştırıcılar + priority encoder. Ramp ADC: sayıcı + DAC + karşılaştırıcı.
- ADC0804: dönüşüm bitince $\overline{INTR}$=0; 74125 tampon ile AD7'den okunur, TEST AL,80H ile denetlenir.
- Kesme vektör tablosu: 00000H'den başlayan 1024 byte, 256 tip × 4 byte.
- Tip 0 sıfıra bölme, tip 1 single step, tip 2 NMI, tip 3 breakpoint, tip 4 overflow.
- Intel 00H-1FH tiplerini ayırmıştır; INTR için 20H-FFH kullanılabilir (ekrandan, 01:05:00).
- NMI yükselen kenarda tetiklenir, maskelenemez, tip 2'yi çalıştırır. INTR, IF=1 iken kabul edilir.
- STI/CLI IF bayrağını değiştirir; TF için doğrudan komut yoktur.

## Detaylı Açıklamalar

- Binary weighted DAC hesabı
  - Op-amp'ın eksi girişi sanal topraktır; girişlerden gelen akımların toplamı geri besleme direncinden akar. Yalnız MSB=1 (100) iken çıkış $-\dfrac{4R/7}{R}V_{in} = -\tfrac{4}{7}V_{in}$ olur. Üç bit de 1 iken iletkenliklerin toplamı $\tfrac{1}{R}+\tfrac{1}{2R}+\tfrac{1}{4R}=\tfrac{7}{4R}$ olduğundan çıkış $-V_{in}$, yani en büyük değerdir. Her bit sağa gittikçe ağırlığı yarıya iner (python ile doğrulandı: 000-111 için 0, −1/7, ..., −1 katsayıları).
- R/2R ladder
  - Bütün girişler toprağa bağlıyken soldan sağa 2R ∥ 2R = R, R + R = 2R, 2R ∥ 2R = R... şeklinde ilerlenir ve op-amp'a bağlanan düğümde eşdeğer direnç R olur. Bu yapı kaç bit olursa olsun yalnız iki direnç değeriyle kurulabilir; LSB'ye gidildikçe bitin çıkışa katkısı azalır.
- DAC0830 zamanlama diyagramı (ekrandan, 00:25:00)
  - ILE, $\overline{CS}$ düşük kaldığı süre $t_{CS}$; $\overline{WR}$ darbe genişliği $t_W$; veri $t_{DS}$ kadar önce geçerli olmalı ve $t_{DH}$ kadar tutulmalı. Çıkış akımı (IOUT1, IOUT2) $t_S$ süresinde ±½ LSB'ye oturur.
- ADC0804 örnek kodu (ekrandan, 00:40:00)

```text
TEKRAR:
    MOV DX, 0200H
    MOV AL, 00H
    OUT DX, AL          ; IO1: CS + WR -> dönüşümü başlat
    MOV DX, 0400H
INTR_KONTROL:
    IN  AL, DX          ; IO2: 74125 üzerinden INTR -> AD7
    TEST AL, 80H
    JNZ INTR_KONTROL    ; AD7 = 1 ise dönüşüm sürüyor
    MOV DX, 0200H
    IN  AL, DX          ; dijital sonucu oku
    CALL DELAY
    JMP TEKRAR
```

  - Ders sonrası not: Hoca bir yerde "D7 pininde 1 olunca kesme oluştu" dedi. Kodda JNZ, AD7=1 iken döngüde kalır; $\overline{INTR}$ aktif düşük olduğu için dönüşüm AD7=0 olunca bitmiş sayılır. Hoca da başka bir yerde sıfırın "kesme oluştu" anlamına geldiğini söyledi.
- Kesme vektör tablosu ve kesme işlemi
  - Her girişin ilk 2 byte'ı offset (IP), sonraki 2 byte'ı segment (CS) değeridir. Tip $n$'nin girişi $4n$ adresindedir; tip 0 00000H-00003H arasını kaplar.
  - Ders sonrası not: Hoca ayrılmış alanı "80H'a kadar, 20 tane" diye hesapladı. 80H byte / 4 = 20H = 32 tiptir; bu, slayttaki 00H-1FH ayrılmış tip aralığıyla uyuşur.
  - Kesme geldiğinde işlemci o anki komutu bitirir, kesme türünü denetler, bayrakları push eder, IF ve TF'yi sıfırlar (iç içe INTR ve single step engellenir), CS ve IP'yi push eder ve vektör tablosundaki adrese atlar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
