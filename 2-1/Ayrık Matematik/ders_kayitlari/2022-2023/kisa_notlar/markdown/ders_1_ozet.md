# Ders 1 Çalışma Özeti

## Genel Konular

- Lojik devre analizinin adımları (ekrandan, 00:05:00)
  - 1) Giriş sayısı $n$ ve çıkış sayısı $m$ belirlenir. 2) $2^n$ satırlık doğruluk tablosu kurulur. 3) Tablodan $f(x_1, x_2, \dots, x_n)$ fonksiyonu yazılır. 4) Fonksiyon sadeleştirilir. 5) Lojik devre gerçeklenir.
  - Sadeleştirme iki yolla yapılır: Boole cebri kurallarıyla ya da Karnaugh haritası gibi yöntemlerle. Algoritmik yaklaşım (Quine-McCluskey, tablo/tabular yöntem) bu dersin kapsamında değildir; 5 ve daha çok değişkenli fonksiyonlarda işe yarar.
- SOP ve POS gösterimleri
  - SOP (sum of products): parantez içinde çarpımlar, parantezler arasında toplama. Mintermlerle ve $\Sigma$ ile gösterilir: $\Sigma(1,3,4,8,14) = m_1 + m_3 + m_4 + m_8 + m_{14}$; doğruluk tablosunda bu satırlar 1, diğerleri 0'dır.
  - POS (product of sums): parantez içinde toplamlar, parantezler arasında çarpma. Maxtermlerle ve $\Pi$ ile gösterilir: $\Pi(1,3,7) = M_1 \cdot M_3 \cdot M_7$.
  - Bu gösterimler devreyi evrensel kapılarla (yalnız NAND ya da yalnız NOR) kurmayı ve devrenin fiziksel boyutunu küçültmeyi sağlar.
- Yalnız NAND ya da yalnız NOR ile gerçekleme
  - NAND: SOP biçimindeki fonksiyonun iki kez tümleyeni alınır. İçteki tümleyen De Morgan ile çarpım terimlerinin tümleyenlerini çarpıma çevirir, dıştaki tümleyen son NAND kapısını verir.
  - NOR: POS biçimindeki fonksiyonun iki kez tümleyeni alınır; toplam terimlerinin tümleyenleri toplanır, dıştaki tümleyen son NOR kapısını verir.
  - Karnaugh haritasında SOP için 1'ler, POS için 0'lar gruplanır.
- Gray kod ve Karnaugh haritası
  - Gray kodda ardışık iki kod arasında yalnız bir bit değişir. Aynalama yöntemiyle üretilir: $0, 1$ yazılır, aynalanır, üst yarıya 0, alt yarıya 1 eklenir.
  - 3 bitlik Gray dizisi: $000, 001, 011, 010, 110, 111, 101, 100$; ondalık karşılıkları $0, 1, 3, 2, 6, 7, 5, 4$.
- Karnaugh haritası örnekleri (ekrandan, 00:20:00, 00:25:00)
  - Üç değişkenli örnekte $BC = 01$ ve $11$ sütunları 1'dir: SOP $f = C$; 0'lar gruplanınca POS da $f = C$ çıkar.
  - Dört değişkenli örnekte $AB \in \{01, 11\}$, $CD \in \{01, 11\}$ hücreleri 1'dir: SOP $f = BD$. POS: $f = (A+B)(\overline{A}+B)D$; cebirle açılınca yine $BD$ bulunur. Üst ve alt satır birlikte sekizli grup alınırsa doğrudan $B \cdot D$ çıkar.
- Sınav senaryosu örneği: dört jüri üyesi (ekrandan, 00:30:00, 00:35:00, 01:05:00)
  - Oy ağırlıkları $A = 20$, $B = 25$, $C = 15$, $D = 40$; toplam en az 65 ise sonuç 1'dir.
  - Hocanın haritasından SOP $f = B\overline{C}D + ACD$, POS $f = D(A+B)(A+\overline{C})(B+C)$ elde edildi; NAND ve NOR biçimleri iki kez tümleyen alınarak yazıldı.
- Mintermlerden fonksiyon: $\Sigma(1,3,4,6)$ (ekrandan, 00:45:00)
  - En büyük minterm 6 olduğu için 3 değişken yeterlidir. Cebirle: $\overline{A}\,\overline{B}C + \overline{A}BC + A\overline{B}\,\overline{C} + AB\overline{C} = \overline{A}C + A\overline{C} = A \oplus C$. Karnaugh haritası ve POS ($(\overline{A}+\overline{C})(A+C)$) aynı sonucu verir.
- Beş değişkenli Karnaugh haritası
  - $E = 0$ ve $E = 1$ için iki ayrı dört değişkenli harita çizilir ve gruplar üç boyutlu düşünülür. Aynı konumdaki gruplar iki haritada da varsa $E$ terime girmez. Bu zor olduğu için tablo yöntemi daha kolaydır.
- NAND ve NOR ile çizim (ekrandan, 00:50:00)
  - $f = xy + yz = \overline{\overline{xy}\cdot\overline{yz}}$: iki NAND kapısının çıkışları üçüncü bir NAND kapısına girer.
  - $f = (x+y)(y+z) = \overline{\overline{x+y} + \overline{y+z}}$: iki NOR kapısının çıkışları üçüncü bir NOR kapısına girer.
- Kümeler
  - Küme, birbirinden farklı nesnelerin topluluğudur; liste ya da tanım ("$x$ öyle ki") ile gösterilir. Sonlu ve sonsuz kümeler, boş küme ($\emptyset$ ya da $\{\}$), evrensel küme (göreli; verilen bağlama göre seçilir).
  - $\emptyset$ ile $\{\emptyset\}$ farklıdır: ikincisi bir elemanlıdır.
  - Kardinalite (ekrandan, 01:15:00): $|\{1,2,3\}| = 3$, $|\{3,3,3,3,3\}| = 1$, $|\emptyset| = 0$, $|\{\emptyset, \{\emptyset\}, \{\emptyset, \{\emptyset\}\}\}| = 3$, $\{0,1,2,3,\dots\}$ sonsuzdur.
  - Alt küme, öz alt küme ($X \subset Y$, ama $Y \not\subseteq X$), eleman ($\in$). Alt küme mantık diliyle: $\forall x\,(x \in A \rightarrow x \in B)$.
  - Kuvvet kümesi: $n$ elemanlı kümenin $2^n$ alt kümesi vardır; $n$ bitlik doğruluk tablosundaki $2^n$ durumla aynı mantıktır.
  - İşlemler mantık bağlaçlarına karşılık gelir: birleşim = OR, kesişim = AND, tümleyen = NOT, simetrik fark = XOR ("ya da"), $X \oplus Y = \overline{X}Y + X\overline{Y}$. Fark $X - Y$: $X$'te olup $Y$'de olmayanlar.
  - Ayrık kümeler (kesişimi boş): "veya" ile seçimde toplama, "ve" ile seçimde çarpma kuralı kullanılır (lokanta menüsü örneği).
  - Küme özdeşlikleri Boole cebriyle aynıdır (ekrandan, 01:25:00): birleşme, değişme, dağılma, özdeşlik, tümleyen, sabit kuvvetlilik ($A \cup A = A$), sınır ($A \cup U = U$, $A \cap \emptyset = \emptyset$), yutma ($A \cup (A \cap B) = A$, $A \cap (A \cup B) = A$), çift tümleyen, De Morgan.
  - Kartezyen çarpım: $A \times B$ sıralı ikililerden oluşur, $|A \times B| = |A|\cdot|B|$. İlişkisel veritabanları bu kavrama dayanır.
  - İçerme-dışlama: $|A \cup B \cup C| = |A| + |B| + |C| - |A \cap B| - |A \cap C| - |B \cap C| + |A \cap B \cap C|$.
  - Bit dizisiyle küme: bir sözlüğe göre her cümle bit vektörüyle gösterilir; birleşim bit düzeyinde OR, kesişim AND ile bulunur.
- Kombinasyon ve seçme
  - $n$ elemandan $r$ eleman seçme $C(n, r)$, $r \le n$; örnek: $\binom{9}{2} = \frac{9 \cdot 8}{2 \cdot 1} = 36$ (ekrandan, 01:15:00).
  - $r > n$ durumunda yer seçilir: 4 mektup 6 kutuya $6^4 = 1296$ şekilde, her mektup ayrı kutuya ise $6 \cdot 5 \cdot 4 \cdot 3 = 360$ şekilde atılır.
- Diziler, toplam ve çarpım sembolleri (ekrandan, 01:30:00, 01:35:00)
  - Dizi, sıralı listeyi gösteren ayrık yapıdır: $s_n$, $n = 1, 2, 3, \dots$; $s_n = 1/n$ için $1, \tfrac12, \tfrac13, \dots$; $s_n = n^2 + 1$ için $2, 5, 10, \dots$. Artan/azalan dizi her $n$ için sağlanmalıdır; tek aksine örnek yeter. Alt dizi sırayı korur.
  - $\sum_{k=1}^{n} c = cn$. $\sum_{k=4}^{8} (-1)^k = 1$. $\sum_{i=1}^{4}\sum_{j=1}^{3} ij = \sum_{i=1}^{4} 6i = 60$.
- Karakter katarları
  - Run-length gösterimi, uzunluk, boş katar $\lambda$ (boşluk karakteri değildir), Kleene yıldızı $X^*$ (boş katar dahil bütün katarlar), $X^+$ (boş katar hariç), birleştirme (concatenation): uzunluklar toplanır. Alfabe, kelime, gramer zinciri biçimsel dillerin temelidir.
- Sayı sistemleri
  - İkili toplama tablosu (ekrandan, 01:40:00): $01 + 01 = 10$; $11 + 11 = 110$ olur, 2 bitlik saklamada en soldaki 1 taşmadır (overflow), işlemcide bayrakla tutulur.
  - İkiliden onaltılığa: sağdan dörder bit gruplanır. Onaltılıktan onluğa: basamaklar $16^0, 16^1, 16^2, \dots$ ile çarpılıp toplanır.
  - Onaltılık toplama ve çıkarma (ekrandan, 01:45:00): $23A_{16} + 8F_{16} = 2C9_{16}$; $23A_{16} - 8F_{16} = 1AB_{16}$ (komşudan 16'lık ödünç alınır).
- Bağıntılar
  - Bağıntı, Kartezyen çarpımın bir alt kümesidir; $xRy$ diye de yazılır. Tanım kümesi (domain) ve değer kümesi (range) ikililerin birinci ve ikinci elemanlarından oluşur.
  - Yansıma (refleksif), non-refleksif, irrefleksif; simetrik, antisimetrik; geçişken (transitif).
  - Bağıntının tersi ($R^{-1}$, ikililerin yer değiştirmesi) ve kuvvetleri ($R^2 = R \circ R$, $R^3$, ...).
  - Denklik bağıntısı: refleksif + simetrik + transitif. Kısmi sıralama: refleksif + antisimetrik + transitif; Hasse diyagramıyla gösterilir.
  - Bağıntı matrisi: tanım kümesi satırlarda, değer kümesi sütunlarda; ilişki varsa 1, yoksa 0. Özellikler iç içe döngülerle kontrol edilir.
  - Geçişken kapanış için Warshall algoritması: $W[i][j] = W[i][j] \lor (W[i][k] \land W[k][j])$, üç iç içe döngü, $n^3$ adım (ekrandan, 02:30:00).
  - Boole matris çarpımı: kişi-dil matrisi $M$ ile $M^T$ çarpılınca "kim kiminle konuşabilir" matrisi elde edilir (ekrandan, 02:35:00).
- Fonksiyonlar (ekrandan, 02:40:00, 02:45:00)
  - Fonksiyon, bağıntının özel bir şeklidir: tanım kümesindeki her eleman tam bir elemanla eşleşir; değer kümesindeki bir elemana birden çok eleman gelebilir.
  - Birebir (one-to-one): her görüntüye en çok bir eleman gelir ($2^x$ birebir, $x^2$ değil). Örten (onto): değer kümesinde boşta eleman kalmaz. Birebir ve örten (bijection) ise ters fonksiyon vardır.
  - Ters fonksiyon: $x$ ile $y$ yer değiştirilir, $y$ yalnız bırakılır: $y = ax + b \Rightarrow y = \frac{x-b}{a}$; $y = x + 1 \Rightarrow y = x - 1$.
  - Bileşke $f \circ g$: önce içteki, sonra dıştaki uygulanır; değişme özelliği yoktur. $f(x) = 2^x$, $g(x) = \log_2 x$ birbirinin tersi olduğu için $f \circ g = g \circ f = x$.
  - Katarın tersi, taban ($\lfloor\,\rfloor$, aşağı yuvarlama, $\lfloor 8.3 \rfloor = 8$) ve tavan ($\lceil\,\rceil$, yukarı yuvarlama) fonksiyonları.

## Hocanın Özellikle Vurguladığı Kısımlar

- POS biçimine geçerken gruplar ters yazılır
  - 0'lar 1 gibi, 1'ler 0 gibi düşünülür: grupta 0 değerinde sabit kalan değişken kendisi, 1 değerinde sabit kalan değişken tümleyeniyle yazılır. Parantez içinde toplama, parantezler arasında çarpma kullanılır.
  - SOP ve POS ile bulunan sonuçlar görünüşte farklı olsa da aynı fonksiyondur; cebirle açılınca aynı ifadeye varılır.
- Sınav sorusu tipi
  - Sorular ya doğrudan bir fonksiyon (örneğin $\Sigma(1,3,4,6)$) verilerek ya da bir senaryo metniyle sorulur. Metinden lojik şema, doğruluk tablosu, fonksiyon, istenen yöntemle (Boole kuralları ya da Karnaugh, SOP ya da POS) sadeleştirme yapılır.
- Bağıntı özelliklerinde dikkat
  - Non-refleksif bir bağıntı refleksif olamaz; refleksifliği bozmak için tek aksine örnek yeter. Hiçbir $(x,x)$ yoksa bağıntı irrefleksiftir.
  - Transitiflikte sık yapılan hata: $(4,2)$ varken 2 ile başlayan bir ikili yoksa koşul bozulmaz; yalnız $(x,y)$ ve $(y,z)$ birlikte varken $(x,z)$ aranır. Boş bağıntı transitiftir.
  - Simetrik, antisimetrik, sıralama ve transitiflik örneklerinin kitaptaki çözümlü örneklerle çalışılması önerildi.
- Sayı sistemleri
  - İkili, sekizli, onaltılı dönüşümler ve onaltılı toplama/çıkarma sınavda sorulabilir.

## Kısa Tekrar Notları

- Analiz: giriş/çıkış sayısı, $2^n$ doğruluk tablosu, fonksiyon, sadeleştirme, devre.
- SOP = mintermler, $\Sigma$, 1'ler gruplanır, NAND ile kurulur. POS = maxtermler, $\Pi$, 0'lar gruplanır, NOR ile kurulur.
- Gray kod: komşu kodlar tek bit farklı; 3 bitte $0,1,3,2,6,7,5,4$.
- $\Sigma(1,3,4,6) = A \oplus C$.
- $\emptyset \ne \{\emptyset\}$; kuvvet kümesi $2^n$ elemanlı.
- Birleşim = OR, kesişim = AND, simetrik fark = XOR.
- $|A \times B| = |A|\cdot|B|$.
- $23A_{16} + 8F_{16} = 2C9_{16}$, $23A_{16} - 8F_{16} = 1AB_{16}$.
- Denklik: R + S + T. Kısmi sıralama: R + AS + T.
- Hasse diyagramı: döngüler ve geçişkenlik kenarları silinir.
- Warshall: $W[i][j] \leftarrow W[i][j] \lor (W[i][k] \land W[k][j])$, $O(n^3)$.
- Ters fonksiyon için birebir ve örten olmak gerekir.
- $f \circ g \ne g \circ f$ (genelde).

## Detaylı Açıklamalar

- SOP'tan NAND devresine geçiş
  - $f = \sum$ çarpım terimleri olsun. $f = \overline{\overline{f}}$ yazılır; içteki tümleyen De Morgan ile $\overline{P_1}\cdot\overline{P_2}\cdots$ olur. Her $\overline{P_i}$ bir NAND kapısıdır, dıştaki tümleyenle birlikte bunların çarpımı da bir NAND kapısıdır. Örneğin $f = xy + yz = \overline{\overline{xy}\cdot\overline{yz}}$ (ekrandan, 00:50:00).
  - POS için aynı mantık NOR kapısıyla işler: $f = (x+y)(y+z) = \overline{\overline{x+y} + \overline{y+z}}$.
- Dört değişkenli örnekte POS'tan SOP'a dönüş (ekrandan, 00:25:00)
  - $f = (A+B)(\overline{A}+B)D = (A\overline{A} + AB + \overline{A}B + B)D$. $A\overline{A} = 0$, $B \cdot B = B$. $B$ parantezine alınca $B(1 + A + \overline{A})D = BD$ olur.
- Jüri senaryosu (ekrandan, 00:30:00, 00:35:00, 01:05:00)
  - Dört jüri üyesinin ağırlıkları $20, 25, 15, 40$; toplam en az 65 ise geçer. Doğruluk tablosu 16 satırdır; derste $1110$ satırının toplamı 60 olduğu için 0 olduğu bir öğrencinin uyarısıyla düzeltildi.
  - Hocanın haritasında 1'ler $0101, 1101, 1111, 1011$ hücrelerindeydi. İki ikili grup: $B\overline{C}D$ ve $ACD$; SOP $f = B\overline{C}D + ACD$, NAND biçimi $f = \overline{\overline{B\overline{C}D}\cdot\overline{ACD}}$.
  - 0'ların gruplanmasıyla POS $f = D(A+B)(A+\overline{C})(B+C)$, NOR biçimi $f = \overline{\overline{D} + \overline{A+B} + \overline{A+\overline{C}} + \overline{B+C}}$.
  - POS cebirle açılınca $ABD + ACD + B\overline{C}D$ çıktı; hoca fazla görünen $ABD$ teriminin konsensüs kuralıyla gideceğini söyledi.
  - <!-- BELİRSİZ: Karede B'nin ağırlığı el yazısında "23" gibi görünüyor; altyazıda 25 deniyor. 25 alındı. -->
- Ders sonrası notlar
  - Jüri örneğinde $0111$ satırı ($B + C + D = 25 + 15 + 40 = 80$) 65'ten büyük olduğu için 1 olmalıdır; hocanın haritasında bu hücre 0 kalmıştır. Doğru fonksiyon $\Sigma(5,7,11,13,15) = BD + ACD = D(A+B)(B+C)$ olur (python ile doğrulandı).
  - Hocanın haritasına göre çıkan $ABD + ACD + B\overline{C}D$ ifadesinde $ABD$ gerçekten fazladır: konsensüs teoremi $XY + \overline{X}Z + YZ = XY + \overline{X}Z$ ile ($X = C$, $Y = AD$, $Z = BD$) $ABD$ düşer ve $ACD + B\overline{C}D$ kalır.
  - Hoca Warshall algoritmasının bağıntıyı refleksif, simetrik ve transitif hale getirdiğini söyledi; doğrusu algoritma yalnız geçişken (transitif) kapanışı verir. Örnekte sonuç matrisinde $(b,b)$ 0 kalır.
- Warshall örneği (ekrandan, 02:30:00)
  - $R = \{(b,a),(b,c),(c,a),(c,d),(d,c),(a,d)\}$ geçişken değildir. Satırlar ve sütunlar $a, b, c, d$ sırasıyla: $W_0$ satırları $a: 0001$, $b: 1010$, $c: 1001$, $d: 0010$. $k = 1, \dots, 4$ adımlarından sonra $W_4$ satırlarının her biri $1011$ olur (python ile hesaplandı).
- Kişi-dil matrisi (ekrandan, 02:35:00)
  - $A = \{a_1,\dots,a_6\}$ kişiler, $B = \{b_1,\dots,b_5\}$ diller; $M$ 6×5'lik matristir. $M^T$ "hangi dil kimlerce konuşuluyor" sorusunu cevaplar. $M \cdot M^T$ (Boole çarpımı) 6×6'lık "kim kiminle konuşabilir" matrisidir. Örneğin $a_1$, $a_2$, $a_4$ ve $a_6$ ile konuşabilir; $a_3$ ile $a_5$'in ortak dili yoktur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
