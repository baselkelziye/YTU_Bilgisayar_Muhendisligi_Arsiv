# Ders 6 Çalışma Özeti: Naive Bayes, K-En Yakın Komşu ve Dengesiz Veri Problemi

## Genel Konular

- Koşullu olasılık ve Bayes teoremi
  - Koşullu olasılık: $P(Y \mid X) = \dfrac{P(X, Y)}{P(X)}$; aynı şekilde $P(X \mid Y) = \dfrac{P(X, Y)}{P(Y)}$.
  - Bayes teoremi: $P(Y \mid X) = \dfrac{P(X \mid Y)\,P(Y)}{P(X)}$.
  - Menenjit örneği: menenjit vakalarının %50'sinde ense sertliği görülür, $P(M) = 1/50000$, $P(S) = 1/20$. Ense sertliği olan birinin menenjit olma olasılığı $P(M \mid S) = \dfrac{0.5 \times 1/50000}{1/20} = 0.0002$ (ekrandan, 00:15:00). Yani genel olasılık 50 binde 1 iken bu belirti varken 10 binde 2'ye çıkar.
- Bayes teoreminin sınıflamada kullanılması
  - Test örneğinin bütün öz nitelikleri ($X_1, \dots, X_d$) bilinir, sınıf etiketi bilinmez. Her sınıf için $P(Y_j \mid X)$ hesaplanır, en büyüğü seçilir.
  - Karar ağacı tüm eğitim verisinden bir model kurar; Naive Bayes her test örneği için hesabı yeniden yapar.
- Naive Bayes sınıflayıcı
  - Varsayım: sınıf verildiğinde öz nitelikler birbirinden bağımsızdır (koşullu bağımsızlık).
  - $P(X_1, \dots, X_d \mid Y_j) = P(X_1 \mid Y_j)\,P(X_2 \mid Y_j) \cdots P(X_d \mid Y_j)$ (ekrandan, 00:30:00).
  - Yeni örnek, $P(Y_j)\prod_i P(X_i \mid Y_j)$ en büyük olan $Y_j$ sınıfına atanır.
  - Payda $P(X)$ bütün sınıflarda aynı olduğu için hesaplanmaz. Bu yüzden bulunan değerler gerçek olasılık değildir, yalnız karşılaştırma içindir.
- Olasılıkların veriden kestirilmesi
  - Kategorik öz nitelik: $P(X_i = v \mid Y_k)$ = $Y_k$ sınıfında $X_i = v$ olan örnek sayısı / $Y_k$ sınıfındaki örnek sayısı.
  - Sürekli öz nitelik için iki yol:
    - Ayrıklaştırma (discretization): değer aralıklara bölünür, aralık değeriyle (ör. düşük/orta/yüksek gelir) değiştirilir.
    - Olasılık yoğunluğu kestirimi: öz niteliğin normal dağıldığı varsayılır, her sınıf için ortalama ve varyans veriden kestirilir.
  - Normal dağılım: $P(X_i \mid Y_j) = \dfrac{1}{\sqrt{2\pi\sigma_{ij}^2}}\, e^{-\frac{(X_i - \mu_{ij})^2}{2\sigma_{ij}^2}}$; her (öz nitelik, sınıf) çifti için ayrı bir dağılım (ekrandan, 00:50:00).
- Kredi verisi örneği (10 kayıt, öz nitelikler Refund, Marital Status, Taxable Income; sınıf Evade)
  - Test örneği: $X = (\text{Refund} = \text{No}, \text{Divorced}, \text{Income} = 120K)$.
  - $P(\text{Yes}) = 3/10$, $P(\text{No}) = 7/10$.
  - No sınıfı: $P(\text{Refund=No} \mid \text{No}) = 4/7$, $P(\text{Divorced} \mid \text{No}) = 1/7$, gelir için ortalama 110, varyans 2975, $P(\text{Income}=120 \mid \text{No}) = 0.0072$.
  - Yes sınıfı: $P(\text{Refund=No} \mid \text{Yes}) = 1$, $P(\text{Divorced} \mid \text{Yes}) = 1/3$, gelir için ortalama 90, varyans 25, $P(\text{Income}=120 \mid \text{Yes}) = 1.2 \times 10^{-9}$.
  - $P(X \mid \text{No}) = 4/7 \times 1/7 \times 0.0072 = 0.0006$; $P(X \mid \text{Yes}) = 1 \times 1/3 \times 1.2\times10^{-9} = 4 \times 10^{-10}$. Sonuç: Class = No (ekrandan, 00:55:00).
- Sıfır olasılık sorunu ve Laplace düzeltmesi
  - Bir koşullu olasılık sıfırsa çarpımın tamamı sıfır olur (sıfır çarpmada yutan elemandır).
  - Tid = 7 silinmiş veri örneğinde iki sınıfta da çarpım sıfır çıkar; "Naive Bayes X'i Yes ya da No diye sınıflayamaz" (ekrandan, 01:35:00).
  - Laplace düzeltmesi (Laplace adjustment): her sınıfta her kategori sayısına 1 eklenir, olasılıklar yeni toplamlara göre hesaplanır. Alternatif olarak m-estimate de vardır, derste yalnız Laplace anlatıldı.
- Tahtada çözülen araç çalınma riski örneği
  - Veri (Age, Car Type, Risk): (25, sports, L), (20, vintage, H), (25, sports, L), (45, SUV, H), (20, sports, H), (25, SUV, H). Test örneği: age = 23, car type = truck (ekrandan, 01:20:00).
  - Yaş (sayısal): Low sınıfında ortalama 25, standart sapma 0; High sınıfında ortalama 27.5, standart sapma yaklaşık 10.31. $P(\text{age}=23 \mid H) \approx 0.035$, $P(\text{age}=23 \mid L) = 0$ kabul edildi.
  - Araç türü (kategorik): eğitim verisinde truck yok. Laplace düzeltmesiyle High: sports 2, vintage 2, SUV 3, truck 1 (toplam 8); Low: sports 3, vintage 1, SUV 1, truck 1 (toplam 6). $P(\text{truck} \mid H) = 1/8$, $P(\text{truck} \mid L) = 1/6$, $P(\text{sports} \mid L) = 3/6$.
  - Low sınıfında yaş olasılığı sıfır olduğu için sonuç High risktir.
- Memeli / memeli olmayan örneği (20 kayıt, 4 ikili öz nitelik)
  - Test örneği: Give Birth = yes, Can Fly = no, Live in Water = yes, Have Legs = no.
  - $P(A \mid M) = \frac{6}{7}\cdot\frac{6}{7}\cdot\frac{2}{7}\cdot\frac{2}{7} = 0.06$, $P(A \mid N) = \frac{1}{13}\cdot\frac{10}{13}\cdot\frac{3}{13}\cdot\frac{4}{13} = 0.0042$.
  - $P(A \mid M)P(M) = 0.06 \times 7/20 = 0.021$, $P(A \mid N)P(N) = 0.004 \times 13/20 = 0.0027$; sonuç: memeli (ekrandan, 01:40:00).
- K-en yakın komşu (KNN) sınıflayıcı
  - Örnek tabanlı (instance based) bir yöntemdir. Gereken üç şey: etiketli kayıtlar, uzaklık ölçüsü, k değeri.
  - Test örneğinin bütün eğitim örneklerine uzaklığı hesaplanır, uzaklıklar sıralanır, en yakın k komşunun çoğunluk sınıfı seçilir.
  - Öklid uzaklığı: $d(p, q) = \sqrt{\sum_i (p_i - q_i)^2}$.
  - Ağırlıklı oylama: her komşunun oyu uzaklığa göre ağırlıklandırılır, $w = 1/d^2$.
  - 1-en yakın komşu için Voronoi diyagramı: düzlemdeki her nokta en yakın eğitim örneğinin bölgesine atanır.
- KNN'de pratik konular
  - k seçimi: k çok küçükse gürültüye duyarlıdır; çok büyükse komşuluk diğer sınıfın noktalarını da içine alır. k, eğitim verisinden ayrılan bir doğrulama (validation) verisiyle seçilir.
  - Ölçekleme: boy 1.5–1.8 m, kilo 90–300 lb, gelir 10 bin–1 milyon dolar gibi farklı aralıklar uzaklığı büyük aralıklı öz niteliğin baskın olmasına yol açar; öz nitelikler başta 0–1 aralığına normalize edilir.
  - KNN tembel öğrenicidir (lazy learner): açık bir model kurmaz, sınıflama maliyetlidir.
  - Verimliliği artırma: k-d ağaçları gibi çok boyutlu erişim yöntemleri, hızlı yaklaşık benzerlik araması, LSH, yoğunlaştırma (condensing) ve düzenleme (editing).
- Dengesiz sınıf problemi (class imbalance)
  - Sınıflardan birinin örnek sayısı diğerinden çok fazladır: kredi kartı sahteciliği, ağ saldırı tespiti, üretim bandında kusurlu ürün.
  - Accuracy bu durumda tek başına uygun ölçü değildir.
  - Karışıklık matrisi (confusion matrix): satırlar gerçek sınıf, sütunlar tahmin edilen sınıf; TP, FN, FP, TN.
  - $\text{Accuracy} = \dfrac{TP + TN}{TP + TN + FP + FN}$, $\text{Precision} = \dfrac{TP}{TP + FP}$, $\text{Recall} = \dfrac{TP}{TP + FN}$, $F = \dfrac{2rp}{r + p}$.
  - Hata oranı $= 1 - \text{Accuracy}$; ayrıca özgüllük (specificity, true negative rate), false positive rate ve false negative rate gibi ölçüler vardır.
- ROC eğrisi
  - Eksenler: false positive rate (yatay) ve true positive rate (dikey). $TPR = TP/(TP+FN)$ (recall), $FPR = FP/(FP+TN)$.
  - (0,0): her şeyi negatif say; (1,1): her şeyi pozitif say; (1,0) ideal noktadır. Köşegen rastgele tahmindir, köşegenin altı tahminin gerçek sınıfın tersi olduğu anlamına gelir.
  - Eğrinin altında kalan alan 1'e ne kadar yakınsa sınıflayıcı o kadar başarılıdır.
  - ROC eğrisi çizimi (eşik tablosu) derste başlandı ama tamamlanmadı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Naive Bayes'te $P(X)$ hesaplanmaz
  - Payda iki sınıfta da aynı olduğu için yalnız payın çarpımları karşılaştırılır. Bulunan sayılar sınıfın olma olasılığı değildir, yalnız karşılaştırma içindir.
- Sürekli öz nitelikte olasılık sınıf bazında kestirilir
  - Her sınıf için ayrı ortalama ve varyans hesaplanır; dağılım formülünde test değerine bakılır.
- Laplace düzeltmesi
  - Amaç, sıfırla çarpma sorununu ortadan kaldırmaktır. Örnek sayısı yüzlerce de olsa her sayıya yine 1 eklenir. Derste yalnız Laplace anlatıldı, bilinmesi yeterli görüldü.
- KNN'de komşu sayısı
  - İki sınıflı problemde k tek seçilir (3, 5, 7), böylece oylamada eşitlik çıkmaz. Sınıf sayısı ikiden fazlaysa bu kural o kadar geçerli değildir.
- KNN'de normalizasyon
  - Öz nitelikler 0–1 aralığına getirilmezse büyük aralıklı öz nitelik uzaklığa baskın olur.
- Dengesiz veride accuracy yanıltıcıdır
  - Her şeye "No" diyen sınıflayıcı 990/1000 doğrulukla çok başarılı görünür ama azınlık sınıfındaki örneklerin hiçbirini bulamaz. Azınlık sınıfı (ör. sahte işlem) çoğu zaman en önemli sınıftır.
- Bilinmesi istenen ölçüler
  - Precision, recall ve accuracy formüllerinin ezbere bilinmesi istendi; recall'ın özellikle önemli olduğu söylendi.

## Kısa Tekrar Notları

- Bayes teoremi: $P(Y \mid X) = P(X \mid Y)P(Y)/P(X)$.
- Naive Bayes: sınıf verildiğinde öz nitelikler bağımsız varsayılır, olasılıklar çarpılır.
- Karar: $P(Y_j)\prod_i P(X_i \mid Y_j)$ en büyük olan sınıf; $P(X)$ hesaplanmaz.
- Kategorik öz nitelik: sınıf içi sayma. Sürekli öz nitelik: ayrıklaştırma ya da sınıf bazında normal dağılım.
- Sıfır olasılık çarpımı sıfırlar; Laplace düzeltmesi her sayıya 1 ekler.
- KNN: uzaklık hesapla, sırala, en yakın k komşunun çoğunluğunu al; ağırlıklı oylamada $w = 1/d^2$.
- KNN tembel öğrenicidir; k doğrulama verisiyle seçilir; öz nitelikler normalize edilir.
- Dengesiz veride accuracy yetmez; precision, recall ve F-ölçüsüne bakılır.
- ROC: TPR'ye karşı FPR; eğri altı alan 1'e yakınsa iyi; köşegen rastgele tahmin.

## Detaylı Açıklamalar

- **Naive Bayes ile kredi örneğinin çözümü.** Eğitim verisinde 10 kayıt vardır: 3 tanesi Evade = Yes (Tid 5, 8, 10), 7 tanesi No. Test kaydı Refund = No, Divorced, Income = 120K'dir. Önce sınıf olasılıkları $P(\text{Yes}) = 3/10$ ve $P(\text{No}) = 7/10$ bulunur. Yes sınıfındaki üç kaydın üçünde de Refund = No'dur, birinde medeni durum Divorced'dır; No sınıfındaki yedi kaydın dördünde Refund = No, birinde Divorced vardır. Gelir sürekli olduğu için her sınıfta ortalama ve varyans bulunur: No sınıfında gelirler 125, 100, 70, 120, 60, 220, 75 bin olup ortalama 110, örneklem varyansı 2975'tir; Yes sınıfında 95, 85, 90 bin olup ortalama 90, varyans 25'tir. Normal dağılım formülüne 120 konunca No sınıfı için $\frac{1}{\sqrt{2\pi}\,(54.54)} e^{-\frac{(120-110)^2}{2(2975)}} = 0.0072$, Yes sınıfı için $1.2\times10^{-9}$ bulunur (ekrandan, 00:50:00 ve 00:55:00). Çarpımlar $P(X \mid \text{No}) = 0.0006$ ve $P(X \mid \text{Yes}) = 4\times10^{-10}$'dur; sınıf olasılıklarıyla çarpılınca da No büyük kalır, karar Class = No'dur.
- **Neden "naive" (saf)?** Öz niteliklerin sınıf verildiğinde bağımsız olduğu varsayımı her veride doğru değildir, ama hesabı tek tek sayılabilen olasılıkların çarpımına indirir. Slaytta kol uzunluğu ve okuma becerisinin yaş verildiğinde koşullu bağımsız olması örneği geçti; hoca bu kısmı istatistik konusu olduğu için ayrıntılandırmadı.
- **Sürekli öz nitelikte küçük olasılıklar.** Bir öğrenci, gelir için bulunan olasılığın çok küçük olmasının sonucu etkileyip etkilemediğini sordu. Hoca, örnek sayısının az olmasının belirleyici olduğunu, ama aynı yöntemin iki sınıfta da kullanıldığını, bu yüzden karşılaştırmanın yine anlamlı olduğunu söyledi.
- **Laplace düzeltmesi ve araç örneği.** Test örneğindeki "truck" türü eğitim verisinde hiç yoktur. Sayma ile bulunan olasılık sıfır olur ve çarpımı sıfırlar. Laplace düzeltmesinde her sınıftaki her kategori sayısına 1 eklenir: High sınıfında 1, 1, 2, 0 sayıları 2, 2, 3, 1 olur (toplam 8), Low sınıfında 2, 0, 0, 0 sayıları 3, 1, 1, 1 olur (toplam 6). Yaş için High sınıfında ortalama 27.5, standart sapma yaklaşık 10.31'dir ve $P(\text{age}=23 \mid H) \approx 0.035$ bulunur. Low sınıfındaki iki aracın ikisi de 25 yaşında olduğu için standart sapma sıfırdır; hoca bu durumda olasılığı sıfır aldı ve bunun yalnız örneğin çok küçük olmasından kaynaklandığını, gerçek veride beklenmeyeceğini söyledi. Sonuç olarak Low sınıfının çarpımı sıfır olur ve test örneği High risk sınıfına atanır.
- **Öz nitelik ağırlıklandırma sorusu.** Bir öğrenci, çıktıya daha çok etki eden öz niteliklerin ağırlıklandırılıp ağırlıklandırılamayacağını sordu. Hoca, Naive Bayes'in bunu kendiliğinden yapmadığını, ama alan bilgisiyle (ör. gelirin medeni durumdan daha ayırt edici olduğu düşünülüyorsa) bir ağırlıklandırma eklenebileceğini ve UCI veri depolarındaki verilerle denenebileceğini söyledi.
- **KNN'in işleyişi.** İki boyutlu düzlemde pozitif ve negatif etiketli eğitim örnekleri vardır. Bilinmeyen kaydın bütün eğitim örneklerine uzaklığı hesaplanır ve sıralanır. Test örneğinin etrafına bir çember çizilip k örnek içine girene kadar büyütüldüğü düşünülebilir; çemberdeki çoğunluk sınıfı test örneğinin sınıfıdır. Örneğin 5 komşudan 4'ü pozitif, 1'i negatifse sonuç pozitiftir. Boyut sayısı arttıkça bu uzaklık hesabının maliyeti de artar.
- **Maliyeti azaltma.** Düzlem eşik değerleriyle bölgelere ayrılırsa (ör. dört bölge), test örneği yalnız kendi bölgesindeki eğitim örnekleriyle karşılaştırılır ve işlem yaklaşık dörtte birine iner. Bu fikir k-d ağaçlarının temelidir; gerçek uygulamada komşu bölgelerde de arama yapılır.
- **Dengesiz veri örnekleri.** 10 pozitif, 990 negatif örnekli bir veride TP = 10, FN = 0, FP = 10, TN = 980 olan sınıflayıcı için precision $10/20 = 0.5$, recall $10/10 = 1$, accuracy $990/1000 = 0.99$'dur (ekrandan, 02:35:00). Pozitiflerin yalnız birini bulan, ama yanlış pozitif vermeyen bir sınıflayıcıda precision %100, recall %10 olur; burada sorunu gösteren ölçü recall'dır ve F-ölçüsü belirgin biçimde düşer. Dengeli bir veride (TP = 40, FN = 10, FP = 10, TN = 40) precision, recall, F ve accuracy hepsi 0.8'dir; dengesiz bir veride (TP = 40, FN = 10, FP = 1000, TN = 4000) recall 0.8 ve accuracy yaklaşık 0.8 iken precision yaklaşık 0.04'e düşer (ekrandan, 02:40:00).
- **Ders sonrası not.** Hoca yes sınıfı çarpımını tahtaya yazarken gelir olasılığı için de 0.0072 dedi; slayttaki doğru değer yes sınıfı için $1.2\times10^{-9}$'dur (0.0072 no sınıfının değeridir). Hoca "her şeye No diyen sınıflayıcının doğruluğu %90" dedi, hemen ardından %99 dedi; doğrusu $990/1000 = \%99$'dur. Slaytta F-ölçüsü $\frac{2 \cdot 1 \cdot 0.5}{1 + 0.5} = 0.62$ yazıyor; bu kesrin değeri yaklaşık 0.67'dir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
