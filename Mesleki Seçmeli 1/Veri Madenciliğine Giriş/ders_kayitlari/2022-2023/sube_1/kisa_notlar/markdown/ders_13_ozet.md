# Ders 13 Çalışma Özeti

<!-- BELİRSİZ: Ders büyük ölçüde İngilizce anlatıldı; altyazının Türkçe kısımlarının çoğu anlamsız Whisper tekrarlarından oluşuyor. Bu yerlerdeki içerik slayt ve tahta karelerinden tamamlandı. Yaklaşık 00:50:20 ile 01:10:45 arası ara verildi. -->

## Genel Konular

- Aşırı uyum (overfitting) ve yanlılık-varyans ödünleşimi (ekrandan, 00:10:00)
  - Sınıflandırma modeli, sınıfları ayıran bir çizgi ya da eğri gibi düşünülebilir. Amaç, gerçek dünyada da iyi doğruluk ve iyi genellenebilirlik gösteren bir ayrım bulmaktır.
  - Model karmaşıklığı arttıkça eğitim örneklerindeki hata sürekli düşer. Test örneklerindeki hata bir noktaya kadar düşer, sonra yeniden yükselir; iki eğri arasında bir boşluk (gap) açılır.
  - Düşük karmaşıklık: yüksek yanlılık, düşük varyans. Yüksek karmaşıklık: düşük yanlılık, yüksek varyans.
  - Slayttaki maddeler: modeli kurmakta kullanılan veri üzerindeki hata yanıltıcı olabilir, gelecekteki performansı göstermez, aşırı karmaşıklık modelin gelecekteki veride doğruluğunu düşürebilir, buna yanlılık-varyans ödünleşimi de denir, modelleme bu yüzden alan uzmanlığı ister.
- Veri örnekleme ve eğitim/test ayrımı (ekrandan, 00:15:00 ve 00:20:00)
  - Veri kümesi $x_1, x_2, \dots, x_n$ öznitelikleri ve $y$ etiketiyle satırlardan oluşur. Satırların bir kısmı eğitim, kalanı test verisi olur; oran %80/%20 ya da %70/%30 gibi seçilebilir.
  - Rastgele seçimde bile örnekleme yanlı olabilir. Hocanın örneği: insanların boyunu tahmin ederken basketbolcular tesadüfen eğitim kümesinde çok, test kümesinde az olabilir.
- K-katlı çapraz doğrulama (cross-validation) (00:15:02 - 00:18:53)
  - Veri $K$ parçaya (örneğin 5) bölünür. Her turda bir parça test, kalanlar eğitim olur; her turun doğruluğu (örneğin %80, ..., %84) hesaplanır ve sonunda ortalaması alınır.
  - Böylece verinin her parçası hem eğitimde hem testte yer alır ve örnekleme yanlılığı azalır.
  - Birden fazla modeli karşılaştırırken çapraz doğrulama yapılmazsa, görülen başarı modelin değil rastgele örneklemenin sonucu olabilir.
- Hiperparametre ayarı ve doğrulama (validation) kümesi (ekrandan, 00:25:00)
  - Sinir ağı örneği: batch boyutu, nöron sayısı, katman sayısı, optimizasyon yöntemi, aktivasyon fonksiyonu gibi hiperparametrelerin farklı birleşimleri denenir ve en iyi test doğruluğu (örneğin %85) veren seçilir.
  - Sorun: bu seçim yalnız o test kümesine göre yapıldığı için elde edilen doğruluk gerçek dünya tahmini değildir. Hiperparametreleri seçmek için ayrı bir doğrulama kümesi, son başarıyı ölçmek için hiç dokunulmamış bir test kümesi gerekir.
  - Slayttaki bölme: eğitim yaklaşık %60 (ayarlanabilir parametreler $w$ öğrenilir), doğrulama yaklaşık %20 (diğer parametreler öğrenilir ya da sınıflandırıcı seçilir), test yaklaşık %20 (yalnız son performansı ölçmek için).
- Model parametreleri ve hiperparametreler (00:28:27)
  - Model parametreleri eğitim verisinden öğrenilir; tasarımcı elle belirlemez.
  - Hiperparametreleri mühendis ya da model geliştirici belirler: öğrenme oranı, katman sayısı, aktivasyon fonksiyonları, her katmandaki birim sayısı, batch boyutu, epoch sayısı vb.
- Hiperparametre arama yöntemleri (ekrandan, 00:30:00)
  - Izgara araması (grid search): bütün birleşimleri dener, belirli bir strateji izlemez. Çok sayıda hiperparametrede hiç bitmeyecek kadar uzun sürer.
  - Rastgele arama (random search): değerleri rastgele örnekler. Slayt: bazı hiperparametreler pek önemli değildir, bazıları önemlidir; rastgele örnekleme önemli parametrenin daha çok farklı değerini dener ve aralığı daha hızlı tarar.
  - Bayesçi arama (Bayesian search): hangi hiperparametrelerin iyi sonuç verme olasılığının daha yüksek olduğuna olasılıkla karar verir.
- Sınıflandırma ölçütleri ve karışıklık matrisi (ekrandan, 00:35:00)
  - Doğruluk, kesinlik ve duyarlılık karışıklık matrisinden hesaplanır; sonucu matris olarak göstermek dağılımı görmek için daha iyidir.
  - $\text{Recall} = \dfrac{TP}{TP+FN}$, $\text{Precision} = \dfrac{TP}{TP+FP}$, $\text{Accuracy} = \dfrac{TP+TN}{\text{Total}}$.
  - Hata oranı $= \dfrac{FN+FP}{\text{Total}}$; yanlış alarm oranı $= 1 - \text{özgüllük}$.
  - Hocanın sınıflandırmada en çok kullandığı ölçütler: kesinlik, duyarlılık, F1 ve doğruluk.
- Dengesiz veride doğruluğun yanıltıcılığı (ekrandan, 00:35:00)
  - Dolandırıcılık örneği: 614 normal ve 14 dolandırıcılık kaydının hepsini "normal" tahmin eden modelin doğruluğu 0.9777'dir, ama model işe yaramaz; asıl bulunmak istenen azınlık sınıfıdır.
- Tip 1 ve tip 2 hata (ekrandan, 00:40:00)
  - Yanlış pozitif tip 1, yanlış negatif tip 2 hatadır. İkisi de hata olsa da ağırlıkları farklıdır; yanlış negatif genelde daha zararlıdır (kanser örneği).
  - Dengesiz veride yüksek duyarlılık (az yanlış negatif) daha önemlidir.
- ROC eğrisi ve AUC (ekrandan, 00:45:00)
  - ROC eğrisi yanlış pozitif oranına karşı doğru pozitif oranını çizer. Sol üst köşeye yakın eğriler daha iyidir; köşegen rastgele sınıflandırıcıdır.
  - ROC eğrileri sınıf dağılımındaki değişime duyarsızdır: test kümesindeki pozitif/negatif oranı değişse de eğri değişmez.
  - Eğri altındaki alan (AUC) eğrinin kapsadığı alanı gösterir; kusursuz modelde alan 1'dir (slayt örneğinde 0.79).
- Doğruluk ve çalışma süresi (ekrandan, 00:50:00)
  - Üç sınıflandırıcı: A %90 / 80 ms, B %92 / 95 ms, C %95 / 1.500 ms. Büyük veride ve kullanıcıya dönük uygulamalarda çalışma süresi de dikkate alınmalıdır.
- Regresyon ölçütleri (ekrandan, 01:20:00)
  - Toplam hata, gerçek değerle tahmin arasındaki farklardan ($y_i - f_i$) kurulur.
  - MSE $= \frac{1}{n}\sum (y_i - f_i)^2$, RMSE $= \sqrt{\frac{1}{n}\sum (y_i - f_i)^2}$, MAPE $= \left(\frac{1}{n}\sum \left|\frac{y_i - f_i}{y_i}\right|\right)\cdot 100$. Slayt örneğinde MSE 7.96, RMSE 2.82, MAPE %120.
  - $R^2$: modelin, $y$'nin ortalamasını tahmin etmekten ne kadar iyi olduğunu gösterir. 0 ise regresyon doğrusu ortalamadan farksızdır, 1 ise bütün noktalar doğrunun üzerindedir.
  - İyi bir regresyon modelinde $R^2$ yüksek, RMSE ve ortalama yüzde hata düşük olmalıdır; model seçiminde çapraz doğrulama kullanılmalıdır.
- Dengesiz veri için örnekleme yöntemleri (ekrandan, 01:25:00 ve 01:30:00)
  - Rastgele aşırı örnekleme (ROS): eğitim kümesindeki azınlık sınıfı (dolandırıcılık) kayıtları çoğaltılır. Test kümesine dokunulmaz.
  - Rastgele eksik örnekleme (random undersampling): çoğunluk sınıfından (normal) kayıtlar azaltılır.
  - SMOTE (Synthetic Minority Oversampling): bir azınlık noktasının $K$ en yakın azınlık komşusu bulunur (örneğin $K=4$), biri rastgele seçilir ve iki nokta arasında 0 ile 1 arası rastgele bir oranla yeni sentetik nokta üretilir.
- Python'da imbalanced-learn ardışık düzeni (pipeline) (01:32:07 - 01:33:53)
  - Normal akış: model örneklenir, `fit` ile eğitilir, sonra tahmin yapılır.
  - imbalanced-learn kütüphanesindeki pipeline ile birden fazla adım (örneğin SMOTE, PCA ve lojistik regresyon) sırayla tek `fit` çağrısında uygulanabilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Eğitim verisindeki başarı yanıltıcıdır
  - Karmaşıklık arttıkça eğitim hatası düşmeye devam eder ama test hatası yükselir; modelin değeri görmediği veride ölçülür.
- Modelleri karşılaştırırken çapraz doğrulama
  - Karşılaştırmanın yansız tahminlere dayanması gerekir; yoksa farkı rastgele örnekleme yaratmış olabilir.
- Hiperparametreleri test kümesine göre seçmek hatalıdır
  - Hiperparametre seçimi için doğrulama kümesi, son değerlendirme için temiz bir test kümesi gerekir.
- Çok hiperparametrede ızgara araması yerine rastgele ya da Bayesçi arama
  - Izgara araması basit modellerde bile günlerce sürebilir.
- Dengesiz veride yüksek doğruluk sizi mutlu etmemeli
  - %97 doğrulukla bütün kayıtları "normal" diyen model azınlık sınıfını hiç yakalamaz ve kullanışsızdır.
- Yanlış negatifler genelde daha ciddidir
  - Kanser örneğinde hasta birine sağlıklı demek, sağlıklı birine yanlış alarm vermekten daha zararlıdır; bu yüzden duyarlılık önemlidir.
- Yeniden örnekleme yalnız eğitim verisine uygulanır
  - Test verisi gerçek dünya dağılımını temsil etmelidir.

## Kısa Tekrar Notları

- Düşük karmaşıklık: yüksek yanlılık, düşük varyans; yüksek karmaşıklık: düşük yanlılık, yüksek varyans (aşırı uyum).
- K-katlı çapraz doğrulama: $K$ tur, her turda bir parça test; doğrulukların ortalaması alınır.
- Eğitim ~%60, doğrulama ~%20, test ~%20; test yalnız son performans için.
- Parametre veriden öğrenilir, hiperparametre geliştirici tarafından belirlenir.
- Grid search: bütün birleşimler; random search: rastgele örnekleme; Bayesian search: olasılığa dayalı seçim.
- Recall $= TP/(TP+FN)$, Precision $= TP/(TP+FP)$, Accuracy $= (TP+TN)/\text{Total}$.
- Hata oranı $= (FN+FP)/\text{Total}$; yanlış alarm oranı $= 1 -$ özgüllük.
- Tip 1 = yanlış pozitif, tip 2 = yanlış negatif.
- ROC: FPR'ye karşı TPR; sol üst köşe iyi, köşegen rastgele; sınıf dağılımına duyarsız.
- MSE, RMSE, MAPE, $R^2$; $R^2$ yüksek, hatalar düşük olmalı.
- ROS azınlığı çoğaltır, undersampling çoğunluğu azaltır, SMOTE komşular arasında sentetik azınlık noktası üretir.

## Detaylı Açıklamalar

- **Aşırı uyum.** Sınıfları ayıran eğri çok ayrıntılı çizilirse eğitim verisindeki bütün noktalar doğru sınıflanabilir, ama bu ayrım yeni veride tutmaz. Slayttaki grafikte yatay eksen model karmaşıklığı, dikey eksen tahmin hatasıdır. Eğitim örneklerinin hatası (yeşil eğri) karmaşıklıkla sürekli düşer. Test örneklerinin hatası (kırmızı eğri) önce düşer, bir noktada en küçük olur, sonra yeniden yükselir. İki eğri arasındaki açıklık aşırı uyumun göstergesidir (ekrandan, 00:10:00).
- **Çapraz doğrulama.** Tek bir rastgele eğitim/test ayrımı şansa bağlıdır. Hocanın boy tahmini örneğinde basketbolcuların çoğu eğitim kümesine düşerse model test kümesinde olduğundan farklı görünür. K-katlı çapraz doğrulamada veri $K$ parçaya bölünür, her parça bir kez test olur ve $K$ doğruluğun ortalaması modelin yansız bir başarı tahminidir. Bu yöntem özellikle birden fazla modeli adil karşılaştırmak için kullanılır.
- **Doğrulama kümesi.** Hiperparametrelerin her birleşimi aynı test kümesinde denenip en iyisi seçilirse, test kümesi aslında seçim sürecine katılmış olur ve %85 gibi bir sonuç gerçek dünya başarısını göstermez. Bu yüzden veri üçe ayrılır: eğitim kümesi modeli eğitir, doğrulama kümesi hiperparametreleri ve sınıflandırıcıyı seçer, test kümesi yalnız sonda kullanılır (ekrandan, 00:25:00). Hoca gerçek dünyada, örneğin finansal uygulamalarda, %1-2'lik farkların bile büyük önem taşıyabileceğini söyledi.
- **Arama yöntemleri.** Slayttaki karşılaştırmada iki boyutlu bir uzayda ızgara düzeni 9 noktayı 3×3 yerleştirir; önemli parametrenin yalnız 3 farklı değeri denenir. Rastgele düzende yine 9 nokta vardır ama önemli parametrenin 9 farklı değeri denenir ve performans tepesine yaklaşma şansı artar (ekrandan, 00:30:00).
- **Karışıklık matrisi örneği.** Ekrandaki matriste referans (gerçek) 0 sütununda 614, 1 sütununda 14 kayıt vardır ve modelin bütün tahminleri 0'dır. Doğruluk $614/628 \approx 0.9777$ olur; ama dolandırıcılık sınıfı için duyarlılık $0/14 = 0$'dır (ekrandan, 00:35:00).
- **Tip hataları.** Slaytta gebelik testi örneği vardır: erkeğe "hamilesiniz" demek tip 1 (yanlış pozitif), hamile kadına "hamile değilsiniz" demek tip 2 (yanlış negatif) hatadır (ekrandan, 00:40:00). Hoca kanser örneğiyle tip 2 hatanın genelde daha ciddi olduğunu anlattı.
- **ROC ve AUC.** Kusursuz sınıflandırıcı sol üst köşeden geçer; köşegenin altında kalan eğri rastgeleden kötüdür. ROC'de kullanılan TP ve FP oranları sınıf dağılımından bağımsız olduğu için eğri, test kümesindeki pozitif/negatif oranı değişse de değişmez (ekrandan, 00:45:00).
- **Regresyon ölçütleri.** Hoca tahtada noktalar ve bir regresyon doğrusu çizerek anlattı: model yokken herhangi bir $x$ için en güvenli tahmin $y$'nin ortalamasıdır. $R^2$, modelin bu ortalama tahmine göre hatayı ne kadar azalttığını gösterir (ekrandan, 01:15:00). MAPE normalde 0 ile 100 arasında beklenir; tahminler gerçek değerlerden çok uzaksa 100'ü geçebilir, bu iyi bir durum değildir.
- **SMOTE.** Slayttaki örnekte bir dolandırıcılık noktasının ($X$) 4 en yakın dolandırıcılık komşusu ($X_1, \dots, X_4$) bulunur, biri ($X_4$) rastgele seçilir ve iki nokta arasında yeni bir nokta üretilir. Hoca oranı 0.6 alarak yeni noktanın bir uçtan 0.6, diğerinden 0.4 oranında katkı aldığını söyledi (ekrandan, 01:30:00).

> **Ders sonrası not:** Hoca kesinliği sözlü olarak "TP bölü FP" gibi söyledi (00:35:18); doğrusu ekrandaki formüldür: $TP/(TP+FP)$. $R^2$ için de "model hatalarının toplamı bölü varyans" dedi (01:14:12); büyük olasılıkla kastettiği $R^2 = 1 - \frac{\sum (y_i - f_i)^2}{\sum (y_i - \bar{y})^2}$ ifadesidir.

<!-- BELİRSİZ: Pipeline adımlarının sırası anlatımda tutarsız: hoca önce "PCA, sonra SMOTE, sonra lojistik regresyon", ardından "SMOTE, sonra PCA, sonra lojistik regresyon" dedi (01:33:25 - 01:33:39). Kod karesi yok. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
