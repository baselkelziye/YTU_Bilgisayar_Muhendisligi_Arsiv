# Ders 11 Genişletilmiş Notu: Proje Önerisi Sunumları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi: Araştırma Projesi Önerilerinin Sunulması
- 2. Birinci Öneri: Perakende Ortamında Ses ve Akustik Verilerle Müşteri Deneyimi
- 3. İkinci Öneri: Derin Öğrenme Tabanlı Kalp Sağlığı Risk Analizi
- 4. Üçüncü Öneri: Görme Engelli Bireyler için Görsel Soru-Cevap Sistemi
- 5. Hocanın Geri Bildirimlerinden Çıkan Genel İlkeler
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Biçimi: Araştırma Projesi Önerilerinin Sunulması

Bu derste yeni bir konu anlatılmadı. Öğrenci grupları, dönem boyunca hazırladıkları araştırma projesi önerilerini TÜBİTAK proje başvurusu biçiminde sundu. Sunumlar başvuru formunun bölümlerini izledi: özgün değer (konunun önemi, literatür, amaç ve hedefler, araştırma sorusu ve hipotez), yöntem, proje yönetimi (iş-zaman çizelgesi, iş paketleri, risk yönetimi), araştırma olanakları ve yaygın etki (bilimsel, ekonomik, toplumsal).

Hoca her sunumdan sonra kısa sorular sordu. Soruların ortak noktası, önerideki her iddianın ve her seçimin bir hakem karşısında savunulabilir olup olmadığını sınamaktı: bir terimin anlamı, bir yöntemin projedeki işlevi, "literatürde yok" gibi bir iddianın dayanağı, verinin nerede saklanacağı.

## 2. Birinci Öneri: Perakende Ortamında Ses ve Akustik Verilerle Müşteri Deneyimi

### 2.1 Konu, problem ve özgün değer

İlk grubun önerisinin başlığı "Perakende ortamında müşteri deneyimini iyileştirmek için ses ve akustik verilerin kullanımı" idi; alt başlığı yapay zeka destekli duygu ve davranış eğilimleri analiziyle model performans karşılaştırmasıydı (ekrandan, 00:05:00).

Grup, perakende sektöründe müşteri deneyiminin rekabet için kritik olduğunu, mağaza atmosferi çalışmalarının ise genellikle görsel ve mekansal faktörlere odaklandığını anlattı. Müzik, arka plan gürültüsü ya da sessizlik gibi işitsel unsurların müşterinin ruh hali, memnuniyeti ve davranışı üzerindeki etkisi, grubun literatür taramasına göre sistematik biçimde incelenmemişti. Hedeflenen problemler slaytta dört madde olarak verildi (ekrandan, 00:10:00):

- Müşteri deneyimine dair çalışmalar genellikle görsel ya da metinsel verilere odaklanmaktadır.
- Günümüz perakende ortamlarında mağaza müzikleri ve ses düzenlemeleri genellikle sezgisel olarak yapılmaktadır; deneysel bir dayanakları yoktur.
- Ses koşullarının memnuniyete etkisini anlamak, mağazaların müşteri odaklı hizmetini iyileştirmesine olanak tanıyacaktır.
- Proje, işitsel verilerin makine öğrenmesiyle analiz edilip müşteri deneyimi bağlamında değerlendirilmesi açısından özgün bir yaklaşım sunmaktadır.

Grup, özgün değeri üç yönde topladı: nitel (anket, müşteri geri bildirimi) ve nicel (mağazada geçen süre, ürün sayısı, akustik özellikler) verilerin birlikte kullanılması; makine öğrenmesiyle daha hassas ve öngörülebilir bir analiz; sektöre yönelik uygulanabilir stratejiler.

### 2.2 Araştırma sorusu, hipotez ve hedefler

Araştırma sorusu şuydu: akustik koşullar (sessizlik, farklı tempolarda müzik, gürültü) kontrol edildiğinde, müşterilerin duygusal durumu, memnuniyeti ve davranış eğilimleri ölçülebilir ve öngörülebilir biçimde etkilenir mi?

Hipotez buna bağlı olarak kuruldu: farklı akustik ortam koşullarının müşteri deneyimi üzerinde anlamlı bir etkisi vardır; sessiz, müzikli ve gürültülü ortamlar müşterinin ruh halini, mağazada kalış süresini ve genel memnuniyet düzeyini farklı biçimlerde etkiler.

Dört hedef tanımlandı: farklı akustik koşullarda nitel ve nicel veri toplama; ses kayıtlarından akustik özelliklerin çıkarılıp davranışla ilişkisinin incelenmesi; makine öğrenmesi modellerinin geliştirilmesi; uygulanabilir stratejilerin önerilmesi.

### 2.3 Araştırma tasarımı ve değişkenler

Çalışma deneysel bir araştırma olarak tasarlandı. Gerçek bir mağazada (orta ölçekli bir süpermarket) kontrollü deneyler yapılacak, ürün yerleşimi, aydınlatma ve sıcaklık gibi çevresel faktörler sabit tutulup yalnız ses koşulu değiştirilecekti. Tasarımın adımları slaytta bir akış şeması olarak gösterildi (ekrandan, 00:15:00):

```text
Deney ortamının hazırlanması
  -> Ekipman ve araçların kurulumu
  -> Katılımcıların seçimi ve bilgilendirilmesi
  -> Deneylerin gerçekleştirilmesi
  -> Veri toplama
  -> Veri analizi
```

Katılımcılar rastgele seçilecek, deneyin amacı, süreci ve etik kuralları hakkında bilgilendirilip onayları alınacaktı.

**Bağımsız değişken** üç ses ortamıydı:

- **Sessiz ortam:** müzik ya da dış gürültü yoktur. Sesin etkisini değerlendirmek için kontrol grubu olarak kullanılır.
- **Gürültülü ortam:** gerçekçi bir mağaza ortamını taklit etmek için insan konuşmaları, kasa sesleri, ambalaj hışırtıları gibi seslerden oluşan bir kayıt çalınır.
- **Müzikli ortam:** iki alt değişken vardır. Müzik türü beş seviyelidir (klasik, pop, rock, caz, elektronik); tempo üç seviyelidir (yavaş, orta, hızlı). Böylece hem türün hem temponun etkisi ayrı ayrı incelenebilir.

**Bağımlı değişkenler** sesin etkisini ölçmek için seçilen ölçütlerdi:

- **Müşteri memnuniyeti:** 7'li Likert ölçekli anketle ölçülür ("Bu ortamda alışveriş deneyiminizi nasıl değerlendirirsiniz?" gibi sorular).
- **Müşteri ruh hali:** stres, mutluluk gibi duygusal durumlar, yine 7'li Likert ölçekli anketle ölçülür.
- **Müşteri davranışı:** mağazada geçirilen toplam süre, satın alınan ürün sayısı ve harcanan para miktarı; gözlemci ve kameralarla kaydedilir.

### 2.4 Veri toplama araçları

Slaytta üç veri toplama aracı gösterildi (ekrandan, 00:20:00):

| Araç | Ne için kullanılır |
|---|---|
| Anketler (7'li Likert ölçeği) | Müşteri memnuniyeti ve ruh hali; müşterinin ses koşulları hakkında ne hissettiği |
| Gözlemler ve kameralar | Memnuniyet, mağazada geçen süre, satın alınan ürün sayısı, harcanan para |
| Ses kayıt cihazları | Ortamın akustik özelliklerinin analizi ve sesin davranışa etkisi |

Likert ölçeğinin yedi seviyesi slaytta "çok olumsuz, olumsuz, biraz olumsuz, ne olumlu ne olumsuz, biraz olumlu, olumlu, çok olumlu" olarak verildi. Grup, cevapların tutarlılığını ölçmek için aynı konuda birden fazla farklı soru soracağını da belirtti.

> **Ek bilgi (derste anlatılmadı):** Aynı yapıyı ölçen birden fazla maddenin cevaplarının birbiriyle uyumu "iç tutarlılık" olarak adlandırılır ve anket çalışmalarında genellikle Cronbach alfa katsayısıyla raporlanır.

### 2.5 Analiz yöntemleri

Analiz üç katmanlı planlandı:

1. **Ön işleme:** ses kayıtlarındaki istenmeyen gürültüler temizlenir, ardından MFCC ve spektral özellikler gibi akustik öznitelikler çıkarılır. Anket verileri gözden geçirilir; eksik veriler ortalama ya da medyanla tamamlanır, hatalı veriler düzeltilir.
2. **İstatistiksel analiz:** ortalama, medyan, standart sapma gibi betimsel istatistikler hesaplanır. Gruplar (ses ortamları) arasındaki farklar varyans analiziyle (ANOVA) test edilir.
3. **Makine öğrenmesi:** karar ağaçları, rastgele orman, destek vektör makineleri, çok katmanlı algılayıcı (MLP) ve CNN modelleriyle ses ortamının memnuniyet, ruh hali ve davranış üzerindeki etkisi öngörülmeye çalışılır. Her modelde hiperparametre optimizasyonu yapılır; başarı doğruluk, F1 skoru, precision ve recall ile ölçülür.

> **Ek bilgi (derste anlatılmadı):** Tek yönlü ANOVA, üç ya da daha fazla grubun ortalamalarının eşit olduğu sıfır hipotezini, gruplar arası varyansın grup içi varyansa oranı olan F istatistiğiyle test eder. Anlamlı bir sonuç yalnız "en az bir grup farklıdır" der; hangi grupların farklı olduğunu görmek için ardından çoklu karşılaştırma (post-hoc) testleri yapılır.

### 2.6 Pilot çalışma

Grup, projeye başlamadan önce hedeflenen süpermarkete benzeyen ama daha küçük bir perakende mağazasında 15 katılımcıyla bir ön çalışma yaptığını anlattı. Her katılımcıya rastgele bir ses koşulu (sessiz, pop müzikli ya da gürültülü) atanmıştı. Grubun aktardığı sonuca göre müzikli ortam sessiz ortama kıyasla memnuniyeti ve mağazada geçen süreyi artırmış, gürültülü ortam ise bu ölçütleri azaltmıştı. Grup bu ön çalışmayı projenin uygulanabilirliğinin bir göstergesi olarak sundu.

### 2.7 Etik hususlar

Etik bölümünde katılımcılardan onay yazısı alınacağı, çalışmanın gönüllülük esasına dayandığı söylendi. Kamera ve ses kaydı kişisel veri olduğu için KVKK kapsamında anonimlik ve gizliliğe özellikle dikkat edilecek, veri toplama ve gizlilik planı etik kurul onayına sunulacak, proje kurulun geri bildirimine göre sürdürülecekti.

### 2.8 Proje yönetimi: iş-zaman çizelgesi, iş paketleri ve riskler

İş-zaman çizelgesi sekiz aşamadan oluşuyordu (ekrandan, 00:25:00):

```text
1. Deneysel altyapı hazırlığı ve sistem kurulumu
2. Veri toplama ve sensör entegrasyonu
3. Sensör verilerinin ön işlenmesi
4. Veri saklama altyapısının geliştirilmesi
5. Gerçek zamanlı veri akışı ve görselleştirme
6. Makine öğrenmesi modellerinin geliştirilmesi
7. Optimizasyon ve model performans testi
8. Test ortamı kurulumu ve model doğrulama
```

Çizelgede birbirinden bağımsız ya da aynı anda yürütülebilen görevler aynı aylara konmuştu. Örneğin altyapı hazırlığına altı ay ayrılmıştı; bunun anlamı altı ay boyunca yalnız bunun yapılması değil, ilk iki ayda temel altyapı kurulduktan sonra üçüncü aydan itibaren veri toplamanın da başlaması ve altyapının mağazanın farklı yerlerinde altıncı aya kadar genişlemesiydi. Veri toplama ve sensör entegrasyonu üçüncü aydan dokuzuncu aya kadar sürecekti. İş paketleri ekip üyelerine yetkinliklerine göre ve eşit yükle dağıtılmış, veri saklama altyapısı ve model doğrulama gibi zor aşamalarda danışman desteği öngörülmüştü.

Risk yönetiminde her risk için bir önlem yazılmıştı. Örnekler: istenen sensör ve donanımların tedarik edilememesine karşı alternatif tedarikçilerin önceden belirlenmesi; sensör uyumsuzluğuna karşı, o aşamada görevi olmayan bir üyenin projenin ilk ayından itibaren uyumluluk testlerini yapması, böylece üçüncü ayda sorun çıkarsa sensörün değiştirilebilmesi; algoritmalar yeterli doğruluğa ulaşmazsa geliştirilmeleri; veri tabanı için esnek saklama yöntemlerinin hazırda tutulması.

### 2.9 Araştırma olanakları

Araştırma olanakları tablosu iki sütunluydu: "Kuruluşta bulunan altyapı/ekipman türü" ve "Projede kullanım amacı" (ekrandan, 00:30:00).

| Kuruluşta bulunan altyapı/ekipman türü | Projede kullanım amacı |
|---|---|
| Yüksek kaliteli ses kayıt cihazları | Mağaza içi ortam sesinin ayrıntılı kaydedilmesi |
| Video kayıt sistemleri | Müşteri davranışlarının gözlemlenmesi |
| Akustik analiz ve ses işleme yazılımları | Ses kayıtlarından akustik özelliklerin çıkarılması |
| Makine öğrenmesi ve derin öğrenme altyapısı | Yüksek hesaplama gücü ve altyapı |
| Veri tabanı ve sunucu altyapısı | Verilerin güvenli saklanması |

Sunucu bu kalemleri "ihtiyacımız olacak" diye anlatınca hoca bir soru sordu ve olanak kavramını düzeltti (bkz. Örnek Sorular 2).

### 2.10 Çıktılar ve yaygın etki

Bilimsel çıktı olarak uluslararası dergilerde en az iki makale, ekonomik çıktı olarak geliştirilecek veri entegrasyonu ve optimizasyon algoritması için faydalı model başvurusu, araştırmacı yetiştirme yönünden iki yüksek lisans tezi öngörüldü. Yaygınlaştırma için bir proje web sayfası, bir çalıştay, bir eğitim etkinliği ve uluslararası konferans sunumları planlandı. Toplumsal etki olarak akustik düzenlemelerle perakende kullanıcı deneyiminin ve gürültü kirliliğinin iyileşmesi, ekonomik etki olarak yeni pazarlar ve rekabet avantajı sayıldı.

> **Hocanın vurgusu:** Sunum sırasında ekrandan okunmaz. Konuşmacı kendi cümlelerini kurmalıdır; slaytta yazanı dinleyiciler zaten okuyabilir.

### 2.11 "Literatürde yok" iddiası ve yazılım sorusu

Grup Türkiye'de bu konuya yönelik bir araştırma ya da dergi bulunmadığını söyleyince hoca bu iddianın kaynağını sordu. Grup sesle duygu tanıma gibi alanlarda çalışma olduğunu, ancak görüntüye göre çok daha sınırlı kaldığını söyledi. Hoca bunun üzerine "yok" demenin güçlü bir iddia olduğunu belirtti; grup da ifadeyi "daha kısıtlı" olarak düzeltti (bkz. Örnek Sorular 3). Hoca son olarak sesten özellik çıkarmak için hangi yazılımın kullanılacağını sordu. Cevap MFCC, perde (pitch), tempo gibi özelliklerin hazır Python kütüphaneleriyle çıkarılacağıydı; hoca bunların "temin edilecek yazılım" ya da maliyet kalemi olmadığını hatırlattı (bkz. Örnek Sorular 4).

Grubun kaynakçasında hem Türkçe tezler hem de ortam müziğinin tüketici davranışına etkisini inceleyen uluslararası çalışmalar (örneğin süpermarkette müzik türü ve satış üzerine bir saha deneyi, ortam müziği ve arka plan gürültüsünün gıda satışlarına etkisi) yer alıyordu (ekrandan, 00:35:00).

## 3. İkinci Öneri: Derin Öğrenme Tabanlı Kalp Sağlığı Risk Analizi

### 3.1 Konu ve özgün değer

İkinci grubun önerisi "Derin öğrenme tabanlı kalp sağlığı risk analizi ve tahmin sistemi tasarımı" idi. Grup, kalp-damar hastalıklarının hem yaygın hem ölümcül olduğunu, buldukları 2019 verilerine göre ölümlerin yaklaşık %32'sinin bu hastalıklardan kaynaklandığını, bu yüzden erken teşhisin önemli olduğunu anlattı. Özgün değer slaydında beş başlık vardı (ekrandan, 00:40:00): kalp ve damar hastalıkları ve erken teşhis, yapay zeka ve hastalık tahmini, geçmiş sağlık verileri ve anlık bilgi akışı, uygulama, sağlık sistemine katkı.

Literatürdeki çalışmaların çoğu (dikkat mekanizmalı derin öğrenme modelleri, evrişimli sinir ağları, sensör verisiyle tahmin, tanı yardımcısı sistemler) EKG gibi sinyaller üzerinden çalışıyordu. Grubun farkı, kişi henüz şikayetle başvurmadan önce, geçmiş sağlık kayıtlarındaki kolesterol, yaş gibi değerlerden risk tahmini yapmak ve buna kullanıcının o anda yazdığı ya da söylediği belirtileri ("sol kolumda uyuşma var" gibi) doğal dil işlemeyle eklemekti.

### 3.2 Hedefler ve yöntem

Hedefler sırasıyla şunlardı: veri toplama (dijital sağlık platformları ve aile hekimleri), verinin temizlenmesi ve işlenmesi, model mimarisinin seçimi ve eğitimi, uygulama arayüzünün geliştirilmesi, test ve uygulama mağazalarına yükleme. Sağlık verisi olduğu için verinin gerekli izinlerle ve anonim olarak alınması gerektiği vurgulandı.

Yöntem slaydı veri işleme adımlarını sıraladı (ekrandan, 00:45:00):

- Veriler dijital sağlık platformu ya da aile hekimlerinden alınır.
- İlk aşamada kolesterol, tansiyon, kan şekeri ve trombosit değerleri kullanılır.
- Bilgiler sayısal değerlerle ifade edilir.
- Örnek: trombosit (PLT) normal değer aralığı 150 bin - 450 bin hücre/ml; kolesterol normal değeri 170 mg/dl (slayttaki haliyle).
- Hastaların veri gizliliği için isimler baş harfle yazılır.
- Standart normalizasyon ve aykırı değer analizi yapılır.

> **Ders sonrası not:** Slaytta trombosit aralığı "hücre/ml" birimiyle yazılmıştı. Laboratuvar raporlarında bu aralık büyük olasılıkla mikrolitre başına (150.000-450.000/µL) verilir. Kolesterol için de tek bir "normal değer" yerine yetişkinlerde toplam kolesterolün büyük olasılıkla 200 mg/dl'nin altında olması istenir.

Model tarafında iki bileşen vardı. Birincisi geçmiş sağlık verileriyle eğitilecek modeldi. Bu veriler zamana bağlı ve ardışık olduğu, uzun süreli bağımlılıklar içerdiği için yinelemeli sinir ağlarının bir türü olan LSTM (uzun kısa süreli bellek) seçildi. Sunucu LSTM'in kapı mekanizması ve hücre durumu sayesinde önemli bilgiyi taşıyıp önemsizi eleyebildiğini söyledi. Model bir kalp rahatsızlığı olasılığı üretecek, bu olasılık uygulamada bir rapora dönüşecekti; bu nedenle tüm girdilerin sayısal olması gerekiyordu.

İkinci bileşen kullanıcının anlık girdisiydi. Bu girdi cümle ya da ses olarak gelebileceği için önce sesin metne çevrilmesi, sonra cümleden anahtar kelimelerin çıkarılması gerekiyordu. Bunun için sıfırdan model eğitilmeyecek; önceden eğitilmiş Türkçe BERT tipi dönüştürücüler (BERTurk, Türkçe RoBERTa) kullanılacak, konuşmadan metne çeviri için Türkçe desteği olan hazır bir API seçilecekti. Akış şöyleydi: kullanıcı anlık veri girmezse rapor yalnız geçmiş verilerle üretilir ve yeni tahliller geldikçe güncellenir; anlık veri girerse çıkarılan anahtar kelimeler hesaplanan olasılığı etkileyecek biçimde sisteme katılır. LSTM modelinin CUDA ile GPU üzerinde eğitilmesi, mobil uygulamanın hem Android hem iOS için Flutter ile yazılması planlandı.

### 3.3 Proje yönetimi

Proje süresi 36 ay, iş paketi sayısı altıydı. Proje yönetimi bölümü yönetim düzeni (iş-zaman çizelgesi, iş paketleri) ve risk yönetimi tablosundan oluşuyordu (ekrandan, 00:50:00). En kritik iki iş paketi (veri toplama ve veri işleme) tüm ekiple ve birbirine paralel yürütülecekti, çünkü veri işlenirken yeni veri ihtiyacı doğabilirdi. Model eğitimi aralıklı yürütülecek, ara model sürümleriyle erken erişimli bir uygulama yayımlanacak, böylece sistem proje sonunu beklemeden denenebilecekti.

İş paketleri ve başarı ölçütleri:

| İş paketi | Başarı ölçütü (grubun ifadesiyle) |
|---|---|
| 1. Veri toplama | Güvenilir (yasal ve etik) kaynaklardan, çeşitliliği yüksek bir veri kümesi |
| 2. Veri kümesinin işlenmesi (temizleme, metni sayıya çevirme, sütun birleştirme) | KVKK'ya uygun, modelin üzerinde çalışabileceği anlamlı bir veri kümesi |
| 3. Model seçimi ve eğitimi | Doğruluk ve hassasiyetin proje gereksinimlerine uygun olması |
| 4. Uygulamanın geliştirilmesi | Kullanıcıdan (sesli de olabilen) veri alıp tahmin sonucunu gösteren mobil uygulama |
| 5. Sistemin test edilmesi | Kendi verisini giren kişinin kendine ait sonucu görmesi |
| 6. Uygulama mağazalarına yükleme | Uygulamanın indirilip kullanılabilmesi |

Risk yönetimi tablosu (ekrandan, 00:55:00):

| İP No | Risk | Alınacak tedbir (B planı) |
|---|---|---|
| İP1 | Veri kümesindeki veri hatalı ya da yapaydır | Kaynakların güvenilirliği araştırılıp dikkatli seçilir |
| İP1 | Veri kümesi global olarak kapsayıcı değildir | Verilerin coğrafi konumu not edilir, eksik bölgeler için yeni veri eklenir |
| İP2 | Veri kümesinde yığılma vardır | Yığılma tespit edilir, ekleme ve çıkarmayla veri kümesi dengelenir |
| İP3 | Model aşırı öğrenmiştir (overfit) | Veri çeşitliliği artırılır, düzenlileştirme (regularization) kullanılır |
| İP4 | Gereksinimler yanlış ya da hatalıdır | Fark edildiğinde toplantıyla gereksinimler güncellenir |
| İP5 | Test için yeterli vakit kalmayabilir | Geliştirme boyunca deneme sürümleri alınıp sürekli test yapılır |
| İP6 | Uygulama mağazası uygulamayı reddedebilir | Ret nedeni analiz edilip düzeltme yapılır |

Sunucu, İP numarasının o riskin fark edilebileceği iş paketini gösterdiğini ve yedi riskten dördünün veri kümesiyle ilgili olduğunu belirtti.

### 3.4 Yaygın etki ve hocanın bulut sorusu

Bilimsel çıktı olarak anonimleştirilmiş, halka açık bir veri kümesi, bir uluslararası konferans bildirisi ve kapsamlı bir makale; araştırmacı yetiştirme yönünden bir yüksek lisans ve bir doktora tezi öngörüldü. Yaygın etki slaydında ekonomik etki (sağlık sisteminin yükünün azalması, hasta takibinin kolaylaşması, ihraç edilebilir bir sağlık sistemi, AR-GE için sağlık veri tabanı) ve ulusal güvenlik etkisi (kişisel sağlık verilerinin bulut ortamında saklanması, yerli teknolojilerle işlenmesi) yer aldı (ekrandan, 01:00:00).

Hoca "bulut ortamında saklama" ifadesini sorguladı: bulut kimin altyapısıdır, böyle bir altyapı gerçekten var mıdır, yasal olarak mümkün müdür, güvenliği nasıl sağlanacaktır? Yakın zamanda bulut ortamındaki verilerin sızdırıldığı olaylar olduğunu hatırlattı. Gerçek bir başvuruda verinin hangi ortamda, hangi kaynakla saklanacağının açıkça yazılması gerektiğini, aksi halde bunun bir eksiklik sayılacağını söyledi (bkz. Örnek Sorular 5).

## 4. Üçüncü Öneri: Görme Engelli Bireyler için Görsel Soru-Cevap Sistemi

### 4.1 Sistem mimarisi ve özgün değer

Üçüncü grup görme engelli bireylerin çevrelerini algılamalarına yardım edecek bir görsel soru-cevap sistemi önerdi. Proje diyagramı dört öğeyi çift yönlü oklarla bağlıyordu (ekrandan, 01:05:00):

```text
Kullanıcı <-> Ses işleme <-> NLP <-> Görüntü işleme
```

Kullanıcı sesli bir soru sorar ("Bu ortamı tasvir et", "Önümde nasıl bir nesne var?"). Ses işleme modülü soruyu metne çevirip NLP modülüne verir; NLP modülü soruyu sınıflandırıp önceden tanımlı soru gruplarından birine yerleştirir ve görüntü işleme modülüne aktarır. Görüntü işleme modülünün sonucu aynı yoldan geri döner, NLP modülü bir yanıt metni oluşturur ve ses modülü bunu kullanıcıya sesli bildirir. Okların çift yönlü olması bu geri bildirimli yapıyı gösterir.

Grup literatürde benzer bir çalışmanın yalnız görüntü ve doğal dil işlemeyi birleştirdiğini, ses işlemenin eklenmediğini, bazı çalışmaların da yalnız mutfak eşyaları gibi dar alanlara odaklandığını söyledi. Özgün değer olarak ses modülünün entegrasyonunu ve Türkçe soru-yanıt desteğini öne çıkardı.

### 4.2 Modüller ve yöntem

Görüntü işleme modülünden üç iş beklendi: ortam tasviri (görüntü segmentasyonu ve kümeleme), nesne tespiti ve nesne özelliklerinin aktarılması (örneğin rengi ve sayısı). Yöntem slaydı (ekrandan, 01:10:00):

- **Veri toplama:** açık kaynaklı verilerle (görüntü için MS COCO) birlikte doğal dil ve ses işleme modülleri için Türkçe verilerin toplanması.
- **Görüntü işleme:** YOLO ve ResNet ile nesne tespiti, K-Means ve Elbow ile renk tespiti, görüntü segmentasyonu ve kümeleme ile ortam tasviri.
- **Doğal dil işleme:** BERT ve Türkçe dil modelleriyle soruların gruplandırılması.
- **Ses işleme:** toplanan Türkçe ses verileri gürültü temizlemeden sonra metne çevrilir; sesli yanıt da bu modülde üretilir.

Hoca bu noktada Elbow yönteminin projedeki işlevini sordu (bkz. Örnek Sorular 6). Grup, renk tespitinde piksellerin kümeleneceğini ve en uygun küme sayısının Elbow ile seçileceğini anlattı.

### 4.3 İş paketleri ve başarı ölçütleri

Proje altı iş paketine ayrılmıştı. İlk üçü (görüntü verisinin toplanması ve ön işleme; Türkçe ses verisinin toplanması ve ön işleme; ses işleme algoritmaları ve sesten metne dönüşüm modülü) altışar aylık, sonraki ikisi (doğal dil işleme ve metinden anlam çıkarımı; görüntü işleme ve ortam tasviri) sekizer aylıktı; son paket sesli yanıt modülü ve kullanıcı geri bildirimleriyle iyileştirmeydi. İki veri toplama paketi birbiriyle çakışacak biçimde planlanmıştı (görüntü verisi ilk altı ayda, Türkçe ses verisi dördüncü aydan itibaren).

Her iş paketi için yapılacak işler, ara çıktılar ve sayısal bir başarı ölçütü yazılmıştı. Örneğin doğal dil işleme paketinde yapılacak işler metin verisinin temizlenmesi ve ön işleme, anlam çıkarımı algoritmalarının geliştirilmesi ve çıktıların test edilmesiydi; ara çıktılar ön işlenmiş metin veri kümesi, geliştirilen algoritmalar ve analiz sonuçlarıydı; başarı ölçütü algoritmaların %90 doğrulukla çalışmasıydı (ekrandan, 01:15:00). Sesli yanıt paketinin başarı ölçütü kullanıcı geri bildirimlerinde %90 memnuniyetti (ekrandan, 01:20:00). Görüntü işleme paketinde nesne tespiti ve sınıflandırma için %95 ve üzeri doğruluk hedeflendi.

### 4.4 Metin ön işleme ve vektörleştirme tartışması

Doğal dil işleme paketi anlatılırken hoca metin verisinde ön işleme olarak ne yapılacağını sordu. İlk cevap kelimelerin Word2Vec gibi bir yöntemle vektörleştirilmesiydi. Hoca Word2Vec dışında bir yöntem olup olmadığını, bunun eski bir yöntem olduğunu belirterek sordu. Başka bir üye ön işlemeyle vektörleştirmeden önceki adımları kastettiklerini açıkladı: durak kelimelerin (stop words) kaldırılması, emoji gibi gereksiz öğelerin temizlenmesi, hatalı kelimelerin düzeltilmesi.

Bir başka üye BERT'i neden seçtiklerini anlattı: büyük dil modeli tabanlı yöntemlerin vektör boyutu daha büyüktür ve işlem süreleri uzundur; görme engelli bir kullanıcının yanıt için dakikalarca beklemesi kabul edilemeyeceğinden, sistemin gerçek zamana yakın çalışması için daha küçük ama etkili bir model tercih edilmişti. Hoca iki noktanın altını çizdi. Birincisi, büyük bir modeli eğitmek ile eğitilmiş bir modele girdi verip çıktı almak farklı şeylerdir; çıkarım aşamasında gecikme sanıldığı kadar büyük değildir. İkincisi, AR-GE niteliği öne çıkan bir öneride Word2Vec bazı aşamalarda basit ve yetersiz kalır; %90-95 gibi iddialı başarı ölçütleri konduğunda bu seçim projeyi zorlayabilir (bkz. Örnek Sorular 7).

> **Ek bilgi (derste anlatılmadı):** Word2Vec her kelimeye bağlamdan bağımsız tek bir vektör atar; aynı kelimenin farklı anlamları ayırt edilmez. BERT gibi dönüştürücü modeller ise kelimenin cümledeki bağlamına göre değişen (bağlamsal) temsiller üretir. Bu yüzden soru sınıflandırma gibi görevlerde bağlamsal temsiller genellikle daha başarılıdır.

### 4.5 Riskler, yaygın etki ve literatüre katkı

Risk bölümünde ses ve görüntü alan donanımların kalitesi (kalibrasyon sorunları, gürültülü ortam), modellerin istenen doğruluğa ulaşamaması ve sesli yanıt modülünün düşük memnuniyet alması sayıldı. Kullanıcı sistemin verdiği bilgiye göre hareket edeceği için belli bir doğruluğun altındaki modellerle çalışılmaması gerektiği, düşük memnuniyette modellerin geri bildirimlerle yeniden ince ayarlanacağı (fine-tune) belirtildi.

Yaygın etki bölümünde uluslararası bir dergide makale hedeflendi. Sunucu "literatüre doğrudan büyük bir katkımız yok; literatürde yüksek doğrulukla çalışan doğal dil işleme, görüntü işleme ve seslendirme algoritmalarını bir araya getirerek fayda sağlayan bir proje geliştiriyoruz" deyince hoca bunun gerçek bir başvuruda ciddi sorun olacağını söyledi: yeni bir yöntem sunmayan, yalnız var olan yöntemleri birleştiren bir öneri, araştırma projesi destek programının doğasına aykırıdır (bkz. Örnek Sorular 8).

<!-- BELİRSİZ: Hocanın 01:23:04'teki cümlesinde program adı altyazıda "Bimbir projesi" olarak bozulmuş; büyük olasılıkla TÜBİTAK 1001 kastediliyor. -->

Toplumsal etki tarafında 12. Kalkınma Planı'ndaki engelli hizmetleri hedefleri gösterildi (ekrandan, 01:25:00): engelli bireylere sunulan hizmetlerde bireysel gereksinim ve desteklerin dikkate alınarak bağımsız toplumsal yaşama katılımlarının sağlanması ve bağımsız yaşamı destekleyici modellerin ülkede uygulanabilirliğinin incelenmesi. Grup ekonomik ya da ticari bir çıktı beklemediğini, projeyi bir sosyal sorumluluk projesi olarak gördüğünü söyledi ve sistemi farklı yaş gruplarındaki kullanıcılarla denemek için iki çalıştay planladı.

## 5. Hocanın Geri Bildirimlerinden Çıkan Genel İlkeler

Üç sunumdaki sorular bir araya getirildiğinde, bir araştırma projesi önerisi yazarken dikkat edilecek şu ilkeler ortaya çıkar:

- **Olanak ile ihtiyaç ayrımı:** "Araştırma olanakları" bölümüne kuruluşta hali hazırda bulunan altyapı yazılır. Proje kapsamında satın alınacak ya da temin edilecek her şey bütçenin ve ekonomik fizibilitenin konusudur. Ücretsiz, hazır yazılım kütüphaneleri ise ne olanak ne de maliyet kalemi olarak abartılmalıdır.
- **İddiaların dayanağı:** "Literatürde hiç çalışma yok" gibi mutlak bir iddia kaynakla desteklenemiyorsa yazılmaz. Çoğu zaman doğru ifade "sınırlı çalışma vardır" biçimindedir ve kaynakça bunu göstermelidir.
- **Somutluk:** Verinin saklanacağı ortam, kullanılacak yazılım ve yöntem gibi her teknik seçim açıkça adlandırılmalıdır. "Bulut", "yazılım", "algoritma" gibi genel ifadeler hakem gözünde eksiklik sayılır.
- **Yöntemin işlevi ve güncelliği:** Öneride geçen her yöntemin projede ne işe yaradığı açıklanabilmelidir (örneğin Elbow'un küme sayısı seçimindeki rolü). Seçilen yöntem güncel olmalı ve konulan başarı ölçütleriyle uyumlu olmalıdır.
- **Literatüre katkı:** Araştırma projesi, var olanı bir araya getirmenin ötesinde yeni bir bilgi ya da yöntem katkısı iddia etmeli ve bunu savunabilmelidir.
- **Sunum:** Slayt okunmaz; konuşmacı içeriği kendi cümleleriyle anlatır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:18:00): Müzik temposu için kullanılan BPM ne demektir?

> **Cevap (derste kısaca verildi):** Beats per minute, yani dakikadaki vuruş sayısı. Müziğin yavaş, orta ya da hızlı tempoda olduğu bu ölçüyle tanımlanır.

**Soru 2** (derste sözlü, 00:30:21): "Araştırma olanakları" tablosunda listelenen ses kayıt cihazları, video kayıt sistemleri ve sunucu altyapısı projede ihtiyaç duyulacak şeylerse, nasıl "olanak" olabilir?

> **Cevap (derste verildi):** Olanak, kuruluşta hali hazırda bulunan altyapıdır. Temin edilmesi gereken şeyler olanak değildir; tabloda varmış gibi gösterilip sonra "temin edeceğiz" denemez. Malzeme alımı ekonomik fizibilite ve bütçe tarafına girer.

**Soru 3** (derste sözlü, 00:34:33): Türkiye'de bu konuda hiç dergi ya da araştırma olmadığı iddiasının kaynağı var mı? Sesle duygu tanıma gibi alanlarda gerçekten hiç çalışma yok mu?

> **Cevap (derste verildi):** Grup, çalışmaların yok değil, görüntü tabanlı çalışmalara göre çok daha sınırlı olduğunu söyledi. Hoca "yok" demenin güçlü bir iddia olduğunu, görüntünün ise ayrı bir problem olduğunu belirtti. Doğru ifade, kaynakla desteklenen "daha kısıtlı" ifadesidir.

**Soru 4** (derste sözlü, 00:35:36): Sesten özellik çıkarmak için kullanılacağı söylenen yazılım nedir?

> **Cevap (derste verildi):** MFCC, perde (pitch) ve tempo gibi özellikler hazır Python kütüphaneleriyle çıkarılacaktır. Hoca bunların "temin edilecek yazılım" olmadığını ve genellikle bir maliyet unsuru sayılmadığını hatırlattı.

**Soru 5** (derste sözlü, 01:00:49): Kişisel sağlık verilerinin bulut ortamında saklanacağı söylendi. Buluttan kastedilen nedir, bu güvenli olur mu, böyle bir altyapı ve yasal imkan var mı?

> **Cevap (derste verildi):** Grup verinin ilgili kamu kurumunun altyapısında tutulmasını düşündüğünü, ancak bu altyapının varlığını ve yasal durumu tam araştırmadığını söyledi. Hoca, gerçek bir başvuruda verinin hangi ortamda ve hangi kaynakla saklanacağının açıkça yazılması gerektiğini, aksi halde bunun önerinin bir eksikliği olacağını belirtti.

**Soru 6** (derste sözlü, 01:08:31): Renk tespitinde Elbow yöntemi ne işe yarayacak? Seçilen 12 renk varsa K'yı doğrudan 12 almak olmaz mı?

> **Cevap (derste verildi):** K'yı doğrudan 12 almak da mümkündür; Elbow destekleyici olarak kullanılır. Hocanın açıklamasına göre küme sayısı 1'den 12'ye kadar denenip her biri için skor elde edilir; skorun belirgin biçimde kırıldığı noktadan sonrası kesilir. Böylece 12 aday rengin bulunduğu bir görüntüde gerçekte 8 ya da 9 küme yeterli çıkabilir.

**Soru 7** (derste sözlü, 01:14:31 ve 01:14:46): Metin verisinde ön işleme olarak ne yapılabilir? Metni vektör biçimine getirmek için Word2Vec dışında bir yöntem yok mu?

> **Cevap (derste kısmen verildi):** Ön işleme için durak kelimelerin kaldırılması, emoji gibi gereksiz öğelerin temizlenmesi ve hatalı kelimelerin düzeltilmesi söylendi. Hoca Word2Vec'in eski ve bazı aşamalarda yetersiz olduğunu, eğitilmiş bir modelin çıkarım gecikmesinin eğitim maliyetiyle karıştırılmaması gerektiğini belirtti.

> **Çözüm (derste verilmedi):** Klasik makine öğrenmesi için kelime torbası (bag of words) ve TF-IDF gibi seyrek temsiller kullanılabilir. Derin öğrenme tarafında BERT ve türevleri gibi önceden eğitilmiş dönüştürücü modellerden elde edilen bağlamsal gömmeler (embedding) ya da cümle düzeyinde gömme üreten modeller tercih edilir; bunlar aynı kelimeyi bağlamına göre farklı temsil edebildiği için soru sınıflandırmada genellikle Word2Vec'ten daha başarılıdır.

**Soru 8** (derste sözlü, 01:23:04): Projenin literatüre doğrudan bir katkısı yoksa ve yalnız var olan yöntemler bir araya getiriliyorsa, bu bir araştırma projesi önerisi için sorun mudur?

> **Cevap (derste verildi):** Evet. Hoca, yeni bir yöntem sunmayan ve literatüre katkı iddia etmeyen bir önerinin araştırma projesi destek programının doğasına aykırı olduğunu, bunu açıkça söylemenin gerçek bir başvuruda "bindiğin dalı kesmek" anlamına geleceğini belirtti.

## Dersin Toparlaması

Bu ders, dönem boyunca anlatılan araştırma projesi önerisi yapısının uygulamasıydı. Üç grup sırasıyla deneysel bir tüketici davranışı çalışması, sağlık verisiyle derin öğrenme tabanlı risk tahmini ve görme engelliler için çok modüllü bir soru-cevap sistemi önerdi. Sunumlarda araştırma sorusu ve hipotez kurma, bağımsız ve bağımlı değişkenleri tanımlama, kontrol grubu, Likert ölçekli anket, varyans analizi, pilot çalışma, iş-zaman çizelgesinde paralel görevler, iş paketi başına ölçülebilir başarı ölçütü ve B planlı risk tablosu gibi öğelerin somut örnekleri görüldü.

Hocanın soruları önerinin zayıf noktalarını gösterdi: olanak ile ihtiyacın karıştırılması, kaynaksız "literatürde yok" iddiaları, verinin saklanacağı ortamın belirsiz bırakılması, eski ya da gerekçesiz yöntem seçimi ve literatüre katkının açıkça ortaya konmaması. Bir öneri yazılırken her ifadenin bir hakemin "bunun dayanağı ne?" sorusuna cevap verebilecek biçimde kurulması gerektiği bu dersin temel dersidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
