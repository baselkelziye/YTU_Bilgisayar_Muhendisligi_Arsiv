# Ders 1 Çalışma Özeti

## Genel Konular

- Yığın (stack) uygulamaları
  - Yığın, son giren elemanın ilk çıktığı (LIFO) bir veri yapısıdır. Yığında ileri geri hareket, dizideki indis gibi davranan yığın işaretçisi (Stack Pointer, SP) ile yapılır.
  - Ders kapsamında iki uygulamaya ağırlık verilir: matematiksel ifadelerin birbirine dönüşümü ve matematiksel ifadelerin işlem önceliğine uygun olarak değerlendirilmesi (ekrandan, 00:05:00).
- Infix, prefix ve postfix notasyonları
  - Infix: operatör iki operandın ortasındadır ($A+B$). Günlük hayatta kullanılan gösterimdir, ama bilgisayarda bu gösterimle işlem yapmak zordur.
  - Prefix (ön ek): operatör operandlardan öncedir ($+AB$). Postfix (son ek): operatör operandlardan sonradır ($AB+$). Bu notasyonlara Polonya (Polish) notasyonu da denir.
  - Üs alma işlemi bu notasyonlarda yukarı ok ($\uparrow$) ile gösterilir.
  - İşlem önceliği: üs alma, sonra çarpma/bölme, sonra toplama/çıkarma; aynı öncelikte soldan sağa; parantez öncelikleri değiştirir (ekrandan, 00:20:00).
- Elle dönüşüm yöntemi
  - İfade işlem sırasıyla adım adım çözülür. Her adımda yapılan işlemin operatörü, prefix için iki operandın önüne, postfix için arkasına yazılır. Elde edilen ara sonuç bir sonraki işlemde tek bir operand gibi kullanılır.
  - Karekök, $\frac{1}{2}$. kuvvet olarak yazılır: $\sqrt{b+5} = (b+5)^{1/2}$, prefix $\uparrow + b\,5\,/\,1\,2$, postfix $b\,5 + 1\,2\,/\uparrow$.
- Prefix ve postfix ifadenin sayısal değerinin bulunması
  - Prefix ifadede bir operatörün hemen arkasında iki operand varsa o işlem yapılır ve sonuç yerine konur. Postfix ifadede ise iki operandın hemen arkasından gelen operatör uygulanır.
  - Bir ifadenin prefix mi postfix mi olduğu sondan anlaşılır: postfix ifadenin sonu mutlaka operatörle biter.
- Yığınla değerlendirme ve dönüşüm algoritmaları
  - Infix değerlendirme iki yığınla yapılır: operand yığını ve operatör yığını. Kapa parantez gelince açma parantezine kadar işlemler yapılır (ekrandan, 00:35:00).
  - Prefix değerlendirmede ifade tersine çevrilir, tek yığın kullanılır; operatör gelince yığından iki değer çekilip işlem yapılır ve sonuç yığına atılır (ekrandan, 00:40:00).
  - Postfix değerlendirme tek yığınla, soldan sağa yapılır.
  - Infix'ten postfix'e dönüşümde operandlar doğrudan sonuca yazılır, operatörler önceliğe göre yığında bekletilir. Infix'ten prefix'e dönüşümde ifade ters çevrilir, parantezler yer değiştirir, aynı işlem uygulanır ve sonuç ters çevrilir (ekrandan, 00:45:00).
- Algoritma analizine giriş
  - Algoritma analizi doğruluk, zaman verimliliği, bellek kullanımı ve çözümün optimal olup olmadığını inceler. İki yaklaşım vardır: teorik yaklaşım (temel işlemin tekrar sayısı girdi boyutunun fonksiyonu olarak) ve kaba (deneysel) yaklaşım.
  - Girdi boyutu ve temel işlem örnekleri: dizide arama için $n$ ve karşılaştırma; matris çarpımı için matris boyutu ve çarpma; asallık testi için sayının ikili basamak sayısı ve bölme (mod); çizge problemleri için düğüm ve kenar sayısı.
  - Yürütme zamanı (running time) $T(n)$: algoritmanın işini yapması için yürütülmesi gereken temel işlem sayısını gösteren ifade. Alan maliyeti (space cost) hesaplaması daha zordur.
- Yürütme zamanı hesabı örnekleri
  - Ortalama bulma: $T(n) = 4n + 6$, karmaşıklık $O(n)$.
  - En küçüğü bulma: $T(n) = 4n$, $O(n)$ (ekrandan, 01:25:00).
  - Selection sort: $T(n) = 2n^2 + 9n + 2$, $O(n^2)$ (ekrandan, 01:30:00).
  - Matris toplamı: $T(n) = 4n^2 + 4n + 2$ ($m=n$ alınınca), $O(n^2)$ (ekrandan, 01:35:00).
- Fonksiyonların büyümesi ve asimptotik notasyon
  - Büyüme sırası: $1 < \log n < n < n\log n < n^2 < n^3 < 2^n < n!$ (ekrandan, 01:40:00).
  - Big-O tanımı: $x > k$ için $|f(x)| \le C|g(x)|$ olacak şekilde $C$ ve $k$ sabitleri varsa $f(x) = O(g(x))$ (ekrandan, 01:45:00).
  - Örnek: $x > 1$ için $x^2 + 2x + 1 \le 4x^2$, yani $C=4$, $k=1$ ile $x^2+2x+1 = O(x^2)$.
  - Karmaşıklık sınıfları: sabit, logaritmik, lineer, $n\log n$ (linearitmik), polinomsal, üstel, faktöriyel.
  - Tipik örnekler: bağlı listeye eleman ekleme $O(1)$, ikili arama $O(\log n)$, sırasız dizide arama $O(n)$, quick sort/merge sort $O(n\log n)$, bubble sort $O(n^2)$, üç iç içe döngü $O(n^3)$, Hanoi kuleleri $O(2^n)$.
- Karmaşıklık kuralları
  - Birden fazla alt programdan oluşan algoritmanın karmaşıklığı alt programların en büyüğüdür: $\max(O(n^c), O(n^d)) = O(n^d)$, $1<c<d$ (ekrandan, 01:55:00).
  - Çarpımda karmaşıklıklar çarpılır, toplamda en büyüğü alınır.
  - $3n\log(n!) + (n^2+3)\log n = O(n^2\log n)$.
  - $(x+1)\log(x^2+1) + 3x^2 = O(x^2)$ (ekrandan, 02:00:00).
- İteratif algoritmaların analizi
  - Insertion sort örneği: dizi 11, 7, 15, 3, 16, 13 adım adım sıralanır. En kötü durumda iç içe iki döngü nedeniyle $O(n^2)$ (ekrandan, 02:20:00).
  - Selection sort'ta iç döngünün toplam dönüşü $1+2+\dots+(n-1)$ biçiminde bir aritmetik toplamdır, karmaşıklık $O(n^2)$.
- Öz yinelemeli (recursive) algoritmaların analizi
  - Adımlar: girdi boyutu ve temel işlem belirlenir, aynı boyuttaki farklı girdilerde değişim varsa en kötü/ortalama/en iyi durum ayrı incelenir, başlangıç koşuluyla bir yineleme bağıntısı (recurrence relation) kurulur ve çözülür (ekrandan, 02:30:00).
  - İleri yerine koyma (forward substitution): başlangıç değerinden başlayarak değerler hesaplanır ve bir örüntü aranır. Örnek: $T(n) = T(n-1) + 1$, $T(1) = 2$ ise $T(n) = n + 1$.
  - Gauss toplamı: $1 + 2 + \dots + n = \frac{n(n+1)}{2}$; $f(n) = n + f(n-1)$, $f(1) = 1$ ile $f(5) = 15$ (ekrandan, 02:35:00).
  - Faktöriyel: $T(n) = T(n-1) + 3$, $T(0) = 1$; $T(n) = T(n-k) + 3k$, $k = n$ ile $T(n) = 1 + 3n$, yani $O(n)$ (ekrandan, 02:40:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Operand sırası korunmalıdır
  - Çarpma değişmeli olsa da $3 \cdot 5$ ifadesinin prefix'i $*\,3\,5$ yazılmalıdır, $*\,5\,3$ değil. Çıkarma ve bölmede sıra sonucu değiştirir: $7-9$ için $-\,7\,9$, $9-7$ için $-\,9\,7$.
- Sayıların karışmaması
  - Kâğıt üzerinde iki ayrı sayının birleşik okunmaması için araya küçük bir boşluk bırakılır. Kodda her sayı yığında ayrı bir gözde durduğu için bu sorun yoktur. Ayrıca postfix ifadede operand ve operatör sayısı tutmazsa okuma yanlıştır.
- Dersteki beklenti
  - Kod yazdırılmayacak. Beklenen, verilen bir infix ifadeyi prefix ve postfix'e çevirebilmek, istenen bütün dönüşüm kombinasyonlarını yapabilmek ve sayısal değer verildiğinde sonucu hesaplayabilmektir.
- Karmaşıklıkta en kötü durum esas alınır
  - Bir koşulun kaç kez sağlanacağı girdiye bağlıysa her zaman en kötü durum düşünülür. Karmaşıklıkta sabitler ve küçük terimler atılır, en büyük terim belirleyicidir.
- Çarpım ve toplam kuralı
  - Çarpım varsa iki terimin karmaşıklıkları çarpılır; toplamda en büyük olan alınır.
- Öz yinelemeli fonksiyonlarda durma noktası
  - Durma noktası verilmezse fonksiyon kendini sonsuza kadar çağırır. Ara değerler yığına atılır, durma noktasından sonra sırayla çekilerek hesap tamamlanır.

## Kısa Tekrar Notları

- Infix $A+B$, prefix $+AB$, postfix $AB+$.
- $a+b-c$: prefix $-\,+\,a\,b\,c$, postfix $a\,b+c\,-$.
- $(a+b^c)^d + b \cdot c$: prefix $+\uparrow + a \uparrow b\,c\,d * b\,c$, postfix $a\,b\,c\uparrow + d\uparrow b\,c * +$.
- Postfix ifade operatörle biter; prefix ifade operatörle başlar.
- Infix değerlendirme iki yığın (operand, operatör), prefix ve postfix değerlendirme tek yığın kullanır. Prefix değerlendirmede ifade önce ters çevrilir.
- $T(n)$ temel işlem sayısıdır; karmaşıklık $T(n)$'deki en büyük terimden okunur.
- `for (i=0; i<n; i++)`: atama 1, karşılaştırma $n+1$, artırma $n$ kez; toplam $2n+2$.
- İç içe döngüde iç döngünün maliyeti dış döngünün dönüş sayısıyla çarpılır.
- $1+2+\dots+n = n(n+1)/2$; bu toplam iç içe bağımlı döngülerde $O(n^2)$ verir.
- $\log(n!)$ için $n! \approx n^n$ alınır, $\log(n^n) = n\log n$.
- Faktöriyelin öz yinelemeli hesabı: $T(n) = 1 + 3n = O(n)$.

## Detaylı Açıklamalar

- Notasyonlar arasında elle dönüşüm
  - Dönüşümde ifade önce işlem önceliğine göre çözülür. Örneğin $2 \cdot (5+3)/4$ ifadesinde önce parantez ($5+3$), sonra soldan sağa çarpma ve bölme yapılır. Prefix'te her işlemin operatörü operandların önüne gelir: $/\,*\,2\,+\,5\,3\,4$. Postfix'te arkaya gelir: $2\,5\,3\,+\,*\,4\,/$ (ekrandan, 00:15:00). İkisinin de değeri $4$'tür.
  - $(a+b)^2 \cdot (c/a)$ ifadesinde önce $a+b$ yazılır, sonra karesi alınır, sonra $c/a$ yazılır, en son iki sonuç çarpılır. Prefix $*\uparrow + a\,b\,2\,/\,c\,a$, postfix $a\,b + 2 \uparrow c\,a\,/\,*$. Burada $2$'nin yeri önemlidir: $\uparrow 2 + a\,b$ yazılırsa $2^{a+b}$ hesaplanmış olur.
  - Bir öğrencinin önerdiği $(a+b^c)^d + b \cdot c$ ifadesinde önce parantezin içindeki üs ($b^c$), sonra $a$ ile toplama, sonra $d$. kuvvet, sonra $b \cdot c$, en son toplama yapılır (ekrandan, 00:25:00).
- Prefix ifadenin değerini hesaplama
  - $+\uparrow + 5 \uparrow 1\,2\,2 * 3\,5$ ifadesi, yani $(5+1^2)^2 + 3 \cdot 5$, şöyle çözülür: $1^2 = 1$, $5+1 = 6$, $6^2 = 36$, $3 \cdot 5 = 15$, $36 + 15 = 51$ (ekrandan, 00:25:00).
- Yığınla infix değerlendirme
  - $2 \cdot (5 \cdot (3+6))/15 - 2$ ifadesinde semboller sırayla okunur. Sayılar operand yığınına, operatörler ve açma parantezi operatör yığınına atılır. Kapa parantez gelince operand yığınından iki sayı ve operatör yığınından bir operatör çekilir, işlem yapılır, sonuç operand yığınına atılır, açma parantezi de çekilir. Gelen operatör yığının tepesindeki operatörden düşük veya eşit öncelikliyse önce tepedeki işlem yapılır. Sıra: $3+6=9$, $9\cdot5=45$, $45/15=3$, $3\cdot2=6$, $6-2=4$ (ekrandan, 00:35:00).
- Yığınla prefix değerlendirme
  - $-\,/\,*\,20\,*\,50\,+\,3\,6\,300\,2$ ifadesi önce ters çevrilir. Ters çevirmede çok basamaklı sayılar da tersine döner (300 "003" olur), bu yüzden her sayı yığına atılırken yeniden ters çevrilir. Operand gelince yığına atılır; operatör gelince iki değer çekilir: $3+6=9$, $50\cdot9=450$, $20\cdot450=9000$, $9000/300=30$, $30-2=28$ (ekrandan, 00:40:00).
- Infix'ten postfix ve prefix'e yığınla dönüşüm
  - $A+B*(C\uparrow D-E)$ ifadesinde operandlar sonuca yazılır. Operatörler yığında bekletilir, çünkü sonradan daha yüksek öncelikli bir operatör gelebilir. Yığının tepesinde gelen operatörden yüksek öncelikli bir operatör varsa o önce sonuca alınır (örneğin $-$ gelince $\uparrow$ çıkar). Kapa parantezde açma parantezine kadar yığın boşaltılır. Sonuç $ABCD\uparrow E-*+$ olur.
  - Prefix dönüşümünde aynı ifade ters çevrilir, parantez yönleri değiştirilir, aynı yöntem uygulanır ve sonuç ters okunur: $+A*B-\uparrow CDE$ (ekrandan, 00:45:00).
- Yürütme zamanı hesabı
  - Ortalama algoritmasında toplam değişkenine atama $1$, döngü $1 + (n+1) + n = 2n+2$, döngü içinde toplama ve atama $2n$, döngü sonrası bölme ve atama $2$ ve bir işlem daha sayılarak $T(n) = 4n + 6$ bulunur. En büyük terim $n$ olduğundan $O(n)$'dir.
  - Selection sort tablosunda her satırın işlem sayısı ve tekrar sayısı çarpılır. İç döngünün karşılaştırma ve artırma sayıları $n(n+1)/2$ olarak alınır. Toplam $4\frac{n(n+1)}{2} + 7n + 2 = 2n^2 + 9n + 2$ olur (ekrandan, 01:30:00). $n = 100$ için $n^2 = 10000$, $9n = 900$ olduğundan küçük terimler önemsizdir.
- Büyüme hızlarının karşılaştırılması
  - Tabloda $n = 10^6$ için $\log_2 n \approx 20$ iken, $n = 10^2$ için $n!$ yaklaşık $9{,}3 \cdot 10^{157}$'dir (ekrandan, 01:40:00). Aynı işi yapan iki algoritmadan büyüme hızı daha küçük olan seçilir; örneğin $T_A = 50n$ ile $T_B = n^2$ arasında büyük $n$ için $T_A$ tercih edilir.
- $3n\log(n!) + (n^2+3)\log n$ örneği
  - İlk terim çarpımdır: $3n \to O(n)$, $\log(n!) \to \log(n^n) = n\log n$, çarpım $O(n^2\log n)$. İkinci terim $(n^2+3)\log n \to O(n^2\log n)$. Toplamda en büyüğü alınır: $O(n^2\log n)$.
- Öz yinelemeli fonksiyonlarda yığın
  - $f(5)$ hesaplanırken $5, 4, 3, 2$ sırasıyla yığına atılır, $f(1) = 1$ bilinince yığından çekilerek $1+2=3$, $3+3=6$, $6+4=10$, $10+5=15$ bulunur. Faktöriyelde de $4, 3, 2, 1$ yığına atılır, $0! = 1$'den sonra $1, 2, 6, 24$ elde edilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
