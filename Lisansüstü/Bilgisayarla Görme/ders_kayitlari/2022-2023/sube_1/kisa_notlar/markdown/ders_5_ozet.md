# Ders 5 Çalışma Özeti

## Genel Konular

- İkili görüntü morfolojisi (binary image morphology)
  - Girdiler: ikili görüntü $B$ ve yapılandırma elemanı (structuring element) $S$ (ekrandan, 00:40:00). $S$ genelde küçük bir ikili görüntüdür, daire, kare gibi herhangi bir şekilde olabilir, ikili görüntünün üzerinde bir sonda (probe) gibi gezdirilir ve bir pikseli merkez (origin) olarak seçilir.
  - Yapılandırma elemanı örnekleri: içi dolu 3x5 dikdörtgen, disk, halka, artı, içi dolu 3x3 kare, ince çubuk, elmas (diamond). Boş gözler sıfırdır. Hangi şekil olursa olsun bir matrisin içine yerleştirilir ve bir merkez noktası tanımlanır, çünkü işlemin çıktısı merkez piksel için üretilir.
  - Matematiksel morfolojinin iki temel işlemi aşındırma (erosion) ve yaymadır (dilation). Açma (opening) ve kapama (closing) bu ikisinden türetilir.
- Aşındırma (erosion)
  - Slayttaki tanım: "Erosion is a shrinking or thinning operation", yani küçültme/inceltme işlemi (ekrandan, 00:15:00).
  - Çalışma mantığı: yapılandırma elemanının merkezi görüntüde 1 olan bir piksele oturtulur. Elemanın 1 olan bütün gözlerinin altındaki görüntü pikselleri de 1 ise (AND işleminin sonucu 1) piksel korunur; bir tanesi bile 0 (arka plan) ise piksel aşınır, 0 olur.
  - Halter (dumbbell) biçimli bir küme artı biçimli bir yapılandırma elemanıyla aşındırıldığında kenar pikselleri silinir, ortadaki ince bağlantı tek satıra iner (ekrandan, 00:15:00).
  - $d \times d$ bir kare, $d/4 \times d/4$ kare elemanla aşındırılırsa her kenardan $d/8$ kadar aşınır, sonuç $3d/4 \times 3d/4$ karedir. Aynı kare $d/4$ genişliğinde, $d$ yüksekliğinde bir çubukla aşındırılırsa yalnız $3d/4$ uzunluğunda yatay bir çizgi kalır; çizginin solunda ve sağında $d/8$, üstünde ve altında $d/2$ boşluk olur (ekrandan, 00:20:00).
  - Bileşen silme örneği: 486x486 bir baskılı devre (wirebond mask) ikili görüntüsü 11x11, 15x15 ve 45x45 kare elemanlarla aşındırıldığında eleman büyüdükçe ince çizgiler kaybolur; en büyük elemanla yalnız ortadaki büyük beyaz alanın bir parçası kalır.
- Yayma (dilation)
  - Slayttaki tanım: "Dilation grows or thickens objects in a binary image" (ekrandan, 00:25:00).
  - Çalışma mantığı: elemanın merkezi görüntüdeki her 1 pikseline oturtulur ve elemanın kapladığı bölge 1 ile doldurulur. Slayttaki ifade: elemanın merkezi bir 1 pikseline her değdiğinde kaydırılmış elemanın tamamı, başta sıfırlarla dolu olan çıktı görüntüsüne OR'lanır (ekrandan, 00:30:00).
  - $d \times d$ kare, $d/4$ kare elemanla yayılırsa her kenardan $d/8$ büyür. $d/4 \times d$ çubukla yayılırsa üstten ve alttan $d/2$, soldan ve sağdan $d/8$ büyür (ekrandan, 00:25:00).
  - Kötü taranmış bir metinde harflerin üzerindeki kopukluklar artı biçimli bir elemanla yayma yapılarak kapatılır.
- Açma (opening) ve kapama (closing)
  - Açma: önce aşındırma, sonra yayma. İki nesneyi bağlayan ince, dar bağlantıları koparır, ince çıkıntıları (protrusion) temizler; aşındırmanın yol açtığı kaybı ardından gelen yayma telafi eder.
  - Kapama: önce yayma, sonra aşındırma. Dar kopuklukları birleştirir (fuses narrow breaks), küçük boşlukları ortadan kaldırır, kontürdeki boşlukları doldurur.
  - Sembolleri ezberlemek gerekmez; hangi işlemin önce yapıldığı bilinmelidir.
- Morfolojik işlem uygulamaları
  - Tıbbi görüntü: bir BT kesitinde eşiklemeden sonra morfolojik işlemle küçük bölgeler temizlenip ana yapılar bırakılır.
  - Endüstriyel dişli denetimi (ekrandan, 00:35:00): (a) özgün görüntü $B$; (b) $B_1 = B \ominus \text{hole\_ring}$ ile dört vida deliğinin merkezleri bulunur; (c) $B_2 = B_1 \oplus \text{hole\_mask}$ ile merkezler delik boyutuna büyütülür; (d) $B_3 = B \text{ OR } B_2$ ile delikler doldurulur. Sonra dişlinin sınırı çıkarılıp $B$ ile AND'lenerek yalnız dişler görünür hale getirilir, yayma ile tamamlanır ve kırık dişlerin olduğu bölgeler işaretlenir.
  - Arka plan siyah (0), nesne beyaz (1) olmalıdır; işlemler ters durumda beklenen sonucu vermez.
  - Morfolojik işlemlerle sınır çıkarma (boundary extraction) da yapılabilir.
- Python uygulaması
  - 5x5 bir matrisin ortasındaki 3x3 beyaz kare, 3x3 kare elemanla aşındırılınca yalnız merkezde tek bir beyaz piksel kalır.
  - Gri seviye görüntüde `selem = disk(6)`, `erosion(image, selem)` ve `dilation(image, selem)` ile aşındırma ve yayma gösterildi; aşındırılan görüntü koyulaşır, yayılan görüntü açılır (ekrandan, 00:45:00).
- Gri seviye morfoloji
  - Yapılandırma elemanı $b$ görüntü $f$ üzerine yerleştirilir; aşındırmada merkez piksele elemanın kapladığı bölgedeki en küçük değer, yaymada en büyük değer yazılır.
  - Bu, sıralama tabanlı (order statistic) bir filtredir: medyan filtresinde ortadaki değer yerine en küçüğü (minimum filtresi) ya da en büyüğü (maksimum filtresi) seçmek gibidir.
- Hough dönüşümü (Hough transform)
  - Amaç: doğru, çember, parabol, elips gibi parametrik biçimde yazılabilen eğrileri görüntüde bulmak. Kenar bulmadan sonra uygulanır.
  - Avantajları: eğrideki boşluklara (gap) toleranslıdır, gürültüden ve örtüşmeden (occlusion) az etkilenir.
  - $y = mx + c$ gösterimi dikey doğrularda çalışmaz (ekrandan, 01:05:00). Örneğin $x = 3$ doğrusu için $m$ ve $c$ bulunamaz.
  - Hesse normal formu: $x\cos\theta + y\sin\theta = r$ (ya da $\rho$). $r$ orijinden doğruya inen dikmenin uzunluğu, $\theta$ bu dikmenin yatay eksenle yaptığı açıdır. $x = 3$ doğrusu için $\theta = 0$, $r = 3$ olur.
  - İki parametre de sınırlıdır: $\theta \in [0^\circ, 180^\circ)$, $r$ görüntü boyutuyla sınırlıdır. Bir eksende $\rho$, diğer eksende $\theta$ olan iki boyutlu bir akümülatör matrisinde oylama yapılır; en çok oy alan göz doğrunun parametrelerini verir.
  - Çember bulma: $(x-a)^2 + (y-b)^2 = r^2$; üç parametre ($a$, $b$, $r$) olduğu için akümülatör üç boyutludur. Metal paralarda önce Canny ile kenarlar bulunur, sonra Hough ile çemberler bulunur. İşlem yükü çok fazladır.
- Daugman'ın integro-diferansiyel operatörü
  - Biyometrik tanımada irisi ve göz bebeğini (ve göz kapaklarının yaylarını) bulmak için geliştirildi; Hough dönüşümünden esinlenir (ekrandan, 01:40:00):
    $$\max_{(r, x_0, y_0)} \left| G_\sigma(r) * \frac{\partial}{\partial r} \oint_{r, x_0, y_0} \frac{I(x,y)}{2\pi r}\, ds \right|$$
  - $I(x,y)$ göz görüntüsü, $r$ yarıçap, $G_\sigma(r)$ Gauss yumuşatma fonksiyonu, $s$ çemberin konturudur.
  - Merkez $(x_0, y_0)$ ve yarıçap $r$ aranır. Çember üzerindeki parlaklıklar toplanır (integral) ve çevre uzunluğuna ($2\pi r$) bölünerek normalize edilir. Ardışık yarıçaplar arasındaki fark (türev) alınır, Gauss ile yumuşatılır; en büyük değişimi veren merkez ve yarıçap seçilir.
  - Örnek veri seti: UBIRIS.

## Hocanın Özellikle Vurguladığı Kısımlar

- Aşındırmayı basit bir AND işlemi, yaymayı bir OR işlemi olarak akılda tutmak
  - Aşındırmada elemanın 1 olan bütün gözleri görüntüdeki 1'lerle örtüşürse piksel kalır. Yaymada elemanın merkezi bir 1 pikseline oturduğunda kapladığı her göz 1 olur.
  - Yayma, buz kütlesinin eriyip suyunun etrafa yayılmasına benzetildi.
- Renklere değil 0 ve 1'lere odaklanmak
  - Slaytlarda renkler tutarsız görünebilir; 1 beyaz ön plan, 0 siyah arka plan diye düşünülmeli.
- Açma ve kapamada sıra
  - Açma için önce aşındırma sonra yayma, kapama için tersi. Sembolleri ezberlemek gerekmez, sıra bilinmeli.
- Yayma sembolü ($\oplus$) XOR sembolüne benzer
  - Morfolojide bu sembol yayma işlemini gösterir, karıştırılmamalıdır.
- Hough dönüşümünün arkasındaki matematik
  - Yöntem eski ve doğru/çember bulma bugün derin öğrenmeyle de yapılabilir, ama içindeki matematik değerlidir ve başka problemlere uygulanabilir.
  - $y = mx + c$ gösteriminin dikey doğruda başarısız olması ve Hesse normal formunun bu sorunu çözmesi özellikle vurgulandı.
- Daugman operatörünün adım adım okunması
  - Denklem en içteki integralden başlanarak okunmalı: integral toplama, $2\pi r$ normalizasyon, $\partial/\partial r$ fark, $G_\sigma$ yumuşatma, $\max$ arama.
  - Lisansüstü öğrencilerin bir konuyu matematik diliyle ifade edebilmesi çok önemlidir.

## Kısa Tekrar Notları

- Yapılandırma elemanının bir merkezi olmalı ve bir matrise yerleştirilmelidir.
- Aşındırma: küçültür/inceltir, AND mantığı. Yayma: büyütür/kalınlaştırır, OR mantığı.
- $d \times d$ kare, $d/4$ kare elemanla: aşındırmada $3d/4$, yaymada $d + d/4 = 5d/4$ kenar.
- Açma = aşındırma + yayma (ince bağlantı ve çıkıntıları siler). Kapama = yayma + aşındırma (kopuklukları ve boşlukları kapatır).
- 5x5 içinde 3x3 beyaz kare, 3x3 elemanla aşındırılınca tek piksel kalır.
- Gri seviye aşındırma = minimum filtresi, gri seviye yayma = maksimum filtresi.
- Hough: kenar bulmadan sonra; parametrik eğri; akümülatörde oylama.
- Hesse normal formu: $x\cos\theta + y\sin\theta = r$; $\theta \in [0, 180^\circ)$.
- Çember için üç boyutlu akümülatör ($a$, $b$, $r$).
- Daugman: çember üzerindeki normalize parlaklık toplamının yarıçapa göre Gauss ile yumuşatılmış türevini en büyük yapan $(r, x_0, y_0)$.
- Göz kapakları irisi kapatıyorsa çemberin yalnız görünen açı aralıkları toplanır.

## Detaylı Açıklamalar

- Yapılandırma elemanı ve aşındırma
  - Morfolojik işlemler ikili görüntünün bütün pikselleri üzerinde yapılandırma elemanı kaydırılarak yapılır. Aşındırmada elemanın merkezi bir ön plan pikseline oturtulduğunda elemanın 1 olan her gözünün altındaki pikseller tek tek AND'lenir. Halter örneğinde artı biçimli elemanın beş gözü vardır; halterin sol üst köşesindeki bir piksele oturtulduğunda elemanın batı ve kuzey gözleri arka plana düştüğü için sonuç 0 olur ve piksel aşınır. Halterin iç kısmındaki bir pikselde beş gözün hepsi 1'lerle örtüştüğü için piksel 1 olarak kalır.
  - Ölçekli örnekte $d/4$ boyutlu kare elemanın merkezi kenardan $d/8$ içeride olduğu için kare her kenarından $d/8$ aşınır: $d - 2 \cdot d/8 = 3d/4$. Çubuk elemanda yükseklik $d$ olduğu için eleman yalnız karenin dikey ortasında tamamen sığar; bu yüzden sonuç yatay bir çizgidir.
- Yayma örneği (ekrandan, 00:30:00)
  - 8x8 bir ikili görüntü 3x3'lük, içi 1'lerle dolu kare elemanla yayıldı. Görüntünün 1 olan her pikseline elemanın merkezi oturtulup 3x3 komşuluk 1 yapılır; sonuçta nesnenin etrafına bir piksel kalınlığında bir kuşak eklenir. Slayttaki giriş ve çıkış Örnek Sorular bölümünde tablo olarak verilmiştir; çıkış python ile doğrulandı.
- Dişli denetimi uygulaması
  - Arka plan siyah, dişliler beyazdır. Önce delik halkası (hole_ring) biçimli bir elemanla aşındırma yapılarak dört vida deliğinin merkezleri tek noktalar olarak bulunur. Bu noktalar delik maskesiyle (hole_mask) yayılarak delik büyüklüğüne getirilir ve özgün görüntüyle OR'lanınca delikler dolar. Hoca anlatımında sonraki adımları şöyle sıraladı: dişlinin sınırı çıkarılır, sınır özgün görüntüyle AND'lenerek yalnız dişlerin olduğu bölgeler kalır, bu ince bölgeler yayma ile tamamlanır ve dişin eksik olduğu yerler işaretlenir. <!-- BELİRSİZ: delik doldurma sonrası adımların slaytı karelerde görülmedi, yalnız altyazıdan aktarıldı. -->
- Gri seviye morfoloji
  - İkili durumdaki AND/OR mantığının gri seviyedeki karşılığı, elemanın kapladığı komşuluktaki en küçük ya da en büyük değeri almaktır. Slaytta aşındırma için "inf" (infimum, en küçük) ifadesi geçti. Örnekte çapı 6 olan disk biçimli bir elemanla aşındırılan görüntü koyulaştı, yayılan görüntü açıldı. <!-- BELİRSİZ: gri seviye aşındırma/yayma formülünün slaytı karelerde görülmedi; yalnız en küçük/en büyük değer seçimi altyazıdan aktarıldı. -->
- Hesse normal formunun türetilmesi (ekrandan, 01:10:00 ve 01:15:00)
  - $L_1$ doğrusu $x$ eksenini $A$'da, $y$ eksenini $B$'de kessin. Orijinden doğruya inen dikmenin ayağı $L$, uzunluğu $p$, yatay eksenle açısı $\alpha$ olsun. $OLA$ üçgeninde $\cos\alpha = p / OA$, yani $OA = p/\cos\alpha$. $OLB$ üçgeninde $\sin\alpha = p / OB$, yani $OB = p/\sin\alpha$.
  - Doğrunun eksen kesişimli denklemi $x/OA + y/OB = 1$ idi; yerine yazılınca $x\cos\alpha + y\sin\alpha = p$ bulunur.
  - $x = 3$ dikey doğrusu için dikme yatay eksen üzerindedir: $\alpha = 0$, $p = 3$. $x\cos 0 + y\sin 0 = 3$ ifadesi $x = 3$ olur. Yani dikey doğru bu formda sorunsuz yazılır.
- Hough oylaması (ekrandan, 01:20:00)
  - Bir doğru üzerindeki üç nokta için her noktadan $0^\circ$'den $150^\circ$'ye $30^\circ$ arayla altı doğru geçirilir ve her biri için $r$ hesaplanır. Yalnız $\theta = 60^\circ$'de üç noktanın $r$ değerleri birbirine çok yakındır (yaklaşık 80). Akümülatörde satırlar $\theta$, sütunlar 10'luk $\rho$ aralıklarıdır; her nokta her açı için ilgili göze bir oy ekler. Doğru üzerindeki bütün noktalar aynı $(\theta, \rho)$ gözüne oy verdiği için en çok oyu o göz alır. Açı adımı küçültüldükçe (ör. $5^\circ$) sonuç hassaslaşır ama işlem yükü artar.
- Daugman operatörü ve kısmi örtüşme
  - Merkez için bütün pikseller denenmez; göz görüntüsü 3x3 bölgeye ayrılıp merkez ortadaki bölgede aranabilir. Yarıçap da görüntü ölçeğinden bir aralığa (ör. 20 ile 100 piksel) sıkıştırılabilir. Doğru merkezde yarıçap büyürken çember koyu iris içinden açık renkli göz beyazına geçtiği anda normalize toplam birden artar ve türev en büyük değeri alır. Yanlış bir merkezde çemberin yarısı koyu, yarısı açık bölgeye düşer; bir artış olsa da en büyük değer değildir.
  - Ardışık iki yarıçap çok yakın sonuç verebildiği için türevler küçük sigmalı (üç dört farka yayılan) bir Gauss ile yumuşatılır.
  - Göz kapakları irisin üst ve altını kapatıyorsa çemberin tamamı yerine yalnız görünen açı aralıkları toplanır: $-45^\circ$ ile $+45^\circ$ arası ve karşı taraftaki $135^\circ$ ile $225^\circ$ arası. Denklem değişmez; yalnız uygulamada $ds$ adımlarının açı aralığı sınırlanır.
  - Ders sonrası not: Hoca karşı taraftaki aralığı "135'ten 215'e" diye söyledi; $180^\circ \pm 45^\circ$ aralığı $135^\circ$ ile $225^\circ$ arasıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
