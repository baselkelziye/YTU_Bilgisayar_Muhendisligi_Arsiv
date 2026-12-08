# Ders 10 Çalışma Özeti

## Genel Konular

- Eğitim ve test verisinin gösterimi
  - Veri madenciliği ve makine öğrenmesinde $X$ girdi vektörlerini (sınıf etiketi olmadan eğitim örnekleri), $y$ ise çıktıyı yani sınıf etiketlerini gösterir. Veri bölünürken standart adlar `X_train`, `y_train`, `X_test`, `y_test` biçimindedir.
  - Gaussian Naive Bayes'te her sayısal öz nitelik için her sınıfa ayrı bir Gauss (normal dağılım) fonksiyonu hesaplanır; ortalama ve varyans her sınıf için ayrı bulunur.
- Hiyerarşik kümeleme (hierarchical clustering)
  - Amaç, örnekleri birbirlerine olan benzerliklerine göre gruplamak ve bu sırada ağaç benzeri bir yapı oluşturmaktır.
  - İki yaklaşım vardır: birleştirmeye dayalı agglomerative (aşağıdan yukarıya, bottom-up) ve bölmeye dayalı divisive (yukarıdan aşağıya, top-down).
  - Veri madenciliği uygulamalarında agglomerative yaklaşım çok daha yaygındır; divisive yöntem gerçek uygulamalarda az tercih edilir.
  - Agglomerative yöntemler üç gruba ayrılır: linkage yöntemleri (mesafeye dayalı), varyans yöntemleri ve centroid yöntemleri.
- Agglomerative (birleştirmeli) kümeleme (ekrandan, 00:25:00)
  - Başlangıçta her örnek kendi başına bir kümedir; tek elemanlı bu kümelere atomik küme (atomic cluster) denir.
  - Her adımda birbirine en benzeyen (en yakın) iki küme birleştirilir. Her adımda yalnız bir birleştirme yapılır; yalnız mesafeleri eşit kümeler varsa aynı anda birleştirilebilir.
  - Durma koşulu: istenen küme sayısına ulaşılması ya da küme içi/kümeler arası mesafe için verilen bir eşik (threshold).
- Divisive (bölmeli) kümeleme
  - Başlangıçta bütün örnekler tek bir kümededir; küme, içindeki örneklerin benzerliğine göre alt parçalara bölünür.
  - Birleştirmeye göre kurgulanması ve bölme işleminin planlanması daha zordur.
- AGNES ve DIANA örneği (ekrandan, 00:30:00)
  - Beş nesne $\{a,b,c,d,e\}$. AGNES (Agglomerative Nesting): adım 1'de $ab$, adım 2'de $de$, adım 3'te $cde$, adım 4'te $abcde$.
  - DIANA (Divisive Analysis) aynı yolu ters yönde izler: önce $\{a,b\}$ ve $\{c,d,e\}$ ayrılır, sonra bu parçalar bölünür.
- Dendrogram
  - Birleştirme adımlarının hangi mesafe (benzerlik) seviyesinde ve hangi sırayla yapıldığını gösteren ağaç biçimli çizimdir. En altta atomik kümeler bulunur.
- Kümeler arası mesafe ölçüleri (ekrandan, 00:35:00)
  - Notasyon: $|p - p'|$ iki nesne arasındaki mesafe; $m_i$, $C_i$ kümesinin ortalaması; $n_i$, $C_i$ kümesindeki nesne sayısı.
  - Minimum mesafe: iki kümenin birbirine en yakın iki elemanı arasındaki mesafe. Bunu kullanan yöntem single linkage'dır.
  - Maksimum mesafe: iki kümenin birbirine en uzak iki elemanı arasındaki mesafe. Bunu kullanan yöntem complete linkage'dır (farthest-neighbor, ekrandan, 00:40:00).
  - Ortalama (average) mesafe: birinci kümedeki $n$ örnek ile ikinci kümedeki $m$ örnek arasındaki $n \cdot m$ mesafenin ortalaması (average linkage).
  - Merkezler arası (mean) mesafe: iki kümenin merkezleri (centroid) arasındaki mesafe.
  - Nesneler arası mesafe sayısal öz nitelikte Öklid ya da Manhattan (city-block) mesafesiyle, kategorik öz nitelikte Hamming mesafesi ya da simple matching coefficient ile ölçülebilir.
- Varyans yöntemi (Ward yöntemi)
  - Amaç küme içi (within-cluster) varyansı en küçük yapmaktır. Olası her ikili birleştirme için birleşik kümenin merkezi bulunur ve örneklerin bu merkeze uzaklıklarından küme içi varyans hesaplanır; varyansı en küçük yapan birleştirme seçilir.
  - Mesafeye dayalı linkage yöntemlerinden daha maliyetlidir.
- İyi bir kümeleme nedir? (ekrandan, 00:45:00)
  - İç ölçüt (internal criterion): küme içi (intra-cluster) benzerlik yüksek, kümeler arası (inter-cluster) benzerlik düşük olmalıdır.
  - Dış ölçüt (external criterion): etiketli veride etiketler kümeleme sırasında kullanılmaz, yalnız değerlendirme aşamasında açılır; karışıklık matrisi üzerinden doğruluk, kesinlik (precision), duyarlılık (recall) gibi ölçüler hesaplanabilir.
- Saflık (purity) ölçüsü (ekrandan, 00:50:00)
  - Her kümeye, içinde en çok bulunan sınıfın etiketi verilir (labeling). Kümenin saflığı = en çok bulunan sınıfın örnek sayısı / kümedeki örnek sayısı.
  - Örnek: Küme I: $\frac{1}{6}\max(5,1,0)=\frac{5}{6}$; Küme II: $\frac{1}{6}\max(1,4,1)=\frac{4}{6}$; Küme III: $\frac{1}{5}\max(2,0,3)=\frac{3}{5}$.
  - Saflık yerine her küme için entropi de hesaplanabilir.
- Etiketleme sorunu ve SOFM
  - Çoğunluk kuralı iki kümeye aynı etiketi verebilir ve bir sınıf hiç küme almayabilir. Çözüm olarak saflığı en yüksek kümeden başlayarak etiket verilir; kalan kümeye kullanılmamış etiket verilir (saflığı düşük kalabilir).
  - Bir sınıf uzayın birden çok bölgesinde toplanıyorsa self-organizing feature map (SOFM) gibi bir yapay sinir ağı kümeleme yöntemi, aynı etiketi alan birden çok bölge üretebilir (ekrandan, 01:05:00).
- Single ve complete linkage örneği (ekrandan, 01:15:00)
  - Beş örneklik mesafe matrisi üzerinde iki yöntemle kümeleme yapılır ve dendrogramlar çizilir (ayrıntı aşağıda).

## Hocanın Özellikle Vurguladığı Kısımlar

- Single ve complete linkage, işlem maliyeti düşük olduğu için literatürde çok kullanılır.
  - Dezavantajları aykırı değerlere (outlier) duyarlı olmalarıdır (sensitive to outliers). Derste bir öğrenci minimum mesafede yakın örneklerin zincir gibi birleşip tek kümede toplanabileceğini söyledi; hoca bunun da gürültü ya da aykırı değerden kaynaklanabileceğini belirtti.
  - Ortalama mesafe daha maliyetlidir ama alternatif olarak kullanılabilir.
- Complete linkage çok karıştırılır.
  - Kümeler arası mesafe en uzak elemanlara göre (maksimum) hesaplanır, ama birleştirme adımında yine bu mesafelerin en küçüğü seçilir. Yani "maksimum ile mesafe ölç, minimum mesafedekileri birleştir".
- Etiket bilgisi yalnız değerlendirme aşamasında kullanılır.
  - Kümeleme yöntemi etiketi hiç kullanmadığı için eğiticisizdir. Etiket yalnız sonuçların ne kadar doğru olduğunu ölçmek için açılır. Hiç etiketi olmayan veride (örneğin müşteri segmentasyonu) labeling ve dış ölçütle değerlendirme yapılamaz.
- Hiyerarşik kümelemede bütün örnekler tek kümede toplanana kadar beklenmez.
  - Dendrogram bir eşik değerinden kesilerek istenen kümeler elde edilir.
- Çoğunluk etiketlemesinde bir sınıfın kaybolması gerçek problemlerde, özellikle küme sayısı çokken sık karşılaşılan bir durumdur.

## Kısa Tekrar Notları

- Agglomerative: aşağıdan yukarı, atomik kümelerle başlar, her adımda en yakın iki küme birleşir.
- Divisive: yukarıdan aşağı, tek kümeyle başlar, bölerek ilerler; daha zordur ve az kullanılır.
- AGNES = Agglomerative Nesting, DIANA = Divisive Analysis.
- Single linkage = minimum mesafe (nearest neighbor); complete linkage = maksimum mesafe (farthest neighbor); average linkage = bütün çiftlerin ortalama mesafesi; mean (centroid) mesafe = merkezler arası mesafe.
- Ward (varyans) yöntemi: birleşince küme içi varyansı en küçük yapan çift birleşir; daha maliyetli.
- İyi kümeleme: küme içi benzerlik yüksek, kümeler arası benzerlik düşük.
- Purity $= \frac{1}{n_k}\max_j n_{kj}$; örnekte $5/6$, $4/6$, $3/5$.
- Örnekteki birleştirme seviyeleri: single linkage 2, 3, 5, 6; complete linkage 2, 5, 9, 11.
- Eşik 5.5: single linkage ile 2 küme $\{S_1,S_3,S_5\}$, $\{S_2,S_4\}$; complete linkage ile 3 küme $\{S_3,S_5\}$, $\{S_2,S_4\}$, $\{S_1\}$.

## Detaylı Açıklamalar

- Kümeler arası mesafe formülleri
  - Slaytta dört ölçünün yalnız adları ve notasyonu görünüyor; formüller karede görünmüyor <!-- BELİRSİZ: slayttaki formüller ekranda açılmamış; aşağıdaki yazım hocanın sözlü tanımına göredir -->. Hocanın tanımlarına göre:
  - $d_{min}(C_i,C_j) = \min_{p \in C_i,\, p' \in C_j} |p-p'|$
  - $d_{max}(C_i,C_j) = \max_{p \in C_i,\, p' \in C_j} |p-p'|$
  - $d_{mean}(C_i,C_j) = |m_i - m_j|$
  - $d_{avg}(C_i,C_j) = \frac{1}{n_i n_j}\sum_{p \in C_i}\sum_{p' \in C_j} |p-p'|$
- Mesafe matrisi örneği (ekrandan, 01:15:00)
  - Simetrik matrisin yalnız alt üçgeni verilmiştir, köşegen sıfırdır:

    | | 1 | 2 | 3 | 4 | 5 |
    |---|---|---|---|---|---|
    | 1 | 0 | | | | |
    | 2 | 9 | 0 | | | |
    | 3 | 3 | 7 | 0 | | |
    | 4 | 6 | 5 | 9 | 0 | |
    | 5 | 11 | 10 | 2 | 8 | 0 |

  - Single linkage: en küçük değer 2 olduğu için $S_3$ ve $S_5$ 2 seviyesinde birleşir. Sonra $S_1$, $\{S_3,S_5\}$ kümesine $\min(3, 11) = 3$ seviyesinde katılır. $S_2$ ile $S_4$ 5 seviyesinde birleşir (bu sırada $\{S_1,S_3,S_5\}$ kümesinin $S_2$'ye uzaklığı $\min(9,7,10)=7$, $S_4$'e uzaklığı $\min(6,9,8)=6$ olduğu için 5 en küçüğüdür; ara adım eklendi). Son olarak iki küme $d(S_1,S_4)=6$ seviyesinde birleşir.
  - Complete linkage: önce yine $S_3$ ve $S_5$ 2 seviyesinde birleşir. Yeni küme ile uzaklıklar maksimumla bulunur: $S_2$ için $\max(7,10)=10$, $S_1$ için $\max(3,11)=11$, $S_4$ için $\max(9,8)=9$. Atomik kümeler arası uzaklıklar matristen alınır: $d(S_1,S_2)=9$, $d(S_1,S_4)=6$, $d(S_2,S_4)=5$. En küçük 5 olduğundan $S_2$ ve $S_4$ birleşir (ekrandan, 01:35:00).
  - Üç küme kalınca: $d(S_1,\{S_3,S_5\})=11$, $d(S_1,\{S_2,S_4\})=\max(9,6)=9$, $d(\{S_3,S_5\},\{S_2,S_4\})=\max(7,9,10,8)=10$. En küçük 9 olduğundan $S_1$, $\{S_2,S_4\}$ kümesine 9 seviyesinde katılır. Son iki küme $d(S_1,S_5)=11$ seviyesinde birleşir (ekrandan, 01:40:00).
  - Birleştirme seviyeleri python ile kontrol edildi: single linkage 2, 3, 5, 6; complete linkage 2, 5, 9, 11.
  - Eşik 5.5 seçilirse single linkage dendrogramı iki küme ($\{S_1,S_3,S_5\}$ ve $\{S_2,S_4\}$), complete linkage dendrogramı üç küme ($\{S_3,S_5\}$, $\{S_2,S_4\}$, $\{S_1\}$) verir.
- Purity ve etiketleme sorunu
  - Slayttaki üç küme 6, 6 ve 5 örneklidir. Küme I'de 5 kırmızı ve 1 mavi, Küme II'de 1 kırmızı, 4 mavi ve 1 yeşil, Küme III'te 2 kırmızı ve 3 yeşil vardır. Kümeler sırasıyla kırmızı, mavi ve yeşil etiketini alır.
  - Hocanın varsayımsal örneğinde ikinci kümede 3 kırmızı, 2 mavi, 1 yeşil olsun. Çoğunluk kuralıyla iki küme kırmızı olur ve mavi sınıf kaybolur. Saflığı en yüksek kümeden başlanırsa Küme I kırmızı ($5/6$), Küme III yeşil ($3/5$) olur; kalan Küme II mavi etiketini alır ama saflığı $2/6$ gibi düşük bir değerde kalır.
- SOFM ile çok bölgeli etiketleme
  - Bir öğrenci, aynı sınıfın uzayda farklı yerlerde yoğunlaşması durumunu sordu. Hoca K-means'te bu durumun çoğunluk etiketlemesiyle çözülmesi gerektiğini, mesafeye dayalı yöntemlerin burada yetersiz kalabileceğini söyledi ve self-organizing feature map'i önerdi.
  - SOFM etiketsiz veride düzlemde bölgeler (kümeler) bulur. Labeling aşamasında her bölgeye içindeki çoğunluk sınıfının etiketi verilir; tahtadaki çizimde A etiketli birden çok bölge oluşmuştur (ekrandan, 01:05:00).
  - Ensemble yöntemleri (XGBoost, Random Forest) sınıflandırma yöntemleridir; SOFM ise etiketsiz çalışan bir kümeleme yöntemidir, karıştırılmamalıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
