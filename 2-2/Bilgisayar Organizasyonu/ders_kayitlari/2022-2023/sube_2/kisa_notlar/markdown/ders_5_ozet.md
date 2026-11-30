# Ders 5 Çalışma Özeti

## Genel Konular

- Dersin ilk bölümü bir kısa sınavın sorularının çözümüdür (lojik devreler tekrarı). İkinci bölümde Mano ve Kime'nin "Logic and Computer Design Fundamentals" kitabının 7. bölümüne geçilir: yazmaçlar, datapath ve kontrol birimi, yazmaç transfer dili (RTL) ve mikro işlemler.
- Kısa sınav soruları (ekrandan, 00:10:00 – 00:45:00)
  - 3 değişkenli $y = f(a,b,c)$ için farklı lojik fonksiyon sayısı $2^{2^3} = 2^8 = 256$'dır.
  - $\{AND, OR\}$ tam küme değildir: bu iki kapıyla NOT elde edilemez. $\{OR, NOT\}$ ise tam kümedir, çünkü De Morgan ile $A \cdot B = (A' + B')'$.
  - $(1000\,0000)_2$ işaretsiz 128, ikiye tümleyenli işaretli $-128$'dir.
  - $f = \sum m(0,2,6,8) + d(1,3,4,10,15)$ için minimal çarpımlar toplamı $x'w' + y'w'$; $f = \prod M(5,7,9,11,12,13,14) + d(1,3,4,10,15)$ için minimal toplamlar çarpımı $(x'+y')\,w'$'dir.
  - Girişleri $a, c, a, b$ ve seçim uçları $S_1 = b$, $S_0 = c$ olan 4'e 1 MUX'un çıkışı $f = a + c$'dir.
  - Aktif-sıfır çıkışlı 2'ye 4 dekoderin $Y_0$ ve $Y_2$ çıkışları NAND'e girerse $f = Y_0 + Y_2$ olur; mintermler $m(0,2)$.
  - Paralel yüklemeli sayıcıda başlangıç değeri $1001 = 9$, Load ucu $Q_2$'ye bağlı: sayıcı 9, 10, 11, 12 sayıp tekrar 9'a döner.
  - 4×16 dekoder ve 3 OR kapısıyla iki bitlik iki sayının toplamı: korunan sigorta sayısı (tablodaki 1'ler) 22, toplam sigorta $16 \times 3 = 48$, atılması gereken 26.
- Paralel yüklemeli yazmaç
  - Saat girişi olan bileşen senkrondur; her bit için bir D flip-flop vardır ve saat hepsine ortaktır.
  - Aktif-sıfır Clear ucu flip-flopların reset uçlarına bağlıdır ve genellikle asenkron çalışır.
  - Load ucunu saate kapı olarak eklemek (OR ile) saati bozar; doğru yol D girişinin önüne kombinasyonel mantık koymaktır.
  - Enable'lı D flip-flop: $D = \overline{EN}\,q + EN\,D_i$ (ekrandan, 01:05:00).
- Datapath ve kontrol birimi (ekrandan, 01:25:00)
  - Kontrol birimi yüksek seviyeli komutları bit seviyesinde kontrol sinyallerine (load, clear, toplama/çıkarma seçimi vb.) çevirir.
  - Datapath ALU, yazmaçlar ve bellek elemanlarını ve aralarındaki bütün yolları içerir. Durum sinyalleri (taşma, elde) datapath'ten kontrol birimine döner.
- Yazmaç transfer dili (RTL)
  - $K_1: R2 \leftarrow R1$: $K_1 = 1$ iken saatin yükselen kenarında R1, R2'ye aktarılır (ekrandan, 01:30:00).
  - Sembol tablosu (ekrandan, 01:35:00): `←` yazmaç transferi, `+`, `−`, `^` (AND), `v` (OR), `⊕` (XOR), üst çizgi (NOT), `sl`/`sr` öteleme, `A(3:0)` bit aralığı, `||` birleştirme. VHDL ve Verilog karşılıkları da tabloda vardır.
  - Eş zamanlı transfer ($R1 \leftarrow R2,\ R2 \leftarrow R1$) içerikleri takas eder; aynı işlemler sırayla yapılırsa iki yazmaçta da aynı değer kalır.
- Aritmetik mikro işlemler (ekrandan, 01:55:00)
  - $\overline{R2}$ bire tümleyen, $\overline{R2} + 1$ ikiye tümleyen (yani $-R2$), $R1 + \overline{R2} + 1$ ise $R1 - R2$'dir.
  - Toplayıcı-çıkarıcı: Y girişleri $A/S$ sinyaliyle XOR'lanır ve $A/S$ aynı zamanda $C_{in}$'e girer. $A/S = 0$ toplama, $A/S = 1$ çıkarma.
  - Aynı datapath'te kontrol sinyalleri ve uygun ön yüklemelerle tümleyen, eksiltme gibi işlemler de yapılabilir.
- Durum bitleri: işaretsiz sayıda C (son elde), işaretli sayıda $V = C_n \oplus C_{n-1}$ (ekrandan, 02:00:00). Örnek: 4 bitte $7 + 6$ taşar.
- Lojik mikro işlemler (ekrandan, 02:05:00): NOT, AND, OR, XOR sonuçları bir 4'e 1 MUX'un girişlerine bağlanır, seçim uçları işlemi seçer.
- Öteleme ve ötelemeli yazmaçlar
  - $R1 \leftarrow sl\ R2$, $R1 \leftarrow sr\ R2$ (ekrandan, 02:20:00).
  - MUX'la kaynak yazmaç seçimi (ekrandan, 02:25:00), seri giriş/seri çıkış ötelemeli yazmaç, Shift/Load girişli yazmaç (ekrandan, 02:35:00) ve MUX'lu çift yönlü ötelemeli yazmaç.
- Yazmaçlar arası transfer yapıları (ekrandan, 02:45:00): adanmış MUX'lar (dedicated multiplexers) ve tek yol (single bus). Ayrıca üç durumlu tamponlu (three-state) çift yönlü yol.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bir blokta saat girişi görmek onun senkron bileşen olduğunu söyler.
  - Senkron bileşen saatin kenarıyla güncellenir; saat ucu olmayan kapı devreleri asenkron çalışır, çıkış yalnız kapı gecikmesinden sonra değişir.
- Saate müdahale etmek (Load'u saatle OR'lamak) iki sorun çıkarır.
  - Senkron tasarım bozulur.
  - Load uzun süre 1 tutulursa her yükselen kenarda yeniden yükleme yapılır, değişen girişler de kaydedilir.
- RTL gösterimine alışmak bu bölümden sonrası için çok önemlidir.
- $\overline{R2}$ ile $\overline{R2} + 1$ farklıdır: ilki bire tümleyen, ikincisi ikiye tümleyendir (eksi bir ile çarpma). $R1 + \overline{R2} + 1$ ise $R1 - R2$'dir.
- MUX kullanmak tasarımları büyük ölçüde kolaylaştırır ve esnekleştirir; karmaşık kombinasyonel tasarımlar yerine işlem sonuçları MUX girişlerine bağlanır.
- Kontrol sinyallerini şimdilik elle veriyoruz; bunları ileride kontrol birimi üretecek.

## Kısa Tekrar Notları

- $n$ değişkenli farklı fonksiyon sayısı: $2^{2^n}$.
- Tam küme: $\{AND,OR,NOT\}$, $\{NAND\}$, $\{NOR\}$, $\{OR,NOT\}$. $\{AND,OR\}$ ve yalnız XOR tam küme değildir.
- İkiye tümleyende negatif sayının genliği: bire tümleyen + 1.
- Enable'lı D flip-flop: $D = \overline{EN}\,q + EN\,D_i$.
- $K_1: R2 \leftarrow R1$ koşullu transferdir.
- Toplayıcı-çıkarıcı: $A/S = 0$ toplama, $A/S = 1$ çıkarma ($X + \overline{Y} + 1$).
- $V = C_n \oplus C_{n-1}$; işaretsizde C'ye bakılır.
- Adanmış MUX yapısında bir yazmaç kendine atanamaz ama eş zamanlı farklı transferler yapılabilir. Tek yolda aynı anda yalnız bir kaynak yola çıkabilir.
- Üç durumlu tampon, giriş ve çıkışın aynı yolu paylaşmasını sağlar; bedeli ek enable sinyallerini yönetmektir.

## Detaylı Açıklamalar

- **Kısa sınavdan seçilmiş çözümler.** Minterm sorusunda Karnaugh haritasının dört köşesi (0, 2, 8 ve don't care 10) bir grup oluşturur ve $y'w'$ verir. 0, 2 ve don't care 4 ile 6 ise $x'w'$ grubunu verir. Böylece $f = x'w' + y'w'$ olur. Maksterm sorusunda 0'lar gruplanır. 0'ların çoğu $w = 1$ olan sütunlardadır ve $w'$ çarpanını verir. Kalan 12 ve 14 ile don't care 13 ve 15 için $(x' + y')$ gelir; sonuç $(x' + y')\,w'$. MUX sorusunda mintermler tek tek yazılır: $b'c'a + b'c\,c + bc'a + bc\,b = c'a + c = a + c$. Dekoder sorusunda çıkışlar aktif-sıfırdır; NAND kapısı De Morgan ile $\overline{Y_0}$ ile $\overline{Y_2}$'nin OR'u gibi davranır. Yazmaç bit kesiti sorusunda yalnız $Q_1$ sütununa bakmak yeterlidir: MUX girişleri sırasıyla $P_1$, $q_0$, $q_2$ ve 0'dır, bu yüzden "2 numaralı girişe $q_3$ bağlıdır" şıkkı yanlıştır (ekrandan, 00:35:00). Sayıcı sorusunda D flip-flopla 0-1 sayan yapı için $\overline{Q}$ girişe beslenir. T flip-flopta $T = 1$, JK'da $J = K = 1$ toggle sağlar; T'ye $\overline{Q}$ bağlamak yanlıştır.
- **Paralel yüklemeli yazmaç ve enable.** 4 bitlik yazmaç dört D flip-flop ile kurulur, saat ve Clear ortaktır (ekrandan, 00:50:00). Load'u saate eklemek yerine D girişinin önüne bir devre koyulur. Bu devrenin doğruluk tablosu EN, $D_i$ ve önceki durum $q_i$ girişleriyle kurulur. $EN = 0$ iken $q_i$ korunur, $EN = 1$ iken $D_i$ yüklenir. D flip-flopta girişe sonraki durum verildiği için Karnaugh haritasından $D = \overline{EN}\,q_i + EN\,D_i$ bulunur. Bu ifade slayttaki "D flip-flop with enable" devresidir.
- **Datapath ve kontrol birimi.** Bir assembly komutu (örneğin toplama) geldiğinde kontrol birimi hangi yazmaca yazılacağını, toplayıcıya hangi seçim sinyalinin gideceğini belirler. Datapath ise veri girişi, yazmaçlar, ALU ve yolları içerir. ALU'nun durum bitleri (elde, taşma, sıfır) kontrol birimine geri döner ki dallanma gibi kararlar verilebilsin. Gerçek bir işlemci çiziminde bu iki kısım iç içedir; iki kutu kavramsal bir ayrımdır.
- **Toplayıcı-çıkarıcı ve datapath örnekleri.** Hoca R1, R2 kaynak, R0 hedef ve ortada 4 bitlik toplayıcı-çıkarıcı olan bir yapı çizer (ekrandan, 01:55:00). $R0 \leftarrow R1 + R2$ için $L_3 = 1$, $A/S = 0$ verilir. $R0 \leftarrow \overline{R2}$ için önce R1'e tüm bitleri 1 olan değer yüklenir, sonra $A/S = 1$ ile $R1 + \overline{R2} + 1$ hesaplanır. Tüm bitleri 1 olan sayıya 1 eklenince taşma olur ve geriye yalnız $\overline{R2}$ kalır. $R0 \leftarrow \overline{R2} + 1$ için R1'e 0 yüklenip çıkarma yapılır. $R0 \leftarrow R1 - 1$ için R2'ye 1 yüklenip çıkarma yapılır.
- **Taşma örneği.** 4 bitte işaretli aralık $-8 \ldots 7$'dir. $0111 + 0110 = 1101$ işleminde en anlamlı bite giren elde 1, çıkan elde 0'dır. $1 \oplus 0 = 1$ olduğu için taşma vardır; gerçekten $13 > 7$.
- **Adanmış MUX ve tek yol.** Adanmış MUX yapısında her yazmacın kendi 2'ye 1 MUX'u vardır ve girişleri diğer iki yazmaçtır. Bu yüzden $R0 \leftarrow R1,\ R2 \leftarrow R1$ aynı anda yapılabilir ($L_0 = L_2 = 1$, $S_0 = S_2 = 1$), ama $R0 \leftarrow R0$ yapılamaz. Tek yol yapısında 3'e 1 MUX bir kaynağı yola çıkarır. Aynı kaynaktan birden çok hedefe yazmak mümkündür, ama farklı kaynaklı iki eş zamanlı transfer (örneğin takas) yapılamaz. Üç durumlu tampon kullanan yapıda yazmaçlar aynı yolu hem giriş hem çıkış için kullanır; tampon kapalıyken çıkış yüksek empedanstadır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
