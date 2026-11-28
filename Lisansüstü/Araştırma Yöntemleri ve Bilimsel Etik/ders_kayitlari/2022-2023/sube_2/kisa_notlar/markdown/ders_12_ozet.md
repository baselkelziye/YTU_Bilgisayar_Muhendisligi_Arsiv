# Ders 12 Çalışma Özeti

## Genel Konular

- Dersin yapısı: TÜBİTAK 1001 formatında proje önerisi sunumları
  - Bu derste konu anlatımı yoktur; gruplar dönem projesi olarak hazırladıkları araştırma projesi önerilerini TÜBİTAK 1001 başvuru formunun bölümlerine göre sunar ve hoca her sunumdan sonra soru sorup geri bildirim verir.
  - Sunumlar formun ana başlıklarını izler: özgün değer (önem, amaç ve hedefler, araştırma soruları), yöntem, proje yönetimi (iş paketleri ve zaman planı, risk yönetimi ve B planı, araştırma olanakları) ve yaygın etki (öngörülen çıktılar, paylaşım etkinlikleri, öngörülen etkiler); bir grup bütçe planını da sunar.
  - Derste dört proje sunulur: sosyal medyada kötü içerikli görüntülerin tespiti, otonom sistemlere yönelik siber saldırıların tespiti ve önlenmesi, akıllı ev uygulamalarında makine öğrenmesi yöntemlerinin başarım ölçütlerinin belirlenmesi ve Akdeniz anemisinin (beta talasemi) kan verilerinden makine öğrenmesiyle tespiti.
- Sosyal medyada kötü içerik tespiti önerisi
  - Girdi, raporlanan görüntü ve kullanıcının şikâyet açıklamasıdır. İki aşamalı bir akış önerilir (ekrandan, 00:15:00): önce görüntüde nesne tespiti yapılır (bıçak, silah gibi zararlı nesneler); tespit edilen nesne adları açıklamada geçiyorsa sonuç doğrudan iletilir, geçmiyorsa görüntü bütün olarak bir sınıflandırma modeline (kötü içerik var/yok) verilir.
  - Nesne tespiti için hazır bir YOLO modeli, ikinci aşama için kendi toplanan verilerle eğitilecek bir CNN seçilir. YOLO'nun nesne tespitini sınıflandırma değil regresyon problemi olarak ele aldığı vurgulanır (ekrandan, 00:25:00).
  - İş paketleri: veri toplama, ön işleme, model eğitimi ve optimizasyonu, sistemin oluşturulması, test ve optimizasyon. Riskler: modelin düşük doğruluk vermesi, toplanan verinin problemle uyuşmaması; tedbir olarak veri aşamasına geri dönülmesi.
- Otonom sistemlerde siber güvenlik önerisi
  - Bir yıllık plan, yedi iş paketi: risk analizi (saldırı türleri ve zafiyetler), beş teknoloji incelemesi (yapay zekâ, veri şifreleme, güçlü kimlik doğrulama, ağ güvenliği, genel siber güvenlik; her biri iki ay) ve test.
  - Şifreleme ve erişim denetiminde güvenlik ile performans arasındaki ödünleşim (çok güçlü şifreleme sisteme erişimi yavaşlatabilir) öne çıkarılır.
  - Risk tablosunda her iş paketi için risk ve B planı verilir; örneğin kimlik doğrulama paketi için yetkisiz erişime karşı çok faktörlü kimlik doğrulama ve ağ izleme, hizmet kesintisine karşı yedekli ve yüksek erişilebilir altyapı (ekrandan, 00:40:00).
- Akıllı evlerde makine öğrenmesi başarım ölçütleri önerisi
  - Amaç, akıllı ev uygulamalarını gruplara ayırıp (fiziksel güvenlik ve hırsızlık, enerji verimliliği, acil durum, konfor) her grup için senaryo ve ölçüt setleri tanımlamak ve uygulamalara başarı puanı veren bir sistem kurmaktır (ekrandan, 00:55:00 ve 01:00:00).
  - Önerilen puan ölçeği (ekrandan, 01:20:00): %100-%85 çok başarılı, %84-%70 başarılı, %69-%50 kabul edilebilir, %49 ve altı başarısız.
  - Plan altı aylık, altı iş paketlidir: başarı ölçütlerinin belirlenmesi (en az beş somut parametre), algoritma seçimi (en az üç yöntem), deney ortamının kurulması, algoritmaların sınanması, sonuçların ölçütlere uygunluğunun incelenmesi, sonuçların yayımlanması.
- Akdeniz anemisinin makine öğrenmesiyle tespiti önerisi
  - Hastalık demir eksikliği anemisiyle karıştırılabildiği için teşhis zaman ve maliyet kaybına yol açar; amaç hemogram (tam kan sayımı) verilerinden ikili (hasta/değil) sınıflandırmadır.
  - Literatürdeki doğruluklar slaytta verilir (ekrandan, 01:25:00): komşuluk bileşen analizi ile %97, lojistik regresyon/KNN/SVM/ELM ile %95,59, SVM-gradyan artırma-rastgele orman topluluğu ile %93, C4.5 ile %88,56, Naive Bayes ile %82,49, yapay sinir ağı ile %85,95.
  - Yöntem: sağlık kuruluşlarıyla protokol ve veri altyapısı, veri temizleme ve dönüştürme (PCA, one-hot kodlama), tabakalı örnekleme ve k katlı çapraz doğrulama (ekrandan, 01:30:00), birden çok modelin eğitimi, topluluk öğrenmesi ve hiperparametre optimizasyonu (grid search), doğruluk, kesinlik, duyarlılık, F1 ve özgüllükle değerlendirme, web tabanlı uygulama.
  - Plan 15 ay, altı iş paketi; riskler arasında farklı disiplinlerle ortak dil kuramama (demo ile çözüm), maliyet artışı, hatalı ham veri (birden çok kaynaktan çapraz kontrol), uzun eğitim süresi (GPU) ve sunucu çökmesi sayılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Özgün değer literatüre dayanmalıdır
  - Bir çalışmaya "yeni" diyebilmek için benzer çalışmalar kaynak gösterilerek anlatılmalı, "şunlar şunu yapmış, şu eksikleri var, biz bu eksiği şöyle kapatıyoruz" denmelidir. "Benzer çalışma bulamadık" demek ya da benzer çalışmalardan söz edip kaynağını vermemek yeterli değildir.
  - Hoca 1001 formundaki tanımı okur: özgün değer, projenin bilimsel kalitesi, farklılığı ve yeniliği, hangi eksikliği nasıl gidereceği ya da hangi soruna nasıl çözüm getireceği ve ilgili alanda kavramsal, kuramsal ya da metodolojik olarak ne gibi özgün katkı sağlayacağı literatüre atıf yapılarak açıklanır.
- Yöntem ayrıntılı olmalıdır
  - "YOLO kullanacağız" yetmez: YOLO'nun birçok sürümü vardır; hangisinin, hangi girdi ve çıktıyla, neden seçildiği yazılmalıdır. Üstü kapalı, genel cümleler proje reddinin en belirgin sebeplerindendir.
  - "En uygun şifreleme yöntemini seçeceğiz" gibi cümleler çok yuvarlaktır; fonu veren kurum hangi yöntemin kullanılacağını görmek ister. Bir araştırma projesi genel bir inceleme (derleme) değildir; söylenen her şeyin yöntemsel ve algoritmik bir karşılığı olmalıdır.
  - Belirlenmemiş faktörler üzerinden öneri yapılamaz: örneğin karar ağacı kullanılacaksa öznitelikler (cihazın günlük kullanım saati, hacmi vb.) tek tek belirtilmelidir.
- Başarı ölçütü ve metrik tanımlanmalıdır
  - İkili çıktıda hangi metrik (doğruluk, kesinlik, duyarlılık) kullanılacağı ve hangi değerin neden "başarılı" sayılacağı belirtilmelidir; dayanaksız eşikler (%70, %85 gibi) kabul edilmez.
- Araç seçimi doğru olmalıdır
  - NumPy makine öğrenmesi kütüphanesi değildir, yalnız dolaylı ilişkilidir; asıl kütüphane söylenmeden yardımcı kütüphaneyi söylemenin anlamı yoktur. Ekip üyeleri birbirinin yazdığını doğrulamalıdır.
- Zaman planı gerçekçi olmalıdır
  - Ölçütleri belirlemek bile aylar sürebilecekken altı aylık plan yetersiz bulunur; belirli bir cihaz üzerinde 12-18 ay daha makul görülür.
- Sunum ve rapor tutarlı olmalıdır
  - Slayttaki risk tablosu ile rapordaki tablo içerik olarak örtüşmelidir; madde numaraları karışmamalıdır.
  - Gerekçe ve istatistikler (ör. saldırı sayısı, maliyet) girişte verilmeli, kaynakları gösterilmelidir; gerekçeyi sona koymak akışı bozar. Süre bölümler arasında dengeli dağıtılmalıdır.
- Literatürü derinlemesine okumak gerekir
  - "Yapay sinir ağı %82'de kaldı" gibi bir sonuç, hangi ağ (çok katmanlı algılayıcı, ileri beslemeli), hangi eğitim (geri yayılım, Levenberg-Marquardt) ve hangi hiperparametrelerle elde edildiği bilinmeden yorumlanamaz; uygun kullanıldığında yapay sinir ağları çok yüksek başarı verebilir.

## Kısa Tekrar Notları

- TÜBİTAK 1001 önerisinin ana bölümleri: özgün değer, yöntem, proje yönetimi (iş paketleri, risk yönetimi, araştırma olanakları), yaygın etki.
- Özgün değer = literatürdeki eksik + önerilen çözüm, kaynak göstererek.
- Yöntem: algoritma ve sürümü, girdi-çıktı, öznitelikler, seçim gerekçesi açıkça yazılır.
- Başarı ölçütü: metrik (doğruluk, kesinlik, duyarlılık, F1) ve eşiğin dayanağı belirtilir.
- Proje bir derleme değildir; "en uygununu seçeceğiz" demek yetmez.
- Zaman planı iş yüküne göre gerçekçi olmalı; rapor ile sunum tutarlı olmalı.
- Gerekçe ve sayısal veriler girişte, kaynaklı verilir.
- Topluluk öğrenmesi: oylama, bagging, boosting, rastgele alt uzaylar; rastgele orman bagging tabanlı bir topluluk yöntemidir.
- YOLO, nesne tespitini regresyon problemi olarak ele alan tek aşamalı bir yöntemdir; CNN'ler görüntü sınıflandırmada elle öznitelik çıkarma ihtiyacını büyük ölçüde azaltır.

## Detaylı Açıklamalar

- Bu derste gruplar, araştırma projesi önerilerini TÜBİTAK 1001 formunun bölüm yapısına göre sundu. Her sunum özgün değer bölümüyle (projenin önemi, amaç ve hedefler, araştırma soruları) başlıyor, yöntemle sürüyor, ardından iş paketleri, zaman planı, risk yönetimi tablosu ve araştırma olanaklarıyla proje yönetimini anlatıyor, yaygın etki bölümüyle (bilimsel, ekonomik/ticari/sosyal çıktılar ve yeni proje/tez çıktıları, paylaşım etkinlikleri, toplumsal ve ekonomik etkiler ile kalkınma planı ilişkisi) bitiyordu. Bir grup bütçeyi de 1001 kalemlerine göre (makine-teçhizat, sarf, hizmet alımı, temsil-tanıtma, seyahat) sundu.
- Hocanın geri bildirimleri birkaç ortak noktada toplandı. Birincisi özgün değerin literatüre dayanmasıdır: bir grubun "benzer çalışma bulamadık" demesi üzerine hoca, benzer çalışmaların yalnız tek platformda yapıldığı söyleniyorsa bunların kaynak gösterilerek anlatılması ve yeniliğin bu karşıtlıktan çıkarılması gerektiğini söyledi. İkincisi yöntem ayrıntısıdır: algoritmanın hangi sürümünün, hangi girdi-çıktıyla ve neden seçildiği belirtilmezse çalışmanın özgün değeri kalmaz ve öneri reddedilir. Üçüncüsü ölçülebilirliktir: başarı eşikleri ve metrikler dayanaklı olmalıdır.
- Akıllı ev önerisinde hoca özellikle iki şeyi eleştirdi: NumPy'nin makine öğrenmesi kütüphanesi olarak sunulması ve hangi cihazın, hangi problemin, hangi makine öğrenmesi yönteminin ele alınacağının belirsiz kalması. Grubun önerdiği yüzdelik puan ölçeği (%50 altı başarısız; gerekçe olarak "zar atsak bile %50 şansımız var" denmesi) için hoca, ikili bir çıktıda hangi metriğin kullanıldığı ve eşiklerin neye göre seçildiği belli olmadan bu ölçeğin anlamsız kaldığını söyledi. Enerji tahmini için lineer regresyon önerildiğinde faktörlerin belirlenmediği ortaya çıktı; hoca, belirlenmemiş faktörlerle öneri yapılamayacağını, karar ağacı örneğinde özniteliklerin tek tek yazılması gerektiğini anlattı.
- Akdeniz anemisi önerisinde tartışma literatürü okuma biçimine yöneldi. Kullanılan verinin hemogram değerleri (MCV, MPV gibi sayısal parametreler) olduğu netleştirildi. Hoca, yapay sinir ağının düşük doğruluk verdiği bir makalede ağın türü ve eğitim ayrıntıları yoksa bu sonucun yöntemin sınırı değil, makalenin yetersizliği olabileceğini belirtti. Topluluk öğrenmesi önerisinde çoğunluk oylaması ile diğer topluluk yaklaşımlarının ayrımını sordu; öğrencinin saydığı bagging, boosting ve rastgele alt uzay yöntemleri için rastgele ormanın zaten bagging'in en bilinen örneği olduğunu hatırlattı. Ayrıca kan hücrelerinin mikroskop görüntüleri üzerinde görüntü işleme ve derin öğrenme uygulayan çalışmaların da literatürde incelenmesini önerdi.
- Diğer bir düzeltme sunum akışıyla ilgilidir: projenin gerekçesini ve istatistiklerini sunumun sonuna koymak akışı bozar; gerekçe başta verilir, ardından yöntem, iş paketleri, riskler ve çıktılar adım adım gelir. Sayısal değerlerin kaynağı belirtilmelidir.

<!-- BELİRSİZ: Bütçe sunumunda alt kalemlerin bazı sayıları altyazıda bozuk; temsil-tanıtma kalemleri tek tek toplandığında 32.000 TL ediyor, sunumda bu kalemin toplamı 27.000 TL olarak söyleniyor. Genel toplam (yaklaşık 563 bin TL) büyük olasılıkla 27.000 TL ile tutarlı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
