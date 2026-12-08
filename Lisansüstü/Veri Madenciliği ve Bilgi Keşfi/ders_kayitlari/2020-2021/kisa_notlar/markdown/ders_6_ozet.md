# Ders 6 Çalışma Özeti

## Genel Konular

- Naive Bayes uygulamasına dair hatırlatmalar
  - Nümerik öz nitelikler için olabilirlik (likelihood) değeri, normal dağılım fonksiyonunun denklemine o sınıfın ortalaması ve standart sapması verilerek hesaplanır.
  - Kategorik öz nitelikler için normal dağılım kullanılmaz; olasılık, eğitim verisi içinde sayma yoluyla bulunur. Öz niteliklerin bağımsız varsayılması hesabı kolaylaştırır.
  - Kategorik öz nitelikleri nümerikmiş gibi kullanmak ya da öz niteliklerin bir kısmını atmak sınıflama başarısını düşürür; bu beklenen bir durumdur.
  - Naive Bayes mesafeye dayalı bir yöntem olmadığından normalizasyon kritik değildir; her öz nitelik 0-1 arasında bir olasılığa dönüştürülür. Mesafeye dayalı algoritmalarda ise normalizasyon şarttır.
- Sınıflama modeli kurmanın genel yaklaşımı (ekrandan, 00:25:00)
  - Veri eğitim (training) ve test kümelerine ayrılır. Gerekirse üçüncü bir küme olarak doğrulama (validation) kümesi ayrılır; bu küme yöntemin parametrelerini seçmek için kullanılır. Test kümesi diğer ikisiyle hiç örtüşmemelidir.
  - Öğrenme algoritması eğitim kümesinden bir model çıkarır (induction); model test kümesine uygulanarak sınıf etiketleri tahmin edilir (deduction).
  - Test kümesinin gerçek etiketleri (ground truth) bilinir; tahmin edilen etiketle karşılaştırılarak başarı ölçülür.
- Karar ağaçlarının yapısı
  - Akış diyagramına benzeyen bir ağaçtır. Ara düğümler (internal node) bir öz nitelik üzerinde test yapar; yapraklar (leaf/terminal node) sınıf etiketini verir; en üstteki düğüm kök düğümdür (root node).
  - Kök düğüme ve ara düğümlere hangi öz niteliğin hangi sırayla yerleştirileceği bir algoritmayla, bilgi kazancına göre seçilir.
  - Algoritma ID3 adıyla ortaya çıktı, sonra C4.5'e genişletildi. Karar ağaçları temel (baseline) yöntemlerdendir; yeni algoritmaların başarısı sık sık karar ağaçlarıyla karşılaştırılır.
- Kredi kartı promosyonu örneği (ekrandan, 00:30:00)
  - Çıktı değişkeni hayat sigortası promosyonu (Yes/No); girişler gelir aralığı, kredi kartı sigortası, cinsiyet ve yaştır; 15 örnek vardır.
  - Kök düğüm gelir aralığı olursa dallar: 20-30K (2 Yes, 2 No), 30-40K (4 Yes, 1 No), 40-50K (1 Yes, 3 No), 50-60K (2 Yes). 50-60K dalı tamamen saftır, 20-30K dalı hiç saf değildir.
  - Kök düğüm kredi kartı sigortası olursa: No dalında 6 Yes, 6 No (tamamen karışık), Yes dalında 3 Yes (saf). Büyük dal ayrışmadığı için iyi bir kök değildir. Bu karar gözle değil hesapla verilir.
- Bölme senaryoları (ekrandan, 00:35:00)
  - (a) Ayrık değerli öz nitelik: aldığı her değer için bir dal açılır (ör. renk: red, green, blue, ...; gelir: low, medium, high).
  - (b) Sürekli değerli öz nitelik: bir bölme noktası (split point) seçilir; $A \le$ split_point sol dala, $A >$ split_point sağ dala gider (ör. gelir $\le 42000$ ve $> 42000$). Standart kullanımda tek bölme noktası seçilir ve "küçük veya eşit" sol taraftadır.
  - (c) Ayrık değerli ama ikili ağaç isteniyorsa: $A \in S_A$? testiyle yes/no olarak iki dal açılır (ör. color $\in$ {red, green}?).
- Karar ağacı oluşturma adımları
  - Eğitim veri seti alınır; sınıfları ayırt etmede en etkili öz nitelik bulunur; veri bu öz niteliğe göre alt kümelere bölünür; işlem her daldaki alt küme ve kalan öz niteliklerle tekrarlanır.
- Entropi ve bilgi kazancı (ekrandan, 00:40:00 ve 00:45:00)
  - İki sınıflı küme için: $\mathrm{Entropy}(S) = -(p_+ \log_2 p_+ + p_- \log_2 p_-)$. Entropi bir kümenin saf olmama (impurity) ölçüsüdür.
  - Genel durumda: $p_i = |C_{i,D}|/|D|$, $\mathrm{Info}(D) = -\sum_{i=1}^{m} p_i \log_2(p_i)$ (bölmeden önceki entropi).
  - $A$ öz niteliğiyle $v$ parçaya bölündükten sonra: $\mathrm{Info}_A(D) = \sum_{j=1}^{v} \frac{|D_j|}{|D|} \times I(D_j)$.
  - Bilgi kazancı: $\mathrm{Gain}(A) = \mathrm{Info}(D) - \mathrm{Info}_A(D)$. Kazancı en büyük öz nitelik kök düğüme konur.
- Örnek 1: buys_computer veri seti (ekrandan, 00:50:00)
  - 14 örnek, 4 kategorik öz nitelik (age, income, student, credit_rating); 9 yes, 5 no. $\mathrm{Info}(D) = I(9,5) = 0.940$.
  - $\mathrm{Info}_{age}(D) = \frac{5}{14}I(2,3) + \frac{4}{14}I(4,0) + \frac{5}{14}I(3,2) = 0.694$; $\mathrm{Gain}(age) = 0.246$.
  - $\mathrm{Gain}(income) = 0.029$, $\mathrm{Gain}(student) = 0.151$, $\mathrm{Gain}(credit\_rating) = 0.048$. Kök düğüm: age.
  - Tahtada tamamlanan ağaç (ekrandan, 01:10:00): age $\le 30$ → student (no → buys_computer = no (3), yes → yes (2)); age 31-40 → yes (4); age $> 40$ → credit_rating (fair → yes (3), excellent → no (2)).
- Örnek 2: hafta sonu örneği, dört sınıf (ekrandan, 01:25:00 ve 01:30:00)
  - 10 hafta sonu; öz nitelikler weather (sunny/windy/rainy), parents (yes/no), money (rich/poor); sınıflar cinema (6), tennis (2), stay in (1), shopping (1).
  - Bölmeden önceki entropi 1.571 (dört sınıf için üst sınır 2).
  - Kazançlar: weather 0.70, parents 0.61, money 0.2816. Kök düğüm: weather.
  - Sunny dalında (3 örnek, hepsi rich): parents için kazanç 0.918, money için 0. Parents = yes → cinema, no → tennis.
- Örnek 3: nümerik öz nitelikli veri (ekrandan, 01:35:00 ve 01:40:00)
  - 14 örnek; A1 (A/B/C), A2 (nümerik, 65-96), A3 (True/False); 9 CLASS1, 5 CLASS2; $\mathrm{Info}(T) = 0.940$.
  - $\mathrm{Gain}(A1) = 0.940 - 0.694 = 0.246$, $\mathrm{Gain}(A3) = 0.940 - 0.892 = 0.048$.
  - A2 için değerler sıralanır; olası bölme noktaları {65, 70, 75, 78, 80, 85, 90, 95}. 96 olamaz, çünkü bütün örnekler sol dala düşer.
  - Bölme noktası 80 için: sol dal 9 örnek (7 C1, 2 C2), sağ dal 5 örnek (2 C1, 3 C2); $\mathrm{Info}_{A2}(T) = 0.837$, $\mathrm{Gain}(A2) = 0.103$. Kök düğüm A1 olur.
  - Tahtada tamamlanan ağaç (ekrandan, 01:50:00): A1 = A → A2 ($\le 70$ → Class1 (2), $> 70$ → Class2 (3)); A1 = B → Class1 (4); A1 = C → A3 (True → Class2 (2), False → Class1 (3)).
- Aşırı öğrenme (overfitting), Tan-Steinbach-Karpatne-Kumar "Introduction to Data Mining" slaytlarından (ekrandan, 02:05:00)
  - Eğitim hatası, test hatası ve genelleme hatası (generalization error) ayrımı.
  - Sentetik iki sınıflı veri: artı sınıfı (10, 10) merkezli Gauss dağılımından üretilmiş, 200 gürültülü örnek eklenmiş; O sınıfı düzgün (uniform) dağılımdan üretilmiş. Verinin %10'u eğitim, %90'ı test için kullanılmış.
  - Düğüm sayısı arttıkça eğitim hatası önce hızla düşer, sonra yavaş yavaş sıfıra iner (ekrandan, 02:10:00).
  - 4 seviyeli ağaç: $x_1 < 6.45$, $x_1 < 13.108$, $x_2 < 7.035$, $x_2 < 14.31$ testleriyle artı sınıfının bölgesini makul bir dikdörtgenle ayırır.
  - 50 düğümlü ağaç gürültü örneklerini de öğrenmek için çok parçalı karar sınırları çizer: eğitim verisini ezberler, genelleme yeteneği azalır (ekrandan, 02:15:00).
  - Eğitim hatası düşmeye devam ederken test hatası artmaya başlar: overfitting. Sol başta iki hata birlikte yüksektir: underfitting. Eğitim örneği sayısı iki katına çıkınca eğitim ve test hataları arasındaki fark azalır (ekrandan, 02:20:00).
- Model seçimi ve genelleme hatasının tahmini
  - Doğrulama kümesi: eğitim verisi eğitim ve doğrulama diye ikiye bölünür (genelde doğrulamaya %20 civarı); ağacın hangi seviyede durması gerektiğine doğrulama kümesiyle karar verilir. Sakıncası, eğitime ayrılan veri azalır.
  - Occam'ın usturası: benzer genelleme hatasına sahip iki modelden basit olan tercih edilir (ekrandan, 02:25:00).
  - $\text{Gen. Error(Model)} = \text{Train. Error(Model, Train. Data)} + \alpha \times \text{Complexity(Model)}$.
  - Karar ağacı için karmaşıklık $\Omega \times k / N_{train}$ biçiminde alınır: $k$ yaprak sayısı, $N_{train}$ eğitim örneği sayısı, $\Omega$ bir yaprak eklemenin göreli maliyeti.
- Karmaşıklık örneği: $T_L$ ve $T_R$ ağaçları (ekrandan, 02:30:00)
  - $T_L$: 7 yaprak, 4 hatalı örnek; $T_R$: 4 yaprak, 6 hatalı örnek; toplam 24 eğitim örneği; $\Omega = 1$.
  - $T_L$ için $4/24 + 7/24 = 0.458$; $T_R$ için $6/24 + 4/24 = 0.417$. Basit ağacın tahmini genelleme hatası daha düşüktür.
- İstatistiksel sınır ile bölme kararı (ekrandan, 02:35:00)
  - Düğümde 5 artı, 2 eksi var; bölmeden önce $e = 2/7$, $e'(T) = 7 \times 0.503 = 3.521$.
  - Bölmeden sonra sol (3, 1) ve sağ (2, 1) dallar; $e'(T) = 4 \times 0.537 + 3 \times 0.650 = 4.098$.
  - Bölmeden önceki değer daha küçük, ayrıca iki dalın etiketi de artı; bölmek gereksizdir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Pozitif sınıf rastgele seçilmez
  - Pozitif sınıf, problemi çalışan kurumun öğrenmek istediği sınıftır. buys_computer örneğinde "yes" pozitiftir. Churn (müşteri kaybı) analizinde ayrılan müşteri sınıfı pozitiftir, çünkü firma ayrılma eğilimindeki müşteriyi tanımak ister.
- $I(9,5)$ gösterimini ve sayım tablosunu kullanın
  - Formüle geçmeden önce her sınıftaki örnek sayısını $I(p, n)$ biçiminde yazmak sayma hatalarını yakalamayı sağlar. Her daldaki sayıların toplamı toplam örnek sayısını vermelidir (örnekte 5 + 4 + 5 = 14).
- Entropinin üst sınırıyla sağlama
  - İki sınıfta entropi en fazla 1, dört sınıfta en fazla 2'dir (sabit uzunluklu kodlamada dört durum için 2 bit). Bulunan değer bu sınırı geçiyorsa hesapta hata vardır.
- Saf dalda entropi sıfırdır
  - Bir dalın bütün örnekleri tek sınıftansa ($I(4,0)$ gibi) entropi 0'dır ve o dal doğrudan yaprak olur.
- Nümerik öz nitelikte bölme noktası
  - Standart kullanımda tek bölme noktası seçilir, küçük veya eşit olanlar sol dala gider. Kodla yapılırken bütün aday değerler denenir, kazancı en büyük olan seçilir.
- Elle çözümde kullanılan öz nitelik alt seviyede tekrar kullanılmaz
  - Bu, el çözümünü sadeleştiren bir standarttır; mevcut algoritmalarda öz nitelikler alt seviyelerde tekrar kullanılabilir.
- Çizim standardı
  - Test düğümleri elipsle, sınıf etiketi taşıyan yapraklar dikdörtgenle çizilir. Her yaprağın altına o yapraktaki örnek sayısı yazılmalıdır; bu sayı hipotezin ne kadar desteklendiğini gösterir.
- Aşırı öğrenme ve çözümü
  - Gereğinden karmaşık ağaç overfitting'e yol açar; eğitim hatası, ağacın görülmemiş örneklerdeki başarısının iyi bir tahmini değildir.
  - Çözüm: modeli gereğinden karmaşık tutmamak ya da eğitim örneği sayısını artırmak.

## Kısa Tekrar Notları

- Karar ağacı: ara düğüm = öz nitelik testi, yaprak = sınıf etiketi, kök = en yüksek bilgi kazançlı öz nitelik.
- $\mathrm{Info}(D) = -\sum p_i \log_2 p_i$; $\mathrm{Info}_A(D) = \sum_j \frac{|D_j|}{|D|} I(D_j)$; $\mathrm{Gain}(A) = \mathrm{Info}(D) - \mathrm{Info}_A(D)$.
- Kazancın büyük olması için dallardaki entropinin küçük, yani dalların saf olması gerekir.
- buys_computer: $I(9,5) = 0.940$, Gain(age) = 0.246 en büyük → kök age.
- Hafta sonu örneği: entropi 1.571; Gain(weather) = 0.70 en büyük → kök weather.
- Nümerik öz nitelik: değerleri sırala, aday bölme noktalarını dene; örnekte 80 için Gain(A2) = 0.103, yine de kök A1 (0.246).
- Ayrık öz nitelik → değer sayısı kadar dal; sürekli → iki dal ($\le$ / $>$); ikili ağaç → $A \in S_A$? testi.
- Overfitting: eğitim hatası düşerken test hatası artar. Underfitting: ikisi birlikte yüksek.
- Genelleme hatası ≈ eğitim hatası + $\Omega \cdot k / N_{train}$; $T_L$ 0.458, $T_R$ 0.417 → basit ağaç seçilir.
- Doğrulama kümesi ağacın nerede durması gerektiğini söyler; bedeli eğitim verisinin azalmasıdır.
- Daha fazla eğitim verisi, eğitim ve test hataları arasındaki farkı azaltır.

## Detaylı Açıklamalar

- **Neden bilgi kazancı?** Bir öz nitelik kök düğüme konduğunda veriyi alt kümelere böler. İyi bir öz nitelik, her alt kümede tek bir sınıfın baskın olmasını sağlar. Saf alt kümenin entropisi 0'a yakındır. $\mathrm{Info}_A(D)$, dalların entropilerinin dal büyüklükleriyle ağırlıklı ortalamasıdır. Bu değer ne kadar küçükse, bölmeden önceki entropiden çıkarıldığında elde edilen kazanç o kadar büyüktür. Kredi kartı promosyonu örneğinde kredi kartı sigortası öz niteliği küçük dalda tam saflık sağlasa da 12 örneklik dal tamamen karışık kaldığı için kötü bir seçimdir; bu yargıyı gözle değil kazanç hesabıyla veririz.
- **buys_computer hesabı.** Yaş öz niteliğinin üç dalı vardır: $\le 30$ (2 yes, 3 no, entropi 0.971), 31-40 (4 yes, 0 no, entropi 0), $> 40$ (3 yes, 2 no, entropi 0.971). Ağırlıklı toplam $\frac{5}{14}(0.971) + \frac{4}{14}(0) + \frac{5}{14}(0.971) = 0.694$, kazanç $0.940 - 0.694 = 0.246$ olur (ekrandan, 00:50:00). Diğer öz niteliklerin kazancı daha düşük olduğundan kök age'dir. 31-40 dalı saf olduğu için hemen "yes" yaprağına dönüşür. $\le 30$ dalındaki 5 örnekte student öz niteliği sınıfları tam ayırır (student = no olan 3 örnek "no", yes olan 2 örnek "yes"); $> 40$ dalında credit_rating tam ayırır (fair olan 3 örnek "yes", excellent olan 2 örnek "no"). Hoca bu iki seçimi tablolara bakarak sezgiyle yaptırdı; python ile kontrol edildiğinde bu dallarda student ve credit_rating için kazanç 0.971, diğer öz nitelikler için en fazla 0.571'dir.
- **Çok sınıflı durum.** Hafta sonu örneğinde dört sınıf olduğu için entropi 2'ye kadar çıkabilir; sinema baskın olduğundan değer 1.571'dir. Money öz niteliği için slaytta rich dalında 7 örnek (3 cinema, 2 tennis, 1 shopping, 1 stay in; entropi 1.842), poor dalında 3 cinema (entropi 0) vardır ve kazanç 0.2816 bulunmuştur (ekrandan, 01:30:00).
  - > **Ders sonrası not:** Slayttaki ara satırda ağırlıklar $(5/10)$ ve $(5/10)$ yazıyor; dal büyüklüklerine göre doğrusu $7/10$ ve $3/10$'dur. Slaytın sonucu (0.2816) zaten $1.571 - 0.7 \times 1.842$ ile elde edilir.
- **Nümerik öz nitelik.** A2 sıralandığında sınıf dizisi C1 C1 C1 C2 C1 C1 C2 C1 C1 | C2 C2 C1 C2 C1 olur; 80'den sonra C2'ler yoğunlaşır. 80 için sol 9 örnek (7 C1, 2 C2), sağ 5 örnek (2 C1, 3 C2); $\mathrm{Info}_{A2}(T) = \frac{9}{14}\left(-\frac{7}{9}\log_2\frac{7}{9} - \frac{2}{9}\log_2\frac{2}{9}\right) + \frac{5}{14}\left(-\frac{2}{5}\log_2\frac{2}{5} - \frac{3}{5}\log_2\frac{3}{5}\right) = 0.837$ ve kazanç 0.103 (ekrandan, 01:40:00). Python ile bütün aday noktalar denendi: en yüksek kazanç gerçekten 80'de çıkıyor (yaklaşık 0.102; diğer adaylar en fazla 0.090).
  - > **Ders sonrası not:** Hoca 65 noktası için "sağ tarafta 15 örnek" dedi; 14 örnekten biri sola gittiğine göre sağda 13 örnek kalır.
  - > **Ders sonrası not:** Slayttaki "0.940-694" ve "0.940-892" ifadeleri hoca tarafından ders içinde 0.694 ve 0.892 olarak düzeltildi.
- **Overfitting'in mekanizması.** Gürültü örnekleri O sınıfının bölgesine dağılmış artılardır. Ağaç bunları da doğru sınıflamak için yeni düğümler eklediğinde eğitim hatası düşer, ama test verisinde o bölgelere artı örnek gelmez; gelen O örnekleri yanlışlıkla artı diye etiketlenir ve test hatası artar. Bu yüzden eğitim hatasındaki kırılma noktası (yaklaşık 4 seviye) ideal karmaşıklığa işaret eder.
  - > **Ders sonrası not:** Hoca grafiklerin yatay eksenini (Number of Nodes) ağacın seviye sayısı olarak yorumladı; slaytta eksen düğüm sayısını gösteriyor (ekrandan, 02:10:00).
- **İstatistiksel sınır.** Slayttaki karamsar hata tahmini $e'(N, e, \alpha) = \dfrac{e + \frac{z_{\alpha/2}^2}{2N} + z_{\alpha/2}\sqrt{\frac{e(1-e)}{N} + \frac{z_{\alpha/2}^2}{4N^2}}}{1 + \frac{z_{\alpha/2}^2}{N}}$ formülüyle hesaplanır (ekrandan, 02:35:00). $\alpha = 0.25$ için ($z_{\alpha/2} \approx 1.15$) python ile kontrol edildi: $e'(7, 2/7) = 0.503$, $e'(4, 1/4) = 0.537$, $e'(3, 1/3) = 0.650$; toplamlar 3.521 ve 4.098. Bölmeden önceki toplam daha küçük olduğu için düğüm bölünmez. Hoca bu tür bir durma ölçütünün minimum description length (en kısa tanım uzunluğu) adıyla da anıldığını söyledi; ilgili slaytlar derste gösterilmedi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
