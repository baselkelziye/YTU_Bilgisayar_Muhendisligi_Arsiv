# Ders 6 Çalışma Özeti

## Genel Konular

- Dersin biçimi: proje ilerleme sunumlarının devamı
  - Öğrenciler sırayla ekran paylaşarak bir haftalık ilerlemelerini (veri seti incelemesi, okunan makaleler, çalıştırılan kodlar, seçilen yöntem) anlattı; hoca her sunumdan sonra veri seti, yöntem ve değerlendirme önerileri verdi.
  - Ortak çerçeve önceki dersteki gibidir: önce hazır (önceden eğitilmiş) ağlarla transfer öğrenmesi yapılarak bir temel sonuç alınır, sonra güncel bir yöntem uyarlanır.
- MR görüntülerinden beyin tümörü sınıflandırması
  - Kaggle veri seti dört sınıflıdır (gliom, meningiom, hipofiz tümörü, tümör yok): eğitimde 2870, testte 394 örnek, farklı boyutlu JPEG dosyaları, toplam 89 MB (ekrandan, 00:15:00). Tümörlü sınıfların her birinde yaklaşık 800 eğitim örneği vardır, "tümör yok" sınıfında yaklaşık yarısı kadar.
  - Veri setinde farklı açılardan (yandan ve üstten) çekilmiş MR kesitleri birlikte bulunur. Önce görüntünün çekim açısını ayıran bir ara sınıflandırıcı kurma fikri konuşuldu.
  - Bütün katmanları eğitilebilir bırakılan MobileNet ile yaklaşık %31 doğruluk alındı. Dört sınıfta rastgele tahmin bile yaklaşık %25 verdiği için bu sonuç başarı sayılmaz.
  - Keras kodunda `ImageDataGenerator` ile veri artırma (ölçekleme 1/255, kesme ve yakınlaştırma 0,2, yatay çevirme), 512 x 512 giriş, 64'lük yığın ve 100 epok kullanılmıştır (ekrandan, 00:05:00).
  - Hocanın önerileri: BraTS gibi yıllık yayımlanan bölütleme veri setlerine ve Transformer tabanlı tümör bölütlemeye geçmek; ya da ikinci bir "tümör var/yok" veri setiyle hiyerarşik bir model kurmak.
- Akciğer ve kolon kanseri histopatolojik görüntüleri (LC25000 türü veri seti)
  - 25.000 görüntü, 5 sınıf (akciğer: adenokarsinom, skuamöz hücreli karsinom, iyi huylu; kolon: adenokarsinom, iyi huylu), her sınıfta 5000 örnek, 768 x 768 JPEG, yaklaşık 2 GB. Asıl veri sınıf başına 250 görüntüden veri artırmayla 20 katına çıkarılmıştır.
  - İncelenen Kaggle/GitHub örneklerinde ResNet-50, ResNet-18/152 ve 3 evrişim-havuzlama bloklu basit CNN'ler kullanılmış; bazılarında test için ayrı veri bırakılmamış ya da eğitim verisiyle test yapılmıştır (ekrandan, 00:25:00).
  - Literatürde 2021'de kapsül ağı tabanlı çalışmalarla %99'un üzerinde doğruluk bildirilmiştir (ekrandan, 00:30:00).
  - Kapsül ağı (Capsule Network): havuzlama katmanının yol açtığı bilgi kaybını önlemek için havuzlama yerine kapsüller, ReLU yerine "squashing" fonksiyonu kullanır; parçaların varlığının yanında konum ilişkisini de tutar.
  - Seçilen yöntem Vision Transformer (ViT): görüntü yamalara bölünür, yamalar düzleştirilip konum bilgisiyle birlikte Transformer kodlayıcısına verilir (ekrandan, 00:35:00).
- Meme kanseri MR veri seti (Duke Breast Cancer MRI)
  - 922 hasta, her hastada farklı kontrastlarda (T1, yağ baskılı ve kontrastlı faz serileri) DICOM kesitleri; toplam boyut yaklaşık 360 GB.
  - Klinik özellik tablosunda ER, PR, HER2 durumu, moleküler alt tip, Oncotype skoru, evre gibi tümör özellikleri bulunur (ekrandan, 00:45:00).
  - Ayrı bir tabloda her hasta için tümörü saran kutunun satır, sütun ve kesit başlangıç-bitiş değerleri vardır (ekrandan, 00:50:00). Piksel düzeyinde bölütleme maskesi yoktur.
  - Hocanın önerisi: yalnız tümörün göründüğü kesitleri seçip PNG'ye çevirmek; veri seti bu sayede çok küçülür. Problem bir sınıflandırma problemidir; ER, PR, HER2 durumu ve moleküler alt tipe göre ayrı sınıflandırma modelleri kurulur.
- Kolorektal doku sınıflandırması (MATLAB, İngilizce sunum)
  - 7 sınıflı veri setinde NASNet-Mobile ile 5 katlı çapraz doğrulamada yaklaşık %70-74 ortalama doğruluk alındı.
  - Bellek sorunu için öneriler: veriyi 1000'er örneklik parçalarla eğitip ağı kaydederek devam etmek, Python'a geçmek, MATLAB Online kullanmak, PNG'yi JPG'ye çevirmek ve görüntüleri yeniden boyutlandırmak; DenseNet, ResNet-50, Inception ve Xception gibi başka ağları da denemek.
- Graf sinir ağlarıyla hücre çekirdeği bölütlemesi
  - MoNuSeg veri setini PyTorch Geometric'in veri seti oluşturma arayüzüne uygun biçime getirme çalışması yapıldı. Grafın nasıl kurulacağı (süperpiksel düğümleri ya da piksel komşulukları) yönteme bağlıdır.
  - İncelenen yaklaşımlar: aynı görüntüde GCN ve CNN'i paralel çalıştırıp bir füzyon ağıyla birleştiren sınıflandırma modeli; hiperspektral görüntüler için Spektral Piramit Graf Dikkat Ağı (SPGAT) (ekrandan, 01:15:00).
  - Süperpiksel elle ayarlanan bir parametreye bağlı olduğu için, parametresiz ve uçtan uca öğrenen bir graf dikkat yapısı tercih edildi.
- Akciğer ve kolon kanseri, Xception (MATLAB, İngilizce sunum)
  - Xception eğitiminde GPU bellek uyarıları alındı, epok sayısı düşük tutuldu (ekrandan, 01:25:00). Hoca k katlı çapraz doğrulamayı ve daha fazla epoku önerdi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sabit bir oranla bir kez ayırıp (örneğin %70-%30) tek sonuç vermek yeterli değildir
  - Veri k parçaya bölünür; parçaların rolleri (eğitim, doğrulama, test) değiştirilerek k deneme yapılır ve başarımların ortalaması verilir. Böylece hiç görülmemiş test verisinde ortalama bir başarım elde edilir.
  - Eğitimde kullanılan verilerle test yapmak (Kaggle örneklerindeki gibi) yanıltıcı sonuç verir.
- Az veriyle büyük ağı sıfırdan eğitmek zordur
  - Sınıf başına yaklaşık 800 görüntü düşüktür. Başarım yükseltilemiyorsa problemi bölütlemeye çevirmek daha verimli olabilir.
- Hiyerarşik yaklaşım bir transfer öğrenmesidir, topluluk öğrenmesi değildir
  - Önce "tümör var/yok" ağı ikinci bir veri setiyle eğitilir. Kendi veri setinde gliom, meningiom ve hipofiz tümörü 1, "tümör yok" 0 yapılarak aynı ağ uyarlanır. Sonra tümör var denen örnekler kendi içinde üç sınıfa ayrılır.
- Bölütleme sonrası sınıflandırma
  - Tümör bölütlendikten sonra merkezini alan sabit boyutlu (örneğin 256 x 256) bir kutu kesilip sınıflandırma ağına verilebilir.
- Büyük veri setinde yalnız ilgili veriyi seçmek
  - Meme MR setinde bütün kesitler değil, kutu bilgisine göre tümörün göründüğü kesitler alınır; bu, işlenecek veriyi çok azaltır ve etiketli değerli bir veri seti oluşturur.
- Ağır modelleri kendi bilgisayarında değil, Google Colab gibi bulut ortamlarında çalıştırmak tavsiye edildi.
- Umut vadeden araştırma konuları olarak Vision Transformer'lar ve Bayesçi derin öğrenme anıldı.

## Kısa Tekrar Notları

- Dört dengeli sınıfta rastgele tahmin yaklaşık %25 verir; %31 doğruluk anlamlı bir öğrenme göstermez.
- k katlı çapraz doğrulama: veri k parçaya bölünür, her parça sırayla test (ve doğrulama) olur, sonuçların ortalaması alınır.
- 768 x 768 görüntüden 384 x 384'lük 4, 192 x 192'lik 16 yama çıkar; 5000 görüntüden sırasıyla 20.000 ve 80.000 yama elde edilir.
- Kapsül ağı: havuzlama yok, squashing aktivasyonu, parçalar arası konum ilişkisi korunur.
- ViT: görüntü yamalara bölünür, her yama bir "kelime" (token) gibi düzleştirilir, konum bilgisi eklenir; iyi sonuç için çok büyük veriyle (yaklaşık 14 milyon görüntü) ön eğitim gerekir, yoksa ResNet gibi CNN'ler tercih edilir.
- Duke meme MR seti: 922 hasta, DICOM, kutu (bounding box) anotasyonu var, piksel maskesi yok; ER, PR, HER2 ve moleküler alt tip (Luminal A, Luminal B, HER2, TNBC) etiketleri sınıflandırma için kullanılabilir.
- MATLAB'de bellek yetmiyorsa: küçük alt kümelerle eğit-kaydet-devam et, görüntüleri küçült, JPG'ye çevir ya da Python'a geç.
- Graf tabanlı bölütlemede veri setinin graf yapısı (süperpiksel ya da piksel komşuluğu) seçilen yönteme göre hazırlanır.

## Detaylı Açıklamalar

- **Beyin tümörü sınıflandırma projesi.** Dört sınıflı Kaggle setinde (eğitim 2870, test 394 görüntü) MobileNet tüm katmanları eğitilebilir bırakılarak çalıştırıldı, ancak yaklaşık %31 doğrulukta kaldı. Hoca bunun temel nedeni olarak veri miktarının azlığını gösterdi: sınıf başına yaklaşık 800 görüntü bu boyuttaki bir ağ için düşüktür. Veri setinde yandan ve üstten çekilmiş kesitlerin karışık olması da bir zorluktur. Hoca iki yol önerdi. Birincisi, BraTS gibi her yıl yeniden yayımlanan bölütleme setlerine ve son dönemde yaygınlaşan Transformer tabanlı bölütleme yöntemlerine yönelmek; tümör bölütlendikten sonra merkezli 256 x 256'lık bir kutu kesilip ikinci aşamada sınıflandırma ağına verilebilir. İkincisi, sınıflandırmada kalınacaksa ikinci bir "tümör var/yok" veri setiyle önce ikili bir ağ eğitmek, ardından tümörlü örnekleri üç alt sınıfa ayırmak. Hoca bu yaklaşımın topluluk öğrenmesi değil, bir ağda öğrenileni başka bir veri setine aktaran bir transfer öğrenmesi olduğunu vurguladı. Aynı veri setini kullanan önceki çalışmaların sonuçlarının ve veriyi nasıl anlattıklarının taranması da istendi.

> **Ders sonrası not:** Ekrandaki Keras kodunda 4 sınıflı çıkış katmanı `sigmoid` aktivasyonla ve `CategoricalCrossentropy` kaybıyla kullanılmıştır (ekrandan, 00:05:00). Tek etiketli çok sınıflı problemde çıkışta büyük olasılıkla `softmax` kullanılması daha uygundur. Bu derste konuşulmadı.

- **Akciğer ve kolon kanseri histopatolojisi.** Akciğer kanserinin yaygın türlerinden adenokarsinom yaklaşık %40-50, skuamöz hücreli karsinom yaklaşık %30 paya sahiptir; büyük hücreli karsinom daha nadirdir. Kolon kanseri dünyada en sık görülen üçüncü kanser türüdür ve erken teşhiste yaklaşık %90 hayatta kalma oranı vardır (ekrandan, 00:20:00). Hoca, iyi huylu dokularda hücre morfolojisinin (yuvarlaklık) daha düzenli olduğunu, karsinomlarda hücrelerin şeklinin bozulduğunu belirtti. Literatürde iki organ genelde ayrı ayrı (3 + 2 sınıf) çalışılmıştır. İncelenen ilk Kaggle örneğinde akciğer setinin 15.000 görüntüsü 12.000 eğitim ve 3000 doğrulama olarak bölünmüş, test için yine aynı 15.000 görüntü kullanılmıştır (ekrandan, 00:25:00); hoca bu durumda test için veri kalmadığını, bunun yerine 5 katlı çapraz doğrulama yapılması gerektiğini söyledi. Literatürde bir çalışma iki girişli (ham ve ön işlenmiş görüntü; evrişim ve ayrılabilir evrişim blokları) kapsül ağıyla %99,58 doğruluk bildirmiştir; ön işleme olarak renk dengeleme, gama düzeltmesi, keskinleştirme ve çok ölçekli füzyon kullanılmıştır (ekrandan, 00:30:00). Bir başka çalışmada 768 x 768 görüntülerden yamalar alınarak 20.000 görüntülük setler oluşturulmuştu; hoca bunun yeniden boyutlandırma değil yama çıkarma olduğunu, 384'lük yamalarla 4 kat (20.000), 192'lik yamalarla 16 kat (80.000) çıkacağını hesapladı. Seçilen yöntem ViT'tir: görüntü yamalara bölünür, düzleştirilir ve her yamanın konumu sıra numarasıyla birlikte kodlayıcıya verilir; böylece küme olarak verilen yamalar konum bilgisini kaybetmez.

> **Ders sonrası not:** Slaytta ViT'in CNN'i "hesaplama verimliliği ve doğrulukta 4 kat geçtiği" yazıyor (ekrandan, 00:35:00). ViT makalesindeki iddia büyük olasılıkla doğruluğun 4 katına çıkması değil, benzer ya da daha iyi doğruluğa yaklaşık 4 kat daha az ön eğitim hesabıyla ulaşılmasıdır.

- **Meme kanseri MR veri seti.** 922 hastalık Duke veri seti her hasta için farklı MR serilerini (T1, yağ baskılı ve kontrast sonrası fazlar) DICOM olarak içerir; yaklaşık 360 GB'tır. Klinik tabloda ER, PR (0 = negatif, 1 = pozitif), HER2 (0 = negatif, 1 = pozitif, 2 = sınırda) ve moleküler alt tip kodları bulunur (ekrandan, 00:45:00). Anotasyon tablosu tümör kutusunun satır, sütun ve kesit aralığını verir. Ekranda incelenen bir hastada tümör 97 ile 121. kesitler arasında, satırlarda 328-374, sütunlarda 404-446 aralığında görünmektedir; hoca kutu boyutlarının değişken olduğunu (örneğin 46 ve 21 piksel) gösterip sabit bir üst sınır boyutu seçilerek kırpılabileceğini söyledi. Literatürde hastaların bir alt kümesiyle çalışılmış ve farklı kontrast serileri ayrı ağlarla eğitilmiştir. Veri setinin temel makalesinde Table 3, eğitim ve test kümelerindeki hasta dağılımını moleküler alt tip (Luminal A, Luminal B, HER2, TNBC) ve reseptör durumuna göre verir (ekrandan, 01:00:00). Hoca buna göre ER, PR, HER2 ve moleküler alt tip için ayrı sınıflandırma modelleri kurulacağını, her hastanın tümörlü kesit sayısı kadar eğitim örneği oluşacağını belirtti. Başlangıç yöntemi olarak hazır ağlarla (ResNet, DenseNet, Inception, Xception) transfer öğrenmesi önerildi.

- **MATLAB ile kolorektal doku sınıflandırması.** NASNet-Mobile ile 7 sınıflı veri setinde 5 katlı çapraz doğrulama ortalaması yaklaşık %70-74 oldu. Asıl sorun bellekti: PNG veri seti yaklaşık 12 GB, MATLAB Drive sınırı 5 GB. JPG'ye çevirmek boyutu yaklaşık 2,6 GB'a indirdi. Hoca veriyi 1000'er örneklik parçalarla eğitip ağ ayarlarını kaydederek sıradaki parçayla devam etmeyi (zaman alıcı olsa da), ya da Python'a geçmeyi önerdi; başka transfer öğrenmesi ağlarıyla (DenseNet, ResNet-50, Inception, Xception) karşılaştırma yapılmasını istedi.

- **Graf dikkat ağlarıyla bölütleme.** MoNuSeg verisini PyTorch Geometric'e uygun bir veri seti sınıfına dönüştürme kodu yazıldı (ekrandan, 01:10:00). İncelenen bir mimari aynı görüntüde GCN ve CNN'i birlikte çalıştırıp füzyon ağıyla birleştirir; graflar birbirinden uzak nesneleri temsil etmede, CNN'ler yerel bölgelerde iyidir. SPGAT ise farklı genişleme oranlarına sahip 3B evrişim kollarından graflar kurup spektral dikkatle birleştirir (ekrandan, 01:15:00). Süperpiksel yöntemi elle seçilen bir parametreye bağlı olduğundan, ağın bu ilişkiyi kendisinin öğrendiği bir yapı tercih edildi; hedef önce mevcut modeli çalıştırıp sonra fikirleri eklemektir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
