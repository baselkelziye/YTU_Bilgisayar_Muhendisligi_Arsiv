# Ders 3 Çalışma Özeti

## Genel Konular

- Ek katman türleri: normalizasyon katmanları
  - Veriyi normalize etmek (ortalamayı çıkarıp standart sapmaya bölmek) makine öğrenmesinin genelinde işe yarar. Eğitimde hesaplanan ortalama $\mu$ ve standart sapma $\sigma$ test sırasında da aynen kullanılmalıdır; böylece test verisi eğitim verisiyle aynı uzaya indirgenir.
  - Asıl soru $\mu$ ve $\sigma$'nın hangi eksen üzerinden hesaplanacağıdır. Batch Normalization, Layer Normalization, Instance Normalization ve Group Normalization bu seçimle ayrılır; ayrıntısı öğrenciye bırakıldı.
  - LayerNorm örneği (ekrandan, 00:25:00): $x: N \times D$; $\mu, \sigma: N \times 1$; öğrenilen $\gamma, \beta: 1 \times D$; $y = \gamma (x - \mu)/\sigma + \beta$. Fikir: önce normalize et, sonra öğrenilen parametrelerle ölçekle ve kaydır.
- Dropout
  - Eğitim sırasında her adımda nöronların bir kısmı (ör. $p = 1/2$ olasılıkla) rastgele yok sayılır.
  - Topluluk (ensemble) yorumu: her ikili maske ayrı, parametreleri paylaşan küçük bir modeldir. 4096 birimli bir FC katmanında $2^{4096} \approx 10^{1233}$ olası maske vardır (ekrandan, 00:30:00).
  - Testte dropout yapılmaz, bütün düğümler kullanılır; bu yüzden aktivasyonlar $p$ ile çarpılarak eğitimdeki beklenen çıktıya eşitlenir (ekrandan, 00:35:00).
  - Uygulama: `U1 = np.random.rand(*H1.shape) < p` ile maske üretilir, `H1 *= U1` ile uygulanır; tahminde `H1 = np.maximum(0, np.dot(W1, X) + b1) * p` (ekrandan, 00:35:00).
- Aktivasyon fonksiyonları
  - Doğrusal olmayan fonksiyon gerekir; yalnız doğrusal fonksiyonlarla XOR gibi basit problemler bile çözülemez.
  - Sigmoid $\sigma(x) = 1/(1+e^{-x})$: çıktı 0-1 arası, $x=0$'da $1/2$. Uçlarda doymuş (saturate) olduğu için gradyan sıfıra yaklaşır; derin ağlarda gradyanlar yok olur.
  - ReLU $f(x) = \max(0, x)$ (ekrandan, 00:40:00): pozitif bölgede doymaz, hesaplaması çok ucuzdur, pratikte sigmoidden yaklaşık 6 kat hızlı yakınsar. Sorunları: çıktı sıfır merkezli değildir; $x<0$ bölgesinde gradyan sıfırdır ("ölü" nöronlar); $x=0$'da türev tanımsızdır.
  - Aktivasyon fonksiyonu hayvanat bahçesi (ekrandan, 00:45:00): Leaky ReLU $\max(0.1x, x)$, ELU ($x \ge 0$ için $x$, $x<0$ için $\alpha(e^x - 1)$), GELU $x \cdot \Phi(x)$, SiLU $f(x) = x \cdot \sigma(x)$.
- ImageNet (ILSVRC) yarışması ve derinliğin tarihi (ekrandan, 00:50:00)
  - Top-5 hata: 2010 %28.2 ve 2011 %25.8 (sığ modeller), 2012 AlexNet %16.4 (8 katman), 2013 %11.7 (8 katman), 2014 VGG %7.3 (19 katman), 2014 GoogLeNet %6.7 (22 katman), 2015 ResNet %3.6 (152 katman), 2016 %3, 2017 SENet %2.3; insan başarımı yaklaşık %5.1.
- CNN mimarileri
  - AlexNet: 11×11 conv (96) → 5×5 conv (256) → pool → 3×3 conv (384) → pool → 3×3 conv (384) → 3×3 conv (256) → pool → FC 4096 → FC 4096 → FC 1000 → softmax (ekrandan, 00:55:00). Filtre boyutlarının seçiminin belirli bir mantığı yoktur; FC katmanları çok fazla parametre ve bellek gerektirir.
  - VGG: hep 3×3 konvolüsyon; her havuzlamada uzamsal boyut yarıya inerken filtre (kanal) sayısı iki katına çıkar (64 → 128 → 256 → 512), böylece hacim yaklaşık sabit tutulur. VGG16 ve VGG19 vardır.
  - Küçük filtre gerekçesi: üst üste konan 3×3 konvolüsyonlar alıcı alanı (receptive field) büyütür; her katman yeni bir doğrusal olmayanlık ekler; parametre sayısı büyük tek filtreye göre azalır.
  - ResNet: belirli bir derinlikten (yaklaşık 20 katman) sonra düz ağlarda başarı düşer; bu aşırı öğrenmeden değil, optimizasyon güçlüğünden kaynaklanır. Çözüm artık blok: $H(x) = F(x) + x$; katmanlar $F(x) = H(x) - x$ farkını öğrenir (ekrandan, 01:10:00).
  - Tam ResNet: başta 7×7 konvolüsyonlu gövde (stem) ve havuzlama, her biri iki 3×3 konvolüsyonlu artık bloklar, belirli aralıklarla filtre sayısını ikiye katlayıp adım 2 ile uzamsal örnek azaltma, sonda havuzlama + FC 1000 + softmax (ekrandan, 01:15:00). 18, 34, 50, 101 ve 152 katmanlı sürümleri vardır.
- Ağırlık başlatma
  - Çok küçük başlatma (`W = 0.01 * np.random.randn(Din, Dout)`) 6 katmanlı, 4096 genişlikli ağda aktivasyonları katman katman sıfıra götürür (ortalama 0.26'dan 0.00'a; ekrandan, 01:35:00). Daha büyük katsayıyla aktivasyonlar büyür.
  - Katman boyutuna bağlı ölçekleme (ReLU için $\sqrt{2/D_{in}}$) ile aktivasyonların ortalaması yaklaşık 0.57, standart sapması yaklaşık 0.8 düzeyinde kalır.
- Düzenlileştirme (regularization) ve veri ön işleme
  - Ortak kalıp (ekrandan, 01:40:00): eğitimde rastgelelik ekle, $y = f_W(x, z)$; testte rastgeleliğin ortalamasını al, $y = f(x) = E_z[f(x,z)] = \int p(z) f(x,z)\,dz$.
  - Örnekler: kayba eklenen L1/L2 terimleri, dropout, normalizasyon, veri çoğaltma.
  - Kanal başına merkezleme ve ölçekleme: veri kümesi için kanal başına ortalama ve standart sapma önceden hesaplanır.
- Veri çoğaltma (data augmentation)
  - Yatay çevirme, rastgele kırpma ve ölçekleme, renk/kontrast/parlaklık değişimi, görüntünün rastgele bir bölümünü kapatma (cutout; küçük veri kümelerinde iyi çalışır).
  - ResNet eğitimi: $L \in [256, 480]$ rastgele seç, kısa kenar $L$ olacak biçimde yeniden boyutlandır, rastgele 224×224 yama al. Test zamanı çoğaltma: 5 ölçek {224, 256, 384, 480, 640}, her ölçekte 10 kırpma (4 köşe + merkez, + çevrilmişleri) (ekrandan, 01:45:00).
- Aktarımlı öğrenme (transfer learning, ince ayar)
  - Alt katmanlar kenar, nokta, yönlü çizgi gibi genel özellikler; üst katmanlar daha karmaşık ve probleme özgü özellikler öğrenir (AlexNet ilk katman filtreleri 64×3×11×11; ekrandan, 01:50:00).
  - Karar tablosu (ekrandan, 01:55:00): benzer veri + az veri → son katmanda doğrusal sınıflayıcı; benzer veri + çok veri → tüm katmanlara ince ayar; çok farklı veri + az veri → zor durum; çok farklı veri + çok veri → ince ayar ya da sıfırdan eğitim.
  - Model hayvanat bahçeleri (PyTorch, Hugging Face) önceden eğitilmiş modelleri kolay erişilir kılar.
- Hiperparametre seçimi
  - Adımlar (ekrandan, 02:00:00): başlangıç kaybını kontrol et; küçük bir örneklemde aşırı öğren; tüm veri ve küçük ağırlık azaltmayla (weight decay) kaybı ~100 iterasyonda belirgin düşüren öğrenme oranını bul (denenecek değerler 1e-1 … 1e-5); kaba ızgara ile 1-5 epok eğit; ızgarayı daralt ve daha uzun eğit; kayıp ve doğruluk eğrilerine bak; döngüyü tekrarla.
  - Eğriler: eğitim doğruluğu artarken doğrulama düşüyorsa aşırı öğrenme (düzenlileştirme ya da daha çok veri); eğitim ve doğrulama çok yakınsa eksik öğrenme (daha büyük model, daha uzun eğitim) (ekrandan, 02:05:00).
  - Rastgele arama ızgara aramasından iyidir: önemli parametrenin daha çok farklı değeri denenir (ekrandan, 02:10:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Eğitim ve test tutarlılığı
  - Normalizasyonda eğitimin $\mu$ ve $\sigma$'sı testte de kullanılmalı; dropout'ta test sırasında $p$ ile ölçekleme unutulmamalı; test zamanı çoğaltmada eğitimdeki rastgeleliğin ortalaması alınmalı.
- Derinlik ve doğrusal olmayanlık
  - Her yeni katman yeni bir doğrusal olmayanlık demektir; bu da daha karmaşık problemlerin çözülebilmesini sağlar.
- ResNet'in önemi
  - 22 katmandan 152 katmana çıkılması devrim niteliğindedir; katman eklemek tek başına yetmez, gradyan akışını sağlayan bir yapı (artık bağlantı) gerekir.
- Önceden eğitilmiş modellerin kullanımı
  - VGG16 ve ResNet ağırlıkları yayımlanmıştır; son katmanlar atılıp yerine probleme uygun yeni bir FC katmanı eklenerek ya da gövde özellik çıkarıcı olarak kullanılarak bugün de yararlanılır.
- Hiperparametre seçimi bilimden çok deneyimdir
  - Eğitim uzun sürdüğü için önerilen adımlar zaman kazandırır.

## Kısa Tekrar Notları

- Normalizasyon: $y = \gamma (x - \mu)/\sigma + \beta$; istatistik eğitimden, testte aynen kullanılır.
- Dropout: eğitimde rastgele düşür, testte $p$ ile ölçekle; bir tür topluluk modeli.
- Sigmoid doyar ve gradyanı öldürür; ReLU hızlı ama $x<0$'da ölü nöron sorunu var; Leaky ReLU, ELU, GELU, SiLU bu sorunlara çözüm arar.
- ILSVRC: AlexNet (2012, %16.4), VGG (2014, %7.3), GoogLeNet (2014, %6.7), ResNet (2015, %3.6, 152 katman).
- VGG: hep 3×3 conv; uzamsal boyut yarıya inerken kanal sayısı iki katına çıkar.
- ResNet: $H(x) = F(x) + x$; ağ farkı ($F$) öğrenir.
- Kaiming başlatma: $W \sim \mathcal{N}(0,1) \cdot \sqrt{2/D_{in}}$.
- Düzenlileştirme kalıbı: eğitimde rastgelelik, testte ortalama.
- Aktarımlı öğrenme: az veri → son katmanı eğit; çok veri → hepsine ince ayar.
- Hiperparametre: rastgele arama ızgara aramasından iyi; eğitim/doğrulama farkı aşırı öğrenmeyi gösterir.

## Detaylı Açıklamalar

- Normalizasyon katmanları
  - Ders, önceki derste görülen konvolüsyon ve havuzlama katmanlarının ardından yeni katman türleriyle başladı. Normalizasyonda verinin ortalaması çıkarılır ve standart sapmasına bölünür. Bu işlem eğitim verisi üzerinden hesaplanır; testte yeni bir ortalama hesaplanmaz, eğitimde bulunan $\mu$ ve $\sigma$ hatırlanıp aynen uygulanır. Her satırın bir girdi (örneğin bir görüntü) olduğu bir matriste istatistiğin satır boyunca mı, sütun boyunca mı, tüm pikseller üzerinden mi alınacağı farklı normalizasyon türlerini doğurur. LayerNorm'da istatistikler her örnek için ayrı hesaplanır ($N \times 1$), öğrenilen ölçek ve kaydırma parametreleri ($\gamma, \beta$) her özelliğe ($1 \times D$) uygulanır.
- Dropout
  - Eğitimde her iterasyonda düğümlerin rastgele bir kısmı sıfırlanır; her seferinde farklı düğümler atıldığı için geriye kalan ağ yeni bir küçük model gibidir ve bu modellerin hepsinin birlikte kullanılması topluluk modellerine benzer. Testte tüm düğümler çalıştığından, $p = 1/2$ ile eğitilmiş bir ağın çıktısı eğitimdekinin yaklaşık iki katı olur; bu yüzden her dropout katmanının çıktısı $p$ ile çarpılır. Maskeyi numpy ile 0-1 arası rastgele sayılar üretip $p$'den küçük olanları 1, diğerlerini 0 yaparak elde etmek ve aktivasyonla çarpmak yeterlidir.
- Aktivasyon fonksiyonları
  - Sigmoid tarihsel olarak biyolojideki ateşleme oranına benzediği için ilk kullanılan fonksiyondur. Çok büyük ve çok küçük girişlerde eğim sıfıra yaklaşır; yalnız orta bölgede kayda değer bir gradyan vardır. Sigmoidler üst üste konduğunda gradyanlar katman katman küçülür ve yok olur. ReLU bu sorunu pozitif bölgede çözer, yalnız bir karşılaştırma gerektirdiği için üstel ve bölme içeren sigmoidden çok daha hızlıdır. ReLU'nun $x=0$'daki kırılmasına karşı GELU türevlenebilir, pürüzsüz bir eğri sunar ve bu pürüzsüzlük eğitimde yararlıdır; hesaplaması daha pahalıdır. Leaky ReLU negatif bölgede $0.1x$ vererek bilgi akışını sürdürür; ELU kırılmayı yumuşatır; SiLU girişi sigmoidiyle çarpar.
- Derinliğin önemi ve VGG
  - 2010-2011'de sığ modellerle hata %25-28 civarındaydı ve sinir ağlarına ilgi azalmıştı. 2012'de 8 katmanlı AlexNet hatayı %16.4'e indirince derin öğrenmeye ilgi patladı. VGG, AlexNet'in rastgele görünen filtre boyutları yerine hep 3×3 filtre kullanan düzenli bir tasarım getirdi. Her havuzlama sonrası kanal sayısının iki katına çıkması hacmi sabit tutma fikrine dayanır. Üst üste konan küçük filtreler büyük bir filtreyle aynı alıcı alana ulaşır; ama arada daha çok doğrusal olmayanlık bulunur ve parametre sayısı azalır.
- ResNet
  - Yaklaşık 20 katmandan sonra düz ağlarda hem eğitim hem test başarımının düştüğü görüldü; sorun aşırı öğrenme değil optimizasyondu. Daha derin bir modelin en az sığ model kadar iyi olabilmesi için sığ modelin katmanları kopyalanıp ek katmanların birim (identity) eşleme yapması yeterlidir. Artık blokta giriş $x$ iki konvolüsyon ve bir ReLU'dan geçtikten sonra ikinci ReLU'dan önce çıkışa doğrudan eklenir. Böylece ağ $H(x)$'i doğrudan değil $F(x) = H(x) - x$ farkını öğrenir; $F(x) = 0$ olduğunda blok birim eşleme olur. Bu yapı 152 katmana çıkmayı sağladı ve ResNet o yıl ImageNet ve COCO yarışmalarında birinci oldu.
- Ağırlık başlatma ve düzenlileştirme
  - Ağırlıklar çok küçük başlatılırsa aktivasyonlar derin katmanlarda sıfıra gider ve ağ öğrenmeyi bırakır; çok büyük başlatılırsa aktivasyonlar büyür. Katmanın giriş boyutuyla ölçekleme aktivasyonları düzgün bir aralıkta tutar. Düzenlileştirme genel olarak eğitimde rastgelelik ekleyip testte bu rastgeleliğin ortalamasını almaktır; dropout bunun tipik örneğidir. Veri çoğaltma da aynı kalıba uyar: eğitimde rastgele kırpma ve ölçekleme, testte sabit kırpma kümesinin ortalaması.
- Aktarımlı öğrenme ve hiperparametre seçimi
  - CNN eğitmek için çok veri gerekir. Başarılı ağların filtreleri görselleştirildiğinde alt katmanların birçok problemde işe yarayan genel yapılar öğrendiği görülür. Bu yüzden önceden eğitilmiş bir modelin alt katmanları dondurulup yalnız son katman yeniden eğitilebilir; veri çoksa tüm katmanlara ince ayar yapılır. Problem ve veri kümesi çok farklıysa ve veri azsa, daha benzer veride eğitilmiş bir model bulmak ya da daha çok veri toplamak gerekir. Hiperparametre seçiminde önce küçük örneklemde kaybı düşüren öğrenme oranı bulunur, sonra kaba bir ızgarada kısa eğitimlerle en iyi bölge seçilip ızgara daraltılır. Izgara aramasında önemli parametrenin yalnız birkaç farklı değeri denenirken, rastgele aramada aynı sayıda denemeyle önemli parametrenin her seferinde farklı bir değeri denenir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
