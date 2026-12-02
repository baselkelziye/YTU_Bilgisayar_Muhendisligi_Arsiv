# Ders 4 Çalışma Özeti

<!-- BELİRSİZ: Ders büyük ölçüde İngilizce anlatıldı; altyazının Türkçe kısımları yer yer anlamsız Whisper tekrarlarından oluşuyor. Bu yerlerdeki içerik slayt ve tahta karelerinden tamamlandı. -->

## Genel Konular

- Veri ön işlemenin (data preprocessing) yeri ve dersin planı (ekrandan, 00:05:00)
  - Slayttaki başlıklar: neden ön işleme, tanımlayıcı veri özetleme (descriptive data summarization), veri temizleme, veri bütünleştirme ve dönüştürme, veri indirgeme, ayrıklaştırma (discretization), özet.
  - Veri indirgeme ayrı bir derste ayrıntılı işlenecek bir konu olarak anıldı.
- Gerçek dünya verisi neden "kirli"dir (ekrandan, 00:10:00)
  - Eksik (incomplete): öznitelik değeri yok, ilgilenilen öznitelik hiç yok ya da yalnız toplu (aggregate) veri var; örnek `occupation=" "`.
  - Gürültülü (noisy): hata ya da aykırı değer (outlier) içerir; örnek `Salary="-10"`.
  - Tutarsız (inconsistent): kod ya da adlarda çelişki; örnekler `Age="42"` ile `Birthday="03/07/1997"`, eskiden "1,2,3" olan derecelendirmenin şimdi "A, B, C" olması, tekrarlanan kayıtlar arasındaki farklar.
  - Hata ile aykırı değer aynı şey değildir: yaşın $-10$ ya da 5990 olması imkânsızdır, yani hatadır; 120 yaş ise uç ama mümkündür, yani aykırı değerdir.
  - Tutarsızlık kaynakları: farklı dönemlerde geliştirilmiş eski (legacy) sistemler, donanım/yazılım/insan hataları, veri iletiminde kaybolan paketler, otomatik veri üreten cihazlar (IoT sensörleri).
- Ön işlemenin önemi (ekrandan, 00:15:00)
  - "Kaliteli veri yoksa kaliteli madencilik sonucu da yoktur"; tekrarlanan ya da eksik veri yanlış, hatta yanıltıcı istatistik üretebilir.
  - Veri ambarı (data warehouse) kaliteli verinin tutarlı bütünleştirilmesini ister; çıkarma, temizleme ve dönüştürme ambar kurma işinin büyük kısmıdır.
  - Veri kalitesinin boyutları: doğruluk, tamlık, tutarlılık, güncellik (timeliness), inanılırlık, verinin özgün olması (sentetik veri yalnız gerektiğinde).
- Ön işlemenin biçimleri (ekrandan, 00:20:00)
  - Temizleme, bütünleştirme (birden çok kaynaktan tek depoya), dönüştürme (slayt örneği: $-2, 32, 100, 59, 48 \rightarrow -0.02, 0.32, 1.00, 0.59, 0.48$), indirgeme (slayt örneği: $T1 \dots T2000$ kayıt ve $A1 \dots A126$ öznitelikten $T1 \dots T1456$ kayıt ve $A1, A3, \dots, A115$ özniteliğe).
- Merkezi eğilim ölçüleri
  - Ortalama (mean), ortanca (median), tepe değer (mode).
  - Ortalama aykırı değerlere duyarlıdır; ortanca sıralanmış listenin ortasındaki değerdir, aykırı değerlerden etkilenmez. Çift sayıda değerde ortadaki iki değerin ortalaması alınır.
  - Ortalamanın budanmış (trimmed), ağırlıklı, örneklem ve kitle ortalaması gibi türleri vardır.
- Simetrik ve çarpık veri (ekrandan, 00:30:00)
  - Simetrik (normal) dağılımda ortalama, ortanca ve tepe değer aynı noktadadır.
  - Sağa çarpık veride sıra soldan sağa tepe değer, ortanca, ortalamadır; sola çarpık veride ortalama, ortanca, tepe değerdir. Çarpıklık kuyruğun yönüyle adlandırılır.
- Dağılım (dispersion) ölçüleri (ekrandan, 00:35:00)
  - Çeyrekler: $Q_1$ (25. yüzdelik), $Q_3$ (75. yüzdelik); $IQR = Q_3 - Q_1$.
  - Beş sayı özeti: min, $Q_1$, $M$ (ortanca), $Q_3$, max. Kutu grafiğinde (boxplot) kutunun uçları çeyreklerdir, ortanca işaretlenir, aykırı değerler tek tek çizilir.
  - Aykırı değer: genellikle $1.5 \times IQR$'den daha yüksek/düşük değer.
  - Kitle varyansı $\sigma^2 = \frac{1}{N}\sum_{i=1}^{n}(x_i-\mu)^2 = \frac{1}{N}\sum_{i=1}^{n}x_i^2 - \mu^2$; örneklem varyansı $s^2 = \frac{1}{n-1}\sum_{i=1}^{n}(x_i-\bar{x})^2 = \frac{1}{n-1}\left[\sum x_i^2 - \frac{1}{n}\left(\sum x_i\right)^2\right]$. Standart sapma varyansın kareköküdür.
- Normal dağılımın özellikleri
  - $\mu \pm \sigma$ aralığı verinin yaklaşık %68'ini, $\mu \pm 2\sigma$ %95'ini, $\mu \pm 3\sigma$ %99.7'sini kapsar.
- Korelasyon
  - Pozitif korelasyonda biri artınca diğeri de artar; negatifte biri artınca diğeri azalır (ekrandan, 00:40:00).
  - Korelasyon katsayısı $-1$ ile $+1$ arasındadır; ilişki yoksa 0'a yakındır.
  - Korelasyon doğrusal bir ölçüdür; doğrusal olmayan ilişkileri yakalamaz.
- Benzerlik ve uzaklık
  - Benzerlik genelde $[0,1]$ aralığında ölçülür; uzaklıkla ters orantılıdır, tahtada $Sim(p_1,p_2) = \frac{1}{dist(p_1,p_2)}$ diye gösterildi (ekrandan, 01:05:00).
  - Kosinüs benzerliği: iki vektör arasındaki açının kosinüsü; $\cos(x,y) = \frac{x \cdot y}{\|x\|\,\|y\|}$. $\cos 0° = 1$ (aynı yön), $\cos 90° = 0$ (dik, ilişkisiz), $\cos 180° = -1$ (zıt yön).
  - Minkowski uzaklığı (ekrandan, 01:20:00): $r=1$ şehir bloğu (Manhattan, taxicab, $L_1$); $r=2$ Öklid; $r \rightarrow \infty$ supremum ($L_{max}$, $L_\infty$), vektör değerleri arasındaki en büyük fark.
  - Uzaklık ölçüsünün üç özelliği: negatif olmama (yalnız aynı noktalar için 0), simetri, üçgen eşitsizliği.
  - İkili (binary) vektörler (ekrandan, 01:25:00): $SMC = \frac{M_{11}+M_{00}}{M_{01}+M_{10}+M_{11}+M_{00}}$, $Jaccard = \frac{M_{11}}{M_{01}+M_{10}+M_{11}}$.
  - Diğer ölçüler adıyla anıldı: Jaccard, Tanimoto (Jaccard'ın genellemesi), Hamming.
- Yüksek korelasyonlu öznitelikler
  - Aynı bilgi modele birden çok kez kodlanmış olur; bu matematiksel sorun modelin doğru çalışmasını bozar. Tekrarlanan öznitelikler korelasyonla (yaklaşık %100) yakalanabilir; birbirinin ölçeklenmiş hali olan öznitelikler de böyledir.
- Veri temizleme (ekrandan, 01:30:00)
  - Görevler: eksik değerleri doldurma, aykırı değerleri belirleme ve gürültüyü yumuşatma, tutarsız veriyi düzeltme, bütünleştirmeden doğan fazlalığı (redundancy) giderme.
  - Eksik veri yöntemleri (ekrandan, 01:35:00): kaydı yok saymak, elle doldurmak, global sabit ("unknown"), öznitelik ortalaması (hoca yanına "median" yazdı), aynı sınıftaki örneklerin ortalaması (daha akıllıca), en olası değer (Bayes formülü ya da karar ağacı ile tahmin).
  - Gürültü için: bölmeleme (binning), regresyon, kümeleme, insan denetimi.
- Bölmeleme ile yumuşatma (ekrandan, 01:40:00)
  - Eşit derinlikli (equi-depth) bölmeler, her bölmede 4 değer; bölme ortalamasıyla ya da bölme sınırlarıyla yumuşatma.
- Veri bütünleştirme (ekrandan, 02:00:00)
  - Şema bütünleştirme (`A.cust-id` ≡ `B.cust-#`), varlık tanımlama problemi (Bill Clinton = William Clinton), değer çatışmaları (farklı gösterim, ölçek; metrik ve İngiliz birimleri).
  - Türetilmiş öznitelikler (yıllık ve aylık gelir) korelasyon analiziyle bulunup gereksiz olan çıkarılır.
- Veri dönüştürme ve normalizasyon
  - Ölçek farkları bazı özniteliklerin diğerlerini bastırmasına yol açar. Yöntemler: min-max, z-skor, ondalık ölçekleme.
  - Min-max: $v' = \frac{v-min_A}{max_A-min_A}(new\_max_A - new\_min_A) + new\_min_A$.
  - Z-skor (standardizasyon): $v' = \frac{v-\bar{x}}{\sigma}$.
- Veri indirgeme ve ayrıklaştırma (kısaca)
  - Öznitelik seçme ve çıkarma, boyut indirgeme, sıkıştırma; yaşın çocuk, genç yetişkin, olgun yetişkin, yaşlı gibi kovalara ayrılması.

## Hocanın Özellikle Vurguladığı Kısımlar

- Ön işleme sıkıcı ama en etkili adımdır
  - Hoca, bir veri madenciliği projesinde zamanın büyük kısmının (yaklaşık %70) ön işlemeye gittiğini, tahmin kalitesindeki en büyük iyileşmenin de burada sağlandığını söyledi. Algoritma ve parametre seçimi ona göre bu kadar zaman almaz ve bu kadar önemli değildir.
  - "Garbage in, garbage out": model her veriden bir şey öğrenir ama kötü veriden öğrenilen anlamlı olmaz.
- Aykırı değer her zaman atılmaz
  - Az sayıdaysa atmak modeli pek etkilemeyebilir; çoksa atmak kötü model doğurur. Anomali tespitinde aranan şey zaten aykırı değerlerin kendisidir, bu yüzden atılmaz.
- Örneklemde $n-1$'e bölmenin nedeni
  - Kitlenin tamamını ölçmek çoğu zaman imkânsızdır (İstanbul'daki erkeklerin ortalama boyu örneği); örneklemle çalışılır. Örneklemin serbestlik derecesi $n-1$, kitlenin $n$'dir.
- Korelasyon doğrusal bir ölçüdür
  - Doğrusal olmayan ilişkide korelasyon düşük çıkabilir; korelasyonun 0 olması ilişki olmadığı anlamına gelmeyebilir.
- Kosinüs benzerliğinde 180°
  - Hoca, 180° açının benzerliği 0 değil $-1$ yaptığını, benzerliği 0 yapan açının 90° (dik vektörler) olduğunu özellikle düzeltti.
- Normalizasyonun gerekliliği
  - k-NN gibi uzaklığa dayalı yöntemlerde maaş gibi büyük ölçekli bir öznitelik uzaklığın neredeyse tamamını belirler; diğer öznitelikler etkisiz kalır.
- Eksik değer oranı çok yüksekse dikkat
  - Bir özniteliğin büyük kısmı eksikse doldurma yöntemleri güvenilir olmaz; o özniteliğin kullanımı ayrıca düşünülmelidir.

## Kısa Tekrar Notları

- Kirli veri: eksik, gürültülü, tutarsız.
- Hata imkânsız değerdir; aykırı değer uç ama geçerli değerdir.
- Ortalama aykırı değere duyarlı, ortanca değil; çarpık veride üçü ayrışır.
- $IQR = Q_3 - Q_1$; aykırı değer eşiği yaklaşık $1.5 \times IQR$.
- Örneklem varyansında payda $n-1$, kitlede $N$.
- Normal dağılım: %68, %95, %99.7.
- Korelasyon $[-1, 1]$, doğrusal ilişki ölçer.
- Kosinüs benzerliği: $1$ aynı yön, $0$ dik, $-1$ zıt.
- Minkowski: $r=1$ Manhattan, $r=2$ Öklid, $r\to\infty$ supremum.
- Uzaklık ölçüsü: negatif olmama, simetri, üçgen eşitsizliği.
- SMC 0-0 eşleşmelerini sayar, Jaccard saymaz.
- Eksik değer: sınıf bazlı ortalama ya da model tabanlı tahmin daha akıllıca.
- Bölmeleme: ortalamayla ya da sınırlarla yumuşatma.
- Min-max ve z-skor normalizasyonu; ölçek farkı uzaklığı bozar.

## Detaylı Açıklamalar

- **Hata ve aykırı değer ayrımı.** Hoca yaş örneğiyle anlattı: bir insanın 120 yaşına kadar yaşaması mümkündür, bu yüzden veri dağılımının ortalamasından çok uzak olsa da 120 bir hata değil aykırı değerdir. $-10$ ya da 5990 gibi yaşlar ise fiziksel olarak imkânsızdır ve hatadır. Hatalar düzeltilir ya da çıkarılır; aykırı değerler ise modele bilgi de taşıdığı için duruma göre korunur.

- **Ortalamanın aykırı değerden etkilenmesi.** Tahtada çizilen saçılım örneğinde (ekrandan, 00:25:00) değerlerin çoğu bir bölgede toplanmışken birkaç uç değer ortalamayı kendine doğru çeker; çünkü ortalama hesabında uç değerle diğerleri arasındaki büyük fark doğrudan toplama girer. Ortanca ise yalnız sıralamaya baktığı için yerinden pek oynamaz.

- **Kutu grafiği.** Kutunun alt ucu $Q_1$, üst ucu $Q_3$, içindeki çizgi ortanca ($Q_2$)'dır; bıyıklar min ve max'a uzanır. $IQR$ kutunun boyudur ve aykırı değer eşiği bunun 1.5 katı alınarak kurulur.

- **Varyans ve $n-1$.** Varyans, her noktanın ortalamadan farkının karelerinin ortalamasıdır. Kitle bilinemediği için örneklemle çalışılır; örneklem varyansı aynı toplamı $n$ yerine $n-1$'e bölerek bulunur. Hoca bunu serbestlik derecesiyle açıkladı: örneklem ortalaması hesaplandıktan sonra değerlerin hepsi serbestçe değişemez, serbestlik derecesi $n-1$ olur.

- **Korelasyon hesabı.** Hoca korelasyonu iki vektörün ortalamadan farklarının standart sapmaya bölünmesiyle elde edilen standartlaştırılmış vektörlerin iç çarpımı olarak tanımladı. Değer $+1$ ise tam pozitif, $-1$ ise tam negatif doğrusal ilişki vardır; 0'a yakın değerlerde noktalar rastgele dağılmış gibi görünür.

  > **Ek bilgi (derste anlatılmadı):** Standart tanımda $corr(p,q) = \frac{p' \cdot q'}{n-1}$ (ya da kitle için $n$) ve $p'_k = (p_k - \bar{p})/s_p$ biçimindedir; yani standartlaştırılmış vektörlerin iç çarpımı eleman sayısına bölünür.

- **Benzerlik, açı ve kosinüs.** Tahtada (ekrandan, 01:10:00) $p_1$, $p_2$, $p_3$ vektörleri çizildi. $p_2$ ile $p_3$ arasındaki açı $\alpha_1$, $p_1$ ile $p_3$ arasındaki açı $\alpha_2$'den küçük olduğu için $Sim(p_2,p_3) > Sim(p_1,p_3)$ yazıldı. Açı küçüldükçe benzerlik artar; bu yüzden kosinüs bir benzerlik ölçüsü olarak kullanılır: $\cos(\alpha) = Sim(\cdot)$ (ekrandan, 01:15:00). Kosinüs, iki vektörün iç çarpımının uzunluklarının çarpımına bölünmesiyle kolayca hesaplanır. Öklid uzaklığı bazen fazla basit kalır; özellikle öneri sistemleri gibi çok sayıda sıfır içeren seyrek vektörlerde kosinüs benzerliği daha iyi çalışır.

- **Minkowski uzaklığı.** $d(p,q) = \left(\sum_{k=1}^{n}|p_k-q_k|^r\right)^{1/r}$. $r$ parametresi uzaklığın türünü belirler, $n$ ise boyut sayısıdır; slayt bu ikisinin karıştırılmaması gerektiğini vurgular (ekrandan, 01:20:00). $r=1$'de mutlak farkların toplamı, $r=2$'de Öklid uzaklığı, $r\to\infty$'da en büyük koordinat farkı elde edilir. Slayta göre iki ikili vektör arasındaki Hamming uzaklığı $L_1$'in yaygın bir kullanımıdır.

  > **Ders sonrası not:** Hoca bir yerde "$L_1$ is the maximum distance" dedi (01:20:30); slayta göre en büyük farkı veren $L_\infty$ (supremum) uzaklığıdır, $L_1$ mutlak farkların toplamıdır.

- **İkili vektörlerde SMC ve Jaccard.** $M_{01}$, $p$'nin 0 ve $q$'nun 1 olduğu konum sayısıdır; diğerleri benzer tanımlanır. SMC bütün eşleşmeleri (1-1 ve 0-0) toplam öznitelik sayısına böler. Jaccard yalnız 1-1 eşleşmelerini sayar ve ikisinin de sıfır olduğu konumları paydadan çıkarır; seyrek ikili verilerde (örneğin alışveriş sepetleri) bu daha anlamlıdır.

- **Bölmeleme örneği (ekrandan, 01:40:00).** Sıralı fiyatlar: 4, 8, 9, 15, 21, 21, 24, 25, 26, 28, 29, 34 (12 değer). Eşit derinlikli üç bölme: [4, 8, 9, 15], [21, 21, 24, 25], [26, 28, 29, 34]. Ortalamayla yumuşatmada her değer bölme ortalamasıyla değiştirilir: 9, 23, 29 (gerçek ortalamalar 9, 22.75 ve 29.25; slaytta tam sayıya yuvarlanmış). Sınırlarla yumuşatmada her değer yakın olduğu sınıra çekilir: [4, 4, 4, 15], [21, 21, 25, 25], [26, 26, 26, 34]. Hoca son değeri 134 yapıp aykırı bir değerin bölme ortalamasını nasıl etkileyeceğini gösterdi.

- **Normalizasyon gerekçesi (ekrandan, 02:05:00).** Tahtadaki tablo: $p_1 = (19, 0, 5000)$, $p_2 = (25, 1, 25000)$, $p_3 = (40, 1, 100000)$; öznitelikler yaş, medeni durum (evli 1, değil 0) ve maaştır. Öklid uzaklığında yaş farkının karesi $21^2 = 441$, medeni durum farkının karesi $1$ iken maaş farkının karesi milyarlar mertebesindedir; uzaklığı neredeyse yalnız maaş belirler.

  > **Ders sonrası not:** Tahtada $dist(p_1,p_3)$ hesabında maaş farkı $25000-100000$ diye yazıldı ve $75000$ bulundu (02:03:49). Tablodaki $p_1$ maaşı 5000 olduğu için doğru fark $5000-100000$, yani mutlak değerce $95000$'dir; $dist(p_1,p_3) = \sqrt{441 + 1 + 95000^2} \approx 95000.002$. Sonuç değişmez: uzaklığı maaş belirler.

- **Min-max normalizasyonu.** Hoca formülü öğrencilerle birlikte kurdu (ekrandan, 02:10:00): önce $\frac{v-min_{old}}{max_{old}-min_{old}}$ ile değer $[0,1]$'e taşınır, sonra hedef aralığın genişliği $(max_{new}-min_{new})$ ile çarpılır, en sonda $min_{new}$ eklenerek sağa kaydırılır. Slayt örneği: $v = 73000$, $min = 12000$, $max = 98000$, hedef $[0,1]$ ise $v' = \frac{73000-12000}{98000-12000} = \frac{61000}{86000} \approx 0.709$.

- **Z-skor normalizasyonu.** Değer, ortalamadan kaç standart sapma uzakta olduğunu gösteren $v' = \frac{v-\bar{x}}{\sigma}$ değerine çevrilir (ekrandan, 02:15:00). Tahtada örnek z-değerleri olarak $1.25$, $-1.562$ ve $-2.72$ işaretlendi. Bu dönüşüm standardizasyon diye de adlandırılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
