# Ders 12 Çalışma Özeti

## Genel Konular

- Bu ders öğrenci proje sunumlarının ilk oturumudur. Her öğrenci bir makaleyi tanıttı, çoğu da makaledeki yöntemi kendi kurduğu küçük bir uygulamayla denedi. Toplam on sunum yapıldı; hoca her sunumdan sonra yöntem ve değerlendirme üzerine sorular sordu.
- Genetik algoritma ve SVM ile saldırı tespiti için öznitelik seçimi (KDD Cup 1999)
  - Saldırı tespit sistemleri (IDS) paket başlıklarındaki alanlara bakar; imza tabanlı (signature-based) sistemler bilinen saldırılara benzerliği arar, yeni saldırılara açıktır.
  - KDD 1999 verisinde 41 öznitelik ve 23 sınıf vardır; örneklerin çoğu normal, neptune ve smurf sınıflarındadır.
  - Her birey 41 genlik ikili bir maskedir: 1 olan öznitelik seçilir, 0 olan atılır. Popülasyon 50 birey, 200 jenerasyon; her bireyin seçtiği özniteliklerle SVM eğitilir (verinin %70'i eğitim, %30'u test), test başarısı fitness değeridir.
  - Başarılı bireylerin ebeveyn seçilme olasılığı daha yüksektir; çaprazlama 25 kez yapılarak 50 yeni birey üretilir; küçük olasılıklı mutasyon (bir bitin değişmesi) popülasyonun tek tipleşmesini önler.
  - Fitness yalnız F-skor olunca algoritma giderek bütün öznitelikleri seçti; bu yüzden fitness "F-skor / seçilen öznitelik sayısı" yapıldı (ekrandan, 00:20:00). Sonuçta 7 öznitelik seçildi, başarı %93,01 (ekrandan, 00:20:00); makalede 10 öznitelikle yaklaşık %97 sonuç verilmişti.
- Eğim stabilitesi tahmininde kolektif (topluluk, ensemble) öğrenme
  - Kolektif öğrenme temel öğrenicileri birleştirir; nihai doğruluk için tekil öğrenicilerin çeşitliliği belirleyicidir.
  - Paralel kolektif öğrenme heterojen (farklı algoritmalar) ya da homojen (aynı algoritma, farklı veri ve öznitelik alt kümeleri) olabilir; sıralı kolektif öğrenmede her yeni model öncekilerin yanlış sınıflandırdığı örneklere ağırlık verir, ama paralelleştirilemez.
  - Veri: 153 vaka, 5 öznitelik (birim hacim ağırlığı, yükseklik, eğim açısı, kohezyon, iç sürtünme açısı), ikili sınıf (stabil / stabil değil). Yükseklik 3 ile 511 arasında değiştiği için standartlaştırma yapıldı; en yüksek korelasyon 0,57 olduğu için öznitelik elenmedi.
  - Katmanlı (stratified) eğitim-test ayrımı; eğitim kümesinde 10 katlı çapraz doğrulamayla grid search, ölçüt F1. En iyi model XGBoost; kolektif yöntemler ortalamada F skorunu %2,17, doğruluğu %1,67 artırdı (ekrandan, 00:35:00).
- Düşük frekanslı kullanıcılar için sahtekârlık (fraud) tespiti
  - Makalede bireysel ve grup kullanıcı davranışı kümeleme ile çıkarılıp Naive Bayes sınıflandırmasıyla birleştirilir (NM modeli); veri üç aylık banka işlemidir, iki ay eğitim bir ay test olacak biçimde döndürülür.
  - Kendi uygulamada Kaggle'daki kredi kartı verisi (V1–V28 vektörleştirilmiş öznitelikler, amount, time) Naive Bayes, karar ağacı ve lojistik regresyonla denendi (ekrandan, 00:55:00); undersampling, oversampling ve SMOTE kullanıldı; en iyisi oversampling/SMOTE ile karar ağacı oldu.
  - Dengesiz veride doğruluk anlamsızdır; ölçülmesi gereken, aranan (fraud) sınıfın recall değeridir.
- Aykırı değer (outlier) tespiti yöntemlerinin karşılaştırılması ve autoencoder
  - 2018 tarihli bir derleme makalesi: 15 açık ve 3 özel veri kümesi, 14 yöntem. Aykırı değer, azınlık sınıfa ait gerçek sinyaldir; gürültü ise gerçek sinyal taşımayan veridir.
  - Yöntem grupları (ekrandan, 01:05:00): olasılıksal (GMM, DPMM, KDE/RKDE), uzaklık tabanlı (Mahalanobis), komşuluk tabanlı (LOF, ABOD, SOD), bilgi kuramı (KL ıraksaması), sinir ağları (SOM), alan tabanlı (tek sınıflı SVM), yalıtım (Isolation Forest).
  - Makalenin sonucu: en iyi yöntem Isolation Forest; DPMM bileşen sayısı istemediği için GMM'den iyi; LOF, ABOD, SOM ve KL zayıf; tek sınıflı SVM büyük verilerde başarısız.
  - Kendi uygulama: Abalone verisi, ring değeri 3 ve 21 olan örnekler aykırı sınıf; cinsiyet one-hot, sayısallar min-max; autoencoder 10–5–2–5–10, MSE kaybı, Adam; yalnız normal örneklerle eğitildi, yeniden oluşturma hatası eşiği aşan örnek aykırı sayıldı.
  - Sonuç (ekrandan, 01:20:00): autoencoder aykırı sınıf recall 0,86 ama precision 0,14 (F1 0,24); Isolation Forest recall 0,52, precision 0,36 (F1 0,42).
- Asenkronluk tabanlı PCA (APCA) ve dinamik zaman bükmesi (DTW)
  - PCA adımları: ortalamayı çıkar, kovaryans matrisini kur, özdeğer/özvektörleri sırala, kümülatif enerjisi eşiği geçen ilk $k$ özvektörü seç, veriyi yeni eksenlere izdüşür.
  - Klasik PCA eş zamanlı çalışır; aynı biçim farklı zamanlarda görülürse ilişkisiz ya da negatif ilişkili sanılabilir. APCA iki seriyi önce DTW ile hizalar.
  - DTW, dinamik programlamaya benzer bir maliyet matrisi kurar, sonra geriye izleme (backtracking) ile en kısa hizalama yolunu bulur (ekrandan, 01:40:00).
  - Uygulama: altın ons fiyatı, 2010–2011 (251 iş günü) ve 2019–2020 (263 iş günü); hizalanmış dizi 400'ü aştı; korelasyon 0,92; tek bileşenli PCA 2010–2011 serisini seçti.
- Kişiselleştirilmiş öğrenme sistemlerinde kümeleme (eğitsel veri madenciliği)
  - Bileşenler: öğrenci profili, kümeleme, öneriler (öğretmene ve öğrenciye), veri tabanı, sunum katmanı.
  - Önerilen yöntem CFSFDP (Clustering by Fast Search and Finding of Density Peaks): her nokta için yerel yoğunluk $\rho_i$ ve daha yoğun bir noktaya olan en kısa uzaklık $\delta_i$ hesaplanır; $\rho$ ve $\delta$ değeri yüksek noktalar küme merkezi, $\rho$ düşük $\delta$ yüksek noktalar aykırıdır. Küme sayısı önceden verilmez (ekrandan, 01:55:00).
  - Karşılaştırma (ekrandan, 02:00:00): K-means ve K-medoids için $k=4$, 50 iterasyon; DBSCAN eps 0,5, minimum komşu 10; hiyerarşik kümeleme $k=4$; 600 öğrenciden oluşan sentetik veri.
  - Kendi uygulama: 5820 satırlık, 28 soruluk öğrenci ders değerlendirme verisi; PCA ve SVD ile boyut indirgeme, dirsek (elbow) yöntemi ve dendrogramla $k=3$; DBSCAN bu veride iyi sonuç vermedi.
- RNN ile saldırı tespiti (RNN-IDS, NSL-KDD)
  - NSL-KDD (2009), KDD 1999'daki tekrarlanan kayıtlar temizlenerek oluşturuldu; KDDTrain+, KDDTest+ ve KDDTest-21 alt kümeleri vardır; sınıflar normal, DoS, Probe, R2L, U2R (ekrandan, 02:15:00).
  - protocol_type, service ve flag sembolik olduğu için sayısallaştırıldı, sonra 0–1 normalizasyonu yapıldı; ikili ve beş sınıflı iki model eğitildi.
  - Kendi denemede random forest RNN'e yakın doğruluk verdi (ekrandan, 02:20:00) ama yanlış pozitif sayısı daha yüksekti (675'e karşı 298).
- Yapısal denge teorisine dayalı e-ticaret önerisi (SBT-Rec)
  - Ortak puanı az olan kullanıcılarda klasik işbirlikçi filtreleme zorlanır. Çözüm "düşmanımın düşmanı dostumdur" ilkesiyle dolaylı dost kullanıcı ve dolaylı benzer ürün kümeleri kurmaktır.
  - Benzerlik ölçüsü düzeltilmiş kosinüs benzerliği; düşman eşiği $P$, dost eşiği $Q$ (ekrandan, 02:30:00); kullanıcı tabanlı ve ürün tabanlı adaylar $\alpha$, $\beta$ ağırlıklarıyla birleştirilir.
  - MovieLens verisinde MAE ölçüsüyle SBT-Rec diğer yöntemlerden daha düşük hata verdi (ekrandan, 02:35:00); karşılığında çalışma süresi daha uzundur.
- Sahne tanıma ve transfer öğrenme
  - Erken yöntemler: renk histogramı, LBP, SIFT, görsel kelime torbası (bag of visual words); makalede manifold düzenlemeli (manifold regularized) derin mimari önerilir (ekrandan, 02:45:00).
  - Kendi uygulama: SUN397'den 10 kategori; ImageNet ağırlıklı MobileNetV2, InceptionV3, NASNetLarge ve EfficientNetB7 üzerine global ortalama havuzlama, dropout ve 10 çıkışlı dense katman; iki etaplı eğitim (önce gövde dondurulur, sonra son katmanlar açılır).
- Cep telefonu baz istasyonu verisiyle (CDR) trafik bölgesi ayrımı
  - CDR (Call Detail Record): her arama ve SMS için operatörün tuttuğu kayıt; gerçek zamanlı ve çok geniş kapsamlıdır.
  - Her hücre alanı için 101 öznitelikli vektör (ekrandan, 03:15:00): saatlik anlık hacim (24), saatlik giriş (23), saatlik çıkış (23), saatlik net akış (23) ve bunların tepe/dip değerleri (8). K-means ($K=3$, Öklid) ile çalışma, yerleşim ve yol bölgeleri etiketlenir.
  - İkinci aşamada konum, kategori ve zirve saat farkı öznitelikleriyle K-means; Pekin'deki güzergah 73 trafik bölgesine ayrıldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Pozitif sınıf, aranan sınıftır
  - Fraud ya da saldırı tespitinde pozitif sınıf fraud/saldırıdır. Karışıklık matrisinde true positive bu sınıfın doğru bulunan örnekleridir, çoğunluk sınıfının değil.
- Dengesiz veride doğruluk yerine aranan sınıfın recall'u, ama yanlış pozitifle birlikte
  - Fraud sunumunda hoca fraud sınıfı için recall değerinin ayrıca verilmesini istedi.
  - Autoencoder sonucunda recall yükselse de 153 normal örneğin aykırı sayıldığını hatırlattı; recall ile precision'ı birlikte düşünmek, F1'e bakmak gerekir; hangisinin öne çıkacağı probleme bağlıdır.
- Karşılaştırılabilirlik
  - Eğitim, doğrulama ve test ayrımı ve oranları belirtilmezse sonuçlar karşılaştırılamaz. Verinin farklı bir alt kümesiyle çalışmak da birebir karşılaştırmayı bozar.
  - Hiperparametre ayarı (grid search) eğitim kümesi içinden ayrılan doğrulama kümeleriyle yapılmalı, test kümesine dokunulmamalıdır.
- Uygulama yapmanın değeri
  - Makalede eksik bilgi (öznitelikler, veri kaynağı) varsa yazara e-posta atılabilir. Makaleyi yalnız anlatmak yerine yöntemi kendi verisinde denemek sunumu güçlendirir.

## Kısa Tekrar Notları

- GA ile öznitelik seçimi: birey = ikili maske, fitness = sınıflandırıcı başarısı; fitness'a öznitelik sayısı cezası eklenmezse GA bütün öznitelikleri seçmeye yönelir.
- Ensemble başarısı çeşitliliğe bağlıdır: aynı örneklerde yanılan modelleri birleştirmek bir şey kazandırmaz.
- Paralel (heterojen ya da homojen) ve sıralı (XGBoost gibi) kolektif öğrenme; sıralı olan paralelleştirilemez.
- Dengesiz veride ölçü: aranan sınıfın recall, precision ve F1 değeri, ROC/PR eğrisi altındaki alan.
- Isolation Forest, autoencoder (yeniden oluşturma hatası), tek sınıflı SVM, LOF ve GMM aykırı değer tespitinde kullanılır.
- DTW iki seriyi farklı hızlarda hizalar; bir eleman karşı serideki birden fazla elemanla eşleşebilir, bu yüzden hizalanmış dizi uzar.
- CFSFDP: $\rho$ (yerel yoğunluk) ve $\delta$ (daha yoğun noktaya uzaklık) ikisi de büyükse merkez, $\rho$ küçük $\delta$ büyükse aykırı.
- NSL-KDD, KDD 1999'un tekrarları temizlenmiş sürümüdür.
- Yapısal denge: dostumun dostu dostum, dostumun düşmanı düşmanım, düşmanımın düşmanı dostum.
- Transfer öğrenmede önce gövde dondurulup yeni katmanlar eğitilir, sonra son katmanlar açılarak ince ayar yapılır; doğrulama başarısı artmıyorsa ikinci etap aşırı öğrenmeye yol açar.
- CDR'den saatlik giriş/çıkış öznitelikleri ile bölgeler çalışma, yerleşim ve yol olarak kümelenebilir.

## Detaylı Açıklamalar

- **Genetik algoritmayla öznitelik seçimi.** 41 öznitelikli KDD 1999 verisinde her birey 41 bitlik bir maskedir. İlk popülasyon rastgele 0/1 dizilerinden oluşur. Her birey için yalnız 1 olan öznitelikler alınır, SVM eğitilir ve test başarısı bireyin fitness değeri olur. Bireyler başarıya göre sıralanır, başarılı olanların ebeveyn seçilme olasılığı daha yüksektir; çaprazlama iki yeni birey üretir ve 25 çiftle 50 kişilik yeni nesil kurulur. Mutasyon olmazsa bir süre sonra bütün bireyler aynılaşır. Sunumda fitness yalnız F-skor iken GA'nın 20'den 30'a, sonra 40'a çıkan öznitelik seçtiği görüldü. F-skor seçilen öznitelik sayısına bölününce 7 öznitelik seçildi: num_failed_logins, num_file_creations, num_access_files, num_outbound_cmds, dst_host_same_src_port_rate, dst_host_srv_diff_host_rate, dst_host_serror_rate (ekrandan, 00:20:00). Başarı %93,01'e indi, ama daha az öznitelik büyük veride eğitimi hızlandırır. Hoca maskedeki 1 sayısını sabit tutmayı sordu: tek noktalı çaprazlamada sabit sayıda 1 taşıyan iki ebeveynden farklı sayıda 1 taşıyan çocuk çıkabildiği için bu kısıt doğrudan korunamaz.
- **Kolektif öğrenmede çeşitlilik.** Sunumdaki örnekte her biri %75 başarılı üç sınıflandırıcı farklı örneklerde yanılıyorsa çoğunluk oylaması %100 doğruluk verir; aynı örneklerde yanılıyorlarsa sonuç %75'te kalır. Homojen paralel öğrenmede aynı algoritma verinin ve özniteliklerin farklı alt kümelerinde eğitilir. XGBoost sıralı bir yöntemdir: temel öğrenici karar ağacıdır, her turda önceki ağacın yanlış sınıflandırdığı örneklerin ağırlığı artırılır. Değerlendirmede veri önce katmanlı olarak eğitim ve teste ayrıldı; grid search eğitim kümesi içinde 10 katlı çapraz doğrulamayla F1'e göre yapıldı; test kümesi yalnız sonda kullanıldı.
- **Dengesiz sınıflar ve karışıklık matrisi.** Fraud verisinde örneklerin büyük çoğunluğu normaldir; bütün örneklere "normal" diyen model bile çok yüksek doğruluk alır. Bu yüzden aranan sınıfın (1 = fraud) recall'u, precision'ı ve F1'i raporlanır. Hoca karışıklık matrisinde pozitifin aranan sınıf olduğunu, true positive hücresinin de fraud sınıfının doğru bulunan örnekleri olduğunu vurguladı. Örnekleme yöntemleri (undersampling, oversampling, SMOTE) dengesizliği azaltır.
- **Autoencoder ile aykırı değer tespiti.** Autoencoder girdiyi bir darboğaz (bottleneck) katmanına sıkıştırır, sonra kod çözücüyle girdiyi yeniden üretmeye çalışır ($x \approx x'$) (ekrandan, 01:15:00). Yalnız normal örneklerle eğitilen model normal örnekleri düşük, aykırı örnekleri yüksek hatayla yeniden üretir. Hatalar log ölçekte çizilip bir eşik seçilir; eşiği aşan örnek aykırıdır. Abalone sonuçları (ekrandan, 01:20:00):

  | Model | Aykırı precision | Aykırı recall | Aykırı F1 | Doğruluk | Karışıklık matrisi [[TN, FP], [FN, TP]] |
  |---|---|---|---|---|---|
  | Autoencoder | 0,14 | 0,86 | 0,24 | 0,82 | [[683, 153], [4, 25]] |
  | Isolation Forest | 0,36 | 0,52 | 0,42 | 0,95 | [[802, 27], [14, 15]] |

  Değerler karışıklık matrislerinden python ile yeniden hesaplandı ve tabloyla uyuştu. Autoencoder daha çok aykırı örnek yakalar, ama bunun bedeli 153 yanlış pozitiftir.
- **DTW örneği.** $X = [1, 2, 4, 3, 5, 3, 2, 3, 2, 5]$ ve $Y = [1, 1, 2, 4, 3, 5, 3, 2, 3, 2]$ için hücre değeri $D(i,j) = |x_i - y_j| + \min(D(i-1,j), D(i,j-1), D(i-1,j-1))$ ile Manhattan uzaklığıyla doldurulur (ekrandan, 01:40:00). Toplam DTW uzaklığı 3'tür. Yol $X$'in ilk elemanını $Y$'nin ilk iki elemanıyla eşler, sonra çapraz ilerler ve sonda $X$'in son elemanı (5) $Y$'nin son elemanıyla (2) eşlenir; bu son eşleme 3 birim maliyet getirir. Matris ve sonuç python ile doğrulandı.
- **CFSFDP.** Her $i$ noktası için yerel yoğunluk $\rho_i$, kesme uzaklığı $d_c$'den yakın komşu sayısıdır. $\delta_i$, kendisinden daha yoğun bir noktaya olan en kısa uzaklıktır. Karar grafiğinde ($\rho$–$\delta$) sağ üstte kalan noktalar küme merkezi seçilir, diğer noktalar kendisinden yoğun en yakın noktanın kümesine atanır. Sunumdaki örnekte 1 ve 10 numaralı noktalar merkez, 26, 27 ve 28 numaralı noktalar aykırıydı.
- **Yapısal denge ile öneri.** 1958'de bir psikoloğun ortaya attığı yapısal denge kuramında üçlü ilişkilerin dört dengeli durumu kullanılır. Hedef kullanıcının düşmanları (benzerliği $P$'nin altında olanlar), sonra düşmanlarının dostları (yine düşman) bulunur; düşmanların düşmanları olası dost kümesine girer ve onların yüksek puan verdiği ürünler aday olur. Aynı mantık hedef kullanıcının sevdiği ürünlere uygulanarak olası benzer ürünler bulunur. İki aday kümesi $\alpha = \beta = 0{,}5$ ile birleştirilip sıralanır.
- **CDR ile bölge etiketleme.** Saatlik giriş, bir önceki saatte bölgede olmayıp bu saatte bölgede görülen kullanıcı sayısıdır; çıkış bunun tersidir; net akış giriş ile çıkışın farkıdır. Çalışma bölgelerinde sabah giriş, akşam çıkış artar; yerleşim bölgelerinde tersi görülür. Bu desen K-means'in üç kategoriyi ayırabildiğini gösterir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
