# Ders 1 Çalışma Özeti: Assembly Diline Giriş, Sayı Sistemleri ve 8086 Mimarisi

## Genel Konular

- Assembly dilinin programlama dilleri arasındaki yeri
  - Donanıma (işlemci, bellek, giriş/çıkış birimleri) en yakın dil Assembly dilidir.
  - En altta 1 ve 0'lardan oluşan makine kodu (object kod) vardır. Assembly, makine kodunun sembolikleştirilmiş hâlidir: her komut bir makine kodu karşılığına sahiptir.
    - Benzetme: bir web sitesine IP adresi yerine alan adı yazarak girmek. Alan adı, akılda tutulması zor sayıların sembolik adıdır.
  - Assembly'nin üstünde C, onun üstünde Python, Java, Pascal gibi uygulama yazılımına yönelik diller, en üstte grafik/oyun dilleri yer alır.
  - Aşağı indikçe dil makineye yaklaşır, insan için anlaşılması zorlaşır; yukarı çıktıkça insana yakın ve kolay hissettirir.
  - Sistem yazılımı donanım üzerinde doğrudan iş yapar (LED yakıp söndürmek, bir porttan veri okuyup yazmak). C hem uygulama hem sistem yazılımı yazabilir; Assembly tamamen sistem yazılımına yöneliktir.
- Assembly dili hakkında yanlışlar (kaynak: Randall Hyde, 1996, "The Art of Assembly Language") (ekrandan, 00:45:00)
  - "Öğrenmek zordur": Komut sayısı fazladır (200-300 komut), ama bir komut kümesi (instruction set) yani kullanma kılavuzu vardır. Asıl beklenen, bu kılavuzu okuyup kullanmayı öğrenmektir.
  - "Okumak ve anlamak güçtür": Göreceli bir yargıdır; dili bilen için zor değildir (Lisp'te `if` ve `for` yalnız parantez düzeniyle ifade edilir; SQL İngilizceye yakındır).
  - "Hatayı bulmak zordur": Debug noktası doğru yere konup kod adım adım çalıştırılır ve yazmaçlardaki değerler izlenirse hata bulmak zor değildir.
  - "Yazılmış programların bakımı zordur": Dili bilmeyen için zordur; dersin amacı bunu aşmaktır.
  - "Program yazmak zordur" ve "Programlama uzun zaman alır": Geliştirme süresi uzayabilir, ama çalışma süresi ciddi kısalabilir (5 günde yazılıp 5 saatte çalışan kod ile 10 günde yazılıp 3 dakikada çalışan kod örneği).
  - "Gelişen derleyici teknolojileri bu dile ihtiyacı kaldırmıştır": Derin öğrenmede eğitim günler sürer; kritik fonksiyonları Assembly ile yazmak bu süreyi düşürebilir. İşlemci hızları uzun süredir pek artmadığı için programcının yetkinliği daha önemli hâle gelmiştir.
  - Algoritma optimizasyonu ile Assembly'de yazmak ayrı şeylerdir: kötü algoritma Assembly'de de kötü çalışır.
  - Her yeni işlemcinin komut kümesinde o işlemciye özel komutlar vardır ve bunlar Assembly ile kullanılabilir.
  - Taşınabilirlik konusu derste Linux, Windows ve Mac ortamlarında kod yazılarak görülecektir.
- Assembly dili hakkında doğrular (ekrandan, 00:50:00)
  - Hızlıdır: İşlemciyle doğrudan konuşulur. Derleyici üst seviye kodu genel (jenerik) bir Assembly koduna çevirir; programcı ne istediğini tam bildiği için daha verimli kod yazar.
  - Bellekte az yer kaplar: Gömülü sistemler, IoT cihazları, sahaya atılan küçük sensörler, kalp pili ve damar içi sensörler gibi belleği çok kısıtlı cihazlarda önemlidir.
  - İşlemciye ve belleğe daha fazla hâkimiyet sağlar (C'de `int a` tanımlanınca değişkenin RAM'in neresinde olduğunu bilmeyiz; Assembly'de bunu görürüz).
  - Assembly bilgisi üst seviye dillerde de daha bilinçli program yazmayı sağlar.
- Sayı sistemleri
  - Transistörlerin açık (akım geçer, 1) ve kapalı (akım geçmez, 0) durumları ikilik (binary) sistemin temelidir; lamba anahtarı benzetmesi.
  - Bilgisayarda ikilik, sekizlik (octal) ve on altılık (hexadecimal) tabanlar kullanılır; derste en çok ikilik ve on altılık kullanılacaktır.
  - Her basamak (digit) ikilik tabanda bir biti temsil eder. 8 bit = 1 byte.
  - MSB (Most Significant Bit, en anlamlı bit) en soldaki bit; LSB (Least Significant Bit, en az anlamlı bit) en sağdaki bittir (ekrandan, 01:20:00).
  - Programda ikilik sayılar sonuna `B`, on altılık sayılar `H`, sekizlik sayılar `O` harfi eklenerek yazılır. Sıfır ile O harfi karışmasın diye derste sıfırın içi çizilir.
  - 4 bit tek bir hex basamağa karşılık gelir; bu yüzden 1 byte iki hex basamakla yazılır: `0110 1011B = 6BH` (ekrandan, 01:15:00).
- İkilikten onluğa ve onluktan ikiliğe dönüşüm
  - Basamaklar sağdan sola $2^0, 2^1, \dots, 2^7$ (1, 2, 4, ..., 128) ile çarpılıp toplanır: `10110101B` $= 128+32+16+4+1 = 181$ (ekrandan, 01:20:00).
  - Onluktan ikiliğe: 128'den başlayarak "bu sayının içinde 128 var mı, 64 var mı, ..." diye bakılır, varsa 1 yazılıp çıkarılır.
- İkilik toplama ve çıkarma
  - Toplama: $1+1=2$ ikilikte "0 yaz, 1 elde" demektir. Örnek: $73 + 62 = 135$ (ekrandan, 01:25:00).
  - Çıkarma, sürüm 1: onluktaki gibi ödünç alarak (ekrandan, 01:30:00).
  - Çıkarma, sürüm 2: çıkanın ikiye tümleyeni alınıp toplanır. Bilgisayar bu yöntemi kullanır (ekrandan, 01:35:00).
    - Bire tümleyen: 0'lar 1, 1'ler 0 yapılır. İkiye tümleyen: bire tümleyene 1 eklenir ve sayının negatifini verir.
    - 8 bit dışına çıkan elde taşmadır (overflow); büyükten küçük çıkarılırken bu elde atılır ama taştığı bilinmelidir.
  - İşaretli sayı sisteminde MSB işaret bitidir: 0 pozitif, 1 negatif. Negatif bir sayının değerini bulmak için tekrar ikiye tümleyeni alınır.
  - Aynı bit dizisi işaretli ve işaretsiz sistemde farklı değerdir: `11010010B` işaretli $-46$, işaretsiz $210$ (ekrandan, 01:40:00).
- Sekizlik ve on altılık sayı düzeni (ekrandan, 01:45:00)
  - Sekizlikte 0-7 rakamları vardır; 7'den sonra 10 gelir.
  - On altılıkta 0-9'dan sonra A(10), B(11), C(12), D(13), E(14), F(15) rakamları kullanılır.
  - İkilik sayarken 1. basamak her sayıda, 2. basamak iki sayıda bir, 3. basamak dört sayıda bir, 4. basamak sekiz sayıda bir değişir.
  - MAC adresleri iki noktayla ayrılmış altı hex çiftinden oluşur (örnek: `12:FE:1C:0A:42:17`). Her çift 1 byte'tır; $256^6$ farklı adres yazılabilir.
- Sistem organizasyonu (Von Neumann, 80x86) (ekrandan, 01:50:00)
  - CPU (merkezî işlem birimi = işlemci) içinde kontrol birimi ve aritmetik/mantık birimi (ALU) vardır; bellek birimi (RAM, Random Access Memory) ayrı bir birimdir.
  - Bilgisayar sabit disk ya da ekran kartı olmadan çalışabilir, işlemci ve RAM olmadan çalışamaz.
  - Giriş (kamera, fare, klavye) ve çıkış (monitör, yazıcı) birimleri sisteme bağlanır.
  - Birimler yollarla (bus) bağlanır: adres yolu, veri yolu, kontrol yolu (ekrandan, 01:55:00).
  - Yol tipleri: paralel (çok kablo, bir anda çok bit, hızlı ama kalın) ve seri (tek kablo, bitler art arda, daha yavaş ama ince).
- Yol (bus) çeşitleri (ekrandan, 02:10:00)
  - FSB (Front Side Bus): işlemci ile anakart arasındaki bağlantı.
  - Bellek bağlantı yolları: SDRAM, DDR-SDRAM, DDR2, DDR3, DDR4, RDRAM. Anakart hangi bellek türünü destekliyorsa o takılabilir (bellek modülündeki çentik konumu farklıdır).
  - Grafik birim bağlantı yolları (örnek: PCI Express), ikincil bellek bağlantı yolları (ATA, SATA), çevre birimi bağlantı yolları (örnek: USB, Universal Serial Bus).
- 80x86 ailesi işlemciler (ekrandan, 02:15:00)
  - CISC (Complex Instruction Set Computer) mimarisindedir: komut uzunlukları farklı olabilir (örnek: bir MOV 5 byte, bir INC 1 byte). RISC'te (Reduced Instruction Set Computer) bütün komutlar aynı uzunluktadır.
  - 8, 16, 32 ve 64 bitlik sürümleri vardır; derste 16 bitlik 8086 görülecektir.
  - Geriye yönelik uyumluluk (backward compatibility): 8086 için yazılmış kod yeni nesil işlemcilerde çalışır; ileriye yönelik uyumluluk yoktur.
  - 8086 yalnız tam sayı işlemi yapar; kayan noktalı işlemler için ayrı 8087 matematik işlemcisi gerekirdi. Modern işlemcilerde bu birim içeridedir.
  - 8086 entegresinin 40 bacağı vardır.
- 8086 işlemcinin iç yapısı (ekrandan, 02:20:00 ve 02:30:00)
  - Veri yazmaçları: AX (akümülatör), BX (base), CX (count), DX (data). Her biri 16 bittir ve 8 bitlik yüksek (AH, BH, CH, DH) ve düşük (AL, BL, CL, DL) parçalar olarak da kullanılabilir.
  - İşaretçi ve indeks yazmaçları: SP (stack pointer), BP (base pointer), SI (source index), DI (destination index), IP (instruction pointer).
  - Kesim (segment) yazmaçları: CS (code), SS (stack), DS (data), ES (extra).
  - Diğer birimler: ALU, PSW (Program Status Word, bayraklar), kontrol birimi, komut kuyruğu, adres/veri yolu (20 bacak), kontrol yolu (20 bacak).
  - Bütün yazmaçlar 16 bittir.
  - Boyut terimleri: 4 bit = 1 nibble, 8 bit = 1 byte, 16 bit = 2 byte = 4 nibble = 1 word.
- Bellek ve fiziksel adres hesabı
  - 16 bitlik yazmaçla $2^{16} = 65536$ adres, yani 64k adreslenir; 64k'lık her alana segment (kesim) denir.
  - $k = 2^{10} = 1024$, $M = 2^{20}$, $G = 2^{30}$. 64k, $2^6 \times 2^{10}$ demektir; 64000 değildir.
  - 20 bitlik adres yolu ile $2^{20}$ = 1 MB bellek adreslenir; 8086'da en fazla 1 MB RAM vardır.
  - Gerçek kipte fiziksel adres: $\text{CS} \times 16 + \text{IP}$. Hex sayıyı 16 ile çarpmak sonuna bir 0 eklemektir.
  - Farklı CS:IP çiftleri aynı fiziksel adresi gösterebilir: `2C58H:0013H` ve `2C50H:0093H` ikisi de `2C593H` adresine gider (ekrandan, 02:45:00).
  - Yeni işlemciler korumalı kipte (protected mode) çalışarak bu çakışmaları engeller.
- Bellek hiyerarşisi piramidi (ekrandan, 02:55:00)
  - Alttan üste: manyetik teyp, HDD/CD, SSD, RAM, önbellek (cache), yazmaçlar.
  - Yukarı çıktıkça hız artar, kapasite ve birim kapasite başına ucuzluk azalır; aşağı indikçe erişim süresi uzar.
  - Manyetik teyp sıralı erişimli (sequential access), RAM rastgele erişimlidir (kaset çalar ve mp3 çalar benzetmesi).

## Hocanın Özellikle Vurguladığı Kısımlar

- Komut kümesi (instruction set) bir kullanma kılavuzudur
  - Komutlar ezberlenmez; kılavuz açılıp komutun nasıl kullanıldığına bakılır. Dersten temel beklenti, bu kılavuzu kullanabilmektir.
- LSB "en az anlamlı bit"tir, "en anlamsız bit" değildir
  - Hoca, sınavlarda "en anlamsız bit" yazıldığını ve anlamsız bit diye bir şey olmadığını özellikle söyledi.
- İkilik sayı "yüz bir" diye değil, "bir sıfır bir" diye okunur; sonuna `B` yazılmazsa onluk sayı sayılır
  - Sıfırın içi çizilerek O harfiyle karışması önlenir.
- 64k, 64000 değildir
  - Kilo burada $2^{10} = 1024$'tür. Sınavda 64k'yı 1000 ile çarpan öğrenciler olduğu vurgulandı.
- 8086'da bellek en fazla 1 MB'tır, kaynak israf edilmemelidir
  - 1 MB bellekle uzaya roket gönderilip Aya inildiği hatırlatıldı. Dizi tanımlarken ihtiyaç ne kadarsa o kadar yer ayrılmalıdır (92 eleman gerekiyorsa 92).
- Fiziksel adres hesabı ($\text{CS} \times 16 + \text{IP}$) önemlidir
  - Programcı farklı kesimlerin aynı fiziksel adrese düşmemesine dikkat etmelidir.
- Yazmaç yapısı bundan sonraki her şeyin temelidir
  - Hoca, bu kısmın çok önemli olduğunu ve her şeyin bunun üzerine kurulacağını söyledi.
- Üçten fazla iç içe döngü kullanmamak
  - Hocaya göre indeks olarak kullanılabilen üç yazmaç (BX, SI, DI) olduğu için üçten fazla iç içe döngü performansı düşürür; algoritma tasarlanırken alt seviye karşılık düşünülmelidir.
- Bilgisayar mühendisi donanımı tanımalıdır
  - Bir kasanın içindeki RAM, işlemci gibi birimleri gösterebilmek beklenir.
- Bellek piramidi
  - Hangi katmanda ne olduğu, yukarı çıkınca ve aşağı inince ne değiştiği unutulmamalıdır.

## Kısa Tekrar Notları

- Assembly, makine kodunun sembolik hâlidir; donanıma en yakın dildir.
- Assembly hızlıdır, az yer kaplar, işlemci ve bellek üzerinde tam denetim sağlar.
- 8 bit = 1 byte, 4 bit = 1 nibble, 16 bit = 1 word.
- 1 byte ile 0-255 arası 256 farklı değer yazılır.
- Sonekler: `B` ikilik, `H` on altılık, `O` sekizlik.
- MSB en soldaki, LSB en sağdaki bittir.
- İkiye tümleyen = bire tümleyen + 1 = sayının negatifi.
- Çıkarma, ikiye tümleyenle toplama olarak yapılır; 8 bit dışına çıkan elde taşmadır.
- İşaretli sistemde MSB = 1 ise sayı negatiftir.
- Hex rakamlar: A=10, B=11, C=12, D=13, E=14, F=15.
- Von Neumann: CPU (kontrol birimi + ALU), bellek, giriş/çıkış birimleri, adres/veri/kontrol yolları.
- 80x86: CISC, geriye yönelik uyumlu; 8086 16 bit, 40 bacak, 1 MB bellek.
- Yazmaçlar: AX, BX, CX, DX; SP, BP, SI, DI, IP; CS, SS, DS, ES; PSW (bayraklar). Hepsi 16 bit.
- Fiziksel adres = CS × 16 + IP; farklı CS:IP çiftleri aynı adresi verebilir.
- Bellek piramidi: yazmaç > önbellek > RAM > SSD > HDD/CD > manyetik teyp (hız yukarı doğru artar).

## Detaylı Açıklamalar

- Assembly ile makine kodu arasındaki ilişki
  - İşlemci, 1 ve 0'lardan oluşan makine kodunu çalıştırır. Assembly komutları bu kodların okunabilir adlarıdır; Assembly yazmak aslında 1 ve 0 yazmaktır. C kodu derlendiğinde önce Assembly'ye, sonra makine koduna dönüşür. Komut kümesi incelendiğinde hangi komutun hangi makine koduna karşılık geldiği görülür.
  - Hız gereken durumlarda bütün programı değil, yalnız zaman alan fonksiyonu Assembly'de yazmak yeterli olabilir. Hocanın örneği: bir oyunda ateş edilen kişinin vurulup vurulmadığının gerçek zamanlı hesaplanması; programın geri kalanı C++/OpenGL ile yazılabilir.

- İkilik toplama örneği: $73 + 62 = 135$ (ekrandan, 01:25:00)
  - $73 = 64 + 8 + 1$ → `01001001B`; $62 = 32+16+8+4+2$ → `00111110B`.

    ```text
        01001001B   (73)
      + 00111110B   (62)
      -----------
        10000111B   (128 + 4 + 2 + 1 = 135)
    ```

  - Sağdan: $1+0=1$, $0+1=1$, $0+1=1$, $1+1=0$ (elde 1), sonra elde ile her basamak 0 olur ve elde ilerler; en solda $0+0+1=1$.

- İkilik çıkarma, iki yöntem: $67 - 21 = 46$ (ekrandan, 01:30:00 ve 01:35:00)
  - $67$ → `01000011B`, $21$ → `00010101B`.
  - Sürüm 1 (ödünç alma): 0'dan 1 çıkmadığında soldaki ilk 1'den ödünç alınır; aradaki 0'lar 1 olur, ödünç alınan basamak $1+1 = 2$ olur. Onluktaki karşılığı: 2000'den ödünç alınca aradaki 0'ların 9 olması. Sonuç `00101110B` $= 32+8+4+2 = 46$.
  - Sürüm 2 (ikiye tümleyen):

    ```text
      21          = 00010101B
      bire tümleyen  = 11101010B
      + 1         = 11101011B   (-21)

        01000011B   (67)
      + 11101011B   (-21)
      -----------
      1 00101110B   -> taşan 1 atılır, sonuç 00101110B = 46
    ```

- Negatif sonuç: $21 - 67 = -46$ (ekrandan, 01:40:00)
  - $67$ = `01000011B`, bire tümleyen `10111100B`, ikiye tümleyen `10111101B` ($-67$).
  - `00010101B + 10111101B = 11010010B`.
  - İşaretli sistemde MSB 1 olduğu için sayı negatiftir. İkiye tümleyeni alınır: `00101101B + 1 = 00101110B` = 46, yani sonuç $-46$.
  - İşaretsiz sistemde aynı bit dizisi $128 + 64 + 16 + 2 = 210$'dur.
  - > **Ders sonrası not:** Hoca derste işaretsiz toplamı tamamlamadı ve öğrencilere bıraktı; doğrusu $128+64+16+2 = 210$'dur (python ile doğrulandı).

- Fiziksel adres hesabı (ekrandan, 02:45:00)
  - CS = `2C58H`, IP = `0013H`: `2C580H + 0013H = 2C593H`.
  - CS = `2C50H`, IP = `0093H`: `2C500H + 0093H = 2C593H`.
  - İki farklı CS:IP çifti aynı fiziksel adresi gösterir. Gerçek kipte bu durum programcının sorumluluğundadır; aynı anda çalışan programların kodları birbirine karışabilir.

- Ders sonrası notlar
  - > **Ders sonrası not:** Sekizlik/on altılık tablo slaytında sekizlik sütunun ilk yarısı bir kaymıştı (0 için `01O`, 5 ve 6 için ikisinde de `06O` yazıyordu). Bir öğrenci fark etti, hoca hatayı kabul etti. Doğrusu: 0-7 için `00O`-`07O`, 8-15 için `10O`-`17O`.
  - > **Ders sonrası not:** Hoca "bilgisayar yalnız Assembly dilinden anlar" dedi; işlemcinin doğrudan çalıştırdığı aslında makine kodudur, Assembly onun sembolik karşılığıdır (hoca da ilerleyen dakikalarda bunu böyle anlattı).
  - > **Ders sonrası not:** CISC açıklanırken altyazıda "RISC'te böyle" geçiyor; değişken uzunluklu komutlar CISC'in özelliğidir, RISC'te komut uzunlukları sabittir.
  - > **Ders sonrası not:** Slayttaki "DDR-SDRAM (Dual Data Rate SDRAM)" ifadesinde kısaltmanın açılımı büyük olasılıkla "Double Data Rate" olmalıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
