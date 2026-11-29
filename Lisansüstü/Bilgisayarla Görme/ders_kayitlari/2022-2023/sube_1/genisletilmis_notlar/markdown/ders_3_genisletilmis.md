# Ders 3 Genişletilmiş Notu: Görüntü Formatları, Parlaklık Dönüşümleri, Histogram Eşitleme ve Uzamsal Filtreler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Görüntü Formatları
- 2. Görüntü Matrisi Üzerinde Temel İşlemler
- 3. Renk Kanalları ve Gri Seviyeye Dönüşüm
- 4. Parlaklık Dönüşümleri ve Gama Düzeltmesi
- 5. Histogram ve Histogram Eşitleme
- 6. Eşikleme
- 7. Uzamsal Filtreleme ve Konvolüsyon
- 8. Gauss Filtresi
- 9. Medyan Filtre
- Örnek Sorular
- Dersin Toparlaması

## 1. Görüntü Formatları

Ders, önceki haftada yetişmeyen görüntü formatları konusuyla açıldı. Hoca bu bölümü tablet üzerinde elle çizerek anlattı (ekrandan, 00:20:00 ve 00:25:00). Ardından görüntü anlama (image understanding) başlığı altında Python ile görüntü matrisi üzerinde basit işlemlere, oradan parlaklık dönüşümleri, histogram ve uzamsal filtrelere geçildi.

### 1.1 İkili görüntü (binary image)

İkili görüntüde her piksel yalnız bir bit ile ifade edilir. 0 siyah, 1 beyaz piksele karşılık gelir; "0 siyahtır" kuralı diğer formatlarda da geçerlidir. Görüntüdeki her piksel için tek bir bit yeterlidir. Kullanımı çok yaygın olmasa da faks iletişiminde kullanılan formattır. Bu görüntülere siyah-beyaz görüntü (black and white image) de denir.

### 1.2 Gri seviye görüntü (grayscale image)

$M \times N$ boyutlu bir gri seviye görüntüde her piksel 8 bit ile kodlanır. Değerler 0 ile 255 arasındadır; 0 siyah, 255 beyazdır ve aradaki değerler gri tonları verir.

### 1.3 İndeksli renkli görüntü (index color image)

Bu format farklı bir dosya yapısıdır ve aslında görüntü üzerinde bir çeşit sıkıştırma da yapar. Her görüntü dosyasının başlığında (file header) standart alanlar bulunur: görüntünün çözünürlüğü (kaç satır ve kaç sütundan oluştuğu) ve renk derinliği (color depth). Renk derinliği, piksel başına düşen bit sayısıdır. İndeksli renkli görüntüde bunlara ek olarak başlıkta bir renk haritası (color map) bulunur.

Renk haritası şöyle oluşturulur. Görüntüde yaygın kullanılan renkler seçilir ve görüntü yalnız bu renklerden oluşacak şekilde yeniden tasarlanır. Seçilen renklerin sayısı sınırlıdır ve her renk bir indeksle tutulur. Tablonun her satırına bir rengin kırmızı, yeşil ve mavi (R, G, B) palet değerleri 8'er bit olarak yazılır; bir satır $3 \times 8 = 24$ bittir ve bir renge karşılık gelir (ekrandan, 00:25:00).

Görüntü verisinde artık bir pikselin rengi 24 bitle değil, renk haritasındaki satırın indeksiyle ifade edilir. İndeks tablonun satır sayısıyla sınırlıdır ve 0-255 aralığındadır, yani bir bayt (8 bit) ile kodlanır. Sonuç olarak indeksli renkli görüntüde bir pikseli kodlamak için yalnız 8 bit kullanılır; ekranda bu "8 bit/pixel" diye işaretlendi.

### 1.4 Gerçek renkli görüntü (true color image)

Gerçek renkli görüntüde her piksel bilinen yapıda, 3 renk kanalıyla 24 bit/piksel olarak ifade edilir. Bunun da bir dosya başlığı vardır ama ayrı bir renk tablosuna ihtiyaç duymaz.

Görüntü sıkıştırılarak JPEG gibi bir formatta saklanabilir. JPEG dosyası açıldığında da her piksel yine 3 renk kanalında 24 bit (3 bayt) ile ifade edilir. Gerçek renkli görüntünün sıkıştırmasız, en belirgin hâli BMP (bitmap) dosya formatıdır. JPEG'de ise sıkıştırma vardır: renk bilgisi azaltılır ve bir kayıp olur.

İnsan gözünün ayırt edebildiği renk detayı sınırlı olduğu için görüntüyü ham hâlde ve bu kadar yüksek hassasiyetle saklamak disk açısından büyük bir maliyettir; bu yüzden sıkıştırma formatları kullanılır. Yalnız 256 renkle oluşturulmuş bir görüntü de aslına çok benzer görünür. Tıbbi görüntülerde ise sıkıştırma kayba yol açacağı için tercih edilmez, görüntüler ham hâlde saklanır; bu da yine büyük bir disk maliyeti demektir.

## 2. Görüntü Matrisi Üzerinde Temel İşlemler

Bu bölüm "Lect1-Image Understanding" adlı Jupyter defteri üzerinden anlatıldı (ekrandan, 00:30:00). Hoca, sınıfta olsalar kodların laboratuvarda birlikte çalıştırılıp boş bırakılan yerlerin öğrencilerce tamamlanacağını, defterleri bu amaçla paylaştığını söyledi.

### 2.1 Koordinat düzeni

Defterdeki örnekler başlangıçta Gonzalez'in görüntü işleme kitabındaki MATLAB kodlarından uyarlanmıştı. MATLAB'da matris ve dizi indeksleri 1'den başlar. Son birkaç yıldır Python kullanıldığı için indeksler 0'dan başlar. Birinci indeks görüntünün satır numarasını (row, dikey eksen), ikinci indeks sütun numarasını (column, yatay eksen) gösterir.

### 2.2 Görüntü okuma ve gösterme

Python'da görüntü okumak için birçok kütüphane vardır; burada scikit-image'in `io.imread` fonksiyonu kullanıldı, OpenCV gibi kütüphanelerde de benzer araçlar bulunur (ekrandan, 00:30:00):

```python
%matplotlib inline
import matplotlib.pyplot as plt
import numpy as np
from skimage import io

image = io.imread('TestImages/balloon.jpg')
plt.imshow(image);
```

Balon görüntüsü 300 satır ve 225 sütundan oluşur. Matris `uint8` tipindedir: 8 bitlik işaretsiz tam sayının aralığı 0 ile 255'tir. Görüntüdeki en küçük ve en büyük değer yazdırıldığında, üç renk kanalının hepsine bakılarak 0 ve 255 bulunur.

### 2.3 Dilimleme ile küçültme, ters çevirme ve kırpma

Bir gri seviye görüntü gösterilirken `cmap='gray'` yazılmazsa sistem onu renkli bir görüntü gibi göstermeye çalışır ve farklı renkler çıkabilir; bu yüzden yazılması önerildi.

- Küçültme: bütün satır ve sütunları ikişer atlayarak taramak (`[::2, ::2]`) aynı görüntünün daha küçük bir hâlini verir. Örnekte 1024 × 1024 görüntüden 512 × 512 görüntü elde edildi (ekrandan, 00:35:00).
- Ters çevirme (flip): satırlarda $-1$'den 0'a, sütunlarda son sütundan (indeks $-1$) 0'a $-1$ adımla gitmek (`[::-1, ::-1]`) görüntüyü baş aşağı ve sağ-sol çevirir.
- Kırpma (crop): 1024 × 1024 boyutlu gül görüntüsünün ortasındaki gülü almak için `image2[330:760, 330:760]` yazıldı. Bu, tam merkezden 430 × 430 boyutlu bir bölge çıkarır (ekrandan, 00:35:00).

```python
# Write a code to crop the image matrix
Croped=image2[330:760, 330:760]
plt.subplot(1, 2, 2)
plt.imshow(Croped, cmap='gray')
```

Sonuçlar `subplot` ile yan yana gösterildi: solda ters çevrilmiş, sağda kırpılmış görüntü. Hoca bunların yalnız görüntü matrisi içinde işlem yapmaya alışmak için verilmiş basit egzersizler olduğunu belirtti.

### 2.4 Yeniden ölçekleme ve kenar yumuşatma (anti-aliasing)

Defterde "Görüntüleri bu tür dilimleme işlemleriyle ölçeklemeyin, `skimage.transform.rescale` kullanın" uyarısı yer alır (ekrandan, 00:35:00). Örnekte orijinal görüntü dörtte bir oranında küçültüldü; aynı işlem `rescale`, `resize` ve `downscale_local_mean` ile yapıldı.

`rescale` çağrısında kenar yumuşatma (anti-aliasing) kapatılmıştı. Küçültürken her dört piksel yerine bir piksel seçilir; bu atlamalarla gidildiğinde görüntü mozaikli hâle gelir ve bazı çizgiler zikzaklı görünür. `resize` çağrısında anti-aliasing açıktı: zikzaklar ortadan kalktı ama görüntü biraz bulanıklaştı.

> **Ders sonrası not:** Hoca orijinali 512 × 512 sanıp küçültülmüş görüntüyü "125'e 125 gibi" diye tarif etti; 512 × 512 bir görüntü dörtte birine küçültülürse büyük olasılıkla 128 × 128 olur.

### 2.5 İşlenmiş görüntüyü kaydetme ve JPEG kalite faktörü

Defterde, görüntülerin `io.imsave` ile diske yazıldığı ve kalitenin 0 ile 100 arasında bir tam sayı olduğu, sayı düştükçe JPEG sıkıştırmasından kaynaklanan bozulmanın arttığı yazar (ekrandan, 00:40:00):

```python
d="TestImages"
image = io.imread(d + "/balloon.jpg")
print(type(image))
plt.imshow(image);
io.imsave('yeni.jpg',image)
io.imsave('yeni20.jpg',image, quality=20)
io.imsave('yeni80.jpg',image, quality=80)
```

Kalite parametresi çoğu zaman göz ardı edilir ve varsayılan değerle kaydedilir. Hoca dosya boyutlarını klasörden okudu: varsayılanla kaydedilen dosya 13 KB, kalite 80 ile 16 KB, kalite 20 ile 6 KB tuttu. Kalite 80'in daha büyük dosya vermesi, varsayılan değerin 80'den küçük olduğunu gösterir.

**Soru:** (Bir öğrencinin ekleme yaptığı yer) Bu kütüphane için varsayılan kalite nedir? **Cevap:** Dokümantasyonda varsayılanın %75 olduğu belirtildi; hoca bunun ölçülen boyutlarla uyumlu olduğunu onayladı. Yani açıklama yazmadan kaydedilen görüntü %75 kalitede saklanır.

> **Hocanın vurgusu:** Özellikle tıbbi görüntülerde, kırpılıp diske yazılan ve sonradan işlenecek bölgelerin hangi kalitede sıkıştırılıp saklandığına dikkat edilmelidir. Sıkıştırma detay kaybına yol açabilir; çalışmanın türüne göre yüksek kalitede saklamak gerekir.

> **Ders sonrası not:** Hoca kaliteyi 100 yapınca hiç sıkıştırma yapılmadan kaydedileceğini söyledi. JPEG'de kalite 100 de büyük olasılıkla kayıplı sıkıştırmadır (kayıp en aza iner ama sıfırlanmaz); kayıpsız saklama için PNG ya da TIFF gibi formatlar kullanılır.

## 3. Renk Kanalları ve Gri Seviyeye Dönüşüm

### 3.1 RGB kanallarını ayrı gösterme

Şeker tabletleri görüntüsü okunduğunda satır, sütun ve renk kanalından oluşan üç boyutlu bir matris elde edilir. `image[:,:,0]` bütün satır ve sütunların sıfırıncı (kırmızı) paletini, `[:,:,1]` yeşil, `[:,:,2]` mavi paletini verir. Üç kanal ve orijinal görüntü `subplot(1, 4, ...)` ile yan yana çizdirildi (ekrandan, 00:45:00).

Hoca burada bir soru sordu. Kırmızı kanalda beyaz görünen şekerler orijinalde kırmızıya, yeşil kanalda beyaz görünenler yeşile, mavi kanalda beyaz görünenler maviye yakındır. Açıklaması şudur: gri seviye gösterimde beyaz, en yüksek değer olan 255'e (normalize ölçekte 1'e) karşılık gelir. Kırmızı kanalda beyaz çıkan pikseller kırmızı bileşeni 255'e en yakın olanlar, yani kırmızı şekerlerdir; diğer kanallar için de aynısı geçerlidir.

> **Hocanın vurgusu:** Ezberlemek yerine yorum yaparak ve ilişki kurarak ilerlemek gerekir.

### 3.2 RGB'den gri seviyeye dönüşüm formülü

Renkli görüntüyü gri seviyeye çevirmek için hazır araçlar vardır, ama içeride nasıl yapıldığını bilmek gerekir. Renk üzerine çalışanların farklı dönüşüm formülleri vardır; en çok kabul gören biri defterde şöyle verilir (ekrandan, 00:45:00 ve 00:50:00):

$$Y = 0.2126R + 0.7152G + 0.0722B$$

Burada $Y$ parlaklıktır (luminance). Katsayılar yüzde gibi düşünülebilir: kırmızının yaklaşık %21'i, yeşilin %71'i ve mavinin %7'si alınır.

**Soru:** (Hocanın sorusu) Yeşil neden bu kadar baskın kullanılmış? **Cevap:** Bir öğrenci gri görüntüye en yakın görünenin yeşil kanal olduğunu söyledi. Hoca açıklamayı tamamladı: insan gözü en fazla yeşilin tonlarını ayırt edebilir. Bir ormana bakınca "yeşilin bin bir tonu" denmesi de göz algısıyla ilgilidir. Maviyi algılamada göz oldukça zayıftır. Katsayılar biraz da bu algı eğrilerinden gelir; farklı dönüşüm formülleri de kullanılır.

Formül balon görüntüsünün kanallarına uygulandı ve sonuç `skimage.color.rgb2gray` ile karşılaştırıldı (ekrandan, 00:50:00):

```python
image = io.imread('TestImages/balloon.jpg')
print(image.shape)

r = image[:,:,0]
g = image[:,:,1]
b = image[:,:,2]

ImageGray1=0.2126*r+0.7152*g+0.0722*b
print(ImageGray1.shape)
plt.subplot(1, 2, 1)
plt.imshow(ImageGray1, cmap='gray')

from skimage.color import rgb2gray
ImageGray2=rgb2gray(image)
print(ImageGray2.min(), ImageGray2.max())

print(ImageGray2.shape)
```

İki görüntü göz ile neredeyse aynıdır, belki soldaki biraz daha koyudur. En küçük ve en büyük değerler de yazdırıldı; ancak hazır fonksiyon sonucu 0-1 aralığında, elle yazılan formül 0-255 aralığında verdiği için doğrudan karşılaştırma yapılamaz.

## 4. Parlaklık Dönüşümleri ve Gama Düzeltmesi

### 4.1 Parlaklık dönüşümünün tanımı

Parlaklık dönüşümü (intensity transformation) uzamsal alanda (spatial domain) yapılan bir işlemdir:

$$g(x,y) = T[f(x,y)]$$

$f(x,y)$ giriş görüntüsü, $g(x,y)$ çıkış (işlenmiş) görüntüsüdür. $T$, $(x,y)$ noktası çevresinde tanımlı bir komşuluk üzerinde $f$'e uygulanan bir operatördür. Nokta (piksel) bazındaki parlaklık dönüşümü daha basit biçimde $s = T(r)$ diye yazılır: $r$ giriş, $s$ çıkış parlaklığıdır. Grafiklerde yatay eksen giriş parlaklık düzeyi $r$, dikey eksen çıkış parlaklık düzeyi $s$'dir.

- Birim (identity) dönüşüm: köşegen doğrudur, girişe ne verilirse çıkışta aynısı elde edilir.
- Negatif dönüşüm: ters köşegen doğrudur; girişte 0 olanı çıkışta maksimuma, girişte maksimum olanı 0'a taşır. Gri seviye görüntünün negatifini (tersini) almak budur.

### 4.2 Gama düzeltmesi

Gama düzeltmesi şu ifadeyle gösterilir:

$$s = c\,r^{\gamma}$$

$r$ giriş parlaklığı, $c$ bir katsayı, $s$ çıkış parlaklığıdır. Ekrandaki eğriler $c = 1$ alınarak çizilmiştir (ekrandan, 00:55:00 ve 01:00:00). $\gamma = 1$ birim doğrusunu verir. Eğrilerde $\gamma$ değerleri 0.04, 0.10, 0.20, 0.40, 0.67, 1, 1.5, 2.5, 5.0, 10.0, 25.0'dır.

> **Hocanın vurgusu:** Buradaki $r$ değeri 0-255 aralığında düşünülmemelidir. Bütün değerler 255'e bölünerek 0-1 aralığına normalize edilir; eğriler bu şekilde çizilir.

Hoca etkiyi tablet üzerinde eğrinin üstüne çizerek gösterdi (ekrandan, 01:00:00). Yatay eksende sol uç 0 (siyah), sağ uç 1 (beyaz), ortası $L/2$'dir (0-255 ölçeğinde yaklaşık 128).

- $\gamma > 1$ (örneğin 2.5): $L/2$ giriş değeri eğriyle kesiştirilince çıkış $L/4$'ün de altında, sıfıra yakın bir bölgeye taşınır.

**Soru:** (Hocanın sorusu) Giriş görüntüsündeki $L/2$ parlaklığı daha koyu bir bölgeye mi, daha açık bir bölgeye mi taşınmış olur? **Cevap:** Bir öğrenci "koyulaştırmış oluruz" dedi; hoca onayladı. $\gamma > 1$ daha koyu bir görüntü verir (ekranda "γ > 1 Darker" yazıldı).

- $\gamma < 1$ (örneğin 0.20): aynı $L/2$ değeri $L/2$'nin üstüne, beyaza yakın bir değere taşınır. Bu yüzden $\gamma < 1$ daha parlak, daha aydınlık bir görüntü verir.

### 4.3 Kod örneği

scikit-image'in `exposure` modülündeki `adjust_gamma` fonksiyonu kullanıldı. Örnek görüntü havadan yeryüzüne bakan, çok aydınlık bir hava görüntüsüdür. $\gamma = 2.5$ seçilince bu "patlamış" aydınlık görüntü daha koyu hâle geldi. Aynı dönüşüm formül kullanılarak elle de yapılabilir; hazır fonksiyon işi kolaylaştırır.

## 5. Histogram ve Histogram Eşitleme

### 5.1 Histogram

Gri seviye bir görüntüde parlaklık değerleri 0-1 aralığına normalize edilmiş ya da orijinal 8 bitlik formda 0-255 aralığında olabilir. Histogram, görüntüdeki 256 farklı parlaklık değerinin görüntüde ne oranda bulunduğunu, kaç kez tekrarlandığını gösteren bir diyagramdır.

Defterdeki örneklerde (ekrandan, 01:20:00):

- Koyu görüntünün histogramı sıfıra yakın tarafa yığılmıştır; hiç aydınlık piksel yoktur, histogramın yarısından sonrası boştur.
- Açık görüntüde histogramın sol (karanlık) tarafı boştur, değerler aydınlık tarafta toplanmıştır.
- Düşük kontrastlı görüntüde (low contrast image) bütün parlaklık değerleri ortada dar bir bölgede toplanmıştır.
- Yüksek kontrastlı görüntüde hem siyah hem beyaz bölgede piksel vardır; tüm ölçek kullanılır.

İlk üç görüntü sorunludur. İdeal görüntü, ölçeğin tamamını kullanan ve böylece daha fazla detay gösteren görüntüdür. Sorunlu görüntüleri ideale yaklaştırmak görüntü iyileştirmenin konularından biridir; en yaygın yöntem histogram eşitlemedir (histogram equalization).

Kodda `skimage.exposure` altındaki `histogram` fonksiyonuyla histogram çizildi. Görüntü gösterilirken en küçük ve en büyük değere göre otomatik ölçeklendiği için düzgün görünür; ama histogram, parlaklık değerlerinin 90 ile 140 arasına sıkıştığını gösterir. 0-90 ve 140-255 aralıklarında hiç piksel yoktur; bu düşük kontrastlı bir görüntüdür.

### 5.2 Histogram eşitleme: elle örnek

> **Hocanın vurgusu:** Histogram eşitlemenin matematiksel olarak nasıl yapıldığını anlamak gerekir; bir görüntü matrisinde histogram eşitleme yapıp sonucu bulmayı gerektiren problemler sorulabilir.

Defterde $f$ görüntüsü $M \times N$ boyutlu, parlaklıkları 0 ile $L-1$ arasında olan bir matris olarak tanımlanır; normalize histogram $p_r(r_k) = n_k / MN$'dir (ekrandan, 01:25:00). Örnekteki görüntü 3 bitle kodlanmıştır, bu yüzden parlaklıklar 0 ile 7 arasındadır. $r_k$ giriş parlaklık değeri, $n_k$ bu değerin görüntüde kaç kez görüldüğüdür.

**Soru:** (Hocanın sorusu) Yüzdelik dağılımlara bakınca bu görüntünün sorunu nedir? **Cevap:** Öğrenciler dağılımın eşit olmadığını ve görüntünün karanlık durduğunu söyledi. Hoca tamamladı: dağılım eşit değildir ve sıfıra yakın bölgeye yığılmıştır (%19, %25, %21). Görüntünün sorunu karanlık olmasıdır; histogram eşitleme ile bu aşılmaya çalışılır.

Hoca tabloyu tablete taşıyıp kümülatif toplam (cum sum) ve $s_k$ sütunlarını ekledi (ekrandan, 01:30:00):

| $r_k$ | $n_k$ | $p_r(r_k)=n_k/MN$ | Kümülatif toplam | $7 \times$ kümülatif | $s_k$ (yuvarlanmış) |
|---|---|---|---|---|---|
| 0 | 790 | 0.19 | 0.19 | 1.33 | 1 |
| 1 | 1023 | 0.25 | 0.44 | 3.08 | 3 |
| 2 | 850 | 0.21 | 0.65 | 4.55 | 5 |
| 3 | 656 | 0.16 | 0.81 | 5.67 | 6 |
| 4 | 329 | 0.08 | 0.89 | 6.23 | 6 |
| 5 | 245 | 0.06 | 0.95 | 6.65 | 7 |
| 6 | 122 | 0.03 | 0.98 | 6.86 | 7 |
| 7 | 81 | 0.02 | 1.00 | 7.00 | 7 |

Adımlar:

- Kümülatif toplam her satırda aşağı doğru eklenerek bulunur: $0.19$; $0.19 + 0.25 = 0.44$; $0.44 + 0.21 = 0.65$; böyle devam ederek son satırda toplam 1 olur.
- Piksel 3 bitle, yani 0-7 aralığında ifade edildiği için kümülatif toplamlar $L - 1 = 7$ ile çarpılır: $0.19 \times 7 = 1.33$, $0.44 \times 7 = 3.08$ vb. Piksel 4 bitle ifade edilmek istenseydi 15 ile çarpılıp 0-15 aralığına açılabilirdi.
- Ondalıklı sonuçlar parlaklık değeri olamayacağı için en yakın tam sayıya yuvarlanır.
- Eşleme görüntünün tamamına uygulanır: 0 olan pikseller 1, 1 olanlar 3, 2 olanlar 5, 3 ve 4 olanlar 6, 5, 6 ve 7 olanlar 7 yapılır.

Siyah bölgede toplanmış değerler (1'in 3'e, 2'nin 5'e taşınması gibi) aydınlık tarafa kaydırılmış olur; daha aydınlık bir görüntü elde edilir. Tablodaki değerler python ile kontrol edildi: $n_k$ toplamı 4096'dır, yuvarlanmış $s_k$ değerleri tablodakiyle aynı çıkar.

İşlem için yalnız $r_k$ ve $n_k$ sütunlarının bilinmesi yeterlidir. Satır ve sütun sayısı verilmese bile $n_k$'lar toplanarak toplam piksel sayısı bulunur, oradan yüzdeler hesaplanır. Ardından kümülatif toplam alınır ve çalışılacak renk derinliğine göre dönüşüm yapılır.

### 5.3 Kod ile histogram eşitleme

Aynı işlem `skimage.exposure.equalize_hist` ile yapılabilir. Dönüşüm sonrası görüntü ve histogram yeniden çizildiğinde, 0'dan 1'e kadar olan aralığın etkin biçimde kullanıldığı görülür. Hoca, kâğıt üzerinde anlaşılan bu işlemin kodunu kendi başlarına yazmalarını alıştırma olarak önerdi.

## 6. Eşikleme

Eşikleme (thresholding), gri seviye bir görüntüyü belli bir eşik değeriyle siyah-beyaz (ikili) görüntüye dönüştürür. Amaç nesne ile arka planı birbirinden ayırmaktır; bunun için uygun eşik değerini seçmek yeterlidir. Eşik histograma bakarak elle seçilebilir ya da histogram üzerinde çalışan Otsu eşikleme gibi hazır yöntemlerle otomatik bulunabilir.

Örnekte beyaz ve gri nesnelerin koyu bir arka plan üzerinde durduğu bir görüntü vardır (ekrandan, 01:35:00). Eşik $T = 95$ seçilince 95'ten küçük değerler 0, 95 ve üstü 1 yapıldı; nesneler arka plandan düzgün ayrıldı ("Correct Threshold Value T=95").

Eşik yanlış seçilirse:

- $T = 25$: 25'in üstü beyaz sayıldığı için nesnelerin çevresindeki birçok piksel de beyaza boyanır. Daha fazla piksel nesne pikseli gibi algılandığından buna aşırı bölütleme (over-segmentation) denir.
- $T = 225$: değerler en fazla 255 olabildiği için yalnız çok parlak pikseller nesne sayılır, nesne olması gereken birçok piksel arka plan olarak etiketlenir. Buna eksik bölütleme (under-segmentation) denir.

Bu fark, eşik değerinin doğru seçilmesinin neden önemli olduğunu gösterir.

Kullanım örneği olarak bir zemine konmuş metal paraların fotoğrafı verildi. Paraları saymak ya da büyüklüklerine göre gruplamak için önce bölütleme yapmak, yani nerede para nerede arka plan olduğunu ayırmak gerekir. Eşik 100 ve 150 seçilerek iki deneme yapıldı. Doğru bölütleme yapılırsa bir sonraki adımda maskelenen bölgenin büyüklüğü ve yüzeyindeki resimden paranın hangi gruptan olduğu (değeri) da ayırt edilebilir.

## 7. Uzamsal Filtreleme ve Konvolüsyon

Dersin ikinci bölümü "Lect2-Spatial Filters" defteri üzerinden anlatıldı (ekrandan, 01:45:00).

### 7.1 Filtre ve frekans kavramı

Görüntüde gürültüyü temizlemek ya da görüntüyü iyileştirmek için filtrelemeye ihtiyaç duyulur. Filtre kelime anlamıyla süzmektir: bazı bileşenleri geçirmek (kabul etmek), bazılarını ayıklamak. Defterdeki tanım "belli frekans bileşenlerini geçirmek ya da reddetmek"tir.

Sinyal işlemede bir işaret frekans alanına (frequency domain) dönüştürülüp orada işlenebilir ya da dönüşüm yapılmadan görünür uzayda (spatial domain) işlenebilir. Dönüşüm ek bir işlem maliyeti getirdiği için işlemler olabildiğince uzamsal alanda yapılmak istenir. Frekans alanında basit bir çarpma ile yapılan işlem, uzamsal alanda konvolüsyona karşılık gelir.

Örnek olarak alçak geçiren filtre (low pass filter) ele alındı. Düşük frekansları geçirir, yüksek frekansları süzüp atar; görüntüdeki net etkisi bulanıklaştırmadır (blur, smooth).

Görüntüde frekansın anlamı şöyle açıklandı:

- Hiç desen olmayan ya da çok seyrek desenli, düz boyanmış bir duvar düşük frekanslı bir görüntüdür.
- Zebranın sırtındaki desenler gibi siyahtan beyaza, beyazdan siyaha sürekli geçişlerin olduğu görüntü yüksek frekanslıdır.
- Sinyalde frekans, zaman ekseni üzerindeki değişim sayısıdır; görüntüde karşılığı renk geçişlerinin miktarıdır. Geçişler ne kadar sık ve yoğunsa görüntü o kadar yüksek frekanslıdır.
- Televizyondaki parazit, görüntüde çıkan çizgiler ya da tuz-biber ekilmiş gibi noktalar gürültüdür ve yüksek frekanslıdır.

Dolayısıyla yüksek frekansları atmak görüntüyü iyileştirir ama aynı zamanda bulanıklaştırır.

### 7.2 Filtre maskesi

Görüntünün orijini sol üst köşededir. Büyük görüntü matrisinin üstüne 3 × 3 bir filtre maskesi oturtulur (ekrandan, 01:45:00). Maske boyutu genelde tek sayıdır, böylece bir merkez noktası tanımlanabilir. Merkez $(0,0)$ ise üstündeki nokta $(-1,0)$ (satır bir eksik), altındaki $(1,0)$, sağındaki $(0,1)$, solundaki $(0,-1)$'dir:

| | | |
|---|---|---|
| $w(-1,-1)$ | $w(-1,0)$ | $w(-1,1)$ |
| $w(0,-1)$ | $w(0,0)$ | $w(0,1)$ |
| $w(1,-1)$ | $w(1,0)$ | $w(1,1)$ |

Bu koordinatlar kodlama sırasında gerekir; hoca anlatımda merkezin kuzeyi, güneyi, doğusu ve batısı diye bahsedeceğini söyledi.

### 7.3 Ortalama ve ağırlıklı ortalama maskesi

3 × 3 ortalama maskesi (averaging mask, alçak geçiren filtre) son derece basittir: bütün gözlere 1 yazılır, önüne $\frac{1}{9}$ katsayısı konur:

$$w = \frac{1}{9}\begin{bmatrix}1&1&1\\1&1&1\\1&1&1\end{bmatrix}$$

Matrisin dokuz gözü olduğu için bütün gözlere eşit katsayı ($\frac{1}{9}$) atanır. Maske görüntüye oturtulunca örttüğü bölgedeki piksellerin parlaklıkları toplanıp dokuza bölünür, yani ortalama alınır. Sonuç merkez pikselin yeni değeri olarak yeni bir görüntü matrisine yazılır; maske kaydırılarak işlem bütün piksellerde tekrarlanır.

Eşit ortalama yerine ağırlıklı ortalama da alınabilir. Merkez pikselin yeni değeri bulunduğuna göre merkezin etkisi daha fazla olmalıdır. Merkeze 4, kuzey, güney, doğu ve batıya 2, köşelere 1 yazılır; toplam 16 olduğu için önüne $\frac{1}{16}$ konur:

$$w = \frac{1}{16}\begin{bmatrix}1&2&1\\2&4&2\\1&2&1\end{bmatrix}$$

Hoca bunun ilkinden daha başarılı olduğunu, çünkü yakınlığa göre en etkili gözlere daha yüksek katsayı verdiğini söyledi.

### 7.4 Korelasyon ve konvolüsyon

Gonzalez'in kitabındaki örnekte (ekrandan, 01:50:00) $f(x,y)$ 5 × 5 boyutlu bir görüntüdür; bütün pikseller 0, yalnız merkezde bir tane 1 vardır (siyah zeminde tek bir beyaz piksel gibi). Maske $w(x,y)$'nin katsayıları işlemi anlatabilmek için 1'den 9'a kadar seçilmiştir:

$$w = \begin{bmatrix}1&2&3\\4&5&6\\7&8&9\end{bmatrix}$$

Görüntünün çevresine sıfırlar eklenerek alttan, üstten, soldan ve sağdan ikişer piksel genişletilir (padded $f$). Sonra iki işlem yapılır:

- Korelasyon: maske görüntü üzerine doğrudan oturtulur, karşılık gelen piksel parlaklıkları maske katsayılarıyla çarpılıp toplanır ve sonuç merkez pikselin yerine yazılır. Birim dürtüyle korelasyonun kırpılmış sonucu maskenin ters hâlidir: $\begin{bmatrix}9&8&7\\6&5&4\\3&2&1\end{bmatrix}$.
- Konvolüsyon: tek fark maskenin önce çevrilmesidir. Hoca "döndürme değil aslında çevirme (flip)" dedi: taban tavana getirilir (üst satır 7, 8, 9 olur) ve aynı zamanda sağ taraf sola getirilir. Sonuç "rotated $w$" diye gösterilen $\begin{bmatrix}9&8&7\\6&5&4\\3&2&1\end{bmatrix}$ maskesidir. Bununla yapılan konvolüsyonun kırpılmış sonucu maskenin kendisidir: $\begin{bmatrix}1&2&3\\4&5&6\\7&8&9\end{bmatrix}$.

**Soru:** (Hocanın sorusu) Elimdeki maske simetrikse (örneğin ağırlıklı ortalama maskesi) çevirince sonuç değişir mi? **Cevap:** Bir öğrenci "hayır" dedi; hoca onayladı. Simetrik maskede korelasyon ile konvolüsyon arasında fark kalmaz.

> **Hocanın vurgusu:** Bu yüzden görüntü işlemede konvolüsyona çok vurgu yapılmaz, ama yapılan işlem aslında konvolüsyondur ve maskenin çevrilmesi gerekir. Konvolüsyonel sinir ağlarında (CNN) da yapılan işlem konvolüsyondur; kullanılan maskeler çoğunlukla simetrik olduğu için fark yokmuş gibi algılanır.

> **Ek bilgi (derste anlatılmadı):** Taban-tavan ve sağ-sol çevirmenin birlikte uygulanması, maskeyi merkezi etrafında 180° döndürmekle aynıdır; bu yüzden kitapta "rotated $w$" denir. Derin öğrenme kütüphanelerindeki "konvolüsyon" katmanları ise çoğunlukla maskeyi çevirmeden çarpıp toplar, yani matematiksel olarak korelasyon yapar; ağırlıklar öğrenildiği için bu bir fark yaratmaz.

### 7.5 Kâğıt üzerinde konvolüsyon örneği

Hoca tablet üzerinde küçük bir örnek çözdü (ekrandan, 02:00:00). Görüntü matrisi 3 bit/piksel seçildi (değerler 0-7). Ekranda görünen ilk satırlar şunlardır:

| | | | | | |
|---|---|---|---|---|---|
| 3 | 2 | 1 | 0 | 4 | 7 |
| 2 | 1 | 0 | 2 | 5 | 0 |
| 5 | 4 | 2 | 0 | 3 | |
| 7 | 6 | 1 | 0 | | |

<!-- BELİRSİZ: Matrisin kalan gözleri karede boş ya da okunmuyor; örnekte yalnız ilk iki çıktı gözü ele alındı. -->

Matris 7 × 6 boyutlu olarak işaretlendi. Maske ağırlıklı ortalama maskesidir: $w = \frac{1}{16}\begin{bmatrix}1&2&1\\2&4&2\\1&2&1\end{bmatrix}$.

Çıktı boyutu: dolgu (padding) yapılmazsa maske ilk olarak sol üstteki 3 × 3 bölgeye oturtulur ve ilk çıktı bu bölgenin merkezi için elde edilir. Maske sağa ve aşağı kaydırılarak sınıra kadar götürülür. Üstten ve alttan birer, sağdan ve soldan birer piksel kaybedildiği için çıktı $g(x,y)$ 5 × 4 boyutlu olur.

İlk çıktı gözü: pencere $\begin{bmatrix}3&2&1\\2&1&0\\5&4&2\end{bmatrix}$'dir. Karşılıklı gözler çarpılıp toplanır (ekranda $3+4+1+4+4+0+5+8+2$ yazıldı):

$$3\cdot1 + 2\cdot2 + 1\cdot1 + 2\cdot2 + 1\cdot4 + 0\cdot2 + 5\cdot1 + 4\cdot2 + 2\cdot1 = 31$$

$\frac{1}{16}$ katsayısı unutulmamalıdır: $g = 31/16 \approx 1.94$ (toplam ve bölme ara adım olarak eklendi; derste toplam söylenmedi). Bu değer çıktı matrisinin ilk gözüne yazılır.

İkinci çıktı gözü için maske bir sütun sağa kaydırılır; pencere $\begin{bmatrix}2&1&0\\1&0&2\\4&2&0\end{bmatrix}$ olur. Hesap aynı yolla yapılır: $2+2+0+2+0+4+4+4+0 = 18$, $g = 18/16 \approx 1.13$ (ara adım eklendi; derste yalnız yöntem gösterildi). Python ile kontrol edildi.

Maske simetrik olduğu için çevirme işlemi maskeyi değiştirmez; bu nedenle korelasyon gibi görünen işlem aslında konvolüsyondur.

> **Hocanın vurgusu:** Konvolüsyon kâğıt üzerinde yapılabilmelidir; bir görüntü matrisi ve bir $w$ maskesi verilip sonucun bulunması istenebilir.

Bir öğrenci sohbete konvolüsyonu canlandıran bir GIF bağlantısı paylaştı; hoca bunun konuyu güzel anlattığını söyledi.

### 7.6 Kod ile ortalama filtresi

Defterde "Local filtering of images" başlığı altında iki boyutlu basit bir görüntü tanımlanır (ekrandan, 02:00:00 ve 02:05:00):

```python
%matplotlib inline
import numpy as np
from matplotlib import pyplot as plt

bright_square = np.zeros((7, 7), dtype=float)
bright_square[2:5, 2:5] = 1
```

Bu, 7 × 7 sıfır matrisin ortasında 3 × 3 birlerden oluşan bir bölgedir; görüntü olarak ortası beyaz, çevresi siyahtır. Ardından tümü $\frac{1}{9}$ olan 3 × 3 ortalama çekirdeği (mean kernel) tanımlanır ve SciPy'nin `ndimage` modülündeki konvolüsyon fonksiyonu ile görüntüye uygulanır.

Sonuçta 3 × 3 beyaz bölge dağılıp genişler. Yalnız maskenin tamamen beyaz bölgeyle örtüştüğü merkez piksel beyaz kalır; diğer pikseller koyulaşır, çünkü beyaz bölgenin etrafındaki koyu bant o bölgeyi hem koyultur hem genişletir. Defterdeki açıklamaya göre çekirdek $n$ tane parlak pikselin üzerindeyken merkezdeki piksel $n/9$ ($= n \times 0.111$) olur; hiç parlak piksel yoksa sonuç 0'dır (ekrandan, 02:05:00). İki sonuç vardır: parlak pikselin yoğunluğu azalır, parlak bölgenin yakınındaki yoğunluk artar.

> **Ek bilgi (derste anlatılmadı):** Sıfır dolguyla hesaplandığında çıktıdaki $n$ değerleri (çıktı × 9) satır satır şöyledir: ilk ve son satır 0; ikinci ve altıncı satır 0 1 2 3 2 1 0; üçüncü ve beşinci satır 0 2 4 6 4 2 0; ortadaki satır 0 3 6 9 6 3 0. Yalnız merkezde 9/9 = 1 kalır.

Hoca ortalama filtresinin bir alçak geçiren filtre olarak kullanılabileceğini, ancak daha ideal kullanımın Gauss filtresi olduğunu söyledi.

<!-- BELİRSİZ: Hoca ortalama filtresi için "son derece keskin ... olan bir filtre" dedi; altyazıda "keskin hapları" geçiyor, büyük olasılıkla "keskin hatları/kenarları" kastedildi. -->

## 8. Gauss Filtresi

### 8.1 Bir boyutlu Gauss fonksiyonu

Defterdeki formül $\sigma = 1$ alındığı için σ'yı göstermiyordu. Hoca bunu eksik bulup tablete tam hâlini yazdı (ekrandan, 02:20:00):

$$g(x) = \frac{1}{\sqrt{2\pi\sigma^2}}\,e^{-\frac{(x-x_0)^2}{2\sigma^2}}$$

$x_0$ Gauss fonksiyonunun ortalamasıdır (mean, eğrinin tepe yaptığı nokta); σ ortalamadan sapmanın ne kadar olduğunu gösterir. Bu, eğitim hayatında çokça görülen normal dağılım, yani çan eğrisidir.

σ'nın anlamı alan üzerinden yorumlandı:

- Ortalamadan sağa ve sola σ kadar açılınca eğrinin altındaki alanın $0.34 + 0.34 = \%68$'i kapsanır.
- $\pm 2\sigma$ alınınca iki yandan %14'er alan daha eklenir; hoca toplamı %96 olarak verdi.

> **Ders sonrası not:** Hoca $\pm 2\sigma$ için %96, $\pm 3\sigma$ için %98'e varan oran söyledi. Normal dağılımda doğru değerler $\pm 2\sigma$ için yaklaşık %95.4, $\pm 3\sigma$ için yaklaşık %99.7'dir (python ile hesaplandı).

> **Hocanın vurgusu:** Bu kavramlar lisansta önemsiz görünebilir, ama yüksek lisans ve doktorada bunlar üzerinde düşünmek, önemini kavramak ve gerektiğinde değiştirmek gerekir.

### 8.2 Gauss eğrisinin çizimi ve σ'nın etkisi

Hoca önce sıfır ortalamalı Gauss fonksiyonunu $-4$'ten $4$'e birer adımla örnekleyip çizdi; sonuç kaba, köşeli bir çizim oldu (ekrandan, 02:25:00). Sonra 0.1'lik adımlarla $-5$'ten $5$'e, σ = 1 ve σ = 2 için iki ayrı eğri çizdirdi (ekrandan, 02:25:00 ve 02:35:00):

```python
import math
import matplotlib.pyplot as plt

x=np.arange(-5, 6, 0.1)
kat1=1/(math.sqrt(2*math.pi))
kat2=1/(math.sqrt(2*math.pi)*2)

k1=kat*np.exp(-(x*x)/2)
k2=kat2*np.exp(-(x*x)/(2*2*2))

plt.subplot(1,2,1)
plt.plot(x,k1)
plt.subplot(1,2,2)
plt.plot(x,k2)
```

Hoca kodu yazarken σ = 2 katsayısını önce yanlış yere koyduğunu fark edip karekökün dışına aldı ($\frac{1}{\sqrt{2\pi}\cdot 2}$, yani $\frac{1}{\sqrt{2\pi\sigma^2}}$).

<!-- BELİRSİZ: Ekrandaki kodda k1 satırında "kat" yazıyor, tanımlanan değişken "kat1"; hücrenin bu hâliyle hatasız çalışıp çalışmadığı karede anlaşılmıyor. -->

İki eğri karşılaştırıldığında:

- σ = 1: eğri yanlardan basık, tepesi yüksektir; tepe değeri yaklaşık 0.40'tır.
- σ = 2: eğri tepeden basık, yanlara açılmıştır; tepe değeri yaklaşık 0.20'dir.

Python ile kontrol: $1/\sqrt{2\pi} \approx 0.399$, $1/(2\sqrt{2\pi}) \approx 0.199$.

> **Hocanın vurgusu:** İki Gauss eğrisini şekil üzerinden karşılaştırıp yorum yapabilmek gerekir: standart sapma küçülünce ve büyüyünce eğrinin neye benzediği hayal edilebilmelidir.

### 8.3 İki boyutlu Gauss fonksiyonu

Sıfır ortalamalı iki boyutlu Gauss fonksiyonu defterde biraz genelleştirilmiş olarak verildi:

$$G(x,y) = \frac{1}{2\pi\sigma^2}\,e^{-\frac{x^2+y^2}{2\sigma^2}}$$

Hoca katsayının çok önemli olmadığını, üsteki $x^2 + y^2$ terimine dikkat edilmesi gerektiğini söyledi. $x$ ve $y$, $-5$'ten $5$'e 0.25'lik adımlarla oluşturulup `meshgrid` yapısına getirildi ve formül hesaplanarak yüzey çizdirildi. Asıl amaç şekil değil, bu katsayıları görüntü üzerinde alçak geçiren filtre olarak kullanmaktır.

### 8.4 Mozaikli görüntünün yumuşatılması

scikit-image'in `data` klasöründe hazır standart görüntüler vardır; kameraman görüntüsü (`data.camera()`) bunlardan biridir. Görüntü onar piksel atlanarak örneklendi; yaklaşık 500 piksellik kenar 50'ye indi ve görüntü mozaikli (pixelated) hâle geldi. Hoca bunun daha önce sözü edilen örtüşme (aliasing) etkisi olduğunu hatırlattı.

Bu bozulmuş görüntüye hazır konvolüsyon fonksiyonuyla önce ortalama çekirdeği, sonra Gauss filtresi uygulanarak yumuşatma yapıldı. Gauss filtresi ortalama filtresine benzer bir iş yapar ama ağırlıklı ortalama alır ve daha yumuşak sonuç verir. 3 × 3 ağırlıklı maske elle yazılabilir; farklı boyutta filtreler için ise elle sayı girmek yerine Gauss fonksiyonundan katsayı üretmek gerekir. Parlak kare görüntüsü üzerinde de σ değiştirilerek etkisi gösterildi: σ büyütülünce filtrenin boyutu ve etkisi artar.

### 8.5 σ ile maske boyutu ilişkisi

σ büyütülürse kullanılan maskenin boyutu da büyütülmelidir; aksi hâlde filtrenin yalnız bir bölümü maskeye alınmış olur.

Örnek: $-5$ ile $5$ arasında birer aralıkla örnek alınırsa, merkezle birlikte 11 örnek olur ve 11 × 11 bir maske oluşur. σ büyüdükçe Gauss dağılımı bu sınırların dışına taşar. Birer aralıkla örnekleniyorsa dağılımın tamamını temsil etmek için maske büyütülmelidir. Alternatif olarak ikişer atlayarak örnek alınıp aynı boyut korunabilir, ama o zaman σ'nın etkisi görülemez.

İdealde maske katsayılarında ortalamanın iki yanında $\pm 3\sigma$ kullanılmalıdır. σ = 2 ise $3 \times 2 = 6$ birim sola ve 6 birim sağa gidilir; merkezle birlikte en az 13 × 13 bir maske gerekir (birer birim örneklemede). İki boyutlu durumda da maske boyutu aynı bakış açısıyla belirlenir.

**Soru:** Maskenin boyutunu doğrudan filtrenin σ'sına bağlı olarak oluşturmak doğru bir yaklaşım olur mu? **Cevap:** Evet, öyle olmalıdır; bunlar birbirine kesinlikle bağlıdır. σ = 2 ise ve $\pm 3\sigma$ kullanılmak isteniyorsa, birer atlayarak örnek alındığında en az 13 × 13 maske gerekir. Aksi hâlde σ çok büyük alınsa bile çok geniş bir alana yayılan Gauss fonksiyonunun yalnız tepe kısmı kullanılmış olur. Örnekleme aralığı daha sık seçilerek de genişletme yapılabilir; ama σ = 2 ile σ = 3'ün etkisini karşılaştırmak için σ büyütüldüğünde maske de büyütülmelidir. O zaman daha geniş alandan ortalama alındığı için bulanıklığın arttığı gözlenir.

> **Hocanın vurgusu:** σ'yı büyütmek maskeyi de büyütmeyi gerektirir ve görüntüde daha geniş alandan ortalama alınması demektir; bu yüzden σ büyüdükçe bulanıklık artar. Kavramı gerçekten doğru uygulayıp uygulamadığınıza dikkat edin.

Hazır fonksiyon olarak `filters.gaussian` kullanıldı ve σ = 2 verildi. Hoca, kendi tanımladığı bir aralıkla filtreyi oluşturup sonuçları karşılaştırmanın da bir yol olduğunu söyledi.

> **Ek bilgi (derste anlatılmadı):** scikit-image'deki `filters.gaussian` fonksiyonu çekirdeği kendisi kesip oluşturur; varsayılan olarak yaklaşık $\pm 4\sigma$ genişliğe kadar örnek alır (`truncate` parametresi). Bu yüzden hazır fonksiyonda maske boyutunu elle vermek gerekmez.

## 9. Medyan Filtre

Medyan filtre ortalama filtresinden tamamen farklıdır. Ortalama filtresinin görevi de gürültüyü azaltmaktır (noise reduction), ama kenar geçişlerini de yumuşatır ve bulanıklaştırır. Alternatif olarak medyan filtre kullanılır.

Defterdeki tanıma göre medyan filtre klasik bir kenar koruyan (edge-preserving) filtredir (ekrandan, 02:40:00). Bir çekirdek ya da yapı elemanı (structuring element) içindeki pikselleri alır ve bu komşuluktaki medyan değeri döndürür. Keskin bir kenarın yakınında çok sayıda koyu ve çok sayıda açık değer, arada ise az değer bulunduğu için kenardaki medyan büyük olasılıkla ya açık ya koyu olur; böylece kenarlar yumuşatılmaz.

```python
from skimage.morphology import disk
neighborhood = disk(radius=2)  # "selem" is often the name used for "structuring element"
median = filters.rank.median(pixelated, neighborhood)
plt.imshow(median, cmap='gray')
```

Örnekte maske yarıçapı 2 olan bir disk biçimindedir. Diskin örttüğü alandaki piksel değerleri küçükten büyüğe sıralanır ve dizinin medyanı yeni parlaklık değeri olarak yazılır.

Sıralama sayesinde tuz gürültüsü denen beyaz uç değerler ve biber gürültüsü denen siyah noktalar sıralı dizinin iki ucuna itilir; medyan seçilince bu gürültülerden kurtulunur. Beyaz bir yüzeye toz yağmış gibi görünen beyaz taneler ya da karabiber ekilmiş gibi siyah noktalar bu tür gürültüdür. Kullanım alanı daha kısıtlıdır: daha çok tuz-biber gürültüsünde başarılıdır.

Derste hücre çalıştırılınca `filters` adı tanımlı olmadığı için `NameError` alındı; hoca yukarıdaki hücrelerin sırayla çalıştırılması gerektiğini söyledi.

Son olarak para görüntüsü üzerinde ortalama ve medyan filtre karşılaştırıldı. Ortalama filtresi disk boyutu 10 ile uygulandığı için görüntü çok bulanıklaştı; hoca 5'in daha makul olabileceğini söyledi. Medyan filtre sonucunda o kadar belirgin bir bulanıklık görülmedi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:44:31; ekrandan, 00:45:00): Şeker tabletleri görüntüsünün R, G, B kanalları ayrı gri görüntüler olarak çizildiğinde kırmızı kanalda beyaz görünen şekerler orijinal görüntüde hangi renge yakındır? Yeşil ve mavi kanalda beyaz görünenler? Bunu nasıl açıklarsınız?

> **Çözüm (derste verildi):** Sırasıyla kırmızı, yeşil ve mavidir. Gri gösterimde beyaz 255'e karşılık gelir; bir kanalda beyaz görünen pikseller o renk bileşeni en yüksek olan piksellerdir.

**Soru 2** (derste sözlü, 00:47:59): $Y = 0.2126R + 0.7152G + 0.0722B$ dönüşümünde yeşil neden bu kadar baskındır?

> **Çözüm (derste verildi):** İnsan gözü en fazla yeşilin tonlarını ayırt edebilir, maviyi algılamada en zayıftır; katsayılar bu algıdan gelir.

**Soru 3** (derste sözlü, 00:58:43; ekrandan, 01:00:00): $s = r^{\gamma}$ dönüşümünde $\gamma = 2.5$ eğrisi kullanılırsa $L/2$ giriş parlaklığı daha koyu bir bölgeye mi, daha açık bir bölgeye mi taşınır? $\gamma = 0.2$ için ne olur?

> **Çözüm (derste verildi):** $\gamma = 2.5$ ile $L/4$'ün altına, sıfıra yakın bir değere taşınır; görüntü koyulaşır. $\gamma = 0.2$ ile $L/2$'nin üstüne, beyaza yakın bir değere taşınır; görüntü aydınlanır.

**Soru 4** (ekrandan, 01:25:00 ve 01:30:00; derste sözlü, 01:24:43): 3 bitlik bir görüntüde $r_k = 0,\ldots,7$ için $n_k$ = 790, 1023, 850, 656, 329, 245, 122, 81'dir. Yüzdelik dağılıma bakınca görüntünün sorunu nedir? Histogram eşitleme uygulayın.

> **Çözüm (derste verildi):** Değerler sıfıra yakın bölgeye yığılmıştır (%19, %25, %21); görüntü karanlıktır. $p_r(r_k)$ = 0.19, 0.25, 0.21, 0.16, 0.08, 0.06, 0.03, 0.02; kümülatif toplam = 0.19, 0.44, 0.65, 0.81, 0.89, 0.95, 0.98, 1; 7 ile çarpılınca 1.33, 3.08, 4.55, 5.67, 6.23, 6.65, 6.86, 7; yuvarlanınca $s_k$ = 1, 3, 5, 6, 6, 7, 7, 7. Toplam piksel sayısı 4096'dır (python ile kontrol edildi).

**Soru 5** (ekrandan, 01:35:00; derste sözlü, 01:35:11): Doğru eşik $T = 95$ olan bir görüntüde eşik 25 ya da 225 seçilirse ne olur?

> **Çözüm (derste verildi):** $T = 25$'te nesne çevresindeki pikseller de beyaz olur (aşırı bölütleme, over-segmentation). $T = 225$'te nesne pikselleri arka plan sayılır (eksik bölütleme, under-segmentation).

**Soru 6** (derste sözlü, 01:53:07): Maske simetrikse (örneğin $\frac{1}{16}[1\,2\,1; 2\,4\,2; 1\,2\,1]$), konvolüsyon için maskeyi çevirmek sonucu değiştirir mi?

> **Çözüm (derste verildi):** Değiştirmez; simetrik maskede korelasyon ile konvolüsyon aynı sonucu verir.

**Soru 7** (ekrandan, 01:50:00): Ortasında tek bir 1 bulunan 5 × 5 sıfır görüntü ile $w = [1\,2\,3; 4\,5\,6; 7\,8\,9]$ arasında korelasyon ve konvolüsyon yapın.

> **Çözüm (derste verildi):** Korelasyonun kırpılmış sonucunda 1'in çevresinde $[9\,8\,7; 6\,5\,4; 3\,2\,1]$, konvolüsyonun kırpılmış sonucunda $[1\,2\,3; 4\,5\,6; 7\,8\,9]$ görülür. Konvolüsyonda maske hem alttan üste hem sağdan sola çevrildiği için birim dürtüye uygulanınca maskenin kendisi çıkar.

**Soru 8** (ekrandan, 02:00:00): 7 × 6 boyutlu, 3 bit/piksel bir görüntü matrisine (ilk satırlar 3 2 1 0 4 7 / 2 1 0 2 5 0 / 5 4 2 0 3 …) $w = \frac{1}{16}[1\,2\,1; 2\,4\,2; 1\,2\,1]$ maskesiyle dolgusuz konvolüsyon uygulanırsa çıktı boyutu ne olur? İlk iki çıktı gözünü hesaplayın.

> **Çözüm:** Çıktı 5 × 4 olur (derste verildi). İlk göz için çarpımlar $3+4+1+4+4+0+5+8+2$ diye yazıldı (derste verildi); toplam 31, sonuç $31/16 \approx 1.94$. İkinci göz $(2+2+0+2+0+4+4+4+0)/16 = 18/16 \approx 1.13$ (toplamlar ve bölme derste verilmedi, python ile kontrol edildi).

**Soru 9** (derste sözlü, 02:36:26): σ = 2 olan bir Gauss filtresi birer birim aralıkla örneklenecekse maske en az kaç × kaç olmalıdır? Maske boyutu σ'ya bağlı seçilmeli midir?

> **Çözüm (derste verildi):** $\pm 3\sigma = \pm 6$ birim ve merkez ile en az 13 × 13 olmalıdır; maske boyutu σ'ya kesinlikle bağlıdır.

## Dersin Toparlaması

Bu derste önce görüntülerin bellekte nasıl tutulduğu ele alındı: 1 bitlik ikili görüntüden 8 bitlik gri seviyeye, renk haritasıyla 8 bit/piksel saklanan indeksli görüntüden 24 bitlik gerçek renkli görüntüye. Python ve scikit-image ile görüntü okuma, dilimleme ile küçültme, çevirme ve kırpma, anti-aliasing'in etkisi, JPEG kalite faktörü, kanal ayrıştırma ve RGB'den gri seviyeye dönüşüm uygulandı. Ardından parlaklık dönüşümleri ($s = T(r)$), negatif ve gama düzeltmesi ($\gamma > 1$ koyu, $\gamma < 1$ aydınlık), histogramın yorumlanması, elle histogram eşitleme ve eşiklemedeki aşırı/eksik bölütleme ilişkisi incelendi.

İkinci bölümde uzamsal filtrelemeye geçildi. Alçak geçiren filtrenin bulanıklaştırma etkisi, filtre maskesi, ortalama ve ağırlıklı ortalama maskeleri, korelasyon ile konvolüsyonun farkı (maskenin çevrilmesi) ve dolgusuz konvolüsyonda çıktının küçülmesi kâğıt üzerinde gösterildi. Gauss filtresinde σ'nın eğri şekline, maske boyutuna ($\pm 3\sigma$) ve bulanıklığa etkisi tartışıldı. Son olarak sıralamaya dayalı, kenar koruyan ve tuz-biber gürültüsünde etkili medyan filtre ortalama filtresiyle karşılaştırıldı. Hoca, verilen kodlarda küçük değişiklikler yaparak sonuçları denemeyi ve histogram eşitleme kodunu kendileri yazmayı önerdi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
