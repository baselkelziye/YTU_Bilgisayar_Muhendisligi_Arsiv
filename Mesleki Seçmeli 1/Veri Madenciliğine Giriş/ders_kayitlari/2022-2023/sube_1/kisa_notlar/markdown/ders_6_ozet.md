# Ders 6 Çalışma Özeti

## Genel Konular

- Sınıflandırma görevinin tanımı
  - Veri ön işlemeden sonra veri modellemeye hazırdır. Amaç bir sınıf etiketini bulmaksa problem sınıflandırmadır.
  - Slayttaki veri madenciliği teknikleri: sınıflandırma, regresyon, kümeleme, birliktelik kuralı keşfi, anomali tespiti (ekrandan, 00:10:00).
  - Sınıflandırma kategorik (sayılabilir) sınıf etiketlerini tahmin eder; regresyon/tahmin (prediction) sürekli değer üretir, sonsuz sayıda olası çıktı vardır.
  - Örnek uygulamalar: işlemin normal ya da sahte olması, protein şekilleri, görüntü sınıflandırma (kedi, köpek, insan), haberleri finans, hava durumu, spor gibi kategorilere ayırma.
  - Slayttaki tanım: kayıtlardan oluşan bir eğitim kümesi verilir, her kayıt bir öznitelik kümesi içerir ve özniteliklerden biri sınıftır; sınıf özniteliği, diğer özniteliklerin bir fonksiyonu olarak modellenir; amaç daha önce görülmemiş kayıtlara sınıfı olabildiğince doğru atamaktır; modelin doğruluğu test kümesiyle ölçülür (ekrandan, 00:20:00).
- Izgara örneği: kanser ve normal hücreler (ekrandan, 00:15:00)
  - Bir hücrede 7 normal, 2 kanser örneği varsa yeni örnek normal diye tahmin edilir: $P(\text{normal}) = 7/9 \approx 0.78$, $P(\text{kanser}) = 2/9 \approx 0.22$.
  - Hiç eğitim örneği olmayan bölgelerde model yine tahmin yapar ama bu rastgele bir tahmine döner; iki sınıfta yaklaşık %50 şans vardır. Bu bölgeler hataya açık bölgelerdir; çözüm daha çeşitli eğitim örneği toplamaktır.
- Sınıflandırmanın iki aşaması (ekrandan, 00:25:00)
  - Model eğitimi (induction, öğrenme, fitting): sınıf etiketi bilinen eğitim kümesiyle modelin parametreleri/ağırlıkları öğrenilir. Model matematiksel formül, karar ağacı ya da kurallar biçiminde olabilir.
  - Model testi (deduction): test kümesinin sınıf etiketleri modelden gizlenir, model tahmin yapar, sonra tahminler gerçek etiketlerle karşılaştırılır. Doğruluk, doğru sınıflanan kayıtların oranıdır.
  - Test kümesi eğitim kümesinden ayrı olmalıdır; aynı veri kullanılırsa model sonucu ezberlemiş olur (overfit).
- Eğitim/test ayırma ve çapraz doğrulama
  - Tek bir veri kümesi belli bir oranla (%70-%30, %60-%40, %66-%33, %80-%20 gibi) bölünür; standart bir oran yoktur, veriye bağlıdır.
  - Veriyi sırayla (ilk kısım eğitim, son kısım test) bölmek tehlikelidir: örneğin eğitim kısmında yalnız "yes" sınıfı varsa model "no" sınıfını hiç görmez ve test hatası çok yüksek olur.
  - Rastgele örnekleme: satırlar 1'den N'ye numaralanır ve rastgele numaralar seçilir. Seçen kişi o satırın özniteliklerini ve sınıfını bilmediği için belirli bir sınıfa yanlılık olasılığı azalır, ama sıfır olmaz.
  - k-katlı çapraz doğrulama (k = 3, 5, 10 vb.): veri k parçaya bölünür; her turda bir parça test, kalanlar eğitimdir. 5-katlıda her turda %80 eğitim, %20 test kullanılır.
  - Tahtadaki 5-katlı örnek doğrulukları: %90, %80, %85, %70, %75; beklenen doğruluk bunların ortalaması olan %80'dir (ekrandan, 00:40:00).
- Sınıflandırma teknikleri (ekrandan, 00:25:00 sonraki slayt)
  - Kural tabanlı yöntemler, bellek tabanlı akıl yürütme, uzaklık/benzerlik tabanlı yöntemler (en yakın komşu), karar ağacı tabanlı yöntemler, olasılıksal yöntemler (Naive Bayes, Bayes inanç ağları), destek vektör makineleri, yapay sinir ağları, topluluk yöntemleri (bagging, boosting; Random Forest, AdaBoost, CatBoost, XGBoost). Ayrıca stacking'den söz edildi.
- k-En Yakın Komşu (k-NN)
  - Fikir: "Ördek gibi yürüyor ve ördek gibi ses çıkarıyorsa büyük olasılıkla ördektir." (ekrandan, 00:30:00). Hocanın Türkçe benzetmesi: "Bana arkadaşını söyle, sana kim olduğunu söyleyeyim."
  - Test kaydının eğitimdeki bütün kayıtlara uzaklığı hesaplanır, en yakın k kayıt seçilir, çoğunluk sınıfı atanır.
  - Gereken üç şey: etiketli kayıt kümesi, bir uzaklık ölçüsü (Öklid, Manhattan, kosinüs vb.), k değeri (ekrandan, 01:05:00).
  - Bütün eğitim kümesini kullanmak yerel bilgiyi yok eder: her yeni örnek için sonuç hep çoğunluk sınıfı olur. Bu yüzden komşuluk (yerellik) önemlidir.
  - Öklid uzaklığı: $d(p,q) = \sqrt{\sum_i (p_i - q_i)^2}$ (ekrandan, 01:15:00). Uzaklık büyüdükçe benzerlik azalır; ters ilişki vardır.
  - Uzaklık ağırlıklı oylama: yakın komşunun etkisi daha büyük olmalıdır; slayttaki ağırlık $w = 1/d^2$.
  - Her komşunun katkısı ağırlığı ile benzerliğinin çarpımıdır.
- k seçimi (ekrandan, 01:25:00)
  - k çok küçükse aykırı değerlere duyarlıdır; k çok büyükse komşuluk diğer sınıfların elemanlarını içerir ve hata artar.
  - İki sınıfta eşitlik olmasın diye k genellikle tek sayı seçilir.
  - k bir hiperparametredir; kesin kuralı yoktur. Veri eğitim, doğrulama (validation) ve test olarak üçe ayrılır; farklı k değerleri doğrulama kümesinde denenir, en iyisi seçilir, gerçekçi başarı test kümesinde ölçülür.
- Normalizasyon
  - Yaş (0-140) ile maaş (0-1 milyon) gibi farklı ölçekli öznitelikler uzaklığa doğrudan girerse büyük ölçekli öznitelik uzaklığı belirler.
  - Modellemeden önce bütün veriye normalizasyon uygulanmalıdır; bu yalnız k-NN için değil bütün algoritmalar için geçerlidir.
- Öklid uzaklığının sorunları ve kosinüs benzerliği (ekrandan, 01:35:00)
  - Yüksek boyutlu uzayda boyutluluk laneti (curse of dimensionality) vardır ve Öklid uzaklığı mantığa aykırı sonuç verebilir.
  - Slayttaki örnek: `111111111110` ile `011111111111` arasındaki uzaklık, `100000000000` ile `000000000001` arasındaki uzaklığa eşittir: ikisi de $\sqrt{2} \approx 1.4142$. Oysa ilk çift çok benzer, ikinci çiftin hiç ortak 1'i yoktur.
  - Kosinüs benzerliği: $\cos(P_1,P_2) = \dfrac{P_1 \cdot P_2}{\lVert P_1 \rVert \, \lVert P_2 \rVert}$. Açı 0° iken 1, 90° (ortogonal) iken 0'dır.
  - Tahtadaki hesapta ilk çift için $5/6 \approx 0.83$, ikinci çift için $0$ bulundu. Tahtada her birinde altı tane 1 bulunan, beşi ortak daha kısa vektörler kullanıldı. <!-- BELİRSİZ: tahtadaki vektörlerin tam uzunluğu karede okunmuyor. -->
  - Ders sonrası not: Slayttaki 12 bitlik vektörler için kosinüs benzerliği $10/11 \approx 0.91$ olur (python ile kontrol edildi); $5/6$ tahtadaki kısa vektörlere aittir.
- k-NN tembel öğrenicidir (ekrandan, 01:50:00)
  - Başta bir model kurmaz; her yeni test kaydı geldiğinde bütün eğitim kayıtlarına uzaklık hesaplamak zorundadır. Eğitim kümesi büyükse bu maliyetlidir. Karar ağacı gibi yöntemlerde test kaydı yalnız modelle karşılaştırılır.
- Karar ağaçları
  - XGBoost, CatBoost, gradient boosting, AdaBoost gibi boosting algoritmaları arka planda karar ağacı mantığını kullanır.
  - Kök ve iç düğümler öznitelikleri, yapraklar sınıf etiketlerini temsil eder. Kökten başlanır, yaprağa varana kadar kararlar izlenir.
  - Aynı veriden, eğitim kümesinin rastgele seçilmesi nedeniyle farklı ağaçlar çıkabilir.
  - Modeli test verisine uygulama örneği (ekrandan, 02:00:00): Refund = No, Marital Status = Married, Taxable Income = 80K kaydı için Refund düğümünden "No" dalına, MarSt düğümünden "Married" dalına gidilir ve yaprak "NO" (hile yapmaz) olur; gelir özniteliğine bakmaya gerek kalmaz.
  - Algoritmalar: Hunt, CART, ID3, C4.5, SLIQ, SPRINT; aralarındaki farklar küçüktür (entropi, Gini ya da sınıflandırma hatası kullanırlar).
- Hunt algoritması (ekrandan, 02:05:00 ve 02:10:00)
  - Düğüm saf (homojen) değilse başka bir öznitelikle bölünür; saf ise bölme durur.
  - Tahtadaki örnek: 10 yes, 10 no (hata %50) → ilk bölmede 9 yes/2 no ve 1 yes/8 no → ilk dal ikinci öznitelikle 8 yes/0 no ve 1 yes/2 no olarak bölünür.
  - Slayttaki 10 kayıtlık vergi verisiyle ağaç: Refund = Yes → Don't Cheat; Refund = No ve Married → Don't Cheat; Refund = No ve Single/Divorced → Taxable Income < 80K ise Don't Cheat, ≥ 80K ise Cheat.
  - Karar ağaçları kategorik, sıralı (ordinal), nominal, ayrık ve sürekli öznitelikleri kullanabilir; ikili ya da çok yollu bölme yapabilir.
- En iyi bölmenin seçilmesi (ekrandan, 02:15:00)
  - Bölmeden önce 10 kayıt C0, 10 kayıt C1. Üç aday: Own Car (6/4, 4/6), Car Type (Family 1/3, Sports 8/0, Luxury 1/7), Student ID (20 dal, her dalda tek kayıt).
  - Student ID her dalı saf yapar ama genelleme yoktur; benzersiz kimlik öznitelikleri (TC kimlik no, hesap no, birincil anahtar) tahminde kullanılmaz, ön işlemede silinir.
  - Doğru tahmin oranı: Own Car ile %60, Car Type ile $(3+8+7)/20 = 18/20 = $ %90; Car Type en iyi bölmedir. Ders sonrası not: altyazıda genel oran "%91" diye geçiyor; hesap %90 verir (python ile kontrol edildi).
- Gini indeksi (ekrandan, 02:30:00)
  - $GINI(t) = 1 - \sum_j [p(j \mid t)]^2$; $p(j \mid t)$, t düğümünde j sınıfının göreli sıklığıdır.
  - En büyük değer $1 - 1/n_c$ (sınıflar eşit dağılmışsa), en küçük değer 0'dır (bütün kayıtlar tek sınıfta).
  - Örnekler: (0, 6) → 0.000; (1, 5) → 0.278; (2, 4) → 0.444; (3, 3) → 0.500.

## Hocanın Özellikle Vurguladığı Kısımlar

- Test kümesi eğitimden ayrı olmalı
  - Model eğitimde gördüğü veriyle test edilirse sonucu ezberlemiş olur ve ölçülen başarı gerçeği yansıtmaz.
- Rastgele örnekleme ve çapraz doğrulama
  - Veriyi sırayla bölmek bir sınıfın eğitimde hiç görülmemesine yol açabilir. Gerçekçi bir başarı beklentisi için çapraz doğrulamanın ortalaması kullanılır; tek bir şanslı ya da şanssız bölme yanıltıcıdır.
- Veri normalizasyonu kritiktir
  - Normalizasyon yapılmazsa büyük ölçekli öznitelikler veriye baskın gelir. Bu bütün algoritmalar için geçerlidir.
- k seçimi
  - Ne çok küçük ne çok büyük olmalı; tek sayı tercih edilir; doğrulama kümesinde denenerek bulunur.
- Benzersiz öznitelikler tahminde kullanılmaz
  - Herkes için farklı olan bir öznitelik genelleme sağlamaz, tahminin amacı genellenebilir kararlar vermektir.

## Kısa Tekrar Notları

- Sınıflandırma kategorik etiket, regresyon sürekli değer tahmin eder.
- İki aşama: eğitim (induction) ve test (deduction). Test kümesi ayrı tutulur.
- Bölme oranı sabit değildir; rastgele örnekleme yanlılığı azaltır.
- k-katlı çapraz doğrulama: her parça bir kez test olur, doğrulukların ortalaması alınır (örnekte %80).
- k-NN: uzaklık ölçüsü + k + etiketli veri; çoğunluk oyu; ağırlık $w = 1/d^2$.
- Öklid: $\sqrt{\sum (p_i - q_i)^2}$; kosinüs: nokta çarpım / uzunlukların çarpımı.
- Öklid yüksek boyutta yanıltıcı olabilir; ikili vektörlerde kosinüs daha anlamlıdır.
- k-NN tembel öğrenicidir: tahmin anında bütün eğitim kümesine uzaklık hesaplar.
- Karar ağacında iç düğüm = öznitelik, yaprak = sınıf.
- Hunt: saf olmayan düğüm bölünür, saf düğümde durulur.
- Gini: 0 saf düğüm, iki sınıfta en fazla 0.5.

## Detaylı Açıklamalar

- Sınıflandırmada model, eğitim kümesindeki etiketlerden yararlanarak öznitelikler ile sınıf arasındaki ilişkiyi bir fonksiyon olarak öğrenir. Bu fonksiyon daha sonra test kümesindeki ya da gerçek hayattaki görülmemiş kayıtlara uygulanır. Hocanın ızgara örneğinde bir hücredeki örneklerin çoğu normal olduğu için o hücreye düşen yeni bir örneğin normal sayılması en olası doğru tahmindir; örneği olmayan hücrelerde ise model tahmin yapsa da bu bir zar atmaktan farksızdır. Bu nedenle model çok hata yapıyorsa eğitim verisinin çeşitliliğini artırmak gerekir.
- Eğitim ve test kümeleri tek bir veri kümesinden ayrılır. Sıralı bölmede bir sınıfın eğitimde hiç bulunmaması mümkündür; rastgele seçim bu yanlılığı azaltır. Çapraz doğrulamada her parça bir kez test kümesi olur. Tahtadaki örnekte beş katın doğrulukları %90, %80, %85, %70 ve %75'tir; gerçek hayatta beklenecek doğruluk tek bir kattaki değer değil, ortalama olan %80'dir.
- k-NN'de bir kaydın komşuları uzaklıkla belirlenir. Tahtadaki örnekte kişiler yaş, medeni durum (0/1), eğitim düzeyi (ilkokul 1, ortaokul 2, lise 3, üniversite 4 gibi kodlanmış) ve maaş öznitelikleriyle vektöre çevrildi; ilk iki kayıt $P_1 = (19, 0, 4, 5000)$ ve $P_2 = (25, 1, 5, 10000)$ olarak alındı ve $d(P_1,P_2) = \sqrt{(19-25)^2 + (0-1)^2 + (4-5)^2 + (5000-10000)^2}$ yazıldı. <!-- BELİRSİZ: üçüncü kaydın (P3) değerleri altyazıda bozuk, tahta karede okunmuyor. --> Bu hesapta maaş farkı diğer bütün farkları ezdiği için normalizasyon gereklidir.
- Öklid uzaklığı yalnız büyüklük farkına baktığı için ikili ve yüksek boyutlu vektörlerde yanıltıcı olabilir: neredeyse aynı iki vektör ile hiç ortak yanı olmayan iki vektör aynı uzaklıkta çıkabilir. Kosinüs benzerliği vektörler arasındaki açıya bakar: ortak bileşenleri çok olan vektörlerde 1'e yakın, ortogonal vektörlerde 0 olur.
- Karar ağacı eğitildikten sonra test kaydı yalnız ağaçla karşılaştırılır; bu yüzden tahmin hızlıdır. Hunt algoritması saflığa bakarak düğümleri böler. En iyi bölmeyi seçerken hem saflık hem genellenebilirlik gerekir; Gini indeksi saflığın sayısal ölçüsüdür ve bir sonraki derste devam edileceği söylendi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
