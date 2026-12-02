# Ders 10 Çalışma Özeti

## Genel Konular

- Dersin biçimi
  - Ders, öğrencilerin dönem projelerini sunduğu bir oturumdur. Üç proje sunuldu; üçü de görüntüden doğal dilde açıklama üretme (görüntü altyazılama, image captioning) ve açıklanabilirlik üzerinedir. Her sunumdan sonra hoca kodu, mimariyi ve tasarım kararlarını sorguladı.
- Proje 1: Uzaktan algılama (uydu) görüntüleri için dikkat mekanizmalı altyazılama
  - Problem: uydu görüntülerinin hacmi hızla artıyor, elle yorumlanması zaman alıcı ve hataya açık; afet tespiti, arazi kullanımı ve şehirleşme analizi için görüntülerden otomatik anlamsal bilgi çıkarmak gerekiyor. Uydu görüntüleri çok ölçekli, yüksek çözünürlüklü ve karmaşık sahneler içerdiği için dil üretimini zorlaştırır ve aşırı uyum (overfitting) riskini artırır (ekrandan, 00:10:00).
  - Literatür: ilk çalışmalar CNN kodlayıcı + LSTM çözücü (Show and Tell, Vinyals vd., CVPR 2015) kullanır; görüntü tek bir global öznitelik vektörüyle temsil edildiği için ayrıntılar kaybolur. Dikkat (attention) mekanizması her kelime adımında görüntünün farklı bölgesine odaklanmayı sağlar. Uzaktan algılamada RSICD veri seti (Lu vd., 2017) temel kaynaktır (ekrandan, 00:10:00).
  - Amaç yeni bir yöntem önermek değil, attention tabanlı kodlayıcı-çözücü yaklaşımının uydu görüntülerindeki başarısını ve sınırlamalarını analiz etmektir.
  - Veri: RSICD; havaalanı, liman, yerleşim, tarım arazisi, doğal alan gibi kategoriler; her görüntüye insanlarca yazılmış 5 referans açıklama. Bölünme: 8734 eğitim, 1000 doğrulama, 1093 test görüntüsü. Görüntüler CSV içinde bayt dizisi olarak gömülüdür; önce RGB'ye çevrildi.
  - Metin ön işleme: birleşik yazılmış açıklamalar düzenli ifade (regex) ile ayrıldı, küçük harfe çevrildi, noktalama ve fazla boşluk silindi, anlamca aynı (yinelenen) cümleler elendi; eğitim açıklamalarından kelime frekansına göre sözlük kuruldu ve indeks atandı.
  - Görüntü ön işleme: 224×224 boyutuna getirme, 3 kanallı RGB, ImageNet ortalama ve standart sapmasıyla normalizasyon; veri artırma yapılmadı.
  - Mimari (ekrandan, 00:15:00): Girdi görüntü → ResNet-50 kodlayıcı (son sınıflandırma katmanı çıkarılmış) → öznitelik haritaları ($49\times 2048$) → attention → bağlam vektörü → LSTM çözücü → çıktı kelime; döngü cümle sonu belirteci `<eos>` gelene kadar sürer.
  - Attention: 49 bölgenin her biri için kodlayıcı öznitelikleri ve LSTM gizli durumundan bir uyum skoru üretilir, softmax ile dikkat ağırlıklarına çevrilir, öznitelikler bu ağırlıklarla çarpılıp toplanarak bağlam vektörü elde edilir. Örnek: "ağaç" kelimesinde yeşil alanlara, "yol" kelimesinde gri şeritlere odaklanır.
  - LSTM çözücü girdileri: önceki kelimenin gömmesi (word embedding), bağlam vektörü ve önceki gizli durum; çıktı kelime olasılık dağılımıdır.
  - Eğitim: iki aşamalı strateji (önce kodlayıcı dondurulup yalnız çözücü eğitildi, sonra kodlayıcının üst katmanları düşük öğrenme oranıyla ince ayarlandı); Adam, batch 32, çapraz entropi kaybı; kodlayıcı ve çözücü için ayrı öğrenme oranları; erken durdurma kayba göre değil CIDEr skoruna göre yapıldı.
  - Sonuçlar (sözlü): CIDEr yaklaşık 0,698, METEOR 0,420; BLEU-1'den BLEU-4'e skorlar 0,6 dolayından 0,2 dolayına iner. Test sonuçları doğrulama sonuçlarına yakın.
  - Güçlü yanlar: bölge odaklı öğrenme, baskın nesneleri yakalama. Zayıf yanlar: overfitting eğilimi, nadir nesneler için genel ifadeler, karmaşık uzamsal ilişkileri ve küçük ayrıntıları anlatamama. Gelecek iş: Transformer tabanlı mimariler, çok başlı dikkat, daha büyük veri, arazi sınıflandırma ve değişim tespitiyle bütünleşik sistemler (ekrandan, 00:20:00).
- Proje 2: Visual Genome üzerinde bölgesel (nesne tabanlı) görüntü altyazılama
  - Fikir: tüm sahneyi tek çerçevede açıklamak bilgi kaybına yol açar; dikkat çekici bölgeler ayrı ayrı tespit edilip her biri için açıklama üretilir.
  - Literatür (ekrandan, 00:35:00): Vinyals vd. CNN + LSTM; Zhou vd. BLIP-2 (ViT-g ve OPT 2.7B dil modeli) ile tıbbi görüntü altyazılama; Limbu ve Banerjee radyoloji görüntülerinde BLIP ince ayarı, dondurulmuş kodlayıcı ile yalnız çözücü eğitiminin tam ince ayara göre çok daha kısa sürede güçlü sonuç verdiği.
  - İki aşamalı hibrit mimari: görüntü YOLO (YOLO11) ile işlenir, sınırlayıcı kutularla bölgeler kırpılır, kırpılan bölgeler BLIP'e verilip her bölge için açıklama üretilir. Karşılaştırma için çok modlu bir LLaMA modeli de denendi.
  - Veri: donanım kısıtı nedeniyle 2554 görüntü; bölge açıklamaları ve soru-cevap çiftleri JSON dosyaları kullanıldı; %80 eğitim, %10 doğrulama, %10 test; JSON dosyaları görüntü kimliğiyle senkronlanıp küçültüldü.
  - BLIP: çok modlu kodlayıcı-çözücü karışımı (multimodal mixture of encoder-decoder); görsel transformer (ViT) görüntüyü gömmeye çevirir; tek modlu metin kodlayıcı, görüntüye dayalı metin kodlayıcı ve görüntüye dayalı metin çözücü bileşenleri vardır.
  - YOLO11: omurga (backbone) öznitelik çıkarır, boyun (neck) öznitelikleri birleştirir, tespit başı (detection head) kutu ve sınıf tahmini yapar; C3k2 blokları, SPPF katmanı ve çok ölçekli füzyon kullanır.
  - LLaMA (çok modlu) mimarisi (ekrandan, 00:40:00): 32 katmanlı standart ve 8 katmanlı global vizyon kodlayıcıları; görsel bilgi çapraz dikkat (cross attention) katmanlarıyla dil modeline enjekte edilir.
  - Üç ince ayar denemesi (ekrandan, 00:45:00):

    | | İnce Ayar 1 | İnce Ayar 2 | İnce Ayar 3 |
    |---|---|---|---|
    | Eğitim kaybı | 2.7297 | 3.1254 | 0.1819 |
    | Validasyon kaybı | 3.1552 | 3.4560 | 1.0101 |

    - 1: görme ve metin katmanları birlikte (24 katman), öğrenme oranı 1e-5, az epoch; tekrarlayan metin üretti.
    - 2: görme kodlayıcısı donduruldu, yalnız 12 katmanlı metin çözücüsü eğitildi, öğrenme oranı 5e-5; en yüksek validasyon kaybı.
    - 3: 10 epoch, yalnız görüntü ve bölge açıklamaları girdi (soru-cevap çiftleri çıkarıldı); en kararlı sonuç.
  - Gözlem: YOLO kutularıyla kırpılan bölgelerde metrikler daha düşük çıktı; olası sebep YOLO'nun farklı bir veri setiyle (farklı sınıf kümesiyle) eğitilmiş olması. Öneri: YOLO'yu Visual Genome nesneleriyle eğitmek.
- Proje 3: Bitki yaprağı hastalığını sınıflandıran ve kararını açıklayan sistem
  - Amaç: yalnız etiket veren değil, kararını açıklayan bir sistem. Girdi tek yaprak görüntüsü; çıktılar sınıf etiketi, Türkçe açıklama cümlesi ve Grad-CAM ısı haritası (ekrandan, 01:00:00).
  - Veri: PlantVillage (kontrollü, temiz; 38 sınıf; sağlıklı ve hastalıklı yapraklar), RGB sürüm, 224×224, %80/%10/%10 bölünme.
  - Sınıflandırıcı: ImageNet ön eğitimli ResNet-18; son katman sınıf sayısına göre değiştirildi, önce yalnız bu katman eğitildi; Adam, çapraz entropi, 5 epoch; en iyi doğrulama makro F1'ine göre model seçildi. Test: doğruluk yaklaşık %91, makro F1 yaklaşık %88.
  - Açıklayıcı: ResNet-18 öznitelikleri LSTM çözücünün başlangıcına verilir; her sınıf için bir şablon Türkçe cümle tanımlanıp hedef olarak kullanıldı, token düzeyinde çapraz entropiyle eğitildi. BLEU yaklaşık %95; şablon cümle kullanıldığı için yüksek BLEU beklenen bir sonuçtur.
  - Grad-CAM: ResNet'in son evrişim katmanından seçilen sınıfın gradyanlarıyla ısı haritası üretilip yaprağın üzerine bindirilir; lekeli bölgelerde yoğunlaşması beklenir, ama bazı örneklerde ilgisiz bölgeleri işaretledi.
  - Kısıtlar: kontrollü veri (gerçek tarla görüntülerinde gürültü ve ışık farkları), şablon cümlelerin esneksizliği, Grad-CAM'in tek katmana bakması.

## Hocanın Özellikle Vurguladığı Kısımlar

- Üç çıktının birbirinden bağımsız olması sorunu
  - Proje 3'te sınıflandırıcı ve açıklayıcı ayrı ağlar olduğu için ürettikleri sonuç birbiriyle çelişebilir. Hoca önce sınıflandırmayı, sonra açıklamayı yapan bağlı bir yapı önerdi: Grad-CAM zaten sınıflandırıcının katmanlarından üretilir; açıklayıcıya orijinal görüntü, bulunan sınıf ve Grad-CAM görüntüsü birlikte verilmelidir.
  - Kolay bir uygulama yolu: bulunan sınıfı bir resmin içine yazı olarak yazmak, Grad-CAM görüntüsü, orijinal görüntü ve bu yazı resmini tek bir resimde birleştirmek (concatenation) ve bunu BLIP gibi bir modele "açıkla" diye vermek.
- Sunum tasarımı
  - Slayta kendine ait notlar ve uzun metinler konmamalı; anlatırken bakılacak notlar ayrı bir kağıtta tutulmalı. Görsel ağırlıklı slaytlar ve grafik üzerinde fare ile gösterilerek yapılan açıklama iyi bir yaklaşımdır. Slaytlar arasında sık ileri geri atlamak dinleyicinin takibini bozar.
- Kullanılan araçlara hakimiyet
  - Hoca kodda kullanılan kütüphanelerin ve katmanların (pandas, DataFrame, SPPF gibi) ne olduğunu bilmenin ve yapay zeka araçlarıyla üretilen kodun anlaşılmasının önemini vurguladı; öğrencinin kendisinin yapması ve öğrenmesi gerektiğini söyledi.

## Kısa Tekrar Notları

- Görüntü altyazılamanın klasik yapısı: CNN kodlayıcı + LSTM çözücü. Global vektör yerine attention ile uzamsal öznitelikler ($49\times2048$, ResNet-50 için $7\times7$ ızgara) kullanılır.
- Attention adımları: uyum skoru → softmax → ağırlıklı toplam → bağlam vektörü; her zaman adımında yeniden hesaplanır.
- Altyazılama metrikleri: BLEU (n-gram eşleşmesi), METEOR (kök ve eş anlam), CIDEr (sahneye özgü ayırt edicilik); erken durdurma CIDEr'e göre yapılabilir.
- BLIP ince ayarında görme kodlayıcısını dondurup yalnız metin çözücüyü eğitmek hızlıdır; uygun girdi (yalnız bölge açıklamaları) ve yeterli epoch kaybı belirgin düşürdü.
- Hazır nesne tespit modeli farklı sınıf kümesiyle eğitildiyse hedef veri setinde kırpma kalitesi düşer.
- Grad-CAM sınıflandırıcının son evrişim katmanının gradyanlarından üretilir; açıklama modülü sınıflandırıcıdan bağımsızsa çelişki çıkabilir.
- Şablon cümlelerle eğitilen açıklayıcıda yüksek BLEU yanıltıcıdır.

## Detaylı Açıklamalar

- Dikkat mekanizmalı altyazılama
  - ResNet-50'nin son sınıflandırma katmanı çıkarıldığında 224×224 girdi için $7\times7$ uzamsal ızgarada 2048 kanallı öznitelik haritası kalır; bu, 49 bölge × 2048 boyutlu bir matris olarak düzleştirilir. Çözücü her kelimeyi üretirken bu 49 bölgeye ayrı ağırlık verir. Ağırlıklar softmax ile normalize edildiği için toplamları 1'dir; bağlam vektörü bölge özniteliklerinin ağırlıklı ortalamasıdır. Böylece model "nehir" derken su bölgesine, "köprü" derken köprüye bakar. Örnek çıktılar: "many green trees are on two sides of river with bridge over it", "a playground is surrounded by many green trees and several buildings" (sözlü). Hatalı örneklerde model sahnede olmayan bir nehirden söz etti.
  - Veri seti ön işlemede yinelenen cümleler elendikten sonra eğitim kümesinde 29.719 açıklama kaldı (ekrandan, 00:30:00); dedup olmasaydı 8734 × 5 = 43.670 açıklama beklenirdi. Doğrulama ve test için satır sayıları 5051 ve 5093 olarak yazdırıldı (ekrandan, 00:30:00).
- Bölgesel altyazılama ve BLIP ince ayarı
  - Ön eğitimli BLIP, YOLO ile kırpılmış bölgelerde genelde makul açıklama üretse de bazen görüntüde olmayan ayrıntılar uydurdu ("a man in a blue jacket" gibi). İlk ince ayarda model aynı kelimeyi tekrarlayan metin üretti, ikincisinde bazı görüntüler için "photo of" deyip boş bıraktı; üçüncüde kırmızı araba, kısa saç, tişört üzerindeki yazı gibi ayrıntıları yakaladı. Veri seti sınıfı, JSON'daki her bölge için görüntü yolunu ve "phrase" açıklamasını örnek olarak toplar ve işlemciye `max_length=32` ile verir (ekrandan, 00:50:00). Eğitimde görme kodlayıcısı dondurulup metin kısmı aktif bırakıldı; öğrenme oranının dalgalanmadan değişmesi için bir zamanlayıcı fonksiyon kullanıldı.
  - Çok modlu LLaMA, kutu koordinatlarına ihtiyaç duymadan sahnedeki nesneleri başarıyla tanımladı, ancak büyük modeller donanım gereksinimi yüzünden gerçek zamanlı kullanıma uygun olmayabilir.
- Açıklanabilir yaprak hastalığı sistemi
  - Sistem üç ayrı çıktı üretir: sınıflandırıcı etiket verir, LSTM açıklayıcı şablon cümleyi üretir, Grad-CAM ısı haritası çizer. Hoca sorduğunda açıklayıcının yalnız görüntüyü aldığı, tahmin edilen sınıfı ya da Grad-CAM'i girdi olarak almadığı, yani üç ayrı ağ olduğu ortaya çıktı. Hoca bunların birbirine bağlanması ya da üçünü birden yapan tek model kurulması gerektiğini söyledi.
  - Gelecek iş: gerçek tarla fotoğraflarıyla ince ayar, şablon yerine Transformer tabanlı gerçek bir altyazı modeli, farklı açıklanabilirlik yöntemleri ve farklı katmanlardan ısı haritaları.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
