# Ders 9 Çalışma Özeti

## Genel Konular

- Dersin yapısı: öğrenci makale sunumları
  - Bu derste altı öğrenci güncel bir bilgisayarla görme makalesini (çoğu CVPR 2024) ve varsa makaleyle ilgili kendi uygulamasını sundu. Hoca sunumların arasında sorular sorarak yöntemlerin varsayımlarını ve girdilerini netleştirdi.
- 3DInAction: 3B nokta bulutlarında insan hareketi tanıma
  - 3B nokta bulutu, nesneleri ve insanları binlerce ya da milyonlarca $(x, y, z)$ noktasıyla temsil eder. Avantajları: gerçek derinlik bilgisi, karmaşık pozları (el-gövde örtüşmesi gibi) daha iyi ayırma, yüzey geometrisini yansıtma, ışıktan bağımsızlık (LiDAR, derinlik kamerası), robotik ve otomasyona uygunluk.
  - Zorlukları: yapısızlık (düzenli ızgara yok), nokta sırasının değişmesi (permütasyon), değişken nokta sayısı ve zamansal takibin zorluğu.
  - İlgili çalışmalar: statik nokta bulutu öğrenme (PointNet, PointNet++, DGCNN, SetTransformer) tek kareyle çalışır; zamansal nokta bulutu öğrenme (PSTNet, MeteorNet, P4Transformer) çoğunlukla klip düzeyinde tahmin yapar. 3DInAction her kare için ayrı tahmin yapar (ekrandan, 00:15:00).
  - T-patch: bir başlangıç noktası $x^0$ seçilir, k en yakın komşusuyla bir yama oluşturulur, yamanın merkezine en yakın noktalar sonraki karede aranır ve yama zaman boyunca izlenir (ekrandan, 00:20:00).
  - T-patch çökmesi: farklı başlangıç noktalarından çıkan yamalar zamanla aynı noktaya yakınsayabilir. Çözüm: gürültü (jitter) eklemek ve yamaları hem ileri hem geri zaman yönünde (çift yönlü) oluşturmak.
  - Ardışık düzen: T-patch çıkarma, her yama için paylaşılan ağırlıklı bir ağla (T-patch net) öznitelik vektörü, hiyerarşik birleştirme ve havuzlama, tam bağlantılı katmanla kare başına sınıf tahmini.
  - Veri setleri: IKEA ASM (mobilya montajı, 33 eylem sınıfı, kare düzeyinde etiket), DFAUST (14 eylem sınıfı), MSR-Action3D (20 sınıf, klip düzeyinde etiket). MSR-Action3D'de yöntem mevcut yöntemlerle benzer sonuç verdi (ekrandan, 00:25:00).
- LocoTrans: dönmeye karşı değişmez nokta bulutu analizi için yerel tutarlı dönüşüm öğrenme
  - Aynı nesne farklı yönlerden tarandığında klasik yöntemlerin başarısı düşer. Amaç, nesne döndürülse de aynı öznitelikleri üreten (rotation invariant) temsiller elde etmektir.
  - Üç yaklaşım ailesi: doğrudan nokta bulutu işleyenler (PointNet, PointNet++, DGCNN, Point Transformer; dönmeye duyarlı), dönmeye karşı değişmezliğe dayalı yöntemler (RI-GCN, PRIN gibi; küresel temsile geçerken yerel yapısal bilgiyi kaybeder) ve dönmeye eşdeğer (equivariant) yöntemler (TFN, SE(3)-Transformer gibi; çıktı yönelime bağlı kalır, hesap maliyeti yüksektir) (ekrandan, 00:35:00).
  - Değişmezlik: $\delta(Rp) = \delta(p)$. Eşdeğerlik: $h(Rp) = R\,h(p) = Rv$ (ekrandan, 00:40:00).
  - Her nokta için yerel tutarlı referans çerçevesi (LCRF) kurulur: birbirine dik, birim uzunlukta üç eksen (Gram-Schmidt ortonormalleştirmesi ve açıortay kullanılarak daha simetrik bir çerçeve). Komşu çerçevelerin tutarlılığı için diklik ve tutarlılık kayıpları tanımlanır.
  - Yapı: eşdeğer dal yerel çerçeveleri üretir; değişmez dalda kaybolan göreli poz bilgisi Relative Pose Recovery (RPR) modülüyle geri kazanılır. Komşu öznitelikleri göreli konuma göre yeniden ağırlıklandırılır: $\hat{x}_j = W_j(\mathcal{F}_r^j)\,x_j$, $x'_r = \max_{j \in \mathcal{N}(x_r)} \phi(x_r, \hat{x}_j - x_r)$ (ekrandan, 00:45:00).
  - Test senaryoları: z/z, z/SO(3), SO(3)/SO(3) (eğitim/test dönüşümü). Dönmeye duyarlı yöntemler z/SO(3)'te %16-28 düzeyine düşerken önerilen yöntem ModelNet40'ta 91.6 / 91.6 / 91.5 doğruluk verir (ekrandan, 00:50:00).
- Görüntü iyileştirme için renk kayması tahmini ve düzeltme (CVPR 2024)
  - Aşırı pozlanmış (over-exposed) ve az pozlanmış (under-exposed) görüntüleri tek modelle birlikte düzeltmeyi amaçlar. Klasik yöntemler (histogram eşitleme, gama düzeltme) genelde tek yönlüdür.
  - COSE (Color Shift Estimation) modülü: Pseudo normal öznitelik $F_N$ ile aydınlatılmış/karartılmış öznitelik $F_B/F_D$ birleştirilir; konum, renk ve modülasyon konvolüsyonlarıyla uzamsal ofset, renk ofseti ve modülasyon skaleri üretilir; renk uzayında deforme edilebilir konvolüsyonla aydınlatma/karartma ofseti $O_B/O_D$ elde edilir (ekrandan, 01:20:00).
  - COMO (Color Modulation) modülü: ofsetleri ve görüntüyü çapraz dikkat (cross-attention) ile birleştirip ne kadar aydınlatma ya da karartma yapılacağına karar verir. Omurga U-Net tabanlıdır.
  - Veri setleri: LCDP (eğitim 1.415, doğrulama 100, test 218; pozlama değerleri $-1.5$ EV ile $+1.5$ EV arası) ve MSEC (eğitim 17.675, doğrulama 750, test 5.905) (ekrandan, 01:15:00).
  - Kayıp fonksiyonu denemeleri: VGG (algısal kalite), kosinüs benzerliği (renk tutarlılığı), SSIM (yapısal benzerlik). Sınırlılık: tam piksel doygunluğu olan aşırı pozlu bölgelerde orijinal tonlar geri getirilemeyebilir (ekrandan, 01:30:00).
- S2VNet: kümeleme yayılımıyla evrensel medikal görüntü bölütleme
  - Sorunlar: otomatik ve etkileşimli bölütleme için ayrı model gereksinimi, 3B ağların büyüklüğü / 2B ağlarda dilimler arası bağlam kaybı, etkileşimli yöntemlerin tek sınıfla sınırlı kalması (ekrandan, 01:35:00).
  - Fikir: her dilim 2B olarak bölütlenir; K-means çapraz dikkat ile her nesne için küme merkezi bulunur; merkezler sonraki dilime sorgu (query) olarak aktarılır. İlk dilimde merkezler kullanıcı tıklamalarıyla başlatılırsa model etkileşimli, rastgele/boş başlatılırsa otomatik çalışır.
  - Tekrarlamalı küme merkezi birleştirme: $H^{t-1}$ ($t-1$. dilime kadar biriken bilgi) ile $\hat{C}^t$ ($t$. dilimde elde edilen merkezler) birleştirilip self-attention'dan geçirilir; cross-attention ile sonraki dilimin girdi merkezleri $C^{t+1}$ üretilir (ekrandan, 01:40:00).
  - WORD veri setinde S2VNet otomatik kurulumda ortalama HD95 4.64 ve DSC 87.36, etkileşimli kurulumda HD95 3.28 ve DSC 91.41 verir; 3B modellere göre yaklaşık yarı bellek (14 GB) ve dakikada çok daha fazla hacim (2.33) işler (ekrandan, 01:45:00).
- FBR: esnek biyometrik tanıma (yüz ve göz çevresi, CVPR 2024)
  - Maske ya da güneş gözlüğü gibi örtüşmelerde yüz ile göz çevresi (periocular) arasında modalite içi ve modaliteler arası eşleştirmeyi tek modelle yapar.
  - MFA (Multimodal Fusion Attention): yüz ($112 \times 112$), göz çevresi ($112 \times 112$) ve 47 boyutlu yumuşak öznitelik (soft attribute) girdileri; DWS-Conv ile yerel, DWFC-MSA ile global işleme (ekrandan, 02:05:00).
  - MPT (Multimodal Prompt Tuning): omurga ağırlıkları dondurulur, yalnız prompt token'lar eğitilir (ekrandan, 02:00:00).
  - Kayıplar: büyük marjlı yüz kaybı, büyük marjlı göz çevresi kaybı ve yüz-göz çevresi-öznitelik karşıtlık (contrastive) kaybı; toplam kayıp ağırlıklı toplamdır.
- Depth Anything: büyük ölçekli etiketsiz veriyle tek görüntüden derinlik tahmini
  - Monoküler derinlik tahmini, tek bir 2B görüntüden her pikselin derinliğini bulmaya çalışır.
  - Veri motoru: yaklaşık 1,5 milyon etiketli görüntüyle bir öğretmen model eğitilir; bu modelle yaklaşık 62 milyon etiketsiz görüntüye sözde etiket (pseudo-label) üretilir.
  - Güçlü veri artırma (perturbation) ve yardımcı anlamsal gözetim (auxiliary semantic supervision) genellemeyi ve nesne sınırlarının keskinliğini artırır.
  - Mimari: DINOv2 (öz-denetimli ViT) kodlayıcı, DPT kod çözücü. Göreli ve metrik derinlik tahmini; NYUv2 ve KITTI ile ince ayar; MiDaS'a göre daha keskin derinlik haritaları (ekrandan, 02:15:00).
  - Öğrenci uygulaması: yaklaşık 1500 görüntülük NYU verisiyle önce basit bir CNN, sonra önceden eğitilmiş ResNet-18 kodlayıcılı, skip bağlantılı ve birleşik kayıplı (L1, gradyan, ölçek bağımsız, SSIM) bir model (ekrandan, 02:25:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Hareket tanımada sabit kamera varsayımı
  - Hoca, 3DInAction için kameranın sabit olması gerektiğini, yalnız odaklanılan nesnenin hareket etmesi gerektiğini vurguladı. Kamera hareket ederse arka plan da hareket eder ve yöntem nesne hareketini ayıramaz. Yöntem ayrıca yüksek hesaplama gücü gerektirir.
- Yöntemin girdisi ile değerlendirme verisinin ayrılması
  - Renk kayması makalesinde hoca, doğru pozlanmış görüntünün yalnız PSNR gibi ölçütlerle karşılaştırma için mi, yoksa modelin girdisi olarak da mı kullanıldığını sordu. Doğru görüntü girdi olarak gerekiyorsa bunun gerçek kullanımda bir dezavantaj olacağını belirtti.
- 2B işleyip 3B bağlam taşımak
  - S2VNet için hoca, işlem 2B yapılsa da bir önceki dilimden küme merkezi aktarıldığı için yöntemin bir ölçüde 3B gibi çalıştığını ve yüksek başarının büyük olasılıkla bu bilgi aktarımından geldiğini söyledi.
- Tek görüntüden derinlik en zor durumdur
  - Hoca, derinliği tek görüntüden tahmin etmenin en zor durum olduğunu, stereo yöntemlerde işin daha kolay olduğunu belirtti.

## Kısa Tekrar Notları

- Nokta bulutu zorlukları: yapısızlık, permütasyon, değişken nokta sayısı, zamansal takip.
- 3DInAction: T-patch'lerle kare düzeyinde eylem tanıma; çökme sorunu gürültü ve çift yönlü yamalarla azaltılır.
- Değişmezlik $\delta(Rp)=\delta(p)$, eşdeğerlik $h(Rp)=R\,h(p)$.
- LocoTrans: her noktaya yerel tutarlı referans çerçevesi; eşdeğer dal + değişmez dal + RPR.
- z/SO(3) testi dönmeye duyarlı modelleri çökertir; dönmeye değişmez modeller yaklaşık sabit kalır.
- Renk kayması makalesi: COSE ofset tahmin eder, COMO ne kadar düzeltileceğine karar verir; U-Net omurga.
- S2VNet: dilim başına 2B bölütleme, küme merkezlerinin dilimden dilime aktarımı, tıklamayla etkileşimli ya da otomatik çalışma.
- Medikal bölütleme ölçütleri: Dice (DSC, yüksek iyi) ve HD95 (düşük iyi).
- FBR: yüz + göz çevresi + yumuşak öznitelik; MFA ve prompt tuning; karşıtlık kaybı.
- Depth Anything: öğretmen-öğrenci sözde etiketleme, 62 milyon etiketsiz görüntü, DINOv2 + DPT.

## Detaylı Açıklamalar

- 3DInAction'da temel yenilik, nokta bulutu dizisinde yerel bölgeleri zaman içinde izleyen T-patch'lerdir. Bir başlangıç noktası seçilir, k-NN ile komşular alınarak bir yama oluşur. Sonraki karede bu yamanın merkezine en yakın noktalar yeni yamayı verir; böylece yerel bir bölgenin hem şekli hem hareketi öğrenilir. Hiyerarşik yapı küçük parçalardan (el hareketi) büyük harekete (yürümek, zıplamak) gider. İskelet çıkarma gibi bir ön bilgi gerektirmez. Farklı yerlerden başlayan yamaların aynı noktaya yakınsaması (T-patch çökmesi), farklı hareketlerin aynı sınıfa atanmasına yol açabilir; makale bunu gürültü ekleyerek ve yamaları ileri ve geri zaman yönünde oluşturarak azaltır. MSR-Action3D sonuçlarında kare sayısı 4'ten 24'e çıktıkça bütün yöntemlerin doğruluğu artar; önerilen yöntem 80.47'den 92.23'e çıkar, diğer yöntemlerle benzer düzeydedir (ekrandan, 00:25:00).
- LocoTrans, nokta bulutunu küresel X, Y, Z eksenleri yerine her noktada tanımlanan yerel çerçevelere göre işler. Bu çerçeve ortonormaldir ve bir dönme matrisi gibi kullanılır; noktalar bu çerçeveye göre normalize edildiği için öznitelikler dönmeden etkilenmez ama yerel ayrıntı korunur. Eşdeğer vektörler araç olarak kullanılır, hedef değişmez temsil üretmektir. Komşu noktaların çerçeveleri birbirine yakın olmalıdır; aksi hâlde bozulma zincirleme yayılır, bu yüzden tutarlılık kaybı eklenir. Parça segmentasyonunda yöntem z/SO(3)'te sınıf mIoU 80.1, örnek mIoU 84.0; SO(3)/SO(3)'te 80.0 ve 83.8 verir (ekrandan, 00:55:00).
- Renk kayması makalesinde fikir, görüntünün hangi bölgesinin aydınlatılıp hangisinin karartılacağına yalnız renge değil konuma (bağlama) da bakarak karar vermektir. Ablasyon çalışmasında konum, renk ve modülasyon bileşenleri ile kayıp fonksiyonları tek tek çıkarılıp eklenerek denenmiştir.
- S2VNet, MaskFormer yapısını iki noktada değiştirir: tıklama öznitelik örneklemesiyle (click feature sampling) sorgu özniteliklerini kullanıcı tıklamalarından başlatabilir ve Transformer kod çözücüdeki cross-attention yerine K-means cross-attention kullanır; böylece çıktılar küme merkezlerine karşılık gelir. Karşılaştırılan etkileşimli modeller tek sınıflı olduğu için her organ için ayrı model eğitilmiştir; buna rağmen tek bir S2VNet modeli daha iyi sonuç vermiştir. Etkileşimli kullanım otomatik kullanıma göre daha iyi sonuç verir.
- Depth Anything'in gücü veri ölçeğinden gelir: etiketli derinlik verisi pahalı ve sınırlı olduğu için önce küçük bir etiketli kümeyle öğretmen model eğitilir, sonra 8 farklı kaynaktan gelen yaklaşık 62 milyon etiketsiz görüntü sözde etiketlenir. Model, duvara çizilmiş bir tünel resmini derinlik olarak değil düz bir duvar olarak algılamıştır; bu, görmeye dayalı derinlik tahmininin otonom sürüşte kullanılabilirliğine bir örnek olarak verildi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
