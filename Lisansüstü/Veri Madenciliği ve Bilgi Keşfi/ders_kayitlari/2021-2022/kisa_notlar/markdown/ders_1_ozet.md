# Ders 1 Çalışma Özeti

## Genel Konular

- Veri ön işleme konusunun kısa tekrarı
  - Sayısal ve kategorik veri türleri, ham verideki sorunlar, normalizasyon, veri yumuşatma (data smoothing), fark ve oranlarla yeni öz nitelik türetme (vücut kitle indeksi örneği), eksik veri tamamlama, zamana bağlı veri ve aykırı değer analizi hatırlatıldı.
  - Aykırı değer analizinde kutu grafiği (boxplot) yöntemi: veri sıralanır, medyan $M$ bulunur, veri medyana göre iki parçaya ayrılır, her parçanın medyanı $Q_1$ ve $Q_3$ olarak hesaplanır (ekrandan, 00:10:00).
  - Beş sayılık özet: min, $Q_1$, $M$, $Q_3$, max. Çeyrekler açıklığı $IQR = Q_3 - Q_1$; genellikle $Q_3$'ün $1.5 \times IQR$ üstünde ya da $Q_1$'in $1.5 \times IQR$ altında kalan değerler aykırı sayılır. Katsayı 1 ya da 2 de seçilebilir, derste 1.5 kullanılıyor.
- Veri indirgeme (data reduction) ve amaçları
  - Bir uygulamada (doğal dil işleme, churn analizi, spam tespiti vb.) probleme girdi olabilecek parametreler öz nitelik olarak veri setine eklenir; bazı uygulamalarda örnek başına 150'ye yakın öz nitelik üretilebilir.
  - Bu öz niteliklerin hepsi sınıfı belirlemede etkili değildir; önemsiz olanların elenmesi gerekir.
  - Bölüm hedefleri (ekrandan, 00:15:00): boyutluluk farkları (öz nitelik, örnek, değer), veri indirgemenin avantajları, öz nitelik seçimi ve öz nitelik birleştirme, entropi tabanlı teknik ve temel bileşen analiziyle öz nitelik sıralama, ChiMerge ve bin tabanlı teknikler, artımlı ve ortalama örneklere dayalı yaklaşımlar.
- Büyük veri setlerinin boyutları
  - Ön işlenmiş bir veri seti üç boyutlu düşünülür: öz nitelikler (sütunlar), örnekler (satırlar, sample) ve her örneğin her öz nitelikte aldığı değerler.
  - Örnek: hastane veri setinde her satır bir hasta, her sütun bir tetkik sonucudur.
  - İndirgeme üç boyutta da yapılabilir, fakat en yaygını öz nitelik sayısını azaltmaktır. Örnek sayısını azaltmaya ancak çok tutarsız ya da çok sayıda örnek varsa başvurulur.
  - Boy ve kilo yerine bunlardan türetilen vücut kitle indeksini kullanmak da bir veri indirgemedir (iki öz nitelik bire iner).
- Veri indirgemenin kazandırdıkları (ekrandan, 00:20:00)
  - Hesaplama süresi: daha basit veri daha hızlı işlenir.
  - Tahmin/betimleme doğruluğu: ayırt edici öz nitelikler daha güvenilir ve başarılı model verir; gereksiz öz nitelikler modeli hedeften saptırabilir.
  - Modelin gösterimi: az öz nitelikli veri daha kolay anlaşılır ve görselleştirilir; gösterim sadeleşirse doğruluktaki küçük bir düşüş kabul edilebilir.
- Öz nitelik indirgemenin iki yolu
  - Öz nitelik seçimi (feature selection): mevcut öz niteliklerden en ayırt edici olanların seçilmesi (örneğin 10 öz nitelikten en iyi 4-5'i).
  - Öz nitelik birleştirme (feature composition): öz nitelikler birleştirilerek yeni öz nitelikler türetilir; öz nitelik uzayı başka bir koordinat sistemine taşınarak veri daha ayrıştırılabilir hale getirilir. Bunun için temel bileşen analizi (PCA) kullanılır.
  - Veri etiketliyse (gözetimli) ortalama-varyans yöntemi, etiketsizse (gözetimsiz) entropi tabanlı yöntem kullanılır.
- Ortalama ve varyansa dayalı öz nitelik seçimi (ekrandan, 00:25:00 ve 00:30:00)
  - Sınıf etiketlerinin bilindiği varsayılır; her öz nitelik için sınıf içi ortalamalar ve varyanslar hesaplanır.
  - $A$ ve $B$ iki sınıfın öz nitelik değerleri, $n_1$ ve $n_2$ örnek sayılarıdır:
    - $SE(A-B) = \sqrt{\mathrm{var}(A)/n_1 + \mathrm{var}(B)/n_2}$
    - $\mathrm{TEST} = |\mathrm{mean}(A) - \mathrm{mean}(B)| \, / \, SE(A-B) > \text{eşik değer}$
  - Ortalamalar birbirinden uzaksa öz nitelik iki sınıfı ayırmada değerlidir; ortalamalar ayırt edilemiyorsa öz niteliğe ilgi azalır.
  - Yöntem sezgiseldir ve optimal değildir; öz nitelik dağılımının bilinmemesi (normal dağılım varsayımı) zayıf yanıdır.
- Entropi tabanlı öz nitelik sıralamaya giriş (gözetimsiz)
  - Sınıf etiketi yoksa ortalama-varyans yöntemi kullanılamaz; örnekler arası benzerlik üzerinden entropi ölçülerek öz nitelikler sıralanır.
  - Fikir: ilgisiz ya da gereksiz bir öz nitelik çıkarıldığında veri setinin temel özellikleri değişmez; örnekler arasındaki ayrım korunarak olabildiğince çok öz nitelik çıkarılmak istenir (ekrandan, 00:45:00).
  - Benzerlik ile uzaklık ters orantılıdır: $S_{ij} = e^{-\alpha D_{ij}}$, $\alpha = -(\ln 0.5)/\bar{D}$; $\bar{D}$ veri setindeki ortalama uzaklıktır; uygulamada $\alpha = 0.5$ sabiti de kullanılmıştır (ekrandan, 01:10:00).
  - Normalize Öklit uzaklığı: $D_{ij} = \left[\sum_{k=1}^{n} \left(\frac{x_{ik} - x_{jk}}{\max_k - \min_k}\right)^2\right]^{1/2}$ (ekrandan, 01:15:00).
  - Kategorik öz niteliklerde Hamming uzaklığı, Jaccard benzerliği gibi ölçüler doğrudan kullanılır; karışık veri setinde kategorik öz nitelikler one-hot encoding ile sayısallaştırılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Test skorunun yorumu
  - Kesrin payı (ortalamalar arası uzaklık) büyük, paydası (varyanslara dayalı $SE$) küçük olmalıdır; skor ne kadar büyükse öz nitelik o kadar ayırt edicidir.
  - Formülün not alınması özellikle istendi.
- Eşik değer seçimi
  - Eşiği önceden koymak kolay değildir. Bütün öz niteliklerin test skorları büyükten küçüğe sıralanır; skorlarda büyük bir sıçrama olan yere eşik konabilir. Bu karar deneyimle verilir.
- Uzaklık ve benzerlik ilişkisi
  - "İki örnek arasındaki uzaklık ne kadar azsa benzerlik o kadar çoktur." Dönüşüm formülü bu ters ilişkiyi kurar; farklı dönüşüm formülleri de kullanılabilir.
- Veri seti bir matristir
  - Satırlar örnekleri, sütunlar öz nitelikleri gösterir; $x_{i,k}$, $i$. örneğin $k$. öz nitelik değeridir (örneğin $x_{1,3}$ birinci örneğin üçüncü öz niteliği).

## Kısa Tekrar Notları

- Veri indirgeme üç boyutta yapılabilir: öz nitelik, örnek, değer; en yaygını öz nitelik indirgemedir.
- Kazanımlar: hesaplama süresi, doğruluk, modelin anlaşılır gösterimi.
- Öz nitelik indirgeme = öz nitelik seçimi + öz nitelik birleştirme (PCA).
- Etiketli veri: ortalama-varyans testi; etiketsiz veri: entropi tabanlı sıralama.
- $\mathrm{TEST} = |\bar{A} - \bar{B}| / \sqrt{\mathrm{var}(A)/n_1 + \mathrm{var}(B)/n_2}$; büyük skor = ayırt edici öz nitelik.
- Derste örnekte $Y$ öz niteliği seçildi, $X$ indirgeme adayı çıktı.
- $S_{ij} = e^{-\alpha D_{ij}}$, $\alpha = -(\ln 0.5)/\bar{D}$; $D_{ij}$ normalize Öklit uzaklığıdır.
- Boxplot: beş sayılık özet, $IQR = Q_3 - Q_1$, $1.5 \times IQR$ kuralı.

## Detaylı Açıklamalar

- Ortalama-varyans örneği (ekrandan, 00:35:00 ve 00:40:00)
  - Veri setinde 6 örnek, iki sayısal öz nitelik ($X$, $Y$) ve bir sınıf etiketi ($C$: $A$ ya da $B$) vardır. Slaytta "üç öz nitelik" yazmasına rağmen $C$ sınıf etiketi olduğu için öz nitelik sayısı ikidir. <!-- BELİRSİZ: veri setinin satır satır tablosu karelerde görünmüyor; aşağıdaki sınıf bazlı değerler slayttan alındı. -->
  - Sınıflara ayrılmış değerler: $X_A = \{0.3, 0.6, 0.5\}$, $X_B = \{0.2, 0.7, 0.4\}$, $Y_A = \{0.7, 0.6, 0.5\}$, $Y_B = \{0.9, 0.7, 0.9\}$.
  - Gözle inceleme: $X$ ekseninde $A$ ve $B$ değerleri iç içe geçmiştir (0.2 B, 0.3 A, 0.4 B, ...), $Y$'de ise $A$ değerleri 0.5-0.7, $B$ değerleri 0.7-0.9 aralığındadır; $Y$ sınıfları daha iyi ayırır.
  - Ortalamalar: $\bar{X}_A = 0.4667$, $\bar{X}_B = 0.4333$ (birbirine çok yakın), $\bar{Y}_A = 0.6$, $\bar{Y}_B = 0.8333$ (fark daha büyük).
  - Slayttaki sonuçlar: $SE(X_A - X_B) = 0.4678$, $\mathrm{TEST}_X = 0.0735 < 0.5$; $SE(Y_A - Y_B) = 0.0875$, $\mathrm{TEST}_Y = 2.6667 > 0.5$. Eşik 0.5 alınırsa $X$ indirgeme adayıdır, $Y$ korunur.
  - Ders sonrası not: Slaytta $\mathrm{Var}(X_B) = 0.6333$ yazıyor; $\{0.2, 0.7, 0.4\}$ için örneklem varyansı $0.0633$'tür (python ile kontrol edildi). Doğru değerle $SE(X_A - X_B) \approx 0.1700$ ve $\mathrm{TEST}_X \approx 0.196$ çıkar; yine 0.5'in altında olduğundan karar değişmez. $Y$ için doğru değerler $SE \approx 0.0882$ ve $\mathrm{TEST}_Y \approx 2.646$'dır.
- Test formülündeki $SE(A-B)$ ifadesi
  - Buradaki "$A-B$" bir çıkarma işlemi değil, $A$ ile $B$ sınıflarının varyanslarını birleştiren ifadenin adıdır. Bir sınıfın varyansı büyüdükçe payda büyür, skor küçülür ve öz nitelik değersizleşir.
  - Ortalamalar yakın, varyanslar çok farklıysa da karar test skoruyla verilir; skor varyansı da hesaba kattığı için öz nitelikleri sıralamaya imkan verir.
- Öz nitelik birleştirme ve PCA
  - Örneğin üç öz nitelikli bir veri üç boyutlu bir uzayda yer alır; koordinat sistemi başka bir sisteme taşınarak veri daha ayrıştırılabilir bir forma getirilir. Temel bileşen analizi bu dönüşümü yapar ve hangi yeni bileşenlerin ayırt edici olduğunu gösterir. Ayrıntısı sonraki derste anlatılacaktır.
- Benzerlik ölçüsü
  - Sınıf etiketi olmayan veride yapılabilecek tek şey örneklerin birbirine benzerliğinden sonuç çıkarmaktır. Sayısal veride önce iki örnek arasındaki Öklit uzaklığı hesaplanır, sonra $S_{ij} = e^{-\alpha D_{ij}}$ dönüşümüyle benzerliğe çevrilir. Uzaklık küçük (0'a yakın) ise benzerlik büyük, uzaklık büyük (1'e yakın) ise benzerlik küçük olur.
  - Normalize Öklit uzaklığında her boyuttaki fark o boyutun $\max_k - \min_k$ aralığına bölünür; böylece ölçeği büyük öz nitelikler uzaklığı tek başına belirlemez.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
