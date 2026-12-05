# Ders 1 Genişletilmiş Notu: Yığın Uygulamaları, Infix-Prefix-Postfix Notasyonları ve Algoritma Analizine Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Yığın ve yığın uygulamaları
- 2. Infix, prefix ve postfix notasyonları
- 3. Elle dönüşüm örnekleri
- 4. Prefix ve postfix ifadelerin değerini hesaplama
- 5. Yığın kullanan değerlendirme ve dönüşüm algoritmaları
- 6. Algoritma analizine giriş
- 7. Yürütme zamanı hesabı örnekleri
- 8. Fonksiyonların büyümesi ve asimptotik notasyon
- 9. Karmaşıklık kuralları
- 10. İteratif algoritmaların analizi
- 11. Öz yinelemeli algoritmaların analizi ve yineleme bağıntıları

## 1. Yığın ve yığın uygulamaları

Ders, veri yapıları konusunda daha önce anlatılan yığın (stack) yapısının hatırlatılmasıyla başlar. Yığının temel kuralı, ilk giren elemanın en son, son giren elemanın ilk çıkmasıdır. Yığın içinde ileri geri hareket etmek için yığın işaretçisi (Stack Pointer, SP) kullanılır. SP, bir dizide indisle nasıl ileri geri gidiliyorsa yığında aynı işi görür.

Slaytta işlemci içinde SP başta olmak üzere pek çok yığın uygulaması olduğu, bu derste ise iki uygulamaya ağırlık verileceği yazar: matematiksel ifadelerin birbirine dönüşümü ve matematiksel ifadelerin işlem önceliğine uygun olarak değerlendirilmesi (ekrandan, 00:05:00). Aynı slayta göre bir matematiksel ifadede operatör ve operandların yazılım sırası farklı notasyonlara göre yapılabilir. Sıralama farklı olsa da sonuç aynıdır. Bu notasyonlar, derleyicilerin operatör önceliği gibi konularında önemlidir. Slayttaki örnekte ifade $(A+B)*C$, operandlar $A$, $B$, $C$, operatörler $+$ ve $*$'dır.

## 2. Infix, prefix ve postfix notasyonları

Günlük hayatta kullanılan notasyon **infix** notasyonudur. "Fix" ek, "in" orta demektir. Operatör operandların ortasındadır: $A+B$ ya da $(A+B)*C$. Bilgisayarın bu notasyonla işlem yapması zorlayıcıdır. Bu yüzden **prefix** (ön ek, operatör başta) ya da **postfix** (son ek, operatör sonda) notasyonları kullanılır. Bu notasyonlara Polonya (Polish) notasyonu da denir.

$A+B$ örneğinde:

- Infix: $A+B$
- Prefix: $+AB$. Okunuşu: önde $+$ var, arkasındaki iki operand toplanacak.
- Postfix: $AB+$. Okunuşu: iki operandın arkasından gelen $+$ ile ikisi toplanacak.

Hoca, operand sırasının korunması gerektiğini en baştan vurgular. $7-9$ ile $9-7$ infix'te nasıl farklıysa prefix'te de farklıdır: $7-9$ için $-\,7\,9$, $9-7$ için $-\,9\,7$ yazılır. 7'den 9 çıkarılıyorsa 7 mutlaka solda kalmalıdır.

Bu konuda sorulabilecek soru türleri: infix verilip postfix ya da prefix istenmesi, prefix verilip postfix ya da infix istenmesi ve bunların bütün kombinasyonları. Hoca, bunları kâğıt kalemle rahatça yapabildiğini, ama kodunu yazmanın aynı kolaylıkta olmadığını söyler. Kodlarda genellikle yığın kullanıldığı için konu yığın uygulamaları içinde anlatılır.

> **Hocanın vurgusu:** Çarpma değişmeli olduğu için $3 \cdot 5 = 5 \cdot 3$ olsa da $3 \cdot 5$'in prefix'i $*\,3\,5$ yazılmalıdır, $*\,5\,3$ değil. Sonuç değişmese de bu yazım hatalıdır ve alışkanlık hâline gelirse çıkarma ve bölmede yanlış sonuç verir. $5-2$ yazılması gereken yerde $2-5$ yazılırsa anlam değişir.

## 3. Elle dönüşüm örnekleri

Elle dönüşümde yöntem şudur: ifade, işlem önceliği sırasıyla adım adım çözülür. Her adımda yapılan işlemin operatörü, prefix'te o işlemin iki operandının önüne, postfix'te arkasına yazılır. Elde edilen ara sonuç, sonraki işlemde tek bir operand gibi davranır. Hoca dönüşümü yaptıktan sonra ifadeyi farklı renkte bir kalemle yeniden okuyarak kontrol eder.

İşlem önceliği slaytta şöyle verilir (ekrandan, 00:20:00):

- 1. $\wedge$ (üs alma)
- 2. $/$ ve $*$
- 3. $+$ ve $-$

Parantezler bu kuralları değiştirmek için kullanılır. Aynı öncelikteki işlemler soldan sağa yapılır. Bu notasyonlarda üs alma yukarı ok ($\uparrow$) ile gösterilir.

### 3.1 $a+b-c$

İşlem sırası soldan sağadır: önce $a$ ile $b$ toplanır, sonra toplamdan $c$ çıkarılır.

- Prefix: önce $+\,a\,b$ yazılır. Bu sonuçtan $c$ çıkarılacağı için çıkarma bunun önüne gelir: $-\,+\,a\,b\,c$.
- Postfix: önce $a\,b\,+$, sonra $c$ ve çıkarma: $a\,b+c\,-$ (ekrandan, 00:15:00).

Hoca bunu sayılarla okur: $a=3$, $b=5$ ise toplam 8, $c=4$ ise $8-4$.

### 3.2 $2 \cdot (5+3)/4$

Slayttaki örnek ifadenin sonucu 4'tür (ekrandan, 00:20:00). Elle hesap: parantez $5+3=8$, çarpma ve bölme aynı öncelikte olduğundan soldan sağa $2 \cdot 8 = 16$, $16/4 = 4$.

- Prefix: $+\,5\,3$; bunu 2 ile çarpma: $*\,2\,+\,5\,3$; bunu 4'e bölme: $/\,*\,2\,+\,5\,3\,4$.
- Postfix: $5\,3\,+$; 2 ile çarpma: $2\,5\,3\,+\,*$; 4'e bölme: $2\,5\,3\,+\,*\,4\,/$ (ekrandan, 00:15:00).

**Soru:** 5 ile 3'ün toplandığı nereden belli? Belki 2 ile 53 toplanıyordur. **Cevap:** Postfix $2\,53\,+\,*\,4\,/$ okunursa $2+53=55$ olur, ama sonra gelen $*$ için çarpılacak ikinci bir operand kalmaz. Yani ifade tutarsız olur, demek ki sayı 53 değildir. Kodda 5 ve 3 yığında ayrı gözlerde durur, 53 olsaydı tek gözde dururdu. Kâğıt üzerinde ayrı sayıların arasına küçük bir boşluk bırakmak karışıklığı önler.

### 3.3 $(a+b)^2 \cdot (c/a)$

Önce parantezin içi yazılır: $+\,a\,b$. Sonra karesi alınır: $\uparrow + a\,b\,2$ (ekrandan, 00:15:00). Sonra ikinci parantez $c/a$: $/\,c\,a$. En son iki sonuç çarpılır.

- Prefix: $*\uparrow + a\,b\,2\,/\,c\,a$
- Postfix: $a\,b + 2 \uparrow c\,a\,/\,*$

Hoca, 2'nin yerinin önemli olduğunu gösterir: $\uparrow 2 + a\,b$ yazılırsa $a+b$'nin karesi değil, $2^{a+b}$ alınmış olur.

### 3.4 $\sqrt{b+5}$

Karekök, $\frac{1}{2}$. kuvvet olarak yazılır: $\sqrt{b+5} = (b+5)^{1/2}$. Notasyonda $\frac{1}{2}$ doğrudan yazılamaz, o da bir bölme işlemidir.

- Prefix: $\uparrow + b\,5\,/\,1\,2$. Okunuşu: $b$ ile 5 toplanır, 1 2'ye bölünür, toplamın $\frac12$. kuvveti alınır.
- Postfix: $b\,5 + 1\,2\,/\uparrow$. $1/2 = 0{,}5$ olduğundan toplamın $0{,}5$. kuvveti alınır.

### 3.5 Bir öğrencinin önerdiği ifade: $(a+b^c)^d + b \cdot c$

Hoca bir gönüllüden ifade ister. Bir öğrencinin önerisiyle ifade $(a+b^c)^d + b \cdot c$ olur (ekrandan, 00:25:00). Infix'te işlem sırası: $b^c$, $a$ ile toplama, toplamın $d$. kuvveti, $b \cdot c$, en son iki sonucun toplamı.

- Prefix: $\uparrow b\,c$; $+\,a \uparrow b\,c$; $\uparrow + a \uparrow b\,c\,d$; $*\,b\,c$; sonuç $+\uparrow + a \uparrow b\,c\,d * b\,c$.
- Postfix: $b\,c\uparrow$; $a\,b\,c \uparrow +$; $a\,b\,c\uparrow + d \uparrow$; $b\,c\,*$; sonuç $a\,b\,c\uparrow + d\uparrow b\,c * +$.

> **Hocanın vurgusu:** Prefix'te çarpı işareti iki operandın önüne konmalıdır ($*\,b\,c$). Çarpıyı $b$ ile $c$'nin arasına koymak infix'e dönmek olur.

## 4. Prefix ve postfix ifadelerin değerini hesaplama

Hoca aynı ifadeye sayısal değer verir: $(5+1^2)^2 + 3 \cdot 5$. Prefix'i $+\uparrow + 5 \uparrow 1\,2\,2 * 3\,5$'tir (ekrandan, 00:25:00).

Önce ifadenin prefix mi postfix mi olduğuna karar verilir. Postfix olsaydı en sonda mutlaka bir operatör olurdu; bu ifade sayılarla bittiği için prefix'tir. Hesap, arkasında iki operand bulunan operatörlerden başlar:

- $\uparrow 1\,2$: $1^2 = 1$
- $+\,5\,1$: $5 + 1 = 6$
- $\uparrow 6\,2$: $6^2 = 36$
- $*\,3\,5$: $3 \cdot 5 = 15$
- $+\,36\,15$: $36 + 15 = 51$

Sonuç 51'dir.

### 4.1 Derste verilen alıştırma: $(3 + 5^2/5 + 7)^2$

Hoca öğrencilere birkaç dakika verip prefix'i yazmalarını ister. İfadedeki bir sayıyı sonradan 4'ten 5'e değiştirir ve ifade $(3 + 5^2/5 + 7)^2$ olur (ekrandan, 00:30:00). Parantezin içinde en yüksek öncelik kare almadadır.

- $5^2$: $\uparrow 5\,2$
- 5'e bölme: $/\uparrow 5\,2\,5$
- 3 ile toplama (3 solda): $+\,3\,/\uparrow 5\,2\,5$ (ekrandan, 00:30:00)
- 7 ile toplama: $+\,+\,3\,/\uparrow 5\,2\,5\,7$
- Karesi: $\uparrow + + 3\,/\uparrow 5\,2\,5\,7\,2$

Hoca ilk yazışında 3'ü yanlış yere yazdığını fark edip düzeltir ve 3'ün toplama işaretinin hemen arkasında olması gerektiğini gösterir.

- Postfix: $5\,2\uparrow$; $5\,2\uparrow 5\,/$; $3\,5\,2\uparrow 5\,/\,+$; $3\,5\,2\uparrow 5\,/ + 7 +$; $3\,5\,2\uparrow 5\,/ + 7 + 2 \uparrow$.

Değer: $5^2 = 25$, $25/5 = 5$, $3+5 = 8$, $8+7 = 15$, $15^2 = 225$.

## 5. Yığın kullanan değerlendirme ve dönüşüm algoritmaları

Hoca bu kısımda slaytlardaki tabloları üzerinden geçer. Slaytları dersin diğer grubunu veren hocanın hazırladığını, bütün dönüşüm kombinasyonlarının slaytlarda bulunduğunu söyler. Bu derste kod yazdırılmayacağı için algoritmalar ayrıntılı işlenmez. Amaç, elle yapılan işin yığınla nasıl yapıldığını görmektir.

### 5.1 Infix ifadenin değerlendirilmesi (iki yığın)

Slayttaki varsayımlar: operandlar reel sayıdır, izin verilen operatörler $+, -, *, /, \wedge$'dir, boşluk ve parantez kullanılabilir. Yaklaşım iki yığın kullanmaktır: operand yığını sayıları, operatör yığını işlemleri tutar (ekrandan, 00:20:00).

Örnek ifade: $2 * (5 * (3+6)) / 15 - 2$ (ekrandan, 00:35:00). İfade soldan sağa sembol (token) sembol okunur:

- 2 operand yığınına, $*$ operatör yığınına, $($ operatör yığınına atılır.
- 5 operand yığınına, $*$ ve $($ operatör yığınına atılır.
- 3 operand yığınına, $+$ operatör yığınına, 6 operand yığınına atılır.
- İlk $)$ gelir: operand yığınından 6 ve 3, operatör yığınından $+$ çekilir, $6+3=9$ yapılır, 9 operand yığınına atılır, sonra $($ çekilir.
- İkinci $)$ gelir: 9 ve 5 ile $*$ çekilir, $9 \cdot 5 = 45$ atılır, $($ çekilir.
- $/$ gelir. $/$, $*$ ile eşit önceliktedir ve yığına atılır. 15 operand yığınına atılır.
- $-$ gelir. $-$, $/$'den düşük öncelikli olduğu için önce $45/15 = 3$ yapılır. $-$, $*$'dan da düşük öncelikli olduğu için $3 \cdot 2 = 6$ yapılır. Sonra $-$ yığına atılır.
- 2 operand yığınına atılır. İfade bitince operatör yığını boşalana kadar işlem yapılır: $6 - 2 = 4$.

Kapa parantez geldiğinde mutlaka daha önce açılmış bir açma parantezi vardır ve o da yığından çekilir. Her operatör işleminde yığına en son atılmış iki operand çekilir, işlem yapılır ve sonuç yeniden yığına atılır.

### 5.2 Prefix ifadenin değerlendirilmesi (tek yığın)

Örnek: $-\,/\,*\,20\,*\,50\,+\,3\,6\,300\,2$ (ekrandan, 00:40:00). Elle çözüm: $3+6 = 9$, $9 \cdot 50 = 450$, $450 \cdot 20 = 9000$, $9000 / 300 = 30$, $30 - 2 = 28$.

Yığınla çözümde ifade önce ters çevrilir: $2\;003\;6\;3\;+\;05\;*\;02\;*\;/\;-$. Ters çevirme çok basamaklı sayıları da tersine çevirdiği için her sayı yığına atılmadan önce yeniden ters çevrilir (003 → 300, 05 → 50, 02 → 20). Tek basamaklı sayılar değişmez.

- 2, 300, 6, 3 yığına atılır.
- $+$: 3 ve 6 çekilir, $3+6=9$ atılır.
- 50 atılır. $*$: 50 ve 9 çekilir, $450$ atılır.
- 20 atılır. $*$: 20 ve 450 çekilir, $9000$ atılır.
- $/$: 9000 ve 300 çekilir, $9000/300 = 30$ atılır.
- $-$: 30 ve 2 çekilir, $30 - 2 = 28$ atılır.

Yığında kalan 28, ifadenin değeridir.

### 5.3 Postfix ifadenin değerlendirilmesi

Postfix değerlendirmede de tek yığın kullanılır, ifade soldan sağa okunur. Hocanın okuduğu slayt örneğinde 2, 5, 3, 6 yığına atılır. $+$ gelince en son atılan 6 ve 3 çekilir, 9 atılır. $*$ ile $5 \cdot 9 = 45$ atılır. Hoca sonra yığından 90 ve 5'in çekilip $90/5 = 18$ bulunduğunu, 2 atıldıktan sonra $-$ ile $18 - 2 = 16$ sonucuna ulaşıldığını söyler.

<!-- BELİRSİZ: Bu slaytın karesi yok. Hocanın okuduğu değerlere göre ifade büyük olasılıkla 2 5 3 6 + * * 5 / 2 - biçimindedir (45 ile 2'nin çarpımı 90 adımı anlatımda atlanmış); ifadenin tam metni doğrulanamadı. -->

### 5.4 Infix'ten postfix'e dönüşüm

Örnek: $A+B*(C\uparrow D-E)$. Bir sonuç dizisi ve bir yığın kullanılır.

- $A$ sonuca yazılır. $+$ yığına atılır. $B$ sonuca yazılır.
- $*$ yığına atılır. $*$, $+$'dan yüksek öncelikli olduğu için bekler, çünkü sonradan daha yüksek öncelikli bir şey gelebilir.
- $($ yığına atılır. $C$ sonuca, $\uparrow$ yığına, $D$ sonuca yazılır.
- $-$ gelir. Yığının tepesindeki $\uparrow$, $-$'den yüksek öncelikli olduğu için önce sonuca alınır, $-$ yığına konur.
- $E$ sonuca yazılır. $)$ gelince $-$ sonuca alınır, $($ yığından çıkarılır.
- İfade bitince yığında kalan $*$ ve $+$ sırayla sonuca alınır.

Sonuç: $A\,B\,C\,D\uparrow E - * +$. Algoritmada iki şeye dikkat edilir: işlem önceliği kontrolü ve kapa parantez gelince önceden açılmış parantezin yığından çıkarılması.

### 5.5 Infix'ten prefix'e dönüşüm

Aynı ifade için slayttaki yöntem (ekrandan, 00:45:00):

- Infix: $A+B*(C\wedge D-E)$
- Ters çevrilmiş: $)E-D\wedge C(*B+A$
- Parantezleri değiştirilmiş: $(E-D\wedge C)*B+A$

Bu ifadeye postfix dönüşümündeki yöntem uygulanır. Sonuç dizisi $EDC\wedge-B*A+$ olur. Bu ters çevrilince prefix elde edilir: $+A*B-\wedge CDE$.

### 5.6 Postfix'ten infix'e dönüşüm

Slayttaki postfix ifadede $A$, $B$, $C$ yığına atılır. Bölme gelince $B$ ve $C$ çekilir, $B/C$ yığına atılır. Çıkarma gelince $B/C$ ve $A$ çekilir, $A - B/C$ atılır. Sonra $A$, $K$ atılır, bölme ile $A/K$ oluşur. $L$ atılır, çıkarma ile $A/K - L$ oluşur. Çarpma gelince iki ara sonuç çarpılır:

$$(A - B/C) * (A/K - L)$$

Slaytlarda prefix-infix, prefix-postfix ve postfix-prefix dönüşümleri de vardır. Hoca bunların üzerinden geçmez.

### 5.7 Konunun özeti

Bilgisayarda infix notasyonuyla işlem yapmak zordur. Yığın kullanılarak ifade prefix ya da postfix'e çevrilip işlem yapmak çok daha uygundur. Bazı algoritmalarda tek, bazılarında iki yığın gerekir ve öncelikler hep gözetilir. Bu derste algoritma geliştirilmez; beklenen, verilen infix ifadenin prefix ve postfix'e çevrilebilmesidir.

## 6. Algoritma analizine giriş

Aradan sonra ders algoritma analizine geçer. Hoca, algoritma analizinin bölümün zorunlu ve zor derslerinden biri olduğunu, burada yalnız bir başlangıç yapılacağını söyler. Konunun ayrıntıları algoritma analizi dersinde görülür.

Bir algoritmayı analiz etmek şunları incelemek demektir:

- doğruluk,
- zaman verimliliği (süre),
- bellek olarak kullanılan alan,
- çözümün optimal olup olmadığı.

İki yaklaşım vardır:

- **Teorik yaklaşım:** Zaman verimliliği, temel işlemin tekrar sayısı girdi boyutunun bir fonksiyonu olarak belirlenerek analiz edilir. Problemin boyutu fonksiyonun girdisidir. Temel işlemler (karşılaştırma, döngü, atama, fonksiyon çağırma, toplama, çıkarma) algoritmanın çalışma süresini belirler. Analiz için hangi işlemin sayılacağı seçilir.
- **Kaba (deneysel) yaklaşım:** Bir girdi verisi seçilir. Zaman birimi milisaniye ya da yürütülen temel işlem adımı sayısı olarak belirlenir. Program 10, 20 gibi farklı boyutlarda veriyle çalıştırılıp ölçülür.

Girdi boyutu ve temel işlem örnekleri:

- $n$ elemanlı dizide eleman arama: girdi boyutu $n$, temel işlem karşılaştırma.
- İki matrisin çarpımı: girdi boyutu matrisin boyutu ya da toplam eleman sayısı, temel işlem çarpma.
- Bir tamsayının asal olup olmadığını kontrol etme: girdi boyutu sayının ikili gösterimindeki basamak sayısı, temel işlem bölme (mod alma).
- Çizge problemi: girdi boyutu düğüm ve kenar sayısı, temel işlem düğüm ve kenarların gezilmesi.

Genellikle yürütme zamanı (running time, $T(n)$) hesaplanır. Alan maliyeti (space cost) kullanılan veri yapılarına, bunların ne kadar yer tuttuğuna ve fonksiyonların öz yinelemeli olup olmadığına bağlı olduğu için hesaplaması daha zordur.

Yürütme zamanı, algoritmanın işlevini yerine getirmesi için kabul edilen işlemlerden kaç tanesinin yürütülmesi gerektiğini gösteren matematiksel ifadedir. Örneğin $T(n) = 2n^2 - 2n + 5$ olabilir; $n$ ifadenin bağımsız değişkenidir (ekrandan, 01:20:00). Slayttaki sınıflama:

- $T(n) = 1$: sabit
- $T(n) = \log n$: logaritmik
- $T(n) = n$: lineer
- $T(n) = n^2$: karesel

Asimptotik ifadeler olarak Big-O, Big-Omega ve Big-Theta kullanılır. Pratikte hep Big-O, yani en kötü durum konuşulur. Hoca bunu sıralama örneğiyle açıklar: dizi zaten sıralı verilmişse yapılacak iş çok azdır, tam ters sıralıysa en büyük karmaşıklık ortaya çıkar, kısmen sıralıysa ortada bir değer elde edilir.

> **Ders sonrası not:** Hoca Big-Theta'yı "ortalama" diye tanıttı. Doğrusu: Big-O üst sınır, Big-Omega alt sınır, Big-Theta hem alt hem üst sınır olan sıkı (tight) sınırdır. En kötü, en iyi ve ortalama durum ise ayrı bir kavramdır ve bu üç notasyondan herhangi biriyle ifade edilebilir.

## 7. Yürütme zamanı hesabı örnekleri

### 7.1 Ortalama bulma

Algoritmada toplam değişkenine 0 atanır, `for (k=0; k<n; k++)` döngüsünde $A[k]$ toplama eklenir, sonra ortalama hesaplanır. İşlem sayıları:

- `toplam = 0`: 1 atama.
- Döngü: `k=0` 1 kez; `k<n` kontrolü 0'dan başladığı için $n+1$ kez; `k++` $n$ kez. Toplam $2n+2$.
- Döngü içi: bir toplama ve bir atama, her biri $n$ kez: $2n$.
- Döngü dışı: bir bölme ve bir atama: 2.
- Hoca bir işlemi daha 1 olarak sayar.

$$T(n) = 1 + (2n+2) + 2n + 2 + 1 = 4n + 6$$

Karmaşıklıkta sabitlerin önemi yoktur. $n$'den başka değişken olmadığından karmaşıklık $O(n)$'dir.

### 7.2 En küçüğü bulma

Slayttaki kod (ekrandan, 01:25:00):

```c
float BulEnkucuk(float A[])
{
    float enkucuk;
    int k;
    enkucuk = A[0];
    for (k = 1; k < n; k++)
        if (A[k] < enkucuk)
            enkucuk = A[k];
    return enkucuk;
}
```

- `enkucuk = A[0]`: 1 işlem.
- Döngü: `k=1` 1 kez, `k<n` $n$ kez, `k++` $n-1$ kez: $1 + n + (n-1) = 2n$.
- `if` karşılaştırması: $n-1$ kez.
- `enkucuk = A[k]` ataması: koşulun kaç kez sağlanacağı girdiye bağlıdır. En kötü durumda her adımda sağlanır: $n-1$ kez.
- `return`: 1.

$$T(n) = 1 + 2n + (n-1) + (n-1) + 1 = 4n$$

Karmaşıklık $O(n)$, yani lineerdir.

> **Hocanın vurgusu:** Bir koşulun kaç kez sağlanacağı bilinemiyorsa her zaman en kötü durum düşünülür.

### 7.3 Selection sort

Slayttaki kod ve tablo (ekrandan, 01:30:00):

```java
public static int[] selectionsort(int[] A, int n)
{
    int tmp;
    int min;
    for (int i = 0; i < n-1; i++)        // I
    {
        min = i;                         // II
        for (int j = i; j < n; j++)      // III
        {
            if (A[j] < A[min]) {         // IV
                min = j;                 // V
            }
        }
        tmp = A[i];                      // VI
        A[i] = A[min];
        A[min] = tmp;
    }
    return A;                            // VII
}
```

| Satır | İşlem | Tekrar | Toplam |
|---|---|---|---|
| I | 1, 1, 1 | $1, n, n$ | $2n+1$ |
| II | 1 | $n$ | $n$ |
| III | 1, 1, 1 | $n,\ n(n+1)/2,\ n(n+1)/2$ | $n + 2n(n+1)/2$ |
| IV | 1 | $n(n+1)/2$ | $n(n+1)/2$ |
| V | 1 | $n(n+1)/2$ | $n(n+1)/2$ |
| VI | 1, 1, 1 | $n, n, n$ | $3n$ |
| VII | 1 | 1 | 1 |

III numaralı satırda dikkat gerekir. `j=i` ataması dış döngü her döndüğünde bir kez, yani $n$ kez yapılır. `j<n` kontrolünün sayısını hoca $n=10$ ile gösterir: $i=0$ iken $j$ 0'dan 10'a, $i=1$ iken 1'den 10'a döner ve böyle devam eder. Kontrol sayıları $10, 9, 8, \dots, 1$ olur. Bunların toplamı 1'den $n$'e kadar sayıların toplamıdır: $\frac{n(n+1)}{2}$. Artırma da aynı mertebededir. IV ve V numaralı satırlar en kötü durumda iç döngünün her dönüşünde yapılır.

$$T(n) = 4\cdot\frac{n(n+1)}{2} + 7n + 2 = 2n^2 + 2n + 7n + 2 = 2n^2 + 9n + 2$$

$n$ büyüdükçe küçük terimler önemsizleşir: $n = 100$ için $n^2 = 10000$, $9n = 900$. Sabitler de atılınca karmaşıklık $O(n^2)$'dir.

### 7.4 Matris toplamı (derste verilen alıştırma)

Hoca öğrencilere kısa süre verip şu kodun $T(n)$'ini hesaplamalarını ister (ekrandan, 01:35:00):

```c
for (i = 0; i < n; i++)
    for (j = 0; j < m; j++)
        C[i][j] = A[i][j] + B[i][j];
```

- Dış döngü: $1 + (n+1) + n = 2n + 2$.
- İç döngü: kendi içinde $1 + (m+1) + m = 2m+2$; dış döngü $n$ kez döndüğü için $(2m+2)n$.
- Döngü gövdesi: bir toplama ve bir atama, iç döngüden $m$, dış döngüden $n$ kez: $2mn$.

Toplam $4mn + 4n + 2$ olur. Bütün ifadeler $n$ cinsinden istenirse $m = n$ alınır: $T(n) = 4n^2 + 4n + 2$. Matris toplamının karmaşıklığı $O(n^2)$'dir.

Hoca, yürütme zamanının zaten karmaşıklığı ($n^2$, $\log n$, $n \log n$ gibi) söyleyebilmek için yazıldığını, karmaşıklığın en büyük değeri veren terimden okunduğunu belirtir.

## 8. Fonksiyonların büyümesi ve asimptotik notasyon

### 8.1 Büyüme hızı neden önemlidir?

Problemin boyutu büyüdükçe algoritmanın ne kadar sürede çalışacağını bilmek isteriz. 1000 elemanlı bir diziyi sıralamak 100 elemanlıdan uzun sürer, ama asıl soru ne kadar uzun süreceği, yani büyümenin nasıl olduğudur. Büyümesi daha küçük olan algoritma seçilmelidir.

Slayttaki tablo (ekrandan, 01:40:00):

| $n$ | $\log_2 n$ | $n$ | $n\log_2 n$ | $n^2$ | $n^3$ | $2^n$ | $n!$ |
|---|---|---|---|---|---|---|---|
| $10$ | 3.3 | $10^1$ | $3.3\cdot10^1$ | $10^2$ | $10^3$ | $10^3$ | $3.6\cdot10^6$ |
| $10^2$ | 6.6 | $10^2$ | $6.6\cdot10^2$ | $10^4$ | $10^6$ | $1.3\cdot10^{30}$ | $9.3\cdot10^{157}$ |
| $10^3$ | 10 | $10^3$ | $1.0\cdot10^4$ | $10^6$ | $10^9$ | | |
| $10^4$ | 13 | $10^4$ | $1.3\cdot10^5$ | $10^8$ | $10^{12}$ | | |
| $10^5$ | 17 | $10^5$ | $1.7\cdot10^6$ | $10^{10}$ | $10^{15}$ | | |
| $10^6$ | 20 | $10^6$ | $2.0\cdot10^7$ | $10^{12}$ | $10^{18}$ | | |

Girdi $10$'dan $10^6$'ya çıkarken $\log_2 n$ yalnız $3{,}3$'ten $20$'ye çıkar. $n!$ ise $n = 10^2$'de okunamayacak kadar büyüktür. Yanındaki grafikte $1$, $\log n$, $n$, $n\log n$, $n^2$, $2^n$ ve $n!$ eğrileri vardır; $n!$ çok küçük $n$ değerlerinden itibaren hızla yükselir.

Aynı problemi çözen iki algoritmadan biri $\log n$, diğeri $n^2$ karmaşıklığındaysa $n^2$ olanı seçmek akıl kârı değildir. Hoca iki örnek daha verir: büyüme hızı daha küçük olan $T_B$ seçilir; $T_B = n^2$, $T_A = 50n$ ise büyük girdiler için $T_A$ seçilir.

### 8.2 Analiz türleri ve terminoloji

En kötü durum (worst case), en iyi durum (best case) ve ortalama durum (average case) incelenebilir; pratikte en kötü durum esas alınır. Bir karmaşıklık tablosunda logaritmik, lineer ($n$), linearitmik ($n\log n$), polinomsal ($n^b$), üstel ($b^n$), faktöriyel ($n!$) ve sabit karmaşıklık terimleri kullanılır. Slayttaki bir grafikte bu sınıflar "excellent", "good", "fair", "bad", "horrible" diye renklendirilmiştir.

### 8.3 Big-O tanımı

Tanım (ekrandan, 01:45:00): $f$ ve $g$ tamsayı kümesinden veya reel sayı kümesinden reel sayılara tanımlanmış olsun ($\mathbb{Z}^+ \to \mathbb{R}$). $x > k$ olduğunda

$$|f(x)| \le C\,|g(x)|$$

eşitsizliğini sağlayan $C$ ve $k$ sabitleri varsa $f(x) = O(g(x))$'tir.

Örnek: $f(x) = x^2 + 2x + 1$ için $O(x^2)$ olduğu gösterilir. $x > 1$ ise $x < x^2$ ve $1 < x^2$'dir. Bu yüzden $2x$ yerine $2x^2$, $1$ yerine $x^2$ yazılarak

$$x^2 + 2x + 1 \le x^2 + 2x^2 + x^2 = 4x^2$$

elde edilir. $C = 4$ ve $k = 1$ ile $f(x) = O(x^2)$ olur. Hoca, farklı $C$ ve $k$ seçimleriyle de aynı sonuca ulaşıldığını söyler. Pratikte yürütme zamanındaki en büyük değeri veren terim karmaşıklığı verir. Hoca ispat kısmının bu derste önemli olmadığını belirtir.

> **Ek bilgi (derste anlatılmadı):** Big-Omega tanımı Big-O'nun tersidir: $x > k$ için $|f(x)| \ge C|g(x)|$. Big-Theta ise $C_1|g(x)| \le |f(x)| \le C_2|g(x)|$ biçimindedir; hoca da Big-Theta için böyle $C_1$ ve $C_2$ sabitlerinin bulunması gerektiğini slayttan okur.

### 8.4 Tipik karmaşıklık örnekleri

- $O(1)$: girdi boyutundan bağımsız işlemler; örneğin bağlı listeye bir eleman ekleme.
- $O(\log n)$: ikili arama (binary search), çünkü arama aralığı her adımda yarıya bölünür.
- $O(n)$: sırasız bir dizide eleman arama.
- $O(n \log n)$: quick sort, merge sort gibi böl ve yönet algoritmaları. Dizi sürekli ikiye bölünür ($\log n$ düzey) ve bu iş $n$ eleman için yapılır.
- $O(n^2)$: bubble sort gibi sıralamaların çoğu.
- $O(n^3)$: üç iç içe döngü; lineer denklem takımları.
- $O(2^n)$: Hanoi kuleleri. Üç çubuk ve büyükten küçüğe dizili halkalar en az hamleyle başka bir çubuğa taşınır.

Sıralı arama örneğinde en kötü durum $O(n)$'dir. En iyi durumda aranan eleman ilk sıradadır, $O(1)$. Ortalama durumda elemanın 1., 2., ..., $n$. sırada bulunma ihtimalleri göz önüne alınır ve 1'den $n$'e kadar sayıların toplamından gelen bir ifade yazılır.

Slaytlarda arama algoritmalarının (DFS, BFS gibi çizge algoritmaları dahil, düğüm ve kenar sayısına bağlı) ve sıralama algoritmalarının zaman ve alan karmaşıklıkları da tablo olarak verilir. Quick sort genelde $n \log n$'dir, çok kötü durumda $n^2$ olabilir. Heap sort ve merge sort $n \log n$'dir. Bellek kısıtlıysa alan karmaşıklığına, hız önemliyse zaman karmaşıklığına bakılarak algoritma seçilir.

## 9. Karmaşıklık kuralları

### 9.1 Birden fazla alt programdan oluşan algoritma

Bir algoritma birden fazla alt programdan oluşabilir (ekrandan, 01:55:00). $f_1$'in karmaşıklığı $O(n^c)$, $f_2$'nin $O(n^d)$ ve $1 < c < d$ ise algoritmanın karmaşıklığı en uzun süren alt programınkidir:

$$\max(O(n^c), O(n^d)) = O(n^d)$$

Hocanın tahtada verdiği diğer örnekler:

- $\log n$ ve $n$: $n$ daha büyük, karmaşıklık $O(n)$.
- $2^n$ ve $n^2$: $O(2^n)$.
- $n^2$ ve $n^2$: $O(n^2)$.

### 9.2 $f(n) = 3n\log(n!) + (n^2+3)\log n$

$n$ pozitif tamsayı olmak üzere bu fonksiyonun Big-O'su sorulur. İfade iki parçaya ayrılır.

Birinci parça $3n \cdot \log(n!)$ bir çarpımdır:

- $3n \to O(n)$
- $n!$ yaklaşık $n^n$ alınır, $\log(n^n) = n \log n$, yani $\log(n!) \to O(n\log n)$
- Çarpım: $O(n) \cdot O(n\log n) = O(n^2 \log n)$

İkinci parça $(n^2 + 3)\log n$ açılınca $n^2 \log n + 3\log n$ olur. Toplamda en büyüğü alınır: $O(n^2\log n)$.

İki parça toplandığı için yine en büyüğü alınır. İkisi de $n^2 \log n$ olduğundan sonuç $O(n^2 \log n)$'dir.

> **Hocanın vurgusu:** Çarpım varsa iki terimin karmaşıklıkları çarpılır, toplamda maksimum olan alınır. Bu tür ifadelerde hangisinin büyük olduğu hemen söylenemez, ara işlemler gerekir.

**Soru:** $\log(n!)$'den $n^n$'e nasıl geçildi? **Cevap:** Hoca, $n!$ ifadesinin karmaşıklıkta yaklaşık $n^n$ olarak alındığını söyler; ispatının uzun olduğunu ve şimdilik böyle kabul edilmesini ister. $n!$ ve $n^n$ fonksiyonları artan $n$ değerleri için çizdirilirse büyümelerinin yakın olduğu görülebilir. Karmaşıklık sınıfı olarak "$\log n!$" diye ayrı bir gösterim kullanılmaz; ya $n!$ kalır ya da logaritma $n$ cinsinden yazılır.

> **Ders sonrası not:** Kesin ilişki şudur: $n! \le n^n$ olduğundan $\log(n!) \le n\log n$, yani $\log(n!) = O(n\log n)$'dir. Ayrıca $n! \ge (n/2)^{n/2}$ olduğundan $\log(n!) = \Theta(n\log n)$'dir. Yani $n!$ ile $n^n$ aynı mertebede değildir ($n^n$ çok daha hızlı büyür), ama logaritmaları aynı mertebededir. Derste bulunan $O(n^2\log n)$ sonucu doğrudur.

### 9.3 $F(x) = (x+1)\log(x^2+1) + 3x^2$

Slayttaki çözüm (ekrandan, 02:00:00):

- $O(x+1) \to O(x)$ (sabit atılır).
- $O(\log(x^2+1)) \to O(\log x^2) \to O(2\log x) \to O(\log x)$. Logaritmanın içindeki $+1$ önemsizdir, üs logaritmanın önüne düşer, sabit 2 atılır.
- İki terim çarpıldığı için: $O(x \log x)$.
- $3x^2 \to O(x^2)$.
- Toplamda maksimum alınır: $x^2$, $x\log x$'ten büyüktür.

Sonuç: $F(x) = O(x^2)$.

## 10. İteratif algoritmaların analizi

İteratif algoritmalar baştan sona bir kez işleyerek çalışır. Öz yinelemeli algoritmalar ise kendini çağırarak ilerler ve durma noktasına gelince ters yönde işlem yapar. Öz yinelemeli olmayan algoritmalarda analiz adımları: girdi boyutu belirlenir, temel işlemler sayılır, durum analizleri belirlenir, $T(n)$ hesaplanır ve asimptotik notasyonla karmaşıklık bulunur.

### 10.1 Insertion sort

Insertion sort ikinci elemandan başlar ve onu anahtar (key) olarak alır. Anahtarın solundaki zaten sıralı kısma bakılır, anahtardan büyük elemanlar birer sağa kaydırılır ve anahtar açılan yere konur. Hocanın slayttan anlattığı örnek dizi: 11, 7, 15, 3, 16, 13.

- Anahtar 7: 11, 7'den büyük, sağa kayar. 7 başa gelir: 7, 11, 15, 3, 16, 13.
- Anahtar 15: 11'den büyük. 11'den büyükse 7'den de büyüktür, işlem yapılmaz.
- Anahtar 3: 15, 11 ve 7'den küçüktür. Üçü de sağa kayar, 3 başa gelir: 3, 7, 11, 15, 16, 13.
- Anahtar 16: 15'ten büyük, işlem yok.
- Anahtar 13: 16 ve 15'ten küçük, 11'den büyük. 16 ve 15 sağa kayar, 13 araya girer: 3, 7, 11, 13, 15, 16.

Slayttaki kitap örneği sözde kod (ekrandan, 02:20:00):

| No | Satır | Maliyet | Tekrar |
|---|---|---|---|
| 1 | for $j \leftarrow 2$ to length$[A]$ | $c_1$ | $n$ |
| 2 | do key $\leftarrow A[j]$ | $c_2$ | $n-1$ |
| 3 | (yorum) Insert $A[j]$ into the sorted sequence $A[1..j-1]$ | 0 | $n-1$ |
| 4 | $i \leftarrow j-1$ | $c_4$ | $n-1$ |
| 5 | while $i>0$ and $A[i] >$ key | $c_5$ | $\sum_{j=2}^{n} t_j$ |
| 6 | do $A[i+1] \leftarrow A[i]$ | $c_6$ | $\sum_{j=2}^{n} (t_j - 1)$ |
| 7 | $i \leftarrow i-1$ | $c_7$ | $\sum_{j=2}^{n} (t_j - 1)$ |
| 8 | $A[i+1] \leftarrow$ key | $c_8$ | $n-1$ |

3 numaralı satır yalnız bir açıklamadır, maliyeti 0'dır. $t_j$, $j$ için while döngüsünün kaç kez kontrol edildiğidir. Hoca maliyet sabitlerinin kafa karıştırdığını söyleyip aynı hesabı bildiğimiz yoldan yapar (ekrandan, 02:25:00):

- for satırı: $1 + n + (n-1)$.
- key ataması ve $i \leftarrow j-1$: her biri $n-1$.
- while döngüsü: $j=2$ iken $i=1$, $j=3$ iken $i=2$ ve böyle devam eder. En kötü durumda kontrol sayıları $1, 2, \dots$ biçiminde artar ve toplam $\frac{n(n+1)}{2}$ mertebesindedir.
- Döngü içindeki satırlar da aynı mertebede tekrar eder.

Toplamda en büyük üslü terim $n^2$'dir, karmaşıklık $O(n^2)$'dir. Kısaca: iç içe iki döngü vardır ve en kötü durumda ikisi de $n$ kez döner.

### 10.2 Selection sort

Hoca, koda bakarak karmaşıklığın hemen söylenebileceğini gösterir. Dış döngü $n-1$ kez döner. İç döngü $i+1$'den $n$'e gider; $i=0$ iken $n-1$, $i=1$ iken $n-2$ ve en son 1 kez döner. Bu toplam $1 + 2 + \dots + (n-1) = \frac{n(n-1)}{2}$'dir. Toplam yürütme zamanında en büyük terim $n^2$ olduğundan karmaşıklık $O(n^2)$'dir.

<!-- BELİRSİZ: Hoca selection sort'un çalışmasını bir örnek dizi (altyazıda 17, 33, 14, 27, 18 gibi sayılar geçiyor) üzerinde anlatıyor; bu slaytın karesi yok ve anlatılan yer değiştirme adımları altyazıdan güvenilir biçimde çıkarılamadı. -->

## 11. Öz yinelemeli algoritmaların analizi ve yineleme bağıntıları

Öz yinelemeli fonksiyonların analizi, öz yinelemeli olmayan algoritmalar kadar kolay değildir. Slayttaki adımlar (ekrandan, 02:30:00):

- $n$ girdi boyutu (input size) belirlenir.
- Algoritmanın temel operasyonu (basic operation) saptanır.
- Temel işlemin gerçekleştirilme sayısının aynı boyuttaki farklı girişlere göre değişip değişmediği kontrol edilir. Değişiyorsa en kötü, ortalama ve en iyi durum ayrı ayrı incelenir.
- Temel işlemin kaç kez yürütüldüğünü ifade eden uygun bir başlangıç koşuluyla bir öz yineleme bağıntısı (recurrence relation) kurulur.
- Bağıntı uygun bir yöntemle çözülür ve elde edilen $T(n)$ asimptotik notasyonla ifade edilir.

Yineleme bağıntısı, bir değerin kendinden önceki değerlere bağlı olarak tanımlanmasıdır. Örneğin $T(5)$'i bulmak için $T(4)$, onun için $T(3)$, onun için $T(2)$ gerekir. Bağıntının kurulması konusu derste daha sonra ele alınacaktır; burada kurulmuş bağıntılar verilir.

### 11.1 İleri yerine koyma (forward substitution)

Öz yinelemeli algoritmalarda en sık kullanılan çözüm yöntemi ileri yerine koymadır. Örnek: $T(n) = T(n-1) + 1$, başlangıç koşulu $T(1) = 2$.

- $T(2) = T(1) + 1 = 3$
- $T(3) = T(2) + 1 = 4$
- $T(4) = T(3) + 1 = 5$
- $T(5) = T(4) + 1 = 6$

Örüntüden $T(n) = n + 1$ yazılır. Kontrol: $T(n-1) = (n-1) + 1 = n$ yerine konunca $T(n) = n + 1$ bulunur, eşitlik sağlanır.

### 11.2 1'den $n$'e kadar sayıların toplamı

$1 + 2 + \dots + n = \frac{n(n+1)}{2}$ formülü Gauss'a atfedilir (ekrandan, 02:35:00). Toplam bir satıra, ters sırası altına yazılır:

$$\begin{array}{ccccc} 1 & + 2 & + \dots & + (n-1) & + n \\ n & + (n-1) & + \dots & + 2 & + 1 \end{array}$$

Alt alta her çiftin toplamı $n+1$'dir ve $n$ tane çift vardır. Toplam iki kez yazıldığı için ikiye bölünür: $\frac{n(n+1)}{2}$.

Aynı toplam öz yinelemeli olarak $f(n) = n + f(n-1)$, $f(1) = 1$ biçiminde yazılır. $f(5)$ istenirse:

- $f(5) = 5 + f(4)$; $f(4)$ bilinmiyor.
- $f(4) = 4 + f(3)$, $f(3) = 3 + f(2)$, $f(2) = 2 + f(1)$.
- $f(1) = 1$ verilmiş. Geri dönülerek: $f(2) = 3$, $f(3) = 6$, $f(4) = 10$, $f(5) = 15$.

Bu hesap yapılırken 5, 4, 3, 2 sırasıyla yığına atılır. $f(1) = 1$'e ulaşınca yığından 2 çekilip 3, sonra 3 çekilip 6, 4 çekilip 10, 5 çekilip 15 bulunur. Öz yinelemeli fonksiyonlar böyle çalışır: aynı işlem farklı bir girdiyle tekrar edilir, ara değerler yığında tutulur, durma noktasından sonra sırayla çekilerek işlem tamamlanır. Formülle de kontrol: $\frac{5 \cdot 6}{2} = 15$.

### 11.3 Faktöriyel

Slayttaki algoritma (ekrandan, 02:40:00):

```text
factorial(n):
    if n is 0
        return 1
    return n * factorial(n-1)
```

Durma noktası $n = 0$'dır, $0! = 1$. Hoca $n = 4$ ile çalıştırır: 4, 3, 2, 1 sırasıyla yığına atılır ($4 \cdot f(3)$, $3 \cdot f(2)$, $2 \cdot f(1)$, $1 \cdot f(0)$). $f(0) = 1$ dönünce yığından çekilerek $1 \cdot 1 = 1$, $1 \cdot 2 = 2$, $2 \cdot 3 = 6$, $6 \cdot 4 = 24$ bulunur.

Maliyet: `factorial(0)` yalnız 1 karşılaştırma yapar. `factorial(n)` her çağrıda 1 karşılaştırma, 1 çarpma ve 1 çıkarma yapar. Buradan

$$T(n) = T(n-1) + 3, \qquad T(0) = 1$$

bağıntısı kurulur. Çözüm, $n$ yerine sırayla $n-1$, $n-2$, ... koyarak yapılır:

$$T(n) = T(n-1) + 3 = T(n-2) + 6 = T(n-3) + 9 = T(n-4) + 12 = \dots = T(n-k) + 3k$$

$T(0) = 1$ bilindiği için $n - k = 0$, yani $k = n$ alınır:

$$T(n) = T(0) + 3n = 1 + 3n$$

Karmaşıklık $O(n)$'dir. Hoca, öz yinelemeli fonksiyonları yazmanın kolay olduğunu, ama analizlerinin daha zor olduğunu belirtir.

> **Hocanın vurgusu:** Öz yinelemeli fonksiyonlar kendini çağırır ve mutlaka bir durma noktası olmalıdır. Durma noktası verilmezse fonksiyon kendini sürekli çağırır. Geri dönülerek yapılan işlemlerdeki ara adımlar yığına atılır ve yığından çekilerek işlemler tamamlanır.

Hoca, algoritma analizinin ayrıntılarının algoritmalar dersinde görüleceğini, bu derste yalnız konunun içinde bahsedilmesi gerektiği için anlatıldığını söyler.

## Örnek Sorular

**Soru 1** (ekrandan, 00:25:00): Prefix gösterimi $+\uparrow + 5 \uparrow 1\,2\,2 * 3\,5$ olan ifadenin değeri nedir?

> **Çözüm:** İfade sayılarla bittiği için prefix'tir. $1^2 = 1$, $5 + 1 = 6$, $6^2 = 36$, $3 \cdot 5 = 15$, $36 + 15 = 51$.

**Soru 2** (ekrandan, 00:30:00): $(3 + 5^2/5 + 7)^2$ ifadesinin prefix ve postfix gösterimini yazın, değerini hesaplayın.

> **Çözüm:** Prefix: $\uparrow + + 3\,/\uparrow 5\,2\,5\,7\,2$. Postfix: $3\,5\,2\uparrow 5\,/ + 7 + 2 \uparrow$. Değer: $25/5 = 5$, $3 + 5 = 8$, $8 + 7 = 15$, $15^2 = 225$.

**Soru 3** (ekrandan, 00:55:00): Hocanın daha önce bir vizede sorulduğunu söylediği soru: $\sqrt{\dfrac{b^2 - 4ac}{2b}}$ ifadesinin prefix ve postfix notasyonunu yazın; $a$, $b$, $c$'ye değer verilirse sonucu hesaplayın.

> **Çözüm:** İşlem sırası: $b^2$; $4 \cdot a$; $(4a) \cdot c$; $b^2 - 4ac$; $2 \cdot b$; bölme; $1/2$; bölümün $\frac12$. kuvveti.
>
> Prefix: $\uparrow\,/\,-\uparrow b\,2\,*\,*\,4\,a\,c\,*\,2\,b\,/\,1\,2$ (ekrandan, 00:55:00)
>
> Postfix: $b\,2\uparrow 4\,a * c * - 2\,b * / 1\,2\,/\uparrow$ (ekrandan, 01:00:00)

> **Çözüm (derste verilmedi):** Hocanın örnek olarak andığı $a = 2$, $b = 5$, $c = 3$ değerleriyle: $b^2 = 25$, $4ac = 24$, $25 - 24 = 1$, $2b = 10$, $1/10 = 0{,}1$, $0{,}1^{1/2} \approx 0{,}3162$.

**Soru 4** (ekrandan, 00:40:00): $-\,/\,*\,20\,*\,50\,+\,3\,6\,300\,2$ prefix ifadesini yığın kullanarak değerlendirin.

> **Çözüm:** İfade ters çevrilir ve her sayı yeniden ters çevrilerek yığına atılır. $3+6 = 9$, $50 \cdot 9 = 450$, $20 \cdot 450 = 9000$, $9000/300 = 30$, $30 - 2 = 28$.

**Soru 5** (ekrandan, 01:35:00): `for (i=0; i<n; i++) for (j=0; j<m; j++) C[i][j] = A[i][j] + B[i][j];` matris toplamı kodunun yürütme zamanını ve karmaşıklığını bulun.

> **Çözüm:** Dış döngü $2n + 2$, iç döngü $(2m+2)n$, gövde $2mn$. Toplam $4mn + 4n + 2$; $m = n$ için $T(n) = 4n^2 + 4n + 2$, karmaşıklık $O(n^2)$.

**Soru 6** (ekrandan, 01:30:00): Selection sort kodunun yürütme zamanını satır satır hesaplayın.

> **Çözüm:** $T(n) = (2n+1) + n + \left(n + 2\frac{n(n+1)}{2}\right) + \frac{n(n+1)}{2} + \frac{n(n+1)}{2} + 3n + 1 = 2n^2 + 9n + 2$, karmaşıklık $O(n^2)$.

**Soru 7** (derste sözlü, 01:56:50): $f(n) = 3n\log(n!) + (n^2+3)\log n$ fonksiyonunun Big-O değeri nedir?

> **Çözüm:** $3n\log(n!) \to O(n) \cdot O(n\log n) = O(n^2\log n)$; $(n^2+3)\log n \to O(n^2 \log n)$. Toplamda maksimum: $O(n^2 \log n)$.

**Soru 8** (ekrandan, 02:00:00): $F(x) = (x+1)\log(x^2+1) + 3x^2$ fonksiyonunun Big-O değeri nedir?

> **Çözüm:** $(x+1) \to O(x)$, $\log(x^2+1) \to O(\log x)$, çarpım $O(x\log x)$; $3x^2 \to O(x^2)$. Maksimum $O(x^2)$.

**Soru 9** (ekrandan, 02:40:00): Faktöriyelin öz yinelemeli algoritması için $T(n) = T(n-1) + 3$, $T(0) = 1$ bağıntısını çözün.

> **Çözüm:** $T(n) = T(n-k) + 3k$; $k = n$ için $T(n) = 1 + 3n$, yani $O(n)$.

## Dersin Toparlaması

Dersin ilk yarısında yığının en önemli uygulamalarından biri olan matematiksel ifadelerin notasyonlar arası dönüşümü işlendi. Infix ifade, işlem önceliği sırasıyla adım adım çözülerek ve her işlemin operatörü operandların önüne (prefix) ya da arkasına (postfix) yazılarak dönüştürülür. Operand sırasının korunması ve ara sonuçların tek operand gibi ele alınması temel kurallardır. Sayısal değerler verildiğinde prefix ve postfix ifadeler, arkasında iki operand bulunan operatörlerden başlanarak hesaplanır. Bilgisayarda bu işler yığınla yapılır: infix değerlendirmede iki yığın, prefix ve postfix değerlendirmede tek yığın kullanılır. Dönüşümlerde işlem önceliği ve parantez kontrolü belirleyicidir.

İkinci yarıda algoritma analizine giriş yapıldı. Yürütme zamanı $T(n)$, temel işlemlerin girdi boyutuna bağlı sayısı olarak satır satır hesaplandı. Karmaşıklık en büyük terimden okundu ve Big-O tanımı verildi. Çarpımda karmaşıklıkların çarpılması, toplamda en büyüğün alınması kuralları örneklerle uygulandı. Insertion sort ve selection sort'un $O(n^2)$ olduğu gösterildi. Öz yinelemeli algoritmalarda yineleme bağıntısı kurulup ileri yerine koymayla çözüldü; faktöriyel algoritması için $T(n) = 1 + 3n$ bulundu. Yineleme bağıntılarının nasıl kurulduğu derste daha sonra ayrıca ele alınacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
