# Ders 11 Genişletilmiş Notu: Derin Öğrenme ile Semantik Bölütleme (U-Net) ve Nesne Tespiti

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bilgisayarla Görmede Bölütleme ve Tespit Görevleri
- 2. U-Net'in Ortaya Çıkışı
- 3. Semantik Bölütleme ve U-Net'in Görevi
- 4. U-Net'in Kullanım Alanları
- 5. Daralan Yol: Kodlama
- 6. Ders Örneğinde Boyutlar
- 7. Genişleyen Yol ve Atlama Bağlantıları
- 8. U-Net'in Avantajları ve Varyantları
- 9. Keras ile U-Net
- 10. Eğitim, Doğrulama ve Test
- 11. Nesne Tespiti: Temel Tanımlar
- 12. Nesne Tespitinin Tarihsel Gelişimi
- 13. İki Kademeli ve Tek Kademeli Tespit Ediciler
- 14. Başlıca Tespit Mimarileri
- 15. Hız ve Doğruluk Karşılaştırması
- 16. Başarım Ölçütleri: IoU, Precision, Recall, mAP
- 17. Nesne Tespitinde Zorluklar
- 18. Uygulama Alanları
- Örnek Sorular
- Dersin Toparlaması

## 1. Bilgisayarla Görmede Bölütleme ve Tespit Görevleri

Ders, derin öğrenmede iki problemin, bölütleme (segmentation) ve tespitin (detection), çözüm yöntemlerine ayrıldı. Başlangıçta Stanford CS231n dersinin 2018 slaytlarından "Other Computer Vision Tasks" slaytı üzerinden görevlerin farkı özetlendi (ekrandan, 00:05:00):

| Görev | Ne üretir | Slayttaki örnek |
|---|---|---|
| Semantik bölütleme | Her piksele bir sınıf; nesne yok, yalnız pikseller | GRASS, CAT, TREE, SKY |
| Sınıflandırma + konumlandırma | Tek nesne için sınıf + kutu | CAT |
| Nesne tespiti | Birden çok nesne için kutu + sınıf | DOG, DOG, CAT |
| Örnek bazlı bölütleme | Birden çok nesnenin her biri ayrı maske | DOG, DOG, CAT |

Semantik bölütlemede görüntüdeki her pikselin hangi kategoriye ait olduğu etiketlenir; örnekte çimen, kedi, ağaç ve gökyüzü ayrı renklerle kodlanmıştır. Nesne tespitinde birden çok nesnenin her biri bir sınırlayıcı kutuyla (bounding box) işaretlenir. Burada iki şart vardır: kutu doğru yere çizilmeli ve doğru etiketle etiketlenmelidir. Yani tespit iki parçalı bir iştir. Örnek bazlı bölütlemede (instance segmentation) ise her köpek ayrı bir renge boyanır; bölütleme nesne örneği bazında yapılır. Hocaya göre çoğu problemde aranan nihai çözüm aslında örnek bazlı bölütlemedir.

Semantik bölütleme için yaygın kullanılan model U-Net'tir; dersin ilk bölümü bu modele, ikinci bölümü nesne tespitine ayrıldı.

## 2. U-Net'in Ortaya Çıkışı

U-Net ilk olarak 2015'te Ronneberger, Fischer ve Brox tarafından bir konferans bildirisinde önerildi (slayttaki kaynak: MICCAI 2015, ekrandan, 00:20:00). Amaç medikal görüntülerin hızlı ve başarılı biçimde bölütlenmesiydi; model o zamana göre yeni ve başarımı yüksekti. Ders sırasında çalışmanın atıf sayısının 61 bini aştığı belirtildi; tarihte en çok atıf alan makaleler listesine girebilecek düzeyde bir çalışmadır.

Mimarinin adı şeklinden gelir: çizildiğinde U harfine benzer. Aynı ağ düz bir zincir olarak da çizilebilir, ama U biçimi anlamayı kolaylaştırır. Temelde bir kodlayıcı-kodçözücü (encoder-decoder) ağıdır. Onu sıradan kodlayıcı-kodçözücü ağlardan ayıran baskın özellik, daralan katmanlarda oluşan çıktıların genişleyen taraftaki katmanlara aktarılmasıdır.

Aynı ekip (Freiburg Üniversitesi, örüntü tanıma ve görüntü işleme laboratuvarı) sonraki yıllarda U-Net ile ilgili farklı modeller de önerdi. Derste iki boyutlu U-Net anlatıldı; U-Net'in üç boyutlu sürümü de aynı ekipten başka bir çalışmada sunuldu.

## 3. Semantik Bölütleme ve U-Net'in Görevi

Slayttaki tanım şöyledir: semantik bölütleme, bir görüntüdeki her bir pikselin ayrı bir sınıfa kategorize edilmesinin amaçlandığı bir bilgisayarla görme işlemidir (ekrandan, 00:15:00). Bölütleme yaklaşımları hedeflerine göre kategorilere ayrılabilir; semantik bölütleme bunlardan biridir, örnek bazlı bölütleme bir diğeridir.

Derin öğrenme öncesindeki bölütleme çalışmaları daha çok bir nesnenin sınırlarını belirlemeye odaklanıyordu. Derin öğrenmeyle yaklaşım değişti: görüntüdeki bütün pikseller bir sınıfa atanırsa sınırlar zaten ortaya çıkar; basit bir kenar bulma işlemiyle sınırlar da elde edilebilir.

Slayttaki örnek dört sınıflıdır (ekrandan, 00:15:00):

- Sınıf 1: gökyüzü
- Sınıf 2: su
- Sınıf 3: insan
- Sınıf 4: yer

Girdi görüntüsü (sahilde insanlar), önceden belirli bir veri kümesiyle eğitilmiş U-Net'e verilir; çıktı görüntüsünde her piksel bu dört sınıftan birinin rengini alır. U-Net ikili (binary) problemlere de çok sınıflı (multi-class) problemlere de uyarlanabilir.

Bölütleme yapmak için önce modelin eğitilmesi gerekir. Slayta göre eğitimde modele verilen girdiler:

- Orijinal RGB ya da gri seviye (grayscale) görüntüler
- Bu görüntülere karşılık gelen etiketler

Etiket, görüntüdeki her pikselin sınıfıdır. Her pikseli etiketlemek zorlu bir işlemdir; bunun için hazır etiketleme araçları vardır. Derste anlatılanlar denetimli (supervised) yöntemlerdir; U-Net tabanlı denetimsiz çalışmalar da olduğu, ancak ayrıntısına girilmediği belirtildi.

## 4. U-Net'in Kullanım Alanları

U-Net ilk olarak biyomedikal görüntülerin bölütlenmesi için önerildi. 2015'te medikal görüntü işleme alanının önemli uluslararası konferanslarından ISBI'de (International Symposium on Biomedical Imaging) açılan bir yarışmada hücre izleme (cell tracking) ve hücre bölütleme (cell segmentation) problemlerinde önceki yöntemlere göre çok belirgin bir fark ortaya koydu. Önceki yöntemlerin başarımı bu problemlerde düşüktü; bu yüzden U-Net büyük ilgi gördü ve "bu modeli başka problemlere de uyarlayabilir miyiz?" düşüncesiyle çok sayıda çalışma yapıldı.

Slayttaki kullanım alanları (ekrandan, 00:20:00):

- Biyomedikal görüntü bölütleme
- Topraktaki köklerin bölütlenmesi
- Asfalt çatlaklarının bölütlenmesi (bina ve köprü çatlakları da anıldı)
- Tarımsal ürünlerin bölütlenmesi (yeşil elma; ürün rekoltesini ölçmeye yönelik)
- Yapısal olmayan ortam görüntülerinde bölütleme (insan, hayvan, araç, ağaç, dağ gibi)
- Yolların bölütlenmesi (havadan çekilmiş görüntülerden)
- Uydu görüntüsü bölütleme (arazi örtüsü; çatıların bölütlenmesi de anıldı)
- Kanalizasyon borusu kusurlarını bölütleme
- El bölütleme (hareket ve yüz tanıma problemlerinde yüz, el ve nesnelerin bölütlenmesi)
- Maden cevheri görüntüsünde bölütleme

Bunlara ek olarak radar ve hiperspektral görüntülerin bölütlenmesinde de U-Net tercih edilir.

## 5. Daralan Yol: Kodlama

### 5.1 İki Yol

U-Net'in mimarisinde iki bölüm ayırt edilir: daralan yol (contracting path) ve genişleyen yol (expanding path). Daralan yolda girdi görüntüsü konvolüsyon katmanlarından ve havuzlama (pooling) katmanlarından geçirilerek boyutu küçültülür; yani görüntü kodlanır (encoding), özellikleri çıkarılır. Genişleyen yolda boyutu küçültülmüş görüntü, konvolüsyonun tersi niteliğindeki up-convolution ile tekrar çözülür (decoding) ve orijinal boyutta bölütlenmiş görüntü elde edilir.

Yolun neden "daralan" diye adlandırıldığı şekilden anlaşılır: görüntü konvolüsyon ve havuzlamadan geçtikçe boyutu azalır, U'nun sol kolu boyunca genişlik daralır. Genişleyen yolda ise görüntü boyutları adım adım ilk boyuta geri getirilir.

### 5.2 Neden Kodlanıyor?

Derste şu soru soruldu: Aynı işlemler görüntüyü küçültmeden, doğrudan girdi görüntüsüne art arda uygulanamaz mıydı? Görüntüyü kodlamak bir avantaj sağlıyor mu?

**Soru:** Görüntüyü kodlamanın (boyutunu küçültmenin) faydası nedir? **Cevap:** Bir öğrenci hızı söyledi; hoca iki fayda saydı. Birincisi hızdır: konvolüsyon maliyetli bir işlemdir, çok büyük görüntülere uygulamak çok zaman alır, küçük görüntülerde zaman kazanılır. İkincisi başarımdır: büyük görüntü çok fazla ayrıntı içerir; görüntü küçüldükçe ayrıntı azalır ve aynı sınıfa ait görüntülerden benzer özellikler çıkarma olasılığı artar. Böylece kodlama hem hesaplamayı hızlandırır hem de daha iyi özellik çıkarmayı ve sınıflandırmayı sağlar.

### 5.3 Konvolüsyon ve ReLU

Daralan yoldaki her blokta art arda konvolüsyon işlemleri uygulanır, ardından ReLU ve havuzlamayla görüntü bir sonraki bloğa aktarılır. Konvolüsyonda girdi üzerinde filtre çekirdekleri gezdirilir; havuzlamada konvolüsyon çıktısının boyutu azaltılır.

Slayttaki "evrişimsel katman ve aktivasyon fonksiyonu" örneği (ekrandan, 00:25:00) $5\times5$ bir öznitelik matrisi, $3\times3$ bir filtre ve adım (stride) 2 ile çalışır:

$$
F = \begin{bmatrix}
0&0&1&1&1\\
1&0&0&1&1\\
1&0&1&0&1\\
1&1&0&1&1\\
1&1&0&0&0
\end{bmatrix},\qquad
K = \begin{bmatrix}
1&3&2\\
1&0&0\\
-1&-4&0
\end{bmatrix}
$$

Filtre adım 2 ile dört konuma oturur. Her konumda $3\times3$ blok filtreyle eleman eleman çarpılır ve toplanır:

- Sol üst blok: $F_{0:3,0:3}\odot K = \begin{bmatrix}0&0&2\\1&0&0\\-1&0&0\end{bmatrix}$, toplam $2$.
- Sağ üst blok: $F_{0:3,2:5}\odot K = \begin{bmatrix}1&3&2\\0&0&0\\-1&0&0\end{bmatrix}$, toplam $5$.
- Sol alt blok: $F_{2:5,0:3}\odot K = \begin{bmatrix}1&0&2\\1&0&0\\-1&-4&0\end{bmatrix}$, toplam $-1$.
- Sağ alt blok: $F_{2:5,2:5}\odot K = \begin{bmatrix}1&0&2\\0&0&0\\0&0&0\end{bmatrix}$, toplam $3$.

Çıktı haritası:

$$
\begin{bmatrix}2&5\\-1&3\end{bmatrix}
$$

Çıktı boyutu $\lfloor (5-3)/2 \rfloor + 1 = 2$ olur (ara adım eklendi).

> **Ders sonrası not:** Slayttaki çarpım bloklarının ikisinde yazım hatası var: sol alt blokta $-4$ yerine $-5$, sağ alt blokta orta satır $[0\ 0\ 0]$ yerine $[1\ 0\ 0]$ yazılmış. Slayttaki çıktı haritası ($2, 5, -1, 3$) doğrudur; yukarıdaki bloklar python ile hesaplandı.

Konvolüsyonun ardından ReLU aktivasyonu gelir:

$$
f(x) = \max(0, x)
$$

Sıfırdan büyük bir değer geldiğinde değerin kendisi aynen geçer; negatif değerler sıfırlanır.

Slayttaki ok açıklamaları (ekrandan, 00:25:00 ve 00:35:00):

- Kırmızı ok: dropout ve $2\times2$ max pool
- Kırmızı-yeşil ok: dropout ve $2\times2$ up-conv
- Yeşil ok: $2\times2$ up-conv
- Mavi ok: $1\times1$ conv, sigmoid
- Siyah ok: $3\times3$ conv, ReLU
- Gri ok: kopyala ve kırp (copy and crop)

### 5.4 Dropout

Bloğun sonunda havuzlamadan önce dropout uygulanır. Orijinal U-Net'te dropout yoktur, ama çoğu çalışmada kullanıldığı görülür. Dropout, eğitim sırasında bir katmandaki nöronların bir kısmının devre dışı bırakılmasıdır: örneğin bir katmanda bin nöron varsa belli bir oranı seçilir ve bunların ağırlıkları sisteme aktarılmaz, pasif hâle getirilir. Önceki çalışmalarda dropout'un başarımı bir ölçüde artırdığı gözlenmiştir. U-Net çalışmalarında da olumlu etkisi vardır: çok büyük olmasa da bölütleme başarımında birkaç puanlık artış sağlar, ağı daha kararlı hâle getirir ve aşırı öğrenmenin (overfitting, ezberleme) önüne geçmeye yardım eder.

### 5.5 Maksimum Havuzlama

Bloğun sonundaki havuzlama $2\times2$ maksimum havuzlamadır. Görüntü küçük karelere bölünür, her kareden en büyük değer alınır ve görüntünün boyutu küçültülür. Bu sırada bir miktar bilgi kaybolur, ama bu faydalıdır: görüntü kodlanır, daha küçük bir boyuta indirgenir ve bir bakıma ayrıntılarından kurtulur.

### 5.6 Neden Her Blokta İki Konvolüsyon?

Slaytta bir soru ve cevabı yer aldı (ekrandan, 00:30:00). Soru: Konvolüsyonel blokların her birinde art arda 2 kez konvolüsyon uygulanıyor; tek konvolüsyon yeterli olmaz mıydı, neden daha fazla uygulanmadı ve filtre sayısı neden 64 seçilmiş olabilir? Slayttaki cevap: Peş peşe birden fazla konvolüsyonla ağ derinleştirilebilir ve daha belirgin (ayırt edici) özellikler çıkarılabilir. Daha fazla konvolüsyon da faydalı olabilir, ancak hesaplama maliyeti artar; ayrıca daralan yolun ilerleyen bölümlerinde zaten başka konvolüsyon katmanları vardır, fazladan konvolüsyona gerek kalmaz.

## 6. Ders Örneğinde Boyutlar

Ders örneğinde girdi görüntüsü $128\times128$ alınmıştır; uygulanan yaklaşıma göre farklı boyutlar da verilebilir. Mimarinin tam boyut dökümü slayttan (ekrandan, 00:35:00):

| Aşama | Boyutlar |
|---|---|
| Giriş | $128\times128\times1$ |
| Blok 1 | $128\times128\times64$, $128\times128\times64$ |
| Blok 2 | $64\times64\times64$, $64\times64\times128$, $64\times64\times128$ |
| Blok 3 | $32\times32\times128$, $32\times32\times256$, $32\times32\times256$ |
| Blok 4 | $16\times16\times256$, $16\times16\times512$, $16\times16\times512$ |
| Dip | $8\times8\times512$, $8\times8\times1024$, $8\times8\times1024$ |
| Yukarı 1 | $16\times16\times1024$ (birleştirilmiş), $16\times16\times512$, $16\times16\times512$ |
| Yukarı 2 | $32\times32\times512$ (birleştirilmiş), $32\times32\times256$, $32\times32\times256$ |
| Yukarı 3 | $64\times64\times256$ (birleştirilmiş), $64\times64\times128$, $64\times64\times128$ |
| Yukarı 4 | $128\times128\times128$ (birleştirilmiş), $128\times128\times64$, $128\times128\times64$, $128\times128\times2$ |
| Çıkış | $128\times128\times1$ ($1\times1$ conv + sigmoid) |

Slaytta eğitimin 25 epoch sürdüğü de yazılıdır. İlk blokta $128\times128$ girişe 64 filtre uygulanır ve iki konvolüsyonla 64 derinlikli özellik haritası elde edilir. Sonraki her blokta havuzlamayla uzamsal boyut yarıya iner ($128\to64\to32\to16\to8$, dört havuzlama; python ile kontrol edildi), filtre sayısı ise iki katına çıkar. Dipte görüntü $8\times8\times1024$ olur: boyut küçülmüş, ama görüntü hakkında çok sayıda özellik elde edilmiştir.

Birleştirilmiş katmanların derinliği iki parçanın toplamıdır (ara adım eklendi): örneğin up-conv'dan gelen $16\times16\times512$ ile daralan yoldan kopyalanan $16\times16\times512$ birleşince $16\times16\times1024$ olur; benzer biçimde $256+256=512$, $128+128=256$, $64+64=128$.

<!-- BELİRSİZ: 00:30:40 civarında up-convolution için verilen sayısal örnek (altyazıda "122x122x64", "112x112", "24x24") Whisper tarafından bozulmuş; anlam olarak 2x2 up-conv ile boyutun iki katına çıktığı söyleniyor, ancak örnek boyutlar doğrulanamadı. -->

## 7. Genişleyen Yol ve Atlama Bağlantıları

### 7.1 Up-Convolution

Kodlanmış görüntü genişleyen yolda çözülür (decode edilir). Kodlamada görüntünün boyutları indirgenmişti; burada kademe kademe artırılır. Bunun için up-convolution işlemi uygulanır: $2\times2$ up-conv ile görüntünün uzamsal boyutu iki katına çıkar, ardından konvolüsyonlarla özellik çıkarmaya devam edilir. Son blokta ikili bir problem için $128\times128\times1$ boyutlu bölütleme haritası elde edilir.

### 7.2 Atlama Bağlantıları

Sıradan kodlayıcı-kodçözücü ağlardan farkı, daralan yolda elde edilen çıktıların genişleyen yoldaki karşılık gelen bloklara girdi olarak tekrar verilmesidir. Birinci bloktaki çıktı genişleyen yolun son seviyesine, ikinci bloktaki çıktı bir üst seviyeye aktarılır ve böyle devam eder.

Slaytta bu konuda bir soru soruldu (ekrandan, 00:35:00): Daralan yoldaki görüntüler genişleyen yoldaki görüntüler ile her blokta birleştiriliyor; niçin böyle bir tasarım yapılmış olabilir, bir avantaj sağlar mı?

**Soru:** Atlama bağlantıları ne avantaj sağlar? **Cevap:** Görüntü kodlanırken bazı özellikler kaybolur. Up-convolution ile görüntü büyütülürken daralan yoldaki görüntüler de işe katılarak ağa yol gösterilir: "Bu görüntüyü kodlarken şöyle bir görüntü elde ettin; şimdi açarken bunu da göz önüne al." Küçük boyuttan büyüğe dönülürken görüntünün bambaşka bir görüntüye dönüşmesi engellenir; o katmandaki görüntü alınıp birleştirilerek daha iyi bir bölütleme yapılır.

## 8. U-Net'in Avantajları ve Varyantları

### 8.1 Avantajlar

- Yüksek başarımla bölütleme yapar; özellikle medikal görüntülerde, ama başka görüntü türlerinde de.
- Çok sınıflı problemlere uygundur; yalnız 0-1 ikili görüntüler için değil, farklı sayıda sınıf için kolayca uygulanır.
- Mimarisi diğer ağlara göre basittir ve bloklar tekrarlanır (art arda iki konvolüsyon, bir havuzlama). Bu yüzden uygulaması kolaydır; Keras ve PyTorch ile yazılmış hazır kodları vardır.
- En önemli avantajlardan biri: az miktarda eğitim verisiyle başarılı çalışır.
- Mimarisi ölçeklenebilir: giriş ve çıkış boyutları ile filtre sayıları değiştirilebilir. Örneğin $128\times128$ yerine $512\times512$ giriş verilebilir ve buna göre kodlamadaki blok sayısı artırılabilir.
- Kolay değiştirilebilir: bloklar arasına farklı konvolüsyon blokları ya da başka bloklardan gelen ek girdiler eklenebilir.

### 8.2 Az Veri ve Anotasyon

Az verinin önemine çok nadir görülen bir hastalığa ait medikal görüntüler örnek verildi: nadir hastalıklarda görüntü bulmak zordur ve elde yalnız birkaç on hastanın görüntüsü olabilir. Böyle durumlarda U-Net ya da U-Net temelli bir mimariyle başarılı bölütleme yapılabilir; bu farklı alanlardaki az veri problemlerine de uyarlanabilir.

Az eğitim verisi aynı zamanda az anotasyon demektir. Bir ağı bölütleme için eğitmek istiyorsanız girdi görüntüleriyle birlikte bunlara karşılık gelen gerçek referans (ground truth) bölütleme görüntülerini de vermeniz gerekir. Anotasyon çok yorucudur: her girdi görüntüsü için oturup etiket görüntüsü hazırlamak gerekir. U-Net az veriyle başarılı olduğu için bu zahmeti de azaltır.

Medikal veri toplamanın neden zor olduğu soru-cevap kısmında da konuşuldu.

**Soru:** Bu kadar az veriyle yapılan bir çalışma hakem sürecinde eleştiri almaz mı? **Cevap:** Hakemler genelde veri sayısının azlığını sorar. Bu durumda makalede veri toplama kısıtlarını açıklamak faydalıdır: hastalık nadir görülüyorsa veri toplamak zaten zordur; hastadan görüntü almak için etik kurul izni gerekir ve hekimler uygun görmeyebilir; çok sayıda MR kesiti almak hastanın uzun süre makinede kalması demektir. Bu koşullarda az sayıda hastanın verisi bile çok değerlidir.

### 8.3 Varyantlar

Güncel literatürde U-Net'in pek çok varyantı vardır (ekrandan, 00:40:00):

- Attention U-Net
- Inception U-Net
- Residual U-Net
- Dense U-Net
- U-Net++
- Adversarial U-Net

Bu çalışmalar U-Net'in avantajlarından yararlanıp kendi problemlerinin başarımını artırmak için değişiklikler yapmıştır. Slayttaki örnekte (retina damar bölütlemesi için ağırlıklı residual U-Net, 2018) bloklar arasındaki görüntüler bir sonraki katmanda tekrar kullanılarak başarım artırılmaya çalışılmıştır. Ayrıntı için 2021'de yayımlanmış bir derleme gösterildi: Siddique ve ark., "U-net and its variants for medical image segmentation: A review of theory and applications", IEEE Access.

## 9. Keras ile U-Net

Sunumun sonunda Keras kütüphanesiyle U-Net modelinin nasıl kurulacağını gösteren bir kod vardı. Kodun kendisi kareler arasında olmadığı için burada yalnız anlatılan noktalar verilir:

- Başarıyı etkileyebilecek konulardan biri ağırlıkların ilk değerleridir. TensorFlow'da rastgele tohum (random seed) sabitlenmelidir; böylece yöntem tekrar tekrar çalıştırıldığında farklı başarımlar gözlenmez.
- Konvolüsyon katmanları Keras'taki `Conv2D` ile hızlıca oluşturulur; aktivasyon fonksiyonu, padding ve kernel initializer belirlenebilir.
- Alt alta gelen konvolüsyon blokları, mimarideki art arda gelen mavi blokların her birine karşılık gelir; her konvolüsyonun çıktısı bir sonraki katmana aktarılır.
- Genişleyen yolda up-convolution ile görüntüler sırayla çözülür.
- Model `Model` sınıfıyla oluşturulup derlenir ve döndürülür.

<!-- BELİRSİZ: Keras kodunun slaytı karelerde yok; kod satırları aktarılamadı. -->

## 10. Eğitim, Doğrulama ve Test

Bölütleme yapabilmek için önce model eğitilmelidir. Elde veri varsa önce verinin ne kadarının eğitim, ne kadarının doğrulama (validation), ne kadarının test için kullanılacağı belirlenir.

Doğrulama kümesi kullanmadan doğrudan eğitip test etmek sakıncalı olabilir. Doğrulama kümesi bir ayar kümesidir: model eğitilir, doğrulama kümesinde test edilir, ağın parametreleri değiştirilir, tekrar doğrulama kümesinde test edilir. En iyi sonucu veren parametreler belirlendikten sonra model test kümesinde değerlendirilir. Slayttaki akış (ekrandan, 00:45:00):

```text
Modeli eğitim kümesinde eğit
  -> Modeli doğrulama kümesinde değerlendir
  -> Doğrulama sonuçlarına göre modeli ayarla (döngü)
Doğrulama kümesinde en iyi olan modeli seç
  -> Sonucu test kümesinde doğrula
```

Slayttaki veri bölme oranları (eğitim/doğrulama/test): %80/%10/%10, %70/%15/%15, %60/%20/%20. Büyük veri kümelerinde genelde %80 eğitime ayrılır; oranlar veri kümesinin büyüklüğüne göre ayarlanır. Veri azsa %80'i doğrudan eğitime ayırmak sakıncalı olabilir.

**Soru:** Çok az hasta varken eğitim ve test nasıl yapılır? **Cevap:** Birini-dışarıda-bırak çapraz doğrulama (leave-one-out cross validation) uygulanabilir. $n$ hasta varsa $n-1$ hastanın görüntüleriyle model eğitilir, kalan hastanın görüntüleri test edilir. Bu her hasta için tekrarlanır, böylece $n$ model oluşur; sonuçların ortalaması alınır. Bir MR görüntüsü art arda gelen birçok kesitten oluşan üç boyutlu bir görüntü olduğu için her hastadan birden çok iki boyutlu kesit elde edilir; ama toplam görüntü sayısı derin öğrenme için yine azdır. Veri azsa leave-one-out en mantıklı yöntemlerden biridir.

## 11. Nesne Tespiti: Temel Tanımlar

Dersin ikinci bölümünde nesne tespiti işlendi: çalışmalar, yöntemler, başarım ölçütleri, zorluklar ve uygulamalar. Nesne tespiti bilgisayarla görmede belki de üzerinde en çok çalışılan konudur. Nesne tanıma, tespit ve konumlandırma kavramları sık karıştırıldığı için önce tanımlar verildi (ekrandan, 01:25:00):

- Görüntü sınıflandırma (image classification): görüntüye bir sınıf etiketi atanmasıdır; aynı zamanda görüntüdeki bir bölgenin sınıfını tahmin etmektir. Tespitte bir nesnenin etrafına kutu çizilir, sonra kutu içindeki alan sınıflandırılır; yani sınıflandırma tespitin bir parçasıdır.
- Nesnenin yerini belirleme (object localization): bir görüntüdeki bir ya da daha fazla nesnenin etrafına sınırlayıcı kutu çizmek, yani nesnelerin yerini belirlemektir. Sonuç kutunun merkez koordinatları, genişliği ve yüksekliğidir; sınıf bilgisi yoktur.
- Nesne tespiti (object detection): görüntüdeki her nesnenin etrafına sınırlayıcı kutu çizmek ve onlara bir sınıf etiketi atamaktır. Yani nesne tespiti = konumlandırma + sınıflandırma.

Slayttaki örnekte köpek görüntüsüne "DOG" demek sınıflandırmadır. Köpeğin etrafına yalnız kutu çizmek konumlandırmadır; hoca bunu bir mesajlaşma uygulamasında "konum at" demeye benzetti: yalnız yer belirtilir, ne olduğu söylenmez. Kedi ve köpeğin olduğu görüntüde her nesneyi kutuya alıp "CAT" ve "DOG" etiketlerini atamak nesne tespitidir. Uygulamada yalnız konum bilgisi kullanılacak olsa bile çoğu zaman "nesne tespiti" terimi kullanılır.

## 12. Nesne Tespitinin Tarihsel Gelişimi

Slayttaki zaman çizelgesi (Zou ve ark., "Object detection in 20 years: A survey", 2023; ekrandan, 01:30:00) iki döneme ayrılır:

- Geleneksel tespit yöntemleri: VJ Det. (P. Viola, 2001), HOG Det. (N. Dalal, 2005), DPM (P. Felzenszwalb, 2008, 2010), sınırlayıcı kutu regresyonu.
- Derin öğrenme tabanlı yöntemler (2012 AlexNet sonrası), iki kola ayrılır:
  - Tek kademeli: YOLO (J. Redmon, 2016-2017), SSD (W. Liu, 2016), RetinaNet (T. Y. Lin, 2017), CornerNet (L. Hei, 2018), CenterNet (X. Zhou, 2019), DETR (N. Carion, 2020). Çok çözünürlüklü tespit, zor negatif madenciliği, anahtar nokta tabanlı tespit, uçtan uca tespit, referanssız tespit gibi fikirler işaretlenmiştir.
  - İki kademeli: RCNN (R. Girshick, 2014), SPPNet (K. He, 2014), Fast RCNN (R. Girshick, 2015), Faster RCNN (S. Ren, 2015; çok referanslı tespit, yani çapa kutuları), FPN (T. Y. Lin, 2017; özellik birleştirme).

Konuşmacıya göre 1970'lere uzanan erken çalışmalar için "karanlık çağlar" ifadesi kullanılır. 2012'ye kadar tespit şöyle yapılıyordu: tespit edilecek nesneye ait özellikler çıkarılır, sonra bu özellikleri iyi ayıran bir sınıflandırıcı kullanılır. Örneğin Viola-Jones yüz tespitinde yüze ait özellikler çıkarılıp AdaBoost sınıflandırıcıyla hızlıca sınıflandırılıyordu. Bu döneme "feature engineering" denebilir: iyi özellikleri bulmak esastı.

2012'den sonra derin öğrenme tabanlı yöntemler hem büyüyen veri kümeleriyle hem de yeni modellerle bir kırılma yarattı. Özellikler artık ağın içinde öğrenildiği için uğraş "network engineering" tarafına kaydı: ağı iyi kurgulamak, iyi bir tespit ve sınıflandırma için esas oldu.

Slaytta geleneksel yaklaşım ile derin öğrenme karşılaştırıldı (ekrandan, 01:35:00). Geleneksel yaklaşımda görüntüden elle özellik çıkarılır (doku özellikleri, histogram bilgisi gibi), sonra bir makine öğrenmesi sınıflandırıcısına (k-NN, Bayes gibi) verilir. Görüntü üzerinde bir pencere gezdirilip her pencere karşılaştırılarak sınıflandırılır. Derin öğrenmede görüntü doğrudan CNN'e verilir; ağ özellikleri kendisi çıkarır ve her sınıf için bir olasılık verir. Slayta göre 2013'te derin öğrenmenin yarattığı kırılmadan önce nesne tespitinin neredeyse tamamı klasik makine öğrenmesi teknikleriyle yapılıyordu; yaygın olanlar Viola-Jones, SIFT ve HOG'du.

## 13. İki Kademeli ve Tek Kademeli Tespit Ediciler

Algoritmalar genel olarak iki gruba ayrılır: el ile tasarlanmış özellikleri (handcrafted features) kullananlar ve öğrenilmiş özellikleri (learned features) kullananlar. İkinci grup, yani derin öğrenme tabanlı tespit ediciler, iki kademeli ve tek kademeli olarak ikiye ayrılır.

- İki kademeli: R-CNN, SPP-Net, Fast R-CNN, Faster R-CNN, Mask R-CNN. Hepsi R-CNN'in sürümleridir.
- Tek kademeli: SSD ve en bilineni YOLO. Ders tarihinde YOLO'nun sekizinci sürümüne gelindiği belirtildi.

### 13.1 İki Kademeli Tespit Ediciler

Slayta göre nesne tespiti iki aşamada yapılır (ekrandan, 01:40:00):

1. Model, seçmeli arama (select search) ya da bölgesel öneri ağı (region proposal network) yoluyla bir dizi ilgi bölgesi önerir.
2. Önerilen ilgi bölgeleri bir sınıflandırıcı tarafından işlenir ve sınıflandırılır.

Bölgesel öneri ağı da bir ağ yapısıdır: görüntüyü alır ve "şurada, şurada ve şurada nesne olabilir" diyerek sınırlayıcı kutular önerir. Birinci aşama şu soruyu cevaplar: Bu görüntüde nesne var mı? Varsa sınıfını belirtmeden kutuları çizer, yani konumlandırma yapar. İkinci aşamada bu kutular görüntüden kırpılır ve her birine bir sınıf atanır.

Slayttaki ayrıntılı şema:

```text
Girdi görüntüsü
  -> Özellik çıkarıcı (Feature Extractor)
  -> Öneri üreteci (Proposal Generator):
       nesnelik sınıflandırması (objectness classification)
       kutu regresyonu (box regression)
  -> Kutu sınıflandırıcı (Box Classifier):
       kırpma (crop)
       nesne sınıflandırması (object classification)
       kutu regresyonu (box regression)
  -> Tespit edilmiş nesneler
```

Öneri üreteci birkaç kutu önerir, her birinin nesne olma olasılığını ve kapladığı alanı verir; henüz etiket yoktur. Kutu sınıflandırıcı ise her kutuyu sınıflandırır ve hangi nesne olduğunu tahmin eder.

### 13.2 Tek Kademeli Tespit Ediciler

Tek kademeli mimarilerde görüntü doğrudan ağa verilir. Ağ tek bir işlemle hem kutuları çizer hem etiketleri atar; bu yüzden "single stage" ya da "one stage" tespit ediciler denir. Görüntüden özellikler çıkarılır, ardından tek bir yoğun katman (dense) ile hangi nesnenin hangi olasılıkla nerede olduğu çıktı olarak verilir.

### 13.3 Çapa Tabanlı ve Çapasız Tespit

Zaman çizelgesinde yöntemler ayrıca çapa tabanlı (anchor-based) ve çapasız (anchor-free) diye renklendirilmişti. Çapa tabanlı tespit edicilerde işlemleri hızlandırmak için görüntü üzerine önceden bazı temel kutucuklar (anchor box) yerleştirilir.

**Soru:** Çapa kutusu (anchor box) nedir? **Cevap:** Bölgesel öneri ağları kutuları kendisi çizmeye çalışıyordu. Çapa yaklaşımında "kutuları görüntüye biz yerleştirelim, bu kutular üzerinden daha hızlı tespit yapabilir miyiz?" diye düşünülür. Kutular yerleştirildikten sonra her kutunun içinde nesne olup olmadığı sorgulanır; böylece nesnenin varlığı daha hızlı ve kolay tespit edilir.

## 14. Başlıca Tespit Mimarileri

### 14.1 R-CNN

R-CNN (Regions with CNN features), Ross Girshick ve arkadaşlarının CVPR 2014 bildirisidir (ekrandan, 01:45:00). Slayttaki basitleştirilmiş şema bir derlemeden alınmıştır:

```text
Giriş görüntüsü
  -> Bölge önerileri (Region Proposals)
  -> Boyutu eşitlenmiş ilgi bölgesi (Warped ROI)
  -> CNN
  -> SVM sınıflandırıcı + kutu (BB) regresörü
  -> Tespit
```

Önce görüntü üzerinde öneri kutuları çizilir, kırpılan bölge bir CNN'e verilir, sonra SVM sınıflandırıcı ve kutu regresörüyle tespit bilgisi elde edilir. İlk kısım birinci aşama, sınıflandırma kısmı ikinci aşamadır. Konuşmacı, ağların genelde çok karmaşık olduğunu, bu yüzden mümkün olan en basit gösterimle anlatmanın anlamayı kolaylaştırdığını vurguladı.

### 14.2 Fast R-CNN

Yine giriş görüntüsü ve bölge önerileri vardır. Fark şudur: özellikler önce bir konvolüsyon yapısıyla çıkarılır ve bölge önerileri özellik haritaları üzerinde ifade edilir. Ardından sınıflandırma yapılır. Bu da iki aşamalı bir tespit işlemidir.

### 14.3 Faster R-CNN

2015'te çıkan Faster R-CNN'de görüntü konvolüsyon katmanlarına verilir ve özellik haritaları çıkarılır. Bunların üzerinde bölgesel öneri ağı ve RoI havuzlama (RoI pooling) katmanı vardır. Bölgesel öneri ağı farklı boyutlarda kutular üretir; sınıflandırmadan önce RoI havuzlama hepsini aynı boyuta indirir. Sonra sınıflandırıcı skorları verir.

<!-- BELİRSİZ: RoI havuzlama için verilen sayısal örnek altyazıda bozuk ("bin çarpı bin... 200 çarpı 200'lük bir bounding box... 100 çarpı yüze indiriyor"); farklı boyutlu kutuların sabit bir boyuta (örneğin 100x100) indirgendiği anlatılıyor, kesin değerler doğrulanamadı. -->

### 14.4 YOLO

YOLO tek kademeli bir tespit edicidir ve farklı sürümleri vardır. Görüntü doğrudan konvolüsyonel ağa verilir; bölge öneri ağı ya da kutu seçme algoritması kullanılmadan, sınıflandırma ve regresyonla tek aşamada sonuç üretilir. Ağın çıkışında hangi nesnelerin hangi olasılıklarla tespit edildiği verilir. Kısaca: görüntü ızgaralara (grid) bölünür, her ızgara hücresi için nesne skorları hesaplanır, sonra bunlar sınıf haritalarıyla birleştirilerek nesnelerin yeri bulunur.

### 14.5 SSD

Single Shot Detector'da giriş görüntüsü konvolüsyonel ağa verilir. Farklı konvolüsyon katmanlarından gelen bilgiler (örneğin dördüncü, beşinci, altıncı katmanlar) ayrı ayrı bir konvolüsyondan geçirilip sınıflandırıcıya ve kutu regresörüne gider. Nesne tespiti bu çok katmanlı bilgi üzerinden yapılır.

## 15. Hız ve Doğruluk Karşılaştırması

Slaytta yöntemlerin çıkış yıllarına göre doğruluk gelişimi gösterildi (Zou ve ark., 2023; ekrandan, 01:50:00). Grafikte dört seri vardır: VOC07 mAP, VOC12 mAP, COCO mAP@[.5, .95] ve COCO mAP@.5.

- VOC07 mAP, DPM-v1 (2008) için 21,0'dan başlar; DPM-v5 için 33,7'ye, RCNN ile 58,5'e, Fast/Faster RCNN ile 70'lere çıkar ve en son 83,8'e ulaşır.
- COCO mAP@[.5, .95] serisi 19,7'den başlar ve en son (Swin Transformer, 2021) 57,7'ye ulaşır.
- COCO mAP@.5 serisi 35,9'dan 71,9'a çıkar.

Hoca, ilk yöntemlerin yaklaşık %20'lik mAP'sinin o zaman için yüksek olduğunu, bugün düşük kaldığını; Transformer tabanlı yöntemlerle bazı veri kümelerinde %80'lere kadar gelindiğini söyledi. mAP 0 ile 1 arasında bir değerdir; 1'e ne kadar yakınsa tespit o kadar başarılıdır.

Sağdaki grafik MS COCO üzerindeki ortalama kesinliği çıkış tarihine göre gösterir: YOLOv2 ve SSD alt kısımda (yaklaşık 20-30), R-FCN, FPN, Mask R-CNN, RetinaNet, YOLOv3 ortada (yaklaşık 33-40), CenterNet, YOLOv4, EfficientDet-D7, DetectoRS ve Swin-L üstte (yaklaşık 42-59) yer alır.

Bir tabloda (Zaidi ve ark., 2022, Digital Signal Processing) omurga (backbone) mimarileri, giriş boyutları, ortalama kesinlik ve FPS değerleri karşılaştırıldı. FPS, yöntemin gerçek zamanlı çalışıp çalışmadığını ve ne kadar hızlı olduğunu gösterir. Gri arka planlı satırlar FPS değeri 30'dan büyük olan, yani gerçek zamanlı çalışabilen tespit edicilerdir: YOLO, SSD, YOLOv2, YOLOv3, EfficientDet-D2, YOLOv4 gibi. R-CNN, SPP-Net, Fast R-CNN gibi yöntemlerin FPS değerleri çok düşüktür, gerçek zamanlı çalıştırmak zordur. Analizler MS COCO veri kümesi üzerindedir.

<!-- BELİRSİZ: FPS tablosunun karesi yok; satırlar ve değerler altyazıdaki anlatımdan alındı. -->

Hangi tespit edici seçilmeli? Otonom araç gibi gerçek zamanlı bir uygulamada nesneleri anında bulmak gerekir; bu durumda hızlı tespit ediciler kullanılır. Ancak hızlı olanların başarımı genelde daha düşüktür: R-CNN ailesinin başarımı yaklaşık %60-65 düzeyindeyken hızlı yöntemlerinki biraz daha düşük kalabilir. Seçim ihtiyaca göre yapılmalıdır.

## 16. Başarım Ölçütleri: IoU, Precision, Recall, mAP

Bir tespit uygulaması yazdığımızı düşünelim: trafikte trafik levhalarını ya da bir bölgedeki ağaçları tespit edeceğiz. Başarımı nasıl ölçeceğiz? Slayta göre (ekrandan, 01:55:00) nesne tespit edicilerin başarımını ölçmek için birden fazla ölçüt kullanılır:

- Saniyedeki kare sayısı (frame per second, FPS)
- Kesinlik (precision)
- Duyarlılık (recall)

En yaygın ölçüt ise mAP'dir (mean Average Precision). mAP, gerçek referans kutu ile tespit edilen kutu arasındaki IoU (Intersection over Union) üzerinden hesaplanır.

### 16.1 IoU

Bir nesnenin gerçekte olması gereken bir kutusu vardır, bir de bizim tespit ettiğimiz kutu. İkisi üst üste konur ve kesişim oranı hesaplanır:

$$
IoU = \frac{\text{Kesişim alanı (Area of Overlap)}}{\text{Birleşim alanı (Area of Union)}}
$$

IoU 0 ile 1 arasında bir değerdir; örneğin 0,2 değeri %20 kesişim demektir. Tespitin doğru olup olmadığına karar vermek için bir IoU eşiği belirlenir; bu genelde %50'dir.

- Ölçülen IoU eşiğin üzerindeyse tespit doğru pozitif (true positive, TP) sayılır.
- Eşiğin altındaysa yanlış pozitif (false positive, FP) sayılır.
- Girdi görüntüsünde bulunan bir nesne hiç tespit edilemezse, yani kutu içine alınamazsa, bu yanlış negatif (false negative, FN) hanesine yazılır.

### 16.2 Precision ve Recall

Bu değerlerle karışıklık matrisi (confusion matrix) oluşturulur ve precision ile recall kolayca hesaplanır (ekrandan, 01:55:00):

$$
Precision = \frac{TP}{TP + FP} = \frac{TP}{\text{Tüm tespitler}}
$$

$$
Recall = \frac{TP}{TP + FN} = \frac{TP}{\text{Tüm gerçek nesneler}}
$$

Precision şunu cevaplar: Tespit ettiğim nesnelerden ne kadarı doğru? Recall şunu cevaplar: Tüm nesnelerin ne kadarını doğru tespit ettim? İkisi birlikte bir tespit edicinin başarımını ifade eder.

> **Ek bilgi (derste anlatılmadı):** Average Precision (AP), tek bir sınıf için farklı güven eşiklerinde elde edilen precision-recall eğrisinin altındaki alandır; mAP ise bu AP değerlerinin sınıflar üzerinden ortalamasıdır. "mAP@0.5" IoU eşiği 0,5 alınarak hesaplanan mAP'yi, "mAP@[.5, .95]" ise 0,5'ten 0,95'e kadar farklı IoU eşiklerinde hesaplanan değerlerin ortalamasını gösterir.

### 16.3 IoU Eşiği Uygulamaya Göre Değişebilir

Soru-cevap kısmında şu eklendi: Genelde %50 eşiği kullanılır ve bu mAP@0.50 diye geçer. Ancak bazı senaryolarda nesneyi bir ucundan yakalamak bile başarıdır; örneğin %10'luk bir kesişim bile önemli bir başarı sayılabilir. Eşik problemin ihtiyacına göre seçilmelidir.

## 17. Nesne Tespitinde Zorluklar

Tespit çalışmalarına genelde parlak, sorunsuz, "güneşli günlük" görüntülerle başlanır, ama gerçek dünya böyle değildir. Slayttaki şema (Liu ve ark., 2020, IJCV; ekrandan, 02:00:00) ideal bir tespit edicinin özelliklerini şöyle sıralar:

- Yüksek doğruluk (konumlandırma ve tanıma doğruluğu)
  - Sınıf içi değişimlere yüksek dayanıklılık
    - Her sınıfta çok farklı örnekler (farklı renk, doku, malzeme, şekil)
    - Nesne örneği çeşitliliği (poz, katı olmayan deformasyonlar)
    - Görüntüleme koşulları ve kısıtsız ortamlar (aydınlatma, bakış açısı, ölçek, örtme, gölgelenme, kalabalık, bulanıklık, hareket, hava koşulu)
    - Görüntü gürültüsü (görüntüleme gürültüsü, filtre bozulmaları, sıkıştırma gürültüsü)
  - Yüksek ayırt edicilik
    - Sınıflar arası belirsizlikler
    - Gerçek dünyada binlerce nesne sınıfı
- Yüksek verimlilik (zaman, bellek, depolama)
  - Binlerce nesne kategorisi, nesneyi hem konumlandırma hem tanıma gereği, çok sayıda olası nesne konumu, büyük ölçekli görüntü/video verisi

İdeal bir tespit edicinin bütün nesneleri doğru bulması, hiçbirini atlamaması beklenir; örneğin otomatik ödeme sistemlerinde plaka tespiti yapılıyorsa hiçbir araç atlanmamalıdır. Aynı zamanda verimli, yani hızlı olmalıdır. Bu ikisi bir terazi gibidir: hız önemliyse doğruluktan, doğruluk önemliyse hızdan fedakârlık edilebilir; ikisini dengeli sağlayan yöntemler de vardır.

Derste anlatılan örnekler:

- Aydınlatma ve parlaklık sorunları: her görüntüde nesne düzgün görünmeyebilir.
- Ölçek: çayırda yayılmış koyunların ikisi çok yakın ve büyük, arkadakiler birkaç piksellik minik noktalar; ideal bir tespit edici farklı ölçeklerdeki nesneleri de bulmalıdır.
- Örtme (occlusion): trafik görüntüsünde bir otobüs arkadaki araçların bir kısmını kapatmıştır; araçların yalnız bagajı ya da bir kısmı görünür.
- İç içe geçme: toplu gezen hayvanlar sayılacaksa iç içe geçmiş nesneleri ayırmak zordur.
- Bulanıklık (blur): görüntü çekilirken hareket olmuşsa nesne flu görünür.
- Yüksek sınıf içi varyans: sandalye ve koltuklar aynı kategoride olduğu hâlde şekilleri çok farklıdır.
- Düşük sınıflar arası varyans: köpek, kurt ve benzeri hayvanlar farklı sınıflardır ama birbirine çok benzer.

Derin öğrenme bu sorunların önemli bir kısmını öğrenerek ortadan kaldırmaya başladı. Önceden kapanma ya da iç içe geçme gibi her sorun için ayrı bir çalışma yapmak gerekebiliyordu.

## 18. Uygulama Alanları

Slaytta 2023 tarihli bir derlemeden alınan, Google Scholar verisiyle 1998-2021 arasında nesne tespiti konusundaki yayın sayılarını gösteren bir grafik vardı (ekrandan, 02:05:00). Yıllık yayın sayısı başlangıçta çok düşükken 2021'de yaklaşık 3500'e ulaşmıştır.

Slayttaki uygulama alanları:

- Araç tespiti ve takibi
- Trafikte yaya tespiti
- Hayvan tespiti (ve sayımı)
- Askeri uygulamalar
- Sağlık hizmetleri (medikal görüntülerde hücre ve organ tespiti)
- Otonom araçlar (trafik levhaları, yayalar, aracın dikkat etmesi gereken nesneler)
- Güvenlik uygulamaları (gözetim görüntülerinde hedef nesneler)
- Ulaşım

## Örnek Sorular

**Soru 1** (ekrandan, 00:25:00): $5\times5$ öznitelik matrisi $F$ ve $3\times3$ filtre $K$ veriliyor. Adım (stride) 2 ve dolgusuz konvolüsyonla çıktı haritasını hesaplayın.

$$
F = \begin{bmatrix}
0&0&1&1&1\\
1&0&0&1&1\\
1&0&1&0&1\\
1&1&0&1&1\\
1&1&0&0&0
\end{bmatrix},\qquad
K = \begin{bmatrix}
1&3&2\\
1&0&0\\
-1&-4&0
\end{bmatrix}
$$

> **Çözüm (slayttan, ara adımlar python ile doğrulandı):** Çıktı boyutu $\lfloor(5-3)/2\rfloor+1 = 2$. Dört konumdaki eleman eleman çarpım toplamları $2$, $5$, $-1$, $3$'tür; çıktı $\begin{bmatrix}2&5\\-1&3\end{bmatrix}$. Ayrıntı Bölüm 5.3'tedir.

**Soru 2** (derste sözlü, 00:22:36): U-Net'te görüntüyü kodlamadan, aynı konvolüsyonları doğrudan girdi görüntüsüne art arda uygulamak mümkün müdür? Görüntüyü kodlamak (boyutunu küçültmek) bir avantaj sağlar mı?

> **Çözüm (derste verildi):** İki avantaj vardır. Hız: konvolüsyon maliyetlidir, küçük görüntüde daha hızlıdır. Başarım: ayrıntı azaldıkça aynı sınıfa ait görüntülerden benzer, ayırt edici özellikler çıkarmak kolaylaşır; sınıflandırma iyileşir.

**Soru 3** (ekrandan, 00:30:00): Konvolüsyonel blokların her birinde art arda 2 kez konvolüsyon uygulanıyor. Tek bir konvolüsyon yeterli olmaz mıydı veya neden daha fazla konvolüsyon uygulanmadı? Konvolüsyonlarda çekirdek (filtre) sayısı neden 64 olarak belirlenmiş olabilir?

> **Çözüm (slaytta verildi):** Peş peşe birden fazla konvolüsyonla ağ derinleştirilebilir ve daha belirgin (ayırt edici) özellikler çıkarılabilir. Daha fazla konvolüsyon da faydalı olabilir, ancak hesaplama maliyeti artar; daralan yolun ilerleyen bölümlerinde zaten başka konvolüsyon katmanları vardır, fazladan konvolüsyona gerek kalmaz.
>
> <!-- BELİRSİZ: Slaytın 64 filtre sorusuna ayrı bir cevabı karede okunmuyor; derste de bu kısım sözlü olarak cevaplanmadı. -->

**Soru 4** (ekrandan, 00:35:00): Daralan yoldaki görüntüler, genişleyen yoldaki görüntüler ile her blokta birleştirilmektedir. Niçin bu şekilde bir tasarım yapılmış olabilir? Bu durum bir avantaj sağlar mı?

> **Çözüm (derste verildi):** Kodlama sırasında bazı özellikler kaybolur. Daralan yoldaki çıktıların genişleyen yola aktarılması, görüntü büyütülürken ağa yol gösterir ve görüntünün bambaşka bir şeye dönüşmesini engeller; sonuç daha iyi bir bölütlemedir.

**Soru 5** (ekrandan, 00:35:00): Ders örneğindeki U-Net'te giriş $128\times128\times1$, her blokta $2\times2$ maksimum havuzlama var ve ilk blokta 64 filtre kullanılıyor; filtre sayısı her blokta ikiye katlanıyor. Dört havuzlamadan sonra dip noktasındaki özellik haritasının boyutu nedir? Genişleyen yolun ilk seviyesinde up-conv çıktısı ($512$ kanal) daralan yoldan gelen haritayla birleştirildiğinde derinlik kaç olur?

> **Çözüm (slayttaki boyutlardan, python ile kontrol edildi):** Uzamsal boyut $128\to64\to32\to16\to8$; filtre sayısı $64\to128\to256\to512\to1024$. Dip noktası $8\times8\times1024$. Birleştirmede $16\times16\times512$ (up-conv) ile $16\times16\times512$ (kopyalanan) yan yana konur: $16\times16\times1024$.

## Dersin Toparlaması

Bu derste derin öğrenme ile iki temel görme görevi işlendi. İlk bölümde semantik bölütleme için U-Net ayrıntılı anlatıldı: U şekilli kodlayıcı-kodçözücü yapısı, daralan yolda art arda iki $3\times3$ konvolüsyon, ReLU, dropout ve $2\times2$ maksimum havuzlama; genişleyen yolda up-convolution; iki yolu bağlayan ve kodlamada kaybolan bilgiyi geri veren atlama bağlantıları. $128\times128$ girişli örnekte boyutların $8\times8\times1024$'e inip yeniden $128\times128\times1$'e çıktığı görüldü. U-Net'in az veri ve az anotasyonla başarılı olması, kolay uygulanması ve değiştirilebilmesi öne çıkan avantajlarıdır; pek çok varyantı vardır. Eğitimde doğrulama kümesinin rolü ve çok az veride leave-one-out çapraz doğrulama da vurgulandı.

İkinci bölümde nesne tespiti, konumlandırma + sınıflandırma olarak tanımlandı. Elle tasarlanmış özelliklerden derin öğrenmeye geçiş, iki kademeli (R-CNN ailesi) ve tek kademeli (YOLO, SSD) tespit ediciler, çapa kutuları, hız-doğruluk dengesi, IoU tabanlı TP/FP/FN tanımları, precision, recall ve mAP ölçütleri ile gerçek dünyadaki zorluklar ve uygulama alanları özetlendi. Bu iki konu, derste daha önce işlenen CNN, dropout ve eğitim kavramlarının bölütleme ve tespit problemlerine nasıl uygulandığını gösterir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
