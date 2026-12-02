# Ders 4 Genişletilmiş Notu: Veri Ön İşleme: Tanımlayıcı İstatistikler, Benzerlik Ölçüleri, Temizleme, Bütünleştirme ve Dönüştürme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın. Ders büyük ölçüde İngilizce anlatıldı ve altyazının Türkçe kısımları çoğu yerde anlamsız Whisper tekrarlarından oluşuyor; bu boşluklar slayt ve tahta karelerinden tamamlandı.

## İçindekiler

- 1. Dersin Planı ve Veri Ön İşlemenin Yeri
- 2. Gerçek Dünya Verisi Neden Kirlidir?
- 3. Ön İşlemenin Önemi ve Biçimleri
- 4. Tanımlayıcı Veri Özetleme: Merkezi Eğilim
- 5. Dağılım Ölçüleri: Çeyrekler, Kutu Grafiği, Varyans
- 6. Normal Dağılım ve Korelasyon
- 7. Benzerlik ve Uzaklık Ölçüleri
- 8. Yüksek Korelasyonlu ve Tekrarlanan Öznitelikler
- 9. Veri Temizleme: Eksik ve Gürültülü Veri
- 10. Veri Bütünleştirme
- 11. Veri Dönüştürme ve Normalizasyon
- 12. Veri İndirgeme ve Ayrıklaştırmaya Kısa Bakış
- Örnek Sorular

## 1. Dersin Planı ve Veri Ön İşlemenin Yeri

Ders, veri madenciliğinde veri ön işleme (data preprocessing) konusuyla devam etti (00:01:28). Hocaya göre veri madenciliğinin en temel süreçlerinden biri veriyi modellemeye hazırlamaktır ve tipik bir veri madenciliği uygulamasında en çok zaman alan kısım budur. Gerçek dünyadan gelen ham veri temiz değildir.

Slayttaki ders planı şöyleydi (ekrandan, 00:05:00):

- Neden veriyi ön işleriz? (Why preprocess the data?)
- Tanımlayıcı veri özetleme (descriptive data summarization)
- Veri temizleme (data cleaning)
- Veri bütünleştirme ve dönüştürme (data integration and transformation)
- Veri indirgeme (data reduction)
- Ayrıklaştırma (discretization)
- Özet

Hoca, farklı veri kümelerinin farklı ön işleme ihtiyaçları olduğunu söyledi: bazıları modellemeye daha hazır, bazıları daha kirlidir; bu yüzden süreç planlanmalıdır. Planlamadan önce verinin dağılımını ve veri noktalarının eğilimlerini anlamak gerekir; hangi ön işlemenin gerektiğine bu bilgiyle karar verilir. Veri indirgeme ayrı bir derste ayrıntılı ele alınacak bir konu olarak anıldı.

## 2. Gerçek Dünya Verisi Neden Kirlidir?

### 2.1 Kirli verinin üç türü

Hoca, Kaggle'dan ya da kendi topladığı verilerle çalışmış olan herkesin ham verinin doğrudan modellenemeyeceğini fark ettiğini söyledi. Ham veriyi yapay sinir ağı ya da rastgele orman (random forest) gibi bir algoritmaya doğrudan verirseniz hata alırsınız; bu olağandır, çünkü veride farklı biçimler, eksik değerler, tutarsızlıklar ve gürültü bulunur. Slayttaki sınıflandırma şöyledir (ekrandan, 00:10:00):

- **Eksik (incomplete):** öznitelik değerleri eksiktir, ilgilenilen bazı öznitelikler hiç yoktur ya da yalnız toplu (aggregate) veri vardır. Örnek: `occupation=" "`.
- **Gürültülü (noisy):** hata ya da aykırı değer (outlier) içerir. Örnek: `Salary="-10"`.
- **Tutarsız (inconsistent):** kodlarda ya da adlarda çelişki vardır. Örnekler:
  - `Age="42"` ama `Birthday="03/07/1997"`,
  - derecelendirme eskiden "1,2,3" iken şimdi "A, B, C",
  - tekrarlanan kayıtlar arasındaki farklar.

### 2.2 Hata ile aykırı değer arasındaki fark

Hoca, gürültü içindeki iki kavramı ayırdı: aykırı değerler veri dağılımının ortalamasından uzaklaşsa da hata değildir; genellikle geçerli veri noktalarıdır. Hatalar ise geçerli değildir (00:08:00).

Örnek olarak yaşı verdi: bir insan 120 yaşına kadar yaşayabilir; bu uç bir değerdir ama mümkündür. Oysa birinin yaşının $-10$ olması mümkün değildir; bu kesinlikle bir hatadır. Yaşın 5990 olması da imkânsızdır, kimse bu kadar uzun yaşayamaz; bu da hatadır (00:08:48).

Aykırı değerlerin veriden çıkarılması her zaman iyi bir fikir değildir, çünkü onlar da modele bilgi taşır. Hoca karar ölçütlerini şöyle sıraladı (00:09:34):

- Aykırı değer sayısı azsa çıkarılmaları modeli pek etkilemeyebilir.
- Çok sayıda aykırı değer varsa ve hepsi çıkarılırsa iyi bir model elde edilmez.
- Problemin türü de belirleyicidir: anomali tespitinde aykırı değerler tam da modelin öğrenmesi gereken örneklerdir; bu durumda çıkarılmazlar. Başka modellerde çıkarılmaları uygun olabilir.

### 2.3 Tutarsızlığın kaynakları

Büyük bir uygulama ailesine sahip her kurum tutarsızlığa açıktır; çünkü onlarca yıl önce geliştirilmiş eski (legacy) sistemlerin bakımı sürmektedir. Eski sürümde toplanan bir alan yeni sürümde olmayabilir ya da tersi olabilir; örneğin bir "skor" bilgisi uygulamanın eski sürümünde hiç bulunmayabilir (00:10:34).

Diğer kaynaklar (00:12:08):

- Verinin cihazın kendisinden yanlış gelmesi; donanım, yazılım ya da insan hataları.
- Veri iletimindeki hatalar: veri paketler halinde gönderilirken bazı paketler kaybolabilir ve kayıtlar arasında uyuşmazlık oluşur.
- IoT sensörleri gibi otomatik veri üreten cihazlar.

## 3. Ön İşlemenin Önemi ve Biçimleri

### 3.1 Neden önemli?

Slayttaki ana fikir (ekrandan, 00:15:00):

- Kaliteli veri yoksa kaliteli madencilik sonucu da yoktur (No quality data, no quality mining results!).
  - Kaliteli kararlar kaliteli veriye dayanmalıdır; örneğin tekrarlanan ya da eksik veri yanlış, hatta yanıltıcı istatistiklere yol açabilir.
  - Veri ambarı (data warehouse), kaliteli verinin tutarlı biçimde bütünleştirilmesini gerektirir.
- Veri çıkarma, temizleme ve dönüştürme, bir veri ambarı kurma işinin büyük kısmını oluşturur.

Hoca bunu "garbage in, garbage out" (çöp girerse çöp çıkar) diye özetledi: modele ne verirseniz verin bir şey öğrenir, ama kötü veriden öğrenilen anlamlı olmaz (00:14:08). Bu yüzden veriyi temizlemeye zaman ayırmak gerekir.

> **Hocanın vurgusu:** Ön işleme gösterişli bir iş değildir; genelde sıkıcı, ayrıntılı ve zahmetlidir. Ama tahminlerdeki büyük iyileşmeler bu aşamada yapılır ve modelin veriyi asıl öğrendiği yer burasıdır. Bir veri madenciliği sürecinde zamanın yaklaşık %70'i ön işlemeye gider (00:14:28).

<!-- BELİRSİZ: 00:14:53-00:15:38 arasında hoca model ve algoritma seçimine ayrılan zamanın oranından söz ediyor (altyazıda "%10" geçiyor), ancak cümle Whisper tarafından bozulmuş. -->

### 3.2 Veri kalitesinin boyutları

Ön işleme aşamasında veri toplanır, temizlenir, dönüştürülür ve merkezi bir depoya, genellikle bütün analizlerin yapıldığı bir veri ambarına yüklenir (00:15:55). Yüklemeden önce veri kalitesi için önemli boyutlar şunlardır (00:16:20):

- Doğruluk (accuracy) ve tamlık (completeness),
- Tutarlılık (consistency),
- Güncellik (timeliness),
- İnanılırlık,
- Verinin özgün olması: veriyi sentetik olarak üretmek iyi bir fikir değildir; bazen gerekli olabilir ama gerçek veri tercih edilir.

### 3.3 Ön işlemenin biçimleri

Slayttaki şema dört biçimi gösterir (ekrandan, 00:20:00):

- **Veri temizleme (data cleaning):** kirli görünen veri "yıkanır" ve temiz görünen veriye dönüşür.
- **Veri bütünleştirme (data integration):** bir veritabanı, bir veri küpü ve düz bir dosya tek bir depoda birleşir. Hoca, birden çok veritabanından ya da dosyadan veri seçilip birleştirilerek modellemede kullanılacak "tek bir doğru sürüm" (single version of the truth) elde edildiğini söyledi (00:17:37).
- **Veri dönüştürme (data transformation):** slayt örneği $-2, 32, 100, 59, 48 \rightarrow -0.02, 0.32, 1.00, 0.59, 0.48$. Birçok makine öğrenmesi algoritması verinin normalize edilmesini ister (00:18:12).
- **Veri indirgeme (data reduction):** $T1, \dots, T2000$ kayıt ve $A1, A2, A3, \dots, A126$ öznitelikli tablo, $T1, T4, \dots, T1456$ kayıt ve $A1, A3, \dots, A115$ öznitelikli tabloya indirgenir. Hoca bunu, büyük bir öznitelik kümesinden daha küçük ama aynı ya da benzer bilgiyi temsil eden bir kümeye geçmek diye tanımladı (00:18:47).

> **Ek bilgi (derste anlatılmadı):** Slayttaki dönüştürme örneği ondalık ölçekleme (decimal scaling) ile uyumludur: en büyük mutlak değer 100 olduğundan her değer 100'e bölünmüştür; $-2/100 = -0.02$, $100/100 = 1.00$.

## 4. Tanımlayıcı Veri Özetleme: Merkezi Eğilim

### 4.1 Amaç

Veriyi betimlemek için onu denetimsiz (unsupervised) biçimde incelemek gerekir; çünkü amaç veriyi tanımlamaktır (00:20:29). Bunu sağlayan istatistiksel ölçüler merkezi eğilimi, değişkenliği ve yayılımı gösterir; her öznitelik için verinin nasıl dağıldığı anlaşılır. Görsel araçlar da bu incelemede kullanılır.

### 4.2 Ortalama, ortanca, tepe değer

Merkezi eğilimin en basit ölçüsü aritmetik ortalamadır: her öznitelik için bütün veri noktalarının ortalaması alınır (00:21:30). Ama ortalama her zaman iyi bir merkezi eğilim tahmini değildir, çünkü aykırı değerlere duyarlıdır. Diğer ölçüler ortanca (median) ve tepe değerdir (mode).

Hoca tanımları şöyle özetledi (00:22:30):

- **Ortanca:** bir öznitelikteki bütün değerler baştan sona sıralandığında ortada kalan değerdir. Değer sayısı tekse tam ortadaki değerdir; çiftse ortadaki iki değerin ortalamasıdır.
- **Ortalama:** bütün değerlerin toplamının değer sayısına bölünmesidir. Budanmış ortalama (trimmed mean), ağırlıklı aritmetik ortalama, örneklem ortalaması ve kitle ortalaması gibi türleri vardır.
- **Tepe değer:** en sık görülen değerdir. Bir fikir verir ama merkezi eğilim için her zaman en iyi seçim değildir (00:28:29).

**Soru:** Aykırı değer olduğunda ortalamaya ne olur? (00:23:24)

**Cevap:** Sohbetten gelen cevap, aykırı değerlerin ortalamayı veri kümesini yeterince temsil etmez hale getirebileceği, ortancanın ise aykırı değerden etkilenmediğiydi. Hoca bunu tahtada bir saçılım çizerek açıkladı (ekrandan, 00:25:00): değerlerin çoğu belli bir bölgede toplandığında ortalamanın o bölgede olması beklenir. Ama uç bölgede birkaç aykırı değer varsa, ortalama hesabında bu değerlerle diğerleri arasındaki büyük fark toplama girer ve ortalamayı ($\bar{x}$) kendi tarafına doğru çeker (00:24:56).

<!-- BELİRSİZ: 00:25:59-00:28:19 arasındaki anlatım Whisper tarafından tamamen bozulmuş; tahtadaki çizimin devamı karelerde görünmüyor. -->

### 4.3 Simetrik ve çarpık veri

Slayt (ekrandan, 00:30:00) simetrik, sağa çarpık ve sola çarpık veride üç ölçünün yerini gösterir; çarpıklık kuyruğun yönüyle adlandırılır:

| Dağılım | Ölçülerin soldan sağa sırası |
|---|---|
| Simetrik (normal) | Ortalama = ortanca = tepe değer (aynı nokta) |
| Sağa çarpık (sağda uzun kuyruk) | Tepe değer, ortanca, ortalama |
| Sola çarpık (solda uzun kuyruk) | Ortalama, ortanca, tepe değer |

Hoca, üç ölçü aynı yerdeyse dağılımın simetrik ya da normal olduğunu, çarpıklık varsa ortalama ile ortancanın aynı yerde olmayacağını söyledi (00:29:45). Aykırı değerler sağdaysa veri sağa çarpıktır.

## 5. Dağılım Ölçüleri: Çeyrekler, Kutu Grafiği, Varyans

### 5.1 Çeyrekler ve kutu grafiği

Hoca, önceki derste kutu grafiklerinden (boxplot) söz edildiğini hatırlattı ve tahtada bir kutu grafiği üzerinde ölçüleri gösterdi (00:30:53): alt uç minimum, kutunun alt kenarı $Q_1$ (25. yüzdelik), ortadaki çizgi ortanca ($Q_2$, ikinci çeyrek), kutunun üst kenarı $Q_3$ (75. yüzdelik), üst uç maksimum.

Slayttaki tanımlar (ekrandan, 00:35:00):

- **Çeyrekler:** $Q_1$ (25. yüzdelik), $Q_3$ (75. yüzdelik).
- **Çeyrekler açıklığı (inter-quartile range):** $IQR = Q_3 - Q_1$.
- **Beş sayı özeti:** min, $Q_1$, $M$, $Q_3$, max.
- **Kutu grafiği:** kutunun uçları çeyreklerdir, ortanca işaretlenir, bıyıklar (whiskers) çizilir ve aykırı değerler tek tek gösterilir.
- **Aykırı değer:** genellikle $1.5 \times IQR$'den daha yüksek ya da daha düşük değer.

Hoca, $IQR$ ile belirli bir veri dağılımı için bir değerin aykırı olup olmadığına karar veren bir eşik kurulabileceğini söyledi (00:32:26).

> **Ek bilgi (derste anlatılmadı):** Yaygın kullanımda eşikler $Q_1 - 1.5 \times IQR$ ve $Q_3 + 1.5 \times IQR$ olarak alınır; bu aralığın dışındaki değerler aykırı sayılır.

### 5.2 Varyans ve standart sapma

Varyans, her veri noktasının veri kümesi ortalamasından farkının karelerinin ortalamasıdır (00:32:45). Slayttaki formüller (ekrandan, 00:35:00):

Kitle varyansı ($N$ kitle büyüklüğü, $\mu$ kitle ortalaması):

$$\sigma^2 = \frac{1}{N}\sum_{i=1}^{n}(x_i-\mu)^2 = \frac{1}{N}\sum_{i=1}^{n}x_i^2 - \mu^2$$

Örneklem varyansı:

$$s^2 = \frac{1}{n-1}\sum_{i=1}^{n}(x_i-\bar{x})^2 = \frac{1}{n-1}\left[\sum_{i=1}^{n}x_i^2 - \frac{1}{n}\left(\sum_{i=1}^{n}x_i\right)^2\right]$$

Standart sapma $s$ (ya da $\sigma$), varyansın ($s^2$ ya da $\sigma^2$) kareköküdür. Slayt hesabı "cebirsel, ölçeklenebilir" (algebraic, scalable computation) diye niteler.

### 5.3 Kitle, örneklem ve $n-1$

**Soru:** Örneklem varyansında neden $n$ yerine $n-1$'e böleriz? $n$'e bölseydik ne olurdu? (00:34:10)

Hoca önce kitle ile örneklem farkını bir örnekle anlattı (00:34:35): İstanbul'daki erkeklerin ortalama boyunu bilmek istediğimizi düşünelim; bu bizim kitlemizdir. Herkesin boyunu ölçmek mümkün müdür? Pratikte imkânsızdır: ölçmeye başlasanız bile insanların %1-2'sine ulaştığınızda bazıları ölmüş, bazıları taşınmış, bazıları doğmuş olur. Yani kitlenin tamamını ölçmenin yolu yoktur. Ama ortalama boyu tahmin etmek için buna gerek de yoktur; bir örneklemle çalışılır.

**Cevap:** Hoca bunu serbestlik derecesi (degree of freedom) kavramıyla açıkladı (00:37:17): örneklemin serbestlik derecesi $n-1$'dir, çünkü (örneklem ortalaması hesaplandıktan sonra) değerlerin hepsi serbestçe değişemez; kitlenin serbestlik derecesi ise $n$'dir. Bu yüzden iki formülün paydası farklıdır.

<!-- BELİRSİZ: 00:36:07-00:37:05 arasında hoca n-1 düzeltmesinin örneklem varyansını nasıl etkilediğini Türkçe anlatıyor, ancak altyazı bozuk. -->

> **Ek bilgi (derste anlatılmadı):** Örneklem ortalaması $\bar{x}$, örneklemin kendisinden hesaplandığı için noktalara gerçek $\mu$'den daha yakındır; $n$'e bölmek varyansı sistematik olarak küçük tahmin eder. $n-1$'e bölmek (Bessel düzeltmesi) bu yanlılığı giderir.

## 6. Normal Dağılım ve Korelasyon

### 6.1 Normal dağılımın özellikleri

Normal dağılmış bir veride (00:38:12):

- $\mu \pm \sigma$ aralığı verinin yaklaşık %68'ini,
- $\mu \pm 2\sigma$ aralığı yaklaşık %95'ini kapsar; hoca bunun güven aralığı (confidence interval) diye de adlandırıldığını, bir şeyin bu aralıkta olacağının %95 oranında güvence altında olduğunu söyledi (00:39:00),
- $\mu \pm 3\sigma$ aralığı yaklaşık %99.7'sini kapsar. Sağda 3, solda 3 standart sapma, yani toplam 6 sigma, veri kümesinin neredeyse tamamını kapsar (00:39:14).

Veri normal dağılmışsa bu özelliklerden yararlanılarak veriden benzer bilgiler çıkarılabilir.

### 6.2 Korelasyon kavramı

Veriyi ve öznitelikler arasındaki ilişkiyi anlamak için bakılan bir diğer önemli ölçü iki değişken arasındaki korelasyondur (00:39:50). Slayt pozitif ve negatif korelasyonlu iki saçılım grafiği gösterir (ekrandan, 00:40:00):

- **Pozitif korelasyon:** bir değişken artınca diğeri de artar.
- **Negatif korelasyon:** iki değişken zıt etkileşir; $x$ bir birim artırılınca $y$ bir miktar azalır.

**Soru:** Korelasyon hiç olmasaydı nasıl bir şekil beklerdiniz? Korelasyonun alabileceği en büyük ve en küçük değerler nelerdir? İlişki yoksa korelasyon katsayısı ne olur? (00:41:19)

**Cevap:** İlişki yoksa katsayı 0 olur; bir değişkeni değiştirmek diğerinde bir şey değiştirmez (00:42:24). En büyük değer $+1$, en küçük değer $-1$'dir; ilişki yoksa 0 ya da 0'a yakın bir değer çıkar. $-1$ de bir ilişkidir, yalnız ters yönlüdür. Farklı korelasyon değerlerine sahip örnek saçılımlarda katsayı 0'a yaklaştıkça noktalar rastgele dağılmış gibi görünür, katsayı büyüdükçe noktalar düz bir çizgiye dönüşür (00:43:22).

### 6.3 Korelasyonun hesabı

Aradan sonra hoca korelasyonun hesabına geçti (01:00:26). İki vektör $p$ ve $q$ için korelasyon, her vektörün ortalamadan farkının standart sapmaya bölünmesiyle elde edilen standartlaştırılmış vektörlerin iç çarpımıdır (01:00:53).

> **Ek bilgi (derste anlatılmadı):** Standart tanım $p'_k = (p_k - \bar{p})/s_p$, $q'_k = (q_k - \bar{q})/s_q$ olmak üzere $corr(p,q) = \frac{p' \cdot q'}{n-1}$ biçimindedir (kitle için payda $n$).

> **Hocanın vurgusu:** Korelasyon doğrusal (linear) bir ölçüdür; yalnız doğrusal ilişkiler için geçerlidir. Bazı veri noktaları doğrusal ilişkili değildir ve korelasyon bu ilişkileri gösteremez (01:01:13).

## 7. Benzerlik ve Uzaklık Ölçüleri

### 7.1 Benzerlik ile uzaklık

Benzerlikleri bulmak, k-NN gibi birçok algoritmanın temelidir (01:02:03). Benzerlik ve benzemezlik (dissimilarity) zıt ölçülerdir; benzerlik genelde 0 ile 1 arasında ölçülür: 0 hiç ilişki olmadığını, 1 tamamen aynı olduğunu gösterir.

Hoca tahtada üç boyutlu bir uzayda $p_1$, $p_2$, $p_3$ vektörlerini çizdi (ekrandan, 01:05:00) ve uzaklık ile benzerlik arasındaki ilişkiyi sordu.

**Soru:** Uzaklık ile benzerlik arasında nasıl bir ilişki vardır? (01:04:18)

**Cevap:** Ters ilişki vardır; uzaklık arttıkça benzerlik azalır (01:04:24). Tahtada bu ilişki şöyle yazıldı (ekrandan, 01:05:00):

$$Sim(p_1, p_2) = \frac{1}{dist(p_1, p_2)}$$

Ardından Öklid uzaklığı soruldu (01:05:21); tahtada iki boyutlu noktalar $p_1 = (x_1, y_1)$, $p_2 = (x_2, y_2)$ için $\sqrt{(x_1-x_2)^2 + (y_1-y_2)^2}$ yazıldı ve üç boyuta $p_3 = (x_3, y_3, z_3)$ diye genişletildi (ekrandan, 01:10:00).

### 7.2 Açı ve kosinüs benzerliği

Tahtada $p_2$ ile $p_3$ arasındaki açı $\alpha_1$, $p_1$ ile $p_3$ arasındaki açı $\alpha_2$ diye işaretlendi (ekrandan, 01:10:00).

**Soru:** Bu şekle göre hangisi daha benzer, $p_1$ ile $p_3$ mü yoksa $p_2$ ile $p_3$ mü? (01:08:52)

**Cevap:** $\alpha_2$ açısı çok daha büyük olduğu için $p_2$ ile $p_3$ daha benzerdir (01:10:02). Tahtadaki karşılaştırma:

| | $p_2$, $p_3$ | $p_1$, $p_3$ |
|---|---|---|
| Benzerlik | $Sim(p_2,p_3)$ daha büyük | $Sim(p_1,p_3)$ daha küçük |
| Açı | $\alpha_1$ (küçük) | $\alpha_2$ (büyük) |
| Uzaklık | $dist(p_2,p_3)$ | $dist(p_1,p_3)$ |

Yani açı küçüldükçe benzerlik artar. Hoca ardından sınır durumları sordu: açı 0 ise vektörler aynı yöndedir ve benzerlik en büyüktür.

**Soru:** Benzerlik 0 ise iki vektör arasındaki açı ne olur? (01:11:35)

**Cevap:** Bir öğrenci 180° dedi. Hoca dikkat edilmesi gerektiğini söyledi: 180°'de benzerlik 0 değil, negatif olur; büyük bir değerdir ama negatiftir, yani $-1$'dir. Benzerliği 0 yapan açı 90°'dir; bu durumda vektörler dik (ortogonal) olur (01:12:01).

Bu davranış tam olarak kosinüs fonksiyonununkidir (ekrandan, 01:15:00):

$$\cos 0° = 1, \qquad \cos 90° = 0, \qquad \cos 180° = -1$$

Bu yüzden iki vektör arasındaki açının kosinüsü bir benzerlik ölçüsü olarak kullanılır: $\cos(\alpha) = Sim(\cdot)$. Tahtada benzerlik için üç seçenek listelendi: Öklid (Euclidean), kosinüs (cosine), korelasyon (correlation).

**Soru:** Açı yalnız tam doğrusal veri vektörleri için mi kullanılır? (01:14:45)

**Cevap:** Vektörlere uygulanır, ama noktalar için de başlangıç noktasından birer vektör çizilebilir; bunu yapabiliyorsanız yöntemi uygulayabilirsiniz (01:14:56).

Kosinüsü hesaplamak zor değildir: iki vektörün iç çarpımı, uzunluklarının çarpımına bölünür (01:15:50):

$$\cos(x, y) = \frac{x \cdot y}{\|x\|\,\|y\|}$$

Vektörlerle çalışırken çoğu zaman benzerlik ölçüsü olarak kosinüs ya da korelasyon kullanılır. Öklid uzaklığı da kullanılabilir, ama bazen fazla basit kaldığı için sorun çıkarır (01:17:18).

### 7.3 Diğer ölçüler

Hoca, çok sayıda benzerlik ölçüsü olduğunu, hepsine zaman olmadığını söyleyerek bazılarının adını verdi (01:17:36): Jaccard benzerliği, Jaccard'ın genelleştirilmiş hali olan Tanimoto, Hamming uzaklığı ya da benzerliği. Verinin biçimine, vektör gösterimine ve öznitelik türüne göre farklı ölçüler seçilir. Sıralı (ordinal) özniteliklerde sıra farkı, aralık (interval) özniteliklerinde değerler arasındaki fark benzerlik ölçüsü olarak kullanılabilir (01:18:24).

### 7.4 Minkowski uzaklığı

Minkowski uzaklığı Öklid uzaklığının genelleştirilmiş halidir ve bir $r$ parametresine bağlıdır (01:19:13):

$$d(p, q) = \left(\sum_{k=1}^{n}|p_k - q_k|^r\right)^{1/r}$$

Slayttaki özel durumlar (ekrandan, 01:20:00):

- $r = 1$: şehir bloğu (city block; Manhattan, taxicab, $L_1$ norm) uzaklığı. Hamming uzaklığı bunun genel kullanım örneklerindendir; iki ikili (binary) vektör arasındaki uzaklığı bulur.
- $r = 2$: Öklid uzaklığı.
- $r \rightarrow \infty$: supremum ($L_{max}$ norm, $L_\infty$ norm) uzaklığı; vektörlerin değerleri arasındaki en büyük farkı ifade eder.
- $r$ ile $n$ karıştırılmamalıdır; bütün bu uzaklıklar tüm boyutlar için tanımlanmıştır.

> **Ders sonrası not:** Hoca anlatırken bir yerde "$L_1$ is the maximum distance" dedi (01:20:30); slayta göre değerler arasındaki en büyük farkı veren $L_\infty$ (supremum) uzaklığıdır. $L_1$ mutlak farkların toplamıdır.

<!-- BELİRSİZ: 01:20:32-01:21:10 arasında P1 ve P2 noktalarıyla yapılan küçük bir L-infinity örneği var ("so the distance actually is 3, it takes the maximum"); noktaların koordinatları altyazıdan çıkarılamıyor ve bu anın karesi yok. -->

### 7.5 Uzaklık ölçüsünün özellikleri

Her uzaklık ölçüsünün sağlaması gereken üç özellik vardır (01:21:23):

- **Negatif olmama (positivity):** uzaklık negatif olamaz. Noktalar aynıysa 0'dır; fiziksel uzaklık gibi sıfır ya da pozitiftir.
- **Simetri:** $A$'dan $B$'ye gitmek ile $B$'den $A$'ya gitmek aynı uzaklıktır; nereden bakıldığı uzaklığı değiştirmez.
- **Üçgen eşitsizliği:** genelde kanıtlaması en zor olandır. $A$'dan başka bir $C$ noktasına uğrayarak $B$'ye gitmek, doğrudan $A$'dan $B$'ye gitmekten kısa olamaz. $C$, $A$ ile $B$ arasındaki doğru üzerindeyse iki yol eşit olur (01:22:26):

$$d(A, B) \le d(A, C) + d(C, B)$$

Bu üç özelliği sağlayan her ölçü bir metriktir; yeni bir uzaklık metriği öne sürülüyorsa bu üçünün sağlandığı kanıtlanmalıdır (01:23:46).

### 7.6 İkili vektörler arasında benzerlik

Değerleri 0 ya da 1 olan ikili vektörlerde basit eşleşme (simple matching) ve Jaccard katsayıları kullanılır (01:24:00). Slayttaki tanımlar (ekrandan, 01:25:00); $p$ ve $q$ ikili öznitelikler içeren vektörlerdir:

- $M_{01}$: $p$'nin 0 ve $q$'nun 1 olduğu değerlerin sayısı,
- $M_{10}$: $p$'nin 1 ve $q$'nun 0 olduğu değerlerin sayısı,
- $M_{00}$: $p$'nin 0 ve $q$'nun 0 olduğu değerlerin sayısı,
- $M_{11}$: $p$'nin 1 ve $q$'nun 1 olduğu değerlerin sayısı.

$$SMC = \frac{\text{eşleşme sayısı}}{\text{öznitelik sayısı}} = \frac{M_{11} + M_{00}}{M_{01} + M_{10} + M_{11} + M_{00}}$$

$$Jaccard = \frac{\text{1-1 eşleşme sayısı}}{\text{ikisi birden sıfır olmayan öznitelik sayısı}} = \frac{M_{11}}{M_{01} + M_{10} + M_{11}}$$

Hoca slaytın yanına iki ikili vektör yazıp sayımları gösterdi: $M_{00}$, iki vektörün de 0 olduğu konumların sayısıdır ve bu örnekte 2'dir; $M_{01}$ de 2'dir (01:24:46). Basit eşleşme 0-0 eşleşmelerini de 1-1 eşleşmelerine ekleyip bütün özniteliklere böler; Jaccard ise yalnız 1-1 eşleşmelerini kullanır (01:25:36).

<!-- BELİRSİZ: Tahtadaki vektörler el yazısıyla ve kısmen üstü çizili; karede p1 = 0 0 0 1 0 1, p2 = 1 0 1 1 0 1 gibi okunuyor. Bu okumayla M00 = 2, M01 = 2, M10 = 0, M11 = 2 çıkar (tahtadaki M00 = 2 ile uyumlu), yani Jaccard = 2/4, SMC = 4/6 olur. Hoca ise sözlü olarak Jaccard = 2/5, SMC = (2+2)/5 dedi (01:25:48). Vektörlerin tam değeri ve hocanın paydası doğrulanamadı. -->

### 7.7 Kosinüs benzerliğinin kullanım yeri

Kosinüs benzerliği özellikle çok sayıda sıfır ya da boş alan içeren öneri sistemlerinde (recommender systems) yararlıdır (01:26:24). Bu tür verilerde Öklid uzaklığı istenmeyen karşılaştırma sonuçları verebilir; kosinüs ise büyük vektör kümelerinde iyi çalışır.

## 8. Yüksek Korelasyonlu ve Tekrarlanan Öznitelikler

Öznitelikler arasındaki ilişkiyi, hem hedef değişkenle hem de bağımsız değişkenler arasında anlamak önemlidir (01:26:58).

**Soru:** Aynı ya da çok benzer, yani yüksek korelasyonlu iki değişkeniniz varsa ikisini birden modelde kullanmalı mısınız? Kullanmamalıysanız neden? (01:27:35)

**Cevap:** Aynı veri modele birden çok kez kodlanmış olur ve bu modeller için büyük bir sorundur (01:28:42). Bu matematiksel sorun modelin doğru çalışmamasına yol açar. Bu yüzden öznitelikler arasındaki yüksek korelasyona dikkat etmek gerekir.

<!-- BELİRSİZ: 01:28:57-01:29:38 arasında hoca tek öznitelik kullanımıyla doğruluk arasındaki ilişkiden söz ediyor, ancak cümle bozuk. -->

Öznitelikler veri kümesine yanlışlıkla tekrar eklenmiş de olabilir (01:30:04).

**Soru:** Adları aynı olmasa bile tekrarlanan bir özniteliği nasıl yakalarsınız? Tekrarlanan verinin korelasyonu ne olur? (01:30:12)

**Cevap:** Korelasyona bakılır; tekrarlanan öznitelikler arasında korelasyon %100'dür (01:30:25). Bir öğrencinin belirttiği gibi, biri diğerinin skaler katı olan, yani bir ölçek katsayısıyla doğrusal olarak ifade edilen öznitelikler de aynı bilgiyi taşır (01:31:47).

<!-- BELİRSİZ: 01:30:52-01:31:30 arasında farklı birimlerle ya da farklı ölçekle tutulmuş aynı öznitelik üzerine bir örnek veriliyor gibi, ancak altyazı anlamsız. -->

## 9. Veri Temizleme: Eksik ve Gürültülü Veri

### 9.1 Veri temizleme görevleri

Slayt (ekrandan, 01:30:00):

- Önem: veri temizleme, veri analizindeki en büyük problemlerden biridir.
- Görevler:
  - Eksik değerleri doldurmak,
  - Aykırı değerleri belirlemek ve gürültülü veriyi yumuşatmak,
  - Tutarsız veriyi düzeltmek,
  - Veri bütünleştirmeden kaynaklanan fazlalığı (redundancy) gidermek.

### 9.2 Eksik verinin nedenleri

Eksik veri bir cihaz arızasından, bir sensörün doğru çalışmamasından ya da insanların veri vermek istememesinden kaynaklanabilir (01:32:29). Ya da veri baştan hiç toplanmamış, uygulamanın sonraki sürümleri toplamaya başlamıştır; bu durumda eski kayıtlarda boşluklar olur.

### 9.3 Eksik veriyle başa çıkma

Slayttaki yöntemler (ekrandan, 01:35:00):

- **Kaydı yok saymak (ignore the tuple):** genelde sınıflandırmada sınıf etiketi eksikse yapılır; öznitelik başına eksik değer oranı çok farklıysa etkili değildir. Hoca bunun her zaman iyi bir fikir olmadığını söyledi (01:33:01).
- **Eksik değeri elle doldurmak:** zahmetli ve çoğu zaman uygulanamaz.
- **Otomatik doldurmak:**
  - Global bir sabitle, örneğin "unknown"; bu yeni bir sınıf mı yaratır? Hoca, standart bir değer kullanmanın sorunu tam çözmediğini söyledi (01:34:08).
  - Öznitelik ortalamasıyla. Hoca, ortalamanın her zaman en iyi fikir olmadığını hatırlatıp slayta "median" yazdı (01:34:18).
  - Aynı sınıfa ait örneklerin öznitelik ortalamasıyla; daha akıllıca. Hoca, sınıfların farklı eğilimleri olabileceğini anlattı: örneğin "hayır" sınıfındakiler bir öznitelikte daha yüksek değerlere, "evet" sınıfındakiler daha küçük değerlere sahip olabilir (01:35:40).
  - En olası değerle: Bayes formülü ya da karar ağacı gibi çıkarıma dayalı yöntemlerle o öznitelik tahmin edilir. Hoca bunun bu probleme en akıllıca çözüm olduğunu söyledi (01:36:33).

> **Hocanın vurgusu:** Eksik değerlere dikkat edin; bir özniteliğin çok büyük bir yüzdesi eksikse doldurma yöntemleri sorun yaratır (01:36:48).

<!-- BELİRSİZ: 01:37:00-01:38:00 arasında hoca eksik oranı çok yüksek (altyazıda %90 geçiyor) bir öznitelikle ne yapılacağını anlatıyor; altyazı bozuk olduğu için önerisi çıkarılamadı. -->

### 9.4 Gürültülü veri ve bölmeleme

Gürültülü veri için bölmeleme (binning), regresyon, kümeleme ya da insan denetimi kullanılabilir (01:38:18). Bölmeleme, sayıları eşit genişlikli (equal width) ya da eşit derinlikli (equal depth) bölmelere ayırmaktır.

Slayttaki örnek (ekrandan, 01:40:00):

Fiyat için sıralı veri (dolar): 4, 8, 9, 15, 21, 21, 24, 25, 26, 28, 29, 34. Hoca yanına "12 points" yazdı; her bölmede 4 değer olacak biçimde eşit frekanslı (equi-depth) üç bölmeye ayrılır:

| Bölme | Değerler | Ortalamayla yumuşatma | Sınırlarla yumuşatma |
|---|---|---|---|
| Bin 1 | 4, 8, 9, 15 | 9, 9, 9, 9 | 4, 4, 4, 15 |
| Bin 2 | 21, 21, 24, 25 | 23, 23, 23, 23 | 21, 21, 25, 25 |
| Bin 3 | 26, 28, 29, 34 | 29, 29, 29, 29 | 26, 26, 26, 34 |

- **Bölme ortalamasıyla yumuşatma:** bölmedeki her değer bölmenin ortalamasıyla değiştirilir. Bin 1 için $(4+8+9+15)/4 = 36/4 = 9$. Bin 2 için $(21+21+24+25)/4 = 91/4 = 22.75$ ve Bin 3 için $(26+28+29+34)/4 = 117/4 = 29.25$ çıkar; slaytta 23 ve 29 olarak tam sayıya yuvarlanmıştır (ara adım eklendi).
- **Bölme sınırlarıyla yumuşatma:** bölmenin en küçük ve en büyük değeri sınırdır; her değer hangi sınıra yakınsa o sınırın değerini alır. Bin 1'de 8 ve 9, 4'e 15'ten daha yakın olduğu için 4 olur.

Hoca slaytta 34'ün yanına 134 yazarak bir aykırı değerin bölme ortalamasını nasıl çekeceğini gösterdi (ekrandan, 01:40:00). Bu durumda Bin 3'ün ortalaması $(26+28+29+134)/4 = 54.25$ olur ve bölmedeki hiçbir değeri temsil etmez (ara adım eklendi).

<!-- BELİRSİZ: 01:40:28-01:41:48 arasındaki anlatım altyazıda büyük ölçüde bozuk; yalnız 4, 15, 21, 24 gibi sınır değerleri seçilebiliyor. -->

### 9.5 Kümeleme ile aykırı değer bulma

Kümelemede birbirine benzeyen, normal değerler birlikte kümelenir; aykırı değerler bu dağılımların dışında kalır (01:42:13). Bu da uygulanabilecek bir başka stratejidir.

## 10. Veri Bütünleştirme

İkinci aradan sonra hoca veri bütünleştirmeye geçti (01:58:33). Birden çok veri kümesinin birleştirilmesi gereken birçok durum vardır ve birleştirme sırasında sorunlar çıkar. Slayt (ekrandan, 02:00:00):

- **Veri bütünleştirme:** birden çok kaynaktan gelen veriyi tutarlı bir depoda birleştirir.
- **Şema bütünleştirme:** örneğin `A.cust-id` ≡ `B.cust-#`; farklı kaynakların üst verisi (metadata) bütünleştirilir. Hoca, farklı veri kaynaklarının hem varlıklar hem öznitelik adları için farklı adlandırma kullanabildiğini söyledi; bir veritabanında "age" olan alan başka birinde başka bir adla tutulabilir (01:58:58).
- **Varlık tanımlama problemi (entity identification problem):** birden çok kaynaktaki gerçek dünya varlıklarını eşleştirmek; örneğin Bill Clinton = William Clinton. Bazı veritabanları aynı kişiyi farklı adlarla tutar; gerçekte aynı oldukları anlaşılırsa tekrarlanan değerler kaldırılır.
- **Veri değeri çatışmalarını bulmak ve çözmek:** aynı gerçek dünya varlığı için farklı kaynaklardaki öznitelik değerleri farklıdır. Olası nedenler: farklı gösterimler, farklı ölçekler; örneğin metrik ve İngiliz birimleri.

**Türetilmiş öznitelikler:** Türetilmiş öznitelikler tam olarak aynı olmasa da yüksek korelasyona sahip olur (02:00:17). Örnek olarak yıllık gelir ve aylık gelir verildi; bu iki değer birbirine dönüştürülebilir ya da birinden diğeri türetilebilir. Bunlar korelasyon analiziyle bulunur ve gereksiz olanlar çıkarılır (02:00:39).

## 11. Veri Dönüştürme ve Normalizasyon

### 11.1 Neden normalizasyon?

Veri dönüştürme modellerin doğru kurulmasına yardım eder ve modellerin doğruluğunu olumlu etkiler (02:01:04). Veri noktaları arasındaki ölçek farkları büyük değişimlere yol açar ve birçok algoritmayı etkiler; bazı öznitelikler diğerlerini bastırır (dominate). Normalizasyon için min-max normalizasyonu, z-skor normalizasyonu ve ondalık ölçekleme (decimal scaling) kullanılabilir (02:01:39).

Hoca gerekçeyi bir tabloyla gösterdi (ekrandan, 02:05:00). $x_1$ yaş, $x_2$ medeni durum (evliyse 1, değilse 0), $x_3$ maaş, $y$ hedef değişkendir:

| Nokta | $x_1$ (yaş) | $x_2$ (medeni durum) | $x_3$ (maaş) |
|---|---|---|---|
| $p_1$ | 19 | 0 | 5000 |
| $p_2$ | 25 | 1 | 25000 |
| $p_3$ | 40 | 1 | 100000 |

k-NN uyguladığımızı ve noktalar arasındaki uzaklığı Öklid uzaklığıyla bulduğumuzu varsayalım (02:03:07). Tahtadaki hesap:

$$dist(p_1, p_3) = \sqrt{(19-40)^2 + (0-1)^2 + (25000-100000)^2}$$

Terimler $21^2 = 441$, $1^2 = 1$ ve $75000^2$ diye işaretlendi (ekrandan, 02:05:00).

**Soru:** Bu hesapta yanlış olan nedir? (02:04:08)

**Cevap:** Tek bir öznitelik bütün sonucu belirleyebilir (02:04:43). Maaş farkı 75000 mertebesindeyken yaş farkının karesi yalnız 441'dir; maaş, sonucu belirleyen tek etken olmamalıdır. Diğer öznitelikler de eşit katkı yapabilmelidir, ama bu haliyle yapamaz. Bu yüzden normalizasyon gerekir.

> **Ders sonrası not:** Tahtada maaş farkı $25000-100000$ diye yazıldı (02:03:49), oysa tablodaki $p_1$ maaşı 5000'dir; doğru terim $(5000-100000)^2 = 95000^2$ olur. Doğru hesapla $dist(p_1,p_3) = \sqrt{441 + 1 + 95000^2} \approx 95000.002$ çıkar (python ile doğrulandı). Hocanın vardığı sonuç değişmez: uzaklığın neredeyse tamamını maaş belirler.

### 11.2 Min-max normalizasyonu

Hoca min-max normalizasyonunda değerlerin örneğin $[0, 1]$'e eşlendiğini anlattı ve genel formülü öğrencilerle birlikte kurdu (02:06:30). Tahtada eski aralığın uçları $min_{old}$, $max_{old}$, yeni aralığın uçları $min_{new}$, $max_{new}$ diye işaretlendi; örnek yeni aralık 1 ile 5 arasıydı (ekrandan, 02:10:00).

Formülün kuruluşu:

- Payda ne olmalı? Önce $max_{old} / min_{old}$ önerildi, hoca bunu $max_{old} - min_{old}$ diye düzeltti (02:08:13). Tahtadaki ilk hali:

$$\frac{v - min_{old}}{max_{old} - min_{old}}$$

- Bu ifade değeri $[0,1]$'e taşır. Yeni aralık $[0,1]$ değilse ne yapılmalı? Bir öğrenci maksimum değerle çarpmayı önerdi (örneğin 5 ile) (02:10:14). Hoca yaklaştığını ama değişkenin doğru olmadığını söyledi: hedef aralığın genişliğiyle, yani $max_{new} - min_{new}$ ile çarpmak gerekir. 1 ile 5 arasındaki aralığın genişliği 5 değil 4'tür (02:11:09).
- Bu çarpım her şeyi 0 ile 4 arasına eşler. Bir öğrencinin belirttiği gibi değerleri sağa kaydırmak da gerekir; kaydırma $min_{new}$ eklenerek yapılır (02:11:52).

Sonuç, her aralık için geçerli min-max normalizasyon formülüdür:

$$v' = \frac{v - min_{old}}{max_{old} - min_{old}}\,(max_{new} - min_{new}) + min_{new}$$

Slayttaki örnek (02:12:16): bir öznitelikte minimum 12000, maksimum 98000 ise ve $[0,1]$'e eşleniyorsa 73000 değeri

$$v' = \frac{73000 - 12000}{98000 - 12000} = \frac{61000}{86000} \approx 0.709$$

olur (python ile doğrulandı).

### 11.3 Z-skor normalizasyonu

Diğer bir ölçekleme tekniği z-skordur (02:12:45). Z-skor verinin normal dağıldığını varsayar. Tahtada (ekrandan, 02:15:00) ortalaması $\bar{x}$ olan bir normal dağılım ve iki yanında $\pm\sigma$, $\pm 2\sigma$, $\pm 3\sigma$ noktaları çizildi. Formül:

$$v' = \frac{v - \bar{x}}{\sigma}$$

Bu değer, bir noktanın ortalamadan kaç standart sapma uzakta olduğunu gösterir. Tahtada örnek z-değerleri olarak $1.25$, $-1.562$ ve $-2.72$ işaretlendi (ekrandan, 02:15:00). Dönüşüm bütün aralığa uygulandığı için bir normalizasyon tekniği olarak da kullanılır ve sık kullanılır. Bazen z-skor normalizasyonu, bazen standardizasyon (standardization) diye adlandırılır; ikisi aynı şeydir (02:15:05).

<!-- BELİRSİZ: Tahtada z-skor değerlerinin tipik aralığı "(-4, +4)" gibi yazılmış, hoca da "between 4 and 5, sorry, plus 4" diyor (02:14:03); tam aralık doğrulanamadı. -->

## 12. Veri İndirgeme ve Ayrıklaştırmaya Kısa Bakış

Hoca, öznitelik seçme (feature selection) ve öznitelik çıkarma (feature extraction) tekniklerinin ileride ayrıntılı ele alınacağını, ama daha basit yaklaşımlar da olduğunu söyledi (02:15:41): boyut indirgeme, önemsiz özniteliklerin çıkarılması ve verinin sıkıştırılması.

Ayrıklaştırma örneği olarak yaş kovaları verildi (02:16:43): 18'e kadar çocuk, 40'a kadar genç yetişkin, 65'e kadar olgun yetişkin, 65'ten sonrası yaşlı. Sürekli bir öznitelik böylece birkaç kategoriye indirgenir.

> **Hocanın vurgusu:** Veri ön işleme zahmetli ve zaman alıcıdır, ama veri madenciliğinin en önemli parçalarından biridir ve modelleme kalitesini artırmanın büyük olasılıkla en etkili yoludur. Algoritma seçmek, parametre seçmek ve parametreleri ayarlamak ön işleme kadar zaman almaz ve onun kadar önemli değildir (02:17:58).

## Örnek Sorular

**Soru 1** (derste sözlü, 00:22:02 ve 00:23:24): Ortalama neden merkezi eğilimin her zaman en iyi tahmini değildir? Veride aykırı değer olduğunda ortalamaya ne olur?

> **Çözüm:** Ortalama, bütün değerlerin toplamına dayandığı için aykırı değerlerin büyük farkları toplama doğrudan girer ve ortalamayı aykırı değerlerin tarafına çeker. Ortanca yalnız sıralamaya baktığı için aykırı değerlerden etkilenmez.

**Soru 2** (derste sözlü, 00:34:10): Örneklem varyansında neden $n$ yerine $n-1$'e böleriz?

> **Çözüm:** Kitlenin tamamı çoğu zaman ölçülemez, örneklemle çalışılır. Örneklemin serbestlik derecesi $n-1$, kitlenin $n$'dir; bu yüzden örneklem varyansı $n-1$'e bölünür.

**Soru 3** (derste sözlü, 00:41:19 ve 00:41:58): Korelasyon katsayısının alabileceği en büyük ve en küçük değerler nelerdir? İki değişken arasında ilişki yoksa katsayı ne olur?

> **Çözüm:** En büyük $+1$, en küçük $-1$; ilişki yoksa 0 ya da 0'a yakın.

**Soru 4** (ekrandan, 01:10:00; derste sözlü, 01:08:52): Tahtada $p_2$ ile $p_3$ arasındaki açı $\alpha_1$, $p_1$ ile $p_3$ arasındaki açı $\alpha_2$'dir ve $\alpha_2$ belirgin biçimde daha büyüktür. Hangi çift daha benzerdir?

> **Çözüm:** Açı küçüldükçe benzerlik arttığı için $Sim(p_2,p_3) > Sim(p_1,p_3)$.

**Soru 5** (derste sözlü, 01:11:35): Kosinüs benzerliği 0 ise iki vektör arasındaki açı nedir? 180° derseniz benzerlik ne olur?

> **Çözüm:** Benzerliğin 0 olduğu açı 90°'dir (dik vektörler). 180°'de $\cos 180° = -1$ olduğundan benzerlik $-1$'dir.

**Soru 6** (derste sözlü, 01:27:35): Yüksek korelasyonlu (neredeyse aynı) iki özniteliği aynı modelde birlikte kullanmalı mısınız?

> **Çözüm:** Hayır; aynı bilgi modele iki kez kodlanmış olur ve bu matematiksel sorun modelin doğru çalışmasını bozar. Biri çıkarılmalıdır.

**Soru 7** (derste sözlü, 01:30:12): Adları farklı olsa bile tekrarlanan bir özniteliği nasıl yakalarsınız?

> **Çözüm:** Korelasyon analiziyle; tekrarlanan (ya da birbirinin ölçeklenmiş hali olan) öznitelikler arasındaki korelasyon 1'dir.

**Soru 8** (ekrandan, 01:40:00): Sıralı fiyatlar 4, 8, 9, 15, 21, 21, 24, 25, 26, 28, 29, 34 eşit derinlikli üç bölmeye ayrılıyor. Bölme ortalamasıyla ve bölme sınırlarıyla yumuşatılmış değerleri bulun.

> **Çözüm:** Bölmeler [4, 8, 9, 15], [21, 21, 24, 25], [26, 28, 29, 34]. Ortalamayla: 9, 9, 9, 9 / 23, 23, 23, 23 / 29, 29, 29, 29 (gerçek ortalamalar 9, 22.75, 29.25). Sınırlarla: 4, 4, 4, 15 / 21, 21, 25, 25 / 26, 26, 26, 34.

**Soru 9** (ekrandan, 02:05:00; derste sözlü, 02:04:08): $p_1 = (19, 0, 5000)$, $p_3 = (40, 1, 100000)$ (yaş, medeni durum, maaş) için Öklid uzaklığı hesaplanıyor. Bu hesapta sorun nedir?

> **Çözüm:** $dist(p_1,p_3) = \sqrt{21^2 + 1^2 + 95000^2} \approx 95000.002$. Yaş ve medeni durumun katkısı ihmal edilebilir düzeydedir; uzaklığı neredeyse yalnız maaş belirler. Öznitelikler normalize edilmeden uzaklık temelli yöntemler (k-NN) yanıltıcı sonuç verir. (Tahtada maaş farkı 75000 alınmıştı; tablodaki değerlerle doğru fark 95000'dir.)

**Soru 10** (derste sözlü, 02:06:30; ekrandan, 02:10:00): Eski aralığı $[min_{old}, max_{old}]$ olan bir değeri $[min_{new}, max_{new}]$ aralığına eşleyen min-max normalizasyon formülü nedir? Minimum 12000, maksimum 98000 olan bir öznitelikte 73000 değeri $[0,1]$'e eşlenince kaç olur?

> **Çözüm:** $v' = \frac{v - min_{old}}{max_{old} - min_{old}}(max_{new} - min_{new}) + min_{new}$. Örnekte $v' = 61000/86000 \approx 0.709$.

## Dersin Toparlaması

Bu derste veri ön işlemenin neden gerekli olduğu, gerçek dünya verisinin eksik, gürültülü ve tutarsız olması üzerinden anlatıldı ve ön işlemenin dört biçimi (temizleme, bütünleştirme, dönüştürme, indirgeme) tanıtıldı. Veriyi tanımak için merkezi eğilim (ortalama, ortanca, tepe değer), dağılım (çeyrekler, kutu grafiği, varyans ve standart sapma) ve ilişki (korelasyon) ölçüleri ele alındı; ardından k-NN gibi algoritmaların temelini oluşturan benzerlik ve uzaklık ölçüleri (Öklid, kosinüs, Minkowski ailesi, ikili vektörler için SMC ve Jaccard) ve bir metriğin sağlaması gereken üç özellik işlendi.

Dersin ikinci yarısında eksik verinin doldurulması, bölmeleme ile gürültü yumuşatma, birden çok kaynaktan gelen verinin bütünleştirilmesindeki şema ve varlık tanımlama sorunları ile min-max ve z-skor normalizasyonu çözümlü örneklerle gösterildi. Veri indirgeme ve öznitelik seçme/çıkarma yöntemlerinin ileride ayrıntılı ele alınacağı belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
