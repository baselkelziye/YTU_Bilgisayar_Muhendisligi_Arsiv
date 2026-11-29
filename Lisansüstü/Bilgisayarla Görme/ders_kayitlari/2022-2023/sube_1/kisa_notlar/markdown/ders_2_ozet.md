# Ders 2 Çalışma Özeti

## Genel Konular

- Çalışma ortamı: Jupyter Notebook
  - Ders, hocanın "Numpy Giris" adlı Jupyter defteri üzerinden hücre hücre ilerledi (ekrandan, 00:10:00). Her hücredeki kod bir yorumlayıcıdaki gibi ayrı çalıştırılır; Ctrl+Enter hücreyi çalıştırır, çıktı hücrenin altında saklanır.
  - Jupyter'in avantajı anlatım metnini ve kodu aynı belgede bir arada tutabilmesidir. Python'un yapısı MATLAB'a benzediği için MATLAB bilenler hızlı uyum sağlar.
- Python'un temel veri tipleri
  - Değişkenin tipi bildirilmez, atanan değerden çıkarılır: `x = 3` tam sayı, `y = 3.7` ondalıklı sayı (float); `type(y)` ile görülür (ekrandan, 00:10:00).
  - `print(x+2)` ya da `print(x**2)` değişkeni değiştirmez; `x += 3` ise değiştirir. Örnekte çıktılar `5`, `9`, `6` oldu.
  - Boolean değişkenlerde mantık işlemleri C'deki `&&`, `||` gibi semboller yerine `and`, `or`, `not` kelimeleriyle yazılır.
  - Karakter dizisi (string): `len` uzunluğu verir, `+` ile birleştirilir (`hello + ' ' + w` → `hello world`); `capitalize()`, `center(11)`, `replace('h','aaaah')`, `strip()` gibi hazır metotlar vardır (ekrandan, 00:15:00).
- Kaplar (container): liste, sözlük, küme
  - Liste, dizinin Python'daki karşılığıdır; farkı boyutunun değiştirilebilmesi (resizable) ve farklı tipte eleman tutabilmesidir. İndeks 0'dan başlar, `-1` son elemanı verir. `append` ekler, `pop` son elemanı çıkarıp döndürür.
  - `range(5)` 0'dan 4'e tam sayılar üretir. Dilimleme (slicing): `nums[2:4]` → `[2, 3]` (başlangıç dahil, bitiş hariç), `nums[2:]`, `nums[:2]`, `nums[:]`, `nums[:-1]`; dilime yeni alt liste atanabilir: `nums[2:4] = [8, 9]` → `[0, 1, 8, 9, 4]` (ekrandan, 00:20:00).
  - `for x in animals` ile elemanlar, `for idx, x in enumerate(animals)` ile indeks ve eleman birlikte gezilir. Liste üreteci: `[x**2 for x in nums]`, yalnız çiftler için `[x**2 for x in nums if x % 2 == 0]` (ekrandan, 00:25:00).
  - Sözlük (dictionary) anahtar-değer (key-value) çiftlerini tutar, Java'daki map'e benzer. `'cat' in d` anahtar sorgular, `d['fish'] = 'wet'` ekler, `del d['cat']` siler; anahtarlar üzerinde döngü kurulabilir (ekrandan, 00:30:00).
  - Küme (set) sırasız ve tekrarsız elemanlar topluluğudur; süslü parantezle yazılır, üyelik sorgusu, ekleme ve `len` desteklenir.
- Fonksiyon ve sınıf
  - Fonksiyon `def` ile tanımlanır; örnek: sayının pozitif, negatif ya da sıfır olduğunu döndüren `sign` fonksiyonu.
  - Sınıf örneği `Greeter`: yapıcı (constructor) ve örnek metodu (instance method) tanımlanır; `loud=True` olduğunda selam büyük harfle yazılır.
- NumPy dizileri
  - NumPy, Python'da bilimsel hesaplama için temel kütüphanedir; dizi ve matris işlemlerini kolaylaştırır ve hızlandırır.
  - `np.array([1,2,3,4])` tipi `numpy.ndarray`, şekli `(4,)` olan tek boyutlu bir dizidir; `np.array([[1,2,3,4]])` ise çift köşeli parantez yüzünden `(1, 4)` şekilli iki boyutlu bir matristir ve elemanına iki indeksle erişilir (ekrandan, 00:35:00).
  - Hazır oluşturucular: `np.zeros((2,2))`, `np.ones`, `np.eye` (birim matris), `np.full((3,3), 5)` (sabit değerli matris).
  - Dilimleme matrislerde de çalışır: `a[:2, 1:3]` 3×4'lük matristen `[[2 3] [6 7]]` alt matrisini çıkarır. Dilim bir görünümdür (view): `b[0,0] = 77` yapılınca `a` da değişir (ekrandan, 00:40:00).
  - `a[1, :]` tek boyutlu `(4,)` dizi, `a[1:2, :]` ise matris yapısını koruyan `(1, 4)` dizi verir.
- Veri tipleri ve dizi matematiği
  - NumPy tipi ilk değerlerden çıkarır (`[1, 2]` → tam sayı, `[1.0, 2.0]` → float); `dtype=np.int64` gibi bir parametreyle zorlanabilir.
  - `+`, `-`, `*`, `/` ve `np.add`, `np.subtract`, `np.multiply`, `np.divide`, `np.sqrt` eleman bazında (elementwise) çalışır (ekrandan, 00:45:00).
  - Matris çarpımı `x.dot(y)` ya da `np.dot(x, y)` ile yapılır; `[[1,2],[3,4]]` ile `[[5,6],[7,8]]` çarpımı `[[19 22] [43 50]]` olur (ekrandan, 00:50:00).
  - `np.sum(x)` tüm elemanların, `axis=0` her sütunun, `axis=1` her satırın toplamını verir: `10`, `[4 6]`, `[3 7]`. Transpoz `x.T` ile alınır; tek boyutlu (rank 1) dizide transpozun etkisi yoktur.
- Yayma (broadcasting)
  - Farklı şekilli dizilerle aritmetik yapmayı sağlar. Örnek: 4×3'lük `x` matrisinin her satırına `v = [1, 0, 1]` eklemek. Açık döngü (`for i in range(4): y[i,:] = x[i,:] + v`), `np.tile(v, (4,1))` ile dört kopyayı üst üste koyup toplama ve doğrudan yayma yolları vardır; sonuç `[[2 2 4] [5 5 7] [8 8 10] [11 11 13]]` (ekrandan, 00:55:00 ve 01:10:00).
- Matplotlib ve scikit-image
  - Matplotlib çizim, scikit-image görüntü işleme kütüphanesidir; OpenCV gibi alternatifler de kullanılabilir.
  - `io.imread` ile okunan kedi görüntüsü `uint8`, şekli `(400, 248, 3)`: 400 satır, 248 sütun, 3 renk kanalı (R, G, B). `uint8` 0-255 arası değer alır; `plt.imshow` ile gösterilir, matrisin (0,0) gözü sol üst köşededir (ekrandan, 01:15:00).
  - `np.arange(0, 3*np.pi, 0.1)` ile $0$-$3\pi$ aralığında sinüs ve kosinüs çizildi; `xlabel`, `ylabel`, `title`, `legend` eklendi (ekrandan, 01:20:00).
  - `plt.subplot(2,1,1)` ekranı 2 satır 1 sütuna bölüp birincisini seçer; `subplot(1,2,1)` ve `(1,2,2)` ile renkli balon görüntüsü ve `rgb2gray` ile elde edilen gri hali yan yana gösterildi. Gri görüntü iki boyutludur: `(300, 225)` (ekrandan, 01:25:00).
- Görüntü türleri
  - İkili (binary) görüntüde piksel başına 1 bit, gri seviyeli görüntüde 1 bayt (0-255), gerçek renkli (true color) görüntüde 3 bayt gerekir. İndeksli renkli (indexed color) görüntü sonraki derse bırakıldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Python'da `*` eleman bazında çarpımdır
  - MATLAB'da `*` matris çarpımı demektir; NumPy'da matris çarpımı için `dot` kullanılmalıdır. Hoca bu farkı birkaç kez tekrarladı.
- Dilim bir görünümdür
  - Bir matristen dilimle alınan alt matrisi değiştirmek asıl matrisi de değiştirir; bu tür işlemlerde dikkat gerekir.
- Tek ve çift köşeli parantez farkı
  - `[1,2,3,4]` tek boyutlu dizi, `[[1,2,3,4]]` iki boyutlu matris; şekil ve indeksleme buna göre değişir.
- Vektörel programlama hız kazandırır
  - İç içe döngüler yerine NumPy fonksiyonları, dilimleme ve broadcasting kullanmak kodu çok daha hızlı çalıştırır.
- Görüntü veri tipine dikkat
  - Görüntü pikselleri `uint8` olarak tutulur; değer aralığı 0-255'tir.

## Kısa Tekrar Notları

- Python'da tip, atanan değerden çıkarılır; `type()` ile görülür.
- Mantık işlemleri `and`, `or`, `not` ile yazılır.
- Liste: boyutu değişebilir, karışık tip tutabilir; `append`, `pop`; `-1` son eleman.
- Dilimleme `[başlangıç:bitiş]`: başlangıç dahil, bitiş hariç.
- Sözlük anahtar-değer tutar; küme sırasız ve tekrarsızdır.
- `np.array` → `ndarray`; `(4,)` ile `(1, 4)` farklıdır.
- `zeros`, `ones`, `eye`, `full` hazır matris oluşturur.
- NumPy dilimi görünümdür, değişiklik asıl diziye yansır.
- `*` eleman bazında, `dot` matris çarpımı.
- `axis=0` sütun, `axis=1` satır boyunca toplam.
- Broadcasting ve `np.tile` döngüsüz satır toplama sağlar.
- Renkli görüntü `(satır, sütun, 3)`, gri görüntü `(satır, sütun)` şeklindedir.
- Binary 1 bit, gri 1 bayt, true color 3 bayt/piksel.

## Detaylı Açıklamalar

- Python ve Jupyter
  - Ders, ilerideki görüntü işleme uygulamalarına hazırlık olarak hızlı bir Python ve NumPy turuyla geçti. Jupyter defterinde her hücre ayrı çalıştırıldığı ve çıktılar saklandığı için hoca daha önce çalıştırdığı hücreleri tekrar çalıştırmadan çıktılarını gösterdi. Python'da C'deki gibi `int` ya da `float` bildirimi yoktur; `y = 3.7` atanınca tip float olur ve `y*2`, `y**2` çıktıları `7.4` ve `13.690000000000001` olarak göründü (ekrandan, 00:10:00). Son basamaktaki küçük fark, kayan nokta gösteriminin doğal sonucudur.
  - String örneğinde `s = 'merhaba'` için `capitalize()` → `Merhaba`, `center(11)` → iki yanı boşlukla doldurulmuş 11 karakterlik metin, `replace('h','aaaah')` → `h` harfinin yerine `aaaah` konmuş metin elde edilir (ekrandan, 00:15:00).
- Liste, sözlük ve küme
  - Liste örneğinde `xs = [3, 1, 2]` listesinin son elemanına bir string atanabildi, `append` ile yeni eleman eklendi, `pop` ile son eleman çıkarılıp bir değişkene alındı. Dilimleme örneği tamamen karede okunmuştur: `nums = list(range(5))` için `nums[2:4]` → `[2, 3]`, `nums[2:]` → `[2, 3, 4]`, `nums[:2]` → `[0, 1]`, `nums[:]` → `[0, 1, 2, 3, 4]`, `nums[:-1]` → `[0, 1, 2, 3]` ve `nums[2:4] = [8, 9]` sonrası `[0, 1, 8, 9, 4]` (ekrandan, 00:20:00).
  - `enumerate` örneğinde çıktı `#1: cat`, `#2: dog`, `#3: monkey` biçimindedir. Kareler örneğinde boş bir `squares` listesine döngüyle `x**2` eklenerek `[0, 1, 4, 9, 16]` elde edildi; aynı sonuç liste üreteciyle tek satırda yazıldı (ekrandan, 00:25:00).
  - Sözlükte anahtar ve değerin ikisinin de string olması gerekmez: `{'person': 2, 'cat': 4, 'spider': 8}` sözlüğü üzerinde dönülerek `A person has 2 legs` gibi biçimli çıktılar üretildi (ekrandan, 00:30:00).
- NumPy ve dilimleme
  - `a = np.array([[1,2,3,4],[5,6,7,8],[9,10,11,12]])` için `b = a[:2, 1:3]` ilk iki satırın 1. ve 2. sütunlarını alır. `b[0,0] = 77` sonrasında `a` matrisinin ilk satırı `[1 77 3 4]` olur, çünkü `b` ayrı bir kopya değil, aynı verinin görünümüdür (ekrandan, 00:40:00).
  - Hoca derste `a[1, :]` ile `a[1:2, :]` arasındaki farkı sordu: ilki `(4,)` şekilli tek boyutlu dizi, ikincisi `(1, 4)` şekilli matristir.
  - Hoca `a[3] = 15` atamasında dizinin uzunluğunun değişebileceğini söyledi. Ders sonrası not: NumPy dizilerinin boyutu sabittir; `a[3] = 15` yalnız var olan dördüncü elemanı değiştirir, ekrandaki çıktı da `[ 1  2  3 15]` biçimindedir (ekrandan, 00:35:00).
- Dizi matematiği
  - `x = [[1,2],[3,4]]` ve `y = [[5,6],[7,8]]` (`float64`) için eleman bazında toplam `[[6 8] [10 12]]`, fark `[[-4 -4] [-4 -4]]`, çarpım `[[5 12] [21 32]]` olur (ekrandan, 00:45:00). Matris çarpımı `[[19 22] [43 50]]`, vektör iç çarpımı `219`, matris-vektör çarpımı `[29 67]` olarak çıktı (ekrandan, 00:50:00). Değerler python ile doğrulandı.
- Görüntü okuma ve gri dönüşüm
  - Kedi görüntüsü `uint8 (400, 248, 3)`: her piksel için üç kanal tutulur, yani gerçek renkli bir görüntüdür. Görüntünün en küçük ve en büyük piksel değerleri de yazdırılabilir; başka bir örnekte bunlar 0 (siyah) ve 255 (beyaz) çıktı; bu değerler bütün renk kanalları üzerinden hesaplanır.
  - Balon görüntüsü `rgb2gray` ile griye çevrildiğinde sonuç iki boyutlu `(300, 225)` matristir; renk kanalı boyutu kalkar (ekrandan, 01:25:00). Hoca gri pikselin bir baytla ifade edildiğini söyledi. Ders sonrası not: ekranda bu matrisin tipi `float64` görünüyor; büyük olasılıkla `rgb2gray` 0-1 aralığında ondalıklı değer döndürür, piksel başına bir bayt ifadesi 8 bitlik gri görüntü biçimi için geçerlidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
