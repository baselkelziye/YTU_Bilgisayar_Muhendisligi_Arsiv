# Ders 3 Çalışma Özeti

## Genel Konular

- Bağlamdan bağımsız dillerin kapalılık özellikleri (properties of context-free languages)
  - Bir dil ailesinin bir işlem altında kapalı olması, aileden alınan dillere işlem uygulanınca sonucun yine aynı ailede kalması demektir.
  - Bağlamdan bağımsız diller birleşim (union), bitiştirme (concatenation) ve yıldız (star) işlemleri altında kapalıdır.
  - Kesişim (intersection) ve tümleme (complement) altında kapalı değildir: sonuç bağlamdan bağımsız olabilir ama olmak zorunda değildir.
- Birleşim
  - $L_1$ ve $L_2$ bağlamdan bağımsızsa $L_1 \cup L_2$ de bağlamdan bağımsızdır.
  - Gramer tarafında yeni bir başlangıç değişkeni $S$ eklenir ve $S \to S_1 \mid S_2$ kuralı yazılır ($S_1$, $S_2$ iki gramerin başlangıç değişkenleri).
  - Derste örnek diller $L_1 = \{a^n b^n\}$ ve $L_2 = \{w w^R\}$ idi. <!-- BELİRSİZ: örnek gramerlerin slayt karesi yok; kurallar ekrandan doğrulanamadı -->
- Bitiştirme (ekrandan, 00:10:00)
  - $L_1$ ve $L_2$ bağlamdan bağımsızsa $L_1 L_2$ de bağlamdan bağımsızdır.
  - Yeni başlangıç değişkeni için $S \to S_1 S_2$ yazılır.
- Yıldız işlemi
  - Yıldız, dilin kendisiyle sınırsız sayıda bitiştirilmesidir; bu yüzden $L^*$ de bağlamdan bağımsızdır.
  - Eski başlangıç değişkeni $S$ ise yeni başlangıç değişkeni $S_1$ için $S_1 \to S S_1 \mid \lambda$ yazılır. $\lambda$ kuralı istenen anda durmayı sağlar.
- Kesişim altında kapalı değil (ekrandan, 00:15:00)
  - $L_1 = \{a^n b^n c^m\}$: $S \to AC$, $A \to aAb \mid \lambda$, $C \to cC \mid \lambda$.
  - $L_2 = \{a^n b^m c^m\}$: $S \to AB$, $A \to aA \mid \lambda$, $B \to bBc \mid \lambda$.
  - $L_1 \cap L_2 = \{a^n b^n c^n\}$ bağlamdan bağımsız değildir.
- Tümleme altında kapalı değil (ekrandan, 00:20:00)
  - De Morgan: $\overline{\overline{L_1} \cup \overline{L_2}} = L_1 \cap L_2 = \{a^n b^n c^n\}$.
  - Sol tarafta yalnız birleşim ve tümleme kullanılır. Birleşim altında kapalılık bilindiğine göre sorunu çıkaran tümlemedir.
- Bağlamdan bağımsız dil ile düzenli dilin kesişimi (regular closure) (ekrandan, 00:25:00)
  - $L_1$ bağlamdan bağımsız, $L_2$ düzenli ise $L_1 \cap L_2$ bağlamdan bağımsızdır.
  - İspat yapıcıdır: $L_1$ için NPDA $M_1$, $L_2$ için DFA $M_2$ alınır; ikisini paralel taklit eden (simulates in parallel) yeni bir NPDA $M$ kurulur.
  - NPDA, belirlenimci olmayan yığıtlı otomattır (nondeterministic pushdown automaton); derste görülen PDA zaten budur. Belirlenimci sürüm (DPDA) derste işlenmedi.
- Çarpım kurgusu (ekrandan, 00:30:00)
  - $M$'nin durumları $(q, p)$ çiftleridir: $q$ $M_1$'den, $p$ $M_2$'den.
  - $M_1$'de $q_1 \xrightarrow{a,\, b \to c} q_2$ ve $M_2$'de $p_1 \xrightarrow{a} p_2$ varsa $M$'de $(q_1,p_1) \xrightarrow{a,\, b \to c} (q_2,p_2)$ olur.
  - $M_1$'deki boş ($\lambda$) geçişler için DFA'nın her durumu $p$ ile $(q_1,p) \to (q_2,p)$ geçişi yazılır; DFA bu sırada yerinde kalır.
  - Başlangıç durumu $(q_0, p_0)$ olur. NPDA tek kabul durumlu hale getirilir ve bu durum DFA'nın her kabul durumuyla eşlenir.
  - Sonuç: $M$, $w$'yi ancak ve ancak $M_1$ ve $M_2$ ikisi de kabul ederse kabul eder; $L(M) = L(M_1) \cap L(M_2)$ (ekrandan, 00:40:00).
- Kapalılık özelliklerinin uygulamaları
  - $\{a^n b^n : n \ne 100\}$ bağlamdan bağımsızdır (ekrandan, 00:45:00).
  - $\{w : n_a = n_b = n_c\}$ bağlamdan bağımsız değildir (ekrandan, 00:50:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- İki ilişkili sayı ile üç ilişkili sayı farkı
  - Bağlamdan bağımsız bir dil iki niceliği birbirine bağlayabilir ($a$ sayısı = $b$ sayısı gibi). Üç nicelik birbirine bağlıysa ($a$, $b$, $c$ sayıları eşit) gramer üretemez, PDA kabul edemez.
  - Bu sezgi $a^n b^n c^n$'nin ve $n_a = n_b = n_c$ dilinin neden bağlamdan bağımsız olmadığını açıklar.
- Kesişim genelde kapalı değil, ama düzenli dille kesişim kapalı
  - İki bağlamdan bağımsız dilin kesişimi bağlamdan bağımsız olmayabilir; biri düzenli olunca kesişim kesin bağlamdan bağımsızdır.
- Taklit (simulation) kavramı
  - Bir makinenin başka makineleri taklit etmesi önemlidir; Turing makineleri başka makineleri kolayca taklit edebilir ve bu ileride görülecek.
- Kapalılık özellikleri ispat aracıdır
  - Bir dilin bağlamdan bağımsız (ya da düzenli) olup olmadığı bu kurallarla, bazen çelişkiyle ispat (proof by contradiction) yoluyla gösterilebilir.

## Kısa Tekrar Notları

- Birleşim: $S \to S_1 \mid S_2$. Bitiştirme: $S \to S_1 S_2$. Yıldız: $S_1 \to S S_1 \mid \lambda$.
- Kesişim ve tümleme altında kapalı değil; karşı örnek $\{a^n b^n c^m\} \cap \{a^n b^m c^m\} = \{a^n b^n c^n\}$.
- Tümlemenin kapalı olmadığı De Morgan ile kesişimden çıkar.
- Bağlamdan bağımsız $\cap$ düzenli = bağlamdan bağımsız (regular closure); kurgu: durum çiftleri $(q,p)$ olan NPDA.
- Sonlu her dil düzenlidir; düzenli dilin tümleyeni düzenlidir.
- $\{a^n b^n\} \cap \overline{\{a^{100} b^{100}\}} = \{a^n b^n : n \ne 100\}$ bağlamdan bağımsızdır.
- $L = \{w : n_a = n_b = n_c\}$ bağlamdan bağımsız olsaydı $L \cap a^* b^* c^* = \{a^n b^n c^n\}$ de olurdu; çelişki.

## Detaylı Açıklamalar

- Birleşim, bitiştirme ve yıldız işlemlerinde ispat gramer düzeyinde yapılır. İki gramerin değişken adları önce birbirinden ayrılır (alt indisle $S_1$, $S_2$). Birleşimde yeni başlangıç değişkeni iki başlangıç değişkeninden birini seçer; bitiştirmede ikisini sırayla yazar. Yıldızda yeni değişken $S_1$, eski $S$'yi istendiği kadar art arda üretir ve $\lambda$ ile durur. Derste yıldız örneği olarak $\{a^n b^n\}$ dili ve onun $\{a^n b^n\}^*$ yıldızı kullanıldı.
- Kesişimin kapalı olmaması için verilen örnekte $L_1$'de $a$ ile $b$ sayısı, $L_2$'de $b$ ile $c$ sayısı eşittir. Kesişimde iki koşul birlikte sağlanmalıdır, bu yüzden üç sayı eşit olur ve $\{a^n b^n c^n\}$ çıkar. Bu dilin bağlamdan bağımsız olmadığı önceki derslerde gösterilmişti.
- Tümleme örneğinde $\overline{L_1} \cup \overline{L_2}$ ifadesinin tümleyeni alınır. Tümleme kapalı olsaydı $\overline{L_1}$ ve $\overline{L_2}$ bağlamdan bağımsız, birleşimleri bağlamdan bağımsız, onun tümleyeni de bağlamdan bağımsız olurdu. Ama bu ifade $\{a^n b^n c^n\}$'ye eşittir. Birleşim güvenli olduğuna göre suçlu tümlemedir.
- Düzenli dille kesişimde $M$, $M_1$'in yığınını kendi yığınında aynen tutar ve $M_2$'nin durumunu durum etiketinin ikinci bileşeninde izler. $M_1$ yığına bir şey koyarsa $M$ de koyar; $M_2$ bir geçiş yaparsa $M$ de aynı geçişi yapar. Girdi bitince iki bileşen de kabul durumundaysa $M$ kabul eder.
- Örnek (ekrandan, 00:35:00): $L_1 = \{w_1 w_2 : |w_1| = |w_2|,\ w_1 \in \{a,b\}^*,\ w_2 \in \{c,d\}^*\}$ dilinin NPDA'sı $M_1$ şöyledir: $q_0 \xrightarrow{\lambda,\lambda \to \lambda} q_1$; $q_1$ üzerinde $a,\lambda \to 1$ ve $b,\lambda \to 1$ döngüsü; $q_1 \xrightarrow{\lambda,\lambda \to \lambda} q_2$; $q_2$ üzerinde $c,1 \to \lambda$ ve $d,1 \to \lambda$ döngüsü; $q_2 \to q_3$. Kabul durumları $q_0$ ve $q_3$'tür. Düzenli dil $L_2$'nin DFA'sı $M_2$, hem başlangıç hem kabul durumu olan tek bir $p_0$ durumu ve üzerindeki $a$, $c$ döngüsüdür. Kesişim $\{a^n c^n\}$ olur. <!-- BELİRSİZ: M2 ve kesişim otomatının slayt karesi yok; L2'nin {a,c}* olduğu tek durumlu DFA tarifinden çıkarıldı -->
- $\{a^n b^n : n \ge 0,\ n \ne 100\}$ için: $\{a^n b^n\}$ bağlamdan bağımsızdır. $\{a^{100} b^{100}\}$ tek kelimelik sonlu bir dil olduğu için düzenlidir; tümleyeni $\{a,b\}^* - \{a^{100} b^{100}\}$ de düzenlidir. Bağlamdan bağımsız dil ile bu düzenli dilin kesişimi istenen dildir, dolayısıyla bağlamdan bağımsızdır.
  - Ders sonrası not: Hoca $a^{100} b^{100}$ için kurulacak sonlu otomatta yaklaşık 199 durum yeteceğini söyledi; kelime 200 sembol olduğundan zincirde 200 geçiş ve 201 durum gerekir (tam DFA için ayrıca bir tuzak durumu). Sonuç (dilin düzenli olması) değişmez.
- $\{w : n_a = n_b = n_c\}$ için çelişkiyle ispat: $a^* b^* c^*$ düzenlidir. $L$ bağlamdan bağımsız olsaydı düzenli kapalılık gereği $L \cap a^* b^* c^* = \{a^n b^n c^n\}$ bağlamdan bağımsız olurdu. Öyle olmadığı bilindiğine göre $L$ bağlamdan bağımsız değildir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
