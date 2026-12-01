# Ders 4 Genişletilmiş Notu: Öz Yinelemeli Algoritmaların Analizi, Rekürans Bağıntıları, Problem Sınıfları ve Graflara Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Öz Yinelemeli Algoritmaların Analizi
- 2. Koddan Rekürans Bağıntısı Çıkarma
- 3. Çözüm Yöntemlerine Genel Bakış
- 4. İleriye Doğru Yerine Koyma
- 5. Öz Yineleme ve Yığın Belleği
- 6. Geriye Doğru Yerine Koyma
- 7. Öz Yineleme Ağacı
- 8. Master Teoremi
- 9. Rekürans Bağıntılarının Sınıflandırılması
- 10. Sabit Katsayılı Homojen Bağıntılar: Karakteristik Kök Tekniği
- 11. Sabit Katsayılı Homojen Olmayan Bağıntılar
- 12. Sayı Dizilerini ve Sözel Problemleri Rekürans Bağıntısına Çevirme
- 13. Problemlerin Karmaşıklık Sınıfları
- 14. Graflara Giriş
- Örnek Sorular
- Dersin Toparlaması

## 1. Öz Yinelemeli Algoritmaların Analizi

Önceki derste iteratif algoritmaların analizi tamamlanmıştı. Bu derste öz yinelemeli (recursive) algoritmalara geçildi. Bu algoritmalarda da bir girdi boyutu $n$ vardır, ama fonksiyonun çalışması $n$'e bağlı ek fonksiyon çağrıları içerir. Bu yüzden analiz biraz farklı yapılır.

Slaytta adımlar şöyle sıralandı (ekrandan, 00:10:00):

- $n$ girdi boyutu (input size) belirlenir.
- Algoritmanın temel operasyonu (basic operation) saptanır.
- Temel işlemin gerçekleştirilme sayısının aynı boyuttaki farklı girdilere göre değişip değişmediği kontrol edilir. Değişiyorsa en kötü, ortalama ve en iyi durum ayrı ayrı incelenir.
- Temel işlemin kaç kez yürütüldüğünü ifade eden uygun bir başlangıç koşulu ve bir öz yineleme bağıntısı (recurrence relation) kurulur.
- Bağıntı uygun bir yöntemle çözülür. Elde edilen $n$'e bağlı $T(n)$ fonksiyonu asimptotik notasyonla ifade edilir.

Hoca iteratif algoritmalarda ayrıntılı analizin rahatça yapılabildiğini, öz yinelemeli algoritmalarda ise temel operasyona yoğunlaşmanın analizi çok kolaylaştırdığını söyledi. Her öz yinelemeli algoritmanın bir temel durumu (base case) vardır; yoksa algoritma sonsuza kadar kendini çağırır. Önce bu temel kısmın karmaşıklığı hesaplanır. Bu kısım $O(1)$, $O(n)$, $O(\log n)$ ya da $O(n^2)$ olabilir. Sonra öz yinelemeli kısmın bağıntısı yazılır.

Örneğin temel kısmın maliyeti $n$ ise ve fonksiyon kendini daha küçük bir argümanla çağırıyorsa $T(n) = n + T(\text{daha küçük})$ yazılır. Burada iki bilinmeyen vardır: aranan $T(n)$ ve küçük argümanlı terim. Bu denklemin çözülebilmesi için bir temel durum değeri verilmelidir, örneğin $T(0) = 5$. Argüman küçüle küçüle bu temel duruma ulaşır ve iki bilinmeyen arasındaki ilişki çözülebilir hale gelir.

> **Hocanın vurgusu:** Sonuç $T(n) \in \Theta(\dots)$, $T(n) \in O(\dots)$ ya da $T(n) \in \Omega(\dots)$ biçiminde yazılır. "$T(n) = O(\dots)$" biçiminde eşittir kullanmak yanlıştır.

## 2. Koddan Rekürans Bağıntısı Çıkarma

Hoca kalemle tahtaya sık karşılaşılan kod kalıplarını yazdı ve her birinin bağıntısını çıkardı (ekrandan, 00:25:00).

### 2.1 Döngüsüz gövde, bir çağrı ($n-a$)

```text
void f1(n) {
    ...   // döngü içermeyen işlemler
    f1(n - a);
    ...
}
```

Çağrıya kadar olan işlemler toplama, çıkarma, karşılaştırma, giriş-çıkış gibi temel işlerdir; bunlar bir birimlik, yani $O(1)$ maliyet sayılır. Fonksiyon kendini $n-a$ ile çağırdığı için:

$$T_1(n) = 1 + T_1(n-a), \qquad T_1(c) = l$$

Burada $c$ problemin temel durumunu (örneğin $0$ ya da $1$), $l$ de o durumdaki maliyeti gösterir. Bir adım açılınca $T_1(n) = T_1(n-2a) + 2$ olur: bir birim orijinal çağrıdan, bir birim $n-a$ çağrısından gelir. Bu böyle $T_1(n-ka) + k$ şeklinde temel duruma kadar sürer.

### 2.2 Tek döngülü gövde, bir çağrı ($n-a$)

```text
void f2(n) {
    for (1 .. n) ...
    f2(n - a);
}
```

Çağrıya gelene kadar $n$'lik bir maliyet vardır:

$$T_2(n) = n + T_2(n-a), \qquad T_2(c) = l$$

İç içe iki döngü olsaydı ilk terim $n^2$ olurdu.

### 2.3 Tek döngülü gövde, bölmeli çağrı ($n/a$)

Argüman her zaman birer ikişer azalmaz; bazen yarılanarak, üçe ya da dörde bölünerek küçülür ($a$ bir tamsayıdır):

```text
void f3(n) {
    for (1 .. n) ...
    f3(n / a);
}
```

$$T_3(n) = n + T_3(n/a), \qquad T_3(c) = l$$

Döngü kaldırılıp gövde bir birimlik olsaydı bu kalıp öz yinelemeli ikili aramaya (binary search) benzerdi. Merge sort da bu tür bölmeli işlemler içerir ve $n \log n$ karmaşıklık verir. Gövdeye iki döngü yazılırsa $n^2$, üç döngü yazılırsa $n^3$ maliyet gelir.

### 2.4 Birden fazla özdeş çağrı

Öz yinelemeli çağrı bir tane olmak zorunda değildir. Gövdesi $n^2$ maliyetli ve kendini iki kez $n-a$ ile çağıran fonksiyon için:

$$T_4(n) = n^2 + 2\,T_4(n-a)$$

Gövdesi bir birimlik ve kendini üç kez $n/a$ ile çağıran fonksiyon için:

$$T_5(n) = 1 + 3\,T_5(n/a)$$

Hoca bu türlerin bir kısmının geri yerine koymayla, bir kısmının öz yineleme ağacıyla, bir kısmının da Master teoremiyle kolayca çözüldüğünü söyledi.

### 2.5 Farklı argümanlı çağrılar

En zor kalıp budur:

```text
void T6(n) {
    ...   // n^3 maliyetli kısım
    T(n - a);
    T(n - b);
    T(n - c);
}
```

$a$, $b$, $c$ birbirinden farklı sayılardır. **Soru:** $a=1$, $b=2$ alınır ve üçüncü çağrı olmazsa bu hangi problemin çözümüne benzer? **Cevap:** Fibonacci; $F(n-1) + F(n-2)$ çağrıları vardır. Burada önceki örneklerdeki gibi iki özdeş bilinmeyen yoktur; $T(n)$, $T(n-1)$, $T(n-2)$ olmak üzere üç bilinmeyen vardır. Bu tür bağıntılar karakteristik denklem yöntemiyle çözülür.

> **Hocanın vurgusu:** Bilgisayar mühendisinden beklenen, verilen bir kodu bu örneklere bakarak analiz edebilmektir. Tekrar eden kısma gelene kadar olan temel kısmın maliyeti artı kendi içinden tekrar eden kısmın maliyeti yazılır.

## 3. Çözüm Yöntemlerine Genel Bakış

Bu dersin konusu iki şeydir: verilen bir rekürans bağıntısını çözmek ve basit algoritmaların bağıntısını kurmak. Daha karmaşık olanları ileriki dönemlerde algoritma analizi ve veri yapıları derslerinde görülecektir.

Bağıntıların çözümünde birkaç yöntem vardır ve hangisinin kolay olduğu bağıntının türüne bağlıdır:

- İleriye doğru yerine koyma (forward substitution)
- Geriye doğru yerine koyma (backward substitution)
- Öz yineleme ağacı (recursion tree)
- Master teoremi
- Karakteristik denklem yöntemi

İlk ikisi örüntü görmeye dayanır: geriye ya da ileriye doğru gidilirken bir düzen ortaya çıkar, bu düzen en genel biçimde yazılır ve çözüme gidilir. Ağaç yöntemi ve Master teoremi genellikle $n/2$, $n/3$ gibi bölünen algoritmalarda kullanılır; ağaç yöntemi $n-1$, $n-2$ biçimli bağıntılarda da kullanılabilir. Master teoreminde çağrıların hepsi özdeş olmalıdır, yani hep aynı $n/b$ ile yapılmalıdır. Karakteristik denklem yöntemi bunların en genel halidir.

Hoca bu bağıntıların çözümünde genellikle üstel davranışlar görüldüğünü söyledi. Bu, ağaç yapılarına benzer bir davranıştır ve çözümü zaman zaman zordur. Fark denklemleri (difference equations) ayrık zamanlı durumu, diferansiyel denklemler sürekli zamanlı durumu anlatır; ikisinde de üstel davranış ortaya çıkar. Problemin karmaşıklığı arttıkça algoritmanın, dolayısıyla bağıntının karmaşıklığı da artar ve çözüm zorlaşır. En genel yöntem bile kendi içinde 5-6 başlığa ayrılır ve bazı durumlarda kesin değil yaklaşık çözüm verir.

## 4. İleriye Doğru Yerine Koyma

### 4.1 Temel örnek

Bir algoritmadan elde edilmiş bağıntı $T(n) = T(n-1) + 1$ ve başlangıç koşulu $T(1) = 2$ olsun. Burada koddan bağıntı çıkarılmıyor, çıkmış bağıntı çözülüyor.

- $T(2) = T(1) + 1 = 3$
- $T(3) = T(2) + 1 = 4$
- $T(4) = T(3) + 1 = 5$

Değerin hep $n+1$ olduğu görülür; buradan $T(n) = n + 1$ tahmin edilir. Tahmin kontrol edilebilir: $T(n-1) + 1 = (n-1+1) + 1 = n+1$ olduğu için bağıntı sağlanır, ayrıca $T(1) = 2$ de doğrudur.

Hoca burada bir karışıklığa dikkat çekti: bu yöntemle amaç algoritmanın ürettiği sonucu (örneğin bir Fibonacci değerini) bulmak değil, algoritmanın karmaşıklığını $n$'e bağlı bir fonksiyon olarak bulmaktır. Fibonacci'nin değer bağıntısı $F(n) = F(n-1) + F(n-2)$, $F(0) = 0$, $F(1) = 1$ ile değerler bulunabilir, ama derste aranan şey bu algoritmanın kodunun karmaşıklığıdır: $n^2$, $n^3$, $n \log n$ gibi.

### 4.2 1'den $n$'e kadar toplam

Slaytta 1'den 5'e kadar olan sayıların toplamı örneği vardı (ekrandan, 00:30:00). Gauss formülü $1 + 2 + \dots + n = \dfrac{n(n+1)}{2}$; öz yinelemeli tanım $f(n) = n + f(n-1)$, ilk değer $F(1) = 1$.

Hoca bunun öz yinelemeli kodunu yazdı:

```text
f(n):
    if (n == 0) return 0
    return n + f(n - 1)
```

Çağrıya kadar bir karşılaştırma ve bir `return` vardır; bu iki birimlik işlem $O(1)$ sayılır. Fonksiyon kendini birer birer azalarak çağırdığı için karmaşıklık bağıntısı $T(n) = 1 + T(n-1)$ olur. Bu bağıntı, toplamın değerini veren $f(n) = n + f(n-1)$ bağıntısından farklıdır: biri karmaşıklığı, öbürü sonucu verir.

İleri yerine koymayla: en az bir karşılaştırma yapıldığı için $T(0) = 1$ birim alınabilir. Sonra $T(1) = 2$, $T(2) = 3$, ..., $T(n)$ yaklaşık $n$ birimdir. Algoritma öz yinelemeli olsa da $n$ kez çalışmak zorundadır, sonuç $\Theta(n)$'dir. Değer bağıntısıyla ise $f(0) = 0$, $f(1) = 1$, $f(2) = 3$, ... ve $f(5) = 15$ bulunur.

Big Theta yazmak Big O'yu da kapsar. İyi durum da kötü durum da olsa bu algoritma $n$ kez işlem yapmak zorundadır.

## 5. Öz Yineleme ve Yığın Belleği

Hoca öz yinelemenin bellek tarafını hatırlattı. Program için bellekte yer ayrılır ve fonksiyon çağrıları yığın (stack) belleğini kullanır. Yığında elemanlar üst üste konur ve en üstten alınır.

`main` içinden $f(n)$ çağrıldığında $f(n)$ yığına eklenir, değişkenleri de bu bölgede tutulur. $f(n)$, $f(n-2)$'yi; o da $f(n-4)$'ü, $f(n-6)$'yı çağırır. Bu zincir bir yerde durmalıdır, örneğin $f(0)$'da. Durmazsa stack overflow hatası alınır.

`return n * f(n-2)` gibi bir ifadede ilk hesaplanan şey $f(0)$'dır. Sonra $f(2)$, $f(4)$, ... hesaplanır ve en son en üstteki $n$ değeri işlenir. Yani sonuç sondan geriye doğru toplanır. Bir diziyi tersten yazdırmak bu mantıkla yapılır: dizi ve eleman sayısı gönderilir, 0. elemandan sona doğru gidilirken yazdırılmaz, geri dönülürken yazdırılır.

Öz yinelemeli algoritmaların bazen kötü olmasının nedeni de budur. Piksel komşuluğu ya da bir robotun dört yöne gezdirildiği arama problemlerinde her adımda dört öz yinelemeli çağrı yapılır. Alan çok büyükse çağrı sayısı belleği aşar ve program kapatılır. Bu durumda başka yöntemler üretmek gerekir.

> **Hocanın vurgusu:** Bu bellek yaklaşımı çok önemlidir; işletim sistemleri gibi başka derslerde de karşınıza çıkacaktır.

## 6. Geriye Doğru Yerine Koyma

İleri yerine koyma bir tür tümevarımdır: $0$'dan $1$'e, $1$'den $n$'e gidilir ve aradaki örüntüyü görmek zor olabilir. Hoca $n$'den temel duruma doğru gelmenin (tümden gelim) görece daha kolay olduğunu söyledi.

### 6.1 Azaltmalı bağıntı

$T(n) = T(n-1) + 1$, $T(0) = 1$.

- $n$ yerine $n-1$ konunca $T(n-1) = T(n-2) + 1$; bunu yerine yazınca $T(n) = T(n-2) + 2$.
- Bir adım daha: $T(n) = T(n-3) + 3$.
- $k$ adım sonra: $T(n) = T(n-k) + k$.

**Soru (hocanın sorusu):** Bu $+2$ nereden geldi? **Cevap:** $T(n-1)$ açılınca $n-1$ için bir birimlik maliyet gelir, bir birim de orijinal ifadeden vardır. Algoritmaya 100 de gönderilse 1 de gönderilse o bir birimlik işlem çalışır.

Başlangıç koşulu $T(0)$ olduğu için $k = n$ seçilir: $T(n) = T(0) + n = n + 1$. En büyük dereceli terim alınır: $T(n) \in \Theta(n)$.

### 6.2 Bölmeli bağıntı

Bağıntı azalmalı değil bölmeli olduğunda argüman sıfıra hiç yaklaşmaz, bu yüzden temel durum genellikle $1$ olarak düşünülür (ekrandan, 00:40:00).

$T(n) = 1 + T(n/2)$:

- $n$ yerine $n/2$: $T(n) = T(n/4) + 2 = T(n/2^2) + 2$.
- $n$ yerine $n/4$: $T(n) = T(n/8) + 3 = T(n/2^3) + 3$.
- $k$ adım sonra: $T(n) = T(n/2^k) + k$.

Başlangıç şartı $T(1) = 1$ olsun. Bu değer $1$, $5$ ya da $n$ olabilir; önemli olan $T(1)$'e ulaşmaktır. $n/2^k = 1$ için $n = 2^k$, iki tarafın 2 tabanında logaritması alınınca $k = \log_2 n$. Yerine yazılınca:

$$T(n) = T\!\left(\frac{n}{2^{\log_2 n}}\right) + \log_2 n = T(1) + \log_2 n = 1 + \log_2 n$$

Sonuç $\Theta(\log_2 n)$'dir. Bu, öz yinelemeli ikili aramanın karmaşıklık analizidir. Hoca aynı işlemin üçe ya da dörde bölünen algoritmalar için de denenebileceğini söyledi.

## 7. Öz Yineleme Ağacı

Bölmeli algoritmalarda dörder dörder ya da beşer beşer bölünerek gelmek geri yerine koymayla zor olabilir. Bu durumda böl ve yönet algoritmalarında kullanılan öz yineleme ağacı yöntemi kullanılır. Bütün, ağacın derinliği kadar parçalara ayrılır ve temel duruma kadar inilir. Öz yinelemeli çağrı sayısı kadar dal açılır. Her düzeyin maliyeti hesaplanır ve düzeyler toplanır.

Hoca önce kökü $n^2$ maliyetli, iki çocuklu bir ağaç üzerinden düşündü: kökten $n^2$, ikinci düzeyden $2 \cdot (n/2)^2$, üçüncü düzeyden $4 \cdot (n/4)^2$ gelir. Ağaç indirilebildiği kadar indirilir ve maliyetler toplanır; bu toplam $T(n)$'i verir.

Slayttaki asıl örnek $T(n) = 4T(n/2) + n$ idi (ekrandan, 00:45:00). Dört çağrı olduğu halde çizim kolaylığı için her dal "$2(n/2)$" olarak iki dalla gösterilmişti.

- Kök: $n$ eleman için $n$ maliyet.
- 2. düzey: dört tane $n/2$ çağrısı, toplam $4 \cdot \frac{n}{2} = 2n$.
- 3. düzey: on altı tane $n/4$ çağrısı, toplam $16 \cdot \frac{n}{4} = 4n$.

Düzey maliyetleri $n \cdot 2^0$, $n \cdot 2^1$, $n \cdot 2^2$, ... biçiminde gider. Toplam:

$$n\,(2^0 + 2^1 + \dots) = n \cdot \frac{2^{\log_2 n} - 1}{2 - 1} = n(n-1) = n^2 - n \in \Theta(n^2)$$

Hoca yöntemin iki dalda sorun olmadığını, ama 3, 4, 5, 6 dalda takip etmenin ve çizmenin zorlaştığını söyledi. Master teoremi bu yüzden ortaya çıkmıştır.

## 8. Master Teoremi

Master teoremi her durumda uygulanmaz. Böl ve yönet tarzı, yani $a$ tane çağrı yapan, problemi $b$'ye bölen ve her düzeyde polinom tarzı bir maliyet üreten algoritmalar içindir:

$$T(n) = a\,T(n/b) + c\,n^d$$

Ek terim $1$, $n$, $n^2$, $n^3$ gibi $n$'in bir kuvveti olmalıdır. Bu durumda ağaç çizmeye ya da yerine koymaya gerek yoktur; $a$ ile $b^d$ karşılaştırılır:

- $a < b^d$ ise $T(n) \in \Theta(n^d)$
- $a = b^d$ ise $T(n) \in \Theta(n^d \log n)$
- $a > b^d$ ise $T(n) \in \Theta(n^{\log_b a})$

Kesin sonuç verdiği için genellikle Big Theta kullanılır. Kısıtlar: bağıntı çıkarmalı olmamalı (hep $n/b$ biçiminde olmalı) ve ek terim polinom olmalıdır; örneğin ek terim $2^n$ ise teorem kullanılamaz.

Slayttaki örnekler (ekrandan, 00:50:00):

- $T(n) = 16T(n/4) + 5n^3$: $a = 16$, $b = 4$, $d = 3$. Yalnız $n$'in kuvveti önemlidir, sabit 5 önemsizdir; ek terim yalnız 5 olsaydı $d = 0$ alınırdı. $16 < 4^3 = 64$, sonuç $\Theta(n^3)$.
- $T(n) = 2T(n/2) + n$: $a = 2$, $b = 2$, $d = 1$; $2 = 2^1$, sonuç $\Theta(n \log n)$.
- $T(n) = 8T(n/2) + n$: $a = 8$, $b = 2$, $d = 1$; $8 > 2^1$, sonuç $\Theta(n^{\log_2 8}) = \Theta(n^3)$. Hoca bu bağıntının bir öncekine göre daha basit göründüğünü ama daha karmaşık bir algoritmayı gösterdiğini belirtti.

> **Ders sonrası not:** Slaytın sağ sütunundaki "Case 2" ve "Case 3" etiketleri başka bir kaynağın (CLRS) numaralandırmasına göre yazılmış gibi görünüyor ve sol sütundaki numaralandırmayla uyuşmuyor. Sonuçlar aynıdır; ezberlenecek olan yukarıdaki üç karşılaştırmadır.

> **Hocanın vurgusu:** Soruda "Master teoremi kullanabilirsiniz" denirse kullanılabilir. "Geriye doğru yerine koyma ya da öz yineleme ağacıyla çözün" denirse o yöntem uygulanmalıdır.

Bu kurallara uymayan bağıntılar karakteristik denklem yöntemiyle çözülür. Bunun için önce bağıntının türü belirlenmelidir, çünkü yöntem kendi içinde 5-6 gruba ayrılır ve her zaman kesin sonuç vermeyebilir.

## 9. Rekürans Bağıntılarının Sınıflandırılması

Bir bağıntı kendi türünden elemanları içeriyorsa ona rekürans (öz yinelemeli) bağıntı denir. $a_n = 5n + 1$ sıradan bir dizidir; $a_n = 2a_{n-1} + 3$ ise rekürans bağıntısı içeren bir dizidir. Değişken $n$ ayrık zamanı gösterir: $0, 1, 2, 3, \dots$ gibi doğal sayılar. Bağıntıda önceki terimlerin yanında $n$'e bağlı ya da bağlı olmayan sabit terimler de bulunabilir.

Ayrık matematikteki hedef iki yönlüdür (ekrandan, 01:10:00): rekürans bağıntısını çözmek ve sözel bir problemi rekürans bağıntısına çevirmek.

Hoca, bağıntı çözülürse dizinin istenen terimini tek tek hesaplamadan doğrudan formülden bulmanın mümkün olduğunu, ama derste asıl amacın bağıntıyı bir algoritma gibi düşünüp karmaşıklık analizi yapmak olduğunu söyledi.

**Soru (hocanın sorusu):** Fibonacci'nin karmaşıklığı nedir? **Cevap:** Fibonacci bir ağaçtır; bir dal $n-1$ ile, öbürü $n-2$ ile gider. Ağaç olduğu için üstel bir davranış vardır: $1$'den büyük bir sayının $n$. kuvveti. Bu sayı altın orandır; Fibonacci'nin karmaşıklığı altın oranın $n$. kuvvetiyle ifade edilir.

> **Ek bilgi (derste anlatılmadı):** Altın oran $\varphi = \frac{1+\sqrt5}{2} \approx 1{,}618$'dir. Fibonacci bağıntısının karakteristik denklemi $r^2 = r + 1$'in kökleri $\frac{1 \pm \sqrt5}{2}$'dir; bu yüzden saf öz yinelemeli Fibonacci'nin çalışma süresi $\Theta(\varphi^n)$ olur.

Bağıntıların içinde önceki terimlerin yanında üstel, polinom ya da logaritmik terimler olabilir; bunlar çözümü zorlaştırır. Hoca bilgisayar mühendisliğinde çoğunlukla $2^n$ ya da $n^2$, $n^3$ gibi terimlerle karşılaşıldığını, bunun işi kolaylaştırdığını söyledi. Çözüm için bağıntıları sınıflandırmak gerekir:

- **Derece:** $a_n$ yalnız $a_{n-1}$'e bağlıysa birinci derecedendir. $a_{n-k}$'deki en büyük $k$ dereceyi verir; $a_n$, $a_{n-1}$, $a_{n-2}$ varsa ikinci derecedendir. $n$'e bağlı ama $a$'ya bağlı olmayan terimler dereceyi etkilemez.
- **Homojenlik:** Bağıntıda yalnız $a$'lı terimler varsa homojendir; önlerindeki sabit katsayı önemli değildir. $a$'lı terimlerin dışında bir terim varsa (örneğin $3^n$) homojen değildir. Homojen ve homojen olmayan bağıntılar için farklı yöntemler kullanıldığı için bu ayrım yapılır.
- **Doğrusallık:** $a$'lı terimlerin kuvveti alınmışsa ya da $a$'lı terimler birbiriyle çarpılmışsa bağıntı doğrusal değildir. $a$'lı terimin $n$ ile çarpılması doğrusallığı bozmaz.
- **Katsayı:** $a$'lı terimlerin katsayıları sabitse sabit katsayılıdır; $n$'e bağlı bir şeyle çarpılıyorsa değişken katsayılıdır.

Burada $a_n$, C'deki gibi bir dizi olarak düşünülür; sürekli zamandaki karşılığı $a(t)$'dir. Dereceden sonraki üç ölçütün her biri iki seçenekli olduğu için sekiz farklı bağıntı ailesi vardır. Derste genellikle en kolay aile, yani homojen, doğrusal ve sabit katsayılı bağıntılarla çalışılacaktır. Homojen olmayanların çözümü ders notunda vardır ama derste yalnız gösterilip geçilecektir.

## 10. Sabit Katsayılı Homojen Bağıntılar: Karakteristik Kök Tekniği

Slayttaki özet (ekrandan, 01:15:00):

- İkinci derece ve daha büyük dereceli rekürans bağıntılarının çözümünde kullanılır.
- Sabit ve homojen rekürans bağıntılarında kullanılır.
- Homojen olmayan bağıntıyı homojen hale getirmek için kullanılır.

Yöntem şudur: bağıntı ikinci ya da üçüncü dereceden bir denkleme çevrilir, denklemin kökleri bulunur, sonra köklerin katsayıları bulunarak çözüme gidilir. Birinci dereceli $T(n) = T(n-1) + \dots$ gibi bağıntılarda buna gerek yoktur; geri yerine koymayla kolayca çözülürler.

### 10.1 Örnek: $a_n = 3a_{n-1} + 4a_{n-2}$

Bağıntı homojendir (yalnız $a$'lı terimler var), sabit katsayılıdır (yalnız 3 ve 4 var) ve ikinci derecedendir. En büyük dereceli terim $a_n$ yerine $r^2$, $a_{n-1}$ yerine $r$, $a_{n-2}$ yerine $1$ yazılır:

$$r^2 = 3r + 4 \;\Rightarrow\; r^2 - 3r - 4 = 0 \;\Rightarrow\; (r-4)(r+1) = 0$$

Kökler $r_1 = 4$, $r_2 = -1$. Çözüm, her kökün $n$. kuvvetini içerir (ekrandan, 01:20:00):

$$a_n = c_1 \cdot 4^n + c_2 \cdot (-1)^n$$

Bu bir algoritmanın karmaşıklığı olsaydı en büyük terim $4^n$ olduğu için $\Theta(4^n)$ denirdi. Hoca $(-1)^n$ gibi bir terimin gerçek bir algoritmada anlamlı olmadığını, karakteristik denklemlerin illa bir algoritmaya karşılık gelmesi gerekmediğini söyledi.

### 10.2 Köklere göre homojen çözümün yazımı

Hocanın kalemle yazdığı tablo (ekrandan, 01:20:00):

İkinci derece:

- $r_1 \ne r_2$ ise $a_n^{(h)} = c_1 r_1^n + c_2 r_2^n$
- $r_1 = r_2$ ise $a_n^{(h)} = c_1 r_1^n + c_2 r_2^n \cdot n$

Üçüncü derece:

- $r_1 \ne r_2 \ne r_3$ ise $a_n^{(h)} = c_1 r_1^n + c_2 r_2^n + c_3 r_3^n$
- $r_1 = r_2 = r_3$ ise $a_n^{(h)} = c_1 r_1^n + c_2 r_2^n \cdot n + c_3 r_3^n \cdot n^2$
- $r_1 = r_2 \ne r_3$ ise $a_n^{(h)} = c_1 r_1^n + c_2 r_2^n \cdot n + c_3 r_3^n$

**Soru (hocanın sorusu):** Denklem yazıldıktan sonra iş bitti mi? **Cevap:** Hayır, $c_1$ ve $c_2$ bulunmalıdır. Bunun için başlangıç koşulları denklemde yerine konur; örneğin Fibonacci'de $F(0) = 0$, $F(1) = 1$. Bu, iki bilinmeyenli bir denklem sistemi verir.

### 10.3 Örnek: $a_n = 3a_{n-1} + 10a_{n-2}$

Başlangıç koşulları $a_0 = 5$, $a_1 = 8$. İkinci dereceden olduğu için:

$$r^2 = 3r + 10 \;\Rightarrow\; r^2 - 3r - 10 = 0 \;\Rightarrow\; (r-5)(r+2) = 0$$

Kökler farklıdır: $a_n = c_1 \cdot 5^n + c_2 \cdot (-2)^n$.

- $n = 0$: $5 = c_1 + c_2$
- $n = 1$: $8 = 5c_1 - 2c_2$

Birinci denklemin 2 katı ikinciye eklenince $7c_1 = 18$, yani $c_1 = \frac{18}{7}$ ve $c_2 = \frac{17}{7}$ (ara adım eklendi). Çözüm:

$$a_n = \frac{18}{7}\cdot 5^n + \frac{17}{7}\cdot(-2)^n$$

Python ile $a_0, \dots, a_5$ için bağıntıyla aynı değerleri verdiği doğrulandı ($5, 8, 74, 302, 1646, 7958$). Karmaşıklık sorulursa katsayılar atılır ve en büyük terim alınır: $\Theta(5^n)$.

<!-- BELİRSİZ: Altyazıda katsayılardan biri "17 bölü 2" olarak geçiyor; verilen başlangıç koşullarıyla doğru değer 17/7'dir. Slaytın bu anına ait kare yok. -->

### 10.4 Katlı kök örneği

Slayttaki bir sonraki örnekte karakteristik denklem katlı kök veriyordu. Hoca kökü $-2$ olarak okudu ve çözümü şöyle yazdı:

$$a_n = c_1 (-2)^n + c_2 \cdot n \cdot (-2)^n$$

Katsayılar yine başlangıç koşullarından bulunur. Hoca böyle bir algoritma olamayacağını, $(-2)^n$ bir karmaşıklık olmadığı için sonucun bu haliyle bırakıldığını söyledi.

<!-- BELİRSİZ: Altyazıda karakteristik denklem "r^2 = 4r - 4" diye geçiyor; bu denklemin katlı kökü 2'dir. Hocanın söylediği -2 kökü için denklem r^2 = -4r - 4 olmalıdır. Slayt karesi yok; başlangıç koşulları ve sonuç okunamadı. -->

## 11. Sabit Katsayılı Homojen Olmayan Bağıntılar

### 11.1 Genel yapı

Fibonacci kodunun karmaşıklık bağıntısı homojen olmayan bir bağıntıya örnektir:

```text
fib(n):
    if (n == 0) return 0
    if (n == 1) return 1
    return fib(n-1) + fib(n-2)
```

Temel durumda iki karşılaştırma ve iki `return` vardır; bu $O(1)$'lik bir maliyettir. Bağıntı $T(n) = T(n-1) + T(n-2) + 1$ olur (ekrandan, 01:25:00). Sondaki $+1$ sıfırıncı dereceden bir polinomdur ve homojenliği bozar.

Homojen olmayan bağıntı çözülürken homojen kısım ve homojenliği bozan kısım ayrı düşünülür:

$$a_n^{(g)} = a_n^{(h)} + a_n^{(\text{ö})}$$

Slayttaki genel biçim $a_n = 3a_{n-1} + 4a_{n-2} + f(n)$ idi. $f(n)$ polinom olabilir ($1$, $3$, $n+2$, $n^2$) ya da üstel fonksiyon olabilir ($3 \cdot 2^n$, $5^n$, $7^{-n}$). Özel çözüm $a_n^{(\text{ö})}$ tahmin edilir ve çözüm bu şekilde elde edilir. Hoca diferansiyel denklemlerin bu yüzden ezber gibi görüldüğünü, çünkü her ek terim türü için ayrı bir çözüm kalıbı gerektiğini söyledi.

### 11.2 Sabit ek terimli örnek

Fibonacci'ye benzeyen ama katsayıları ve başlangıç değerleri farklı bir örnek: $a_n = 2a_{n-1} + 3a_{n-2} + 5$.

- Homojen kısım: $r^2 = 2r + 3$, kökler $3$ ve $-1$; $a_n^{(h)} = c_1 3^n + c_2(-1)^n$. Katsayılar hemen bulunmaz, çünkü önce özel çözüm eklenmelidir.
- Ek terim sabit olduğu için özel çözüm sabit tahmin edilir: $a_n^{(\text{ö})} = A$. Bağıntıya konunca $A = 2A + 3A + 5$, buradan $A = -\frac{5}{4}$.

Sonra genel çözüm yazılır ve başlangıç koşulları yerine konur. Ek terim $n$ gibi $n$'e bağlı bir şey olsaydı özel çözüm de $n$'e bağlı kurulurdu.

<!-- BELİRSİZ: Bu örneğin başlangıç koşulları ve son sonucu altyazıdan okunamadı; slayt karesi yok. -->

### 11.3 Birinci dereceden polinom ek terimli örnek

Slayttaki örnek (ekrandan, 01:30:00): $a_n = a_{n-1} + 2a_{n-2} + 3n + 4$, $a_0 = 5$, $a_1 = 7$.

1. adım: $a_n^{(g)} = a_n^{(h)} + a_n^{(\text{ö})}$.

2. adım (homojen kısım): $a_n = a_{n-1} + 2a_{n-2}$, yani $r^2 = r + 2$, $r^2 - r - 2 = 0$, $(r-2)(r+1) = 0$. Kökler $2$ ve $-1$:

$$a_n^{(h)} = c_1 \cdot 2^n + c_2 \cdot (-1)^n$$

3. adım (özel çözüm): Ek terim $3n + 4$ birinci dereceden bir polinom olduğu için $a_n^{(\text{ö})} = An + B$ tahmin edilir. Buna göre $a_{n-1} = An - A + B$ ve $a_{n-2} = An - 2A + B$. Bağıntıda yerine konunca:

$$An + B = (An - A + B) + 2(An - 2A + B) + 3n + 4$$

$$-2An + 5A - 2B = 3n + 4$$

$n$'li terimlerden $-2A = 3$, yani $A = -\frac{3}{2}$. Sabit terimlerden $5A - 2B = 4$, yani $-\frac{15}{2} - 2B = 4$ ve $B = -\frac{23}{4}$.

$$a_n^{(\text{ö})} = -\frac{3}{2}n - \frac{23}{4}$$

Hoca bu tahmini homojen çözüme ekledikten sonra başlangıç koşullarının yerine konarak en genel halin bulunduğunu söyledi. Bu son adım derste ayrıntılı gösterilmedi (ara adım eklendi):

- $a_0 = 5$: $c_1 + c_2 - \frac{23}{4} = 5$, yani $c_1 + c_2 = \frac{43}{4}$.
- $a_1 = 7$: $2c_1 - c_2 - \frac{3}{2} - \frac{23}{4} = 7$, yani $2c_1 - c_2 = \frac{57}{4}$.
- Toplanınca $3c_1 = 25$, $c_1 = \frac{25}{3}$, $c_2 = \frac{29}{12}$.

$$a_n = \frac{25}{3}\cdot 2^n + \frac{29}{12}\cdot(-1)^n - \frac{3}{2}n - \frac{23}{4}$$

Python ile $a_0, \dots, a_6$ için bağıntıyla aynı değerleri verdiği doğrulandı ($5, 7, 27, 54, 124, 251, 521$).

**Soru:** $a_{n-1}$ ve $a_{n-2}$ yazılırken $-A$ ve $-2A$ nereden geliyor? **Cevap:** $An + B$ ifadesinde $n$ yerine $n-1$ konunca $A(n-1) + B = An - A + B$ olur; $n-2$ için de $A$, $(n-2)$ ile çarpılır.

Ek terim üstel bir fonksiyon olsaydı özel çözüm de üstel bir ifade olarak tahmin edilirdi; hoca bu kısmı slaytlardan çıkardığını söyledi.

## 12. Sayı Dizilerini ve Sözel Problemleri Rekürans Bağıntısına Çevirme

### 12.1 Dizilerden örüntü bulma

Rekürans bağıntılarının bir kullanım amacı da elde var olan bir sayı dizisinden örüntü bulup gelecekteki değerleri tahmin etmektir; borsa gibi sistemlerde bu sık yapılır. Kural verilirse terimleri bulmak kolaydır; zor olan, verilen bir diziyi doğrudan bir formüle ya da bir rekürans bağıntısına dönüştürmektir. $1, 1, 2, 3, 5, 8, \dots$ dizisine bakıp doğrudan $\left(\frac{1+\sqrt5}{2}\right)^n$ içeren bir formül görmek neredeyse imkansızdır; diziyi önce bir rekürans bağıntısına çevirip sonra bağıntıyı çözmek daha mantıklıdır.

Hoca bir dizide ardışık terimler arasındaki farkların $3, 6, 12$ diye iki katına çıktığını göstererek dizinin "bir öncekinin iki katının bir eksiği" kuralına uyduğunu gösterdi; bu tür kurallar farklara bakarak ya da sayısal yöntemlerle bulunabilir.

<!-- BELİRSİZ: Bu dizinin terimleri altyazıdan okunamadı; slayt karesi yok. -->

Bir başka örnek: $1, 3, 7, 17, 41, 99, 239$ dizisi $a_0 = 1$, $a_1 = 3$ ile başlar ve $a_n = 2a_{n-1} + a_{n-2}$ kuralına uyar. Hoca bunun kolay görülmediğini ama bazı durumlarda görülebildiğini söyledi.

### 12.2 Homojen olmayan bir dizi

Slayttaki soru (ekrandan, 01:35:00): $1, 3, 6, 13, 27, 56, 115, \dots$ sayı dizisini rekürans bağıntısı haline getiriniz.

Kalemle yazılan çözümde $1 + 3 + 2 = 6$, $3 + 6 + 4 = 13$, $6 + 13 + 8 = 27$ olduğu görülür. Önceki iki terimin toplamına ikinin kuvvetleri eklenmektedir:

$$a_n = a_{n-1} + a_{n-2} + 2^{n-1}, \quad n \ge 2, \qquad a_0 = 1,\; a_1 = 3$$

Kontrol: $a_5 = 27 + 13 + 16 = 56$, $a_6 = 56 + 27 + 32 = 115$.

### 12.3 "00" içeren bit dizileri

Bu problem derste uzun tartışıldı; ayrıntısı Örnek Sorular bölümündedir. Özetle: $n$ bitlik $2^n$ dizinin "00" içerenlerinin sayısı için slayttaki $a_n = 2a_{n-1} + a_{n-2} + 1$ bağıntısı yerine hoca $T(n) = T(n-1) + T(n-2) + 2^{n-2}$ bağıntısını kurdu ve bunu bir kombinasyon yöntemiyle doğruladı.

Hoca slayttaki bağıntıdan şüphelendiğini şöyle açıkladı: bağıntıyı kuran kişi muhtemelen $0, 0, 1, 3, 8$ sayılarına bakıp sezgiyle bir örüntü bulmuştur. Ama $n$ büyüdükçe eklenmesi gereken terim $2^n$'ler mertebesinde büyür; 10 bitte de 1, 100 bitte de 1 eklemek geride kalır.

**Soru (hocanın sorusu, sınıfa):** Bu problem sayma kurallarıyla, örneğin permütasyonla çözülebilir mi? Öğrencilerin önerileri tartışıldı: iki sıfırı tek blok sayıp kalanları yerleştirmek (tekrarlı durumlar fazladan sayılır), tüm durumlardan aksi durumu çıkarmak, "00" ve "11" içerenleri dahil etme-hariç tutma ilkesiyle saymak. Hoca dahil etme-hariç tutma (inclusion-exclusion) ilkesinin unutulmaması gerektiğini, bir küme başka biriyle kesişince fazladan sayım yapılabileceğini hatırlattı. Genel bir çözüm üretmek öğrencilere düşünmeleri için bırakıldı.

## 13. Problemlerin Karmaşıklık Sınıfları

Algoritmaların karmaşıklığı olduğu gibi problemlerin de karmaşıklık ya da zorluk sınıfları vardır. Hoca bunların algoritma karmaşıklığıyla karıştırılmaması gerektiğini, bunların problem sınıfları olduğunu vurguladı.

### 13.1 Çözülebilir ve çözülemez problemler

- **Tractable (çözülebilir):** Problemi çözen polinom zamanlı bir algoritma varsa problem tractable'dır. Polinom zaman $1$, $\log n$, $n$, $n^2$ gibi; üstel zamana ($2^n$, $n^n$) ulaşmayan karmaşıklıklardır. $n^{100}$ gibi değerler pratikte olası olmadığı için bu kapsamda düşünülmez.
- **Intractable:** Şimdiye kadarki bilgiyle problem için polinom zamanlı bir algoritma bulunamamıştır. Bu, bulunamayacağı anlamına gelmez. Örneğin bütün durumları denemeye dayalı yaklaşımlar ve doğruluk tablosu oluşturma $2^n$'lik algoritmalardır.

> **Ders sonrası not:** Hoca bir yerde $n^3$'ü polinom olmayanlar arasında saydı; $n^3$ de, $n^4$, $n^5$ de polinomdur ve tractable tarafındadır. Hoca dersin devamında $n^3$ ve $n^4$'ü polinom örneği olarak verdi.

### 13.2 Çözümü bulunmayan problemler

Slayt (ekrandan, 02:20:00): Hiçbir algoritmanın çözemediği bazı problemler vardır; bunlara çözümü bulunamayan (unsolvable) problemler denir. Algoritmayla çözülebilen problemlerin zıttı olarak ifade edilebilirler. Bu tür problemlerin varlığına ilk kanıt, sonlanma (halting) probleminin çözülemez olduğunu gösteren İngiliz matematikçi ve bilgisayar bilimcisi Alan Turing'den gelmiştir.

Halting problemi: girdisi başka bir program olan ve o programın çalışınca durup durmayacağına karar veren bir program yazmak. Hoca bu sınıflandırmanın şimdilik geçerli olduğunu, ileride değişebileceğini de ekledi.

### 13.3 P, NP, NP-complete, NP-hard

- **P sınıfı:** Polinom zamanda çözülebilen problemler. P, polinom anlamına gelir.
- **NP sınıfı:** Polinom zamanda çözümü bilinmeyen ama önerilen bir çözümü polinom zamanda kontrol edilebilen problemler. N, "not" değil "non-deterministic" anlamındadır.
- **NP-complete:** Bu ailedeki problemlerden biri polinom zamanlı bir algoritmayla çözülebilirse NP'deki bütün problemler polinom zamanda çözülebilir.
- **NP-hard:** Hocanın tanımına göre en zor sınıftır; çözümün doğruluğu bile polinom zamanlı bir algoritmayla kontrol edilemez.

Hoca kontrol edilebilirliği sıralama üzerinden anlattı. Sıralama $n^2$ ile çözülebildiği için zaten polinomdur. Ama sıralamanın polinom zamanda çözülemediği varsayılsa bile, verilen bir dizinin sıralı olup olmadığı tek döngüyle kontrol edilebilir: 1. ile 2., 2. ile 3., ..., $(n-1)$. ile $n$. eleman karşılaştırılır. Kontrol polinom zamanlı olduğu için böyle bir problem NP sınıfında sayılır.

> **Ek bilgi (derste anlatılmadı):** Standart tanımda NP-hard, NP'deki her problemin polinom zamanda kendisine indirgenebildiği problemlerdir; NP-hard bir problemin NP'de olması gerekmez. NP-complete, hem NP'de hem de NP-hard olan problemlerdir. P'nin NP'ye eşit olup olmadığı hâlâ açık bir sorudur.

Hoca bu konunun ayrıntılarının hesaplama kuramı ve algoritma analizi derslerinde görüleceğini, matematiksel ve teorik açıdan okunmaya değer bir alan olduğunu söyledi.

## 14. Graflara Giriş

Yeni konu graflar ve kromatik fonksiyonlardır; bu derste yalnız girişi yapıldı.

### 14.1 Tanım

Bağıntı, kartezyen çarpımın bir alt kümesiydi. Graflar bu bağıntıların görselleştirilmiş halidir ve bilgisayar açısından birçok problemin çözümünü kolaylaştırır.

Slayttaki tanım (ekrandan, 02:25:00): Bir $G = (V, E)$ grafı, boş olmayan bir $V$ köşe (düğüm, vertex, node) kümesinden ve bir $E$ kenar (edge) kümesinden oluşur. Her kenarın, uç noktaları adı verilen, kendisiyle ilişkili bir ya da iki köşesi vardır. Kenar, köşeleri birbirine bağlayan ve iki köşe arasındaki ilişkiyi gösteren elemandır. Slayttaki örnek dört köşeli ve beş kenarlı bir graftı: köşeler $a, b, c, d$; kenarlar $ab$, $ac$, $bc$, $bd$, $cd$.

Gerçek hayattaki bir problem soyutlanıp grafa dönüştürülerek pek çok problem çözülebilir: en kısa yol problemi, proteinler arası etkileşimler gibi.

Bir $R$ bağıntısında $(a, b)$ ikilileri vardı; grafta $a$ ile $b$ bir kenarla bağlanır. Kenara ok konursa yönlü graf (directed graph), sayısal değer konursa ağırlıklı (maliyetli) graf elde edilir. Yönlü-ağırlıklı, yönsüz-ağırlıklı, yönlü-ağırlıksız ve yönsüz-ağırlıksız olmak üzere dört durum vardır; hangisinin kullanılacağını problem belirler.

Düğümleri $s, u, v, w, x, y, z$ olan bir örnek grafta kenarlar kümesi bağıntının ikilileri olarak yazılır. Yönsüz grafta $v$–$w$ kenarını bir kez yazmak yeterlidir; yönlü grafta $w$'dan $v$'ye ayrı bir kenar varsa o da yazılmalıdır. İki düğüm iki ayrı kenarla bağlanmışsa bu, kenarın iki kez yazılmasıyla gösterilir. Sosyal medyada iki kişinin arkadaş olması bir kenarla tutulur; Kevin Bacon sayısı gibi skorlar da bu yapılardan elde edilir. Hiçbir düğümle bağı olmayan düğüme yalıtılmış (isolated) düğüm denir.

### 14.2 Özel kenarlar

- **Paralel kenarlar:** İki ya da daha fazla kenar aynı düğüm çiftini bağlar; slayttaki grafta $a$ ve $b$ iki paralel kenarla birleşmiştir (ekrandan, 02:30:00).
- **Döngü (loop):** Bir düğümün kendisiyle ilişkisini gösteren kenar.

**Soru (hocanın sorusu):** Paralel kenar gerçek hayatta nerede karşımıza çıkar? **Cevap:** Yollarda. İki şehir arasında birden fazla yol olabilir; örneğin bir ücretli otoyol ve bir de normal yol. İnsan ilişkilerinde de iki kişi arasında birden fazla akrabalık bağı olabilir.

### 14.3 Özel graflar

- **Basit graf:** Yönsüzdür, paralel kenar içermez (iki nokta yalnız bir kez bağlanır) ve döngü içermez.
- **Çoklu graf (multigraph):** Yönsüz ama paralel kenarı olan graftır. Her basit graf bir çoklu graftır, ama çoklu graflar basit graf değildir.
- **Sözde graf (pseudograph):** Yönsüz, paralel kenarı olan ve döngü içeren graf.
- **Ağırlıklı graf:** Kenarlara sayısal bir değer verilir. Bu, bir yerden bir yere gitme süresi, bir verinin indirilme süresi ya da başka bir maliyet olabilir; genel olarak "cost" denir.
- **Yönlü graf:** $a$'dan $f$'ye bir ilişki tanımlanmış ama $f$'den $a$'ya tanımlanmamış olabilir. Sosyal medyada birinin diğerini takip etmesi ama karşılık görmemesi tek yönlü bir ilişkidir.

Slaytta tam graf $K_n$ da gösterildi (ekrandan, 02:40:00): $n \ge 3$ düğümlü, her düğümün diğer bütün düğümlere bir kenarla bağlı olduğu basit graf; şekilde $K_5$ vardı.

### 14.4 Grafların bilgisayarda temsili

Graf en basit haliyle bir matrisle ya da bağlı listelerle temsil edilebilir. Dünya haritasındaki iller, ilçeler, ülkeler ve yollar bile bir matrisle tutulabilir. Matrisin avantajı, bir elemana sabit zamanda erişilebilmesidir. $A, B, C, D, \dots$ düğümleri $0, 1, 2, 3, \dots$ diye indekslenir; 4. ve 8. düğüm arasında doğrudan bağlantı olup olmadığı $M[4][8]$'e bakılarak anlaşılır (bağlantı varsa 1, yoksa 0). İki atlamalı bağlantıların varlığı da matrisler üzerinde basitçe bulunabilir.

### 14.5 Graflarda benzerlik

Nesnelerin farklı özellikleri referans alınarak bir graf oluşturulabilir. Örnek, ödevlerde kopya tespitidir: her program için satır sayısı, `return` sayısı ve fonksiyon çağrısı sayısı ayırt edici özellik olarak alınır (ekrandan, 02:35:00).

| Program | Satır sayısı | `return` sayısı | Fonksiyon çağrısı |
|---|---|---|---|
| 1 | 66 | 20 | 1 |
| 2 | 41 | 10 | 2 |
| 3 | 68 | 5 | 8 |
| 4 | 90 | 34 | 5 |
| 5 | 75 | 12 | 14 |

Her program üç boyutlu uzayda bir nokta olarak gösterilir. Her çift arasında bir uzaklık hesaplanır ve iki nokta arasına bu uzaklığın yazıldığı bir kenar konur. 1–2 ile 2–1 aynı olduğu için yönsüz graf yeterlidir; sonuç yönsüz ve ağırlıklı bir graftır. Beş düğüm için $\binom{5}{2} = 10$ çift vardır.

Uzaklık olarak Manhattan uzaklığı (L1 normu) kullanıldı: her boyuttaki farkın mutlak değeri alınıp toplanır. Örneğin 1 ile 4 arasında $|66-90| + |20-34| + |1-5| = 24 + 14 + 4 = 42$.

> **Ders sonrası not:** Altyazıda 1–4 çiftinin ilk boyut farkı "36" olarak geçiyor; tablodaki değerlerle doğrusu $|66 - 90| = 24$, toplam uzaklık 42'dir.

Bütün çiftlerin uzaklıkları (Python ile hesaplandı; 1–2 = 36, 1–3 = 24, 2–3 = 38 derste de söylendi):

| Çift | Uzaklık | Çift | Uzaklık |
|---|---|---|---|
| 1–2 | 36 | 2–4 | 76 |
| 1–3 | 24 | 2–5 | 48 |
| 1–4 | 42 | 3–4 | 54 |
| 1–5 | 30 | 3–5 | 20 |
| 2–3 | 38 | 4–5 | 46 |

Tamamen aynı iki kodun farkı 0 çıkar. Uzman bilgisiyle ya da deneme yanılmayla bir eşik belirlenir; eşik 25 seçilince bunun altında kalan 1–3 ve 3–5 çiftleri olağandışı benzer sayılır, yani 1, 3 ve 5 numaralı programlar arasında anormal bir benzerlik vardır.

Mutlak değer iki nokta arasındaki farktır; $|3|$, 3'ün sıfıra uzaklığı, $|3-5|$ ise 3 ile 5 arasındaki uzaklıktır. Öklid uzaklığı iki nokta arasındaki en kısa uzaklıktır (iki boyutta Pisagor). Manhattan uzaklığı ise önce bir eksen boyunca, sonra öbür eksen boyunca gidilen yolu toplar. İkisi de kullanılabilir; yeter ki herkese aynı formül uygulansın. Bu iş için graf şart değildir; daha basit veri yapılarıyla çiftler hesaplanıp sıralanabilir ve bir eşikte kesilerek karar verilebilir.

**Soru:** Manhattan uzaklığı "Taxicab distance" gibi mi? **Cevap:** Hoca bu adı duymadığını, Manhattan uzaklığının City Block Distance ve L1 normu olarak da bilindiğini söyledi. Adı Manhattan'daki bloklardan gelir: orada yol tarifi "üç bina sonra sağa, iki bina sonra sola dön" diye verilir; yatay yol $\alpha$, dikey yol $\beta$ ise uzaklık $\alpha + \beta$'dır. Farkın mutlak değeri L1 normu, $\sqrt{(x_1-x_2)^2}$ biçimi L2 normudur; daha yüksek normlar (L3, L4, ...) da kullanılabilir.

> **Ek bilgi (derste anlatılmadı):** "Taxicab distance" (taksi uzaklığı) gerçekten de Manhattan uzaklığının, yani L1 normunun yaygın bir diğer adıdır. İki boyutta $(x_1,y_1)$ ile $(x_2,y_2)$ arasındaki değeri $|x_1-x_2| + |y_1-y_2|$'dir.

## Örnek Sorular

### Soru 1 (ekrandan, 00:50:00)

Master teoremiyle çözünüz: (a) $T(n) = 16T(n/4) + 5n^3$, (b) $T(n) = 2T(n/2) + n$, (c) $T(n) = 8T(n/2) + n$.

> **Çözüm:** (a) $a=16$, $b=4$, $d=3$; $16 < 64$, $\Theta(n^3)$. (b) $a=2$, $b=2$, $d=1$; $2 = 2$, $\Theta(n\log n)$. (c) $a=8$, $b=2$, $d=1$; $8 > 2$, $\Theta(n^{\log_2 8}) = \Theta(n^3)$.

### Soru 2 (ekrandan, 00:45:00)

$T(n) = 4T(n/2) + n$ bağıntısını öz yineleme ağacıyla çözünüz.

> **Çözüm:** Düzey maliyetleri $n$, $2n$, $4n$, ...; toplam $n(2^{\log_2 n} - 1) = n^2 - n$, yani $\Theta(n^2)$. Master teoremiyle de $a = 4 > 2^1$, $\Theta(n^{\log_2 4}) = \Theta(n^2)$ bulunur.

### Soru 3 (derste sözlü, 01:07:50)

Öz yinelemeli Fibonacci algoritmasının karmaşıklığı nedir?

> **Çözüm:** Çağrı ağacı $n-1$ ve $n-2$ dallarıyla büyüdüğü için karmaşıklık üsteldir; taban altın orandır ve sonuç altın oranın $n$. kuvvetiyle ifade edilir.

### Soru 4 (derste sözlü, 01:20:38)

$a_n = 3a_{n-1} + 10a_{n-2}$, $a_0 = 5$, $a_1 = 8$ bağıntısını çözünüz ve karmaşıklığını belirtiniz.

> **Çözüm:** $r^2 - 3r - 10 = 0$, $r = 5, -2$. $c_1 + c_2 = 5$, $5c_1 - 2c_2 = 8$; $c_1 = 18/7$, $c_2 = 17/7$. $a_n = \frac{18}{7}5^n + \frac{17}{7}(-2)^n$; karmaşıklık olarak $\Theta(5^n)$.

### Soru 5 (ekrandan, 01:30:00)

$a_n = a_{n-1} + 2a_{n-2} + 3n + 4$, $a_0 = 5$, $a_1 = 7$ başlangıç koşulları ile verilen rekürans bağıntısını çözünüz.

> **Çözüm:** $a_n^{(h)} = c_1 2^n + c_2(-1)^n$; $a_n^{(\text{ö})} = -\frac{3}{2}n - \frac{23}{4}$ (derste verildi). Başlangıç koşullarından $c_1 = \frac{25}{3}$, $c_2 = \frac{29}{12}$ (bu son adım derste gösterilmedi, Python ile doğrulandı). $a_n = \frac{25}{3}2^n + \frac{29}{12}(-1)^n - \frac{3}{2}n - \frac{23}{4}$.

### Soru 6 (ekrandan, 01:35:00)

$1, 3, 6, 13, 27, 56, 115, \dots$ sayı dizisini rekürans bağıntısı haline getiriniz.

> **Çözüm:** $a_n = a_{n-1} + a_{n-2} + 2^{n-1}$, $n \ge 2$, $a_0 = 1$, $a_1 = 3$.

### Soru 7 (ekrandan, 01:40:00)

Sadece 0 ve 1'lerden oluşan $n$ birim uzunluğunda sayı dizileri oluşturuluyor. Bu sayı dizilerinden $n$ uzunluğunda olup "00" içerenlerin sayısını veren rekürans bağıntısını başlangıç koşullarını da belirleyerek yazınız.

> **Çözüm (slayttaki):** Küçük değerler tek tek sayılır: $n=0$ dizi yok, $a_0 = 0$; $n=1$ ($0$, $1$) $a_1 = 0$; $n=2$ yalnız $00$, $a_2 = 1$; $n=3$ ($000$, $001$, $100$) $a_3 = 3$; $n=4$ $a_4 = 8$. Slaytta buradan $a_n = 2a_{n-1} + a_{n-2} + 1$, $n \ge 2$, $a_0 = a_1 = 0$ yazılmış ve $a_5 = 2\cdot 8 + 3 + 1 = 20$ hesaplanmıştır.

> **Çözüm (hocanın, ekrandan, 01:50:00):** Son bitlere bakılır. Son bit 1 ise koşul kalan $n-1$ bitte aranır: $T(n-1)$. Son iki bit "10" ise kalan $n-2$ bitte aranır: $T(n-2)$. Son iki bit "00" ise kalan $n-2$ bit ne olursa olsun koşul sağlanır: $2^{n-2}$ durum. "11" ve "01" sonları ilk durumun içinde zaten sayılmıştır.
>
> $$T(n) = T(n-1) + T(n-2) + 2^{n-2}, \qquad T(0) = T(1) = 0$$
>
> Kontrol: $T(2) = 0 + 0 + 1 = 1$, $T(3) = 1 + 0 + 2 = 3$, $T(4) = 3 + 1 + 4 = 8$, $T(5) = 8 + 3 + 8 = 19$, $T(6) = 19 + 8 + 16 = 43$.

> **Ders sonrası not:** Bütün $n$ bitlik dizilerin Python ile sayılması $0, 0, 1, 3, 8, 19, 43, 94$ değerlerini verdi. Hocanın bağıntısı doğrudur; slayttaki bağıntı $n=5$'te 19 yerine 20 vererek bozulur.

### Soru 8 (ekrandan, 02:15:00)

Aynı problemi sayma kurallarıyla (kombinasyon) $n = 6$ için çözünüz.

> **Çözüm:** Tüm durumlardan "00" yan yana olmayan durumlar çıkarılır: $2^6 - (\text{00 içermeyenler})$. "00" içermeyen diziler, birlerin arasındaki ve iki ucundaki boşluklara en çok birer sıfır yerleştirilerek sayılır. 6 bir varsa 7 boşluktan 0'ı seçilir: $\binom{7}{0} = 1$. 5 bir varsa 6 boşluktan 1'i: $\binom{6}{1} = 6$. 4 bir varsa 5 boşluktan 2'si: $\binom{5}{2} = \frac{5\cdot4}{2\cdot1} = 10$. 3 bir varsa 4 boşluktan 3'ü: $\binom{4}{3} = 4$. Daha az bir olursa iki sıfır mutlaka yan yana gelir. Toplam $1 + 6 + 10 + 4 = 21$, sonuç $64 - 21 = 43$; bu, bağıntıdan bulunan $T(6) = 19 + 8 + 2^4 = 43$ ile aynıdır. Farklı sayıda bir içeren diziler birbirinden farklı olduğu için durumlar kesişmez, fazladan sayım olmaz.
>
> Hocanın genelleştirdiği biçim: $2^n - \left[\binom{n+1}{0} + \binom{n}{1} + \binom{n-1}{2} + \dots\right]$. Python ile $n = 2, \dots, 7$ için bağıntıyla aynı sonucu verdiği doğrulandı.

### Soru 9 (ekrandan, 02:35:00)

Tablodaki 5 programın birbirine benzerliğini Manhattan uzaklığıyla ağırlıklı bir graf olarak gösteriniz; eşik 25 ise hangi programlar olağandışı benzerdir?

> **Çözüm:** Çift uzaklıkları 14.5'teki tablodadır. 25'in altında kalan çiftler 1–3 (24) ve 3–5 (20); 1, 3 ve 5 numaralı programlar arasında olağandışı benzerlik vardır.

### Soru 10 (ekrandan, 02:45:00; sınav sorusu)

$+ \;\hat{}\; + \;4\; 2\; 2\; - \;/\; 9\; 3\; 1$ prefix ifadesinin sonucunu yazınız.

> **Çözüm:** Prefix ifade sağdan sola doğru değerlendirilir. Önce $9 / 3 = 3$, sonra $3 - 1 = 2$, sonra $4 + 2 = 6$, sonra $6^2 = 36$, en son $36 + 2 = 38$.
>
> Soldan başlayan yanlış yaklaşım: $+\;4\;2 \to 6$, sonra $\hat{}\;6\;2 \to 36$ yapılınca $+\;36\;-\;/\;9\;3\;1$ kalır ve baştaki $+$ işlemi uygulanamaz, çünkü $36$'dan sonra bir işleç gelir. Bu yolla doğru sonuca ancak sezgiyle atlanarak ulaşılabilir.

> **Hocanın vurgusu:** Prefix ifadeler sağdan başlanarak çözülür; ifadenin prefix olduğu yazılışından zaten bellidir.

### Soru 11 (ekrandan, 02:45:00; sınav sorusu)

$p \Rightarrow (q \Rightarrow p)$ ifadesini sadeleştiriniz.

> **Çözüm:** $p \Rightarrow (q \Rightarrow p) \equiv p' \lor (q' \lor p)$. Veya işleci değişme ve birleşme özelliği taşıdığı için terimler yer değiştirilebilir: $(p' \lor p) \lor q' \equiv T \lor q' \equiv T$. İfade bir totolojidir. Hoca aynı işleci (veya) içeriye dağıtmaya gerek olmadığını, değişme özelliğinin yeterli olduğunu belirtti.

### Soru 12 (derste sözlü, 02:45:50; sınav sorusu)

İki bitlik iki sayı $X = A_1A_0$ ve $Y = B_1B_0$ veriliyor. $X < Y$ olduğunda 1 üreten 4 girişli, 1 çıkışlı devrenin doğruluk tablosunu oluşturunuz.

Hoca doğruluk tablosunun $0000$'dan $1111$'e (ya da tersine) düzenli sırayla yazılması gerektiğini, satırları karışık yazmanın gereksiz zahmet olduğunu ve $X < Y$ yerine $X > Y$ bulmanın hata olduğunu söyledi.

> **Çözüm (derste verilmedi):** 16 satırın 6'sında $X < Y$ olur: $(X,Y) = (0,1), (0,2), (0,3), (1,2), (1,3), (2,3)$. Sadeleştirilmiş ifade $F = A_1'B_1 + A_1'A_0'B_0 + A_0'B_1B_0$. Python ile 16 durumun hepsinde doğrulandı.

## Dersin Toparlaması

Bu derste öz yinelemeli algoritmaların analizi baştan sona işlendi. Önce sık görülen kod kalıplarından ($n-a$ ve $n/a$ çağrıları, tek ya da çok çağrı, farklı argümanlı çağrılar) rekürans bağıntıları kuruldu. Ardından bu bağıntıların çözüm yöntemleri görüldü: ileri ve geri yerine koyma, öz yineleme ağacı ve Master teoremi. Bağıntılar derece, homojenlik, doğrusallık ve katsayı türüne göre sınıflandırıldı. Sabit katsayılı homojen bağıntılar karakteristik kök tekniğiyle, homojen olmayanlar ise homojen çözüme tahmin edilen bir özel çözüm eklenerek çözüldü. Sözel bir problemin ("00" içeren bit dizileri) hem bağıntıyla hem kombinasyonla nasıl sayılacağı gösterildi ve slayttaki hatalı bağıntı düzeltildi.

Son bölümde problem sınıflarına (tractable/intractable, unsolvable, P, NP, NP-complete, NP-hard) kısa bir giriş yapıldı ve graflar konusuna geçildi: tanım, yönlü/ağırlıklı graflar, özel kenarlar, özel graflar, matrisle temsil ve benzerlik grafı. Hoca graflar ve kromatik fonksiyonlar konusunun sonraki derste ayrıntılı işleneceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
