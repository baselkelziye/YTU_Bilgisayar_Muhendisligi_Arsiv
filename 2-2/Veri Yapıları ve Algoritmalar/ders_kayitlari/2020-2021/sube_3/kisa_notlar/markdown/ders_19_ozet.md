# Ders 19 Çalışma Özeti

## Genel Konular

- Graf gösterimlerinin kısa tekrarı
  - Graf düğümlerden (vertex) ve kenarlardan (edge) oluşur: $G = \langle V, E \rangle$. Yönlü ve yönsüz graflar, ağırlıklandırılmış graflar vardır; ağırlıklı grafta bağlantısı olmayan iki düğüm arasındaki ağırlık sonsuz kabul edilebilir.
  - Saklama için iki yapı: komşuluk matrisi (adjacency matrix) ve komşuluk listesi (adjacency list).
  - Kenar sayısı fazla olan yoğun (dense) graflarda matris, kenar sayısı az olan seyrek (sparse) graflarda bağlı listeler daha uygundur. Matris $V^2$ yer kaplar ama üzerinde işlem yapmak daha kolaydır.
- Bağlantılılık (connectivity) ve çevrimsizlik (acyclic)
  - Bağlantılı grafta her düğüme bir yoldan ulaşılabilir. Bir düğüm bile ana grafa bağlı değilse graf bağlantılı değildir.
  - Kapalı çevrim (cycle) içermeyen graf çevrimsizdir (acyclic). Çevrim içeren graftan doğrudan ağaç elde edilemez.
  - Bağlantısız ağaç parçalarının bir araya gelmesiyle oluşan yapıya orman (forest) denir.
  - Bu iki özelliğin kontrolü, grafın ağaç olup olmadığını ve üzerinde bazı işlemlerin yapılıp yapılamayacağını gösterir.
- Spanning tree (kapsayan ağaç)
  - Grafın bütün düğümlerini içeren, çevrimsiz ve bağlantılı alt yapıdır. Bir grafın birden fazla spanning tree'si olabilir.
  - Spanning tree aranacak grafın bağlantılı olması gerekir; çevrimsiz olması gerekmez. Oluşan spanning tree ise mutlaka çevrimsizdir.
- Minimum spanning tree (MST)
  - Ağırlıklı bir grafta kenar ağırlıkları toplamı en küçük olan spanning tree'dir.
  - Bir grafta birden fazla MST olabilir. Birini bulmak, hepsini bulmaktan daha kolay bir problemdir.
  - Derste gezgin satıcı problemi (traveling salesman) ve kaba kuvvet (brute force) yaklaşımın kombinatorik patlaması bağlam olarak anıldı.
- Kruskal algoritması
  - Kenarlar ağırlıklarına göre küçükten büyüğe sıralanır. Boş bir kümeyle başlanır; sıradaki en küçük kenar, çevrim oluşturmuyorsa kümeye eklenir, oluşturuyorsa atlanır.
  - $V-1$ kenar eklendiğinde (bütün düğümler bağlandığında) algoritma durur.
  - Çevrim kontrolü ayrık kümeler (disjoint subsets) ve union-find mantığıyla yapılır: `belongs` dizisi, `find` ve `union` işlemleri.
  - Karmaşıklığı belirleyen adım sıralamadır: $O(E \log V)$. Seyrek graflar için önerilir.
- Prim algoritması
  - Herhangi bir düğümden başlanır. Her adımda seçilmiş düğümler kümesinden seçilmemiş düğümlere giden kenarlar arasından en küçüğü seçilir.
  - Eşit ağırlıklı adaylar arasında seçim serbesttir; farklı seçimler farklı ama aynı toplamlı MST'ler verebilir.
  - Matris tabanlı uygulamada `cost`, `distance`, `from`, `visited` dizileri kullanılır. Yoğun graflar için önerilir.
- Açgözlü (greedy) yaklaşım
  - Kruskal ve Prim açgözlü algoritmalardır: her adımda o andaki en iyi seçenek alınır, verilen karar geri alınmaz.
  - Açgözlü seçimin üç özelliği: uygulanabilir (feasible), yerel olarak en iyi (locally optimal), geri alınamaz (irrevocable).

## Hocanın Özellikle Vurguladığı Kısımlar

- Spanning tree için grafın bağlantılı olması şarttır
  - Tek bir düğüm bile grafa bağlı değilse spanning tree ya da MST aramanın anlamı yoktur, bulunamaz.
  - Üzerinde çalışılan grafın çevrimsiz olması gerekmez; yalnız oluşan ağaç çevrimsizdir.
- MST tek olmak zorunda değildir
  - Prim örneğinde BF yerine CF seçilince ağaç değişti, toplam (15) değişmedi.
- Kruskal'da çevrim kontrolü
  - Bir kenarın iki ucu aynı kümedeyse (`find` aynı değeri döndürüyorsa) kenar çevrim oluşturur ve alınmaz.
  - Kodda bütün kenarları gezmek gereksizdir; ağaçta $V-1$ kenar olunca döngü bitirilmelidir.
- Kruskal'ın karmaşıklığını sıralama belirler
  - `union` $O(n)$, `find` $O(1)$, kenar döngüsü $O(E)$; sıralama bunlardan baskındır.
- MST senaryosunda geri dönüş maliyeti yoktur
  - Tek bir kişinin gidip geri döndüğü bir tur değil; her noktaya ayrı araç gönderildiği, toplam bağlantı maliyetinin en küçük olduğu durum düşünülmelidir.
- Prim, Kruskal'a göre anlaşılması ve uygulanması daha zor bir algoritmadır; bu yüzden ders Kruskal ile başladı.

## Kısa Tekrar Notları

- Spanning tree: bütün düğümler + çevrimsiz + bağlantılı. $V$ düğümlü grafta $V-1$ kenar içerir.
- MST: kenar ağırlıkları toplamı en küçük spanning tree; birden fazla olabilir.
- Küçük örnek (a-b 1, a-d 2, c-d 3, a-c 5): spanning tree'ler 6, 9 ve 8; MST ağırlığı 6.
- Büyük örnek (6 düğüm, 10 kenar): Kruskal ve Prim ikisi de toplam 15 buldu.
- Kruskal: sırala → en küçükten başla → çevrim yoksa ekle → $V-1$ kenarda dur.
- Union-find: başta `belongs[i] = i`; birleşmede bir kümenin bütün etiketleri diğerininkine çevrilir.
- Kruskal $O(E \log V)$, seyrek graflara uygun; Prim yoğun graflara uygun.
- Prim: bir düğümden başla → seçilmiş kümeden dışarı giden en küçük kenarı ekle → `distance` dizisini güncelle.
- Greedy: feasible, locally optimal, irrevocable.

## Detaylı Açıklamalar

- Bağlantılılık ve çevrimsizlik örnekleri: Derste dört düğümlü, köşegeni olan bir dikdörtgen hem bağlantılı hem çevrimli (not acyclic) örnek olarak çizildi (ekrandan, 00:15:00). A-B, A-C, C-D kenarlı ve E düğümü ayrı duran yapı bağlantısız örnektir; A kökünden B, C, D'ye inen bir ağaç ile yalnız duran E birlikte "forest" olarak adlandırıldı. Z biçimli üç kenarlı yapı ise çevrimsiz örnek olarak verildi.
- Spanning tree örnekleri: A-B-C-D köşeli ve A-D köşegenli grafta aynı dört düğümü dolaşan birkaç farklı spanning tree çizildi (ekrandan, 00:15:00). Her biri dört düğümü üç kenarla, çevrim oluşturmadan bağlar.
- MST'nin bulunması (küçük örnek): Kenarlar a-b 1, a-c 5, a-d 2, c-d 3 (ekrandan, 00:35:00). a-b her ağaçta bulunmak zorundadır; a-c-d çevriminden bir kenar çıkarılarak üç spanning tree elde edilir:
  - $T_1$: a-b, a-d, c-d → $1+2+3 = 6$
  - $T_2$: a-b, a-c, c-d → $1+5+3 = 9$
  - $T_3$: a-b, a-c, a-d → $1+5+2 = 8$
  - En küçük toplam $T_1$'dedir, MST $T_1$'dir.
- Kruskal örneği: Kenarlar (ekrandan, 00:35:00) sıralı olarak bc 1, ef 2, ab 3, bf 4, cf 4, af 5, df 5, ae 6, cd 6, de 8; $E = 10$, $V = 6$.
  - bc, ef, ab, bf eklenir. cf çevrim (b-c-f) oluşturduğu için atlanır; af de çevrim oluşturur (a-b-f), atlanır. df eklenir. Bu noktada 5 kenar eklenmiştir ve bütün düğümler bağlıdır; ae, cd, de'ye bakmaya gerek yoktur.
  - Toplam: $1+2+3+4+5 = 15$.
- Kruskal kodu (derste online derleyicide yazıldı, ekrandan, 01:35:00 ve 02:20:00): Kenarlar `edge` (u, v, w) yapısında, kenar listeleri `EDGELIST` (data dizisi ve n) yapısında tutulur. Komşuluk matrisinin alt üçgeni taranıp kenar listesi kurulur, `sort()` çağrılır (gövdesi derste yazılmadı), her düğüm kendi kümesine atanır (`belongs[i] = i`), sonra kenarlar sırayla incelenir: `find` iki ucun küme etiketini verir, etiketler farklıysa kenar `spanlist`'e eklenir ve `union` ile kümeler birleştirilir. `union`, `belongs` içinde `c2` olan bütün etiketleri `c1` yapar.
  - Döngü sonradan `while((i<elist.n)&&(spanlist.n<numberOfVertices))` biçimine çevrildi. Doğru durma koşulu `spanlist.n < numberOfVertices-1`'dir; ekrandaki koşulla döngü yine doğru ağacı verir ama bütün kenarları gezer (bkz. Ders sonrası not).
- Union-find çizimi (ekrandan, 01:55:00): a) şıkkında u ve v aynı kümededir (etiketleri 1), u-v kenarı çevrim oluşturur, alınmaz. b) şıkkında u'nun kümesi 1, v'nin kümesi 2 etiketlidir; kenar alınır, sonra 2'ler 1'e çevrilir. Alttaki örnekte A..E, U, V başta 0..6 etiketlidir; A-B birleşince 1-1, U-V birleşince 6-6 olur; B-U kenarı gelirse hepsi 6 (ya da 1) olur.
- Prim örneği (ekrandan, 02:15:00): A'dan başlanır. A'nın kenarları 3 (B), 5 (F), 6 (E) → AB 3. Sonra {A, B}'den çıkan en küçük kenar BC 1. Sonra BF 4 ve CF 4 eşit adaydır; BF seçildi. Sonra FE 2, en son FD 5. Toplam $3+1+4+2+5 = 15$. CF seçilseydi de toplam $3+1+4+5+2 = 15$ olurdu.
- Prim kodu (ekrandan, 02:35:00 ve 02:40:00): `cost` matrisi bağlantı yoksa `infinity` (9999), varsa kenar ağırlığıdır. `distance[i]` seçilmiş kümeye en yakın uzaklığı, `from[i]` bu uzaklığın hangi düğümden geldiğini tutar. Her turda ziyaret edilmemiş ve `distance`'ı en küçük düğüm `v` seçilir, `u = from[v]` ile kenar `spanning` matrisine iki yönlü yazılır, `v` ziyaret edildi yapılır, sonra `cost[i][v] < distance[i]` olan düğümlerin `distance` ve `from` değerleri güncellenir. Döngü `numberOfEdges = n-1` kenar eklenince biter.
- Ders sonrası notlar:
  - Hoca Kruskal kodunda `numberOfVertices` koşulunun yeterli olduğunu kabul etti; doğrusu $V$ düğüm için $V-1$ kenardır. `spanlist.n < numberOfVertices` koşuluyla 5 kenar eklendikten sonra döngü altıncı kenarı arar, bulamaz ve bütün kenarları gezerek biter. Erken durmak için koşul `spanlist.n < numberOfVertices-1` olmalıdır. Örnek grafta bu koşul 10 yerine 7 kenar inceledi (ajan tarafından derlenip denendi).
  - Ekrandaki kodda `union` adlı fonksiyon C'de derlenmez, çünkü `union` ayrılmış bir anahtar kelimedir; fonksiyonun adı değiştirilmelidir (örneğin `unionSet`). Ayrıca prototipte `void find(...)` yazılmış, tanımı `int find(...)` olarak yapılmıştır; ikisi aynı olmalıdır.
  - Hoca Prim'in Dijkstra algoritmasından türediğini söyledi. Büyük olasılıkla tarih sırası terstir: Prim'in algoritması (1957, daha önce Jarník 1930) Dijkstra'nın algoritmasından (1959) öncedir; ikisi benzer bir mantığı paylaşır.
  - MST gezgin satıcı probleminin çözümü değildir; TSP bir tur (çevrim) arar, MST ise ağaçtır. MST, TSP için yaklaşık çözüm yöntemlerinde kullanılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
