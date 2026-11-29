# Ders 1 Genişletilmiş Notu: Makine Öğrenmesinde Yeni Problemler ve Proje İlerleme Görüşmeleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yapısı
- 2. Aktif Öğrenme
- 3. Yarı Eğiticili Öğrenme
- 4. Öğrenme Transferi
- 5. Çok Görevli Eğitim
- 6. Hiperparametre Optimizasyonu
- 7. Aktif Örnekleme
- 8. İnsan-Makine İşbirliği
- 9. Az Sayıda Örnekle Eğitim
- 10. Veri Zenginleştirme
- 11. Makine Öğrenmesi Algoritmalarını Kandırma
- 12. Proje İlerleme Görüşmelerinden Teknik Geri Bildirimler
- Örnek Sorular

## 1. Dersin Yapısı

Ders iki bölümden oluşur. İlk bölümde hoca "ML v2" başlıklı sunumla makine öğrenmesinde son yıllarda öne çıkan problem türlerini ve bunlara önerilen çözümleri tek tek, kısa kısa tanıtır. Bu yaklaşımların ileride proje ve tez çalışmalarında işe yarayabileceğini söyler. İkinci bölümde öğrenciler dönem projelerindeki ilerlemeyi ekran paylaşarak gösterir, hoca her projeye teknik geri bildirim verir. Bu notta sunanların kimliği ve kişisel bilgileri yer almaz; yalnız tartışılan yöntemler ve hocanın önerileri aktarılır.

## 2. Aktif Öğrenme

### 2.1 Tanım ve amaç

Aktif öğrenme (active learning), eğitim örneklerinin etiketlerinin başta belli olmadığı, algoritmanın etiketini istediği örnekleri kendisinin seçtiği öğrenme biçimidir. Standart eğitimde girdiler ve onlara ait çıktılar (etiketler) baştan elimizdedir ve model bunlarla kurulur. Aktif öğrenmede başlangıçta yalnız girdiler vardır. Model girdileri inceler, "şu örneklerin etiketlerini istiyorum" der, etiketler gelir, model yeniden analiz yapar, yeni örnekler ister ve süreç böyle ilerler.

Bu süreç sonunda bütün örneklerin etiketlerine ulaşmak mümkündür, ama asıl istenen bu değildir. Amaç veri etiketleme maliyetini azaltmaktır: tüm eğitim kümesinin etiketlerini almak yerine bir kısmıyla, belirli bir test kümesi üzerinde tüm eğitim kümesini kullanmış olmaya göre benzer, kabul edilebilir derecede düşük ya da daha yüksek başarı elde etmek.

### 2.2 Adımlar

Slayttaki adımlar şöyledir (ekrandan, 00:15:00):

- A: Küçük bir eğitim setiyle (E) başla. Eğitim kümesinin az bir kısmının etiketlerini iste.
- B: Bir model üret. Bu modele göre etiketsiz eğitim örneklerine (EE) dair tahminlerini üret.
- C: Bu tahminlere göre bu örneklerden bir kısmını seç (tahmin varyasyonuna göre) ve etiketlerini iste. Seçilenleri EE'den çıkar, E'ye ekle.
- B ve C adımlarını tekrar et.

E ile EE'nin toplamı her zaman tüm eğitim kümesidir.

### 2.3 Sayısal senaryo

Hoca süreci 10.000 örnekli bir eğitim kümesiyle somutlaştırdı (ekrandan, 00:25:00). Başlangıçta hiçbir örneğin etiketi bilinmiyor ve her adımda 100 örneğin etiketi isteniyor:

| Adım | Etiketli örnek | Model | Etiketsiz örnek |
|---|---|---|---|
| 1 | 100 | M1 | 9900 |
| 2 | 200 | M2 | 9800 |
| 3 | 300 | M3 | 9700 |
| ... | ... | ... | ... |
| 33 | 3300 | M33 | 6700 |
| ... | ... | ... | ... |
| 99 | 9900 | M99 | 100 |
| 100 | 10.000 | M100 | 0 |

Birinci adımda rastgele seçilen 100 örneğin etiketi etiketleyicilerden gelir ve M1 eğitilir. M1, kalan 9900 örneğin etiketlerini tahmin eder; bu tahminlere göre 100 örnek daha seçilir, etiketleri istenir ve 200 etiketli örnekle M2 eğitilir. Süreç böyle devam ederse 100. adımda bütün veri etiketlenmiş olur.

Amaç, 1 ile 99 arasında bir yerde durabilmektir. Örneğin 33. adımda durulup M33 kullanılmaya karar verildiğini düşünelim. Bir de test kümesi vardır. Test kümesinde M33'ün başarısı ile bütün verilerle eğitilmiş M100'ün başarısı arasındaki fark küçükse iyi bir şey başarılmış demektir: 10.000 etiket yerine 3300 etiketle yeterince iyi bir model elde edilmiştir.

### 2.4 Rastgele seçim ve istenen eğri

Her adımda hangi 100 örneğin seçileceği bu yöntemin kritik noktasıdır. En basit yol rastgele seçimdir. Bu durumda da M1, M2, ..., M100 modellerinin test başarıları çizdirilebilir: x ekseni adım (model) numarası, y ekseni test başarısıdır. Eğitim kümesi büyüdükçe test başarısı genelde artar, bir yerden sonra sabitlenir. Yani rastgele seçimde de başarının artacağını zaten tahmin ederiz.

Aktif öğrenmenin sorusu şudur: rastgele seçimden daha iyi bir seçim stratejisi kullanılabilir mi? İstenen eğri daha dik yükselip erkenden yüksek başarıya ulaşan, sonra yatay giden bir eğridir. Bu, çok daha az etiketli veriyle en sondaki başarıya çok yakın bir başarıya erişildiği, sonradan eklenen örneklerin çok bir şey ifade etmediği anlamına gelir.

### 2.5 Tahmin varyasyonuyla seçim

Seçim için şöyle bir şey yapılabilir. Modelin bir kollektif öğrenme algoritması olduğunu düşünelim, örneğin içinde 10 ağaç bulunan bir random forest. Bu 10 temel öğrenicinin (base learner) etiketsiz 9700 örneğe verdiği cevaplar bulunabilir. Bütün temel öğrenicilerin aynı kararı verdiği örnekler "kolay", farklı kararlar verdiği örnekler "zor" örnekler olarak adlandırılabilir.

Burada gerçek değere bakılmaz. Bu örneklerin etiketleri bilinmez; hangilerini doğru, hangilerini yanlış tahmin ettiğimize dair bilgi yoktur. Etiketler bilinseydi aktif öğrenmeye zaten gerek olmazdı. Elimizde yalnız tahminler vardır.

Topluluk kullanılmıyorsa tek bir modelin sınıf olasılıkları kullanılabilir; birçok temel öğrenici her sınıfa ait olma olasılığını tek başına verebilir. Hoca bunun, kollektif öğrenmede temel öğrenicilerin kararlarını birleştirirken de kullanıldığını hatırlattı. Üç sınıflı bir problemde:

- A için %90, B için %5, C için %5 olasılık veren bir örnek kolaydır.
- A için yaklaşık %40, B için %30, C için %30 ya da %33-%33-%34 gibi olasılıklar veren bir örnek zordur. Model bir sınıfı seçecektir ama kararından emin değildir.

Slayttaki çizimde (ekrandan, 00:30:00) üç sınıflı (mavi, kırmızı, sarı) iki boyutlu bir veri kümesi var. Yıldızlar tüm eğitim kümesi, üçgenle işaretlenenler mevcut eğitim kümesi (etiketi bilinen yaklaşık 12 örnek), yuvarlakla işaretlenenler seçilen örneklerdir. Seçilen örnekler, kırmızı ve sarı sınıfların iç içe geçtiği belirsiz bölgede toplanmıştır. Algoritma, etiketi belli olanlar arasında karar sınırını tam nereden çekeceğinden emin olmadığı bölgeye odaklanır; oradan ne kadar çok örnek alırsa sınırı o kadar iyi çizebilir.

### 2.6 Aktif öğrenmenin açık soruları

Slayttaki sorular (ekrandan, 00:35:00) derste öğrencilerle tartışıldı:

- İlk eğitim seti (E) nasıl seçilebilir? Önemi var mı? Bir öğrenci seçilen örneklerin hepsi aynı sınıftan olursa iyi olmayacağını söyledi; hoca doğruladı. Bir başka öğrenci rastgele seçim önerdi. Hoca rastgele seçimde sınıf dağılımlarının orijinale tahminen benzer olacağını söyledi. Süreç yerel bir optimizasyon olduğu için farklı başlangıçlar farklı sonlara götürür. Kümeleme yapıp kümelerden örnek seçmek gibi yollar düşünülebilir ama sınıf bilgisi olmadığından başlangıçta çok doğru bir şey yapmak güçtür.
- EE'deki örneklerin sınıflandırma problemlerinde tahmin varyasyonu nasıl hesaplanır? Temel öğrenicilerin uyuşmazlığı ya da sınıf olasılıklarının dağınıklığıyla (2.5).
- Tahmin varyasyonu regresyon problemlerinde nasıl ölçülebilir? Bir öğrenci kayıp fonksiyonuna bakmayı önerdi. Hoca buna itiraz etti, çünkü örneğin etiketi yoktur ve kayıp hesaplanamaz. Başka bir öğrenci farklı temel öğrenicilerin tahminlerinin ne kadar değiştiğine bakmayı önerdi; hoca bunu doğruladı. Temel regresörlerin her biri bir tahmin üretir ve bu tahminlerin varyansı tahmin varyasyonudur. Biri çok yüksek, biri çok düşük söylüyorsa örnek zordur; tahminler birbirine yakınsa kolaydır.
- Tahmin varyasyonu çok (zor) mu az (kolay) mı olan örnekler seçilmeli? Deneylerle incelendi (2.7).
- B ve C adımlarının tekrarı ne zaman durmalı? C adımında ne kadar örnek eklenmeli (ör. eğitim kümesinin %1'i mi)? Hoca bunları aktif öğrenmenin hiperparametreleri olarak düşünmeyi önerdi.

### 2.7 Deney bulguları

Grafiklerde x ekseni adım sayısıdır. Eğitim kümesi 20 parçaya bölünmüş, her adımda bir parça eklenmiş, 20. adımda bütün eğitim kümesi kullanılmıştır. Bu yüzden her grafikte iki eğri son noktada aynı yere, yani tam eğiticili (supervised) başarıya ulaşır. Eğrilerden biri rastgele seçim, diğeri aktif seçimdir; istenen, aktif eğrinin rastgele eğrinin üstünde seyretmesidir.

Önce kolay örneklerin eklendiği deneylerde aktif eğri çoğunlukla rastgele eğrinin altında kaldı. Önce zor örneklerin eklendiği deneylerde aktif eğrinin daha yukarıda seyrettiği veri kümeleri görüldü; bir veri kümesinde aktif eğri önce epey yükselip, sona doğru kolay örnekler eklenince bir miktar düştü.

Bazı veri kümelerinde (ör. CMC, balance-scale) bütün etiketleri kullanmak, başlangıçtaki az sayıda veriyle eğitmekten daha kötü sonuç verdi. Hoca bunun mantıklı olmadığını, bu veri kümelerinin iyi modellenemediğini ve çok iyi problemler olmadığını söyledi. Bazı veri kümelerinde ise rastgele seçilen 100 örnekle bile tüm veriye benzer performans elde edildi.

Slayttaki bulgular (ekrandan, 00:40:00):

- Önce kolay örnekleri eklemek iyileştirmiyor.
- Önce zor örnekleri eklemenin yararlı olduğu veri kümeleri var.
- Bazı veri kümelerinde tüm eğitim örnekleri yerine daha az örnekle daha yüksek test başarılarına erişilebiliyor.

> **Ek bilgi (derste anlatılmadı):** Tahmin varyasyonu en yüksek örnekleri seçme stratejisi literatürde "belirsizlik örneklemesi" (uncertainty sampling), topluluk üyelerinin uyuşmazlığına bakan sürüm ise "komite ile sorgulama" (query by committee) diye bilinir. Slayttaki ek kaynak, insan döngüde makine öğrenmesi üzerine bir kitaptır.

## 3. Yarı Eğiticili Öğrenme

### 3.1 Fikir

Yarı eğiticili öğrenme (semi-supervised learning), modelin oluşturulmasında etiketli verilerin yanında etiketsiz verilerin de kullanıldığı problemlerdir. Aktif öğrenmeden farkı şudur: aktif öğrenmede amaç etiketli örnek sayısını azaltmaktır. Burada ise etiketli ve etiketsiz örnekler vardır ama artık etiketletme imkanı yoktur; örneğin bütçe bitmiştir. Soru, yalnız etiketli verilerle mi devam etmeli, yoksa etiketsiz verileri de kullanarak daha iyi bir sonuç elde edilebilir mi sorusudur.

Hoca bunu iki boyutlu bir uzayla anlattı. Elde iki etiketli örnek varsa ikisinin arasından bir karar sınırı çizilir. Ama etiketsiz gri örnekler de görülebilseydi, insan olarak muhtemelen sınırı farklı çizerdik; çünkü bu örneklerin kendi aralarında öbekler oluşturduğu ve birbirleriyle ilgili oldukları görülür. Etiketleri bilinmese de bütün örnekleri kullanmak daha iyi olabilir.

Yöntem: elimizdeki etiketli verilerle etiketsizlerin etiketleri tahmin edilir; tahmin edilenlerle orijinaller birlikte kullanılarak yeni bir model kurulur. Eğitim kümesinde hem orijinal etiketli hem tahmini etiketli örnekler bulunur. Tahmini etiketlerin işe yarayıp yaramadığının analizi bu konunun özüdür.

### 3.2 Tek adımda ve iteratif tahmin

Tek adımda yapılırsa: etiketli verilerle doğrusal bir model kurulur, sınırın bir yanındakilerin hepsine "beyaz", öbür yanındakilerin hepsine "siyah" denir. Bu verilerle yeniden eğitildiğinde büyük olasılıkla yine aynı sınır elde edilir; doğrusal bir modelin kararını böyle değiştirmek güçtür.

İteratif yaklaşımda yakınlık hesaba katılır. Önce etiketli örneklere yakın olan etiketsiz örneklerin etiketleri tahmin edilir; örneğin beyaz örneğe yakın iki örnek beyaz, siyah örneğe yakın olanlar siyah olur. Sonra bunlara yakın olanlar etiketlenir. Bölge tek seferde bembeyaz ya da simsiyah yapılamaz; ancak adım adım ilerleyerek bir öbeğin tamamının beyaz, diğerinin siyah olduğu tahmin edilebilir.

### 3.3 Deneyler ve bulgular

Derste regresyon için nasıl yapılacağı, tek adımla iteratif yöntemin nasıl farklılaştığı gibi deneylerin küçük veri kümelerindeki sonuçları ve kodları dersin sayfasında olduğu belirtildi. Grafiklerde üç durum karşılaştırıldı: yalnız etiketli verilerle eğitim (supervised), tek adımda tahmin edip ekleme (batch semi-supervised) ve adım adım ekleme (iteratif semi-supervised). Bazı veri kümelerinde iteratif yöntem belirgin bir iyileşme sağladı.

Slayttaki bulgular (ekrandan, 00:45:00):

- Tahmini etiketleri hiç kullanmamanın da, tek seferde tahmin etmenin de, iteratif tahminin de diğerlerinde iyi olduğu sonuçlar var.
- İteratif tahminde nerede durulacağı etken.

Yani her veri kümesinde işe yarayan bir yaklaşım yoktur, ama bazı veri kümelerinde işe yaradığı görülür.

## 4. Öğrenme Transferi

Öğrenme transferi (transfer learning), bir problemi çözdükten sonra benzer bir başka problemi sıfırdan çözmek yerine önceki verileri, modelleri ve parametreleri kullanmaktır. Amaç yeni problemi sıfırdan çözmeye göre daha az maliyetli ve daha iyi bir çözüm bulmaktır. Transfer edilebilecekler: veriler, tüm model, görüntüler için CNN filtreleri, metinler için kelime vektörleri.

Günümüzde tipik yapı şudur: önceden eğitilmiş (pretrained) modeller oluşturulur. Dil işlemede BERT, RoBERTa ya da GPT gibi, otoregresif ya da maskeli dil modeli (masked language model) amacıyla eğitilmiş modeller vardır. Bu modellerde temsil öğrenilir; çok büyük bir derlem kullanılarak iyi temsil yapılması sağlanır. Eğitilirken elbette kendi görevleri vardır, ama kullanıcının nihayetinde kullanacağı görevle eğitilmezler. Kullanıcının probleminde çok fazla veri olmasa bile bu modellerin temsilleri kullanılarak ya da ince ayar (fine-tuning) yapılarak başarılı sonuçlar elde edilebilir. Çok fazla etiketli veri varsa sıfırdan eğitim yapılabilir; yoksa bu yaklaşım genel olarak başarılı bir stratejidir.

## 5. Çok Görevli Eğitim

### 5.1 Transferden farkı

Çok görevli eğitim (multi-task learning), aynı anda birden fazla şey öğrenmeye çalışmaktır. Transfer öğrenmede bir kaynak görev (source task, ör. önceden eğitimin görevi) ve sonra ince ayar yapılan hedef görev vardır; kaynak görev hedefle çok ilişkili olmayabilir. Çok görevli eğitimde ise en az iki görev aynı yapı içinde modellenir. Görevlerin birbiriyle ilişkili olması beklenir; tamamen ilgisiz görevler (ör. hem satranç hem dama oynayan tek bir sistem) mantıklı ve kolay değildir.

### 5.2 Görüntüde örnek

Slayttaki mimaride (ekrandan, 00:50:00) bir girdi görüntüsü ortak bir kodlayıcıdan (encoder) geçer, sonra üç ayrı kod çözücüye (decoder) gider:

- Anlamsal kod çözücü (semantic decoder): görüntüde insan, gökyüzü, bina gibi bölgeleri bulan anlamsal bölütleme.
- Örnek kod çözücü (instance decoder): bölütlerin içindeki tek tek nesneleri ayrı parçalar olarak bulma.
- Derinlik kod çözücü (depth decoder): görüntüdeki şeylerin kameraya ne kadar uzak olduğunu gösteren derinlik görüntüsünü çıkarma.

Her görevin belirsizliğiyle (semantic, instance, depth task uncertainty) ağırlıklanan kayıplar toplanarak çok görevli kayıp (multi-task loss) elde edilir. Bu üç görevin her biri için ayrı sistem eğitilebilir; ama üçünü birleştiren tek bir sistem daha başarılı olabilir. Nedeni, paylaşılan ağırlık (shared weight) yapısı sayesinde bir görevde öğrenilen bilginin diğerine katkı vermesidir. Bu görevlerin beklenen çıktıları birbiriyle çok ilişkilidir (korelasyonludur).

### 5.3 NLP'de örnek

NLP Decathlon gibi çalışmalarda soru cevaplama, makine çevirisi, varlık ismi tanıma (NER), duygu analizi gibi farklı görevler için ayrı modeller eğitmek yerine hepsi tek bir girdi formatına çevrilip tek bir modelde eğitilir. Amaç yine görevlerin birbirinden faydalanmasıdır. Bazı görevler için çok, bazıları için az örnek vardır. Yeterince örneği olan bir görevin böyle bir modelde daha iyi hale gelip gelmeyeceğini söylemek zordur; ama az örneği olan bir görevi bu yapının içinde eğitmek, tek başına eğitmeye göre daha başarılı olabilir.

### 5.4 Deney: ilgisiz veri kümelerini tek ağa sıkıştırmak

Slayttaki deney (ekrandan, 00:55:00): 2 boyutlu, 2 sınıflı 5 veri kümesi için 10 gizli nöronlu YSA, eşit eğitim süresi, 3 deneme. "single" her veri kümesi için ayrı ağ, "multi" beş veri kümesinin örneklerinin hepsinin birden verildiği tek ağ demektir; "tr_acc" eğitim, "acc" test doğruluğudur. Tek ağın hangi görev için cevap üreteceğini bilmesi için görev (veri kümesi) kimliği ek bir girdi olarak kodlanır; yani iki boyutlu girdinin yanında beş görevi kodlayan bir girdi daha vardır.

| Deneme | Ölçüt | Küme 1 | Küme 2 | Küme 3 | Küme 4 | Küme 5 |
|---|---|---|---|---|---|---|
| 1 | single_tr_acc | 1.0000 | 0.5875 | 0.8462 | 0.9714 | 0.7663 |
| 1 | single_acc | 0.9067 | 0.5017 | 0.6923 | 0.9771 | 0.7554 |
| 1 | multi_tr_acc | 0.9333 | 0.5611 | 0.7483 | 0.9657 | 0.7609 |
| 1 | multi_acc | 0.8667 | 0.4785 | 0.7343 | 0.9656 | 0.7935 |
| 2 | single_tr_acc | 1.0000 | 0.5479 | 0.8671 | 0.9771 | 0.7989 |
| 2 | single_acc | 0.9467 | 0.5050 | 0.7063 | 0.9656 | 0.7228 |
| 2 | multi_tr_acc | 0.8133 | 0.5446 | 0.7692 | 0.9600 | 0.7935 |
| 2 | multi_acc | 0.7200 | 0.4983 | 0.7413 | 0.9656 | 0.7446 |
| 3 | single_tr_acc | 0.9733 | 0.5380 | 0.8112 | 0.9686 | 0.7935 |
| 3 | single_acc | 0.9200 | 0.4521 | 0.6783 | 0.9656 | 0.7772 |
| 3 | multi_tr_acc | 0.9600 | 0.4785 | 0.7692 | 0.9571 | 0.7446 |
| 3 | multi_acc | 0.9600 | 0.4884 | 0.7203 | 0.9570 | 0.7772 |

Hoca ilk denemeden şu örnekleri okudu: birinci veri kümesinde test başarısı tek başına yaklaşık %90 iken ortak ağda %86'ya düşmüş; ikinci kümede yaklaşık %50'den %47'ye inmiş. Bu veri kümeleri UCI kökenlidir ve birbiriyle hiçbir ilgisi yoktur; buna rağmen büyük bir kayıp yoktur. Bazı kümelerde artış da olmuştur (ör. birinci denemede üçüncü küme 0.6923'ten 0.7343'e, beşinci küme 0.7554'ten 0.7935'e). Yani tek bir yapay sinir ağı beş veri kümesi için cevap üretebilmekte, bir miktar düşüşle birlikte hiç de fena olmayan sonuçlar vermektedir.

> **Ders sonrası not:** Tablodaki değerlerle yapılan python kontrolüne göre beş kümenin ortalama test doğruluğu üç denemede ayrı ağlar için 0.7666, 0.7693 ve 0.7586, ortak ağ için 0.7677, 0.7340 ve 0.7806'dır. Yani ortalamada belirgin bir kayıp yoktur; en büyük düşüş ikinci denemede birinci kümededir (0.9467'den 0.7200'e).

Hocanın bıraktığı açık araştırma soruları: Bir ağa kaç problem sığdırılabilir? Beş yerine çok daha fazla görev sıkıştırılabilir mi? Ağın karmaşıklığını artırmakla öğrenebildiği veri kümesi sayısı arasında nasıl bir ilişki vardır?

## 6. Hiperparametre Optimizasyonu

### 6.1 Süreç

Her algoritmanın hiperparametreleri vardır ve her veri kümesinde farklı hiperparametreler daha iyi sonuç verebilir; bu yüzden her veri kümesi için optimizasyon gerekir. Hoca bunu "dertli bir süreç" diye niteledi. Temel süreç şöyledir:

- Bütün veri kümesi eğitim ve teste bölünür.
- Eğitim kümesi de eğitim ve doğrulama (validasyon) kümesi olarak ikiye ayrılır.
- Eğitim ve doğrulama kümeleri kullanılarak hiperparametrelerin en iyi değerleri bulunur.
- Eğitim ve doğrulama yeniden birleştirilip asıl eğitim kümesi oluşturulur; model bulunan hiperparametrelerle bu kümede eğitilir.
- Model test kümesinde test edilir.

### 6.2 Izgara (grid) arama ve maliyeti

Optimize edilecek hiperparametre sayısı ve her biri için denenecek değer sayısı büyükse süreç sorunlu hale gelir. Slayttaki örnek (ekrandan, 01:15:00): A, B ve C hiperparametreleri 0'dan 1'e 0.1 adımla taranıyor (0:0.1:1). Hocanın hesabına göre her biri yaklaşık 10 değer aldığından tam arama (full search) $10 \times 10 \times 10 = 10^3 = 1000$ deneme demektir. Yalnız 3 hiperparametre için bile her eğitim birkaç saat sürüyorsa bu teorik olarak mümkün, pratikte mümkün değildir. İki hiperparametrede bu bir ızgara, üçte bir küp oluşturur; ızgara aramada bütün noktalar denenir.

> **Ders sonrası not:** "0:0.1:1" gösterimi 0, 0.1, ..., 1 olmak üzere 11 değer verir; bu durumda tam arama tam olarak $11^3 = 1331$ denemedir (python ile kontrol edildi). Hoca yuvarlak olarak her hiperparametreye 10 değer saydı.

Maliyeti azaltmanın yolları:

- Her hiperparametre için denenen değer sayısını azaltmak (ör. 0.1 yerine 0.2 ya da 0.3 adımla artırmak), yani tabanı küçültmek.
- Üssü küçültmek: daha önce iyi bir değeri bilinen bir hiperparametreyi (ör. 0.2) sabitleyip yalnız diğerlerini optimize etmek; böylece 3 hiperparametre 2'ye iner.
- Hiperparametreleri teker teker optimize etmek. Önce B = 0.5 ve C = 0.5 sabitken A aranır; en iyi değer 0.7 çıksın. Sonra A = 0.7 ve C = 0.5 sabitken B aranır; 0.3 çıksın. Son olarak A = 0.7 ve B = 0.3 sabitken C aranır; 0.6 çıksın. Böylece denemeler çarpım yerine toplam olur: $10^3$ yerine $10 + 10 + 10 = 30$ deneme.

Son yaklaşım oldukça naiftir: denenen 30 noktanın dışında denenmeyen çok büyük bir alan kalır ve belki orada çok daha iyi bir bölge vardır. Yine de tam arama pratikte mümkün olmadığından bu tür yollarla yeterince iyi sonuçlar elde edilir.

### 6.3 Rastgele arama

Sistematik arama yerine olası $10^3$ kombinasyon içinden rastgele, örneğin 100 tanesi seçilip denenir ve en iyisi kullanılır. Hocaya göre bunun ızgara aramadan büyük bir farkı yoktur; fark denenen sayıyla ilgilidir.

### 6.4 Bayes optimizasyonu

Slayttaki listeye göre (ekrandan, 01:20:00) hiperparametre uzayında deneme yapılacak noktalar ızgara arama, rastgele arama ya da Bayes optimizasyonu (Bayesian optimization) ile seçilebilir. Bayes optimizasyonu eldeki deneme sonuçlarına göre en fazla iyileşme sağlanabilecek değeri tahmin eder.

Hoca tek bir hiperparametre üzerinden anlattı. Slayttaki grafikte x ekseni hiperparametre değeri, y ekseni modelin başarısıdır. Üç değer denenmiş ve performansları görülmüştür. Izgarada belli aralıklarla deneme yapılırdı. Bayes optimizasyonunda ise eldeki noktalardan bir tahmin (bir tür interpolasyon) yapılır: eğri muhtemelen bir yere kadar yükselip sonra iniyordur. Bir sonraki deneme, en fazla iyileşmeyi sağlayacağı tahmin edilen değerde (grafikte kırmızı nokta) yapılır. Sonuç tahmin edildiği gibi çıkmazsa (ör. daha düşük çıkarsa) eğri tahmini güncellenir ve bir sonraki deneme yeni tahmine göre başka bir noktada yapılır. Bu, süreci iyileştiren ve hızlandıran bir yaklaşımdır.

> **Ek bilgi (derste anlatılmadı):** Bayes optimizasyonunda eldeki noktalardan kurulan tahmin genellikle bir Gauss süreci (Gaussian process) gibi bir vekil (surrogate) modelle yapılır; bir sonraki noktayı, beklenen iyileşme (expected improvement) gibi bir edinim (acquisition) fonksiyonu seçer.

## 7. Aktif Örnekleme

Bayes optimizasyonundan esinlenen bir başka konu aktif örneklemedir (active sampling). Aktif öğrenmede var olan etiketsiz verilerden hangilerinin çıkışlarının kullanıcıdan isteneceğine karar verilir. Aktif örneklemede ise örneklerin kendileri istenir: model kullanıcıya "şu bölgeden bir örnek üret, hem kendisini hem etiketini ver" der.

Eldeki verilerle kurulan modelin tahminlerinin belli bir belirsizlik aralığı vardır ve amaç bunu azaltmaktır. Dağınıklığın en yüksek olduğu bölgeden bir örnek istenir; o örnek gelince oradaki dağınıklık azalır. Sonra belirsizliğin yüksek olduğu başka bir bölgeden örnek istenir. Tek boyutta bu bir aralıktır ("şu aralıktan bir örnek ver"); iki, üç ya da daha çok boyutta bir bölge olur.

Slayttaki örnekte farklı temel öğrenicilerin tahminleri çizilmiştir. Tahminlerin birbirinden en çok ayrıldığı, yani varyansın çok yüksek olduğu bölge, yalnız tahminlere bakarak belirlenebilir; doğruluk ya da yanlışlık değil, tahminlerin varyansı önemlidir. Kullanıcıdan o bölgeden örnek istenerek orası için daha tutarlı tahminler yapılabilir.

## 8. İnsan-Makine İşbirliği

### 8.1 Kim ne yapabilir?

İnsan-makine işbirliği (combination of human and machine intelligence) human-in-the-loop ya da weak supervision gibi adlarla da anılır. Soru, problemin çözülmesinde insanın ve makinenin nasıl işbirliği yapabileceğidir.

İnsanların yapabildikleri:

- Doğru etiket verebilirler, ama makinelere göre yavaştırlar.
- Tahminleri düzeltebilirler.
- Tahminler arasından seçim yapabilirler; örneğin 100 sınıftan en olası beşi arasından doğrusunu seçmek.
- Örnekler için ortak bir özellik ya da kural verebilirler: kedi resimlerine "kedi" demenin ötesinde "kedilerin kuyruğu vardır" demek ya da duygu analizinde "şu ifadeler geçiyorsa metin olumsuzdur" demek.

Makineler hızlıdır, çok sayıda örneği işleyebilir ama daha az doğrudur; temel olarak tahmin üretir ve model kurarlar.

### 8.2 Video etiketleme

Bir aracın videodaki yolunu tahmin etmek için her karede aracın nerede olduğu etiketlenmelidir. Saniyede yaklaşık 30 kare olduğundan bir dakikalık videoyu bile bir insana etiketletmek çok sıkıcıdır. Çözüm: insanlar belli kareleri etiketler, aradaki karelerin etiketlerini makine interpolasyonla doldurur, sonra insanlar bu etiketleri düzeltir. Çok büyük etiketleme gerektiren işlerde bu tür süreçler uygulanır.

Hoca bunu bir çizimle anlattı: insan bir karede aracın yerini, yaklaşık 20 kare sonraki bir karede yeni yerini işaretler; makine hareketin doğrusal olduğunu varsayarak aradaki karelerdeki konumları doldurur. Bunun yeterince doğru olması için kareler arası mesafenin çok fazla olmaması ve hareketin genelde doğrusal olması gerekir. Düz giden bir araç için bu iyi çalışır; ama havada uçan bir sinek çok daha dinamik ve doğrusal olmayan biçimde hareket eder, bu yüzden makinenin doldurduğu etiketler çok daha az doğru olur.

### 8.3 Çeviri ve zayıf denetim

Slayttaki örneklere göre (ekrandan, 01:25:00) günümüzde çeviri, otomatik çeviri üzerine insanların düzeltme yapmasıyla ilerler; çevirmenler sıfırdan çevirmek yerine önce otomatik çeviri araçlarını kullanır, sonra çıktıyı düzenler. Weak supervision (zayıf denetim) için Snorkel adlı yazılım incelenmek üzere önerildi.

> **Ek bilgi (derste anlatılmadı):** Snorkel'de kullanıcı tek tek örnek etiketlemek yerine "etiketleme fonksiyonları" (kurallar, sezgisel yöntemler) yazar; çelişebilen bu gürültülü kuralların çıktıları bir modelle birleştirilerek büyük olasılıkla eğitim için olasılıksal etiketler üretilir. Bu, 8.1'deki "insanın kural vermesi" fikrinin uygulamasıdır.

## 9. Az Sayıda Örnekle Eğitim

### 9.1 Yoğun ve seyrek örnekleme

Slaytta Keras'ın ilk sürümünü yazan araştırmacının bir alıntısı vardır (ekrandan, 01:30:00): "Any problem can be treated as a pattern recognition problem if your training data covers a sufficiently dense sampling of the problem space. What's interesting is what happens when your training data is a sparse sampling of the space -- to extrapolate, you will need intelligence."

Hocanın yorumu: elde çok fazla veri varsa problem bir örüntü eşleştirme (pattern matching) problemine dönüşür ve bunu çözmek çok fazla zeka gerektirmez. Asıl zeka gerektiren, veri azken öğrenebilmek ve tahmin edebilmektir. Günümüzün algoritmaları bu konuda oldukça başarısızdır; çok fazla örneğe kolayca erişilebildiği için onlarla çözüm bulunabilmektedir.

### 9.2 One-shot ve zero-shot

Tek çekimli öğrenmede (one-shot learning) eğitim kümesinde her sınıf için tek bir örnek vardır. Bununla öğrenmek, bir sınıfın çok sayıda örneğini kullanarak öğrenmekten doğal olarak çok daha zordur. Amaç tek örnekle ne kadar öğrenilebildiğini anlamaktır.

Sıfır çekimli öğrenmeyi (zero-shot learning) hoca makine çevirisiyle anlattı (ekrandan, 01:35:00). A dilinden B diline ve B dilinden C diline paralel derlem (paralel korpus; bir cümlenin iki dildeki karşılıkları) vardır ama A'dan C'ye yoktur. Örneğin İngilizce-Türkçe ve Türkçe-Fransızca derlem var, İngilizce-Fransızca yok.

Her dil ikilisi için ayrı model eğitmek gerekseydi 100 dilden 100 dile çeviri için yaklaşık 100 × 100 = 10.000 ağ eğitmek gerekirdi; ayrıca paralel derlemi olmayan A→C ikilisi hiç eğitilemezdi. Google'ın sinirsel makine çevirisi bunun yerine bütün dil ikilileri için tek bir ağ kullanır. Ağa kaynak dildeki cümle ve hedef dil verilir (ör. Japonca bir cümle ve "Korece'ye çevir"). Slayttaki maddeler: her olası dil ikilisi için ayrı model yerine tek model; A→B, B→C var, A→C yok; girişler ortak bir katmana gelir; çıkışlar ortak katmandan üretilir.

Slayttaki görselleştirmede aynı anlamlı, farklı kaynak dillerdeki cümlelerin temsilleri uzayda yakın yerlere düşer. Bu çok önemlidir: dilden bağımsız böyle bir ortak temsil sağlandığında A→B ve B→C'den öğrenilen bilgi tek ağ içinde aktarılabilir ve A→C çevirisi, onun için hiç paralel veri olmadan yapılabilir hale gelir.

## 10. Veri Zenginleştirme

### 10.1 Görüntüler

Veri zenginleştirme (data augmentation), yeni eğitim verileri üretmektir. Görüntüler için birçok morfolojik işlem uygulanabilir. ImageNet yarışmasından beri popüler olanlar: rastgele kırpma (resmin tamamı yerine içinden küçük parçalar almak), ayna yansıması, renk bilgisini değiştirme, dokuyu değiştirme, kenarları bulup vermek gibi dönüşümler.

Bunun iki yararı vardır. Birincisi, test kümesinde aynı nesnenin farklı renkte, biraz dönmüş ya da kısmen görünen bir hali geldiğinde tanınabilir. İkincisi daha önemlidir: aynı eğitim kümesi sürekli verildiğinde model bir noktaya "çöker", aşırı öğrenme (overfit) olur. Dönüşümler eğitimden önce hazırlanıp verilmez, eğitim sırasında (online) rastgele seçilip uygulanır. Aynı resim bir sonraki gelişinde başka bir yerinden kırpılır, ya da renk dönüşümü veya kenar bulma uygulanır. Böylece ağ aynı eğitim örneğini hiçbir zaman iki kez görmez ve ne kadar uzun eğitilirse eğitilsin yalnız eğitim örnekleri için iyi, diğerleri için kötü olacak bir duruma gelmez.

> **Hocanın vurgusu:** Bu nokta ileriki çalışmalar için akılda tutulmalıdır. ImageNet yarışmasında derin öğrenmenin başarısının en önemli etkenlerinden biri de veri zenginleştirmedir; temel amaç modele sürekli aynı örnekleri vermemek, böylece bir yere çökmesini engellemektir.

Üretken çekişmeli ağlarla (GAN) üretilmiş yapay yüz görüntüleri de gösterildi; hoca bunların 2018 yılına ait olduğunu, bugün çok daha iyilerinin üretilebildiğini söyledi.

### 10.2 Metinler

Metinlerde zenginleştirme için hoca iki tür parafraz örneği verdi. Birincisi bir deyimli cümleyi aynı anlamdaki düz bir cümleye çevirmek, ikincisi bir cümleyi farklı kelimelerle yeniden söylemektir. Böyle güçlü parafrazları otomatik yapmak kolay değildir; eş anlamlı kelime değişimleri ise yapılabilir.

Kolay bir yol geri çeviridir (back translation). Orijinal Türkçe örnek makine çevirisiyle başka bir dile (ör. Fransızca ya da İngilizce) çevrilir, sonra yeniden Türkçeye çevrilir. Baştaki ve sondaki cümle birebir aynı olmaz. Derste verilen örnekte "sinema sonunda kırmızı ayakkabılı bir kadın gördüğümü" gibi bir cümle, geri çeviriden sonra küçük bir ifade farkıyla dönmüştür. Bu, hafif bir parafrazdır ve yaygın kullanılan bir yaklaşımdır.

### 10.3 Genel amaçlı veriler

UCI tipi genel veriler için uzayda yeni noktalar üretilebilir: aynı sınıftan iki örneğin (ör. $x_1$ ile $x_3$) arasından, ortalarına yakın bir yerden yeni bir örnek üretilir. Slayttaki şekil SMOTE'u gösterir (ekrandan, 01:40:00): çoğunluk sınıfı örnekleri kareler, azınlık sınıfı örnekleri siyah noktalar, sentetik örnekler kırmızı noktalardır; sentetik örnekler bir azınlık örneğini komşu azınlık örneklerine bağlayan doğru parçaları üzerindedir.

Aynı slayttaki SMOTE-IPF açıklaması:

- SMOTE özellikle karar sınırına yakın yerlerde yapay örnek ürettiğinde sert sınıf geçişlerini zorlar; bunu önlemek için SMOTE-IPF geliştirilmiştir.
- Önce SMOTE ile örnekler üretilir; sonra hem orijinal hem yeni üretilmiş örneklerden bazıları elenir.
- Elemede veri kümesi k adet eşit parçaya bölünür, her parçayla bir model eğitilir, tüm modeller tüm veri kümesi üzerinde tahmin yürütür; her veri için k adet tahmin üretilir.
- Tahminlerin tutarsız olduğu örnekler veri kümesinden çıkarılır. Bu elemeyle karar sınırlarının daha yumuşak modellenebilir hale gelmesi amaçlanır.

Metin verilerinde de aynı fikir uygulanabilir: metinlerin BERT temsilleri alınır ve iki boyutlu olması gerekmeyen bu uzayda (BERT için 768 boyut) aynı sınıftan iki metnin temsillerinin ortasından yeni bir örnek üretilir.

## 11. Makine Öğrenmesi Algoritmalarını Kandırma

Kararlar makinelere bırakıldığı anda onları kandırma çalışmaları da başlar; istenmeyen e-postalarda (spam) ve SMS'lerde bu hâlâ yaşanmaktadır.

Derin öğrenme mimarilerinin başarısından sonra şu görüldü: Inception V3 ağı bir papağan resmine doğru biçimde "papağan" der. Bu resme özel hazırlanmış bir gürültü eklenir (slayttaki gürültü görünsün diye abartılmıştır; gerçekte çok daha hafiftir). İnsan açısından ortaya çıkan resimde hiçbir değişiklik yoktur, hâlâ papağan görülür; ama Inception bu resme %90 olasılıkla "kitaplık" der. Bu özel hazırlanmış bir gürültüdür ve modellerin çok kötü bir özelliğini gösterir.

Bir başka örnekte gösterilerde kameralar insanların yüzlerini otomatik olarak kaydederken, insanlar kameraları kandıran özel desenler içeren tişörtler giymiş; makine bu tişörtü giyen kişiyi insan olarak algılamamıştır. Benzer saldırılar dilde de yapılabilir: olumlu bir cümledeki birkaç kelimeyi yine olumlu kelimelerle, her değişikliğin etkisini kontrol ederek değiştirmek, cümlenin olumsuz sınıflandırılmasını sağlayabilir. Tek piksel değişimiyle yapılan kandırma çalışmaları da vardır.

> **Hocanın vurgusu:** Makinelerin kandırılabiliyor olması önemlidir. İnsanlar da kandırılabilir, ama kararları makinelere bırakacaksak bu tür saldırılara karşı uyanık olmak gerekir; çünkü insanlar istediklerinde makineleri kandırmayı başarabilmektedir. Bu risk, kişinin anonim kalabildiği ortamlarda, her şeyin kayıt altında olduğu ortamlara göre daha büyüktür.

Sunumun kalan slaytları (planlı öğrenme, örneklerin zorlukları, kolaydan zora öğrenme, hayat boyu öğrenme gibi) derste anlatılmadı; hoca merak edenlerin okumasını önerdi. Ayrıca ders notlarında henüz yer almayan ama araştırılması önerilen üç başlık gösterildi (ekrandan, 01:45:00): self-supervised learning, contrastive learning, self-training.

## 12. Proje İlerleme Görüşmelerinden Teknik Geri Bildirimler

Bu bölümde öğrencilerin sunduğu ara sonuçlar ve hocanın yorumları, sunanların kimliği verilmeden aktarılmıştır.

### 12.1 Önceden eğitilmiş temsillerle topluluk

Bir projede görüntüler için Inception V3 (299 × 299 girdi boyutu) ve metinler için BERT önceden eğitilmiş modelleri kullanılıyor; bu modellerin çıktıları random forest ve boosting algoritmalarına girdi olarak veriliyor ve sınıflandırma sonucu bu topluluklardan alınıyor. Adam optimizasyonu ve $10^{-4}$ öğrenme oranı seçilmişti. Bir görüntü veri kümesinde Inception çıktısıyla RF yaklaşık %89.13, boosting yaklaşık %91.3 doğruluk verdi; metin veri kümelerinde (havayolu duygu analizi, SMS spam tespiti) de RF ve boosting sonuçları gösterildi.

Hocanın yorumları:

- Eğitim kaybı düşerken doğrulama kaybı çok fazla düşmüyorsa model iyi öğrenmiyor, aşırı öğreniyor demektir; bunun çözülmesi gerekir (öğrenci düzenlileştirme ve erken durdurmayı planlıyordu).
- Yedi sınıflı bir veri kümesi iki "süper sınıfa" (normal ve anormal) indirgenmişse bu raporda açıkça yazılmalı ve iki sınıfın oranları verilmelidir. Yaklaşık 240 normal ve 600 anormal örnek varken %90 doğruluğun anlamlı olup olmadığı ancak bu oranla değerlendirilebilir.
- Improved Space yönteminde "özellik uzayını genişletmek" fikri temsillere de uygulanır: BERT temsili 768 boyutlu, Inception temsili örneğin yaklaşık 2000 boyutlu bir vektördür ve her boyut bir özelliktir. Iris veri kümesinde 4 özellik varsa burada 768 özellik vardır; tek fark budur.

### 12.2 Parafrazla yapay metin örneği üretimi

Proje tanımı: yapay veri üretimini parafraz yoluyla yapmak; parafraz için T5 ve Pegasus mimarilerini kullanmak; yapay örneklerin eğitime verilme sırasının (önce, arada, sonda ya da karışık verilmesinin) etkilerini beş metin veri kümesi üzerinde karşılaştırmak. Hoca, bu projede SMOTE gibi sayısal örnek üretim yöntemlerinin değil, parafraz tabanlı üretimin incelendiğini vurguladı.

Diğer bir sunumda yaklaşık 40.000 kayıtlı bir haber kategorisi veri kümesi ve 3 evrişim katmanı ile 1 tam bağlantılı katmandan oluşan bir CNN kullanıldı. T5 ve Pegasus sıfırdan eğitilmedi; parafraz için ince ayar yapılmış hazır modeller alındı. Modellerin büyüklüğü (yaklaşık 230 MB ve 2 GB üstü) örnek üretim süresini ciddi şekilde artırdığından denemeler ilk 200 kayıt üzerinde yapıldı. Veri 2, 5 ve 10 katına çıkarılmıştı.

Hocanın önerileri:

- Artırma oranları: 10 kat çok fazladır ve veri kümesi gereksiz büyür; T5'ten bir örnek için 10 parafraz istemeye gerek yoktur. Bunun yerine 0.25, 0.5, 1 ve 2 oranları kullanılmalıdır: 1000 örnekten 250'si parafraz edilirse 1250, 500'ü edilirse 1500, hepsi bir kez edilirse 2000, hepsi ikişer kez edilirse 3000 örnek olur. Yarım kat gibi oranlarda parafraz edilecek örnekler rastgele seçilir.
- Gerçek olamayacak kadar iyi sonuçlar: Sunumdaki grafikte (ekrandan, 02:35:00) orijinal 200 kayıtla eğitilen modelin test doğruluğu yaklaşık 0.1-0.15 civarında kalırken, artırılmış verilerle test doğruluğu yaklaşık 0.7'ye çıkıyordu; eğitim doğrulukları ise 1.0'a yaklaşıyordu. Hoca bunun mantıklı olmadığını söyledi: artırma ile 3-5 puanlık bir iyileşme beklenir, %10'dan %70'e çıkış beklenmez. Büyük olasılıkla eğitim ve test birbirine karışmıştır, testin içine eğitimden bir şeyler kaçmıştır. Nitekim test kümesi de aynı 200 kaydın içinden alınıyordu.
- Test kümesi: büyük veri kümelerinde eğitim kümesi örneğin 1000 kayda indirilebilir; ama test kümesi küçültülmemeli, orijinal test kümesi olduğu gibi kullanılmalıdır. Test zaman alan bir işlem değildir. Örneğin 40.000 eğitim ve 10.000 test örneği varsa eğitim 1000'e indirilir, test 10.000 olarak kalır. Küçük eğitim parçaları yalnız orijinal eğitim kümesinden alınır.
- Adil karşılaştırma: artırılmış küçük kümenin sonucu, veri kümesinin tamamıyla eğitilen modelle değil, aynı küçük orijinal kümeyle karşılaştırılmalıdır.
- Kavram karışıklığı: deneme için seçilen tek veri kümesine "test veri kümesi" denmemelidir, çünkü bu eğitim-test ayrımındaki "test" ile karışır.
- Veri kümesi seçimi: 10 sınıflı, 5 sınıflı ve 2 sınıflı veri kümeleri seçilmeli; iki sınıflılarda hem dengeli hem dengesiz olanlar bulunmalıdır.

### 12.3 Karar ağaçlarının hata-parametre yüzeyleri

Proje tanımı: karar ve regresyon ağaçlarında eşik değerleri değiştiğinde başarının nasıl değiştiğini görmek; beş farklı yapay veri kümesi üretmek; tüm olası değerler için eğitim ve test başarılarının değişimini bulup bu yüzeyleri iki boyutta görselleştirmek.

Hocanın açıklamaları:

- Yapay veri kümesi iki bölgeyle çözülecek kadar basit olmamalı (kütüphane tek bir çizgiyle %100 başarıya ulaşıyordu), ama aşırı karmaşık da olmamalıdır: 6-7 bölmeye ihtiyaç duyan, yaklaşık 10 bölgeyi aşmayan bir veri kümesi yeterlidir. Sınıf sayısı 2, boyut sayısı 2 kalmalıdır.
- Ağaç yapısı sabittir: ekranda gösterilen, kökten itibaren 1, 2, 4, 8 düğümlü ikili ağaç yapısı yeterlidir (ekrandan, 02:10:00). Bütün ağaçlar bu yapıda olur; değişen, düğümlere gelen özellikler ve eşik değerleridir.
- Her düğüm için farklı özellik ve eşik değerleri kullanılarak bütün olası ağaçlar üretilmelidir. Her biri bir ağaçtır ve her biri için başarı hesaplanır.
- Ağacı kütüphaneyle kurup içindeki değerleri değiştirmek ile if-else yapılarıyla sıfırdan yazmak aynı sonuca götürür; ikisi de olur.
- "Yüzey", hiperparametre (ağaç parametreleri) ile başarı arasındaki yüzeydir. Tek parametre olsaydı parametre değiştikçe performans bir eğri çizerdi; burada çok parametre olduğundan eğitim başarısı ve test başarısı için iki yüzey oluşur. Bu yüksek boyutlu yüzey örneğin t-SNE ile iki boyuta indirilip noktalar başarılarına göre renklendirilebilir.

Öğrencinin ön denemesinde ağacın bir eşik değeri 0.1 adımla değiştirilmiş, eşik 0.6 civarındayken en iyi skor elde edilmiş, diğer değerlerde başarı düşmüştü.

### 12.4 Online ağaçlarla topluluk

Projede Python ve scikit-multiflow kütüphanesi kullanılarak temel öğrenici olarak Hoeffding ağacı alındı ve sınıflandırma problemleri üzerinde çalışıldı (ekrandan, 02:15:00). Örnekler belirli bir yığın (batch) boyutuyla verilip ağaç kuralları güncelleniyordu. 10 temel öğrenicili bir topluluk için her ağaca aynı veri kümesi farklı sıralarla (karıştırılarak) verilmişti. Sonuçlar random forest, random subspace, bagging, gradient boosting ve tek karar ağacıyla 36 UCI veri kümesinde karşılaştırıldı. Öğrencinin sözlü aktarımına göre en başarılı sonucu üretme sayısı karar ağacında 6, online ağaç topluluğunda 8, random forest'ta 16, bagging'de 11, boosting'de 9, random subspace'te 8 idi.

Raporda gösterilen ortalama başarı sırası tablosu (ekrandan, 02:20:00):

| Algoritma | Ortalama başarı sırası |
|---|---|
| Random Forest | 73 |
| Bagging | 90 |
| Random Subspace | 100 |
| Boosting | 101 |
| Online Tree Based Ensemble | 132 |
| Decision Tree | 135 |

<!-- BELİRSİZ: Tablodaki değerler 36 veri kümesi için ortalama sıra olamayacak kadar büyüktür; büyük olasılıkla sıraların toplamı ya da başka bir ölçektir. Küçük değer daha iyi başarıyı gösteriyor. -->

Hocanın yorumu: Hoeffding ağacı algoritması farklı ağaçlar üretmek için değil, örnekler farklı sırada gelse de aynı ağacı üretmek için tasarlanmıştır; bunu optimize etmeye çalışır. Bu yüzden sırayı değiştirmek topluluk için gereken çeşitliliği sağlamaz. Birbirinin aynısı 10 ağaç kullanmak tek bir karar ağacı kullanmaktan farksızdır; online topluluğun tek ağaca yakın sonuç vermesi bundandır. Öneriler:

- Farklı sıralarla verildiğinde gerçekten farklı ağaçlar üretilip üretilmediği, küçük bir veri kümesinde (ör. Iris) iki ağaç çizdirilerek kontrol edilmelidir. Topluluğa sokabilmek için farkın bariz olması gerekir.
- Hazır algoritma yerine standart bir karar ağacı algoritmasını online hale getiren kendi algoritmanı yazmak çok daha mantıklıdır.
- Tabloya tek bir online karar ağacının performansı da bir satır olarak eklenmelidir (topluluktaki ağaçlardan herhangi birinin performansı).
- Klasik topluluk algoritmalarıyla karşılaştırma yeterlidir; iki metin veri kümesi üzerinde de çalışılmalıdır.

### 12.5 CNN topluluklarında self-training ile çeşitlilik

Bir projede CNN modellerinde self-training (öz eğitim) kullanılarak topluluk üretiliyordu. Yöntemin adımları:

- Eğitim ve doğrulama verisiyle bir model eğitilir; doğrulamada en iyi model seçilir.
- Bu model etiketsiz veriyi etiketler.
- Etiketsiz veri, eğitilecek temel öğrenici sayısı kadar parçaya bölünür; her parça eğitim verisiyle birleştirilip bir temel öğrenici eğitilir. Amaç, verinin farklı parçalarıyla farklı kararlar öğretmektir.

Birinci deneyde optimizasyon algoritması olarak Adam, SGD'den daha düşük hata verdi. Temel öğrenicilerin aynı noktaya çökmemesi için öğrenme oranı zamanlayıcısının önemli olduğu görüldü; cyclic learning rate ve multi-step learning rate denendi ve modellerin çeşitliliğini artırmak için cyclic learning rate tercih edildi. Label smoothing için α = 0.1, 0.2 ve 0.3 denendi: hata düştü ama kappa değeri arttı, yani kararlar birbirine yaklaştı (topluluk daha başarılı ama daha az çeşitli oldu).

<!-- BELİRSİZ: Altyazıda cyclic learning rate'in "kappa değerinde çok artış yarattığı" ve çeşitliliği artırmak için seçildiği aynı yerde söyleniyor; kappanın artması çeşitliliğin azalması demek olduğundan bu kısım büyük olasılıkla bozuk aktarılmıştır. -->

İkinci deneyde tek bir başlangıç modeli yerine farklı başlangıç noktalarından eğitilen temel öğreniciler kullanıldı; her biri etiketsiz veriyi kendisi etiketleyip kendi eğitiminde kullandı. Self-training eklenince başarı arttı. Üçüncü deneyde eğitim verisinin 10 katlamaya bölünmesi ve her temel öğrenicinin farklı eğitim-doğrulama ayrımıyla eğitilmesi, böylece daha fazla farklılaştırılması planlanıyordu.

> **Ek bilgi (derste anlatılmadı):** Kollektif öğrenmede iki sınıflandırıcının kararları arasındaki kappa istatistiği, şansa göre düzeltilmiş uyuşmayı ölçer. Kappa 1'e yaklaştıkça iki öğrenici neredeyse hep aynı kararı verir (çeşitlilik düşük), 0'a yaklaştıkça uyuşma şans düzeyindedir (çeşitlilik yüksek). Kappa-hata diyagramları bu iki ölçüyü birlikte gösterir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00): Aktif öğrenmede ilk eğitim seti (E) nasıl seçilebilir? Önemi var mı?

> **Cevap (derste verildi):** Önemi vardır. Seçilen örneklerin hepsi aynı sınıftan olursa kötü bir başlangıç olur. Sınıf bilgisi olmadığı için en makul yol rastgele seçimdir; böylece sınıf oranları büyük olasılıkla orijinal dağılıma benzer kalır. Süreç yerel bir optimizasyon olduğundan farklı başlangıçlar farklı sonuçlara götürür.

**Soru 2** (ekrandan, 00:35:00): EE'deki örneklerin sınıflandırma problemlerinde tahmin varyasyonu nasıl hesaplanır?

> **Cevap (derste verildi):** Bir topluluk kullanılıyorsa temel öğrenicilerin bir örneğe verdiği kararlara bakılır: hepsi aynı kararı veriyorsa varyasyon düşüktür (kolay örnek), farklı kararlar veriyorlarsa yüksektir (zor örnek). Topluluk yoksa tek modelin sınıf olasılıkları kullanılır: %90-%5-%5 gibi bir dağılım kolay, %33-%33-%34 gibi bir dağılım zor bir örneği gösterir.

**Soru 3** (ekrandan, 00:35:00): Tahmin varyasyonu regresyon problemlerinde nasıl ölçülebilir?

> **Cevap (derste verildi):** Kayıp fonksiyonu kullanılamaz, çünkü etiketsiz örneğin gerçek değeri bilinmez. Topluluktaki temel regresörlerin her biri bir tahmin üretir; bu tahminlerin varyansı tahmin varyasyonudur. Tahminler arasında büyük bir fark varsa örnek zor, tahminler birbirine yakınsa kolaydır.

**Soru 4** (ekrandan, 00:35:00): Tahmin varyasyonu çok (zor) mu az (kolay) mı olan örnekler seçilmeli (etiketleri istenmeli)?

> **Cevap (derste verildi):** Deneylerde önce kolay örnekleri eklemek iyileştirme sağlamadı. Önce zor örnekleri eklemenin yararlı olduğu veri kümeleri var ama hepsinde değil (ekrandan, 00:40:00).

**Soru 5** (ekrandan, 00:35:00): B ve C adımlarının tekrarı ne zaman durmalı? C adımında ne kadar örnek eklenmeli?

> **Cevap (derste verildi):** Bunlar genel bir cevabı olmayan, aktif öğrenmenin hiperparametreleri olarak ele alınması gereken sorulardır (ör. her adımda eğitim kümesinin %1'i mi eklenecek). Durma noktası, test başarısının tüm veriyle elde edilene yeterince yaklaştığı yerdir.

**Soru 6** (ekrandan, 01:15:00; derste sözlü, 01:13:38): A, B ve C hiperparametrelerinin her biri 0'dan 1'e 0.1 adımla taranırsa tam aramada kaç deneme gerekir? Hiperparametreler teker teker (diğerleri sabitken) optimize edilirse kaç deneme gerekir?

> **Cevap (derste verildi):** Hoca her hiperparametreyi 10 değerli sayarak tam arama için $10 \times 10 \times 10 = 10^3 = 1000$, teker teker optimizasyon için $10 + 10 + 10 = 30$ deneme hesapladı.

> **Ders sonrası not:** "0:0.1:1" tam olarak 11 değer içerdiğinden kesin sayılar tam arama için $11^3 = 1331$, teker teker optimizasyon için $11 \times 3 = 33$ denemedir (python ile kontrol edildi).

## Dersin Toparlaması

Dersin ilk bölümü, klasik "etiketli eğitim kümesi → model" kalıbının dışına çıkan problem türlerini tanıttı. Aktif öğrenme ve aktif örnekleme, etiketleme maliyetini düşürmek için modelin belirsiz olduğu örnekleri ya da bölgeleri seçmesine dayanır; bu seçimde topluluk üyelerinin tahmin varyansı doğal bir ölçüttür. Yarı eğiticili öğrenme etiketsiz veriye tahmini etiket vererek eğitime katar. Öğrenme transferi ve çok görevli eğitim, başka görevlerden ya da paralel görevlerden öğrenilen bilgiyi kullanır. Zero-shot çeviri bu fikrin, ortak bir temsil uzayıyla hiç görülmemiş dil ikililerine uzanan halidir. Hiperparametre optimizasyonunda tam aramanın üstel maliyeti, rastgele arama ve Bayes optimizasyonu gibi daha akıllı arama yollarını gerekli kılar. Veri zenginleştirme aşırı öğrenmeyi önler; adversarial örnekler ise modellerin insanın fark etmediği değişikliklerle kandırılabildiğini gösterir.

İkinci bölümdeki proje görüşmeleri, dönem boyunca işlenen kollektif öğrenme ilkelerinin uygulamadaki karşılığını gösterdi. Topluluk için çeşitlilik şarttır; aynı ağacı üreten öğrenicilerle topluluk kurulamaz. Deney tasarımında test kümesi eğitimden tamamen ayrı tutulmalı, karşılaştırmalar adil kurulmalı, gerçek olamayacak kadar iyi sonuçlar sızıntı açısından incelenmelidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
