# Ders 3 Genişletilmiş Notu: Bağlamdan Bağımsız Dillerin Kapalılık Özellikleri ve Düzenli Dillerle Kesişim

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kapalılık Kavramı
- 2. Birleşim Altında Kapalılık
- 3. Bitiştirme Altında Kapalılık
- 4. Yıldız İşlemi Altında Kapalılık
- 5. Kesişim Altında Kapalı Değil
- 6. Tümleme Altında Kapalı Değil
- 7. Bağlamdan Bağımsız Dil ile Düzenli Dilin Kesişimi
- 8. Kesişim Kurgusuna Örnek
- 9. Uygulama: $\{a^n b^n : n \ne 100\}$ Bağlamdan Bağımsızdır
- 10. Uygulama: $\{w : n_a = n_b = n_c\}$ Bağlamdan Bağımsız Değildir
- Örnek Sorular

## 1. Kapalılık Kavramı

Bu derste bağlamdan bağımsız dillerin (context-free languages) özellikleri işlendi. Ders İngilizce anlatıldı. Bir dil ailesinin bir işlem altında kapalı (closed) olması şu demektir: aileden iki dil (ya da bir dil) alınıp işlem uygulandığında sonuç yine aynı ailededir. Bağlamdan bağımsız diller için soru şudur: $L_1$ ve $L_2$ bağlamdan bağımsızsa, bunların birleşimi, bitiştirmesi, kesişimi vb. de bağlamdan bağımsız mıdır?

Dersin sonunda ortaya çıkan tablo şöyledir:

| İşlem | Bağlamdan bağımsız diller kapalı mı? |
|---|---|
| Birleşim $L_1 \cup L_2$ | Evet |
| Bitiştirme $L_1 L_2$ | Evet |
| Yıldız $L^*$ | Evet |
| Kesişim $L_1 \cap L_2$ | Hayır |
| Tümleme $\overline{L}$ | Hayır |
| Düzenli dille kesişim $L_1 \cap L_{\text{düzenli}}$ | Evet |

"Kapalı değil" demek, sonucun hiçbir zaman bağlamdan bağımsız olmadığı anlamına gelmez. Sonuç bağlamdan bağımsız olabilir, ama olmak zorunda değildir; bunu göstermek için tek bir karşı örnek yeter.

## 2. Birleşim Altında Kapalılık

$L_1$ ve $L_2$ bağlamdan bağımsızsa $L_1 \cup L_2$ de bağlamdan bağımsızdır. Derste örnek olarak iki dil alındı: $L_1 = \{a^n b^n\}$ ve $L_2 = \{w w^R\}$ (bir kelime ve onun tersi). Her ikisinin de grameri vardır; birinin başlangıç değişkeni $S_1$, ötekininki $S_2$'dir.

Birleşimin grameri çok basittir: yeni bir başlangıç değişkeni $S$ eklenir ve

$$S \to S_1 \mid S_2$$

kuralı yazılır. $S$ önce hangi dilden kelime üretileceğini seçer, sonra o gramerin kuralları devreye girer. Genel kural da budur: birleşimde yeni bir başlangıç değişkeni konur ve iki gramerin başlangıç değişkenleri arasına "veya" ($\mid$) yazılır.

<!-- BELİRSİZ: birleşim örneğindeki iki gramerin slayt karesi yok; hoca kuralları sesli okumadı -->

> **Ek bilgi (derste anlatılmadı):** Bu kurgunun doğru çalışması için iki gramerin değişken adlarının ayrık olması gerekir; ortak ad varsa önce biri yeniden adlandırılır. Alt indisler ($S_1$, $S_2$) bunu sağlamak içindir.

## 3. Bitiştirme Altında Kapalılık

Bağlamdan bağımsız diller bitiştirme (concatenation) altında da kapalıdır (ekrandan, 00:10:00): $L_1$ ve $L_2$ bağlamdan bağımsızsa $L_1 L_2$ de bağlamdan bağımsızdır.

Örnek yine aynı iki dil ($\{a^n b^n\}$ ve $\{w w^R\}$) üzerinde verildi. Yeni bir başlangıç değişkeni eklenir; bu sefer iki başlangıç değişkeni sırayla yazılır:

$$S \to S_1 S_2$$

Böylece önce birinci dilden bir kelime, hemen ardından ikinci dilden bir kelime üretilir.

## 4. Yıldız İşlemi Altında Kapalılık

Yıldız (star, Kleene yıldızı) işlemi aslında bitiştirmedir, ama sınırsız sayıda bitiştirmedir: $L$'nin kendisiyle 0, 1, 2, ... kez bitiştirilmesi. Bitiştirme altında kapalılık olduğuna göre yıldızın da bağlamdan bağımsız olması beklenir.

Gramer tarafında örnek $L = \{a^n b^n\}$ dili ve onun yıldızı $L^* = \{a^n b^n\}^*$ idi. Asıl gramerin başlangıç değişkeni $S$ olsun. Yeni başlangıç değişkeni $S_1$ eklenir ve

$$S_1 \to S S_1 \mid \lambda$$

yazılır. $S_1$ her adımda bir $S$ üretip kendini tekrar eder; böylece $S$ istendiği kadar art arda bitiştirilir. $S_1 \to \lambda$ kuralı istenen anda durmayı sağlar (ve sıfır tekrarı, yani boş kelimeyi de verir).

## 5. Kesişim Altında Kapalı Değil

Bağlamdan bağımsız diller her işlem altında kapalı değildir. Hocanın "belki ilginç" dediği ilk örnek kesişimdir: $L_1$ ve $L_2$ bağlamdan bağımsızsa $L_1 \cap L_2$ bağlamdan bağımsız olabilir de olmayabilir de.

Karşı örnek (ekrandan, 00:15:00):

| | $L_1 = \{a^n b^n c^m\}$ | $L_2 = \{a^n b^m c^m\}$ |
|---|---|---|
| Gramer | $S \to AC$ | $S \to AB$ |
| | $A \to aAb \mid \lambda$ | $A \to aA \mid \lambda$ |
| | $C \to cC \mid \lambda$ | $B \to bBc \mid \lambda$ |

İki dilin de grameri olduğu için ikisi de bağlamdan bağımsızdır. $L_1$'de $a$ sayısı ile $b$ sayısı eşittir, $c$ sayısı serbesttir. $L_2$'de $b$ sayısı ile $c$ sayısı eşittir, $a$ sayısı serbesttir. Kesişimdeki bir kelime iki koşulu birden sağlamalıdır, dolayısıyla üç sayı da eşit olur:

$$L_1 \cap L_2 = \{a^n b^n c^n\}$$

Bu dil bağlamdan bağımsız değildir.

> **Ders sonrası not:** Altyazıda $L_2$ "a to the n, d to the m, c to the m" diye geçiyor; bu Whisper bozmasıdır, slaytta $L_2 = \{a^n b^m c^m\}$ yazıyor (ekrandan, 00:15:00).

Hoca bunun sezgisini şöyle verdi: bağlamdan bağımsız diller iki ilişkili değeri (two related values) taşıyabilir. $a$'ların sayısı ile $b$'lerin sayısı birbirine bağlanabilir, örneğin eşit olabilir; gramer bunu üretebilir. Ama üç değer birbirine bağlıysa, yani $a$, $b$ ve $c$ sayıları birlikte ilişkiliyse, bağlamdan bağımsız dil bunu yapamaz.

> **Hocanın vurgusu:** İki ilişkili nicelik bağlamdan bağımsız dillerle yapılabilir, üç ilişkili nicelik yapılamaz. Bu yüzden $a^n b^n c^n$ bağlamdan bağımsız değildir.

> **Ek bilgi (derste anlatılmadı):** Sezginin arkasında yığın vardır: PDA tek bir yığınla $a$'ları sayıp $b$'lerle karşılaştırabilir, ama karşılaştırma sırasında sayıyı tükettiği için aynı sayıyı $c$'lerle tekrar karşılaştıramaz. Kesin ispat bağlamdan bağımsız diller için pompalama önsavıyla (pumping lemma) yapılır.

## 6. Tümleme Altında Kapalı Değil

İkinci olumsuz özellik tümlemedir (complement): $L$ bağlamdan bağımsızsa $\overline{L}$ bağlamdan bağımsız olabilir, ama olmak zorunda değildir.

Örnek, bir önceki bölümün dilleriyle kurulur (ekrandan, 00:20:00). $L_1$ ve $L_2$'nin tümleyenleri alınır, birleştirilir ve sonucun tekrar tümleyeni alınır. De Morgan kuralıyla:

$$\overline{\overline{L_1} \cup \overline{L_2}} = L_1 \cap L_2 = \{a^n b^n c^n\}$$

Sol tarafta üç işlem vardır: bir birleşim ve iki tümleme. Sonuç bağlamdan bağımsız olmayan $\{a^n b^n c^n\}$'dir. Hoca akıl yürütmeyi şöyle tamamladı: sol tarafta yalnız iki tür işlem kullanıldı, birleşim ve tümleme. Bağlamdan bağımsız dillerin birleşim altında kapalı olduğu biliniyor. O halde "suçlu" (the culprit, the bad guy) tümlemedir; bağlamdan bağımsız diller tümleme altında kapalı değildir.

> **Ek bilgi (derste anlatılmadı):** Akıl yürütme olmayana ergi biçimindedir: tümleme kapalı olsaydı $\overline{L_1}$, $\overline{L_2}$, birleşimleri ve onun tümleyeni sırayla bağlamdan bağımsız olurdu; bu da $\{a^n b^n c^n\}$'nin bağlamdan bağımsız olmasını gerektirirdi.

## 7. Bağlamdan Bağımsız Dil ile Düzenli Dilin Kesişimi

### 7.1 Teorem

İki bağlamdan bağımsız dilin kesişimi bağlamdan bağımsız olmak zorunda değildir. Ama dillerden biri düzenli (regular) ise durum değişir: bir bağlamdan bağımsız dil ile bir düzenli dilin kesişimi her zaman bağlamdan bağımsızdır. Bu özelliğin adı düzenli kapalılıktır (regular closure).

$$L_1 \text{ bağlamdan bağımsız},\ L_2 \text{ düzenli} \implies L_1 \cap L_2 \text{ bağlamdan bağımsız}$$

### 7.2 İspat fikri

İspat yapıcıdır (ekrandan, 00:25:00):

- $M_1$: $L_1$'i kabul eden NPDA (bağlamdan bağımsız).
- $M_2$: $L_2$'yi kabul eden DFA (düzenli).
- Yeni bir NPDA $M$ kurulur; $M$, $L_1 \cap L_2$'yi kabul eder.
- $M$, $M_1$ ile $M_2$'yi paralel olarak taklit eder (simulates in parallel).

Kesişimi kabul eden bir yığıtlı otomat kurulabiliyorsa kesişim bağlamdan bağımsızdır.

Hoca neden yalnız "PDA" değil de "NPDA" yazıldığını kontrol etti: deterministik bir yığıtlı otomat türü de vardır (DPDA), ama bu derste işlenmeyecek. Derste görülen yığıtlı otomat zaten belirlenimci olmayan (nondeterministic) yığıtlı otomattır. Yani NPDA, bilinen PDA olarak düşünülebilir; yeni bir şey değildir.

$M_2$ düzenli dilin makinesidir; DFA ya da NFA olabilir.

### 7.3 Geçişlerin birleştirilmesi

Kurgunun özü durum çiftleridir (ekrandan, 00:30:00). $M$'nin durum etiketleri $M_1$ ve $M_2$'den gelir.

- $M_1$'de bir geçiş: $q_1 \xrightarrow{a,\ b \to c} q_2$. Bu geçiş için üç koşul vardır: $q_1$'de olmak, girdiden $a$ okumak ve yığının tepesinde $b$ görmek. Bu koşullar sağlanırsa $b$ çıkarılır, $c$ yığına konur ve $q_2$'ye geçilir.
- $M_2$'de bir geçiş: $p_1 \xrightarrow{a} p_2$. $p_1$'deyken $a$ okunursa $p_2$'ye geçilir.
- $M$'de bunların birleşimi:

$$(q_1, p_1) \xrightarrow{a,\ b \to c} (q_2, p_2)$$

Yani iki makinede de aynı girdi sembolü $a$ okunuyorsa durumlar çift olarak birleştirilir ve geçişe PDA'nın yığın işlemi yazılır. Hoca birleştirmenin "oldukça basit" olduğunu söyledi: iki taraftaki $a$'lar eşleştirilir.

### 7.4 Boş geçişler

$M_1$'de girdi okumadan yapılan bir boş geçiş varsa ($q_1 \xrightarrow{\lambda,\ b \to c} q_2$), bu sırada sonlu otomat bir şey okumadığı için yerinde kalmalıdır. Bu yüzden sonlu otomatın her durumu $p$ için ayrı bir geçiş hazırlanır:

$$(q_1, p) \xrightarrow{\lambda,\ b \to c} (q_2, p)$$

### 7.5 Başlangıç ve kabul durumları

- Başlangıç durumları birleştirilir: $M_1$'in başlangıç durumu $q_0$, $M_2$'ninki $p_0$ ise $M$'nin başlangıç durumu $(q_0, p_0)$'dır.
- Kabul durumları da birleştirilir. Sonlu otomatta birden fazla kabul durumu olabilir. PDA'da birden fazla kabul durumu varsa PDA biraz değiştirilerek tek kabul durumlu hale getirilebilir. Sonra PDA'nın bu tek kabul durumu, sonlu otomatın her kabul durumuyla eşlenir: $M_2$'nin kabul durumları $p_1, \dots, p_k$ ise $M$'nin kabul durumları $(q_f, p_1), \dots, (q_f, p_k)$ olur.

### 7.6 Taklit ve sonuç

$M$'nin $M_1$ ve $M_2$'yi paralel taklit etmesi, aynı şeyi yapması demektir (ekrandan, 00:40:00). $M_1$ yığına bir şey koyarsa $M$'nin de yığını vardır ve aynı şeyi oraya koyar. $M_2$ bir geçiş yaparsa $M$'nin de aynı işi yapan bir geçişi vardır. Böylece:

$$M \text{ } w\text{'yi kabul eder} \iff M_1 \text{ } w\text{'yi kabul eder ve } M_2 \text{ } w\text{'yi kabul eder}$$

$$L(M) = L(M_1) \cap L(M_2)$$

$M$ bir NPDA olduğu ve kesişimi kabul ettiği için kesişim bağlamdan bağımsızdır; ispat tamamlanır.

> **Hocanın vurgusu:** Taklit (simulation) önemli bir kavramdır. Dersin ilerleyen kısmında bazı makinelerin başkalarını taklit edebildiği görülecek; özellikle Turing makineleri başka makineleri oldukça kolay taklit edebilir.

> **Ek bilgi (derste anlatılmadı):** Bu kurgu iki NPDA için çalışmaz, çünkü iki ayrı yığının içeriği tek bir yığında tutulamaz. DFA'nın yığını olmadığı için onun bütün "belleği" durum etiketine sığar; düzenli dille kesişimin kapalı, genel kesişimin kapalı olmamasının nedeni budur.

## 8. Kesişim Kurgusuna Örnek

Bağlamdan bağımsız dil (ekrandan, 00:35:00):

$$L_1 = \{w_1 w_2 : |w_1| = |w_2|,\ w_1 \in \{a,b\}^*,\ w_2 \in \{c,d\}^*\}$$

Yani kelime iki parçadır: önce $a$ ve $b$'lerden oluşan $w_1$, sonra $c$ ve $d$'lerden oluşan $w_2$; iki parçanın uzunluğu eşittir.

Bu dilin NPDA'sı $M_1$ ekrandaki diyagramdan şöyle aktarılır:

| Geçiş | Etiket |
|---|---|
| $q_0 \to q_1$ | $\lambda, \lambda \to \lambda$ |
| $q_1 \to q_1$ (döngü) | $a, \lambda \to 1$ ve $b, \lambda \to 1$ |
| $q_1 \to q_2$ | $\lambda, \lambda \to \lambda$ |
| $q_2 \to q_2$ (döngü) | $c, 1 \to \lambda$ ve $d, 1 \to \lambda$ |
| $q_2 \to q_3$ | etiketi karede görünmüyor |

$q_0$ başlangıç durumudur; $q_0$ ve $q_3$ kabul durumudur (çift daire). $q_1$'de okunan her $a$ ya da $b$ için yığına bir $1$ konur; $q_2$'de okunan her $c$ ya da $d$ için yığından bir $1$ çıkarılır. Böylece iki parçanın uzunlukları karşılaştırılır.

<!-- BELİRSİZ: q2'den q3'e geçişin etiketi karede görünmüyor (büyük olasılıkla yığın dibi denetimi) -->

Düzenli dil $L_2$'nin makinesi $M_2$ tek durumludur: $p_0$ hem başlangıç hem kabul durumudur ve üzerinde bir döngü vardır. Hoca $L_2$'yi "$a$ ile $c$'nin bitiştirmesi" diye okudu ve iki dilin ortak alfabesinin $a$ ile $c$ olduğunu söyledi. Tek durumlu, kabul eden ve $a$, $c$ döngülü bir DFA'nın dili $\{a, c\}^*$'tır.

<!-- BELİRSİZ: M2 slaytının karesi yok; L2 = {a,c}* tek durumlu DFA tarifinden çıkarıldı -->

$L_1$'in $w_1$ tarafında $a$, $w_2$ tarafında $c$ bulunduğu, $L_2$'nin de yalnız $a$ ve $c$ içerdiği için iki dilin ortak kelimeleri vardır. Kesişimde $w_1$ yalnız $a$'lardan, $w_2$ yalnız $c$'lerden oluşmak zorundadır ve uzunluklar eşittir:

$$L_1 \cap L_2 = \{a^n c^n\}$$

Kesişimin otomatı, $M$'nin durumları $(q_i, p_0)$ çiftleri olacak şekilde, 7. bölümdeki kurallarla yazılır: $a$ ve $c$ geçişleri iki makinede eşleşir, $b$ ve $d$ geçişleri $M_2$'de karşılığı olmadığı için düşer, boş geçişler $p_0$ ile eşlenir.

> **Ders sonrası not:** Hoca kesişimi "$n > 0$" diye okudu. $M_1$'de $q_0$ ve $M_2$'de $p_0$ kabul durumu olduğundan boş kelime de kesişimdedir; yani büyük olasılıkla $n \ge 0$ olmalıdır. Python ile 8 uzunluğa kadar bütün kelimeler denendiğinde kesişimin tam olarak $\varepsilon, ac, aacc, \dots$ olduğu doğrulandı.

<!-- BELİRSİZ: kesişim otomatının slayt karesi yok -->

## 9. Uygulama: $\{a^n b^n : n \ne 100\}$ Bağlamdan Bağımsızdır

Kapalılık özellikleri, bir dilin bağlamdan bağımsız olup olmadığını ispatlamada kullanılır. İlk uygulamada şu dilin bağlamdan bağımsız olduğu gösterilir:

$$L = \{a^n b^n : n \ge 0,\ n \ne 100\}$$

$n$, 100 dışında 0'dan sonsuza her değeri alabilir.

Adımlar:

1. $\{a^n b^n : n \ge 0\}$ bağlamdan bağımsızdır; bunun için bir PDA ya da gramer yazılabileceği zaten biliniyor.
2. $L_1 = \{a^{100} b^{100}\}$ düzenlidir (ekrandan, 00:45:00). Neden: sonlu bir dildir (tek kelime). Bunun için bir sonlu otomat hazırlanabilir: önce $a$'lar için art arda durumlar, sonra $b$'ler için art arda durumlar.
3. Düzenli dilin tümleyeni düzenlidir: $\overline{L_1} = \{(a+b)^*\} - \{a^{100} b^{100}\}$ düzenlidir.
4. Bağlamdan bağımsız $\{a^n b^n\}$ ile düzenli $\overline{L_1}$'in kesişimi, $a^{100} b^{100}$ dışındaki bütün $a^n b^n$ kelimeleridir:

$$\{a^n b^n\} \cap \overline{L_1} = \{a^n b^n : n \ne 100\}$$

5. Düzenli kapalılık gereği bu kesişim bağlamdan bağımsızdır.

Böylece bir dilin bağlamdan bağımsız olduğu yalnız bu kurallar kullanılarak, gramer ya da otomat yazmadan ispatlanmış olur.

> **Ders sonrası not:** Hoca otomatın durum sayısında emin olmadığını söyleyerek yaklaşık 199 durum ve 99'ar geçiş saydı (tahtaya da 199 yazdı). $a^{100} b^{100}$ 200 sembollük bir kelimedir; zincir biçimli otomatta 200 geçiş ve 201 durum gerekir. Tam (her durumda her sembol için geçişi olan) bir DFA için ayrıca bir tuzak durumu eklenir. Dilin düzenli olduğu sonucu değişmez.

## 10. Uygulama: $\{w : n_a = n_b = n_c\}$ Bağlamdan Bağımsız Değildir

İkinci uygulamada bir dilin bağlamdan bağımsız olmadığı ispatlanır:

$$L = \{w : n_a = n_b = n_c\}$$

Yani $a$, $b$ ve $c$ sayıları eşit olan bütün kelimeler (harfler herhangi bir sırada olabilir).

Hoca önce sezgiyi hatırlattı: iki ilişkili sayı varsa bağlamdan bağımsız gramer onu üretebilir, PDA kabul edebilir; üç ilişkili değer varsa genelde bağlamdan bağımsız değildir. Ama bunun ispatı gerekir.

İspat (ekrandan, 00:50:00):

1. $a^* b^* c^*$ düzenli bir dildir.
2. $L$ bağlamdan bağımsız olsaydı, düzenli kapalılık gereği $L \cap \{a^* b^* c^*\}$ de bağlamdan bağımsız olurdu.
3. Bu kesişim $\{a^n b^n c^n\}$'dir: $a^* b^* c^*$ harflerin sırasını sabitler, $L$ sayıların eşitliğini getirir.
4. $\{a^n b^n c^n\}$'nin bağlamdan bağımsız olmadığı önceki slaytlarda ispatlanmıştı.
5. Çelişki: o halde $L$ bağlamdan bağımsız değildir.

Bu, çelişkiyle ispattır (proof by contradiction).

> **Hocanın vurgusu:** Bir dil ailesinin (bağlamdan bağımsız ya da düzenli diller) hangi işlemler altında kapalı olduğunu bilmek, bir dilin o aileye ait olup olmadığını ispatlamada yardım eder.

## Örnek Sorular

### Soru 1 (ekrandan, 00:15:00)

$L_1 = \{a^n b^n c^m\}$ ve $L_2 = \{a^n b^m c^m\}$ dillerinin bağlamdan bağımsız olduğunu gramerle gösterin. $L_1 \cap L_2$ nedir, bağlamdan bağımsız mıdır?

**Çözüm (derste verildi):** $L_1$: $S \to AC$, $A \to aAb \mid \lambda$, $C \to cC \mid \lambda$. $L_2$: $S \to AB$, $A \to aA \mid \lambda$, $B \to bBc \mid \lambda$. $L_1 \cap L_2 = \{a^n b^n c^n\}$ bağlamdan bağımsız değildir; bu yüzden bağlamdan bağımsız diller kesişim altında kapalı değildir.

### Soru 2 (ekrandan, 00:20:00)

Aynı dillerle bağlamdan bağımsız dillerin tümleme altında kapalı olmadığını gösterin.

**Çözüm (derste verildi):** $\overline{\overline{L_1} \cup \overline{L_2}} = L_1 \cap L_2 = \{a^n b^n c^n\}$ bağlamdan bağımsız değildir. Birleşim altında kapalılık bilindiği için tümleme kapalı olamaz.

### Soru 3 (ekrandan, 00:35:00)

$L_1 = \{w_1 w_2 : |w_1| = |w_2|,\ w_1 \in \{a,b\}^*,\ w_2 \in \{c,d\}^*\}$ ve tek durumlu DFA'sı $p_0$ üzerinde $a$, $c$ döngüsü olan $L_2$ için kesişim dilini bulun ve kesişimi kabul eden NPDA'yı kurun.

**Çözüm (derste verildi, otomat slaytı karede yok):** Kesişim $\{a^n c^n\}$'dir. NPDA'nın durumları $(q_i, p_0)$ çiftleridir; $(q_1, p_0)$ üzerinde $a, \lambda \to 1$, $(q_2, p_0)$ üzerinde $c, 1 \to \lambda$ döngüsü, boş geçişler ise $(q_0,p_0) \to (q_1,p_0) \to (q_2,p_0) \to (q_3,p_0)$ biçiminde kalır; $b$ ve $d$ geçişleri $M_2$'de karşılığı olmadığı için düşer. <!-- BELİRSİZ: kesişim otomatı slayttan doğrulanamadı; geçişler 7. bölümdeki kurallardan kuruldu -->

### Soru 4 (ekrandan, 00:45:00)

$L = \{a^n b^n : n \ge 0,\ n \ne 100\}$ dilinin bağlamdan bağımsız olduğunu ispatlayın.

**Çözüm (derste verildi):** $\{a^{100} b^{100}\}$ sonlu olduğu için düzenlidir, tümleyeni $\{(a+b)^*\} - \{a^{100} b^{100}\}$ de düzenlidir. $\{a^n b^n\}$ bağlamdan bağımsızdır. Düzenli kapalılık ile $\{a^n b^n\} \cap \overline{\{a^{100} b^{100}\}} = L$ bağlamdan bağımsızdır.

### Soru 5 (ekrandan, 00:50:00)

$L = \{w : n_a = n_b = n_c\}$ dilinin bağlamdan bağımsız olmadığını ispatlayın.

**Çözüm (derste verildi):** $L$ bağlamdan bağımsız olsaydı $L \cap \{a^* b^* c^*\} = \{a^n b^n c^n\}$ de (düzenli kapalılık ile) bağlamdan bağımsız olurdu. $\{a^n b^n c^n\}$ bağlamdan bağımsız olmadığından çelişki çıkar; $L$ bağlamdan bağımsız değildir.

## Dersin Toparlaması

Bu derste bağlamdan bağımsız dillerin kapalılık özellikleri tamamlandı. Birleşim, bitiştirme ve yıldız işlemleri altında kapalılık, gramere yeni bir başlangıç değişkeni ekleyerek basitçe gösterildi. Kesişim ve tümleme altında kapalılık olmadığı, $\{a^n b^n c^m\}$ ve $\{a^n b^m c^m\}$ dillerinden çıkan $\{a^n b^n c^n\}$ karşı örneği ve De Morgan kuralıyla gösterildi. Buna karşın bir bağlamdan bağımsız dil ile bir düzenli dilin kesişimi her zaman bağlamdan bağımsızdır; bu, NPDA ile DFA'yı durum çiftleri üzerinden paralel taklit eden bir NPDA kurularak ispatlandı.

Son olarak bu özelliklerin ispat aracı olarak nasıl kullanıldığı iki örnekle görüldü: $\{a^n b^n : n \ne 100\}$'ün bağlamdan bağımsız olduğu doğrudan, $\{w : n_a = n_b = n_c\}$'nin bağlamdan bağımsız olmadığı çelişkiyle ispatlandı. Bağlamdan bağımsız dillerin özellikleri burada biter; sonraki konu Turing makineleridir. Taklit kavramı Turing makinelerinde yeniden önem kazanacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
