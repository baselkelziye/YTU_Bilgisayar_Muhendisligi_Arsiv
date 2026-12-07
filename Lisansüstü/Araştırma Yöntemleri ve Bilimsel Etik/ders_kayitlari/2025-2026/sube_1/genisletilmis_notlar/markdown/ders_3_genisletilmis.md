# Ders 3 Genişletilmiş Notu: Proje Önerisi Sunumları: Kötü Amaçlı URL Tespiti ve Çoklu Ajanla Sentetik Veri Üretimi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi
- 2. Birinci öneri: e-postalardaki kötü amaçlı URL'lerin makine öğrenmesiyle tespiti
- 3. Birinci öneri: veri seti ve ön işleme
- 4. Birinci öneri: öznitelik mühendisliği
- 5. Birinci öneri: modelleme ve optimizasyon
- 6. Birinci öneri: riskler, başarı ölçütleri ve yaygın etki
- 7. Birinci öneriye yöneltilen soru
- 8. İkinci öneri: çoklu ajan yaklaşımıyla sentetik veri üretimi
- 9. İkinci öneriye yöneltilen sorular: araştırma önerisinin iskeleti
- 10. Bağımlı ve bağımsız değişkenler üzerine geri bildirim
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin biçimi

Bu kayıt çevrimiçi bir Zoom oturumudur. Oturum, dönem boyunca hazırlanan araştırma projesi önerilerinin sunumlarına ayrılmıştır. İki öğrenci grubu, TÜBİTAK 1001 başvuru biçiminde hazırladıkları önerileri kendi slaytlarıyla sunmuş (ekrandan, 00:05:00), her sunumun ardından hoca önerinin temel bileşenlerini sorgulayan sorular sormuştur. Not, iki sunumu sunuldukları sırayla aktarır; hocanın soruları ve geri bildirimi ayrı bölümlerde verilmiştir. Sunumlar dersin konusu olan araştırma yöntemi açısından birer uygulama örneğidir: her biri bir problem, araştırma sorusu, hipotez, literatür değerlendirmesi, yöntem, risk yönetimi ve beklenen etki içerir.

## 2. Birinci öneri: e-postalardaki kötü amaçlı URL'lerin makine öğrenmesiyle tespiti

### 2.1 Problem: oltalama saldırıları

Önerinin başlığı "Yaygın makine öğrenmesi modelleri kullanılarak e-postalardaki kötü amaçlı URL tespiti"dir (ekrandan, 00:05:00). Temel amaç, e-postayla yayılan oltalama (phishing) saldırılarını makine öğrenmesiyle tespit ederek veri güvenliğini artırmaktır.

Oltalama, kullanıcıyı yanıltarak hassas bilgilerini paylaşmasına yol açan bir siber saldırı türüdür. Genellikle e-posta üzerinden yürür ve mesajın içinde bir bağlantı bulunur. Bu bağlantı kullanıcıyı gerçek bir siteye çok benzeyen bir sayfaya yönlendirir; kullanıcı orada giriş bilgilerini ya da kişisel bilgilerini girdiğinde bu bilgiler saldırganın eline geçer. Teknik açıdan saldırının en kritik noktası yönlendirmeyi yapan bağlantıdır; saldırı çoğu zaman bu URL üzerinden gerçekleşir. Bu yüzden bağlantının yapısal ve metinsel özelliklerini analiz ederek zararlı olanları ayırt etmek önemlidir.

### 2.2 Önem: siber güvenlik ve maliyet

Dijital dönüşümle birlikte verilerin büyük bölümü dijital ortama taşınmış, bu da saldırganlar için daha geniş bir hedef yüzeyi oluşturmuştur. Saldırganların sayısı ve saldırıların karmaşıklığı arttıkça kurumlar siber güvenliğe daha fazla bütçe ayırmak zorunda kalmaktadır. Grup, veri ihlallerinin maliyetinin yıllar içinde sürekli arttığını gösteren bir grafik sunmuş ve oltalamanın hem en yaygın hem de en maliyetli saldırı türleri arasında yer aldığını belirtmiştir. <!-- BELİRSİZ: grafiğin değerleri ve kaynağı karelerde görünmüyor. --> Bunun önemli bir sebebi e-posta sistemleridir: kurumsal iletişimin merkezi olan bu sistemler dış dünyaya açık oldukları için saldırganların sık tercih ettiği giriş noktasıdır.

### 2.3 Araştırma sorusu ve hipotez

- **Araştırma sorusu:** Makine öğrenmesi yöntemleri, e-posta içindeki kötü amaçlı URL bağlantılarını yüksek doğruluk oranıyla tespit edebilir mi?
- **Hipotez:** E-posta içinden elde edilen yapısal ve metinsel özniteliklerin optimize edilmiş sınıflandırma modelleriyle analiz edilmesi, kötü amaçlı URL'lerin yüksek doğrulukla tespit edilmesini sağlar.

Grup bu yaklaşımın üç avantajını sıralamıştır:

- Geleneksel imza tabanlı yöntemlere göre daha yüksek başarı.
- Yanlış pozitif oranlarının en aza indirilmesi.
- Proaktif, ölçeklenebilir ve düşük maliyetli bir savunma.

### 2.4 Literatürdeki yaklaşımlar ve önerinin katkısı

Literatürde URL tabanlı öznitelik çıkarımı, klasik makine öğrenmesi modelleri, ensemble yöntemleri ve davranış analizi gibi teknikler kullanılmaktadır. Grup bu çalışmaların sınırlamalarını ve kendi cevabını bir tabloyla vermiştir (ekrandan, 00:10:00):

| Literatürde kullanılan yaklaşım | Sınırlama | Bu çalışmanın yaklaşımı |
|---|---|---|
| Geleneksel imza ve liste tabanlı yöntemler | "Zero-day" (sıfırıncı gün) saldırılarını yakalayamama ve küçük URL değişimlerine karşı duyarlılık | Makine öğrenmesi tabanlı proaktif tespit |
| Sınırlı veri seti ve öznitelik kullanımı | Dar kapsamlı veri setleri ve yetersiz öznitelik temsili | Genişletilmiş veri ve derinlemesine öznitelik mühendisliği |
| Manuel hiperparametre ve model seçimi | Manuel hiperparametre ayarı ve yanlılık riski | FLAML ile otomatik optimizasyon (AutoML) |
| Statik ve akademik odaklı çıktılar | Gerçek dünya sistemlerine entegrasyon eksikliği | Uygulanabilir yazılım prototipi ve API entegrasyonu |

Sözlü anlatımda bu sınırlamalar şöyle açılmıştır. Kullanılan veri setlerinin çoğu sınırlı boyuttadır ve zamanla güncelliğini yitirir; bu da modelin gerçek dünyada karşılaşacağı yeni saldırı türlerini öğrenmesini zorlaştırır. Öznitelik setleri URL yapısının karmaşıklığını yansıtacak kadar kapsamlı değildir ve bu, model performansını büyük ölçüde etkiler. Hiperparametrelerin elle ayarlanması hem zaman alıcıdır hem de modele özgü en iyi parametrelerin bulunmasını zorlaştırır. Son olarak mevcut yöntemlerin çoğu yeni ve bilinmeyen saldırılara, özellikle sıfırıncı gün saldırılarına karşı yeterince uyarlanabilir değildir.

Öneri bu sınırlamaları şöyle aşmayı hedefler: birden fazla kaynaktan veri toplayarak daha güncel ve zengin bir veri seti oluşturmak, URL'lerden daha kapsamlı yapısal ve metinsel öznitelikler çıkarmak, FLAML kütüphanesiyle otomatik hiperparametre optimizasyonu yapmak ve bütün bunları birleştirerek yeni saldırılara karşı daha uyarlanabilir, proaktif ve ölçeklenebilir bir tespit mekanizması kurmak.

> **Ek bilgi (derste anlatılmadı):** FLAML, Microsoft tarafından geliştirilen açık kaynaklı bir AutoML kütüphanesidir; model seçimini ve hiperparametre aramasını belirli bir zaman ya da hesaplama bütçesi içinde otomatik yapar. AutoML, elle deneme-yanılma yerine sistematik bir arama yaptığı için hem zamandan kazandırır hem de araştırmacının seçim yanlılığını azaltır.

## 3. Birinci öneri: veri seti ve ön işleme

### 3.1 Veri kaynakları

Grup üç veri kaynağı kullanmayı planlamıştır:

- **Kaggle'daki zararlı URL veri seti:** yaklaşık 650 bin URL içerir; her URL zararlı ya da güvenli olarak etiketlidir.
- **PhishTank:** topluluk tabanlı bir veri tabanıdır. Bir kullanıcı şüphelendiği URL'yi paylaşır, diğer kullanıcıların oylarıyla URL güvenli ya da güvenli değil olarak etiketlenip veri setine eklenir. Sürekli güncellenir ve bir API ile erişilebilir.
- **OpenPhish:** interneti tarayarak şüpheli URL'leri çıkarır, bunları kendi güvenli ortamında açıp test eder ve sonucu veri setine kaydeder; o da sürekli güncellenir.

Güncel verilerle çalışmak istendiği için Kaggle setine PhishTank ve OpenPhish eklenmiştir.

### 3.2 Temizleme ve bölme

Toplanan veri üzerinde şu ön işleme adımları planlanmıştır:

- Farklı kaynaklardan URL çekildiği için tekrar olasılığı yüksektir; tekrar eden URL'ler teke indirilir.
- Bozuk ve erişilemeyen URL'ler temizlenir.
- Eksik etiketli veriler tamamlanır; tamamlanamıyorsa silinir.
- Bazı URL'ler çok uzundur; bunların modelde sapmaya yol açmaması için uzunluk normalizasyonu yapılır.
- Veriler dünyanın farklı yerlerinden toplandığı için karakter kodlamalarında sorun olabilir; hepsi tek bir kodlama standardına getirilir. <!-- BELİRSİZ: altyazıda "on tak bir enkoding standartı" geçiyor; büyük olasılıkla UTF-8 kastediliyor. -->

Temizlenen verinin %80'i eğitim, %10'u doğrulama, %10'u test için ayrılır.

### 3.3 Sınıf dengesizliği ve SMOTE

Grubun veri tarafında öngördüğü başlıca risk sınıf dengesizliğidir. Hem veri setlerinde hem internette güvenli URL'ler zararlı URL'lerden çok daha fazladır. Bu durum modelin yanlış pozitif ve yanlış negatif hatalarına ya da aşırı öğrenmeye yol açabilir. Tedbir olarak SMOTE yöntemi seçilmiştir. SMOTE, en yakın komşu algoritmasına dayanarak sentetik veri üretir; burada azınlık sınıfı olan zararlı URL'ler için sentetik örnekler üretilip iki sınıfın örnek sayıları eşitlenecek ve daha sağlıklı bir eğitim hedeflenecektir.

> **Ek bilgi (derste anlatılmadı):** SMOTE (Synthetic Minority Over-sampling Technique), azınlık sınıfından bir örnek ile onun en yakın komşularından biri arasındaki doğru parçası üzerinde rastgele bir nokta seçerek yeni örnek üretir. Bu nedenle sayısal öznitelik vektörleri üzerinde çalışır; ham URL metnine değil, URL'den çıkarılmış özniteliklere uygulanır. Sızıntıyı önlemek için yalnız eğitim kümesine uygulanması önerilir.

## 4. Birinci öneri: öznitelik mühendisliği

Öznitelikler yapısal ve metinsel olmak üzere ikiye ayrılır. Slaytta bunlar örnek bir oltalama URL'si üzerinde gösterilmiştir (ekrandan, 00:15:00):

```text
http://secure-login.bank-update.com/auth/login.php?id=992!
```

**Yapısal öznitelikler:**

- **URL uzunluğu:** ortalama zararlı URL'ye göre standart sapma. Çok uzun URL'lerin oltalama olma olasılığı daha yüksektir.
- **Subdomain derinliği:** çoklu alt alan adı analizi. Grubun anlatımına göre adın tire ya da noktayla ayrılmış çok sayıda parçadan oluşması oltalama olasılığını artırır.
- **TLD analizi:** üst düzey alan adı (ör. `.com`) için bir risk skoru. Oltalama URL'lerinde belirli alan adı uzantılarının daha sık kullanıldığı belirtilmiştir. <!-- BELİRSİZ: altyazıda bu anlatımın bir kısmı (yaklaşık 00:14:54-00:15:15 arası) eksik. -->

**Metinsel öznitelikler:**

- **Özel sembol yoğunluğu:** şüpheli karakterlerin sıklığı; URL içinde soru işareti, yıldız gibi karakterlerin bulunması oltalama olasılığını artırır.
- **Kelime örüntüleri:** anomali gösteren oltalama terimleri. Saldırganlar kullanıcıya güvenli bir yerdeymiş hissi vermek için "secure" gibi kelimeler kullanır ya da bir bankanın adındaki bir harfi değiştirerek o kurumun sitesindeymiş izlenimi yaratır. Bu kelimelerin varlığı da bir öznitelik olacaktır.

Örnek URL'de "secure", "login", "bank", "update" kelime örüntülerine; `?`, `=` ve `!` özel sembollere; tirelerle bölünmüş adlar ve noktalar subdomain yapısına; `.com` TLD analizine karşılık gelir.

## 5. Birinci öneri: modelleme ve optimizasyon

### 5.1 Araçlar

Projenin temel dili Python'dur; gerekçe olarak zengin kütüphane ekosistemiyle makine öğrenmesinde bir standart hâline gelmesi gösterilmiştir. Geliştirme ortamı olarak VS Code seçilmiş; sektörde yaygın kullanımı, eklentileri ve geniş topluluk desteği gerekçe olarak verilmiştir. Veri işleme aşamasında ham URL'ler modelin anlayabileceği vektörel verilere dönüştürülecek ve öznitelik mühendisliğiyle URL yapıları analiz edilecektir. Modelleme için PyTorch ve TensorFlow gibi kütüphanelerden yararlanılacağı da belirtilmiştir.

### 5.2 Ensemble yöntemleri

Sınıflandırma stratejisinde tek bir algoritmaya odaklanmak yerine topluluk öğrenmesi (ensemble) benimsenmiştir. Random Forest ve Extra Trees gibi modellerin plana alınma sebebi, birden fazla karar ağacını bir araya getirerek bir "ortak akıl" oluşturmalarıdır. Bu yaklaşımın en büyük avantajı modelin veriyi ezberleme, yani aşırı öğrenme (overfitting) riskinin düşmesidir. Hedef, sistemin yalnız eğitim verisinden öğrenmesi değil, daha önce görülmemiş sıfırıncı gün saldırılarını da yapısal benzerlik üzerinden ayırt edebilmesidir.

Gradyan artırma tabanlı XGBoost, LightGBM ve CatBoost ise verimlilik amacıyla plana alınmıştır. Grup, başarının yalnız doğru tahminle değil, sistem kaynaklarının ne kadar verimli kullanıldığı ve modelin ne kadar ölçeklenebildiğiyle de ilgili olduğunu, modeller arasındaki verim farklarının ortaya konmasının önemli bir teknik çıktı olacağını söylemiştir.

### 5.3 Otomatik hiperparametre optimizasyonu

Parametre seçiminde nesnelliği korumak için FLAML kütüphanesiyle otomatik bir optimizasyon süreci planlanmıştır. Ana ilke hata minimizasyonudur. Özellikle siber güvenlikte kritik olan yanlış pozitif durumunun, yani güvenli bir e-postanın yanlışlıkla engellenmesinin en aza indirilmesi hedeflenmektedir. Başarı accuracy ve F1 gibi literatürde kabul gören metriklerle raporlanacaktır.

## 6. Birinci öneri: riskler, başarı ölçütleri ve yaygın etki

### 6.1 Riskler ve tekrarlanabilirlik

Grup iki temel risk üzerinde durmuştur:

- **Sınıf dengesizliği:** sentetik veri üretimi ve uygun örnekleme yöntemleriyle çözülecektir (bkz. 3.3).
- **Deneylerin tekrarlanamaması:** aynı koşullarda elde edilen sonuçların tekrarlanabilir olması, bilimsel deneylerin doğruluğunun kanıtlanmasında en önemli ölçütlerden biridir.

Tekrarlanabilirlik için verilen benzetme şudur: yerçekimi ivmesinin aynı olduğu bir yerde bir top iki kez aynı yükseklikten bırakılırsa, aynı ortam koşullarında aynı sürede yere düşer. Aynı parametrelerle yapılan deneyler de tekrarlandığında aynı sonucu vermelidir. Bunun için alınacak önlemler:

- Karşılaştırmalı deneylerde parametre kayıtlarının tutulması.
- Modellerin pipeline'larının standartlaştırılması.
- Rastgele seçimlerde aynı sonuçların alınması için aynı random seed değişkeninin kullanılması.
- Farklı koşullarda yapılan deneylerin ortalaması ve standart sapmasının hesaplanması; böylece istatistiksel olarak anlamsız performans farklarının sonuç gibi sunulmasının önlenmesi.
- Çapraz doğrulama (cross-validation) kullanılması.

Grup, slaytta yer almayan diğer risklerin ve çözüm önerilerinin yazılı raporlarında bulunduğunu belirtmiştir.

### 6.2 Başarı metrikleri

Modellerin başarısı accuracy, precision, recall ve F1 skoruyla ölçülecektir:

- **Accuracy:** modelin genel başarısı, yani bütün tahminler içinde doğru olanların oranı.
- **Precision:** modelin pozitif (zararlı) olarak tahmin ettiklerinin ne kadarının gerçekten pozitif olduğu.
- **Recall:** gerçekte pozitif olanların ne kadarının model tarafından yakalandığı.
- **F1:** precision ve recall'un harmonik ortalaması.

Slayttaki F1 formülü (sözlü anlatıma göre):

$$F_1 = \frac{2 \cdot \text{Precision} \cdot \text{Recall}}{\text{Precision} + \text{Recall}}$$

<!-- BELİRSİZ: metrik slaytı karelerde görünmüyor; formül grubun sözlü anlatımından alınmıştır. -->

Grup, bir modelin başarılı sayılması için F1'in yaklaşık %85-90 olmasını yeterli görmüştür. Daha yüksek performans daha iyi olmakla birlikte, %99 gibi değerlerin aşırı öğrenme şüphesi doğurabileceğini belirtmiştir.

> **Ek bilgi (derste anlatılmadı):** Karışıklık matrisindeki gösterimle $\text{Precision} = \dfrac{TP}{TP+FP}$, $\text{Recall} = \dfrac{TP}{TP+FN}$ olarak yazılır. Sınıflar dengesizken accuracy yanıltıcı olabilir; örneğin örneklerin %95'i güvenliyse her şeye "güvenli" diyen bir model %95 accuracy alır ama hiçbir saldırıyı yakalamaz. Bu yüzden dengesiz problemlerde precision, recall ve F1 birlikte raporlanır.

### 6.3 Beklenen çıktılar

Grup soyut ya da yalnız fikirsel çıktılar yerine somut ürünler hedeflemektedir:

- **Ürün prototipi:** biçimi henüz kesinleşmemiştir. Seçenekler, URL'leri tek tek ya da toplu olarak test eden bağımsız bir uygulama; ya da API entegrasyonuyla Gmail, Outlook gibi mevcut e-posta servislerine eklenebilecek bir internet eklentisidir. İkinci seçenek seçilirse ileride Mozilla Thunderbird, Betterbird, K-9 Mail gibi eklenti destekleyen e-posta istemcileri için de bir eklenti düşünülmektedir.
- **Yayınlar:** konuyla ilgili IEEE ve Elsevier dergileri gibi genel olarak Q1'de yer alan dergilere makale, konferanslara bildiri gönderilmesi.
- **Araştırmacı yetiştirme:** projede çalışan lisansüstü öğrencilerin büyük bir projenin geliştirme ve yönetiminde yer almış araştırmacılar olarak yetişmesi.

### 6.4 Yaygın etki

Slayttaki katkılar şöyledir (ekrandan, 00:25:00): proje çıktılarıyla başta oltalama olmak üzere kötü amaçlı URL kullanan siber tehditlerin engellenmesi beklenmektedir. Modellerin halka açılmasıyla:

- Teknolojik okuryazarlık oranı düşük bireylerin sanal ortamda güvenliği sağlanacak.
- Bu tür saldırıların yol açabileceği altyapı sorunları ve veri sızıntılarının neden olacağı maddi ve manevi kayıplar engellenecek.
- Siber güvenlik ekosisteminde yeniden üretilebilir bir referans oluşturulacak; böylece hem akademik dünyada yapay zeka tabanlı siber güvenlik sistemlerine katkı sağlanacak, hem de sektörel düzeyde kötü amaçlı URL kullanan saldırılara karşı proaktif ve düşük maliyetli stratejiler benimsenecek.

Sözlü anlatımda korunması hedeflenen grup olarak yaşlılar, bilgisayarı aktif kullanmayan ve kötü amaçlı bağlantıları ayırt edemeyen bireyler örnek verilmiş; bazı durumlarda uzmanların bile bu saldırılardan zarar görebileceği eklenmiştir. Uzun vadeli beklenti, zararların azalmasıyla bu tür saldırıların "efor-ödül" oranının saldırgan aleyhine dönmesi ve bu saldırı türlerinin ortadan kalkması ya da çok azalmasıdır.

## 7. Birinci öneriye yöneltilen soru

Hoca sunumu genel olarak beğendiğini belirttikten sonra tek bir soru sormuştur.

**Soru:** Bu modellerin girdisi ve çıktısı tam olarak nedir?

**Cevap:** Son ürün düşünüldüğünde girdi bir URL'dir. Model bu URL'yi oltalama ya da değil olarak sınıflandırır. Eğitim verisi de aynı biçimde etiketlidir: iki sınıflı bir veri seti vardır (oltalama URL'leri ve normal URL'ler). Hoca cevabı şöyle özetlemiştir: bir URL verilecek, model onu "sağlam" ya da "oltalama" olarak iki kategoriden birine atayacak; yani problem ikili sınıflandırmadır.

Bu soru, bir araştırma önerisinde yöntemin anlaşılabilmesi için modelin girdi ve çıktısının açık tanımlanması gerektiğini gösterir.

## 8. İkinci öneri: çoklu ajan yaklaşımıyla sentetik veri üretimi

### 8.1 Problem

İkinci öneri büyük dil modelleriyle sentetik veri üretimini ele alır; ancak odak yalnız veri üretmek değil, üretilen veriyi güvenilir ve yüksek kaliteli hâle getirmektir. Nihai amaç küçük dil modellerinin daha etkili öğrenmesini ve performansını artırmaktır. Akış özetle şudur: büyük dil modelleriyle sentetik veri üretilir ve bu veri küçük dil modellerine verilerek performansları artırılır.

Asıl sorun küçük dil modellerinin yeterli ve kaliteli veriye sahip olmamasıdır. Büyük dil modelleri sentetik veri üretebilir, ama bu veri her zaman doğru ve tutarlı değildir; halüsinasyon, tutarsızlık ve mantık hataları sık görülür. Bu da küçük modellerin yanlış öğrenmesine ve genel performansın düşmesine yol açar.

Sorunun önemi şöyle açıklanmıştır: yapay zeka modelleri ne görürse onu öğrenir; insanlar gibi düşünme kapasiteleri yoktur. Hatalı ya da düşük kaliteli veri hatalı bir model demektir. Özellikle küçük modellerde veri kalitesi sistemin temelidir; kalitesiz veriyle eğitilen modeller hem güvenilmez sonuç verir hem de gerçek dünya uygulamalarında ciddi riskler oluşturur.

### 8.2 Literatür ve eksiklik

Slayttaki özet (ekrandan, 00:40:00):

- Veri artırma için farklı yöntemler geliştirilmiştir.
- Çoğu yöntem tek bir model üzerinden çalışır.
- Hatalar genellikle sonradan temizlenir.

Üretilen sentetik veri çoğunlukla üretimden sonra elle ya da basit filtrelerle temizlenmeye çalışılır; bu, sistematik bir güvence sağlamaz. Bu yöntemler yetersizdir, çünkü tek bir modele güvenmek risklidir, üretilen veri her zaman otomatik kontrol edilemez ve çoğu durumda insan müdahalesi gerekir. Bu hem zaman hem maliyet açısından verimsizdir ve ölçeklenebilir bir çözüm değildir.

### 8.3 Araştırma soruları ve amaç

Çalışmanın sorduğu sorular (ekrandan, 00:30:00):

- Birden fazla ajan birlikte çalışırsa ne olur?
- Veri kalitesini otomatik artırabilir miyiz?
- Bu yaklaşım performansa katkı sağlar mı? (sözlü anlatımda: çoklu ajan yaklaşımı küçük dil modellerinin performansına anlamlı katkı sağlar mı?)

Amaç, veri üretimini daha güvenli hâle getirmek; hem kaliteli hem çeşitli sentetik veri elde ederek küçük dil modellerinin eğitim sürecini iyileştirmek ve böylece daha az veriyle daha yüksek performans elde etmektir. Bu, farklı görevler için farklı ajanlar kullanılarak gerçekleştirilecektir: her veri parçası ayrı ayrı değerlendirilecek, sonuçlar birleştirilerek en kaliteli veriler seçilecek; böylece üretim ve denetim süreçleri sistematik olarak bütünleşecektir.

### 8.4 Önerilen mimari

Önerilen fikir çoklu ajan (multi-agent) yaklaşımıdır: tek model yerine birden fazla ajan birlikte çalışır ve her ajan farklı bir açıdan (anlamsal doğruluk, format, bilgi doğruluğu, dil bilgisi) değerlendirme yapar. Üretici ajanlar, yüksek kaliteli ve açık kaynaklı modellerden oluşan bir seçim stratejisiyle belirlenmiş; ChatGPT, LLaMA ve Gemini gibi modellerin farklı roller üstleneceği belirtilmiştir. <!-- BELİRSİZ: mimari şemaları içeren slaytlar karelerde yalnız küçük önizleme olarak görünüyor; kutuların içeriği okunamıyor. -->

Sistemin akışı:

```text
1. Üretici ajanlar: farklı büyük dil modelleri, açık kaynak tohum veri setlerinden
   yola çıkarak aynı girdiden farklı sentetik örnekler üretir (çeşitlilik artar).
2. Değerlendirici ajanlar: her örneği ayrı ölçütlerle puanlar
   (cümle yapısı, kelime çeşitliliği, anlamsal doğruluk, format, bilgi doğruluğu).
3. Skorların birleştirilmesi: ölçüt skorları katsayılarla ağırlıklandırılıp toplanır.
4. Seçim ajanı: birleşik skor eşiğin üzerindeyse örnek veri setine alınır.
5. Seçilen veriyle küçük dil modelleri eğitilir ve performans artışı ölçülür.
6. Artış yoksa sistemin parametreleri değiştirilip süreç tekrarlanır.
```

Tohum veri olarak açık kaynak metin veri setleri kullanılacaktır; Dolly ve Alpaca gibi veri setleri örnek verilmiştir.

### 8.5 Değişkenler

Grup çalışmanın değişkenlerini şöyle tanımlamıştır:

- **Bağımsız değişkenler:** istem (prompt) tipi, model boyutu, çoklu ajan yapısı, başlangıç verisinin miktarı ve kalitesi. <!-- BELİRSİZ: altyazıda "multi-hacet yaptığı taramadır" geçiyor; büyük olasılıkla "multi-agent yapısı". -->
- **Bağımlı değişkenler:** veri kalitesi skorları, anlamsal çeşitlilik, model halüsinasyon oranı.

### 8.6 Başarının ölçülmesi, katkı ve kullanım alanları

Seçilen veri modellerin eğitiminde kullanılır; küçük modeller bu veriyle geliştirilir ve daha az veriyle daha iyi sonuç hedeflenir (ekrandan, 00:35:00). Sistemin başarısı, üretilen veriyle eğitilen küçük dil modellerinin accuracy, F1 ya da BLEU gibi metriklerle ölçülen başarısı üzerinden değerlendirilecektir. Beklenen sonuçlar kullanışlı verilerin elde edilmesi, model hatalarının azalması, modellerin amaca daha uygun eğitilmesi ve genel performans artışıdır.

Grubun belirttiği literatüre katkı çoklu ajan yaklaşımı ve otomatik kalite kontrolüdür. Kullanım alanı olarak verinin az olduğu alanlarda kısıtlı verinin çoğaltılması ve çeşitlendirilmesi; eğitim, sağlık ve kamu sistemleri ile özel sektör örnek verilmiştir.

## 9. İkinci öneriye yöneltilen sorular: araştırma önerisinin iskeleti

Hoca bu gruba, bir araştırma önerisinin temel bileşenlerini tek tek sorgulayan bir dizi soru sormuştur. Soruların sırası, bir proje önerisinde cevaplanması gereken başlıkların sırası olarak da okunabilir.

**Soru:** Bağımlı ve bağımsız değişkenler var; bunları hangi modelde kullanacaksınız?

**Cevap:** Grup, değişkenleri sistemin geneli için çıkardıklarını söylemiştir. Örneğin istem tipi veri üretim aşamasına aittir; model boyutu ise hem büyük hem küçük dil modellerinde farklı olabilir.

**Soru:** Konu ne? (Hoca slaytların başına dönerek) Konu, skor tabanlı çoklu ajanla veri artırma; yani amaç veri artırmanın nasıl yapılacağı mı?

**Cevap:** Hedef, sentetik veri üretirken kalitenin de sağlanmasıdır. Küçük dil modelleri büyük modellerin kapasitesine sahip olmadığı için onlara özenle seçilmiş veri sağlanarak büyük modellere yakın performans göstermeleri hedeflenmektedir.

**Soru:** Bu projenin hedefi o zaman nedir, bir daha söyler misiniz?

**Cevap:** Büyük modellerden yardım alarak küçük modeller için özelleştirilmiş ve onların kendi alanlarında yüksek performans göstermesini sağlayacak veri sunmak.

**Soru:** Literatürde bununla ilgili neler yapılmış? "Literatürde şunlar yapılmış, ama şu eksik kalmış" diye bahsettiniz mi?

**Cevap:** Büyük modellerle küçük modeller için veri üretimi yapılmıştır. Ancak bunu farklı büyük modeller kullanarak ve veriyi farklı açılardan değerlendirerek sistemli hâle getiren bir yol yoktur. Öneri, var olan bir yolu daha sistemli hâle getirmeyi, sistemin kendi içinde tekrarlayıp test ederek en iyi sonuca ulaşmasını ve böylece insan etkisini azaltmayı hedefler.

**Soru:** Amaç bu. Peki bu amaçla ne yapıyoruz, araştırmanın yöntemi nedir?

**Cevap:** Farklı büyük modeller farklı özellikler açısından kontrol mekanizması olarak ayarlanacaktır. Önce büyük modellere veri ürettirilecek; kontrol mekanizmaları bu veriyi gramer, konuya uygunluk ya da halüsinasyon oranı gibi açılardan değerlendirip skor verecektir. Skorlar katsayılarla çarpılıp birleştirilecek; belli bir seviyenin üzerinde puan alan veri yeterli sayılacaktır. Ardından bu veriyle küçük modellerdeki performans artışı test edilecek; artış varsa sistem kabul edilecek, yoksa parametreler değiştirilip yeniden denenecektir.

**Soru:** Olası riskler nelerdir ve bunlar nasıl tolere edilebilir ya da aşılabilir?

**Cevap:** Halüsinasyon riskinin artması ve aşırı öğrenme olası risklerdir. Ayrıca yanlış eğitim sonucunda, özellikle tıp gibi alanlarda kullanılan küçük yardımcı modellerin yanlış sonuç üretmesi de bir risktir. Buna karşı test mekanizmasının güçlendirilmesi ve kontrolün sıklaştırılması gerekir. İnsan etkisi azaltılmakta ama sıfıra indirilmemektedir; en azından başta ve sonda uzman kontrolü bir önlem mekanizması olarak tutulmaktadır.

**Soru:** Yaygın etkisi ve katkıları nelerdir?

**Cevap:** Küçük modellerin eğitimi kolaylaştığı için büyük modelleri kullanma imkânı olmayan küçük işletmeler ve özelleşmiş alanlar yapay zekaya daha etkili erişebilecektir. Örnek olarak birkaç soruyla kullanıcıya uygun kitap seçen bir uygulama ya da bir hastane randevu sisteminde girilen belirtilere göre uygun doktor seçimi yapan bir model verilmiştir. Amaç büyük şirketler için model üretmek değil, küçük işletmeler için uygun maliyetli ve performanslı yapay zeka sistemleri üretmektir.

> **Hocanın vurgusu:** Bir araştırma önerisinde konu, amaç, literatürde yapılanlar ve eksik kalan nokta, bu eksiği kapatacak yöntem, olası riskler ve bunlara karşı önlemler ile yaygın etki açıkça cevaplanabilmelidir.

## 10. Bağımlı ve bağımsız değişkenler üzerine geri bildirim

Hoca ikinci grubun konusunu ve fikrini beğendiğini, soruları iyi cevapladıklarını belirttikten sonra bağımlı ve bağımsız değişkenler hakkında bir hatırlatma yapmıştır.

Bağımlı ve bağımsız değişken kavramı genel olarak istatistiksel modellerde kullanılır. Bağımsız değişkenler alınır ve bunların bağımlı değişkeni nasıl etkilediğine bakılır: çıktı bağımlı değişken, girdiler bağımsız değişkenlerdir. Örneğin $y$ bağımlı değişken, $x_1, x_2, x_3$ bağımsız değişkenlerdir; model kurulduktan sonra bağımsız değişkenlerin $y$'yi nasıl etkilediği incelenir. Bu değişkenler normalde bir modelin parçası olarak düşünülür.

Hocanın önerisi şudur: gruptaki model boyutu, veri miktarı ve kalitesi gibi bağımsız değişkenler gerçekten veri kalitesi skorları gibi bağımlı değişkenleri etkiliyor olabilir; bu ilişkiyi ortaya koymak için ayrıca bir model düşünülebilir ve bunun nasıl yapılabileceği araştırılabilir. Yani değişkenleri listelemek yetmez; hangi modelde, nasıl ilişkilendirileceklerinin de gösterilmesi gerekir.

> **Ek bilgi (derste anlatılmadı):** Örneğin bir regresyon modeli $y = \beta_0 + \beta_1 x_1 + \beta_2 x_2 + \beta_3 x_3 + \varepsilon$ biçiminde kurulabilir; burada $y$ veri kalitesi skoru, $x_i$ model boyutu ya da başlangıç verisi miktarı gibi değişkenler olabilir. Katsayıların ($\beta_i$) anlamlılığı, hangi tasarım tercihinin kaliteyi gerçekten etkilediğini istatistiksel olarak gösterir. Deney tasarımında bağımsız değişkenler sistematik olarak değiştirilip öteki koşullar sabit tutulur.

## Örnek Sorular

Aşağıdaki sorular derste hoca tarafından sunum gruplarına sözlü olarak sorulmuştur. Cevaplar grupların derste verdiği cevaplardır.

**1.** (derste sözlü, 00:26:02) Kötü amaçlı URL tespiti önerisindeki modellerin girdisi ve çıktısı tam olarak nedir?

> **Cevap (derste verildi):** Girdi bir URL'dir; çıktı bu URL'nin "oltalama" ya da "güvenli" olduğunu gösteren iki sınıflı bir etikettir. Eğitim verisi de bu iki sınıfla etiketlidir; problem ikili sınıflandırmadır.

**2.** (derste sözlü, 00:36:58) Önerinizde tanımladığınız bağımlı ve bağımsız değişkenleri hangi modelde kullanacaksınız?

> **Cevap (derste verildi):** Grup değişkenleri sistemin geneli için tanımladığını söylemiştir (istem tipi üretim aşamasında, model boyutu hem büyük hem küçük modellerde). Hocanın geri bildirimi: bağımsız değişkenlerin ($x_1, x_2, x_3$) bağımlı değişkeni ($y$) nasıl etkilediğini inceleyecek bir modelin ayrıca kurulması ve araştırılması düşünülebilir.

**3.** (derste sözlü, 00:38:34) Bu konuda literatürde neler yapılmış ve neler eksik kalmış?

> **Cevap (derste verildi):** Büyük modellerle küçük modeller için sentetik veri üretimi yapılmıştır; ancak farklı büyük modelleri kullanıp veriyi farklı açılardan otomatik değerlendiren sistemli bir yol yoktur. Öneri bu boşluğu doldurmayı ve insan etkisini azaltmayı hedefler.

**4.** (derste sözlü, 00:39:53) Araştırmanın yöntemi nedir, bu amaç hangi yöntemle gerçekleştirilecek?

> **Cevap (derste verildi):** Büyük modellerle veri üretilir; farklı modellerden kurulan kontrol mekanizmaları veriyi gramer, konuya uygunluk ve halüsinasyon gibi açılardan puanlar; skorlar katsayılarla birleştirilir ve eşiği geçen veri seçilir; seçilen veriyle küçük modeller eğitilip performans artışı test edilir, artış yoksa parametreler değiştirilip tekrar denenir.

**5.** (derste sözlü, 00:41:01) Projenin olası riskleri nelerdir ve bu riskler nasıl aşılabilir?

> **Cevap (derste verildi):** Halüsinasyonun artması, aşırı öğrenme ve özellikle tıp gibi alanlarda küçük modellerin yanlış sonuç üretmesi. Önlem olarak test mekanizması güçlendirilir, kontrol sıklaştırılır ve süreç başında ve sonunda uzman kontrolü korunur.

**6.** (derste sözlü, 00:42:03) Projenin yaygın etkisi ve katkıları nelerdir?

> **Cevap (derste verildi):** Büyük modelleri kullanma imkânı olmayan küçük işletmelerin ve özelleşmiş alanların yapay zekaya uygun maliyetle ve etkili biçimde erişmesi; kitap önerisi ya da belirtilere göre doktor yönlendirmesi gibi alanlarda küçük modellerle performans artışı.

## Dersin Toparlaması

Bu oturumda iki araştırma projesi önerisi, dersin konusu olan araştırma tasarımının somut örnekleri olarak sunuldu. Birinci öneri, oltalama saldırılarında kritik nokta olan URL'yi yapısal ve metinsel özniteliklerle temsil edip ensemble ve gradyan artırma modelleriyle ikili sınıflandırma yapmayı; sınıf dengesizliğine SMOTE, hiperparametre seçimine FLAML, tekrarlanabilirliğe sabit seed, standart pipeline ve çapraz doğrulamayla cevap vermeyi öneriyordu. İkinci öneri, büyük dil modellerinin ürettiği sentetik veriyi farklı açılardan puanlayan değerlendirici ajanlar ve bir seçim ajanıyla süzerek küçük dil modellerinin performansını artırmayı hedefliyordu.

Hocanın soruları bir araştırma önerisinin iskeletini ortaya koydu: modelin girdisi ve çıktısı ne, konu ve amaç ne, literatürde ne yapılmış ve ne eksik, bu eksik hangi yöntemle kapatılacak, riskler neler ve nasıl yönetilecek, yaygın etki ne olacak. Bağımlı ve bağımsız değişkenler tanımlandığında ise bunların hangi model içinde ilişkilendirileceğinin de gösterilmesi gerektiği vurgulandı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
