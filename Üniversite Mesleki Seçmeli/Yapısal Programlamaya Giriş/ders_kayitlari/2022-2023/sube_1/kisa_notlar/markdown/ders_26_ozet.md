# Ders 26 Çalışma Özeti

## Genel Konular

- Kumarbazın ikilemi (gambler's dilemma) ve simülasyon
  - Oyun: kumarbaz oyuna $N$ lirayla girer. Her turda $P$ olasılıkla 1 lira kazanır, $1-P$ olasılıkla 1 lira kaybeder. Parası $N+M$ olunca mutlu, 0 olunca üzgün ayrılır; başka bitiş yoktur (ekrandan, 00:35:00).
  - Örnek: $N = 10$, $M = 5$ iken para ilk turda 11 ya da 9 olur, sonra 12/10/8 gibi dallanır. Oyun 15 ya da 0'a ulaşınca biter.
  - Kullanıcıdan $N$, $M$, $P$ alınır. Bitiş eşiği bir kez $H = N + M$ olarak hesaplanır. Böylece $N$ elimizdeki parayı tutarken değişse de bitiş koşulu değişmez.
  - Kaç tur oynanacağı baştan belli olmadığı için `while` kullanılır: koşul $N < H$ ve $0 < N$.
  - Olasılıklı adım: 0 ile 1 arasında düzgün (uniform) dağılımlı sayı üreten bir `rand()` olduğu varsayılır. `rand() > 1-P` ise $N = N+1$, değilse $N = N-1$. Eşik değeri olayların olma olasılığını ayarlar ($P = 0.3$ ise artıların oranı %30, eksilerin %70 olur).
  - Tur sayacı $t$ sıfırdan başlatılıp her turda bir artırılır. Her adımdaki para $R(t) = N$ ile bir dizide saklanırsa oyunun seyri çizdirilebilir (ekrandan, 00:40:00).
- Olasılığın simülasyonla yaklaşık hesabı
  - Bir olayın olasılığını yaklaşık bulmak için olay çok kez (örneğin bir milyon kez) çalıştırılır ve istenen sonucun kaç kez çıktığı sayılır. Bu yöntem gerçek olasılığı değil, yaklaşık değerini verir.
  - Oyunu $K$ kez oynatmak için oyunun tamamını (`while` döngüsünü) kapsayan bir `for` ($i = 1..K$) eklenir. Oyun sayısı belli olduğu için `for`, oyun içi tur sayısı belli olmadığı için `while` kullanılır.
  - Her oyun başında para eski değerine döndürülür: `eskiN = N` saklanabilir ya da $H$ ve $M$ sabit olduğu için doğrudan $N = H - M$ yazılır; bu bir değişken (bellek) kazandırır.
  - Oyun bitince $N = H$ ise sayaç $Z = Z + 1$ artırılır. Sonuç $Z / K$ olarak verilir.
- Simülasyon sonuçları ve şaşırtıcı yorum
  - $P = 0.473$ için tahtadaki sonuçlar (ekrandan, 00:55:00):

    | $N$ | $M$ | mutlu olma olasılığı |
    |---|---|---|
    | 100 | 10 | 0.339 |
    | 1000 | 10 | 0.341 |
    | 100 | 20 | 0.115 |
    | 1000 | 20 | 0.114 |
    | 1 000 000 | 100 | 0.0002 |

  - Sonuç $N$'ye (kumarhaneye kaç parayla girildiğine) bağlı değildir; $M$'ye (kazanılmak istenen miktara) ve $P$'ye bağlıdır.
  - Tahtadaki üst sınır: $mp \le \left(\dfrac{P}{1-P}\right)^{M}$ (ekrandan, 01:00:00).
  - $P \ge 0.5$ durumu bambaşkadır; olasılık 1'e yakın çıkar. Gerçek hayatta kumarhanelerde $P$ 0.5'in üstünde olmaz.
  - Neden $N$'den bağımsız olduğu derste açıklanmadı, öğrencilere araştırma sorusu olarak bırakıldı.
- Matris çarpımı algoritması
  - $A$ ($n \times m$) ile $B$ ($m \times p$) çarpılınca $C$ ($n \times p$) elde edilir. $C$'nin her elemanı $A$'nın $i$. satırı ile $B$'nin $j$. sütununun eleman eleman çarpımlarının toplamıdır (ekrandan, 01:15:00).
  - Akış diyagramı (ekrandan, 01:20:00): önce $n, m, p$ okunur; iki iç içe döngüyle $A[i,j]$ ($i=1..n$, $j=1..m$), iki iç içe döngüyle $B[i,j]$ ($i=1..m$, $j=1..p$) okunur. Sonra $i = 1..n$, $j = 1..p$ döngülerinde $T = 0$ yapılır, $k = 1..m$ döngüsünde $T = T + A[i,k] \cdot B[k,j]$ toplanır ve $C[i,j] = T$ yazılır.
  - Karmaşıklık: en içteki işleme $n \cdot m \cdot p$ kez girilir, yani $O(n \cdot p \cdot m)$; kare matrislerde $O(n^3)$. Daha karmaşık algoritmalarla $O(n^{2.xx})$ düzeyine inilebilir (ekrandan, 01:25:00).
  - Matris çarpımı yapay zekâ için kritiktir: oradaki işlemler matris çarpımları üzerinden yürür, özellikle cevap üretme (inference) aşamasında hız önemlidir.
- Matris zinciri çarpımında sıra
  - $A$ (10×30), $B$ (30×5), $C$ (5×60) için $D = ABC$ (10×60) iki sırayla hesaplanabilir (ekrandan, 01:30:00):
    - $(AB)C$: $10 \cdot 30 \cdot 5 = 1500$, sonra (10×5)·(5×60) için $10 \cdot 5 \cdot 60 = 3000$; toplam 4500.
    - $A(BC)$: $30 \cdot 5 \cdot 60 = 9000$, sonra (10×30)·(30×60) için $10 \cdot 30 \cdot 60 = 18000$; toplam 27000.
  - Sonuç aynıdır ama işlem sayısı 6 kat farklıdır. Altı matris (A…F) olduğunda olası sıra sayısı çok artar ve kazanç çok büyük olabilir.
  - Karmaşıklık yalnız boyutlara bağlı olduğu için çarpma yapılmadan önceden hesaplanabilir ve planlama yapılabilir; ancak planlamanın kendi karmaşıklığı da ayrı bir konudur.
- RAM'e sığmayan veriyi sıralama: harici birleştirmeli sıralama (external merge sort)
  - 1 GB RAM, 1 GB veri: veri RAM'e çekilir, sıralanır, diske geri yazılır. Merge sort $n$ elemanlık dizi için fazladan $n$ alan istediği için 2 GB gerekir; quick sort yerinde sıraladığı için uygundur. İkisinin de karmaşıklığı $n \log n$ (ekrandan, 01:40:00).
  - 1 GB RAM, 9 GB veri: veri 1 GB'lık 9 parçaya bölünür; her parça RAM'e çekilip sıralanır ve yerine yazılır. Parçalar kendi içinde sıralıdır ama dizi bütün olarak sıralı değildir.
  - İki sıralı diziyi birleştirme mantığı $K$ diziye genişletilir: her dizinin o anki elemanlarından en küçüğü yazılıp o dizide ilerlenir (9 yollu birleştirme).
  - RAM 100 MB'lık 10 parçaya bölünür: 9 parçaya her sıralı 1 GB'lık parçanın ilk %10'u konur, kalan 100 MB çıkış tamponudur (ekrandan, 01:45:00). Tampon doldukça diskte açılan 9 GB'lık alana yazılır; bir giriş parçası bitince o parçanın diskteki sonraki %10'u getirilir (ekrandan, 01:50:00).
  - Sonradan gelen elemanlar daha önce yazılanlardan küçük olamaz, çünkü her parça kendi içinde sıralıdır; bu yüzden çıktı sıralı kalır.
- Çok karmaşık problemler ve sezgisel algoritmalar
  - Toplamı 15 olan alt kümeleri bulma (6, 3, 12, 4, 7, …, 8 dizisinde {12, 3}, {7, 8}, {3, 4, 8} gibi); hoca karmaşıklığı $O(n!)$ olarak verdi (ekrandan, 02:05:00).
  - Gezgin satıcı problemi: bir başlangıç şehrinden bütün şehirleri dolaşan en kısa rotayı bulmak; karmaşıklığı $O(n!)$, $n$ şehir sayısı. Dijkstra'dan farklıdır: Dijkstra iki nokta arasındaki en kısa yolu bulur.
  - Sezgisel algoritma: optimal olmayan ama yeterince iyi bir çözümü çok daha hızlı bulur. Gezgin satıcı için kural: "bulunduğun yere en yakın, gidilmemiş şehre git" (ekrandan, 02:10:00).
  - En yakın şehir sezgiselinin karmaşıklığı $(n-1) + (n-2) + \dots + 1$, yani $O(n^2)$. Avantajı hız, dezavantajı optimal çözümü garanti etmemesi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Rastgele sayı ile olasılık ayarlama
  - Algoritmanın en "tricky" kısmı: [0,1] aralığından sayı çekip bir eşikle karşılaştırmak. Eşik değeri olayın olasılığını belirler; bu, daha önce görülmemiş yeni bir yaklaşım.
- Bitiş eşiğini ayrı değişkende tutmak
  - $N$ oyun boyunca değiştiği için $N+M$ her seferinde farklı çıkar; bu yüzden $H = N+M$ en başta bir kez hesaplanır.
- `while` ile `for` seçimi
  - Tur sayısı belirsiz olduğunda `while`, tekrar sayısı belli olduğunda `for` kullanılır. Teorik olarak tek bir oyunun sonsuza kadar sürme ihtimali de vardır.
- Sonuçları bütün olarak yorumlamak
  - Tek bir satıra bakıp yorum yapmak yanlış sonuca götürür; bütün sonuçlara birlikte bakılmalıdır. Kumarbazın ikilemi sağduyuya ters, şaşırtıcı bir sonuçtur: kazanma olasılığı girilen paraya değil, kazanılmak istenen miktara bağlıdır.
- Matris çarpım sırası
  - Sonuç değişmez ama karmaşıklık açısından büyük fark olabilir; örnekte 4500'e karşı 27000 işlem.
- Optimallik ile hız arasındaki ödünleşim
  - Gerçek sistemlerde (0.1 ms'de cevap verme, video öneri sistemleri, yapay sinir ağı eğitimi) mükemmel çözüm yerine yeterince iyi ve hızlı çözüm aranır; bunlar sezgisel algoritmalardır.

## Kısa Tekrar Notları

- Kumarbaz: başlangıç $N$, hedef $N+M$, her tur $+1$ ($P$) ya da $-1$ ($1-P$).
- `while (N < H && N > 0)`; `rand() > 1-P` ise $N$++.
- Olasılık tahmini: oyunu $K$ kez oynat, mutlu bitenleri say, $Z/K$.
- Her oyun başında $N = H - M$ ile parayı sıfırla.
- $P = 0.473$ için sonuç $N$'den bağımsız, $M$ büyüdükçe hızla düşer; sınır $(P/(1-P))^M$.
- Matris çarpımı: üç iç içe döngü, $T = T + A[i,k] \cdot B[k,j]$, $O(nmp)$, kare için $O(n^3)$.
- $(AB)C$ = 4500, $A(BC)$ = 27000 işlem: çarpım sırası önemli, önceden planlanabilir.
- Merge sort fazladan $n$ alan ister, quick sort yerinde sıralar.
- External merge sort: parçaları RAM'de sırala, sonra RAM'i 9 giriş + 1 çıkış tamponuna bölerek 9 yollu birleştir.
- Gezgin satıcı $O(n!)$; en yakın şehir sezgiseli $O(n^2)$ ama optimal değil.

## Detaylı Açıklamalar

- **Simülasyonun yapısı.** Tek bir oyun, kumarbazın parası 0 ya da $H = N + M$ olana kadar süren bir `while` döngüsüdür. Döngünün içinde 0-1 aralığında düzgün dağılımlı bir sayı çekilir; sayı $1-P$'den büyükse para bir artar, değilse bir azalır. İsteğe göre $t$ sayacı ve $R(t)$ dizisi ile her adımdaki para saklanıp çizdirilebilir; her renk ayrı bir oyunu gösterir, kimi $H$'ye, kimi 0'a dokunarak biter. Olasılığı tahmin etmek için bu oyun bir `for` döngüsüyle $K$ kez tekrarlanır. Her oyunun başında para yeniden başlangıç değerine getirilmelidir; $H$ ve $M$ değişmediği için bu değer her zaman $H - M$'dir. Oyun bittikten sonra $N == H$ sorusuyla mutlu biten oyunlar sayılır ve sonuç $Z/K$'dır.
  - Bir öğrencinin önerdiği "while'ın içinde sayıp tur sayısı $t$'ye bölmek" yaklaşımı doğru değildir: tek oyunun içinden olasılık çıkmaz, oyun ya $N+M$ ya da 0 ile biter. Gereken, oyunu kapsayan bir dış döngüdür.
- **Kumarbazın ikilemi.** $P = 0.473$ (kumar için oldukça iyi bir oran) ile $N = 100$ ve $N = 1000$ için $M = 10$'da sonuç yaklaşık 0.34, $M = 20$'de yaklaşık 0.115 çıkar. Yani 10 liradan 11 liraya çıkmakla 100 liradan 101 liraya çıkmanın olasılığı aynıdır. Sağduyu "ne kadar çok paran varsa o kadar şanslısın" der, ama sonuç girilen paraya değil, ne kadar kazanmak istendiğine bağlıdır. Tahtaya yazılan sınır $mp \le (P/(1-P))^M$'dir.

> **Ders sonrası not:** Ajan python ile kesin formülü hesapladı: $P = 0.473$ için $(P/(1-P))^{10} \approx 0.339$, $(P/(1-P))^{20} \approx 0.115$, $(P/(1-P))^{100} \approx 0.00002$. Tahtada $N = 1\,000\,000$, $M = 100$ için 0.0002 yazıyor; doğrusu büyük olasılıkla yaklaşık 0.00002'dir ($2 \times 10^{-5}$). $N = 1000$, $M = 10$ için tahtadaki 0.341 ile kesin değer 0.339 arasındaki fark simülasyonun rastgeleliğinden gelir.

- **Matris çarpımı ve karmaşıklık.** Akış diyagramında okuma için iki çift iç içe döngü, çarpım için üç iç içe döngü vardır. $C$'deki $n \cdot p$ elemanın her biri için $m$ çarpma yapılır; toplam $n \cdot m \cdot p$. Kare matrislerde $n^3$ olur. Daha karmaşık algoritmalarla üs 2.x düzeyine indirilebilmektedir. Yapay zekâ donanımları da çok boyutlu matrisleri hızlı çarpmak için tasarlanır.
- **Matris zinciri.** $(AB)C$ yolunda önce 10×5'lik ara matris oluşur (1500 işlem), sonra 3000 işlemle sonuç bulunur: 4500. $A(BC)$ yolunda 30×60'lık büyük bir ara matris oluşur (9000 işlem), sonra 18000 işlem gerekir: 27000. Sıra sonucu değiştirmez ama işlem sayısını 6 kat değiştirir. Hoca bu planlama probleminin de gezgin satıcı gibi çok karmaşık bir problem olduğunu, bu yüzden sezgisel yaklaşımlara ihtiyaç duyulduğunu belirtti.
- **External merge sort.** Önce 9 GB veri 1 GB'lık parçalar hâlinde RAM'e çekilip sıralanır ve yerine yazılır. Tahtadaki örnekte parçalar [1, 3, 7], [12, 16, 18], [2, 5, 9], [7, 9, 12] gibi kendi içinde sıralıdır (ekrandan, 01:40:00). Sonra çok yollu birleştirmeyle her parçanın baştaki elemanlarından en küçüğü çıkışa yazılır. RAM'de 9 giriş tamponu (her biri parçasının %10'u, 100 MB) ve 1 çıkış tamponu (100 MB) vardır. Çıkış tamponu dolunca diske yazılır; bir giriş tamponu boşalınca kendi parçasının sonraki %10'u getirilir. Böylece 9 GB'lık dizi 1 GB RAM ile sıralanmış olur.

> **Ders sonrası not:** Tahtadaki birleştirme örneğinde sonuç "1 2 3 7 9 9 12 12 16 18" olarak yazılmış (ekrandan, 01:45:00); dört parçanın doğru birleşimi 1, 2, 3, 5, 7, 7, 9, 9, 12, 12, 16, 18'dir (5 ve ikinci 7 atlanmış).

- **Sezgisel algoritmalar.** Gezgin satıcıda bütün rotaları denemek $n!$ mertebesinde sürer; $n$'den $n+1$'e geçmek donanımı yaklaşık $n$ kat büyütmeyi gerektirir. En yakın şehir kuralı ilk adımda $n-1$, sonra $n-2$ şehre bakar; toplam $O(n^2)$. Çizimde bulunan rotanın optimal olmadığı açıkça görülür. Sezgisel algoritmaların derdi en iyi çözüm değil, yeterince iyi bir çözümü çok hızlı bulmaktır; bazıları belli kısıtlar altında optimal çözümü de garanti eder.

> **Ders sonrası not:** Hoca toplamı 15 olan alt kümeleri bulma probleminin karmaşıklığını $O(n!)$ olarak verdi. Bütün alt kümeleri deneyen kaba kuvvet çözüm $2^n$ alt küme üretir; yani karmaşıklık büyük olasılıkla $O(2^n)$ (üstel) olarak düşünülmelidir. Bu da çok hızlı büyür, ama $n!$'den yavaştır. Gezgin satıcıda kaba kuvvet $(n-1)!$ rota dener; $O(n!)$ ifadesi orada uygundur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
