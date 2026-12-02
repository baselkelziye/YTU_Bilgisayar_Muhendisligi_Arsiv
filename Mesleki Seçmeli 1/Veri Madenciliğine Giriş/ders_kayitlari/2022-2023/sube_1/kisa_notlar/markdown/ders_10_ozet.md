# Ders 10 Çalışma Özeti

<!-- BELİRSİZ: Ders büyük ölçüde İngilizce anlatıldı; altyazının Türkçe kısımlarının çoğu anlamsız Whisper tekrarlarından oluşuyor. Bu yerlerdeki içerik slayt ve tahta karelerinden tamamlandı. -->

## Genel Konular

- Kümeleme analizi ve sınıflandırmadan farkı (ekrandan, 00:05:00)
  - Sınıflandırmada veri eğitim ve test kümelerine ayrılır; model etiketli verilerden öğrenir ve tahmin yapar.
  - Kümelemede veri etiketlemesi gerekmez. Süreç yalnız tanımlayıcıdır (descriptive), tahmin yoktur; verinin içindeki örüntüleri betimlemek için kullanılır.
  - Amaç: küme içi uzaklıkları (intra-cluster) en aza, kümeler arası uzaklıkları (inter-cluster) en çoğa indirmek.
  - Küme kavramı belirsiz olabilir: aynı nokta kümesi iki, altı ya da başka sayıda kümeye ayrılabilir ve hepsi geçerli bir gösterimdir. Hangisinin seçileceğine karar vermek çoğu zaman en zor kısımdır.
- Kümeleme türleri (ekrandan, 00:10:00)
  - Kümeleme (clustering), kümelerin bir kümesidir.
  - Bölümlemeli (partitional) kümeleme: veri nesneleri örtüşmeyen alt kümelere ayrılır; her nesne tam olarak bir kümededir.
  - Hiyerarşik kümeleme: hiyerarşik bir ağaç olarak düzenlenmiş iç içe kümeler. Bir nesne farklı seviyelerde birden fazla kümeye ait olabilir; sonuç dendrogram ile gösterilir.
- K-means kümeleme (ekrandan, 00:15:00)
  - Bölümlemeli bir yaklaşımdır. Her küme bir merkezle (centroid) ilişkilidir; her nokta en yakın merkezin kümesine atanır.
  - Küme sayısı $K$ önceden belirtilmelidir. Temel algoritma çok basittir:

    ```text
    1: Başlangıç merkezleri olarak K nokta seç.
    2: repeat
    3:    Bütün noktaları en yakın merkeze atayarak K küme oluştur.
    4:    Her kümenin merkezini yeniden hesapla.
    5: until Merkezler değişmez
    ```

  - Merkezler artık yer değiştirmediğinde algoritma yakınsamış (converged) sayılır ve son atama kümeleri verir.
- Tek boyutlu k-means örneği (ekrandan, 00:20:00)
  - Veri: 2, 3, 4, 10, 11, 12, 20, 25, 30; $K=2$; başlangıç merkezleri $\mu_1=2$, $\mu_2=4$.
  - 1. iterasyon: {2, 3} ve {4, 10, 11, 12, 20, 25, 30}; yeni merkezler $\mu_1=2.5$, $\mu_2=16$.
  - 2. iterasyon: {2, 3, 4} ve {10, ..., 30}; $\mu_1=3$, $\mu_2=18$.
  - Sonuç: {2, 3, 4, 10, 11, 12} ve {20, 25, 30}. (Ara iterasyonlar python ile doğrulandı.)
- Çok boyutlu veride uzaklık ve normalizasyon (ekrandan, 00:25:00)
  - K-means her boyutta çalışır; çok boyutlu veride bir uzaklık ölçüsü seçmek gerekir. En basiti Öklid uzaklığıdır; kosinüs benzerliği gibi başka ölçüler de kullanılabilir.
  - $dist(P_1, P_n) = \sqrt{(x_{11}-x_{n1})^2 + (x_{12}-x_{n2})^2 + \dots}$
  - Öznitelikler aynı ölçekte değilse büyük değerli tek bir öznitelik uzaklığa hâkim olur ve sonucu bozar. Bu yüzden k-means'ten önce veri normalize edilir (k-NN'deki sorunun aynısı).
- Başlangıç merkezlerinin seçimi (ekrandan, 00:30:00)
  - Merkezler rastgele seçilir; seçim kötüyse algoritma iyi olmayan bir sonuca yakınsayabilir.
  - Çözüm yolları: algoritmayı birden çok kez çalıştırmak (kaba kuvvet, tek başına çözüm değil), örnek alıp hiyerarşik kümelemeyle başlangıç merkezlerini belirlemek, ikiye bölen k-means (bisecting k-means).
  - Aynı veri, başlangıç ayarına ve parametrelere göre farklı kümelemeler verebilir; bu olağandır.
- Hiyerarşik kümeleme (ekrandan, 01:00:00)
  - Birleştirici (agglomerative): her nokta ayrı bir küme olarak başlar; her adımda en yakın iki küme birleştirilir, tek küme (ya da $k$ küme) kalana kadar sürer. Aşağıdan yukarı (bottom-up).
  - Bölücü (divisive): tek, her şeyi içeren bir kümeyle başlar; her adımda bir küme bölünür. Yukarıdan aşağı (top-down).
  - Geleneksel algoritmalar bir benzerlik ya da uzaklık (yakınlık, proximity) matrisi kullanır; her adımda bir küme birleştirilir ya da bölünür ve matris güncellenir.
  - Dendrogram farklı yüksekliklerden kesilerek farklı sayıda küme elde edilir.
- Kümeler arası benzerlik ölçüleri
  - En küçük uzaklık (MIN), en büyük uzaklık (MAX), grup ortalaması ve Ward yöntemi.
  - Ward yöntemi (ekrandan, 01:20:00): iki kümenin benzerliği, birleştirildiklerinde karesel hatadaki artışa göre belirlenir. Gürültü ve aykırı değerlere daha az duyarlıdır, küresel kümelere yatkındır, k-means'in hiyerarşik karşılığıdır ve k-means'i başlatmak için kullanılabilir.
- K-means ve hiyerarşik kümelemenin sınırı (ekrandan, 01:25:00)
  - İkisi de genel (global, küresel) şekillere odaklanır. Kıvrımlı, iç içe geçmiş şekillerde merkezlere uzaklıkla çalışan k-means doğal kümeleri bölebilir.
- Dirsek (elbow) yöntemiyle $K$ seçimi (ekrandan, 01:30:00)
  - Her $K$ için küme içi karesel hata toplamı hesaplanır: $WSSE = \sum_{j=1}^{k}\sum_{i=1}^{n}(c_j - x_i)^2$.
  - $K$ arttıkça hata önce hızla düşer, bir noktadan sonra düşüş yavaşlar; eğrinin dirsek yaptığı nokta iyi bir $K$ adayıdır.
  - Her nokta kendi kümesi olursa hata sıfıra iner; bu yüzden en küçük hata değil dirsek aranır. Bazen iki aday çıkar; hangisinin daha iyi olduğu veriye göre değerlendirilir.
- DBSCAN: yoğunluğa dayalı kümeleme (ekrandan, 01:35:00)
  - Noktalar, seyrek bölgelerle ayrılmış yoğun bölgelere bölünür.
  - Bir $p$ noktasındaki yoğunluk: yarıçapı Eps olan çember içindeki nokta sayısı. Yoğun bölge: en az MinPts nokta içeren, yarıçapı Eps olan çember.
  - Çekirdek (core), sınır (border) ve gürültü (noise) noktaları; gürültü noktaları kümelemeden çıkarılır, çekirdek ve sınır noktaları kümeleri tanımlar.
  - Birbirine Eps uzaklığı içindeki çekirdek noktalar arasına kenar konur; bağlı çekirdek noktalar bir küme oluşturur.
  - Eps ve MinPts seçimi: her noktanın $k$. en yakın komşusuna (örnekte 4) uzaklığı sıralanır; grafikte keskin kırılmanın (diz) olduğu değer Eps için iyi bir adaydır (örnekte yaklaşık 10).
  - İyi çalıştığı durum: farklı şekil ve boyuttaki kümeler, gürültüye dayanıklılık. Zayıf olduğu durum: yoğunluğu farklı kümeler ve parametrelere duyarlılık.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kümeleme tahmin yapmaz, betimler
  - Sınıflandırmadaki iki aşamalı (eğitim-test) süreç kümelemede yoktur; etiket gerekmez.
- K-means'te $K$ önceden bilinmelidir
  - Bu, yöntemin en önemli zayıflığıdır; $K$'yı bilmek çoğu zaman kolay değildir. Dirsek yöntemi bir çözümdür.
- Öklid uzaklığından önce normalizasyon
  - Ölçekleri farklı özniteliklerde tek bir öznitelik bütün uzaklığa hâkim olur; k-means uygulamadan önce bütün öznitelikler aynı ölçeğe getirilmelidir.
- Başlangıç merkezlerinin önemi
  - Rastgele başlangıç kötü bir yakınsamaya yol açabilir; aynı veride farklı sonuçlar çıkması olağandır.
- DBSCAN'in parametre duyarlılığı
  - Eps ve MinPts sonucu çok etkiler; farklı Eps farklı küme şekilleri verir. Yoğunluğu tekdüze kümelerde iyi çalışır.

## Kısa Tekrar Notları

- Kümeleme: etiketsiz, tanımlayıcı; küme içi uzaklık en az, kümeler arası uzaklık en çok.
- Bölümlemeli kümeleme: her nesne tam bir kümede. Hiyerarşik: iç içe kümeler, dendrogram.
- K-means: $K$ merkez seç, en yakın merkeze ata, merkezleri yeniden hesapla, merkezler değişmeyene kadar tekrarla.
- 2, 3, 4, 10, 11, 12, 20, 25, 30 verisinde $K=2$, başlangıç 2 ve 4: sonuç {2, 3, 4, 10, 11, 12} ve {20, 25, 30}.
- Çok boyutlu veride Öklid ya da kosinüs; önce normalizasyon.
- Kötü başlangıç merkezlerine karşı: çok kez çalıştırma, örnek + hiyerarşik kümeleme ile başlatma, bisecting k-means.
- Birleştirici hiyerarşik kümeleme: tek tek noktalarla başla, en yakın iki kümeyi birleştir, yakınlık matrisini güncelle.
- Kümeler arası ölçüler: MIN, MAX, grup ortalaması, Ward (birleşmedeki karesel hata artışı).
- K-means ve hiyerarşik kümeleme küresel şekilleri tercih eder; kıvrımlı şekillerde zayıftır.
- Dirsek yöntemi: $WSSE$'yi $K$'ya göre çiz, düşüşün yavaşladığı kırılma noktasını seç.
- DBSCAN: Eps ve MinPts; çekirdek, sınır, gürültü noktaları; Eps, k. komşu uzaklık grafiğinin dizinden seçilir.

## Detaylı Açıklamalar

- Kümelemenin amacı ve küme kavramının belirsizliği
  - Hoca derse, önceki haftalarda görülen sınıflandırma yöntemlerinin ortak yapısını hatırlatarak başladı: veri eğitim ve test kümelerine ayrılır, model eğitimde etiketleri görür ve test verisi için tahmin yapar. Kümeleme analizinde ise etiket yoktur ve tahmin yapılmaz; yöntem verinin içindeki örüntüleri betimler. Ekranda üç grup halinde dağılmış noktalar gösterildi; gözle üç grup açıkça görünür. Amaç, bir grubun içindeki nesnelerin birbirine benzer, farklı grupların nesnelerinin birbirinden farklı olmasıdır. Ardından bir nokta kümesinin kaç kümeye ayrılabileceği soruldu; bir öğrenci altı dedi, iki küme de geçerli bulundu. Hocaya göre bunların hepsi doğrudur; kaç küme seçileceğine karar vermek kümelemenin en zor kısmı olabilir.
- Bölümlemeli ve hiyerarşik kümeleme
  - Bölümlemeli kümelemede nesneler örtüşmeyen alt kümelere ayrılır; bir nesne birden fazla kümeye giremez. Hiyerarşik kümelemede ise kümeler iç içedir; örneğin bir nokta yalnız en içteki kümeye, aynı zamanda onu kapsayan dış kümeye de aittir. Bu yapı dendrogram ile farklı seviyelerde gösterilir.
- K-means algoritması ve tek boyutlu örnek
  - K-means'te her kümenin bir merkezi vardır. Başta $K$ nokta merkez olarak seçilir, her nokta en yakın merkeze atanır, sonra her kümenin merkezi yeniden hesaplanır ve merkezler hareket etmeyene kadar bu tekrarlanır. Yöntemin önemli bir koşulu, küme sayısı $K$'nın önceden bilinmesidir.
  - Örnekte 2, 3, 4, 10, 11, 12, 20, 25 ve 30 değerleri, $K=2$ ve rastgele seçilmiş başlangıç merkezleri $\mu_1=2$, $\mu_2=4$ kullanıldı (ekrandan, 00:20:00). İlk adımda yalnız 2 ve 3 birinci merkeze yakındır; 10'un ikinci merkeze uzaklığı 6, birinciye 8'dir, bu yüzden 4 ve sonrasındaki bütün noktalar ikinci kümeye girer. Yeni merkezler $\mu_1=(2+3)/2=2.5$ ve $\mu_2=(4+10+11+12+20+25+30)/7=16$ olur. İkinci adımda 4 birinci kümeye geçer: $\mu_1=3$, $\mu_2=108/6=18$. Sonraki adımlarda 10, 11 ve 12 de birinci kümeye geçer ve sonuçta {2, 3, 4, 10, 11, 12} ve {20, 25, 30} kümeleri kalır.
  - Ders sonrası not: python ile adım adım kontrolde 3. iterasyonda 10 birinci kümeye geçer ($\mu_1=4.75$, $\mu_2=19.6$), 4. iterasyonda 11 ve 12 de geçer ($\mu_1=7$, $\mu_2=25$), 5. iterasyonda atamalar değişmez.
- Uzaklık ölçüsü ve normalizasyon
  - Veri çok boyutlu olduğunda iki nokta (örneğin $P_1$ ve $P_n$) arasındaki uzaklık için bir ölçü gerekir. Öğrencilerden Öklid ve kosinüs önerileri geldi; ikisi de kabul edildi, genelde Öklid kullanılır. Hoca tahtada farklı ölçeklerde değerlerden oluşan bir tablo çizdi: $P_1 = (1, 10, 100, 4, 5000)$, $P_2 = (3, 19, 300, -5, 10000)$ (ekrandan, 00:25:00). Bu durumda son öznitelik uzaklığı tek başına belirler. Bir öğrencinin cevabıyla sonuç normalizasyon oldu: k-means'ten önce bütün öznitelikler aynı ölçeğe getirilmelidir.
- Başlangıç merkezleri sorunu ve çözümleri
  - Slaytta üç kümeli iki boyutlu bir veri üzerinde merkezlerin iterasyonlar boyunca hareketi gösterildi (ekrandan, 00:30:00). Başlangıç merkezleri kötü seçildiğinde algoritma doğal kümeleri bölen ya da birleştiren bir sonuca yakınsayabilir. Algoritmayı defalarca rastgele başlatmak kaba kuvvettir ve sorunu tek başına çözmez. Diğer yollar, bir örnek üzerinde hiyerarşik kümeleme yapıp başlangıç merkezlerini oradan almak ve bisecting k-means'tir. Bisecting k-means için hoca $K$'nın verilmediğini, bunun yerine kümelerin ne zaman bölüneceğini belirleyen bir ölçüye (küme içi uzaklık gibi) ihtiyaç olduğunu söyledi.
  - <!-- BELİRSİZ: Bisecting k-means anlatımının ayrıntıları (00:34:00-00:38:30) altyazıda okunmuyor, karede de yok. -->
- Hiyerarşik kümeleme ve dendrogram
  - Birleştirici yöntemde her nokta kendi kümesiyle başlar. Tahtadaki örnekte altı nokta ($P_1$-$P_6$) için bir yakınlık matrisi çizildi; köşegen 0'dır, diğer hücreler noktalar arası uzaklıkları gösterir (ekrandan, 01:05:00). En yakın iki nokta ($P_3$ ve $P_4$) birleştirilerek $C_{3,4}$ oluşur, matris bir boyut küçülür; benzer biçimde $P_5$ ile $P_6$ birleşir ve süreç tek küme kalana kadar sürer. Dendrogram farklı yüksekliklerden kesildiğinde farklı sayıda küme elde edilir.
  - Slayttaki şirket örneğinde beş şirketin uzaklık matrisinden dendrogram elde edildi (ekrandan, 01:10:00). Birleşme sırası: önce 3 ile 4 (1.48), sonra 1 ile 2 (1.49), sonra bu iki küme, en son 5.
- Kümeler arası uzaklık ve Ward yöntemi
  - İki küme arasındaki uzaklık en yakın iki nokta (MIN), en uzak iki nokta (MAX) ya da bütün nokta çiftlerinin ortalaması (grup ortalaması) ile ölçülebilir. Ward yöntemi ise iki kümenin birleşmesiyle karesel hata toplamında oluşan artışa bakar; en az artış veren çift birleştirilir.
- K-means'in şekil sorunu, dirsek yöntemi ve DBSCAN
  - K-means ve hiyerarşik kümeleme genel, küresel şekillere odaklanır; tahtadaki kıvrımlı, iç içe şekillerde merkezlere uzaklıkla çalıştığı için doğal kümeleri yanlış böler (ekrandan, 01:25:00).
  - $K$ seçimi için her $K$ değerinde küme içi karesel hata toplamı ($WSSE$) hesaplanır ve $K$'ya göre çizilir. $K=1$'de hata çok büyüktür; $K$ arttıkça hızla düşer, sonra düşüş yavaşlar. Eğrinin dirsek yaptığı nokta $K$ için iyi bir adaydır (ekrandan, 01:30:00).
  - DBSCAN, yoğun bölgeleri seyrek bölgelerden ayırır. Eps yarıçaplı çemberde en az MinPts nokta bulunan nokta çekirdek noktadır; çekirdek olmayıp bir çekirdek noktanın komşuluğunda kalan nokta sınır noktasıdır; ikisi de olmayan nokta gürültüdür ve kümelemeden çıkarılır. Sözlü örnekte MinPts = 4 ve Eps = 1 birim alındı. Slayttaki örnekte Eps = 10, MinPts = 4 ile noktalar çekirdek, sınır ve gürültü olarak renklendirildi (ekrandan, 01:40:00) ve DBSCAN'in farklı şekillerdeki kümeleri doğru ayırdığı gösterildi (ekrandan, 01:45:00). Yoğunluğu farklı kümelerde tek bir Eps değeri hepsini birden yakalayamaz.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
