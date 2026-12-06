# Ders 1 Çalışma Özeti

## Genel Konular

- Ayrık kümeler veri yapısı (disjoint-set data structure)
  - Ayrık kümeler, aralarında hiçbir ortak eleman bulunmayan kümelerdir. Veri yapısı $S = \{S_1, S_2, \dots, S_k\}$ biçiminde ayrık kümelerden oluşan dinamik bir koleksiyon tutar; her küme kendi elemanlarından biri olan bir temsilciyle (representative) tanınır (ekrandan, 00:10:00).
  - Üç temel işlem vardır: `MAKE-SET(x)` yalnız $x$'i içeren yeni bir küme oluşturur, `UNION(x, y)` $x$ ve $y$'yi içeren kümeleri birleştirir, `FIND-SET(x)` $x$'in bulunduğu kümenin temsilcisini döndürür.
  - Minimum kapsayan ağaç algoritmalarında, ağaca eklenen bir kenarın döngü (cycle) oluşturup oluşturmadığını kontrol etmek için kullanılır: başlangıçta her köşe ayrı bir kümedir, kenar ağaca eklendikçe iki ucun kümeleri birleştirilir.
- Uygulama: bağlı bileşenlerin bulunması
  - `CONNECTED-COMPONENTS(G)`: her köşe için `MAKE-SET`, sonra her kenar $(u,v)$ için `FIND-SET(u)` $\neq$ `FIND-SET(v)` ise `UNION(u, v)` yapılır. `SAME-COMPONENT(u, v)` iki köşenin temsilcileri aynıysa doğru döner (ekrandan, 00:15:00).
  - Slayttaki A'dan J'ye kadar köşeli grafta adım adım birleştirmeler sonunda dört bağlı bileşen bulunur; gözle sayınca da dört bileşen vardır.
  - Hoca uygulama örneği olarak biyomedikal görüntülerde birbiriyle ilişkili dokuların graf olarak modellenmesini ve aykırı noktaların bulunmasını verdi.
- Gerçekleştirme yolları
  - Dizi ile: her köşenin küme numarası tutulur; birleştirmede bir kümenin bütün elemanlarının numarası değiştirilir. Tek birleştirme $O(n)$, $n$ birleştirme $O(n^2)$ olur.
  - Bağlı liste ile: `MAKE-SET` ve `FIND-SET` $O(1)$, `UNION` $O(n)$; $n$ kez yapılırsa yine $O(n^2)$.
  - Köklü ağaç ormanı (disjoint-set forest) ile: her küme bir ağaçtır, kök temsilcidir. Örnekte $\{b,c,e,h\}$ kümesinin kökü $c$, $\{d,f,g\}$ kümesinin kökü $f$; `UNION(e,g)` sonucunda $c$'nin ebeveyni $f$ olur ve küme $\{b,c,e,h,d,f,g\}$ olur (ekrandan, 00:20:00).
  - İki elemanın aynı kümede olup olmadığı, aralarında yol aranarak değil, köklerine çıkılarak anlaşılır: kökler aynıysa aynı kümededirler.
  - Yol sıkıştırma (path compression): düğümler doğrudan köke bağlanacak şekilde ağaç düzleştirilir; böylece köke tek adımda ulaşılır ve `FIND-SET` hızlanır. Slaytta $a$'dan $f$'ye uzanan zincir ile bütün düğümlerin doğrudan $f$'ye bağlı olduğu düz ağaç karşılaştırıldı (ekrandan, 00:25:00).
- Öncelikli kuyruk (priority queue) ve Dijkstra algoritması
  - Prim algoritması kuyrukla düşünülebilirken Dijkstra algoritması öncelikli kuyrukla çalışır: eleman kuyruğun sonuna değil, önceliğine göre uygun yere girer (hastanede önceliği olan birinin öne alınması gibi).
  - Dijkstra'da her adımda, şimdiye kadar keşfedilip henüz seçilmemiş düğümler arasından uzaklığı en küçük olan seçilir ve komşuları üzerinden uzaklıklar güncellenir. Bu açgözlü (greedy) bir yaklaşımdır ve kuyruk boşalana kadar sürer.
  - Hedef düğüme ilk ulaşıldığında durmak BFS/DFS gibi kör arama olur; bulunan yol en kısa yol olmayabilir.
- Öncelikli kuyruğun maliyeti
  - Diziye ekleyip her seferinde sıralamak: tek ekleme $O(n \log n)$, $n$ ekleme $O(n^2 \log n)$.
  - Yerini bulup araya yerleştirmek (insertion): tek ekleme $O(n)$, $n$ ekleme $O(n^2)$.
  - Heap ile: tek ekleme $O(\log n)$, $n$ ekleme $O(n \log n)$. Sıralama: $N\log N < N^2 < N^2 \log N$ (ekrandan, 00:45:00).
- Heap (yığın) yapısı
  - Heap tam ikili ağaçtır (complete binary tree): son seviye dışındaki bütün seviyeler doludur, yeni eleman soldan sağa ilk boş yere gelir.
  - Max-heap'te her düğüm çocuklarından büyüktür ($A > B$ ve $A > C$), min-heap'te küçüktür ($A < B$ ve $A < C$). Kökte her zaman en büyük (ya da en küçük) eleman bulunur.
  - Dizi ile gösterim (indis 1'den başlar): $\text{Parent}(i) = \lfloor i/2 \rfloor$, $\text{Left}(p) = 2p$, $\text{Right}(p) = 2p+1$ (ekrandan, 00:50:00).
  - Ağaç tam olduğu için dizide boşluk kalmaz; tam olmayan ağaçlarda dizi boş elemanlarla dolar.
  - Heapsort: kök tekrar tekrar çıkarılır, ağaç her seferinde yeniden düzenlenir; $O(n\log n)$.
- Sonlu durum makineleri (finite-state machines, SDM/FSM)
  - CPU'nun asıl görevi komut yürütmektir (instruction execution); veri işleme bunun dolaylı sonucudur. CPU, bellek (RAM) ve adres, veri, kontrol yollarından (bus) oluşan genel amaçlı yapı sonsuza yakın işlem tanımlayabilir (ekrandan, 01:00:00).
  - Basit problemler için bu donanıma gerek yoktur. Örnek: jetonlu metro turnikesi. İki durum (kapalı, açık), iki işlem (jeton atmak, geçmek) vardır.
  - Kısaca, sonlu durum makinesi sonlu sayıda duruma (state) sahip, girişi bir durumdan diğerine ileten ve çıkış üretebilen bir yapıdır; konuşma tanıma ve dillerin (formal diller) modellenmesinde kullanılır (ekrandan, 01:05:00).
  - Tanım: $M = (I, O, S, f, g, \sigma)$ altılısı. $I$ giriş sembollerinin sonlu kümesi, $O$ çıkış sembollerinin sonlu kümesi, $S$ sonlu durumlar kümesi, $f: S \times I \to S$ gelecek durum fonksiyonu, $g: S \times I \to O$ çıkış fonksiyonu, $\sigma$ başlangıç durumu (ekrandan, 01:10:00).
  - Geçiş diyagramında okların üzerindeki "giriş, çıkış" etiketi geçişi ve üretilen çıkışı gösterir. İç içe iki çemberle çizilen durum kabul (accept) durumudur.
  - Belleksiz makineler geçmişi tutmaz; yalnız bulunulan durum bilgisi vardır. $a^k b^m c^{k+m}$ gibi dilleri tanımak bellek gerektirir: yığıt (pushdown) otomatı ve Turing makinesi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Dijkstra algoritması öncelikli kuyrukla çalışır
  - Hoca, Dijkstra yapmak isterken BFS ya da Prim mantığıyla ilerleyip bulunan ilk yolu sonuç kabul etmenin yanlış olduğunu vurguladı. Doğru çözümde tablo, bütün düğümler seçilene kadar doldurulur.
  - Seçim her zaman şimdiye kadar keşfedilip seçilmemiş düğümler arasından en küçük uzaklıklı düğümdür; matrisle çözülse bile farkında olmadan öncelikli kuyruk kurulmuş olur.
- Kümede olma sorgusu köke çıkarak yapılır
  - İki eleman arasında yol aramak pahalıdır; temsilcilerin (köklerin) karşılaştırılması yeterlidir.
- Heap öncelikli kuyruğun verimli gerçeklemesidir
  - Heap'in asıl kullanım alanı sıralama değil öncelikli kuyruktur. Dizi gösterimi tam ikili ağaç sayesinde boşluksuz ve verimlidir.
- Sonlu durum makinesinin ne yaptığını diyagramdan çıkarmak, istenen makineyi tasarlamaktan daha zordur.
- Ayrık kümeler ve heap'in algoritmik ayrıntıları veri yapıları dersinin konusudur; bu derste ayrık matematik tarafı ve öncelikli kuyruğun matematiksel tarafı önemlidir.

## Kısa Tekrar Notları

- Ayrık kümeler: `MAKE-SET`, `UNION`, `FIND-SET`; temsilci kümenin bir elemanıdır.
- Bağlı bileşen sayısı: her köşe ayrı küme, her kenarda farklı kümeler birleşir; sonda kalan küme sayısı bileşen sayısıdır.
- Dizi ya da bağlı listeyle $n$ birleştirme $O(n^2)$; ormanla ve yol sıkıştırmayla çok daha hızlıdır.
- Aynı kümede olma: `FIND-SET(u) == FIND-SET(v)`.
- Dijkstra: başlangıç 0, diğerleri $\infty$; en küçük uzaklıklı seçilmemiş düğüm seçilir, komşular gevşetilir.
- Öncelikli kuyruk maliyetleri: sırala-ekle $O(n^2\log n)$, araya ekle $O(n^2)$, heap $O(n\log n)$.
- Heap: tam ikili ağaç; max-heap'te ebeveyn çocuklardan büyük, min-heap'te küçük.
- Dizi gösterimi: ebeveyn $i/2$, sol çocuk $2p$, sağ çocuk $2p+1$.
- Sonlu durum makinesi: $M = (I, O, S, f, g, \sigma)$.
- Seri toplayıcı iki durumlu (elde yok / elde var) bir makinedir.
- Arka arkaya üç 1 algılayan makine üç durumludur ve 0 gelince başa döner.
- $a^k b^m c^{k+m}$ gibi diller bellekli makine (pushdown otomat, Turing makinesi) gerektirir.

## Detaylı Açıklamalar

- Ayrık kümeler ve döngü kontrolü
  - Minimum kapsayan ağaç oluştururken her yeni kenarın ağaçta döngü oluşturup oluşturmadığı kontrol edilmelidir. Bunun için her köşe başlangıçta kendi kümesindedir. 1 ile 2 arasındaki kenar seçilince bu iki köşe `UNION` ile aynı kümeye alınır. Bir kenarın iki ucu zaten aynı kümedeyse o kenar döngü oluşturur. Birleştirmede hangi kümenin numarasının korunacağı bir kural meselesidir (örneğin A'nın küme kodu 1, C'nin küme kodu 3 ise birleşince C de 1 olur).
  - Dizi gösteriminde her birleştirmede bütün küme numaralarının taranması gerekir; bu $n$ kez yapılınca maliyet $O(n^2)$'ye çıkar. Daha iyi yöntem ağaç ormanıdır.
- Ağaç ormanında birleştirme ve sorgu
  - Her küme bir köklü ağaçtır; kök kendini gösterir. `UNION(e, g)` işleminde $e$'nin kökü $c$, $g$'nin kökü $f$ olduğundan $c$ ağacı $f$'nin altına bağlanır (ekrandan, 00:20:00).
  - Ağaç zincir gibi uzarsa (örneğin $a \to b \to c \to d \to e \to f$) `FIND-SET` maliyeti artar. Yol sıkıştırma ile bütün düğümler doğrudan köke bağlanır; slayttaki sınır, $n$ `MAKE-SET` ve $f$ `FIND-SET` işlemi için en kötü durumda $\Theta(n + f(1 + \log_{2+f/n} n))$ olarak gösterildi (ekrandan, 00:25:00).
  - Hoca, birleştirme yapılırken eklenen bütün düğümlerin doğrudan yeni köke bağlanması fikrini çizerek anlattı: böylece herhangi bir düğümden köke tek adımda ulaşılır.
- Dijkstra örneği
  - Graf: A-B 3, A-C 6, A-D 4, B-C 2, B-E 2, B-F 4, D-C 8, D-E 4, E-F 4 (ekrandan, 00:35:00). Başlangıç A.
  - A seçilir: B 3, C 6, D 4. En küçük B seçilir: C 5 (B üzerinden), E 5, F 7. Sonra D seçilir: C için 12 ve E için 8 bulunur ama daha iyileri bilindiği için güncellenmez. Sonra C ve E (ikisi de 5, sıra fark etmez), en son F 7.
  - Sonuç uzaklıklar: A 0, B 3, D 4, C 5, E 5, F 7 (python ile kontrol edildi).
- Görselleştirme aracında Dijkstra
  - D'den başlanan 12 köşeli bir grafta (A-L) öncelikli kuyruk tablosu D 0, H 3, E 7, K 7, A 9, B 9, L 14, J 14, I 15, F 16, C 22, G 22 olarak tamamlandı (ekrandan, 00:55:00; python ile kontrol edildi).
  - Bir yolun işaretlenmemesi denenmediği anlamına gelmez: E'den F'ye $7 + 11 = 18$ bulunur, ama F'ye daha önce B üzerinden 16 ile ulaşıldığı için güncelleme olmaz.
- Heap dizi örneği
  - Min-heap dizisi (indis 1'den): 7, 18, 9, 19, 35, 14, 10, 28, 39, 36, 43, 16, 17 (ekrandan, 00:50:00).
  - $\text{Parent}(5) = 5/2 = 2$, $\text{Left}(5) = 10$, $\text{Right}(5) = 11$; yani 35'in çocukları 36 ve 43, ebeveyni 18'dir. Dizi sıralı değildir ama ilk eleman en küçüktür.
  - 8 eklenirse min-heap kuralı bozulacağından 8, kural sağlanacak bir konuma taşınır; bu yer bulma $O(\log n)$ sürer.
- Sonlu durum makinesi örnekleri
  - Birim gecikme makinesi: durumlar $S_0$ (başlangıç), $S_1$, $S_2$. $S_0$'dan 1,0 ile $S_1$'e, 0,0 ile $S_2$'ye; $S_1$'de 1,1 döngü, 0,1 ile $S_2$'ye; $S_2$'de 0,0 döngü, 1,0 ile $S_1$'e gidilir (ekrandan, 01:15:00). Çıkış bir önceki giriş bitidir; hoca bunu bir birimlik sağa kaydırma (shift) olarak yorumladı. 0010 girişi 0001, 1010 girişi 0101 çıkışını verir.
  - Seri toplayıcı: $S_0$ elde yok, $S_1$ elde var. $S_0$: 00/0, 01/1, 10/1 döngü, 11/0 ile $S_1$'e. $S_1$: 01/0, 10/0, 11/1 döngü, 00/1 ile $S_0$'a (ekrandan, 01:20:00). Bitler en düşük basamaktan başlanarak verilir.
  - Üç ardışık 1 algılayıcı: $S_0$'da 0,0 döngü, 1,0 ile $S_1$; $S_1$'den 1,0 ile $S_2$, 0,0 ile $S_0$; $S_2$'de 1,1 döngü, 0,0 ile $S_0$ (ekrandan, 01:25:00). 0111001111 girişi için çıkış 0001000011 olur; örtüşen üçlüler de algılanır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
