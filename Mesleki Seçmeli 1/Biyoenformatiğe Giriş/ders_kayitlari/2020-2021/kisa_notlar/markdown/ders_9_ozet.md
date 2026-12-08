# Ders 9 Çalışma Özeti: Dinamik Programlama ile İkili Dizi Hizalama ve Puanlama Matrisleri

## Genel Konular

- Dinamik programlama (DP) ile ikili dizi hizalama
  - DP, dizi hizalamayı bir matris doldurma problemine çevirir. Yaklaşım nokta grafiğine (dot plot) benzer: bir dizi satırlara, öteki sütunlara yazılır.
  - Üç adım vardır: başlatma (initialization), matris doldurma (matrix fill, scoring) ve geri izleme (traceback, alignment) (ekrandan, 00:15:00).
  - Hesap iç içe iki `for` döngüsüyle yapılır. Geri izleme için her hücrenin değerinin hangi komşudan geldiği bellekte tutulur.
  - Uzunlukları $M$ ve $N$ olan iki dizi için matris $(N+1)\times(M+1)$ boyutundadır.
- Ders örneği (ekrandan, 00:15:00)
  - Dizi 1: `GAATTCAGTTA` ($M = 11$), dizi 2: `GGATCGA` ($N = 7$). Matris $8 \times 12$ olur.
  - Puanlama: eşleşme $+5$, uyuşmazlık $-3$, boşluk (gap) $w = -4$. Hoca bu değerlerin keyfi seçildiğini, biyolojik bir dayanağı olmadığını söyledi.
- Global hizalama (Needleman-Wunsch, 1970)
  - İki dizinin bütün kalıntılarını (residue) uçtan uca hizalamaya çalışır (ekrandan, 00:20:00).
  - Başlatma: $S_{i,0} = i\,w$, $S_{0,j} = j\,w$ (örnekte $0, -4, -8, -12, \dots$).
  - Yineleme: $S_{i,j} = \max\left[S_{i-1,j-1} + s(a_i,b_j),\; S_{i,j-1} + w,\; S_{i-1,j} + w\right]$.
  - Skor sağ alt köşedeki hücredir; geri izleme oradan sol üst köşeye gider.
  - Örnekte skor $11$, hizalama `GAATTCAGTTA` / `GGA-TC-G--A` (ekrandan, 00:30:00 ve 00:35:00).
- Lokal hizalama (Smith-Waterman)
  - Diziler içindeki benzer alt bölgeleri (motif, tekrar) bulur.
  - Başlatma: ilk satır ve ilk sütun $0$ (ekrandan, 00:45:00).
  - Yinelemeye dördüncü seçenek olarak $0$ eklenir; hücre değeri hiçbir zaman negatif olmaz.
  - Skor matrisin herhangi bir yerindeki en büyük değerdir. Geri izleme $0$ değerine ulaşınca biter.
  - Örnekte en büyük değer $14$'tür ve iki hücrede çıkar. Bu, aynı skoru veren birden fazla lokal hizalama olduğunu gösterir (hoca dört tane olduğunu söyledi).
- Örtüşme hizalaması (overlap alignment)
  - Başlatma lokal hizalamadaki gibi ($0$), yineleme global hizalamadaki gibidir ($0$ seçeneği yok) (ekrandan, 01:20:00).
  - Skor alt satırdaki ya da en sağ sütundaki en büyük değerdir.
  - Örnek: `PAWHEAE` ve `HEAGAWGHEE`, eşleşme $+4$, uyuşmazlık $-1$, boşluk $-5$. En iyi örtüşme `HEAE` / `HEAG` kısmıdır, skor $11$ (ekrandan, 01:25:00).
  - Puanlama şeması değişince (ör. boşluk $-2$) örtüşme de değişir.
- Puanlama sistemleri ve boşluk cezaları
  - Her sembol çiftine bir karşılaştırma tablosundan sayısal değer verilir (ekrandan, 01:35:00).
  - Boşluk açma (opening) ve boşluk uzatma (extension) maliyetleri ayrı tutulabilir (afin boşluk cezası).
  - DNA için en basit şema: eşleşme $1$, uyuşmazlık $0$.
  - Proteinde 20 amino asit vardır ve her çiftin puanı farklıdır. Ör. BLOSUM62'de C-C $9$, S-S $4$, T-T $5$, S-C $-1$, P-C $-3$ (ekrandan, 01:50:00).
- Protein puanlama matrisleri: PAM ve BLOSUM
  - Matrisler, bir amino asidi ötekine çevirmek için gereken mutasyon sayısını, kimyasal benzerliği ve gözlenen mutasyon sıklıklarını yansıtır (ekrandan, 01:40:00).
  - Log-odds matrisleri: değerler, hizalanmış bir çiftin olasılığının rastgele hizalanma olasılığına oranının logaritmasıdır.
  - PAM (Percent Accepted Mutations, Dayhoff 1978): en az %85 özdeşliğe sahip protein ailelerinin global hizalamalarından, filogenetik ağaç ve atasal diziler kullanılarak çıkarılır. PAM1 bütün konumlarda ortalama %1 değişimi gösterir. PAM250, 100 kalıntıda 250 mutasyona karşılık gelir ve daha büyük evrimsel uzaklık içindir.
  - BLOSUM (Blocks Substitution Matrix, Henikoff ve Henikoff 1992): uzak akraba proteinlerin bölgelerinin (domain) blok hizalamalarından çıkarılır. Her blok sütunundaki amino asit çiftleri sayılır (ekrandan, 01:45:00).
  - BLOSUM'daki sayı (ör. 62), kümelemede kullanılan dizi özdeşliği yüzdesidir. Büyük sayı küçük evrimsel uzaklık demektir; bu PAM'ın tersidir.
- Nükleik asit puanlama
  - Geçiş (transition): pürin-pürin (A↔G) ya da pirimidin-pirimidin (C↔T) değişimi.
  - Çapraz değişim (transversion): pürin↔pirimidin değişimi; daha büyük bir değişimdir ve farklı puanlanır.
  - Modeller: Jukes-Cantor (bütün değişim oranları eşit), Kimura (geçiş ve çapraz değişim oranları farklı), geçişin çapraz değişimden üç kat sık olduğu model.
- Afin boşluk cezası
  - $k$ uzunluğunda tek bir boşluk, $k$ tane bir uzunluklu boşluktan daha olasıdır (ekrandan, 01:55:00).
  - Ceza açma ve uzatma maliyetinden oluşur. Bu durumda DP üç matrisle (M, D, I) yapılır ve zorlaşır.
- DP'nin sakıncaları
  - DP, verilen puanlama şeması için en iyi hizalamayı garanti eder. Ancak hesap ve bellek yoğundur: en az $O(n^2)$ bellek, $O(n^2)$ ile $O(n^3)$ arası zaman (ekrandan, 02:00:00).
  - Hızlandırma: doğrusal bellekli algoritmalar (Myers-Miller) ve sınırlı (bounded) DP. Bunlar en iyi sonucu garanti etmeyebilir.
- Hizalamanın istatistiksel anlamlılığı
  - Log-odds puanları $S = 10\log_{10}x$ biçimindedir (ekrandan, 02:20:00). Ham puan bit cinsine çevrilebilir: $\log_2 x \approx 0{,}33\,S$, yani $S' \approx S/3$.
  - Bit skoru $S' = (\lambda S - \ln K)/\ln 2$, beklenen değer $E = m\,n\,2^{-S'}$, olasılık $P = 1 - e^{-E} \approx E$.
  - Hızlı anlamlılık eşiği: $\log_2(m\,n)$ bit. Yaklaşık 250 amino asitlik iki dizi için $\log_2(250 \cdot 250) \approx 16$ bit.
  - Örnek: PAM250 ile bulunan bir hizalamanın puanı $73$'tür; $73/3 \approx 24$ bit $> 16$ bit, yani hizalama anlamlıdır.
- Bayes istatistiği
  - Koşullu olasılık $P(B|A)$, marjinal olasılık $P(B)$ ve ortak olasılık $P(A,B)$ ayrımı.
  - Örnek: $P(B_1) = 0{,}3$, $P(B_2) = 0{,}7$, $P(A_1|B_1) = 0{,}8$, $P(A_2|B_2) = 0{,}7$. Bayes kuralıyla $P(A_1,B_1) = P(A_1|B_1)P(B_1)$.
  - Biyoenformatikte kullanımı: iki dizi arasındaki evrimsel uzaklık, hizalamanın anlamlılığı, Gibbs örneklemesi.
- Hizalama programları
  - `needle` (global, Needleman-Wunsch), `water` (lokal, Smith-Waterman), BLAST 2 Sequences, LALIGN (FASTA paketi, birden fazla lokal hizalama).

## Hocanın Özellikle Vurguladığı Kısımlar

- DP bir matris doldurma problemidir
  - İlk satır ve sütun bilinince geri kalan hücreler yineleme denklemiyle bulunur. Hoca bunu böl ve yönet (divide and conquer) yaklaşımı olarak anlattı: önce yerel çözümler, sonra global çözüm.
  - Kural doğru uygulanır ve hesap hatası yapılmazsa yanlış sonuç çıkma olasılığı düşüktür.
- Geri izleme okları hizalamayı verir
  - Çapraz ok eşleşme ya da uyuşmazlık demektir; uyuşmazlık bir mutasyonu gösterir.
  - Yatay ya da dikey ok bir boşluk demektir. Ders sonrası not: hoca ve slayt yatay oku "dizi 1'de boşluk" diye adlandırdı; ama örnekteki hizalamada yatay ok, sütundaki dizi 1'in bir harfini dizi 2'deki bir boşluğun karşısına koyar (`GGA-TC...`). Dikey okta tersi olur.
- Hizalamanın doğrulanması
  - Bulunan hizalamanın puanları tek tek toplanınca köşedeki skorla (örnekte $11$) aynı sonuç çıkmalıdır.
- Birden fazla en iyi hizalama olabilir
  - Bir hücrenin değeri iki farklı komşudan aynı şekilde gelebilir; o zaman birden fazla geri izleme yolu vardır.
- Nokta grafiği öznel, DP nesneldir
  - Nokta grafiğinde yol gözle ve deneyimle bulunuyordu; DP aynı yolu sayısal olarak bulur.
- Sonuç puanlama şemasına çok bağlıdır
  - Bu, global, lokal ve örtüşme hizalamalarının üçü için de geçerlidir.
- Doğrusal bellekli algoritmalar ve sınırlı DP
  - Hoca bu iki konuyu derste anlatmadı, öğrencilerin kendilerinin araştırmasını ve sorulduğunda açıklayabilmelerini istedi.
- Bilgisayar mühendisinin rolü
  - Hizalamanın biyolojik yorumu (mutasyon, insersiyon, delesyon) biyoloğa aittir; bilgisayar mühendisi bu analizleri yapan araçları geliştirir.

## Kısa Tekrar Notları

- DP adımları: başlatma, doldurma, geri izleme.
- Global (Needleman-Wunsch): kenarlar $i\,w$ ve $j\,w$; skor sağ alt köşe.
- Lokal (Smith-Waterman): kenarlar $0$; yinelemede $0$ seçeneği; skor matrisin en büyük değeri; geri izleme $0$'da biter.
- Örtüşme: kenarlar $0$, yineleme global; skor alt satır ya da en sağ sütundaki en büyük değer.
- Başlatma ve negatif değerlere bakarak doldurulmuş matrisin türü anlaşılabilir.
- Ders örneğinde global skor $11$, lokal skor $14$, örtüşme skoru $11$.
- PAM: yakın akraba için düşük PAM; BLOSUM: yakın akraba için yüksek BLOSUM. Uzak akrabada tersi.
- Lokal benzerlik aramalarında BLOSUM PAM'dan daha iyidir; veritabanı aramasında en çok BLOSUM62 kullanılır.
- Geçiş: A↔G, C↔T; çapraz değişim: pürin↔pirimidin.
- Afin boşluk: açma ve uzatma ayrı; DP üç matrisle (M, D, I) yapılır.
- DP: $O(n^2)$ bellek, $O(n^2)$-$O(n^3)$ zaman.
- Anlamlılık: bit skoru, eşik $\log_2(m\,n)$ bitten büyükse hizalama anlamlıdır.

## Detaylı Açıklamalar

- **Global hizalama örneği.** `GAATTCAGTTA` sütunlara, `GGATCGA` satırlara yazılır. İlk satır $0, -4, -8, \dots, -44$, ilk sütun $0, -4, \dots, -28$ olur. İlk hücre G-G eşleşmesidir: $\max(0+5,\,-4-4,\,-4-4) = 5$. Yanındaki hücre (G-A uyuşmazlığı): $\max(-4-3,\,5-4,\,-8-4) = 1$. Matris bu şekilde dolunca sağ alt köşede $11$ çıkar (ekrandan, 00:30:00). Geri izleme $11 \to 6 \to 10 \to 14 \to 9 \to 13 \to 8 \to 3 \to 7 \to 2 \to 5 \to 0$ yolunu izler (ekrandan, 00:35:00) ve şu hizalamayı verir:

  ```text
  Dizi 1: G A A T T C A G T T A
  Dizi 2: G G A - T C - G - - A
  Puan  : +5 -3 +5 -4 +5 +5 -4 +5 -4 -4 +5  = 11
  ```

  Hoca bu hizalamayı yorumladı: iki dizi ortak bir atadan geliyorsa bir konumda A'nın G'ye mutasyona uğradığı, başka konumlarda da insersiyon ya da delesyon (indel) olduğu düşünülebilir. Python ile yapılan kontrolde aynı skoru veren ikinci bir hizalama da çıktı (`GGAT-C-G--A`); slaytta gösterilen yol birincisidir.

- **Lokal hizalama örneği.** Aynı diziler ve aynı puanlama kullanılır, ama kenarlar $0$'dır ve negatif değerler $0$'a çekilir. Matriste en büyük değer $14$'tür ve iki hücrede bulunur. Slayttaki geri izleme son satırdaki $14$'ten başlar: A-A eşleşmesi, sonra dizi 1'de boşluk karşısında G, ardından iki ayrı yol birleşir ve $0$'a ulaşılınca hizalama biter (ekrandan, 00:55:00). Python kontrolüne göre dört lokal hizalama vardır: `GAATTC-A` / `GGA-TCGA`, `GAATTC-A` / `GGAT-CGA`, `GAATTCAG` / `GGA-TC-G`, `GAATTCAG` / `GGAT-C-G`. Hoca da dört lokal hizalama olduğunu, ikisini gösterdiğini söyledi.

- **Örtüşme hizalaması örneği.** `PAWHEAE` ve `HEAGAWGHEE` dizileri eşleşme $+4$, uyuşmazlık $-1$, boşluk $-5$ ile hizalanır. Matris negatif değerler içerir. Alt satır ve en sağ sütundaki en büyük değer $11$'dir. Geri izleme $11 \to 12 \to 8 \to 4 \to 0$ olur ve en iyi örtüşme şudur (ekrandan, 01:25:00):

  ```text
  P A W H E A E - - - - - -
  - - - H E A G A W G H E E
  ```

  Slayt, puanlama eşleşme $+4$, uyuşmazlık $-1$, boşluk $-2$ yapılınca farklı bir örtüşme çıktığını gösterir: `---PAW-HEAE` / `HEAGAWGHEE-`. Ders sonrası not: Python kontrolünde bu şemanın en iyi örtüşmesi $15$ puanla `---PAW-HEAE` / `HEAGAWGHE-E` çıktı; slayttaki sonucun puanı $12$'dir, yani büyük olasılıkla en iyi örtüşme değildir.

- **PAM ve BLOSUM farkı.** PAM yakın akraba (en az %85 özdeş) protein ailelerinden ve evrimsel modelden çıkarılır; numara büyüdükçe evrimsel uzaklık büyür. BLOSUM, uzak akraba proteinlerin korunmuş bloklarından doğrudan sayılarak çıkarılır; numara büyüdükçe uzaklık küçülür. BLOSUM62 tablosunda kimyasal olarak benzer yer değiştirmeler pozitiftir (ör. E-D $2$), sık görülen amino asitlerin köşegen puanı düşük (ör. I-I $4$), nadir amino asitlerinki yüksektir (ör. W-W $11$) (ekrandan, 01:50:00).

- **Anlamlılık hesabı.** $S = 10\log_{10}x$ ise $\log_2 x = \frac{S}{10}\log_2 10 \approx 0{,}33\,S$ olur. Puanı $73$ olan hizalama yaklaşık $24{,}3$ bittir. Eşik $\log_2(250 \cdot 250) \approx 15{,}9 \approx 16$ bit olduğu için hizalama anlamlıdır. Boşluklu hizalamalarda $\lambda$ ve $K$ kolay kestirilemez; rastgele dizilerin hizalamalarına bakılarak deneysel değerler bulunur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
