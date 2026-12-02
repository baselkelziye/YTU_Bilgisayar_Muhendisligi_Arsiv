# Ders 13 Genişletilmiş Notu: Araştırma Projesi Önerisi Sunumları: Yapay Zekâda Adalet, Sahte Haber Tespiti, RPA ve Sepet Analizi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin yapısı
- 2. Yapay zekâ ve etik: otomatik karar vermede adalet ve şeffaflık
- 3. Sahte haberlerin algılanması ve özetlenmesi
- 4. İş süreçlerinde robotik süreç otomasyonu (RPA)
- 5. Sepet analiziyle müşteri davranışlarının modellenmesi
- 6. Geri bildirimlerden çıkan genel ilkeler
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin yapısı

Bu ders konu anlatımı içermez. Kayıt bir Zoom oturumudur; gruplar dönem projesi olarak hazırladıkları araştırma projesi önerilerini ekran paylaşarak sunar. Her grupta birden çok üye vardır ve her üye önerinin bir bölümünü anlatır. Hoca sunumların sonunda sorular sorar, gerektiğinde grubun daha önce gönderdiği raporla karşılaştırır ve geri bildirim verir.

Sunumlar, bir araştırma projesi önerisi formunun bölümlerini izler:

- Özgün değer: problemin tanımı, önemi, kapsamı, amaç ve hedefler.
- Yöntem: hedeflere hangi adımlarla ulaşılacağı.
- Proje yönetimi: iş paketleri, iş-zaman çizelgesi (her iş paketini kimin hangi aylarda yapacağı), risk yönetimi (risk ve karşısındaki B planı), araştırma olanakları.
- Yaygın etki: bilimsel-akademik çıktılar, ekonomik-ticari-sosyal çıktılar, araştırmacı yetiştirme ve yeni projeler, yayılım faaliyetleri.
- Bütçe ve gerekçesi.

Bu derste dört öneri sunulur.

## 2. Yapay zekâ ve etik: otomatik karar vermede adalet ve şeffaflık

### 2.1 Özgün değer

İlk grubun konusu, yapay zekânın verdiği kararların ne kadar etik ve adil olduğudur. Yapay zekâ hızla gelişir ve sistemlerden giderek daha çok karar vermeleri beklenir; bu kararların etik çerçevede verilip verilmediği konusunda şüpheler doğar. Özgün değer slaytı şöyledir (ekrandan, 00:05:00):

- Proje, yapay zekâ teknolojilerinin etik boyutunu araştırmayı ve otomatik karar verme süreçlerinde adalet ve şeffaflık sağlama yolunda özgün katkılar sunmayı amaçlar.
- Kapsam, yapay zekânın etik boyutunu anlamak ve karar verme süreçlerini adalet ve şeffaflık ilkeleriyle ilişkilendirmektir.
- Özgün değer, algoritmaların etik ilkelerle uyumlu hale getirilmesi ve adalet ile şeffaflığın bu süreçlerde nasıl sağlanabileceğine ilişkin pratik çözümler sunulmasıdır.

Hedefler: algoritma çıktılarının etik boyutunu incelemek, literatürdeki çalışmaları analiz etmek, adalet ve şeffaflık ilkelerinin sistemlerle nasıl bütünleştirilebileceğini bulmak ve bunun için yöntemler geliştirmek.

### 2.2 Yöntem

Yöntem beş aşamadır:

1. Literatür taraması ve kavramsal çerçeve: yapay zekâ, etik, adalet ve şeffaflık kavramları üzerine kapsamlı tarama ve temel kavramların tanımı.
2. Sorunların belirlenmesi: literatür analizi, vaka incelemeleri ve uzman görüşleriyle yapay zekâ sistemlerindeki adalet ve şeffaflık sorunlarının ortaya konması.
3. Adalet ve şeffaflık odaklı modellerin geliştirilmesi ve uygulanması.
4. Performans değerlendirmesi ve iyileştirme alanlarının belirlenmesi.
5. Sonuçların analizi ve gelecek çalışmalar için öneriler.

### 2.3 İş paketleri ve önyargı

Proje yönetimi bölümünde iş paketleri ayrıntılandırılır:

- Veri setlerinin toplanması: veri toplumun tüm kesimlerini adil temsil etmeli; farklı demografik gruplar, coğrafi bölgeler ve sosyoekonomik düzeyler kapsanmalı; kaynaklar güvenilir ve etik standartlara uygun olmalıdır.
- Veri setlerinin incelenmesi ve önyargıların belirlenmesi. Önyargı türleri: algoritmanın eğitildiği verideki sistematik hatalar, belirli grupları ya da olayları yeterince temsil etmeyen veriler, algoritmanın tasarımında kullanılan kavramlardaki taraflılık. İnceleme istatistiksel yöntemlerle yapılır: demografik dağılım, eksik veri, aşırı temsil edilen gruplar ve gruplar arası sonuç farkları.
- Önyargıları giderme: ön işlemede veri temizleme ve dengeleme, hatalı ya da eksik verinin düzeltilmesi, az temsil edilen grupların örnekleme yöntemleriyle dengelenmesi; model eğitiminde önyargıyı tespit eden ikinci bir modelle eğitim ve eğitime adalet kısıtları eklenmesi.
- Adalet ve şeffaflık ilkelerine uygun modellerin geliştirilmesi: kararın nasıl verildiğini açıklayan modeller; modelin demografik eşitlik (demographic parity) ve fırsat eşitliği gibi adalet ölçütlerine uyup uymadığının kontrolü.
- Test ve değerlendirme: farklı senaryolarda performans testi, sınırlı bir alanda gerçek dünyada deneme; adalet metrikleri, açıklanabilirlik ve hesap verebilirlik ölçütleri.

> **Ek bilgi (derste anlatılmadı):** Demografik eşitlik, modelin olumlu karar verme oranının korunan grupların (ör. cinsiyet) hepsinde aynı olmasını ister. Fırsat eşitliği ise yalnız gerçekten olumlu olan örneklerde doğru pozitif oranının gruplar arasında eşit olmasını ister. İki ölçüt çoğu zaman aynı anda tam sağlanamaz.

İş-zaman çizelgesinde her iş paketinin projenin başarısındaki önemi şöyledir (ekrandan, 00:10:00):

| İP | İş paketi | Önemi |
|---|---|---|
| 1 | Adalet ve şeffaflık açısından önemli veri setlerinin toplanması | %10 |
| 2 | Veri setlerinin incelenmesi ve önyargıların belirlenmesi | %20 |
| 3 | Önyargı giderme yöntemleri | %10 |
| 4 | Adalet ve şeffaflık ilkelerine uygun modellerin geliştirilmesi | %40 |
| 5 | Modellerin adalet ve şeffaflık açısından test edilmesi ve değerlendirilmesi | %20 |

Ağırlıkların toplamı %100'dür; en büyük pay model geliştirme iş paketindedir.

Risk yönetiminde bir risk tanımlanır: veri toplanırken geniş bir kitleye ulaşılamazsa model yalnız belirli bir kesimin özelliklerini yansıtır ve toplumsal eşitsizlik artabilir. Tedbir, ekonomik, sosyal ve kültürel açıdan farklı kesimlere ulaşılmasıdır. Araştırma olanakları olarak bilgisayar, veri setleri ve makine öğrenmesi algoritmaları sayılır.

### 2.4 Yaygın etki

Yaygın etki üç başlıkta incelenir:

- Bilimsel ve akademik çıktı: ulusal ya da uluslararası bir dergiye gönderilecek bir makale.
- Ekonomik, ticari ve sosyal çıktı: yapay zekâ sistemleri bütün kullanıcılara adil ve tarafsız davranmalıdır; bu, kullanıcının sisteme güvenini sağlar. Olumsuz sonuçlarda sorumluluğun kimde olacağı belirlenmelidir.
- Araştırmacı yetiştirme ve yeni projeler (ekrandan, 00:15:00): bursiyerin yapay zekâ ve etik konusunda derinlemesine bilgi sahibi olması, projenin tüm kısımlarında bilgilendirilmesi, yürütücüyle sık iletişim halinde olması ve yüksek lisans ya da doktora tezini bu konuda yapmasının teşvik edilmesi.

Yayılım tablosundaki faaliyetler toplantı, çalıştay, ulusal ve uluslararası konferans sunumu ve yayın, araştırma raporu, web sayfası ve sosyal medyadır; konuyla ilgili bir sivil toplum kuruluşuyla iletişim de öneriler arasındadır. Öngörülen etkiler toplumsal-kültürel (etik uygulamalar kurumların daha duyarlı çalışmasına yol açar), ekonomik (yapay zekâ verimliliği artırırken bazı işleri ortadan kaldırabilir) ve ulusal güvenlik (siber savunma ve savunma sanayinde yüksek düzeyde otomasyon) etkileridir.

### 2.5 Bütçe ve gerekçesi

Bütçe, proje bir yerden kabul bekliyorsa en önemli kabul ölçütlerinden biridir; zaten başlamış bir projede de sürdürülebilirlik için önemlidir. Gider kalemleri:

- Makine ve teçhizat: yapay zekâ algoritmaları ve veriyle çalışmaya uygun bilgisayarlar, veri toplama ve depolama aygıtları; toplam yaklaşık 85.000 TL.
- Sarf: veri aktarımı için taşınabilir bellek, başvuru ve konferanslar için kırtasiye.
- Hizmet alımı: ofis kiralama ve veri normalizasyonunun dışarıdan yaptırılması (grup bu işi kendi zamanına değmeyecek bir iş olarak gördü).
- Temsil ve tanıtma: sonuçlar insanlara ve kurumlara aktarılamazsa projenin değeri azalır.
- Saha çalışması: yurt içinde veri merkezi ve sunucu yoğunluğu yüksek şehirlere, yurt dışında Avrupa'nın en büyük veri merkezlerinden birine ziyaret.
- Bursiyer giderleri: miktar, bursiyerin çalışıp çalışmadığı ve eğitim düzeyine göre belirlenir.

Temsil ve tanıtma gider tablosu (ekrandan, 00:20:00):

| Mahiyeti | Gerekçesi | Bedeli (TL) |
|---|---|---|
| Salon kirası | 50-100 kişilik konferans alanı | 1250 |
| Çalıştay/toplantıda ikram | Toplantı öncesi ikram | 750 |
| Kırtasiye, baskı ve cilt | Katılımcılara broşür dağıtımı | 1000 |
| Toplam | | 3000 |

$1250 + 750 + 1000 = 3000$ TL'dir. Slayttaki gerekçe: proje sonuçlarının ilgili kesimlerle paylaşılması yürütülmesi kadar önemlidir; hedef kitleye göre yapılacak bir konferans bilinirliği artırır; yüz yüze etkinlikte verilen broşür ve raporların kalıcılığı daha yüksektir.

### 2.6 Soru-cevap

**Soru:** Bu bir öneri, yani "bunları yapacağız" diyorsunuz. İkinci adımdaki yapay zekâ modeli tam olarak ne yapacak, nasıl bir model olacak?

**Cevap:** Model, başka yapay zekâ modellerinin çıktılarının grubun belirlediği etik kurallara uyup uymadığını denetleyen ek bir yapay zekâ olacak. Örneğin sürücüsüz bir araç kaza durumunda bir karar verdiğinde, bu kararın belirlenen sınırlar içinde etik ve adil olup olmadığını değerlendirecek; ayrıca kararların nasıl alındığını herkesin anlayabileceği biçimde şeffaf olacak.

Hoca bu noktada bir ikilem örneği verdi: bir yanda bir trende çok sayıda kişi, öbür yanda karar verenin bir yakını varsa insan duygusuyla yakınını kurtarmayı seçebilir; yapay zekânın böyle bir durumda nasıl karar verdiği ve kararın adil olması önemlidir. Fikri beğendiğini, ama uygulamasının zor olduğunu söyledi. Daha uygulanabilir bir hedef olarak basit bir sınıflandırma modeli önerdi: bu modelde şeffaflık, önyargısız ve şeffaf veriyle eğitilmiş bir model geliştirmek olarak tanımlanabilir. Grup, son aşamadaki gelecek çalışma önerileriyle bir farkındalık oluşturmayı da amaçladığını ekledi.

> **Ek bilgi (derste anlatılmadı):** Hocanın örneği, etik literatüründe "tramvay problemi" (trolley problem) olarak bilinen ikilemin bir biçimidir. Sürücüsüz araçların kaza anındaki kararları tartışılırken sık kullanılır.

## 3. Sahte haberlerin algılanması ve özetlenmesi

### 3.1 Problem ve önemi

İkinci önerinin konusu sahte haberlerin yapay zekâ ile gerçek zamana yakın biçimde algılanması ve özetlenmesidir. Sahte haber, kasıtlı olarak yanlış ya da yanıltıcı bilgi yaymak için oluşturulan haber içeriğidir. İnternet kullanımının ve bilgi paylaşımının kolaylaşması yanıltıcı bilginin de hızla yayılmasına zemin hazırlar. Sahte haberler sosyal medyada hızla yayılarak kamuoyunu etkiler, hassas konularda gruplar arası gerilimi artırır, toplumsal barışı bozar ve seçimler gibi demokratik süreçleri tehlikeye atabilir.

Algılama teknikleri: haber kaynağını doğrulamak, yayın tarihini kontrol etmek, dil bilgisi ve yazım hatalarını incelemek, önyargı belirtilerini ve duygusal tepkileri analiz etmek, iddiaları sorgulamak ve diğer güvenilir kaynaklarla çapraz kontrol etmek.

Sahte haberlerle mücadele slaytındaki dört adım (ekrandan, 00:35:00):

1. Medya okuryazarlığını geliştirmek (medya içeriklerini eleştirel değerlendirme yeteneği).
2. Doğrulama ve haber doğrulama platformlarını kullanmak.
3. Sosyal medya platformlarının sahte haberlerin yayılmasını önleyecek adımlar atması.
4. Yapay zekâ ve doğal dil işleme gibi teknolojileri kullanmak.

Projenin amaçları: sahte haberleri otomatik algılamak, özetlerini otomatik oluşturmak, model performansını sürekli iyileştirmek, farkındalık yaratmak, sahte haber türlerini otomatik sınıflandırmak ve yayılımını izleyip analiz etmek.

### 3.2 Yöntem: veri toplama ve ön işleme

Yöntem slaytındaki aşamalar: veri toplama ve ön işleme, model geliştirme ve eğitme, doğrulama ve test, analiz ve sonuçlar, bulguların sunumu (ekrandan, 00:40:00).

Veri toplamada Python'un Beautiful Soup kütüphanesiyle web kazıma yapılır: belirli haber siteleri ve kategoriler seçilir, metnin tamamı ya da belirli kelimeleri içeren kısımlar otomatik olarak veri tabanına çekilir. Sosyal medya platformlarının API'leri de içerik ve etkileşim verisini otomatik toplamak için kullanılır; bu veri sahte haberin sosyal medyada nasıl yayıldığını anlamak için önemlidir. Bunlara ek olarak akademik çalışmalardaki, önceden sahte ya da gerçek diye etiketlenmiş yaklaşık 50 bin haberden oluşan hazır bir veri seti kullanılır. Slaytta bu veri setinden bir yalan ve bir doğru haber örneği gösterilir.

Ön işlemede toplanan veri temizlenir, eksikler giderilir, tutarsızlıklar düzeltilir. Grup, ön işlemenin daha sonra geliştirilecek modellerin performansını doğrudan etkilediğini vurgular.

### 3.3 Modelleme ve algoritma geliştirme

Modelleme slaytına göre iş parçasının hedefi, makine öğrenmesi ve doğal dil işleme teknikleriyle sahte haberleri algılamak ve özetlemektir; yapılacak işler (ekrandan, 00:45:00):

1. Makine öğrenmesi modellerinin tasarlanması ve uygulanması.
2. Doğal dil işleme algoritmalarının geliştirilmesi ve optimize edilmesi.
3. Geliştirilen modellerin eğitilmesi ve test edilmesi.
4. Model performansının değerlendirilmesi ve iyileştirilmesi için geri bildirim döngülerinin oluşturulması.

Algoritma seçimi için Orange veri madenciliği aracında karar ağaçları, Naive Bayes, Random Forest, k-NN ve SVM denenir; en yüksek doğruluk SVM'den alındığı için çalışma onun üzerinde sürdürülür. Doğal dil işleme tarafında kelime köklerine ve kullanılan kelimelere dayalı yöntemlerle metnin sahte olma olasılığı yüzde olarak verilir. Öznitelik çıkarma ve öznitelik mühendisliği teknikleri performansı artırmak için kullanılır.

Modelleme stratejisinde üç yaklaşım birleştirilir:

- Makine öğrenmesi: veriyi analiz edip kalıp çıkarmak için tasarlanmıştır; karmaşık ilişkileri tanıyıp tahmin üretir.
- Derin öğrenme: karmaşık kalıpları ve anlamsal bilgiyi öğrenebilir; ancak etiketli veri bulmak zordur, hesaplama uzun ve masraflıdır, yorumlanabilirliği sınırlıdır.
- Doğal dil işleme: kalıpların tanımlanmasında işe yarar; bağlamsal bilgi ve metinsel belirsizlik zorluk yaratır.

Bu üçünün birleştirildiği hibrit yaklaşımın daha iyi performans göstermesi ve daha geniş kullanım alanına yayılması beklenir. Hesaplama maliyetini düşürmek için önceden hesaplanmış ya da önbelleğe alınmış veriler ve önceden eğitilmiş modeller kullanılabilir; bunun bedeli doğruluktan bir miktar ödün vermek olabilir.

Değerlendirme dört adımdır: performansın değerlendirilmesi, farklı metriklerle test, gerçek dünya verisinde test, sonuçların raporlanması ve yorumlanması. İş-zaman çizelgesinde veri toplama ve ön işleme %40, modelleme ve algoritma geliştirme %50, değerlendirme ve sonuç analizi %10 ağırlıktadır; aylara göre basit bir Gantt şeması çizilmiştir.

### 3.4 Risk yönetimi

Risk slaytındaki dört risk ve sunumdaki tedbirler (ekrandan, 00:50:00):

| Risk | Tedbir (B planı) |
|---|---|
| Veri kaynaklarının erişilemez olması | Farklı API'ler ve web siteleri, önceden toplanmış yedek veri setleri; veri toplama aşamasına ek zaman ve kaynak |
| Model performansının yetersiz olması | Farklı ya da daha karmaşık modeller, hiperparametre optimizasyonu, farklı öznitelik çıkarma yöntemleri |
| Doğal dil işleme algoritmalarının uygulanmasında sorunlar | Daha basit ve farklı algoritmalar, başka NLP kütüphaneleri |
| Değerlendirmede veri yetersizliği | Farklı ya da daha geniş veri setleri, sentetik veri, farklı analiz yöntemleri |

### 3.5 Yapay zekânın kullanım alanları

Projede yapay zekânın kullanılacağı alanlar:

- Doğal dil işleme: metindeki dil yapıları, kullanılan kelimeler ve ifade biçimleri incelenerek sahte haberin belirli özellikleri saptanır.
- Makine öğrenmesi: büyük veri kümelerinden öğrenilen desenlerle yeni bir haberin sahte olup olmadığı tahmin edilir.
- Duygu (sentiment) analizi: sahte haberler çoğu zaman korku, öfke ya da aşırı heyecan uyandırmak için tasarlanır; metnin duygusal tonu ölçülerek manipülatif dil ve nesnellik düzeyi belirlenir.
- Görüntü ve video analizi: görsel içeriğin manipüle edilip edilmediği tespit edilir.
- Veri doğrulama ve çapraz kontrol: farklı kaynaklardaki bilgiler hızla karşılaştırılarak otomatik bir süzgeç oluşturulur.

### 3.6 Soru-cevap

**Soru:** Bahsettiğiniz, 50 bin haberli veri setinin geldiği makale hangisi?

**Cevap:** Grup kaynağı kaynakçada belirttiğini ve sunumdan sonra paylaşacağını söyledi. Hoca, raporu okuduğunu, kaynaklara ayrıntılı bakacağını ve sunumda anlatılanların hepsinin kaynaklarda bulunması gerektiğini belirtti.

**Soru:** Derin öğrenmede ne kullandınız ya da ne kullanacaksınız? Spesifik bir model var mı, ne yapmak için kullanılacak?

**Cevap:** Grup henüz kullanmadığını, kullanacağını söyledi. Yapay sinir ağlarıyla (ANN) veriler arasındaki kolay görülmeyen bağları öğrenmeyi ve metinleri sınıflandırmayı, evrişimli sinir ağlarıyla (CNN) görüntü ve videolardaki sahteliği tespit etmeyi, ayrıca Transformer modellerini kullanmayı önerdi. <!-- BELİRSİZ: altyazıda "transfer modelleri" geçiyor; Transformer ya da transfer öğrenme kastedilmiş olabilir. --> Gerekçe, sahte haberin yalnız metin değil, görüntü ve video içeriği de olabilmesidir.

Hoca, doğal dil işlemede de derin öğrenmede de çok sayıda model ve görev bulunduğunu, bu yüzden önerinin "şu modeli şu iş için kullanacağız" biçiminde daha spesifik yazılmasının daha iyi olacağını söyledi.

> **Hocanın vurgusu:** Bir öneride "derin öğrenme" ya da "doğal dil işleme" demek yetmez; hangi modelin hangi görev için kullanılacağı açıkça yazılmalıdır.

## 4. İş süreçlerinde robotik süreç otomasyonu (RPA)

### 4.1 Özet ve giriş

Üçüncü sunum, iş süreçlerinde robotik süreç otomasyonunun hız, doğruluk ve değer katkısını ölçen deneysel bir çalışmadır ve bir bildiri düzeninde sunulur: özet ve giriş, materyal ve yöntem, bulgular ve RPA'nın artıları, tartışma ve sonuç; sonunda canlı bir demo yapılır.

Robotik süreç otomasyonu, bilgisayarla çalışan kişilerin kural tabanlı, tekrarlı, katma değeri düşük ve sıkıcı işlerinin RPA uzmanlarınca öğrenilip bir yazılım robotuna (Visual Basic .NET ya da C# koduyla) öğretilmesidir. Bir kişiye saatlerce aynı alanlara veri girdirmek hem kişiyi mutsuz eder hem de kuruma katkıyı düşürür. Muhasebe, satın alma ve insan kaynakları başta olmak üzere lojistik, havacılık, sigorta ve enerji gibi sektörlerde bu tür işler yaygındır. RPA robotları haftanın 7 günü 24 saat yorulmadan ve bölünmeden çalışır; RPA dijital dönüşümün ilk ayağı olarak görülür ve çalışanlar yoruma dayalı, katma değeri yüksek işlere kayar.

Giriş slaytına göre yazılım robotları bir insan gibi klasör taşıyabilir, dosya açıp okuyabilir, dosyaya veri girebilir, e-posta alıp gönderebilir; küresel yöneticilerin %63'ü RPA'nın dijital dönüşümün önemli bir bileşeni olduğunu söyler (ekrandan, 01:00:00). Robotlar e-posta eklerinden veri çıkarabilir, CV gibi yapılı, yarı yapılı ya da yapısız belgeleri okuyabilir. Taranmış (görüntü olarak gelen) belgelerden veri almak için OCR ve belge anlama araçları kullanılır.

Sunumda iki tür yapay zekâ ayrılır: özel amaçlı yapay zekâ (specialized AI), bir modelin belirli bir iş için eğitilip kullanılmasıdır; üretken yapay zekâ (generative AI), modele kodla değil istemle (prompt) soru sorup istenen bilginin çıkarılmasıdır.

RPA aracı seçiminin gerekçesi olarak sektör analiz şirketinin RPA pazarı raporu (Magic Quadrant) gösterilir: bu rapor bir pazardaki sağlayıcıları "uygulama yeteneği" (ability to execute) ve "vizyonun bütünlüğü" (completeness of vision) eksenlerinde karşılaştırır; grup, liderler arasında en iyi konumdaki aracı seçtiğini söyler.

### 4.2 Materyal ve yöntem

Deneyin materyalleri: bir bilgisayar, kesintisiz internet bağlantısı, RPA yazılımının ücretsiz sürümü, kronometre, veri kümesi, deneyimli bir yazılımcı ve bir web sitesi. Tarayıcı türünün önemi yoktur.

Veri kümesi ad, soyad, adres, e-posta, şirket, meslek ve telefon numarası alanlarından oluşur. İşlem, bir web sitesindeki formu bu veri kümesiyle doldurmaktır. Yöntem slaytındaki örnek olay ve süreç iş akışı (ekrandan, 01:05:00):

- Örnek olay: basit bir web otomasyonu; her alandaki veri kopyalanıp dinamik bir sitede uygun yere girilir. Sıra: ad, soyad, adres, e-posta, şirket, meslek, telefon numarası.

```text
İnternet sitesi açılır
  -> Adı girilir -> Soyadı girilir -> Adresi girilir -> E-mail girilir
  -> Şirketi girilir -> Mesleği girilir -> Telefon numarası girilir
  -> Karar: Submit butonu var mı?
       EVET  -> (gönderilir) Adı girilir adımına dönülür (sonraki satır)
       HAYIR -> Süreç biter
```

Formun özelliği, her gönderimden sonra alanların yerinin ve sırasının değişmesidir. Robot alanları ekrandaki konumdan değil, HTML kodundaki etiket ve özniteliklerden bulduğu için düzen değişse de doğru çalışır.

### 4.3 Bulgular ve RPA'nın artıları

Süre kaydında insan bir form doldurma işlemini 200 saniyeye yakın sürede, robot ise 10-20 saniyede tamamlamıştır. Robotun performansı çalışmaya başladığı andan itibaren sabit kalır; yorgunluk ya da mola gibi etkenlerden etkilenmez.

RPA artıları slaytı (ekrandan, 01:10:00):

- Verimlilik artışı: saatler süren manuel veri girişi dakikalar içinde tamamlanır, çalışan stratejik ve yaratıcı işlere zaman ayırır.
- Maliyet düşüşü: insan kaynağına bağımlılık ve hata azalır; robotlar kesintisiz çalışabilir.
- Hata oranında azalma: robot belirlenen kurallara sıkı sıkıya bağlıdır; kendi başına bir şey uydurmadığı için hata oranı kuralı yazanın hatasıyla sınırlıdır.
- Gelecek iyileştirmeler için temel: yapay zekâ ve makine öğrenmesiyle bütünleştirildiğinde daha karmaşık görevleri yapabilir.

### 4.4 Tartışma ve sonuç

Riskler:

- Güvenlik ve gizlilik: yetersiz önlemler veri ihlallerine yol açabilir; bu yalnız yasal bir sorun değil, prestij kaybıdır da.
- Sistem entegrasyonu: RPA diğer sistemlerle birlikte çalışır; sistemler güncellendiğinde robot buna uyum sağlayamazsa beklenmedik hatalar oluşur.
- Hatalı bot yapılandırması: deneyimli bir geliştirici yoksa süreçler aksayabilir.
- Kötü niyetli çalışanlar RPA çalışmalarını sabote edebilir.
- Çalışan direnci: insanlar işlerini robotlara bırakmak istemeyebilir; bu her bilişim dönüşümünde görülür ve eğitimle kırılabilir.

Tedbirler: güçlü kimlik doğrulama, verilerin şifreli iletimi, düzenli güvenlik denetimi, güncelleme ve yama, güvenlik eğitimi. Sonuç slaytına göre iyi kodlanmış bir RPA robotu, uzun süreli ve sürekli tekrar eden bir işi insana göre bölünmeden saatlerce ve çok daha hızlı yapabilir (ekrandan, 01:15:00).

### 4.5 Demo

Demoda gerçek kişilere ait olmayan test verileri kullanılır. Robot önce Excel dosyasını okuyup veriyi nesne yönelimli programlamadaki bir veri tablosu (DataTable) nesnesine dönüştürür, sonra tarayıcıyı açıp form sayfasına gider ve "süreç başlasın mı?" diye bir onay penceresi gösterir. Onaydan sonra her satırı forma girip gönderir; alanların yeri her seferinde değişse de robot HTML'deki etiket ve öznitelikleri kullanarak alanları bulur ve kısa sürede bütün alanları %100 başarıyla doldurur. Sonunda sayfadaki sonuç metnini çıkarıp bir metin değişkenine atar; bu sonuç bir e-posta otomasyonuyla müşteriye gönderilebilir.

## 5. Sepet analiziyle müşteri davranışlarının modellenmesi

### 5.1 Özet, amaç ve hedefler

Dördüncü öneri, sepet analizi yöntemleriyle müşteri davranışının modellenmesidir. Sunumun ana başlıkları: proje özeti, konu ve önem, amaç ve hedefler, yöntem, iş paketleri, riskler ve tedbirler, öngörülen çıktılar, paylaşım ve yayılım.

Çevrim içi perakende platformlarında müşterilerin sepetlerindeki ürünlere yansıyan davranışlar demografik özellikler, alışveriş alışkanlıkları, indirimler ve pazarlama stratejileri gibi etkenlere bağlıdır. Sepet analizi, müşterilerin birlikte satın aldığı ürünlerin analizidir. Amaç müşteri davranışını anlamak ve modellemek; hedef ise müşteri segmentasyonu ve kişiselleştirilmiş pazarlama için bu modeli kullanmaktır.

Firmalar karar verirken doğru bilgiye hızla erişmek ister; verinin büyüklüğü ve çeşitliliği analizi yavaşlatır. Proje ile anlamlı ve eyleme dönük bilgi çıkarılması, tamamlayıcı ürün önerileriyle ortalama sepet değerinin artırılması, raf düzeni ve promosyon stratejilerinin belirlenmesi ve stok yönetiminin optimize edilmesi hedeflenir.

### 5.2 Yöntem

Yöntem slaytındaki ilk iki adım (ekrandan, 01:25:00):

- Veri toplama: farklı sektörlerdeki firmaların müşteri sepetleri, genellikle satış noktalarından ya da e-ticaret platformlarından toplanır. Öncelik, hangi ürünlerin hangi fiyatla satın alındığını gösteren satış verisidir.
- Veri temizleme ve hazırlama: hatalı girişler, eksik ya da boş değerler ve tutarsız kayıtlar tespit edilip düzeltilir.

Sonraki adımlar:

- Sepet analizi teknikleri: frekans analizi (hangi ürünler en sık alınıyor), ürün kategorisi analizi (müşterilerin kategoriler arası tercihleri).
- Modelleme: Apriori algoritmasıyla ürünlerin birlikte satın alınma ilişkileri; sınır durumu analizi (en düşük ve en yüksek satın alma durumlarına bakarak davranışı anlama); kümeleme analiziyle benzer alışveriş davranışlarının gruplanması; büyük veri kümelerinde derin öğrenme modelleri.
- Değerlendirme: sonuçlar ürün yerleşimi, promosyon ve kişiselleştirilmiş kampanyalar için yorumlanır.

> **Ek bilgi (derste anlatılmadı):** Apriori algoritması sık geçen ürün kümelerini bulur ve "X alan Y'yi de alır" biçiminde birliktelik kuralları üretir. Kuralların gücü genellikle destek (support, kümenin tüm sepetlerdeki oranı), güven (confidence, X içeren sepetlerde Y'nin de bulunma oranı) ve kaldıraç (lift) ölçütleriyle değerlendirilir.

### 5.3 İş-zaman planı ve iş paketleri

Proje 13 aydır: ilk 6 ay proje gereksinimlerinin ve yöntemin belirlenmesine, sonraki 7 ay projenin hayata geçirilmesine ayrılır. On iş paketi vardır:

1. Proje yönetimi ve ekip oluşturma (zaman çizelgesi ve ekiplerin oluşturulması).
2. Literatür taraması (ilgili çalışmaları inceleme, mevcut bilgiyi anlama).
3. Proje gerekçesinin belirlenmesi.
4. Veri kaynaklarının belirlenmesi ve API ile erişim.
5. Veri toplama, ön işleme ve temizleme.
6. Sepet analizi yöntemlerinin belirlenmesi. <!-- BELİRSİZ: altyazıda bu iş paketinin adı bozuk ("tepet analizi yöntemlerinin bilimsel etik"). -->
7. Müşteri davranışını modellemek için makine öğrenmesi tekniklerinin uygulanması.
8. Model performansının değerlendirilmesi ve iyileştirilmesi.
9. Sonuçların analizi ve yorumlanması.
10. Proje raporunun hazırlanması.

İş paketi slaytında her paket için "Yapılacaklar" ve "Kimler yapacak?" sütunları bulunur (ekrandan, 01:30:00).

### 5.4 Riskler ve tedbirler

| Risk | Tedbir |
|---|---|
| Yetersiz veri kalitesi | Veri toplama ve işleme sürecinde kontrol, veri düzeltme |
| Modelleme karmaşıklığı | Basit ve açıklayıcı modelleri tercih etmek, gerektiğinde karmaşıklığı azaltmak |
| Gizlilik ve güvenlik | Veri güvenliği protokolleri, veriye erişimi sınırlamak |
| Teknolojik altyapı | Uygun altyapının seçilmesi, gerektiğinde iyileştirilmesi |
| Yönetim ve iş süreci | Proje yönetim planı ve takibi, ekip içi düzenli iletişim |
| Zaman ve bütçe aşımı | Düzenli izleme, gerektiğinde kaynak tahsisinin değiştirilmesi |
| Paydaş beklentilerinin karşılanamaması | Sürekli iletişim, geri bildirim, düzenli güncelleme |

### 5.5 Çıktılar ve yayılım

Öngörülen çıktılar:

- Bilimsel-akademik: birlikte satın alma analizinin sonuçlarıyla makale; projenin ortasında, sonunda ve sonrasında yayın.
- Ekonomik-ticari-sosyal: promosyon, satış ve maliyet analizleri; mağazada ürün yerleşiminin düzenlenerek müşterinin işlem süresinin kısaltılması, kategori yönetiminin iyileştirilmesi ve müşteri sadakatinin artırılması.
- Araştırmacı yetiştirme: projeye alınacak yüksek lisans ve doktora öğrencileriyle sanayi odaklı ortak tez çalışmaları.

Paylaşım ve yayılım yolları (ekrandan, 01:35:00): proje web sayfası, "Sepet Analizi ile Müşteri Davranışlarının Modellenmesi" konulu seminer, sosyal medya paylaşımları, makale ve proje tanıtım günü.

## 6. Geri bildirimlerden çıkan genel ilkeler

Hocanın soruları, bir araştırma projesi önerisinde nelere dikkat edilmesi gerektiğini gösterir:

- Yöntem somut olmalıdır: "bir yapay zekâ modeli geliştireceğiz" demek yerine modelin girdisi, çıktısı ve hangi problemi çözeceği tanımlanmalıdır. Uygulaması zor bir fikir, sınanabilir küçük bir probleme (ör. bir sınıflandırma görevine) indirgenebilir.
- Model ve görev eşleşmesi açık yazılmalıdır: hangi modelin hangi iş için kullanılacağı belirtilmelidir.
- Sunumda geçen veri setleri ve iddialar kaynakçada yer almalıdır.
- Öneri metninde gelecek zaman ("kullanacağız") ile yapılmış iş ("kullandık") karıştırılmamalıdır; hoca bu ayrımı ayrıca sordu.

## Örnek Sorular

1. (derste sözlü, 00:23:48) Önerinizin yöntemindeki "adalet ve şeffaflık odaklı yapay zekâ modeli" tam olarak ne yapacak, nasıl bir model olacak?

   > **Derste verilen cevap:** Başka yapay zekâ modellerinin kararlarını (ör. sürücüsüz aracın kaza anındaki kararı) belirlenen etik kurallara göre denetleyen ve kararın nasıl alındığını açıklayan ek bir model. Hoca, daha uygulanabilir bir hedef olarak önyargısız ve şeffaf veriyle eğitilmiş basit bir sınıflandırma modelini önerdi.

2. (derste sözlü, 00:40:52) Sahte haber önerisinde kullanılan, yaklaşık 50 bin etiketli haberden oluşan veri seti hangi çalışmadan alındı?

   > **Derste verilen cevap:** Grup kaynağın raporun kaynakçasında bulunduğunu söyledi; hoca sunumda anlatılan her şeyin kaynaklarda bulunması gerektiğini belirtti.

3. (derste sözlü, 00:52:12) Derin öğrenmede hangi modeli, hangi amaçla kullanacaksınız?

   > **Derste verilen cevap:** Metin sınıflandırma ve veriler arasındaki gizli ilişkiler için yapay sinir ağları, görüntü ve videodaki sahtelik için CNN, ayrıca Transformer tabanlı modeller. Hoca, NLP ve derin öğrenmede çok sayıda model ve görev bulunduğu için "şu modeli şu iş için" biçiminde daha spesifik olunmasını istedi.

## Dersin Toparlaması

Bu derste dört araştırma projesi önerisi, proje önerisi formunun bölümleri izlenerek sunuldu. Yapay zekâda adalet ve şeffaflık önerisi önyargı kaynaklarını, önyargı giderme yollarını ve adalet ölçütlerini; sahte haber önerisi web kazıma ve API ile veri toplamayı, klasik sınıflandırıcıların karşılaştırılmasını ve hibrit NLP-derin öğrenme yaklaşımını; RPA çalışması insan ile yazılım robotunun form doldurma hızını karşılaştıran bir deneyi ve canlı demoyu; sepet analizi önerisi birliktelik kuralları ve kümelemeyle müşteri davranışının modellenmesini ele aldı. Her öneride iş paketleri, iş-zaman çizelgesi, risk-tedbir tabloları ve yaygın etki bölümleri yer aldı.

Hocanın geri bildirimlerinin ortak noktası, bir önerinin somut ve sınanabilir olmasıdır: geliştirilecek modelin ne yapacağı, hangi modelin hangi görev için kullanılacağı ve iddiaların hangi kaynaklara dayandığı açıkça yazılmalıdır. Bu oturumla dönemin sunumları tamamlanmıştır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
