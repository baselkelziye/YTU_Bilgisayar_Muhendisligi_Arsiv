# Ders 2 Genişletilmiş Notu: Bağlamdan Bağımsız Gramerlerin Sadeleştirilmesi, Normal Biçimler ve Yığıtlı Otomatlara Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Yerine Koyma (Substitution)
- 2. Boş Üretimlerin Kaldırılması
- 3. Birim Üretimlerin Kaldırılması
- 4. Gereksiz Değişkenler ve Üretimler
- 5. Chomsky Normal Biçimi
- 6. Greibach Normal Biçimi
- 7. Yığıtlı Otomatlar: Yığın ve Geçişler
- 8. Örnek PDA: $a^n b^n$
- 9. Örnek PDA: $ww^R$ ve Hesaplama Ağacı
- 10. Kısa Gösterim ve Eşit Sayıda $a$ ile $b$
- 11. PDA'nın Biçimsel Tanımı ve Anlık Betimleme
- 12. Bağlamdan Bağımsız Gramerler ile PDA'ların Denkliği
- Örnek Sorular

## 1. Yerine Koyma (Substitution)

Ders, bir önceki hafta başlanan bağlamdan bağımsız gramerlerin (context-free grammars) devamıyla açıldı. Bu haftanın ilk konusu bu gramerlerin nasıl sadeleştirileceğidir. Anlatım kısa bir Türkçe girişten sonra İngilizce sürdü. Sadeleştirmenin temel aracı yerine koymadır. Slaytlarda sol üstteki kuralın başlangıç kuralı olduğu hatırlatıldı; yani başlangıç değişkeni $S$'dir.

### 1.1 Örnek

Başlangıç grameri şudur:

$$S \to aB, \quad A \to aaA, \quad A \to abBc, \quad B \to aA, \quad B \to b$$

Amaç $B \to b$ kuralından kurtulmak, ama dili değiştirmemektir. Bunun için sağ taraflarda $B$ aranır. $S \to aB$ kuralında bir $B$ vardır ve bu $B$ küçük $b$ üretebilir. Ancak büyük $B$ doğrudan küçük $b$ ile değiştirilmez, çünkü $B$'nin başka bir kuralı ($B \to aA$) da vardır. Bunun yerine $ab$ seçeneği "veya" ile eklenir: $S \to aB \mid ab$. Aynı işlem $A \to abBc$ için yapılır: $A \to abBc \mid abbc$. Böylece $B \to b$ kuralı atılır:

$$S \to aB \mid ab, \quad A \to aaA, \quad A \to abBc \mid abbc, \quad B \to aA$$

Ardından $B \to aA$ yerine konur. Yine sağ taraflarda $B$ aranır; $aB$ için $aaA$, $abBc$ için $abaAc$ eklenir ve sonuç denk bir gramerdir (ekrandan, 00:20:00):

$$S \to aB \mid ab \mid aaA, \quad A \to aaA, \quad A \to abBc \mid abbc \mid abaAc$$

> **Ek bilgi (derste anlatılmadı):** Son gramerde $B$'nin hiç kuralı kalmadığı için $S \to aB$ ve $A \to abBc$ seçenekleri artık hiçbir uç dizgiye ulaşamaz; bunlar bölüm 4'te tanımlanan gereksiz üretimlerdir ve sonradan atılabilir. Dil değişmez: kısa dizgiler için yapılan bir python denemesinde üç gramerin ürettiği dizgiler aynı çıktı.

### 1.2 Genel kural

Genel olarak $A \to xBz$ ve $B \to y_1$ kuralları varsa, $B$ değişkeni sağ tarafta aranır, $y_1$ ile değiştirilmiş hali kurala eklenir:

$$A \to xBz \mid xy_1z$$

Bundan sonra $B \to y_1$ kuralı silinebilir.

## 2. Boş Üretimlerin Kaldırılması

$X \to \varepsilon$ biçimindeki kurala boş üretim (null production), $X$'e de boşa gidebilen değişken (nullable variable) denir. $\varepsilon$ bazen "null" diye okunur. Derste bir değişkenin, bir denemede boş dizgi üretebiliyorsa boşa gidebilen değişken olduğu söylendi.

Derste kullanılan örnek $S \to aMb$, $M \to aMb$, $M \to \varepsilon$ grameridir. <!-- BELİRSİZ: bu slaydın karesi yok; gramer altyazıdan kuruldu. --> Burada $M$ boşa gidebilen değişken, $M \to \varepsilon$ boş üretimdir. Kaldırma yöntemi yerine koymadan farklı değildir: $M$ aranır ve $\varepsilon$ ile değiştirilmiş hali eklenir. $S \to aMb$ için $a\varepsilon b = ab$ eklenir; aynı şekilde $M \to aMb$ için $M \to ab$ eklenir. Sonuç:

$$S \to aMb \mid ab, \quad M \to aMb \mid ab$$

Başlangıç değişkeni dışındaki bütün boşa gidebilen değişkenler bu yolla kaldırılabilir.

## 3. Birim Üretimlerin Kaldırılması

Hoca, pek sevilmeyen bir başka üretim türünün birim üretim (unit production) olduğunu söyledi. Birim üretim bir değişkenle başlar ve sağ tarafında yalnız başka bir değişken vardır: $X \to Y$. Örnek gramer (ekrandan, 00:25:00):

$$S \to aA, \quad A \to a, \quad A \to B, \quad B \to A, \quad B \to bb$$

Burada $A \to B$ ve $B \to A$ birim üretimdir.

### 3.1 $A \to B$'nin yerine konması

$A$ geçen sağ taraflar aranır. $S \to aA$ için $aB$ eklenir: $S \to aA \mid aB$. $B \to A$ kuralında da bir $A$ vardır; oraya da $B$ eklenir: $B \to A \mid B$. Böylece bir birim üretimden kurtulunmuş olur:

$$S \to aA \mid aB, \quad A \to a, \quad B \to A \mid B, \quad B \to bb$$

### 3.2 $B \to B$ ve $B \to A$

Hâlâ birim üretim vardır. $B \to B$ zaten gereksizdir: $X \to X$ biçimindeki kurallar hiçbir şey yapılmadan atılır, çünkü $B$'nin $B$ olduğu açıktır. Sonra $B \to A$ birim üretimi kalır. Sağ taraflarda $B$ aranır; yalnız $S \to aB$ vardır, oraya $aA$ eklenir. Bu durumda $S \to aA \mid aB \mid aA$ olur. Aynı seçenek iki kez yazılmışsa biri aynı bilgiyi verdiği için atılır. Son gramer:

$$S \to aA \mid aB, \quad A \to a, \quad B \to bb$$

## 4. Gereksiz Değişkenler ve Üretimler

### 4.1 Sonlanmayan değişken

Bazı üretimler gereksizdir (useless). Hocanın sorduğu soru şuydu: $S \to aSb$, $S \to \varepsilon$, $S \to A$, $A \to aA$ gibi bir gramerde ne gereksiz olabilir? Cevap: $A$ hiç sonlanmaz. $S \to A$ ile $A$'ya gidilir, $A \to aA$ yeni bir $A$ üretir, o da yine $aA$ üretir; bu türetme sonsuza gider ve sonda hep bir $A$ değişkeni kalır. Bu yüzden $S \to A$ ve $A \to aA$ gereksizdir.

### 4.2 Erişilemeyen değişken

Ekrandaki ikinci gramer (ekrandan, 00:30:00):

$$S \to A, \quad A \to aA, \quad A \to \varepsilon, \quad B \to bA$$

Bu kez $A$ sonlanır, çünkü $A \to \varepsilon$ vardır. Ama her türetme $S$ ile başlar; $S$, $A$ üretir, $A$ da $aA$ ya da $\varepsilon$ üretir. Hiçbir kural $B$ üretmez, yani $B$ hiç kullanılmaz ve gereksizdir.

### 4.3 Tanım

Başlangıç değişkeninden başlayıp gramerin dilindeki bir dizgiyi üreten bir türetmede bir değişken kullanılabiliyorsa o değişken yararlıdır (useful); dizgi üretiminin bir parçasıdır. Öyle değilse gereksizdir. Bir üretimde gereksiz bir değişken varsa o üretim de gereksizdir.

Derste bu tanım bir örnekle sınandı: $S \to aSb \mid \varepsilon \mid A$, $A \to aA$, $B \to C$, $C \to D$. <!-- BELİRSİZ: bu örneğin karesi yok; gramer altyazıdan kuruldu. --> $A$'nın başka kuralı olmadığı için $S \to A$ ve $A \to aA$ hiçbir uç dizgiye ulaşamaz; sonda hep bir değişken kalır. $S$'den başlayarak $B$'ye ya da $C$'ye hiç ulaşılamaz, bu yüzden $B \to C$ ve $C \to D$ erişilemez. Sonuçta bu dört üretim gereksizdir.

### 4.4 Gereksiz değişkenleri bulma algoritması

Küçük gramerlerde bunlar gözle görülebilir, ama büyük bir gramer için bir yöntem ya da algoritma geliştirmek daha iyidir. Algoritma şu gramer üzerinde anlatıldı (ekrandan, 00:35:00):

$$S \to aS \mid A \mid C, \quad A \to a, \quad B \to aa, \quad C \to aCb$$

Birinci adım: yalnız uç sembollerden ya da $\varepsilon$'dan oluşan dizgi üretebilen değişkenler bulunur; bunlar olası yararlı değişkenlerdir. $A \to a$ bir uç sembol, $B \to aa$ iki uç sembol üretir. Birinci turda küme $\{A, B\}$ olur (sağ tarafı yalnız uç sembol olan kurallar). Slaytta bu sürecin genelleştirilebileceği de yazar. $S$ başlangıç değişkeni olduğu için varsayılan olarak gereklidir. $A$, $B$ ve $S$ dışındaki değişkenleri kullanan üretimler atılır: $S \to C$ ve $C \to aCb$. Kalan gramer:

$$S \to aS \mid A, \quad A \to a, \quad B \to aa$$

İkinci adım: $S$'den erişilebilen değişkenler bulunur. Bunun bir yolu bağımlılık çizgesidir (dependency graph); düğümler değişkenlerdir (ekrandan, 00:40:00). $S \to aS$, $S$'nin $S$'ye bağlı olduğunu gösterir ($S$'den $S$'ye döngü). $S \to A$, $S$'den $A$'ya bir oktur. $A$ ve $B$ başka bir değişkene bağlı değildir. Çizgeye bakınca $B$'ye hiçbir ok gelmediği, yani erişilemez olduğu açıkça görülür. Son gramer yalnız yararlı değişkenleri içerir:

$$S \to aS \mid A, \quad A \to a$$

### 4.5 Sadeleştirme sırası

Genel olarak üç işlem de yapılır: önce boşa gidebilen değişkenler, sonra birim üretimler, sonra gereksiz değişkenler kaldırılır. Bu gramerler üzerinde başka işlemler yapılacağı için gramerlerin temiz olması, istenmeyen değişken ve üretimlerin bulunmaması istenir.

## 5. Chomsky Normal Biçimi

Bağlamdan bağımsız gramerler için normal biçimler (normal forms) tanımlanır. Bunlardan biri Chomsky normal biçimidir (Chomsky Normal Form, CNF). CNF'de yalnız iki tür üretim vardır:

- Bir değişken tam iki değişken üretir: $A \to BC$ (üç değil, bir değil, tam iki).
- Bir değişken tek bir uç sembol üretir: $A \to a$.

Ekranda CNF'deki bir gramerin yanında CNF'de olmayan bir gramer gösterildi. İkincisinde bir kuralın sağ tarafında üç değişken, başka bir kuralda iki uç sembol vardı. <!-- BELİRSİZ: bu iki gramerin karesi yok; kuralların tam hali okunamadı. -->

### 5.1 Dönüşüm örneği

Başlangıç grameri $S \to ABa$, $A \to aab$, $B \to Ac$ grameridir.

Birinci adımda uç semboller için yeni değişkenler eklenir: $a$ için $T_a$, benzer şekilde $T_b$ ve $T_c$. Bu değişkenlerden uç sembollere giden kurallar eklenir ($T_a \to a$ vb.) ve uç semboller bu değişkenlerle değiştirilir:

$$S \to ABT_a, \quad A \to T_aT_aT_b, \quad B \to AT_c, \quad T_a \to a, \quad T_b \to b, \quad T_c \to c$$

İkinci adımda uzun kurallar bölünür. Yeni ara değişken $V_1$, $BT_a$ kısmını temsil eder: $S \to AV_1$ ve $V_1 \to BT_a$; ikisinde de tam iki değişken vardır (ekrandan, 00:45:00). $A \to T_aT_aT_b$ için de yeni ara değişken $V_2$ eklenir; yine her biri iki değişkenli iki kural çıkar. Son CNF grameri:

$$S \to AV_1, \quad V_1 \to BT_a, \quad A \to T_aV_2, \quad V_2 \to T_aT_b, \quad B \to AT_c, \quad T_a \to a, \quad T_b \to b, \quad T_c \to c$$

Kural sayısı arttı ama kurallar çok daha basit hale geldi: ya iki değişken ya tek uç sembol. Kısa dizgiler için yapılan python denemesinde iki gramerin de yalnız $aabaabca$ dizgisini ürettiği doğrulandı.

### 5.2 Genel yöntem

Bağlamdan bağımsız gramer $\varepsilon$ üretmiyorsa CNF'ye çevrilebilir. Gramerde boş üretimler varsa bunlardan kurtulunabiliyorsa yine çevrilebilir. Ama başlangıç değişkeni $S$ boş dizgi üretiyorsa gramer CNF'ye çevrilemez.

Yöntem:

1. Boşa gidebilen değişkenler ve birim üretimler kaldırılır; gereksiz değişkenler de kaldırılır (hoca bunun için önce "muhtemelen", sonra "kesinlikle" dedi).
2. Her uç sembol $a$ için yeni bir değişken $T_a$ ve $T_a \to a$ üretimi eklenir; uzun sağ taraflardaki $a$'lar $T_a$ ile değiştirilir. Zaten $A \to a$ biçimindeki kurallar CNF'ye uyar, değişmez.
3. $A \to C_1 C_2 \cdots C_n$ gibi uzun değişken listeleri ara değişkenlerle bölünür: bir kısım $V_1$, sonraki kısım $V_2$ olur ve sonunda her kural iki değişkenle biter.

### 5.3 CNF ne işe yarar?

Slayttaki gözlemler (ekrandan, 00:50:00): CNF ayrıştırma (parsing) ve teorem ispatı için uygundur; $\varepsilon$ üretmeyen her bağlamdan bağımsız gramerin CNF'sini bulmak kolaydır. Hoca, gramerde birim ve boş üretim yoksa CNF'yi bulmanın kolay olduğunu ekledi.

## 6. Greibach Normal Biçimi

Diğer normal biçim Greibach normal biçimidir (Greibach Normal Form, GNF). Bütün üretimler tek bir uç sembol ve ardından gelen değişkenlerden oluşur:

$$A \to a V_1 V_2 \cdots V_k, \quad k \ge 0$$

Değişken sayısı sıfır ya da daha fazla olabilir. Derste gösterilen GNF örneğinde uç sembolü iki değişken izleyen, uç sembolü birkaç değişken izleyen ve yalnız uç sembolden oluşan kuralların hepsi uygundur. Uygun olmayan kurallarda ise bir uç sembolü yine bir uç sembol izler. İlk sembol dışındakilerin hepsi değişken olmalıdır.

### 6.1 Dönüşüm

Yöntem tahmin edilebilir: her uç sembol için yeni değişken eklenir ($a$ için $T_a$, $b$ için $T_b$) ve bu uç semboller ilk sembol dışında görüldükleri her yerde yeni değişkenlerle değiştirilir (ekrandan, 00:55:00):

$$S \to abSb, \quad S \to aa \quad \Longrightarrow \quad S \to aT_bST_b, \quad S \to aT_a, \quad T_a \to a, \quad T_b \to b$$

Hoca bir de sağ tarafı değişkenle başlayan bir kural için tahtada küçük bir örnek yaptı: önce o değişkenin kuralı yerine konarak sağ taraf bir uç sembolle başlatılır, artık gerekmeyen kural atılır, sonra kalan uç semboller $T_a$ ile değiştirilir. <!-- BELİRSİZ: tahtadaki gramer (yaklaşık 00:53:00-00:54:50) altyazıda bozuk, karelerde de görünmüyor; kuralların tam hali bilinmiyor. -->

GNF, dizgi ayrıştırmak için CNF'den de iyidir. Slaytta bir gramerin GNF'sini bulmanın zor olduğu yazar; hoca bunun neden zor olduğunu görmediğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Buradaki örneklerde sağ taraflar zaten bir uç sembolle başladığı için dönüşüm kolaydır. Zorluk genelde sol özyinelemeli (left-recursive) kurallarda, yani $A \to A\alpha$ biçiminde, değişkenin kendisiyle başladığı kurallarda çıkar; bunları kaldırmak için değişkenleri sıralayıp kuralları yeniden yazmak gerekir.

Bu bölümle bağlamdan bağımsız gramerlerin sadeleştirilmesi ve normal biçimleri tamamlandı.

## 7. Yığıtlı Otomatlar: Yığın ve Geçişler

Sonra yeni bir otomat türü olan yığıtlı otomata (pushdown automaton, PDA) geçildi.

### 7.1 Yığın

PDA'da girdi dizgisi ve durumlara ek olarak bir yığın (stack) vardır; PDA'nın yeni özelliği budur. Yığın başı (stack head) yığındaki en üst sembolü gösterir. Genelde yığında bir başlangıç sembolü bulunur: dibe konan özel sembol ($\$$ ya da $z$), zaman 0'da yığında görünür (ekrandan, 01:05:00). Bu özel sembolün yığın alfabesinin geri kalanında bulunmadığı varsayılır.

### 7.2 Geçişler

Geçişler $q_1 \xrightarrow{a,\ b \to c} q_2$ biçimindedir ve üç parçası vardır:

- Geçişin olması için girdiden okunması gereken sembol ($a$).
- Yığından çıkarılması (pop) gereken sembol ($b$).
- Yığına geri konacak (push) sembol ($c$).

Ayrıca durum $q_1$'den $q_2$'ye değişir. Örnekte yığının tepesinde $b$ vardır, en altta $\$$ bulunur; okuma kafası $a$'nın hemen önündedir. Geçişin olması için $a$ okunmalı ve tepede $b$ olmalıdır. $b$ tepede değilse bu geçiş olamaz. İki koşul da sağlanınca $a$ okunur, $b$ çıkarılır, $c$ eklenir.

- $a, \varepsilon \to c$: hiçbir şey çıkarılmaz; $b$ yerinde kalır ve üstüne $c$ eklenir.
- $a, b \to \varepsilon$: $b$ çıkarılır, hiçbir şey eklenmez.
- $a, \varepsilon \to \varepsilon$: ne çıkarılır ne eklenir; yığın aynı kalır.

### 7.3 Belirlenimci olmama

PDA'lar belirlenimci değildir (non-deterministic). İki sebebi vardır:

1. Aynı geçiş imzası için ($a$ oku, $b$ çıkar) birden fazla geçiş olabilir.
2. Boş geçişler (null transitions) olabilir; yani girdi okumadan geçiş yapılabilir.

## 8. Örnek PDA: $a^n b^n$

Ekrandaki PDA $M$ için $L(M) = \{a^n b^n : n \ge 0\}$'dır (ekrandan, 01:10:00). DFA ya da NFA ile bu dili kabul eden bir otomat kurulamadığı hatırlatıldı; PDA ise bu dili kabul edebilir.

| Geçiş | Etiket |
|---|---|
| $q_0 \to q_1$ | $\varepsilon, \varepsilon \to \varepsilon$ |
| $q_1 \to q_1$ (döngü) | $a, \varepsilon \to a$ |
| $q_1 \to q_2$ | $b, a \to \varepsilon$ |
| $q_2 \to q_2$ (döngü) | $b, a \to \varepsilon$ |
| $q_2 \to q_3$ | $\varepsilon, \$ \to \$$ |

$q_0$ başlangıç durumudur ve kabul durumudur; $q_3$ de kabul durumudur. $q_1$ döngüsünde okunan her $a$ için yığına bir $a$ konur. $q_2$ tarafında okunan her $b$ için az önce konan $a$'lardan biri çıkarılır. Böylece $a$ ve $b$ sayıları eşleştirilir. Kabul durumuna varmak için bütün girdi okunduktan sonra yığında yalnız özel sembol kalmalıdır: tepede $\$$ görülünce o çıkarılıp geri konur ve kabul durumuna geçilir. Başta zaten bir kabul durumundayız; $n = 0$ olabileceği için boş dizgi kabul edilir. Hiçbir şey okumadan ve yığına dokunmadan $q_1$'e geçilir ve $a$'lar beklenmeye başlanır.

### 8.1 Kabul örneği: $aaabbb$

Zaman 0'da okuma kafası girdinin önündedir, yığında yalnız $\$$ vardır. Bir şey okumadan $q_1$'e geçilir. İlk $a$ okunur ve yığına bir $a$ konur; diğer $a$'lar için de aynısı yapılır. İlk $b$ okununca $b, a \to \varepsilon$ geçişi çalışır: bir $a$ çıkarılır, geri bir şey konmaz. İkinci ve üçüncü $b$ ile kalan iki $a$ da çıkarılır ve yığında yalnız $\$$ kalır. $\varepsilon, \$ \to \$$ geçişi girdiden bir şey okumaz, yalnız yığına bakar; tepede $\$$ varsa çalışır ve kabul durumuna ulaşılır (ekrandan, 01:15:00). $aaabbb$ kabul edilir.

### 8.2 Kabul koşulu

Bir dizginin kabul edilmesi için:

1. Bütün girdi tüketilmiş olmalıdır.
2. Otomat bir kabul durumunda bitmelidir.

Yığının içeriği önemli değildir; yığında yalnız özel sembolün kalması gerekmez, başka semboller de olabilir.

### 8.3 Ret örneği: $aab$

Zaman 0'da başlangıç durumundayız; zaman 1'de $q_1$'e geçilir. İki $a$ okunur, yığında iki $a$ olur. Sonra bir $b$ okunup $q_2$'ye geçilir ve bir $a$ çıkarılır. Bu noktada $q_2$'deyiz ve girdinin tamamı tüketilmiştir. $q_3$'e geçilemez, çünkü bu geçiş için yığının tepesinde $\$$ olmalıdır; tepede ise $a$ vardır. Kabul olmayan bir durumda bitilir ve dizgi reddedilir.

## 9. Örnek PDA: $ww^R$ ve Hesaplama Ağacı

İkinci örnek $L(M) = \{ww^R : w \in \{a, b\}^*\}$ dilidir; $w^R$, $w$'nin tersidir (ekrandan, 01:20:00).

| Geçiş | Etiket |
|---|---|
| $q_0 \to q_0$ (döngü) | $a, \varepsilon \to a$ ve $b, \varepsilon \to b$ |
| $q_0 \to q_1$ | $\varepsilon, \varepsilon \to \varepsilon$ |
| $q_1 \to q_1$ (döngü) | $a, a \to \varepsilon$ ve $b, b \to \varepsilon$ |
| $q_1 \to q_2$ | $\varepsilon, \$ \to \$$ |

$q_0$ başlangıç, $q_2$ kabul durumudur. $q_0$ döngüsünde okunan $a$ ya da $b$ yığına konur. $q_1$ döngüsünde okunan $a$ tepedeki $a$'yı, okunan $b$ tepedeki $b$'yi çıkarır. Aradaki boş geçiş girdinin ortasını "tahmin eder"; her adımda "burası girdinin ortası mı?" diye sorar. Sonunda yığında $\$$ kalırsa eşleşme bulunmuş demektir.

> **Ders sonrası not:** Hoca boş dizginin kabul edilmediğini, otomatın kabul olmayan bir durumda kaldığını söyledi; doğrusu boş dizginin kabul edildiğidir. $q_0$ kabul durumu değildir, ama girdi okumadan $\varepsilon, \varepsilon \to \varepsilon$ ile $q_1$'e, oradan da yığında yalnız $\$$ olduğu için $\varepsilon, \$ \to \$$ ile $q_2$'ye geçilebilir. $w = \varepsilon$ için $ww^R = \varepsilon$ dilde olduğundan bu doğru davranıştır. Bu durum python ile yazılan küçük bir PDA benzetiminde de doğrulandı.

### 9.1 Kabul örneği: $abba$

$a$ okunur ve yığına konur; $b$ okunur ve yığına konur. Sonra ortanın burası olduğu tahmin edilir. $b$ okununca yığındaki $b$, $a$ okununca yığındaki $a$ atılır. Yığında yalnız $\$$ kalır; $\varepsilon, \$ \to \$$ geçişiyle kabul durumu $q_2$'ye gidilir.

### 9.2 Ret örneği: $abbb$

$a$ okunur, yığına $a$ konur; $b$ okunur, yığına $b$ konur. Orta tahmin edilir. Bir sonraki $b$ okununca yığındaki $b$ atılır. Okuma kafası son $b$'nin üzerine geldiğinde bir $b$ okumak için yığının tepesinde $b$ olması gerekir; oysa tepede $a$ vardır. Kural çalışmaz, hesaplama durur (halts) ve son $b$ tüketilemez. Girdi tüketilmediği için dizgi kabul edilmez.

Ancak bu belirlenimci olmayan bir makinedir ve aynı dizgi üzerinde başka hesaplamalar da vardır. Örneğin orta tahmin edicisi hiç kullanılmadan bütün semboller yığına yazılabilir ve girdinin sonuna varılır. Birden fazla hesaplama vardır, ama hiçbiri bu dizgiyi kabul etmez; bu yüzden dizgi makinenin dilinde değildir. En az bir hesaplama dizgiyi kabul etseydi makine dizgiyi kabul ediyor, dizgi dilde denirdi.

### 9.3 Hesaplama ağacı

Bir dizgi için hangi hesaplamaların olduğunu görmenin bir yolu hesaplama ağacı (computation tree) çizmektir (ekrandan, 01:30:00 ve 01:35:00). Hoca ağacı çizerken önce bir adımı unuttuğunu fark edip baştan aldı: zaman 0'da $q_0$'dayız, ama boş geçiş olduğu için $q_1$ de etkindir.

1. Zaman 0: $(q_0, \$)$ ve boş geçiş yüzünden $(q_1, \$)$ etkin.
2. $a$ okunur: $q_0$, $a$'yı yığına yazar: $(q_0, a\$)$. $q_1$ de $a$ okuyabilir ama bunun için yığının tepesinde $a$ olmalıdır; yoktur, bu kopya "ölür". Boş geçiş $q_0$'ı yeniden kopyalar: $(q_1, a\$)$. Makine kendini çoğaltırken yığınını da kopyalar.
3. $b$ okunur: $q_0$ $b$'yi yazar: $(q_0, ba\$)$, kopyası $(q_1, ba\$)$. Eski $(q_1, a\$)$ $b$ okuyamaz, durur.
4. İkinci $b$ okunur: $q_0$ yazar: $(q_0, bba\$)$, kopyası $(q_1, bba\$)$. $(q_1, ba\$)$ ise $b, b \to \varepsilon$ ile $b$'yi çıkarır: $(q_1, a\$)$. Bu noktada üç etkin makine vardır: bir $q_0$ ve iki $q_1$.
5. Son $b$ okunur: $(q_1, a\$)$ için uygun geçiş yoktur, durur. $(q_1, bba\$)$ bir $b$ çıkarır: $(q_1, ba\$)$. $(q_0, bba\$)$ $b$'yi yazar: $(q_0, bbba\$)$ ve hemen kopyalanır: $(q_1, bbba\$)$.

Bütün girdi tüketildiğinde üç etkin hesaplama kalır ($(q_1, ba\$)$, $(q_0, bbba\$)$, $(q_1, bbba\$)$), ama hiçbiri kabul durumu $q_2$'de değildir. Dizgi reddedilir. Dallardan herhangi biri kabul durumunda bitseydi dizgi kabul edilmiş olurdu.

## 10. Kısa Gösterim ve Eşit Sayıda $a$ ile $b$

### 10.1 Dizgi çıkarıp dizgi ekleme

Yazmayı hızlandırmak için tek bir sembol yerine dizgiler çıkarılıp eklenebilir. Örnek (ekrandan, 01:40:00): $q_1 \xrightarrow{a,\ eb \to cdf} q_2$ geçişinde yığın tepeden aşağıya $e, b, h, e, \$$ iken $e$ ve $b$ çıkarılır, $cdf$ eklenir; yığın $c, d, f, h, e, \$$ olur ($c$ en üstte).

Bu bir kısa gösterimdir. Aslında bu sonuca götüren bir dizi çıkarma ve ekleme adımı vardır: önce $e$, sonra $b$ çıkarılır; sonra $f$, $d$ ve $c$ sırayla eklenir.

### 10.2 Eşit sayıda $a$ ve $b$

Sonraki örnek $L(M) = \{w \in \{a, b\}^* : n_a(w) = n_b(w)\}$ dilidir; $a$ ve $b$ sayıları aynı olmalıdır. $w$, $\{a,b\}^*$'dan geldiği için boş dizgi de kabul edilmelidir. $q_1$'deyken boş geçiş yüzünden kabul durumuna da geçilebilir; başta $q_1$ ve $q_2$ birlikte etkindir. Makinede altı geçiş vardır. Burada yığın sembolleri girdi sembolleriyle aynı değildir: girdi $a$ ve $b$, yığın sembolleri $0$ ve $1$'dir. Yığın sembollerinin girdi sembolleriyle aynı olması gerekmez.

Hocanın anlattığı algoritma şudur: her okunan $a$ için yığına $0$ eklenir; her $b$ için bir $0$ çıkarılır, $0$ yoksa başka bir şey yapılır. Daha açık yazılırsa:

- $a$ okununca: yığın boşsa (tepede $\$$) $0$ eklenir; tepede $0$ varsa bir $0$ daha eklenir; tepede $1$ varsa $1$ çıkarılır.
- $b$ okununca: yığın boşsa $1$ eklenir; tepede $1$ varsa bir $1$ daha eklenir; tepede $0$ varsa $0$ çıkarılır.

Buna karşılık gelen altı döngü geçişi $q_1$ üzerindedir: $a, \$ \to 0\$$; $a, 0 \to 00$; $a, 1 \to \varepsilon$; $b, \$ \to 1\$$; $b, 1 \to 11$; $b, 0 \to \varepsilon$. Kabul için $q_1 \xrightarrow{\varepsilon,\ \$ \to \$} q_2$ kullanılır. <!-- BELİRSİZ: bu slaydın karesi yok; geçişler hocanın sözlü algoritmasından kuruldu, slayttaki yazım farklı olabilir. --> Bu geçişlerle kurulan makinenin, uzunluğu 6'ya kadar bütün dizgilerde tam olarak $a$ ve $b$ sayısı eşit olanları kabul ettiği python ile denendi.

## 11. PDA'nın Biçimsel Tanımı ve Anlık Betimleme

### 11.1 Geçiş fonksiyonu

PDA matematiksel olarak yazılmak istenir. Geçiş fonksiyonunun değeri bir kümedir, çünkü makine belirlenimci değildir (ekrandan, 01:45:00):

$$\delta(q_1, a, w_1) = \{(q_2, w_2)\}$$

$q_1$ durumunda $a$ okunup $w_1$ çıkarıldığında birden çok seçenek olabilir: $q_2$'ye gidip $w_2$ eklemenin yanında $q_3$'e gidip $w_3$ eklemek de mümkünse

$$\delta(q_1, a, w_1) = \{(q_2, w_2), (q_3, w_3)\}$$

yazılır.

### 11.2 Biçimsel tanım

Geri kalanı daha önce görülenlere çok benzer. PDA şu yedili ile tanımlanır:

$$M = (Q, \Sigma, \Gamma, \delta, q_0, z, F)$$

- $Q$: bütün durumların kümesi.
- $\Sigma$: girdi alfabesi.
- $\Gamma$: yığın alfabesi.
- $\delta$: geçiş fonksiyonu.
- $q_0$: başlangıç durumu.
- $z$: yığın başlangıç sembolü.
- $F$: kabul durumları kümesi.

### 11.3 Anlık betimleme

Anlık betimleme (instantaneous description) bir anı betimler, o anın resmini çizer: durum, okunmamış girdi ve yığın içeriği. $(q, u, s)$ biçiminde yazılır. $a^nb^n$ örneğinde ilk üç $a$ okunmuş, üç $b$ henüz okunmamışsa okunmamış girdi $bbb$'dir, durum $q_1$'dir ve yığın $aaa\$$'dır: $(q_1, bbb, aaa\$)$. Her an için bütün durumu çizmek zor olacağından bu kısa gösterim kullanılır.

Sonra bir $b$ okunur, okunmamış girdi $bb$ olur ve bir $a$ çıkarılır. Zaman 4'teki betimlemeden zaman 5'teki betimlemeye bir hareket vardır:

$$(q_1, bbb, aaa\$) \succ (q_2, bb, aa\$)$$

Bütün hesaplama yolu da bu anlarla yazılabilir (ekrandan, 01:50:00):

$$(q_0, aaabbb, \$) \succ (q_1, aaabbb, \$) \succ (q_1, aabbb, a\$) \succ (q_1, abbb, aa\$) \succ (q_1, bbb, aaa\$)$$
$$\succ (q_2, bb, aa\$) \succ (q_2, b, a\$) \succ (q_2, \varepsilon, \$) \succ (q_3, \varepsilon, \$)$$

Bunun tamamını yazmak yerine $\succ^*$ kullanılır: bir anlık betimlemeden bir hesaplamayla başka bir anlık betimlemeye varılabildiğini gösterir: $(q_0, aaabbb, \$) \succ^* (q_3, \varepsilon, \$)$.

### 11.4 Dilin tanımı

PDA'nın dili şöyle yazılabilir:

$$L(M) = \{w : (q_0, w, z) \succ^* (q_f, \varepsilon, s),\ q_f \in F,\ s \in \Gamma^*\}$$

Başlangıçta $q_0$'dayız, girdiden henüz bir şey okunmamıştır ($w$'nin tamamı okunmamış girdidir) ve yığında yalnız özel sembol vardır. Bir hesaplamadan sonra bir kabul durumunda, okunmamış girdi kalmadan bitiliyorsa $w$ kabul edilir. Yığının içeriği yine önemli değildir.

$a^nb^n$ örneğinde girdi $a^nb^n$ biçimindeyse $(q_0, a^nb^n, \$) \succ^* (q_3, \varepsilon, \$)$ olur; bu yüzden $a^nb^n$ dizgileri $L(M)$'dedir.

> **Ders sonrası not:** Hoca bu sonucu söylerken "$n$ sıfırdan büyük" dedi; slayttaki dil tanımında $n \ge 0$ vardır ve boş dizgi de ($q_0$ kabul durumu olduğu için) kabul edilir.

## 12. Bağlamdan Bağımsız Gramerler ile PDA'ların Denkliği

### 12.1 Teorem ve ispatın yapısı

Bağlamdan bağımsız diller kümesi, PDA'ların kabul ettiği diller kümesine eşittir. Bunu ispatlamak için iki şey ispatlanmalıdır:

1. Bağlamdan bağımsız diller kümesi, PDA'ların kabul ettiği diller kümesinin alt kümesidir. Bunun için herhangi bir bağlamdan bağımsız gramerin bir PDA'ya çevrilebildiği gösterilmelidir.
2. PDA'ların kabul ettiği diller kümesi, bağlamdan bağımsız diller kümesinin alt kümesidir. Bunun için herhangi bir PDA'nın denk bir gramere çevrilebildiği gösterilmelidir.

İki dönüşümde ortak olan şart, dillerin aynı olmasıdır: gramerin ürettiği dil makinenin kabul ettiği dile eşit olmalıdır.

### 12.2 Gramerden PDA'ya dönüşüm

Dönüşüm yöntemi (ekrandan, 02:00:00):

- Gramerdeki her $A \to w$ üretimi için ($w$ semboller dizgisi) orta durumdaki döngüye $\varepsilon, A \to w$ geçişi eklenir.
- Her uç sembol $a$ için döngüye $a, a \to \varepsilon$ geçişi eklenir.
- Başlangıç durumu $q_0$'dan $q_1$'e $\varepsilon, \varepsilon \to S$ geçişi vardır: bir şey okumadan ya da çıkarmadan başlangıç değişkeni yığına konur.
- $q_1$'den kabul durumu $q_2$'ye $\varepsilon, \$ \to \$$ geçişi vardır: bütün hesaplama bitince yığın boş olmalı, yalnız özel sembol kalmalıdır.

Makine çok basittir, yalnız üç durumu vardır. Üretimlere karşılık gelen geçişler yerine koymayı yapar. Gramerdeki $A \to w$ kuralı "$A$ görürsen yerine $w$ yazabilirsin" demektir; bu geçiş yığında $A$'yı çıkarıp yerine $w$ yazarak aynı değişikliği yığında yapar. Uç semboller ise uç sembol oldukları için görüldüklerinde çıkarılır. Sonunda her şeyin çıkarılmış, yığında yalnız $\$$ kalmış olması istenir; öyleyse dizgi kabul edilir.

### 12.3 Örnek

Gramer dört kurallıdır: $S \to aSTb$, $S \to b$, $T \to Ta$, $T \to \varepsilon$. Bu dört kural için girdi okumayan dört geçiş eklenir: $\varepsilon, S \to aSTb$; $\varepsilon, S \to b$; $\varepsilon, T \to Ta$; $\varepsilon, T \to \varepsilon$. Uç semboller $a$ ve $b$ olduğu için $a, a \to \varepsilon$ ve $b, b \to \varepsilon$ eklenir. PDA bu kadardır (ekrandan, 02:10:00).

### 12.4 Neden çalışır? En soldan türetme

Gramerin ürettiği her ara biçim iki parçaya ayrılabilir: birinci parça makinede taranmış (okunmuş) sembollerdir, ikinci parça yığının içeriğidir; yığın içeriği bir bakıma henüz taranmamış kısımdır.

En soldan türetmede (leftmost derivation) bir ara biçim $xAy$ şeklindedir: $x$ zaten üretilmiş uç sembollerdir (içinde değişken yoktur), $A$ en soldaki değişkendir, $y$ kalan değişken ve uç sembollerdir. $A \to \sigma_i \cdots \sigma_j B z$ üretimi uygulanınca (önce uç semboller, sonra bir değişken, sonra başka değişken ve uç semboller) şu elde edilir (ekrandan, 02:05:00):

$$xAy \Rightarrow x\sigma_i \cdots \sigma_j Bzy$$

PDA'da her zaman $q_1$'deyiz. Yığında $Ay\$$ varken $\varepsilon, A \to \sigma_i \cdots \sigma_j Bz$ geçişi $A$'nın yerine sağ tarafı koyar. Yani her uygulanan üretim, uygulanan bir geçişe karşılık gelir. Ardından tepedeki uç semboller $\sigma_i, \dots, \sigma_j$ girdiden okunarak yığından atılır ve sıra bir sonraki değişkene, $B$'ye gelir.

### 12.5 $abab$ için paralel yürütme

Türetme ve PDA hesaplaması yan yana yürütüldü:

1. Başta $q_0$'dan $q_1$'e geçilip yığına $S$ konur.
2. Gramerde $S \to aSTb$ kullanılır; yığında $S$ yerine $aSTb$ konur.
3. Bir uç sembol okunur: türetmede bir şey yapılmaz, PDA'da yığındaki $a$ atılır. Yığının tepesinde $S$ kalır; türetmede de buna karşılık gelen değişken vardır.
4. En soldan türetme yapıldığı için önce en soldaki değişken, $S$, işlenir ve $S \to b$ uygulanır: $S \Rightarrow aSTb \Rightarrow abTb$. PDA'da $S$ yerine $b$ konur, sonra girdiden $b$ okunup atılır (ekrandan, 02:10:00).
5. $T \to Ta$ ile $T$, $Ta$ ile değiştirilir: $abTab$.
6. Sonunda $T \to \varepsilon$ ile $T$'den kurtulunur: $abab$. Kalan $a$ ve $b$ girdiden okunarak atılır, yığında $\$$ kalınca $q_2$'ye geçilir.

Hoca bazı adımları atlamış olabileceğini söyledi, ama karşılık açıktır: her türetme adımı hesaplamanın bir parçasına karşılık gelir. Genel olarak şu gösterilebilir:

$$G \text{ grameri } w \text{'yi üretir} \iff M, w \text{'yi kabul eder.}$$

Bu, ispatın birinci yönüdür. PDA'lar bağlamdan bağımsız gramerlere de çevrilebilir; bu dönüşüm bir sonraki derste görülecektir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:26:11; gramer ekrandan, 00:25:00): $A \to B$ yerine konduktan sonra elde edilen $S \to aA \mid aB$, $A \to a$, $B \to A \mid B$, $B \to bb$ gramerinde hâlâ birim üretim var mı?

**Çözüm (derste verildi):** Evet. $B \to B$ birim üretimdir ama $X \to X$ biçiminde olduğu için doğrudan atılır. $B \to A$ de birim üretimdir; yerine konunca $S \to aA \mid aB \mid aA$ olur, tekrar eden seçenek atılır. Son gramer $S \to aA \mid aB$, $A \to a$, $B \to bb$'dir.

**Soru 2** (derste sözlü, 00:28:34): $S \to aSb \mid \varepsilon \mid A$, $A \to aA$ gibi bir gramerde ne gereksiz olabilir?

**Çözüm (derste verildi):** $A$ hiç sonlanmaz; $A \to aA$ sonsuza kadar yeni bir $A$ üretir. Bu yüzden $S \to A$ ve $A \to aA$ gereksizdir.

**Soru 3** (ekrandan, 00:30:00): $S \to A$, $A \to aA$, $A \to \varepsilon$, $B \to bA$ gramerinde gereksiz değişken hangisidir?

**Çözüm (derste verildi):** $A$ sonlanır, ama $S$'den başlanınca $B$'ye hiç ulaşılamaz. $B$ (ve $B \to bA$) gereksizdir.

**Soru 4** (ekrandan, 00:35:00 ve 00:40:00): $S \to aS \mid A \mid C$, $A \to a$, $B \to aa$, $C \to aCb$ gramerindeki gereksiz değişkenleri algoritmayla kaldırın.

**Çözüm (derste verildi):** Birinci adımda uç sembol üretebilen değişkenler $\{A, B\}$ bulunur ($S$ başlangıç olarak tutulur); $C$ kullanan $S \to C$ ve $C \to aCb$ atılır. İkinci adımda bağımlılık çizgesinde $S \to S$ ve $S \to A$ okları vardır, $B$ erişilemez. Sonuç: $S \to aS \mid A$, $A \to a$.

**Soru 5** (ekrandan, 00:45:00): $S \to ABa$, $A \to aab$, $B \to Ac$ gramerini Chomsky normal biçimine çevirin.

**Çözüm (derste verildi):** $T_a, T_b, T_c$ eklenip uç semboller değiştirilir: $S \to ABT_a$, $A \to T_aT_aT_b$, $B \to AT_c$. Uzun kurallar ara değişkenlerle bölünür: $S \to AV_1$, $V_1 \to BT_a$, $A \to T_aV_2$, $V_2 \to T_aT_b$, $B \to AT_c$, $T_a \to a$, $T_b \to b$, $T_c \to c$.

**Soru 6** (ekrandan, 00:55:00): $S \to abSb$, $S \to aa$ gramerini Greibach normal biçimine çevirin.

**Çözüm (derste verildi):** İlk sembol dışındaki uç semboller yeni değişkenlerle değiştirilir: $S \to aT_bST_b$, $S \to aT_a$, $T_a \to a$, $T_b \to b$.

**Soru 7** (ekrandan, 01:15:00): Bölüm 8'deki $a^nb^n$ PDA'sı $aab$ dizgisini kabul eder mi?

**Çözüm (derste verildi):** Hayır. İki $a$ yığına yazılır, $b$ ile biri çıkarılır; girdi biter ama tepede $a$ kaldığı için $\varepsilon, \$ \to \$$ geçişi çalışmaz ve otomat $q_2$'de, kabul olmayan bir durumda kalır.

**Soru 8** (ekrandan, 01:20:00 ve 01:35:00): $ww^R$ PDA'sı $abbb$ dizgisini kabul eder mi? Hesaplama ağacını çizin.

**Çözüm (derste verildi):** Hayır. Ağaç bölüm 9.3'teki gibidir; girdi bitince etkin hesaplamalar $(q_1, ba\$)$, $(q_0, bbba\$)$ ve $(q_1, bbba\$)$'dır, hiçbiri $q_2$'de değildir. Orta tahmininin daha erken yapıldığı dallar ise girdiyi tüketemeden durur.

**Soru 9** (ekrandan, 02:10:00): $S \to aSTb \mid b$, $T \to Ta \mid \varepsilon$ grameri için PDA kurun ve $abab$'ın kabul edildiğini gösterin.

**Çözüm (derste verildi):** Geçişler $\varepsilon, S \to aSTb$; $\varepsilon, S \to b$; $\varepsilon, T \to Ta$; $\varepsilon, T \to \varepsilon$; $a, a \to \varepsilon$; $b, b \to \varepsilon$; ayrıca $\varepsilon, \varepsilon \to S$ ve $\varepsilon, \$ \to \$$. Türetme $S \Rightarrow aSTb \Rightarrow abTb \Rightarrow abTab \Rightarrow abab$ ile paralel olarak yığın $S\$$, $aSTb\$$, $STb\$$, $bTb\$$, $Tb\$$, $Tab\$$, $ab\$$, $b\$$, $\$$ olur ve $q_2$'de kabul edilir (ara yığın durumları eklendi; python benzetimiyle kabul doğrulandı).

## Dersin Toparlaması

Dersin ilk yarısında bağlamdan bağımsız gramerler sadeleştirildi. Bütün sadeleştirmelerin temeli yerine koymadır: bir kuralın işi, onu kullanan kurallara yeni seçenek olarak taşınır ve kural silinir. Bu yolla boş üretimler ve birim üretimler kaldırılır; gereksiz değişkenler ise iki adımlı bir algoritmayla (uç sembol üretebilenler ve bağımlılık çizgesiyle erişilebilenler) bulunur. Temizlenen gramer Chomsky normal biçimine (yalnız $A \to BC$ ve $A \to a$) ya da Greibach normal biçimine (yalnız $A \to aV_1 \cdots V_k$) çevrilebilir; bu biçimler ayrıştırma ve teorem ispatı için kullanışlıdır.

İkinci yarıda yığıtlı otomatlar tanıtıldı. PDA, sonlu otomata bir yığın ekler; geçişleri girdi okuma, yığından çıkarma ve yığına ekleme bileşenlerinden oluşur ve makine belirlenimci değildir. $a^nb^n$, $ww^R$ ve eşit sayıda $a$-$b$ dilleri için PDA'lar, hesaplama ağacı, biçimsel tanım ve anlık betimleme görüldü. Ders, bağlamdan bağımsız gramerler ile PDA'ların denk olduğu teoreminin ilk yönüyle, yani her gramerin üç durumlu bir PDA'ya çevrilmesiyle bitti. Bir sonraki derste ters yön, PDA'dan bağlamdan bağımsız gramere dönüşüm işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
