# Ders 2 Genişletilmiş Notu: Veri Ön İşleme: Betimleyici İstatistik, Benzerlik, Temizleme ve Normalizasyon

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Veri ön işleme neden önemli
- 2. Gerçek dünya verisinin sorunları
- 3. Veri ön işlemenin aşamaları
- 4. Veriyi tanıma: merkezi eğilim ve dağılım
- 5. Varyans, örneklem ve popülasyon
- 6. Normal dağılım ve standart sapma bölgeleri
- 7. Korelasyon
- 8. Benzerlik ve uzaklık ölçüleri
- 9. Veri temizleme: eksik değerler
- 10. Veri temizleme: gürültü
- 11. Veri entegrasyonu
- 12. Veri dönüşümü: normalizasyon
- 13. Veri azaltma ve ayrıklaştırma
- Örnek Sorular
- Dersin Toparlaması

## 1. Veri ön işleme neden önemli

Ders, veri biliminin en çok zaman alan aşaması olan veri ön işleme (data preprocessing) konusuyla açıldı. Hocaya göre bir veri bilimi projesinde zamanın yaklaşık %60-70'i bu aşamada geçer. Modellemenin ön koşulu, veri setinin düzgün, tutarlı ve istenen biçimde olmasıdır.

Hoca, modellemenin işin asıl belirleyici kısmı olmadığını düşündüğünü söyledi. Hangi algoritmaların, alternatiflerin ve hiperparametrelerin kullanılabileceği biliniyorsa farklı modeller birbirine yakın performans verir. Model geliştirerek bir miktar başarı kazanılabilir ama bu kazanç hiçbir zaman ön işlemenin ve veri büyüklüğünün etkisi kadar olmaz. Bu yüzden ön işleme, sıkıcı görünse de hassas bir süreç olarak ele alınmalıdır.

> **Hocanın vurgusu:** Modelleme 3 aşağı 5 yukarı benzer sonuç verir; asıl farkı veri ön işleme ve veri büyüklüğü yaratır.

Dersin planı şöyle özetlendi: önce veriyi tanımak (betimleyici, yani descriptive özellikler), sonra veri temizliği, veri entegrasyonu ve dönüşümü, en son veri azaltma ve ayrıklaştırma (discretization).

## 2. Gerçek dünya verisinin sorunları

Gerçek dünyada veri temiz değildir ve hiçbir zaman modellemeye hazır halde gelmez. Sentetik örneklerde veri hazır olabilir ama gerçek veri kirlidir. Slaytta bu kirlilik üç başlıkta verildi (ekrandan, 00:10:00):

- **incomplete:** attribute değerleri eksik, bazı ilgili attribute'lar hiç yok ya da yalnız toplu (aggregate) veri var. Örnek: `occupation=" "`.
- **noisy:** hata ya da aykırı değer içerir. Örnek: `Salary="-10"`.
- **inconsistent:** kodlarda ya da adlarda çelişki var. Örnekler: `Age="42"` ile `Birthday="03/07/1997"`; eskiden rating `"1,2,3"` iken şimdi `"A, B, C"`; tekrar eden kayıtlar arasında farklılık.

### 2.1 Eksik veri

Bir sürü feature toplanır ama bazıları için veri toplanmamış olabilir. Kullanıcılardan veri toplanıyorsa bazı bilgiler hassastır: çalışma alanı, iş bilgisi, ne kadar maaş aldığı gibi. Hocanın örneğinde bir banka müşterilerinden yaş ve demografik bilgiler toplar; işini de sorabilir ama regülasyon zorunlu kılmadıkça herkes bunu söylemek zorunda değildir. Doldurulması zorunlu bir anket de çoğu zaman en az bilgiyle doldurulur. Sonuçta birçok kolonda boşluk oluşur ve o kolon modelleme için sağlıklı olmaz.

### 2.2 Gürültü ve aykırı değer farkı

Bir alanın dolu olması verinin doğru olduğu anlamına gelmez; maaş kolonunda −10 ya da −100 gibi değerler olabilir. Hoca burada gürültü (noise) ile aykırı değer (outlier) arasındaki farkı vurguladı.

Sınıftaki insanların boy ortalaması 1,70 m olsun. Aralarında 1,95 ya da 2 m boyunda basketbolcular bulunabilir. Bunlar ortalamadan çok yüksektir, dolayısıyla aykırı değerdir; ama gerçekte var olan değerlerdir ve gürültü sayılmaz. Buna karşılık bir kişinin boyu −5 m, 5 m ya da 3 m olamaz. Bunlar aykırı değer değil, hatadır (error): var olmaması gereken değerlerdir. Negatif maaş ("kimse borç vererek çalışmaz") ya da −10, −800, +500 yaş da aynı türdendir.

> **Hocanın vurgusu:** Gerçek olan uç değerler veriden çıkarılmamalı; fiziksel olarak gerçekleşmesi mümkün olmayan değerler (noise/error) çıkarılmalıdır.

Bir öğrencinin eklediği örnekle birlikte, sayı beklenen bir maaş alanına A, B, C gibi harfler girilmesi ya da UTF dışı garip semboller, başka dillerin karakterleri gelmesi de gürültüdür. Bu tür sorunlar neredeyse bütün gerçek sistemlerde, makinelerin ürettiği verilerde bile (sensör hatası, makine hatası) görülür.

### 2.3 Diğer sorunlar

- Kullanıcı girişi hataları: doktorun boy alanına sayı yerine "hastanın boyu ayakkabıyla birlikte 1.70" yazması.
- Tutarlılık sorunları: yaş kolonu statik tutulduğu için güncellenmemiş, doğum tarihine göre 45 olması gereken kişi 42 görünür. Yaşı doğum tarihinden dinamik hesaplamak gerekir.
- Kodlama farkları: bazı uygulamaların rating'i 1-2-3, bazılarının A-B-C diye kodlaması.
- Toplanmayan veriye "not applicable" gibi değerler yazılması; yazılım, donanım ya da operatör hataları; makineden makineye transferde bozulma; sensörün alakasız veri yazması.
- Tekrarlı (duplicate) veri: veri çekerken sorgu hataları, aynı kolonun farklı adlarla birden çok kez kodlanması, birden çok kaynağın birleştirilmesinde aynı kolonun tekrar gelmesi.

Doğru bir temizlik yapılmazsa modeller yanlış çıkarımlar üretir ve karar almada kullanılamaz.

### 2.4 Veri kalitesi

Veri kalitesinin tek bir standart tanımı yoktur. Kaliteli veriden söz ederken tutarlı, bütüncül, gerçeği yansıtan, olması gereken değerleri içeren, alakasız değer ve gürültüden arındırılmış veri kastedilir. Hoca bunların metrik değil, daha çok öznel nitelikler olduğunu belirtti.

## 3. Veri ön işlemenin aşamaları

Veri ön işleme beş parçada ifade edildi: veri temizliği, veri entegrasyonu, veri dönüşümü, veri boyutu azaltma (feature selection) ve ayrıklaştırma (hoca bunu encoding, label encoding gibi de düşünebileceğimizi söyledi). Slayttaki görsel (ekrandan, 00:20:00) bunu şöyle gösterir:

- **Data Cleaning:** kirli görünen veri "yıkanıp" temiz veriye dönüşür.
- **Data Integration:** birden çok kaynak (veritabanı, küp, düz dosya) tek bir depoda birleşir.
- **Data Transformation:** `-2, 32, 100, 59, 48` → `-0.02, 0.32, 1.00, 0.59, 0.48`.
- **Data Reduction:** `T1 ... T2000` satır ve `A1 ... A126` sütunluk tablo, `T1, T4, ..., T1456` satır ve `A1, A3, ..., A115` sütunluk daha küçük bir tabloya iner.

> **Ek bilgi (derste anlatılmadı):** Slayttaki dönüşüm örneği ondalık ölçeklemedir: en büyük mutlak değer 100 olduğundan her değer $10^2$'ye bölünmüştür.

## 4. Veriyi tanıma: merkezi eğilim ve dağılım

Veri geldiğinde önce betimleyici özelliklerine bakılır: merkezi eğilim (central tendency), varyasyon, yayılım (spread), özelliklerin türleri, aralıkları ve dağılımları. Hoca görselleştirmenin burada kritik olduğunu, sayılara bakmanın tek başına yetmediğini, boxplot ve histogramlarla örüntülerin daha kolay anlaşıldığını hatırlattı. Çok büyük veri setlerinde örneklem alınarak da bu incelemeler yapılabilir.

### 4.1 Ortalama, medyan, mod

Slayttaki tanımlar (ekrandan, 00:25:00):

- Ortalama (cebirsel ölçü), örneklem ve popülasyon için:

$$\bar{x} = \frac{1}{n}\sum_{i=1}^{n} x_i \qquad \mu = \frac{\sum x}{N}$$

- Ağırlıklı aritmetik ortalama:

$$\bar{x} = \frac{\sum_{i=1}^{n} w_i x_i}{\sum_{i=1}^{n} w_i}$$

- Trimmed mean: uç değerler kesilerek alınan ortalama.
- Medyan (holistic ölçü): tek sayıda değerde ortadaki değer, çift sayıda değerde ortadaki iki değerin ortalaması.
- Mod: veride en sık görülen değer; unimodal, bimodal, trimodal olabilir.

Hoca ortalamanın hangi durumlarda yanılttığını sordu.

**Soru:** Ortalama hangi durumlarda yanıltıcıdır? **Cevap:** Bir öğrenci, veri iki uçta yığılmışsa ortalamanın, çevresinde hiç veri olmayan bir noktaya düştüğünü söyledi. Hoca bunu doğruladı ve aykırı değerleri ekledi: herkes yaklaşık aynı boydayken 3-5 basketbolcu ortalamayı olması gerekenden yukarı taşır.

Bu yüzden medyan aykırı değerlere karşı daha dirençli bir ölçüdür: bütün değerler sıralanır ve ortadaki elemanın değeri alınır. Mod en sık görülen değeri verir; sıklık hakkında fikir verir ama her zaman merkeze denk gelmez, uç tarafa kaymış bir değer de en sık olabilir.

### 4.2 Simetrik ve çarpık dağılımlar

Veri normal dağılıyorsa ve aykırı değer azsa çan biçimli bir dağılım görülür; ortalama, medyan ve mod aynı noktaya yakındır. Veri bir yana çarpıksa (skewed) bu üçü ayrılır. Çarpıklığın yönü uzun kuyruğun baktığı yöne göre adlandırılır: uzun kuyruk sağa gidiyorsa right skew, sola gidiyorsa left skew.

Sağa çarpık veride mod en sık görülen değerlerin olduğu tepede kalır, ortalama kuyruktaki uç değerler tarafından sağa çekilir, medyan ikisinin arasında kalır. Sola çarpıkta durum terstir: ortalama aykırı değerlere en yakın olandır. Her iki durumda da medyan daha tutarlı bir sonuç üretir.

### 4.3 Kutu grafiği ve IQR

Hoca önceki derste görülen boxplot'u tahtada hatırlattı (ekrandan, 00:30:00). Tek bir kolon (örneğin boy, height) için çizilir. Kutunun yüksekliği çeyrekler açıklığıdır:

$$IQR = Q_3 - Q_1$$

Kutunun içindeki çizgi medyandır. IQR'a bakarak sapmaların yönü, varyansın yüksekliği ve hangi kolonlarda daha çok aykırı değer olduğu incelenebilir. Genel kural olarak kutunun $1.5 \cdot IQR$ yukarısı ve aşağısı aykırı değer sınırıdır; bunun dışındakiler aykırı, arada kalanlar normal değer sayılır.

## 5. Varyans, örneklem ve popülasyon

Varyans, her veri noktasının ortalamadan farkının karelerinin toplamının eleman sayısına bölünmesidir. Hoca burada örneklem (sample) ile popülasyon arasındaki farka dikkat çekti.

### 5.1 Popülasyonu ölçmek neden mümkün değil

Hocanın örneği: İstanbul'daki bütün insanların (yaklaşık 20 milyon) ortalama boyu ölçülmek isteniyor (ekrandan, 00:35:00). Bunu herkesi tek tek ölçerek yapmak mümkün mü?

**Soru:** 20 milyon kişinin boyunu tek tek ölçmek mümkün mü? **Cevap:** Değil. Kapı kapı gezmek günler sürer; bu sırada şehre yeni insanlar taşınır, bazıları ayrılır, bazıları ölür, yeni çocuklar doğar. Popülasyonu tamamen ölçmek pratikte imkânsızdır.

Bu bilgiye neden ihtiyaç duyulabileceği de örneklendi: otobüs kapılarının yüksekliğini standartlaştırmak için ortalama boyu ve standart sapmayı bilmek gerekir. Bir öğrenci, kabul edilen hataya göre bir örneklem seçip ölçmenin yeterli olacağını söyledi; hoca bunu doğruladı.

### 5.2 İyi örneklemin şartları

Tahtada üç şart yazıldı (ekrandan, 00:35:00):

1. Örnek sayısı (# sample) yüksek olmalı.
2. Seçim rastgele (random) olmalı.
3. Örnekler bağımsız (independent) olmalı.

Rastgeleliğin önemi bir öğrencinin örneğiyle açıklandı: örnekler hep belli bir kitleden, örneğin çocuklardan alınırsa ortalama düşük çıkar ve popülasyonu temsil etmez. Hoca bunu bir anaokulunda 20 çocuk ölçüp ortalama boyu 90 cm bulmakla örneklendi; herkesin seçilme olasılığı eşit olmalı, farklı bölgelerden rastgele seçim yapılmalıdır.

Bağımsızlık için iki örnek verildi: rastgele seçerken aynı kişinin tekrar tekrar seçilmesi, ya da tek bir mahallede rastgele seçilen kişilerin aynı aileden çıkması. Rastgele olmak yetmez, örnekler birbirinden bağımsız da olmalıdır.

Bu şartları taşıyan bir örneklem $S$'nin varyansı ve standart sapması popülasyonunkine yakın olur. Tahtadaki gösterim: $\sigma^2 \cong s^2$, $\sigma \cong s$, $Var(S) \cong Var(\sigma)$.

Farklı örneklemler arasında küçük farklar olabilir. Merkezi limit teoremine (central limit theorem) göre seçim sayısı ve örneklem sayısı artırıldıkça sonuç gerçek popülasyon değerine yakınsar. Hocaya göre birebir aynı olması gerekmez; örneklemden 1,69 m, popülasyondan ise 1,69'a çok yakın bir değer çıkarsa bu küçük hata payı karar için önemsizdir.

### 5.3 Varyans formülleri

Popülasyon üzerinden varyans alınırken farkların kareleri $N$'ye bölünür; örneklem üzerinden alınırken örneklem ortalaması $\bar{x}$ kullanılır ve $n-1$'e bölünür, çünkü serbestlik derecesi $n-1$'dir:

$$\sigma^2 = \frac{1}{N}\sum_{i=1}^{N}(x_i-\mu)^2 \qquad s^2 = \frac{1}{n-1}\sum_{i=1}^{n}(x_i-\bar{x})^2$$

Standart sapma her iki durumda da varyansın kareköküdür. Hoca bu istatistik ayrıntılarının uygulamalarda otomatik hesaplandığını, ama farkın bilinmesi gerektiğini söyledi.

## 6. Normal dağılım ve standart sapma bölgeleri

Veri normal dağılıyorsa ortalama sıfır noktası alındığında:

- ±1 standart sapma alanın yaklaşık %68'ini,
- ±2 standart sapma yaklaşık %95'ini,
- ±3 standart sapma yaklaşık %99,7'sini kapsar.

%95 istatistikte güven aralığına (confidence interval) karşılık gelir: rastgele bir şey seçildiğinde %95 olasılıkla bu aralıkta olması beklenir. Bunun dışında kalanlar gerçekleşme olasılığı düşük değerlerdir ve aykırı değer olarak adlandırılabilir.

**Soru:** Bir öğrenci, standart sapma mesafelerinin tam olarak ne anlattığını sordu. **Cevap:** Hoca şu örneği verdi: sınıfın boy ortalaması 165, standart sapması 10 olsun. 165 ± 10, yani 155 ile 175 arası; rastgele seçilen birinin bu aralıkta olma olasılığı yaklaşık %68'dir. İki standart sapma gidilince aralık 145-185 olur ve olasılık %95'tir. Bunun dışında kalan bir değerin gerçekleşme olasılığı %5'in altındadır; bu da o değerin aykırı değer olduğunu, yani nadirliğini gösterir.

> **Ders sonrası not:** Altyazıda olasılık "168" diye geçiyor; slayttaki ve konuşmanın bağlamındaki değer %68'dir. Hoca bir yerde "ortalamasının" dese de kastedilen tek bir kişinin boyunun bu aralıkta olmasıdır.

## 7. Korelasyon

Kolonlar arasındaki ilişkiyi görmek de önemlidir: biri artarken diğeri artıyor mu, azalıyor mu, yoksa aralarında ilişki yok mu? Slaytta -1,00'den +1,00'e kadar korelasyon değerleri için saçılım grafikleri gösterildi (ekrandan, 00:40:00): -1'de noktalar azalan bir doğru üzerindedir, 0'da şekilsiz bir bulut oluşur, +1'de artan bir doğru üzerindedir.

- **Pozitif korelasyon:** $x$ bir birim artınca $y$ de artar.
- **Negatif korelasyon:** $x$ artınca $y$ azalır; yine ilişki vardır, yalnız yönü terstir.
- **Sıfıra yakın korelasyon:** $x$'teki değişimin $y$'ye bir yansıması yoktur.

### 7.1 Feature seçimi açısından korelasyon

$y$ tahmin edilen bağımlı değişken, $x_1, x_2, x_3$ ise feature'lar (bağımsız değişkenler) olsun. Yüksek korelasyonda $x$ ile $y$ neredeyse doğrusal bir fonksiyonla, regresyon gibi tahmin edilebilir. Korelasyon sıfıra yakınsa o feature'ı $y$'yi tahmin etmek için kullanmanın katkısı yoktur.

Hocanın örneği bir kredi skoru modelidir: kimin borcunu ödeyip kimin ödemeyeceği tahmin edilecek. Maaş, eğitim durumu, işin niteliği gibi feature'ların ödeme ile ilişkisi olması beklenir. Kişinin tuttuğu takım ya da annesinin kızlık soyadının baş harfi gibi bir feature ise sıfır korelasyonlu olur ve kullanılmamalıdır.

**Soru:** Çok yüksek korelasyon olması doğru mu? **Cevap:** Bir öğrenci bunun veri sızıntısı (data leakage) olabileceğini söyledi: gerçekte elimizde olmayacak ama veri setinde sonuca ipucu veren feature'lardan model "kopya çekerek" öğrenir. Hoca bunu doğruladı. $x_1, \dots, x_n$ feature'larından $x_5$ hedef $y$ ile aynıysa diğer feature'ların hiçbir önemi kalmaz; model bir şey öğrenmez, tahmin edilen şey girdi olarak verilmiş olur. Bunu zaten biliyorsak tahmin etmenin anlamı yoktur.

> **Hocanın vurgusu:** Korelasyonu incelemek iki açıdan önemli: korelasyonu olmayan feature'ları çıkarmak ve hedefle birebir korele (sızıntı yapan) feature'ları tespit etmek.

### 7.2 Korelasyon hesabı

Slayttaki tanım (ekrandan, 00:45:00): korelasyon, nesneler arasındaki doğrusal ilişki ölçütüdür. Hesaplamak için $p$ ve $q$ veri nesneleri standardize edilip dot product alınır:

$$p'_k = \frac{p_k - mean(p)}{std(p)} \qquad q'_k = \frac{q_k - mean(q)}{std(q)} \qquad correlation(p,q) = p' \bullet q'$$

Hoca bunu iki vektörün dot product'ının birim uzunluklarına bölünmesi olarak da anlattı; sonuç -1 ile +1 arasında bir değerdir.

> **Ek bilgi (derste anlatılmadı):** Pearson korelasyonunun tam biçiminde standardize vektörlerin dot product'ı $n-1$'e (ya da standart sapmanın tanımına göre $n$'ye) bölünür. Ortalamadan farkları alınmış iki vektörün kosinüs benzerliği de aynı sonucu verir; hocanın "dot product bölü uzunluklar" anlatımı bu eşdeğerliğe dayanır.

## 8. Benzerlik ve uzaklık ölçüleri

Aradan sonra hoca benzerliğe geçti. Korelasyon kolonlar arasındaki ilişkiyi ölçerken benzerlik nesnelerin (satırların) birbirine ne kadar benzediğini ölçer. Benzerlik genellikle 0 ile 1 arasındadır; farklılık (dissimilarity) bunun tersidir.

### 8.1 Basit attribute'lar için benzerlik

Slayttaki tablo (ekrandan, 01:05:00), $p$ ve $q$ iki veri nesnesinin attribute değerleri olmak üzere:

| Attribute türü | Farklılık (Dissimilarity) | Benzerlik (Similarity) |
|---|---|---|
| Nominal | $d = 0$ eğer $p=q$, $d = 1$ eğer $p \ne q$ | $s = 1$ eğer $p=q$, $s = 0$ eğer $p \ne q$ |
| Ordinal | $d = \frac{\lvert p-q \rvert}{n-1}$ (değerler 0 ile $n-1$ arası tam sayılara eşlenir, $n$ değer sayısı) | $s = 1 - \frac{\lvert p-q \rvert}{n-1}$ |
| Interval ya da Ratio | $d = \lvert p-q \rvert$ | $s = -d$, $s = \frac{1}{1+d}$ ya da $s = 1 - \frac{d - min\_d}{max\_d - min\_d}$ |

Ordinal attribute, sıralı (hiyerarşik) kategorik değerdir. Hocanın örneği: ilkokul 1, ortaokul 2, lise 3, üniversite 4, yüksek lisans 5. Üniversite ile ortaokul arasındaki benzerlik:

$$s = 1 - \frac{|4-2|}{5-1} = 1 - \frac{2}{4} = 0{,}5$$

(sonuç ara adım eklenerek hesaplandı)

### 8.2 Vektörel gösterim ve Öklid uzaklığı

Tahtada bir tablo çizildi (ekrandan, 01:10:00): sütunlar $x_1, x_2, x_3, \dots, x_n$ (yaş, maaş, medeni durum gibi attribute'lar), her satır bir nokta. Örneğin $p_1 = (x_1, x_2, x_3, \dots, x_n)$ bir vektördür. Görselleştirmek için iki boyutta $p_1(x_1,y_1)$, $p_2(x_2,y_2)$, $p_3(x_3,y_3)$ noktaları alındı.

Hoca $p_1$'in $p_2$'ye mi $p_3$'e mi daha çok benzediğini sordu. Bir öğrenci Öklid uzaklığıyla bulunabileceğini söyledi. Tahtaya yazılan:

$$d_1(p_1,p_2) = \sqrt{(x_1-x_2)^2 + (y_1-y_2)^2 + \dots}$$
$$d_2(p_1,p_3) = \sqrt{(x_1-x_3)^2 + (y_1-y_3)^2 + \dots}$$

Çizimde $d_1 < d_2$ olduğu için $p_1$, $p_2$'ye daha çok benzer. Benzerlik ile uzaklık ters orantılıdır; tahtada $sim(p_1,p_2) = 1/d_1$, $sim(p_1,p_3) = 1/d_2$ biçiminde gösterildi. Birden çok nokta için ikili uzaklıklar bir uzaklık matrisinde tutulur; köşegen (noktanın kendisine uzaklığı) sıfırdır.

### 8.3 Minkowski uzaklığı

Öklid uzaklığının genellenmiş hali Minkowski uzaklığıdır. Parametre $r$ ile:

- $r = 1$: Manhattan uzaklığı (city block). İki nokta arasında bloklar boyunca gidilir; tahtada bir yönde 2, diğer yönde 1 blokluk bir yol çizildi (ekrandan, 01:15:00). Koordinat farklarının mutlak değerlerinin toplamıdır.
- $r = 2$: Öklid uzaklığı.
- $r = \infty$: supremum uzaklığı; attribute'lar üzerindeki farkların en büyüğüdür.

Hocanın slayttaki örneğinde $p_1$ ile $p_2$ arasında bir eksende 2, diğer eksende 2 fark vardır: $L_1 = 2 + 2 = 4$, $L_\infty = \max(2,2) = 2$. Aynı fark için $L_2 = \sqrt{2^2+2^2} = \sqrt{8} \approx 2{,}83$ olur (ara adım eklendi).

> **Ders sonrası not:** Hoca bir yerde "iki boyutlu yaparsak Öklid, bir boyutlu yaparsak Minkowski" ve "Minkowski mutlak değerlerin toplamıdır" dedi. Doğrusu: Minkowski genel addır, $r=1$ Manhattan (mutlak farkların toplamı), $r=2$ Öklid uzaklığıdır. Hoca hemen ardından bu doğru biçimi de söyledi.

> **Ek bilgi (derste anlatılmadı):** Minkowski uzaklığının genel formülü $d(p,q) = \left(\sum_{k=1}^{n} |p_k - q_k|^r\right)^{1/r}$ biçimindedir.

### 8.4 Uzaklık metriğinin özellikleri

Bir ölçümün uzaklık metriği sayılması için üç özellik gerekir:

1. **Pozitiflik:** uzaklık negatif olamaz; yalnız aynı noktada sıfırdır.
2. **Simetri:** A'dan B'ye uzaklık B'den A'ya uzaklığa eşittir.
3. **Üçgen eşitsizliği:** A'dan B'ye $d_1$, B'den C'ye $d_2$, A'dan C'ye $d_3$ ise $d_3 \le d_1 + d_2$ (ekrandan, 01:15:00).

### 8.5 Simple Matching ve Jaccard

İkili (0/1) vektörler için iki benzerlik ölçüsü anlatıldı:

- **Simple Matching (SMC):** eşleşen bütün attribute'ların (1-1 ve 0-0) sayısı bölü toplam attribute sayısı.
- **Jaccard:** yalnız birlikte 1 olan eşleşmeleri sayar; 0-0 eşleşmelerini kabul etmez.

Hocanın örneğinde 10 uzunluğunda iki vektörde 7 tane 0-0 eşleşmesi vardır, birlikte 1 olan hiçbir konum yoktur. SMC $= 7/10 = 0{,}7$, yani %70 benzerlik; Jaccard ise $0$ çıkar. <!-- BELİRSİZ: örnek vektörlerin tam değerleri karede yok; altyazıda okunan değerler 10 uzunluğu ile tutarsız. -->

> **Ek bilgi (derste anlatılmadı):** $f_{11}$, $f_{00}$, $f_{10}$, $f_{01}$ eşleşme sayıları olmak üzere $SMC = \frac{f_{11}+f_{00}}{f_{11}+f_{00}+f_{10}+f_{01}}$ ve $J = \frac{f_{11}}{f_{11}+f_{10}+f_{01}}$'dir. Jaccard'ın paydası, iki vektörün de 0 olduğu konumları içermez.

### 8.6 Öklid uzaklığının sorunu ve kosinüs benzerliği

Hoca Öklid uzaklığının vektörel formdaki sorununu tahtada gösterdi (ekrandan, 01:20:00):

- $P_1 = 1\,0\,0\,0\,0\,0$, $P_2 = 0\,0\,0\,0\,0\,1$
- $P_3 = 1\,1\,1\,1\,1\,0$, $P_4 = 0\,1\,1\,1\,1\,1$

$P_1$-$P_2$ için yalnız ilk ve son konum farklıdır: $d_1 = \sqrt{1^2 + 0^2 + \dots + 1^2} = \sqrt{2}$. $P_3$-$P_4$ için de yalnız ilk ve son konum farklıdır: $d = \sqrt{2}$. İki çiftin uzaklığı aynı çıkar.

**Soru:** Bu iki çiftin benzerliği gerçekten aynı mı? **Cevap:** Bir öğrenci sağdaki çiftin çok daha benzer olduğunu söyledi. Hoca doğruladı: $P_1$ ile $P_2$'nin hiç örtüşen 1'i yoktur; $P_3$ ile $P_4$ ise dört attribute'ta örtüşür, yalnız ikisinde ayrışır. Öklid uzaklığı bu farkı göremez.

Çözüm olarak vektörler arasındaki açı $\theta$ kullanılır. Açı büyüdükçe benzerlik azalır. Açı 90° ise vektörler diktir, örtüşme yoktur, benzerlik 0 olmalıdır; açı 0° ise vektörler üst üstedir, benzerlik 1 olmalıdır. $\cos 90° = 0$ ve $\cos 0° = 1$ olduğundan açının kosinüsü doğrudan benzerlik ölçüsü olarak kullanılabilir. Tahtaya yazılan formül (ekrandan, 01:25:00):

$$\cos(p_1,p_2) = \frac{p_1 \cdot p_2}{\|p_1\|\,\|p_2\|} = \frac{x_1 x_2 + y_1 y_2 + \dots + z_1 z_2}{\sqrt{x_1^2+y_1^2+\dots+z_1^2}\,\sqrt{x_2^2+y_2^2+\dots+z_2^2}}$$

Hesap pratiktir: pay karşılıklı çarpımların toplamı, payda iki vektörün uzunluklarının çarpımıdır.

Örneğe uygulanınca (ekrandan, 01:25:00):

- $\cos(P_1,P_2) = \frac{1\cdot0 + 0\cdot0 + \dots + 0\cdot1}{\sqrt{1}\,\sqrt{1}} = \frac{0}{1} = 0$
- $\cos(P_3,P_4) = \frac{1\cdot0 + 1\cdot1 + 1\cdot1 + 1\cdot1 + 1\cdot1 + 0\cdot1}{\sqrt{5}\,\sqrt{5}} = \frac{4}{5} = 0{,}8$

Sezgiyle uyumlu sonuç çıkar: ilk çiftin benzerliği 0, ikinci çiftin %80'dir. Öklid ikisine de $\sqrt{2}$ verdiği için yanıltıyordu.

> **Hocanın vurgusu:** Vektörel formda kosinüs benzerliği oldukça mantıklı sonuçlar üretir ve benzerlik metriği olarak kullanılabilir.

## 9. Veri temizleme: eksik değerler

Veri temizlemede eksik değerleri doldurmak, gerekirse tutarsız verileri elemek, aykırı değerleri tespit edip etkilerini azaltmak (smoothing) ve gürültüyü çıkarmak yapılır. Hoca gerçek olan aykırı değerlerin çoğu zaman çıkarılmadığını, gürültü ve hataların ise çıkarıldığını yineledi.

Eksik değerler en sık karşılaşılan sorunlardandır: alanlar boş bırakılmış ya da NA gibi değerlerle doldurulmuş olabilir. Boşluklu veri modele verilemez. Nedenleri arasında ekipman arızası, başka kayıtlarla tutarsız olduğu için silinmesi, yanlış anlaşılma yüzünden girilmemesi ve eski (legacy) bir uygulamada kolonun hiç toplanmamış olması (yeni kolon yalnız belli bir tarihten sonra dolu) sayıldı.

Slayttaki yöntemler (ekrandan, 01:35:00):

- **Satırı yok saymak (ignore the tuple):** naif yaklaşım. Boşluk oranı çok düşükse düşünülebilir; ama verinin %20-50'si boşsa silinemez.
- **Elle doldurmak:** az sayıda ve değer biliniyorsa mümkündür, gerçek dünyada pratik değildir.
- **Otomatik doldurmak:**
  - global bir sabitle ("unknown", "not applicable" gibi yeni bir sınıf); oran yüksekse yanlış çıkarımlara yol açabilir,
  - attribute ortalamasıyla; oran çok yüksekse anlamsızlaşabilir,
  - aynı sınıfa ait örneklerin ortalamasıyla (daha akıllıca),
  - en olası değerle: Bayes formülü ya da karar ağacı gibi çıkarım tabanlı yöntemlerle.

### 9.1 Sınıfa göre doldurma

Tahtada $x_1, x_2, x_3, \dots$ feature'ları ve bir $y$ sınıf kolonu (A, B, C sınıfları) olan bir tablo çizildi (ekrandan, 01:30:00). $x_3$ kolonunda bazı satırlarda boş değerler var. Bütün boşlukları tüm $x_3$ değerlerinin ortalamasıyla doldurmak doğru olmayabilir, çünkü $x_3$'ün ortalaması sınıftan sınıfa farklı olabilir. Boş satır B sınıfındaysa, yalnız B sınıfındaki satırların $x_3$ ortalaması ya da (aykırı değerlere karşı daha dirençli olduğu için) medyanı kullanılabilir. Bu, doldurulan değerlerin modeli yanlış yönlendirme olasılığını düşürür.

### 9.2 Tahmin ederek doldurma

Daha iyi bir yöntem, eksik değeri diğer feature'lardan tahmin etmektir. Örneğin $x_1 = 5$, $x_2 = 20$, $x_4 = 32$ olan bir satırda $x_3$'ün olası değeri bir karar ağacı ya da Bayes olasılık modeliyle tahmin edilir ve örneğin "muhtemelen 2,7" gibi bir değer bulunur. Karar ağaçları ve koşullu olasılıklar ilerideki derslerde ayrıntılı işlenecek.

Hoca olasılıksal yöntemlerin gücünü bir benzetmeyle anlattı: A şehrinden okyanus üzerinden B şehrine giden bir uçaktan belli bir saatte son sinyal alınmış ve sonra sinyal kaybolmuş olsun. Uçağın nerede aranacağı, olası rotalar üzerinden Bayes yöntemleriyle arama alanı daraltılarak belirlenir. Eksik veri doldurmada da benzer koşullu olasılık yaklaşımları kullanılabilir.

## 10. Veri temizleme: gürültü

Gürültü operatör hatasından, veri taşıma ve dönüştürme sırasındaki teknolojik sorunlardan ya da ölçüm aleti hatasından doğabilir. Etkisini azaltmak ya da onu çıkarmak için kullanılan yöntemler: binning, regresyon, kümeleme ve elle (insan) denetim.

### 10.1 Binning

Sıralı veri belli aralıklara (kutulara) bölünür ve gürültülü değer o kutudaki değerlere göre düzleştirilir. Bölme eşit sayıda elemanla (equal frequency) ya da eşit genişlikle yapılabilir. Hocanın örneğinde sıralı veri her kutuya dört değer düşecek biçimde bölündü: ilk kutuda ilk dört değer, ikinci kutuda sonraki dört, üçüncü kutuda sonraki dört. <!-- BELİRSİZ: binning slaydının tamamı karede yok; sıralı verinin tamamı ve kutu ortalamaları doğrulanamadı. Altyazıda okunan ilk değerler 4, 8, 9, 15 ve ikinci kutuda 21, 21, 24, 25'tir. -->

Kutulardan birinde −120 gibi farklı bir değer (gürültü) olabilir. İki düzleştirme yolu anlatıldı:

- **Kutu ortalamasıyla (smoothing by bin means):** kutudaki bütün değerler kutunun ortalamasıyla değiştirilir; gürültülü değer kutu ortalamasına yaklaşmış olur.
- **Kutu sınırlarıyla (smoothing by bin boundaries):** her değer kutunun başlangıç ya da bitiş değerinden hangisine yakınsa ona eşitlenir.

Kutu sınırlarıyla örnek, ilk kutu 4, 8, 9, 15 için: 8, 4'e (fark 4) 15'ten (fark 7) daha yakındır, 4 olur. 9, 4'e (fark 5) 15'ten (fark 6) daha yakındır, 4 olur. 15 kendisi sınırdır. Sonuç: 4, 4, 4, 15. İkinci kutu 21, 21, 24, 25 için 21'ler kalır, 24 sınır olan 25'e daha yakındır, 25 olur: 21, 21, 25, 25.

Kutu ortalamasıyla düzleştirmede ilk kutunun ortalaması $(4+8+9+15)/4 = 9$ olur (ara adım eklendi).

Böylece değerin kendisi yerine kutunun genel niteliği kullanılır ve gürültünün etkisi azaltılır. Buna veri düzleştirme (data smoothing) da denir.

### 10.2 Regresyon

Tahtada bir saçılım bulutu ve ondan geçen $y = mx + b$ doğrusu çizildi (ekrandan, 01:40:00). Önce verinin regresyon doğrusu bulunur. Gürültü olarak tespit edilen bir $(x_i, y_i)$ noktası, verinin genel dağılımına uysaydı doğru üzerinde bir yerde olurdu. Bu nokta, doğru üzerindeki izdüşümüyle (aynı $x$ için doğrunun verdiği $y'$ değeriyle) değiştirilir ve gürültü veri setinden temizlenmiş olur.

### 10.3 Kümeleme

Veri kümelendiğinde değerlerin çoğu birkaç kümede toplanır; kümelerin dışında kalan noktalar potansiyel gürültüdür. Her zaman gürültü değildir, aykırı değer de olabilir, ama gürültü olma olasılığı yüksektir.

**Soru:** Kümelemede ayrık değerler de bir kümeye dahil olmuyor mu, merkezin belirlenmesini etkilemiyor mu; onları nasıl tespit ederiz, görsel olarak mı? **Cevap:** Hoca küme sayısı üzerinden açıkladı. $k=5$ seçilsin; veride dört belirgin yığın ve birkaç dağınık nokta olsun. Kümeleme dört büyük küme ve bu dağınık noktalardan oluşan küçük bir küme üretir. Eleman sayısı diğerlerine göre çok az olan küme (bir, iki ya da üç eleman) potansiyel gürültüdür. $k=6$ seçilseydi başka bir tekil nokta da ayrı küme olabilirdi. Öğrenci "kümede az eleman varsa onu aykırı düşünmemiz gerekiyor" diye özetledi, hoca doğruladı.

## 11. Veri entegrasyonu

Öğrencilerin tercihiyle ara verilmeden derse devam edildi. Veri analizi genellikle çok sayıda kaynaktan gelen verinin bir veri ambarında (data warehouse) birleştirilmesiyle yapılır. Slayttaki başlıklar (ekrandan, 01:45:00):

- **Data integration:** birden çok kaynaktaki veriyi tutarlı bir depoda birleştirmek.
- **Schema integration:** örneğin `A.cust-id ≡ B.cust-#`; farklı kaynakların metadatası birleştirilir.
- **Entity identification problem:** birden çok kaynaktaki gerçek dünya varlıklarını tanımak; örneğin Bill Clinton = William Clinton.
- **Data value conflicts:** aynı gerçek varlık için farklı kaynaklarda farklı attribute değerleri; olası nedenler farklı gösterimler ve farklı ölçekler (metrik ve İngiliz birimleri).

Entegrasyon tekrar (duplication) doğurabilir. Kolon düzeyinde: aynı boy bilgisi bir veritabanında metre, diğerinde santimetre ya da feet olarak tutulmuş ve fark edilmeden iki ayrı kolon olarak gelmiş olabilir. Satır düzeyinde: aynı kişi bir kaynakta William Clinton, diğerinde Bill Clinton diye iki ayrı satır olabilir.

**Soru:** Farklı adlandırılmış, belki birimleri de farklı iki kolonun aslında aynı olduğu otomatik olarak nasıl test edilir? **Cevap:** Bir öğrenci, aralarında hiç şaşmayan güçlü bir pozitif korelasyon varsa bunun anlaşılabileceğini söyledi. Hoca doğruladı: saçılım grafiğinde noktalar tam örtüşür ya da korelasyon 1'e çok yakın çıkar. Birinin feet, diğerinin metre olması korelasyonu değiştirmez, çünkü korelasyon birime bağlı değildir.

Satır düzeyinde tekrarlar için satırlar arasındaki vektörel benzerliğe bakılabilir; bütün attribute'ları birebir aynı olan satırlar yanlışlıkla iki kez girilmiş olabilir. Metinsel benzerlik söz konusuysa adlandırılmış varlık tanıma (named entity recognition) gibi yöntemlerle isim benzerlikleri ölçülebilir. Hocaya göre tekrarlar çoğunlukla kolon düzeyinde, birçok kaynaktan veri çekilirken kolonların farklı adlandırılmasından doğar.

## 12. Veri dönüşümü: normalizasyon

Veri madenciliği ve makine öğrenmesi modelleri temelde matematiksel fonksiyonlardır. Feature'lar arasında ölçek farkı olunca fonksiyonun çıktısı yanıltıcı olabilir.

### 12.1 Ölçek farkının etkisi

Hoca yaş, medeni durum (evli 1, bekâr 0) ve maaş kolonları olan bir tablo örneği verdi: yaşlar 19, 20, 40 gibi; maaşlar 5.000 TL, 3.000 TL ve 50.000 TL gibi. Nesneler arasındaki benzerlik Öklid uzaklığıyla hesaplansın:

$$d_1 = \sqrt{(19-20)^2 + (\text{medeni durum farkı})^2 + (5000-3000)^2}$$

İkinci karşılaştırmada maaş farkı $5000 - 50000$, yani 45.000'dir. Yaş ve medeni durum farkları birkaç birimken maaş farkının karesi devasa bir sayıdır. <!-- BELİRSİZ: tahtadaki tablonun tam değerleri karede yok; altyazıda yaş ve medeni durum farkları tutarsız. -->

**Soru:** Bu uzaklıklar hesaplanırken yanıltıcı bir şey çıkar mı? **Cevap:** Bir öğrenci maaşın uzaklığı domine edeceğini söyledi. Hoca doğruladı: diğer feature'ların hiçbir etkisi kalmaz; bir değişken yalnız ölçeği yüzünden baskın hale gelir.

> **Hocanın vurgusu:** Ölçek kaynaklı baskınlık yapay sinir ağları, SVM, k-NN fark etmeksizin bütün modeller için risktir. Bu yüzden modellemeden önce dönüşüm (normalizasyon ya da standardizasyon) yapılmalıdır.

Normalizasyonda bütün değişkenler aynı ölçeğe dökülür: örneğin 0-150 arasındaki yaş ve 0-1.000.000 arasındaki maaş 0-1 aralığına izdüşürülür. Böylece her değişkenin katkısı benzer olur.

### 12.2 Min-max normalizasyonu

Slayttaki formül (ekrandan, 01:55:00), $[new\_min_A, new\_max_A]$ aralığına:

$$v' = \frac{v - min_A}{max_A - min_A}\,(new\_max_A - new\_min_A) + new\_min_A$$

Sondaki $+\,new\_min_A$ terimi yeni aralığın sıfırdan başlamak zorunda olmamasındandır; 1-2 ya da 5-100 aralığına da sıkıştırılabilir.

Örnek (ekrandan, 01:55:00): gelir aralığı 12.000-98.000 dolar, [0,1] aralığına normalize ediliyor. 73.000 dolar:

$$v' = \frac{73.000 - 12.000}{98.000 - 12.000}(1{,}0 - 0) + 0 = \frac{61.000}{86.000} = 0{,}709$$

Yeni aralık 0-1 olduğu için çarpan 1, ek terim 0'dır.

**Soru:** 0-1 arasına normalize etmekle 0-1000 arasına etmek arasında fark var mı, daha hassas olur mu? **Cevap:** Büyük bir etkisi olmaz; önemli olan ölçeğin tutarlı olmasıdır. Ama küçük aralıklar daha uygundur: büyük aralıkta küçük sayılar da büyür, hesaplamada kaymalar ve hassasiyet kaybı olabilir. Genel yaklaşım 0-1 aralığı ya da z-score standardizasyonudur.

### 12.3 Z-score normalizasyonu (standardizasyon)

Slayttaki formül (ekrandan, 01:55:00), $\mu$ ortalama ve $\sigma$ standart sapma olmak üzere:

$$v' = \frac{v - \mu_A}{\sigma_A}$$

Z-score bir değerin ortalamadan kaç standart sapma uzakta olduğunu gösterir. Hocaya göre değerler pratikte yaklaşık −4 ile +4 arasında kalır; negatif olması sorun değildir.

Örnek (ekrandan, 01:55:00): $\mu = 54.000$, $\sigma = 16.000$ için

$$v' = \frac{73.000 - 54.000}{16.000} = \frac{19.000}{16.000} = 1{,}188$$

Yani 73.000 alan kişi ortalamanın bir standart sapmadan biraz fazla üzerindedir.

> **Ders sonrası not:** Slaytta 1,188 yazıyor; tam değer $19.000/16.000 = 1{,}1875$'tir, slayttaki değer yuvarlanmış halidir.

### 12.4 Ondalık ölçekleme

Slaytta üçüncü yöntem olarak decimal scaling verildi (ekrandan, 01:55:00):

$$v' = \frac{v}{10^j}$$

Burada $j$, $\max(|v'|) < 1$ olmasını sağlayan en küçük tam sayıdır. Hoca en sık kullanılanların min-max ve z-score olduğunu belirtti. İkisi arasında performans açısından genellikle büyük fark görülmez.

### 12.5 Min-max ile z-score arasındaki sezgisel fark

**Soru:** Bir öğrenci, teknik olarak ne yaptıklarını anladığını ama min-max ile z-score arasında sezgisel bir fark olup olmadığını, birinde neyin kaybedildiğini sordu. **Cevap:** Hoca tahtada bir yaş kolonu (19, 28, 32, 50, ...) ile açıkladı (ekrandan, 02:10:00). Verinin normal dağıldığı varsayılır; ortalama $\bar{x} = 42$, standart sapma $\sigma = 8$ olsun. Sağa doğru 42 + 8 = 50, 58, 66; sola doğru 34, 26, 18 değerleri sırasıyla +1, +2, +3 ve −1, −2, −3 standart sapmaya karşılık gelir. Böylece 34 yerine −1, 26 yerine −2, 18 yerine −3 yazılır; ölçek küçülmüş olur.

Min-max doğrusal bir dönüşümdür: değerin minimumdan farkını aralığın genişliğine oranlar. Z-score ise verinin normal dağıldığını varsayar; veri normal dağılmıyorsa, özellikle satır sayısı azsa, ortalama ve standart sapmaya dayalı dönüşüm tam doğru olmayabilir. Satır sayısı arttıkça dağılım normale yaklaşır. Hocaya göre sonuçta küçük nüanslar çıkabilir ama sonucu ciddi biçimde değiştirmez; iki yöntem denenip performansa bakılabilir.

> **Ders sonrası not:** Hoca konuşurken "60" ve "20" de dedi; tahtadaki ve hesaptaki doğru değerler 58 ve 26'dır ($42 \pm 2\cdot 8$).

## 13. Veri azaltma ve ayrıklaştırma

### 13.1 Veri azaltma

Veri azaltma (feature selection) bir sonraki derste ayrıntılı işlenecek. Bu derste yalnız başlıklar sayıldı: veri küpü toplaması (data cube aggregation), boyut azaltma (dimensionality reduction), veri sıkıştırma (data compression) ve numerosity reduction. Hoca feature selection'ın veri ön işlemenin en önemli parçalarından biri olduğunu belirtti.

### 13.2 Ayrıklaştırma (discretization)

Ayrıklaştırma, sürekli sayısal değerleri aralıklara, yani kategorilere çevirmektir. Tahtadaki örnek (ekrandan, 02:05:00): yaş değerleri 0, 1, 2, 18, 29, ..., 65 gibi gider. Her değeri tek tek tutmak yerine üç kategori tanımlanır:

| Aralık | Kategori |
|---|---|
| $[0-18)$ | çocuk |
| $[18-55]$ | genç |
| $55$ üstü | yaşlı |

Kategori sayısı artırılabilir.

### 13.3 Label encoding ve ikili kodlama

İstatistiksel modeller matematiksel fonksiyon olduğu için kategorik değerlerle doğrudan çalışamaz; kategoriler sayıya çevrilmelidir. Label encoding'de kategorilere sayısal indeks verilir (ekrandan, 02:05:00):

| Kategori | Kod |
|---|---|
| çocuk | 0 |
| genç | 1 |
| yaşlı | 2 |

Diğer yol kategorileri ayrı feature (sütun) olarak eklemektir. Çocuk C, genç G, yaşlı Y sütunlarıyla ikili kodlama (ekrandan, 02:05:00):

| Kategori | C | G | Y |
|---|---|---|---|
| çocuk | 1 | 0 | 0 |
| genç | 0 | 1 | 0 |
| yaşlı | 0 | 0 | 1 |

Hoca üç sütuna gerçekten gerek olup olmadığını sordu. Y sütunu silinirse çocuk (1, 0), genç (0, 1) ve yaşlı (0, 0) ile gösterilir; ikisi de 0 olan satır yaşlıdır. Yani $k$ kategori için $k-1$ ikili değişken yeterlidir.

**Soru:** 5 kategori olsaydı kaç değişkene ihtiyaç olurdu? **Cevap:** 4.

Özetle ayrıklaştırma sayıları birleştirip kategoriye çevirmek, label encoding ise kategorik değerleri matematiksel işlemlerde kullanabilmek için sayısal indekse dönüştürmektir; ikisi de ön işlemenin parçasıdır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:23:07): Ortalama (mean) hangi durumlarda yanıltıcı olabilir?

> **Çözüm:** Veride aykırı değerler varsa ortalama onlara doğru kayar (birkaç basketbolcu sınıfın boy ortalamasını yükseltir). Veri iki uçta yığılmışsa ortalama, çevresinde hiç gözlem olmayan bir noktaya düşebilir. Bu durumlarda medyan daha dirençli bir ölçüdür.

**Soru 2** (derste sözlü, 00:30:16): Yaklaşık 20 milyon kişilik bir şehirde herkesin boyunu ölçmek mümkün müdür? Değilse ortalama boy nasıl tahmin edilir ve örneklem hangi şartları sağlamalıdır?

> **Çözüm:** Mümkün değildir (süre, sürekli değişen nüfus). Yeterince büyük, rastgele ve bağımsız seçilmiş bir örneklem alınır. Bu şartlarla örneklem varyansı ve standart sapması popülasyonunkine yakın olur; örnek sayısı arttıkça merkezi limit teoremine göre yakınsama güçlenir.

**Soru 3** (derste sözlü, 00:46:00): Sınıfın boy ortalaması 165, standart sapması 10 ise ve dağılım normalse, rastgele seçilen bir kişinin boyu hangi aralıkta %68 ve %95 olasılıkla bulunur?

> **Çözüm:** ±1σ: $165 \pm 10$ → 155-175 (yaklaşık %68). ±2σ: $165 \pm 20$ → 145-185 (yaklaşık %95). Bu aralığın dışı %5'in altında olasılıklıdır ve aykırı sayılabilir.

**Soru 4** (derste sözlü, 00:42:45): Hedef değişkenle çok yüksek (birebir) korelasyonu olan bir feature kullanmak doğru mudur?

> **Çözüm:** Değildir. Bu, hedefin kendisini girdi olarak vermek demektir (data leakage). Model yeni bir şey öğrenmez, gerçek hayatta bu feature tahmin anında mevcut olmaz.

**Soru 5** (derste sözlü, 01:04:35): Eğitim düzeyi ilkokul 1, ortaokul 2, lise 3, üniversite 4, yüksek lisans 5 diye kodlanmışsa üniversite ile ortaokul arasındaki ordinal benzerlik nedir?

> **Çözüm:** $s = 1 - \frac{|4-2|}{5-1} = 1 - 0{,}5 = 0{,}5$.

**Soru 6** (ekrandan, 01:10:00): $p_1(x_1,y_1)$, $p_2(x_2,y_2)$, $p_3(x_3,y_3)$ noktaları verildiğinde $p_1$, $p_2$'ye mi $p_3$'e mi daha çok benzer? Bunu sayısal olarak nasıl buluruz?

> **Çözüm:** $d_1 = \sqrt{(x_1-x_2)^2+(y_1-y_2)^2}$ ve $d_2 = \sqrt{(x_1-x_3)^2+(y_1-y_3)^2}$ hesaplanır. Benzerlik uzaklıkla ters orantılıdır ($sim = 1/d$); çizimde $d_1 < d_2$ olduğundan $p_1$, $p_2$'ye daha çok benzer.

**Soru 7** (ekrandan, 01:20:00 ve 01:25:00): $P_1 = 100000$, $P_2 = 000001$, $P_3 = 111110$, $P_4 = 011111$ için $P_1$-$P_2$ ve $P_3$-$P_4$ çiftlerinin Öklid uzaklıklarını ve kosinüs benzerliklerini hesaplayın. Hangi ölçü sezgiye uygundur?

> **Çözüm:** Öklid: iki çift için de $\sqrt{1^2+1^2} = \sqrt{2} \approx 1{,}414$. Kosinüs: $\cos(P_1,P_2) = 0/(1\cdot1) = 0$; $\cos(P_3,P_4) = 4/(\sqrt5\cdot\sqrt5) = 0{,}8$. Kosinüs sezgiye uygundur: ilk çiftin hiç ortak 1'i yok, ikinci çiftin dört ortak 1'i var. (Python ile doğrulandı.)

**Soru 8** (derste sözlü, 01:15:47): 10 uzunluğunda iki ikili vektörde 7 konumda ikisi de 0, hiçbir konumda ikisi de 1 ise Simple Matching ve Jaccard benzerlikleri nedir?

> **Çözüm:** SMC $= (0 + 7)/10 = 0{,}7$. Jaccard $= 0/(10-7) = 0$.

**Soru 9** (derste sözlü, 01:47:34): Farklı adlandırılmış (ve belki farklı birimlerle tutulmuş) iki kolonun aslında aynı bilgiyi taşıdığı otomatik olarak nasıl tespit edilir?

> **Çözüm:** Korelasyonlarına bakılır; aynı bilgiyse korelasyon 1'e çok yakın çıkar ve birim farkı korelasyonu değiştirmez. Saçılım grafiğinde de noktalar tam bir doğru üzerinde örtüşür.

**Soru 10** (derste sözlü, 01:51:08): Yaş, medeni durum ve maaş (5.000, 3.000, 50.000 TL gibi) kolonları olan bir tabloda nesneler arası Öklid uzaklığı normalizasyon yapılmadan hesaplanırsa ne olur?

> **Çözüm:** Maaş farkları (örneğin 45.000) karesi alınınca yaş ve medeni durum farklarını tamamen ezer; uzaklık yalnız maaşa göre belirlenir. Çözüm min-max ya da z-score ile bütün kolonları aynı ölçeğe getirmektir.

**Soru 11** (ekrandan, 01:55:00): Gelir aralığı 12.000-98.000 dolar ise 73.000 dolar [0,1] aralığına min-max ile neye dönüşür? $\mu = 54.000$, $\sigma = 16.000$ ise z-score değeri nedir?

> **Çözüm:** Min-max: $\frac{73.000-12.000}{98.000-12.000} = \frac{61.000}{86.000} \approx 0{,}709$. Z-score: $\frac{73.000-54.000}{16.000} = 1{,}1875 \approx 1{,}188$. (Python ile doğrulandı.)

**Soru 12** (ekrandan, 02:10:00): Yaş kolonunun ortalaması 42, standart sapması 8 ise 50, 58, 66, 34, 26 ve 18 yaşlarının z-score değerleri nedir?

> **Çözüm:** $(50-42)/8 = 1$, $(58-42)/8 = 2$, $(66-42)/8 = 3$, $(34-42)/8 = -1$, $(26-42)/8 = -2$, $(18-42)/8 = -3$.

**Soru 13** (derste sözlü, 02:05:54): 3 kategorili bir değişkeni ikili (binary) kodlamak için kaç sütun yeterlidir? 5 kategori olsaydı?

> **Çözüm:** 3 kategori için 2 sütun; 5 kategori için 4 sütun. Genel olarak $k$ kategori için $k-1$ sütun yeterlidir, çünkü bütün sütunları 0 olan satır kalan kategoriyi gösterir.

## Dersin Toparlaması

Bu derste veri ön işlemenin neden modellemeden daha belirleyici olduğu ve hangi aşamalardan oluştuğu ele alındı. Gerçek dünya verisinin eksik, gürültülü, tutarsız ve tekrarlı olabileceği gösterildi. Gerçek ama nadir olan aykırı değerlerle mümkün olmayan hatalı değerlerin ayrılması gerektiği vurgulandı. Veriyi tanımak için merkezi eğilim ölçüleri (ortalama, medyan, mod), çarpıklık, boxplot ve IQR, örneklem ve popülasyon varyansı, normal dağılımın %68-95-99,7 kuralı ve korelasyon işlendi. Korelasyonun hem işe yaramayan feature'ları hem de veri sızıntısını bulmadaki rolü tartışıldı. Ardından attribute türüne göre benzerlik, Öklid ve Minkowski uzaklıkları, metrik özellikleri, Simple Matching, Jaccard ve kosinüs benzerliği anlatıldı; Öklid uzaklığının ikili vektörlerde yanıltıcı olduğu bir örnekle gösterildi.

Dersin ikinci yarısında eksik değer doldurma yöntemleri (silme, sabit, ortalama, sınıf ortalaması/medyanı, Bayes ya da karar ağacıyla tahmin), gürültü için binning, regresyon ve kümeleme, veri entegrasyonundaki şema ve varlık tanıma sorunları, ölçek farkının uzaklığa etkisi ve buna çözüm olarak min-max, z-score ve ondalık ölçekleme işlendi. Son olarak ayrıklaştırma, label encoding ve $k-1$ sütunlu ikili kodlama gösterildi. Veri azaltma ve feature selection bir sonraki derste ayrıntılı ele alınacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
