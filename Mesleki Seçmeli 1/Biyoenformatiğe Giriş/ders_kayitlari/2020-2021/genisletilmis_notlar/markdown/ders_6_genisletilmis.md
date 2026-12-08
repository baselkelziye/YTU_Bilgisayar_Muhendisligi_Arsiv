# Ders 6 Genişletilmiş Notu: İkili Dizi Hizalama, Nokta Grafikleri (Dot Plot) ve Kaba Kuvvet Yöntemi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. İkili Dizi Hizalama Nedir?
- 2. Protein Dizisi mi, DNA Dizisi mi?
- 3. Benzerlik, Homoloji ve Akraba Dizi Türleri
- 4. Hizalamanın Puanlanması ve Hamming Uzaklığı
- 5. Boşluklu Hizalama ve Evrimsel Yorum
- 6. Hangi Hizalama Daha İyi? Puanlama Şeması
- 7. Dizi Verisinin Türü ve Genel Yaklaşım
- 8. Hizalama Yöntemlerine Genel Bakış
- 9. Alıştırmalar: Uzaklık ve Merkezi Dogma
- 10. Nokta Grafiği (Dot Plot)
- 11. Mutasyon Türleri ve Nokta Grafiğinden Okunan Bilgiler
- 12. Bileşimsel Karmaşıklık
- 13. Nokta Grafiğinde Gürültü Süzme
- 14. Nokta Grafiğiyle Global Hizalama Bulma
- 15. Kaba Kuvvet (Brute Force) Yöntemi
- 16. Dinamik Programlamaya Giriş
- Örnek Sorular

## 1. İkili Dizi Hizalama Nedir?

İkili dizi hizalama (pairwise sequence alignment), biyoinformatiğin en temel işlemidir. Tanımı ekranda şöyle verildi: iki diziyi en yüksek özdeşlik düzeyine ulaşacak biçimde alt alta dizme işlemi; amaç benzerlik derecesini ve homoloji olasılığını değerlendirmektir (ekrandan, 00:10:00).

Bu işlem birkaç amaçla kullanılır:

- İki protein ya da genin yapısal ya da işlevsel olarak ilişkili olup olmadığına karar vermek. Bu iki kavram, daha önce tanıtılan yapısal ve işlevsel biyoinformatik alanlarına karşılık gelir.
- Proteinler arasında ortak olan alanları (domain) ve motifleri bulmak.
- Genom analizi.
- BLAST aramalarının temelini oluşturmak. BLAST ilerideki derslerde ayrıca ele alınacak bir paket ve tekniktir.

Hoca, hesaplama açısından "dizi" dediğimiz şeyin basitçe bir karakter dizisi (character array, string) olduğunu vurguladı. Dersin geri kalanındaki bütün yöntemler bu karakter dizileri üzerinde çalışır.

## 2. Protein Dizisi mi, DNA Dizisi mi?

### 2.1 Protein dizilerinin üstünlükleri

Protein dizileri DNA dizilerinden daha bilgilendirici olabilir; hoca "her zaman değil, ama olabilir" diye altını çizdi. Nedenleri:

- Proteinler 20 harflik bir alfabeyle (20 amino asit) gösterilir, DNA ise 4 harfle.
- Birçok amino asit benzer biyofiziksel özellikler taşır; bu benzerlik puanlamaya katılabilir.
- Kodonlar dejeneredir: örneğin üçüncü konumdaki değişiklik çoğu zaman belirtilen amino asidi değiştirmez. Bu yüzden DNA düzeyindeki bazı farklar protein düzeyinde görünmez.

Örnek olarak, insan beta-globin DNA'sıyla yapılan bir aramanın bu durumda eşleşme bulamayabileceği, protein dizisiyle yapılan aramanın ise birçok eşleşme verebileceği söylendi.

Ekrandaki "Use Protein Sequences for Similarity Searches" slaytı bu noktaları özetler (ekrandan, 00:20:00):

- DNA dizileri protein dizilerinden daha az bilgilendirici olma eğilimindedir.
- DNA bazları ile 20 amino asit karşılaştırıldığında, proteinde rastlantısal benzerlik şansı daha düşüktür.
- Amino asitlerin benzerliği puanlanabilir: mutasyon sayısı, kimyasal benzerlik, PAM matrisi.
- Protein veri bankaları DNA veri bankalarından çok daha küçüktür; bu da daha az rastgele eşleşme demektir.

Hoca PAM (kabul edilmiş nokta mutasyonu) gibi puan matrislerinin sonraki derslerde ayrıntılı ele alınacağını belirtti.

### 2.2 DNA dizilerinin uygun olduğu durumlar

DNA dizileri de bazı durumlarda ikili hizalamada daha bilgilendiricidir:

- Bir veri tabanı aramasında bir DNA dizisinin kimliğini doğrulamak (veri tabanı DNA ise DNA ile aramak daha iyidir; DNA dizisini amino asit dizisine çevirmek de mümkündür).
- Polimorfizm aramak.
- Klonlanmış bir tamamlayıcı DNA (cDNA) parçasının kimliğini incelemek.
- Düzenleyici bölgeleri karşılaştırmak.

## 3. Benzerlik, Homoloji ve Akraba Dizi Türleri

### 3.1 Benzer diziler ilişkilidir

"Benzer biyolojik diziler ilişkili olma eğilimindedir" (ekrandan, 00:15:00). Hesaplama diliyle söylersek, iki DNA karakter dizisi birbirine çok benziyorsa bu iki diziden işlevsel, yapısal ve evrimsel bilgi çıkarabiliriz.

### 3.2 Benzerlik homoloji değildir

> **Hocanın vurgusu:** Sık yapılan hata, dizi benzerliğini homoloji ile aynı şey saymaktır. Benzerlik gözlenen bir durumdur; homolog diziler ise ortak bir atadan türemiş dizilerdir.

Dizi homolojisi, diziler arasındaki evrimsel akrabalığı gösteren genel terimdir.

### 3.3 Ortolog, paralog, ksenolog

Dizilerin akrabalık ilişkisi için kullanılan terimler:

- **Ortologlar:** iki farklı organizmada, bir türleşme olayı sonucunda ortaya çıkmış benzer dizilerdir. İşlev genelde korunur.
- **Paralologlar:** tek bir organizma içinde, bir gen duplikasyonu sonucunda ortaya çıkmış benzer dizilerdir. Bir türdeki gen ailesinin üyeleridir.
- **Ksenologlar:** yatay gen aktarımı olaylarıyla (simbiyoz, virüs vb.) ortaya çıkmış benzer dizilerdir.

Örnek olarak farklı türlerin miyoglobin proteinlerinden kurulmuş bir ağaç gösterildi; bunlar ortologlara örnektir ve evrim kuramına göre bu türlerin ortak atadan türediği varsayılır. İnsan globinlerinde ise beta-globin grubu, alfa-globin grubu gibi paraloglar bulunur. Ortolog ve paraloglar tek bir ağaçta birlikte gösterilebilir. Hoca bu ağaçların nasıl türetildiğini çok daha sonra anlatacağını, ama dersin hizalama yöntemlerinin bu ağaçları kurarken yoğun biçimde kullanıldığını söyledi.

### 3.4 Korunma (conservation)

Korunma, belirli bir konumdaki değişikliğin özgün kalıntının fizikokimyasal özelliklerini korumasıdır; çoğunlukla amino asitler için, daha seyrek olarak DNA için kullanılır. Bir atadan türeyen dizilerde bazı bölgeler değişmeden kalır; bunlara korunmuş bölgeler denir. Benzer dizilerde büyük ölçüde eşleşme olur ama bazı amino asit ya da nükleotitler benzer kimyasal özellikli yer değiştirmeler nedeniyle farklı olabilir. Benzer diziler büyük olasılıkla aynı işleve sahiptir.

## 4. Hizalamanın Puanlanması ve Hamming Uzaklığı

### 4.1 Neden puan?

İki dizinin hizalanması kavramsal olarak basit bir hesaplama problemidir; iki dizi her zaman hizalanabilir ve çok sayıda olası hizalama vardır. Belirli bir hizalamadan söz edebilmek için hizalamaların puanlanması, yani bir ölçü (metric) ile değerlendirilmesi gerekir. En iyi (optimal) hizalama, en çok eşleşmeyi ve en az farkı gösteren hizalamadır.

- Çoğu durumda aynı puanı alan birden fazla çözüm çıkar ve bunlar farklı yorumlanabilir.
- Puanlama şemasındaki değişiklikler hizalamaların sıralamasını değiştirebilir.
- Hizalama göze benzer görünebilir, ama önemli olan onu sayısallaştırmaktır. Derste hem görsel hem sayısal teknikler görülecek.

### 4.2 Hamming (edit) uzaklığı

Dizi benzerliğini belirlemenin en basit yolu iki dizi arasındaki uzaklığı (edit distance) bulmaktır (ekrandan, 00:25:00). Hoca bunu biyoinformatikle ilgisi olmayan iki sözcükle gösterdi: pear ve tear. "Biyoinformatiği bir an unutalım, sözcük benzerliği arıyoruz" diyerek iki sözcüğü karakter karakter hizaladı:

```text
P E A R
  | | |
T E A R
```

E-E, A-A ve R-R eşleşmedir (match); P ile T eşleşmez, bu bir uyumsuzluktur (mismatch). İki sözcüğün farklı olduğu en az harf sayısına Hamming uzaklığı denir ve uyumsuzlukların sayısı toplanarak bulunur. Bu örnekte bir uyumsuzluk olduğu için pear ile tear arasındaki Hamming uzaklığı 1'dir.

## 5. Boşluklu Hizalama ve Evrimsel Yorum

### 5.1 Boşluk kavramı

Biyolojik dizilerde çoğu zaman (ekrandan, 00:30:00):

- farklı uzunluktaki dizileri,
- zaman içinde bazı bölgeleri eklenmiş ya da silinmiş dizileri

hizalamak gerekir. Bu yüzden boşluk (gap) kavramı kullanılır ve boşluk `-` ile gösterilir. İki dizinin ortak atadan geldiğini ve benzer olduğunu bekliyorsak, en azından uzunluklarının da benzer olmasını bekleriz; uzunlukları eşitlemek için boşluk kullanırız.

Ekrandaki örnek "alignment" ve "ligament" sözcükleridir:

```text
A L I G N M E N T
  | | |   | | | |
- L I G A M E N T
```

Burada iki sözcüğün uzunluğu bir harf farklıdır; L, I, G eşleşir, N ile A uyumsuzdur, M, E, N, T eşleşir ve başta bir boşluk vardır.

**Soru:** Biyolojik açıdan düşünürsek boşluk neden oluşur? **Cevap:** Bir öğrenci "mutasyon olabilir" dedi. Hoca türler arasındaki bu tür değişikliklerin mutasyonla açıklandığını ve ileride anlatılacağını söyledi. Bu iki sözcük biyolojik dizi değildir; hoca ayrıca alignment sözcüğünü kablosuz ağ üzerinden gönderirken bazı karakterlerin bozulmasını benzetme olarak kullandı: aynı kavram bilişimde de biyolojide de karşımıza çıkar.

### 5.2 Ata dizi örneği

Ekrandaki evrim örneği (ekrandan, 00:35:00):

```text
Ata dizi:            ABCD
                   /      \
   ACCD (B -> C)            ABD (C -> ø)
   mutasyon                 silme
```

Bir dalda B, C'ye dönüşmüş ve ACCD oluşmuştur; diğer dalda C kaybolmuş ve ABD oluşmuştur. Hoca bunu biyolojik olarak açıkladı: proteinler amino asitlerden oluşur ve amino asitler DNA tarafından kodlanır. Bir dalda bir amino asit herhangi bir nedenle kaybolmuş (silme), diğer dalda bir amino asidin kimyasal yapısı değişmiş (B, C olmuş) olabilir.

ACCD ile ABD'nin ortak atadan geldiğini düşünüp bunu araştırmak istersek uzunlukları eşitlemek için boşluk kullanırız. İki seçenek vardır:

```text
ACCD        ACCD
AB-D   ya   A-BD
```

Basit sayımla bu iki hizalama aynı puanı alabilir. Ama amino asitlerin birbirine dönüşme (mutasyon) olasılıklarından türetilmiş puan matrisleri kullanılırsa farklı puanlar çıkar ve biri daha iyi görülür. Bu matrisler uzun süreli istatistiksel çalışmaların sonucudur; örneğin A'nın S'ye dönüşme olasılığı gibi bütün amino asit değişim olasılıkları bu çalışmalarla belirlenmiştir.

Ardından daha karmaşık iki örnek gösterildi: eşleşme ve uyumsuzluklar içeren bir protein dizisi hizalaması ve çok sayıda boşluk içeren bir DNA dizisi hizalaması. <!-- BELİRSİZ: bu iki örneğin dizileri karelerde görülmedi. -->

### 5.3 Hizalamada dört olası durum

Bir hizalama şunlardan birini üretebilir:

- İki karakter arasında eşleşme.
- İki karakter arasında uyumsuzluk. Buna yer değiştirme (substitution) ya da mutasyon da denir.
- Birinci dizide boşluk: birinci dizideki bir karakterin silinmesi (deletion) olarak düşünülebilir.
- İkinci dizide boşluk: birinci diziye bir karakter eklenmesi (insertion) olarak düşünülebilir.

Hoca, silme yerine bir biyokimyasal tepkimeyle önceden olmayan bir amino asidin diziye eklenebileceğini de belirtti.

## 6. Hangi Hizalama Daha İyi? Puanlama Şeması

İki nükleik asit dizisi verildi: ACGGACT ve ATCGGATCT. İki geçerli hizalama şöyledir (ekrandan, 00:40:00):

```text
Hizalama 1:
A - C - G G - A C T
|   |   |       | |
A T C G G A T - C T

Hizalama 2:
A T C G G A T C T
|   | | |     | |
A - C G G - A C T
```

Hoca slaytta boşlukların alt çizgi değil tire ile gösterilmesi gerektiğini düzeltti.

**Soru:** Hangisi daha iyi bir hizalamadır? **Cevap:** Bir kısım öğrenci birinci, bir kısmı ikinci dedi. Hoca, bir ölçü olmadan yalnız gözle tahmin yapıldığını ve her zaman belirsizlik kalacağını söyledi. Önce Hamming uzaklığı ile karşılaştırmayı önerdi, sonra basit bir puanlama şeması tanımladı:

- Eşleşme: +2
- Uyumsuzluk: -1
- Boşluk: -2

Bu şemayla iki hizalama satır satır puanlanır (ara adım eklendi):

| | Eşleşme | Uyumsuzluk | Boşluk | Puan |
|---|---|---|---|---|
| Hizalama 1 | 5 (A, C, G, C, T) | 1 (G-A) | 4 | $5\cdot 2 - 1 - 4\cdot 2 = 1$ |
| Hizalama 2 | 6 (A, C, G, G, C, T) | 1 (T-A) | 2 | $6\cdot 2 - 1 - 2\cdot 2 = 7$ |

Hoca puanları sesli toplarken bir yerde yanıldığını söyleyip yeniden saydı; sonuç birinci hizalama için 1, ikinci hizalama için 7'dir. Python ile yapılan sayım da aynı sonucu verir.

> **Hocanın vurgusu:** Artık elimizde kesin bir ölçü var. "Daha iyi görünüyor" gibi ifadeler kullanmıyoruz; bu ölçüye göre ikinci hizalama birinciden daha iyidir.

## 7. Dizi Verisinin Türü ve Genel Yaklaşım

**Soru:** Amino asit ve DNA dizileri sayısal veri midir, kategorik veri mi? **Cevap:** Kategoriktir. Hoca, kategorik verinin değerlendirilmesinde istatistikteki özel yöntemlerin gerektiğini hatırlattı.

DNA ya da amino asit dizileri, bazı özellikleri kullanılarak sayı dizilerine çevrilebilir; bu durumda sayısal veri üzerinde çalışan algoritmalar da kullanılabilir. Ancak bu dersin o anki kapsamında değildir; derste daha çok karakter dizileri (string) üzerinde çalışan algoritmik teknikler ele alınır.

Diğer noktalar:

- Puan benzerlik derecesini yansıtır.
- Hizalamalar global ya da yerel (local) olabilir.
- Hizalamanın rastlantıyla oluşma olasılığı tahmin edilir; bu, elde edilen hizalamanın anlamlı olup olmadığına dair bir istatistiksel analizdir.

İkili hizalamaya genel yaklaşım ekranda üç adımla verildi (ekrandan, 00:50:00):

- İki dizi seç.
- Puan üreten bir algoritma seç.
- Boşluklara (ekleme, silme) izin ver.

## 8. Hizalama Yöntemlerine Genel Bakış

Dört temel hizalama yöntemi vardır (ekrandan, 01:10:00):

- **Görsel (nokta grafiği, dot plot):** öznel bir yöntemdir; ilk ele alınacak tekniktir.
- **Kaba kuvvet (brute force):** çok basit bir yöntemdir.
- **Dinamik programlama:** optimizasyon için çok iyi bilinen bir algoritmadır; pairwise hizalamada nasıl kullanıldığı ayrıntılı işlenecektir.
- **Kelime tabanlı (k-tuple):** sezgisel (heuristic) yaklaşımlar.

Nokta grafiği 1970'te Gibbs ve McIntyre tarafından önerilmiştir ve iki dizi arasındaki hizalamanın grafik gösterimini oluşturur. Hoca iki temel kaynak gösterdi ve özgün makaleyi tarayıcıda açtı: "The Diagram, a Method for Comparing Sequences: Its Use with Amino Acid and Nucleotide Sequences", European Journal of Biochemistry, cilt 16, sayı 1, Eylül 1970 (ekrandan, 00:55:00). Makale ücretsiz erişimlidir; hoca eski ama yararlı bir makale olduğu için okunmasını önerdi. İkinci kaynak bu çalışmanın sonradan yayımlanmış genişletilmiş bir devamıdır.

## 9. Alıştırmalar: Uzaklık ve Merkezi Dogma

Aradan sonra hoca nokta grafiğine geçmeden önce o ana kadar görülen kavramları pekiştirmek için birkaç örnek çözdü.

### 9.1 Örnek 1: Hamming ve Levenshtein uzaklığı

İki karakter dizisi arasındaki Hamming uzaklığı ve Levenshtein uzaklığı soruldu. Önce iki dizi hizalanır: hoca bir tablo kullanarak birinci diziyi yazdı, altına ikinciyi yazdı ve birinciyi boşluklarla ikincinin uzunluğuna uzattı. Hamming uzaklığı uyumsuzluk sayısıdır; Levenshtein uzaklığı ise buna boşlukların da eklenmesiyle bulunur. Hoca Levenshtein uzaklığını "11 artı bütün boşluklar, 24" diye verdi. <!-- BELİRSİZ: örnek diziler karede görülmedi; Hamming uzaklığının değeri altyazıda net değil (büyük olasılıkla 11), Levenshtein uzaklığı 24 olarak söylendi. -->

> **Ek bilgi (derste anlatılmadı):** Levenshtein uzaklığı, bir diziyi diğerine çevirmek için gereken en az tek karakterlik ekleme, silme ve yer değiştirme sayısıdır. Hamming uzaklığı yalnız eşit uzunluktaki dizilerde tanımlıdır ve yalnız yer değiştirmeleri sayar.

### 9.2 Örnek 2: DNA'dan amino asit dizisine

Bu örnek moleküler biyolojinin merkezi dogmasının basit bir modelidir: verilen DNA'yı RNA'ya kopyala (transcription), sonra genetik kodu kullanarak amino asit dizisine çevir (translation) (ekrandan, 01:15:00).

Verilen DNA:

```text
TCATAATACGTTTTGTATTCGCCAGCGCTTCGGTGT
```

Adımlar:

- **1. Tamamlayıcı DNA:** Her bazı karşılığıyla değiştir: G yerine C, C yerine G, T yerine A, A yerine T.
- **2. RNA:** Bütün timin (T) bazlarını urasil (U) yap. Sonuç (ara adım eklendi):

```text
AGUAUUAUGCAAAACAUAAGCGGUCGCGAAGCCACA
```

- **3. Kodonlar:** RNA'yı üçerli gruplara böl:

```text
AGU AUU AUG CAA AAC AUA AGC GGU CGC GAA GCC ACA
```

- **4. Çeviri:** Her üçlüye genetik kod tablosunda bak. AGU serin (S), AUU izolösin (I) olur ve böyle devam eder.

Sonuç (python ile doğrulandı):

```text
S I M Q N I S G R E A T
```

Bu gerçek bir DNA ya da protein değildir; hoca örneği aldığı kitabın yazarının adının bu diziye gömüldüğünü söyledi (dizi "SIMON IS GREAT" diye okunur).

Bu modeli programlamak ödev olarak verildi: herhangi bir DNA dizisini alıp karşılık gelen amino asit dizisini üreten bir program, Perl ya da Python ile. Hoca ödevin amacının bir biyolojik olayı kendi başına modellemenin pratiğini yapmak olduğunu söyledi.

### 9.3 Genetik kod ve dejenerelik

Genetik kod tablosu ekranda gösterildi (ekrandan, 01:20:00). Tablo, birinci harf (satır), ikinci harf (sütun) ve üçüncü harfe göre 64 kodonun hangi amino aside karşılık geldiğini verir; yanında tek harfli kısaltmalar listelenir:

| Kısaltma | Amino asit | Kısaltma | Amino asit |
|---|---|---|---|
| A = Ala | Alanin | M = Met | Metiyonin |
| C = Cys | Sistein | N = Asn | Asparagin |
| D = Asp | Aspartik asit | P = Pro | Prolin |
| E = Glu | Glutamik asit | Q = Gln | Glutamin |
| F = Phe | Fenilalanin | R = Arg | Arginin |
| G = Gly | Glisin | S = Ser | Serin |
| H = His | Histidin | T = Thr | Treonin |
| I = Ile | İzolösin | V = Val | Valin |
| K = Lys | Lizin | W = Trp | Triptofan |
| L = Leu | Lösin | Y = Tyr | Tirozin |

Tablodan bazı örnekler: UUU ve UUC → Phe; UCU, UCC, UCA, UCG → Ser; UAA, UAG, UGA → Stop; AUG → Met; GUU, GUC, GUA, GUG → Val.

Dört bazla toplam $4^3 = 64$ üçlü olasılığı vardır, ama yalnız 20 amino asit kullanılır. Bu fazlalık (dejenerelik) yüzünden kimyasal olarak farklı iki kodon aynı amino asidi verebilir; bazı amino asitler için dört farklı üçlü aynı harfe karşılık gelir. Hoca bunu, vücuttaki hücrelerin aynı malzemeleri (aynı amino asitleri) kullanmasına rağmen farklı hücrelerin ortaya çıkmasıyla ilişkilendirdi.

### 9.4 Örnek 3: Diziyi döndürme ve çerçeve kayması

Örnek 2'deki dizi bir kalıntı sola döndürülür (baştaki T sona gider) ve çeviri yeniden yapılır. Özgün dizi T C A T ile başlarken yeni dizi C A T A ile başlar. Kodonlar şöyle olur (ekrandan, 01:25:00):

```text
GUA UUA UGC AAA ACA UAA GCG GUC GCG AAG CCA CAA
```

GUA → Val (V), UUA → Leu (L), UGC → Cys (C), AAA → Lys (K), ACA → Thr (T), UAA → STOP. Böylece önce VLCKT STOP elde edilir; çeviriye devam edilince AVAKPQ gelir. Sonuç öncekinden tamamen farklıdır (python ile doğrulandı).

**Soru:** Burada ne oldu? **Cevap:** Bir mutasyon oldu; buna çerçeve kayması (frameshift) denir. Tek bir harf kaydırılınca bütün okuma çerçevesi değişir. Başka harfler değiştirilseydi de çok farklı sonuçlar alınabilirdi; bazen çok küçük, bazen çok büyük bir değişiklik olur.

### 9.5 Etkisine göre mutasyon türleri

- **Sessiz mutasyon:** hiçbir etkisi yoktur. Genetik kod tablosundaki fazlalık yüzünden bazı değişiklikler hücrenin kimyasına, yapısına ve işlevine yansımaz.
- **Yararlı mutasyon:** örneğin domatesin raf ömrünü uzatmak ya da sebzeleri belirli böceklere veya bakterilere karşı dayanıklı yapmak için bilerek yapılan genetik değişiklikler. Hoca bunun tartışmalı olduğunu ama bir tür yararlı mutasyon sayılabileceğini söyledi.
- **Öldürücü (zararlı) mutasyon:** hücre ya da dokunun işlevsel ve yapısal özelliklerinde yıkıcı bir değişiklik yaratır; kanser bunun örneğidir.

Karakter dizisi açısından ise olan şey ekleme, silme, yer değiştirme ya da çerçeve kaymasıdır.

### 9.6 Örnek 4: Ters işlem

Amino asit tablosundaki fazlalık sayesinde aynı amino asidi birden fazla kodon kodlar. Verilen amino asit dizisi DIK için, bu diziyi üretebilecek bütün DNA dizileri sorulur. Genetik kod tablosu kullanılarak her amino aside karşılık gelen bütün kodonlar yazılır:

- D (Asp): GAU, GAC (2 seçenek)
- I (Ile): AUU, AUC, AUA (3 seçenek)
- K (Lys): AAA, AAG (2 seçenek)

Bunların bütün birleşimleri alınır: $2 \cdot 3 \cdot 2 = 12$ olası dizi. Hoca bunu "moleküler biyolojinin ters dogması" diye adlandırdı: önce RNA, sonra DNA elde edilir. Derste kullanılan modelin tersi uygulanırsa (U → T, ardından tamamlayıcı baz) 12 dizi şöyledir (ara adım eklendi, python ile üretildi):

| RNA | DNA | RNA | DNA |
|---|---|---|---|
| GAUAUUAAA | CTATAATTT | GACAUUAAA | CTGTAATTT |
| GAUAUUAAG | CTATAATTC | GACAUUAAG | CTGTAATTC |
| GAUAUCAAA | CTATAGTTT | GACAUCAAA | CTGTAGTTT |
| GAUAUCAAG | CTATAGTTC | GACAUCAAG | CTGTAGTTC |
| GAUAUAAAA | CTATATTTT | GACAUAAAA | CTGTATTTT |
| GAUAUAAAG | CTATATTTC | GACAUAAAG | CTGTATTTC |

<!-- BELİRSİZ: slayttaki DNA listesi karede görülmedi; tablo derste anlatılan çeviri modelinin tersiyle üretildi. -->

## 10. Nokta Grafiği (Dot Plot)

### 10.1 Matrisi kurmak

Görsel hizalamada ilk adım bir matris kurmaktır. Bir dizinin karakterleri satır başlıklarına, diğer dizinin karakterleri sütun başlıklarına yazılır; diziler DNA ya da amino asit dizisi olabilir. Sonra hücreler tek tek gezilir: satır ve sütun karakteri eşleşiyorsa hücreye bir nokta konur, eşleşmiyorsa boş bırakılır. Eşleşme için bir renk, uyumsuzluk için başka bir renk de kullanılabilir. Önemli olan bir resim, bir örüntü elde etmektir. Hoca nokta grafiğinin bundan ibaret, çok basit bir yöntem olduğunu söyledi. <!-- BELİRSİZ: 3 uzunluklu dizilerle verilen ilk küçük matris örneği karede görülmedi. -->

### 10.2 Örüntüleri okumak

Biraz daha uzun DNA dizileriyle bir animasyon gösterildi; animasyon bütün hücreleri gezerek nokta grafiğini oluşturur. Ortaya çıkan grafikte:

- Köşegen yönündeki nokta dizileri benzerlik örüntüleridir.
- Ters köşegen yönündeki örüntüler de benzerlik gösterir, ama ters sırada. Örneğin bir dizide soldan sağa A G G okunan parça, diğerinde sağdan sola okununca A G G olur; benzer biçimde A G ile G A bir ters örüntü oluşturur.

Yöntem biyoinformatik dışında da kullanılır: iki kitabı (metin biçiminde) biri satıra, diğeri sütuna yazarak karşılaştırmak ve kopya aramak, ya da bir kitabı kendisiyle karşılaştırıp tekrarları görmek mümkündür.

### 10.3 Kendisiyle karşılaştırma (self dot plot)

**Soru:** Ekrandaki iki dizi ne kadar benzer? **Cevap:** Tamamen aynıdır; bu bir kendisiyle karşılaştırma grafiğidir. İpucu, sol üst köşeden sağ alt köşeye kesintisiz bir çizgi olmasıdır.

Bu grafikte ayrıca tekrarlanan örüntüler ve çok sayıda rastgele eşleşme görülür. Rastgele eşleşmelere nokta grafiğinde gürültü denir. Gerçekte beklenen, sol üstten sağ alta tek bir çizgidir.

Farklı bir alandan örnek: bir telekomünikasyon santralinin yaklaşık iki milyon satırlık C kodundan oluşan yazılım modülünün kendisiyle karşılaştırılması. Grafikte çok sayıda örüntü görülür; bunlar tekrarlanan ya da farklı satırlardaki benzer kod bloklarını gösterir. Bu yöntem yazılmış kodun yapısı hakkında anında görsel bilgi edinmek için çok kullanılır.

## 11. Mutasyon Türleri ve Nokta Grafiğinden Okunan Bilgiler

### 11.1 Mutasyon türleri

Nokta grafiğine devam etmeden önce mutasyon türleri hatırlatıldı:

- **Ekleme (insertion):** DNA'da yeni bir yere fazladan baz çiftlerinin eklenmesi.
- **Silme (deletion):** DNA'nın bir bölümünün kaybolması.
- **Yer değiştirme (substitution):** bir bazın başka bir bazla değişmesi (A'nın C olması gibi).
- **Çerçeve kayması (frameshift):** protein kodlayan DNA üç bazlık kodonlara bölündüğü için ekleme ve silmeler geni, mesajı artık doğru aktarılamayacak biçimde değiştirebilir. Etkisi Örnek 3'te görüldü.

### 11.2 Nokta grafiğinin ortaya çıkardıkları

- Ekleme ve silmelerin (indel) varlığı.
- Ters tekrarlar (inverted repeats).
- Kendisiyle karşılaştırmada: kromozomlar arası benzerlik, tandem genler, protein dizisinde tekrarlanan alanlar, düşük dizi karmaşıklığına sahip bölgeler.

Hoca "tandem" sözcüğünün tam olmayan bir tekrar anlamı taşıdığını, iki kişinin birlikte sürdüğü tandem bisikletini de çağrıştırdığını söyledi. Düşük karmaşıklıklı bölgeleri açıklamak için dizi karmaşıklığına geçti (Bölüm 12).

### 11.3 Örnek grafikler

Karmaşıklıktan sonra nokta grafiği örneklerine dönüldü:

- **Ekleme ve silmeler:** Kırılma noktaları içeren bir grafik. Bu çizgi kesintisiz olsaydı sağ üstten sol alta tek bir çizgi olurdu; bu da dizilerin aynı olduğu ama birinin ters çevrildiği anlamına gelirdi. Burada diziler büyük olasılıkla ortak atadan gelir, ama biri ters dönmüştür ve kırılma noktalarıyla gösterilen indel'ler içerir. Bir uygulama, kodlayan bölgelerin (ekzon) ve kodlamayan bölgelerin (intron) sayısını bulmaktır.
- **Benzer ama özdeş olmayan diziler:** bazı tekrarlar, ekleme ve silmeler (indel) içeren bir grafik.
- **Tandem duplikasyon:** DNA'da tandem tekrar, bir nükleotit örüntüsünün iki ya da daha fazla bitişik yaklaşık kopyasıdır; kopyalar tam değil, yaklaşıktır. Grafikte diziler tek bir çizgi gibi devam etmez, bir bölge yinelenmiş görünür. Hoca konuyla ilgili bir makaleyi de kaynak olarak verdi.
- **Tekrarlar ve ters tekrarlar:** aynı dizi içinde tekrar ve ters tekrar.
- **İnversiyon:** diziler normalde tamamen aynıdır, ama bir noktada dizinin bir bölümü ters dönmüştür; nokta grafiği bunu açıkça gösterir.
- **Tekrarlı kendisiyle karşılaştırma:** diziler aynıdır ama çok sayıda tekrar içerir.
- **Birleştirilen diziler (joining):** DNA okunurken çoğu zaman sürekli okunmaz; aynı hücreden bölüm bölüm bilgi çıkarılır ve sonra parçalar birleştirilerek tam DNA elde edilir. Bu grafik iki DNA dizisinin aslında tek bir dizinin parçaları olduğunu ve birleştirilmesi gerektiğini gösterir.
- **Kromozom birleştirmeleri:** Nokta grafikleri aynı dizinin iki farklı birleştirmesini (assembly) karşılaştırmak için de kullanılır. Birinci grafik insan 5. kromozomunun iki ayrı birleştirmesini karşılaştırır; ikincisi 5. kromozomun bir birleştirmesini kendisiyle karşılaştırır ve tekrarlı bölgeleri gösterir; üçüncüsü Y kromozomunu kendisiyle karşılaştırır ve ters tekrarları gösterir.

<!-- BELİRSİZ: bu bölümdeki grafikler karelerde yok; açıklamalar altyazıdan yazıldı. -->

## 12. Bileşimsel Karmaşıklık

### 12.1 Kavram

Bir dizinin bileşimsel karmaşıklığı (compositional complexity) birçok açıdan önemlidir. Modern bilimde karmaşıklığın 30'dan fazla tanımı vardır ve kavram bilgi kuramıyla yakından ilişkilidir.

**Soru:** Bilgi kuramında bir bilgi parçasının karmaşıklığının ölçüsü nedir? Kuramı geliştiren Shannon'dur. **Cevap:** Örneğin entropi. Entropi bir karakter dizisinin ya da bilgi taşıyan herhangi bir dizinin (sayısal dizi de olabilir) karmaşıklığı hakkında fikir verir; rastgeleliğin, örüntünün nasıl değiştiğinin ölçüsüdür.

Dizilerimiz sınırlı sayıda karakterden oluşur: DNA'da 4, amino asit dizisinde 20 karakter. Bileşimsel karmaşıklık dizinin tekrarlılığı ya da düzensizliği hakkında bilgi verir:

- Sonlu bir alfabe üzerindeki tekrarlı diziler basit sayılır.
- Tekrarsız diziler karmaşık sayılır.
- Rastgele diziler en yüksek karmaşıklıkta sayılır; rastgele dizide hiç örüntü yoktur.

Bir simge dizisinin bileşimsel karmaşıklığının sayısal değeri hem alfabe seçimine hem de belirli harflerin kullanılma sıklığına bağlıdır.

Uygulamaları: nükleotit ve protein dizilerinin işlevsel ya da yapısal olarak anlamlı bölümlere ayrılması, genom dizisi açıklaması (annotation), işlevce eşdeğer büyük dizi koleksiyonlarının incelenmesiyle yeni işlevsel özellikler bulunması.

### 12.2 Formül

Derste verilen tanımlardan biri şöyledir:

$$K = \frac{1}{L}\log_N\left(\frac{L!}{\prod_i n_i!}\right)$$

Burada $K$ bileşimsel karmaşıklık, $L$ dizinin uzunluğu, $N$ kullanılan taban (alfabe büyüklüğü), $n_i$ ise $i$. karakterin dizideki sayısıdır (DNA'da A'ların, C'lerin, G'lerin sayısı gibi).

**Soru:** DNA dizisi için $N$ ne olmalıdır? **Cevap:** 4. Amino asit dizisi için 20.

**Soru:** Kendi adınızın bileşimsel karmaşıklığını hesaplamak isteseydiniz $N$ ne olurdu? **Cevap:** 29, çünkü ad Türk alfabesinin harflerinden oluşur.

<!-- BELİRSİZ: formülün slayttaki biçimi karede görülmedi; formül derste verilen tanım ve aşağıdaki 0,449 sonucuyla doğrulandı. -->

Hoca konuyla ilgili üç makaleyi kaynak olarak verdi; makalelerin yaklaşımlarının bu tanımdan farklı olabileceğini, bu tanımı bir ölçü olarak verdiğini söyledi. Aynı dizi için entropi hesaplamak da karmaşıklığı gösterir.

> **Ek bilgi (derste anlatılmadı):** Bu formül büyük olasılıkla Wootton ve Federhen'in tanımladığı karmaşıklık ölçüsüdür. Kesirdeki terim, verilen harf sıklıklarıyla kurulabilecek farklı dizilerin sayısıdır; çok tekrarlı bir dizide bu sayı küçük, dengeli bir dağılımda büyük olur.

### 12.3 Örnek: iki amino asit dizisinin karmaşıklığı

Örnekte iki amino asit dizisinin bileşimsel karmaşıklığı karşılaştırıldı. Amino asit dizisi olduğu için taban $N = 20$ alındı. Birinci dizinin uzunluğu $L = 15$, harf sıklıkları: dört K, iki T, iki R, bir A, bir I, bir E, dört M. Dizide geçmeyen öteki amino asitlerin sıklığı sıfırdır ve $0! = 1$ olduğu için hesaba etkisi yoktur.

- Paydaki faktöriyeller: $4!\,2!\,2!\,1!\,1!\,1!\,4! = 24\cdot 2\cdot 2\cdot 24 = 2304$
- $\dfrac{15!}{2304} = \dfrac{1\,307\,674\,368\,000}{2304} = 567\,567\,000$
- $K_1 = \dfrac{1}{15}\log_{20}(567\,567\,000) \approx \dfrac{1}{15}\cdot 6{,}729 \approx 0{,}449$

Sonuç derste verilen 0,449 ile aynıdır (python ile doğrulandı). İkinci dizi için aynı işlem tekrarlanınca 0,34 bulundu. Buna göre $K_2 < K_1$, yani ikinci dizi birinciden daha az karmaşıktır.

<!-- BELİRSİZ: iki dizinin harfleri ve ikinci dizinin sıklıkları karede görülmedi; birinci dizinin sıklıkları altyazıdan alındı ve 0,449 sonucuyla tutarlı. -->

## 13. Nokta Grafiğinde Gürültü Süzme

### 13.1 Katı ve katı olmayan grafik

Nokta grafiklerinde anlamlı bilgi taşımayan gürültüyü görmek istemeyiz. Bunun için pencereler kullanılır. Hoca iki grafik gösterdi: biri "çok katı (very stringent)" kendisiyle karşılaştırma grafiği, rastgele eşleşmeler süzülmüş; diğeri aynı dizilerin hiç süzülmemiş, "katı olmayan (non-stringent)" grafiği. Süzülmüş grafik çok daha nettir. Stringency (katılık), bir kural ya da standarda göre sıkılık, katılık anlamına gelir.

### 13.2 Kayan pencere

DNA dizilerinde rastgele eşleşme olasılığı 4'te 1, amino asit dizilerinde 20'de 1'dir. Bu rastgele eşleşmeleri süzmek için kayan pencere kullanılır. Yöntem, zaman serilerinde ortalamalarla çalışan hareketli ortalama süzgecine benzer; burada iki karakter dizisinden oluşan nokta grafiği süzülür.

- Pencere içinde eşleşen bazların oranı bir eşik (threshold) olarak belirlenir.
- Yalnız en az belirli sayıda eşleşme varsa nokta konur.
- Genel kural: DNA için daha büyük pencereler kullanılır.
- Tipik değerler: pencere boyu 15, katılık 10. Bu, pencere içindeki 15 karakterden en az 10'unun eşleşmesi gerektiği anlamına gelir.
- 15 karakterin 15'inin de eşleşmesini istemek aşırı katı bir durumdur.

### 13.3 El çizimiyle küçük örnek

Hoca ekrana küçük bir matris çizdi; bir dizi büyük olasılıkla A C C G A, diğeri A G C C ile başlıyordu. Pencere boyu 3, katılık 2 seçildi: üç harflik pencerede en az iki harf eşleşirse pencerenin ortasındaki hücreye nokta konur.

- Pencere birinci satırda soldan sağa kaydırılır. Örneğin "- A C" ile "- A G" karşılaştırılır, ardından "A C C" ile "- A G", "C C G" ile "C C G" gibi üçlüler denenir; hoca bu ilk satırda hiçbir hücreye nokta koymadı.
- Bir satır aşağı inilir ve "A G C" üçlüsü sütun üçlüleriyle karşılaştırılır. "A C C" ile "A G C" karşılaştırmasında iki eşleşme (A ve C) vardır, bu yüzden o hücreye nokta konur.
- Süzme olmasaydı A'nın A ile, C'nin C ile her karşılaşmasında nokta konacaktı; bunlar gürültü sayılır. Pencere 3 ve katılık 2 koşuluyla bu gürültüler kaldırılmış olur.

<!-- BELİRSİZ: el çizimi ve dizilerin tamamı karede yok; adımlar altyazıdan, bozuk yerleri atlanarak yazıldı. -->

### 13.4 Nokta grafiğinin sınırları

- Dizilerin çok benzer olduğu bilinmiyorsa önce nokta grafiğiyle bakılabilir.
- Nokta grafiği görsel ve öznel bir yöntemdir, nesnel değildir.
- Benzerlik derecesini sayısallaştırmaz.
- En iyi hizalama nokta grafiğinden yalnız kısa dizilerde bulunabilir; dizi çok uzunsa bu neredeyse imkânsızdır. Gerçek hizalamayı göstermek için bazı algoritmalar kullanılabilir ama bu zordur.

## 14. Nokta Grafiğiyle Global Hizalama Bulma

Örnek 5'te iki dizi için nokta grafiği çizmek ve bu iki dizi için olası bir global hizalama bulmak istendi. Altyazıdaki hücre hücre okumaya göre birinci dizi (üst satır) DILVDEQ, ikinci dizi (sol sütun) IVQDEQ'dur. <!-- BELİRSİZ: dizilerin slaytı karede yok; diziler altyazıdaki okumadan çıkarıldı ve okunan eşleşmelerle tutarlı. -->

### 14.1 Matrisi doldurmak

Programlama açısından bu iki iç içe döngüdür: satır satır ya da sütun sütun her hücre ziyaret edilir, eşleşme varsa nokta konur, yoksa hiçbir şey konmaz. Süzme yapılmadan elde edilen matris (ara adım eklendi, hocanın okumasıyla uyumlu):

```text
      D  I  L  V  D  E  Q
  I   .  *  .  .  .  .  .
  V   .  .  .  *  .  .  .
  Q   .  .  .  .  .  .  *
  D   *  .  .  .  *  .  .
  E   .  .  .  .  .  *  .
  Q   .  .  .  .  .  .  *
```

I satırında yalnız I sütunu, V satırında yalnız V sütunu, Q satırında yalnız Q sütunu eşleşir; D satırında iki eşleşme (iki D), E ve son Q satırında birer eşleşme vardır.

### 14.2 Örüntüleri izlemek

Önce belirgin örüntü aranır: D-E-Q ile D-E-Q bir köşegen oluşturur, yani bu üç harf kesinlikle alt alta gelmelidir. Sonra köşegenin dışında nereye gidileceğine karar verilir. Doğrudan köşegen bağlantısı olmayan yerlerde, ok yönündeki diziye bir boşluk konur. Hocanın anlattığı izleme büyük olasılıkla şu hizalamayı verir (ara adım eklendi):

```text
D I L V - D E Q
  |   |   | | |
- I - V Q D E Q
```

<!-- BELİRSİZ: hocanın ekranda gösterdiği son hizalama karede görülmedi; yukarıdaki hizalama altyazıdaki adımlara ve matrise göre kuruldu. -->

Ancak bu hizalamanın bir puanı yoktur; gerçekten en iyi hizalama olup olmadığından emin olamayız. Nokta grafiği bize bir hizalama verir ama sayısal bir değerlendirme vermez.

## 15. Kaba Kuvvet (Brute Force) Yöntemi

### 15.1 Fikir

Nokta grafiği en iyi hizalamayı garanti etmez, ama en iyi hizalamayı veren çok bilinen algoritmalar vardır. Uzunluğu $m$ olan bir $x$ dizisi ve uzunluğu $n$ olan bir $y$ dizisi olsun. Boşluklara izin verirsek iki dizi de boşluklarla $m+n$ uzunluğuna genişletilebilir.

Kaba kuvvet en basit ve en sezgisel algoritmadır: bütün olası birleşimleri dener ve hepsini değerlendirir. Çok zaman alır ama yeterli zaman ve bellek verilirse her zaman çalışır.

### 15.2 Karmaşıklık

Hocanın anlattığı biçimde $x$ için $2^{m+n}$, $y$ için $2^{m+n}$ alt dizi belirlenir; toplam karşılaştırma sayısı

$$2^{m+n}\cdot 2^{m+n} = 2^{2(m+n)} = 4^{m+n}$$

olur. Uzunluğu 1000 olan iki dizi için bu $4^{2000}$ karşılaştırma demektir; yüz bin uzunluklu dizilerde karmaşıklık hayal bile edilemez. Bu yüzden yöntem hızla pratik olmaktan çıkar: uygulanabilirse en iyi hizalamayı verir, ama pratikte imkânsızdır.

### 15.3 Örnek: BLOSUM62 ile kaydırarak karşılaştırma

Örnekte iki kısa protein dizisinin en iyi hizalaması soruldu. <!-- BELİRSİZ: diziler altyazıda bozuk ("FYGYK" ve "DGSFW" gibi duyuluyor) ve karede görülmedi. -->

Ölçü olarak sabit puanlar (eşleşme +2, uyumsuzluk -1, boşluk -2 gibi) yerine BLOSUM62 yer değiştirme matrisi kullanıldı. Bu matris, mutasyonların uzun süreli gözlemlerinin ve istatistiksel analizinin sonucudur. Hocanın matristen okuduğu değerler:

| Çift | Puan |
|---|---|
| C - C | 9 |
| C - S | -1 |
| S - S | 4 |
| T - S | 1 |
| K - D | -1 |

Yöntem:

- Diziler boşluklarla eşit uzunluğa getirilir: birinci dizi sağdan, ikinci dizi soldan boşluklarla uzatılır.
- Bir dizi diğerinin üzerinde birer konum kaydırılır; her kaydırmada karşılıklı harfler BLOSUM62'den puanlanır, sarkan uçlardaki harflerin karşısındaki boşluklar (end gaps) -1 ile puanlanır.
- İlk kaydırmada yalnız K ile D karşılaşır; on boşluk ve K-D çifti ile puan -11 bulundu. Sonraki kaydırma -13 verdi; kaydırmalar böyle sürer, son kaydırma -9 verdi.
- En yüksek puanı veren kaydırma, bu puanlama şemasına göre en iyi hizalamadır. Hoca bu dizilerin büyük olasılıkla ortak atadan türediğini söyledi.

<!-- BELİRSİZ: en yüksek puanlı hizalamanın kendisi ve puanı altyazıda anlaşılmıyor. -->

## 16. Dinamik Programlamaya Giriş

Dinamik programlama bilgisayar biliminde çok temel ve çok kullanılan bir algoritmadır; optimizasyonda temel bir yaklaşım olduğu için algoritma derslerinde de işlenir. Hızlı bir algoritmadır ve belirli bir ölçü verildiğinde en iyi çözümü verir.

- Optimizasyon problemlerini bağımsız alt problemlere bölerek çözer; bu böl ve yönet yaklaşımıdır, çünkü küçük problemlerle uğraşmak büyük problemle uğraşmaktan kolaydır.
- Dizi hizalama en iyi alt yapı (optimal substructure) özelliğine sahiptir: alt problem, dizilerin tamamı yerine iki dizinin öneklerinin hizalanmasıdır.
- Her alt problem bir kez hesaplanır ve bir matriste saklanır. Ara çözümler daha sonra kullanılacağı için bellek gerekir.
- En iyi puan, o noktaya kadar hesaplanmış en iyi hizalamaların üzerine kurulur.
- İki dizi uçlarından başlayarak hizalanır ve bütün olası karakter çiftleri hizalanmaya çalışılır. Dinamik programlamanın farklı biçimleri vardır; şimdilik "uçtan başlamak" matrisin sağ alt köşesi anlamına gelir.
- Eşleşme, uyumsuzluk ve boşluk için bir puanlama şeması kullanılır: ya basit bir şema (eşleşme 2 ya da 4, uyumsuzluk -1 ya da 0, boşluk -2 gibi) ya da bir puan matrisi. Boşluk için kullanılan değere boşluk cezası (gap penalty) denir; başka boşluk puanlama yöntemleri sonra ele alınacak.
- En yüksek puan kümesi, diziler arasındaki en iyi hizalamayı tanımlar. DNA'da eşleşme tam eşleşmedir; amino asitlerde mutasyon olasılıkları devreye girer.

> **Hocanın vurgusu:** Dinamik programlama, verilen iki dizi ve belirli bir puanlama şeması için en iyi hizalamayı garanti eder. Bu nesnel bir hizalamadır, öznel değildir; ama bu nesnellik kullanılan puanlama şemasına bağlıdır.

Dinamik programlamanın ayrıntılı uygulaması bir sonraki derse bırakıldı.

## Örnek Sorular

### Soru 1 (ekrandan, 00:40:00)

ACGGACT ve ATCGGATCT dizileri için aşağıdaki iki geçerli hizalamadan hangisi daha iyidir?

```text
A - C - G G - A C T        A T C G G A T C T
A T C G G A T - C T        A - C G G - A C T
```

**Çözüm (derste verildi):** Eşleşme +2, uyumsuzluk -1, boşluk -2 ile birinci hizalama $5\cdot 2 - 1 - 4\cdot 2 = 1$, ikinci hizalama $6\cdot 2 - 1 - 2\cdot 2 = 7$ puan alır. İkinci hizalama daha iyidir.

### Soru 2 (ekrandan, 01:15:00)

TCATAATACGTTTTGTATTCGCCAGCGCTTCGGTGT DNA dizisini RNA'ya kopyalayın, sonra genetik kodla amino asit dizisine çevirin.

**Çözüm (derste verildi):** Tamamlayıcı alınıp T → U yapılınca AGUAUUAUGCAAAACAUAAGCGGUCGCGAAGCCACA elde edilir. Kodonlar AGU AUU AUG CAA AAC AUA AGC GGU CGC GAA GCC ACA, amino asit dizisi SIMQNISGREAT'tir.

### Soru 3 (ekrandan, 01:25:00)

Örnek 2'deki diziyi bir kalıntı sola döndürüp çeviriyi yeniden yapın ve ne olduğunu açıklayın.

**Çözüm (derste verildi):** Kodonlar GUA UUA UGC AAA ACA UAA GCG GUC GCG AAG CCA CAA olur; çeviri VLCKT STOP, ardından AVAKPQ verir. Tek harflik kayma bütün okuma çerçevesini değiştirmiştir: çerçeve kayması (frameshift) mutasyonu.

### Soru 4 (derste sözlü, 01:28:02)

DIK amino asit dizisini üretebilecek bütün DNA dizilerini bulun.

**Çözüm (derste verildi):** D için 2 (GAU, GAC), I için 3 (AUU, AUC, AUA), K için 2 (AAA, AAG) kodon vardır; $2 \cdot 3 \cdot 2 = 12$ dizi çıkar. Liste Bölüm 9.6'daki tablodadır.

### Soru 5 (derste sözlü, 01:52:15)

İki amino asit dizisinin bileşimsel karmaşıklığını hesaplayıp karşılaştırın. Birinci dizi 15 uzunluğundadır ve sıklıkları dört K, iki T, iki R, bir A, bir I, bir E, dört M'dir. <!-- BELİRSİZ: dizilerin harf sırası ve ikinci dizi karede görülmedi. -->

**Çözüm (derste verildi):** $K_1 = \frac{1}{15}\log_{20}\frac{15!}{4!\,2!\,2!\,1!\,1!\,1!\,4!} = \frac{1}{15}\log_{20}(567\,567\,000) \approx 0{,}449$. İkinci dizi için $K_2 \approx 0{,}34$; $K_2 < K_1$, ikinci dizi daha az karmaşıktır.

### Soru 6 (derste sözlü, 02:26:00)

İki dizi için nokta grafiğini çizin ve bu dizilere olası bir global hizalama bulun. <!-- BELİRSİZ: diziler (DILVDEQ ve IVQDEQ) altyazıdan çıkarıldı, slayt karede yok. -->

**Çözüm (derste verildi, son hizalama altyazıdan kuruldu):** Matris Bölüm 14.1'dedir. DEQ köşegeni hizalanır, köşegen dışındaki yerlere boşluk konur ve büyük olasılıkla `DILV-DEQ` / `-I-VQDEQ` hizalaması elde edilir. Puan olmadığı için bunun en iyi hizalama olduğu söylenemez.

## Dersin Toparlaması

Bu derste ikili dizi hizalamanın amacı ve temel kavramları kuruldu. Protein dizilerinin hangi durumlarda DNA dizilerinden daha bilgilendirici olduğu, benzerlik ile homolojinin farkı, ortolog, paralog ve ksenolog terimleri ele alındı. Hizalamanın bir ölçüyle puanlanması gerektiği Hamming uzaklığı, boşluk kavramı ve basit bir eşleşme/uyumsuzluk/boşluk şemasıyla gösterildi; aynı iki dizinin iki hizalamasından hangisinin daha iyi olduğu bu şemayla sayısal olarak belirlendi. Alıştırmalarda merkezi dogma (DNA → RNA → amino asit), çerçeve kayması ve genetik kodun dejenereliği çalışıldı.

Dersin ikinci yarısında görsel yöntem olan nokta grafiği işlendi: nasıl kurulduğu, ekleme/silme, tekrar, ters tekrar, inversiyon ve parça birleştirme gibi örüntülerin nasıl okunduğu, gürültünün kayan pencere ve katılık eşiğiyle nasıl süzüldüğü ve kısa dizilerde global hizalamanın nasıl çıkarıldığı gösterildi. Dizi karmaşıklığı bileşimsel karmaşıklık formülüyle sayısallaştırıldı. Son olarak kaba kuvvet yöntemi ve maliyeti anlatıldı, dinamik programlamaya giriş yapıldı. Dinamik programlamanın hizalamadaki ayrıntılı kullanımı bir sonraki derste sürecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
