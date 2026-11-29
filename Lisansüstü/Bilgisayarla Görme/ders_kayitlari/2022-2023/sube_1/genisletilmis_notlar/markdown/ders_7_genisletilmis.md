# Ders 7 Genişletilmiş Notu: CNN Katmanları, Aktivasyon Fonksiyonları, Softmax ve CNN Mimarileri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yeri ve Kaynaklar
- 2. CNN Çalışmalarında Kullanılan Veri Setleri: CIFAR-10 ve MNIST
- 3. Konvolüsyon Katmanı ve Aktivasyon Haritası
- 4. Katmanların Art Arda Dizilmesi ve Öznitelik Seviyeleri
- 5. Adım (Stride) ve Çıktı Boyutu
- 6. Sıfır Dolgu (Zero Padding)
- 7. Alıştırma: Çıktı Boyutu ve Parametre Sayısı
- 8. Konvolüsyon Katmanının Özeti
- 9. $1\times1$ Konvolüsyon
- 10. Katmanlardaki Özniteliklerin Görselleştirilmesi
- 11. Max Pooling
- 12. Aktivasyon Fonksiyonları
- 13. Düzleştirme ve Tam Bağlı Katman
- 14. Basit Bir Sinir Ağı, Parametre Sayısı ve Eğitim
- 15. İleri Geçiş ve Softmax
- 16. ImageNet Yarışması ve CNN Mimarileri
- 17. Keras
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Yeri ve Kaynaklar

Bu ders hibrit yapıldı: hoca sınıftaydı, slaytlar hem sınıftaki projeksiyona yansıtıldı hem de Zoom üzerinden çevrimiçi katılımcılarla paylaşıldı. Önceki derste ilgi noktası tespiti, HOG ve evrişimli sinir ağlarına (CNN) giriş yapılmıştı. Bu derste CNN ile devam edildi: konvolüsyon katmanının boyut ve parametre hesapları, max pooling, aktivasyon fonksiyonları, tam bağlı katman, softmax ve tanınmış CNN mimarileri. Hoca dersin programa göre biraz hızlı ilerlediğini söyledi.

Hoca bu bölümün slaytlarının büyük kısmını Stanford Üniversitesi'nin bilgisayarla görme dersinden aldığını, o dersin haftalık ödevlerinin paylaşıldığını ve çalışmak için çok faydalı olduğunu belirtti.

> **Ders sonrası not:** Altyazıda dersin kodu "CS231M" olarak geçiyor. Slaytların içeriği (konvolüsyon katmanı özeti, VGG karşılaştırması, Lane McIntosh görselleştirmesi) büyük olasılıkla Stanford'un CNN ile görsel tanıma dersi CS231n'den alınmıştır.

## 2. CNN Çalışmalarında Kullanılan Veri Setleri: CIFAR-10 ve MNIST

### 2.1 CIFAR-10

Hoca konvolüsyonel ağ örneklerinde çok kullanılacak iki veri setini tanıtarak başladı. İlki CIFAR-10'dur (ekrandan, 00:15:00). Adındaki 10, kategori sayısından gelir; 100 kategorili sürümü de vardır. Basit çalışmalar ve yeni geliştirilen modelleri eğitip denemek için uygun bir veri setidir. Görüntüler farklı ortamlarda çekilmiş fotoğraflardır.

Slayttaki bilgiler:

- 10 sınıf: airplane, automobile, bird, cat, deer, dog, frog, horse, ship, truck.
- 50.000 eğitim görüntüsü, 10.000 test görüntüsü; toplam 60.000 örnek.
- Her görüntü $32\times32\times3$: RGB, yani üç renk kanalı.

### 2.2 MNIST

İkinci veri seti MNIST'tir. Hoca slayta koyduğu bir ifadeyi aktardı: "Programlamanın hello world'ü varsa, makine öğrenmesinin de MNIST'i var." Programlamaya ekrana "hello world" yazdırarak başlandığı gibi, makine öğrenmesi ve bilgisayarla görme çalışmalarına da çoğunlukla MNIST ile, CIFAR'dan önce başlanır.

Adı National Institute of Standards and Technology (NIST) kısaltmasından gelir. Hoca veri setini şöyle anlattı: ABD'de resmi formlarda insanların kareli kutucuklara el yazısıyla yazdığı rakamlardan toplanmıştır; tıpkı nüfus müdürlüğünde ya da sınav formlarında kimlik numarasını kutucukları taşırmadan yazmak gibi.

- El yazısı rakamlar, 0'dan 9'a: 10 sınıf.
- Her görüntü $28\times28$ boyutunda, gri seviyeli; her piksel 8 bitle kodlanmıştır, ek renk kanalına gerek yoktur.
- El yazısı olduğu için zorlukları vardır: bazı örnekler "bu yedi mi?" dedirtir; bir 5, başı ezilmiş bir 3'e benzeyebilir. Matbaa karakterine göre tanıma daha zordur.

Her görüntü $28\times28 = 784$ uzunluklu bir vektöre açılabilir. Bütün veri seti de her satırı bir örnek olan bir matris olarak tutulabilir; örnekleri tek tek vermek yerine matrisle vermek işlemleri daha verimli yapar. Gri seviyeli olması burada bir avantajdır: RGB görüntüler zaten üç boyutludur ve vektöre yerleştirildiğinde daha kalabalık bir yapı çıkar.

> **Ek bilgi (derste anlatılmadı):** MNIST'teki "M", "Modified" sözcüğünden gelir; veri seti, NIST'in el yazısı rakam koleksiyonlarının yeniden düzenlenip $28\times28$'e normalize edilmesiyle oluşturulmuştur. Standart bölünmede 60.000 eğitim ve 10.000 test örneği vardır.

## 3. Konvolüsyon Katmanı ve Aktivasyon Haritası

Hoca, dersin başında konvolüsyon işlemini ayrıntılı anlattığını, burada ise üç boyutlu bir konvolüsyon yapıldığını vurguladı. CIFAR örneğinden gidilirse girdi $32\times32\times3$'tür (ekrandan, 00:20:00):

- Girdi: $32\times32\times3$ görüntü.
- Filtre: $5\times5\times3$.
- Filtre görüntünün bütün uzamsal konumlarında kaydırılır ("convolve (slide) over all spatial locations").
- Çıktı: $28\times28\times1$ boyutlu aktivasyon haritası (activation map).

Önceki derslerde konvolüsyon düzlemde yapılmıştı; burada bütün renk kanalları üzerinde yapılır. $5\times5$ bir filtrede 25 göz olurdu; derinlik 3 olduğu için $5\cdot5\cdot3 = 75$ göz vardır. Bir konumda bu 75 çarpımın hepsi toplanır ve tek bir değer elde edilir; bu değer çekirdeğin merkez noktasına karşılık gelen çıktı konumuna yazılır.

Dolgu (padding) yapılmadığı ve filtre $5\times5$ olduğu için sağdan, soldan, üstten ve alttan ikişer piksel kaybedilir: $32 - 5 + 1 = 28$. Çıktı $28\times28\times1$ olur. Tek bir filtrenin ürettiği bu çıktıya literatürde aktivasyon haritası denir.

Slayttaki ifade: 6 adet $5\times5$ filtre varsa 6 ayrı aktivasyon haritası elde edilir; bunlar üst üste konunca $28\times28\times6$ boyutlu yeni bir görüntü elde edilir.

Önceki dersteki örnek hatırlatıldı: köşegen doğrultudaki 1'leri algılayan ve dikey doğrultudaki 1'leri algılayan iki filtre $6\times6$ ikili görüntü üzerinde gezdirildiğinde, filtreyle örtüşen desenlerin bulunduğu yerlerde çıktı belirgin biçimde tepe yapar. Hoca, verilen bir çekirdek ve girdi görüntüsü için çıktı görüntüsünü bulmayı isteyen soruların sınavda sorulabileceğini söyledi.

> **Hocanın vurgusu:** RGB, yani üç renk kanallı görüntüde filtrenin de üç boyutlu olması gerekir: $5\times5\times3$. Her renk kanalı için maskenin katsayıları ayrı ayrıdır.

## 4. Katmanların Art Arda Dizilmesi ve Öznitelik Seviyeleri

Slayttaki önizleme (ekrandan, 00:25:00): ConvNet, aralarına aktivasyon fonksiyonları konmuş konvolüsyon katmanlarından oluşan bir dizidir.

```text
32x32x3  --CONV, ReLU (ör. 6 adet 5x5x3 filtre)-->   28x28x6   (düşük seviyeli öznitelikler)
28x28x6  --CONV, ReLU (ör. 10 adet 5x5x6 filtre)-->  24x24x10  (orta seviyeli öznitelikler)
24x24x10 --CONV, ReLU--> ...                                    (yüksek seviyeli öznitelikler)
```

İlk katmanda bir konvolüsyon filtresi ve doğrultulmuş doğrusal birim (Rectified Linear Unit, ReLU) uygulanarak $28\times28\times6$ çıktı üretilir. Hoca bunun düşük seviyeli (low-level) öznitelikler olduğunu söyledi: tek bir konvolüsyon katmanı kenar, köşegen ya da dikey doğrultudaki çizgiler gibi şeyleri yakalayabilir. Bu, şimdiye kadar elle tasarlanan özniteliklerde (handcrafted features) kenar ve köşe bulma algoritmalarının çıkardığı türden sonuçlardır.

Bu katmanın arkasına bir konvolüsyon katmanı daha eklendiğinde orta seviyeli özniteliklere geçilir. İkinci katmanda girdi derinliği 6 olduğu için filtreler $5\times5\times6$'dır; 10 filtre uygulanır, dolgu olmadığından her kenardan 2 piksel kaybedilir ve çıktı $24\times24\times10$ olur. Sağa doğru ilerledikçe yüksek seviyeli, daha karmaşık, insanın hayal edemeyeceği ama tanıma açısından faydalı öznitelikler elde edilir.

Hoca günümüzdeki derin ağlarda konvolüsyon katmanı sayısının yüzlere çıkabildiğini, araştırmacıların "bu kadar katmana gerek var mı" diye denedikçe daha başarılı sonuçlar gördüklerini söyledi.

Her filtrenin katsayıları, derin ağın eğitim sırasında bulmaya çalıştığı parametrelerdir. Örneğin bir $5\times5\times3$ filtrede 75 parametre vardır. Bu katsayılar bir kez rastgele seçilip öyle bırakılmaz; eğitim boyunca değiştirilerek daha iyi olan değerler aranır.

## 5. Adım (Stride) ve Çıktı Boyutu

Şimdiye kadar konvolüsyonda adım (stride) hep 1 alınmıştı, ama adım artırılabilir. Slayttaki örnek (ekrandan, 00:30:00):

- $N$ = girdi görüntü boyutu: $7\times7$.
- $F$ = filtre boyutu: $3\times3$.
- Adım 1 ve dolgu yokken çıktı $5\times5$'tir; soldan, sağdan, üstten ve alttan birer piksel kaybedilir.
- Adım 2'de filtre her seferinde bir değil iki piksel sağa, aşağı inerken de iki piksel aşağı kaydırılır. Çıktı $3\times3$ olur.

Hoca bunu bir formüle oturtmak için slayttaki alıştırmayı izledi: $N=7$, $F=3$ iken adım 1, 2 ve 3 için çıktı ne olur?

$$\text{çıktı boyutu} = \frac{N - F}{S} + 1$$

Görüntü boyutundan filtre boyutu çıkarılır, adıma bölünür ve 1 eklenir. Hoca 1'in eklenmesinin nedenini sordu ve açıkladı: $3\times3$ ya da $5\times5$ bir çekirdeğin kapladığı alan çıkarıldığında, çekirdeğin merkez noktasının ilk konumu da sayılmalıdır.

- $S=1$: $(7-3)/1 + 1 = 5$
- $S=2$: $(7-3)/2 + 1 = 3$
- $S=3$: $(7-3)/3 + 1 = 2{,}33$

Adım 3'te sonuç tam sayı çıkmaz: filtre görüntünün sonuna tam oturmaz, son kaydırmada filtrenin bir kısmı görüntünün dışına taşar. Bu yüzden bu ayarla düzgün bir çıktı üretilemez. Hoca, CNN yapısı tasarlarken nasıl bir çıkış alınacağını bu formülle doğrudan hesaplamanın işleri pratikleştirdiğini söyledi. (Python ile doğrulandı.)

## 6. Sıfır Dolgu (Zero Padding)

Sonra işlem dolgu eklenerek zorlaştırıldı. Slayt (ekrandan, 00:35:00): "Uygulamada kenarı sıfırla doldurmak yaygındır."

- $P=1$ (bir pikselle sıfır dolgu): girdinin sağına, soluna, üstüne ve altına birer piksel eklenir.
- $N=7$: $7\times7$ girdi dolgudan sonra $9\times9$ olur.
- $F=3$: $3\times3$ filtre.
- Çıktı $7\times7$ olur: giriş görüntüsüyle aynı boyut.

Böylece çıktının girişle aynı boyutta olması için ne kadar dolgu gerektiği önceden hesaplanabilir. Slaytta formül de verilir: $F\times F$ filtreler için $(F-1)/2$ sıfır dolgu çıktı boyutunu korur.

Filtreler hep tek boyutludur: $3\times3$, $5\times5$, $7\times7$, $9\times9$ gibi. Hoca bunun nedenini simetri olarak açıkladı: merkez pikselin sağında ve solunda eşit büyüklükte bir bölge olsun diye. Bu yüzden filtre boyutu eksi 1 bölü 2 kadar dolgu yapılırsa çıktı girişle aynı boyutta kalır:

- $F=3$ ise $P=1$: çıktı girişle aynı boyutta.
- $F=5$ ise $P=2$: soldan, sağdan, üstten ve alttan ikişer piksel eklenir; çıktı yine girişle aynı boyutta.
- $F=7$ ise $P=3$.

## 7. Alıştırma: Çıktı Boyutu ve Parametre Sayısı

Hoca üç boyutlu girdilere artık hacim (volume) dendiğini belirterek slayttaki alıştırmayı sınıfla birlikte çözdü (ekrandan, 00:40:00):

- Girdi hacmi: $32\times32\times3$.
- 10 adet $5\times5\times3$ filtre, adım 1, dolgu 2.

**Çıktı boyutu:** Dolgu 2 ve filtre 5 olduğu için $P = (F-1)/2$ koşulu sağlanır; kayıp olmaz ve çıktı girişle aynı uzamsal boyutta kalır. Adım zaten 1'dir. Filtre derinliği girdi derinliğine (3) eşittir ve 10 filtre vardır; bu yüzden 10 adet $32\times32$ aktivasyon haritası çıkar:

$$\frac{32 - 5 + 2\cdot2}{1} + 1 = 32 \quad\Rightarrow\quad 32\times32\times10$$

**Devam sorusu:** Elimizde $32\times32\times10$ hacim var ve üstüne $7\times7$ bir filtre uygulanacak. Filtre $7\times7\times$ kaç olmalı? Sınıfın cevabı: 10. Dolgu ne olmalı? Cevap: 3. Adım 1 verildi. Böylece çıktı yine girişle aynı uzamsal boyutta kalır. Hoca bu kuralların baştan hızla söylenebildiğini vurguladı.

**Parametre sayısı:** Slaytta "bu katmandaki parametre sayısı" sorulur. 10 filtre vardır, her biri $5\times5\times3 = 75$ ağırlık içerir: $10 \cdot 75 = 750$. Sınıftan 750 cevabı gelince hoca buna 10 eklenmesi gerektiğini söyledi. Bu 10, sapmalardan (bias) gelir: konvolüsyon gösterimlerinde hiç görünmez ama her filtrenin sonucuna bir sabit sayı eklenir.

$$10 \cdot (5\cdot5\cdot3) + 10 = 760$$

(Python ile doğrulandı.)

> **Hocanın vurgusu:** Sapma (bias) konvolüsyon gösterimlerinde görünmez ama parametre hesabında mutlaka eklenir; filtre sayısı kadar sapma vardır.

## 8. Konvolüsyon Katmanının Özeti

Hoca slayttaki özeti çok faydalı bulduğunu söyleyerek birlikte geçti (ekrandan, 00:45:00). Konvolüsyon katmanı:

- $W_1\times H_1\times D_1$ boyutlu bir hacim alır (genişlik, yükseklik, derinlik).
- Dört hiperparametre ister:
  - filtre sayısı $K$,
  - filtrenin uzamsal boyutu $F$,
  - adım $S$,
  - sıfır dolgu miktarı $P$.
- $W_2\times H_2\times D_2$ boyutlu bir hacim üretir:
  - $W_2 = (W_1 - F + 2P)/S + 1$
  - $H_2 = (H_1 - F + 2P)/S + 1$ (genişlik ve yükseklik simetri gereği aynı biçimde hesaplanır)
  - $D_2 = K$
- Parametre paylaşımıyla filtre başına $F\cdot F\cdot D_1$ ağırlık, toplamda $(F\cdot F\cdot D_1)\cdot K$ ağırlık ve $K$ sapma getirir.
- Çıktı hacminin $d$'inci derinlik dilimi ($W_2\times H_2$ boyutlu), $d$'inci filtrenin girdi hacmi üzerinde $S$ adımla geçerli (valid) konvolüsyonu yapılıp $d$'inci sapmanın eklenmesiyle elde edilir.

Daha önce kurulan formülden farkı yalnız dolgunun $+2P$ olarak eklenmesidir: yine filtre boyutu çıkarılır, adıma bölünür ve 1 eklenir. Çıktının derinliği $D_2$ ise kaç filtre uygulandığından gelir. Hoca bu özetin giriş filtresinin boyutunu ve elde edilecek çıktının boyutunu belirlerken yardımcı olacağını söyledi.

## 9. $1\times1$ Konvolüsyon

Aradan hemen önce basit bir örneğe geçildi: $1\times1$ konvolüsyon. Tek gözlü bir filtre anlamsız görünebilir, ama girdi $56\times56\times64$ ise filtrenin derinliği de 64 olmalıdır; yani filtre $1\times1\times64$'tür. Bu filtre her pikselde derinlik boyunca 64 değeri katsayılarla çarpıp toplar ve tek bir sayı üretir.

32 adet $1\times1$ filtre uygulanırsa:

- Filtre $1\times1$ olduğu için kenarlardan kayıp olmaz: uzamsal boyut $56\times56$ kalır.
- Derinlik 64'ten 32'ye iner, çünkü çıktı derinliği filtre sayısına eşittir.

$$56\times56\times64 \xrightarrow{32 \text{ adet } 1\times1\times64} 56\times56\times32$$

Aradan sonra hoca, $1\times1$ filtrenin ilk bakışta anlamsız görünse de 64 derinlikli bir girdide gerçek bir anlamı olduğunu bu örnekle gösterdiklerini hatırlattı.

## 10. Katmanlardaki Özniteliklerin Görselleştirilmesi

Slayt (ekrandan, 01:10:00), girdi olarak koltukta yatan bir köpek görüntüsünü ve VGG-16 ağının farklı katmanlarındaki öznitelikleri gösterir: düşük seviyeli öznitelikler (Conv1_1: birinci konvolüsyon katmanının birinci aşaması), orta seviyeli öznitelikler (Conv3_2: üçüncü katmanın ikinci aşaması), yüksek seviyeli öznitelikler (Conv5_3) ve en sonda doğrusal ayrılabilir bir sınıflandırıcı (linearly separable classifier). Slaytta kaynak olarak Zeiler ve Fergus (2013) ile Simonyan ve Zisserman (2014) gösterilir.

Hoca bunu şöyle yorumladı: birinci katmanda, önceki dersteki köşegen ve dikey çizgi bulan filtrelere benzer şekilde, bazıları dikey çizgileri, bazıları küçük kare gibi şekilleri bulur; bunlar insanın aklına gelebilecek basit, düşük seviyeli özniteliklerdir. Orta seviyede birinci katmandaki kadar olmasa da bir desenin varlığı az çok anlaşılır. Katman sayısı arttıkça ve ağ derinleştikçe, öznitelikler gözle bakıldığında anlamsızlaşır. Hoca bunlara karmaşık öznitelikler dediğini, gözümüzle ilişkilendiremediğimiz bir deseni yakalama şansı verdiklerini söyledi.

> **Hocanın vurgusu:** Bu tür ağlarda katman sayısı arttıkça daha yüksek seviyeli öznitelik üretme şansı doğar. "Derin ağ yapısı neden başarılı?" sorusunun birinci cevabı budur. (Hoca ikinci bir cevabı ilerleyen slaytlarda anlatacağını söyledi.)

**Soru:** Conv1_1, Conv3_2 gibi adlardaki numaralar ne anlama geliyor? **Cevap:** Bu ağlarda tek bir katman yerine art arda birkaç konvolüsyon uygulanır: örneğin birinci katmanda önce 64 farklı filtre uygulanır, çıktısına hemen bir konvolüsyon daha konur, sonra ReLU ve max pooling eklenir. "1_1", birinci bloktaki ilk konvolüsyonu gösterir. Mimari esnektir: bir konvolüsyon ve bir max pooling kullanılabileceği gibi, birkaç konvolüsyonu art arda koyup sonra max pooling ve ReLU eklemek de mümkündür.

Ardından CIFAR-10 üzerinde konvolüsyon, ReLU ve max pooling katmanlarından oluşan bir ağın her aşamada ürettiği öznitelikler gösterildi. Başlangıç katmanlarında belli doğrultularda çizgiler seçilebilir. İlerledikçe görüntüler, hocanın benzetmesiyle, televizyonda yayın olmadığında görülen karıncalanmaya benzer; göz bir ilişki yakalayamaz, ama ağ yüzlerce epok eğitildiğinde bu desenlerin anlamlı bir şey yakaladığı görülür. Örnekte derinlik olarak altı konvolüsyon katmanı, ardından pooling ve tam bağlı katman vardır. Son katman 10 sınıfın her biri için bir skor üretir; verilen görüntü için en yüksek skor otomobil, ikincisi kamyondur, yani ağ aracı doğru yakalamıştır.

## 11. Max Pooling

Slayt (ekrandan, 01:15:00):

- Gösterimi daha küçük ve daha yönetilebilir yapar.
- Her aktivasyon haritası üzerinde bağımsız çalışır.

Giriş görüntüleri zaten büyüktür; max pooling, görüntünün anlamını yitirmeden daha işlenebilir bir boyuta getirir. Bir bakıma çözünürlüğü düşürmeye benzer.

Örnek olarak önceki dersteki $6\times6$ ikili görüntüye uygulanan iki filtrenin $4\times4$ çıktıları kullanılır. Çıktı $2\times2$'lik bloklara ayrılır ve her bloktan en büyük değer o bloğun çıktısı olarak alınır (ekrandan, 01:15:00):

$$\text{Filtre 1} = \begin{bmatrix} 1&-1&-1 \\ -1&1&-1 \\ -1&-1&1 \end{bmatrix}, \quad \text{çıktı} = \begin{bmatrix} 3&-1&-3&-1 \\ -3&1&0&-3 \\ -3&-3&0&1 \\ 3&-2&-2&-1 \end{bmatrix}$$

Bloklar: sol üst $\{3,-1,-3,1\}$ → 3; sağ üst $\{-3,-1,0,-3\}$ → 0; sol alt $\{-3,-3,3,-2\}$ → 3; sağ alt $\{0,1,-2,-1\}$ → 1.

$$\text{max pooling (Filtre 1)} = \begin{bmatrix} 3&0 \\ 3&1 \end{bmatrix}$$

$$\text{Filtre 2} = \begin{bmatrix} -1&1&-1 \\ -1&1&-1 \\ -1&1&-1 \end{bmatrix}, \quad \text{çıktı} = \begin{bmatrix} -1&-1&-1&-1 \\ -1&-1&-2&1 \\ -1&-1&-2&1 \\ -1&0&-4&3 \end{bmatrix} \quad\Rightarrow\quad \begin{bmatrix} -1&1 \\ 0&3 \end{bmatrix}$$

(Filtre 2'nin pooling sonucu derste söylenmedi, ara adım eklendi; iki sonuç da python ile doğrulandı.)

Hoca max pooling'i bir alt örnekleme (subsampling) olarak da açıkladı: $2\times2$'lik bir blok bire indirilir, yani görüntü küçülür; küçültme ölçütü bloktaki en büyük sayıdır. Slayttaki kuş görüntüsü örneğinde her 4 pikseli temsilen bir piksel seçildiğinde görüntü küçülür ama nesne düzgün algılanmaya devam eder. Slayttaki ifade: pikseller alt örneklenerek görüntü küçültülebilir; böylece görüntüyü karakterize etmek için daha az parametre gerekir.

Son örnekte $4\times4$ bir girdiye $2\times2$ filtre ve adım 2 ile max pooling uygulanır. Hoca adımın 2 olduğuna, yani blokların örtüşmediğine dikkat çekti. Bloklardaki en büyük değerler sırasıyla 6, 8, 3 ve 4'tür; $4\times4$ girdiden $2\times2$ çıktı elde edilir. <!-- BELİRSİZ: bu örneğin $4\times4$ girdi değerleri karelerde görünmüyor; yalnız çıktı değerleri altyazıdan alındı. -->

## 12. Aktivasyon Fonksiyonları

Derin öğrenmeden önce yapay sinir ağlarında en yaygın kullanılan iki aktivasyon fonksiyonu sigmoid ve tanjant hiperboliktir. Bunlar konvolüsyon ya da filtre uygulandıktan sonra elde edilen çıkış işaretini belli bir aralığa sıkıştırmak için kullanılır. Derin öğrenmeyle birlikte ReLU ve Leaky ReLU yaygınlaştı; Maxout gibi başka türleri de vardır.

### 12.1 Sigmoid

Slayt (ekrandan, 01:20:00):

$$f(x) = \frac{1}{1 + e^{-x}}$$

- Gerçel bir sayıyı alır ve 0 ile 1 arasına "sıkıştırır".
- Artı: bir nöronun ateşleme oranı (firing rate) olarak yorumlanabilir; 0 hiç ateşlememe, 1 tam ateşlemedir.
- Eksi: sigmoid nöronlar doygunluğa ulaşır ve gradyanları öldürür, bu yüzden ağ zor öğrenir. Nöronun aktivasyonu 0 ya da 1'deyken (doygunluk):
  - bu bölgelerde gradyan neredeyse sıfırdır,
  - ağırlıklara neredeyse hiç sinyal ulaşmaz,
  - ilk ağırlıklar çok büyükse nöronların çoğu doygunluğa girer.

Hoca grafiği şöyle okudu: yatay eksen girdi, dikey eksen çıktıdır. Çıktı en küçük 0, en büyük 1 olur; girdi 0 iken çıktı yaklaşık 0,5'tir. Grafikte girdi $-6$ ile $6$ arasında çizilmiştir, ama girdi $-600$ ya da $-6000$ da olsa çıktı 0'a, büyük pozitif değerlerde 1'e sıkışır. Gelen girdi bir çekirdeğin çıktısı da olabilir, tam bağlı bir katmanın çıktısı da.

Hoca bunun işi kolaylaştırmak için yapılmış gibi göründüğünü ama hassasiyeti ciddi biçimde bozduğunu söyledi: $-600$ gibi bir değeri neredeyse 0'a eşlemek o bilgiyi anlamsızlaştırır ve türev işlemini, dolayısıyla öğrenmeyi (yakınsamayı) engeller.

### 12.2 Tanjant hiperbolik

Tanjant hiperbolik sigmoidin çok benzeridir; hoca bunu sigmoidin ölçeklenmiş (scale edilmiş) bir biçimi gibi düşünebileceğimizi söyledi.

> **Ek bilgi (derste anlatılmadı):** $\tanh(x)$ çıktıyı $(-1, 1)$ aralığına sıkıştırır ve $\tanh(x) = 2\sigma(2x) - 1$ bağıntısıyla sigmoidin ölçeklenip kaydırılmış biçimidir; sıfır merkezli olması sigmoide göre bir avantajdır, ama doygunluk sorunu aynen sürer.

### 12.3 ReLU

ReLU'da yatay eksen yine girdiyi gösterir. Sıfırdan başlayıp pozitif tarafa gidildiğinde ne girerse o çıkar; sıfırdan küçük negatif değerler için çıkış hep sıfırdır: $f(x) = \max(0, x)$.

Slayttaki avantajlar:

- Çok daha hızlı eğitilir (trains much faster): sigmoid ve tanjant hiperbolik fonksiyona göre daha hızlı yakınsar, eğitim daha az epokla tamamlanır.
- Daha ucuz bir işlemdir (less expensive operation): sigmoid ve tanjant hesaplama gücü gerektirir; ReLU'da yalnız sayının işaretine bakılır: negatifse sıfır, pozitifse gelen değer olduğu gibi gönderilir.
- Kaybolan gradyan (vanishing gradient) sorununu önler.

### 12.4 Leaky ReLU

Leaky ReLU'nun ReLU'dan tek farkı negatif bölgedir: bu bölgede girdi tamamen kesilmez, $0{,}01$ gibi küçük bir katsayıyla çarpılarak az da olsa sonraki katmana geçirilir.

## 13. Düzleştirme ve Tam Bağlı Katman

### 13.1 Düzleştirme (flatten)

Bir matrisi vektöre dönüştürme işlemine düzleştirme (flatten) denir. Matristeki değerler belli bir düzen içinde, örneğin satır satır ya da sütun sütun okunarak bir vektöre taşınır. Slayttaki küçük örnekte matrisin elemanları satır doğrultusunda okunarak vektöre yerleştirilir. <!-- BELİRSİZ: düzleştirme örneğindeki matris değerleri karelerde görünmüyor. -->

### 13.2 Tam bağlı katman (fully connected layer)

Konvolüsyon katmanları bitip öznitelik çıkarımı yapıldıktan sonra arkasına tam bağlı bir katman bağlanır. Slayt (ekrandan, 01:25:00):

- $32\times32\times3$ görüntü (ya da önceki katmandan gelen çıktı) $3072\times1$ boyutlu bir vektöre açılır ($32\cdot32\cdot3 = 3072$).
- Girdi, $10\times3072$ boyutlu ağırlık matrisi $W$ ile çarpılır ve 10 uzunluklu aktivasyon elde edilir.
- Tam bağlı katman, sıradan sinir ağlarındaki gibi bütün girdi hacmine bağlanan nöronlar içerir.
- Slayttaki formül: $W_{(10\times3072)} * x_{(1\times3072)} = \text{Activation}_{(1\times10)}$.

$W$ matrisinin içindeki değerler eğitilen parametrelerdir. CIFAR-10'un 10 kategorisi olduğu için çıktı 10 uzunlukludur ve her eleman bir sınıfın skorunu verir. $W$ matrisi 10 satır ve 3072 sütundan oluşur: matrisin bir satırı $x$ vektörüyle çarpılıp bir çıktı üretilir; 10 satır olduğu için 10 çıktı üretilir.

**Soru (bir öğrenci):** Matris-vektör çarpımı için $x$ vektörünün $3072\times1$ olması gerekmez mi? **Cevap:** Hoca haklı olduğunu söyledi: slayttaki yazış biçimi ters olmuştur. $W$'nin bir satırı 3072 uzunlukludur ve bir sütun vektörüyle çarpılmalıdır; yani $x$ $3072\times1$ yazılmalıdır. Öğrencinin ek uyarısı üzerine çıktının da $10\times1$ olacağını onayladı.

> **Ders sonrası not:** Boyutlar tutarlı yazıldığında çarpım $W_{(10\times3072)}\, x_{(3072\times1)} = \text{Activation}_{(10\times1)}$ olur; slayttaki $1\times3072$ ve $1\times10$ gösterimi yalnız satır vektörü kullanılan $x^T W^T$ biçimine uyar.

## 14. Basit Bir Sinir Ağı, Parametre Sayısı ve Eğitim

### 14.1 Parametre sayısı

Parametre sayısına yeniden vurgu yapmak için hazırlanmış slayt (ekrandan, 01:30:00): 3 nöronlu bir girdi katmanı $x$, 4 nöronlu bir gizli katman $h$ ve 2 nöronlu bir çıkış katmanı $y$ vardır.

$$h = \sigma(W_1 x + b_1), \qquad y = \sigma(W_2 h + b_2)$$

$W_1$, girdi ile gizli katman arasındaki bağlantıların ağırlıklarıdır; $b_1$ sapmadır; $\sigma$ aktivasyon fonksiyonudur. $W_2$, gizli katmanın çıkışından çıkış katmanına giden bağlantıların ağırlıklarıdır.

- Nöron sayısı: $4 + 2 = 6$ (girdiler sayılmaz).
- Ağırlık sayısı: $[3\times4] + [4\times2] = 12 + 8 = 20$.
- Sapma sayısı: düğüm sayısı kadar, $4 + 2 = 6$.
- Toplam: $26$ öğrenilebilir parametre.

Ağ eğitilirken sürekli güncellenen parametrelerin sayısı budur. (Python ile doğrulandı.)

### 14.2 Eğitim nasıl yapılır

Eğitim adımları şöyle anlatıldı:

- Etiketli verinin içinden bir alt küme (batch) örneklenir.
- Bu küme ağdan ileri geçirilir ve elimizdeki parametrelerle tahminler elde edilir.
- Tahmin ile gerçek sonuç arasındaki farka bakılarak hata (kayıp) hesaplanır.
- Ağdaki ağırlıklar bu hatayı azaltacak şekilde güncellenir.

Hata fonksiyonu amaç fonksiyonu (objective function) ya da maliyet fonksiyonu (cost function) olarak da adlandırılabilir; maliyet en aza indirilir ya da bir hedef en büyüklenir, kısaca hata en aza indirilir. Bunu yapan en temel yöntem gradyan iniş (gradient descent) algoritmasıdır; hoca ayrıntıları sonraki derste anlatacağını söyledi.

## 15. İleri Geçiş ve Softmax

### 15.1 Tek ileri geçiş

Slayttaki örnek (ekrandan, 01:35:00) bir metin sınıflandırma problemidir: girdi metni TF-IDF ya da kelime gömmeleri (word embeddings) gibi bir yöntemle sayısal bir vektöre çevrilir. Dört sınıf vardır: çok olumlu, olumlu, olumsuz, çok olumsuz. $W$ ağırlık matrisinin satır sayısı sınıf sayısına, sütun sayısı $x$ vektörünün boyutuna eşittir: $4\times3$.

$$W = \begin{bmatrix} 0{,}2 & -0{,}5 & 0{,}1 \\ 2{,}0 & 1{,}5 & 1{,}3 \\ 0{,}5 & 0{,}0 & 0{,}25 \\ -0{,}3 & 2{,}0 & 0{,}0 \end{bmatrix}, \quad x_i = \begin{bmatrix} 0{,}1 \\ 0{,}2 \\ 0{,}3 \end{bmatrix}, \quad b = \begin{bmatrix} 1{,}0 \\ 3{,}0 \\ 0{,}025 \\ 0{,}0 \end{bmatrix}$$

Adım adım (ara adım eklendi):

- 1. satır: $0{,}02 - 0{,}10 + 0{,}03 = -0{,}05$; $+1{,}0 = 0{,}95$
- 2. satır: $0{,}20 + 0{,}30 + 0{,}39 = 0{,}89$; $+3{,}0 = 3{,}89$
- 3. satır: $0{,}05 + 0 + 0{,}075 = 0{,}125$; $+0{,}025 = 0{,}15$
- 4. satır: $-0{,}03 + 0{,}40 + 0 = 0{,}37$; $+0 = 0{,}37$

Sonuç $[0{,}95;\ 3{,}89;\ 0{,}15;\ 0{,}37]$'dir ve en büyük değer ikinci satırdadır: karar "olumlu" (positive) sınıfıdır. (Python ile doğrulandı.)

> **Ders sonrası not:** Slaytta sonuç sütununun altında $\sigma(x_i; W, b)$ yazıyor, ama sayılar doğrudan $Wx_i + b$'ye eşittir; yani gösterilen değerler aktivasyon uygulanmamış ham skorlardır. Hoca da bu slaydın yalnız matris-vektör çarpımı ve sapma eklemeyi temsil ettiğini söyledi.

Hoca bunun ham bir sonuç olduğunu, karar için en büyük değerin seçildiğini ama bu değerlerin bir softmax katmanından da geçirilmesi gerektiğini söyledi.

### 15.2 Softmax

Ham skorlar yüzdesel bir ifade değildir; yalnız hangisinin en büyük olduğunu söyler. Softmax işlemi bunları olasılık olarak yorumlanabilecek hale getirir. Slayt (ekrandan, 01:40:00): softmax uygulanmadan önce vektörün bazı bileşenleri negatif ya da 1'den büyük olabilir ve toplamları 1 etmeyebilir; softmax'tan sonra her bileşen $(0,1)$ aralığında olur ve bileşenlerin toplamı 1 olur.

$$P(Y = k \mid X = x_i) = \frac{e^{s_k}}{\sum_j e^{s_j}}, \qquad s = f(x, W)$$

Slayttaki örnek (bir kedi görüntüsü için üç sınıfın skorları), adım adım:

| Skor $s$ | $e^{s}$ | Normalize |
|---|---|---|
| 3,2 | 24,5 | 0,13 |
| 5,1 | 164,0 | 0,87 |
| -1,7 | 0,18 | 0,001 |

Üstellerin toplamı $24{,}5 + 164{,}0 + 0{,}18 \approx 188{,}7$'dir; her üstel bu toplama bölünür. (Python ile doğrulandı: $0{,}130$; $0{,}869$; $0{,}00097$.)

5,1 zaten en büyük skor olduğu için ikinci sınıfın seçileceği bellidir, ama softmax "yüzde kaç?" sorusunun cevabını verir: yüzde 87. Hoca bunu bir tür normalizasyon olarak açıkladı: değerler 0-1 arasına getirilip yüzde olarak gösterilir. 3,2 ve 5,1 gibi büyüklükler tek başına pek bir şey ifade etmezken, birine yüzde 87, diğerine yüzde 13 demek sonucu çok daha belirgin kılar.

> **Hocanın vurgusu:** Bir matris ve vektör verip softmax çıktısını hesaplatmak güzel bir sınav sorusu olabilir.

## 16. ImageNet Yarışması ve CNN Mimarileri

### 16.1 ImageNet yarışması

Hoca, Stanford'daki dersten alınan ve mimarileri karşılaştırarak anlatan bir özet üzerinden ilerledi. ImageNet, bin farklı kategori için milyonlarca görüntü toplanmış zengin bir görüntü kütüphanesidir. Bu kütüphane üzerinde her yıl bir sınıflandırma yarışması düzenlenmiştir.

- 2012'de derin bir CNN (AlexNet) yarışmayı ilk kez CNN tabanlı bir model olarak kazanmış ve test hata oranını yaklaşık %16'ya düşürmüş, ikinci olan yöntemi yaklaşık 10 puan farkla geçmiştir.
- Sonraki yıllarda (2013, 2014, 2015) hata oranı hızla düşmüş, 2014'te yaklaşık %7 seviyesine inmiştir.
- 2015'te ResNet ile hata oranı %3,6 civarına inmiştir. İnsan bu görüntüleri yaklaşık %5 hatayla tanırken modelin daha düşük hata yapması üzerine yarışmanın "bittiği" söylenmiştir.

Hoca insanların da hata yaptığını, birbirleriyle tutarlı olmadıklarını anlattı: görüntüyü hazırlayan kişi doğru etiketi bilir, ama başka insanlar fotoğrafa baktığında nesneyi her zaman bulamaz. <!-- BELİRSİZ: yıllara göre hata oranları altyazıda bozuk (ör. "%62", "3.77"); burada yalnız anlaşılabilen değerler yazıldı. -->

> **Ders sonrası not:** Altyazıda ResNet'in hata oranı 3,77 olarak geçiyor; ILSVRC 2015'te ResNet'in top-5 hata oranı büyük olasılıkla %3,57'dir. AlexNet'in 2012'deki top-5 hatası büyük olasılıkla %15,3, ikinci olanınki %26,2'dir.

### 16.2 AlexNet

Slayt (ekrandan, 01:45:00): "ImageNet Classification with Deep Convolutional Neural Networks" [Krizhevsky, Sutskever, Hinton, 2012], "AlexNet".

Mimari: CONV1, MAX POOL1, NORM1, CONV2, MAX POOL2, NORM2, CONV3, CONV4, CONV5, MAX POOL3, FC6, FC7, FC8.

- Girdi: $227\times227\times3$ görüntüler ($224\times224$ dolgudan önce); renkli görüntüler.
- İlk katman: 96 adet $11\times11$ filtre, adım 4.
- Çıktı hacmi: $(N-F)/S + 1 = (227 - 11)/4 + 1 = 55 \Rightarrow 55\times55\times96$.
- Bu katmandaki parametre sayısı: $(11\cdot11\cdot3)\cdot96 = 34.848 \approx 35\text{K}$.

Hoca artık bu hesapları rahatça yapabileceğimizi söyledi. AlexNet gibi ilk mimarilerde $11\times11$, $7\times7$ gibi oldukça büyük filtreler kullanılmıştır. En sondaki softmax katmanı her kategori için üretilen skorları olasılığa çevirir.

> **Ders sonrası not:** Slayttaki 35K yalnız ağırlıkları sayar; 96 sapma da eklenirse katmanın parametre sayısı $34.848 + 96 = 34.944$ olur (python ile doğrulandı).

### 16.3 VGGNet

VGG ağında AlexNet'teki $11\times11$ gibi büyük filtreler yerine $3\times3$ filtreler seçilmiş, ama derinlik artırılmıştır: AlexNet'te 5 konvolüsyon katmanı varken VGG'de katman sayısı çok daha fazladır. Hoca slayttaki tespiti çok güzel bulduğunu söyledi (ekrandan, 01:50:00):

- Neden daha küçük filtreler ($3\times3$ konvolüsyon)?
- Adım 1'li üç $3\times3$ konvolüsyon katmanından oluşan bir yığın, tek bir $7\times7$ konvolüsyon katmanıyla aynı etkin alıcı alana (effective receptive field) sahiptir.
- Üç $3\times3$ konvolüsyon (adım 1) katmanının etkin alıcı alanı nedir? $7\times7$.
- Ama daha derindir ve daha çok doğrusal olmayanlık içerir.
- Ve daha az parametre gerektirir: katman başına $C$ kanal için $3\cdot(3^2C^2) = 27C^2$ ile $7^2C^2 = 49C^2$.

Art arda uygulanan küçük filtreler aynı bölgeyi kapsadığı için büyük bir filtrenin etkisini verir, ama parametre sayısı daha azdır. Hoca bir öğrencinin sorusu üzerine $7\times7$'nin $49C^2$, üç $3\times3$'ün $27C^2$ verdiğini yeniden gösterdi. Parametreler eğitimde optimize edilen, iyileştirilen değerlerdir; parametre sayısının az olması ağın daha az karmaşık olduğunu gösterir. Buradan çıkan sonuç, büyük filtreler yerine küçük filtrelerle ilerlemenin daha mantıklı olduğudur.

Slaytta VGG16'nın toplam parametre sayısı da verilmiştir. Eğitim için o günün en iyi kartlarından dört adet Nvidia Titan Black GPU kullanılmış ve eğitim 2-3 hafta sürmüştür. Hoca, bugün elimizdeki makinelerle bir gün eğitmenin bile sıkıcı geldiğini, güçlü bir hesaplayıcının işi çok kolaylaştırdığını söyledi.

> **Ders sonrası not:** Hoca VGGNet'i 2015 olarak andı; VGG ağı büyük olasılıkla ImageNet 2014 yarışmasında yer almış ve 2014'te yayımlanmıştır. VGG16'nın toplam parametre sayısı büyük olasılıkla yaklaşık 138 milyondur.

### 16.4 GoogLeNet ve ResNet

Mimari gelişim daha derin, katman sayısı daha fazla modellere doğru sürmüştür. GoogLeNet, Inception modülünü eklemiş ve sınıflandırma hatasını 6,7'ye indirmiştir; Inception modülü gerçekten başarı getirmiştir. Bu modülde $1\times1$ konvolüsyon filtreleri de kullanılır.

ResNet (2015) mimarisinde katman sayısı 152'dir; oldukça derin bir ağdır. Hoca bu mimarilerin önemli bir farkını şöyle anlattı: bir katmanda elde edilen sonuç, araya giren katmanlar atlanarak sonraki bir katmana girdi olarak verilir; bu, önceki dönemde kullanılmayan bir yapıdır. Artık ağda (Residual Network) bir katmanda elde edilen sonuç, sonraki bir katmanın çıktısına toplanarak eklenir ve sonuçların daha iyi çıktığı görülmüştür. Hoca bunların "deneye deneye" bulunmuş ilginç fikirler olduğunu söyledi.

Artık (residual) blok: bloğun girdisi iki konvolüsyon katmanından geçirilir, sonra bu sonuca bloğun girdisi eklenir. ResNet mimarisindeki bu atlamalı yapı slaytta gösterilir.

> **Ek bilgi (derste anlatılmadı):** Artık blokta katmanlar doğrudan istenen eşlemeyi $H(x)$ değil, artığı $F(x) = H(x) - x$ öğrenir; bloğun çıktısı $F(x) + x$ olur. Kimlik (identity) yolunu izleyen gradyan, çok derin ağlarda bile alt katmanlara zayıflamadan ulaşabildiği için 152 katmanlı ağlar eğitilebilir hale gelmiştir.

### 16.5 Mimarilerin karşılaştırılması

Slayttaki karşılaştırma grafiğinde ("Curious Comparison") her model bir daireyle gösterilir:

- Dairenin büyüklüğü parametre sayısını gösterir: daire ne kadar küçükse o kadar az parametre vardır.
- Sola yakınlık daha az işlem gerektirdiğini gösterir.
- Yukarıya yakınlık daha yüksek doğruluk demektir.

O günkü modeller arasında Inception ve ResNet modelleri, parametre sayısının ve işlem karmaşıklığının az olması nedeniyle iyi görünür. Hoca günümüzde EfficientNet ailesinin de oldukça az parametreyle yüksek başarı sağladığını, slaytları yeni mimarilerle güncelleyebileceğini söyledi.

## 17. Keras

Slayt (ekrandan, 01:55:00): Keras, Python ile yazılmış, TensorFlow, CNTK ya da Theano üzerinde çalışabilen yüksek seviyeli bir sinir ağı API'sidir. Hızlı deney yapmayı sağlamaya odaklanılarak geliştirilmiştir: "Fikirden sonuca en az gecikmeyle gidebilmek, iyi araştırma yapmanın anahtarıdır."

Hoca kendisinin Keras'ı TensorFlow altında kullandığını söyledi. Öğrencilerin çoğunun TensorFlow ile az çok deneyimi olduğunu tahmin ederek, artık bu çerçeveyi daha bilinçli kullanmalarını, içindeki iş adımlarını takip edip gerekirse değiştirmelerini, neyi neden seçtiklerinin farkında olarak ilerlemelerini önerdi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00 ve derste sözlü, 00:30:33): Girdi $7\times7$, filtre $3\times3$ ve dolgu yokken adım 1, 2 ve 3 için çıktı boyutu ne olur?

> **Çözüm (derste verildi; python ile doğrulandı):** $(N-F)/S + 1$: $S=1 \Rightarrow 5\times5$, $S=2 \Rightarrow 3\times3$, $S=3 \Rightarrow 2{,}33$. Adım 3'te sonuç tam sayı olmadığı için filtre görüntüye tam oturmaz; bu ayar kullanılamaz.

**Soru 2** (ekrandan, 00:35:00 ve derste sözlü, 00:35:28): $7\times7$ girdi için $F=3$ ve $P=1$, $F=5$ ve $P=2$ seçilirse çıktı boyutu ne olur?

> **Çözüm (derste verildi):** $(7 - 3 + 2)/1 + 1 = 7$ ve $(7 - 5 + 4)/1 + 1 = 7$. İki durumda da çıktı girişle aynı boyuttadır; genel kural $P = (F-1)/2$'dir.

**Soru 3** (ekrandan, 00:40:00): Girdi hacmi $32\times32\times3$; adım 1 ve dolgu 2 ile 10 adet $5\times5\times3$ filtre uygulanıyor. Çıktı hacmi ne olur? Bu katmanda kaç parametre vardır?

> **Çözüm (derste verildi; python ile doğrulandı):** Çıktı $(32 - 5 + 4)/1 + 1 = 32 \Rightarrow 32\times32\times10$. Parametre: $10\cdot(5\cdot5\cdot3) = 750$ ağırlık $+ 10$ sapma $= 760$.

**Soru 4** (derste sözlü, 00:38:43): $32\times32\times10$ hacme adım 1 ile $7\times7$ filtreler uygulanacak ve çıktının uzamsal boyutu girişle aynı kalacak. Filtrenin derinliği ve dolgu ne olmalı?

> **Çözüm (derste verildi):** Filtre $7\times7\times10$ olmalı (derinlik girdiyle aynı), dolgu $P = (7-1)/2 = 3$ alınmalı.

**Soru 5** (derste sözlü, 00:45:47): $56\times56\times64$ girdiye 32 adet $1\times1$ konvolüsyon filtresi uygulanırsa filtre boyutu ve çıktı ne olur?

> **Çözüm (derste verildi):** Her filtre $1\times1\times64$'tür; çıktı $56\times56\times32$ olur. Uzamsal boyut korunur, derinlik filtre sayısına iner.

**Soru 6** (ekrandan, 01:15:00): Önceki dersteki Filtre 1'in $4\times4$ çıktısına $\begin{bmatrix} 3&-1&-3&-1 \\ -3&1&0&-3 \\ -3&-3&0&1 \\ 3&-2&-2&-1 \end{bmatrix}$ $2\times2$, adım 2 max pooling uygulanırsa sonuç ne olur?

> **Çözüm (derste verildi; python ile doğrulandı):** $\begin{bmatrix} 3&0 \\ 3&1 \end{bmatrix}$.

**Soru 7** (ekrandan, 01:30:00): 3 girdi, 4 nöronlu bir gizli katman ve 2 çıkış nöronundan oluşan tam bağlı ağda kaç öğrenilebilir parametre vardır?

> **Çözüm (derste verildi; python ile doğrulandı):** Ağırlık $3\cdot4 + 4\cdot2 = 20$, sapma $4 + 2 = 6$; toplam 26.

**Soru 8** (ekrandan, 01:40:00; hoca sınav sorusu olabileceğini söyledi): Skorlar $[3{,}2;\ 5{,}1;\ -1{,}7]$ ise softmax çıktısı nedir?

> **Çözüm (derste verildi; python ile doğrulandı):** $e^{s} = [24{,}53;\ 164{,}02;\ 0{,}18]$, toplam $188{,}74$; softmax $= [0{,}13;\ 0{,}87;\ 0{,}001]$.

**Soru 9** (ekrandan, 01:45:00): AlexNet'te $227\times227\times3$ girdiye adım 4 ile 96 adet $11\times11$ filtre uygulanıyor. Çıktı hacmi ve bu katmandaki parametre sayısı nedir?

> **Çözüm (derste verildi; python ile doğrulandı):** $(227 - 11)/4 + 1 = 55 \Rightarrow 55\times55\times96$. Ağırlık sayısı $(11\cdot11\cdot3)\cdot96 = 34.848 \approx 35\text{K}$; sapmalarla birlikte 34.944.

**Soru 10** (ekrandan, 01:50:00): Adım 1'li üç $3\times3$ konvolüsyon katmanının etkin alıcı alanı nedir? Katman başına $C$ kanal için parametre sayısını tek bir $7\times7$ katmanla karşılaştırın.

> **Çözüm (derste verildi):** Etkin alıcı alan $7\times7$'dir. Parametre: $3\cdot(3^2C^2) = 27C^2$, buna karşılık $7^2C^2 = 49C^2$; küçük filtreler daha az parametre ve daha çok doğrusal olmayanlık sağlar.

## Dersin Toparlaması

Bu derste bir konvolüsyon katmanının nasıl çalıştığı ve boyutlarının nasıl hesaplandığı ayrıntılı işlendi. Filtrenin derinliği girdinin derinliğine eşittir; her filtre bir aktivasyon haritası üretir ve çıktı derinliği filtre sayısına eşittir. Çıktının uzamsal boyutu $(N - F + 2P)/S + 1$ formülüyle, parametre sayısı $(F\cdot F\cdot D_1)\cdot K + K$ ile bulunur; $P=(F-1)/2$ dolgu boyutu korur. $1\times1$ konvolüsyon derinliği değiştirir, max pooling ise uzamsal boyutu küçültür. Katmanlar derinleştikçe düşük seviyeli kenar ve çizgilerden insan gözünün anlamlandıramadığı yüksek seviyeli özniteliklere geçilir.

Ardından aktivasyon fonksiyonları (sigmoid, tanh, ReLU, Leaky ReLU), düzleştirme, tam bağlı katman, küçük bir ağın parametre sayımı, eğitim döngüsü ve softmax anlatıldı. Son bölümde ImageNet yarışması üzerinden AlexNet, VGGNet, GoogLeNet ve ResNet mimarilerinin gelişimi ve Keras kütüphanesi tanıtıldı. Hoca bir sonraki derste düzenlileştirme (regularization), dropout ve aşırı öğrenme (overfitting) konularını, eğitimdeki optimizasyonun ayrıntılarıyla birlikte anlatacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
