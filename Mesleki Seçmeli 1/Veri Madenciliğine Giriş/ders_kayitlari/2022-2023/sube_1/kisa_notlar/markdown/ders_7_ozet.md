# Ders 7 Çalışma Özeti

<!-- BELİRSİZ: Ders büyük ölçüde İngilizce anlatıldı; altyazının Türkçe kısımlarının çoğu anlamsız Whisper tekrarlarından oluşuyor. Bu yerlerdeki içerik slayt ve çizim karelerinden tamamlandı. -->

## Genel Konular

- En iyi bölmenin seçilmesi (ekrandan, 00:05:00)
  - Bölmeden önce 10 kayıt sınıf 0 (C0), 10 kayıt sınıf 1 (C1) vardır. Üç aday test: A "Own Car?" (Yes: C0=6, C1=4; No: C0=4, C1=6), B "Car Type?" (Family: 1/3, Sports: 8/0, Luxury: 1/7), C "Student ID?" (20 dal, her yaprakta tek kayıt).
  - C her kaydı ayrı bir yaprağa koyar; yapraklar tamamen saftır ama genelleme yoktur. Herkes tekil olunca bilinmeyen bir kayıt için tahmin yapmanın anlamı kalmaz.
  - A saflığı biraz artırır ama B'deki kadar değil. Aranan, alt düğümleri en homojen yapan özniteliktir.
- Kirlilik (impurity) ölçüleri: Gini, entropi, yanlış sınıflandırma hatası
  - Gini: $GINI(t) = 1 - \sum_j [p(j \mid t)]^2$; $p(j \mid t)$, $t$ düğümünde $j$ sınıfının göreli sıklığıdır (ekrandan, 00:15:00).
  - Entropi: $Entropy(t) = -\sum_j p(j \mid t)\log_2 p(j \mid t)$ (ekrandan, 00:35:00).
  - Yanlış sınıflandırma hatası: $Error(t) = 1 - \max_i P(i \mid t)$.
  - Üçü de saf düğümde 0'dır. İki sınıflı problemde en yüksek değer sınıflar eşit dağıldığında görülür: entropi 1, Gini ve hata 0.5.
- Bilgi kazancı (information gain)
  - Kazanç = bölmeden önceki kirlilik (ebeveyn, $M_0$) − bölmeden sonraki birleşik kirlilik. Her öznitelik için hesaplanır; kazancı en büyük olan seçilir.
  - Ebeveynin kirliliği bütün öznitelikler için aynıdır; farkı alt düğümler yaratır.
  - Alt düğümlerin kirliliği aritmetik ortalamayla değil, kayıt sayısına göre ağırlıklı ortalamayla birleştirilir.
- Sürekli özniteliklerde eşik seçimi (ekrandan, 00:30:00)
  - Değerler sıralanır, ardışık değerlerin ortalarına aday eşikler konur, her eşik için iki taraflı sayım matrisi ve Gini hesaplanır, en küçük Gini veren eşik seçilir.
  - Her değer için veriyi baştan taramak hesap açısından verimsizdir; sıralayıp tek geçişte sayımları güncellemek daha verimlidir.
- Ağaç büyütmeyi ne zaman durdurmalı: aşırı uyum (overfitting) ve eksik uyum (underfitting)
  - Ağaç büyüdükçe eğitim hatası düşmeye devam eder, test hatası bir noktadan sonra yükselir; aradaki boşluk aşırı uyumu gösterir (ekrandan, 00:45:00 ve 01:10:00).
  - Eksik uyum: model çok basittir, eğitim ve test hataları birlikte yüksektir.
  - Aşırı uyumun nedenleri: gürültü (karar sınırı gürültülü noktaya göre bozulur) ve yetersiz örnek.
- Genelleme hatasının tahmini: iyimser ve kötümser yaklaşım
  - İyimser yaklaşım: test hatası eğitim hatasına eşit varsayılır.
  - Kötümser yaklaşım: her yaprak düğüm için hataya 0.5 ceza eklenir.
- Ön budama (pre-pruning) ve son budama (post-pruning)
  - Ön budama: en büyük derinlik, en az bölme/yaprak örnek sayısı gibi parametrelerle ağaç erken durdurulur; düğüm tamamen saf olmak zorunda değildir.
  - Durma koşulları: bütün örnekler aynı sınıfta, bütün öznitelik değerleri aynı, örnek sayısı eşiğin altında, sınıf dağılımı özniteliklerden bağımsız ($\chi^2$ testi), bölme Gini ya da bilgi kazancını iyileştirmiyor (ekrandan, 01:20:00).
  - Son budama: ağaç tam büyütülür, sonra alt ağaçlar kesilir. MDL ve maliyet-karmaşıklık budaması (cost-complexity pruning, `ccp_alpha`) örnek olarak verildi.
- Minimum tanım uzunluğu (MDL) (ekrandan, 01:20:00)
  - $Cost(Model, Data) = Cost(Data \mid Model) + Cost(Model)$. Maliyet, kodlama için gereken bit sayısıdır; en az maliyetli model aranır.
  - $Cost(Data \mid Model)$ yanlış sınıflandırma hatalarını, $Cost(Model)$ düğüm sayısını ve bölme koşullarının kodlanmasını içerir.
- Eksik değerlerin ele alınması (ekrandan, 01:40:00)
  - Eksik değer kirlilik hesabını, kayıtların alt düğümlere dağıtılmasını ve test kaydının sınıflandırılmasını etkiler.
  - Değeri bilinmeyen kayıt, bilinen kayıtların dağılımına göre ağırlıklandırılıp iki dala da dağıtılır.
- Olasılığa dayalı sınıflandırma: Bayes teoremi ve Naive Bayes
  - Koşullu olasılık ve Bayes teoremi: $P(C \mid A) = \dfrac{P(A \mid C)P(C)}{P(A)}$ (ekrandan, 01:50:00).
  - Naive Bayes öznitelikleri sınıf verildiğinde bağımsız sayar: $P(A_1,\dots,A_n \mid C_j) = \prod_i P(A_i \mid C_j)$. Kayıt, $P(C_j)\prod_i P(A_i \mid C_j)$ değerini en büyük yapan sınıfa atanır.
  - Kategorik özniteliklerde olasılıklar sayımla, sürekli özniteliklerde ayrıklaştırmayla ya da normal dağılım varsayımıyla hesaplanır.
  - Bir koşullu olasılık 0 olursa çarpımın tamamı 0 olur; çözüm Laplace düzeltmesi ya da m-tahmini.

## Hocanın Özellikle Vurguladığı Kısımlar

- Tekil kimlik gibi öznitelikler yanıltıcıdır
  - Öğrenci numarası gibi her kayıtta farklı olan bir öznitelik yaprakları tamamen saf yapar ama hiç genelleme sağlamaz; amaç, bilinmeyen kayıtlar için genellenebilir bir dağılım bulmaktır.
- Ağırlıklı ortalama
  - Alt düğümlerin Gini ya da entropisi birleştirilirken aritmetik ortalama değil, her dalın kayıt oranına göre ağırlıklı ortalama kullanılır.
- Üç ölçünün farkı
  - Hata doğrusal, Gini polinom (karesel), entropi logaritmik bir fonksiyondur. Gini ve entropi sınıf dağılımındaki değişime daha duyarlıdır; sonuçta üçü genelde aynı ya da çok yakın sonuç verir. C4.5 entropi kullanır; güncel kütüphanelerde ölçüt bir parametreyle seçilir.
- Genellenebilirlik ve basit model
  - Sonuçları benzer iki modelden daha basit olanı seçilmelidir (Occam ilkesi); karmaşık modeller aşırı uyuma daha yatkındır.
  - Eğitim ile test başarımı arasındaki boşluk kabaca %5'i geçerse aşırı uyumdan şüphelenilir (hoca kesin bir sınır olmadığını belirtti).
- Karar ağaçlarının yorumlanabilirliği
  - Sinir ağlarında modelin neden bir karar verdiğini açıklamak zordur; karar ağacı kuralları doğrudan okunur. Tek ağaç çok doğru olmasa da bagging ve boosting gibi topluluk yöntemleri ağaçlarla çok yüksek başarıya ulaşır.
- Naive Bayes'in güçlü yanları
  - Gürültüye dayanıklıdır, çünkü öznitelik değerlerinin kendisini değil olasılıklarını kullanır; seyrek görülen aykırı değerler sonucu az etkiler.
  - Hesap maliyeti düşüktür: olasılıklar veri bir kez taranarak bulunur, büyük veri kümelerinde ve metin (spam) sınıflandırmada verimlidir.
  - Sınıflar karşılaştırılırken olasılıkların mutlak değeri değil büyüklük sırası önemlidir.

## Kısa Tekrar Notları

- Gini (C1, C2 sayıları): (0,6) → 0.000; (1,5) → 0.278; (2,4) → 0.444; (3,3) → 0.500 (ekrandan, 00:15:00).
- Entropi: (0,6) → 0; (1,5) → 0.65; (2,4) → 0.92; (3,3) → 1.
- Yanlış sınıflandırma hatası: (0,6) → 0; (3,3) → 0.5.
- İkili bölme örneği: N1 (5,2) Gini 0.408, N2 (1,4) Gini 0.320; ağırlıklı Gini $\frac{7}{12}\cdot0.408 + \frac{5}{12}\cdot0.320 = 0.371$ (ekrandan, 00:25:00).
- Kazanç = ebeveyn kirliliği − alt düğümlerin ağırlıklı kirliliği; en büyük kazanç seçilir.
- Sürekli öznitelik: sırala, ara noktaları dene, en küçük Gini'li eşiği seç (Taxable Income örneğinde 97, Gini 0.300).
- Kötümser hata: (hata sayısı + 0.5 × yaprak sayısı) / kayıt sayısı.
- Son budama örneği: bölme öncesi kötümser hata 10.5/30, sonrası 11/30 → budanır (ekrandan, 01:25:00).
- MDL: $Cost(Data \mid Model) + Cost(Model)$ en küçük olan model.
- Bayes: $P(C \mid A) = P(A \mid C)P(C)/P(A)$; menenjit örneği 0.0002.
- Naive Bayes: $P(C)\prod_i P(A_i \mid C)$ en büyük sınıf seçilir.
- Normal dağılım: $P(A_i \mid c_j) = \frac{1}{\sqrt{2\pi\sigma_{ij}^2}} e^{-\frac{(A_i-\mu_{ij})^2}{2\sigma_{ij}^2}}$.
- Sıfır olasılık sorunu: Laplace $\frac{N_{ic}+1}{N_c+c}$, m-tahmini $\frac{N_{ic}+mp}{N_c+m}$.

## Detaylı Açıklamalar

- Bölme ölçütünün mantığı
  - Bölme öncesinde düğüm heterojense, bölmeden sonra alt düğümlerde homojenliği en çok artıran öznitelik seçilir. "Student ID" testi 20 dal üretir ve her yaprakta yalnız bir kayıt (1/0 ya da 0/1) bulunur. Doğruluk görünüşte tamdır ama model yalnız eğitim kayıtlarını ezberlemiştir; yeni bir kimlik numarası için hiçbir şey söyleyemez. "Car Type" testinde Sports dalı tamamen C0 (8/0), Luxury dalı neredeyse tamamen C1 (1/7) olduğu için bu test "Own Car" testinden (6/4 ve 4/6) daha iyidir.
- Gini hesabı adım adım
  - 10 evet, 10 hayır olan kök düğüm: $1 - (1/2)^2 - (1/2)^2 = 0.5$. Bölmeden sonra 8 hayır ve 12 evet içeren bir düğüm: olasılıklar $8/20 = 2/5$ ve $12/20 = 3/5$; $1 - 4/25 - 9/25 = 12/25 = 0.48$ (ekrandan, 00:20:00).
  - Ebeveyni (6,6) olan ikili bölmede N1 = (5,2) ve N2 = (1,4): $Gini(N1) = 1 - (5/7)^2 - (2/7)^2 = 0.408$, $Gini(N2) = 1 - (1/5)^2 - (4/5)^2 = 0.320$. Aritmetik ortalama 0.364 olurdu, ama sol dalda 7, sağ dalda 5 kayıt olduğu için ağırlıklı ortalama $\frac{7}{12}\cdot0.408 + \frac{5}{12}\cdot0.320 = 0.371$ alınır. Ebeveynin Gini'si 0.5 olduğundan bölme kirliliği düşürmüştür.
  - Sonraki slaytta kategorik "CarType" özniteliği için çok yollu bölmenin Gini'si 0.393, iki yollu {Sports, Luxury} | {Family} bölmesinin 0.400, {Sports} | {Family, Luxury} bölmesinin 0.419 olduğu gösteriliyor (ekrandan, 00:25:00).
- Sürekli öznitelik örneği (ekrandan, 00:30:00)
  - "Taxable Income" değerleri sıralanır: 60, 70, 75, 85, 90, 95, 100, 120, 125, 220 (sınıflar: No, No, No, Yes, Yes, Yes, No, No, No, No). Aday eşikler 55, 65, 72, 80, 87, 92, 97, 110, 122, 172, 230 olur. Her eşik için "≤" ve ">" taraflarındaki Yes/No sayıları çıkarılır ve ağırlıklı Gini hesaplanır: 0.420, 0.400, 0.375, 0.343, 0.417, 0.400, 0.300, 0.343, 0.375, 0.400, 0.420. En küçük değer 97 eşiğinde (0.300) çıkar.
  - Bir öğrencinin sorusu üzerine hoca, bütün değerler tekil olduğunda $n$ farklı değer için $n$ kez hesap yapılacağını, bunun yalnız çok sayıda tekil değer olduğunda sorun olduğunu açıkladı.
- Entropi ve yanlış sınıflandırma hatası
  - (0,6) için $P(C1) = 0$, $P(C2) = 1$; $-0\log 0 - 1\log 1 = 0$. (1,5) için $-(1/6)\log_2(1/6) - (5/6)\log_2(5/6) = 0.65$; (2,4) için 0.92; (3,3) için 1 (ekrandan, 00:35:00).
  - Hata: (0,6) için $1 - \max(0, 1) = 0$; (3,3) için $1 - \max(1/2, 1/2) = 1/2$.
  - Bilgi kazancı (ID3 ve C4.5'te kullanılır): $GAIN_{split} = Entropy(p) - \sum_{i=1}^{k}\frac{n_i}{n}Entropy(i)$. Dezavantajı, çok sayıda küçük ama saf bölmeye yönelmesidir (ekrandan, 00:35:00, sonraki slayt önizlemesi).
- Aşırı uyum ve genelleme hatası
  - Hocanın örneği: "evli ve şu kadar maaş alan müşteri krediyi öder" genellenebilir bir kuraldır; "evli, şu semtte oturan, şu kadar kazanan ve üçüncü katta yaşayan" kuralı ise çok özeldir. Ağaç bu tür özel kurallara kadar büyütülürse eğitim hatası sürekli düşer ama test hatası bir noktadan sonra artar.
  - Aşırı uyumu azaltmak için öneriler: daha çok veri, gürültüyü temizleme, modeli basitleştirme (düzenlileştirme, regularization), karar ağacında budama.
  - Genelleme hatası örneği: 1000 kayıtlık eğitim kümesinde 30 yapraklı bir ağaç 10 hata yapıyor. İyimser tahmin $10/1000 = \%1$; kötümser tahmin $(10 + 30\times0.5)/1000 = 25/1000 = \%2.5$.
- Maliyet-karmaşıklık budaması
  - `ccp_alpha` bir düzenlileştirme parametresidir. Çok küçük değerlerde eğitim doğruluğu %100, test doğruluğu yaklaşık %80'dir (aşırı uyum). Değer büyüdükçe model sadeleşir ve iki eğri yaklaşır; hocanın gösterdiği grafikte uygun değer 0.015 civarındaydı. <!-- BELİRSİZ: grafik karesi okunmadı; değerler altyazıdan. -->
- Son budama örneği (ekrandan, 01:25:00)
  - Düğümde 20 Yes, 10 No var: bölme öncesi eğitim hatası 10/30, kötümser hata $(10 + 0.5)/30 = 10.5/30$.
  - A özniteliğiyle dört dala bölünür: (8,4), (3,4), (4,1), (5,1) (Yes, No). Bölme sonrası hata $4 + 3 + 1 + 1 = 9$, yani 9/30; kötümser hata $(9 + 4\times0.5)/30 = 11/30$. 11/30 > 10.5/30 olduğu için bölme budanır.
- Eksik değer örneği (ekrandan, 01:35:00 ve 01:40:00)
  - 10 kayıtta 3 Yes, 7 No var; ebeveyn entropisi $-0.3\log_2 0.3 - 0.7\log_2 0.7 = 0.88$. Refund değeri bilinen 9 kayıtta Refund=Yes dalı (0 Yes, 3 No) entropisi 0, Refund=No dalı (2 Yes, 4 No) entropisi 0.918. Alt düğümlerin entropisi yaklaşık 0.55 olarak verildi; entropi 0.88'den düştüğü için bölme iyidir.
  - 10. kayıt (Refund bilinmiyor, Class=Yes) sol dala 3/9, sağ dala 6/9 ağırlıkla dağıtılır: sol dalda Class=Yes sayısı $0 + 3/9$, sağ dalda $2 + 6/9$ olur.
  - Yeni bir kayıtta Marital Status bilinmiyorsa, Married ağırlığı $3.67/6.67$, {Single, Divorced} ağırlığı $3/6.67$ alınır ve kayıt iki yola bu oranlarla gönderilir.
- Bayes teoremi ve menenjit örneği (ekrandan, 01:50:00)
  - $P(A, C) = P(A \mid C)P(C) = P(C \mid A)P(A)$ eşitliğinden Bayes teoremi elde edilir.
  - Menenjit hastalarının %50'sinde boyun tutulması görülür; herhangi bir hastanın menenjit olma olasılığı 1/50000; boyun tutulması oranı 1/20. Boyun tutulmasıyla gelen hasta için $P(M \mid S) = \frac{0.5 \times 1/50000}{1/20} = 0.0002$. Bu değer küçük görünse de temel orana (1/50000) göre 10 kat yüksektir; hastalık ağır olduğu için bu artış önemlidir.
- Naive Bayes örnekleri
  - Kredi örneği (ekrandan, 02:20:00): test kaydı $X = (Refund = No, Married, Income = 120K)$. $P(X \mid No) = \frac{4}{7}\cdot\frac{4}{7}\cdot0.0072 = 0.0024$; $P(X \mid Yes) = 1 \cdot 0 \cdot 1.2\times10^{-9} = 0$. $P(X \mid No)P(No) > P(X \mid Yes)P(Yes)$ olduğundan sınıf No'dur.
  - Gelir için normal dağılım: Class=No'da ortalama 110, varyans 2975; $P(Income = 120 \mid No) = \frac{1}{\sqrt{2\pi}\cdot54.54}e^{-\frac{(120-110)^2}{2\cdot2975}} = 0.0072$.
  - Memeli örneği (ekrandan, 02:25:00): yeni hayvan doğurur, uçamaz, suda yaşar, bacağı yoktur. $P(A \mid M) = \frac{6}{7}\cdot\frac{6}{7}\cdot\frac{2}{7}\cdot\frac{2}{7} = 0.06$, $P(A \mid N) = \frac{1}{13}\cdot\frac{10}{13}\cdot\frac{3}{13}\cdot\frac{4}{13} = 0.0042$; öncül olasılıklarla $0.06\cdot\frac{7}{20} = 0.021 > 0.0042\cdot\frac{13}{20} = 0.0027$, sınıf memelidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
