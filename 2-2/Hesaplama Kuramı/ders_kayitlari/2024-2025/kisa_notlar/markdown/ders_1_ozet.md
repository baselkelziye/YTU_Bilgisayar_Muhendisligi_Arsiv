# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin amacı ve hesaplama modelleri
  - Ders hesaplama modellerini (computation models) tanıtır ve bu modellerin gücünü inceler (ekrandan, 00:10:00).
  - Çözülebilirlik (intractability) sorusu: her model hangi hesaplama problemlerini çözebilir? Zaman karmaşıklığı (time complexity) sorusu: problemleri çözmek ne kadar zaman alır?
  - Ders kitabı: Michael Sipser, *Introduction to the Theory of Computation*, 3. baskı. Ders İngilizce anlatılır.
- Bilgisayarın bileşenleri ve otomat kavramı
  - Bir bilgisayarda merkezi işlem birimi (CPU), program belleği, geçici bellek ve giriş/çıkış birimleri bulunur.
  - Örnek: $f(x) = x^3$ hesaplanırken program belleğinde "önce $x \cdot x$, sonra $x^2 \cdot x$" komutları vardır; $x = 2$ için geçici bellekte önce $4$, sonra $8$ oluşur ve sonuç çıkışa yazılır.
  - CPU ile program belleğinin birlikte oluşturduğu yapıya otomat (automaton) denir. Otomat, durumlar (states) ve geçişler (transitions) ile tanımlanır.
- Otomat türleri geçici belleğe göre ayrılır (ekrandan, 00:15:00)
  - Sonlu otomat (finite automaton): geçici bellek yoktur; yalnız girdiyi okur. Asansör, otomat makinesi (vending machine), sözcüksel çözümleyici (lexical analyzer) gibi basit işlerde kullanılır.
  - Yığıtlı otomat (pushdown automaton): bellek bir yığıttır (stack); yalnız en üstteki elemana yazılıp okunabilir. Programlama dillerinin ayrıştırıcılarında (parser) kullanılır.
  - Turing makinesi: rastgele erişimli bellek (RAM) vardır, kuramsal olarak sonsuzdur. Bilinen en güçlü hesaplama modelidir; modern bilgisayarların modelidir.
  - Belleği daha esnek olan model daha çok problemi çözer.
- Çözülemeyen problemler ve karmaşıklık
  - En güçlü model olan Turing makinesi bile her hesaplama problemini çözemez; çözülemeyen problemler vardır ve bu derste kuramsal olarak ispatlanacaktır.
  - Zaman kalırsa karmaşıklık işlenir: P problemleri polinom zamanda çözülür; NP-tam (NP-complete) problemlerin üstel zaman gerektirdiğine inanılır, ama bu kesin bilinmiyor.
- Matematiksel ön bilgiler: kümeler (ekrandan, 00:30:00, 00:35:00)
  - Küme elemanlar topluluğudur: $A = \{1,2,3\}$, $1 \in A$, $ship \notin B$.
  - Evrensel küme, birleşim, kesişim, fark, tümleyen; $\overline{\overline{A}} = A$; tamsayılarda çift sayıların tümleyeni tek sayılardır.
  - De Morgan kuralları: $\overline{A \cup B} = \overline{A} \cap \overline{B}$, $\overline{A \cap B} = \overline{A} \cup \overline{B}$.
  - Boş küme: $A \cup \emptyset = A$, $A \cap \emptyset = \emptyset$, $A - \emptyset = A$, $\emptyset - A = \emptyset$, $\overline{\emptyset} = U$.
  - Alt küme, öz alt küme, ayrık kümeler ($A \cap B = \emptyset$), kardinalite $|A|$.
  - Kuvvet kümesi: $S = \{a,b,c\}$ için $2^S$ sekiz elemanlıdır; genel olarak $|2^S| = 2^{|S|}$.
  - Kartezyen çarpım: elemanlar sıralı ikililerdir, $|A \times B| = |A| \cdot |B|$; ikiden çok kümeyle üçlüler vb. elde edilir.
- Fonksiyonlar ve bağıntılar (ekrandan, 00:40:00)
  - Fonksiyon tanım kümesinden değer kümesine eşlemedir; $f: A \to B$. Tanım kümesi $A$'nın tamamıysa toplam (total), değilse kısmi (partial) fonksiyon.
  - Bağıntı ikililerden oluşan bir kümedir: $R = \{(x_1,y_1),(x_2,y_2),\dots\}$, $x_i R y_i$; örnek: "$>$" bağıntısında $(2,1)$.
  - Yansımalı, simetrik ve geçişli bağıntı denklik bağıntısıdır; örnek: eşitlik. $x$'in denklik sınıfı $x$ ile bağıntılı bütün $y$'lerin kümesidir.
- Çizgeler ve ağaçlar (ekrandan, 00:45:00, 00:50:00, 01:05:00, 01:10:00)
  - Çizge düğüm kümesi $V$ ve kenar kümesi $E$'den oluşur. Etiketli çizgede kenarların etiketi (uzaklık vb.) vardır.
  - Yürüyüş (walk): ardışık komşu kenarlar dizisi. Yol (path): kenar tekrarı olmayan yürüyüş. Basit yol: düğüm tekrarı da yok.
  - Döngü (cycle): bir düğümden (taban, base) kendisine yürüyüş. Basit döngüde yalnız taban düğüm tekrarlanır.
  - Euler turu: her kenarı bir kez içeren döngü. Hamilton döngüsü: bütün düğümleri içeren basit döngü.
  - Ağaç döngüsüz çizgedir; kök, ebeveyn, çocuk, yaprak, düzey (level) ve yükseklik (height) kavramları. İkili ağaçta her düğümün en çok iki çocuğu vardır.
- İspat teknikleri (ekrandan, 01:15:00, 01:30:00, 01:45:00)
  - Tümevarım: $P_1,\dots,P_b$ doğruysa ve her $k \ge b$ için $P_1,\dots,P_k$, $P_{k+1}$'i gerektiriyorsa her $P_i$ doğrudur. Adımlar: tümevarım tabanı, tümevarım hipotezi, tümevarım adımı.
  - Örnek teorem: $n$ yükseklikli ikili ağacın en çok $2^n$ yaprağı vardır. $L(k+1) \le 2\,L(k) \le 2 \cdot 2^k = 2^{k+1}$.
  - Özyineleme tümevarımla ilişkilidir: $f(n) = f(n-1) + f(n-2)$, başlangıç değerleri $f(0)$ ve $f(1)$.
  - Çelişkiyle ispat: $P$'nin yanlış olduğu varsayılır, yanlış bir sonuca varılır, demek ki $P$ doğrudur. Örnek: $\sqrt{2}$ rasyonel değildir.
- Diller (ekrandan, 02:10:00 – 02:40:00)
  - Bu derste dil, dizgilerden (string) oluşan bir kümedir. Hesaplama problemleri küme üyeliği sorusuna çevrilir: "x asal mı?" yerine "x, PRIMES dilinde mi?".
  - Alfabe sembollerden oluşan kümedir ($\Sigma = \{a,b\}$); dizgi alfabedeki sembollerin dizisidir. Onluk, ikilik ve birli (unary) sayı alfabeleri.
  - Dizgi işlemleri: birleştirme (concatenation), ters çevirme $w^R$, uzunluk $|w|$, boş dizgi $\varepsilon$ ya da $\lambda$, alt dizgi, önek, sonek, kuvvet $w^n$ ($w^0 = \varepsilon$).
  - $\Sigma^*$: alfabedeki sembollerle yazılabilen bütün dizgiler ($\varepsilon$ dahil); $\Sigma^+ = \Sigma^* - \{\varepsilon\}$.
  - $\Sigma$ üzerinde bir dil, $\Sigma^*$'ın herhangi bir alt kümesidir.
  - Dil örnekleri: $\{a^n b^n : n \ge 0\}$, PRIMES, EVEN, ODD, birli sayılarla toplama ve kare alma dilleri.
  - Dil işlemleri: küme işlemleri, ters $L^R$, birleştirme $L_1L_2$, kuvvet $L^n$ ($L^0 = \{\varepsilon\}$), yıldız kapanışı (Kleene yıldızı) $L^*$, artı kapanışı $L^+$.

## Hocanın Özellikle Vurguladığı Kısımlar

- Neden sonlu otomatla ilgileniyoruz?
  - Sonlu otomat ucuzdur. Basit bir asansör için pahalı bir bilgisayar konmaz; asıl soru, geçici bellek olmadan bir sonlu otomatın hangi problemleri çözebileceğidir.
- Turing makinesi de her şeyi çözemez
  - Beklenenin aksine bütün hesaplama problemleri çözülemez; bu ders boyunca kuramsal olarak ispatlanacaktır.
- Çelişkiyle ispat bu derste çok kullanılır
  - Hoca bu ispat tekniğine özellikle dikkat çekti.
- Boş dil ile boş dizgi karıştırılmamalı
  - $\emptyset$ elemanı olmayan bir kümedir, $|\emptyset| = 0$. $\{\varepsilon\}$ bir eleman içerir, $|\{\varepsilon\}| = 1$. Boş dizginin kendi uzunluğu ise $|\varepsilon| = 0$'dır.
- Tanım gereği sıfırıncı kuvvetler
  - $w^0 = \varepsilon$ ve $L^0 = \{\varepsilon\}$; bu yüzden $L^*$ her zaman $\varepsilon$ içerir.
- Hesaplama = küme üyeliği
  - Dersin geri kalanında problemler dil (küme) üyeliği olarak ifade edilecektir.

## Kısa Tekrar Notları

- Otomat = CPU + program belleği; durumlar ve geçişlerle tanımlanır.
- Sonlu otomat: bellek yok. Yığıtlı otomat: yığıt. Turing makinesi: RAM (sonsuz).
- Turing makinesiyle bile çözülemeyen problemler vardır.
- P: polinom zaman. NP-tam: üstel zaman gerektirdiğine inanılır.
- $|2^S| = 2^{|S|}$, $|A \times B| = |A|\cdot|B|$.
- Denklik bağıntısı = yansımalı + simetrik + geçişli.
- Yol: kenar tekrarı yok; basit yol: düğüm tekrarı yok. Euler turu: her kenar bir kez. Hamilton döngüsü: her düğüm bir kez (taban hariç).
- İkili ağaç, yükseklik $n$ ⇒ en çok $2^n$ yaprak.
- $\sqrt{2}$ irrasyoneldir: $n$ ve $m$'nin ikisi de çift çıkar, ortak çarpan yoktur varsayımıyla çelişir.
- Dil $\subseteq \Sigma^*$. $\Sigma^*$ $\varepsilon$ içerir, $\Sigma^+$ içermez.
- $L^* = L^0 \cup L^1 \cup L^2 \cup \dots$, $L^+ = L^1 \cup L^2 \cup \dots$

## Detaylı Açıklamalar

- **Bilgisayar ve otomat.** Hoca hesaplamayı somut bir örnekle anlattı: $x^3$ hesaplanacaksa program belleğinde iki komut bulunur. Girdi $x = 2$ okunur, ilk komut $2 \cdot 2 = 4$ değerini geçici belleğe yazar, ikinci komut $4 \cdot 2 = 8$ sonucunu üretir ve sonuç çıkışa yazılır. CPU ile program belleği birlikte otomattır. Otomat türleri, kullanabildikleri geçici belleğe göre ayrılır: sonlu otomatta bellek yok, yığıtlı otomatta yalnız tepeden erişilen bir yığıt, Turing makinesinde sınırsız rastgele erişimli bellek vardır.
- **Kuvvet kümesi ve Kartezyen çarpım.** $S = \{a,b,c\}$ için $2^S = \{\emptyset, \{a\}, \{b\}, \{c\}, \{a,b\}, \{a,c\}, \{b,c\}, \{a,b,c\}\}$ olur; $|2^S| = 2^3 = 8$ (ekrandan, 00:35:00). Kartezyen çarpımın elemanları sıralı ikililerdir; ilk eleman birinci kümeden, ikinci eleman ikinci kümeden gelir. İki elemanlı ve üç elemanlı iki kümenin çarpımı altı elemanlıdır.
- **Denklik sınıfı.** Hocanın örneğindeki denklik bağıntısında 1, kendisiyle ve 2 ile bağıntılıdır; bu yüzden 1'in denklik sınıfı $\{1,2\}$ olur. Benzer biçimde 3'ün denklik sınıfı $\{3,4\}$'tür. <!-- BELİRSİZ: Bağıntının tam ikili listesi slaytta gösterildi, ilgili kare yok. -->
- **Euler turu örneği.** Slayttaki yönlü çizgenin kenarları $E = \{(a,b),(b,c),(b,e),(c,a),(c,e),(d,c),(e,b),(e,d)\}$'dir (ekrandan, 00:45:00). Taban $e$ olmak üzere kenarlar sırasıyla $e \to d$, $d \to c$, $c \to a$, $a \to b$, $b \to c$, $c \to e$, $e \to b$, $b \to e$ izlenince her kenar bir kez kullanılmış ve $e$'ye dönülmüş olur (ekrandan, 00:50:00).
- **Tümevarımla ispat örneği.** $L(i)$, $i$ yüksekliğindeki herhangi bir alt ağacın en çok yaprak sayısı olsun. Taban: $L(0) = 1$ (yalnız kök). Hipotez: $0 \le i \le k$ için $L(i) \le 2^i$. Adım: $k$ düzeyindeki her yaprağa en çok iki düğüm eklenebildiği için $L(k+1) \le 2\,L(k) \le 2 \cdot 2^k = 2^{k+1}$ (ekrandan, 01:30:00). Slayttaki 3 yükseklikli ikili ağaçta 6 yaprak vardır ve $6 \le 2^3 = 8$.
- **$\sqrt{2}$'nin irrasyonelliği.** Her rasyonel sayı, $a$ ve $b$ aralarında asal ve $b > 0$ olmak üzere tek biçimde indirgenemez bir $a/b$ kesri olarak yazılabilir (kanonik biçim). $\sqrt{2} = n/m$ ve $n$, $m$'nin ortak çarpanı yok varsayılsın. Kare alınınca $2m^2 = n^2$ olur; $n^2$ çifttir, öyleyse $n$ çifttir: $n = 2k$. Yerine konunca $2m^2 = 4k^2$, yani $m^2 = 2k^2$; $m$ de çifttir: $m = 2p$. Böylece $n$ ve $m$'nin ortak çarpanı 2 çıkar; bu varsayımla çelişir (ekrandan, 01:45:00).
- **Diller ve problemler.** "323 asal mı?" sorusu, "323 PRIMES dilinin elemanı mı?" sorusuna çevrilir. Birli sayılarla toplama dili $\{x+y=z : x = 1^n, y = 1^m, z = 1^k, n+m=k\}$ biçimindedir; $11+111=11111$ bu dildedir. Kare alma dilinde $x\#y$ ($x = 1^n$, $y = 1^m$, $m = n^2$) bulunur: 2 ile 4 dildedir, 3 ile 4 değildir.
- **Yıldız kapanışı örneği.** $\{a,bb\}^* = \{\varepsilon\} \cup \{a,bb\} \cup \{aa, abb, bba, bbbb\} \cup \{aaa, aabb, abba, abbbb, \dots\} \cup \dots$ (ekrandan, 02:40:00). $\{a^nb^n\}^2$ dilinde iki parçanın $n$ değerleri farklı olabilir; örneğin ilk parça $aabb$, ikinci parça $aaabbb$ olabilir ve $aabbaaabbb \in L^2$ olur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
