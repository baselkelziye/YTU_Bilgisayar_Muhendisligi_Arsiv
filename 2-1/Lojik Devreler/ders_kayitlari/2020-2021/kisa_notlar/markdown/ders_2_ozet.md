# Ders 2 Çalışma Özeti: Lojik Kapılar, Boole Cebri ve Kanonik Biçimler

## Genel Konular

- Lojik devrelerin temeli
  - Lojik devreler ikili (binary) işaretler ve ikili kodlanmış veriler üzerinde çalışır; matematiksel temeli Boole cebridir.
  - Boole cebri, kuralları bilinen cebire benzeyen ama yalnız `0` ve `1` değerlerini kullanan, kendine özgü aksiyom ve teoremleri olan bir cebirdir.
  - George Boole ikili sistemlerin kurallarını 19. yüzyılda matematiksel olarak ifade etmiştir; De Morgan ve Huntington'ın eklemeleri ve Shannon'ın Boole cebrini kontaklı anahtarlı devrelere uyarlamasıyla bugünkü hâline gelmiştir.
- Üç temel işlem: VE, VEYA, DEĞİL
  - VE (AND): $z = a \cdot b$; yalnız iki giriş de `1` iken çıkış `1` olur. Anahtar karşılığı seri bağlı iki anahtardır.
  - VEYA (OR): $z = a + b$; girişlerden en az biri `1` ise çıkış `1`, yalnız `00` durumunda `0` olur. Anahtar karşılığı paralel bağlı iki anahtardır.
  - DEĞİL (NOT, tümleme): tek girişlidir, $z = \overline{a} = a'$; `0`'ı `1`'e, `1`'i `0`'a çevirir.
  - Her kapı için doğruluk tablosu, anahtarlı devre karşılığı ve zaman diyagramı çizilmiştir.
- Türetilmiş işlemler
  - Tümleyen VE (TVE, NAND): $z = \overline{a \cdot b}$; AND'in tersidir, yalnız `11` için `0` verir.
  - Tümleyen VEYA (TVEYA, NOR): $z = \overline{a + b}$; OR'un tersidir, yalnız `00` için `1` verir.
  - YA DA (XOR, Exclusive OR): $z = a \oplus b = \overline{a}b + a\overline{b}$; girişler farklıysa `1`, aynıysa `0` verir.
  - Eşdeğerlik (TYA DA, XNOR): $z = \overline{a \oplus b} = \overline{a}\,\overline{b} + ab$; girişler aynıysa (`00`, `11`) `1` verir. Adı bu eşdeğerlik kontrolünden gelir.
- Temel lojik işlemlerin kümeler cebriyle gösterilişi
  - VE işlemi kesişime ($A \cap B \leftrightarrow A \cdot B$), VEYA birleşime ($A \cup B \leftrightarrow A + B$), DEĞİL tümleyene karşılık gelir.
  - Evrensel küme `1`, boş küme `0` ile gösterilir: $A + \overline{A} = 1$, $A \cdot \overline{A} = 0$, $1 + A = 1$, $1 \cdot A = A$, $0 + A = A$, $0 \cdot A = 0$.
- Boole cebri aksiyomları
  - Aksiyom doğru kabul edilen önermedir; teorem doğruluğu aksiyomlar yardımıyla ispat edilebilen önermedir.
  - 1: $a \neq 0 \Rightarrow a = 1$, $a \neq 1 \Rightarrow a = 0$ (değişken yalnız iki değerden birini alır).
  - 2: $1 + 1 = 1$, $0 \cdot 0 = 0$. 3: $0 + 0 = 0$, $1 \cdot 1 = 1$.
  - 4: Biri doğru biri yanlış iki önerme VEYA ile bağlıysa sonuç doğru, VE ile bağlıysa sonuç yanlıştır ($1 + 0 = 1$, $1 \cdot 0 = 0$).
- Boole cebri teoremleri (ekrandan, 00:50:00, 00:55:00, 01:15:00)
  - Değişme: $a + b = b + a$, $a \cdot b = b \cdot a$.
  - Birleşme: $a + b + c = (a+b) + c = a + (b+c)$, $a \cdot b \cdot c = (a \cdot b) \cdot c = a \cdot (b \cdot c)$.
  - Dağılma: $a \cdot (b + c) = ab + ac$ ve Boole cebrine özgü $a + bc = (a+b)(a+c)$.
  - Değişkende fazlalık: $a + a = a$, $a \cdot a = a$.
  - Yutma: $a + ab = a$, $a(a+b) = a$.
  - İşlemde fazlalık: $\overline{\overline{a}} = a$.
  - De Morgan: $\overline{a + b + c + \dots} = \overline{a} \cdot \overline{b} \cdot \overline{c} \cdots$ ve $\overline{a \cdot b \cdot c \cdots} = \overline{a} + \overline{b} + \overline{c} + \dots$
  - Sabit: $a + \overline{a} = 1$, $a \cdot \overline{a} = 0$. Etkisizlik: $0 + a = a$, $1 \cdot a = a$. Yutan sabit: $1 + a = 1$, $0 \cdot a = 0$.
  - Ek kurallar: $(a + \overline{b}) \cdot b = ab$, $a\overline{b} + b = a + b$.
- Shannon teoremi (açılım)
  - Bir fonksiyon bir değişkene göre ikiye ayrılabilir: $f(x_1, \dots, x_n) = \overline{x_1} \cdot f(0, x_2, \dots, x_n) + x_1 \cdot f(1, x_2, \dots, x_n)$.
  - Çarpım biçimi: $f = [x_1 + f(0, x_2, \dots, x_n)] \cdot [\overline{x_1} + f(1, x_2, \dots, x_n)]$.
  - Açılım bütün değişkenlere uygulanınca fonksiyon minterm (ya da maxterm) cinsinden yazılmış olur.
- Boole fonksiyonu ve kanonik biçimler
  - Boole fonksiyonu: $x_1, \dots, x_n$ değişkenlerine ve sabitlere VE, VEYA ve tümleme uygulanarak elde edilen $n$ değişkenli fonksiyondur.
  - $n$ değişken için $2^n$ minterm ve $2^n$ maxterm vardır (2 değişkende 4, 3 değişkende 8).
  - Minterm (küçük $m_i$): satırda `0` olan değişken tümlenerek, `1` olan olduğu gibi VE'lenir. Maxterm (büyük $M_i$): `0` olan değişken olduğu gibi, `1` olan tümlenerek VEYA'lanır.
  - Minimum terimler kanonik biçimi: fonksiyonun `1` olduğu satırların mintermlerinin toplamı, $\Sigma$ ile gösterilir (çarpımlar toplamı).
  - Maksimum terimler kanonik biçimi: fonksiyonun `0` olduğu satırların maxtermlerinin çarpımı, $\Pi$ ile gösterilir (toplamlar çarpımı).
- Kanonik biçimler arasında dönüşüm
  - $\overline{m_i} = M_i$ olduğundan, $\Sigma$ biçimde kullanılmayan indisler $\Pi$ biçimin indisleridir: $\Sigma(1,3,5,7) = \Pi(0,2,4,6)$.
- Kanonik ifadenin kapılarla gerçeklenmesi
  - Çarpımlar toplamı: girişlerin tümleyenleri NOT kapılarıyla üretilir, her minterm bir VE kapısıyla, sonuç bunların hepsini toplayan bir VEYA kapısıyla elde edilir.
  - Toplamlar çarpımı: her maxterm bir VEYA kapısıyla, sonuç bunları çarpan bir VE kapısıyla elde edilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Boole cebrinde dağılma özelliği iki yönlüdür.
  - Bilinen cebirdeki $a(b+c) = ab + ac$ yanında toplamanın çarpma üzerine dağılması $a + bc = (a+b)(a+c)$ da geçerlidir; hoca bu ifadeyi tahtada yıldızla işaretleyip "buna da dikkat" demiştir.
- De Morgan kuralı en önemli kurallardan biridir.
  - Tümleme parantezin dışına çıkarken her değişken tümlenir ve işlem değişir (VEYA VE'ye, VE VEYA'ya döner). $\overline{a+b}$, $\overline{a} + \overline{b}$'ye eşit değildir; $\overline{a}\,\overline{b}$'ye eşittir.
- Zaman diyagramlarında çıkış, girişlerin değiştiği her noktada ayrı ayrı belirlenir.
  - AND çıkışı yalnız iki girişin aynı anda `1` olduğu aralıklarda `1` olur; OR çıkışı ise yalnız ikisi de `0` iken `0` olur, bu yüzden `1` süresi daha uzundur.
- Mintermde `1` satırları, maxtermde `0` satırları alınır.
  - Minterm açılımında fonksiyon değeri çarpan olarak durur, `0` olan terim düşer. Maxterm açılımında fonksiyon değeri toplanır; değeri `1` olan parantez `1` olur ve çarpımı etkilemez, bu yüzden yalnız `0` satırları alınır.
- Doğruluk tablosu verildiğinde fonksiyon iki kanonik biçimde de yazılabilir, sonra teoremlerle indirgenebilir.

## Kısa Tekrar Notları

- AND: `11` → `1`. OR: `00` → `0`. NOT: tersler.
- NAND = AND'in tersi, NOR = OR'un tersi.
- XOR: $\overline{a}b + a\overline{b}$, farklılık. XNOR: $\overline{a}\,\overline{b} + ab$, eşdeğerlik.
- Kesişim ↔ VE, birleşim ↔ VEYA, tümleyen ↔ DEĞİL; evrensel küme `1`, boş küme `0`.
- $a + bc = (a+b)(a+c)$, $a + ab = a$, $a(a+b) = a$, $a + a = a$.
- De Morgan: $\overline{a+b} = \overline{a}\,\overline{b}$, $\overline{ab} = \overline{a} + \overline{b}$.
- Shannon: $f = \overline{x_1} f(0,\dots) + x_1 f(1,\dots)$ ve $f = [x_1 + f(0,\dots)][\overline{x_1} + f(1,\dots)]$.
- $n$ değişken → $2^n$ minterm. $m_i$: `0` olan tümlenir. $M_i$: `1` olan tümlenir.
- $\Sigma$ = mintermlerin toplamı (fonksiyonun `1` satırları), $\Pi$ = maxtermlerin çarpımı (fonksiyonun `0` satırları).
- $\overline{m_i} = M_i$; $\Sigma(1,3,5,7) = \Pi(0,2,4,6)$.
- $ab + \overline{a}c = \Sigma(1,3,6,7) = \Pi(0,2,4,5)$.

## Detaylı Açıklamalar

- **Kapıların anahtarlı devre karşılığı.** AND kapısı, bir gerilim kaynağı, seri bağlı iki anahtar ($a$, $b$) ve bir lamba (LED) ile modellenir. Anahtarın kapalı olması `1`, açık olması `0`; lambanın yanması `1`, yanmaması `0` kabul edilir. Seri devrede lamba yalnız iki anahtar birlikte kapalıyken yanar, bu da $z = ab$'dir. OR kapısında anahtarlar paraleldir; biri kapalı olunca akım geçer ve lamba yanar. NOT için basıldığında devreyi açan, bırakıldığında kapatan bir anahtar düşünülür. Elektriksel olarak `1` ve `0` belli gerilim seviyeleriyle (örneğin 5 V ve 0 V) temsil edilir; zaman diyagramlarında bu değerler kare dalga biçiminde çizilir (ekrandan, 00:15:00, 00:20:00, 00:25:00).

- **Kümeler cebri bağlantısı.** Küme, en az bir ortak özelliği olan elemanların topluluğudur. Venn şemasında iki kümenin ortak bölgesi $A \cap B$, VE işlemine ($A \cdot B$); iki kümenin tamamı $A \cup B$, VEYA işlemine ($A + B$) karşılık gelir. Bir kümenin dışı tümleyenidir. Bir küme ile tümleyeni evrensel kümeyi oluşturur, bu yüzden $A + \overline{A} = 1$; ortak noktaları olmadığı için $A \cdot \overline{A} = 0$. Evrensel küme ile birleşim yine evrensel kümedir ($1 + A = 1$), kesişim ise $A$'nın kendisidir ($1 \cdot A = A$). Boş küme ile birleşim $A$'yı, kesişim boş kümeyi verir (ekrandan, 00:40:00).

- **Yutma özelliğinin ispatı.** $a + ab$ ifadesinde $a$ ortak paranteze alınır: $a(1 + b)$. $1 + b = 1$ olduğu için sonuç $a$'dır. $a(a+b)$ dağıtılınca $aa + ab = a + ab$ elde edilir; bu da önceki sonuca göre $a$'dır (ekrandan, 00:55:00). Benzer biçimde $(a + \overline{b})b = ab + b\overline{b} = ab$ ve $a\overline{b} + b = (a + b)(\overline{b} + b) = a + b$ bulunur.

- **Sadeleştirme örneği.** Hoca $ab + \overline{a}c + bc$ ifadesinin $ab + \overline{a}c$'ye eşit olduğunu göstermeyi sınıfa alıştırma olarak vermiş, ipucu olarak $bc$ terimini $(a + \overline{a})$ ile çarpmayı önermiştir: $bc(a + \overline{a}) = abc + \overline{a}bc$. Sonra $ab$ ile $abc$ birlikte $ab(1 + c) = ab$, $\overline{a}c$ ile $\overline{a}bc$ birlikte $\overline{a}c(1 + b) = \overline{a}c$ olur. Sonuç $ab + \overline{a}c$'dir. <!-- BELİRSİZ: bu anın karesi boş; ara adımlar altyazıdaki "A artı A üstü", "bir artı" ifadelerinden kuruldu. -->

- **Shannon açılımı ile minterm biçimi.** Shannon teoremi önce $x_1$'e, sonra her parçada $x_2$'ye ve böylece bütün değişkenlere uygulanır. Sonunda $f(x_1, \dots, x_n) = \overline{x_1}\,\overline{x_2}\cdots\overline{x_n} \cdot f(0,0,\dots,0) + \overline{x_1}\,\overline{x_2}\cdots x_n \cdot f(0,0,\dots,1) + \dots + x_1 x_2 \cdots x_n \cdot f(1,1,\dots,1)$ elde edilir (ekrandan, 01:40:00). Her minterm, o satırdaki fonksiyon değeriyle çarpılır; değer `1` ise minterm ifadede kalır, `0` ise düşer. Örnek: $f(a,b,c) = ab + \overline{a}c$ için doğruluk tablosu `000`→0, `001`→1, `010`→0, `011`→1, `100`→0, `101`→0, `110`→1, `111`→1'dir. Böylece $f = \overline{a}\,\overline{b}c + \overline{a}bc + ab\overline{c} + abc = \Sigma(1,3,6,7)$ olur (ekrandan, 01:45:00).

- **Maxterm biçimi.** Shannon'ın çarpım biçimi bütün değişkenlere uygulanınca $f(a,b,c) = [a+b+c+f(0,0,0)] \cdot [a+b+\overline{c}+f(0,0,1)] \cdots [\overline{a}+\overline{b}+\overline{c}+f(1,1,1)]$ elde edilir (ekrandan, 01:55:00). Burada fonksiyon değeri toplandığı için değeri `1` olan parantez `1` olur ve çarpımdan düşer; yalnız `0` satırları kalır. $f = ab$ için `00`, `01`, `10` satırları `0` olduğundan $ab = (a+b)(a+\overline{b})(\overline{a}+b) = \Pi(0,1,2)$ (ekrandan, 01:50:00). $f = ab + \overline{a}c$ için `0` satırları 0, 2, 4, 5'tir: $f = (a+b+c)(a+\overline{b}+c)(\overline{a}+b+c)(\overline{a}+b+\overline{c}) = \Pi(0,2,4,5)$.

- **Kanonik biçimler arasında dönüşüm.** $f(a,b,c) = \Sigma(1,3,5,7) = m_1 + m_3 + m_5 + m_7$ verilsin. Tümleyen fonksiyon $f$'nin `0` olduğu yerlerde `1` olur: $\overline{f} = \Sigma(0,2,4,6) = m_0 + m_2 + m_4 + m_6$. İki tarafın tümleyeni alınıp De Morgan uygulanınca $f = \overline{m_0} \cdot \overline{m_2} \cdot \overline{m_4} \cdot \overline{m_6}$ olur. $\overline{m_0} = \overline{\overline{a}\,\overline{b}\,\overline{c}} = a + b + c = M_0$ olduğu gibi her $i$ için $\overline{m_i} = M_i$'dir. Sonuç: $\Sigma(1,3,5,7) = \Pi(0,2,4,6)$ (ekrandan, 02:05:00).

- **Doğruluk tablosundan fonksiyon yazma ve kapılarla gerçekleme.** Doğruluk tablosunda `1` satırları 0, 1, 4, 5 olan bir fonksiyon için çarpımlar toplamı $f = \overline{a}\,\overline{b}\,\overline{c} + \overline{a}\,\overline{b}c + a\overline{b}\,\overline{c} + a\overline{b}c = \Sigma(0,1,4,5)$, toplamlar çarpımı $f = (a+\overline{b}+c)(a+\overline{b}+\overline{c})(\overline{a}+\overline{b}+c)(\overline{a}+\overline{b}+\overline{c}) = \Pi(2,3,6,7)$ olarak yazılır (ekrandan, 02:10:00). Çarpımlar toplamının devresinde $a$, $b$, $c$ girişlerinin tümleyenleri NOT kapılarıyla üretilir, dört minterm dört adet üç girişli AND kapısıyla elde edilir, çıkışlar dört girişli bir OR kapısında birleştirilir. Toplamlar çarpımında dört adet üç girişli OR kapısının çıkışları dört girişli bir AND kapısında çarpılır. İki devre aynı fonksiyonu verir (ekrandan, 02:15:00). Kapıların sayfada alt alta ya da yan yana çizilmesinin bir anlamı yoktur; kapı devrelerinde anahtarlardaki gibi seri-paralel kavramı yoktur, önemli olan çıkışların hangi kapıda birleştirildiğidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
