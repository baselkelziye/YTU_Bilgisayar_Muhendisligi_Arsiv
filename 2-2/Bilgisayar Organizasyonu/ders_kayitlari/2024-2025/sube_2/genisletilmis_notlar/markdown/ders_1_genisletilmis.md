# Ders 1 Genişletilmiş Notu: Giriş, Karmaşıklığın Yönetimi, Sayı Sistemleri ve Lojik Kapılar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yeri, Kaynağı ve Konu Akışı
- 2. Karmaşıklığı Yönetme Sanatı
- 3. Soyutlama
- 4. Disiplin ve Üç "-lik": Hiyerarşi, Modülerlik, Düzenlilik
- 5. Dijital Soyutlama
- 6. Sayı Sistemleri: Onluk, İkilik, Onaltılık
- 7. İkinin Büyük Kuvvetleri
- 8. İkilik Toplama, Elde ve Taşma
- 9. İşaretli Sayılar
- 10. Sıfırla ve İşaretle Genişletme
- 11. Lojik Kapılar
- 12. NAND ve NOR ile Tam Küme
- 13. Gerçekleme: FPGA ve SystemVerilog
- 14. Moore Yasası
- Örnek Sorular

## 1. Dersin Yeri, Kaynağı ve Konu Akışı

Bilgisayar organizasyonu, bilgisayar mühendisliğinin en temel derslerinden biri olarak görülür. Hoca, bu yüzden iş mülakatlarında ve hatta doktora savunmalarında bu konudan soru gelebileceğini söyledi. Konu işletim sistemleriyle neredeyse iç içedir; burada öğrenilenler işletim sistemleri ve mikroişlemciler derslerini doğrudan besler.

Dersin kaynağı Harris & Harris'in *Digital Design and Computer Architecture, RISC-V Edition* (2021) kitabıdır (ekrandan, 00:10:00). Kitap RISC-V mimarisi ve yapısı üzerinden ilerler, ARM ve başka sürümleri de vardır; derste RISC-V sürümü kullanılır. Kitabın sitesinde Verilog kodları ve konu videoları bulunur, ders slaytları da bu kitaptan alınır. Ekrandaki programda ek kaynak olarak Mano & Kime'nin *Logic and Computer Design Fundamentals* ve Bryant & O'Hallaron'un *Computer Systems: A Programmer's Perspective* kitapları da yer alır (ekrandan, 00:10:00).

Konu akışı kitabın bölümlerini izler; her bölüm yaklaşık bir haftalık konudur (ekrandan, 00:05:00):

- Giriş, dijital soyutlama
- Kombinasyonel mantık tasarımı
- Ardışıl mantık tasarımı
- Donanım tanımlama dili (HDL)
- Dijital yapı taşları
- Komut seti mimarisi
- Mikromimari: tek çevrimli işlemci, çok döngülü işlemci, boru hattı işlemci, gelişmiş mikromimari
- Bellek sistemleri: önbellek, sanal bellek
- G/Ç sistemleri

Hocanın anlattığı genel mantık şudur: lojik dersinde görülen bilginin üzerine inşa edilir. Önce kapılarla toplama, çıkarma, kaydırma devreleri ve sayıcılar kurulur. Sonra bunlar bir soyutlama seviyesine taşınır: artık her biri işini yapan bir "kutu"dur. Toplayıcı bir blok, çıkarıcı başka bir blok olarak elde hazır durur; bu bloklar bir yapboz gibi birleştirilerek bir işlemci ortaya çıkar. Kitabın kapağındaki yapboz resmi de bunu anlatır (ekrandan, 00:15:00). Bu akış izlenerek önce tek çevrimli, sonra çok döngülü, sonra daha gelişmiş mikromimarili işlemciler tasarlanır. Çip tasarımı ve sayısal sistem tasarımı yarışmalarındaki konular da bu dersin kapsamına girer.

Kitabın bazı bölümleri (ör. 4. bölüm, 171-235. sayfalar) tek bir derste olabildiğince verimli anlatılmaya çalışılır, ama bazı kısımlar atlanabilir. Hoca, ileride bu alanda çalışmak isteyenlerin bölümleri baştan sona bir kez okumasının çok avantajlı olacağını söyledi.

Derste işlenecek ilk bölümün başlıkları (ekrandan, 00:20:00): karmaşıklığı yönetme sanatı; sayı sistemleri (ikilik, onaltılık, bit/bayt/nibble, toplama, işaretli sayılar, genişletme); lojik kapılar; lojik seviyeler; CMOS transistörler; transistör seviyesinde kapı tasarımı; güç tüketimi.

## 2. Karmaşıklığı Yönetme Sanatı

Kitabın ilk konusu "karmaşıklığı yönetme sanatı"dır (The Art of Managing Complexity). Hoca konuya lüks bir otomobille başladı. Lüks bir otomobilde her türlü işlem yapılabilir, ama bu bir mühendislik ürünüdür ve farklı disiplinlerden insanların birleşmesiyle ortaya çıkar: mekanik sistemler, elektronik sistemler ve üretimde yer alan bilgisayar mühendisleri. Soru şudur: bu kadar karmaşık bir ürünü ortaya çıkarmak için sistem tasarımı nasıl yapılmalı ki herkes anlayabilsin ve katkı sağlayabilsin?

Otomobil bir gömülü sistem olarak düşünüldüğünde içinde 100 civarında, çoğu zaman daha fazla mikroişlemci bulunur. Her birinin ayrı bir görevi vardır: biri camı açıp kapatır, biri farları yönetir, biri klimadan, biri hava yastığından sorumludur. Motor kontrolü gibi işler için daha performanslı işlemciler kullanılır. Yani büyük sistem en baştan alt parçalardan oluşur.

Otomobili olmayan biri için de durum farklı değildir: akıllı saat, akıllı yüzük, telefon gibi cihazlarla bir insanın hayatı boyunca karşılaştığı işlemci sayısı kolayca 20-30'u geçer. Hoca, mikroişlemci sayısının artık insan sayısının yaklaşık 20 katı ya da daha fazlası olduğunu söyledi. Şirketler tasarımları sürekli daha hızlı, daha az güç tüketen ve daha küçük hâle getirmeye çalışır. Bu yüzden sayısal tasarımın ve çip tasarımının nasıl çalıştığını anlamak önemlidir.

Hoca öğrencilere "çok karmaşık bir tasarım nasıl herkesin anlayabileceği seviyeye getirilir?" diye sordu ve cevabı üç kavram üzerinden verdi: soyutlama, disiplin ve üç "-lik".

## 3. Soyutlama

**Soru:** Soyutlama (abstraction) ne demektir? Sohbetten gelen cevaplardan biri "birçok farklı şekilde gerçeklenebilir" idi; hoca bunun anlamı karşılamadığını söyledi. Bir başka cevap "sistemi diğer parçalardan yalıtmak" idi. **Cevap:** Soyutlama, belirli bir seviyede kalıp işe yaramayacak ayrıntıları gizlemektir. Slayttaki tanımla: önemli olmadığında ayrıntıları gizlemek ("Hiding details when they aren't important") (ekrandan, 00:25:00).

Hocanın örneği: C'de program yazan biri, donanımın ne kadar belleği olduğunu ya da işlemcinin saat frekansını yazmaz ve bunlarla ilgilenmez. İşletim sistemi programcı adına bir soyutlama sağlar; programcı işletim sisteminin sunduğu fonksiyonları kullanarak işini yaptırır ve arka planda hangi donanım olursa olsun program çalışır.

Slayttaki soyutlama katmanları yukarıdan aşağıya şöyledir (ekrandan, 00:25:00):

| Katman | Örnek |
|---|---|
| Uygulama yazılımı | programlar ("hello world!") |
| İşletim sistemi | aygıt sürücüleri |
| Mimari | komutlar, yazmaçlar |
| Mikromimari | veri yolları, denetleyiciler |
| Lojik | toplayıcılar, bellekler |
| Dijital devreler | AND kapıları, NOT kapıları |
| Analog devreler | yükselteçler, filtreler |
| Aygıtlar | transistörler, diyotlar |
| Fizik | elektronlar |

Slaytta mimari, mikromimari, lojik ve dijital devreler katmanları "bu dersin odağı" olarak işaretlenmiştir.

Hoca katmanları aşağıdan yukarıya şöyle anlattı. En altta elektrik akımını oluşturan elektronların hareketi vardır. Elektronların akışıyla transistörler açık ya da kapalı devre olur. Transistörlerle analog devreler (yükselteçler, filtreler) kurulur ve belirli gerilim seviyeleri oluşur; örneğin 5 V lojik 1, 0 V lojik 0 anlamına gelebilir. Derste ise bir AND ya da OR kapısının girişine gelen değer için volt söylenmez, yalnız "lojik 0" ve "lojik 1" denir; soyutlama burada başlar. Ders kapsamında transistör ve elektron katmanlarına bakılmaz; kapılardan başlanır. Kapılar birleştirilerek doğruluk tablolarını gerçekleyen devreler, toplayıcılar, bellekler ve yazmaçlar elde edilir.

Bir toplayıcı kurulduktan sonra "+" işaretinin etrafına bir kare çizilir; bu bir inşa bloğudur ve artık alttaki ayrıntılardan soyutlanılmıştır. Toplayıcı, çıkarıcı ve çarpıcı blokları yan yana konur; "bu kod gelirse toplayıcıyı, şu kod gelirse çıkarıcıyı çalıştır" denir. Hangi birimin ne zaman çalışacağına mikromimari karar verir ve bunun için denetim sinyalleri üretir. Dersin bıraktığı yer komutlar ve yazmaçlardır; sanal bellek gibi işletim sistemleri dersine ait kavramlara da girilecektir.

## 4. Disiplin ve Üç "-lik": Hiyerarşi, Modülerlik, Düzenlilik

### 4.1 Disiplin

Disiplin, daha verimli çalışabilmek için tasarım seçeneklerini bilerek kısıtlamaktır. Örneğin gerilim değerleri aslında süreklidir, ama dijital tasarımda yalnız "lojik 0" ve "lojik 1" denir. Buna dijital disiplin denir: gerilim seviyeleriyle ve zamana bağlı sürekli fonksiyonlarla ilgilenilmez.

### 4.2 Hiyerarşi

Slaytta üç kavram listelenir: hiyerarşi, modülerlik ve düzenlilik (The Three -y's) (ekrandan, 00:30:00). **Soru:** Hiyerarşi deyince akla ne gelir? Sohbetten "nesneye yönelik tasarım" cevabı geldi. Hoca genel örnekler verdi: devlet yönetiminde en üstte bir yönetim yapısı, altında yetki alanları belirli il ve ilçe yöneticileri vardır. Üniversitede rektörlüğün altında rektör yardımcılıkları ve fakülteler, fakültelerin altında bölümler, bölümlerin altında öğretim üyeleri bulunur. Yapılacak işi daha küçük ve yönetilebilir parçalara bölmek proje yönetiminin de önemli bir parçasıdır. Bir sistem küçük modüllere bölünürse daha iyi tasarlanır ve modüller farklı kişilere yaptırılabilir.

### 4.3 Modülerlik

Modülerlik, her modülün iyi tanımlanmış bir fonksiyonu ve arayüzü olmasıdır. Hoca bir projeyi iş paketlerine ve alt görevlere bölme örneği verdi. Birinci alt modülü alan kişiye şu söylenir: girişine bir ses verildiğinde çıkışta bu sesin erkek mi kadın sesi mi olduğunu vermelidir. Girişin ve çıkışın ne olacağı arayüzdür; fonksiyon da bellidir. Bu modülün çıkışı bir sonraki modüle beslenir; o modül sesi analiz edip duygu durumunu inceler. Hoca bu örneği herkesin aklında canlansın diye yapay zekâ üzerinden verdiğini belirtti. Donanım tarafında da otomobildeki 100 mikroişlemcinin her birinin iyi tanımlanmış fonksiyonları ve belirli aralıklarda çıkışları vardır.

### 4.4 Düzenlilik

Düzenlilik (regularity), bir tasarımın tasarım içinde başka yerlerde yeniden kullanılabilmesidir. Ortalama alan bir kod hem sesin ortalamasını almak hem de başka türden bir verinin ortalamasını almak için kullanılabilir. Donanımda: iki 16 bitlik sayıyı toplayan bir toplayıcı hem program sayacını artırmak için hem de ALU içinde aritmetik amaçla kullanılabilir.

**Soru:** Bunların hepsini aynı anda sağlamak çok zor değil mi? **Cevap:** Hayır; bunların nasıl yapıldığı ders boyunca ayrıntılı görülecek, dersin içeriği de buna göre hazırlanmıştır.

### 4.5 Örnek: Model T Ford

Slayttaki örnek Ford'un Model T'sidir (ekrandan, 00:35:00): değiştirilebilir parçaların (interchangeable parts) ünlü erken örneğidir (1908). Önceki otomobillerin çoğu usta zanaatkârlarca elle yapılıyordu; hareketli montaj hattında seri üretim maliyeti büyük ölçüde düşürdü. Hoca, daha önceki otomobillerde parçaların yalnız üretici firma tarafından sağlanabildiğini ve değiştirilmesinin meşakkatli olduğunu, Model T'de ise değiştirilebilir parçalarla yedek parça bulmanın kolaylaştığını anlattı. Üç ilke bu modelde şöyle görülür:

- Hiyerarşi: otomobil şasi, tekerlekler, koltuklar, motor gibi ana parçalara ayrılır. Motor silindirler, egzoz ve karbüratörden oluşur; karbüratörün de kendi alt parçaları vardır.
- Modülerlik: her parçanın ne yapıp ne yapmayacağı bellidir. Örneğin yakıtı tutan bağlantı somunu (coupling nut) standart bir çapta üretilir, kolayca çıkarılır ve istenirse sonradan değiştirilebilir.
- Düzenlilik: değiştirilebilir parçalar sayesinde bir yerde kullanılan bir yapı başka bir yerde de kullanılabilir; aynı tasarım birkaç yerde aynı işi görür.

## 5. Dijital Soyutlama

Hoca, ilk dijital bilgisayarın aslında mekanik olarak tasarlandığını ve değerleri ayrık biçimde farklı çarklar üzerinde tuttuğu için "dijital" sayıldığını anlattı; tasarımcısının makineyi inşa edemeden öldüğünü söyledi. <!-- BELİRSİZ: bu kısmın slaytı karelerde yok; tasarımcının adı altyazıda geçmiyor. -->

> **Ek bilgi (derste anlatılmadı):** Bu tarif büyük olasılıkla Charles Babbage'ın 1800'lerde tasarladığı Analitik Makine'ye karşılık gelir. Harris & Harris'in birinci bölümünde bu makine "ilk dijital bilgisayar" olarak anılır.

Derste ayrık değerler, özellikle ikilik sistem kullanılır. 1 doğru (true) ya da yüksek gerilim, 0 yanlış (false) ya da düşük gerilim anlamına gelir. Aslında bunların arkasında belirli gerilim seviyeleri vardır: 0 toprak (ground) ya da referans gerilimi, yüksek gerilim besleme gerilimidir. Hem 3,3 V hem 5 V lojik 1 olarak kullanılabilir. Bu dersten itibaren gerilim seviyesinden soyutlanılır ve her şey 0 ile 1'den başlar; öncesi başka disiplinlerin işidir.

## 6. Sayı Sistemleri: Onluk, İkilik, Onaltılık

### 6.1 Onluk ve ikilik sayılar

Onluk sayılarda basamaklar sağdan sola $10^0, 10^1, 10^2, 10^3$ ağırlıklarına sahiptir (ekrandan, 00:40:00):

$$5374_{10} = 5\times10^3 + 3\times10^2 + 7\times10^1 + 4\times10^0$$

Slayttaki not: dijital sistemlerde "decimal" yalnız ondalık noktalı sayılar değil, her 10 tabanlı sayı demektir.

İkilik sayılarda ağırlıklar $2^0, 2^1, 2^2, 2^3$, yani 1, 2, 4, 8'dir. $1101_2$ örneği (ekrandan, 00:40:00):

$$1101_2 = 1\cdot8 + 1\cdot4 + 0\cdot2 + 1\cdot1 = 13_{10}$$

İkilik sayı `0b1101` biçiminde de yazılabilir; `0b` öneki sayının ikilik (binary) olduğunu gösterir. Hoca bu gösterimin sınavda da karşılaşılabileceğini söyledi.

> **Hocanın vurgusu:** `0b` ile başlayan sayı ikilik, `0x` ile başlayan sayı onaltılıktır; sınavda bu gösterimle soru gelebilir.

### 6.2 Onluktan ikiliğe dönüştürme

İki yöntem vardır:

- Sayıdan küçük ya da ona eşit en büyük ikinin kuvvetini bul, o basamağa 1 yaz, kuvveti çıkar ve kalanla devam et.
- Sayıyı sürekli ikiye böl, kalanları tersten yaz.

Hoca birinci yöntemle $53_{10}$'ü çözdü. Basamak değerleri 1, 2, 4, 8, 16, 32, 64, 128'dir. 64, 53'ten büyüktür; 32 küçüktür, bu yüzden 32 basamağına 1 yazılır. $53 - 32 = 21$; 21'den küçük en büyük kuvvet 16'dır, $21 - 16 = 5$; sonra 4 ve 1 işaretlenir.

$$53_{10} = 32 + 16 + 4 + 1 = 110101_2$$

### 6.3 Değer sayısı ve aralık

$N$ basamaklı onluk sayıyla $10^N$ farklı değer yazılır, aralık $[0, 10^N - 1]$'dir. Örneğin iki basamakla 00'dan 99'a kadar 100 değer yazılır. $N$ bitlik ikilik sayıyla $2^N$ değer yazılır, aralık $[0, 2^N - 1]$'dir. Hoca bunun işaretsiz sayılar için geçerli olduğunun altını çizdi. 2 bit için aralık 0-3'tür: 0, 1, 2, 3 olmak üzere 4 seviye.

> **Ders sonrası not:** Hoca bu örneği verirken "$n$'in 1 olduğunu düşünün" dedi; 0-3 aralığı ve 4 seviye $n = 2$ için geçerlidir.

### 6.4 Onaltılık sayılar

Onaltılık (hexadecimal) sistemde 10-15 değerleri A-F harfleriyle gösterilir. Her onaltılık basamak 4 bitle ifade edilir (ekrandan, 00:50:00):

| Hex | Onluk | İkilik | Hex | Onluk | İkilik |
|---|---|---|---|---|---|
| 0 | 0 | 0000 | 8 | 8 | 1000 |
| 1 | 1 | 0001 | 9 | 9 | 1001 |
| 2 | 2 | 0010 | A | 10 | 1010 |
| 3 | 3 | 0011 | B | 11 | 1011 |
| 4 | 4 | 0100 | C | 12 | 1100 |
| 5 | 5 | 0101 | D | 13 | 1101 |
| 6 | 6 | 0110 | E | 14 | 1110 |
| 7 | 7 | 0111 | F | 15 | 1111 |

Örneğin $1111_2 = F$; $1010_2 = 8 + 2 = 10 = A$. Hoca, adlandırmanın IBM tarafından 1963'te, çok bitli sistemleri daha kolay ifade etmek için geliştirildiğini söyledi; onaltılık gösterim derste sıkça kullanılacaktır.

**Örnek: $4AF_{16}$.** Aynı sayı `0x4AF` diye de yazılır; `x`, hexadecimal'den gelir. İkiliğe çevirirken en düşük anlamlı basamaktan başlanır: $F = 1111$, $A = 1010$, $4 = 0100$. Böylece:

$$4AF_{16} = 0100\;1010\;1111_2$$

Onluğa çevirirken basamak ağırlıkları $16^0, 16^1, 16^2$'dir; $F = 15$, $A = 10$:

$$4AF_{16} = 4\times16^2 + 10\times16^1 + 15\times16^0 = 1024 + 160 + 15 = 1199_{10}$$

(Son toplam ara adım olarak eklendi; derste ifade kurulup bırakıldı.)

> **Ders sonrası not:** Altyazıda 4'ün ikilik karşılığı "0, 0, 1, 0" diye geçiyor; doğrusu $0100$'dır ($0010 = 2$).

### 6.5 LSB, MSB, bayt

En sağdaki bit toplam değere en az katkıyı verdiği için en düşük anlamlı bit (least significant bit, LSB), en soldaki bit en çok katkıyı verdiği için en yüksek anlamlı bit (most significant bit, MSB) adını alır. İki onaltılık basamak (her biri 4 bit, yani bir nibble) bir arada 8 bit, yani 1 bayt eder. Bu yüzden baytlar için de en düşük anlamlı bayt (least significant byte) ve en yüksek anlamlı bayt (most significant byte) tanımlanır. Derste çoğunlukla onaltılık gösterim kullanılacaktır.

## 7. İkinin Büyük Kuvvetleri

İkinin kuvvetleri, kaç farklı değer yazılabileceğini gösterdiği için önemlidir: 1 bitle 2 değer (0 ve 1), 2 bitle 4 değer yazılır ve bu sayı her bitte iki katına çıkar. Büyük üslerde değeri kafada tutmak zorlaştığı için şu tablo ezberlenmelidir (ekrandan, 00:45:00):

| İkinin kuvveti | Ön ek | Yaklaşık onluk değer |
|---|---|---|
| $2^{10}$ | 1 kilo | $\approx 10^3$ (1024) |
| $2^{20}$ | 1 mega | $\approx 10^6$ (1.048.576) |
| $2^{30}$ | 1 giga | $\approx 10^9$ (1.073.741.824) |
| $2^{40}$ | 1 tera | $\approx 10^{12}$ |
| $2^{50}$ | 1 peta | $\approx 10^{15}$ |
| $2^{60}$ | 1 eksa | $\approx 10^{18}$ |

> **Hocanın vurgusu:** Bu derste 1 kilobayt $2^{10}$ bayt, 1 megabayt $2^{20}$ bayt demektir; fizikteki gibi $10^3$, $10^6$ kullanılmaz. Küçük bir bilgi olduğu için unutulursa sınavlarda puan kaybettirebilir.

Tahmin yöntemi: ikinin kuvvetleri tek tek çarpılmaz, üs $2^{10}$'luk gruplara bölünür (ekrandan, 00:55:00).

- $2^{24} = 2^4 \cdot 2^{20} = 16$ mega. Her biri bir bitse 16 megabitlik bilgi demektir.
- $2^{32} = 2^2 \cdot 2^{30} = 4$ giga.

Hoca buradan bir ilişki kurdu: 32 bitlik adreslemeli bilgisayarlarda takılabilecek en büyük bellek 4 GB'tı; 64 bitlik adreslemeyle çok daha yüksek bellek miktarlarına çıkılabilmektedir.

## 8. İkilik Toplama, Elde ve Taşma

Onluk toplamada olduğu gibi ikilik toplamada da elde (carry) oluşur ve tasarlanacak toplayıcılarda bu "carry biti" olarak geçecektir. $1 + 1 = 2$'dir, ama 2'nin ikilik karşılığı $10$'dur: o basamağa 0 yazılır, 1 sonraki basamağa taşınır. $1 + 1 + 1 = 3 = 11_2$: basamağa 1 yazılır, 1 elde taşınır.

**Örnek 1:** $1001 + 0101$ (ekrandan, 01:15:00).

```text
   1        (elde)
   1001     (9)
 + 0101     (5)
 ------
   1110     (14)
```

En sağdaki basamakta $1 + 1 = 0$, elde 1. İkinci basamakta $0 + 0 + 1 = 1$, elde yok. Üçüncü basamakta $0 + 1 = 1$, dördüncüde $1 + 0 = 1$. Sonuç $1110_2 = 14_{10}$; onluk tabanda toplandığında da $9 + 5 = 14$ çıkar.

**Örnek 2:** $1011 + 0110$ (ekrandan, 01:15:00).

```text
   1011     (11)
 + 0110     (6)
 ------
  10001     (17)
```

$1 + 0 = 1$; $1 + 1 = 0$ elde 1; $0 + 1 + 1 = 0$ elde 1; $1 + 0 + 1 = 0$ elde 1. Elde, beşinci bir bit olarak çıkar.

**Soru:** İki tane 4 bitlik sayı toplandığında 5 bitlik bir sonuç olabilir mi? **Cevap:** Sonuç da 4 bitlik olmak zorundadır; 4 bit içinde kalan kısım sonuçtur, dışarı taşan bit taşma (overflow) bitidir ve toplamın aralık dışına çıktığını gösterir. 4 bitle yazılabilecek aralık $[0, 2^4 - 1] = [0, 15]$'tir; $11 + 6 = 17$ bu aralığa sığmaz.

## 9. İşaretli Sayılar

İşaretli sayıları yazmanın iki yolu vardır: işaret-büyüklük (sign/magnitude) ve ikiye tümleyen (two's complement).

### 9.1 İşaret-büyüklük gösterimi

$N$ bitlik sayıda en soldaki bit (MSB) işaret bitidir, kalan $N-1$ bit büyüklüktür (ekrandan, 01:20:00). İşaret biti 0 ise sayı pozitif, 1 ise negatiftir:

$$A = (-1)^{a_{N-1}} \sum_{i=0}^{N-2} a_i 2^i$$

Hoca tahtada $1\,|\,001$ örneğini çözdü: büyüklük kısmı $001 = 1$, işaret biti 1 olduğu için sayı $-1$'dir.

**Örnek: 4 bitte $\pm 6$.** 6 için 3 bit yeterlidir: $110$. $+6$ için başa 0, $-6$ için başa 1 konur:

$$+6 = 0110, \qquad -6 = 1110$$

**Soru:** $N$ bitlik işaret-büyüklük sayısının aralığı nedir? 4 bit için söyleyelim. Bir öğrenci önce "$-8$ ile 7 arası" dedi, sonra "$-7$ ile 7 arası" diye düzeltti. **Cevap:** Büyüklük bitleri en fazla $111 = 7$'dir; işaret 0 iken $+7$, 1 iken $-7$ elde edilir. Aralık $[-7, 7]$, genel olarak $[-(2^{N-1}-1),\; 2^{N-1}-1]$'dir.

**Soru:** $1000$ ve $0000$ hangi değerlere karşılık gelir? **Cevap:** $-0$ ve $+0$; yani sıfır iki farklı bit dizisiyle gösterilir ve bir gösterim boşa harcanır.

İşaret-büyüklüğün iki dezavantajı vardır:

- Sıfırın iki gösterimi vardır.
- Toplama her zaman doğru sonuç vermez: $-6 + 6$ için $1110 + 0110 = 10100$ çıkar; 0 olması gerekirken anlamsız bir sayıdır (ekrandan, 01:20:00).

Bu yüzden işaret-büyüklük, çok özel tasarımlar dışında kullanılmaz.

### 9.2 İkiye tümleyen gösterimi

Derste hep kullanılacak gösterim ikiye tümleyendir: toplama çalışır ve sıfırın tek gösterimi vardır. MSB'nin ağırlığı $-2^{N-1}$'dir (ekrandan, 01:25:00):

$$A = a_{N-1}\left(-2^{N-1}\right) + \sum_{i=0}^{N-2} a_i 2^i$$

MSB yine işareti gösterir (1 negatif, 0 pozitif). Hoca hesap için pratik bir algoritma verdi: bir sayının ikiye tümleyenini bulmak için önce bire tümleyenini al (her biti ters çevir), sonra 1 ekle.

Değer okuma: MSB 0 ise hiçbir işlem yapılmaz, sayı doğrudan okunur; $0111 = +7$ en büyük pozitif 4 bitlik sayıdır. MSB 1 ise sayı negatiftir; bitler ters çevrilip 1 eklenerek büyüklük bulunur.

**Örnek: $1111$.** MSB 1, sayı negatif. Bire tümleyen $0000$, 1 eklenince $0001$. Demek ki $1111 = -1$.

Pozitif sayıların gösterimi işaretsiz gösterimle aynıdır; fark yalnız negatif sayılardadır.

### 9.3 İkiye tümleyende toplama

**Örnek: $6 + (-6)$** (ekrandan, 01:30:00). Toplanacak sayılar $0110$ ve $1010$'dur. İşaretsiz okunsaydı bunlar 6 ve 10 olurdu ve toplam 16 çıkmalıydı; ama ikiye tümleyende yorumlamak gerekir. $0110$'ın MSB'si 0, değeri 6. $1010$'un MSB'si 1: bitler ters çevrilince $0101$, 1 eklenince $0110 = 6$, yani $1010 = -6$. Toplam 0 olmalıdır:

```text
   0110     (+6)
 + 1010     (-6)
 ------
  10000
```

$0 + 0 = 0$; ardından üç basamakta $1 + 1 = 0$, elde 1. Dışarı taşan bit dikkate alınmaz; 4 bitlik sonuç $0000$, yani 0'dır. Çıkarma da aynı şekilde ikiye tümleyenle yapılabilir (çıkarılan sayının işareti ters çevrilip toplanır).

### 9.4 Üç gösterimin özeti

| Gösterim | $N$ bit aralığı | 4 bit aralığı | Sıfır |
|---|---|---|---|
| İşaretsiz | $[0, 2^N - 1]$ | $[0, 15]$ | tek |
| İşaret-büyüklük | $[-(2^{N-1}-1), 2^{N-1}-1]$ | $[-7, 7]$ | iki gösterim |
| İkiye tümleyen | $[-2^{N-1}, 2^{N-1}-1]$ | $[-8, 7]$ | tek |

İkiye tümleyen, işaret-büyüklüğe göre bir seviyeyi fazladan gösterir.

## 10. Sıfırla ve İşaretle Genişletme

Bir sayıyı, değerini koruyarak daha fazla bitle yazmak gerekebilir; örneğin 4 bitlik bir değer, 6 bit girişli bir modüle verilecekse.

**Sıfırla genişletme (zero extension)** işaretsiz sayılar içindir: istenen bit sayısına kadar sola 0 eklenir. $0011$ işaretsiz olarak 3'tür; 6 bitle $000011$ yazılır ve değer yine 3'tür.

**İşaretle genişletme (sign extension)** ikiye tümleyen sayılar içindir: MSB ne ise sola o kopyalanır. $1001$ 4 bitlik sayısı 5 bite $11001$ olarak genişletilir; ikisi de ikiye tümleyende $-7$'dir. MSB kopyalanmasaydı ($01001$) sayının işareti kaybolurdu. MSB 0 olan bir sayı (ör. $0011$) 0 ile, MSB 1 olan bir sayı 1 ile genişletilir; böylece istenen bit sayısına kadar aynı değer korunur.

> **Ek bilgi (derste anlatılmadı):** Karelerdeki slayt küçük resminde, negatif bir sayıya sıfırla genişletme uygulandığında değerin bozulduğunu gösteren bir örnek görülüyor: $1011$ ($-5$) sıfırla genişletilince $00001011 = 11$ olur. Bu yüzden ikiye tümleyen sayılarda işaretle genişletme kullanılmalıdır.

## 11. Lojik Kapılar

### 11.1 Kapı türleri

Lojik kapılar transistörlerin belirli biçimlerde birleştirilmesiyle oluşur; iç yapıları lojik devreler dersinde gösterilir. Slayttaki sınıflandırma (ekrandan, 01:35:00):

- Lojik fonksiyonlar: tersleme (NOT), AND, OR, NAND, NOR vb.
- Tek girişli: NOT, tampon (buffer)
- İki girişli: AND, OR, XOR, NAND, NOR, XNOR
- Çok girişli

Bir kapının davranışı doğruluk tablosuyla verilir: girişlerin bütün kombinasyonları tablonun soluna, çıkış en sağa yazılır.

**NOT kapısı:** $A = 0$ ise çıkış 1, $A = 1$ ise çıkış 0; $Y = \bar A$. Çıkıştaki küçük yuvarlak tersleme demektir ve inşa bloklarının içinde de sık kullanılır. Yuvarlak olmadan aynı sembol tampondur (buffer): çıkış girişe eşittir.

**AND ve OR:** AND'de iki giriş de 1 iken çıkış 1, diğer durumlarda 0'dır; $Y = AB$. OR'da girişlerden biri 1 ise çıkış 1'dir; $Y = A + B$. Hoca, kapı sembolünün kendisinin de bir soyutlama olduğunu vurguladı: sembolün içinde transistörler vardır, ama gösterilmez. Önemli olan modülün çalışma biçimidir; bu modül sayıcıda ya da işlemci tasarımında kullanılabilir.

### 11.2 Yayılma gecikmesi

Kapıya lojik seviyeler (ör. 5 V) verildiğinde çıkış çok hızlı oluşur, ama anlık değildir; bu gecikmeye yayılma gecikmesi (propagation delay) denir. Bir kapının çıkışı başka bir kapıya, onun çıkışı başka bir kapıya bağlanıyorsa, girişten nihai sonuca kadarki süre yaklaşık olarak geçilen kapı sayısı çarpı kapı gecikmesi kadardır. Tasarımda bu akılda tutulmalıdır.

### 11.3 XOR, NAND, NOR, XNOR

Slayttaki iki girişli kapılar ve doğruluk tabloları (ekrandan, 01:40:00):

| A | B | XOR $A \oplus B$ | NAND $\overline{AB}$ | NOR $\overline{A+B}$ | XNOR $\overline{A \oplus B}$ |
|---|---|---|---|---|---|
| 0 | 0 | 0 | 1 | 1 | 1 |
| 0 | 1 | 1 | 1 | 0 | 0 |
| 1 | 0 | 1 | 1 | 0 | 0 |
| 1 | 1 | 0 | 0 | 0 | 1 |

- XOR, daire içinde artı sembolüyle gösterilir: bitler farklıysa 1, aynıysa 0.
- NAND (NOT AND), AND çıkışının tersidir: 00 girişinde AND 0 verirken NAND 1, 11 girişinde AND 1 verirken NAND 0 verir.
- NOR (NOT OR), OR çıkışının tersidir.
- XNOR, XOR'un terslenmiş hâlidir. Tersleme içeren bütün kapıların sembolünün sonunda NOT kapısındaki yuvarlak bulunur; yuvarlak olmasaydı sembol XOR olurdu.

### 11.4 Çok girişli kapılar

Hoca öğrencilere NOR3 ve AND3 kapılarının doğruluk tablosunu birlikte oluşturmayı önerdi (ekrandan, 01:45:00). Tablonun satırları ikilik sırada yazılır.

**Soru:** NOR3'te 000 dışındaki satırların hepsi 0 mı olur? **Cevap:** Evet. Üç girişli OR, girişlerden herhangi biri 1 olunca 1 verir; NOR bunun tersidir. Örneğin 001 satırında $0 + 0 + 1 = 1$, tersi 0'dır. 111 satırında da OR 1, NOR 0'dır. Üç girişli kapı iki girişli kapılarla kademeli düşünülebilir: $\overline{A+B+C}$ için önce $A$ ile $B$ OR'lanır, sonra sonuç $C$ ile OR'lanır, en sonda terslenir. Böylece $Y = \overline{A+B+C}$ yalnız 000 satırında 1'dir.

AND3 için $Y = ABC$: yalnız üç girişin de 1 olduğu 111 satırında çıkış 1'dir.

**Üç girişli XOR.** Hoca $Y = A \oplus B \oplus C$ için tabloyu tahtada öğrencilerle birlikte doldurdu. Önce iki girişli XOR hatırlatıldı (farklıysa 1, aynıysa 0); sonra iki girişin XOR'u üçüncü girişle XOR'landı. Örneğin 000: $0 \oplus 0 = 0$, $0 \oplus 0 = 0$.

| A | B | C | NOR3 | AND3 | XOR3 |
|---|---|---|---|---|---|
| 0 | 0 | 0 | 1 | 0 | 0 |
| 0 | 0 | 1 | 0 | 0 | 1 |
| 0 | 1 | 0 | 0 | 0 | 1 |
| 0 | 1 | 1 | 0 | 0 | 0 |
| 1 | 0 | 0 | 0 | 0 | 1 |
| 1 | 0 | 1 | 0 | 0 | 0 |
| 1 | 1 | 0 | 0 | 0 | 0 |
| 1 | 1 | 1 | 0 | 1 | 1 |

Slayttaki not: çok girişli XOR tek eşlik (odd parity) fonksiyonudur. Girişlerdeki 1'lerin sayısı tekse çıkış 1, çiftse 0'dır. Örneğin 111'de üç tane 1 vardır (tek), çıkış 1; 011'de iki tane 1 vardır (çift), çıkış 0. Bu sistem çoğunlukla bir güvenlik (eşlik) biti üretmek için kullanılır: devrede bitlerin tek mi çift mi olduğu tek bir kapıyla anlaşılabilir.

## 12. NAND ve NOR ile Tam Küme

Dijital tasarımda NAND ve NOR kapılarının önemli bir yeri vardır, çünkü yalnız NAND kullanarak NOT, AND ve OR kapılarının hepsi yapılabilir (ekrandan, 01:50:00).

Normalde elde AND ve NOT varsa OR gerçeklenebilir; elde OR ve NOT varsa AND gerçeklenebilir. Bu De Morgan kuralına dayanır:

$$(X + Y)' = X' \cdot Y'$$

Yani OR ile ifade edilen bir şey araya NOT kapıları konarak AND ile ifade edilebilir. Ama yalnız AND ya da yalnız OR ile her fonksiyon yazılamaz. NAND ise tek başına bir tam küme (complete set) oluşturur: her lojik ifade yalnız NAND ile yazılabilir. NOR da tek başına tam kümedir.

Hoca önce NAND'in doğruluk tablosunu hatırlattı: $X, Y = 00, 01, 10$ için $Z = 1$, $11$ için $Z = 0$.

**NOT kapısını yalnız NAND ile gerçekleyin.** Bir öğrenci "aynı girişi iki kez bağlayalım" dedi. NAND'in iki girişine de $X$ verilirse: $X = 0$ iken girişler $00$, çıkış 1; $X = 1$ iken girişler $11$, çıkış 0. Çıkış $\overline{X \cdot X} = \bar X$ olur.

**AND kapısını yalnız NAND ile gerçekleyin.** Bir öğrenci "önce NAND alıp sonra NOT alırız" dedi. $A$ ve $B$ bir NAND'e girer, çıkışta $\overline{AB}$ oluşur. Bu çıkış, NAND ile yapılmış bir NOT kapısına verilir; değilin değili birbirini götürür ve $AB$ elde edilir.

**OR kapısını yalnız NAND ile gerçekleyin.** De Morgan ile:

$$A + B = \overline{\bar A \cdot \bar B}$$

$A$ ve $B$, NOT olarak bağlanmış iki ayrı NAND'den geçirilerek $\bar A$ ve $\bar B$ elde edilir. Bu ikisi üçüncü bir NAND'e girer; NAND bunları AND'leyip tersler ve $A + B$ üretir.

Hoca, CMOS teknolojisinde AND ve OR gibi kapıların çoğunlukla ayrıca üretilmediğini, çünkü her şeyin NAND ile elde edilebildiğini söyledi. Ayrıca CMOS NAND ve NOR kapılarının yalnız seviye değiştiğinde enerji harcadığını, bu yüzden enerji verimliliğinin yüksek olduğunu ekledi; bunun kitapta yazmadığını belirtti.

> **Ders sonrası not:** CMOS'ta yalnız geçişlerde (seviye değişiminde) dinamik güç harcanması NAND ve NOR'a özgü değildir; bütün statik CMOS kapıları için büyük olasılıkla geçerlidir. NAND ve NOR'un tercih edilmesinin asıl nedeni, standart CMOS'ta AND ve OR'dan daha az transistörle (AND = NAND + NOT) kurulabilmeleridir.

## 13. Gerçekleme: FPGA ve SystemVerilog

### 13.1 Doğruluk tablosundan ürüne

Bir tasarım işi çoğu zaman doğruluk tablosu olarak verilir: girişler bir tarafta, çıkışlar diğer taraftadır. Tablodan mintermler ya da maxtermlerle lojik ifade yazılır. İfade Karnaugh haritasına konur, benzer terimler gruplanarak daha basit bir ifadeye indirgenir. Son adım bunu bir ürün olarak gerçeklemektir: ifade HDL ile (Verilog/SystemVerilog) kodlanır ve bir FPGA'ya gömülür.

### 13.2 FPGA

FPGA, içinde genel amaçlı kapı dizileri bulunan çok büyük bir yongadır; yazılan kod bu kapıları birbirine uygun biçimde bağlar ve lojik ifade gerçeklenmiş olur. Hoca bunu bir arama motorundaki FPGA görselleri üzerinden gösterdi (ekrandan, 01:55:00).

**Soru (hocanın yönelttiği):** "Bu işleri mikroişlemciyle de yaparım" denebilir mi? **Cevap:** Mikroişlemci her komut için komutu okuma, karşılığını bulma, lojik amaçlarla işleme ve sonucu yerine yazma gibi bir dizi adımı yapmak zorundadır. FPGA'da ise tasarım kapı dizilerinin arka arkaya bağlanmasıyla kurulmuştur; girişe bir değer verildiğinde çıkış yalnız devrenin gecikmesi kadar sonra elde edilir. Bu yüzden FPGA çok hızlı çalışması gereken uygulamalarda, özellikle savunma sanayiinde kullanılır; hoca, kendi içinde belirli bir çevrim olan GPU'nun bile bu hızlara erişemediğini söyledi. Dönem boyunca tasarımlar FPGA kodları üzerinden yapılacaktır.

> **Ders sonrası not:** Hoca çıkışın "sadece bir kapı gecikmesi kadar" sonra elde edildiğini söyledi; doğrusu, çıkış girişten çıkışa giden yoldaki bütün elemanların gecikmelerinin toplamı (en uzun yolun gecikmesi) kadar sonra kararlı hâle gelir.

### 13.3 SystemVerilog ile kapı örnekleme

FPGA için kodlamanın iki yolu vardır, biri Verilog'dur; SystemVerilog da bunlardan biridir. Kod normal bir programlama dili gibi yazılır, ama belirli kurallara uyulması gerekir; sonra elde edilen lojik fonksiyon hızla FPGA'da çalışacak hâle getirilir. Bu dillerle lojik kapılar kullanılarak bellek birimleri, aritmetik lojik birim, hatta bütün bir mikroişlemci tasarlanabilir.

Hazır kapılar isim verilerek örneklenir. Slayttaki `gates` modülünde (ekrandan, 01:45:00, slayt küçük resmi) hoca ilk iki satırı anlattı:

```systemverilog
not g1(y1, a);     // g1 adlı NOT kapısı: çıkış y1, giriş a
and g2(y2, a, b);  // g2 adlı AND kapısı: çıkış y2, girişler a ve b
```

<!-- BELİRSİZ: modülün diğer satırları ve port listesi yalnız küçük slayt resminde görünüyor, okunaklı değil. -->

Kapıya `g1` adını tasarımcı verir; kabaca bir nesne üretilmiş olur. Önce çıkış, sonra girişler yazılır. Bütün kapılar konduktan sonra modül tek bir kutu gibi çizilebilir ve "bu benim gates modülüm" denerek başka bir yerde kullanılabilir; bu da bir soyutlamadır.

Hiyerarşi de böyle kurulur: iki tane 2 bitlik toplayıcıdan 4 bitlik, iki tane 4 bitlikten 8 bitlik, iki tane 8 bitlikten 16 bitlik bir toplayıcı yapılabilir. Aynı tasarım birden fazla kez kullanılarak hiyerarşik mimariler oluşturulur; küçük bellek blokları da benzer biçimde büyük bir bellek tasarımına ölçeklenebilir.

## 14. Moore Yasası

Moore yasası 1965'te ortaya atılmıştır (ekrandan, 02:00:00). Gordon Moore, 1968'de Robert Noyce ile birlikte Intel'i kurmuştur. Yasaya göre bir bilgisayar yongasındaki transistör sayısı her yıl iki katına çıkar (1965'teki gözlem); 1975'ten beri transistör sayısı her iki yılda bir iki katına çıkmıştır. Bunun sonucunda transistörler hem hızlanır hem daha az güç tüketir.

Hoca, slayttaki grafikte 8080, 8086, Pentium, Core 2 Duo gibi Intel işlemcilerinde transistör sayısının gerçekten hep iki katına, bazen daha fazlasına çıktığını gösterdi. Bu eğilim tasarımların çok daha küçük alanlara sığdırılabilmesiyle sürüyor; hoca örnek olarak "10 nanometre" üretim süreçlerinden söz etti. Bu hem enerji verimliliği hem performans açısından iyidir.

> **Ek bilgi (derste anlatılmadı):** "10 nm" gibi süreç adları günümüzde transistörün gerçek fiziksel boyutunu doğrudan göstermez; büyük olasılıkla bir teknoloji kuşağının ticari adıdır. Yine de daha küçük süreç, birim alana daha çok transistör demektir.

Öte yandan işlemcilerdeki bu gelişmeye karşın bellek ve depolama birimlerinde (disk, SSD vb.) hızlanma çok daha sınırlı kalmıştır; bu konu derste ileride ele alınacaktır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:40:00; derste sözlü, 00:41:33): $1101_2$ sayısının onluk karşılığı nedir?

> **Çözüm:** $1\cdot8 + 1\cdot4 + 0\cdot2 + 1\cdot1 = 13_{10}$.

**Soru 2** (derste sözlü, 00:45:14): Ekrandaki ikilik sayının onluk karşılığı nedir? <!-- BELİRSİZ: sayı karelerde görünmüyor; anlatımdan 5 bitlik ve 16, 2, 1 basamakları 1 olan bir sayı olduğu anlaşılıyor, yani 10011. Altyazıda toplam "10" diye geçiyor, büyük olasılıkla "19" Whisper hatası. -->

> **Çözüm:** Basamaklar $2^4, \dots, 2^0$. 16, 2 ve 1 basamaklarında 1 var: $10011_2 = 16 + 2 + 1 = 19_{10}$.

**Soru 3** (derste sözlü, 00:46:23): $53_{10}$ sayısını ikiliğe çevirin.

> **Çözüm:** $53 - 32 = 21$, $21 - 16 = 5$, $5 - 4 = 1$, $1 - 1 = 0$. 32, 16, 4, 1 basamakları 1: $110101_2$.

**Soru 4** (derste sözlü, 00:51:30): $4AF_{16}$ sayısını ikiliğe ve onluğa çevirin.

> **Çözüm:** $4 = 0100$, $A = 1010$, $F = 1111$; $4AF_{16} = 010010101111_2$. Onluk: $4\cdot256 + 10\cdot16 + 15 = 1199_{10}$.

**Soru 5** (ekrandan, 00:55:00): $2^{24}$'ün değeri nedir? 32 bitlik bir tamsayı değişkeni ne kadar büyük bir değer gösterebilir?

> **Çözüm:** $2^{24} = 2^4 \cdot 2^{20} = 16$ mega ($16.777.216$). $2^{32} = 2^2 \cdot 2^{30} = 4$ giga ($4.294.967.296$) farklı değer.

**Soru 6** (ekrandan, 01:15:00): Şu 4 bitlik ikilik sayıları toplayın: (a) $1001 + 0101$, (b) $1011 + 0110$.

> **Çözüm:** (a) $1110$ ($9 + 5 = 14$). (b) $1\,0001$; 4 bitlik sonuç $0001$ ve taşma var ($11 + 6 = 17 > 15$).

**Soru 7** (ekrandan, 01:20:00): 4 bitlik işaret-büyüklük gösterimiyle $\pm 6$'yı yazın. $N$ bitlik işaret-büyüklük sayısının aralığı nedir?

> **Çözüm:** $+6 = 0110$, $-6 = 1110$. Aralık $[-(2^{N-1}-1), 2^{N-1}-1]$; 4 bit için $[-7, 7]$.

**Soru 8** (derste sözlü, 01:26:13): İkiye tümleyende $1111$ hangi değeri gösterir?

> **Çözüm:** MSB 1, sayı negatif. Ters çevir: $0000$; 1 ekle: $0001$. Değer $-1$.

**Soru 9** (derste sözlü, 01:27:26): 3 değerinin ikiye tümleyen gösterimindeki karşılığı nedir (3'ün işaretini ters çevirin, $3_{10} = 0011_2$)? Hoca pozitif sayıların gösteriminin değişmediğini ve negatif sayılarda yöntemin bire tümleyen artı 1 olduğunu söyledi; sayısal sonuç söylenmedi.

> **Çözüm (derste verilmedi):** $0011 \rightarrow 1100 \rightarrow 1100 + 1 = 1101$. Yani $-3 = 1101_2$ (python ile doğrulandı).

**Soru 10** (ekrandan, 01:30:00): İkiye tümleyen sayılarla (a) $6 + (-6)$, (b) $-2 + 3$ işlemlerini yapın.

> **Çözüm:** (a) $0110 + 1010 = 1\,0000$; taşan bit atılınca $0000 = 0$ (derste çözüldü).

> **Çözüm (derste verilmedi):** (b) $-2 = 1110$, $3 = 0011$; $1110 + 0011 = 1\,0001$, taşan bit atılınca $0001 = 1$.

**Soru 11** (ekrandan, 01:45:00): NOR3 ($Y = \overline{A+B+C}$) ve AND3 ($Y = ABC$) kapılarının doğruluk tablosunu oluşturun. Üç girişli XOR'un çıkışı nedir?

> **Çözüm:** NOR3 yalnız 000'da 1; AND3 yalnız 111'de 1. XOR3 çıkış sütunu (000'dan 111'e): 0, 1, 1, 0, 1, 0, 0, 1; girişlerdeki 1 sayısı tekse 1 (tek eşlik). Tablo için 11.4. bölüme bakın.

**Soru 12** (ekrandan, 01:50:00): NOT, AND ve OR kapılarını yalnız NAND kullanarak gerçekleyin.

> **Çözüm:** NOT: $\overline{XX} = \bar X$ (iki giriş birleştirilir). AND: $\overline{\overline{AB}}$ (NAND'in arkasına NAND'den NOT). OR: $\overline{\bar A \bar B} = A + B$ (girişler NAND ile terslenip bir NAND'e verilir).

## Dersin Toparlaması

Bu giriş dersinde dersin genel çerçevesi kuruldu: kapılardan başlayıp inşa bloklarıyla bir işlemciye ulaşmak. Karmaşık sistemleri yönetmenin araçları olarak soyutlama, disiplin ve hiyerarşi, modülerlik, düzenlilik ilkeleri otomobil ve Model T örnekleriyle anlatıldı. Ardından dijital soyutlamanın temeli olan sayı sistemleri gözden geçirildi: ikilik ve onaltılık gösterim, ikinin büyük kuvvetleri, ikilik toplama, elde ve taşma, işaret-büyüklük ile ikiye tümleyen gösterimlerinin karşılaştırması ve sıfırla ya da işaretle genişletme. Son bölümde temel ve çok girişli lojik kapılar, yayılma gecikmesi, NAND ve NOR'un tam küme olması, FPGA ile HDL'nin rolü ve Moore yasası ele alındı.

Bir sonraki derste kombinasyonel mantık tasarımına geçilecektir. Hoca, Boole cebrinin dağılma ve değişme özellikleri, De Morgan kuralı gibi temel kuralların ders boyunca kullanılacağını, Karnaugh haritalarının ise çok fazla ayrıntıya girilmeden geçileceği için önceden gözden geçirilmesini önerdi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
