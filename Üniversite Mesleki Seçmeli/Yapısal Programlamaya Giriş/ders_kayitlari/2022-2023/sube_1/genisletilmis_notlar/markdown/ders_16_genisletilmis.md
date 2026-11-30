# Ders 16 Genişletilmiş Notu: Özyinelemeli (Recursive) Fonksiyonlar ve Recursion Tree ile Karmaşıklık Analizi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Özyinelemeli fonksiyon kavramı
- 2. Fonksiyon çağrısı bellekte nasıl işler
- 3. Faktöriyel: ilk özyinelemeli fonksiyon
- 4. Özyinelemeli üs alma
- 5. Ne yaptığını bulma soruları
- 6. Özyinelemeli fonksiyonların karmaşıklığı
- 7. Hızlı üs alma ve logaritmik karmaşıklık
- 8. Recursion tree ile merge sort ve quick sort
- Örnek Sorular
- Dersin Toparlaması

## 1. Özyinelemeli fonksiyon kavramı

Dersin konusu, kendini çağıran fonksiyonlardır. Tahtada bu fonksiyonlar için üç Türkçe ad yazıldı: özyinelemeli, öz yinelenen ve kendini çağıran fonksiyon. Hepsi İngilizcedeki "recursive fonksiyon" kavramına karşılık gelir (ekrandan, 00:30:00).

Bir fonksiyonun başka bir fonksiyonu çağırabildiği daha önceki derslerden biliniyor. Özyinelemede çağrılan fonksiyon fonksiyonun kendisidir. Bunun iki yolu vardır:

- **Doğrudan (direkt) özyineleme:** `f` fonksiyonu doğrudan `f`'yi çağırır ($f \to f$).
- **Dolaylı (indirekt) özyineleme:** `f` fonksiyonu `g`'yi, `g` de `f`'yi çağırır ($f \to g$, $g \to f$). Zincirin iki adımlı olması şart değildir, daha uzun da olabilir.

Derste genellikle doğrudan özyinelemeli fonksiyonlar ele alınır; dolaylı yapılar daha karmaşık olabilir.

## 2. Fonksiyon çağrısı bellekte nasıl işler

Özyinelemenin neden sorun çıkarabildiğini anlamak için önce sıradan bir fonksiyon çağrısında bellekte ne olduğuna bakıldı. Bütün programlar RAM'de çalışır. Program, bellekteki bir alanın içinde satır satır işletilir. Tahtada iki bellek bloğu çizildi: `f` fonksiyonu ve onun çağırdığı `g` fonksiyonu (ekrandan, 00:30:00).

`f` fonksiyonu `g`'yi çağırdığında olanlar üç adımdır:

- 1: `f`, `g` çağrısının bulunduğu satıra kadar işletilir.
- 2: Akış bellekteki başka bir bloğa, `g`'ye dallanır ve `g` işletilir.
- 3: `g` bitince `f`'de kalınan yere dönülür ve geri kalan kısım işletilir.

Program `f`'den ayrılıp `g`'ye giderken geri döndüğünde kaldığı yerden devam edebilmesi gerekir. Bu yüzden dallanmadan önce programın o anki durumu, yani değişkenlerin o anki değerleri ve kaçıncı satırda kalındığı gibi bilgiler, **program yığınına (stack)** basılır. Çağrılan fonksiyon işini bitirip geri dönerken bu bilgiler yığından çekilir ve program kaldığı noktadan devam eder. Hoca, bu yığın konusunu neden anlattığının birazdan anlaşılacağını söyledi.

## 3. Faktöriyel: ilk özyinelemeli fonksiyon

### 3.1 Faktöriyelin özyinelemeli tanımı

Özyinelemenin en bilinen örneği faktöriyeldir. $5! = 5 \cdot 4 \cdot 3 \cdot 2 \cdot 1$'dir. Buradaki $4 \cdot 3 \cdot 2 \cdot 1$ kısmı $4!$'dir; yani $5! = 5 \cdot 4!$. Genel olarak:

$$n! = n \cdot (n-1)!$$

(ekrandan, 00:35:00)

Bu eşitlik doğrudan bir fonksiyona çevrildi. Fonksiyonun adı `f`, girişi `N`, dönüş değeri `T` olsun. Tahtadaki ilk akış diyagramı şöyledir (ekrandan, 00:35:00):

```text
f(N)  ->  T
  T = N * f(N-1)
return
```

Burada `f`, kendi içinde `f`'yi çağırıyor; özyineleme bu satırdadır.

### 3.2 Durma koşulu olmayan sürüm: sonsuz çağrı

Ana programda `f(5)` çağrıldığını düşünelim. Çağrılar şöyle ilerler (ekrandan, 00:35:00):

```text
main: f(5)
  f(5) = 5 * f(4)
    f(4) = 4 * f(3)
      f(3) = 3 * f(2)
        f(2) = 2 * f(1)
          f(1) = 1 * f(0)
            f(0) = 0 * f(-1)
              f(-1) = -1 * f(-2)
                ...
```

`f(5)`, `f(4)`'ten dönen değeri 5 ile çarpıp çağıranına gönderecektir. Ama `f(4)` de `f(3)`'ü, o da `f(2)`'yi çağırır ve bu zincir sonsuza kadar sürer.

Bunun bellekteki sonucu şudur: ana program `f(5)`'i çağırırken kendi durumunu yığına atar ve belleğin başka bir bölgesine gider. `f(5)` de `f(4)`'ü çağırırken yığına bir kayıt daha atar. Her çağrı yığına bir eleman ekler ve yığın yukarı doğru büyür. Normal bir çağrıda fonksiyon çalışıp biter ve geri dönerken yığındaki kayıt çekilir. Burada ise hiç geri dönüş yoktur; sürekli yeni çağrı yapılır.

Yığının, işletim sisteminin programa ayırdığı belirli bir alanı vardır. Bu alan dolduğunda program yürütülemez hale gelir. Bu hataya **stack overflow** (yığın taşması) denir.

### 3.3 Özyinelemesiz dal eklemek

Sonsuz çağrıyı engellemek için fonksiyonda özyinelemeli çağrının yapılmadığı bir yer olmalıdır. Düzeltilmiş akış diyagramı (ekrandan, 00:40:00):

```text
f(N)  ->  T
  N == 1 ?
    T (doğru):   T = 1
    F (yanlış):  T = N * f(N-1)
return
```

N 1 olduğunda özyinelemeli çağrı yapılmaz, `T` doğrudan 1 olur. Böylece $1!$ hesaplanırken $0!$ çağrılmaz.

> **Hocanın vurgusu:** Özyinelemeli bir fonksiyonun içinde mutlaka özyinelemeli çağrının olmadığı bir dal bulunmalıdır; yoksa program kendini sonsuza kadar çağırır ve stack overflow oluşur.

### 3.4 Parametrenin değişmesi gerekir

İkinci önemli nokta: `f(n)` fonksiyonu kendi içinde yine `f(n)`'yi çağırırsa da stack overflow oluşur. Örneğin `f(N-1)` yerine `f(N)` yazılırsa `N == 1` koşuluna hiç ulaşılmaz. Bu hem matematik olarak yanlıştır hem de `f(5)` sonsuza kadar `f(5)`'i çağırır. `f(5)`, `f(4)`'ü; `f(4)`, `f(3)`'ü çağırıyorsa n'ye bağlı bir durma kontrolü kurulabilir.

Fonksiyonun birden fazla parametresi olabilir; örneğin `f(n, k)`. Bu durumda kendi içindeki çağrıda parametrelerden en az biri değişmelidir; örneğin `f(n, k-1)` (ekrandan, 00:40:00). Biri aynı kalsa bile diğeri değişmelidir. Aynı parametrelerle aynı çağrı yapılırsa kesinlikle stack overflow ile karşılaşılır.

### 3.5 Düzeltilmiş fonksiyonun işleyişi

`f(5)` çağrısı yeniden izlendi:

- `f(5)` = $5 \cdot f(4)$
- `f(4)` = $4 \cdot f(3)$
- `f(3)` = $3 \cdot f(2)$
- `f(2)` = $2 \cdot f(1)$
- `f(1)`: `N == 1` olduğu için hiçbir fonksiyon çağrılmaz, doğrudan 1 döndürülür.

Bundan sonra değerler geri dönerken çarpılır: $2 \cdot 1 = 2$, $3 \cdot 2 = 6$, $4 \cdot 6 = 24$, $5 \cdot 24 = 120$. Sonuç $5! = 120$'dir.

Bellek açısından: yığına sırayla `f(5)`, `f(4)`, `f(3)`, `f(2)` için kayıtlar eklenir, `f(1)` çağrılır. `f(1)` yeni çağrı yapmadığı için yığına bir şey eklenmez; bu kez kayıtlar teker teker yığından çekilmeye başlar. Her fonksiyon çağrıldığı yere döner ve en sonunda yığın boşalır. Bu sefer stack overflow oluşmaz.

### 3.6 Negatif giriş

**Soru:** Bu programda `f(-3)` çağrılırsa ne olur?

**Cevap:** `-3` için `N == 1` değildir, yanlış dala gidilir ve `f(-4)` çağrılır. `f(-4)`, `f(-5)`'i çağırır ve yine sonsuza gidilir. Bunun için ya negatif değerler ayrıca kontrol edilmeli ya da fonksiyonun yalnız pozitif N değerleri için çalıştığı bir kısıt olarak belirtilmelidir.

### 3.7 Döngüsüz tekrar

Bu fonksiyonda n'den 1'e kadar bütün sayılar teker teker geziliyor ama hiçbir `for` yok. Faktöriyel normalde `for` ile çözülebilir; özyinelemeli yazıldığında herhangi bir döngüye gerek kalmaz. Fonksiyonun tamamı akış diyagramındaki tek karar ve iki atamadır; tekrarı çağrı yapısının kendisi sağlar. Hoca bunun önemli olduğunu belirtti.

## 4. Özyinelemeli üs alma

### 4.1 Tanım ve ilk deneme

Özyinelemeli olarak çok basit tanımlanabilen bir başka fonksiyon üs almadır:

$$x^n = x \cdot x^{n-1}$$

Fonksiyonun adı `us(n, x)` olsun: `us(n, x) = x · us(n-1, x)` (ekrandan, 00:50:00). İçerideki çağrıda n bir azalır, çünkü x ile bir kez çarpıldı; x ise aynen kalır.

İlk akış diyagramı yalnız `T = x * us(n-1, x)` ve `return` içeriyordu (ekrandan, 00:50:00).

**Soru:** Bu fonksiyon doğru mu?

**Cevap:** Bir öğrencinin dediği gibi olmaz; `if` gerekir, yoksa yine sonsuza gidilir. Özyinelemeli çağrının olmadığı bir dal lazımdır.

### 4.2 Durma koşulu

**Soru:** Bu dalda neyi kontrol etmeliyiz: x'e mi, n'ye mi bağlı bir kontrol?

**Cevap:** n'ye bağlı bir kontrol. Öğrencilerden "n > 0" gibi öneriler geldi; hoca n'nin 1 olup olmadığının sorulabileceğini söyledi. $x^1 = x$ olduğundan bu dalda `T = x` yazılır.

Doğru akış diyagramı (ekrandan, 00:55:00):

```text
us(n, x)  ->  T
  n == 1 ?
    T:  T = x
    F:  T = x * us(n-1, x)
return
```

### 4.3 Negatif taban ve negatif üs

Tahtada üç çağrı denendi (ekrandan, 00:55:00):

- `us(2, -4)`, yani $(-4)^2$: n pozitif olduğu için doğru hesaplanır, sonuç 16.
- `us(4, -2)`, yani $(-2)^4$: hesaplamada bir fark yoktur, doğru hesaplanır, sonuç 16.
- `us(-2, 4)`, yani $4^{-2}$: doğru hesaplanmaz.

Son durumda kontrol n'ye bağlıdır ve `n == 1` diye sorulur. Program n'nin pozitif değerleri için çalışır. n negatif olduğunda `n == 1` koşuluna hiç girilmez ve sürekli aşağı gidilir: $4^{-2}$, $4^{-3}$'ü; $4^{-3}$, $4^{-4}$'ü çağırır ve sonsuza kadar gider.

## 5. Ne yaptığını bulma soruları

Aradan sonra hoca akış diyagramlarını verip "bu fonksiyon ne yapar?" diye sordu. Yöntem, verilen örnek üzerinden fonksiyonu satır satır işletmektir.

### 5.1 İki sayıyı toplayan fonksiyon

Akış diyagramı (ekrandan, 01:05:00):

```text
f(a, b)  ->  T
  b == 0 ?
    T:  T = a
    F:  T = f(a+1, b-1)
return
```

Ana programda `K = f(5, 4)` çağrılırsa K'ya ne atanır?

Çağrılar: `f(5, 4)` → `f(6, 3)` → `f(7, 2)` → `f(8, 1)` → `f(9, 0)`. b sıfır olunca `T = a = 9` döner ve bu değer olduğu gibi yukarı iletilir. Bir öğrenci 9 dedi: b sıfır olana kadar a artırılır, sonra a'nın son değeri T'ye atanır.

Fonksiyon a ile b'yi birer birer **toplar**; $a + b$ hesaplar. Bu yalnız b'nin sıfırdan büyük (sıfır dahil) değerleri için geçerlidir; b = -1 verilirse sonsuza gider. b = 10 ise 10, b = 20 ise 20 özyinelemeli çağrı yapılır.

### 5.2 Dizi elemanlarını toplayan fonksiyon

Akış diyagramı (ekrandan, 01:10:00):

```text
f(dizi, b)  ->  T
  b == 1 ?
    T:  T = dizi(b)
    F:  T = dizi(b) + f(dizi, b-1)
return
```

Örnek çağrı: `K = f([1, 5, 9, 6], 4)`. Öğrencilere üç dakika düşünme süresi verildi.

Öğrencilerden iki cevap geldi: "dizinin elemanlarını toplar" ve "dizinin birinciden b'inci elemanına kadar olanları toplar". Hoca ikincisinin daha doğru olduğunu söyledi. Dizinin bütün elemanlarını toplaması için b yerine dizinin eleman sayısı yazılmalıdır. Daha küçük bir değer, örneğin 3 yazılırsa ilk üç eleman, 2 yazılırsa ilk iki eleman toplanır. 5 yazılırsa dizide olmayan bir elemana erişilmeye çalışıldığı için hata alınır.

İşleyiş: b = 4 ile başlanır, `b == 1` değildir. `T = dizi(4) + f(dizi, 3)` hesaplanır. `f(dizi, 3)` = `dizi(3) + f(dizi, 2)`, sonra `f(dizi, 2)` = `dizi(2) + f(dizi, 1)`. b = 1 olduğunda dizinin ilk elemanı döner. Değerler yukarı doğru toplanarak sonuç verilir. b = 1 dalında `T = dizi(b)` yerine `T = dizi(1)` yazmak da olur, çünkü bu dala yalnız b = 1 iken girilir. Akış diyagramlarında dizi indisleri 1'den başlar.

> **Çözüm (derste verilmedi):** `f([1, 5, 9, 6], 4)` = $6 + 9 + 5 + 1 = 21$ (python ile doğrulandı).

### 5.3 Dizide arama yapan fonksiyon

Akış diyagramı (ekrandan, 01:15:00):

```text
f(dizi, b, x)  ->  T
  b < 1 ?
    T:  T = -1
    F:  dizi(b) == x ?
          T:  T = b
          F:  T = f(dizi, b-1, x)
return
```

Tahtadaki örnek çağrı: `K = f([1, 6, 4, 2], 4, 2)`. Yine üç dakika verildi.

Öğrencilerin vardığı sonuç: fonksiyon x'i dizide arar; varsa yerini (indisini), yoksa -1 döndürür. Arama sondan başa doğrudur: önce `dizi(b)`'ye bakılır, eşleşmezse b bir azaltılarak devam edilir.

**Soru:** b'yi dizi boyutundan küçük alırsam ne olur? Dizi 20 elemanlı, b = 10 verildi.

**Cevap:** Bir öğrenci "10'dan 0'a kadar olan indislerde x'i arar" dedi; hoca bunu "ilk b elemanda arar" diye onayladı.

> **Çözüm (derste verilmedi):** `f([1, 6, 4, 2], 4, 2)` çağrısında ilk bakılan `dizi(4) = 2` aranan değere eşittir, sonuç 4'tür. Aranan değer dizide yoksa (örneğin 7) b sıfıra inince -1 döner (python ile doğrulandı).

## 6. Özyinelemeli fonksiyonların karmaşıklığı

### 6.1 Özyineleme bir şey kazandırıyor mu?

Şimdiye kadarki örnekler (faktöriyel, üs alma, dizi elemanlarını toplama, iki sayıyı toplama) zaten çok daha basit biçimde yapılabiliyordu. Bunları özyinelemeli yazmak temelde bir şey kazandırmıyor gibi görünür. Bunu anlamak için karmaşıklığa bakıldı.

Döngülü algoritmalarda karmaşıklık bulunurken en içteki döngüye ve o döngüden kaç kez geçildiğine bakılıyordu. Özyinelemeli bir fonksiyonun karmaşıklığı ise başka bir yöntemle bulunur.

### 6.2 Faktöriyelin tekrarlama bağıntısı

Faktöriyel fonksiyonu `f(x) = x · f(x-1)` biçimindedir (ekrandan, 01:20:00). Her çağrıda bir işlem (çarpma) ve bir özyinelemeli çağrı vardır:

$$T(n) = 1 + T(n-1)$$

Bu gösterim ağaç biçiminde kurgulanır. $T(n)$ bir tane 1 ile $T(n-1)$'e açılır; $T(n-1)$ de 1 ile $T(n-2)$'ye, o da 1 ile $T(n-3)$'e açılır. En sonunda yalnız 1 kalır ve özyineleme biter; altında başka dallanma olmaz.

Bu, tek yöne doğru büyüyen bir ağaçtır. Her adımda n bir azaldığı için ağacın yüksekliği $h = n$'dir. Her seviyede bir işlem olduğundan toplam işlem sayısı $T(n) = n$'dir; karmaşıklık n mertebesindedir.

Özyinelemesiz faktöriyelin karmaşıklığı da n'dir. Yani karmaşıklık açısından hiçbir şey kazanılmamıştır. Üstelik her adımda fonksiyon çağrıldığı için bellekte tek seferde ilerlemek yerine başka bir yere dallanılır, yığına kayıt basılır ve sonra yığından çekilir. Bu yüzden zaman bile kaybedilir.

Şimdiye kadarki algoritmaların hepsi aynı durumdadır. Dizide eleman ararken elemanlara teker teker bakılır; hem döngülü hem özyinelemeli hali n karmaşıklığındadır. Üs almada da durum aynıdır.

## 7. Hızlı üs alma ve logaritmik karmaşıklık

### 7.1 `us2` fonksiyonu

Özyinelemenin işe yaradığı bir örnek olarak üs almanın ikinci sürümü yazıldı. Fonksiyonun adı `us2(x, n)`'dir ve $x^n$'i bulur. Akış diyagramı (ekrandan, 01:30:00):

```text
us2(x, n)  ->  T
  n == 0 ?
    T:  T = 1
    F:  n mod 2 == 1 ?   (n tek mi?)
          T:  T = x * us2(x, floor(n/2))^2
          F:  T = us2(x, floor(n/2))^2
return
```

n = 0 ise $x^0 = 1$ döner. n tek ise x ile, $\lfloor n/2 \rfloor$ üssünün karesi çarpılır. n çift ise yalnız $\lfloor n/2 \rfloor$ üssünün karesi alınır. Hoca çift dalı önce yanlışlıkla x ile çarpılmış yazdı, sonra düzeltti: çift durumda x ile çarpılmaz. İki dal aslında aynı şeyi yapar; birinde x ile çarpılır, diğerinde çarpılmaz.

### 7.2 Doğruluğunun kontrolü

Tahtadaki örnekler (ekrandan, 01:30:00 ve 01:35:00):

- $x^9$: n = 9 sıfır değildir ve tektir. $9/2 = 4{,}5$, aşağı yuvarlanınca 4. Sonuç $x^9 = x \cdot (x^4)^2$.
- $x^4$: n çifttir. $4/2 = 2$, sonuç $x^4 = (x^2)^2$.
- $x^{13}$: $13/2 = 6{,}5 \to 6$, sonuç $x^{13} = x \cdot (x^6)^2$.
- $x^6$: sonuç $x^6 = (x^3)^2$.

Fonksiyon hem tek hem çift üsler için doğru çalışır.

**Soru:** Özyinelemesiz kısma nasıl giriliyor?

**Cevap:** Bunun için n'nin sıfır olması gerekir. Örneğin n = 1 tektir; 1'i ikiye bölünce 0,5 çıkar, aşağı yuvarlanınca 0 olur ve özyinelemesiz dala girilir.

**Soru:** `T = 1` ise bütün işlem kaybolmuyor mu?

**Cevap:** Hayır. Bu dal, $x^0 = 1$ olduğunu kendisini çağırana gönderir. Program orada bitmez. Faktöriyelde `f(2) = 2 · f(1)` iken `f(1)`'in değeri bulunduğunda bu değer `f(2)`'ye, oradan `f(3)`'e iletilir. Burada da $x^9$, $x^4$'ü; $x^4$, $x^2$'yi; $x^2$, $x^1$'i; $x^1$ de $x^0$'ı çağırır (ekrandan, 01:35:00). $x^0$ işini bitirdiği anda geriye doğru dönülmeye başlanır ve her çağrı bulduğu değeri kendisini çağırana iletir. Yani ana programdan başlanır, özyinelemesiz kısma kadar özyinelemeli çağrılarla ilerlenir, sonra ana fonksiyona kadar çağrıların yapıldığı yerlere geri dönülür.

### 7.3 `us2`'nin karmaşıklığı

Her çağrıda sabit sayıda işlem vardır. Tek dalda iki çarpma (x ile çarpma ve kare alma), çift dalda bir çarpma (kare alma) yapılır. Tek ya da iki çarpma fark etmez; 1 ile gösterilen şey, n ne olursa olsun aynı miktarda yapılan sabit sayıda işlemdir. Bunun yanında bir özyinelemeli çağrı vardır ve bu çağrı $n/2$ ile yapılır:

$$T(n) = 1 + T(n/2)$$

Burada çağrının sonucu bir kez hesaplanıp karesi alınır; aynı fonksiyon ikinci kez çağrılmaz.

Ağaç açıldığında $T(n) \to 1 + T(n/2) \to 1 + 1 + T(n/4) \to 1 + 1 + 1 + T(n/8) \to \dots$ elde edilir ve en sonunda yalnız 1'ler kalır. n her adımda ikiye bölündüğü için yükseklik $h = \log_2 n$'dir. Bir öğrenci de cevabı "logaritma iki tabanında n" diye verdi. Her seviyede bir işlem olduğundan:

$$T(n) = \log_2 n$$

Önceki üs alma sürümünün karmaşıklığı O(n) idi; bu sürüm onu $O(\log_2 n)$'ye düşürür.

$x^{64}$ için karşılaştırma: standart sürümde $x^{64} = x \cdot x^{63}$, $x^{63} = x \cdot x^{62}$ diye 64 adım sürer. Yeni sürümde $x^{64}$, $x^{32}$'yi; o $x^{16}$'yı, sonra $x^8$, $x^4$, $x^2$, $x^1$ ve en sonda $x^0$ çağrılır. Derinlik 64 yerine yalnız 6 olur. Hoca bunu doğrusal bir yapıdan logaritmik bir yapıya geçiş olarak niteledi.

> **Ders sonrası not:** $x^{64}$ için çağrı zinciri 64, 32, 16, 8, 4, 2, 1, 0 üslerinden oluşur; yani toplam 8 çağrı yapılır. Hocanın söylediği 6, n'nin kaç kez yarıya indirildiğini ($\log_2 64 = 6$) gösterir; iki ifade aynı mertebededir (python ile sayıldı).

### 7.4 Aynı sonuç, farklı karmaşıklık: iki çağrılı yazım

Hoca, x ile çarpılıp çarpılmamasının karmaşıklık açısından fark yaratmadığını tekrarladı; sonra tek dalı şöyle de yazabileceğini gösterdi (ekrandan, 01:45:00):

$$T = x \cdot us2(x, \lfloor n/2 \rfloor) \cdot us2(x, \lfloor n/2 \rfloor)$$

Bu ikisi sonuç olarak eşittir; ikisi de aynı değeri verir. Ama burada bir değil iki ayrı çağrı vardır ve karmaşıklık değişir. Her seviyede iki kez $T(n/2)$ çağrılır:

$$T(n) = 1 + 2\,T(n/2)$$

Ağaç açıldığında kökte bir işlem ve iki tane $T(n/2)$, sonra iki tane 1 ve dört tane $T(n/4)$, sonra sekiz tane $T(n/8)$ gelir (ekrandan, 01:45:00). Seviye sayısı yine $\log_2 n$'dir, çünkü her seviyede n yine ikiye bölünür. Bir öğrenci yüksekliği "logaritma iki tabanında n" diye doğru söyledi. Fark, her seviyedeki işlem sayısıdır: birinci seviyede 1, ikincide 2, üçüncüde 4, sonra 8, 16, … ve son seviyede $2^{\log_2 n}$ işlem vardır. i'inci seviyede $2^i$ işlem bulunur:

$$T(n) = \sum_{i=0}^{\log_2 n} 2^i = \frac{2^{\log_2 n + 1} - 1}{2 - 1} = 2 \cdot 2^{\log_2 n} - 1 = 2n - 1$$

(ekrandan, 01:45:00)

Bu toplamın hesabı daha önceki derslerde yapılmıştı. Sonuç n mertebesindedir; yani bu yazımın karmaşıklığı O(n)'dir.

> **Ders sonrası not:** Hoca tahtaya önce üssü $\log_2 n - 1$ olarak yazdı, sonra "artı bir" diye düzeltti. Doğru geometrik toplam $\sum_{i=0}^{k} 2^i = 2^{k+1} - 1$'dir; $k = \log_2 n$ için $2n - 1$ çıkar (n = 64 için 127, python ile doğrulandı).

> **Hocanın vurgusu:** Kodu şöyle ya da böyle yazmak arasında karmaşıklık açısından çok büyük fark vardır. Birinde fonksiyon bir kez çağrılıp sonucunun karesi alınır ($O(\log n)$), diğerinde aynı şey iki kez çağrılır (O(n)). Kod yazarken çok fark yokmuş gibi görünebilir ama özyinelemeli fonksiyonların yapısından dolayı fark büyüktür.

Böylece derste ilk kez karmaşıklık açısından işe yarayan bir özyinelemeli fonksiyon elde edildi; ama yalnız bir kez çağrılan biçimde yazılırsa.

> **Ek bilgi (derste anlatılmadı):** Derste fonksiyonlar akış diyagramıyla yazıldı. Aşağıdaki C karşılığı ajan tarafından yazıldı, `gcc -Wall` ile derlendi ve çalıştırıldı; çıktısı `5! = 120`, `2^9 = 512`, `3^13 = 1594323` oldu. `us2` içinde özyinelemeli çağrının sonucu bir değişkende tutulup iki kez kullanıldığı için çağrı yalnız bir kez yapılır.

```c
#include <stdio.h>

int faktoriyel(int n) {
    if (n == 1)
        return 1;
    return n * faktoriyel(n - 1);
}

long long us2(long long x, int n) {
    long long y;
    if (n == 0)
        return 1;
    y = us2(x, n / 2);          /* tek bir özyinelemeli çağrı */
    if (n % 2 == 1)
        return x * y * y;
    return y * y;
}

int main(void) {
    printf("5! = %d\n", faktoriyel(5));
    printf("2^9 = %lld\n", us2(2, 9));
    printf("3^13 = %lld\n", us2(3, 13));
    return 0;
}
```

## 8. Recursion tree ile merge sort ve quick sort

### 8.1 Recursion tree

Yukarıda yapılan ağaç çizimine **recursion tree** denir. Recursion tree, özyinelemeli fonksiyonların karmaşıklık analizinde kullanılan oldukça güçlü bir araçtır. Hoca, sınavdan sonraki derslerde özyinelemeli algoritmaların analizinin bu araçla yapılacağını söyledi.

### 8.2 $T(n) = 2T(n/2) + n$

Merge sort ve quick sort algoritmalarının karmaşıklığı şöyle verilebilir (ekrandan, 01:50:00):

$$T(n) = 2\,T(n/2) + n$$

Daha önceki bağıntılarda ($T(n) = 1 + T(n/2)$, $T(n) = 1 + T(n-1)$) sabit terim 1 idi; burada n'dir. Bu bağıntı, $T(n)$'nin bir tane n işlemlik parça ile iki tane $T(n/2)$'lik parçadan oluştuğunu söyler. Bağıntı özyinelemeli biçimde verilmiştir: $T(n)$ yine $T$ cinsinden yazılmıştır. Amaç, recursion tree kullanarak $T(n)$'yi $T$'den bağımsız yazmaktır.

Ağaç adım adım açılır (ekrandan, 01:50:00):

```text
Adım 1:            n
                 /   \
            T(n/2)   T(n/2)

Adım 2:            n
                 /   \
              n/2     n/2
             /  \    /   \
        T(n/4) T(n/4) T(n/4) T(n/4)

Adım 3:  n  |  n/2  n/2  |  n/4 x 4  |  T(n/8) x 8  ...
```

Ağacın yüksekliği $\log_2 n$'dir, çünkü her seviyede n ikiye bölünür ve ikiye bölüne bölüne 1'e $\log_2 n$ adımda ulaşılır. Her seviyedeki işlem sayısı:

- Birinci seviye: n.
- İkinci seviye: $n/2 + n/2 = n$.
- Üçüncü seviye: $4 \cdot n/4 = n$.
- Dördüncü seviye: yine n.

Her seviyede n işlem ve $\log_2 n$ seviye olduğundan:

$$T(n) = n \log_2 n$$

(ekrandan, 01:55:00)

Bu, merge sort ve quick sort için bilinen karmaşıklıktır.

Hocaya göre bütün iş, $T(n)$'nin hangi parçalara karşılık geldiğini kurmaktır. Sonra ağaç adım adım açılır; özyinelemeli verilmiş karmaşıklık özyinelemesiz hale getirilir. Ara adımlar hâlâ özyinelemelidir; son dallar 1'lere ulaştığında ağacın yüksekliği ve her seviyedeki işlem sayısı bulunur, böylece ağaçtaki toplam işlem sayısı hesaplanır.

### 8.3 $T(n) = 3T(n/3) + n$

Başka bir örnek olarak şu bağıntı verildi (ekrandan, 01:55:00):

$$T(n) = 3\,T(n/3) + n$$

Kök n işlemlik parçadır ve üç tane $T(n/3)$'e ayrılır. Sonraki adımda üç tane $n/3$ ve onların altında $T(n/9)$'lar oluşur. Bir öğrenci ağacın yüksekliğini doğru olarak $\log_3 n$ diye söyledi. Her seviyedeki işlemler toplandığında yine n eder; bu yüzden:

$$T(n) = n \log_3 n$$

Hoca, daha sonra algoritma derslerinde farklı yöntemlerin de görülebileceğini ama kendisine göre en sağlam yöntemin recursion tree olduğunu söyledi.

> **Ek bilgi (derste anlatılmadı):** $\log_3 n = \log_2 n / \log_2 3$ olduğundan $n \log_3 n$ ile $n \log_2 n$ yalnız sabit bir çarpanla ayrılır; büyük O gösteriminde ikisi de $O(n \log n)$ olarak yazılır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:40:00; derste sözlü, 00:43:46): Düzeltilmiş faktöriyel fonksiyonunda (`N == 1` ise `T = 1`, değilse `T = N * f(N-1)`) `f(-3)` çağrılırsa ne olur?

> **Çözüm:** `-3 ≠ 1` olduğundan `f(-4)`, sonra `f(-5)`, … çağrılır; durma koşuluna hiç ulaşılmaz ve sonsuza gidilir (stack overflow). Negatif girişler kontrol edilmeli ya da fonksiyonun yalnız pozitif değerler için tanımlı olduğu belirtilmelidir.

**Soru 2** (ekrandan, 00:55:00): `us(n, x)` fonksiyonu (`n == 1` ise `T = x`, değilse `T = x * us(n-1, x)`) `us(2, -4)`, `us(4, -2)` ve `us(-2, 4)` çağrılarını doğru hesaplar mı?

> **Çözüm:** $(-4)^2 = 16$ ve $(-2)^4 = 16$ doğru hesaplanır. $4^{-2}$ hesaplanamaz: n her çağrıda azalır, `n == 1` koşuluna hiç ulaşılmaz, sonsuza gidilir.

**Soru 3** (ekrandan, 01:05:00): Aşağıdaki fonksiyon ne yapar? `K = f(5, 4)` çağrısında K'ya ne atanır?

```text
f(a, b)  ->  T
  b == 0 ?  T: T = a    F: T = f(a+1, b-1)
return
```

> **Çözüm:** `f(5,4) → f(6,3) → f(7,2) → f(8,1) → f(9,0)` = 9. Fonksiyon b ≥ 0 için $a + b$ hesaplar ve b kez özyinelemeli çağrı yapar.

**Soru 4** (ekrandan, 01:10:00): Aşağıdaki fonksiyon ne yapar? `K = f([1, 5, 9, 6], 4)` çağrısını satır satır izleyin.

```text
f(dizi, b)  ->  T
  b == 1 ?  T: T = dizi(b)    F: T = dizi(b) + f(dizi, b-1)
return
```

> **Çözüm:** Dizinin ilk b elemanını toplar (derste verilen cevap). b dizi boyundan büyükse olmayan elemana erişildiği için hata oluşur.

> **Çözüm (derste verilmedi):** `f([1, 5, 9, 6], 4)` = $6 + 9 + 5 + 1 = 21$.

**Soru 5** (ekrandan, 01:15:00): Aşağıdaki fonksiyon ne yapar? `K = f([1, 6, 4, 2], 4, 2)`. Dizi 20 elemanlı ve b = 10 verilirse ne olur?

```text
f(dizi, b, x)  ->  T
  b < 1 ?  T: T = -1
           F: dizi(b) == x ?  T: T = b    F: T = f(dizi, b-1, x)
return
```

> **Çözüm:** x'i dizide sondan başa doğru arar; bulursa yerini, bulamazsa -1 döndürür. b dizi boyundan küçükse yalnız ilk b elemanda arar (derste verilen cevap).

> **Çözüm (derste verilmedi):** `f([1, 6, 4, 2], 4, 2)` çağrısında `dizi(4) = 2` olduğundan sonuç 4'tür.

**Soru 6** (derste sözlü, 01:37:28; ekrandan, 01:45:00): `us2` fonksiyonunda $T(n) = 1 + T(n/2)$ bağıntısının recursion tree'sinin yüksekliği nedir, karmaşıklık nedir? Tek dal `T = x · us2(x, ⌊n/2⌋) · us2(x, ⌊n/2⌋)` biçiminde yazılırsa ne değişir?

> **Çözüm:** Yükseklik $\log_2 n$, her seviyede 1 işlem: $O(\log_2 n)$. İki çağrılı yazımda $T(n) = 1 + 2T(n/2)$; yükseklik yine $\log_2 n$ ama seviyelerde $1, 2, 4, \dots$ işlem vardır: $\sum_{i=0}^{\log_2 n} 2^i = 2n - 1$, yani O(n).

**Soru 7** (ekrandan, 01:55:00): Merge sort ve quick sort için verilen $T(n) = 2T(n/2) + n$ ile $T(n) = 3T(n/3) + n$ bağıntılarını recursion tree ile çözün.

> **Çözüm:** İlkinde yükseklik $\log_2 n$, her seviyede n işlem: $T(n) = n \log_2 n$. İkincisinde yükseklik $\log_3 n$, her seviyede n işlem: $T(n) = n \log_3 n$.

## Dersin Toparlaması

Bu derste kendini çağıran (özyinelemeli) fonksiyonlar tanıtıldı. Bir fonksiyon çağrısında programın durumunun yığına basılıp dönüşte geri çekildiği görüldü. Durma koşulu olmayan ya da parametresi değişmeyen özyinelemeli fonksiyonların yığını doldurup stack overflow hatasına yol açtığı faktöriyel örneğiyle gösterildi. Faktöriyel, üs alma, iki sayıyı toplama, dizi elemanlarını toplama ve dizide arama akış diyagramlarıyla yazıldı; negatif girişlerde neden sonsuza gidildiği tartışıldı.

İkinci bölümde özyinelemeli fonksiyonların karmaşıklığı recursion tree ile incelendi. Basit örneklerde özyinelemenin karmaşıklıkta kazanç sağlamadığı ($T(n) = 1 + T(n-1)$ → n), hızlı üs almada ise karmaşıklığı $O(\log n)$'ye düşürdüğü görüldü. Aynı çağrıyı iki kez yazmanın karmaşıklığı yeniden O(n)'ye çıkardığı vurgulandı. Son olarak merge sort ve quick sort bağıntısı $T(n) = 2T(n/2) + n$'nin $n \log_2 n$ verdiği gösterildi. Hoca, sınavdan sonraki derslerde özyinelemeli algoritmaların analizine recursion tree ile devam edileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
