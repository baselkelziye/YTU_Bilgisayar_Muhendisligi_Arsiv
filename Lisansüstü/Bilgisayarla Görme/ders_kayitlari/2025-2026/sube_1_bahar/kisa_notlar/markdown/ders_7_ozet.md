# Ders 7 Çalışma Özeti

## Genel Konular

- Oturumun biçimi: öğrenci proje sunumları
  - Bu derste altı öğrenci, seçtikleri güncel bir bilgisayarla görme bildirisini özetledi ve bildiri üzerine yaptıkları kendi uygulamayı anlattı. Her sunumdan sonra hoca sorular sordu ve öneriler verdi.
- Düşük ışıkta görüntü iyileştirme: HVI renk uzayı ve CIDNet
  - Düşük ışıkta çekilen görüntülerde gürültü, renk sapması ve düşük parlaklık oluşur. Yöntemler üç gruba ayrılır: geleneksel (gri seviye dönüşümü, histogram eşitleme, Retinex), makine öğrenmesi ve derin öğrenme.
  - RGB uzayında renk ve parlaklık iç içedir. HSV parlaklığı ayırır ama iki sorun doğurur: tonun 0° ve 360° değerleri aynı kırmızıyı gösterdiği hâlde model bunları farklı algılar (kırmızı süreksizliği); siyaha yakın piksellerde ton ve doygunluk kararsızdır (siyah düzlem gürültüsü).
  - Önerilen HVI uzayı, H ve S'yi kutupsal koordinatlara taşır ve karanlık bölgeleri öğrenilebilir bir $k$ parametresiyle sıkıştırır. CIDNet iki dallı (HV renk dalı ve I parlaklık dalı) U-Net benzeri bir ağdır. Dallar çapraz dikkat (cross attention) ile haberleşir.
  - RGB'den HSV'ye geçiş (ekrandan, 00:10:00): $I_{max}(x)=\max_{c\in\{R,G,B\}} I_c(x)$, $\Delta = I_{max}(x)-\min(I_c)$, $s=\Delta/I_{max}(x)$ ($I_{max}\neq 0$ ise, değilse 0).
  - Kayıp fonksiyonu iki uzayın kaybını birlikte kullanır (ekrandan, 00:15:00): $L=\lambda\, l(\hat I_{HVI}, I_{HVI}) + l(\hat I, I)$.
- Yorumlanabilir sınıflandırma: ProtoPNet ve Proto-RSet (Rashomon kümesi)
  - ProtoPNet üç bölümden oluşur: omurga ağ (VGG, ResNet, DenseNet), prototip katmanı (yerel öznitelik bölgeleriyle öğrenilmiş prototipler arasındaki L2 uzaklığına dayalı benzerlik) ve sınıflandırma katmanı. Açıklama mantığı "bu, şuna benziyor" biçimindedir.
  - Etkileşim darboğazı (interaction bottleneck): kullanıcı hatalı bir prototipi görse bile düzeltmek için modelin yeniden eğitilmesi gerekir.
  - Rashomon etkisi: aynı problem için benzer doğrulukta, ama farklı prototiplere dayanan birçok model vardır. Proto-RSet, omurgayı ve prototip katmanını sabitleyip yalnız son katman ağırlıklarında arama yapar. Problem çok sınıflı lojistik regresyona iner. Optimum çevresinde ikinci dereceden Taylor açılımı (Hessian) iyi modeller kümesini bir elipsoit olarak verir.
  - Prototip kaldırma bir hiperdüzlem kısıtıdır, prototipi zorunlu kılma ise bir yarı uzay kısıtıdır. Kısıt sağlanamıyorsa sistem, performansın düşeceğini kullanıcıya bildirir.
- Çoklu nesne takibi: MOTIP (kimlik tahmini olarak takip)
  - Zorluklar (ekrandan, 00:50:00): örtüşme ve kaybolma, kimlik değişimi (ID switch), kalabalık sahneler, görünüm değişimi, parçalanmış yörüngeler.
  - MOTIP, DETR dedektörünün çıktı gömmelerini öğrenilebilir kimlik (ID) gömmeleriyle birleştirir. Geçmiş yörüngeler anahtar/değer (key/value), mevcut karedeki tespitler sorgu (query) olarak bir transformer çözücüye verilir ve her nesnenin kimlik etiketi sınıflandırma ile tahmin edilir (ekrandan, 00:55:00).
  - Metrikler: HOTA, DetA, AssA, MOTA, IDF1.
- Yapay zekâ üretimi görüntülerin spektral öğrenmeyle tespiti
  - Eski dedektörler belirli üreticilerin izlerini ezberler ve yeni bir üretici çıkınca genelleme yapamaz (ekrandan, 01:20:00).
  - Yeni yaklaşım yalnız gerçek görüntülerle, öz denetimli olarak çalışır. 2B ayrık Fourier dönüşümünde dairesel maskeyle düşük ya da yüksek frekanslar gizlenir ve model eksik kısmı tahmin eder. Testte gerçek görüntü dağılımına uymayan görüntü yapay sayılır.
- VGGT (Visual Geometry Grounded Transformer) ile çok görüntüden 3B yeniden oluşturma
  - Aranan bilgiler: her kameranın pozu $(R,t)\in SE(3)$, yoğun derinlik haritası, nokta bulutu ve kareler arası nokta izleri (ekrandan, 01:40:00).
  - Klasik COLMAP her sahne için ayrı geometrik optimizasyon yapar ve yavaştır. VGGT ise tek bir ileri beslemeli ağ $f_\theta$ ile bütün çıktıları birlikte üretir.
  - Görüntü 14×14 piksellik yamalara bölünür. Bir RGB yama $14\cdot 14\cdot 3 = 588$ sayıdır ve bir token vektörüne çevrilir (ekrandan, 01:45:00). Her görüntüye bir kamera tokenı ve iki yardımcı (register) token eklenir. Dikkat önce kare içinde, sonra kareler arasında uygulanır.
- Uzaktan algılamada açık sözlüklü anlamsal bölütleme (SegEarth-OV)
  - CLIP görüntü düzeyinde eğitildiği için doğrudan piksel düzeyi bölütleme için uygun değildir. Üç sorun (ekrandan, 02:00:00): düşük çözünürlüklü öznitelik haritası (ViT-B/16'da görüntünün 1/16'sı), bozuk nesne sınırları ve global bias.
  - Akış (ekrandan, 02:05:00): giriş görüntüsü, patch tokenları, sınıf adlarından metin gömmeleri, her patch ile her sınıf arasında kosinüs benzerliği, argmax ile piksel sınıf maskesi.
  - Basamaklar: MaskCLIP (eğitimsiz başlangıç), ClearCLIP (son blokta FFN ve artık bağlantı kaldırılır), global bias giderme (patch'ten CLS yönü çıkarılır) ve SimFeatUp (düşük çözünürlüklü özniteliği yükseltir).
  - Başarı ölçütü ortalama kesişim/birleşim (mIoU) oranıdır.
- VGGT için CLAHE ile ön işleme
  - VGGT ideal ışıklı görüntülerle gösterilmiştir. Düşük kontrastlı gerçek fotoğraflarda zayıf kalabilir. 1,2 milyar parametreli modeli yeniden eğitmek yerine girdiye CLAHE uygulandı: LAB uzayında yalnız L kanalına, clip limit 3 ve 8×8 ızgara ile.

## Hocanın Özellikle Vurguladığı Kısımlar

- Takipte gelecekteki kareler kullanılamaz
  - Akış içinde geçmiş kareleri kullanma hakkımız vardır ama gelecekteki kareleri kullanma hakkımız yoktur. Eğitimde bile gelecekteki kareyi kullanmak modele ipucu vermek gibidir ve gerçek çalışma koşuluna aykırıdır.
- Sonuçlar yeterli sayıda örnekle sınanmalı
  - İki görüntüyle yapılan test her şeyi iyi gösterir. Yöntemin değerini görmek için çok daha fazla görüntüyle test gerekir.
- Kendi sonucunu bildirinin sonucundan ayırmak
  - Sunumda hangi tablonun bildiriden, hangisinin kendi çalışmandan geldiği açıkça belirtilmeli. Grafiklerde metrik adı ve birim yazılmalı.
- Ön işlemenin etkisi temiz veride de sınanmalı
  - CLAHE kötü ışıklı fotoğrafta belirgin etki gösterebilir. Bildirinin kendi (iyi çekilmiş) veri setiyle de karşılaştırma yapılmalı.
- Yamalara bölme sonucu etkiler
  - Test görüntüsünü parçalara bölüp birleştirmek ek hatalara (birleşim çizgileri, farklı aydınlatma) yol açar. Mümkünse bölmeden denenmeli.
- Benzer görünümlü nesnelerin takibi zordur
  - Aynı kıyafetli dansçılardan oluşan bir veri seti nesne takibini çok zorlaştırır.

## Kısa Tekrar Notları

- HSV'de kırmızı süreksizliği (0° = 360°) ve siyah düzlem gürültüsü vardır. HVI bunları kutupsal koordinat ve öğrenilebilir $k$ ile çözer.
- CIDNet: HV renk dalı ve I parlaklık dalı, aralarında çapraz dikkat, kayıp hem HVI hem RGB uzayında hesaplanır.
- BRISQUE ve NIQE referanssız kalite metrikleridir (küçük değer daha iyi). PSNR, SSIM, LPIPS ise referanslı metriklerdir.
- ProtoPNet: omurga, prototip katmanı, sınıflandırma katmanı. Proto-RSet: son katmanda Rashomon elipsoidi. Kaldırma bir hiperdüzlem, zorunlu kılma bir yarı uzay kısıtıdır.
- MOTIP: takip, kimlik sınıflandırması olarak kurulur. Geçmiş tracklet'ler key/value, mevcut tespitler query olur.
- Spektral tespit: yalnız gerçek görüntülerle maskeli frekans tahmini. Gerçek dağılıma uymayan görüntü yapay sayılır.
- VGGT: tek ileri geçişte kamera pozu, derinlik, nokta haritası ve izler üretilir. 14×14 yama, kamera ve register tokenları, kare içi ve kareler arası dikkat.
- SegEarth-OV: CLIP patch–metin kosinüs benzerliği. MaskCLIP, ClearCLIP, global bias giderme, SimFeatUp. Ölçüt mIoU.
- CLAHE: kontrastı sınırlı uyarlamalı histogram eşitleme. Görüntüyü bölgelere ayırıp sınırlı eşitleme yapar, aşırı parlamayı önler.

## Detaylı Açıklamalar

- **HVI ve CIDNet.** Yöntem önce RGB görüntüyü HSV'ye çevirir. Parlaklık, her pikselin en büyük RGB değeridir. Doygunluk, en büyük ile en küçük değerin farkının en büyük değere oranıdır. Ton, en büyük kanalın hangisi olduğuna göre üç parçalı bir ifadeyle hesaplanır (ekrandan, 00:10:00). Ardından ton ve doygunluk kutupsal düzleme taşınır, böylece 0° ile 360° aynı noktaya düşer. Karanlık bölgeler öğrenilebilir $k$ ile sıkıştırılır, aydınlık bölgeler korunur. Ters dönüşümde (ekrandan, 00:15:00) $\hat h=\hat H/(C_k+\varepsilon)$, $\hat v=\hat V/(C_k+\varepsilon)$, $H=\arctan(\hat v/\hat h) \bmod 1$, $S=\alpha_S\sqrt{\hat h^2+\hat v^2}$, $V=\alpha_I \hat I$ kullanılır. Yalnız HVI kaybı kullanıldığında $k$ optimum değere ulaşmadığı için RGB kaybı da eklenmiştir. Ablasyonda tam model (HVI uzayı, çift dal ve dikkat, iki uzaylı kayıp) en iyi sonucu vermiştir. Öğrencinin uygulamasında eşleştirilmemiş 58 görüntüde BRISQUE için en iyi değeri CLAHE, NIQE için en iyi değeri SCINet vermiştir (ekrandan, 00:20:00). Ama CLAHE görüntüyü az aydınlatmıştır.
- **Proto-RSet.** Rashomon kümesi, eğitim kaybı bir eşiğin altında kalan bütün iyi modellerdir. Bütün parametreler üzerinde bu kümeyi hesaplamak çok zordur. Bu yüzden yalnız son katmanda çalışılır ve optimum çevresindeki ikinci dereceden yaklaşım bir elipsoit verir. Kullanıcı bir prototipi kaldırınca elipsoidin bir hiperdüzlemle kesişimi alınır (sonuç yine elipsoittir) ve uygun bir model saniyeler içinde seçilir. Deneylerde (CUB-200, Stanford Cars, Stanford Dogs ve altı omurga, toplam 18 kombinasyon) küme 20 dakikadan kısa sürede hesaplanmış, prototipler kaldırıldıkça doğruluk büyük ölçüde korunmuştur (ekrandan, 00:35:00). Kullanıcı çalışmasında renkli kare eklenmiş CUB-200 üzerinde yanıltıcı prototipler yaklaşık 2 dakikada kaldırılmış, yeniden eğitim tabanlı ProtoPDebug ise yaklaşık 94 dakika sürmüştür. Öğrencinin ResNet-18 deneyinde, renkli kare maskelendiğinde tahmin değişim oranı temiz modelde %2,3, yanıltıcı kareli veriyle eğitilen modelde %16,9, geri bildirimle yeniden eğitilen modelde %1,8'dir. Confounder Focus Ratio, yanıltıcı bölgedeki Grad-CAM dikkatinin toplam dikkate oranıdır (ekrandan, 00:40:00).
- **MOTIP.** Kimlik sözlüğünde $K$ öğrenilebilir kimlik gömmesi ve yeni giren nesne için özel bir "newborn" tokenı vardır. Geçmiş karelerin DETR gömmeleri kimlik gömmeleriyle birleştirilerek tarihsel yörünge tokenları oluşturulur. Bağlamsal yörüngeler farklı uzunlukta olabildiği için transformer çözücü kullanılır. DanceTrack'te 100 video vardır: 40 eğitim, 25 doğrulama, 35 test. Öğrencinin önerdiği ek kayıp (geçmiş gömmeleri bir LSTM ile özetleyip gelecekteki kareyle çapraz dikkat), doğrulamada HOTA, AssA ve IDF1'i biraz artırmış, DetA ve MOTA'yı biraz düşürmüştür (ekrandan, 01:00:00). Testte ise gerileme olmuştur.
- **Spektral tespit.** Frekans matrisi $X$ ile delikli maske $M$ eleman eleman çarpılır. $X\odot M$ yüksek frekansları, $X\odot(1-M)$ düşük frekansları bırakır. Ardından ters Fourier dönüşümü alınır (ekrandan, 01:25:00). Eğitimde ImageNet ile önceden eğitilmiş ViT-B/16 dondurulmuş, yalnız eklenen modüller eğitilmiştir. Eğitim 35 epoch, batch boyutu 72, AdamW ve $5\times10^{-4}$ öğrenme oranıyla yapılmış, veri çeşitlendirme uygulanmıştır (ekrandan, 01:30:00).
- **VGGT ve CLAHE.** VGGT'nin çıktısı bir nokta bulutudur. Derinlik haritalarında renk ölçeği piksel başına derinliği gösterir (ekrandan, 01:50:00). Öğrencinin ölçümlerinde CLAHE eklenmiş akış, orijinalden biraz daha kısa sürede tamamlanmıştır: 24,6 sn'ye karşı 21,4 sn, 25,11 sn'ye karşı 23,6 sn ve 21,8 sn'ye karşı 16,8 sn (ekrandan, 02:40:00).
  - Ders sonrası not: Öğrenci hızlanmayı %20-25 olarak özetledi. Ekrandaki üç ölçümden hesaplanan kazançlar %13,0, %6,0 ve %22,9'dur. Yalnız üçüncü ölçüm bu aralığa yakındır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
