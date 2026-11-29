# Ders 5 Genişletilmiş Notu: Matematiksel Morfoloji, Hough Dönüşümü ve Daugman'ın İntegro-Diferansiyel Operatörü

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Planı
- 2. İkili Görüntü Morfolojisi ve Yapılandırma Elemanı
- 3. Aşındırma (Erosion)
- 4. Yayma (Dilation)
- 5. Açma (Opening) ve Kapama (Closing)
- 6. Morfolojik İşlemlerin Uygulamaları
- 7. Python Uygulaması
- 8. Gri Seviye Görüntülerde Morfoloji
- 9. Hough Dönüşümü
- 10. Hesse Normal Formu
- 11. Hough Dönüşümü ile Doğru Bulma: Akümülatör ve Oylama
- 12. Hough Dönüşümü ile Çember Bulma
- 13. Daugman'ın İntegro-Diferansiyel Operatörü
- 14. Kısmen Kapalı Gözler İçin İyileştirme
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Planı

Önceki derste keskinleştirme, kenar bulma, eşikleme ve bağlantılı bileşen etiketleme işlenmişti. Bu derste önce ikili (binary) görüntüler üzerinde matematiksel morfoloji işlemleri, ardından gri seviye görüntülerde benzer işlemler anlatıldı. Dersin ikinci yarısında bir görüntüdeki doğruları ve çemberleri bulmaya yarayan Hough dönüşümü (Whisper'da "half transform" diye geçiyor) ve ondan esinlenen Daugman'ın integro-diferansiyel operatörü işlendi.

Hoca bu yöntemlerin öznitelik mühendisliği (feature engineering) döneminden kalma olduğunu, ama içlerindeki matematiğin hâlâ değerli olduğunu söyledi. Öznitelik mühendisliği bu ve sonraki derste tamamlanacak, ardından evrişimli sinir ağlarına (CNN) geçilecek. Anlatımın önemli bir kısmı tablet üzerinde slaytlara ve boş sayfalara çizim yapılarak yürütüldü.

## 2. İkili Görüntü Morfolojisi ve Yapılandırma Elemanı

İkili morfoloji işlemlerinin iki girdisi vardır: ikili bir görüntü $B$ ve bir yapılandırma elemanı (structuring element) $S$. Slayttaki maddeler şunlardır (ekrandan, 00:40:00):

- $S$ genellikle daha küçük bir ikili görüntüdür.
- $S$ daire, kare gibi herhangi bir şekilde olabilir.
- $S$ ikili görüntünün üzerinde bir sonda (probe) gibi davranır.
- $S$'nin bir pikseli merkez (origin) olarak seçilir.

Yapılandırma elemanının içindeki katsayılar da ikilidir. Elemanın simetrik bir yapıda olması ve bir merkez noktasının bulunması istenir, çünkü işlem her konumda merkez piksel için bir çıktı üretir.

Örnek yapılandırma elemanları: üç satır beş sütundan oluşan, içi 1'lerle dolu dikdörtgen; içi dolu disk; halka (ring); artı biçimli eleman; içi tümüyle dolu 3x3 kare; ince bir çubuk; elmas (diamond) biçimli eleman. Slaytta boş bırakılan gözlerin 0 olduğu belirtilir ("blanks represent zeros"). Şekil ne olursa olsun eleman dikdörtgen bir matrisin içine yerleştirilir ve bir merkez tanımlanır; bütün işlemler bu matrisle yapılır.

Matematiksel morfolojide iki temel işlem vardır: aşındırma (erosion) ve yayma (dilation). Açma ve kapama bu iki işlemden türetilir.

## 3. Aşındırma (Erosion)

### 3.1 Tanım ve çalışma mantığı

Slayttaki başlık "Erosion is a shrinking or thinning operation" şeklindedir; aşındırma nesneleri küçülten, incelten bir işlemdir (ekrandan, 00:15:00). Aynı slaytta halter (dumbbell) biçimli bir $A$ kümesi, artı biçimli bir $B$ yapılandırma elemanı, kümenin arka plan pikselleriyle çevrelenmiş dikdörtgen hali, elemanın dikdörtgen dizi hali ve işlem sonucu gösterilir (Şekil 9.3).

Çalışma mantığı şöyledir: yapılandırma elemanının merkezi görüntüde 1 olan bir piksele oturtulur. Elemanın 1 olan gözlerinin altındaki görüntü pikselleri ile elemanın gözleri arasında AND işlemi yapılır. Artı biçimli elemanda beş göz 1'dir, dolayısıyla beş karşılaştırma yapılır. Bunların hepsi 1 verirse piksel aşınmaz ve 1 olarak kalır. Biri bile 0 verirse, yani elemanın bir gözü arka plana düşerse, piksel aşınır ve 0 olur.

Halterin sol üst köşesindeki bir piksele elemanın merkezi oturtulduğunda elemanın batı (ve kuzey) gözleri arka plana düşer; AND sonucu 0 olduğu için bu piksel çıktıda arka plan olur. Halterin iç kısmındaki bir pikselde elemanın bütün gözleri 1'lerle örtüşür ve piksel korunur. Sonuçta halterin kenarları bir piksel aşınır, ortadaki bağlantı daha incelir.

> **Hocanın vurgusu:** Aşındırma basit bir AND işlemiyle ifade edilebilir; akılda kalması gereken budur. Slaytlardaki renkler tutarsız görünebilir; renklere değil 0 ve 1'lere odaklanın. 1 beyaz ön plan, 0 siyah arka plan diye düşünün.

### 3.2 Ölçekli aşındırma örnekleri

Slaytta $d \times d$ boyutlu bir kare $A$ kümesi ve $d/4 \times d/4$ boyutlu kare bir $B$ yapılandırma elemanı verilir (ekrandan, 00:20:00, Şekil 9.4). Elemanın kenarı $d/4$ olduğu için merkezi kenardan $d/8$ uzaktadır. Eleman karenin içinde tamamen kalabildiği konumlarda merkezi en fazla kenardan $d/8$ içeriye kadar yaklaşabilir. Bu yüzden kare her kenarından $d/8$ aşınır:

$$d - 2\cdot\frac{d}{8} = \frac{3d}{4}$$

Sonuç $3d/4 \times 3d/4$ boyutlu bir karedir; slaytta dıştaki kesikli çizgi özgün kareyi gösterir.

Aynı kare bu kez genişliği $d/4$, yüksekliği $d$ olan bir çubukla aşındırılırsa, çubuk karenin içine dikey yönde yalnız tam ortada sığar (merkezi karenin dikey ortasındadır). Yatayda ise yine her kenardan $d/8$ içeride kalır. Sonuç $3d/4$ uzunluğunda yatay bir çizgidir; çizginin solunda ve sağında $d/8$, üstünde ve altında $d/2$ boşluk kalır (ekrandan, 00:20:00).

### 3.3 Görüntü bileşenlerini silmek için aşındırma

Slaytta 486x486 boyutlu bir ikili görüntü verilir ("wirebond mask"); hoca bunu baskılı bir devrenin arka yüzü olarak tanıttı. Görüntü 11x11, 15x15 ve 45x45 boyutlu kare yapılandırma elemanlarıyla aşındırılır. Eleman büyüdükçe ince çizgiler kaybolur; en büyük elemanla yalnız ortadaki büyük beyaz bölgenin bir parçası kalır. Bu, özgün görüntüdeki merkezdeki beyaz alanın epey büyük olduğunu gösterir: her yandan aşındığı halde hâlâ çıktıya taşınabilmiştir.

## 4. Yayma (Dilation)

### 4.1 Tanım ve çalışma mantığı

Slayttaki başlık "Dilation grows or thickens objects in a binary image" şeklindedir; yayma nesneleri büyütür, kalınlaştırır (ekrandan, 00:25:00).

Yaymada yapılandırma elemanının merkezi yine görüntüde 1 olan bir piksele oturtulur ve elemanın kapladığı bölgenin tamamı 1 ile doldurulur. Bu, arka plandaki görüntüyle bir OR işlemi gibi düşünülebilir: elemanın gözleri 1 olduğu için OR sonucu her zaman 1'dir. Slayttaki tanım da bunu söyler: elemanın merkezi bir 1 pikseline her değdiğinde kaydırılmış elemanın tamamı, başlangıçta sıfırlarla dolu olan çıktı görüntüsüne OR'lanır (ekrandan, 00:30:00).

Hoca yaymayı şöyle benzetti: $A$ matrisinde bir buz kütlesi var; eriyince suyu etrafına yayılır. Yayma işlemi de nesnenin etrafına doğru bir genişleme yaratır.

> **Hocanın vurgusu:** Yaymanın sembolü ($\oplus$) XOR operatörüne benziyor; dikkat, morfolojide bu sembol yayma işlemini gösterir.

### 4.2 Ölçekli yayma örnekleri

$d \times d$ kare, $d/4 \times d/4$ kare elemanla yayılırsa her kenardan $d/8$ büyür; sonuç kenarı $d + d/4 = 5d/4$ olan bir karedir. Aynı kare genişliği $d/4$, yüksekliği $d$ olan çubukla yayılırsa üstten $d/2$, alttan $d/2$, soldan ve sağdan $d/8$ büyür (ekrandan, 00:25:00, Şekil 9.6).

### 4.3 Soru-cevap

**Soru:** Yaymada hangi matematiksel işlemi yapıyoruz?
**Cevap:** OR işlemi. Girişler $(0,0)$, $(0,1)$, $(1,0)$, $(1,1)$ olduğunda OR yalnız $(0,0)$ için 0, diğerleri için 1 verir. Arka planda 0 da olsa 1 de olsa elemanın kapladığı göz 1 yapılır. Yapılandırma elemanının yalnız merkezi görüntünün 1 olan bir pikseliyle örtüştürülür, elemanın diğer gözleri 1 ile doldurulur.

### 4.4 Taranmış metin örneği

Bir metin tarayıcıdan geçirildiğinde bazı bölümler net çıkmayabilir; büyütülünce örneğin "e" ve "a" harflerinin gövdesinde kopukluklar görülür. Kötü taranmış böyle bir görüntüde, artı biçimine benzeyen bir yapılandırma elemanıyla yayma yapıldığında harflerin üzerindeki kopuk bölgeler kapanır.

### 4.5 Matris üzerinde yayma örneği

Slaytta 8x8 bir ikili görüntü $B$ ile içi 1'lerle dolu 3x3 kare yapılandırma elemanı $S$ verilir ve $B \oplus S$ sonucu gösterilir (ekrandan, 00:30:00). Hoca elemanın merkezini görüntünün 1 olan bir pikseline oturtup çevresindeki 3x3 bölgeyi 1 ile doldurdu, sonra elemanı bir sonraki 1 pikseline kaydırarak aynı işlemi tekrarladı. Bu işlem giriş görüntüsünün her 1 pikseli için yapılır. Görüntünün dışına taşan gözler atılır. Sonuçta nesnenin etrafına bir piksel kalınlığında bir kuşak eklenir. Giriş ve çıkış matrisleri Örnek Sorular bölümündedir.

## 5. Açma (Opening) ve Kapama (Closing)

Açma ve kapama tümüyle aşındırma ve yaymadan türetilmiş iki işlemdir.

### 5.1 Açma

Açmada $A$ giriş görüntüsüne önce aşındırma, sonra yayma uygulanır:

$$A \circ B = (A \ominus B) \oplus B$$

Açma iki nesneyi birbirine bağlıyormuş gibi görünen ince, dar bağlantıları koparır. Bu bağlantılar gürültüden kaynaklanabilir ve gerçekte görüntüde olmamaları gerekir. Ayrıca nesnenin üzerindeki ince çıkıntıları (protrusion) yumuşatır. Bunun için aşındırma gerekir; ama aşındırma görüntüde çok kayba yol açtığı için ardından hafif bir yayma ile daha temiz bir çıktı elde edilir.

### 5.2 Kapama

Kapamada sıra terstir: önce yayma, sonra aşındırma uygulanır:

$$A \bullet B = (A \oplus B) \ominus B$$

Kapama dar kopuklukları birleştirir ("generally fuses narrow breaks"). Birbirine bağlı olması gereken iki parça, örneğin taranmış "e" harfinin gövdesindeki kopuk parçalar, birleştirilir. Görüntüdeki küçük boşluklar temizlenir ve kontürdeki boşluklar doldurulur.

> **Ders sonrası not:** Hoca kapamayı anlatırken bir yerde "önce bir dilation, arkasından bir opening işlemi" dedi; aynı anlatımın sonunda doğrusunu da söyledi: kapamada önce yayma, sonra aşındırma yapılır.

> **Hocanın vurgusu:** Sembolleri ezbere bilmenize gerek yok; ama hangi işlemin önce yapıldığını bilin. Açmada önce aşındırma sonra yayma, kapamada tersi.

## 6. Morfolojik İşlemlerin Uygulamaları

### 6.1 Tıbbi görüntü örneği

Morfolojik işlemler ilk zamanlarda tıbbi görüntü analizinde kullanılmıştır. Bir BT kesitine önce eşikleme uygulanır, ardından morfolojik bir işlemle küçük bölgeler temizlenir ve görüntüde yalnız ana yapılar bırakılır.

### 6.2 Endüstriyel dişli denetimi

Hoca kendisinin çok ilgisini çektiğini söylediği endüstriyel bir uygulamayı anlattı. Bir fabrika dişli üretmektedir ve üretilen dişlilerin bazı dişleri kırık çıkabilmektedir. Üretim bandındaki görüntüler taranarak bu kırıklar tümüyle morfolojik işlemlerle bulunur. Slayttaki adımlar şunlardır (ekrandan, 00:35:00):

- a) Özgün görüntü $B$: siyah arka plan üzerinde, her birinde dört vida deliği olan iki beyaz dişli.
- b) $B_1 = B \ominus \text{hole\_ring}$: delik halkası biçimli bir elemanla aşındırma; sonuçta yalnız vida deliklerinin merkezleri birer nokta olarak kalır.
- c) $B_2 = B_1 \oplus \text{hole\_mask}$: delik maskesiyle yayma; merkez noktaları delik boyutuna büyütülür.
- d) $B_3 = B \text{ OR } B_2$: özgün görüntü ile $B_2$ OR'lanır; vida delikleri doldurulmuş olur.

Amaç nesnenin içindeki ayrıntıları yok etmektir. Hoca sonraki adımları şöyle anlattı: dolu dişlinin sınırı (border) çıkarılır; bu sınır ile giriş görüntüsü $B$ arasında AND işlemi yapılarak yalnız dişlerin olduğu bölgeler görünür hale getirilir; elde edilen ince bölgeler bir yayma ile tamamlanır; sonuçta yalnız kopuk olan, yani dişin kırık olduğu iki bölge işaretlenir. <!-- BELİRSİZ: (d) adımından sonraki işlemlerin slaytı karelerde görülmedi; sıralama yalnız altyazıdan aktarıldı. -->

> **Hocanın vurgusu:** Bu uygulamada arka planın siyah, ön plandaki nesnenin beyaz olduğuna dikkat edin; operatörler ters durumda (beyaz arka plan, siyah nesne) beklenen şekilde çalışmaz.

Hoca bunun çok eski bir çalışma olduğunu, yalnız morfolojik işlemlerle böyle bir sonuca ulaşılmasının morfolojinin başarısını gösteren güzel bir örnek olduğunu söyledi.

### 6.3 Sınır çıkarma

Morfolojik işlemlerle sınır çıkarma (boundary extraction) da yapılabilir; böylece bir nesnenin sınır çizgileri bulunur.

> **Ek bilgi (derste anlatılmadı):** Sınır çıkarma ders kitaplarında genellikle $\beta(A) = A - (A \ominus B)$ biçiminde tanımlanır: kümeden aşındırılmış hali çıkarılınca yalnız bir piksel kalınlığında kenar kalır.

## 7. Python Uygulaması

Hoca morfoloji işlemlerini bir Jupyter defterinde gösterdi. Hazır aşındırma ve yayma fonksiyonları kullanıldı.

### 7.1 Parlak kare üzerinde aşındırma

5x5'lik bir matris oluşturuldu; ortasında 3x3'lük beyaz (1) bir bölge, çevresinde sıfırlardan oluşan siyah bir kuşak vardır. Bu sentetik görüntüye 3x3'lük kare yapılandırma elemanıyla aşındırma uygulandı. Hoca sonucu öğrencilere sordu; bir öğrenci yalnız ortadaki noktanın kalacağını söyledi. Çıktıda gerçekten yalnız merkezde tek bir beyaz piksel kaldı. Bu soru Örnek Sorular bölümünde çözümüyle verilmiştir.

### 7.2 Gri seviye görüntüde aşındırma ve yayma

Defterin gri seviye bölümünde şu kod çalıştırıldı (ekrandan, 00:45:00):

```python
selem = disk(6);
eroded = erosion(image, selem)
plt.subplot(1,3,1)
plt.imshow(image,cmap='gray')

plt.subplot(1,3,2)
plt.imshow(eroded,cmap='gray')

dilate = dilation(image, selem)
plt.subplot(1,3,3)
plt.imshow(dilate,cmap='gray')
```

Ekranda özgün görüntü, aşındırılmış görüntü ve yayılmış görüntü yan yana çizildi. Aşındırılan görüntüde koyu bölgeler genişler ve görüntü koyulaşır; yayılan görüntüde açık bölgeler genişler.

> **Ek bilgi (derste anlatılmadı):** `disk`, `erosion` ve `dilation` adları scikit-image kütüphanesindeki `skimage.morphology` modülünün fonksiyonlarıyla aynıdır; içe aktarma satırı karede görülmedi.

## 8. Gri Seviye Görüntülerde Morfoloji

Gri seviye görüntülerde $f(x)$ görüntüyü, $b(x)$ yapılandırma elemanını gösterir. Eleman giriş görüntüsünün üzerine yerleştirildiğinde merkez piksele, elemanın kapladığı bölgedeki değerlerden biri yazılır. Hoca önce en büyük değer dedi, sonra düzeltti: aşındırmada en küçük değer seçilir, çünkü aşındırma görüntüyü koyulaştırır. Slayttaki ifadede "inf" (infimum, en küçük değer) geçtiğini doğruladı. Yaymada ise en büyük değer seçilir. <!-- BELİRSİZ: gri seviye aşındırma/yayma formülünün slaytı karelerde görülmedi. -->

Slayttaki örnekte çapı 6 olan disk biçimli bir yapılandırma elemanı kullanılmıştır; aşındırılan görüntü koyulaşmış, yayılan görüntü açılmıştır.

Bu işlem sıralama tabanlı (order statistic) bir filtredir. Medyan filtresinde maskenin kapladığı bölgedeki yoğunluk değerleri küçükten büyüğe dizilip ortadaki değer çıktı olarak veriliyordu. Gri seviye aşındırma ortadaki değer yerine en küçüğünü seçmektir; bu yüzden minimum filtresi diye de anılır. Yayma ise en büyüğünü seçer ve maksimum filtresi diye anılır.

Hoca bu işlemlerin çok basit, işe yaramaz gibi görünebileceğini, ama bazen hiç beklenmedik şekilde iyi sonuç verebileceğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Düz (flat) bir yapılandırma elemanı için gri seviye aşındırma genellikle $(f \ominus b)(x,y) = \min_{(s,t) \in b} f(x+s, y+t)$, yayma ise $(f \oplus b)(x,y) = \max_{(s,t) \in b} f(x-s, y-t)$ biçiminde yazılır.

## 9. Hough Dönüşümü

Hough dönüşümünün amacı bir görüntüde doğruları (straight line detection), çemberleri (circle detection) ya da başka biçimleri bulmaktır.

Slayttaki maddeler şunlardır:

- Hough dönüşümü kenar bulmadan sonra uygulanır. Bir görüntüde bir doğru ya da başka bir şekil bulunacaksa önce şekli tanımlayan kenarların bir kenar bulma algoritmasıyla ortaya çıkarılmış olması gerekir.
- Görüntüdeki belirli bir şeklin eğrilerini ayırmaya yarayan bir tekniktir.
- Klasik Hough dönüşümü doğru, çember, parabol, elips gibi düzenli eğrileri bulabilir.
- Eğrinin parametrik bir biçimde tanımlanabilmesi gerekir. Önce aranan doğrunun ya da çemberin parametrik formu ortaya konur, arama ona göre yapılır.

Avantajları:

- Görüntüdeki boşluklara toleranslıdır ("tolerant of gaps"): kenar bulma sonrası doğru parçalı, kopuk çıksa bile bulunabilir.
- Gürültüden görece az etkilenir: kenar bulmadan sonra kalan fazladan noktalar sonucu bozmaz.
- Örtüşmeden (occlusion) etkilenmez: doğrunun üzerine örneğin bir daire binse bile doğru bulunabilir.

Hoca bunun eski bir teknik olduğunu, doğru ve çember bulmanın bugün derin öğrenmeyle de yapılabileceğini, ama yöntemi içindeki matematik öğrenilsin diye anlattığını söyledi.

## 10. Hesse Normal Formu

### 10.1 Eğim-kesişim gösteriminin sorunu

Bir doğru $y = mx + c$ denklemiyle yazılabilir. Slayttaki uyarı: bu gösterim dikey doğrularda başarısız olur ("This representation fails in case of vertical lines") (ekrandan, 01:05:00).

Hoca bunu örneklerle gösterdi:

- $y = 3x + 2$: $x = 0$ için $y = 2$; $y = 0$ için $x = -2/3$. Bu doğru $m = 3$, $c = 2$ ile yazılır.
- $y = 5$: yatay bir doğrudur; $m = 0$, $c = 5$ ile yazılır.
- $x = 3$: dikey bir doğrudur. Bu doğru $y = mx + c$ biçiminde yazılamaz; $m$ ve $c$ bulunamaz.

Bu yüzden doğruyu göstermek için başka bir matematiksel form, Hesse normal formu kullanılır.

### 10.2 Türetme

Hoca türetmeyi bir Word belgesindeki çizim üzerinde yaptı (ekrandan, 01:10:00 ve 01:15:00). Bir $L_1$ doğrusu $x$ eksenini $A$ noktasında, $y$ eksenini $B$ noktasında kessin. Orijinden geçen ve doğruya dik olan doğrunun $L_1$'i kestiği nokta $L$ olsun. $L$'nin orijine uzaklığı $p$, $OL$ dikmesinin $x$ ekseniyle yaptığı açı $\alpha$'dır.

$OLA$ üçgeninde komşu dik kenar $p$, hipotenüs $OA$'dır:

$$\cos\alpha = \frac{p}{OA} \quad\Rightarrow\quad OA = \frac{p}{\cos\alpha}$$

$OLB$ üçgeninde $B$ köşesindeki açı da $\alpha$'dır ($O$'daki açı $90^\circ - \alpha$, $L$'deki açı $90^\circ$ olduğu için). Karşı dik kenar $p$, hipotenüs $OB$'dir:

$$\sin\alpha = \frac{p}{OB} \quad\Rightarrow\quad OB = \frac{p}{\sin\alpha}$$

Eksenleri $A$ ve $B$'de kesen doğrunun denklemi $\dfrac{x}{OA} + \dfrac{y}{OB} = 1$ şeklindedir. $OA$ ve $OB$ yerine yazılırsa:

$$\frac{x}{p/\cos\alpha} + \frac{y}{p/\sin\alpha} = 1 \quad\Rightarrow\quad x\cos\alpha + y\sin\alpha = p$$

Bu, doğrunun Hesse normal formudur. Literatürde $p$ yerine $\rho$ ya da $r$, $\alpha$ yerine $\theta$ da kullanılır; slayttaki biçim $x\cos(\theta) + y\sin(\theta) = r$ şeklindedir (ekrandan, 01:05:00). Her doğru için, o doğruya dik olan ve orijinden geçen dikme çizilir; dikmenin yatay eksenle açısı ve uzunluğu doğruyu tanımlar.

### 10.3 Dikey doğru örneği

Hoca $x = 3$ doğrusu için $\alpha$ ve $p$'nin ne olduğunu sordu. Bir öğrenci $p = 3$ dedi; $\alpha$ için önce yanlış bir cevap geldi, sonra doğru cevap $\alpha = 0$ verildi (ekrandan, 01:15:00). Yerine yazılınca:

$$x\cos 0 + y\sin 0 = 3 \quad\Rightarrow\quad x\cdot 1 + y\cdot 0 = 3 \quad\Rightarrow\quad x = 3$$

Böylece dikey doğru Hesse normal formunda sorunsuz yazılır.

**Soru:** Bu dönüşümü neden yapıyoruz?
**Cevap:** Bir doğruyu ifade etmek için kullanılan denklemin, yapılacak işe uygun olması gerekir. Hough dönüşümünde bu formun avantajı oylama aşamasında görülür.

## 11. Hough Dönüşümü ile Doğru Bulma: Akümülatör ve Oylama

### 11.1 Parametre uzayı

$y = mx + c$ gösteriminde doğruyu tanımlamak için $m$ ve $c$ bilinmelidir. Hesse normal formunda da iki parametre vardır: $\theta$ açısı ve $\rho$ (ya da $r$) uzaklığı. Bu iki parametre sınırlıdır (bounded): $\theta$ $0$ ile $180^\circ$ arasında değer alır; $\rho$'nun alabileceği en büyük değer de görüntünün boyutlarından tahmin edilebilir.

Akümülatör iki boyutlu bir matristir: bir eksenine $\rho$'nun alabileceği bütün değerler, diğer eksenine $\theta$'nın alabileceği bütün değerler yerleştirilir. Matrisin gözlerine oy atılır; en çok oy alan göz, doğruyu oluşturan $\rho$ ve $\theta$ değerlerini verir. Slayttaki şekilde özgün koordinat düzlemindeki üç noktanın Hough düzleminde üç eğriye dönüştüğü ve bu eğrilerin tek bir noktada kesiştiği gösterilir (ekrandan, 01:05:00).

### 11.2 Üç noktalı örnek

Hoca Wikipedia'dan alınmış bir örneği anlattı (ekrandan, 01:20:00). Bir doğru üzerinde üç nokta vardır ve amaç bu doğrunun $\rho$ ve $\theta$ değerlerini bulmaktır. Açı $30^\circ$'lik adımlarla örneklenir: $0, 30, 60, 90, 120, 150$. $180^\circ$ yeniden $0^\circ$ ile aynı doğruyu verdiği için alınmaz.

Bir noktadan farklı açılarda sonsuz sayıda doğru geçebilir; burada her noktadan yalnız bu altı açıda doğru geçirilir. Örneğin birinci noktadan geçen $0^\circ$'lik doğru dikeydir (önceki $x = 3$ örneği gibi) ve uzaklığı 40 pikseldir. $30^\circ$'lik doğrunun dikmesinin uzunluğu 69,6 pikseldir. Bu hesap her açı için yapılır ve tabloya yazılır; aynı işlem ikinci ve üçüncü nokta için de tekrarlanır. Noktanın $x$ ve $y$ değeri ile açı bilindiği için $\rho$ doğrudan hesaplanır. Slayttaki tablolar şunlardır:

| Açı ($\theta$) | Nokta 1, $\rho$ | Nokta 2, $\rho$ | Nokta 3, $\rho$ |
|---|---|---|---|
| 0 | 40 | 57,1 | 74,6 |
| 30 | 69,6 | 79,5 | 89,6 |
| 60 | 81,2 | 80,5 | 80,6 |
| 90 | 70 | 60 | 50 |
| 120 | 40,6 | 23,4 | 6,0 |
| 150 | 0,4 | −19,5 | −39,6 |

Diğer açılarda değerler birbirinden çok farklıdır (ör. $0^\circ$ için 40, 57,1, 74,6), ama $60^\circ$ için üç noktanın $\rho$ değerleri neredeyse aynıdır: yaklaşık 80.

> **Ders sonrası not:** Tablodaki değerler $\rho = x\cos\theta + y\sin\theta$ ile python'da yeniden hesaplandı. Nokta 2 ve 3'ün bütün değerleri tutuyor. Nokta 1'in $0^\circ$ ve $90^\circ$ değerlerinden ($x = 40$, $y = 70$) $60^\circ$ için $\rho = 20 + 60{,}6 = 80{,}6$ çıkıyor; slayttaki 81,2 büyük olasılıkla kaynak şekildeki küçük bir hatadır. Hoca anlatırken bu değeri bir yerde 82, bir yerde 81 diye okudu. Sonuç değişmez: $60^\circ$'de üç değer de yaklaşık 80'dir.

### 11.3 Oylama

Akümülatör matrisinin satırları $\theta$ değerleridir (altı satır: 0, 30, 60, 90, 120, 150). Sütunlar $\rho$ değerleridir; $\rho$ ekseni 10'luk aralıklara bölünür (10-20, 20-30, ...) ve hesaplanan en büyük değere (örneğin 150'ye) kadar uzanır. Başlangıçta bütün gözler sıfırdır.

Tablodaki her satır bir oy demektir. Birinci nokta için $0^\circ$ satırında $\rho = 40$ gözünün değeri bir artırılır; $30^\circ$ satırında 69,6'nın düştüğü gözün değeri bir artırılır; diğer açılar için de böyle devam edilir. Üç noktanın hepsi $\theta = 60^\circ$, $\rho \approx 80$ gözüne oy verdiği için en çok oyu bu göz alır. Gerçek bir görüntüde doğrunun üzerinden yüzlerce nokta geçer ve hepsi akümülatöre oy atar; doğru açıdaki göz en fazla oyu alır. Hough dönüşümü böylece doğrunun $\theta$ ve $\rho$ değerlerini bularak doğruyu matematiksel olarak ifade eder.

Bir öğrenci, hocanın tahtaya en çok oyu alan göz için $\theta = 30$ yazdığını fark etti; hoca doğrusunun $\theta = 60^\circ$ olduğunu onayladı.

**Soru:** Oylama mantığını bir daha anlatabilir misiniz?
**Cevap:** Ekranda doğrunun nerede olduğunu biz görüyoruz, ama bilgisayarın bulması gerekiyor. Bu yüzden doğru üzerindeki her nokta ayrı ayrı ele alınır ve her noktadan altı farklı açıda doğru çizilir. Tablodaki renkler şekildeki doğruların renklerine karşılık gelir. Örneğin birinci noktadan geçen $30^\circ$'lik doğruya orijinden bir dikme çizildiğinde dikmenin yatay eksenle açısı $30^\circ$, uzunluğu 69,6 pikseldir. Bu hesap bütün açılar ve bütün noktalar için yapılır ve her sonuç akümülatördeki ilgili göze bir oy ekler. Doğru denklemi $x\cos\theta + y\sin\theta = \rho$ olduğundan, üç noktadan geçen doğrunun parametreleri en çok oyu alan göz olan $\theta = 60^\circ$, $\rho \approx 80$ değerleridir.

### 11.4 Hesaplama yükü

Örnekte açı $30^\circ$ adımlarla örneklendi. Daha hassas bir sonuç için açı belki $5^\circ$ adımlarla örneklenmelidir; bu da bilgisayara çok fazla işlem yükü getirir. Yine de bu yöntem vaktiyle çok kullanılan yöntemlerden biriydi.

## 12. Hough Dönüşümü ile Çember Bulma

Çember bulmak için önce çemberin parametrik denklemi yazılır:

$$(x - a)^2 + (y - b)^2 = r^2$$

Burada $(a, b)$ çemberin merkezi, $r$ yarıçapıdır. $a = b = 0$ alınırsa orijin merkezli, $r$ yarıçaplı bir çember elde edilir. Doğru bulmada akümülatör iki boyutluydu; çemberde üç parametre ($a$, $b$, $r$) olduğu için akümülatörün üç boyutlu olması gerekir ve oylama bu üç boyutlu matris üzerinde yapılır.

Slayttaki örnekte metal paraların bulunduğu bir görüntüde önce Canny kenar bulucuyla kenarlar belirlenir, sonra Hough dönüşümüyle çemberler bulunur. Hoca bu işlemin çok maliyetli olduğunu, işlem karmaşıklığının yüksek ve çok zaman alıcı olduğunu vurguladı.

## 13. Daugman'ın İntegro-Diferansiyel Operatörü

### 13.1 Amaç

Daugman (Whisper'da "Dogman" diye geçiyor) bu operatörü iris tespiti için geliştirmiştir. Biyometrik tanıma için çekilmiş bir göz görüntüsünde irisi gözün beyazından ayırabilecek bir çember oturtulmaya çalışılır. Slayttaki ifadeye göre operatör dairesel iris ve göz bebeği bölgelerini ve ayrıca üst ve alt göz kapaklarının yaylarını bulmak için kullanılır (ekrandan, 01:40:00). Hoca operatörün Hough dönüşümünden esinlendiğinin açık olduğunu, bu yüzden konuyu hemen onun ardından anlattığını söyledi. Aynı matematik yalnız iris bölütlemede değil, tıbbi görüntülerde omuz başı gibi yuvarlak kemikleri bölütlemede de kullanılabilir; öğrenilen bir matematik farklı alanlara uygulanabilir.

### 13.2 Denklem

Slayttaki denklem şudur (ekrandan, 01:40:00):

$$\max_{(r, x_0, y_0)} \left| G_\sigma(r) * \frac{\partial}{\partial r} \oint_{r, x_0, y_0} \frac{I(x,y)}{2\pi r}\, ds \right|$$

Burada $I(x,y)$ göz görüntüsü, $r$ yarıçap, $G_\sigma(r)$ Gauss yumuşatma fonksiyonu ve $s$ çemberin konturudur.

### 13.3 Denklemin içten dışa okunması

Hoca denklemi en içteki integralden başlayarak anlattı.

**İntegral ve normalizasyon.** İntegralde Hough dönüşümünün üç parametresi vardır: çemberin merkezi $(x_0, y_0)$ ve yarıçapı $r$. Görüntüde gözün merkezi de yarıçap da bilinmez; ikisi de aranarak bulunur. Görüntünün biyometrik bir göz fotoğrafı olduğu biliniyorsa merkezin olabileceği alan aşağı yukarı tahmin edilebilir. Hoca, bütün pikselleri merkez adayı saymak yerine görüntüyü satır ve sütun doğrultusunda 3x3 bölgeye bölüp merkezi ortadaki bölgede aradığını anlattı (ekrandan, 01:45:00). Yarıçap da görüntünün ölçeği bilindiği için bir aralığa sıkıştırılabilir, örneğin 20 ile 100 piksel arası.

Merkezi $(x_0, y_0)$, yarıçapı $r$ olan çemberin üzerinden geçtiği bütün piksellerin parlaklık değerleri üst üste toplanır; integral burada toplama demektir. Çember koyu göz bebeği ya da iris içindeyken değerler sıfıra yakındır ve toplam küçük olur. Çember koyu bölgenin dışına çıkıp gözün beyazına geldiğinde, beyaz pikseller 255 civarında olduğu için toplam birden artar. Çember büyüdükçe çevresi de uzadığı için toplam çevre uzunluğuna, yani $2\pi r$'ye bölünerek normalize edilir.

**Türev.** $\partial/\partial r$ ifadesi, yarıçap değiştirildiğinde ardışık toplamların farkının alınması demektir. Doğru merkezde yarıçap $r_1, r_2, r_3, r_4, \ldots$ diye büyütülür ve her çember için normalize toplam alınır (ekrandan, 01:50:00). Ardışık yarıçaplar arasındaki fark en büyük olduğunda, aranan gözün merkezi ve yarıçapı bulunmuş olur. Bu, çemberin koyudan açığa geçtiği yerdir.

**Gauss yumuşatma.** İnsan gözü tam simetrik değildir. Doğru merkezden çizilen bir çember ile bir sonraki çember milim farkla birbirine çok yakın, ikisi de büyük sonuçlar verebilir. Bu yüzden farklı yarıçaplar için alınan türevler bir Gauss fonksiyonuyla yumuşatılır (bir evrişim, $*$). Sigma çok büyük değildir; üç dört fark üzerinde çalışan bir Gauss yumuşatmasıyla doğru nokta bulunmaya çalışılır.

**Maksimum.** Bu ifadeyi en büyük yapan $r$, $x_0$ ve $y_0$ değerleri aranır.

> **Hocanın vurgusu:** Burada hikaye gibi anlatılan şeyi Daugman matematik diliyle yazmıştır. Hough dönüşümünü bilmek bu denklemi anlamayı çok kolaylaştırır. Lisansüstü öğrencilerin bir konuyu matematik diliyle ifade edebilmesi çok önemlidir.

### 13.4 Soru-cevaplar

**Soru:** Merkez noktası doğru olmasa bile çember büyüdükçe beyaz bölgeye geçilince toplamda bir sıçrama olmaz mı? Örneğin sağ üstte bir merkez seçsek, göz bebeğinin dışına çıkınca yine beyaz bölgeye geleceğiz.
**Cevap:** Olur, ama doğru merkezdeki kadar büyük olmaz. Yanlış bir merkezden çizilen çemberlerin bir yarısı koyu bölgeye, bir yarısı beyaz bölgeye düşer; bir artış olur ama değişim küçüktür. Aranan, bütün görüntüde, bütün $(x_0, y_0)$ ve $r$ değerleri arasında en büyük değerdir. En büyük değişim ancak doğru merkez ve doğru yarıçap yakalandığında elde edilir, çünkü ancak o zaman çemberin tamamı koyudan açığa geçer.

**Soru:** Dairenin içinde bir daire daha olduğunu düşünürsek iki daire mi çıkar, yoksa içerideki mi gösterilir?
**Cevap:** Hoca bunun güzel bir nokta olduğunu söyledi ve bu tür birbirine yakın, ikisi de büyük sonuç veren durumlarda denklemdeki Gauss yumuşatmasının en doğru yeri bulmaya yardımcı olduğunu anlattı. <!-- BELİRSİZ: iç içe iki çember (göz bebeği ve iris) için doğrudan bir cevap altyazıda netleşmiyor; hoca cevabı Gauss yumuşatmasıyla bağladı. -->

### 13.5 UBIRIS veri seti

Daugman'ın operatörü biyometrik tanımada kullanılan UBIRIS veri seti üzerinde denenebilir. Hocanın okuduğu bilgilere göre veri setinin birinci ve ikinci sürümleri vardır. Birinci sürümde 241 göz için (sol ve sağ) toplam 1877 görüntü bulunur; görüntüler 200x150 boyutlu gri seviye görüntülerdir. Aynı gözün yaklaşık 6-7 farklı görüntüsü vardır; bazıları farklı zamanlarda (uykulu, uyanık gibi durumlarda) çekilmiştir. Veri seti bilerek zorlaştırılmıştır; yarı açık, yarı kapalı gözler de içerir.

## 14. Kısmen Kapalı Gözler İçin İyileştirme

Hoca bir göz çizdi: gözün merkezi belli, ama üst ve alt göz kapakları irisin üstünü ve altını kapatıyor; çemberin yalnız iki yan kenarı görünüyor. Sistemin böyle görüntülerde de doğru çalışması için ne yapılabileceğini sordu.

Bir öğrenci kesik noktaları tamamlamak için morfolojik işlem önerdi; hoca bunun bu probleme çözüm olmadığını söyledi. Başka bir öğrenci görünmeyen alanların çıkarılabileceğini ya da yarıçapın belirli açılarla sınırlanarak yalnız görünen kısımların integrale katılabileceğini önerdi; hoca cevaba yaklaştığını söyledi.

Hocanın çözümü şudur: integralde çemberin üzerindeki bütün noktaların parlaklıkları toplanıyordu. Çemberin üzerindeki noktaların koordinatları bilinir; çember çizilirken bir açıdan başlanıp (örneğin $0^\circ$) belirli açı adımlarıyla $r$ uzaklığındaki noktaya gidilir ve o noktanın parlaklığı alınır. Madem açı bizim elimizde, yalnız görünen bölgeler toplama katılabilir: $-45^\circ$ ile $+45^\circ$ arası ve karşı taraftaki $90^\circ$'lik aralık (ekrandan, 02:05:00). Çemberin göz kapaklarının altında kalan üst ve alt kısımları toplama katılmaz.

**Soru:** Bu durumda denklem nasıl olur?
**Cevap:** Denklemde bir değişiklik yapılmaz. Yalnız uygulamada, $r$ yarıçaplı çemberin toplamı alınırken $ds$ adımlarına, yani çember üzerindeki açı artışlarına bir sınır getirilir: $-45^\circ$ ile $+45^\circ$ arası ve karşı taraftaki $90^\circ$'lik aralık.

> **Ders sonrası not:** Hoca karşı taraftaki aralığı "135'ten 215'e kadar" diye söyledi. $180^\circ \pm 45^\circ$ aralığı $135^\circ$ ile $225^\circ$ arasıdır; doğrusu budur ve böylece iki tarafta da $90^\circ$'lik birer yay toplama katılır.

Daugman bu operatörle iris tanımada oldukça başarılıdır. Önce iris bölütlenir, yani arka plandan ayrılıp işaretlenir; sonra üzerinde doku (texture) bilgisi çıkarılır. Doku her insanda farklıdır ve biyometrik tanıma bu bilgiyle yapılır. Sürecin ilk adımı iris bölütlemedir. Hoca yöntemin, gözün görünen kısmı çok az olsa bile irisi bölütleyebildiğini söyledi.

## Örnek Sorular

### Soru 1: 5x5 matriste aşındırma

(derste sözlü, 00:41:52)

5x5'lik bir matrisin ortasında 3x3'lük beyaz (1) bir bölge var, çevresi sıfırlarla çevrili. Bu görüntüye 3x3'lük kare yapılandırma elemanıyla aşındırma uygulanırsa sonuç ne olur?

```text
Giriş            Çıkış
0 0 0 0 0        0 0 0 0 0
0 1 1 1 0        0 0 0 0 0
0 1 1 1 0   ->   0 0 1 0 0
0 1 1 1 0        0 0 0 0 0
0 0 0 0 0        0 0 0 0 0
```

> **Çözüm:** 3x3 eleman yalnız merkeze oturtulduğunda bütün gözleri 1'lerle örtüşür. Beyaz bölgenin diğer pikselleri için elemanın bazı gözleri sıfır kuşağa düşer ve AND sonucu 0 olur. Sonuçta yalnız merkezde tek bir beyaz piksel kalır. Derste bir öğrenci bu cevabı verdi ve Jupyter çıktısı bunu doğruladı; sonuç python ile de kontrol edildi.

### Soru 2: 3x3 kare elemanla yayma

(ekrandan, 00:30:00)

Aşağıdaki 8x8 ikili görüntü $B$, içi 1'lerle dolu 3x3 kare yapılandırma elemanı $S$ (merkez ortadaki göz) ile yayılırsa $B \oplus S$ ne olur? (Boş gözler 0'dır.)

```text
B (giriş)              B ⊕ S (çıkış)
. . . . . . . .        1 1 1 1 1 1 1 1
1 1 1 1 1 1 1 .        1 1 1 1 1 1 1 1
. . . 1 1 1 1 .        1 1 1 1 1 1 1 1
. . . 1 1 1 1 .        . 1 1 1 1 1 1 1
. . 1 1 1 1 1 .        . 1 1 1 1 1 1 1
. . . 1 1 1 1 .        . 1 1 1 1 1 1 1
. . 1 1 . . . .        . 1 1 1 1 1 1 1
. . . . . . . .        . 1 1 1 1 . . .
```

> **Çözüm:** Görüntünün her 1 pikseline elemanın merkezi oturtulur ve 3x3 komşuluğu 1 yapılır; görüntü dışına taşan gözler atılır. Slayttaki çıkış bu şekildedir ve python ile yeniden hesaplanınca aynı sonuç çıktı.

### Soru 3: Kare ve çubuk elemanla aşındırma

(ekrandan, 00:20:00)

$d \times d$ bir kare (a) $d/4 \times d/4$ kare elemanla, (b) genişliği $d/4$, yüksekliği $d$ olan çubukla aşındırılırsa sonuç ne olur? Elemanın merkezi nerededir?

> **Çözüm:** Kare elemanın merkezi kenarlardan $d/8$ uzaktadır. (a) Kare her kenarından $d/8$ aşınır; sonuç $3d/4 \times 3d/4$ karedir. (b) Çubuk dikeyde yalnız karenin tam ortasında sığar; sonuç $3d/4$ uzunluğunda yatay bir çizgidir, solunda ve sağında $d/8$, üstünde ve altında $d/2$ boşluk kalır. Derste slayt üzerinden verildi.

### Soru 4: Dikey doğru ve Hesse normal formu

(derste sözlü, 01:06:39 ve 01:14:21)

$x = 3$ doğrusu $y = mx + c$ biçiminde yazılabilir mi? Hesse normal formunda bu doğrunun $\alpha$ açısı ve $p$ uzaklığı nedir?

> **Çözüm:** Yazılamaz; dikey doğrunun $m$ ve $c$ değerleri bulunamaz. Hesse normal formunda dikme $x$ ekseni üzerindedir: $\alpha = 0$, $p = 3$. $x\cos 0 + y\sin 0 = 3$ ifadesi $x = 3$ verir. Derste öğrencilerle birlikte çözüldü.

### Soru 5: Hough akümülatöründe en çok oyu alan göz

(ekrandan, 01:20:00)

Bir doğru üzerindeki üç nokta için $0^\circ$'den $150^\circ$'ye $30^\circ$ adımlarla hesaplanan $\rho$ değerleri 11.2'deki tablodadır. $\rho$ ekseni 10'luk aralıklara bölünmüş bir akümülatörde en çok oyu hangi göz alır?

> **Çözüm:** $\theta = 60^\circ$ satırında üç noktanın $\rho$ değerleri 81,2 (python ile yeniden hesaplanınca 80,6), 80,5 ve 80,6'dır; üçü de aynı $\rho$ aralığına düşer. Diğer açılarda değerler farklı gözlere dağılır. En çok oyu $\theta = 60^\circ$, $\rho \approx 80$ gözü alır; doğrunun denklemi yaklaşık $x\cos 60^\circ + y\sin 60^\circ = 80$ olur. Derste verildi.

### Soru 6: Göz kapakları irisi kapatırsa Daugman operatörü

(derste sözlü, 01:57:28 ve 01:59:10)

Üst ve alt göz kapakları irisin üstünü ve altını kapatıyor, çemberin yalnız yan kenarları görünüyor. Daugman operatörünün böyle görüntülerde verimli çalışması için integral ve toplama işleminde ne değişiklik yapılabilir?

> **Çözüm:** Denklem değişmez. Çember üzerindeki noktalar açıyla gezildiği için toplama yalnız görünen açı aralıkları katılır: $-45^\circ$ ile $+45^\circ$ arası ve $135^\circ$ ile $225^\circ$ arası. Üst ve alt yaylar toplama katılmaz. Derste verildi (hoca karşı aralığın sonunu 215 diye söyledi; doğrusu 225).

## Dersin Toparlaması

Bu derste ikili görüntülerde matematiksel morfoloji işlendi. Yapılandırma elemanının bir merkezi olan küçük bir ikili matris olduğu, aşındırmanın AND mantığıyla nesneleri küçülttüğü, yaymanın OR mantığıyla nesneleri büyüttüğü, açmanın (aşındırma + yayma) ince bağlantı ve çıkıntıları sildiği, kapamanın (yayma + aşındırma) kopuklukları ve boşlukları kapattığı görüldü. Dişli denetimi örneği yalnız morfolojik işlemlerle kusur bulunabileceğini gösterdi. Gri seviye morfolojide aşındırma ve yayma, komşuluktaki en küçük ve en büyük değerin seçildiği sıralama tabanlı filtrelere karşılık gelir.

Dersin ikinci yarısında Hough dönüşümü anlatıldı. $y = mx + c$ gösterimi dikey doğrularda başarısız olduğu için doğrular Hesse normal formuyla ($x\cos\theta + y\sin\theta = \rho$) yazılır ve sınırlı iki parametre üzerinde kurulan akümülatörde oylama yapılarak bulunur. Çemberde üç parametre olduğu için akümülatör üç boyutludur. Hough dönüşümünden esinlenen Daugman'ın integro-diferansiyel operatörü, çember üzerindeki normalize parlaklık toplamının yarıçapa göre Gauss ile yumuşatılmış türevini en büyük yapan merkez ve yarıçapı arayarak irisi bölütler. Göz kapaklarının irisi kapattığı durumlarda yalnız görünen açı aralıkları toplanır. Hoca öznitelik mühendisliğinin sonraki derste tamamlanacağını, ardından evrişimli sinir ağlarına geçileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
