# Ders 2 Genişletilmiş Notu: Python ve NumPy'a Giriş, Matplotlib ile Görüntü Okuma ve Görüntü Türleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Planı ve Jupyter Notebook
- 2. Python'un Temel Veri Tipleri
- 3. Kaplar: Liste, Sözlük ve Küme
- 4. Fonksiyon ve Sınıf Tanımlama
- 5. NumPy Dizileri ve Dilimleme
- 6. Veri Tipleri ve Dizi Matematiği
- 7. Yayma (Broadcasting)
- 8. Matplotlib ve scikit-image ile Görüntü Okuma ve Çizim
- 9. Görüntü Türleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Planı ve Jupyter Notebook

Bu haftanın iki başlığı vardı: Python'a ve NumPy kütüphanesine hızlı bir giriş (tutorial) ve görüntü formatları. Görüntü formatlarını tam anlatmak için hoca çizim yapabileceği bir tablete ihtiyaç duyduğundan bu kısım kavramsal düzeyde kaldı; ayrıntılı anlatım, özellikle indeksli renkli görüntü yapısı, sonraki derse bırakıldı.

Anlatım hocanın "Numpy Giris" adlı Jupyter defteri üzerinden yapıldı (ekrandan, 00:10:00). Hoca "Hello World" düzeyinden başlayıp hızlı ilerleyeceğini söyledi. Python'un önemli bir özelliği MATLAB'a benzer bir yapıda olmasıdır; MATLAB kullanmış olanlar bu platformu da çabuk kavrar.

Jupyter Notebook'u hiç kullanmamış olanlar için hoca kısa bir açıklama yaptı. Defterdeki her bloğa (hücre) yazılan kod parçası bir yorumlayıcıdaki gibi ayrı ayrı çalıştırılabilir. Bir hücreyi çalıştırmak için hücre içindeyken Ctrl+Enter'a basmak yeterlidir. Hem anlatım metnini hem kod satırlarını bir arada gösterebildiği için avantajlıdır ve hoca hiç kullanmamış olanlara tavsiye etti. Daha önce çalıştırılmış hücrelerin çıktıları defterde saklandığından hoca çoğu hücreyi yeniden çalıştırmadan çıktılarını gösterdi.

## 2. Python'un Temel Veri Tipleri

### 2.1 Sayılar

İlk hücrede `x = 3` atandı ve yazdırıldı. İkinci hücrede değişken üzerinde işlemler yapıldı (ekrandan, 00:10:00):

```python
x = 3
print(x)        # 3

print(x + 2)    # 5
print(x ** 2)   # 9
x += 3
print(x)        # 6
```

Hoca burada bir noktaya dikkat çekti: `print(x + 2)` ve `print(x ** 2)` değişkene atama yapmaz, yalnız sonucu ekrana yazar; yani `x` hâlâ 3'tür ve karesi 9 çıkar. `x += 3` ise `x`'i 3 artırır, bu yüzden son çıktı 6'dır.

Python'da C'deki gibi bir değişkeni `int` ya da `float` diye bildirmek gerekmez. Yorumlayıcı atanan sayıya bakarak tipini kendisi belirler:

```python
y = 3.7
print(type(y))              # <class 'float'>
print((y), (y*2), (y**2))   # 3.7 7.4 13.690000000000001
```

`type(y)` değişkenin float olduğunu gösterir. Karesi `13.690000000000001` olarak görünür (ekrandan, 00:10:00).

> **Ek bilgi (derste anlatılmadı):** Son basamaktaki küçük sapma, 3.7 sayısının ikilik tabanda tam temsil edilememesinden kaynaklanır. Kayan nokta sayılarında bu tür yuvarlama farkları normaldir; karşılaştırmalarda doğrudan eşitlik yerine küçük bir tolerans kullanılır.

### 2.2 Boolean Değerler

Tam sayı ve float dışında string ve Boolean tipleri de vardır. Boolean değişkenler arasında AND, OR, NOT gibi mantık işlemleri yapılır. C'de bunlar için `&&`, `||` gibi semboller kullanılıyordu; Python'da ise işlemler doğrudan `and`, `or`, `not` kelimeleriyle yazılır (ekrandan, 00:10:00). Örnekte `t = True`, `f = False` tanımlandı; `t and f` sonucunun `False` olduğu, `type(t)` ile tipin bool olduğu ve `or`, `not` örnekleri gösterildi.

### 2.3 Karakter Dizileri (String)

Python'da string işlemleri için çok fazla hazır destek vardır. `hello = 'hello'` için `type(hello)` string tipini, `len(hello)` uzunluğu (5) verir. İkinci bir string ile birleştirme şöyle yapıldı (ekrandan, 00:15:00):

```python
w = 'world'
h = hello + ' ' + w
print(h)                          # hello world
```

Ardından `s = 'merhaba'` üzerinde hazır metotlar gösterildi:

```python
s = 'merhaba'
print(s.capitalize())             # Merhaba
print(s.center(11))               # '  merhaba  ' (11 karakterlik alanda ortalanmış)
print(s.replace('h', 'aaaah'))    # meraaaahaba
print('     merhaba   '.strip())  # baştaki ve sondaki boşluklar silinir
```

`capitalize` ilk harfi büyük yapar, `center(11)` metni 11 karakterlik bir alanın ortasına yerleştirir, `replace` belirli bir karakteri ya da diziyi başka bir diziyle değiştirir. Hoca önce örneğin "hello world" üzerinde olduğunu söyledi, sonra düzeltti: değişiklik `merhaba` değişkeninin `h` harfine uygulanıyordu. `replace` hücresi başta çalıştırılmamıştı, hoca derste çalıştırdı. Sonuçlar python ile doğrulandı.

## 3. Kaplar: Liste, Sözlük ve Küme

Python'da birkaç yerleşik kap (container) tipi vardır: listeler, sözlükler, kümeler ve demetler (tuple) (ekrandan, 00:15:00). Hoca liste, sözlük ve kümeyi sırayla anlattı.

### 3.1 Liste

Liste, dizinin (array) Python'daki karşılığıdır. Defterdeki tanım şöyledir: "list is the Python equivalent of an array, but is resizable and can contain elements of different types". Yani diziden farkı iki noktadadır: uzunluğu değiştirilebilir ve içine farklı tipte değerler konabilir.

Örnekte `xs = [3, 1, 2]` tanımlandı. İndeks sıfırdan başladığı için `xs[2]` üçüncü gözdeki değeri (2) verir. `-1` indeksi listenin son elemanını gösterir; listenin uzunluğu bilinmiyorsa, hatırlanmıyorsa ya da değişken uzunluktaysa son elemana erişmek için `xs[-1]` yazmak yeterlidir.

Liste tümüyle sayılardan oluşuyor gibi görünse de içine string konabilir: son elemana bir string atanabilir. Boyutun değiştirilebilmesi `append` ile sağlanır; `xs.append(...)` listeye yeni bir eleman (örnekte bir string) ekler. `pop` ise son elemanı listeden çıkarır ve döndürür; örnekte az önce eklenen `bar` stringi `x = xs.pop()` ile çıkarıldı ve liste eski haline döndü. Ekranda `bar [3, 1, 'yeni']` çıktısı görülüyor (ekrandan, 00:20:00).

### 3.2 range ve Dilimleme

`range` yerleşik bir fonksiyondur ve bir tam sayı dizisi üretir. Yalnız son değer verildiğinde sıfırdan başlar ve o değere kadar (o değer hariç) gider; `range(5)` 0'dan 4'e kadar sayıları üretir.

Bir dizinin belli bir bölümünü çıkarmaya dilimleme (slicing) denir. Defterdeki hücre şöyledir (ekrandan, 00:20:00):

```python
nums = list(range(5))  # range is a built-in function that creates a list of integers
print(nums)            # [0, 1, 2, 3, 4]
print(nums[2:4])       # indeks 2'den 4'e (4 hariç): [2, 3]
print(nums[2:])        # indeks 2'den sona: [2, 3, 4]
print(nums[:2])        # baştan indeks 2'ye (2 hariç): [0, 1]
print(nums[:])         # listenin tamamı: [0, 1, 2, 3, 4]
print(nums[:-1])       # dilim indeksleri negatif olabilir: [0, 1, 2, 3]
nums[2:4] = [8, 9]     # dilime yeni bir alt liste ata
print(nums)            # [0, 1, 8, 9, 4]
```

`nums[2:4]` ifadesinde 2 dahil, 4 hariçtir; yani indeksi 2 ve 3 olan elemanlar gelir. Bitiş indeksi her zaman dışarıda (exclusive) kalır. `[:]` en baştan en sona kadar demektir; `-1` son indeksi gösterdiği için `[:-1]` son eleman hariç hepsini verir. Son örnekte 2. ve 3. gözlere 8 ve 9 atandığından 2 ve 3'ün yerine 8 ve 9 yazılır. Hoca dilimlemenin hem dizilerde hem matrislerde yapılabildiğini vurguladı.

### 3.3 Liste Üzerinde Döngüler

Yeni bir liste `animals = ['cat', 'dog', 'monkey']` tanımlandı. Her elemana erişmek için `for x in animals:` döngüsü kullanılır; bu döngü ilk elemandan son elemana kadar bütün değerleri yazdırır. Değerlerle birlikte indeksler de istenirse `enumerate` kullanılır (ekrandan, 00:25:00):

```python
for idx, x in enumerate(animals):
    print('#%d: %s' % (idx + 1, x))
# #1: cat
# #2: dog
# #3: monkey
```

Sonra bir listedeki sayıların karelerini başka bir listeye yazma örneği geldi. Önce boş bir `squares` listesi hazırlanır, döngüde her elemanın karesi alınıp `append` ile eklenir:

```python
nums = [0, 1, 2, 3, 4]
squares = []
for x in nums:
    squares.append(x ** 2)
print(squares)          # [0, 1, 4, 9, 16]
```

Aynı işlem liste üreteciyle (list comprehension) tek satırda yapılabilir. Yalnız çift sayıların karelerini almak için sona bir koşul eklenir: `x`'in 2'ye bölümünden kalan sıfırsa karesi alınır (ekrandan, 00:25:00):

```python
kareler = [x ** 2 for x in nums]
print(kareler)          # [0, 1, 4, 9, 16]
kareler_cift = [x ** 2 for x in nums if x % 2 == 0]
print(kareler_cift)     # [0, 4, 16] (ara adım eklendi: çıktı karede görünmüyor, python ile hesaplandı)
```

### 3.4 Sözlük (Dictionary)

Sözlük, verileri anahtar-değer (key-value) çiftleri halinde tutar; hoca bunu Java'daki map yapısına benzetti. Örnekte `'cat'` bir anahtar, `'cute'` onun değeridir. Sözlükle yapılan işlemler şunlardır:

- `d['cat']` anahtara karşılık gelen değeri verir.
- `'cat' in d` anahtarın sözlükte olup olmadığını sorgular; varsa `True`, yoksa `False` döner.
- `d['fish'] = 'wet'` sözlüğe yeni bir anahtar-değer çifti ekler.
- `del d['cat']` anahtarı verilen çifti sözlükten siler.

Anahtar ve değerin ikisinin de string olması gerekmez. Anahtarlar üzerinde kolayca döngü kurulabilir (ekrandan, 00:30:00):

```python
d = {'person': 2, 'cat': 4, 'spider': 8}
for x in d:
    legs = d[x]
    print('A %s has %d legs' % (x, legs))
# A person has 2 legs
# A cat has 4 legs
# A spider has 8 legs
```

Burada değerler biçimli (formatlı) yazdırılarak "insan iki ayaklıdır, kedi dört ayaklıdır" türünden cümleler kuruldu. Bu bölümün altına konmuş dilimleme hücrelerinin (`sayilar[2:]`, `sayilar[:4]`, `sayilar[2:4] = [8, 9]`) sözlükle ilgisi yoktu; hoca bunları yanlışlıkla yukarıdan kopyaladığını söyledi.

### 3.5 Küme (Set)

Küme, sırasız (unordered) ve birbirinden farklı (distinct) elemanlar topluluğudur. Küme süslü parantezle yazılır; örnekte `animals = {'cat', 'dog'}` tanımlandı. Bir elemanın kümede olup olmadığına bakılabilir, kümeye yeni eleman eklenebilir ve `len` ile eleman sayısı alınabilir.

## 4. Fonksiyon ve Sınıf Tanımlama

Python'da fonksiyon `def` anahtar kelimesiyle yazılır: önce fonksiyonun adı, sonra giriş parametresi, içeride de işlem gelir. Örnek fonksiyon sayının işaretini döndürür:

```python
def sign(x):
    if x > 0:
        return 'positive'
    elif x < 0:
        return 'negative'
    else:
        return 'zero'
```

Fonksiyon daha sonra bir `x` değişkeniyle çağrılıp sonuç ekrana yazdırıldı.

Sınıf örneği `Greeter` sınıfıydı. Sınıfta bir yapıcı (constructor) ve örnek metotları (instance method) tanımlanır; `loud` parametresi `True` olduğunda selamlama nesnedeki adı büyük harfle yazar.

## 5. NumPy Dizileri ve Dilimleme

### 5.1 NumPy Nedir?

NumPy, Python'da bilimsel hesaplama (scientific computation) için hazırlanmış temel (core) bir kütüphanedir. Diziler ve matrisler üzerinde işlem yapmayı çok kolaylaştırır. Hoca, avantajlarından yararlanmaya dikkat edilirse ve verimli kullanılırsa daha hızlı çalışan programlar yazılabileceğini belirtti.

### 5.2 Tek Boyutlu Dizi

NumPy dizisi bir değerler ızgarasıdır (grid of values). Kütüphane en başta `import numpy as np` ile alınır (ekrandan, 00:35:00):

```python
import numpy as np
a = np.array([1, 2, 3, 4])
print(type(a))              # <class 'numpy.ndarray'>
print(a.shape)              # (4,)
print(a[0], a[1], a[2])     # 1 2 3
a[3] = 15
print(a)                    # [ 1  2  3 15]
```

`type(a)` bunun bir `numpy.ndarray` (N boyutlu dizi) olduğunu söyler. Şekli `(4,)`, yani uzunluğu dört olan bir dizidir. Elemanlara indeksle erişilir ve yeni değer atanabilir.

> **Ders sonrası not:** Hoca `a[3] = 15` atamasında dizinin uzunluğunun değiştirilip genişletilebildiğini söyledi; doğrusu, NumPy dizilerinin boyutu sabittir ve bu atama yalnız var olan dördüncü elemanı 4'ten 15'e değiştirir. Ekrandaki çıktı da dört elemanlı `[ 1  2  3 15]` dizisidir (ekrandan, 00:35:00).

### 5.3 Çift Köşeli Parantez: İki Boyutlu Dizi

Sonraki örnekte yine bir dizi tanımlandı, ama bu kez değerler iki köşeli parantez içinde yazıldı (ekrandan, 00:35:00):

```python
a = np.array([[1, 2, 3, 4]])
print(type(a))
print(a.shape)                       # (1, 4)
print(a[0, 0], a[0, 1], a[0, 2])
a[0, 3] = 15
```

Bu durumda dizi artık tek boyutlu değil, iki boyutlu algılanır; şekli bir satır dört sütundan oluşan `(1, 4)` matristir. Hoca bu yapısal farkın önemli olduğunu vurguladı: ilk örnekte şekil `(4,)` idi, burada çift köşeli parantez yüzünden bir matris vardır. Matrisin bir elemanına erişmek için satır ve sütun numarası olmak üzere iki indeks yazmak gerekir.

Ardından iki satır üç sütunlu, yani `(2, 3)` şekilli iki boyutlu (rank 2) bir dizi oluşturuldu.

### 5.4 Hazır Dizi Oluşturucular

NumPy belirli görevleri olan pek çok hazır dizi oluşturma fonksiyonu sunar:

- `np.zeros((2, 2))`: 2×2 boyutunda, içi sıfırlarla dolu matris.
- `np.ones(...)`: 2×2'lik, içi birlerle dolu matris.
- `np.eye(4)`: 4×4'lük, ana köşegeni bir olan birim matris.
- `np.full((3, 3), 5)`: bütün gözlerinde aynı sabit sayı (5) bulunan 3×3'lük matris.

### 5.5 Matrislerde Dilimleme ve Görünüm (View)

Python listelerindeki dilimleme NumPy dizilerinde ve matrislerde de kullanılır. Dilimleme çok pratiktir: döngü kullanmadan bir matrisin belli bir bölümünü çıkarmayı sağlar. Çok boyutlu dizilerde her boyut için ayrı bir dilim belirtilir (ekrandan, 00:40:00):

```python
a = np.array([[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12]])
b = a[:2, 1:3]     # ilk 2 satır, 1. ve 2. sütunlar
print(b)
# [[2 3]
#  [6 7]]
```

3 satır 4 sütunlu matristen ilk iki satır ile 1. ve 2. sütunların kesişimi `b` matrisine çıkarılır. Hoca gösterimde de iki köşeli parantez içinde iki satırın yer aldığına dikkat çekti.

Hocanın "çok güzel bir kullanım" dediği örnek şudur: bir dizinin dilimi aynı verinin bir görünümüdür (view), bu yüzden dilimi değiştirmek asıl diziyi de değiştirir. Hoca hem `a`'yı hem `b`'yi yazdırarak gösterdi (ekrandan, 00:40:00):

```python
b[0, 0] = 77
print(a)
# [[ 1 77  3  4]
#  [ 5  6  7  8]
#  [ 9 10 11 12]]
```

`b`'nin (0,0) gözü, `a`'nın (0,1) gözüdür; bu yüzden değişiklik `a`'nın ilk satırında görünür.

> **Hocanın vurgusu:** Bir matristen dilimle çıkarılan alt matris üzerinde yapılan değişiklik asıl matrise yansır; bu tür işlemlerde buna dikkat edilmelidir.

> **Ek bilgi (derste anlatılmadı):** Asıl diziyi etkilemeyen bağımsız bir alt matris gerekiyorsa `b = a[:2, 1:3].copy()` yazılarak verinin kopyası alınır.

### 5.6 Satır Çekmenin İki Yolu

Son dilimleme örneğinde `a` matrisinin birinci satırı (indeks 1), bütün sütunlarıyla iki farklı biçimde alındı. `row_r1 = a[1, :]` yazdırıldığında şekli tek boyutlu dizi biçimindedir. Hoca ikinci biçimin, yani `row_r2 = a[1:2, :]` ifadesinin farkını sınıfa sordu. Bir öğrenci matris yapısının korunduğunu söyledi; hoca bunu onayladı: şekil bir satır dört sütundan oluşan `(1, 4)` olarak yazılır. (Ayrıntı için Örnek Sorular bölümüne bakın.)

## 6. Veri Tipleri ve Dizi Matematiği

### 6.1 Veri Tipleri

Python'daki kural burada da geçerlidir: değişkenin tipi ilk atanan değere göre belirlenir. `np.array([1, 2])` için tip 32 bitlik tam sayı (`int32`) olarak gösterildi; değerler `1.0, 2.0` biçiminde yazılınca dizi float kabul edilir. Tip elle belirlenmek istenirse `dtype=np.int64` gibi bir parametreyle 64 bitlik tam sayı olmaya zorlanabilir.

### 6.2 Eleman Bazında İşlemler

Temel matematik fonksiyonları dizilerde eleman bazında (elementwise) çalışır ve hem operatör olarak hem NumPy fonksiyonu olarak kullanılabilir. Örnekte veriler tam sayı yazıldığı halde `dtype` ile float olarak saklandı (ekrandan, 00:45:00):

```python
x = np.array([[1, 2], [3, 4]], dtype=np.float64)
y = np.array([[5, 6], [7, 8]], dtype=np.float64)

print(x + y)            # ya da np.add(x, y)
# [[ 6.  8.]
#  [10. 12.]]
print(x - y)            # ya da np.subtract(x, y)
# [[-4. -4.]
#  [-4. -4.]]
print(x * y)            # ya da np.multiply(x, y)
# [[ 5. 12.]
#  [21. 32.]]
print(x / y)            # ya da np.divide(x, y)
print(np.sqrt(x))       # her elemanın karekökü
```

İki matrisi toplamak zaten karşılıklı elemanları toplamak demektir. Çıkarma, `*` ile çarpma, `/` ile bölme ve `np.sqrt` ile karekök de her eleman için ayrı ayrı yapılır. Bölme ve karekök sonuçları python ile hesaplandı: $x/y$ = `[[0.2, 0.333], [0.429, 0.5]]`, $\sqrt{x}$ = `[[1, 1.414], [1.732, 2]]` (ara adım eklendi).

> **Hocanın vurgusu:** Python'da (NumPy'da) `*` operatörü eleman bazında çarpım yapar; MATLAB'da ise `*` matris çarpımı demektir. Bu fark dikkatle akılda tutulmalıdır.

### 6.3 Matris Çarpımı ve İç Çarpım

NumPy'da matris çarpımı için `dot` kullanılır. Önce iki vektörün iç çarpımı (inner product, dot product) gösterildi: `v.dot(w)` ya da `np.dot(v, w)`. İki vektör arasında iç çarpım elemanların çarpımlarının toplamıdır; matris-vektör ya da matris-matris arasında kullanıldığında ise matris çarpımı yapılır (ekrandan, 00:50:00):

```python
print(v.dot(w))         # 219
print(np.dot(v, w))     # 219
print(x.dot(v))         # [29 67]
print(np.dot(x, v))     # [29 67]
print(x.dot(y))
print(np.dot(x, y))
# [[19 22]
#  [43 50]]
```

<!-- BELİRSİZ: v ve w vektörlerinin tanım satırları karede görünmüyor; çıktılar v = [9, 10], w = [11, 12] ile tutarlıdır. -->

$x\cdot y$ matris çarpımı adım adım şöyledir:

$$
\begin{bmatrix}1&2\\3&4\end{bmatrix}
\begin{bmatrix}5&6\\7&8\end{bmatrix}
=
\begin{bmatrix}1\cdot5+2\cdot7 & 1\cdot6+2\cdot8\\ 3\cdot5+4\cdot7 & 3\cdot6+4\cdot8\end{bmatrix}
=
\begin{bmatrix}19&22\\43&50\end{bmatrix}
$$

Çıktılar ve çarpım python ile doğrulandı. Hoca farkı bir kez daha tekrarladı: MATLAB'da `*` doğrudan matris çarpımında kullanılırken burada matris çarpımı için `dot` kullanmak gerekir.

### 6.4 Toplam ve Eksenler

NumPy dizi hesapları için pek çok kullanışlı fonksiyon sunar; en çok kullanılanlardan biri `sum`'dır (ekrandan, 00:50:00):

```python
x = np.array([[1, 2], [3, 4]])
print(np.sum(x))            # tüm elemanların toplamı: 10
print(np.sum(x, axis=0))    # her sütunun toplamı: [4 6]
print(np.sum(x, axis=1))    # her satırın toplamı: [3 7]
```

`axis=0` sütun boyunca (her sütunun ayrı toplamı), `axis=1` satır boyunca (her satırın ayrı toplamı) işlem yapar. Hoca bu tür kütüphane fonksiyonlarını kullanmanın, aynı işlemi kendi kodunla yazmaya göre çok daha hızlı olduğunu ekledi.

### 6.5 Transpoz

Matrisin transpozu `x.T` ile alınır; `[[1 2] [3 4]]` matrisinin transpozu `[[1 3] [2 4]]` olur. Tek boyutlu (rank 1) bir dizinin transpozunu almak hiçbir şey değiştirmez: `[1 2 3]` dizisi transpozdan sonra da `[1 2 3]` olarak yazılır (ekrandan, 00:55:00). Hoca, matematikte bir satır vektörünün transpozunun sütun vektörü olduğunu, ancak NumPy'da rank 1 dizide bunun bir etkisi olmadığını belirtti.

## 7. Yayma (Broadcasting)

Aradan sonra yayma (broadcasting) konusuna geçildi. Broadcasting, NumPy'ın farklı şekilli dizilerle aritmetik işlem yapmasını sağlayan güçlü bir mekanizmadır. Sık karşılaşılan durumda küçük bir dizi ve büyük bir dizi vardır ve küçük dizi büyük dizi üzerinde birçok kez kullanılmak istenir (ekrandan, 00:55:00).

Hoca bu tür araçları bilmenin önemini vurguladı: bilinmezse gereksiz yere iki üç iç içe döngü açmak gerekir; her döngü matris elemanları üzerinde tek tek işlem yaptığı için kod çok yavaşlar.

Örnek problem: bir matrisin her satırına sabit bir vektör eklemek. Hoca sınıfa matrisin kaç satır kaç sütun olduğunu sordu; cevap dört satır üç sütundu. Eklenecek `v` vektörü üç elemanlıdır, yani matrisin bir satırındaki eleman sayısıyla aynıdır.

### 7.1 Açık Döngüyle

```python
x = np.array([[1, 2, 3], [4, 5, 6], [7, 8, 9], [10, 11, 12]])
v = np.array([1, 0, 1])
y = np.empty_like(x)    # x ile aynı şekilde boş bir matris

for i in range(4):
    y[i, :] = x[i, :] + v
```

`np.empty_like(x)`, `x` ile aynı satır ve sütun sayısında boş bir `y` matrisi oluşturur. Döngü dört kez döner; her adımda `x`'in `i`. satırının bütün sütunları `v` ile toplanıp `y`'nin aynı satırına yazılır (ekrandan, 00:55:00). Hoca bunun çok kötü bir çözüm olmadığını, ama içinde dört kez dönen bir döngü bulunduğunu söyledi; satır dilimi de kullanılmasaydı iki iç içe döngü gerekirdi ki bu en kötüsüdür.

### 7.2 np.tile ile Kopyalayarak

İkinci yolda `v` vektörünün dört kopyası üst üste konur (ekrandan, 01:10:00):

```python
vv = np.tile(v, (4, 1))   # v'nin 4 kopyasını üst üste diz
print(vv)
# [[1 0 1]
#  [1 0 1]
#  [1 0 1]
#  [1 0 1]]
y = x + vv                # x ve vv'yi eleman bazında topla
print(y)
# [[ 2  2  4]
#  [ 5  5  7]
#  [ 8  8 10]
#  [11 11 13]]
```

Burada döngü yoktur ve işlem çok daha verimlidir. Sonuç python ile doğrulandı. Hoca, Python'da hızlı çalışan kod yazmayı hedeflerken bu vektörel programlama özelliğinden yararlanılması gerektiğini vurguladı.

> **Ek bilgi (derste anlatılmadı):** Broadcasting sayesinde kopya oluşturmaya da gerek yoktur: `y = x + v` yazıldığında NumPy `(3,)` şekilli `v`'yi `(4, 3)` şekilli `x`'in her satırına kendiliğinden uygular ve aynı sonucu verir.

## 8. Matplotlib ve scikit-image ile Görüntü Okuma ve Çizim

### 8.1 Kütüphaneler

NumPy dışında çok kullanılan iki kütüphane daha tanıtıldı: Matplotlib çizim yapmak için, scikit-image (skimage) görüntü işleme için kullanılır. Bunların yanında OpenCV gibi başka kütüphaneler de kullanılabilir. Matplotlib'in en önemli fonksiyonu `plot`'tur. Hoca defterdeki sıranın biraz dağınık olduğunu, örneklerin görüntü okumayla başladığını belirtti.

### 8.2 Renkli Görüntü Okuma

Önce Matplotlib ve onun `pyplot` modülü, ardından scikit-image'in giriş-çıkış (`io`) modülü alındı. Bir görüntü dosyası `io.imread` ile bir `image` değişkenine okundu ve `plt.imshow` ile gösterildi (ekrandan, 01:15:00):

```python
print(image.dtype, image.shape)   # uint8 (400, 248, 3)
```

Hoca veri tipine dikkat çekti: her piksel işaretsiz 8 bitlik tam sayı (`uint8`) olarak kaydedilmiştir; işaretsiz 8 bitlik bir değişken 0 ile 255 arasında değer alabilir. Şekil, görüntü matrisinin 400 satır ve 248 sütundan oluştuğunu söyler. Üçüncü boyut (3), her piksel için kırmızı, yeşil ve mavi (R, G, B) renk kanallarını tutmak içindir.

Görüntü ekrana geldiğinde matrisin (0,0) gözü sol üst köşededir. Dikey eksende satır numaraları 400'e, yatay eksende sütun numaraları 248'e kadar gider; bu matris boyutuyla uyumludur. Ekrandaki örnek bir kedi fotoğrafıdır.

Başka bir görüntü okunduğunda tipi yine `uint8` çıktı; hoca şekli ve görüntü matrisindeki en küçük ve en büyük değeri de yazdırdı. En küçük değer 0 (görüntüde siyah var), en büyük değer 255 (beyaz da var) çıktı. Bu minimum ve maksimum değerler bütün renk kanallarındaki değerler üzerinden hesaplanır.

### 8.3 Sinüs ve Kosinüs Çizimi

İki boyutlu görüntülerin yanında tek boyutlu bir eğrinin nasıl çizileceği de gösterildi (ekrandan, 01:20:00):

```python
x = np.arange(0, 3 * np.pi, 0.1)
y_sin = np.sin(x)
y_cos = np.cos(x)

# Plot the points using matplotlib
plt.plot(x, y_sin)
plt.plot(x, y_cos)
plt.xlabel('x axis label')
plt.ylabel('y axis label')
plt.title('Sine and Cosine')
plt.legend(['Sine', 'Cosine'])
plt.show()
```

`np.arange(0, 3*np.pi, 0.1)` sıfırdan $3\pi$'ye kadar 0.1 artımlarla `x` değerleri üretir. `np.sin` ile sinüs hesaplanır ve `plt.plot` yatay eksende `x`'i, dikey eksende sinüs değerlerini çizer. Eğri $2\pi$'de bir tam periyodu tamamlar ve bir yarım periyot daha, $3\pi$'ye kadar uzanır. Kosinüs de aynı `x` üzerinden `np.cos` ile hesaplanıp aynı grafiğe çizildi. Ardından eksen etiketleri, başlık ("Sine and Cosine") ve hangi rengin hangi eğriyi gösterdiğini belirten açıklama (legend) eklendi.

### 8.4 subplot ile Ekranı Bölmek

`subplot` işlemi ekranı parçalara bölüp hangi parçaya ne çizileceğini seçmeyi sağlar. Üç parametresi vardır: birincisi satır sayısı, ikincisi sütun sayısı, üçüncüsü kullanılacak parçanın sırasıdır. `plt.subplot(2, 1, 1)` ekranı iki satır bir sütun olarak planlar ve birincisini (üstteki) seçer; buraya sinüs çizildi. `plt.subplot(2, 1, 2)` ile ikinci parçaya kosinüs çizildi. Böylece aynı pencerede birden fazla çizim bağımsız olarak gösterilebilir.

Bir başka `subplot` örneğinde balon görüntüsü (`balloon.jpg`) okundu. `plt.subplot(1, 2, 1)` ekranı bir satır iki sütuna bölüp birincisini seçer; renkli görüntü sola `imshow` ile çizildi. `plt.subplot(1, 2, 2)` ile sağ tarafa, `rgb2gray` işleminden geçirilerek griye çevrilmiş `image_gray` matrisi çizildi.

Hoca griye çevirmenin üç renk kanalını koruyup korumadığını görmek için hücreye `image_gray`'in veri tipini ve şeklini yazdıran satırlar ekledi. Sonuç (ekrandan, 01:25:00):

```text
float64
(300, 225)
```

Gri seviyeli görüntü üç boyutlu değil, iki boyutlu bir matriste tutulur; renk kanalı boyutu ortadan kalkar. Hoca bunu her pikselin bir baytla ifade edilmesine, renk paletine ihtiyaç olmamasına bağladı.

> **Ders sonrası not:** Hoca gri görüntüde her pikselin bir bayt olduğunu söyledi; ekranda ise `rgb2gray` çıktısının tipi `float64` görünüyor. Büyük olasılıkla `rgb2gray` 0-1 aralığında ondalıklı değerler döndürür ve bellekte piksel başına 8 bayt kullanır. "Piksel başına bir bayt" ifadesi 8 bitlik (`uint8`, 0-255) gri görüntü biçimi için geçerlidir.

## 9. Görüntü Türleri

Ekrandaki kedi görüntüsü gerçek renkli (true color) bir görüntüdür. Gerçek renkli görüntüde her pikseli ifade etmek için 3 bayta ihtiyaç vardır, çünkü renk kanalları kullanılır. Hoca diğer görüntü formatlarını şöyle karşılaştırdı:

| Görüntü türü | Bir piksel için gereken alan | Açıklama |
|---|---|---|
| İkili (binary) | 1 bit | Piksel yalnız iki değer alır |
| Gri seviyeli (grayscale) | 1 bayt | 0-255 arasında bütün gri tonlar |
| Gerçek renkli (true color) | 3 bayt | Her renk kanalı için bir bayt (R, G, B) |

Renkli görüntünün başka biçimleri de vardır; bunlardan biri indeksli renkli görüntüdür (index color image). Hoca bu yapıyı tablet üzerinde çizmeden gösteremeyeceği için sonraki derse bıraktı.

> **Ek bilgi (derste anlatılmadı):** İndeksli renkli görüntüde her piksel doğrudan renk değeri yerine bir renk tablosundaki (colormap, palet) bir satırın indeksini tutar; renkler bu tablodan okunur. Böylece sınırlı sayıda renk içeren görüntüler daha az yer kaplar.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:42:25; kod ekrandan, 00:40:00): `a = np.array([[1,2,3,4],[5,6,7,8],[9,10,11,12]])` için `row_r1 = a[1, :]` ile `row_r2 = a[1:2, :]` arasındaki fark nedir?

> **Çözüm:** Derste bir öğrenci ikinci ifadenin matris yapısını koruduğunu söyledi, hoca onayladı. `a[1, :]` tam sayı indeks kullandığı için o boyutu düşürür ve `(4,)` şekilli tek boyutlu `[5 6 7 8]` dizisini verir. `a[1:2, :]` ise dilim kullandığı için iki boyutu korur ve `(1, 4)` şekilli `[[5 6 7 8]]` matrisini verir. (Şekiller python ile doğrulandı.)

**Soru 2** (derste sözlü, 01:07:08; kod ekrandan, 00:55:00): `x = np.array([[1,2,3],[4,5,6],[7,8,9],[10,11,12]])` matrisi kaç satır kaç sütundan oluşur ve her satırına `v = [1, 0, 1]` vektörü nasıl eklenir?

> **Çözüm:** Derste cevap dört satır üç sütun olarak verildi. `v` üç elemanlıdır, satır uzunluğuyla aynıdır. Ekleme açık döngüyle (`for i in range(4): y[i,:] = x[i,:] + v`) ya da döngüsüz olarak `vv = np.tile(v, (4,1))` ile `y = x + vv` biçiminde yapılır. Sonuç `[[2 2 4] [5 5 7] [8 8 10] [11 11 13]]` olur.

**Soru 3** (ekrandan, 00:40:00): `b = a[:2, 1:3]` ile alınan alt matriste `b[0,0] = 77` yapılırsa `a` nasıl değişir?

> **Çözüm:** Derste gösterildiği gibi dilim bir görünüm olduğundan `a`'nın (0,1) gözü 77 olur: `a = [[1 77 3 4] [5 6 7 8] [9 10 11 12]]`.

## Dersin Toparlaması

Bu derste görüntü işleme uygulamalarına hazırlık olarak Python ve NumPy hızlıca gözden geçirildi. Python'un temel veri tipleri, liste, sözlük ve küme yapıları, dilimleme, fonksiyon ve sınıf tanımlama anlatıldı. NumPy kısmında tek ve iki boyutlu dizilerin farkı, hazır oluşturucular, dilimin bir görünüm olması, eleman bazında işlemler ile `dot` ile yapılan matris çarpımı arasındaki fark, eksen boyunca toplam, transpoz ve döngüsüz hesaplamayı sağlayan broadcasting üzerinde duruldu. Son bölümde Matplotlib ve scikit-image ile görüntü okuma, görüntü matrisinin `uint8` tipi ve `(satır, sütun, kanal)` şekli, sinüs-kosinüs çizimi, `subplot` ile ekranı bölme ve renkli görüntüyü griye çevirme gösterildi; ikili, gri ve gerçek renkli görüntülerin piksel başına kapladığı alan karşılaştırıldı.

Hoca sonraki derste indeksli renkli görüntü yapısını ve parlaklık dönüşümlerini (intensity transformation), yani görüntü üzerinde parlaklık değiştirme işlemlerini anlatacağını söyledi; böylece basit görüntü işleme işlemleriyle görüntü üzerinde işlem yapılabilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
