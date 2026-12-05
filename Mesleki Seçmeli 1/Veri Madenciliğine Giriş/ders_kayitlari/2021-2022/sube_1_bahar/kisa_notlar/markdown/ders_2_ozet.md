# Ders 2 Çalışma Özeti

## Genel Konular

- Veri ön işlemenin (data preprocessing) önemi
  - Veri bilimi projelerinde zamanın büyük kısmı (hocaya göre yaklaşık %60-70) veri ön işlemeye gider.
  - Model seçimi ve hiperparametre ayarı sonucu sınırlı ölçüde değiştirir; veri kalitesi ve veri büyüklüğü çok daha belirleyicidir.
  - Ön işleme adımları: veriyi tanıma (betimleyici istatistik), veri temizleme, veri entegrasyonu, veri dönüşümü, veri azaltma (feature selection) ve ayrıklaştırma (discretization).
- Gerçek dünya verisinin sorunları (ekrandan, 00:10:00)
  - Eksik (incomplete): bazı attribute değerleri yoktur, örneğin `occupation=" "`. Kullanıcılar maaş, iş gibi bilgileri vermek istemeyebilir.
  - Gürültülü (noisy): hata ya da aykırı değer içerir, örneğin `Salary="-10"`.
  - Tutarsız (inconsistent): kodlarda ya da adlarda çelişki vardır, örneğin `Age="42"` ile `Birthday="03/07/1997"` uyuşmaz; eskiden rating `1,2,3` iken şimdi `A, B, C`; tekrar eden kayıtlar arasında farklılık.
  - Tekrarlı (duplicate) veri: sorgu hataları, aynı kolonun farklı adlarla kodlanması, birden çok kaynağın birleştirilmesi.
- Aykırı değer (outlier) ile gürültü (noise/error) farkı
  - Aykırı değer gerçekte var olabilen ama ortalamadan uzak bir değerdir (sınıf ortalaması 1,70 m iken 2 m boyunda basketbolcu). Veriden atılmaz.
  - Gürültü fiziksel olarak mümkün olmayan değerdir (negatif boy, 5 m boy, negatif maaş, sayı beklenen alana harf ya da garip semboller). Temizlenmelidir.
- Merkezi eğilim ölçüleri (ekrandan, 00:25:00)
  - Ortalama: $\bar{x} = \frac{1}{n}\sum_{i=1}^{n} x_i$ (örneklem), $\mu = \frac{\sum x}{N}$ (popülasyon).
  - Ağırlıklı ortalama: $\bar{x} = \frac{\sum_{i=1}^{n} w_i x_i}{\sum_{i=1}^{n} w_i}$. Slaytta ayrıca uç değerleri kesen "trimmed mean" geçer.
  - Medyan: sıralı verinin ortasındaki değer (çift sayıda değerde ortadaki iki değerin ortalaması). Aykırı değerlere karşı ortalamadan daha dirençlidir.
  - Mod: en sık görülen değer; unimodal, bimodal, trimodal olabilir.
- Dağılımın biçimi
  - Normal dağılımda ortalama, medyan ve mod aynı noktaya yakındır.
  - Sağa çarpık (right skew) veride uzun kuyruk sağdadır; ortalama kuyruğa doğru çekilir, medyan mod ile ortalama arasında kalır. Sola çarpıkta durum terstir.
- Kutu grafiği (boxplot) ve IQR (ekrandan, 00:30:00)
  - $IQR = Q_3 - Q_1$; kutunun içindeki çizgi medyandır.
  - Genel kural olarak $1.5 \cdot IQR$ sınırlarının dışındaki değerler aykırı değer sayılır.
- Varyans, standart sapma, örneklem ve popülasyon
  - Popülasyon varyansı $\sigma^2 = \frac{1}{N}\sum (x_i-\mu)^2$, örneklem varyansı $s^2 = \frac{1}{n-1}\sum (x_i-\bar{x})^2$ (serbestlik derecesi $n-1$). Standart sapma varyansın kareköküdür.
  - Tüm popülasyonu ölçmek (yaklaşık 20 milyonluk bir şehirde herkesin boyu) pratikte mümkün değildir; örneklem alınır (ekrandan, 00:35:00).
  - İyi örneklemin şartları: yeterli örnek sayısı, rastgele seçim, bağımsızlık. Bu şartlarla $s^2 \approx \sigma^2$ olur; merkezi limit teoremine göre örnek sayısı arttıkça örneklem istatistikleri popülasyondakine yakınsar.
  - Normal dağılımda ortalamadan ±1 standart sapma alanın yaklaşık %68'ini, ±2 standart sapma %95'ini, ±3 standart sapma %99,7'sini kapsar. ±2 standart sapma dışı nadir (aykırı) kabul edilir.
- Korelasyon (ekrandan, 00:40:00 ve 00:45:00)
  - Korelasyon nesneler arasındaki doğrusal ilişkiyi ölçer, değeri -1 ile +1 arasındadır.
  - Hesap: $p'_k = (p_k - mean(p))/std(p)$, $q'_k = (q_k - mean(q))/std(q)$, $correlation(p,q) = p' \bullet q'$.
  - Hedefle korelasyonu sıfıra yakın olan feature modele katkı sağlamaz. Hedefle neredeyse birebir korele bir feature ise hedefin kendisini girdi olarak vermek gibidir (data leakage).
- Benzerlik ve uzaklık
  - Basit attribute türleri için benzerlik/farklılık tablosu (ekrandan, 01:05:00): nominal, ordinal, interval/ratio.
  - Her satır bir vektördür; Öklid uzaklığı, Minkowski ailesi (Manhattan $r=1$, Öklid $r=2$, supremum $r=\infty$).
  - Uzaklık metriğinin şartları: pozitiflik, simetri, üçgen eşitsizliği.
  - İkili vektörler için Simple Matching ve Jaccard; vektörler için kosinüs benzerliği.
- Veri temizleme
  - Eksik değerler: satırı atmak, elle doldurmak, global sabitle ("unknown") doldurmak, attribute ortalamasıyla, aynı sınıfın ortalamasıyla (ya da medyanıyla) doldurmak, Bayes ya da karar ağacıyla en olası değeri tahmin etmek (ekrandan, 01:35:00).
  - Gürültü: binning ile düzleştirme, regresyon, kümeleme, insan denetimi.
- Veri entegrasyonu (ekrandan, 01:45:00)
  - Şema entegrasyonu (`A.cust-id ≡ B.cust-#`), varlık tanıma sorunu (Bill Clinton = William Clinton), değer çatışmaları (metrik ve İngiliz birimleri).
  - Farklı adlı ama aynı kolonlar korelasyonla ya da saçılım grafiğiyle bulunur.
- Veri dönüşümü: normalizasyon (ekrandan, 01:50:00)
  - Min-max, z-score ve ondalık ölçekleme (decimal scaling).
- Veri azaltma ve ayrıklaştırma
  - Veri azaltma (data cube aggregation, boyut azaltma, sıkıştırma, numerosity reduction) yalnız başlık olarak geçti.
  - Ayrıklaştırma: sayısal değerleri aralıklara/kategorilere çevirmek. Label encoding ve ikili (dummy) kodlama.

## Hocanın Özellikle Vurguladığı Kısımlar

- Veri ön işleme modellemeden daha önemlidir
  - Model ve hiperparametre seçimiyle elde edilecek kazanç, ön işleme ve veri büyüklüğünün etkisi kadar olmaz.
- Aykırı değer gürültü değildir
  - Gerçekte var olan uç değerler atılmamalıdır; yalnız mümkün olmayan değerler (hata) temizlenmelidir.
- Ortalama aykırı değerlere duyarlıdır, medyan daha dirençlidir
  - Eksik değer doldururken de ortalama yerine medyan, hatta sınıfa göre medyan daha uygun olabilir.
- Korelasyonun iki ucu da sorunludur
  - Sıfıra yakın korelasyonlu feature işe yaramaz; birebir korelasyon ise veri sızıntısıdır.
- Öklid uzaklığı ikili/seyrek vektörlerde yanıltıcı olabilir
  - Hiç ortak 1'i olmayan iki vektörle dört ortak 1'i olan iki vektör aynı Öklid uzaklığını verebilir; kosinüs benzerliği bu farkı yakalar.
- Ölçek farkı modeli yanıltır
  - Normalizasyon yapılmazsa büyük ölçekli bir değişken (maaş) uzaklığı ve modeli tek başına belirler. Bu yapay sinir ağları, SVM, k-NN gibi tüm modeller için risktir.

## Kısa Tekrar Notları

- Ön işleme adımları: temizleme, entegrasyon, dönüşüm, azaltma, ayrıklaştırma.
- Kirli veri: eksik, gürültülü, tutarsız, tekrarlı.
- Outlier gerçek ama nadir; noise/error mümkün olmayan değer.
- Sağa çarpık: mod < medyan < ortalama.
- $IQR = Q_3 - Q_1$, aykırı değer sınırı $1.5\cdot IQR$.
- Örneklem varyansı $n-1$'e, popülasyon varyansı $N$'ye bölünür.
- %68 - %95 - %99,7 kuralı.
- Korelasyon -1 ile +1 arasında; birim değişikliği korelasyonu değiştirmez.
- Ordinal benzerlik: $s = 1 - \frac{|p-q|}{n-1}$.
- Minkowski: $r=1$ Manhattan, $r=2$ Öklid, $r=\infty$ supremum.
- Metrik şartları: $d \ge 0$, $d(A,B)=d(B,A)$, $d(A,C) \le d(A,B)+d(B,C)$.
- SMC 0-0 eşleşmelerini sayar, Jaccard saymaz.
- $\cos(p_1,p_2) = \frac{p_1 \cdot p_2}{\|p_1\|\,\|p_2\|}$; 90° → 0, 0° → 1.
- Min-max: 73.000 → 0,709; z-score: 73.000 → 1,188.
- $k$ kategorili değişkenin ikili kodlaması için $k-1$ sütun yeter.

## Detaylı Açıklamalar

- Veri kalitesi ve gerçek dünya verisi
  - Veri kalitesinin tek bir standart tanımı yoktur; tutarlı, bütün, gerçeği yansıtan ve alakasız değer içermeyen veri kaliteli sayılır. Gerçek verilerde eksik alanlar (kullanıcının paylaşmadığı bilgiler, eski sistemde hiç toplanmamış kolonlar), sensör ve transfer hataları, metin girilen sayısal alanlar ("ayakkabıyla birlikte 1.70" gibi), statik tutulduğu için güncelliğini yitiren yaş kolonu gibi sorunlar sık görülür. Bunlar çözülmeden kurulan model yanlış sonuç üretir.
- Merkezi eğilim ve çarpıklık
  - Ortalama, iki uca yığılmış veride hiçbir gözlemin bulunmadığı bir noktaya düşebilir; birkaç basketbolcu da sınıfın boy ortalamasını yukarı çeker. Medyan sıralamaya dayandığı için bu etkiden az etkilenir. Mod sıklığa dayanır ve her zaman merkezde olmayabilir. Görselleştirme (histogram, boxplot) çarpıklığı sayılardan daha hızlı gösterir.
- Örneklem ve popülasyon
  - Hocanın örneğinde İstanbul'daki otobüs kapılarının yüksekliğini belirlemek için şehrin ortalama boyunu bilmek gerekir. Herkesi ölçmek hem süre hem değişen nüfus yüzünden imkânsızdır. Yeterince büyük, rastgele ve bağımsız bir örneklem alınır. Yalnız bir anaokulunda ölçüm yapılırsa (seçilme olasılıkları eşit değil) ortalama 90 cm gibi yanlış bir değer çıkar; aynı kişiyi ya da aynı aileden kişileri tekrar tekrar seçmek bağımsızlığı bozar. Küçük bir hata payı karar için önemli değildir.
  - Bir öğrencinin sorusu üzerine standart sapma bölgeleri örneklendi: ortalama 165, standart sapma 10 ise rastgele seçilen bir kişinin 155-175 arasında olma olasılığı yaklaşık %68, 145-185 arasında olma olasılığı yaklaşık %95'tir. Bunun dışı %5'in altında bir olasılıktır.
- Korelasyon ve feature seçimi
  - Kredi geri ödeme tahmininde maaş, eğitim, işin niteliği gibi feature'ların hedefle ilişkisi beklenir; tuttuğu takım gibi bir feature ise sıfır korelasyonludur ve atılmalıdır. Bir feature hedefle birebir aynıysa model yeni bir şey öğrenmez; tahmin edilmek istenen şey girdi olarak verilmiş olur.
- Benzerlik hesapları
  - Ordinal örnek: eğitim düzeyi ilkokul 1, ortaokul 2, lise 3, üniversite 4, yüksek lisans 5 diye kodlanırsa üniversite ile ortaokul arasındaki benzerlik $1 - \frac{|4-2|}{5-1} = 0{,}5$ olur.
  - İki boyutlu çizimde (ekrandan, 01:10:00) $d_1(p_1,p_2)=\sqrt{(x_1-x_2)^2+(y_1-y_2)^2+\dots}$, $d_2(p_1,p_3)=\sqrt{(x_1-x_3)^2+(y_1-y_3)^2+\dots}$ ve $sim = 1/d$ yazıldı; $d_1 < d_2$ olduğundan $p_1$, $p_2$'ye daha çok benzer. Benzerlik uzaklıkla ters orantılıdır.
  - Öklid ve kosinüs karşılaştırması (ekrandan, 01:20:00 ve 01:25:00): $P_1 = 100000$, $P_2 = 000001$ ve $P_3 = 111110$, $P_4 = 011111$. İki çiftin Öklid uzaklığı da $\sqrt{2}$'dir. Kosinüs ise $\cos(P_1,P_2) = 0/(1\cdot 1) = 0$, $\cos(P_3,P_4) = 4/(\sqrt{5}\sqrt{5}) = 0{,}8$ verir. Sezgiye uyan sonuç kosinüsündür.
- Eksik değer ve gürültü
  - Sınıf etiketli bir tabloda boş $x_3$ değerleri tüm kolonun ortalamasıyla değil, o satırın sınıfına (A, B, C) ait değerlerin ortalaması ya da medyanıyla doldurulabilir. En iyi yol diğer feature'lardan (örneğin $x_1=5$, $x_2=20$, $x_4=32$) Bayes ya da karar ağacıyla en olası değeri tahmin etmektir. Hoca, okyanus üzerinde sinyali kaybolan bir uçağın arama alanını daraltmada da olasılıksal (Bayes) yöntemlerin kullanıldığını benzetme olarak anlattı.
  - Binning: sıralı veri eşit sayıda elemanlı kutulara bölünür, sonra her kutu ortalamasıyla ya da en yakın kutu sınırıyla düzleştirilir. Hocanın örneğinde ilk kutu 4, 8, 9, 15'tir; sınırlara göre düzleştirmede 8 ve 9, 4'e daha yakın olduğu için 4 olur, 15 kalır. İkinci kutuda 21, 21, 24, 25 için 24, 25'e yaklaşır. <!-- BELİRSİZ: binning slaydının tamamı karede yok; diğer kutuların değerleri doğrulanamadı. -->
  - Regresyon: veriye $y = mx + b$ doğrusu uydurulur (ekrandan, 01:40:00); gürültü sayılan nokta doğrudaki karşılığıyla değiştirilir.
  - Kümeleme: çok az elemanlı küçük kümeler potansiyel gürültü ya da aykırı değerdir.
- Normalizasyon
  - Yaş, medeni durum ve maaş içeren bir tabloda Öklid uzaklığı hesaplanınca maaş farkı (örneğin 5.000 ile 50.000 arasında 45.000) karesi alınınca diğer farkları tamamen ezer. <!-- BELİRSİZ: tahtadaki tablonun tam değerleri karede yok, altyazıda tutarsız. -->
  - Min-max: $v' = \frac{v-min_A}{max_A-min_A}(new\_max_A-new\_min_A)+new\_min_A$. Gelir aralığı 12.000-98.000, [0,1]'e: $\frac{73.000-12.000}{98.000-12.000}(1-0)+0 = 0{,}709$ (ekrandan, 01:55:00).
  - Z-score: $v' = \frac{v-\mu_A}{\sigma_A}$. $\mu=54.000$, $\sigma=16.000$ için $\frac{73.000-54.000}{16.000} = 1{,}188$ (ekrandan, 01:55:00). Tahtadaki yaş örneğinde ortalama 42, standart sapma 8 alındı; 50 → +1, 58 → +2, 66 → +3, 34 → −1, 26 → −2, 18 → −3 olur (ekrandan, 02:10:00).
  - Ondalık ölçekleme: $v' = v/10^j$, $j$ en küçük tam sayı öyle ki $\max(|v'|) < 1$.
  - Hocaya göre iki yöntem arasında performans farkı genellikle küçüktür; z-score verinin normal dağıldığını varsayar, satır sayısı az ve dağılım normal değilse küçük farklar olabilir. Küçük aralıklara (0-1) sıkıştırmak genellikle tercih edilir.
- Ayrıklaştırma ve kodlama (ekrandan, 02:05:00)
  - Yaş değerleri $[0-18)$ çocuk, $[18-55]$ genç, $55$ üstü yaşlı diye kategorilere çevrilir. Label encoding ile çocuk 0, genç 1, yaşlı 2 yapılır. İkili kodlamada her kategori için bir sütun (C, G, Y) açılabilir; ama $k$ kategori için $k-1$ sütun yeterlidir, çünkü hepsi 0 olan satır kalan kategoriyi gösterir. 5 kategori için 4 sütun gerekir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
