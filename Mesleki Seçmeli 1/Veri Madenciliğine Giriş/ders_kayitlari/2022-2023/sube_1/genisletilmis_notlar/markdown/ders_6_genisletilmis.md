# Ders 6 Genişletilmiş Notu: Sınıflandırma, k-En Yakın Komşu ve Karar Ağaçlarına Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın. Ders hibrit yapıldı (sınıf + Zoom) ve büyük ölçüde İngilizce anlatıldı. Altyazının Türkçe kısımları çoğu yerde anlamsız Whisper tekrarlarından oluşuyor; bu boşluklar slayt karelerinden tamamlandı. Tahtaya yazılan bazı ayrıntılar karelerde okunmadığı için BELİRSİZ olarak işaretlendi.

## İçindekiler

- 1. Sınıflandırma Görevi ve Regresyondan Farkı
- 2. Izgara Örneği: Kanser ve Normal Hücreler
- 3. Sınıflandırmanın İki Aşaması
- 4. Eğitim ve Test Kümelerinin Oluşturulması
- 5. Çapraz Doğrulama
- 6. Sınıflandırma Teknikleri
- 7. k-En Yakın Komşu Algoritması
- 8. Öklid Uzaklığı ve Sayısal Örnek
- 9. k Değerinin Seçimi ve Ağırlıklı Oylama
- 10. Normalizasyon
- 11. Öklid Uzaklığının Sorunları ve Kosinüs Benzerliği
- 12. k-NN Tembel Öğrenicidir
- 13. Karar Ağaçları
- 14. Hunt Algoritması
- 15. En İyi Bölmenin Seçilmesi
- 16. Gini İndeksi
- Örnek Sorular

## 1. Sınıflandırma Görevi ve Regresyondan Farkı

Önceki derste veri ön işleme işlenmişti: veri temizleme, veri dönüştürme, veri indirgeme ve veri bütünleştirme. Ön işlemeden sonra veri modellemeye hazırdır. Problem bir sınıf etiketini bulmaksa, görev sınıflandırmadır (00:08:09).

Dersin başındaki slaytta veri madenciliği teknikleri şöyle sıralanıyordu (ekrandan, 00:10:00):

- Sınıflandırma (classification)
- Regresyon (regression)
- Kümeleme (clustering)
- Birliktelik kuralı keşfi (association rule discovery)
- Anomali tespiti (anomaly detection)

Sonraki slaytta sınıflandırma ile tahmin (prediction) ayrımı yapılıyordu: sınıflandırma kategorik sınıf etiketlerini kestirir ve eğitim kümesi üzerinden bir model kurar; tahmin ise sürekli değerlerin değişimini modeller, eksik ya da kestirilmesi gereken değerleri tahmin eder (ekrandan, 00:10:00). Hoca farkı şöyle özetledi: sınıflandırmada model sayılabilir sayıda etiketten birini seçer; regresyonda çıktı sürekli bir değerdir ve sonsuz sayıda olası seçenek vardır.

Sınıflandırma en yaygın veri madenciliği görevlerinden biridir. Hocanın verdiği örnekler: bir işlemin normal mi sahte mi olduğu, protein şekillerinin sınıflandırılması, bir görüntünün kedi, köpek ya da insan görüntüsü olması, haberlerin finans, hava durumu ya da spor diye kategorilere ayrılması (00:11:18). Bunların hepsinde seçilecek sınıflar sayılabilir sayıdadır.

## 2. Izgara Örneği: Kanser ve Normal Hücreler

Hoca "A Classification task" slaytındaki ızgara üzerinde çizerek anlattı (ekrandan, 00:15:00). İki sınıf olduğunu varsayalım: yıldızlar kanser hücreleri, mavi daireler normal hücrelerdir. Bütün tablo eğitim verisidir; etiketler toplanmış ve örneklerin kutulara farklı dağıldığı görülmüştür.

Yeni bir hasta gelir, hücresi alınır ve bu hücre ızgaranın orta kutusuna düşer. Sınıfı bilinmiyor. Hoca sınıfa sordu; cevap "normal" oldu. Nedeni şudur: o kutuda 7 normal ve 2 kanser hücresi vardır.

- Verilen: kutuda 7 normal, 2 kanser örneği, toplam 9.
- Normal denirse doğru olma olasılığı: $7/9 \approx 0.78$.
- Kanser denirse doğru olma olasılığı: $2/9 \approx 0.22$.
- Sonuç: $7/9 > 2/9$ olduğu için "normal" tahmini daha iyidir.

Ardından hoca hiç eğitim örneği bulunmayan bir kutuyu gösterip burada nasıl karar verileceğini sordu (00:16:17). Model yine de bir tahmin yapar, çünkü modeller doğru olsun ya da olmasın her zaman tahmin üretir. Ancak bu tahmin rastgele seçimdir, zar atmak gibidir; iki sınıfta yaklaşık %50 şans vardır, sınıf sayısı arttıkça şans düşer. Bu yüzden bu bölgeler hataya açık bölgelerdir. Hocanın önerisi: model çok hata yapıyorsa eğitim verisindeki çeşitliliği artırmak için daha fazla eğitim örneği toplanmalıdır (00:18:30).

Sınıflandırmanın tanımı slaytta şöyleydi (ekrandan, 00:20:00):

- Kayıtlardan oluşan bir eğitim kümesi (training set) verilir; her kayıt bir öznitelik (attribute) kümesi içerir ve özniteliklerden biri sınıftır (class).
- Sınıf özniteliği için, diğer özniteliklerin değerlerinin bir fonksiyonu olarak bir model bulunur.
- Amaç: daha önce görülmemiş kayıtlara olabildiğince doğru bir sınıf atamaktır.
- Modelin doğruluğunu belirlemek için bir test kümesi kullanılır. Genelde veri eğitim ve test kümelerine ayrılır; eğitim kümesi modeli kurmak, test kümesi doğrulamak için kullanılır.

## 3. Sınıflandırmanın İki Aşaması

"Classification – Two phases" slaytında iki aşama vardı (ekrandan, 00:25:00):

- **Model eğitimi:** Her satırın hangi sınıfa ait olduğu bilinir; model, satırın neden o sınıfta olduğunu inceleyerek eğitilir. Model kurmak için gereken veri kümesine eğitim kümesi denir. Model matematiksel formüllerle, karar ağaçlarıyla ya da kurallarla belirlenir.
- **Model testi:** Test kümesindeki bilinen gerçek değer, modelin verdiği değerle karşılaştırılır. Modelin tutarlılığı, doğru sınıflanan örneklerin oranıdır. Test kümesi eğitim kümesinden **ayrı olmalıdır**, aksi halde aşırı uyum (overfit) olur.

Hoca anlatırken şunları ekledi. Eğitim aşamasında sınıf etiketi (bağımlı değişken) kullanılır; model diğer özniteliklerden öznitelik ağırlıklarını ya da parametreleri öğrenir. Bu işleme model indüksiyonu (induction), öğrenme ya da veriye uydurma (fitting) denir. Model bir karar ağacı, bir SVM ya da başka bir yöntem olabilir (00:20:35).

Test aşamasında sınıf etiketleri bilinir ama modele gösterilmez. Modele "bu öznitelik kümesi için sınıf nedir?" diye sorulur; model örneğin birinci kayda "no", üçüncüye "yes" der. Tahminlerin iyi olup olmadığını ölçmek için soru işareti konan yerlerin gerçek cevapları kullanılır; doğru tahminlerin toplam kayıt sayısına oranı doğruluğu, yanlışların oranı hata oranını verir (00:22:13). Slayttaki "Illustrating Classification Task" şemasında eğitim kümesinden öğrenme algoritmasıyla model öğrenilir (induction), sonra model test kümesine uygulanır (deduction) (ekrandan, 00:20:00).

**Soru:** Aynı veri hem eğitim hem test için kullanılırsa ne olur? **Cevap:** Bir öğrencinin de söylediği gibi model aynı şeyi ezberler. Model eğitimde sınıfları zaten görmüştür ve ağırlıklarını buna göre ayarlamıştır; aynı veriyle test etmek, cevabı önceden bilinen bir sınavı yapmak gibidir (00:24:49).

> **Hocanın vurgusu:** Test kümesi eğitim kümesinden ayrı tutulmalıdır; aksi halde ölçülen başarı gerçekçi değildir.

## 4. Eğitim ve Test Kümelerinin Oluşturulması

Hoca slayt üzerine bir orijinal veri tablosu çizdi: sütunlar A1, A2, A3 ve sınıf etiketi; sınıf sütununda yes, no, no, yes gibi değerler (ekrandan, 00:30:00). Elimizde tek bir veri kümesi varsa eğitim ve test kümeleri nasıl oluşturulur?

Bir öğrenci veriyi oranla bölmeyi önerdi: %70 eğitim, %30 test. Hoca bunu uygun buldu ve standart bir oran olmadığını, %60-%40, %66-%33, %80-%20 gibi oranların da kullanılabileceğini, seçimin veriye bağlı olduğunu söyledi (00:29:18).

Ardından veriyi sırayla bölmenin sorununu tartıştı: ilk kısmı eğitim, son kısmı test yaparsak ve eğitim kısmında yalnız "yes" sınıfı varsa ne olur? Model hiç "no" görmediği için yalnız "yes" tahmin edebilir. Test kısmında "no" örnekleri varsa hepsi yanlış tahmin edilir; böyle bir model gerçek hayatta işe yaramaz (00:31:42).

**Soru (sohbetten):** Verinin %60'ı "yes" ise eğitim kümesi de %60 "yes" içermeli mi? **Cevap:** Mantıklı, ama bunun nasıl doğrulanacağı sorusu kalır (00:32:19).

Hocanın önerdiği çözüm rastgele seçimdir. N kayıt 1'den N'ye numaralanır. Hoca sınıftan 1 ile 400 arasında bir sayı istedi; öğrenciler 23 ve 55 gibi sayılar söyledi, bu satırlar eğitim kümesine alındı (00:33:24). Sayıyı söyleyen kişi o satırdaki öznitelikleri ve sınıf etiketini bilmez; bu yüzden "yes" ya da "no" seçme olasılığı onun için aynıdır ve belirli bir sınıfa yanlılık azalır.

**Soru:** Rastgele örneklemede de yanlılık olabilir mi? **Cevap:** Evet, hâlâ mümkündür, ama veriyi belli bir orandan sırayla kesmeye göre olma olasılığı çok daha düşüktür. Bu yüzden eğitim ve test kümeleri genelde rastgele örneklemeyle oluşturulur (00:35:21).

## 5. Çapraz Doğrulama

Eğitim ve test verisinin yanlılık içermediğinden emin olmak ve gerçek doğruluğu kestirmek için çapraz doğrulama (cross-validation) kullanılır (00:35:41). Ayrıntısı ileride işlenecektir; bu derste k-katlı çapraz doğrulama (k-fold cross-validation) kısaca anlatıldı. k değeri 3, 5 ya da 10 olabilir.

5-katlı çapraz doğrulamada veri beş parçaya bölünür. İlk turda dört parça (%80) eğitim, kalan bir parça (%20) test olarak kullanılır. Sonraki turda test parçası bir kaydırılır: önce eğitimde olan parça test olur, kalan dördü eğitim olur. Bu işlem her parça bir kez test olana kadar tekrarlanır (00:37:01).

Tahtadaki örnek (ekrandan, 00:40:00):

| Kat | Doğruluk |
|---|---|
| 1 | %90 |
| 2 | %80 |
| 3 | %85 |
| 4 | %70 |
| 5 | %75 |

Hoca şunu sordu: bu modeli gerçek hayatta kullanırsak beklenen doğruluk nedir; %90 mı, %80 mi, %70 mi? Örnekleme yapılsa bile veri her bölgede eşit dağılmayabilir; bir parçada "yes"ler daha fazla olabilir ve model orada daha başarılı görünebilir. Tek bir kata bakmak şanslı (%90) ya da şanssız (%70) bir sonuca dayanmak olur. Beklenen doğruluk, katların ortalamasıdır:

$$\frac{90 + 80 + 85 + 70 + 75}{5} = \frac{400}{5} = 80\%$$

Hoca katlardan birinin %70, birinin %90 çıkabileceğini, bu yüzden beklenen doğruluk ile tek bir ölçüm arasında fark olabileceğini söyledi. Çapraz doğrulama modeller hakkında gerçekçi bir doğruluk beklentisi elde etmek için kullanılır (00:41:10). Bu ortalama tahtada 80 olarak yazıldı (ekrandan, 00:45:00).

## 6. Sınıflandırma Teknikleri

"Classification Techniques" slaytındaki liste (ekrandan, 00:25:00):

- Kural tabanlı yöntemler (rule-based methods)
- Bellek tabanlı akıl yürütme (memory based reasoning)
- Uzaklık/benzerlik tabanlı yöntemler (en yakın komşu)
- Karar ağacı tabanlı yöntemler
- Olasılıksal yöntemler (Naive Bayes ve Bayes inanç ağları)
- Destek vektör makineleri (SVM)
- Yapay sinir ağları
- Topluluk yöntemleri (bagging, boosting): Random Forest; AdaBoost, CatBoost, XGBoost vb.

Hoca kural tabanlı yöntemleri belirli bir kurallar kümesiyle karar vermek olarak açıkladı (00:41:41). Uzaklık tabanlı yöntemler varlıklar arasındaki benzerliği uzaklıkla bulup sınıflandırır. Olasılıksal yöntemler sınıflar üzerinde tahmin yapmak için sonsal (posterior) olasılığı kullanır (00:43:33). Topluluk yöntemlerinde tek bir algoritma değil, birlikte çalışan birden fazla algoritma sınıflandırma yapar; bagging, boosting ve ayrıca stacking bu gruptadır (00:44:12). Bunlar gerçek dünyada kullanılan başlıca sınıflandırma algoritmalarıdır.

## 7. k-En Yakın Komşu Algoritması

Aradan sonra uzaklık tabanlı benzerlikle sınıflandırmaya geçildi (01:00:01). "Classification Using Distance" slaytı (ekrandan, 00:40:00):

- Öğeleri en "yakın" oldukları sınıfa yerleştir.
- Bir öğe ile bir sınıf arasındaki uzaklık belirlenmelidir.
- Sınıflar şunlarla temsil edilebilir: merkez (centroid, merkezi değer), medoid (temsilci nokta), tek tek noktalar.
- Algoritma: KNN.

Temel fikir slaytta şöyle veriliyordu: "Ördek gibi yürüyor ve ördek gibi ses çıkarıyorsa büyük olasılıkla ördektir." (ekrandan, 00:30:00). Etiketli eğitim verisi varken bir test kaydı eğitimdeki örneklerden birine benziyorsa ve komşularının sınıfına bakılırsa, büyük olasılıkla o sınıftandır. Hoca bir Türkçe deyimle de bağladı: "Bana arkadaşını söyle, sana kim olduğunu söyleyeyim." Bir kişinin en yakın çevresi onun sınıfı hakkında en çok ipucu verir (01:09:34).

Yöntem: test kaydından eğitim kümesindeki bütün kayıtlara uzaklık hesaplanır, test kaydına en benzer k kayıt (k komşu) seçilir; bu komşuların çoğunluğu hangi sınıftaysa test kaydı da o sınıfla etiketlenir (01:01:09).

**Soru:** Neden yalnız k komşu kullanıyoruz da bütün eğitim kümesini (n öğe) kullanmıyoruz? **Cevap:** Sohbetten "aşırı uyum" ve "hesaplama maliyeti" cevapları geldi. Hoca hesaplamanın asıl sorun olmadığını söyledi: k en yakın komşuyu bulmak için de bütün uzaklıklar zaten hesaplanmak zorundadır, karar anındaki ek maliyet ihmal edilebilir. Bir öğrenci her eğitim örneğinin kendi başına bir tür olacağını ve bunun yüksek varyansa yol açacağını söyledi; hoca yakın olduğunu belirtti (01:05:04). Asıl açıklama şudur: bütün kümeyi kullanırsak x nerede olursa olsun yalnız toplam artı ve eksi sayısına bakmış oluruz, sonuç her yeni x için aynı çıkar ve hep çoğunluk sınıfı tahmin edilir. Oysa x artıların yanındaysa büyük olasılıkla artı, etrafı eksilerle çevriliyse büyük olasılıkla eksidir. Komşuluk (yerellik) kararı belirler; bu yüzden komşular yakın tutulur ve yalnız en yakın k öğe dikkate alınır (01:08:08).

k sayısına göre 1-en yakın komşu, 2-en yakın komşu, 3-en yakın komşu denir. "Nearest Neighbors" slaytında aynı x için üç durum çizilmişti: 1 komşuda tek komşu eksi, 2 komşuda bir eksi ve bir artı, 3 komşuda iki artı ve bir eksi; altında "k-en yakın komşu, o kayda en yakın uzaklıktaki k veri noktasıdır" yazıyordu (ekrandan, 01:10:00). Sonraki slayt: eğitim kümesi sınıfları içerir, sınıflandırılacak öğenin yakınındaki K öğe incelenir, yeni öğe yakın öğelerin çoğunluğunun sınıfına konur; sınıflandırılacak her kayıt için maliyet $O(q)$'dur, q eğitim kümesinin boyutudur (ekrandan, 01:10:00).

k-NN için gereken üç şey (ekrandan, 01:05:00):

- Kayıt kümesi (etiketli eğitim verisi).
- Kayıtlar arasındaki uzaklığı hesaplamak için bir uzaklık ölçüsü: Öklid, Manhattan ya da kosinüs gibi.
- k değeri: kaç en yakın komşuya bakılacağı.

Bilinmeyen bir kaydı sınıflandırmak için diğer kayıtlara uzaklık hesaplanır, k en yakın komşu belirlenir ve sınıf, komşuların sınıf dağılımına göre (örneğin çoğunluk oyu) verilir.

## 8. Öklid Uzaklığı ve Sayısal Örnek

En sık kullanılan ve en basit ölçü Öklid uzaklığıdır (ekrandan, 01:15:00):

$$d(p,q) = \sqrt{\sum_i (p_i - q_i)^2}$$

Hoca tahtaya kişilerden oluşan bir veri tablosu yazdı (01:13:34). Öznitelikler:

- A1: yaş
- A2: medeni durum (evli değilse 0, evliyse 1)
- A3: eğitim düzeyi, sayıyla kodlanmış (ilkokul 1, ortaokul 2, lise 3, üniversite 4 diye başlayarak)
- A4: maaş
- A5: sınıf

İlk kişi 19 yaşında, evli değil, eğitim kodu 4, maaşı 5000 lira; ikinci kişi 25 yaşında, evli, eğitim kodu 5, maaşı 10000 lira. Böylece kayıtlar vektöre çevrilir:

$$P_1 = (19, 0, 4, 5000), \qquad P_2 = (25, 1, 5, 10000)$$

<!-- BELİRSİZ: Üçüncü kaydın (P3) değerleri altyazıda bozuk ("19-4D²", "100,000"); tahta kamerada küçük göründüğü için karede de okunmuyor. Yaşın 40 olabileceği tahmin edilebiliyor ama doğrulanamadı. -->

İki boyutta $\sqrt{(x_1-x_2)^2 + (y_1-y_2)^2}$ diye yazılan formül, daha fazla boyutta her öznitelik için bir kare terimi eklenerek genişler. $P_1$ ile $P_2$ arasındaki uzaklık:

$$d(P_1,P_2) = \sqrt{(19-25)^2 + (0-1)^2 + (4-5)^2 + (5000-10000)^2}$$

- Ara adım (eklendi): $36 + 1 + 1 + 25\,000\,000 = 25\,000\,038$.
- Sonuç (eklendi): $d(P_1,P_2) \approx 5000.0038$ (python ile kontrol edildi).

Benzer biçimde $d(P_1,P_3)$ ve $d(P_2,P_3)$ hesaplanır, sonra en küçük uzaklıklı kayıtlar seçilir.

Uzaklık ile benzerlik ters ilişkilidir: iki öğe arasındaki uzaklık büyüdükçe benzerlik azalır, uzaklık küçüldükçe benzerlik artar. Bu yüzden en küçük uzaklıklı öğeler en benzer öğelerdir ve komşu olarak onlar seçilir (01:21:06).

Ara sonuçtan da görüldüğü gibi uzaklığın neredeyse tamamı maaş farkından gelir; bu konu 10. bölümde (normalizasyon) ele alındı.

## 9. k Değerinin Seçimi ve Ağırlıklı Oylama

Hoca çoğu eksi, bir bölgesi artı olan bir dağılım çizdi; x noktası artıların ortasındaydı (01:22:07). Sınıf "artı" dedi. Ancak k çok büyük seçilirse komşuluk dairesi çok sayıda eksiyi içine alır ve model x'i yanlışlıkla eksi diye sınıflar; oysa en yakın komşuların hepsi artıdır. "Choosing K value" slaytında da aynı şekil vardı (ekrandan, 01:25:00):

- k çok küçükse aykırı değerlere (outlier) duyarlı olur.
- k çok büyükse komşuluk diğer sınıflardan elemanlar içerir.

k çok küçük olduğunda da sorun vardır: x'in hemen yanındaki tek bir aykırı eksi, x'i eksi yapabilir (01:24:36). Yani k ne çok küçük ne çok büyük olmalıdır.

**Soru:** k nasıl seçilmeli, bütün veri kümeleri için standart bir değer var mı? **Cevap:** Öğrenciler 3, 5, 7 gibi değerler ve "tek sayı" önerdi. Hoca karar verebilmek için k'nin tek seçilmesinin daha iyi olduğunu söyledi: iki artı ve iki eksi olursa seçim zorlaşır, beş komşudan üçü artı ise karar kolaydır (01:26:00). Ancak k'nin tam bir kuralı yoktur; k bir hiperparametredir. Verinin küçük bir kısmı doğrulama (validation) kümesi olarak ayrılır, farklı k değerleri denenir ve en iyi sonucu veren k seçilir (01:26:48).

Ağırlıklı oylama: k büyük seçildiğinde eksilerin sayısı artıların sayısını bastırabilir. Ama sezgimiz, yakın komşuların oylamada daha fazla etkisi olması gerektiğini söyler; yalnız artı ve eksi sayısına bakmak yeterli değildir. Hoca x'e çok yakın bir nokta ile uzak bir eksiyi gösterip aynı etkiye sahip olup olmadıklarını sordu; cevap "hayır" oldu (01:27:47). Uzaklıkların karesi alınarak yakın olanlara daha fazla ağırlık verilebilir; slayttaki ağırlık faktörü (ekrandan, 01:15:00):

$$w = \frac{1}{d^2}$$

Karar anında her komşunun toplam katkısı ağırlığı ile benzerliğinin çarpımıdır. Hoca örnek olarak bir komşunun "artı" ve ağırlığının 0.8, başka bir komşunun "eksi" ve ağırlığının 0.4 olduğunu söyledi (01:29:49); sınıf, ağırlıklı katkıların toplamına göre belirlenir. <!-- BELİRSİZ: hocanın bu örnekteki diğer komşu ağırlıkları ve sonuç altyazıda okunmuyor. -->

## 10. Normalizasyon

Hoca yöntemimizde neyin ters gidebileceğini sordu (01:30:51). Cevap normalizasyondur: yaş 0 ile 140 arasında, maaş 0 ile 1 milyon arasında değişir. Bu değerler olduğu gibi uzaklığa girerse maaş farkı her şeyi belirler. Her şeyi aynı ölçeğe (örneğin 0 ile 1 arasına) getirmek gerekir (01:32:52).

> **Hocanın vurgusu:** Modellemeden önce bütün veri kümelerine normalizasyon uygulanmalıdır. Bu k-NN'e özgü değildir, bütün algoritmalar için geçerlidir. Normalizasyon yapılmazsa bazı öznitelikler veriye baskın gelir ve bu büyük bir sorun olur.

## 11. Öklid Uzaklığının Sorunları ve Kosinüs Benzerliği

"Issues with Euclidean Distance" slaytı (ekrandan, 01:35:00):

- Yüksek boyutlu uzay: boyutluluk laneti (curse of dimensionality).
- Mantığa aykırı sonuçlar üretebilir.

Slayttaki vektörler:

```text
111111111110        100000000000
011111111111   vs   000000000001
d = 1.4142
```

İki çiftin Öklid uzaklığı da $\sqrt{2} \approx 1.4142$'dir (öğrencilerle birlikte bulundu, 01:35:38). Oysa ilk çiftin on biti ortaktır, ikinci çiftin hiç ortak 1'i yoktur. Öklid uzaklığı bu farkı göremez.

Hoca alternatif ölçü olarak vektörler arasındaki açıyı önerdi (01:36:39). $P_1$ ile $P_2$ arasındaki açı $\theta_1$, $P_1$ ile $P_3$ arasındaki açı $\theta_2$ ve $\theta_1 < \theta_2$ ise $P_1$, $P_2$'ye daha benzerdir: açı büyüdükçe benzerlik azalır. Açı 0 ise vektörler aynı yöndedir. Açı 90° ise vektörler ortogonaldir (birbirine dik); hiçbir ortak yanları yoktur, örtüşme yoktur, benzerlik 0'dır (01:40:31).

Kosinüs bu davranışı tam olarak verir: $\cos 0° = 1$, $\cos 90° = 0$. Bu yüzden açının kosinüsü bir benzerlik ölçüsü olarak kullanılabilir (01:41:20). Hesabı da kolaydır: iki vektörün nokta çarpımı, uzunluklarının çarpımına bölünür (01:42:17):

$$\cos(P_1, P_2) = \frac{P_1 \cdot P_2}{\lVert P_1 \rVert \, \lVert P_2 \rVert} = \frac{x_1 x_2 + y_1 y_2 + z_1 z_2}{\sqrt{x_1^2 + y_1^2 + z_1^2}\,\sqrt{x_2^2 + y_2^2 + z_2^2}}$$

Tahtadaki hesap:

- İlk çift: tahtada her birinde altı tane 1 bulunan, beşi ortak konumda olan vektörler kullanıldı. Nokta çarpım 5, uzunluklar $\sqrt{6}$ ve $\sqrt{6}$; $\cos = 5/(\sqrt{6}\cdot\sqrt{6}) = 5/6 \approx 0.83$ (01:44:24). <!-- BELİRSİZ: tahtadaki vektörlerin tam uzunluğu karede okunmuyor; altyazıda "0, 1, 1, 1, 1, 0, sorry, 1" gibi bozuk geçiyor. -->
- İkinci çift: ortak 1 olmadığı için nokta çarpım 0, uzunlukların ikisi de 1; $\cos = 0/1 = 0$ (01:45:40). Hiçbir ortak yanları olmadığı için bu mantıklıdır.

> **Ders sonrası not:** Slayttaki 12 bitlik vektörler için kosinüs benzerliği $10/(\sqrt{11}\cdot\sqrt{11}) = 10/11 \approx 0.91$ olur; $5/6 \approx 0.833$ tahtadaki kısa vektörlere aittir (python ile kontrol edildi). Hoca $5/6$'yı önce "0.85, belki 0.87" diye tahmin etti, sonra 0.83 dendi; doğrusu $0.833$'tür.

## 12. k-NN Tembel Öğrenicidir

**Soru (sohbetten):** k sayısı nasıl hesaplanır? **Cevap:** k veri kümesine göre belirlenir. Veri eğitim, test ve doğrulama olmak üzere üçe bölünür. Model eğitim kümesinde kurulur, farklı k değerleri doğrulama kümesinde denenir: örneğin k = 3 ile %90, k = 5 ile %80, k = 7 ile %60 doğruluk elde edilir; en iyi performansı veren k seçilir. Sonra bu k ile test kümesinde gerçek performans ölçülür (01:48:01). Tahtada eğitim, doğrulama ve test kutuları çizildi (ekrandan, 01:50:00).

Bir öğrenci k-NN'in sorununun en uygun k'yi bulmak için çok sayıda deneme gerekmesi olduğunu söyledi; hoca bunun doğru olduğunu, en uygun k'nin k-NN için bir sorun olduğunu kabul etti (01:50:13).

Hocanın sorduğu diğer sorun: k-NN tahmini ne zaman yapar? Yeni bir kayıt geldiğinde. x için karar vermek üzere k uzaklık seçmek bile x'ten eğitim kümesindeki bütün noktalara uzaklık hesaplamayı gerektirir; ancak bundan sonra k tanesi seçilir (01:51:09). Eğitim kümesi küçükse sorun değildir, ama çok büyük bir eğitim kümesinde her yeni kayıt için bu hesap tekrarlanır. Model yalnız ihtiyaç duyulduğunda çalışır. İleride görülecek diğer algoritmalarda bir model kurulur ve test kümesindeki her öğe yalnız modelle karşılaştırılır, eğitim kümesine geri dönmek gerekmez. Bu fark yüzünden k-NN'e tembel öğrenici (lazy learner) denir (01:53:48).

Slayt (ekrandan, 01:50:00):

- k-NN sınıflandırıcılarına tembel öğreniciler denir.
- Başta karar ağaçları ya da kural tabanlı sistemler gibi belirli bir model oluşturmaları gerekmez.
- Bilinmeyen değerlerin sınıflandırılması görece az maliyetlidir.

> **Ders sonrası not:** Slayttaki son madde hocanın anlatımıyla çelişiyor gibi görünür. Hoca, tahmin anında bütün eğitim kümesine uzaklık hesaplandığı için büyük veride sınıflandırmanın maliyetli olduğunu anlattı. Büyük olasılıkla slayttaki madde model kurma (eğitim) aşamasının ucuz olduğunu anlatmak için yazılmıştır.

**Soru:** Bütün noktalarla karşılaştırma yapmamak için önce k-means gibi bir gruplama kullanılabilir mi? Bir öğrenci en yakın noktaların ortasına bir merkez belirleyip yeni noktanın bu merkeze yakınlığını kontrol etmeyi önerdi. **Cevap:** Hoca bunun iyi bir soru olduğunu söyledi (01:54:38). <!-- BELİRSİZ: hocanın bu soruya verdiği cevabın devamı altyazıda Whisper tekrarına dönüşmüş. -->

> **Ek bilgi (derste anlatılmadı):** Slayttaki "centroid" ve "medoid" kavramları bu fikre bağlanır: her sınıf tek tek noktalar yerine bir merkez ya da temsilci noktayla temsil edilirse, yeni kayıt yalnız bu temsilcilerle karşılaştırılır ve hesap sınıf sayısı kadar azalır. Bunun bedeli, sınıf içindeki yerel yapının kaybolmasıdır.

## 13. Karar Ağaçları

Aradan vazgeçilerek karar ağaçlarına geçildi (01:56:11). Karar ağacı çok kullanışlı bir algoritmadır ve birçok sınıflandırma algoritması arka planda onu kullanır; XGBoost, CatBoost, gradient boosting, AdaBoost gibi bütün boosting algoritmaları karar ağacı mantığına dayanır (01:56:27).

Yapı:

- Kök (root) en üstteki düğümdür ve bir özniteliği temsil eder.
- İç düğümler (internal nodes) de öznitelikleri temsil eder.
- Yaprak düğümler (leaf nodes) en alttadır ve sınıf etiketlerini, yani karar noktalarını temsil eder.

Kökten başlanır ve bir yaprağa ulaşılana kadar karar noktaları izlenir. Aynı veriden birbirinin aynısı olmayan farklı ağaçlar elde edilebilir; çünkü eğitim kümesi rastgele seçilir ve farklı örnekler farklı bir ağaç üretebilir (01:58:34).

### 13.1 Modeli Test Verisine Uygulama

Karar ağacıyla test yapmak çok kolaydır. Slayttaki ağaç (ekrandan, 02:00:00):

```text
Refund
├── Yes → NO
└── No  → MarSt
          ├── Married          → NO
          └── Single, Divorced → TaxInc
                                 ├── < 80K → NO
                                 └── > 80K → YES
```

Test kaydı:

| Refund | Marital Status | Taxable Income | Cheat |
|---|---|---|---|
| No | Married | 80K | ? |

Bu kişinin hile yapıp yapmayacağı bilinmiyor. k-NN'den farklı olarak hiçbir şeyi veri kümesiyle karşılaştırmak gerekmez, test kaydı yalnız modelle karşılaştırılır (02:00:01). Adımlar:

1. Kökteki Refund özniteliğine bakılır; kişi geri ödeme almamış, "No" dalı izlenir.
2. Henüz yaprağa ulaşılmadı, bu bir iç düğüm. MarSt (medeni durum) özniteliğine bakılır; kişi evli, "Married" dalı izlenir.
3. Bir yaprağa ulaşıldı: "NO". Karar verildiği için üçüncü özniteliğe (gelir) bakmaya gerek yoktur.

Sonuç: bu kişi hile yapmaz; örneğin vergisinde ya da kredisinde devleti aldatmaz (02:01:03). Kayıt "No" olarak etiketlenir.

### 13.2 Karar Ağacı Algoritmaları

Karar ağacı için birçok algoritma vardır; çoğu benzerdir, aralarında küçük farklar bulunur (02:02:00): en eskilerden Hunt algoritması, ayrıca CART, ID3, C4.5, SLIQ, SPRINT. Bazıları entropi, bazıları Gini, bazıları sınıflandırma hatası kullanır.

## 14. Hunt Algoritması

Hunt algoritması çok basittir. Tahtadaki örnek (ekrandan, 02:05:00):

- Başta eğitim kümesinde 10 yes ve 10 no vardır. Rastgele bir kişi için yes ya da no desek de hata %50'dir ($10/20$).
- Birinci öznitelik (refund) ile bölünür: bir dalda 9 yes ve 2 no, diğer dalda 1 yes ve 8 no olur.
- Bu dallarda hâlâ karışık sınıflar var; karar verilebilir ama hata kalır. İlk dal ikinci bir öznitelikle (A2) yeniden bölünür: 8 yes ve 0 no ile 1 yes ve 2 no.
- 8 yes ve 0 no olan düğüm homojendir; buraya gelen her şeye kesinlikle "yes" denir, bir daha bölmeye gerek yoktur (02:05:26).
- Karışık kalan düğümler de saf olana kadar bölünür; sonunda her yaprakta bir karar noktası olan tam büyümüş bir ağaç elde edilir (02:06:44).

**Soru:** Sınıflar yalnız yes ya da no mu olmak zorunda? **Cevap:** Hayır. Renkler ya da kedi, köpek, fil, inek gibi hayvanlar gibi birçok değer alabilir; bu örnek basit olduğu için yes/no kullanıldı. Karar ağacı birçok etiketle çalışabilir (02:07:10).

### 14.1 Vergi Verisi Örneği

Slayttaki eğitim verisi (ekrandan, 02:05:00):

| Tid | Refund | Marital Status | Taxable Income | Cheat |
|---|---|---|---|---|
| 1 | Yes | Single | 125K | No |
| 2 | No | Married | 100K | No |
| 3 | No | Single | 70K | No |
| 4 | Yes | Married | 120K | No |
| 5 | No | Divorced | 95K | Yes |
| 6 | No | Married | 60K | No |
| 7 | Yes | Divorced | 220K | No |
| 8 | No | Single | 85K | Yes |
| 9 | No | Married | 75K | No |
| 10 | No | Single | 90K | Yes |

Ağacın adım adım büyümesi (ekrandan, 02:10:00):

1. Başta tek bir yaprak: "Don't Cheat" (çoğunluk sınıfı).
2. Refund ile bölünür. Refund = Yes olan kayıtların (1, 4, 7) hepsi "No" (hile yok); bu dal saftır, bir daha bölünmez (02:08:20). Refund = No olan kayıtlar karışıktır: bazıları No, bazıları Yes.
3. Refund = No dalı Marital Status ile bölünür. Refund = No ve Married olan kayıtların (2, 6, 9) hepsi "No"dur; bölmeye gerek yok (02:09:08). Refund = No ve Single/Divorced olan kayıtlar karışıktır: 3 numara "No", 5 numara "Yes". Saf değil, homojen değil; başka bir öznitelikle bölünmelidir.
4. Kalan kayıtlar Taxable Income ile bölünür: < 80K ise "Don't Cheat" (kayıt 3), ≥ 80K ise "Cheat". Refund = No, Divorced, 95K → Yes; Refund = No, Single, 85K → Yes; son kayıt (90K) da Yes (02:10:22).

Artık ağaç tam büyümüştür, yapılacak başka bir şey yoktur.

> **Ders sonrası not:** Altyazıda gelir eşiği "greater than 80%" diye geçiyor; slayttaki eşik 80K (80 bin) gelirdir.

Hunt algoritması, bir sınıflandırma kutusunun tek bir etiket içerip içermediğine karar vermek için saflık (purity), homojenlik ya da heterojenlik kavramını kullanır. Tek etiket yoksa başka bir öznitelikle böler; tek etiket varsa yapacak bir şey kalmaz ve sonraki düğüme geçer (02:10:55).

Sonraki slayt ağaç indüksiyonunun sorunlarını sıralıyordu (ekrandan, 02:10:00): açgözlü (greedy) strateji, yani kayıtları belirli bir ölçütü en iyileyen bir öznitelik testine göre bölmek; kayıtların nasıl bölüneceğine karar vermek (öznitelik test koşulu nasıl belirlenir, en iyi bölme nasıl belirlenir) ve bölmenin ne zaman durdurulacağına karar vermek.

### 14.2 Öznitelik Türleri ve Bölme Biçimleri

Karar ağacının güzel yanı, kategorik ve sayısal değişkenlerin ikisini de kullanabilmesidir: sıralanabilen kategorik (ordinal), nominal, ayrık ya da sürekli öznitelikler kullanılabilir; ikili (iki yollu) ya da üç yollu bölmeler yapılabilir (02:11:21). Sürekli bir öznitelik aralıklara bölünerek her aralık ayrı bir dala atanabilir ya da tek bir eşikle ikili karar verilebilir.

## 15. En İyi Bölmenin Seçilmesi

"How to determine the Best Split" slaytı (ekrandan, 02:15:00): bölmeden önce 10 kayıt C0 sınıfından, 10 kayıt C1 sınıfından. Üç aday test koşulu var; hoca öznitelik adlarını gizleyip bunlara A, B ve C dedi:

| Aday | Dallar ve sınıf dağılımı (C0, C1) |
|---|---|
| A (Own Car?) | Yes: (6, 4); No: (4, 6) |
| B (Car Type?) | Family: (1, 3); Sports: (8, 0); Luxury: (1, 7) |
| C (Student ID?) | $c_1, \dots, c_{20}$: her dalda tek kayıt, örneğin (1, 0) ya da (0, 1) |

Hoca hangisinin en iyi olduğunu sordu. Bir öğrenci B dedi, bir başkası A'nın daha iyi olabileceğini söyledi (02:14:29).

### 15.1 C Neden İyi Değil?

C her kaydı tek başına bir dala koyar; her yaprakta tek kayıt olduğu için kararlar tamamen nettir: bu artı, bu eksi. Ama 20 kayıt için 20 karar noktası, 20 yaprak vardır ve hiçbir gruplama yoktur (02:19:27). Tahminin iki amacından biri genelleme yapmaktır: örneğin "20 ile 40 yaş arasındaki evli kişiler vergilerini öder" gibi genellenmiş kararlar vermek isteriz. Herkes farklıysa tahmin yapmanın bir anlamı yoktur, dünya hakkında genel bir varsayımda bulunamayız (02:22:02).

Hoca bunu TC kimlik numarasıyla örnekledi: herkesin numarası benzersizdir ve benzersiz bir kimlik verisi tahminde kullanılamaz. Bu yüzden veri ön işlemede hesap numaraları, TC kimlik numaraları ve birincil anahtarlar analizden silinir (02:23:03). Bu örnekte 20 kayıt ve 20 farklı benzersiz değer olduğu için C baştan elenmelidir.

> **Hocanın vurgusu:** Benzersiz öznitelikler (kimlik numarası, hesap numarası, birincil anahtar) tahminde asla kullanılmaz; ön işlemede silinir.

### 15.2 A ile B'nin Karşılaştırılması

Tahminin ikinci amacı doğruluktur. Hoca her dalda doğru tahmin olasılığını hesaplattı (02:24:11):

- Başlangıç: 10/10, rastgele tahminde doğru olma olasılığı %50.
- A için: Yes dalında çoğunluk sınıfı 6/10, No dalında 6/10. Doğru tahmin oranı $(6 + 6)/20 = 60\%$. Başlangıca göre yalnız %10'luk bir iyileşme (02:25:04).
- B için: Family dalında $3/4 = 75\%$, Sports dalında $8/8 = 100\%$, Luxury dalında $7/8 = 87.5\%$. Genel doğru tahmin oranı $(3 + 8 + 7)/20 = 18/20 = 90\%$ (02:25:56).

%50'den %90 civarına büyük bir iyileşme vardır; B en iyi bölmedir.

> **Ders sonrası not:** Altyazıda B için genel oran "%91" diye geçiyor; hesap $18/20 = 0.90$ verir (python ile kontrol edildi). Luxury dalı için altyazıdaki "7,8% ile 0, %90" ifadesi bozuk; doğrusu $7/8 = 87.5\%$'tir.

Slaytın sağındaki sonraki slayt: açgözlü yaklaşımda homojen sınıf dağılımlı düğümler tercih edilir ve düğüm safsızlığını (impurity) ölçmek gerekir; (C0: 5, C1: 5) homojen değildir, safsızlığı yüksektir; (C0: 9, C1: 1) homojendir, safsızlığı düşüktür (ekrandan, 02:15:00). Yaygın safsızlık ölçüleri Gini, entropi ve sınıflandırma hatasıdır (02:28:01).

## 16. Gini İndeksi

Dersin son bölümünde Gini indeksi anlatıldı (02:28:04). Hangi özniteliğin önce kullanılacağına karar vermek için başta Gini hesaplanır. Gini, düğümün iç homojenliğini (saflığını) ölçen matematiksel bir ifadedir (ekrandan, 02:30:00):

$$GINI(t) = 1 - \sum_j [p(j \mid t)]^2$$

Burada $p(j \mid t)$, t düğümünde j sınıfının göreli sıklığıdır.

- En büyük değer $1 - 1/n_c$'dir: kayıtlar bütün sınıflara eşit dağılmışsa; en az ilginç bilgi.
- En küçük değer $0.0$'dır: bütün kayıtlar tek sınıftaysa; en ilginç bilgi.

Tahtada çözülen örnekler:

**Örnek 1:** 0 yes, 6 no.

- $p(\text{yes}) = 0/6 = 0$, $p(\text{no}) = 6/6 = 1$.
- $GINI = 1 - (0^2 + 1^2) = 1 - 1 = 0$ (02:29:42).

**Örnek 2:** 3 yes, 3 no.

- $p(\text{yes}) = 3/6 = 1/2$, $p(\text{no}) = 3/6 = 1/2$.
- $GINI = 1 - \left[(1/2)^2 + (1/2)^2\right] = 1 - (1/4 + 1/4) = 1 - 1/2 = 0.5$ (02:30:46).

Slayttaki dört düğümün değerleri (ekrandan, 02:30:00; python ile kontrol edildi):

| C1 | C2 | Gini |
|---|---|---|
| 0 | 6 | 0.000 |
| 1 | 5 | 0.278 |
| 2 | 4 | 0.444 |
| 3 | 3 | 0.500 |

Örneğin (1, 5) için $1 - (1/6)^2 - (5/6)^2 = 0.278$, (2, 4) için $1 - (2/6)^2 - (4/6)^2 = 0.444$.

Hoca Gini'nin 0 ile 0.5 arasında bir değer olduğunu söyledi: 0, düğüm tamamen homojen olduğunda, yani her şey yes ya da her şey no olduğunda çıkar (02:31:23).

> **Ders sonrası not:** "0 ile 0.5 arası" iki sınıflı durum için geçerlidir. Genel olarak üst sınır $1 - 1/n_c$'dir; örneğin üç sınıfta $1 - 1/3 \approx 0.667$ olur. Slayttaki formül de bunu gösteriyor.

Konuya bir sonraki derste devam edileceği söylendi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00; derste sözlü, 00:14:04): Izgaranın bir hücresinde 7 normal ve 2 kanser hücresi var. Bu hücreye düşen yeni bir örnek hangi sınıfa atanmalıdır?

> **Çözüm:** Normal. Doğru olma olasılığı normal için $7/9 \approx 0.78$, kanser için $2/9 \approx 0.22$'dir.

**Soru 2** (derste sözlü, 00:28:10): Elimizde tek bir veri kümesi var. Eğitim ve test kümelerini nasıl oluşturmalıyız? Veriyi sırayla bölmenin sakıncası nedir?

> **Çözüm:** Veri bir oranla (örneğin %70 eğitim, %30 test) ve rastgele örneklemeyle bölünür. Sırayla bölmede bir sınıf eğitim kısmında hiç bulunmayabilir; model o sınıfı hiç tahmin edemez ve test hatası çok yükselir.

**Soru 3** (ekrandan, 00:40:00): 5-katlı çapraz doğrulamada katların doğrulukları %90, %80, %85, %70 ve %75 çıktı. Modelin gerçek hayatta beklenen doğruluğu nedir?

> **Çözüm:** Ortalama: $(90+80+85+70+75)/5 = 80\%$.

**Soru 4** (derste sözlü, 01:02:15): k-NN'de neden bütün eğitim kümesi değil de yalnız k komşu kullanılır?

> **Çözüm:** Bütün küme kullanılırsa yerellik kaybolur; x nerede olursa olsun sonuç toplam çoğunluk sınıfı olur. Karar, x'in yakın çevresine göre verilmelidir.

**Soru 5** (derste sözlü, 01:24:54): k nasıl seçilmelidir?

> **Çözüm:** Çok küçük k aykırı değerlere duyarlıdır, çok büyük k diğer sınıfları içine alır. Eşitlik olmasın diye tek sayı tercih edilir. k bir hiperparametredir; doğrulama kümesinde farklı değerler denenip en iyisi seçilir, başarı test kümesinde ölçülür.

**Soru 6** (ekrandan, 01:35:00): `111111111110` ile `011111111111` ve `100000000000` ile `000000000001` çiftlerinin Öklid uzaklıklarını hesaplayın. Sonuç neden mantığa aykırıdır?

> **Çözüm:** İki çiftte de yalnız iki bit farklıdır: $d = \sqrt{1 + 1} = \sqrt{2} \approx 1.4142$. İlk çift neredeyse aynıyken ikinci çiftin hiç ortak 1'i yoktur, ama Öklid uzaklığı ikisini aynı gösterir.

**Soru 7** (derste sözlü, 01:43:30): Aynı vektör çiftleri için kosinüs benzerliğini hesaplayın.

> **Çözüm:** Tahtadaki kısa vektörlerle ilk çift için $5/6 \approx 0.83$, ikinci çift için $0$ bulundu. Slayttaki 12 bitlik vektörlerde ilk çift için sonuç $10/11 \approx 0.91$, ikinci çift için yine $0$'dır (python ile kontrol edildi).

**Soru 8** (ekrandan, 02:00:00): Refund = No, Marital Status = Married, Taxable Income = 80K olan kayıt, slayttaki karar ağacına göre hangi sınıfa atanır?

> **Çözüm:** Refund → No, MarSt → Married → yaprak "NO". Kişi hile yapmaz; gelire bakmaya gerek kalmaz.

**Soru 9** (ekrandan, 02:15:00): Bölmeden önce 10 C0 ve 10 C1 kaydı var. Own Car (6/4, 4/6), Car Type (1/3, 8/0, 1/7) ve Student ID (20 dal, her dalda tek kayıt) adaylarından hangisi en iyi test koşuludur?

> **Çözüm:** Student ID benzersiz bir öznitelik olduğu için genelleme sağlamaz ve elenir. Doğru tahmin oranı Own Car için $12/20 = 60\%$, Car Type için $18/20 = 90\%$'dır; en iyi bölme Car Type'tır.

**Soru 10** (ekrandan, 02:30:00): (0 yes, 6 no) ve (3 yes, 3 no) düğümlerinin Gini indeksini hesaplayın.

> **Çözüm:** $1 - (0^2 + 1^2) = 0$; $1 - (0.5^2 + 0.5^2) = 0.5$.

## Dersin Toparlaması

Bu derste sınıflandırma görevi tanımlandı: etiketli eğitim verisinden öğrenilen bir modelle görülmemiş kayıtların sınıfı tahmin edilir ve modelin başarısı, eğitimden ayrı tutulan bir test kümesiyle ölçülür. Eğitim ve test kümelerinin rastgele örneklemeyle oluşturulması ve k-katlı çapraz doğrulamanın ortalamasıyla gerçekçi bir başarı beklentisi elde edilmesi vurgulandı. Ardından ilk sınıflandırma algoritması olarak k-en yakın komşu işlendi: uzaklık ölçüsü (Öklid ve kosinüs), k seçimi, uzaklık ağırlıklı oylama, normalizasyonun zorunluluğu ve k-NN'in tembel öğrenici olması.

Dersin son bölümünde karar ağaçlarına giriş yapıldı: ağacın yapısı, modelin test kaydına uygulanması, Hunt algoritmasıyla ağacın saflığa göre büyütülmesi, en iyi bölmenin hem saflık hem genellenebilirlik açısından seçilmesi ve safsızlık ölçüsü olarak Gini indeksi. Karar ağaçları ve safsızlık ölçüleri konusuna sonraki derste devam edilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
