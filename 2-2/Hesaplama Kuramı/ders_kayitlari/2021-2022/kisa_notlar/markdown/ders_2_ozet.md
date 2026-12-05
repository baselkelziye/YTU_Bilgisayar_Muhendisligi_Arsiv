# Ders 2 Çalışma Özeti

## Genel Konular

- DFA tekrarı ve genişletilmiş geçiş fonksiyonu (extended transition function)
  - Sonlu otomat (finite automaton), sınırlı belleği olan ve her adımda tek bir sembol işleyen çok basit bir hesaplama modelidir. Beşli $(Q, \Sigma, \delta, q_0, F)$ ile tanımlanır.
  - Genişletilmiş geçiş fonksiyonu $\delta^*: Q \times \Sigma^* \to Q$, bir durumdan başlayarak bir dizenin (string) tamamı okunduktan sonra varılan durumu verir. Slayttaki örnek: $\delta^*(q_0, ab) = q_2$ (ekrandan, 00:10:00).
  - $\delta^*$ bir geçişler yürüyüşü (walk) olarak düşünülebilir; yol üzerinde durumlar tekrar edebilir.
- Bir otomatın dili $L(M)$
  - $L(M) = \{w \in \Sigma^* : \delta^*(q_0, w) \in F\}$. Dize sonunda bir kabul durumunda bitiliyorsa kabul (accept), değilse ret (reject) edilir.
  - Tahtadaki örnek: başlangıç durumu $a$ (0 gelince $b$'ye, 1 gelince kendine), kabul durumu $b$ (0 ve 1 ile kendine). Dil: $L(M) = \{w : w \text{ en az bir } 0 \text{ içerir}\}$ (ekrandan, 00:20:00).
  - Slayttaki özel durumlar: kabul durumu olmayan makinenin dili $\emptyset$; tek durumlu, kabul eden ve $a,b$ ile kendine dönen makinenin dili $\Sigma^*$; yalnız başlangıç durumu kabul eden ve her girdiyle reddeden duruma giden makinenin dili $\{\varepsilon\}$.
  - "ab önekiyle başlayan bütün dizeler" ve $\{awa : w \in \{a,b\}^*\}$ DFA'ları incelendi (ekrandan, 00:25:00 ve 00:35:00).
- Tümleyen dili tanıyan DFA
  - "001 içeren ikili dizeler" DFA'sından "001 içermeyen ikili dizeler" DFA'sı, kabul eden ve etmeyen durumların yer değiştirmesiyle elde edilir. Başlangıç durumu değişmez.
- Düzenli diller (regular languages)
  - Bir dili kabul eden bir DFA çizilebiliyorsa o dil düzenlidir.
  - Düzenli olmayan diller: $\{a^n b^n : n \ge 0\}$ ve tekli sayılarla $ADDITION = \{x+y=z : x=1^n, y=1^m, z=1^k, n+m=k\}$. Bunları kabul eden DFA yoktur (ekrandan, 00:40:00). Nedeni: $n$ değerini saklayacak bellek yoktur.
- Sonlu otomatların kullanım alanları ve dersin yol haritası
  - Derleyicilerin sözcük çözümleyicisi (Lex) ve Yacc gibi araçların temeli bu modele dayanır. Eskiden asansör gibi basit cihazların denetiminde de kullanılmıştır.
  - Sıra: DFA, NFA, yığıtlı otomat (pushdown automaton, yardımcı bellek olarak yığıt), Turing makinesi.
- Deterministik olmayan sonlu otomat (NFA)
  - Deterministik (kararlı): her durum ve girdi sembolü için tek bir sonraki durum vardır; sürpriz, seçim, rastgelelik yoktur.
  - Deterministik olmayan: aynı girdiyle birden çok sonraki duruma gidilebilir, bazı geçişler hiç tanımlanmayabilir ve $\varepsilon$ geçişiyle girdi okumadan başka duruma geçilebilir.
  - Biçimsel tanım: $M = (Q, \Sigma, \delta, q_0, F)$, tek fark geçiş fonksiyonundadır: $\delta: Q \times \Sigma \to 2^Q$, $\varepsilon \notin \Sigma$ (ekrandan, 00:50:00). $2^Q$, durum kümesinin bütün alt kümeleridir; iki durum varsa $2^2 = 4$ alt küme vardır.
- NFA'da kabul: hesaplama ağacı
  - Her belirsiz seçimde ağaç dallanır; dallar paralel çalışıyor gibi düşünülür. Kökten yaprağa en az bir dal kabul durumunda bitiyorsa dize kabul edilir.
  - Örnek: "0 ile biten dizeler" NFA'sı ($A$: 0,1 ile kendine, $A \xrightarrow{0} B$, $B$ kabul) ve 010 için ağaç (ekrandan, 01:15:00 ve 01:20:00).
- $\varepsilon$ geçişli NFA örnekleri
  - $\delta(q_1, 0) = \{q_0, q_2\}$ örneği (ekrandan, 01:25:00).
  - $q_0 \xrightarrow{a} q_1 \xrightarrow{\varepsilon} q_2 \xrightarrow{a} q_3$: yalnız $aa$ kabul edilir (ekrandan, 01:30:00).
  - $q_0 \xrightarrow{a} q_1 \xrightarrow{b} q_2 \xrightarrow{\varepsilon} q_3 \xrightarrow{\varepsilon} q_0$, $q_2$ kabul: dil $ab(ab)^* = (ab)^+$ (ekrandan, 01:35:00).
  - $q_0$ kabul, $q_0 \xrightarrow{1} q_1$, $q_1 \xrightarrow{0} q_0$, $q_1 \xrightarrow{0,1} q_2$, $q_0 \xrightarrow{\varepsilon} q_2$: dil $\{10\}^*$ (ekrandan, 01:40:00).
  - $L(M) = \{ab\}^* \cup \{ab\}^*\{aa\}$ olan NFA (ekrandan, 01:50:00).
- NFA'ların kolaylığı ve makine denkliği
  - NFA'da tuzak durumlar (trap state) çizilmek zorunda değildir; DFA'da her durumdan alfabedeki her sembol için bir geçiş olmalıdır. Örnek: $L = \{a\}$ için NFA iki durumla, DFA tuzak durumla üç durumla çizilir (ekrandan, 01:45:00).
  - Kabul ettikleri diller aynı olan iki makine denktir (equivalent); durum sayıları farklı olabilir. Örnek: $\{10\}^*$'ı kabul eden NFA $M_1$ ve DFA $M_2$ (ekrandan, 01:55:00).
- Teorem: NFA'ların kabul ettiği diller = düzenli diller
  - NFA ve DFA aynı hesaplama gücüne sahiptir (ekrandan, 02:10:00). İspat fikri: her NFA, durumları NFA durum kümeleriyle etiketlenen bir DFA'ya çevrilir (ekrandan, 02:40:00). Alt küme yöntemi (subset construction) sonraki derste.
- Tahtada çözülen NFA tasarım örnekleri
  - En az bir 0 içeren dizeler, hiç 0 içermeyen dizeler ($1^*$), 10 ile başlayan dizeler, 10 ile biten dizeler; geçiş tablosu yazımı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bir dili tanıyan birden çok makine çizilebilir, ama bir makinenin kabul ettiği dil tektir.
  - Ödevde ya da sınavda herkesin çizimi farklı olabilir; hepsi doğru olabilir.
- DFA çizerken her durumdan alfabedeki her sembol için bir ok olduğundan emin olunmalıdır.
  - DFA'da geçiş tablosunda boş hücre bırakılamaz; eksik geçişler tuzak duruma gider.
- NFA'yı hep ağaç gibi düşünün.
  - Seçimlerden biri rastgele seçilmez; bütün dallar paralel izlenir, biri kabul ederse dize kabul edilir.
- $\varepsilon$ görünce oraya geçmek zorunlu değildir.
  - $\varepsilon$ geçişi ağaçta paralel yeni bir dal açar; eski durumda da devam edilir.
- Tümleyen alınırken kabul eden ve etmeyen durumlar yer değiştirir, başlangıç durumu değişmez.
  - Başlangıç durumu tektir, kabul durumu birden çok olabilir.
- Parantezlere dikkat: $(10)^*$ ile $10^*$ farklıdır.
  - $10^*$: bir 1, ardından istenen sayıda 0.
- Turing makinesinin önemi: bilinen bütün algoritmaların teorik olarak bir Turing makinesinde gerçeklenebileceği gösterilmiştir.
- Otomat çizmeye çalışmak algoritmik ve analitik düşünmeyi geliştirir; kitabın bölüm sonu sorularına bakılması önerildi.

## Kısa Tekrar Notları

- $\delta^*(q, w)$: $q$'dan başlayıp $w$'nin tamamını okuyunca varılan durum.
- $L(M) = \{w : \delta^*(q_0, w) \in F\}$.
- Kabul durumu yoksa $L(M) = \emptyset$; $\emptyset \neq \{\varepsilon\}$.
- Düzenli dil: bir DFA (ya da NFA) tarafından kabul edilen dil.
- $\{a^n b^n\}$ düzenli değildir; sayacı tutacak bellek gerekir (yığıtlı otomat).
- DFA: $\delta: Q \times \Sigma \to Q$. NFA: $\delta: Q \times \Sigma \to 2^Q$, ayrıca $\varepsilon$ geçişleri.
- NFA kabulü: hesaplama ağacında en az bir kabul eden dal.
- NFA'da tuzak durum çizilmez; DFA'da çizilmek zorundadır.
- $L(M_1) = L(M_2)$ ise $M_1$ ve $M_2$ denktir.
- NFA ve DFA eşit güçtedir; NFA'dan DFA'ya alt küme yöntemiyle geçilir.
- $\{ab\}^* \cup \{ab\}^*\{aa\}$: birleşimin sol tarafı $\varepsilon$'u da kapsar.

## Detaylı Açıklamalar

- **Genişletilmiş geçiş fonksiyonu.** Tek adımlık $\delta$ bir durum ve bir sembol alır. $\delta^*$ ise bir durum ve bir dize alır: $\delta^*: Q \times \Sigma^* \to Q$. Slayttaki makinede $q_0 \xrightarrow{a} q_1 \xrightarrow{b} q_2 \xrightarrow{b} q_3 \xrightarrow{a} q_4$ ana yoldur ($q_4$ kabul), yoldan sapan her sembol tuzak durum $q_5$'e gider ($q_5$: $a,b$ ile kendine). Bu makinede $\delta^*(q_0, ab) = q_2$'dir (ekrandan, 00:10:00). Derste ayrıca daha uzun bir dizenin tuzak durumda bittiği gösterildi. <!-- BELİRSİZ: hocanın ikinci örnekte kullandığı dize altyazıda "ABBBAA" diye geçiyor, karede görünmüyor; bu dize için sonuç q5 olur. -->
- **Bir makinenin dili.** Makine bazı dizeleri kabul eder, bazılarını reddeder. Kabul ettiği dizelerin kümesine makinenin dili denir. Tahtadaki iki durumlu makinede 0 okunmadan $a$'dan çıkılamaz; ilk 0 ile $b$'ye geçilir ve $b$'den çıkış yoktur. Bu yüzden 1001 ve 0 kabul, 1 ret edilir; dil "en az bir 0 içeren dizeler"dir (ekrandan, 00:20:00).
- **Özel diller.** Slayttaki üç küçük makine şunu gösterir: kabul durumu hiç yoksa dil boş kümedir. Tek durum hem başlangıç hem kabul durumuysa ve her sembolle kendine dönüyorsa boş dize dahil bütün dizeler kabul edilir: $\Sigma^*$. Başlangıç durumu kabul eden ama her sembolle kabul etmeyen bir duruma geçiliyorsa yalnız boş dize kabul edilir: $\{\varepsilon\}$. Hoca slaytta $\lambda$ ile gösterilen boş dizenin $\varepsilon$ ile gösterilmesini tercih etti ve slayttaki bir durum adının ($q_1$ olması gerekirken) yanlış yazıldığını belirtti.
- **Önek ve iki ucu aynı olan dizeler.** "ab ile başlayan dizeler" DFA'sında $q_0 \xrightarrow{a} q_1 \xrightarrow{b} q_2$ ve $q_2$ $a,b$ ile kendine döner; $q_0$'dan $b$ ya da $q_1$'den $a$ gelirse tuzak durum $q_3$'e gidilir (ekrandan, 00:25:00). $\{awa : w \in \{a,b\}^*\}$ DFA'sında ilk sembol $b$ ise tuzak duruma ($q_4$) gidilir; ilk $a$ ile $q_2$'ye, sonraki her $a$ ile kabul durumu $q_3$'e, her $b$ ile $q_2$'ye gidilir (ekrandan, 00:35:00). Böylece dize $a$ ile başlar ve $a$ ile biter.
- **Tümleyen.** "001 içeren dizeler" DFA'sının kabul durumları kabul etmeyen, kabul etmeyen durumları kabul eden yapılınca "001 içermeyen dizeler" DFA'sı elde edilir. Derste önce "başlangıç durumunu da değiştiriyoruz" gibi yanlış anlaşılabilecek bir ifade kullanıldı, bir öğrencinin uyarısıyla düzeltildi: yalnız kabul durumları değişir.
- **Düzenli olmayan diller.** $\{a^n b^n : n \ge 0\}$ için DFA tasarlanamaz, çünkü kaç tane $a$ okunduğunu tutacak sınırsız bellek yoktur. Benzer olarak $a^n c b^n$ gibi bir şeyi hafızada tutmayı gerektiren diller de düzenli değildir. Bu tür diller için yığıtı yardımcı bellek olarak kullanan yığıtlı otomatlar ilerleyen haftalarda görülecek.
- **Hesaplama modelleri.** Sonlu otomatlar bilgisayar yokken ortaya çıkmış soyut, teorik modellerdir. Turing makinesinin belleği vardır ve donanımla gerçeklenmiş örnekleri bulunur; gücü, bilinen bütün algoritmaların üzerinde gerçeklenebilmesinden gelir.
- **NFA'nın biçimsel tanımı.** $Q$ (durumlar), $\Sigma$ (alfabe), $q_0$ (başlangıç) ve $F$ (kabul durumları) DFA ile aynıdır. Fark geçiş fonksiyonundadır: DFA'da $\delta(q, \sigma)$ tek bir durumdur, NFA'da bir durum kümesidir; bu yüzden değer kümesi $2^Q$'dur (ekrandan, 00:50:00). Slaytta $\varepsilon \notin \Sigma$ notu vardır: $\varepsilon$ alfabenin sembolü değil, girdi okumadan geçiş anlamına gelir.
- **NFA örnekleri ve kabul.** "0 ile biten dizeler" NFA'sında $A$, 0 ve 1 ile kendine döner, ayrıca 0 ile kabul durumu $B$'ye gider; $B$'den çıkış yoktur (ekrandan, 01:15:00). Bu makine NFA'dır, çünkü $A$'dan iki tane 0 çıkışı vardır ve $B$'nin geçişleri tanımlı değildir. 010 için ağaç: ilk 0 ile $\{A, B\}$; $B$ 1 ile ölür; $A$ 1 ile $A$; son 0 ile $\{A, B\}$; $B$ kabul olduğundan 010 kabul edilir (ekrandan, 01:20:00). "0 ile başlayan dizeler" NFA'sı ($A \xrightarrow{0} B$, $B$ 0,1 ile kendine, $B$ kabul) 100'ü reddeder; DFA olması için $A$'dan 1 ile bir tuzak durum $C$'ye gidilmesi gerekir.
- **$\varepsilon$ geçişleri.** $q_1 \xrightarrow{\varepsilon} q_2$ varsa $q_1$'e gelindiği anda ağaçta $q_2$ için paralel bir dal açılır. $q_0 \xrightarrow{a} q_1 \xrightarrow{\varepsilon} q_2 \xrightarrow{a} q_3$ makinesi yalnız $aa$'yı kabul eder; $a$ ve $aaa$ reddedilir (ekrandan, 01:30:00). $q_2$'den $q_3$'e ve $q_3$'ten $q_0$'a $\varepsilon$ geçişleri olan makinede $ab$ okunduktan sonra $q_2$, $q_3$ ve $q_0$ dallarında birlikte devam edilir; dil $(ab)^+$'dır (ekrandan, 01:35:00).
- **Boş dize tartışması.** $q_0$ hem başlangıç hem kabul durumu, $q_0 \xrightarrow{\varepsilon} q_2$ ve $q_2$ bir yere gitmiyorsa: boş dize için $q_0$ dalı kabul eder, $q_2$ dalı etmez; bir dal yeterli olduğundan $\varepsilon$ kabul edilir. Dil $\{10\}^*$'dır (ekrandan, 01:40:00). Hoca bazı kitaplarda bu tür durumların farklı yorumlanabileceğini, $\varepsilon$ yerine $\lambda$ da görülebileceğini söyledi. Bu makinedeki $q_2$ aslında tuzak durumdur, NFA'da çizilmesine gerek yoktur; örnek yalnız $\varepsilon$'u göstermek için çizilmiştir.
- **Birleşimli dil.** $q_0$ (kabul) $\xrightarrow{a} q_1$, $q_1 \xrightarrow{b} q_2 \xrightarrow{\varepsilon} q_3 \xrightarrow{\varepsilon} q_0$, ayrıca $q_1 \xrightarrow{a} q_4$ ve $q_1 \xrightarrow{a} q_5$ ($q_5$ kabul) olan makinenin dili $\{ab\}^* \cup \{ab\}^*\{aa\}$'dır (ekrandan, 01:50:00). Yalnız $\{ab\}^*\{aa\}$ yazılsaydı $\varepsilon$ dışarıda kalırdı; $\{aa\}^*$ yazılsaydı $aaaa$ gibi istenmeyen dizeler girerdi.
- **NFA ile DFA'nın karşılaştırılması.** $L = \{a\}$ için NFA $q_0 \xrightarrow{a} q_1$ kadar basittir. DFA'da ise $q_1$'den $a$ ile bir tuzak durum $q_2$'ye gidilmeli ve $q_2$ $a$ ile kendine dönmelidir (ekrandan, 01:45:00). $\{10\}^*$ için NFA $M_1$ iki durumludur; DFA $M_2$'de $q_0$'dan 0 ve $q_1$'den 1 ile tuzak durum $q_2$'ye gidilir (ekrandan, 01:55:00). İki makine aynı dili kabul ettiği için denktir.
- **Teorem.** NFA'ların kabul ettiği diller kümesi düzenli diller kümesine eşittir; NFA ve DFA aynı hesaplama gücündedir (ekrandan, 02:10:00). İspatın bir yönü kolaydır: her DFA zaten bir NFA'dır. Diğer yönde NFA $M$'den bir DFA $M'$ kurulur; $M'$'nin durumları $M$'nin durum kümeleriyle etiketlenir, başlangıç $\{q_0\}$'dır ve $w \in L(M)$ ise $w \in L(M')$ olur (ekrandan, 02:40:00).
- **Tahtadaki tasarım örnekleri.**
  - En az bir 0 içeren dizeler (NFA): $q_0$ 0,1 ile kendine, $q_0 \xrightarrow{0} q_1$, $q_1$ kabul ve 0,1 ile kendine. Geçiş tablosu: $\delta(q_0,0)=\{q_0,q_1\}$, $\delta(q_0,1)=\{q_0\}$, $\delta(q_1,0)=\{q_1\}$, $\delta(q_1,1)=\{q_1\}$, $\varepsilon$ sütunu boş küme (ekrandan, 02:20:00).
  - Hiç 0 içermeyen dizeler: tümleyen yoluyla; $q_0$ kabul ve yalnız 1 ile kendine, $q_0 \xrightarrow{0} q_1$, $q_1$ 0,1 ile kendine. Dil $1^*$ (ekrandan, 02:25:00). $q_0$'daki 0,1 döngüsü bırakılsaydı tümleyen yanlış olurdu.
  - 10 ile başlayan dizeler: $q_0 \xrightarrow{1} q_1 \xrightarrow{0} q_2$, $q_2$ kabul ve 0,1 ile kendine (ekrandan, 02:30:00).
  - 10 ile biten dizeler: $A$ 0,1 ile kendine, $A \xrightarrow{1} B \xrightarrow{0} C$, $C$ kabul; 1010 için ağaçta bir dal $C$'de biter (ekrandan, 02:35:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
