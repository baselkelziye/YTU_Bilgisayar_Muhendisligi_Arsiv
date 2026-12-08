# Ders 1 Genişletilmiş Notu: Algoritma ve Veri Yapılarına Giriş, Algoritmayı İfade Etme, OBEB, Eratosthenes Kalburu ve Seçmeli Sıralama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Algoritma Sözcüğünün Kökeni
- 2. Algoritma Tasarımı ve Algoritmanın Tanımı
- 3. Bir Algoritmanın Taşıması Gereken Özellikler
- 4. Genel Algoritmik Problemler
- 5. Veri ve Verinin Bellekte Tutulması
- 6. Veri Yapısı Nedir, Neden Gereklidir?
- 7. Neden Algoritma Tasarlarız?
- 8. Algoritmik Program Tasarımı
- 9. Algoritma Tasarım Teknikleri
- 10. Algoritma Hazırlama Süreci
- 11. Algoritmayı İfade Etmek: Sözde Kod
- 12. Algoritmayı İfade Etmek: Akış Diyagramı
- 13. Örnek Problem: En Büyük Ortak Bölen (OBEB)
- 14. Örnek Problem: Eratosthenes Kalburu
- 15. Sıralama Problemi ve Seçmeli Sıralama
- Örnek Sorular

## 1. Algoritma Sözcüğünün Kökeni

Ders, iki ana başlığı tanıyarak başladı: algoritmalar ve veri yapıları. Hoca, yüz yüze derslerde tahtada renkli kalemlerle yaptığı adım adım analizleri çevrim içi ortamda slaytlara taşımaya çalıştığını belirtti.

"Algoritma" sözcüğünün kökü, Ebû Ca'fer Muhammed bin Mûsâ el-Hârizmî'ye dayanır (ekrandan, 00:10:00). Slayttaki bilgiye göre 780'de Harezm'de doğmuş, 850'de Bağdat'ta ölmüştür; İranlı bir gökbilimci ve matematikçidir. O dönemde bilgisayar bilimi diye bir alan yoktu; temel bilim alanları matematik ve astronomiydi. İnsanlar gökyüzünü anlamaya çalışıyor, bunun için hesap sistemleri geliştiriyordu.

el-Hârizmî'nin en bilinen çalışması ikinci dereceden denklemlerin köklerinin hesaplanmasıdır; ortaokulda ezberlenen $ax^2+bx+c=0$ denkleminin diskriminant ile çözümünün nasıl olması gerektiğini ortaya koymuştur. 825 yılında Arapça "Al-jabr" adlı eserini yazmıştır; Türkçedeki "cebir" ve İngilizcedeki "algebra" sözcükleri buradan gelir. Slayta göre bu eser 1300'lerde Latinceye "Algoritmi de numero Indorum" yani "Hint rakamları ile hesap" adıyla çevrilmiştir. "Indorum" Hindistan'ı anlatır; bugünkü 0-9 rakamlarının Hint kökenli olduğu bilinir. el-Hârizmî adının Latince söylenişi "algoritmi" sözcüğüne dönüşmüş ve bütün dünya dillerine "algoritma" olarak geçmiştir. Bu yüzden el-Hârizmî, yazılı olarak bilinen ilk algoritmaları türeten bilim insanı olarak anılır.

> **Ders sonrası not:** Derste çeviri tarihi "1300'ler" ve Latince adı taşıyan eser "Al-jabr" olarak geçti. "Algoritmi de numero Indorum" büyük olasılıkla el-Hârizmî'nin Hint rakamlarıyla hesap üzerine yazdığı ayrı bir aritmetik eserinin 12. yüzyıldaki Latince çevirisidir; "Al-jabr" da büyük olasılıkla 12. yüzyılda ayrıca Latinceye çevrilmiştir.

## 2. Algoritma Tasarımı ve Algoritmanın Tanımı

Algoritma tasarımı için önce bir problem gerekir: kendi başına bir adımda çözülemeyen, çözümü için çeşitli işlemlerin belirli bir sırayla yapılması gereken bir problem. Bir problemin işlemler silsilesi ile çözümünde izlenecek yolun teorik tanımı yapılırsa bir algoritma tasarlanmış olur (ekrandan, 00:15:00). Slayttaki örnekler şunlardır:

- **Bir sayı dizisini sıralamak:** Karışık sıradaki sayıları küçükten büyüğe dizmek. Örneğin öğrenci notlarının nasıl dağıldığını, nerede yığılma ya da boşluk olduğunu görmek için önce sıralama gerekir. Yani bir problemin içinde başka bir problem olabilir; bir algoritma, önce başka algoritmaların çalışmasını gerektirebilir.
- **Haritada iki nokta arasındaki en kısa yolu bulmak:** A noktasından B noktasına sonsuz sayıda rota olabilir; bunların içinden en hızlı ya da en kısa olanı bulmak gerekir. Bunun için haritanın, noktaların ve noktalar arasındaki bağlantıların algoritmaya nasıl tanıtılacağı da düşünülmelidir.
- **Bir işi çözmek için zaman planı yapmak:** "Önce şunu yap, bu biterse bunu yap, öbürü sürdükçe şunu yap" biçiminde bir çalışma planı da bir algoritmadır.
- **Web arama sorgularını yanıtlamak:** Aranan şeyi büyük bir bilgi havuzunda bulmak, alakaya göre sıralamak ve göstermek gerekir. Reklam gibi başka ölçütler de işin içine girdiğinde sıralama birden fazla ölçüte göre yapılır.

Bir algoritma herhangi bir programlama dilinde (Java, C++, C# gibi) kodlanıp gerçeklendiğinde, algoritmanın bu ifadesine **program** denir.

Algoritmanın tanımı slaytta şöyle verildi (ekrandan, 00:20:00):

- Algoritma, belirli bir problemi çözmek için art arda uygulanacak **kesin** direktiflerden oluşan **sonlu** bir kümedir.
- Algoritma, mantıklı ve doğru tüm girdiler için **doğrudur** ve doğru çıktıyı sonlu bir zamanda üretir.
- Bunun dışındaki durumlar algoritma değildir.

Hoca bu tanımı şöyle açtı. Problem belirli olmalıdır; muğlak bir konuda algoritma geliştirilemez. Direktifler kesin olmalıdır; "bazen yap bazen yapma" diye bir adım olamaz. Bazı algoritmalarda rastgelelik vardır, ama orada da "rastgele bir sayı üret" direktifi kesindir; zar oyunu buna örnektir. Direktif kümesi sonlu olmalıdır; sonsuz direktif dizisine algoritma denmez ve algoritmanın mutlaka sonlanması beklenir.

Tanım kümesi de önemlidir. Bir algoritma negatif sayılarda çalışmıyorsa bu bir ön koşul olarak belirtilmelidir; belirtilmezse algoritmanın negatif sayılarda da doğru sonuç üretmesi beklenir. Örneğin asal sayı hesabı negatif sayılar için zaten tanımlı değildir, bu yüzden girdiler düzgün tanımlanmalıdır. Sonuç doğru olmalı ve sonlu zamanda üretilmelidir; "çalışıyor, kıyamet koptuğunda sonucu üretir" denen bir işlem algoritma değildir.

Slayttaki basit örnek diş fırçalamadır: fırçayı al, diş macununu üzerine koy, dişlerini fırçala (bu adım "2 dakika boyunca" ya da "fırçalanmamış diş kalmayana kadar" gibi kesinleştirilebilir), ağzını çalkala, fırçayı temizle, fırçayı ve macunu yerine koy, dur. Baştan sona kesin direktiflerden oluşan sonlu bir işlem kümesi tanımlanmıştır.

## 3. Bir Algoritmanın Taşıması Gereken Özellikler

Literatürde sayılan özellikler şunlardır:

- **Anlaşılırlık (unambiguity):** Adımlar, girdiler ve çıktılar net olmalı ve tek bir anlam taşımalıdır. Bir ifadeyi okuyan kişi "acaba" dememeli, her adımdan tek bir sonuç çıkmalıdır.
- **Girdi (input):** Girdisi olmayan algoritmalar da olabilir; algoritmanın sıfır ya da daha fazla, iyi tanımlanmış girdisi olur.
- **Çıktı (output):** Çıktısız algoritma olmaz; en az bir, iyi tanımlanmış çıktı gerekir.
- **Sonlanma (finiteness):** Belirli bir adımdan sonra algoritma mutlaka durmalıdır.
- **Yapılabilirlik (feasibility):** Algoritma eldeki teknoloji ve imkânlarla gerçekleştirilebilir olmalıdır.
- **Bağımsızlık (independence):** Algoritma herhangi bir programlama diline bağımlı olmamalıdır.

Hoca bağımsızlığı örnekle açıkladı: "Python'da şöyle bir şey var, onu çağırınca hemen oluyor, algoritmamda onu kullanacağım" ya da "yalnız MATLAB'da bir kütüphanesi var, ona göre yazıyorum" denemez. Böyle bir çözüm algoritma değildir; algoritmik çözüm programlama dillerinden tamamen bağımsız ve özgün olmalıdır.

## 4. Genel Algoritmik Problemler

Ders boyunca ve sonraki eğitimde karşılaşılacak genel problem türleri slaytta şöyle listelendi (ekrandan, 00:25:00): sıralama, arama, metin (string) işleme, graf problemleri, kombinatoryal problemler, geometrik problemler, nümerik problemler.

- **Sıralama:** Örneğin not dağılımı analizi için notları küçükten büyüğe sıralamak.
- **Arama:** "Samanlıkta iğne aramak". Bir veri kümesinde aranan şeyi bulmak. 100 ya da 1000 değer varsa tek tek bakmak sorun değildir; ama trilyonlarca web sayfası varsa anahtar kelimeyi karakter karakter kontrol etmek sonlu zamanda bitmez, yani algoritma tanımına uymaz.
- **Metin işleme:** Karakter katarları üzerinde çalışan problemler; arama da bunlardan biridir.
- **Graf problemleri:** Dönem sonuna doğru işlenecek. Harita bir graf olarak modellenir: düğümler noktalar, kenarlar noktaları bağlayan yollardır. Kenarlar üzerinde yolun hızı ya da trafik yoğunluğu gösterilebilir. Böylece en kısa ya da en hızlı yol problemi çözülebilir hâle gelir.
- **Kombinatoryal problemler:** Bir arama uzayındaki olası çözümler içinden en iyisini bulmaya çalışmak (kombinatoryal optimizasyon). Bu dersin kapsamı dışında kalır.
- **Geometrik problemler:** Örneğin bir eğrinin altında kalan alanın hesabı.
- **Nümerik problemler:** İntegral çözümü, ikinci dereceden bir denklemin köklerinin adım adım işlemlerle bulunması.

## 5. Veri ve Verinin Bellekte Tutulması

Veri, algoritmalarımızın işlediği temel elemanlardır: algoritmaya girdi olan, çıktı olan, ara hesaplamalarda kullanılan her şey. Sayısal olabilir, metin (string) olabilir, resim ya da ses olabilir. Resim bizim için görsel, ses bizim için anlamlı bir varlıktır; ama bilgisayarda bunlar da sayısal ifadelere, sinyallere dönüştürülür. Algoritmaların veriyi işleyebilmesi için verinin belirli bir düzende olması gerekir.

Hoca, verinin bilgisayarda nasıl tutulduğunu 32 bitlik bir işaretsiz tamsayı (uint) üzerinden hatırlattı (ekrandan, 00:30:00):

| Gösterim | Değer |
|---|---|
| Uint (32 bit) | `1111573057` |
| Ham veri | `01000010010000010100001001000001` |
| Dörtlü gruplar (slaytta "BCD Kodlama") | `0100 0010 0100 0001 0100 0010 0100 0001` |
| HEX | `42 41 42 41` |
| ASCII | `B A B A` |

Bellekte ya da diskte veri, belirli eşiklerin altında ya da üstünde kalan elektrik sinyalleri (0 V / +5 V) olarak, yani sıfır ve birlerden oluşan uzun bir dizi hâlinde durur. Bitleri dörtlü gruplayınca her grup bir onaltılık basamağa karşılık gelir: `0100` = 4, `0010` = 2, `0001` = 1. Böylece sayı `42 41 42 41` olarak, insanın okumasına daha yakın bir biçimde yazılır. Onaltılık `42` ASCII tablosunda `B`'ye, `41` ise `A`'ya karşılık geldiği için aynı bit dizisi ekranda "BABA" metni olarak da gösterilebilir. Değerler python ile doğrulandı: `1111573057` = `0x42414241`.

Sayı işaretsiz değil de işaretli tamsayı olsaydı bir bit işaret (pozitif ya da negatif) için kullanılırdı; büyüklük için 31 bit kalırdı. Toplam yine 32 bittir ama yazılabilen en büyük mutlak değer küçülür.

Sonraki slaytta bellek ve işlemci görüldü (ekrandan, 00:35:00). Solda R0'dan RF'ye kadar register'lar (anlık değişkenler), ortada program sayacı `pc` (değeri `10`, "index of next instruction", yani sıradaki komutun adresi), sağda ana bellek vardır. Belleğin `00:` satırında `0008 0005` verisi (data), `10:` satırında `8A00 8B01 1CAB 9C02` komutları (program) durur. Bu komutlar "x'e 1 ekle", "çarp", "şu fonksiyonu çağır" gibi işlemler olabilir. Yani bellekte hem veri hem komut bulunur. Makine düzeyinde bunlar okunabilirlik için genellikle onaltılık gösterilir; biz ise algoritmalarda veriyi tamsayı ya da metin olarak kullanırız. Bu konunun ayrıntısı bilgisayar mimarisi dersine bırakıldı.

## 6. Veri Yapısı Nedir, Neden Gereklidir?

Bir algoritma, sonuca ulaşmak için veri üzerinde erişme ve değiştirme gibi işlemler yapar. Bu işlemlerin doğru, hızlı ya da az yer kaplayacak biçimde (amaca göre) yapılabilmesi için verinin organize edildiği biçimlere **veri yapısı** denir. Özetle veri yapısı, bilginin bellekte istediğimiz düzende tutulma biçimidir.

Örnekler derste şöyle anlatıldı:

- **Dizi:** Öğrenci notları gibi aynı türden, üzerinde sırayla gezilebilecek ve "birinci eleman, ikinci eleman, ..., onuncu eleman" diye erişilebilecek veriler için. Gerekirse dinamik dizi de kullanılabilir.
- **Bağlı liste:** Her elemanın bir sonrakini gösterdiği, halkaları birbirine eklenmiş bir zincir gibi bir yapı.
- **Kuyruk ve yığın:** Verilerin belirli bir sırayla verilip alınması gerektiğinde. Buzdolabı benzetmesi: ilk koyduğunuz (tarihi en eski) ürünü önce kullanmak isteyebilirsiniz; ya da en son koyduğunuzu hemen kullanıp ötekileri altta bırakmak isteyebilirsiniz.
- **Hash tabloları, ağaçlar, heap'ler, kümeler, sözlükler:** İlerleyen haftalarda işlenecek.

Veri yapıları bizim oluşturduğumuz mantıksal kurgulardır; arka planda veri yine sıfırlar ve birlerdir.

### 6.1 Seyrek matris örneği

"Tamsayılar, metinler var; veri yapısına ne gerek var?" sorusuna hoca şu örnekle cevap verdi (ekrandan, 00:40:00). Slayttaki maddeler:

- Veri yapıları, verinin etkin olarak saklanması ve işlenebilmesi için gereklidir.
- Doğru yerde kullanıldığında en basit veri yapısı dahi oldukça etkili olabilir.
- $n\times n$ boyutunda bir matris; $n=1000$ gibi küçük bir değer olsa bile, 1. ve n. sütun ile köşegen dışındaki değerler 0 ise: tüm matris için bellekte yer ayrılması ya da yalnız sıfırdan farklı değerlerin tutulması.

Belleğin çok sınırlı olduğu bir problemde, örneğin 1000 düğümlü bir harita ızgarası için $1000\times1000$ matris gerekiyor olsun. Matrisin yalnız 1. sütunu, n. sütunu ve köşegeni dolu, gerisi sıfır; veriler "N" harfine benzer bir desen oluşturur. Bu matris olduğu gibi tutulursa $1000\times1000 = 1.000.000$ gözün değeri saklanır. Çok sayıda sıfır olduğunu bildiğimiz için **seyrek matris (sparse matrix)** diye bir veri yapısı tanımlayıp yalnız dolu gözlerin değerini ve satır-sütun ($i$, $j$) indislerini tutabiliriz.

Hocanın hesabı şöyleydi: birinci sütundan 1000, n. sütundan 1000 değer gelir; köşegen için yaklaşık 1450 değer alınır. Toplam yaklaşık 3450 değer, her biri için iki indis tutulursa 6900 sayı eder. İndisler en çok 1000 olduğu için 32 bit yerine 16 bitle de kodlanabilir. Sonuçta 1.000.000 değer yerine birkaç bin değer tutulur; aynı veri çok daha küçük bir alanda saklanmış olur, yalnızca bir veri yapısı kullanılarak.

> **Ders sonrası not:** Hoca köşegendeki eleman sayısını köşegenin geometrik uzunluğu gibi düşünüp $\sqrt{2}\cdot1000 \approx 1414$ (yuvarlak 1450) aldı. Doğrusu, $n\times n$ matrisin köşegeninde $n = 1000$ eleman vardır. Köşegen, 1. sütun ve n. sütunla iki köşe gözünde kesiştiği için sıfırdan farklı göz sayısı $3\cdot1000-2 = 2998$'dir. Her göz için $(i, j, \text{değer})$ üçlüsü saklanırsa yaklaşık $3\cdot2998 = 8994$ sayı tutulur; bu da 1.000.000'un yaklaşık %0,9'udur. Sonuç (belleğin %1'inden azının yetmesi) değişmez.

## 7. Neden Algoritma Tasarlarız?

Hoca bir arama örneği verdi (ekrandan, 00:45:00). Slayttaki varsayımlar:

- Her satırda 10 kelime olan, 20 satırlık 3000 adet mektubumuz olsun. Toplam 600.000 kelime.
- Belirli bir kelimeyle (slaytta bir kişi adı) eşleşen tüm kelimeleri bulmak, yani kaç kez geçtiğini saymak ya da geçtiği yerleri işaretlemek istiyoruz.
- Her karşılaştırma ("eşit mi, değil mi?") 1 saniye sürsün.
- Kelimeleri A..Z sıralamış olalım.

Adım adım:

1. Toplam kelime: $3000 \times 20 = 60.000$ satır, $60.000 \times 10 = 600.000$ kelime.
2. Düz (kaba kuvvet) çözüm: $i=1$'den 600.000'e kadar döngü kurulur; $i$. kelime aranan kelimeye eşitse adres verilir ya da sayaç bir artırılır. 600.000 karşılaştırma, yani 600.000 saniye gerekir.
3. $600.000 / 3600 \approx 166,7$ saat, yani yaklaşık 7 gün.
4. İkili arama (binary search) kullanılırsa karşılaştırma sayısı $\log_2 600.000 \approx 19,2$, yani yaklaşık 20 saniye olur.

Slayttaki sonuç: sıralı karşılaştırma $1\times600000 \approx 166$ saat, ikili arama $\log_2 600000 \approx 20$ saniye. Her karşılaştırma yine 1 saniye sürer, ama karşılaştırma sayısı o kadar azalır ki bir hafta süren iş 20 saniyeye iner. İkili aramanın karmaşıklığının nasıl hesaplandığı ve neden sıralı dizi gerektirdiği sonraki derse bırakıldı.

> **Hocanın vurgusu:** Ders kapsamında aksi söylenmedikçe bütün logaritmalar 2 tabanındadır; çoğu zaman taban yazılmaz ama $\log_2$ olarak anlaşılmalıdır. Bunun nedeni ikilik tabanda çalışıyor olmamızdır.

**Soru:** Kelimeler A'dan Z'ye sıralıysa, aranan kelimenin baş harfini geçtikten sonra durulabilir; bu daha hızlı olmaz mı? **Cevap:** Haklısınız, ama aranan kelime alfabenin sonlarından bir harfle başlasaydı yine baştan sona bakmak gerekirdi. Algoritmanın en talihsiz durumunda, yani **en kötü durumda**, yine 166 saat sürer. En kötü durum kavramı sonraki derste ele alınacak.

Algoritma tasarlamamızın temel nedeni budur: daha iyi, daha etkin, daha hızlı ya da daha az yer kaplayan çözümler oluşturmak.

## 8. Algoritmik Program Tasarımı

Slayttaki tanımlar (ekrandan, 00:50:00):

- Verilen bir problemin bilgisayar ortamında çözülecek biçimde adım adım ortaya konması ve herhangi bir programlama aracıyla kodlanmasıdır.
- Çözüm için yapılması gereken işlemler hiçbir alternatif yoruma izin vermeksizin ifade edilir.
- Çözüm için yapılması gerekli işlemler, öncelik sıraları göz önünde bulundurularak ayrıntılı bir biçimde tanımlanmalıdır.
- Komutların uygulanabilir olması gereklidir.
- Her algoritmanın sonlanması, çalıştırılan komut sayısının sonsuz olmaması gereklidir.

Yani doğrudan oturup kod yazılmaz; önce düşünülür, çözüm adım adım ortaya konur, görsel olarak ya da sözde kodla ifade edilir, sonra kodlanır. "Ayrıntılı tanım" maddesi alt programları da kapsar: not analizi örneğinde "sırala" diye bir fonksiyon çağırıp onu hiçbir yerde tanımlamazsanız hangi yöntemle sıralanacağı bilinmez; kullanılan her alt programın da algoritması verilmelidir.

## 9. Algoritma Tasarım Teknikleri

İkinci bölüme başlarken hoca, algoritma tasarım tekniklerini (stratejilerini) tanıttı (ekrandan, 01:05:00). Bazı kaynaklarda daha çok ya da daha az teknik görülebilir; bu liste ortalama bir ayrımdır.

| Teknik | Slayttaki örnek |
|---|---|
| Kaba Kuvvet (Brute-Force) | Selection Sort |
| Açgözlü (Greedy) | Prim MST, Dijkstra En Kısa Yol |
| Böl ve Yönet (Divide and Conquer) | Merge Sort |
| Azalt ve Yönet (Decrease and Conquer) | Insertion Sort |
| Değiştir ve Yönet (Transform and Conquer) | Heap Sort |
| Dinamik Programlama | Lineer karmaşıklıkla Fibonacci hesabı |
| Artımlı İyileşme (Iterative Improvement) | Newton metoduyla kök bulma |
| Geri Takip (Backtracking) | Sudoku çözme |

### 9.1 Kaba kuvvet

Akla ilk gelen tekniktir; İngilizcesi brute force'tur ve en çok "brute force atak" diye duyulur: bir şifreyi çözmek için bütün kombinasyonlar tek tek denenir. Önceki bölümdeki arama örneğinde bir hafta süren çözüm tam bir kaba kuvvet çözümüdür: 1'den n'e kadar tek tek bak, tutan yeri işaretle ya da sayacı artır. Kaba kuvvet "zorlamasına" diye değil, düz mantıkla ilerleyen algoritmalar olarak anlaşılmalıdır.

### 9.2 Açgözlü (greedy)

Bir çözüm aşamasında, o an yapılabilecek en iyi hareket neyse o yapılır ve yola devam edilir. Bir sonraki adımda yine aynı strateji uygulanır: şu an en iyisi hangisiyse onu seç ve o yolda ilerle. Bu yerel seçim her zaman genel olarak en iyi (optimum) çözüm olmayabilir, ama bazı tekniklerle en iyi hâle getirilebilir. Örnekler: en küçük kapsayan ağaç (minimum spanning tree) ve Dijkstra'nın en kısa yol algoritması.

### 9.3 Böl ve yönet

Derste iki sıralama yöntemiyle (quick sort ve merge sort) ayrıntılı görülecek. Bir diziyi sıralamak için önce yarısını, sonra yarısının yarısını sıralamaya karar verilir; bu bölme tek eleman kalana kadar sürer. Sonra parçalar "siz şöyle birleşeceksiniz" diye yönetilerek tekrar birleştirilir. Örneğin 10.000 elemanlı bir dizi 5000, 2500, 1250, ... diye bire kadar bölünüp sonra birleştirilir.

Böl ve yönete benzer iki yaklaşım daha vardır:

- **Azalt ve yönet (decrease and conquer):** En güzel örneği insertion sort'tur; neyi azalttığımız ve problem uzayını nasıl yönettiğimiz algoritma anlatılınca görülecek.
- **Değiştir ve yönet (transform and conquer):** Veri başka bir veri yapısına dönüştürülür ve dönüştürülmüş yapı üzerinde iş yapılır. Örneğin bir sayı dizisi heap veri yapısına çevrilir ve heap'in özel işlemleriyle sıralama yapılır (heap sort).

### 9.4 Dinamik programlama

Bu dersin kapsamında ayrıntısına girilmeyecek; veri yapıları ve algoritmalar dersini izleyen algoritma analizi dersinde işlenecek. Örnek: Fibonacci sayıları giriş derslerinde genellikle özyinelemeli (recursive) olarak hesaplatılır, ama bu ne bellek ne zaman açısından etkindir. Doğrusal karmaşıklıkta hesaplamak için dinamik programlama yaklaşımı gerekir.

> **Ek bilgi (derste anlatılmadı):** Saf özyinelemeli Fibonacci aynı alt problemleri tekrar tekrar hesapladığı için üstel sayıda çağrı yapar. Dinamik programlamada her $F(k)$ bir kez hesaplanıp saklanır ya da $F(0)$ ve $F(1)$'den başlanarak sırayla ileri doğru hesaplanır; böylece $F(n)$ için $n$ civarında işlem yeterli olur.

### 9.5 Artımlı iyileşme

Çözüm uzayında bir noktadan başlayıp adım adım daha iyi bir çözüme doğru ilerleyerek gerçek sonuca yaklaşma yaklaşımıdır. Sayısal analiz yöntemlerinde sıkça kullanılır. Örnek: kök bulmak için Newton(-Raphson) yöntemi; kökler iteratif olarak iyileştirilerek bulunur.

### 9.6 Geri takip

Bu ders kapsamında işlenmeyecek. Sudoku çözerken bir boşluğa önce 9 yazılır, buna göre başka yerler 8, 7 olur; bir süre iyi gider ama bir yerde çözüm tıkanır. O zaman 9'u yazdığınız noktaya geri dönülür ve oraya 8 yazılarak başka bir yol denenir. "Bir yere kadar git, olmadıysa geri dön, kaldığın yerden başka bir yolla ilerle" biçimindeki çözümlere geri takip (backtracking) denir.

Hoca, bu listenin kesin bir ayrım olmadığını, bazı kaynaklarda yalnız "kaba kuvvet, açgözlü, böl ve yönet, dinamik programlama" gibi daha kısa listeler görülebileceğini; ama problem çözerken kullanılacak tekniklerin üç aşağı beş yukarı bunlar olacağını söyledi.

## 10. Algoritma Hazırlama Süreci

Bir algoritma hazırlanırken şu adımların izlenmesi beklenir (ekrandan, 01:15:00):

1. **Tasarım (design):** Düşünerek bir tasarım ortaya koymak.
2. **Doğruluğu ispat (validation):** Bu derste ağır matematiksel ispat beklenmez; ama olası bütün girdi türleri için örnek analizler yapılarak algoritmanın doğru çalıştığı gösterilmelidir.
3. **Analiz (analysis):** Verilen örnekler için algoritmanın adım adım işletilmesi.
4. **Uygulama (implementation):** Kodlama.
5. **Test:** Kodun gerçek girdilerle denenmesi.

Analiz yapıldığında tasarımdaki hatalar ortaya çıkar: "negatif sayılar için çalışmıyormuş", "dizinin hep çift sayılardan oluşacağını varsaymıştım, tek sayı gelince çözüm patlıyor" gibi. Bu durumda doğruluk ispatlanamamıştır ve tasarımın değiştirilmesi gerekir. Son iki adım işin kodlama tarafıdır.

> **Hocanın vurgusu:** "Tasarladım, bitti" denmez. Algoritmanın analizi örnekler üzerinde, debug eder gibi adım adım ve dikkatle yapılmalıdır. Sınavlarda da genellikle bir problemin algoritmik çözümünü tasarlamanız, sonra verilen örnekler için analizini yapmanız beklenir. İş kodlamayla bitiyorsa yazılan kod da algoritma gibi test edilmelidir.

## 11. Algoritmayı İfade Etmek: Sözde Kod

Bir algoritmayı ifade etmenin iki temel yolu vardır: sözde kod (pseudo-code) ve akış diyagramı. Hoca, normalde akış diyagramını daha çok kullandıklarını, ama slayt hazırlarken her şeyi çizmek zor olduğu için uzaktan eğitimde sözde kodu daha çok kullanacağını, bu yüzden sözde koddan başladığını söyledi.

### 11.1 Sözde kodun yapısı

Sözde kod, yarı programlama dili yarı konuşma dili mantığıyla algoritmik adımların ifade edildiği gösterimdir (ekrandan, 01:20:00). Slayttaki ilk örnek bir dizinin toplamıdır:

```text
Toplam Hesapla (dizi, toplam,)
Girdi: n sayıdan oluşan dizi
Çıktı: dizi elemanlarının toplam sonucu
for i:=1 to n do
   toplam:= toplam + dizi[i]
end for
```

Girdi ve çıktı tanımlanır. Hoca, "n sayıdan oluşan dizi" ifadesinin yetersiz olduğunu, sayıların tamsayı mı olduğunun da belirtilmesi gerektiğini söyledi. Döngü 1'den n'e kadar dizinin bütün gözlerini gezer ve her adımda $i$. gözdeki değeri (ör. 3, 5, 12, 4) `toplam` değişkenine ekler; `end for` ile döngü biter. İstenirse sonuna `return toplam` eklenir. Sözde kodda her değişkeni ayrıca tanımlamaya gerek yoktur; ilk kullanıldığı yerde tanımlandığı varsayılabilir. Ama değişkenin özel bir başlangıç değeri varsa (ör. 5'ten başlaması gerekiyorsa) bu yazılmalıdır.

Sözde kodda dikkat edilecekler:

- **Veri yapıları tanımlanmalıdır.** Örneğin bir stack kullanılacaksa bunun stack olduğu belirtilmelidir ki stack işlemleri uygulanabilsin.
- **Başlık alanı:** Algoritmanın adı, parametreleri (girdileri), ön ve son koşulları ("yalnız pozitif tamsayılarda çalışır", "şu uzunluktan büyük metinler için tanımsızdır" gibi) ve döndürdüğü değer (tek değer ya da dizi) yazılır.
- **Alt numaralandırma:** 1, 2, 2.1, 2.2 gibi, kelime işlemcide başlık-alt başlık atar gibi numaralandırma yapılabilir. Zorunlu değildir; girintiyle düzgün yazılan adımlar da mantık sırasını gösterir.
- **Değişken adları akıllıca seçilmelidir.** Tek karakterli ya da genel adlar yerine "birinci sayı", "dizinin toplamı" gibi okununca anlaşılan adlar tercih edilmelidir. Hoca, slaytlarda hız için A, B, i, k gibi tek harfler kullandığını, bunun "hocanın dediğini yap, yaptığını yapma" durumu olduğunu söyledi.

### 11.2 Üç temel yapı

Slayttaki ifade (ekrandan, 01:25:00): Yapısal programlama modelini ilk önerdiğinde Edsger Dijkstra, herhangi bir algoritmanın yalnız üç programlama yapısı kullanılarak yazılabileceğini belirtti: **dizilim**, **seçim** ve **döngü**.

- **Dizilim:** Algoritma içindeki yürütme yolunu değiştirmeyen bir ya da daha fazla ifade. Atama, toplama gibi sırayla akan işlem adımları.
- **Seçim:** Bir koşulu değerlendirir ve sıfır ya da daha fazla alternatif yürütür; değerlendirme sonucu hangi alternatifin işletileceğini belirler. En basiti `if`: koşul doğruysa şunları, yanlışsa bunları yap. Hoca `while` döngüsünün koşul kısmını da bir seçim olarak örnekledi: koşul doğru olduğu sürece blok yapılır, koşul yanlış olunca yola devam edilir. Koşulu kontrol eden değişken döngü içinde değişmezse sonsuz döngü oluşur.
- **Döngü:** Bir kod bloğunu tekrarlar. `for` döngüsünde belirli bir başlangıçtan belirli bir bitişe kadar tanımlı bir adımla artan ya da azalan biçimde blok tekrar tekrar işlenir.

> **Ek bilgi (derste anlatılmadı):** Yalnız dizilim, seçim ve döngü ile her hesaplanabilir akışın yazılabileceğini gösteren sonuç literatürde büyük olasılıkla Böhm-Jacopini teoremi (1966) olarak bilinir; Dijkstra bu fikri "goto" kullanımına karşı yapısal programlama savunusunda yaygınlaştırmıştır.

### 11.3 Ayrıntılı sözde kod örneği

Slayttaki örnek (ekrandan, 01:30:00); solda açıklama etiketleri vardır: algoritma başlığı, amacı, koşullar, çıktı, ifade numaraları, karar ifadesi, döngü ifadesi, sıradaki ifade.

```text
Algorithm sample (pageNumber)
This algorithm reads a file and prints a report.
   Pre    pageNumber passed by reference
   Post   Report Printed
          pageNumber contains number of pages in report
   Return Number of lines printed
1 loop (not end of file)
   1 read file
   2 if (full page)
      1 increment page number
      2 write page heading
   3 end if
   4 write report line
   5 increment line count
2 end loop
3 return line count
end sample
```

Algoritmanın adı `sample`, girdisi sayfa numarasıdır. Amaç genellikle yorum gibi yazılır. Ön koşul, `pageNumber`'ın değer olarak değil referans olarak geçirilmesidir. 1.2.1 numaralı ifade, 1. ifadenin (döngü) içindeki 2. ifadenin (karar) içindeki 1. ifadedir. Döngü dosyanın sonuna kadar sürer: dosya okunur; sayfa dolduysa sayfa numarası artırılır ve sayfa başlığı yazılır; `end if` ile karar kapanır; rapor satırı yazılır ve satır sayacı artırılır. Açılan her yapı (`loop`, `if`) bir `end` ile kapanmalıdır. Bu örnek oldukça sözeldir; kendi sözde kodlarımızda daha çok matematiksel ifadeler ve atamalar görülür.

### 11.4 Sözde kod gösterim kuralları

- **Atama:** Pascal notasyonundaki `:=` kullanılabilir (ör. `max := 1000`); eşitlikle karışmaması için böyle yazılır. Daha da iyisi ok kullanmaktır: `sum ← sum + newItem`.
- **Eşitlik kontrolü:** Tek `=` ile yazılır. C'deki `==` gibi dile özgü operatörler kullanılmaz; sözde kod dilden bağımsızdır.
- **Seçim:** `if koşul then ... end if` ya da `if koşul then ... else ... end if`.
- **Döngüler:**
  - `while koşul do ... end while`: koşul doğru olduğu sürece blok çalışır.
  - Önce bir kez çalışıp sonra koşulu kontrol eden döngü (en az bir kez çalışır).
  - `repeat ... until koşul`: koşul sağlanana kadar blok tekrarlanır.
  - `for i := 0 to n-1 do ... end for`: başlangıç, bitiş ve artım tanımlanır; artım yazılmazsa 1 kabul edilir.
- **Dizi indisi:** Köşeli parantez kullanılır: `A[i]`, `AVG[i+3]`.

`for` örneği: $n=5$ ve döngü 0'dan $n-1$'e kadarsa $i = 0, 1, 2, 3, 4$ için blok çalışır. $i$ 5 olduğunda $i \le n-1$ koşulu sağlanmaz ve döngüden çıkılır; $i = n$ için işlem yapılmaz.

### 11.5 Dizinin toplamının formal sözde kodu

Önceki örneğin daha formal hâli (ekrandan, 01:35:00):

```text
Algoritma ToplamHesapla (dizi)
        Verilen dizinin elemanlarının toplamını hesaplar
        Girdi: n elemanlı tamsayı dizisi
        Çıktı   dizinin elemanlarının toplam değeri
1 toplam := 0
2 for i := 1 to n do
        1 toplam := toplam + dizi[i]
3 endfor
4 return toplam
end ToplamHesapla
```

Adı, parametresi, amacı, girdisi (tamsayı dizisi), çıktısı tanımlanmış; `toplam` sıfırlanmış, satırlara numara verilmiştir. Artım yazılmadığı için $i$ birer birer ilerler: 1. göz toplama eklenir, $i$ artar; 2. göz eklenir, ...; $n$. göz eklenir, $i$ $n+1$ olur, koşul sağlanmaz ve döngüden çıkılır. `return toplam` ile toplam, algoritmayı çağıran yere tamsayı olarak döndürülür ve algoritma biter.

**Soru:** Parametre olarak $n$ bilerek mi yazılmadı? **Cevap:** Hayır, yalnız dizi yazıldı; burada dizinin boyutunu da yanında taşıyan bir veri yapısı olduğu varsayılıyor. Ama "n elemanlı tamsayı dizisi" dendiği için `ToplamHesapla(dizi, n)` biçiminde $n$'yi de girdi olarak vermek daha doğru ve güzel olur.

Hoca, internette de pek çok sözde kod görüleceğini, gösterimlerin birbirinden biraz farklı ama birbirine yakın olduğunu belirtti.

## 12. Algoritmayı İfade Etmek: Akış Diyagramı

Normalde daha çok kullanılması beklenen gösterim akış diyagramlarıdır (akış şemaları). Akış diyagramları geometrik şekillerden oluşur.

<!-- BELİRSİZ: Akış diyagramı sembollerinin slaytı kareye girmedi; şekiller altyazıdaki tarife göre yazıldı. -->

- **Başla / Bitir:** Elips ya da kenarları yuvarlatılmış dörtgen. Her algoritma "Başla" ile başlar ve sonlu olduğu için bir bitiş noktasında biter.
- **Veri girişi:** Bu ekolde delikli kart (punch card) temsili kullanılır. Delikli kartların sol üst köşesinde küçük bir çentik bulunur; kartın hangi tarafının üst ve sol olduğu böylece belli olur ve makineye girdi yüklenirken kartların ters konmaması sağlanır.
- **Veri çıkışı:** Yazıcı çıktısı (printout) temsili. Çıktı ekranda gösterilse de algoritma bir değer üretiyorsa bu sembolle verilir.
- **İşlem:** Atamalar ve diğer işlemler dikdörtgen içinde yazılır.
- **Alt program / fonksiyon:** Fonksiyonun başlangıcı ayrı bir işaretle belirtilir; çağrısı iki paralel kenardan oluşan bir şekille, üstte fonksiyon adı, altta parametreler yazılarak gösterilir.
- **Karar (if):** Bu derste `while` koşullarıyla aynı olsun diye **altıgen** kullanılır. İnternette sıkça görülen eşkenar dörtgen (baklava) Fortran'dan kalma bir alışkanlıktır: Fortran'daki aritmetik IF'te pozitif, sıfır ve negatif için üç çıkış olabildiğinden üç köşeli bir şekil gerekiyordu. Bugün iki çıkış kullanıldığı için altıgen tercih edilir.
- **Koşullu döngü (while):** Koşul doğru olduğu sürece kutudaki işlemler yapılır ve koşula geri dönülür; koşul yanlış olunca yola devam edilir. Yer varsa her işlem ayrı kutuya yazılmalı, yer darsa birkaç atama tek kutuda yazılabilir.
- **for döngüsü:** Başlangıç ($i = 0$), bitiş koşulu ($i < n$) ve artım ($i$ bir artar) birlikte gösterilir. $i < n$ yazıldığında C'deki gibi sıfırdan başlayan indislerde son işlenen eleman $n-1$'dir; $i = n$ olunca koşul yanlış olur ve döngüden çıkılır. Döngünün sonu küçük bir üçgenle ("end") işaretlenir. Bu üçgen bütün döngülerde beklenir ama genellikle unutulur.

> **Hocanın vurgusu:** Karar sembolünün çıkış kolları mutlaka T/F (ya da D/Y) ile etiketlenmelidir. Etiket yoksa hangi kolun koşul doğruyken, hangisinin yanlışken çalışacağı anlaşılamaz; kodlama da analiz de yapılamaz. Sınavlarda bu yüzden boşuna puan kaybetmeyin.

Dizinin toplamının akış diyagramı derste şöyle anlatıldı (metin olarak):

```text
[Başla]
   |
[toplam ← 0]
   |
[for i = 1 .. n] ---(döngü bitti)---> (çıktı: toplam) --> [Bitir]
   |
[toplam ← toplam + dizi[i]]
   |
(for başına dön)
```

Hoca derste slayttaki döngü sınırlarını yerinde düzeltti ($i$ 1'den $n$'e kadar) ve bu diyagramda da döngü sonu üçgenini koymadığını belirtti. Bu akış sonlu sayıda adımdan oluşur, bir döngü içerir, belirli bir başlangıcı ve bitişi vardır; akış diyagramı istendiğinde bu tür çıktılar beklenir.

## 13. Örnek Problem: En Büyük Ortak Bölen (OBEB)

### 13.1 Ortaokul yöntemi

Problem: iki doğal sayı $m$ ve $n$'nin en büyük ortak bölenini (OBEB) bulmak. Ortaokulda öğrenilen yöntem:

1. Birinci sayının asal çarpanlarını bul ve yaz.
2. İkinci sayının asal çarpanlarını bul ve yaz.
3. Ortak asal çarpanları bul (ör. halkaya al).
4. Ortak asal çarpanları çarp; çarpım OBEB'dir.

**Soru:** Bu bir algoritma mı? **Cevap:** Problem tanımlıdır ve sonlu adımda çıktı üretir, ama 1. ve 2. adımlar "asal çarpanlara ayır" diye bir alt program çağırır ve bunun nasıl yapılacağı tanımlanmamıştır. Kullanılan her alt programın tanımlanması gerektiği için bu hâliyle tam bir algoritma sayılmaz. 3. adım da (ör. çarpanlar 2, 3, 5 ve 3, 5, 7 ise ortaklar 3 ve 5) karşılaştırmalarla ya da bir kesişim (intersection) alt programıyla yapılabilir; o da tanımlanmalıdır. 4. adım kolaydır: bir döngüyle ortak çarpanlar çarpılır ($3 \times 5 = 15$). Asal çarpanlara ayırma tanımlansa bile bu yöntem etkin bir algoritma değildir.

### 13.2 Öğrenci önerisi

Aradan sonra hoca daha iyi bir yöntem sordu. Bir öğrenci, 2'den küçük sayıya kadar her sayının iki sayıyı da bölüp bölmediğine bakmayı önerdi. Hoca bunun aslında yine ortak bölenleri bulmak olduğunu, ortaokul yönteminin farklı bir dille ifadesi olduğunu ve biraz iyileştirme getirse de yeterince hızlı olmadığını söyledi. $60$ ve $24$ için 2, 3, 4, 6, ... diye 24'e kadar gidilmesi gerekir. Paralel çalıştırma önerisine de bu dersin tek başlangıçtan tek bitişe giden sıralı algoritmalarla ilgilendiği, paralel algoritmaların kapsam dışı olduğu cevabı verildi.

### 13.3 Öklid algoritması

Öklid, MÖ 300 civarında "Elements" kitabında bu algoritmayı tanımlamıştır. Temel eşitlik:

$$\text{obeb}(m, n) = \text{obeb}(n,\ m \bmod n)$$

İkinci parametre birinci parametrenin yerine, mod sonucu ikinci parametrenin yerine konur ve bu, ikinci sayı 0 olana kadar tekrarlanır. Bir sayının 0 ile OBEB'i kendisidir:

$$\text{obeb}(m, 0) = m$$

**Örnek 1:** $\text{obeb}(60, 24)$

1. $60 \bmod 24$: $60 - 2\cdot24 = 12$. Yani $\text{obeb}(60,24) = \text{obeb}(24, 12)$.
2. $24 \bmod 12 = 0$. Yani $\text{obeb}(24,12) = \text{obeb}(12, 0)$.
3. $\text{obeb}(12, 0) = 12$.

Sonuç 12; 24 adım yerine 3 adımda bulunur.

**Örnek 2:** $\text{obeb}(1785, 546)$

1. $1785 \bmod 546 = 147$ ($546$, $1785$'in içinde 3 kez var). $\text{obeb}(546, 147)$.
2. $546 \bmod 147 = 105$ (3 kez). $\text{obeb}(147, 105)$.
3. $147 \bmod 105 = 42$ (1 kez). $\text{obeb}(105, 42)$.
4. $105 \bmod 42 = 21$ (2 kez). $\text{obeb}(42, 21)$.
5. $42 \bmod 21 = 0$. $\text{obeb}(21, 0) = 21$.

Sonuç 21. Her adımda arama uzayı daralır. Sayılar büyük asallar içerdiğinde kaba yöntemler milyonlarca işlem gerektirebilir; Öklid algoritması çok az adımda biter. Sonuçlar python ile doğrulandı.

> **Ders sonrası not:** Hoca ikinci örnek için "6 adımda, 6 mod işlemiyle" dedi. Zincirde $\text{obeb}(21,0)$ dahil 6 OBEB ifadesi vardır, ama yapılan mod işlemi sayısı 5'tir.

### 13.4 Sözde kod ve akış diyagramı

<!-- BELİRSİZ: OBEB slaytı kareye girmedi; adımlar ve akış diyagramı altyazıdaki anlatımdan kuruldu. -->

Slaytın sol sütunundaki adım adım ifade:

```text
1. n = 0 ise m'yi döndür ve dur.
2. m'yi n'ye böl, kalanı r'ye ata.
3. n'nin değerini m'ye, r'nin değerini n'ye ata. 1. adıma git.
```

1785 ve 546 için: kalan 147 bulunur; $n$'nin değeri (546) $m$'ye, $r$'nin değeri (147) $n$'ye atanır ve 1. adıma dönülür.

Sağdaki akış diyagramının metin karşılığı:

```text
[Başla]
   |
(oku: m, n)
   |
<n ≠ 0 ?> --F--> (çıktı: m) --> [Bitir]
   | T
[r ← m mod n]
[m ← n]
[n ← r]
   |
(koşula geri dön)
```

Hoca sağdaki akış diyagramını daha okunaklı bulduğunu söyledi: $n$ sıfır olmadığı sürece kalan bulunur ve sayılar kaydırılır; $n$ sıfır olunca döngüden çıkılır ve $m$ döndürülür.

> **Hocanın vurgusu:** Grafik gösterimler, akış diyagramları problemi anlamayı her zaman kolaylaştırır. Ama çok büyük fonksiyonlar ya da kod blokları varsa hızlı yazmak için sözde kod daha uygun olabilir.

**Soru:** $r$ nerede tanımlandı? **Cevap:** İlk kullanıldığı yerde, $r \leftarrow m \bmod n$ atamasında tanımlanmış olur; istenirse başta $r \leftarrow 0$ gibi bir ilk değer de verilebilir.

## 14. Örnek Problem: Eratosthenes Kalburu

Problem: verilen bir $n$ sayısına kadar olan asal sayıları bulmak. Asal sayı, 1 ve kendisinden başka sayıya bölünmeyen sayıdır.

Derste öğrenciler önce fikir verdi. Bir öğrenci, çift sayıların asal olamayacağını, bu yüzden yalnız tek sayılar için bir döngü kurmayı önerdi; hoca bunun 100'e kadar sayıların yarısını baştan elemek olduğunu söyledi. Başka bir öğrenci, katların sayının karesinden başlanarak işaretlenebileceğini hatırlattı. Hoca bu fikirlerin, Eratosthenes'in kalburu (sieve of Eratosthenes) olarak bilinen antik algoritmanın parçaları olduğunu gösterdi. 1 her sayıyı böldüğü için listeye alınmaz.

### 14.1 $n = 100$ için adım adım

Hoca 2'den 100'e kadar sayıları ekranda bir tabloya koyup boyayarak gösterdi:

1. **2:** İlk görülen sayı asaldır (maviye boyanır). Bir asalın katları asal olamaz: 4, 6, 8, ..., 100 kırmızıya boyanır. Arama uzayı yaklaşık yarıya iner (öğrencinin "bütün çiftleri sil" önerisi tam bu adımdır).
2. **3:** Boyanmamış ilk sayı asaldır. 3'ün ilk katı 6 zaten 2 yüzünden elenmiştir; bu yüzden 3'ün karesi olan 9'dan başlanır. Çiftler zaten elendiği için yeni elenenler 9, 15, 21, 27, 33, 39, 45, 51, 57, 63, 69, 75, 81, 87, 93, 99 olur (6'şar artar).
3. **5:** Boyanmamış sıradaki sayı. 10, 15, 20 önceki asallar yüzünden elenmiştir; $5^2 = 25$'ten başlanır. Yeni elenenler 25, 35, 55, 65, 85, 95'tir (45 ve 75, 3 yüzünden zaten elenmişti).
4. **7:** Asaldır; $7^2 = 49$'dan başlanır. Yeni elenenler 49, 77, 91'dir (56, 63, 70, 84, 98 zaten elenmişti).
5. **11:** $11^2 = 121 > 100$ olduğu için burada durulur. Boyanmamış kalan her sayı asaldır.

Sonuçta 25 asal sayı kalır: 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97 (python ile doğrulandı).

**Soru:** Karesinden başladıktan sonra sayının iki katı kadar mı artırılıyordu? **Cevap:** Karesinden sonra o sayının katlarına gidilir; 3 için 9'dan itibaren 3'er 3'er bakmak yeterlidir. Çift katlar 2 yüzünden zaten elendiği için ekranda yeni boyananlar 6'şar artmış görünür.

### 14.2 Sözde kod

<!-- BELİRSİZ: Kalbur sözde kodu kareye girmedi; aşağıdaki biçim altyazıdaki anlatımdan kuruldu. -->

Girdi: $n \ge 2$ olan bir tamsayı (1 için çalışmasının anlamı yoktur). Çıktı: $n$'den küçük ya da eşit bütün asal sayılar.

```text
for p ← 2 to n do
    A[p] ← p
for p ← 2 to ⌊√n⌋ do
    if A[p] ≠ 0
        j ← p * p
        while j ≤ n do
            A[j] ← 0
            j ← j + p
// A dizisinde sıfırdan farklı kalan elemanlar asaldır
```

Önce 2'den $n$'e kadar sayılar bir diziye konur. Sonra 2'den $\sqrt{n}$'e kadar gidilir; $n=100$ ise 10'a kadar gitmek yeterlidir, çünkü 11'e gelindiğinde bütün olası katlar silinmiştir. $A[p] \ne 0$ kontrolü, sayının daha önce silinip silinmediğine bakar: ekranda kırmızıya boyamanın algoritmadaki karşılığı sıfırlamaktır. Ayrı bir "renk" dizisi tutmak da mümkündür, ama tek dizi üzerinde çalışmak daha mantıklıdır. İç döngü sayının karesinden başlayarak $p$'şer artar ve katları sıfırlar.

Slayttaki sözde kodda çıktıyı oluşturan kısım yoktur. Sonuç olarak `A` döndürülebilir ya da bir döngüyle `A`'nın sıfırdan farklı elemanları başka bir diziye kopyalanabilir.

## 15. Sıralama Problemi ve Seçmeli Sıralama

Sonraki derslere hazırlık olarak üç temel sıralama algoritması tanıtılacaktı; bu derste yalnız seçmeli sıralamaya (selection sort) yetişildi.

### 15.1 Sıralama probleminin formal tanımı

- **Girdi:** $n$ sayıdan oluşan bir dizi $\langle a_1, a_2, \dots, a_n \rangle$ (negatif sayılar da olabilir).
- **Çıktı:** Girdinin öyle bir permütasyonu $\langle a'_1, a'_2, \dots, a'_n \rangle$ ki $a'_1 \le a'_2 \le \dots \le a'_n$ koşulu kayıtsız şartsız sağlansın.

Örnek: `8, 2, 4, 9, 3, 6` dizisinde $n = 6$'dır. Çıktı `2, 3, 4, 6, 8, 9` olmalıdır: en küçük eleman başta, en büyük (ya da eşit) eleman sonda.

Hoca diziye renklendirilmiş iki "4" daha ekledi (siyah, kırmızı ve turuncu üç tane 4). Çıktıda dörtler girdideki sırayla (siyah, kırmızı, turuncu) gelebilir, karışık bir sırayla da gelebilir; hepsi sıralama tanımını karşılar. Ancak bazı durumlarda eşit elemanların girdideki sırasının çıktıda da korunması garanti edilmek zorundadır; örneğin iskambil kağıtlarında önce kupaların, sonra maçaların sırasının bozulmaması gerekebilir. Bu durumda tanıma eşit elemanların sırasıyla ilgili ek bir koşul eklenir. Bu özelliğin özel bir adı vardır ve ilerleyen haftalarda üzerinde durulacaktır.

> **Ek bilgi (derste anlatılmadı):** Eşit anahtarlı elemanların girdideki göreli sırasını koruyan sıralama algoritmalarına **kararlı (stable)** sıralama denir.

### 15.2 Seçmeli sıralamanın fikri

Seçmeli sıralama, kaba kuvvet yaklaşımında akla ilk gelen sıralama yöntemidir; sınavda hızlıca bir sıralama yazmak gerektiğinde ya da küçük dizilerde genellikle ilk yazılan budur. Büyük dizilerde genellikle etkin değildir.

Her iterasyonda kalan elemanlar içindeki en küçük eleman (ya da büyükten küçüğe sıralanıyorsa en büyük eleman) seçilir ve sıradaki konuma (swap ile) konur:

1. $n$ elemanın hepsine bakılarak en küçük eleman bulunur; dizinin başındaki elemanla yer değiştirilir. En küçük elemanın başta olduğu garanti edilmiştir.
2. Kalan $n-1$ eleman içinde en küçüğü bulunur ve 2. göze konur. Artık 1. ve 2. elemanların sırasıyla en küçük iki değer olduğu garanti edilmiştir.
3. Kalan $n-2$ eleman için aynı işlem tekrarlanır; son iki eleman karşılaştırılana kadar devam edilir.

Böylece her adımda kalanların en küçüğü yerine konur; son iki eleman da karşılaştırıldığında dizinin tamamı sıralanmış olur ve hiç dokunulmayan son eleman dizinin en büyük elemanı olarak sonda kalır. Hoca bunun tümevarıma benzediğini söyledi; formal ispata bu ders kapsamında girilmeyecek.

### 15.3 Sözde kod

<!-- BELİRSİZ: Selection sort slaytı kareye girmedi; sözde kod altyazıdaki anlatımdan kuruldu. -->

```text
for i ← 0 to n-2 do
    min ← i
    for j ← i+1 to n-1 do
        if A[j] < A[min]
            min ← j
    tmp ← A[i]
    A[i] ← A[min]
    A[min] ← tmp
```

O anda bakılan göz başlangıçta en küçük kabul edilir; kalan bütün elemanlara bakılır ve daha küçüğü varsa onun indisi işaretlenir. Daha küçük yoksa baştaki eleman yerinde kalır. Sonra `tmp` yardımıyla iki göz yer değiştirilir.

### 15.4 Karşılaştırma ve yer değiştirme sayısı

- **Karşılaştırma:** Dış döngü her adımda bir elemanı yerine koyar; iç döngü giderek azalan sayıda karşılaştırma yapar. Toplam karşılaştırma sayısı yaklaşık $n^2/2$'dir.
- **Yer değiştirme:** Swap iç döngüden bağımsızdır, yalnız dış döngü kadar yapılır.

Hoca bunun önemli bir avantaj olabileceğini vurguladı: veriler disk üzerinde, hele teyp (tape) gibi arşiv ortamlarında duruyorsa, iki değeri okuyup geçici alana yazmak ve yerlerini değiştirmek çok maliyetlidir. Yer değiştirme sayısının az ve sınırlı olması garanti edildiği için bu gibi durumlarda seçmeli sıralamayı kullanmak zorunda kalınabilir.

> **Ders sonrası not:** Hoca "n tane yer değiştirme" dedi. Dış döngü $i = 0$'dan $n-2$'ye kadar $n-1$ kez döndüğü için en çok $n-1$ yer değiştirme yapılır. Karşılaştırma sayısı tam olarak $(n-1) + (n-2) + \dots + 1 = n(n-1)/2$'dir; bu da yaklaşık $n^2/2$ eder.

> **Hocanın vurgusu:** Hiçbir algoritma her koşulda en iyi değildir. "İki tane for yaz geç" deyip seçmeli sıralamayı küçümsemeyin; kriterleriniz ve kısıtlarınız yüzünden normalde daha yavaş olan bir algoritma (ör. quick sort yerine selection sort) sizin için daha etkin olabilir.

### 15.5 Örnek: `8, 5, 2, 6, 9, 3, 1, 4, 0, 7`

<!-- BELİRSİZ: Örneğin slaytı kareye girmedi; dizi altyazıdan alındı, adımlar python ile doğrulandı. -->

Dizi 10 elemanlıdır, indisler 0-9'dur.

| $i$ | Kalanlar içindeki en küçük (indis) | Yer değiştirme | Adım sonunda dizi |
|---|---|---|---|
| 0 | 0 (8) | A[0] ↔ A[8] | 0, 5, 2, 6, 9, 3, 1, 4, 8, 7 |
| 1 | 1 (6) | A[1] ↔ A[6] | 0, 1, 2, 6, 9, 3, 5, 4, 8, 7 |
| 2 | 2 (2) | kendisiyle | 0, 1, 2, 6, 9, 3, 5, 4, 8, 7 |
| 3 | 3 (5) | A[3] ↔ A[5] | 0, 1, 2, 3, 9, 6, 5, 4, 8, 7 |
| 4 | 4 (7) | A[4] ↔ A[7] | 0, 1, 2, 3, 4, 6, 5, 9, 8, 7 |
| 5 | 5 (6) | A[5] ↔ A[6] | 0, 1, 2, 3, 4, 5, 6, 9, 8, 7 |
| 6 | 6 (6) | kendisiyle | 0, 1, 2, 3, 4, 5, 6, 9, 8, 7 |
| 7 | 7 (9) | A[7] ↔ A[9] | 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 |
| 8 | 8 (8) | kendisiyle | 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 |

Ayrıntılar:

- $i = 0$: Başlangıçta en küçük 8 kabul edilir. 5 daha küçük, cebe atılır; 2 daha küçük; 6, 9, 3 değil; 1 daha küçük; 4 değil; 0 daha küçük. En küçük 0, indisi 8. 0. ve 8. gözler yer değiştirir. Artık 0'a bakılmaz; arama uzayı 9 elemandır.
- $i = 1$: 5'ten başlanır; 2, 6, 9, 3, 1, 4, 8, 7 içinde en küçük 1 (6. göz). 5 ile 1 yer değiştirir.
- $i = 2$: 2'den küçük eleman yoktur; 2 zaten yerindedir, kendisiyle "boş" bir yer değiştirme yapılır. Bu boş atamayı önlemek için ek bir kontrol (`min ≠ i` ise swap) konabilir; iki tür gerçekleme de görülür.
- $i = 3$: 6'dan küçükler içinde en küçük 3 (5. göz). 6 ile 3 yer değiştirir. Artık 0, 1, 2, 3 yerindedir.
- $i = 4$: 9'dan küçükler içinde en küçük 4 (7. göz). 9 ile 4 yer değiştirir.
- $i = 5$: 6'dan küçük 5 vardır (6. göz); yer değiştirirler.
- $i = 6$: 6. gözdeki 6 yerindedir; kendisiyle yer değiştirir.
- $i = 7$: 9'dan küçük 8, ondan da küçük 7 vardır; en küçük 9. indisteki 7'dir. 7. ve 9. gözler yer değiştirir.
- $i = 8$: 8 yerindedir; kendisiyle yer değiştirir. Son eleman (9) zaten dizinin en büyüğüdür.

Sonuç: `0, 1, 2, 3, 4, 5, 6, 7, 8, 9`.

> **Ders sonrası not:** Hoca $i = 7$ adımında önce "9. indis" dedi, sonra "7. indis ile 8. indisi yer değiştiriyorum" diye söyledi. Doğrusu, en küçük eleman 9. indisteki 7'dir; yer değiştirme 7. ve 9. indisler arasında yapılır.

Bubble sort ve insertion sort sonraki derse bırakıldı.

## Örnek Sorular

**Soru 1** (ekrandan, 00:45:00): Her satırda 10 kelime olan, 20 satırlık 3000 adet mektubumuz olsun. Belirli bir kelimeyle eşleşen tüm kelimeleri bulmak istiyoruz. Her karşılaştırma 1 saniye sürsün ve kelimeler A..Z sıralı olsun. Sıralı karşılaştırma ve ikili arama ne kadar sürer?

> **Çözüm (derste verildi):** Toplam $3000 \cdot 20 \cdot 10 = 600.000$ kelime. Sıralı karşılaştırma: $600.000$ s $\approx 166$ saat ($\approx 7$ gün). İkili arama: $\log_2 600.000 \approx 19,2 \approx 20$ saniye.

**Soru 2** (derste sözlü, 00:42:02): $1000\times1000$ matris yerine seyrek matris yapısıyla 6900 değer tutulursa veri yüzde kaç oranına sıkıştırılmış olur?

> **Çözüm (derste verilmedi):** Hocanın değerleriyle $6900 / 1.000.000 = 0,0069$, yani verinin yaklaşık %0,69'u kadar yer yeterlidir. Köşegen doğru sayıldığında (2998 dolu göz, her biri için iki indis ve bir değer) $8994 / 1.000.000 \approx \%0,9$ olur.

**Soru 3** (derste sözlü, 01:48:46): İki doğal sayının OBEB'ini "asal çarpanlarına ayır, ortak çarpanları bul, çarp" diye bulan yöntem bir algoritma mıdır?

> **Çözüm (derste verildi):** Asal çarpanlara ayırma alt programı tanımlanmadığı için bu hâliyle tam bir algoritma değildir. Tanımlansa bile etkin bir algoritma değildir.

**Soru 4** (derste sözlü, 02:02:59): OBEB bulmak için adım adım işletilebilen, belki kendini tekrar eden daha iyi bir yöntem önerin.

> **Çözüm (derste verildi):** Öklid algoritması: $\text{obeb}(m,n) = \text{obeb}(n, m \bmod n)$, $\text{obeb}(m,0) = m$. $\text{obeb}(60,24) = 12$, $\text{obeb}(1785,546) = 21$.

**Soru 5** (derste sözlü, 02:14:03): Verilen bir $n$ sayısına kadar olan asal sayıları nasıl bulursunuz?

> **Çözüm (derste verildi):** Eratosthenes kalburu: 2'den $\lfloor\sqrt{n}\rfloor$'e kadar, elenmemiş her $p$ için $p^2$'den başlayarak $p$'nin katları elenir; kalanlar asaldır. $n = 100$ için 25 asal kalır.

**Soru 6** (derste sözlü, 02:41:35): `8, 5, 2, 6, 9, 3, 1, 4, 0, 7` dizisini seçmeli sıralama ile sıralayın; her adımdaki yer değiştirmeyi gösterin.

> **Çözüm (derste verildi):** Adımlar 15.5'teki tablodadır. Sonuç `0, 1, ..., 9`; 9 iterasyonda 6 gerçek, 3 boş (kendisiyle) yer değiştirme yapılır.

## Dersin Toparlaması

Bu ilk teorik derste "algoritma" sözcüğünün el-Hârizmî'den gelen kökeninden başlanarak algoritmanın tanımı (kesin, sonlu, doğru girdiler için doğru sonucu sonlu zamanda üreten direktifler) ve taşıması gereken özellikler (anlaşılırlık, girdi, çıktı, sonlanma, yapılabilirlik, dil bağımsızlığı) verildi. Verinin bellekte bit dizileri olarak durduğu ve aynı bitlerin farklı yorumlanabildiği gösterildi. Veri yapısının, veriyi etkin erişim için düzenleme biçimi olduğu seyrek matris örneğiyle; algoritma tasarımının önemi ise sıralı aramanın 166 saat, ikili aramanın 20 saniye sürdüğü örnekle anlatıldı. Ardından tasarım teknikleri (kaba kuvvet, açgözlü, böl ve yönet, dinamik programlama, artımlı iyileşme, geri takip), algoritma hazırlama süreci ve algoritmayı ifade etmenin iki yolu olan sözde kod ile akış diyagramı ele alındı.

Dersin ikinci yarısında bu araçlar örnek problemlere uygulandı: OBEB için ortaokul yönteminin neden yetersiz olduğu ve Öklid algoritmasının birkaç adımda sonuca nasıl ulaştığı, Eratosthenes kalburuyla 100'e kadar asal sayıların bulunuşu, sıralama probleminin formal tanımı ve seçmeli sıralamanın bir örnek üzerinde adım adım işletilmesi. Sonraki derste bubble sort ve insertion sort ile devam edilecek, ardından algoritma karmaşıklığının analizine (en kötü durum, ikili aramanın karmaşıklığı) geçilecek; bağlı listeler daha sonraki haftalarda işlenecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
