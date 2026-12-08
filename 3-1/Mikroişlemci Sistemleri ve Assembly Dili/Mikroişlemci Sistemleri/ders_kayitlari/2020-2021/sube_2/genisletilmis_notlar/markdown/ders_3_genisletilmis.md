# Ders 3 Genişletilmiş Notu: Basit Giriş-Çıkış Birimleri ve 8255 PPI

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Basit giriş-çıkış birimlerine dönüş
- 2. Basit çıkış birimi: 8 LED ve 0F000H adresi
- 3. Basit giriş birimi: 8 düğme ve düğme okuma döngüsü
- 4. Basit birimlerle ilgili tasarım soruları
- 5. Çevre birimlerinin kontrolü: polling ve interrupt
- 6. 8255 PPI entegresi
- 7. 16 bitlik veri yolunda 8 bitlik çevre birimi
- 8. 8255'in programlanması: kontrol kelimesi ve modlar
- 9. Tuş takımı ve 7 segment gösterge
- 10. Proteus üzerinde 8255 örnekleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Basit giriş-çıkış birimlerine dönüş

Ders, bir önceki derste başlanan basit giriş-çıkış birimleri konusuyla açıldı. Hoca bu konuyu "her şeyin başlangıcı" diye niteledi: mikroişlemciyle donanım kontrol etmenin ve ileride kontrol kelimesiyle entegre programlamanın temeli buradadır. Basit giriş birimi denince bir düğme, basit çıkış birimi denince bir LED kastedilir. LED'in yanması için çıkışa 1 verilir. Düğmede ise normal durum 1'dir, basıldığında hat 0'a çekilir; yani mikroişlemci tarafında kontrol edilen değer 0'dır.

Adreslemenin ne demek olduğu dekoder benzetmesiyle anlatıldı. 3 girişli bir dekoder, girişlerdeki koda göre 8 çıkıştan birini seçer; ama çalışması için önce enable (chip select) ucunun aktif edilmesi gerekir. Bir çevre birimini bir adrese yerleştirmek de aynı şeydir: o adres adres yoluna konduğunda birimin chip select ucunu aktif eden lojiği kurmak. Hafıza birimi, çıkış birimi ya da giriş-çıkış birimi olması bu açıdan fark etmez. Bu yüzden her tasarım sorusunda iki iş birlikte yapılır: donanım ve adres çözümleme.

## 2. Basit çıkış birimi: 8 LED ve 0F000H adresi

### 2.1 Devre

Soru, 8 LED kullanarak 0F000H adresine yerleştirilmiş basit bir çıkış birimi tasarlanmasını istiyor. Ekrandaki devrede 8086'nın (minimum mod) D7-D0 veri hatları bir 74245 entegresinin A0-A7 uçlarına, 74245'in B0-B7 uçları da dirençler üzerinden LED'lere bağlıdır (ekrandan, 00:15:00).

74245 çift yönlü bir tampon (transceiver) entegresidir. Hoca, önceki derste incelenen 74245, 74373 gibi entegrelerin doğruluk tablolarının ezberlenmesine gerek olmadığını, bunların paylaşılan "arayüzler" dokümanında bulunduğunu söyledi. Bilinmesi gereken mantık şudur:

- DIR ucu yönü belirler. DIR = 1 (5V) ise veri A'dan B'ye, DIR = 0 ise B'den A'ya akar (ekrandan, 00:20:00). Yani bu devrede DIR = 1 porta yazmak, DIR = 0 porttan okumak anlamına gelir. Çıkış biriminde DIR 5V'a bağlıdır.
- $\overline{E}$ ucu aktif düşüktür (sembolde bubble vardır). Entegre bu uca 0 geldiğinde çalışır.

### 2.2 Adres çözümleme

0F000H adresi 16 bit olarak yazılırsa:

```text
A15 A14 A13 A12 | A11 ... A0
 1   1   1   1  |  0  ...  0      -> 0F000H
```

$\overline{E}$ ucunu süren eleman bir NAND kapısıdır. NAND çıkışı yalnız bütün girişleri 1 olduğunda 0 olur. Bu yüzden 1 olması gereken A15-A12 kapıya doğrudan, 0 olması gereken A11-A0 ise terslenerek (girişteki bubble'lar) bağlanır. Yalnız adres yolunda 0F000H varken bütün girişler 1 olur, NAND çıkışı 0 olur ve 74245 seçilir (ekrandan, 00:15:00). Hoca, A16-A19 hatlarının da aynı şekilde tersleyerek kapıya katılabileceğini, şekilde yer olmadığı için çizilmediğini ekledi.

Adres hatları tek başına yetmez. Kapıya ayrıca $\overline{WR}+M/\overline{IO}$ sinyali girer (ekrandan, 00:15:00). Bu VEYA sonucu yalnız yazma ($\overline{WR}=0$) ve giriş-çıkış ($M/\overline{IO}=0$) çevriminde 0 olur; birinden 1 gelirse birim seçilmez. Hoca burada şu karşılaştırmayı yaptı: aynı adres lojiği $M/\overline{IO}$ terslenmeden, yani bellek çevrimi için kurulsaydı, aynı adreste bir bellek birimi seçilirdi. Böylece aynı adres değeri hem bellek hem giriş-çıkış için ayrı ayrı kullanılabilir; bu, geçen derste anlatılan yalıtılmış (isolated) G/Ç haritalamasına karşılık gelir.

### 2.3 Programlama: on-off deseni

Sorunun ikinci şıkkı LED'lerde "on-off on-off" deseni oluşturulmasını istiyor. 8 LED için desen 0101 0101 = 55H olur. Program (ekrandan, 00:15:00):

```asm
mov al, 55h
mov dx, 0F000h
out dx, al
```

Önce desen AL'ye yüklenir. Devre fiziksel olarak kurulmuştur ama işlemci LED'lerin hangi adreste olduğunu bilmez; bu yüzden port adresi DX'e yazılır. `out` komutu AL'deki 8 bitlik veriyi DX'in gösterdiği porta yazar. Bu adımdan sonra veri hatlarındaki değer LED'lere yansır.

Hoca bu şemanın yalnız adreslemenin mantığını göstermek için olduğunu vurguladı: 8086'da adres ve veri hatları ortak olduğundan devre bu haliyle çalışmaz, araya latch devresi gerekir.

### 2.4 DX'teki adres 20 bit mi?

**Soru:** `mov dx, 0F000h` komutunda adres 20 bit mi; baştaki 0 başka bir değer olsaydı ne olurdu?
**Cevap:** Adres 20 bit değildir, DX 16 bitlik bir yazmaçtır ve buradaki adres 16 bittir. Baştaki 0, en anlamlı hanesi F, E, C, D gibi bir harf olan onaltılık sayılar için programın (assembler'ın) istediği bir yazımdır; sayının değerine katılan bir hane değildir.

> **Ders sonrası not:** Hoca cevabın devamında A16-A19'un segment bilgisiyle oluştuğunu, DX'in DS segmentinde olduğunu ve fiziksel adresin DS × 10H + DX gibi hesaplandığını söyledi. Doğrusu büyük olasılıkla şudur: `in`/`out` komutlarında segment yazmacı kullanılmaz, DX doğrudan 16 bitlik port adresini verir ve G/Ç çevriminde A16-A19 kullanılmaz.

## 3. Basit giriş birimi: 8 düğme ve düğme okuma döngüsü

### 3.1 Devre ve adres

İkinci soru, 8 düğme kullanarak 0F000H adresine yerleştirilmiş basit bir giriş biriminin tasarlanmasını (donanım ve adres çözümleme) ve düğmelerin okunmasını (G/Ç programlama) istiyor (ekrandan, 00:25:00).

Hoca burada işlem sırasını bir kez daha özetledi: işlemci, bellek ya da G/Ç fark etmeksizin, bir birimle iletişim için önce adres yoluna adresi koyar, bu adresle bir entegreyi seçer, gerekirse latch ile adresi tutar, sonra veriyi okur ya da yazar.

Devrede yine 74245 kullanılır, ama bu kez DIR ucuna 0 verilir; çünkü veri B tarafından (düğmeler) A tarafına (işlemci) akmalıdır (ekrandan, 00:30:00). Adres lojiği aynıdır: A15-A12 doğrudan, A11-A0 terslenerek NAND'a girer. Bu kez kapıya $\overline{RD}+M/\overline{IO}$ sinyali katılır; ikisinden biri 1 olursa çıkış 0 olmaz ve entegre seçilmez.

Düğmeler pull-up dirençlerle 5V'a bağlıdır. Hiçbir düğmeye basılmazken bütün hatlar 1'dir. Bir düğmeye basılınca hat doğrudan toprağa bağlanır ve 0 okunur. Hoca "uygulamalarda hep 0'ı kontrol edeceğiz" diyerek bunu tekrar vurguladı.

### 3.2 Okuma programı

Tek okuma (ekrandan, 00:30:00):

```asm
mov dx, 0F000h
in  al, dx
```

DX'e port adresi yazılır; DX portlarda doğrudan adres için kullanılan yazmaçtır. `in` komutu DX'in gösterdiği porttan okunan veriyi AL'ye (akümülatörün düşük 8 bitine) koyar. Hiçbir düğmeye basılmamışsa AL'deki bütün bitler 1 olur; örneğin iki düğmeye basılmışsa o iki bit 0 olur.

Düğmelerin sürekli izlenmesi için bir döngü kurulur. Assembly'de döngü, bir etiket (label) ve bu etikete atlayan bir `jump` komutuyla yapılır (ekrandan, 00:30:00):

```asm
     mov dx, 0F000h
L1:  in  al, dx
     cmp al, 0FFh
     je  L1
```

Hiçbir düğmeye basılmazsa AL = 0FFH olur, karşılaştırma eşit çıkar ve `je L1` program akışını yeniden okumaya döndürür. En alt bitteki düğmeye basıldığında AL = 0FEH okunur; karşılaştırma eşit çıkmaz ve program döngüden çıkarak düğmeye basıldığında yapılacak işe geçer. Hoca bu tür karşılaştırmaların derste sık kullanılacağını söyledi.

## 4. Basit birimlerle ilgili tasarım soruları

Hoca sınıfta öğrencilere sorduğu bazı soruları çevrimiçi ortamda doğrudan cevaplayarak ilerledi.

### 4.1 Aynı adrese giriş ve çıkış birimi yerleştirmek

Aynı adrese bir giriş ve bir çıkış birimi konursa ve aradaki yön (DIR) ucu bir lojikle sürülmezse sorun çıkar. Hoca bunu A0 üzerinden açıkladı: DIR ucuna A0 bağlanırsa A0 = 0 iken okuma, A0 = 1 iken yazma yapılır; ama bu durumda okuma adresi ile yazma adresi zaten farklılaşmış olur. Sonuç olarak aynı adreste hem yazma hem okuma doğrudan yapılamaz; bunu çözmek için ek lojik gerekir.

### 4.2 Birimi 0F001H adresine taşımak

0F001H'de yalnız A0 = 1'dir. Bu yüzden NAND kapısındaki A0 girişinin bubble'ı kaldırılır ve A0 doğrudan bağlanır. Böylece A0 = 1 ve diğer koşullar sağlandığında kapı çıkışı 0 olur ve entegre seçilir.

### 4.3 0F000H'den itibaren 16 bitlik çıkış birimi

74245 8 bitlik bir entegredir; 16 bitlik çıkış birimi nasıl yapılır?

**Soru (bir öğrencinin önerisi):** İkinci bir 74245'i üst üste bağlayıp iki entegrenin enable ucunu aynı seçme sinyaline bağlamak yeterli olur mu?
**Cevap:** Evet, bu bir yöntemdir. İkinci 74245 D8-D15 hatlarına bağlanır ve onun çıkışlarına da LED'ler konur; iki entegre birlikte aktif olur.

Aynı öğrenci üst ve alt yarıyı seçmeye yarayan bir sinyalin varlığını hatırlattı. Hoca diğer yolu bu sinyal üzerinden anlattı: işlemcinin Bus High Enable (BHE) sinyali anahtarlama lojiğine katılırsa, bir çevrimde üst sekizli (D8-D15), diğer çevrimde alt sekizli (D0-D7) seçilerek 8 bitlik bir porttan 16 bitlik veri iki adımda aktarılabilir. Bu sinyalle ilgili örnek dersin ilerleyen kısmında geldi.

## 5. Çevre birimlerinin kontrolü: polling ve interrupt

Birden fazla çevre birimi (örneğin birkaç port entegresi) varken hangisinin ne zaman okunacağı bir yönteme bağlanır. Slayttaki ayrım şöyledir (ekrandan, 00:35:00):

- **Polling:** Çevre birimi bir çevrim içinde sürekli kontrol edilir; aranan durum oluşmuşsa işlem yapılır.
  - **Priority polling:** Birinci birim en yüksek önceliklidir. Ondan veri varsa okunur ve işi bitene kadar onunla ilgilenilir; iş yoksa ya da bittiyse ikinci birime geçilir. Her seferinde önce birinci birim kontrol edilir.
  - **Round robin polling:** Birimler sırayla okunur (birinci, ikinci, üçüncü), sonra başa dönülür. Hoca bunun işletim sistemleri dersindeki süreç zamanlamasıyla aynı fikir olduğunu hatırlattı.
- **Interrupt:** Çevre birim ayarlanır, işlemci sürekli kontrol etmez; aranan durum oluştuğunda çevre birim işlemciyi uyarır. Hoca, bir okuma olduğunda birimin işlemciye haber verdiği bu el sıkışma (handshake) mekanizmasının ilerideki derslerde işleneceğini söyledi.

## 6. 8255 PPI entegresi

### 6.1 Genel özellikler

8255, giriş-çıkış portlarını çok daha verimli kullanmayı sağlayan bir entegredir. Slayttaki tanım (ekrandan, 00:40:00):

- PPI: Programmable Peripheral Interface (programlanabilir çevre arayüzü).
- TTL uyumlu herhangi bir G/Ç cihazını mikroişlemciyle bağlamak için kullanılabilir.
- 3 adet genel amaçlı port içerir.
- 8 bitlik veri yolu genişliğine sahiptir.

"Programlanabilir" sözcüğü onu 74245'ten ayırır: 8255'in davranışı bir programla değiştirilebilir. "Arayüz" sözcüğü ise içinde birden fazla port olduğunu ve her birine erişim sağladığını anlatır; üç ayrı 74245 kullanmak yerine tek bir 8255 kullanılabilir. Üç portun (A, B, C) her biri 8 bitliktir; entegrenin işlemci tarafında ise 8 veri hattı vardır.

### 6.2 Uçlar

Entegrenin bir tarafında işlemcinin veri yoluna giden 8 veri ucu (D0-D7), diğer tarafında Port A, Port B ve Port C'nin 8'er ucu vardır. Bunların yanında $\overline{RD}$, $\overline{WR}$, $\overline{CS}$, RESET, besleme uçları ve A0, A1 uçları bulunur. $\overline{CS}$ ucu entegreyi bir adres uzayına yerleştirmek için kullanılır; 74245'teki enable gibi, işlemcinin "önce bu adresteki 8255'i seç, sonra veriyi gönder" demesini sağlar. RESET ucu derste pek kullanılmayacak.

> **Hocanın vurgusu:** 8255'in A0 ve A1 uçlarının mikroişlemcinin A0 ve A1 adres hatlarıyla hiçbir ilgisi yoktur. Bunlar 8255'in kendi port seçme uçlarıdır. İşlemcinin A0'ının mutlaka 8255'in A0'ına gideceği gibi bir kural yoktur; bunu kesinlikle karıştırmayın.

### 6.3 Port seçme tablosu

$\overline{CS}=0$ olmadıkça entegre çalışmaz; $\overline{CS}=1$ iken diğer uçlar önemsizdir. $\overline{CS}=0$ iken (ekrandan, 00:45:00):

| A1 | A0 | Okuma ($\overline{RD}=0$, $\overline{WR}=1$) | Yazma ($\overline{RD}=1$, $\overline{WR}=0$) |
|---|---|---|---|
| 0 | 0 | PORTA → Data Bus | Data Bus → PORTA |
| 0 | 1 | PORTB → Data Bus | Data Bus → PORTB |
| 1 | 0 | PORTC → Data Bus | Data Bus → PORTC |
| 1 | 1 | Control Word → Data Bus | Data Bus → Control Word |

A1A0 ikili olarak 0, 1, 2 sırasıyla Port A, B, C'yi seçer. Okumada, örneğin 00 ile Port A'daki değer olduğu gibi veri yoluna aktarılır; "portu okumak" budur. Yazmada veri yolundaki değer seçilen porta aktarılır; örneğin Port A'ya LED bağlıysa gönderilen veri LED'lerde görülür.

A1A0 = 11 entegrenin programlanabilir yapısını ortaya koyar. Hoca bunu bazı bilgisayarlarda anakart üzerindeki bir atlama (jumper) değiştirilince BIOS'un programlanabilir hale gelmesine benzetti. 11 ile yazma yapıldığında veri yolundaki değer bir porta gitmez, 8255'i programlayan kontrol kelimesi olur. Okuma yapıldığında mevcut kontrol kelimesi veri yoluna okunur.

### 6.4 İç yapı ve Port C'nin özelliği

İçeride işlemciden gelen veri bir veri yolu tamponunda bekletilir; A1, A0, $\overline{RD}$ ve $\overline{WR}$ değerlerine göre Grup A kontrolü Port A'yı, Grup B kontrolü Port B'yi devreye sokar. Port C'nin özelliği, üst 4 bitinin Grup A'ya, alt 4 bitinin Grup B'ye ait olmasıdır. Bu yüzden Port C'nin 4 biti giriş, 4 biti çıkış yapılabilir. Port A ya da Port B giriş yapılırsa ise 8 bitinin tamamı giriş olur.

Slayttaki özet (ekrandan, 00:50:00):

- Port A: 8 bit output latch/buffer ve 8 bit input latch; 8 bit giriş veya 8 bit çıkış olarak kullanılır.
- Port B: 8 bit output latch/buffer ve 8 bit input latch; 8 bit giriş veya 8 bit çıkış olarak kullanılır.
- Port C: 8 bit output latch/buffer ve 8 bit input buffer. PCL ve PCH 4'er bit giriş/çıkış için programlanabilir. Mod 1 ve Mod 2'de kontrol ve durum sinyallerini belirlerler.

## 7. 16 bitlik veri yolunda 8 bitlik çevre birimi

### 7.1 Sorun ve BHE

8086'nın veri yolu 16 bittir (D0-D15), ama 8255 yalnız 8 bitlik veri yoluna sahiptir. İki ayrı 8 bitlik entegre kullanmak yerine BHE (Bus High Enable) sinyali kullanılabilir:

- BHE = 0, A0 = 1: tek adresteki veri D8-D15 (yüksek anlamlı sekizli) üzerinden aktarılır.
- BHE = 1, A0 = 0: çift adresteki veri D0-D7 üzerinden aktarılır.

Önce biri, sonra diğeri okunarak 16 bitlik veri yolu anlamlı biçimde kullanılır. Hoca 00 ve 11 durumlarının burada anlamlı bir şey içermediğini söyledi.

> **Ders sonrası not:** Hoca BHE = 0, A0 = 0 durumunun anlamlı veri vermediğini söyledi. Doğrusu büyük olasılıkla şudur: 8086'da bu durum iki sekizlinin birlikte kullanıldığı 16 bitlik (word) aktarımdır; anlamsız olan BHE = 1, A0 = 1 durumudur. 8 bitlik bir çevre birimi açısından ise bir çevrimde yalnız bir sekizli kullanılır.

### 7.2 Örnek: F8H başlangıç adresi, yalnız çift adresler

8255'in dört yazmacı (Port A, B, C ve kontrol kelimesi) için dört ayrı adres gerekir. Soru: başlangıç G/Ç adresi F8H olan bir 8255 kullanılacak, yalnız çift adresler kullanılacak (ekrandan, 00:55:00).

F8H'den başlayan çift adresler F8H, FAH, FCH, FEH'dir:

| Adres | A7 | A6 | A5 | A4 | A3 | A2 | A1 | A0 | Yazmaç |
|---|---|---|---|---|---|---|---|---|---|
| F8H | 1 | 1 | 1 | 1 | 1 | 0 | 0 | 0 | Port A |
| FAH | 1 | 1 | 1 | 1 | 1 | 0 | 1 | 0 | Port B |
| FCH | 1 | 1 | 1 | 1 | 1 | 1 | 0 | 0 | Port C |
| FEH | 1 | 1 | 1 | 1 | 1 | 1 | 1 | 0 | Kontrol |

Bu adreslerde yalnız A2 ve A1 değişir ve tam olarak 8255'in istediği 00, 01, 10, 11 desenini izler. Bu yüzden işlemcinin A1'i 8255'in A0'ına, işlemcinin A2'si 8255'in A1'ine bağlanır (slayttaki başlık: "A2-A1 Register Select"). A7-A3 ise chip select lojiğinde kullanılır.

**Soru (hocanın kendi sorduğu):** Port seçmek için illa A2-A1 mi kullanılmalı, A1-A0 kullanılamaz mı?
**Cevap:** A7-A2 bir NAND ile chip select'e bağlanıp (A7-A3 doğrudan, A2 terslenerek) işlemcinin A1-A0'ı 8255'e verilirse F8H için Port A seçilebilir; A1A0 = 10 verilince Port C de seçilebilir. Ama Port B ve kontrol kelimesi seçilemez. Kontrol kelimesi için A1A0 = 11 gerekir; bu durumda adres 1111 1011 = FBH olur. Port B için 01 gerekir; bu da F9H verir. İkisi de tek adrestir, oysa soru yalnız çift adres istemektedir (ekrandan, 01:00:00).

**Soru:** 8255'in 3 portu var, her biri 8 bit; kontrol kelimesi nerede, bu çıkış nasıl sağlanıyor?
**Cevap:** A2-A1 (8255 tarafında A1-A0) 11 verildiğinde, chip select de sağlanmışsa entegre kontrol kelimesi durumuna geçer. Bundan sonra gönderilen veri hiçbir porta gitmez, entegreyi programlayan veri olur. Kontrol kelimesi olan her entegrede (8255, 8254, ileride kesme entegreleri) ilk iş, bu yolla entegreyi programlamaktır; çünkü "porttan oku" demek için hangi portun ne yapacağının önce öğretilmesi gerekir.

### 7.3 Aynı örneğin dekoderli devresi

Ekrandaki devrede adres çözme 74138 dekoderiyle yapılmıştır (ekrandan, 01:05:00):

- A3, A4, A5 dekoderin seçme girişlerine (A0, A1, A2) bağlıdır.
- $\overline{E1}$'e $M/\overline{IO}$, $\overline{E2}$'ye işlemcinin A0'ı bağlıdır.
- E3'e A7 ve A6'nın AND'i bağlıdır.
- Dekoderin 7 numaralı çıkışı 8255'in $\overline{CS}$ ucuna gider.
- İşlemcinin A2'si 8255'in A1'ine, A1'i 8255'in A0'ına gider. $\overline{RD}$ ve $\overline{WR}$ doğrudan bağlıdır.

Çözümleme: 7 numaralı çıkışın seçilmesi için A5, A4, A3'ün üçü de 1 olmalıdır. Bu bir G/Ç modülü olduğu için $M/\overline{IO}=0$ iken dekoder çalışmalıdır. A0 = 0 iken dekoder çalışmalıdır, çünkü soru yalnız çift adres istiyor; adresin en sondaki A0 biti adresin çift (0) ya da tek (1) olduğunu söyler. Aktif yüksek E3'ün 1 olması için A7 ve A6 da 1 olmalıdır. A2-A1 ise 00, 01, 10, 11 değerlerini alarak yazmaç seçer. Sonuç: 1111 1xx0, yani F8H (Port A), FAH (Port B), FCH (Port C), FEH (kontrol). Hoca bu sırada ekrana çizdiği notların sunumda kalmamasıyla kısa bir sorun yaşadı.

### 7.4 Tek adresler: F9H

Başlangıç F9H ve yalnız tek adresler istenirse adresler F9H, FBH, FDH, FFH olur. 8255'e giden A2-A1 bağlantısı aynı kalır. Tek fark A0'dadır: A0 = 1 iken enable verilmelidir. Bunun için A0 dekodere bir ters çevirici (NOT) üzerinden bağlanır. Böylece A0 aynı adres uzayını kullanan ama tekleri ve çiftleri ayıran ek bir enable gibi çalışır.

> **Hocanın vurgusu:** A0'ın bu tasarımlardaki rolü "çok kritik öneme sahiptir". Bir 8255 tek adreslere yerleştirilecekse dekoder A0'ın 1 değeriyle tetiklenecek biçimde bağlanır.

**Soru:** Neden dekoderin E2 ucundaki bubble kaldırılmadı da araya bir NOT kapısı kondu? Bu dekoderin özelliği mi?
**Cevap:** Evet. Enable uçlarındaki bubble'lar dekoderin kendisine aittir; 3 enable'lı dekoderlerde genelde ikisi aktif düşük, biri aktif yüksektir ve buna dışarıdan müdahale edilemez. Bazı şemalarda bu terslemeler dekoderin içine, bazılarında dışına çizilir. Tasarımcının belirlediği kısım dekodere giden dış bağlantılardır.

> **Hocanın vurgusu:** Bu tür adresleme sorularının birden fazla doğru çözümü vardır. Biri dekoder kullanır, biri aynı işi kapılarla yapar; dekoderin içi de zaten AND/NAND kapılarından oluşur. Bu yüzden sınav kağıtları dikkatle okunur.

### 7.5 Örnek: C0H başlangıç adresi, tek ve çift adresler birlikte

Soru: başlangıç G/Ç adresi C0H olan bir 8255 kullanılacak; tek ve çift adresler birlikte kullanılacak (ekrandan, 01:10:00). Adresler sıra düzende C0H, C1H, C2H, C3H olur:

| Adres | A7 | A6 | A5 | A4 | A3 | A2 | A1 | A0 |
|---|---|---|---|---|---|---|---|---|
| C0H | 1 | 1 | 0 | 0 | 0 | 0 | 0 | 0 |
| C1H | 1 | 1 | 0 | 0 | 0 | 0 | 0 | 1 |
| C2H | 1 | 1 | 0 | 0 | 0 | 0 | 1 | 0 |
| C3H | 1 | 1 | 0 | 0 | 0 | 0 | 1 | 1 |

Bu kez işlemcinin A1-A0'ı doğrudan 8255'in A1-A0'ına bağlanabilir ("A1-A0 Register Select"). Ancak bir sorun vardır: 8086'da çift adresler veri yolunun alt sekizlisine (D0-D7), tek adresler üst sekizlisine (D8-D15) düşer. Adresler sıra düzende kullanılacaksa tasarım buna göre değişmeli ve BHE işin içine girmelidir.

Ekrandaki devrede (ekrandan, 01:15:00):

- A4, A3, A2 74138'in seçme girişlerine bağlıdır; 0 numaralı çıkış (Y0) 8255'in $\overline{CS}$'sine gider.
- $\overline{E1}$'e $M/\overline{IO}$, $\overline{E2}$'ye A5 bağlıdır; E3'e A7 ve A6'nın AND'i bağlıdır.
- 8255'in D0-D7'si iki 74245 üzerinden biri D0-D7'ye, diğeri D8-D15'e bağlanır. Bu tamponların $\overline{OE}$ uçları OR kapılarıyla dekoder çıkışı, A0 ve BHE sinyallerinden üretilir.

Çözümleme: A4, A3, A2 = 000 olmalı ki Y0 seçilsin; A5 = 0 olmalı; A7 ve A6'nın ikisi de 1 olmalı. A1A0 = 00 ile 1100 0000 = C0H Port A'yı seçer. Dekoderden 0 gelince OR kapılarının çıkışı, diğer girişe bağlı olarak 0 olur ve ilgili 74245 açılır. A0 ve BHE birlikte, verinin alt sekizliye mi üst sekizliye mi yerleşeceğini belirler: tek adresler üstteki, çift adresler alttaki 74245 üzerinden aktarılır.

<!-- BELİRSİZ: C0H devresindeki iki OR kapısının girişleri (BHE, A0, ters çevrilmiş A0 ve dekoder çıkışının hangi kapıya gittiği) karede tam seçilemiyor; hoca da şemadaki "Y0" etiketinin anlamından emin olmadığını ve orada A0 olması gerektiğini düşündüğünü söyledi. -->

## 8. 8255'in programlanması: kontrol kelimesi ve modlar

### 8.1 Modlar

8255'in dört çalışma biçimi vardır:

- **Mod 0:** basit giriş-çıkış. Bu derste işlenen moddur.
- **Bit set/reset modu:** adı üstünde, portun belirli bitlerini set ya da reset eder. Bu derste tanıtıldı, örnek çözülmedi.
- **Mod 1 ve Mod 2:** el sıkışma (handshake) içeren modlardır, sonraki derste ayrıntılı işlenecek.

### 8.2 Kontrol kelimesi

8255'in A1-A0 uçlarına 11 geldiğinde entegre programlama durumuna girer ve işlemciden gelen 8 bitlik veri onu programlar. Bu 8 bitin her birine bir anlam yüklenmiştir (ekrandan, 01:20:00):

| Bit | Anlamı |
|---|---|
| D7 | Mode set flag: 1 = mod seçme aktif (0 ise bit set/reset modu) |
| D6-D5 | Grup A mod seçimi: 00 = Mod 0, 01 = Mod 1, 1X = Mod 2 |
| D4 | Port A: 1 = Input, 0 = Output |
| D3 | Port C (upper): 1 = Input, 0 = Output |
| D2 | Grup B mod seçimi: 0 = Mod 0, 1 = Mod 1 |
| D1 | Port B: 1 = Input, 0 = Output |
| D0 | Port C (lower): 1 = Input, 0 = Output |

En önemli bit en anlamlı bit olan D7'dir: 1 ise entegre mod seçme durumuna, 0 ise bit set/reset durumuna girer.

### 8.3 Kontrol kelimesi örnekleri

Hoca ekranda bir kontrol kelimesi kurdu (ekrandan, 01:20:00):

```text
D7 D6 D5 D4 | D3 D2 D1 D0
 1  0  0  1 |  0  0  1  1   = 93H
```

- D7 = 1: mod seçme.
- D6-D5 = 00: Grup A Mod 0.
- D4 = 1: Port A giriş (örneğin Port A'ya düğmeler bağlanmış ve okunacak).
- D3 = 0: Port C üst 4 bit çıkış.
- D2 = 0: Grup B Mod 0.
- D1 = 1: Port B giriş.
- D0 = 1: Port C alt 4 bit giriş.

Hoca anlatırken D0'ı önce "çıkış", sonra "giriş" diye düzeltti; ekrandaki değer 1001 0011'dir. Bu sayının onaltılık değeri 93H'dir. 93H AL'ye yüklenip, 8255'in A1-A0'ına 11 getiren adres DX'e konarak `out` ile gönderilirse 8255 bu düzende programlanmış olur.

İkinci örnek tasarımı hoca sözlü kurdu: Mod 0, Port A çıkış, Port C üst çıkış, Port B çıkış, Port C alt giriş. Bunun için gönderilecek değer 1000 0001 = 81H'dir.

**Soru:** Kontrol kelimesinde neden iki ayrı mod seçme alanı var?
**Cevap:** Grup A ve Grup B, yani Port A ve Port B tarafı farklı modlarda kullanılabilsin diye. Örneğin Grup B Mod 1'de, Grup A Mod 0'da çalışabilir. Derste böyle bir örnek yapılmayacak ama entegre bu olanağı sunar. Grup B'de Mod 2 seçeneğinin bulunmamasının nedeni, Mod 2'nin handshake'i desteklemesi ve iki tarafın birlikte aynı modda olmasını gerektirmesidir.

Hoca kontrol kelimesini 74245'teki DIR ucuna benzetti: 74245'te yön bir uçla verilirken 8255'te portların yönü programlanarak belirlenir. Bir mikroişlemci programında G/Ç'ye ilk gönderilen şey kontrol kelimesidir.

### 8.4 Bit set/reset modu

D7 = 0 yapılırsa entegre bit set/reset moduna girer. Bu modda bazı bitler boştur (önemsizdir). D3, D2, D1 bitleri hangi bitin set ya da reset edileceğini ikili sayı olarak verir: 000 sıfırıncı biti, 001 birinci biti seçer, ve böyle devam eder.

> **Ek bilgi (derste anlatılmadı):** Bit set/reset modu Port C'nin bitleri için kullanılır. Bu kontrol kelimesinde D0 biti seçilen bitin set (1) mi reset (0) mi edileceğini belirler; D6-D4 kullanılmaz.

### 8.5 Mod 0

Slayttaki özellikler (ekrandan, 01:25:00):

- Basit giriş çıkış işlemleri.
- G/Ç için protokol veya handshaking yoktur.
- 2 adet 8 bitlik ve 2 adet 4 bitlik port mevcut.
- Herhangi bir port giriş veya çıkış olabilir.
- Toplamda 16 farklı G/Ç konfigürasyonu mevcuttur.

Handshake yokluğunu hoca bir hesap makinesi örneğiyle anlattı: "ilk sayıyı al, sonra ikinci sayıyı bekle" gibi karşılıklı haber bekleme mekanizması Mod 0'da yoktur. Entegre yalnız o anki değeri dışarı yansıtır ya da içeri alır.

## 9. Tuş takımı ve 7 segment gösterge

### 9.1 Tuş takımı (keypad)

Tuş takımları ileride sık kullanılacağı için hoca Proteus üzerinde iki yapı gösterdi (ekrandan, 01:30:00). İkisi de "sütundan sürülen, satırdan okunan" tuş takımıdır; fark dirençlerdedir:

- **Pull-up dirençli yapı:** Satırlar pull-up dirençlerle 1'e çekilidir. Taranan sütuna 0 verilir; o sütunda basılan tuş, bulunduğu satırı 0'a çeker. Yani satırlarda 0 aranır.
- **Pull-down dirençli yapı:** Satırlar pull-down dirençlerle 0'a çekilidir. Taranan sütuna 1 verilir ve satırlarda 1 aranır.

Çalışma ilkesi klavyelerdeki gibi bir taramadır. Sürme sinyali çok hızlı biçimde sütundan sütuna kaydırılır (önce birinci sütuna 0, sonra ikinciye, sonra üçüncüye). Hangi sütun taranırken hangi satırdan cevap geldiğine bakılarak basılan tuş bulunur. Örneğin tarama birinci sütundayken 4 tuşuna basmak bir sonuç verir; tarama orada değilken 5 tuşuna basmak bir şey değiştirmez. Taramayı yapan sinyal başka bir porttan yazılım ile üretilir.

> **Hocanın vurgusu:** Pull-up ve pull-down ayrımı önemlidir. Sorularda "pull-up dirençli bir tuş takımında şu tuşa basıldığında bir LED yansın" gibi bir şema verilebilir; ne gönderileceği ve neyin okunacağı bu ayrıma bağlıdır.

### 9.2 7 segment gösterge

7 segment göstergeler rakam gösteren elemanlardır ve iki yapıdadır:

- **Ortak anotlu:** Segmentler 0 ile yanar, 1 ile söner. Bir rakam yazmak için söndürülecek segmentlere 1 verilir.
- **Ortak katotlu:** Segmentler 1 ile yanar. Yakılmak istenen segmentlere 1 verilir.

İkisi birbirinin tümleyenidir. "0" rakamı için yalnız g segmenti ve nokta (h) sönük olmalıdır. Segment sırası h g f e d c b a olarak:

| Yapı | h g f e d c b a | Onaltılık |
|---|---|---|
| Ortak anot | 1 1 0 0 0 0 0 0 | C0H |
| Ortak katot | 0 0 1 1 1 1 1 1 | 3FH |

Her ikisi de "0" gösterir ama gönderilecek veri farklıdır. Hoca bunun unutulmaması gerektiğini söyledi.

## 10. Proteus üzerinde 8255 örnekleri

### 10.1 Örnek devrenin yapısı

Proteus'taki 8086 örnek devresinde 8086'nın ortak adres/veri hatları 74273 latch'lerine gider (ekrandan, 01:35:00). Latch'lerin saat girişini ALE sinyali sürer: ALE'ye göre latch adresi tutar ve adres yoluna geçirir, sonra veri yolu serbest kalır. Hoca bu yapının daha önce anlatıldığını varsaydı ve yapılacak işin bu adres hatlarından istenen konfigürasyonu kurmak olduğunu söyledi.

Ekrandaki adres çözme 74LS137 dekoderiyle yapılmıştır (ekrandan, 01:35:00 ve 01:40:00):

- Dekoderin A, B, C girişlerine işlemcinin A5, A6, A7 hatları bağlıdır.
- A0 bir NOT kapısından geçerek bir enable'a, $M/\overline{IO}$ diğer enable'a bağlıdır.
- A4 ve A3 bir OR kapısından geçip başka bir enable ucuna gider.
- Dekoderin Y3 çıkışı 8255'in $\overline{CS}$'sine gider.
- İşlemcinin A1'i 8255'in A0'ına, A2'si 8255'in A1'ine bağlıdır.

Çözümleme: Y3'ün seçilmesi için seçme girişleri 3 (011) olmalıdır. Hoca önce hangi ucun en anlamlı bit olduğunu kestiremedi ve adresi C0H-C6H diye buldu, ardından kaynak koddaki adreslere bakınca düzeltti: A7 = 0, A6 = 1, A5 = 1 olmalıdır. A4 ve A3'ün OR'u 0 olmalı, yani ikisi de 0'dır. A0 = 0'dır (çift adres). Sonuç:

```text
A7 A6 A5 A4 A3 | A2 A1 | A0
 0  1  1  0  0 |  0  0 |  0   -> 60H  Port A
 0  1  1  0  0 |  0  1 |  0   -> 62H  Port B
 0  1  1  0  0 |  1  0 |  0   -> 64H  Port C
 0  1  1  0  0 |  1  1 |  0   -> 66H  Kontrol kelimesi
```

Hoca, sorunun ters yönde de gelebileceğini söyledi: adres verilip tasarım istenebilir ya da tasarım verilip adres sorulabilir; ikisi de aynı işlemdir. Amaç her zaman chip select'i doğru seçmek ve Port A, B, C ile kontrol kelimesini indeksleyecek bacakları belirlemektir.

### 10.2 Tuş takımı örneği

Ekrandaki kod (ekrandan, 01:45:00):

```asm
START:
        MOV AL, 81H
        OUT 66H, AL
ENDLESS:
        MOV BL, 00H
        MOV AL, 0FDH
        OUT 60H, AL
        IN  AL, 64H
        TEST AL, 02H
        JZ  TUS_VAR
        JMP ENDLESS
TUS_VAR:
        MOV BL, 0FFH
        JMP ENDLESS
```

Adım adım:

- `MOV AL, 81H` ve `OUT 66H, AL`: kontrol kelimesi 1000 0001 kontrol adresi 66H'ya yazılır. Anlamı: mod seçme aktif, Grup A Mod 0, Port A çıkış, Port C üst çıkış, Grup B Mod 0, Port B çıkış, Port C alt giriş (ekrandan, 01:50:00). Port A çıkıştır çünkü tuş takımına tarama verisi buradan gönderilir; Port C'nin alt kısmı giriştir çünkü basılan tuş buradan okunur. Hoca bu sırada bitleri birkaç kez karıştırıp düzeltti ve bitlerin anlamının ezberlenmesine gerek olmadığını, arayüzler dokümanında bulunduğunu hatırlattı.
- `MOV BL, 00H`: BL sıfırlanır; bir tuşa basılınca değişip değişmediği BL'den izlenecek.
- `MOV AL, 0FDH` ve `OUT 60H, AL`: 0FDH = 1111 1101 Port A'ya (60H) yazılır. Yalnız ikinci bit (PA1) 0'dır; yani ikinci sütun taranır.

**Soru (hocanın sorduğu):** Neden 0FDH gönderiliyor?
**Cevap:** Baştaki 0, harfle başlayan onaltılık sayı için assembler gereğidir. Asıl neden, Port A üzerinden tuş takımının ikinci sütununa (ikinci pin) 0 göndermektir.

- `IN AL, 64H`: Port C (64H) okunur.
- `TEST AL, 02H`: `test` komutu assembly'de AND ile aynı işlemi yapar. AL, 0000 0010 maskesiyle AND'lenir; diğer bitler maskelenir ve yalnız ikinci satırın biti kalır. Hiçbir tuşa basılmazken bu bit 1'dir ve sonuç 0 olmaz. İkinci sütundaki 5 tuşuna basılınca bu bit 0 olur, sonuç 0 çıkar ve sıfır bayrağı (ZF) 1 olur.
- `JZ TUS_VAR`: sonuç 0 ise `TUS_VAR` etiketine gidilir ve BL'ye 0FFH yazılır. 5'e basılmadığı sürece program `ENDLESS` döngüsünde döner.

Hoca programı Proteus'ta hata ayıklama (debug) modunda adım adım çalıştırdı ve register penceresinde AL'nin önce 81H, sonra 0FDH olduğunu; Port C okununca tuşa basılmamışken bütün bitlerin 1 olduğunu gösterdi. 5'e basılınca AL'de alt dört bit olarak D okundu ve sıfır bayrağı aktif oldu. Debug modunda tuş bir kez basılınca basılı kaldığı için gösterimin tam gerçek zamanlı olmadığını belirtti.

**Soru:** Bu örnek yalnız 5 numaralı tuşa basılıp basılmadığını kontrol ediyor, diğer tuşlarla bir ilgisi yok mu?
**Cevap:** Evet, yalnız 5'i kontrol ediyor. Eğer 8 tuşunun kontrolü istenseydi test maskesi değişirdi. 8, 5'in bulunduğu sütunda bir alt satırdadır; basılınca okunan alt dört bit 1011 (B) olur. Bunun tümleyeni 0100, yani 4'tür; dolayısıyla `TEST AL, 04H` yazılması gerekir (ara adım eklendi: tarama sütunu aynı kaldığı için 0FDH değişmez).

### 10.3 4 düğme 4 LED örneği

Devre (ekrandan, 02:00:00): 8255'in PC0-PC3 uçlarına pull-up dirençli 4 düğme, PC4-PC7 uçlarına 4 LED bağlıdır. Düğmeler basılmazken 1, basılınca 0 verir.

Kontrol kelimesi hocayla birlikte kuruldu:

- D7 = 1 (mod seçme), D6-D5 = 00 (Mod 0).
- D4 = 0: Port A'ya bir şey bağlı değil, önemsiz.
- D3 = 0: Port C üst çıkış, çünkü LED'ler yakılacak.
- D2 = 0 (Mod 0), D1 = 0: Port B'ye bir şey bağlı değil.
- D0 = 1: Port C alt giriş, çünkü düğmeler okunacak.

Sonuç 1000 0001 = 81H'dir. Adres çözme önceki devreyle aynıdır, kontrol kelimesi adresi 0110 0110 = 66H'dir (ekrandan, 02:05:00).

Ekrandaki kod (ekrandan, 02:05:00):

```asm
START:
        MOV AL, 81H
        OUT 66H, AL
        MOV AL, 0FFH
        OUT 64H, AL
ENDLESS:
        IN  AL, 64H
        OR  AL, 0F0H
        CMP AL, 0FFH
        JZ  ENDLESS
        MOV CL, 4
        SHL AL, CL
        OUT 64H, AL
        JMP ENDLESS
```

- 81H kontrol adresine yazılır. Sonra 0FFH Port C'ye (64H) yazılır; Port C'nin yalnız üst 4 biti çıkış olduğu için yalnız bu 4 bit etkilenir ve bütün LED'ler yanar. Hoca burada 0F0H yazılmasının da yeteceğini söyledi. Programın amacı LED'lerin normalde yanması, basılan düğmenin LED'inin sönmesidir.
- Döngüde Port C okunur. `OR AL, 0F0H` ile AL'nin üst 4 biti (LED tarafı) 1'e çekilir. Böylece önceden sönmüş bir LED karşılaştırmayı etkilemez; amaç sönen LED'i yeniden yakıp basılanı söndürmektir, söndürerek üst üste gitmek değil.
- `CMP AL, 0FFH`: hiçbir düğmeye basılmamışsa AL = 0FFH olur, fark yoktur, sıfır bayrağı 1 olur ve `JZ ENDLESS` ile döngü sürer.
- Bir düğmeye basılınca karşılaştırma farklı çıkar ve sonraki komuta geçilir. CL yazmacı sayma ve kaydırma için kullanılır; `MOV CL, 4` ve `SHL AL, CL` ile AL 4 bit sola kaydırılır. Böylece basılan düğmenin 0'ı, aynı sıradaki LED'in bitine taşınır. Bu değer Port C'ye yazılınca basılan düğmeye karşılık gelen LED söner.

> **Ders sonrası not:** Hoca maskeyi anlatırken "0F ile" dedi; ekrandaki kod `OR AL, 0F0H` biçimindedir (ekrandan, 02:05:00).

Örnek sayısal akış (ara adım eklendi): PC1'deki düğmeye basılmışsa ve LED'lerin hepsi yanıyorsa okunan değer 1111 1101'dir. OR sonrası yine 1111 1101 = 0FDH olur, 0FFH'den farklıdır. 4 bit sola kaydırınca 1101 0000 olur; Port C'ye yazılınca PC5'teki LED söner, diğerleri yanar.

**Soru:** Her `ENDLESS`'e dönüşte OR'layıp bütün LED'leri yakıyoruz; ama bir kez bastıktan sonra LED sönük kalıyor. Bu debug modunda olduğumuz için mi?
**Cevap:** Döngüde OR işlemi o anki port değeriyle yapılır, ilk baştaki değerle değil. LED söndükten sonra program `ENDLESS`'e döner ve yeni bir düğme basışını bekler; yeni bir değişiklik olmadıkça porta yeni bir değer yazılmadığı için önceki durum korunur. Öğrenci bunu "şu anda girişi bekliyor" diye özetledi ve hoca onayladı.

### 10.4 7 segment örneği

Son örnekte Port B'ye ortak anotlu bir 7 segment gösterge bağlıdır (ekrandan, 02:10:00). Adresler yine 60H (Port A), 62H (Port B), 64H (Port C), 66H (kontrol) kabul edildi.

Ortak anotta bir segmenti söndürmek için 1 gönderilir; hepsine 0 vermek hepsini yakmak demektir (hoca önce "sönük" deyip hemen düzeltti). "0" yazdırmak için yalnız g ve h (nokta) sönmeli: h g f e d c b a = 1100 0000 = C0H (ekrandan, 02:15:00).

Hocanın anlattığı kod akışı:

```asm
; veri segmentinde: DIGITS DB 0C0H
        MOV AX, DATA
        MOV DS, AX
        MOV AL, 80H
        OUT 66H, AL
        MOV AL, 0FFH
        OUT 62H, AL
        MOV AL, 0FFH
        OUT 64H, AL
        MOV AL, DIGITS
        OUT 62H, AL
```

<!-- BELİRSİZ: 7 segment örneğinin kaynak kodu karelerde görünmüyor; yukarıdaki kod hocanın sözlü anlatımından kuruldu, komut sırası ve yazımı ekrandakinden farklı olabilir. -->

- Rakamlar için veri segmentinde bir dizi tanımlanabilir; burada "0"ın kodu C0H girilmiştir ve aşağıda değişken adıyla kullanılır. Veri segmentinin adresi AX üzerinden DS'ye atanır.
- Kontrol kelimesi 80H = 1000 0000: mod seçme, Mod 0 ve bütün portlar çıkış. Hiç giriş olmadığı için bu kullanılır (ekrandan, 02:15:00).
- 0FFH Port B'ye (62H) yazılarak bütün segmentler söndürülür.
- 0FFH'nin Port C'ye (64H) yazılması bu devrede gereksizdir, Port C'ye bir şey bağlı değildir; büyük olasılıkla ileride bir şey bağlanabilir diye konmuştur.
- Son olarak `DIGITS` değeri (C0H) Port B'ye yazılır ve göstergede 0 görülür.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): 8 LED kullanarak 0F000H adresine yerleştirilmiş basit bir çıkış birimi tasarlayın. LED'lerde on-off on-off deseni oluşturun.

> **Çözüm:** 74245'in A tarafı D7-D0'a, B tarafı LED'lere bağlanır, DIR = 1 (5V). $\overline{E}$ ucunu bir NAND sürer: A15-A12 doğrudan, A11-A0 terslenerek, ayrıca $\overline{WR}+M/\overline{IO}$ sinyali. Desen 0101 0101 = 55H: `mov al, 55h`, `mov dx, 0F000h`, `out dx, al`.

**Soru 2** (ekrandan, 00:25:00): 8 düğme kullanarak 0F000H adresine yerleştirilmiş basit bir giriş birimini tasarlayın (donanım + adres çözümleme) ve düğmeleri okuyun (G/Ç programlama).

> **Çözüm:** Aynı adres lojiği $\overline{RD}+M/\overline{IO}$ ile kurulur, 74245'in DIR ucu 0'a bağlanır, düğmeler pull-up dirençlidir. Okuma: `mov dx, 0F000h` / `L1: in al, dx` / `cmp al, 0FFh` / `je L1`. Basılmayan düğme 1, basılan 0 okunur (ekrandan, 00:30:00).

**Soru 3** (derste sözlü, 00:29:36): Aynı adrese giriş ve çıkış birimi yerleştirilirse problem oluşur mu?

> **Çözüm:** Evet. Aynı adreste hem okuma hem yazma doğrudan yapılamaz. Yön ucu (DIR) bir lojikle, örneğin A0 ile sürülürse okuma ve yazma adresleri zaten farklılaşır. Ek lojik gerekir.

**Soru 4** (derste sözlü, 00:31:15): Basit giriş/çıkış biriminin adresini 0F001H yapmak için ne yapılmalı?

> **Çözüm:** NAND kapısının A0 girişindeki ters çevirme kaldırılır, A0 doğrudan bağlanır.

**Soru 5** (derste sözlü, 00:32:01): 0F000H adresinden itibaren 16 bitlik bir basit çıkış birimi nasıl tasarlanmalı?

> **Çözüm:** İkinci bir 74245 D8-D15 hatlarına bağlanıp iki entegre aynı seçme sinyaliyle sürülebilir. Diğer yol BHE sinyalini seçme lojiğine katarak üst ve alt sekizliyi ayrı çevrimlerde kullanmaktır.

**Soru 6** (ekrandan, 00:55:00): We want to use a 8255 PPI with the starting I/O address of F8h. Use even addresses only.

> **Çözüm:** Port A F8H, Port B FAH, Port C FCH, kontrol FEH. İşlemcinin A2-A1'i 8255'in A1-A0'ına bağlanır. Dekoderli çözüm: A5, A4, A3 → 74138 seçme girişleri, $M/\overline{IO}$ ve A0 → aktif düşük enable'lar, A7·A6 → aktif yüksek enable, Y7 → $\overline{CS}$ (ekrandan, 01:05:00).

**Soru 7** (derste sözlü, 01:05:37): Aynı 8255 F9H'den başlayan tek adreslere yerleştirilseydi?

> **Çözüm:** Adresler F9H, FBH, FDH, FFH olur. 8255'e giden A2-A1 bağlantısı değişmez; A0 dekodere bir NOT kapısı üzerinden bağlanarak A0 = 1 iken enable verilir.

**Soru 8** (ekrandan, 01:10:00): We want to use a 8255 PPI with the starting I/O address of C0h. Use even and odd addresses.

> **Çözüm:** Adresler C0H, C1H, C2H, C3H; işlemcinin A1-A0'ı doğrudan 8255'in A1-A0'ına gider. A7 = A6 = 1, A5 = A4 = A3 = A2 = 0 koşulu dekoderle çözülür. 8255'in veri yolu iki 74245 ile D0-D7 ve D8-D15'e bağlanır; A0 ve BHE çift adresleri alt, tek adresleri üst sekizliye yönlendirir (ekrandan, 01:15:00).

**Soru 9** (derste sözlü, 01:21:09): Mod 0 seçilecek; Port A çıkış, Port C üst çıkış, Port B çıkış, Port C alt giriş olacak. Hangi kontrol kelimesi gönderilmeli?

> **Çözüm:** 1000 0001 = 81H.

**Soru 10** (derste sözlü, 01:49:23): Tuş takımı örneğinde Port A'ya neden 0FDH gönderiliyor?

> **Çözüm:** 0FDH = 1111 1101; Port A'nın yalnız ikinci biti 0 olur ve tuş takımının ikinci sütunu taranır. Baştaki 0 yalnız assembler yazımıdır.

**Soru 11** (derste sözlü, 01:57:23): Aynı programda 5 yerine 8 tuşuna basıldığı kontrol edilmek istenseydi ne değişirdi?

> **Çözüm:** 8 aynı sütunda bir alt satırdadır. Basılınca okunan alt dört bit 1011 olur, tümleyeni 0100 = 4'tür. `TEST AL, 02H` yerine `TEST AL, 04H` yazılır.

## Dersin Toparlaması

Bu derste önce tek bir 74245 ile kurulan basit çıkış (LED) ve giriş (düğme) birimleri üzerinden adres çözümlemenin ne olduğu görüldü: bir birimi bir adrese yerleştirmek, o adreste chip select üreten lojiği adres hatları ve $M/\overline{IO}$, $\overline{RD}$, $\overline{WR}$ sinyalleriyle kurmaktır. Programlama tarafında port adresinin DX'e yazılması, `out` ile AL'nin porta yazılması, `in` ile porttan okunması ve pull-up düğmelerde 0 aranması işlendi. Çevre birimlerini izlemek için polling (priority ve round robin) ve interrupt yaklaşımları tanıtıldı.

Dersin ikinci yarısı 8255 PPI'ye ayrıldı: üç 8 bitlik port, Port C'nin 4+4 bit bölünmesi, 8255'in kendi A1-A0 uçlarıyla yazmaç seçimi ve kontrol kelimesiyle programlama. F8H (çift), F9H (tek) ve C0H (ardışık) adres örnekleri, A0 ve BHE'nin 16 bitlik veri yolunda 8 bitlik bir birimi bağlamadaki rolünü gösterdi. Proteus örneklerinde 60H-66H adreslerindeki 8255 ile tuş takımı taraması, 4 düğme 4 LED uygulaması ve ortak anotlu 7 segment gösterge programlandı. Hoca, sonraki konularda soruların büyük ölçüde kontrol kelimesini probleme göre değiştirmekten oluşacağını, 8255'in Mod 1 ve Mod 2'sinin ise sonraki derste el sıkışma ile birlikte işleneceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
