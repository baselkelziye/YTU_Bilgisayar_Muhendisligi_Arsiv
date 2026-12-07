# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin yeri ve kapsamı
  - Bilgisayar organizasyonu, bilgisayar mühendisliğinin en temel derslerinden biridir; işletim sistemleri ve mikroişlemciler derslerini doğrudan besler (komutlar, yazmaçlar, sanal bellek gibi kavramlar ortaktır).
  - Ders kitabı: Harris & Harris, *Digital Design and Computer Architecture, RISC-V Edition* (2021) (ekrandan, 00:10:00). Kitap RISC-V mimarisi üzerinden ilerler; slaytlar bu kitaptan alınır.
  - Akış, kitabın bölümlerini izler: dijital soyutlama, kombinasyonel mantık tasarımı, ardışıl mantık tasarımı, donanım tanımlama dili, dijital yapı taşları, komut seti mimarisi, mikromimari (tek çevrimli, çok döngülü, boru hattı, gelişmiş), bellek sistemleri (önbellek, sanal bellek), G/Ç sistemleri (ekrandan, 00:05:00).
  - Temel fikir: kapılardan toplayıcı, çıkarıcı, kaydırıcı, sayıcı gibi inşa blokları kurulur; bu bloklar soyutlanarak "kutu" hâline getirilir ve bir yapboz gibi birleştirilerek işlemci elde edilir.
- Karmaşıklığı yönetme sanatı
  - Lüks bir otomobil örneği: mekanik, elektronik ve yazılım uzmanlarının birlikte ürettiği karmaşık bir sistemdir; içinde 100 civarında (çoğu zaman daha fazla) mikroişlemci bulunur, her biri ayrı bir işten (cam, far, klima, hava yastığı, motor kontrolü) sorumludur.
  - Akıllı saat, telefon gibi cihazlarla bir insanın hayatı boyunca kullandığı işlemci sayısı kolayca 20-30'u geçer; daha hızlı, daha az güç tüketen ve daha küçük tasarım baskısı sürekli vardır.
- Soyutlama (abstraction)
  - Tanım: önemli olmayan ayrıntıları gizleyerek yalnız ilgili seviyeye odaklanmak ("Hiding details when they aren't important") (ekrandan, 00:25:00).
  - Soyutlama katmanları (yukarıdan aşağıya): uygulama yazılımı (programlar), işletim sistemi (aygıt sürücüleri), mimari (komutlar, yazmaçlar), mikromimari (veri yolları, denetleyiciler), lojik (toplayıcılar, bellekler), dijital devreler (AND, NOT kapıları), analog devreler (yükselteçler, filtreler), aygıtlar (transistörler, diyotlar), fizik (elektronlar) (ekrandan, 00:25:00).
  - Dersin odağı mimari, mikromimari, lojik ve dijital devreler katmanlarıdır.
  - Örnek: C'de "Hello World" yazan programcı bellek miktarı, saat frekansı, kullanılan transistörler veya kodun assembly karşılığıyla ilgilenmez; işletim sistemi donanımı onun adına soyutlar.
- Disiplin
  - Daha verimli çalışmak için tasarım seçeneklerini bilerek kısıtlamak. Dijital disiplinde sürekli gerilim değerleri yerine yalnız lojik 0 ve lojik 1 kullanılır.
- Üç "-lik" (The Three -y's) (ekrandan, 00:30:00)
  - Hiyerarşi: sistemi daha küçük, yönetilebilir modüllere bölmek (devlet yönetimi, üniversite örgütlenmesi örnekleri).
  - Modülerlik: her modülün iyi tanımlanmış bir fonksiyonu ve arayüzü (giriş ve çıkışları) olması.
  - Düzenlilik (regularity): bir tasarımı başka yerlerde yeniden kullanabilmek. Örnek: 16 bitlik bir toplayıcı hem program sayacını artırmak hem de ALU içinde aritmetik için kullanılabilir.
  - Model T Ford (1908): değiştirilebilir parçaların (interchangeable parts) ünlü erken örneği; önceki otomobiller usta zanaatkârlarca elle yapılıyordu, hareketli montaj hattı maliyeti büyük ölçüde düşürdü (ekrandan, 00:35:00).
- Dijital soyutlama
  - Ayrık değerler kullanılır; ikilik sistemde 1 doğru / yüksek gerilim (besleme gerilimi), 0 yanlış / düşük gerilim (toprak, referans) anlamına gelir. 3,3 V da 5 V da lojik 1 olabilir; ders kapsamında gerilim seviyesinden soyutlanılır.
- Sayı sistemleri
  - Onluk: $5374_{10} = 5\times10^3 + 3\times10^2 + 7\times10^1 + 4\times10^0$ (ekrandan, 00:40:00).
  - İkilik: $1101_2 = 1\cdot8 + 1\cdot4 + 0\cdot2 + 1\cdot1 = 13_{10}$; gösterim olarak `0b1101` de kullanılır.
  - Onluktan ikiliğe iki yöntem: en büyük ikinin kuvvetini çıkararak ilerlemek ya da sürekli ikiye bölüp kalanları tersten yazmak. $53_{10} = 32+16+4+1 = 110101_2$.
  - $N$ basamaklı onluk sayı: $10^N$ değer, aralık $[0, 10^N-1]$. $N$ bitlik işaretsiz ikilik sayı: $2^N$ değer, aralık $[0, 2^N-1]$.
  - Onaltılık (hexadecimal): her basamak 4 bit (nibble); 10-15 için A-F harfleri kullanılır (ekrandan, 00:50:00). Gösterim `0x4AF` ya da $4AF_{16}$.
  - $4AF_{16} = 0100\,1010\,1111_2 = 4\cdot16^2 + 10\cdot16 + 15 = 1199_{10}$.
  - En düşük anlamlı bit (LSB) sağda, en yüksek anlamlı bit (MSB) solda; 8 bit = 1 bayt, aynı mantıkla en düşük ve en yüksek anlamlı bayt tanımlanır.
- İkinin büyük kuvvetleri (ekrandan, 00:45:00)
  - $2^{10}$ = 1 kilo ≈ $10^3$ (1024), $2^{20}$ = 1 mega ≈ $10^6$, $2^{30}$ = 1 giga ≈ $10^9$, $2^{40}$ = 1 tera, $2^{50}$ = 1 peta, $2^{60}$ = 1 eksa.
  - Tahmin: $2^{24} = 2^4 \cdot 2^{20} = 16$ mega; $2^{32} = 2^2\cdot 2^{30} = 4$ giga. 32 bitlik adreslemede bu yüzden en fazla 4 GB bellek adreslenebilir.
- İkilik toplama, elde ve taşma
  - $1001 + 0101 = 1110$ ($9+5=14$) (ekrandan, 01:15:00).
  - $1011 + 0110 = 1\,0001$: sonuç 4 bite sığmaz ($11+6=17 > 15$); beşinci bit taşmayı (overflow) gösterir.
- İşaretli sayılar
  - İşaret-büyüklük (sign/magnitude): MSB işaret biti (0 pozitif, 1 negatif), kalan $N-1$ bit büyüklük; $A = (-1)^{a_{N-1}} \sum_{i=0}^{N-2} a_i 2^i$ (ekrandan, 01:20:00). $+6 = 0110$, $-6 = 1110$. 4 bitte aralık $[-7, 7]$.
  - İşaret-büyüklüğün sorunları: sıfırın iki gösterimi ($+0 = 0000$, $-0 = 1000$) ve toplamanın çalışmaması ($-6 + 6$: $1110 + 0110 = 10100$, yanlış).
  - İkiye tümleyen: MSB'nin ağırlığı $-2^{N-1}$; $A = a_{N-1}(-2^{N-1}) + \sum_{i=0}^{N-2} a_i 2^i$ (ekrandan, 01:25:00). Toplama çalışır, sıfırın tek gösterimi vardır. 4 bitte aralık $[-8, 7]$.
  - İşaret değiştirme: bitleri ters çevir (bire tümleyen), sonra 1 ekle. $1111$ negatiftir; tersi $0000$, $+1$ ile $0001$, yani $1111 = -1$.
  - $6 + (-6)$: $0110 + 1010 = 1\,0000$; taşan bit atılınca $0000$ (ekrandan, 01:30:00).
- Genişletme (extension)
  - Sıfırla genişletme (zero extension, işaretsiz sayılar): sola 0 eklenir. $0011$ (3) → 6 bitte $000011$ (3).
  - İşaretle genişletme (sign extension, ikiye tümleyen): MSB sola kopyalanır. $1001$ → 5 bitte $11001$ (ikisi de $-7$).
- Lojik kapılar
  - Tek girişli: NOT ($Y=\bar A$), tampon (buffer, $Y=A$). İki girişli: AND, OR, XOR, NAND, NOR, XNOR. Çok girişli kapılar da vardır (ekrandan, 01:35:00).
  - Doğruluk tablosunun solunda girişlerin tüm kombinasyonları ikilik sırada, sağında çıkış yazılır.
  - XOR ($A \oplus B$): bitler farklıysa 1. NAND ($\overline{AB}$), NOR ($\overline{A+B}$), XNOR ($\overline{A \oplus B}$) (ekrandan, 01:40:00).
  - Her kapının bir yayılma gecikmesi (propagation delay) vardır; ardışık kapılardan geçen sinyalin gecikmesi kapı gecikmelerinin toplamıdır.
  - Çok girişli: NOR3 yalnız 000 girişinde 1; AND3 yalnız 111 girişinde 1; çok girişli XOR tek eşlik (odd parity) fonksiyonudur (girişlerdeki 1 sayısı tekse 1) (ekrandan, 01:45:00).
- NAND ve NOR'un tamlığı
  - {AND, NOT} ile OR, {OR, NOT} ile AND kurulabilir (De Morgan: $(X+Y)' = X'Y'$). Yalnız NAND (ya da yalnız NOR) tek başına tam küme (complete set) oluşturur (ekrandan, 01:50:00).
  - NAND ile NOT: iki girişi birleştirilmiş NAND, $\overline{XX} = \bar X$. AND: NAND'in arkasına NAND ile yapılmış NOT. OR: $A + B = \overline{\bar A \cdot \bar B}$, yani girişleri NAND ile terslenip bir NAND'e verilir.
- Gerçekleme: FPGA ve HDL
  - Doğruluk tablosu → minterm/maxterm ile lojik ifade → Karnaugh haritası ile sadeleştirme → HDL (Verilog/SystemVerilog) ile kodlama → FPGA üzerinde gerçekleme.
  - FPGA, içinde genel amaçlı kapı dizileri bulunan büyük bir yongadır; yazılan kod bu kapıları uygun şekilde bağlar. Komutları sırayla getirip çözen mikroişlemcinin aksine sonuç devre gecikmesi kadar sürede elde edilir; çok hızlı uygulamalarda (ör. savunma sanayii) kullanılır.
  - SystemVerilog'da hazır kapılar isim verilerek örneklenir, önce çıkış sonra girişler yazılır (ör. `not g1(y1, a);`). Modüller hiyerarşik olarak birleştirilir: iki 2 bitlik toplayıcıdan 4 bitlik, ikisinden 8 bitlik toplayıcı.
- Moore yasası (ekrandan, 02:00:00)
  - Gordon Moore (Intel'in kurucu ortağı): yonga başına transistör sayısı her yıl iki katına çıkar (1965 gözlemi); 1975'ten beri her iki yılda bir iki katına çıkmıştır. Sonuç: transistörler hızlanır ve daha az güç tüketir.
  - İşlemcilerdeki bu artışa karşın bellek ve depolama birimlerinin hızlanması çok daha sınırlı kalmıştır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bilgisayar organizasyonu, mülakatlarda ve savunmalarda bile soru gelebilecek temel bir konudur; işletim sistemleriyle iç içedir.
- `0b` öneki ikilik, `0x` öneki onaltılık sayıyı gösterir; sınavda bu gösterimle soru gelebilir.
- Bu derste 1 kilobayt $2^{10}$ bayt, 1 megabayt $2^{20}$ bayt demektir ($10^3$, $10^6$ değil). Küçük ama puan kaybettirebilecek bir bilgidir.
- İkinin büyük kuvvetleri tek tek çarpılmaz, $2^{10}$'luk gruplara bölünerek tahmin edilir.
- İşaret-büyüklük gösterimi sıfırı iki kez gösterir ve toplamada yanlış sonuç verir; bu yüzden derste her zaman ikiye tümleyen kullanılacaktır.
- NAND ve NOR tek başlarına tam küme oluşturur; dijital tasarımda bu yüzden çok önemlidir.
- Kitaptaki bölümlerin hepsi derste anlatılamayabilir; ileride bu alanda çalışmak isteyenler bölümleri baştan sona okumalıdır. Bir sonraki ders için Karnaugh haritaları gözden geçirilmelidir.

## Kısa Tekrar Notları

- Soyutlama: gereksiz ayrıntıyı gizle; dersin odağı mimari, mikromimari, lojik, dijital devreler.
- Disiplin: seçenekleri kısıtla (yalnız 0 ve 1). Hiyerarşi, modülerlik, düzenlilik.
- $N$ bit işaretsiz: $[0, 2^N-1]$; işaret-büyüklük: $[-(2^{N-1}-1), 2^{N-1}-1]$; ikiye tümleyen: $[-2^{N-1}, 2^{N-1}-1]$.
- Hex basamağı = 4 bit. $4AF_{16} = 1199_{10}$.
- $2^{10}$ kilo, $2^{20}$ mega, $2^{30}$ giga; $2^{24} = 16$M, $2^{32} = 4$G.
- Sonuç bit sayısına sığmazsa taşma (overflow).
- İkiye tümleyende işaret değiştir: ters çevir, 1 ekle.
- Sıfırla genişletme işaretsiz, işaretle genişletme ikiye tümleyen sayılar için.
- Çok girişli XOR = tek eşlik. NAND ve NOR evrenseldir (tam küme).
- Moore: transistör sayısı yaklaşık iki yılda bir iki katı.

## Detaylı Açıklamalar

- **Soyutlama ve inşa blokları.** Dersin anlatım mantığı, alt katmandaki ayrıntıyı bir kez anlayıp sonra bir kutunun içine kapatmaktır. Bir toplayıcı kapılarla kurulduktan sonra artık içinde "+" yazan bir kare olarak çizilir; çıkarıcı, çarpıcı gibi bloklar da yan yana konur. Gelen komutun koduna göre hangi bloğun çalışacağına karar veren yapı mikromimaridir ve bunun için denetim sinyalleri üretilir. Komutların ve yazmaçların tanımlandığı katman mimaridir; dersin bittiği yer burasıdır ve işletim sistemleri dersi buradan devam eder.
- **Modülerlik örneği.** Hoca bir projeyi iş paketlerine ve alt görevlere bölme örneği verdi: bir modül gelen sesin erkek ya da kadın sesi olduğunu belirler, çıkışı bir sonraki modüle (duygu durumu analizi) beslenir. Her modülün girişi, çıkışı ve fonksiyonu önceden belirlidir; arayüz (interface) budur. Otomobildeki 100 mikroişlemcinin her birinin de iyi tanımlanmış fonksiyonu ve çıkış aralıkları vardır.
- **Model T'de üç ilke.** Hiyerarşi: otomobil şasi, tekerlek, koltuk, motor gibi ana parçalara; motor silindir, egzoz, karbüratör gibi alt parçalara ayrılır. Modülerlik: her parçanın ne yapacağı bellidir; örneğin yakıtı tutan bağlantı somunu (coupling nut) standart çapta üretilir ve kolayca değiştirilebilir. Düzenlilik: değiştirilebilir parçalar aynı tasarımın birden fazla yerde kullanılmasını sağlar.
- **İkiye tümleyende toplama.** $6 + (-6)$ örneğinde $-6$'nın gösterimi $1010$'dur: MSB 1 olduğu için sayı negatiftir; ters çevrilince $0101$, 1 eklenince $0110 = 6$, demek ki $1010 = -6$. $0110 + 1010$ toplanınca en sağdan $0+0=0$, sonra üç kez $1+1=0$ elde 1 oluşur ve sonuç $1\,0000$ çıkar. 4 bitlik sonuç $0000$'dır; dışarı taşan bit dikkate alınmaz. Aynı işlem işaret-büyüklükte $1110 + 0110 = 10100$ gibi anlamsız bir sonuç verir.
- **Üç girişli kapıların doğruluk tablosu.** NOR3 için $Y = \overline{A+B+C}$: girişlerden biri bile 1 ise OR 1, NOR 0 olur; yalnız 000 satırında çıkış 1'dir. Üç girişli bir kapı iki girişli kapılarla kademeli düşünülebilir: önce $A$ ile $B$ OR'lanır, sonuç $C$ ile OR'lanır, en sonda terslenir. AND3 yalnız 111 satırında 1 verir. Üç girişli XOR için çıkış sütunu 0, 1, 1, 0, 1, 0, 0, 1'dir: önce iki giriş XOR'lanır, sonuç üçüncü girişle XOR'lanır. Çıkış, girişlerdeki 1'lerin sayısı tekse 1 olduğundan bu kapı eşlik (parity) denetiminde kullanılır.

| A | B | C | NOR3 | AND3 | XOR3 |
|---|---|---|------|------|------|
| 0 | 0 | 0 | 1 | 0 | 0 |
| 0 | 0 | 1 | 0 | 0 | 1 |
| 0 | 1 | 0 | 0 | 0 | 1 |
| 0 | 1 | 1 | 0 | 0 | 0 |
| 1 | 0 | 0 | 0 | 0 | 1 |
| 1 | 0 | 1 | 0 | 0 | 0 |
| 1 | 1 | 0 | 0 | 0 | 0 |
| 1 | 1 | 1 | 0 | 1 | 1 |

- **FPGA ve mikroişlemci farkı.** Mikroişlemci her komut için komutu okuma, çözme, işleme ve sonucu yazma adımlarını tekrarlar. FPGA'da tasarım doğrudan kapı dizileriyle kurulduğu için girişe verilen değer yalnız devrenin yayılma gecikmesi kadar sonra çıkışta görünür. Hoca bu yüzden FPGA'nın mikroişlemcinin, hatta kendi içinde belirli bir çevrimi olan GPU'nun bile çıkamadığı hızlara çıkabildiğini söyledi. Dönem boyunca tasarımlar Verilog/SystemVerilog ile kodlanıp FPGA üzerinde çalıştırılacaktır.
- **Ders sonrası not.** Altyazıda $4_{16}$'nın ikilik karşılığı "0, 0, 1, 0" diye geçiyor; doğrusu $0100$'dır. Hoca işaretsiz aralığı anlatırken "$n$'in 1 olduğunu düşünün, aralık 0'dan 3'e" dedi; 0-3 aralığı (4 seviye) $n=2$ için geçerlidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
