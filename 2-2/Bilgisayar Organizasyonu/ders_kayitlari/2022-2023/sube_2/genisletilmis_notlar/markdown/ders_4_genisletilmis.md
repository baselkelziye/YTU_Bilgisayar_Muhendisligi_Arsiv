# Ders 4 Genişletilmiş Notu: Programlanabilir Lojik Aygıtlar (PROM, PLA, PAL), Statik RAM ve Bellek Genişletme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Programlanabilir lojik aygıtlara giriş
- 2. ROM çeşitleri ve sigortalı programlama
- 3. Programlanabilir ROM (PROM)
- 4. PLA (Programmable Logic Array)
- 5. PAL (Programmable Array Logic) ve FPGA
- 6. Bellek hiyerarşisi, kelime ve RAM'in blok yapısı
- 7. Statik RAM ve dinamik RAM
- 8. SRAM hücresi, bit dilimi ve hücre dizisi
- 9. Kapasite ve veri yolu genişletme örnekleri
- Örnek Sorular

## 1. Programlanabilir lojik aygıtlara giriş

Dersin ilk yarısının konusu programlanabilir lojik aygıtlardır. Bu aygıtların ortak fikri, bir lojik tasarımın bir kodla cihazın içine gömülebilmesidir. Derste üç aile ele alındı: programlanabilir ROM (PROM), PLA ve PAL. Hoca bunların hepsinin gerçekten üretilip satılan cihazlar olduğunu, bir kısmının eskide kaldığını ve bugün sistemlerin çoğunlukla FPGA'e geçtiğini, ama anlatılan mantığın gerçekte karşılığı olduğunu belirtti.

Çıkış noktası lojik devreler dersinden bilinen akıştır: bir problemin doğruluk tablosu kurulur, çıkışlar girişler cinsinden mintermlerle (AND-OR biçiminde) yazılır. Bu bölümün sorusu, elde edilen bu ifadenin hazır kapı dizileriyle nasıl gerçekleneceğidir. Üç aygıtın farkı hangi katmanın programlanabildiğidir (ekrandan, 00:20:00):

| Aygıt | AND katmanı | OR katmanı |
|---|---|---|
| PROM | sabit (dekoder, bütün mintermler) | programlanabilir |
| PAL | programlanabilir | sabit |
| PLA | programlanabilir | programlanabilir |

## 2. ROM çeşitleri ve sigortalı programlama

Hoca önce ROM'u hatırlattı. Düz ROM, üretim sırasında içine değerler yerleştirilmiş, değerleri değişmeyen ve yalnız okunabilen bir aygıttır; yazma gerekiyorsa RAM kullanılır. Slaytta ROM'lar programlama teknolojisine göre şöyle sıralandı (ekrandan, 00:15:00):

- ROM: maskeyle programlanır (mask programmed).
- PROM: sigorta ya da antifuse ile programlanır (fuse or antifuse programmed).
- EPROM: silinebilir yüzen kapılı (erasable floating gate) yapı.
- EEPROM ya da E$^2$PROM: elektrikle silinebilir yüzen kapılı yapı.
- Flash bellek: elektrikle silinebilen, çok sayıda silme ve programlama kipi olan yüzen kapılı yapı.

PROM'un programlanma mantığı şöyle anlatıldı: içeride bütün kapılar her noktaya bağlıdır ve her bağlantı noktasında bir transistörle birlikte nano boyutta bir sigorta vardır. Tasarımcı kalmasını istediği bağlantıya dokunmaz; diğer bağlantılardan çok yüksek akım geçirerek sigortayı attırır ve o hattı açık devreye çevirir. Böylece içeride çok sayıda bağlantı bulunsa da yalnız istenenler aktif kalır. Sigorta bir kez atınca yenilenemez.

EPROM'da ise silme mümkündür. Entegrenin üstünde iç yapının gözle görülebildiği bir pencere bulunur; buradan belirli bir süre ultraviyole ışık verildiğinde içerik sıfırlanır. En gelişmiş hâli EEPROM ve flash bellektir; bunlar elektrik sinyaliyle rahatça programlanabilen aygıtlardır. Hoca bu sıralamayı kronolojik bir gelişim gibi düşünmeyi önerdi.

**Soru:** PROM'u fiziksel programlama dışında yazılımla programlamak mümkün mü? **Cevap:** Anlatılan sigortalı PROM'da mümkün değil; ama onun gelişmiş versiyonlarında (silinebilir ve elektrikle programlanabilir türlerde) yapılabiliyor.

## 3. Programlanabilir ROM (PROM)

### 3.1 ROM'un içindeki dekoder

ROM kapalı bir kutu gibi düşünülürse, ona $m$ bitlik adres ve okuma sinyali verildiğinde $n$ bitlik veri çıkar. Bunu yapabilmek için içeride bir dekoder olmalıdır. Hoca beyaz tahtada bunu çizdi: adres 00000 verildiğinde bunun ondalık karşılığı 0 olduğundan dekoderin 0 numaralı çıkışı 1, diğerleri 0 olur; böylece ilgili adres seçilmiş olur. $m$ bitlik adresle $2^m$ çıkış elde edilir (ekrandan, 00:25:00). Örneğin 4 bitlik adres girişi 16 adres gözü demektir ve her gözde $n$ bitlik bilgi bulunabilir.

Slayttaki genel tanım (ekrandan, 00:20:00): ROM ya da PROM'un $N$ giriş hattı, $M$ çıkış hattı ve $2^N$ çözülmüş mintermi vardır. Sabit AND dizisi $2^N$ çıkışla bütün $N$ değişkenli mintermleri üretir; programlanabilir OR dizisi $M$ çıkış hattıyla en fazla $M$ tane minterm toplamı oluşturur. ROM programı çok çıkışlı bir doğruluk tablosudur: tabloda 1 varsa ilgili mintermle ilgili çıkış arasında bağlantı yapılır, 0 varsa bağlantı yapılmaz. Girişler verinin adresi gibi görüldüğü için bu yapıya bellek (ROM) denir.

Boyut gösterimi için hoca şu örneği verdi: $n = 4$ adres biti ve $m = 8$ veri biti olan bir ROM $2^4 \times 8$'lik ROM diye anılır. Buradaki $2^4$ hafıza gözü sayısını, 8 her gözdeki bit sayısını gösterir; toplam $2^4 \cdot 8 = 128$ bittir (ara adım eklendi). Slayttaki blok diyagramda aynı şey $k$ giriş ve $n$ çıkışla "$2^k \times n$ ROM" diye yazılıdır (ekrandan, 00:30:00).

### 3.2 Dekoder çıkışları mintermdir

Hoca 3 girişli ($C$, $B$, $A$) bir dekoder çizip öğrencilere çıkışları girişler cinsinden sordu. Öğrencilerin cevabıyla şunlar yazıldı (ekrandan, 00:35:00):

$$y_0 = \bar A \bar B \bar C, \qquad y_1 = \bar A \bar B C, \qquad \dots$$

Yani dekoderin her çıkışı bir minterm üretir. PROM'daki "sabit AND dizisi"ni sağlayan şey dekoderin kendisidir; tasarımcının yapması gereken yalnız istenen çıkışları OR kapısına sokmaktır. Hoca bu yüzden PROM'u anlaması ve yorumlaması en kolay programlanabilir aygıt olarak niteledi.

> **Hocanın vurgusu:** Diyagramda bir kesişime "X" konmuşsa o sigorta korunmuştur, bilgi aşağıya OR kapısına geçer. Kesişim boşsa o noktanın sigortası yakılmıştır, bağlantı yoktur. Bu önemlidir; kaç sigorta yakıldığı sorusu buradan cevaplanır.

### 3.3 $32 \times 8$ PROM örneği

Slayttaki örnekte 5'ten 32'ye bir dekoder ($I_0$–$I_4$) ve 8 OR kapısı ($A_7$–$A_0$) vardır (ekrandan, 00:30:00). Satır sayısı 32, OR kapısı sayısı 8 olduğundan normalde $32 \cdot 8 = 256$ sigorta vardır. Hoca 1 numaralı satırda dört bağlantıyı korunmuş olarak işaretledi ($A_7$, $A_4$, $A_1$, $A_0$); bu durumda $256 - 4 = 252$ sigorta yakılmış olur ve adres 1 için çıkış $A_7 \dots A_0 = 1001\,0011$ olur. Bir OR kapısı aslında 32 girişlidir, ama yakılan sigortalar yüzünden yalnız korunan bağlantılar aktif kalır.

Bir çıkış, bağlı olduğu satırların mintermlerinin toplamıdır. Hoca $A_7$ için 1 numaralı satırın mintermini $\bar I_4 \bar I_3 \bar I_2 \bar I_1 I_0$ ($I_0$ en düşük anlamlı) diye yazdı ve başka bir satır da bağlansaydı onun minterminin "+" ile ekleneceğini söyledi.

**Soru:** Bu devrede her OR kapısının 32 girişi mi var? **Cevap:** Normalde evet, ama yakılan sigortalar bağlantıyı kopardığı için yalnız X konan girişler OR kapısına aktif olarak girer.

5 giriş olduğu için $2^5 = 32$ çıkış gerekir; kaç fonksiyon üretileceği ise aygıtın bir özelliğidir (burada 8 bitlik çıkış).

### 3.4 $8 \times 4$ PROM örneği

Slayttaki ikinci örnek $8 \times 4$'lük bir ROM'dur: $N = 3$ giriş, $M = 4$ çıkış. Sabit AND dizisi 3 girişli, 8 çıkışlı bir dekoderdir; programlanabilir OR dizisinde her OR kapısının bütün girişleri tek bir çizgiyle gösterilir ve dizideki "X" mintermin o OR'a bağlandığını gösterir (ekrandan, 00:15:00 ve 00:40:00). Girişler $A \to A_2$, $B \to A_1$, $C \to A_0$ biçiminde bağlıdır. Diyagramdaki X'ler şöyledir (OR sütunları soldan sağa $F_3$, $F_2$, $F_1$, $F_0$):

| Satır | $F_3$ | $F_2$ | $F_1$ | $F_0$ |
|---|---|---|---|---|
| $D_7$ | X | X | | X |
| $D_6$ | | | | |
| $D_5$ | X | | | X |
| $D_4$ | | | X | |
| $D_3$ | | | | |
| $D_2$ | X | | | |
| $D_1$ | | | X | X |
| $D_0$ | | X | | |

Hoca $F_0$'ı sordu; bir öğrenci X'leri okuyarak cevap verdi:

$$F_0 = ABC + A\bar B C + \bar A \bar B C$$

Aynı yolla diğer çıkışlar da yazılır (ara adım eklendi): $F_3 = \sum m(2,5,7)$, $F_2 = \sum m(0,7)$, $F_1 = \sum m(1,4)$, $F_0 = \sum m(1,5,7)$.

Slayttaki ikinci soru tipi bir okuma örneğidir: belirli bir adres verildiğinde çıkış nedir? Derste burada bit sırası konusunda karışıklık oldu. Hoca önce $A_0$'ı en anlamlı bit gibi okudu; öğrencilerin uyarısıyla $A_2$'nin en anlamlı bit olduğu, yani adresin slayttaki yazım düzenine göre okunması gerektiği netleşti.

> **Hocanın vurgusu:** $A_2$, $A_1$, $A_0$ nasıl verilmişse o düzene göre okunmalıdır: $A_0$ sıfırıncı bit, $A_1$ birinci bit, $A_2$ ikinci bittir.

Girişe 100 verildiğinde $D_4$ seçilir; bu satırda yalnız $F_1$ sütununda X olduğundan çıkış $F_3F_2F_1F_0 = 0010$ olur. Bir öğrencinin hatırlattığı gibi slayttaki okuma örneğinin girişi 001 olarak düzeltilmişti: 001 verilince $D_1$ seçilir ve çıkış 0011 olur.

> **Ders sonrası not:** Slaytta "giriş $(A_2,A_1,A_0) = 011$ için çıkış 0011" yazıyor (ekrandan, 00:45:00). Diyagrama göre 011 girişi $D_3$'ü seçer ve $D_3$ satırında hiç X olmadığı için çıkış 0000 olur. Çıkışın 0011 olması için girişin 001 olması gerekir; hocanın slaytta orta biti işaretlemesi büyük olasılıkla bu düzeltme içindir.

### 3.5 Tam toplayıcının PROM ile gerçeklenmesi

Hoca kendi örneğini tahtaya yazdı: "1 bitlik tam toplayıcıyı uygun büyüklükte bir PROM ile gerçekleyiniz" (ekrandan, 00:35:00). Doğruluk tablosu önceki derslerden bilindiği için yeniden kurulmadı; tahtada yalnız başı görünüyor.

İlk soru ROM'un boyutudur. $2^m \times n$ biçiminde $m$ giriş sayısıdır: üç giriş ($a$, $b$, $c_{in}$) olduğundan $m = 3$, yani 8 satır. Çıkış olarak $C_{out}$ ve $S$ istendiği için $n = 2$. Sonuç: $2^3 \times 2$'lik PROM; dekoderin 8 çıkışı $Y_0$–$Y_7$ ve iki OR kapısı yeter.

İkinci adım hangi sigortaların korunacağıdır. Çıkışın 1 olduğu satırlara X atılır:

| $a\,b\,c_{in}$ | Satır | $C_{out}$ | $S$ |
|---|---|---|---|
| 000 | 0 | 0 | 0 |
| 001 | 1 | 0 | 1 |
| 010 | 2 | 0 | 1 |
| 011 | 3 | 1 | 0 |
| 100 | 4 | 0 | 1 |
| 101 | 5 | 1 | 0 |
| 110 | 6 | 1 | 0 |
| 111 | 7 | 1 | 1 |

$$C_{out} = \sum m(3,5,6,7), \qquad S = \sum m(1,2,4,7)$$

Korunan sigorta sayısı tablodaki 1'lerin sayısı kadardır: 8. Toplam $8 \cdot 2 = 16$ sigortadan 8'i korunur, 8'i yakılır. Hoca mintermlerle çalışmanın PROM tasarımını çok kolaylaştırdığını vurguladı.

## 4. PLA (Programmable Logic Array)

### 4.1 Yapı ve XOR çıkışları

PROM'da sabit AND katmanını dekoder sağlıyordu. PLA'da hem AND hem OR katmanı programlanabilir. Slayttaki örnekte (3 giriş, 2 çıkış) önemli farklar şunlardır (ekrandan, 00:45:00):

- 3 giriş için $2^3 = 8$ minterm gerekirken yalnız 4 AND kapısı vardır; her minterm sağlanamaz.
- Her giriş bir tampondan geçer ve AND katmanına hem kendisi hem tümleyeni olarak verilir ($A$, $\bar A$, $B$, $\bar B$, $C$, $\bar C$).
- Çıkış sayısı kadar OR kapısı vardır (burada 2).
- Çıkışlarda XOR kapıları vardır.

Hoca XOR'un ne işe yaradığını sordu. Bir öğrenci, eksik kalan mintermleri tümleyen alarak elde etmek için olabileceğini söyledi; hoca bunu doğruladı. Bir sinyali 0 ile XOR'lamak onu aynen verir, 1 ile XOR'lamak tümleyenini verir. Böylece eksik mintermlere çıkıştaki XOR üzerinden ulaşılabilir.

### 4.2 PLA örneğinin çözümü

Diyagramdaki X'leri izleyerek AND kapılarının çıkışları yazıldı (ekrandan, 00:45:00):

| AND kapısı | Bağlı girişler | Çarpım terimi |
|---|---|---|
| 1 | $A$, $\bar B$ | $A\bar B$ |
| 2 | $A$, $C$ | $AC$ |
| 3 | $B$, $C$ | $BC$ |
| 4 | $\bar A$, $B$, $\bar C$ | $\bar A B \bar C$ |

OR katmanında sol OR 2 ve 3 numaralı terimleri, sağ OR 1, 2 ve 4 numaralı terimleri toplar:

$$S_2 = AC + BC, \qquad S_1 = A\bar B + AC + \bar A B \bar C$$

XOR katmanında $F_1$'in XOR'una 0, $F_2$'nin XOR'una 1 bağlanmıştır:

$$F_1 = S_1 \oplus 0 = S_1, \qquad F_2 = S_2 \oplus 1 = \overline{S_2} = \overline{AC + BC}$$

Hoca $F_2$'yi De Morgan ile açtı: aradaki "+" çarpıma, parantez içindeki çarpımlar "+"ya dönüşür:

$$F_2 = \overline{AC}\cdot\overline{BC} = (\bar A + \bar C)(\bar B + \bar C)$$

Bu ifade daha da açılabilir; sadeleşmiş hâli $F_2 = \bar C + \bar A \bar B$'dir (ara adım eklendi; python ile doğrulandı, ikisi de $\sum m(0,1,2,4,6)$ verir).

### 4.3 PLA'da tasarım kısıtı

Hoca bu mimaride tasarım yaparken neye dikkat edilmesi gerektiğini sordu. Öğrenciler XOR'u ve tamponları söyledi; hocanın beklediği cevap şuydu: iki çıkışın kullandığı terimler aynı dört AND kapısından gelmek zorundadır. Bir çıkış en fazla dört terimin toplamı olabilir ve iki çıkış için toplam farklı terim sayısı da dördü geçemez. Örnekte $AC$ terimi iki çıkışta ortak kullanıldığı için tasarım sığmıştır; ortak terim olmasaydı bir AND kapısı daha gerekecek ve tasarım yapılamayacaktı.

### 4.4 Mano Örnek 6-3: PLA ile kombinasyonel devre

Slayttaki örnek Mano'nun kitabından alınmıştır (ekrandan, 00:50:00):

$$F_1(A,B,C) = \sum m(3,5,6,7), \qquad F_2(A,B,C) = \sum m(1,2,3,7)$$

Önce iki fonksiyon Karnaugh haritasında düz biçimde sadeleştirilir:

$$F_1 = AB + AC + BC, \qquad F_2 = \bar A B + \bar A C + BC$$

Terimler sayılırsa: $AB$ (1), $AC$ (2), $BC$ (3, iki fonksiyonda ortak), $\bar A C$ (4), $\bar A B$ (5). Beş terim 3 girişli, 4 terimli PLA'ya sığmaz. Hoca, $\bar A B$ terimi olmasaydı doğrudan uygulanabileceğini belirtti.

Çözüm için $F_1$'in tümleyeni yazılır. $F_1$ haritasında 0 olan yerler 1 kabul edilir ($m_0$, $m_1$, $m_2$, $m_4$) ve öyle gruplanır: $m_0$ ile $m_4$ ikili grup, $m_1$ ve $m_2$ tekli. $F_2$ de aynı terimlere benzeyecek biçimde gruplanır: $m_1$ ve $m_2$ tekli, $m_3$ ile $m_7$ ikili grup. Slayttaki sonuç:

$$\bar F_1 = \bar A \bar B C + \bar A B \bar C + \bar B \bar C, \qquad F_2 = \bar A \bar B C + \bar A B \bar C + BC$$

Çözüm:

$$F_1 = \overline{\bar A \bar B C + \bar A B \bar C + \bar B \bar C}, \qquad F_2 = \bar A \bar B C + \bar A B \bar C + BC$$

Artık yalnız dört farklı terim vardır: $\bar A \bar B C$, $\bar A B \bar C$, $\bar B \bar C$, $BC$. $F_2$ aynen, $F_1$ ise tümleyeni üzerinden (XOR'a 1 verilerek) elde edilir. Python ile kontrol: $\bar F_1$'in tümleyeni $\sum m(3,5,6,7)$, $F_2$ ifadesi $\sum m(1,2,3,7)$ verir.

> **Hocanın vurgusu:** Bunun doğrudan bir yöntemi yoktur. Bulmaca çözer gibi ortak bileşenler aranır. Üç girişte bile kafa yormak gerekir; on giriş ve üç çıkış olsa iş çok daha zorlaşır.

**Soru:** Tümleyen alındığında da beş ya da altı terim çıkarsa ne yapılır? **Cevap:** Üretici bütün fonksiyonların gerçeklenebildiğini garanti eder; yoksa cihazı satamazdı. Bir çözüm mutlaka vardır; bulunamıyorsa yeterince aranmamıştır.

**Soru:** Sistemin sağlayamadığı bir problem, bir istisna var mı? **Cevap:** Hoca slayttaki dezavantajlara baktıktan sonra şu an için öyle görünmediğini söyledi. Çarpım terimi sayısı uygulamaları sınırlar, ama girişlerin hazır tümleyenleri ve çıkıştaki tümleme kullanılarak aşılabilir; dezavantajlar daha çok tasarımcıyı yoran türdendir.

## 5. PAL (Programmable Array Logic) ve FPGA

### 5.1 PAL'ın yapısı

PAL, PROM'un tersidir: AND kapıları programlanabilir, OR kapıları sabittir. Slayttaki karşılaştırma (ekrandan, 01:00:00):

- Dezavantaj: ROM, $N$ girişin herhangi $M$ fonksiyonunu gerçeklemeyi garanti eder. PAL'da OR kapılarının giriş sayısı yetmeyebilir.
- Avantajlar: aynı iç karmaşıklıkta PAL daha büyük $N$ ve $M$'ye sahip olabilir. Bazı PAL'ların çıkışları tümlenebilir, bu da POS fonksiyonları ekler. ROM'da dışarıdan bağlantı yapmadan çok seviyeli devre kurulamaz; PAL'da OR çıkışları bütün AND terimlerine iç giriş olarak verilir, bu da çok seviyeli devreleri kolaylaştırır.

Hoca sınırlamayı şöyle özetledi: PLA'da kısıt AND kapılarıydı (oluşabilecek mintermlerin yarısı kadar terim üretilebiliyordu); PAL'da kısıt OR kapısıdır, bir çıkış yalnız belirli sayıda terimin toplamı olabilir.

### 5.2 PAL örneği

Slaytta örnek "4 girişli, 3 çıkışlı, sabit 3 girişli OR terimli PAL" diye tanıtılır; diyagramda ise dört çıkış ($W$, $X$, $Y$, $Z$) vardır (ekrandan, 00:55:00 ve 01:00:00). Fonksiyonlar:

$$W = \sum m(2,12,13), \quad X = \sum m(7,8,9,10,11,12,13,14,15)$$
$$Y = \sum m(0,2,3,4,5,6,7,8,10,11,15), \quad Z = \sum m(1,2,8,12,13)$$

Karnaugh haritasıyla en az terime sadeleştirilmiş hâlleri:

$$W = AB\bar C + \bar A \bar B C \bar D$$
$$X = A + BCD$$
$$Y = \bar A B + CD + \bar B \bar D$$
$$Z = AB\bar C + \bar A \bar B C \bar D + A \bar C \bar D + \bar A \bar B \bar C D = W + A \bar C \bar D + \bar A \bar B \bar C D$$

Dört girişin her biri yine kendisi ve tümleyeni olarak AND dizisine verilir. Bazı AND kapılarının üzerinde X vardır: bütün bağlantıları kapalıdır, çıkışları hep 0'dır; tasarımcı onları kullanmadığı için devre dışı bırakmıştır (diyagramdaki 3 ve 6 numaralı terimler, "All Closed (always = 0)").

Her OR kapısı 3 giriş aldığı için her çıkış en fazla 3 terimin toplamı olabilir. $W$ ve $X$ iki, $Y$ üç terimlidir; bunlar sığar. $Z$ ise dört terimlidir. Bunu aşmak için $W$ çıkışı bir üç durumlu tampondan geçirilip kendisi ve tümleyeni olarak AND dizisine geri verilmiştir. $Z$'nin ilk iki terimi tam olarak $W$ olduğundan $Z$'nin ilk AND kapısına $W$ sokulur, diğer iki AND kapısına kalan terimler bağlanır. Hoca bunu özyinelemeli bir yapıya benzetti: bir fonksiyon "$W$ + başka terimler" diye yazılabiliyorsa $W$ yukarıdan çekilip girdi olarak verilebilir. Bu, PAL'ı PROM'a göre daha karışık yapar.

İlk terim örneği olarak hoca 1 numaralı AND kapısının çıkışını $A B \bar C$ olarak okudu; 1 ve 2 numaralı terimlerin toplamı $W$'yi verir. Python ile kontrol: dört ifade de slayttaki minterm listelerini birebir verir.

### 5.3 FPGA

Hoca konuyu FPGA'e bağlayarak kapattı. Bugün bu tasarımlar elle değil, programlamayla yapılabilir hâle gelmiştir: kod yazar gibi yazılan tasarım programlanabilir kapı cihazına gönderilir ve cihaz o fonksiyonu gerçekler. Hocaya göre FPGA çok popüler bir konudur; grafik kartlarının işlem hacmi yüksektir, ama temel işlemler doğrudan kapılarla gerçeklendiği için FPGA'de çok daha hızlı yapılabilir.

## 6. Bellek hiyerarşisi, kelime ve RAM'in blok yapısı

### 6.1 Bellek hiyerarşisi

Aradan sonra yeni slayt setine geçildi. Bilgisayar mimarisinde bir hafıza hiyerarşisi vardır: CPU'nun içindeki yazmaçlar, ardından Level 1, Level 2, Level 3 ön bellek ve ana bellek (RAM). Bir değer yazmaçta bulunamazsa bir üst seviyeden getirilir; RAM'de de yoksa diskten okunur, önce RAM'e, sonra L3, L2, L1 ön belleğe ve yazmaca taşınır. Hoca bu konunun ilerleyen haftalarda ayrıntılı işleneceğini, bu derste RAM'e odaklanılacağını söyledi.

İki tür genişletmeden söz edildi: eski bir bilgisayara yeni RAM takarak kapasiteyi artırmak kapasite genişletmedir. 8 bitlik çıkış veren iki RAM'i kullanıp 16 bitlik sayıların yüksek anlamlı kısmını birinde, düşük anlamlı kısmını diğerinde saklamak ise veri yolu genişletmedir. Bu ikisi dersin sonunda örneklerle çözüldü (Bölüm 9).

### 6.2 Kelime (word)

Mikroişlemci bit ve bayt düzeyinde çalışabilir, ama asıl desteklediği bir kelime (word) düzeyi vardır. İçinde işlem yaptığı yazmaçların bir boyutu vardır ve işlemleri o sayıda bitle yürütür; bu bit uzunluğuna kelime denir. Örneğin 8 bitlik bir mikroişlemcide kelime 8 bittir ve hafızanın her gözünde 8 bit, yani bir kelime tutmak gerekir.

Slayttaki tarihsel örnekler (ekrandan, 01:15:00): bellek, indekslenmiş bir kelime dizisi olarak düzenlenir ve her kelimenin indeksi onun bellek adresidir.

- DEC PDP-8: 12 bitlik adresle 4096 tane 12 bitlik kelime.
- IBM 360: 24 bitlik adresle 16.777.216 tane 8 bitlik bayt ($2^{24}$) ya da 4.194.304 tane 32 bitlik kelime.
- Intel 8080 (8086'nın 8 bitlik öncülü): 16 bitlik adresle 65.536 tane 8 bitlik bayt ($2^{16}$).

### 6.3 RAM'in blok yapısı ve chip select

RAM'in ROM'dan farkı yazılabilir olmasıdır. Bu yüzden blok gösteriminde hem bir veri girişi hem $n$ bitlik bir veri çıkışı vardır; hangi gözden okunacağı ya da hangi göze yazılacağı adres hatlarıyla belirtilir.

> **Hocanın vurgusu:** RAM'lerin çoğunda bir chip select (CS) ucu vardır ve bu çok önemlidir. Bilgisayara birden çok RAM (RAM 1, RAM 2, RAM 3) bağlı olabilir ve çıkışları aynı hatta bağlıdır. Çalışılacak RAM'in CS'sine 1, diğerlerine 0 verilir. CS sinyali çoğunlukla bir adres çözümleme devresinden gelir.

Çıkışları aynı yere bağlı entegrelerin çakışması geçen hafta üç durumlu tamponlarla çözülmüştü; CS ayrıca entegrenin çalışır durumda olmasını sağlar. Çalışma tablosu:

| CS | R/$\overline{W}$ | İşlem |
|---|---|---|
| 0 | X | işlem yok |
| 1 | 0 | seçili kelimeye yazma |
| 1 | 1 | seçili kelimeden okuma |

RAM'ler saat frekansı ve okuma/yazma süreleriyle satılır; teknik özelliklerinde bu süreler yazar. Okuma yazmaya göre daha kısa sürer.

> **Ders sonrası not:** Hoca örnek olarak okumanın "20 milisaniye", yazmanın "75 milisaniye" sürebileceğini söyledi. RAM erişim süreleri milisaniye değil nanosaniye mertebesindedir; doğrusu büyük olasılıkla "nanosaniye"dir.

## 7. Statik RAM ve dinamik RAM

RAM statik (SRAM) ve dinamik (DRAM) olmak üzere ikiye ayrılır. SRAM, önceki derslerde görülen latch'lerden oluşan, yani bir depolama elemanı içeren yapıdır. Hoca SRAM fiyatlarının çok daha yüksek olduğunu söyledi ve sebebini bir hücrenin elektronik devresiyle gösterdi: bir birimlik SRAM hücresinde 6 anahtarlama elemanı (transistör) vardır. Bir biti tutmak için 6 transistör oldukça fazladır, ama erişim süresi ve diğer performans özellikleri çok daha iyidir.

Daha ekonomik olan ve yaygın kullanılan DRAM'dir. Bir DRAM hücresi bir transistör ve bir kapasitörden oluşur (ekrandan, 01:20:00). Bit line ve word line seçilince gelen bilgiyle kapasitör doldurulur ve bilgi orada tutulur; istendiğinde kapasitör boşaltılarak hücre 0 yapılır. Yani hafıza elemanı, kapasitör üzerindeki gerilimi kontrollü biçimde tutmaktır.

DRAM'in dezavantajı sızıntı akımıdır (charge leaks): transistör kapalı olsa bile kapasitördeki yük zamanla boşalır. Bu yüzden hücrelerin belirli aralıklarla kontrol edilip yeniden doldurulması, yani periyodik tazeleme (refresh) gerekir. DDR1, DDR2 ve yeni sürümler de içlerinde kapasitörleri sürekli tazeler.

| | SRAM | DRAM |
|---|---|---|
| Hücre | latch, 6 transistör | 1 transistör + 1 kapasitör |
| Maliyet | pahalı | ucuz |
| Tazeleme | gerekmez | periyodik refresh gerekir |
| Performans | daha hızlı | daha yavaş |

## 8. SRAM hücresi, bit dilimi ve hücre dizisi

### 8.1 SR latch ve RAM hücresi

Hoca SR latch'in çalışmasını öğrencilere sordu; öğrencilerin cevaplarıyla:

| S | R | Çıkış |
|---|---|---|
| 0 | 0 | önceki değer korunur |
| 1 | 0 | 1 (set) |
| 0 | 1 | 0 (reset) |

Slayttaki RAM hücresi (ekrandan, 01:25:00): $m$ kelime ve kelime başına $n$ bitlik bir RAM entegresinin iç yapısı $mn$ tane ikili depolama hücresi ve ilgili devrelerden oluşur. Temel depolama elemanı RAM hücresidir. Hücrede bir SR latch, kontrol için bir select girişi, çift raylı veri girişleri $B$ ve $\bar B$, çift raylı veri çıkışları $C$ ve $\bar C$ vardır. Girişte $B$ ile select bir AND kapısından S'ye, $\bar B$ ile select bir AND kapısından R'ye gider; çıkışta $Q$ ile select $C$'yi, $\bar Q$ ile select $\bar C$'yi üretir.

AND kapıları burada anahtar görevi görür. Select 1 olduğunda girişler hemen SR'ye yansır. Örneğin $B = 0$ ise $\bar B = 1$ olur, latch'e (0, 1) girer ve çıkış 0 olur; latch seviye tetiklemeli olduğu için yükselen kenar beklenmez. Select hâlâ 1 olduğundan $C = 0$, $\bar C = 1$ görünür. Tersine $B = 1$ ise latch'e (1, 0) girer ve çıkış set edilir. Select 0 olduğunda ise AND kapılarından hiçbir bilgi girip çıkmaz; hücre giriş ve çıkıştan yalıtılmış olur.

### 8.2 SRAM bit dilimi

Bir RAM hücresi bir bit saklar. Bit dilimi (bit slice), $2^n$ tane 1 bitlik kelime için gereken bütün devredir (ekrandan, 01:30:00). Kapalı (sembol) hâlinde word select 0'dan word select $2^n - 1$'e kadar hatlar, Read/$\overline{\text{Write}}$, Data in, Data out ve Bit select uçları vardır. Bit select bir chip select gibi çalışır.

Okuma: Read/$\overline{\text{Write}}$ = 1 verilir. Bu sinyalin tümleyeni write logic'teki AND kapılarına 0 olarak gider; böylece veri girişi ne olursa olsun bütün hücrelerin S ve R girişlerine (0, 0) gelir ve hücreler değerlerini korur. Bir öğrenci veri girişinin yanındaki NOT kapısı yüzünden (0, 1) gidip gitmeyeceğini sordu; hoca AND kapısının 0 girişinin her durumda diğer girişi "ezdiğini" söyledi. Word select'lerden yalnız biri 1 olur; bunu sağlayan eleman, bir öğrencinin önerdiği MUX değil, dekoderdir, çünkü dekoderde yalnız bir çıkış 1 olabilir. Seçilen hücrenin çıkışı read logic'e ulaşır. Okuma için ayrı bir latch kullanılır: aksi hâlde girişler değiştiğinde çıkış da değişir ve okunan değer kaybolur. Bu latch bir tampon gibi okunan değeri tutar.

Yazma: Read/$\overline{\text{Write}}$ = 0 verildiğinde write logic'teki kapılar açılır. Veri girişi 1 ise seçili hücreye (1, 0) gider ve hücre 1 olur.

**Soru:** Word select'in amacı nedir? **Cevap:** Her RAM hücresi bir bittir. Farklı adreslere yazabilmek için 1 bitlik hücrelerden $2^n$ tane 1 bitlik tek bir yapı kurulur. "İkinci gözdeki eleman nedir" diye sorulunca yalnız o gözün word select'i aktif edilir, diğerleri pasif kaldığı için onun çıkışı alınır.

**Soru:** Okuma ya da yazma Read/$\overline{\text{Write}}$ ile belirleniyorsa bit select ne işe yarar? **Cevap:** Chip select gibi entegreyi etkinleştirir. Verilmezse hem write logic'in girişi hem read logic'in çıkışı kapanır; ne giriş ne çıkış alınabilir.

### 8.3 $16 \times 1$ RAM ve $4 \times 4$ hücre dizisi

Bit diliminin önüne bir dekoder konursa $16 \times 1$'lik RAM elde edilir: 4 adres girişi ($2^4 = 16$ göz) ve her gözde 1 bit. Memory enable ucu chip select'tir ve bit select'e bağlanır. Okunan değer çıkıştaki üç durumlu tampondan dışarı verilir; bu tampon girişte de olabilir. Hoca bu yaklaşımı RAM'in en küçük hücreden en büyük yapıya doğru kurulması diye özetledi.

Slayttaki ikinci yapı, aynı $16 \times 1$ RAM'in $4 \times 4$ RAM hücresi dizisiyle kurulmasıdır (ekrandan, 01:35:00). $A_3A_2$ 2'den 4'e satır dekoderine, $A_1A_0$ enable'lı 2'den 4'e sütun dekoderine gider; sütun dekoderinin enable ucu chip select'tir. Satır dekoderi bir satırın bütün hücrelerinin word select'ini, sütun dekoderi bir sütunun bit select'ini açar. Slayttaki örnek: 1001 adresinde ilk iki bit satır 10'u, sonraki iki bit sütun 01'i seçer. Derste 0000 adresi izlendi: satır 0 ve sütun 0 seçilir, RAM hücresi 0'ın bilgisi veri çıkışına konur.

Hoca ardından şunu sordu: toplam 16 göz var; bu yapı $2^2 \times 4$, yani dört gözlü ve her gözü 4 bitlik bir bellek olarak kullanılabilir mi? Satır dekoderi bir satırı seçtiğinde o satırdaki dört hücrenin bit select'lerinin hepsi 1'e bağlanırsa dört hücrenin çıkışı yan yana dizilip 4 bit aynı anda alınır. Buna veri yolu genişletme denir; "word select" adı da bir satırdaki bütün hücreleri, yani bir kelimeyi aynı anda seçmekten gelir.

Son olarak SRAM entegresinin soyut sembolü gösterildi: veri girişi, aynı genişlikte veri çıkışı, chip select, okuma/yazma ucu ve adres girişi. Örnekteki entegre $2^{16} \times 8$'liktir.

## 9. Kapasite ve veri yolu genişletme örnekleri

### 9.1 Ön bilgi: K, M, G

$$K = 2^{10}, \qquad M = 2^{20}, \qquad G = 2^{30}$$

Bu yüzden $64\text{K} = 2^6 \cdot 2^{10} = 2^{16}$ ve $64\text{K} \times 8$'lik bir SRAM'in 16 adres ucu ve 8 veri ucu vardır. $256\text{K} = 2^8 \cdot 2^{10} = 2^{18}$ olduğundan $256\text{K}$'lık bir blokta 18 adres biti gerekir (ekrandan, 01:45:00).

> **Hocanın vurgusu:** K yerine doğrudan $2^{10}$ konur; 64 de $2^6$ olduğundan $64\text{K} = 2^{16}$'dır. Bu, lojik dersindeki gibi akılda tutulmalıdır.

### 9.2 Örnek 1: $64\text{K} \times 8$ SRAM'lerden $256\text{K} \times 8$ (kapasite genişletme)

Verilen: $64\text{K} \times 8$ kapasitesinde SRAM'ler. İstenen: $256\text{K} \times 8$'lik RAM bloğu (ekrandan, 01:40:00).

Önce verilen entegre çizilir: 16 bitlik adres girişi (a), 8 bitlik veri çıkışı (d), R/$\overline{W}$ ve CS uçları. İstenen kutu 18 bitlik adres ve 8 bitlik veri alır. Kapasite artıyor, her gözdeki bit sayısı aynı kalıyor; bu bir kapasite genişletme sorusudur.

Gereken entegre sayısı:

$$\frac{256\text{K} \times 8}{64\text{K} \times 8} = 4$$

Bağlantılar (ekrandan, 01:50:00):

- 18 adres bitinin düşük 16'sı ($A_0$–$A_{15}$) dört entegrenin adres girişlerine ortak dağıtılır.
- R/$\overline{W}$ uçlarının hepsi birbirine bağlanır.
- Kalan $A_{17}$ ve $A_{16}$ bir 2'den 4'e dekodere girer ($A_{17} \to B$, $A_{16} \to A$). Dekoderin enable ucuna dışarıdan gelen CS bağlanır.
- Dekoderin $Y_0$, $Y_1$, $Y_2$, $Y_3$ çıkışları sırasıyla dört entegrenin CS uçlarına gider.
- Aynı anda yalnız bir entegre seçildiği için veri çıkışları aynı 8 bitlik hatta ($D_0$–$D_7$) bağlanabilir; normalde araya üç durumlu tampon konur.

Hoca öğrencilere CS uçlarının hepsinin birbirine bağlanıp bağlanmaması gerektiğini sordu; bir öğrenci bağlanmalı dedi. Hoca bunun yanlış olduğunu gösterdi: CS'ler ortak olursa bir bloğa erişirken diğer bloklar da seçilir. CS'ler tek tek ve mantıkla, yani üst adres bitlerinden dekoderle belirlenmelidir. Bir öğrenci de bunu sohbetten dekoder diye önermişti.

**Soru:** Adresler $A_{15}$'e kadar mı olacak? **Cevap:** İstenen kutu 18 bitlik adres alıyor, yani adres $A_0$–$A_{17}$'dir; entegrelerin kendisi $A_{15}$'e kadar alır.

Çalışma örneği: 3FFFF H adresine 0 değeri yazılmak isteniyor. Düşük 16 bit FFFF'tir. En yüksek hanedeki 3'ün ikili karşılığı 11'dir ve bu $A_{17}A_{16}$ çiftini temsil eder. Dekoder $Y_3$'ü seçer (dördüncü entegre). O entegrede FFFF adresi son hafıza gözüdür. R/$\overline{W}$ = 0 verilir ve veri hattına 0 konur; değer o göze yazılır.

Benzer biçimde 00000 H adresinde $A_{17}A_{16} = 00$ olduğundan $Y_0$ ve birinci entegre seçilir, onun ilk gözüne erişilir. Toplam 256K'lık adres alanının ilk 64K'sı birinci, sonraki 64K'ları sırasıyla ikinci, üçüncü ve dördüncü entegrededir; veri blok blok tutulur. Adres aralıkları: 00000–0FFFF, 10000–1FFFF, 20000–2FFFF, 30000–3FFFF H (ara adım eklendi).

**Soru:** 4 RAM bloğu kullandığımız için mi 2'ye 4 dekoder kullanıyoruz? **Cevap:** Evet; dört bloğun CS'sini sürecek 4 çıkışlı bir dekoder gerekir.

**Soru:** Bu soru dışında, 16 değil 18 adres girişli bir yapıyı doğrudan yapmanın yolu yok mu? **Cevap:** Buna hiyerarşik tasarım denir: küçük bir tasarım yapılır, sonra çoklanarak büyütülür.

**Soru:** Anakartta iki RAM yuvası varsa iki tane 8'lik yerine tek bir 16'lık takmak, dekoder devreden çıktığı için daha hızlı olur mu? **Cevap:** Kâğıt üzerinde teoride bir fark yoktur; uygulamada RAM'lerin uyumlu çalışması gibi etkenler devreye girer ve performans analizlerine bakmak gerekir. Hoca kesin bir cevap vermedi.

### 9.3 Örnek 2: $64\text{K} \times 8$ SRAM'lerden $64\text{K} \times 16$ (veri yolu genişletme)

Bu kez adres gözü sayısı aynıdır (64K), ama çıkışın 8 değil 16 bit olması istenir (ekrandan, 02:00:00). Gereken entegre sayısı:

$$\frac{64\text{K} \times 16}{64\text{K} \times 8} = 2$$

Bağlantılar:

- 16 bitlik adres ($A_0$–$A_{15}$) iki entegreye ortak gider; adres tarafında fark yoktur.
- Herhangi bir göz seçildiğinde ikisi de seçilmelidir; bu yüzden CS uçları aynı yere bağlanır.
- R/$\overline{W}$ uçları ortaktır: okuma yapılacaksa ikisinden de okunur, yazma yapılacaksa ikisine de yazılır.
- Bir entegrenin 8 bitlik çıkışı $D_0$–$D_7$, diğerininki $D_8$–$D_{15}$ olur; ikisi birleşerek 16 bitlik yeni bir veri yolu oluşturur. 16 bitin yüksek anlamlı (MSB) yarısı bir entegrede, kalan 8 bit diğerinde tutulur.

Örnek: FFFF H adresi okunduğunda aynı adres iki entegreye de gider; ikisinin son hücresindeki 8'er bit çıkışa yansır ve birleşerek 16 bitlik çıkış oluşur.

**Soru:** İki 8 bitlik kısım birbirinin aynısı mı? **Cevap:** Hayır, iki farklı bellektir; yalnız aynı tipte ($64\text{K} \times 8$) iki entegredir.

**Soru:** R/$\overline{W}$ uçları bağlı olduğuna göre ikisine aynı veri gitmez mi? **Cevap:** 16 bitlik bir veri yazılmak istenir; düşük anlamlı 8 biti bir entegreye, diğer 8 biti öbürüne saklanır.

**Soru:** Data in uçları aynı mı? **Cevap:** Veri girişi genelde ayrıca çizilmez, çünkü veri ucu çift yönlü bir veri yoluna (data bus) bağlı düşünülür; mikroişlemcilerde de böyledir. Önüne üç durumlu tampon da konabilir.

**Soru:** SRAM ve DRAM'in çizimi aynı mı? **Cevap:** Aynı. Bu kutular tasarım sonrası konan bir çerçevedir; aynı gösterim RAM ve bazen ROM için de kullanılır. Bir tasarım yapılır, çerçeveye alınır, sonra daha büyük bellek tasarımlarında kullanılır.

### 9.4 Örnek 3: $64\text{K} \times 8$ SRAM'lerden $256\text{K} \times 16$ (iki genişletme birlikte)

Son soruda hem kapasite hem veri yolu genişletilir (ekrandan, 02:05:00). Gereken entegre sayısı:

$$\frac{256\text{K} \times 16}{64\text{K} \times 8} = 4 \cdot 2 = 8$$

Kapasiteden 4, veri yolundan 2 çarpanı gelir. Entegreler dört satır ve iki sütun olarak dizilir. İstenen blokta $2^{18}$ adres gözü vardır, yani adres $A_0$–$A_{17}$'dir; her entegre ise 16 adres ($A_0$–$A_{15}$) alır.

Bir öğrencinin önerisiyle çözüm: Örnek 1'deki tasarım iki kez paralel kurulur; bir sütun yüksek anlamlı 8 biti, diğeri düşük anlamlı 8 biti tutar. Bağlantılar:

- Sekiz entegrenin adres girişlerinin hepsi $A_0$–$A_{15}$'ten beslenir.
- $A_{17}$ ve $A_{16}$ yine 2'den 4'e dekodere girer. Dekoderin her çıkışı aynı satırdaki iki entegrenin CS'sine birlikte bağlanır.
- Böylece seçilen satırdaki iki entegrenin 8'er bitlik çıkışı birleşip 16 bit olur. Diğer satırlar da aynı biçimde bağlanır.
- Satırların çıkışları üç durumlu tamponlar üzerinden ortak hatta bağlanabilir; tamponların seçimi de ilgili CS'den alınabilir. Hoca bunu daha güvenli olsun diye kendisinin eklediğini, doğrudan bağlamanın da mümkün olduğunu söyledi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:45:00): $8 \times 4$ ROM'da ($A \to A_2$, $B \to A_1$, $C \to A_0$) $F_3$, $F_2$, $F_1$ ve $F_0$ fonksiyonlarını $(A_2, A_1, A_0)$ cinsinden yazınız. Ayrıca belirli bir giriş için çıkışı okuyunuz.

> **Çözüm:** Derste $F_0 = A_2A_1A_0 + A_2\bar A_1 A_0 + \bar A_2 \bar A_1 A_0$ bulundu. Diyagramdan diğerleri (derste yazılmadı): $F_3 = \sum m(2,5,7)$, $F_2 = \sum m(0,7)$, $F_1 = \sum m(1,4)$. Giriş 100 için çıkış 0010 (derste verildi); giriş 001 için çıkış 0011.

**Soru 2** (ekrandan, 00:35:00): 1 bitlik tam toplayıcıyı uygun büyüklükte bir PROM ile gerçekleyiniz.

> **Çözüm:** $2^3 \times 2$ PROM. $C_{out}$ OR'una 3, 5, 6, 7; $S$ OR'una 1, 2, 4, 7 numaralı dekoder çıkışları bağlanır. 16 sigortadan 8'i korunur, 8'i yakılır.

**Soru 3** (ekrandan, 00:45:00): Şekildeki PLA için $F_1$ ve $F_2$ denklemleri nedir? PLA bu fonksiyonları XOR kapıları olmadan gerçekleyebilir miydi?

> **Çözüm:** $S_1 = A\bar B + AC + \bar A B\bar C$, $S_2 = AC + BC$; $F_1 = S_1$, $F_2 = \overline{AC + BC} = (\bar A + \bar C)(\bar B + \bar C)$. İkinci sorunun cevabı derste açıkça verilmedi; hoca XOR'un eksik mintermlere tümleyen üzerinden ulaşmayı sağladığını söyledi.

> **Çözüm (derste verilmedi):** Hayır. $F_1 = \sum m(2,4,5,7)$ için en az üç terim gerekir ($m_2$ yalnız $\bar A B\bar C$ ile örtülebilir, $m_4$ ve $m_7$ ayrı terimler ister). $F_2 = \sum m(0,1,2,4,6)$'da $m_1$'i ve $m_6$'yı örten terimler $F_1$'de olmayan mintermleri içerdiği için $F_1$ ile paylaşılamaz; en az iki yeni terim gerekir. Toplam en az 5 terim olur, 4 AND kapısına sığmaz (python ile minterm kümeleri üzerinden kontrol edildi).

**Soru 4** (ekrandan, 00:50:00): $F_1(A,B,C) = \sum m(3,5,6,7)$ ve $F_2(A,B,C) = \sum m(1,2,3,7)$ fonksiyonlarını 3 girişli, 4 çarpım terimli bir PLA ile gerçekleyiniz.

> **Çözüm:** $\bar F_1 = \bar A\bar B C + \bar A B\bar C + \bar B\bar C$, $F_2 = \bar A\bar B C + \bar A B\bar C + BC$. Ortak dört terim kullanılır; $F_2$ aynen, $F_1$ çıkıştaki XOR'a 1 verilerek tümleyen üzerinden elde edilir.

**Soru 5** (ekrandan, 01:00:00): 4 girişli, sabit 3 girişli OR terimli PAL ile $W = \sum m(2,12,13)$, $X = \sum m(7,\dots,15)$, $Y = \sum m(0,2,3,4,5,6,7,8,10,11,15)$, $Z = \sum m(1,2,8,12,13)$ fonksiyonlarını gerçekleyiniz.

> **Çözüm:** $W = AB\bar C + \bar A\bar B C\bar D$, $X = A + BCD$, $Y = \bar A B + CD + \bar B\bar D$, $Z = W + A\bar C\bar D + \bar A\bar B\bar C D$. $Z$ dört terimli olduğu için $W$ çıkışı AND dizisine geri beslenir.

**Soru 6** (ekrandan, 01:40:00 ve 01:50:00): $64\text{K} \times 8$ kapasitesinde SRAM'ler kullanarak $256\text{K} \times 8$'lik bir RAM bloğu tasarlayınız. 3FFFF H adresine 0 yazılırken hangi entegre ve hangi göz seçilir?

> **Çözüm:** 4 entegre; $A_0$–$A_{15}$ ortak, $A_{17}A_{16}$ 2'den 4'e dekodere, dekoder enable'ı dış CS'ye, $Y_0$–$Y_3$ entegrelerin CS'lerine. 3FFFF H için $A_{17}A_{16} = 11$, $Y_3$ (dördüncü entegre), iç adres FFFF (son göz).

**Soru 7** (ekrandan, 02:00:00): $64\text{K} \times 8$ SRAM'lerden $64\text{K} \times 16$'lık RAM bloğu tasarlayınız.

> **Çözüm:** 2 entegre; adres, CS ve R/$\overline{W}$ ortak; biri $D_0$–$D_7$, diğeri $D_8$–$D_{15}$.

**Soru 8** (ekrandan, 02:05:00): $64\text{K} \times 8$ SRAM'lerden $256\text{K} \times 16$'lık RAM bloğu tasarlayınız.

> **Çözüm:** 8 entegre, dört satır ve iki sütun; $A_0$–$A_{15}$ ortak, $A_{17}A_{16}$ dekoderle satır seçer, her dekoder çıkışı bir satırdaki iki entegrenin CS'sine gider; bir sütun düşük, diğeri yüksek anlamlı 8 biti verir.

## Dersin Toparlaması

Dersin ilk yarısında programlanabilir lojik aygıtlar işlendi. PROM'da dekoder bütün mintermleri hazır ürettiği için tasarım, doğruluk tablosundaki 1'leri OR kapılarına bağlamaktan ibarettir; bağlantı "X" ile korunan, boşlukla yakılan sigortalarla kurulur. PLA'da AND katmanı da programlanabilir ama terim sayısı sınırlıdır; bu sınırı aşmak için ortak terimler aranır ve çıkıştaki XOR ile tümleyenden yararlanılır. PAL'da OR katmanı sabittir; bir çıkışın terim sayısı OR giriş sayısıyla sınırlıdır ve çıkışların AND dizisine geri beslenmesiyle bu sınır aşılır. Bugün aynı mantık FPGA'lerle kodla uygulanmaktadır.

İkinci yarıda bellek hiyerarşisinden RAM'e inildi. SRAM'in latch tabanlı, 6 transistörlü, hızlı ve pahalı; DRAM'in bir transistör ve bir kapasitörlü, tazeleme isteyen ve ucuz olduğu görüldü. RAM hücresinden bit dilimine, oradan dekoderli $16 \times 1$ RAM'e ve $4 \times 4$ hücre dizisine çıkılarak bir RAM entegresinin içi kuruldu. Son olarak hazır $64\text{K} \times 8$ entegrelerle kapasite genişletme (üst adres bitleri dekoderle CS seçer), veri yolu genişletme (CS ortak, veri hatları yan yana) ve ikisinin birlikte kullanıldığı tasarımlar çözüldü. Bellek hiyerarşisinin (ön bellek) ayrıntılarının ilerleyen haftalarda işleneceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
