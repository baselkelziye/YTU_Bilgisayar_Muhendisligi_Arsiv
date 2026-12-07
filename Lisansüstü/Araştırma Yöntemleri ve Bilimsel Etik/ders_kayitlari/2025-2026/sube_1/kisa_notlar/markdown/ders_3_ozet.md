# Ders 3 Çalışma Özeti

## Genel Konular

- Dersin biçimi: öğrenci grupları tarafından araştırma projesi önerisi sunumları
  - Bu oturumda iki öğrenci grubu, TÜBİTAK 1001 başvuru biçiminde hazırladıkları araştırma projesi önerilerini sundu. Her sunumun ardından hoca, önerinin temel bileşenlerini (konu, amaç, literatür, yöntem, riskler, yaygın etki) sorularla sınadı.
  - Ekranda öğrencilerin hazırladığı slaytlar paylaşıldı (ekrandan, 00:05:00 ve sonrası).
- Birinci öneri: makine öğrenmesiyle e-postalardaki kötü amaçlı URL'lerin tespiti
  - Problem: oltalama (phishing) saldırıları, kullanıcıyı gerçek siteye çok benzeyen bir sayfaya yönlendiren bir bağlantı üzerinden yürür. Saldırının kritik noktası bu URL olduğu için URL'nin yapısal ve metinsel özelliklerinden zararlı olanların ayırt edilmesi hedefleniyor.
  - Araştırma sorusu: Makine öğrenmesi yöntemleri e-posta içindeki kötü amaçlı URL bağlantılarını yüksek doğrulukla tespit edebilir mi?
  - Hipotez: E-postadan elde edilen yapısal ve metinsel özniteliklerin optimize edilmiş sınıflandırma modelleriyle analiz edilmesi, kötü amaçlı URL'lerin yüksek doğrulukla tespitini sağlar.
  - Beklenen avantajlar: geleneksel imza tabanlı yöntemlerden daha yüksek başarı, yanlış pozitiflerin azaltılması, proaktif, ölçeklenebilir ve düşük maliyetli bir savunma.
  - Literatürdeki sınırlamalar ve önerinin cevabı (ekrandan, 00:10:00):
    - İmza ve liste tabanlı yöntemler sıfırıncı gün (zero-day) saldırılarını yakalayamaz ve küçük URL değişimlerine duyarlıdır; öneri makine öğrenmesi tabanlı proaktif tespit.
    - Sınırlı veri seti ve yetersiz öznitelik temsili; öneri genişletilmiş veri ve derinlemesine öznitelik mühendisliği.
    - Manuel hiperparametre ayarı ve yanlılık riski; öneri FLAML ile otomatik optimizasyon (AutoML).
    - Statik, akademik odaklı çıktılar ve gerçek sistemlere entegrasyon eksikliği; öneri uygulanabilir yazılım prototipi ve API entegrasyonu.
  - Veri: Kaggle'daki yaklaşık 650 bin etiketli URL içeren veri seti, topluluk oylamasıyla etiketlenen PhishTank ve interneti tarayıp şüpheli URL'leri güvenli ortamda test eden OpenPhish.
  - Ön işleme: tekrar eden URL'lerin teke indirilmesi, bozuk ve erişilemeyen URL'lerin atılması, eksik etiketlerin tamamlanması (tamamlanamıyorsa silinmesi), çok uzun URL'lerin uzunluk normalizasyonu, karakter kodlamasının tek bir standarda getirilmesi; veri %80 eğitim, %10 doğrulama, %10 test olarak bölünecek.
  - Sınıf dengesizliği riski: güvenli URL'ler zararlılardan çok daha fazla olduğu için SMOTE ile azınlık sınıfı (zararlı URL) için en yakın komşulara dayalı sentetik örnekler üretilecek.
  - Öznitelik mühendisliği (ekrandan, 00:15:00): yapısal öznitelikler URL uzunluğu, subdomain derinliği, TLD (üst düzey alan adı) risk skoru; metinsel öznitelikler özel sembol yoğunluğu ve kelime örüntüleri (oltalamada kullanılan "secure", "login", banka adlarının harf değiştirilmiş biçimleri gibi terimler).
  - Modelleme: Python ve VS Code; topluluk (ensemble) yöntemleri Random Forest ve Extra Trees; gradyan artırma tabanlı XGBoost, LightGBM ve CatBoost; FLAML ile otomatik hiperparametre optimizasyonu.
  - Değerlendirme: accuracy, precision, recall ve F1; başarı ölçütü olarak F1'in yaklaşık %85-90 aralığı.
  - Riskler: sınıf dengesizliği ve deneylerin tekrarlanabilirliği; tekrarlanabilirlik için parametre kayıtları, standart pipeline, sabit random seed, ortalama ve standart sapma raporlama ve çapraz doğrulama.
  - Çıktılar ve yaygın etki: URL'leri tek tek ya da toplu test eden uygulama ya da e-posta servislerine API ile bağlanan eklenti biçiminde bir prototip, Q1 dergilerde yayın, teknolojik okuryazarlığı düşük bireylerin korunması.
- İkinci öneri: çoklu ajan yaklaşımıyla büyük dil modellerinden kaliteli sentetik veri üretimi
  - Problem: küçük dil modelleri yeterli ve kaliteli veriye sahip değil. Büyük dil modelleri sentetik veri üretebilir, ancak bu veride halüsinasyon, tutarsızlık ve mantık hataları görülür; model ne görürse onu öğrendiği için hatalı veri hatalı model demektir.
  - Literatür: veri artırma yöntemlerinin çoğu tek bir büyük dil modeline dayanır ve hatalar üretimden sonra elle ya da basit filtrelerle temizlenir; bu, sistematik güvence vermez, insan müdahalesi gerektirir ve ölçeklenmez (ekrandan, 00:40:00).
  - Araştırma soruları (ekrandan, 00:30:00): birden fazla ajan birlikte çalışırsa ne olur, veri kalitesi otomatik artırılabilir mi, bu yaklaşım performansa katkı sağlar mı?
  - Önerilen yapı: üretici ajanlar (farklı büyük dil modelleri) aynı girdiden farklı örnekler üretir; değerlendirici ajanlar veriyi anlamsal doğruluk, format, bilgi doğruluğu ve dil bilgisi gibi farklı açılardan puanlar; seçim ajanı birleşik kalite skoru bir eşiğin üzerindeyse örneği veri setine alır. Tohum veri olarak açık kaynak metin veri setleri (Dolly, Alpaca gibi) kullanılacak.
  - Değişkenler: bağımsız değişkenler istem (prompt) tipi, model boyutu, ajan yapısı, başlangıç verisinin miktarı ve kalitesi; bağımlı değişkenler veri kalitesi skorları, anlamsal çeşitlilik ve halüsinasyon oranı.
  - Değerlendirme: üretilen veriyle eğitilen küçük modellerin accuracy, F1 ve BLEU gibi metriklerle ölçülmesi (ekrandan, 00:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Modelin girdisi ve çıktısı açıkça tanımlanmalı
  - Birinci gruba sorulan tek soru buydu: girdi bir URL, çıktı "oltalama" ya da "güvenli" olmak üzere iki sınıflı bir etiket; etiketli eğitim verisi de aynı iki sınıftan oluşuyor.
- Bir proje önerisinin iskeleti: konu, amaç, literatürdeki eksik, yöntem, riskler, yaygın etki
  - Hoca ikinci gruba bu sırayla sorular sordu: konu ne, projenin hedefi ne, literatürde ne yapılmış ve ne eksik kalmış, bu amaçla hangi yöntem kullanılacak, olası riskler neler ve nasıl aşılacak, yaygın etki ve katkılar neler.
- Bağımlı ve bağımsız değişken kavramı
  - İstatistiksel modellerde çıktı bağımlı değişkendir (ör. $y$), girdiler bağımsız değişkenlerdir (ör. $x_1, x_2, x_3$); model, bağımsız değişkenlerin bağımlı değişkeni nasıl etkilediğini inceler.
  - Hoca, önerideki model boyutu, veri miktarı ve kalitesi gibi bağımsız değişkenlerin veri kalitesi skorları gibi bağımlı değişkenleri gerçekten etkileyebileceğini, ancak bu ilişkiyi inceleyen bir modelin ayrıca kurulup araştırılabileceğini belirtti.

## Kısa Tekrar Notları

- Oltalama saldırısının kritik noktası e-postadaki bağlantıdır; URL'nin yapısal ve metinsel öznitelikleri sınıflandırmaya girdi olur.
- Yapısal öznitelikler: URL uzunluğu, subdomain derinliği, TLD risk skoru. Metinsel öznitelikler: özel sembol yoğunluğu, kelime örüntüleri.
- Sınıf dengesizliğine karşı SMOTE: azınlık sınıfı için en yakın komşulara dayalı sentetik örnek üretimi.
- Ensemble yöntemleri (Random Forest, Extra Trees) birden çok karar ağacını birleştirerek aşırı öğrenme riskini azaltır.
- $F_1 = \dfrac{2 \cdot P \cdot R}{P + R}$: precision ve recall'un harmonik ortalaması.
- Tekrarlanabilirlik: parametre kaydı, standart pipeline, sabit random seed, çoklu deneyin ortalaması ve standart sapması, çapraz doğrulama.
- Çoklu ajan yaklaşımında üretim (üretici ajanlar), denetim (değerlendirici ajanlar) ve seçim (seçim ajanı) ayrılır; tek modele güvenme riski azaltılır.
- Bağımsız değişkenler girdiler, bağımlı değişken çıktıdır; bir araştırma önerisinde bu ikisinin hangi modelde ilişkilendirileceği açık olmalıdır.
- Proje önerisinde girdi-çıktı, amaç, literatür eksikliği, yöntem, riskler ve yaygın etki net biçimde cevaplanabilmelidir.

## Detaylı Açıklamalar

- Birinci öneride araştırma sorusu ve hipotez birbirine bağlı kurulmuştur. Soru, makine öğrenmesinin kötü amaçlı URL'leri yüksek doğrulukla ayırıp ayıramayacağıdır; hipotez ise bunun yapısal ve metinsel özniteliklerin optimize edilmiş sınıflandırıcılarla analiz edilmesiyle sağlanacağıdır. Literatür tablosu her sınırlamayı önerideki bir çözümle eşleştirir: imza tabanlı yöntemlerin sıfırıncı gün saldırılarındaki zayıflığına makine öğrenmesiyle proaktif tespit, dar veri setlerine birden çok güncel kaynağı birleştirme, elle yapılan hiperparametre ayarına FLAML ile otomatik optimizasyon, yalnız akademik kalan çıktılara uygulanabilir prototip cevap verir (ekrandan, 00:10:00).
- Veri tarafında üç kaynak birleştirildiği için tekrar eden URL'ler kaçınılmazdır; bu nedenle önce tekilleştirme yapılır. Çok uzun URL'lerin modelde sapma yaratmaması için uzunluk normalize edilir; dünyanın farklı yerlerinden toplanan URL'lerin karakter kodlamaları tek bir standarda çevrilir. <!-- BELİRSİZ: altyazıda "on tak bir enkoding standartı" geçiyor; hangi kodlama standardının kastedildiği net değil, büyük olasılıkla UTF-8. --> Temizlenen veri %80 eğitim, %10 doğrulama, %10 test olarak ayrılır.
- Öznitelik slaytındaki örnek URL `http://secure-login.bank-update.com/auth/login.php?id=992!` üzerinde öznitelikler gösterilmiştir (ekrandan, 00:15:00): URL uzunluğu "ortalama zararlı URL standart sapması" ile, subdomain derinliği "çoklu alt alan adı analizi" ile, TLD analizi "üst düzey alan adı risk skoru" ile açıklanır. Metinsel tarafta özel sembol yoğunluğu (soru işareti, yıldız, @ gibi şüpheli karakterlerin sıklığı) ve kelime örüntüleri ("secure", "login", "update" gibi kullanıcıya güven veren ya da bir bankanın adını harf değiştirerek taklit eden terimler) yer alır. Kelimelerin tire ve noktayla çok sayıda parçaya ayrılması da oltalama olasılığını artıran bir işaret olarak anlatılmıştır.
- Modelleme kısmında ensemble yaklaşımı, birden çok karar ağacının "ortak akıl" oluşturması olarak anlatılmış ve aşırı öğrenme (ezberleme) riskini azalttığı vurgulanmıştır. Gradyan artırma modelleri (XGBoost, LightGBM, CatBoost) verimlilik ve ölçeklenebilirlik karşılaştırması için plana alınmıştır. Optimizasyonda hedef özellikle yanlış pozitiflerin, yani güvenli e-postaların yanlışlıkla engellenmesinin azaltılmasıdır.
- Değerlendirme metrikleri: accuracy modelin genel başarısını, precision pozitif tahmin edilenlerin ne kadarının gerçekten pozitif olduğunu, recall gerçek pozitiflerin ne kadarının yakalandığını gösterir; F1 bu ikisinin harmonik ortalamasıdır. Grup, F1'in %85-90 aralığında olmasını başarı ölçütü kabul etmiş, %99 gibi çok yüksek değerlerin aşırı öğrenme şüphesi doğurabileceğini belirtmiştir.
- Tekrarlanabilirlik için grubun verdiği benzetme: aynı ortamda aynı yükseklikten iki kez bırakılan bir top aynı sürede yere düşer; aynı parametrelerle yapılan deneyler de tekrarlandığında aynı sonucu vermelidir. Bunun için parametreler kaydedilir, pipeline standartlaştırılır, aynı random seed kullanılır, farklı koşullardaki deneylerin ortalaması ve standart sapması raporlanır ve çapraz doğrulama yapılır.
- İkinci öneride temel fikir, sentetik veri üretimini tek bir modele bırakmamaktır. Üretici ajanlar aynı girdiden farklı örnekler üreterek çeşitliliği artırır; değerlendirici ajanlar her örneği cümle yapısı, kelime çeşitliliği, anlamsal doğruluk ve format gibi ayrı ölçütlerle puanlar; bu puanlar katsayılarla ağırlıklandırılıp birleştirilir ve belirli bir eşiği geçen örnekler veri setine alınır. Seçilen veriyle küçük modeller eğitilir ve performans artışı ölçülür; artış yoksa sistemin parametreleri değiştirilip yeniden denenir. Grup, insan etkisinin azaltıldığını ama sıfırlanmadığını, başta ve sonda uzman kontrolünün korunacağını belirtmiştir.
- Hocanın geri bildirimi araştırma tasarımının özüne yöneliktir: bağımlı ve bağımsız değişkenler tanımlandıysa, bunların hangi model içinde ilişkilendirileceği de gösterilmelidir. İstatistiksel bir modelde $y$ bağımlı değişken, $x_1, x_2, x_3$ bağımsız değişkenlerdir; önerideki model boyutu ya da veri miktarı gibi değişkenlerin veri kalitesine etkisi ayrı bir modelle araştırılabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
