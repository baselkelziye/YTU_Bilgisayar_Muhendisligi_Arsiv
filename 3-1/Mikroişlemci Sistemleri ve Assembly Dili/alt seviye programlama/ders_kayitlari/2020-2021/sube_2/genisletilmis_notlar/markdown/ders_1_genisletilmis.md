# Ders 1 Genişletilmiş Notu: Assembly Diline Giriş, Sayı Sistemleri ve 8086 Mimarisi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Amacı: Programlar Alt Tarafta Nasıl Çalışır?
- 2. Assembly Dilinin Programlama Dilleri Arasındaki Yeri
- 3. Assembly Dili Hakkında Yanlışlar
- 4. Assembly Dili Hakkında Doğrular
- 5. Sayı Sistemleri ve İkilik Düzen
- 6. İkilik Toplama
- 7. İkilik Çıkarma ve İkiye Tümleyen
- 8. İşaretli ve İşaretsiz Sayılar
- 9. Sekizlik ve On Altılık Sayı Düzeni
- 10. Sistem Organizasyonu: Von Neumann Mimarisi ve Yollar
- 11. Yol (Bus) Çeşitleri
- 12. 80x86 Ailesi İşlemciler
- 13. 8086 İşlemcinin İç Yapısı
- 14. Bellek, Segment ve Fiziksel Adres Hesabı
- 15. Bellek Hiyerarşisi Piramidi
- Örnek Sorular

## 1. Dersin Amacı: Programlar Alt Tarafta Nasıl Çalışır?

Bu derste bütün programlama dillerinin alt tarafta nasıl çalıştığı anlaşılmaya çalışılır. C'de yazılan bir program önce Assembly diline dönüştürülür; Java'da ya da Python'da yazılsa bile sonunda işlemcinin anlayacağı alt seviye koda iner. Alt seviye programlama dersinde bu katman, yani Assembly dili öğrenilir.

Hoca, dersin önceki programlama derslerinden farklı olarak "programlama bilgisi"nden çok algoritma tasarlama yetisi istediğini söyledi. Üst seviyede işler daha pratik yapılırken alt seviyede daha hızlı ve verimli çalışan kod yazılabilir. Ders dinlemeden ve soru sormadan kavranabilecek bir ders değildir; anlaşılmayan en küçük noktanın sorulması beklenir.

> **Ders sonrası not:** Hoca "bilgisayar yalnız Assembly dilinden anlar" dedi. İşlemcinin doğrudan çalıştırdığı aslında makine kodudur; Assembly bu kodun sembolik karşılığıdır. Hoca ilerleyen dakikalarda bunu zaten bu şekilde anlattı (bkz. Bölüm 2). Java ve Python gibi dillerin çalışma yolu da büyük olasılıkla doğrudan Assembly'ye çevrilmek değil, ara kod ve yorumlayıcı/sanal makine üzerinden işlemciye ulaşmaktır; hoca burada genel fikri vurguladı.

## 2. Assembly Dilinin Programlama Dilleri Arasındaki Yeri

Assembly bir programlama dilidir, ama diğer dillerle karşılaştırıldığında özel bir konumu vardır: **diller arasında donanıma en yakın dil Assembly'dir.** Burada donanım; işlemci, bellek (RAM) ve çevre birimlerinden gelen (in) ve giden (out) verilerin denetimi demektir.

Dilleri alttan üste şöyle sıralayabiliriz:

- **Makine kodu:** 1 ve 0'lardan oluşan object kod. Hangi dil kullanılırsa kullanılsın, makine sonunda 1 ve 0'ları çalıştırır.
- **Assembly dili:** Makine kodlarının sembolikleştirilmiş hâli. Örneğin `10001` gibi beş bitlik bir makine kodunun Assembly'de bir komut karşılığı olabilir. Komut kümesi (instruction set) incelendiğinde hangi makine koduna hangi sembolik komutun geldiği görülür. Yani Assembly yazarken aslında 1 ve 0 yazarız; yalnız bunların sembolik hâlini kullanırız.
- **C:** Derlendiğinde Assembly'ye dönüştürülür, sonra makine kodu çalıştırılır. C ile hem uygulama hem sistem yazılımı yazılabilir.
- **Python, Java, Pascal gibi diller:** Daha çok uygulama yazılımına yöneliktir.
- **Grafik dilleri:** Bilgisayar grafiği ve oyun gibi tamamen uygulama yazılımına yönelik diller; sistem yazılımından uzaktır.

Hoca sembolikleştirmeyi bir benzetmeyle açıkladı: Bir web sitesine tarayıcıya IP adresini (örneğin `142.17.45.57` gibi bir sayı dizisini) yazarak da girilebilir. Ama her site için bu sayıları akılda tutmak zor olduğu için bir adlandırma yapılır ve site alan adıyla anılır. Assembly komutları da makine kodlarının bu tür adlarıdır.

**Uygulama yazılımı ile sistem yazılımı arasındaki fark:** Sistem yazılımı donanım üzerinde doğrudan bir şey gerçekleştirir. Örneğin bir LED'i yakıp söndürmek ya da bir porttan gelen veriyi okuyup o porta veri yazmak. Bu tür işler C'de rahatça programlanabilir; Assembly ise yalnız bu iş için, yani sistem yazılımı için kullanılır.

Aşağı indikçe dil makineye yaklaşır ve insan için anlaşılması zorlaşır; yukarı çıktıkça programlama insana daha yakın hissettirir ve kolaylaşır. Bu ders kapsamında sistem yazılımı yazılabilen Assembly dili üzerinde durulacaktır.

## 3. Assembly Dili Hakkında Yanlışlar

Assembly hakkında üst sınıflardan, mesajlaşma gruplarından ya da internetten duyulan pek çok yargı vardır. Hoca, Randall Hyde'ın 1996 tarihli "The Art of Assembly Language" kitabındaki gruplandırmayı kullandı. Slayttaki yanlışlar listesi şöyledir (ekrandan, 00:45:00):

- Öğrenmek zordur.
- Okumak ve anlamak güçtür.
- Hatayı bulmak zordur.
- Yazılmış programların bakımı zordur.
- Program yazmak zordur.
- Programlama uzun zaman almaktadır.
- Gelişen derleyici teknolojileri bu dile ihtiyacı kaldırmıştır.

### 3.1 "Öğrenmek zordur"

Diğer dillerin çoğu (C belki hariç) uygulama yazılımı geliştirmek için kullanıldığından insana daha yakındır. Assembly makineye yakın olduğu için sistem programları geliştirmeye çok daha elverişlidir. Hocaya göre Assembly'yi içselleştirdikten sonra, Python'da kod yazılsa bile sonunda Assembly'ye dönüştürülüp çalıştırılacağını bilmek, alt taraftaki bu dili öğrenme isteğini artırır. Yani diğer diller ne kadar zorsa bu dil de o kadar zordur.

Farkın kaynağı komut sayısıdır. C'de kütüphaneler bir kenara bırakılırsa `if`, `while`, `for`, değişken tanımları, `switch` gibi taş çatlasa on civarında yapı kullanılır. Assembly'nin komut kümesinde ise 200-300 komut vardır. Ama bu komut kümesi bir **kullanma kılavuzudur**: açılır ve komutun nasıl kullanılacağı okunur.

> **Hocanın vurgusu:** Bu dersten temel beklenti, komut kümesi kılavuzunun nasıl kullanılacağını anlamaktır. Hoca da komutların hiçbirini ezbere bilmediğini, kılavuzu açıp baktığını söyledi.

### 3.2 "Okumak ve anlamak güçtür"

Bu yargı göreceli bir yargıdır: neye göre, kime göre? Hoca örnek olarak Lisp dilini verdi. C'de bloklar küme paranteziyle, Python'da girintiyle ayrılır. Lisp'te ise `if` diye bir komut bile yoktur; parantezler belli bir düzende yazılınca `if`, başka bir düzende yazılınca `for` olur. SQL gibi diller ise İngilizceye yakın tasarlandığı için kolay okunur. Assembly'yi okumayı bilen biri için anlamanın güç olduğu söylenemez.

Hız gerektiğinde, örneğin 10 saniyede sonuç veren bir programın en fazla 3 saniyede sonuç vermesi gerektiğinde, Assembly'ye geçilir. Bunun için bütün programı Assembly'de yazmak gerekmez; yüksek seviyeli dildeki uzun hesaplama yapan fonksiyonlar Assembly'de yazılabilir. Hocanın örneği: C++ ile bir bilgisayar oyunu geliştiriyorsunuz; bir karakter karşısındakine silah doğrultup ateş ettiğinde vurup vurmadığının hesaplanması gerçek zamanlı (real time) olmalıdır. Yalnız bu fonksiyon Assembly'de yazılabilir, programın geri kalanı OpenGL ve C++ ile kalabilir.

### 3.3 "Hatayı bulmak zordur"

C'de ya da Python'da hata bulmak ne kadar zorsa Assembly'de de o kadar zordur. Debug noktası doğru yere yerleştirilir, kod oradan itibaren adım adım çalıştırılır ve kod çalıştıkça değişen yazmaçlardaki (register) değerler izlenir. Hocaya göre debug yapmayı bilen biri için hata bulmak hiçbir programlama dilinde zor değildir.

### 3.4 "Yazılmış programların bakımı zordur"

Bu madde biraz çetrefillidir. Bir şirkete işe girdiğinizi ve 30 yıl önce yazılmış bir Assembly kodunu revize etmeniz istendiğini düşünün. Hoca, pek çok üniversitede ayrı bir alt seviye programlama dersi olmadığını, bu yüzden bazı bilgisayar mühendislerinin Assembly bilmeden mezun olup bu tür kodlarla karşılaştığını söyledi. Dili hiç bilmeyen için bakım gerçekten zordur. Dersin amacı, "bakımı zordur" diyen gruptan olmamaktır.

### 3.5 "Program yazmak zordur"

Komut kümesini kullanmayı anlamadığınız sürece evet, zordur; anladığınız andan itibaren yazılabilir. Assembly için "art", yani sanat ifadesi kullanılır ("Art of Assembly"). Hocaya göre burada makineyle doğrudan konuşulur: işlemcinin üzerindeki yazmaç denen donanım birimlerine bir satır kodla elektrik yüklenir ve bu yüklemelerin sonucunda bir program, örneğin sayıları küçükten büyüğe sıralayan bir program oluşur. Bu yüzden program çalıştığında alınan haz diğer dillerdekinden farklıdır.

### 3.6 "Programlama uzun zaman almaktadır"

Burada sorulması gereken, uzun olan sürenin geliştirme süresi mi, derleme süresi mi, çalıştırma süresi mi olduğudur. Hocanın örneği: Bir kütüphane bilgi sisteminde 15 milyon kitabın bütün metinleri taranmış; art arda geçen bir kelime ikilisinin hangi kitaplarda olduğunu arıyorsunuz. Bu iş Python'da 5 günde programlanırsa her aramanın sonucu yüksek olasılıkla 5 saat sürer. Aynı iş 5 gün yerine 10 günde programlanıp çalışma süresi 3 dakikaya indirilirse, uzayan geliştirme süresi aslında algoritmayı iyi tasarlayıp işlemcinin kaynaklarını doğru kullanarak çalışma süresini kısaltmak anlamına gelir.

### 3.7 "Gelişen derleyici teknolojileri bu dile ihtiyacı kaldırmıştır"

Hoca derin öğrenmeden örnek verdi. Derin öğrenme modellerinin eğitimi 12, 13, 14 hatta 20 gün sürebilir. Düşünün ki 12. günde hata alındı ya da 14 gün sonunda hata yok ama mantıksal bir yanlış var (örneğin çarpma yerine toplama yapılmış). Tek satır düzeltilir ve 14 gün yeniden beklenir. Bu süre 7 güne indirilebilirse programlama süresi de büyük ölçüde kısalır. Bazı fonksiyonları Assembly ile programlamak bu düşüşü sağlayabilir; bu yüzden GPU (ekran kartı) üzerinde yeni araçlar geliştirilmektedir. Yani konu geçmişte kalmamıştır, hatta yavaş yavaş bir eğilim hâline gelmektedir. Hocaya göre işlemcilerin kapasiteleri uzun süredir pek artmadığı için programcıların yetkinliklerinin artması beklenmektedir.

Öğrencilerin sık sorduğu bir soru: "Program yavaşsa algoritmayı optimize etsek yeterli değil mi?" Hocanın cevabı: algoritma optimizasyonu ile Assembly'de yazmak birbirine karıştırılmamalıdır. Kötü bir algoritmayla Assembly kodu da kötü çalışır, iyi bir algoritmayla Assembly kodu da iyi çalışır. Algoritma zaten optimize edilmeli, sonra Assembly ile daha da hızlandırılabilir.

Bellek ucuzladı, bilgisayarlarda 64 GB, 128 GB bellek, 10 çekirdekli işlemciler var; yine de Assembly'ye gerek var mı? Hocanın cevabı evettir: Bütün diller sonunda işlemci tarafından çalıştırılır ve her yeni işlemci ailesinin komut kümesi yayınlanır. O işlemciye özel komutlar vardır ve bunlar Assembly ile kullanılabilir. Derleyicilerin optimizasyon seviyeleri dersin sonlarına doğru görülecektir. Hoca ayrıca kullanılan IDE'lerin çoğunun derleyicisinin eski sürüm olduğunu ve derleyiciyi yenilemenin her zaman kolay olmadığını belirtti.

"Assembly dili taşınabilir değildir" sorusunun cevabı ise ders içinde görülecektir: ders kapsamında Linux, Windows ve Mac ortamlarının her birinde ayrı ayrı Assembly kodu yazılacaktır.

## 4. Assembly Dili Hakkında Doğrular

Slayttaki doğrular listesinin ilk maddesi "Hızlıdır" maddesidir (ekrandan, 00:50:00). Derste şu doğrular anlatıldı:

- **Hızlıdır.** İşlemciyle doğrudan konuşulur. Diğer dillerde kod önce Assembly'ye çevrilir. Bu çeviri sırasında derleyici "üst seviyedeki programcı bunu mu yapmak istedi, şunu mu?" belirsizliği yüzünden çok jenerik bir Assembly kodu üretir. Assembly'de yazan programcı ne yapmak istediğini tam bildiği için kod daha hızlı çalışır.
- **Bellek üzerinde az yer kaplar.** C ile yazılan programın Assembly karşılığı uzundur ve üstüne ciddi miktarda başlık (header) dosyası gelir. "Biri 12 KB, öbürü 300 KB tutmuş, ne fark eder?" sorusuna hocanın cevabı gömülü sistemlerdir:
  - Çatışma alanlarına atılan parmak ucu büyüklüğünde sensörler titreşim, nem gibi verileri algılayıp merkeze gönderir; bu küçük cihaza 1 GB RAM konamaz. Bu tür birimlerde işletim sistemi dahil 16 MB RAM olabilir.
  - Bu konuya IoT (nesnelerin interneti) denir. Uzaktan kumandayla ya da telefondaki bir uygulamayla rengi değiştirilebilen, Wi-Fi'ye bağlanan bir LED'in içinde de çalışan bir kod ve bir bellek vardır; yazılan kod ne kadar az yer kaplarsa o kadar iyidir.
  - Kalp pilleri ve kanla birlikte damar içinde dolaşıp veri toplayan, kan basıncı yükselince alarm veren sensörler de aynı şekilde çok sınırlı belleğe sahiptir.
- **İşlemciye ve belleğe yüksek seviyeli dillere göre daha fazla hâkimiyet sağlar.** C'de `int a` tanımlandığında `a` RAM'e yerleşir, ama RAM'in neresine yerleştiği bilinmez. Assembly'de bu görülecektir.
- **Assembly bilgisi üst seviye dillerde de hareket kabiliyeti kazandırır.** Hoca bunun ne kadar doğru olduğunun ders ilerledikçe görüleceğini söyledi.

Bu ilk kısım hocanın deyişiyle "biraz hikâye gibi"ydi; sonraki konularda olay daha çetrefilli hâle gelir.

## 5. Sayı Sistemleri ve İkilik Düzen

### 5.1 Neden ikilik sistem?

Günlük hayatta onluk sayı sistemine alışığız, ama bilgisayarda en çok ikilik (binary), on altılık (hexadecimal) ve sekizlik (octal) sistemler kullanılır. Bunun nedeni işlemcinin içindeki transistör devre elemanlarıdır. Transistör açıkken üzerinden akım geçer, kapalıyken geçmez. Hoca bunu evdeki lamba anahtarına benzetti: anahtar açılınca lamba yanar, kapanınca söner. Dijital olarak açık devreye 1, kapalı devreye 0 denir.

Örneğin 10 saniyelik bir süre birer saniyelik dilimlere bölünür ve her dilimde devrenin açık ya da kapalı olduğu okunursa bir 1-0 dizisi elde edilir. Karşı taraf zaman dilimlerini doğru okursa, gönderilen bilgiyi 1 ve 0'lardan anlayabilir. Bu 1-0 kodlaması bir lamba anahtarıyla bile yapılabilir.

"Binary" denildiğinde 0 ve 1 rakamlarıyla, yani 2 tabanında yazılmış sayılar anlaşılmalıdır. Gösterimi kolaylaştırmak için 8 ve 16 tabanları da kullanılır. Assembly tarafında onluk sistem neredeyse hiç kullanılmayacak, daha çok ikilik ve on altılık sistem kullanılacaktır. Bu yüzden bu tabanlarda toplama, çıkarma, hatta çarpma işlemlerine hâkim olmak gerekir.

### 5.2 Basamak, bit ve byte

Her basamağa **digit** denir ve ikilik tabanda her digit **bir biti** temsil eder (ekrandan, 01:15:00). Bir bit iki farklı değer alabilir: 0 ya da 1. Bir taban kaç ise o kadar rakam vardır: 2 tabanında 0 ve 1, 8 tabanında 0-7 (sekiz rakam), 10 tabanında 0-9 (on rakam).

**8 bit bir araya gelerek 1 byte oluşturur.** Hoca bunu ilkokuldaki "düzine" kavramına benzetti: 12 eleman bir düzine ediyorsa 8 bit de bir byte eder.

Neden 8 bit? Bir ikilik sayı 16 tabanına çevrilirken bitler dörderli gruplanır. Bir bitle 2 değer, dört bitle $2^4 = 16$ değer ifade edilebilir; bu da tam olarak bir on altılık basamaktır. Dolayısıyla 8 bit, on altılık tabanda iki basamakla yazılır. Derste kullanılan örnek (ekrandan, 01:15:00):

```text
0110 1011 B  ->  6 B H
```

Soldaki dörtlü grup `0110` = 6, sağdaki dörtlü grup `1011` = B (11) olduğundan sayı on altılık tabanda `6BH`'dir.

### 5.3 MSB ve LSB

Onluk tabanda `123` yazıldığında en soldaki 1, rakam değeri en küçük olmasına rağmen 100 ile çarpıldığı için en büyük büyüklüğü ifade eder. İkilikte de aynı mantık geçerlidir (ekrandan, 01:20:00):

- **MSB (Most Significant Bit):** En anlamlı bit. 8086 mimarisinde en soldaki bittir.
- **LSB (Least Significant Bit):** En az anlamlı bit, en sağdaki bittir.

Hoca, bazı sistemlerde bu sıranın ters olabileceğini ve bunun ileride görüleceğini söyledi.

> **Hocanın vurgusu:** LSB "en az anlamlı bit"tir. Sınavlarda "en anlamsız bit" yazılıyor; anlamsız bit diye bir şey olmaz.

> **Ek bilgi (derste anlatılmadı):** Hocanın "bazı sistemlerde sağda olabilir" dediği konu büyük olasılıkla bayt sıralaması (endianness) ile ilgilidir. Little-endian sistemlerde çok baytlı bir sayının en az anlamlı baytı belleğin düşük adresine, big-endian sistemlerde ise en anlamlı baytı düşük adrese yazılır. x86 ailesi little-endian'dır.

### 5.4 Sayıların program içinde yazılışı

Program yazarken taban, sayının sonuna eklenen harfle belirtilir:

- İkilik: sonuna `B` eklenir. `101` yazılırsa onluk 101 (yüz bir) anlaşılır; `101B` yazılırsa ikilik 1-0-1 anlaşılır. İkilik sayılar "yüz bir" diye değil, "bir sıfır bir" diye okunur.
- On altılık: sonuna `H` eklenir, örneğin `12H`.
- Sekizlik: sonuna `O` harfi eklenir, örneğin `12O`.

Sekizlikteki `O` harfi ile sıfır, özellikle el yazısında karışabilir: `12O` 120 mi yoksa sekizlik 12 mi? Bu yüzden derste her sıfırın içine bir çizik atılır.

### 5.5 İkilikten onluğa dönüşüm

Bir byte'lık ikilik sayı onluğa şöyle çevrilir: LSB $2^0$ ile, bir soldaki $2^1$ ile, ..., MSB $2^7$ ile çarpılır ve sonuçlar toplanır. Derste slayttaki örnek (ekrandan, 01:20:00):

| Basamak değeri | $2^7$ | $2^6$ | $2^5$ | $2^4$ | $2^3$ | $2^2$ | $2^1$ | $2^0$ |
|---|---|---|---|---|---|---|---|---|
| Ağırlık | 128 | 64 | 32 | 16 | 8 | 4 | 2 | 1 |
| Bit | 1 | 0 | 1 | 1 | 0 | 1 | 0 | 1 |
| Çarpım | 128 | 0 | 32 | 16 | 0 | 4 | 0 | 1 |

$$128 + 32 + 16 + 4 + 1 = 181$$

Yani `10110101B` onluk tabanda 181'dir.

### 5.6 Onluktan ikiliğe dönüşüm

Onluk sayı en büyük ağırlıktan başlanarak çevrilir: "Bu sayının içinde 128 var mı? 64 var mı? ..." Varsa o basamağa 1 yazılır ve ağırlık sayıdan çıkarılır, yoksa 0 yazılır. Hoca bunu 73 ve 62 için adım adım yaptı (Bölüm 6). Zamanla bu dönüşümün neredeyse ezbere yapılabileceğini, kendisinin ilk derste alışılsın diye adım adım yazdığını söyledi.

## 6. İkilik Toplama

Örnek: onluk tabanda $73 + 62 = 135$ (ekrandan, 01:25:00).

**Bir byte ile yazılabilecek en büyük sayı:** Hoca önce bunu sordu. Bir öğrenci 256, bir başkası 255 dedi. Doğru cevap 255'tir: bütün bitler 1 olduğunda $128+64+\dots+1 = 255$ elde edilir. 256 diyen öğrenci de bir açıdan haklıdır, çünkü 0'dan 255'e kadar 256 farklı sayı yazılabilir.

**73'ü ikiliğe çevirme:** 128 yok → 0. 64 var → 1, kalan $73-64=9$. 32 yok, 16 yok → 0, 0. 8 var → 1, kalan 1. 4 yok, 2 yok → 0, 0. 1 var → 1. Sonuç: `01001001B`.

**62'yi ikiliğe çevirme:** 128 yok, 64 yok. 32 var, kalan 30. 16 var, kalan 14. 8 var, kalan 6. 4 var, kalan 2. 2 var, kalan 0. 1 yok. Sonuç: `00111110B`.

**Toplama:** İkilikte $1 + 1 = 2$ ulaşılabilecek en büyük değeri aşar ve bir sonraki basamağa geçmeyi gerektirir. Onlukta $5 + 5 = 10$ olduğunda 0 yazılıp 1 elde verilmesi gibi, ikilikte $1+1$ için 0 yazılır, 1 elde bir sonraki basamağa gider.

```text
        01001001B   (73)
      + 00111110B   (62)
      -----------
        10000111B
```

Sağdan sola: $1+0 = 1$; $0+1 = 1$; $0+1 = 1$; $1+1 = 0$, elde 1; $1+0+1 = 0$, elde 1 (bu durum üç basamak daha sürer); en solda $1+0+0 = 1$ ve elde kalmaz.

Sonuç `10000111B` = $128 + 4 + 2 + 1 = 135$. Onluk toplamla aynıdır.

## 7. İkilik Çıkarma ve İkiye Tümleyen

Hoca toplamada çok büyük bir çetrefil olmadığını, çıkarmada ise dikkat gerektiğini söyledi ve çıkarmanın iki sürümünü gösterdi. Örnek: $67 - 21 = 46$.

- $67 = 64 + 2 + 1$ → `01000011B`
- $21 = 16 + 4 + 1$ → `00010101B`

### 7.1 Sürüm 1: Ödünç alarak çıkarma

(ekrandan, 01:30:00)

Sağdan: $1-1 = 0$; $1-0 = 1$; sonra 0'dan 1 çıkmaz. Onlukta olduğu gibi ödünç almak gerekir. Soldaki basamaklara bakılır; ilk 1 bulunana kadar gidilir ve o 1 ödünç alınır. Ödünç alınan basamak 0 olur, aradaki 0'lar 1 olur ve ödüncün geldiği basamak $1 + 1 = 2$ olur. Bu basamaktan 1 çıkarılınca 1 kalır; diğer basamaklar da benzer şekilde tamamlanır.

Sonuç `00101110B` = $32 + 8 + 4 + 2 = 46$.

**Soru:** "1 artı 1" kısmını anlayamadım. **Cevap:** Hoca bunu onluk tabanda açıkladı. $200017 - 134435$ işleminde (ekrandan, 01:30:00) birler basamağında $7-5=2$. Onlar basamağında 1'den 3 çıkmaz; ödünç almak için sola gidilir, sıfırlar geçilerek 2'ye kadar varılır. Oradan ödünç alınınca 2, 1 olur. Bu ödünç onlar basamağına 10 olarak gelir ama yolda geçtiği bütün 0'lar 9 olur: aslında 200 binden bir tane 10 çıkarılmış olur ve geriye 199 bin 990 kalır. Yani onlar basamağına gelen ödünç $9 + 1 = 10$'dur, kendi 1'iyle birlikte 11 olur ve $11 - 3 = 8$ bulunur. İkilikte en büyük rakam 9 değil 1 olduğu için yoldaki 0'lar 1 olur ve ödüncün geldiği basamak $1 + 1 = 2$ olur. $2 - 1 = 1$ kalır.

### 7.2 Sürüm 2: İkiye tümleyenle toplama

(ekrandan, 01:35:00)

Hoca, bilgisayar programcılarının ve bilgisayarın kendisinin işlem yaparken bu yöntemi kullandığını söyledi.

1. Çıkan sayının (21) **bire tümleyeni** alınır: 0'lar 1, 1'ler 0 yapılır. Gösterimde sayının üstüne çizgi konur.
2. Bire tümleyene 1 eklenerek **ikiye tümleyen** bulunur.
3. İkiye tümleyen, sayının **negatifidir**: `11101011B` = $-21$.
4. $67 - 21$ yerine $67 + (-21)$ hesaplanır; toplama daha kolaydır.

```text
  21                 = 00010101B
  bire tümleyen      = 11101010B
  + 1                = 00000001B
  ikiye tümleyen     = 11101011B   (-21)

        01000011B   (67)
      + 11101011B   (-21)
      -----------
      1 00101110B
```

En soldan dışarı çıkan 1, bir byte'lık işlem yapıldığı için ayrılır. Buna **taşma** denir ve taşmanın ne olduğu ileride ayrıca görülecektir. Kalan `00101110B` = $32 + 8 + 4 + 2 = 46$'dır.

**Soru:** Taşma önemsiz değil mi? **Cevap:** Burada önemsizdir ve atılır, çünkü büyük sayıdan küçük sayı çıkarılmaktadır. Ama taşmanın olduğunu bilmek gerekir. Küçükten büyük çıkarıldığında işler değişir (Bölüm 8).

Hoca, ikiye tümleyen alırken eklenen 1'in onluk tabandaki 1 mi, ikilik tabandaki 1 mi olduğunun sık sorulduğunu söyledi ve cevabı düşünmeyi öğrencilere bıraktı (bkz. Örnek Sorular).

## 8. İşaretli ve İşaretsiz Sayılar

Örnek: $21 - 67 = -46$ (ekrandan, 01:40:00).

Bu kez 21 olduğu gibi alınır, 67'nin ikiye tümleyeni bulunup toplanır:

```text
  67                 = 01000011B
  bire tümleyen      = 10111100B
  + 1
  ikiye tümleyen     = 10111101B   (-67)

        00010101B   (21)
      + 10111101B   (-67)
      -----------
        11010010B
```

Elde edilen `11010010B` neye karşılık gelir? Bu, sayının hangi sistemde yorumlandığına bağlıdır.

**İşaretli sayı sistemi:** Sonucun negatif çıkabildiği işlemlerde işaretli sayı sistemi kullanılır. Bu sistemde MSB **işaret bitidir**: 0 ise sayı pozitif, 1 ise negatiftir. `11010010B`'nin MSB'si 1 olduğu için sayı negatiftir. Pozitif karşılığını bulmak için yeniden ikiye tümleyen alınır; ikiye tümleyen her iki yönde (pozitiften negatife ve negatiften pozitife) çalışır:

```text
  11010010B
  bire tümleyen   = 00101101B
  + 1             = 00101110B  = 32 + 8 + 4 + 2 = 46
```

Başa eksi konur: sonuç $-46$'dır.

**İşaretsiz sayı sistemi:** Aynı bit dizisi doğrudan toplanır: $128 + 64 + 16 + 2$.

> **Ders sonrası not:** Hoca derste bu toplamı tamamlamadı ("siz toplarsınız" dedi). Sonuç $128 + 64 + 16 + 2 = 210$'dur (python ile doğrulandı). Yani `11010010B` işaretli sistemde $-46$, işaretsiz sistemde $210$'dur.

> **Ek bilgi (derste anlatılmadı):** 8 bitlik işaretli sayılarda ikiye tümleyen gösterimiyle $-128$ ile $+127$ arası, işaretsiz sayılarda $0$ ile $255$ arası yazılabilir. Bir bit dizisinin işaretsiz değeri ile işaretli değeri arasındaki fark, MSB 1 olduğunda tam $256$'dır: $210 - 256 = -46$.

## 9. Sekizlik ve On Altılık Sayı Düzeni

Slayttaki tablo 0'dan 15'e kadar sayıları onluk, ikilik, sekizlik ve on altılık tabanda gösterir (ekrandan, 01:45:00). Tablonun doğru hâli şöyledir:

| Onluk | İkilik | Sekizlik | On altılık | Onluk | İkilik | Sekizlik | On altılık |
|---|---|---|---|---|---|---|---|
| 0 | 0000B | 00O | 00H | 8 | 1000B | 10O | 08H |
| 1 | 0001B | 01O | 01H | 9 | 1001B | 11O | 09H |
| 2 | 0010B | 02O | 02H | 10 | 1010B | 12O | 0AH |
| 3 | 0011B | 03O | 03H | 11 | 1011B | 13O | 0BH |
| 4 | 0100B | 04O | 04H | 12 | 1100B | 14O | 0CH |
| 5 | 0101B | 05O | 05H | 13 | 1101B | 15O | 0DH |
| 6 | 0110B | 06O | 06H | 14 | 1110B | 16O | 0EH |
| 7 | 0111B | 07O | 07H | 15 | 1111B | 17O | 0FH |

> **Ders sonrası not:** Slayttaki tabloda sekizlik sütunun ilk yarısı bir basamak kaymıştı: 0 için `01O`, 1 için `02O` yazılmış, 5 ve 6'nın ikisinde de `06O` vardı. Bir öğrenci 5 ile 6'nın sekizlik gösterimlerinin aynı göründüğünü ve sıfırdan başlaması gerektiğini fark etti; hoca hatayı kabul etti. Yukarıdaki tablo düzeltilmiş hâlidir (python ile doğrulandı).

Slaytta sekizlik soneki olan `O` harfi, sıfırla karışmasın diye yatık (italik) yazılmıştı; `01O` "sıfır on" değil, sekizlik 1'dir.

**İkilik sayarken örüntü:** İlk basamak her yeni sayıda değişir (0, 1, 0, 1...). İkinci basamak iki sayıda bir değişir (0, 0, 1, 1...). Üçüncü basamak dört sayıda bir, dördüncü basamak $2^3 = 8$ sayıda bir değişir; 8'e gelindiğinde ilk kez dördüncü basamakta 1 görülür.

**Sekizlik:** 7'den sonra 8 gelir, ama 8 sekizlik tabanda bir rakam olmadığı için 10 yazılır: 10, 11, ..., 17. Hoca sekizliği derste çok kullanmayacaklarını, ama hesaplamasının bilinmesi gerektiğini söyledi.

**On altılık:** Bu taban çok kullanılacaktır. On altılık tabanda 16 rakam olmalıdır; 0-9 on rakamdır, geri kalan altı rakam A, B, C, D, E, F'dir. Bunlar harf değil, birer rakamdır: A = 10, B = 11, C = 12, D = 13, E = 14, F = 15.

**MAC adresi örneği:** Hoca donanım adreslerinin genelde `12:FE:1C:0A:42:17` gibi iki noktayla ayrılmış hex çiftleri olarak yazıldığını gösterdi. Buradaki FE gibi ifadeler karakter değil, on altılık sayıdır. İki hex basamak 8 bit, yani 1 byte eder ve 0-255 arası 256 farklı değer alır. Altı çift olduğu için dünyada $256^6$ farklı MAC adresi elde edilebilir.

## 10. Sistem Organizasyonu: Von Neumann Mimarisi ve Yollar

### 10.1 Neden işlemci ve RAM?

Bu derste işlemcinin içinde neler olup bittiği görülür. Bilgisayar sabit disk olmadan ya da ekran kartı olmadan çalışabilir, ama işlemci ve RAM olmadan çalıştırılamaz. Ders, işlemciyi ve RAM'i doğrudan denetleyen bir dil üzerinde yürüdüğü için bu ikisinin bütün yeteneklerine hâkim olmak gerekir.

8086 mimarisine **Von Neumann mimarisi** denir (ekrandan, 01:50:00). Slayttaki şema şöyledir:

```text
                 +--------------------------------+
                 |  Central Processing Unit       |
 Input Device -->|    [ Control Unit ]            |--> Output Device
                 |    [ Arithmetic/Logic Unit ]   |
                 +--------------------------------+
                            |  ^
                            v  |
                 +--------------------------------+
                 |  Memory Unit                   |
                 +--------------------------------+
```

- **CPU (Central Processing Unit):** Türkçesi merkezî işlem birimi; derste kısaca işlemci denir. İkisi aynı şeydir.
- **Kontrol birimi (Control Unit):** Elektronik devrelerden oluşur ve yapılacak işlemlerin nasıl yönlendirileceğine karar verir.
- **Aritmetik/mantık birimi (ALU):** Toplama, çıkarma, çarpma, bölme gibi tam sayı (integer) işlemlerini ve VE, VEYA, XOR gibi mantık işlemlerini yapar. Virgüllü sayılara İngilizcede floating point denir; gerektiğinde kayan noktalı işlemler ayrı bir aritmetik birimde yapılır.
- **Bellek birimi (Memory Unit):** RAM (Random Access Memory), Türkçesiyle rastgele erişimli bellek. RAM ile işlemci birbirinden ayrı birimlerdir.
- **Giriş birimleri:** Kamera, fare, klavye.
- **Çıkış birimleri:** Monitör, ekran, yazıcı.

> **Hocanın vurgusu:** Bilgisayar mühendisliği öğrencisi bir masaüstü kasasını açtığında içindeki donanımın ne olduğunu söyleyebilmelidir. RAM'i ve işlemciyi gösterebilmek beklenir; hoca, kasayı hiç açmamış olanların açıp internetten araştırarak öğrenmesini önerdi.

### 10.2 Yollar (bus)

Şemada birimler kutular içinde gösterilir, ama aralarında **yollar** (bus) vardır (ekrandan, 01:55:00). Temelde üç tür yol vardır:

- **Adres yolu (address bus):** RAM'deki hangi adrese ya da işlemcinin hangi kapısına (port) erişileceğini gönderen yol. İşlemcinin bacaklarıyla sağlanır.
- **Veri yolu (data bus):** Veriyi RAM'den işlemciye ya da işlemciden başka bir yere taşıyan yol.
- **Kontrol yolu (control bus):** Bazı yollar hem veri hem adres yolu olarak kullanılabilir; o anda veri mi adres mi gönderildiği kontrol yoluyla belirlenir.

### 10.3 Paralel ve seri yollar

- **Paralel yol:** Örneğin 8 ayrı kablo vardır ve tek bir anda (tek saat vuruşunda) her birinden bir bit, yani toplam 8 bit karşıya gider. Kablo sayısı 8 olmak zorunda değildir; 32, 40 da olabilir. Daha hızlıdır ama kablosu daha kalındır.
- **Seri yol:** Tek kablo vardır ve bitler art arda gider. Paralel olmadığı için daha yavaştır, ama kablo daha incedir.

## 11. Yol (Bus) Çeşitleri

Slayttaki yol çeşitleri (ekrandan, 02:10:00):

- **FSB (Front Side Bus):** İşlemci ile anakart arasındaki bağlantı. İşlemci anakarttaki yuvasına oturur.
- **Bellek bağlantı yolları:** SDRAM (Synchronous Dynamic RAM), DDR-SDRAM, DDR2-SDRAM, DDR3-SDRAM, DDR4-SDRAM, RDRAM (Rambus Dynamic RAM). Derste bellek, memory ve RAM aynı anlamda kullanılacaktır. Bellek de anakarta takılır. Bellek modülünün ortasındaki çentiğin konumu, modülün anakarta oturup oturmayacağını gösterir: anakart DDR4 destekliyorsa üzerine DDR3 RAM takılamaz, çünkü yolları örtüşmez. Bellek ve işlemci teknolojileri geliştikçe yollar da daha yüksek frekansta veri iletebilecek şekilde gelişir.
- **Grafik birim bağlantı yolları:** Ekran kartı gibi birimler için; en bilineni PCI Express'tir. Belli bir protokolü ve çalışma frekansı vardır. Bu yuvaya yalnız ekran kartı değil, başka donanımlar da takılabilir. Grafik kartının yol türü anakartın desteklediği yol türüyle uyumlu olmalıdır.
- **İkincil bellek bağlantı yolları:** Sabit disk, SSD gibi depolama birimleri için; örnek olarak SATA ve ondan önceki ATA.
- **Diğer çevre birimi bağlantı yolları:** Yazıcı, TV kartı, ses kartı, kulaklık, mikrofon gibi birimler için. En bilineni USB'dir (Universal Serial Bus); sondaki B harfi yine "yol" anlamına gelir.

> **Ders sonrası not:** Slaytta DDR-SDRAM'in açılımı "Dual Data Rate SDRAM" olarak yazılmıştı; doğrusu büyük olasılıkla "Double Data Rate SDRAM"dir.

## 12. 80x86 Ailesi İşlemciler

### 12.1 CISC ve RISC

80x86 ailesi işlemciler **CISC** (Complex Instruction Set Computer) temellidir (ekrandan, 02:15:00). Diğer yaklaşım **RISC**'tir (Reduced Instruction Set Computer). Temel fark komut uzunluklarıdır:

- **CISC'te** komutların uzunlukları birbirinden farklı olabilir. Örneğin bir MOV komutu 5 byte, bir INC (increment) komutu 1 byte yer kaplayabilir. Kodunuz toplam 317 byte iken bir INC komutunu 3 byte'lık bir ADD ile değiştirmek istediğinizde toplam uzunluk değişir ve "her şey bir soru işaretine" döner. Hoca bu sayıların yalnız örnek olduğunu belirtti.
- **RISC'te** istisnasız bütün komutlar aynı uzunluktadır; bu yüzden bir komutun yerine diğeri kolayca konabilir.

> **Ders sonrası not:** Altyazıda CISC örneğinin hemen ardından "RISC'te böyle" ifadesi geçiyor. Değişken uzunluklu komutlar CISC'e aittir; doğrusu "CISC'te böyle"dir.

### 12.2 İşlem hacmi ve üreticiler

80x86 ailesinin 8, 16, 32 ve 64 bitlik sürümleri vardır. Bugün kullanılan bilgisayarlar çoğunlukla 64, bazıları 32 bitliktir. Derste görülecek 8086 ise **16 bitlik** mimaride çalışır.

Intel, AMD, IBM, Texas Instruments, NexGen gibi farklı üreticilerin 80x86 ailesinden işlemcileri vardır. Aile genelleştirildiği için tasarlanan Assembly kodu farklı üreticilerin işlemcilerinde de çalışabilir. Örneğin Intel işlemcili bir sistem, anakart uyumluysa AMD işlemciye yükseltildiğinde kodlar belki bir firmware güncellemesinden sonra çalışmaya devam eder.

### 12.3 Geriye yönelik uyumluluk

En önemli özelliklerden biri **geriye yönelik uyumluluk** (backward compatibility) dur. İşlemci aileleri ve jenerasyonları sürekli değişir; 8086'dan sonra Intel tarafında 80286, 386, 486, Pentium'lar ve i-serisi gelir. Her yeni jenerasyon, kendisinden önceki bütün jenerasyonlar için yazılmış kodları destekler: 8086'da 16 bitlik yazılmış bir kod 64 bitlik 10. nesil bir i7'de çalıştırılabilir. Tersi, yani **ileriye yönelik uyumluluk** yoktur: i7 için 64 bitte yazılmış bir kod 30 yıl önceki 8086'da çalışmaz.

### 12.4 Matematik işlemcisi: 8087

8086 yalnız tam sayı (integer) işlemi yapar. Kayan noktalı (virgüllü) işlemler için ayrı bir 8087 entegresi gerekir. Önceden 8086 alındığında kayan noktalı işlem için biraz daha para verilip 8087 de alınırdı. Bugünkü işlemcilerin hepsinde matematik işlemcisi içeride gelir.

**Soru:** ALU'da tam sayı ve kayan noktalı işlemlerin farklı yerlerde yapıldığını duydum, doğru mu? **Cevap:** Evet. 8086'nın ALU'su yalnız tam sayılarla çalışır: 5'i 2'ye böldüğünde sonucu 2 bulur, 2.5 bulmaz. Yanına harici olarak 8087 alınırsa 2.5 bulunabilir. C'deki `float` ve `double` değişkenler bu tür (noktadan sonrası hassasiyetli) sayılardır. i7 ya da Ryzen gibi modern işlemcilerde kayan noktalı birim içeride olduğu için ayrıca alınmaz.

### 12.5 8086 entegresi

Derste mikroişlemci, mikro işlemci ve işlemci terimleri aynı anlamda kullanılacaktır. Slaytta 8086 entegresinin bir resmi gösterildi: yeni işlemcilere göre büyüktür ve **40 bacağı** vardır. Yeni işlemcilerin çok daha fazla bacağı, çok daha yüksek işlem kapasitesi ve fiziksel olarak daha küçük devre elemanları vardır.

**Soru:** Bacak sayısı neye bağlı? **Cevap:** Net bir sebebi yoktur; tasarımcılar böyle üretmiştir. Elektronik mühendisleri, komut kümesindeki işlemleri yapmak için kaç bacakla işi halledebileceklerini kurgulamıştır. Bacaklar adres, veri ve kontrol yollarına bağlıdır ve hangi bacaktan ne geldiği işlemcinin içinde denetlenir. Hoca, maliyet gibi sebeplerle 45 yerine 40'a düşürülmüş de olabileceğini örnek olarak söyledi. Kabul edilecek bilgi, 8086'nın 40 bacağı olduğudur.

## 13. 8086 İşlemcinin İç Yapısı

### 13.1 Genel şema

Slayttaki şema (ekrandan, 02:20:00):

```text
+------------------------------------------------------------+
|  Veri Yazmaçları      Kontrol Birimi      Komut Kuyruğu    |   <==> Adres/Veri Yolu (20 Bacak)
|   AH | AL                                  [ ]             |
|   BH | BL                                  [ ]             |
|   CH | CL                                  [ ]             |
|   DH | DL                                  [ ]             |
|                                                            |
|   < ALU >            İşaretçiler          Kesim Yazmaçları |   <==> Kontrol Yolu (20 Bacak)
|                        SP                    CS            |
|   [ PSW ]              BP                    SS            |
|                        SI                    DS            |
|                        DI                    ES            |
|                        IP                                  |
+------------------------------------------------------------+
```

Şemadaki her şey işlemcinin içindedir; anakarta ya da RAM'e dağılmış birimler değildir. **ALU**'da aritmetik ve mantık işlemleri yapılır. İşlemcilerin içinde **yazmaç** (register) denen depolama birimleri vardır; hoca iki terimi de kullanacağını söyledi.

### 13.2 Veri yazmaçları

(ekrandan, 02:25:00)

AL, BL, CL ve DL 8 bitlik, yani bir byte'lık yazmaçlardır (L: low, düşük). Bunların yüksek (H: high) karşılıkları AH, BH, CH, DH'dir. 8 + 8 = 16 bit eder.

- **AX (Accumulator, akümülatör):** 8 bitlik AH ve AL olarak iki parça hâlinde ya da 16 bitlik AX olarak kullanılabilir.
- **BX (Base):** BH ve BL parçalarıyla 16 bit.
- **CX (Count):** CH ve CL parçalarıyla 16 bit.
- **DX (Data):** DH ve DL parçalarıyla 16 bit.

X ile biten yazmaçların hepsi 16 bittir. Veri yazmaçları, işlemcinin içindeki verilerin işlenmeden önce tutulduğu 16 bitlik depolama birimleridir. Programda doğrudan değişken kullanmadan, sanki C'de değişken tanımlıyormuş gibi bu yazmaçlar kullanılabilir.

### 13.3 Boyut terimleri

Hoca bu sırada slayta şu eşitliği yazdı (ekrandan, 02:25:00):

$$16 \text{ bit} = 2 \text{ byte} = 4 \text{ nibble} = 1 \text{ word}$$

- **Nibble:** 4 bit. 1 byte = 2 nibble.
- **Byte:** 8 bit.
- **Word:** 16 bit. "Word büyüklüğü" denildiğinde 16 bit akla gelmelidir.

### 13.4 Kontrol birimi ve komut kuyruğu

Çalıştırılacak komutlar önce işlemcinin içinde sırayla **komut kuyruğuna** alınır. Bir komut çalıştırılacağı zaman kuyruktan alınır ve gereken işlemler yapılır. Komut kuyruğunu, işaretçileri, kesim ve veri yazmaçlarını denetleyip işlemin gerçekleşmesini **kontrol birimi** sağlar.

### 13.5 İşaretçi ve indeks yazmaçları

- **SP (Stack Pointer):** Yığının (stack) o anda hangi noktadan doldurulacağını ya da boşaltılacağını gösterir. Hoca, stack kavramını Stack Overflow sitesinden bilinen ama tam anlamı bilinmeyen bir kavram olarak andı; derste yığın kullanımı pratik olarak görülecektir.
- **BP (Base Pointer):** Hocaya göre SP istendiği gibi değiştirilmez; yığına müdahale edilecekse BP kullanılır.
- **SI (Source Index)** ve **DI (Destination Index):** İndeks yazmaçlarıdır.
- **IP (Instruction Pointer):** Örneğin 50 satırlık bir kodda o anda kodun neresinin yürütüleceğini tutar.

**İndeks yazmaçları ve diziler:** C'de bir dizinin beşinci elemanına erişmek için köşeli parantez içinde bir indeks kullanılır ve bir `for` döngüsünde `i`, `j`, `k` gibi değişkenler döndürülür. 8086'da köşeli parantez içinde yazılabilen üç indeks yazmacı vardır: **SI, DI ve BX**. BX normal veri yazmacı olarak da kullanılabilir, ama indeks olarak yalnız bu üçü kullanılabilir.

> **Hocanın vurgusu:** Üçten fazla iç içe `for` kullanmayın. Hocaya göre sebep, indeks olarak kullanılabilen üç yazmaç olmasıdır; dördüncü döngüde değerler yığına girip çıkmaya başlar ve performans çok düşer. Alt taraftaki karşılığı bilen programcı algoritmasını da buna göre tasarlar.

**Soru:** Bu kural yalnız 8086 için mi geçerli, yoksa güncel işlemciler için de mi? **Cevap:** Güncel işlemciler için de geçerlidir; yazmaçların boyutu 16 bit yerine 64 bit olur. Özel amaçla tasarlanmış, örneğin 15 indeks yazmacı olan işlemciler de vardır (hoca bir savaş uçağı için tasarlanmış işlemciyi örnek verdi); öyle bir işlemcide komut kümesine bakılarak daha fazla iç içe döngü kullanılabilir. Ama geleneksel mimaride indeks yazmacı sayısı üç olduğu için, dersin son haftalarında yazılacak 64 bitlik kodlarda da durum aynıdır. Veri yazmaçlarının sayısı fazladır, ama işaretçiler üç tanedir. Hoca, üçten fazla iç içe döngü gerektiren bir algoritmada büyük olasılıkla bir tasarım hatası olduğunu söyledi.

> **Ders sonrası not:** Bu, hocanın performans için verdiği bir pratik kuraldır. x86-64 mimarisinde büyük olasılıkla 16 genel amaçlı yazmacın hepsi adreslemede indeks olarak kullanılabilir ve derleyiciler döngü sayaçlarını farklı yazmaçlara yerleştirebilir; yani sınır mimari olarak kesin üç değildir.

### 13.6 Kesim (segment) yazmaçları

(ekrandan, 02:30:00)

Bir Assembly programı (aslında bütün programlar) şu kesimlerden oluşur:

- **CS (Code Segment):** Kod kesimi. Örneğin C'deki `if (a > b)` gibi kod satırlarının karşılıkları buraya yerleştirilir.
- **DS (Data Segment):** Veri kesimi. `int a` gibi değişken tanımları buradadır. Veri ve kod ayrı ayrı tanımlanır.
- **SS (Stack Segment):** Yığın kesimi (stack'in Türkçesi yığın). Yüksek seviyeli dillerde doğrudan kullanmaya alışık olunmayan, burada ise çok etkin kullanılacak bir kesimdir.
- **ES (Extra Segment):** Ek kesim. 64 KB'lık veri kesimi yetmezse 64 KB'lık bir ek kesim daha kullanılabilir. Böylece 8086'da değişkenler, diziler ve matrisler için toplam 128 KB'lık alan vardır.

### 13.7 Yollar ve PSW

8086'da adres yolu ile veri yolu aynıdır (slaytta "Adres/Veri Yolu, 20 Bacak"). Ayrıca 20 bacaklı bir **kontrol yolu** vardır. Toplam 40 bacağın 20'si kontrol yolu için kullanılır. Kontrol yolu, adres/veri yolundan o anda adres mi veri mi geldiğini, nasıl işleneceğini ve komutların nereden geleceğini denetler.

**Soru:** ALU ve PSW'nin açılımı nedir? Ayrıca veri yazmaçlarında sekiz bölüm var ve her biri 8 bit; sistemin kaç bitlik olduğunu buna göre mi değerlendiriyoruz? **Cevap:** Sistem 16 bitliktir. 16 bitlik sistemde bütün yazmaçlar 16 bittir: AX, BX, CX, DX; bütün işaretçiler; CS, SS, DS ve ES kesim yazmaçları. ALU, Arithmetic Logic Unit'in kısaltmasıdır. PSW ise **Program Status Word**'dür.

Hoca "word" denince PSW'nin kaç bit olduğunu sordu; doğru cevap 16 bittir. PSW için derste daha çok **flags**, yani **bayraklar** terimi kullanılacaktır. Bayraklar programın durumunu bildirir:

- Toplama ya da çıkarmada oluşan elde PSW'den görülür.
- Yığının taşması (stack overflow) PSW'den görülür.
- Kesme (interrupt) alınıp alınmayacağına karar veren bayraklar da PSW'dedir.

PSW 16 bittir ama 8086'da bunların 9'u bayrak olarak kullanılır. Bayraklar ileride ayrıntılı işlenecektir.

> **Hocanın vurgusu:** Yazmaç yapısı çok önemlidir; bundan sonraki her şey bunun üzerine kurulacaktır.

## 14. Bellek, Segment ve Fiziksel Adres Hesabı

### 14.1 64k ve birimler

(ekrandan, 02:40:00)

8086'da bütün adresleme yazmaçları 16 bittir. 16 bitle $2^{16} = 65536$ farklı alana erişilebilir. Bunun programlama jargonundaki karşılığı **64k**'dır.

Hoca kısaltmada küçük `k` kullandı ve büyük K'nin Kelvin (sıcaklık birimi) ile karışabileceğini söyledi. `M` mega, `G` giga demektir.

> **Hocanın vurgusu:** 64k, 64000 değildir. Sınavda "kilo bin demek, 64 × 1000 = 64000 byte" diyen öğrenciler oluyor. Burada kilo 1000 değil, $2^{10} = 1024$'tür.

$$64\text{k} = 2^6 \times 2^{10} = 2^{16} = 65536$$

Üsler toplanır. $2^{10}$ = k (1024), $2^{20}$ = M, $2^{30}$ = G; ardından tera, peta gelir. Bir MB, $1024 \times 1024$ byte'tır.

> **Ek bilgi (derste anlatılmadı):** Bu karışıklığı önlemek için IEC standardında 1024 tabanlı birimler KiB, MiB, GiB (kibibyte, mebibyte, gibibyte), 1000 tabanlı birimler kB, MB, GB olarak ayrılır. Günlük kullanımda ve Assembly literatüründe ise "64K" yazımı da yaygındır ve 65536 anlamına gelir.

**64k'lık her alana segment, Türkçesiyle kesim denir.**

**Soru:** 64k on altılık olarak kaç basamak eder? **Cevap (bir öğrenci):** 4. 1 byte 2 hex basamaktır; 16 bit 2 byte, yani 1 word olduğu için 4 hex basamakla yazılır.

### 14.2 1 MB bellek

Adres yolu 20 bacaklıdır, yani fiziksel adresler 20 bittir. 20 bit, her biri 4 bit olan **5 hex basamak** eder. 5 hex basamakla $2^{20}$ farklı adres hesaplanabilir; bu da **1 MB** demektir. Yani 8086'da RAM en fazla 1 MB'tır.

Hoca bunu bir benzetmeyle vurguladı: 1 MB'lık bellekle uzaya roket gönderilmiş ve Aya inilmiştir; yön bulma gibi bütün hesaplar bu kadar bellekle yapılmıştır. Bugün ise 16 GB RAM'i az bulup 32 GB alan kullanıcılar vardır.

> **Ders sonrası not:** Apollo görevlerindeki rehber bilgisayarın belleği büyük olasılıkla 1 MB'ın da çok altındaydı (birkaç on KB mertebesinde). Hocanın amacı sınırlı bellekle ne kadar iş yapılabileceğini göstermekti.

Bu yüzden Assembly'de en fazla 1 MB bellek olduğu bilinerek çalışılır. C'de alışkanlıkla `int a[1000];` gibi bin elemanlı bir dizi tanımlayıp yalnız 5-10 elemanını kullanmak burada yapılmaz (ekrandan, 02:45:00). İhtiyaç 92 elemanlı bir dizi ise yazılacak değer 92'dir, 93 bile değil; tek bir 16 bitlik alan bile israf edilmemelidir.

> **Ders sonrası not:** Hoca, 1000 elemanlı `int` dizinin belleği doldurduğunu söyledi. 8086 dönemi C derleyicilerinde `int` 16 bit olduğundan bu dizi $1000 \times 2 = 2000$ byte, yani yaklaşık 2 KB yer kaplar; 1 MB'ı doldurmaz ama tek bir 64 KB'lık kesimin de küçük bir kısmıdır. Hocanın asıl vurgusu gereksiz yer ayırmamaktır.

### 14.3 Segmentli bellek yönetimi

1 MB'lık RAM 0'dan 1 MB'a kadar uzanır ve **segmented memory management** (kesimli bellek yönetimi) ile çalışır: bellek 64k'lık bloklara bölünür ve her biri bir segmenttir (ekrandan, 02:45:00).

Bir adrese erişmek için iki bilgi gerekir:

- **Hangi segmentteyiz?** Bunu segment numarası verir. Kod için bu numara **CS** yazmacındadır. CS 16 bit olduğu için 4 hex basamaktır: `XXXX`.
- **Segmentin neresindeyiz?** Kod kesimi için bunu **IP** (instruction pointer) tutar. IP de 16 bit, yani 4 hex basamaktır.

### 14.4 Fiziksel adres hesabı

Gerçek kipte (real mode) fiziksel adres şöyle hesaplanır (ekrandan, 02:45:00):

$$\text{Fiziksel adres} = \text{CS} \times 16 + \text{IP}$$

Onluk tabanda bir sayıyı 10 ile çarpmak sonuna 0 eklemek demekse, on altılık tabanda bir sayıyı 16 ile çarpmak da sonuna bir 0 eklemek demektir. Sonra IP ile on altılık olarak toplanır.

**Örnek 1:** CS = `2C58H`, IP = `0013H`

```text
  CS x 16  =  2C580H
  + IP     =  00013H
  ---------------------
              2C593H
```

**Örnek 2:** CS = `2C50H`, IP = `0093H`

```text
  CS x 16  =  2C500H
  + IP     =  00093H
  ---------------------
              2C593H
```

> **Ders sonrası not:** Altyazıda sonuç "3 9 5 C" diye geçiyor; bu, sayının sağdan sola okunmasından ya da Whisper bozmasından kaynaklanıyor olmalıdır. Doğru sonuç her iki örnekte de `2C593H`'tir (python ile doğrulandı).

İki örnekte CS ve IP farklı olmasına rağmen fiziksel adres aynıdır. 8086 gerçek kipte çalışırken böyle bir sorun vardır: farklı kod kesimi ve IP çiftleri aynı fiziksel adresi gösterebilir. Yeni nesil işlemciler **korumalı kipte** (protected mode) çalışarak bunun olmasını engeller.

**Soru:** Neden ikisi de aynı fiziksel adresi verdi, tekrar anlatabilir misiniz? **Cevap:** Gerçek kipte fiziksel adres, CS'nin sonuna bir 0 eklenip (on altılıkta 16 ile çarpılıp) IP ile toplanmasıyla bulunur. Bu hesapta farklı CS ve IP çiftleri aynı sonuca çıkabilir; bunun bir sebebi yoktur, sistem böyle tasarlanmıştır. Programcı bu hesabı düzgün yapmazsa, örneğin aynı anda beş farklı program çalışırken kodlar birbirine girebilir. Bu yüzden programcı kesimleri önceden hesaplayıp örtüşmeyecek şekilde düzenlemelidir. Korumalı kipte ise yeni nesil işlemcilerin BIOS'ları ya da işletim sistemleri bunu programcı adına halleder.

> **Ders sonrası not:** Hoca cevabı verirken "kod segmenti 10 ile çarpıp" dedi; kastettiği on altılık tabanda `10H`, yani 16 ile çarpmaktır.

> **Ek bilgi (derste anlatılmadı):** CS'nin 16 ile çarpılması, segmentlerin bellekte 16 byte'lık adımlarla (paragraf) başlayabilmesi demektir. Ardışık iki segment başlangıcı arasında yalnız 16 byte olduğu ve her segment 64 KB uzunluğunda olduğu için segmentler büyük ölçüde üst üste biner; aynı fiziksel adrese çok sayıda CS:IP çiftiyle ulaşılabilmesinin nedeni budur.

## 15. Bellek Hiyerarşisi Piramidi

Hoca, veri saklama birimlerini bir piramit üzerinde çizdi (ekrandan, 02:55:00). Alttan üste:

```text
              /\
             /  \        Yazmaçlar (en hızlı, en küçük)
            /----\
           / Cache\      Önbellek
          /--------\
         /   RAM    \
        /------------\
       /     SSD      \
      /----------------\
     /     HDD / CD     \
    /--------------------\
   /   Manyetik Teyp      \  (en yavaş, en büyük kapasite)
  /------------------------\
```

### 15.1 Manyetik teyp

Piramidin en altında manyetik teypler vardır. Eskiden kullanılan video kasetler ve kaset çalarlardaki bantlar böyledir: bant sarılarak ilerler. Bunlara **sıralı erişimli bellek** (sequential access memory) denir. Çok fazla veri depolanabilir, ama veriye erişmek çok yavaştır.

Hoca sıralı ve rastgele erişimi bir benzetmeyle açıkladı: Kaset çalarda 13 şarkı varsa 11. şarkıyı dinlemek için önce ilk 10'u dinlemek ya da bandı ileri sarmak gerekir; bu sıralı erişimdir. MP3 çalarda ise istenen şarkı açılır ve hemen çalar; bu rastgele erişimdir (random access).

Bankalar hâlâ verilerini manyetik teyplerde saklar. Hoca bunun nedenini sordu.

**Soru (hocadan):** Bankalar böyle bir şeye neden para harcıyor olabilir? **Cevap (bir öğrenci):** Güvenlik için olabilir mi? Hoca bunu doğruladı: Rastgele erişimli bellekte ya da SSD'deki bilgi saniyeler içinde çalınabilir; manyetik teypteki bilgiyi çalmak için bandın dönmesi gerekir, aylar sürebilir. Bu yüzden bankalar güvenlik açısından manyetik teyp kullanır. Kapasite yüksek, erişim hızı çok yavaştır.

**Soru:** Bankaya sızmaya çalışan biri manyetik teyp yüzünden kolay erişemiyorsa, bankalar kendi işlemlerini nasıl bu kadar hızlı yapıyor? **Cevap:** Manyetik teypler yedek (backup) için kullanılır. Bir sızmada asıl tehlike, örneğin hesapta 100 dolar varken bunun 10 bin dolar yapılmasıdır. Hızlı bellekteki (örneğin SSD'deki) verilerin yedeklerle her zaman örtüşmesi gerekir; bir sızmada sistem manyetik teyplerdeki verilerden kurtarılır. Bu tek başına bir güvenlik önlemi değildir, başka önlemler de vardır; ama bazı bankalar yedeklerini bu şekilde tutar.

### 15.2 Üst katmanlar

- **HDD, CD, DVD, Blu-ray:** Kapasitesi yüksek, erişim hızı düşüktür.
- **SSD:** Daha hızlıdır. Ama aynı parayla sabit diske daha fazla veri depolanırken SSD'ye daha az veri depolanır.
- **RAM:** SSD'den çok daha hızlıdır. Hoca 128 GB SSD ile 128 GB RAM'in fiyatlarını karşılaştırmayı önerdi: yukarı çıktıkça kapasite düşer, hız ve maliyet artar.
- **Önbellek (cache):** İşlemcinin içindeki bellek birimidir. İşlemci RAM'e gittiğinde birkaç byte yerine bir blok alıp önbelleğe koyar; böylece sonraki verileri RAM'e gitmeden önbellekten alabilir. Önbellek ne kadar büyükse işlemci o kadar hızlı çalışır. Hoca, bir işlemci serisinde frekanslar aynıyken önbelleği 6 MB ve 8 MB olan iki model arasında yalnız fiyata bakıp ucuz olanı almanın hata olabileceğini söyledi. Kişisel bilgisayarlarda 20 MB'tan büyük önbellek görmediğini ekledi.
- **Yazmaçlar:** Piramidin tepesindedir ve erişimi en hızlı olan birimdir.

**Soru (hocadan):** Piramidin en tepesinde sizce ne vardır? **Cevap:** Yazmaçlar.

Yazmaçların kapasitesi çok küçüktür. 64 bitlik bir yazmaç 8 byte'tır; yeni sistemlerde 100 yazmaç olsa bile toplam 800 byte eder, 1 KB bile değildir. Önbellek ise 20 MB'a kadar çıkabilir. Bu fark, donanım katmanları arasındaki düşüşü gösterir.

> **Ders sonrası not:** Hoca bu hesapta önce "80 byte" dedi, hemen ardından "800 byte" diye düzeltti; $100 \times 8 = 800$ byte doğrudur.

### 15.3 Piramidin özeti

- Aşağı indikçe **erişim süresi artar**: en alttaki bir byte'a erişme süresi, en üsttekine göre çok daha büyüktür.
- Yukarı çıktıkça **depolama kapasitesi azalır**, **hız artar**.
- En altta terabyte, petabyte düzeyinde veri tutulabilir.

> **Hocanın vurgusu:** Bu piramit hiçbir zaman unutulmamalıdır: nerede ne olduğu, yukarı çıkınca ve aşağı inince ne değiştiği iyi gözlemlenmelidir.

## Örnek Sorular

**Soru 1** (ekrandan, 01:20:00): `10110101B` ikilik sayısı onluk tabanda kaçtır?

> **Çözüm:** $1 \cdot 128 + 0 \cdot 64 + 1 \cdot 32 + 1 \cdot 16 + 0 \cdot 8 + 1 \cdot 4 + 0 \cdot 2 + 1 \cdot 1 = 128 + 32 + 16 + 4 + 1 = 181$.

**Soru 2** (derste sözlü, 01:21:54): Bir byte ile yazılabilecek en büyük sayı kaçtır?

> **Çözüm:** Bütün bitler 1 olduğunda `11111111B` = 255. 0'dan 255'e kadar toplam 256 farklı değer yazılabilir.

**Soru 3** (ekrandan, 01:25:00): $73 + 62$ işlemini ikilik tabanda yapınız.

> **Çözüm:** $73$ = `01001001B`, $62$ = `00111110B`. Toplam `10000111B` = $128 + 4 + 2 + 1 = 135$.

**Soru 4** (ekrandan, 01:30:00 ve 01:35:00): $67 - 21$ işlemini ikilik tabanda önce ödünç alarak, sonra ikiye tümleyenle yapınız.

> **Çözüm:** $67$ = `01000011B`, $21$ = `00010101B`. Ödünç alarak: `00101110B` = 46. İkiye tümleyenle: $-21$ = `11101011B`; `01000011B + 11101011B = 1 00101110B`; taşan 1 atılır, sonuç `00101110B` = 46.

**Soru 5** (ekrandan, 01:40:00): $21 - 67$ işlemini ikiye tümleyenle yapınız. Sonuç işaretli ve işaretsiz sistemde neye karşılık gelir?

> **Çözüm:** $-67$ = `10111101B`. `00010101B + 10111101B = 11010010B`. İşaretli sistemde MSB = 1 olduğu için negatif; ikiye tümleyeni `00101110B` = 46, sonuç $-46$. İşaretsiz sistemde $128 + 64 + 16 + 2 = 210$.

**Soru 6** (derste sözlü, 01:38:24): İkiye tümleyen alırken bire tümleyene eklenen 1, onluk tabandaki 1 mi yoksa ikilik tabandaki 1 mi?

> **Çözüm (derste verilmedi):** 1 sayısının değeri her tabanda aynıdır. Toplama ikilik tabanda yapıldığı için eklenen sayı 8 bitlik ikilik `00000001B`'dir; bu da onluk 1'e eşittir. Yani fark yoktur; önemli olan toplamanın ikilik kurallarla (1 + 1 = 0, elde 1) yapılmasıdır.

**Soru 7** (derste sözlü, 01:47:02): MAC adresindeki iki hex basamak kaç bittir? Kaç farklı MAC adresi olabilir?

> **Çözüm:** Her hex basamak 4 bit olduğundan iki basamak 8 bit, yani 1 byte eder (bir öğrenci doğru cevapladı). Her çift 256 farklı değer alır; altı çift olduğundan $256^6$ farklı adres yazılabilir.

**Soru 8** (derste sözlü, 02:22:01): 16 bit kaç byte, kaç nibble, kaç word'dür?

> **Çözüm:** 16 bit = 2 byte = 4 nibble = 1 word.

**Soru 9** (derste sözlü, 02:30:10): Adı "word" içerdiğine göre PSW (Program Status Word) kaç bittir?

> **Çözüm:** 16 bit. 8086'da bunların 9'u bayrak olarak kullanılır.

**Soru 10** (derste sözlü, 02:39:39): 64k (yani $2^{16}$) on altılık tabanda kaç basamakla yazılır?

> **Çözüm:** 16 bit = 2 byte; her byte 2 hex basamak olduğundan 4 hex basamak (bir öğrenci doğru cevapladı).

**Soru 11** (ekrandan, 02:45:00): CS = `2C58H`, IP = `0013H` ve CS = `2C50H`, IP = `0093H` için fiziksel adresleri hesaplayınız.

> **Çözüm:** $2C58H \times 16 + 0013H = 2C580H + 0013H = 2C593H$; $2C50H \times 16 + 0093H = 2C500H + 0093H = 2C593H$. İki farklı CS:IP çifti aynı fiziksel adresi gösterir.

**Soru 12** (derste sözlü, 02:50:50): Bankalar neden hâlâ manyetik teyp kullanır?

> **Çözüm:** Güvenlik ve yedekleme için. Sıralı erişimli olduğundan veriyi hızla çalmak mümkün değildir; yedekler manyetik teypte tutulur ve bir sızmada sistem bunlardan kurtarılır.

**Soru 13** (derste sözlü, 02:55:08): Bellek hiyerarşisi piramidinin en tepesinde ne vardır?

> **Çözüm:** Yazmaçlar. Erişimi en hızlı, kapasitesi en küçük birimlerdir.

## Dersin Toparlaması

Bu ilk derste Assembly dilinin, makine kodunun sembolik hâli olarak programlama dilleri arasında donanıma en yakın yerde durduğu görüldü. Assembly hakkındaki yaygın yanlışlar (öğrenmesi, okuması, hata bulması zor) tek tek tartışıldı; asıl beklentinin komut kümesi kılavuzunu kullanabilmek olduğu vurgulandı. Hız, az bellek kullanımı ve donanım üzerinde tam denetim ise dilin doğruları olarak anlatıldı. Ardından ikilik, sekizlik ve on altılık sayı sistemleri, taban dönüşümleri, ikilik toplama ve çıkarma, ikiye tümleyen ve işaretli/işaretsiz sayı yorumu örneklerle çalışıldı.

Dersin ikinci yarısında Von Neumann mimarisi, adres/veri/kontrol yolları ve yol çeşitleri, 80x86 ailesinin CISC yapısı ve geriye yönelik uyumluluğu, 8086'nın yazmaçları (veri, işaretçi/indeks, kesim yazmaçları ve PSW) anlatıldı. 8086'nın 20 bitlik adres yoluyla 1 MB belleği 64k'lık kesimlerle yönettiği ve fiziksel adresin $\text{CS} \times 16 + \text{IP}$ ile hesaplandığı gösterildi; farklı CS:IP çiftlerinin aynı adrese düşebileceği vurgulandı. Ders, bellek hiyerarşisi piramidiyle kapandı. Hoca, bir sonraki derste komut kümesi PDF'ine sürekli başvurarak ilerleyeceklerini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
