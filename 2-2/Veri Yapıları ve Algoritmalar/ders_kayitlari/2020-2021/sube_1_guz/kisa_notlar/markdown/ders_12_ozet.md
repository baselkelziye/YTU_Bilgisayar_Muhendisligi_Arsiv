# Ders 12 Çalışma Özeti: Graflar, Graf Gösterimi, Önce Genişlemesine Arama (BFS) ve Önce Derinlemesine Arama (DFS)

## Genel Konular

- Graf tanımı ve notasyon
  - Birbirine bağlı elemanlar kümesine graf (çizge) denir. Elemanlar bir küme oluşturduğu için her eleman bir kez bulunur.
  - $G(V, E)$ biçiminde yazılır: $V$ düğümler (vertex), $E$ kenarlar (edge); $|V|$ düğüm sayısı, $|E|$ kenar sayısıdır (ekrandan, 00:10:00).
  - Graf algoritmalarında karmaşıklık $n$ yerine $V$ ve $E$ ile ifade edilir: $O(VE)$ yazımı aslında $O(|V||E|)$ demektir; mutlak değer işaretleri genelde atılır.
- Graf kullanım alanları (ekrandan, 00:25:00)
  - Haritalar ve ulaşım ağları: duraklar ya da kavşaklar düğüm, aralarındaki yollar kenardır. "İki nokta arası en kısa yol" (shortest path) ve "en hızlı yol" (max flow) soruları graf problemi olarak modellenir.
  - İller ya da eyaletler arası kara yolu komşulukları, protein-protein etkileşim ağları, bilimsel konu başlıkları arası ilişkiler, sosyal ağ arkadaşlık bağlantıları.
  - Web: her URL bir düğüm, her bağlantı (hyperlink) bir kenardır. Arama motorlarının sıralaması (PageRank) graf üzerindeki gezintilere dayanır.
  - Devreler (kısa devre, kesişmeden yerleştirme), zaman planlaması, ticaret ağları, eşleştirme (öğrenci-kulüp/staj), bilgisayar ağları ve yönlendirme, derleyicilerde modüller arası çağrılar, sosyal ağlarda anomali, kanaat önderi ve bot ağı tespiti.
- Graf terminolojisi (ekrandan, 00:35:00)
  - Yol (path): kenarlarla bağlanmış düğümler silsilesi. Uzunluğu geçilen kenar sayısıdır.
  - Çevrim (cycle): ilk ve son düğümü aynı olan yol.
  - Derece (degree): bir düğüme bağlı kenar sayısı.
  - Bağlı (connected): iki düğüm arasında yol varsa bu iki düğüm bağlıdır. Birbirine bağlı düğümlerin oluşturduğu ayrık parçalara bağlı bileşen (connected component) denir.
- Graf tipleri (ekrandan, 00:40:00)
  - Yönsüz graf, yönlü graf (digraph), kenar ağırlıklı yönsüz graf, kenar ağırlıklı yönlü graf.
  - Self-loop: düğümün kendisine giden kenarı. Paralel kenarlar: aynı iki düğüm arasındaki birden fazla kenar.
  - Aynı graf düzlemde çok farklı biçimlerde çizilebilir; düğümün konumu (üstte, solda olması) bir anlam taşımaz.
- Çevrimsiz (acyclic) graf ve ağaç (ekrandan, 00:45:00)
  - Kapalı döngü içermeyen graflara çevrimsiz graf denir.
  - Slayttaki beş şart doğruysa graf bir ağaçtır: $V-1$ kenar var ve döngü yok; $V-1$ kenar var ve bileşenler bağlı; herhangi bir kenarı kaldırmak ağacı keser; çevrimsizdir ve bir kenar eklemek çevrim oluşturur; her çifti tek bir basit yol bağlar.
  - Ders sonrası not: Slaytta ve anlatımda "her kenar çiftini basit bir yol bağlar" deniyor; doğrusu "her düğüm çiftini tam olarak bir basit yol bağlar" olmalıdır.
  - Örnek: 19 düğüm, 18 kenar, bağlı ve çevrimsiz bir yapı ağaçtır.
- Graf gösterimi (ekrandan, 00:50:00 ve 01:00:00)
  - Komşuluk listesi (adjacency list): düğüm sayısı kadar gözü olan bir dizi; her göz, o düğümün komşularını tutan bağlı listenin başıdır (head). Seyrek graflar için uygundur, $O(V+E)$ yer kaplar.
  - Komşuluk matrisi (adjacency matrix): $V \times V$ boyutunda, $V^2$ yer kaplar. $A_{ij} = 1$ eğer $(i,j) \in E$, değilse $0$.
  - Yönsüz grafta matris simetriktir ($A^T = A$); yönlü grafta genelde $A^T \neq A$.
  - Ağırlıksız grafta her hücre 1 bit ile tutulabilir; ağırlıklı grafta hücrelere kenar ağırlıkları yazılır.
  - "İki düğüm komşu mu?" sorusu listede $O(\text{degree}(v))$, matriste $O(1)$ sürer.
- Önce genişlemesine arama (Breadth First Search, BFS) (ekrandan, 01:20:00 ve 01:30:00)
  - Kaynak düğüm $s$'den başlayarak önce komşuları, sonra komşuların komşularını gezer. $k+1$ uzaklığa geçmeden önce $k$ uzaklıktaki tüm düğümler bulunur.
  - Bu sıra bir kuyruk (FIFO) ile sağlanır. Sonuçta $s$'den erişilebilen düğümlere giden en az kenarlı yollar (breadth-first tree) bulunur.
  - Prim'in minimum yayılan ağaç ve Dijkstra'nın en kısa yol algoritmaları BFS'ye benzer bir gezinti mantığı kullanır.
- Renkli BFS (ekrandan, 01:45:00)
  - Beyaz: henüz görülmemiş; gri: keşfedilmiş, kuyrukta ve komşuları henüz bitmemiş; siyah: bütün komşuları işlenmiş.
  - Her düğümde renk, uzaklık ($d$) ve ebeveyn ($p$) tutulur. Ebeveynlerden yol geri izlenebilir.
- BFS karmaşıklığı (ekrandan, 01:55:00)
  - Enqueue ve dequeue $O(1)$; her düğüm en fazla bir kez kuyruğa girer ($O(V)$), çıkarken komşuluk kontrolleri toplamda $O(E)$ olur. Toplam $O(V+E)$, başlangıç ataması ayrıca $O(V)$.
- Önce derinlemesine arama (Depth First Search, DFS) (ekrandan, 02:10:00 ve 02:15:00)
  - Labirentte ip yumağıyla yol bulma (Tremaux keşfi) benzetmesiyle anlatıldı: gidebildiğin kadar git, takılınca geri gel, işaretsiz bir yol kalan noktadan devam et.
  - Düğüm işaretlenir ve işaretsiz bütün komşular özyinelemeli (recursive) olarak ziyaret edilir.
  - DFS ile tek kaynaktan nerelere gidilebileceği ve iki düğüm arasında yol olup olmadığı bulunur; `edgeTo` dizisiyle yol geri çıkarılır.
- Renkli DFS (ekrandan, 02:30:00)
  - Her düğüm için keşif zamanı $d[u]$ ve bitiş zamanı $f[u]$ tutulur. Ana döngü beyaz kalan her düğümden yeniden DFS-VISIT başlatarak bütün bileşenleri gezer.

## Hocanın Özellikle Vurguladığı Kısımlar

- Graflar bilgisayar biliminde çok geniş yer tutar.
  - Hoca hiçbir veri yapısının kullanım alanları üzerinde bu kadar uzun durmadığını, grafların ileride sıklıkla (belki farkında olmadan) kullanılacağını söyledi.
- Grafın çizimi keyfidir.
  - Aynı graf farklı biçimlerde çizilebilir; en üstteki ya da soldaki düğüm daha önemli değildir. Graf yalnız düğümler ve aralarındaki ilişkilerle belirlenir.
- Gösterim seçimi bir zaman-bellek ödünleşimidir (trade-off).
  - Matriste komşuluk sorgusu hızlıdır ama $V^2$ yer harcanır; listede yerden kazanılır ama sorgu derece kadar sürer. Hangisinin seçileceği bellek mi hız mı önemli olduğuna bağlıdır.
- BFS'de kuyruk, DFS'de özyineleme temel mekanizmadır.
  - BFS, en kısa yol ve yayılan ağaç algoritmalarının temelidir. DFS kısa yazılır ama özyineleme yüzünden fonksiyon çağrısı yükü daha yüksek olabilir.
- Pratik yapılmalı.
  - Hoca BFS ve DFS kodlarını bulup farklı yönlü ve yönsüz graflarda çalıştırmayı, el ile kurcalamayı önerdi.

## Kısa Tekrar Notları

- $G(V,E)$: $V$ düğümler, $E$ kenarlar; karmaşıklık $V$ ve $E$ cinsinden yazılır.
- Yol, çevrim, derece, bağlı bileşen; yönlü/yönsüz, ağırlıklı/ağırlıksız; self-loop, paralel kenar.
- Ağaç: bağlı, çevrimsiz, $V-1$ kenarlı graf.
- Komşuluk listesi: $O(V+E)$ yer, seyrek graf için; komşuluk sorgusu $O(\text{degree})$.
- Komşuluk matrisi: $O(V^2)$ yer, komşuluk sorgusu $O(1)$; yönsüzde simetrik.
- BFS: kuyruk, katman katman gezinti, $d[v] = d[u] + 1$, $O(V+E)$.
- Renkli BFS/DFS: beyaz (görülmedi), gri (işlemde), siyah (bitti); ebeveyn (`p`, `edgeTo`) ile yol geri izlenir.
- DFS: özyinelemeli, önce derine; renkli sürümde $d[u]$ keşif, $f[u]$ bitiş zamanı.
- DFS ile yol: `pathTo(v)` hedef düğümden `edgeTo` üzerinden kaynağa kadar yığına (stack) itilerek bulunur.

## Detaylı Açıklamalar

- Komşuluk listesi ve matrisi örneği (ekrandan, 00:50:00)
  - Yönsüz graf: 1-2, 1-5, 2-5, 2-3, 2-4, 3-4, 4-5 kenarları (5 düğüm, 7 kenar). Graf çevrim içerdiği için ağaç değildir.
  - Listeler: 1 → 2, 5; 2 → 1, 5, 3, 4; 3 → 2, 4; 4 → 2, 5, 3; 5 → 4, 1, 2. Listedeki komşuların sırası önemli değildir.
  - Matris satırları: 1: `0 1 0 0 1`; 2: `1 0 1 1 1`; 3: `0 1 0 1 0`; 4: `0 1 1 0 1`; 5: `1 1 0 1 0`. Köşegen sıfırdır (self-loop yok); bir hücre yazılınca simetriği de yazılabilir, yani yarısını gezmek yeter.
- Yönlü graf örneği (ekrandan, 01:00:00)
  - Kenarlar: 1→2, 1→4, 2→5, 3→6, 3→5, 4→2, 5→4, 6→6 (self-loop).
  - Listeler: 1 → 2, 4; 2 → 5; 3 → 6, 5; 4 → 2; 5 → 4; 6 → 6. Matris simetrik değildir: $A_{12} = 1$ ama $A_{21} = 0$.
  - Listedeki her düğüm ayrı bir bağlı listedir; bunların başları tek boyutlu bir dizide durur. Bu yüzden boş hücre tutulmaz, matristeki gibi $V \times V$ yer ayrılmaz.
- BFS algoritması (ekrandan, 01:30:00)

  ```text
  BFS(V, E, s)
  for each u in V - {s}
      do d[u] <- inf
  d[s] <- 0
  Q <- {}
  ENQUEUE(Q, s)
  while Q != {}
      do u <- DEQUEUE(Q)
         for each v in Adj[u]
             do if d[v] = inf
                then d[v] <- d[u] + 1
                     ENQUEUE(Q, v)
  ```

- BFS örneği (ekrandan, 01:35:00 ve 01:40:00)
  - Yönlü graf: s→a, s→c, a→e, c→e, c→g, e→b, e→h, b→a, g→f, g→h, g→i, f→c, h→g, i→h. Kaynak $s$.
  - Kuyruk akışı: {s} → {a, c} → {c, e} → {e, g} → {g, b, h} → {b, h, f, i} → ... → {} (dur).
  - Sonuç: $d$: s=0; a=1, c=1; e=2, g=2; b=3, f=3, h=3, i=3. Python ile doğrulandı.
- DFS örneği ve yol bulma (ekrandan, 02:20:00 ve 02:25:00)
  - Yönsüz graf komşuluk listeleri: 0: 2 1 5; 1: 0 2; 2: 0 1 3 4; 3: 5 4 2; 4: 3 2; 5: 3 0.
  - Ziyaret sırası: 0, 2, 1, 3, 5, 4. `edgeTo`: 1←2, 2←0, 3←2, 4←3, 5←3.
  - `pathTo(5)`: 5, 3, 2, 0 yığına itilir; çıkarılınca yol 0 → 2 → 3 → 5 olur.
- Renkli DFS örnekleri (ekrandan, 02:35:00 ve 02:40:00)
  - Yönlü graf u→v, u→x, v→y, y→x, x→v, w→y, w→z, z→z: zamanlar u 1/8, v 2/7, y 3/6, x 4/5, w 9/12, z 10/11. $w$, $u$'dan erişilemediği için ana döngü ikinci bir DFS-VISIT başlatır.
  - Yukarıdaki 0-5 grafında: $d$ = 1, 3, 2, 5, 8, 6 ve $f$ = 12, 4, 11, 10, 9, 7 (0'dan 5'e sırayla); ebeveynler 1←2, 2←0, 3←2, 4←3, 5←3. Python ile doğrulandı.
  - Ders sonrası not: Hoca $d$ değerlerinin "uzaklık olarak da düşünülebileceğini" söyledi; doğrusu bunlar keşif zamanlarıdır, kaynağa uzaklık değildir. Örneğin 1 numaralı düğüm 0'a doğrudan komşudur ama $d[1] = 3$'tür.
  - Ders sonrası not: Hoca, komşuların sırası değişince zamanların değişeceğini ama ebeveyn yapısının aynı kalacağını söyledi. Bu genelde doğru değildir: 0'ın listesi 5 1 2 yapılırsa ebeveynler 5←0, 3←5, 4←3, 2←4, 1←2 olur (python ile denendi), yani DFS ağacı da değişebilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
