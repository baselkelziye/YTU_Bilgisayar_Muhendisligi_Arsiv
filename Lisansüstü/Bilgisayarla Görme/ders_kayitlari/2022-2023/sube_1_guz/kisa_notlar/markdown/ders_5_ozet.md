# Ders 5 Çalışma Özeti

## Genel Konular

- Dersin biçimi: öğrenci proje ve makale sunumları
  - Bu derste beş öğrenci, seçtikleri bir makaleyi ve makalenin kodunu (çoğunlukla Colab ya da yerel ortamda) anlattı. Hoca her sunum sırasında ve sonunda sorular sordu, kodun kritik kısımlarını göstermelerini istedi.
  - Konular: Daugman algoritmasıyla iris bölütleme, hiperspektral görüntülerin yarı denetimli sınıflandırılması (X-GPN), üretken modelin gizli uzayında arama ile yüz görüntüsü iyileştirme (PULSE), basit CNN topluluklarıyla (ensemble) MNIST rakam tanıma, OCR kullanmadan doküman anlama (Donut).
- İris tanıma ve Daugman'ın integro-diferansiyel operatörü
  - İris desenleri kişiye özgüdür, yaşla değişmez; temassız ve uygulaması basit bir biyometrik yöntemdir (ekrandan, 00:10:00). Havaalanında pasaport kontrolü gibi kimlik doğrulama uygulamalarında kullanılır.
  - İris tanıma sistemi ilk olarak 1987'de Flom ve Safir tarafından önerildi; 1994'te John Daugman iris analizine dayalı biyometrik kimlik sisteminin patentini aldı (ekrandan, 00:10:00).
  - Akış: görüntü alma, bölütleme (göz bebeği ve iris sınırlarının bulunması), normalizasyon, kodlama ve veri tabanına kayıt / karşılaştırma. Göz bebeğine düşen ışık yansımaları eşikleme ve delik doldurma ile düzeltilir.
  - Operatör (ekrandan, 00:15:00): $\max_{(r,x_0,y_0)} \left| G_\sigma(r) * \dfrac{\partial}{\partial r} \oint_{r,x_0,y_0} \dfrac{I(x,y)}{2\pi r}\, ds \right|$. Merkez $(x_0,y_0)$ ve yarıçap $r$ olan bir çember boyunca ortalama parlaklık alınır, bunun $r$'ye göre türevi Gauss ile yumuşatılır ve türevin en büyük olduğu çember sınır kabul edilir.
  - Yarıçap arama aralığı iris yarıçapına göre: $R_{min}=R_{IR}\times0.1$, $R_{max}=R_{IR}\times0.8$; açı adımı $\theta=10^\circ$ için $n=36$ örnek nokta (ekrandan, 00:15:00).
  - Kodda çizgi integrali, çember üzerindeki noktaların parlaklıklarının toplanmasıyla yapılır; yalnız belirli açı aralıkları ($1..n/8$, $3n/8..5n/8$, $7n/8..n$) toplanır ve sonuç $2s/n$ ile ortalamaya çevrilir (ekrandan, 00:30:00). Kod yorumuna göre amaç örtüşmeyi (occlusion) dışarıda bırakmaktır.
  - Uygulama iki iç içe döngü yüzünden yavaştır; döngüler vektörleştirilirse hızlanacağı söylendi.
- Hiperspektral görüntülerin yarı denetimli sınıflandırılması
  - Hiperspektral görüntü, RGB'nin üç bandı yerine çok sayıda dar spektral banttan oluşur; her malzemenin (toprak, su, bitki) kendine özgü bir spektral imzası vardır ve sınıflandırma bu imzalara göre piksel düzeyinde yapılır.
  - Kullanım alanları: çevre ve deprem hasar tespiti, askeri tespit, madencilik, tıpta erken teşhis.
  - Denetimsiz öğrenmede etiket yoktur, denetimli öğrenmede bütün verinin etiketli olması gerekir ve etiketleme pahalıdır. Yarı denetimli öğrenme az sayıda etiketli veriyle model eğitir, etiketsiz verilere sözde etiket (pseudo-label) verip ikisiyle birlikte yeniden eğitir (ekrandan, 00:40:00).
  - Veri kümesi Pavia Üniversitesi: $610\times340$ piksel, 103 spektral bant, 9 sınıf; zemin gerçeği (ground truth) görüntüsü test için kullanılır, her sınıftan az sayıda örnek eğitim için seçilir.
  - Yöntem: Çapraz Ölçekli Grafik Prototip Ağı (X-GPN). Çok ölçekli komşuluk matrisleri, üç ölçekte G-Conv + BatchNorm + ReLU, ardından 1B konvolüsyon + ReLU; ölçekler arası birleştirme (concat), ikinci G-Conv + BatchNorm + ReLU + Dropout; öz dallı dikkatli toplama (SBAA) ve prototip katmanı (ekrandan, 00:45:00).
  - Parametreler: ölçekler $3\times3$, $5\times5$, $7\times7$; G-Conv gizli birimleri 32, 16; 1B konvolüsyon çekirdeği $1\times3$; dropout 0,2; öğrenme oranı 0,01; 1000 epoch (ekrandan, 00:50:00). Üç ölçek, denemelerde en iyi sonucu verdiği için seçilmiştir.
- PULSE: üretken modelin gizli uzayında arama ile yüz iyileştirme
  - Klasik denetimli CNN süper çözünürlük yöntemleri piksel bazında ortalama hatayı küçülttüğü için bulanık sonuç üretir.
  - PULSE tersinden çalışır: önceden eğitilmiş bir GAN'ın (StyleGAN) ürettiği yüksek çözünürlüklü yüzler arasında, küçültüldüğünde verilen düşük çözünürlüklü görüntüye benzeyen yüzü arar. Kendisi ayrıca eğitim yapmaz (ekrandan, 01:10:00).
  - GAN: üreteç (generator) sahte örnek üretir, ayırt edici (discriminator) gerçek mi sahte mi olduğunu ayırt etmeye çalışır; ayırt edici artık ayıramadığında üreteç gerçek veri dağılımına yaklaşmıştır (ekrandan, 01:05:00).
  - Akış: yüz tespiti ve hizalama, çözünürlük düşürme (faktör 32 ya da 64), gizli uzayda optimizasyon. Kayıp olarak L2 (kare hata ortalaması) ve L1 (mutlak hata ortalaması) kullanılır.
  - Sınırlılıklar: üretilen yüz gerçek bir kişiyi temsil etmez, bu yüzden yüz tanıma için uygun değildir; yüz karşıdan görünmelidir; gürültüye karşı dayanıklıdır (ekrandan, 01:10:00).
- Basit CNN topluluklarıyla MNIST rakam tanıma
  - MNIST: $28\times28$ boyutlu el yazısı rakamlar; basit yöntemlerle yüzde 97'ye kolay ulaşılır, yüzde 99,8'in üstü zordur.
  - Topluluk (ensemble) modeli birden çok modelin birlikte kullanılmasıdır; homojen (aynı model) ya da heterojen (farklı modeller) olabilir.
  - Kullanılan M3, M5, M7 modelleri: dropout ve havuzlama yok, her konvolüsyondan sonra batch normalization var; veri artırma olarak rastgele döndürme ve öteleme.
  - Heterojen topluluk sonuçları (ekrandan, 01:45:00): M3+M3+M3 $99.7901\pm0.0014$, M5+M5+M5 $99.7925\pm0.0014$, M7+M7+M7 $99.7874\pm0.0014$, M3+M5+M7 $99.8014\pm0.0015$ (en iyi tek deneme 99,87).
  - Topluluk toplulukları ile 10 000 test görüntüsünde en iyi denemede 9 hata elde edildi.
- Donut: OCR kullanmadan doküman anlama
  - Klasik görsel doküman anlama: algılama + tanıma (OCR) ve ardından ayrıştırma. Dezavantajları: yüksek hesaplama maliyeti, dil ve doküman tipine esnek olmama, OCR hatalarının sonraki adımlara yayılması (ekrandan, 02:10:00).
  - Donut uçtan uca bir modeldir: Swin Transformer kodlayıcı ve BART kod çözücü; çıktı belirteç dizisidir ve JSON'a çevrilir. Ön eğitimde metin sol üstten sağ alta okunur (ekrandan, 02:20:00); farklı diller için sentetik doküman üreteci (SynthDoG) geliştirilmiştir.
  - Kod çözücü, bir önceki çıktıyı girdi alarak sıradaki belirteci üretir (RNN/LSTM ile metin üretimine benzer); kayıp çapraz entropidir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kodun tamamını anlatmak gerekmez
  - Hoca sunumlarda kodun satır satır okunması yerine makaledeki denklemin kodda nerede ve nasıl gerçekleştirildiğinin, ağın nasıl tanımlandığının gösterilmesini istedi.
- Yöntemin dayandığı modeli anlamak
  - PULSE sunumunda hoca, StyleGAN ve gizli uzayı anlaşılmadan makalenin anlaşılamayacağını söyledi; önce önceki çalışmaların ne yaptığı, sonra makalenin getirdiği yeniliğin anlatılması gerektiğini vurguladı.
- Küçük farklara şüpheyle bakmak
  - MNIST sonuçlarında modeller arasındaki farkın on binde bir mertebesinde olduğunu, deneyler tekrarlandığında sıralamanın değişebileceğini söyledi. Bu yüzden güven aralığının (confidence interval) nasıl hesaplandığı önemlidir.
- İntegral, ayrık ortamda toplamdır
  - Daugman kodunda çizgi integralinin çember üzerindeki piksellerin toplanmasıyla gerçekleştirildiğini hoca açıkça belirtti.

## Kısa Tekrar Notları

- Daugman operatörü: çember boyunca normalize parlaklık integralinin yarıçapa göre türevi, Gauss ile yumuşatılır, mutlak değeri en büyük olan $(r,x_0,y_0)$ seçilir.
- Kodda çizgi integrali = belirli açı aralıklarındaki piksel toplamı, $2s/n$ ile ortalama.
- Yarı denetimli öğrenme: az etiketli veri + etiketsiz veriye sözde etiket.
- Pavia Üniversitesi: $610\times340\times103$, 9 sınıf.
- X-GPN: çok ölçekli graf konvolüsyonu + 1B konvolüsyon + dikkatli toplama + prototip katmanı.
- PULSE: GAN gizli uzayında, küçültülmüş hâli girdiye benzeyen yüksek çözünürlüklü görüntüyü arar; eğitim yapmaz.
- GAN: üreteç ile ayırt edicinin rekabeti.
- Ensemble: homojen ya da heterojen; MNIST'te M3+M5+M7 en iyi ortalama.
- Güven aralığı ortalama doğruluk için verilir; en iyi tek deneme bu aralığın dışında kalabilir.
- Donut: OCR'sız, Swin kodlayıcı + BART kod çözücü, çıktı JSON.

## Detaylı Açıklamalar

- İris bölütleme kodunda görüntü okunup gri tonlamaya ve $[0,1]$ aralığına çevrilir, aday merkez noktaları üzerinde döngü kurulur. Her aday merkez için `partialDerivative` fonksiyonu farklı yarıçaplarda çizgi integralini hesaplar, yarıçapa göre farkını (`diff`) alır ve Gauss ile yumuşatır; en büyük bulanık türev değeri ve yarıçapı saklanır (ekrandan, 00:25:00). En büyük değeri veren nokta göz bebeği merkezi kabul edilir ve aynı işlem iris sınırı için tekrarlanır.
- Çizgi integrali fonksiyonunda çember $n$ açıya bölünür (kodda 600). Hoca, toplamanın neden yalnız bazı açı aralıklarında yapıldığını sordu; sonuçta üç aralıkta toplama yapıldığı, kod yorumunda bunun örtüşmeyle ilgili olduğu görüldü. Hocanın yorumu açısal bir histogram gibi belirli açı bölgelerindeki değerlerin alındığı yönündeydi.

> **Ek bilgi (derste anlatılmadı):** Toplanan aralıklar çemberin sağ ve sol yanlarına karşılık gelir; üst ve alt bölgeler göz kapakları ve kirpiklerle örtüldüğü için büyük olasılıkla dışarıda bırakılır. $n=600$ için toplanan nokta sayısı yaklaşık $n/2$ olduğundan $2s/n$ yaklaşık ortalama parlaklığı verir.

- X-GPN sunumunda graf konvolüsyon katmanının Keras üzerine yazılmış özel bir katman olduğu, her ölçekte iki G-Conv katmanı ve 0,2 oranlı dropout kullanıldığı, ölçek çıktılarının toplanıp softmax ile sınıf olasılıklarına çevrildiği kodda gösterildi (ekrandan, 00:55:00). Eğitim için her sınıftan rastgele belirli sayıda (örneğin 25) piksel seçilip eğitim kümesi, geri kalanı test kümesi yapılır.
- PULSE kodunda sentez ağı ve eşleme ağı önceden eğitilmiş ağırlıklarla yüklenir, ağırlıklar dondurulur (`requires_grad = False`), LeakyReLU (eğim 0,2) kullanılır (ekrandan, 01:15:00). Rastgele gizli vektörler ve gürültü tensörleri üretilir, optimizasyon algoritmasıyla (SGD, Adam vb.) gizli vektör güncellenir, her adımda kayıp hesaplanır ve en küçük kayıplı görüntü saklanır (ekrandan, 01:20:00). Hoca bunu "modelin hafızasındaki yüzler arasından, düşük çözünürlüklü görüntüye en çok benzeyeni gizli uzayda aramak" diye yorumladı.
- MNIST tablosunda M3+M5+M7 için $99.8014\pm0.0015$ aralığı $[99.7999,\ 99.8029]$'dur; en iyi doğruluk 99,87 bu aralığın içinde değildir. Hoca buradan aralığın tek bir denemenin değil, çok sayıda denemenin ortalamasının güven aralığı olduğunu çıkardı. M3+M5+M7 ile M5+M5+M5 ortalamaları arasındaki fark 0,0089 yüzde puandır; bu, 10 000 test görüntüsünde ortalama 1'den az görüntüye karşılık gelir.
- MNIST eğitim kodunda veri kümesi sınıfı `__len__` ve `__getitem__` fonksiyonlarını tanımlar; görüntü $28\times28$'e yeniden biçimlendirilip 255'e bölünerek tensöre çevrilir (ekrandan, 02:00:00). Eğitimde en fazla 20 derece rastgele döndürme, yığın boyutu 120 kullanılır. Test aşamasında `torch.no_grad()` altında doğru tahmin sayısı hesaplanır ve en iyi model kaydedilir (ekrandan, 02:05:00).
- Donut demosunda bir market fişi Gradio arayüzüyle modele verildi; model ürün adlarını ve fiyatları iç içe JSON yapısına yerleştirdi. Türkçeye özgü bazı harfleri (Ç gibi) eğitim verisinde olmadığı için okuyamadığı, bazı alanları yanlış etiketlediği görüldü.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
