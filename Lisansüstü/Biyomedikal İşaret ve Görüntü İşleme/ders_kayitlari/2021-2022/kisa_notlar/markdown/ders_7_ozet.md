# Ders 7 Çalışma Özeti

## Genel Konular

- Dersin biçimi: proje ilerleme sunumlarının son oturumu
  - Öğrenciler sırayla ekran paylaşarak bir haftalık ilerlemelerini (kod, eğitim sonuçları, karışıklık matrisleri, okunan makaleler) gösterdi; hoca her sunumdan sonra veri seti, yöntem ve değerlendirme üzerine yönlendirme yaptı.
  - Ortak çerçeve önceki derslerdeki gibidir: önce hazır ağlarla transfer öğrenmesiyle bir temel sonuç alınır, sonra farklı ağlar karşılaştırılır ve sonuçlar k katlı çapraz doğrulamayla raporlanır.
- MR görüntülerinden beyin tümörü sınıflandırması ve bölütleme önerisi
  - MobileNetV2 ile ince ayar (fine tuning): ağın bazı katmanları dondurulup bazıları (özellikle son katmanlar) eğitilebilir yapılınca başarım yaklaşık %30'dan %80-81 bandına çıktı.
  - Kaggle'daki hazır bir kodun bildirdiği %93 başarımın aslında eğitim (training) doğruluğu olduğu, test başarımının yaklaşık %50'de kaldığı görüldü.
  - Doğrulama verisi olarak test seti izlenince bazı epoklarda %94'e kadar test başarımı görüldü; doğru anda durdurmak için geri çağırma (callback) kullanma fikri konuşuldu. Verinin karıştırılması (shuffle) ilk iterasyonlardaki kötü başarımı düzeltti.
  - Hocanın önerisi: önce BraTS 2021 veri setiyle (bölütleme maskeleri içerir) U-Net / U-Net++ ile bölütleme modeli eğitmek, bu modeli kendi veri setine uygulayıp yalnız kafatası içindeki bölgeyi almak (derin öğrenmeyle ön işleme), sonra bu bölgelerle sınıflandırma yapmak.
  - Sınıflandırmada MobileNet dışında Inception, Xception, NASNet, DenseNet, ResNet gibi transfer öğrenme ağlarının karşılaştırılması istendi. BraTS verisi `.tar` arşivleri içinde NIfTI (`.nii`) biçimindedir (ekrandan, 00:10:00); bu biçimi açan araçlar kullanılabilir.
- Derin metrik öğrenme (deep metric learning) ile histopatolojik görüntü sınıflandırması (PanNuke)
  - Normal `model.fit` eğitiminde $(X, Y)$ çiftleri verilirken metrik öğrenmede her sınıftan iki görüntü (çapa ve pozitif) verilir; aynı sınıfın gömme vektörleri birbirine yaklaştırılır, farklı sınıflarınki uzaklaştırılır.
  - Keras `Sequence` sınıfı aşırı yüklenerek (override) her sınıftan bir çapa-pozitif çifti üreten bir veri üreteci yazıldı (ekrandan, 00:20:00). Model her görüntüyü 16 boyutlu bir vektöre dönüştürür; eğitimde vektörler arasındaki benzerlik matrisi kullanılır.
  - Model önce CIFAR-10 ile denendi (kayıp düştü, model çalışıyor). Testte eğitim ve test görüntülerinin vektörleri çıkarılıp KNN (en yakın 50 komşu) ile sınıf atandı; PanNuke'ün 19 doku tipinde birinci katlamada (fold) yaklaşık %50 başarım alındı. Veri dengesizdir (meme ve kolon görüntüleri çok fazla).
  - Hocanın değerlendirmesi: 19 doku tipi birbirine çok benzediği için ayrıştırmak zordur; daha az sınıflı bir veri setiyle (CRC-TP / CRCHistoPhenotypes, Warwick TIA merkezi) çalışmak daha uygundur.
- PanNuke veri setinin yapısı: doku tipi ve hücre tipi
  - PanNuke'te iki ayrı etiket düzeyi vardır: görüntünün alındığı doku tipi (19 tip) ve görüntüdeki çekirdeklerin hücre tipi.
  - Maske dosyasında 6 kanal vardır: 0 neoplastik, 1 inflamatuvar, 2 bağ/yumuşak doku, 3 ölü hücre, 4 epitel, 5 arka plan (ekrandan, 00:35:00). Arka plan kanalı ikili bölütleme için hazırlanmıştır.
  - Ölü hücre sınıfında örnek çok azsa sınıf dengesizliği nedeniyle bu sınıf çıkarılıp 4 hücre tipiyle çalışılabilir.
- Graf evrişim ağları (GCN) ile PanNuke üzerinde deneme
  - GCN bir komşuluk matrisi ve düğümler ile kenarlar için öznitelik vektörleri ister. Süperpiksel yöntemiyle bir hücre görüntüsünün grafı çıkarıldı; düğüm özniteliği olarak RGB benzerliği kullanıldı. ResNet-34 omurgalı U-Net ile küçük bir alt kümede bölütleme denendi.
  - Hocanın yönlendirmesi: aynı görüntüde birden çok hücre tipi bulunduğu için görüntü düzeyinde sınıflandırma karışıktır. Ya bölütleme yapılmalı ya da hücrenin çevresinden küçük yamalar (örneğin 32 x 32) alınıp yama düzeyinde sınıflandırma yapılmalıdır. Sınıflandırma için CRC-TP gibi görüntü-sınıf çiftleri olan bir veri seti seçilmelidir.
  - Grafla bölütleme yapan çalışmalar aratıldı: kapılı graf evrişimiyle bölütleme (gated graph convolution), zayıf denetimli derin graf kesme ağı (deep graph cut network) gibi (ekrandan, 00:40:00).
  - Düğüm ve kenar özniteliklerinin nasıl çıkarılacağı makaleden makaleye değişir: histogram, morfolojik özellikler vb.
- Mamografide meme kitlesi sınıflandırması (MIAS)
  - Üç sınıf: kitle yok (normal), iyi huylu (benign), kötü huylu (malignant). MIAS'ın bilgi dosyasında REFNUM, BG (arka plan dokusu), CLASS, SEVERITY, X, Y, RADIUS sütunları vardır (ekrandan, 01:00:00).
  - DenseNet-121 ile 25 epokta model bazı sınıfları hiç öğrenemedi (hepsine aynı sınıfı verdi); bu aşırı öğrenme değil yetersiz öğrenmedir (underfitting). 10 katlı çapraz doğrulamayla doğruluk yaklaşık %61'de kaldı; bir sınıf neredeyse hiç bulunamadı.
  - Başka bir veri setinde ResNet ile 2 sınıfta yaklaşık %94, VGG19 ile 3 sınıfta yaklaşık %93 doğruluk alındı. VGG19 modeli: 100 x 100 x 3 giriş, VGG19 gövdesi, düzleştirme, üç adet 1024 nöronlu tam bağlı katman (batch normalization, aktivasyon, dropout ile) ve 3 nöronlu çıkış (ekrandan, 01:05:00).
  - Hocanın çıkarımı: VGG19 3 sınıfı ayırabiliyorsa sınıflar ayrışabilir demektir; DenseNet ve ResNet'te başarılamıyorsa sorun uygulamadadır (implementasyon).
- Kendini kuran graf sinir ağı (SCG-Net) ile hücre çekirdeği bölütlemesi
  - Daha önce incelenen yaklaşımlar: mini-batch GCN akışı ile CNN akışını toplama, çarpma ya da birleştirme füzyonuyla birleştiren sınıflandırma ağı (ekrandan, 01:10:00); süperpiksel tabanlı graf kurma; evrişim çıktısını grafa çevirip dikkat katmanlarıyla bölütleme.
  - Süperpiksel elle seçilen bir parametreye bağlı olduğu için, grafı ağın kendisinin öğrendiği SCG-Net seçildi: CNN omurgası (önceden eğitilmiş ResNet) 2B öznitelik haritası çıkarır, SCG modülü bunu gizli bir graf yapısına $G = (V, E)$ dönüştürür, $k$ katmanlı GNN düğüm gömmelerini günceller ve düğüm etiketleri yeniden 2B düzleme yansıtılarak bölütleme elde edilir (ekrandan, 01:15:00).
  - Yapılanlar: MoNuSeg 2018 için PyTorch veri yükleyicisi, SCG ve GNN katmanları; ileride dikkat mekanizması eklenmesi planlanıyor.
- Meme kanseri MR görüntüleri (Duke Breast Cancer MRI)
  - Veri seti 3B MR kesitlerinden oluşur (yaklaşık 350 GB). 20 hastalık alt küme yaklaşık 7 GB tutar; tümörün bulunmadığı baş ve son kesitler atılınca yaklaşık 1 GB'a iner.
  - Sınıflar ER, PR ve HER2 durumuna dayanan moleküler alt tiptir: 0 luminal benzeri, 1 ER/PR pozitif ve HER2 pozitif, 2 HER2, 3 üçlü negatif (ekrandan, 01:20:00). Post 1, post 2, post 3 serileri aynı hastanın farklı kontrast fazlarıdır.
  - DICOM görüntüler PNG'ye çevrildi; bir web görüntüleyicide parlaklığın farklı göründüğü fark edildi. Hoca: görüntüleyicinin parlaklık ayarı önemsizdir, ağ sayısal değerlerle çalıştığı için orijinal değerler ön işleme yapılmadan kullanılabilir.
  - ResNet-50 (önceden eğitilmiş, yalnız çıkış katmanı değiştirilmiş) ile 30 epokta doğrulama doğruluğu 0,96-1,00 arasında çıktı (ekrandan, 01:25:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Sonuçlar k katlı çapraz doğrulamayla raporlanmalıdır
  - Neredeyse her sunumda k katlı çapraz doğrulama ve katlamaların ortalaması istendi. $k = 5$ önerildi; 10 katlamada her test parçası çok küçük kalır.
  - 5 katlamadan çıkan 5 başarım bir dizi oluşturur; ortalaması ve standart sapması "ortalama ± standart sapma" biçiminde yazılırsa sonuç daha bilimsel ifade edilmiş olur.
- Eğitim doğruluğu test başarımı değildir
  - Hazır kodlarda bildirilen yüksek doğruluğun eğitim verisinde mi test verisinde mi ölçüldüğü kontrol edilmelidir.
- Bir ağ sınıfları ayırabiliyor da diğeri ayıramıyorsa sorun uygulamadadır
  - VGG, DenseNet ve ResNet hepsi sınıflandırma ağıdır; biri çalışıp diğerleri hiç öğrenemiyorsa çıkış katmanı, kayıp fonksiyonu ya da veri hazırlama gözden geçirilmelidir.
- Görev ile veri seti uyumlu olmalıdır
  - Sınıflandırma için her görüntünün tek bir sınıfı olması gerekir; bir görüntüde birden çok hücre tipi varsa bölütleme ya da yama düzeyinde sınıflandırma seçilmelidir.
- Epok sayısı yetersizse model öğrenemez
  - Hiç öğrenemeyen (her şeye aynı sınıfı veren) modelde önce epok sayısı artırılmalıdır; kısa süren modeller daha çok epokla çalıştırılabilir.
- Hazır veri setini işleyip bırakmak yeterli değildir
  - Veri seti üzerine ne yenilik konabileceği, sonuçların nasıl iyileştirileceği ve hangi yaklaşımlarla karşılaştırılacağı düşünülmelidir.

## Kısa Tekrar Notları

- İnce ayar: önceden eğitilmiş ağın bir kısmı dondurulur, son katmanlar eğitilir; tümüyle dondurulmuş ağa göre başarımı çok artırabilir.
- Bölütleme bir ön işleme olarak kullanılabilir: ilgi bölgesi (örneğin kafatası içi) bölütlenip yalnız o bölge sınıflandırıcıya verilir.
- U-Net ve U-Net++ hazır bölütleme mimarileridir; GitHub'da çok sayıda uygulaması vardır.
- Derin metrik öğrenme: çapa-pozitif çiftleri, gömme vektörleri, benzerlik matrisi; sınıflandırma gömme uzayında KNN ile yapılır.
- PanNuke: 19 doku tipi; hücre tipleri neoplastik, inflamatuvar, bağ dokusu, ölü hücre, epitel (+ arka plan).
- GCN girdileri: komşuluk matrisi + düğüm (ve kenar) öznitelikleri.
- Yetersiz öğrenme (underfitting): model sınıfları hiç ayıramaz; aşırı öğrenme (overfitting) ile karıştırılmamalıdır.
- SCG-Net: CNN → SCG (grafı öğrenir) → GNN → 2B düzleme yansıtma → bölütleme.
- Duke meme MR: sınıflar moleküler alt tip (ER, PR, HER2 durumuna göre 4 sınıf).
- DICOM görüntüleyicideki parlaklık farkı ağ için önemli değildir; orijinal sayısal değerler kullanılır.
- Raporlama: 5 katlı çapraz doğrulama, ortalama ± standart sapma.

## Detaylı Açıklamalar

- **Beyin MR sınıflandırması.** MobileNet ile tüm katmanlar dondurulunca başarım çok düşük kalmıştı. Bazı katmanlar eğitilebilir yapılınca (ince ayar) başarım %80'in üzerine çıktı. Test seti doğrulama verisi olarak izlendiğinde bazı epoklarda %94'e kadar test başarımı görüldü; ancak bu, test setine bakarak model seçmek anlamına gelir. Hoca sonuçların k katlı çapraz doğrulamayla ortalamasının verilmesini istedi. Ardından, BraTS 2021 veri setiyle bir U-Net/U-Net++ bölütleme modeli eğitilmesini, bu modelle öğrencinin kendi veri setindeki görüntülerde yalnız kafatası içinin alınmasını ve ancak bundan sonra sınıflandırma yapılmasını önerdi. Böylece ön işleme de derin öğrenmeyle yapılmış olur. Sınıflandırmada farklı transfer öğrenme ağlarının karşılaştırılması istendi.
  <!-- BELİRSİZ: Eğitim ve test örneği sayıları altyazıda çelişkili (önce 2800 eğitim, sonra 2400 eğitim ve 300-400 test denmiş). -->

- **Derin metrik öğrenme.** Bu yaklaşımda ağ doğrudan sınıf etiketi üretmez; her görüntü için bir gömme vektörü (burada 16 boyutlu) üretir. Eğitimde her sınıftan bir çapa ve bir pozitif örnek seçilir; aynı sınıfın vektörleri benzer, farklı sınıflarınki farklı olacak biçimde benzerlik matrisi üzerinden kayıp hesaplanır. Test aşamasında eğitim ve test görüntüleri vektöre çevrilir, her test görüntüsüne en yakın 50 eğitim vektörünün çoğunluk sınıfı atanır (KNN). PanNuke'ün 19 doku tipinde birinci katlamada yaklaşık %50 başarım alındı. Hoca doku tiplerinin birbirine çok benzediğini, bu yüzden 4 sınıflı CRC verisiyle çalışmanın daha anlamlı olacağını söyledi.

- **PanNuke'te doku tipi ve hücre tipi farkı.** Neoplastik hücre hem meme kanserinde hem pankreasta görülebilir; yani doku tipi (görüntünün alındığı organ) ile hücre tipi (çekirdeğin türü) farklı etiketlerdir. Doku tipini sınıflandırmak, benzer görünen dokular yüzünden zordur. Maske dosyasında hücre tiplerinin her biri ayrı bir kanal olarak tutulur. Bir görüntüde birden çok hücre tipi bulunduğundan, görüntü düzeyinde hücre tipi sınıflandırması karışıktır; bunun yerine bölütleme yapılabilir ya da her hücrenin çevresinden küçük bir çerçeve (örneğin 32 x 32) alınıp "neoplastik yaması", "inflamatuvar yaması" gibi yama düzeyinde sınıflandırma kurulabilir.

- **GCN ile sınıflandırma ve bölütleme.** GCN'ler hem sınıflandırmada hem bölütlemede kullanılır. Sınıflandırma için görüntü ve sınıf çifti gerekir; bu nedenle hücre görüntülerinde CRC-TP, bölütleme için PanNuke ya da MoNuSeg uygundur. GCN'nin istediği komşuluk matrisi ve düğüm öznitelikleri, görüntüden süperpiksellerle ya da öğrenilen bir modülle çıkarılabilir; düğüm öznitelikleri için histogram veya morfolojik özellikler kullanan çalışmalar vardır.

- **Mamografi sınıflandırması.** MIAS veri setinde DenseNet-121 25 epokta bazı sınıfları hiç öğrenemedi; hoca bunun aşırı öğrenme değil, hiç öğrenememe (underfitting) olduğunu belirtti ve epok sayısını artırmayı önerdi. VGG19'un aynı problemde 3 sınıfı ayırabilmesi, sınıfların ayrışabilir olduğunu, DenseNet ve ResNet'teki başarısızlığın uygulama hatasından kaynaklandığını gösterir. MIAS'ta örnek sayısı az olduğu için başka bir veri setiyle de denenmesi istendi.

- **SCG-Net.** CNN omurgası görüntüden 2B öznitelik haritası çıkarır. Kendini kuran graf (SCG) modülü bu haritayı gizli bir graf yapısına dönüştürmeyi öğrenir: düğümleri, kenarlarla temsil edilen global bağlam ilişkilerini ve düğüm öznitelik vektörlerini üretir. Ardından GNN katmanları düğüm gömmelerini graf kenarları boyunca günceller, son katman düğüm etiketlerini verir ve bunlar özgün 2B düzleme geri yansıtılarak bölütleme sonucu oluşur. Bu yapı, grafın elle seçilen bir süperpiksel parametresine bağlı olmadan uçtan uca öğrenilmesini sağlar.

- **Duke meme MR.** Her hasta için çok sayıda kesit olduğundan, tümörün bulunmadığı baş ve son kesitlerin atılması veri boyutunu çok küçültür. Sınıflar klinik tablodaki moleküler alt tip sütunundan gelir. DICOM'dan çevrilen görüntülerin bir görüntüleyicide farklı parlaklıkta görünmesi önemsizdir. ResNet-50 ile alınan yüksek doğruluk için hoca diğer transfer öğrenme ağlarının (VGG19, DenseNet, ResNet, MobileNet, NASNet) da denenmesini ve 5 katlı çapraz doğrulamayla ortalama ± standart sapma verilmesini istedi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
