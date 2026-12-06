# Ders 1 Genişletilmiş Notu: Seri Açılımı, Armstrong Sayıları, Önermeler ve C Temellerinin Tekrarı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. $e^x$ seri açılımı: kötü ve iyi çözüm
- 2. Fibonacci, hızlı kuvvet ve arama aralığını bölme
- 3. Armstrong sayıları
- 4. Dizide bir elemanın ilk, k. ve son geçtiği yer
- 5. Önermeler, karşıt örnek ve asallık testi
- 6. Akış diyagramı sembolleri
- 7. Değişkenler, isimlendirme ve veri tipleri
- 8. Giriş/çıkış fonksiyonları ve biçim belirteçleri
- 9. Tip karışımı ve tip dönüşümleri
- 10. Operatör önceliği ve birleşme yönü
- 11. Öğrenci soruları: `++i` ile `i++`, derleyici optimizasyonu, başlık dosyaları
- Örnek Sorular
- Dersin Toparlaması

## 1. $e^x$ seri açılımı: kötü ve iyi çözüm

Ders, önceki derste başlanan problem setinden devam etti. Yeni soru, önceki seri örneğinin biraz farklı bir haliydi (ekrandan, 00:40:00):

$$e^x = 1 + \frac{x}{1} + \frac{x^2}{2!} + \frac{x^3}{3!} + \cdots$$

Slaytta iki çözüm yolu yazıyordu: "Her adımda $x^n$ ve $n!$'i bulup bölüp topla" ve "$x^{n+1} = x^n \cdot x$ ve $(n+1)! = n! \cdot (n+1)$ ile daha hızlı çözüm" (ekrandan, 00:10:00).

### 1.1 Kâğıt üzerinde analiz

Hoca önce algoritmayı kod yazmadan, bir akış taslağı üzerinde analiz etti (ekrandan, 00:10:00). $n$ terim açılacaksa dışarıda başı ve sonu belli bir `for` döngüsü olur. Her terimde önce pay (kuvvet), sonra payda (faktöriyel) hesaplanır, ikisi oranlanır ve toplama eklenir.

Kuvveti `pow` gibi hazır bir fonksiyonla değil kendimiz hesaplarsak, dış döngünün içinde bir döngü kuvvet için, bir döngü de faktöriyel için gerekir. İkisi de 1'den başlar. $k$. terimde kuvvet için $k$, faktöriyel için $k$ işlem, yani toplam $2k$ işlem yapılır. Dış döngü $n$ kez döndüğü ve $k$, $n$'e yakın tutulduğu için iş yaklaşık $n \cdot 2k$, yani $n^2$ mertebesindedir. Tam işlem sayısı $n^2$ ile birlikte bazı alt dereceli terimler içeren bir polinomdur, ama belirleyici olan $n^2$'dir.

Bu iyi bir algoritma değildir. $x^n$ zaten biliniyorsa bir sonraki adımda $x$ ile çarpmak $x^{n+1}$'i verir; faktöriyel için de aynısı geçerlidir. İç döngüler yerine adım başına birer çarpma yapılır ve algoritma $n$ mertebesine iner.

> **Hocanın vurgusu:** Bir öğrenci bu tür yerlerde `pow` kullanıp kullanamayacağını sormuştu. Normalde kullanılabilir, ama bu bir algoritma dersidir. Sınavda "kuvvet işlemini en verimli biçimde kendiniz yazın" denebilir; o durumda hazır fonksiyon kullanılmaz.

### 1.2 Kötü çözümün kodu

Kod Dev-C++'ta yazıldı (ekrandan, 00:15:00 ve 00:25:00). Terim sayısı önce `N=11` diye sabit verildi, `x` kullanıcıdan alındı. Sonuç `float` tutulur ve doğrudan 1.0 ile başlatılır; böylece serinin ilk terimi için bir iterasyon harcanmaz. `1` yazılsa da sonuç `float` olarak saklandığı için 1.0 olurdu.

İç döngülerin sınırı dış döngü değişkenine bağlıdır: birinci terimde $x^1$, ikincide $x^2$ hesaplandığı için `for(j=1; j<=i; j++)` yazılır. Aynı `j` değişkeni ikinci iç döngüde de kullanılabilir, çünkü birinci döngü bitince işi kalmaz.

`pay` ve `payda` her terimde baştan hesaplandığı için her terimin başında 1'e eşitlenir.

**Soru:** Neden 1'e eşitliyoruz, 0 olmaz mı? **Cevap:** 0 ile başlarsa ne kadar çarparsak çarpalım sonuç hep 0 kalır. Çarpımla biriken değişken 1 ile başlatılır.

`pay` ve `payda` tam sayı olduğu için bölmeden önce açık tip dönüşümü (explicit conversion) yapılır: `((float)pay)/payda`. Hoca dışa da bir parantez koydu ve nedenini açıkladı: tip dönüşümü ile bölmenin hangisinin önce yapıldığını hatırlamıyorsanız ifadeleri paranteze alın, çünkü parantez içi her zaman önce yapılır.

Kodun tam hali (ekrandaki satırlardan kuruldu, `gcc -Wall` ile derlendi):

```c
#include <stdio.h>

int main(){
    int x;
    int N=11;
    int i, j;
    float sonuc=1.0;
    int pay, payda;
    printf("Enter x"); scanf("%d",&x);
    for(i=1;i<=N;i++){
        pay=1;
        for(j=1; j<=i; j++){
            pay = pay * x;
        }
        payda=1;
        for(j=1; j<=i; j++){
            payda = payda * j;
        }
        sonuc = sonuc + ((float)pay)/payda;
    }
    printf("\nSonuc = %2.5f\n", sonuc);
    return 0;
}
```

$x=3$ girildiğinde çıktı `Sonuc = 20.08410` olur. Hoca bunu bir çevrimiçi hesap makinesindeki $e^3 = 20.085536923188$ değeriyle karşılaştırdı (ekrandan, 00:20:00). Fark, seriyi 11 terimde kestiğimiz için oluşan **kesme hatasıdır**.

### 1.3 Taşma ve `printf`'in dönüş değeri

Terim sayısı 111 yapılınca sonuç bozuldu. Hoca bunu taşmayla açıkladı: 57. iterasyonda $3^{57}$ hesaplanmaya çalışılır, oysa `int`'in üst sınırı yaklaşık $2^{31}$'dir. 25 terimle 27.64 gibi bir değer, 15 terimle 20.096 çıktı.

> **Ders sonrası not:** Python ile kontrol edildi: `pay` zaten $3^{20} = 3\,486\,784\,401$'de, `payda` ise $13! = 6\,227\,020\,800$'de `int` sınırını ($2\,147\,483\,647$) aşar. Hoca $N=15$ için hassasiyetten emin olmadığını söyledi. Bu sonuç doğru değildir: 16 terimin gerçek toplamı 20.08553'tür. 20.09694'e yol açan, 13 ve sonraki terimlerde `payda`'nın taşmasıdır. Ajanın denemesinde iki kod da $N=15$ için 20.09694, $N=25$ için 27.64657 verdi. Doğru sonuç için `pay`, `payda` ve `sonuc` `double` yapılmalıdır.

Bir öğrenci program sonunda ekranda 16 gibi bir sayı gördüğünü söyledi. Hoca bunun `main`'in sonunda `return 0;` olmamasından kaynaklandığını gösterdi: dönüş değeri olarak son çağrılan `printf`'in döndürdüğü değer görünüyordu. `printf` ekrana bastığı karakter sayısını döndürür. Bunu göstermek için `printf("%d", printf(...))` biçiminde iç içe bir çağrı yazdı: önce içteki `printf` çalışır, sonra dıştaki içtekinin bastığı karakter sayısını yazar. `return 0;` eklenince program 0 ile biter.

### 1.4 İyi çözümün kodu

İyi çözümde iç döngüler kalkar. `pay` ve `payda` artık her terimde 1 olmaz; program başında bir kez 1 yapılır ve döngüde güncellenir: `pay = pay * x;` kuvveti, `payda = payda * i;` faktöriyeli günceller.

```c
#include <stdio.h>

int main(){
    int x;
    int N=11;
    int i;
    float sonuc=1.0;
    int pay=1, payda=1;
    printf("Enter x"); scanf("%d",&x);
    for(i=1;i<=N;i++){
        pay = pay * x;
        payda = payda * i;
        sonuc += (float)pay/payda;
    }
    printf("\nSonuc 2 = %2.5f\n", sonuc);
    return 0;
}
```

Kod derlendi; $x=3$ için çıktı yine 20.08410'dur. Sonuç aynıdır, ama işlem sayısı $n^2$'den $n$'e iner.

### 1.5 Çalışma sorusu: işaretli seri

Hoca geçen yıl yazdığı başka bir çözümü kısaca gösterdi. Terimler arasında işaret değişirse ve kuvvetler 1, 3, 5 diye ikişer artarsa kuvvet adım başına $x$ ile iki kez çarpılır. Faktöriyel de $i$'nin bir önceki ve bir sonraki değeriyle, yani iki çarpanla güncellenir. İşaret için bir `carpan` değişkeni tutulur ve her adımda negatifiyle güncellenir; böylece terimler sırayla $+$ ve $-$ olur. Aynı şey tek/çift terim kontrolüyle bir `if` ile de yapılabilir. Hoca bunu çalışma sorusu olarak bıraktı. <!-- BELİRSİZ: gösterilen kodun ve serinin ekran görüntüsü yok; serinin tam biçimi altyazıdan doğrulanamadı. -->

## 2. Fibonacci, hızlı kuvvet ve arama aralığını bölme

### 2.1 Fibonacci çözümlerinin karmaşıklığı

Önceki derste Fibonacci sayısı iki yolla bulunmuştu: bir dizi üzerinde ve iki değişkenle (`f1`, `f2`, `fn`). Slayttaki kodlar MATLAB sözdizimindedir; parantez kullanılması özyinelemeli bir fonksiyon çağrısı olduğu anlamına gelmez, sadece dizi erişimidir. Dizili çözümde döngü 3'ten $n$'e kadar döner, yani $n-3+1 = n-2$ kez çalışır; sabit fark ihmal edilir ve iş $n$ mertebesindedir. İki değişkenli çözüm de $n$ kez döner. Slaytta da "Ama ikisi de n işlem gerektiriyor. Daha iyisini ilerideki derslerde göreceğiz." yazıyor (ekrandan, 01:20:00).

Daha hızlı bir yol vardır: Fibonacci sayısı bir kuvvet hesabına çevrilir ve $n$. dereceden kuvvet alınır.

**Soru:** Kuvvet almak zaten $n$ işlem değil miydi? **Cevap:** $x^n$'i hesaplamak yerine $x^{n/2}$ hesaplanıp kendisiyle çarpılırsa iş yarıya iner; $x^{n/2}$ de $x^{n/4}$'ten bulunursa iş daha da azalır. Böylece kuvvet $\log n$ adımda hesaplanır. Slaytta da "Ama $x^n$'i $\log_2 n$ ile çözmek mümkün" yazıyor (ekrandan, 00:05:00).

> **Ek bilgi (derste anlatılmadı):** Hocanın tam hatırlayamadığı yöntem büyük olasılıkla $\begin{pmatrix}1 & 1\\ 1 & 0\end{pmatrix}^n$ matrisinin kuvvetini almaktır; bu matrisin $n$. kuvvetinin elemanları ardışık Fibonacci sayılarını verir. Kuvvet yarıya bölme yöntemiyle $\log n$ çarpmada hesaplanabilir.

### 2.2 Arama aralığını farklı oranda bölmek

Hoca konuyu, aralığı ortadan ikiye bölen yöntemlere bağladı: sol uç `left`, sağ uç `right` ise orta nokta $(left + right)/2$'dir (ekrandan, 00:35:00). Öğrencilere $1/2$ yerine işe yarayacak başka bir kesir sordu.

Bir öğrenci altın oranı önerdi. Hoca altın oranın yaklaşık 1.6 olduğunu, böyle bir oranın aralığın dışına çıkacağını, 0 ile 1 arasında basit bir kesir gerektiğini söyledi. Örnek olarak $4/9$ ve $3/4$ konuşuldu. Dizi 4'e bölünüp $3/4$ noktasından ayrılırsa aranan eleman ya büyük parçadadır ya da kalan $1/4$'tedir. Kalan $1/4$'teyse ikiye bölmeye göre daha şanslıyız, çünkü daha az yere bakarız; büyük parçadaysa daha şanssızız. Bu her zaman kazanç sağlamaz; kazanç verinin dağılımına bağlıdır, örneğin veri düzgün dağılımlıysa sonuca daha hızlı ulaşılabilir.

## 3. Armstrong sayıları

Hoca bu noktada bir şeye dikkat çekti: şimdiye kadarki sorularda dizi neredeyse hiç kullanılmadı. Ders bir kartopu gibi ilerleyecek: önce değişkenler, kontrol ve tekrar yapıları; sonra diziler, matrisler ve fonksiyonlar. Amaç, algoritmik yapıların ve bazı veri yapılarının hangi problemde nasıl kullanılacağını ve daha iyi bir algoritmanın nasıl kurulacağını görmektir.

Soru (ekrandan, 01:20:00): **1-1000 arası basamaklarının küplerinin toplamı kendisine eşit sayıları bulmak.** Slaytta sonuç 1, 153, 370, 371 olarak verilmişti.

### 3.1 Sözlü çözüm

Hoca önce çözümü öğrencilere sözle sordu. Bir öğrencinin önerisi: `for` ile sayılar tek tek dolaşılır, `% 10` ile son basamak alınır. Sayı 10'a bölünür; bu tam sayı bölmesi olduğu için sayı bir basamak kısalır. Tekrar `% 10` ile ikinci basamak, bir kez daha bölüp `% 10` ile birinci basamak alınır. Sonra üç basamağın küpleri toplanıp sayıyla karşılaştırılır. Basamakları bir dizide tutmak önerildiğinde hoca dizinin kullanılmayacağını hatırlattı; üç ayrı değişken de gerekmez.

Sonra soru genişletildi: sayı 8 basamaklı olsaydı ne yapardık? İkinci bir öğrenci dış döngünün 8 basamaklı en büyük sayıya kadar gideceğini söyledi. "10'a böl, modunu al" işlemini 8 kez alt alta yazmak mantıklı değildir; bunun yerine içeride basamakları tek tek alan ikinci bir döngü kurulur. Hoca genel çözümün bu olduğunu söyledi.

> **Hocanın vurgusu:** Bu soru için diziye gerek yoktur. Sayıları ekrana yazdırmak ya da toplamlarını bulmak için de normal değişkenler yeterlidir.

### 3.2 Üç basamaklı doğrudan çözüm

Döngü `for(i=1;i<1000;i++)` olarak yazıldı; "3 basamaklı sayılar" dendiği için 1000 dahil edilmedi. Sayının bir yedeği alınır (`num = i;`), çünkü `i` değiştirilirse dış döngü bozulur. Basamak `digit` değişkenine alınır, küpler `sum` değişkeninde toplanır ve `sum` her sayı için 0'dan başlar (ekrandan, 00:50:00 ve 00:55:00).

```c
#include <stdio.h>

int main(){
    int i, num, digit;
    int sum;
    for(i=1;i<1000;i++){
        num = i;
        sum=0;
        digit = num % 10 ;
        sum += digit*digit*digit;
        num = num / 10;
        digit = num % 10 ;
        sum += digit*digit*digit;
        num = num / 10;
        digit = num % 10 ;
        sum += digit*digit*digit;
        if(sum == i){
            printf("%d \n", sum);
        }
    }
    return 0;
}
```

Kod derlendi; çıktı 1, 153, 370, 371, 407'dir. Hoca 407'yi hesap makinesiyle kontrol etti: $4^3 + 0^3 + 7^3 = 64 + 343 = 407$. Slayttaki listede 407 unutulmuştu. Dış döngü $n$ kez döner, içerideki işlemler döngü içermediği için algoritma $n$ mertebesindedir.

Hoca kod girintisine de değindi: kod gelişigüzel yazılmaz; döngü ve blok içleri bir sekme içeriden başlar. IDE bunu büyük ölçüde kendisi yapar ve kodun okunabilirliği için önemlidir.

**Soru:** Döngüye 1000'i de dahil etseydik algoritma doğru çalışır mıydı? **Cevap:** Bir öğrenci son basamağın alınmayacağını söyledi. Hoca bunu düzeltti: `% 10` her seferinde birler basamağını alır. 1000 için üç adımdan sonra sayı 1'de kalır ve en soldaki 1 hiç işlenmez. Bu yüzden basamak sayısı değişkense sabit sayıda adım yazılamaz.

### 3.3 `while` ile genel çözüm

Bir öğrenci basamakları bir döngüyle almayı önerdi. Durma koşulunu da kendisi söyledi: sayı 0'dan büyük olduğu sürece devam edilir, çünkü 10'a bölündükçe sayı 0'a yaklaşır (ekrandan, 01:10:00).

```c
#include <stdio.h>

int main(){
    int i, num, digit, sum;
    for(i=1;i<=99999;i++){
        num = i;
        sum = 0;
        while(num>0){
            digit = num % 10;
            sum += digit*digit*digit;
            num /=10;
        }
        if(sum == i){
            printf("%d \n", sum);
        }
    }
    return 0;
}
```

Yazım sırasında bir öğrenci, `num*num*num` diye yazılan satırda küpün `digit` için alınması gerektiğini fark etti. Derste dış döngünün sınırı 99999999 gibi çok büyük seçilince program uzun süre aradı; hoca ekranda bir çıktı görünmemesinin döngünün hâlâ aramaya devam etmesinden kaynaklandığını gösterdi. Yukarıdaki kod 99999 sınırıyla derlendi ve çalıştırıldı; çıktısı 1, 153, 370, 371, 407 oldu.

**Soru:** 1634 neden bulunamadı? **Cevap:** 1634 dördüncü kuvvetlerin toplamına eşittir ($1^4+6^4+3^4+4^4 = 1634$), küplerin toplamına değil. Burada her zaman küp alınıyor. Hocanın açıklaması: üç basamaklı bir sayının basamak küpleri toplamı en fazla $3 \cdot 9^3$ olabilir; daha çok basamaklı sayılarda küpler toplamı büyük olasılıkla sayının kendisine yetişemez.

### 3.4 Basamak sayısına göre kuvvet

Genelleştirilmiş tanımda $k$ basamaklı bir sayının basamaklarının $k$. kuvvetleri toplanır. Bunun için önce bir ön döngüyle basamak sayısı bulunur: sayı sürekli 10'a bölünür ve her bölmede bir sayaç (`c++`) artırılır. Sonra küp yerine $c$. kuvvet döngüyle ya da hazır fonksiyonla alınır. Hoca bunu çalışma sorusu olarak bıraktı (çözüm Örnek Sorular bölümündedir).

### 3.5 `do-while` sürümü

Bir öğrenci aynı işin `do-while` ile de yapılabileceğini söyledi. `do-while` gövdeyi en az bir kez çalıştırır; koşul yine `num > 0`'dır (ekrandan, 01:15:00):

```c
do{
    digit = num % 10;
    sum += digit*digit*digit;
    num /=10;
}while(num>0);
```

Hoca kodu Dev-C++ hata ayıklayıcısında adım adım çalıştırdı: `digit`, `sum` ve `num` için "Add Watch" ile izleme eklendi ve "Next line" ile ilerlendi. Hoca, analizin ya kâğıt üzerinde ya da böyle adım adım yapılacağını söyledi. $i=1$ için `digit` 1 oldu, `sum`'a $1^3$ eklendi, `num` 10'a bölününce 0 oldu ve döngüden çıkıldı. $i=10$ için önce `digit` 0, sonra `num` 1 oldu ve 1'in küpü eklendi.

**Soru:** Burada `do-while` ile `while`'ın farkı var mı? **Cevap:** Bir öğrencinin belirttiği gibi, sayı her zaman 1 veya daha büyük olduğu için bu problemde iki döngü aynı sonucu verir. Fark yalnız `num` 0 iken ortaya çıkar: `do-while` gövdeyi bir kez çalıştırır, `while` hiç çalıştırmaz.

## 4. Dizide bir elemanın ilk, k. ve son geçtiği yer

Slayttaki soru (ekrandan, 01:20:00): **Bir sayının bir dizi içinde ilk, ikinci, n., son (?) geçtiği yeri bulmak (while). Tüm geçtiği yerleri bulmak (for).**

Dizi sırasızdır. Elemanın ilk geçtiği yer bilinemediği için `while` kullanılır: eleman bulununca durulur. İkinci geçtiği yer için ilki bulunduktan sonra bu bir bayrak (`flag`) ya da sayaçla işaretlenir ve kalınan yerden aramaya devam edilir.

Problem 3., 4., 5. geçişe genelleşince her geçiş için ayrı değişken tutmak anlamsızdır. Önerilen çözüm şöyledir: önce dizi baştan sona dolaşılıp elemanın kaç kez geçtiği sayılır ($n$ işlem). Sonra dizi yeniden dolaşılır ve her eşleşmede sayaç artırılır; aranan sıraya ulaşınca durulur ve o indis verilir. Toplam en fazla $2n$ işlem yapılır; sabit çarpan ihmal edildiğinde algoritma $n$ mertebesindedir.

Son geçtiği yer için bir öğrenci diziyi sondan aramayı önerdi. Sondan başlanınca ilk eşleşme aranan son geçiştir. En iyi durumda eleman sondadır ve 1 karşılaştırma yeter. En kötü durumda eleman dizide bir kez ve en baştadır; o zaman $n$ karşılaştırma yapılır. Karmaşıklık 1 ile $n$ arasında değişir. Hoca bunu, sıralama algoritmalarında da görülen **en iyi durum / en kötü durum** analizine bağladı.

## 5. Önermeler, karşıt örnek ve asallık testi

### 5.1 Önerme nedir?

Önerme, sonucu doğru ya da yanlış olan ifadedir; bir hüküm cümlesidir. "Bu kitap güzeldir" gibi bir görüş kişiden kişiye değiştiği için önerme sayılmaz. Herkesin uzlaşarak doğru ya da yanlış diyebileceği bir ifade olmalıdır; bunlar genellikle matematiksel ve mantıksal ifadelerdir.

### 5.2 $n^2 + n + 41$ her zaman asal mı?

Slayttaki soru (ekrandan, 01:20:00):

$$\forall n \in \mathbb{N}^+,\quad n^2 + n + 41 \text{ asal sayıdır.}$$

Slaytta cevap da vardı: "0<N<39 için doğru. N=40 için yanlış. O halde önerme yanlış."

Bilgisayarlar olmadan bu tür önermeleri sınamak çok zordu. Bilgisayarla da ancak kısmen kolaydır, çünkü küme sonsuzdur. Doğruluğu göstermek için bütün doğal sayılar üzerinde sonsuza kadar dönen bir döngü gerekir ve bu mümkün değildir. Yanlışlığı göstermek ise daha kolaydır: önermeyi bozan tek bir $n$ bulmak yeter.

> **Ders sonrası not:** Hoca bu yöntemi önermenin tersini alıp onun doğruluğunu göstermek olarak anlattı, "kontrapozitif" kelimesini kullandı ve tersi "her $n$ için asal değildir" diye söyledi. Doğrusu şudur: "her $n$ için asaldır" önermesinin değillemesi "**en az bir** $n$ için asal değildir" önermesidir. Burada kullanılan yöntem kontrapozitif ile ispat değil, **karşıt örnekle çürütmedir** (counter example). Hoca da konunun sonunda bu adı kullandı.

Kontrol: $n=40$ için $40^2 + 40 + 41 = 1681 = 41^2$ olduğundan sayı asal değildir. Python ile $n=1, \dots, 39$ için değerlerin hepsinin asal olduğu doğrulandı.

**Doğruluğu göstermeye çalışan döngü nasıl olurdu?** Bir öğrenci $n$'in 1'den başlayacağını söyledi. Hoca `for` döngüsünün burada işe yaramadığını belirtti, çünkü üst sınır yoktur. Bunun yerine bir `while` kurulur ve koşul önermenin bozulduğunu gösteren bir `flag` olur. Döngünün içinde kontroller yapılır, sonra $n$ bir artırılır. `int` ya da `long` sınırına kadar gidilebilir (ekrandan, 01:30:00).

### 5.3 Problemin içindeki problem: asallık testi

Döngünün içinde ayrıca her değerin asal olup olmadığı sınanmalıdır. Örneğin $n=5$ için $25 + 5 + 41 = 71$ çıkar; 71 asal mıdır?

Bir öğrenci asal sayıyı "yalnız 1'e ve kendisine bölünebilen sayı" diye tanımladı. Buradan algoritmaya geçilir: 1'e ve $n$'e bakılmaz. $n$ sayısı $2, 3, \dots, n-1$ sayılarının hiçbirine bölünmüyorsa asaldır; en az birine bölünüyorsa asal değildir. Hocanın OneNote'ta çizdiği algoritma (ekrandan, 01:35:00):

```text
i = 2
while (N % i != 0  &&  i < N)
    i++
if (i == N)
    asal
else
    asal değil
```

`while` döngüsünden iki nedenle çıkılır: ya bir bölen bulunmuştur (`N % i == 0`) ya da `i`, `N`'e ulaşmıştır. Döngüden sonra `i == N` ise sona kadar bölen bulunamamıştır, sayı asaldır. Aksi halde arada bir bölen vardır.

Örnek, $N = 15$:

- $i = 2$: $15 \bmod 2 = 1 \neq 0$ ve $2 < 15$, devam; $i = 3$.
- $i = 3$: $15 \bmod 3 = 0$, koşul bozulur ve döngüden çıkılır.
- $i = 3 \neq 15$, o halde 15 asal değildir.

Bu parçayı tam bir programa çeviren aşağıdaki kod ajan tarafından derlendi ve test edildi. 15 için "asal degil", 13, 71 ve 2 için "asal" çıktısı verdi.

```c
#include <stdio.h>

int main(){
    int N, i;
    printf("N: "); scanf("%d", &N);
    i = 2;
    while(N % i != 0 && i < N){
        i++;
    }
    if(i == N){
        printf("%d asal\n", N);
    } else {
        printf("%d asal degil\n", N);
    }
    return 0;
}
```

**İyileştirmeler:** Öğrenciler iki iyileştirme önerdi. Birincisi $n/2$'ye kadar bakmaktır, çünkü bir sayının kendisinden küçük en büyük tam böleni en fazla yarısıdır. İkincisi $\sqrt{n}$'in tam sayı değerine kadar bakmaktır. Bir öğrenci de çift sayılara boşuna bakıldığını söyledi: döngüye girmeden sayının çift olup olmadığına bakılırsa 2 dışındaki çift sayılar hemen elenir. Benzer şekilde 3'ün, 5'in, 7'nin katları da elenebilir; bunun bilinen yöntemi Eratosthenes kalburudur (elek algoritması).

> **Hocanın vurgusu:** Bir sayının asal olduğunu göstermek mi kolaydır, asal olmadığını göstermek mi? Asal olmadığını göstermek daha kolaydır: tek bir tam bölen bulmak yeter. Çok büyük asal sayılar bulmak bu yüzden zor ve çok işlem gerektiren bir problemdir.

Hoca $n^2+n+41$ için tam kodu öğrencilere bıraktı (çözüm Örnek Sorular bölümündedir).

### 5.4 $a^4 + b^4 + c^4 = d^4$

Slayttaki ikinci önerme (ekrandan, 01:20:00):

$$\neg\exists\, a, b, c, d \in \mathbb{N}^+,\quad a^4 + b^4 + c^4 = d^4$$

Yani bu denklemin pozitif doğal sayılarda çözümü yoktur. Hoca "değildir" diyen bir önermenin de doğru ya da yanlış olabileceğini vurguladı. Slayttaki cevap: "Ama var. a=95800, b=217519, c=414560, d=422481. Bu önermenin yanlışlığı anca 1988'de bulunabilmiş. Neden acaba?" Cevap, aranan uzayın sonsuz olmasıdır: bu karşıt örneği bulmak için hızlı bir bilgisayar ve iyi bir algoritma gerekir.

Kontrol: Python ile $95800^4 + 217519^4 + 414560^4 = 422481^4$ eşitliği doğrulandı.

> **Ek bilgi (derste anlatılmadı):** Bu önerme Euler'in kuvvetler toplamı sanısının $k=4$ durumudur. Slayttaki karşıt örnek büyük olasılıkla 1988'de Roger Frye'ın bilgisayar aramasıyla bulunan en küçük çözümdür; aynı yıl Noam Elkies sonsuz sayıda çözüm olduğunu göstermiştir.

**Algoritma nasıl kurulur?** Bir öğrenci $a$, $b$, $c$ değişkenleri için üç `for` önerdi (ekrandan, 01:45:00); $d$ için dördüncü bir döngü yerine toplamın dördüncü kökünün alınmasını söyledi. Hoca `for`'ların kaça kadar gideceğini sordu: sınır olmadığı için `while` gerekir. Kök almak yerine şu yol konuşuldu: $a$, $b$, $c$ için iç içe üç `while` ile toplam bulunur. Hoca bir örnek verdi: $a=4$, $b=8$, $c=9$ için toplam 876 olsaydı, dördüncü kuvveti 876 olan bir $d$ aranırdı. Bunun için ayrı bir `while` ile 1'den başlayarak $d$ denenir. Önerme tek bir örnekle çürüyeceği için en dışta da `flag` ile kontrol edilen bir döngü bulunur.

İkinci öğrencinin önerisi şöyleydi: $d$ dışarıda 1'den başlatılıp artırılır, her $d$ için içeride üç döngüyle $a$, $b$, $c$ denenir, dördüncü kuvvetlerin toplamı $d^4$'e eşit olunca durulur. Hoca bunun da geçerli bir çözüm olduğunu ve problemin farklı çözümlere açıldığını söyledi.

Aradan sonra hoca bir eksiği tamamladı (ekrandan, 02:50:00): bir dörtlü bulununca bütün döngüler durmalıdır. Bunun için aynı `flag` değişkeni her döngünün koşuluna yazılır. Döngüler örneğin dıştan içe $d$, $c$, $b$, $a$ sırasıyla kurulduysa, `flag` en içteki döngüyü kesince dıştaki döngüler de aynı değişkeni görüp sırayla sona erer.

### 5.5 Karşıt örnek ve bilinmeyen önermeler

Slaytta sonuç olarak şu yazıyor (ekrandan, 01:50:00): "Sonuç olarak bir önermenin doğruluğunu göstermek için çalışan binlerce örneğe güvenemeyiz. Bir önermenin yanlışlığını göstermek için bir karşıt örnek yeter. Ama doğruluğu göstermek için ispat gerekir."

> **Hocanın vurgusu:** Doğruluğu göstermek için binlerce örneğe bakmak yetmez, çünkü küme sonsuzdur. Bir karşıt örnek (counter example) bulunursa önermenin yanlışlığı ispatlanmış olur.

Sonraki önerme: "2 haricindeki her çift tam sayı 2 asal sayının toplamıdır. Bu önermenin doğruluğu ya da yanlışlığı bilinmiyor." Hoca 8 için sıralı ikilileri yazdı: $1+7$, $2+6$, $3+5$, $4+4$; $4+4$'ten sonrasına bakmaya gerek yoktur (ekrandan, 01:50:00). 1 asal değildir; $2+6$'da 6, $4+4$'te 4 asal değildir. $3+5$ ise iki asalın toplamıdır. Bu yalnız 8 için bir örnektir; önerme "her çift sayı" dediği için 10, 12 ve sonsuza kadar bütün çift sayılar için gösterilmesi gerekir. Doğruluğu da yanlışlığı da bulunamamış zor problemlerden biridir. Küme daraltılırsa (örneğin 1000'den küçük çift sayılar) bilgisayarla sınamak kolaylaşır.

> **Ek bilgi (derste anlatılmadı):** Bu önerme Goldbach sanısı olarak bilinir. Çok büyük sınırlara kadar bilgisayarla doğrulanmıştır, ama genel ispatı hâlâ yoktur.

**Soru:** Önermeyi tek tek denemek yerine matematiksel olarak çözemez miyiz? **Cevap:** Matematiksel bir çözüm olsaydı çoktan bulunmuş olurdu. İspatlanmış bir teorem varsa kullanılabilir. Örneğin bir sayının pozitif bölen sayısı asal çarpanlarına ayırarak bulunur: $2^4$ sayısının $4+1 = 5$ pozitif böleni vardır; negatif bölenler de sayılırsa sayı iki katına çıkar. Bu önerme için böyle ispatlanmış bir yol yoktur. Biri bir yöntem önerse bile onun da ispatlanması ya da çürütülmesi gerekir.

## 6. Akış diyagramı sembolleri

İkinci yarıda hoca, C konusunu hızlıca tekrar eden bir slayt gösterdi. Ders kaynakları olarak bazı C kitapları, Coursera kursları, Tutorials Point gibi siteler ve algoritma soruları için HackerRank, HackerEarth gibi platformlar önerildi. Hoca kitapların bölüm sonlarındaki çözümlü ve çözümsüz soruları çözmeyi tavsiye etti.

Ders kapsamındaki akış diyagramı sembolleri: başla/bitir, giriş/çıkış, aritmetik işlem dikdörtgeni, `for`, `while`, `repeat-until`/`do-while` ve `if`. Hoca sınavda akış diyagramı istenirse bu gösterime uyulması gerektiğini söyledi.

`for` sembolü üç bölmeli bir kutudur: başlangıç ($I \leftarrow 1$), artış miktarı (1) ve bitiş ($N$) yazılır. Bitiş dahil edilecekse eşittir yazılır; azaltma yapılacaksa artış kısmına eksi yazılır. Örnek akış (ekrandan, 02:10:00):

```text
for I <- 1 .. N (artış 1)
    yaz: i, "*", A, "\n"
    A = A * i
    i = i + 1
    yaz: i, "*", A, "\n"
döngü başına dön
```

Hoca bu örnekte A'ya bir başlangıç değeri verip çıktının adım adım izlenebileceğini söyledi. <!-- BELİRSİZ: hocanın sözlü izlemesindeki ara değerler altyazıda tutarsız ("1 çarpı 6, sonra 1 çarpı 7..."); A'nın başlangıç değeri ve çıktı dizisi doğrulanamadı. -->

> **Hocanın vurgusu:** `if` sembolünün iki kolu da aşağı gider. Bir kolu aşağı, bir kolu yukarı giderse bu bir döngü olur. Dönem sonunda bile sınavda bu hata görülüyor.

Ardışık birden fazla işlem tek bir dikdörtgende alt alta yazılabilir. `repeat-until`/`do-while` örneğinde hoca $A$, $B$ ve $i$ değişkenlerini adım adım izledi. Döngü her turda $A$'yı $i$ kadar azaltıp $i$'yi 3 artırıyor ve $A > B$ olduğu sürece başa dönüyordu. Hocanın söylediği son değerler $A = 1$ ve $B = 3$ idi. <!-- BELİRSİZ: bu akış diyagramının karesi yok; başlangıç değerleri ve ara adımlar altyazıda tutarsız, son değerler doğrulanamadı. --> Hoca bu tür soruların sınavda "algoritma tamamlandığında değişkenlerin değerleri nedir?" biçiminde sorulabileceğini söyledi.

**Soru:** Çıktı kutusundaki noktalı virgülün anlamı nedir? **Cevap:** Ekrana bir noktalı virgül basmak içindir. Çift tırnak içinde yazıldığı için olduğu gibi yazdırılır; örneğin `T`'nin değeri 5 ise `5;` basılır, ardından sonraki değer gelir.

## 7. Değişkenler, isimlendirme ve veri tipleri

Slaytın başında programlama dillerinin sınıflandırılması, yüksek seviyeli diller, C'nin tarihçesi ve derleme süreci yer alıyordu; hoca bunları genel kültür olarak geçti. Linux'ta derleme `gcc` ile yapılır, yalnız çalıştırma adımı Windows'tan farklıdır.

### 7.1 Bir değişkenin özellikleri

Hoca öğrencilerle birlikte bir değişkenin özelliklerini sıraladı: **etiket** (ad), **adres** (ileride pointer ile kullanılacak), **değer**, **tür** (type), türe bağlı **değer aralığı** (range) ve bellekte kapladığı **boyut** (size).

Bunlara bir özellik daha eklenir: **değer tipi** (value type) ve **referans tipi** (reference type). Bu, `int` ve `float` gibi bir tür değil, değişkenin aktarılma biçimidir. Değer tipli bir değişken aktarılırken birebir kopyalanır (derin kopya, deep copy). Referans tipli bir değişken aktarılırken yalnız adres kopyalanır (sığ ya da gölge kopya, shallow/shadow copy) (ekrandan, 02:50:00). Ayrıntısı pointer konusunda anlatılacak.

Değişkenler yığına (stack) tanımlanma sırasıyla yerleştirilir: önce `i`, sonra `j` tanımlanmışsa önce `i`, sonra `j` konur. Adreslerin artması ya da azalması işlemciye bağlıdır.

### 7.2 İsimlendirme kuralları

- Değişken adı bir harf ya da `_` ile başlar, rakamla başlamaz.
- `_` dışında özel karakter içeremez.
- `return`, `union`, `volatile` gibi ayrılmış kelimeler (reserved keywords) kullanılamaz.
- C büyük-küçük harfe duyarlıdır (case sensitive). Yalnız harf büyüklüğü farklı olan adlar bellekte farklı yerlerde duran, farklı değerler tutan ayrı değişkenlerdir.

Anlamlı adlar verilmelidir: problemde ne geçiyorsa `sayi1`, `sayi2`, `average` gibi. Birden fazla kelimeden oluşan adlarda camelCase önerilir: ilk kelime küçük, sonraki kelimeler büyük harfle başlar (`maxNumber`). Sayı içerecekse `number1`, `number2` gibi yazılır. `writeToDisk` gibi adlarda İngilizce "to" ve "for" yerine bazen `2` ve `4` kullanıldığı görülür.

### 7.3 Veri tipleri

Bu derste en çok skaler tiplerle çalışılacak: sayısal tipler (karakter dahil), pointer ve enum. `void` ve toplu (aggregate) tiplerle daha az ilgilenilecek. Temel tipler `char`, `int`, `float`, `double` ve `enum`'dur. Önlerine `short`, `long`, `signed`, `unsigned` niteleyicileri gelebilir.

Slayttaki tablo (ekrandan, 02:20:00):

| Tip | Açıklama | Boyut (bayt) | Alt sınır | Üst sınır |
|---|---|---|---|---|
| `char` | tek karakter ya da çok küçük tam sayı | 1 | -128 | 127 |
| `unsigned char` | | 1 | 0 | 255 |
| `short int` | küçük tam sayı | 2 | -32768 | 32767 |
| `unsigned short int` | | 2 | 0 | 65535 |
| `int` | tam sayı | 4 | -2,147,483,648 | 2,147,483,647 |
| `unsigned int` | | 4 | 0 | 4,294,967,295 |
| `long int` | büyük tam sayı | 8 | $-2^{63}$ | $2^{63}-1$ |
| `unsigned long int` | | 8 | 0 | $2^{64}-1$ |
| `float` | ondalıklı sayı | 4 | | |
| `double` | ondalıklı sayı | 8 | | |

> **Ders sonrası not:** Slaytta `unsigned short int` üst sınırı 65536 yazıyor; doğrusu $2^{16} - 1 = 65535$'tir (tabloya doğrusu yazıldı). Hoca `int` aralığını sözlü olarak "eksi 2 üzeri 32 ile artı 2 üzeri 31 eksi 1" diye söyledi; doğrusu $-2^{31}$ ile $2^{31} - 1$'dir. `long int`'in 8 bayt olması platforma bağlıdır: 64 bit Linux'ta 8 bayttır, derste kullanılan 64 bit Windows derleyicisinde büyük olasılıkla 4 bayttır. Her platformda en az 8 bayt için `long long` kullanılır.

`int` 4 bayt, yani 32 bittir. `unsigned` yapılınca işaret biti boşa harcanmaz ve üst sınır yaklaşık iki katına, $2^{32} - 1$'e çıkar. `float` 4 bayttır. "long float" diye bir tip yoktur; onun karşılığı `double`'dır. `long` niteleyicisi genellikle `int`'in önüne gelir. `sizeof` bir operatördür ve bir türün ya da değişkenin kaç bayt yer kapladığını verir.

### 7.4 Bildirim, ilk değer, sabit ve literal

- Atama yapılmadan yapılan tanım bir **bildirimdir** (declaration). Tanım sırasında değer verilirse **ilk değer atamasıdır** (initialization).
- Sabitler iki yolla tanımlanır: tür adının önüne `const` yazılarak ya da `#define` ile. `#define` bir değişken tanımı değil, metin yerine koymadır (substitution): derleme öncesinde adın geçtiği her yere karşılığı yazılır.
- Literal, koda doğrudan yazılan sabit değerdir. Sonekler türü belirtir: `22U` işaretsiz, `22L` `long`; küçük ya da büyük harf fark etmez. Ondalıklı literaller için de benzer sonekler vardır.
- Bir değişkene `0` önekiyle yazılan değer sekizli (octal), `0x` önekiyle yazılan değer onaltılı (hexadecimal) olarak okunur.
- Ondalık ayırıcı noktadır. Türkçe yazımdaki virgül C'de kullanılamaz. Üstel gösterim `1.5e-2` biçimindedir ve $1.5 \times 10^{-2}$ anlamına gelir; `e`'nin yeri yanlışsa ya da virgül varsa literal geçersizdir. `42` bir `int` literalidir; `double` bir değişkene atanırsa arka planda dönüştürülür.

## 8. Giriş/çıkış fonksiyonları ve biçim belirteçleri

Slayttaki fonksiyonlar `printf()`, `scanf()`, `puts()`, `gets()` ve `getchar()`'dır (ekrandan, 02:25:00). `scanf` ile bir kelime okunurken boşluktan sonrası alınmaz. Boşluk içeren bir satırı tamamen almak için başka fonksiyonlar vardır; string konusunda görülecek.

Biçim belirteçleri:

| Tür | Belirteç |
|---|---|
| karakter | `%c` |
| tam sayı | `%d` |
| dizgi (string) | `%s` |
| `long int` | `%ld` |
| `unsigned int` | `%u` |
| `float` | `%f` |
| `double` | `%lf` |
| onaltılı | `%x` |

Bir dizgi `%c` ile ancak bir döngüde karakter karakter yazdırılabilir.

> **Hocanın vurgusu:** `scanf`'te normal değişkenlerin önüne `&` konur. Karakter dizileri (stringler) `&` olmadan yazılır, çünkü dizinin adı zaten bir adres tutar.

> **Ek bilgi (derste anlatılmadı):** C'de dizinin adı çoğu ifadede ilk elemanının adresine dönüşür; `scanf`'e `&` olmadan verilebilmesinin nedeni budur. `gets` taşma güvenliği olmadığı için C11 standardından çıkarılmıştır; yerine `fgets` önerilir.

**Soru:** Bir kelimeyi geçen yılki gibi döngüyle karakter karakter mi almalıyız, yoksa tek seferde alabilir miyiz? **Cevap:** Karakter dizisi ile string farklı şeylerdir; string karakter dizisinin özel bir halidir. Ad ya da soyad gibi bir string istenirse `scanf("%s", kelime)` ile tek seferde alınır. "Klavyeden $n$ tane karakteri bir diziye okuyun" denirse, bir `int` ya da `float` dizisinde olduğu gibi `for` ile tek tek okunur.

`gets` ve `puts`, `scanf("%s")` ve `printf`'in daha sade biçimleridir: `%s` yazmadan doğrudan dizgi alır ve yazarlar. Hoca, istenirse benzer bir `getSayi` fonksiyonunun da yazılabileceğini söyledi: fonksiyon sayının adresini alır ve içinde `scanf("%d", &sayi)` çağırır.

## 9. Tip karışımı ve tip dönüşümleri

Slayttaki örnekler (ekrandan, 02:30:00):

```text
num = 2 * 1.2;
2.0 + 1/2
```

**Soru:** `num = 2 * 1.2;` ifadesinde `num` ne olur? **Cevap:** Bir öğrenci 2.4 dedi, bir başkası `int` ise hata alınacağını söyledi. Hoca hata alınmayacağını açıkladı: sağ taraf 2.4'tür, ama `num` bir `int` ise kesilerek 2 olur; `float` ya da `double` ise 2.4 olur. Hem sağ tarafın hem de sol tarafın türüne bakmak gerekir.

`2.0 + 1/2` ifadesinde `1/2` tam sayı bölmesidir: 0.5'in ondalık kısmı atılır ve sonuç 0 olur. Toplam 2.0'dır.

Bir `int` ile bir `double` arasında işlem yapılınca değer, görünür bir dönüşüm yazılmadan üst kümeye çevrilir; buna **örtük dönüşüm** (implicit conversion) denir. Atamalarda (assignment conversion) ve aritmetik işlemlerde (integral widening conversion) görülür. Örneğin `2 + 3.5`, `2.0 + 3.5` olarak değerlendirilir. Dönüşüm hiyerarşisinde `int`, `unsigned int`'e, `long`'a ve ondalıklı türlere rahatça dönüşür; ters yönde dönüşüm her zaman güvenli değildir. Örneğin `long double f = 2.99;` için `x = f;` yazılırsa (`x` bir `int`) ondalık kısım yuvarlanmadan atılır ve `x` 2 olur. Hoca, tip dönüşümlerinin özellikle sayısal analiz dersindeki projede karşılarına çıkacağını söyledi.

> **Ders sonrası not:** Hoca bir yerde `double`'ın `float`'a dönüştürülemediğini ve derlemede hata verdiğini söyledi. C'de `double`'dan `float`'a örtük dönüşüme izin verilir; derleyici en fazla bir uyarı verir. <!-- BELİRSİZ: hocanın bu cümlesi altyazıda bozuk; başka bir dille karşılaştırma yapıyor olabilir. -->

**Açık dönüşüm** (explicit conversion), tip dönüşüm (cast) operatörüyle yapılır: `(float)j`. Cast operatörünün önceliği bölmeden yüksektir. Bu yüzden `(float)j / k` ifadesinde önce `j` dönüştürülür, sonra bölme yapılır. Atama en sonda yapılır.

Programla kontrol edildi: `int` değişkene `2 * 1.2` atanınca 2, `double` değişkene atanınca 2.4 elde edilir. `2.0 + 1/2` 2.0, `long double` 2.99'dan atanan `int` 2 olur.

## 10. Operatör önceliği ve birleşme yönü

Hoca cppreference sitesindeki C operatör önceliği tablosunu açtı (ekrandan, 02:35:00 ve 02:40:00). Tabloda C++'a ait kısımlar da var, ama C kısmına bakılır. Tablodaki ilgili satırlar:

| Öncelik | Operatörler | Birleşme yönü |
|---|---|---|
| 1 | sonek `++` `--`, fonksiyon çağrısı, dizi indisi `[]` | soldan sağa |
| 2 | önek `++` `--`, cast `(type)`, `*` (içerik), `&` (adres), `sizeof` | sağdan sola |
| 3 | `*` `/` `%` | soldan sağa |
| 4 | `+` `-` | soldan sağa |
| 13 | `?:` | sağdan sola |
| 14 | `=` `+=` `-=` `*=` `/=` `%=` ... | sağdan sola |
| 15 | `,` | soldan sağa |

İki kavram vardır. **Öncelik** (precedence) farklı operatörlerden hangisinin önce yapılacağını belirler. Aynı öncelikteki operatörler yan yana gelirse **birleşme yönü** (associativity) belirleyicidir: soldan sağa mı, sağdan sola mı.

Örnek 1 (ekrandan, 02:50:00):

```c
X = Y*t/z*f(u) + l;
```

Önce önceliğe bakılır. Fonksiyon çağrısı en yüksek önceliktedir, bu yüzden önce `f(u)` hesaplanır. Sonra çarpma ve bölme aynı öncelikte olduğu için soldan sağa yapılır: `Y*t`, sonra `/z`, sonra `*f(u)`. Ardından `+ l` eklenir ve en son atama yapılır. Bunun bir parantez değil fonksiyon çağrısı olduğuna dikkat edilmelidir.

Örnek 2:

```c
x = y = t = 5 + t;
```

Atama sağdan sola birleşir: her atama önce sağ tarafının hesaplanmasını bekler. $t = 8$ ise önce `5 + t` = 13 hesaplanır ve `t`'ye atanır. Atama operatörü atanan değeri döndürür; 13 sırayla `y`'ye ve `x`'e de atanır. Sonuçta üçü de 13'tür. Programla kontrol edildi.

Örnek 3 (ekrandan, 02:50:00):

```c
C[i++] = K[j++];
```

**Soru:** Burada önce atama mı yapılır, yoksa `i` ve `j` önce mi artar? **Cevap:** Ezbere değil tabloya bakılır. Dizi indisi ve sonek `++` aynı öncelikte ve soldan sağa birleşir. Sonek artırma eski değeri döndürür. Bu yüzden `K`'nın `j`'nin eski değerindeki elemanı `C`'nin `i`'nin eski değerindeki elemanına atanır; `i` ve `j` ayrıca birer artar. Bir öğrencinin belirttiği gibi, artı artı sonda olduğu için dönen değer ilk değerdir.

> **Hocanın vurgusu:** Operatör önceliğini her zaman ezberlemek zorunda değiliz. Emin değilseniz tabloya bakın ya da parantez kullanın.

## 11. Öğrenci soruları: `++i` ile `i++`, derleyici optimizasyonu, başlık dosyaları

### 11.1 `++i` mi `i++` mı daha hızlı?

Bir öğrenci ikisinin de aynı artırmayı yaptığını, birinin eski değeri, diğerinin yeni değeri döndürdüğünü söyledi. Hocanın açıklamasına göre `++i` "önce artır ve ata" demektir: değer bir artırılıp `i`'ye yazılır. `i++` ise önce `i`'nin değerini geçici bir değişkene alır, sonra artırır ve tekrar `i`'ye yazar. Hoca birincisinde iki, ikincisinde üç işlem olduğunu söyledi. Bu yüzden adım adım derleyen, optimize etmeyen bir derleyicide `++i` daha hızlıdır.

Bunu sınamanın iki yolu vardır. Birincisi, boş bir `for` döngüsünü bir milyon kez `i++` ile, bir milyon kez `++i` ile çevirip sürelerini ölçmektir; fark çok küçüktür, ama çok sayıda tekrarda görünür. İkincisi, yalnız `i++` içeren ve yalnız `++i` içeren iki küçük program yazıp assembly karşılıklarını karşılaştırmaktır. Çoğu komut kümesinde doğrudan bir artırma komutu vardır. Günümüz derleyicileri ikisini de bu komuta çevirebildiği için fark her zaman görülmeyebilir.

**Soru:** `for` döngüsünde `i++` mi `++i` mi yazdığımız döngünün çalışmasını değiştirir mi? **Cevap:** Değiştirmez. Artırma, gövde çalıştıktan sonra ayrı bir adım olarak yapılır; dönen değer kullanılmadığı için döngünün mekanizması aynıdır.

**Soru:** Derleyici matematiksel ifadeleri optimize eder mi, örneğin `*2/2`? **Cevap:** Eden derleyiciler vardır. Bazı derleyiciler 0'dan $n$'e kadar sayıları toplayan bir döngüyü tanıyıp doğrudan Gauss formülüne, $n(n+1)/2$'ye çevirir.

**Soru:** `8/3++ + ++8/3` gibi bir ifadede öncelik nasıl olur? **Cevap:** `++` yalnız değişkenlere uygulanır. `3++` yazımı derlenmez: `gcc` "lvalue required as increment operand" hatası verir, çünkü artırmanın sonucu bir değişkene yazılmalıdır ve bir literale yazılamaz. Ajanın denemesinde de aynı hata alındı. Sayılar yerine `i` ve `j` gibi değişkenler kullanılırsa sonek ve önek artırmalar bölmeden yüksek öncelikte olduğu için önce yapılır.

### 11.2 Döngülere etiket, `goto`, `break`, `continue`

**Soru:** İç içe döngülerde dıştakinden çıkmak için döngüye etiket verilebilir mi? **Cevap:** C'de `goto` vardır. Ancak bu derste `goto`, `break` ve `continue` kullanılmayacak; döngüler koşul ve `flag` ile sonlandırılacak. Hoca nedenini ileride anlatacağını söyledi.

### 11.3 Başlık dosyaları ve fonksiyon bulmak

**Soru:** Kullandığımız kütüphanelerin içeriğine erişebilir miyiz? **Cevap:** Dev-C++'ta `stdio.h` üzerine Ctrl ile tıklanırsa dosya açılır. Ancak içeriği anlamak ileri düzey C bilgisi gerektirir; Linux man sayfalarında bu fonksiyonların belgeleri vardır.

**Soru:** Kullanmak istediğim fonksiyonun hangi başlık dosyasında olduğunu (örneğin `math.h`) nasıl bulurum? **Cevap:** Bazı IDE'ler uyarır: `pow` `math.h` eklenmeden kullanılınca derleyici örtük bildirim uyarısı verir ya da hangi dosyanın eklenmesi gerektiğini söyler. Bu IDE'den IDE'ye değişir.

> **Hocanın vurgusu:** Programlamayı yeni öğrenen biri için en basit IDE'yi kullanmak, hata yapıp hatanın farkına varmak ve onu gidermek en önemlisidir. IDE yalnız öneri verir ve her zaman güvenilmez; önce dile hâkim olmak gerekir. Bunun için Linux man sayfaları, cppreference'ın C bölümü ve ders kitapları yeterlidir. Pratik olmadan olmaz: bol kod yazın, bol hata yapın, hatalarınızı giderin.

## Örnek Sorular

**Soru 1** (ekrandan, 00:40:00): $e^x = 1 + \frac{x}{1} + \frac{x^2}{2!} + \frac{x^3}{3!} + \cdots$ serisini ilk $N$ terimle hesaplayan programı önce her adımda $x^n$ ve $n!$'i baştan bularak, sonra $x^{n+1} = x^n \cdot x$ ve $(n+1)! = n!(n+1)$ eşitlikleriyle yazın. İki çözümün işlem sayısını karşılaştırın.

> **Çözüm:** Derste verildi (Bölüm 1.2 ve 1.4). Birinci çözüm $n^2$, ikinci çözüm $n$ mertebesindedir. $x = 3$, $N = 11$ için iki program da 20.08410 verir.

**Soru 2** (ekrandan, 01:20:00): 1-1000 arası basamaklarının küplerinin toplamı kendisine eşit sayıları bulun.

> **Çözüm:** Derste verildi (Bölüm 3.2-3.5). Sonuç: 1, 153, 370, 371, 407.

**Soru 3** (derste sözlü, 01:12:04): Armstrong sayısı problemini genelleştirin: $k$ basamaklı bir sayının basamaklarının $k$. kuvvetleri toplamı sayıya eşitse sayıyı yazdırın. Önce basamak sayısını bulun.

> **Çözüm (derste verilmedi):** Önce bir döngüyle basamak sayısı `c` bulunur, sonra her basamağın `c`. kuvveti bir iç döngüyle alınır. Aşağıdaki kod ajan tarafından derlendi ve çalıştırıldı. 99999'a kadar çıktısı: 1, 2, 3, 4, 5, 6, 7, 8, 9, 153, 370, 371, 407, 1634, 8208, 9474, 54748, 92727, 93084.

```c
#include <stdio.h>

int main(){
    int i, num, digit, sum, c, k, kuvvet;
    for(i=1;i<=99999;i++){
        num = i; c = 0;
        while(num>0){ num /= 10; c++; }
        num = i; sum = 0;
        while(num>0){
            digit = num % 10;
            kuvvet = 1;
            for(k=1;k<=c;k++) kuvvet *= digit;
            sum += kuvvet;
            num /= 10;
        }
        if(sum == i) printf("%d\n", i);
    }
    return 0;
}
```

**Soru 4** (ekrandan, 01:20:00): Bir sayının bir dizi içinde ilk, ikinci, $n$., son geçtiği yeri bulma algoritmasını kurun (`while`). Tüm geçtiği yerleri bulun (`for`).

> **Çözüm:** Derste algoritma düzeyinde verildi (Bölüm 4): ilk geçiş için `while`; $k$. geçiş için sayaçla ikinci bir tarama (toplam $n$ mertebesi); son geçiş için sondan arama (en iyi 1, en kötü $n$ karşılaştırma).

**Soru 5** (ekrandan, 01:20:00): Aşağıdaki önerme doğru mudur? $\forall n \in \mathbb{N}^+,\ n^2 + n + 41$ asal sayıdır.

> **Çözüm:** Derste verildi: $0 < n < 40$ için doğru, $n = 40$ için $1681 = 41^2$ olduğundan yanlış. O halde önerme yanlıştır.

> **Çözüm (derste verilmedi):** Hoca kodu öğrencilere bıraktı. Aşağıdaki program `flag` ile kurulan bir `while` döngüsünde ilk karşıt örneği arar; asallık testinde $\sqrt{\text{değer}}$'e kadar bakar. Ajan tarafından derlendi ve çalıştırıldı; çıktı: `n = 40 icin 1681 asal degil (41 ile bolunuyor)`.

```c
#include <stdio.h>

int main(){
    int n, i, deger, asal;
    n = 1;
    asal = 1;
    while(asal){
        deger = n*n + n + 41;
        i = 2;
        while(i*i <= deger && deger % i != 0){
            i++;
        }
        if(i*i <= deger){
            asal = 0;
            printf("n = %d icin %d asal degil (%d ile bolunuyor)\n", n, deger, i);
        } else {
            n++;
        }
    }
    return 0;
}
```

**Soru 6** (derste sözlü, 01:29:43): Bir sayının asal olup olmadığını nasıl kontrol ederiz? Algoritma nasıl iyileştirilir?

> **Çözüm:** Derste verildi (Bölüm 5.3): `i=2; while(N % i != 0 && i < N) i++;` döngüsünden sonra `i == N` ise asaldır. $N = 15$ için $i = 3$'te durulur, 15 asal değildir. Üst sınır $n/2$'ye ya da $\sqrt{n}$'e indirilebilir; çift sayılar önceden elenebilir; Eratosthenes kalburu kullanılabilir.

**Soru 7** (ekrandan, 01:20:00): Aşağıdaki önerme doğru mudur? $\neg\exists\, a, b, c, d \in \mathbb{N}^+,\ a^4 + b^4 + c^4 = d^4$. Bu önermenin yanlışlığı neden ancak 1988'de bulunabildi? Bunu gösterecek algoritmanın döngüleri nasıl olmalıdır?

> **Çözüm:** Derste verildi: önerme yanlıştır; $a = 95800$, $b = 217519$, $c = 414560$, $d = 422481$ bir çözümdür (Python ile doğrulandı). Arama uzayı sonsuz olduğu için hızlı bilgisayar ve iyi algoritma gerekir. Sınır belli olmadığından döngüler `while` olur, bir çözüm bulununca bütün döngüler ortak bir `flag` ile durdurulur (Bölüm 5.4).

**Soru 8** (ekrandan, 01:50:00): "2 haricindeki her çift tam sayı 2 asal sayının toplamıdır." Bu önerme için 8'i inceleyin.

> **Çözüm:** Derste verildi: $8 = 3 + 5$ iki asalın toplamıdır. Bu tek örnek önermeyi kanıtlamaz; önermenin doğruluğu ya da yanlışlığı bilinmiyor.

**Soru 9** (ekrandan, 02:30:00): `num = 2 * 1.2;` ve `2.0 + 1/2` ifadelerinin sonuçları nedir?

> **Çözüm:** Derste verildi: `num` `int` ise 2, `float`/`double` ise 2.4 olur. `1/2` tam sayı bölmesi olduğundan 0'dır ve `2.0 + 1/2` 2.0 olur.

**Soru 10** (ekrandan, 02:50:00): `X = Y*t/z*f(u) + l;`, `x=y=t=5+t;` ve `C[i++]=K[j++];` ifadelerinde işlemler hangi sırayla yapılır?

> **Çözüm:** Derste verildi (Bölüm 10): önce `f(u)`, sonra soldan sağa `*` ve `/`, sonra `+`, en son atama yapılır. $t = 8$ için `x`, `y`, `t` 13 olur. Üçüncü ifadede atama `i` ve `j`'nin eski değerleriyle yapılır, ardından ikisi birer artar.

## Dersin Toparlaması

Bu derste algoritmik düşünme dört problem üzerinden işlendi. $e^x$ serisinde önceki adımın sonucunu kullanmanın $n^2$ mertebeli bir çözümü $n$ mertebesine indirdiği görüldü. Tam sayı türlerinin taşması ve tam sayı bölmesi gibi sonuçları bozan ayrıntılar da bu örnekte ortaya çıktı. Armstrong sayılarında `% 10` ve `/ 10` ile basamak alma, sabit adımlardan döngüye geçerek genelleştirme ve `while` ile `do-while` farkı incelendi. Dizide arama sorusu en iyi ve en kötü durum analizini getirdi. Önermeler bölümünde bir önermenin doğruluğunu sonsuz bir kümede örneklerle göstermenin imkânsız, yanlışlığını tek bir karşıt örnekle göstermenin ise mümkün olduğu vurgulandı. Bu fikir `flag` ile kurulan döngüler ve asallık testiyle koda döküldü.

İkinci yarıda C'nin temelleri tekrar edildi: akış diyagramı sembolleri, değişkenin özellikleri, isimlendirme kuralları, veri tipleri ve sınırları, giriş/çıkış fonksiyonları ve biçim belirteçleri, örtük ve açık tip dönüşümü, operatör önceliği ve birleşme yönü. Hoca, sonraki derste değer değiştirme (swap) işlemleri, yeni önermeler, değişkenler, döngüler ve kontrol yapılarıyla devam edileceğini ve dizilere yavaş yavaş geçileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
