# Ders 2 Genişletilmiş Notu: Evrişimli Sinir Ağları, Transfer Öğrenme ve PyTorch Autograd

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Standart Sinir Ağlarından Evrişim Katmanına
- 2. Evrişim Katmanının Formülü ve Kanallar
- 3. Evrişimli Ağların Temel Fikirleri ve Tarihçesi
- 4. Havuzlama Katmanı
- 5. Filtre Cevabının Yorumu: Ağ Neyi Öğrenir?
- 6. Alıcı Alan ve Adım (Stride)
- 7. Yerel Kontrast Normalizasyonu
- 8. Tipik Bir Evrişim Aşaması ve İmge Boyutu
- 9. Klasik Bilgisayarla Görmeyle Karşılaştırma
- 10. Evrişimli Ağların Eğitimi
- 11. Sınıflandırma İçin Örnek Mimari ve Maliyeti
- 12. İşlem Gücü Sorunu ve Transfer Öğrenme
- 13. Eğitim Püf Noktaları: Momentum, Veri Artırma, Weight Decay
- 14. PyTorch ve Otomatik Türev (Autograd)
- 15. Colab'de Canlı Deneme: Gradyanla Bir Adım
- Örnek Sorular
- Dersin Toparlaması

## 1. Standart Sinir Ağlarından Evrişim Katmanına

Bir önceki derste standart (tam bağlantılı) sinir ağları işlenmişti. Bu derste evrişimli sinir ağlarına (convolutional neural networks, CNN) geçildi. Çıkış noktası, standart ağların imgelere uygulanınca karşılaştığı parametre patlamasıdır.

200x200'lük bir imgeyi düşünelim. Her piksel bir giriş olduğundan 40.000 giriş vardır. Gizli katmanda da 40.000 birim olursa ve her birim her piksele bağlanırsa bağlantı sayısı:

$$40.000 \times 40.000 = 1{,}6 \times 10^9$$

olur. Hoca bunu slayttaki ifadeyle "yaklaşık 2 milyar parametre" diye aktardı. Bu kadar parametrenin hem saklanması hem de eğitilmesi çok zordur.

Bunun için önce **yerel bağlantılı katman** (locally connected layer) fikri geliştirildi. Her gizli birim imgenin yalnız belirli bir bölgesine bağlanır. Bu, parametre sayısını bir miktar azaltır. Sonraki adım **evrişim katmanıdır** (convolutional layer). Burada tek bir filtre tüm imgede dolaştırılır ve yalnız filtrenin katsayıları öğrenilir (ekrandan, 00:15:00). Slaytta sol tarafta bir giriş ızgarası, üzerinde kırmızı çerçeveli küçük bir pencere ve bu pencerenin çıkış ızgarasındaki tek bir hücreye bağlandığı görülür.

Hoca bu işlemin, dersin ilk bölümlerinde öğrenilen konvolüsyon (filtreleme) işleminin aynısı olduğunu vurguladı. Bir filtre imgeyle konvolüsyona sokulur ve bir çıktı imgesi elde edilir. Slayttaki örnek filtre Sobel'e benzeyen bir türev filtresidir: bir tarafı −1'lerden, diğer tarafı +1'lerden oluşur. Hoca, Sobel'de orta satırın 2 olması gerektiği için ona tam olarak Sobel demedi. Bu filtreyle filtrelenen imgede kenarlar belirginleşir.

> **Hocanın vurgusu:** Evrişim katmanında öğrenilen ağırlıklar filtrelerin kendisidir. Hoca, öğrencilerin bu noktayı ilk başta anlamakta zorlandığını söyledi. Tek bir filtre değil, birçok filtre öğrenilir.

Parametre hesabı slayttan şöyle aktarıldı: 200x200'lük imgede 10x10 boyutunda 100 filtre kullanılırsa her filtrenin 100, toplamda $100 \times 100 = 10.000$ parametresi olur. Bu sayı imge boyutundan bağımsızdır; yalnız filtre sayısına ve filtre büyüklüğüne bağlıdır.

## 2. Evrişim Katmanının Formülü ve Kanallar

Slayttaki formül (ekrandan, 00:20:00):

$$h_j^n = \max\left(0, \sum_{k=1}^{K} h_k^{n-1} * w_{kj}^n\right)$$

- $h_k^{n-1}$: $(n-1)$. katmanın $k$. kanalı, yani **giriş öznitelik haritası** (input feature map).
- $w_{kj}^n$: $k$. giriş kanalından $j$. çıkış kanalına giden **çekirdek** (kernel, filtre).
- $h_j^n$: $n$. katmanın $j$. kanalı, yani **çıkış öznitelik haritası** (output feature map).
- $*$: konvolüsyon.

İlk katmanda girişe doğrudan imge denir. Sonraki katmanlarda ise önceki katmanların çıktıları yeniden filtrelendiği için girişe "öznitelik haritası" denir. Bu jargonun nedeni katman katman filtrelemenin devam etmesidir.

İşlemin kendisi bilinen konvolüsyondur. Çekirdeğin her katsayısı, altına düşen piksel değeriyle çarpılır. Bu çarpımlar toplanır ve sonuç çıktı imgesinde karşılık gelen konuma yazılır. Tek fark, sonucun doğrudan yazılmayıp önce bir doğrusalsızlıktan geçirilmesidir. Formüldeki $\max(0, \cdot)$ önceki derste görülen ReLU fonksiyonudur. Yani önce konvolüsyon, sonra doğrusalsızlık uygulanır ve çıkış öznitelik haritası elde edilir.

Filtrenin boyutu giriş katmanındaki kanal sayısına bağlıdır. Hoca kanalları "sayfa" diye düşünmeyi önerdi. Slayttaki örnekte girişte $h_1^{n-1}, h_2^{n-1}, h_3^{n-1}$ olmak üzere üç kanal vardır. Bu, kırmızı, yeşil ve mavi kanallı bir RGB imge olabilir. Her filtre üç kanalın hepsine bakar ve çıkışta yeni bir kanal üretir. Çıkışta $h_1^n$ ve $h_2^n$ olmak üzere iki harita görüldüğü için bu örnekte iki filtre kullanılmıştır.

## 3. Evrişimli Ağların Temel Fikirleri ve Tarihçesi

Hoca slayttaki "temel fikirler" kısmını şöyle özetledi. Standart bir sinir ağı imgelere uygulandığında karmaşıklık giriş büyüklüğüyle kuadratik artar. Slaytta ayrıca standart ağın "stationarity"den yararlanamadığı yazıyordu. Hoca bu terimden emin olmadığını, bilginin yerelliğinden yararlanamamak anlamına gelebileceğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Bu bağlamda "durağanlık" (stationarity), imgenin istatistiklerinin konumdan konuma büyük ölçüde aynı kalması demektir. Bir kenar ya da doku deseni imgenin solunda nasıl görünüyorsa sağında da öyle görünür. Bu yüzden bir yerde işe yarayan filtre her yerde işe yarar. Ağırlık paylaşımının gerekçesi budur.

Evrişim katmanı bu soruna iki çözüm getirir:

- Her gizli birimi girişin yalnız belirli bir bölgesine bağlar (yerel bağlantı).
- Ağırlıkları paylaşır. Filtre tüm imgede gezdiği için aynı katsayılar her konumda kullanılır.

Bu tür katmanlara evrişim katmanı, bu katmanlardan oluşan ağlara evrişimli ağ denir. Hoca fikrin eski olduğunu, 1998'de Yann LeCun ve arkadaşları tarafından ortaya atıldığını söyledi. O dönemde bugünkü kadar başarılı değildi. Verinin ve işlem gücünün artmasıyla, daha çok veriyle ve daha uzun eğitildiğinde birden çok iyi sonuçlar vermeye başladı.

> **Ders sonrası not:** Hoca bu sıçramanın "2006'larda" olduğunu söyledi. Evrişimli ağların büyük çıkışı genelde 2012'deki ImageNet yarışması ve Krizhevsky ve arkadaşlarının ağıyla anılır (bu derste de bu makalenin mimarisi incelendi). 2006 yılı büyük olasılıkla derin ağların katman katman ön eğitimiyle ilgili çalışmalarla ilişkilendirilir.

## 4. Havuzlama Katmanı

### 4.1 Neden havuzlama?

Slaytta şöyle bir senaryo verilir (ekrandan, 00:25:00): Filtrenin, eğitim boyunca dönüşe dönüşe bir "göz bulucuya" dönüştüğünü varsayalım. Soru şudur: Bu tespiti gözün tam konumuna karşı nasıl gürbüz (robust) yaparız?

Hoca daha önce konuşulan nedenleri hatırlattı. İmgeler gürültülüdür ve nesnelerin yeri kesin değildir. Analogdan dijitale dönüşüm, bakış açısı ve ışığın farklı yönlerden gelmesi gibi çekim koşulları konumu bozar. Ayrıca filtreler katman katman çalıştığı için bu sırada nesnelerin yerleri de kayabilir. İstenen, bulunan özniteliklerin biraz gürbüz olmasıdır: göz şurada da olsa, biraz ötede de olsa ağ cevap vermelidir.

Slayttaki cevap (ekrandan, 00:35:00): Farklı konumlardaki filtre cevaplarını "havuzlayarak" (örneğin maksimumlarını alarak) özniteliklerin tam uzamsal konumuna karşı gürbüzlük kazanılır. Örnekte filtre 3x3 düzende 9 konumda cevap vermiştir. Göz filtresi bu konumların birkaçında yüksek değer döndürebilir; yani filtre "göz burada da olabilir, şurada da olabilir" der. **Max pooling** bu dokuz cevabın en büyüğünü alır, diğerlerini atar. Böylece özniteliğin yeri için bir gürbüzlük oluşur.

### 4.2 Havuzlama türleri

Slayttaki dört tür (ekrandan, 00:30:00):

**Max pooling:**

$$h_j^n(x,y) = \max_{\bar{x} \in N(x),\, \bar{y} \in N(y)} h_j^{n-1}(\bar{x}, \bar{y})$$

$n$. katmanda $(x,y)$ konumundaki değeri bulmak için $(n-1)$. katmanda $(x,y)$'nin komşuluğuna ($\bar{x}$, $x$'in; $\bar{y}$, $y$'nin komşuluğunda) bakılır ve oradaki en büyük değer yazılır. Alt indis $j$ kanalı, üst indis $n$ katmanı gösterir. Havuzlama her kanalda ayrı yapılır.

**Average pooling:**

$$h_j^n(x,y) = \frac{1}{K} \sum_{\bar{x} \in N(x),\, \bar{y} \in N(y)} h_j^{n-1}(\bar{x}, \bar{y})$$

Komşuluktaki değerler toplanır ve eleman sayısına ($K$) bölünür; yani komşuluğun ortalaması alınır.

**L2 pooling:**

$$h_j^n(x,y) = \sqrt{\sum_{\bar{x} \in N(x),\, \bar{y} \in N(y)} h_j^{n-1}(\bar{x}, \bar{y})^2}$$

Komşuluktaki değerlerin kareleri toplanır ve karekökü alınır. Hoca bunu, değerlerden oluşan vektörün merkeze (orijine) uzaklığını bulmaya benzetti.

**L2 pooling over features:**

$$h_j^n(x,y) = \sqrt{\sum_{k \in N(j)} h_k^{n-1}(x,y)^2}$$

Bu sefer komşuluk uzayda değil, kanallar üzerindedir. Aynı $(x,y)$ konumunda $j$ kanalının komşu kanallarındaki değerlerin kareleri toplanır ve karekökü alınır. Hoca, bu slaytta "kanal" ile "öznitelik" (feature) kelimelerinin aynı anlamda kullanıldığını belirtti.

Hoca pratikte en çok max pooling'in kullanıldığını gördüğünü söyledi.

## 5. Filtre Cevabının Yorumu: Ağ Neyi Öğrenir?

Hoca bu bölümün evrişimli ağların ne yaptığını anlamak için çok önemli olduğunu, geçmiş yıllarda öğrenciler sorduğu için tekrar anlattığını söyledi.

Max pooling ile bir katmandan diğerine geçerken filtreye en çok cevap veren pikseller seçilir. Filtreye en çok cevabı, filtreye en çok benzeyen imge bölgesi verir. Bunu bir örnekle gösterdi (tahtaya çizim, ekrandan, 00:40:00).

**Örnek.** Filtre:

$$F = \begin{bmatrix} -1 & -1 & -1 \\ 0 & 0 & 0 \\ 1 & 1 & 1 \end{bmatrix}$$

- **Aynı desen:** İmge yaması da $F$ ile aynıysa eksiler eksilerle, artılar artılarla çarpılır ve hepsi pozitif olur. Cevap: $3 \cdot (-1)(-1) + 3 \cdot 0 + 3 \cdot (1)(1) = 6$.
- **Ters desen:** Yamanın üstü +1, altı −1 ise her çarpım −1 olur. Cevap: $-6$.
- **Düz bölge:** Yamanın hepsi 1 ise $(-3) + 0 + 3 = 0$.

Bu değerler python ile kontrol edildi.

Burada şöyle bir itiraz gelebilir: Yamadaki değerler +100 ve −100 olsa cevap ±600 olur, yani cevap parlaklığa bağlıdır. Hoca bunu şimdilik göz ardı etmeyi, değerlerin aynı ölçekte (örneğin 0-1 arasında) olduğunu varsaymayı önerdi. Bu durumda en büyük cevabı, filtrenin tam aynısı olan imge bölgesi verir. Ölçek sorununa daha sonra (Bölüm 7) dönüldü.

Filtreler de eğitilir. Ağ bir çıktı verir (örneğin bir sınıflandırma), bu çıktıyla geri yayılım yapılır ve filtreler güncellenir. Dolayısıyla filtreler zamanla sınıflandırma için önemli olan desenlere benzemeye başlar. Örneğin alt katmanlarda çizgiler önemliyse filtreler çizgi bulucu filtrelere dönüşür. Daha üst katmanlarda yuvarlaklar gibi daha karmaşık şekiller önem kazanabilir.

## 6. Alıcı Alan ve Adım (Stride)

Slaytta iki katmanlı bir yapı vardır: $(n-1)$. katmanda üç kanallı bir giriş, ardından bir evrişim katmanı ve bir havuzlama katmanı. Soru şudur: Havuzlama çıkışındaki bir nokta, girişte ne kadarlık bir alandan elde edilir? Bu alana **alıcı alan** (receptive field) denir.

Önce **stride** kavramı tanımlandı. Şimdiye kadar konvolüsyonda filtre her adımda bir sütun (ya da bir satır) kaydırıldı. Ama bu zorunlu değildir; filtre iki sütun birden kaydırılırsa stride 2 olur. Stride bir tür adım uzunluğudur. Slaytta stride 1 alınmıştır.

Evrişim filtreleri $K \times K$, havuzlama pencereleri $P \times P$ ise havuzlama çıkışındaki bir piksel girişte

$$(P + K - 1) \times (P + K - 1)$$

boyutunda bir alandan gelir. <!-- BELİRSİZ: Bu slaydın karesi yok; formül ve örnek altyazıdaki anlatımdan alındı. -->

**Örnek.** Filtre 10x10 ($K = 10$), havuzlama 2x2 ($P = 2$) ise:

- $P + K = 12$,
- $12 - 1 = 11$,
- alıcı alan $11 \times 11$.

## 7. Yerel Kontrast Normalizasyonu

Bölüm 5'te ertelenen ölçek sorununa dönüldü. İmgede parlaklık çok fazlaysa filtre cevabı da büyük olur. Örneğin yama $+1, +1, +1 / 0, 0, 0 / -1, -1, -1$ yerine $+100, +100, +100 / 0, 0, 0 / -100, -100, -100$ olursa $F$ filtresiyle cevap −6 yerine −600 çıkar. Nesne arandığı için cevabın parlaklığa bağımlılığından kurtulmak istenir. Bunun için **yerel kontrast normalizasyonu** (Local Contrast Normalization, LCN) kullanılır.

Slayttaki formül (ekrandan, 00:50:00):

$$h^{i+1}(x,y) = \frac{h^i(x,y) - m^i(N(x,y))}{\sigma^i(N(x,y))}$$

Bir önceki katmanda $(x,y)$'nin komşuluğu $N(x,y)$ alınır. Bu komşuluktaki değerlerin ortalaması ($m$) pikselden çıkarılır ve sonuç komşuluğun standart sapmasına ($\sigma$) bölünür. Böylece yeni katmandaki değer, pikselin yerel komşuluğuna göre normalize edilmiş olur. İmgedeki kontrast standartlaşır, değerlerin büyüklüğü azalır.

Hoca burada değerlerin kesin olarak 0-1 (ya da −1 ile 1) arasına gelip gelmediğini sorguladı. Standart sapmanın tanımı üzerinden düşündü ve kesin olarak bu aralığa indiğini sanmadığını, ama değerlerin küçüldüğünü düşündüğünü söyledi.

> **Ders sonrası not:** Hoca düşünürken "standart sapma varyansın karesi" dedi; doğrusu standart sapmanın varyansın **karekökü** olmasıdır. Hemen ardından söylediği $\sqrt{E[(x-\mu)^2]}$ ifadesi doğrudur. Değer aralığı sorusuna gelince: bu dönüşüm bir z-skoru (standartlaştırma) işlemidir. Sonuç komşulukta ortalaması 0, standart sapması 1 olan değerler verir, ama değerleri $[-1, 1]$ aralığında sınırlamaz. Hocanın sezgisi doğrudur.

Slayttaki diğer notlar (ekrandan, 00:50:00):

- LCN kanallar (öznitelikler) üzerinden ve üst katmanlarda da yapılır.
- Etkileri: değişmezliği (invariance) iyileştirir, optimizasyonu iyileştirir, seyrekliği (sparsity) artırır.
- Hesap maliyeti evrişim katmanına göre ihmal edilebilir.

Bu yüzden slayt LCN'yi tavsiye eder.

## 8. Tipik Bir Evrişim Aşaması ve İmge Boyutu

### 8.1 Aşamanın bileşenleri

Bir evrişim aşaması (stage) üç adımdan oluşur (ekrandan, 00:55:00):

```text
Konvolüsyon  ->  LCN  ->  Havuzlama
```

Slayttaki örnekte bir giriş imgesi (bir köpek resmi) bir **filtre bankasına** (filter bank) sokulur. Filtre bankası, bir filtre listesi diye düşünülebilir. Her filtre yeni bir kanal, yani yeni bir öznitelik verir. Örnekte bir imgeden 8 öznitelik haritası çıkarılmıştır. Sonra "Rectification + Contrast Normalization" adımında her harita kontrast normalizasyonundan geçirilir; hâlâ 8 harita vardır. Son olarak her birinde örneğin 2x2'lik pencerelerle max pooling yapılır. Hoca "rectification" kelimesinin anlamını bilmediğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Bu bağlamda "rectification" (doğrultma), negatif değerleri sıfırlayan ya da mutlak değerini alan bir doğrusalsızlıktır. ReLU, yani $\max(0, x)$, bir doğrultma fonksiyonudur. Bu yüzden slayttaki "Rectification" kutusu, evrişim formülündeki $\max(0, \cdot)$ adımına karşılık gelir.

### 8.2 İmge boyutu nasıl değişir?

Konvolüsyon, imgenin boyutunu filtre boyutuna bağlı olarak biraz küçültür. Kenarlarda filtrenin taşan kısmı için değer yoktur. Boyutun korunması istenirse imge filtrelemeden önce kenarlardan büyütülmelidir. Hoca burada buna gerek olmadığını söyledi: ağın sonunda istenen çıktı zaten girişten küçüktür. Probleme göre giriş imgesiyle öznitelik haritasının aynı boyutta olması şart değildir.

- **3x3 filtre:** Her eksende bir piksel alttan, bir piksel üstten (sağ ve solda da birer piksel) kaybedilir. Yani $y$'de 2, $x$'te 2 piksel azalır.
- **LCN:** Bir komşuluk tanımlandığı ve imgenin kenarlarında bu komşuluk tanımlanamadığı için boyut biraz azalabilir.
- **2x2 havuzlama:** Dört değerden biri seçildiği için her kenar yarıya iner.

Dolayısıyla her evrişim aşamasında imge boyutu yarıdan da biraz fazla küçülebilir.

## 9. Klasik Bilgisayarla Görmeyle Karşılaştırma

Tüm sistem şöyle görünür (ekrandan, 01:00:00):

```text
Giriş imgesi -> 1. aşama -> 2. aşama -> 3. aşama -> Tam bağlantılı katmanlar -> Sınıf etiketleri
```

Slayt bu yapının kavramsal olarak şu klasik zincirlere benzediğini söyler:

- SIFT → K-Means → Pyramid Pooling → SVM (Lazebnik ve ark., "Spatial Pyramid Matching", CVPR 2006)
- SIFT → Fisher Vector → Pooling → SVM (Sanchez ve ark., IJCV 2012)

Hoca bu benzerliği dersin birinci bölümündeki klasik bilgisayarla görme yöntemleri üzerinden açtı. Klasik yaklaşımda önce Harris ya da SIFT gibi detektörlerle önemli bölgeler bulunur. SIFT'te ölçek seçmek için imge Gauss ile filtrelenir. Belirli bir noktadan sonra imgede yeterince ayrıntı kalmayınca imge yarıya küçültülür ve bu tekrar edilir. Ölçek katmanları arasındaki farklardan öznitelikler elde edilir. Hoca bunu "Local Image Features" slaytlarındaki Harris detektörü ve ölçek piramidi slaydını tekrar açarak hatırlattı.

CNN'deki aşamalar bu yapıya çok benzer: filtreleme, ardından boyutun yarıya indiği yeni bir ölçek katmanı. Farklı olan şudur: SIFT'te kullanılan filtreleri (Gauss, Canny kenar bulucu gibi) bilim insanları düşünerek tasarlamıştır. CNN ise sınıflandırmayı yapabilmek için en başta hangi filtreyle filtrelemek gerektiğini, ölçek katmanlarını nasıl oluşturacağını, bir kenar bulucuya mı, bir daire bulucuya mı ya da üst katmanlarda başka bir şeye mi ihtiyaç olduğunu kendisi öğrenir.

> **Hocanın vurgusu:** CNN'in en özgün tarafı, klasik yöntemlerde insanların tasarladığı filtreleri ve ara temsilleri veriden kendisinin öğrenmesidir.

## 10. Evrişimli Ağların Eğitimi

Eğitim, önceki derste öğrenilen sinir ağı eğitiminden farklı değildir. Ağa bir imge verilir, ağ bir çıktı üretir. Örneğin önceki derste olduğu gibi 10 sınıflı bir sınıflandırmada 10 çıktı vardır. Arada katmanlar bulunur.

Önemli olan bu katmanların **türevlenebilir** (differentiable) olmasıdır. Katmanların türevi alınabiliyorsa standart geri yayılım (backpropagation) algoritması uygulanır. Yine bir hata tanımlanır ve hatayı en küçük yapan ağırlıklar bulunur. Adımlar:

- Bir mini-batch alınır. Örneğin 10.000 imgeden 1.000'i.
- İleri yayılım (forward propagation) yapılır, çıktılar hesaplanır.
- Geri yayılım yapılır, türevler elde edilir.
- Türevlerden yararlanarak parametreler güncellenir.

Mimari daha karmaşık olsa da algoritma aynı kalır.

Hoca slaytlarda 2012'deki ImageNet sonuçlarından söz edildiğini, ImageNet'in hâlâ kullanılan büyük bir veri seti olduğunu, ama başka veri setlerinin de oluşturulduğunu söyledi.

## 11. Sınıflandırma İçin Örnek Mimari ve Maliyeti

### 11.1 Katmanlar

Slayttaki mimari Krizhevsky ve arkadaşlarının "ImageNet Classification with Deep CNNs" (NIPS 2012) makalesinden alınmıştır (ekrandan, 01:05:00). Hoca mimarilerin çok değiştiğini, çok sayıda farklı mimari olduğunu, ama bu örneğin incelemeye değer olduğunu söyledi. Girişten çıkışa katmanlar:

| Aşama | Katmanlar |
|---|---|
| 1 | CONV → LOCAL CONTRAST NORM → MAX POOLING |
| 2 | CONV → LOCAL CONTRAST NORM → MAX POOLING |
| 3 | CONV → CONV (arka arkaya iki evrişim) |
| 4 | CONV → MAX POOLING (LCN yok) |
| Sınıflandırıcı | FULLY CONNECTED → FULLY CONNECTED → LINEAR → sınıf tahmini |

### 11.2 Tam bağlantılı ve doğrusal katman farkı

Tam bağlantılı (fully connected) katman, önceki derste görülen standart yapay sinir ağı katmanıdır. Konvolüsyon yoktur; her giriş her çıkışa bağlıdır. Bu katmanda doğrusalsızlık (ReLU, $\max(0, x)$) uygulanır. Doğrusal (linear) katmanda ise doğrusalsızlık yoktur. Hoca doğrusal katmanı bir doğrusal regresyon gibi düşünmeyi önerdi. Yani mimarinin sonu, iki standart sinir ağı katmanı ve bir doğrusal regresyon katmanı gibidir.

### 11.3 Parametre ve işlem sayıları

Slaytta her katman için parametre sayısı ve gereken işlem (flops) verilmiştir (ekrandan, 01:10:00):

| Katman (girişten çıkışa) | Parametre | Flops |
|---|---|---|
| CONV (1) | 35K | 105M |
| CONV (2) | 307K | 223M |
| CONV (3) | 884K | 149M |
| CONV (4) | 1.3M | 224M |
| CONV (5) | 442K | 74M |
| FULLY CONNECTED | 37M | 37M |
| FULLY CONNECTED | 16M | 16M |
| LINEAR | 4M | 4M |
| **Toplam** | **60M** | **832M** |

İlginç olan, parametrelerin büyük çoğunluğunun tam bağlantılı katmanlardan gelmesidir: 37M ilk tam bağlantılı katmandan, 16M ikincisinden, 4M doğrusal katmandan. Evrişim katmanlarındaki parametre sayısı bunlarla kıyaslandığında çok azdır.

İşlem yükünde durum terstir. Evrişim katmanları yüz milyonlarca flops gerektirir. Hoca bunun normal olduğunu, konvolüsyonun doğrudan çarpmaya göre daha pahalı bir işlem olduğunu söyledi. Zaman açısından en çok evrişim katmanları zaman alır. LCN ve max pooling'in maliyeti ihmal edilebilir.

> **Ders sonrası not:** Hoca toplam parametre sayısını "67 milyon" diye okudu; slaytta toplam 60M yazıyor. Tablodaki katman değerleri toplanınca da yaklaşık 60M çıkar (python ile kontrol edildi). Flops toplamı 832M'dir (hoca "830 milyon" dedi).

## 12. İşlem Gücü Sorunu ve Transfer Öğrenme

### 12.1 Donanım sorunu

Bu ağların eğitimi gerçekten vakit alır ve ciddi donanım gerektirir. Hoca, öğrencilerin genelde güçlü makinelere sahip olmadığını, çoğunun Google Colab gibi hizmetlerden yararlandığını söyledi. Colab bazen yerel makineden iyi, bazen kötüdür. Derin öğrenmede işlemci gücü ciddi bir sıkıntıdır. Bu mimariler veriye çok açtır: 60 milyon parametreyi eğitebilmek için çok miktarda veri gerekir.

Google gibi büyük firmalar milyonlarca video karesini alıp binlerce bilgisayarda haftalarca eğitim yapabilir. Hoca bu güce sahip kurumların dünyada belki yüz, en fazla bin civarında olduğunu tahmin etti (Google, Microsoft, Nvidia gibi). Geri kalanlar transfer öğrenme yapar.

### 12.2 Transfer öğrenme nedir?

Krizhevsky ve arkadaşları ya da Google gibi büyük kurumlar eğittikleri modelleri yayınlar. Modeli yayınlamak iki şey demektir:

- Modelin teorik yapısını, yani kaç katman olduğunu ve ne kullanıldığını açıklamak.
- Eğitilmiş ağırlıkları, yani her katmandaki eğitilmiş konvolüsyon filtrelerini vermek.

Bu şekilde yayınlanan modeller birçok sitede bulunur. Hoca örnek olarak **Hugging Face**'i verdi. Modellerin GitHub'ı gibi bir site haline geldiğini, büyük firmaların ve kişilerin buraya eğitilmiş modeller koyduğunu söyledi. **PyTorch** gibi sinir ağı frameworklerinin de bir **model zoo**'su (model hayvanat bahçesi) vardır; orada PyTorch ile eğitilmiş birçok hazır model bulunur. TensorFlow için de benzeri vardır. Ayrıca birçok araştırmacı, yayınının daha popüler olması için kodunu ve eğitilmiş modelini GitHub ya da Colab üzerinden paylaşır.

Bu modeller alındığında iki seçenek vardır:

- **Olduğu gibi kullanmak:** Örneğin kedi ile köpeği ayıran bir modele ihtiyaç varsa ve böyle bir model hazırsa, lisansı da uygunsa doğrudan kullanılır.
- **Transfer öğrenme:** Doğrudan kullanılabilecek bir model yoksa yayınlanan model kendi veri setinin eğitim imgeleriyle biraz daha eğitilir.

### 12.3 Çıkış katmanının değiştirilmesi

Çoğu zaman modelin çıkışını değiştirmek gerekir. Örneğin model 600 farklı kategoriyi ayırmak için geliştirilmiş olsun, ama sizin 10 kategoriye ihtiyacınız olsun. Bu durumda:

- Son doğrusal katman atılır. Bu katmana 1000 değer geliyorsa eski katman bu 1000 değeri 600'e indiriyordu.
- Yerine 1000 değeri 10'a indiren yeni bir doğrusal katman konur.
- Sonra eğitime başlanır.

Eğitim sırasında da iki seçenek vardır: tüm ağırlıkları eğitmeye devam etmek ya da alt katmanların ağırlıklarını aynen bırakıp yalnız son birkaç katmanı yenilemek ve yeniden eğitmek. İkinci yolda gereken işlem, tüm ağın yaklaşık 830 milyon flops'u yerine son katmanların birkaç on milyon flops'u kadardır.

### 12.4 Neden son katmanlar?

Birinci neden çıkışın zaten yeni probleme göre ayarlanması gerektiğidir. İkinci neden şu gözlemdir: Evrişimli ağların alt katmanları alt düzey öznitelikler çıkarır. Alt katmanlarda çizgiler, biraz yukarıda daireler, daha yukarıda tekerlekler ya da insan gözü gibi parçalar tanınmaya başlar. Aşağı doğru gittikçe daha temel özellikler öğrenilir. Bu temel özellikler birçok farklı problem için kullanılabilir. Yukarıdaki özellikler daha karmaşıktır ve probleme, yani problem alanına (domain) bağlı olmaya başlar. Bu yüzden alt katmanların özellikleri olduğu gibi alınır, üst katmanlarda kendi alanınıza ait bir eğitim yapılır.

> **Hocanın vurgusu:** Transfer öğrenme hem bilimde hem sektörde çok yaygındır, çünkü çoğu kişi ve kurumda son modelleri sıfırdan eğitecek altyapı yoktur.

### 12.5 API olarak modeller

Microsoft, Google, Nvidia ve OpenAI gibi şirketler eğitilmiş modellerini API olarak da sunar. Bir şirketseniz hiç eğitim yapmanız gerekmeyebilir. İşinize yarayan bir model varsa resminizi gönderirsiniz, size içindeki nesneleri döndürür. Hoca, büyük şirketlerin bunu bir para kazanma yöntemine dönüştürdüğünü, çünkü birçok kişide bu işi yapacak donanım ya da bilgi altyapısı olmadığını söyledi.

### 12.6 Colab ve Kaggle

Ara öncesinde bir öğrencinin sorusu üzerine Colab tekrar konuşuldu.

**Soru:** Colab nedir, nasıl yazılıyor?

**Cevap:** "Google Colab" diye aratınca bulunur. Python not defterlerini (notebook) ücretsiz çalıştırmayı sağlar; esasen bir Jupyter Notebook ortamıdır ve dersin başında görülen not defterlerine benzer. Ücretsiz kullanıcılar için çalışma süresi sınırları vardır; bağlantı kopabilir ve en güçlü makineler ücretsiz kullanıcılara verilmez. Ücretli sürümleri de vardır.

Hoca ücretli sürümle bile son modelleri sıfırdan eğitmenin mümkün olmadığını vurguladı. Model küçükse biraz eğitim yapılabilir. Ayrıca araştırmada tek bir eğitim yetmez. Kaç katman olacağı, filtrelerin boyutu gibi çok sayıda üst parametre (hoca "meta parametre" dedi) vardır ve bunlar adım adım optimize edilir. Bu da birçok çalıştırma ve çok hız gerektirir. Hocaya göre öğrenciler için doğru yol, mevcut modelleri alıp üst katmanlarını yeniden eğiterek transfer öğrenme yapmaktır.

Hoca ayrıca Google'ın **Kaggle** sitesinden söz etti. Kaggle'ın Colab ile entegrasyonu vardır. Farkı, yarışma mantığıdır: insanlar veri setleri üzerinde yarışmalar düzenler. Orada çalışmalar için birçok veri seti ve örnek kod bulunabilir.

## 13. Eğitim Püf Noktaları: Momentum, Veri Artırma, Weight Decay

Aradan sonra slayttaki eğitim önerilerine geçildi.

### 13.1 Optimizasyon

Slayt optimizasyon için momentumlu SGD'yi önerir: öğrenme oranı 0,01, momentum 0,9. <!-- BELİRSİZ: Bu slaydın karesi yok; değerler altyazıdan alındı. --> Hoca, sinir ağlarının nasıl daha iyi eğitileceğine dair zamanla bir "hileler bütünü" oluştuğunu ve bu konuda çok çalışan kişilerin bunları bildiğini söyledi.

### 13.2 Bağlantıların rastgele kapatılması

Hoca, nöronların bir çalıştırmada bir kısmının bağlantılı, bir kısmının bağlantısız yapıldığı, başka bir çalıştırmada farklı bağlantıların verildiği bir uygulamayı anlattı. Yani bağlantılar bazen kullanılır, bazen kullanılmaz.

> **Ek bilgi (derste anlatılmadı):** Anlatılan teknik "dropout" adıyla bilinir. Eğitimde her adımda nöronların rastgele bir kısmı (örneğin yarısı) devre dışı bırakılır. Böylece ağ tek tek nöronlara aşırı bağımlı olamaz ve aşırı öğrenme azalır. Testte tüm nöronlar kullanılır.

### 13.3 Veri artırma

Slayttaki "input distortions" maddesi için hoca **veri artırmayı** (data augmentation) anlattı. Yeterli veri yoksa girişler biraz bozularak verilebilir. Örneğin giriş resimleri rastgele biraz sağa sola döndürülür ya da çeşitli dönüşümlerden geçirilir. Bin tane giriş farklı dönüşümlerle yüz bin girişe çevrilebilir. Böylece giriş sayısı artar. Ağ farklı girişlerle eğitildiği için farklı girişlere karşı dayanıklı olur, yani genelleme (generalization) yeteneği daha iyi bir ağ elde edilir.

### 13.4 Weight decay

Hoca "weight decay" teriminin tanımını o an hatırlayamadığını söyledi ve Papers with Code sitesindeki tanımı açıp birlikte okudu (ekrandan, 02:05:00).

Weight decay ya da $L_2$ düzenlileştirme, sinir ağının ağırlıklarına uygulanan bir düzenlileştirme tekniğidir. Hem asıl kayıp fonksiyonunu hem de ağırlıkların $L_2$ normuna bir cezayı içeren bir kayıp en küçük yapılır:

$$L_{new}(w) = L_{original}(w) + \lambda w^T w$$

Burada $\lambda$, cezanın gücünü belirleyen bir katsayıdır. $w^T w$, ağırlık vektörünün kendisiyle iç çarpımıdır: her bileşenin karesi alınıp toplanır, karekökü alınmaz. Kaybın küçülmesi için ağırlıkların küçük olması gerekir, çünkü ağırlıklar büyükse kareleri toplamı da büyür. Yani en küçükleme sırasında ağırlıkların, yani filtrelerin içindeki değerlerin küçük kalması da garanti edilmeye çalışılır.

Sayfadaki ikinci paragrafa göre weight decay, amaç fonksiyonunda tanımlanmak yerine doğrudan ağırlık güncelleme kuralına da eklenebilir. Çoğu zaman "weight decay" denince güncelleme kuralında uygulanan sürüm, "$L_2$ düzenlileştirme" denince amaç fonksiyonunda tanımlanan sürüm kastedilir.

Sayfadaki şekil üç durumu gösterir:

| Durum | $\lambda$ |
|---|---|
| Eksik öğrenme (underfitting) | Aşırı büyük $\lambda$ |
| Uygun weight decay | Orta $\lambda$ |
| Aşırı öğrenme (overfitting) | $\lambda \to 0$ |

Hoca $\lambda$'nın iyi ayarlanması gerektiğini söyledi. Çok güçlü seçilirse ağırlıkların hepsi hızla sıfıra gidebilir. Aşırı öğrenmede ise eğride gereksiz dalgalanmalar oluşur. Hoca, ağırlıkların hepsinin sıfırlanıp ağın hiçbir şey öğrenemediği bir sorunun da bilindiğini söyledi ve bu yüzden yöntemi biraz tehlikeli bulduğunu ekledi. <!-- BELİRSİZ: Hoca bu sorunun adını hatırlayamadı. -->

Hoca Papers with Code sitesini de tanıttı: Bu sitede bir yöntemi kullanan makaleler ve kodları birlikte listelenir. Örneğin weight decay kullanan makaleler arasında derin evrişimli üretici çekişmeli ağlarla (deep convolutional generative adversarial networks) gözetimsiz temsil öğrenme makalesi (2015) ve modelleri görüldü.

Son olarak slayttaki sonuçların (2014 civarı) bugün çok iyileşmiş olduğu söylenip geçildi.

## 14. PyTorch ve Otomatik Türev (Autograd)

### 14.1 Neden framework?

Önceki derste geri yayılımda türevler analitik olarak bulunmuştu. Hoca, pratikte türevlerin çoğu zaman analitik olarak bulunmadığını, çünkü bunun zor olabildiğini söyledi. PyTorch ve TensorFlow gibi frameworkler işlemin gradyanını kullanıcı için bulur. Bu yüzden bu frameworklerin nasıl çalıştığına bakıldı.

Bir öğrencinin TensorFlow kullandığı söylendi. Hoca TensorFlow ve PyTorch'un yaygın olduğunu, eskiden Caffe'nin de kullanıldığını, son zamanlarda PyTorch'un öne çıktığını söyledi. PyTorch'un avantajları:

- GPU desteği güçlüdür.
- Otomatik türev alır.
- NumPy'a benzer bir arayüzü vardır.

### 14.2 Hesap grafiği örneği

Sinir ağı tarzı yapılara **hesap grafiği** (computation graph) denir. Bu graflar oldukça genel olabilir. "Why PyTorch?" slaydındaki örnek (ekrandan, 02:15:00):

```text
x   y        z
 \ /         |
  *          |
  |          |
  a ----> +<-+
          |
          b
          |
          Σ
          |
          c
```

$x$, $y$, $z$ girişlerdir ve her biri 3 satır, 4 sütunluk ($N, D = 3, 4$) rastgele sayılardan oluşan bir matristir. $x$ ile $y$ bileşen bileşen çarpılıp $a$, $a$ ile $z$ toplanıp $b$, $b$'nin tüm elemanları toplanıp tek bir sayı olan $c$ elde edilir:

$$a = x \odot y, \qquad b = a + z, \qquad c = \sum_{i,j} b_{ij}$$

Hoca bunu tek ifade olarak $c = \sum (z + x \odot y)$ diye de yazdı. Zincir kuralını uygulayabilmek için yerel türevlere ihtiyaç vardır: $c$'nin $b$'ye, $b$'nin $a$'ya ve $z$'ye, $a$'nın $x$'e ve $y$'ye göre türevleri.

**NumPy sürümü** (ekrandan, 02:15:00). NumPy'da `*` işlemi bileşen bileşen çarpımdır. Gradyanlar elle yazılır:

```python
import numpy as np
np.random.seed(0)

N, D = 3, 4

x = np.random.randn(N, D)
y = np.random.randn(N, D)
z = np.random.randn(N, D)

a = x * y
b = a + z
c = np.sum(b)

grad_c = 1.0
grad_b = grad_c * np.ones((N, D))
grad_a = grad_b.copy()
grad_z = grad_b.copy()
grad_x = grad_a * y
grad_y = grad_a * x
```

Buradaki mantık şöyledir: $c$'nin kendisine göre türevi 1'dir. $c = \sum b$ olduğu için $c$'nin $b$'nin her elemanına göre türevi 1'dir; `grad_b` 3x4'lük birler matrisidir. $b = a + z$ olduğundan `grad_a` ve `grad_z`, `grad_b`'nin kopyalarıdır. $a = x \odot y$ olduğundan $x$'e göre türev $y$, $y$'ye göre türev $x$'tir; zincir kuralıyla `grad_x = grad_a * y`, `grad_y = grad_a * x` olur. Hoca, NumPy'da bunu yapabilmek için önce türevleri formülden analitik olarak çıkarmak gerektiğini vurguladı. Basit yapılarda bu kolaydır, ama sinir ağları gibi karmaşık yapılarda PyTorch ile çalışmak çok daha kolaydır.

**PyTorch sürümü** (ekrandan, 02:15:00):

```python
import torch

N, D = 3, 4

x = torch.rand((N, D), requires_grad=True)
y = torch.rand((N, D), requires_grad=True)
z = torch.rand((N, D), requires_grad=True)

a = x * y
b = a + z
c = torch.sum(b)

c.backward()
```

`requires_grad=True` ile oluşturulan tensörler NumPy dizilerine benzer, ama üzerlerinde yapılan işlemleri kendileri takip eder. `c.backward()` çağrılınca gradyanlar elde edilir. Slaytta aynı örneğin TensorFlow sürümü de (`tf.placeholder`, `tf.gradients`, `tf.Session` ile) gösterildi.

### 14.3 Autograd belgesi

Hoca PyTorch'un autograd eğitim sayfasını açıp okudu (ekrandan, 02:30:00):

- PyTorch'ta otomatik türevi **autograd** paketi yapar ve PyTorch'un temelinde bu paket vardır.
- Autograd "teyp tabanlı" (tape-based) bir sistemdir. İleri geçişte yapılan tüm işlemleri hatırlar, geri geçişte bunları tekrar oynatır.
- Bir işlemin giriş tensörlerinden birinde `requires_grad=True` varsa hesaplama takip edilir. Geri geçiş hesaplandıktan sonra bu tensöre göre gradyan `.grad` alanında toplanır.
- Tensörün yanında bir de `Function` sınıfı vardır. Tensörler ve fonksiyonlar birbirine bağlanarak hesabın tüm geçmişini kodlayan döngüsüz bir graf oluşturur. Her değişkenin, kendisini yaratan fonksiyonu gösteren bir `.grad_fn` alanı vardır. Kullanıcının oluşturduğu tensörlerde bu alan `None`'dır.
- Türev almak için tensör üzerinde `.backward()` çağrılır. Tensör skalerse (tek elemanlıysa) argüman gerekmez. Birden çok elemanı varsa aynı şekle sahip bir `grad_output` argümanı verilmelidir.

Sayfadaki örnekte `x = torch.ones(2, 2, requires_grad=True)` ile 2x2'lik bir tensör oluşturuldu. Elle oluşturulduğu için `.grad` ve `.grad_fn` alanları `None`'dır. `y = x + 2` ile `y`'nin her elemanı 3 oldu ve `grad_fn` alanı `AddBackward0` gösterdi; yani `y`'nin bir toplamayla elde edildiği bilinir. Örnekte sonra bir çarpım ve bir ortalama alındı. Tek elemanlı çıktıdan `out.backward()` denince `x.grad` her eleman için 4,5 oldu.

> **Ek bilgi (derste anlatılmadı):** PyTorch eğitim sayfasındaki örnekte bu adımlar büyük olasılıkla $z = 3y^2$ ve $out = \text{mean}(z)$ biçimindedir. O zaman $out = \frac{1}{4}\sum 3(x_i+2)^2$ ve $\partial out / \partial x_i = \frac{3}{2}(x_i + 2)$ olur; $x_i = 1$ için $4{,}5$ çıkar (python ile kontrol edildi).

Sayfada ayrıca şunlar okundu: `requires_grad` değeri sonradan da değiştirilebilir. Bir kez geri yayılım yapıldıktan sonra ara bilgiler bellekten silinir. Aynı değerler üzerinde tekrar geri yayılım yapılacaksa bunu koruyan bir argüman (hoca "retain variables" diye okudu) verilmelidir.

## 15. Colab'de Canlı Deneme: Gradyanla Bir Adım

Hoca Colab'de "try pytorch" adlı bir not defteri açtı (ekrandan, 02:25:00). Colab'de PyTorch zaten kuruludur, `import torch` sorunsuz çalıştı. Ardından slayttaki gibi $x$, $y$, $z$ oluşturuldu.

`print(x)` çıktısında "tensor" yazdığı görüldü. Hoca, derin öğrenme jargonunda matrislere ve 3, 4, 5, 6 boyutlu yapılara **tensör** dendiğini açıkladı. Çıktıda `requires_grad=True` olduğu da yazıyordu. `torch.rand` 0-1 arasında değer ürettiği için negatif değer yoktu.

`a = x * y` sonrası `print(a)` çıktısında yeni bir alan göründü: `grad_fn=<MulBackward0>`. Bu, $a$'nın bir çarpım (multiplication) sonucunda elde edildiğini söyler. Hoca, $b$'yi bu sefer `b = a * z` (slayttakinden farklı olarak çarpımla) tanımladı ve $b$'nin de `MulBackward0` aldığını gördü.

Hoca `grad_fn` nesnesinin içini `dir` ile inceledi. Nesnede `metadata`, `name`, `next_functions`, `register_hook`, `register_prehook`, `requires_grad` gibi alanlar ile `_saved_self` ve `_saved_other` gibi kaydedilmiş tensörler vardı. Değerleri karşılaştırınca `_saved_self`'in $x$'i, `_saved_other`'ın $y$'yi tuttuğu görüldü. Yani $a$ nesnesi hem $x$'i hem $y$'yi hem de bunların çarpımla birleştirildiğini saklar. $b$ nesnesi de $a$'yı, $z$'yi ve çarpımı saklar. `next_functions` içinde `AccumulateGrad` nesneleri görüldü. Hoca bunların gradyanları biriktiren nesneler olduğunu tahmin etti. Geri yayılımdan önce $a$'nın gradyanı okunmak istenince bir uyarı geldi.

Sonra $c$ = `torch.sum(b)` ile tek bir sayı elde edildi ve `c.backward()` çağrıldı (ekrandan, 02:50:00). Gradyanlara bakıldı:

- $c$ ve $b$ için gradyan verilmedi. Bunlar ara değişkenlerdir.
- $x$ için gradyan verildi. $x$, $y$, $z$ kullanıcının `requires_grad=True` ile oluşturduğu tensörler olduğu için gradyanları oluşturuldu.

`x.grad`, $c$'nin $x$'e göre gradyanıdır. Hoca bunu kâğıt kalemle doğrulamanın faydalı olacağını söyledi. Bu gradyanla $x$'i, $c$'yi küçültecek yönde biraz değiştirmek mümkündür. Ekranda yazılan güncelleme (ekrandan, 02:50:00):

```python
x = x - 0.0001 * x.grad
c2 = torch.sum(x * y * z)
```

Küçük bir adım atmak için gradyan küçük bir katsayıyla çarpılır. Hoca katsayıyı sözlü olarak 0,001 diye söyledi, ekranda 0,0001 yazıldı. Güncellemeden önce $c$ = 1,2660 idi (ekrandan, 02:50:00). Yeni $x$ ile hesaplanan `c2` biraz daha küçük çıktı.

Hocaya göre sinir ağı eğitiminin özü budur. Bu işlem bir döngüye alınır. Her adımda kayıp hesaplanır, gradyanlar hesaplanır ve gradyanların küçük bir katı parametrelerden çıkarılır. Bu yeterince tekrar edilirse kayıp azalır ve iyi parametre değerlerine ulaşılır. Bu basit örnekte "model" $x$, $y$, $z$ değerleri ve aralarındaki çarpma işlemlerinden oluşur. PyTorch, hangi değerlerden hangi işlemle ne elde edildiğini takip eder, geri yayılımla gerekli gradyanları verir. Optimizasyonu kullanıcı bu gradyanlarla istediği gibi yapar.

**Soru:** Aynı kodu yazdım ama sizde sonuç 1,26 civarında, bende 1,50 çıktı. Neden?

**Cevap:** `rand` rastgele değer ürettiği için herkesin $x$, $y$, $z$ değerleri farklıdır, dolayısıyla sonuçlar da farklı çıkar. Önemli olan, $x$, $y$, $z$ parametrelerini değiştirerek $c$'yi en küçük yapmaya çalışma fikridir.

Dersin sonunda Papers with Code sitesinde bilgisayarla görmeyle ilgili güncel makaleler (bağlam içi görsel öğrenme, difüzyon modelleriyle imge onarma ve renklendirme, iki boyutlu difüzyon modelleriyle üç boyutlu nesne üretme, video üzerinden eylem tanıma gibi) gezildi. Makalelerin kodları için Colab'in pratik olduğu, çünkü PyTorch ve TensorFlow'un orada kurulu geldiği söylendi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:25:00): Bir filtrenin "göz" bulucu olduğunu varsayalım. Tespiti gözün tam konumuna karşı nasıl gürbüz yaparız?

> **Cevap (derste verildi):** Farklı konumlardaki filtre cevapları havuzlanır, örneğin bir komşuluktaki cevapların maksimumu alınır (max pooling). Böylece göz komşuluk içinde biraz kaysa da aynı yüksek cevap elde edilir ve özniteliğin tam uzamsal konumuna karşı gürbüzlük kazanılır (ekrandan, 00:35:00).

**Soru 2** (derste sözlü, 00:36:04): Filtre $F = [-1,-1,-1;\ 0,0,0;\ 1,1,1]$ olsun. Filtrenin altındaki imge yaması (a) $F$'nin aynısı, (b) $F$'nin tersi (üstü +1, altı −1), (c) tamamen 1 ise filtre cevabı nedir?

> **Cevap (derste verildi):** (a) Her çarpım pozitif olur: $3 + 0 + 3 = 6$. (b) Her çarpım negatif olur: $-6$. (c) $-3 + 0 + 3 = 0$. Değerler 100 kat büyük olursa cevap da 100 kat büyür (±600); bu yüzden yerel kontrast normalizasyonu kullanılır.

**Soru 3** (derste sözlü, 00:43:00): Stride 1, evrişim filtresi 10x10, havuzlama penceresi 2x2 ise havuzlama çıkışındaki bir piksel girişte ne kadarlık bir alandan gelir?

> **Cevap (derste verildi):** $(P + K - 1) \times (P + K - 1) = (2 + 10 - 1) \times (2 + 10 - 1) = 11 \times 11$.

**Soru 4** (derste sözlü, 00:54:16): Rectification + kontrast normalizasyonu adımında imge boyutu değişir mi?

> **Cevap (derste verildi):** Değişebilir. Normalizasyon bir komşuluk üzerinden yapılır ve imgenin kenarlarında bu komşuluk tanımlanamadığı için boyut biraz azalabilir. Havuzlamada ise 2x2 pencereler için her kenar yarıya iner.

## Dersin Toparlaması

Bu derste standart sinir ağlarının imgelerde neden yetersiz kaldığından yola çıkılarak evrişimli sinir ağlarının yapı taşları işlendi. Evrişim katmanı, klasik konvolüsyonu ağırlık paylaşımıyla kullanır ve filtreleri veriden öğrenir. Havuzlama katmanı özniteliklerin konumuna gürbüzlük kazandırır. Yerel kontrast normalizasyonu cevapların parlaklığa bağımlılığını azaltır. Bu üç adım bir evrişim aşamasını oluşturur. Aşamalar art arda dizildiğinde, SIFT gibi klasik yöntemlerde insanların tasarladığı filtre ve ölçek yapısına benzeyen, ama tamamen öğrenilen bir hiyerarşi ortaya çıkar. Krizhevsky ve arkadaşlarının 2012 mimarisi üzerinden parametrelerin tam bağlantılı katmanlarda, işlem yükünün ise evrişim katmanlarında toplandığı görüldü.

Dersin ikinci yarısında pratiğe geçildi. Büyük modelleri sıfırdan eğitmek çoğu kişi için mümkün olmadığından transfer öğrenme, momentumlu SGD, veri artırma ve weight decay gibi eğitim teknikleri konuşuldu. Ardından PyTorch'un autograd mekanizması ve bir hesap grafiğinde gradyanla atılan tek bir optimizasyon adımı Colab'de canlı olarak denendi. Hoca bir sonraki derste PyTorch'a bakmaya devam edileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
