# Ders 2 Çalışma Özeti: Veri Ön İşleme: Normalizasyon, Veri Yumuşatma, Eksik Veri, Zaman Serisi ve Boxplot ile Aykırı Değer Analizi

## Genel Konular

- Ham verinin gösterimi
  - Veri madenciliğinde veri bir tablo olarak gelir. Her satır bir örnektir (sample, instance, case, tuple), her sütun bir öz niteliktir (feature, attribute).
  - Tablonun her gözü, ilgili örneğin ilgili öz niteliğinde aldığı değerdir.
  - Nümerik öz nitelikler (yaş, hız, boy, kilo) iki ilişkiyi destekler: sıralama ilişkisi (order relation) ve uzaklık ilişkisi (distance relation).
  - Kategorik (sembolik) öz nitelikler (renk, cinsiyet, vatandaşlık) yalnız eşitlik ilişkisini destekler: iki değer ya eşittir ya değildir (ekrandan, 00:20:00).
  - Kategorik değerler veri tabanında sayısal kodlarla (ikilik ya da 1, 2, 3, 4 gibi) tutulabilir. Bu "dummy" kodlar sayı gibi görünse de nümerik değildir; aralarında uzaklık ya da büyüklük-küçüklük hesaplanmaz.
  - Sürekli (continuous) ve kesikli (discrete; nominal ve ordinal) değişken ayrımı slaytta vardı, derste ayrıntılı anlatılmadı.
- Ham verinin sorunları (ekrandan, 00:25:00)
  - Eksik değerler (missing values), beklenmeyen bozulmalar (distortions), yanlış kayıt (misrecording; ör. 2 yerine 25 yazmak), yetersiz örnekleme (inadequate sampling; ör. her 5 dakikada ölçülmesi gereken sıcaklığın saatte bir ölçülmesi).
  - Bazı algoritmalar eksik gözlerle sorunsuz çalışır, bazıları çalışmaz; algoritmanın boşluklara duyarlılığına göre temizlik yapılır.
- Dönüşüm 1: Normalizasyon (ekrandan, 00:30:00)
  - Uzaklık temelli yöntemlerde nümerik öz nitelikler $[-1, 1]$ ya da $[0, 1]$ gibi tanımlı bir aralığa ölçeklenir.
  - Normalize edilmezse değer aralığı (range) büyük olan öz nitelik (ör. yıllık gelir) uzaklığa baskın gelir, yaş gibi küçük aralıklı öz nitelik etkisiz kalır.
  - Decimal scaling: $v'(i) = v(i)/10^k$, $k$ en küçük tam sayı olacak şekilde $\max|v'(i)| < 1$ (ekrandan, 00:35:00).
  - Min-max normalizasyonu: $v' = \dfrac{v - \min}{\max - \min}$ ile $[0, 1]$ aralığı; aynı doğrusal dönüşüm $[-1, 1]$ için de kurulabilir.
  - Standart sapma (z-score) normalizasyonu: $v'(i) = \dfrac{v(i) - \text{mean}(v)}{\text{sd}(v)}$ (ekrandan, 00:40:00).
- Dönüşüm 2: Veri yumuşatma (data smoothing) (ekrandan, 01:30:00)
  - Çok sayıda farklı değeri onları temsil eden daha az değere indirmektir. En basit hali gerçek sayıları en yakın tam sayıya yuvarlamaktır.
  - Yöntemler: binning, regresyon, kümeleme (clustering), bilgisayar ve insan (alan uzmanı) birlikte inceleme.
  - Binning: veri sıralanır, kutulara (bin, "sepet") bölünür, her kutu ortalama, medyan ya da sınır değerleriyle temsil edilir.
  - Bölme türleri: eşit genişlik (equal width; genişlik $(B - A)/N$) ve eşit derinlik/frekans (equal depth, equal frequency; her kutuda eşit sayıda örnek).
- Dönüşüm 3: Farklar ve oranlar (differences and ratios) (ekrandan, 01:45:00)
  - İki öz niteliğin farkı ya da oranıyla yeni, daha bilgi taşıyan öz nitelik üretilir.
  - Örnek: beden kitle indeksi $\text{BMI} = \dfrac{\text{kilo (kg)}}{\text{boy (m)}^2}$, boy ve kiloyu ayrı ayrı kullanmaktan daha anlamlıdır.
  - Hangi fark ya da oranın alınacağına alan uzmanı yön verir; rastgele oran alınmaz.
- Eksik veri (missing data) (ekrandan, 01:50:00)
  - Otomatik doldurma seçenekleri: (1) tek bir global sabit, (2) öz niteliğin ortalaması, (3) sınıf etiketi varsa o sınıfın öz nitelik ortalaması. Medyan da kullanılabilir.
  - Hocanın eklediği "sıfırıncı adım": önce eksik oranına bakılır; bir öz niteliğin yarısından fazlası eksikse o sütun silinebilir. Çok eksikli örnekler (satırlar) da silinebilir.
- Zamana bağlı veri (time-dependent data) (ekrandan, 02:15:00)
  - Zaman serisi $X = \{t(1), t(2), \dots, t(n)\}$; amaç çoğunlukla $t(n+1)$ ya da daha ilerideki bir değeri tahmin etmektir.
  - Pencere (window, time lag) tekniğiyle seri, girdi sütunları ve bir çıktı değeri olan standart tabloya çevrilir.
- Aykırı değer (outlier) analizi (ekrandan, 02:25:00)
  - Verinin genel akışına uymayan değerlerdir. Temizlik için tespit edilir, ama bazen asıl hedef odur (ör. kredi kartı sahteciliği).
  - İki boyutta görselleştirme ile bulunabilir; çok boyutlu veride matematiksel yöntem gerekir.
  - Boxplot analizi (tek değişkenli, univariate): beş sayı özeti (min, $Q_1$, medyan, $Q_3$, max), $\text{IQR} = Q_3 - Q_1$, sınırlar $Q_1 - 1.5\,\text{IQR}$ ve $Q_3 + 1.5\,\text{IQR}$ (ekrandan, 02:30:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Tabloda sayı görmek değişkenin nümerik olduğu anlamına gelmez
  - Kategoriyi temsil eden kodlar arasında uzaklık ya da sıralama hesaplanmaz; her öz niteliğin açıklaması okunmalıdır.
- Uzaklık hesaplayan algoritmalarda normalizasyon kesinlikle yapılmalıdır
  - Aksi halde büyük değerli öz nitelikler mesafeye baskın gelir.
- Decimal scaling hedef aralığı verimli kullanmaz
  - Örnekte $[-1, 1]$ yerine yalnız $[-0.834, 0.455]$ kullanılır; bu yüzden hoca bu yöntemi beğenmediğini söyledi. Min-max aralığın tamamını kullanır.
- Standart sapma hesabında $n - 1$ kullanılmalı
  - Örnek uzayında (sample space) çalışıldığı için bu derste varyans ve standart sapma hep $n - 1$'e bölünerek hesaplanır.
- Z-score normalizasyonu çok kullanışlıdır
  - Ortalamadaki değer 0'a, ortalamadan bir standart sapma uzaktaki değer 1'e gider; yeni değer "kaç standart sapma uzakta" bilgisini taşır.
  - Hangi normalizasyonun iyi olduğu probleme ve veriye göre değişir; hepsi denenip karşılaştırılır.
- Yarıdan fazlası eksik öz nitelik silinebilir
  - Radikal bir karardır ama çok eksikli öz nitelik bilgi taşımaz.
- Sınıf içi ortalama ile doldurma en akıllıca seçenektir
  - Yalnız sınıf etiketi varsa yapılabilir.
- Aykırı değer analizi çok önemli bir konudur
  - Boxplot her öz nitelik için ayrı yapılır; çok değişkenli (multivariate) yöntemler daha değerlidir.

## Kısa Tekrar Notları

- Satır = örnek (sample/instance/case), sütun = öz nitelik (feature/attribute).
- Nümerik: sıralama + uzaklık ilişkisi. Kategorik: yalnız eşitlik ilişkisi.
- Ham veri sorunları: eksik, bozulmuş, yanlış kaydedilmiş, yetersiz örneklenmiş veri.
- Decimal scaling: $v/10^k$, $\max|v'| < 1$; örnek $[-834, 455] \to [-0.834, 0.455]$, $k = 3$.
- Min-max $[0,1]$: $(v - \min)/(\max - \min)$.
- Z-score: $(v - \text{mean})/\text{sd}$, sd'de $n - 1$.
- Smoothing: binning (equal width / equal depth; mean, median, boundaries), regresyon, kümeleme, insan + bilgisayar.
- Bin boundaries: kutu uçları sabit kalır, aradaki değer en yakın sınıra gider; eşit uzaklıkta hangisi seçilse hata aynıdır.
- Differences and ratios: BMI = kilo / boy².
- Eksik veri: önce çok eksikli sütun/satırı sil, sonra sabit, öz nitelik ortalaması ya da sınıf içi ortalama/medyan ile doldur.
- Zaman serisi: pencere (time lag) ile tabloya çevir; çıktı nümeriktir; tahmin ufku uzadıkça hata artabilir.
- Boxplot: $\text{IQR} = Q_3 - Q_1$; $[Q_1 - 1.5\,\text{IQR},\ Q_3 + 1.5\,\text{IQR}]$ dışı aykırı değerdir.

## Detaylı Açıklamalar

- Normalizasyon örneği
  - Tek bir öz nitelik için veri $\{70, 90, 85, 95, 70, 90, 60\}$ verildi; 65 ve 85'in yeni değerleri istendi (ekrandan, 00:45:00).
  - $\min = 60$, $\max = 95$. Min-max $[0, 1]$: $65 \to 5/35 \approx 0.143$, $85 \to 25/35 \approx 0.714$.
  - Min-max $[-1, 1]$: $(60, -1)$ ve $(95, +1)$ noktalarından geçen doğru $v' = 2(v - 60)/35 - 1$. Hoca bu kısmı öğrencilere bıraktı; sonuçlar $65 \to -0.714$, $85 \to 0.429$ (python ile hesaplandı, derste verilmedi).
  - Z-score: ortalama $m = 80$, $s = \sqrt{\sum_{i=1}^{7}(x_i - m)^2 / 6} \approx 13.23$ (ekrandan, 00:55:00). $65 \to -1.134$, $85 \to 0.378$ (python ile hesaplandı, derste verilmedi).
- Binning örneği (ekrandan, 01:35:00)
  - Sıralı fiyatlar (dolar): 4, 8, 9, 15, 21, 21, 24, 25, 26, 28, 29, 34 (12 değer, 3 kutu).
  - Eşit derinlik: Kutu 1: 4, 8, 9, 15; Kutu 2: 21, 21, 24, 25; Kutu 3: 26, 28, 29, 34.
  - Ortalamayla yumuşatma (slayt): 9, 9, 9, 9 / 23, 23, 23, 23 / 29, 29, 29, 29. Kutu 2 ve 3'ün gerçek ortalamaları 22.75 ve 29.25'tir; slayt yuvarlamış.
  - Sınırlarla yumuşatma (slayt): 4, 4, 4, 15 / 21, 21, 25, 25 / 26, 26, 26, 34.
  - Eşit genişlik (derste tahtada, 01:40:00): aralık $34 - 4 = 30$, genişlik 10; kutular $[4, 14]$, $(14, 24]$, $(24, 34]$ → 4, 8, 9 / 15, 21, 21, 24 / 25, 26, 28, 29, 34. Sınırlarla: 4, 9, 9 / 15, 24, 24, 24 / 25, 25, 25, 25, 34.
  - Hata, gerçek değerle temsil eden değer arasındaki farktan hesaplanır ve örnek sayısına bölünerek ortalama hata bulunur. Bu örnekte sınırlarla yumuşatmanın toplam mutlak hatası (15) ortalamayla yumuşatmanınkinden (28.5) küçüktür (python ile hesaplandı).
- Eksik veri örneği (ekrandan, 01:55:00)
  - 20 örnek, 5 öz nitelik (V1–V5) tablosunda öz nitelik başına eksik sayısı 2, 2, 11, 6, 2; toplam 23 eksik (%23).
  - V3'ün %55'i eksik olduğu için önce V3 silinir (sıfırıncı adım). Sonra çok eksikli 3., 13. ve 15. örnekler satır doğrultusunda silinebilir.
  - Kalan boşluklar öz nitelik ortalamasıyla ya da sınıf etiketi varsa sınıf içi ortalamayla doldurulur.
- Zaman serisi örneği (ekrandan, 02:20:00)
  - $t(0)$–$t(10)$ arası 11 ölçüm, pencere 5: her örnekte 5 girdi (M1–M5) ve bir sonraki değer çıktı olur; 6 eğitim örneği oluşur. Son 5 ölçümle $t(11)$ tahmin edilir.
  - Günlük, saat başı ölçülen veride pencere 24 seçmek anlamlıdır. Çıktı 3 adım ilerideki değer de olabilir.
- Boxplot örneği (ekrandan, 02:40:00)
  - Yaş: 13, 15, 16, 16, 19, 20, 20, 21, 22, 22, 25, 25, 25, 25, 30, 33, 33, 35, 35, 35, 35, 36, 40, 45, 46, 52, 70 (27 değer).
  - Min 13, $Q_1 = 20$, medyan 25 (14. eleman), $Q_3 = 35$, max 70; IQR 15, $1.5\,\text{IQR} = 22.5$.
  - Alt sınır $-2.5$: 13 içeride, alt tarafta aykırı değer yok. Üst sınır 57.5: 70 sınırın üstünde, aykırı değerdir (ekrandan, 02:50:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
