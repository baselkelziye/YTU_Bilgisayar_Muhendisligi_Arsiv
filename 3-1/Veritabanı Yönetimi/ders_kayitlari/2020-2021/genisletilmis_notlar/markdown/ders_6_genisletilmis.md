# Ders 6 Genişletilmiş Notu: İlişkisel Cebir: Join Türleri, Bölme, Kümeleme Fonksiyonları ve Öğrenci Veritabanı Sorguları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. İlişkisel Cebir ve SQL
- 2. Tek Tablo Operatörlerinin Hatırlatılması
- 3. İki Tablo Operatörlerine Genel Bakış
- 4. Küme İşlemleri ve Yeniden Adlandırma
- 5. Kartezyen Çarpım ve Theta-Join
- 6. Natural Join ve Outer Join'ler
- 7. Semijoin ve Antijoin
- 8. SQL Join Şemaları ve Kesişim ile Join Farkı
- 9. Bölme (Division)
- 10. Kümeleme Fonksiyonları ve Gruplama
- 11. Cebirin Özellikleri ve Tam Küme
- 12. Öğrenci Kayıt Veritabanı ve Gereksiz Join Hatası
- 13. Seçim ve İzdüşüm Sorguları
- 14. Sıralama, Yeniden Adlandırma ve Genişletme
- 15. Gruplama Sorguları
- 16. En Çok A Notu Verilen Şube
- 17. Birleşim ve Kartezyen Çarpım Sorguları
- Örnek Sorular

## 1. İlişkisel Cebir ve SQL

Bu derste ilişkisel cebirin temel operatörleri tamamlanır ve bir örnek veritabanı üzerinde sorgular yazılır. İlişkisel cebir ve SQL ikisi de sorgulama dilidir, ama bakış açıları farklıdır. SQL son kullanıcıya bakar: kullanıcı ne istediğini söyler. İlişkisel cebir makineye daha yakındır: neyin istendiğinin yanında verinin nasıl erişileceğini de daha ayrıntılı ifade etmeye imkân verir.

Konuların sırası değiştirilebilir; önce SQL sonra ilişkisel cebir de anlatılabilir. Derste çoğu kitaptaki klasik sıra izlenir. İlişkisel cebiri anlayıp yazabilmek SQL'e çok kolaylık sağlar, çünkü SQL'in altyapısı budur. SQL yazarken buna ek olarak dilin sözdizimine hâkim olmak gerekir. SQL'in standart tanımı tektir, ama gerçekleştirimi farklı veritabanlarında farklıdır: bir sistemde çalışan sorgu başka bir sistemde çalışmayabilir. Hoca bu yüzden tek bir veritabanında uzmanlaşmanın en kârlı yol olduğunu söyledi.

## 2. Tek Tablo Operatörlerinin Hatırlatılması

Tek tablo operatörleri bir tablo içinde yapılan işlemlerdir. En çok seçim (select) ve izdüşüm (project) kullanılır; bunlara kümeleme fonksiyonları ve gruplama eklenir. Yeniden adlandırma (rename) ve genişletme (extend) daha seyrek gerekir; yeniden adlandırma özellikle natural join sırasında işe yarar.

### 2.1 Seçim (yatay seçim)

Seçim operatörü $\sigma$ ile gösterilir: $\sigma_p(r) = \{t \mid t \in r \text{ and } p(t)\}$. $r$ tablosundan $p$ yüklemini sağlayan $t$ satırları (tuple) seçilir. Yüklem AND, OR ve NOT ile kurulan bir ifadedir; çoğu zaman bir ya da birkaç koşuldan oluşur. Hoca yüklem yerine "filtre" sözcüğünü de kullandı.

Ekrandaki örnekte (ekrandan, 00:20:00) $R(A,B,C,D)$ tablosunda $(\alpha,\alpha,1,7)$, $(\alpha,\beta,5,7)$, $(\beta,\beta,12,3)$, $(\beta,\beta,23,10)$ satırları vardır. $\sigma_{A=B \wedge D>5}(r)$ sonucu $(\alpha,\alpha,1,7)$ ve $(\beta,\beta,23,10)$ olur.

### 2.2 İzdüşüm (dikey seçim)

İzdüşüm $\pi_{A_1,\dots,A_k}(r)$ ile gösterilir. Burada yüklem yoktur; yalnız istenen nitelikler yazılır. Tabloda on nitelik varsa ve bunlardan üçü ilgilendiriyorsa izdüşüm yapılır.

> **Hocanın vurgusu:** İlişkisel cebir küme esaslı olduğu için izdüşümde tekrar eden satırlar atılır. Önceki dersteki örnekte $A$ ve $C$ seçilince $(\alpha,1)$ iki kez geçtiği için satır sayısı bir azalmıştı. Gerçek veritabanında aynı izdüşüm yapılırsa tekrarlar atılmaz ve dört satır görülür. Küme teorisi ile gerçek sistem arasındaki en önemli fark budur.

### 2.3 Kümeleme fonksiyonlarına ilk bakış

Kümeleme (aggregate) fonksiyonları süslü $\mathcal{F}$ ile gösterilir. $\mathcal{F}$'nin sağına fonksiyon yazılır: eleman sayısı, toplam, ortalama gibi. Fonksiyonun hangi nitelik üzerinde çalışacağı parantez içinde yazılır: COUNT SID, AVERAGE Salary gibi. $\mathcal{F}$'nin soluna bir şey yazılmazsa fonksiyon bütün tablo üzerinde, kısıtlama olmadan çalışır. Soluna nitelik yazılırsa tablo o niteliklere göre gruplanır ve fonksiyon her grup için ayrı çalışır; "her departmandaki ortalama maaş" böyle bir sorgudur. Ayrıntılar Bölüm 10'dadır.

## 3. İki Tablo Operatörlerine Genel Bakış

Ekrandaki listede iki tablo operatörleri şunlardır (ekrandan, 00:15:00):

- Birleşim (union): $\cup$
- Kesişim (intersection): $\cap$
- Fark (set difference): $-$
- Bölme (division): $\div$
- Çarpım (product): $\times$
- Theta-join: $\bowtie_p$
- Natural join: $*$ ya da $\bowtie$
- Semijoin: $\ltimes$
- Antijoin: $\triangleright$
- Full, left ve right outer join: kelebek işaretinin iki yanına, sola ya da sağa çentik konan biçimleri

Hoca bunların gerçekte üç dört temel operatöre indiğini, diğerlerinin bunlardan türediğini söyledi. Asıl kazanılması gereken beceri yatay seçim, dikey seçim ve join'in hangi tablolar üzerinde yapılacağını sezmektir.

Genel tanımlar kısaca şöyledir. Birleşim, kesişim ve fark iki kümenin birleşimi, kesişimi ve farkıdır. Bölmede sol tablonun bazı niteliklerini dışlayıp kalan sütun alınır, ama bu sırada bir "bölme" koşulu uygulanır; anlaşılması ve kullanılması en zor operatör budur. Çarpım iki tablonun bütün satırlarını eşleştirir. Join, kartezyen çarpımdan sonra bir koşula göre anlamlı satırları seçer:

- Theta-join bir yüklem (predicate, $p$) içerir.
- Natural join yüklem yazmaz; yüklem iki tabloda aynı adı taşıyan nitelikler üzerinden varsayılır.
- Semijoin sol tablonun sağ tabloyla eşleşen satırlarını verir. Join'de iki tablonun nitelikleri birlikte çıkarken semijoin'de yalnız sol tablonunkiler çıkar.
- Antijoin sol tablonun sağ tabloyla eşleşmeyen satırlarını verir.
- Left outer join eşleşen satırlara ek olarak sol tablonun eşleşmeyen satırlarını da verir; sağ taraf NULL olur. Right outer join aynısını sağ tablo için yapar. Full outer join iki tablonun eşleşmeyen satırlarını birlikte verir.

Hoca bütün veritabanlarında perde arkasında dönen işlerin bu operatörler olduğunu söyledi: arkada bir küme vardır ve bu operatörler o küme üzerinde çalışır.

## 4. Küme İşlemleri ve Yeniden Adlandırma

### 4.1 Birleşim, kesişim ve fark

Birleşimde hem $r$'de hem $s$'de bulunan satırlar bir araya getirilir. Bunun için iki tablonun uyumlu (compatible) olması gerekir: aynı sayıda niteliğe sahip olmalı ve karşılıklı niteliklerin alanları (domain) aynı olmalıdır. Hoca bu noktada nitelik adlarının aynı olmasının şart olmadığını, alanların aynı olmasının yeterli olduğunu söyledi; Bölüm 17'deki örnekte ise adların da yeniden adlandırma ile eşitlendiği görülür.

Kesişimde iki tabloda da bulunan ortak satırlar alınır; yine uyumluluk gerekir. Fark işlemi $r - s = \{t \mid t \in r \text{ and } t \notin s\}$ ile tanımlanır: $r$'den, $s$'de de bulunan satırlar çıkarılır. Bir bakıma $r$'den $r \cap s$ çıkarılır. Ekrandaki örnekte (ekrandan, 00:05:00) $r(A,B) = \{(\alpha,1), (\alpha,2), (\beta,1)\}$ ve $s(A,B) = \{(\alpha,2), (\beta,3)\}$ için $r - s = \{(\alpha,1), (\beta,1)\}$ olur.

### 4.2 En az ve en çok satır sayısı alıştırması

Hoca her operatör için sonucun en az ve en çok kaç satır olabileceğini düşünmenin operatörü anlamak için iyi bir alıştırma olduğunu söyledi.

- Seçimde en az sıfır satır (boş tablo) çıkar; yüklem hiçbir satırı elemezse tablonun tamamı çıkar.
- İzdüşümde tablo boş değilse en az bir satır çıkar: bütün satırlar seçilen niteliklerde aynıysa hepsi tek satıra düşer. En çok tablo satır sayısı kadar çıkar.
- Birleşimde en çok iki tablonun satır sayılarının toplamı kadar satır çıkar. Örnekteki $r$ (3 satır) ve $s$ (2 satır) için en çok 5 olabilirdi; $(\alpha,2)$ iki tabloda da olduğu için 4 satır çıkmıştır. Hoca bunun kâğıt üzerindeki küme hesabı olduğunu, makinede union yapılınca tekrarların gösterileceğini ve 5 satır görüleceğini söyledi.
- Kesişimde en az boş tablo, en çok küçük tablo kadar satır çıkar: küçük tablonun bütün satırları büyük tabloda da varsa.

> **Ders sonrası not:** Hoca birleşimin en az satır sayısını tekrarlar nedeniyle "bir" olarak söyledi. Küme esaslı cebirde bir tablo kendi içinde tekrar satır içermediğinden, birleşimin en az satır sayısı büyük olasılıkla $\max(|r|, |s|)$'dir: biri ötekinin alt kümesi olduğunda bu değere ulaşılır.

> **Ders sonrası not:** Hoca makinede union sonucunda tekrarların her zaman görüleceğini söyledi. SQL'de `UNION` tekrarları büyük olasılıkla atar ve bu örnekte 4 satır verir; tekrarları koruyan biçim `UNION ALL`'dur ve 5 satır verir.

Hoca kesişimin diğer operatörlerle de ifade edilebildiğini belirtti; Bölüm 11'deki formül bunu gösterir.

### 4.3 Yeniden adlandırma

Yeniden adlandırma $\rho_{EskiAd \to YeniAd}(r)$ ile gösterilir. Hoca bu operatörün daha çok natural join'de kullanılacağını söyledi: natural join aynı adlı nitelikler üzerinden çalıştığı için bir tablodaki niteliği ötekiyle aynı ada getirmek, yüklem yazma zahmetinden kurtarır. Aksi halde bir tablonun nitelik adını durduk yere değiştirmenin anlamı yoktur. Ekrandaki örnekte Paternity(Father, Child) ve Maternity(Mother, Child) tablolarında Father ve Mother nitelikleri Parent olarak yeniden adlandırılır; böylece iki tablonun şeması aynı olur ve birleşimleri alınabilir, tekrarlar da atılır.

## 5. Kartezyen Çarpım ve Theta-Join

### 5.1 Kartezyen çarpım

Kartezyen çarpım $r \times s = \{t\,q \mid t \in r \text{ and } q \in s\}$ ile tanımlanır (ekrandan, 00:25:00). $t$ satırı $r$'den, $q$ satırı $s$'den gelir ve bütün kombinasyonlar yan yana getirilir. Ekrandaki örnekte $r(A,B)$ iki satırlı ($(\alpha,1)$, $(\beta,2)$), $s(C,D,E)$ dört satırlıdır ($(\alpha,10,a)$, $(\beta,10,a)$, $(\beta,20,b)$, $(\gamma,10,b)$). Sonuç $2 \times 4 = 8$ satırdır: $r$'nin her satırı $s$'nin dört satırıyla eşleşir.

En çok satır sayısı $|r| \cdot |s|$'dir. Hoca en az satır sayısını da sordu ve bir tablo boşsa sonucun öteki tablonun satır sayısı kadar olacağını, eşleşmeyen tarafa NULL yazılabileceğini söyledi.

> **Ders sonrası not:** Hoca bir tablo boşken kartezyen çarpımın öteki tablo kadar satır vereceğini söyledi. Doğrusu: kartezyen çarpımda satır sayısı her zaman tam olarak $|r| \cdot |s|$'dir; tablolardan biri boşsa sonuç da boştur. Eşleşmeyen satırları NULL ile tamamlamak outer join'in davranışıdır.

### 5.2 Theta-join

Theta-join türetilmiş bir operatördür: $r_1 \bowtie_p r_2 = \sigma_p(r_1 \times r_2)$ (ekrandan, 00:30:00). Kartezyen çarpımın üzerine $p$ yüklemiyle bir yatay seçim yapılır. SQL'de buna inner join denir. Slayta göre $p$ eşitliklerin birleşimiyse (conjunction of equalities) bu join'e equi-join denir.

> **Ders sonrası not:** Hoca yüklem eşitlik ifadesi içeriyorsa "bu bizim theta-join olmuş oluyor" dedi. Ekrandaki tanıma göre her join yüklemi theta-join'dir; yüklem yalnız eşitliklerden oluşuyorsa özel adı equi-join'dir.

Ekrandaki örnek:

| Employee | Project |
|---|---|
| Smith | A |
| Black | A |
| Black | B |

| Code | Name |
|---|---|
| A | Venus |
| B | Mars |

$Employees \bowtie_{Project = Code} Projects$ sonucu:

| Employee | Project | Code | Name |
|---|---|---|---|
| Smith | A | A | Venus |
| Black | A | A | Venus |
| Black | B | B | Mars |

Kartezyen çarpımda $3 \times 2 = 6$ satır vardır. Örneğin Smith–A–B–Mars satırı da çarpımda bulunur, ama yüklemi sağlamadığı için çıkmaz. Hoca bunu anlam üzerinden açıkladı: Smith–A–A–Venus "Smith A projesinde çalışıyor ve o projenin adı Venus" demektir, yani iki bilgi anlamlı biçimde birleşmiştir. Smith–A–B–Mars ise "Smith A projesinde çalışıyor; B projesinin adı Mars" demektir ve hiçbir anlam taşımaz. Join'in işi kartezyen çarpımdaki anlamlı satırları seçmektir.

> **Hocanın vurgusu:** Join sistem için en yüklü ve performans açısından en problemli operatördür. Bu yüzden join yaparken dikkatli olmak gerekir.

### 5.3 Join'in en az ve en çok satır sayısı

Hoca theta-join için en az ve en çok satır sayısını sordu. Bir öğrenci en çoğun büyük tablonun boyutu kadar olacağını söyledi; hoca acele edildiğini belirtti. Bir başka öğrenci doğru cevabı verdi: en çok, eleman sayılarının çarpımı kadar. Yüklem hiçbir satırı elemeyebilir; örneğin koşul yazılmazsa ya da her zaman doğru olan bir koşul yazılırsa sonuç kartezyen çarpımın tamamıdır. En az sıfırdır: örnekte Projects tablosunda A ve B yerine C ve D kodları olsaydı hiçbir eşleşme olmaz, sıfır satırlı bir tablo çıkardı.

## 6. Natural Join ve Outer Join'ler

### 6.1 Natural join

Natural join $*$ ya da $\bowtie$ ile gösterilir ve yüklem yazılmaz. Varsayılan yüklem, iki tablonun aynı adlı nitelikleri üzerinden eşitliktir. Ekrandaki örnekte $r_1(Employee, Department)$ ve $r_2(Department, Head)$ tablolarında ortak nitelik Department'tır; join bu nitelik üzerinden yapılır. Hocanın okuduğu sonuç satırları Smith–Sales–Brown, Black–Production–Mori ve White–Production–Mori'dir.

### 6.2 Outer join'ler

Left outer join'de sol çentik vardır: join'den çıkan eşleşen satırlara ek olarak sol tablonun sağdakiyle eşleşmeyen satırları da çıkar ve sağ taraftaki nitelikleri NULL olur. Hoca bunun neden gerekli olduğunu bir örnekle açıkladı: her departmanın bölüm başkanını listelerken başkanı olmayan departmanları da görmek isteyebiliriz. Bir sayım yapılacaksa, örneğin bir departmanda kaç kişi olduğu, sıfır olanları da görmek gerekir. COUNT NULL'ları saymadığı için outer join sonrası yapılan sayım bu departmanlar için sıfır verir; aksi halde o departmanlar sonuçta hiç görünmez.

Right outer join aynı işi sağ tablo için yapar: sağ tablonun eşleşmeyen satırları da çıkar, sol taraf NULL olur. Full outer join'de iki tarafta da çentik vardır; iki tablonun eşleşmeyen satırları birlikte çıkar ve NULL'lar her iki tarafta da görülebilir.

## 7. Semijoin ve Antijoin

### 7.1 Semijoin

Semijoin $R \ltimes S = \pi_{a_1,\dots,a_n}(R * S)$ ile tanımlanır; $a_1,\dots,a_n$ $R$'nin nitelikleridir (ekrandan, 00:35:00). Slayttaki tanım: semijoin'in sonucu, $R$'nin $S$'de ortak nitelik adları üzerinde eşit bir satırı bulunan bütün satırlarıdır. Hoca notasyonun güzel olduğunu, join işaretinin yarısının kesildiğini, kesilmeyen tarafın sonucu veren taraf olduğunu söyledi. Natural join yerine theta-join de yazılabilir; önemli olan join sonrasında yalnız sol tablonun niteliklerinin istenmesidir.

Hoca semijoin'i şöyle yorumladı: $R$ üzerinde bir yatay seçim yapıyormuşuz gibidir, ama seçim yüklemi yalnız $R$'nin nitelikleriyle değil, $R$ ile $S$'nin birleşmesiyle kurulur. $S$'nin görevi $R$'de seçim yapmaktır.

Ekrandaki örnek:

| Name | EmpId | DeptName |
|---|---|---|
| Harry | 3415 | Finance |
| Sally | 2241 | Sales |
| George | 3401 | Finance |
| Harriet | 2202 | Production |

Dept tablosunda DeptName değerleri Sales, Sales, Production, Production'dır (her birinin farklı yöneticileri vardır). $Employee \ltimes Dept$ sonucu:

| Name | EmpId | DeptName |
|---|---|---|
| Sally | 2241 | Sales |
| Harriet | 2202 | Production |

Sales ve Production Dept tablosunda geçtiği için bu iki satır çıkar; Finance geçmediği için Harry ve George çıkmaz. Sorgunun anlamı: "kayıtlı departmanlarda çalışan işçiler". Hoca burada DeptName'in yabancı anahtar olmadığını vurguladı, çünkü Employee'deki Finance Dept tablosunda yoktur. Bu kurgu çoğu zaman yabancı anahtar üzerine kurulur, ama bu örnek öyle değildir.

### 7.2 Değişme özelliği

Hoca iki tablo operatörlerinin değişme (commutative) özelliğini sordu. $R \cap S = S \cap R$'dir; birleşim de değişmelidir. Fark değişmeli değildir. Equi-join ve natural join değişmelidir: $R_1 \bowtie R_2 = R_2 \bowtie R_1$. Sonuçta yalnız niteliklerin sırası değişir; ilişkisel modelin temel tanımlarına göre niteliklerin sırası tabloyu değiştirmez, anlam da değişmez.

Semijoin ise değişmeli değildir: $R \ltimes S \neq S \ltimes R$. $S \ltimes R$ yazıldığında bu kez $S$'nin satırları seçilir. Örnekte $Dept \ltimes Employee$ "içinde çalışanı olan departmanlar" demektir ve bambaşka bir sorgudur.

### 7.3 Antijoin

Antijoin $A \triangleright B$ ile gösterilir: $A$ tablosundaki satırlardan $B$'de karşılığı olmayanlar alınır (ekrandan, 00:45:00). Yüklem yazılmadığına göre ortak adlı nitelikler üzerinden çalışılır. Semijoin gibi burada da yalnız sol tablo ilgilendirir, ama seçim olumsuzdur: $B$'de bulunmayan satırlar. Örnekte $Employee \triangleright Dept$ sonucu Harry (3415, Finance) ve George (3401, Finance) olur.

Hoca iki operatörün ilişkisini vurguladı. Semijoin sonucu sol tablonun sağdakiyle eşleşen satırları, antijoin sonucu eşleşmeyen satırlarıdır. Bu yüzden:

- Semijoin ile antijoin sonuçlarının kesişimi her zaman boştur: aynı satırın iki sonuçta da çıkması mümkün değildir.
- Bu iki sonucun birleşimi (union) sol tablonun ta kendisidir. Örnekte Sally ve Harriet ile Harry ve George birleşince Employee tablosu elde edilir.

Antijoin de değişmeli değildir.

**Soru:** Antijoin anlatılırken "sonuç tablosuyla birleştiriyoruz" denen yerde neyle neyi birleştiriyoruz? **Cevap:** Burada join değil, union kastedilmiştir. Semijoin'in seçtiği satırlar ile antijoin'in seçtiği satırlar union ile birleştirilirse Employee tablosunun kendisi elde edilir; ikisinin kesişimi ise boş kümedir.

### 7.4 Antijoin'in join ile yazılması

Semijoin, natural join'den sonra sol tablonun nitelikleri üzerine izdüşüm alınarak kolayca yazılır. Hoca slaytta antijoin için daha önce "Antijoin cannot be simulated by a JOIN" yazdığını, bunun yanlış olduğunu ve "cannot" sözcüğünü sildiğini söyledi: antijoin join ile yazılabilir. Ekrandaki el yazısı formül şöyledir; ortak niteliğe $c$ denmiştir (ekrandan, 00:45:00):

$$A \triangleright B = \pi_{A\text{ nitelikleri}}\big(\sigma_{B.c\ \text{is null}}(A \mathbin{\text{LEFT OUTER JOIN}}_{A.c = B.c} B)\big)$$

Adımlar:

1. $A$ ile $B$ arasında $A.c = B.c$ koşuluyla left outer join yapılır. Böylece $A$'nın $B$ ile eşleşmeyen satırları da çıkar ve bu satırlarda $B$'nin nitelikleri NULL olur.
2. $B.c$ değeri NULL olan satırlar seçilir; bunlar tam olarak $B$ ile eşleşmeyen $A$ satırlarıdır.
3. Sonuçtan yalnız $A$'nın nitelikleri alınır.

Hoca bunların perde arkasında dönen temel işler olduğunu, iyice anlaşılınca SQL'de düşünce yapısının oturacağını söyledi.

## 8. SQL Join Şemaları ve Kesişim ile Join Farkı

### 8.1 Venn şemaları

Ekranda bir kaynaktan alınmış SQL join Venn şemaları gösterildi; hoca üzerine el yazısıyla ilişkisel cebir karşılıklarını ekledi (ekrandan, 01:00:00):

- Ortadaki şekil: $A \bowtie B$ (inner join, `ON A.Key = B.Key`). Üzerine "$A \cap B$?" yazılıp üstü çizilmiştir.
- Sol üst: $A$ left outer join $B$ ("B ile birleşen ve birleşmeyen A'lar"). Üzerine "A?" yazılıp üstü çizilmiştir.
- Sağ üst: $A$ right outer join $B$ ("A ile birleşen ve birleşmeyen B'ler"). "B?" yazılıp üstü çizilmiştir.
- Sol alt: $A \triangleright B$ ("B ile birleşmeyen A'lar", `WHERE B.Key IS NULL`). "$A - B$?" yazılıp üstü çizilmiştir.
- Sağ alt: $B \triangleright A$ ("A ile birleşmeyen B'ler"). "$B - A$?" yazılıp üstü çizilmiştir.
- Alt ortadaki iki şekil: $A$ full outer join $B$ ("$A \cup B$?" üstü çizili) ve $(A \triangleright B) \cup (B \triangleright A)$.

> **Hocanın vurgusu:** Şekiller aldatmasın. Ortadaki bölge $A \cap B$ değildir; left outer join'in sonucu $A$ tablosu değildir; antijoin'in sonucu $A - B$ değildir. Şekiller yalnız anlamı hissettirir, tam denklik vermez.

Örneğin $A - B$ için iki tablonun uyumlu olması gerekir ve fark bütün nitelikler üzerinden alınır; antijoin ise yalnız join koşulundaki nitelikler üzerinden çalışır. En az ve en çok satır sayıları da farklıdır. Şekilde gösterilmeyen semijoin, aynı notasyonla $A$'nın $B$ ile eşleşen kısmı olarak düşünülebilir: join koşulundan geçen $A$ satırları.

### 8.2 Kesişim ile join arasındaki fark

**Soru:** Görüntü olarak benzeseler de kesişim ile join arasındaki fark nedir? **Cevap:** Hoca farkları şöyle sıraladı:

- Kesişimde uyumluluk gerekir; iki tablonun bütün nitelikleri aynı alana sahip olmalıdır ve karşılaştırma bütün nitelikler üzerinden yapılır. Join'de ise bir tablonun bir niteliği ile ötekinin bir niteliği, join koşulunda belirtilen nitelikler üzerinden eşleştirilir. Bu anlamda kesişim, bütün nitelikleri içeren daha kapsamlı bir eşleştirmedir.
- Kesişimde sonuç en az sıfır, en çok küçük tablo kadardır. Join'de en az sıfır, en çok $|R| \cdot |S|$ (kartezyen çarpımın tamamı) kadardır.
- Kesişim, karşılaştırırken iki taraftaki NULL'ları aynı kabul eder; join NULL'ları eşit saymaz. Hoca bunun makinede de böyle çalıştığını, denenebileceğini söyledi.

> **Ek bilgi (derste anlatılmadı):** SQL'de `INTERSECT` ve `EXCEPT` gibi küme işlemleri satırları karşılaştırırken iki NULL'ı "farklı değil" sayar. Join koşulundaki `=` karşılaştırması ise NULL ile hiçbir zaman doğru sonuç vermez; bu yüzden NULL değerli satırlar join'de eşleşmez.

## 9. Bölme (Division)

### 9.1 Tanım

Ekrandaki tanım (ekrandan, 01:00:00): bölme işlemi iki tabloya uygulanır. $R(Z) \div S(X)$ yazılır; burada $X \subseteq Z$'dir. $Y = Z - X$ denir (böylece $Z = X \cup Y$); $Y$, $R$'nin $S$'de bulunmayan nitelikleridir. Bölmenin sonucu $T(Y)$ tablosudur.

Hoca bunu sezgisel olarak şöyle anlattı: $R$'nin nitelikleri $X$ ve $Y$, $S$'nin niteliği $X$ olsun. $R \div S$ yapınca $X$ "uçar", geriye $Y$ kalır. Bunun için bir şart vardır: $S$'nin nitelikleri $R$'nin niteliklerinin alt kümesi olmalıdır. Bu, birleşim ve kesişimdeki uyumluluk şartından farklı bir şarttır.

Hangi $Y$ değerlerinin sonuca gireceğini slayttaki tanım belirler: bir $t$ değerinin sonuçta görünmesi için, $t$'nin $S$'deki her satırla birlikte $R$'de görünmesi gerekir. Slayttaki Türkçe ifade: "R'nin öyle satırları ki $R[Y]$ kısmındaki bir değer bütün $S[X]$'ler ile beraber gözüksün." Hoca bu operatörün ilişkisel cebirin en zor noktası olduğunu açıkça söyledi.

### 9.2 Soyut örnek

Ekrandaki $R(A, B)$ ve $S(A)$ tabloları (ekrandan, 01:15:00):

| A | B |
|---|---|
| a1 | b1 |
| a2 | b1 |
| a3 | b1 |
| a4 | b1 |
| a1 | b2 |
| a3 | b2 |
| a2 | b3 |
| a3 | b3 |
| a4 | b3 |
| a1 | b4 |
| a2 | b4 |
| a3 | b4 |

$S$ tablosunda $A$ değerleri $a1, a2, a3$'tür. Sonuç $T(B) = \{b1, b4\}$'tür.

Hoca sonucu tek tek kontrol etti. $b1$, $a1$, $a2$ ve $a3$ ile birlikte görünür; bu yüzden sonuçtadır. $b4$ de $a1$, $a2$ ve $a3$ ile görünür. $b2$ yalnız $a1$ ve $a3$ ile görünür, $a2$ ile görünmez. $b3$, $a2$, $a3$ ve $a4$ ile görünür ama $a1$ ile görünmez; $a4$ gibi $S$'de olmayan bir değerle görünmesi bir şey kazandırmaz. Bu yüzden $b2$ ve $b3$ dışlanır.

### 9.3 Temel operatörlerle yazılışı

Hoca bölmenin temel operatörlerle yazılışını slayta el yazısıyla eklemişti (ekrandan, 01:10:00):

$$R \div S \equiv \begin{cases} T_1 = \pi_Y(R) \\ T_2 = \pi_Y\big[(S \times T_1) - R\big] \end{cases} \qquad T_3 = T_1 - T_2$$

Slayttaki sarı nottaki açıklama: $T_2$, $R$'nin $S$ ile eşleşmeyen satırlarının $B$ nitelik değerleridir; bunlar istenmeyen $B$ değerleridir, bu yüzden sonuç $T_1 - T_2$'dir. Başka bir ifadeyle her $R.B$ değeri $S$ ile çarpılır; bundan $R$ çıkarılınca ortada kalan satırların $B$'leri istenmeyenlerdir.

Hoca bu işlemin iki olumsuz anlam içerdiğini söyledi: önce "eşleşmeyenler" bulunur, sonra onlar istenmeyenler olarak çıkarılır. Örnek üzerinde adımlar şöyledir:

1. $T_1 = \pi_B(R) = \{b1, b2, b3, b4\}$. En fazla bu dört değer sonuca çıkabilir.
2. $S \times T_1$ bütün olası $(a, b)$ eşlerini üretir: $\{a1, a2, a3\} \times \{b1, b2, b3, b4\}$, 12 eş.
3. Bu çarpımdan $R$ çıkarılır. Örneğin $b1$ için çarpımda $(a1,b1)$, $(a2,b1)$, $(a3,b1)$ vardır ve hepsi $R$'de bulunduğu için hiçbiri kalmaz; demek ki $b1$ aranan değerdir. Geriye yalnız $(a2, b2)$ ve $(a1, b3)$ kalır.
4. $T_2 = \pi_B(\dots) = \{b2, b3\}$ istenmeyen değerlerdir.
5. $T_3 = T_1 - T_2 = \{b1, b4\}$.

Bu sonuç python ile de doğrulandı. Hoca formülü kendi kafasından yazmadığını, bir kaynaktan bulduğunu ve gerçekten bu sonucu verdiğini, bunu deneyerek görmenin iyi bir alıştırma olacağını söyledi.

### 9.4 Gerçek hayattan örnek ve "bütün" sözcüğü

Ekrandaki ikinci örnek şirket veritabanından alınmıştır (ekrandan, 01:15:00). SSN_PNOS(Essn, Pno) tablosu her işçinin çalıştığı projeleri, SMITH_PNOS(Pno) tablosu ise Smith'in çalıştığı projeleri ($Pno = 1, 2$) gösterir. $SSN\_PNOS \div SMITH\_PNOS$ sonucu SSNS tablosudur: 123456789 ve 453453453.

SSN_PNOS tablosunda 123456789 numaralı işçi 1 ve 2 numaralı projelerde, 453453453 numaralı işçi de 1 ve 2 numaralı projelerde çalışır. 333445555 numaralı işçi 2, 3, 10 ve 20 numaralı projelerde çalışır; 1 numaralı projede çalışmadığı için sonuca girmez. Bir işçinin 1 ve 2'ye ek olarak başka projelerde de çalışması sonucu bozmaz. Hoca tablonun anlaşılması kolay olsun diye işçilere göre gruplanmış gösterildiğini, gerçekte karışık sırada olabileceğini de belirtti.

Sorgunun anlamı: "Smith'in çalıştığı bütün projelerde çalışan işçiler." Sorguyu zorlaştıran sözcük "bütün"dür.

> **Hocanın vurgusu:** "Smith'in çalıştığı herhangi bir projede çalışan işçiler" denseydi bu bir join ya da semijoin olurdu. "Bütün" ya da "hepsi" denince bölme gerekir. Bölmede iki olumsuz anlam vardır; SQL'de bu iki anti-join'e, yani iki iç içe `NOT EXISTS` yapısına karşılık gelir. Bu bir kalıptır; kalıbı anlayıp sorgulara taşımayı öğrenmek gerekir.

> **Ek bilgi (derste anlatılmadı):** Bu kalıp SQL'de çoğu zaman "öyle işçileri bul ki, Smith'in çalışıp bu işçinin çalışmadığı bir proje bulunmasın" biçiminde yazılır. Dıştaki `NOT EXISTS` "böyle bir proje yok" koşulunu, içteki `NOT EXISTS` "işçi bu projede çalışmıyor" koşulunu ifade eder.

**Soru:** Hoca anlaşılma düzeyini sordu. Bir öğrenci bölmenin ne yaptığını anladığını, ama altta temel operatörlerle yazılan ifadeyi tam anlamadığını söyledi. **Cevap:** Hoca en azından gerçek hayattaki kullanımın anlaşılması gerektiğini söyledi: "bütün" ya da "hepsi" gibi sözcükler görülünce bölme akla gelmeli ve join'den farkı görülmelidir. Bundan başka bir yol bulunmadığını, iki olumsuz anlamdan geçerek hedefe varıldığını belirtti.

## 10. Kümeleme Fonksiyonları ve Gruplama

### 10.1 Kümeleme fonksiyonları

Slayttaki tanıma göre temel ilişkisel cebirle ifade edilemeyen bir istek türü, veritabanındaki değer kümeleri üzerinde matematiksel kümeleme fonksiyonları uygulamaktır (ekrandan, 01:25:00). Örnekler: bütün işçilerin ortalama ya da toplam maaşı, işçi satırlarının toplam sayısı. Bu fonksiyonlar veritabanındaki bilgiyi özetleyen basit istatistiksel sorgularda kullanılır. Sayısal değer kümelerine uygulanan yaygın fonksiyonlar SUM, AVERAGE, MAXIMUM ve MINIMUM'dur; COUNT satırları ya da değerleri saymak için kullanılır.

Hoca daha karmaşık istatistiklerin, örneğin bir sütunun varyansının, SQL standardında olmasa da kullanılan veritabanında bulunabileceğini söyledi. COUNT kullanırken ayrıntılara dikkat etmek gerekir: NULL'ları sayıyor mu, tekrarları sayıyor mu? SQL'de COUNT ya da DISTINCT kullanırken belgelere bakıp doğru kullanmak gerekir.

$\mathcal{F}$'nin solunda bir şey yoksa fonksiyon bütün tabloda çalışır:

- $\mathcal{F}_{MAX\ Salary}(EMPLOYEE)$ EMPLOYEE tablosundaki en yüksek maaşı verir.
- $\mathcal{F}_{MIN\ Salary}(EMPLOYEE)$ en düşük maaşı verir.
- $\mathcal{F}_{SUM\ Salary}(EMPLOYEE)$ maaşların toplamını verir.
- $\mathcal{F}_{COUNT\ Ssn,\ AVERAGE\ Salary}(EMPLOYEE)$ bütün işçilerin sayısını ve ortalama maaşını birlikte verir; iki fonksiyon aynı anda yazılabilir.

Hoca bunların gerçek hayatta çok kullanılan, iç içe sorgu gerektirmeyen basit istatistik sorguları olduğunu söyledi.

### 10.2 Gruplama

Gruplama kümeleme fonksiyonlarıyla birleştirilebilir. "For each department, retrieve count SSN and average salary" gibi bir istekte "for each" (her bir) ifadesi gruplamaya işaret eder: her departman için, her işçi için, her ülke için, her öğrenci için. Hoca bunun yüzde yüz kesin bir kural olmadığını ama yüksek olasılıkla gruplama gerektirdiğini söyledi. Gruplama tek bir nitelik üzerinden olmak zorunda değildir; birden çok nitelik de olabilir. Fonksiyon her grup için ayrı çalışır: her öğrencinin not ortalaması, her öğrencinin aldığı ders sayısı, her departmandaki işçi sayısı ve ortalama maaş gibi.

Satır sayısı açısından: $_{DNO}\mathcal{F}$ yazılırsa sonuçta departman sayısı kadar satır çıkar; on departman varsa on satır. DNO yazılmazsa bütün tablo için tek satır çıkar.

### 10.3 EMPLOYEE örneği

Hoca slayttaki not gereği örneğe (c) şıkkından başlamayı önerdi (ekrandan, 01:35:00):

- (c) $\mathcal{F}_{COUNT\ Ssn,\ AVERAGE\ Salary}(EMPLOYEE)$: solda bir şey yoktur, bütün tablo üzerinde çalışır. Sonuç tek satırdır: Count_ssn = 8, Average_salary = 35125.
- (b) $_{Dno}\mathcal{F}_{COUNT\ Ssn,\ AVERAGE\ Salary}(EMPLOYEE)$: tablo önce Dno'ya göre gruplanır.
- (a) $\rho_{R(Dno,\ No\_of\_employees,\ Average\_sal)}(\dots)$: (b)'nin sonucu daha anlamlı bir rapor için yeniden adlandırılır.

EMPLOYEE tablosundaki maaşlar ve departmanlar şöyledir: Dno 5'te 30000, 40000, 38000, 25000; Dno 4'te 25000, 43000, 25000; Dno 1'de 55000. (b) ve (a)'nın sonucu:

| Dno | No_of_employees | Average_sal |
|---|---|---|
| 5 | 4 | 33250 |
| 4 | 3 | 31000 |
| 1 | 1 | 55000 |

Hesap: $(30000+40000+38000+25000)/4 = 133000/4 = 33250$; $(25000+43000+25000)/3 = 93000/3 = 31000$; tek işçili Dno 1 için 55000. Tablo genelinde $(133000 + 93000 + 55000)/8 = 281000/8 = 35125$. Değerler python ile doğrulandı.

Hoca tablonun kolaylık olsun diye Dno'ya göre sıralanmış gösterildiğini söyledi. Gerçekten de sistemler gruplamayı arka planda sıralama ile yapar; ya da hash gibi yöntemlerle satırlar "sepetlere" dağıtılır ve aynı Dno değeri aynı sepete düştüğü için gruplar oluşur.

COUNT Ssn yerine COUNT(*) yazmak burada aynı sonucu verir, çünkü Ssn birincil anahtardır ve NULL olamaz; COUNT(*) bütün satırları sayar.

### 10.4 Gruplamadan sonra hangi niteliklere erişilebilir?

> **Hocanın vurgusu:** En çok yapılan hatalardan biri, gruplamadan sonra diğer niteliklere erişmeye çalışmaktır. Gruplamadan sonra ortaya çıkan tabloda yalnız Dno ve kümeleme fonksiyonlarının sonuçları vardır. Super_ssn ya da Salary artık yoktur: Dno 5 grubundaki dört işçinin Super_ssn değerleri birbirinden farklıdır, hangisinden söz edildiği belli değildir. SQL'de `SELECT ... FROM ... WHERE ... GROUP BY` yazıldığında SELECT'e yalnız gruplama nitelikleri (ve kümeleme fonksiyonları) çıkabilir.

Sonuç niteliklerinin adları için hoca ilişkisel cebir notasyonunda bir varsayım yapıldığını söyledi: fonksiyon ile nitelik adı birleşerek Count_ssn, Average_salary gibi adlar oluşur. Bu derste kurulan bir gösterim kuralıdır, makinede bir karşılığı yoktur.

## 11. Cebirin Özellikleri ve Tam Küme

Slayttaki özellikler (ekrandan, 01:40:00):

- Birleşim ve kesişim değişmelidir: $R \cup S = S \cup R$, $R \cap S = S \cap R$.
- Birleşim ve kesişim birleşmelidir (associative), bu yüzden istenen sayıda tabloya uygulanabilen n-li işlemler olarak düşünülebilir: $R \cup (S \cup T) = (R \cup S) \cup T$, $(R \cap S) \cap T = R \cap (S \cap T)$.
- Fark işlemi genelde değişmeli değildir: $R - S \neq S - R$.
- Örnek: $R \cap S = (R \cup S) - ((R - S) \cup (S - R))$.

Hoca tam küme (complete set) olarak seçim ($\sigma$), izdüşüm, birleşim, fark, yeniden adlandırma ve kartezyen çarpımı saydı. Bu listede join yoktur, çünkü join kartezyen çarpımdan sonra yapılan bir seçimdir. Bu operatörler birbirinden farklıdır; örneğin birleşim farkla yapılamaz. Semijoin, antijoin, left outer join, theta-join ve bölme gibi diğer operatörlerin hepsi bunlarla gerçeklenebilir; bölme derste iki üç aşamada böyle yazıldı. Hayatı kolaylaştırmak için önemli anlamlar (join, bölme ve türevleri) ayrıca tanımlanmıştır.

> **Ders sonrası not:** Slaytta "All (plus cartesian and JOIN) constitutes Complete set of operations" yazmaktadır. Hocanın anlatımına göre join tam kümenin üyesi değil, kartezyen çarpım ve seçimden türetilen bir operatördür; slayttaki ifade büyük olasılıkla join'in de bu operatörlerle elde edilebildiğini anlatmak içindir.

Her operatörün değişme ve birleşme özelliğine dikkat edilmelidir; bu özellikler operatörün anlamından kendiliğinden çıkar. Bir öğrenci bölmeyi sordu. Hoca bölmenin değişmeli olmadığını, hatta tersinin tanımlı bile olmadığını söyledi: $R \div S$ için $S$'nin nitelikleri $R$'ninkilerin alt kümesi olmalıdır; bu durumda $S \div R$ yazılamaz.

## 12. Öğrenci Kayıt Veritabanı ve Gereksiz Join Hatası

### 12.1 Küçük dünya

Örnekler bir öğrenci kayıt veritabanı üzerinde yapılır. Bu küçük dünyada öğrenciler, bölümler, dersler, derslerin şubeleri (section) ve öğrencilerin hangi şubeye kayıt olup hangi notu aldığı vardır. Hocaları içeren ayrı bir tablo yoktur; hoca adı yalnız SECTION tablosunda geçer. İstenirse küçük dünya genişletilebilir: departmana ait öğretim üyeleri eklenebilir ya da ENROLL üçlü bir bağıntıya dönüştürülüp dersin hangi hocadan alındığı tutulabilir. Ama mevcut hali birçok işlem için yeterlidir: beş tablo ve dört bağlantı vardır.

Şema (ekrandan, 02:00:00):

- STUDENT(SId, SName, GradYear, MajorId)
- DEPT(DId, DName)
- COURSE(CId, Title, DeptId)
- SECTION(SectId, CourseId, Prof, YearOffered)
- ENROLL(EId, StudentId, SectionId, Grade)

Yabancı anahtarlar adlardan çıkarılır: STUDENT.MajorId DEPT'e, COURSE.DeptId DEPT'e, SECTION.CourseId COURSE'a, ENROLL.StudentId STUDENT'a, ENROLL.SectionId SECTION'a işaret eder. ENROLL satırı "bu öğrenci bu şubeye, dolayısıyla bu derse kayıt oldu ve bu notu aldı" demektir. Tablo içerikleri ilişkisel modelin kısıtlarına uygun olmalıdır: örneğin MajorId yabancı anahtar olduğu için DEPT'teki bölümlerden biri olmalıdır.

STUDENT tablosunun içeriği (ekrandan, 02:15:00):

| SId | SName | GradYear | MajorId |
|---|---|---|---|
| 1 | joe | 2004 | 10 |
| 2 | amy | 2004 | 20 |
| 3 | max | 2005 | 10 |
| 4 | sue | 2005 | 20 |
| 5 | bob | 2003 | 30 |
| 6 | kim | 2001 | 20 |
| 7 | art | 2004 | 30 |
| 8 | pat | 2001 | 20 |
| 9 | lee | 2004 | 10 |

Hoca bu küçük dünyanın iyice çalışılmasını önerdi: önce gereksinim listesi yazılmalı, sonra ona bakarak ER diyagramı çizilmeli, sonra şema yazılmalı; tersinden de şemaya bakıp diyagram çizilmeli. Böylece küçük dünya kafada tam oturur.

### 12.2 Gereksiz join

> **Hocanın vurgusu:** Sorgularda en çok yapılan hata, sorguyu tam anlamadan gereksiz join yapmaktır. Tablolar önümüzde, join yapmayı da öğrendik; "hepsini birleştireyim, hepsi önümde olsun" demek çok yanlıştır ve konunun hazmedilmediğini gösterir. Önce aranan bilginin hangi tablolarda olduğu bulunur. İki tabloyu birleştirmek gerçekten gerekiyorsa join yapılır; bilgi tek tabloda varsa diğer tabloya gitmeye gerek yoktur.

Hoca bu hatanın küçük dünyayı tam bilmemekten kaynaklandığını, sorgu doğru sonuç verse bile gereksiz join'in hata sayılacağını belirtti.

## 13. Seçim ve İzdüşüm Sorguları

### 13.1 Seçim sorguları

Ekrandaki sorgular (ekrandan, 02:00:00):

- "2004'te mezun olan öğrencileri listele": $Q1: \sigma_{GradYear=2004}(STUDENT)$. Tek tablo ve basit bir filtredir; niteliklerde kısıtlama olmadığı için bütün nitelikler gelir. Tabloya göre sonuç joe, amy, art ve lee'dir.
- "2004'te mezun olan ve bölümü 10 ya da 20 olan öğrencileri listele": $Q2: \sigma_{GradYear=2004 \wedge (MajorId=10 \vee MajorId=20)}(STUDENT)$. Yüklem genişlemiştir ama sorgu mantığı zorlaşmamıştır. Sonuç joe, amy ve lee'dir.
- Aynı sorgu iç içe iki seçimle: $Q3: \sigma_{MajorId=10 \vee MajorId=20}(\sigma_{GradYear=2004}(STUDENT))$.

**Soru:** Q2'de bölüm bilgisi için DEPT tablosuyla join yapmak doğru olur mu? **Cevap:** Bir öğrenci doğru olmayacağını, çünkü STUDENT tablosunda MajorId'nin zaten bulunduğunu söyledi; hoca bunu onayladı. Sorgu "bilgisayar ya da elektronik-haberleşme bölümündeki öğrenciler" diye bölüm adıyla sorulsaydı, ad DEPT tablosunda olduğu için join zorunlu olurdu. Burada aranan GradYear ve MajorId zaten STUDENT'tadır.

Q2'deki AND ile bağlı yüklem, Q3'teki gibi iç içe seçimlere bölünebilir. Hoca bunun yüklemin "conjunctive normal form" (CNF), yani AND'lerden oluşan bir yapı biçiminde olmasıyla ilgili olduğunu ve daha çok sistemin gerçekleştirimi sırasında kullanıldığını söyledi. İki seçimin sırası önemli değildir: önce GradYear sonra MajorId ile ya da tersi seçilebilir.

### 13.2 İzdüşüm sorguları ve işlem sırası

Ekrandaki sorgular (ekrandan, 02:05:00):

- "Bütün öğrencilerin adını ve mezuniyet yılını listele": $Q5: \pi_{SName,\ GradYear}(STUDENT)$.
- "Bölümü 10 olan bütün öğrencilerin adını listele": $Q6: \pi_{SName}(\sigma_{MajorId=10}(STUDENT))$. Bölüm numarası ve adlar STUDENT'tadır, join gerekmez. Sonuç joe, max ve lee'dir.
- "Şu sorgu ne olur?": $Q7: \sigma_{MajorId=10}(\pi_{SName}(STUDENT))$.

Hoca Q6'nın ilişkisel cebir ağacını çizdi: en altta STUDENT, üzerinde $\sigma$ (yatay filtre), en üstte $\pi$ (dikey filtre). Ağaç işlem sırasını daha iyi ifade eder.

**Soru:** $\sigma$ ile $\pi$'nin yerini değiştirmek mümkün müdür; anlam değişir mi, yanlış mı olur? **Cevap:** Bir öğrenci, $\pi$ öne alınırsa yalnız SName'lerin geleceğini ve MajorId üzerinde filtreleme yapılamayacağını söyledi. Hoca cevabı doğru buldu: Q7 yanlıştır.

> **Hocanın vurgusu:** İki seçim yer değiştirebilir, ama seçim ile izdüşüm (izdüşüm seçimin kullandığı niteliği atıyorsa) yer değiştiremez.

## 14. Sıralama, Yeniden Adlandırma ve Genişletme

Ekrandaki sorgular (ekrandan, 02:10:00):

### 14.1 Sıralama

"Öğrencileri önce mezuniyet yılına, sonra ada göre sırala": $Q8: S_{GradYear,\ SName}(STUDENT)$. Slayttaki not: sıralama genelde en dıştaki (outmost) operatördür. Kullanıcı kayıtları çoğu zaman bir işlemden (filtre, join) sonra sıralı görmek ister; bu SQL'deki ORDER BY'a karşılık gelir. Hoca sıralamanın fiziksel bir anlamı da olduğunu söyledi: veri diskte olduğu için sıralama çok maliyetlidir ve veritabanının hızını etkileyen önemli bir etkendir; sistem gerçekleştirimini işleyen seçmeli derste bu ayrıntılar görülür.

**Soru:** Önce GradYear sonra SName'e göre sıralamak, önce SName sonra GradYear'a göre sıralamakla aynı mıdır? **Cevap:** Hoca bir öğrenciye sordu; öğrenci konunun kendisine soyut geldiğini söyledi. Hoca burada soyut bir şey olmadığını, bir küme üzerinde cebir işlemleri yapıldığını, kâğıt üzerinde denenmesi gerektiğini söyledi ve örnek verdi: önce yıla göre sıralanır (2000 yılının öğrencileri, sonra 2001'inkiler), her yılın içinde adlar alfabetik dizilir. Tersinde önce bütün adlar alfabetik dizilir, aynı ad içinde yıla bakılır. Sonra bir öğrenci aynı olmayacağını söyledi. Doğru cevap: iki sıralama aynı değildir, satırların sırası değişir; satır sayısı ise değişmez.

Örnek tabloyla (ara adım eklendi): $S_{GradYear,\ SName}$ sırası 2001: kim, pat; 2003: bob; 2004: amy, art, joe, lee; 2005: max, sue olur. $S_{SName,\ GradYear}$ sırası ise amy, art, bob, joe, kim, lee, max, pat, sue'dur.

**Soru:** Aynı soru gruplama için: $_{A,B}\mathcal{F}(R)$ ile $_{B,A}\mathcal{F}(R)$ denk midir? **Cevap:** Bir öğrenci denk olmadığını, bir başkası denk göründüğünü söyledi. Hoca denk olduklarını açıkladı (ekrandan, 02:15:00): iki durumda da aynı gruplar ve aynı satırlar oluşur, yalnız sütunların yeri değişir; bu da tabloyu değiştirmez. Sıralamada ise önce $A$'ya, $A$ içinde $B$'ye göre sıralamak ile önce $B$'ye göre sıralamak farklı sonuç verir; satır sayısı yine aynıdır. Bu durum makinede de aynıdır; izdüşümdeki tekrar meselesi gibi cebir ile makine arasında fark yoktur.

### 14.2 Yeniden adlandırma

"Q6'nın kayıtlarındaki SName alanını CSMajors olarak yeniden adlandır": $Q9: \rho_{SName,\ CSMajors}(Q6)$. Slayttaki not: yeniden adlandırma çok tablolu operatörlerde (çarpım, join) bir tablonun şemasını ötekine uydurmak için kullanılır. Hoca özellikle natural join'e alışılmışsa, join'den önce tablolardan birinin niteliği yeniden adlandırılıp natural join yapıldığını söyledi.

### 14.3 Genişletme

- "STUDENT tablosuna, 1863'ten (ilk mezuniyet yılı) bu yana geçen yıl sayısı olarak hesaplanan GradClass alanını ekle": $Q10: E_{GradYear-1863,\ GradClass}(STUDENT)$. Okul 1863'te kurulmuşsa 2000 yılındaki mezunlar yüz küsuruncu mezunlardır.
- "STUDENT tablosuna değeri 'YTU' olan College alanını ekle": $Q11: E_{'YTU',\ College}(STUDENT)$.

Genişletme şemayı değiştiren bir operatördür; derste sorgulamaya odaklanıldığı için ileride kullanılmaz. Hoca bir niteliği çıkarmak için genişletmenin kullanılıp kullanılamayacağını düşündü ve bunun pek mümkün görünmediğini söyledi.

## 15. Gruplama Sorguları

### 15.1 Bölüm başına en küçük ve en büyük mezuniyet yılı

"Her bölüm için en küçük ve en büyük mezuniyet yılını göster" (ekrandan, 02:15:00):

$$Q12: {}_{MajorId}\mathcal{F}_{Min(GradYear),\ Max(GradYear)}(STUDENT)$$

Hoca düşünce sırasını şöyle anlattı: önce ne aranıyor? En küçük ve en büyük GradYear. Sonra "her bölüm için" (per major) ifadesi gruplamayı gösterir: MajorId gruplarını oluşturup her grubun içinde en küçük ve en büyük GradYear bulunur. Sezgi için hoca bir bölümün ilk ve son mezunlarının yılını sorgulamayı örnek verdi.

| MajorId | MinOfGradYear | MaxOfGradYear |
|---|---|---|
| 10 | 2004 | 2005 |
| 20 | 2001 | 2005 |
| 30 | 2003 | 2004 |

### 15.2 Her bölümde her yıl mezun olan öğrenci sayısı

"Her bölümde her mezuniyet yılında kaç öğrenci olduğunu göster":

$$Q13: {}_{MajorId,\ GradYear}\mathcal{F}_{Count(SId)}(STUDENT)$$

$\mathcal{F}$'nin soluna iki gruplama niteliği yazılır; sıraları önemli değildir. "Bir bölümde bir yılda kaç kişi mezun oldu" ile "bir yılda bir bölümde kaç kişi mezun oldu" aynı kümeyi verir.

| MajorId | GradYear | CountOfSId |
|---|---|---|
| 10 | 2004 | 2 |
| 10 | 2005 | 1 |
| 20 | 2001 | 2 |
| 20 | 2004 | 1 |
| 20 | 2005 | 1 |
| 30 | 2003 | 1 |
| 30 | 2004 | 1 |

Hoca tablodan kontrol etti: 2004'te 10 numaralı bölümden iki öğrenci (joe, lee), 2001'de 20 numaralı bölümden iki öğrenci (kim, pat) mezun olmuştur.

> **Hocanın vurgusu:** Saymak için COUNT(*) ya da SId gibi birincil anahtar yazılabilir; ikisi de aynı sonucu verir. NULL olabilen bir nitelik yazmak tehlikelidir: o nitelik bir satırda NULL ise COUNT o satırı saymaz ve sonuç hatalı olur. En temkinli yol yıldız ya da birincil anahtar kullanmaktır.

### 15.3 Sayma ve tekrar sorguları

Ekrandaki sorgular (ekrandan, 02:25:00):

- "Herhangi bir öğrencinin en küçük mezuniyet yılını göster": $Q14: \mathcal{F}_{Min(GradYear)}(STUDENT)$. Bölüm bazında değil, bütün tablodaki en küçük yıldır; yani üniversitenin ilk mezununu verdiği yıl. $\mathcal{F}$'nin solunda gruplama yoktur. Tabloya göre sonuç 2001'dir.
- "Bütün öğrencilerin MajorId listesini tekrarlar atılmış olarak göster": $Q15: {}_{MajorId}\mathcal{F}(STUDENT)$.
- "Bir bölümü olan öğrencilerin sayısını göster": $Q16: \mathcal{F}_{Count(MajorId)}(STUDENT)$. Slayttaki not: COUNT tekrarlar dahil bütün kayıtları sayar, NULL'ları atlar.
- "Farklı bölümlerin sayısını göster": $Q17: \mathcal{F}_{CountDistinct(MajorId)}(STUDENT)$. Slayttaki not: CountDistinct (ve diğer kümeleme fonksiyonları) NULL'ları atlar.

**Q15 tartışması.** MajorId bir departman numarasıdır ve DEPT'e işaret eden yabancı anahtardır. Bu yüzden işlemi DEPT üzerinde yapmak, yani $\pi_{DId}(DEPT)$ yazmak akla gelebilir; DId birincil anahtar olduğu için tekrar da yoktur. Bir öğrenci bu durumda hiçbir bölüme bağlı olmayan öğrencinin bulunamayacağını söyledi; hoca sorgunun öğrenci aramadığını hatırlattı. Asıl sorun şudur: DEPT üzerinden listelenince hiç öğrencisi olmayan bölümler de çıkar, çünkü yabancı anahtarda geçmeyen DId'ler olabilir. Oysa istenen "bütün öğrencilerin MajorId'leri", yani öğrencisi olan bölümlerdir. Bu yüzden işlem STUDENT üzerinde yapılır.

**Soru:** Q15 yerine $\pi_{MajorId}(STUDENT)$ yazılabilir mi? **Cevap:** Bir öğrenci o zaman tekrarların görüneceğini söyledi. Hoca ilişkisel cebirin küme esaslı olduğunu, izdüşümde tekrarların zaten atıldığını hatırlattı; bu yüzden ikisi denktir. Olası bir fark olarak izdüşümün NULL'ları da gösterebileceğini, gruplamanın göstermeyebileceğini düşündüğünü, ama bunun için ilişkisel cebirin biçimsel tanımına bakmak gerektiğini söyledi.

<!-- BELİRSİZ: Q15 ile izdüşüm arasındaki NULL farkını hoca kesinleştirmedi; slayttaki el yazısı notta izdüşümün altına "null" yazıldığı görülüyor. -->

> **Ek bilgi (derste anlatılmadı):** SQL'de `GROUP BY` NULL değerleri tek bir grupta toplar; bu yüzden `SELECT MajorId FROM STUDENT GROUP BY MajorId` ile `SELECT DISTINCT MajorId FROM STUDENT` NULL varsa ikisi de bir NULL satırı döndürür.

**Q16 tartışması.** Hoca önce sorguyu "her bölümdeki öğrenci sayısı" diye yanlış okuduğunu fark etti. Sorgu herhangi bir bölüme kayıtlı öğrencilerin toplam sayısını sorar. Toplam öğrenci sayısı sorulsaydı $\mathcal{F}_{Count(*)}(STUDENT)$ ya da $\mathcal{F}_{Count(SId)}(STUDENT)$ yazılırdı. MajorId sayılınca, COUNT NULL'ları saymadığı için bölümü belirsiz (NULL) olan öğrenciler sayılmaz; istenen de budur. SQL'de de COUNT NULL'ları saymaz.

Hoca aynı sonucun join ile de bulunabileceğini söyledi: STUDENT ile DEPT, MajorId = DId koşuluyla (normal, inner) join yapılırsa sonuç satırları bir bölümde bulunan öğrencilerdir; bunların sayısı aynı sonucu verir. Left outer join yapılmamalıdır, yoksa bölümsüz öğrenciler de gelir. Join'li çözüm puan kaybettirmez, ama join'siz çözüm daha basittir. MajorId'lerin tekrar etmesi burada yanlış değildir, çünkü her bölümde birden çok öğrenci vardır ve istenen öğrenci sayısıdır.

**Q17 tartışması.** "Farklı bölümlerin sayısı" sorulunca Count(MajorId) yetmez, çünkü tekrarları da sayar. Hoca önce DEPT tablosundaki satırları saymanın ($\mathcal{F}_{Count(DId)}(DEPT)$) da çok yanlış olmayacağını düşündü, ama sorgunun öncekilerden yola çıkarak "öğrencisi olan bölümleri" kastettiğine karar verdi. Bu yüzden STUDENT üzerinde Count Distinct MajorId kullanılır: NULL'ları atlar ve tekrarları çıkarır. MajorId STUDENT tablosunda çok tekrar eder: bir bölümün yüzlerce öğrencisi varsa o MajorId yüzlerce kez geçer.

> **Hocanın vurgusu:** Distinct tek sözcükle yazılır ama arka planda yüklü bir işlemdir. Join ve group by gibi performansı zorlayan işlemlerdendir.

Count Distinct kullanılmak istenmezse hoca iki adımlı bir çözüm verdi (ekrandan, 02:25:00):

$$Q' = {}_{MajorId}\mathcal{F}(STUDENT), \qquad Q'' = \mathcal{F}_{Count(MajorId)}(Q')$$

İlk adımda STUDENT MajorId'ye göre gruplanır ve tekrarlar ortadan kalkar: bölüm sayısı kadar grup oluşur. İkinci adımda bu tablodaki MajorId'ler sayılır. Önce $\mathcal{F}$'nin soluna, sonra sağına yazılarak sonuca ulaşılır.

Tabloya göre (ara adım eklendi) Q16'nın sonucu 9'dur (örnek tabloda NULL MajorId yoktur), Q17'nin sonucu 3'tür.

Hoca bu sorguların hepsinin kapatılıp kendi başına yazılmasını, sonra farklı biçimlerde yazılmaya çalışılmasını önerdi; böylece altyapı oturur ve SQL daha rahat olur.

## 16. En Çok A Notu Verilen Şube

"Herhangi bir şubede verilen en çok A sayısını göster" sorgusu üç adımda çözülür (ekrandan, 02:40:00). İlk kez STUDENT ve DEPT dışında bir tablodan bilgi istenir. Türkçesi: "Şube bazında en fazla kaç tane A verildi?" Toplam A sayısı sorulmaz; şube başına A sayılarının en büyüğü sorulur.

Hoca düşünce sırasını vurguladı: önce ilgilenilen bölgeye odaklanılır. A bilgisi ENROLL tablosundadır; profesör ya da yıl sorulmadığı için SECTION ile join gerekmez.

ENROLL tablosu:

| EId | StudentId | SectionId | Grade |
|---|---|---|---|
| 14 | 1 | 13 | A |
| 24 | 1 | 43 | C |
| 34 | 2 | 43 | B+ |
| 44 | 4 | 33 | B |
| 54 | 4 | 53 | A |
| 64 | 6 | 53 | A |

Adımlar:

1. $Q18: \sigma_{Grade='A'}(ENROLL)$. Yalnız A notlu satırlar kalır: EId 14 (şube 13), 54 ve 64 (şube 53). Q18 geçici bir tablodur.
2. $Q19: {}_{SectionId}\mathcal{F}_{Count(EId)}(Q18)$. Şube başına A sayısı: şube 13'te 1, şube 53'te 2. COUNT(*) da aynı sonucu verir.
3. $Q20: \mathcal{F}_{Max(CountOfEId)}(Q19)$. Gruplama olmadan tablodaki en büyük değer: 2.

> **Hocanın vurgusu:** Sıra önemlidir. Önce A filtresi uygulanıp sonra gruplanırsa her şubedeki A sayısı bulunur. Filtre yazılmadan gruplanırsa her şubedeki toplam öğrenci sayısı bulunur; bu çok farklı bir sorgudur. Gruplamadan sonra da geri dönüş yoktur: Grade niteliği kaybolmuştur, artık A olanlar seçilemez.

**Soru:** En çok A veren şube hangisidir? Bu Q20'den bulunabilir mi? **Cevap:** Bir öğrenci, üç adım çalıştırıldıktan sonra şube numarasının (53) tabloda kalmayacağını söyledi. Hoca onayladı: Q20'de yalnız tek bir nitelik vardır, SectionId kaybolmuştur; $\pi_{SectionId}(Q20)$ yazılamaz. Ama aranan bilgi Q19 ile Q20'de birlikte vardır. Q19 ile Q20, $CountOfEId = MaxOfCountOfEId$ koşuluyla join edilir ve SectionId alınırsa 53 bulunur (ara adım eklendi):

$$\pi_{SectionId}\big(Q19 \bowtie_{CountOfEId = MaxOfCountOfEId} Q20\big) = \{53\}$$

Hoca bu geçici tabloların SQL'de view ya da geçici tablo ile gerçeklenebileceğini söyledi. Sonuçlar python ile doğrulandı.

## 17. Birleşim ve Kartezyen Çarpım Sorguları

### 17.1 Birleşim

Hoca birleşimin kullanılması gerektiğini anlamanın ve kullanmanın join'e, hele bölmeye göre kolay olduğunu söyledi, çünkü sorulabilmesi için tabloların zaten uyumlu olması gerekir. Slayttaki not: iki tablonun şeması aynı olmalıdır.

"Öğrencilerin ve profesörlerin adlarını birlikte bul" (ekrandan, 02:45:00):

- $Q52: \rho_{SName,\ Person}(\pi_{SName}(STUDENT))$
- $Q53: \rho_{Prof,\ Person}(\pi_{Prof}(SECTION))$
- $Q54: Q52 \cup Q53$

Profesör adı SECTION tablosunda geçer. Uyumluluk için iki tarafın nitelik adı da Person yapılır. Hoca daha önce alanların aynı olmasının yeterli olduğunu söylediğini, burada adların da eşitlendiğini, yeniden adlandırmanın bu yüzden kullanıldığını belirtti. Sonuç öğrenci ya da profesör olsun herkesin adlarıdır.

### 17.2 Kartezyen çarpım ve SQL

**Soru:** STUDENT ile DEPT'in kartezyen çarpımı SQL'de nasıl yazılır? **Cevap:** Bir öğrenci FROM kullanılarak yazılacağını söyledi. Hoca en küçük SQL ifadesinin SELECT ve FROM'dan oluştuğunu hatırlattı: `SELECT * FROM STUDENT, DEPT` kartezyen çarpımdır. Ardından WHERE'e bir join koşulu yazılırsa join yapılmış olur. SQL-92 sonrası standarda göre FROM'da `INNER JOIN ... ON <koşul>` yazmak da join'dir.

> **Hocanın vurgusu:** SQL'de WHERE koşulu olmadan yalnız `SELECT ... FROM tablo1, tablo2` yazılmaz. Ortaya büyük ve anlamsız bir tablo çıkar; her zaman bir filtre gerekir ki anlamlı satırlar kalsın.

"Bütün öğrencileri ve bağlı oldukları bölümün adını listele" sorgusunda bölüm numarası değil adı istendiği için iki tablo birleştirilmelidir. Kartezyen çarpımdan sonra $MajorId = DId$ koşuluyla seçim yapılır; ya da doğrudan theta-join yazılır:

$$STUDENT \bowtie_{MajorId = DId} DEPT$$

Ders burada sona erdi. Hoca semijoin, antijoin ve iki antijoin içeren (bölme anlamı taşıyan) zor sorguların bir sonraki derste işleneceğini söyledi.

## Örnek Sorular

**1. Operatörlerin en az ve en çok satır sayısı** (derste sözlü, 00:19:32)

Seçim, izdüşüm, birleşim ve kesişimin sonucu en az ve en çok kaç satır olabilir?

> **Çözüm:** Seçim: en az 0, en çok $|r|$. İzdüşüm: tablo boş değilse en az 1, en çok $|r|$. Birleşim: en çok $|r| + |s|$ (örnekte 5 olabilirken ortak satır nedeniyle 4 çıktı). Kesişim: en az 0, en çok küçük tablonun satır sayısı. Birleşimin en az değeri için bkz. Bölüm 4.2'deki ders sonrası not.

**2. Theta-join'in en az ve en çok satır sayısı** (derste sözlü, 00:33:30)

İki tablonun theta-join sonucunda en az ve en çok kaç satır çıkabilir?

> **Çözüm:** En çok $|R| \cdot |S|$: yüklem hiçbir satırı elemezse kartezyen çarpımın tamamı çıkar. En az 0: hiçbir satır eşleşmezse. "En çok büyük tablo kadar" cevabı yanlıştır.

**3. Semijoin değişmeli midir?** (derste sözlü, 00:40:42)

$R \ltimes S = S \ltimes R$ midir?

> **Çözüm:** Hayır. $R \ltimes S$, $R$'nin satırlarını; $S \ltimes R$, $S$'nin satırlarını seçer. Örnekte $Employee \ltimes Dept$ "kayıtlı departmanlarda çalışan işçiler", $Dept \ltimes Employee$ "çalışanı olan departmanlar"dır. Antijoin de değişmeli değildir; equi-join ve natural join değişmelidir.

**4. Kesişim ile join'in farkı** (derste sözlü, 01:01:32)

Venn şemasında $A \bowtie B$ ile $A \cap B$ benzer görünür. Aralarındaki fark nedir?

> **Çözüm:** Kesişim uyumluluk ister ve bütün nitelikler üzerinden karşılaştırır; join yalnız koşuldaki nitelikler üzerinden eşleştirir. Kesişimin sonucu en çok küçük tablo kadar, join'in sonucu en çok $|R| \cdot |S|$ kadardır. Kesişim NULL'ları aynı sayar, join saymaz.

**5. Bölme** (ekrandan, 01:15:00)

$R(A,B)$ = {(a1,b1), (a2,b1), (a3,b1), (a4,b1), (a1,b2), (a3,b2), (a2,b3), (a3,b3), (a4,b3), (a1,b4), (a2,b4), (a3,b4)} ve $S(A)$ = {a1, a2, a3} için $R \div S$ nedir? SSN_PNOS ÷ SMITH_PNOS ne anlama gelir?

> **Çözüm:** $T_1 = \{b1,b2,b3,b4\}$, $(S \times T_1) - R = \{(a2,b2), (a1,b3)\}$, $T_2 = \{b2, b3\}$, $R \div S = T_1 - T_2 = \{b1, b4\}$. İkinci örnek "Smith'in çalıştığı bütün projelerde (1 ve 2) çalışan işçiler" sorgusudur; sonuç 123456789 ve 453453453'tür.

**6. Seçim ve izdüşümün sırası** (ekrandan, 02:05:00)

$Q6: \pi_{SName}(\sigma_{MajorId=10}(STUDENT))$ ile $Q7: \sigma_{MajorId=10}(\pi_{SName}(STUDENT))$ aynı mıdır?

> **Çözüm:** Hayır, Q7 yanlıştır. İzdüşümden sonra tabloda yalnız SName kalır; MajorId üzerinde seçim yapılamaz. İki seçim yer değiştirebilir, ama seçim ile o seçimin kullandığı niteliği atan izdüşüm yer değiştiremez.

**7. Sıralama ve gruplamada nitelik sırası** (derste sözlü, 02:07:04; ekrandan, 02:15:00)

$S_{GradYear,\ SName}(STUDENT)$ ile $S_{SName,\ GradYear}(STUDENT)$ aynı mıdır? $_{A,B}\mathcal{F}(R)$ ile $_{B,A}\mathcal{F}(R)$ denk midir?

> **Çözüm:** Sıralamalar aynı değildir: satırların sırası değişir, satır sayısı değişmez. Gruplamalar denktir: aynı gruplar ve aynı satırlar oluşur, yalnız sütunların yeri değişir.

**8. Gruplama sorguları** (ekrandan, 02:15:00)

Her bölüm için en küçük ve en büyük mezuniyet yılını; her bölümde her yıl mezun olan öğrenci sayısını gösteren ifadeleri yazın.

> **Çözüm:** $Q12: {}_{MajorId}\mathcal{F}_{Min(GradYear),\ Max(GradYear)}(STUDENT)$ → 10: 2004–2005, 20: 2001–2005, 30: 2003–2004. $Q13: {}_{MajorId,\ GradYear}\mathcal{F}_{Count(SId)}(STUDENT)$ → (10, 2004): 2, (10, 2005): 1, (20, 2001): 2, (20, 2004): 1, (20, 2005): 1, (30, 2003): 1, (30, 2004): 1.

**9. Sayma sorguları** (ekrandan, 02:25:00)

Bir bölümü olan öğrencilerin sayısını ve farklı bölümlerin sayısını veren ifadeleri yazın. Farklı bölüm sayısını CountDistinct kullanmadan da yazın.

> **Çözüm:** Bölümü olan öğrenci sayısı $\mathcal{F}_{Count(MajorId)}(STUDENT)$'tir; COUNT NULL'ları saymaz. Aynı sonuç $STUDENT \bowtie_{MajorId = DId} DEPT$ sonucunun satır sayısıdır. Farklı bölüm sayısı $\mathcal{F}_{CountDistinct(MajorId)}(STUDENT)$'tir; CountDistinct olmadan: $Q' = {}_{MajorId}\mathcal{F}(STUDENT)$, $Q'' = \mathcal{F}_{Count(MajorId)}(Q')$. Örnek tabloda sonuçlar 9 ve 3'tür.

**10. En çok A notu** (ekrandan, 02:40:00)

Herhangi bir şubede verilen en çok A sayısını bulun. Bu sayıyı veren şube hangisidir?

> **Çözüm:** $Q18 = \sigma_{Grade='A'}(ENROLL)$, $Q19 = {}_{SectionId}\mathcal{F}_{Count(EId)}(Q18)$ → 13: 1, 53: 2, $Q20 = \mathcal{F}_{Max(CountOfEId)}(Q19)$ → 2. Şube için $\pi_{SectionId}(Q19 \bowtie_{CountOfEId = MaxOfCountOfEId} Q20) = \{53\}$.

**11. Öğrenci ve profesör adlarının birleşimi** (ekrandan, 02:45:00)

Öğrencilerin ve profesörlerin adlarını tek listede bulun.

> **Çözüm:** $Q52 = \rho_{SName,\ Person}(\pi_{SName}(STUDENT))$, $Q53 = \rho_{Prof,\ Person}(\pi_{Prof}(SECTION))$, $Q54 = Q52 \cup Q53$.

**12. Kartezyen çarpımın SQL karşılığı** (derste sözlü, 02:46:37)

STUDENT ile DEPT'in kartezyen çarpımı SQL'de nasıl yazılır; join'e nasıl dönüşür?

> **Çözüm:** `SELECT * FROM STUDENT, DEPT` kartezyen çarpımdır. `WHERE MajorId = DId` eklenince ya da `FROM STUDENT INNER JOIN DEPT ON MajorId = DId` yazılınca join olur; ilişkisel cebirde $STUDENT \bowtie_{MajorId = DId} DEPT$.

## Dersin Toparlaması

Bu derste ilişkisel cebirin iki tablo operatörleri tamamlandı. Join, kartezyen çarpımdan sonra yapılan bir seçimdir. Theta-join yüklem yazar; natural join ortak adlı nitelikleri kullanır; outer join'ler eşleşmeyen satırları NULL ile tamamlar; semijoin ve antijoin sol tablonun eşleşen ve eşleşmeyen satırlarını verir. Venn şemaları yalnız sezgi verir; kesişim, fark ve birleşim join türleriyle denk değildir. Bölme "bütün" sözcüğüyle tanınır ve iki olumsuz adımdan oluşur: $T_1 - \pi_Y[(S \times T_1) - R]$. Kümeleme fonksiyonları $\mathcal{F}$'nin sağına, gruplama nitelikleri soluna yazılır; gruplamadan sonra yalnız bu nitelikler kalır, COUNT ise NULL saymaz.

Öğrenci kayıt veritabanı üzerindeki örnekler, sorgu kurarken önce bilginin hangi tablolarda olduğunu bulmanın, gereksiz join'den kaçınmanın ve işlemlerin sırasına (seçim ile izdüşüm, filtre ile gruplama) dikkat etmenin önemini gösterdi. Bir sonraki derste semijoin, antijoin ve bölme anlamı taşıyan daha zor sorgularla ilişkisel cebir bitirilecek, ardından SQL'e geçilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
