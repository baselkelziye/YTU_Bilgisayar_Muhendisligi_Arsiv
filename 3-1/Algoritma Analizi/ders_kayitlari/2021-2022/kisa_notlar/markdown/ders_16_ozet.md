# Ders 16 Çalışma Özeti

## Genel Konular

- Topolojik sıralama (topological sort)
  - Birbirine ön koşulla bağlı işlerin hangi sırayla yapılacağını bulma problemidir. Örnekler: ders seçiminde ön koşullu dersler, bir yazılımı kurmadan önce bağımlılıklarının (dependency) kurulması.
  - Derste kullanılan örnek (ekrandan, 00:15:00): C1 ve C2'nin ön koşulu yok; C3'ün ön koşulları C1 ve C2; C4'ün ön koşulu C3; C5'in ön koşulları C4 ve C3.
  - İlişkiler yönlü graf (directed graph) ile gösterilir: her ders bir düğüm, ön koşuldan derse doğru bir ok. Kenarlar: C1→C3, C2→C3, C3→C4, C3→C5, C4→C5.
  - Birden fazla geçerli sıralama olabilir: başlangıçta hem C1 hem C2 seçilebilir.
  - Problemin çözümü için graf döngüsüz (acyclic) olmalıdır. Örneğin C3→C4→C5→C3 gibi bir döngü (cycle) varsa ön koşullar birbirini kilitler ve çözüm yoktur (ekrandan, 00:20:00).
  - İki temel yaklaşım: DFS (derinlik öncelikli arama) ve azalt ve yönet (decrease-and-conquer).
- DFS ile topolojik sıralama (ekrandan, 00:20:00)
  - Ön koşulu olmayan bir düğümden başlanır, bağlantılar izlenerek yığına (stack) push yapılır: C1, C3, C4, C5.
  - Gidilecek ziyaret edilmemiş komşu kalmayınca pop yapılır: C5, C4, C3, C1. Yığın boşalınca ziyaret edilmemiş C2 push ve pop edilir.
  - Pop sırası (popping-off order): C5, C4, C3, C1, C2. Bu sıranın tersi topolojik sıradır: C2, C1, C3, C4, C5.
  - Karmaşıklık: komşuluk matrisiyle $\Theta(|V|^2)$, komşuluk listesiyle $\Theta(|V|+|E|)$.
- Azalt ve yönet ile topolojik sıralama (ekrandan, 00:25:00)
  - Her adımda girişi belli bir miktar azaltarak çözüme gitme yaklaşımıdır (ikili aramadaki gibi). Böl ve yönetten farkı, elenen kısımla bir daha uğraşılmamasıdır.
  - Graf için: içine ok girmeyen (ön koşulu olmayan) bir düğüm seçilir, sıraya yazılır, kenarlarıyla birlikte graftan silinir; işlem graf bitene kadar tekrarlanır.
  - Örnekte iki sıra elde edildi: C1, C2, C3, C4, C5 ve C2, C1, C3, C4, C5.
  - Komşuluk matrisiyle çalışırken silinen düğümün bağlantıları bir işaretle (ör. 0 ya da -1) koparılır; böylece bir sonraki adımda aday düğümler ortaya çıkar.
- Geri izleme (backtracking)
  - Budamalı derinlik öncelikli arama (DFS with pruning). Labirent örneği: fare duvara çarpınca son seçim noktasına geri döner ve başka yolu dener (ekrandan, 00:30:00).
  - Kaba kuvvet (exhaustive search) tüm olasılıkları dener; geri izleme ise durum uzayı ağacında (state-space tree) umut vaat etmeyen (non-promising) düğümlerin altını budar, yalnız umut vaat eden (promising) düğümlerden devam eder.
  - Duvar, problemlerde kısıtın (constraint) sağlanmadığı noktadır.
- Alt küme toplamı problemi (subset sum) (ekrandan, 00:35:00)
  - $n$ pozitif tamsayıdan oluşan $A$ kümesinden toplamı $d$ olan alt kümeler aranır. Örnek: $A=\{1,2,5,6,8\}$, $d=9$ için $\{1,2,6\}$ ve $\{1,8\}$.
  - Kaba kuvvetle $2^n-1$ alt küme denenir ($n=5$ için 31).
  - Sayılar önce küçükten büyüğe sıralanır: $s_1 \le s_2 \le \dots \le s_n$.
  - Ağaçta sol dal "bu elemanı al", sağ dal "alma" anlamındadır; düğümde o ana kadarki toplam tutulur.
  - Budama koşulu (ekrandan): $s \ne d$ ise düğüm, $s + a_{i+1} > d$ (toplam çok büyük) ya da $s + \sum_{j=i+1}^{n} a_j < d$ (toplam çok küçük) ise umut vaat etmez.
  - Örnek: $S=\{3,5,6,7\}$, $d=15$ için çözüm $\{3,5,7\}$.
- $n$-vezir problemi ($n$-Queens) (ekrandan, 00:40:00)
  - $n$ veziri $n \times n$ tahtaya birbirini almayacak biçimde yerleştirme. $n=2$ ve $n=3$ için çözüm yoktur; $n \ge 4$ için çözüm vardır.
  - 8×8 için arama sayıları: kaba kuvvet $\binom{64}{8} \approx 4{,}4$ milyar; her satıra bir vezir $8^8 \approx 16{,}7$ milyon; her satır ve sütuna bir vezir $8! = 40320$; geri izleme ile 2057 düğüm.
  - 4×4 örneğinde ilk vezir (0,0)'a konunca ikinci satırda yalnız (1,2) ve (1,3) denenir; (1,2)'den sonra üçüncü satıra yer kalmaz, budanır. İlk vezir (0,1)'e konunca çözüm bulunur: satır 0→sütun 1, satır 1→sütun 3, satır 2→sütun 0, satır 3→sütun 2.
  - Çapraz çakışma testi (ekrandan, 00:50:00): $|col_i - col_j| = |row_i - row_j|$ ise iki vezir birbirini alır.
  - Bellek: tüm tahta matrisini tutmak gereksizdir; dizinin indisi satırı, değeri o satırdaki vezirin sütununu gösteren tek boyutlu bir dizi yeterlidir.
- Dal ve sınır (branch and bound) yöntemine giriş: atama problemi (ekrandan, 00:55:00)
  - Amaç olası bir çözüm bulmak değil, optimizasyondur (en küçük ya da en büyük değer).
  - Dört kişi (a, b, c, d) dört işe atanacak, her kişiye bir iş; toplam maliyet en aza indirilecek. Maliyet matrisi (satır kişi, sütun iş): a: 9 2 7 8; b: 6 4 3 7; c: 5 8 1 8; d: 7 6 9 4.
  - Alt sınır (lower bound): her satırın en küçük değeri toplanır: $2+3+1+4 = 10$. Hiçbir atama bundan ucuz olamaz.
  - a'nın her işe atandığı dallar: a→1: $9+3+1+4=17$; a→2: $2+3+1+4=10$; a→3: $7+4+5+4=20$; a→4: $8+3+1+6=18$. En küçük alt sınır a→2 dalındadır, oradan devam edilir.
  - Ağacın devamı sonraki derse bırakıldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Döngülü grafta topolojik sıralama yoktur
  - Hocanın sorusu "bu problemin çözümsüz olduğu durum var mı?" idi. Cevap: ön koşul grafında döngü varsa bir kilitlenme (deadlock) oluşur; graf mutlaka döngüsüz olmalıdır.
- DFS'de sonuç pop sırasının tersidir
  - Elemanların yığından çıkış sırası tersten yazılınca topolojik sıra elde edilir.
- Birden fazla ön koşulun hepsi tamamlanmalı
  - Bir düğüme iki ok giriyorsa (C3 ve C5 gibi) iki ön koşulun da tamamlanmış olması gerekir, birinin tamamlanması yetmez.
- Geri izlemenin özü budamadır
  - Bir noktadan sonra çözüm olasılığı kalmıyorsa ağacın o dalında ileri gidilmez; bu, karşılaştırma sayısında büyük kazanç sağlar.
- Alt küme toplamında sıralama gereklidir
  - Sayılar sıralı olmazsa "bu toplam artık $d$'yi geçti, devamına bakmaya gerek yok" kararı kolay verilemez.
- Geri izleme genel bir yaklaşımdır
  - Durum uzayı ağacı ve budamalı DFS, alt kümelerin değerlendirildiği ve bir kısıtın bulunduğu birçok probleme uygulanabilir; $n$-vezir yalnız tanıtıcı bir örnektir.

## Kısa Tekrar Notları

- Topolojik sıralama yalnız yönlü döngüsüz graflarda (DAG) vardır; birden fazla çözüm olabilir.
- DFS yöntemi: pop sırasının tersi topolojik sıradır. Matris: $\Theta(|V|^2)$, liste: $\Theta(|V|+|E|)$.
- Azalt ve yönet yöntemi: içine ok girmeyen düğümü sil, sıraya yaz, tekrarla.
- Geri izleme = durum uzayı ağacı + budamalı DFS; umut vaat etmeyen düğümün altı gezilmez.
- Alt küme toplamı: sırala, "al/alma" ikili ağacı kur, toplam $d$'yi aşınca ya da kalanlarla $d$'ye yetişemeyince buda.
- $n$-vezir: $|col_i-col_j| = |row_i-row_j|$ çapraz çakışmadır; tahta yerine satır başına sütun tutan bir dizi yeterlidir. 8×8 için geri izleme 2057 düğüm gezer.
- Dal ve sınır: optimizasyon için alt sınır hesaplanır, en umutlu (en küçük alt sınırlı) dal genişletilir. Atama örneğinde başlangıç alt sınırı 10.

## Detaylı Açıklamalar

- Topolojik sıralamanın iki yolu da aynı grafı kullanır ama sırayı farklı uçtan üretir. DFS yönteminde en derindeki, kendisinden sonra gelecek bir şey kalmayan düğüm (C5) ilk olarak yığından çıkar; bu yüzden pop sırası "en son alınacak ders"ten başlar ve tersine çevrilmesi gerekir. Azalt ve yönet yönteminde ise doğrudan "şimdi alınabilecek" ders, yani girdi derecesi sıfır olan düğüm seçilir; sıra baştan sona doğru kurulur. İki yöntemde de başlangıçta C1 ile C2 arasında bir seçim vardır ve iki seçim de geçerli bir ders programı verir. Bazı problemlerde bütün sıralamalar, bazılarında tek bir sıralama istenir.
- Azalt ve yönetin komşuluk matrisiyle uygulanmasında, bir düğüm silindiğinde onun satırındaki bağlantılar bir işaretle (0 ya da -1) koparılır. Böylece bir sonraki turda hangi düğümün içine ok kalmadığı matristen okunabilir. Hoca, bu yöntemin matris ve liste için karmaşıklığını hesaplamayı ve aradaki farkı değerlendirmeyi öğrencilere bıraktı. Komşuluk listesinden her dersin kaç ön koşulu olduğu ya da en çok ön koşulu olan ders kolayca hesaplanabilir.
- Geri izlemede labirent benzetmesi önemlidir: fare her kavşakta bir yol seçer, duvara çarpınca son kavşağa döner ve diğer yolu dener. Gerçek problemlerde "duvar" verilmez; kısıtın bozulduğu nokta sanal bir duvar gibi davranır. Alt küme toplamında bu kısıt hedef toplam $d$'dir: sıralı $\{3,5,6,7\}$ ve $d=15$ için 3, 5, 6 alınınca toplam 14 olur ve 7 eklenince 21 > 15 olacağından bu dal budanır. 6 alınmayıp 7 alınınca $3+5+7=15$ elde edilir ve bu bir çözümdür. Sıralı olduğu için 7'den sonra gelecek daha büyük sayılara da bakılmaz.
- $n$-vezir probleminde ağaç ikili olmak zorunda değildir; her satırda $n$ farklı sütun denenebilir. 4×4 tahtada sol taraftaki ((0,0) ile başlayan) dallar budanarak tükenir, kökten (0,1) dalına geçilir ve (1,3), (2,0), (3,2) ile çözüm bulunur. Tek çözüm yetiyorsa arama burada durur; tüm çözümler isteniyorsa ağacın kalanı da budanarak taranır. Vezirlerin çakışması analitik olarak şöyle sınanır: aynı satır ya da sütun doğrudan karşılaştırılır; çaprazda ise satır farkının mutlak değeri sütun farkının mutlak değerine eşittir. Hoca önce koordinat çiftlerini tutmayı, sonra satırı indis olarak kullanıp yalnız sütunları tutmayı gösterdi: örneğin vezirler (0,0), (1,3), (2,1) konumundayken üçüncü vezir (2,2)'ye konursa (0,0) ile $|2-0| = |2-0|$ olduğundan çakışır.
- Dal ve sınır, geri izlemeden farklı olarak bir optimizasyon problemi çözer. Atama probleminde kısıt olmasaydı her satırın en küçüğü (2, 3, 1, 4) seçilip 10 elde edilirdi; bu bir alt sınırdır, gerçek çözüm 10'dan küçük olamaz. Bir kişiye bir iş verildiğinde o satır ve sütun elenir, kalan satırların (verilen sütun hariç) en küçükleri toplanarak dalın alt sınırı bulunur. a için dört dal arasında en küçük alt sınır a→2 (10) olduğundan arama oradan sürdürülür. Hoca devamını ve ardından P, NP, NP-tam (NP-complete) ve NP-zor (NP-hard) kavramlarını sonraki derse bıraktı; ek çalışma olarak Hamilton (Hamiltonian) devresi probleminin geri izleme ile incelenmesini önerdi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
