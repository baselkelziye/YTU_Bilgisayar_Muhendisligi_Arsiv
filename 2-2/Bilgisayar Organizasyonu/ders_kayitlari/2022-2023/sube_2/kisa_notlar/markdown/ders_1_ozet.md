# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin kapsamı ve konu akışı
  - Ders, lojik devre bilgisinden başlayıp bir merkezi işlem biriminin nasıl tasarlandığına kadar giden, basitten karmaşığa ilerleyen bir donanım dersidir.
  - Ekrandaki haftalık plandaki konular (ekrandan, 00:10:00): bilgisayar donanımına giriş; kombinasyonel ve ardışıl lojik devreler; saklayıcı ve sayıcılar, programlanabilir yapılar (PLD, PLA, PAL); bellek birimleri (RAM, ROM); saklayıcı transfer işlemleri ve ortak veri yolu oluşturma; komut yapısı ve adresleme yöntemleri; merkezi işlem birimi tasarımı; merkezi işlem birimi tasarımı ve pipeline ile veri işleme; giriş/çıkış birimleri ve haberleşme; ön bellek yapısı ve eşleme (map) teknikleri; sanal bellek yapısı ve sayfa tabloları.
  - Hedef: kapılardan flip-flop ve saklayıcılara, oradan saklayıcılar arası transfer işlemlerine ve sonunda tek çevrimli (single cycle) bir işlem biriminin tasarımına ulaşmak. Son haftalarda ön bellek (L1, L2 cache), eşleme teknikleri ve sayfa tabloları ele alınacak; bunlar İşletim Sistemleri dersinde de kullanılır.
  - Referans kitap: M. M. Mano ve C. R. Kime, *Logic and Computer Design Fundamentals*, 5. baskı (2015) (ekrandan, 00:10:00). Ders slaytları büyük ölçüde bu kitabın şekillerinden oluşur.
- Temel lojik kapılar
  - AND, OR, NOT, NAND, NOR, XOR kapılarının sembolleri ve doğruluk tabloları (ekrandan, 00:25:00).
  - Gösterim: $X\cdot Y$ (ya da $XY$) AND, $X+Y$ OR, $X'$ değil. NAND $=(XY)'$, NOR $=(X+Y)'$, XOR $= XY' + X'Y$.
  - Sayısal tasarımda NAND ve NOR öne çıkar: aynı işi AND/OR ile yapan tasarımlardan daha az transistör gerektirirler.
  - Kapı gecikmesi: girişin değişmesiyle çıkışın değişmesi arasında, transistörlerin anahtarlanmasından doğan küçük ama her zaman var olan bir gecikme.
- Tam (complete) kapı kümeleri
  - Yalnız kümedeki kapı türleriyle her lojik fonksiyon gerçeklenebiliyorsa küme tamdır; gereksiz eleman içermeyen tam kümeye minimal tam küme denir (ekrandan, 00:30:00).
  - {AND, OR, NOT} tamdır ama minimal değildir: AND, De Morgan ile OR ve NOT cinsinden yazılabilir, $AB = (A' + B')'$.
  - {AND, NOT}, {OR, NOT}, {NAND}, {NOR} tam kümelerdir. Tek başına NAND ya da NOR ile her kapı gerçeklenebilir.
  - Yalnız NAND ile: iki girişi birleştirilmiş NAND bir NOT'tur, $(AA)' = A'$; NAND'in arkasına NOT gibi bağlanmış bir NAND konursa AND elde edilir (2 NAND); girişleri NAND-NOT ile terslenip bir NAND'e verilirse $(X'Y')' = X+Y$ yani OR elde edilir (3 NAND).
- Lojik fonksiyonların ifade biçimleri
  - Doğruluk tablosu, lojik ifade, grafik (şematik) biçim ve HDL kodu (ekrandan, 00:40:00).
  - Tasarım akışı: önce doğruluk tablosu kurulur, sonra çıkış girişler cinsinden lojik ifadeye çevrilir, bu ifade kapılarla çizilir ya da HDL ile yazılır.
  - $n$ girişli bir doğruluk tablosu $2^n$ satırlıdır; her satırın çıkışı 0 ya da 1 olabileceğinden yazılabilecek farklı fonksiyon sayısı $2^{2^n}$'dir. Üç değişken için $2^{2^3} = 256$.
- Çoğunluk (majority) fonksiyonu
  - Üç girişten çoğunluğu 1 ise çıkış 1'dir. Çıkış sütunu ($abc = 000 \ldots 111$): 0, 0, 0, 1, 0, 1, 1, 1.
  - Minterm (çarpımların toplamı) biçimi: $M = a'bc + ab'c + abc' + abc$ (ekrandan, 00:50:00).
  - Maxterm (toplamların çarpımı) biçimi: $M = (a+b+c)(a+b+c')(a+b'+c)(a'+b+c)$ (ekrandan, 00:55:00).
  - Lojik çıkarımla indirgenmiş biçim: $M = AB + BC + AC$. Yalnız NAND ile: $F = \big((AB)'(BC)'(AC)'\big)'$ (ekrandan, 01:05:00).
- Boole cebri ve De Morgan
  - Etkisiz eleman, tümleyen, değişme, dağılma, idempotent ve yutan eleman (null) eşitlikleri; her birinin AND ve OR biçimi (ekrandan, 01:00:00).
  - De Morgan: $(A+B)' = A'B'$, $(AB)' = A' + B'$. Parantez dışındaki değil içeri dağıtılırken her eleman terslenir, AND OR'a, OR AND'e döner.
  - $AB + CD$'nin yalnız NAND ile gerçeklenmesi: $AB + CD = \big((AB)'(CD)'\big)'$, yani iki NAND'in çıkışları üçüncü bir NAND'e girer.
- Karnaugh haritası ile indirgeme
  - Minterm ve maxterm ifadeleri sadeleştirme yapmaz; daha az kapı için indirgenmiş fonksiyon gerekir. Karnaugh haritası bunun bir yoludur.
  - Satır ve sütun etiketleri Gray sırasıyla yazılır (00, 01, 11, 10): komşu kutular arasında yalnız bir bit değişir.
  - 1'ler 2'nin kuvveti büyüklüğünde (1, 2, 4, 8) olabildiğince büyük gruplara alınır. Dörtlü grup iki değişkeni, ikili grup bir değişkeni düşürür. Grup içinde değişmeyen değişken 0 ise tümleyeniyle, 1 ise kendisiyle yazılır.
  - Üç değişkenli örnek: çıkışlar $m_0 \ldots m_7 = 1,0,1,0,1,1,1,0$ için $f = x_3' + x_1x_2'$ (ekrandan, 01:35:00).
  - Dört değişkenli örnek (iki bitlik karşılaştırıcı): $(b_1b_0)_2 > (a_1a_0)_2$ ise 1. Sonuç $f = a_1'b_1 + a_1'a_0'b_0 + a_0'b_1b_0$ (ekrandan, 01:45:00).
  - Haritanın kenarları birbirine komşudur; dört köşe de ortak bir grup oluşturabilir.
  - Çapraz (dama tahtası gibi) dizilmiş 1'ler XOR'a işaret eder: iki değişkende $AB' + A'B = A \oplus B$, üç değişkende tek sayıda 1 içeren satırlar için $A \oplus B \oplus C$.
- Don't care (önemsiz) durumlar
  - Tasarımcının "bu girişlerde çıkış önemli değil" dediği satırlar X ile gösterilir; gruplamayı büyütmek için 1 ya da 0 kabul edilebilir.
  - Örnek: $F(A,B,C,D) = \sum m(1,3,7,11,15)$, $d(A,B,C,D) = \sum m(0,2,5)$. Bir çözüm $F = A'B' + CD$, diğer bir çözüm $F = A'D + CD$ (ekrandan, 02:00:00). Bu tür soruların çoğunlukla tek çözümü yoktur.
- Sayı gösterimleri
  - İşaretsiz ikili, sekizli ve onaltılı gösterim; $00001111_2 = 0F_{16}$ (ekrandan, 01:50:00).
  - İşaretli gösterimlerde en anlamlı bit işaret bitidir. İşaret-büyüklük ve 1'e tümleyende iki ayrı sıfır ($+0$, $-0$) vardır; 2'ye tümleyen bu sorunu çözer.
  - 2'ye tümleyen çözme: işaret biti 1 ise bitlerin tersi alınıp 1 eklenir, büyüklük bulunup eksi işareti konur. $1100 \rightarrow -4$, $0100 \rightarrow +4$.
- Kombinasyonel bloklar: multiplexer (MUX)
  - $n$ girişten birini seçip tek çıkışa bağlar; $\log_2 n$ seçim ucu vardır; "$n$-to-1" ya da "$n \times 1$ MUX" diye anılır (ekrandan, 02:20:00).
  - 2'ye 1 MUX: $F = S'W_0 + SW_1$. 4'e 1 MUX: $f = S_1'S_0'W_0 + S_1'S_0W_1 + S_1S_0'W_2 + S_1S_0W_3$; birinci katta AND kapıları, son katta bir OR (ekrandan, 02:25:00).
  - Soyutlama ile büyütme: üç adet 2'ye 1 MUX ile 4'e 1 MUX (ilk kattaki iki MUX'un seçim ucu $S_0$, son MUX'un seçim ucu $S_1$); beş adet 4'e 1 MUX ile 16'ya 1 MUX (ekrandan, 02:35:00).
  - MUX ile fonksiyon gerçekleme: 16'ya 1 MUX'un veri girişlerine karşılaştırıcının çıkış sütunu sırasıyla verilir, seçim uçlarına $A_1A_0B_1B_0$ bağlanır.
- Kombinasyonel bloklar: decoder
  - $n$ giriş, $2^n$ çıkış; aynı anda yalnız bir çıkış 1 olur. Adres çözümlemede (RAM, ROM tasarımı) kullanılacak.
  - 2'ye 4 decoder: $y_0 = En\,w_1'w_0'$, $y_1 = En\,w_1'w_0$, $y_2 = En\,w_1w_0'$, $y_3 = En\,w_1w_0$ (ekrandan, 02:45:00). Her çıkış bir mintermdir. $En = 0$ ise bütün çıkışlar 0'dır.
  - Aktif-sıfır (yuvarlakla gösterilen) enable ya da çıkışlarda doğruluk tablosu buna göre değişir (ekrandan, 02:50:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Kapı çizimleri
  - Sınavda çizdiğiniz kapının şekline güvenmiyorsanız üstüne adını (AND, NAND, NOR) yazın; aksi halde doğru düşünülmüş bir tasarım yanlış okunabilir.
- $2^{2^n}$ sorusu
  - "Üç değişkenle kaç farklı lojik fonksiyon yazılabilir?" sorusunun hocanın sorduğu sorulardan biri olduğunu belirtti; cevap 256.
- Minterm/maxterm için pratik kural
  - Minterm toplamında yalnız çıkışı 1 olan satırlar yazılır (0 ile çarpılanlar düşer); maxterm çarpımında yalnız çıkışı 0 olan satırlar yazılır (1 ile toplanan terim 1 olur, çarpımı etkilemez).
- 1'e ve 2'ye tümleyen
  - Ders boyunca sürekli 2'ye tümleyen mantığı kullanılacağı için bu gösterimin bilinmesi çok önemli; eksik olanlar bu kısmı tekrar çalışmalı.
- Karnaugh'ta grup büyüklüğü
  - Ne kadar büyük grup alınırsa o kadar sadeleşir; don't care'lar grubu büyütmek için kullanılabilir ama zorunlu değildir.
- MUX ve decoder'ın ileride kullanımı
  - MUX işlemci tasarımında toplama, çıkarma, çarpma gibi sonuçlardan hangisinin çıkışa gideceğini seçmek için; decoder ise mintermleri doğrudan ürettiği için bellek adres çözümlemesinde kullanılacak.

## Kısa Tekrar Notları

- NAND ve NOR tek başına tam kümedir; {AND, OR, NOT} tamdır ama minimal değildir.
- NAND ile NOT: iki girişi birleştir. NAND ile AND: 2 NAND. NAND ile OR: 3 NAND.
- $n$ değişkenle $2^{2^n}$ farklı fonksiyon; $n=3$ için 256.
- Minterm: 1 olan satırlar, değişken 0 ise tümleyen. Maxterm: 0 olan satırlar, değişken 1 ise tümleyen.
- Çoğunluk fonksiyonu: $M = AB + BC + AC$.
- De Morgan: $(A+B)' = A'B'$, $(AB)' = A'+B'$.
- Karnaugh: Gray sırası 00, 01, 11, 10; kenarlar ve köşeler komşu; dörtlü grup 2, ikili grup 1 değişken düşürür.
- Don't care (X) istenirse 1 sayılır; aynı fonksiyonun birden fazla doğru indirgenmiş biçimi olabilir.
- 2'ye tümleyen: işaret biti 1 ise tersle, 1 ekle, eksi koy. $1100 = -4$.
- $n \times 1$ MUX: $\log_2 n$ seçim ucu. 2'ye 1'lerden 4'e 1: 3 MUX; 4'e 1'lerden 16'ya 1: 5 MUX.
- 2'ye 4 decoder: her çıkış $En$ ile bir mintermin çarpımı.

## Detaylı Açıklamalar

- **Tam küme fikri.** Hoca, tam küme kavramını lineer cebirdeki lineer bağımsızlığa benzetti: kümedeki bir kapı diğerleri cinsinden yazılabiliyorsa o kapı fazladır ve küme minimal değildir. {AND, OR, NOT} kümesinde AND, $AB = (A'+B')'$ olduğundan OR ve NOT ile yazılabilir. {AND, NOT} kümesinde ise AND ile NOT birbirinden elde edilemez ama OR bunlardan elde edilir: $A+B = (A'B')'$. NAND ve NOR'un tek başına yeterli olması, tasarımların bu kapılara kaymasının nedenlerinden biridir.

- **Yalnız NAND ile kapı üretme.** NOT için tek girişi NAND'in iki ucuna birden verirsiniz: $A=0$ iken çıkış 1, $A=1$ iken 0 olur. AND için NAND çıkışı $(XY)'$ bir NAND-NOT'tan geçirilir: $((XY)')' = XY$. OR için tersten düşünülür: son kapı NAND ise, çıkışın $X+Y = (X'Y')'$ olması için girişlerin $X'$ ve $Y'$ olması gerekir; bunlar da birer NAND-NOT ile elde edilir, toplam 3 NAND. Benzer biçimde $AB + CD = \big((AB)'(CD)'\big)'$ olduğundan iki NAND'in çıkışı üçüncü bir NAND'e verilerek iki seviyeli NAND devresi kurulur. Çoğunluk fonksiyonu da aynı yoldan $\big((AB)'(BC)'(AC)'\big)'$ ile üç adet iki girişli NAND ve bir adet üç girişli NAND ile gerçeklenir; dıştaki değil içeri dağıtılınca doğrudan $AB + BC + AC$ çıkar.

- **Çoğunluk fonksiyonunun minterm ve maxterm biçimleri.** Doğruluk tablosunda çıkışın 1 olduğu satırlar 3, 5, 6, 7'dir. Minterm biçiminde her satırın mintermi çıkışla çarpılıp toplanır, $M = \sum m_i M(i)$; 0 çıkışlı satırlar düşer ve $M = a'bc + ab'c + abc' + abc$ kalır. Maxterm biçiminde $M = \prod (M_i + M(i))$ yazılır; 1 çıkışlı satırların terimi 1 olur ve çarpımı etkilemez, böylece yalnız 0 çıkışlı satırlar (0, 1, 2, 4) kalır: $(a+b+c)(a+b+c')(a+b'+c)(a'+b+c)$. Bu iki biçim de sadeleştirme yapmaz; slayttaki $AB + BC + AC$ biçimine "çıkış ne zaman 1 olur?" diye düşünerek lojik çıkarımla ulaşılır. Bir öğrencinin sorduğu XOR ile sadeleştirme konusu Karnaugh haritası sonrasına bırakıldı.

- **Karnaugh haritası örnekleri.** Üç değişkenli örnekte $x_3 = 0$ satırının tamamı 1'dir; bu dörtlü grupta $x_1$ ve $x_2$ değişir, yalnız $x_3 = 0$ sabittir, sonuç $x_3'$. Kalan $m_5$ tek başına değil, $m_4$ ile ikili grup yapılır; bu grupta $x_3$ değişir, $x_1 = 1$, $x_2 = 0$ sabittir, sonuç $x_1x_2'$. Toplam $f = x_3' + x_1x_2'$. İki bitlik karşılaştırıcı örneğinde 16 satırlık tablo $(b_1b_0)_2 > (a_1a_0)_2$ koşuluna göre doldurulur, satırlar $a_1a_0$, sütunlar $b_1b_0$ olacak şekilde haritaya yerleştirilir. Dörtlü grup $\{2,3,6,7\}$ $a_1'b_1$'i, ikili grup $\{1,3\}$ $a_1'a_0'b_0$'ı, ikili grup $\{3,11\}$ $a_0'b_1b_0$'ı verir. Minterm biçiminde 6 adet dört değişkenli çarpım olacakken indirgenmiş biçimde biri iki, ikisi üç değişkenli üç terim kalır.

- **Don't care örneği.** $\sum m(1,3,7,11,15)$ ve $d = \sum m(0,2,5)$ için haritada 1, 3, 7, 11, 15 kutularına 1, 0, 2, 5 kutularına X, geri kalanlara 0 yazılır. İlk satır (0, 1, 3, 2) X'ler 1 sayılarak dörtlü gruplanır: $A'B'$. $CD = 11$ sütunu (3, 7, 15, 11) dörtlü grup verir: $CD$. Sonuç $F = A'B' + CD$. İlk satır yerine 1, 3, 5, 7 kutuları (5 X olarak) gruplanırsa $F = A'D + CD$ de doğru bir çözümdür. Hangisinin seçileceği tasarımcının kullanacağı kapı sayısına bağlıdır.

- **2'ye 1 MUX'lardan 4'e 1 MUX.** Hoca bunu yazılımda fonksiyon yazmaya benzetti: küçük bir tasarım bir kutuya konur ve sonra sembolüyle istenen yerde kullanılır (soyutlama). İlk katta iki adet 2'ye 1 MUX $W_0/W_1$ ve $W_2/W_3$ arasından seçim yapar, ikisinin seçim ucu ortak olarak $S_0$'a bağlanır. İkinci kattaki MUX bu iki çıkıştan birini $S_1$ ile seçer. Deneme: $S_1S_0 = 01$ için ilk kattaki MUX'lar $W_1$ ve $W_3$'ü geçirir, son MUX $S_1 = 0$ olduğu için $W_1$'i seçer; bu, 4'e 1 MUX'un beklenen davranışıdır. Aynı yolla 8'e 1 MUX $8 \rightarrow 4 \rightarrow 2 \rightarrow 1$ şeklinde 7 adet 2'ye 1 MUX ile kurulur (ara adım eklendi: sayı derste söylenmedi, katmanlardan 4+2+1). 16'ya 1 MUX için ilk katta 4, son katta 1 olmak üzere 5 adet 4'e 1 MUX gerekir.

- **Decoder ve aktif-sıfır.** 2'ye 4 decoder'ın her çıkışı yalnız bir satırda 1 olduğu için her çıkış doğrudan bir minterm (enable ile çarpılmış) olarak yazılır ve üç girişli bir AND ile iki NOT kapısıyla gerçeklenir. Enable 0 ise çip etkin değildir ve girişler ne olursa olsun bütün çıkışlar 0'dır. Sembolde enable ucuna yuvarlak konursa enable aktif-sıfırdır: çipi çalıştırmak için $En = 0$ verilir. Çıkışlara yuvarlak konursa seçilen çıkış 0, diğerleri 1 olur.

> **Ders sonrası not:** Hem enable hem de çıkışlar aktif-sıfır olduğunda, derste $En = 1$ satırı "değişmedi" denerek 0000 bırakıldı (02:49:39). Aktif-sıfır çıkışlarda "seçili değil" durumu 1 ile gösterildiği için çip etkin değilken büyük olasılıkla bütün çıkışlar 1 olmalıdır ($y_3y_2y_1y_0 = 1111$); çip etkinken ($En = 0$) seçilen çıkış 0, diğerleri 1'dir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
