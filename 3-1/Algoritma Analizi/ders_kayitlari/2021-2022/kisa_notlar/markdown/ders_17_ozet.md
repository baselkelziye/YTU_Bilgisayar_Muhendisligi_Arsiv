# Ders 17 Çalışma Özeti

## Genel Konular

- Dal ve sınır (branch and bound) yaklaşımının tekrarı
  - Optimizasyon (maksimizasyon ya da minimizasyon) problemlerinde kullanılır. Bir amaç fonksiyonu (objective function) belirli kısıtlar (constraints) altında en iyi değere getirilmeye çalışılır.
  - Kısıtları sağlayan her çözüm uygun çözümdür (feasible solution). Uygun çözümler içindeki en iyisi optimal çözümdür (optimal solution).
  - Durum uzayı ağacındaki (state space tree) her düğüm için bir sınır hesaplanır: minimizasyonda alt sınır (lower bound, $lb$), maksimizasyonda üst sınır (upper bound, $ub$).
  - Ekranda yöntemin adı "best-first branch and bound" olarak yazılmıştır: o ana kadar açılmamış yapraklar içinden sınırı en umut verici olan düğüm dallandırılır (ekrandan, 00:30:00).
- Atama problemi (assignment problem)
  - Dört kişi ($a, b, c, d$) ve dört iş vardır; her kişinin her işi yapma maliyeti bir maliyet matrisinde verilir. Her kişiye farklı bir iş atanarak toplam maliyet en aza indirilir.
  - Maliyet matrisi (satırlar kişi $a$-$d$, sütunlar iş 1-4) (ekrandan, 00:30:00): $a: 9, 2, 7, 8$; $b: 6, 4, 3, 7$; $c: 5, 8, 1, 8$; $d: 7, 6, 9, 4$.
  - Başlangıç alt sınırı: kısıt yokmuş gibi her satırın en küçük değeri toplanır: $lb = 2+3+1+4 = 10$.
  - $a$'nın işleri için alt sınırlar: $a\to1$: $9+3+1+4=17$; $a\to2$: $2+3+1+4=10$; $a\to3$: $7+4+5+4=20$; $a\to4$: $8+3+1+6=18$.
  - En küçük alt sınırlı düğüm ($a\to2$) dallandırılır: $b\to1$: $13$; $b\to3$: $14$; $b\to4$: $17$.
  - $b\to1$ altında: $c\to3, d\to4$ için maliyet $13$; $c\to4, d\to3$ için maliyet $25$ (inferior solution).
  - Optimal atama: $a\to2$, $b\to1$, $c\to3$, $d\to4$; toplam maliyet $13$. Alt sınırı $13$'ten küçük olmayan bütün yapraklar ($14, 17, 17, 20, 18$) budanır.
  - Bu problem için daha iyi bir çözüm yöntemi olarak Macar algoritması (Hungarian algorithm) anıldı.
- Sırt çantası problemi (knapsack problem) ve dal ve sınır
  - Kapasite $W = 10$. Eşyalar (ağırlık, değer, değer/ağırlık) (ekrandan, 00:35:00): 1: $(4, 40, 10)$; 2: $(7, 42, 6)$; 3: $(5, 25, 5)$; 4: $(3, 12, 4)$.
  - Eşyalar önce $v_1/w_1 \ge v_2/w_2 \ge \dots \ge v_n/w_n$ olacak biçimde sıralanmalıdır.
  - Üst sınır: $ub = v + (W - w)\cdot(v_{i+1}/w_{i+1})$; yani alınan değere, kalan kapasitenin sıradaki en iyi birim değerle doldurulmuş hâli eklenir.
  - Ağaç (ekrandan, 00:40:00): kök $w=0, v=0, ub=100$; 1 ile $ub=76$, 1 olmadan $ub=60$; 1 ve 2 ile $w=11$ (uygun değil); 1 var 2 yok $ub=70$; 3 ile $w=9, v=65, ub=69$; 3 olmadan $ub=64$; 4 ile $w=12$ (uygun değil); 4 olmadan $w=9, v=65$.
  - Sonuç: 1. ve 3. eşyalar, toplam ağırlık 9, değer 65. Karşılaştırma için 2. ve 4. eşyalar 10 birimi doldurur ama değer yalnız 54'tür.
- P, NP, NP-tam (NP-complete) ve NP-zor (NP-hard) sınıfları
  - Tanım 1: En kötü durum zaman verimliliği $O(p(n))$ olan, yani girdi boyutunun bir polinomuyla sınırlı algoritma problemi polinom zamanda çözer (ekrandan, 00:45:00). Polinom zamanda çözülebilen problemler "tractable", çözülemeyenler "intractable" olarak adlandırılır.
  - Tanım 2: P sınıfı, (deterministik) bir algoritmayla polinom zamanda çözülebilen karar problemlerinin sınıfıdır.
  - Polinom örnekleri: $n$, $\log n$, $n\log n$, $n^2$, $n^3$, $n^k$; ikili arama, doğrusal arama, en kısa yol problemi. Üstel örnekler: $2^n$, $3^n$, $n^n$, $n!$.
  - Belirlenimsiz (non-deterministic) algoritmanın iki aşaması vardır: tahmin (guessing) ve doğrulama (verification). NP problemlerinde verilen bir çözüm adayı polinom zamanda doğrulanabilir.
  - Tanım 5: $D_1$ karar problemi, $D_1$'in örneklerini $D_2$'nin örneklerine dönüştüren ve (1) "evet" örneklerini "evet"e, "hayır" örneklerini "hayır"a götüren, (2) polinom zamanda hesaplanabilen bir $t$ fonksiyonu varsa $D_2$'ye polinom zamanda indirgenebilir (ekrandan, 01:00:00).
  - Tanım 6: Bir karar problemi $D$, (1) NP sınıfındaysa ve (2) NP'deki her problem $D$'ye polinom zamanda indirgenebiliyorsa NP-tamdır (ekrandan, 01:10:00).
  - NP-tam örnekleri: gezgin satıcı (traveling salesman), sırt çantası, graf boyama (ekrandan, 00:55:00).
  - Küme çizimi: P, NP'nin içindedir; NP-tam bölge, NP ile NP-zor kümesinin kesişimidir; altında $P \ne NP$ yazar (ekrandan, 01:10:00).
  - Durma problemi (halting problem): bir programın verilen bir girdiyle durup durmayacağını genel olarak belirleyen bir program yazılamaz; problem karar verilemez (undecidable) ve NP-zordur.
- Geri izleme (backtracking) ile Hamilton çevrimi
  - Geri izleme, budamalı derinlik öncelikli aramadır (DFS with pruning) (ekrandan, 01:15:00).
  - Hamilton çevrimi: bir graftaki bütün düğümlere birer kez uğrayıp başlangıç düğümüne dönen çevrim.
  - Örnek grafta (A-G düğümleri) A, C, B, E, D, F, G, A çevrimi bulunur; A, C, D, F, G, A dalı B ve E'ye uğramadığı için elenir (ekrandan, 01:20:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Sırt çantasında birim değere göre sıralama
  - Eşyalar karışık verilirse önce değer/ağırlık oranına göre büyükten küçüğe sıralanmalıdır; üst sınır hesabı bu sıraya dayanır.
- Budama mantığı
  - Bir yaprağın sınırı eldeki en iyi çözümden daha iyi değilse o yaprağın altına inilmez. Sınırı daha iyi olan "umut veren" (promising) yapraklar incelenmeye devam eder.
  - Maksimizasyon örneğinde $v = 65$ bulunduktan sonra üst sınırı 60 olan düğüme bakmaya gerek olmadığı bir öğrenci sorusu üzerine teyit edildi.
- NP problemlerinde çözüm ile doğrulama farkı
  - NP problemlerinde kesin çözümü polinom zamanda bulmak beklenmez; ama "evet/hayır" sorusunun cevabı ve verilen bir adayın doğruluğu polinom zamanda kontrol edilebilir.
- $P = NP$ sorusu
  - Hâlâ açık bir problemdir, bu yüzyılın bir milyon dolarlık sorularından biri olarak anıldı. Literatürde P ve NP ayrı değerlendirilir.

## Kısa Tekrar Notları

- Uygun çözüm kısıtları sağlar; optimal çözüm uygun çözümlerin en iyisidir.
- Minimizasyonda alt sınır, maksimizasyonda üst sınır kullanılır.
- Atama örneği: başlangıç $lb = 10$, optimal atama $a\to2, b\to1, c\to3, d\to4$, maliyet $13$.
- Sırt çantası örneği: $W = 10$, en iyi seçim {1, 3}, ağırlık 9, değer 65.
- Sırt çantası üst sınırı: $ub = v + (W-w)\cdot(v_{i+1}/w_{i+1})$.
- P: deterministik polinom zamanda çözülebilen karar problemleri.
- NP: çözüm adayı polinom zamanda doğrulanabilen karar problemleri (tahmin + doğrulama aşamaları).
- NP-tam: NP'de olan ve NP'deki her problemin polinom zamanda indirgenebildiği problem.
- Durma problemi karar verilemez ve NP-zordur.
- Geri izleme = budamalı DFS; Hamilton çevrimi bütün düğümlere uğrayıp başa döner.

## Detaylı Açıklamalar

- **Atama probleminde alt sınır.** Her düğümde atanmış kişilerin maliyetleri toplanır; atanmamış her kişi için, henüz atanmamış işler arasındaki en küçük maliyet eklenir. Örneğin $a\to3$ seçildiğinde $b$ için 3. iş kullanılamaz, bu yüzden $b$'nin kalan en küçük değeri 4 olur; $c$ için 1 değeri 3. işe ait olduğundan 5 alınır, $d$ için 4 kalır: $7+4+5+4 = 20$. $a\to4$ seçildiğinde $d$ 4. işi alamaz, 6 alınır: $8+3+1+6 = 18$. En umut verici düğüm $a\to2$ ($lb=10$) dallandırılır; altında $b\to1$ ($lb = 2+6+1+4 = 13$) en iyisidir. Bu dalda $c\to3, d\to4$ tam bir atama verir (maliyet 13). Diğer tüm açık yaprakların alt sınırı 13 ya da daha büyük olduğundan arama biter. Yöntem kişi-iş dışında makine-iş, kişi-performans gibi eşleştirme problemlerine de uygulanabilir.

- **Sırt çantası ağacı.** Kökte hiç eşya yokken $ub = 0 + 10\cdot10 = 100$ olur. 1. eşya alınırsa $w=4, v=40$, kalan 6 birim 2. eşyanın birim değeriyle ($6$) doldurulur: $ub = 40 + 6\cdot6 = 76$. 1. eşya alınmazsa $ub = 0 + 10\cdot6 = 60$. 76 daha büyük olduğu için 1'li dal dallandırılır. 2. eşya eklenirse $w = 11 > 10$ olur, düğüm uygun değildir. 2 olmadan $ub = 40 + 6\cdot5 = 70$. 3. eşya eklenince $w=9, v=65$, $ub = 65 + 1\cdot4 = 69$; 3 olmadan $ub = 40 + 6\cdot4 = 64$. 3'lü düğümde 4. eşya eklenirse $w=12$ uygun değildir; eklenmezse $w=9, v=65$ olan tam bir çözüm (8. düğüm) bulunur. Geriye kalan açık düğümlerin üst sınırları (64 ve 60) 65'ten küçük olduğundan budanır.

- **P ve NP.** Polinom zaman, $n$'nin sabit üslü kuvvetleriyle sınırlı karmaşıklıktır ($O(n^k)$). Üstel karmaşıklıklarda ($2^n$, $n!$) $n$ büyüdükçe en hızlı işlemcilerle bile çözüm yıllar sürebilir. Belirlenimsiz bir algoritma önce bir çözüm adayı "tahmin eder", sonra bu adayı polinom zamanda doğrular. Graf boyamada "bu graf en az kaç renkle boyanır?" sorusunun kesin cevabını vermek zordur; ama verilen bir boyamanın komşu düğümlere farklı renk verip vermediği polinom zamanda kontrol edilir.

- **NP-tamlık ve indirgeme.** Bir $L_1$ problemi, NP-tam olduğu bilinen bir $L_2$ problemiyle polinom zamanlı dönüşümlerle ilişkilendirilerek NP-tamlığı gösterilir. Tanım 6'ya göre bir problem hem NP'de olmalı hem de NP'deki her problem ona polinom zamanda indirgenebilmelidir. Ekrandaki çizimde ortadaki NP-tam problem, NP'deki diğer problemlerden oklarla gösterilen indirgemelerin hedefidir.
  <!-- BELİRSİZ: Hoca 01:09:33 civarında indirgemenin yönünü "etrafındaki diğer problemlerin hepsine dönüştürebilir" diye anlattı; ekrandaki çizimde oklar diğer problemlerden NP-tam probleme doğrudur. Tanım 6 ile tutarlı olan ekrandaki yöndür. -->

- **Ders sonrası düzeltmeler.**
  - Hoca NP'yi "polinom zamanda çözülemeyen problemler" diye tanıttı; doğrusu, NP çözüm adayı polinom zamanda doğrulanabilen karar problemleridir ve P, NP'nin alt kümesidir. Bir problemin polinom zamanda çözülemeyeceği (P ≠ NP olmadıkça) yalnız NP-tam/NP-zor problemler için beklenir.
  - Hoca graf boyamada "3 renkle boyanabilir mi?" sorusunun cevabının polinom zamanda alınabileceğini söyledi; doğrusu, 2 renkle boyanabilirlik polinom zamanda karar verilebilir, 3 renkle boyanabilirlik ise NP-tamdır. Polinom zamanda yapılabilen, verilen bir 3-boyamanın doğrulanmasıdır.
  - Hoca 01:10:00 civarında bir NP-zor problemin NP-tam olamayacağını söyler gibi oldu; doğrusu, NP-tam problemler NP-zor problemlerin NP içinde kalan kısmıdır (ekrandaki çizimdeki kesişim). Durma problemi gibi NP dışında kalan NP-zor problemler NP-tam değildir.
  - Hoca NP-zoru "karşılığı henüz bulunamamış problemler" diye anlattı; doğrusu, NP-zor problemler NP'deki her problemin polinom zamanda indirgenebildiği problemlerdir; NP'de olmaları gerekmez.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
