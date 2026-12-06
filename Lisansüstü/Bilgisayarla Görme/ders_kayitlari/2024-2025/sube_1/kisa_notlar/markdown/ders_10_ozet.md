# Ders 10 Çalışma Özeti

## Genel Konular

- Dersin yapısı: öğrenci proje sunumları
  - Bu derste altı öğrenci güncel bir bilgisayarla görme makalesini ve makaleyle ilgili kendi uygulamasını sundu. Hoca her sunumdan sonra sorular sorarak yöntemlerin ayrıntılarını ve deneylerin anlamlılığını tartıştı.
- Teeth-SEG: ağız içi görüntülerde çok sınıflı diş segmentasyonu
  - Ortodontik tedavi (diş hizası bozukluğu, malokluzyon) için genelde 3B tarama kullanılır; bu pahalıdır. Teeth-SEG 2B görüntüler üzerinde çalışır ve dişi yalnız arka plandan ayırmakla kalmaz, her dişin sınıfını (numarasını) da bulur.
  - IO150K veri kümesi üç kaynaktan oluşur: Challenge80K (1800 adet 3B taramadan elde edilmiş 80 bin görsel), Plaster70K (940 alçı modelden 70 bin görüntü) ve RGB0.8K (800 standart RGB ağız içi fotoğrafı) (ekrandan, 00:25:00). Etiketleme dört ortodontist ve makine desteğiyle birlikte yapılmıştır.
  - Mimari: CLIP tabanlı (Vision Transformer) encoder görüntüden token üretir; ön plan/arka plan ve diş sınıfı bilgisi taşıyan tokenlar transformer katmanlarında dikkat mekanizmasıyla işlenir; çok ölçekli birleştirme (MSA) bloğu ve upscaling ile maskeler elde edilir.
  - İlgili çalışmalar: Mask MCNet, GCN tabanlı çerçeveler, TSegNet ve DArch; bunlar 3B dental modeller üzerinde çalışır (ekrandan, 00:20:00).
  - Sonuç: karşılaştırılan yöntemler (DeepLab, Segmenter, SegFormer, Swin Transformer vb.) yaklaşık %80 ortalama IoU verirken Teeth-SEG yaklaşık %91 ortalama IoU elde etmiştir.
  - Öğrencinin uygulaması: panoramik röntgenlerde SegFormer ile çok sınıflı diş segmentasyonu (ekrandan, 00:15:00); 598 görüntü, her diş için ayrı maske (32 sınıf), 20 epoch; test kümesinde doğruluk 0.94, IoU 0.54.
- Federated Evidential Active Learning (FEAL): tıbbi görüntülerde federe aktif öğrenme
  - Tıbbi veride iki problem: veriler etik/yasal nedenlerle kurumlar arasında paylaşılamaz ve etiketli veri azdır (uzman etiketlemesi pahalıdır).
  - Federe öğrenme (FL) yalnız gizlilik problemini çözer. Federe aktif öğrenme (FAL) her istemcide en bilgilendirici (en belirsiz) örnekleri seçip yalnız onları etiketletir. Ancak mevcut FAL yöntemleri veri dağılımını homojen varsayar; alan kayması (domain shift) altında zayıflar.
  - FEAL, model çıktısını Dirichlet dağılımı parametrelerine (kanıt, evidence) dönüştürür; aleatorik (veri kaynaklı) ve epistemik (model kaynaklı) belirsizliği ayırır, kalibre edilmiş kanıtsal örnekleme ve çeşitlilik gevşetmesiyle örnek seçer, kayba bir kanıt düzenleme terimi ekler.
  - Veri kümeleri: Fed-ISIC, Fed-Camelyon (sınıflandırma), Fed-Polyp, Fed-Prostate, Fed-Fundus (segmentasyon) (ekrandan, 00:40:00). FEAL, 5. turda Fed-Polyp'te tamamen etiketli eğitimi bile geçmiştir (ekrandan, 00:45:00).
- TokenCompose: token düzeyinde denetimle metinden görüntüye diffusion
  - Stable Diffusion birden fazla nesne içeren, gerçekte nadiren bir arada görülen nesneleri anlatan istemlerde nesneleri eksik ya da karışık üretir.
  - TokenCompose eğitim istemindeki isimleri PoS etiketleyici ile bulur, Grounded SAM (Grounding DINO + SAM) ile her isim için ikili segmentasyon maskesi üretir ve U-Net'in çapraz dikkat haritalarını bu maskelerle hizalar (ekrandan, 00:55:00).
  - Kayıplar: klasik LDM kaybına ek olarak $\mathcal{L}_{token}$ (dikkatin nesne bölgesine düşen oranı) ve $\mathcal{L}_{pixel}$ (piksel düzeyinde ikili çapraz entropi) (ekrandan, 01:05:00).
  - Değerlendirme MultiGen benchmark'ı ile yapılır: rastgele seçilen nesne kategorilerinden istem kurulur, üretilen görüntüde kaç kategorinin bulunduğu sayılır.
- Texture-Preserving Diffusion (TPD): sanal giysi deneme (virtual try-on)
  - Klasik try-on boru hattı: segmentasyon, poz tahmini, overlay, warping ve try-on ağı (ekrandan, 01:25:00). Warping sırasında giysi dokusu bozulabilir.
  - TPD warping ve ayrı cross-attention kullanmaz; kişi görüntüsü ile giysi görüntüsünü uzamsal boyutta birleştirip U-Net'in kendi self-attention'ı ile dokuyu aktarır. Giysi bölgesi maskesi ayrıca tahmin edilir (decoupled mask prediction) (ekrandan, 01:30:00).
  - Öğrencinin uygulaması: SPADE generator (SPADE ResBlk blokları) ile deneme (ekrandan, 01:35:00).
- Tıbbi görüntü sınıflandırmada yarı denetimli ve öz denetimli öğrenme karşılaştırması
  - Sınırlı etiketli, bol etiketsiz veri senaryosunda 13 yöntem 4 veri kümesinde aynı donanım ve zaman bütçesiyle karşılaştırılmıştır (ekrandan, 02:00:00).
  - Gerçekçi değerlendirme: doğrulama kümesi etiketli eğitim kümesinden büyük tutulmamalıdır.
  - Sonuç: MixMatch en yüksek medyan kazancı veren ve hiçbir veri kümesinde etiketli-yalnız referanstan belirgin kötü olmayan tek yöntemdir (ekrandan, 02:05:00).
- FedHEAL: alan çarpıklığı altında adil federe öğrenme
  - Alan çarpıklığı (domain skew) iki sorun doğurur: parametre güncelleme çatışması ve model birleştirme önyargısı (ekrandan, 02:15:00).
  - Parametre güncelleme tutarlılığı (PUC): birçok parametre ardışık turlarda aynı yönde güncellenir; tutarlı güncellemeler önemli sayılır, sık yön değiştirenler birleştirmeye katılmaz (ekrandan, 02:20:00).
  - Momentum temelli ağırlık güncelleme: daha büyük değişiklik yapan istemciye daha yüksek ağırlık verilir; global model istemcilere eşit uzaklıkta tutulmaya çalışılır.
  - Yalnız sunucu tarafında çalıştığı için FedAvg, FedProx, Scaffold, MOON gibi yöntemlere eklenebilir ve ortalama doğruluğu artırıp standart sapmayı düşürür (ekrandan, 02:30:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Sınıf karışıklık matrisi
  - Çok sınıflı diş segmentasyonunda hangi dişlerin en çok karıştırıldığını görmek için sınıf karışıklık matrisi üretilmesini önerdi.
- Doğruluğun nasıl hesaplandığı
  - Segmentasyonda doğruluğun hangi IoU eşiğiyle hesaplandığını sordu. Karşılaştırma yapılacaksa makaledeki ölçütle (ör. dengeli çok sınıflı doğruluk) aynı ölçüt kullanılmalıdır.
- Aktif öğrenmenin özü
  - Kritik olan, zor (modelin en emin olmadığı) ve farklı örnekleri uzmana etiketletmektir.
- Örnek sayısı ve deney anlamlılığı
  - On sınıf için toplam 200 görüntü, sınıf başına yaklaşık 20 örnek demektir; bu kadar az veriyle yapılan deney anlamlı değildir, örnek sayısı artırılmalıdır.
- Federe öğrenmenin neden kullanıldığı
  - Tüm veriyle merkezi eğitim her zaman daha başarılıdır. Federe öğrenme, kişisel verilerin korunması nedeniyle verinin hastaneden çıkarılamadığı durumlarda mecburiyetten kullanılır. Karşılaştırmalarda istemci sayısının etkisi de incelenmelidir.
- Sağlıkta etiketleme maliyeti
  - Veri etiketletmek çok pahalıdır ve uzmanlar bu işten kaçınır; bu yüzden az etiketle çalışan yöntemler çok değerlidir.

## Kısa Tekrar Notları

- Semantik segmentasyon her pikseli sınıflandırır; çok sınıflı diş segmentasyonunda her diş numarası ayrı sınıftır.
- IoU = kesişim / birleşim; ortalama IoU tüm sınıfların IoU ortalamasıdır.
- FL: veri istemcide kalır, yalnız ağırlıklar sunucuya gider; FedAvg ağırlıkları ortalar.
- FAL: küçük etiketli başlangıç, belirsizlik skoru, en belirsiz örneklerin etiketlenmesi, model güncelleme, tekrar.
- FEAL: Dirichlet tabanlı kanıtsal model, aleatorik ve epistemik belirsizlik ayrımı.
- Yarı denetimli öğrenme: az etiketli veri + pseudo-label; öz denetimli öğrenme: etiketsiz veriyle ön görevlerle ön eğitim.
- TokenCompose: $\mathcal{L}_{token}$ dikkatin yönünü, $\mathcal{L}_{pixel}$ dikkatin yayılımını düzeltir.
- Stable Diffusion: metin kodlayıcı (CLIP), latent uzayda diffusion, geri diffusion.
- Try-on ölçütleri: FID ve LPIPS düşük, SSIM yüksek olmalı.
- FedHEAL: önemli parametre seçimi (PUC) + momentum temelli ağırlıklandırma; sunucu tarafında çalışır.

## Detaylı Açıklamalar

- **Teeth-SEG ve diş numaralandırması.** Makaledeki tabloda T1'den T16'ya kadar 16 sınıf görülür. Hoca 32 diş olduğu halde neden 16 sınıf olduğunu sordu. Öğrenci üst ve alt çenenin ayrı ele alındığını, bu yüzden aynı numaranın iki çenede kullanıldığını ($16 \times 2 = 32$) açıkladı. Bazı insanlarda 28 diş bulunduğundan bazı sınıflar (ör. T8, T16) veride hiç bulunmayabilir. Veri kümesi üç farklı kaynağın birleşimi olduğu için bazı görüntülerde yalnız alt çene vardır; 3B taramalar 2B görüntülere çevrilmiştir. Teeth-SEG'in farkı, 2B görüntüde hem ön plan/arka plan ayrımı hem de her dişin sınıfı bilgisini birlikte vermesidir.
- **Öğrencinin SegFormer uygulaması.** Kaggle'daki veri kümesi, çoğu veri kümesinden farklı olarak her diş için ayrı etiketlenmiş RGB maskeler ve kategori kimlikleri içeriyordu (598 görüntü). SegFormer görüntüyü parçalara (patch) ayırır, adım adım çözünürlüğü düşürerek çok ölçekli öznitelik haritası çıkarır ve bunlardan maske üretir. Veri %80 eğitim ve %10 test olarak ayrıldı (kalan %10 büyük olasılıkla doğrulama); model 20 epoch eğitildi. Doğrulamada doğruluk 0.94 ve IoU 0.55, testte doğruluk 0.94 ve IoU 0.54 elde edildi. Doğruluk, IoU'su 0.5 eşiğinin üstünde olan tahminler doğru kabul edilerek hesaplandı. <!-- BELİRSİZ: eğitim kaybının adı altyazıda "eküresi" diye bozuk geçiyor; hangi kayıp kullanıldığı anlaşılmıyor. -->
- **Federe öğrenme ve FedAvg.** Sunucu güncel global modeli istemcilere gönderir; istemciler kendi yerel verileriyle birkaç epoch eğitir; ağırlıklar sunucuya döner ve sunucu bunları ortalayarak yeni global modeli oluşturur. Bu döngü istenen iletişim turu (communication round) kadar sürer. Yarı denetimli FL, modelin yüksek güvenle tahmin ettiği etiketsiz örneklere pseudo-label verip eğitime katar.
- **FAL ve FEAL.** FAL adımları (ekrandan, 00:35:00): küçük bir etiketli başlangıç setiyle global model eğitilir; uç cihazlar etiketsiz veriye belirsizlik skoru atar; en yüksek belirsizlik taşıyan örnekler etiketlenmek üzere seçilir; etiketlenen verilerle lokal ve global modeller güncellenir; performans hedefine ulaşana kadar 2-4. adımlar tekrarlanır. Öğrenciye göre örneğin 10.000 veride 100 etiketli örnekle başlanabilir ve her turda 50 en belirsiz örnek etiketletilir. Kedi-köpek örneğinde model bir örneği %50-%50 tahmin ediyorsa o örnek etiketletilir. FEAL'de global modelin ve lokal modelin aleatorik belirsizliği birlikte, epistemik belirsizlik ise yalnız global ölçekte hesaplanır; seçilen örnekler arasında çeşitliliği korumak için diversity relaxation uygulanır; çapraz entropiye ek olarak eklenen evidence regularization terimi aşırı güveni engeller.
- **FEAL deney sonuçları.** Tablodaki "Full" satırı tüm verinin etiketli olduğu durumu gösterir (öğrenci önce "supervised" dedi, hocanın sorusu üzerine düzeltti). 5. turda FEAL Fed-Polyp'te %80.18 ile tam etiketli %78.18'i yaklaşık 2 puan geçmiş, Fed-Prostate'te %87.42 ile tam etiketli %88.02'nin 0.6 puan altında kalmıştır; Fed-Fundus'ta iki bölge skoru da tam etiketlinin üstündedir (ekrandan, 00:45:00). Öğrencinin kendi FedAvg denemesinde (Fed-ISIC) 3. ve 4. istemcide düşük sonuç çıktı; bunun nedeni büyük olasılıkla farklı görüntüleme tekniğinden ya da sınıf dağılımından kaynaklanan alan kaymasıdır. FedPerl (yarı denetimli FL) her istemcide verinin %20'sinin etiketli olmasını gerektirir; 200.000 görüntüde bu 40.000 etiket demektir ve tıbbi veride gerçekçi değildir.
- **TokenCompose kayıpları.** Slayttaki tanımlar (ekrandan, 01:05:00): her piksel için $\mathcal{L}_{pixel}$: $\mathcal{M}_u \log \mathcal{A}_u + (1-\mathcal{M}_u)\log(1-\mathcal{A}_u)$; her token için $\mathcal{L}_{token} = \left(1 - \frac{\sum_{u \in \mathcal{B}} \mathcal{A}_u}{\sum_u \mathcal{A}_u}\right)^2$. Burada $\mathcal{A}_u$ çapraz dikkat haritasındaki aktivasyon, $\mathcal{M}_u$ ikili maske, $\mathcal{B}$ maskenin nesne bölgesidir. Eğitim hedefi $\lambda \mathcal{L}_{token} + \gamma \mathcal{L}_{pixel}$ terimlerini LDM kaybına ekler (ekrandan, 00:55:00). $\mathcal{L}_{token}$ dikkatin nesne bölgesine yönelmesini, $\mathcal{L}_{pixel}$ dikkatin nesnenin tamamına yayılmasını sağlar.
  - Ders sonrası not: Slayttaki $\mathcal{L}_{pixel}$ ifadesi eksi işaretsiz yazılmıştır; ikili çapraz entropi kaybı olarak kullanılabilmesi için büyük olasılıkla başına eksi işareti gelir ve pikseller üzerinden toplanır/ortalanır.
- **Stable Diffusion.** Üç bileşen (ekrandan, 01:10:00): metin kodlayıcı (genelde CLIP), latent uzayda diffusion (görüntü yüksek boyutlu pikseller yerine sıkıştırılmış temsil üzerinde üretilir) ve geri diffusion (rastgele gürültüden öğrenilmiş adımlarla anlamlı görüntüye geçiş). Makale SD 1.4 kullanırken öğrenci kendi denemesinde SD 1.5 kullandı.
- **TPD.** Eğitimde kişi görüntüsü $S$, rastgele artırılmış maske $c_m$, maskelenmiş kişi $c_m \odot S$, poz haritası $c_p$ ve yoğun poz $c_d$ U-Net'e yardımcı girdi olarak verilir; referans giysi $C$ bunlarla uzamsal boyutta birleştirilir. Çıkarım iki aşamalıdır: önce yeni giysinin bölgesi $m_0^{s1}$ tahmin edilir, sonra bu maske inpainting maskesi olarak kullanılıp sonuç üretilir (ekrandan, 01:30:00). Ölçütler: FID (düşük iyi), SSIM (1'e yakın iyi), LPIPS (düşük iyi). Öğrenci makaledeki ablasyon sonuçlarına göre maskeleme kaldırılınca başarının ciddi düştüğünü aktardı. <!-- BELİRSİZ: VITON-HD ablasyon tablosundaki sayılar altyazıda bozuk ve bu anın karesi yok. -->
- **SPADE.** SPADE ResBlk bloklarında normalizasyondan sonra segmentasyon haritasından öğrenilen ölçek ve kaydırma parametreleri uygulanır; böylece normalizasyonda kaybolan kenar, köşe ve doku bilgisi korunur (ekrandan, 01:35:00). Öğrencinin denemesinde poz ağırlığı yüksek tutulduğu için giysi dokusu kayboldu ve FID makaleden yüksek çıktı.
- **Yarı ve öz denetimli öğrenme karşılaştırması.** Veri kümeleri (ekrandan, 02:00:00): TissueMNIST (8 sınıf, 28x28, böbrek korteks hücreleri), PathMNIST (9 sınıf, 28x28, doku kanser histolojisi), TMED-2 (4 sınıf, 112x112, ekokardiyogram), AIROGS (2 sınıf, dengesiz, 384x384, retina fundus). Donanım NVIDIA A100, süre veri kümesine göre 25-100 saat. Modeller ResNet-18, ResNet-50 ve WideResNet-28. Tablo 3'te (ekrandan, 02:05:00) MixMatch'in kazançları Path 12.4, Tissue 3.7, TMED -0.2, AIROGS 5.7; medyan 4.7, en kötü -0.2'dir. Referans değerler (etiketli-yalnız en iyi koşu) 69.8, 33.9, 94.9 ve 71.5'tir.
- **FedHEAL deneyleri.** Digits (MNIST, USPS, SVHN, SYN) ve Office-Caltech (Amazon, DSLR, Caltech, Webcam) alanlarında test edilmiştir. Örneğin FedAvg ortalaması 76.00 (std 23.82) iken +FedHEAL ile 78.09 (std 22.08) olur (ekrandan, 02:30:00). Öğrencinin merkezi eğitim denemesi (aynı veri, ResNet-10, 3 epoch) yaklaşık %94 doğruluk ve yaklaşık 3 standart sapma verdi; FL'de ise SYN alanı %46 civarında kaldı. Öğrenciye göre FedHEAL alan önyargısını tam olarak gidermez.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
