# Ders 4 Genişletilmiş Notu: Proje Sunumları (İkinci Hafta): Sınıflandırma, Kümeleme ve Değerlendirme Tasarımı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

> **Kayıt hakkında:** Kayıt bir Zoom oturumudur ve dönem projesi sunumlarının ikinci haftasıdır. Hoca yeni konu anlatmaz; öğrenciler sırayla projelerini sunar, hoca her sunumdan sonra soru sorar ve yöntem üzerine yorum yapar. Her proje üç bölümden oluşur: veri analizi, sınıflandırma ve kümeleme. Aşağıda sunumlar ders sırasıyla verilmiş, hocanın yorumları her sunumun sonunda ve "Hocanın vurgusu" bloklarında toplanmıştır. Sayısal sonuçlar, karelerde okunabildiği yerlerde ekrandan alınmıştır; diğerleri altyazıdandır.

## İçindekiler

- 1. Ses Verisinden Duygu Sınıflandırma
- 2. Çevrim İçi Alışveriş Satın Alma Niyeti
- 3. Miyokard Enfarktüsü Komplikasyonları
- 4. Simüle Düşme ve Günlük Yaşam Aktiviteleri
- 5. Pulsar Sinyal Tespiti
- 6. Kütle Spektrometresiyle Bakteri Türü Tanıma
- 7. Dermatoloji: Cilt Hastalığı Sınıflandırma
- 8. Semeion El Yazısı Rakamlar
- 9. EEG ile Epilepsi Nöbeti Sınıflandırma
- 10. Ses Verisinden Parkinson Tespiti
- 11. Öğrencilerin Okulu Bitirme ya da Bırakma Durumu
- 12. Boşanma Tahmini Anketi (İki Sunum)
- 13. Oltalama (Phishing) Web Siteleri
- 14. Kredi Kartı Sahtekârlığı Tespiti
- 15. CNAE-9 Metin Sınıflandırma
- 16. Sunumlardan Çıkan Genel Dersler
- Örnek Sorular

## 1. Ses Verisinden Duygu Sınıflandırma

### 1.1 Veri ve keşifsel analiz

Projenin amacı, ses kayıtlarından çıkarılmış akustik özniteliklerle bir kaydın dört duygu sınıfından hangisine ait olduğunu bulmaktır: kızgın (angry), mutlu (happy), sakin (relax) ve üzgün (sad). Veri setinde 400 ses kaydı ve 51 akustik öznitelik vardır (MFCC, enerji, spektral öznitelikler vb.) (ekrandan, 00:10:00). Kapsam slaytına göre hedef, bu özniteliklerin duygu durumlarıyla ilişkisini incelemek; K-Means ile verinin doğal dağılımını görmek; karar ağacı, Random Forest ve XGBoost ile sınıflandırmak ve hangi özniteliklerin önemli olduğunu bulmaktır.

Sınıf dağılımı dengelidir: her duygudan yaklaşık 100 örnek vardır. Sunan öğrenci bunun önemini şöyle açıkladı: sakin sınıfından 200, diğerlerinden 50'şer örnek olsaydı model her sese "sakin" demeye yatkın hale gelirdi. Dengeli veri bu yanlılığı baştan önler.

İstatistiksel özetlere bakıldığında özniteliklerin ölçekleri çok farklıdır: enerjiyi ölçen RMS özniteliğinin ortalaması yaklaşık 0,13 iken tempo özniteliğinin ortalaması yaklaşık 123'tür. Bu fark mesafe ve ağırlık temelli yöntemlerde büyük ölçekli özniteliğin baskın çıkmasına yol açacağından ileride standartlaştırma gerekir. Eksik değer kontrolünde hiçbir boş hücre bulunmadı.

Kutu grafiğinde az sayıda aykırı değer görüldü, ama bunlar temizlenmedi. Gerekçe: öfkeli ya da mutlu bir seste ses düzeyi zaman zaman tepe değerlere çıkar; bu uç değerler duygunun kendisine ait bilgidir.

### 1.2 Ön işleme

Kategorik duygu etiketleri 0, 1, 2, 3 sayılarına dönüştürüldü. Öznitelikler StandardScaler ile standartlaştırıldı: her değerden ortalama çıkarılıp standart sapmaya bölünür,

$$z = \frac{x - \mu}{\sigma},$$

böylece her öznitelik ortalaması 0, standart sapması 1 olan bir dağılıma gelir.

### 1.3 Kümeleme

Etiketler gizlenerek K-Means uygulandı. 51 boyutlu veriyi görmek mümkün olmadığından PCA ile iki boyuta indirilip çizildi; etiketler kapalıyken bile dört renkte kabaca ayrışan topluluklar görüldü, ama aralarında üst üste binen bölgeler vardı. Kümelerle gerçek sınıfların çapraz tablosu şöyledir (ekrandan, 00:15:00):

| Duygu | Küme 0 | Küme 1 | Küme 2 | Küme 3 |
|---|---|---|---|---|
| Angry | 2 | 13 | 11 | 74 |
| Happy | 0 | 0 | 73 | 27 |
| Relax | 50 | 38 | 5 | 7 |
| Sad | 42 | 30 | 11 | 17 |

Küme 3 büyük oranda kızgın, Küme 2 büyük oranda mutlu örneklerden oluşur; sakin ve üzgün ise Küme 0 ve 1'e birbirine karışarak dağılmıştır. Öğrenci bunu insan algısına benzetti: bir kişinin mutlu mu kızgın mı olduğunu sesinden kolayca anlarız, ama sakin mi üzgün mü olduğunu ayırmak zordur; model de aynı sorunla karşılaşıyor.

Aglomeratif (hiyerarşik) kümeleme benzer bir tablo verdi: kızgın ve mutlu büyük ölçüde doğru ayrıştı, sakin ve üzgün dağınık kaldı. DBSCAN ise seçilen parametrelerle bütün noktaları gürültü olarak işaretledi (hepsi −1 etiketini aldı). Buradan bu veri için mesafe tabanlı kümeleme yöntemlerinin daha uygun olduğu sonucuna varıldı.

> **Ek bilgi (derste anlatılmadı):** Bu çapraz tablodan hesaplanan düzeltilmiş Rand indeksi (ARI) yaklaşık 0,28'dir (python ile hesaplandı). ARI'nin 0 olması rastgele atamayla aynı uyumu, 1 olması tam uyumu gösterir; 0,28 kısmi bir yapının yakalandığını ama sınıfların tam ayrılmadığını gösterir.

### 1.4 Sınıflandırma

Veri %80 eğitim, %20 test olarak bölündü; test kısmı modelin daha önce görmediği seslerle ezber yapıp yapmadığını ölçmek içindir. Üç model denendi:

- **Karar ağacı:** Her düğümde hangi özniteliğin seçileceği Gini safsızlığına göre belirlenir; ağaç dallandıkça safsızlık azalır. Doğruluk yaklaşık %61 kaldı; tek bir ağaç 51 özniteliğin oluşturduğu karmaşıklığı çözemedi.
- **Random Forest:** Yüzlerce ağacın ortak kararıdır; doğruluk yaklaşık %81 ile en başarılı model oldu.
- **XGBoost:** Ağaçlar sırayla eklenir, her yeni ağaç öncekinin hatalarına odaklanır; doğruluk yaklaşık %78.

> **Ders sonrası not:** Öğrenci Gini değerinin "maksimum olmasını istediğimizi" söyledi; doğrusu, bölme seçilirken Gini safsızlığının en çok azalacağı (alt düğümlerde en küçük olacağı) öznitelik seçilir. Öğrenci hemen ardından safsızlığın dallandıkça azaldığını doğru biçimde ifade etti.

Accuracy, precision, recall ve F1 karşılaştırmasında da Random Forest öne çıktı. Random Forest'ın karışıklık matrisinde köşegen doğru tahminleri gösterir: kızgın sınıfındaki 18 test örneğinin 15'i, mutlu sınıfındaki 18 örneğin 17'si doğru bulundu; sakin ve üzgünde ise karışmalar sürdü.

Random Forest öznitelik önemine göre en etkili öznitelikler sıfır geçiş oranı ortalaması (Zero-crossingrate_Mean, sesin tizliği ve boğukluğuyla ilişkili) ve harmonik değişim algılama fonksiyonuna ait öznitelikler (HarmonicChangeDetectionFunction_Std ve _PeriodAmp) oldu; onları Pulseclarity_Mean ve HarmonicChangeDetectionFunction_Mean izledi (ekrandan, 00:20:00). Çözülemeyen sorun sakin ve üzgün seslerin ayrılmasıydı; öğrenci ham sesi doğrudan işleyen derin öğrenme modellerini olası bir çözüm olarak önerdi.

### 1.5 Hocanın sorusu: Neden k katlı çapraz doğrulama yok?

Hoca verinin %80/%20 bölündüğünü teyit ettikten sonra neden k katlı çapraz doğrulama yapılmadığını sordu.

> **Hocanın vurgusu:** Makine öğrenmesi modelleri hafif modellerdir, çok ağır ve karmaşık değildir. Normalde her örneğin bir kez teste girmesini isteriz. Tek bölmede yalnız %20'lik parça bir kez teste girer; 5 katlı çapraz doğrulama yapılsaydı her parça bir kez test olurdu.

Hoca tek bölmenin "hold-out" yöntemi olduğunu, k katlı doğrulamanın ise klasik yöntem olarak tercih edilmesi gerektiğini belirtti.

## 2. Çevrim İçi Alışveriş Satın Alma Niyeti

### 2.1 Veri ve analiz

Bu projede bir e-ticaret sitesindeki oturumlardan, kullanıcının alışverişi tamamlayıp tamamlamayacağı tahmin edilir. Veri 12.330 oturum ve 17 öznitelikten oluşur (ekrandan, 00:25:00). Önemli öznitelikler şunlardır: kullanıcının oturumda ziyaret ettiği yönetimsel, bilgilendirici ve ürünle ilgili sayfa sayıları ile bu sayfalarda geçen süreler; BounceRates (siteye o sayfadan girip başka istek yapmadan çıkanların oranı); ExitRates (sitedeki son sayfası o sayfa olan görüntülemelerin oranı); PageValues (alışverişi tamamlamadan önce ziyaret edilen sayfanın ortalama değeri); SpecialDay (özel günlere yakınlık); işletim sistemi, tarayıcı, bölge, trafik tipi gibi kategorik öznitelikler.

Ay ve ziyaretçi tipi gibi kategorik öznitelikler sayısallaştırıldı. Histogramlarda özniteliklerin çoğunun belirgin biçimde sağa çarpık olduğu görüldü. Hedef sütunda oturumların %84,5'i alışverişsiz, %15,5'i alışverişle bitiyordu. Bu dengesizlik nedeniyle accuracy yerine daha çok F1 skoruna odaklanıldı. Eksik veri yoktu; aykırı değerler çoktu, ama silmek çok fazla veri kaybettireceği için değerler sınırlara baskılandı. Information gain (entropi temelli) ile en ayırt edici öznitelik PageValues çıktı.

### 2.2 Sınıflandırma ve kümeleme

Modellerin herkese "satın almaz" dememesi için sınıf ağırlıklandırması yapıldı; satın alan sınıfına daha yüksek katsayı verildi. Karar ağacı (kuralları görmek için), Random Forest ve XGBoost (dengesiz ve çarpık veriyle daha iyi başa çıktıkları için) kullanıldı. Random Forest ve XGBoost karar ağacından biraz daha başarılı çıktı; hocanın sorusu üzerine öğrenci en başarılı modelin XGBoost olduğunu belirtti. Karar ağacının ilk üç seviyesi çizildiğinde kökte de PageValues bulunuyordu.

Kümelemede etiket tamamen silindi, veri ölçeklendi ve iki küme (alan/almayan) istendi. K-Means klasik uzaklık tabanlı olduğu, Gaussian Mixture daha esnek kümeleri yakalayabildiği, aglomeratif kümeleme ise hiyerarşik gruplamayı gösterdiği için seçildi. Çapraz tablolar şöyledir (ekrandan, 00:30:00):

| Gerçek sınıf (Revenue) | K-Means: Küme 0 | K-Means: Küme 1 | Aglomeratif: Küme 0 | Aglomeratif: Küme 1 | GMM: Küme 0 | GMM: Küme 1 |
|---|---|---|---|---|---|---|
| 0 (almadı) | 9008 | 1414 | 9642 | 780 | 8085 | 2337 |
| 1 (aldı) | 1370 | 538 | 1905 | 3 | 1061 | 847 |

Aglomeratif kümeleme alan sınıfının neredeyse tamamını (1908 oturumun 1905'ini) almayanların çoğunluğuyla aynı kümeye koydu, öteki kümeye yalnız 3 alan oturumu düştü. Bu yüzden ARI negatif çıktı. K-Means ve GMM'nin ARI'si birbirine çok yakındı; küçük bir farkla GMM en başarılı kümeleme yöntemi oldu.

> **Ek bilgi (derste anlatılmadı):** Tablodaki sayılarla python'da hesaplanan ARI değerleri K-Means için yaklaşık 0,100, GMM için yaklaşık 0,101, aglomeratif için yaklaşık −0,07'dir; sunumdaki sıralamayla uyumludur. Negatif ARI, küme atamasının rastgele beklenen uyumdan bile kötü olduğunu gösterir.

Öğrenci çapraz doğrulamada modeli 5 parçaya bölüp test ettiğini söylemişti, ama hoca ekrandaki sonuçlarda k katlı doğrulama göremediğini belirterek bunu yapmasını tavsiye etti.

## 3. Miyokard Enfarktüsü Komplikasyonları

### 3.1 Veri

Veri seti, miyokard enfarktüsü (kalp krizi) geçiren hastaların yatış ve hastane sürecindeki klinik verilerinden komplikasyonları ve ölüm sonucunu tahmin etmeye yöneliktir. Yaklaşık 1700 örnek, 111 öznitelik ve 12 hedef değişken vardır; öznitelikler yaş, cinsiyet, tansiyon, kan değerleri, potasyum gibi klinik ölçümlerdir. 2-112. sütunlar girdi, 113-124. sütunlar çıktıdır. Hedef olarak ölüm sonucu (LET_IS) seçildi. Bu hedef çok dengesizdir: çoğunluk "yaşıyor" (0) sınıfındadır; kardiyojenik şok, akciğer ödemi gibi ölüm nedenleri küçük sınıflara dağılır.

### 3.2 Eksik veri ve ön işleme

111 öznitelikten 110'unda eksik değer vardı. Hepsini atmak mümkün olmadığından bir eşik seçildi: eksik oranı %40'ı aşan sütunlar çıkarıldı. Öğrenci eşiğin göz kararı seçildiğini, %50 ya da daha düşük bir değerin de denenebileceğini belirtti. Bu kuralla 5 sütun atıldı ve öznitelik sayısı 106'ya düştü.

Kalan eksikler KNN Imputer ile dolduruldu (ekrandan, 00:35:00): eksik değeri olan satır için diğer satırlarla uzaklık hesaplanır, en yakın $k$ komşu seçilir ve eksik değer bu komşuların ilgili öznitelikteki ortalamasıyla doldurulur. $k=5$ seçildi; çok az komşu sonucu gürültüye açık hale getirir, çok fazla komşu ise hastaya özgü benzerlik bilgisini zayıflatır. Ardından StandardScaler uygulandı.

Öznitelik ayırt ediciliği Random Forest ile ölçüldü; öne çıkanlar yaş, kan basıncı, potasyum ve sodyum gibi kan değerleriydi; bu, klinik sezgiyle de uyumludur. IQR yöntemiyle aykırı değerler belirlendi, ama sağlık verisi olduğu ve uç değerler ölüm nedenini etkileyebileceği için çıkarılmadı.

### 3.3 Sınıflandırma

Veri stratified biçimde %80/%20 bölündü; öğrenci çapraz doğrulamanın daha uygun olabileceğini sonradan fark ettiğini söyledi. Dengesizliğe iki çözüm uygulandı:

- **Maliyet duyarlı öğrenme:** Az örneği olan ve klinik olarak kritik sınıflara yüksek ağırlık (ör. 150, 100), diğerlerine daha düşük ağırlık verildi.
- **SMOTE:** Azınlık sınıfları için sentetik örnekler üretildi; yalnız eğitim verisinde kullanıldı, test verisine dokunulmadı.

Modeller Random Forest (maliyet duyarlı), XGBoost (gradyan artırma tabanlı) ve LightGBM (hızlı ve verimli bir gradyan artırma uygulaması; SMOTE ile birlikte) oldu; parametreler GridSearchCV ile ayarlandı. Çok sınıflı sonuçlar beklentinin altında kaldı: bazı modellerde accuracy yüksek olmasına rağmen azınlık sınıflarının recall değerleri çok düşüktü, modeller çoğunluk sınıfına yöneliyordu. Çözüm olarak problem ikili hale getirildi: 0 (yaşıyor) olduğu gibi bırakıldı, diğer bütün sonuçlar 1 altında toplandı. Bu durumda skorlar yükseldi (altyazıda 0,77, 0,59, 0,66 gibi değerler geçiyor) ve karışıklık matrislerinde recall belirgin biçimde arttı. En yüksek sınıflandırma skoru XGBoost'la alındı.

### 3.4 Kümeleme

Optimal küme sayısı siluet analiziyle 6 bulundu. K-Means (mesafe tabanlı), Birch (ağaç tabanlı) ve aglomeratif kümeleme (hiyerarşik) uygulandı. Sonuçlar (ekrandan, 00:40:00):

| Model | Küme sayısı | Siluet | ARI | NMI | Etiketlenmiş doğruluk |
|---|---|---|---|---|---|
| Aglomeratif | 6 | 0,173526 | 0,285742 | 0,146124 | 0,862941 |
| Birch | 6 | 0,140761 | 0,108591 | 0,110609 | 0,862941 |
| K-Means | 6 | 0,161714 | 0,063133 | 0,098131 | 0,862941 |

Öğrenci kümeleri klinik olarak yorumladı: stabil ve düşük riskli bir grup, şok/kritik grup, ileri yaşlı hastalar, yüksek enflamasyon ve yaşlılık grubu ve alt kritik gruplar. İkili hedefle tekrarlandığında ARI yaklaşık 0,22'ye, siluet yaklaşık 0,49'a çıktı. Sonuç bölümünde öğrenci kümelemede Birch'ün en yüksek skoru aldığını söyledi; ancak ekrandaki tabloda siluet, ARI ve NMI'nin üçünde de en yüksek değer aglomeratif kümelemeye aittir.

> **Ek bilgi (derste anlatılmadı):** Üç yöntemin etiketlenmiş doğruluğunun birebir aynı (0,862941) çıkması, büyük olasılıkla her kümenin çoğunluk etiketiyle adlandırılması sonucu bütün kümelerin "yaşıyor" etiketini almasından kaynaklanır; bu durumda doğruluk yalnız çoğunluk sınıfının oranını gösterir. Dengesiz veride çoğunluk etiketlemesiyle hesaplanan doğruluk bu yüzden yanıltıcıdır.

### 3.5 Hocanın yorumu: one-against-all ve devamı

> **Hocanın vurgusu:** İkili sınıflama yapmak bir "one against all" çözümüdür. Ama sağlıklılarla hastaları ayırdıktan sonra, hasta denenleri bu defa alt sınıflarına ayırmak için bir sınıflandırma daha kurulmalıdır. Bu yöntemin devamında olması gereken budur.

Hoca ayrıca veri bölmenin nasıl yapıldığını sordu; cevap %80/%20 oldu.

## 4. Simüle Düşme ve Günlük Yaşam Aktiviteleri

### 4.1 Problem ve veri

Yaşlı nüfusta düşme, kırık, hareketsizlik ve ölüm riskine yol açan önemli bir yaralanma nedenidir; giyilebilir sensörlerle düşmeyi anında tespit etmek ve bunu akıllı saatlere entegre etmek mümkündür. Veri UCI Machine Learning Repository'den alınmıştır. 17 gönüllüye (10 erkek, 7 kadın) altı vücut bölgesinde sensör takılmıştır: baş, göğüs, bel, sağ bilek, sağ uyluk ve sağ ayak bileği. 36 aktivite vardır: 16 günlük yaşam aktivitesi (yataktan kalkma, yatağa uzanma, oturma, öksürme, yürüme vb.) ve 20 düşme aktivitesi (duvara yaslanma, bayılma, podyumdan düşme, yataktan düşme, öne/yana/geriye düşme vb.). Her aktivite 5 kez tekrarlanmıştır; toplam 3060 örnek vardır.

Her sensörde 12 sinyal bulunur: ivmeölçer, jiroskop ve manyetometrenin üç eksendeki (x, y, z) değerleri ile yönelim açıları roll (sağa sola yuvarlanma), pitch (öne arkaya eğilme) ve yaw (sağa sola dönme). Her sinyal için 7 istatistik hesaplanmıştır (ortalama, standart sapma, minimum, maksimum, genlik, sarsıntı ve asimetri ölçüleri). Böylece öznitelik sayısı

$$6 \times 12 \times 7 = 504$$

olur. Sınıflandırmada ANOVA F testiyle en ayırt edici 80 öznitelik seçildi.

Sınıf dağılımı dengelidir (ekrandan, 00:45:00): karedeki çubuklarda sınıf başına örnek sayıları 90-95 aralığında görünür; slaytta "her sınıf yaklaşık 85 örnek" yazar. İkili kategori dağılımında düşme %55,3, günlük aktivite %44,7'dir (slayt metninde %54'e %46).

<!-- BELİRSİZ: Slayttaki "her sınıf ~85 örnek" ifadesi 3060/36 = 85 ortalamasıyla uyumludur, ancak aynı karedeki çubuk etiketleri 90-95 aralığında görünür; hangisinin doğru olduğu kayıttan anlaşılamadı. -->

### 4.2 Ön işleme ve öznitelik seçimi

Aykırı değerler IQR yöntemiyle belirlendi: alt sınır $Q_1 - 1{,}5 \cdot IQR$, üst sınır $Q_3 + 1{,}5 \cdot IQR$. Aykırı değerler silinmedi, winsorization ile bu sınırlara kırpıldı. StandardScaler yalnız eğitim setine uyduruldu. Kutu grafikleri yalnız ivmeölçer özniteliklerinden örnek olarak gösterildi. ANOVA F'ye göre en ayırt edici öznitelik baş sensöründeki ivmeölçerin x eksenindeki ortalamasıydı; genel olarak baş, bel ve göğüs bölgesi öznitelikleri öne çıktı, yani düşmede en kritik vücut bölgeleri bunlardır.

### 4.3 Sınıflandırma ve kümeleme

Üç algoritma, 5 katlı çapraz doğrulama ve %80/%20 bölmeyle değerlendirildi:

- **k-NN:** En iyi sonuç $k=1$ ile alındı; bu veri için basit, hızlı ve etkili.
- **Random Forest:** 200 karar ağacıyla oylama; en dengeli ve en yüksek sonuç.
- **SVM:** RBF çekirdeği, $C=10$.

Sonuçlar (ekrandan, 00:50:00): 36 sınıfta Random Forest %99,51, SVM %99,02, k-NN %98,53; ikili görevde (düşme/günlük) bütün modeller %99'un üstünde (altyazıya göre k-NN ikili görevde %99,70). Asıl fark 36 sınıflı problemde ortaya çıkar. Slaytta ayrıca Random Forest'ın öznitelik önemi de ürettiği, SVM'nin en yavaş eğitilen model olduğu yazılıdır.

Kümelemede K-Means (20 farklı başlangıç, en çok 500 iterasyon), aglomeratif (aşağıdan yukarı birleştirme, küme sayısı önceden verilir) ve DBSCAN (küme sayısı otomatik; eps, k-distance grafiğinden 1,2 seçildi, min_samples = 5) kullanıldı. $k=36$ ve $k=2$ ile denendi. Değerlendirme siluet, Davies-Bouldin, ARI, NMI ve purity ile yapıldı. 36 kümede K-Means ARI yaklaşık 0,72 ve purity yaklaşık %75 ile birinci, aglomeratif ARI yaklaşık 0,68 ile ikinci oldu; DBSCAN'de gürültü oranı yüksekti, ARI yaklaşık 0,35 ve NMI yaklaşık 0,50'de kaldı (ekrandan, 00:50:00). Kümeler çoğunluk oylamasıyla etiketlendi.

### 4.4 Hocanın soruları

Hoca öznitelik sayısının 80'den daha aza indirilip indirilmediğini sordu. Öğrenci daha az öznitelikte doğrulukların belirgin biçimde düştüğünü, bu yüzden 80'de kaldığını söyledi. Hoca ikili sınıflandırmanın karışıklık matrisini de görmek istedi; öğrenci süre nedeniyle sunuma koymadığını belirtti.

## 5. Pulsar Sinyal Tespiti

### 5.1 Veri

Radyo teleskopları çok sayıda pulsar adayı sinyal üretir; bunların büyük kısmı gürültü ve parazittir. Amaç gerçek pulsarları bulmaktır. Yaklaşık 18 bin örnek, 8 öznitelik ve iki sınıf (pulsar / pulsar değil) vardır. Öznitelikler iki eğriden gelir: tümleşik profil (integrated profile) ve DM-SNR eğrisi; her biri için ortalama, standart sapma, çarpıklık (skewness) ve basıklık (kurtosis) olmak üzere 4 istatistik vardır. Hedef metrik F1 skorudur.

Eksik veri yoktu. Sınıf dengesizliği yaklaşık 1'e 10'dur ve çalışmanın en önemli kısmıdır. IQR analizinde yaklaşık 4800 satırda aykırı değer bulundu (slayta göre satırların %25,6'sı; en çok DM_mean'de, %16,4); bu kadar veriyi atmak büyük kayıp olacağından silinmedi. Gürültü temizliği için Tomek Links işlem hattına eklendi (ekrandan, 00:55:00).

Random Forest öznitelik önemi (Gini safsızlık azalışı) (ekrandan, 00:55:00):

| Öznitelik | Önem |
|---|---|
| Profile_skewness | 0,3633 |
| Profile_kurtosis | 0,2071 |
| Profile_mean | 0,1592 |
| DM_mean | 0,0693 |
| DM_stdev | 0,0680 |
| Profile_stdev | 0,0479 |
| DM_kurtosis | 0,0464 |
| DM_skewness | 0,0383 |

Profil çarpıklığı ve basıklığı birlikte önemin yaklaşık %57'sini taşır: pulsar sinyalleri çok çarpık ve sivri profiller oluşturur, bu da ayırt edici olur.

### 5.2 Sınıflandırma

Lojistik regresyon, Random Forest ve SVM karşılaştırıldı. Karar ağacında Gini ile entropi kıyaslandı; dengesiz veride entropi daha yüksek F1 verdi. Referans F1 değeri Random Forest ile yaklaşık 0,89 oldu. Ardından SMOTE ile farklı yeniden örnekleme oranları denendi (1'e 1, 1'e 4 gibi); Extra Trees ile F1 yaklaşık 0,88 elde edildi. Yeniden örneklemenin en büyük katkısı recall'ı artırmasıdır: gerçek pulsarların daha az kaçırılması. Son olarak maliyet duyarlı öğrenme (cezalandırma) ve karar eşiği optimizasyonuyla Extra Trees F1 0,8952'ye çıktı; ceza tabanlı öğrenme yeniden örneklemeden daha başarılı oldu.

<!-- BELİRSİZ: Yeniden örnekleme oranı denemelerinde en iyi oran altyazıda "4'e 1" olarak geçiyor; hangi sınıfın hangisine oranı olduğu net değil. -->

### 5.3 Kümeleme ve hocanın uyarısı

Elbow ve siluet yöntemleri iki kümenin en iyisi olduğunu gösterdi. PCA ile 8 boyut 2'ye indirildi. En yüksek sonuç K-Means ile alındı: doğruluk yaklaşık 0,93.

> **Hocanın vurgusu:** Kümelemede doğruluk bu kadar yüksek çıkamaz. Kümelemede bir eğitim olmadığı için bu kadar yüksek başarımlar göremeyiz; bir veri sızıntısı (data leakage) olup olmadığını sorgulamak gerekir. Kümelemenin karışıklık matrisi incelenmelidir.

> **Ek bilgi (derste anlatılmadı):** Yaklaşık 1'e 10 dengesizlikte bütün örneklere çoğunluk sınıfını vermek bile yaklaşık %90 doğruluk getirir. Bu yüzden dengesiz veride kümeleme doğruluğu, karışıklık matrisi ve azınlık sınıfı recall'u ile birlikte değerlendirilmelidir; 0,93 değeri çoğunluk oranının ne kadar üstünde olduğuna göre yorumlanmalıdır.

## 6. Kütle Spektrometresiyle Bakteri Türü Tanıma

### 6.1 Veri ve cihaz

Veri MALDI-TOF denilen bir cihazdan gelir. Bakteri örneğine lazer ateşlenir, bakterinin proteinleri havaya saçılır ve saçılan proteinlerin kütleleri ölçülür. Her bakteri türünün kendine özgü bir protein yapısı, yani bir tür parmak izi vardır. Veri setinde 571 örnek, 1300 öznitelik, 20 sınıf vardır ve eksik veri yoktur. Sınıf başına örnek sayısı 11 ile 60 arasındadır (8. tür 11, 17. tür 60 örnek). Bu dengesizlik önemlidir: modeller çok örneği olan türleri kolay öğrenir, az örnekli türlerde zorlanır.

### 6.2 Aykırı değer ve öznitelik analizi

Ölçüm hatası kaynaklı bozuk veriler olabileceği için aykırı değerler Isolation Forest ile arandı (ekrandan, 01:15:00). Bu yöntem veriyi rastgele bölerek her noktayı diğerlerinden yalıtmaya çalışır; normal noktaları yalıtmak çok bölme gerektirir, uç noktalar daha az adımda yalıtılır ve aykırı olarak işaretlenir. 1300 boyutlu veride Z-skoru ya da IQR gibi tek boyutlu yöntemler yetersiz kaldığı için seçildi. Kontaminasyon oranı %5 varsayıldı ve 29 şüpheli örnek bulundu; PCA ile iki boyuta indirilmiş grafikte kırmızı noktalar olarak gösterildi.

Öznitelik ayırt ediciliği iki yöntemle ölçüldü:

- **Mutual information:** Öznitelik ile bakteri türü arasında paylaşılan bilgiyi ölçer; doğrusal ve doğrusal olmayan ilişkileri yakalar.
- **ANOVA F:** Gruplar arası farklılığın grup içi farklılığa oranıdır; yüksek F, özniteliğin sınıfları iyi ayırdığını gösterir; yalnız doğrusal ilişkileri yakalar.

İki yöntemde de en üste çıkan öznitelikler belirli proteinlere karşılık gelen kütle spektrumu değerleriydi.

### 6.3 Sınıflandırma

5 katlı çapraz doğrulamayla (her seferinde 4 parçayla eğitim, 1 parçayla test; beş tur sonunda her örnek bir kez test edilir) üç model denendi: RBF çekirdekli SVM (düz çizgi yerine eğri karar sınırı çizebilir), 200 ağaçlı Random Forest (çoğunluk oyu) ve HistGradientBoosting (ağaçları sırayla ekler, her ağaç öncekinin hatalarını düzeltir). Sonuçlar: HistGradientBoosting yaklaşık %90, Random Forest %88,79, SVM yaklaşık %75. Karışıklık matrisinde hatalar çoğunlukla birbirine çok benzeyen spektrum profiline sahip türler arasındaydı; az örnekli sınıflar daha çok karıştırıldı. Genel çıkarım: yüksek boyutlu spektrometri verisinde ağaç tabanlı topluluk modelleri daha etkilidir.

### 6.4 Kümeleme

K-Means (20 merkez), aglomeratif kümeleme (en benzer ikiliyi birleştirerek ilerler) ve Gaussian Mixture (her grubun çan eğrisi biçiminde dağıldığını varsayar) kullanıldı. 1300 boyutta mesafe ölçümleri anlamsızlaştığı için önce PCA ile varyansın %95'i korunarak 258 boyuta inildi. Sonuçlar (ekrandan, 01:20:00):

| Yöntem | ARI | NMI | Doğruluk | F1 |
|---|---|---|---|---|
| K-Means | 0,0500 | 0,3050 | %26,09 | 0,1619 |
| Aglomeratif | 0,0277 | 0,2833 | %23,99 | 0,2018 |
| Gaussian Mixture | 0,0137 | 0,1886 | %19,44 | 0,1505 |

Düşük performansın sebebi sınıfların geometrik olarak iç içe geçmesidir; eğiticisiz yöntemler yalnız mesafe bilgisine dayanarak biyolojik sınıf sınırlarını ayıramaz. Hoca, 20 sınıflı bir problemin zaten zor olduğunu ve 20 kümeye bölündüğünde kümeleme başarısının hakikaten düştüğünü belirtti.

## 7. Dermatoloji: Cilt Hastalığı Sınıflandırma

### 7.1 Veri

Veri seti altı cilt hastalığının (psoriasis, seboreik dermatit, liken planus, pityriasis rosea, kronik dermatit, pityriasis rubra pilaris) tanısı için toplanmıştır; 34 bağımsız öznitelik vardır. Bunların 11'i klinik bulgudur (doktorun gözlemiyle elde edilen kızarıklık, kaşıntı gibi bulgular), 22'si histopatolojik bulgudur (hastalıklı dokudan alınan örneğin laboratuvarda incelenmesiyle elde edilir), biri de sürekli değişken olan yaştır. Öznitelikler 0 ile 3 arasında puanlanmış sıralı (ordinal) değerlerdir: 0 hiç görülmüyor, 3 çok şiddetli. Aile öyküsü özniteliği hastalığın ailede görülüp görülmediğini gösterir. Sınıf dağılımı biraz dengesizdir; pityriasis rubra pilaris sınıfında az örnek vardır.

<!-- BELİRSİZ: Hasta sayısı altyazıda 336 olarak geçiyor; ekranda doğrulanamadı. UCI dermatoloji veri seti büyük olasılıkla 366 örnek içerir. -->

Eksik veri yoktu; öğrenci eksik olsaydı yaşın medyanla, sıralı özniteliklerin modla doldurulabileceğini söyledi. Sayısal tek öznitelik olan yaş için kutu grafiği çizildi.

### 7.2 Öznitelik ayırt ediciliği ve sınıflandırma

Öznitelikler sıralı skor olduğu ve doğrusal olmayan ilişkileri de yakalamak istendiği için mutual information kullanıldı. En yüksek skorlu özniteliklerin çoğu histopatolojikti; klinik bulgular hastalıklar arasında benzer olduğundan karışıklığa yol açabiliyordu. En etkili 15 özniteliğin kendi aralarındaki korelasyon matrisi de incelendi.

Random Forest, SVM ve Gradient Boosting, 10 katlı stratified çapraz doğrulamayla değerlendirildi. Test doğrulukları: SVM 0,97, Random Forest 0,95, Gradient Boosting 0,90. Karışıklık matrislerinde en sık karışan sınıflar S2 (seboreik dermatit) ve S4 (pityriasis rosea) oldu: Random Forest iki S2 hastasını S4, bir S4 hastasını S2 sandı; SVM bu ikisini en az karıştıran model oldu. Random Forest ve Gradient Boosting'in ağaç yapılarından çıkarılan öznitelik önemlerinde de histopatolojik öznitelikler öne çıktı.

### 7.3 Kümeleme

PCA ile iki bileşen toplam varyansın %43,3'ünü açıkladı (PC1 %28,4, PC2 %14,9) (ekrandan, 01:30:00). PCA uzayında psoriasis ve liken planus belirgin kümeler oluştururken seboreik dermatit, pityriasis rosea ve kronik dermatit daha çok örtüşüyordu. Yöntemler: K-Means ($k=6$, gerçek sınıf sayısı; elbow ve siluetle de incelendi), aglomeratif kümeleme (Ward bağlantısı kompakt kümeler üretir, dendrogram üzerinden yorum imkânı verir) ve Gaussian Mixture (olasılıksal, yumuşak atama; eliptik kümeleri ve farklı varyans yapılarını yakalayabilir). Sonuçlar (ekrandan, 01:35:00):

| Yöntem | ARI | NMI | Siluet |
|---|---|---|---|
| Aglomeratif (Ward) | 0,9029 | 0,9109 | 0,2210 |
| Gaussian Mixture | 0,8447 | 0,8896 | 0,2392 |
| K-Means | 0,7061 | 0,8678 | 0,2270 |

Siluet değerlerinin yaklaşık 0,22-0,24'te kalması bazı sınıfların öznitelik uzayında birbirine yakın olduğunu gösterir; buna rağmen ARI ve NMI'nin yüksek olması, özellikle Ward yönteminin gerçek sınıf yapısını iyi yakaladığını gösterir.

### 7.4 Hocanın tavsiyesi: etiket varken kümeleme değerlendirmesi

> **Hocanın vurgusu:** Kümeleme sonuçlarına bakarken siluet indekslerine bakıyorsunuz, ama elinizde zaten etiketli veri var. Kümeleme bittikten sonra kümelere ad atama, yani labeling aşamasında etiket bilgisini kullanma hakkınız var; buradan bir F skoru (ya da doğruluk) hesaplayabilirsiniz. Siluet gibi ölçütler etiket olmasaydı kullanmamız gereken ölçütlerdir. Sınıf bilgisi varsa onu da değerlendirmek gerekir.

Hoca veri bölmeyi sordu; öğrenci %80/%20 ve 10 katlı çapraz doğrulama kullandığını, gösterilen değerlerin katların ortalaması olduğunu söyledi.

## 8. Semeion El Yazısı Rakamlar

### 8.1 Veri

Veri seti 16×16 boyutlu el yazısı rakam görüntülerinden oluşur; her piksel bir öznitelik olduğu için 256 boyutlu bir veridir. Yaklaşık 1593 örnek ve 0-9 arası 10 sınıf vardır; her sınıftan yaklaşık 150-160 örnek bulunur, yani veri dengelidir. Eksik değer yoktur. Pikseller yalnız 0 ya da 1 olduğu için piksel düzeyinde aykırı değer sorunu yoktur; ama her görüntüdeki aktif piksel sayısının dağılımına bakıldığında birkaç aykırı görüntü görüldü. Bunlar silinmedi: bazı rakamlar ince, bazıları kalın yazıldığı için bu farklılık doğaldır.

### 8.2 Öznitelik önemi ve sınıflandırma

Öznitelik önem haritasında (16×16) slayta göre rakamların karakteristik biçimini belirleyen pikseller yüksek, kenar ve köşe pikselleri düşük öneme sahiptir; öğrenci en önemli pikselin 161. piksel olduğunu söyledi (ekrandan, 01:40:00). Karedeki haritada en parlak hücreler sol kenara yakın bir sütunda görünür.

Önce beş model 5 katlı çapraz doğrulamayla bir ön testten geçirildi; en iyi üçü (SVM, Random Forest, lojistik regresyon) sonra %80/%20 bölmeyle yeniden çalıştırıldı. En yüksek doğruluğu SVM verdi ve en sağlam (robust) model oldu. Karışıklık matrislerinde özellikle 5 rakamı Random Forest ve lojistik regresyonda hatalı tahmin edildi.

Kümelemede K-Means, aglomeratif ve Gaussian Mixture kullanıldı; sınıf sayısı 10 olduğu için 10 küme istendi ve kümeler çoğunluk oylamasıyla etiketlendi. K-Means yaklaşık %56 ile düşük kaldı, en iyisi aglomeratif (hiyerarşik) kümeleme oldu. Öğrenci düşük başarıyı el yazısındaki büyük çeşitliliğe bağladı.

### 8.3 Hocanın uyarısı: değerlendirme sırası

Hoca hem %80/%20 bölmeden hem 5 katlı doğrulamadan bahsedildiğini, ikisinin nasıl birlikte kullanıldığını sordu. Öğrencinin açıklamasından 5 katlı doğrulamanın yalnız ön elemede kullanıldığı anlaşılınca hoca tersinin daha doğru olacağını söyledi.

> **Hocanın vurgusu:** %80/%20 bölme derin öğrenme modellerinde kullandığımız bir şeydir; çünkü modeller çok ağır ve karmaşık olduğu için çok fazla model eğitemeyiz. Burada kullandığımız makine öğrenmesi yöntemleri hafif modellerdir; dolayısıyla 5 katlı çapraz doğrulamayı tavsiye ediyorum.

## 9. EEG ile Epilepsi Nöbeti Sınıflandırma

Epilepsi, beynin elektriksel aktivitesindeki ani bozulmalardır; nöbet sırasında beyinde ani ve yüksek genlikli elektriksel boşalmalar oluşur ve bunlar EEG (elektroensefalografi) ile beyin yüzeyinden ölçülebilir (ekrandan, 01:45:00). Nöbet türünü erken ve doğru ayırmak tedavi ve ilaç seçimini doğrudan etkiler. Amaç, 16 EEG kanalından gelen sinyallerle kişinin hangi sınıfta olduğunu otomatik tahmin etmektir.

Veride 8000 örnek ve dört dengeli sınıf vardır (her biri 2000): sağlıklı, jeneralize nöbet, fokal nöbet ve nöbet olayı. Öznitelikler X1-X16 kanal değerleridir; eksik veri yoktur. Random Forest öznitelik önemine göre en çok katkı sağlayan kanallar X8, X16 ve X11 oldu. Aykırı değerler silinmedi: epilepsi verisinde ani sıçramalar nöbetin kendisidir, yani hata değil en önemli bilgidir.

Veri %80/%20 bölündü, StandardScaler ile ölçeklendi; Random Forest, SVM ve k-NN denendi. k-NN için $k = 3, 4, 5, 6, 7$ denenip en iyi değer $k=5$ bulundu ve yaklaşık %97 ile en başarılı model oldu; onu Random Forest ve SVM izledi. Sağlıklı sınıf çok doğru tespit edildi, diğer sınıflar biraz daha zordu. Kümelemede başarılar %50, %41 ve %42 civarında kaldı (en iyisi GMM, %50). Öğrencinin çıkarımı: bu tür biyomedikal problemlerde eğiticili öğrenme çok daha etkilidir.

> **Hocanın vurgusu:** Eğiticili öğrenme daha başarılı, ama etiketleme maliyetlidir. Yarı eğiticili (semi-supervised) öğrenme gibi, etiketleme sürecini hızlandıracak çözümlere de bakmak gerekiyor.

## 10. Ses Verisinden Parkinson Tespiti

### 10.1 Neden ses?

Parkinson hastalığı motor kontrolü bozduğu için ses tellerini ve konuşma kaslarını da etkiler; seste titreme ve genlik değişimi gibi mikro bozulmalar oluşur. Bu özellikler sayısal değerlere çevrilerek kişinin sağlıklı mı hasta mı olduğu iki sınıflı bir problem olarak bulunur.

### 10.2 Veri ve analiz

Veri setinde 756 ses kaydı vardır; 753 öznitelik akustiktir, diğerleri kimlik gibi akustik olmayan sütunlardır. Her hastadan 3 kayıt alınmıştır. Sınıf dağılımı dengesizdir: 192 kayıt (%25) sağlıklı, 564 kayıt (%75) Parkinson.

> **Ders sonrası not:** Öğrenci benzersiz hasta sayısını 352 olarak söyledi; 756 kayıt ve hasta başına 3 kayıtla doğrusu $756 / 3 = 252$ hastadır (altyazı hatası ya da söyleme hatası olabilir).

İş akışı: veriyi tanıma, temizlik, öznitelik seçimi, sınıflandırma ve kümeleme. Aykırı değerler üç yöntemle arandı: Z-skoru (tek öznitelikteki uç değerler), IQR (756 satırın hepsini işaretledi; 753 öznitelik olduğu için her satırda en az bir öznitelik IQR dışına düşüyor) ve Isolation Forest (%5'lik dilim, yani 38 kayıt). Öznitelik seçiminde asıl olarak ANOVA F skoru, ek olarak doğrusal olmayan ilişkileri de yakalayan mutual information kullanıldı. Sınıflandırmada 60, kümelemede 40 öznitelik seçildi; kümeleme yüksek boyutta daha çok zorlandığı için daha az ve öz öznitelik ister. Öznitelik azaltmanın amacı aşırı öğrenmeyi (overfitting) azaltmaktır.

### 10.3 Hasta bazlı bölme

Aynı hastanın bir kaydı eğitimde, biri testte olursa model hastayı ezberler ve veri sızıntısıyla sahte yüksek skor oluşur. Her hastanın üç kaydı olduğu için rastgele bölmede bu çok olasıdır. Çözüm GroupShuffleSplit'tir: aynı hastanın bütün kayıtları ya hep eğitimde ya hep testte bulunur (%25 test) (ekrandan, 01:55:00).

### 10.4 Sınıflandırma ve kümeleme

Üç farklı aileden model seçildi: lojistik regresyon (basit, hızlı, yorumlanabilir temel model), RBF çekirdekli SVM (doğrusal olmayan karar sınırı) ve Random Forest (400 ağaç, aykırılıklara dayanıklı) (ekrandan, 01:55:00). Beklendiği gibi Random Forest hem accuracy hem makro F1'de en iyisi oldu: makro F1 0,74. Dengesiz veride accuracy yerine F1'e bakmak daha doğrudur.

Kümelemede K-Means ($k=2$), aglomeratif ve Birch (hiyerarşik, CF ağacı tabanlı) karşılaştırıldı. En iyisi aglomeratif çıktı, ama ARI yalnız 0,29'du; yani kümeleme gerçek hastaları iyi ayıramadı. Sınıflandırma (F1 0,70-0,74) kümelemeden (ARI 0,29) çok daha iyidir.

Hoca hasta bazlı bölmenin çok önemli olduğunu ve doğru yapıldığını belirtti; ardından k katlı doğrulamayı sordu. Öğrenci hem %75/%25 bölme hem 5 katlı doğrulama yaptığını, k katlı doğrulamada aynı hastanın kayıtlarının karışmasından çekindiği için gösterilen değerlerin %75/%25 bölmeden geldiğini söyledi. Hoca ses kayıtlarından farklı sağlık sorunlarını anlamaya yönelik pek çok çalışma olduğunu ekledi.

> **Ek bilgi (derste anlatılmadı):** Hasta bazlı k katlı doğrulama için scikit-learn'deki GroupKFold kullanılabilir; aynı gruptaki (hastadaki) bütün örnekler her katta ya eğitimde ya testte kalır. Böylece hem sızıntı önlenir hem her hasta bir kez teste girer.

## 11. Öğrencilerin Okulu Bitirme ya da Bırakma Durumu

Yaklaşık 4400 öğrencinin 36 özniteliğiyle öğrencinin okulu başarıyla bitirip bitirmeyeceği tahmin edildi. Üç sınıf vardır: mezun, okulu bırakan ve eğitime devam eden. Ciddi dengesizlik vardı (mezun 2209, devam eden 794); bu nedenle F1 skoru kullanıldı.

Keşifsel analizde kayıt yaşında yukarı doğru yüksek bir varyans görüldü, yani eğitime sonradan devam eden öğrenci popülasyonu kayda değerdir. Birinci ve ikinci yarıyıl notlarında sıfır ortalamalı öğrencilerde yığılma vardı; bu bir veri hatası değil, ortalaması sıfır olan öğrencilerin okulu bırakma oranının yüksek olduğunu gösterir. Korelasyon matrisinde birinci ve ikinci dönem notları arasında güçlü ilişki çıktı.

Information gain (mutual information) sıralamasında ilk sıralar şöyledir (ekrandan, 02:10:00): 2. dönem onaylanan kredi sayısı, 2. dönem not ortalaması, 1. dönem onaylanan kredi sayısı, 1. dönem not ortalaması, öğrenim ücretinin güncel ödenmiş olması; sonra dönem değerlendirme sayıları, kayıt yaşı, bölüm ve başvuru şekli gelir.

Sınıflandırmada %80/%20 bölme ve baskın mezun sınıfına karşı sınıf ağırlıklandırması uygulandı. Karar ağacı yüksek varyans nedeniyle en düşük F1'i verdi, SVM ortada kaldı, Random Forest en yüksek F1 ve doğruluğu verdi. Karışıklık matrislerinde mezunlar ve okulu bırakanlar iyi ayırt edildi; eğitime devam edenler en zor sınıftı, çünkü bu öğrencilerin not ve kredi girişleri henüz tamamlanmamıştır.

Kümelemede K-Means, GMM ve aglomeratif kümeleme ARI ile karşılaştırıldı; K-Means ve GMM en yüksek ARI'yi verdi. Çapraz tablolara göre en anlamlı kümelemeyi GMM yaptı: bir küme kredi ve not ortalaması yüksek, harç borcu düşük mezunlardan; bir küme birinci ve ikinci yarıyıl ortalaması sıfıra yakın, az kredi onaylanmış bırakanlardan; bir küme de orta seviyede not ve krediye sahip devam edenlerden oluşuyordu. Hoca veri bölmeyi sordu (%80/%20).

## 12. Boşanma Tahmini Anketi (İki Sunum)

### 12.1 Birinci sunum

Veri seti, 54 soruluk bir anketin cevaplarından ve kişinin boşanıp boşanmadığını gösteren ikili bir sınıftan oluşur; 170 satır vardır, yani küçük bir veri setidir. Sınıflar dengelidir ve eksik değer yoktur; bütün öznitelikler 0 ile 4 arasında tam sayı değer alır.

Hoca cevapların çoktan seçmeli, yani kategorik olup olmadığını sordu.

> **Hocanın vurgusu:** 0-4 arasında değer alması bunun sayısal olduğu anlamına gelmiyor; bu aslında kategoriktir. A, B, C, D, E gibi düşün. Kategorik gibi bakarsan mod bulabilirsin, ama ortalama vesaire hesaplayamazsın.

IQR ile yalnız iki öznitelikte (Atr6 ve Atr7) birkaç aykırı değer bulundu; bu iki öznitelik zaten en az bilgi veren öznitelikler olduğu için çıkarıldı. Öznitelik seçimi için üç yöntemin ortalama sırası kullanıldı: Random Forest öznitelik önemi, mutual information ($I(X;Y) = H(X) + H(Y) - H(X,Y)$ biçiminde ortak bilgi) ve F skoru (gruplar arası varyansın grup içi varyansa oranı).

Eğitim seti 136, test seti 34 örnektir (eğitimde 69/67, testte 17/17 sınıf dağılımı). 5 katlı çapraz doğrulama sonuçları (ortalama) (ekrandan, 02:20:00):

| Model | Accuracy | F1 | Precision | Recall | ROC-AUC |
|---|---|---|---|---|---|
| Random Forest | 0,9765 | 0,9745 | 1,0000 | 0,9515 | 0,9972 |
| XGBoost | 0,9765 | 0,9745 | 1,0000 | 0,9515 | 0,9951 |
| Decision Tree | 0,9412 | 0,9428 | 0,9278 | 0,9632 | 0,9404 |

Kümelemede K-Means, aglomeratif ve DBSCAN kullanıldı; görselleştirme için PCA ile iki boyuta inildi. Değerlendirmede doğruluk ve siluet skoru (bir noktanın kendi kümesine ortalama uzaklığını en yakın diğer kümeye ortalama uzaklığıyla karşılaştırır) kullanıldı. K-Means ve aglomeratif yaklaşık 0,97 doğruluk verdi, yalnız 4 örnek yanlış kümelendi. DBSCAN'de eps (bir noktanın komşu sayılacağı yarıçap) ayarıyla sonuç değişti; çok fazla noktayı gürültü olarak işaretledi.

Hoca örneklerin görece kolay ayrıştığını belirtti ve k katlı doğrulamanın yapıldığını teyit etti. Sonra soruların ne anlama geldiğinin veri deposunda yazdığını, ölçeğin sıklık bildiren bir anlam taşıdığını, bu yüzden sayısal olarak da kullanılabileceğini ve bunun sunumda tartışılabileceğini söyledi.

### 12.2 İkinci sunum

İkinci öğrenci aynı veri setinde çalıştı (verilen bağlantı açılmadığı için veri setini sitede arayarak bulmuştu; hoca doğru yaptığını söyledi). Ölçek 0-4 arası sıklık bildirir. Örnek sorular (ekrandan, 02:25:00): uzlaşma eğilimi ("Tartışmalar kötüye gittiğinde eşimin özrü konuyu kapatmaya yeterli olur"), sosyal paylaşım ("Eşimle geçirdiğimiz tatillerden ve seyahatlerden keyif alıyorum"), evlilik vizyonu, agresyon düzeyi, duygu regülasyonu, empatik bilgi.

Sınıflandırmada lojistik regresyon, Random Forest ve SVM %70/%30 bölmeyle üçü de %100 doğruluğa ulaştı; öğrenci bunu iki sınıfın gerçekten iyi ayrışmasına bağladı. Kümelemede K-Means, aglomeratif ve GMM etiketleri kullanmadan veriyi yaklaşık %98 doğrulukla grupladı.

> **Hocanın vurgusu:** Bu tür görece kolay veri setlerinde eğitim verisinin miktarını azaltarak da denemeler yapılabilir.

## 13. Oltalama (Phishing) Web Siteleri

### 13.1 Veri ve etiketin anlamı

Veri setinde 11.055 web sitesi ve 31 sütun vardır: 30 öznitelik ve sonuç (Result). Özniteliklerin her biri −1, 0 ya da 1 değerini alır, yani kategoriktir; sonuç −1 ya da 1'dir. Sonucu 1 olan 6157, −1 olan 4898 örnek vardır; görece dengelidir.

Veri seti −1'in oltalama sitesini mi yoksa meşru siteyi mi gösterdiğini söylemez. Öğrenci veri setinin kaynağı olan makaleyi inceleyerek bunu çıkardı:

- Prefix_Suffix özniteliği URL'de tire (-) işareti olup olmadığına bakar; meşru sitelerde tire pek kullanılmaz, oltalama sitelerinde sık kullanılır. Sonucu −1 olan sitelerde bu özniteliğin ortalaması −1'dir, yani hepsinde "şüpheli" değeri vardır.
- SSL_final_state, sitenin SSL sertifikası durumunu gösterir; meşru siteler doğal olarak daha çok sertifikaya sahiptir.

Buradan −1'in oltalama, 1'in meşru siteyi temsil ettiği sonucuna varıldı. Makaledeki kurallara örnek: URL'de alan adı yerine IP adresi kullanılmışsa oltalama; URL uzunluğu 75 karakterden fazlaysa oltalama, 54-75 arasıysa şüpheli (0), 54'ten kısaysa meşru.

### 13.2 Analiz ve sınıflandırma

100 ağaçlı Random Forest öznitelik önemine göre en güçlü ayırt edici öznitelik SSL_final_state oldu. IQR ile aykırı değer analizi yapıldı, ama değerler sayısal değil kategorik olduğundan aykırı görünen değerler yalnız seyrek görülen kategorilerdi; bir şey çıkarılmadı.

Yedi algoritma 5 katlı çapraz doğrulamayla karşılaştırıldı (ekrandan, 02:35:00):

| Model | Accuracy | Standart sapma |
|---|---|---|
| Logistic Regression | 0,9228 | ±0,0048 |
| Decision Tree | 0,9522 | ±0,0304 |
| Random Forest | 0,9684 | ±0,0151 |
| Gradient Boosting | 0,9450 | ±0,0071 |
| SVM (RBF) | 0,9446 | ±0,0066 |
| KNN | 0,9375 | ±0,0181 |
| Naive Bayes (Gaussian) | 0,6055 | ±0,0115 |

En iyi üç model Random Forest, karar ağacı ve Gradient Boosting oldu. Bu problemde recall önemlidir: bir oltalama sitesini meşru diye geçirmek sorun yaratır. En iyi model Random Forest oldu (test doğruluğu 0,9670).

> **Ders sonrası not:** Öğrenci bir yerde meşru site sayısını 6.750 olarak söyledi; ekrandaki ve önceki sayımlara göre doğrusu $11.055 - 4.898 = 6.157$'dir.

### 13.3 Kümeleme

K-Means, aglomeratif ve DBSCAN uygulandı; ARI (kümelerin gerçek −1/1 ayrımıyla örtüşmesi), NMI (ortak bilgi) ve siluet (etiketlere bakmadan kümelerin iç tutarlılığı) hesaplandı. Değerlerin hepsi 0'a yakındı; örneğin bir kümede −1'ler ve 1'ler neredeyse eşit sayıdaydı (888'e 1070), yani kümeye bakarak sitenin oltalama olup olmadığı anlaşılamıyordu. En yüksek siluet aglomeratif kümelemede, en yüksek NMI DBSCAN'de görüldü. Öğrencinin çıkarımı: kategorik değerlerde Öklid mesafesi anlamlı olmadığı için, etiketli veri varken sınıflandırma kullanmak daha doğrudur. Hoca −1 ve 1'in anlamını ve öznitelikleri bulmak için gösterilen çabayı tebrik etti.

## 14. Kredi Kartı Sahtekârlığı Tespiti

### 14.1 Veri

Veri setinde 284.807 işlem kaydı vardır; bunların yalnız 492'si sahtekârlıktır (fraud), yani yaklaşık %0,17. 30 öznitelik vardır: V1-V28, PCA ile anonim hale getirilmiş sayısal özniteliklerdir; ayrıca Time ve Amount. Sınıf 0 normal, 1 sahtekârlıktır. Bu kadar aşırı dengesizlikte accuracy tek başına kullanılamaz: model öğrenmeden her işleme "normal" dese bile yaklaşık %99'un üstünde doğruluk alır.

Öznitelik önemine göre V14, V12, V10 ve V17 öne çıktı; Random Forest'ta yalnız sıralama değişti, bu da sonuçların tutarlı olduğunu gösterir. İlk dört öznitelik toplam etkinin yaklaşık %57'sini taşıyordu.

### 14.2 Hazırlık ve sınıflandırma

Time ve Amount RobustScaler ile ölçeklendi; V1-V28 zaten PCA çıktısı olduğu için ölçekliydi. Veri stratified biçimde %80/%20 bölündü; iki sette de sahtekârlık oranı %0,17'de tutuldu. SMOTE yalnız eğitim setine uygulandı: azınlık örneğinin $k=5$ komşusu arasından sentetik örnekler üretilerek eğitimdeki sahtekârlık sayısı 227.451'e çıkarıldı.

> **Ek bilgi (derste anlatılmadı):** $284.807 \times 0{,}8 \approx 227.845$ eğitim örneğinin yaklaşık 394'ü sahtekârlıktır; geri kalan $227.845 - 394 = 227.451$ normal işlemdir. SMOTE sonrasında sahtekârlık sayısının 227.451 olması, iki sınıfın 1'e 1 dengelendiğini gösterir (python ile kontrol edildi).

Lojistik regresyon, Random Forest ve XGBoost karşılaştırıldı. İlk üç metrik üç modelde de çok yüksek görünüyordu; asıl ayrımı precision yaptı. Lojistik regresyon 1423 normal işlemi sahtekârlık olarak etiketledi, Random Forest yalnız 49'unu; arada yaklaşık 29-30 kat fark vardır ($1423/49 \approx 29$). Bu yanlış alarmlar bankacılıkta istenmeyen bir durumdur; bu yüzden en uygun model Random Forest oldu. ROC eğrisinde üç model de hızla yaklaşık 0,98'e ulaştı; precision-recall eğrisi ise lojistik regresyonun zayıflığını açıkça gösterdi.

### 14.3 Kümeleme

K-Means, DBSCAN ve Gaussian Mixture kullanıldı. K-Means'te recall düşük, precision yüksek; DBSCAN'de tersine recall yüksek, precision düşük çıktı. PCA ile iki boyutlu görselleştirmede (ekrandan, 02:45:00) PC1 < −20 bölgesindeki sahtekârlık örnekleri her algoritma tarafından bulundu; PC1 ≈ 0 yakınında normal ve sahtekârlık örneklerinin iç içe geçtiği bölge bütün algoritmalar için zor oldu. DBSCAN en yüksek recall'a (%93) ulaştı.

Hoca kümelemede precision ve recall'un nasıl hesaplandığını sordu. Öğrenci etiketlerin kümeleme başlamadan önce gizlendiğini, kümeleme bittikten sonra gerçek etiketlerle karşılaştırılarak hangi normal işlemin sahtekârlık kümesine düştüğünün sayıldığını açıkladı. Veri bölme sorusuna cevap %80/%20 olunca hoca yine 5 katlı çapraz doğrulamayı tercih ettiğini, çünkü bütün örneklerin bir kez teste girmesi gerektiğini söyledi.

## 15. CNAE-9 Metin Sınıflandırma

### 15.1 Veri

CNAE-9 veri seti Brezilya'daki bazı şirketlerin metin biçimindeki iş tanımlarından (business descriptions) oluşur. 1080 örnek ve 857 sütun vardır; biri sınıf etiketi olduğu için 856 öznitelik bulunur. Her öznitelik belirli bir kelimenin o iş tanımında kaç kez geçtiğini (frekansını) gösterir. 9 sınıf vardır ve her sınıftan tam 120 örnek bulunur; sınıfların ve kelimelerin adları verilmemiştir (Word1, Word2, ... biçiminde). Matris çok seyrektir: değerlerin %99,22'si sıfırdır. Frekans en az 0, en çok 4'tür; eksik değer yoktur.

### 15.2 Aykırı değer ve öznitelik seçimi

Veri çok seyrek olduğu için öznitelik bazında standart aykırı değer analizi yapılamadı; bunun yerine her doküman için kelime frekansları toplanarak doküman uzunluklarının dağılımına bakıldı. IQR 5 bulundu; alt sınır $-3{,}5$ çıktı ama uzunluk negatif olamayacağı için 0 alındı, üst sınır 16,5 oldu. 1080 örnekten 33'ü aykırı çıktı.

> **Ek bilgi (derste anlatılmadı):** $IQR = Q_3 - Q_1 = 5$ ve üst sınır $Q_3 + 1{,}5 \cdot 5 = 16{,}5$ ise $Q_3 = 9$, $Q_1 = 4$ olur; alt sınır $4 - 7{,}5 = -3{,}5$ verilen değerle tutarlıdır (python ile kontrol edildi).

Öznitelikler ki-kare (chi-square) testiyle ayırt ediciliğe göre sıralandı; kelimelerin adları olmadığı için sıralama yorumlanamadı.

### 15.3 Sınıflandırma

Karar ağacı, Naive Bayes ve k-NN kullanıldı. k-NN için 1, 3, 5 ve ayrıca 10, 15, 20 denendi; en iyi F1 $k=10$'da (yaklaşık %87) alındı, sonra düşmeye başladı. En iyisi yaklaşık %93 ile Naive Bayes oldu; öğrenci araştırmasında kelime frekansı verilerinde Naive Bayes'in başarılı ve yaygın olduğunu öğrendiğini söyledi. Karışıklık matrislerinde Naive Bayes'in birinci ve ikinci sınıfları tamamen doğru bildiği görüldü. Hoca veri bölmeyi sordu (%80/%20) ve sınıf adlarının anlamı olmadığı için karışan sınıflar üzerine yorum yapılamadığını belirtti.

### 15.4 Kümeleme

Seyrek matrislerde PCA yerine TruncatedSVD daha uygundur, çünkü sıfırları koruyarak çalışır. Veri önce iki boyuta indirildiğinde kümeleme başarısı neredeyse sıfıra düştüğü için model eğitimi 100 boyutlu uzayda yapıldı, görselleştirmede yalnız ilk iki bileşen kullanıldı (ekrandan, 02:55:00). Ekrandaki kod:

```python
from sklearn.decomposition import TruncatedSVD
from sklearn.cluster import KMeans, AgglomerativeClustering, SpectralClustering
from sklearn.metrics import adjusted_rand_score, normalized_mutual_info_score

svd_100 = TruncatedSVD(n_components=100, random_state=42)
X_svd_100 = svd_100.fit_transform(X)

clustering_models = {
    "K-Means": KMeans(n_clusters=9, random_state=42, n_init=10),
    "Hierarchical": AgglomerativeClustering(n_clusters=9),
    "Spectral": SpectralClustering(n_clusters=9, random_state=42, assign_labels='kmeans', affinity='nearest_neighbors')
}

clustering_results = []
cluster_labels_dict = {}

for name, model in clustering_models.items():
    labels = model.fit_predict(X_svd_100)
    cluster_labels_dict[name] = labels
```

En iyi sonucu spektral kümeleme verdi, onu hiyerarşik kümeleme ve K-Means izledi. Öğrenci spektral kümelemenin noktaların birbirine yakınlığına (komşuluk grafiğine) dayandığını, peş peşe uzanan noktaları tek küme sayabildiğini, K-Means'in ise merkeze uzaklığa baktığını bir görselle anlattı. Spektral kümelerin gerçek sınıflarla eşleşme tablosunda bazı kümelerin iki sınıfın çoğunluğunu birlikte topladığı (ör. 4. ve 6. sınıfların çoğunun aynı kümeye düşmesi) ve eşleştirmede başarısızlıklar olduğu görüldü.

> **Hocanın vurgusu:** Kümeleme bu tür bir veri seti için çok tercih ettiğimiz bir çözüm değil. Ama problemin neden çıktığını, eşleştirmede ne tür zorluklar olduğunu görmüş ve tecrübe etmişsin; bu yüzden anlamlı.

## 16. Sunumlardan Çıkan Genel Dersler

Hocanın sunumlar boyunca tekrar ettiği noktalar birkaç ilkede toplanır:

- **Değerlendirme tasarımı:** Klasik ML modellerinde tek bir hold-out bölmesi yerine k katlı (tipik olarak 5 katlı) çapraz doğrulama kullanılmalı; böylece her örnek bir kez teste girer. Hold-out, eğitimi pahalı derin öğrenme modelleri için uygundur.
- **Veri sızıntısı:** Aynı kişiye ait kayıtlar gruplanarak bölünmeli (hasta bazlı bölme); kümelemede ya da sınıflandırmada beklenmedik yüksek başarı sızıntı belirtisi olarak sorgulanmalıdır.
- **Dengesiz veri:** Accuracy yanıltıcıdır; F1, recall, precision ve PR eğrisi kullanılmalı; sınıf ağırlıklandırma, SMOTE (yalnız eğitimde) ve eşik ayarı gibi yöntemler denenmelidir.
- **Kümelemenin değerlendirilmesi:** Etiket yoksa siluet ve Davies-Bouldin gibi iç ölçütler; etiket varsa kümeleme sonrası adlandırma aşamasında doğruluk, F skoru, ARI, NMI, purity gibi dış ölçütler kullanılır.
- **Problem ayrıştırma:** İkili bir one-against-all ayrımından sonra alt sınıflar için ikinci bir sınıflandırıcı kurulabilir.
- **Verinin anlamı:** Özniteliklerin kategorik mi sayısal mı olduğu ve etiketlerin ne anlama geldiği önceden anlaşılmalıdır.
- **Etiketleme maliyeti:** Etiketlemenin pahalı olduğu alanlarda yarı eğiticili öğrenme düşünülmelidir.
- **Kolay veri:** Sınıflar çok kolay ayrışıyorsa eğitim verisi azaltılarak modelin sınırları denenmelidir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:21:01): Veriyi %80/%20 böldünüz. Neden k katlı çapraz doğrulama yapmadınız?

> **Cevap (derste verildi):** Klasik makine öğrenmesi modelleri hafif olduğu için k katlı doğrulama rahatça uygulanabilir. Tek bölmede yalnız %20'lik kısım bir kez test edilir; 5 katlı çapraz doğrulamada her parça, dolayısıyla her örnek bir kez teste girer. Tek bölme (hold-out) daha çok ağır derin öğrenme modellerinde kullanılır.

**Soru 2** (derste sözlü, 00:41:26): Ölüm sonucunu "yaşıyor / diğer" diye ikili sınıflandırmaya çevirdiniz. Bu nasıl bir yaklaşımdır ve devamında ne yapılmalıydı?

> **Cevap (derste verildi):** Bu bir one-against-all çözümüdür. Sağlıklılar ile hastalar ayrıldıktan sonra, hasta denen örnekleri alt sınıflarına ayırmak için ikinci bir sınıflandırma kurulmalıdır.

**Soru 3** (derste sözlü, 00:51:17): Öznitelik sayısını 80'e düşürdünüz. Daha da azaltmayı denediniz mi?

> **Cevap (derste öğrenci verdi):** Daha az öznitelikte doğruluk belirgin biçimde düştü ve modeller çok yanlış tahmin yapmaya başladı; bu yüzden 80'de kalındı.

**Soru 4** (derste sözlü, 00:59:36): Sınıflamada F1 yaklaşık 0,89 iken kümelemede doğruluk yaklaşık 0,93 çıkmış. Bu sonuç neden şüphelidir?

> **Cevap (derste verildi):** Kümelemede eğitim yoktur; sınıflandırmadan daha iyi bir kümeleme başarısı beklenmez. Bir veri sızıntısı olup olmadığı sorgulanmalı ve kümelemenin karışıklık matrisi incelenmelidir.

**Soru 5** (derste sözlü, 01:34:03): Elinizde etiketli veri varken kümelemeyi yalnız siluet indeksine bakarak değerlendirmek yeterli midir?

> **Cevap (derste verildi):** Hayır. Siluet gibi iç ölçütler etiket yokken kullanılır. Etiket varsa, kümeleme bittikten sonra kümelere ad verme (labeling) aşamasında etiket bilgisi kullanılabilir ve buradan doğruluk ya da F skoru hesaplanır.

**Soru 6** (derste sözlü, 01:42:24): Hem %80/%20 bölmeden hem 5 katlı çapraz doğrulamadan bahsettin. İkisi bir arada nasıl kullanıldı?

> **Cevap (derste verildi):** 5 katlı doğrulama yalnız modelleri elemek için, son değerlendirme ise tek bölmeyle yapılmıştı. Hoca tersinin daha doğru olacağını söyledi: hafif ML modellerinde asıl değerlendirme 5 katlı çapraz doğrulamayla yapılmalıdır.

**Soru 7** (derste sözlü, 02:16:58): Anket sorularına verilen 0-4 arası cevaplar sayısal mı, kategorik mi ele alınmalıdır?

> **Cevap (derste verildi):** 0-4 arası değer alması sayısal olduğu anlamına gelmez; A, B, C, D, E gibi kategoriler olabilir. Kategorik ele alınırsa mod hesaplanabilir ama ortalama hesaplanamaz. Sorular sıklık bildiren bir ölçekse sayısal kullanım da savunulabilir; bu tercih öznitelik anlamlarına bakılarak gerekçelendirilmelidir.

**Soru 8** (derste sözlü, 02:44:11): Kümeleme sonuçları için precision ve recall nasıl hesaplandı?

> **Cevap (derste öğrenci verdi):** Etiketler kümeleme başlamadan önce gizlendi; kümeleme bittikten sonra kümeler gerçek etiketlerle karşılaştırılarak hangi normal işlemin sahtekârlık kümesine, hangi sahtekârlığın normal kümeye düştüğü sayıldı ve precision/recall buradan hesaplandı.

**Soru 9** (ekrandan, 00:30:00): Satın alma niyeti verisinde aglomeratif kümelemenin çapraz tablosu aşağıdadır. Bu kümelemenin ARI değeri neden negatif çıkar?

| Gerçek sınıf | Küme 0 | Küme 1 |
|---|---|---|
| 0 (almadı) | 9642 | 780 |
| 1 (aldı) | 1905 | 3 |

> **Cevap (derste verildi):** Aglomeratif kümeleme alan sınıfının neredeyse tamamını (1908'in 1905'ini) almayanların çoğunluğuyla aynı kümeye koymuş, öteki kümeye yalnız 3 alan oturumu düşmüştür. Kümeler gerçek sınıflarla örtüşmediği için ARI negatif çıkar.

> **Çözüm (derste verilmedi):** Tablodan python ile hesaplanan ARI yaklaşık $-0{,}07$'dir. Negatif ARI, küme atamasının rastgele bir atamadan beklenen uyumdan bile kötü olduğunu gösterir: Küme 1'in %99,6'sı almayanlardan oluşur, Küme 0'daki alan oranı ise (yaklaşık %16,5) genel orana (%15,5) çok yakındır.

## Dersin Toparlaması

Bu derste on altı proje sunumu, aynı iş akışının (veri analizi, sınıflandırma, kümeleme) çok farklı veri türlerine uygulanmasını gösterdi: ses öznitelikleri, e-ticaret oturumları, klinik kayıtlar, giyilebilir sensörler, astronomik sinyaller, kütle spektrumları, görüntü pikselleri, EEG, anket cevapları, URL öznitelikleri, finansal işlemler ve kelime frekansları. Neredeyse bütün sunumlarda ağaç tabanlı topluluk modelleri (Random Forest, gradyan artırma) ya da SVM en iyi sınıflandırıcı oldu; kümeleme ise sınıflar iç içe geçtiğinde, sınıf sayısı yüksek olduğunda ya da veri kategorik olduğunda belirgin biçimde zayıf kaldı.

Hocanın yorumları ortak bir çizgide birleşti: sonuçların güvenilirliği, modelin kendisi kadar değerlendirme tasarımına bağlıdır. Klasik ML modellerinde k katlı çapraz doğrulama, aynı kişiye ait kayıtların gruplanarak bölünmesi, dengesiz veride accuracy yerine F1 ve recall, etiket varken kümelemenin dış ölçütlerle değerlendirilmesi ve beklenmedik yüksek başarının veri sızıntısı açısından sorgulanması, sunumlardan çıkan başlıca derslerdir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
