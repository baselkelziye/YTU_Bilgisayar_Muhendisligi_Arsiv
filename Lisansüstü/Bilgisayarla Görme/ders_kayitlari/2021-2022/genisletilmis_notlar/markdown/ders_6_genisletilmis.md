# Ders 6 Genişletilmiş Notu: Makale Sunumları: Derinlik Görüntüsünden Poz Tanıma, Videodan 3B İnsan Modeli ve Pupil Merkezi Tespiti

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Biçimi
- 2. Tek Derinlik Görüntüsünden Gerçek Zamanlı İnsan Pozu Tanıma
- 3. Tek RGB Kameralı Videodan 3B İnsan Modeli Çıkarma
- 4. Göz Takibinde Sinir Ağıyla Pupil Merkezi Tespiti
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun Biçimi

Bu ders, öğrencilerin bilgisayarla görme alanından seçtikleri makaleleri sunduğu bir oturumdur. Üç makale sunuldu. İlki tek bir derinlik görüntüsünden insan vücudunun eklemlerini gerçek zamanlı bulan bir yöntemdir. İkincisi, telefonla çekilebilecek kadar basit tek kameralı bir videodan kişinin dokulu 3B modelini çıkaran bir yöntemdir. Üçüncüsü göz takip sistemlerinin temel alt işlemi olan göz bebeği (pupil) merkezinin derin öğrenmeyle tespitidir. Hoca her sunumdan sonra yöntemin uygulanıp uygulanmadığını, yani çalıştırılan bir kod olup olmadığını sordu. Aşağıda sunumlar ders sırasıyla ve teknik içerikleriyle anlatılmıştır.

## 2. Tek Derinlik Görüntüsünden Gerçek Zamanlı İnsan Pozu Tanıma

### 2.1 Problem: eklemli vücut pozu tahmini

Sunulan makale, Microsoft araştırmacılarının 2011'de yayımladığı ve tarayıcı sekmesinde başlığı "Real-Time Human Pose Recognition in Parts from Single Depth Images" olarak görünen çalışmadır (ekrandan, 00:10:00). Eklemli vücut pozu tahmini, görüntüden insan vücudundaki eklemlerin (omuz, dirsek, diz vb.) konumlarını tahmin etmektir. Görüntüye dayalı poz tahmini çeyrek asrı aşkın süredir çalışılan bir konudur. Önceki yaklaşımlar genellikle birden fazla kamera, kontrollü ya da sade bir arka plan gerektiriyordu.

Kullanım alanları olarak eylem tanıma, giysi sınıflandırma, oyun ve insanları izleme sayıldı. Güvenlik kameralarında (CCTV) poz bilgisi bir anomalinin ya da suçun tespitinde kullanılabilir; sunucu, makalede kamera sayılarıyla ilgili verilen örneklerle bu alanın büyüklüğünü vurguladı.

### 2.2 Zorluklar

Slaytta dört zorluk sıralandı (ekrandan, 00:10:00):

- İnsan duruşu kolayca deforme olabilir.
- Farklı vücut şekilleri, kameraya uzaklığa bağlı ölçekler ve giysi türleri yüzünden pozların çoğunu tanıyabilecek bir yönteme ihtiyaç vardır.
- Vücudun bölümlerinin nasıl tanımlanacağına ve etiketlemenin ne kadar ayrıntılı olacağına karar verilmelidir.
- Her bilgisayarla görme probleminde olduğu gibi arka plan, ışık seviyesi, gürültü, renk ve doku değişimleri sorun yaratır.

Makalenin ana fikri, şekil, boyut, poz ya da kıyafetten bağımsız biçimde, son kullanıcının satın alabileceği bir cihazla gerçek zamanlı poz tanıma yapmaktır. Önceki yaklaşımlar ya geleneksel yoğunluk (renk) kameralarıyla bir başlangıç pozu öğrenip onun varyasyonlarını izliyor ya da derinlik kamerası kullanıyordu. İşlemeyi kendi içinde yapan derinlik kameraları da çıkmıştı ama maliyetleri yüksekti.

### 2.3 Yaklaşım ve derinlik görüntüsü

Yöntem iki aşamalıdır: önce derinlik görüntüsünde vücut parçaları bulunur, sonra bu parçalardan eklem konumları hesaplanır. Sınıflandırma piksel başınadır ve zamansal bilgi kullanılmaz. Yani "bir önceki karede sağ kol buradaydı, bu karede şuraya gitmiş olmalı" türünden bir izleme yoktur; her kare ve her piksel bağımsız sınıflandırılır. Sınıflandırıcı rastgele ormandır (random forest). Derinlik görüntüsü Xbox'ın Kinect kamerasından alınır.

Derinlik görüntüsünün avantajları şunlardır: renk ve dokuya karşı değişmezdir, düşük ışıkta iyi çalışır, ölçeklemesi iyidir ve arka planın ayrılmasını kendiliğinden kolaylaştırır. Kinect'in yaydığı kızılötesi noktalar gece görüş kamerasıyla bakıldığında bir nokta deseni olarak görülür. Kızılötesi yayıcı ile kamera arasındaki mesafe sabit olduğu için, desendeki bir noktanın görüntüde hangi açıyla ve nereye düştüğü nesnenin uzaklığına göre değişir; bu farktan derinlik hesaplanır. Sunucu bunu yayıcının gönderdiği desen matrisindeki bir öğenin, farklı uzaklıktaki nesnelerde farklı açıyla görülmesi diye anlattı.

> **Ek bilgi (derste anlatılmadı):** Bu ilke yapılandırılmış ışık (structured light) ile derinlik ölçümüdür ve stereo görmedeki üçgenlemenin bir türüdür: kameralardan biri yerine bilinen bir desen yayan projektör vardır. Desendeki bir noktanın beklenen konumdan kayma miktarı (disparite) derinlikle ters orantılıdır.

### 2.4 Veri: sentetik ve gerçek

Eğitimde yalnız sentetik veri, testte hem sentetik hem gerçek veri kullanılmıştır. Slayttaki sentetik veri ilkeleri (ekrandan, 00:15:00):

- Hedef gerçeklik ve çeşitliliktir.
- Tamamen etiketlenmiş ve üzerinde eğitim yapılabilen örnekler üreten rastgele bir işleme hattı (rendering pipeline) kullanılır.
- Öğrenme; kamera konumu, vücut pozu, vücut ölçüsü ve vücut şekli gibi konularda değişmezlik sağlamak için kullanılır.
- Diğer hafif varyasyonlar: boy, ağırlık, hareket yakalama (mocap) çerçevesi, kamera gürültüsü, giysiler, saç modeli vb.

Hareket yakalama verisi uygulamaya göre seçilir. Kinect oyun amaçlı olduğu için dans etme, koşma gibi eylemlerden oluşan bir veri seti kullanılmıştır. Sınıflandırıcının görülmemiş pozlara genelleşmesi beklenir. Birbirine çok benzeyen gereksiz pozlar en uzak/en yakın komşu temelli bir kümelemeyle veri setinden atılmıştır. <!-- BELİRSİZ: Altyazıda "en uzak komşu kümeleme" geçiyor; makalede büyük olasılıkla belirli bir mesafe eşiğinin altındaki benzer pozları ayıklayan "furthest neighbor" kümelemesi kullanılıyor. -->

İşleme hattı temel karakter ve pozlarla başlar; döndürme, öteleme, farklı saç ve giysi kombinasyonları, ağırlık ve boy değişimleri, kamera konumu ve yönü ve kamera gürültüsüyle yeni örnekler üretir. Örnek görüntülerde üst sırada farklı vücut boyutlarında çıplak vücut işlemeleri, alt sırada farklı giysi ve saçlı işlemeler gösterildi. Bu yaklaşımın büyük avantajı, her pikselin hangi vücut parçasına ait olduğu etiketinin işleme sırasında kendiliğinden elde edilmesidir.

### 2.5 Sistemin akışı

Sistem şu sırayla çalışır:

- Girdi bir derinlik görüntüsüdür.
- Derinlik görüntüsü piksel düzeyinde vücut parçalarına bölütlenir. Vücut 31 parçaya ayrılmıştır; örneğin baş sol üst, sağ üst, sol alt ve sağ alt olmak üzere dört parçadır. Parçalar sağ-sol ve üst-alt ayrımıyla tanımlanır.
- Piksel başına vücut parçası dağılımından 3B eklem önerileri çıkarılır.
- Sonuçta 3B bir iskelet elde edilir.

Eklem konumları, parça olasılık "sinyalinin" yerel modlarından (tepe noktalarından) bulunur. Modlar mean shift algoritmasıyla verimli biçimde hesaplanır. Aynı bölgedeki birden fazla vücut parçası tek bir ekleme birleştirilebilir: baş dört parçaya bölünmüş olsa da çıktıda tek bir eklem olarak görünür.

**Soru:** Sunucu, makaledeki eklem tahmininin "her modun kendisine ulaşan piksel ağırlıklarının toplamı" ile ilgili ifadesinin tam anlamını çıkaramadığını söyleyip hocanın yorumunu sordu. Sunucunun kendi yorumu, parçalara bölütlenen sinyallerin bir tür ortalamasıyla eklem yerinin tahmin edildiğiydi. **Cevap:** Derste bu soruya ayrıntılı bir cevap verilmedi. Kavramın açıklaması Örnek Sorular bölümündedir.

### 2.6 Rastgele orman ile piksel sınıflandırma

Slaytta "Random forest algoritmasıyla gerçek zamanlı olarak Kinect üzerinden 3B vücut eklemleri çıkarılabilir" yazıyordu (ekrandan, 00:20:00). Şeklin sol tarafında (a) ve (b) olarak iki derinlik görüntüsü vardır; her birinde incelenen piksel ve ondan $\theta_1$ ve $\theta_2$ ofsetleriyle uzaklaşılan noktalar işaretlenmiştir. Sağda $T$ ağaçlı bir orman görülür: piksel $(I, \mathbf{x})$ her ağaçta kökten yaprağa iner ve yaprakta bir sınıf dağılımı $P_t(c)$ bulunur. Alt sırada derinlik görüntüsü, renkli vücut parçası bölütlemesi ve farklı açılardan görülen 3B eklem önerileri yer alır.

> **Ek bilgi (derste anlatılmadı):** Makaledeki öznitelik büyük olasılıkla derinlik karşılaştırma özniteliğidir: $f_\theta(I,\mathbf{x}) = d_I\!\left(\mathbf{x} + \frac{\mathbf{u}}{d_I(\mathbf{x})}\right) - d_I\!\left(\mathbf{x} + \frac{\mathbf{v}}{d_I(\mathbf{x})}\right)$, burada $\theta = (\mathbf{u}, \mathbf{v})$ iki ofsettir. Ofsetin derinliğe bölünmesi özniteliği kameraya uzaklıktan bağımsız kılar. Ağaçtaki her düğüm bir öznitelik ve bir eşik seçer; eğitimde bu çiftler aday kümeler arasından bilgi kazancını en büyük yapacak biçimde seçilir. Ormanın kararı ağaçların dağılımlarının ortalamasıdır: $P(c \mid I,\mathbf{x}) = \frac{1}{T}\sum_t P_t(c \mid I,\mathbf{x})$.

Sunucunun aktardığı deney ayarları:

- Orman: 3 ağaç, her biri 20 derinlikte.
- Ağaç başına 300.000 eğitim görüntüsü, görüntü başına 2000 örnek piksel.
- 2000 aday öznitelik, öznitelik başına 50 aday eşik.
- Test: 5000 sentezlenmiş derinlik görüntüsü ve 15 farklı denekten alınmış 8808 karelik gerçek veri.
- Hız: sistem yaklaşık 200 kare/sn hızında, kare başına yaklaşık 5 ms gecikmeyle çalışır.

### 2.7 Sonuçlar

Sunucunun anlattığı sonuçlar şöyledir. Ağaç sayısı 6'ya kadar denenmiş ve ortalama parça sınıflandırma doğruluğu yaklaşık %53 civarında kalmıştır. <!-- BELİRSİZ: Doğruluk değeri ve ağaç sayısı altyazıdan alındı; ilgili grafik karelerde yok. --> Eğitim görüntüsü sayısı (1 milyona kadar) arttıkça sentetik ve gerçek test verisindeki doğruluk belirgin biçimde artmıştır; ağaç derinliği arttıkça da doğruluk artmıştır. Hareket yakalama çerçevesinin büyüklüğünün etkisi ayrıca incelenmiştir.

Eklem tahmini için "doğru pozitif uzaklık eşiği" kullanılır: tahmin edilen eklem gerçek eklemden belirli bir mesafe içindeyse doğru sayılır. Eşik 5 cm civarındayken başarı düşüktür (sunucu yaklaşık %30 dedi), eşik 20 cm'ye çıkarıldığında ortalama kesinlik (mean average precision) %80'in üzerine çıkar. Sunucu ayrıca sentetik veri setinin yaklaşık 900 bin örnekten oluştuğunu belirtti ve makalenin tanıtım videosunu gösterdi.

Son olarak aynı ekibin sonraki bir çalışmasında derinlik görüntüsünün vücut parçalarına bölünmeden, doğrudan regresyonla eklem konumlarının tahmin edildiği, bunun da etkili olduğunun söylendiği aktarıldı. Sunum özetle şunu vurguladı: yöntem yalnız derinlik görüntüsü kullanarak, rastgele ormanla, her piksel için yerel vücut parçası tahmini yapar ve bunu son kullanıcı donanımında gerçek zamanlı gerçekleştirir.

Sunumdan sonra, yöntemin denenmesi için derinlik görüntüsü veren bir Kinect benzeri kameraya ihtiyaç olduğu, hazır eğitilmiş bir model bulunsa bile girdi olarak derinlik görüntüsü gerektiği konuşuldu.

## 3. Tek RGB Kameralı Videodan 3B İnsan Modeli Çıkarma

### 3.1 Motivasyon

Gerçek bir nesnenin ya da insanın 3B modelini oluşturup bilgisayara aktarmak için kullanılan yöntemler genelde pahalı ve zaman alıcıdır. Maliyet, farklı açılardan görüntü almak için birden fazla tarayıcı (kamera ya da lazer tarayıcı) kullanılmasından gelir. Zaman sorunu ise kişinin farklı pozlarda uzun süre beklemesi gerekmesinden doğar. Sunulan makalede yalnız bir RGB kamera ve kişinin birkaç saniyelik bir videosu kullanılır; böylece yöntem hem ucuz hem hızlıdır.

> **Ek bilgi (derste anlatılmadı):** Makalenin adı derste söylenmedi; anlatılan içerik büyük olasılıkla Alldieck ve arkadaşlarının CVPR 2018'de yayımladığı "Video Based Reconstruction of 3D People Models" çalışmasıdır.

Yöntem üç adımdan oluşur:

- Poz kestirimi: videodaki kişinin her karedeki pozunun bulunması.
- Şekil kestirimi: bu pozlardan ortak bir vücut şeklinin çıkarılması.
- Doku: şeklin görsel olarak iyileştirilmesi ve doku haritasının oluşturulması.

### 3.2 SMPL vücut modeli ve ofsetler

Yöntem, daha önce önerilmiş SMPL adlı modele dayanır. Sunucu SMPL'in Almanya'daki bir araştırma kurumundan çıktığını söyledi. Slayttaki tanım (ekrandan, 00:30:00): SMPL, çıplak insanlar için parametreli bir modeldir; 72 poz ve 10 şekil parametresi alır ve $N = 6890$ köşeli üçgenlenmiş bir ağ döndürür. Model çıplak (iç çamaşırlı) taramalardan öğrenildiği için giysi ve doku ayrıntısında zayıftır.

Temel şablon şöyle tanımlanır:

$$T(\boldsymbol\beta,\boldsymbol\theta) = \mathbf{T}_\mu + B_s(\boldsymbol\beta) + B_p(\boldsymbol\theta)$$

- $B_s(\boldsymbol\beta)$: şekle bağlı deformasyonlar.
- $B_p(\boldsymbol\theta)$: poza bağlı deformasyonlar.
- $\mathbf{T}_\mu$: eğitim taramalarındaki ortalama şekil.
- $T(\boldsymbol\beta,\boldsymbol\theta)$: temel şablon.

Poz verilmiş model ise şöyledir:

$$M(\boldsymbol\beta,\boldsymbol\theta) = W\big(T(\boldsymbol\beta,\boldsymbol\theta), J(\boldsymbol\beta), \boldsymbol\theta, \mathbf{W}\big)$$

- $W$: doğrusal karışımlı deri giydirme (linear blend skinning) fonksiyonu.
- $J(\boldsymbol\beta)$: iskelet eklemleri.

Makalenin katkısı, şablona her köşe için serbest bir ofset terimi $\mathbf{D}$ eklemektir (ekrandan, 00:30:00):

$$T(\boldsymbol\theta,\boldsymbol\beta,\mathbf{D}) = \mathbf{T}_\mu + B_s(\boldsymbol\beta) + B_p(\boldsymbol\theta) + \mathbf{D}$$

Sunucu terimleri bir örnekle açıkladı. Ortalama modele göre biraz kilo almış görünen bir model, şekle bağlı bir bozulmadır ve $B_s$ ile ifade edilir. Kişinin başını biraz yana çevirmesi, yani iki nokta arasındaki açının değişmesi, poza bağlı bir bozulmadır ve $B_p$ ile ifade edilir. Bu parametrelerle modele uygulanan fonksiyonun amacı, modelin videodaki (örneğin dans eden) kişinin şeklini almasını sağlamaktır.

### 3.3 Poz kestirimi ve siluet

Poz kestiriminde siluetten yararlanılır. Siluet, görüntüdeki kişinin iç ayrıntıları olmadan yalnız dış hatlarıyla çıkarılmış hâlidir; sunucu bunu bir tür kenar bulmaya benzetti. Siluete uzaklık dönüşümü (distance transform) uygulanır: her pikselin siluet sınırına uzaklığı hesaplanır. Ortaya çıkan görüntüde siluetin orta kısımları yüksek, kenarlara yakın kısımlar düşük değer alır; görüntü bir derinlik algısı yaratır.

Sunucu, 4 seviyeli bir Gauss piramidi kullanıldığını ve bunun derste görülen, ölçeğe karşı gürbüz öznitelik çıkarımındaki piramit yaklaşımına benzediğini hatırlattı. Poz kestiriminin sonunda her video karesi için bir poz parametresi elde edilir: $\{\theta_p\}_{p=1}^{F}$ poz parametresi dizisi (ekrandan, 00:35:00). Burada $F$ kare sayısıdır. Slayttaki şekilde, kameradan çıkan ışınların kişinin siluet sınırına teğet geçtiği görülür.

### 3.4 Ortak şekil kestirimi (consensus shape estimation)

Her karede kişi farklı pozdadır; doku oturtabilmek için modelin belirli bir temel şekle getirilmesi gerekir. Bu adıma ortak şekil kestirimi denir. Yazarlar bunun için "unposing" adlı bir işlem kullanır: her karedeki poz etkisi geri alınır ve kişi önceden belirlenmiş temel bir poza getirilir. Slaytta, kameradan gelen siluet ışınlarının T-pozundaki tek bir modele dönüştürülmüş hâli görülür (ekrandan, 00:40:00).

Mantık şöyledir: kameradan çıkıp siluet sınırına teğet geçen her ışın, o karedeki pozun tersi uygulanarak kanonik poza taşınır. Böylece bütün karelerin ışınları tek bir şeklin etrafında toplanır ve bu şekil, ışınların hepsine teğet olacak biçimde kestirilir. Bu dönüşüm optimizasyondaki parametre sayısını azaltır; bellek kullanımı düşer ve işlem hızlanır.

Optimizasyon enerjisi şu terimlerden oluşur:

- Veri terimi ($E_\text{data}$): bir köşe ile ona karşılık gelen ışın arasındaki uzaklığı ölçer. Bu uzaklık, alışılmış $x, y, z$ koordinatları yerine Plücker koordinatlarıyla hesaplanır.
- Laplace terimi ($E_\text{lp}$): şekil deformasyonlarının yumuşak olmasını sağlar; böylece daha gerçekçi bir şekil elde edilir.
- Vücut modeli terimi: kestirilen şeklin önceki modelden farkını bir ceza olarak modeller; sunucu bunu farkın karesinin alındığı bir L2 normu hesabı olarak anlattı.
- Simetri terimi ($E_\text{sym}$): insan vücudunun dikey eksene göre simetrik olmasından yararlanır.

<!-- BELİRSİZ: Enerji formülünün tam biçimi ve terim ağırlıkları karelerde görünmüyor; terimler altyazıdan alındı. -->

> **Ek bilgi (derste anlatılmadı):** Bir doğru Plücker koordinatlarında $(\mathbf{r}_m, \mathbf{r}_n)$ çiftiyle gösterilir: $\mathbf{r}_n$ birim yön vektörü, $\mathbf{r}_m = \mathbf{p} \times \mathbf{r}_n$ ise doğru üzerindeki herhangi bir $\mathbf{p}$ noktasından hesaplanan moment vektörüdür. Bir $\mathbf{v}$ noktasının doğruya uzaklığı $\lVert \mathbf{v} \times \mathbf{r}_n - \mathbf{r}_m \rVert$ ile tek bir çarpım ve çıkarmayla hesaplanır; bu yüzden çok sayıda ışın-köşe uzaklığı için uygundur.

Sonuçta model T-pozuna getirilir. T-pozu, 3B tasarım programlarında, animasyonda ve oyun tasarımında temel kabul edilen, kolların yana açık olduğu pozdur. Model bu standart poza getirildiği için üzerine doku oturtmak kolaylaşır.

### 3.5 Doku haritası

Son adımda pozu ve şekli bilinen modelin üzerine doku oturtulur. Kullanılan formül şekil optimizasyonundakine benzer. Video karelerindeki RGB piksel değerleri, karşılık gelen model noktalarına olabildiğince az hatayla aktarılır. Burada kullanılan karelerin komşu kare mi yoksa daha uzaktaki bir kare mi olduğunu hesaba katan bir parametre vardır. <!-- BELİRSİZ: Altyazıda bu parametrenin adı "kısı" diye geçiyor (büyük olasılıkla Yunanca bir harf); karelerde görünmüyor. --> Sonuçta bir doku haritası çıkar ve istenirse farklı modellere giydirilebilir.

### 3.6 Sonuçlar ve önem

Sunucunun aktardığına göre modeller yaklaşık 4,5 mm doğrulukla üretilebilmektedir ve yöntem 3B pozlardaki gürültülere karşı dayanıklıdır. Gösterilen videoda 5-6 saniyelik bir girdi videosundan kişinin dokulu 3B modeli elde edildi. Yeşil perdeli temiz bir ortam ile arka plan gürültüsünün fazla olduğu dış ortam karşılaştırıldığında sonuçlar çok farklı değildi. Yöntem yalnız gerçek insan videolarında değil, bir 3D programında işlenmiş yapay insan modellerinin videolarında da çalışır ve animasyona rağmen dokuyu düzgün aktarır. Yazarlar veri setlerini de kullanıma açmıştır.

Sunucuya göre yöntemin en önemli yanı, zaman ve maliyet avantajının yanında, sanal dünya (metaverse) gibi ortamlarda kullanılabilecek kişisel 3B avatarları herkesin telefonuyla çekebileceği tek kameralı bir videodan üretebilmesidir. Hoca da sunumun sonunda yöntemin avatar oluşturmaya imkân verdiğini vurguladı.

Sunumdan sonra makalenin bir 3B yeniden oluşturma (3D reconstruction) örneği olarak seçildiği, yazarların kodunu yayımladığı ancak Python sürüm uyumsuzluğu yüzünden çalıştırılamadığı belirtildi.

## 4. Göz Takibinde Sinir Ağıyla Pupil Merkezi Tespiti

### 4.1 Göz takip teknolojisi

Üçüncü sunum, sinir ağlarıyla göz bebeği (pupil) merkez noktasının tespit edilmesine dayanan bir çalışmadır. Bu işlem göz takip teknolojisinin (GTT) bir alt işlemidir. Göz takip sistemleriyle şunlar ölçülür:

- Bakış noktaları: kişinin dış dünyada odaklandığı noktalar.
- Göz kırpma frekansı.
- Göz bebeği çapı.
- Sakkadlar: gözün küçük, hızlı sıçrama hareketleri.

Bu yüzden modelin doğal, doğru ve hızlı çalışması gerekir. Sunucu, makine öğrenmesi tarafında bu gereksinimlerin birbiriyle ödünleşim (trade-off) içinde olduğunu belirtti.

Kullanım alanları tıp, kullanılabilirlik, insan-bilgisayar etkileşimi ve bilişsel bilimlerdir. Göz takibi denince ilk akla gelen kullanılabilirlik çalışmaları ve bakış (ısı) haritalarıdır. Slayttaki ek kullanım alanları (ekrandan, 00:50:00):

- Kullanılabilirlik ve ALS'li hastaların bilgisayar kontrolü.
- Tıp: GTT ile teşhis edilen bazı hastalıklar olarak şizofreni, bipolar bozukluk, Alzheimer, Parkinson, otizm, ADHD, epilepsi, travmatik beyin hasarı, vertigo, multipl skleroz ve distoni sayılmıştır.
- ALS'li hastaların çevreleriyle iletişimi dışında, robot kontrol ederek çalışabilmelerine yönelik uygulamalar.

Sunucu, listelenen hastalıkların hepsinin davranış bozukluğu oluşturduğunu ve bu bozuklukların vücudun diğer uzuvlarından önce göz hareketlerinde belirli örüntüler olarak görülebildiğini belirtti. Tıbbi kullanım, modelin özellikle doğru ve hızlı çalışmasını gerektirir.

### 4.2 Göz takipçisi formları

İki form vardır:

- Sabit form: ekranın altındaki bir çubuk kamera kişinin yüzünü ve çevresini çeker. Önce yüz, sonra göz bölgesi bulunur, ardından pupil merkezi tespit edilir.
- Giyilebilir form: kameralar gözlerin hemen altındadır. Yüz tespiti gibi ek işlemler gerekmez. Kameralar göze yakın ve kızılötesi olduğu için ışık koşullarından pek etkilenmez.

### 4.3 Makalenin katkıları ve önceki çalışmalar

Makalenin iki katkısı vardır. İlki pupil merkezini tespit eden hızlı bir modeldir; model ResNet-50 tabanlıdır ve sunucuya göre dönemde sunulan diğer birçok makaledeki modellerden daha basittir. İkincisi yeni bir veri setidir: birkaç yüz veri setinin birleştirilmesiyle oluşturulmuş, pupil merkezi ve göz köşeleri işaretlenmiş görüntülerden oluşur.

Literatür iki yönde yoğunlaşır: hesaplama süresini düşürmek ve doğruluğu artırmak. Hızlı çalışma için model olabildiğince basit, ama istenen doğrulukta çıktı verebilecek düzeyde olmalıdır. Önceki çalışmalar iki kategoridedir: geleneksel yöntemler (sunucuya göre en çok kullanılanlar görüntü yoğunluk değişimleri üzerine kurulu matematiksel modellerdir) ve son yıllarda CNN gibi derin öğrenme tabanlı yöntemler.

### 4.4 Veri seti

Yazarlar 1791 yüz görüntüsünü alıp göz bölgelerini kırpmış ve her görüntü için 6 etiket oluşturmuştur. Etiketler her iki göz için pupil merkezi ve iki göz köşesinin piksel koordinatlarıdır; yani 6 nokta, 12 sayı ($x$ ve $y$ çiftleri). Göz bölgesini kırpmak için yüzden göz bölgesini çıkaran hazır bir model kullanılmıştır; sunucu bunu "M, T, C, N, N" diye harfleyerek okudu, yani MTCNN.

### 4.5 Model mimarisi

Slayttaki mimari (ekrandan, 00:55:00):

- ResNet-50 modelinin yapısı değiştirilerek kullanılmıştır.
- Dekonvolüsyon katmanları yerine şu yapı vardır: ortalama havuzlama katmanı + ELU aktivasyon fonksiyonu + 4 tam bağlantılı katman.

Şekildeki akış şöyledir:

```text
Kırpılmış göz görüntüsü (256 x 128)
  -> ResNet-50
  -> Global Average Pooling (1024)
  -> FC (512) -> FC (256) -> FC (128) -> FC (12)
  -> Çıkış: x1, y1, x2, y2, ..., x6, y6 (6 yer işareti)
```

Çıkıştaki 12 değer 6 noktanın koordinatlarıdır: her gözde pupil merkezi ve iki köşe.

### 4.6 Eğitim

- Veri artırma: göz görüntüleri −25° ile +25° arasında döndürülmüş ve 0,75 ile 1,25 arasında yeniden ölçeklenmiştir.
- Yığın boyutu (batch size) 64'tür.
- İlk 500 epok ağırlıkların ilklendirilmesi için uygulanmış, ardından 5000 epok ana eğitim yapılmıştır. Sunucu, ilklendirme aşamasının gerekçesinin makalede açık olmadığını söyledi.
- Ana eğitimde yalnız bir hiperparametre değiştirilmiş, diğerleri sabit tutulmuştur. <!-- BELİRSİZ: Altyazıda "sadece E değeri değiştirilmiş, beyler aynı kalmış" geçiyor; büyük olasılıkla Adam optimizasyonunun öğrenme oranı ya da epsilon değeri değiştirilmiş, beta değerleri aynı kalmıştır. İlgili tablo karelerde yok. -->

### 4.7 Performans ölçütü

Makale, başka bir çalışmada önerilmiş, alanda yaygın bir ölçütü hem değerlendirme ölçütü hem kayıp fonksiyonu olarak kullanır. Sunucunun anlatımına göre ölçüt şöyledir: sol göz ve sağ göz için tahmin edilen pupil merkezinin gerçek merkezden uzaklıkları $d_l$ ve $d_r$ hesaplanır; bunların büyüğü, iki göz merkezi arasındaki uzaklığa (IPD, interpupillary distance) bölünür:

$$e = \frac{\max(d_l, d_r)}{\text{IPD}}$$

<!-- BELİRSİZ: Formül karelerde görünmüyor; sunucunun sözlü anlatımından kuruldu. -->

Normalizasyon sayesinde hata, görüntünün ölçeğinden bağımsız olur. $e \le 0{,}025$ neredeyse tam pupil merkezine denk gelir; $e \le 0{,}05$ biraz daha geniş bir bölgedir. Sunucu bunu pupil merkezine yerleştirilmiş bir çember olarak düşünmeyi önerdi.

Önceki çalışmalarla karşılaştırma tablosunda en üstteki başlıklar bu eşik değerleriydi. Sunucuya göre önceki yöntemlerde veri setindeki görüntülerin yalnız küçük bir kısmı en yüksek doğruluk bölgesine düşerken, önerilen modelde görüntülerin yaklaşık %96-97'si neredeyse tam merkeze yakın tahmin üretmiş, daha gevşek eşikte ise %100 başarı bildirilmiştir.

### 4.8 Hız

Model iki sistemde (A ve B) denenmiştir:

- Göz bölgesinin MTCNN ile bulunması A'da 120 ms, B'de 125 ms sürer.
- Modelin pupil merkezini tahmin etmesi A'da 2 ms, B'de 5 ms sürer.

Tahmin süreleri saniyede tahmin sayısına çevrildiğinde (python ile doğrulandı):

$$\frac{1}{2\ \text{ms}} = \frac{1}{0{,}002\ \text{s}} = 500\ \text{Hz}, \qquad \frac{1}{5\ \text{ms}} = \frac{1}{0{,}005\ \text{s}} = 200\ \text{Hz}$$

### 4.9 Sunucunun değerlendirmesi

Slayttaki kişisel değerlendirmeler (ekrandan, 01:00:00):

- Veri seti hem giyilebilir hem sabit form için tasarlanmış. Göz bölgesi kesildiğinde görüntü çözünürlüğü düşüyor; tek bir gözün daha yüksek piksel çözünürlüğüne sahip olması doğruluğu artırabilir. Bu yüzden giyilebilir formdan elde edilen görüntülerle yeni bir veri seti düşünülebilir.
- Performans ölçümü açık göz görüntüleri üzerinde yapılmış. Bakış noktalarında sıçrama (jumping) sık rastlanan bir sorundur; farklı göz açıklık seviyelerine göre değerlendirme yapmak mantıklı olabilir.
- 2 ve 5 ms'lik tespit süreleri yeterli olabilir: bu 200 ile 500 Hz demektir. Sunucuya göre yöntemin giyilebilir çözümlere uygulanması daha doğru, sabit çözümler için farklı bir göz bölgesi tespit yöntemi uygulanabilir.
- GTT birçok açıdan insanların doğrudan kullanımına uygundur. A ve B sistemleri yüksek fiyatlı donanımlardan oluştuğu için ortalama bir sistemdeki performans da ölçülebilirdi.
- Eğitim kümesinin yeniden boyutlandırma ve döndürme oranlarının neye göre seçildiği açıklanmamış.
- Modelin tahmin sürelerinin standart sapması verilmemiş.

Sözlü anlatımda sunucu, çalışmanın daha çok sabit forma yönelik olduğunu, yazarların iki formda da kullanılabileceğini söylediğini, ancak kendisinin giyilebilir formda yöntemin bu hâliyle çok iyi çalışmayacağını düşündüğünü de ekledi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:52:36): Sunumda geçen "GTT" kısaltması ne anlama gelir?

> **Cevap:** Göz takip teknolojisi. Bakış noktası, göz kırpma, göz bebeği çapı ve sakkadları ölçen sistemlerin genel adıdır; sabit (ekran altı kamera) ve giyilebilir (göze yakın kızılötesi kamera) formları vardır.

**Soru 2** (derste sözlü, 00:18:11): Derinlik görüntüsünden poz tanıma makalesinde, son eklem tahmininin "her moda ulaşan piksel ağırlıklarının toplamı" ile yapılması ne demektir?

> **Çözüm (derste verilmedi):** Rastgele ormandan her piksel için her vücut parçasının olasılığı elde edilir. Bir parça için bu olasılıklar, piksellerin 3B konumlarında ağırlık olarak kullanılarak bir yoğunluk fonksiyonu kurulur. Mean shift bu yoğunluğun yerel tepelerini (modlarını) bulur; her mod bir eklem konum önerisidir. Bir mod, mean shift sırasında o moda yakınsayan piksellerin ağırlıkları toplanarak puanlanır. Toplam ağırlığı büyük olan mod daha güvenilir sayılır ve o eklemin tahmini olarak seçilir. Sunucunun "sinyallerin ağırlıklı ortalaması" yorumu bu anlamda doğrudur: mod konumu, çevresindeki piksellerin ağırlıklı ortalamasının yinelenmesiyle bulunur.

## Dersin Toparlaması

Bu derste üç makale üzerinden bilgisayarla görmenin üç farklı problemi görüldü. Derinlik görüntüsünden poz tanımada eklem bulma problemi, sentetik veriyle eğitilmiş bir rastgele ormanla piksel düzeyinde vücut parçası sınıflandırmasına dönüştürüldü ve parça olasılıklarından mean shift ile eklem konumları çıkarıldı. Videodan 3B insan modeli çıkarmada parametrik SMPL modeline köşe ofsetleri eklendi; siluet ışınları T-pozuna geri çevrilerek tek bir ortak şekil kestirildi ve karelerden doku aktarıldı. Pupil merkezi tespitinde ResNet-50 tabanlı basit bir regresyon ağıyla göz yer işaretleri bulundu ve hata, göz merkezleri arası uzaklıkla normalize edilen bir ölçütle değerlendirildi.

Üç çalışmanın ortak noktası, doğruluk ile hız ve maliyet arasındaki dengedir: Kinect çalışması tüketici donanımında gerçek zamanlı çalışmayı, video tabanlı yöntem tek kamerayla ucuz ve hızlı modellemeyi, pupil çalışması da milisaniyeler düzeyinde tahmin süresini hedefler.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
