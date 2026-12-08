# Ders 13 Çalışma Özeti: Biyoenformatikte İstatistiksel Veri Analizi: Betimsel İstatistik, Dağılımlar ve Çıkarımsal Yöntemler

## Genel Konular

- Veri analizinin kategorileri ve istatistiğin yeri
  - Slaytta veri analizi üç kategoride verilir: anlatısal (ör. hukuk, sanat), betimsel (ör. sosyal bilimler) ve istatistiksel/matematiksel (temel ve uygulamalı bilimler) (ekrandan, 00:10:00).
  - İstatistik, bir örneklemden anlamlı nicelikler çıkararak bir olguyu açıklamaya yarar. Makine öğrenmesi, yapay zekâ ve veri biliminde özellik çıkarımının temelidir.
- Betimsel ve çıkarımsal istatistik
  - Betimsel istatistik, örneklem bilgisini kullanarak popülasyondaki olguyu açıklar ya da soyutlar (ekrandan, 00:15:00).
  - Çıkarımsal istatistik, örneklem istatistiklerinden popülasyon parametreleri hakkında çıkarım yapar. En yaygın olgu neden-sonuç ilişkisidir (ekrandan, 00:20:00):
    - Tek yönlü ilişki: $Y = f(X)$
    - Çok yönlü ilişki: $Y_1 = f(Y_2, X, e_1)$, $Y_2 = f(Y_1, Z, e_2)$
    - Özyinelemeli ilişki: $Y_1 = f(X, e_1)$, $Y_2 = f(Y_1, Z, e_2)$
  - Modern yöntemlerde ikisi birlikte kullanılır: önce betimsel analizle özellik çıkarılır, sonra model kurulur.
- Veri analizi süreci
  - Probleme uygun yöntem literatürden seçilir; seçilemiyorsa birkaç yöntem denenip karşılaştırılır.
  - Seçim önceliğe bağlıdır: en yüksek doğruluk ya da en düşük hesaplama maliyeti (gömülü ve mobil uygulamada hız, süper bilgisayarda doğruluk).
  - Eğitim, test ve doğrulama adımları; analiz anlatı değil, veriyle desteklenmiş akıl yürütmedir.
- Popülasyon, örneklem, parametre ve istatistik
  - Popülasyon: özellikleri incelenen tüm bireyler; özellikleri pratikte tam bilinemez. Örneklem: popülasyondan seçilen alt küme.
  - Parametre popülasyonu, istatistik örneklemi betimleyen sayısal değerdir; istatistikten parametreye çıkarım yapılır.
  - İstatistiksel çıkarım her zaman bir belirsizlik payı taşır; bu belirsizliğin matematiksel aracı olasılıktır.
- Veri türleri
  - Kategorik (nitel) veri: nominal (sıralama yok, ör. renk) ve ordinal (sıralı, ör. "az ağrılı / çok ağrılı").
  - Nicel veri: kesikli (sayılabilir değerler, ör. hane büyüklüğü, bir batındaki yavru sayısı) ve sürekli (uzunluk, hacim, zaman, kütle) (ekrandan, 00:55:00).
- Veri keşfi ve görselleştirme
  - Kategorik veri: frekans $n_c$, $\sum_c n_c = n$; göreli frekans $p_c = n_c / n$; çubuk ve pasta grafik (ekrandan, 01:05:00).
  - Sayısal veri: histogram; konum (merkezî eğilim) ve yayılım; simetrik, sola/sağa çarpık ve iki tepeli dağılımlar; yoğunluk histogramı.
- Merkezî eğilim ölçüleri
  - Aritmetik, geometrik, harmonik, ağırlıklı aritmetik ve kuvvet ortalaması; medyan; mod.
- Yayılım ölçüleri
  - Örneklem varyansı ve standart sapma, kantiller (çeyrekler, yüzdelikler, ondalıklar), beş sayı özeti, açıklık, çeyrekler arası açıklık, kutu grafiği ve aykırı değer kuralları, değişim katsayısı.
- Veri dönüşümü
  - Standartlaştırma $y_i = (x_i - \bar{x})/s$ ve normalleştirme; logaritma ve karekök dönüşümleri.
- İki değişken arasındaki ilişki
  - Saçılım grafiği, Pearson korelasyon katsayısı, örneklem kovaryansı, çapraz ve özilinti; kontenjans tabloları, oranlar farkı ve odds oranı.
- Olasılık, parametre kestirimi, hipotez testi, regresyon ve kümeleme
  - Örnek uzayı, olay, tümleyen, birleşik ve koşullu olasılık, Bayes kuralı; normal ve Poisson dağılımları.
  - Nokta ve aralık kestirimi; sıfır ve alternatif hipotez.
  - Regresyon (denetimli öğrenme) ve kümeleme (denetimsiz öğrenme: k-ortalamalar, hiyerarşik kümeleme, dendrogram).

## Hocanın Özellikle Vurguladığı Kısımlar

- Örnekleme
  - Örneklem nesnel seçilmezse kestirim yanlı olur. Seçim anketinde yalnız bir bölgeden örnek alan şirket yanlış tahmin yapar; her bölgeden yeterli temsilci alınmalıdır.
- Veri türünü bilmek
  - Hangi analizin, hangi hipotez testinin ve hangi modelin kullanılacağını veri türü belirler. Sayısal algoritmalar için kategorik veri frekans ya da oranla sayıya çevrilir.
- Önce görselleştir
  - Histograma bakmadan merkezî eğilim ölçüsü seçilmez. Dağılım normale yakınsa en ucuz ölçü olan aritmetik ortalama; çarpıksa medyan seçilir.
  - İki tepeli histogram veride iki ayrı alt popülasyon olduğunu gösterir; o zaman kümeleme gerekir.
- Veri indirgeme
  - Bir milyon örneği tek bir ortalama gibi az sayıda özellikle temsil etmek, doğruluğu kaybetmeden veri boyutunu küçültmek istenir.
- Aykırı değerler
  - Ana analizden önce bulunmalı, düzeltilmeli ya da çıkarılmalıdır; standart sapma ve aritmetik ortalama aykırı değerden etkilenir.
- Standartlaştırma
  - Farklı ölçekli veri kümelerinde algoritmayı eğitmeden önce veri standartlaştırılmazsa başka bir veri kümesinde başarı beklenmez.
- Analiz anlatı değildir
  - Veriyle desteklenmeyen şey söylenmez; olgu ile görüş ayrılır, sonuçlar doğrulanır.

## Kısa Tekrar Notları

- Betimsel: veriyi özetler; çıkarımsal: örneklemden popülasyona genelleme yapar.
- Parametre popülasyona, istatistik örnekleme aittir.
- Kategorik veri nominal ya da ordinal; nicel veri kesikli ya da sürekli.
- Göreli frekans $p_c = n_c/n$, toplamı 1.
- Histogram sayısal veri, çubuk/pasta grafik kategorik veri içindir. Bölme sayısı genelde 7-14, bölme başına en az 3 örnek.
- Yoğunluk histogramında çubuk yüksekliği göreli frekans bölü aralık genişliğidir; toplam alan 1'dir.
- Aritmetik ortalama $\bar{x} = \frac{1}{n}\sum x_i$; geometrik $\sqrt[n]{x_1 x_2 \cdots x_n}$; harmonik ortalama aykırı büyük değerlerin etkisini azaltır.
- $AO \ge GO \ge HO$; eşitlik yalnız bütün değerler aynıysa.
- Ağırlıklı ortalama $\bar{x} = \sum w_i x_i / \sum w_i$.
- Normal dağılımda $\bar{x} \pm s$ yaklaşık %68, $\pm 2s$ %95,4, $\pm 3s$ %99,7.
- Standart sapma negatif olamaz; sıfırsa bütün değerler eşittir.
- Beş sayı özeti: min, $Q_1$, medyan, $Q_3$, max. IQR $= Q_3 - Q_1$.
- Kesin aykırı: $Q_3 + 3\,IQR$ üstü ya da $Q_1 - 3\,IQR$ altı; olası aykırı: $1{,}5\,IQR$ sınırı dışı.
- Değişim katsayısı $= s/\bar{x}$.
- Pearson $r_{xy} = v_{xy}/(s_x s_y)$, $-1 \le r \le 1$.
- $H_0$'a karşı yeterli kanıt varsa reddedilir, yoksa "reddetmek için yeterli kanıt yok" denir.
- Regresyon denetimli, kümeleme denetimsiz öğrenmedir.

## Detaylı Açıklamalar

- **Örneklem ve popülasyon: seçim örneği.** İstanbul'da iki ay sonra yapılacak bir seçimin sonucunu kesin bilmenin tek yolu oy kullanabilecek herkesin (yaklaşık on milyon kişi) görüşünü almaktır; bu, seçimin kendisidir ve pratikte imkânsızdır. Kamuoyu şirketleri bunun yerine popülasyonu temsil eden birkaç bin kişilik bir örneklem seçer ve tahmin yapar. Şirketler arasındaki doğruluk farkının ana nedeni örneklemin temsil gücüdür.
- **Vücut sıcaklığı örneği.** Slayttaki örnekte Mackowiak ve arkadaşları (1992) 148 kişinin vücut sıcaklığını ölçerek bütün popülasyonun normal vücut sıcaklığını kestirir (ekrandan, 00:45:00). Bu bir kestirimdir; popülasyonun gerçek özellikleri bilinmez kalır ve sonuç bir hata payı içinde verilir.
- **Veri türleri ve dönüşüm ihtiyacı.** Kategorik veri etiketlerden oluşur (cinsiyet, renk); nominal veride sıra yoktur, ordinal veride vardır (sağlıklı / çok sağlıklı, az ağrılı / çok ağrılı). Algoritmalar genelde sayısal değerle çalıştığından kategorik veri frekans ya da oran ile sayıya çevrilir. Nicel veride kesikli sayımlar (bir kedinin yavru sayısı) ve sürekli ölçümler (uzunluk, kütle) ayrılır.
- **Kategorik değişkenlerin keşfi.** Bir kategorinin gözlenme sayısı frekanstır ($n_c$); bütün frekansların toplamı örneklem büyüklüğüdür. Göreli frekans $n_c/n$ 0 ile 1 arasındadır, 100 ile çarpılınca yüzde olur; dört kategori (A, B, C, D) için oranların toplamı 1'dir ve çubuk grafikle gösterilir.
- **Histogram.** Sayısal değerler eşit genişlikte, örtüşmeyen aralıklara (bölmelere) ayrılır ve her bölmedeki örnek sayısı çizilir (ekrandan, 01:10:00). Bölme sayısı için hoca ampirik bir kural verir. <!-- BELİRSİZ: Hocanın verdiği bölme sayısı formülü altyazıda "k = 1 + 2.2 log m" gibi bozuk duyuluyor (01:10:22); bilinen Sturges kuralı $k = 1 + \log_2 n \approx 1 + 3{,}322\log_{10} n$ biçimindedir, slayt karesi yok. --> Histogram simetrik (normal), sola çarpık, sağa çarpık ya da iki tepeli olabilir (ekrandan, 01:15:00). Yoğunluk histogramında yükseklik göreli frekansın aralık genişliğine ($w_c$) bölümüdür, böylece her çubuğun alanı göreli frekansa, toplam alan 1'e eşit olur. Histogram, verinin geldiği olasılık yoğunluk fonksiyonunun kaba bir kestirimidir; kesikli durumda olasılık kütle fonksiyonu adını alır.
- **Ortalamalar.** Olasılıkta ortalama beklenen değerdir: kesikli dağılımda her değer olasılığıyla çarpılıp toplanır; eşit olasılıklı $n$ örnekte bu $\frac{1}{n}\sum x_i$ olur. Örneklem ortalaması bilinmeyen popülasyon ortalamasını kestirmek için kullanılır. Geometrik ortalama büyüme oranları gibi çarpımla yorumlanan pozitif sayılar içindir (ekrandan, 01:40:00), ama hesaplaması daha pahalıdır. Harmonik ortalama hız gibi birime göre tanımlı nicelikler içindir; tersler kullanıldığından, diğer değerler 1-10 arasındayken 100 olan tek bir değerin etkisini azaltır. Ağırlıklı aritmetik ortalamada ağırlıklar farklı örneklem büyüklüklerini ya da değerlerin güvenilirliğini temsil eder (ekrandan, 01:45:00); hoca Doppler ultrasonla ortalama kan akışı kestiriminde Fourier dönüşümü sonrası ağırlıklı ortalamanın kullanıldığını örnek verir. Kuvvet ortalaması, parametresine göre minimum, harmonik, geometrik, aritmetik ortalama ya da karesel ortalamaya dönüşen genel tanımdır.
- **Medyan ve mod.** Veri simetrik değilse (çarpıksa) medyan merkezî eğilimi daha iyi temsil eder. Mod en sık görülen değerdir. Dağılım normale yaklaştıkça ortalama, medyan ve mod aynı noktaya gelir; o zaman hesaplaması en ucuz olan seçilir.
- **Varyans ve standart sapma.** $s^2 = \frac{1}{n-1}\sum (x_i - \bar{x})^2$, $s = \sqrt{s^2}$. Normal dağılımda ortalamanın bir standart sapma altı ve üstü verinin yaklaşık %68,2'sini, iki standart sapma %95,4'ünü, üç standart sapma %99,7'sini kapsar. İki popülasyonu karşılaştırmak için örneklem ortalaması ve standart sapması çoğu zaman yeterlidir.
- **Kantiller ve beş sayı özeti.** Kantil, örneklemi eşit büyüklükte bitişik alt gruplara böler (fraktil de denir) (ekrandan, 01:55:00). Çeyrekler dörde, ondalıklar ona, yüzdelikler yüze böler. Sınavda 90. yüzdelikteysen sınava girenlerin %90'ı senden düşük almıştır. $Q_2$ medyandır; $Q_1$ medyanın altındaki örneklerin, $Q_3$ üstündekilerin medyanıdır. Beş sayı özeti (min, $Q_1$, $Q_2$, $Q_3$, max) kutu grafiğini oluşturur; açıklık max − min, IQR $Q_3 - Q_1$'dir.
- **Veri dönüşümü.** İki temel neden: bir alanda görünmeyen özellikler başka bir alanda belirginleşir; işlem başka bir alanda daha ucuz olur (zaman alanındaki konvolüsyon frekans alanında örnek örnek çarpma, çarpma logaritma alanında toplama, bölme çıkarma olur). İstatistikte dönüşüm, veriyi normale yaklaştırmak ve çok küçük ile çok büyük değerleri aynı grafikte göstermek (logaritmik ölçek) için de yapılır.
- **Normalleştirme.** Veri aralığı $[0, 1]$, $[-1, 1]$ ya da $[-1, 0]$ aralığına taşınır; örneğin $(x - x_{min})/(x_{max} - x_{min})$ değeri $[0,1]$ aralığına, $(x - x_{max})/(x_{max} - x_{min})$ değeri $[-1,0]$ aralığına götürür.
- **Korelasyon.** Pearson katsayısı +1'de en güçlü pozitif, −1'de en güçlü negatif ilişkiyi (aynı desen, 180 derece faz farkı), 0'da ilişkisizliği gösterir. Paydadaki standart sapmalar kaldırılınca örneklem kovaryansı elde edilir (ekrandan, 02:20:00).
- **Kategorik iki değişken.** Kontenjans tablosundan oranlar hesaplanır; dersteki kalp krizi örneğinde gruplardaki oranlar yaklaşık %1,7 ve %0,9'dur. <!-- BELİRSİZ: Tablo karesi yok; grupların adı altyazıda bozuk. --> İlişkinin gücü oranlar farkı ya da odds oranıyla ölçülür; odds oranı 1 ise ilişki yoktur, 1'den uzaklaştıkça ilişki güçlenir.
- **Hipotez testi ve kestirim.** Kestirim gözlenen veriyle bilinmeyen parametreyi tahmin etmektir; tek değer verilirse nokta kestirimi, olası değerler aralığı verilirse aralık kestirimidir. Sıfır hipotezine karşı yeterli kanıt varsa reddedilir, yoksa reddetmek için yeterli kanıt olmadığı söylenir.
- **Regresyon ve kümeleme.** Regresyon bir yanıt değişkeni ile açıklayıcı değişkenler arasındaki ilişkiyi modeller; son üç ayın altın fiyatından iki ay sonrasının fiyatını kestirmek örnektir. Model her zaman bir hata terimi içerir ve denetimli öğrenmeye örnektir. Kümeleme denetimsizdir: grup içi benzerlik yüksek, gruplar arası düşük olacak biçimde alt gruplar bulunur; temel kavram uzaklıktır (Öklid, Mahalanobis vb.). k-ortalamalar ve filogenetik ağaç kurulumunda görülen hiyerarşik kümeleme (dendrogram, yukarıdan aşağı ya da aşağıdan yukarı) anılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
