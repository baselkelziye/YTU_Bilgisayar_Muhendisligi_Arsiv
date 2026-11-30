# Ders 4 Çalışma Özeti

## Genel Konular

- Programlanabilir lojik aygıtlar
  - İçine bir lojik tasarımın gömülebildiği, gerçekten satılan cihazlardır: programlanabilir ROM (PROM), PLA ve PAL. Bugün bu işin büyük kısmı FPGA'lere geçmiştir, ama mantık aynıdır.
  - Üç yapının farkı hangi katmanın programlanabildiğidir: PROM'da AND katmanı sabit, OR katmanı programlanabilir; PAL'da AND katmanı programlanabilir, OR katmanı sabit; PLA'da ikisi de programlanabilir (ekrandan, 00:20:00).
- ROM çeşitleri (ekrandan, 00:15:00)
  - ROM: üretimde maskeyle programlanır, yalnız okunur.
  - PROM: sigorta (fuse) ya da antifuse ile programlanır. Bütün bağlantılar başta vardır; istenmeyen bağlantılardan yüksek akım geçirilerek sigorta yakılır, hat açık devre olur. Yakılan sigorta geri gelmez.
  - EPROM: üzerindeki pencereden belirli süre ultraviyole ışık verilerek silinip yeniden programlanabilir.
  - EEPROM ve flash bellek: elektrik sinyaliyle silinip programlanır.
- ROM/PROM'un yapısı (ekrandan, 00:20:00)
  - $N$ giriş (adres) hattı, $M$ çıkış (veri) hattı ve $2^N$ çözülmüş minterm vardır. Boyut $2^N \times M$ diye verilir: $2^N$ hafıza gözü, her gözde $M$ bit.
  - Sabit AND katmanı aslında bir dekoderdir; her çıkışı bir mintermdir. Programlanabilir OR katmanı istenen mintermleri toplar. ROM programı çok çıkışlı bir doğruluk tablosudur: tabloda 1 olan yerde bağlantı korunur, 0 olan yerde sigorta yakılır.
  - Diyagramda bir kesişimdeki "X" bağlantının korunduğunu, boş kesişim sigortanın yakıldığını gösterir.
- PROM örnekleri
  - $32 \times 8$ ROM (5'ten 32'ye dekoder, 8 OR kapısı): $32 \cdot 8 = 256$ sigorta vardır (ekrandan, 00:30:00).
  - $8 \times 4$ ROM: $F_3 = \sum m(2,5,7)$, $F_2 = \sum m(0,7)$, $F_1 = \sum m(1,4)$, $F_0 = \sum m(1,5,7)$ ($A_2$ en anlamlı bit) (ekrandan, 00:40:00).
  - 1 bitlik tam toplayıcı $2^3 \times 2$ PROM ile: $C_{out} = \sum m(3,5,6,7)$, $S = \sum m(1,2,4,7)$. 16 sigortadan 8'i korunur, 8'i yakılır (ekrandan, 00:35:00).
- PLA (ekrandan, 00:45:00)
  - AND katmanında yalnız sınırlı sayıda çarpım terimi vardır (örnekte 3 giriş için 4 terim). Girişlerin hem kendisi hem tümleyeni AND katmanına verilir.
  - Çıkışlarda XOR kapısı vardır: 0 ile XOR çıkışı aynen verir, 1 ile XOR tümleyenini verir.
  - Örnek: $S_1 = A\bar B + AC + \bar A B \bar C$, $S_2 = AC + BC$; $F_1 = S_1 \oplus 0 = S_1$, $F_2 = S_2 \oplus 1 = \overline{AC + BC}$.
  - Tasarımda iki çıkışın kullandığı çarpım terimleri toplam terim sayısını aşmamalıdır; ortak terim bulmak gerekir.
- PLA tasarım örneği (Mano Örnek 6-3) (ekrandan, 00:50:00)
  - $F_1(A,B,C) = \sum m(3,5,6,7)$, $F_2(A,B,C) = \sum m(1,2,3,7)$.
  - Doğrudan sadeleştirme 5 farklı terim verir, 4 terimlik PLA'ya sığmaz. $F_1$'in tümleyeni sadeleştirilip çıkışta XOR ile tersine çevrilir: $F_1 = \overline{\bar A \bar B C + \bar A B \bar C + \bar B \bar C}$, $F_2 = \bar A \bar B C + \bar A B \bar C + BC$. Toplam 4 terim.
- PAL (ekrandan, 00:55:00 ve 01:00:00)
  - OR katmanı sabit olduğundan bir çıkış en fazla OR girişi kadar terimin toplamı olabilir (örnekte 3).
  - Bir çıkış geri beslenerek başka bir çıkışın AND katmanına giriş yapılabilir; böylece çok seviyeli fonksiyonlar kurulur.
  - Örnek: $W = AB\bar C + \bar A \bar B C \bar D$, $X = A + BCD$, $Y = \bar A B + CD + \bar B \bar D$, $Z = W + A\bar C \bar D + \bar A \bar B \bar C D$.
- Bellek hiyerarşisi ve kelime (word)
  - Yazmaçlar, L1, L2, L3 ön bellek, ana bellek (RAM) ve disk. Veri bulunamazsa bir alt seviyeden getirilir.
  - Mikroişlemcinin yazmaç boyu kelime (word) uzunluğudur. Örnekler: IBM 360 24 bitlik adresle 16.777.216 bayt, Intel 8080 16 bitlik adresle 65.536 bayt adresler (ekrandan, 01:15:00).
- RAM ve chip select
  - RAM'de veri girişi, veri çıkışı, adres, okuma/yazma (R/$\overline{W}$) ve chip select (CS) uçları vardır. CS seçilmeyen entegreyi giriş ve çıkıştan yalıtır.
  - CS = 0 ise işlem yoktur; CS = 1 ve R/$\overline{W}$ = 0 ise yazma, CS = 1 ve R/$\overline{W}$ = 1 ise okuma yapılır.
- SRAM ve DRAM
  - SRAM hücresi latch'tir; bir bit için 6 transistör gerekir. Pahalıdır ama hızlıdır, tazeleme istemez.
  - DRAM hücresi bir transistör ve bir kapasitördür (ekrandan, 01:20:00). Kaçak akım yüzünden yük azalır, periyodik tazeleme (refresh) gerekir. Ucuzdur.
- SRAM hücresi ve bit dilimi (ekrandan, 01:25:00 ve 01:30:00)
  - RAM hücresi: SR latch, select ucu, $B$ ve $\bar B$ veri girişleri, $C$ ve $\bar C$ çıkışları. Select 0 iken hücre yalıtılır.
  - Bit dilimi $2^n$ tane 1 bitlik hücreden oluşur. Word select hatlarından yalnız biri 1 olur; bunu bir dekoder sağlar. Okumada SR girişlerine 0, 0 gider ve değer korunur; okunan değer ayrı bir read logic latch'inde tutulur. Bit select entegreyi etkinleştirir.
- $16 \times 1$ RAM ve $4 \times 4$ hücre dizisi (ekrandan, 01:35:00)
  - Adresin iki biti satır dekoderine, iki biti sütun dekoderine gider. Örnek: 1001 adresinde satır 10, sütun 01 seçilir.
  - Bir satırın dört hücresi aynı anda dışarı alınırsa aynı yapı $4 \times 4$ (dört gözlü, 4 bitlik) bellek olur: veri yolu genişletme.
- Kapasite ve veri yolu genişletme
  - $K = 2^{10}$, $M = 2^{20}$, $G = 2^{30}$. $64\text{K} = 2^{16}$ (16 adres ucu), $256\text{K} = 2^{18}$ (18 adres ucu).
  - $256\text{K} \times 8$, dört $64\text{K} \times 8$ SRAM ile (kapasite genişletme): $A_0$–$A_{15}$ ortak, $A_{17}A_{16}$ 2'den 4'e dekodere, dekoderin enable ucu dış CS'ye, çıkışları dört entegrenin CS uçlarına gider (ekrandan, 01:50:00).
  - $64\text{K} \times 16$, iki $64\text{K} \times 8$ SRAM ile (veri yolu genişletme): adres, CS ve R/$\overline{W}$ ortak; biri $D_0$–$D_7$, diğeri $D_8$–$D_{15}$ tutar (ekrandan, 02:00:00).
  - $256\text{K} \times 16$, sekiz $64\text{K} \times 8$ SRAM ile: dört satır, iki sütun; dekoderin her çıkışı bir çiftin CS uçlarına gider (ekrandan, 02:05:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- PROM'da sabit AND katmanını sağlayan şey dekoderdir
  - Dekoderin her çıkışı bir minterm ürettiği için PROM'la tasarım, doğruluk tablosunda 1 olan satırları ilgili OR kapısına bağlamaktan ibarettir. Hoca bunu en kolay yorumlanan programlanabilir aygıt olarak niteledi.
- Diyagramdaki "X" ve boşluk
  - "X" sigortanın korunduğunu, boşluk sigortanın yakıldığını gösterir. Kaç sigorta yakıldığı sorusu buradan cevaplanır.
- Adres bitlerinin sırası
  - Okuma sorularında hangi bitin en anlamlı olduğu ($A_2$ mi $A_0$ mı) slayttaki adlandırmaya göre okunmalıdır. Derste bu yüzden bir karışıklık yaşandı.
- PLA'da terim sınırı
  - İki çıkışın toplam farklı terim sayısı AND kapısı sayısını geçmemelidir. Bunun doğrudan bir yöntemi yoktur, bulmaca çözer gibi ortak terim aranır; gerekirse fonksiyonun tümleyeni yazılıp çıkış XOR ile çevrilir.
- Kapasite ve veri yolu genişletme soruları
  - Gereken entegre sayısı istenen boyutun verilen boyuta bölümüdür. Kapasite genişletmede fazladan adres bitleri dekoderle CS'yi seçer; veri yolu genişletmede CS'ler ortak bağlanır, veri hatları yan yana dizilir.
  - CS uçları kapasite genişletmede ortak bağlanırsa bütün bloklar aynı anda seçilir; bu yanlıştır.

## Kısa Tekrar Notları

- PROM: sabit AND (dekoder), programlanabilir OR. PAL: programlanabilir AND, sabit OR. PLA: ikisi de programlanabilir.
- $2^N \times M$ ROM: $N$ adres ucu, $M$ veri ucu, $2^N$ minterm.
- PROM ile fonksiyon: mintermleri OR'a bağla. Tam toplayıcı: $C_{out} = \sum m(3,5,6,7)$, $S = \sum m(1,2,4,7)$.
- PLA çıkışındaki XOR: 0 ile aynı, 1 ile tümleyen. Terim sayısı sınırlı; ortak terim gerekir.
- PAL: OR girişi sayısı kadar terim; çıkış geri beslenebilir ($Z = W + \dots$).
- SRAM: latch, 6 transistör, hızlı, pahalı. DRAM: 1 transistör + 1 kapasitör, tazeleme ister, ucuz.
- CS = 1, R/$\overline{W}$ = 0 yazma; CS = 1, R/$\overline{W}$ = 1 okuma; CS = 0 işlem yok.
- Bit dilimi: dekoder tek word select'i 1 yapar; okumada SR girişleri 0, 0 olur.
- $64\text{K} = 2^{16}$, $256\text{K} = 2^{18}$. $256\text{K}\times 8$ için 4, $64\text{K}\times 16$ için 2, $256\text{K}\times 16$ için 8 tane $64\text{K}\times 8$ gerekir.
- Kapasite genişletme: üst adres bitleri → dekoder → CS. Veri yolu genişletme: CS ortak, veri hatları yan yana.

## Detaylı Açıklamalar

- **PROM'un iç yapısı.** Bir ROM'a $N$ bitlik adres verip okuma yapıldığında $M$ bitlik veri çıkar. İçeride bu adresi çözen bir dekoder vardır: adres 000 ise 0 numaralı çıkış 1, diğerleri 0 olur. 3 girişli bir dekoderde $y_0 = \bar A \bar B \bar C$, $y_1 = \bar A \bar B C$ gibi her çıkış bir mintermdir (ekrandan, 00:35:00). Dekoder çıkışları OR kapılarının girişleriyle her noktada kesişir ve her kesişimde bir sigorta vardır. Tasarımcı korumak istediği bağlantıyı bırakır, diğerlerini yakar. $32 \times 8$ örnekte 32 satır ve 8 OR kapısı olduğundan 256 sigorta vardır; derste 1 numaralı satırda dört bağlantı korunup $256 - 4 = 252$ sigortanın yakıldığı bir durum işaretlendi (ekrandan, 00:30:00).
- **$8 \times 4$ PROM okuma.** Slayttaki diyagramda $A$, $B$, $C$ sırasıyla $A_2$, $A_1$, $A_0$'dır; $A_2$ en anlamlı bittir. $F_0$ sütununda $D_7$, $D_5$, $D_1$ işaretli olduğundan $F_0 = ABC + A\bar B C + \bar A \bar B C$ bulunur (derste bir öğrenci söyledi). Girişe 001 verilirse $D_1$ seçilir ve çıkış $F_3F_2F_1F_0 = 0011$ olur. Girişe 100 verilirse $D_4$ seçilir ve yalnız $F_1$ 1 olur: 0010 (ekrandan, 00:40:00).
- **Tam toplayıcı.** Üç giriş olduğu için $2^3 = 8$ satırlık, iki çıkış olduğu için 2 bitlik bir PROM yeter: $8 \times 2$. $C_{out}$ OR'una 3, 5, 6, 7; $S$ OR'una 1, 2, 4, 7 numaralı satırlar bağlanır. Korunan sigorta sayısı doğruluk tablosundaki 1'lerin sayısı kadardır: 8. Toplam 16 sigortadan 8'i yakılır.
- **PLA ve XOR.** PLA'da dekoder yoktur; her giriş bir tampondan geçerek hem kendisi hem tümleyeni olarak AND katmanına gelir. Örnekteki dört AND kapısı $A\bar B$, $AC$, $BC$, $\bar A B \bar C$ terimlerini üretir. Sol OR $S_2 = AC + BC$, sağ OR $S_1 = A\bar B + AC + \bar A B\bar C$ toplamını alır. Çıkış XOR'larından birine 0, diğerine 1 bağlanmıştır: $F_1 = S_1$, $F_2 = \overline{S_2} = \overline{AC}\cdot\overline{BC} = (\bar A + \bar C)(\bar B + \bar C)$ (ekrandan, 00:45:00). XOR, dekodersiz yapıda eksik kalan mintermlere tümleyen üzerinden ulaşmayı sağlar.
- **Mano Örnek 6-3.** $F_1 = AB + AC + BC$ ve $F_2 = \bar A B + \bar A C + BC$ yazılırsa $AB$, $AC$, $BC$, $\bar A C$, $\bar A B$ olmak üzere beş farklı terim çıkar; 3 girişli, 4 terimli PLA buna yetmez. Bu yüzden $F_1$'in 0'ları gruplanır: $\bar F_1 = \bar A \bar B C + \bar A B \bar C + \bar B \bar C$. $F_2$ de aynı terimleri kullanacak biçimde $\bar A \bar B C + \bar A B \bar C + BC$ diye gruplanır. Ortak terimler $\bar A \bar B C$, $\bar A B\bar C$, $\bar B\bar C$, $BC$ olmak üzere dörde iner; $F_1$ çıkışındaki XOR'a 1 verilir (ekrandan, 00:50:00). Hocaya göre üretici bütün fonksiyonların gerçeklenebildiğini garanti eder; çözüm bulunamıyorsa yeterince aranmamıştır.
- **PAL ve geri besleme.** Örnekteki 4 girişli, 3 terimli OR'lara sahip PAL'da $W$, $X$, $Y$ en fazla üç terimle yazılabilir. $Z = AB\bar C + \bar A\bar B C\bar D + A\bar C\bar D + \bar A\bar B\bar C D$ dört terimlidir. İlk iki terim $W$ olduğundan $W$ çıkışı bir tamponla AND katmanına geri verilir ve $Z = W + A\bar C\bar D + \bar A\bar B\bar C D$ olur. Hiç kullanılmayan AND kapılarının bütün bağlantıları kapalıdır, çıkışları hep 0'dır (ekrandan, 00:55:00 ve 01:00:00).
- **SRAM hücresi.** SR latch'te (S, R) = (0, 0) önceki değeri korur, (1, 0) çıkışı 1, (0, 1) çıkışı 0 yapar. RAM hücresinde select 1 iken $B$ ve $\bar B$ AND kapılarından geçip S ve R'ye gider: $B = 0$ ise $(S,R) = (0,1)$ ve $C = 0$ olur. Select 0 iken AND kapılarının çıkışları 0 olur ve hücre yalıtılır (ekrandan, 01:25:00).
- **Bit dilimi ve $16\times 1$ RAM.** Okumada R/$\overline{W}$ = 1 olduğunda write logic bütün hücrelere (0, 0) gönderir; yalnız word select'i 1 olan hücrenin çıkışı read logic'e ulaşır ve oradaki latch'te tutulur. Yazmada R/$\overline{W}$ = 0 ve bit select 1 iken veri girişi seçili hücreye (1, 0) ya da (0, 1) olarak gider. $16 \times 1$ RAM'de 4 adres biti 16 word select üretir; $4 \times 4$ dizide $A_3A_2$ satırı, $A_1A_0$ sütunu seçer (ekrandan, 01:30:00 ve 01:35:00).
- **$256\text{K} \times 8$ tasarımı.** 18 adres bitinin düşük 16'sı ($A_0$–$A_{15}$) dört entegreye ortak gider. $A_{17}$ ve $A_{16}$ bir 2'den 4'e dekoderin girişlerine, dış CS dekoderin enable ucuna bağlanır; $Y_0$–$Y_3$ dört entegrenin CS'sine gider. Veri çıkışları ortak 8 bitlik hatta ($D_0$–$D_7$) bağlanır; normalde araya üç durumlu tampon konur. 3FFFF H adresine 0 yazmak için $A_{17}A_{16} = 11$ ile $Y_3$ (dördüncü entegre) seçilir, kalan 16 bit FFFF olduğundan o entegrenin son gözüne yazılır. 00000 H adresi birinci entegrenin ilk gözüdür; adres alanı 64K'lık bloklar halinde entegrelere dağılır (ekrandan, 01:50:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
