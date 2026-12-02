# Ders 1 Çalışma Özeti

<!-- BELİRSİZ: Ders İngilizce anlatıldı; altyazının önemli bir kısmı Whisper tarafından anlamsız Türkçe tekrarlara dönüştürülmüş. Bu özet altyazının okunabilen İngilizce kısımlarına ve slayt karelerine dayanır. -->

## Genel Konular

- Dersin kapsamı ve kaynaklar
  - Dersin amacı veri madenciliğinin temellerini ve yöntemlerini öğretmektir: veri ön işleme, veriyi keşfetme, veri görselleştirme, sınıflandırma (Naive Bayes, karar ağaçları vb.), kümeleme ve benzerlik ölçüleri, sınıflandırma yöntemlerinin değerlendirilmesi, birliktelik kuralı madenciliği ve yapay sinir ağları.
  - Kaynak kitaplar: Han ve Kamber'in "Data Mining: Concepts and Techniques" kitabı, "Data Mining: Concepts, Models, Methods, and Algorithms" kitabı ve özellikle önerilen Tan, Steinbach ve Kumar'ın veri madenciliği kitabı.
  - Proje için Python önerildi; R, Java ya da Scala gibi diller de kullanılabilir.
- Neden veri madenciliği? Ticari bakış açısı (ekrandan, 00:20:00)
  - Çok miktarda veri toplanıyor ve depolanıyor: web verisi ve e-ticaret, mağaza ve market alışverişleri, banka ve kredi kartı işlemleri.
  - Bilgisayarlar ucuzladı ve güçlendi.
  - Rekabet baskısı güçlü: daha iyi ve kişiselleştirilmiş hizmet sunmak (örneğin müşteri ilişkileri yönetimi) avantaj sağlar.
  - Tek tek veri noktaları (örneğin bir kişinin bir sabah marketten iki kilo domates alması) karar vermek için anlamlı değildir. Milyonlarca kaydın birlikte incelenmesi stok, sipariş ve tedarik zinciri kararlarını destekler.
- Neden veri madenciliği? Bilimsel bakış açısı
  - Teleskoplar ve sensörler sürekli veri üretir. Depolanan veri miktarı üstel olarak artıyor, her yıl ikiye katlanmaktan fazla büyüyor.
  - İnsanlar bu veriyi elle inceleyemez; büyük veri (terabayt, petabayt) için hesaplama kaynakları ve bulut sağlayıcıları (Amazon Web Services, Microsoft Azure, Google App Engine) kullanılır.
- Veri madenciliği nedir? (ekrandan, 00:25:00)
  - Tanım 1: Veriden örtük, önceden bilinmeyen ve potansiyel olarak yararlı bilginin önemsiz olmayan (non-trivial) biçimde çıkarılması.
  - Tanım 2: Anlamlı örüntüler bulmak için büyük miktarda verinin otomatik ya da yarı otomatik yollarla keşfi ve analizi.
  - Bilgi keşfi süreci (slayttaki şema): Data → Selection → Target Data → Preprocessing → Preprocessed Data → Transformation → Transformed Data → Data Mining → Patterns → Interpretation/Evaluation → Knowledge.
- Veri analizi ile veri madenciliği farkı
  - Her veri analizi veri madenciliği değildir; ama veri madenciliği veri analizini içerir.
  - İstatistiksel analiz ya da SQL ile veri çekme veri analizi sayılabilir, ama veri madenciliği değildir. Veri madenciliği için akıllı yöntemler, örüntüler ya da algoritmalar uygulanmalıdır.
  - Veri madenciliği, veri bilimi ve makine öğrenmesi çoğu zaman birbirinin yerine kullanılır; süreç büyük ölçüde aynıdır ve veri güdümlüdür.
- Veri madenciliği süreci örneği: kredi verme kararı
  - Süreç bir iş ya da alan sorusuyla başlar (örneğin hangi müşteri dolandırıcılık yapıyor, bu kişi krediyi geri öder mi).
  - Elde demografik bilgiler (yaş, çalıştığı yer, gelir, medeni durum, ev ve araba sahipliği) ve mevcut müşterilerin geri ödeme geçmişi vardır.
  - Verinin tamamı gerekmez; soruya cevap verecek bir alt küme seçilir (selection). Algoritmaların kullanabilmesi için ön işleme ve dönüştürme yapılır, sonra uygun algoritma seçilir.
- Veri madenciliği olmayan işler
  - Rehberde birinin telefon numarasını ya da adresini aramak, arama motorunda bir bilgiyi (örneğin Amazon Nehri ile ilgili bir bilgiyi) sorgulamak operasyonel işlerdir, veri madenciliği değildir.
- Veri madenciliği disiplinler arası bir alandır
  - İstatistik, matematik ve bilgisayar biliminin birçok alanından yöntem alır. Yapay zekâ çatısı altında makine öğrenmesi, derin öğrenme ve istatistiksel yöntemlerle büyük ölçüde örtüşür.
- Veri madenciliği görevleri (ekrandan, 00:35:00 ve 00:40:00)
  - Tahmin yöntemleri (prediction): bazı değişkenleri kullanarak diğer değişkenlerin bilinmeyen ya da gelecekteki değerlerini tahmin eder. Gözetimli öğrenme (supervised learning) olarak da anılır.
  - Tanımlama yöntemleri (description): veriyi açıklayan, insanın yorumlayabileceği örüntüler bulur.
  - Slayttaki liste: Classification [Predictive], Clustering [Descriptive], Association Rule Discovery [Descriptive], Sequential Pattern Discovery [Descriptive], Regression [Predictive], Deviation Detection [Predictive].
- Sınıflandırma (ekrandan, 01:00:00)
  - Eğitim kümesindeki her kayıt bir öznitelik kümesi içerir; özniteliklerden biri sınıftır.
  - Sınıf özniteliği diğer özniteliklerin değerlerinin bir fonksiyonu olarak modellenir. Amaç daha önce görülmemiş kayıtlara mümkün olduğunca doğru sınıf atamaktır.
  - Modelin doğruluğu test kümesiyle ölçülür; veri genellikle eğitim ve test kümelerine ayrılır. Model yeterince doğruysa kullanılır, değilse yeni bir modelle baştan başlanır.
  - Sınıf ikili (binary) ya da çok sınıflı olabilir.
  - Uygulamalar: doğrudan pazarlama (e-posta kampanyasına tepki), kredi kartı dolandırıcılığı tespiti, müşteri kaybı (churn) tahmini (ekrandan, 01:05:00), gökyüzü görüntülerinden yıldız/galaksi ayırma ve galaksilerin oluşum evresini (erken, orta, geç) belirleme.
- Kümeleme (ekrandan, 01:10:00)
  - Öznitelikleri olan veri noktaları ve aralarında bir benzerlik ölçüsü verildiğinde, aynı kümedeki noktalar birbirine daha benzer, farklı kümelerdeki noktalar daha az benzer olacak şekilde kümeler bulunur.
  - Benzerlik ölçüleri: öznitelikler sürekliyse Öklid uzaklığı; probleme özel başka ölçüler.
  - Etiket yoktur; küme içi uzaklık en aza, kümeler arası uzaklık en çoğa indirilmeye çalışılır.
  - Uygulamalar: pazar bölümleme (müşteri segmentasyonu), doküman kümeleme (haber sitelerindeki makaleleri ekonomi, siyaset, spor gibi gruplara ayırma), benzer davranan hisse senetlerini gruplama.
- Birliktelik kuralı keşfi (ekrandan, 01:15:00)
  - Her biri bir koleksiyondan bazı öğeler içeren kayıtlar verildiğinde, bir öğenin varlığını diğer öğelerin varlığına göre tahmin eden bağımlılık kuralları üretilir.
  - Slayttaki beş işlemli market sepeti tablosundan bulunan kurallar: {Milk} → {Coke} ve {Diaper, Milk} → {Beer}.
  - Uygulamalar: raf yönetimi, envanter yönetimi; perakende dışında kredi kartı ve yatırım ürünleri gibi alanlarda da kullanılır.
- Sıralı örüntü keşfi
  - Sıralı verilerde (örneğin zaman serileri) öğelerin sırası değiştirilemez; dizi bir bütün olarak ele alınır.
  - Örnek kural biçimi: A ve B görülür, ardından C gelirse, sonra D ve E gelir. Doğal dilde bir ifadeden sonra hangi harflerin geleceği, kitap satın alma sırası ve alarm zinciri örnekleri verildi.
- Regresyon (ekrandan, 01:20:00)
  - Sürekli değerli bir değişkenin değerini, doğrusal ya da doğrusal olmayan bir bağımlılık modeli varsayarak diğer değişkenlerden tahmin etmek.
  - Örnekler: reklam harcamasına göre yeni ürünün satış miktarı, sıcaklık, nem ve hava basıncına göre rüzgâr hızı, borsa endekslerinin zaman serisi tahmini.
- Anomali (sapma) tespiti
  - Hem gözetimli hem gözetimsiz ele alınabilir. Gözetimli hâli geçmiş dolandırıcılık örnekleriyle sınıflandırmadır.
  - Gözetimsiz hâlde normal davranış modellenir ve bundan sapan kayıtlar (ağ saldırısı, beklenmedik sensör davranışı) alarm üretir.
- Karmaşık ağlar (ekrandan, 01:25:00 - 01:40:00)
  - Sosyal ağlar, protein ağları, bilgisayar ağları ve internet çizge (graph) yapısındadır; ağaç değildir, herhangi bir düğüm herhangi bir düğüme bağlanabilir.
  - Küçük dünya: Stanley Milgram'a göre ortalama altı derecelik ayrımla dünyadaki herhangi bir kişiye ulaşılabilir. Kevin Bacon örneği.
  - Ortaya çıkma (emergence): bütün, parçalarının toplamına eşit değildir; yerel kurallar küresel davranış üretir.
  - Kuvvet yasası (power law): az sayıda düğümün çok bağlantısı, çok sayıda düğümün az bağlantısı vardır.
  - Ağ motifleri: 3 düğümlü 13 olası yönlü bağlı çizge; bazı alt çizgeler diğerlerinden daha sık görülür mü?

## Hocanın Özellikle Vurguladığı Kısımlar

- Sınıflandırma ile regresyon arasındaki tek fark
  - Sınıflandırmada tahmin edilen etiketler sonlu bir kümeden gelir; regresyonda tahmin sonsuz sayıda değer alabilir (örneğin 0 ile 1 arasındaki herhangi bir sayı). Hoca bu farkı derste iki kez tekrarladı.
- Veri analizi her zaman veri madenciliği değildir
  - SQL ile veri çekmek ya da basit istatistik çıkarmak veri analizi olabilir; veri madenciliği için akıllı yöntem ve algoritma uygulanmalıdır.
- Dolandırıcılık tespitinde dengesiz veri
  - Dolandırıcılık kayıtları normal işlemlere göre çok azdır; sınıflandırma görevlerinde bu dengesizlik (imbalance) problemi dikkate alınmalıdır.
- Gözetimli yöntemlerde etiket alan bilgisinden gelir
  - Modeller alanı kendi kendine öğrenemez; bu yüzden geçmiş verideki sınıflar genellikle elle etiketlenir.
- Anomali tespiti hem gözetimli hem gözetimsiz olabilir
  - Bu yüzden doğrudan sınıflandırma sayılmaz. Slaytta "Deviation Detection [Predictive]" yazsa da hoca iki yaklaşımı da anlattı.

## Kısa Tekrar Notları

- Veri madenciliği: veriden örtük, önceden bilinmeyen, yararlı bilginin önemsiz olmayan biçimde çıkarılması.
- Bilgi keşfi süreci: seçim → ön işleme → dönüştürme → veri madenciliği → yorumlama/değerlendirme → bilgi.
- Tahmin edici görevler: sınıflandırma, regresyon, sapma tespiti. Tanımlayıcı görevler: kümeleme, birliktelik kuralları, sıralı örüntüler.
- Sınıflandırma: eğitim kümesiyle model kur, test kümesiyle doğruluğunu ölç.
- Kümeleme: küme içi uzaklık en az, kümeler arası uzaklık en çok; sürekli özniteliklerde Öklid uzaklığı.
- Birliktelik kuralları: birlikte görülen öğeler; {Diaper, Milk} → {Beer} gibi.
- Regresyon sürekli değer, sınıflandırma sonlu etiket tahmin eder.
- Dolandırıcılık verisi dengesizdir.
- Karmaşık ağlar: küçük dünya (altı derece), kuvvet yasası, ağ motifleri.

## Detaylı Açıklamalar

- **Neden veri madenciliği?** Günlük hayattaki hemen her işlem (e-ticaret sitesinde gezinmek, bankada ödeme yapmak, marketten domates almak) veri üretir. Tek bir kayıt karar vermek için pek işe yaramaz; ama milyonlarca kayıt bir araya geldiğinde, örneğin bir marketin beş gün içinde kaç domates satacağını tahmin edip tedarik zincirinde siparişini zamanında vermesini sağlayan karar destek sistemleri kurulabilir. Piyasadaki rekabet, şirketleri daha çok müşteri kazanmak ve kârı artırmak için veriden yararlanmaya zorlar. Bilimsel tarafta teleskoplar ve sensörler sürekli veri toplar; veri depolaması her yıl ikiye katlanmaktan hızlı artar ve bu ölçekteki veri ancak bulut tabanlı hesaplama kaynaklarıyla işlenebilir.
- **Süreç.** Veri madenciliği bir soruyla başlar. Bir banka, tanımadığı bir kişiye kredi verip vermemeye karar verirken bu kişinin yaşı, geliri, çalıştığı yer, medeni durumu, ev ya da araba sahipliği gibi bilgilerini ve mevcut müşterilerinin geri ödeme geçmişini kullanabilir. Eldeki tüm veri kaynakları değil, soruyla ilgili bir alt küme seçilir. Bazı veri noktaları algoritmaların (matematiksel formülasyonların) doğrudan kullanamayacağı biçimdedir; bu yüzden ön işleme ve dönüştürme gerekir. Ardından uygun algoritma seçilir, bulunan örüntüler yorumlanır ve bilgiye dönüştürülür.
- **Görev türleri.** Tahmin yöntemleri geçmişte toplanan veriyle bir modeli "gözetler" ve model geleceği tahmin eder. Tanımlayıcı yöntemler veriyi açıklayan örüntüler arar. Sınıflandırmada sonlu sayıda etiket, regresyonda sonsuz sayıda olası değer vardır. Kümelemede etiket yoktur; yalnız veri ve bir benzerlik ya da uzaklık tanımı vardır. Birliktelik kurallarında hangi öğelerin birlikte görüldüğü aranır; sıralı örüntülerde ise sıra önemlidir.
- **Birliktelik örneği (ekrandan, 01:15:00).** Slayttaki tablo:

| TID | Items |
|---|---|
| 1 | Bread, Coke, Milk |
| 2 | Beer, Bread |
| 3 | Beer, Coke, Diaper, Milk |
| 4 | Beer, Bread, Diaper, Milk |
| 5 | Coke, Diaper, Milk |

  Bu tablodan {Milk} → {Coke} ve {Diaper, Milk} → {Beer} kuralları bulunmuştur. Bu derste destek ve güven hesaplanmadı (hesap genişletilmiş notta "derste verilmedi" diye verilmiştir).
- **Karmaşık ağlar.** Sosyal ağlar, biyolojik ağlar (düzenleyici, metabolik, protein-protein etkileşim ağları), bilgisayar ağları ve internet benzer yapılar gösterir. Milyarlarca düğüme rağmen herkes birkaç adımda birbirine bağlıdır (küçük dünya). Ağlarda bağlantı dağılımı kuvvet yasasına uyar: çok az web sayfası ya da sosyal medya hesabı çok sayıda bağlantıya sahipken çok sayıda sayfa ya da hesabın az bağlantısı vardır. Veri madenciliği bu ağlarda daha etkili (influential) düğümleri ve sık görülen alt yapıları (ağ motifleri) bulmaya çalışır; örneğin hangi proteinlerin bir hastalığın tedavisinde rol oynayabileceği bu tür ilişkilerden keşfedilebilir. Hoca bu konunun derste ayrıntılı işlenmeyeceğini, yüksek lisans ve doktora düzeyi derslerde ele alındığını belirtti.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
