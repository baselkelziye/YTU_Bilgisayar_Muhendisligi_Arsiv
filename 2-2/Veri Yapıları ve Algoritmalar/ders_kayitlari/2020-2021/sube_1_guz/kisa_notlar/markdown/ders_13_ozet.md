# Ders 13 Çalışma Özeti: Topolojik Sıralama, Güçlü Bağlı Bileşenler, Minimum Yayılan Ağaç (MST) ve Kruskal Algoritması

## Genel Konular

- Topolojik sıralama (topological sort)
  - Yönlü çevrimsiz bir grafta (DAG, $G=(V,E)$) her $(u,v)$ kenarı için $u$'nun $v$'den önce geldiği doğrusal bir sıralamadır (ekrandan, 00:15:00).
  - Grafın düğümlerini, bütün kenarlar soldan sağa gidecek biçimde bir çizgiye dizmek gibi düşünülür.
  - Graf yönlü olmalıdır; çevrim varsa ileriye akan mantıksal bir sıra kurulamaz.
  - Çözüm DFS ile yapılır: DFS her düğümün bitiş zamanını ($v.f$) hesaplar, bitiş zamanına göre sıralanan düğümler topolojik sırayı verir.
  - Kullanım alanı: olayların oluş sırasını modellemek, örneğin bir simülasyon motorunda olayları düğüm, bağımlılıkları kenar olarak tutup sıraya dizmek.
- Güçlü bağlı bileşenler (Strongly Connected Components, SCC)
  - Yönlü bir grafta, içindeki her $u,v$ çifti için hem $u$'dan $v$'ye hem $v$'den $u$'ya yol bulunan en büyük $C \subseteq V$ düğüm kümesidir (ekrandan, 00:25:00).
  - İki DFS ile bulunur: önce $G$ üzerinde DFS, sonra kenar yönleri ters çevrilmiş $G^T$ üzerinde DFS.
  - İkinci DFS'te ana döngü düğümleri birinci DFS'in bitiş zamanlarına göre azalan sırada dolaşır; ortaya çıkan her DFS ağacı bir SCC'dir.
  - Her SCC tek bir düğüme indirgenirse çevrimsiz bileşen grafı ($G^{SCC}$) elde edilir.
  - Kullanım: sosyal ağlarda sıkı ilişkili grupları (ör. birlikte konuşan hesap toplulukları) ya da gen/protein ağlarında yoğun ilişkili bölgeleri bulmak.
- Minimum yayılan ağaç (Minimum Spanning Tree, MST)
  - Köy muhtarı örneği: bütün evler yollarla birbirine bağlanmalı, toplam yol maliyeti en az olmalı (ekrandan, 00:35:00).
  - Evler düğüm, olası yollar kenar, yol maliyetleri kenar ağırlığıdır: $w: E \rightarrow \mathbb{R}$.
  - Bütün düğümleri kapsayan ve toplam ağırlığı en küçük olan ağaca MST denir.
  - MST'nin $|V|-1$ kenarı olur, çevrim içermez; bir graf için birden fazla MST olabilir (ekrandan, 00:40:00).
- Genel (generic) MST algoritması
  - Boş bir $A$ kenar kümesiyle başlanır; $A$ yayılan ağaç olana kadar her adımda $A$ için "güvenli" bir kenar bulunup eklenir (ekrandan, 00:45:00).
  - Döngü şartı: $A$ her adımda bir MST'nin alt kümesi olmalıdır.
  - Güvenli kenar: eklendiğinde çevrim oluşturmayan ve $A$'yı bir MST'nin alt kümesi olarak tutan kenardır.
  - Her adımda o an en iyi (en ucuz) seçimi yapmak açgözlü (greedy) stratejidir; MST greedy yöntemlerle çözülebilir.
  - $A$, bağlı bileşenlerden oluşan bir ormandır; başta her bileşen tek düğümdür, her güvenli kenar iki bileşeni birleştirir, $|V|-1$ adımda tek bir ağaç kalır (ekrandan, 00:50:00).
- Kruskal'ın MST algoritması
  - Her düğüm ayrı bir bileşen olarak başlar; kenarlar ağırlığa göre artan sırada taranır; iki farklı bileşeni birleştiren en hafif kenar seçilir (ekrandan, 00:55:00).
  - Kenarın iki ucunun aynı bileşende olup olmadığı ayrık küme (disjoint set) veri yapısıyla (MAKE-SET, FIND-SET, UNION) denetlenir.
  - Karmaşıklık: sıralama $O(E \log E)$, toplamda $O(E \log V)$; kenarlar sıralı gelirse neredeyse doğrusal, $O(E\,\alpha(V))$.
- Prim'in MST algoritması
  - Yalnızca adı anıldı; analizi sonraki derse bırakıldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Topolojik sıralama ve SCC için DFS'in bitiş zamanları kullanılır
  - DFS'in her düğüme yazdığı keşif/bitiş zamanları (bir sayaçla tutulan iki tamsayı) bu iki uygulamanın temelidir.
  - Topolojik sıralamada her düğüm bitince bağlı listenin başına eklenir; liste sonunda topolojik sırayı verir.
- Güvenli kenar çevrim oluşturmamalıdır
  - Muhtar açısından çevrim oluşturan bir yol "fazladan dökülen asfalt"tır; zaten birbirine ulaşabilen iki evi yeniden bağlamak para israfıdır.
  - Amaç her evin diğerine en kısa yoldan gitmesi değil, toplam maliyetin en az olmasıdır.
- MST greedy bir yaklaşımla çözülür
  - Her adımda o anda en ucuz kenarı seçmek, haftalardır görülen açgözlü algoritma fikrinin uygulamasıdır.
  - İki parçayı birbirine bağlayan daha ucuz bir kenar bulunursa pahalı olan bırakılıp ucuz olan seçilir.
- MST tek olmak zorunda değildir
  - Aynı ağırlıklı kenarların sıralanma biçimine göre farklı ama toplam ağırlığı aynı MST'ler çıkabilir.

## Kısa Tekrar Notları

- Topolojik sıralama yalnız yönlü çevrimsiz graflarda (DAG) tanımlıdır.
- TOPOLOGICAL-SORT: DFS ile $v.f$ hesapla, biten düğümü bağlı listenin başına ekle, listeyi döndür.
- Giyinme örneğinde topolojik sıra: çorap, iç çamaşırı, pantolon, ayakkabı, saat, gömlek, kemer, kravat, ceket (ekrandan, 00:20:00).
- SCC: DFS($G$) → $G^T$ oluştur → bitiş zamanına göre azalan sırada DFS($G^T$) → her ağaç bir SCC.
- $G^T = (V, E^T)$, $E^T = \{(u,v) : (v,u) \in E\}$.
- MST: $|V|-1$ kenar, çevrim yok, toplam ağırlık en az, tek olmayabilir.
- Generic MST: $A=\emptyset$; $A$ yayılan ağaç değilken güvenli $(u,v)$ bul, $A = A \cup \{(u,v)\}$.
- Kruskal: kenarları artan ağırlıkla sırala; $\text{FIND-SET}(u) \neq \text{FIND-SET}(v)$ ise kenarı al ve UNION yap.
- Kruskal karmaşıklığı $O(E \log V)$; kenarlar sıralıysa $O(E\,\alpha(V))$.
- Kruskal 1956 tarihli, eski ama çok sağlam bir greedy algoritmadır.

## Detaylı Açıklamalar

- **Topolojik sıralama.** Yönlü çevrimsiz bir grafta $(u,v)$ kenarı "$u$, $v$'den önce olmalı" anlamına gelir. Topolojik sıralama bu kısıtların hepsine uyan doğrusal bir düğüm dizisidir. Algoritma DFS'e dayanır: DFS bütün düğümlerin bitiş zamanlarını hesaplar; bir düğüm bittiğinde bağlı listenin başına eklenir; liste döndürülür (ekrandan, 00:15:00). Böylece liste bitiş zamanına göre azalan sırada olur.
- **Giyinme örneği** (ekrandan, 00:20:00). Düğümler: iç çamaşırı (undershorts), pantolon (pants), kemer (belt), gömlek (shirt), kravat (tie), ceket (jacket), çorap (socks), ayakkabı (shoes), saat (watch). Kenarlar: iç çamaşırı → pantolon, iç çamaşırı → ayakkabı, pantolon → ayakkabı, pantolon → kemer, çorap → ayakkabı, gömlek → kemer, gömlek → kravat, kravat → ceket, kemer → ceket. Saat hiçbir şeye bağlı değildir. DFS'in keşif/bitiş zamanları:

  | Düğüm | Keşif/Bitiş |
  |---|---|
  | gömlek | 1/8 |
  | kravat | 2/5 |
  | ceket | 3/4 |
  | kemer | 6/7 |
  | saat | 9/10 |
  | iç çamaşırı | 11/16 |
  | pantolon | 12/15 |
  | ayakkabı | 13/14 |
  | çorap | 17/18 |

  Bitiş zamanına göre azalan sıra: çorap (18), iç çamaşırı (16), pantolon (15), ayakkabı (14), saat (10), gömlek (8), kemer (7), kravat (5), ceket (4). Bu dizide bütün kenarlar soldan sağa gider (python ile denetlendi).
- **Güçlü bağlı bileşenler.** SCC, birbirine iki yönlü erişebilen düğümlerin en büyük kümesidir. Algoritma: (1) DFS($G$) ile bitiş zamanlarını ($u.f$) hesapla, (2) $G^T$'yi oluştur (bitişiklik matrisinde tutuluyorsa matrisin transpozu; yönlü graf simetrik olmadığından $G^T \neq G$), (3) DFS($G^T$) çağır, ana döngüde düğümleri $u.f$'ye göre azalan sırada dolaş, (4) ikinci DFS'in ormanındaki her ağacın düğümlerini ayrı bir SCC olarak ver.
- **SCC örneği** (ekrandan, 00:30:00). Sekiz düğümlü örnekte birinci DFS'in zamanları: a 13/14, b 11/16, c 1/10, d 8/9, e 12/15, f 3/4, g 2/7, h 5/6. Bileşenler: $\{a,b,e\}$, $\{c,d\}$, $\{f,g\}$, $\{h\}$ (h kendine dönen bir kenarla tek başına bileşendir). $G^T$ üzerindeki DFS ağaçlarının kökleri b, c, g, h düğümleridir. Her bileşen tek düğüme indirilince $abe$, $cd$, $fg$, $h$ düğümlerinden oluşan çevrimsiz bileşen grafı çıkar.
- **MST problemi.** Muhtar köyü yönsüz bir graf olarak modeller: evler düğüm, olası yollar kenar, mühendislerin çıkardığı yapım maliyetleri ağırlıktır. Çevrim içeren bir yol ağı fazladan yol demektir; bu yüzden aranan yapı bir ağaçtır. Bütün düğümleri kapsayan ağaçlar arasında toplam ağırlığı en küçük olana MST denir. Maliyet para, kilometre ya da süre olabilir.
- **Generic MST ve güvenli kenar** (ekrandan, 00:45:00). Örnek grafta en ucuz kenar $(c,f)$'dir (ağırlık 1). O ana kadar oluşan ağaçta $c \in S$, $f \in V-S$ olsun: $f$ herhangi bir MST'de en az bir kenarla ağaca bağlanmak zorundadır; o halde en ucuzunu seçmek mantıklıdır (greedy seçim stratejisi). Ama c, e, f zaten bağlıyken ağırlığı 3 olan $(c,e)$ kenarı çevrim oluşturur, seçilmez. İki bileşeni bağlayan bir $(x,y)$ kenarı yerine aynı iki parçayı daha ucuza bağlayan bir $(u,v)$ kenarı varsa, $(x,y)$ çıkarılıp $(u,v)$ alınabilir; ağaç yapısı bozulmaz, toplam maliyet düşer. <!-- BELİRSİZ: kesim (cut) şeklinin bulunduğu slayt karelerde yok; bu kısım altyazıdan yazıldı. -->
- **Kruskal algoritması** (ekrandan, 01:00:00):

  ```text
  KRUSKAL(V, E, w)
  A <- {}
  for each vertex v in V
      do MAKE-SET(v)
  sort E into nondecreasing order by weight w
  for each (u, v) taken from the sorted list
      do if FIND-SET(u) != FIND-SET(v)
          then A <- A U {(u, v)}
               UNION(u, v)
  return A
  ```

  - Ders sonrası not: Slaytta koşul `FIND-SET(u) = FIND-SET(v)` biçiminde yazılıydı; hoca da "eşit çıkmıyorsa güvenli kenar değildir" dedi. Doğrusu tersidir: iki uç farklı kümedeyse ($\neq$) kenar güvenlidir ve alınır, aynı kümedeyse çevrim oluşturur ve atlanır.
- **Kruskal örneği** (ekrandan, 01:05:00 ve 01:10:00). Dokuz düğümlü grafın kenarları: a–b 4, a–h 8, b–c 8, b–h 11, c–d 7, c–f 4, c–i 2, d–e 9, d–f 14, e–f 10, f–g 2, g–h 1, g–i 6, h–i 7. Artan sırayla: g–h 1 al; c–i 2 al; f–g 2 al; a–b 4 al; c–f 4 al; g–i 6 atla (çevrim); c–d 7 al; h–i 7 atla; a–h 8 al (iki bileşen birleşir); b–c 8 atla; d–e 9 al (e bağlanır, ağaç tamam); e–f 10, b–h 11, d–f 14 atla. MST'nin 8 kenarı ve toplam ağırlığı 37'dir (toplam derste söylenmedi, python ile hesaplandı).
- **Karmaşıklık.** $A$'yı başlatmak sabit, MAKE-SET döngüsü $|V|$ işlem, kenarları sıralamak $O(E \log E)$, FIND-SET/UNION işlemleri kenar sayısı kadar. Toplam en kötü durum $O(E \log V)$'dir. Kenarlar zaten sıralıysa sıralama maliyeti kalkar ve süre $O(E\,\alpha(V))$ olur; $\alpha(V)$ düğüm sayısına bağlı, çok yavaş büyüyen bir katsayıdır, bu yüzden süre doğrusala çok yakındır.
- **Tarihçe.** Algoritma Joseph Kruskal'a aittir ve 1956 tarihlidir. Kruskal bilgisayar bilimlerinde ayrıca çok boyutlu ölçekleme (multidimensional scaling, MDS) yöntemiyle tanınır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
