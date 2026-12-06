# Ders 7 Çalışma Özeti

## Genel Konular

- Dersin biçimi: öğrenci proje sunumları
  - Bu derste öğrenciler, seçtikleri bir makaleyi özetleyip makaledeki veri madenciliği adımlarını kendi kodlarıyla tekrarladılar. Her sunumun sonunda hoca yöntemle ilgili sorular sordu.
  - Sunumların ortak teması veri ön işlemenin (eksik değer, aykırı değer, normalizasyon, kodlama, örnekleme, özellik seçimi) model başarısına etkisiydi.
- IoT ağlarında derin öğrenme ile anomali (saldırı) tespiti
  - Saldırı tespit sistemleri (IDS) imza tabanlı ve anomali tabanlı olarak ikiye ayrılır. İmza tabanlı IDS bilinen saldırı imzalarını bir veritabanında tutar, yeni bir saldırıyı yakalayamayabilir. Anomali tabanlı IDS normal davranışı tanımlar, onun dışındakini anomali sayar.
  - MQTT-IoT-IDS2020 veri setinde 5 sınıf vardı: normal trafik, MQTT kaba kuvvet (brute force), agresif tarama (scan_A), UDP tarama (scan_sU) ve SSH kaba kuvvet (Sparta). Her sınıftan 100.000 örnek alınarak 500.000 örneklik dengeli bir veri seti kuruldu (ekrandan, 00:15:00).
  - Ön işleme: sayısal olmayan sütunlar (zaman damgası, kaynak ve hedef IP) atıldı, min-max ile $[-1, 1]$ aralığına ölçekleme yapıldı, sınıf etiketleri sayıya çevrildi. Veri %80 eğitim, %10 doğrulama, %10 test olarak bölündü.
  - Model: 4 evrişim katmanlı tek boyutlu CNN (filtre sayıları 32, 64, 128, 256), ReLU, ortalama havuzlama, dropout, normalizasyon, düzleştirme, tam bağlı katman ve çok sınıflı çıkış için softmax. 100 epok planlandı, erken durdurma (5 epok iyileşme yoksa) ile eğitim 47. epokta durdu. Doğruluk yaklaşık %85 çıktı.
- NBA final maçlarının sonucunu tahmin etme
  - Kaggle'dan alınan 1980-2018 NBA finalleri veri seti: 440 örnek, 24 değişken (ekrandan, 00:35:00). Hedef değişken, takımın maçı kazanıp kazanmadığıdır (sınıflandırma).
  - Ön işleme: eksik üçlük yüzdesi değerleri diğer sütunlardan hesaplanarak dolduruldu, hatalı bir dakika değeri düzeltildi, takım adı yerine "önceki kazanılan maç sayısı" ve "uzatma sayısı" gibi türetilmiş değişkenler kuruldu, Z-skor ve min-max ölçekleme, eşit genişlikli 5 aralıkla ayrıklaştırma yapıldı.
  - Farklı özellik seçim yöntemleriyle üretilen veri setleri lojistik regresyon, SVM, MLP ve karar ağacı ile denendi. 2010 öncesi eğitim, sonrası test olarak ayrıldı.
- Web kullanım madenciliği
  - Makale, ön işleme adımını atlayarak ham web erişim verisinin doğrudan analiz edilmesini öneriyordu. Makalenin verisi 22.104 oturum ve 161.672 sayfa görüntülemeden oluşuyordu (ekrandan, 00:40:00).
  - Öğrencinin çalışmasında `access.log` ve IP-host adı dosyalarıyla zamansal trafik, ülke bazlı erişim, HTTP yanıt kodları (404, 500), bot trafiği ve şüpheli IP analizleri yapıldı. Makine öğrenmesi modeli kullanılmadı.
- Medikal görüntülerde (BT ve MR) ön işleme
  - Makalede BT için 5, MR için 4 ön işleme adımı anlatılıyordu. İki türün gürültü kaynakları farklı olduğu için adımlar da farklıdır.
  - BT adımları: gürültü giderme (uzaysal ve frekans tabanlı yöntemler), interpolasyon (kübik spline, B-spline), kayıt/hizalama (registration), pencereleme (Hounsfield birimine göre kırpma) ve normalizasyon.
  - MR adımları: gürültü giderme (Gauss ve Rician filtreleme), bias field (yoğunluk eşitsizliği) düzeltmesi, kayıt/hizalama ve histogram tabanlı yoğunluk standartlaştırma.
  - Ön işlemenin segmentasyon başarısını sınıflandırmaya göre çok daha fazla artırdığı görüldü (ekrandan, 01:00:00).
- Yumurtalık tümörü verisinde ön işleme ve SMOTE
  - Makalede eksik değerler önce tekli, sonra çoklu imputasyonla dolduruldu, gürültülü veriler DBSCAN ile bulundu, min-max ölçekleme ve PCA ile 52 özellikten 12 bileşene indirgeme yapıldı. Ön işleme doğruluğu ortalama %72'den %83'e çıkardı.
  - Öğrencinin verisinde (349 hasta, 50 özellik) sınıflar zaten dengeliydi (172 iyi huylu, 177 kötü huylu). SMOTE ile iki sınıf 284'er örneğe çıkarıldı (ekrandan, 01:20:00). En iyi sonuçlar gradient boosting ve XGBoost ile alındı.
- Sosyal medya verisiyle travmatik beyin hasarı analizi
  - Reddit'teki bir alt forumdan 2013-2021 arasında toplanan 4.829 gönderiden 3.648'i kullanıldı.
  - Metin ön işleme: stopword çıkarma, bigram/trigram, spaCy ile lemmatization (ekrandan, 01:30:00).
  - VADER ile duygu analizi (puan $[-1, 1]$, 0,05 eşiği): %48 negatif, %42 pozitif, %8 nötr. LDA ile konu modelleme, UMass tutarlılık ölçütüne göre en uygun konu sayısı 3 (iyileşme, semptomlar, tıbbi bakım).
- Akıllı telefon sensörleriyle insan aktivitesi tanıma (HAR)
  - UCI HAR veri seti: 30 katılımcı, 6 aktivite, ivmeölçer ve jiroskop.
  - Keşifsel analiz: aktivite başına veri dağılımı, ivme büyüklüğü ve yerçekimi açısı kutu grafikleri (ekrandan, 01:45:00), farklı perplexity değerleriyle t-SNE. Hareketsiz aktiviteler (ayakta durma, oturma, uzanma) kompakt kümeler oluşturdu.
  - En iyi model doğrusal SVC oldu, doğruluk %96,66.
- Diyabet hastalarında 30 gün içinde yeniden yatış tahmini
  - UCI'daki 130 ABD hastanesi verisi: 101.766 örnek, 49 değişken ve bir sınıf. ">30 gün" sınıfı atılarak problem ikili hale getirildi, her sınıftan rastgele 2.500 örnek alındı.
  - Ön işleme: "?" değerleri eksik sayıldı, ırk değişkeni mod ile dolduruldu, çok eksik olan sütunlar silindi, Z-skor normalizasyonu ve label encoding uygulandı. Öğrenci, karışık kodlu tanı değişkenini ek olarak gruplayıp kodladı.
  - Yöntem: 10 katlı çapraz doğrulama, RF, NN, SVM ve genetik algoritmayla hiperparametresi ayarlanan GA-SVM (ekrandan, 01:55:00). Normalizasyon SVM ve NN başarısını artırdı, Random Forest'ı etkilemedi. En iyi model Random Forest oldu.
- Kredi kartı dolandırıcılığı: dengesiz veri ve veri sızıntısı
  - Veri seti 284 bin işlemden oluşuyordu, bunların yalnızca birkaç yüzü dolandırıcılıktı. Özellikler PCA ile maskelenmişti.
  - Makalede ADASYN ile aşırı örnekleme ve çapraz doğrulamalı yinelemeli özellik eleme (RFECV) kullanılmıştı. Ancak aşırı örnekleme, veri eğitim ve test diye bölünmeden önce bütün veriye uygulanmıştı. Bu bir veri sızıntısıdır (data leakage) ve neredeyse %100 başarıya yol açar (ekrandan, 02:25:00).
  - Öğrenci aşırı örneklemeyi yalnız eğitim setine uyguladı, ayrıca rastgele alt örneklemeyi denedi. Alt örneklemeyle azınlık sınıfının F1 skoru %93-94'e çıktı.
- Düşük dozlu BT ile akciğer kanseri riski (Sybil modeli) ve cinsiyetin etkisi
  - Sybil, tek bir düşük dozlu BT (LDCT) görüntüsünden sonraki 6 yılın her biri için kümülatif akciğer kanseri riskini veren açık kaynaklı bir 3B CNN modelidir. 3B ResNet-18 kodlayıcı, MaxPool3D, dikkat yönlendirmeli havuzlama ve hazard katmanından oluşur, 5 modelin ortalaması alınır (ekrandan, 02:35:00).
  - İncelenen makale, modelin başarısının cinsiyete göre değişip değişmediğini test ediyordu.
- Tümör veri setinde tekli ve çoklu imputasyon
  - Tekli imputasyon eksik değeri mod, medyan ya da ortalama ile doldurur. Çoklu imputasyon diğer değişkenlerden kurulan bir regresyon modeliyle tahmin eder.
  - Makalenin ön işleme akışı: çoklu imputasyon, kümelemeyle gürültü temizleme, min-max, tabakalı örnekleme, özellik önemi / PCA / korelasyon matrisi / yinelemeli özellik eleme (ekrandan, 02:45:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Kategorik öznitelikleri sırf kategorik oldukları için atmak doğru değildir
  - Hoca, sayısal olmayan sütunları silen öğrenciye one-hot encoding ile kategorik verinin sayıya çevrilebileceğini hatırlattı.
- Aşırı örnekleme yalnız eğitim verisine uygulanmalıdır
  - Hoca, makaledeki veri sızıntısını fark edip doğru kurguyla tekrarlayan ve alt örneklemeyi de deneyen çalışmayı özellikle övdü.
  - SMOTE uygulanan bir çalışmada, SMOTE'lu ve SMOTE'suz sonuçların ayrıca karşılaştırılması gerektiğini sordu.
- Test bölmesinin oranı açıkça söylenmeli ve tutarlı olmalıdır
  - Karışıklık matrisindeki örnek sayısı çok az görününce eğitim/test oranını sordu.
- Eksik değer çok olan bir sütunda "silmek" iki anlama gelebilir
  - Örneği (satırı) silmek yerine özniteliği (sütunu) silmek de bir alternatiftir ve denenmelidir.
- İyi çıkmayan sonuçlar da raporlanmalıdır
  - Hoca, sonuçları kötü diye kendi deneyini koymayan öğrenciye sonuçları göndermesini söyledi. Segmentasyon sonuçlarını iyileştirmek için ön işleme yerine son işleme (post-processing) eklemeyi önerdi.
- Proje bir veri madenciliği yöntemi içermelidir
  - Yalnız veri görselleştirme ve analizle kalan bir çalışma için "dersin amacına çok uymamış" dedi.
- Veri setinin hedef değişkeni ve takip bilgisi net olmalıdır
  - Akciğer kanseri sunumunda veri setinde hastanın hangi yılda kanser olduğuna dair bir etiket olup olmadığını sordu. Böyle bir etiket olmadan model doğrulanamaz.

## Kısa Tekrar Notları

- IDS: imza tabanlı (bilinen saldırılar) ve anomali tabanlı (normal dışı davranış).
- Çok sınıflı çıkış katmanında softmax, ikili sınıflandırmada sigmoid kullanılır.
- Erken durdurma: doğrulama kaybı belirli sayıda epok iyileşmezse eğitim durur.
- Kategorik veri: one-hot encoding ya da label encoding ile sayıya çevrilir. Rastgele atmak bilgi kaybıdır.
- BT pencereleme: Hounsfield birimi aralığını ilgili dokuya göre kırpar, lokalizasyonu kolaylaştırır ama diğer dokularda gürültü yaratabilir.
- MR'da bias field düzeltmesi, aynı dokunun farklı parlaklıkta görünmesini giderir.
- Segmentasyon piksel düzeyinde karar verdiği için piksel manipülasyonu olan ön işlemeden sınıflandırmaya göre daha çok etkilenir.
- SMOTE ve ADASYN: azınlık sınıfı için sentetik örnek üretir. Bunlar yalnız eğitim setine uygulanır, test seti gerçek veriyle kalır.
- Çok dengesiz veride doğruluk yanıltıcıdır. Azınlık sınıfının F1 skoruna bakılmalıdır.
- Tekli imputasyon: mod, medyan, ortalama. Çoklu imputasyon: diğer değişkenlerden regresyonla tahmin.
- LDA konu modellemede konu sayısı tutarlılık ölçütüyle (ör. UMass) seçilir.
- t-SNE yüksek boyutlu veriyi 2-3 boyuta indirir. Perplexity değeri küme yapısını etkiler.
- Normalizasyon mesafe ve gradyan tabanlı modelleri (SVM, NN) etkiler, ağaç tabanlı modelleri (Random Forest) genelde etkilemez.

## Detaylı Açıklamalar

- **Derste geçen ön işleme adımlarının ortak mantığı.** Sunumların neredeyse hepsi aynı zinciri izledi: verinin temizlenmesi (eksik ve hatalı değerler, gürültü/aykırı değer), dönüştürülmesi (ölçekleme, kodlama, ayrıklaştırma), indirgenmesi (örnekleme, PCA, özellik seçimi) ve modelleme. Bu adımlar her veri türünde aynı ada sahip olsa da içerikleri farklıdır. Örneğin medikal görüntüde "gürültü" cihaz ya da hasta hareketi kaynaklıdır, tablo verisinde ise yanlış girilmiş bir değerdir. NBA verisinde 240 olması gereken toplam oyun dakikasının 40 yazılması, bu tür bir hatanın tek tek düzeltilmesine örnektir.
- **Tek boyutlu CNN ile IoT saldırı sınıflandırması.** 64 sayısal özellikli her akış kaydı bir 1B dizi olarak modele girdi. Evrişim katmanlarında filtre sayısı her katmanda ikiye katlandı (32, 64, 128, 256), ardından havuzlama ve dropout geldi. Sınıf bazında sonuçlar (ekrandan, 00:20:00):

| Sınıf | Precision | Recall |
|---|---|---|
| scan_A (agresif tarama) | 0,8254 | 0,7384 |
| scan_sU (UDP tarama) | 0,7700 | 0,7957 |

  Kaba kuvvet saldırıları neredeyse kusursuz ayrıldı, normal trafiğin precision değeri yaklaşık %68, recall değeri yaklaşık %76 kaldı. Referans makaledeki %99 civarı doğruluğun bütün veriyi ve atılan IP/protokol sütunlarını kullanmasından kaynaklanabileceği tartışıldı.
- **BT pencereleme tablosu.** Makalede organlara göre Hounsfield aralıkları "merkez ± genişlik/2" biçiminde verilmişti (ekrandan, 00:55:00):

| Bölge | Organ | Yoğunluk aralığı |
|---|---|---|
| Baş ve boyun | Beyin | $40 \pm 80/2$ |
| Baş ve boyun | Subdural | $75 \pm 430/2$ |
| Baş ve boyun | İnme | $36 \pm 24/2$ |
| Baş ve boyun | Temporal kemik | $600 \pm 280/2$ |
| Baş ve boyun | Yumuşak doku | $375 \pm 40/2$ |
| Göğüs | Akciğer | $-600 \pm 1500/2$ |
| Göğüs | Mediasten | $50 \pm 350/2$ |
| Karın | Yumuşak doku | $50 \pm 400/2$ |
| Karın | Karaciğer | $30 \pm 150/2$ |
| Omurga | Yumuşak doku | $50 \pm 250/2$ |
| Omurga | Kemik | $400 \pm 1800/2$ |

- **Ön işlemenin medikal görevlerdeki etkisi** (ekrandan, 01:00:00):

| Görev | Görüntü | Ölçüt | Ön işlemeli (%) | Ön işlemesiz (%) |
|---|---|---|---|---|
| Sınıflandırma | MR | Doğruluk | 73,30 | 68,74 |
| Sınıflandırma | BT | Doğruluk | 82,28 | 77,72 |
| Segmentasyon | MR | Ortalama mutlak hata | 2,73 | 47,64 |
| Segmentasyon | MR | Dice | 98,64 | 81,74 |
| Segmentasyon | BT | Ortalama mutlak hata | 3,68 | 19,99 |
| Segmentasyon | BT | Dice | 98,25 | 95,25 |

  Ortalama mutlak hatada düşük, Dice skorunda yüksek değer iyidir. Sunan öğrencinin yorumu: ön işleme adımları piksel düzeyinde değişiklik yaptığı için piksel düzeyinde karar veren segmentasyon bundan daha çok etkilenir. Bu yorum makalede yer almıyordu.
- **SMOTE'un zaten dengeli veriye uygulanması.** Yumurtalık tümörü çalışmasında sınıflar 172 ve 177 örnekle neredeyse dengeliydi, yine de SMOTE ile her iki sınıf 284'e çıkarıldı. Test karışıklık matrisinde toplam 70 örnek (34 + 36) vardı. Bu, orijinal 349 örneğin yaklaşık %20'sidir. Yani test seti SMOTE'tan önceki veriden ayrılmıştı. Hoca bu oranı sorgulayınca bu durum ortaya çıktı. Sentetik örneklerin bu kadar çok olduğu durumda başarı ölçütlerinin gerçek veride ne kadar geçerli olacağı belirsizdir.
- **Veri sızıntısı (data leakage).** Kredi kartı çalışmasında makale önce bütün veriye ADASYN uygulayıp sonra eğitim/test bölmesi yapmıştı. Böylece sentetik azınlık örneklerinin "kardeşleri" test setine düşer ve model neredeyse ezberlediği örnekleri test eder. Öğrencinin bu kurguyu tekrarladığı deneyde karışıklık matrisi 56.836 doğru negatif, 28 yanlış pozitif, 0 yanlış negatif ve 22.758 doğru pozitif verdi (ekrandan, 02:25:00). Doğru kurguda (yalnız eğitim setine aşırı örnekleme) LightGBM ve XGBoost'un azınlık sınıfı F1 skoru 85-86'dan 2-3 puan arttı. 5.000 normal örnekle rastgele alt örnekleme ve azınlık sınıfında hafif aşırı örnekleme ile bu değer %93-94'e çıktı.
- **Diyabet çalışmasında model parametreleri ve normalizasyonun etkisi.** SVM için $C = 1$, $\gamma = 0{,}1$. Sinir ağı için 20 girişli, 8 gizli düğümlü ve 2 çıkışlı bir yapı, 200 eğitim döngüsü, momentum 0,01 ve öğrenme oranı 0,9 kullanıldı (ekrandan, 02:05:00). Random Forest'ta Gini indeksi, 150 ağaç ve en fazla 12 derinlik vardı. Normalizasyon SVM ve NN'de başarıyı artırdı (NN'de 0,474'ten 0,60'a), Random Forest'ta değiştirmedi (0,65). Ağaç tabanlı yöntemler tek bir özelliğin eşik değerine göre böldüğü için ölçekten bağımsızdır.
- **Sybil veri bölmesi** (ekrandan, 02:35:00). Eğitim setinde 28.162 LDCT (%68), geliştirme setinde 6.839 (%17) ve test setinde 6.282 (%15) LDCT vardı. Bunların sırasıyla 1.444'ü (%5,1), 337'si (%4,9) ve 299'u (%4,8) pozitifti, yani sonraki 6 yıl içinde akciğer kanseri teşhisi konmuştu. İncelenen makalede kadınlarda 1. yıl başarısı %89, erkeklerde %88,7 idi. 6. yılda kadınlarda %87,8, erkeklerde %78,7'ye düştü.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
