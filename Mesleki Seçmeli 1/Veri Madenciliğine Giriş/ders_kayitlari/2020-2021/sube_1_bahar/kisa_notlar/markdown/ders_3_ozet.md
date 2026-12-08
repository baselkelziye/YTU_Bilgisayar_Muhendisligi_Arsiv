# Ders 3 Çalışma Özeti: Veri İndirgeme: Öz Nitelik Seçimi, Entropi ile Sıralama, ChiMerge ve Aykırı Değer Analizi

## Genel Konular

- Veri indirgemenin (data reduction) üç boyutu
  - Veri seti bir tablo olarak düşünülür: sütunlarda öz nitelikler (features), satırlarda örnekler (cases/samples), hücrelerde her örneğin her öz nitelikte aldığı değerler (values) bulunur.
  - İndirgeme bu üç boyutun her birinde yapılabilir: öz nitelik indirgeme (feature reduction), örnek indirgeme (sample reduction) ve değer indirgeme (value reduction).
  - Basit bir örnek: tıbbi bir veri setinde boy ve kilo sütunlarının yerine bunlardan türetilen tek bir vücut kitle indeksi (body mass index) sütunu konması, iki öz niteliği tek bir öz nitelikle değiştiren bir indirgemedir.
- Veri indirgemenin amaçları
  - Hesaplama süresini (computing time) azaltmak: daha az veriyle iş daha kısa sürede yapılır.
  - Tahmin ve tanımlama doğruluğunu (predictive and descriptive accuracy) artırmak: sonuca katkısı olmayan öz nitelikler atılınca modelin başarısının artması beklenir.
  - Modelin gösterimini (representation of data mining models) sadeleştirmek: daha az öz nitelikle kurulan model daha kolay görselleştirilir ve anlaşılır.
- Öz nitelik indirgemenin iki yolu
  - Öz nitelik seçimi (feature selection): mevcut öz nitelikler arasından ayırt edici olanlar seçilir, diğerleri silinir (örneğin 10 öz nitelikten 5-6 tanesi tutulur).
  - Öz nitelik birleştirme (feature composition): tüm öz nitelikler kullanılarak yeni öz nitelikler üretilir, veri başka bir öz nitelik uzayına dönüştürülür. Bu başlığın yöntemi temel bileşen analizidir (PCA); öz değer ve öz vektörlere dayanır ve sonraki derse bırakılmıştır.
- Sınıf ortalaması ve varyansıyla öz nitelik seçimi (supervised)
  - Sınıf etiketli veride her öz nitelik için her sınıfın ortalaması ve varyansı hesaplanır; iki sınıfın dağılımlarının ne kadar ayrık olduğuna bakılır.
  - Test değeri: $SE(A-B)=\sqrt{\frac{var(A)}{n_1}+\frac{var(B)}{n_2}}$, $TEST=\frac{|mean(A)-mean(B)|}{SE(A-B)}$ (ekrandan, 00:25:00). Test değeri eşik değerinden büyükse öz nitelik ayırt edicidir.
  - Öz nitelikler test değerine göre büyükten küçüğe sıralanır; kesim noktası için değerlerde büyük bir kırılma (boşluk) olan yer seçilebilir ya da birden fazla aday kesim noktası veri madenciliği sonuçlarıyla denenir.
- Entropi ölçüsüyle öz nitelik sıralama (unsupervised)
  - Sınıf etiketi yokken örnekler arası benzerlik (similarity) kullanılır.
  - Sayısal öz nitelikte önce mesafe hesaplanır (Öklit ya da normalize Öklit mesafesi), sonra $S_{ij}=e^{-\alpha D_{ij}}$ dönüşümüyle benzerliğe çevrilir.
  - Kategorik öz nitelikte benzerlik doğrudan hesaplanır: eşleşen öz nitelik sayısı bölü toplam öz nitelik sayısı (Hamming tabanlı benzerlik).
  - Benzerlik matrisinden $E=-\sum_{i=1}^{N-1}\sum_{j=i+1}^{N}\left(S_{ij}\log S_{ij}+(1-S_{ij})\log(1-S_{ij})\right)$ entropisi hesaplanır (ekrandan, 01:35:00).
  - Geriye doğru sıralama: her adımda tek tek öz nitelik çıkarılıp entropi yeniden hesaplanır; tam kümenin entropisiyle farkı en küçük olan öz nitelik listenin sonuna konur ve kümeden silinir; tek öz nitelik kalana kadar sürer.
- Değer indirgeme ve ChiMerge ile ayrıklaştırma
  - Sayısal bir öz nitelik aralıklara bölünür (discretization) ve her aralık bir temsilci değerle ifade edilir. İki temel soru: kesim noktaları (cut-off points) nerede olmalı ve aralıkların temsilcileri nasıl seçilmeli?
  - ChiMerge, sınıf bilgisini kullanan otomatik bir ayrıklaştırma algoritmasıdır: veri sıralanır, her değer ayrı bir aralığa konur, komşu aralık çiftlerine $\chi^2$ testi uygulanır ve $\chi^2$ eşikten küçükse aralıklar birleştirilir.
- Aykırı değer analizinde iki ek yöntem
  - Mesafe tabanlı (distance-based) yöntem: çok değişkenli (multivariate) bir yöntemdir; bir örneğin eşik mesafeden uzak komşularının sayısı belirli bir eşiği geçerse örnek aykırı değerdir.
  - Ortalama ve varyans yöntemi: tek değişkenli (univariate) bir yöntemdir; her öz nitelik için $m\pm 2s$ aralığının dışındaki değerler aykırı kabul edilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- İndirgeme her zaman daha iyi model demek değildir
  - İndirgenmiş veriyle kurulan modelin sonucu tüm veriyle kurulan modelle karşılaştırılmalıdır. İndirgemenin başarıyı artırma ihtimali yüksektir ama bu denenerek görülür.
- Ayırt edicilikte yalnız ortalamalar arası uzaklık yetmez
  - Ortalamalar birbirinden uzak olsa bile varyanslar büyükse dağılımlar iç içe geçer ve ayırt edicilik azalır. Test değerinin büyük olması için pay (ortalamalar farkı) büyük, payda (varyanslar toplamı) küçük olmalıdır.
- Entropi yorumu: düzenli ve düzensiz yapı
  - Masadaki toplar benzetmesi: tüm sınıflardan eşit sayıda top varsa yapı düzensizdir (disordered) ve entropi en büyüktür; masada tek renk top varsa yapı düzenlidir (ordered) ve entropi sıfırdır.
  - İki sınıfta en büyük entropi 1 bit, dört sınıfta 2 bittir.
- Entropi farkı en küçük olan öz nitelik en az değerlidir
  - Bir öz nitelik çıkarıldığında entropi neredeyse hiç değişmiyorsa o öz nitelik verinin temel yapısını değiştirmiyordur; bu yüzden listenin sonuna konur.
- ChiMerge'de beklenen frekans sıfır olabilir
  - $E_{ij}=0$ olursa $\chi^2$ formülünde sıfıra bölme oluşur; bu durumda $E_{ij}$ yerine 0.1 ya da 0.01 gibi küçük bir değer konur. Bu sorun daha çok ilk adımlarda, tek örnekli aralıklarda çıkar.
- Mesafe tabanlı aykırı değer yönteminin zorluğu
  - Mesafe eşiği ve komşu sayısı eşiği önceden seçilmelidir; bu da veri hakkında ön bilgi ister. Buna karşın tüm öz nitelikleri birlikte değerlendirdiği için boxplot analizine göre avantajlıdır.
  - Uzak komşu yerine yakın komşu sayan bir kural da kurulabilir; teknik çalışmaya göre uyarlanabilir.

## Kısa Tekrar Notları

- Veri indirgeme üç boyutta yapılır: öz nitelik, örnek, değer.
- Amaçlar: daha kısa hesaplama süresi, daha yüksek doğruluk, daha anlaşılır model.
- Öz nitelik seçimi mevcut öz nitelikleri seçer; öz nitelik birleştirme (PCA) yeni öz nitelikler üretir.
- Supervised seçim: $TEST=|mean(A)-mean(B)|/SE(A-B)$; büyük test değeri yüksek ayırt edicilik demektir.
- Örnek veride $TEST(Y)=2.66>TEST(X)$; eşik 0.5 alındığında X indirgeme için adaydır.
- Unsupervised seçim: benzerlik matrisi, ardından entropi; entropi farkı en küçük öz nitelik sıralamanın en sonuna gider.
- Entropi $E=-\sum p_i\log_2 p_i$, birimi bittir; iki sınıf için en çok 1, dört sınıf için en çok 2 bittir.
- Kategorik benzerlik: eşleşen öz nitelik sayısı / toplam öz nitelik sayısı; benzerlik matrisi simetriktir, köşegeni 1'dir.
- ChiMerge: sırala, her değeri ayrı aralığa koy, komşu aralıklarda $\chi^2$ hesapla, $\chi^2<2.706$ ise birleştir.
- $E_{ij}=R_i C_j/N$; $E_{ij}=0$ ise küçük bir sayı (0.1) kullanılır.
- Mesafe tabanlı aykırı değer: örnekte $d\ge 3$ ve uzak komşu sayısı $\ge 4$ ölçütüyle S3 ve S5 aykırı çıkar.
- Ortalama ve varyans yöntemi: $m\pm 2s$ dışındaki değerler aykırıdır; örnekte aykırı değer çıkmaz.

## Detaylı Açıklamalar

- Sınıf ortalaması ve varyansıyla seçim örneği
  - Veri (ekrandan, 00:35:00): A sınıfı $(X,Y)$ = (0.3, 0.7), (0.6, 0.6), (0.5, 0.5); B sınıfı = (0.2, 0.9), (0.7, 0.7), (0.4, 0.9).
  - X için: $mean(X_A)=0.4667$, $mean(X_B)=0.4333$, $var(X_A)=0.023$ (ekrandan, 00:40:00). Ortalamalar çok yakın olduğundan test değeri küçük çıkar; hoca $TEST(X)\approx 0.0735$ değerini okudu.
  - Y için: $mean(Y_A)=0.6$, $mean(Y_B)=0.833$, $var(Y_A)=0.01$, $var(Y_B)=0.013$; $TEST(Y)=\frac{|0.6-0.833|}{\sqrt{0.01/3+0.013/3}}=2.66$ (ekrandan, 00:45:00).
  - Sonuç: $TEST(Y)>TEST(X)$; Y daha ayırt edicidir ve tutulur, X veri setinden çıkarılabilir. Slayttaki çözümde eşik 0.5 alınmış; Y eşiğin üstünde, X indirgeme adayıdır.
  - Ders sonrası not: hoca B sınıfında X'in varyansını 0.633 diye okudu. Verilen üç değerden (0.2, 0.7, 0.4) örneklem varyansı $0.0633$ çıkar; bununla $TEST(X)\approx 0.196$ olur (python ile kontrol edildi). Bu değer de 0.5 eşiğinin altında olduğu için sonuç değişmez.
- Mesafe ve benzerlik
  - Öklit mesafesi: $D_{ij}=\sqrt{\sum_{k=1}^{n}(x_{ik}-x_{jk})^2}$ (ekrandan, 01:15:00).
  - Normalize Öklit mesafesi: her farkı o öz niteliğin $max_k-min_k$ değerine böler: $D_{ij}=\left[\sum_{k=1}^{n}\left(\frac{x_{ik}-x_{jk}}{max_k-min_k}\right)^2\right]^{1/2}$ (ekrandan, 01:10:00). Bu, min-max normalizasyonundaki işleme benzer.
  - Mesafeden benzerliğe: $S_{ij}=e^{-\alpha D_{ij}}$, $\alpha=-\ln(0.5)/\bar D$; $\bar D$ veri setindeki örnekler arası ortalama mesafe ya da sabit bir değer olabilir.
- Kategorik benzerlik örneği (ekrandan, 01:20:00)
  - Veri: R1 = (A, X, 1), R2 = (B, Y, 2), R3 = (C, Y, 2), R4 = (B, X, 1), R5 = (C, Z, 3). F3'teki sayılar kategorileri temsil eden kukla (dummy) değerlerdir.
  - Benzerlikler: $S_{12}=0/3$, $S_{13}=0/3$, $S_{14}=2/3$, $S_{15}=0/3$, $S_{23}=2/3$, $S_{24}=1/3$, $S_{25}=0/3$, $S_{34}=0/3$, $S_{35}=1/3$, $S_{45}=0/3$. R1 ile R4 F2 ve F3'te eşleştiği için $2/3$ çıkar.
- Entropi örnekleri (ekrandan, 01:30:00)
  - İki sınıf, $p_1=p_2=1/2$: $E=-2\cdot\frac{1}{2}\log_2\frac{1}{2}=1$ bit (en büyük değer).
  - İki sınıf, $p_1=1$, $p_2=0$: $E=-(1\cdot\log_2 1+0)=0$.
  - Dört sınıf, her biri $1/4$: $E=-4\cdot\frac{1}{4}\log_2\frac{1}{4}=2$ bit.
- ChiMerge örneği (ekrandan, 01:55:00 ve 02:15:00)
  - Sıralı F değerleri ve sınıfları: 1(1), 3(2), 7(1), 8(1), 9(1), 11(2), 23(2), 37(1), 39(2), 45(1), 46(1), 59(1).
  - Başlangıç aralık sınırları ardışık değerlerin orta noktalarından seçilir: 0, 2, 5, 7.5, 8.5, 10, 17, 30, 38, 42, 45.5, 52.5, 60.
  - $\chi^2=\sum_{i=1}^{2}\sum_{j=1}^{k}\frac{(A_{ij}-E_{ij})^2}{E_{ij}}$, $E_{ij}=R_i C_j/N$; eşik serbestlik derecesi 1 için 2.706.
  - [7.5, 8.5] ve [8.5, 10]: tablo [[1, 0], [1, 0]], $\chi^2=0.2<2.706$, birleşir ve [7.5, 10] olur.
  - [0, 7.5] ve [7.5, 10]: tablo [[2, 1], [2, 0]], $\chi^2=0.834<2.706$, birleşir ve [0, 10] olur.
  - [0, 10] ve [10, 42]: tablo [[4, 1], [1, 3]], $\chi^2\approx 2.72>2.706$, birleştirme önerilmez.
- Mesafe tabanlı aykırı değer örneği (ekrandan, 02:40:00 ve 02:50:00)
  - Veri: S1 (2, 4), S2 (3, 2), S3 (1, 1), S4 (4, 3), S5 (1, 6), S6 (5, 3), S7 (4, 2); mesafe eşiği $d\ge 3$, uzak komşu eşiği 4.
  - Uzak komşu sayıları: S1: 2, S2: 1, S3: 5, S4: 2, S5: 5, S6: 3, S7: 2. S3 ve S5 aykırı değerdir.
- Ortalama ve varyans yöntemi örneği
  - $m_x=2.85$, $m_y=3$, $s_x=1.57$, $s_y=1.63$. X için aralık $[-0.29, 5.99]$; tüm x değerleri içeride. Y için de aykırı değer çıkmaz. Farklı yöntemlerin farklı sonuç vermesi beklenen bir durumdur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
