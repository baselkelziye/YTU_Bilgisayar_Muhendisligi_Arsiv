# Ders 7 Genişletilmiş Notu: Karar Ağaçlarında Bölme Ölçütleri, Aşırı Uyum ve Budama; Bayes Sınıflandırma

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın. Ders büyük ölçüde İngilizce anlatıldı; altyazının Türkçe kısımlarının çoğu anlamsız Whisper tekrarlarından oluştuğu için bu yerlerdeki içerik slayt ve çizim karelerinden tamamlandı.

## İçindekiler

- 1. En İyi Bölmenin Seçilmesi: Tekrar
- 2. Gini İndeksi ve Bilgi Kazancı
- 3. Sürekli Özniteliklerde Eşik Seçimi
- 4. Entropi ve Yanlış Sınıflandırma Hatası
- 5. Ağacı Ne Zaman Durdurmalı: Aşırı Uyum
- 6. Karar Ağaçlarının Avantajları
- 7. Eksik Uyum, Aşırı Uyum ve Genelleme Hatası
- 8. Ön Budama, Son Budama ve MDL
- 9. Son Budama Örnekleri
- 10. Eksik Değerlerin Ele Alınması
- 11. Olasılığa Dayalı Sınıflandırma ve Bayes Teoremi
- 12. Naive Bayes Sınıflandırıcı
- 13. Naive Bayes Örnekleri ve Sıfır Olasılık Sorunu
- 14. Naive Bayes'in Özellikleri
- Örnek Sorular

## 1. En İyi Bölmenin Seçilmesi: Tekrar

Ders, karar ağaçlarında kalınan yerden, en iyi bölmenin nasıl belirleneceği sorusuyla başladı (00:04:06). Slaytta bölmeden önce 10 kayıt sınıf 0 (C0), 10 kayıt sınıf 1 (C1) içeren bir veri kümesi ve üç aday test vardı (ekrandan, 00:05:00). Hoca bunları A, B ve C diye adlandırdı:

| Test | Dallar ve sınıf sayıları (C0, C1) |
|---|---|
| A: Own Car? | Yes: (6, 4); No: (4, 6) |
| B: Car Type? | Family: (1, 3); Sports: (8, 0); Luxury: (1, 7) |
| C: Student ID? | $c_1, \dots, c_{20}$: her dalda tek kayıt, (1, 0) ya da (0, 1) |

Hoca, öznitelik seçerken hangi ölçütün kullanıldığını sordu. Bir öğrencinin cevabı, bölmeleri en homojen hâle getiren özniteliğin aranmasıydı. Bölmeden önce veri heterojense, bölme sonrasında alt düğümleri en saf yapan öznitelik tercih edilir.

### 1.1 Neden C değil?

C (öğrenci kimliği) 20 kaydı 20 ayrı yaprağa dağıtır; her yaprakta tek bir değer, 1 ya da 0, bulunur (00:07:34). Görünüşte tahmin tamdır, ama bu bir genelleme değildir. Hocanın ifadesiyle, herkes tekil olduğunda tahmin etmenin bir anlamı kalmaz; amaç, bilinmeyen kayıtlar için genellenebilecek bir dağılım bulmaktır. Bu yüzden C, doğruluğu ne kadar yüksek görünürse görünsün iyi bir seçim değildir.

### 1.2 A mı, B mi?

Bir öğrenci, A'nın grupları B kadar homojen ayırmadığını söyledi (00:09:57). Hoca da görsel olarak bunun görüldüğünü onayladı: A saflığı biraz artırır ama B'deki Sports (8, 0) ve Luxury (1, 7) dalları kadar net değildir. Bunu sayısal olarak karşılaştırmak için kirlilik ölçüleri kullanılır; Gini bunlardan biridir.

## 2. Gini İndeksi ve Bilgi Kazancı

### 2.1 Bilgi kazancı fikri

Hoca kazancı şöyle tanımladı (00:12:39): A özniteliği için kazanç, başlangıçtaki (ebeveyn) Gini'den bölme sonrası birleşik Gini'nin çıkarılmasıdır.

$$Gain_A = Gini(M_0) - Gini(M_{12}), \qquad Gain_B = Gini(M_0) - Gini(M_{34})$$

Burada $M_0$ bölmeden önceki düğüm, $M_1, M_2$ A ile bölmenin, $M_3, M_4$ B ile bölmenin alt düğümleridir. Başlangıç durumu bütün öznitelikler için aynı olduğundan fark tamamen alt düğümlerden gelir. Alt düğümlerin Gini'si ne kadar düşerse önceki ve sonraki değer arasındaki boşluk, yani bilgi kazancı, o kadar büyür. Kazancı en büyük olan öznitelik seçilir.

### 2.2 Gini tanımı

Slayttaki tanım (ekrandan, 00:15:00):

$$GINI(t) = 1 - \sum_j [p(j \mid t)]^2$$

$p(j \mid t)$, $t$ düğümünde $j$ sınıfının göreli sıklığıdır. Kayıtlar bütün sınıflara eşit dağıldığında Gini en büyük değerini, $1 - 1/n_c$, alır; bu en az ilginç bilgidir. Bütün kayıtlar tek sınıftaysa Gini 0'dır; bu en ilginç bilgidir. Slayttaki dört örnek:

| C1 | C2 | Gini |
|---|---|---|
| 0 | 6 | 0.000 |
| 1 | 5 | 0.278 |
| 2 | 4 | 0.444 |
| 3 | 3 | 0.500 |

### 2.3 Tahtadaki Gini hesabı

Hoca örneği çizim tahtasında çözdü (ekrandan, 00:20:00). Kökte 10 evet, 10 hayır vardır:

$$Gini = 1 - \left(\tfrac{10}{20}\right)^2 - \left(\tfrac{10}{20}\right)^2 = 1 - \tfrac14 - \tfrac14 = \tfrac12 = 0.5$$

Bölmeden sonra bir düğümde 8 hayır ve 12 evet olsun. Olasılıklar $P(N) = 8/20 = 2/5$, $P(Y) = 12/20 = 3/5$:

$$Gini = 1 - \left[\left(\tfrac25\right)^2 + \left(\tfrac35\right)^2\right] = \tfrac{25}{25} - \tfrac{4}{25} - \tfrac{9}{25} = \tfrac{12}{25} = 0.48$$

Saf düğümde (örneğin 0 ve 6) olasılıklar 0 ve 1 olduğundan $1 - 0 - 1 = 0$ çıkar. Tamamen heterojen düğümde (3 evet, 3 hayır) $1 - 1/4 - 1/4 = 0.5$ olur (00:21:05). Bir öğrencinin sorusu üzerine hoca, örnekteki toplamın 40 değil 20 olduğunu düzeltti; fikir aynıdır.

### 2.4 İkili öznitelikte ağırlıklı Gini

Slayttaki örnekte (ekrandan, 00:25:00) ebeveyn düğümde C1 = 6, C2 = 6, Gini = 0.500'dür. B özniteliği Yes dalına N1 = (5, 2), No dalına N2 = (1, 4) gönderir.

- $Gini(N1) = 1 - (5/7)^2 - (2/7)^2 = 0.408$
- $Gini(N2) = 1 - (1/5)^2 - (4/5)^2 = 0.320$

Hoca önce aritmetik ortalamayı hesapladı: $(0.408 + 0.320)/2 = 0.728/2 = 0.364$ (00:25:01). Ardından bunun doğru olmadığını, çünkü sol dalda 7, sağ dalda 5 kayıt bulunduğunu açıkladı. Ağırlıklı ortalama:

$$Gini(Children) = \tfrac{7}{12}\cdot0.408 + \tfrac{5}{12}\cdot0.320 = 0.371$$

**Soru:** Sol tarafta 7, sağ tarafta 5 kayıt varken payda neden 12? **Cevap:** Ebeveynde 6 + 6 = 12 kayıt vardır; her dalın ağırlığı kendi kayıt sayısının ebeveyndeki toplam kayıt sayısına oranıdır (00:26:45).

> **Hocanın vurgusu:** Gini ve entropi birleştirilirken aritmetik ortalama değil, ağırlıklı ortalama kullanılır.

### 2.5 Kategorik öznitelikte Gini

Bir sonraki slaytta (ekrandan, 00:25:00, sonraki slayt önizlemesi) "CarType" için sayım matrisleri yer alıyor. Çok yollu bölmede Family (C1 = 1, C2 = 4), Sports (2, 1), Luxury (1, 1) dalları için Gini 0.393; iki yollu bölmelerde {Sports, Luxury} | {Family} için 0.400, {Sports} | {Family, Luxury} için 0.419 bulunur. Her farklı değer için sınıf sayımları toplanır ve kararlar bu sayım matrisiyle verilir.

## 3. Sürekli Özniteliklerde Eşik Seçimi

Önceki örnekte "Taxable Income > 80K" gibi bir test vardı. Hoca, sürekli bir değişken için bu eşiğin nasıl bulunacağını anlattı (00:27:16). Slayttaki ilkeler (ekrandan, 00:30:00):

- Tek bir değere dayalı ikili karar kullanılır.
- Bölme değeri için birçok seçenek vardır; olası bölme değeri sayısı farklı değer sayısına eşittir.
- Her bölme değerinin bir sayım matrisi vardır: $A < v$ ve $A \ge v$ bölümlerindeki sınıf sayıları.
- Basit yöntem: her $v$ için veriyi tarayıp sayım matrisini toplamak ve Gini'yi hesaplamak. Bu hesap açısından verimsizdir, çünkü iş tekrarlanır.

Hoca değerleri tahtada sıraladı: 60, 70, 75, 85, 90, 95, 100, 125, 220 (ekranda bir de 120 vardır). İlk iki değerin ortası olan 65 eşiği için "65'ten küçük" ve "65'ten büyük" taraflarının Gini'leri hesaplanır ve ağırlıklı ortalaması alınır. Sonra sıradaki iki değerin ortasına (72.5 gibi) geçilir ve işlem tekrarlanır.

Verimli yöntemde (sonraki slayt) değerler sıralanır, doğrusal tarama sırasında sayım matrisi güncellenir ve en küçük Gini veren konum seçilir:

| Sıralı değer | 60 | 70 | 75 | 85 | 90 | 95 | 100 | 120 | 125 | 220 |
|---|---|---|---|---|---|---|---|---|---|---|
| Cheat | No | No | No | Yes | Yes | Yes | No | No | No | No |

| Bölme konumu | 55 | 65 | 72 | 80 | 87 | 92 | 97 | 110 | 122 | 172 | 230 |
|---|---|---|---|---|---|---|---|---|---|---|---|
| Gini | 0.420 | 0.400 | 0.375 | 0.343 | 0.417 | 0.400 | 0.300 | 0.343 | 0.375 | 0.400 | 0.420 |

En küçük Gini 97 konumundadır (0.300): solda 3 Yes, 3 No; sağda 0 Yes, 4 No kalır. Tablo değerleri python ile yeniden hesaplanıp doğrulandı.

**Soru:** Bütün değerler tekil olsaydı bu hesap ağır olur mu? **Cevap:** Sorun ancak öznitelikteki her değer tekil olduğunda çıkar; $n$ farklı değer için hesap $n$ kez tekrarlanır (00:32:12).

## 4. Entropi ve Yanlış Sınıflandırma Hatası

### 4.1 Entropi

İkinci ölçüt entropidir (00:33:32). Gini'ye benzer; tek fark formüldür. Olasılık kendi logaritmasıyla çarpılır (ekrandan, 00:35:00):

$$Entropy(t) = -\sum_j p(j \mid t)\log_2 p(j \mid t)$$

Slayttaki örnekler:

- (0, 6): $P(C1) = 0/6 = 0$, $P(C2) = 6/6 = 1$. $Entropy = -0\log 0 - 1\log 1 = -0 - 0 = 0$. Hoca, $\log 1 = 0$ olduğunu hatırlattı; saf durumda entropi de Gini gibi 0'dır.
- (1, 5): $P(C1) = 1/6$, $P(C2) = 5/6$. $Entropy = -(1/6)\log_2(1/6) - (5/6)\log_2(5/6) = 0.65$. Heterojenlik arttıkça entropi hızla yükselir.
- (2, 4): $Entropy = -(2/6)\log_2(2/6) - (4/6)\log_2(4/6) = 0.92$.
- (3, 3): tamamen heterojen durumda entropi 1'dir.

> **Ders sonrası not:** Slaytta (1, 5) satırında ikinci terim $-(5/6)\log_2(1/6)$ diye yazılmış; doğrusu $-(5/6)\log_2(5/6)$'dır. Sonuç olan 0.65 doğru formüle karşılık gelir.

Bilgi kazancı entropiyle de tanımlanır (ekrandan, 00:35:00, sonraki slayt önizlemesi):

$$GAIN_{split} = Entropy(p) - \left(\sum_{i=1}^{k}\frac{n_i}{n}Entropy(i)\right)$$

Ebeveyn $p$, $k$ bölüme ayrılır; $n_i$, $i$. bölümdeki kayıt sayısıdır. Bölmenin sağladığı entropi azalmasını ölçer; kazancı en büyük bölme seçilir. ID3 ve C4.5'te kullanılır. Dezavantajı, her biri küçük ama saf çok sayıda bölüm üreten bölmeleri tercih etme eğilimidir. Hoca da C4.5'in entropi kullandığını, bazı algoritmaların Gini kullandığını ve güncel kütüphanelerin ölçütü bir parametreyle seçtirdiğini söyledi (00:36:55).

### 4.2 Yanlış sınıflandırma hatası

Son ölçüt yanlış sınıflandırma hatasıdır (00:37:15):

$$Error(t) = 1 - \max_i P(i \mid t)$$

- Homojen durumda olasılıklar 0/6 = 0 ve 6/6 = 1'dir; en büyüğü 1, hata $1 - 1 = 0$.
- Eşit dağılımda (3, 3) $1 - \max(1/2, 1/2) = 1/2$. Hata da heterojen durumda en büyük değerine, 0.5'e ulaşır.

### 4.3 Üç ölçütün karşılaştırılması

İki sınıflı problem için slayttaki grafikte yatay eksen $p$, dikey eksen ölçüt değeridir (ekrandan, 00:40:00). Üçü de $p = 0$ ve $p = 1$'de (tamamen homojen) 0'dır ve $p = 0.5$'te (tamamen heterojen) en büyük değerlerine ulaşır: entropi 1'e, Gini ve hata 0.5'e. Hoca farkı şöyle özetledi: yanlış sınıflandırma hatası doğrusal, Gini polinom, entropi logaritmik bir fonksiyondur. Üçünden herhangi biri kullanılabilir. Entropi ve Gini sınıf dağılımındaki değişime daha duyarlıdır; hata doğrusal olduğu için daha az duyarlıdır, ama sonunda aynı ya da çok yakın sonuçlar elde edilir (00:39:49).

## 5. Ağacı Ne Zaman Durdurmalı: Aşırı Uyum

Ağaç kurmanın açık sorularından biri, büyütmenin nerede durdurulacağıdır (00:40:34). Hoca tahtada örnek verdi: 10 evet, 10 hayır olan bir düğüm bölünür, alt düğümler yeniden bölünür ve bu sürdürülürse sonunda (2, 0), (1, 2) gibi çok küçük yapraklara inilir.

Hocanın benzetmesi (00:42:52): "Müşteri evliyse ve şu kadar maaş alıyorsa krediyi öder" gibi bir kural genellenebilir. Ama "evliyse, şu semtte oturuyorsa, şu kadar kazanıyorsa ve üçüncü katta yaşıyorsa" kuralı çok özeldir, genellenemez. Ağaç bu tür kurallara kadar büyütülürse eğitim ile test arasında bir hata boşluğu oluşur. Eğitim hatası model karmaşıklığı arttıkça düşmeye devam eder, test hatası ise bir noktadan sonra artar. Bu, modelin aşırı uyum (overfitting) yaptığını gösterir. Hoca bunu tahtada "error"–"complexity" eksenli bir grafikle çizdi: alttaki eğri eğitim, üstteki eğri test hatasıdır ve aradaki fark "gap" olarak işaretlendi (ekrandan, 00:45:00).

Erken durdurma için algoritmalarda en büyük derinlik (maximum depth), en az bölme örnek sayısı (minimum split), en az yaprak örnek sayısı (minimum leaf samples) gibi parametreler vardır (00:45:09). Bu ön budamadır (pre-pruning): örneğin ağaç derinliği üçle sınırlanabilir. Bir düğümü %100 saf yapmak için onu daha da bölmek gerekir; bu ek maliyet ve daha çok tekil durum demektir. Daha genellenebilir bir çözüm için yaprakta bir miktar hataya izin vermek kabul edilebilir; düğüm tamamen homojen olmak zorunda değildir (00:46:22).

## 6. Karar Ağaçlarının Avantajları

Slayttaki avantajlar (ekrandan, 00:50:00):

- Kurulması ucuzdur.
- Bilinmeyen kayıtları sınıflandırmada çok hızlıdır.
- Küçük ağaçlarda yorumlanması kolaydır.
- Birçok basit veri kümesinde doğruluğu diğer sınıflandırma teknikleriyle karşılaştırılabilir düzeydedir.

Hoca yorumlanabilirliğin önemini vurguladı (00:48:58). Sinir ağlarında modelin ağırlıkları vardır, ama modelin neden şu ya da bu kararı verdiğini açıklamanın bir yolu yoktur. Karar ağacı ise çok yorumlanabilirdir. Ayrıca tek bir ağaç çok doğru olmasa da ağaçlardan bir topluluk (ensemble) kurularak çok yüksek doğruluk elde edilebilir; boosting ve bagging algoritmaları ağaç mekanizmalarını kullanır (00:50:00).

Sıradaki slaytta sınıflandırmanın pratik sorunları sıralanıyor: eksik uyum ve aşırı uyum, eksik değerler, sınıflandırma maliyetleri.

## 7. Eksik Uyum, Aşırı Uyum ve Genelleme Hatası

### 7.1 Aşırı uyum ve eksik uyum

Aradan sonra (01:06:44) hoca konuya devam etti. Model karmaşıklaştığında eğitimde iyi, gerçek hayatta ya da testte kötü çalışır ve iki başarım arasında büyük bir boşluk oluşur. Aşırı uyum için kesin bir sayı yoktur, ama genelde bu boşluk %5'i aşınca aşırı uyumdan söz edilir (01:08:00). Bir noktaya kadar düğüm sayısını, yani model karmaşıklığını artırmak hem eğitim hem test hatasını düşürür; o noktadan sonra test hatası artmaya başlar.

Slayttaki grafikte (ekrandan, 01:10:00) yatay eksen düğüm sayısı (0–300), dikey eksen hata yüzdesidir (5–45). Eğitim hatası sürekli düşer; test hatası yaklaşık 180 düğümden sonra yükselir ve bu bölge "Overfitting" diye işaretlidir. Slayttaki tanım: eksik uyum (underfitting), modelin çok basit olduğu, eğitim ve test hatalarının ikisinin de büyük olduğu durumdur. Hoca bunu bir futbol tahmin modeli örneğiyle anlattı. <!-- BELİRSİZ: Futbol örneğinin ayrıntısı altyazıda Whisper tekrarları nedeniyle okunamıyor. -->

### 7.2 Aşırı uyumun nedenleri

- **Gürültü:** Model eğitim hatasını düşürmek için gürültülü noktaya göre ek hiper düzlemler çizer; karar sınırı bozulur ve model tekil durumları öğrenmeye çalışır (01:11:34). Sonraki slaytın başlığı "Overfitting due to Noise"dur: karar sınırı bir gürültü noktası yüzünden bozulmuştur (ekrandan, 01:10:00).
- **Yetersiz örnek:** Veride genelleme yapacak kadar temsil yoksa model eksik noktaları öğrenmeye çalışır ve aşırı uyum yine oluşur (01:12:02).

### 7.3 Aşırı uyumla başa çıkma

Hoca öğrencilere genel olarak aşırı uyumun nasıl aşılacağını sordu (01:12:44). Bir öğrenci daha fazla veri önerdi; hoca bunun bir yol olduğunu onayladı. Diğer yollar: mümkünse gürültüyü temizlemek, modeli küçültmek, yani düzenlileştirme (regularization) uygulamak ve karar ağacında ağacı kesmek (budamak). Yöntem algoritmaya göre değişir (01:14:29).

### 7.4 Genelleme hatasının tahmini

Hoca eğitim hatasını $e_T$ (bütün eğitim kayıtlarındaki hataların toplamı) ve test hatasını (test hatalarının toplamı) tanımladı (01:15:28). İki yaklaşım vardır:

- **İyimser yaklaşım:** Test hatası eğitim hatasına eşit varsayılır.
- **Kötümser yaklaşım:** Daha çok dal cezalandırılmalıdır, çünkü dal sayısı aşırı uyum riskini artırır. Her yaprak düğüm için hata ölçüsüne 0.5 eklenir; dört ek yaprak varsa $4 \times 0.5$ eklenir (01:16:45).

**Örnek (01:17:44):** 1000 kayıtlık eğitim kümesinde 30 yapraklı bir ağaç 10 hata yapıyor.

- İyimser hata: $10/1000 = \%1$. Hoca bunun eğitim için kötü olmadığını söyledi.
- Kötümser hata: $30 \times 0.5 = 15$ ek hata; toplam $(10 + 15)/1000 = 25/1000 = \%2.5$.

İki sonuç arasında 1 ile 2.5 arasında bir boşluk vardır.

> **Hocanın vurgusu:** Sonuçları benzer iki modelden her zaman daha basit olanı seçilmelidir; basit modeller daha iyi genellenir, karmaşık modellerin aşırı uyum yapma olasılığı daha yüksektir (01:19:05).

Model maliyeti, yanlış sınıflandırma hatası ile bir düzenlileştirme teriminin, yani modelin maliyetinin (yaprak düğüm sayısı) toplamıdır (01:20:10).

> **Ek bilgi (derste anlatılmadı):** "Benzer sonuç veren modellerden basit olanı seçilmeli" ilkesi literatürde Occam'ın usturası (Occam's razor) olarak bilinir.

## 8. Ön Budama, Son Budama ve MDL

### 8.1 Ön budama koşulları

Slayttaki ön budama (erken durma kuralı) koşulları (ekrandan, 01:20:00, sonraki slayt önizlemesi):

- Algoritma ağaç tamamen büyümeden durdurulur.
- Tipik durma koşulları: bütün örnekler aynı sınıftaysa; bütün öznitelik değerleri aynıysa.
- Daha kısıtlayıcı koşullar: örnek sayısı kullanıcının belirlediği bir eşiğin altındaysa; sınıf dağılımı mevcut özniteliklerden bağımsızsa (örneğin $\chi^2$ testiyle); düğümü genişletmek Gini ya da bilgi kazancı gibi kirlilik ölçülerini iyileştirmiyorsa.

Hoca $\chi^2$ testinin bir öznitelik dağılımı ile bağımlı değişken arasında ilişki olup olmadığını denetlediğini, ama nasıl uygulandığının bu ders için önemli olmadığını söyledi (01:21:24).

### 8.2 Son budama ve ccp_alpha

Son budama için MDL ya da maliyet-karmaşıklık budaması (cost-complexity pruning) gibi mantıklar kullanılır (01:21:41). Algoritmalarda bunun için `ccp_alpha` hiper parametresi vardır. Bu bir düzenlileştirme parametresidir; 0.01, 0.2 gibi değerler alır ve bir düğümde kabul edilebilir heterojenlik yüzdesini belirtir. Eşik aşılırsa ilgili yaprak kesilir.

Hocanın gösterdiği grafikte mavi eğri eğitim doğruluğu, turuncu eğri test doğruluğudur; yatay eksende `ccp_alpha` değerleri vardır (01:22:07). En küçük `ccp_alpha` değerlerinde eğitim %100, test yalnız %80 doğruluktadır; bu aşırı uyumdur. Düzenlileştirme artırılıp model sadeleştirildikçe eğriler yaklaşır; hoca uygun değer olarak 0.015 civarını gösterdi (01:23:59). <!-- BELİRSİZ: Grafiğin karesi okunmadı; değerler altyazıdan alındı. -->

### 8.3 Minimum tanım uzunluğu (MDL)

Slayttaki gösterim (ekrandan, 01:20:00): A kişisinde X ve y değerleri bilinen bir tablo, B kişisinde ise y değerleri "?" olan aynı X'ler vardır. A, B'ye ya bütün y değerlerini ya da bir karar ağacı modelini ve modelin hatalarını gönderir. Slayttaki ağaç: kökte "A?" testi; Yes dalı 0, No dalı "B?" testine gider; B1 dalı "C?" testine (C1 → 0, C2 → 1), B2 dalı 1'e gider.

$$Cost(Model, Data) = Cost(Data \mid Model) + Cost(Model)$$

- Maliyet, kodlama için gereken bit sayısıdır; en az maliyetli model aranır.
- $Cost(Data \mid Model)$ yanlış sınıflandırma hatalarını kodlar.
- $Cost(Model)$ düğüm kodlamasını (çocuk sayısı) ve bölme koşulu kodlamasını kullanır.

Hoca MDL'nin özünü şöyle anlattı (01:24:48): Bir düğüme üç yaprak eklemek hata ölçüsünde anlamlı bir iyileşme sağlıyor mu? Sağlamıyorsa karmaşıklık artırılmamalıdır. Bunun için her yaprağa bir ceza puanı eklenir.

## 9. Son Budama Örnekleri

### 9.1 Dört dallı bölme

Slayttaki örnek (ekrandan, 01:25:00): düğümde Class = Yes 20, Class = No 10 kayıt vardır.

- Bölme öncesi eğitim hatası: azınlık sınıfı 10 kayıt, $10/30$.
- Bölme öncesi kötümser hata: $(10 + 0.5)/30 = 10.5/30$.

A özniteliği düğümü dört yaprağa böler:

| Dal | A1 | A2 | A3 | A4 |
|---|---|---|---|---|
| Class = Yes | 8 | 3 | 4 | 5 |
| Class = No | 4 | 4 | 1 | 1 |

- Bölme sonrası eğitim hatası: her dalda azınlık sayıları $4 + 3 + 1 + 1 = 9$, yani $9/30$.
- Bölme sonrası kötümser hata: $(9 + 4 \times 0.5)/30 = 11/30$.

Bölmeden sonra eğitim hatası 10/30'dan 9/30'a düşmüştür, ama dört yaprağın getirdiği karmaşıklık cezasıyla kötümser hata 10.5/30'dan 11/30'a çıkmıştır. Bu yüzden bölme budanmalıdır (PRUNE!), yani bu yapraklar kesilmelidir (01:27:21).

### 9.2 İki durum: iyimser ve kötümser hata

Sonraki slaytta iki durum vardır (ekrandan, 01:30:00):

- Durum 1: yapraklar (C0: 11, C1: 3) ve (C0: 2, C1: 4).
- Durum 2: yapraklar (C0: 14, C1: 3) ve (C0: 2, C1: 2).

**Durum 1:** Bölme öncesi düğümde C0 = 13, C1 = 7 vardır; hata $7/20$. Bölme sonrası hata $3 + 2 = 5$, yani $5/20$. Kötümser hata $5/20 + 2 \times 0.5/20 = 6/20$. Hoca başlangıçtaki toplam hatanın 7/20 olduğunu, bu yüzden bölmenin iyileştirme sağladığını söyledi. Hem iyimser hem kötümser yaklaşımda bu durum budanmaz (01:29:26).

**Durum 2:** Hoca bölme öncesi ve sonrasındaki hatanın ikisini de 5/20 aldı. İyimser yaklaşımda iki hata eşittir, budamaya gerek yoktur. Kötümser yaklaşımda iki yaprak için $2 \times 0.5 = 1$ eklenir, hata 6/20 olur. Hata arttığı için ikinci durum budanmalıdır (01:30:10). Slayttaki ipucuna göre iyimser hatada iki durumda da budama yapılmaz.

> **Ders sonrası not:** Hoca Durum 2'de paydayı 20 aldı. Slayttaki sayılara göre Durum 2'de toplam $14 + 3 + 2 + 2 = 21$ kayıt vardır (C0 = 16, C1 = 5). Doğru hesapla bölme öncesi kötümser hata $(5 + 0.5)/21 = 5.5/21$, bölme sonrası $(5 + 2 \times 0.5)/21 = 6/21$ çıkar; sonuç değişmez, bölme budanır. Durum 1'de bölme öncesi kötümser hata $(7 + 0.5)/20 = 7.5/20$, bölme sonrası $6/20$'dir; budama yapılmaz.

## 10. Eksik Değerlerin Ele Alınması

### 10.1 Eksik değer neyi etkiler?

Eksik değerler kirlilik ölçülerinin nasıl hesaplanacağını, kayıtların alt düğümlere nasıl dağıtılacağını ve test kaydının nasıl sınıflandırılacağını etkiler (01:31:38).

### 10.2 Kirlilik hesabı

Örnek veri kümesinde 10 kayıt vardır ve 10. kaydın Refund değeri eksiktir (01:32:01). Herhangi bir özniteliğe bakmadan sınıf dağılımı 3 Yes, 7 No'dur. Ebeveyn entropisi:

$$Entropy(Parent) = -0.3\log_2 0.3 - 0.7\log_2 0.7 = 0.88$$

Hoca, entropi 1 olduğunda düğümün tamamen heterojen olduğunu hatırlattı.

Refund değeri bilinen 9 kayıtta (ekrandan, 01:35:00 ve 01:40:00):

- Refund = Yes: Class = Yes 0, Class = No 3. Refund'u Yes olanlar hiç hile yapmamıştır; sınıf her zaman No'dur. Entropi $-\frac03\log\frac03 - \frac33\log\frac33 = 0$.
- Refund = No: Class = Yes 2, Class = No 4. Hoca önce 3/7 ve 4/7 yazdı, sonra düzeltti: olasılıklar 2/6 ve 4/6'dır. Entropi $-\frac26\log_2\frac26 - \frac46\log_2\frac46 = 0.918$.

Hoca alt düğümlerin entropisini 0.55 olarak verdi (01:38:24). Bu değer, ağırlıklar 10 kayda göre alındığında elde edilir (ara adım eklendi): $\frac{3}{10}\cdot0 + \frac{6}{10}\cdot0.918 = 0.551$. Başlangıçtaki 0.88'den düştüğü için bölme iyidir.

> **Ek bilgi (derste anlatılmadı):** Kaynak ders kitabındaki (Tan, Steinbach, Kumar) bu örnekte ağırlıklar 10 kayıt üzerinden alınır ve kazanç, değeri bilinen kayıtların oranıyla çarpılır: $Gain = 0.9 \times (0.8813 - 0.551) = 0.297$. Değeri bilinmeyen kayıtların oranı kazancı bu şekilde küçültür.

### 10.3 Kayıtların dağıtılması

10. kaydın sınıfı Yes, Refund değeri bilinmiyor (ekrandan, 01:40:00). Değeri bilinen 9 kayıtta Refund = Yes olasılığı $3/9$, Refund = No olasılığı $6/9$'dur. Kayıt sol çocuğa $3/9$, sağ çocuğa $6/9$ ağırlıkla atanır:

| | Refund = Yes | Refund = No |
|---|---|---|
| Class = Yes | $0 + 3/9$ | $2 + 6/9$ |
| Class = No | 3 | 4 |

Hoca bunu şöyle anlattı (01:39:13): Sonucun Yes olduğunu biliyoruz ama Refund değerini bilmiyoruz; o hâlde Yes sınıfına eklenen değer 0 değil, Refund dağılımından gelen bir olasılıktır. Eksik değer sıfır sayılmaz, sınıf dağılımı hesaba katılır.

### 10.4 Yeni kaydın sınıflandırılması

Sıradaki slaytta (ekrandan, 01:40:00, sonraki slayt önizlemesi) yeni kayıt Refund = No, Marital Status = ?, Taxable Income = 85K'dır. Ağaçta Refund = No dalı MarSt düğümüne gider; Married dalı NO, {Single, Divorced} dalı TaxInc düğümüne (< 80K → NO, > 80K → YES) gider. Eğitimdeki dağılım:

| | Married | Single | Divorced | Total |
|---|---|---|---|---|
| Class = No | 3 | 1 | 0 | 4 |
| Class = Yes | 6/9 | 1 | 1 | 2.67 |
| Total | 3.67 | 2 | 1 | 6.67 |

Marital Status bir yaprak değildir; değer bilinmediği için sağa mı sola mı gidileceği bilinmez (01:41:38). Önceki adımda hesaplanan olasılıklar kullanılır: Married olma olasılığı $3.67/6.67$, {Single, Divorced} olma olasılığı $3/6.67$'dir. Hoca Married olasılığını söylerken "3.67" demek istedi (01:42:09).

> **Hocanın vurgusu:** Eksik değer olduğunda sınıfların olasılık dağılımı dikkate alınmalı; olasılığı yüksek olan yol daha büyük ağırlıkla hesaba katılmalıdır (01:43:08).

## 11. Olasılığa Dayalı Sınıflandırma ve Bayes Teoremi

### 11.1 Yeni konunun yeri

Karar ağaçları burada bitti ve ikinci slayt setine geçildi (01:43:50). Hoca şimdiye kadar uzaklık temelli sınıflandırmayı (k en yakın komşu) ve karar ağaçlarını işlediklerini, bu derste olasılığa dayalı yöntemlere, özellikle Naive Bayes'e geçeceklerini söyledi. Bayes inanç ağları (Bayesian belief networks) benzer bir algoritmadır ama dersin kapsamı dışındadır. Sırada destek vektör makineleri, yapay sinir ağları ve topluluk yöntemleri vardır (01:45:00).

### 11.2 Olasılık ve koşullu olasılık

Hoca sınıftaki tahtaya geçti (01:46:06). Bir parayı attığımızda yazı gelme olasılığı iki seçenekten biri olduğu için $1/2$'dir (01:48:39). Bu en basit olasılık düşüncesidir, ama olayın sonucu bir koşula bağlı olabilir. Hocanın örneği: kampüsün yanındaki caddede beş kaza oluyor; kaza olasılığı bazı koşullara göre (örneğin sürücünün telefon kullanması) değişebilir. Gerçek hayattaki birçok sonuç belli bir koşula bağlıdır ve bunun için koşullu olasılık kavramı vardır (01:51:09). <!-- BELİRSİZ: Kaza örneğinin koşulları altyazıda kısmen okunuyor. -->

Slayttaki tanımlar (ekrandan, 01:50:00):

$$P(C \mid A) = \frac{P(A, C)}{P(A)}, \qquad P(A \mid C) = \frac{P(A, C)}{P(C)}$$

### 11.3 Bayes teoreminin türetilmesi

Hoca türetmeyi şöyle yaptı (01:52:31): İkinci eşitlikten $P(A, C) = P(A \mid C)\,P(C)$ yazılır. Bu ifade birinci eşitlikteki $P(A, C)$'nin yerine konur:

$$P(C \mid A) = \frac{P(A \mid C)\,P(C)}{P(A)}$$

Bu basit bir matematiksel hiledir ve Bayes teoremi diye adlandırılır. İlk bakışta koşullu olasılığın doğrudan tanımından daha karmaşık görünür, ama çok kullanışlıdır.

### 11.4 Menenjit örneği

Slayttaki örnek (ekrandan, 01:50:00, sonraki slayt önizlemesi; 01:56:12):

- Bir hastane, menenjit hastalarının %50'sinde boyun tutulması görüldüğünü biliyor: $P(S \mid M) = 0.5$.
- Geçmiş verilere göre herhangi bir hastanın menenjit olma olasılığı $P(M) = 1/50000$.
- Herhangi bir hastada boyun tutulması oranı $P(S) = 1/20$.

Soru: Boyun tutulması şikâyetiyle gelen bir hastanın menenjit olma olasılığı nedir?

$$P(M \mid S) = \frac{P(S \mid M)\,P(M)}{P(S)} = \frac{0.5 \times 1/50000}{1/20} = 0.0002$$

Hoca menenjitin nadir ama çok ağır bir hastalık olduğunu, ölüme ya da komaya yol açabileceğini belirtti. Ardından bu hastalar için test yapılıp yapılmaması gerektiğini sordu (01:59:13). Cevabı: hastalığın genel olasılığı 1/50000 iken boyun tutulması olan hastalarda 0.0002, yani 1/5000'dir; olasılık 10 kat artmıştır. Olasılığın kendisi çok küçük olsa da bu artış karar için önemlidir (01:59:49).

## 12. Naive Bayes Sınıflandırıcı

### 12.1 Bayes sınıflandırıcının fikri

Slayttaki tanım (ekrandan, 02:05:00 ve 02:10:00):

- Her öznitelik ve sınıf bir rastgele değişken olarak düşünülür.
- Öznitelikleri $(A_1, A_2, \dots, A_n)$ olan bir kayıt verilir; amaç kaydın ait olduğu C sınıfını bulmaktır.
- Daha açık söylersek, $P(C \mid A_1, A_2, \dots, A_n)$ olasılığını en büyük yapan C sınıfı aranır.
- Bu olasılık verinin kendisinden bulunabilir mi?

Hoca bunu tahtada bir veri kümesi çizerek anlattı (02:01:57): sütunlar $A_1, A_2, \dots, A_N$ ve sınıf (yes/no). Bir test kaydı (örneğin birinci öznitelik 41, ikinci 3, dördüncü 1, beşinci 6000) için kişinin kredisini ödeyip ödemeyeceği bilinmek istenir. Bayes yaklaşımı şunu söyler: bu kaydın yes sınıfında olma olasılığı ile no sınıfında olma olasılığı hesaplanır ve karşılaştırılır; hangisi büyükse kayıt o sınıfa atanır (02:03:59).

### 12.2 Bağımsızlık varsayımı

Öznitelikler bağımsızsa, bir kaydın bir sınıftaki koşullu olasılığı tek tek olasılıkların çarpımıdır (02:05:10; ekrandan, 02:10:00, sonraki slayt önizlemesi):

$$P(A_1, A_2, \dots, A_n \mid C_j) = P(A_1 \mid C_j)\,P(A_2 \mid C_j)\cdots P(A_n \mid C_j)$$

Böylece her $A_i$ ve $C_j$ değeri için $P(A_i \mid C_j)$ bulunur ve her yeni nokta $P(C_j)\prod_i P(A_i \mid C_j)$ değerini en büyük yapan $C_j$ sınıfına atanır.

Hocanın sezgi örneği: üç para atıldığında üçünün de yazı gelme olasılığı, atışlar aynı anda ya da farklı zamanlarda olsun, $\frac12 \cdot \frac12 \cdot \frac12 = (1/2)^3 = 1/8$'dir (02:07:27). Olaylar bağımsız olduğunda ortak olasılık tek olasılıkların çarpımıdır. Bu sayede bir özniteliğin bir sınıftaki olasılığı veri kümesinde o sınıfta kaç kez geçtiği sayılarak hızlıca tahmin edilir (02:09:50).

Bu varsayım her zaman doğru değildir (02:10:21). Hocanın örneği maaş ve yaştır: 18 yaşından küçükler çalışamadığı için maaşları yoktur, deneyim arttıkça maaş da artma eğilimindedir; yani iki öznitelik bağımlıdır. Buna rağmen Naive Bayes öznitelikleri bağımsız sayarak yine doğru sonuçlar verebilir.

### 12.3 Olasılıkların hesaplanması

Sınıf olasılıkları sayımla bulunur (02:11:24): kredi veri kümesinde 7 No, 3 Yes vardır; $P(Yes) = 3/10$, $P(No) = 7/10$. Kategorik öznitelikler için de koşullu olasılık sayımla bulunur; örneğin $P(Marital\ Status = Married \mid No) = 4/7$.

Sürekli öznitelikler için iki yol vardır (02:13:22):

- **Ayrıklaştırma:** Örneğin yaş 0–18, 18–40, 40–60 ve 60 üstü gibi aralıklara bölünür; her aralık ayrı bir kategori olur.
- **Olasılık dağılımı varsayımı:** Değerlerin normal (çan eğrisi) dağıldığı varsayılır. Ortalama ve standart sapma biliniyorsa herhangi bir noktanın olasılığı hesaplanabilir (ekrandan, 02:15:00; hoca çan eğrisini çizim tahtasında çizdi).

$$P(A_i \mid c_j) = \frac{1}{\sqrt{2\pi\sigma_{ij}^2}}\,e^{-\frac{(A_i - \mu_{ij})^2}{2\sigma_{ij}^2}}$$

Örnek (02:16:56): Class = No için gelirin örneklem ortalaması 110, örneklem varyansı 2975'tir (ekrandan, 02:20:00).

$$P(Income = 120 \mid No) = \frac{1}{\sqrt{2\pi}\,(54.54)}\,e^{-\frac{(120 - 110)^2}{2(2975)}} = 0.0072$$

> **Ders sonrası not:** Hoca formülü söylerken üsteki paydayı "2 kare" diye, varyansı da "29.75" diye okudu. Slayta göre payda $2\sigma^2 = 2 \times 2975$'tir ve 0.0072 sonucu bu değerle elde edilir (python ile doğrulandı).

## 13. Naive Bayes Örnekleri ve Sıfır Olasılık Sorunu

### 13.1 Kredi örneği

Slayttaki test kaydı (ekrandan, 02:20:00): $X = (Refund = No, Married, Income = 120K)$. Hoca kişiyi genel bir adla andı: Refund'u No, evli ve geliri 120.000; kredisini ödeyip ödemeyeceği bilinmiyor (02:17:36). Slayttaki olasılıklar:

| Olasılık | Değer |
|---|---|
| P(Refund = Yes \| No) | 3/7 |
| P(Refund = No \| No) | 4/7 |
| P(Refund = Yes \| Yes) | 0 |
| P(Refund = No \| Yes) | 1 |
| P(Marital Status = Single \| No) | 2/7 |
| P(Marital Status = Divorced \| No) | 1/7 |
| P(Marital Status = Married \| No) | 4/7 |
| P(Marital Status = Single \| Yes) | 2/7 |
| P(Marital Status = Divorced \| Yes) | 1/7 |
| P(Marital Status = Married \| Yes) | 0 |

Taxable Income için: Class = No'da örneklem ortalaması 110, varyansı 2975; Class = Yes'te ortalama 90, varyans 25.

$$P(X \mid No) = P(Refund = No \mid No) \times P(Married \mid No) \times P(Income = 120K \mid No) = \tfrac47 \times \tfrac47 \times 0.0072 = 0.0024$$

$$P(X \mid Yes) = P(Refund = No \mid Yes) \times P(Married \mid Yes) \times P(Income = 120K \mid Yes) = 1 \times 0 \times 1.2\times10^{-9} = 0$$

$P(X \mid No)P(No) > P(X \mid Yes)P(Yes)$ olduğundan $P(No \mid X) > P(Yes \mid X)$ ve sınıf No'dur. Hoca kaydı No olarak etiketledi (02:19:44).

Hoca, sınıflar karşılaştırılırken olasılıkların mutlak değerinin önemli olmadığını, yalnız büyüklüklerinin karşılaştırıldığını vurguladı (02:20:39).

### 13.2 Sıfır olasılık sorunu ve Laplace düzeltmesi

Hoca koşullu olasılıklardan biri 0 olursa ne olacağını sordu (02:21:27). Çarpımın tamamı 0 olur; yukarıdaki örnekte Yes sınıfının olasılığı bu yüzden sıfırlandı. Bir öğrencinin önerisi küçük bir sayı eklemekti; hoca bunu onayladı: olasılık çok küçük ama sıfır olmayan bir değere çekilir ve bu son sonucu etkilemez (02:22:26). Slayttaki formüller (ekrandan, 02:20:00, sonraki slayt önizlemesi):

$$\text{Original: } P(A_i \mid C) = \frac{N_{ic}}{N_c}$$

$$\text{Laplace: } P(A_i \mid C) = \frac{N_{ic} + 1}{N_c + c}$$

$$\text{m-estimate: } P(A_i \mid C) = \frac{N_{ic} + mp}{N_c + m}$$

Burada $c$ sınıf sayısı, $p$ öncül olasılık, $m$ bir parametredir.

> **Ders sonrası not:** Hoca yönteme "Laplacian transformation / Laplace transformation" dedi. Literatürdeki adı Laplace düzeltmesi (Laplace smoothing ya da Laplace correction) dir; Laplace dönüşümü başka bir matematiksel kavramdır.

### 13.3 Memeli örneği

Biyolojik veriler toplanmış ve memeli olan ve olmayan hayvanlar etiketlenmiş; yeni bulunan bir hayvanın memeli olup olmadığı bilinmiyor (02:23:18). Slayttaki eğitim verisi (ekrandan, 02:25:00):

| Name | Give Birth | Can Fly | Live in Water | Have Legs | Class |
|---|---|---|---|---|---|
| human | yes | no | no | yes | mammals |
| python | no | no | no | no | non-mammals |
| salmon | no | no | yes | no | non-mammals |
| whale | yes | no | yes | no | mammals |
| frog | no | no | sometimes | yes | non-mammals |
| komodo | no | no | no | yes | non-mammals |
| bat | yes | yes | no | yes | mammals |
| pigeon | no | yes | no | yes | non-mammals |
| cat | yes | no | no | yes | mammals |
| leopard shark | yes | no | yes | no | non-mammals |
| turtle | no | no | sometimes | yes | non-mammals |
| penguin | no | no | sometimes | yes | non-mammals |
| porcupine | yes | no | no | yes | mammals |
| eel | no | no | yes | no | non-mammals |
| salamander | no | no | sometimes | yes | non-mammals |
| gila monster | no | no | no | yes | non-mammals |
| platypus | no | no | no | yes | mammals |
| owl | no | yes | no | yes | non-mammals |
| dolphin | yes | no | yes | no | mammals |
| eagle | no | yes | no | yes | non-mammals |

Test kaydı: Give Birth = yes, Can Fly = no, Live in Water = yes, Have Legs = no, Class = ?

7 memeli ve 13 memeli olmayan hayvan vardır. A öznitelikleri, M memeliler, N memeli olmayanlar olmak üzere:

$$P(A \mid M) = \tfrac67 \times \tfrac67 \times \tfrac27 \times \tfrac27 = 0.06$$

$$P(A \mid N) = \tfrac{1}{13} \times \tfrac{10}{13} \times \tfrac{3}{13} \times \tfrac{4}{13} = 0.0042$$

Hoca memeli olmayanlar için olasılıkları tek tek okudu: doğuran 1/13, uçamayan 10/13, suda yaşayan 3/13 (02:24:33). Son karar için sınıfların öncül olasılıkları da katılır: $P(M) = 7/20$, $P(N) = 13/20$ (02:25:00).

$$P(A \mid M)P(M) = 0.06 \times \tfrac{7}{20} = 0.021, \qquad P(A \mid N)P(N) = 0.004 \times \tfrac{13}{20} = 0.0027$$

$0.021 > 0.0027$ olduğundan hayvan memeli sınıfına atanır. Sayımlar ve sonuçlar tablodan python ile yeniden hesaplanıp doğrulandı.

## 14. Naive Bayes'in Özellikleri

Slayttaki özet (ekrandan, 02:25:00, sonraki slayt önizlemesi):

- Tekil gürültü (ayrık) değerlerine dayanıklıdır.
- Eksik değerleri olasılık hesabında yok sayarak ele alır.
- İlgisiz özniteliklere dayanıklıdır.
- Hesap maliyeti düşüktür.
- Büyük veri kümelerinde verimli çalışır.
- Metin analizi problemlerinde de iyi sonuç verir.
- Bağımsızlık varsayımı bazı öznitelikler için doğru olmayabilir.

Hoca bunları şöyle açıkladı (02:25:44): Özniteliklerin bağımsız olduğunu söylemek her zaman mümkün olmasa da yöntem yine iyi çalışır. Gürültüye dayanıklıdır, çünkü özniteliklerin mutlak değerlerini değil olasılıklarını kullanır; gürültü ya da aykırı değerler seyrek görüldüğü için sonucu etkilemez. Hesap maliyeti çok düşüktür, çünkü olasılıklar bütün veri bir kez taranırken hesaplanır ve çarpımlar hızla yapılır.

Hocanın metin örneği spam e-postadır (02:26:54): "Nijerya'dan büyük bir miras kaldı, şu numarayı arayın" gibi e-postalarda geçen terimlerin spam ve spam olmayan e-postalardaki olasılıkları kolayca hesaplanır; sık terimlerin olasılıkları çarpılarak e-posta hızlıca sınıflandırılır.

Ders sonunda bir öğrenci, proje için seçtikleri veri kümesinin çok temiz olduğunu, temizlemede çok az iş çıktığını ve neredeyse hiç aykırı değer görmediklerini sordu (02:28:33). **Soru:** Veri kümesinde temizlenecek pek bir şey çıkmaması sorun olur mu? **Cevap:** Sorun değildir; her veri kümesinde aykırı değer olacak ya da ön işleme yoğun olacak diye bir kural yoktur. Böyle durumlarda daha çok algoritma denenir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:05:00): Bölmeden önce 10 kayıt C0, 10 kayıt C1 vardır. "Own Car?" (Yes: 6/4, No: 4/6), "Car Type?" (Family: 1/3, Sports: 8/0, Luxury: 1/7) ve "Student ID?" (20 dal, her dalda tek kayıt) testlerinden hangisi en iyisidir?

> **Çözüm (derste sözlü verildi):** Student ID her kaydı ayrı bir yaprağa koyar; saf görünür ama genelleme yapmaz, seçilmez. Own Car saflığı çok az artırır. Car Type dalları en homojen olan testtir.

> **Çözüm (derste verilmedi):** Ağırlıklı Gini ile: Own Car $\frac{10}{20}(1 - 0.36 - 0.16)\times2 = 0.48$; Car Type $\frac{4}{20}\cdot0.375 + \frac{8}{20}\cdot0 + \frac{8}{20}\cdot0.21875 = 0.1625$; Student ID 0. Student ID'nin 0 çıkması tekil öznitelik tuzağıdır; anlamlı testler arasında Car Type en iyisidir.

**Soru 2** (ekrandan, 00:25:00): Ebeveyni (6, 6) olan bir düğüm N1 = (5, 2) ve N2 = (1, 4) olarak bölünüyor. Alt düğümlerin Gini değerini bulun.

> **Çözüm:** $Gini(N1) = 0.408$, $Gini(N2) = 0.320$; ağırlıklı $\frac{7}{12}\cdot0.408 + \frac{5}{12}\cdot0.320 = 0.371$. Ebeveyn Gini'si 0.500 olduğundan kazanç $0.500 - 0.371 = 0.129$ (kazanç değeri ara adım olarak eklendi).

**Soru 3** (ekrandan, 00:35:00): (0, 6), (1, 5), (2, 4) sınıf dağılımları için entropiyi hesaplayın.

> **Çözüm:** 0; 0.65; 0.92.

**Soru 4** (derste sözlü, 01:17:44): 1000 kayıtlık eğitim kümesinde 30 yapraklı bir ağaç 10 hata yapıyor. Yaprak başına 0.5 ceza ile iyimser ve kötümser genelleme hatası nedir?

> **Çözüm:** İyimser $10/1000 = \%1$; kötümser $(10 + 30\times0.5)/1000 = \%2.5$.

**Soru 5** (ekrandan, 01:25:00): 20 Yes, 10 No olan bir düğüm A özniteliğiyle (8,4), (3,4), (4,1), (5,1) dallarına bölünüyor. Kötümser hataya göre budanmalı mı?

> **Çözüm:** Önce $(10 + 0.5)/30 = 10.5/30$, sonra $(9 + 4\times0.5)/30 = 11/30$. Hata arttığı için budanmalıdır.

**Soru 6** (ekrandan, 01:30:00): Durum 1'de yapraklar (C0: 11, C1: 3) ve (C0: 2, C1: 4), Durum 2'de (C0: 14, C1: 3) ve (C0: 2, C1: 2). İyimser hata, kötümser hata ve azaltılmış hata budamasına (reduced error pruning) göre karar nedir?

> **Çözüm:** İyimser hatada iki durumda da budama yapılmaz. Kötümser hatada Durum 1: $7.5/20 \to 6/20$, budanmaz; Durum 2: $5.5/21 \to 6/21$, budanır. Azaltılmış hata budaması ayrı bir doğrulama kümesi gerektirdiği için slayttaki bilgiyle karar verilemez; derste ele alınmadı.

**Soru 7** (ekrandan, 01:50:00): Menenjit hastalarının %50'sinde boyun tutulması görülür, $P(M) = 1/50000$, $P(S) = 1/20$. Boyun tutulması olan bir hastanın menenjit olma olasılığı nedir?

> **Çözüm:** $P(M \mid S) = 0.5 \times (1/50000) / (1/20) = 0.0002$.

**Soru 8** (ekrandan, 02:20:00): $X = (Refund = No, Married, Income = 120K)$ kaydını Naive Bayes ile sınıflandırın.

> **Çözüm:** $P(X \mid No) = \frac47\cdot\frac47\cdot0.0072 = 0.0024$, $P(X \mid Yes) = 0$; sınıf No.

**Soru 9** (ekrandan, 02:25:00): Doğuran, uçamayan, suda yaşayan ve bacağı olmayan bir hayvan memeli midir?

> **Çözüm:** $P(A \mid M)P(M) = 0.06 \times 7/20 = 0.021 > P(A \mid N)P(N) = 0.0042 \times 13/20 = 0.0027$; memelidir.

**Soru 10** (derste sözlü, 02:21:27): Naive Bayes'te koşullu olasılıklardan biri 0 olursa ne olur, nasıl çözülür?

> **Çözüm:** Çarpımın tamamı 0 olur ve diğer özniteliklerin bilgisi kaybolur. Laplace düzeltmesi $\frac{N_{ic}+1}{N_c+c}$ ya da m-tahmini $\frac{N_{ic}+mp}{N_c+m}$ kullanılır.

## Dersin Toparlaması

Ders, karar ağaçlarının kurulmasındaki üç temel soruyu tamamladı: en iyi bölme Gini, entropi ya da yanlış sınıflandırma hatası gibi kirlilik ölçülerinin ağırlıklı ortalamasıyla ve bilgi kazancıyla seçilir; sürekli özniteliklerde sıralı değerlerin ara noktaları denenir; ağacın büyümesi ise aşırı uyumu önlemek için ön budama, son budama, kötümser hata tahmini, MDL ve `ccp_alpha` gibi düzenlileştirme araçlarıyla sınırlandırılır. Eksik değerli kayıtların bilinen dağılıma göre ağırlıklandırılarak dallara dağıtılması da bu bölümün son konusuydu.

İkinci yarıda olasılığa dayalı sınıflandırmaya geçildi. Bayes teoremi koşullu olasılık tanımından türetildi ve menenjit örneğiyle neden kullanışlı olduğu gösterildi. Naive Bayes, öznitelikleri sınıf verildiğinde bağımsız sayarak olasılıkları sayımla ya da normal dağılımla hesaplar; sıfır olasılık sorunu Laplace düzeltmesiyle giderilir. Hoca bir sonraki konunun destek vektör makineleri olacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
