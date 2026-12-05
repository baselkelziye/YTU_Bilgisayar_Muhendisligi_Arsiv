# Ders 2 Genişletilmiş Notu: Sonlu Otomatların Dili, Düzenli Diller ve Deterministik Olmayan Sonlu Otomatlar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. DFA Tekrarı ve Genişletilmiş Geçiş Fonksiyonu
- 2. Bir Otomatın Dili
- 3. Slayttaki DFA Örnekleri
- 4. Düzenli Diller ve Düzenli Olmayan Diller
- 5. Sonlu Otomatlar Nerede Kullanılır, Ders Nereye Gidiyor
- 6. Deterministik ve Deterministik Olmayan Makineler
- 7. NFA'nın Biçimsel Tanımı
- 8. NFA'da Kabul: Hesaplama Ağacı
- 9. Epsilon Geçişleri
- 10. NFA'ların Kolaylığı ve Makine Denkliği
- 11. NFA ve DFA'nın Gücü Aynıdır
- 12. Tahtada NFA Tasarımı
- Örnek Sorular

## 1. DFA Tekrarı ve Genişletilmiş Geçiş Fonksiyonu

Ders büyük ölçüde İngilizce anlatıldı; yer yer Türkçe açıklamalar yapıldı. Kayıt, sınıftan Zoom ile canlı yayındır; ekranda önce önceki haftanın slaytları (Week II, Finite Automata), sonra yeni slayt dosyası (Languages and Finite Automata) ve bir çevrimiçi beyaz tahta kullanıldı.

Önce önceki haftada görülenler hatırlatıldı: dil, alfabe, sembol, dizenin uzunluğu ve sonlu otomat. **Deterministik sonlu otomat** (DFA) bilgisayara benzeyen çok basit bir makinedir, ama belleği sınırlıdır ve her adımda yalnız bir sembol işler. Beş bileşenle tanımlanır: durumlar, alfabe, geçişler, başlangıç durumu ve kabul durumları.

### 1.1 Genişletilmiş geçiş fonksiyonu

Tek adımlık geçiş fonksiyonu $\delta$ bir durum ve bir sembol alır. **Genişletilmiş geçiş fonksiyonu** (extended transition function) ise bir durum ve bir dize alır (ekrandan, 00:10:00):

$$\delta^*: Q \times \Sigma^* \to Q, \qquad \delta^*(q, w) = q'$$

$\delta^*(q, w)$, $q$ durumundan başlayıp $w$ dizesinin tamamı okunduktan sonra varılan durumu verir. Slayttaki makine şöyledir:

- Ana yol: $q_0 \xrightarrow{a} q_1 \xrightarrow{b} q_2 \xrightarrow{b} q_3 \xrightarrow{a} q_4$; $q_4$ kabul durumu.
- Yoldan sapan geçişler: $q_0 \xrightarrow{b} q_5$, $q_1 \xrightarrow{a} q_5$, $q_2 \xrightarrow{a} q_5$, $q_3 \xrightarrow{b} q_5$, $q_4 \xrightarrow{a,b} q_5$.
- $q_5$, $a$ ve $b$ ile kendine döner (tuzak durum).

Örnek: $\delta^*(q_0, ab) = q_2$. $q_0$'da $a$ okunur, $q_1$'e geçilir; $b$ okunur, $q_2$'ye geçilir. Hoca daha uzun bir dizeyle de aynı işlemi yaptı ve dizenin tuzak durum $q_5$'te bittiğini gösterdi. <!-- BELİRSİZ: bu ikinci dize altyazıda "ABBBAA" diye geçiyor, karede görünmüyor; abbbaa için sonuç q5'tir. -->

Hoca $\delta^*$'ı bir **geçişler yürüyüşü** (walk of transitions) olarak da anlattı: $w = \sigma_1 \sigma_2 \cdots \sigma_k$ okunurken durumdan duruma gidilir ve yol üzerindeki durumlar tekrar edebilir.

## 2. Bir Otomatın Dili

Bir sonlu otomat bazı dizeleri kabul eder, bazılarını reddeder. Kabul ettiği bütün dizelerin kümesine **makinenin dili** denir ve $L(M)$ ile gösterilir:

$$L(M) = \{ w \in \Sigma^* : \delta^*(q_0, w) \in F \}$$

$\delta^*(q_0, w) = q'$ olsun. $q' \in F$ ise $w$ kabul edilir; $q'$ kabul durumu değilse $w$ reddedilir.

### 2.1 Tahtadaki örnek: en az bir 0 içeren dizeler

Hoca beyaz tahtaya iki durumlu bir makine çizdi (ekrandan, 00:20:00):

- Başlangıç durumu $a$: 1 ile kendine döner, 0 ile $b$'ye gider.
- $b$ kabul durumudur ve 0, 1 ile kendine döner.

Hoca öğrencilere makinenin neyi kabul ettiğini sordu. Dizenin 0 ile başlaması gerekmez: 1001 kabul edilir, çünkü baştaki 1 ile $a$'da kalınır, ilk 0 ile $b$'ye geçilir ve $b$'den çıkılmaz. 0 kabul edilir, 1 reddedilir. Sonuç:

$$L(M) = \{ w : w \text{ en az bir } 0 \text{ içerir} \}$$

Bu makine deterministiktir: aynı girdi her zaman aynı sonucu verir, sürpriz yoktur.

### 2.2 Özel diller

Slayttaki üç küçük makine şunu gösterir:

- Başlangıç durumu $a$ ve $b$ okur, ama hiç kabul durumu yoktur. Makine hiçbir şeyi kabul etmez: $L = \emptyset$.
- Tek durum hem başlangıç hem kabul durumudur ve $a, b$ ile kendine döner. Boş dize dahil bütün dizeler kabul edilir: $L = \Sigma^*$. $\Sigma^*$, alfabedeki sembollerle üretilebilecek bütün dizelerin kümesidir.
- Başlangıç durumu $q_0$ kabul eder, her sembolle kabul etmeyen $q_1$'e gidilir ve $q_1$'den çıkılmaz. Yalnız boş dize kabul edilir: $L = \{\varepsilon\}$. Örneğin $aa$ okunursa ilk $a$ ile $q_1$'e gelinir, ikinci $a$ ile $q_1$'de kalınır, $aa$ reddedilir.

Hoca slaytta boş dizenin $\lambda$ ile gösterildiğini, $\varepsilon$ ile göstermenin daha iyi olduğunu söyledi. Ayrıca slayttaki bir durum adının yanlış yazıldığını, $q_1$ olması gerektiğini belirtti.

## 3. Slayttaki DFA Örnekleri

### 3.1 ab önekiyle başlayan dizeler

$\Sigma = \{a, b\}$ ve $L(M) = \{ \text{ab önekiyle başlayan bütün dizeler} \}$ (ekrandan, 00:25:00):

- $q_0 \xrightarrow{a} q_1$, $q_0 \xrightarrow{b} q_3$.
- $q_1 \xrightarrow{b} q_2$, $q_1 \xrightarrow{a} q_3$.
- $q_2$ kabul durumu, $a, b$ ile kendine döner.
- $q_3$ tuzak durum, $a, b$ ile kendine döner.

$q_3$'e bir kez düşülünce $q_2$'ye ulaşmanın yolu yoktur. Bu yüzden $q_2$'ye ancak ve ancak dizenin öneki $ab$ ise gelinir. Boş dize reddedilir, çünkü $q_0$ kabul durumu değildir.

### 3.2 İnternetten alınmış bir örnek: 001 içeren dizeler

Hoca, durumları 0, 00, 001 gibi alfabe sembolleriyle adlandırılmış bir örnek gösterdi ve bunun kafa karıştırabileceğini, durumlara alfabeden farklı harfler vermenin daha iyi olduğunu söyledi. Makine 001 içeren ikili dizeleri kabul eder: 001, 01001, 1000…001 gibi; 001'den sonra istenen sayıda 0 ve 1 gelebilir.

### 3.3 Tümleyen: 001 içermeyen dizeler

Ardından "001 içermeyen ikili dizeler" için makine soruldu. Çözüm, 001 içerenleri kabul eden DFA'dan başlamaktır: **kabul durumları kabul etmeyen, kabul etmeyen durumlar kabul eden yapılır.** Yeni makinede üç kabul durumu vardır.

Hoca önce "başlangıç durumunu da değiştiriyoruz" anlamına gelen bir ifade kullandı. Bir öğrenci uyarınca düzeltti: başlangıç durumu değişmez, yalnız kabul durumları yer değiştirir. Bir makinede tek bir başlangıç durumu olabilir, ama birden fazla kabul durumu olabilir.

> **Ek bilgi (derste anlatılmadı):** Bu yer değiştirme yöntemi yalnız her durumdan her sembol için geçişi tanımlı olan bir DFA'da doğru sonuç verir. Eksik geçişli bir NFA'da kabul ve ret durumlarını değiştirmek genelde tümleyen dili vermez. Bu yüzden önce makine tam bir DFA'ya çevrilir.

### 3.4 a ile başlayıp a ile biten dizeler

$L(M) = \{ awa : w \in \{a,b\}^* \}$ (ekrandan, 00:35:00):

- $q_0 \xrightarrow{a} q_2$, $q_0 \xrightarrow{b} q_4$.
- $q_2$ $b$ ile kendine döner, $a$ ile $q_3$'e gider.
- $q_3$ kabul durumudur; $a$ ile kendine döner, $b$ ile $q_2$'ye döner.
- $q_4$ tuzak durum, $a, b$ ile kendine döner.

İlk sembol $b$ ise kabul durumuna asla gelinemez; bu yüzden ilk sembol $a$ olmalıdır. Kabul durumuna yalnız $a$ okunarak girilir; bu yüzden son sembol de $a$ olmalıdır. Arada istenen sayıda $a$ ve $b$ bulunabilir. Örnek olarak $aba$ kabul edilir.

## 4. Düzenli Diller ve Düzenli Olmayan Diller

Önceki haftadan gelen tanım: bir dili kabul eden bir deterministik sonlu otomat tasarlanabiliyorsa o dile **düzenli dil** (regular language) denir.

Slaytta düzenli olmayan iki dil gösterildi (ekrandan, 00:40:00):

$$L = \{ a^n b^n : n \ge 0 \}$$

$$ADDITION = \{ x + y = z : x = 1^n,\ y = 1^m,\ z = 1^k,\ n + m = k \}$$

Slaytta "Bu dilleri kabul eden bir DFA yoktur" yazar. $a^n b^n$'de sorun $n$'dir: kaç tane $a$ okunduğunu saklayacak bellek yoktur. Bu yüzden kimse bu dili kabul eden bir otomat tasarlayamaz.

**Soru:** Düzenli olmayan dile bir örnek daha verilebilir mi? **Cevap:** Örneğin araya bir $c$ konmuş $a^n c b^n$. Hafızada bir şey tutmayı gerektiren diller düzenli değildir. Bunlar için yardımcı bellek olarak yığıt (stack) kullanan **yığıtlı otomatlar** (pushdown automata) birkaç hafta sonra görülecek.

## 5. Sonlu Otomatlar Nerede Kullanılır, Ders Nereye Gidiyor

Hoca bu kısmı Türkçe anlattı:

- Günümüz derleyicilerinin temeli bu modellere dayanır. Lex sözcük çözümlemesi (lexical analysis) yapar; Yacc da bir Unix aracıdır ve yazılan kodun doğruluğunu denetleyen kısmın temelinde bu modeller vardır.
- Eskiden asansörler gibi basit cihazlarda kullanılırdı; bellekli kartlar ucuzladığı için artık pek kullanılmıyor.
- Bu modeller ortaya çıktığında bilgisayar yoktu; bunlar bilgisayarın teorik temelleridir.

Dersin sırası: deterministik sonlu otomat, deterministik olmayan sonlu otomat, ardından bir üst seviye olan yığıtlı otomat, en üstte **Turing makinesi**. Turing makinesinin belleği vardır; o gün için soyut, ilkel bir makineydi, bugün donanımla gerçeklenmiş örnekleri bulunabilir.

> **Hocanın vurgusu:** Turing'in kuramının gücü şuradadır: var olan bütün algoritmaların teorik olarak bir Turing makinesinde gerçeklenebileceği gösterilmiştir.

Hoca otomat çizmeye çalışmanın algoritmik ve analitik düşünme yeteneğini geliştirdiğini söyledi ve kitabın bölüm sonundaki sorulara bakılmasını önerdi.

## 6. Deterministik ve Deterministik Olmayan Makineler

Buradan sonra yeni slayt dosyasına geçildi. Hoca öğrencilere "deterministic" kelimesinin Türkçesini sordu; "kararlı" karşılığının en uygunu olduğu söylendi.

**Deterministik** makinede:

- Aynı girdi her zaman aynı çıktıyı verir.
- Mevcut durum ve girdi sembolü verildiğinde sonraki durum tektir.
- Sürpriz, seçim ve rastgelelik yoktur; tasarlaması basittir.
- Her durumdan, alfabedeki sembol sayısı kadar geçiş çıkar.

**Deterministik olmayan** makinede (beyaz tahtada yazılan notlar, ekrandan, 00:45:00):

- Birden fazla sonraki durum olabilir.
- Sonraki durum "rastgele seçilebilir" gibi düşünülebilir; hoca bunu daha sonra "bütün sonraki durumlar paralel izlenir" diye netleştirdi.

Hoca tahtada bir örnek çizdi: $A$ durumu 0 ile $A$'da kalabilir ya da 0 ile başka bir duruma gidebilir; 1 ile iki farklı duruma gidebilir; ayrıca bir $\varepsilon$ okuyla, hiç girdi okumadan $E$ durumuna geçebilir. <!-- BELİRSİZ: bu ilk tahta çiziminin bütün okları altyazıdan çıkmıyor, karesi yok. --> **$\varepsilon$** boş semboldür; $\varepsilon$ geçişi, girdi almadan başka bir duruma geçmek demektir.

Hoca Türkçe tekrar etti: deterministik makine her dize için aynı şeyi üretir; deterministik olmayan makine aynı girdi için farklı yerlere gidebilir. Bunun neden gerektiği sorusunun cevabı ilerideki örneklerde görülecek: her durumu çizmek zorunda olunmadığı ve $\varepsilon$ ile başka bir duruma doğrudan atlanabildiği için çizim daha kolaydır.

## 7. NFA'nın Biçimsel Tanımı

Slayttaki tanım (ekrandan, 00:50:00):

$$M = (Q, \Sigma, \delta, q_0, F)$$

- $Q$: durumlar kümesi, ör. $\{q_0, q_1, q_2\}$.
- $\Sigma$: girdi alfabesi, ör. $\{a, b\}$; $\varepsilon \notin \Sigma$.
- $\delta$: geçiş fonksiyonu, $Q \times \Sigma \to 2^Q$.
- $q_0$: başlangıç durumu.
- $F$: kabul durumları.

$Q$, $\Sigma$, $q_0$ ve $F$ DFA ile aynıdır. **Tek fark geçiş fonksiyonundadır.** DFA'da $\delta: Q \times \Sigma \to Q$; bir durumda bir sembol okunur ve tek bir sonraki duruma gidilir. NFA'da değer kümesi $2^Q$'dur. $2^Q$, durumların bütün alt kümelerinin kümesidir, çünkü NFA bir durum ve bir sembolle (ya da boş sembolle) herhangi bir durum kümesine gidebilir.

Hoca bunu iki durumlu bir makineyle somutlaştırdı: durumlar $A$ ve $B$ ise bir geçişin sonucu $\emptyset$, $\{A\}$, $\{B\}$ ya da $\{A, B\}$ olabilir; alt küme sayısı $2^2 = 4$'tür. DFA'da $A$ 0 ile yalnız $A$'ya ya da yalnız $B$'ye gider; NFA'da aynı girdiyle hem $A$'ya hem $B$'ye gidebilir. Hiçbir yere gidilmiyorsa sonuç boş kümedir.

> **Ders sonrası not:** Slayttaki $\delta: Q \times \Sigma \to 2^Q$ yazımı $\varepsilon$ geçişlerini kapsamaz. $\varepsilon$ geçişli NFA'larda geçiş fonksiyonu büyük olasılıkla $\delta: Q \times (\Sigma \cup \{\varepsilon\}) \to 2^Q$ biçiminde yazılmalıdır; derste de $\varepsilon$ geçişleri bu anlamda kullanıldı.

## 8. NFA'da Kabul: Hesaplama Ağacı

### 8.1 0 ile biten dizeler

Aradan sonra hoca tahtaya şu makineyi çizdi (ekrandan, 01:15:00):

- $A$ başlangıç durumu; 0 ve 1 ile kendine döner.
- $A \xrightarrow{0} B$; $B$ kabul durumu ve $B$'den hiç geçiş çıkmaz.

**Soru:** Bu deterministik midir? **Cevap:** Hayır. $A$'dan iki tane 0 geçişi çıkar. Ayrıca $B$'den hiçbir geçiş çıkmaz; DFA'da tablo boş bırakılamaz, $B$ 0 ya da 1 alınca nereye gideceğini bilmelidir. Bu bir NFA'dır.

Makinenin dili $L = \{ w : w \ 0 \text{ ile biter} \}$'dir.

### 8.2 Dallanma: "00 gelirse ikinci 0'da A'da kalırsa?"

Bir öğrenci sordu: "00 geldiğinde ikinci 0'da $A$'da kalırsa $B$'ye gitmemiş olur; o zaman makine reddetmiş olmaz mı?"

**Cevap:** NFA ağaç gibi düşünülür. Seçimlerden biri rastgele seçilmez; her seçimde ağaç dallanır ve dallar sanki paralel işleniyormuş gibi birlikte izlenir. **Kökten yaprağa en az bir dal kabul durumunda bitiyorsa dize kabul edilir.**

010 için ağaç (ekrandan, 01:20:00):

```text
            A            (başlangıç)
     0 /         \ 0
      A           B
   1  |           | 1
      A           X      (B'den 1 geçişi yok, dal ölür)
  0 /   \ 0
   A     B
  ret   kabul
```

Son adımda bir dal $B$'de bittiği için 010 kabul edilir. 00 için de aynı şekilde ilk 0 ile $\{A, B\}$, ikinci 0 ile $A$ dalından yine $\{A, B\}$ elde edilir ($B$ dalı ölür); $B$ dalı kabul ettiği için 00 kabul edilir. "Biri reddetti, o zaman reddeder" denmez.

### 8.3 0 ile başlayan dizeler

Aynı tahtada ikinci makine (ekrandan, 01:20:00): $A \xrightarrow{0} B$, $B$ kabul durumu ve 0, 1 ile kendine döner. Dil $\{ w : w \ 0 \text{ ile başlar} \}$'dir. 100 reddedilir, çünkü $A$'dan 1 geçişi yoktur. Bu makinenin DFA olması için $A$'dan 1 ile bir tuzak durum $C$'ye gidilmesi gerekir; hoca bu kısmı kesikli çizgiyle ekledi.

Hoca bu "ağaç" bakışını dinamik programlamadaki yollara benzetti.

## 9. Epsilon Geçişleri

### 9.1 $\delta(q_1, 0) = \{q_0, q_2\}$

Slayttaki makine (ekrandan, 01:25:00):

- $q_0$ başlangıç ve kabul durumu.
- $q_0 \xrightarrow{1} q_1$, $q_1 \xrightarrow{0} q_0$, $q_1 \xrightarrow{0,1} q_2$.
- $q_0 \xrightarrow{\varepsilon} q_2$.

$q_1$'de 0 okunursa hem $q_0$'a hem $q_2$'ye gidilebilir: $\delta(q_1, 0) = \{q_0, q_2\}$. $\varepsilon$ oku $q_0$'dan $q_2$'ye doğru olduğundan, $q_0$'a gelindiği anda (başlangıç dahil) ağaçta bir de $q_2$ dalı açılır; yani makine "aynı anda $q_2$'den de başlayabilir". $q_2$'den hiçbir geçiş çıkmaz; $q_2$'de 1 gelirse o dal reddeder.

### 9.2 İki $a$: slayttaki çoklu seçim örneği

Bir slaytta $q_0$'dan aynı $a$ girdisiyle iki farklı duruma geçiş vardı. Hoca makinenin yalnız $aa$'yı kabul ettiğini, bu örneğin yalnız aynı girdinin bir durumdan iki kez çıkabileceğini göstermek için çizildiğini söyledi. Tek $a$ reddedilir, çünkü iki dal da kabul durumunda bitmez; $aaa$ da reddedilir, çünkü üçüncü $a$ için hiçbir dalda geçiş yoktur. <!-- BELİRSİZ: bu slaydın tam durum yapısı karede görünmüyor. -->

### 9.3 $q_0 \xrightarrow{a} q_1 \xrightarrow{\varepsilon} q_2 \xrightarrow{a} q_3$

Slayttaki makine (ekrandan, 01:30:00): $q_0 \xrightarrow{a} q_1$, $q_1 \xrightarrow{\varepsilon} q_2$, $q_2 \xrightarrow{a} q_3$, $q_3$ kabul durumu.

$aa$ için ağaç: ilk $a$ ile $q_1$'e gelinir. $\varepsilon$ yüzünden ağaçta paralel bir dal daha açılır: biri $q_1$'de kalır, biri $q_2$'ye geçer. İkinci $a$ ile $q_1$ dalı ölür, $q_2$ dalı $q_3$'e gider ve kabul eder. $aaa$ için üçüncü $a$'da $q_3$'ten geçiş olmadığından bütün dallar ölür; dize reddedilir.

> **Hocanın vurgusu:** Her $\varepsilon$ görüldüğünde oraya atlamak zorunlu değildir. $\varepsilon$ ağaçta paralel yeni bir dal açar; eski durumda da devam edilir. Ağaç gibi düşünürseniz bütün ihtimalleri görmüş olursunuz, hata yapmazsınız.

### 9.4 $(ab)^+$: "Another NFA Example"

Slayttaki makine (ekrandan, 01:35:00): $q_0 \xrightarrow{a} q_1 \xrightarrow{b} q_2$, $q_2$ kabul durumu, $q_2 \xrightarrow{\varepsilon} q_3$, $q_3 \xrightarrow{\varepsilon} q_0$.

Hoca tahtaya dilin $ab(ab)^*$ ya da $(ab)^+$ diye yazılabileceğini not etti. $(ab)^*$ yazılmamalıdır, çünkü yıldız boş dizeyi de kapsar; bu makine boş dizeyi kabul etmez.

$abab$ için ağaç: $q_0 \xrightarrow{a} q_1 \xrightarrow{b} q_2$. $q_2$'de kalınabilir ya da $\varepsilon$ ile $q_3$'e, oradan da $\varepsilon$ ile $q_0$'a geçilebilir; üç dal birlikte izlenir. Sonraki $a$ ile $q_2$ ve $q_3$ dalları ölür (tuzak), $q_0$ dalı $q_1$'e gider. Sonra $b$ ile $q_2$'ye gelinir ve kabul edilir.

**Soru:** $q_2 \to q_3$ geçişi olmasaydı, $\varepsilon$ doğrudan $q_2$'den $q_0$'a gitseydi ne değişirdi? **Cevap:** Yalnız ağaçtaki $q_3$ dalı ortadan kalkar; makine yine $abab\ldots$ dizelerini kabul eder.

Hoca birkaç düzenli ifade gösterimini de hatırlattı:

- $a^*b$: sıfır ya da istenen sayıda $a$, ardından bir $b$; örneğin $aaab$ ya da yalnız $b$, çünkü yıldız $\varepsilon$'u da kapsar.
- $(ab)^+$: en az bir kez $ab$; $\varepsilon$ dahil değildir.
- $ab(ab)^*$: bir kez $ab$, sonra istenen sayıda $ab$; $(ab)^+$ ile aynıdır.

### 9.5 Boş dize kabul edilir mi? $\{10\}^*$

Slayttaki makine 9.1'deki makinedir, $q_0$ kabul durumudur (ekrandan, 01:40:00). Sohbetten bir öğrenci önceki bir örnekte boş dizenin neden kabul edilmediğini sordu; bu örnek de boş dize tartışmasına yol açtı.

Boş dize için başlangıçta iki dal vardır: $q_0$ dalı ve $\varepsilon$ ile açılan $q_2$ dalı. $q_0$ kabul durumu olduğu için bu dal kabul eder; $q_2$ dalı etmez. Paralel işleme kuralına göre bir dal yeterlidir, yani **$\varepsilon$ kabul edilir.** Hoca hem sınıftakilerin hem çevrimiçi katılanların bu yorumu esas almasını, ama bazı kitaplarda farklı yorum ya da $\varepsilon$ yerine $\lambda$ gösterimi görülebileceğini söyledi.

Dizeler: 10 kabul edilir ($q_0 \xrightarrow{1} q_1 \xrightarrow{0} q_0$); 11 reddedilir; 101010 kabul edilir. Dil:

$$L(M) = \{10\}^*$$

**Soru:** $(10)^+$ denebilir mi? **Cevap:** Slaytta yazıldığı gibi yıldız kullanılır, çünkü makine $\varepsilon$'u da kabul eder.

Hoca bu makinedeki $q_2$'nin aslında bir tuzak durum olduğunu, $q_2$'den hiçbir yere gidilmediği için $q_0 \xrightarrow{\varepsilon} q_2$ ve $q_1 \xrightarrow{0,1} q_2$ oklarının bir anlam taşımadığını söyledi. Bunlar yalnız $\varepsilon$'u göstermek için çizilmiştir; makineyi bunlar olmadan da çizmek doğrudur.

> **Hocanın vurgusu:** Bir dili kabul eden birden fazla makine çizilebilir; ödevde bütün sınıfın çözümü aynı olmaz. Ama bir makinenin kabul ettiği dil (sadeleştirilmiş hâliyle) tektir.

Hoca ayrıca tek durumlu, kabul durumu olmayan bir makinenin hiçbir şeyi, boş dizeyi bile kabul etmediğini hatırlattı.

### 9.6 Birleşimli dil: $\{ab\}^* \cup \{ab\}^*\{aa\}$

Slayttaki makine (ekrandan, 01:50:00):

- $q_0$ başlangıç ve kabul durumu; $q_0 \xrightarrow{a} q_1$.
- $q_1 \xrightarrow{b} q_2$, $q_2 \xrightarrow{\varepsilon} q_3$, $q_3 \xrightarrow{\varepsilon} q_0$.
- $q_1 \xrightarrow{a} q_4$ ve $q_1 \xrightarrow{a} q_5$; $q_5$ kabul durumu.

$$L(M) = \{ab\}^* \cup \{ab\}^*\{aa\}$$

Makine ya $ab$ çevriminde döner ve $q_0$'da biter (sol taraf), ya da istenen sayıda $ab$'den sonra bir kez $aa$ okuyup $q_5$'te biter (sağ taraf). Yıldız boş dizeyi kapsadığı için $\varepsilon$ sol taraftadır; tek $aa$ da sağ tarafta $\{ab\}^*$ yerine $\varepsilon$ alınarak elde edilir. Birleşim "veya" gibi okunur. Hoca bu ifadelerin **düzenli ifadeler** (regular expressions, regex) olduğunu, programlama dillerinde de karşılaşılacağını söyledi.

**Soru:** Neden yalnız $\{ab\}^*\{aa\}$ yazmadık, neden birleşim var? **Cevap:** O ifadede $aa$ mutlaka bulunur, yani boş dize kabul edilmez; oysa makine $\varepsilon$'u kabul eder. $aa$'nın üstüne yıldız koymak da işe yaramaz, çünkü o zaman $aaaa$ gibi bu makinenin kabul etmediği dizeler de girer.

Aradaki molada bir öğrenci sordu: iki kabul durumu olduğu için mi birleşim konur? Hoca bunun bir kural olmadığını söyledi; ifade, dizelerin $q_0$'da ya da $q_5$'te bitebilmesinden gelir.

## 10. NFA'ların Kolaylığı ve Makine Denkliği

### 10.1 NFA'lar daha kolay çizilir

Slayt: "NFA'lar ilginçtir, çünkü dilleri DFA'lardan daha kolay ifade edebiliriz" (ekrandan, 01:45:00).

- NFA $M_1$: $q_0 \xrightarrow{a} q_1$, $q_1$ kabul. $L(M_1) = \{a\}$.
- DFA $M_2$: $q_0 \xrightarrow{a} q_1$, $q_1$ kabul, $q_1 \xrightarrow{a} q_2$, $q_2$ $a$ ile kendine döner. $L(M_2) = \{a\}$.

İki makine de yalnız $a$'yı kabul eder. NFA'da da aslında bir tuzak durum vardır, ama gösterilmesi gerekmez; DFA'da gösterilmek zorundadır.

> **Hocanın vurgusu:** Sınavda DFA çizin denirse, çizdikten sonra her durumdan alfabedeki her sembol için bir ok çıktığından emin olmalısınız. DFA'da "tuzak durumu çizmeyeyim" diye bir şey yoktur.

### 10.2 NFA için genişletilmiş geçiş fonksiyonu

NFA'da $\delta^*$ bir durum kümesi verir. 9.6'daki makinede $\delta^*(q_0, a) = \{q_1\}$'dir. $ab$ okununca $q_2$'ye gelinir; $\varepsilon$ geçişleri yüzünden $q_3$ ve $q_0$ dallarında da devam edilir: $\delta^*(q_0, ab) = \{q_2, q_3, q_0\}$. DFA'da girdi boyunca tek bir yol vardır; NFA'da ağaç olduğu için dallana dallana gidilir, tek bir yol yoktur.

### 10.3 Makine denkliği

Tanım: iki makinenin kabul ettiği diller aynıysa, yani $L(M_1) = L(M_2)$ ise $M_1$ ile $M_2$ **denktir** (equivalent). Makinelerin her şeyi aynı olmak zorunda değildir: birinde üç, diğerinde beş durum olabilir.

Slayttaki örnek (ekrandan, 01:55:00):

- NFA $M_1$: $q_0$ başlangıç ve kabul; $q_0 \xrightarrow{1} q_1$, $q_1 \xrightarrow{0} q_0$. $L(M_1) = \{10\}^*$.
- DFA $M_2$: aynı iki geçişe ek olarak $q_0 \xrightarrow{0} q_2$, $q_1 \xrightarrow{1} q_2$, $q_2$ 0, 1 ile kendine döner. $L(M_2) = \{10\}^*$.

İki makine aynı dili kabul ettiği için denktir. Hoca sınavda bir düzenli ifade (örneğin $(10)^*$) verilip bunu kabul eden NFA ve DFA'nın çizilmesinin istenebileceğini söyledi.

> **Hocanın vurgusu:** Parantezlere dikkat edin. $(10)^*$ ile $10^*$ farklıdır: $10^*$, bir 1 ve ardından istenen sayıda 0 demektir.

## 11. NFA ve DFA'nın Gücü Aynıdır

Slayttaki teorem (ekrandan, 02:10:00):

$$\{\text{NFA'ların kabul ettiği diller}\} = \{\text{Düzenli diller}\} = \{\text{DFA'ların kabul ettiği diller}\}$$

NFA'lar ve DFA'lar aynı hesaplama gücüne sahiptir ve aynı diller kümesini kabul eder. Böylece düzenli dilin tanımı genişler: bir dili tanıyan bir NFA ya da DFA çizilebiliyorsa o dil düzenlidir.

Hoca dillerin sınıfları olduğunu, düzenli dillerin en temel, en alt sınıf olduğunu söyledi. İkili alfabe üzerinde "iki tane 0 içeren dil" ya da "0 ile başlayıp 0 ile biten dil" gibi diller tanımlanabilir; $0^n 1^n$ ise düzenli değildir. Yığıtlı otomatlarda diller kurallarla tanımlanacak ve üst sınıflar görüldükçe bu ayrım daha iyi oturacak.

**Soru:** Her NFA DFA'ya çevrilebilir mi? **Cevap:** Evet. Eksik geçişler için tuzak durumlar eklenir; bir durumdan aynı sembolle birden çok geçiş varsa bunları gidermek için yöntemler vardır ve bunlar görülecek.

İspatın kurgusu iki yönlüdür:

- Bir dil bir DFA tarafından kabul ediliyorsa bir NFA tarafından da kabul edilir, çünkü her DFA bir NFA gibi çizilebilir.
- Bir NFA $M$ verildiğinde onu bir DFA $M'$'ye çevirip aynı dili kabul ettiklerini göstermek gerekir. Slaytta: $w = \sigma_1 \sigma_2 \cdots \sigma_k \in L(M)$ ise, $M$'de $q_0$'dan $q_f$'ye giden yol, $M'$'de $\{q_0\}$ etiketli durumdan $\{q_f, \ldots\}$ etiketli duruma giden bir yola karşılık gelir; yani $w \in L(M')$ (ekrandan, 02:40:00). $M'$'nin durumları $M$'nin durum kümeleriyle etiketlenir.

NFA'dan DFA'ya dönüşüm **alt küme yöntemi** (subset construction) ile yapılır ve sonraki derste anlatılacak.

> **Ek bilgi (derste anlatılmadı):** Alt küme yönteminde DFA'nın her durumu NFA durumlarının bir alt kümesidir; bu yüzden $n$ durumlu bir NFA'dan elde edilen DFA'nın en fazla $2^n$ durumu olur. Bu, NFA tanımındaki $2^Q$ değer kümesiyle doğrudan bağlantılıdır.

## 12. Tahtada NFA Tasarımı

Bağlantı koptuğu için önceki tahta çizimleri kayboldu; hoca boş bir tahtada örnek çözmeye başladı.

### 12.1 $L_1$: en az bir 0 içeren dizeler

İlk tanım "0 içeren bütün dizeler" idi; hoca daha iyi bir tanım olarak "en az bir 0 içeren" diye düzeltti (ekrandan, 02:20:00).

Bir öğrenci iki durum önerdi. İlk adımda $q_0 \xrightarrow{0} q_1$, $q_1$ kabul. Hoca, $q_0$'daki kendine dönüşe yalnız 1 mi yoksa 0, 1 mi yazılacağını sordu: makine NFA olduğu ve dallar ayrı izlendiği için fark etmez; 0, 1 yazıldı. Bu hâliyle makine yalnız 0 ile biten dizeleri kabul eder, oysa en az bir 0 içerenler istenir. Bu yüzden $q_1$'e de 0, 1 ile kendine dönüş eklendi. Makine NFA'dır, çünkü $q_0$'dan iki tane 0 geçişi çıkar.

Biçimsel tanım:

- $\Sigma = \{0, 1\}$, $Q = \{q_0, q_1\}$, başlangıç $q_0$, $F = \{q_1\}$.
- Geçiş tablosu ($\varepsilon$ geçişi olmadığından o sütun boş kümedir):

| $\delta$ | 0 | 1 | $\varepsilon$ |
|---|---|---|---|
| $q_0$ | $\{q_0, q_1\}$ | $\{q_0\}$ | $\emptyset$ |
| $q_1$ | $\{q_1\}$ | $\{q_1\}$ | $\emptyset$ |

Bir durumdan bir sembolle birden çok yere gidiliyorsa hücreye hepsi virgülle yazılır. Örneğin $q_1$'den $\varepsilon$ ile $q_2$'ye bir geçiş olsaydı, o hücreye $q_2$ yazılırdı.

### 12.2 $L_2$: hiç 0 içermeyen dizeler

$L_1$'in tümleyeni alınır: kabul durumu olmayan $q_0$ kabul durumu, kabul durumu $q_1$ sıradan durum olur (ekrandan, 02:25:00). Ama $q_0$'daki 0, 1 döngüsü kalırsa makine 0'ları da kabul eder. $L_1$'de fark etmeyen bu seçim tümleyende fark eder; bu yüzden $q_0$'daki döngüden 0 silinir. Son makine:

- $q_0$ başlangıç ve kabul, 1 ile kendine döner; $q_0 \xrightarrow{0} q_1$.
- $q_1$ 0, 1 ile kendine döner.

Makine istenen sayıda 1'i ve boş dizeyi kabul eder: $L_2 = 1^*$.

Bir öğrencinin $\varepsilon$ sütununa ne yazılacağı sorusu üzerine hoca bu makinenin tablosunu yazdı (ekrandan, 02:25:00):

| $\delta$ | 0 | 1 | $\varepsilon$ |
|---|---|---|---|
| $q_0$ | $q_1$ | $q_0$ | $q_0$ |
| $q_1$ | $q_1$ | $q_1$ | $\emptyset$ |

Hoca $q_0$'a $\varepsilon$ gelince $q_0$'da kalındığını, $q_1$'den $\varepsilon$ geçişi olmadığı için boş küme yazıldığını söyledi. Bir $\varepsilon$ geçişi başka bir duruma gitseydi, örneğin $q_1 \xrightarrow{\varepsilon} q_2$ olsaydı, o hücreye $q_2$ yazılacaktı.

> **Ders sonrası not:** Hoca $q_0$ satırının $\varepsilon$ sütununa $q_0$ yazdı. Yaygın gösterimde geçiş tablosunun $\varepsilon$ sütununa büyük olasılıkla yalnız $\varepsilon$ okuyla gidilen durumlar yazılır; bu makinede hiç $\varepsilon$ oku olmadığı için iki hücre de $\emptyset$ olur. Bir durumun kendisinin $\varepsilon$ ile ulaşılabilir sayılması, ayrı bir kavram olan $\varepsilon$-kapanışına (epsilon closure) aittir.

### 12.3 $L_3$: 10 ile başlayan dizeler

Hoca öğrencilere çizdirdi ve bir yöntem önerdi: önce kabul edilecek dizeyi düşünün, kabul edilmeyenleri tuzak duruma atın (ekrandan, 02:30:00).

- $q_0 \xrightarrow{1} q_1 \xrightarrow{0} q_2$, $q_2$ kabul.

Bu hâliyle 101 kabul edilmez: 10 ile $q_2$'ye gelinir, sonraki 1 için geçiş yoktur. 10 ile başlayan her dizenin kabul edilmesi istendiği için $q_2$'ye 0, 1 ile kendine dönüş eklenir.

### 12.4 $L_4$: 10 ile biten dizeler

Önce $q_0 \xrightarrow{1} q_1 \xrightarrow{0} q_2$ çizildi; bu yalnız 10'u kabul eder. Bir öğrenci $q_2$'den 1 ile $q_1$'e, 0 ile $q_0$'a dönen, DFA'ya benzeyen bir çözüm önerdi; hoca bunun yanlış olmadığını, ama daha basit bir yol olduğunu söyledi. Başka bir öğrenci $\varepsilon$ ile başa dönmeyi önerdi. Hocanın gösterdiği en temiz çözüm (ekrandan, 02:35:00):

- $A$ başlangıç durumu, 0, 1 ile kendine döner.
- $A \xrightarrow{1} B \xrightarrow{0} C$, $C$ kabul.

Bir öğrenci 1010'u kabul edip etmeyeceğini sordu. Hoca bunun kabul edildiğini, ilk 10'un $A$'daki döngüde okunduğunu, son 10'un kabul yolundan geçtiğini söyledi. Ağaç:

```text
A --1--> {A, B}
  A --0--> A          B --0--> C --1--> X (geçiş yok)
A --1--> {A, B}
  A --0--> A (ret)    B --0--> C (kabul)
```

Bir dal $C$'de bittiği için 1010 kabul edilir. 10 ile başlayan ve 10 ile biten makinelerin farkı: birinde 10'dan sonra istenen kadar sembol alınır, diğerinde 10'dan önce.

### 12.5 Çok sayıda $\varepsilon$ geçişi olan bir makine

Hoca son olarak durumları 1'den 6'ya kadar numaralanmış, çok sayıda $\varepsilon$ geçişi olan bir makine çizdi. Örneğin 3'teki $\varepsilon$, 3'te kalmak ya da 6'ya gitmek anlamına gelir, ama 3'ten başka çıkış yoksa bunun bir etkisi olmaz; 4'e 2'den $\varepsilon$ ile ya da $a$ ile gelinebilir. Öğrenciler makinenin $a$'yı ve $aa$'yı kabul ettiğini buldu; makinedeki $b$ geçişinin bir işe yaramadığı söylendi. Hoca ağaç kullanmadan bu tür makinelerin çözümünün zor olduğunu vurguladı. <!-- BELİRSİZ: bu makinenin okları altyazıdan çıkarılamıyor, karesi yok; $aaa$'nın kabul edilip edilmediği altyazıda net değil. -->

Ders, sonraki derste NFA'nın DFA'ya alt küme yöntemiyle nasıl çevrileceğinin görüleceği söylenerek bitti.

## Örnek Sorular

**Soru 1** (ekrandan, 00:10:00): Slayttaki DFA'da ($q_0 \xrightarrow{a} q_1 \xrightarrow{b} q_2 \xrightarrow{b} q_3 \xrightarrow{a} q_4$, sapan her geçiş tuzak durum $q_5$'e) $\delta^*(q_0, ab)$ nedir?

> **Çözüm:** $q_0 \xrightarrow{a} q_1 \xrightarrow{b} q_2$, yani $\delta^*(q_0, ab) = q_2$. (Python ile kontrol edildi; aynı makinede $\delta^*(q_0, abba) = q_4$ kabul, $\delta^*(q_0, abbbaa) = q_5$.)

**Soru 2** (ekrandan, 00:20:00): Başlangıç durumu $a$ (1 ile kendine, 0 ile $b$'ye), kabul durumu $b$ (0, 1 ile kendine) olan makinenin dili nedir? 1001, 0 ve 1 kabul edilir mi?

> **Çözüm:** $L(M) = \{w : w \text{ en az bir } 0 \text{ içerir}\}$. 1001 ve 0 kabul, 1 ret.

**Soru 3** (ekrandan, 00:35:00): $q_0 \xrightarrow{a} q_2$, $q_0 \xrightarrow{b} q_4$ (tuzak), $q_2$ $b$ ile kendine ve $a$ ile $q_3$'e, $q_3$ (kabul) $a$ ile kendine ve $b$ ile $q_2$'ye giden DFA'nın dili nedir?

> **Çözüm:** $\{awa : w \in \{a,b\}^*\}$, yani $a$ ile başlayıp $a$ ile biten, en az iki sembollü dizeler. (Python ile 6 uzunluğa kadar bütün dizelerde $a(a|b)^*a$ ile karşılaştırıldı.)

**Soru 4** (derste sözlü, 00:28:48): "001 içeren ikili dizeler" DFA'sı verildiğinde "001 içermeyen ikili dizeler" DFA'sı nasıl elde edilir?

> **Çözüm:** Kabul durumları kabul etmeyen, kabul etmeyen durumlar kabul eden yapılır; başlangıç durumu aynı kalır.

**Soru 5** (ekrandan, 01:15:00): $A$ (0, 1 ile kendine), $A \xrightarrow{0} B$, $B$ kabul. Bu makine DFA mı NFA mı, dili nedir? 010 kabul edilir mi?

> **Çözüm:** NFA ($A$'dan iki 0 geçişi var, $B$'nin geçişleri tanımsız). Dil: 0 ile biten dizeler. 010 için hesaplama ağacında bir dal $B$'de biter, kabul edilir.

**Soru 6** (ekrandan, 01:20:00): $A \xrightarrow{0} B$, $B$ kabul ve 0, 1 ile kendine dönen makinenin dili nedir? 100 kabul edilir mi?

> **Çözüm:** 0 ile başlayan dizeler. 100 reddedilir; $A$'dan 1 geçişi yoktur. DFA için $A \xrightarrow{1} C$ (tuzak) eklenmelidir.

**Soru 7** (ekrandan, 01:30:00): $q_0 \xrightarrow{a} q_1 \xrightarrow{\varepsilon} q_2 \xrightarrow{a} q_3$ ($q_3$ kabul) makinesi $a$, $aa$, $aaa$ dizelerini kabul eder mi?

> **Çözüm:** Yalnız $aa$ kabul edilir. $a$ için dallar $q_1$ ve $q_2$'de biter (ret); $aaa$ için üçüncü $a$'da geçiş kalmaz (ret).

**Soru 8** (ekrandan, 01:35:00): $q_0 \xrightarrow{a} q_1 \xrightarrow{b} q_2$ ($q_2$ kabul), $q_2 \xrightarrow{\varepsilon} q_3 \xrightarrow{\varepsilon} q_0$ makinesinin dili nedir?

> **Çözüm:** $ab(ab)^* = (ab)^+$. Boş dize kabul edilmez. (Python ile doğrulandı.)

**Soru 9** (ekrandan, 01:40:00): $q_0$ (başlangıç ve kabul) $\xrightarrow{1} q_1$, $q_1 \xrightarrow{0} q_0$, $q_1 \xrightarrow{0,1} q_2$, $q_0 \xrightarrow{\varepsilon} q_2$ makinesi $\varepsilon$, 10, 11 ve 101010'u kabul eder mi? Dili nedir?

> **Çözüm:** $\varepsilon$ kabul ($q_0$ dalı), 10 kabul, 11 ret, 101010 kabul. Dil $\{10\}^*$. (Python ile doğrulandı.)

**Soru 10** (ekrandan, 01:50:00): 9.6'daki makinenin dili neden $\{ab\}^* \cup \{ab\}^*\{aa\}$'dır; yalnız $\{ab\}^*\{aa\}$ yazılsa ne olurdu?

> **Çözüm:** Dizeler $q_0$'da (istenen sayıda $ab$) ya da $q_5$'te (istenen sayıda $ab$ ve bir $aa$) bitebilir. Yalnız $\{ab\}^*\{aa\}$ yazılsaydı $\varepsilon$ ve $abab$ gibi dizeler dışarıda kalırdı. (Python ile doğrulandı.)

**Soru 11** (ekrandan, 01:45:00): $L = \{a\}$ dilini $\Sigma = \{a\}$ üzerinde kabul eden NFA ve DFA'yı çizin.

> **Çözüm:** NFA: $q_0 \xrightarrow{a} q_1$, $q_1$ kabul. DFA: buna ek olarak $q_1 \xrightarrow{a} q_2$ ve $q_2$ $a$ ile kendine (tuzak).

**Soru 12** (ekrandan, 02:20:00): $L_1 = \{\text{en az bir } 0 \text{ içeren dizeler}\}$ için NFA çizin, biçimsel tanımını ve geçiş tablosunu yazın.

> **Çözüm:** 12.1'deki makine ve tablo: $\delta(q_0,0)=\{q_0,q_1\}$, $\delta(q_0,1)=\{q_0\}$, $\delta(q_1,0)=\delta(q_1,1)=\{q_1\}$, $F=\{q_1\}$. (Python ile doğrulandı.)

**Soru 13** (ekrandan, 02:25:00): $L_2 = \{\text{hiç } 0 \text{ içermeyen dizeler}\}$ için makine çizin.

> **Çözüm:** $q_0$ kabul ve 1 ile kendine, $q_0 \xrightarrow{0} q_1$, $q_1$ 0, 1 ile kendine. $L_2 = 1^*$. (Python ile doğrulandı.)

**Soru 14** (ekrandan, 02:30:00): $L_3 = \{\text{10 ile başlayan dizeler}\}$ için NFA çizin.

> **Çözüm:** $q_0 \xrightarrow{1} q_1 \xrightarrow{0} q_2$, $q_2$ kabul ve 0, 1 ile kendine. (Python ile doğrulandı.)

**Soru 15** (ekrandan, 02:35:00): $L_4 = \{\text{10 ile biten dizeler}\}$ için NFA çizin; 1010 kabul edilir mi?

> **Çözüm:** $A$ 0, 1 ile kendine, $A \xrightarrow{1} B \xrightarrow{0} C$, $C$ kabul. 1010 kabul edilir. (Python ile doğrulandı.)

## Dersin Toparlaması

Ders, DFA'larla ilgili önceki haftanın kavramlarını tamamladı: genişletilmiş geçiş fonksiyonu $\delta^*$, bir makinenin dili $L(M)$, $\emptyset$, $\Sigma^*$ ve $\{\varepsilon\}$ gibi özel diller, kabul durumlarını değiştirerek tümleyen dilin elde edilmesi ve düzenli dil tanımı. $\{a^n b^n\}$ gibi bellek gerektiren dillerin düzenli olmadığı, bunlar için yığıtlı otomatların gerektiği belirtildi.

İkinci yarıda deterministik olmayan sonlu otomatlar tanıtıldı. NFA'da geçiş fonksiyonunun değeri bir durum kümesidir ($2^Q$), eksik geçişler ve $\varepsilon$ geçişleri serbesttir. Kabul, hesaplama ağacında en az bir dalın kabul durumunda bitmesiyle tanımlanır. NFA'lar tasarımı kolaylaştırır, ama hesaplama gücü DFA ile aynıdır: ikisi de tam olarak düzenli dilleri kabul eder. Sonraki derste NFA'nın DFA'ya alt küme yöntemiyle çevrilmesi görülecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
