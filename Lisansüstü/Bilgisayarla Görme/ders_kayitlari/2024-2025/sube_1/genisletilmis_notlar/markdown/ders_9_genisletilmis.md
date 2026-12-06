# Ders 9 Genişletilmiş Notu: Öğrenci Makale Sunumları: Nokta Bulutları, Görüntü İyileştirme, Medikal Bölütleme, Biyometri ve Derinlik Tahmini

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yapısı
- 2. 3DInAction: 3B Nokta Bulutlarında İnsan Hareketi Tanıma
- 3. LocoTrans: Dönmeye Karşı Değişmez Nokta Bulutu Analizi
- 4. Görüntü İyileştirme için Renk Kayması Tahmini ve Düzeltme
- 5. S2VNet: Kümeleme Yayılımıyla Evrensel Medikal Görüntü Bölütleme
- 6. FBR: Yüz ve Göz Çevresiyle Esnek Biyometrik Tanıma
- 7. Depth Anything: Etiketsiz Büyük Veriyle Monoküler Derinlik Tahmini
- Örnek Sorular

## 1. Dersin Yapısı

Bu ders çevrim içi yapıldı ve tamamı öğrenci sunumlarına ayrıldı. Her öğrenci güncel bir bilgisayarla görme makalesini (çoğu CVPR 2024'ten) anlattı, makaleyi neden seçtiğini söyledi ve varsa makaleyle ilgili kendi denemesini gösterdi. Hoca sunumlar arasında yöntemlerin varsayımlarını, girdilerini ve değerlendirme ölçütlerini netleştiren sorular sordu. Altı sunumun konuları nokta bulutları (iki sunum), görüntü iyileştirme, medikal görüntü bölütleme, yüz ve göz çevresiyle biyometrik tanıma ve tek görüntüden derinlik tahminidir.

## 2. 3DInAction: 3B Nokta Bulutlarında İnsan Hareketi Tanıma

Sunulan makale "3DInAction: Understanding Human Actions in 3D Point Clouds" başlığını taşır (ekrandan, 00:10:00). RGB videolarda insan hareketi tanıma son yıllarda çok çalışılmıştır; makale aynı problemi 3B nokta bulutu dizileri üzerinde, daha az çalışılmış bir alanda ele alır.

### 2.1 3B nokta bulutu: avantajlar

3B nokta bulutu, gerçek dünyadaki nesneleri ve insanları binlerce ya da milyonlarca noktayla temsil etme biçimidir. Her noktanın uzaydaki gerçek konumu $(x, y, z)$ bilinir. Sunumda sayılan avantajlar şunlardır:

- Gerçek derinlik bilgisi: nesnenin büyüklüğü ve şekli tam olarak anlaşılır.
- Daha güçlü anlamlandırma: karmaşık pozlar ve el-gövde örtüşmesi gibi durumlar daha iyi ayrılır; küçük hareketler, örneğin montaj davranışları, daha iyi yakalanır. Kişi montaj aletinin arkasında kalsa bile hareketi izlenebilir.
- Yüzey yapısını yansıtma: nesnenin şekli, yüzeyi ve geometrisi çıkarılır; 3B modelleme, tarama ve robotikte avantaj sağlar.
- Işıktan bağımsızlık: RGB görüntüler ışığa bağımlıdır, kötü ışıkta hareket tanıma zorlaşır. LiDAR ve derinlik kamerası gibi algılayıcılardan gelen nokta bulutları ışıktan etkilenmez.
- Robotik ve otomasyon için uygunluk.

### 2.2 3B nokta bulutu: zorluklar

Bu kadar avantaja rağmen alanın geride kalmasının dört nedeni vardır:

- Yapısızlık: görüntüde her piksel düzenli bir ızgaradadır; nokta bulutunda böyle bir düzen yoktur, bu yüzden işlemek ve anlamlandırmak zordur.
- Permütasyon: noktaların sırası değişse de aynı nesne temsil edilir; sinir ağının bunu anlaması zorlaşır.
- Değişken nokta sayısı: bir insan 50 bin, bir başkası 100 bin noktayla temsil edilebilir.
- Zamansal takip: hareketi izlemek için hem uzaydaki konum hem zaman içindeki değişim bilinmelidir; yani hem şekil hem hareket izlenmelidir.

### 2.3 İlgili çalışmalar

Slayttaki ayrım şöyledir (ekrandan, 00:15:00):

- Statik nokta bulutu öğrenme: PointNet, PointNet++, DGCNN, SetTransformer gibi mimariler nokta bulutu verilerinde kullanılır, ama hepsi tek kareyle çalışır. Yani tek bir kareyi sınıflandırır, videoyu ya da klibi değil.
- Zamansal nokta bulutu öğrenme: PSTNet, MeteorNet, P4Transformer gibi yapılar 3B zaman serileriyle çalışır, ama çoğu yalnız klip düzeyinde tahmin yapar. Örneğin 10 saniyelik bir videoda başka hareketler de olsa klibin tamamı tek bir harekete göre sınıflandırılır.
- Makalede önerilen 3DInAction ise her kareye özel tahmin yapar; yeniliğin özü budur.

### 2.4 T-patch fikri

Eylem tanıma için T-patch adı verilen yapılar kullanılır. Nokta bulutu içinden küçük bir yerel bölge seçilir (sunumdaki görselde eller) ve bu bölgenin noktalarının zaman içinde nasıl yer ve şekil değiştirdiği öğrenilir. Böylece her T-patch hem şekil yapısını hem zamansal bilgiyi bir arada taşır ve her kare sınıflandırılabilir.

Yapı hiyerarşiktir: küçük parçalar birleştirilerek büyük parçalar oluşturulur. Küçük düzeyde el hareketi gibi bilgiler, büyük düzeyde yürümek ya da zıplamak gibi insanın bütün hareketi öğrenilir. Bu yerel ve esnek bakış, düzenli ızgara yokluğu, nokta sırası ve değişken nokta sayısı gibi zorlukları ortadan kaldırır; elin kıvrılması gibi küçük ve karmaşık hareketlere karşı daha dayanıklıdır.

Yaklaşımın bir avantajı da ön bilgi gerektirmemesidir: başka video yöntemlerindeki gibi önce iskelet çıkarmak, vücut noktalarının yerini öğretmek gerekmez. Bu yüzden farklı veri kümelerinde ve farklı insanlarda çalışabilen genel bir yapıdır.

### 2.5 Ardışık düzen

Ardışık düzen üç aşamadan oluşur:

- T-patch çıkarma: her karede belirli noktalardan başlayıp zaman boyunca izlenen yamalar oluşturulur. Makaledeki en maliyetli kısım budur.
- Hiyerarşik öğrenme: yamalar katmanlı bir ağda işlenir. Her T-patch'i işleyen ağa T-patch net denir; her yama için bir öznitelik vektörü çıkarılır. Zaman içinde tutarlılık için bütün karelerde aynı ağırlıklar kullanılır.
- Kare başına sınıflandırma: yamalardan gelen tensörler birleştirilip havuzlanır (pooling), ardından tam bağlantılı katmanla her karenin sınıfı tahmin edilir.

### 2.6 T-patch oluşturma ve çökme

Slayttaki tanım: amaç, bir nokta bulutu dizisinde belirli bir başlangıç noktasının ($x^0$) zaman içindeki hareketini izleyen yerel bir bölge (t-patch) oluşturmaktır (ekrandan, 00:20:00). Adımlar şöyledir:

1. $t = 0$ anında bir başlangıç noktası $x^0_q$ seçilir.
2. Bu noktanın k en yakın komşusu (k-NN) alınır; bu küme $\psi^0_q$ yamasını oluşturur.
3. Yamanın merkezi alınır ve bir sonraki karede bu merkeze en yakın noktalar bulunur; yeni yama $\psi^1_q$ olur.
4. İşlem $t = 1, 2, 3, 4, \dots$ için tekrarlanır. Böylece yerel bölgenin birçok karedeki hareket yönü belirlenir.

Slayttaki şekilde turuncu noktalar en yakın komşu kümesini ($\psi^t_q$, $\psi^t_p$), yeşil nokta yamanın başlangıcını, siyah noktalar yamaya girmeyen noktaları gösterir. Sağdaki çizimde farklı başlangıç noktalarından ($x^0_q$ ve $x^0_p$) çıkan iki yama $t = 2$'de aynı noktaya çöker ("collapse"); sonraki karelerde $\psi^3_p = \psi^3_q$ ve $\psi^4_p = \psi^4_q$ olur.

Buna T-patch çökmesi denir: iki farklı hareketin belli bir süre sonra aynı yere yönelmesi, örneğin yürüme ile sendelemenin aynı sınıfa atanması. Makale bunu iki yolla gidermiştir: görüntülere gürültü eklemek ve yamaları yalnız ileri zamanda değil geri zamanda da, yani çift yönlü (bi-directional) oluşturmak.

### 2.7 Veri setleri

- IKEA ASM: mobilya montajı videoları, 33 eylem sınıfı, her kare için ayrı etiket, yaklaşık 117 GB.
- DFAUST: insan hareketlerinin 3B taramaları, 14 eylem sınıfı, 5 kadın ve 5 erkekten oluşan iki ayrı alt küme, toplam yaklaşık 3,4 GB.
- MSR-Action3D: el ve vücut hareketleri, 20 eylem sınıfı, klibin tamamı tek etiketli, yaklaşık 560 MB.

### 2.8 Sonuçlar

DFAUST'ta önerilen yöntem hem top-1 hem top-3 doğrulukta mevcut yöntemlerin hepsinin üstüne çıkmış, bazı yerlerde fark yüzde 10'u aşmıştır. Grad-CAM görselleştirmesinde kırmızı yoğunluklar hareketin olduğu bölgeyi gösterir: ellerini hareket ettiren kişide eller, kalçasını hareket ettirende kalça, diz hareketinde diz doğru vurgulanmıştır.

IKEA ASM zorlu bir veri setidir; mevcut yöntemlerin başarısı %50'nin altındadır. Önerilen yöntem top-1'de yaklaşık %52,9, top-3'te yaklaşık %75 ile biraz daha iyidir. <!-- BELİRSİZ: Altyazıda "150'nin altında", "152.91" ve "175 civarında" geçiyor; değerler büyük olasılıkla %50, %52,91 ve %75 civarıdır. Bu tablo karelerde yok. --> Görselleştirmede mavi bölgeler montaj parçalarındaki hareketi, bordo/kırmızı bölgeler kişinin kolundaki hareketi yakalayan T-patch'leri, yeşil ve turkuaz bölgeler masa ve yer gibi sabit nesneleri gösterir.

MSR-Action3D'de önerilen yöntem diğerleriyle benzer sonuç vermiş, bazı yerlerde geride kalmıştır. Makale bunu veri setinin küçüklüğüne ve sınıf çeşitliliğinin azlığına bağlar. Slayttaki tablo (ekrandan, 00:25:00):

| Yöntem | 4 kare | 8 kare | 12 kare | 16 kare | 24 kare |
|---|---|---|---|---|---|
| PSTNet | 81.14 | 83.50 | 87.88 | 89.90 | 91.20 |
| P4Transformer | 80.13 | 83.17 | 87.54 | 89.56 | 90.94 |
| PST-Transformer | 81.14 | 83.97 | 88.15 | 91.98 | 93.73 |
| Kinet | 79.80 | 83.84 | 88.53 | 91.92 | 93.27 |
| Önerilen (Ours) | 80.47 | 86.20 | 88.22 | 90.57 | 92.23 |

Tablodan görüldüğü gibi bütün yöntemlerde kare sayısı arttıkça doğruluk artar; önerilen yöntem yalnız 8 karede en iyidir.

### 2.9 Öğrencinin uygulaması

Öğrenci, makalenin hazır kodunu doğrudan çalıştıramadığı için makaledeki adımları ve orijinal kodu temel alarak kendi kodunu yazdı. IKEA ASM çok büyük olduğu için yalnız MSR-Action3D ve DFAUST'u kullandı. Makaledeki gibi jitter ile gürültü ekledi ve T-patch'leri iki yönlü oluşturdu. MSR-Action3D'de (20 sınıf) yaklaşık %60 doğruluk elde etti; bazı sınıflar çok iyi ayrılırken bazıları neredeyse hiç ayrılamadı. DFAUST'ta (14 sınıf) top-1 düşük, top-3 yaklaşık %87,5 çıktı. Öğrenci düşük başarılı sınıfları hareketlerin birbirine benzemesine, olası T-patch çökmesine ve verinin azlığına bağladı.

## 3. LocoTrans: Dönmeye Karşı Değişmez Nokta Bulutu Analizi

İkinci sunumun makalesi "Local Consistent Transform Learning for Rotation-invariant Point Cloud Analysis" (LocoTrans) başlığını taşır; altyazıda başlık bozuk geçmektedir. Makale, 3B nokta bulutlarına dönme uygulandığında sınıflandırmada yaşanan başarısızlığa bir çözüm önerir.

### 3.1 Motivasyon

3B algılama sistemlerinde (LiDAR, tarayıcılar, RGB-D kameralar) çıktı genellikle nokta bulutudur; otonom sürüş, robotik ve nesne tanımada kullanılır. Nokta bulutları düzensiz olduğu için klasik konvolüsyon yöntemleri ve geometrik dönüşümler doğrudan uygulanamaz; dönmelere dayanıklı (rotation invariant) özel yapılar gerekir.

Otonom bir aracın sürüşünde trafik lambaları, araçlar, tabelalar ve insanlar farklı yönelimlerde görünür. Hazır veri setlerinde de sandalye, masa, uçak gibi nesneler farklı yönelimlerde taranabilir. Geleneksel yöntemlerde nesnenin yönü değişince başarı ciddi biçimde düşer. İdeal bir sistem, nesne döndürülse bile aynı öznitelikleri üretmelidir; bu ancak dönmeye karşı değişmez temsillerle mümkündür.

Çalışmanın motivasyonu, her bölge için simetrik, tutarlı ve dönmeye dayanıklı yerel koordinat sistemleri, yani yerel referans çerçeveleri (local reference frame) üretmektir. Bu çerçeveler üzerinde hizalanan noktalarla daha sağlam yerel geometrik temsiller elde edilir; temsil küreselden yerele iner. Model yalnız dönmeye karşı değil yerel yapısal bozulmalara karşı da dayanıklı hâle gelir.

### 3.2 Literatürdeki üç yaklaşım

1. Doğrudan nokta bulutu işleyen yöntemler: PointNet, PointNet++, DGCNN, Point Transformer. Veri herhangi bir dönüşüme uğramadan işlenir; genellikle merkez nokta ve komşularına dayalı öznitelik çıkarımı yapılır. Nokta bulutu doğrudan işlendiği için dönme verilince başarıları çok düşer.
2. Dönmeye karşı değişmezliğe dayalı yöntemler (rotation invariance methods): slayta göre bu yaklaşımlar çıkarılan temsillerin girişteki dönmelerden etkilenmemesini hedefler; RI-GCN ve PRIN bu yöntemi kullanır. Nokta bulutları küresel bir koordinat sistemine aktarılır ve burada öğrenilen öznitelikler dönmeyle değişmez. Ancak küresel temsillere dönüştürülen şekiller genellikle yerel yapısal bilgiyi kaybeder (ekrandan, 00:35:00). Öğrenci, temel bileşen analizi (PCA) gibi yöntemlerle yeni temsiller üretildiğini, bu yüzden geri dönüşün yapılamadığını anlattı.
3. Dönmeye eşdeğer (rotation equivariant) yöntemler: girişteki dönmenin çıktıya aynı şekilde yansımasını sağlar. TFN ve SE(3)-Transformer bu gruptadır. Bunlar değişmez değildir, çıktı yönelime bağlıdır. Öğrencinin örneğiyle: model 90 derece döndürülmüş bulutla eğitilirse 50 derece döndürülmüş bulutu tanımakta zorlanabilir; çok sayıda döndürme yapıldığı için hesap maliyeti yüksektir.

Öğrenci, eşdeğer yaklaşımlardan biri olan OrientedMP üzerinde iki noktanın (siyah ve mavi) dönmeden sonra yönelim bilgisini nasıl kaybettiğini, LocoTrans'ta ise dönüşümden sonra yönlerin korunduğunu gösteren bir görsel anlattı.

### 3.3 Değişmezlik ve eşdeğerlik

Slayttaki iki tanım (ekrandan, 00:40:00):

$$\delta(Rp) = \delta(p) \qquad (1)$$

Bir noktaya $R$ ile dönme uygulanırsa, yeni nokta $Rp$ için öznitelik değeri $\delta(Rp)$, orijinal öznitelik $\delta(p)$ ile aynı kalmalıdır. Bu değişmezliktir.

$$h(Rp) = R\,h(p) = Rv \qquad (2)$$

Bir nokta döndürülürse bu nokta üzerinden elde edilen öznitelik de aynı dönmeyle döner. Öğrencinin anlatımıyla: önce döndürüp öznitelik çıkarmak ile önce öznitelik çıkarıp sonra döndürmek aynı sonucu vermelidir. Bu eşdeğerliktir.

### 3.4 LocoTrans'ın çözümü

Noktalar artık küresel bir referans sistemine (tek bir merkezden tanımlanan X, Y, Z) göre değil, her noktada yerel olarak tanımlanan bir referans sistemine göre işlenir. Değişmezliğe dayalı yöntemlerin eksikliğine çözüm olarak yerel tutarlı referans çerçevesi (Local Consistent Reference Frame, LCRF) kullanılır. Eşdeğer yöntemlerin aksine eşdeğer vektörler yalnız bir araçtır; hedef bu vektörlere dayanarak değişmez öznitelikler üretmektir.

Yöntemin adımları:

- Her nokta için bir LCRF oluşturulur.
- Noktalar bu çerçeveye göre normalize edilir.
- Yerel çerçeveye göre hizalanmış noktalardan öznitelik çıkarılır.

Böylece ağ dönüşümden etkilenmez ve ayrıntıyı da korur.

### 3.5 İki dallı yapı

Uçak gibi bir nesnenin 3B taraması iki dalda işlenir:

- Eşdeğer dal: LCRF'ler burada oluşturulur.
- Değişmez dal: konvolüsyon ve havuzlama yapılınca göreli poz (relative pose) bilgisi kaybolur.

Kaybolan göreli poz, eşdeğer dalda elde edilen bilgilerin Relative Pose Recovery (RPR) modülüne verilmesiyle geri kazanılır. İki özellik birleşince hem eşdeğerlik hem değişmezlik sağlanmış olur. Elde edilen temsil sınıflandırma ve bölütleme gibi görevlerde kullanılır.

### 3.6 Yerel referans çerçevesinin kurulması

Bir noktada üç eksen gerekir: birinci eksen $u_{r1}$, ikinci eksen $u_{r2}$ ve bu ikisine dik üçüncü eksen. Bu eksenlerin oluşturduğu matris ortonormaldir (eksenler birbirine dik ve birim uzunlukta) ve bir dönme matrisi gibi kullanılır. Yöntemin geri kalanı bu sistem üzerine kurulur.

Önce ortonormalleştirme yapılır: bir eksen tanımlanır, ikinci vektörden birinci vektör üzerindeki izdüşümü çıkarılarak birinciye dik ikinci eksen elde edilir. Buna Gram-Schmidt ortonormalleştirmesi denir.

> **Ek bilgi (derste anlatılmadı):** Gram-Schmidt adımı iki vektör için şöyle yazılır: $e_1 = v_1 / \lVert v_1 \rVert$, $w_2 = v_2 - (v_2 \cdot e_1)\,e_1$, $e_2 = w_2 / \lVert w_2 \rVert$. Üçüncü eksen çapraz çarpımla $e_3 = e_1 \times e_2$ olarak bulunabilir. Bu üç vektör yan yana konunca determinantı 1 olan bir dönme matrisi elde edilir.

Daha simetrik ve düzgün bir çerçeve için ayrıca açıortay kullanılır: $u_{r1}$ ve $u_{r2}$ açıortay üzerinden, sinüs-kosinüs dönüşümleri ve normalizasyonla tanımlanır. <!-- BELİRSİZ: Açıortaya dayalı eksen formülü altyazıdan net çıkmıyor ve bu slaydın karesi yok. --> Öğrencinin gösterdiği karşılaştırmada yalnız Gram-Schmidt ile kurulan çerçevelerde yakın noktaların eksen dağılımları dağınıktır; LCRF'de yakın noktaların yönelimleri birbirine çok yakındır ve dağılım bir eksen etrafında düzgün görünür.

### 3.7 Eksen tutarlılığı ve kayıplar

Bir formülle farklı noktalarda elde edilen yerel eksenlerin birbirine ne kadar tutarlı olduğu, eksenler arasındaki açısal benzerlikle ölçülür. Bu önemlidir, çünkü modelin ileriki katmanlarında komşu noktalar üzerinden öğrenme yapılır; bir çerçevedeki bozulma zincirleme olarak komşu çerçeveleri de bozabilir. Bu yüzden iki kayıp tanımlanır: diklik (ortonormallik) kaybı ve tutarlılık kaybı. Daha sonra eksenler yerine doğrudan öğrenilen yön vektörleri üzerinden tutarlılık ölçülür.

### 3.8 Göreli poz geri kazanımı için öznitelik çıkarımı

Önce dönme matrisi komşuluklara uygulanır ve çok katmanlı algılayıcı (MLP) ile öznitelik çıkarılır; ardından komşuluk üzerinden yeniden öznitelik çıkarılır. Böylece geometrik konumdan öznitelik uzayına geçilir. Slayttaki iki formül (ekrandan, 00:45:00):

$$\hat{x}_j = W_j(\mathcal{F}_r^j)\,x_j \qquad (15)$$

$$x'_r = \max_{j \in \mathcal{N}(x_r)} \phi(x_r,\ \hat{x}_j - x_r) \qquad (16)$$

15 numaralı formül, her komşu noktanın özniteliğini orijinal göreli konum bilgisine dayanarak yeniden ağırlıklandırır; komşu öznitelik $x_j$ göreli pozisyona göre uyarlanır. Öğrencinin anlatımıyla, en yakındaki komşunun referans çerçevesi bizimkine benzer olmalıdır; uzaktaki komşunun çerçevesi farklı yönelimde olabileceği için ona daha az ağırlık verilir. 16 numaralı formülde her noktanın özelliği bu konum ağırlıklı komşu öznitelikleriyle güncellenir; artık yalnız öznitelik değil, öznitelik ve yönelim bilgisiyle güncellenmiş komşu vektörleri devreye girer. Öğrenci, göreli konumun yerel referans çerçevesine yansıtılmasını çalışmanın temel taşı olarak tanımladı.

Son olarak girdi düzeyinde, kenar konvolüsyonunda (edge convolution) ve öznitelik düzeyinde tanımlanan kayıplar ile diklik ve tutarlılık kayıpları toplanır. Bu birleşik kayıp, yerel referans çerçevelerinin geometrik olarak düzgün kurulmasını ve dönmelere karşı tutarlı temsiller elde edilmesini sağlar.

### 3.9 Deney düzeni

Yöntem üç görevde denenmiştir: sentetik 3B veride şekil sınıflandırma, gerçek dünya nesnelerinde şekil sınıflandırma ve parça bölütleme. Eğitimde stokastik gradyan inişi (SGD) kullanılmış, öğrenme oranı 0,1 ve yığın boyutu (batch size) 32 alınmıştır; parça bölütlemede yığın boyutu 16'dır. <!-- BELİRSİZ: Parça bölütlemede "öğrenme oranı her 30 epokta 0.3" deniyor; büyük olasılıkla öğrenme oranının her 30 epokta 0,3 katsayısıyla azaltıldığı kastediliyor. -->

Test senaryoları "eğitim/test" biçiminde adlandırılır:

- z/z: z ekseni etrafında döndürülmüş veriyle eğitim ve test.
- z/SO(3): z ekseninde döndürülerek eğitilen modelin üç eksende rastgele döndürülmüş veride test edilmesi.
- SO(3)/SO(3): üç boyutta rastgele döndürülmüş veriyle eğitim ve test.

> **Ek bilgi (derste anlatılmadı):** SO(3), üç boyutlu uzaydaki bütün dönmelerin oluşturduğu gruptur (özel ortogonal grup). Elemanları $R^T R = I$ ve $\det R = 1$ koşulunu sağlayan $3 \times 3$ matrislerdir. "SO(3) ile döndürmek", bu gruptan rastgele bir dönme seçip uygulamak demektir.

Veri seti ModelNet40'tır: uçak, araba, bitki, lamba gibi 40 kategoride 12.311 CAD modeli; 9.843'ü eğitim, 2.468'i test için ayrılır. Altyazıda eğitim sayısı 9.833 olarak geçiyor; toplamın 12.311 etmesi için bu sayı 9.843 olmalıdır (python ile kontrol edildi).

### 3.10 Sonuçlar

Şekil sınıflandırma tablosu (ekrandan, 00:50:00):

| Grup | Yöntem | z/z | z/SO(3) | SO(3)/SO(3) |
|---|---|---|---|---|
| Dönmeye duyarlı | PointNet (2017) | 89.2 | 16.4 | 75.5 |
| Dönmeye duyarlı | PointNet++ (2017) | 89.3 | 28.6 | 85.0 |
| Dönmeye duyarlı | PointNet++ pc+n (2017) | 91.8 | 18.4 | 77.4 |
| Dönmeye duyarlı | DGCNN (2019) | 92.2 | 20.6 | 81.1 |
| Dönmeye eşdeğer | TFN (2018) | 88.5 | 85.3 | 87.6 |
| Dönmeye eşdeğer | TFN-NL (2021) | 89.7 | 89.7 | 89.7 |
| Dönmeye eşdeğer | VN-DGCNN (2021) | 89.5 | 89.5 | 90.2 |
| Dönmeye eşdeğer | SVNet-DGCNN (2022) | 90.3 | 90.3 | 90.0 |
| Dönmeye değişmez | SF-CNN (2019) | 91.4 | 84.8 | 90.1 |
| Dönmeye değişmez | RI-CNN (2019) | 86.5 | 86.4 | 86.4 |
| Dönmeye değişmez | RI-GCN (2020) | 89.5 | 89.5 | 89.5 |
| Dönmeye değişmez | AECNN (2020) | 91.0 | 91.0 | 91.0 |
| Dönmeye değişmez | SGMNet (2021) | 90.0 | 90.0 | 90.0 |
| Dönmeye değişmez | Li et al. (2021) | 90.2 | 90.2 | 90.2 |
| Dönmeye değişmez | PaRI-Conv (2022) | 91.4 | 91.4 | 91.4 |
| Dönmeye değişmez | OrientedMP (2022) | 88.4 | 88.4 | 88.9 |
| Dönmeye değişmez | PaRot (2023) | 90.9 | 91.0 | 90.8 |
| Dönmeye değişmez | Önerilen (Ours) | 91.6 | 91.6 | 91.5 |

z/z'de bütün gruplar iyi sonuç verir. z/SO(3)'te dönmeye duyarlı yöntemler 16-28 aralığına düşer, çünkü dönüşüme çok duyarlıdırlar. SO(3)/SO(3)'te dönmeye duyarlı yöntemler kısmen toparlanır ama z/z düzeyine çıkamaz. Önerilen yöntem üç senaryoda da yaklaşık 91,5 düzeyinde kalır.

Parça bölütleme tablosunda önerilen yöntem z/SO(3)'te sınıf mIoU 80.1 ve örnek mIoU 84.0, SO(3)/SO(3)'te 80.0 ve 83.8 verir. Aynı tabloda PointNet z/SO(3)'te 37.8, DGCNN 37.4 sınıf mIoU'da kalır (ekrandan, 00:55:00). Döndürülmüş uçak örneğinde burun, kanatlar ve kuyruk yine doğru bölütlenmiştir.

### 3.11 Öğrencinin uygulaması

ModelNet40'ın resmî kaynağına erişilemediği için öğrenci veriyi başka bir projenin paylaştığı kopyadan aldı. Önce DGCNN'i 25 epok eğitti; z/z'de yaklaşık %91,6 doğruluk aldı, döndürülmüş testlerde başarı çok düştü. Ardından LocoTrans'ı A100 GPU'da 10 epokluk kısa bir eğitimle (makalede yaklaşık 300 epok) denedi; z/z, z/SO(3) ve SO(3)/SO(3) için sırasıyla yaklaşık %59, %43 ve %62 sonuç aldı. Öğrenciye göre epok sayısının çok düşük olmasına rağmen dönmeyle düşüşün sınırlı kalması, beklenen davranışı gösteriyordu.

## 4. Görüntü İyileştirme için Renk Kayması Tahmini ve Düzeltme

Üçüncü sunumun makalesi CVPR 2024'te yayımlanan "Color Shift Estimation-and-Correction for Image Enhancement" çalışmasıdır. Kameralarda ve mobil cihazlarda aşırı pozlanmış (over-exposed, aşırı açık) ve az pozlanmış (under-exposed, aşırı karanlık) fotoğraflar hâlâ tam çözülememiş bir sorundur.

### 4.1 Makalenin katkısı

Makale, renk dağılımını ve kaymalarını modelleyerek hem aşırı hem az pozlanmış bölgeleri birlikte iyileştirmeye çalışır. Histogram eşitleme, gama düzeltme ya da yalnız aşırı pozlamayı düzelten yöntemler gibi klasik çözümler genelde tek yönlüdür: görüntü çok karanlıksa açar, çok açıksa karartır. Bu makalenin katkısı bağlamsaldır: mekânsal olarak nerede ne olduğuna bakıp her bölgenin karartılması mı aydınlatılması mı gerektiğine karar verir. Yani iki yöne birlikte bakar.

İki ana bileşen vardır:

- Color Shift Estimation (COSE): hangi bölgenin ne yapılacağına, yani kaymanın yönüne karar verir.
- Color Modulation (COMO): ne kadar düzeltme yapılacağına karar verir.

Makaledeki bir görselde girdi görüntüsü ve modelin adım adım uygulanmasıyla çıkan sonuçlar gösterilir; yeşil işaretli kısımlar az pozlanmış bölgeleri temsil eder.

### 4.2 Veri setleri ve ölçütler

Slayttaki veri kümeleri (ekrandan, 01:15:00):

- LCDP: eğitim için 1.415, doğrulama için 100 ve test için 218 görüntü. Görüntüler ya aşırı ya az pozlamalıdır; pozlama değerleri $\{-1.5\,\text{EV}, -1\,\text{EV}, 0\,\text{EV}, +1\,\text{EV}, +1.5\,\text{EV}\}$ koleksiyonundandır ve uzmanların rötuşladığı görüntüler zemin gerçeği (ground truth) olarak kullanılır.
- MSEC: 17.675 eğitim, 750 doğrulama ve 5.905 test görüntüsü. Yöntemin genelleme yeteneğini test etmek için kullanılır.

Öğrencinin anlatımına göre MSEC daha büyük ölçeklidir ve pozlamayı çiftler (pair) hâlinde içerir. Makalede üç değerlendirme ölçütü kullanılır: PSNR ve SSIM fotoğraf kalitesini, üçüncü ölçüt ise renk doğruluğunu ölçer. <!-- BELİRSİZ: Üçüncü ölçüt altyazıda "RMRS, yani ortalama hata miktarı" diye geçiyor; adı karelerden doğrulanamadı. -->

### 4.3 Genel mimari

Model U-Net tabanlıdır. Öğrencinin anlatımıyla U-Net kum saatine benzer; katman sayısı arttıkça alıcı alan (receptive field) büyür, model yerel ayrıntılara takılmadan daha global öznitelik çıkarabilir. Bu yüzden daha çok katman genelde daha iyi sonuç verir.

### 4.4 COSE modülü

Slayttaki diyagram şöyledir (ekrandan, 01:20:00):

```text
Pseudo Normal Feature F_N        (B x 3 x H x W) --+
Brightened/Darkened Feature F_B/F_D (B x 3 x H x W) --+--> Concat (B x 6 x H x W)
   Concat --> Position Convolution   --> Spatial Offsets   Δp_n  (B x 2N x H x W)
   Concat --> Color Convolution      --> Color Offsets     Δc_n  (B x 3N x H x W)
   Concat --> Modulation Convolution --> Modulation Scalar Δm_n  (B x N x H x W)
   F_N, Δp_n, Δc_n, Δm_n --> Color Space Deformable Convolution
   --> Brighten/Darken Offset O_B / O_D (B x 3 x H x W)
```

Modül, deforme edilebilir konvolüsyon ağı (deformable convolution network) kullanır. Konum konvolüsyonu bölgenin mekânsal olarak nerede olduğunu, renk konvolüsyonu hangi renkte olduğunu kodlar. Öğrenciye göre literatürdeki çalışmalar genelde tek bir bilgiye bakarken burada hem konuma hem renge bakılarak ofsetler üretilir. Bu ofsetler aydınlatma ya da karartma yönünde olabilir, ama nihai karar burada verilmez; COSE yalnız "burası aydınlatılmalı, şurası karartılmalı" tahmini yapar.

### 4.5 COMO modülü

COSE'den çıkan ofsetler ve girdi görüntüsünün aydınlatılmış ve karartılmış hâlleri COMO modülüne girer. Modül çapraz dikkat (cross-attention) mekanizmasıyla, transpoz ve normalizasyon gibi işlemlerle görüntü üzerinde değişiklikleri yapar ve çıktı görüntüsünü verir. Öğrencinin verdiği örnekte, aşırı aydınlatılmış bir görüntüde bir kişinin dizinde parlamalar vardır; COSE bu bölgenin konum açısından düzeltilmesi gerektiğini, COMO ise ne düzeyde düzeltileceğini belirler.

### 4.6 Kayıp fonksiyonları ve ablasyon

Makale tek bir kayıp fonksiyonu seçmek yerine birkaçını denemiştir:

- VGG tabanlı algısal kayıp: algısal kaliteyi artırır.
- Kosinüs benzerliği: renk tutarlılığına bakar.
- SSIM: görüntünün yapısına bakar.

Ablasyon tablosunda COSE'nin konum, renk ve modülasyon bileşenleri tek tek çıkarılıp eklenmiş, kayıplar değiştirilmiştir. Konum ve modülasyon birlikte kullanıldığında iyi sonuç alınmış, renk eklendiğinde fark çok küçük kalmıştır. Öğrenci bunu, literatürdeki çoğu çalışmanın yalnız renge bakması, bu makalenin ise bağlama da bakması ile ilişkilendirdi. Kayıplarda VGG daha iyi sonuç vermiş, SSIM eklenince sonuçlar düşmüştür. Genel karşılaştırmada yöntem Retinexformer gibi önceki yöntemlerden PSNR ve SSIM'de biraz daha iyi sonuç vermiştir. <!-- BELİRSİZ: Karşılaştırılan diğer yöntemlerin adları altyazıda bozuk geçiyor ("MSX, SJM"); karelerden doğrulanamadı. -->

### 4.7 Sınırlılık

Makalenin belirttiği sınırlılık slaytta şöyledir: tam piksel doygunluğu olan aşırı pozlu bölgeler (a), modelin renk dağılımını kestirememesine ve orijinal tonları geri getirememesine neden olabilir (b) (ekrandan, 01:30:00). Öğrencinin anlattığı örnekte zaten koyu olan bir yanak bölgesi model tarafından daha da koyulaştırılmıştır; o bölgenin yeniden tonlanmaya ihtiyacı olmadığını model kestirememiştir.

### 4.8 Öğrencinin uygulaması

Öğrenci makalenin kodunu doğrudan kullanmak yerine COSE ve COMO modüllerini kendisi yeniden yazdı. Kayıp olarak VGG'yi, COSE'de en iyi sonucu veren konum ve modülasyon bileşenlerini seçti ve U-Net omurgayı daha az katmanlı, daha küçük bir modelle değiştirdi. Katman sayısı azalınca sonuçların düştüğünü gözledi; bu, U-Net derinliğinin başarıya katkısını gösteriyordu. MSEC'teki sonuç LCDP'dekinden biraz daha iyi çıktı.

## 5. S2VNet: Kümeleme Yayılımıyla Evrensel Medikal Görüntü Bölütleme

Dördüncü sunumun makalesi "Clustering Propagation for Universal Medical Image Segmentation" başlığını taşır; önerilen model S2VNet (Slice-to-Volume Network) adını alır.

### 5.1 Motivasyon ve hedefler

Bölütleme modelleri kullanıcıyla etkileşimlerine göre ikiye ayrılır:

- Otomatik yöntemler: görüntü modele verilir, model doğrudan bölütleme maskelerini üretir.
- Etkileşimli yöntemler: kullanıcıdan alınan tıklama ya da işaretlenen kutu gibi girdilerle bölütleme yönlendirilir.

Bu iki yöntem ayrı araştırma kolları oluşturur ve ikisini birden yapabilen az sayıda model vardır. Ayrıca BT (CT) ve MR gibi medikal görüntüler 3B'dir. 3B ağlar yüksek performans verse de işlem karmaşıklığı nedeniyle uzun sürer ve çok bellek ister. 2B ağlar hızlıdır ama dilimler arasındaki bağlam kaybolur: bir dilimde belli bir bölgede böbrek varsa, sonraki dilimde de aynı bölgede olması beklenir; dilimler ayrı ayrı işlenince bu bilgi kaybolur. Son olarak mevcut etkileşimli yöntemler genellikle tek bir ön plan sınıfıyla çalışır. Bir BT diliminde mide, bağırsak ve böbrek aynı anda bulunabilir; tek sınıflı bir modelle her organ için ayrı model gerekir.

Slayttaki özet (ekrandan, 01:35:00):

| Sorun | Hedef |
|---|---|
| Tam otomatik ve etkileşimli bölütleme için ayrı model ihtiyacı | Otomatik ve etkileşimli model |
| 3B ağların büyüklüğü / 2B ağlardaki bağlam kaybı | 2B ağlarda bağlam aktarımı |
| Mevcut etkileşimli yöntemlerin genellikle tek sınıfla sınırlı kalması | Çoklu sınıf etkileşimi |

### 5.2 Temel fikir

Her dilim 2B yöntemlerle bölütlenir; bu, sürecin hızlı olmasını sağlar. Dilimler bölütlenirken kümeleme tabanlı bir yöntem kullanılır: K-means çapraz dikkat (K-means cross-attention) ile her nesne için bir küme merkezi belirlenir. Bu merkezler sonraki dilime aktarılarak 3B bağlam korunur.

İlk dilimde küme merkezlerinin nasıl başlatıldığına göre model iki biçimde çalışır:

- Merkezler kullanıcı tıklamalarıyla başlatılırsa etkileşimli çalışır.
- Merkezler rastgele ya da boş başlatılırsa otomatik çalışır.

### 5.3 Mimari

Model, MaskFormer mimarisi üzerine kurulur. <!-- BELİRSİZ: Öğrenci mimarinin 2022'de çıktığını söyledi ve adı altyazıda bozuk geçiyor; 2022 tarihi büyük olasılıkla Mask2Former'a işaret eder. --> MaskFormer'da görüntü bir omurgaya (backbone) verilir ve çok ölçekli öznitelikler çıkarılır. Bu öznitelikler, ayrıca sorgu öznitelikleri (query features) alan bir Transformer kod çözücüye girer. Kod çözücü çıktısı ile çok ölçekli öznitelikler birleştirilerek bölütleme maskeleri elde edilir.

S2VNet bu yapıda iki değişiklik yapar:

1. Kod çözücüye giden sorgu öznitelikleri kullanıcı tıklamalarından başlatılabilir. Tıklamalar "click feature sampling" bloğunda işlenir: bu blok, tıklamaların konumuna göre omurganın çıkardığı öznitelikleri örnekler ve küme merkezleriyle uyumlu boyuta getirir.
2. Kod çözücüdeki standart çapraz dikkat modülleri yerine K-means çapraz dikkat kullanılır; böylece çıktılar küme merkezlerine karşılık gelir.

Dilimler arası geçişte bir dilim bölütlenince kod çözücünün çıkışında küme merkezleri elde edilir. Bu merkezler sonraki dilim için sorgu özniteliği olarak verilir; ikinci dilimden çıkan merkezler üçüncü dilime verilir ve bağlam hacim boyunca taşınır.

### 5.4 Tekrarlamalı küme merkezi birleştirme

Merkezler aktarılırken yalnız bir önceki dilimin değil, o ana kadarki bütün dilimlerin merkez bilgisi birleştirilir. Slayttaki tanımlar (ekrandan, 01:40:00):

- $H^{t-1}$: $t-1$. dilime kadar aktarılan bilgi.
- $\hat{C}^t$: $t$. dilimde elde edilen küme merkezi.

Slayttaki diyagramın akışı:

```text
V_t (t. dilim görüntüsü) + C^t (girdi merkezleri) --> Slice-wise segmenter --> Ĉ^t (+ maske)
Ĉ^t ile H^(t-1) birleştirilir (C) --> self attn. --> H^t
Ĉ^t ve H^(t-1) --> cross attn. --> C^(t+1)  (sonraki dilimin girdi merkezleri)
V_(t+1) + C^(t+1) --> Slice-wise segmenter --> Ĉ^(t+1) ... (aynı adımlar)
```

Birleştirmede $\hat{C}^t$ ile $H$ matrisi önce üst üste eklenir (concatenation), sonra self-attention bloğundan geçirilerek boyutun aynı kalması sağlanır. Böylece önceki bütün dilimlerden gelen küme merkezi bilgisi hacim boyunca korunur. Makalenin adı da buradan gelir: "clustering" küme merkezlerinin bulunmasını, "propagation" bu merkezlerin hacim boyunca aktarılmasını anlatır.

### 5.5 Veri setleri

- WORD: BT görüntüleri, 16 sınıf; 100 eğitim, 20 doğrulama, 30 test görüntüsü.
- BTCV: BT görüntüleri, 13 sınıf. Eğitim setinde 30 görüntü vardır; test maskeleri paylaşılmadığı için bu 30 görüntü 24 eğitim ve 6 test olarak bölünmüştür.
- AMOS: hem BT hem MR, 15 sınıf. BT için 200 eğitim, 100 doğrulama, 200 test; MR için 40 eğitim, 20 doğrulama, 40 test görüntüsü. BT ve MR için ayrı eğitim ve test yapılmıştır.

### 5.6 Sonuçlar

Model otomatik ve etkileşimli olarak iki kategoride test edilmiştir. Raporlanan ölçüt Dice skorudur (DSC); ayrıca Hausdorff mesafesi (HD95) verilmiştir.

> **Ek bilgi (derste anlatılmadı):** Dice skoru, tahmin edilen maske $A$ ile gerçek maske $B$ için $\text{DSC} = \dfrac{2\,|A \cap B|}{|A| + |B|}$ biçiminde tanımlanır; 1'e yakın olması iyidir. HD95, iki maskenin sınır noktaları arasındaki mesafelerin yüzde 95'lik dilimidir; küçük olması sınırların daha iyi örtüştüğünü gösterir.

WORD tablosundan seçilmiş değerler (ekrandan, 01:45:00):

| Kurulum | Yöntem | HD95 (düşük iyi) | DSC (yüksek iyi) |
|---|---|---|---|
| Otomatik | UNETR | 17.34 | 79.77 |
| Otomatik | CoTr | 12.83 | 84.66 |
| Otomatik | Swin UNETR | 14.24 | 84.34 |
| Otomatik | SwinMM | 9.35 | 86.18 |
| Otomatik | S2VNet | 4.64 | 87.36 |
| Etkileşimli | S2VNet | 3.28 | 91.41 |

Otomatik kurulumda S2VNet sınıf bazında üç sınıf dışında en iyi sonucu vermiş, bu üç sınıfta da en iyiye yakın kalmıştır. Etkileşimli kurulumda da test edilen modeller arasında en iyidir. Burada önemli bir nokta vardır: karşılaştırılan etkileşimli modeller tek sınıfla çalıştığı için her sınıf (örneğin böbrek) için ayrı model eğitilmiştir. Buna rağmen bütün sınıflarda çalışan tek bir S2VNet modeli onlardan iyi sonuç vermiştir. Ayrıca etkileşimli kullanım otomatik kullanıma göre daha iyi sonuç vermiştir; bu, kullanıcı etkileşiminin başarıyı artırdığını gösterir.

Model büyüklüğü ve hız karşılaştırması (ekrandan, 01:45:00):

| Yöntem | Bellek (GB) | Dakikada işlenen hacim | HD95 | DSC |
|---|---|---|---|---|
| CoTr | 26 | 0.18 | 12.83 | 84.66 |
| Swin UNETR | 23 | 0.21 | 14.24 | 84.34 |
| SwinMM | 27 | 0.15 | 9.35 | 86.18 |
| Baseline | 11 | 2.69 | 16.63 | 78.67 |
| S2VNet | 14 | 2.33 | 4.64 | 87.36 |

Baseline, her dilimi 2B işleyen ve bağlam aktarmayan basit bir modeldir; diğer üçü 3B modellerdir. S2VNet'in bellek kullanımı baseline'a yakındır ve 3B modellerin yaklaşık yarısıdır (14 / 26 ≈ 0,54). Dakikada işlenen hacim 3B modellerin yaklaşık 11-15 katıdır (2,33 / 0,21 ≈ 11; 2,33 / 0,15 ≈ 15,5; python ile hesaplandı).

BTCV ve AMOS'ta da sonuçlar benzerdir: iki kurulumda da en iyi sonuçlar alınmış, etkileşimli kullanım daha iyi çıkmıştır. AMOS'ta etkileşimli sonuçlar yalnız kendi modelleri için raporlanmış, nedeni makalede belirtilmemiştir.

### 5.7 Öğrencinin uygulaması

Öğrenci yalnız BTCV üzerinde çalıştı ve UNet, Attention UNet ve UNETR modellerini 3B yapılandırmada eğitip S2VNet'in raporladığı sonuçlarla karşılaştırdı. Kendi modelleri arasında en iyisi Attention UNet oldu. Kayıp-epok grafiklerinde Attention UNet ve UNETR'in kaybı hâlâ azalıyordu; eğitim sürdürülseydi daha iyi sonuç alınabilirdi. Safra kesesi dışındaki bütün sınıflarda S2VNet daha yüksek Dice verdi. Görselleştirmede üç model benzer çıktı verdi (ekrandan, 01:50:00); en büyük fark büyük bir organ sınıfındaydı. Orijinal görüntüde kenarda bir bulanıklık vardı; zemin gerçeğinde bu bölge organa dahil edilmemişti ama modeller onu da organa dahil etti.

## 6. FBR: Yüz ve Göz Çevresiyle Esnek Biyometrik Tanıma

Beşinci sunumun makalesi CVPR 2024'ten "Flexible Biometrics Recognition" (FBR) çalışmasıdır. Maske kullanımının yaygınlaşmasıyla yüzün bir kısmının örtüldüğü (occlusion) durumlarda tanıma sorunu önem kazanmıştır.

### 6.1 Problem

Yöntem, göz çevresi (periocular) ve yüz modalitelerini birlikte işler. Veri setindeki her yüzden gözler ayrıca çıkarılır ve "bu gözler bu yüze ait" bilgisi modele öğretilir. Yüz ve göz gömmeleri (embedding) çıkarılarak gözden yüze ve yüzden göze tanıma yapılır; güneş gözlüğü ya da maske olduğunda da benzer doğruluk elde edilmeye çalışılır.

FBR, modalite içi (intra-modality) ve modaliteler arası (inter-modality) eşleştirmeyi tek modelle ele alır; böylece eksik veri olduğunda bile kişi tanınabilir. Öğrencinin örneği: bir kişinin yüzü veri tabanında kayıtlıdır. Kişi daha sonra kameranın önünden maskeyle geçerse, canlı görüntüdeki gözlerinden veri tabanındaki yüzüyle eşleştirme yapılabilir.

### 6.2 Vision Transformer temeli

Vision Transformer görüntüyü $16 \times 16$ piksellik yamalara böler, her yamayı bir token'a çevirir ve çok başlı self-attention bloklarıyla görüntünün bütün bölgeleri arasındaki global ilişkileri yakalar. FBR bu yapının üzerine iki bileşen ekler (ekrandan, 01:55:00):

- MFA-ViT
- MFA (Multimodal Fusion Attention)
- MPT (Multi Prompt Tuning)

### 6.3 MFA: çok modlu füzyon dikkati

MFA, farklı modaliteleri hem kendi içinde hem birbiriyle aynı anda işleyen füzyon dikkat katmanıdır. Üç tür girdi alır: yüzün $16 \times 16$'lık yamaları, sağ ve sol gözün yamaları ve yumuşak öznitelikler (soft attributes). Yumuşak öznitelikler için ek bir veri kullanılmıştır: VGGFace veri seti üzerinde kişinin yaş aralığı, cinsiyeti, gözlüğü olup olmadığı gibi bilgiler bir CSV dosyasında tutulur.

MFA içinde iki işlem vardır:

- DWS-Conv (depthwise separable convolution): her modalitenin yamalarına ayrı ayrı $3 \times 3$ konvolüsyon uygular. Böylece yüzün ve gözlerin dokuları, kenarları ve yerel köşeleri öğrenilir; parametre sayısı azalır ve her modalitenin özgün yapısı korunur.
- DWFC-MSA: kanal başlıklarını bir araya getirerek modaliteler arası hizalamayı sağlar ve çok başlı self-attention ile global bir özet çıkarır.

Öğrencinin özetiyle: DWS-Conv önce yerel bir özet çıkarır, DWFC-MSA bu özetleri global bağlamla birbirine bağlar.

> **Ek bilgi (derste anlatılmadı):** Derinlemesine ayrılabilir konvolüsyon iki adımdan oluşur: her kanala ayrı bir $k \times k$ filtre uygulayan derinlemesine (depthwise) konvolüsyon ve kanalları birleştiren $1 \times 1$ noktasal (pointwise) konvolüsyon. $C_{in}$ girdi ve $C_{out}$ çıktı kanalı için parametre sayısı $k^2 C_{in} C_{out}$ yerine yaklaşık $k^2 C_{in} + C_{in} C_{out}$ olur.

### 6.4 MPT: çok modlu prompt ayarı

Slayttaki maddeler (ekrandan, 02:00:00): Transformer katmanlarına prompt token'lar eklenir, omurga ağırlıkları sabit tutulur (freeze), yalnız prompt'lar optimize edilir. Vision Transformer'ın kendi ağırlıkları hiç değişmediği için işlem gücünden tasarruf edilir. Prompt token'lar yüz, göz çevresi ve öznitelik token'ları arasındaki ilişkiyi yönlendirir ve çok modlu bilgiyi katman katman harmanlar.

### 6.5 Ağ mimarisi

Makalenin Şekil 2'sindeki ağ (ekrandan, 02:05:00):

```text
Girdiler: I_f ∈ R^(112x112) (yüz), I_p ∈ R^(112x112) (göz çevresi), I_a ∈ R^(1x47) (yumuşak öznitelikler)
I_f --> Image Embedding     --> Z_f ∈ R^(1xd)
I_p --> Image Embedding     --> Z_p ∈ R^(1xd)
I_a --> Attribute Embedding --> Z_a ∈ R^(1xd)
[T_0 (CLS), Z_0, P_0] --> Multimodal Fusion Attention Block B_1 --> ... --> Block B_M
--> [T_N,M, Z_N,M, P'_N,M] --> Add --> Joint Embeddings J ∈ R^(1xd)
J --> Softmax --> Y  ;  J --> kayıplar

Bir MFA katmanı F_i:
  girdi --> DWS-Conv ve DWFC-MSA (paralel) --> toplama --> 1x1 Conv & LeakyReLU --> Add & Dropout
  prompt P --> 1x1 Conv + ReLU --> sonraki katmana P'
```

Mavi bloklar görüntü gömmelerini, kırmızı bloklar öznitelik gömmesini gösterir. $T_0$ başlangıç CLS token'ı, $P_0$ ilk prompt token'larıdır. Bu üçlü art arda $M$ adet füzyon dikkat bloğundan geçer ve her blok sonunda güçlendirilmiş token'lar elde edilir. Son aşamada token'lar birleştirilerek ortak gömme vektörü $J$ oluşur. Bu vektör bir kişinin yüzü için parmak izi gibidir: aynı kişinin farklı fotoğraflarının vektörleri birbirine benzer, farklı kişilerinki ayrışır. Tanıma sırasında vektörler arasındaki benzerlikten (kosinüs benzerliği) bir skor üretilir. Göz modalitesi kullanıldığı için skorlar daha geniş bir aralığa yayılır.

> **Ders sonrası not:** Öğrenci ortak gömmenin "1024'e 1024'lük bir vektör" olduğunu söyledi; şekilde $J \in \mathbb{R}^{1 \times d}$ yazar, yani tek satırlık bir vektördür. Büyük olasılıkla $d = 1024$ boyutlu bir vektör kastedildi. Öğrenci, uç cihazlarda benzerlik hesabını hızlandırmak için boyutun 512'ye düşürülebileceğini de önerdi.

### 6.6 Kayıp fonksiyonları

İki tür kayıp kullanılır:

- Büyük marjlı softmax kayıpları: yüz tanımada uzun süredir kullanılan CosFace ve ArcFace türü kayıplar. Yüz için ve göz çevresi için ayrı birer büyük marjlı kayıp vardır.
- Karşıtlık kaybı (contrastive loss): yüzden göze, gözden yüze ve yüzden özniteliklere gibi farklı modalitelerden oluşan pozitif ve negatif çiftleri gömme uzayında ayırır. Çalışmanın asıl katkısı budur.

Toplam kayıp bu kayıpların ağırlıklı toplamıdır ve $\lambda$ hiperparametreleriyle dengelenir. Böylece modalite içi ve modaliteler arası öğrenme güçlendirilir.

Öğrenci uygulama denemesinde veri setinin yaklaşık 2 milyon fotoğraf içerdiğini, kendi GPU'sunda verinin yalnız küçük bir kısmıyla deneme yapabildiğini ve anlamlı bir sonuç alamadığını belirtti.

## 7. Depth Anything: Etiketsiz Büyük Veriyle Monoküler Derinlik Tahmini

Son sunumun makalesi "Depth Anything: Unleashing the Power of Large-Scale Unlabeled Data" başlığını taşır (ekrandan, 02:10:00). Başlığın söylediği gibi, çok sayıda etiketsiz verinin gücüyle başarılı bir model geliştirilmiştir.

### 7.1 Monoküler derinlik tahmini

Model monoküler derinlik tahmini yapar: tek bir 2B görüntüden 3B derinlik haritası çıkarmaya çalışır. Bu zordur, çünkü nesnelerin ve onlara karşılık gelen derinliklerin yalnız tek bir görüntüden bulunması ve her pikselin derinlik değerinin tespit edilmesi gerekir. Derinlik tahmini artırılmış gerçeklik, robotik ve otonom sürüşte kritik öneme sahiptir. Önceki modeller çoğunlukla etiketli veriyle eğitiliyordu; etiketli derinlik verisi sınırlıdır ve belli alanlardaki görüntüleri içerdiği için iyi genelleme sağlamıyordu.

> **Hocanın vurgusu:** Derinliği tek görüntü üzerinden tahmin etmek en zor durumdur; stereo görüntülerle çalışan daha eski yöntemlerde iş daha kolaydı.

### 7.2 Veri motoru ve sözde etiketleme

Elle derinlik etiketi vermek çok pahalıdır. Bu yüzden önce yaklaşık 1,5 milyon etiketli görüntüyle bir öğretmen model eğitilir. Ardından bu öğretmen modelle yaklaşık 62 milyon etiketsiz RGB görüntüye derinlik haritası üretilir. Bu yönteme sözde etiketleme (pseudo-labeling) denir. 62 milyonluk etiketsiz veri 8 farklı veri setinden gelir; gerçek dünya görüntüleri ile simülasyon ve oyun ortamlarından alınan görüntüleri içerdiği için çok geniş bir yelpazeyi kapsar.

### 7.3 Genellemeyi artıran iki strateji

- Veri artırma (perturbation): ileri düzey artırma yöntemleriyle farklı kamera koşullarına ve sahne çeşitliliğine karşı daha dayanıklı bir model elde edilir.
- Yardımcı gözetim (auxiliary supervision): eğitimde yalnız derinlik regresyonu kayıpları değil, yardımcı bir anlamsal gözetim de kullanılır. Böylece derinlik tahmini görüntüdeki nesnelerin yapısıyla daha uyumlu olur ve nesne sınırları daha keskin çizilir.

### 7.4 Başarım ve açık kaynak

Slayttaki maddeler (ekrandan, 02:15:00): NYUv2 ve KITTI veri kümelerinden alınan metrik derinlik bilgileriyle yapılan ince ayar, hem iç hem dış mekân senaryolarında en iyi (state of the art) sonuçları vermiştir. Yazarlar derinlik modellerini ve derinlik koşullu bir ControlNet'i GitHub'da yayımlamıştır; eğitilmiş model Hugging Face üzerinden indirilebilir. Slayttaki görselde aynı ham görüntü için önceki en iyi model MiDaS'ın ve Depth Anything'in derinlik haritaları yan yana verilir; Depth Anything'in haritası daha keskindir.

### 7.5 Mimari

- Veri motoru: 1,5 milyon etiketli görüntüyle 62 milyon etiketsiz görüntüye sözde etiket ekler.
- Kodlayıcı: DINOv2, öz-denetimli (self-supervised) öğrenen bir Vision Transformer. Görüntüyü küçük yamalara bölüp dil modellerindeki gibi sıralı işler; nesneleri, kenarları ve desenleri anlamlandırır.
- Kod çözücü: DPT. Kodlayıcının çıkardığı öznitelikleri derinlik haritasına çevirir; sahnenin genel yapısını ve küçük ayrıntıları birlikte yakalar.

> **Ders sonrası not:** Öğrenci DPT'nin açılımını "Depth Precision Transformer" olarak söyledi; doğrusu büyük olasılıkla "Dense Prediction Transformer"dır.

### 7.6 Modelin yetenekleri

- Göreli derinlik tahmini: hangi nesnenin daha yakın, hangisinin daha uzak olduğunu bulur.
- Metrik derinlik tahmini: nesnenin yaklaşık kaç metre uzakta olduğunu da tahmin eder.
- ControlNet ile birleşim: Stable Diffusion gibi modellerle derinlik koşullu, daha gerçekçi sahneler ve videolar üretilebilir; oyun tasarımı, film çekimi ve görsel efektlerde kullanılabilir.
- Sahne anlama: çıkarılan derinlik haritası nesne algılama gibi başka problemlerde de kullanılabilir.

Video örneklerinde MiDaS'ın derinlik haritalarında ortalarda bulanıklık varken Depth Anything daha keskin haritalar üretmiştir. Bir başka örnekte, bir sosyal medya paylaşımındaki duvara çizilmiş tünel resmi modele verilmiştir; model resmi tünel derinliği olarak değil düz bir duvar olarak algılamıştır. Öğrenci bunu, görmeye dayalı derinlik tahmininin otonom sürüşte LiDAR ve radar gibi pahalı algılayıcılara alternatif olabileceğine bir örnek olarak sundu.

### 7.7 Öğrencinin uygulaması

Öğrenci 62 milyon görüntülük bir eğitimi yapamayacağı için yaklaşık 1500 görüntülük NYU veri setiyle kendi monoküler derinlik modelini kurmaya çalıştı. Basit bir CNN başarısız oldu; daha uzun eğitimde sonuçlar daha da bozuldu. Ardından önceden eğitilmiş ResNet-18 ağırlıklarıyla ince ayar yaptı. Slayta göre bu model ResNet-18'in kodlayıcı katmanlarıyla öznitelik çıkarır, ardından darboğaz (bottleneck) ve kod çözücü katmanlarıyla derinlik haritası üretir; kod çözücü yukarı örnekleme (upsampling) ve skip bağlantıları kullanır. Düzenleme için dropout ve birleşik bir kayıp (L1, gradyan, ölçek bağımsız ve SSIM kayıpları) kullanılmıştır (ekrandan, 02:25:00). Model nesnelerin yakın ya da uzak olduğunu ayırabildi, ama sınırlar bulanık kaldı.

Sunumun sonunda aynı ekibin CVPR 2025'te kabul edilen Video Depth Anything çalışmasından söz edildi: Depth Anything'den sonra Depth Anything V2, ardından uzun videolarda (yaklaşık 1,5-2 dakika) tutarlı derinlik tahmini yapan Video Depth Anything gelmiştir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:29:03): 3DInAction yönteminde sabit kamera olma zorunluluğu var mıdır?

> **Cevap (derste hoca verdi):** Evet. Kamera hareketsiz olmalı, sahnede hareket eden tek şey hareketi tahmin edilmeye çalışılan nesne olmalıdır. Kamera hareket ederse arka plan da hareket eder ve yöntem nesnenin hareketini ayıramaz. Ayrıca yöntem çok ciddi hesaplama gücü gerektirir.

**Soru 2** (derste sözlü, 01:19:24): Renk kayması makalesinde "pseudo normal feature" olarak gösterilen girdi, problemli fotoğrafın normal kontrastlı hâli gibi görünüyor. Bu öznitelik nasıl üretilir?

> **Cevap (derste verilen):** Öğrenciye göre bu girdi ayrıca işlenmiş bir görüntü değildir; asıl fotoğrafın konum ve renk gibi özelliklerini bir öznitelik haritasında toplayan bir matris yapısıdır. Aydınlatılmış/karartılmış öznitelikle birleştirilip ofset üretiminde kullanılır. <!-- BELİRSİZ: Cevap derste net verilmedi; öğrenci bunu makalede yeniden kontrol edeceğini söyledi. -->

**Soru 3** (derste sözlü, 01:30:15): Renk kayması yönteminde giriş görüntüsü çok aydınlık ya da çok karanlıktır. Yöntemi uygulayabilmek için doğru pozlanmış görüntüye de ihtiyaç var mıdır; bu görüntü yalnız PSNR gibi ölçütlerle karşılaştırma için mi, yoksa modelin girdisi olarak da mı kullanılır?

> **Cevap (derste verilen):** Karşılaştırma ve PSNR hesabı için doğru görüntü elbette gerekir. Öğrenci, makalenin bu görüntüyü modelin girdisi olarak da kullandığını söyledi. Hoca, doğru görüntünün girdi olarak gerekmesinin yöntem için bir dezavantaj olacağını belirtti. <!-- BELİRSİZ: Öğrenci bu noktayı makalede yeniden kontrol edeceğini söyledi; kesin cevap derste verilmedi. -->

**Soru 4** (derste sözlü, 01:40:03): S2VNet'teki "slice-wise segmenter" da kümeleme mantığıyla mı çalışır?

> **Cevap (derste verilen):** Evet. Segmenter'a önceki dilimden gelen küme merkezleri ve o dilimin görüntüsü girer; çıkışta segmentasyon maskesi ve o dilimin küme merkezleri elde edilir. Hocanın özetiyle, önceki dilimden gelen küme merkezi bilgisi, sonraki dilimde piksellerin hangi kümeye ait olduğunu bulmak için kullanılır.

**Soru 5** (derste sözlü, 01:48:42): S2VNet karşılaştırma tablosundaki değerler hangi ölçüttür ve hangi model daha iyidir?

> **Cevap (derste verilen):** Değerler Dice skorlarıdır. Safra kesesi dışındaki bütün raporlanan sınıflarda S2VNet, öğrencinin eğittiği 3B UNet, Attention UNet ve UNETR modellerinden daha yüksek Dice vermiştir.

## Dersin Toparlaması

Bu derste altı öğrenci sunumu, bilgisayarla görmenin farklı alanlarındaki güncel yaklaşımları bir araya getirdi. İki sunum 3B nokta bulutlarına ayrıldı: 3DInAction, zaman içinde izlenen yerel yamalarla (T-patch) kare düzeyinde hareket tanıma yapar; LocoTrans, her noktada kurulan yerel tutarlı referans çerçeveleriyle dönmeye karşı değişmez temsiller üretir. Renk kayması makalesi, pozlama hatalarını konum ve renk bilgisini birlikte kullanarak iki yönlü düzeltir. S2VNet, 2B dilim bölütlemesi yapıp küme merkezlerini dilimden dilime taşıyarak 3B bağlamı korur ve hem otomatik hem etkileşimli çalışır. FBR, yüz ve göz çevresini prompt tuning ve karşıtlık kaybıyla ortak bir gömme uzayında eşler. Depth Anything ise öğretmen-öğrenci sözde etiketlemesiyle milyonlarca etiketsiz görüntüden yararlanarak tek görüntüden derinlik tahmininde güçlü bir genelleme sağlar.

Hocanın soruları, her yöntemin varsayımlarını (sabit kamera), girdilerini (doğru pozlanmış görüntü gerekip gerekmediği) ve başarısının kaynağını (dilimler arası bilgi aktarımı) sorgulamanın önemini gösterdi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
