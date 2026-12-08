# Ders 4 Çalışma Özeti

## Genel Konular

- Geçen dersin hatırlatması: öz nitelik seçimi (feature selection)
  - Veri indirgemenin büyük bölümü öz nitelikler üzerinde yapılır. Öz nitelikler iki yolla azaltılır: öz nitelik seçimi (ayırt ediciliği yüksek öz nitelikleri tutup düşük olanları silmek) ve öz nitelik birleştirme (feature composition).
  - Öz nitelik seçimi eğiticili (sınıf etiketli) ya da eğiticisiz (sınıf etiketsiz) yapılabilir. Sınıf etiketli veride her sınıf için ortalama ve varyans hesaplanır; slayttaki test: $SE(A-B) = \sqrt{\mathrm{var}(A)/n_1 + \mathrm{var}(B)/n_2}$ ve $|\mathrm{mean}(A) - \mathrm{mean}(B)| / SE(A-B) > \text{eşik}$ ise öz nitelik ayırt edicidir (ekrandan, 00:05:00).
- Entropiye dayalı öz nitelik sıralama (Entropy Measure for Ranking Features)
  - Sınıf etiketi olmayan veride kullanılan eğiticisiz bir öz nitelik seçme ya da sıralama yöntemidir. Basit bir tekniktir ama öz nitelik sayısı arttıkça karmaşıklığı belirgin biçimde artar (ekrandan, 00:10:00).
  - Temel gözlem: ilgisiz (irrelevant) ya da gereksiz (redundant) bir öz nitelik silindiğinde veri setinin temel karakteristiği değişmeyebilir. Amaç, örnekler arasındaki ayırt edilebilirliği hiç öz nitelik silinmemiş gibi koruyarak olabildiğince çok öz nitelik atmaktır.
  - Yöntem, iki $n$ boyutlu örnek arasındaki mesafe $D$ ile ters orantılı bir benzerlik ölçüsü $S$ üzerine kuruludur.
- Mesafe ve benzerlik ölçüleri
  - $n$ boyutlu, $m$ örnekli veri: satırlar örnekler, sütunlar öz niteliklerdir; $x_{ik}$, $i$. örneğin $k$. öz niteliğidir (ekrandan, 00:20:00).
  - Öklid mesafesi: $D_{ij} = \left[\sum_{k=1}^{n} (x_{ik} - x_{jk})^2\right]^{1/2}$.
  - Normalize Öklid mesafesi: her farkı o öz niteliğin $\max_k - \min_k$ aralığına böler: $D_{ij} = \left[\sum_{k=1}^{n} \left(\frac{x_{ik} - x_{jk}}{\max_k - \min_k}\right)^2\right]^{1/2}$ (ekrandan, 00:15:00).
  - Mesafeden benzerliğe geçiş: $S_{ij} = e^{-\alpha D_{ij}}$. Yakın örneklerde $D$ sıfıra yaklaşır, $S$ büyür. Önerilen katsayı $\alpha = -\ln(0.5)/\bar{D}$; $\bar{D}$ veri setindeki örnekler arası ortalama mesafedir. Uygulamada sabit $\alpha = 0.5$ da kullanılmıştır (ekrandan, 00:15:00).
  - Kategorik (nominal) öz nitelikler için benzerlik, adı "Hamming distance" olsa da bir benzerlik ölçüsüdür: $S_{ij} = \frac{1}{n}\sum_{k=1}^{n} |x_{ik} = x_{jk}|$. Eşit olan her öz nitelik 1, farklı olan 0 katkı verir; bütün öz nitelikler aynıysa $S_{ij} = 1$ olur (ekrandan, 00:25:00).
  - Sayıyla kodlanmış kategorik bir öz nitelik (dummy variable) nümerik gibi kullanılmaz; benzerlik hesabında yine eşitlik kontrolü yapılır.
- Kategorik veride benzerlik matrisi örneği (ekrandan, 00:30:00)
  - 5 örnek, 3 kategorik öz nitelik: $R_1 = (A, X, 1)$, $R_2 = (B, Y, 2)$, $R_3 = (C, Y, 2)$, $R_4 = (B, X, 1)$, $R_5 = (C, Z, 3)$.
  - Benzerlik matrisi $5 \times 5$, simetrik ve ana köşegeni 1'dir; yalnız üst üçgen hesaplanır.
  - Sıfırdan farklı değerler: $S_{14} = 2/3$, $S_{23} = 2/3$, $S_{24} = 1/3$, $S_{35} = 1/3$; diğer bütün çiftler $0$'dır.
- Entropi kavramı (bilgi teorisi)
  - $H(X) = -\sum_{i=1}^{n} p_i \log_2 p_i$. Taban 2 seçildiğinde birim bittir. Entropi global bir ölçüdür: düzenli (ordered) yapıda düşük, düzensiz (disordered) yapıda yüksektir (ekrandan, 00:45:00).
  - İki sınıf, eşit olasılık ($p_1 = p_2 = 1/2$): $H = 1$ bit, iki sınıf için en büyük değerdir.
  - Tek tip yapı ($p_1 = 0$, $p_2 = 1$): $H = 0$.
  - Dört sınıf, eşit olasılık ($p_i = 1/4$): $H = 2$ bit. Bu, dört sınıfı kodlamak için 2 bitin (00, 01, 10, 11) yeterli olmasıyla ilişkilendirildi (ekrandan, 00:55:00).
- Sınıf etiketsiz veri için entropi ve sıralama algoritması (ekrandan, 01:15:00 ve 01:20:00)
  - $N$ örnekli veri için: $E = -\sum_{i=1}^{N-1}\sum_{j=i+1}^{N} \left(S_{ij} \log S_{ij} + (1 - S_{ij}) \log (1 - S_{ij})\right)$. Olasılığın yerine benzerlik kullanılır; $1 - S_{ij}$ benzememe oranını temsil eder. Toplam, benzerlik matrisinin üst üçgeni üzerindedir.
  - Adımlar: (1) Bütün öz nitelik kümesi $F$ ile başla. (2) Her $f \in F$ için $f$'yi çıkar, $E_F - E_{F-f}$ farkını bul. (3) Farkı en küçük yapan $f_k$'yi seç. (4) $F = F - \{f_k\}$; $f_k$ sıralı listenin en altına eklenir. (5) $F$'de tek öz nitelik kalana kadar 2-4. adımları tekrarla.
  - Farkın küçük olması, o öz niteliğin çıkarılmasının veri yapısını pek değiştirmediğini, yani öz niteliğin az değerli olduğunu gösterir. Yöntem geriye doğru ardışık sıralamaya (sequential backward ranking) dayanır.
- Eğiticisiz seçim için başka bir fikir: korelasyon
  - Birbiriyle yüksek korelasyonlu öz niteliklerden yalnız biri tutulabilir; diğeri atıldığında veri aynı bilgiyi taşımaya devam eder. Korelasyon $+1$ (tam doğru ilişki), $0$ (ilişki yok) ve $-1$ (ters ilişki) arasında değişir.
- Öz nitelik birleştirme (feature composition) ve temel bileşen analizi (PCA)
  - Öz nitelikler birlikte incelenir, birleştirilir ve yeni bir öz nitelik kümesine dönüştürülür. Yeni uzayda bazı bileşenlerin gereksiz olduğu görülüp atılabilir.
  - PCA için gereken istatistik: ortalama, standart sapma $s = \sqrt{\sum_{i=1}^{n}(X_i - \bar{X})^2/(n-1)}$, varyans ve kovaryans $\mathrm{cov}(X,Y) = \sum_{i=1}^{n}(X_i - \bar{X})(Y_i - \bar{Y})/(n-1)$ (ekrandan, 01:30:00).
  - $[0, 8, 12, 20]$ ve $[8, 9, 11, 12]$ dizilerinin ortalaması 10'dur, ama birincinin yayılımı çok daha büyüktür; standart sapma bu farkı ölçer (birincisi $\approx 8.33$, ikincisi $\approx 1.83$; python ile hesaplandı).
  - Kovaryans örneği: 12 öğrencinin çalışma saati ($H$) ve notu ($M$); ortalamalar $\bar{H} = 13.92$, $\bar{M} = 62.42$. Pozitif kovaryans doğru orantıyı, negatif kovaryans ters orantıyı gösterir (ekrandan, 01:40:00).
  - Kovaryans matrisi kare ve simetriktir, ana köşegeni değişkenlerin varyanslarıdır. Boyutu öz nitelik sayısına eşittir.
  - Doğrusal cebir: $A\mathbf{x} = \lambda \mathbf{x}$ ise $\lambda$ öz değer, $\mathbf{x}$ öz vektördür. Örnek: $\begin{pmatrix}2&3\\2&1\end{pmatrix}\begin{pmatrix}3\\2\end{pmatrix} = \begin{pmatrix}12\\8\end{pmatrix} = 4\begin{pmatrix}3\\2\end{pmatrix}$ (ekrandan, 01:45:00).
  - Öz değerler $\det(A - \lambda I) = 0$ ile bulunur, sonra $(A - \lambda I)\mathbf{x} = 0$ ile öz vektörler. Örnek $A = \begin{pmatrix}2&1\\1&2\end{pmatrix}$: $(2-\lambda)^2 - 1 = 0$, $\lambda_1 = 1$, $\lambda_2 = 3$. $\lambda = 3$ için $x = y$, $\lambda = 1$ için $x = -y$ yönü elde edilir; iki öz vektör birbirine diktir (ekrandan, 01:55:00).
- PCA adımları (ekrandan, 02:20:00, 02:25:00 ve 02:35:00)
  - (1) Veri al. (2) Her boyuttan ortalamayı çıkar (DataAdjust); bu, veri merkezini orijine taşır. (3) Kovaryans matrisini hesapla. (4) Kovaryans matrisinin öz değer ve öz vektörlerini bul. (5) Bileşenleri seç ve öz nitelik vektörünü oluştur; veriyi öz vektörlerin üzerine izdüşür.
  - Örnek: 10 örnekli iki boyutlu veri; kovaryans matrisi $\begin{pmatrix}0.616 & 0.615\\0.615 & 0.716\end{pmatrix}$; öz değerler $0.049$ ve $1.28$; birim öz vektörler $(-0.735, 0.678)$ ve $(-0.678, -0.735)$.
  - Dönüşüm: $10 \times 2$'lik DataAdjust matrisi öz vektörlerle çarpılır, örneklerin yeni ($u_1$, $u_2$) koordinatları bulunur. Büyük öz değerli eksen ($\lambda = 1.28$) verinin en geniş yayıldığı eksendir; veri yalnız bu eksenle temsil edilerek iki boyuttan bire indirilir.
  - Bileşen sayısı: öz değerler büyükten küçüğe sıralanır; $\sum_{i=1}^{k}\lambda_i / \sum_{i}\lambda_i \geq 0.95$ gibi bir eşiği sağlayan en küçük $k$ seçilir.
- PCA'nın sınırlamaları
  - Yeni öz nitelikler eski öz niteliklerin karışımıdır ve anlamlarını kaybeder (ör. yaş, gelir, kan ölçümü artık tanımlanamaz). Bu yüzden yorumlanabilirlik gereken alanlarda (ör. tıp, karar ağaçları) tercih edilmeyebilir.
  - PCA sınıf bilgisini kullanmaz. Sınıf etiketli veride, en büyük öz değerli eksene izdüşüm sınıfları karıştırabilirken küçük öz değerli eksen sınıfları daha iyi ayırabilir. Sınıf etiketi varsa doğrusal diskriminant analizi (LDA) daha uygundur (ekrandan, 02:50:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Benzerlik ile mesafe ters orantılıdır
  - Mesafe küçükse benzerlik büyüktür; dönüşüm $S_{ij} = e^{-\alpha D_{ij}}$ ile yapılır.
- "Hamming distance" adına rağmen bir benzerlik ölçüsüdür
  - Formüldeki sembol $S$'dir ve iki örnek tamamen aynıysa sonuç 1 çıkar.
- Entropinin üst sınırını sınıf sayısından kestirebilmek
  - Eşit olasılıklı $c$ sınıf için entropi en çok $\log_2 c$ bittir (2 sınıf için 1, 4 sınıf için 2). Bu, işlem sonucunun sağlamasını yapmayı kolaylaştırır.
- Entropi farkı küçükse öz nitelik değersizdir
  - Çıkarılınca entropiyi en az değiştiren öz nitelik sıralamanın en altına gider.
- İstatistiksel kavramların anlamı formülden önemlidir
  - Varyans, kovaryans ve korelasyonun ne anlattığı bilinirse formül oradan çıkarılabilir.
- PCA önemli bir konudur, ama öz niteliklerin anlamını değiştirir
  - Karar ağacı gibi yorumlanabilir modellerde ya da tıp gibi alanlarda bu bir dezavantajdır.
- Sınıf etiketi varsa PCA yerine LDA
  - PCA yalnız dağılımın yönüne bakar, sınıf bilgisini kullanmadığı için faydalı bir ekseni atabilir.

## Kısa Tekrar Notları

- Öz nitelik azaltma: seçim (selection) ya da birleştirme (composition).
- Eğiticisiz seçim: entropiye dayalı sıralama, korelasyona dayalı eleme.
- Nümerik veri: (normalize) Öklid mesafesi; kategorik veri: eşleşen öz nitelik oranı (Hamming benzerliği).
- $S_{ij} = e^{-\alpha D_{ij}}$, $\alpha = -\ln 0.5 / \bar{D}$ ya da $0.5$.
- Benzerlik matrisi: kare, simetrik, köşegeni 1.
- $H = -\sum p_i \log_2 p_i$; düzenli yapı düşük, düzensiz yapı yüksek entropi.
- Etiketsiz entropi: $E = -\sum_{i<j}\left(S_{ij}\log S_{ij} + (1-S_{ij})\log(1-S_{ij})\right)$.
- Algoritma: $E_F - E_{F-f}$ en küçük olan $f$ atılır ve listenin sonuna eklenir; tek öz nitelik kalana kadar tekrar.
- Kovaryans matrisi: köşegen varyans, simetrik, boyut = öz nitelik sayısı.
- $\det(A - \lambda I) = 0$ ile öz değer, $(A - \lambda I)\mathbf{x} = 0$ ile öz vektör.
- PCA: ortalamayı çıkar, kovaryans, öz değer/vektör, sırala, izdüşür.
- Bileşen sayısı: birikimli öz değer oranı $\geq 0.95$.
- PCA etiket kullanmaz ve öz nitelik anlamını yok eder; etiketli veride LDA.

## Detaylı Açıklamalar

- **Entropiye dayalı sıralamanın mantığı.** Sınıf etiketi yokken bir öz niteliğin değeri, onun veri yapısına katkısıyla ölçülür. Önce bütün öz niteliklerle örnekler arası benzerlik matrisi kurulur ve bu matrisin üst üçgeninden entropi hesaplanır. Sonra her öz nitelik sırayla dışarıda bırakılır, kalan öz niteliklerle benzerlik matrisi ve entropi yeniden hesaplanır. Üç öz nitelikli örnekte $E_F - E_{F-F_1}$, $E_F - E_{F-F_2}$ ve $E_F - E_{F-F_3}$ farklarına bakılır. Fark en küçükse (örneğin $F_1$ için), $F_1$ olsa da olmasa da yapı pek değişmiyor demektir; $F_1$ en kötü öz nitelik olarak listenin en altına yazılır. Ardından kalan $\{F_2, F_3\}$ tam küme kabul edilip işlem tekrarlanır; bu turda atılan öz nitelik listede $F_1$'in hemen üstüne yerleşir.
- **Etiketsiz entropi formülü.** Klasik entropide olasılık $p_i$ kullanılırken burada olasılığın yerine benzerlik $S_{ij}$ konur. İkinci terim $(1 - S_{ij})\log(1 - S_{ij})$ benzememe oranından gelir. Derste $1 - S_{ij}$'nin neyi temsil ettiği soruldu, "benzememe oranı" cevabı kabul edildi.
- **Benzerlik matrisinin elle doldurulması.** Derste $R_1 \dots R_5$ için her çiftte eşleşen öz nitelik sayısı sayılıp 3'e bölündü. Örneğin $R_2 = (B, Y, 2)$ ile $R_3 = (C, Y, 2)$ iki öz nitelikte eşleşir, $S_{23} = 2/3$; $R_2$ ile $R_4 = (B, X, 1)$ yalnız $F_1$'de eşleşir, $S_{24} = 1/3$. Bu değerler slayttaki tabloyla aynıdır ve python ile doğrulandı.
- **Entropinin iki sınıflı davranışı.** Bir sınıfın olasılığı $p$, diğerinin $1-p$ iken entropi $p = 0$ ve $p = 1$'de sıfırdır, $p = 1/2$'de en büyük değeri olan 1 bittir. Hoca bunu masaya dizilmiş kırmızı ve mavi toplarla anlattı: eşit sayıda karışık toplar en düzensiz yapı, tek renk toplar tamamen düzenli yapıdır.
- **PCA'da öz değerin anlamı.** Kovaryans matrisinin öz değeri, verinin ilgili öz vektör doğrultusundaki yayılımını gösterir. Derste örneklerin iki eksene izdüşümü çizilerek gösterildi: büyük öz değerli eksende izdüşümler geniş bir aralığa yayılır, küçük öz değerli eksende iç içe geçer. Örnekleri birbirinden ayırt etmek için geniş aralıkta temsil etmek idealdir; bu yüzden etiketsiz durumda büyük öz değerli eksen tutulur.
- **Bileşen seçimi üzerine soru-cevap.** Bir öğrenci, ilk iki öz değerin oranı eşiği geçtiğinde dördüncü ve beşinci bileşenlere bakılıp bakılmayacağını sordu. Hoca, 0.95 eşiğinin "orijinal veriye %95 benzer bir yapı" anlamına geldiğini, kalan bileşenlerin yalnız %5 katkı sağlayacağını söyledi. Başka bir öğrenci, öz değerler büyükten küçüğe sıralandığı için sonraki bileşenlerin katkısının zaten daha büyük olamayacağını ekledi; hoca bunu onayladı. Eşik 0.98 seçilirse üçüncü bileşen de eklenebilir, yine de 5 boyuttan 3'e inilmiş olur.
- **Sınıf etiketli veride PCA'nın zayıflığı.** Hoca örnek noktaları iki sınıfa (mavi ve yeşil) ayırdı. Büyük öz değerli eksene izdüşüm alındığında sınıflar sırayla karışık diziliyordu ("yeşil, mavi, yeşil, mavi"); küçük öz değerli eksende ise maviler bir tarafta, yeşiller öbür tarafta toplanıyordu. PCA küçük öz değerli ekseni atacağı için faydalı bir öz niteliği silmiş olur. Bu yüzden sınıf etiketi varsa LDA kullanmak daha mantıklıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
