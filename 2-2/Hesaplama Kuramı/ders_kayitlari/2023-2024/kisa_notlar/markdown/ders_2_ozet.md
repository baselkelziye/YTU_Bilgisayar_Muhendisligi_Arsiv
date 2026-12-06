# Ders 2 Çalışma Özeti

## Genel Konular

- Bağlamdan bağımsız gramerlerde yerine koyma (substitution)
  - Gramerden bir $B \to y$ kuralı atılmak istendiğinde sağ taraflarda $B$ aranır; $A \to xBz$ kuralı silinmez, yanına $A \to xyz$ seçeneği eklenir. Böylece $B \to y$ kuralı atılabilir ve elde edilen gramer denktir.
  - Örnek (ekrandan, 00:20:00): $S \to aB$, $A \to aaA$, $A \to abBc$, $B \to aA$, $B \to b$ gramerinde önce $B \to b$, sonra $B \to aA$ yerine konur. Sonuç: $S \to aB \mid ab \mid aaA$, $A \to aaA$, $A \to abBc \mid abbc \mid abaAc$.
- Boş üretimlerin (null / $\varepsilon$-productions) kaldırılması
  - $X \to \varepsilon$ biçimindeki kural boş üretimdir; $X$ ise boşa gidebilen (nullable) değişkendir. $\varepsilon$ "null" diye de okunur.
  - Kaldırma yine yerine koymayla yapılır: $M \to \varepsilon$ için $M$ geçen her sağ tarafa $M$'siz hali eklenir. Örnekte $S \to aMb$ kuralına $S \to ab$, $M \to aMb$ kuralına $M \to ab$ eklenir. <!-- BELİRSİZ: bu slaydın karesi yok; gramer altyazıdan kuruldu. -->
  - Başlangıç değişkeni dışındaki bütün boşa gidebilen değişkenler kaldırılabilir.
- Birim üretimlerin (unit productions) kaldırılması
  - $X \to Y$ (sağ tarafta tek bir değişken) birim üretimdir. Örnek (ekrandan, 00:25:00): $S \to aA$, $A \to a$, $A \to B$, $B \to A$, $B \to bb$.
  - $A \to B$ yerine konunca $S \to aA \mid aB$, $B \to A \mid B$ olur. $B \to B$ gibi $X \to X$ kuralları hiçbir bilgi taşımaz, doğrudan atılır. Sonra $B \to A$ yerine konur, tekrar eden $S \to aA$ seçeneği atılır.
  - Son gramer: $S \to aA \mid aB$, $A \to a$, $B \to bb$.
- Gereksiz (useless) değişken ve üretimler
  - Başlangıç değişkeninden başlayıp yalnız uç sembollerden oluşan bir dizgi türetilirken kullanılabilen değişken yararlıdır (useful); öyle değilse gereksizdir. Bir üretimde gereksiz bir değişken varsa üretim de gereksizdir.
  - İki tür gereksizlik vardır: hiç sonlanmayan değişken (örn. $A \to aA$ tek kuralsa hep bir değişken kalır) ve başlangıçtan erişilemeyen değişken (örn. ekrandaki $S \to A$, $A \to aA \mid \varepsilon$, $B \to bA$ gramerinde $B$; ekrandan, 00:30:00).
- Gereksiz değişkenleri bulma algoritması
  - Birinci adım: yalnız uç sembollerden ya da $\varepsilon$'dan oluşan dizgi üretebilen değişkenler bulunur. Örnek (ekrandan, 00:35:00) $S \to aS \mid A \mid C$, $A \to a$, $B \to aa$, $C \to aCb$: ilk turda $\{A, B\}$ bulunur; $S$ başlangıç değişkenidir, tutulur. $C$ kullanan üretimler ($S \to C$, $C \to aCb$) atılır.
  - İkinci adım: başlangıçtan erişilebilen değişkenler bağımlılık çizgesiyle (dependency graph) bulunur; düğümler değişkenlerdir, $S \to aS$ için $S$'den $S$'e, $S \to A$ için $S$'den $A$'ya ok çizilir (ekrandan, 00:40:00). $B$'ye ok yoktur, erişilemez.
  - Sonuç gramer: $S \to aS \mid A$, $A \to a$.
  - Genel sıra: önce boş üretimler, sonra birim üretimler, sonra gereksiz değişkenler kaldırılır.
- Chomsky normal biçimi (Chomsky Normal Form, CNF)
  - Her kural ya $A \to BC$ (tam iki değişken) ya da $A \to a$ (tek uç sembol) biçimindedir.
  - Dönüşüm: her uç sembol $a$ için yeni değişken $T_a$ ve $T_a \to a$ kuralı eklenir; uzun sağ taraflardaki uç semboller $T_a$ ile değiştirilir (tek uç sembollü kurallar zaten uygundur). Sonra ikiden uzun sağ taraflar ara değişkenlerle ($V_1, V_2, \dots$) ikişerli parçalara bölünür.
  - Örnek (ekrandan, 00:45:00): $S \to ABa$, $A \to aab$, $B \to Ac$ gramerinden $S \to AV_1$, $V_1 \to BT_a$, $A \to T_aV_2$, $V_2 \to T_aT_b$, $B \to AT_c$, $T_a \to a$, $T_b \to b$, $T_c \to c$ elde edilir.
  - $\varepsilon$ üretmeyen her bağlamdan bağımsız gramer CNF'ye çevrilebilir. Kural sayısı artar ama kurallar çok basitleşir.
  - CNF ayrıştırma (parsing) ve teorem ispatı için uygundur (ekrandan, 00:50:00).
- Greibach normal biçimi (Greibach Normal Form, GNF)
  - Her kural $A \to a V_1 V_2 \cdots V_k$ ($k \ge 0$) biçimindedir: tek bir uç sembol ve ardından sıfır ya da daha fazla değişken.
  - Dönüşüm örneği (ekrandan, 00:55:00): $S \to abSb$, $S \to aa$ gramerinde ilk sembol dışındaki uç semboller yeni değişkenlerle değiştirilir: $S \to aT_bST_b$, $S \to aT_a$, $T_a \to a$, $T_b \to b$.
  - Sağ taraf bir değişkenle başlıyorsa önce o değişkenin kuralları yerine konur, sonra aynı yöntem uygulanır. <!-- BELİRSİZ: hocanın bu durum için tahtaya yazdığı küçük gramer (yaklaşık 00:53:00) altyazıdan ve karelerden kesin okunamadı. -->
  - GNF ayrıştırma için CNF'den de iyidir; slaytta GNF'yi bulmanın zor olduğu yazar.
- Yığıtlı otomatlar (pushdown automata, PDA)
  - Girdi dizgisi ve durumlara ek olarak bir yığın (stack) vardır. Yığın başı (stack head) en üstteki sembolü gösterir. Yığının dibinde başlangıçta (zaman 0'da) özel bir sembol bulunur ($\$$ ya da $z$); bu sembol yığın alfabesinin geri kalanında yer almaz (ekrandan, 01:05:00).
  - Geçiş etiketi $a, b \to c$: girdiden $a$ okunur, yığından $b$ çıkarılır (pop), yığına $c$ konur (push); durum $q_1$'den $q_2$'ye geçer. Tepe sembol $b$ değilse geçiş olmaz.
  - $a, \varepsilon \to c$: bir şey çıkarılmadan $c$ eklenir. $a, b \to \varepsilon$: $b$ çıkarılır, bir şey eklenmez. $a, \varepsilon \to \varepsilon$: yığın değişmez.
  - PDA'lar belirlenimci değildir (non-deterministic): aynı imzaya ($a$ oku, $b$ çıkar) sahip birden çok geçiş olabilir ve girdi okumadan yapılan $\varepsilon$ geçişleri vardır.
- Kabul ve ret
  - Dizgi kabul edilir: bütün girdi tüketilmiş olmalı ve otomat bir kabul durumunda bulunmalıdır. Yığının içeriği önemli değildir.
  - Belirlenimci olmayan makinede en az bir hesaplama kabul ediyorsa dizgi dildedir; hiçbir hesaplama kabul etmiyorsa dilde değildir.
- Örnek PDA'lar
  - $L(M) = \{a^n b^n : n \ge 0\}$ (ekrandan, 01:10:00): $q_0$ (başlangıç ve kabul) $\xrightarrow{\varepsilon,\varepsilon\to\varepsilon}$ $q_1$; $q_1$'de $a,\varepsilon\to a$ döngüsü; $q_1 \xrightarrow{b,a\to\varepsilon} q_2$; $q_2$'de $b,a\to\varepsilon$ döngüsü; $q_2 \xrightarrow{\varepsilon,\$\to\$} q_3$ (kabul). Her $a$ için yığına $a$ konur, her $b$ için bir $a$ çıkarılır. $aaabbb$ kabul, $aab$ ret edilir. DFA/NFA bu dili tanıyamazdı.
  - $L(M) = \{ww^R : w \in \{a,b\}^*\}$ (ekrandan, 01:20:00): $q_0$'da okunan her sembol yığına konur, $\varepsilon,\varepsilon\to\varepsilon$ geçişi girdinin ortasını "tahmin eder", $q_1$'de okunan sembol tepedekiyle eşleşirse çıkarılır, sonunda $\varepsilon,\$\to\$$ ile $q_2$'ye geçilir. $abba$ kabul, $abbb$ ret edilir.
  - $L(M) = \{w \in \{a,b\}^* : n_a(w) = n_b(w)\}$: yığın sembolleri girdi sembolleriyle aynı olmak zorunda değildir; burada $0$ ve $1$ kullanılır. $a$ okununca yığın boşsa ya da tepede $0$ varsa $0$ eklenir, tepede $1$ varsa $1$ çıkarılır; $b$ için tersi yapılır.
- Hesaplama ağacı (computation tree)
  - $abbb$ girdisi için bütün hesaplama dalları ağaç olarak çizilir (ekrandan, 01:30:00 ve 01:35:00). $\varepsilon$ geçişi yüzünden makine her adımda kendini (yığınıyla birlikte) kopyalar; uygun geçişi olmayan kopya "ölür". Girdi bitince üç etkin hesaplama kalır ($q_1$, $ba\$$; $q_0$, $bbba\$$; $q_1$, $bbba\$$), hiçbiri kabul durumunda değildir, dizgi reddedilir.
- Kısa gösterim, biçimsel tanım ve anlık betimleme
  - Geçişlerde dizgi çıkarıp dizgi eklenebilir: $a, eb \to cdf$ ile tepedeki $e, b$ çıkarılır, yerine $c, d, f$ konur ($c$ en üstte; ekrandan, 01:40:00). Bu, art arda tek sembollük çıkarma ve ekleme adımlarının kısaltmasıdır.
  - Geçiş fonksiyonu bir küme döndürür: $\delta(q_1, a, w_1) = \{(q_2, w_2), (q_3, w_3)\}$ (ekrandan, 01:45:00).
  - PDA: $M = (Q, \Sigma, \Gamma, \delta, q_0, z, F)$; durumlar, girdi alfabesi, yığın alfabesi, geçiş fonksiyonu, başlangıç durumu, yığın başlangıç sembolü, kabul durumları kümesi.
  - Anlık betimleme (instantaneous description) $(q, u, s)$: o andaki durum, okunmamış girdi ve yığın içeriği. Örnek (ekrandan, 01:50:00): $(q_1, bbb, aaa\$) \succ (q_2, bb, aa\$)$. $\succ^*$ birden çok adımlık hesaplamayı gösterir.
  - $L(M) = \{w : (q_0, w, z) \succ^* (q_f, \varepsilon, s),\ q_f \in F\}$; $s$ herhangi bir yığın içeriğidir.
- Bağlamdan bağımsız gramerler ile PDA'ların denkliği
  - Bağlamdan bağımsız diller kümesi PDA'ların kabul ettiği diller kümesine eşittir. İspat iki yönlüdür: her gramer bir PDA'ya, her PDA bir gramere çevrilir; her iki dönüşümde de dil korunur.
  - Gramerden PDA'ya (ekrandan, 02:00:00): üç durum. $q_0 \xrightarrow{\varepsilon,\varepsilon\to S} q_1$; $q_1$ döngüsünde her $A \to w$ üretimi için $\varepsilon, A \to w$, her uç sembol $a$ için $a, a \to \varepsilon$; $q_1 \xrightarrow{\varepsilon,\$\to\$} q_2$ (kabul).
  - Örnek (ekrandan, 02:10:00): $S \to aSTb \mid b$, $T \to Ta \mid \varepsilon$ ve $abab$ girdisi; türetme $S \Rightarrow aSTb \Rightarrow abTb \Rightarrow abTab \Rightarrow abab$.
  - PDA, en soldan türetmeyi (leftmost derivation) taklit eder; her uygulanan üretim bir geçişe karşılık gelir. $G$, $w$'yi üretir ancak ve ancak $M$, $w$'yi kabul eder.

## Hocanın Özellikle Vurguladığı Kısımlar

- Yerine koymada kural silinmez, yeni seçenek eklenir
  - Aynı değişkenin başka kuralları da olabileceği için (örn. $B \to b$ ve $B \to aA$) değişken doğrudan değiştirilmez; seçenek "veya" ile eklenir.
- Sadeleştirme sırası
  - Önce boş üretimler, sonra birim üretimler, sonra gereksiz değişkenler kaldırılır; amaç dönüşümler için temiz bir gramerdir.
- Büyük gramerlerde algoritma gerekir
  - Küçük gramerde gereksiz değişkenler gözle görülür; büyük gramerde iki adımlı yöntem (uç sembol üretebilenler, erişilebilenler) kullanılır.
- CNF'nin koşulu
  - CNF'de yalnız iki kural türü vardır: tam iki değişken ya da tek uç sembol. Başlangıç değişkeni $\varepsilon$ üretiyorsa gramer CNF'ye çevrilemez.
- PDA'nın kabul koşulu
  - Bütün girdi okunmalı ve kabul durumunda bitilmeli; yığının boş olması gerekmez.
- Belirlenimci olmama
  - Tek bir kabul eden hesaplama yeter; hiçbir dal kabul etmezse dizgi reddedilir. $\varepsilon$ geçişleri makineyi yığınıyla birlikte kopyalar.
- Gramer-PDA denkliği iki yönlü ispat ister
  - Her iki dönüşümde ortak şart, gramerin ürettiği dil ile makinenin kabul ettiği dilin aynı olmasıdır.

## Kısa Tekrar Notları

- Yerine koyma: $A \to xBz$, $B \to y$ ise $A \to xBz \mid xyz$ eklenip $B \to y$ atılabilir.
- Boşa giden değişken: $X \to \varepsilon$; başlangıç dışındakiler kaldırılabilir.
- Birim üretim: $X \to Y$; $X \to X$ doğrudan atılır.
- Gereksiz değişken: sonlanmayan ya da başlangıçtan erişilemeyen değişken.
- Algoritma: (1) uç sembol/$\varepsilon$ üretebilenleri bul, ötekileri kullanan üretimleri at; (2) bağımlılık çizgesiyle erişilemeyenleri at.
- CNF: $A \to BC$ ya da $A \to a$; $T_a$ değişkenleri ve $V_i$ ara değişkenleriyle elde edilir.
- GNF: $A \to a V_1 \cdots V_k$; ilk sembol dışındaki uç semboller $T_a$ ile değiştirilir.
- PDA geçişi: $a, b \to c$ = $a$ oku, $b$ çıkar, $c$ ekle; $\varepsilon$ okumamak, çıkarmamak ya da eklememek demektir.
- PDA $= (Q, \Sigma, \Gamma, \delta, q_0, z, F)$; $\delta$ küme döndürür.
- Anlık betimleme $(q, \text{okunmamış girdi}, \text{yığın})$; $\succ$ bir adım, $\succ^*$ çok adım.
- Gramerden PDA: üç durum, $\varepsilon, A \to w$ ve $a, a \to \varepsilon$ döngüleri, başta $S$ eklenir, sonda $\$$ görülünce kabul.

## Detaylı Açıklamalar

- Gramer sadeleştirmenin temel aracı yerine koymadır. $A \to xBz$ ve $B \to y_1$ kuralları varken $A \to xy_1z$ seçeneği eklenirse $B \to y_1$ kuralının yaptığı iş $A$'nın kuralına taşınmış olur; böylece $B \to y_1$ silinebilir. Boş üretim kaldırmada $y_1 = \varepsilon$, birim üretim kaldırmada $y_1$ tek bir değişkendir; ikisi de aynı fikrin özel halidir. Derste ilk örnekte $B$'nin iki kuralı ($B \to b$ ve $B \to aA$) sırayla yerine kondu; elde edilen gramer denktir (ekrandan, 00:20:00).

- Gereksizliğin iki kaynağı vardır. Birincisi sonlanmama: $S \to A$, $A \to aA$ gramerinde $A$'dan hangi yoldan gidilirse gidilsin sonda hep bir $A$ kalır, uç sembollerden oluşan dizgiye ulaşılamaz; bu yüzden $S \to A$ ve $A \to aA$ gereksizdir. İkincisi erişilememe: $S \to A$, $A \to aA \mid \varepsilon$, $B \to bA$ gramerinde $A$ sonlanır, ama $S$'den başlayan hiçbir türetmede $B$ görülmez; $B$ gereksizdir (ekrandan, 00:30:00). Derste ayrıca $S \to aSb \mid \varepsilon \mid A$, $A \to aA$, $B \to C$, $C \to D$ gramerinde $S \to A$ ve $A \to aA$ sonlanmadığı, $B \to C$ ve $C \to D$ erişilemediği için dört üretimin gereksiz olduğu gösterildi. <!-- BELİRSİZ: bu örneğin karesi yok; gramer altyazıdan kuruldu. -->

- Algoritmanın birinci adımında sağ tarafı yalnız uç sembol olan kurallardan başlanır ($A \to a$, $B \to aa$ ile $\{A, B\}$). Slaytta bu sürecin genelleştirilebileceği, yani yeni turlarda bu değişkenlerle yazılmış sağ tarafların da ekleneceği belirtilir (ekrandan, 00:35:00). Ardından bu kümede olmayan değişkenleri kullanan üretimler atılır. İkinci adımda bağımlılık çizgesi çizilir; $S$'den ok yoluyla ulaşılamayan değişkenler ve kuralları atılır. Örnekte sonuç $S \to aS \mid A$, $A \to a$ olur.

- CNF dönüşümü iki aşamalıdır. Önce uç semboller $T_a, T_b, T_c$ değişkenlerine taşınır: $S \to ABT_a$, $A \to T_aT_aT_b$, $B \to AT_c$. Sonra uzun sağ taraflar bölünür: $ABT_a$ için $V_1 \to BT_a$ ve $S \to AV_1$; $T_aT_aT_b$ için $V_2 \to T_aT_b$ ve $A \to T_aV_2$ (ekrandan, 00:45:00). Derste hoca CNF'ye çevirmeden önce boş üretimlerin, birim üretimlerin ve gereksiz değişkenlerin kaldırılmasını önerdi; gereksiz değişkenler için "kesinlikle" dedi.

- PDA'da yığın, sonlu otomatın tutamadığı sayma bilgisini tutar. $a^nb^n$ makinesinde $a$'lar yığına yazılır, her $b$ bir $a$ siler; yığında yalnız $\$$ kalınca $\varepsilon, \$ \to \$$ ile kabul durumuna geçilir. $aab$ girdisinde girdi biter ama yığının tepesinde $a$ kaldığı için $q_3$'e geçilemez ve dizgi reddedilir. $ww^R$ makinesinde orta noktayı bilmenin yolu yoktur; $\varepsilon$ geçişi her adımda "burası orta mı?" diye bir kopya başlatır, kopyalardan biri doğru tahmin ederse dizgi kabul edilir.

- Anlık betimleme, her anın resmini çizmek yerine kullanılan kısa gösterimdir. $aaabbb$ için tam hesaplama (ekrandan, 01:50:00): $(q_0, aaabbb, \$) \succ (q_1, aaabbb, \$) \succ (q_1, aabbb, a\$) \succ (q_1, abbb, aa\$) \succ (q_1, bbb, aaa\$) \succ (q_2, bb, aa\$) \succ (q_2, b, a\$) \succ (q_2, \varepsilon, \$) \succ (q_3, \varepsilon, \$)$. Bu yüzden $(q_0, a^nb^n, \$) \succ^* (q_3, \varepsilon, \$)$ yazılır ve $a^nb^n$ dizgileri $L(M)$'dedir.

- Gramerden PDA kurulurken yığın, türetmenin henüz taranmamış kısmını tutar. En soldan türetmede bir cümle biçimi $xAy$ ise ($x$ uç semboller, $A$ en soldaki değişken), $A \to \sigma_i \cdots \sigma_j B z$ uygulanınca $x\sigma_i \cdots \sigma_j Bzy$ elde edilir (ekrandan, 02:05:00). PDA'da bu, yığının tepesindeki $A$'nın yerine sağ tarafın konması ve ardından baştaki uç sembollerin girdiden okunarak yığından atılmasıdır. Örnekte $abab$ için türetme ile PDA hesaplaması adım adım paralel yürütüldü (ekrandan, 02:10:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
