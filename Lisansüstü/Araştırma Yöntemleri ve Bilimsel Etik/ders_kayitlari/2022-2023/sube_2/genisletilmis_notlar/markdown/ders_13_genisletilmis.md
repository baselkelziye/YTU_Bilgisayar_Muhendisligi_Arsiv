# Ders 13 Genişletilmiş Notu: TÜBİTAK 1001 Proje Önerisi Sunumları ve Geri Bildirimler (II)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin yapısı
- 2. Sinir ağlarıyla sera gazı salımının tahmini
- 3. Ciddi oyunla deprem sonrası müdahale ekiplerinin eğitimi
- 4. Kablosuz sensör ağlarında eliptik eğri kriptografisi
- 5. Türkçe yazım değerlendirme ve denetim aracı
- 6. Siber tehdit algılama merkezi sistemi
- 7. Geri bildirimlerden çıkan genel ilkeler
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin yapısı

Bu ders, bir önceki dersteki proje önerisi sunumlarının devamıdır ve konu anlatımı içermez. Kayıt bir Zoom oturumudur. Gruplar dönem projesi olarak hazırladıkları araştırma projesi önerilerini TÜBİTAK 1001 başvuru formunun bölümlerine göre ekran paylaşarak sunar. Hoca her sunumdan sonra sorular sorar, gerektiğinde grubun gönderdiği raporla karşılaştırır ve geri bildirim verir. Hoca rolünü şöyle tanımlar: "Bu bir proje önerisi. TÜBİTAK'a gittiğinizde bunları net bir şekilde ifade etmeniz lazım; ben de burada bunun simülasyonunu yapıyorum."

Sunumlar aynı iskeleti izler: problemin tanımı ve önemi, özgün değer ve literatür, amaç ve hedefler, yöntem, proje yönetimi (iş paketleri, zaman planı, risk yönetimi, araştırma olanakları) ve yaygın etki (bilimsel, ekonomik ve toplumsal çıktılar ve etkiler). Bu derste beş öneri sunulur.

## 2. Sinir ağlarıyla sera gazı salımının tahmini

### 2.1 Problem ve gerekçe

İlk grup, karbon salımını azaltma stratejilerinin sinir ağlarıyla desteklenmesini önerir. Sunum, karbon salımının ne olduğuyla ve yol açtığı sonuçlarla başlar: küresel ısınma, orman yangınları, kuraklık ve tropik fırtınaların artması; deniz seviyesinin yükselmesiyle kıyıdaki yoğun nüfuslu bölgelerde binaların, yolların ve deniz taşımacılığının etkilenmesi; hayvanların daha yüksek rakımlara ya da kuzeye göç etmek zorunda kalması.

En çok salım yapan ülkeler sıralanır: birinci sırada Çin, ikinci sırada ABD, üçüncü sırada Avrupa Birliği ülkeleri. Slayttaki grafik, bu küçük ülke grubunun küresel paylarını verir (ekrandan, 00:10:00):

| Gösterge | Grubun küresel payı |
|---|---|
| Küresel nüfus | %49,2 |
| Küresel gayri safi yurtiçi hasıla | %64,2 |
| Küresel fosil yakıt tüketimi | %66,4 |
| Küresel fosil CO2 salımı | %67,8 |

Yani nüfusun yaklaşık yarısına sahip bir grup, fosil kaynaklı salımın üçte ikisinden sorumludur. Salımın azaltılmasının faydaları hava kirliliğinin azalması, halk sağlığının iyileşmesi, çevrenin korunması, küresel ısınmanın ve deniz seviyesinin yükselmesinin yavaşlaması, enerji harcamalarının azalması ve enerji alanında yeni iş imkânları olarak sayılır.

### 2.2 Amaç ve hedefler

Amaç, karbon salımının çevre üzerindeki olumsuz etkilerini azaltmak için sinir ağı modelleriyle strateji geliştirmektir. Hedefler: farklı endüstrilerden salım verisinin toplanıp analiz edilmesi, salımı etkileyen faktörlerin belirlenmesi, tahmin için gereken örnek sayısının (ne kadar veriyle ne kadar başarılı bir ağ eğitilebileceğinin) belirlenmesi, uygun mimarinin ve hiperparametrelerin seçilmesi, analiz sonuçlarına dayanarak salımı azaltma yöntemlerinin geliştirilmesi ve uygulanan stratejilerin etkinliğinin izlenmesi.

### 2.3 Literatür

Yöntem kısmında Türkiye'nin önümüzdeki yıllardaki CO2 ve diğer sera gazı miktarlarını yapay zekâ ile tahmin etmek ve bu gazların en çok hangi parametrelerden etkilendiğini anlamak hedeflenir. Önce üç çalışma özetlenir:

- 2019 tarihli bir çalışmada Avustralya, Brezilya, Çin, Hindistan ve ABD için karbon salım yoğunluğu yapay sinir ağıyla tahmin edilir. Ağ 8 girdi, 5 gizli ve 1 çıkış nöronundan oluşur. Girdiler ekonomik büyüme, enerji tüketimi, Ar-Ge çalışmaları, finansal gelişim, doğrudan yabancı yatırım, ticarette açıklık, sanayileşme ve kentleşmedir. En etkili parametre ülkeye göre değişir: Avustralya için Ar-Ge, Brezilya ve ABD için kentleşme.
- 2022 tarihli bir çalışmada ekonomik gelişmişlik ve enerji tüketimi verileriyle Çin'in 2020-2050 arasındaki salımı tahmin edilir.
- Türkiye için 2030'a kadar CO2 salımını tahmin eden bir çalışmada ileri beslemeli bir ağ kullanılır; ağırlıklar ve bias değerleri karıştırılmış kurbağa sıçrama (shuffled frog leaping) algoritmasıyla optimize edilir. En iyi model 8 girdi, 12 gizli ve 1 çıkış nöronludur. Girdiler Ar-Ge yatırımları, yenilenebilir enerjinin toplam nihai enerji tüketimindeki oranı, nüfus, kentleşme, motorlu taşıt sayısı, enerji tüketimi ve gayri safi yurtiçi hasıladır.

### 2.4 Yöntem

Yöntem slaytı şöyledir (ekrandan, 00:15:00):

- Son 30 yılın her çeyreği için veri toplanacaktır.
- World Bank: ekonomik büyüme, enerji tüketimi, Ar-Ge, doğrudan yabancı yatırım, ticarette açıklık, sanayileşme ve kentleşme.
- Uluslararası Para Fonu (IMF): finansal gelişim.
- TÜİK: motorlu taşıt sayısı ve CO2e (CO2 eşdeğeri sera gazı).
- Akış: veri seti, ön işleme, çok katmanlı sinir ağı (Python, TensorFlow), CO2e tahmini.
- Katman ve düğüm sayıları, aktivasyon fonksiyonları, dropout ve batch normalizasyon katmanları değiştirilerek farklı yapılandırmalarla başarım ölçülecektir.
- Verinin %80'i eğitim, %20'si test için kullanılacak ve k katlı çapraz doğrulama yapılacaktır.
- Değerlendirme: precision, recall, accuracy ve F1; her birinin en az %95 olması hedeflenir. Sunumda bunlara RMSE ve MAE de eklenir.
- Sonuçta modelin ağırlıkları incelenerek sera gazı salımında en önemli faktörler bulunacaktır.

<!-- BELİRSİZ: Altyazıda "5-volt cross-validation" geçiyor; büyük olasılıkla 5 katlı (5-fold) çapraz doğrulama kastediliyor, slaytta yalnız "k-fold cross valid" yazıyor. -->

Grubun belirttiği farklar: Türkiye için daha fazla parametre kullanmak, yalnız CO2'yi değil diğer sera gazlarını da tahmin etmek ve farklı bir mimari kullanmak. Sonuçların ilgili kurumlarla paylaşılması da planlanır.

### 2.5 Proje yönetimi ve riskler

Proje 18 aylıktır ve beş iş paketinden oluşur: proje yönetimi (bütün süre boyunca; toplantılar, denetim, raporlama, kurumlarla iletişim), sistem analizi (ilk 4 ay; güncel literatürün yeniden taranması), veri yönetimi (4.-7. aylar; verinin toplanması, hazırlanması ve depolama ortamının kurulması), sistem tasarımı ve yapay zekâ sisteminin gerçeklenmesi (7.-15. aylar; farklı yöntemlerin denenmesi ve ince ayar), testler ve iyileştirme (16.-18. aylar). Riskler arasında teknik sorunlar ve model başarımı sayılır; tedbir olarak hiperparametrelerin farklı biçimlerde ayarlanması, modelin birden çok veri setinde doğrulanması ve aşırı öğrenmeyi önlemek için erken durdurma (early stopping) önerilir. Araştırma olanakları slaytında model uygulaması için dizüstü bilgisayarlar, veri depolama için Amazon S3 yer alır (ekrandan, 00:20:00).

### 2.6 Hocanın soruları ve geri bildirimi

**Soru:** Literatürdeki çalışmanın sekiz girdisi sayısal veriler mi? **Cevap:** Evet, Ar-Ge çalışmaları, finansal gelişim gibi toplanmış sayısal verilerdir.

**Soru:** Ağın çıktısı nedir, yüzde gibi bir oran mı? **Cevap:** Doğrudan sayısal bir değerdir (örneğin ton cinsinden salım); gerçek değerle arasındaki farka bakılır.

Hoca, sunumda geçen 2022 tarihli makalenin nerede yayımlandığını sorar ve kaynağın Google Scholar gibi bir araçla kontrol edilmesini önerir. Makaledeki "BP sinir ağı" ifadesi üzerine şunu açıklar: geri yayılım (backpropagation) bir öğrenme algoritmasıdır, ağın mimarisi hakkında bilgi vermez. "Geri yayılım sinir ağı" diye bir mimari yoktur; kastedilen büyük olasılıkla geri yayılımla eğitilen ileri beslemeli bir ağdır. Bu kavram birçok yerde yanlış kullanılır.

**Soru:** Bu çalışmada neden yapay sinir ağı kullanmak istiyorsunuz? Girdileriniz zaten sayı. **Cevap:** Özellikleri otomatik çıkarmak ve ağırlıklara bakarak hangi girdinin salıma ne kadar etki ettiğini görmek için.

Hoca bu cevaba karşı çıkar: Dünya Bankası'ndan alınan kentleşme gibi değerler zaten birer özelliktir, bunlardan ayrıca özellik çıkarmaya gerek yoktur. Klasik yapay sinir ağı özellik çıkaran bir yapı değildir; özellik çıkarma, derin öğrenmede evrişimli ağların yaptığı bir iştir.

> **Hocanın vurgusu:** Yapay sinir ağı kendi başına özellik çıkaran bir yapı değildir. Girdiler zaten sayısal özelliklerse "özellik çıkarmak için YSA kullanacağız" gerekçesi geçerli değildir.

Hoca ardından ağın yapısını tarif ettirir. Literatürdeki ağlarda tek gizli katman (5 ya da 12 nöron) ve tek çıkış nöronu vardır. 12 nöronlu bir gizli katmanda girdiler ağırlıklarla çarpılarak 12 nöron oluşur, bunlar da tek bir çıktıya bağlanır. Bu bir regresyon problemidir: çıktı "az karbonlu, çok karbonlu" gibi bir kategori değil, sayısal bir değerdir. Bu yüzden yalnız yapay sinir ağı kullanacağız demek yeterli değildir; elimizdeki her şey sayıysa doğrusal olmayan regresyon modelleri, lojistik regresyon ya da lasso regresyonu gibi yöntemler de denenebilir. Ayrıca tek katmanlı ağlar bir noktadan sonra problemi iyi çözemez; neden tek katman kullanıldığı da sorgulanmalıdır. Grup katman ve nöron sayılarını değiştirerek deneyeceğini söyler.

**Soru:** Precision, recall, accuracy ve F1, sonucu sayı olan bir problemde metrik olarak kullanılabilir mi? **Cevap:** Grup bunu sonradan fark ettiğini ve RMSE ile MAE'yi eklediğini söyler. Hoca, kategorik bir veriyle çalışılmadığı için sınıflandırma metriklerinin yer almaması gerektiğini belirtir.

Son olarak hoca risk analizinde dengesiz veri dağılımının eksik olduğunu söyler. Örneği şöyledir: elde edilen sayısal çıktıların 1 ile 100 arasında bir milyon örneği, 300 ile 350 arasında yalnız 10-20 örneği varsa bu dengesiz veri problemidir ve risk yönetimine dahil edilmelidir. Grup bunu "veri kalitesi" başlığı altında düşündüğünü söyleyince hoca ikisini ayırır: veri kalitesi gürültülü, eksik ya da tekrarlı (duplicated) veri gibi durumlardır; örneğin 0 ile 100 arasında değer alması gereken bir parametrenin 500 gelmesi bir kalite sorunudur. Verinin dağılımındaki dengesizlik (imbalanced data) ise ayrı bir konudur.

> **Hocanın vurgusu:** Veri kalitesi (gürültü, eksik veri, tekrarlı veri, hatalı değer) ile dengesiz veri dağılımı ayrı risklerdir; risk tablosunda ayrı ayrı ele alınmalıdır.

## 3. Ciddi oyunla deprem sonrası müdahale ekiplerinin eğitimi

### 3.1 Problemin tanımı

İkinci öneri, yapay zekâ desteğiyle gerçekçiliği artırılmış bir ciddi oyun (serious game) aracılığıyla deprem sonrası müdahale ekiplerinin eğitilmesidir. Problemin iki temel kavramı vardır: deprem ve müdahale ekiplerinin eğitimi. Deprem büyük maddi ve manevi kayıplara yol açan bir doğal afettir; hazırlıklara rağmen yıkılan binalar ve can kayıpları olur. Depremden sonraki ilk 24, 48 hatta 72 saatte profesyonel ekiplerin müdahalesi hayati önem taşır; sıradan vatandaşların müdahalesi ile profesyonel ekiplerin müdahalesi arasında büyük fark vardır.

Sunumda verilen istatistikler: dünyada 100 yılda meydana gelen 108 depremde 1,8 milyona yakın can kaybı; Türkiye'de 223 büyük depremde 86.000 can kaybı ve 549.000 hasarlı ya da yıkık bina; Kahramanmaraş merkezli depremde 48 binden fazla can kaybı ve 100 milyar doları aşan maddi kayıp.

Müdahale ekiplerinin eğitimi iki kısımdan oluşur (ekrandan, 00:40:00):

- Teorik eğitim: sınıfta, kitap ve benzeri materyallerle; çevrim içi ya da yüz yüze kolayca verilebilir.
- Pratik eğitim: gerçeğe yakın deprem sonrası senaryoları, fiziksel imkânlar ve maddi imkânlar gerektirir.

Gerçeğe yakın bir enkaz ortamını fiziksel olarak kurmak çok pahalıdır. Kurulsa bile depremden sonra binaların yıkılma biçimi ve senaryolar çok çeşitlidir; her seferinde farklı bir fiziksel ortam hazırlamak mümkün değildir. Ciddi oyun bu boşluğu doldurmayı amaçlar.

### 3.2 Özgün değer ve literatür

Grup, ciddi oyunla eğitim, fiziksel ortamdan bağımsızlık ve daha gerçekçi pratik senaryolar sunan bir çalışma bulamadığını söyler. Literatürde 2015 tarihli iki boyutlu bir oyun deprem öncesi hazırlığa odaklanır ve daha çok teorik bilgide başarı sağlar. 2020 tarihli, 112 katılımcılı bir çalışma da deprem hazırlığına yöneliktir ve basit bir oyunla teorik bilgi aktarımından sonra başarı testleri yapar. Deprem sonrası müdahale ekiplerinin eğitimine yönelik üç boyutlu bir ciddi oyun bulunmadığı belirtilir.

### 3.3 Amaç ve hedefler

Amaç, gerçekçi bir ciddi oyunun deprem eğitimine faydalarını ölçmek ve deprem eğitimi deneyimini yeniden tasarlamaktır. Hedefler iki gruptur:

- Tasarım ve eğitim: görsel ve işitsel bileşenlerin gerçekçi tasarımı, oyun mekaniklerinin yapay zekâ yardımıyla daha gerçekçi senaryolar üretecek biçimde tasarlanması ve ürünün AFAD, Kızılay, AKUT gibi kamu ve sivil toplum kuruluşlarında eğitimde kullanılması.
- Performans ölçümü: oyunun hedef kitle tarafından değerlendirilmesi ve hedef kitle üzerindeki etkisinin ölçülmesi.

### 3.4 Teorik arka plan

Video oyunları genellikle eğlence ve rekabet sunan boş zaman araçlarıdır. Ciddi oyunlar ise eğlenceden çok eğitim, öğretim ve belirli kitlelerin eğitilmesini amaçlar. Dijital ve dijital olmayan ciddi oyunlar vardır; bu proje dijitaldir. Ciddi oyunlar oyun olmalarına rağmen simülasyon kavramıyla da kesişir.

Ciddi oyun pazarının büyümesi donanımın gelişmesine bağlanır: grafik kartları ve çok çekirdekli işlemciler yaygınlaşmadan dijital oyun pazarı ve dolayısıyla ciddi oyunların sayısı sınırlıydı. Slayttaki grafik yıllara göre yayımlanan ciddi oyun sayısını gösterir; sayı 2007-2009 yıllarında yılda 200'ün üzerine çıkar (ekrandan, 00:45:00). Pazar payının değişimi iki pasta grafikle verilir: önceki dönemde eğitim payı %65,8 iken sonraki dönemde %25,7'ye iner; reklamcılık %30,6'ya çıkar, sağlık, ekoloji, kurumsal, kültür, siyaset, askeri ve bilimsel alanlar da pay alır. Sunumda dönüm noktası 2002 olarak anılır.

Yapay zekâ oyunlarda rekabeti ve gerçekçiliği artırmak için kullanılır: bir yarış oyununda rakip yarışçıları yöneten yapay zekâ, bir rol yapma oyununda oyuncunun hareketlerine tepki veren bilgisayar karakterleri. Bu projede yapay zekâ, deprem sonrası senaryodaki gelişmeleri gerçekçi kılmak için kullanılacaktır: kurtarma ekibi bir enkaza girmişken artçı sarsıntı ve yeni bir çöküntü olması, görünmeyen bir yerden yardım çığlığı gelmesi, kurtarılan birinin bayılması gibi rastgele ve öngörülemeyen olaylar.

Görsel ve işitsel öğeler (ışık, gölge, ses, doku) oyuncunun oyunda kalmasını ve gerçekçi bir deneyim yaşamasını sağlar. Örnek olarak dijital olarak üretilmiş bir harabe görüntüsü gösterilir; dikkatli bakmayan biri bunu gerçek sanabilir.

### 3.5 Geliştirme süreci

Geliştirme süreci üç adımdan oluşur: gereksinimlerin belirlenmesi, tasarım ve tasarımların birleştirilerek ciddi oyunun oluşturulması. Slayttaki şema şöyledir (ekrandan, 00:50:00):

```text
Gereksinimler
  -> Dijital İçerik Tasarımı
       İşitsel Tasarım (OpenAL, C++)          -> İşitsel Öğeler
       Görsel Tasarım (Blender, ZBrush,
                       Adobe Photoshop)        -> Görsel Öğeler
  -> Yazılım Tasarımı (Unreal Engine, Python, C++) -> Yapay Zekâ Algoritmaları
Görsel/işitsel öğeler + yapay zekâ algoritmaları -> Oyun Tasarımı (Unreal Engine) -> Ciddi Oyun
```

- Gereksinimler: oyunda bulunması gereken mekanikler, deprem sonrası müdahalede bulunan ekiplerle görüşülerek belirlenecek; ardından bu mekanikleri gerçekleştirecek dijital araçlar incelenecektir.
- İşitsel tasarım: C++ ve açık kaynak OpenAL ses kütüphanesiyle ses efektleri üretilecek, Audacity gibi bir yazılımla filtrelenip düzenlenecektir (yıkıntı, düşme, patlama, yangın ve insan sesleri gibi).
- Görsel tasarım: yıkık binalar, insan modelleri, ilk yardım araçları ve düşme, bayılma, yıkılma, yangın animasyonları üç ve iki boyutlu tasarım araçlarıyla hazırlanacaktır.
- Yazılım tasarımı: algoritmalar önce oyundan bağımsız test edilecek, iyi sonuç verenler C++ ile Unreal Engine içinde gerçeklenecektir.

Yapay zekâ yöntemi olarak pekiştirmeli öğrenme (reinforcement learning) seçilir. Gerekçe, oyunların yapısıdır: oyuncu bir eylemde bulunur, oyun çevresinden bir tepki gelir, oyuncu bu tepkiye göre yeni bir eylemde bulunur ve oyun bu etki-tepki döngüsüyle ilerler. Bu döngüye en uygun yöntem pekiştirmeli öğrenmedir. Derin öğrenme, pekiştirmeli öğrenmenin optimizasyon ve sınıflandırma başarısını desteklemek için kullanılacaktır.

Test sürecinde oyunun küçük bir demosu üzerinde mekanikler test edilecektir; örneğin oyuncu yaralıyı taşırken hata yaptığında bunun oyuna yansıyıp yansımadığı. Bulunan hatalar düzeltilip raporlanacaktır.

### 3.6 Eğitim ve değerlendirme süreci

Eğitim süreci şemada şöyledir (ekrandan, 00:55:00): ciddi oyun ve eğitmenler, hedef kitleye eğitim verir; ardından anket yapılır ve rapor hazırlanır. Teorik eğitim AFAD, AKUT gibi kurumlardan uzmanlarca verilecek, ardından oyunla pratik eğitim yapılacaktır. Hedef kitlenin daha önce üç boyutlu ortam ya da VR gözlüğü kullanmamış olması istenir; çünkü ölçülmek istenen şeylerden biri, böyle bir deneyimi olmayanların bile oyunu kolayca anlayıp kontrol edebilmesidir.

Anket tasarımı için literatürdeki iki çalışmadan yararlanılır. Birincisi oyun deneyimini üç modülde ölçer: oyundaki ses ve grafik gibi etkilerin gerçekçiliği (çekirdek modül), oynarken hissedilen psikolojik ve duygusal tepkiler ve oyun bittikten sonraki hisler. İkincisi oyunun akıcılığını ve görsel-işitsel efektlerini, ayrıca uygulamadan önce beklenen faydaların oyundan sonra ne ölçüde gerçekleştiğini ölçer. Oyunla ilgili sorular grup tarafından, arama-kurtarma becerilerini ve durumsal farkındalığı ölçen sorular teorik eğitimi veren uzmanlar tarafından hazırlanacaktır.

Ayrıca bir tatbikat planlanır: geleneksel yöntemlerle eğitilmiş grup ile oyunla eğitilmiş grup gerçekçi senaryolarda karşılaştırılacaktır. Değerlendirme iki yolla yapılır (ekrandan, 01:00:00):

- İstatistiksel analiz: tatbikat adımlarının ve görevlerin doğru uygulanıp uygulanmadığı, ekip çalışması gerektiren işlerin ne kadar başarıldığı gibi ölçümlerle iki grup arasındaki farkların değerlendirilmesi.
- Uzman görüşü: deprem, sosyoloji ve psikoloji alanlarından uzmanların grupları değerlendirmesi.

### 3.7 Çıktılar ve etkiler

Öngörülen çıktılar akademik (makaleler ve konferans bildirileri), ekonomik (deprem bölgesindeki ülkelerin arama-kurtarma kurumlarına oyunun satılabilmesi), sosyal (bulguların bir web sitesinde yayımlanması) ve araştırmacı yetiştirme (konunun tez konusu olabilmesi) olarak sıralanır. Toplumsal etki, enkaz altındaki insanlara hızlı ve doğru adımlarla ulaşılarak can kaybının azaltılmasıdır. Ekonomik etki olarak benzer oyunların itfaiye, askeri ve sağlık alanlarına genişletilebileceği ve yeni istihdam yaratılabileceği söylenir.

### 3.8 Hocanın sorusu ve geri bildirimi

**Soru:** Yapay zekâ algoritmalarından "düzgün sonuç verenler" oyuna aktarılacak dendi. Düzgün sonuç için bir metrik var mı? Örneğin bir yıkılma efektini yapay zekâ ne kadar gerçekçi veriyor, bunun bilimsel bir ölçüsü var mı? **Cevap:** Bilindiği kadarıyla doğrudan sayısal bir ölçüt yoktur. Bu standart bir görüntü işleme işi olmadığı için PSNR ya da SNR gibi metrikler uygulanamaz; değerlendirme daha öznel ve görseldir.

Hoca değerlendirmenin büyük olasılıkla kullanıcı geri bildirimleriyle yapılacağını kabul eder ve konuyu beğendiğini söyler.

## 4. Kablosuz sensör ağlarında eliptik eğri kriptografisi

### 4.1 Kablosuz sensör ağları

Üçüncü öneri, kablosuz sensör ağlarında (KSA, İngilizce WSN) eliptik eğri kriptografisinin (ECC) uygulanmasıdır. Kablosuz sensör ağı, fiziksel ya da çevresel koşulları izlemek için çok sayıda kablosuz sensör barındıran, altyapısı esnek bir kablosuz ağdır. Topoloji şekliyle anlatılır: sensör düğümlerinden oluşan bir yapı (örneğin akıllı tarımda bir arazideki sensörler), bu sensörlerden toplanan bilgiyi küçük işlemlerden geçirip buluta aktaran bir istasyon (bir tür fog computing yapısı) ve buluttan işlenmiş veriyi gören kullanıcı.

Kullanım alanları IoT sistemleri, akıllı tarım, akıllı şehirler, hastaların uzaktan izlenmesi gibi sağlık uygulamaları, güvenlik için gözetim ve tehdit istihbaratı, heyelan ve gürültü düzeyi tespitidir. Sistem karmaşıklaştıkça güvenlik daha önemli hale gelir; örneğin sağlık izlemede kişisel bilgilerin korunması kritiktir.

Kablosuz ağın tercih sebepleri (ekrandan, 01:10:00):

- Fazla kablolamayı önler.
- İstendiğinde yeni cihazlar kolayca eklenebilir.
- Maliyet verimliliği sağlar.
- Merkezi bir monitör aracılığıyla takip edilebilir.

Zorluklar ise düşük kapsama alanı (geniş bir arazide performans kaybı olmadan veri toplamak), enerji verimi, güvenlik, performans, ölçeklenebilirlik, katmanlar arası optimizasyon ve düğümler arası hata algılamadır. Güvenlik tehditleri arasında DoS saldırıları, wormhole ve sinkhole saldırıları (ağa sahte düğüm ekleyerek bilgi sızdırma) ve ortadaki adam saldırıları sayılır. Grup bu güvenlik sorununa ECC ile çözüm önerir.

### 4.2 Neden ECC

Sensörler arası iletişim güvenli bir şifreleme algoritmasıyla sağlanmalıdır. Yaygın kullanılan RSA, düşük hesaplama gücüne sahip düğümler için maliyetlidir. ECC ile RSA arasındaki temel fark, eşdeğer anahtar boyutunda ECC'nin daha yüksek kriptografik güç sunmasıdır; aynı güvenlik için gereken RSA anahtarı ECC anahtarından çok daha uzundur ve bu fark anahtar boyutu büyüdükçe artar. Grup bunu bir tabloyla gösterir.

Anahtar değişimi için Diffie-Hellman protokolü (1976) anlatılır: veri alışverişi yapan iki taraf yalnız kendilerinin bildiği ortak bir gizli anahtar oluşturur; veri ele geçirilse bile anahtar bilinmeden içeriği okunamaz. Ancak artan işlem gücü, artan veri transferi ve veri boyutu nedeniyle klasik yöntemlerin çalışma hızı istenen seviyenin altında kalmaktadır. Cep telefonları, çevrim içi bankacılık, uydu yayınları ve web bağlantıları gibi neredeyse her yerde kriptografi kullanıldığından işlemlerin yeterince hızlı olması önemlidir (ekrandan, 01:15:00). ECC'den beklenen kazanımlar: daha küçük bir cebirsel grupla çalışma, işlem hızının artması, bellek kullanımının ve saklanan verinin azalması.

### 4.3 Eliptik eğri ve nokta toplama

Eliptik eğri şu denklemle tanımlanır:

$$y^2 = x^3 + ax + b$$

Grafiği $x$ eksenine göre simetriktir. Eliptik eğri kriptografisi 1985'te Neal Koblitz ve Victor Miller tarafından önerilmiş, 2000'lerin başından itibaren yaygınlaşan bir açık anahtarlı kriptografi yöntemidir.

Nokta toplama geometrik olarak şöyle anlatılır: $A$ ve $B$ noktalarından geçen doğru eğriyi üçüncü bir noktada keser; bu noktanın $x$ eksenine göre simetriği alınır ve toplam olarak kullanılır. Sonra bu nokta yine $A$ ile birleştirilerek yeni bir nokta bulunur ve simetriği alınır. Bu işlem anahtarın bitleri bitene kadar sürer; şifreleme ve çözmede kullanılan eğri toplama ve eğri (skaler) çarpma işlemleri bu şekilde yapılır.

### 4.4 ECC'de Diffie-Hellman anahtar değişimi

Slayttaki anlatım şöyledir (ekrandan, 01:20:00):

- Alice ve Bob, taban noktası $P$ olan belirli bir eğri üzerinde anlaşır.
- Her biri bir özel anahtar seçer: $K_A$ ve $K_B$.
- Açık anahtarlarını özel anahtarlarını $P$ ile çarparak oluştururlar: $Q_A = K_A P$, $Q_B = K_B P$.
- Açık anahtarları paylaştıktan sonra, karşı tarafın açık anahtarını kendi özel anahtarıyla çarparak ortak gizli anahtarı elde ederler:

$$R = K_A Q_B = K_B Q_A$$

- Eğri ve açık anahtarlar herkese açıktır; üçüncü bir kişi bunları izleyebilir. Özel anahtarlar ve dolayısıyla $R$ bilinmez. $R$'yi kaba kuvvetle bulmak mümkün olsa da çok uzun hesaplama süresi gerektirir.

> **Ders sonrası not:** Slayttaki şemada Bob tarafındaki gizli anahtar da $R = K_A Q_B$ olarak yazılmış; doğrusu Bob için $R = K_B Q_A$'dır. Slaytın metin kısmındaki $R = K_A Q_B = K_B Q_A$ eşitliği doğrudur. İki ifadenin eşitliği $K_A (K_B P) = K_B (K_A P) = (K_A K_B) P$ olmasından gelir.

### 4.5 Hamming ağırlığını azaltarak maliyeti düşürme

Grubun önerdiği optimizasyon, skaler çarpımdaki nokta toplama sayısını azaltmaktır. Sunumda bir nokta toplama işleminin 2 kare alma, 2 çarpma ve 1 ters alma gerektirdiği söylenir. Toplama sayısı, anahtardaki 1 bitlerinin sayısına (Hamming ağırlığı) bağlıdır.

Sunumdaki örnek adım adım şöyledir:

- Verilen: $n = 1788$.
- İkilik gösterim: $1788 = (11011111100)_2$. Bit sayısı 11, 1 bitlerinin sayısı 8; yani Hamming ağırlığı 8'dir.
- Birler tümleyeni: tüm bitler ters çevrilir. Aynı sayı $C = 2^{a} - 1 - n$ formülüyle de bulunur; burada $a$, $n$'nin bit sayısıdır. $a = 11$ için $C = 2^{11} - 1 - 1788 = 2047 - 1788 = 259 = (100000011)_2$.
- Buradan $n = 2^{11} - 1 - C$ yazılır. $C$'nin üç tane 1 biti vardır; $2^{11}$ ve $-1$ terimleriyle birlikte toplam beş terim kalır.
- Sonuç: nokta toplama sayısı 8'den 5'e iner. Üç toplama eksilir; her biri 2 kare alma, 2 çarpma ve 1 ters alma olduğu için toplam 6 kare alma, 6 çarpma ve 3 ters alma tasarruf edilir.

Bu değerler python ile kontrol edilmiştir ($1788$ için 8 adet 1 biti, $C = 259$ için 3 adet 1 biti).

> **Ek bilgi (derste anlatılmadı):** Bu fikir, skaler çarpımda işaretli basamak gösterimlerinin (örneğin NAF, non-adjacent form) temelidir. Eliptik eğride bir noktanın tersini almak (yalnız $y$ koordinatının işaretini değiştirmek) çok ucuz olduğu için çıkarma toplamayla aynı maliyettedir. 1788 sayısının NAF gösterimi $2^{11} - 2^{8} - 2^{2}$ olup yalnız üç sıfırdan farklı terim içerir.

### 4.6 İş planı, laboratuvar ve çıktılar

İş planı 12 aydır: literatür taraması, laboratuvar ortamının hazırlanması, ECC'nin olduğu haliyle uygulanması, önerilen algoritma üzerinde optimizasyon ve güvenlik kontrolleri, son olarak sonuçların raporlanması ve makale yazımı. Laboratuvar kurulumunda LoRa tabanlı IoT donanımı kullanılacaktır: LoRa ağ geçidi, RS485 cihazlarını LoRaWAN kablosuz ağına bağlayan bir dönüştürücü (yaklaşık 60 dolar; kurulum ve bakım maliyetini düşürdüğü için seçilir; ekrandan, 01:25:00) ve aynı ağa kolayca bağlanan LoRa tabanlı sıcaklık-nem sensörü. Bu ağ üzerinde ECC çalıştırılacaktır.

Öngörülen çıktılar: en az iki ulusal ya da uluslararası bildiri, en az bir-iki dergi makalesi, önerilen algoritma için patent başvurusu. Beklenen etkiler: daha az veri iletimi ve daha az işlem gücü harcayan, daha güvenli IoT cihazları; dağıtılmış kontrol sistemleri, radyoaktif kaynak tespiti, akıllı tarım, şehircilik, bankacılık ve finans gibi alanlarda kullanım; siber güvenlik, ekonomi güvenliği ve gıda güvenliği açısından fayda.

### 4.7 Hocanın soruları ve geri bildirimi

**Soru:** Çalışmada literatür özeti göremedim. ECC'yi bu amaçla daha önce uygulayan yok mu? **Cevap:** Grup literatür çalışması yaptığını ama rapora eklemediğini söyler.

Hoca, rapora yazılmayan bir literatür taramasının karşı tarafa aktarılamayacağını söyler: hakemlerin kendi araştırmalarını yapması beklenemez. Grubun araştırmayı yapıp sunması ve mevcut çalışmalarla kendi çalışması arasındaki özgün değeri ifade etmesi gerekirdi.

> **Hocanın vurgusu:** Literatür taraması yapılmış olsa bile raporda yoksa yok sayılır. Hakem sizin yerinize araştırma yapmaz; mevcut çalışmalar ve önerinin onlardan farkı açıkça yazılmalıdır.

**Soru:** ECC'nin faydası işlem karmaşıklığı açısından mı, yalnız güvenlik açısından mı? RSA kullansak ne olur, ECC kullansak ne olur? **Cevap:** RSA'da şifreleme ve çözmede daha çok çarpma işlemi yapılır; aynı güvenlik için ECC daha az bit gerektirir.

Hoca bit sayısının bellek kullanımıyla ilgili olduğunu, işlem karmaşıklığının ise ayrıca açıklanması gerektiğini söyler. İki algoritmada da aynı bit sayısı kullanılsa hangisinde neden daha çok işlem olduğunu sorar; "asal sayılarla çarpma" cevabına karşı iki algoritmada da asal sayı ve çarpma bulunduğunu, farkın nereden geldiğinin açıklanmadığını belirtir. Bu soruya net bir cevap alınamaz.

**Soru:** Kriptolojide bir metnin ya da mesajın güvenli kabul edilmesi için iki temel kavram nedir? **Cevap:** Karışıklık (confusion) ve yayılma (diffusion).

Hoca iki algoritmanın bu iki özellik açısından karşılaştırılmasını beklediğini söyler. Şifrelenmiş veri, entropi ve histogram gibi ölçütlerle karışıklık ve yayılma bakımından analiz edilir; raporda böyle bir analiz yoktur. Grup bu analizlerin ECC tanıtıldığında önceki çalışmalarda yapıldığını söyleyince hoca bunların da yazılması gerektiğini vurgular: "Proje metninde yöntem diye, özgün değer diye kısım var. Bu bir proje, ders anlatmıyoruz; ders anlatırken bile ayrıntıya girmek gerekir."

> **Ek bilgi (derste anlatılmadı):** Karışıklık ve yayılma kavramları Shannon'a dayanır. Karışıklık, anahtar ile şifreli metin arasındaki ilişkinin olabildiğince karmaşık olması; yayılma ise açık metindeki tek bir değişikliğin şifreli metnin büyük bir kısmına yayılmasıdır. Şifreli verinin entropisinin yüksek, histogramının düzgün dağılımlı olması bu özelliklerin göstergeleri olarak kullanılır.

## 5. Türkçe yazım değerlendirme ve denetim aracı

### 5.1 Problem ve amaç

Dördüncü öneri, Türkçe metin üretenler için gerçek zamanlı çalışan bir yazım değerlendirme ve denetim aracıdır. Araç yazım sırasında bağlamsal ve algoritma tabanlı kelime düzeltmeleri yapacak, ayrıca metnin okuyucuda bırakacağı etkiyi metin okuyucuya ulaşmadan yazara gösterecektir. Grup, Türkçenin dünyada milyonlarca kişi tarafından konuşulduğunu, Türkçeyi sonradan öğrenenler dahil birçok kişinin yazım ve dil bilgisi hataları yaptığını belirtir. İngilizce için Grammarly gibi araçlar bulunduğu halde Türkçe için bağlamsal yazım denetimi yapan bir aracın olmadığı vurgulanır.

<!-- BELİRSİZ: Problem tanımının İngilizce anlatılan kısmının büyük bölümü altyazıda Whisper halüsinasyonu nedeniyle okunamıyor (yaklaşık 01:37:00-01:40:30); yalnız genel çerçeve aktarıldı. -->

### 5.2 Önerilen çözüm

Önerilen çözüm yedi işlevden oluşur; slaytta her biri için bir örnek çıktı verilir (ekrandan, 01:40:00):

| İşlev | Örnek çıktı |
|---|---|
| Varlık ismi tanıma (NER) | ORG: TÜBİTAK |
| Sözcük türü (PoS) | İsim: bilişim güvenliği, elektronik; Bağlaç: ve; Sıfat: ileri |
| Metin ton analizi | Saygılı: %95 |
| Metin ve üslup sınıflandırma | Resmi: %90 |
| Yazım denetimi | "bilisim" için "bilişim?" önerisi |
| Metin tamamlama | "bilişim, bilgi ..." için "güvenliği?" önerisi |
| Metin skorlandırma | %95 |

- NER, kişi, kurum ve yer adlarını bulur; özel ad küçük harfle yazılmışsa büyük harf önerilir.
- PoS etiketleme, eklerin ve bağlaçların yazımını denetlemek için kullanılır; örneğin bir sözcük bağlaç olarak etiketlenirse bitişik yazılmışsa ayrı yazılması önerilir.
- Ton analizi ve üslup sınıflandırma (saygılı, resmi, gayriresmi gibi sınıflar), konu oranları ve olumlu-olumsuz skorlama, metnin okuyucuda bırakacağı etkiyi gösterir.

### 5.3 Mimari

Proje web tabanlıdır ve birden çok doğal dil işleme servisi içerir. Modellerin eğitimi için bir metin veri tabanı oluşturulacak ve veri etiketlemesi yapılacaktır; veri setlerinin çoğu açık kaynak olacak, üzerine eklemeler yapılacaktır. Mimari slaytı şu bileşenleri içerir (ekrandan, 01:45:00):

- Giriş sayfası ve hesap sayfası; kimlik doğrulama için Keycloak.
- Bütün istekleri servislere yönlendiren bir middleware.
- Dokümanların saklandığı Elasticsearch (metinde arama ve güncelleme hızı nedeniyle); kullanıcı bilgileri ilişkisel bir veri tabanında (örneğin MS SQL).
- Dokümanlar sayfası ve editör; editör için TinyMCE, Quill gibi açık kaynak editörler, Angular ya da React ile entegre.
- Docker içinde NLP servisleri: NER, PoS, sınıflandırma, sonraki cümle tahmini (NSP), maskeli dil modeli (MLM), analiz servisi.
- Gömme (embedding) vektörlerinin paylaşıldığı Redis ve bir veri etiketleme arayüzü.

Kullanıcı yazdıkça metin büyür; her seferinde 12 katmanlı BERT-base modeline istek atmamak için metin bloklar halinde işlenir, BERT tarafından üretilen kelime vektörleri Redis'e yayımlanır (publish-subscribe yapısı) ve farklı NLP servisleri bu vektörleri buradan alır.

BERT'in ön eğitimden gelen iki bileşeni doğrudan işlevlere eşlenir:

- Sonraki cümle tahmini (Next Sentence Prediction): iki cümlenin birbirini izleyip izlemediğini belirleyen ikili bir sınıflandırmadır. Sonuç "hayır" çıkarsa kullanıcıya bu iki cümlenin birbirinden bağımsız olduğu, paragraf başı yapılabileceği önerilir.
- Maskeli dil modeli (Masked Language Model): bağlamsal yazım denetimi için kullanılır. Gerçek zamanlı çalışan, uzaklık algoritmasına dayalı bir yazım denetimi servisi ayrıca bulunur; bağlamsal denetim maliyetli olduğu için buton ile çalıştırılır. Kullanıcı belirli bir karakter dizisi (örneğin üç alt çizgi) yazıp istek attığında model o boşluk için sözcük önerir; bu özellik sunucu maliyeti nedeniyle ücretli olarak düşünülür.

Görevler cümle sınıflandırma ve token sınıflandırma olarak ikiye ayrılır, bir de dil modeli vardır. Grup çoğu görevde %95-98 doğruluk bekler.

### 5.4 Kazanımlar, rakipler, zaman planı ve riskler

Orta ve uzun vadeli kazanımlar (ekrandan, 01:50:00): NER ve PoS araçlarının başka projelerin başarımını da artırabilmesi; basın-yayın kuruluşları, yayınevleri ve bakanlıklar tarafından kullanılabilecek bir ürün; Türkçe içerik üreten çok sayıda kişinin kullanabileceği bir araç olarak yüksek yaygın etki; açık kaynak olarak geliştirilip yayımlanması. Açık kaynağın güvenlik ve sürekli gelişim açısından avantajlı olduğu belirtilir. Rakip karşılaştırmasında Grammarly, Microsoft Word ve Google Dokümanlar ele alınır; grubun aracının Grammarly'nin özelliklerini Türkçe için sunacağı söylenir.

Proje 12 ay ve yedi iş paketidir: metin türü ve duygu sınıflandırma, NER ile büyük harf ve eklerin yazımı (veri seti ve en iyi mimarinin seçimi), dil modellerinin karşılaştırılması ve bağlamsal yazım denetimi (önceden eğitilmiş modellerin entegrasyonu, gerekirse ince ayar), modellerin konteynerleştirilip servis haline getirilmesi, middleware, ön yüz, son testler ve hata düzeltmeleri.

Riskler olasılık, etki ve yanıt stratejisiyle verilir. Slayttaki ilk risk şöyledir (ekrandan, 01:55:00): etiketli veri miktarının yetersiz kalması; olasılık düşük, etkisi orta, yanıt stratejisi elle veri etiketlemesiyle veri miktarının artırılması. Diğer riskler: model başarımının hedeflenen %95'in altında kalması (veri setini genişletmek ya da BERT yerine başka bir mimariye geçmek), uygulamanın gerçek zamanlı çalışmada akıcı olmaması (GPU kullanımı, servislerin ölçeklendirilmesi, mimaride iyileştirme) ve seçilen açık kaynak editörün yetersiz kalması (başka bir açık kaynak editöre geçiş ya da bütçeyi aşmayacak bir satın alma).

### 5.5 Hocanın soruları ve geri bildirimi

**Soru:** Kaggle'daki veri setleri Türkçe mi? Raporda bilimsel referansları, kimin hazırladığı, büyüklükleri konusunda yeterli açıklama var mı? **Cevap:** Veri setleri Türkçedir, ancak raporda ve sunumda veri seti ayrıntısı verilmemiş olabilir.

Hoca, veri setinin büyüklüğünün çok önemli olduğunu, Kaggle'da yeterli miktarda Türkçe veri bulunmamasının bir problem olabileceğini, verinin ne kadar olduğuna, nereden geldiğine, hangi alanlardan derlendiğine ve çeşitliliğine bakılması gerektiğini söyler.

**Soru:** BERT'in makalelerdeki yüksek başarımı Türkçe metinler için mi, İngilizce için mi? **Cevap:** İngilizcede zaten yüksektir; Türkçe için önceden eğitilmiş bir sürüm de vardır ve NER, PoS gibi farklı alt görevlerde test edilmiş çalışmalar bulunur.

Hoca, yeterli olmazsa RoBERTa, ALBERT gibi alternatiflere de bakılması gerektiğini ekler.

## 6. Siber tehdit algılama merkezi sistemi

### 6.1 Amaç, araştırma sorusu ve önem

Son öneri, tespit ve erken uyarı yoluyla siber tehditlerin önüne geçecek bir siber tehdit algılama merkezi sistemidir. Sistem çeşitli kaynaklardan veri toplayacak ve makine öğrenmesi algoritmalarıyla analiz edecektir; farklı sektörlerdeki şirket ve kurumların siber güvenliği için kullanılabilmesi, diğer siber güvenlik ürünleriyle entegre çalışabilmesi ve bu alanda çalışacak araştırmacılara kaynak olması hedeflenir.

Araştırma sorusu: "Siber tehdit tespit sistemiyle bir erken uyarı sistemi kurmak mümkün müdür?" Hipotez: çeşitli kaynaklardan veri toplayıp analiz eden bir siber tehdit algılama merkezi sistemi etkili bir erken uyarı çözümü sağlayabilir. Projenin önemi, ülkenin ve dünyanın karşı karşıya olduğu siber güvenlik sorunlarına katkıda bulunmak ve çeşitli sektörlerdeki kurumların kullanabileceği bir sistem oluşturmaktır (ekrandan, 02:05:00).

### 6.2 Riskler ve tedbirler

- Verinin bütünlüğünün bozulması: veri bütünlüğü algoritmalarıyla kontrol.
- Modelin aşırı öğrenmesi (overfitting): model eğitildiği veriye aşırı uyum sağlar ve başka verilerde yanlış sonuç üretir; verinin daha büyük bir kısmını teste ayırmak ve aşırı öğrenmeyi önleyen yöntemler.
- Yanlış pozitifler: testleri artırmak ve ekip üyelerince elle kontrol.
- Güncellemeden sonra performansın düşmesi: her güncellemeden önce performansın kaydedilip karşılaştırılması, gerekirse alternatif modele geçilmesi.
- Yeni verilerle uyumsuzluk: yeni verilerin ön işlemeden önce incelenmesi.
- Makalenin hedeflenen dergide kabul edilmemesi: göndermeden önce uzman görüşü alınması.

Beklenen etkiler toplumsal (siber güvenlik farkındalığının artması), ekonomik (işletmelerin siber güvenliğe daha çok yatırım yapması, sektördeki firmaların gelişmesi) ve ulusal güvenlik (siber tehditlere karşı daha dirençli olunması) olarak sıralanır.

### 6.3 Yöntem

Proje 14 aydır. Akış şeması şöyledir (ekrandan, 02:10:00):

```text
Veri Seti Oluşturma
  -> Ön İşleme  (Veri Normalizasyonu, Veri Ölçeklendirme,
                 Boş ve anlamsız değerlerin kaldırılması)
  -> Veri Bölme -> Eğitim Veri Seti (%70) + Test Veri Seti (%30)
  -> Eğitim  (SVM Algoritması)
  -> Başarı Ölçme
```

- Veri seti: daha önce gerçekleşmiş saldırı verileri, normal faaliyet verileri ve etiketli veriler içermelidir; saldırı türü, yoğunluğu, hedefi ve başarılı olup olmadığı bilgileri bulunmalıdır. En önemli kaynak güvenlik cihazlarının iz kayıtlarıdır (loglar): güvenlik duvarları, saldırı tespit (IDS) ve saldırı önleme (IPS) sistemleri.
- Ön işleme (ekrandan, 02:15:00): veri normalleştirme, ölçeklendirme, aykırı değerlerin temizlenmesi ve veri türü dönüştürme. Loglarda tarih biçimi kaynağa göre değişebilir (gün-ay-yıl ya da ay-gün-yıl); bu standartlaştırılmalıdır. NAT bilgisi, port numaraları ve politika eylemi (izin, engelleme, düşürme, izleme) gibi alanlar önemli, arayüz adı gibi alanlar daha az önemlidir. Amaç, logu tanıma mekanizmasına uygun, standart ve kompakt bir ara forma getirmektir.
- Model: normal faaliyet verileri ve etiketli saldırı verileriyle eğitilen model normalden sapmaları tespit edecek, bu sapmalar potansiyel saldırı olarak işaretlenecektir. Algoritma olarak SVM seçilir; gerekçe olarak bankacılık sektöründe SVM, KNN ve rastgele ormanı karşılaştıran ve en iyi sonucu SVM'de bulan bir çalışma gösterilir.
- Değerlendirme: accuracy, precision, recall ve F1. Başarı yetersizse veri seti genişletilip eğitim yeniden yapılacak; yeni saldırı türleri ortaya çıktıkça veri seti güncellenecektir.

Grup örnek girdi ve çıktı dosyalarını gösterir. Girdi dosyasında tarih, saat, kaynak ve hedef IP, protokol, logun geldiği platform ve paketin izin verildiği, düşürüldüğü ya da engellendiği bilgisi bulunur. Çıktı dosyası (ekrandan, 02:20:00) şu sütunlardan oluşur: süre (duration), protokol tipi (udp, tcp), servis (private, http, smtp, ftp_data, domain_u), bayrak (SF), kaynak bayt sayısı, hedef bayt sayısı ve son sütunda sınıf etiketi ("normal" ya da "snmpgetattack").

> **Ek bilgi (derste anlatılmadı):** Gösterilen sütunlar (duration, protocol_type, service, flag, src_bytes, dst_bytes ve snmpgetattack gibi saldırı etiketleri) büyük olasılıkla KDD Cup 1999 ya da ondan türetilmiş bir ağ saldırı tespit veri setine aittir. Bu veri setlerinde her satır bir bağlantı kaydıdır ve özellikler ham paket loglarından önceden çıkarılmıştır; yani girdi logları ile bu tablo arasında bir özellik çıkarma adımı vardır.

### 6.4 Hocanın soruları ve geri bildirimi

Literatür bilgisi yöntem anlatılırken verilince hoca bunun yerinin literatür taraması bölümü olduğunu, yöntemde yalnız grubun kendi yaklaşımının anlatılması gerektiğini, ayrıca raporda literatür bölümünün bulunmadığını belirtir.

Hoca örnek çıktı dosyası üzerinden girdi-çıktı ilişkisini sorgular:

**Soru:** Son sütun (G) ilk altı sütuna (A-F) mı bağlı? **Cevap:** Evet; G sütunu değerlendirmenin sonucudur.

**Soru:** Girdi dosyasını input, bunu output sayarsak projenin yedi çıktısı varmış gibi görünüyor. SVM'e girdi olarak girdi dosyasındaki sütunları verip çıktı olarak yalnız G'yi mi elde edeceğiz? A-F'nin G ile ilişkisi nedir? **Cevap:** Çelişkili cevaplar verilir.

Hoca durumu şöyle özetler: G girdi dosyasındaki alanlara bağlıysa A-F'nin bir etkisi yoktur; ama A-F girdiden özellik seçimi ya da başka bir işlemle elde ediliyorsa asıl model girdileri A-F'dir ve aradaki dönüşüm tanımlanmalıdır. Özellik çıkarma, ham veriden ayırt edici özelliklerin çıkarılmasıdır. Öğrencinin k-means kullanan makalelerden söz etmesi üzerine hoca k-means'in verileri grupladığını, özellik çıkarmadığını hatırlatır. SVM 10 özellik istiyorsa bu 10 özelliğin nereden geldiği gösterilmelidir. Dosyanın incelenen bir çalışmadan alındığı anlaşılınca hoca, örnek olarak gösterilen bir dosyada bile girdi ile çıktı arasındaki ilişkinin açıklanması gerektiğini, veri setinin nasıl elde edilip kullanılacağına dair yeterli açıklama olmadığını söyler.

> **Hocanın vurgusu:** Modelin girdisi ve çıktısı açıkça tanımlanmalıdır. Ham veriden modele giren özelliklere nasıl ulaşıldığı (özellik çıkarma ya da seçme adımı) gösterilmeden yöntem eksik kalır.

**Soru:** Veri setini nereden buluyorsunuz? **Cevap:** Kaggle'dan bir veri seti kullanılacak; ileride güvenlik duvarı, IPS ya da IDS loglarının standartlaştırılarak sisteme verilmesi hedeflenir.

**Soru:** Neden SVM? SVM'den daha hızlı yöntemler de var; bu yaklaşımda kullanılabilecek 15-16 makine öğrenmesi yöntemi var, belki daha başarılı ya da daha hızlı olurlar. **Cevap:** İncelenen birkaç çalışmada üç-dört algoritma karşılaştırılmış ve en başarılısı SVM olmuş.

**Soru:** SVM'in hangi türü, hangi versiyonu kullanılmış? **Cevap:** Makalelerde belirtilmemiş.

**Soru:** Neden %70'e %30 ayırıyorsunuz? **Cevap:** Başlangıç için seçildi; sonuç yeterli olmazsa oran değiştirilecek.

Hoca bu yaklaşımı eleştirir: sonuç yeterli olmadığında bölünmeyi değiştirmek, yapılan eğitimi çöpe atıp sıfırdan (örneğin %80-%20 ya da %90-%10 ile) eğitmek demektir; eski eğitim yeniden kullanılırsa yanlılık (bias) oluşur. Bu yüzden "%70'te sabit kalacak" denmemelidir. Asıl kullanılması gereken teknik k katlı çapraz doğrulamadır, çünkü verinin dağılımı burada önemlidir. Hoca önerinin veri madenciliği metodolojisine uygun olmasını beklediğini, bazı kısımların bu metodolojinin sınırlarını aştığını söyler.

> **Hocanın vurgusu:** Sabit bir eğitim-test oranı yerine k katlı çapraz doğrulama kullanılmalıdır; sonuç kötü çıktı diye bölünme oranını değiştirip yeniden denemek doğru bir yöntem değildir.

Son olarak hoca slaytları baştan gözden geçirtir. Amaç, hedef ve öneri bölümleri birbirini tekrar eder; mantıksal bir sıra (insicam) yoktur. Bu kısımlarda çok ayrıntı verilmiş, ama projenin gerçeklenmesine ilişkin ayrıntı diğer slaytlarda yetersiz kalmıştır; mevcut ayrıntıların bir kısmı da makine öğrenmesi metodolojisiyle uyumsuzdur. Hoca bunların sunumun değil projenin içeriğiyle ilgili olduğunu, ileride bu alanda çalışılacaksa bu boyutlarla karşılaşılacağını hatırlatır.

## 7. Geri bildirimlerden çıkan genel ilkeler

Hocanın beş sunuma verdiği geri bildirimler, bir araştırma projesi önerisinin yazımı için şu ilkelere toplanabilir:

- Literatür özeti rapora yazılmalıdır. Hakem kendi araştırmasını yapmaz; mevcut çalışmalar ve önerinin onlardan farkı (özgün değer) açıkça gösterilmelidir. Literatür bilgisi yöntem bölümünde değil, literatür bölümünde verilir.
- Kaynaklar doğrulanmalıdır: bir makalenin nerede yayımlandığı bilinmeli, makaledeki kavramlar (örneğin "geri yayılım sinir ağı") eleştirel okunmalıdır.
- Yöntem seçimi gerekçelendirilmelidir. Problem türü (regresyon ya da sınıflandırma) doğru belirlenmeli, seçilen yöntemin alternatifleri (doğrusal olmayan regresyon, lojistik regresyon, lasso, farklı makine öğrenmesi yöntemleri) düşünülmeli, kullanılacak yöntemin türü ve sürümü belirtilmelidir.
- Metrik problem türüne uygun olmalıdır: sınıflandırmada accuracy, precision, recall ve F1; sayısal tahminde RMSE, MAE gibi hata ölçüleri; ölçülmesi zor nitelikler (görsel gerçekçilik gibi) için kullanıcı değerlendirmesi. Kriptografide güvenlik karışıklık ve yayılma özellikleriyle, entropi ve histogram gibi ölçütlerle değerlendirilir.
- Girdi, çıktı ve veri seti açıkça tanımlanmalıdır: veri setinin kaynağı, büyüklüğü, dili, çeşitliliği; ham veriden modele giren özelliklere nasıl ulaşıldığı.
- Risk analizi veriye özgü riskleri ayrı ayrı içermelidir: veri kalitesi (gürültü, eksik, tekrarlı, hatalı değer) ve dengesiz veri dağılımı.
- Deney tasarımında k katlı çapraz doğrulama tercih edilmeli, sonuca bakarak bölünme oranını değiştirmekten kaçınılmalıdır.
- Sunumda bölümler mantıksal bir bütünlük içinde olmalı, ayrıntı en çok projenin nasıl gerçekleştirileceğine ayrılmalıdır.

## Örnek Sorular

Aşağıdaki sorular hocanın sunumlardan sonra sözlü olarak sorduğu sorulardır.

**Soru 1** (derste sözlü, 00:28:45): Girdilerin hepsi zaten sayısal özelliklerse, salım tahmini için neden yapay sinir ağı kullanıyorsunuz? Yapay sinir ağı özellik çıkarır mı?

> **Çözüm (derste verildi):** Klasik yapay sinir ağı özellik çıkaran bir yapı değildir; özellik çıkarma evrişimli ağların işidir. Sayısal girdiler zaten özelliktir. Problem sayısal çıktı ürettiği için bir regresyon problemidir; yapay sinir ağının yanında doğrusal olmayan regresyon, lojistik regresyon ya da lasso gibi yöntemler de denenmelidir.

**Soru 2** (derste sözlü, 00:26:12): Bir makalede geçen "BP (geri yayılım) sinir ağı" ne demektir?

> **Çözüm (derste verildi):** Geri yayılım bir öğrenme algoritmasıdır, ağın mimarisini anlatmaz. Böyle bir mimari yoktur; kastedilen büyük olasılıkla geri yayılımla eğitilen ileri beslemeli bir sinir ağıdır.

**Soru 3** (derste sözlü, 00:31:54): Precision, recall, accuracy ve F1, sonucu sayı olan bir problemde metrik olarak kullanılabilir mi?

> **Çözüm (derste verildi):** Hayır. Bunlar kategorik çıktılar için sınıflandırma metrikleridir. Sayısal çıktı üreten bir tahminde RMSE ve MAE gibi hata ölçüleri kullanılır.

**Soru 4** (derste sözlü, 00:32:25): Risk analizinde veri dengesizliği nerede? Veri kalitesi ile dengesiz veri aynı şey midir?

> **Çözüm (derste verildi):** Aynı şey değildir. Çıktı 1-100 aralığında bir milyon, 300-350 aralığında yalnız 10-20 örnek içeriyorsa bu dengesiz veri problemidir. Gürültülü, eksik, tekrarlı ya da aralık dışı (örneğin 0-100 olması gerekirken 500 gelen) değerler ise veri kalitesi sorunudur. İkisi risk tablosunda ayrı ele alınmalıdır.

**Soru 5** (derste sözlü, 01:05:36): Algoritmalardan "düzgün sonuç verenleri" kullanacağız diyorsunuz. Örneğin bir yıkılma animasyonunun gerçekçiliği için bilimsel bir metrik var mı?

> **Çözüm (derste verildi):** Bu standart bir görüntü işleme işi olmadığından PSNR ya da SNR gibi doğrudan bir ölçüt yoktur; değerlendirme öznel ve görseldir. Bu nedenle kullanıcı geri bildirimleriyle (anket) değerlendirme yapılır.

**Soru 6** (derste sözlü, 01:30:28): ECC'nin RSA'ya faydası işlem karmaşıklığı açısından mı, yalnız güvenlik açısından mı? Aynı bit sayısında hangisinde daha çok işlem olur ve neden?

> **Çözüm (derste tam verilmedi):** Derste gruptan "aynı güvenlik için ECC daha az bit gerektirir" cevabı alınır; hoca bunun bellekle ilgili olduğunu, işlem farkının nereden geldiğinin açıklanmadığını belirtir ve soru cevapsız kalır.

> **Ek bilgi (derste anlatılmadı):** RSA'nın güvenliği büyük sayıları çarpanlarına ayırmanın zorluğuna dayanır ve bu problem için alt-üstel algoritmalar bulunduğundan güvenlik için çok uzun modüller (örneğin 3072 bit) gerekir; işlemler bu uzun sayılar üzerinde modüler üs almadır. Eliptik eğri ayrık logaritma problemi için genel amaçlı bilinen en iyi saldırılar üstel zamanlı olduğundan aynı güvenlik çok daha kısa anahtarla (örneğin 256 bit) sağlanır. İşlem farkı büyük ölçüde bu anahtar uzunluğu farkından, yani çok daha küçük sayılar üzerinde aritmetik yapılmasından gelir.

**Soru 7** (derste sözlü, 01:33:07): Kriptolojide bir metnin ya da mesajın güvenli kabul edilmesi için temel iki kavram nedir?

> **Çözüm (derste verildi):** Karışıklık (confusion) ve yayılma (diffusion). Hoca, algoritmaların bu iki özellik açısından karşılaştırılmasını ve şifreli verinin entropi, histogram gibi ölçütlerle analiz edilmesini bekler.

**Soru 8** (derste sözlü, 02:20:30): Örnek çıktı dosyasındaki son sütun ilk altı sütuna bağlıysa, SVM'in girdisi nedir? Girdi logundan bu altı sütuna nasıl ulaşılır?

> **Çözüm (derste verildi):** Eğer A-F sütunları ham girdiden özellik çıkarma ya da seçme ile elde ediliyorsa modelin asıl girdileri A-F'dir ve bu dönüşüm adımı tanımlanmalıdır. k-means veriyi gruplar, özellik çıkarmaz. SVM kaç özellik alıyorsa bu özelliklerin nereden geldiği gösterilmelidir.

**Soru 9** (derste sözlü, 02:26:31): Veriyi neden %70 eğitim, %30 test olarak ayırıyorsunuz? Sonuç yetersizse oranı değiştirmek doğru mu?

> **Çözüm (derste verildi):** Sonuç kötü diye oranı değiştirip yeniden eğitmek, önceki eğitimi çöpe atmak demektir; eski eğitimi yeniden kullanmak yanlılık oluşturur. Verinin dağılımını da hesaba katan k katlı çapraz doğrulama kullanılmalıdır.

**Soru 10** (derste sözlü, 01:59:41): BERT'in makalelerdeki yüksek başarımı Türkçe metinler için mi geçerli?

> **Çözüm (derste verildi):** İngilizce sonuçlar doğrudan Türkçeye taşınamaz. Türkçe için önceden eğitilmiş BERT sürümleri ve NER, PoS gibi alt görevlerde test edilmiş çalışmalar vardır; yetersiz kalırsa RoBERTa, ALBERT gibi alternatiflere bakılmalıdır.

## Dersin Toparlaması

Bu derste beş proje önerisi dinlendi: sinir ağlarıyla sera gazı tahmini, ciddi oyunla deprem sonrası müdahale eğitimi, kablosuz sensör ağlarında eliptik eğri kriptografisi, Türkçe yazım denetim aracı ve siber tehdit algılama sistemi. Teknik içerik olarak eliptik eğride nokta toplama, ECC tabanlı Diffie-Hellman anahtar değişimi ($R = K_A Q_B = K_B Q_A$) ve anahtarın Hamming ağırlığını azaltarak skaler çarpım maliyetini düşürme fikri (1788 örneğinde 8 toplamadan 5'e), BERT'in maskeli dil modeli ve sonraki cümle tahmini bileşenlerinin yazım denetimine uyarlanması ve log verisiyle SVM tabanlı saldırı tespiti öne çıktı.

Hocanın geri bildirimleri, önceki dersteki ilkeleri pekiştirdi: özgün değer literatüre dayanarak ve rapora yazılarak gösterilmeli, yöntem seçimi problem türüne göre gerekçelendirilmeli ve alternatiflerle karşılaştırılmalı, metrikler problem türüne uygun seçilmeli, veri seti ile girdi-çıktı ilişkisi açıkça tanımlanmalı, dengesiz veri ve veri kalitesi ayrı riskler olarak ele alınmalı, deney tasarımında k katlı çapraz doğrulama kullanılmalıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
