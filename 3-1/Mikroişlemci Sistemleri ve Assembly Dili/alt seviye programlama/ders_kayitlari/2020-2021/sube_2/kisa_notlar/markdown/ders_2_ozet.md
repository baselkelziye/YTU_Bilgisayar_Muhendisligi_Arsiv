# Ders 2 Çalışma Özeti: Segmentler, Yığın, Bayraklar ve Belleğe Erişim

<!-- BELİRSİZ: Altyazı kaydın yalnız ilk yaklaşık 44 dakikasını (gerçek ve korumalı kip karşılaştırmasının ortasına kadar) kapsıyor. Kaydın devamında ekranda görülen konular (veri aktarım ve aritmetik komutlar) altyazıda olmadığı için bu nota alınmadı. -->

## Genel Konular

- Segmentler (kesimler) ve segment-göreli konum (offset) ikilileri
  - 8086'da bellek en fazla 64 KB boyutunda segmentlere ayrılır. Programın kodu, yığını ve verisi ayrı segmentlerde durur.
  - Her segment yazmacı, o segment içindeki konumu gösteren yazmaçlarla birlikte kullanılır (ekrandan, 00:10:00):

    | Adresleme | Kesim | Göreli konum |
    |---|---|---|
    | Komut adresleme | CS | IP |
    | Yığın adresleme | SS | SP, BP |
    | Veri adresleme | DS | SI, DI, BX |
    | Veri adresleme | ES | DI, SI, BX |

  - Kodun bellekteki fiziksel adresi $CS \times 16 + IP$ ile bulunur (ekrandan, 00:15:00).
- Hexadecimal sayı yazımı
  - Harfle başlayan hex sayının başına 0 konur: `A12BH` bir değişken adı sanılır, `0A12BH` ise sayı olarak okunur (ekrandan, 00:15:00). Başa sıfır koymak değeri değiştirmez.
- Yığın (stack) segmenti ve PUSH/POP
  - Yığın LIFO (son giren ilk çıkar) çalışır. Elemanlar word (2 byte) boyutundadır.
  - PUSH yığına değer atar, SP her atışta 2 azalır. POP en üstteki değeri alır.
  - 28h boyutlu yığına en fazla $40/2 = 20$ word sığar.
- Veri segmenti ve köşeli parantez içinde kullanılabilen yazmaçlar
  - Veri segmentinde adresleme için köşeli parantez içinde yalnız SI, DI ve BX kullanılır. AX, CX gibi yazmaçlar bu amaçla kullanılamaz.
- Bayraklar (Flags, Program Status Word)
  - PSW 16 bitlik (2 byte) bir alandır. 8086'da 9 bayrak kullanılır: CF, PF, AF, ZF, SF, TF, IF, DF, OF.
  - Bayrakların çoğu komutların çalışması sırasında otomatik değişir; programcı çoğunu doğrudan değiştirmez.
- Belleğe erişim, gerçek kip ve korumalı kip
  - Adreslenebilen bellek adres bacağı sayısına bağlıdır: 20 bacak $\Rightarrow 2^{20} = 1$ MB.
  - Gerçek kipte 64 KB'lık bloklarla toplam 1 MB'a erişilir, programlar birbirinin alanına girebilir. Korumalı kipte bellek koruması ve çoklu görev vardır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Köşeli parantez içinde yalnız SI, DI ve BX
  - Hoca öğrencilerin bu hatayı sık yaptığını söyledi: veri segmentini adreslerken köşeli parantez içinde başka genel amaçlı yazmaç (AX, CX) kullanılamaz.
- Yığın sorusu tipi
  - "28h boyutlu bir yığına en fazla kaç değer atılabilir?" sorusunda önce boyut onluğa çevrilir ($2 \times 16 + 8 = 40$), sonra 2 byte'a bölünür: 20.
- SP ikişer ikişer değişir
  - Yığın word düzeninde olduğu için SP her PUSH'ta 2 azalır, her POP'ta 2 artar.
- CF ile AF farkı
  - 8 bitlik işlemde 3. bitten 4. bite (4.'den 5.'ye) geçen elde AF'yi, en anlamlı bitten taşan elde CF'yi kurar. 16 bitlik işlemde AF 8.'den 9. bite geçişte, CF 16. bitten taşmada kurulur.
- Bayrakların bit konumları
  - Hoca bayrakların PSW içindeki bit konumlarının ezberlenmesine gerek olmadığını, gerektiğinde tablodan bakılacağını söyledi.

## Kısa Tekrar Notları

- CS:IP kod, SS:SP/BP yığın, DS:[SI, DI, BX] ve ES:[SI, DI, BX] veri adresler.
- Fiziksel adres $= \text{Segment} \times 16 + \text{Offset}$.
- Harfle başlayan hex sayıya başa 0: `0A12BH`, `0ABCDh`.
- Yığın LIFO; PUSH ile at, POP ile al; SP 2'şer değişir.
- 28h byte'lık yığın: 40 byte, 20 word.
- PSW 16 bit, 9 bayrak. Set = 1, Clear/Reset = 0.
- CF: elde/ödünç. PF: çift eşlik (even parity) ise set. AF: nibble'dan elde. ZF: sonuç 0 ise set. SF: sonuç negatifse set. TF: adım adım çalıştırma. IF: maskelenebilir kesmelere izin. DF: dizgi işlemlerinin yönü. OF: aritmetik taşma.
- 20 adres bacağı: $2^{20}$ = 1 MB.
- Gerçek kip: koruma ve çoklu görev yok. Korumalı kip: koruma ve çoklu görev var, yazmaçlar 32 bit; günümüz işletim sistemleri korumalı kipte çalışır.

## Detaylı Açıklamalar

### Segmentler ve göreli konumlar

8086 belleği segmentlere bölerek yönetir (segmented memory management). Bir segment en fazla 64 KB olur. EXE tipi bir programda kod, yığın ve veri ayrı segmentlerdedir; COM tipi programda bütün segmentler tek segmentte toplanır (bu iki program türü ilerideki derslerde ayrıca işlenecek). Her segment yazmacı bir göreli konum yazmacıyla birlikte çalışır. Kod segmentinde CS ile IP (instruction pointer), o anda çalışan komutun yerini gösterir; fiziksel adres $CS \times 16 + IP$ ile bulunur (ekrandan, 00:15:00). Yığın segmentinde SS ile SP (stack pointer) ve BP (base pointer) kullanılır. Veri segmentinde DS, ek segmentte ES ile SI, DI ve BX kullanılır. Ek segment (ES), veri 64 KB'lık veri segmentine sığmadığında veri segmenti gibi kullanılır.

Hoca segment numarasına örnek olarak `0A12BH` değerini yazdı (ekrandan, 00:15:00). Segment numarası dört haneli bir hex sayıdır. Hex sayı harfle başlıyorsa başına 0 konur; konmazsa assembler `A12BH`'yi bir değişken adı sanar. Değişken adları rakamla başlayamadığı için başa konan 0 sayıyı değişkenden ayırır ve değeri değiştirmez.

Veri segmentindeki elemanlara, yüksek seviyeli dillerde dizi elemanına indisle erişir gibi erişilir. Bu erişimde köşeli parantez içinde yalnız SI, DI ve BX kullanılabilir.

### Yığın (stack) ve PUSH/POP

Yığının her gözü word (2 byte) boyutundadır, çünkü 8086'nın yazmaçları 16 bittir. Hocanın tahtadaki örneğinde yığın boyutu 28h seçildi (ekrandan, 00:20:00). $28h = 2 \times 16 + 8 = 40$ byte'tır; her eleman 2 byte olduğundan yığına en fazla 20 değer atılabilir.

Yığına sırasıyla AX, word tipinde bir değişken, `0ABCDh` sayısı, BX ve CX atıldı. SP başlangıçta 28h'yi gösterir; her PUSH'ta 2 azalır: 26h, 24h, 22h, 20h, 1Eh. Son adımda $20h - 2$: $20h = 32$, $32 - 2 = 30 = 1Eh$.

POP en üstteki değeri alır. İlk atılan AX'e ulaşmak için üstündeki dört değerin önce çıkması gerekir. Hoca bunu kutuya üst üste konmuş kitaplara benzetti: en alttaki kitabı almak için üstündekileri kaldırmak gerekir. Bu düzene LIFO (Last In First Out) ya da FILO (First In Last Out) denir.

> **Ders sonrası not:** 8086'da sayıyı doğrudan yığına atan `PUSH imm` komutu yoktur; bu komut 80186 ile gelmiştir. 8086'da sabit önce bir yazmaca konup o yazmaç PUSH edilir.

### Bayraklar (PSW)

Program Status Word 16 bitliktir; 9 bayrak bir byte'a sığmadığı için bir word kullanılır. Bayrakların bit konumları (ekrandan, 00:30:00):

| Bit | 15-12 | 11 | 10 | 9 | 8 | 7 | 6 | 5 | 4 | 3 | 2 | 1 | 0 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Bayrak | - | OF | DF | IF | TF | SF | ZF | - | AF | - | PF | - | CF |

- CF (Carry): elde ve ödünç durumunda set olur. İki byte'ın toplamı 255'i aşınca (ör. 200 + 200) ya da küçük sayıdan büyük sayı çıkarılınca (ör. 100 - 120) CF kurulur.
- PF (Parity): even parity ise set, odd parity ise clear.
- AF (Auxiliary Carry): 8 bitlik işlemde 4. bitten 5. bite, 16 bitlik işlemde 8. bitten 9. bite elde ya da ödünç aktarımında set olur.
- ZF (Zero): işlem sonucu 0 ise set, değilse clear. Bir sayıyı sıfıra inene kadar azaltan döngünün koşulu ZF ile denetlenir.
- SF (Sign): sonuç negatifse set (1), pozitifse clear (0).
- TF (Trap): set ise her komuttan sonra kesme üretilerek program adım adım izlenir.
- IF (Interrupt): maskelenebilir kesmelerin kontrolü; 1 ise kesmeye izin verilir. Clear yapılırsa program kesilmeden çalışır.
- DF (Direction): dizgi (string) işlemlerinde yönü (düşük adresten yükseğe ya da tersi) belirler.
- OF (Overflow): aritmetik taşmada set, aksi durumda clear.

> **Ders sonrası not:** Hoca PF'nin sonucun tek mi çift mi olduğunu gösterdiğini ve bir sayının çift olup olmadığının PF ile anlaşılabileceğini söyledi. Doğrusu: PF, sonucun düşük byte'ındaki 1 bitlerinin sayısı çift olduğunda set olur; sayının çift olup olmadığı en düşük bitine bakılarak anlaşılır.

> **Ders sonrası not:** Hoca OF'yi sonucun boyuta sığmaması olarak anlattı. Doğrusu: OF işaretli (signed) taşmayı gösterir; işaretsiz taşmayı gösteren CF'dir. İkisi birbirinden bağımsız kurulabilir.

### CF ile AF farkı (soru-cevap)

Bir öğrencinin sorusu üzerine hoca $01010111_2 + 10001101_2$ toplamını bit bit yaptı (derste sözlü, 00:35:31). İlk dört bit toplanırken her adımda elde oluşur ve 3. bitten 4. bite (dördüncüden beşinciye) bir elde geçer; bu AF'yi kurar. En anlamlı bitten dışarı taşan elde olursa CF kurulur. <!-- BELİRSİZ: Hocanın tahtaya yazdığı toplama karede görünmüyor; sayılar altyazıdan alındı. -->

> **Ders sonrası not:** Bu toplamın sonucu $11100100_2 = E4h$'dir: AF = 1, CF = 0. Hoca CF'yi "en sonda elde oluştuysa" diye varsayımsal anlattı ve bu durumda OF'nin de kurulacağını söyledi. Bu sayılarda en anlamlı bitten elde çıkmaz; işaretli yorumda $87 + (-115) = -28$ olduğundan OF da kurulmaz. CF ile OF her zaman birlikte kurulmaz.

### Belleğe erişim, gerçek ve korumalı kip

İşlemcinin adresleyebileceği bellek, adres bacağı sayısına bağlıdır: 20 bacak $2^{20} = 1$ MB eder (ekrandan, 00:45:00). Kod, veri, ek ve yığın segmentlerinin hepsi bu belleğin içindedir. Hoca, 1 MB'ın küçük göründüğünü ama çok daha kısıtlı bellekle uzaya roket gönderildiğini hatırlattı.

Fiziksel adres hesabında farklı segment:offset çiftleri aynı fiziksel adrese düşebilir, yani segmentler çakışabilir. Bu yüzden iki çalışma kipi vardır (ekrandan, 00:45:00):

| Gerçek kip | Korumalı kip |
|---|---|
| 16 bitlik kesim yazmaçlarıyla 64 KB'lık bloklara erişilir, toplam alan 1 MB'tır. | Bellek koruması vardır, programlar birbirinin alanına giremez, çoklu görev desteklenir. |
| Programlar birbirinin bellek alanına erişebilir, çoklu görev yoktur. | Donanım programın çalışma sırasını değiştirebilir (preemptive multitasking). |
| Yazılımla BIOS kodlarına ya da donanıma doğrudan erişilebilir. | Yazmaçlar 32 bittir. Günümüz işletim sistemleri açılışta işlemciyi korumalı kipe geçirir. |

Gerçek kipte çakışmaların denetimi tamamen programcıya kalır. Korumalı kipte işletim sistemi bir programa başka bir programın (ör. açık bir video konferans uygulamasının) segment ve offset değerlerini vermez; günümüz bilgisayarları bu kipte çalışır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
