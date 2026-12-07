# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin kapsamı ve hedefi
  - Ders, lojik devrelerde kombinasyonel ve ardışıl tasarımla gelinen noktadan başlayıp RISC-V mimarisini destekleyen bir işlemcinin tasarımına kadar ilerler.
  - Konu sırası: dijital soyutlama, kombinasyonel ve ardışıl mantık, Verilog ile donanım tanımlama, dijital yapı taşları (yazmaç, toplayıcı, öteleme/döndürme devresi, ALU, MUX, dekoder), komut seti mimarisi, tek çevrimli, çok çevrimli ve boru hattı (pipeline) işlemciler, gelişmiş mikromimari, önbellek, sanal bellek, giriş/çıkış sistemleri (ekrandan, 00:20:00 ve 00:30:00).
  - Temel kaynak: Harris & Harris, *Digital Design and Computer Architecture, RISC-V Edition*. Yardımcı kaynaklar: Mano & Kime, *Logic and Computer Design Fundamentals*; Bryant & O'Hallaron, *Computer Systems: A Programmer's Perspective* (ekrandan, 00:30:00).
  - Donanım tanımlama dili olarak Verilog (SystemVerilog ya da VHDL değil), derleyici olarak Icarus Verilog, dalga şekli için GTKWave kullanılacak.
- Soyutlama (abstraction) katmanları
  - Karmaşık işlemci tasarımı katmanlara bölünür: uygulama yazılımı (programlar), işletim sistemi (aygıt sürücüleri), mimari (komutlar, yazmaçlar), mikromimari (veri yolları, kontrolcüler), lojik (toplayıcılar, bellekler), dijital devreler (AND/NOT kapıları), analog devreler (yükselteçler, filtreler), aygıtlar (transistör, diyot), fizik (elektronlar) (ekrandan, 01:05:00).
  - Dersin odağı mimari, mikromimari ve lojik katmanlarıdır.
  - Her katman bir öncekini kara kutu olarak kullanır; katmanlar arası giriş ve çıkışlar tanımlıdır.
- Hiyerarşi, modülerlik, düzenlilik (regularity)
  - Problem alt problemlere bölünür (hiyerarşi); bloklar tanımlı arayüzlerle bağlanır (modülerlik); arayüzlerin net olması ve modüllerin yeniden kullanılması düzenlilik sağlar.
  - Örnek zincir: yarım toplayıcı → tam toplayıcı → N bitlik toplayıcı → toplama/çıkarma devresi → ALU çekirdeği.
- Analog ve sayısal işaretler
  - Analog işaret zamanda ve genlikte sonsuz çözünürlüklüdür; dijital (ikili) değerler ayrık değerlerin iki seviyeli özel bir alt kümesidir.
- Taban ekonomisi
  - $1..N$ arasındaki sayıları $n$ tabanında yazmanın maliyeti (karakter sayısı × basamak sayısı) $n\log_n N$'dir; minimum $n=e$'de olur; en yakın tam sayı taban 3'tür.
  - Dengeli üçlük (balanced ternary) sistem $-,0,+$ rakamlarını kullanır; negatif sayılar ek işaret biti olmadan yazılır.
- Sayı sistemleri
  - Onluk, ikilik, onaltılık dönüşümler; `0x` / `0b` önekleri ve `H` / `B` sonekleri.
  - Bit, nibble (4 bit), byte (8 bit); MSB/LSB ve en anlamlı/en az anlamlı byte.
  - Bellekte K = $2^{10}$, M = $2^{20}$, G = $2^{30}$.
- İkilik toplama, taşma ve işaretli sayılar
  - Yarım ve tam toplayıcı; işaretsiz toplamada taşmayı elde (carry) biti gösterir.
  - İşaret-büyüklük, bire tümleyen, ikiye tümleyen gösterimleri ve aralıkları.
  - İşaret genişletme (sign extension) ve sıfır genişletme (zero extension).
- Lojik kapılar ve Boole cebri
  - NOT, buffer, AND, OR, XOR, NAND, NOR, XNOR; çok girişli kapılar.
  - {AND, OR, NOT}, yalnız NAND ve yalnız NOR tam (complete) kümelerdir.
- Lojik seviyeler ve gürültü payı
  - $V_{OH}, V_{OL}, V_{IH}, V_{IL}$, yasak bölge, $NM_H$, $NM_L$.
- Transistörler ve CMOS kapılar
  - BJT (akım kontrollü, TTL), MOSFET (gerilim kontrollü), nMOS/pMOS anahtar davranışı.
  - CMOS NOT, NAND ve 3 girişli NOR kapısının transistör yapısı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Soyutlama katmanları ve arayüz tanımı
  - Hiçbir kişi ya da ekip transistörden işlemciye kadar her şeyi tek başına yürütemez; uzmanlaşmayı mümkün kılan, katmanlar arası giriş ve çıkışların tam tanımlı olmasıdır.
  - Hoca bunun mühendislik hayatında da en çok karşılaşılacak konu olduğunu söyledi: giriş ve çıkışları iyi tanımlanmış bir iş hızlı kurgulanır ve test edilir.
- Komut ile kontrol işaretleri arasındaki ilişki
  - Komutun çözülmesi, makine kodunun mikromimari blokların kontrol girişlerine giden kontrol işaretlerine dönüştürülmesidir.
  - Kontrol işaretleri doğrudan saklansaydı program çok daha fazla yer kaplardı; makine kodu bu işaretlerin sıkıştırılmış hâlidir.
  - Bir komutun desteklenmesi için arkasında donanım karşılığı olmalıdır.
- Carry bayrağının anlamı
  - İşaretsiz sayı işlemlerinde taşmayı gösteren bayrak elde (carry) bitidir.
- İşaret-büyüklüğün sorunları
  - $+6$ ile $-6$ toplandığında 0 çıkmaz; sıfırın iki gösterimi vardır ($+0$, $-0$), bu yüzden bir gösterim boşa gider.
- İkiye tümleyende işaret genişletme
  - Boş kalan yüksek bitler işaret bitiyle doldurulur; pozitif sayıda bu sıfır genişletme ile aynıdır.
- CMOS'ta enerji tüketimi
  - CMOS'ta yalnız çıkış seviyesi değişirken enerji harcanır; TTL'de hem seviye korunurken hem geçişte harcanır.

## Kısa Tekrar Notları

- Dersin odağı: mimari (ISA) → mikromimari → lojik.
- Tek çevrimli işlemcide her komut bir çevrimde biter; çok çevrimli işlemcide komut alt adımlara bölünür ama bir komut bitmeden yenisi alınmaz; boru hattında boşta kalan alt bloklar sıradaki komutların adımlarını yürütür.
- Taban ekonomisi: $\arg\min_n \; n\log_n N$ → $\ln n = 1$ → $n = e$; ayrık en iyi taban 3.
- Dengeli üçlükte bir sayının negatifi: her $+$ → $-$, her $-$ → $+$, $0$ aynı kalır.
- $N$ basamaklı onluk sayı: $[0, 10^N-1]$; $N$ bitlik ikilik sayı: $[0, 2^N-1]$, $2^N$ değer.
- 1 onaltılık basamak = 4 bit; örnek: $\text{4AF}_{16} = 0100\,1010\,1111_2$.
- Aralıklar: işaretsiz $[0, 2^N-1]$; işaret-büyüklük $[-(2^{N-1}-1), 2^{N-1}-1]$; ikiye tümleyen $[-2^{N-1}, 2^{N-1}-1]$ (ekrandan, 02:10:00).
- İkiye tümleyen alma: bitleri ters çevir, 1 ekle; ya da sağdan ilk 1 dahil olduğu gibi bırak, kalanları ters çevir.
- Çıkarma = çıkanın ikiye tümleyeniyle toplama; N bitlik toplayıcı kolayca çıkarıcıya dönüşür.
- XOR $= \bar{A}B + A\bar{B}$; XNOR $= AB + \bar{A}\bar{B}$; AND = MIN, OR = MAX.
- $NM_H = V_{OH} - V_{IH}$, $NM_L = V_{IL} - V_{OL}$ (ekrandan, 02:30:00).
- nMOS: kapıda 1 → iletim; pMOS: kapıda 0 → iletim.
- CMOS NAND: pMOS'lar paralel, nMOS'lar seri. CMOS NOR: pMOS'lar seri, nMOS'lar paralel.

## Detaylı Açıklamalar

- **Soyutlama ve yazılım-donanım ilişkisi.** Bir uygulama (örneğin sunum programı) ekran belleği, giriş/çıkış birimleri ya da bellek ayırma gibi kaynaklara doğrudan nasıl erişeceğini bilmez. Bunun için işletim sistemine başvurur. İşletim sistemi kaynaklara nasıl erişileceğini bilir, yetki yönetimini yapar (örneğin bir programın başka bir programın bellek alanına erişmesini engeller) ve aygıt sürücüleriyle donanımla konuşur. Bu konuşma, işlemcinin anladığı komutlar üzerinden olur: yazılım ile donanım arasındaki köprü komut seti mimarisidir (ISA). Komutların insanın okuyabildiği hâli assembly, işlemcinin gördüğü hâli makine kodudur. Mikromimari, birbirine veri yollarıyla bağlı fonksiyonel bloklardan (yazmaç dosyası, ALU, bellek, kontrol birimi) oluşur. Örneğin iki yazmacın toplanması için yazmaç dosyasından iki değer ALU girişlerine getirilir, sonuç yeniden yazmaç dosyasına yazılır; bunu kontrol işaretleri yönetir. Bir alt katmanda ALU, tam toplayıcılardan kurulu bir N bitlik paralel toplayıcı olarak görülebilir; tam toplayıcı da AND, OR, XOR gibi kapılarla kurulur.

- **Analogdan sayısala.** Kapılar da sonuçta elektriksel analog seviyelerle çalışır: belli bir aralıktaki gerilim lojik 0, başka bir aralıktaki lojik 1 diye yorumlanır. Tarihte hesaplama birimleri önce mekanik, sonra elektromekanik, sonra elektronik olmuştur. Analog bilgisayarlar işlemsel yükselteçlerle (integral ve türev alan devreler) sürekli kontrol işaretleri işler. Sayısal sistemler tasarımı çok kolaylaştırdığı için bugün neredeyse her alanda kullanılır; analog sistemler ancak çok yüksek frekans ve doğruluk gereken yerlerde öne çıkar. Charles Babbage'ın Analytical Engine'i dişlilerle çalışan, 10 değerli gösterim kullanan mekanik bir tasarımdı ama gerçeklenemedi.

- **Taban ekonomisi türetmesi.** $1..N$ sayılarını $n$ tabanında yazmak için $n$ farklı karakter ve $\log_n N$ basamak gerekir. Maliyet $n \log_n N = \dfrac{n \ln N}{\ln n}$ olarak yazılır, $\ln N$ sabit olduğu için dışarı alınır. Türev: $\dfrac{d}{dn}\left(\dfrac{n}{\ln n}\right) = \dfrac{1}{\ln n} - \dfrac{1}{\ln^2 n} = 0$ → $\ln n = 1$ → $n = e$ (ekrandan, 01:35:00). $e$ tam sayı olmadığı için en yakın tam sayı olan 3 en ekonomik ayrık tabandır. Sovyetler döneminde geliştirilen Setun bilgisayarı dengeli üçlük kullanıyordu. Dengeli üçlükte $(+\,-\,+\,0)_3 = 27 - 9 + 3 + 0 = 21$ (ekrandan, 01:35:00).

- **İşaretli sayılar.** İşaret-büyüklükte $A = (-1)^{a_{N-1}} \sum_{i=0}^{N-2} a_i 2^i$ (ekrandan, 01:55:00). 4 bitte $+6 = 0110$, $-6 = 1110$; toplandığında $10100$ çıkar, sıfır elde edilmez. 8 bitte aralık $\pm127$'dir; 256 gösterimden biri $-0$ olarak boşa gider. İkiye tümleyende aralık $-128..+127$'dir ve boşa giden gösterim yoktur. Örnek (ekrandan, 02:00:00): $10101100$ sayısının bitleri ters çevrilir ($01010011$), 1 eklenir: $01010100$ (yani $10101100 = -84$). Kısa yol: sağdan ilk 1'e kadar ($100$) aynen bırakılır, kalan bitler ters çevrilir. $0110 + 1010 = 1\,0000$ → 4 bitte $0$; $1110 + 0011 = 1\,0001$ → 4 bitte $0001 = 1$.

- **İşaret genişletme.** 4 bitte $-1 = 1111$, 8 bitte $-1 = 1111\,1111$; yani negatif sayı genişletilirken yeni bitler 1 ile doldurulur. Genel kural: işaret biti neyse yeni bitler o değerle doldurulur. İşaretsiz sayılarda sıfır genişletme yapılır.

- **CMOS kapılar.** CMOS kapıda girişler hem pMOS çekme-yukarı (pull-up) ağına hem nMOS çekme-aşağı (pull-down) ağına gider; kararlı durumda ikisinden yalnız biri iletimdedir (ekrandan, 02:40:00). CMOS NOT kapısında $A=0$ iken pMOS açık, nMOS kapalıdır ve $Y = V_{DD}$ (1) olur; $A=1$ iken tersi olur ve $Y = $ GND (0) olur. NAND'da paralel pMOS'lar girişlerden biri 0 olunca çıkışı 1'e çeker, seri nMOS'lar yalnız iki giriş de 1 iken çıkışı 0'a çeker. 3 girişli NOR'da paralel nMOS'lar girişlerden biri 1 olunca çıkışı 0'a çeker, seri pMOS'lar yalnız üç giriş de 0 iken çıkışı 1'e çeker.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
