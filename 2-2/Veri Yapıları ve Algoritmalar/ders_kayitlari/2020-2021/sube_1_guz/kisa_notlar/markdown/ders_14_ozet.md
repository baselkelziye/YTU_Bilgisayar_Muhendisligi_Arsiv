# Ders 14 Çalışma Özeti: Prim'in MST Algoritması ve Dijkstra En Kısa Yol Algoritması

## Genel Konular

- Kruskal algoritmasının kısa tekrarı
  - Bütün kenarlar ağırlığa göre azalmayan sırada dizilir; en hafif kenardan başlanarak kapalı çevrim oluşturmayan (güvenli) kenarlar seçilir.
  - Algoritma önce birden fazla küçük ağaçtan oluşan bir orman kurar; ağaçlar zamanla birleşip tek bir minimum yayılan ağaca (MST) dönüşür.
  - Bütün düğümlerin kapsandığından emin olmak için bütün kenarlar işlenir. Karmaşıklık $O(E \log V)$ mertebesindedir.
  - Ders kitabındaki (Cormen) 9 düğümlü örnek grafta seçilen kenarlar 1, 2, 2, 4, 4, 7, 8, 9 ağırlıklıdır; 6, 7, 8, 10, 11 ve 14 ağırlıklı kenarlar çevrim oluşturduğu için atılır (ekrandan, 00:15:00).
- Prim'in MST algoritması
  - Kruskal gibi greedy bir yöntemdir, ama kenarlar yerine düğümler üzerinden ilerler.
  - Keyfi seçilen bir $r$ kökünden başlar ve her an tek bir ağaç ($A$) vardır; orman oluşmaz.
  - Her adımda ağaçtaki düğümler ($V_A$) ile ağaca henüz girmemiş düğümler ($V - V_A$) arasındaki kesimden geçen en hafif kenar (light edge) seçilerek ağaca eklenir.
  - Hafif kenar bir öncelikli kuyrukla (min-priority queue, binary heap) bulunur: kuyruktaki elemanlar $V - V_A$ düğümleri, anahtarları bu düğümleri ağaca bağlayan en hafif kenarın ağırlığıdır. Ağaçla komşu olmayan düğümün anahtarı sonsuzdur.
  - Her düğüm ağaçtaki ebeveynini ($\pi[v]$) bilir; kuyruk boşalınca (erişilebilen bütün düğümlere ulaşılınca) algoritma biter.
- Prim'in sözde kodu (ekrandan, 00:30:00)
  - Bütün düğümler için $key[u] \leftarrow \infty$, $\pi[u] \leftarrow NIL$, düğüm kuyruğa eklenir.
  - Kökün anahtarı DECREASE-KEY ile 0 yapılır.
  - Kuyruk boşalana kadar EXTRACT-MIN ile $u$ çekilir; $u$'nun her komşusu $v$ için $v \in Q$ ve $w(u,v) < key[v]$ ise $\pi[v] \leftarrow u$ ve DECREASE-KEY ile $key[v] \leftarrow w(u,v)$ yapılır.
- Prim'in karmaşıklığı (ekrandan, 00:45:00)
  - Kuyruğu kurma ve ilk döngü: $O(V \lg V)$; kökün anahtarını azaltma: $O(\lg V)$.
  - Döngüde $|V|$ kez EXTRACT-MIN: $O(V \lg V)$; en fazla $|E|$ kez DECREASE-KEY: $O(E \lg V)$.
  - Toplam $O(E \lg V)$. Fibonacci heap ile DECREASE-KEY $O(1)$ olursa $O(V \lg V + E)$.
- Tek kaynaklı en kısa yol problemi (single-source shortest paths)
  - Yönlü ve kenar ağırlıklı bir $G=(V,E)$ grafında verilen bir kaynak $s$ düğümünden erişilebilen bütün düğümlere giden en kısa yolları bulmak (ekrandan, 00:50:00).
  - Bütün düğümleri dolaşan gezgin satıcı problemiyle (Traveling Salesman Problem) karıştırılmamalıdır.
  - Bütün düğüm çiftleri arasındaki en kısa yollar (all-pairs shortest path) ayrı bir problemdir; Floyd algoritmasıyla çözülebilir.
  - Kullanım alanları: ulaşım planlama, bilgisayar ağlarında paket yönlendirme (routing), sosyal ağ analizi, ses tanıma, belge biçimlendirme, robotik, derleyiciler, havayolu ekip planlama.
  - Kampüsler arası yol örneği: olası bütün rotaları çıkarıp sürelerini hesaplayan ve sıralayan kaba kuvvet (brute force) çözümü, rota sayısı çok fazla olduğu için pratik değildir (ekrandan, 00:55:00).
- Dijkstra algoritması
  - Edsger W. Dijkstra 1956'da tasarlamış, 1959'da yayımlamıştır.
  - Yönlü ve yönsüz graflarda kullanılabilir; bütün kenar ağırlıkları negatif olmamalıdır ($w(u,v) \ge 0$). Negatif ağırlıklarda çalışmaz, o durumda Bellman-Ford algoritmasına bakılır (ekrandan, 01:00:00).
  - Esasen BFS'nin ağırlıklandırılmış halidir: FIFO kuyruk yerine öncelikli kuyruk kullanır; anahtarlar en kısa yol tahminleri $d[v]$'dir.
  - İki düğüm kümesi tutar: $S$ (en kısa yolu kesinleşmiş düğümler) ve $Q = V - S$ (öncelikli kuyruktaki düğümler).
- Dijkstra'nın sözde kodu ve RELAX işlemi (ekrandan, 01:10:00)
  - INIT-SINGLE-SOURCE: her $v$ için $d[v] \leftarrow \infty$, $\pi[v] \leftarrow NIL$; $d[s] \leftarrow 0$.
  - $S \leftarrow \emptyset$, bütün düğümler $Q$'ya konur; $Q$ boşalana kadar $u \leftarrow$ EXTRACT-MIN$(Q)$, $S \leftarrow S \cup \{u\}$, $u$'nun her komşusu için RELAX$(u,v,w)$.
  - RELAX: $d[v] > d[u] + w(u,v)$ ise $d[v] \leftarrow d[u] + w(u,v)$ ve $\pi[v] \leftarrow u$.
  - Prim'e benzer; farkı $d[v]$ hesabı ve anahtar olarak kenar ağırlığı yerine kaynaktan gelen toplam yol ağırlığının kullanılmasıdır.
- Dijkstra'nın karmaşıklığı (bütün düğümler erişilebilir kabul edilerek)
  - Basit yapıyla $O(V^2)$, binary heap ile $O(E \log V)$, Fibonacci heap ile $O(E + V \log V)$.
  <!-- BELİRSİZ: Karmaşıklık slaytı karelerde yok; değerler altyazıdan alındı (01:17:43). -->
- Üç çözümlü Dijkstra örneği
  - Yönlü 5 düğümlü graf, kaynak A: sonuç $d$ = A 0, B 3, C 2, D 5, E 6 (ekrandan, 01:30:00).
  - Ders kitabındaki yönlü graf, kaynak $s$: sonuç $t$ 8, $x$ 9, $y$ 5, $z$ 7 (ekrandan, 01:35:00).
  - Yönsüz graf, $a \Rightarrow z$: en kısa yol $a, c, b, d, z$, maliyet 14 (ekrandan, 01:45:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Prim ile Kruskal arasındaki temel fark
  - Kruskal ormanla başlar ve ağaçları birleştirir; Prim her an tek bir ağaç tutar ve onu yeni kenarlarla büyütür.
  - Kruskal en hafif kenardan başladığı için başlangıç düğümüne ihtiyaç duymaz; Prim keyfi bir başlangıç düğümü ister.
- Eşit anahtarlarda hangi düğümün çekileceği önemli değildir
  - Farklı seçimler, farklı başlangıç düğümleri birebir aynı olmayan ama yine minimum maliyetli bir MST verebilir.
- Prim'de ağaçtaki düğümlere giden kenarlar
  - Bunlar çevrim oluşturur; ziyaret edilmiş (visited) ve edilmemiş düğümler ayrı tutulursa bu kenarlar kuyruğa hiç eklenmeden geçilebilir.
- Prim de Dijkstra da greedy yöntemlerdir
  - Her adımda o an için en düşük maliyetli hareket seçilir.
- Dijkstra'nın tek kısıtı negatif ağırlıklardır
  - Negatif ağırlıklı kenarlar örneğin kimya ve protein ağlarında görülebilir; bu durumda Bellman-Ford kullanılır.
- RELAX algoritmanın özüdür
  - Bir düğüme giden yeni toplam maliyet hesaplanırken kaynaktan o ana kadar gelinen maliyet ($d[u]$) unutulmamalıdır: karşılaştırılan değer $d[u] + w(u,v)$'dir, yalnız $w(u,v)$ değil.
  - Daha ucuz yol bulunursa hem uzaklık hem ebeveyn güncellenir; bulunmazsa hiçbir şey değişmez.
- Yolu geri kurmak için ebeveyn dizisi şarttır
  - Hedef düğümden başlayıp ebeveynler üzerinden geriye gidilerek (backtrack) en kısa yol bulunur.
- Öncelikli kuyruk olmadan Dijkstra olmaz
  - Bir öğrencinin kuyruksuz önerdiği "sürekli bağlayarak ilerleme" yöntemi için hoca, her adımda en ucuz düğümü seçmenin (greedy seçim) bir sebebi olduğunu, bunun atlanamayacağını söyler.

## Kısa Tekrar Notları

- Prim: tek ağaç, keyfi kök, her adımda $(V_A, V-V_A)$ kesimindeki en hafif kenar.
- Prim'de anahtar = düğümü ağaca bağlayan en hafif kenarın ağırlığı; başlangıçta $\infty$, kökte 0.
- Prim: binary heap ile $O(E \lg V)$, Fibonacci heap ile $O(V \lg V + E)$.
- Kruskal: kenarları sırala, çevrim oluşturmayanı al; orman birleşerek tek ağaca döner; $O(E \log V)$.
- Ders kitabı örneğinde Prim ve Kruskal'ın bulduğu MST'nin toplam ağırlığı 37'dir.
- Tek kaynaklı en kısa yol: bir $s$'ten bütün erişilebilir düğümlere en kısa yollar; TSP ile karıştırma.
- All-pairs için Floyd algoritması; negatif ağırlıklar için Bellman-Ford.
- Dijkstra = BFS + öncelikli kuyruk; anahtar $d[v]$.
- INIT: $d[v]=\infty$, $\pi[v]=NIL$, $d[s]=0$.
- RELAX: $d[v] > d[u]+w(u,v)$ ise $d[v] \leftarrow d[u]+w(u,v)$, $\pi[v] \leftarrow u$.
- Dijkstra karmaşıklığı: $O(V^2)$ / $O(E \log V)$ / $O(E + V \log V)$.
- Ağırlıksız grafta bütün kenarlara 1 ağırlığı verilerek Dijkstra uygulanabilir.

## Detaylı Açıklamalar

**Prim algoritmasının mantığı.** Kruskal algoritması kenarları ağırlığa göre sıralayıp çevrim oluşturmayanları seçerken birden fazla ağaçtan oluşan bir orman kurar; ağaçlar sonunda birleşir. Prim ise baştan tek bir ağaç kurar. Keyfi bir $r$ kökü seçilir ("root" kelimesinden). Ağaçtaki düğümlerin kümesi $V_A$, geri kalanlar $V - V_A$'dır. Her adımda bu iki küme arasındaki kenarlardan en hafifi ağaca eklenir. Bu kenarı verimli bulmak için $V - V_A$ düğümleri bir min-öncelikli kuyrukta tutulur; bir düğümün anahtarı, onu o anki ağaca bağlayan en hafif kenarın ağırlığıdır. EXTRACT-MIN tek hamlede bir sonraki düğümü verir. Yeni eklenen düğümün komşuları için daha hafif bir bağlantı bulunursa DECREASE-KEY yapılır ve ebeveyn güncellenir. Hocanın örneğiyle: "Sana eskiden 8 ile erişebiliyordum, artık 6 ile erişebiliyorum" durumunda anahtar 6'ya düşürülür.

**Prim örneği (ekrandan, 00:40:00).** Ders kitabındaki grafın kenarları: a-b 4, a-h 8, b-c 8, b-h 11, c-d 7, c-f 4, c-i 2, d-e 9, d-f 14, e-f 10, f-g 2, g-h 1, g-i 6, h-i 7. a'dan başlanır. Komşular b (4) ve h (8); b seçilir. b'den c'ye 8 gelir; h'nin anahtarı zaten 8'dir (11 daha kötüdür). Eşit anahtarlardan c seçilir. c'den i 2, f 4, d 7 gelir; i seçilir. i'den g 6, h 7 gelir (h'nin anahtarı 8'den 7'ye düşer). En küçük anahtar f'nin 4'üdür; f'den g 2, e 10 gelir. g seçilir; g'den h 1 gelir. h seçilir. Sonra d (7) ve e (9) seçilir. Ekleme sırası a, b, c, i, f, g, h, d, e; toplam ağırlık $4+8+2+4+2+1+7+9 = 37$ (python ile doğrulandı). Hoca, başka bir başlangıç düğümü ya da eşitlikte başka seçim ile farklı ama yine minimum maliyetli bir ağaç bulunabileceğini söyler.

**Prim'in karmaşıklığı.** Kuyruğa $V$ düğümün eklenmesi $O(V \lg V)$, $V$ kez EXTRACT-MIN $O(V \lg V)$, en fazla $E$ kez DECREASE-KEY $O(E \lg V)$ tutar; toplam $O(E \lg V)$. Fibonacci heap'te DECREASE-KEY $O(1)$ olduğu için toplam $O(V \lg V + E)$'ye iner; kenar sayısı genelde fazla olduğundan bu daha iyidir. Hoca bu yüzden Prim'in pratikte Kruskal'dan daha verimli yazılabileceğini söyler. Günlük hayat örneği: bir köyün muhtarı ya da belediye başkanı bütün evleri en az asfaltla birbirine bağlamak istiyorsa bu bir MST problemidir.

**Tek kaynaklı en kısa yol ve Dijkstra.** Problem, bir kaynak düğümden erişilebilen bütün düğümlere giden en düşük maliyetli yolları bulmaktır. Navigasyon uygulamaları (kenar ağırlığı dakika olarak verildiğinde en hızlı yol), ağlarda paket yönlendirme ve sosyal ağ analizindeki merkezilik ölçüleri tipik uygulamalardır. Kampüsler arası yol örneğinde uygulama en kısa süreli rotayı 23 dakika, ikinci ve üçüncü alternatifleri 25 ve 26 dakika olarak verir; mesafe ile süre arasında bir denge de kurar (ekrandan, 00:55:00). Olası bütün rotaları sayan kaba kuvvet çözümü pratikte çalışmaz.

Dijkstra'nın fikri BFS'ye dayanır. BFS'de FIFO kuyruk, düğümleri kaynaktan "dalga dalga" uzaklığa göre işler. En kısa yol aranırken ise kenar ağırlıkları önemlidir; bu yüzden FIFO kuyruk yerine anahtarı $d[v]$ olan bir öncelikli kuyruk kullanılır. Her adımda kuyruktan en küçük $d$ değerli düğüm çekilir, $S$'ye eklenir ve bütün komşuları RELAX edilir. Hoca RELAX'i "omzuna masaj yapmak", yolu "gevşetmek, rahatlatmak" diye anlatır: sonsuz ya da büyük bir tahmin, daha ucuz bir yol bulundukça düşürülür.

**Küçük RELAX örneği (ekrandan, 01:15:00).** S'den B'ye 1, B'den C'ye 1, S'den C'ye 3 ağırlıklı kenarlar vardır. S işlenince $d[B]=1$, $d[C]=3$ olur. B işlenince C için $1+1 = 2 < 3$ bulunur; $d[C]=2$, $\pi[C]=B$ yapılır. C'ye giden yol, ebeveynler üzerinden geriye gidilerek C, B, S diye bulunur.

**Yönlü 5 düğümlü örnek (ekrandan, 01:20:00 ve 01:30:00).** Kenarlar: A→B 4, A→C 2, C→B 1, B→C 3, B→D 2, C→D 4, B→E 3, C→E 5, E→D 1. Kaynak A.

| Adım | A | B | C | D | E |
|---|---|---|---|---|---|
| 1 | 0 | $\infty$ | $\infty$ | $\infty$ | $\infty$ |
| 2 (A işlendi) | 0 | 4(A) | 2(A) | $\infty$ | $\infty$ |
| 3 (C işlendi) | 0 | 3(C) | 2(A) | 6(C) | 7(C) |
| 4 (B işlendi) | 0 | 3(C) | 2(A) | 5(B) | 6(B) |
| 5 (D işlendi) | 0 | 3(C) | 2(A) | 5(B) | 6(B) |
| 6 (E işlendi) | 0 | 3(C) | 2(A) | 5(B) | 6(B) |

Parantez içi ebeveyndir. E işlenirken D için $6+1 = 7 > 5$ olduğundan değişiklik olmaz. En kısa yol ağacı: A→C (2), C→B (1), B→D (2), B→E (3). Örneğin A'dan D'ye yol A, C, B, D ve maliyet $2+1+2 = 5$.

**Ders kitabı örneği (ekrandan, 01:35:00).** Kenarlar: s→t 10, s→y 5, t→x 1, t→y 2, y→t 3, y→x 9, y→z 2, z→s 7, z→x 6, x→z 4. İşlenme sırası s, y, z, t, x. y işlenince $t$ 10'dan 8'e, $x$ 14'e, $z$ 7'ye düşer. z işlenince $x$ 13 olur; t işlenince $x$ 9 olur. Sonuç: $d[t]=8$, $d[x]=9$, $d[y]=5$, $d[z]=7$. Hoca, s'den t'ye doğrudan 10 maliyetle gitmek yerine y üzerinden dolaşmanın daha ucuz olduğunu İstanbul'da bir köprü yerine öbüründen dolaşmanın daha hızlı olabilmesine benzetir.

**Yönsüz örnek, $a \Rightarrow z$ (ekrandan, 01:40:00 ve 01:45:00).** Kenarlar: a-b 4, a-c 2, b-c 1, b-d 5, c-d 8, c-e 10, d-e 2, d-z 6, e-z 5. Sonuç tablosu: A 0, B 3 (C), C 2 (A), D 8 (B), E 10 (D), Z 14 (D). Z'den geriye gidilerek yol $a, c, b, d, z$ ve maliyet $2+1+5+6 = 14$ bulunur. Yönsüz grafta da algoritma aynıdır; ziyaret edilmiş düğümlere bir daha bakılmaz.

Üç örneğin sonuçları python ile doğrulandı.

> **Ders sonrası not:** Slayttaki Dijkstra sözde kodunda döngü koşulu "while $Q = \emptyset$" diye yazılmıştır (ekrandan, 01:10:00); doğrusu "while $Q \neq \emptyset$"dir. Hoca da anlatımda "Q boş küme olmadığı sürece" der.

> **Ders sonrası not:** Tekrar edilen Kruskal sözde kodunda koşul "FIND-SET(u) = FIND-SET(v)" diye yazılmıştır (ekrandan, 00:05:00); kenarın alınması için iki ucun farklı kümelerde olması gerekir, doğrusu "FIND-SET(u) $\neq$ FIND-SET(v)"dir.

> **Ders sonrası not:** Hoca "bütün kenar ağırlıkları pozitif olmalı" der; slayttaki koşul $w(u,v) \ge 0$'dır, yani sıfır ağırlıklı kenarlara izin vardır. Doğru ifade "negatif olmayan" ağırlıklardır.

> **Ders sonrası not:** Hoca karmaşıklık anlatırken "her extract min'de V log V" der; slayta göre tek bir EXTRACT-MIN $O(\lg V)$'dir, $|V|$ çağrının toplamı $O(V \lg V)$'dir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
