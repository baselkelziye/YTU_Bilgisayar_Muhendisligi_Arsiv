# Ders 13 Çalışma Özeti

## Genel Konular

- Dersin biçimi: öğrenci makale sunumları (devam)
  - Bu ders de tamamen öğrenci makale sunumlarına ayrıldı. Dokuz öğrenci, çoğu güncel bilgisayarla görme konferanslarında yayımlanmış birer makaleyi yaklaşık 15 dakikalık sunumlarla anlattı; sunumların ardından hoca soru sordu.
  - Konular: graflarda çekişmeli veri artırma (FLAG), az örnekli nesne tespiti (Label, Verify, Correct), çok görevli öğrenme dönüştürücüsü (MulT), metinden görüntü üretimi (SSA-GAN), tek etiketten çok etiketli yinelemeli öğrenme (MILe), görüntü kalitesine uyarlanan yüz tanıma kaybı (AdaFace), dönüştürücüyle çapraz görüş coğrafi konumlandırma (TransGeo), maskesiz çizim tabanlı yerel görüntü düzenleme (SketchEdit) ve özellik çizgesiyle yaşam boyu graf öğrenme (Lifelong Graph Learning).
- Graflarda çekişmeli veri artırma (FLAG)
  - Veri azsa ya da çeşitli değilse aşırı uyum (overfitting) oluşur; veri artırma, var olan veriyi değiştirerek sentetik veri üretir (görüntüde döndürme ve çevirme, metinde eş anlamlı ekleme gibi).
  - FLAG (Free Large-scale Adversarial Augmentation on Graphs), graf yapısını (kenar ekleme vb.) değiştirmeden, giriş düğümü özelliklerine çekişmeli (adversarial) pertürbasyonlar ekleyerek tamamen düğüm özellik uzayında çalışır (ekrandan, 00:10:00). "Free" çekişmeli eğitim yöntemlerinden yararlanır.
  - Çekişmeli eğitimin ana fikri: modelin gelecekteki çekişmeli örnekleri doğru sınıflandırabilmesi için eğitim setine bu tür örnekler eklemek.
  - Avantajları: birkaç satır kodla eklenir, farklı GNN modellerine (GCN, GraphSAGE, GAT, GIN, DeeperGCN) uygulanabilir, düğüm, bağlantı ve graf özellik tahmini görevlerinde çalışır, verimlidir.
  - OGB grafik özellik tahmini sonuçları (ekrandan, 00:20:00): FLAG çoğu durumda küçük ama kayda değer iyileştirme sağlar; örneğin GIN-Virtual ile ogbg-molpcba test AP değeri 27,03'ten 28,34'e çıkar (mutlak +1,31).
  - Düğüm özelliği olmayan veri kümelerinde iyileşme görülmemiş; çözüm olarak ilk düğüm özellikleri komşu kenar özelliklerinin toplamıyla oluşturulmuş (toplam, ortalamadan iyi sonuç vermiş).
  - Ablasyon: ikili toplu normalleştirme (BN), ağırlıklı pertürbasyon, mini-batch, dropout ile uyum ve "free" eğitim yönteminin katkısı incelenmiş.
- Az örnekli nesne tespiti: Label, Verify, Correct
  - İki aşamalı dedektörlerde (Faster R-CNN) önce bölge önerisi ağı ilgi bölgeleri (RoI) üretir, sonra bu bölgeler sınıflandırılır.
  - Az örnekli tespit protokolü (ekrandan, 00:30:00): 1) temel sınıfların bütün kutularıyla temel eğitim, 2) her temel ve yeni sınıf için $K$ kutuyla az örnekli ince ayar, 3) test görüntülerinde temel ve yeni sınıfların tahmini.
  - Yöntem: sözde etiketleme (pseudo-labelling) ile yeni sınıflar için aday tespitler bulunur, etiket doğrulama ile yanlış sınıflar elenir, kutu düzeltme (regresör) ile sınırlayıcı kutular iyileştirilir.
  - MS-COCO sonuçları (ekrandan, 00:35:00): ResNet-50 ile sözde etiketleme, temel modele göre nAP'yi 10 atışta 11,4'ten 17,6'ya, 30 atışta 16,6'dan 25,5'e çıkarır. Swin-S omurgasıyla 19,0 ve 26,8 elde edilir.
- Çok görevli öğrenme dönüştürücüsü (MulT)
  - Amaç: iki boyutlu, üç boyutlu ve anlamsal alanları kapsayan birden fazla görme görevini tek modelde birlikte öğrenmek. Çok görevli öğrenme, paylaşılan bir kodlayıcıdan birden fazla çıktı almaktır (ekrandan, 00:45:00).
  - Kodlayıcı-kod çözücü yapısı U-Net mantığına benzer; kodlayıcı paylaşılır, her görevin kendi kod çözücüsü vardır. Omurgada Swin Transformer (kaydırılmış pencereli dönüştürücü) kullanılır.
  - Paylaşılan dikkat (shared attention): sorgu ve anahtar vektörleri bir önceki aşamanın çıktısından elde edilir; böylece görevler arası bağımlılıklar öğrenilir.
  - Altı görev birlikte öğrenilir (anlamsal bölütleme, derinlik, yüzey normalleri, kenar ve anahtar nokta tespiti, yeniden gölgelendirme). Tek görevli Swin ve çok görevli CNN modellerinden daha iyi sonuç verir.
  - Yeni alanlara genelleme (ekrandan, 00:50:00): 128 görüntüyle ince ayarlı hata Blur (Taskonomy) için 12,6 (karşılaştırılan yöntemler 17,4 ve 21,9), ince ayarsız 27,0 (46,2 ve 55,1).
  - Sınırlar: çok veri ve eşleştirilmiş etiketler gerekir; denetimsiz ortamda çalışmaz.
- Metinden görüntü üretimi (SSA-GAN)
  - Zorluk: üretilen görüntü metinle hem bütünsel hem bölgesel olarak anlamca tutarlı olmalıdır.
  - Çok aşamalı GAN'lar hesaplama açısından pahalı, eğitimi istikrarsızdır ve erken aşamanın kalitesi sonucu sınırlar; SSA-GAN tek aşamalıdır ve yalnız cümle gömmesini kullanır.
  - Mimari (ekrandan, 01:10:00): metin kodlayıcı (çift yönlü LSTM), gürültü $z \sim N(0,1)$, $z \in \mathbb{R}^{100}$ → FC → 4x4x512 yeniden şekillendirme → 7 SSA bloğu → Conv → tanh → 256x256 RGB görüntü. Ayırıcı (discriminator) 6 DownBlock ve evrişimlerle görüntü özelliklerini metin vektörüyle birleştirip çekişmeli kaybı hesaplar.
  - SSA bloğu: zayıf denetimli maske tahmincisi, görüntü özellik haritasından anlamsal bir maske tahmin eder; maske, metne bağlı afin dönüşümün her konumda ne kadar uygulanacağını belirler.
  - Veri kümeleri: CUB (eğitimde 150 tür 8.855 görüntü, testte 50 tür) ve COCO (80 bin eğitim, 40 bin test). Ölçütler: IS ve FID. Nitel sonuçlarda DF-GAN ve DM-GAN'a göre metne daha tutarlı görüntüler üretir (ekrandan, 01:15:00).
- Tek etiketten çok etiketli yinelemeli öğrenme (MILe)
  - ImageNet gibi veri kümelerinde çok nesne içeren görüntüler tek etiketle açıklanır; bu belirsizlik modeli tek tahmine iter.
  - MILe, softmax yerine çok etiketli ikili (sigmoid) tahmin kullanır ve öğretmen-öğrenci nesilleriyle yinelemeli öğrenme uygular: öğretmen tek etiketli veriyle kısa süre eğitilir, eşiklenmiş sigmoid çıktıları (varsayılan eşik 0,25) öğrenciye sözde etiket olur, öğrenci öğretmen olur ve süreç tekrarlanır.
  - Sonuç (ekrandan, 01:30:00): tek etiketli sınıflandırma problemini çok etiketli ikili sınıflandırmaya indirger; performans eşik değerine bağlıdır. ImageNet, ReaL ve WebVision'da doğruluk ve ReaL F1 artar; eşik 0,25, 0,5'ten daha iyi sonuç vermiş.
- Görüntü kalitesine uyarlanan yüz tanıma (AdaFace)
  - Yüz tanıma: doğrulama (verification, bire bir karşılaştırma) ve tanımlama (identification, veri tabanındaki herkesle karşılaştırma, daha maliyetli).
  - Akış: görüntü → ön işleme (yeniden boyutlandırma, histogram işlemleri) → öznitelik çıkarma (derin ağlarda otomatik) → sınıflandırıcı → eşleşme var / yok.
  - Görüntü kalitesini etkileyen etmenler: aydınlatma, örtme (atkı, maske, güneş gözlüğü), çözünürlük, yüz ifadesi, gürültü, poz. Görüntüler kaliteye göre tanınması kolay, zor ve imkansız diye ayrılır (ekrandan, 01:40:00).
  - Katkı: görüntü kalitesini parametre olarak kullanan uyarlanabilir marj tabanlı kayıp fonksiyonu; tanınması imkansız örneklere düşük ağırlık verilir. ArcFace'in geliştirilmiş hâlidir.
  - Sonuçlar (ekrandan, 01:45:00): MS1MV2 ile eğitildiğinde LFW'de 99,82 (en yüksek BroadFace 99,85); karışık kaliteli IJB-B ve IJB-C'de en iyi değerler (95,67 ve 96,89). MS1MV2 85 bin kişiye ait 3,5 milyon görüntü içerir.
- Çapraz görüş coğrafi konumlandırma (TransGeo)
  - Sorun: şehir içinde GNSS konum kestirimi bozulabilir; sokak görüntüsünü havadan (uydu) görüntüyle eşleştirerek konum bulunur.
  - Önceki çalışma VIGOR: sokak görüntüsü CNN'e verilir, SAFA (ölçek farkındalıklı öznitelik birleştirme) blokları kullanılır, enlem ve boylam ofseti tahmin edilir (ekrandan, 02:05:00).
  - TransGeo: görüntüler 16x16 yamalara bölünüp ViT kodlayıcılarına verilir; iki aşama vardır, ikinci aşamada birinci aşamanın dikkat haritasıyla havadan görüntü düzgün olmayan biçimde kırpılıp (attention-guided non-uniform cropping) daha yüksek çözünürlükte işlenir.
  - Kayıp (ekrandan, 02:10:00): $L_{triplet} = \log\left(1 + e^{\alpha(d_{pos} - d_{neg})}\right)$; $d_{pos}$ ve $d_{neg}$ pozitif ve negatif çiftler arası L2 normalize mesafelerdir.
  - Sonuçlar (ekrandan, 02:15:00): VIGOR veri kümesinde aynı bölgede R@1 41,07'den 61,48'e çıkar. CVUSA'da SAFA'ya göre GFLOPs 42,24'ten 11,32'ye, GPU belleği 10,82 GB'tan 9,85 GB'a, çıkarım süresi 111 ms'den 99 ms'ye iner.
  - Polar dönüşüm ve veri artırmaya gerek kalmayan ilk saf dönüştürücü tabanlı yaklaşımdır.
- Maskesiz çizim tabanlı yerel görüntü düzenleme (SketchEdit)
  - Klasik yöntemler çizimle birlikte maske ister; SketchEdit yalnız kısmi çizimle çalışır: maske tahmincisi değiştirilecek bölgeyi bulur, üreteç yeni içeriği sentezler, stil kodlayıcı orijinal stili korur.
  - Veri (ekrandan, 02:25:00): model CelebHQ (1024x1024, 30.000 görüntü) ile eğitilmiş; deneyler Cityscapes, COCO-Stuff ve ADE20K'da; SketchImg ve SketchFace test setleri (100 doğal, 400 yüz görüntüsü).
  - Maske tahmini precision, recall ve mIoU ile ölçülür (eşik 0,5). Büyük görüntülerde (1024x1024 üstü) sonuç kötüleşir.
- Özellik çizgesiyle yaşam boyu graf öğrenme (Feature Graph Network)
  - GNN temelleri: düğümler, kenarlar ve düğüm öznitelikleri; bir düğüm komşularından bilgi toplayarak (aggregation) güncellenir. GCN, GAT (kenarlarda dikkat ağırlığı), GraphSAGE (mini-batch örnekleme), GIN, JK-Net, Fast-GCN (ekrandan, 02:45:00).
  - Yaşam boyu (sürekli, artımlı) öğrenme: eğitim bittikten sonra yeni verilerle bilgi eklenir; tekrar (rehearsal) yöntemleri eski veriden örnek saklar, tekrar olmayanlar saklamaz. Veri artımlı ve sınıf artımlı ayarlar vardır.
  - Özellik çizgesi (ekrandan, 02:50:00): düğüm sayısı dinamik artarken düğüm özniteliği sayısı sabittir; öznitelik → düğüm, düğüm → graf olur. Böylece düğüm sınıflandırması graf sınıflandırmasına dönüşür ve parametre sayısı azalır.
  - Sonuçlar (ekrandan, 02:55:00): Cora, Citeseer, Pubmed ve ogbn-arXiv'de FGN genelde en iyi; parametre sayısı 21.872 (diğerleri yaklaşık 37.900-38.700).

## Hocanın Özellikle Vurguladığı Kısımlar

- Makaleyi anlamaya çalışıp başkalarına anlatmanın ve diğer sunumları dinlemenin değeri
  - Hoca, sunumların değerli olduğunu, bir makaleyi anlayıp anlatmanın ve diğerlerini dinlemenin faydalı olacağını söyledi.
- Veriye bağımlılık
  - Çok görevli modelde (MulT) başarının çok veriye dayandığını vurguladı: "her şey veriye dayanıyor".
- Metinden görüntü üretiminin zorluğu
  - "Bir resim bin kelimeye bedeldir"; bu yüzden veri kümesini hazırlamak da başarıyı ölçmek de zordur.
- Tek etiketli veri kümelerinin zenginleştirilmesi
  - ImageNet görüntülerinde birden fazla nesne olduğu hâlde yalnız ana nesnenin etiketlendiğini, MILe'nin bir tür zenginleştirilmiş veri kümesi oluşturduğunu belirtti.
- Düşük kaliteli görüntülerde kimliklendirme
  - Bunun zor bir problem olduğunu, çözümün yalnız kayıp fonksiyonu olup olmadığını sorguladı.
- Graf yaklaşımında parametre azalması
  - Feature Graph Network'te başarı artışlarının çok çarpıcı olmadığını ama parametre sayısının azalmasının süreyi kısalttığı için önemli bir avantaj olduğunu söyledi.

## Kısa Tekrar Notları

- FLAG: graf yapısına dokunmadan düğüm özelliklerine çekişmeli pertürbasyon; birçok GNN'e kolayca eklenir.
- Az örnekli tespit: temel eğitim → $K$ örnekle ince ayar → temel ve yeni sınıf testi; Label-Verify-Correct sözde etiket + doğrulama + kutu düzeltme.
- MulT: paylaşılan kodlayıcı + görev başına kod çözücü + paylaşılan dikkat; 6 görev birlikte.
- SSA-GAN: tek aşamalı metinden görüntü GAN'ı; anlamsal maske ile metne bağlı afin dönüşüm; 256x256 çıktı.
- MILe: sigmoid ile çok etiketli ikili tahmin; öğretmen-öğrenci yinelemesi; eşik 0,25.
- AdaFace: görüntü kalitesine göre uyarlanan marj tabanlı kayıp; düşük kaliteli verilerde iyi, yüksek kalitede de ödün yok.
- TransGeo: sokak ve havadan görüntü için ViT kodlayıcıları; dikkatle yönlendirilen düzgün olmayan kırpma; yumuşak marjlı üçlü kayıp.
- SketchEdit: maskesiz, yalnız kısmi çizimle yerel görüntü düzenleme.
- Feature Graph: öznitelik → düğüm, düğüm → graf; düğüm sınıflandırması → graf sınıflandırması; daha az parametre.

## Detaylı Açıklamalar

- FLAG'de pertürbasyonlar graf yapısına değil düğüm özellik vektörlerine eklenir. Bu, graf yapısını değiştiren önceki artırma yöntemlerinden temel farkıdır. Deneyler büyük ölçekli OGB veri kümelerinde düğüm, bağlantı ve graf özellik tahmini olmak üzere üç görevde yapılmış, 10 farklı rastgele tohumla ortalama ve standart sapma raporlanmıştır. Bağlantı tahmininde iyileşmenin daha belirgin olduğu, diğer graf artırma yöntemleriyle (PGD gibi) karşılaştırmada FLAG'ın en yüksek sonucu verdiği aktarıldı.
- Az örnekli tespit sunumunun büyük kısmı İngilizce yapıldı ve altyazı büyük ölçüde bozuk; içerik ağırlıkla slaytlardan alındı. Temel fikir, az sayıda etiketli örnekten yeni sınıflar için daha fazla aday kutu bulmak (sözde etiketleme), bunların sınıfını doğrulamak ve kutularını düzeltmektir. Kutu düzeltmede R-CNN türü bir regresör kullanılır. <!-- BELİRSİZ: doğrulama ve düzeltme adımlarının ayrıntıları altyazıda okunamıyor; genel akış slayt ve okunabilen İngilizce cümlelerden kuruldu. -->
- MulT'te görevler arası bağımlılığın öğrenilmesi, paylaşılan dikkat mekanizmasıyla sağlanır. Sunucu, sıradan öz dikkatte sorgu ve anahtarların aynı katmanın çıktısından geldiğini, paylaşılan dikkatte ise bir önceki aşamanın çıktısından geldiğini açıkladı. Ayrıca yüksek çözünürlüklü ve kaliteli görüntülerde daha sığ bir kodlayıcının yeterli olabileceği belirtildi. Taskonomy ve çapraz görev tutarlılığı (cross-task consistency) ilgili çalışmalar olarak anıldı.
- SSA-GAN'ın tek denetimcisi ayırıcı olduğu ve maske için ayrı bir kayıp fonksiyonu bulunmadığı için maske tahmini zayıf denetimlidir. Örnek: "white crown" ifadesi kuş veri kümesinde taç değil, kuşun başının tepesinin beyaz olması anlamındadır; bu tür anlamsal tutarlılıklar zorluk yaratır.
- MILe'de öğretmen birkaç iterasyonla sınırlı eğitilir ki tek etiketli veriye aşırı uymasın; böylece tahminleri birden çok olası nesneyi kapsayabilir. Örnekte yalnız "ev" etiketli bir görüntü için model "ev" ve "araba" etiketlerini üretmiş; ReaL'de "laptop" ve "balta" etiketli bir görüntüde MILe ek olarak "notebook" bulmuş. Sunucu, makalenin yeniliğinin bazı eleştirilerde sınırlı bulunduğunu da aktardı. <!-- BELİRSİZ: öğretmenin eğitim formülü slaytta gösterildi ama o anın karesi yok; formül nota alınmadı. -->
- AdaFace'te marj tabanlı kayıplar destek vektör makinelerine benzer: öznitelik vektörleri arasındaki mesafe bir eşikle karşılaştırılarak eşleşme kararı verilir. Uyarlanabilir kayıp, istenen bir parametreyi (burada görüntü kalitesini) ağırlıklandırmaya izin verir. Soru üzerine sunucu, derin öğrenmede otomatik öznitelik çıkarımının bu ihtiyacı azaltabileceğini, kendi görüşüne göre derin öğrenme yöntemlerinin hâlâ daha yüksek başarım verebileceğini söyledi.
- TransGeo'da CNN'lerin ilk katmanlarda çekirdek boyutu nedeniyle yerel bilgiye odaklandığı, dönüştürücülerde ise konum kodlaması ve çok başlı dikkatle bütün yamalar arası küresel ilişkinin modellendiği vurgulandı. Düzgün olmayan kırpma, insanların önce önemli bölgeye bakıp sonra yakınlaşmasından esinlenir; önemli bölgeler görüntüye dağınık olduğundan dikdörtgen kırpma yeterli değildir.
- Feature Graph Network'te bir düğümün öznitelikleri ayrı bir grafın düğümleri hâline gelir; özellik grafının komşuluk matrisi, düğümün ve komşularının kanal değerlerinin çarpımlarından $F \times F$ boyutunda kurulur. Üç katman türü önerilmiş (özellik yayın katmanı vb.), deneylerin çoğunda iki yayın katmanı kullanılmış. Eylem tanıma (giyilebilir sensörler, unutma oranı) ve TartanAir veri kümesinde görüntü özellik eşleştirme (piksel düzeyinde ortalama hata) deneylerinde de FGN iyi sonuç vermiştir.
- Ders sonrası not: TransGeo sunumunda çıkarım süresi kazancı "10 ms" diye söylendi; slayttaki tabloya göre 111 ms'den 99 ms'ye inildiği için fark 12 ms'dir. Feature Graph Network sunumunda diğer modellerin parametre sayısı "35 bin" diye söylendi; slaytta 37.888-38.700 arasıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
